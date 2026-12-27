.class public final Lcom/google/android/gms/internal/ads/Yk;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lcom/google/android/gms/internal/ads/Qq;

.field public final b:Lcom/google/android/gms/internal/ads/Wk;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/ads/Qq;Lcom/google/android/gms/internal/ads/Wk;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Yk;->a:Lcom/google/android/gms/internal/ads/Qq;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/Yk;->b:Lcom/google/android/gms/internal/ads/Wk;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Lcom/google/android/gms/internal/ads/gb;
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Yk;->a:Lcom/google/android/gms/internal/ads/Qq;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/Qq;->n:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/google/android/gms/internal/ads/Aa;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-interface {v0, p1}, Lcom/google/android/gms/internal/ads/Aa;->B(Ljava/lang/String;)Lcom/google/android/gms/internal/ads/gb;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/Yk;->b:Lcom/google/android/gms/internal/ads/Wk;

    .line 20
    .line 21
    monitor-enter v1

    .line 22
    :try_start_0
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Wk;->a:Ljava/util/HashMap;

    .line 23
    .line 24
    invoke-virtual {v2, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    monitor-exit v1

    .line 31
    return-object v0

    .line 32
    :cond_0
    :try_start_1
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/gb;->c()Lcom/google/android/gms/internal/ads/lb;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/gb;->h()Lcom/google/android/gms/internal/ads/lb;

    .line 37
    .line 38
    .line 39
    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 40
    :try_start_2
    new-instance v4, Lcom/google/android/gms/internal/ads/Vk;

    .line 41
    .line 42
    const/4 v5, 0x1

    .line 43
    invoke-direct {v4, p1, v2, v3, v5}, Lcom/google/android/gms/internal/ads/Vk;-><init>(Ljava/lang/String;Lcom/google/android/gms/internal/ads/lb;Lcom/google/android/gms/internal/ads/lb;Z)V

    .line 44
    .line 45
    .line 46
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Wk;->a:Ljava/util/HashMap;

    .line 47
    .line 48
    invoke-virtual {v2, p1, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 49
    .line 50
    .line 51
    monitor-exit v1

    .line 52
    return-object v0

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    goto :goto_0

    .line 55
    :catchall_1
    monitor-exit v1

    .line 56
    return-object v0

    .line 57
    :goto_0
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 58
    throw p1

    .line 59
    :cond_1
    const-string p1, "Unexpected call to adapter creator."

    .line 60
    .line 61
    invoke-static {p1}, LE1/k;->h(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    new-instance p1, Landroid/os/RemoteException;

    .line 65
    .line 66
    invoke-direct {p1}, Landroid/os/RemoteException;-><init>()V

    .line 67
    .line 68
    .line 69
    throw p1
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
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

.method public final b(Ljava/lang/String;Lorg/json/JSONObject;)Lcom/google/android/gms/internal/ads/Rq;
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Yk;->b:Lcom/google/android/gms/internal/ads/Wk;

    .line 2
    .line 3
    const-string v1, "com.google.android.gms.ads.mediation.customevent.CustomEventAdapter"

    .line 4
    .line 5
    :try_start_0
    new-instance v2, Lcom/google/android/gms/internal/ads/Rq;

    .line 6
    .line 7
    const-string v3, "com.google.ads.mediation.admob.AdMobAdapter"

    .line 8
    .line 9
    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    new-instance p2, Lcom/google/android/gms/internal/ads/Qa;

    .line 16
    .line 17
    new-instance v1, Lcom/google/ads/mediation/admob/AdMobAdapter;

    .line 18
    .line 19
    invoke-direct {v1}, Lcom/google/ads/mediation/admob/AdMobAdapter;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-direct {p2, v1}, Lcom/google/android/gms/internal/ads/Qa;-><init>(LG1/e;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p2

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    const-string v3, "com.google.ads.mediation.admob.AdMobCustomTabsAdapter"

    .line 29
    .line 30
    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_1

    .line 35
    .line 36
    new-instance p2, Lcom/google/android/gms/internal/ads/Qa;

    .line 37
    .line 38
    new-instance v1, Lcom/google/android/gms/internal/ads/zzbre;

    .line 39
    .line 40
    invoke-direct {v1}, Lcom/google/android/gms/internal/ads/zzbre;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-direct {p2, v1}, Lcom/google/android/gms/internal/ads/Qa;-><init>(LG1/e;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/Yk;->a:Lcom/google/android/gms/internal/ads/Qq;

    .line 48
    .line 49
    iget-object v3, v3, Lcom/google/android/gms/internal/ads/Qq;->n:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v3, Ljava/util/concurrent/atomic/AtomicReference;

    .line 52
    .line 53
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    check-cast v3, Lcom/google/android/gms/internal/ads/Aa;

    .line 58
    .line 59
    if-eqz v3, :cond_6

    .line 60
    .line 61
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 65
    const-string v5, "com.google.ads.mediation.customevent.CustomEventAdapter"

    .line 66
    .line 67
    if-nez v4, :cond_2

    .line 68
    .line 69
    :try_start_1
    invoke-virtual {v5, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 73
    if-eqz v4, :cond_5

    .line 74
    .line 75
    :cond_2
    :try_start_2
    const-string v4, "class_name"

    .line 76
    .line 77
    invoke-virtual {p2, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-interface {v3, p2}, Lcom/google/android/gms/internal/ads/Aa;->a0(Ljava/lang/String;)Z

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    if-eqz v4, :cond_3

    .line 86
    .line 87
    invoke-interface {v3, v1}, Lcom/google/android/gms/internal/ads/Aa;->E(Ljava/lang/String;)Lcom/google/android/gms/internal/ads/Ca;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    goto :goto_0

    .line 92
    :cond_3
    invoke-interface {v3, p2}, Lcom/google/android/gms/internal/ads/Aa;->H(Ljava/lang/String;)Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_4

    .line 97
    .line 98
    invoke-interface {v3, p2}, Lcom/google/android/gms/internal/ads/Aa;->E(Ljava/lang/String;)Lcom/google/android/gms/internal/ads/Ca;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    goto :goto_0

    .line 103
    :cond_4
    invoke-interface {v3, v5}, Lcom/google/android/gms/internal/ads/Aa;->E(Ljava/lang/String;)Lcom/google/android/gms/internal/ads/Ca;

    .line 104
    .line 105
    .line 106
    move-result-object p2
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 107
    goto :goto_0

    .line 108
    :catch_0
    :try_start_3
    invoke-static {}, LE1/k;->f()V

    .line 109
    .line 110
    .line 111
    :cond_5
    invoke-interface {v3, p1}, Lcom/google/android/gms/internal/ads/Aa;->E(Ljava/lang/String;)Lcom/google/android/gms/internal/ads/Ca;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    :goto_0
    invoke-direct {v2, p2}, Lcom/google/android/gms/internal/ads/Rq;-><init>(Lcom/google/android/gms/internal/ads/Ca;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0, p1, v2}, Lcom/google/android/gms/internal/ads/Wk;->b(Ljava/lang/String;Lcom/google/android/gms/internal/ads/Rq;)V

    .line 119
    .line 120
    .line 121
    return-object v2

    .line 122
    :cond_6
    :try_start_4
    const-string p2, "Unexpected call to adapter creator."

    .line 123
    .line 124
    invoke-static {p2}, LE1/k;->h(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    new-instance p2, Landroid/os/RemoteException;

    .line 128
    .line 129
    invoke-direct {p2}, Landroid/os/RemoteException;-><init>()V

    .line 130
    .line 131
    .line 132
    throw p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 133
    :goto_1
    sget-object v1, Lcom/google/android/gms/internal/ads/u7;->v8:Lcom/google/android/gms/internal/ads/r7;

    .line 134
    .line 135
    sget-object v2, LB1/r;->d:LB1/r;

    .line 136
    .line 137
    iget-object v2, v2, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 138
    .line 139
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    check-cast v1, Ljava/lang/Boolean;

    .line 144
    .line 145
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    if-eqz v1, :cond_7

    .line 150
    .line 151
    const/4 v1, 0x0

    .line 152
    invoke-virtual {v0, p1, v1}, Lcom/google/android/gms/internal/ads/Wk;->b(Ljava/lang/String;Lcom/google/android/gms/internal/ads/Rq;)V

    .line 153
    .line 154
    .line 155
    :cond_7
    new-instance p1, Lcom/google/android/gms/internal/ads/Kq;

    .line 156
    .line 157
    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 158
    .line 159
    .line 160
    throw p1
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
.end method
