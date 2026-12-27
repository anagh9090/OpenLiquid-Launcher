.class public Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/opengl/GLSurfaceView$Renderer;


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation


# static fields
.field private static final MAX_BIAS_RANGE:F = 0.003f

.field private static final REFRESH_RATE:I = 0x3c

.field private static final SCROLL_OFFSET_QUEUE_CAPACITY:I = 0xa

.field private static final TAG:Ljava/lang/String; = "LiveWallpaperRenderer"


# instance fields
.field private biasRange:F

.field private currentOrientationOffsetX:F

.field private currentOrientationOffsetY:F

.field private delay:I

.field private isDefaultWallpaper:Z

.field private mCallbacks:Lcom/anagh/wallpaper/livewallpaper/c;

.field private final mContext:Landroid/content/Context;

.field private final mMVPMatrix:[F

.field private final mProjectionMatrix:[F

.field private final mViewMatrix:[F

.field private needsRefreshWallpaper:Z

.field private orientationOffsetX:F

.field private orientationOffsetY:F

.field private preA:F

.field private preB:F

.field private final scheduler:Ljava/util/concurrent/ScheduledExecutorService;

.field private screenAspectRatio:F

.field private screenH:I

.field private scrollMode:Z

.field private scrollOffsetX:F

.field private scrollOffsetXBackup:F

.field private final scrollOffsetXQueue:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field private scrollRange:F

.field private scrollStep:F

.field private final transition:Ljava/lang/Runnable;

.field private transitionHandle:Ljava/util/concurrent/ScheduledFuture;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ScheduledFuture<",
            "*>;"
        }
    .end annotation
.end field

.field private final transitionStep:F

.field private wallpaper:Lcom/anagh/wallpaper/livewallpaper/e;

.field private wallpaperAspectRatio:F


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/anagh/wallpaper/livewallpaper/c;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x10

    .line 5
    .line 6
    new-array v1, v0, [F

    .line 7
    .line 8
    iput-object v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->mMVPMatrix:[F

    .line 9
    .line 10
    new-array v1, v0, [F

    .line 11
    .line 12
    iput-object v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->mProjectionMatrix:[F

    .line 13
    .line 14
    new-array v0, v0, [F

    .line 15
    .line 16
    iput-object v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->mViewMatrix:[F

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newScheduledThreadPool(I)Ljava/util/concurrent/ScheduledExecutorService;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iput-object v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scheduler:Ljava/util/concurrent/ScheduledExecutorService;

    .line 24
    .line 25
    const/high16 v1, 0x3f800000    # 1.0f

    .line 26
    .line 27
    iput v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->transitionStep:F

    .line 28
    .line 29
    iput v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollStep:F

    .line 30
    .line 31
    new-instance v1, Ljava/util/ArrayDeque;

    .line 32
    .line 33
    const/16 v2, 0xa

    .line 34
    .line 35
    invoke-direct {v1, v2}, Ljava/util/ArrayDeque;-><init>(I)V

    .line 36
    .line 37
    .line 38
    iput-object v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollOffsetXQueue:Ljava/util/ArrayDeque;

    .line 39
    .line 40
    const/high16 v1, 0x3f000000    # 0.5f

    .line 41
    .line 42
    iput v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollOffsetX:F

    .line 43
    .line 44
    iput v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollOffsetXBackup:F

    .line 45
    .line 46
    iput-boolean v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollMode:Z

    .line 47
    .line 48
    const/4 v1, 0x3

    .line 49
    iput v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->delay:I

    .line 50
    .line 51
    new-instance v1, Lcom/google/android/gms/ads/internal/util/G;

    .line 52
    .line 53
    const/4 v2, 0x5

    .line 54
    invoke-direct {v1, v2, p0}, Lcom/google/android/gms/ads/internal/util/G;-><init>(ILjava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iput-object v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->transition:Ljava/lang/Runnable;

    .line 58
    .line 59
    iput-boolean v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->needsRefreshWallpaper:Z

    .line 60
    .line 61
    iput-object p1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->mContext:Landroid/content/Context;

    .line 62
    .line 63
    iput-object p2, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->mCallbacks:Lcom/anagh/wallpaper/livewallpaper/c;

    .line 64
    .line 65
    return-void
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
.end method

.method public static bridge synthetic a(Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->transitionCal()V

    return-void
.end method

.method private static calculateInSampleSizeHeight(II)I
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-le p0, p1, :cond_0

    .line 3
    .line 4
    if-lez p1, :cond_0

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    :goto_0
    mul-int/lit8 v2, v1, 0x2

    .line 8
    .line 9
    div-int v3, p0, v2

    .line 10
    .line 11
    if-lt v3, p1, :cond_1

    .line 12
    .line 13
    move v1, v2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v1, 0x1

    .line 16
    :cond_1
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0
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

.method private cropBitmap(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 9

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    int-to-float v0, v0

    .line 10
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    int-to-float v1, v1

    .line 15
    div-float v2, v0, v1

    .line 16
    .line 17
    iput v2, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->wallpaperAspectRatio:F

    .line 18
    .line 19
    iget v3, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->screenAspectRatio:F

    .line 20
    .line 21
    const/4 v4, 0x1

    .line 22
    const-wide v5, 0x3ff199999999999aL    # 1.1

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    cmpg-float v2, v2, v3

    .line 28
    .line 29
    if-gez v2, :cond_2

    .line 30
    .line 31
    const/high16 v2, 0x3f800000    # 1.0f

    .line 32
    .line 33
    iput v2, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollRange:F

    .line 34
    .line 35
    div-float v2, v0, v3

    .line 36
    .line 37
    sub-float/2addr v1, v2

    .line 38
    float-to-int v1, v1

    .line 39
    div-int/lit8 v1, v1, 0x2

    .line 40
    .line 41
    float-to-int v2, v0

    .line 42
    div-float/2addr v0, v3

    .line 43
    float-to-int v0, v0

    .line 44
    const/4 v3, 0x0

    .line 45
    invoke-static {p1, v3, v1, v2, v0}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    int-to-double v1, p1

    .line 57
    iget p1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->screenH:I

    .line 58
    .line 59
    int-to-double v7, p1

    .line 60
    mul-double v7, v7, v5

    .line 61
    .line 62
    cmpl-double v3, v1, v7

    .line 63
    .line 64
    if-lez v3, :cond_1

    .line 65
    .line 66
    int-to-double v1, p1

    .line 67
    mul-double v1, v1, v5

    .line 68
    .line 69
    iget v3, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->screenAspectRatio:F

    .line 70
    .line 71
    float-to-double v7, v3

    .line 72
    mul-double v1, v1, v7

    .line 73
    .line 74
    double-to-int v1, v1

    .line 75
    int-to-double v2, p1

    .line 76
    mul-double v2, v2, v5

    .line 77
    .line 78
    double-to-int p1, v2

    .line 79
    invoke-static {v0, v1, p1, v4}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    .line 84
    .line 85
    .line 86
    return-object p1

    .line 87
    :cond_1
    return-object v0

    .line 88
    :cond_2
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    int-to-double v0, v0

    .line 93
    iget v2, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->screenH:I

    .line 94
    .line 95
    int-to-double v7, v2

    .line 96
    mul-double v7, v7, v5

    .line 97
    .line 98
    cmpl-double v3, v0, v7

    .line 99
    .line 100
    if-lez v3, :cond_3

    .line 101
    .line 102
    int-to-double v0, v2

    .line 103
    mul-double v0, v0, v5

    .line 104
    .line 105
    iget v3, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->wallpaperAspectRatio:F

    .line 106
    .line 107
    float-to-double v7, v3

    .line 108
    mul-double v0, v0, v7

    .line 109
    .line 110
    double-to-int v0, v0

    .line 111
    int-to-double v1, v2

    .line 112
    mul-double v1, v1, v5

    .line 113
    .line 114
    double-to-int v1, v1

    .line 115
    invoke-static {p1, v0, v1, v4}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    .line 120
    .line 121
    .line 122
    return-object v0

    .line 123
    :cond_3
    return-object p1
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
.end method

.method private decodeSampledRawWallpaper(I)Landroid/graphics/Bitmap;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->mContext:Landroid/content/Context;

    .line 3
    .line 4
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const-string v2, "raw"

    .line 9
    .line 10
    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getResourceTypeName(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    new-instance v3, Landroid/graphics/BitmapFactory$Options;

    .line 19
    .line 20
    invoke-direct {v3}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 21
    .line 22
    .line 23
    const/4 v4, 0x1

    .line 24
    iput-boolean v4, v3, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 30
    .line 31
    .line 32
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    :try_start_1
    invoke-static {v5, v0, v3}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 34
    .line 35
    .line 36
    if-eqz v5, :cond_2

    .line 37
    .line 38
    :try_start_2
    invoke-virtual {v5}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :catchall_0
    move-exception p1

    .line 43
    goto :goto_4

    .line 44
    :catchall_1
    move-exception p1

    .line 45
    if-eqz v5, :cond_0

    .line 46
    .line 47
    :try_start_3
    invoke-virtual {v5}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :catchall_2
    move-exception v1

    .line 52
    :try_start_4
    invoke-virtual {p1, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    :cond_0
    :goto_0
    throw p1

    .line 56
    :cond_1
    iput-boolean v4, v3, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    .line 57
    .line 58
    invoke-static {v1, p1, v3}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;ILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 59
    .line 60
    .line 61
    :cond_2
    :goto_1
    iget v5, v3, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 62
    .line 63
    if-lez v5, :cond_7

    .line 64
    .line 65
    iget v5, v3, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 66
    .line 67
    if-gtz v5, :cond_3

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_3
    invoke-direct {p0}, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->resolveTargetTextureHeight()I

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    new-instance v6, Landroid/graphics/BitmapFactory$Options;

    .line 75
    .line 76
    invoke-direct {v6}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 77
    .line 78
    .line 79
    iget v3, v3, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 80
    .line 81
    invoke-static {v3, v5}, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->calculateInSampleSizeHeight(II)I

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    iput v3, v6, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 86
    .line 87
    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 88
    .line 89
    iput-object v3, v6, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 90
    .line 91
    iput-boolean v4, v6, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    .line 92
    .line 93
    if-eqz v2, :cond_6

    .line 94
    .line 95
    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 96
    .line 97
    .line 98
    move-result-object p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 99
    :try_start_5
    invoke-static {p1, v0, v6}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 100
    .line 101
    .line 102
    move-result-object v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 103
    if-eqz p1, :cond_4

    .line 104
    .line 105
    :try_start_6
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 106
    .line 107
    .line 108
    :cond_4
    return-object v1

    .line 109
    :catchall_3
    move-exception v1

    .line 110
    if-eqz p1, :cond_5

    .line 111
    .line 112
    :try_start_7
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 113
    .line 114
    .line 115
    goto :goto_2

    .line 116
    :catchall_4
    move-exception p1

    .line 117
    :try_start_8
    invoke-virtual {v1, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 118
    .line 119
    .line 120
    :cond_5
    :goto_2
    throw v1

    .line 121
    :cond_6
    invoke-static {v1, p1, v6}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;ILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 122
    .line 123
    .line 124
    move-result-object p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 125
    return-object p1

    .line 126
    :cond_7
    :goto_3
    return-object v0

    .line 127
    :goto_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    return-object v0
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
.end method

.method private getSavedWallpaperFromStorage()Landroid/graphics/Bitmap;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Ll3/f;->o(Landroid/content/Context;)Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_3

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_3

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_3

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 23
    .line 24
    .line 25
    move-result-wide v2

    .line 26
    const-wide/16 v4, 0x0

    .line 27
    .line 28
    cmp-long v6, v2, v4

    .line 29
    .line 30
    if-gtz v6, :cond_0

    .line 31
    .line 32
    goto :goto_4

    .line 33
    :cond_0
    :try_start_0
    new-instance v2, Landroid/graphics/BitmapFactory$Options;

    .line 34
    .line 35
    invoke-direct {v2}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 36
    .line 37
    .line 38
    const/4 v3, 0x1

    .line 39
    iput-boolean v3, v2, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 40
    .line 41
    new-instance v3, Ljava/io/FileInputStream;

    .line 42
    .line 43
    invoke-direct {v3, v0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    :try_start_1
    invoke-static {v3, v1, v2}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 47
    .line 48
    .line 49
    :try_start_2
    invoke-virtual {v3}, Ljava/io/FileInputStream;->close()V

    .line 50
    .line 51
    .line 52
    iget v3, v2, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 53
    .line 54
    if-lez v3, :cond_2

    .line 55
    .line 56
    iget v3, v2, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 57
    .line 58
    if-gtz v3, :cond_1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    invoke-direct {p0}, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->resolveTargetTextureHeight()I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    new-instance v4, Landroid/graphics/BitmapFactory$Options;

    .line 66
    .line 67
    invoke-direct {v4}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 68
    .line 69
    .line 70
    iget v2, v2, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 71
    .line 72
    invoke-static {v2, v3}, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->calculateInSampleSizeHeight(II)I

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    iput v2, v4, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 77
    .line 78
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 79
    .line 80
    iput-object v2, v4, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 81
    .line 82
    const/4 v2, 0x0

    .line 83
    iput-boolean v2, v4, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    .line 84
    .line 85
    new-instance v2, Ljava/io/FileInputStream;

    .line 86
    .line 87
    invoke-direct {v2, v0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 88
    .line 89
    .line 90
    :try_start_3
    invoke-static {v2, v1, v4}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 91
    .line 92
    .line 93
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 94
    :try_start_4
    invoke-virtual {v2}, Ljava/io/FileInputStream;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 95
    .line 96
    .line 97
    return-object v0

    .line 98
    :catchall_0
    move-exception v0

    .line 99
    goto :goto_3

    .line 100
    :catchall_1
    move-exception v0

    .line 101
    :try_start_5
    invoke-virtual {v2}, Ljava/io/FileInputStream;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :catchall_2
    move-exception v2

    .line 106
    :try_start_6
    invoke-virtual {v0, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 107
    .line 108
    .line 109
    :goto_0
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 110
    :cond_2
    :goto_1
    return-object v1

    .line 111
    :catchall_3
    move-exception v0

    .line 112
    :try_start_7
    invoke-virtual {v3}, Ljava/io/FileInputStream;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 113
    .line 114
    .line 115
    goto :goto_2

    .line 116
    :catchall_4
    move-exception v2

    .line 117
    :try_start_8
    invoke-virtual {v0, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 118
    .line 119
    .line 120
    :goto_2
    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 121
    :goto_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    :cond_3
    :goto_4
    return-object v1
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

.method private loadTexture()V
    .locals 5

    .line 1
    :try_start_0
    iget-boolean v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->isDefaultWallpaper:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const v2, 0x7f080065

    .line 5
    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-eqz v0, :cond_3

    .line 9
    .line 10
    invoke-direct {p0}, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->getSavedWallpaperFromStorage()Landroid/graphics/Bitmap;

    .line 11
    .line 12
    .line 13
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    :cond_0
    :goto_0
    move-object v3, v0

    .line 17
    goto :goto_3

    .line 18
    :cond_1
    :try_start_1
    iget-object v4, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->mContext:Landroid/content/Context;

    .line 19
    .line 20
    invoke-static {v4}, Landroid/app/WallpaperManager;->getInstance(Landroid/content/Context;)Landroid/app/WallpaperManager;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    if-eqz v4, :cond_2

    .line 25
    .line 26
    invoke-virtual {v4}, Landroid/app/WallpaperManager;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    goto :goto_1

    .line 31
    :catchall_0
    move-exception v3

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    :goto_1
    instance-of v4, v3, Landroid/graphics/drawable/BitmapDrawable;

    .line 34
    .line 35
    if-eqz v4, :cond_0

    .line 36
    .line 37
    check-cast v3, Landroid/graphics/drawable/BitmapDrawable;

    .line 38
    .line 39
    invoke-virtual {v3}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    if-eqz v3, :cond_0

    .line 44
    .line 45
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-nez v4, :cond_0

    .line 50
    .line 51
    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 52
    .line 53
    invoke-virtual {v3, v4, v1}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    .line 54
    .line 55
    .line 56
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    goto :goto_0

    .line 58
    :goto_2
    :try_start_2
    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :goto_3
    if-nez v3, :cond_4

    .line 63
    .line 64
    invoke-direct {p0, v2}, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->decodeSampledRawWallpaper(I)Landroid/graphics/Bitmap;

    .line 65
    .line 66
    .line 67
    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 68
    goto :goto_4

    .line 69
    :catchall_1
    move-exception v0

    .line 70
    goto :goto_5

    .line 71
    :cond_3
    :try_start_3
    invoke-direct {p0, v2}, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->decodeSampledRawWallpaper(I)Landroid/graphics/Bitmap;

    .line 72
    .line 73
    .line 74
    move-result-object v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 75
    goto :goto_4

    .line 76
    :catchall_2
    const/4 v0, 0x1

    .line 77
    :try_start_4
    iput-boolean v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->isDefaultWallpaper:Z

    .line 78
    .line 79
    :cond_4
    :goto_4
    if-eqz v3, :cond_7

    .line 80
    .line 81
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_5

    .line 86
    .line 87
    goto :goto_6

    .line 88
    :cond_5
    iget-object v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->wallpaper:Lcom/anagh/wallpaper/livewallpaper/e;

    .line 89
    .line 90
    if-eqz v0, :cond_6

    .line 91
    .line 92
    iget-object v0, v0, Lcom/anagh/wallpaper/livewallpaper/e;->k:[I

    .line 93
    .line 94
    if-eqz v0, :cond_6

    .line 95
    .line 96
    array-length v2, v0

    .line 97
    invoke-static {v2, v0, v1}, Landroid/opengl/GLES20;->glDeleteTextures(I[II)V

    .line 98
    .line 99
    .line 100
    const-string v0, "Destroy picture"

    .line 101
    .line 102
    invoke-static {v0}, Lcom/bumptech/glide/d;->i(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    :cond_6
    invoke-direct {p0, v3}, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->cropBitmap(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    if-eqz v0, :cond_7

    .line 110
    .line 111
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-nez v1, :cond_7

    .line 116
    .line 117
    new-instance v1, Lcom/anagh/wallpaper/livewallpaper/e;

    .line 118
    .line 119
    invoke-direct {v1, v0}, Lcom/anagh/wallpaper/livewallpaper/e;-><init>(Landroid/graphics/Bitmap;)V

    .line 120
    .line 121
    .line 122
    iput-object v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->wallpaper:Lcom/anagh/wallpaper/livewallpaper/e;

    .line 123
    .line 124
    invoke-direct {p0}, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->preCalculate()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 125
    .line 126
    .line 127
    goto :goto_6

    .line 128
    :goto_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    :cond_7
    :goto_6
    return-void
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

.method private offerScrollOffset(F)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollOffsetXQueue:Ljava/util/ArrayDeque;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :goto_0
    :try_start_0
    iget-object v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollOffsetXQueue:Ljava/util/ArrayDeque;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/16 v2, 0xa

    .line 11
    .line 12
    if-lt v1, v2, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollOffsetXQueue:Ljava/util/ArrayDeque;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->pollFirst()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    iget-object v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollOffsetXQueue:Ljava/util/ArrayDeque;

    .line 23
    .line 24
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {v1, p1}, Ljava/util/ArrayDeque;->offerLast(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    monitor-exit v0

    .line 32
    return-void

    .line 33
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    throw p1
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method private preCalculate()V
    .locals 6

    .line 1
    iget v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollStep:F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/high16 v2, 0x3f800000    # 1.0f

    .line 5
    .line 6
    cmpl-float v1, v0, v1

    .line 7
    .line 8
    if-lez v1, :cond_2

    .line 9
    .line 10
    iget v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->wallpaperAspectRatio:F

    .line 11
    .line 12
    const/high16 v3, 0x40400000    # 3.0f

    .line 13
    .line 14
    mul-float v4, v0, v3

    .line 15
    .line 16
    div-float v4, v2, v4

    .line 17
    .line 18
    add-float/2addr v4, v2

    .line 19
    iget v5, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->screenAspectRatio:F

    .line 20
    .line 21
    mul-float v4, v4, v5

    .line 22
    .line 23
    cmpl-float v4, v1, v4

    .line 24
    .line 25
    if-lez v4, :cond_0

    .line 26
    .line 27
    mul-float v0, v0, v3

    .line 28
    .line 29
    div-float v0, v2, v0

    .line 30
    .line 31
    add-float/2addr v0, v2

    .line 32
    iput v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollRange:F

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    cmpl-float v0, v1, v5

    .line 36
    .line 37
    if-ltz v0, :cond_1

    .line 38
    .line 39
    div-float/2addr v1, v5

    .line 40
    iput v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollRange:F

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    iput v2, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollRange:F

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    iput v2, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollRange:F

    .line 47
    .line 48
    :goto_0
    iget v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->screenAspectRatio:F

    .line 49
    .line 50
    iget v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollRange:F

    .line 51
    .line 52
    sub-float/2addr v1, v2

    .line 53
    mul-float v1, v1, v0

    .line 54
    .line 55
    iput v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->preA:F

    .line 56
    .line 57
    const/high16 v1, -0x40800000    # -1.0f

    .line 58
    .line 59
    cmpg-float v2, v0, v2

    .line 60
    .line 61
    if-gez v2, :cond_3

    .line 62
    .line 63
    iget v2, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->biasRange:F

    .line 64
    .line 65
    div-float/2addr v2, v0

    .line 66
    add-float/2addr v2, v1

    .line 67
    iput v2, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->preB:F

    .line 68
    .line 69
    return-void

    .line 70
    :cond_3
    iget v2, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->biasRange:F

    .line 71
    .line 72
    mul-float v2, v2, v0

    .line 73
    .line 74
    add-float/2addr v2, v1

    .line 75
    iput v2, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->preB:F

    .line 76
    .line 77
    return-void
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

.method private resolveTargetTextureHeight()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->screenH:I

    .line 2
    .line 3
    const v1, 0x3f8f5c29    # 1.12f

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    int-to-float v0, v0

    .line 10
    invoke-static {v2, v0, v1}, Lcom/google/android/gms/internal/ads/Up;->d(IFF)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    return v0

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->mContext:Landroid/content/Context;

    .line 16
    .line 17
    invoke-static {v0}, Ll3/f;->n(Landroid/content/Context;)[I

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    aget v0, v0, v2

    .line 22
    .line 23
    int-to-float v0, v0

    .line 24
    invoke-static {v2, v0, v1}, Lcom/google/android/gms/internal/ads/Up;->d(IFF)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    return v0
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method private transitionCal()V
    .locals 7

    .line 1
    iget v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->currentOrientationOffsetX:F

    .line 2
    .line 3
    iget v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->orientationOffsetX:F

    .line 4
    .line 5
    sub-float/2addr v0, v1

    .line 6
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    float-to-double v0, v0

    .line 11
    const/4 v2, 0x1

    .line 12
    const-wide v3, 0x3f1a36e2eb1c432dL    # 1.0E-4

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    cmpl-double v5, v0, v3

    .line 18
    .line 19
    if-gtz v5, :cond_1

    .line 20
    .line 21
    iget v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->currentOrientationOffsetY:F

    .line 22
    .line 23
    iget v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->orientationOffsetY:F

    .line 24
    .line 25
    sub-float/2addr v0, v1

    .line 26
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    float-to-double v0, v0

    .line 31
    cmpl-double v5, v0, v3

    .line 32
    .line 33
    if-lez v5, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v0, 0x0

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    :goto_0
    iget v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->orientationOffsetX:F

    .line 39
    .line 40
    iget v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->currentOrientationOffsetX:F

    .line 41
    .line 42
    sub-float/2addr v0, v1

    .line 43
    iget v3, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->delay:I

    .line 44
    .line 45
    int-to-float v4, v3

    .line 46
    const/high16 v5, 0x3f800000    # 1.0f

    .line 47
    .line 48
    mul-float v4, v4, v5

    .line 49
    .line 50
    div-float/2addr v0, v4

    .line 51
    iget v4, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->orientationOffsetY:F

    .line 52
    .line 53
    iget v6, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->currentOrientationOffsetY:F

    .line 54
    .line 55
    sub-float/2addr v4, v6

    .line 56
    int-to-float v3, v3

    .line 57
    mul-float v3, v3, v5

    .line 58
    .line 59
    div-float/2addr v4, v3

    .line 60
    add-float/2addr v1, v0

    .line 61
    iput v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->currentOrientationOffsetX:F

    .line 62
    .line 63
    add-float/2addr v6, v4

    .line 64
    iput v6, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->currentOrientationOffsetY:F

    .line 65
    .line 66
    const/4 v0, 0x1

    .line 67
    :goto_1
    iget-object v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollOffsetXQueue:Ljava/util/ArrayDeque;

    .line 68
    .line 69
    monitor-enter v1

    .line 70
    :try_start_0
    iget-object v3, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollOffsetXQueue:Ljava/util/ArrayDeque;

    .line 71
    .line 72
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->pollFirst()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    check-cast v3, Ljava/lang/Float;

    .line 77
    .line 78
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 79
    if-eqz v3, :cond_2

    .line 80
    .line 81
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    iput v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollOffsetX:F

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_2
    move v2, v0

    .line 89
    :goto_2
    if-eqz v2, :cond_3

    .line 90
    .line 91
    iget-object v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->mCallbacks:Lcom/anagh/wallpaper/livewallpaper/c;

    .line 92
    .line 93
    check-cast v0, Lcom/anagh/wallpaper/livewallpaper/d;

    .line 94
    .line 95
    invoke-virtual {v0}, Lcom/anagh/wallpaper/livewallpaper/d;->b()V

    .line 96
    .line 97
    .line 98
    :cond_3
    return-void

    .line 99
    :catchall_0
    move-exception v0

    .line 100
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 101
    throw v0
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method


# virtual methods
.method public onDrawFrame(Ljavax/microedition/khronos/opengles/GL10;)V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    :try_start_0
    iget-boolean v0, v1, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->needsRefreshWallpaper:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {v1}, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->loadTexture()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, v1, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->needsRefreshWallpaper:Z

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    :goto_0
    const/16 v0, 0x4100

    .line 17
    .line 18
    invoke-static {v0}, Landroid/opengl/GLES20;->glClear(I)V

    .line 19
    .line 20
    .line 21
    iget v0, v1, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->preA:F

    .line 22
    .line 23
    iget v2, v1, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollOffsetX:F

    .line 24
    .line 25
    const/high16 v3, -0x40000000    # -2.0f

    .line 26
    .line 27
    mul-float v2, v2, v3

    .line 28
    .line 29
    const/high16 v3, 0x3f800000    # 1.0f

    .line 30
    .line 31
    add-float/2addr v2, v3

    .line 32
    mul-float v2, v2, v0

    .line 33
    .line 34
    iget v0, v1, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->currentOrientationOffsetX:F

    .line 35
    .line 36
    add-float v5, v2, v0

    .line 37
    .line 38
    iget v6, v1, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->currentOrientationOffsetY:F

    .line 39
    .line 40
    iget-object v3, v1, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->mViewMatrix:[F

    .line 41
    .line 42
    iget v7, v1, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->preB:F

    .line 43
    .line 44
    const/4 v10, 0x0

    .line 45
    const/4 v11, 0x0

    .line 46
    const/high16 v12, 0x3f800000    # 1.0f

    .line 47
    .line 48
    const/4 v13, 0x0

    .line 49
    const/4 v4, 0x0

    .line 50
    move v8, v5

    .line 51
    move v9, v6

    .line 52
    invoke-static/range {v3 .. v13}, Landroid/opengl/Matrix;->setLookAtM([FIFFFFFFFFF)V

    .line 53
    .line 54
    .line 55
    iget-object v14, v1, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->mMVPMatrix:[F

    .line 56
    .line 57
    iget-object v0, v1, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->mProjectionMatrix:[F

    .line 58
    .line 59
    iget-object v2, v1, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->mViewMatrix:[F

    .line 60
    .line 61
    const/4 v15, 0x0

    .line 62
    const/16 v17, 0x0

    .line 63
    .line 64
    const/16 v19, 0x0

    .line 65
    .line 66
    move-object/from16 v16, v0

    .line 67
    .line 68
    move-object/from16 v18, v2

    .line 69
    .line 70
    invoke-static/range {v14 .. v19}, Landroid/opengl/Matrix;->multiplyMM([FI[FI[FI)V

    .line 71
    .line 72
    .line 73
    iget-object v0, v1, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->wallpaper:Lcom/anagh/wallpaper/livewallpaper/e;

    .line 74
    .line 75
    if-eqz v0, :cond_1

    .line 76
    .line 77
    iget-object v2, v1, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->mMVPMatrix:[F

    .line 78
    .line 79
    invoke-virtual {v0, v2}, Lcom/anagh/wallpaper/livewallpaper/e;->a([F)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    :cond_1
    return-void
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

.method public onSurfaceChanged(Ljavax/microedition/khronos/opengles/GL10;II)V
    .locals 9

    .line 1
    const/4 p1, 0x1

    .line 2
    if-nez p3, :cond_0

    .line 3
    .line 4
    const/4 p3, 0x1

    .line 5
    :cond_0
    int-to-float v0, p2

    .line 6
    int-to-float v1, p3

    .line 7
    div-float/2addr v0, v1

    .line 8
    iput v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->screenAspectRatio:F

    .line 9
    .line 10
    iput p3, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->screenH:I

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {v0, v0, p2, p3}, Landroid/opengl/GLES20;->glViewport(IIII)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->mProjectionMatrix:[F

    .line 17
    .line 18
    iget p2, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->screenAspectRatio:F

    .line 19
    .line 20
    const p3, -0x42333333    # -0.1f

    .line 21
    .line 22
    .line 23
    mul-float v3, p2, p3

    .line 24
    .line 25
    const p3, 0x3dcccccd    # 0.1f

    .line 26
    .line 27
    .line 28
    mul-float v4, p2, p3

    .line 29
    .line 30
    const v7, 0x3dcccccd    # 0.1f

    .line 31
    .line 32
    .line 33
    const/high16 v8, 0x40000000    # 2.0f

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    const v5, -0x42333333    # -0.1f

    .line 37
    .line 38
    .line 39
    const v6, 0x3dcccccd    # 0.1f

    .line 40
    .line 41
    .line 42
    invoke-static/range {v1 .. v8}, Landroid/opengl/Matrix;->frustumM([FIFFFFFF)V

    .line 43
    .line 44
    .line 45
    iput-boolean p1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->needsRefreshWallpaper:Z

    .line 46
    .line 47
    iget-object p1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->mCallbacks:Lcom/anagh/wallpaper/livewallpaper/c;

    .line 48
    .line 49
    check-cast p1, Lcom/anagh/wallpaper/livewallpaper/d;

    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/anagh/wallpaper/livewallpaper/d;->b()V

    .line 52
    .line 53
    .line 54
    return-void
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
.end method

.method public onSurfaceCreated(Ljavax/microedition/khronos/opengles/GL10;Ljavax/microedition/khronos/egl/EGLConfig;)V
    .locals 3

    .line 1
    const/16 p1, 0xbe2

    .line 2
    .line 3
    invoke-static {p1}, Landroid/opengl/GLES20;->glEnable(I)V

    .line 4
    .line 5
    .line 6
    const/16 p1, 0x302

    .line 7
    .line 8
    const/16 p2, 0x303

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-static {p1, p2, v0, v0}, Landroid/opengl/GLES20;->glBlendFuncSeparate(IIII)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    const/high16 p2, 0x3f800000    # 1.0f

    .line 16
    .line 17
    invoke-static {p1, p1, p1, p2}, Landroid/opengl/GLES20;->glClearColor(FFFF)V

    .line 18
    .line 19
    .line 20
    const p1, 0x8b31

    .line 21
    .line 22
    .line 23
    invoke-static {p1}, Landroid/opengl/GLES20;->glCreateShader(I)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    const-string p2, "uniform mat4 uMVPMatrix;attribute vec4 aPosition;attribute vec2 aTexCoords;varying vec2 vTexCoords;void main(){  vTexCoords = aTexCoords;  gl_Position = uMVPMatrix * aPosition;}"

    .line 28
    .line 29
    invoke-static {p1, p2}, Landroid/opengl/GLES20;->glShaderSource(ILjava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p1}, Landroid/opengl/GLES20;->glCompileShader(I)V

    .line 33
    .line 34
    .line 35
    const-string p2, "glCompileShader"

    .line 36
    .line 37
    invoke-static {p2}, Lcom/bumptech/glide/d;->i(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const v1, 0x8b30

    .line 41
    .line 42
    .line 43
    invoke-static {v1}, Landroid/opengl/GLES20;->glCreateShader(I)I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    const-string v2, "#ifdef GL_FRAGMENT_PRECISION_HIGH\nprecision highp float;\n#else\nprecision mediump float;\n#endif\nuniform sampler2D uTexture;\nvarying vec2 vTexCoords;\nvoid main(){\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}"

    .line 48
    .line 49
    invoke-static {v1, v2}, Landroid/opengl/GLES20;->glShaderSource(ILjava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-static {v1}, Landroid/opengl/GLES20;->glCompileShader(I)V

    .line 53
    .line 54
    .line 55
    invoke-static {p2}, Lcom/bumptech/glide/d;->i(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-static {}, Landroid/opengl/GLES20;->glCreateProgram()I

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    const-string v2, "glCreateProgram"

    .line 63
    .line 64
    invoke-static {v2}, Lcom/bumptech/glide/d;->i(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-static {p2, p1}, Landroid/opengl/GLES20;->glAttachShader(II)V

    .line 68
    .line 69
    .line 70
    invoke-static {p2, v1}, Landroid/opengl/GLES20;->glAttachShader(II)V

    .line 71
    .line 72
    .line 73
    invoke-static {p2}, Landroid/opengl/GLES20;->glLinkProgram(I)V

    .line 74
    .line 75
    .line 76
    const-string v2, "glLinkProgram"

    .line 77
    .line 78
    invoke-static {v2}, Lcom/bumptech/glide/d;->i(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-static {p1}, Landroid/opengl/GLES20;->glDeleteShader(I)V

    .line 82
    .line 83
    .line 84
    invoke-static {v1}, Landroid/opengl/GLES20;->glDeleteShader(I)V

    .line 85
    .line 86
    .line 87
    sput p2, Lcom/anagh/wallpaper/livewallpaper/e;->n:I

    .line 88
    .line 89
    const-string p1, "aPosition"

    .line 90
    .line 91
    invoke-static {p2, p1}, Landroid/opengl/GLES20;->glGetAttribLocation(ILjava/lang/String;)I

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    sput p1, Lcom/anagh/wallpaper/livewallpaper/e;->o:I

    .line 96
    .line 97
    sget p1, Lcom/anagh/wallpaper/livewallpaper/e;->n:I

    .line 98
    .line 99
    const-string p2, "aTexCoords"

    .line 100
    .line 101
    invoke-static {p1, p2}, Landroid/opengl/GLES20;->glGetAttribLocation(ILjava/lang/String;)I

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    sput p1, Lcom/anagh/wallpaper/livewallpaper/e;->p:I

    .line 106
    .line 107
    sget p1, Lcom/anagh/wallpaper/livewallpaper/e;->n:I

    .line 108
    .line 109
    const-string p2, "uMVPMatrix"

    .line 110
    .line 111
    invoke-static {p1, p2}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    sput p1, Lcom/anagh/wallpaper/livewallpaper/e;->r:I

    .line 116
    .line 117
    sget p1, Lcom/anagh/wallpaper/livewallpaper/e;->n:I

    .line 118
    .line 119
    const-string p2, "uTexture"

    .line 120
    .line 121
    invoke-static {p1, p2}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    sput p1, Lcom/anagh/wallpaper/livewallpaper/e;->q:I

    .line 126
    .line 127
    new-array p1, v0, [I

    .line 128
    .line 129
    const/16 p2, 0xd33

    .line 130
    .line 131
    const/4 v0, 0x0

    .line 132
    invoke-static {p2, p1, v0}, Landroid/opengl/GLES20;->glGetIntegerv(I[II)V

    .line 133
    .line 134
    .line 135
    aget p1, p1, v0

    .line 136
    .line 137
    sput p1, Lcom/anagh/wallpaper/livewallpaper/e;->m:I

    .line 138
    .line 139
    return-void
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
.end method

.method public release()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->wallpaper:Lcom/anagh/wallpaper/livewallpaper/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lcom/anagh/wallpaper/livewallpaper/e;->k:[I

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    array-length v1, v0

    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-static {v1, v0, v2}, Landroid/opengl/GLES20;->glDeleteTextures(I[II)V

    .line 12
    .line 13
    .line 14
    const-string v0, "Destroy picture"

    .line 15
    .line 16
    invoke-static {v0}, Lcom/bumptech/glide/d;->i(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->stopTransition()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scheduler:Ljava/util/concurrent/ScheduledExecutorService;

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->shutdown()V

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
.end method

.method public setBiasRange(I)V
    .locals 1

    .line 1
    int-to-float p1, p1

    .line 2
    const v0, 0x3b449ba6    # 0.003f

    .line 3
    .line 4
    .line 5
    mul-float p1, p1, v0

    .line 6
    .line 7
    const v0, 0x3cf5c28f    # 0.03f

    .line 8
    .line 9
    .line 10
    add-float/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->biasRange:F

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->preCalculate()V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->mCallbacks:Lcom/anagh/wallpaper/livewallpaper/c;

    .line 17
    .line 18
    check-cast p1, Lcom/anagh/wallpaper/livewallpaper/d;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/anagh/wallpaper/livewallpaper/d;->b()V

    .line 21
    .line 22
    .line 23
    return-void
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

.method public setDelay(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->delay:I

    .line 2
    .line 3
    return-void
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setIsDefaultWallpaper(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->isDefaultWallpaper:Z

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->needsRefreshWallpaper:Z

    .line 5
    .line 6
    iget-object p1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->mCallbacks:Lcom/anagh/wallpaper/livewallpaper/c;

    .line 7
    .line 8
    check-cast p1, Lcom/anagh/wallpaper/livewallpaper/d;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/anagh/wallpaper/livewallpaper/d;->b()V

    .line 11
    .line 12
    .line 13
    return-void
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

.method public setOffset(FF)V
    .locals 0

    .line 1
    iget-boolean p2, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollMode:Z

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollOffsetXBackup:F

    .line 6
    .line 7
    invoke-direct {p0, p1}, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->offerScrollOffset(F)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iput p1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollOffsetXBackup:F

    .line 12
    .line 13
    return-void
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

.method public setOffsetStep(FF)V
    .locals 0

    .line 1
    iget p2, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollStep:F

    .line 2
    .line 3
    cmpl-float p2, p2, p1

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollStep:F

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->preCalculate()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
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

.method public setOrientationAngle(FF)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->biasRange:F

    .line 2
    .line 3
    float-to-double v0, v0

    .line 4
    float-to-double v2, p1

    .line 5
    invoke-static {v2, v3}, Ljava/lang/Math;->sin(D)D

    .line 6
    .line 7
    .line 8
    move-result-wide v2

    .line 9
    mul-double v2, v2, v0

    .line 10
    .line 11
    double-to-float p1, v2

    .line 12
    iput p1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->orientationOffsetX:F

    .line 13
    .line 14
    iget p1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->biasRange:F

    .line 15
    .line 16
    float-to-double v0, p1

    .line 17
    float-to-double p1, p2

    .line 18
    invoke-static {p1, p2}, Ljava/lang/Math;->sin(D)D

    .line 19
    .line 20
    .line 21
    move-result-wide p1

    .line 22
    mul-double p1, p1, v0

    .line 23
    .line 24
    double-to-float p1, p1

    .line 25
    iput p1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->orientationOffsetY:F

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

.method public setScrollMode(Z)V
    .locals 2

    .line 1
    iput-boolean p1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollMode:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget p1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollOffsetXBackup:F

    .line 6
    .line 7
    invoke-direct {p0, p1}, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->offerScrollOffset(F)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object p1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollOffsetXQueue:Ljava/util/ArrayDeque;

    .line 12
    .line 13
    monitor-enter p1

    .line 14
    :try_start_0
    iget-object v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollOffsetXQueue:Ljava/util/ArrayDeque;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scrollOffsetXQueue:Ljava/util/ArrayDeque;

    .line 20
    .line 21
    const/high16 v1, 0x3f000000    # 0.5f

    .line 22
    .line 23
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Ljava/util/ArrayDeque;->offerLast(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    monitor-exit p1

    .line 31
    return-void

    .line 32
    :catchall_0
    move-exception v0

    .line 33
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    throw v0
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public startTransition()V
    .locals 7

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->stopTransition()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->scheduler:Ljava/util/concurrent/ScheduledExecutorService;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->transition:Ljava/lang/Runnable;

    .line 7
    .line 8
    sget-object v6, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    const-wide/16 v2, 0x0

    .line 11
    .line 12
    const-wide/16 v4, 0x10

    .line 13
    .line 14
    invoke-interface/range {v0 .. v6}, Ljava/util/concurrent/ScheduledExecutorService;->scheduleAtFixedRate(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->transitionHandle:Ljava/util/concurrent/ScheduledFuture;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    return-void
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public stopTransition()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->transitionHandle:Ljava/util/concurrent/ScheduledFuture;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-interface {v0, v1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 7
    .line 8
    .line 9
    :cond_0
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
.end method
