.class public final synthetic Lcom/anagh/openliquid/internal/ioslauncher/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/ioslauncher/i;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/ioslauncher/i;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/internal/ioslauncher/g;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/g;->l:Lcom/anagh/openliquid/internal/ioslauncher/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 13

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/g;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/g;->l:Lcom/anagh/openliquid/internal/ioslauncher/i;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->S0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void

    .line 26
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/g;->l:Lcom/anagh/openliquid/internal/ioslauncher/i;

    .line 27
    .line 28
    iget-object v1, v0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 29
    .line 30
    invoke-static {v1}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->O0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    new-instance v3, Lcom/anagh/openliquid/internal/ioslauncher/h;

    .line 35
    .line 36
    const/4 v4, 0x0

    .line 37
    invoke-direct {v3, v0, v2, v4}, Lcom/anagh/openliquid/internal/ioslauncher/h;-><init>(Ljava/lang/Object;ZI)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v3}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :pswitch_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/g;->l:Lcom/anagh/openliquid/internal/ioslauncher/i;

    .line 45
    .line 46
    iget-object v1, v0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 47
    .line 48
    const/4 v2, 0x0

    .line 49
    :try_start_0
    iget-object v3, v1, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mWallpaperManager:Landroid/app/WallpaperManager;

    .line 50
    .line 51
    if-nez v3, :cond_1

    .line 52
    .line 53
    goto/16 :goto_3

    .line 54
    .line 55
    :cond_1
    invoke-static {v3}, Lcom/anagh/openliquid/internal/compat/u;->a(Landroid/app/WallpaperManager;)I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    invoke-virtual {v3}, Landroid/app/WallpaperManager;->getWallpaperInfo()Landroid/app/WallpaperInfo;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    const/4 v6, 0x1

    .line 64
    if-eqz v5, :cond_2

    .line 65
    .line 66
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    invoke-virtual {v3}, Landroid/app/WallpaperManager;->getWallpaperInfo()Landroid/app/WallpaperInfo;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    invoke-virtual {v7}, Landroid/app/WallpaperInfo;->getPackageName()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v7

    .line 78
    invoke-virtual {v5, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    if-eqz v5, :cond_2

    .line 83
    .line 84
    const/4 v5, 0x1

    .line 85
    goto :goto_0

    .line 86
    :cond_2
    const/4 v5, 0x0

    .line 87
    :goto_0
    invoke-virtual {v3}, Landroid/app/WallpaperManager;->getWallpaperInfo()Landroid/app/WallpaperInfo;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    if-eqz v3, :cond_3

    .line 92
    .line 93
    if-nez v5, :cond_3

    .line 94
    .line 95
    const/4 v3, 0x1

    .line 96
    goto :goto_1

    .line 97
    :cond_3
    const/4 v3, 0x0

    .line 98
    :goto_1
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    invoke-static {v7}, Ll3/f;->o(Landroid/content/Context;)Ljava/io/File;

    .line 103
    .line 104
    .line 105
    move-result-object v7

    .line 106
    if-eqz v7, :cond_4

    .line 107
    .line 108
    invoke-virtual {v7}, Ljava/io/File;->exists()Z

    .line 109
    .line 110
    .line 111
    move-result v8

    .line 112
    if-eqz v8, :cond_4

    .line 113
    .line 114
    invoke-virtual {v7}, Ljava/io/File;->length()J

    .line 115
    .line 116
    .line 117
    move-result-wide v8

    .line 118
    const-wide/16 v10, 0x0

    .line 119
    .line 120
    cmp-long v12, v8, v10

    .line 121
    .line 122
    if-lez v12, :cond_4

    .line 123
    .line 124
    const/4 v8, 0x1

    .line 125
    goto :goto_2

    .line 126
    :cond_4
    const/4 v8, 0x0

    .line 127
    :goto_2
    invoke-static {v1}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->D0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Lw3/k0;

    .line 128
    .line 129
    .line 130
    move-result-object v9

    .line 131
    const/4 v10, -0x1

    .line 132
    if-eqz v9, :cond_5

    .line 133
    .line 134
    invoke-static {v1}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->D0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Lw3/k0;

    .line 135
    .line 136
    .line 137
    move-result-object v9

    .line 138
    const-string v11, "wallpaper_id"

    .line 139
    .line 140
    iget-object v9, v9, Lw3/k0;->a:Landroid/content/SharedPreferences;

    .line 141
    .line 142
    invoke-interface {v9, v11, v10}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 143
    .line 144
    .line 145
    move-result v10

    .line 146
    :cond_5
    if-nez v5, :cond_7

    .line 147
    .line 148
    if-eqz v8, :cond_6

    .line 149
    .line 150
    if-nez v3, :cond_6

    .line 151
    .line 152
    if-eq v4, v10, :cond_7

    .line 153
    .line 154
    :cond_6
    invoke-static {v1}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->u0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    invoke-virtual {v3, v2, v6}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 159
    .line 160
    .line 161
    move-result v3

    .line 162
    if-eqz v3, :cond_7

    .line 163
    .line 164
    new-instance v3, Lcom/anagh/openliquid/internal/ioslauncher/g;

    .line 165
    .line 166
    const/4 v4, 0x2

    .line 167
    invoke-direct {v3, v0, v4}, Lcom/anagh/openliquid/internal/ioslauncher/g;-><init>(Lcom/anagh/openliquid/internal/ioslauncher/i;I)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v1, v3}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 171
    .line 172
    .line 173
    invoke-static {v1, v7}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->Q0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;Ljava/io/File;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 174
    .line 175
    .line 176
    goto :goto_3

    .line 177
    :catchall_0
    invoke-static {v1}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->u0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 182
    .line 183
    .line 184
    :cond_7
    :goto_3
    return-void

    .line 185
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
