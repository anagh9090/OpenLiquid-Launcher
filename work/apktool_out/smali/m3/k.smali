.class public final Lm3/k;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public A:Z

.field public B:Z

.field public C:Z

.field public D:Z

.field public E:I

.field public F:I

.field public G:Ljava/lang/ref/WeakReference;

.field public H:Lcom/anagh/openliquid/internal/A0;

.field public I:J

.field public J:J

.field public final K:LB3/l;

.field public final a:Ljava/lang/ref/WeakReference;

.field public final b:Ljava/lang/ref/WeakReference;

.field public final c:[Landroid/view/View;

.field public final d:[I

.field public final e:[I

.field public final f:[I

.field public final g:Landroid/graphics/Rect;

.field public final h:Landroid/graphics/Rect;

.field public i:Landroid/graphics/Bitmap;

.field public j:Landroid/graphics/Bitmap;

.field public k:Landroid/graphics/Canvas;

.field public l:Landroid/graphics/Bitmap;

.field public m:Landroid/graphics/Canvas;

.field public n:Landroid/graphics/Bitmap;

.field public o:Landroid/graphics/Canvas;

.field public p:Landroid/graphics/Bitmap;

.field public q:Landroid/graphics/Canvas;

.field public r:I

.field public s:I

.field public t:I

.field public u:I

.field public v:Lcom/google/android/renderscript/Range2d;

.field public w:I

.field public x:I

.field public y:I

.field public z:Z


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/core/LiquidGlassView;Lcom/anagh/openliquid/internal/DragLayer;Landroid/graphics/Bitmap;[Landroid/view/View;)V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    new-array v1, v0, [I

    .line 6
    .line 7
    iput-object v1, p0, Lm3/k;->e:[I

    .line 8
    .line 9
    new-array v0, v0, [I

    .line 10
    .line 11
    iput-object v0, p0, Lm3/k;->f:[I

    .line 12
    .line 13
    new-instance v0, Landroid/graphics/Rect;

    .line 14
    .line 15
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lm3/k;->g:Landroid/graphics/Rect;

    .line 19
    .line 20
    new-instance v0, Landroid/graphics/Rect;

    .line 21
    .line 22
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lm3/k;->h:Landroid/graphics/Rect;

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iput v0, p0, Lm3/k;->r:I

    .line 29
    .line 30
    iput v0, p0, Lm3/k;->s:I

    .line 31
    .line 32
    iput v0, p0, Lm3/k;->t:I

    .line 33
    .line 34
    iput v0, p0, Lm3/k;->u:I

    .line 35
    .line 36
    const/4 v1, -0x1

    .line 37
    iput v1, p0, Lm3/k;->w:I

    .line 38
    .line 39
    iput v1, p0, Lm3/k;->x:I

    .line 40
    .line 41
    iput v0, p0, Lm3/k;->y:I

    .line 42
    .line 43
    iput-boolean v0, p0, Lm3/k;->z:Z

    .line 44
    .line 45
    iput-boolean v0, p0, Lm3/k;->A:Z

    .line 46
    .line 47
    iput-boolean v0, p0, Lm3/k;->B:Z

    .line 48
    .line 49
    iput-boolean v0, p0, Lm3/k;->C:Z

    .line 50
    .line 51
    iput-boolean v0, p0, Lm3/k;->D:Z

    .line 52
    .line 53
    const/4 v1, 0x6

    .line 54
    iput v1, p0, Lm3/k;->E:I

    .line 55
    .line 56
    const/4 v1, 0x4

    .line 57
    iput v1, p0, Lm3/k;->F:I

    .line 58
    .line 59
    const-wide/16 v1, 0x0

    .line 60
    .line 61
    iput-wide v1, p0, Lm3/k;->I:J

    .line 62
    .line 63
    iput-wide v1, p0, Lm3/k;->J:J

    .line 64
    .line 65
    new-instance v1, LB3/l;

    .line 66
    .line 67
    const/16 v2, 0x16

    .line 68
    .line 69
    invoke-direct {v1, v2, p0}, LB3/l;-><init>(ILjava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iput-object v1, p0, Lm3/k;->K:LB3/l;

    .line 73
    .line 74
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 75
    .line 76
    invoke-direct {v1, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iput-object v1, p0, Lm3/k;->a:Ljava/lang/ref/WeakReference;

    .line 80
    .line 81
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 82
    .line 83
    invoke-direct {v1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    iput-object v1, p0, Lm3/k;->b:Ljava/lang/ref/WeakReference;

    .line 87
    .line 88
    iput-object p3, p0, Lm3/k;->i:Landroid/graphics/Bitmap;

    .line 89
    .line 90
    iput-object p4, p0, Lm3/k;->c:[Landroid/view/View;

    .line 91
    .line 92
    array-length p4, p4

    .line 93
    new-array p4, p4, [I

    .line 94
    .line 95
    iput-object p4, p0, Lm3/k;->d:[I

    .line 96
    .line 97
    if-eqz p2, :cond_0

    .line 98
    .line 99
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 100
    .line 101
    .line 102
    move-result p4

    .line 103
    if-lez p4, :cond_0

    .line 104
    .line 105
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 106
    .line 107
    .line 108
    move-result p4

    .line 109
    move v6, p4

    .line 110
    goto :goto_0

    .line 111
    :cond_0
    const/4 v6, 0x0

    .line 112
    :goto_0
    if-eqz p2, :cond_1

    .line 113
    .line 114
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 115
    .line 116
    .line 117
    move-result p4

    .line 118
    if-lez p4, :cond_1

    .line 119
    .line 120
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    move v7, v0

    .line 125
    goto :goto_1

    .line 126
    :cond_1
    const/4 v7, 0x0

    .line 127
    :goto_1
    if-eqz p3, :cond_2

    .line 128
    .line 129
    invoke-virtual {p3}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 130
    .line 131
    .line 132
    move-result p2

    .line 133
    if-nez p2, :cond_2

    .line 134
    .line 135
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getBackdropBitmap()Landroid/graphics/Bitmap;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    if-nez p2, :cond_2

    .line 140
    .line 141
    const/4 v5, 0x0

    .line 142
    const/4 v3, 0x0

    .line 143
    const/4 v4, 0x0

    .line 144
    move-object v1, p1

    .line 145
    move-object v2, p3

    .line 146
    invoke-virtual/range {v1 .. v7}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->R(Landroid/graphics/Bitmap;IIZII)V

    .line 147
    .line 148
    .line 149
    :cond_2
    return-void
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
.method public final declared-synchronized a()V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    :try_start_0
    iput-boolean v0, p0, Lm3/k;->C:Z

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lm3/k;->A:Z

    .line 7
    .line 8
    iput-boolean v0, p0, Lm3/k;->B:Z

    .line 9
    .line 10
    iput-boolean v0, p0, Lm3/k;->z:Z

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lm3/k;->H:Lcom/anagh/openliquid/internal/A0;

    .line 14
    .line 15
    iget-object v1, p0, Lm3/k;->a:Ljava/lang/ref/WeakReference;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    iget-object v2, p0, Lm3/k;->K:LB3/l;

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    goto :goto_2

    .line 33
    :cond_0
    :goto_0
    iget-object v2, p0, Lm3/k;->G:Ljava/lang/ref/WeakReference;

    .line 34
    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    check-cast v2, Landroid/view/View;

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    move-object v2, v0

    .line 45
    :goto_1
    if-eqz v2, :cond_2

    .line 46
    .line 47
    if-eq v2, v1, :cond_2

    .line 48
    .line 49
    iget-object v1, p0, Lm3/k;->K:LB3/l;

    .line 50
    .line 51
    invoke-virtual {v2, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 52
    .line 53
    .line 54
    :cond_2
    iput-object v0, p0, Lm3/k;->G:Ljava/lang/ref/WeakReference;

    .line 55
    .line 56
    invoke-virtual {p0}, Lm3/k;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    .line 59
    monitor-exit p0

    .line 60
    return-void

    .line 61
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 62
    throw v0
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

.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lm3/k;->n:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lm3/k;->n:Landroid/graphics/Bitmap;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lm3/k;->n:Landroid/graphics/Bitmap;

    .line 18
    .line 19
    :cond_0
    iput-object v1, p0, Lm3/k;->o:Landroid/graphics/Canvas;

    .line 20
    .line 21
    iget-object v0, p0, Lm3/k;->p:Landroid/graphics/Bitmap;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lm3/k;->p:Landroid/graphics/Bitmap;

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    .line 34
    .line 35
    .line 36
    iput-object v1, p0, Lm3/k;->p:Landroid/graphics/Bitmap;

    .line 37
    .line 38
    :cond_1
    iput-object v1, p0, Lm3/k;->q:Landroid/graphics/Canvas;

    .line 39
    .line 40
    iget-object v0, p0, Lm3/k;->j:Landroid/graphics/Bitmap;

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-nez v0, :cond_2

    .line 49
    .line 50
    iget-object v0, p0, Lm3/k;->j:Landroid/graphics/Bitmap;

    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    .line 53
    .line 54
    .line 55
    iput-object v1, p0, Lm3/k;->j:Landroid/graphics/Bitmap;

    .line 56
    .line 57
    :cond_2
    iput-object v1, p0, Lm3/k;->k:Landroid/graphics/Canvas;

    .line 58
    .line 59
    iget-object v0, p0, Lm3/k;->l:Landroid/graphics/Bitmap;

    .line 60
    .line 61
    if-eqz v0, :cond_3

    .line 62
    .line 63
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-nez v0, :cond_3

    .line 68
    .line 69
    iget-object v0, p0, Lm3/k;->l:Landroid/graphics/Bitmap;

    .line 70
    .line 71
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    .line 72
    .line 73
    .line 74
    iput-object v1, p0, Lm3/k;->l:Landroid/graphics/Bitmap;

    .line 75
    .line 76
    :cond_3
    iput-object v1, p0, Lm3/k;->m:Landroid/graphics/Canvas;

    .line 77
    .line 78
    iput-object v1, p0, Lm3/k;->v:Lcom/google/android/renderscript/Range2d;

    .line 79
    .line 80
    const/4 v0, -0x1

    .line 81
    iput v0, p0, Lm3/k;->w:I

    .line 82
    .line 83
    iput v0, p0, Lm3/k;->x:I

    .line 84
    .line 85
    const/4 v0, 0x0

    .line 86
    iput v0, p0, Lm3/k;->r:I

    .line 87
    .line 88
    iput v0, p0, Lm3/k;->s:I

    .line 89
    .line 90
    return-void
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

.method public final c()V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lm3/k;->d(J)V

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
.end method

.method public final d(J)V
    .locals 10

    .line 1
    iget-boolean v0, p0, Lm3/k;->C:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_3

    .line 6
    .line 7
    :cond_0
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->max(JJ)J

    .line 10
    .line 11
    .line 12
    move-result-wide p1

    .line 13
    iget-boolean v2, p0, Lm3/k;->z:Z

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    if-eqz v2, :cond_3

    .line 17
    .line 18
    iput-boolean v3, p0, Lm3/k;->A:Z

    .line 19
    .line 20
    iget-wide v2, p0, Lm3/k;->J:J

    .line 21
    .line 22
    cmp-long v4, v2, v0

    .line 23
    .line 24
    if-eqz v4, :cond_2

    .line 25
    .line 26
    cmp-long v4, p1, v0

    .line 27
    .line 28
    if-nez v4, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-static {v2, v3, p1, p2}, Ljava/lang/Math;->min(JJ)J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    :cond_2
    :goto_0
    iput-wide v0, p0, Lm3/k;->J:J

    .line 36
    .line 37
    return-void

    .line 38
    :cond_3
    iget-object v2, p0, Lm3/k;->a:Ljava/lang/ref/WeakReference;

    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 45
    .line 46
    iget-object v4, p0, Lm3/k;->b:Ljava/lang/ref/WeakReference;

    .line 47
    .line 48
    invoke-virtual {v4}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    check-cast v4, Landroid/view/View;

    .line 53
    .line 54
    if-nez v2, :cond_4

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_4
    invoke-virtual {v2}, Landroid/view/View;->isAttachedToWindow()Z

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    if-eqz v5, :cond_5

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_5
    move-object v2, v4

    .line 65
    :goto_1
    if-eqz v2, :cond_d

    .line 66
    .line 67
    invoke-virtual {v2}, Landroid/view/View;->isAttachedToWindow()Z

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    if-nez v4, :cond_6

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_6
    iget-object v4, p0, Lm3/k;->G:Ljava/lang/ref/WeakReference;

    .line 75
    .line 76
    if-eqz v4, :cond_7

    .line 77
    .line 78
    invoke-virtual {v4}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    check-cast v4, Landroid/view/View;

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_7
    const/4 v4, 0x0

    .line 86
    :goto_2
    iget-object v5, p0, Lm3/k;->K:LB3/l;

    .line 87
    .line 88
    if-eqz v4, :cond_8

    .line 89
    .line 90
    if-eq v4, v2, :cond_8

    .line 91
    .line 92
    invoke-virtual {v4, v5}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 93
    .line 94
    .line 95
    :cond_8
    new-instance v4, Ljava/lang/ref/WeakReference;

    .line 96
    .line 97
    invoke-direct {v4, v2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    iput-object v4, p0, Lm3/k;->G:Ljava/lang/ref/WeakReference;

    .line 101
    .line 102
    cmp-long v4, p1, v0

    .line 103
    .line 104
    if-nez v4, :cond_a

    .line 105
    .line 106
    iget-boolean p1, p0, Lm3/k;->B:Z

    .line 107
    .line 108
    if-eqz p1, :cond_9

    .line 109
    .line 110
    invoke-virtual {v2, v5}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 111
    .line 112
    .line 113
    :cond_9
    iput-boolean v3, p0, Lm3/k;->B:Z

    .line 114
    .line 115
    invoke-virtual {v2, v5}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 116
    .line 117
    .line 118
    return-void

    .line 119
    :cond_a
    iget-boolean v4, p0, Lm3/k;->B:Z

    .line 120
    .line 121
    if-eqz v4, :cond_b

    .line 122
    .line 123
    goto :goto_3

    .line 124
    :cond_b
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 125
    .line 126
    .line 127
    move-result-wide v6

    .line 128
    iget-wide v8, p0, Lm3/k;->I:J

    .line 129
    .line 130
    sub-long/2addr v6, v8

    .line 131
    sub-long/2addr p1, v6

    .line 132
    iput-boolean v3, p0, Lm3/k;->B:Z

    .line 133
    .line 134
    cmp-long v3, p1, v0

    .line 135
    .line 136
    if-gtz v3, :cond_c

    .line 137
    .line 138
    invoke-virtual {v2, v5}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 139
    .line 140
    .line 141
    return-void

    .line 142
    :cond_c
    invoke-virtual {v2, v5, p1, p2}, Landroid/view/View;->postOnAnimationDelayed(Ljava/lang/Runnable;J)V

    .line 143
    .line 144
    .line 145
    :cond_d
    :goto_3
    return-void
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
