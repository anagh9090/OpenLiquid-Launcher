.class public final synthetic Lm3/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Lm3/t;

.field public final synthetic l:Landroid/graphics/Bitmap;

.field public final synthetic m:I

.field public final synthetic n:I

.field public final synthetic o:I

.field public final synthetic p:I

.field public final synthetic q:I

.field public final synthetic r:I

.field public final synthetic s:I


# direct methods
.method public synthetic constructor <init>(Lm3/t;Landroid/graphics/Bitmap;IIIIIII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm3/r;->k:Lm3/t;

    iput-object p2, p0, Lm3/r;->l:Landroid/graphics/Bitmap;

    iput p3, p0, Lm3/r;->m:I

    iput p4, p0, Lm3/r;->n:I

    iput p5, p0, Lm3/r;->o:I

    iput p6, p0, Lm3/r;->p:I

    iput p7, p0, Lm3/r;->q:I

    iput p8, p0, Lm3/r;->r:I

    iput p9, p0, Lm3/r;->s:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v3, v1, Lm3/r;->k:Lm3/t;

    .line 4
    .line 5
    iget-object v6, v1, Lm3/r;->l:Landroid/graphics/Bitmap;

    .line 6
    .line 7
    iget v2, v1, Lm3/r;->m:I

    .line 8
    .line 9
    iget v4, v1, Lm3/r;->n:I

    .line 10
    .line 11
    iget v5, v1, Lm3/r;->o:I

    .line 12
    .line 13
    iget v7, v1, Lm3/r;->p:I

    .line 14
    .line 15
    iget v8, v1, Lm3/r;->q:I

    .line 16
    .line 17
    iget v9, v1, Lm3/r;->r:I

    .line 18
    .line 19
    iget v10, v1, Lm3/r;->s:I

    .line 20
    .line 21
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    const/4 v12, 0x0

    .line 25
    const/4 v13, 0x0

    .line 26
    const/4 v14, 0x0

    .line 27
    :try_start_0
    monitor-enter v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 28
    :try_start_1
    iget-boolean v0, v3, Lm3/t;->A:Z

    .line 29
    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    iget-object v0, v3, Lm3/t;->o:Landroid/graphics/Bitmap;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_1

    .line 41
    .line 42
    if-eqz v6, :cond_1

    .line 43
    .line 44
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-nez v0, :cond_1

    .line 49
    .line 50
    iget v0, v3, Lm3/t;->e:I

    .line 51
    .line 52
    if-gtz v0, :cond_0

    .line 53
    .line 54
    new-instance v0, Landroid/graphics/Canvas;

    .line 55
    .line 56
    invoke-direct {v0, v6}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 57
    .line 58
    .line 59
    iget-object v15, v3, Lm3/t;->o:Landroid/graphics/Bitmap;

    .line 60
    .line 61
    invoke-virtual {v0, v15, v13, v13, v12}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :catchall_0
    move-exception v0

    .line 66
    goto :goto_1

    .line 67
    :cond_0
    sget-object v15, Lcom/google/android/renderscript/Toolkit;->INSTANCE:Lcom/google/android/renderscript/Toolkit;

    .line 68
    .line 69
    iget-object v11, v3, Lm3/t;->o:Landroid/graphics/Bitmap;

    .line 70
    .line 71
    invoke-virtual {v15, v11, v6, v0, v12}, Lcom/google/android/renderscript/Toolkit;->blurInto(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;ILcom/google/android/renderscript/Range2d;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v6, v14, v14}, Landroid/graphics/Bitmap;->getPixel(II)I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    invoke-virtual {v6, v14, v14, v0}, Landroid/graphics/Bitmap;->setPixel(III)V

    .line 79
    .line 80
    .line 81
    :goto_0
    const/4 v14, 0x1

    .line 82
    :cond_1
    monitor-exit v3

    .line 83
    :catchall_1
    move v4, v14

    .line 84
    goto :goto_3

    .line 85
    :goto_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 86
    :try_start_2
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 87
    :catchall_2
    nop

    .line 88
    if-eqz v6, :cond_3

    .line 89
    .line 90
    :try_start_3
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-nez v0, :cond_3

    .line 95
    .line 96
    iget-object v0, v3, Lm3/t;->o:Landroid/graphics/Bitmap;

    .line 97
    .line 98
    if-eqz v0, :cond_3

    .line 99
    .line 100
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-nez v0, :cond_3

    .line 105
    .line 106
    iget-object v0, v3, Lm3/t;->o:Landroid/graphics/Bitmap;

    .line 107
    .line 108
    iget v11, v3, Lm3/t;->e:I

    .line 109
    .line 110
    int-to-float v11, v11

    .line 111
    invoke-static {v0, v2, v4, v11}, Lcom/bumptech/glide/d;->O(Landroid/graphics/Bitmap;IIF)Landroid/graphics/Bitmap;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    if-eqz v0, :cond_3

    .line 116
    .line 117
    new-instance v2, Landroid/graphics/Canvas;

    .line 118
    .line 119
    invoke-direct {v2, v6}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v2, v0, v13, v13, v12}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 123
    .line 124
    .line 125
    if-eq v0, v6, :cond_2

    .line 126
    .line 127
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 128
    .line 129
    .line 130
    move-result v2

    .line 131
    if-nez v2, :cond_2

    .line 132
    .line 133
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 134
    .line 135
    .line 136
    :cond_2
    const/4 v11, 0x1

    .line 137
    goto :goto_2

    .line 138
    :cond_3
    move v11, v14

    .line 139
    :goto_2
    move v4, v11

    .line 140
    :goto_3
    iget-object v0, v3, Lm3/t;->c:Landroid/os/Handler;

    .line 141
    .line 142
    new-instance v2, Lm3/s;

    .line 143
    .line 144
    invoke-direct/range {v2 .. v10}, Lm3/s;-><init>(Lm3/t;ZILandroid/graphics/Bitmap;IIII)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 148
    .line 149
    .line 150
    return-void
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
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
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
