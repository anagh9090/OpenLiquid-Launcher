.class Lcom/anagh/openliquid/internal/PreloadIconDrawable;
.super Landroid/graphics/drawable/Drawable;
.source "SourceFile"


# static fields
.field public static final k:Landroid/graphics/Rect;


# instance fields
.field public final a:Landroid/graphics/RectF;

.field public b:Z

.field public final c:Landroid/graphics/Paint;

.field public final d:Landroid/graphics/drawable/Drawable;

.field public e:Landroid/graphics/drawable/Drawable;

.field public f:I

.field public g:I

.field public h:I

.field public i:F

.field public j:Landroid/animation/ObjectAnimator;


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
    sput-object v0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->k:Landroid/graphics/Rect;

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

.method public constructor <init>(Landroid/graphics/drawable/Drawable;Landroid/content/res/Resources$Theme;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/RectF;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->a:Landroid/graphics/RectF;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->g:I

    .line 13
    .line 14
    iput v0, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->h:I

    .line 15
    .line 16
    const/high16 v1, -0x40800000    # -1.0f

    .line 17
    .line 18
    iput v1, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->i:F

    .line 19
    .line 20
    iput-object p1, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->d:Landroid/graphics/drawable/Drawable;

    .line 21
    .line 22
    new-instance v1, Landroid/graphics/Paint;

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    invoke-direct {v1, v2}, Landroid/graphics/Paint;-><init>(I)V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->c:Landroid/graphics/Paint;

    .line 29
    .line 30
    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 33
    .line 34
    .line 35
    sget-object v2, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p0, p1}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->a(Landroid/content/res/Resources$Theme;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->onLevelChange(I)Z

    .line 51
    .line 52
    .line 53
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
.end method


# virtual methods
.method public final a(Landroid/content/res/Resources$Theme;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/anagh/openliquid/g;->t:[I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iput-object v1, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->e:Landroid/graphics/drawable/Drawable;

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    invoke-virtual {v1, v2}, Landroid/graphics/drawable/Drawable;->setFilterBitmap(Z)V

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {p1, v2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    iget-object v2, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->c:Landroid/graphics/Paint;

    .line 24
    .line 25
    invoke-virtual {v2, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 26
    .line 27
    .line 28
    const/4 v1, 0x2

    .line 29
    invoke-virtual {p1, v1, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iput v0, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->f:I

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->onBoundsChange(Landroid/graphics/Rect;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 46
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

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 11

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    .line 8
    .line 9
    .line 10
    sget-object v1, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->k:Landroid/graphics/Rect;

    .line 11
    .line 12
    invoke-virtual {p1, v1}, Landroid/graphics/Canvas;->getClipBounds(Landroid/graphics/Rect;)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-static {v1, v0}, Landroid/graphics/Rect;->intersects(Landroid/graphics/Rect;Landroid/graphics/Rect;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->b:Z

    .line 26
    .line 27
    iget-object v4, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->a:Landroid/graphics/RectF;

    .line 28
    .line 29
    iget-object v8, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->c:Landroid/graphics/Paint;

    .line 30
    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    iget-object v2, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->e:Landroid/graphics/drawable/Drawable;

    .line 34
    .line 35
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v2, v1}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3}, Landroid/graphics/Rect;->width()I

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    int-to-float v5, v5

    .line 47
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    int-to-float v6, v6

    .line 52
    div-float/2addr v5, v6

    .line 53
    invoke-virtual {v3}, Landroid/graphics/Rect;->height()I

    .line 54
    .line 55
    .line 56
    move-result v6

    .line 57
    int-to-float v6, v6

    .line 58
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    int-to-float v2, v2

    .line 63
    div-float/2addr v6, v2

    .line 64
    iget v2, v3, Landroid/graphics/Rect;->left:I

    .line 65
    .line 66
    int-to-float v2, v2

    .line 67
    iget v7, v1, Landroid/graphics/Rect;->left:I

    .line 68
    .line 69
    int-to-float v7, v7

    .line 70
    mul-float v7, v7, v5

    .line 71
    .line 72
    add-float/2addr v7, v2

    .line 73
    iget v2, v3, Landroid/graphics/Rect;->top:I

    .line 74
    .line 75
    int-to-float v2, v2

    .line 76
    iget v9, v1, Landroid/graphics/Rect;->top:I

    .line 77
    .line 78
    int-to-float v9, v9

    .line 79
    mul-float v9, v9, v6

    .line 80
    .line 81
    add-float/2addr v9, v2

    .line 82
    iget v2, v3, Landroid/graphics/Rect;->right:I

    .line 83
    .line 84
    int-to-float v2, v2

    .line 85
    iget v10, v1, Landroid/graphics/Rect;->right:I

    .line 86
    .line 87
    int-to-float v10, v10

    .line 88
    mul-float v10, v10, v5

    .line 89
    .line 90
    sub-float/2addr v2, v10

    .line 91
    iget v3, v3, Landroid/graphics/Rect;->bottom:I

    .line 92
    .line 93
    int-to-float v3, v3

    .line 94
    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    .line 95
    .line 96
    int-to-float v1, v1

    .line 97
    mul-float v1, v1, v6

    .line 98
    .line 99
    sub-float/2addr v3, v1

    .line 100
    invoke-virtual {v4, v7, v9, v2, v3}, Landroid/graphics/RectF;->set(FFFF)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v8}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    const/high16 v2, 0x40000000    # 2.0f

    .line 108
    .line 109
    div-float/2addr v1, v2

    .line 110
    invoke-virtual {v4, v1, v1}, Landroid/graphics/RectF;->inset(FF)V

    .line 111
    .line 112
    .line 113
    const/4 v1, 0x0

    .line 114
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->b:Z

    .line 115
    .line 116
    :cond_1
    iget v1, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->i:F

    .line 117
    .line 118
    const/4 v2, 0x0

    .line 119
    const/high16 v9, 0x3f000000    # 0.5f

    .line 120
    .line 121
    const/high16 v3, 0x3f800000    # 1.0f

    .line 122
    .line 123
    cmpl-float v2, v1, v2

    .line 124
    .line 125
    if-ltz v2, :cond_2

    .line 126
    .line 127
    cmpg-float v2, v1, v3

    .line 128
    .line 129
    if-gez v2, :cond_2

    .line 130
    .line 131
    sub-float/2addr v3, v1

    .line 132
    const/high16 v1, 0x437f0000    # 255.0f

    .line 133
    .line 134
    mul-float v3, v3, v1

    .line 135
    .line 136
    float-to-int v1, v3

    .line 137
    invoke-virtual {v8, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 138
    .line 139
    .line 140
    iget-object v1, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->e:Landroid/graphics/drawable/Drawable;

    .line 141
    .line 142
    invoke-virtual {v8}, Landroid/graphics/Paint;->getAlpha()I

    .line 143
    .line 144
    .line 145
    move-result v2

    .line 146
    invoke-virtual {v1, v2}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 147
    .line 148
    .line 149
    iget-object v1, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->e:Landroid/graphics/drawable/Drawable;

    .line 150
    .line 151
    invoke-virtual {v1, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1, v4, v8}, Landroid/graphics/Canvas;->drawOval(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 155
    .line 156
    .line 157
    iget v1, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->i:F

    .line 158
    .line 159
    mul-float v1, v1, v9

    .line 160
    .line 161
    add-float/2addr v9, v1

    .line 162
    goto :goto_0

    .line 163
    :cond_2
    const/high16 v2, -0x40800000    # -1.0f

    .line 164
    .line 165
    cmpl-float v1, v1, v2

    .line 166
    .line 167
    if-nez v1, :cond_4

    .line 168
    .line 169
    const/16 v1, 0xff

    .line 170
    .line 171
    invoke-virtual {v8, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 172
    .line 173
    .line 174
    iget-object v2, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->e:Landroid/graphics/drawable/Drawable;

    .line 175
    .line 176
    invoke-virtual {v2, v1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 177
    .line 178
    .line 179
    iget-object v1, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->e:Landroid/graphics/drawable/Drawable;

    .line 180
    .line 181
    invoke-virtual {v1, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 182
    .line 183
    .line 184
    iget v1, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->h:I

    .line 185
    .line 186
    const/16 v2, 0x64

    .line 187
    .line 188
    if-lt v1, v2, :cond_3

    .line 189
    .line 190
    invoke-virtual {p1, v4, v8}, Landroid/graphics/Canvas;->drawOval(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 191
    .line 192
    .line 193
    goto :goto_0

    .line 194
    :cond_3
    if-lez v1, :cond_5

    .line 195
    .line 196
    int-to-float v1, v1

    .line 197
    const v2, 0x40666666    # 3.6f

    .line 198
    .line 199
    .line 200
    mul-float v6, v1, v2

    .line 201
    .line 202
    const/4 v7, 0x0

    .line 203
    const/high16 v5, -0x3d4c0000    # -90.0f

    .line 204
    .line 205
    move-object v3, p1

    .line 206
    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    .line 207
    .line 208
    .line 209
    goto :goto_0

    .line 210
    :cond_4
    const/high16 v9, 0x3f800000    # 1.0f

    .line 211
    .line 212
    :cond_5
    :goto_0
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 213
    .line 214
    .line 215
    invoke-virtual {v0}, Landroid/graphics/Rect;->exactCenterX()F

    .line 216
    .line 217
    .line 218
    move-result v1

    .line 219
    invoke-virtual {v0}, Landroid/graphics/Rect;->exactCenterY()F

    .line 220
    .line 221
    .line 222
    move-result v0

    .line 223
    invoke-virtual {p1, v9, v9, v1, v0}, Landroid/graphics/Canvas;->scale(FFFF)V

    .line 224
    .line 225
    .line 226
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->d:Landroid/graphics/drawable/Drawable;

    .line 227
    .line 228
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 232
    .line 233
    .line 234
    return-void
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

.method public getAnimationProgress()F
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->i:F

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

.method public final getIntrinsicHeight()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->d:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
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

.method public final getIntrinsicWidth()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->d:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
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

.method public final getOpacity()I
    .locals 1

    const/4 v0, -0x3

    return v0
.end method

.method public final onBoundsChange(Landroid/graphics/Rect;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->d:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->e:Landroid/graphics/drawable/Drawable;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    sget-object v0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->k:Landroid/graphics/Rect;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 13
    .line 14
    .line 15
    iget p1, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->f:I

    .line 16
    .line 17
    neg-int v1, p1

    .line 18
    neg-int p1, p1

    .line 19
    invoke-virtual {v0, v1, p1}, Landroid/graphics/Rect;->inset(II)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->e:Landroid/graphics/drawable/Drawable;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    const/4 p1, 0x1

    .line 28
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->b:Z

    .line 29
    .line 30
    return-void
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

.method public final onLevelChange(I)Z
    .locals 6

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->h:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->j:Landroid/animation/ObjectAnimator;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/animation/Animator;->cancel()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->j:Landroid/animation/ObjectAnimator;

    .line 12
    .line 13
    :cond_0
    const/high16 v0, -0x40800000    # -1.0f

    .line 14
    .line 15
    iput v0, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->i:F

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    iget-object v1, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->d:Landroid/graphics/drawable/Drawable;

    .line 19
    .line 20
    if-lez p1, :cond_4

    .line 21
    .line 22
    iget v2, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->g:I

    .line 23
    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    instance-of v2, v1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;

    .line 28
    .line 29
    const v3, -0xff6978

    .line 30
    .line 31
    .line 32
    if-nez v2, :cond_2

    .line 33
    .line 34
    iput v3, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->g:I

    .line 35
    .line 36
    :goto_0
    const v2, -0xff6978

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move-object v2, v1

    .line 41
    check-cast v2, Lcom/anagh/openliquid/internal/FastBitmapDrawable;

    .line 42
    .line 43
    iget-object v2, v2, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->b:Landroid/graphics/Bitmap;

    .line 44
    .line 45
    invoke-static {v2}, Lcom/anagh/openliquid/internal/f3;->q(Landroid/graphics/Bitmap;)I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    iput v2, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->g:I

    .line 50
    .line 51
    const/4 v4, 0x3

    .line 52
    new-array v4, v4, [F

    .line 53
    .line 54
    invoke-static {v2, v4}, Landroid/graphics/Color;->colorToHSV(I[F)V

    .line 55
    .line 56
    .line 57
    aget v2, v4, v0

    .line 58
    .line 59
    const v5, 0x3e4ccccd    # 0.2f

    .line 60
    .line 61
    .line 62
    cmpg-float v2, v2, v5

    .line 63
    .line 64
    if-gez v2, :cond_3

    .line 65
    .line 66
    iput v3, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->g:I

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    const/4 v2, 0x2

    .line 70
    aget v3, v4, v2

    .line 71
    .line 72
    const v5, 0x3f19999a    # 0.6f

    .line 73
    .line 74
    .line 75
    invoke-static {v5, v3}, Ljava/lang/Math;->max(FF)F

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    aput v3, v4, v2

    .line 80
    .line 81
    invoke-static {v4}, Landroid/graphics/Color;->HSVToColor([F)I

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    iput v2, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->g:I

    .line 86
    .line 87
    :goto_1
    iget-object v3, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->c:Landroid/graphics/Paint;

    .line 88
    .line 89
    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 90
    .line 91
    .line 92
    :cond_4
    instance-of v2, v1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;

    .line 93
    .line 94
    if-eqz v2, :cond_6

    .line 95
    .line 96
    check-cast v1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;

    .line 97
    .line 98
    if-gtz p1, :cond_5

    .line 99
    .line 100
    sget-object p1, Lcom/anagh/openliquid/internal/u0;->r:Lcom/anagh/openliquid/internal/u0;

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_5
    sget-object p1, Lcom/anagh/openliquid/internal/u0;->n:Lcom/anagh/openliquid/internal/u0;

    .line 104
    .line 105
    :goto_2
    invoke-virtual {v1, p1}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->i(Lcom/anagh/openliquid/internal/u0;)Z

    .line 106
    .line 107
    .line 108
    :cond_6
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 109
    .line 110
    .line 111
    return v0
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
.end method

.method public final setAlpha(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->d:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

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

.method public setAnimationProgress(F)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->i:F

    .line 2
    .line 3
    cmpl-float v0, p1, v0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->i:F

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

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

.method public final setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->d:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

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
