.class public final LU3/f;
.super Ljava/lang/Thread;
.source "SourceFile"


# instance fields
.field public final A:Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;

.field public B:LU3/e;

.field public final k:LR0/f;

.field public l:Landroid/view/SurfaceHolder;

.field public m:Z

.field public n:LU3/f;

.field public final o:LU3/a;

.field public final p:LU3/c;

.field public final q:LU3/d;

.field public r:Z

.field public s:Z

.field public t:Z

.field public u:Z

.field public v:Z

.field public w:I

.field public x:I

.field public y:I

.field public z:Z


# direct methods
.method public constructor <init>(Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;LU3/a;LU3/c;LU3/d;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LR0/f;

    .line 5
    .line 6
    const/16 v1, 0x12

    .line 7
    .line 8
    invoke-direct {v0, v1, p0}, LR0/f;-><init>(ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LU3/f;->k:LR0/f;

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, LU3/f;->r:Z

    .line 15
    .line 16
    new-instance v1, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    iput-boolean v1, p0, LU3/f;->m:Z

    .line 23
    .line 24
    iput v1, p0, LU3/f;->w:I

    .line 25
    .line 26
    iput v1, p0, LU3/f;->x:I

    .line 27
    .line 28
    iput-boolean v0, p0, LU3/f;->z:Z

    .line 29
    .line 30
    iput v0, p0, LU3/f;->y:I

    .line 31
    .line 32
    iput-object p1, p0, LU3/f;->A:Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;

    .line 33
    .line 34
    iput-object p2, p0, LU3/f;->o:LU3/a;

    .line 35
    .line 36
    iput-object p3, p0, LU3/f;->p:LU3/c;

    .line 37
    .line 38
    iput-object p4, p0, LU3/f;->q:LU3/d;

    .line 39
    .line 40
    return-void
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


# virtual methods
.method public final a()V
    .locals 11

    .line 1
    new-instance v0, LU3/e;

    .line 2
    .line 3
    iget-object v1, p0, LU3/f;->o:LU3/a;

    .line 4
    .line 5
    iget-object v2, p0, LU3/f;->p:LU3/c;

    .line 6
    .line 7
    iget-object v3, p0, LU3/f;->q:LU3/d;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, v0, LU3/e;->f:Ljava/lang/Object;

    .line 13
    .line 14
    iput-object v2, v0, LU3/e;->g:Ljava/lang/Object;

    .line 15
    .line 16
    iput-object v3, v0, LU3/e;->h:Ljava/lang/Object;

    .line 17
    .line 18
    iput-object v0, p0, LU3/f;->B:LU3/e;

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    const/4 v1, 0x0

    .line 22
    const/4 v2, 0x1

    .line 23
    const/4 v3, 0x1

    .line 24
    :cond_0
    :goto_0
    :try_start_0
    invoke-virtual {p0}, LU3/f;->b()Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-nez v4, :cond_c

    .line 29
    .line 30
    iget-object v4, p0, LU3/f;->k:LR0/f;

    .line 31
    .line 32
    monitor-enter v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 33
    const/4 v5, 0x0

    .line 34
    const/4 v6, 0x0

    .line 35
    :goto_1
    :try_start_1
    iget-boolean v7, p0, LU3/f;->s:Z

    .line 36
    .line 37
    if-eqz v7, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0}, LU3/f;->c()V

    .line 40
    .line 41
    .line 42
    goto :goto_2

    .line 43
    :catchall_0
    move-exception v0

    .line 44
    goto/16 :goto_5

    .line 45
    .line 46
    :cond_1
    :goto_2
    iget-boolean v7, p0, LU3/f;->t:Z

    .line 47
    .line 48
    if-nez v7, :cond_2

    .line 49
    .line 50
    iget-boolean v7, p0, LU3/f;->u:Z

    .line 51
    .line 52
    if-nez v7, :cond_3

    .line 53
    .line 54
    invoke-virtual {p0}, LU3/f;->c()V

    .line 55
    .line 56
    .line 57
    iput-boolean v0, p0, LU3/f;->u:Z

    .line 58
    .line 59
    iget-object v7, p0, LU3/f;->k:LR0/f;

    .line 60
    .line 61
    invoke-virtual {v7}, Ljava/lang/Object;->notifyAll()V

    .line 62
    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_2
    iget-boolean v7, p0, LU3/f;->v:Z

    .line 66
    .line 67
    if-nez v7, :cond_3

    .line 68
    .line 69
    iget-object v7, p0, LU3/f;->k:LR0/f;

    .line 70
    .line 71
    invoke-virtual {v7, p0}, LR0/f;->H(LU3/f;)Z

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    if-eqz v7, :cond_3

    .line 76
    .line 77
    iput-boolean v0, p0, LU3/f;->v:Z

    .line 78
    .line 79
    iget-object v6, p0, LU3/f;->B:LU3/e;

    .line 80
    .line 81
    invoke-virtual {v6}, LU3/e;->c()V

    .line 82
    .line 83
    .line 84
    iput-boolean v0, p0, LU3/f;->z:Z

    .line 85
    .line 86
    const/4 v6, 0x1

    .line 87
    :cond_3
    :goto_3
    iget-boolean v7, p0, LU3/f;->m:Z

    .line 88
    .line 89
    if-eqz v7, :cond_4

    .line 90
    .line 91
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 92
    iget-object v0, p0, LU3/f;->k:LR0/f;

    .line 93
    .line 94
    monitor-enter v0

    .line 95
    :try_start_2
    invoke-virtual {p0}, LU3/f;->c()V

    .line 96
    .line 97
    .line 98
    iget-object v1, p0, LU3/f;->B:LU3/e;

    .line 99
    .line 100
    invoke-virtual {v1}, LU3/e;->b()V

    .line 101
    .line 102
    .line 103
    monitor-exit v0

    .line 104
    return-void

    .line 105
    :catchall_1
    move-exception v1

    .line 106
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 107
    throw v1

    .line 108
    :cond_4
    :try_start_3
    iget-boolean v7, p0, LU3/f;->s:Z

    .line 109
    .line 110
    if-nez v7, :cond_b

    .line 111
    .line 112
    iget-boolean v7, p0, LU3/f;->t:Z

    .line 113
    .line 114
    if-eqz v7, :cond_b

    .line 115
    .line 116
    iget-boolean v8, p0, LU3/f;->v:Z

    .line 117
    .line 118
    if-eqz v8, :cond_b

    .line 119
    .line 120
    iget v8, p0, LU3/f;->w:I

    .line 121
    .line 122
    if-lez v8, :cond_b

    .line 123
    .line 124
    iget v9, p0, LU3/f;->x:I

    .line 125
    .line 126
    if-lez v9, :cond_b

    .line 127
    .line 128
    iget-boolean v10, p0, LU3/f;->z:Z

    .line 129
    .line 130
    if-nez v10, :cond_5

    .line 131
    .line 132
    iget v10, p0, LU3/f;->y:I

    .line 133
    .line 134
    if-ne v10, v0, :cond_b

    .line 135
    .line 136
    :cond_5
    iget-boolean v10, p0, LU3/f;->r:Z

    .line 137
    .line 138
    iput-boolean v5, p0, LU3/f;->r:Z

    .line 139
    .line 140
    iput-boolean v5, p0, LU3/f;->z:Z

    .line 141
    .line 142
    if-eqz v7, :cond_6

    .line 143
    .line 144
    iget-boolean v7, p0, LU3/f;->u:Z

    .line 145
    .line 146
    if-eqz v7, :cond_6

    .line 147
    .line 148
    iput-boolean v5, p0, LU3/f;->u:Z

    .line 149
    .line 150
    iget-object v7, p0, LU3/f;->k:LR0/f;

    .line 151
    .line 152
    invoke-virtual {v7}, Ljava/lang/Object;->notifyAll()V

    .line 153
    .line 154
    .line 155
    const/4 v10, 0x1

    .line 156
    :cond_6
    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 157
    if-eqz v6, :cond_7

    .line 158
    .line 159
    const/4 v2, 0x1

    .line 160
    const/4 v10, 0x1

    .line 161
    :cond_7
    if-eqz v10, :cond_8

    .line 162
    .line 163
    :try_start_4
    iget-object v1, p0, LU3/f;->B:LU3/e;

    .line 164
    .line 165
    iget-object v3, p0, LU3/f;->l:Landroid/view/SurfaceHolder;

    .line 166
    .line 167
    invoke-virtual {v1, v3}, LU3/e;->a(Landroid/view/SurfaceHolder;)Ljavax/microedition/khronos/opengles/GL;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    check-cast v1, Ljavax/microedition/khronos/opengles/GL10;

    .line 172
    .line 173
    const/4 v3, 0x1

    .line 174
    goto :goto_4

    .line 175
    :catchall_2
    move-exception v0

    .line 176
    goto :goto_6

    .line 177
    :cond_8
    :goto_4
    if-eqz v2, :cond_9

    .line 178
    .line 179
    iget-object v2, p0, LU3/f;->A:Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;

    .line 180
    .line 181
    iget-object v4, p0, LU3/f;->B:LU3/e;

    .line 182
    .line 183
    iget-object v4, v4, LU3/e;->a:Ljava/lang/Object;

    .line 184
    .line 185
    check-cast v4, Ljavax/microedition/khronos/egl/EGLConfig;

    .line 186
    .line 187
    invoke-interface {v2, v1, v4}, Landroid/opengl/GLSurfaceView$Renderer;->onSurfaceCreated(Ljavax/microedition/khronos/opengles/GL10;Ljavax/microedition/khronos/egl/EGLConfig;)V

    .line 188
    .line 189
    .line 190
    const/4 v2, 0x0

    .line 191
    :cond_9
    if-eqz v3, :cond_a

    .line 192
    .line 193
    iget-object v3, p0, LU3/f;->A:Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;

    .line 194
    .line 195
    invoke-interface {v3, v1, v8, v9}, Landroid/opengl/GLSurfaceView$Renderer;->onSurfaceChanged(Ljavax/microedition/khronos/opengles/GL10;II)V

    .line 196
    .line 197
    .line 198
    const/4 v3, 0x0

    .line 199
    :cond_a
    if-lez v8, :cond_0

    .line 200
    .line 201
    if-lez v9, :cond_0

    .line 202
    .line 203
    iget-object v4, p0, LU3/f;->A:Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;

    .line 204
    .line 205
    invoke-interface {v4, v1}, Landroid/opengl/GLSurfaceView$Renderer;->onDrawFrame(Ljavax/microedition/khronos/opengles/GL10;)V

    .line 206
    .line 207
    .line 208
    iget-object v4, p0, LU3/f;->B:LU3/e;

    .line 209
    .line 210
    iget-object v5, v4, LU3/e;->b:Ljava/lang/Object;

    .line 211
    .line 212
    check-cast v5, Ljavax/microedition/khronos/egl/EGL10;

    .line 213
    .line 214
    iget-object v6, v4, LU3/e;->c:Ljava/lang/Object;

    .line 215
    .line 216
    check-cast v6, Ljavax/microedition/khronos/egl/EGLDisplay;

    .line 217
    .line 218
    iget-object v7, v4, LU3/e;->d:Ljava/lang/Object;

    .line 219
    .line 220
    check-cast v7, Ljavax/microedition/khronos/egl/EGLSurface;

    .line 221
    .line 222
    invoke-interface {v5, v6, v7}, Ljavax/microedition/khronos/egl/EGL10;->eglSwapBuffers(Ljavax/microedition/khronos/egl/EGLDisplay;Ljavax/microedition/khronos/egl/EGLSurface;)Z

    .line 223
    .line 224
    .line 225
    iget-object v4, v4, LU3/e;->b:Ljava/lang/Object;

    .line 226
    .line 227
    check-cast v4, Ljavax/microedition/khronos/egl/EGL10;

    .line 228
    .line 229
    invoke-interface {v4}, Ljavax/microedition/khronos/egl/EGL10;->eglGetError()I

    .line 230
    .line 231
    .line 232
    const-wide/16 v4, 0xa

    .line 233
    .line 234
    invoke-static {v4, v5}, Ljava/lang/Thread;->sleep(J)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 235
    .line 236
    .line 237
    goto/16 :goto_0

    .line 238
    .line 239
    :cond_b
    :try_start_5
    iget-object v7, p0, LU3/f;->k:LR0/f;

    .line 240
    .line 241
    invoke-virtual {v7}, Ljava/lang/Object;->wait()V

    .line 242
    .line 243
    .line 244
    goto/16 :goto_1

    .line 245
    .line 246
    :goto_5
    monitor-exit v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 247
    :try_start_6
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 248
    :cond_c
    iget-object v0, p0, LU3/f;->k:LR0/f;

    .line 249
    .line 250
    monitor-enter v0

    .line 251
    :try_start_7
    invoke-virtual {p0}, LU3/f;->c()V

    .line 252
    .line 253
    .line 254
    iget-object v1, p0, LU3/f;->B:LU3/e;

    .line 255
    .line 256
    invoke-virtual {v1}, LU3/e;->b()V

    .line 257
    .line 258
    .line 259
    monitor-exit v0

    .line 260
    return-void

    .line 261
    :catchall_3
    move-exception v1

    .line 262
    monitor-exit v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 263
    throw v1

    .line 264
    :goto_6
    iget-object v1, p0, LU3/f;->k:LR0/f;

    .line 265
    .line 266
    monitor-enter v1

    .line 267
    :try_start_8
    invoke-virtual {p0}, LU3/f;->c()V

    .line 268
    .line 269
    .line 270
    iget-object v2, p0, LU3/f;->B:LU3/e;

    .line 271
    .line 272
    invoke-virtual {v2}, LU3/e;->b()V

    .line 273
    .line 274
    .line 275
    monitor-exit v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 276
    throw v0

    .line 277
    :catchall_4
    move-exception v0

    .line 278
    :try_start_9
    monitor-exit v1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 279
    throw v0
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

.method public final b()Z
    .locals 2

    .line 1
    iget-object v0, p0, LU3/f;->k:LR0/f;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, LU3/f;->m:Z

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return v1

    .line 8
    :catchall_0
    move-exception v1

    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw v1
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

.method public final c()V
    .locals 6

    .line 1
    iget-boolean v0, p0, LU3/f;->v:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, LU3/f;->v:Z

    .line 7
    .line 8
    iget-object v0, p0, LU3/f;->B:LU3/e;

    .line 9
    .line 10
    iget-object v1, v0, LU3/e;->d:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Ljavax/microedition/khronos/egl/EGLSurface;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    sget-object v3, Ljavax/microedition/khronos/egl/EGL10;->EGL_NO_SURFACE:Ljavax/microedition/khronos/egl/EGLSurface;

    .line 18
    .line 19
    if-eq v1, v3, :cond_0

    .line 20
    .line 21
    iget-object v1, v0, LU3/e;->b:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v1, Ljavax/microedition/khronos/egl/EGL10;

    .line 24
    .line 25
    iget-object v4, v0, LU3/e;->c:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v4, Ljavax/microedition/khronos/egl/EGLDisplay;

    .line 28
    .line 29
    sget-object v5, Ljavax/microedition/khronos/egl/EGL10;->EGL_NO_CONTEXT:Ljavax/microedition/khronos/egl/EGLContext;

    .line 30
    .line 31
    invoke-interface {v1, v4, v3, v3, v5}, Ljavax/microedition/khronos/egl/EGL10;->eglMakeCurrent(Ljavax/microedition/khronos/egl/EGLDisplay;Ljavax/microedition/khronos/egl/EGLSurface;Ljavax/microedition/khronos/egl/EGLSurface;Ljavax/microedition/khronos/egl/EGLContext;)Z

    .line 32
    .line 33
    .line 34
    iget-object v1, v0, LU3/e;->b:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v1, Ljavax/microedition/khronos/egl/EGL10;

    .line 37
    .line 38
    iget-object v3, v0, LU3/e;->c:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v3, Ljavax/microedition/khronos/egl/EGLDisplay;

    .line 41
    .line 42
    iget-object v4, v0, LU3/e;->d:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v4, Ljavax/microedition/khronos/egl/EGLSurface;

    .line 45
    .line 46
    iget-object v5, v0, LU3/e;->h:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v5, LU3/d;

    .line 49
    .line 50
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    invoke-interface {v1, v3, v4}, Ljavax/microedition/khronos/egl/EGL10;->eglDestroySurface(Ljavax/microedition/khronos/egl/EGLDisplay;Ljavax/microedition/khronos/egl/EGLSurface;)Z

    .line 54
    .line 55
    .line 56
    iput-object v2, v0, LU3/e;->d:Ljava/lang/Object;

    .line 57
    .line 58
    :cond_0
    iget-object v0, p0, LU3/f;->k:LR0/f;

    .line 59
    .line 60
    monitor-enter v0

    .line 61
    :try_start_0
    iget-object v1, v0, LR0/f;->l:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v1, LU3/f;

    .line 64
    .line 65
    iget-object v3, v1, LU3/f;->n:LU3/f;

    .line 66
    .line 67
    if-ne v3, p0, :cond_1

    .line 68
    .line 69
    iput-object v2, v1, LU3/f;->n:LU3/f;

    .line 70
    .line 71
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    .line 73
    .line 74
    monitor-exit v0

    .line 75
    return-void

    .line 76
    :catchall_0
    move-exception v1

    .line 77
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 78
    throw v1

    .line 79
    :cond_2
    return-void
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
.end method

.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LU3/f;->k:LR0/f;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v2, "GLThread "

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Thread;->getId()J

    .line 11
    .line 12
    .line 13
    move-result-wide v2

    .line 14
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {p0, v1}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :try_start_0
    invoke-virtual {p0}, LU3/f;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p0}, LR0/f;->F(LU3/f;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :catchall_0
    invoke-virtual {v0, p0}, LR0/f;->F(LU3/f;)V

    .line 32
    .line 33
    .line 34
    return-void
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
.end method
