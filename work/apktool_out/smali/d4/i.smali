.class public final synthetic Ld4/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Ld4/m;

.field public final synthetic l:Landroid/content/Context;

.field public final synthetic m:Lcom/anagh/weather/network/o;

.field public final synthetic n:Ljava/lang/String;

.field public final synthetic o:Z

.field public final synthetic p:Ljava/lang/String;

.field public final synthetic q:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ld4/m;Landroid/content/Context;Lcom/anagh/weather/network/o;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld4/i;->k:Ld4/m;

    iput-object p2, p0, Ld4/i;->l:Landroid/content/Context;

    iput-object p3, p0, Ld4/i;->m:Lcom/anagh/weather/network/o;

    iput-object p4, p0, Ld4/i;->n:Ljava/lang/String;

    iput-boolean p5, p0, Ld4/i;->o:Z

    iput-object p6, p0, Ld4/i;->p:Ljava/lang/String;

    iput-object p7, p0, Ld4/i;->q:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 12

    .line 1
    iget-object v1, p0, Ld4/i;->k:Ld4/m;

    .line 2
    .line 3
    iget-object v2, p0, Ld4/i;->l:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v7, p0, Ld4/i;->m:Lcom/anagh/weather/network/o;

    .line 6
    .line 7
    iget-object v0, p0, Ld4/i;->n:Ljava/lang/String;

    .line 8
    .line 9
    iget-boolean v3, p0, Ld4/i;->o:Z

    .line 10
    .line 11
    iget-object v4, p0, Ld4/i;->p:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v5, p0, Ld4/i;->q:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    invoke-static {v2}, Lcom/anagh/weather/network/c;->c(Landroid/content/Context;)Z

    .line 19
    .line 20
    .line 21
    move-result v6

    .line 22
    if-eqz v6, :cond_0

    .line 23
    .line 24
    invoke-static {v2}, Ld4/a;->b(Landroid/content/Context;)Z

    .line 25
    .line 26
    .line 27
    move-result v6

    .line 28
    if-eqz v6, :cond_1

    .line 29
    .line 30
    :cond_0
    move-object v10, v7

    .line 31
    goto/16 :goto_2

    .line 32
    .line 33
    :cond_1
    iget-object v6, v1, Ld4/m;->d:Ljava/lang/Object;

    .line 34
    .line 35
    monitor-enter v6

    .line 36
    :try_start_0
    invoke-virtual {v1, v0}, Ld4/m;->l(Ljava/lang/String;)Z

    .line 37
    .line 38
    .line 39
    move-result v8

    .line 40
    const/4 v9, 0x1

    .line 41
    if-eqz v8, :cond_2

    .line 42
    .line 43
    iput-boolean v9, v1, Ld4/m;->f:Z

    .line 44
    .line 45
    monitor-exit v6

    .line 46
    return-void

    .line 47
    :catchall_0
    move-exception v0

    .line 48
    goto :goto_1

    .line 49
    :cond_2
    iput-boolean v9, v1, Ld4/m;->e:Z

    .line 50
    .line 51
    const/4 v8, 0x0

    .line 52
    iput-boolean v8, v1, Ld4/m;->f:Z

    .line 53
    .line 54
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 55
    .line 56
    .line 57
    move-result-wide v10

    .line 58
    iput-wide v10, v1, Ld4/m;->g:J

    .line 59
    .line 60
    iput-object v0, v1, Ld4/m;->h:Ljava/lang/String;

    .line 61
    .line 62
    iget v0, v1, Ld4/m;->k:I

    .line 63
    .line 64
    add-int/lit8 v8, v0, 0x1

    .line 65
    .line 66
    iput v8, v1, Ld4/m;->k:I

    .line 67
    .line 68
    monitor-exit v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    invoke-static {v2}, Lw3/j0;->y(Landroid/content/Context;)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-nez v0, :cond_3

    .line 74
    .line 75
    move-object v10, v7

    .line 76
    sget-object v7, Lcom/anagh/weather/network/i;->k:Lcom/anagh/weather/network/i;

    .line 77
    .line 78
    move v6, v8

    .line 79
    const/4 v8, 0x1

    .line 80
    const/4 v9, 0x0

    .line 81
    invoke-virtual/range {v1 .. v10}, Ld4/m;->i(Landroid/content/Context;ZLjava/lang/String;Ljava/lang/String;ILcom/anagh/weather/network/i;ZZLcom/anagh/weather/network/o;)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_3
    move-object v10, v7

    .line 86
    move v6, v8

    .line 87
    :try_start_1
    new-instance v8, Lcom/anagh/weather/network/j;

    .line 88
    .line 89
    invoke-direct {v8}, Lcom/anagh/weather/network/j;-><init>()V

    .line 90
    .line 91
    .line 92
    new-instance v0, Ld4/c;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 93
    .line 94
    move v7, v3

    .line 95
    move-object v3, v2

    .line 96
    move v2, v6

    .line 97
    move-object v6, v5

    .line 98
    move-object v5, v4

    .line 99
    move v4, v7

    .line 100
    move-object v7, v10

    .line 101
    :try_start_2
    invoke-direct/range {v0 .. v7}, Ld4/c;-><init>(Ld4/m;ILandroid/content/Context;ZLjava/lang/String;Ljava/lang/String;Lcom/anagh/weather/network/o;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 102
    .line 103
    .line 104
    move v6, v2

    .line 105
    move-object v2, v3

    .line 106
    :try_start_3
    invoke-virtual {v8, v2, v0}, Lcom/anagh/weather/network/j;->b(Landroid/content/Context;Lcom/anagh/weather/network/h;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :catchall_1
    move-exception v0

    .line 111
    goto :goto_0

    .line 112
    :catchall_2
    move-exception v0

    .line 113
    move v6, v2

    .line 114
    move-object v2, v3

    .line 115
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v1, v6}, Ld4/m;->h(I)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1, v2, v0}, Ld4/m;->e(Landroid/content/Context;Ljava/lang/Throwable;)V

    .line 122
    .line 123
    .line 124
    goto :goto_3

    .line 125
    :goto_1
    :try_start_4
    monitor-exit v6
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 126
    throw v0

    .line 127
    :goto_2
    if-eqz v10, :cond_4

    .line 128
    .line 129
    invoke-virtual {v1, v2, v10}, Ld4/m;->d(Landroid/content/Context;Lcom/anagh/weather/network/o;)V

    .line 130
    .line 131
    .line 132
    :cond_4
    :goto_3
    return-void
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
