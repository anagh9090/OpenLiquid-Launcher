.class public final Lcom/google/android/gms/internal/ads/d9;
.super Lcom/google/android/gms/internal/ads/x5;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/T8;


# instance fields
.field public final synthetic k:I

.field public final l:Ljava/lang/Object;


# direct methods
.method public constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/google/android/gms/internal/ads/d9;->k:I

    .line 2
    .line 3
    const-string p1, "com.google.android.gms.ads.internal.formats.client.IOnUnifiedNativeAdLoadedListener"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/ads/x5;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p0, Lcom/google/android/gms/internal/ads/d9;->l:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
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


# virtual methods
.method public final F3(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_2

    .line 3
    .line 4
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const-string v1, "com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd"

    .line 13
    .line 14
    invoke-interface {p1, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    instance-of v3, v2, Lcom/google/android/gms/internal/ads/a9;

    .line 19
    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    move-object p1, v2

    .line 23
    check-cast p1, Lcom/google/android/gms/internal/ads/a9;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    new-instance v2, Lcom/google/android/gms/internal/ads/Y8;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    invoke-direct {v2, p1, v1, v3}, Lcom/google/android/gms/internal/ads/w5;-><init>(Landroid/os/IBinder;Ljava/lang/String;I)V

    .line 30
    .line 31
    .line 32
    move-object p1, v2

    .line 33
    :goto_0
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 34
    .line 35
    .line 36
    invoke-interface {p0, p1}, Lcom/google/android/gms/internal/ads/T8;->q2(Lcom/google/android/gms/internal/ads/a9;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 40
    .line 41
    .line 42
    return v0

    .line 43
    :cond_2
    const/4 p1, 0x0

    .line 44
    return p1
    .line 45
    .line 46
    .line 47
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
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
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
.end method

.method public final q2(Lcom/google/android/gms/internal/ads/a9;)V
    .locals 9

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/d9;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/google/android/gms/internal/ads/ub;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Lcom/google/android/gms/internal/ads/ub;-><init>(Lcom/google/android/gms/internal/ads/a9;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/d9;->l:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p1, Lcom/google/android/gms/internal/ads/Qq;

    .line 14
    .line 15
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/Qq;->m:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v1, Ljava/lang/String;

    .line 18
    .line 19
    iget-object v2, p1, Lcom/google/android/gms/internal/ads/Qq;->n:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v2, Ljava/lang/String;

    .line 22
    .line 23
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Qq;->l:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p1, Lcom/google/android/gms/internal/ads/Vl;

    .line 26
    .line 27
    invoke-virtual {p1, v1, v0, v2}, Lcom/google/android/gms/internal/ads/Vl;->G3(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :pswitch_0
    new-instance v0, LB1/n;

    .line 32
    .line 33
    invoke-direct {v0, p1}, LB1/n;-><init>(Lcom/google/android/gms/internal/ads/a9;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/d9;->l:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p1, Lcom/google/ads/mediation/d;

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    new-instance v1, Lcom/google/ads/mediation/a;

    .line 44
    .line 45
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 46
    .line 47
    .line 48
    new-instance v2, Landroid/os/Bundle;

    .line 49
    .line 50
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object v2, v1, Lcom/google/ads/mediation/a;->l:Landroid/os/Bundle;

    .line 54
    .line 55
    iget-object v2, v0, LB1/n;->l:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v2, Lcom/google/android/gms/internal/ads/a9;

    .line 58
    .line 59
    const/4 v3, 0x0

    .line 60
    :try_start_0
    invoke-interface {v2}, Lcom/google/android/gms/internal/ads/a9;->u()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v4
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 64
    goto :goto_0

    .line 65
    :catch_0
    invoke-static {}, LE1/k;->f()V

    .line 66
    .line 67
    .line 68
    move-object v4, v3

    .line 69
    :goto_0
    iput-object v4, v1, Lcom/google/ads/mediation/a;->a:Ljava/lang/String;

    .line 70
    .line 71
    iget-object v4, v0, LB1/n;->m:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v4, Ljava/util/ArrayList;

    .line 74
    .line 75
    iput-object v4, v1, Lcom/google/ads/mediation/a;->b:Ljava/util/ArrayList;

    .line 76
    .line 77
    :try_start_1
    invoke-interface {v2}, Lcom/google/android/gms/internal/ads/a9;->n()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v4
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 81
    goto :goto_1

    .line 82
    :catch_1
    invoke-static {}, LE1/k;->f()V

    .line 83
    .line 84
    .line 85
    move-object v4, v3

    .line 86
    :goto_1
    iput-object v4, v1, Lcom/google/ads/mediation/a;->c:Ljava/lang/String;

    .line 87
    .line 88
    iget-object v4, v0, LB1/n;->n:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v4, Lcom/google/android/gms/internal/ads/z8;

    .line 91
    .line 92
    iput-object v4, v1, Lcom/google/ads/mediation/a;->d:Lcom/google/android/gms/internal/ads/z8;

    .line 93
    .line 94
    :try_start_2
    invoke-interface {v2}, Lcom/google/android/gms/internal/ads/a9;->p()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v4
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_2

    .line 98
    goto :goto_2

    .line 99
    :catch_2
    invoke-static {}, LE1/k;->f()V

    .line 100
    .line 101
    .line 102
    move-object v4, v3

    .line 103
    :goto_2
    iput-object v4, v1, Lcom/google/ads/mediation/a;->e:Ljava/lang/String;

    .line 104
    .line 105
    :try_start_3
    invoke-interface {v2}, Lcom/google/android/gms/internal/ads/a9;->m()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v4
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_3

    .line 109
    goto :goto_3

    .line 110
    :catch_3
    invoke-static {}, LE1/k;->f()V

    .line 111
    .line 112
    .line 113
    move-object v4, v3

    .line 114
    :goto_3
    iput-object v4, v1, Lcom/google/ads/mediation/a;->f:Ljava/lang/String;

    .line 115
    .line 116
    :try_start_4
    invoke-interface {v2}, Lcom/google/android/gms/internal/ads/a9;->a()D

    .line 117
    .line 118
    .line 119
    move-result-wide v4

    .line 120
    const-wide/high16 v6, -0x4010000000000000L    # -1.0

    .line 121
    .line 122
    cmpl-double v8, v4, v6

    .line 123
    .line 124
    if-nez v8, :cond_0

    .line 125
    .line 126
    :goto_4
    move-object v4, v3

    .line 127
    goto :goto_5

    .line 128
    :cond_0
    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 129
    .line 130
    .line 131
    move-result-object v4
    :try_end_4
    .catch Landroid/os/RemoteException; {:try_start_4 .. :try_end_4} :catch_4

    .line 132
    goto :goto_5

    .line 133
    :catch_4
    invoke-static {}, LE1/k;->f()V

    .line 134
    .line 135
    .line 136
    goto :goto_4

    .line 137
    :goto_5
    iput-object v4, v1, Lcom/google/ads/mediation/a;->g:Ljava/lang/Double;

    .line 138
    .line 139
    :try_start_5
    invoke-interface {v2}, Lcom/google/android/gms/internal/ads/a9;->w()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v4
    :try_end_5
    .catch Landroid/os/RemoteException; {:try_start_5 .. :try_end_5} :catch_5

    .line 143
    goto :goto_6

    .line 144
    :catch_5
    invoke-static {}, LE1/k;->f()V

    .line 145
    .line 146
    .line 147
    move-object v4, v3

    .line 148
    :goto_6
    iput-object v4, v1, Lcom/google/ads/mediation/a;->h:Ljava/lang/String;

    .line 149
    .line 150
    :try_start_6
    invoke-interface {v2}, Lcom/google/android/gms/internal/ads/a9;->F()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v4
    :try_end_6
    .catch Landroid/os/RemoteException; {:try_start_6 .. :try_end_6} :catch_6

    .line 154
    goto :goto_7

    .line 155
    :catch_6
    invoke-static {}, LE1/k;->f()V

    .line 156
    .line 157
    .line 158
    move-object v4, v3

    .line 159
    :goto_7
    iput-object v4, v1, Lcom/google/ads/mediation/a;->i:Ljava/lang/String;

    .line 160
    .line 161
    :try_start_7
    invoke-interface {v2}, Lcom/google/android/gms/internal/ads/a9;->l()Ld2/a;

    .line 162
    .line 163
    .line 164
    move-result-object v4

    .line 165
    if-eqz v4, :cond_1

    .line 166
    .line 167
    invoke-static {v4}, Ld2/b;->U2(Ld2/a;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v3
    :try_end_7
    .catch Landroid/os/RemoteException; {:try_start_7 .. :try_end_7} :catch_7

    .line 171
    goto :goto_8

    .line 172
    :catch_7
    invoke-static {}, LE1/k;->f()V

    .line 173
    .line 174
    .line 175
    :cond_1
    :goto_8
    iput-object v3, v1, Lcom/google/ads/mediation/a;->k:Ljava/lang/Object;

    .line 176
    .line 177
    const/4 v3, 0x1

    .line 178
    iput-boolean v3, v1, Lcom/google/ads/mediation/a;->m:Z

    .line 179
    .line 180
    iput-boolean v3, v1, Lcom/google/ads/mediation/a;->n:Z

    .line 181
    .line 182
    iget-object v0, v0, LB1/n;->o:Ljava/lang/Object;

    .line 183
    .line 184
    check-cast v0, Lm2/h;

    .line 185
    .line 186
    :try_start_8
    invoke-interface {v2}, Lcom/google/android/gms/internal/ads/a9;->g()LB1/u0;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    if-eqz v3, :cond_2

    .line 191
    .line 192
    invoke-interface {v2}, Lcom/google/android/gms/internal/ads/a9;->g()LB1/u0;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    invoke-virtual {v0, v2}, Lm2/h;->h0(LB1/u0;)V
    :try_end_8
    .catch Landroid/os/RemoteException; {:try_start_8 .. :try_end_8} :catch_8

    .line 197
    .line 198
    .line 199
    goto :goto_9

    .line 200
    :catch_8
    invoke-static {}, LE1/k;->f()V

    .line 201
    .line 202
    .line 203
    :cond_2
    :goto_9
    iput-object v0, v1, Lcom/google/ads/mediation/a;->j:Lm2/h;

    .line 204
    .line 205
    iget-object v0, p1, Lcom/google/ads/mediation/d;->m:Ljava/lang/Object;

    .line 206
    .line 207
    check-cast v0, LG1/l;

    .line 208
    .line 209
    check-cast v0, Lcom/google/android/gms/internal/ads/Qq;

    .line 210
    .line 211
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 212
    .line 213
    .line 214
    const-string v2, "#008 Must be called on the main UI thread."

    .line 215
    .line 216
    invoke-static {v2}, LW1/w;->b(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    const-string v2, "Adapter called onAdLoaded."

    .line 220
    .line 221
    invoke-static {v2}, LE1/k;->d(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    iput-object v1, v0, Lcom/google/android/gms/internal/ads/Qq;->m:Ljava/lang/Object;

    .line 225
    .line 226
    iget-object p1, p1, Lcom/google/ads/mediation/d;->l:Ljava/lang/Object;

    .line 227
    .line 228
    check-cast p1, Lcom/google/ads/mediation/AbstractAdViewAdapter;

    .line 229
    .line 230
    instance-of p1, p1, Lcom/google/ads/mediation/admob/AdMobAdapter;

    .line 231
    .line 232
    if-eqz p1, :cond_3

    .line 233
    .line 234
    goto :goto_a

    .line 235
    :cond_3
    new-instance p1, Ljava/lang/Object;

    .line 236
    .line 237
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 238
    .line 239
    .line 240
    new-instance v1, Lcom/google/android/gms/internal/ads/Na;

    .line 241
    .line 242
    invoke-direct {v1}, Lcom/google/android/gms/internal/ads/Na;-><init>()V

    .line 243
    .line 244
    .line 245
    monitor-enter p1

    .line 246
    :try_start_9
    monitor-exit p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 247
    :goto_a
    :try_start_a
    iget-object p1, v0, Lcom/google/android/gms/internal/ads/Qq;->l:Ljava/lang/Object;

    .line 248
    .line 249
    check-cast p1, Lcom/google/android/gms/internal/ads/Fa;

    .line 250
    .line 251
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/Fa;->n()V
    :try_end_a
    .catch Landroid/os/RemoteException; {:try_start_a .. :try_end_a} :catch_9

    .line 252
    .line 253
    .line 254
    goto :goto_b

    .line 255
    :catch_9
    move-exception p1

    .line 256
    const-string v0, "#007 Could not call remote method."

    .line 257
    .line 258
    invoke-static {v0, p1}, LE1/k;->i(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 259
    .line 260
    .line 261
    :goto_b
    return-void

    .line 262
    :catchall_0
    move-exception v0

    .line 263
    :try_start_b
    monitor-exit p1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 264
    throw v0

    .line 265
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
