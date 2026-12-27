.class public final synthetic Lcom/google/android/gms/ads/internal/util/G;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/google/android/gms/ads/internal/util/G;->k:I

    iput-object p2, p0, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lr2/i;

    .line 4
    .line 5
    iget-object v0, v0, Lr2/i;->l:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lr2/i;

    .line 11
    .line 12
    iget-object v1, v1, Lr2/i;->m:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v1, Lr2/i;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    iget-object v1, v1, Lr2/i;->m:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v1, Lr2/l;

    .line 21
    .line 22
    invoke-virtual {v1}, Lr2/l;->i()V

    .line 23
    .line 24
    .line 25
    :cond_0
    monitor-exit v0

    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception v1

    .line 28
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    throw v1
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method private final c()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ls0/i;

    .line 4
    .line 5
    iget-object v0, v0, Ls0/i;->a:Ls0/m;

    .line 6
    .line 7
    iget-object v0, v0, Ls0/m;->h:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "readWriteLock.readLock()"

    .line 14
    .line 15
    invoke-static {v0, v1}, LI4/d;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 19
    .line 20
    .line 21
    :try_start_0
    iget-object v1, p0, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v1, Ls0/i;

    .line 24
    .line 25
    invoke-virtual {v1}, Ls0/i;->a()Z

    .line 26
    .line 27
    .line 28
    move-result v1
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v0, Ls0/i;

    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_0
    :try_start_1
    iget-object v1, p0, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v1, Ls0/i;

    .line 45
    .line 46
    iget-object v1, v1, Ls0/i;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 47
    .line 48
    const/4 v2, 0x1

    .line 49
    const/4 v3, 0x0

    .line 50
    invoke-virtual {v1, v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 51
    .line 52
    .line 53
    move-result v1
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 54
    if-nez v1, :cond_1

    .line 55
    .line 56
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v0, Ls0/i;

    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_1
    :try_start_2
    iget-object v1, p0, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v1, Ls0/i;

    .line 70
    .line 71
    iget-object v1, v1, Ls0/i;->a:Ls0/m;

    .line 72
    .line 73
    invoke-virtual {v1}, Ls0/m;->g()Lw0/b;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-interface {v1}, Lw0/b;->v()Lx0/c;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v1}, Lx0/c;->y()Z

    .line 82
    .line 83
    .line 84
    move-result v1
    :try_end_2
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 85
    if-eqz v1, :cond_2

    .line 86
    .line 87
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 88
    .line 89
    .line 90
    iget-object v0, p0, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v0, Ls0/i;

    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_2
    :try_start_3
    iget-object v1, p0, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v1, Ls0/i;

    .line 101
    .line 102
    iget-object v1, v1, Ls0/i;->a:Ls0/m;

    .line 103
    .line 104
    invoke-virtual {v1}, Ls0/m;->g()Lw0/b;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-interface {v1}, Lw0/b;->v()Lx0/c;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-virtual {v1}, Lx0/c;->c()V
    :try_end_3
    .catch Ljava/lang/IllegalStateException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 113
    .line 114
    .line 115
    :try_start_4
    invoke-virtual {p0}, Lcom/google/android/gms/ads/internal/util/G;->a()Lx4/i;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    invoke-virtual {v1}, Lx0/c;->C()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 120
    .line 121
    .line 122
    :try_start_5
    invoke-virtual {v1}, Lx0/c;->j()V
    :try_end_5
    .catch Ljava/lang/IllegalStateException; {:try_start_5 .. :try_end_5} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 123
    .line 124
    .line 125
    :goto_0
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 126
    .line 127
    .line 128
    iget-object v0, p0, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast v0, Ls0/i;

    .line 131
    .line 132
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    goto :goto_1

    .line 136
    :catchall_0
    move-exception v1

    .line 137
    goto :goto_5

    .line 138
    :catchall_1
    move-exception v2

    .line 139
    :try_start_6
    invoke-virtual {v1}, Lx0/c;->j()V

    .line 140
    .line 141
    .line 142
    throw v2
    :try_end_6
    .catch Ljava/lang/IllegalStateException; {:try_start_6 .. :try_end_6} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 143
    :catch_0
    :try_start_7
    sget-object v2, Lw4/r;->k:Lw4/r;

    .line 144
    .line 145
    goto :goto_0

    .line 146
    :catch_1
    sget-object v2, Lw4/r;->k:Lw4/r;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 147
    .line 148
    goto :goto_0

    .line 149
    :goto_1
    move-object v0, v2

    .line 150
    check-cast v0, Ljava/util/Collection;

    .line 151
    .line 152
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    if-nez v0, :cond_4

    .line 157
    .line 158
    iget-object v0, p0, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 159
    .line 160
    check-cast v0, Ls0/i;

    .line 161
    .line 162
    iget-object v1, v0, Ls0/i;->i:Lo/f;

    .line 163
    .line 164
    monitor-enter v1

    .line 165
    :try_start_8
    iget-object v0, v0, Ls0/i;->i:Lo/f;

    .line 166
    .line 167
    invoke-virtual {v0}, Lo/f;->iterator()Ljava/util/Iterator;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    :goto_2
    move-object v3, v0

    .line 172
    check-cast v3, Lo/b;

    .line 173
    .line 174
    invoke-virtual {v3}, Lo/b;->hasNext()Z

    .line 175
    .line 176
    .line 177
    move-result v4

    .line 178
    if-eqz v4, :cond_3

    .line 179
    .line 180
    invoke-virtual {v3}, Lo/b;->next()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    check-cast v3, Ljava/util/Map$Entry;

    .line 185
    .line 186
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    check-cast v3, Ls0/h;

    .line 191
    .line 192
    invoke-virtual {v3, v2}, Ls0/h;->a(Ljava/util/Set;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 193
    .line 194
    .line 195
    goto :goto_2

    .line 196
    :catchall_2
    move-exception v0

    .line 197
    goto :goto_3

    .line 198
    :cond_3
    monitor-exit v1

    .line 199
    goto :goto_4

    .line 200
    :goto_3
    monitor-exit v1

    .line 201
    throw v0

    .line 202
    :cond_4
    :goto_4
    return-void

    .line 203
    :goto_5
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 204
    .line 205
    .line 206
    iget-object v0, p0, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 207
    .line 208
    check-cast v0, Ls0/i;

    .line 209
    .line 210
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 211
    .line 212
    .line 213
    throw v1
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


# virtual methods
.method public a()Lx4/i;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ls0/i;

    .line 4
    .line 5
    new-instance v1, Lx4/i;

    .line 6
    .line 7
    invoke-direct {v1}, Lx4/i;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v0, v0, Ls0/i;->a:Ls0/m;

    .line 11
    .line 12
    new-instance v2, LE1/g;

    .line 13
    .line 14
    const-string v3, "SELECT * FROM room_table_modification_log WHERE invalidated = 1;"

    .line 15
    .line 16
    invoke-direct {v2, v3}, LE1/g;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v2}, Ls0/m;->l(Lw0/d;)Landroid/database/Cursor;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    :goto_0
    :try_start_0
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v1, v2}, Lx4/i;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception v1

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    invoke-interface {v0}, Ljava/io/Closeable;->close()V

    .line 45
    .line 46
    .line 47
    invoke-static {v1}, Lcom/bumptech/glide/d;->c(Lx4/i;)Lx4/i;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iget-object v1, v0, Lx4/i;->k:Lx4/f;

    .line 52
    .line 53
    invoke-virtual {v1}, Lx4/f;->isEmpty()Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-nez v1, :cond_3

    .line 58
    .line 59
    iget-object v1, p0, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v1, Ls0/i;

    .line 62
    .line 63
    iget-object v1, v1, Ls0/i;->g:Lx0/j;

    .line 64
    .line 65
    const-string v2, "Required value was null."

    .line 66
    .line 67
    if-eqz v1, :cond_2

    .line 68
    .line 69
    iget-object v1, p0, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v1, Ls0/i;

    .line 72
    .line 73
    iget-object v1, v1, Ls0/i;->g:Lx0/j;

    .line 74
    .line 75
    if-eqz v1, :cond_1

    .line 76
    .line 77
    invoke-virtual {v1}, Lx0/j;->c()I

    .line 78
    .line 79
    .line 80
    return-object v0

    .line 81
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 82
    .line 83
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    throw v0

    .line 87
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 88
    .line 89
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw v0

    .line 93
    :cond_3
    return-object v0

    .line 94
    :goto_1
    :try_start_1
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 95
    :catchall_1
    move-exception v2

    .line 96
    invoke-static {v0, v1}, Le2/e;->f(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 97
    .line 98
    .line 99
    throw v2
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method

.method public final run()V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v0, 0x0

    .line 5
    const-wide/16 v3, 0x0

    .line 6
    .line 7
    const-wide/16 v5, 0x3e8

    .line 8
    .line 9
    const/4 v7, 0x2

    .line 10
    const/4 v8, 0x1

    .line 11
    const/4 v9, 0x0

    .line 12
    iget v10, v1, Lcom/google/android/gms/ads/internal/util/G;->k:I

    .line 13
    .line 14
    packed-switch v10, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    iget-object v0, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, LV1/l;

    .line 20
    .line 21
    iput-boolean v9, v0, LV1/l;->b:Z

    .line 22
    .line 23
    iget-object v2, v0, LV1/l;->a:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 26
    .line 27
    iget-object v3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->K:LV/e;

    .line 28
    .line 29
    if-eqz v3, :cond_0

    .line 30
    .line 31
    invoke-virtual {v3}, LV/e;->g()Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-eqz v3, :cond_0

    .line 36
    .line 37
    iget v2, v0, LV1/l;->c:I

    .line 38
    .line 39
    invoke-virtual {v0, v2}, LV1/l;->d(I)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iget v3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->J:I

    .line 44
    .line 45
    if-ne v3, v7, :cond_1

    .line 46
    .line 47
    iget v0, v0, LV1/l;->c:I

    .line 48
    .line 49
    invoke-virtual {v2, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->B(I)V

    .line 50
    .line 51
    .line 52
    :cond_1
    :goto_0
    return-void

    .line 53
    :pswitch_0
    iget-object v0, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v0, Lcom/anagh/openliquid/internal/util/CustomIconView;

    .line 56
    .line 57
    iget-boolean v2, v0, Lcom/anagh/openliquid/internal/util/CustomIconView;->A:Z

    .line 58
    .line 59
    if-eqz v2, :cond_2

    .line 60
    .line 61
    iget-boolean v2, v0, Lcom/anagh/openliquid/internal/util/CustomIconView;->p:Z

    .line 62
    .line 63
    if-eqz v2, :cond_2

    .line 64
    .line 65
    invoke-virtual {v0}, Landroid/view/View;->isShown()Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-eqz v2, :cond_2

    .line 70
    .line 71
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1, v5, v6}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 75
    .line 76
    .line 77
    :cond_2
    return-void

    .line 78
    :pswitch_1
    iget-object v0, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v0, Lw3/p;

    .line 81
    .line 82
    iget-boolean v2, v0, Lw3/p;->Q:Z

    .line 83
    .line 84
    if-eqz v2, :cond_3

    .line 85
    .line 86
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 87
    .line 88
    .line 89
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 90
    .line 91
    .line 92
    move-result-wide v2

    .line 93
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 94
    .line 95
    .line 96
    move-result-wide v7

    .line 97
    rem-long/2addr v7, v5

    .line 98
    sub-long/2addr v5, v7

    .line 99
    add-long/2addr v5, v2

    .line 100
    invoke-virtual {v0, v1, v5, v6}, Landroid/graphics/drawable/Drawable;->scheduleSelf(Ljava/lang/Runnable;J)V

    .line 101
    .line 102
    .line 103
    :cond_3
    return-void

    .line 104
    :pswitch_2
    iget-object v0, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast v0, Lcom/anagh/openliquid/internal/testing/MemoryDumpActivity;

    .line 107
    .line 108
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 109
    .line 110
    .line 111
    return-void

    .line 112
    :pswitch_3
    invoke-direct {v1}, Lcom/google/android/gms/ads/internal/util/G;->c()V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :pswitch_4
    invoke-direct {v1}, Lcom/google/android/gms/ads/internal/util/G;->b()V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :pswitch_5
    iget-object v0, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;

    .line 123
    .line 124
    invoke-virtual {v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->D0()Z

    .line 125
    .line 126
    .line 127
    return-void

    .line 128
    :pswitch_6
    iget-object v2, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast v2, Lr0/s;

    .line 131
    .line 132
    iget-object v5, v2, Lr0/s;->m:Lr0/e0;

    .line 133
    .line 134
    if-eqz v5, :cond_11

    .line 135
    .line 136
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 137
    .line 138
    .line 139
    move-result-wide v5

    .line 140
    iget-wide v7, v2, Lr0/s;->L:J

    .line 141
    .line 142
    const-wide/high16 v10, -0x8000000000000000L

    .line 143
    .line 144
    cmp-long v12, v7, v10

    .line 145
    .line 146
    if-nez v12, :cond_4

    .line 147
    .line 148
    :goto_1
    move-wide/from16 v16, v3

    .line 149
    .line 150
    goto :goto_2

    .line 151
    :cond_4
    sub-long v3, v5, v7

    .line 152
    .line 153
    goto :goto_1

    .line 154
    :goto_2
    iget-object v3, v2, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 155
    .line 156
    invoke-virtual {v3}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Lr0/L;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    iget-object v4, v2, Lr0/s;->K:Landroid/graphics/Rect;

    .line 161
    .line 162
    if-nez v4, :cond_5

    .line 163
    .line 164
    new-instance v4, Landroid/graphics/Rect;

    .line 165
    .line 166
    invoke-direct {v4}, Landroid/graphics/Rect;-><init>()V

    .line 167
    .line 168
    .line 169
    iput-object v4, v2, Lr0/s;->K:Landroid/graphics/Rect;

    .line 170
    .line 171
    :cond_5
    iget-object v4, v2, Lr0/s;->m:Lr0/e0;

    .line 172
    .line 173
    iget-object v4, v4, Lr0/e0;->k:Landroid/view/View;

    .line 174
    .line 175
    iget-object v7, v2, Lr0/s;->K:Landroid/graphics/Rect;

    .line 176
    .line 177
    iget-object v8, v3, Lr0/L;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 178
    .line 179
    if-nez v8, :cond_6

    .line 180
    .line 181
    invoke-virtual {v7, v9, v9, v9, v9}, Landroid/graphics/Rect;->set(IIII)V

    .line 182
    .line 183
    .line 184
    goto :goto_3

    .line 185
    :cond_6
    invoke-virtual {v8, v4}, Landroidx/recyclerview/widget/RecyclerView;->U(Landroid/view/View;)Landroid/graphics/Rect;

    .line 186
    .line 187
    .line 188
    move-result-object v4

    .line 189
    invoke-virtual {v7, v4}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 190
    .line 191
    .line 192
    :goto_3
    invoke-virtual {v3}, Lr0/L;->d()Z

    .line 193
    .line 194
    .line 195
    move-result v4

    .line 196
    if-eqz v4, :cond_8

    .line 197
    .line 198
    iget v4, v2, Lr0/s;->t:F

    .line 199
    .line 200
    iget v7, v2, Lr0/s;->r:F

    .line 201
    .line 202
    add-float/2addr v4, v7

    .line 203
    float-to-int v4, v4

    .line 204
    iget-object v7, v2, Lr0/s;->K:Landroid/graphics/Rect;

    .line 205
    .line 206
    iget v7, v7, Landroid/graphics/Rect;->left:I

    .line 207
    .line 208
    sub-int v7, v4, v7

    .line 209
    .line 210
    iget-object v8, v2, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 211
    .line 212
    invoke-virtual {v8}, Landroid/view/View;->getPaddingLeft()I

    .line 213
    .line 214
    .line 215
    move-result v8

    .line 216
    sub-int/2addr v7, v8

    .line 217
    iget v8, v2, Lr0/s;->r:F

    .line 218
    .line 219
    cmpg-float v12, v8, v0

    .line 220
    .line 221
    if-gez v12, :cond_7

    .line 222
    .line 223
    if-gez v7, :cond_7

    .line 224
    .line 225
    :goto_4
    move v15, v7

    .line 226
    goto :goto_5

    .line 227
    :cond_7
    cmpl-float v7, v8, v0

    .line 228
    .line 229
    if-lez v7, :cond_8

    .line 230
    .line 231
    iget-object v7, v2, Lr0/s;->m:Lr0/e0;

    .line 232
    .line 233
    iget-object v7, v7, Lr0/e0;->k:Landroid/view/View;

    .line 234
    .line 235
    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    .line 236
    .line 237
    .line 238
    move-result v7

    .line 239
    add-int/2addr v7, v4

    .line 240
    iget-object v4, v2, Lr0/s;->K:Landroid/graphics/Rect;

    .line 241
    .line 242
    iget v4, v4, Landroid/graphics/Rect;->right:I

    .line 243
    .line 244
    add-int/2addr v7, v4

    .line 245
    iget-object v4, v2, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 246
    .line 247
    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    .line 248
    .line 249
    .line 250
    move-result v4

    .line 251
    iget-object v8, v2, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 252
    .line 253
    invoke-virtual {v8}, Landroid/view/View;->getPaddingRight()I

    .line 254
    .line 255
    .line 256
    move-result v8

    .line 257
    sub-int/2addr v4, v8

    .line 258
    sub-int/2addr v7, v4

    .line 259
    if-lez v7, :cond_8

    .line 260
    .line 261
    goto :goto_4

    .line 262
    :cond_8
    const/4 v15, 0x0

    .line 263
    :goto_5
    invoke-virtual {v3}, Lr0/L;->e()Z

    .line 264
    .line 265
    .line 266
    move-result v3

    .line 267
    if-eqz v3, :cond_a

    .line 268
    .line 269
    iget v3, v2, Lr0/s;->u:F

    .line 270
    .line 271
    iget v4, v2, Lr0/s;->s:F

    .line 272
    .line 273
    add-float/2addr v3, v4

    .line 274
    float-to-int v3, v3

    .line 275
    iget-object v4, v2, Lr0/s;->K:Landroid/graphics/Rect;

    .line 276
    .line 277
    iget v4, v4, Landroid/graphics/Rect;->top:I

    .line 278
    .line 279
    sub-int v4, v3, v4

    .line 280
    .line 281
    iget-object v7, v2, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 282
    .line 283
    invoke-virtual {v7}, Landroid/view/View;->getPaddingTop()I

    .line 284
    .line 285
    .line 286
    move-result v7

    .line 287
    sub-int/2addr v4, v7

    .line 288
    iget v7, v2, Lr0/s;->s:F

    .line 289
    .line 290
    cmpg-float v8, v7, v0

    .line 291
    .line 292
    if-gez v8, :cond_9

    .line 293
    .line 294
    if-gez v4, :cond_9

    .line 295
    .line 296
    move v9, v4

    .line 297
    goto :goto_6

    .line 298
    :cond_9
    cmpl-float v0, v7, v0

    .line 299
    .line 300
    if-lez v0, :cond_a

    .line 301
    .line 302
    iget-object v0, v2, Lr0/s;->m:Lr0/e0;

    .line 303
    .line 304
    iget-object v0, v0, Lr0/e0;->k:Landroid/view/View;

    .line 305
    .line 306
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 307
    .line 308
    .line 309
    move-result v0

    .line 310
    add-int/2addr v0, v3

    .line 311
    iget-object v3, v2, Lr0/s;->K:Landroid/graphics/Rect;

    .line 312
    .line 313
    iget v3, v3, Landroid/graphics/Rect;->bottom:I

    .line 314
    .line 315
    add-int/2addr v0, v3

    .line 316
    iget-object v3, v2, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 317
    .line 318
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 319
    .line 320
    .line 321
    move-result v3

    .line 322
    iget-object v4, v2, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 323
    .line 324
    invoke-virtual {v4}, Landroid/view/View;->getPaddingBottom()I

    .line 325
    .line 326
    .line 327
    move-result v4

    .line 328
    sub-int/2addr v3, v4

    .line 329
    sub-int/2addr v0, v3

    .line 330
    if-lez v0, :cond_a

    .line 331
    .line 332
    move v9, v0

    .line 333
    :cond_a
    :goto_6
    if-eqz v15, :cond_b

    .line 334
    .line 335
    iget-object v13, v2, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 336
    .line 337
    iget-object v0, v2, Lr0/s;->m:Lr0/e0;

    .line 338
    .line 339
    iget-object v0, v0, Lr0/e0;->k:Landroid/view/View;

    .line 340
    .line 341
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 342
    .line 343
    .line 344
    move-result v14

    .line 345
    iget-object v0, v2, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 346
    .line 347
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 348
    .line 349
    .line 350
    iget-object v12, v2, Lr0/s;->w:Lr0/q;

    .line 351
    .line 352
    invoke-virtual/range {v12 .. v17}, Lr0/q;->h(Landroidx/recyclerview/widget/RecyclerView;IIJ)I

    .line 353
    .line 354
    .line 355
    move-result v15

    .line 356
    :cond_b
    move v0, v15

    .line 357
    if-eqz v9, :cond_c

    .line 358
    .line 359
    iget-object v13, v2, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 360
    .line 361
    iget-object v3, v2, Lr0/s;->m:Lr0/e0;

    .line 362
    .line 363
    iget-object v3, v3, Lr0/e0;->k:Landroid/view/View;

    .line 364
    .line 365
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 366
    .line 367
    .line 368
    move-result v14

    .line 369
    iget-object v3, v2, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 370
    .line 371
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 372
    .line 373
    .line 374
    iget-object v12, v2, Lr0/s;->w:Lr0/q;

    .line 375
    .line 376
    move v15, v9

    .line 377
    invoke-virtual/range {v12 .. v17}, Lr0/q;->h(Landroidx/recyclerview/widget/RecyclerView;IIJ)I

    .line 378
    .line 379
    .line 380
    move-result v9

    .line 381
    goto :goto_7

    .line 382
    :cond_c
    move v15, v9

    .line 383
    :goto_7
    if-nez v0, :cond_e

    .line 384
    .line 385
    if-eqz v9, :cond_d

    .line 386
    .line 387
    goto :goto_8

    .line 388
    :cond_d
    iput-wide v10, v2, Lr0/s;->L:J

    .line 389
    .line 390
    goto :goto_9

    .line 391
    :cond_e
    :goto_8
    iget-wide v3, v2, Lr0/s;->L:J

    .line 392
    .line 393
    cmp-long v7, v3, v10

    .line 394
    .line 395
    if-nez v7, :cond_f

    .line 396
    .line 397
    iput-wide v5, v2, Lr0/s;->L:J

    .line 398
    .line 399
    :cond_f
    iget-object v3, v2, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 400
    .line 401
    invoke-virtual {v3, v0, v9}, Landroidx/recyclerview/widget/RecyclerView;->scrollBy(II)V

    .line 402
    .line 403
    .line 404
    iget-object v0, v2, Lr0/s;->m:Lr0/e0;

    .line 405
    .line 406
    if-eqz v0, :cond_10

    .line 407
    .line 408
    invoke-virtual {v2, v0}, Lr0/s;->q(Lr0/e0;)V

    .line 409
    .line 410
    .line 411
    :cond_10
    iget-object v0, v2, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 412
    .line 413
    iget-object v3, v2, Lr0/s;->C:Lcom/google/android/gms/ads/internal/util/G;

    .line 414
    .line 415
    invoke-virtual {v0, v3}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 416
    .line 417
    .line 418
    iget-object v0, v2, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 419
    .line 420
    sget-object v2, LO/S;->a:Ljava/util/WeakHashMap;

    .line 421
    .line 422
    invoke-virtual {v0, v1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 423
    .line 424
    .line 425
    :cond_11
    :goto_9
    return-void

    .line 426
    :pswitch_7
    iget-object v2, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 427
    .line 428
    check-cast v2, Lr0/i;

    .line 429
    .line 430
    iget v3, v2, Lr0/i;->K:I

    .line 431
    .line 432
    iget-object v4, v2, Lr0/i;->J:Landroid/animation/ValueAnimator;

    .line 433
    .line 434
    if-eq v3, v8, :cond_12

    .line 435
    .line 436
    if-eq v3, v7, :cond_13

    .line 437
    .line 438
    goto :goto_a

    .line 439
    :cond_12
    invoke-virtual {v4}, Landroid/animation/ValueAnimator;->cancel()V

    .line 440
    .line 441
    .line 442
    :cond_13
    const/4 v3, 0x3

    .line 443
    iput v3, v2, Lr0/i;->K:I

    .line 444
    .line 445
    invoke-virtual {v4}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 446
    .line 447
    .line 448
    move-result-object v2

    .line 449
    check-cast v2, Ljava/lang/Float;

    .line 450
    .line 451
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 452
    .line 453
    .line 454
    move-result v2

    .line 455
    new-array v3, v7, [F

    .line 456
    .line 457
    aput v2, v3, v9

    .line 458
    .line 459
    aput v0, v3, v8

    .line 460
    .line 461
    invoke-virtual {v4, v3}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    .line 462
    .line 463
    .line 464
    const/16 v0, 0x1f4

    .line 465
    .line 466
    int-to-long v2, v0

    .line 467
    invoke-virtual {v4, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 468
    .line 469
    .line 470
    invoke-virtual {v4}, Landroid/animation/ValueAnimator;->start()V

    .line 471
    .line 472
    .line 473
    :goto_a
    return-void

    .line 474
    :pswitch_8
    iget-object v0, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 475
    .line 476
    check-cast v0, Ln3/j;

    .line 477
    .line 478
    iget-boolean v2, v0, Ln3/j;->P0:Z

    .line 479
    .line 480
    if-eqz v2, :cond_16

    .line 481
    .line 482
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 483
    .line 484
    .line 485
    move-result v2

    .line 486
    if-eqz v2, :cond_16

    .line 487
    .line 488
    iget-object v2, v0, Ln3/j;->Z1:Lm3/k;

    .line 489
    .line 490
    if-eqz v2, :cond_16

    .line 491
    .line 492
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 493
    .line 494
    .line 495
    move-result v2

    .line 496
    if-nez v2, :cond_14

    .line 497
    .line 498
    goto :goto_b

    .line 499
    :cond_14
    iget-boolean v2, v0, Ln3/j;->w1:Z

    .line 500
    .line 501
    const-wide/16 v3, 0x32

    .line 502
    .line 503
    if-nez v2, :cond_15

    .line 504
    .line 505
    iget-object v2, v0, Ln3/j;->Z1:Lm3/k;

    .line 506
    .line 507
    invoke-virtual {v2, v3, v4}, Lm3/k;->d(J)V

    .line 508
    .line 509
    .line 510
    :cond_15
    invoke-virtual {v0, v1, v3, v4}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 511
    .line 512
    .line 513
    :cond_16
    :goto_b
    return-void

    .line 514
    :pswitch_9
    iget-object v0, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 515
    .line 516
    check-cast v0, Landroidx/appcompat/widget/Toolbar;

    .line 517
    .line 518
    iget-object v0, v0, Landroidx/appcompat/widget/Toolbar;->k:Landroidx/appcompat/widget/ActionMenuView;

    .line 519
    .line 520
    if-eqz v0, :cond_17

    .line 521
    .line 522
    iget-object v0, v0, Landroidx/appcompat/widget/ActionMenuView;->D:Lm/k;

    .line 523
    .line 524
    if-eqz v0, :cond_17

    .line 525
    .line 526
    invoke-virtual {v0}, Lm/k;->n()Z

    .line 527
    .line 528
    .line 529
    :cond_17
    return-void

    .line 530
    :pswitch_a
    iget-object v0, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 531
    .line 532
    check-cast v0, Lm/d0;

    .line 533
    .line 534
    iput-object v2, v0, Lm/d0;->w:Lcom/google/android/gms/ads/internal/util/G;

    .line 535
    .line 536
    invoke-virtual {v0}, Lm/d0;->drawableStateChanged()V

    .line 537
    .line 538
    .line 539
    return-void

    .line 540
    :pswitch_b
    iget-object v0, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 541
    .line 542
    check-cast v0, Lh/e;

    .line 543
    .line 544
    invoke-virtual {v0, v8}, Lh/f;->a(Z)V

    .line 545
    .line 546
    .line 547
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 548
    .line 549
    .line 550
    return-void

    .line 551
    :pswitch_c
    iget-object v0, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 552
    .line 553
    check-cast v0, Lg2/e;

    .line 554
    .line 555
    iget-object v2, v0, Lg2/e;->l:Ljava/lang/Object;

    .line 556
    .line 557
    check-cast v2, Landroid/content/Context;

    .line 558
    .line 559
    invoke-static {v2}, Lg2/e;->L(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 560
    .line 561
    .line 562
    move-result-object v2

    .line 563
    const-string v3, "app_set_id_last_used_time"

    .line 564
    .line 565
    const-wide/16 v4, -0x1

    .line 566
    .line 567
    invoke-interface {v2, v3, v4, v5}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 568
    .line 569
    .line 570
    move-result-wide v6

    .line 571
    cmp-long v2, v6, v4

    .line 572
    .line 573
    if-eqz v2, :cond_18

    .line 574
    .line 575
    const-wide v10, 0x7d8702800L

    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    add-long/2addr v6, v10

    .line 581
    goto :goto_c

    .line 582
    :cond_18
    move-wide v6, v4

    .line 583
    :goto_c
    cmp-long v2, v6, v4

    .line 584
    .line 585
    if-eqz v2, :cond_1a

    .line 586
    .line 587
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 588
    .line 589
    .line 590
    move-result-wide v4

    .line 591
    cmp-long v2, v4, v6

    .line 592
    .line 593
    if-lez v2, :cond_1a

    .line 594
    .line 595
    iget-object v0, v0, Lg2/e;->l:Ljava/lang/Object;

    .line 596
    .line 597
    check-cast v0, Landroid/content/Context;

    .line 598
    .line 599
    invoke-static {v0}, Lg2/e;->L(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 600
    .line 601
    .line 602
    move-result-object v2

    .line 603
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 604
    .line 605
    .line 606
    move-result-object v2

    .line 607
    const-string v4, "app_set_id"

    .line 608
    .line 609
    invoke-interface {v2, v4}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 610
    .line 611
    .line 612
    move-result-object v2

    .line 613
    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 614
    .line 615
    .line 616
    move-result v2

    .line 617
    if-nez v2, :cond_19

    .line 618
    .line 619
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 620
    .line 621
    .line 622
    move-result-object v2

    .line 623
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 624
    .line 625
    .line 626
    move-result-object v2

    .line 627
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 628
    .line 629
    .line 630
    move-result v4

    .line 631
    if-eqz v4, :cond_19

    .line 632
    .line 633
    const-string v4, "Failed to clear app set ID generated for App "

    .line 634
    .line 635
    invoke-virtual {v4, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 636
    .line 637
    .line 638
    :cond_19
    const-string v2, "app_set_id_storage"

    .line 639
    .line 640
    invoke-virtual {v0, v2, v9}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 641
    .line 642
    .line 643
    move-result-object v2

    .line 644
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 645
    .line 646
    .line 647
    move-result-object v2

    .line 648
    invoke-interface {v2, v3}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 649
    .line 650
    .line 651
    move-result-object v2

    .line 652
    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 653
    .line 654
    .line 655
    move-result v2

    .line 656
    if-nez v2, :cond_1a

    .line 657
    .line 658
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 659
    .line 660
    .line 661
    move-result-object v0

    .line 662
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 663
    .line 664
    .line 665
    move-result-object v0

    .line 666
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 667
    .line 668
    .line 669
    move-result v2

    .line 670
    if-eqz v2, :cond_1a

    .line 671
    .line 672
    const-string v2, "Failed to clear app set ID last used time for App "

    .line 673
    .line 674
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 675
    .line 676
    .line 677
    :cond_1a
    return-void

    .line 678
    :pswitch_d
    iget-object v0, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 679
    .line 680
    check-cast v0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;

    .line 681
    .line 682
    invoke-static {v0}, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->a(Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;)V

    .line 683
    .line 684
    .line 685
    return-void

    .line 686
    :cond_1b
    :pswitch_e
    iget-object v0, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 687
    .line 688
    check-cast v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;

    .line 689
    .line 690
    iget-boolean v0, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->f1:Z

    .line 691
    .line 692
    if-nez v0, :cond_29

    .line 693
    .line 694
    iget-object v0, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 695
    .line 696
    check-cast v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;

    .line 697
    .line 698
    iget-object v0, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->d1:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 699
    .line 700
    invoke-virtual {v0, v9}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 701
    .line 702
    .line 703
    iget-object v0, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 704
    .line 705
    check-cast v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;

    .line 706
    .line 707
    iget v3, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->e1:I

    .line 708
    .line 709
    iget-object v0, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 710
    .line 711
    check-cast v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;

    .line 712
    .line 713
    iget-object v4, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->Y0:Landroid/graphics/Bitmap;

    .line 714
    .line 715
    iget-object v0, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 716
    .line 717
    check-cast v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;

    .line 718
    .line 719
    iget v5, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->V0:I

    .line 720
    .line 721
    iget v6, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->W0:I

    .line 722
    .line 723
    if-ltz v3, :cond_28

    .line 724
    .line 725
    if-eqz v4, :cond_28

    .line 726
    .line 727
    if-lez v5, :cond_28

    .line 728
    .line 729
    if-gtz v6, :cond_1c

    .line 730
    .line 731
    goto/16 :goto_14

    .line 732
    .line 733
    :cond_1c
    iget v7, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->h1:I

    .line 734
    .line 735
    if-ne v3, v7, :cond_1d

    .line 736
    .line 737
    iget-object v7, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->i1:Landroid/graphics/Bitmap;

    .line 738
    .line 739
    if-eq v7, v4, :cond_27

    .line 740
    .line 741
    :cond_1d
    shr-int/lit8 v7, v3, 0x8

    .line 742
    .line 743
    and-int/lit16 v7, v7, 0xff

    .line 744
    .line 745
    and-int/lit16 v10, v3, 0xff

    .line 746
    .line 747
    iget-object v11, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->X0:Ljava/lang/Object;

    .line 748
    .line 749
    monitor-enter v11

    .line 750
    :try_start_0
    iget-boolean v12, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->f1:Z

    .line 751
    .line 752
    if-nez v12, :cond_26

    .line 753
    .line 754
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 755
    .line 756
    .line 757
    move-result v12

    .line 758
    if-eqz v12, :cond_1e

    .line 759
    .line 760
    goto/16 :goto_10

    .line 761
    .line 762
    :cond_1e
    if-gtz v10, :cond_1f

    .line 763
    .line 764
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getWidth()I

    .line 765
    .line 766
    .line 767
    move-result v12

    .line 768
    if-ne v12, v5, :cond_1f

    .line 769
    .line 770
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getHeight()I

    .line 771
    .line 772
    .line 773
    move-result v12

    .line 774
    if-ne v12, v6, :cond_1f

    .line 775
    .line 776
    monitor-exit v11

    .line 777
    move-object v0, v4

    .line 778
    goto/16 :goto_12

    .line 779
    .line 780
    :catchall_0
    move-exception v0

    .line 781
    goto/16 :goto_13

    .line 782
    .line 783
    :cond_1f
    int-to-float v5, v5

    .line 784
    int-to-float v7, v7

    .line 785
    div-float/2addr v5, v7

    .line 786
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 787
    .line 788
    .line 789
    move-result v5

    .line 790
    invoke-static {v8, v5}, Ljava/lang/Math;->max(II)I

    .line 791
    .line 792
    .line 793
    move-result v5

    .line 794
    const/16 v12, 0x800

    .line 795
    .line 796
    invoke-static {v12, v5}, Ljava/lang/Math;->min(II)I

    .line 797
    .line 798
    .line 799
    move-result v5

    .line 800
    int-to-float v6, v6

    .line 801
    div-float/2addr v6, v7

    .line 802
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 803
    .line 804
    .line 805
    move-result v6

    .line 806
    invoke-static {v8, v6}, Ljava/lang/Math;->max(II)I

    .line 807
    .line 808
    .line 809
    move-result v6

    .line 810
    invoke-static {v12, v6}, Ljava/lang/Math;->min(II)I

    .line 811
    .line 812
    .line 813
    move-result v6

    .line 814
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getWidth()I

    .line 815
    .line 816
    .line 817
    move-result v7

    .line 818
    if-ne v7, v5, :cond_20

    .line 819
    .line 820
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getHeight()I

    .line 821
    .line 822
    .line 823
    move-result v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 824
    if-ne v7, v6, :cond_20

    .line 825
    .line 826
    move-object v0, v4

    .line 827
    goto :goto_e

    .line 828
    :cond_20
    :try_start_1
    iget-object v7, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->j1:Landroid/graphics/Bitmap;

    .line 829
    .line 830
    if-eqz v7, :cond_21

    .line 831
    .line 832
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 833
    .line 834
    .line 835
    move-result v7

    .line 836
    if-nez v7, :cond_21

    .line 837
    .line 838
    iget-object v7, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->j1:Landroid/graphics/Bitmap;

    .line 839
    .line 840
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getWidth()I

    .line 841
    .line 842
    .line 843
    move-result v7

    .line 844
    if-ne v7, v5, :cond_21

    .line 845
    .line 846
    iget-object v7, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->j1:Landroid/graphics/Bitmap;

    .line 847
    .line 848
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getHeight()I

    .line 849
    .line 850
    .line 851
    move-result v7

    .line 852
    if-eq v7, v6, :cond_23

    .line 853
    .line 854
    goto :goto_d

    .line 855
    :catch_0
    move-exception v0

    .line 856
    goto :goto_f

    .line 857
    :cond_21
    :goto_d
    iget-object v7, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->j1:Landroid/graphics/Bitmap;

    .line 858
    .line 859
    if-eqz v7, :cond_22

    .line 860
    .line 861
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 862
    .line 863
    .line 864
    move-result v7

    .line 865
    if-nez v7, :cond_22

    .line 866
    .line 867
    iget-object v7, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->j1:Landroid/graphics/Bitmap;

    .line 868
    .line 869
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->recycle()V

    .line 870
    .line 871
    .line 872
    :cond_22
    sget-object v7, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 873
    .line 874
    invoke-static {v5, v6, v7}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 875
    .line 876
    .line 877
    move-result-object v7

    .line 878
    iput-object v7, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->j1:Landroid/graphics/Bitmap;

    .line 879
    .line 880
    iget-object v12, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->k1:Landroid/graphics/Canvas;

    .line 881
    .line 882
    invoke-virtual {v12, v7}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V
    :try_end_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 883
    .line 884
    .line 885
    :cond_23
    :try_start_2
    iget-object v7, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->m1:Landroid/graphics/Rect;

    .line 886
    .line 887
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getWidth()I

    .line 888
    .line 889
    .line 890
    move-result v12

    .line 891
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getHeight()I

    .line 892
    .line 893
    .line 894
    move-result v13

    .line 895
    invoke-virtual {v7, v9, v9, v12, v13}, Landroid/graphics/Rect;->set(IIII)V

    .line 896
    .line 897
    .line 898
    iget-object v7, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->n1:Landroid/graphics/Rect;

    .line 899
    .line 900
    invoke-virtual {v7, v9, v9, v5, v6}, Landroid/graphics/Rect;->set(IIII)V

    .line 901
    .line 902
    .line 903
    iget-object v5, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->k1:Landroid/graphics/Canvas;

    .line 904
    .line 905
    iget-object v6, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->m1:Landroid/graphics/Rect;

    .line 906
    .line 907
    iget-object v7, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->n1:Landroid/graphics/Rect;

    .line 908
    .line 909
    iget-object v12, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->l1:Landroid/graphics/Paint;

    .line 910
    .line 911
    invoke-virtual {v5, v4, v6, v7, v12}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 912
    .line 913
    .line 914
    iget-object v0, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->j1:Landroid/graphics/Bitmap;

    .line 915
    .line 916
    :goto_e
    if-gtz v10, :cond_24

    .line 917
    .line 918
    monitor-exit v11
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 919
    goto :goto_12

    .line 920
    :cond_24
    :try_start_3
    sget-object v5, Lcom/google/android/renderscript/Toolkit;->INSTANCE:Lcom/google/android/renderscript/Toolkit;

    .line 921
    .line 922
    const/16 v6, 0x19

    .line 923
    .line 924
    invoke-static {v10, v6}, Ljava/lang/Math;->min(II)I

    .line 925
    .line 926
    .line 927
    move-result v6

    .line 928
    invoke-virtual {v5, v0, v6}, Lcom/google/android/renderscript/Toolkit;->blur(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 929
    .line 930
    .line 931
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 932
    :try_start_4
    monitor-exit v11
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 933
    goto :goto_12

    .line 934
    :catchall_1
    :try_start_5
    sget-object v5, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 935
    .line 936
    invoke-virtual {v0, v5, v8}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    .line 937
    .line 938
    .line 939
    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 940
    if-nez v0, :cond_25

    .line 941
    .line 942
    :try_start_6
    monitor-exit v11
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 943
    goto :goto_11

    .line 944
    :cond_25
    :try_start_7
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 945
    .line 946
    .line 947
    move-result v5

    .line 948
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 949
    .line 950
    .line 951
    move-result v6

    .line 952
    int-to-float v7, v10

    .line 953
    invoke-static {v0, v5, v6, v7}, Lcom/bumptech/glide/d;->O(Landroid/graphics/Bitmap;IIF)Landroid/graphics/Bitmap;

    .line 954
    .line 955
    .line 956
    move-result-object v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 957
    :try_start_8
    monitor-exit v11

    .line 958
    goto :goto_12

    .line 959
    :catchall_2
    move-exception v0

    .line 960
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 961
    .line 962
    .line 963
    monitor-exit v11

    .line 964
    goto :goto_11

    .line 965
    :goto_f
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 966
    .line 967
    .line 968
    monitor-exit v11

    .line 969
    goto :goto_11

    .line 970
    :cond_26
    :goto_10
    monitor-exit v11
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 971
    :goto_11
    move-object v0, v2

    .line 972
    :goto_12
    iget-object v5, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 973
    .line 974
    check-cast v5, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;

    .line 975
    .line 976
    iput v3, v5, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->h1:I

    .line 977
    .line 978
    iput-object v4, v5, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->i1:Landroid/graphics/Bitmap;

    .line 979
    .line 980
    if-eqz v0, :cond_27

    .line 981
    .line 982
    iget-boolean v5, v5, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->f1:Z

    .line 983
    .line 984
    if-nez v5, :cond_27

    .line 985
    .line 986
    iget-object v5, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 987
    .line 988
    check-cast v5, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;

    .line 989
    .line 990
    iget-object v5, v5, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->c1:Landroid/os/Handler;

    .line 991
    .line 992
    new-instance v6, LD3/i;

    .line 993
    .line 994
    invoke-direct {v6, v1, v4, v3, v0}, LD3/i;-><init>(Lcom/google/android/gms/ads/internal/util/G;Landroid/graphics/Bitmap;ILandroid/graphics/Bitmap;)V

    .line 995
    .line 996
    .line 997
    invoke-virtual {v5, v6}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 998
    .line 999
    .line 1000
    :cond_27
    iget-object v0, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 1001
    .line 1002
    check-cast v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;

    .line 1003
    .line 1004
    iget v0, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->e1:I

    .line 1005
    .line 1006
    if-ne v0, v3, :cond_1b

    .line 1007
    .line 1008
    goto :goto_15

    .line 1009
    :goto_13
    :try_start_9
    monitor-exit v11
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 1010
    throw v0

    .line 1011
    :cond_28
    :goto_14
    iget v0, v0, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->e1:I

    .line 1012
    .line 1013
    if-ne v0, v3, :cond_1b

    .line 1014
    .line 1015
    :cond_29
    :goto_15
    return-void

    .line 1016
    :pswitch_f
    sget v0, Lcom/anagh/openliquid/activity/AnimationsActivity;->Y:I

    .line 1017
    .line 1018
    iget-object v0, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 1019
    .line 1020
    check-cast v0, Lcom/anagh/openliquid/activity/AnimationsActivity;

    .line 1021
    .line 1022
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1023
    .line 1024
    .line 1025
    const v2, 0x7f01002e

    .line 1026
    .line 1027
    .line 1028
    const v3, 0x7f01002d

    .line 1029
    .line 1030
    .line 1031
    const/high16 v4, 0x10000000

    .line 1032
    .line 1033
    :try_start_a
    new-instance v5, Landroid/content/Intent;

    .line 1034
    .line 1035
    const-string v6, "android.service.wallpaper.CHANGE_LIVE_WALLPAPER"

    .line 1036
    .line 1037
    invoke-direct {v5, v6}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 1038
    .line 1039
    .line 1040
    const-string v6, "android.service.wallpaper.extra.LIVE_WALLPAPER_COMPONENT"

    .line 1041
    .line 1042
    new-instance v7, Landroid/content/ComponentName;

    .line 1043
    .line 1044
    const-class v9, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperService;

    .line 1045
    .line 1046
    invoke-direct {v7, v0, v9}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 1047
    .line 1048
    .line 1049
    invoke-virtual {v5, v6, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 1050
    .line 1051
    .line 1052
    move-result-object v5

    .line 1053
    invoke-virtual {v5, v4}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 1054
    .line 1055
    .line 1056
    move-result-object v5

    .line 1057
    invoke-virtual {v0, v5}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 1058
    .line 1059
    .line 1060
    invoke-virtual {v0, v3, v2}, Landroid/app/Activity;->overridePendingTransition(II)V
    :try_end_a
    .catch Landroid/content/ActivityNotFoundException; {:try_start_a .. :try_end_a} :catch_1

    .line 1061
    .line 1062
    .line 1063
    goto :goto_16

    .line 1064
    :catch_1
    :try_start_b
    new-instance v5, Landroid/content/Intent;

    .line 1065
    .line 1066
    const-string v6, "android.service.wallpaper.LIVE_WALLPAPER_CHOOSER"

    .line 1067
    .line 1068
    invoke-direct {v5, v6}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 1069
    .line 1070
    .line 1071
    invoke-virtual {v5, v4}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 1072
    .line 1073
    .line 1074
    move-result-object v4

    .line 1075
    invoke-virtual {v0, v4}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 1076
    .line 1077
    .line 1078
    invoke-virtual {v0, v3, v2}, Landroid/app/Activity;->overridePendingTransition(II)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    .line 1079
    .line 1080
    .line 1081
    goto :goto_16

    .line 1082
    :catchall_3
    const v2, 0x7f120257

    .line 1083
    .line 1084
    .line 1085
    invoke-static {v0, v2, v8}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 1086
    .line 1087
    .line 1088
    move-result-object v0

    .line 1089
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 1090
    .line 1091
    .line 1092
    :goto_16
    return-void

    .line 1093
    :pswitch_10
    iget-object v0, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 1094
    .line 1095
    check-cast v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MusicWidget;

    .line 1096
    .line 1097
    iput-boolean v9, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MusicWidget;->r1:Z

    .line 1098
    .line 1099
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 1100
    .line 1101
    .line 1102
    move-result v2

    .line 1103
    if-eqz v2, :cond_2c

    .line 1104
    .line 1105
    invoke-virtual {v0}, Landroid/view/View;->getWindowVisibility()I

    .line 1106
    .line 1107
    .line 1108
    move-result v2

    .line 1109
    if-nez v2, :cond_2c

    .line 1110
    .line 1111
    invoke-virtual {v0}, Landroid/view/View;->isShown()Z

    .line 1112
    .line 1113
    .line 1114
    move-result v2

    .line 1115
    if-nez v2, :cond_2a

    .line 1116
    .line 1117
    goto :goto_17

    .line 1118
    :cond_2a
    iget-object v2, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MusicWidget;->s1:Lcom/anagh/openliquid/internal/leftpage/widgets/M;

    .line 1119
    .line 1120
    if-eqz v2, :cond_2c

    .line 1121
    .line 1122
    iget-boolean v7, v2, Lcom/anagh/openliquid/internal/leftpage/widgets/M;->f:Z

    .line 1123
    .line 1124
    if-eqz v7, :cond_2c

    .line 1125
    .line 1126
    iget-wide v9, v2, Lcom/anagh/openliquid/internal/leftpage/widgets/M;->h:J

    .line 1127
    .line 1128
    cmp-long v7, v9, v3

    .line 1129
    .line 1130
    if-gtz v7, :cond_2b

    .line 1131
    .line 1132
    goto :goto_17

    .line 1133
    :cond_2b
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/MusicWidget;->N0(Lcom/anagh/openliquid/internal/leftpage/widgets/M;)V

    .line 1134
    .line 1135
    .line 1136
    iget-object v2, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MusicWidget;->d1:Landroid/os/Handler;

    .line 1137
    .line 1138
    if-eqz v2, :cond_2c

    .line 1139
    .line 1140
    iput-boolean v8, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MusicWidget;->r1:Z

    .line 1141
    .line 1142
    invoke-virtual {v2, v1, v5, v6}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 1143
    .line 1144
    .line 1145
    :cond_2c
    :goto_17
    return-void

    .line 1146
    :pswitch_11
    iget-object v0, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 1147
    .line 1148
    check-cast v0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;

    .line 1149
    .line 1150
    invoke-static {v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->I0(Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;)V

    .line 1151
    .line 1152
    .line 1153
    return-void

    .line 1154
    :pswitch_12
    iget-object v0, v1, Lcom/google/android/gms/ads/internal/util/G;->l:Ljava/lang/Object;

    .line 1155
    .line 1156
    check-cast v0, Lcom/google/android/gms/ads/internal/util/H;

    .line 1157
    .line 1158
    invoke-virtual {v0}, Lcom/google/android/gms/ads/internal/util/H;->x()Lcom/google/android/gms/internal/ads/N5;

    .line 1159
    .line 1160
    .line 1161
    return-void

    .line 1162
    nop

    .line 1163
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    .line 1170
    .line 1171
    .line 1172
    .line 1173
    .line 1174
    .line 1175
    .line 1176
    .line 1177
    .line 1178
    .line 1179
    .line 1180
    .line 1181
    .line 1182
    .line 1183
    .line 1184
    .line 1185
    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    .line 1280
    .line 1281
    .line 1282
    .line 1283
    .line 1284
    .line 1285
    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    .line 1326
    .line 1327
    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    .line 1334
    .line 1335
    .line 1336
    .line 1337
    .line 1338
    .line 1339
    .line 1340
.end method
