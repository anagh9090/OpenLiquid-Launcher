.class public final Lw3/n0;
.super Landroid/os/Handler;
.source "SourceFile"


# instance fields
.field public final a:Landroid/view/animation/DecelerateInterpolator;

.field public final b:Landroid/app/WallpaperManager;

.field public c:F

.field public d:Z

.field public e:J

.field public f:F

.field public g:F

.field public h:F

.field public i:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    .line 1
    sget-object v0, Lw3/j0;->d:Landroid/os/HandlerThread;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/os/HandlerThread;

    .line 6
    .line 7
    const-string v1, "UiThreadHelper"

    .line 8
    .line 9
    const/4 v2, -0x2

    .line 10
    invoke-direct {v0, v1, v2}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lw3/j0;->d:Landroid/os/HandlerThread;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 16
    .line 17
    .line 18
    :cond_0
    sget-object v0, Lw3/j0;->d:Landroid/os/HandlerThread;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-direct {p0, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 25
    .line 26
    .line 27
    const/high16 v0, 0x3f000000    # 0.5f

    .line 28
    .line 29
    iput v0, p0, Lw3/n0;->c:F

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    iput-boolean v0, p0, Lw3/n0;->i:Z

    .line 33
    .line 34
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 35
    .line 36
    const/high16 v1, 0x3fc00000    # 1.5f

    .line 37
    .line 38
    invoke-direct {v0, v1}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    .line 39
    .line 40
    .line 41
    iput-object v0, p0, Lw3/n0;->a:Landroid/view/animation/DecelerateInterpolator;

    .line 42
    .line 43
    invoke-static {p1}, Landroid/app/WallpaperManager;->getInstance(Landroid/content/Context;)Landroid/app/WallpaperManager;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p0, Lw3/n0;->b:Landroid/app/WallpaperManager;

    .line 48
    .line 49
    return-void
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


# virtual methods
.method public final a(Landroid/os/IBinder;)V
    .locals 5

    .line 1
    :try_start_0
    iget-object v0, p0, Lw3/n0;->b:Landroid/app/WallpaperManager;

    .line 2
    .line 3
    iget v1, p0, Lw3/n0;->c:F

    .line 4
    .line 5
    const/high16 v2, 0x3f000000    # 0.5f

    .line 6
    .line 7
    invoke-virtual {v0, p1, v1, v2}, Landroid/app/WallpaperManager;->setWallpaperOffsets(Landroid/os/IBinder;FF)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Lcom/anagh/openliquid/internal/T1;->j:Lcom/anagh/openliquid/internal/T1;

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/T1;->d()Lcom/anagh/openliquid/internal/Launcher;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto :goto_2

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    :goto_0
    if-eqz p1, :cond_3

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/app/Activity;->isDestroyed()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_3

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    iget v1, p0, Lw3/n0;->c:F

    .line 37
    .line 38
    const/high16 v2, 0x3f800000    # 1.0f

    .line 39
    .line 40
    invoke-static {v2, v1}, Ljava/lang/Math;->min(FF)F

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    const/4 v2, 0x0

    .line 45
    invoke-static {v2, v1}, Ljava/lang/Math;->max(FF)F

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    iput v1, v0, Ll3/f;->n:F

    .line 50
    .line 51
    iget-object v2, v0, Ll3/f;->e:Landroid/util/DisplayMetrics;

    .line 52
    .line 53
    iget v2, v2, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 54
    .line 55
    const/4 v3, 0x0

    .line 56
    if-lez v2, :cond_1

    .line 57
    .line 58
    iget v4, v0, Ll3/f;->j:I

    .line 59
    .line 60
    sub-int/2addr v4, v2

    .line 61
    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    goto :goto_1

    .line 66
    :cond_1
    const/4 v2, 0x0

    .line 67
    :goto_1
    if-lez v2, :cond_2

    .line 68
    .line 69
    int-to-float v2, v2

    .line 70
    mul-float v2, v2, v1

    .line 71
    .line 72
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    neg-int v3, v1

    .line 77
    :cond_2
    iget v1, v0, Ll3/f;->l:I

    .line 78
    .line 79
    if-eq v3, v1, :cond_3

    .line 80
    .line 81
    iput v3, v0, Ll3/f;->l:I

    .line 82
    .line 83
    new-instance v0, Lt3/b;

    .line 84
    .line 85
    const/4 v1, 0x2

    .line 86
    invoke-direct {v0, v1, p1}, Lt3/b;-><init>(ILjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    :cond_3
    return-void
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

.method public final handleMessage(Landroid/os/Message;)V
    .locals 11

    .line 1
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/os/IBinder;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_3

    .line 8
    .line 9
    :cond_0
    iget v1, p1, Landroid/os/Message;->what:I

    .line 10
    .line 11
    iget-object v2, p0, Lw3/n0;->b:Landroid/app/WallpaperManager;

    .line 12
    .line 13
    const/4 v3, 0x3

    .line 14
    const/high16 v4, 0x3f800000    # 1.0f

    .line 15
    .line 16
    const/4 v5, 0x0

    .line 17
    const/4 v6, 0x1

    .line 18
    if-eq v1, v6, :cond_5

    .line 19
    .line 20
    const/4 v7, 0x2

    .line 21
    if-eq v1, v7, :cond_6

    .line 22
    .line 23
    if-eq v1, v3, :cond_7

    .line 24
    .line 25
    const/4 v3, 0x4

    .line 26
    if-eq v1, v3, :cond_3

    .line 27
    .line 28
    const/4 p1, 0x5

    .line 29
    if-eq v1, p1, :cond_1

    .line 30
    .line 31
    goto/16 :goto_3

    .line 32
    .line 33
    :cond_1
    iget p1, p0, Lw3/n0;->c:F

    .line 34
    .line 35
    iget v1, p0, Lw3/n0;->g:F

    .line 36
    .line 37
    invoke-static {p1, v1}, Ljava/lang/Float;->compare(FF)I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    iget p1, p0, Lw3/n0;->g:F

    .line 44
    .line 45
    iput p1, p0, Lw3/n0;->c:F

    .line 46
    .line 47
    invoke-virtual {p0, v0}, Lw3/n0;->a(Landroid/os/IBinder;)V

    .line 48
    .line 49
    .line 50
    :cond_2
    iput-boolean v5, p0, Lw3/n0;->d:Z

    .line 51
    .line 52
    return-void

    .line 53
    :cond_3
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 54
    .line 55
    if-le p1, v6, :cond_4

    .line 56
    .line 57
    sub-int/2addr p1, v6

    .line 58
    int-to-float p1, p1

    .line 59
    div-float p1, v4, p1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_4
    const/high16 p1, 0x3f800000    # 1.0f

    .line 63
    .line 64
    :goto_0
    iput p1, p0, Lw3/n0;->h:F

    .line 65
    .line 66
    iput-boolean v5, p0, Lw3/n0;->i:Z

    .line 67
    .line 68
    invoke-virtual {v2, p1, v4}, Landroid/app/WallpaperManager;->setWallpaperOffsetSteps(FF)V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :cond_5
    iput-boolean v6, p0, Lw3/n0;->d:Z

    .line 73
    .line 74
    iget v1, p0, Lw3/n0;->c:F

    .line 75
    .line 76
    iput v1, p0, Lw3/n0;->f:F

    .line 77
    .line 78
    invoke-virtual {p1}, Landroid/os/Message;->getWhen()J

    .line 79
    .line 80
    .line 81
    move-result-wide v7

    .line 82
    iput-wide v7, p0, Lw3/n0;->e:J

    .line 83
    .line 84
    :cond_6
    iget v1, p1, Landroid/os/Message;->arg1:I

    .line 85
    .line 86
    int-to-float v1, v1

    .line 87
    iget p1, p1, Landroid/os/Message;->arg2:I

    .line 88
    .line 89
    int-to-float p1, p1

    .line 90
    div-float/2addr v1, p1

    .line 91
    iput v1, p0, Lw3/n0;->g:F

    .line 92
    .line 93
    :cond_7
    iget p1, p0, Lw3/n0;->c:F

    .line 94
    .line 95
    iget-boolean v1, p0, Lw3/n0;->d:Z

    .line 96
    .line 97
    if-eqz v1, :cond_9

    .line 98
    .line 99
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 100
    .line 101
    .line 102
    move-result-wide v7

    .line 103
    iget-wide v9, p0, Lw3/n0;->e:J

    .line 104
    .line 105
    sub-long/2addr v7, v9

    .line 106
    long-to-float v1, v7

    .line 107
    const/high16 v9, 0x437a0000    # 250.0f

    .line 108
    .line 109
    div-float/2addr v1, v9

    .line 110
    iget-object v9, p0, Lw3/n0;->a:Landroid/view/animation/DecelerateInterpolator;

    .line 111
    .line 112
    invoke-virtual {v9, v1}, Landroid/view/animation/DecelerateInterpolator;->getInterpolation(F)F

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    iget v9, p0, Lw3/n0;->f:F

    .line 117
    .line 118
    iget v10, p0, Lw3/n0;->g:F

    .line 119
    .line 120
    invoke-static {v10, v9, v1, v9}, Lw3/a0;->a(FFFF)F

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    iput v1, p0, Lw3/n0;->c:F

    .line 125
    .line 126
    const-wide/16 v9, 0xfa

    .line 127
    .line 128
    cmp-long v1, v7, v9

    .line 129
    .line 130
    if-gez v1, :cond_8

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_8
    const/4 v6, 0x0

    .line 134
    :goto_1
    iput-boolean v6, p0, Lw3/n0;->d:Z

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_9
    iget v1, p0, Lw3/n0;->g:F

    .line 138
    .line 139
    iput v1, p0, Lw3/n0;->c:F

    .line 140
    .line 141
    :goto_2
    iget v1, p0, Lw3/n0;->c:F

    .line 142
    .line 143
    invoke-static {v1, p1}, Ljava/lang/Float;->compare(FF)I

    .line 144
    .line 145
    .line 146
    move-result p1

    .line 147
    if-eqz p1, :cond_a

    .line 148
    .line 149
    invoke-virtual {p0, v0}, Lw3/n0;->a(Landroid/os/IBinder;)V

    .line 150
    .line 151
    .line 152
    iget-boolean p1, p0, Lw3/n0;->i:Z

    .line 153
    .line 154
    if-eqz p1, :cond_a

    .line 155
    .line 156
    iget p1, p0, Lw3/n0;->h:F

    .line 157
    .line 158
    const/4 v1, 0x0

    .line 159
    cmpl-float v1, p1, v1

    .line 160
    .line 161
    if-lez v1, :cond_a

    .line 162
    .line 163
    invoke-virtual {v2, p1, v4}, Landroid/app/WallpaperManager;->setWallpaperOffsetSteps(FF)V

    .line 164
    .line 165
    .line 166
    iput-boolean v5, p0, Lw3/n0;->i:Z

    .line 167
    .line 168
    :cond_a
    iget-boolean p1, p0, Lw3/n0;->d:Z

    .line 169
    .line 170
    if-eqz p1, :cond_b

    .line 171
    .line 172
    invoke-static {p0, v3, v0}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 177
    .line 178
    .line 179
    :cond_b
    :goto_3
    return-void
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
