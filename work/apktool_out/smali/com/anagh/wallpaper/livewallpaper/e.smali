.class public final Lcom/anagh/wallpaper/livewallpaper/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final l:[F

.field public static m:I

.field public static n:I

.field public static o:I

.field public static p:I

.field public static q:I

.field public static r:I


# instance fields
.field public final a:[F

.field public final b:Z

.field public final c:Ljava/nio/FloatBuffer;

.field public final d:Ljava/nio/FloatBuffer;

.field public final e:I

.field public final f:I

.field public final g:I

.field public final h:I

.field public final i:F

.field public final j:I

.field public final k:[I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    new-array v0, v0, [F

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/anagh/wallpaper/livewallpaper/e;->l:[F

    .line 9
    .line 10
    return-void

    .line 11
    :array_0
    .array-data 4
        0x0
        0x0
        0x0
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
        0x0
        0x0
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
        0x0
    .end array-data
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

.method public constructor <init>(Landroid/graphics/Bitmap;)V
    .locals 11

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x12

    .line 5
    .line 6
    new-array v0, v0, [F

    .line 7
    .line 8
    iput-object v0, p0, Lcom/anagh/wallpaper/livewallpaper/e;->a:[F

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    iput v0, p0, Lcom/anagh/wallpaper/livewallpaper/e;->e:I

    .line 12
    .line 13
    iput v0, p0, Lcom/anagh/wallpaper/livewallpaper/e;->f:I

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    iput v1, p0, Lcom/anagh/wallpaper/livewallpaper/e;->g:I

    .line 17
    .line 18
    iput v1, p0, Lcom/anagh/wallpaper/livewallpaper/e;->h:I

    .line 19
    .line 20
    sget v2, Lcom/anagh/wallpaper/livewallpaper/e;->m:I

    .line 21
    .line 22
    iput v2, p0, Lcom/anagh/wallpaper/livewallpaper/e;->j:I

    .line 23
    .line 24
    iput-boolean v0, p0, Lcom/anagh/wallpaper/livewallpaper/e;->b:Z

    .line 25
    .line 26
    const/16 v3, 0x48

    .line 27
    .line 28
    invoke-static {v3}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    invoke-virtual {v3, v4}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->asFloatBuffer()Ljava/nio/FloatBuffer;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v3, v1}, Ljava/nio/FloatBuffer;->position(I)Ljava/nio/Buffer;

    .line 45
    .line 46
    .line 47
    iput-object v3, p0, Lcom/anagh/wallpaper/livewallpaper/e;->c:Ljava/nio/FloatBuffer;

    .line 48
    .line 49
    sget-object v3, Lcom/anagh/wallpaper/livewallpaper/e;->l:[F

    .line 50
    .line 51
    const/16 v4, 0x30

    .line 52
    .line 53
    invoke-static {v4}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    invoke-virtual {v4, v5}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->asFloatBuffer()Ljava/nio/FloatBuffer;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    invoke-virtual {v4, v1}, Ljava/nio/FloatBuffer;->position(I)Ljava/nio/Buffer;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v4, v3}, Ljava/nio/FloatBuffer;->put([F)Ljava/nio/FloatBuffer;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v4, v1}, Ljava/nio/FloatBuffer;->position(I)Ljava/nio/Buffer;

    .line 76
    .line 77
    .line 78
    iput-object v4, p0, Lcom/anagh/wallpaper/livewallpaper/e;->d:Ljava/nio/FloatBuffer;

    .line 79
    .line 80
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    iput v3, p0, Lcom/anagh/wallpaper/livewallpaper/e;->g:I

    .line 85
    .line 86
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    iput v4, p0, Lcom/anagh/wallpaper/livewallpaper/e;->h:I

    .line 91
    .line 92
    int-to-float v5, v3

    .line 93
    int-to-float v6, v4

    .line 94
    div-float/2addr v5, v6

    .line 95
    iput v5, p0, Lcom/anagh/wallpaper/livewallpaper/e;->i:F

    .line 96
    .line 97
    rem-int v5, v4, v2

    .line 98
    .line 99
    add-int/2addr v2, v0

    .line 100
    div-int/2addr v3, v2

    .line 101
    add-int/2addr v3, v0

    .line 102
    iput v3, p0, Lcom/anagh/wallpaper/livewallpaper/e;->e:I

    .line 103
    .line 104
    div-int/2addr v4, v2

    .line 105
    add-int/2addr v4, v0

    .line 106
    iput v4, p0, Lcom/anagh/wallpaper/livewallpaper/e;->f:I

    .line 107
    .line 108
    mul-int v2, v3, v4

    .line 109
    .line 110
    new-array v2, v2, [I

    .line 111
    .line 112
    iput-object v2, p0, Lcom/anagh/wallpaper/livewallpaper/e;->k:[I

    .line 113
    .line 114
    if-ne v3, v0, :cond_0

    .line 115
    .line 116
    if-ne v4, v0, :cond_0

    .line 117
    .line 118
    invoke-static {p1}, Lcom/bumptech/glide/d;->I(Landroid/graphics/Bitmap;)I

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    aput v0, v2, v1

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_0
    new-instance v0, Landroid/graphics/Rect;

    .line 126
    .line 127
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 128
    .line 129
    .line 130
    const/4 v2, 0x0

    .line 131
    :goto_0
    iget v3, p0, Lcom/anagh/wallpaper/livewallpaper/e;->f:I

    .line 132
    .line 133
    if-ge v2, v3, :cond_3

    .line 134
    .line 135
    const/4 v3, 0x0

    .line 136
    :goto_1
    iget v4, p0, Lcom/anagh/wallpaper/livewallpaper/e;->e:I

    .line 137
    .line 138
    if-ge v3, v4, :cond_2

    .line 139
    .line 140
    iget v4, p0, Lcom/anagh/wallpaper/livewallpaper/e;->j:I

    .line 141
    .line 142
    mul-int v6, v3, v4

    .line 143
    .line 144
    iget v7, p0, Lcom/anagh/wallpaper/livewallpaper/e;->f:I

    .line 145
    .line 146
    sub-int/2addr v7, v2

    .line 147
    add-int/lit8 v8, v7, -0x1

    .line 148
    .line 149
    mul-int v8, v8, v4

    .line 150
    .line 151
    add-int/lit8 v9, v3, 0x1

    .line 152
    .line 153
    mul-int v10, v9, v4

    .line 154
    .line 155
    mul-int v7, v7, v4

    .line 156
    .line 157
    invoke-virtual {v0, v6, v8, v10, v7}, Landroid/graphics/Rect;->set(IIII)V

    .line 158
    .line 159
    .line 160
    if-lez v5, :cond_1

    .line 161
    .line 162
    iget v4, p0, Lcom/anagh/wallpaper/livewallpaper/e;->j:I

    .line 163
    .line 164
    neg-int v4, v4

    .line 165
    add-int/2addr v4, v5

    .line 166
    invoke-virtual {v0, v1, v4}, Landroid/graphics/Rect;->offset(II)V

    .line 167
    .line 168
    .line 169
    :cond_1
    iget v4, v0, Landroid/graphics/Rect;->left:I

    .line 170
    .line 171
    iget v6, v0, Landroid/graphics/Rect;->top:I

    .line 172
    .line 173
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 174
    .line 175
    .line 176
    move-result v7

    .line 177
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 178
    .line 179
    .line 180
    move-result v8

    .line 181
    invoke-static {p1, v4, v6, v7, v8}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;

    .line 182
    .line 183
    .line 184
    move-result-object v4

    .line 185
    iget-object v6, p0, Lcom/anagh/wallpaper/livewallpaper/e;->k:[I

    .line 186
    .line 187
    iget v7, p0, Lcom/anagh/wallpaper/livewallpaper/e;->e:I

    .line 188
    .line 189
    mul-int v7, v7, v2

    .line 190
    .line 191
    add-int/2addr v7, v3

    .line 192
    invoke-static {v4}, Lcom/bumptech/glide/d;->I(Landroid/graphics/Bitmap;)I

    .line 193
    .line 194
    .line 195
    move-result v3

    .line 196
    aput v3, v6, v7

    .line 197
    .line 198
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->recycle()V

    .line 199
    .line 200
    .line 201
    move v3, v9

    .line 202
    goto :goto_1

    .line 203
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 204
    .line 205
    goto :goto_0

    .line 206
    :cond_3
    :goto_2
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    .line 207
    .line 208
    .line 209
    return-void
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


# virtual methods
.method public final a([F)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/anagh/wallpaper/livewallpaper/e;->c:Ljava/nio/FloatBuffer;

    .line 4
    .line 5
    iget v2, v0, Lcom/anagh/wallpaper/livewallpaper/e;->h:I

    .line 6
    .line 7
    iget v3, v0, Lcom/anagh/wallpaper/livewallpaper/e;->g:I

    .line 8
    .line 9
    iget v4, v0, Lcom/anagh/wallpaper/livewallpaper/e;->i:F

    .line 10
    .line 11
    iget v5, v0, Lcom/anagh/wallpaper/livewallpaper/e;->j:I

    .line 12
    .line 13
    iget-object v6, v0, Lcom/anagh/wallpaper/livewallpaper/e;->a:[F

    .line 14
    .line 15
    :try_start_0
    iget-boolean v7, v0, Lcom/anagh/wallpaper/livewallpaper/e;->b:Z

    .line 16
    .line 17
    if-nez v7, :cond_0

    .line 18
    .line 19
    goto/16 :goto_2

    .line 20
    .line 21
    :cond_0
    sget v7, Lcom/anagh/wallpaper/livewallpaper/e;->n:I

    .line 22
    .line 23
    invoke-static {v7}, Landroid/opengl/GLES20;->glUseProgram(I)V

    .line 24
    .line 25
    .line 26
    sget v7, Lcom/anagh/wallpaper/livewallpaper/e;->r:I

    .line 27
    .line 28
    const/4 v8, 0x1

    .line 29
    const/4 v9, 0x0

    .line 30
    move-object/from16 v10, p1

    .line 31
    .line 32
    invoke-static {v7, v8, v9, v10, v9}, Landroid/opengl/GLES20;->glUniformMatrix4fv(IIZ[FI)V

    .line 33
    .line 34
    .line 35
    const-string v7, "glUniformMatrix4fv"

    .line 36
    .line 37
    invoke-static {v7}, Lcom/bumptech/glide/d;->i(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    sget v7, Lcom/anagh/wallpaper/livewallpaper/e;->o:I

    .line 41
    .line 42
    invoke-static {v7}, Landroid/opengl/GLES20;->glEnableVertexAttribArray(I)V

    .line 43
    .line 44
    .line 45
    sget v10, Lcom/anagh/wallpaper/livewallpaper/e;->o:I

    .line 46
    .line 47
    iget-object v15, v0, Lcom/anagh/wallpaper/livewallpaper/e;->c:Ljava/nio/FloatBuffer;

    .line 48
    .line 49
    const/4 v13, 0x0

    .line 50
    const/16 v14, 0xc

    .line 51
    .line 52
    const/4 v11, 0x3

    .line 53
    const/16 v12, 0x1406

    .line 54
    .line 55
    invoke-static/range {v10 .. v15}, Landroid/opengl/GLES20;->glVertexAttribPointer(IIIZILjava/nio/Buffer;)V

    .line 56
    .line 57
    .line 58
    const v7, 0x84c0

    .line 59
    .line 60
    .line 61
    invoke-static {v7}, Landroid/opengl/GLES20;->glActiveTexture(I)V

    .line 62
    .line 63
    .line 64
    sget v7, Lcom/anagh/wallpaper/livewallpaper/e;->q:I

    .line 65
    .line 66
    invoke-static {v7, v9}, Landroid/opengl/GLES20;->glUniform1i(II)V

    .line 67
    .line 68
    .line 69
    sget v10, Lcom/anagh/wallpaper/livewallpaper/e;->p:I

    .line 70
    .line 71
    iget-object v15, v0, Lcom/anagh/wallpaper/livewallpaper/e;->d:Ljava/nio/FloatBuffer;

    .line 72
    .line 73
    const/4 v13, 0x0

    .line 74
    const/16 v14, 0x8

    .line 75
    .line 76
    const/4 v11, 0x2

    .line 77
    const/16 v12, 0x1406

    .line 78
    .line 79
    invoke-static/range {v10 .. v15}, Landroid/opengl/GLES20;->glVertexAttribPointer(IIIZILjava/nio/Buffer;)V

    .line 80
    .line 81
    .line 82
    sget v7, Lcom/anagh/wallpaper/livewallpaper/e;->p:I

    .line 83
    .line 84
    invoke-static {v7}, Landroid/opengl/GLES20;->glEnableVertexAttribArray(I)V

    .line 85
    .line 86
    .line 87
    const/4 v7, 0x0

    .line 88
    :goto_0
    iget v10, v0, Lcom/anagh/wallpaper/livewallpaper/e;->f:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 89
    .line 90
    if-ge v7, v10, :cond_2

    .line 91
    .line 92
    const/4 v10, 0x0

    .line 93
    :goto_1
    iget v11, v0, Lcom/anagh/wallpaper/livewallpaper/e;->e:I

    .line 94
    .line 95
    if-ge v10, v11, :cond_1

    .line 96
    .line 97
    neg-float v12, v4

    .line 98
    int-to-float v13, v10

    .line 99
    const/high16 v14, 0x40000000    # 2.0f

    .line 100
    .line 101
    mul-float v13, v13, v14

    .line 102
    .line 103
    int-to-float v15, v5

    .line 104
    mul-float v13, v13, v15

    .line 105
    .line 106
    const/16 v16, 0x1

    .line 107
    .line 108
    int-to-float v8, v3

    .line 109
    div-float/2addr v13, v8

    .line 110
    const/high16 v17, -0x40800000    # -1.0f

    .line 111
    .line 112
    add-float v13, v13, v17

    .line 113
    .line 114
    const/high16 p1, 0x40000000    # 2.0f

    .line 115
    .line 116
    const/high16 v14, 0x3f800000    # 1.0f

    .line 117
    .line 118
    :try_start_1
    invoke-static {v13, v14}, Ljava/lang/Math;->min(FF)F

    .line 119
    .line 120
    .line 121
    move-result v13

    .line 122
    mul-float v13, v13, v12

    .line 123
    .line 124
    const/16 v18, 0x9

    .line 125
    .line 126
    aput v13, v6, v18

    .line 127
    .line 128
    const/16 v18, 0x3

    .line 129
    .line 130
    aput v13, v6, v18

    .line 131
    .line 132
    aput v13, v6, v9

    .line 133
    .line 134
    add-int/lit8 v13, v7, 0x1

    .line 135
    .line 136
    int-to-float v13, v13

    .line 137
    mul-float v13, v13, p1

    .line 138
    .line 139
    mul-float v13, v13, v15

    .line 140
    .line 141
    int-to-float v9, v2

    .line 142
    div-float/2addr v13, v9

    .line 143
    add-float v13, v13, v17

    .line 144
    .line 145
    invoke-static {v13, v14}, Ljava/lang/Math;->min(FF)F

    .line 146
    .line 147
    .line 148
    move-result v13

    .line 149
    const/16 v19, 0x10

    .line 150
    .line 151
    aput v13, v6, v19

    .line 152
    .line 153
    const/16 v19, 0xa

    .line 154
    .line 155
    aput v13, v6, v19

    .line 156
    .line 157
    aput v13, v6, v16

    .line 158
    .line 159
    add-int/lit8 v13, v10, 0x1

    .line 160
    .line 161
    int-to-float v14, v13

    .line 162
    mul-float v14, v14, p1

    .line 163
    .line 164
    mul-float v14, v14, v15

    .line 165
    .line 166
    div-float/2addr v14, v8

    .line 167
    add-float v14, v14, v17

    .line 168
    .line 169
    const/high16 v8, 0x3f800000    # 1.0f

    .line 170
    .line 171
    invoke-static {v14, v8}, Ljava/lang/Math;->min(FF)F

    .line 172
    .line 173
    .line 174
    move-result v14

    .line 175
    mul-float v12, v12, v14

    .line 176
    .line 177
    const/16 v8, 0xf

    .line 178
    .line 179
    aput v12, v6, v8

    .line 180
    .line 181
    const/16 v8, 0xc

    .line 182
    .line 183
    aput v12, v6, v8

    .line 184
    .line 185
    const/4 v8, 0x6

    .line 186
    aput v12, v6, v8

    .line 187
    .line 188
    int-to-float v8, v7

    .line 189
    mul-float v8, v8, p1

    .line 190
    .line 191
    mul-float v8, v8, v15

    .line 192
    .line 193
    div-float/2addr v8, v9

    .line 194
    add-float v8, v8, v17

    .line 195
    .line 196
    const/high16 v9, 0x3f800000    # 1.0f

    .line 197
    .line 198
    invoke-static {v8, v9}, Ljava/lang/Math;->min(FF)F

    .line 199
    .line 200
    .line 201
    move-result v8

    .line 202
    const/16 v9, 0xd

    .line 203
    .line 204
    aput v8, v6, v9

    .line 205
    .line 206
    const/4 v9, 0x7

    .line 207
    aput v8, v6, v9

    .line 208
    .line 209
    const/4 v9, 0x4

    .line 210
    aput v8, v6, v9

    .line 211
    .line 212
    invoke-virtual {v1, v6}, Ljava/nio/FloatBuffer;->put([F)Ljava/nio/FloatBuffer;

    .line 213
    .line 214
    .line 215
    const/4 v8, 0x0

    .line 216
    invoke-virtual {v1, v8}, Ljava/nio/FloatBuffer;->position(I)Ljava/nio/Buffer;

    .line 217
    .line 218
    .line 219
    iget-object v8, v0, Lcom/anagh/wallpaper/livewallpaper/e;->k:[I

    .line 220
    .line 221
    mul-int v11, v11, v7

    .line 222
    .line 223
    add-int/2addr v11, v10

    .line 224
    aget v8, v8, v11

    .line 225
    .line 226
    const/16 v10, 0xde1

    .line 227
    .line 228
    invoke-static {v10, v8}, Landroid/opengl/GLES20;->glBindTexture(II)V

    .line 229
    .line 230
    .line 231
    const-string v8, "glBindTexture"

    .line 232
    .line 233
    invoke-static {v8}, Lcom/bumptech/glide/d;->i(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    array-length v8, v6

    .line 237
    div-int/lit8 v8, v8, 0x3

    .line 238
    .line 239
    const/4 v10, 0x0

    .line 240
    invoke-static {v9, v10, v8}, Landroid/opengl/GLES20;->glDrawArrays(III)V

    .line 241
    .line 242
    .line 243
    move v10, v13

    .line 244
    const/4 v8, 0x1

    .line 245
    const/4 v9, 0x0

    .line 246
    goto/16 :goto_1

    .line 247
    .line 248
    :cond_1
    const/4 v10, 0x0

    .line 249
    const/16 v16, 0x1

    .line 250
    .line 251
    add-int/lit8 v7, v7, 0x1

    .line 252
    .line 253
    const/4 v8, 0x1

    .line 254
    const/4 v9, 0x0

    .line 255
    goto/16 :goto_0

    .line 256
    .line 257
    :cond_2
    sget v1, Lcom/anagh/wallpaper/livewallpaper/e;->o:I

    .line 258
    .line 259
    invoke-static {v1}, Landroid/opengl/GLES20;->glDisableVertexAttribArray(I)V

    .line 260
    .line 261
    .line 262
    sget v1, Lcom/anagh/wallpaper/livewallpaper/e;->p:I

    .line 263
    .line 264
    invoke-static {v1}, Landroid/opengl/GLES20;->glDisableVertexAttribArray(I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 265
    .line 266
    .line 267
    :catchall_0
    :goto_2
    return-void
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
