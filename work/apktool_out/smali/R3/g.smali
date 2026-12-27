.class public final LR3/g;
.super Landroid/graphics/drawable/Drawable;
.source "SourceFile"


# instance fields
.field public final a:Landroid/graphics/Paint;

.field public final b:Landroid/graphics/Paint;

.field public final c:Landroid/graphics/Path;

.field public final d:Landroid/graphics/Path;

.field public final e:F

.field public f:I

.field public g:[I

.field public h:I

.field public i:F

.field public j:Z


# direct methods
.method public constructor <init>(F)V
    .locals 4

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/Paint;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LR3/g;->a:Landroid/graphics/Paint;

    .line 11
    .line 12
    new-instance v2, Landroid/graphics/Paint;

    .line 13
    .line 14
    invoke-direct {v2, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iput-object v2, p0, LR3/g;->b:Landroid/graphics/Paint;

    .line 18
    .line 19
    new-instance v3, Landroid/graphics/Path;

    .line 20
    .line 21
    invoke-direct {v3}, Landroid/graphics/Path;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v3, p0, LR3/g;->c:Landroid/graphics/Path;

    .line 25
    .line 26
    new-instance v3, Landroid/graphics/Path;

    .line 27
    .line 28
    invoke-direct {v3}, Landroid/graphics/Path;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v3, p0, LR3/g;->d:Landroid/graphics/Path;

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    iput v3, p0, LR3/g;->f:I

    .line 35
    .line 36
    iput v3, p0, LR3/g;->h:I

    .line 37
    .line 38
    const/4 v3, 0x0

    .line 39
    iput v3, p0, LR3/g;->i:F

    .line 40
    .line 41
    iput-boolean v1, p0, LR3/g;->j:Z

    .line 42
    .line 43
    invoke-static {v3, p1}, Ljava/lang/Math;->max(FF)F

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    iput p1, p0, LR3/g;->e:F

    .line 48
    .line 49
    sget-object p1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 50
    .line 51
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 52
    .line 53
    .line 54
    sget-object p1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 55
    .line 56
    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 57
    .line 58
    .line 59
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


# virtual methods
.method public final a(I)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LR3/g;->g:[I

    .line 3
    .line 4
    iget-object v1, p0, LR3/g;->a:Landroid/graphics/Paint;

    .line 5
    .line 6
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 7
    .line 8
    .line 9
    iput p1, p0, LR3/g;->f:I

    .line 10
    .line 11
    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 15
    .line 16
    .line 17
    return-void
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

.method public final b([I)V
    .locals 2

    .line 1
    iput-object p1, p0, LR3/g;->g:[I

    .line 2
    .line 3
    array-length v0, p1

    .line 4
    const/4 v1, 0x0

    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    aget v1, p1, v1

    .line 8
    .line 9
    :cond_0
    iput v1, p0, LR3/g;->f:I

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, LR3/g;->j:Z

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 15
    .line 16
    .line 17
    return-void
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

.method public final c(IF)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p2}, Ljava/lang/Math;->max(FF)F

    .line 3
    .line 4
    .line 5
    move-result p2

    .line 6
    iget v0, p0, LR3/g;->i:F

    .line 7
    .line 8
    sub-float/2addr v0, p2

    .line 9
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const v1, 0x3dcccccd    # 0.1f

    .line 14
    .line 15
    .line 16
    cmpl-float v0, v0, v1

    .line 17
    .line 18
    if-gtz v0, :cond_1

    .line 19
    .line 20
    iget v0, p0, LR3/g;->h:I

    .line 21
    .line 22
    if-eq v0, p1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void

    .line 26
    :cond_1
    :goto_0
    iput p2, p0, LR3/g;->i:F

    .line 27
    .line 28
    iput p1, p0, LR3/g;->h:I

    .line 29
    .line 30
    iget-object v0, p0, LR3/g;->b:Landroid/graphics/Paint;

    .line 31
    .line 32
    invoke-virtual {v0, p2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 36
    .line 37
    .line 38
    const/4 p1, 0x1

    .line 39
    iput-boolean p1, p0, LR3/g;->j:Z

    .line 40
    .line 41
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 42
    .line 43
    .line 44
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

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2}, Landroid/graphics/Rect;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    goto/16 :goto_3

    .line 16
    .line 17
    :cond_0
    iget-boolean v3, v0, LR3/g;->j:Z

    .line 18
    .line 19
    iget-object v4, v0, LR3/g;->a:Landroid/graphics/Paint;

    .line 20
    .line 21
    iget-object v5, v0, LR3/g;->d:Landroid/graphics/Path;

    .line 22
    .line 23
    iget-object v6, v0, LR3/g;->c:Landroid/graphics/Path;

    .line 24
    .line 25
    const/4 v13, 0x0

    .line 26
    if-nez v3, :cond_1

    .line 27
    .line 28
    move-object v3, v6

    .line 29
    goto/16 :goto_2

    .line 30
    .line 31
    :cond_1
    const/4 v3, 0x0

    .line 32
    iput-boolean v3, v0, LR3/g;->j:Z

    .line 33
    .line 34
    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    invoke-virtual {v2}, Landroid/graphics/Rect;->height()I

    .line 39
    .line 40
    .line 41
    move-result v7

    .line 42
    if-lez v3, :cond_2

    .line 43
    .line 44
    if-gtz v7, :cond_3

    .line 45
    .line 46
    :cond_2
    move-object v3, v6

    .line 47
    goto/16 :goto_1

    .line 48
    .line 49
    :cond_3
    invoke-static {v3, v7}, Ljava/lang/Math;->min(II)I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    int-to-float v3, v3

    .line 54
    const/high16 v14, 0x3f000000    # 0.5f

    .line 55
    .line 56
    mul-float v3, v3, v14

    .line 57
    .line 58
    iget v7, v0, LR3/g;->e:F

    .line 59
    .line 60
    invoke-static {v7, v3}, Ljava/lang/Math;->min(FF)F

    .line 61
    .line 62
    .line 63
    move-result v11

    .line 64
    iget v3, v2, Landroid/graphics/Rect;->left:I

    .line 65
    .line 66
    int-to-float v7, v3

    .line 67
    iget v3, v2, Landroid/graphics/Rect;->top:I

    .line 68
    .line 69
    int-to-float v8, v3

    .line 70
    iget v3, v2, Landroid/graphics/Rect;->right:I

    .line 71
    .line 72
    int-to-float v9, v3

    .line 73
    iget v3, v2, Landroid/graphics/Rect;->bottom:I

    .line 74
    .line 75
    int-to-float v10, v3

    .line 76
    move v12, v11

    .line 77
    invoke-static/range {v6 .. v12}, Lm3/w;->b(Landroid/graphics/Path;FFFFFF)V

    .line 78
    .line 79
    .line 80
    move-object v3, v6

    .line 81
    iget v6, v0, LR3/g;->i:F

    .line 82
    .line 83
    cmpl-float v6, v6, v13

    .line 84
    .line 85
    if-lez v6, :cond_4

    .line 86
    .line 87
    iget v6, v0, LR3/g;->h:I

    .line 88
    .line 89
    invoke-static {v6}, Landroid/graphics/Color;->alpha(I)I

    .line 90
    .line 91
    .line 92
    move-result v6

    .line 93
    if-lez v6, :cond_4

    .line 94
    .line 95
    iget v6, v0, LR3/g;->i:F

    .line 96
    .line 97
    mul-float v6, v6, v14

    .line 98
    .line 99
    sub-float/2addr v11, v6

    .line 100
    invoke-static {v13, v11}, Ljava/lang/Math;->max(FF)F

    .line 101
    .line 102
    .line 103
    move-result v10

    .line 104
    iget v7, v2, Landroid/graphics/Rect;->left:I

    .line 105
    .line 106
    int-to-float v7, v7

    .line 107
    add-float/2addr v7, v6

    .line 108
    iget v8, v2, Landroid/graphics/Rect;->top:I

    .line 109
    .line 110
    int-to-float v8, v8

    .line 111
    add-float/2addr v8, v6

    .line 112
    iget v9, v2, Landroid/graphics/Rect;->right:I

    .line 113
    .line 114
    int-to-float v9, v9

    .line 115
    sub-float/2addr v9, v6

    .line 116
    iget v11, v2, Landroid/graphics/Rect;->bottom:I

    .line 117
    .line 118
    int-to-float v11, v11

    .line 119
    sub-float/2addr v11, v6

    .line 120
    move v6, v7

    .line 121
    move v7, v8

    .line 122
    move v8, v9

    .line 123
    move v9, v11

    .line 124
    move v11, v10

    .line 125
    invoke-static/range {v5 .. v11}, Lm3/w;->b(Landroid/graphics/Path;FFFFFF)V

    .line 126
    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_4
    invoke-virtual {v5}, Landroid/graphics/Path;->reset()V

    .line 130
    .line 131
    .line 132
    :goto_0
    iget-object v6, v0, LR3/g;->g:[I

    .line 133
    .line 134
    if-eqz v6, :cond_5

    .line 135
    .line 136
    array-length v6, v6

    .line 137
    const/4 v7, 0x2

    .line 138
    if-lt v6, v7, :cond_5

    .line 139
    .line 140
    new-instance v14, Landroid/graphics/LinearGradient;

    .line 141
    .line 142
    iget v6, v2, Landroid/graphics/Rect;->left:I

    .line 143
    .line 144
    int-to-float v15, v6

    .line 145
    iget v6, v2, Landroid/graphics/Rect;->top:I

    .line 146
    .line 147
    int-to-float v6, v6

    .line 148
    iget v7, v2, Landroid/graphics/Rect;->right:I

    .line 149
    .line 150
    int-to-float v7, v7

    .line 151
    iget v2, v2, Landroid/graphics/Rect;->bottom:I

    .line 152
    .line 153
    int-to-float v2, v2

    .line 154
    iget-object v8, v0, LR3/g;->g:[I

    .line 155
    .line 156
    const/16 v20, 0x0

    .line 157
    .line 158
    sget-object v21, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 159
    .line 160
    move/from16 v18, v2

    .line 161
    .line 162
    move/from16 v16, v6

    .line 163
    .line 164
    move/from16 v17, v7

    .line 165
    .line 166
    move-object/from16 v19, v8

    .line 167
    .line 168
    invoke-direct/range {v14 .. v21}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v4, v14}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 172
    .line 173
    .line 174
    goto :goto_2

    .line 175
    :cond_5
    const/4 v2, 0x0

    .line 176
    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 177
    .line 178
    .line 179
    iget v2, v0, LR3/g;->f:I

    .line 180
    .line 181
    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 182
    .line 183
    .line 184
    goto :goto_2

    .line 185
    :goto_1
    invoke-virtual {v3}, Landroid/graphics/Path;->reset()V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v5}, Landroid/graphics/Path;->reset()V

    .line 189
    .line 190
    .line 191
    :goto_2
    iget-object v2, v0, LR3/g;->g:[I

    .line 192
    .line 193
    if-nez v2, :cond_6

    .line 194
    .line 195
    iget v2, v0, LR3/g;->f:I

    .line 196
    .line 197
    invoke-static {v2}, Landroid/graphics/Color;->alpha(I)I

    .line 198
    .line 199
    .line 200
    move-result v2

    .line 201
    if-lez v2, :cond_7

    .line 202
    .line 203
    :cond_6
    invoke-virtual {v1, v3, v4}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 204
    .line 205
    .line 206
    :cond_7
    iget v2, v0, LR3/g;->i:F

    .line 207
    .line 208
    cmpl-float v2, v2, v13

    .line 209
    .line 210
    if-lez v2, :cond_8

    .line 211
    .line 212
    iget v2, v0, LR3/g;->h:I

    .line 213
    .line 214
    invoke-static {v2}, Landroid/graphics/Color;->alpha(I)I

    .line 215
    .line 216
    .line 217
    move-result v2

    .line 218
    if-lez v2, :cond_8

    .line 219
    .line 220
    iget-object v2, v0, LR3/g;->b:Landroid/graphics/Paint;

    .line 221
    .line 222
    invoke-virtual {v1, v5, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 223
    .line 224
    .line 225
    :cond_8
    :goto_3
    return-void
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

.method public final getOpacity()I
    .locals 1

    .line 1
    const/4 v0, -0x3

    .line 2
    return v0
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
.end method

.method public final onBoundsChange(Landroid/graphics/Rect;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->onBoundsChange(Landroid/graphics/Rect;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, LR3/g;->j:Z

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
.end method

.method public final setAlpha(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LR3/g;->a:Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LR3/g;->b:Landroid/graphics/Paint;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 12
    .line 13
    .line 14
    return-void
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
    iget-object v0, p0, LR3/g;->a:Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 7
    .line 8
    .line 9
    return-void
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
