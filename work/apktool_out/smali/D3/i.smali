.class public final synthetic LD3/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:I

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;

.field public final synthetic o:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroid/widget/FrameLayout;ILjava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p5, p0, LD3/i;->k:I

    iput-object p1, p0, LD3/i;->m:Ljava/lang/Object;

    iput p2, p0, LD3/i;->l:I

    iput-object p3, p0, LD3/i;->n:Ljava/lang/Object;

    iput-object p4, p0, LD3/i;->o:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/android/gms/ads/internal/util/G;Landroid/graphics/Bitmap;ILandroid/graphics/Bitmap;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LD3/i;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LD3/i;->m:Ljava/lang/Object;

    iput-object p2, p0, LD3/i;->n:Ljava/lang/Object;

    iput p3, p0, LD3/i;->l:I

    iput-object p4, p0, LD3/i;->o:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget v0, p0, LD3/i;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LD3/i;->m:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lt3/e;

    .line 9
    .line 10
    iget v1, v0, Lt3/e;->w1:I

    .line 11
    .line 12
    iget v2, p0, LD3/i;->l:I

    .line 13
    .line 14
    if-ne v2, v1, :cond_0

    .line 15
    .line 16
    iget-boolean v1, v0, Lt3/e;->P0:Z

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    iget-object v1, p0, LD3/i;->n:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v1, Lt3/f;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    if-ne v2, v0, :cond_0

    .line 29
    .line 30
    iget-object v0, p0, LD3/i;->o:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v0, Landroid/graphics/drawable/Drawable;

    .line 33
    .line 34
    invoke-virtual {v1, v0}, Lt3/f;->setIcon(Landroid/graphics/drawable/Drawable;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void

    .line 38
    :pswitch_0
    iget-object v0, p0, LD3/i;->n:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, Landroid/content/pm/ShortcutInfo;

    .line 41
    .line 42
    iget-object v1, p0, LD3/i;->m:Ljava/lang/Object;

    .line 43
    .line 44
    move-object v3, v1

    .line 45
    check-cast v3, Lt3/e;

    .line 46
    .line 47
    iget v1, v3, Lt3/e;->w1:I

    .line 48
    .line 49
    iget v4, p0, LD3/i;->l:I

    .line 50
    .line 51
    if-eq v4, v1, :cond_1

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_1
    sget-boolean v1, Lcom/anagh/openliquid/internal/f3;->e:Z

    .line 55
    .line 56
    if-eqz v1, :cond_2

    .line 57
    .line 58
    iget-object v1, v3, Lt3/e;->b1:Landroid/content/pm/LauncherApps;

    .line 59
    .line 60
    if-eqz v1, :cond_2

    .line 61
    .line 62
    :try_start_0
    invoke-static {v1, v0}, LQ/a;->c(Landroid/content/pm/LauncherApps;Landroid/content/pm/ShortcutInfo;)Landroid/graphics/drawable/Drawable;

    .line 63
    .line 64
    .line 65
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    :goto_0
    move-object v6, v0

    .line 67
    goto :goto_1

    .line 68
    :catchall_0
    :cond_2
    const/4 v0, 0x0

    .line 69
    goto :goto_0

    .line 70
    :goto_1
    if-eqz v6, :cond_3

    .line 71
    .line 72
    new-instance v2, LD3/i;

    .line 73
    .line 74
    iget-object v0, p0, LD3/i;->o:Ljava/lang/Object;

    .line 75
    .line 76
    move-object v5, v0

    .line 77
    check-cast v5, Lt3/f;

    .line 78
    .line 79
    const/4 v7, 0x3

    .line 80
    invoke-direct/range {v2 .. v7}, LD3/i;-><init>(Landroid/widget/FrameLayout;ILjava/lang/Object;Ljava/lang/Object;I)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v3, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 84
    .line 85
    .line 86
    :cond_3
    :goto_2
    return-void

    .line 87
    :pswitch_1
    iget-object v0, p0, LD3/i;->m:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v0, Lcom/google/android/gms/ads/internal/util/G;

    .line 90
    .line 91
    iget-object v1, p0, LD3/i;->n:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v1, Landroid/graphics/Bitmap;

    .line 94
    .line 95
    iget v2, p0, LD3/i;->l:I

    .line 96
    .line 97
    iget-object v3, p0, LD3/i;->o:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v3, Landroid/graphics/Bitmap;

    .line 100
    .line 101
    iget-object v0, v0, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;

    .line 104
    .line 105
    iget-boolean v4, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->f1:Z

    .line 106
    .line 107
    if-nez v4, :cond_9

    .line 108
    .line 109
    iget-object v4, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->Y0:Landroid/graphics/Bitmap;

    .line 110
    .line 111
    if-eq v4, v1, :cond_4

    .line 112
    .line 113
    goto :goto_5

    .line 114
    :cond_4
    iget-object v4, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->Z0:Landroid/util/LruCache;

    .line 115
    .line 116
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    invoke-virtual {v4, v5}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    check-cast v4, Landroid/graphics/Bitmap;

    .line 125
    .line 126
    if-eqz v4, :cond_7

    .line 127
    .line 128
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 129
    .line 130
    .line 131
    move-result v5

    .line 132
    if-eqz v5, :cond_5

    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_5
    if-eq v4, v3, :cond_6

    .line 136
    .line 137
    if-eq v3, v1, :cond_6

    .line 138
    .line 139
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    if-nez v1, :cond_6

    .line 144
    .line 145
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->recycle()V

    .line 146
    .line 147
    .line 148
    :cond_6
    move-object v3, v4

    .line 149
    goto :goto_4

    .line 150
    :cond_7
    :goto_3
    iget-object v1, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->Z0:Landroid/util/LruCache;

    .line 151
    .line 152
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    invoke-virtual {v1, v4, v3}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    :goto_4
    iget v1, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->e1:I

    .line 160
    .line 161
    if-ne v1, v2, :cond_a

    .line 162
    .line 163
    iget-object v1, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->A0:Lcom/anagh/openliquid/customsettings/SwitchView;

    .line 164
    .line 165
    iget-boolean v1, v1, Lcom/anagh/openliquid/customsettings/SwitchView;->r:Z

    .line 166
    .line 167
    if-eqz v1, :cond_a

    .line 168
    .line 169
    iget-boolean v1, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->f1:Z

    .line 170
    .line 171
    if-nez v1, :cond_a

    .line 172
    .line 173
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    if-eqz v1, :cond_8

    .line 178
    .line 179
    goto :goto_6

    .line 180
    :cond_8
    iput v2, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->g1:I

    .line 181
    .line 182
    iput-object v3, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->a1:Landroid/graphics/Bitmap;

    .line 183
    .line 184
    invoke-virtual {v0, v3}, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->L(Landroid/graphics/Bitmap;)V

    .line 185
    .line 186
    .line 187
    goto :goto_6

    .line 188
    :cond_9
    :goto_5
    if-eq v3, v1, :cond_a

    .line 189
    .line 190
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    if-nez v0, :cond_a

    .line 195
    .line 196
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->recycle()V

    .line 197
    .line 198
    .line 199
    :cond_a
    :goto_6
    return-void

    .line 200
    :pswitch_2
    iget-object v0, p0, LD3/i;->m:Ljava/lang/Object;

    .line 201
    .line 202
    move-object v2, v0

    .line 203
    check-cast v2, LD3/s;

    .line 204
    .line 205
    iget v3, p0, LD3/i;->l:I

    .line 206
    .line 207
    iget-object v0, p0, LD3/i;->n:Ljava/lang/Object;

    .line 208
    .line 209
    move-object v5, v0

    .line 210
    check-cast v5, Ljava/lang/String;

    .line 211
    .line 212
    iget-object v0, p0, LD3/i;->o:Ljava/lang/Object;

    .line 213
    .line 214
    move-object v6, v0

    .line 215
    check-cast v6, Ljava/lang/String;

    .line 216
    .line 217
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 218
    .line 219
    .line 220
    sget-object v0, LD3/s;->t0:Ljava/util/List;

    .line 221
    .line 222
    if-nez v0, :cond_c

    .line 223
    .line 224
    invoke-static {}, LD3/s;->d()Ljava/util/ArrayList;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    sget-object v1, LD3/s;->u0:Ljava/lang/Object;

    .line 233
    .line 234
    monitor-enter v1

    .line 235
    :try_start_1
    sget-object v4, LD3/s;->t0:Ljava/util/List;

    .line 236
    .line 237
    if-nez v4, :cond_b

    .line 238
    .line 239
    sput-object v0, LD3/s;->t0:Ljava/util/List;

    .line 240
    .line 241
    goto :goto_7

    .line 242
    :catchall_1
    move-exception v0

    .line 243
    goto :goto_8

    .line 244
    :cond_b
    sget-object v0, LD3/s;->t0:Ljava/util/List;

    .line 245
    .line 246
    :goto_7
    monitor-exit v1

    .line 247
    :cond_c
    move-object v4, v0

    .line 248
    goto :goto_9

    .line 249
    :goto_8
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 250
    throw v0

    .line 251
    :goto_9
    new-instance v1, LD3/l;

    .line 252
    .line 253
    invoke-direct/range {v1 .. v6}, LD3/l;-><init>(LD3/s;ILjava/util/List;Ljava/lang/String;Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v2, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 257
    .line 258
    .line 259
    return-void

    .line 260
    nop

    .line 261
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
