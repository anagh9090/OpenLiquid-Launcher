.class public final synthetic Lcom/anagh/openliquid/activity/G;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/activity/WallpaperActivity;

.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/activity/WallpaperActivity;II)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/anagh/openliquid/activity/G;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/activity/G;->l:Lcom/anagh/openliquid/activity/WallpaperActivity;

    iput p2, p0, Lcom/anagh/openliquid/activity/G;->m:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lcom/anagh/openliquid/activity/G;->k:I

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v0, v1, Lcom/anagh/openliquid/activity/G;->l:Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 9
    .line 10
    iget v2, v1, Lcom/anagh/openliquid/activity/G;->m:I

    .line 11
    .line 12
    iget-boolean v3, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->x0:Z

    .line 13
    .line 14
    if-nez v3, :cond_0

    .line 15
    .line 16
    iget-object v3, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->r0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 17
    .line 18
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-ne v2, v3, :cond_0

    .line 23
    .line 24
    iget-object v0, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->S:LE3/t;

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-virtual {v0, v2}, LE3/t;->u(Z)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void

    .line 33
    :pswitch_0
    iget-object v0, v1, Lcom/anagh/openliquid/activity/G;->l:Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 34
    .line 35
    iget v2, v1, Lcom/anagh/openliquid/activity/G;->m:I

    .line 36
    .line 37
    iget-boolean v3, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->x0:Z

    .line 38
    .line 39
    if-nez v3, :cond_1

    .line 40
    .line 41
    iget-object v3, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->r0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 42
    .line 43
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-ne v2, v3, :cond_1

    .line 48
    .line 49
    iget-object v0, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->S:LE3/t;

    .line 50
    .line 51
    if-eqz v0, :cond_1

    .line 52
    .line 53
    const/4 v2, 0x1

    .line 54
    invoke-virtual {v0, v2}, LE3/t;->u(Z)V

    .line 55
    .line 56
    .line 57
    :cond_1
    return-void

    .line 58
    :pswitch_1
    iget-object v2, v1, Lcom/anagh/openliquid/activity/G;->l:Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 59
    .line 60
    iget v3, v1, Lcom/anagh/openliquid/activity/G;->m:I

    .line 61
    .line 62
    iget-boolean v0, v2, Lcom/anagh/openliquid/activity/WallpaperActivity;->x0:Z

    .line 63
    .line 64
    if-nez v0, :cond_e

    .line 65
    .line 66
    iget-object v0, v2, Lcom/anagh/openliquid/activity/WallpaperActivity;->r0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eq v3, v0, :cond_2

    .line 73
    .line 74
    goto/16 :goto_9

    .line 75
    .line 76
    :cond_2
    iget-object v0, v2, Lcom/anagh/openliquid/activity/WallpaperActivity;->N:LS3/j;

    .line 77
    .line 78
    const/4 v4, 0x1

    .line 79
    invoke-virtual {v0, v4}, LS3/j;->C(Z)Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    if-nez v5, :cond_3

    .line 88
    .line 89
    iput-boolean v4, v2, Lcom/anagh/openliquid/activity/WallpaperActivity;->w0:Z

    .line 90
    .line 91
    iget-object v4, v2, Lcom/anagh/openliquid/activity/WallpaperActivity;->n0:Landroid/os/Handler;

    .line 92
    .line 93
    new-instance v5, Lcom/anagh/openliquid/activity/L;

    .line 94
    .line 95
    const/4 v6, 0x2

    .line 96
    invoke-direct {v5, v2, v3, v0, v6}, Lcom/anagh/openliquid/activity/L;-><init>(Lcom/anagh/openliquid/activity/WallpaperActivity;ILjava/util/List;I)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v4, v5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 100
    .line 101
    .line 102
    :cond_3
    iget-object v4, v2, Lcom/anagh/openliquid/activity/WallpaperActivity;->N:LS3/j;

    .line 103
    .line 104
    monitor-enter v4

    .line 105
    :try_start_0
    new-instance v5, Ljava/util/ArrayList;

    .line 106
    .line 107
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 108
    .line 109
    .line 110
    const-string v0, "all"

    .line 111
    .line 112
    iget-object v6, v4, LS3/j;->l:Ljava/lang/String;

    .line 113
    .line 114
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    const/4 v6, 0x0

    .line 119
    if-eqz v0, :cond_c

    .line 120
    .line 121
    iget-object v0, v4, LS3/j;->m:Ljava/lang/String;

    .line 122
    .line 123
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-nez v0, :cond_4

    .line 128
    .line 129
    goto/16 :goto_6

    .line 130
    .line 131
    :cond_4
    iget-object v0, v4, LS3/j;->a:Lw3/k0;

    .line 132
    .line 133
    iget-boolean v7, v4, LS3/j;->k:Z

    .line 134
    .line 135
    if-eqz v7, :cond_5

    .line 136
    .line 137
    const-string v7, "tablet_land"

    .line 138
    .line 139
    goto :goto_0

    .line 140
    :cond_5
    const-string v7, "phone_port"

    .line 141
    .line 142
    :goto_0
    const-string v8, "wallpaper_cc0_scenic_v5_"

    .line 143
    .line 144
    invoke-virtual {v8, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v7

    .line 148
    invoke-virtual {v0, v7}, Lw3/k0;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    if-eqz v0, :cond_b

    .line 153
    .line 154
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 155
    .line 156
    .line 157
    move-result v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 158
    if-eqz v7, :cond_6

    .line 159
    .line 160
    goto/16 :goto_5

    .line 161
    .line 162
    :cond_6
    :try_start_1
    new-instance v7, Lorg/json/JSONArray;

    .line 163
    .line 164
    invoke-direct {v7, v0}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    const/4 v0, 0x0

    .line 168
    :goto_1
    invoke-virtual {v7}, Lorg/json/JSONArray;->length()I

    .line 169
    .line 170
    .line 171
    move-result v8

    .line 172
    if-ge v0, v8, :cond_a

    .line 173
    .line 174
    invoke-virtual {v7, v0}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 175
    .line 176
    .line 177
    move-result-object v8

    .line 178
    if-nez v8, :cond_7

    .line 179
    .line 180
    goto :goto_3

    .line 181
    :cond_7
    const-string v9, "k"

    .line 182
    .line 183
    const-string v10, ""

    .line 184
    .line 185
    invoke-virtual {v8, v9, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v13

    .line 189
    const-string v9, "t"

    .line 190
    .line 191
    const-string v10, ""

    .line 192
    .line 193
    invoke-virtual {v8, v9, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v14

    .line 197
    const-string v9, "p"

    .line 198
    .line 199
    const-string v10, ""

    .line 200
    .line 201
    invoke-virtual {v8, v9, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v15

    .line 205
    const-string v9, "f"

    .line 206
    .line 207
    const-string v10, ""

    .line 208
    .line 209
    invoke-virtual {v8, v9, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v9

    .line 213
    const-string v10, "c"

    .line 214
    .line 215
    const-string v11, "nature"

    .line 216
    .line 217
    invoke-virtual {v8, v10, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v17

    .line 221
    invoke-virtual {v13}, Ljava/lang/String;->isEmpty()Z

    .line 222
    .line 223
    .line 224
    move-result v8

    .line 225
    if-nez v8, :cond_9

    .line 226
    .line 227
    invoke-virtual {v14}, Ljava/lang/String;->isEmpty()Z

    .line 228
    .line 229
    .line 230
    move-result v8

    .line 231
    if-nez v8, :cond_9

    .line 232
    .line 233
    invoke-virtual {v15}, Ljava/lang/String;->isEmpty()Z

    .line 234
    .line 235
    .line 236
    move-result v8

    .line 237
    if-nez v8, :cond_9

    .line 238
    .line 239
    invoke-virtual {v9}, Ljava/lang/String;->isEmpty()Z

    .line 240
    .line 241
    .line 242
    move-result v8

    .line 243
    if-eqz v8, :cond_8

    .line 244
    .line 245
    move-object/from16 v16, v15

    .line 246
    .line 247
    goto :goto_2

    .line 248
    :cond_8
    move-object/from16 v16, v9

    .line 249
    .line 250
    :goto_2
    new-instance v11, LS3/c;

    .line 251
    .line 252
    const-string v18, ""

    .line 253
    .line 254
    const/4 v12, 0x1

    .line 255
    invoke-direct/range {v11 .. v18}, LS3/c;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    move-object/from16 v8, v17

    .line 259
    .line 260
    invoke-virtual {v4, v5, v11}, LS3/j;->b(Ljava/util/ArrayList;LS3/c;)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v4, v8, v11}, LS3/j;->w(Ljava/lang/String;LS3/c;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 264
    .line 265
    .line 266
    goto :goto_3

    .line 267
    :catchall_0
    move-exception v0

    .line 268
    goto :goto_4

    .line 269
    :cond_9
    :goto_3
    add-int/lit8 v0, v0, 0x1

    .line 270
    .line 271
    goto :goto_1

    .line 272
    :goto_4
    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 273
    .line 274
    .line 275
    :cond_a
    monitor-exit v4

    .line 276
    goto :goto_7

    .line 277
    :catchall_1
    move-exception v0

    .line 278
    goto :goto_8

    .line 279
    :cond_b
    :goto_5
    monitor-exit v4

    .line 280
    goto :goto_7

    .line 281
    :cond_c
    :goto_6
    monitor-exit v4

    .line 282
    :goto_7
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 283
    .line 284
    .line 285
    move-result v0

    .line 286
    if-nez v0, :cond_d

    .line 287
    .line 288
    iget-object v0, v2, Lcom/anagh/openliquid/activity/WallpaperActivity;->n0:Landroid/os/Handler;

    .line 289
    .line 290
    new-instance v4, Lcom/anagh/openliquid/activity/K;

    .line 291
    .line 292
    const/4 v7, 0x1

    .line 293
    invoke-direct {v4, v2, v3, v5, v7}, Lcom/anagh/openliquid/activity/K;-><init>(Lcom/anagh/openliquid/activity/WallpaperActivity;ILjava/util/ArrayList;I)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v0, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 297
    .line 298
    .line 299
    :cond_d
    invoke-virtual {v2, v3, v6}, Lcom/anagh/openliquid/activity/WallpaperActivity;->U(IZ)V

    .line 300
    .line 301
    .line 302
    goto :goto_9

    .line 303
    :goto_8
    :try_start_3
    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 304
    throw v0

    .line 305
    :cond_e
    :goto_9
    return-void

    .line 306
    nop

    .line 307
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
