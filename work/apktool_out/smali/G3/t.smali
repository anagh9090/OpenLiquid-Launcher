.class public final LG3/t;
.super Landroid/view/ScaleGestureDetector$SimpleOnScaleGestureListener;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(ILandroid/view/View;)V
    .locals 0

    .line 1
    iput p1, p0, LG3/t;->a:I

    iput-object p2, p0, LG3/t;->b:Landroid/view/View;

    invoke-direct {p0}, Landroid/view/ScaleGestureDetector$SimpleOnScaleGestureListener;-><init>()V

    return-void
.end method


# virtual methods
.method public final onScale(Landroid/view/ScaleGestureDetector;)Z
    .locals 10

    .line 1
    iget v0, p0, LG3/t;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/t;->b:Landroid/view/View;

    .line 7
    .line 8
    check-cast v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;

    .line 9
    .line 10
    iget-object v1, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->r:Landroid/graphics/Bitmap;

    .line 11
    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-static {v0}, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->b(Lcom/anagh/openliquid/wallpaper/WallpaperCropView;)F

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    iget v2, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->u:F

    .line 26
    .line 27
    const/high16 v3, 0x3f800000    # 1.0f

    .line 28
    .line 29
    mul-float v4, v2, v3

    .line 30
    .line 31
    const/high16 v5, 0x40800000    # 4.0f

    .line 32
    .line 33
    mul-float v2, v2, v5

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/view/ScaleGestureDetector;->getScaleFactor()F

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    mul-float v5, v5, v1

    .line 40
    .line 41
    invoke-static {v2, v5}, Ljava/lang/Math;->min(FF)F

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    invoke-static {v4, v2}, Ljava/lang/Math;->max(FF)F

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    const v4, 0x38d1b717    # 1.0E-4f

    .line 50
    .line 51
    .line 52
    invoke-static {v4, v1}, Ljava/lang/Math;->max(FF)F

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    div-float/2addr v2, v1

    .line 57
    sub-float v1, v2, v3

    .line 58
    .line 59
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    cmpl-float v1, v1, v4

    .line 64
    .line 65
    if-lez v1, :cond_1

    .line 66
    .line 67
    iget-object v1, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->k:Landroid/graphics/Matrix;

    .line 68
    .line 69
    invoke-virtual {p1}, Landroid/view/ScaleGestureDetector;->getFocusX()F

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    invoke-virtual {p1}, Landroid/view/ScaleGestureDetector;->getFocusY()F

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    invoke-virtual {v1, v2, v2, v3, p1}, Landroid/graphics/Matrix;->postScale(FFFF)Z

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0}, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->d()V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0}, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->g()V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 87
    .line 88
    .line 89
    :cond_1
    const/4 p1, 0x1

    .line 90
    goto :goto_1

    .line 91
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 92
    :goto_1
    return p1

    .line 93
    :pswitch_0
    iget-object v0, p0, LG3/t;->b:Landroid/view/View;

    .line 94
    .line 95
    check-cast v0, Lcom/anagh/openliquid/cropper/CropOverlayView;

    .line 96
    .line 97
    iget-object v1, v0, Lcom/anagh/openliquid/cropper/CropOverlayView;->m:LG3/u;

    .line 98
    .line 99
    invoke-virtual {v1}, LG3/u;->a()Landroid/graphics/RectF;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {p1}, Landroid/view/ScaleGestureDetector;->getFocusX()F

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    invoke-virtual {p1}, Landroid/view/ScaleGestureDetector;->getFocusY()F

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    invoke-virtual {p1}, Landroid/view/ScaleGestureDetector;->getCurrentSpanY()F

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    const/high16 v5, 0x40000000    # 2.0f

    .line 116
    .line 117
    div-float/2addr v4, v5

    .line 118
    invoke-virtual {p1}, Landroid/view/ScaleGestureDetector;->getCurrentSpanX()F

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    div-float/2addr p1, v5

    .line 123
    sub-float v5, v3, v4

    .line 124
    .line 125
    sub-float v6, v2, p1

    .line 126
    .line 127
    add-float/2addr v2, p1

    .line 128
    add-float/2addr v3, v4

    .line 129
    cmpg-float p1, v6, v2

    .line 130
    .line 131
    if-gez p1, :cond_3

    .line 132
    .line 133
    cmpg-float p1, v5, v3

    .line 134
    .line 135
    if-gtz p1, :cond_3

    .line 136
    .line 137
    const/4 p1, 0x0

    .line 138
    cmpl-float v4, v6, p1

    .line 139
    .line 140
    if-ltz v4, :cond_3

    .line 141
    .line 142
    iget-object v4, v0, Lcom/anagh/openliquid/cropper/CropOverlayView;->m:LG3/u;

    .line 143
    .line 144
    iget v7, v4, LG3/u;->e:F

    .line 145
    .line 146
    iget v8, v4, LG3/u;->i:F

    .line 147
    .line 148
    iget v9, v4, LG3/u;->k:F

    .line 149
    .line 150
    div-float/2addr v8, v9

    .line 151
    invoke-static {v7, v8}, Ljava/lang/Math;->min(FF)F

    .line 152
    .line 153
    .line 154
    move-result v7

    .line 155
    cmpg-float v7, v2, v7

    .line 156
    .line 157
    if-gtz v7, :cond_3

    .line 158
    .line 159
    cmpl-float p1, v5, p1

    .line 160
    .line 161
    if-ltz p1, :cond_3

    .line 162
    .line 163
    iget p1, v4, LG3/u;->f:F

    .line 164
    .line 165
    iget v7, v4, LG3/u;->j:F

    .line 166
    .line 167
    iget v8, v4, LG3/u;->l:F

    .line 168
    .line 169
    div-float/2addr v7, v8

    .line 170
    invoke-static {p1, v7}, Ljava/lang/Math;->min(FF)F

    .line 171
    .line 172
    .line 173
    move-result p1

    .line 174
    cmpg-float p1, v3, p1

    .line 175
    .line 176
    if-gtz p1, :cond_3

    .line 177
    .line 178
    invoke-virtual {v1, v6, v5, v2, v3}, Landroid/graphics/RectF;->set(FFFF)V

    .line 179
    .line 180
    .line 181
    iget-object p1, v4, LG3/u;->a:Landroid/graphics/RectF;

    .line 182
    .line 183
    invoke-virtual {p1, v1}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 187
    .line 188
    .line 189
    :cond_3
    const/4 p1, 0x1

    .line 190
    return p1

    .line 191
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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

.method public onScaleBegin(Landroid/view/ScaleGestureDetector;)Z
    .locals 1

    .line 1
    iget v0, p0, LG3/t;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/view/ScaleGestureDetector$SimpleOnScaleGestureListener;->onScaleBegin(Landroid/view/ScaleGestureDetector;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :pswitch_0
    sget p1, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->H:I

    .line 12
    .line 13
    iget-object p1, p0, LG3/t;->b:Landroid/view/View;

    .line 14
    .line 15
    check-cast p1, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->h()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->c()V

    .line 21
    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    iput-boolean v0, p1, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->z:Z

    .line 25
    .line 26
    return v0

    .line 27
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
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

.method public onScaleEnd(Landroid/view/ScaleGestureDetector;)V
    .locals 1

    .line 1
    iget v0, p0, LG3/t;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/view/ScaleGestureDetector$SimpleOnScaleGestureListener;->onScaleEnd(Landroid/view/ScaleGestureDetector;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    iget-object p1, p0, LG3/t;->b:Landroid/view/View;

    .line 11
    .line 12
    check-cast p1, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-boolean v0, p1, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->z:Z

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->g()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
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
