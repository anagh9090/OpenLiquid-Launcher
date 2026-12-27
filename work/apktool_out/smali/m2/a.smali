.class public final Lm2/a;
.super LU1/f;
.source "SourceFile"


# virtual methods
.method public c(Ld1/b;)Lr2/l;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    new-instance v5, Lcom/google/android/gms/location/LocationRequest;

    .line 8
    .line 9
    invoke-direct {v5}, Lcom/google/android/gms/location/LocationRequest;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-boolean v3, v5, Lcom/google/android/gms/location/LocationRequest;->s:Z

    .line 13
    .line 14
    const/16 v4, 0x66

    .line 15
    .line 16
    invoke-virtual {v5, v4}, Lcom/google/android/gms/location/LocationRequest;->b(I)V

    .line 17
    .line 18
    .line 19
    const-wide/16 v6, 0x0

    .line 20
    .line 21
    invoke-static {v6, v7}, Lcom/google/android/gms/location/LocationRequest;->c(J)V

    .line 22
    .line 23
    .line 24
    iput-wide v6, v5, Lcom/google/android/gms/location/LocationRequest;->l:J

    .line 25
    .line 26
    iget-boolean v4, v5, Lcom/google/android/gms/location/LocationRequest;->n:Z

    .line 27
    .line 28
    if-nez v4, :cond_0

    .line 29
    .line 30
    long-to-double v8, v6

    .line 31
    const-wide/high16 v10, 0x4018000000000000L    # 6.0

    .line 32
    .line 33
    div-double/2addr v8, v10

    .line 34
    double-to-long v8, v8

    .line 35
    iput-wide v8, v5, Lcom/google/android/gms/location/LocationRequest;->m:J

    .line 36
    .line 37
    :cond_0
    invoke-static {v6, v7}, Lcom/google/android/gms/location/LocationRequest;->c(J)V

    .line 38
    .line 39
    .line 40
    iput-boolean v3, v5, Lcom/google/android/gms/location/LocationRequest;->n:Z

    .line 41
    .line 42
    iput-wide v6, v5, Lcom/google/android/gms/location/LocationRequest;->m:J

    .line 43
    .line 44
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 45
    .line 46
    .line 47
    move-result-wide v8

    .line 48
    const-wide v10, 0x7fffffffffffffffL

    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    sub-long v12, v10, v8

    .line 54
    .line 55
    const-wide/16 v14, 0x7530

    .line 56
    .line 57
    cmp-long v4, v14, v12

    .line 58
    .line 59
    if-lez v4, :cond_1

    .line 60
    .line 61
    :goto_0
    iput-wide v10, v5, Lcom/google/android/gms/location/LocationRequest;->o:J

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_1
    add-long v10, v14, v8

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :goto_1
    cmp-long v4, v10, v6

    .line 68
    .line 69
    if-gez v4, :cond_2

    .line 70
    .line 71
    iput-wide v6, v5, Lcom/google/android/gms/location/LocationRequest;->o:J

    .line 72
    .line 73
    :cond_2
    new-instance v4, Lj2/i;

    .line 74
    .line 75
    sget-object v6, Lj2/i;->v:Ljava/util/List;

    .line 76
    .line 77
    const/4 v14, 0x0

    .line 78
    const-wide v15, 0x7fffffffffffffffL

    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    const/4 v7, 0x0

    .line 84
    const/4 v8, 0x0

    .line 85
    const/4 v9, 0x0

    .line 86
    const/4 v10, 0x0

    .line 87
    const/4 v11, 0x0

    .line 88
    const/4 v12, 0x0

    .line 89
    const/4 v13, 0x0

    .line 90
    invoke-direct/range {v4 .. v16}, Lj2/i;-><init>(Lcom/google/android/gms/location/LocationRequest;Ljava/util/List;Ljava/lang/String;ZZZLjava/lang/String;ZZLjava/lang/String;J)V

    .line 91
    .line 92
    .line 93
    iput-boolean v3, v4, Lj2/i;->s:Z

    .line 94
    .line 95
    iget-wide v6, v5, Lcom/google/android/gms/location/LocationRequest;->l:J

    .line 96
    .line 97
    iget-wide v8, v5, Lcom/google/android/gms/location/LocationRequest;->r:J

    .line 98
    .line 99
    cmp-long v10, v8, v6

    .line 100
    .line 101
    if-gez v10, :cond_3

    .line 102
    .line 103
    move-wide v8, v6

    .line 104
    :cond_3
    cmp-long v10, v8, v6

    .line 105
    .line 106
    if-gtz v10, :cond_5

    .line 107
    .line 108
    const-wide/16 v5, 0x2710

    .line 109
    .line 110
    iput-wide v5, v4, Lj2/i;->u:J

    .line 111
    .line 112
    new-instance v5, Lg2/e;

    .line 113
    .line 114
    const/16 v6, 0x1c

    .line 115
    .line 116
    invoke-direct {v5, v0, v1, v4, v6}, Lg2/e;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 117
    .line 118
    .line 119
    invoke-static {}, LV1/l;->b()LV1/l;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    iput-object v5, v4, LV1/l;->d:Ljava/lang/Object;

    .line 124
    .line 125
    new-array v3, v3, [LT1/d;

    .line 126
    .line 127
    sget-object v5, Lm2/b;->c:LT1/d;

    .line 128
    .line 129
    aput-object v5, v3, v2

    .line 130
    .line 131
    iput-object v3, v4, LV1/l;->a:Ljava/lang/Object;

    .line 132
    .line 133
    const/16 v3, 0x96f

    .line 134
    .line 135
    iput v3, v4, LV1/l;->c:I

    .line 136
    .line 137
    invoke-virtual {v4}, LV1/l;->a()LV1/l;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    invoke-virtual {v0, v2, v3}, LU1/f;->b(ILV1/l;)Lr2/l;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    if-eqz v1, :cond_4

    .line 146
    .line 147
    new-instance v3, Lr2/g;

    .line 148
    .line 149
    invoke-direct {v3, v1}, Lr2/g;-><init>(Ld1/b;)V

    .line 150
    .line 151
    .line 152
    new-instance v1, Ld1/b;

    .line 153
    .line 154
    const/16 v4, 0x9

    .line 155
    .line 156
    invoke-direct {v1, v4, v3}, Ld1/b;-><init>(ILjava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v2, v1}, Lr2/l;->b(Lr2/a;)Lr2/l;

    .line 160
    .line 161
    .line 162
    iget-object v1, v3, Lr2/g;->a:Lr2/l;

    .line 163
    .line 164
    return-object v1

    .line 165
    :cond_4
    return-object v2

    .line 166
    :cond_5
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 167
    .line 168
    iget-wide v2, v5, Lcom/google/android/gms/location/LocationRequest;->l:J

    .line 169
    .line 170
    iget-wide v4, v5, Lcom/google/android/gms/location/LocationRequest;->r:J

    .line 171
    .line 172
    cmp-long v6, v4, v2

    .line 173
    .line 174
    if-gez v6, :cond_6

    .line 175
    .line 176
    move-wide v4, v2

    .line 177
    :cond_6
    new-instance v6, Ljava/lang/StringBuilder;

    .line 178
    .line 179
    const/16 v7, 0x78

    .line 180
    .line 181
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 182
    .line 183
    .line 184
    const-string v7, "could not set max age when location batching is requested, interval="

    .line 185
    .line 186
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v6, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    const-string v2, "maxWaitTime="

    .line 193
    .line 194
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    invoke-virtual {v6, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    throw v1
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

.method public d(Lm2/h;)V
    .locals 4

    .line 1
    const-class v0, Lm2/h;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "Listener must not be null"

    .line 8
    .line 9
    invoke-static {p1, v1}, LW1/w;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    new-instance v1, LV1/g;

    .line 19
    .line 20
    invoke-direct {v1, p1, v0}, LV1/g;-><init>(Lm2/h;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, LU1/f;->r:LV1/d;

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    new-instance v0, Lr2/g;

    .line 29
    .line 30
    invoke-direct {v0}, Lr2/g;-><init>()V

    .line 31
    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-virtual {p1, v0, v2, p0}, LV1/d;->f(Lr2/g;ILU1/f;)V

    .line 35
    .line 36
    .line 37
    new-instance v2, LV1/z;

    .line 38
    .line 39
    invoke-direct {v2, v1, v0}, LV1/z;-><init>(LV1/g;Lr2/g;)V

    .line 40
    .line 41
    .line 42
    iget-object v1, p1, LV1/d;->x:Lcom/google/android/gms/internal/ads/Xs;

    .line 43
    .line 44
    new-instance v3, LV1/v;

    .line 45
    .line 46
    iget-object p1, p1, LV1/d;->s:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 47
    .line 48
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    invoke-direct {v3, v2, p1, p0}, LV1/v;-><init>(LV1/s;ILU1/f;)V

    .line 53
    .line 54
    .line 55
    const/16 p1, 0xd

    .line 56
    .line 57
    invoke-virtual {v1, p1, v3}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {v1, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 62
    .line 63
    .line 64
    new-instance p1, LV1/a;

    .line 65
    .line 66
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 67
    .line 68
    .line 69
    iget-object v0, v0, Lr2/g;->a:Lr2/l;

    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    sget-object v1, Lr2/h;->a:LT0/b;

    .line 75
    .line 76
    invoke-virtual {v0, v1, p1}, Lr2/l;->a(Ljava/util/concurrent/Executor;Lr2/a;)Lr2/l;

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 81
    .line 82
    const-string v0, "Listener type must not be empty"

    .line 83
    .line 84
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw p1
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
