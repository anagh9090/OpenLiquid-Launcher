.class public final Landroidx/appcompat/app/e;
.super Landroid/os/Handler;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Landroidx/appcompat/app/e;->a:I

    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroidx/media/MediaBrowserServiceCompat;)V
    .locals 2

    const/4 v0, 0x1

    iput v0, p0, Landroidx/appcompat/app/e;->a:I

    .line 4
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 5
    new-instance v0, Lf5/h;

    const/16 v1, 0x18

    invoke-direct {v0, v1, p1}, Lf5/h;-><init>(ILjava/lang/Object;)V

    iput-object v0, p0, Landroidx/appcompat/app/e;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/ads/HE;Landroid/os/Looper;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Landroidx/appcompat/app/e;->a:I

    .line 2
    iput-object p1, p0, Landroidx/appcompat/app/e;->b:Ljava/lang/Object;

    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    return-void
.end method

.method public constructor <init>(Lcom/anagh/openliquid/internal/testing/MemoryTracker;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, Landroidx/appcompat/app/e;->a:I

    .line 3
    iput-object p1, p0, Landroidx/appcompat/app/e;->b:Ljava/lang/Object;

    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    return-void
.end method

.method private final a(Landroid/os/Message;)V
    .locals 11

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/e;->b:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Lcom/google/android/gms/internal/ads/HE;

    .line 5
    .line 6
    iget v0, p1, Landroid/os/Message;->what:I

    .line 7
    .line 8
    if-eqz v0, :cond_3

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    if-eq v0, v2, :cond_2

    .line 12
    .line 13
    const/4 v2, 0x2

    .line 14
    const/4 v3, 0x0

    .line 15
    if-eq v0, v2, :cond_1

    .line 16
    .line 17
    const/4 v2, 0x3

    .line 18
    if-eq v0, v2, :cond_0

    .line 19
    .line 20
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/HE;->n:Ljava/util/concurrent/atomic/AtomicReference;

    .line 21
    .line 22
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    iget p1, p1, Landroid/os/Message;->what:I

    .line 25
    .line 26
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-direct {v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/ads/Ct;->r(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/RuntimeException;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p1, Landroid/os/Bundle;

    .line 40
    .line 41
    :try_start_0
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/HE;->k:Landroid/media/MediaCodec;

    .line 42
    .line 43
    invoke-virtual {v0, p1}, Landroid/media/MediaCodec;->setParameters(Landroid/os/Bundle;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catch_0
    move-exception v0

    .line 48
    move-object p1, v0

    .line 49
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/HE;->n:Ljava/util/concurrent/atomic/AtomicReference;

    .line 50
    .line 51
    invoke-static {v0, p1}, Lcom/google/android/gms/internal/ads/Ct;->r(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/RuntimeException;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    iget-object p1, v1, Lcom/google/android/gms/internal/ads/HE;->o:Lcom/google/android/gms/internal/ads/e0;

    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/e0;->c()Z

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 62
    .line 63
    move-object v3, p1

    .line 64
    check-cast v3, Lcom/google/android/gms/internal/ads/GE;

    .line 65
    .line 66
    iget v5, v3, Lcom/google/android/gms/internal/ads/GE;->a:I

    .line 67
    .line 68
    iget-object v7, v3, Lcom/google/android/gms/internal/ads/GE;->c:Landroid/media/MediaCodec$CryptoInfo;

    .line 69
    .line 70
    iget-wide v8, v3, Lcom/google/android/gms/internal/ads/GE;->d:J

    .line 71
    .line 72
    iget v10, v3, Lcom/google/android/gms/internal/ads/GE;->e:I

    .line 73
    .line 74
    :try_start_1
    sget-object p1, Lcom/google/android/gms/internal/ads/HE;->r:Ljava/lang/Object;

    .line 75
    .line 76
    monitor-enter p1
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    .line 77
    :try_start_2
    iget-object v4, v1, Lcom/google/android/gms/internal/ads/HE;->k:Landroid/media/MediaCodec;

    .line 78
    .line 79
    const/4 v6, 0x0

    .line 80
    invoke-virtual/range {v4 .. v10}, Landroid/media/MediaCodec;->queueSecureInputBuffer(IILandroid/media/MediaCodec$CryptoInfo;JI)V

    .line 81
    .line 82
    .line 83
    monitor-exit p1

    .line 84
    goto :goto_0

    .line 85
    :catchall_0
    move-exception v0

    .line 86
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 87
    :try_start_3
    throw v0
    :try_end_3
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_1

    .line 88
    :catch_1
    move-exception v0

    .line 89
    move-object p1, v0

    .line 90
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/HE;->n:Ljava/util/concurrent/atomic/AtomicReference;

    .line 91
    .line 92
    invoke-static {v0, p1}, Lcom/google/android/gms/internal/ads/Ct;->r(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/RuntimeException;)V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_3
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 97
    .line 98
    move-object v3, p1

    .line 99
    check-cast v3, Lcom/google/android/gms/internal/ads/GE;

    .line 100
    .line 101
    iget v5, v3, Lcom/google/android/gms/internal/ads/GE;->a:I

    .line 102
    .line 103
    iget v7, v3, Lcom/google/android/gms/internal/ads/GE;->b:I

    .line 104
    .line 105
    iget-wide v8, v3, Lcom/google/android/gms/internal/ads/GE;->d:J

    .line 106
    .line 107
    iget v10, v3, Lcom/google/android/gms/internal/ads/GE;->e:I

    .line 108
    .line 109
    :try_start_4
    iget-object v4, v1, Lcom/google/android/gms/internal/ads/HE;->k:Landroid/media/MediaCodec;

    .line 110
    .line 111
    const/4 v6, 0x0

    .line 112
    invoke-virtual/range {v4 .. v10}, Landroid/media/MediaCodec;->queueInputBuffer(IIIJI)V
    :try_end_4
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_2

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :catch_2
    move-exception v0

    .line 117
    move-object p1, v0

    .line 118
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/HE;->n:Ljava/util/concurrent/atomic/AtomicReference;

    .line 119
    .line 120
    invoke-static {v0, p1}, Lcom/google/android/gms/internal/ads/Ct;->r(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/RuntimeException;)V

    .line 121
    .line 122
    .line 123
    :goto_0
    if-eqz v3, :cond_4

    .line 124
    .line 125
    sget-object p1, Lcom/google/android/gms/internal/ads/HE;->q:Ljava/util/ArrayDeque;

    .line 126
    .line 127
    monitor-enter p1

    .line 128
    :try_start_5
    invoke-virtual {p1, v3}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    monitor-exit p1

    .line 132
    goto :goto_1

    .line 133
    :catchall_1
    move-exception v0

    .line 134
    monitor-exit p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 135
    throw v0

    .line 136
    :cond_4
    :goto_1
    return-void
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


# virtual methods
.method public b(Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 20
    .line 21
    .line 22
    return-void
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

.method public final handleMessage(Landroid/os/Message;)V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget v2, v1, Landroidx/appcompat/app/e;->a:I

    .line 6
    .line 7
    packed-switch v2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    iget v0, v0, Landroid/os/Message;->what:I

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    const/4 v3, 0x3

    .line 14
    if-eq v0, v2, :cond_9

    .line 15
    .line 16
    const/4 v4, 0x2

    .line 17
    if-eq v0, v4, :cond_8

    .line 18
    .line 19
    if-eq v0, v3, :cond_0

    .line 20
    .line 21
    goto/16 :goto_4

    .line 22
    .line 23
    :cond_0
    iget-object v0, v1, Landroidx/appcompat/app/e;->b:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, Lcom/anagh/openliquid/internal/testing/MemoryTracker;

    .line 26
    .line 27
    iget-object v4, v0, Lcom/anagh/openliquid/internal/testing/MemoryTracker;->n:Ljava/lang/Object;

    .line 28
    .line 29
    monitor-enter v4

    .line 30
    :try_start_0
    iget-object v5, v0, Lcom/anagh/openliquid/internal/testing/MemoryTracker;->p:Landroid/app/ActivityManager;

    .line 31
    .line 32
    iget-object v6, v0, Lcom/anagh/openliquid/internal/testing/MemoryTracker;->m:[I

    .line 33
    .line 34
    invoke-virtual {v5, v6}, Landroid/app/ActivityManager;->getProcessMemoryInfo([I)[Landroid/os/Debug$MemoryInfo;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    const/4 v6, 0x0

    .line 39
    :goto_0
    array-length v7, v5

    .line 40
    if-ge v6, v7, :cond_1

    .line 41
    .line 42
    aget-object v7, v5, v6

    .line 43
    .line 44
    iget-object v8, v0, Lcom/anagh/openliquid/internal/testing/MemoryTracker;->l:Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 47
    .line 48
    .line 49
    move-result v8

    .line 50
    if-le v6, v8, :cond_2

    .line 51
    .line 52
    invoke-static {v7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    :cond_1
    const/16 p1, 0x1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :catchall_0
    move-exception v0

    .line 59
    goto/16 :goto_3

    .line 60
    .line 61
    :cond_2
    iget-object v8, v0, Lcom/anagh/openliquid/internal/testing/MemoryTracker;->l:Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v8

    .line 67
    check-cast v8, Ljava/lang/Long;

    .line 68
    .line 69
    invoke-virtual {v8}, Ljava/lang/Long;->intValue()I

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    int-to-long v8, v8

    .line 74
    iget-object v10, v0, Lcom/anagh/openliquid/internal/testing/MemoryTracker;->k:Landroid/util/LongSparseArray;

    .line 75
    .line 76
    invoke-virtual {v10, v8, v9}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v10

    .line 80
    check-cast v10, Lv3/c;

    .line 81
    .line 82
    iget v11, v10, Lv3/c;->g:I

    .line 83
    .line 84
    add-int/2addr v11, v2

    .line 85
    iget-object v12, v10, Lv3/c;->d:[J

    .line 86
    .line 87
    array-length v13, v12

    .line 88
    rem-int/2addr v11, v13

    .line 89
    iput v11, v10, Lv3/c;->g:I

    .line 90
    .line 91
    invoke-virtual {v7}, Landroid/os/Debug$MemoryInfo;->getTotalPss()I

    .line 92
    .line 93
    .line 94
    move-result v13

    .line 95
    int-to-long v13, v13

    .line 96
    iput-wide v13, v10, Lv3/c;->b:J

    .line 97
    .line 98
    aput-wide v13, v12, v11

    .line 99
    .line 100
    iget-object v11, v10, Lv3/c;->e:[J

    .line 101
    .line 102
    iget v12, v10, Lv3/c;->g:I

    .line 103
    .line 104
    invoke-virtual {v7}, Landroid/os/Debug$MemoryInfo;->getTotalPrivateDirty()I

    .line 105
    .line 106
    .line 107
    move-result v7

    .line 108
    int-to-long v13, v7

    .line 109
    iput-wide v13, v10, Lv3/c;->c:J

    .line 110
    .line 111
    aput-wide v13, v11, v12

    .line 112
    .line 113
    iget-wide v11, v10, Lv3/c;->b:J

    .line 114
    .line 115
    const/16 p1, 0x1

    .line 116
    .line 117
    iget-wide v2, v10, Lv3/c;->f:J

    .line 118
    .line 119
    cmp-long v15, v11, v2

    .line 120
    .line 121
    if-lez v15, :cond_3

    .line 122
    .line 123
    iput-wide v11, v10, Lv3/c;->f:J

    .line 124
    .line 125
    :cond_3
    iget-wide v2, v10, Lv3/c;->f:J

    .line 126
    .line 127
    cmp-long v15, v13, v2

    .line 128
    .line 129
    if-lez v15, :cond_4

    .line 130
    .line 131
    iput-wide v13, v10, Lv3/c;->f:J

    .line 132
    .line 133
    :cond_4
    const-wide/16 v2, 0x0

    .line 134
    .line 135
    cmp-long v10, v11, v2

    .line 136
    .line 137
    if-nez v10, :cond_5

    .line 138
    .line 139
    iget-object v2, v0, Lcom/anagh/openliquid/internal/testing/MemoryTracker;->k:Landroid/util/LongSparseArray;

    .line 140
    .line 141
    invoke-virtual {v2, v8, v9}, Landroid/util/LongSparseArray;->remove(J)V

    .line 142
    .line 143
    .line 144
    :cond_5
    add-int/lit8 v6, v6, 0x1

    .line 145
    .line 146
    const/4 v2, 0x1

    .line 147
    const/4 v3, 0x3

    .line 148
    goto :goto_0

    .line 149
    :goto_1
    iget-object v2, v0, Lcom/anagh/openliquid/internal/testing/MemoryTracker;->l:Ljava/util/ArrayList;

    .line 150
    .line 151
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    add-int/lit8 v2, v2, -0x1

    .line 156
    .line 157
    :goto_2
    if-ltz v2, :cond_7

    .line 158
    .line 159
    iget-object v3, v0, Lcom/anagh/openliquid/internal/testing/MemoryTracker;->l:Ljava/util/ArrayList;

    .line 160
    .line 161
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    check-cast v3, Ljava/lang/Long;

    .line 166
    .line 167
    invoke-virtual {v3}, Ljava/lang/Long;->intValue()I

    .line 168
    .line 169
    .line 170
    move-result v3

    .line 171
    int-to-long v5, v3

    .line 172
    iget-object v3, v0, Lcom/anagh/openliquid/internal/testing/MemoryTracker;->k:Landroid/util/LongSparseArray;

    .line 173
    .line 174
    invoke-virtual {v3, v5, v6}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    if-nez v3, :cond_6

    .line 179
    .line 180
    iget-object v3, v0, Lcom/anagh/openliquid/internal/testing/MemoryTracker;->l:Ljava/util/ArrayList;

    .line 181
    .line 182
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/testing/MemoryTracker;->b()V

    .line 186
    .line 187
    .line 188
    :cond_6
    add-int/lit8 v2, v2, -0x1

    .line 189
    .line 190
    goto :goto_2

    .line 191
    :cond_7
    monitor-exit v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 192
    iget-object v0, v1, Landroidx/appcompat/app/e;->b:Ljava/lang/Object;

    .line 193
    .line 194
    check-cast v0, Lcom/anagh/openliquid/internal/testing/MemoryTracker;

    .line 195
    .line 196
    iget-object v0, v0, Lcom/anagh/openliquid/internal/testing/MemoryTracker;->o:Landroidx/appcompat/app/e;

    .line 197
    .line 198
    const/4 v7, 0x3

    .line 199
    invoke-virtual {v0, v7}, Landroid/os/Handler;->removeMessages(I)V

    .line 200
    .line 201
    .line 202
    iget-object v0, v1, Landroidx/appcompat/app/e;->b:Ljava/lang/Object;

    .line 203
    .line 204
    check-cast v0, Lcom/anagh/openliquid/internal/testing/MemoryTracker;

    .line 205
    .line 206
    iget-object v0, v0, Lcom/anagh/openliquid/internal/testing/MemoryTracker;->o:Landroidx/appcompat/app/e;

    .line 207
    .line 208
    const-wide/16 v2, 0x1388

    .line 209
    .line 210
    invoke-virtual {v0, v7, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 211
    .line 212
    .line 213
    goto :goto_4

    .line 214
    :goto_3
    :try_start_1
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 215
    throw v0

    .line 216
    :cond_8
    iget-object v0, v1, Landroidx/appcompat/app/e;->b:Ljava/lang/Object;

    .line 217
    .line 218
    check-cast v0, Lcom/anagh/openliquid/internal/testing/MemoryTracker;

    .line 219
    .line 220
    iget-object v0, v0, Lcom/anagh/openliquid/internal/testing/MemoryTracker;->o:Landroidx/appcompat/app/e;

    .line 221
    .line 222
    const/4 v7, 0x3

    .line 223
    invoke-virtual {v0, v7}, Landroid/os/Handler;->removeMessages(I)V

    .line 224
    .line 225
    .line 226
    goto :goto_4

    .line 227
    :cond_9
    const/4 v7, 0x3

    .line 228
    iget-object v0, v1, Landroidx/appcompat/app/e;->b:Ljava/lang/Object;

    .line 229
    .line 230
    check-cast v0, Lcom/anagh/openliquid/internal/testing/MemoryTracker;

    .line 231
    .line 232
    iget-object v0, v0, Lcom/anagh/openliquid/internal/testing/MemoryTracker;->o:Landroidx/appcompat/app/e;

    .line 233
    .line 234
    invoke-virtual {v0, v7}, Landroid/os/Handler;->removeMessages(I)V

    .line 235
    .line 236
    .line 237
    iget-object v0, v1, Landroidx/appcompat/app/e;->b:Ljava/lang/Object;

    .line 238
    .line 239
    check-cast v0, Lcom/anagh/openliquid/internal/testing/MemoryTracker;

    .line 240
    .line 241
    iget-object v0, v0, Lcom/anagh/openliquid/internal/testing/MemoryTracker;->o:Landroidx/appcompat/app/e;

    .line 242
    .line 243
    invoke-virtual {v0, v7}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 244
    .line 245
    .line 246
    :goto_4
    return-void

    .line 247
    :pswitch_0
    invoke-direct/range {p0 .. p1}, Landroidx/appcompat/app/e;->a(Landroid/os/Message;)V

    .line 248
    .line 249
    .line 250
    return-void

    .line 251
    :pswitch_1
    invoke-virtual {v0}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 252
    .line 253
    .line 254
    move-result-object v2

    .line 255
    iget v3, v0, Landroid/os/Message;->what:I

    .line 256
    .line 257
    const-string v4, "data_callback_token"

    .line 258
    .line 259
    const-string v5, "data_calling_uid"

    .line 260
    .line 261
    const-string v6, "data_calling_pid"

    .line 262
    .line 263
    const-string v7, "data_package_name"

    .line 264
    .line 265
    const-string v8, "data_root_hints"

    .line 266
    .line 267
    const-string v9, "data_media_item_id"

    .line 268
    .line 269
    const-string v10, "data_result_receiver"

    .line 270
    .line 271
    iget-object v11, v1, Landroidx/appcompat/app/e;->b:Ljava/lang/Object;

    .line 272
    .line 273
    move-object v13, v11

    .line 274
    check-cast v13, Lf5/h;

    .line 275
    .line 276
    packed-switch v3, :pswitch_data_1

    .line 277
    .line 278
    .line 279
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    goto/16 :goto_6

    .line 283
    .line 284
    :pswitch_2
    const-string v3, "data_custom_action_extras"

    .line 285
    .line 286
    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 287
    .line 288
    .line 289
    move-result-object v16

    .line 290
    invoke-static/range {v16 .. v16}, Landroid/support/v4/media/session/i;->k(Landroid/os/Bundle;)V

    .line 291
    .line 292
    .line 293
    const-string v3, "data_custom_action"

    .line 294
    .line 295
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v15

    .line 299
    invoke-virtual {v2, v10}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 300
    .line 301
    .line 302
    move-result-object v2

    .line 303
    move-object/from16 v17, v2

    .line 304
    .line 305
    check-cast v17, Lc/d;

    .line 306
    .line 307
    new-instance v14, LI0/j;

    .line 308
    .line 309
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 310
    .line 311
    const/16 v2, 0x18

    .line 312
    .line 313
    invoke-direct {v14, v2, v0}, LI0/j;-><init>(ILjava/lang/Object;)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 317
    .line 318
    .line 319
    invoke-static {v15}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 320
    .line 321
    .line 322
    move-result v0

    .line 323
    if-nez v0, :cond_d

    .line 324
    .line 325
    if-nez v17, :cond_a

    .line 326
    .line 327
    goto/16 :goto_6

    .line 328
    .line 329
    :cond_a
    iget-object v0, v13, Lf5/h;->l:Ljava/lang/Object;

    .line 330
    .line 331
    check-cast v0, Landroidx/media/MediaBrowserServiceCompat;

    .line 332
    .line 333
    new-instance v12, Landroidx/media/h;

    .line 334
    .line 335
    invoke-direct/range {v12 .. v17}, Landroidx/media/h;-><init>(Lf5/h;LI0/j;Ljava/lang/String;Landroid/os/Bundle;Lc/d;)V

    .line 336
    .line 337
    .line 338
    iget-object v0, v0, Landroidx/media/MediaBrowserServiceCompat;->m:Landroidx/appcompat/app/e;

    .line 339
    .line 340
    invoke-virtual {v0, v12}, Landroidx/appcompat/app/e;->b(Ljava/lang/Runnable;)V

    .line 341
    .line 342
    .line 343
    goto/16 :goto_6

    .line 344
    .line 345
    :pswitch_3
    const-string v3, "data_search_extras"

    .line 346
    .line 347
    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 348
    .line 349
    .line 350
    move-result-object v16

    .line 351
    invoke-static/range {v16 .. v16}, Landroid/support/v4/media/session/i;->k(Landroid/os/Bundle;)V

    .line 352
    .line 353
    .line 354
    const-string v3, "data_search_query"

    .line 355
    .line 356
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v15

    .line 360
    invoke-virtual {v2, v10}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 361
    .line 362
    .line 363
    move-result-object v2

    .line 364
    move-object/from16 v17, v2

    .line 365
    .line 366
    check-cast v17, Lc/d;

    .line 367
    .line 368
    new-instance v14, LI0/j;

    .line 369
    .line 370
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 371
    .line 372
    const/16 v2, 0x18

    .line 373
    .line 374
    invoke-direct {v14, v2, v0}, LI0/j;-><init>(ILjava/lang/Object;)V

    .line 375
    .line 376
    .line 377
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 378
    .line 379
    .line 380
    invoke-static {v15}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 381
    .line 382
    .line 383
    move-result v0

    .line 384
    if-nez v0, :cond_d

    .line 385
    .line 386
    if-nez v17, :cond_b

    .line 387
    .line 388
    goto/16 :goto_6

    .line 389
    .line 390
    :cond_b
    iget-object v0, v13, Lf5/h;->l:Ljava/lang/Object;

    .line 391
    .line 392
    check-cast v0, Landroidx/media/MediaBrowserServiceCompat;

    .line 393
    .line 394
    new-instance v12, Landroidx/media/i;

    .line 395
    .line 396
    invoke-direct/range {v12 .. v17}, Landroidx/media/i;-><init>(Lf5/h;LI0/j;Ljava/lang/String;Landroid/os/Bundle;Lc/d;)V

    .line 397
    .line 398
    .line 399
    iget-object v0, v0, Landroidx/media/MediaBrowserServiceCompat;->m:Landroidx/appcompat/app/e;

    .line 400
    .line 401
    invoke-virtual {v0, v12}, Landroidx/appcompat/app/e;->b(Ljava/lang/Runnable;)V

    .line 402
    .line 403
    .line 404
    goto/16 :goto_6

    .line 405
    .line 406
    :pswitch_4
    new-instance v2, LI0/j;

    .line 407
    .line 408
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 409
    .line 410
    const/16 v3, 0x18

    .line 411
    .line 412
    invoke-direct {v2, v3, v0}, LI0/j;-><init>(ILjava/lang/Object;)V

    .line 413
    .line 414
    .line 415
    iget-object v0, v13, Lf5/h;->l:Ljava/lang/Object;

    .line 416
    .line 417
    check-cast v0, Landroidx/media/MediaBrowserServiceCompat;

    .line 418
    .line 419
    new-instance v3, Landroidx/media/g;

    .line 420
    .line 421
    const/4 v4, 0x1

    .line 422
    invoke-direct {v3, v13, v2, v4}, Landroidx/media/g;-><init>(Lf5/h;LI0/j;I)V

    .line 423
    .line 424
    .line 425
    iget-object v0, v0, Landroidx/media/MediaBrowserServiceCompat;->m:Landroidx/appcompat/app/e;

    .line 426
    .line 427
    invoke-virtual {v0, v3}, Landroidx/appcompat/app/e;->b(Ljava/lang/Runnable;)V

    .line 428
    .line 429
    .line 430
    goto/16 :goto_6

    .line 431
    .line 432
    :pswitch_5
    invoke-virtual {v2, v8}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 433
    .line 434
    .line 435
    move-result-object v18

    .line 436
    invoke-static/range {v18 .. v18}, Landroid/support/v4/media/session/i;->k(Landroid/os/Bundle;)V

    .line 437
    .line 438
    .line 439
    new-instance v14, LI0/j;

    .line 440
    .line 441
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 442
    .line 443
    const/16 v3, 0x18

    .line 444
    .line 445
    invoke-direct {v14, v3, v0}, LI0/j;-><init>(ILjava/lang/Object;)V

    .line 446
    .line 447
    .line 448
    invoke-virtual {v2, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 449
    .line 450
    .line 451
    move-result-object v15

    .line 452
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 453
    .line 454
    .line 455
    move-result v16

    .line 456
    invoke-virtual {v2, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 457
    .line 458
    .line 459
    move-result v17

    .line 460
    iget-object v0, v13, Lf5/h;->l:Ljava/lang/Object;

    .line 461
    .line 462
    check-cast v0, Landroidx/media/MediaBrowserServiceCompat;

    .line 463
    .line 464
    new-instance v12, Landroidx/media/f;

    .line 465
    .line 466
    const/16 v19, 0x1

    .line 467
    .line 468
    invoke-direct/range {v12 .. v19}, Landroidx/media/f;-><init>(Lf5/h;LI0/j;Ljava/lang/String;IILandroid/os/Bundle;I)V

    .line 469
    .line 470
    .line 471
    iget-object v0, v0, Landroidx/media/MediaBrowserServiceCompat;->m:Landroidx/appcompat/app/e;

    .line 472
    .line 473
    invoke-virtual {v0, v12}, Landroidx/appcompat/app/e;->b(Ljava/lang/Runnable;)V

    .line 474
    .line 475
    .line 476
    goto/16 :goto_6

    .line 477
    .line 478
    :pswitch_6
    invoke-virtual {v2, v9}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object v3

    .line 482
    invoke-virtual {v2, v10}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 483
    .line 484
    .line 485
    move-result-object v2

    .line 486
    check-cast v2, Lc/d;

    .line 487
    .line 488
    new-instance v4, LI0/j;

    .line 489
    .line 490
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 491
    .line 492
    const/16 v5, 0x18

    .line 493
    .line 494
    invoke-direct {v4, v5, v0}, LI0/j;-><init>(ILjava/lang/Object;)V

    .line 495
    .line 496
    .line 497
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 498
    .line 499
    .line 500
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 501
    .line 502
    .line 503
    move-result v0

    .line 504
    if-nez v0, :cond_d

    .line 505
    .line 506
    if-nez v2, :cond_c

    .line 507
    .line 508
    goto/16 :goto_6

    .line 509
    .line 510
    :cond_c
    iget-object v0, v13, Lf5/h;->l:Ljava/lang/Object;

    .line 511
    .line 512
    check-cast v0, Landroidx/media/MediaBrowserServiceCompat;

    .line 513
    .line 514
    new-instance v5, Landroidx/media/i;

    .line 515
    .line 516
    invoke-direct {v5, v13, v4, v3, v2}, Landroidx/media/i;-><init>(Lf5/h;LI0/j;Ljava/lang/String;Lc/d;)V

    .line 517
    .line 518
    .line 519
    iget-object v0, v0, Landroidx/media/MediaBrowserServiceCompat;->m:Landroidx/appcompat/app/e;

    .line 520
    .line 521
    invoke-virtual {v0, v5}, Landroidx/appcompat/app/e;->b(Ljava/lang/Runnable;)V

    .line 522
    .line 523
    .line 524
    goto/16 :goto_6

    .line 525
    .line 526
    :pswitch_7
    invoke-virtual {v2, v9}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 527
    .line 528
    .line 529
    move-result-object v3

    .line 530
    invoke-virtual {v2, v4}, Landroid/os/Bundle;->getBinder(Ljava/lang/String;)Landroid/os/IBinder;

    .line 531
    .line 532
    .line 533
    move-result-object v2

    .line 534
    new-instance v4, LI0/j;

    .line 535
    .line 536
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 537
    .line 538
    const/16 v5, 0x18

    .line 539
    .line 540
    invoke-direct {v4, v5, v0}, LI0/j;-><init>(ILjava/lang/Object;)V

    .line 541
    .line 542
    .line 543
    iget-object v0, v13, Lf5/h;->l:Ljava/lang/Object;

    .line 544
    .line 545
    check-cast v0, Landroidx/media/MediaBrowserServiceCompat;

    .line 546
    .line 547
    new-instance v5, Landroidx/media/h;

    .line 548
    .line 549
    invoke-direct {v5, v13, v4, v3, v2}, Landroidx/media/h;-><init>(Lf5/h;LI0/j;Ljava/lang/String;Landroid/os/IBinder;)V

    .line 550
    .line 551
    .line 552
    iget-object v0, v0, Landroidx/media/MediaBrowserServiceCompat;->m:Landroidx/appcompat/app/e;

    .line 553
    .line 554
    invoke-virtual {v0, v5}, Landroidx/appcompat/app/e;->b(Ljava/lang/Runnable;)V

    .line 555
    .line 556
    .line 557
    goto/16 :goto_6

    .line 558
    .line 559
    :pswitch_8
    const-string v3, "data_options"

    .line 560
    .line 561
    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 562
    .line 563
    .line 564
    move-result-object v17

    .line 565
    invoke-static/range {v17 .. v17}, Landroid/support/v4/media/session/i;->k(Landroid/os/Bundle;)V

    .line 566
    .line 567
    .line 568
    invoke-virtual {v2, v9}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 569
    .line 570
    .line 571
    move-result-object v15

    .line 572
    invoke-virtual {v2, v4}, Landroid/os/Bundle;->getBinder(Ljava/lang/String;)Landroid/os/IBinder;

    .line 573
    .line 574
    .line 575
    move-result-object v16

    .line 576
    new-instance v14, LI0/j;

    .line 577
    .line 578
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 579
    .line 580
    const/16 v2, 0x18

    .line 581
    .line 582
    invoke-direct {v14, v2, v0}, LI0/j;-><init>(ILjava/lang/Object;)V

    .line 583
    .line 584
    .line 585
    iget-object v0, v13, Lf5/h;->l:Ljava/lang/Object;

    .line 586
    .line 587
    check-cast v0, Landroidx/media/MediaBrowserServiceCompat;

    .line 588
    .line 589
    new-instance v12, LR0/o;

    .line 590
    .line 591
    const/16 v18, 0x1

    .line 592
    .line 593
    invoke-direct/range {v12 .. v18}, LR0/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 594
    .line 595
    .line 596
    iget-object v0, v0, Landroidx/media/MediaBrowserServiceCompat;->m:Landroidx/appcompat/app/e;

    .line 597
    .line 598
    invoke-virtual {v0, v12}, Landroidx/appcompat/app/e;->b(Ljava/lang/Runnable;)V

    .line 599
    .line 600
    .line 601
    goto :goto_6

    .line 602
    :pswitch_9
    new-instance v2, LI0/j;

    .line 603
    .line 604
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 605
    .line 606
    const/16 v3, 0x18

    .line 607
    .line 608
    invoke-direct {v2, v3, v0}, LI0/j;-><init>(ILjava/lang/Object;)V

    .line 609
    .line 610
    .line 611
    iget-object v0, v13, Lf5/h;->l:Ljava/lang/Object;

    .line 612
    .line 613
    check-cast v0, Landroidx/media/MediaBrowserServiceCompat;

    .line 614
    .line 615
    new-instance v3, Landroidx/media/g;

    .line 616
    .line 617
    const/4 v4, 0x0

    .line 618
    invoke-direct {v3, v13, v2, v4}, Landroidx/media/g;-><init>(Lf5/h;LI0/j;I)V

    .line 619
    .line 620
    .line 621
    iget-object v0, v0, Landroidx/media/MediaBrowserServiceCompat;->m:Landroidx/appcompat/app/e;

    .line 622
    .line 623
    invoke-virtual {v0, v3}, Landroidx/appcompat/app/e;->b(Ljava/lang/Runnable;)V

    .line 624
    .line 625
    .line 626
    goto :goto_6

    .line 627
    :pswitch_a
    invoke-virtual {v2, v8}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 628
    .line 629
    .line 630
    move-result-object v18

    .line 631
    invoke-static/range {v18 .. v18}, Landroid/support/v4/media/session/i;->k(Landroid/os/Bundle;)V

    .line 632
    .line 633
    .line 634
    invoke-virtual {v2, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 635
    .line 636
    .line 637
    move-result-object v15

    .line 638
    invoke-virtual {v2, v6}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 639
    .line 640
    .line 641
    move-result v16

    .line 642
    invoke-virtual {v2, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 643
    .line 644
    .line 645
    move-result v2

    .line 646
    new-instance v14, LI0/j;

    .line 647
    .line 648
    iget-object v0, v0, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 649
    .line 650
    const/16 v3, 0x18

    .line 651
    .line 652
    invoke-direct {v14, v3, v0}, LI0/j;-><init>(ILjava/lang/Object;)V

    .line 653
    .line 654
    .line 655
    iget-object v0, v13, Lf5/h;->l:Ljava/lang/Object;

    .line 656
    .line 657
    check-cast v0, Landroidx/media/MediaBrowserServiceCompat;

    .line 658
    .line 659
    if-eqz v15, :cond_f

    .line 660
    .line 661
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 662
    .line 663
    .line 664
    move-result-object v3

    .line 665
    invoke-virtual {v3, v2}, Landroid/content/pm/PackageManager;->getPackagesForUid(I)[Ljava/lang/String;

    .line 666
    .line 667
    .line 668
    move-result-object v3

    .line 669
    array-length v4, v3

    .line 670
    const/4 v5, 0x0

    .line 671
    :goto_5
    if-ge v5, v4, :cond_f

    .line 672
    .line 673
    aget-object v6, v3, v5

    .line 674
    .line 675
    invoke-virtual {v6, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 676
    .line 677
    .line 678
    move-result v6

    .line 679
    if-eqz v6, :cond_e

    .line 680
    .line 681
    new-instance v12, Landroidx/media/f;

    .line 682
    .line 683
    const/16 v19, 0x0

    .line 684
    .line 685
    move/from16 v17, v2

    .line 686
    .line 687
    invoke-direct/range {v12 .. v19}, Landroidx/media/f;-><init>(Lf5/h;LI0/j;Ljava/lang/String;IILandroid/os/Bundle;I)V

    .line 688
    .line 689
    .line 690
    iget-object v0, v0, Landroidx/media/MediaBrowserServiceCompat;->m:Landroidx/appcompat/app/e;

    .line 691
    .line 692
    invoke-virtual {v0, v12}, Landroidx/appcompat/app/e;->b(Ljava/lang/Runnable;)V

    .line 693
    .line 694
    .line 695
    :cond_d
    :goto_6
    return-void

    .line 696
    :cond_e
    add-int/lit8 v5, v5, 0x1

    .line 697
    .line 698
    goto :goto_5

    .line 699
    :cond_f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 700
    .line 701
    new-instance v3, Ljava/lang/StringBuilder;

    .line 702
    .line 703
    const-string v4, "Package/uid mismatch: uid="

    .line 704
    .line 705
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 706
    .line 707
    .line 708
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 709
    .line 710
    .line 711
    const-string v2, " package="

    .line 712
    .line 713
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 714
    .line 715
    .line 716
    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 717
    .line 718
    .line 719
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 720
    .line 721
    .line 722
    move-result-object v2

    .line 723
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 724
    .line 725
    .line 726
    throw v0

    .line 727
    :pswitch_b
    iget v2, v0, Landroid/os/Message;->what:I

    .line 728
    .line 729
    const/4 v3, -0x3

    .line 730
    if-eq v2, v3, :cond_11

    .line 731
    .line 732
    const/4 v3, -0x2

    .line 733
    if-eq v2, v3, :cond_11

    .line 734
    .line 735
    const/4 v3, -0x1

    .line 736
    if-eq v2, v3, :cond_11

    .line 737
    .line 738
    const/4 v3, 0x1

    .line 739
    if-eq v2, v3, :cond_10

    .line 740
    .line 741
    goto :goto_7

    .line 742
    :cond_10
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 743
    .line 744
    check-cast v0, Landroid/content/DialogInterface;

    .line 745
    .line 746
    invoke-interface {v0}, Landroid/content/DialogInterface;->dismiss()V

    .line 747
    .line 748
    .line 749
    goto :goto_7

    .line 750
    :cond_11
    iget-object v2, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 751
    .line 752
    check-cast v2, Landroid/content/DialogInterface$OnClickListener;

    .line 753
    .line 754
    iget-object v3, v1, Landroidx/appcompat/app/e;->b:Ljava/lang/Object;

    .line 755
    .line 756
    check-cast v3, Ljava/lang/ref/WeakReference;

    .line 757
    .line 758
    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 759
    .line 760
    .line 761
    move-result-object v3

    .line 762
    check-cast v3, Landroid/content/DialogInterface;

    .line 763
    .line 764
    iget v0, v0, Landroid/os/Message;->what:I

    .line 765
    .line 766
    invoke-interface {v2, v3, v0}, Landroid/content/DialogInterface$OnClickListener;->onClick(Landroid/content/DialogInterface;I)V

    .line 767
    .line 768
    .line 769
    :goto_7
    return-void

    .line 770
    nop

    .line 771
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
    .end packed-switch
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
.end method

.method public sendMessageAtTime(Landroid/os/Message;J)Z
    .locals 3

    .line 1
    iget v0, p0, Landroidx/appcompat/app/e;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Landroid/os/Handler;->sendMessageAtTime(Landroid/os/Message;J)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :pswitch_0
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-class v1, Landroid/support/v4/media/e;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 22
    .line 23
    .line 24
    const-string v1, "data_calling_uid"

    .line 25
    .line 26
    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 31
    .line 32
    .line 33
    const-string v1, "data_calling_pid"

    .line 34
    .line 35
    invoke-static {}, Landroid/os/Binder;->getCallingPid()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 40
    .line 41
    .line 42
    invoke-super {p0, p1, p2, p3}, Landroid/os/Handler;->sendMessageAtTime(Landroid/os/Message;J)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    return p1

    .line 47
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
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
