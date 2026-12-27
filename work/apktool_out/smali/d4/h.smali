.class public final synthetic Ld4/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Ld4/m;

.field public final synthetic l:Z

.field public final synthetic m:Landroid/content/Context;

.field public final synthetic n:Ljava/lang/String;

.field public final synthetic o:Ljava/lang/String;

.field public final synthetic p:Lcom/anagh/weather/network/o;

.field public final synthetic q:Ljava/lang/String;

.field public final synthetic r:Z


# direct methods
.method public synthetic constructor <init>(Ld4/m;ZLandroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/anagh/weather/network/o;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld4/h;->k:Ld4/m;

    iput-boolean p2, p0, Ld4/h;->l:Z

    iput-object p3, p0, Ld4/h;->m:Landroid/content/Context;

    iput-object p4, p0, Ld4/h;->n:Ljava/lang/String;

    iput-object p5, p0, Ld4/h;->o:Ljava/lang/String;

    iput-object p6, p0, Ld4/h;->p:Lcom/anagh/weather/network/o;

    iput-object p7, p0, Ld4/h;->q:Ljava/lang/String;

    iput-boolean p8, p0, Ld4/h;->r:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    iget-object v3, v1, Ld4/h;->k:Ld4/m;

    .line 6
    .line 7
    iget-boolean v7, v1, Ld4/h;->l:Z

    .line 8
    .line 9
    iget-object v8, v1, Ld4/h;->m:Landroid/content/Context;

    .line 10
    .line 11
    iget-object v10, v1, Ld4/h;->n:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v11, v1, Ld4/h;->o:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v4, v1, Ld4/h;->p:Lcom/anagh/weather/network/o;

    .line 16
    .line 17
    iget-object v5, v1, Ld4/h;->q:Ljava/lang/String;

    .line 18
    .line 19
    iget-boolean v6, v1, Ld4/h;->r:Z

    .line 20
    .line 21
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    if-nez v7, :cond_0

    .line 25
    .line 26
    invoke-static {v8}, Lcom/anagh/weather/network/n;->l(Landroid/content/Context;)J

    .line 27
    .line 28
    .line 29
    move-result-wide v12

    .line 30
    const/4 v9, 0x1

    .line 31
    const-wide/16 v14, 0x0

    .line 32
    .line 33
    const-wide/16 v16, 0x0

    .line 34
    .line 35
    invoke-static/range {v8 .. v17}, Lcom/anagh/weather/network/n;->t(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;JDD)Z

    .line 36
    .line 37
    .line 38
    move-result v9

    .line 39
    if-eqz v9, :cond_0

    .line 40
    .line 41
    const/4 v9, 0x2

    .line 42
    invoke-static/range {v8 .. v17}, Lcom/anagh/weather/network/n;->t(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;JDD)Z

    .line 43
    .line 44
    .line 45
    move-result v9

    .line 46
    if-eqz v9, :cond_0

    .line 47
    .line 48
    const/4 v9, 0x3

    .line 49
    invoke-static/range {v8 .. v17}, Lcom/anagh/weather/network/n;->t(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;JDD)Z

    .line 50
    .line 51
    .line 52
    move-result v9

    .line 53
    if-eqz v9, :cond_0

    .line 54
    .line 55
    invoke-static {v8}, Lcom/anagh/weather/network/n;->x(Landroid/content/Context;)Lcom/anagh/weather/network/m;

    .line 56
    .line 57
    .line 58
    move-result-object v9

    .line 59
    iget-object v12, v9, Lcom/anagh/weather/network/m;->b:Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 60
    .line 61
    if-eqz v12, :cond_0

    .line 62
    .line 63
    iget-object v12, v9, Lcom/anagh/weather/network/m;->c:Lcom/anagh/weather/model/openweathermodel/HourlyResponse;

    .line 64
    .line 65
    if-eqz v12, :cond_0

    .line 66
    .line 67
    iget-object v12, v9, Lcom/anagh/weather/network/m;->d:Lcom/anagh/weather/model/openweathermodel/DailyResponse;

    .line 68
    .line 69
    if-eqz v12, :cond_0

    .line 70
    .line 71
    if-eqz v4, :cond_8

    .line 72
    .line 73
    invoke-virtual {v3, v4, v9}, Ld4/m;->c(Lcom/anagh/weather/network/o;Lcom/anagh/weather/network/m;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_0
    invoke-static {v8}, Lcom/anagh/weather/network/c;->c(Landroid/content/Context;)Z

    .line 78
    .line 79
    .line 80
    move-result v9

    .line 81
    if-eqz v9, :cond_7

    .line 82
    .line 83
    invoke-static {v8}, Ld4/a;->b(Landroid/content/Context;)Z

    .line 84
    .line 85
    .line 86
    move-result v9

    .line 87
    if-eqz v9, :cond_1

    .line 88
    .line 89
    goto/16 :goto_3

    .line 90
    .line 91
    :cond_1
    iget-object v9, v3, Ld4/m;->d:Ljava/lang/Object;

    .line 92
    .line 93
    monitor-enter v9

    .line 94
    :try_start_0
    invoke-virtual {v3, v5}, Ld4/m;->l(Ljava/lang/String;)Z

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    if-eqz v4, :cond_2

    .line 99
    .line 100
    iput-boolean v2, v3, Ld4/m;->f:Z

    .line 101
    .line 102
    monitor-exit v9

    .line 103
    return-void

    .line 104
    :catchall_0
    move-exception v0

    .line 105
    goto/16 :goto_2

    .line 106
    .line 107
    :cond_2
    iput-boolean v2, v3, Ld4/m;->e:Z

    .line 108
    .line 109
    iput-boolean v0, v3, Ld4/m;->f:Z

    .line 110
    .line 111
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 112
    .line 113
    .line 114
    move-result-wide v12

    .line 115
    iput-wide v12, v3, Ld4/m;->g:J

    .line 116
    .line 117
    iput-object v5, v3, Ld4/m;->h:Ljava/lang/String;

    .line 118
    .line 119
    iget v4, v3, Ld4/m;->k:I

    .line 120
    .line 121
    add-int/lit8 v5, v4, 0x1

    .line 122
    .line 123
    iput v5, v3, Ld4/m;->k:I

    .line 124
    .line 125
    monitor-exit v9
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 126
    if-nez v7, :cond_5

    .line 127
    .line 128
    sget-object v4, Lcom/anagh/weather/network/n;->a:Ljava/lang/Object;

    .line 129
    .line 130
    invoke-virtual {v8}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    invoke-static {v4}, Lcom/anagh/weather/network/n;->o(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    const-string v9, "cached_loc_ts"

    .line 139
    .line 140
    const-wide/16 v12, 0x0

    .line 141
    .line 142
    invoke-interface {v4, v9, v12, v13}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 143
    .line 144
    .line 145
    move-result-wide v14

    .line 146
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 147
    .line 148
    .line 149
    move-result-wide v16

    .line 150
    cmp-long v9, v14, v12

    .line 151
    .line 152
    if-lez v9, :cond_4

    .line 153
    .line 154
    sub-long v16, v16, v14

    .line 155
    .line 156
    cmp-long v9, v16, v12

    .line 157
    .line 158
    if-ltz v9, :cond_4

    .line 159
    .line 160
    const-wide/32 v14, 0x1d4c0

    .line 161
    .line 162
    .line 163
    cmp-long v9, v16, v14

    .line 164
    .line 165
    if-gtz v9, :cond_4

    .line 166
    .line 167
    const-string v9, "cached_lat"

    .line 168
    .line 169
    invoke-interface {v4, v9}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 170
    .line 171
    .line 172
    move-result v14

    .line 173
    if-eqz v14, :cond_4

    .line 174
    .line 175
    const-string v14, "cached_lon"

    .line 176
    .line 177
    invoke-interface {v4, v14}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 178
    .line 179
    .line 180
    move-result v15

    .line 181
    if-eqz v15, :cond_4

    .line 182
    .line 183
    invoke-interface {v4, v9, v12, v13}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 184
    .line 185
    .line 186
    move-result-wide v15

    .line 187
    invoke-static/range {v15 .. v16}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 188
    .line 189
    .line 190
    move-result-wide v15

    .line 191
    invoke-interface {v4, v14, v12, v13}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 192
    .line 193
    .line 194
    move-result-wide v12

    .line 195
    invoke-static {v12, v13}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 196
    .line 197
    .line 198
    move-result-wide v12

    .line 199
    const-wide/16 v17, 0x0

    .line 200
    .line 201
    cmpl-double v4, v15, v17

    .line 202
    .line 203
    if-nez v4, :cond_3

    .line 204
    .line 205
    cmpl-double v4, v12, v17

    .line 206
    .line 207
    if-eqz v4, :cond_4

    .line 208
    .line 209
    :cond_3
    const/4 v4, 0x2

    .line 210
    new-array v4, v4, [D

    .line 211
    .line 212
    aput-wide v15, v4, v0

    .line 213
    .line 214
    aput-wide v12, v4, v2

    .line 215
    .line 216
    goto :goto_0

    .line 217
    :cond_4
    const/4 v4, 0x0

    .line 218
    :goto_0
    if-eqz v4, :cond_5

    .line 219
    .line 220
    aget-wide v12, v4, v0

    .line 221
    .line 222
    aget-wide v14, v4, v2

    .line 223
    .line 224
    const/4 v9, 0x0

    .line 225
    move-object v4, v8

    .line 226
    move-wide v7, v14

    .line 227
    move-wide/from16 v19, v12

    .line 228
    .line 229
    move v13, v5

    .line 230
    move-object v12, v11

    .line 231
    move-object v11, v10

    .line 232
    move v10, v6

    .line 233
    move-wide/from16 v5, v19

    .line 234
    .line 235
    invoke-virtual/range {v3 .. v13}, Ld4/m;->p(Landroid/content/Context;DDZZLjava/lang/String;Ljava/lang/String;I)V

    .line 236
    .line 237
    .line 238
    return-void

    .line 239
    :cond_5
    move v13, v5

    .line 240
    move v5, v6

    .line 241
    invoke-static {v8}, Lw3/j0;->y(Landroid/content/Context;)Z

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    if-nez v0, :cond_6

    .line 246
    .line 247
    sget-object v9, Lcom/anagh/weather/network/i;->k:Lcom/anagh/weather/network/i;

    .line 248
    .line 249
    move-object v6, v10

    .line 250
    const/4 v10, 0x0

    .line 251
    const/4 v12, 0x0

    .line 252
    move-object v4, v11

    .line 253
    move v11, v7

    .line 254
    move-object v7, v4

    .line 255
    move-object v4, v8

    .line 256
    move v8, v13

    .line 257
    invoke-virtual/range {v3 .. v12}, Ld4/m;->i(Landroid/content/Context;ZLjava/lang/String;Ljava/lang/String;ILcom/anagh/weather/network/i;ZZLcom/anagh/weather/network/o;)V

    .line 258
    .line 259
    .line 260
    return-void

    .line 261
    :cond_6
    :try_start_1
    new-instance v0, Lcom/anagh/weather/network/j;

    .line 262
    .line 263
    invoke-direct {v0}, Lcom/anagh/weather/network/j;-><init>()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 264
    .line 265
    .line 266
    move-object v4, v3

    .line 267
    :try_start_2
    new-instance v3, Ld4/d;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 268
    .line 269
    move-object v6, v8

    .line 270
    move-object v9, v10

    .line 271
    move-object v10, v11

    .line 272
    move v8, v5

    .line 273
    move v5, v13

    .line 274
    :try_start_3
    invoke-direct/range {v3 .. v10}, Ld4/d;-><init>(Ld4/m;ILandroid/content/Context;ZZLjava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 275
    .line 276
    .line 277
    move-object v2, v3

    .line 278
    move-object v3, v4

    .line 279
    move v13, v5

    .line 280
    move-object v8, v6

    .line 281
    :try_start_4
    invoke-virtual {v0, v8, v2}, Lcom/anagh/weather/network/j;->b(Landroid/content/Context;Lcom/anagh/weather/network/h;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 282
    .line 283
    .line 284
    return-void

    .line 285
    :catchall_1
    move-exception v0

    .line 286
    goto :goto_1

    .line 287
    :catchall_2
    move-exception v0

    .line 288
    move-object v3, v4

    .line 289
    move v13, v5

    .line 290
    move-object v8, v6

    .line 291
    goto :goto_1

    .line 292
    :catchall_3
    move-exception v0

    .line 293
    move-object v3, v4

    .line 294
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    invoke-virtual {v3, v13}, Ld4/m;->h(I)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v3, v8, v0}, Ld4/m;->e(Landroid/content/Context;Ljava/lang/Throwable;)V

    .line 301
    .line 302
    .line 303
    goto :goto_4

    .line 304
    :goto_2
    :try_start_5
    monitor-exit v9
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 305
    throw v0

    .line 306
    :cond_7
    :goto_3
    if-eqz v4, :cond_8

    .line 307
    .line 308
    invoke-virtual {v3, v8, v4}, Ld4/m;->d(Landroid/content/Context;Lcom/anagh/weather/network/o;)V

    .line 309
    .line 310
    .line 311
    :cond_8
    :goto_4
    return-void
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
.end method
