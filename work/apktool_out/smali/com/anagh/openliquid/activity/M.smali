.class public final synthetic Lcom/anagh/openliquid/activity/M;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Lcom/anagh/openliquid/activity/WallpaperActivity;

.field public final synthetic l:Landroid/graphics/Bitmap;

.field public final synthetic m:Landroid/graphics/RectF;

.field public final synthetic n:I

.field public final synthetic o:I

.field public final synthetic p:Z


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/activity/WallpaperActivity;Landroid/graphics/Bitmap;Landroid/graphics/RectF;IIZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/activity/M;->k:Lcom/anagh/openliquid/activity/WallpaperActivity;

    iput-object p2, p0, Lcom/anagh/openliquid/activity/M;->l:Landroid/graphics/Bitmap;

    iput-object p3, p0, Lcom/anagh/openliquid/activity/M;->m:Landroid/graphics/RectF;

    iput p4, p0, Lcom/anagh/openliquid/activity/M;->n:I

    iput p5, p0, Lcom/anagh/openliquid/activity/M;->o:I

    iput-boolean p6, p0, Lcom/anagh/openliquid/activity/M;->p:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/M;->l:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/activity/M;->m:Landroid/graphics/RectF;

    .line 4
    .line 5
    iget v2, p0, Lcom/anagh/openliquid/activity/M;->n:I

    .line 6
    .line 7
    iget v3, p0, Lcom/anagh/openliquid/activity/M;->o:I

    .line 8
    .line 9
    iget-object v4, p0, Lcom/anagh/openliquid/activity/M;->k:Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 10
    .line 11
    iget-object v5, v4, Lcom/anagh/openliquid/activity/WallpaperActivity;->n0:Landroid/os/Handler;

    .line 12
    .line 13
    :try_start_0
    invoke-static {v0, v1, v2, v3}, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->f(Landroid/graphics/Bitmap;Landroid/graphics/RectF;II)Landroid/graphics/Bitmap;

    .line 14
    .line 15
    .line 16
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 17
    if-eqz v0, :cond_4

    .line 18
    .line 19
    :try_start_1
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_4

    .line 24
    .line 25
    iget-object v1, v4, Lcom/anagh/openliquid/activity/WallpaperActivity;->K:Landroid/content/Context;

    .line 26
    .line 27
    const-string v2, "wallpaper"

    .line 28
    .line 29
    const/16 v3, 0x64

    .line 30
    .line 31
    invoke-static {v1, v2, v0, v3}, Ll3/f;->w(Landroid/content/Context;Ljava/lang/String;Landroid/graphics/Bitmap;I)V

    .line 32
    .line 33
    .line 34
    iget-object v1, v4, Lcom/anagh/openliquid/activity/WallpaperActivity;->K:Landroid/content/Context;

    .line 35
    .line 36
    iget-object v2, v4, Lcom/anagh/openliquid/activity/WallpaperActivity;->M:Landroid/app/WallpaperManager;

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    invoke-static {v1, v2, v3, v6}, Ll3/f;->q(Landroid/content/Context;Landroid/app/WallpaperManager;II)V

    .line 47
    .line 48
    .line 49
    sget-boolean v1, Lcom/anagh/openliquid/internal/f3;->f:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 50
    .line 51
    const/4 v2, 0x1

    .line 52
    if-eqz v1, :cond_1

    .line 53
    .line 54
    iget-boolean v3, p0, Lcom/anagh/openliquid/activity/M;->p:Z

    .line 55
    .line 56
    if-eqz v3, :cond_0

    .line 57
    .line 58
    const/4 v3, 0x3

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    const/4 v3, 0x1

    .line 61
    :goto_0
    :try_start_2
    new-instance v6, Landroid/graphics/Rect;

    .line 62
    .line 63
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 68
    .line 69
    .line 70
    move-result v8

    .line 71
    const/4 v9, 0x0

    .line 72
    invoke-direct {v6, v9, v9, v7, v8}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 73
    .line 74
    .line 75
    iget-object v7, v4, Lcom/anagh/openliquid/activity/WallpaperActivity;->M:Landroid/app/WallpaperManager;

    .line 76
    .line 77
    invoke-static {v7, v0, v6, v3}, Lcom/anagh/openliquid/internal/compat/u;->l(Landroid/app/WallpaperManager;Landroid/graphics/Bitmap;Landroid/graphics/Rect;I)V

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :catchall_0
    move-exception v1

    .line 82
    goto :goto_2

    .line 83
    :cond_1
    iget-object v3, v4, Lcom/anagh/openliquid/activity/WallpaperActivity;->M:Landroid/app/WallpaperManager;

    .line 84
    .line 85
    invoke-virtual {v3, v0}, Landroid/app/WallpaperManager;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 86
    .line 87
    .line 88
    :goto_1
    if-eqz v1, :cond_2

    .line 89
    .line 90
    iget-object v1, v4, Lcom/anagh/openliquid/activity/WallpaperActivity;->M:Landroid/app/WallpaperManager;

    .line 91
    .line 92
    invoke-static {v1}, Lcom/anagh/openliquid/internal/compat/u;->a(Landroid/app/WallpaperManager;)I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    iget-object v3, v4, Lcom/anagh/openliquid/activity/WallpaperActivity;->L:Lw3/k0;

    .line 97
    .line 98
    const-string v6, "wallpaper_id"

    .line 99
    .line 100
    invoke-virtual {v3, v1, v6}, Lw3/k0;->h(ILjava/lang/String;)V

    .line 101
    .line 102
    .line 103
    new-instance v3, Landroid/content/Intent;

    .line 104
    .line 105
    const-string v6, "com.anagh.openliquid.MY_ACTION_WALLPAPER_CHANGED"

    .line 106
    .line 107
    invoke-direct {v3, v6}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    iget-object v6, v4, Lcom/anagh/openliquid/activity/WallpaperActivity;->K:Landroid/content/Context;

    .line 111
    .line 112
    invoke-virtual {v6}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    invoke-virtual {v3, v6}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 117
    .line 118
    .line 119
    const-string v6, "extra_sync_prefs_only"

    .line 120
    .line 121
    invoke-virtual {v3, v6, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 122
    .line 123
    .line 124
    const-string v2, "extra_wallpaper_id"

    .line 125
    .line 126
    invoke-virtual {v3, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 127
    .line 128
    .line 129
    iget-object v1, v4, Lcom/anagh/openliquid/activity/WallpaperActivity;->K:Landroid/content/Context;

    .line 130
    .line 131
    invoke-virtual {v1, v3}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 132
    .line 133
    .line 134
    :cond_2
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    if-nez v1, :cond_3

    .line 139
    .line 140
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    .line 141
    .line 142
    .line 143
    :cond_3
    new-instance v0, Lcom/anagh/openliquid/activity/J;

    .line 144
    .line 145
    const/4 v1, 0x1

    .line 146
    invoke-direct {v0, v4, v1}, Lcom/anagh/openliquid/activity/J;-><init>(Lcom/anagh/openliquid/activity/WallpaperActivity;I)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v5, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :cond_4
    :try_start_3
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 154
    .line 155
    const-string v2, "Cropped wallpaper bitmap is null"

    .line 156
    .line 157
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 161
    :catchall_1
    move-exception v1

    .line 162
    const/4 v0, 0x0

    .line 163
    :goto_2
    :try_start_4
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 164
    .line 165
    .line 166
    if-eqz v0, :cond_5

    .line 167
    .line 168
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    if-nez v1, :cond_5

    .line 173
    .line 174
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    .line 175
    .line 176
    .line 177
    :cond_5
    new-instance v0, Lcom/anagh/openliquid/activity/J;

    .line 178
    .line 179
    const/4 v1, 0x2

    .line 180
    invoke-direct {v0, v4, v1}, Lcom/anagh/openliquid/activity/J;-><init>(Lcom/anagh/openliquid/activity/WallpaperActivity;I)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v5, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 184
    .line 185
    .line 186
    return-void

    .line 187
    :catchall_2
    move-exception v1

    .line 188
    if-eqz v0, :cond_6

    .line 189
    .line 190
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 191
    .line 192
    .line 193
    move-result v2

    .line 194
    if-nez v2, :cond_6

    .line 195
    .line 196
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    .line 197
    .line 198
    .line 199
    :cond_6
    new-instance v0, Lcom/anagh/openliquid/activity/J;

    .line 200
    .line 201
    const/4 v2, 0x2

    .line 202
    invoke-direct {v0, v4, v2}, Lcom/anagh/openliquid/activity/J;-><init>(Lcom/anagh/openliquid/activity/WallpaperActivity;I)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v5, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 206
    .line 207
    .line 208
    throw v1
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
