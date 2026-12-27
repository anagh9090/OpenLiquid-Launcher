.class public final synthetic Lm3/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Lm3/k;

.field public final synthetic l:I

.field public final synthetic m:I

.field public final synthetic n:Landroid/graphics/Bitmap;

.field public final synthetic o:I

.field public final synthetic p:Landroid/graphics/Canvas;

.field public final synthetic q:I

.field public final synthetic r:I

.field public final synthetic s:Landroid/graphics/Bitmap;

.field public final synthetic t:I


# direct methods
.method public synthetic constructor <init>(Lm3/k;IILandroid/graphics/Bitmap;ILandroid/graphics/Canvas;IILandroid/graphics/Bitmap;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm3/j;->k:Lm3/k;

    iput p2, p0, Lm3/j;->l:I

    iput p3, p0, Lm3/j;->m:I

    iput-object p4, p0, Lm3/j;->n:Landroid/graphics/Bitmap;

    iput p5, p0, Lm3/j;->o:I

    iput-object p6, p0, Lm3/j;->p:Landroid/graphics/Canvas;

    iput p7, p0, Lm3/j;->q:I

    iput p8, p0, Lm3/j;->r:I

    iput-object p9, p0, Lm3/j;->s:Landroid/graphics/Bitmap;

    iput p10, p0, Lm3/j;->t:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v2, v1, Lm3/j;->k:Lm3/k;

    .line 4
    .line 5
    iget v0, v1, Lm3/j;->l:I

    .line 6
    .line 7
    iget v3, v1, Lm3/j;->m:I

    .line 8
    .line 9
    iget-object v4, v1, Lm3/j;->n:Landroid/graphics/Bitmap;

    .line 10
    .line 11
    iget v5, v1, Lm3/j;->o:I

    .line 12
    .line 13
    iget-object v6, v1, Lm3/j;->p:Landroid/graphics/Canvas;

    .line 14
    .line 15
    iget v7, v1, Lm3/j;->q:I

    .line 16
    .line 17
    iget v8, v1, Lm3/j;->r:I

    .line 18
    .line 19
    iget-object v9, v1, Lm3/j;->s:Landroid/graphics/Bitmap;

    .line 20
    .line 21
    iget v10, v1, Lm3/j;->t:I

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    const/4 v13, 0x0

    .line 27
    :try_start_0
    monitor-enter v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_5

    .line 28
    :try_start_1
    iget-boolean v14, v2, Lm3/k;->C:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 29
    .line 30
    if-eqz v14, :cond_0

    .line 31
    .line 32
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    goto/16 :goto_5

    .line 36
    .line 37
    :cond_0
    :try_start_3
    iget-object v14, v2, Lm3/k;->h:Landroid/graphics/Rect;

    .line 38
    .line 39
    iget v15, v2, Lm3/k;->r:I

    .line 40
    .line 41
    invoke-virtual {v14, v13, v0, v15, v3}, Landroid/graphics/Rect;->set(IIII)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 42
    .line 43
    .line 44
    if-eqz v4, :cond_1

    .line 45
    .line 46
    :try_start_4
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 47
    .line 48
    .line 49
    move-result v14

    .line 50
    if-nez v14, :cond_1

    .line 51
    .line 52
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getWidth()I

    .line 53
    .line 54
    .line 55
    move-result v14

    .line 56
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getHeight()I

    .line 57
    .line 58
    .line 59
    move-result v15

    .line 60
    int-to-float v0, v0

    .line 61
    int-to-float v11, v15

    .line 62
    mul-float v0, v0, v11

    .line 63
    .line 64
    iget v12, v2, Lm3/k;->s:I

    .line 65
    .line 66
    int-to-float v12, v12

    .line 67
    div-float/2addr v0, v12

    .line 68
    move/from16 v16, v14

    .line 69
    .line 70
    float-to-double v13, v0

    .line 71
    invoke-static {v13, v14}, Ljava/lang/Math;->floor(D)D

    .line 72
    .line 73
    .line 74
    move-result-wide v13

    .line 75
    double-to-int v0, v13

    .line 76
    const/4 v12, 0x0

    .line 77
    invoke-static {v12, v0}, Ljava/lang/Math;->max(II)I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    int-to-float v3, v3

    .line 82
    mul-float v3, v3, v11

    .line 83
    .line 84
    iget v11, v2, Lm3/k;->s:I

    .line 85
    .line 86
    int-to-float v11, v11

    .line 87
    div-float/2addr v3, v11

    .line 88
    float-to-double v13, v3

    .line 89
    invoke-static {v13, v14}, Ljava/lang/Math;->ceil(D)D

    .line 90
    .line 91
    .line 92
    move-result-wide v13

    .line 93
    double-to-int v3, v13

    .line 94
    invoke-static {v15, v3}, Ljava/lang/Math;->min(II)I

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    iget-object v11, v2, Lm3/k;->g:Landroid/graphics/Rect;

    .line 99
    .line 100
    add-int/lit8 v13, v0, 0x1

    .line 101
    .line 102
    invoke-static {v13, v3}, Ljava/lang/Math;->max(II)I

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    move/from16 v13, v16

    .line 107
    .line 108
    const/4 v12, 0x0

    .line 109
    invoke-virtual {v11, v12, v0, v13, v3}, Landroid/graphics/Rect;->set(IIII)V

    .line 110
    .line 111
    .line 112
    iget-object v0, v2, Lm3/k;->q:Landroid/graphics/Canvas;

    .line 113
    .line 114
    iget-object v3, v2, Lm3/k;->g:Landroid/graphics/Rect;

    .line 115
    .line 116
    iget-object v11, v2, Lm3/k;->h:Landroid/graphics/Rect;

    .line 117
    .line 118
    const/4 v13, 0x0

    .line 119
    invoke-virtual {v0, v4, v3, v11, v13}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :catchall_1
    move-exception v0

    .line 124
    :goto_0
    const/4 v13, 0x0

    .line 125
    goto :goto_5

    .line 126
    :cond_1
    :try_start_5
    iget-object v0, v2, Lm3/k;->q:Landroid/graphics/Canvas;

    .line 127
    .line 128
    invoke-virtual {v0}, Landroid/graphics/Canvas;->save()I

    .line 129
    .line 130
    .line 131
    iget-object v0, v2, Lm3/k;->q:Landroid/graphics/Canvas;

    .line 132
    .line 133
    iget-object v3, v2, Lm3/k;->h:Landroid/graphics/Rect;

    .line 134
    .line 135
    invoke-virtual {v0, v3}, Landroid/graphics/Canvas;->clipRect(Landroid/graphics/Rect;)Z

    .line 136
    .line 137
    .line 138
    iget-object v0, v2, Lm3/k;->q:Landroid/graphics/Canvas;

    .line 139
    .line 140
    sget-object v3, Landroid/graphics/PorterDuff$Mode;->CLEAR:Landroid/graphics/PorterDuff$Mode;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 141
    .line 142
    const/4 v12, 0x0

    .line 143
    :try_start_6
    invoke-virtual {v0, v12, v3}, Landroid/graphics/Canvas;->drawColor(ILandroid/graphics/PorterDuff$Mode;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 144
    .line 145
    .line 146
    :try_start_7
    iget-object v0, v2, Lm3/k;->q:Landroid/graphics/Canvas;

    .line 147
    .line 148
    invoke-virtual {v0}, Landroid/graphics/Canvas;->restore()V

    .line 149
    .line 150
    .line 151
    :goto_1
    iget-object v0, v2, Lm3/k;->q:Landroid/graphics/Canvas;

    .line 152
    .line 153
    iget-object v3, v2, Lm3/k;->n:Landroid/graphics/Bitmap;

    .line 154
    .line 155
    iget-object v4, v2, Lm3/k;->h:Landroid/graphics/Rect;

    .line 156
    .line 157
    const/4 v13, 0x0

    .line 158
    invoke-virtual {v0, v3, v4, v4, v13}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 159
    .line 160
    .line 161
    if-gtz v5, :cond_2

    .line 162
    .line 163
    if-eqz v6, :cond_5

    .line 164
    .line 165
    :try_start_8
    iget-object v0, v2, Lm3/k;->p:Landroid/graphics/Bitmap;

    .line 166
    .line 167
    iget-object v3, v2, Lm3/k;->h:Landroid/graphics/Rect;

    .line 168
    .line 169
    invoke-virtual {v6, v0, v3, v3, v13}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 170
    .line 171
    .line 172
    goto :goto_2

    .line 173
    :cond_2
    :try_start_9
    iget-object v0, v2, Lm3/k;->v:Lcom/google/android/renderscript/Range2d;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 174
    .line 175
    if-eqz v0, :cond_3

    .line 176
    .line 177
    :try_start_a
    iget v0, v2, Lm3/k;->w:I

    .line 178
    .line 179
    if-ne v0, v7, :cond_3

    .line 180
    .line 181
    iget v0, v2, Lm3/k;->x:I
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 182
    .line 183
    if-eq v0, v8, :cond_4

    .line 184
    .line 185
    :cond_3
    :try_start_b
    new-instance v0, Lcom/google/android/renderscript/Range2d;

    .line 186
    .line 187
    iget v3, v2, Lm3/k;->r:I
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 188
    .line 189
    const/4 v12, 0x0

    .line 190
    :try_start_c
    invoke-direct {v0, v12, v3, v7, v8}, Lcom/google/android/renderscript/Range2d;-><init>(IIII)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    .line 191
    .line 192
    .line 193
    :try_start_d
    iput-object v0, v2, Lm3/k;->v:Lcom/google/android/renderscript/Range2d;

    .line 194
    .line 195
    iput v7, v2, Lm3/k;->w:I

    .line 196
    .line 197
    iput v8, v2, Lm3/k;->x:I

    .line 198
    .line 199
    :cond_4
    sget-object v0, Lcom/google/android/renderscript/Toolkit;->INSTANCE:Lcom/google/android/renderscript/Toolkit;

    .line 200
    .line 201
    iget-object v3, v2, Lm3/k;->p:Landroid/graphics/Bitmap;

    .line 202
    .line 203
    iget-object v4, v2, Lm3/k;->v:Lcom/google/android/renderscript/Range2d;

    .line 204
    .line 205
    invoke-virtual {v0, v3, v9, v5, v4}, Lcom/google/android/renderscript/Toolkit;->blurInto(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;ILcom/google/android/renderscript/Range2d;)V

    .line 206
    .line 207
    .line 208
    :cond_5
    :goto_2
    iget v0, v2, Lm3/k;->r:I

    .line 209
    .line 210
    if-lez v0, :cond_6

    .line 211
    .line 212
    iget v0, v2, Lm3/k;->s:I
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    .line 213
    .line 214
    if-lez v0, :cond_6

    .line 215
    .line 216
    const/4 v12, 0x0

    .line 217
    :try_start_e
    invoke-virtual {v9, v12, v12}, Landroid/graphics/Bitmap;->getPixel(II)I

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    invoke-virtual {v9, v12, v12, v0}, Landroid/graphics/Bitmap;->setPixel(III)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    .line 222
    .line 223
    .line 224
    goto :goto_3

    .line 225
    :catchall_2
    move-exception v0

    .line 226
    const/4 v12, 0x0

    .line 227
    goto :goto_0

    .line 228
    :cond_6
    :goto_3
    :try_start_f
    monitor-exit v2
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_3

    .line 229
    :cond_7
    :goto_4
    const/4 v11, 0x1

    .line 230
    goto :goto_9

    .line 231
    :catchall_3
    move-exception v0

    .line 232
    const/4 v13, 0x1

    .line 233
    :goto_5
    :try_start_10
    monitor-exit v2
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_0

    .line 234
    :try_start_11
    throw v0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_4

    .line 235
    :catchall_4
    nop

    .line 236
    goto :goto_6

    .line 237
    :catchall_5
    const/4 v12, 0x0

    .line 238
    nop

    .line 239
    const/4 v13, 0x0

    .line 240
    :goto_6
    const/4 v0, 0x0

    .line 241
    if-gtz v5, :cond_8

    .line 242
    .line 243
    if-eqz v6, :cond_a

    .line 244
    .line 245
    :try_start_12
    iget-object v3, v2, Lm3/k;->p:Landroid/graphics/Bitmap;

    .line 246
    .line 247
    const/4 v4, 0x0

    .line 248
    invoke-virtual {v6, v3, v0, v0, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 249
    .line 250
    .line 251
    goto :goto_4

    .line 252
    :cond_8
    iget-object v3, v2, Lm3/k;->p:Landroid/graphics/Bitmap;

    .line 253
    .line 254
    iget v4, v2, Lm3/k;->r:I

    .line 255
    .line 256
    iget v7, v2, Lm3/k;->s:I

    .line 257
    .line 258
    int-to-float v5, v5

    .line 259
    invoke-static {v3, v4, v7, v5}, Lcom/bumptech/glide/d;->O(Landroid/graphics/Bitmap;IIF)Landroid/graphics/Bitmap;

    .line 260
    .line 261
    .line 262
    move-result-object v3

    .line 263
    if-eqz v3, :cond_a

    .line 264
    .line 265
    if-eqz v6, :cond_9

    .line 266
    .line 267
    :goto_7
    const/4 v4, 0x0

    .line 268
    goto :goto_8

    .line 269
    :cond_9
    new-instance v6, Landroid/graphics/Canvas;

    .line 270
    .line 271
    invoke-direct {v6, v9}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 272
    .line 273
    .line 274
    goto :goto_7

    .line 275
    :goto_8
    invoke-virtual {v6, v3, v0, v0, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 276
    .line 277
    .line 278
    if-eq v3, v9, :cond_7

    .line 279
    .line 280
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 281
    .line 282
    .line 283
    move-result v0

    .line 284
    if-nez v0, :cond_7

    .line 285
    .line 286
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->recycle()V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_6

    .line 287
    .line 288
    .line 289
    goto :goto_4

    .line 290
    :catchall_6
    :cond_a
    move v11, v13

    .line 291
    :goto_9
    sget-object v0, Lm3/l;->b:Landroid/os/Handler;

    .line 292
    .line 293
    new-instance v3, Lcom/anagh/openliquid/internal/ioslauncher/b;

    .line 294
    .line 295
    invoke-direct {v3, v2, v11, v10, v9}, Lcom/anagh/openliquid/internal/ioslauncher/b;-><init>(Lm3/k;ZILandroid/graphics/Bitmap;)V

    .line 296
    .line 297
    .line 298
    invoke-virtual {v0, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 299
    .line 300
    .line 301
    return-void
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
.end method
