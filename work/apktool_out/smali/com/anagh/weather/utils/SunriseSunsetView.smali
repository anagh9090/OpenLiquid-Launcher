.class public Lcom/anagh/weather/utils/SunriseSunsetView;
.super Landroid/view/View;
.source "SourceFile"


# instance fields
.field public final k:Landroid/graphics/Paint;

.field public final l:Landroid/graphics/Paint;

.field public final m:Landroid/graphics/Paint;

.field public n:Landroid/graphics/Paint;

.field public o:F

.field public p:F

.field public q:F


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    .line 4
    .line 5
    new-instance p1, Landroid/graphics/Paint;

    .line 6
    .line 7
    const/4 p2, 0x1

    .line 8
    invoke-direct {p1, p2}, Landroid/graphics/Paint;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->k:Landroid/graphics/Paint;

    .line 12
    .line 13
    new-instance v0, Landroid/graphics/Paint;

    .line 14
    .line 15
    invoke-direct {v0, p2}, Landroid/graphics/Paint;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->l:Landroid/graphics/Paint;

    .line 19
    .line 20
    new-instance v1, Landroid/graphics/Paint;

    .line 21
    .line 22
    invoke-direct {v1, p2}, Landroid/graphics/Paint;-><init>(I)V

    .line 23
    .line 24
    .line 25
    iput-object v1, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->m:Landroid/graphics/Paint;

    .line 26
    .line 27
    sget-object p2, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 33
    .line 34
    .line 35
    const/4 p1, -0x1

    .line 36
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 37
    .line 38
    .line 39
    const/high16 p1, 0x40000000    # 2.0f

    .line 40
    .line 41
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 42
    .line 43
    .line 44
    const p2, -0x7f000001

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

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
.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 12

    .line 1
    iget-object v6, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->m:Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-super/range {p0 .. p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->p:F

    .line 7
    .line 8
    const/high16 v7, 0x40000000    # 2.0f

    .line 9
    .line 10
    div-float v2, v0, v7

    .line 11
    .line 12
    iget v3, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->o:F

    .line 13
    .line 14
    div-float v4, v0, v7

    .line 15
    .line 16
    iget-object v5, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->l:Landroid/graphics/Paint;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    move-object v0, p1

    .line 20
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 21
    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    :goto_0
    int-to-float v1, v0

    .line 25
    iget v2, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->o:F

    .line 26
    .line 27
    const v3, 0x40c66666    # 6.2f

    .line 28
    .line 29
    .line 30
    const v4, 0x3fa8f5c3    # 1.32f

    .line 31
    .line 32
    .line 33
    const v5, 0x40666666    # 3.6f

    .line 34
    .line 35
    .line 36
    cmpg-float v8, v1, v2

    .line 37
    .line 38
    if-gez v8, :cond_1

    .line 39
    .line 40
    iget v8, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->p:F

    .line 41
    .line 42
    div-float v9, v8, v7

    .line 43
    .line 44
    div-float/2addr v8, v5

    .line 45
    div-float v10, v2, v4

    .line 46
    .line 47
    sub-float v10, v1, v10

    .line 48
    .line 49
    div-float/2addr v10, v2

    .line 50
    mul-float v10, v10, v3

    .line 51
    .line 52
    float-to-double v10, v10

    .line 53
    invoke-static {v10, v11}, Ljava/lang/Math;->sin(D)D

    .line 54
    .line 55
    .line 56
    move-result-wide v10

    .line 57
    double-to-float v2, v10

    .line 58
    mul-float v8, v8, v2

    .line 59
    .line 60
    add-float v2, v8, v9

    .line 61
    .line 62
    add-int/lit8 v8, v0, 0x3

    .line 63
    .line 64
    const v0, 0x40c66666    # 6.2f

    .line 65
    .line 66
    .line 67
    int-to-float v3, v8

    .line 68
    iget v9, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->p:F

    .line 69
    .line 70
    div-float v10, v9, v7

    .line 71
    .line 72
    div-float/2addr v9, v5

    .line 73
    iget v5, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->o:F

    .line 74
    .line 75
    div-float v4, v5, v4

    .line 76
    .line 77
    sub-float v4, v3, v4

    .line 78
    .line 79
    div-float/2addr v4, v5

    .line 80
    mul-float v4, v4, v0

    .line 81
    .line 82
    float-to-double v4, v4

    .line 83
    invoke-static {v4, v5}, Ljava/lang/Math;->sin(D)D

    .line 84
    .line 85
    .line 86
    move-result-wide v4

    .line 87
    double-to-float v0, v4

    .line 88
    mul-float v9, v9, v0

    .line 89
    .line 90
    add-float v4, v9, v10

    .line 91
    .line 92
    iget v0, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->p:F

    .line 93
    .line 94
    div-float v5, v0, v7

    .line 95
    .line 96
    move v9, v5

    .line 97
    iget-object v5, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->k:Landroid/graphics/Paint;

    .line 98
    .line 99
    cmpg-float v9, v2, v9

    .line 100
    .line 101
    if-gez v9, :cond_0

    .line 102
    .line 103
    div-float/2addr v0, v7

    .line 104
    cmpg-float v0, v4, v0

    .line 105
    .line 106
    if-gez v0, :cond_0

    .line 107
    .line 108
    const v0, -0x7f000001

    .line 109
    .line 110
    .line 111
    invoke-virtual {v5, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 112
    .line 113
    .line 114
    :goto_1
    move-object v0, p1

    .line 115
    goto :goto_2

    .line 116
    :cond_0
    const/high16 v0, -0x80000000

    .line 117
    .line 118
    invoke-virtual {v5, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 119
    .line 120
    .line 121
    goto :goto_1

    .line 122
    :goto_2
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 123
    .line 124
    .line 125
    move v0, v8

    .line 126
    goto :goto_0

    .line 127
    :cond_1
    const v0, 0x40c66666    # 6.2f

    .line 128
    .line 129
    .line 130
    const/high16 v3, 0x40800000    # 4.0f

    .line 131
    .line 132
    div-float v3, v2, v3

    .line 133
    .line 134
    iget v8, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->q:F

    .line 135
    .line 136
    mul-float v8, v8, v2

    .line 137
    .line 138
    div-float/2addr v8, v7

    .line 139
    add-float/2addr v8, v3

    .line 140
    iget v3, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->p:F

    .line 141
    .line 142
    div-float v7, v3, v7

    .line 143
    .line 144
    div-float/2addr v3, v5

    .line 145
    div-float v4, v2, v4

    .line 146
    .line 147
    sub-float v4, v8, v4

    .line 148
    .line 149
    div-float/2addr v4, v2

    .line 150
    mul-float v4, v4, v0

    .line 151
    .line 152
    float-to-double v4, v4

    .line 153
    invoke-static {v4, v5}, Ljava/lang/Math;->sin(D)D

    .line 154
    .line 155
    .line 156
    move-result-wide v4

    .line 157
    double-to-float v0, v4

    .line 158
    mul-float v3, v3, v0

    .line 159
    .line 160
    add-float/2addr v3, v7

    .line 161
    const/high16 v0, 0x41300000    # 11.0f

    .line 162
    .line 163
    :try_start_0
    iget v2, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->q:F

    .line 164
    .line 165
    const/4 v4, 0x0

    .line 166
    cmpl-float v5, v2, v4

    .line 167
    .line 168
    if-ltz v5, :cond_3

    .line 169
    .line 170
    const/high16 v5, 0x3f800000    # 1.0f

    .line 171
    .line 172
    cmpg-float v2, v2, v5

    .line 173
    .line 174
    if-gtz v2, :cond_3

    .line 175
    .line 176
    iget-object v2, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->n:Landroid/graphics/Paint;

    .line 177
    .line 178
    if-nez v2, :cond_2

    .line 179
    .line 180
    new-instance v2, Landroid/graphics/Paint;

    .line 181
    .line 182
    const/4 v5, 0x1

    .line 183
    invoke-direct {v2, v5}, Landroid/graphics/Paint;-><init>(I)V

    .line 184
    .line 185
    .line 186
    iput-object v2, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->n:Landroid/graphics/Paint;

    .line 187
    .line 188
    const/4 v5, -0x1

    .line 189
    invoke-virtual {v2, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 190
    .line 191
    .line 192
    iget-object v2, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->n:Landroid/graphics/Paint;

    .line 193
    .line 194
    iget v7, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->p:F

    .line 195
    .line 196
    div-float/2addr v7, v0

    .line 197
    invoke-virtual {v2, v7, v4, v4, v5}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 198
    .line 199
    .line 200
    :cond_2
    iget v2, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->p:F

    .line 201
    .line 202
    div-float/2addr v2, v0

    .line 203
    iget-object v4, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->n:Landroid/graphics/Paint;

    .line 204
    .line 205
    invoke-virtual {p1, v8, v3, v2, v4}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 206
    .line 207
    .line 208
    return-void

    .line 209
    :cond_3
    iget v2, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->p:F

    .line 210
    .line 211
    div-float/2addr v2, v0

    .line 212
    invoke-virtual {p1, v8, v3, v2, v6}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 213
    .line 214
    .line 215
    return-void

    .line 216
    :catchall_0
    iget v2, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->p:F

    .line 217
    .line 218
    div-float/2addr v2, v0

    .line 219
    invoke-virtual {p1, v8, v3, v2, v6}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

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
.end method

.method public final onMeasure(II)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    iput v0, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->o:F

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    int-to-float v0, v0

    .line 13
    iput v0, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->p:F

    .line 14
    .line 15
    iget-object v1, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->k:Landroid/graphics/Paint;

    .line 16
    .line 17
    const/high16 v2, 0x41900000    # 18.0f

    .line 18
    .line 19
    div-float/2addr v0, v2

    .line 20
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 21
    .line 22
    .line 23
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    .line 24
    .line 25
    .line 26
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

.method public setSunriseSunsetTime(F)V
    .locals 2

    .line 1
    iput p1, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->q:F

    .line 2
    .line 3
    iget-object v0, p0, Lcom/anagh/weather/utils/SunriseSunsetView;->m:Landroid/graphics/Paint;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    cmpl-float v1, p1, v1

    .line 7
    .line 8
    if-ltz v1, :cond_0

    .line 9
    .line 10
    const/high16 v1, 0x3f800000    # 1.0f

    .line 11
    .line 12
    cmpg-float p1, p1, v1

    .line 13
    .line 14
    if-gtz p1, :cond_0

    .line 15
    .line 16
    sget-object p1, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    sget-object p1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 20
    .line 21
    :goto_0
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 25
    .line 26
    .line 27
    return-void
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
