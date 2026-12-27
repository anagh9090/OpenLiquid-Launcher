.class public Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# static fields
.field public static final l:[I


# instance fields
.field public final a:Lcom/anagh/openliquid/internal/Workspace;

.field public final b:Z

.field public final c:Lw3/n0;

.field public d:Z

.field public e:Landroid/os/IBinder;

.field public f:Z

.field public final g:Z

.field public h:I

.field public i:I

.field public j:I

.field public k:Landroid/os/IBinder;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    sput-object v0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->l:[I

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

.method public constructor <init>(Lcom/anagh/openliquid/internal/Workspace;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->d:Z

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->g:Z

    .line 9
    .line 10
    const/high16 v0, -0x80000000

    .line 11
    .line 12
    iput v0, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->i:I

    .line 13
    .line 14
    iput v0, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->j:I

    .line 15
    .line 16
    iput-object p1, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->a:Lcom/anagh/openliquid/internal/Workspace;

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {v0}, Lcom/anagh/openliquid/internal/f3;->z(Landroid/content/res/Resources;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->b:Z

    .line 27
    .line 28
    new-instance v0, Lw3/n0;

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-direct {v0, p1}, Lw3/n0;-><init>(Landroid/content/Context;)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->c:Lw3/n0;

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final a(Landroid/os/IBinder;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->e:Landroid/os/IBinder;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->k:Landroid/os/IBinder;

    .line 5
    .line 6
    const/high16 v1, -0x80000000

    .line 7
    .line 8
    iput v1, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->i:I

    .line 9
    .line 10
    iput v1, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->j:I

    .line 11
    .line 12
    iget-object v1, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->a:Lcom/anagh/openliquid/internal/Workspace;

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->d:Z

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1, p0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 25
    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->d:Z

    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    if-eqz p1, :cond_2

    .line 32
    .line 33
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->d:Z

    .line 34
    .line 35
    if-nez p1, :cond_2

    .line 36
    .line 37
    sget-boolean p1, Lcom/anagh/openliquid/internal/f3;->i:Z

    .line 38
    .line 39
    const-string v2, "android.intent.action.WALLPAPER_CHANGED"

    .line 40
    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    new-instance v3, Landroid/content/IntentFilter;

    .line 48
    .line 49
    invoke-direct {v3, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-static {p1, p0, v3}, Lorg/lsposed/hiddenapibypass/h;->j(Landroid/content/Context;Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;Landroid/content/IntentFilter;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    new-instance v3, Landroid/content/IntentFilter;

    .line 61
    .line 62
    invoke-direct {v3, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, p0, v3}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 66
    .line 67
    .line 68
    :goto_0
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p0, p1, v0}, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V

    .line 73
    .line 74
    .line 75
    const/4 p1, 0x1

    .line 76
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->d:Z

    .line 77
    .line 78
    :cond_2
    return-void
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

.method public final b()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->e:Landroid/os/IBinder;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->a:Lcom/anagh/openliquid/internal/Workspace;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x4

    .line 13
    if-lt v1, v2, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->a1()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-eqz v3, :cond_1

    .line 20
    .line 21
    add-int/lit8 v1, v1, -0x1

    .line 22
    .line 23
    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getScrollX()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    sget-object v3, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->l:[I

    .line 28
    .line 29
    invoke-virtual {p0, v0, v1, v3}, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->c(II[I)V

    .line 30
    .line 31
    .line 32
    iget v0, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->h:I

    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    const/4 v5, 0x1

    .line 36
    if-eq v1, v0, :cond_2

    .line 37
    .line 38
    const/4 v6, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    const/4 v6, 0x0

    .line 41
    :goto_0
    if-nez v6, :cond_3

    .line 42
    .line 43
    iget-object v7, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->e:Landroid/os/IBinder;

    .line 44
    .line 45
    iget-object v8, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->k:Landroid/os/IBinder;

    .line 46
    .line 47
    if-ne v7, v8, :cond_3

    .line 48
    .line 49
    aget v7, v3, v4

    .line 50
    .line 51
    iget v8, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->i:I

    .line 52
    .line 53
    if-ne v7, v8, :cond_3

    .line 54
    .line 55
    aget v7, v3, v5

    .line 56
    .line 57
    iget v8, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->j:I

    .line 58
    .line 59
    if-ne v7, v8, :cond_3

    .line 60
    .line 61
    :goto_1
    return-void

    .line 62
    :cond_3
    iget-object v7, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->e:Landroid/os/IBinder;

    .line 63
    .line 64
    iput-object v7, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->k:Landroid/os/IBinder;

    .line 65
    .line 66
    aget v7, v3, v4

    .line 67
    .line 68
    iput v7, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->i:I

    .line 69
    .line 70
    aget v7, v3, v5

    .line 71
    .line 72
    iput v7, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->j:I

    .line 73
    .line 74
    iget-object v7, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->c:Lw3/n0;

    .line 75
    .line 76
    const/4 v8, 0x2

    .line 77
    if-eqz v6, :cond_6

    .line 78
    .line 79
    if-lez v0, :cond_4

    .line 80
    .line 81
    const/4 v8, 0x1

    .line 82
    :cond_4
    iput v1, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->h:I

    .line 83
    .line 84
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->f:Z

    .line 85
    .line 86
    if-eqz v0, :cond_5

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_5
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    :goto_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->e:Landroid/os/IBinder;

    .line 94
    .line 95
    invoke-static {v7, v2, v1, v4, v0}, Landroid/os/Message;->obtain(Landroid/os/Handler;IIILjava/lang/Object;)Landroid/os/Message;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 100
    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_6
    invoke-virtual {v7, v8}, Landroid/os/Handler;->removeMessages(I)V

    .line 104
    .line 105
    .line 106
    :goto_3
    aget v0, v3, v4

    .line 107
    .line 108
    aget v1, v3, v5

    .line 109
    .line 110
    iget-object v2, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->e:Landroid/os/IBinder;

    .line 111
    .line 112
    invoke-static {v7, v8, v0, v1, v2}, Landroid/os/Message;->obtain(Landroid/os/Handler;IIILjava/lang/Object;)Landroid/os/Message;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 117
    .line 118
    .line 119
    return-void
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

.method public final c(II[I)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    aput v0, p3, v0

    .line 3
    .line 4
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->g:Z

    .line 5
    .line 6
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->b:Z

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    if-nez v1, :cond_5

    .line 10
    .line 11
    if-gt p2, v0, :cond_0

    .line 12
    .line 13
    goto :goto_3

    .line 14
    :cond_0
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->f:Z

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    move v1, p2

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 v1, 0x4

    .line 21
    invoke-static {v1, p2}, Ljava/lang/Math;->max(II)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    :goto_0
    if-eqz v2, :cond_2

    .line 26
    .line 27
    add-int/lit8 v4, p2, -0x1

    .line 28
    .line 29
    const/4 v5, 0x0

    .line 30
    goto :goto_1

    .line 31
    :cond_2
    add-int/lit8 v4, p2, -0x1

    .line 32
    .line 33
    move v5, v4

    .line 34
    const/4 v4, 0x0

    .line 35
    :goto_1
    iget-object v6, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->a:Lcom/anagh/openliquid/internal/Workspace;

    .line 36
    .line 37
    invoke-virtual {v6, v4}, Lcom/anagh/openliquid/internal/O2;->O(I)I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    invoke-virtual {v6, v5}, Lcom/anagh/openliquid/internal/O2;->O(I)I

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    sub-int/2addr v5, v4

    .line 46
    if-gtz v5, :cond_3

    .line 47
    .line 48
    aput v3, p3, v3

    .line 49
    .line 50
    return-void

    .line 51
    :cond_3
    sub-int/2addr p1, v4

    .line 52
    invoke-virtual {v6, v3}, Lcom/anagh/openliquid/internal/O2;->L(I)I

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    sub-int/2addr p1, v4

    .line 57
    sget-object v4, Lcom/anagh/openliquid/internal/f3;->a:Landroid/graphics/Rect;

    .line 58
    .line 59
    invoke-static {p1, v5}, Ljava/lang/Math;->min(II)I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    invoke-static {v3, p1}, Ljava/lang/Math;->max(II)I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    sub-int/2addr v1, v0

    .line 68
    mul-int v1, v1, v5

    .line 69
    .line 70
    aput v1, p3, v0

    .line 71
    .line 72
    if-eqz v2, :cond_4

    .line 73
    .line 74
    add-int/lit8 v2, p2, -0x1

    .line 75
    .line 76
    mul-int v2, v2, v5

    .line 77
    .line 78
    sub-int/2addr v1, v2

    .line 79
    goto :goto_2

    .line 80
    :cond_4
    const/4 v1, 0x0

    .line 81
    :goto_2
    sub-int/2addr p2, v0

    .line 82
    mul-int p2, p2, p1

    .line 83
    .line 84
    add-int/2addr p2, v1

    .line 85
    aput p2, p3, v3

    .line 86
    .line 87
    return-void

    .line 88
    :cond_5
    :goto_3
    aput v2, p3, v3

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
.end method

.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->a:Lcom/anagh/openliquid/internal/Workspace;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Landroid/app/WallpaperManager;->getInstance(Landroid/content/Context;)Landroid/app/WallpaperManager;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Landroid/app/WallpaperManager;->getWallpaperInfo()Landroid/app/WallpaperInfo;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const/4 p2, 0x0

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    :goto_0
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->f:Z

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    iget p1, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->h:I

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    iget p1, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->h:I

    .line 30
    .line 31
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    :goto_1
    iget-object v1, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->e:Landroid/os/IBinder;

    .line 36
    .line 37
    iget-object v2, p0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->c:Lw3/n0;

    .line 38
    .line 39
    invoke-static {v2, v0, p1, p2, v1}, Landroid/os/Message;->obtain(Landroid/os/Handler;IIILjava/lang/Object;)Landroid/os/Message;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 44
    .line 45
    .line 46
    return-void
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
