.class public Lcom/google/android/gms/ads/MobileAds;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Landroid/content/Context;LH3/d;)V
    .locals 4

    .line 1
    invoke-static {}, LB1/E0;->f()LB1/E0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, v0, LB1/E0;->a:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    iget-boolean v2, v0, LB1/E0;->b:Z

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    iget-object p0, v0, LB1/E0;->e:Ljava/io/Serializable;

    .line 13
    .line 14
    check-cast p0, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    monitor-exit v1

    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    goto/16 :goto_3

    .line 23
    .line 24
    :cond_0
    iget-boolean v2, v0, LB1/E0;->c:Z

    .line 25
    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0}, LB1/E0;->d()Lz1/a;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, LH3/d;->a()V

    .line 32
    .line 33
    .line 34
    monitor-exit v1

    .line 35
    return-void

    .line 36
    :cond_1
    const/4 v2, 0x1

    .line 37
    iput-boolean v2, v0, LB1/E0;->b:Z

    .line 38
    .line 39
    iget-object v2, v0, LB1/E0;->e:Ljava/io/Serializable;

    .line 40
    .line 41
    check-cast v2, Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    if-eqz p0, :cond_4

    .line 48
    .line 49
    iget-object p1, v0, LB1/E0;->d:Ljava/lang/Object;

    .line 50
    .line 51
    monitor-enter p1

    .line 52
    :try_start_1
    invoke-virtual {v0, p0}, LB1/E0;->a(Landroid/content/Context;)V

    .line 53
    .line 54
    .line 55
    iget-object v1, v0, LB1/E0;->f:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v1, LB1/a0;

    .line 58
    .line 59
    new-instance v2, LB1/D0;

    .line 60
    .line 61
    const/4 v3, 0x0

    .line 62
    invoke-direct {v2, v3, v0}, LB1/D0;-><init>(ILjava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v1, v2}, LB1/a0;->y3(Lcom/google/android/gms/internal/ads/J9;)V

    .line 66
    .line 67
    .line 68
    iget-object v1, v0, LB1/E0;->f:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v1, LB1/a0;

    .line 71
    .line 72
    new-instance v2, Lcom/google/android/gms/internal/ads/ya;

    .line 73
    .line 74
    invoke-direct {v2}, Lcom/google/android/gms/internal/ads/ya;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-interface {v1, v2}, LB1/a0;->y2(Lcom/google/android/gms/internal/ads/Aa;)V

    .line 78
    .line 79
    .line 80
    iget-object v1, v0, LB1/E0;->g:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v1, Lu1/l;

    .line 83
    .line 84
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    iget-object v1, v0, LB1/E0;->g:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v1, Lu1/l;

    .line 90
    .line 91
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :catchall_1
    move-exception p0

    .line 96
    goto :goto_2

    .line 97
    :catch_0
    const/4 v1, 0x5

    .line 98
    :try_start_2
    invoke-static {v1}, LE1/k;->j(I)Z

    .line 99
    .line 100
    .line 101
    :goto_0
    invoke-static {p0}, Lcom/google/android/gms/internal/ads/u7;->a(Landroid/content/Context;)V

    .line 102
    .line 103
    .line 104
    sget-object v1, Lcom/google/android/gms/internal/ads/T7;->a:Lcom/google/android/gms/internal/ads/O3;

    .line 105
    .line 106
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    check-cast v1, Ljava/lang/Boolean;

    .line 111
    .line 112
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-eqz v1, :cond_2

    .line 117
    .line 118
    sget-object v1, Lcom/google/android/gms/internal/ads/u7;->ha:Lcom/google/android/gms/internal/ads/r7;

    .line 119
    .line 120
    sget-object v2, LB1/r;->d:LB1/r;

    .line 121
    .line 122
    iget-object v2, v2, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 123
    .line 124
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    check-cast v1, Ljava/lang/Boolean;

    .line 129
    .line 130
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    if-eqz v1, :cond_2

    .line 135
    .line 136
    const-string v1, "Initializing on bg thread"

    .line 137
    .line 138
    invoke-static {v1}, LE1/k;->d(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    sget-object v1, LE1/c;->a:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 142
    .line 143
    new-instance v2, LB1/C0;

    .line 144
    .line 145
    const/4 v3, 0x0

    .line 146
    invoke-direct {v2, v0, p0, v3}, LB1/C0;-><init>(LB1/E0;Landroid/content/Context;I)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v1, v2}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 150
    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_2
    sget-object v1, Lcom/google/android/gms/internal/ads/T7;->b:Lcom/google/android/gms/internal/ads/O3;

    .line 154
    .line 155
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    check-cast v1, Ljava/lang/Boolean;

    .line 160
    .line 161
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    if-eqz v1, :cond_3

    .line 166
    .line 167
    sget-object v1, Lcom/google/android/gms/internal/ads/u7;->ha:Lcom/google/android/gms/internal/ads/r7;

    .line 168
    .line 169
    sget-object v2, LB1/r;->d:LB1/r;

    .line 170
    .line 171
    iget-object v2, v2, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 172
    .line 173
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    check-cast v1, Ljava/lang/Boolean;

    .line 178
    .line 179
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 180
    .line 181
    .line 182
    move-result v1

    .line 183
    if-eqz v1, :cond_3

    .line 184
    .line 185
    sget-object v1, LE1/c;->b:Ljava/util/concurrent/ExecutorService;

    .line 186
    .line 187
    new-instance v2, LB1/C0;

    .line 188
    .line 189
    const/4 v3, 0x1

    .line 190
    invoke-direct {v2, v0, p0, v3}, LB1/C0;-><init>(LB1/E0;Landroid/content/Context;I)V

    .line 191
    .line 192
    .line 193
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 194
    .line 195
    .line 196
    goto :goto_1

    .line 197
    :cond_3
    const-string v1, "Initializing on calling thread"

    .line 198
    .line 199
    invoke-static {v1}, LE1/k;->d(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v0, p0}, LB1/E0;->p(Landroid/content/Context;)V

    .line 203
    .line 204
    .line 205
    :goto_1
    monitor-exit p1

    .line 206
    return-void

    .line 207
    :goto_2
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 208
    throw p0

    .line 209
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 210
    .line 211
    const-string p1, "Context cannot be null."

    .line 212
    .line 213
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    throw p0

    .line 217
    :goto_3
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 218
    throw p0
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

.method private static setPlugin(Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-static {}, LB1/E0;->f()LB1/E0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, v0, LB1/E0;->d:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    iget-object v0, v0, LB1/E0;->f:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, LB1/a0;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v2, 0x0

    .line 17
    :goto_0
    const-string v3, "MobileAds.initialize() must be called prior to setting the plugin."
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    :try_start_1
    invoke-interface {v0, p0}, LB1/a0;->v0(Ljava/lang/String;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :catchall_0
    move-exception p0

    .line 26
    goto :goto_2

    .line 27
    :catch_0
    :try_start_2
    invoke-static {}, LE1/k;->f()V

    .line 28
    .line 29
    .line 30
    :goto_1
    monitor-exit v1

    .line 31
    return-void

    .line 32
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 33
    .line 34
    invoke-direct {p0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p0

    .line 38
    :goto_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 39
    throw p0
.end method
