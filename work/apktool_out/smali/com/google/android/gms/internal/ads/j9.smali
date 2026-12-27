.class public final synthetic Lcom/google/android/gms/internal/ads/j9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/m9;


# instance fields
.field public final synthetic k:I

.field public final l:Ljava/lang/Object;

.field public final m:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lcom/google/android/gms/internal/ads/j9;->k:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/j9;->l:Ljava/lang/Object;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/j9;->m:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/google/android/gms/internal/ads/j9;->k:I

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/j9;->l:Ljava/lang/Object;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/j9;->m:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a(Ljava/lang/Object;Ljava/util/Map;)V
    .locals 3

    .line 1
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/j9;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p2, Lcom/google/android/gms/internal/ads/Qk;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/j9;->m:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lcom/google/android/gms/internal/ads/Qe;

    .line 8
    .line 9
    check-cast p1, Lcom/google/android/gms/internal/ads/Ie;

    .line 10
    .line 11
    iget-object p1, p2, Lcom/google/android/gms/internal/ads/Qk;->i:Lcom/google/android/gms/internal/ads/og;

    .line 12
    .line 13
    monitor-enter p1

    .line 14
    :try_start_0
    iget-object p2, p1, Lcom/google/android/gms/internal/ads/og;->m:Ljava/util/HashSet;

    .line 15
    .line 16
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    iget-object p2, p1, Lcom/google/android/gms/internal/ads/og;->k:Lcom/google/android/gms/internal/ads/lg;

    .line 20
    .line 21
    iget-object v1, p2, Lcom/google/android/gms/internal/ads/lg;->e:Lcom/google/android/gms/internal/ads/kg;

    .line 22
    .line 23
    const-string v2, "/updateActiveView"

    .line 24
    .line 25
    invoke-virtual {v0, v2, v1}, Lcom/google/android/gms/internal/ads/Qe;->K0(Ljava/lang/String;Lcom/google/android/gms/internal/ads/m9;)V

    .line 26
    .line 27
    .line 28
    iget-object p2, p2, Lcom/google/android/gms/internal/ads/lg;->f:Lcom/google/android/gms/internal/ads/kg;

    .line 29
    .line 30
    const-string v1, "/untrackActiveViewUnit"

    .line 31
    .line 32
    invoke-virtual {v0, v1, p2}, Lcom/google/android/gms/internal/ads/Qe;->K0(Ljava/lang/String;Lcom/google/android/gms/internal/ads/m9;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    monitor-exit p1

    .line 36
    return-void

    .line 37
    :catchall_0
    move-exception p2

    .line 38
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    throw p2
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
.method public b(Ljava/lang/String;Lcom/google/android/gms/internal/ads/v9;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/j9;->l:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/j9;->m:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast v1, Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-virtual {v1, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    monitor-exit v0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    throw p1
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

.method public final f(Ljava/lang/Object;Ljava/util/Map;)V
    .locals 9

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/j9;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/google/android/gms/internal/ads/Ie;

    .line 7
    .line 8
    const-string v0, "u"

    .line 9
    .line 10
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    move-object v4, p2

    .line 15
    check-cast v4, Ljava/lang/String;

    .line 16
    .line 17
    if-nez v4, :cond_0

    .line 18
    .line 19
    const-string p1, "URL missing from httpTrack GMSG."

    .line 20
    .line 21
    invoke-static {p1}, LE1/k;->h(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/Ie;->q()Lcom/google/android/gms/internal/ads/zq;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iget-boolean p2, p2, Lcom/google/android/gms/internal/ads/zq;->i0:Z

    .line 30
    .line 31
    if-nez p2, :cond_1

    .line 32
    .line 33
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/j9;->l:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p1, Lcom/google/android/gms/internal/ads/Nr;

    .line 36
    .line 37
    const/4 p2, 0x0

    .line 38
    invoke-virtual {p1, v4, p2}, Lcom/google/android/gms/internal/ads/Nr;->a(Ljava/lang/String;Lcom/google/android/gms/internal/ads/yr;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    new-instance v0, LP3/h;

    .line 43
    .line 44
    sget-object p2, LA1/r;->A:LA1/r;

    .line 45
    .line 46
    iget-object p2, p2, LA1/r;->j:La2/a;

    .line 47
    .line 48
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 52
    .line 53
    .line 54
    move-result-wide v1

    .line 55
    check-cast p1, Lcom/google/android/gms/internal/ads/Ie;

    .line 56
    .line 57
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/Ie;->i0()Lcom/google/android/gms/internal/ads/Bq;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iget-object v3, p1, Lcom/google/android/gms/internal/ads/Bq;->b:Ljava/lang/String;

    .line 62
    .line 63
    const/4 v5, 0x2

    .line 64
    invoke-direct/range {v0 .. v5}, LP3/h;-><init>(JLjava/lang/String;Ljava/lang/String;I)V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/j9;->m:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast p1, Lcom/google/android/gms/internal/ads/Qm;

    .line 70
    .line 71
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    new-instance p2, Lcom/google/android/gms/internal/ads/Ob;

    .line 75
    .line 76
    const/16 v1, 0x18

    .line 77
    .line 78
    invoke-direct {p2, v1, p1, v0}, Lcom/google/android/gms/internal/ads/Ob;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/ads/Qm;->c(Lcom/google/android/gms/internal/ads/jr;)V

    .line 82
    .line 83
    .line 84
    :goto_0
    return-void

    .line 85
    :pswitch_0
    invoke-direct {p0, p1, p2}, Lcom/google/android/gms/internal/ads/j9;->a(Ljava/lang/Object;Ljava/util/Map;)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :pswitch_1
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/j9;->l:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast p1, Lcom/google/android/gms/internal/ads/Rj;

    .line 92
    .line 93
    :try_start_0
    const-string v0, "timestamp"

    .line 94
    .line 95
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    check-cast v0, Ljava/lang/String;

    .line 100
    .line 101
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 102
    .line 103
    .line 104
    move-result-wide v0

    .line 105
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    iput-object v0, p1, Lcom/google/android/gms/internal/ads/Rj;->p:Ljava/lang/Long;
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :catch_0
    const-string v0, "Failed to call parse unconfirmedClickTimestamp."

    .line 113
    .line 114
    invoke-static {v0}, LE1/k;->e(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    :goto_1
    const-string v0, "id"

    .line 118
    .line 119
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    check-cast v0, Ljava/lang/String;

    .line 124
    .line 125
    iput-object v0, p1, Lcom/google/android/gms/internal/ads/Rj;->o:Ljava/lang/String;

    .line 126
    .line 127
    const-string p1, "asset_id"

    .line 128
    .line 129
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    check-cast p1, Ljava/lang/String;

    .line 134
    .line 135
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/j9;->m:Ljava/lang/Object;

    .line 136
    .line 137
    check-cast p2, Lcom/google/android/gms/internal/ads/X8;

    .line 138
    .line 139
    if-nez p2, :cond_2

    .line 140
    .line 141
    const-string p1, "Received unconfirmed click but UnconfirmedClickListener is null."

    .line 142
    .line 143
    invoke-static {p1}, LE1/k;->d(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    goto :goto_2

    .line 147
    :cond_2
    :try_start_1
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/w5;->Q()Landroid/os/Parcel;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-virtual {v0, p1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    const/4 p1, 0x1

    .line 155
    invoke-virtual {p2, v0, p1}, Lcom/google/android/gms/internal/ads/w5;->s2(Landroid/os/Parcel;I)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 156
    .line 157
    .line 158
    goto :goto_2

    .line 159
    :catch_1
    move-exception v0

    .line 160
    move-object p1, v0

    .line 161
    const-string p2, "#007 Could not call remote method."

    .line 162
    .line 163
    invoke-static {p2, p1}, LE1/k;->i(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 164
    .line 165
    .line 166
    :goto_2
    return-void

    .line 167
    :pswitch_2
    const-string p1, "Result GMSG: "

    .line 168
    .line 169
    const-string v0, "Received result for unexpected method invocation: "

    .line 170
    .line 171
    const-string v1, "id"

    .line 172
    .line 173
    invoke-interface {p2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    check-cast v1, Ljava/lang/String;

    .line 178
    .line 179
    const-string v2, "fail"

    .line 180
    .line 181
    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    check-cast v2, Ljava/lang/String;

    .line 186
    .line 187
    const-string v3, "fail_reason"

    .line 188
    .line 189
    invoke-interface {p2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    check-cast v3, Ljava/lang/String;

    .line 194
    .line 195
    const-string v4, "fail_stack"

    .line 196
    .line 197
    invoke-interface {p2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v4

    .line 201
    check-cast v4, Ljava/lang/String;

    .line 202
    .line 203
    const-string v5, "result"

    .line 204
    .line 205
    invoke-interface {p2, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object p2

    .line 209
    check-cast p2, Ljava/lang/String;

    .line 210
    .line 211
    const/4 v5, 0x1

    .line 212
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 213
    .line 214
    .line 215
    move-result v6

    .line 216
    if-ne v5, v6, :cond_3

    .line 217
    .line 218
    const-string v3, "Unknown Fail Reason."

    .line 219
    .line 220
    :cond_3
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 221
    .line 222
    .line 223
    move-result v5

    .line 224
    if-eqz v5, :cond_4

    .line 225
    .line 226
    const-string v4, ""

    .line 227
    .line 228
    goto :goto_3

    .line 229
    :cond_4
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v4

    .line 233
    const-string v5, "\n"

    .line 234
    .line 235
    invoke-virtual {v5, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v4

    .line 239
    :goto_3
    iget-object v5, p0, Lcom/google/android/gms/internal/ads/j9;->l:Ljava/lang/Object;

    .line 240
    .line 241
    monitor-enter v5

    .line 242
    :try_start_2
    iget-object v6, p0, Lcom/google/android/gms/internal/ads/j9;->m:Ljava/lang/Object;

    .line 243
    .line 244
    check-cast v6, Ljava/util/HashMap;

    .line 245
    .line 246
    invoke-virtual {v6, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v6

    .line 250
    check-cast v6, Lcom/google/android/gms/internal/ads/v9;

    .line 251
    .line 252
    if-nez v6, :cond_5

    .line 253
    .line 254
    new-instance p1, Ljava/lang/StringBuilder;

    .line 255
    .line 256
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    invoke-static {p1}, LE1/k;->h(Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    monitor-exit v5

    .line 270
    goto :goto_7

    .line 271
    :catchall_0
    move-exception v0

    .line 272
    move-object p1, v0

    .line 273
    goto :goto_8

    .line 274
    :cond_5
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 275
    .line 276
    .line 277
    move-result v0

    .line 278
    if-nez v0, :cond_6

    .line 279
    .line 280
    new-instance p1, Ljava/lang/StringBuilder;

    .line 281
    .line 282
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 283
    .line 284
    .line 285
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object p1

    .line 295
    invoke-interface {v6, p1}, Lcom/google/android/gms/internal/ads/v9;->e(Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    monitor-exit v5

    .line 299
    goto :goto_7

    .line 300
    :cond_6
    if-nez p2, :cond_7

    .line 301
    .line 302
    const/4 p1, 0x0

    .line 303
    invoke-interface {v6, p1}, Lcom/google/android/gms/internal/ads/v9;->a(Lorg/json/JSONObject;)V

    .line 304
    .line 305
    .line 306
    monitor-exit v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 307
    goto :goto_7

    .line 308
    :cond_7
    :try_start_3
    new-instance v0, Lorg/json/JSONObject;

    .line 309
    .line 310
    invoke-direct {v0, p2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    invoke-static {}, Lcom/google/android/gms/ads/internal/util/E;->l()Z

    .line 314
    .line 315
    .line 316
    move-result p2

    .line 317
    if-eqz p2, :cond_8

    .line 318
    .line 319
    const/4 p2, 0x2

    .line 320
    invoke-virtual {v0, p2}, Lorg/json/JSONObject;->toString(I)Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object p2

    .line 324
    new-instance v1, Ljava/lang/StringBuilder;

    .line 325
    .line 326
    invoke-direct {v1, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object p1

    .line 336
    invoke-static {p1}, Lcom/google/android/gms/ads/internal/util/E;->k(Ljava/lang/String;)V

    .line 337
    .line 338
    .line 339
    goto :goto_4

    .line 340
    :catch_2
    move-exception v0

    .line 341
    move-object p1, v0

    .line 342
    goto :goto_5

    .line 343
    :cond_8
    :goto_4
    invoke-interface {v6, v0}, Lcom/google/android/gms/internal/ads/v9;->a(Lorg/json/JSONObject;)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 344
    .line 345
    .line 346
    goto :goto_6

    .line 347
    :goto_5
    :try_start_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object p1

    .line 351
    invoke-interface {v6, p1}, Lcom/google/android/gms/internal/ads/v9;->e(Ljava/lang/String;)V

    .line 352
    .line 353
    .line 354
    :goto_6
    monitor-exit v5

    .line 355
    :goto_7
    return-void

    .line 356
    :goto_8
    monitor-exit v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 357
    throw p1

    .line 358
    :pswitch_3
    sget-object p1, LA1/r;->A:LA1/r;

    .line 359
    .line 360
    iget-object v0, p1, LA1/r;->w:Lcom/google/android/gms/internal/ads/dd;

    .line 361
    .line 362
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/j9;->l:Ljava/lang/Object;

    .line 363
    .line 364
    check-cast v1, Landroid/content/Context;

    .line 365
    .line 366
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/dd;->g(Landroid/content/Context;)Z

    .line 367
    .line 368
    .line 369
    move-result v0

    .line 370
    if-nez v0, :cond_9

    .line 371
    .line 372
    goto/16 :goto_b

    .line 373
    .line 374
    :cond_9
    const-string v0, "eventName"

    .line 375
    .line 376
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    check-cast v0, Ljava/lang/String;

    .line 381
    .line 382
    const-string v2, "eventId"

    .line 383
    .line 384
    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object p2

    .line 388
    check-cast p2, Ljava/lang/String;

    .line 389
    .line 390
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 391
    .line 392
    .line 393
    move-result v2

    .line 394
    const v3, 0x170bf

    .line 395
    .line 396
    .line 397
    const/4 v4, 0x2

    .line 398
    const-string v5, "_aa"

    .line 399
    .line 400
    const-string v6, "_ac"

    .line 401
    .line 402
    const/4 v7, 0x1

    .line 403
    const-string v8, "_ai"

    .line 404
    .line 405
    if-eq v2, v3, :cond_c

    .line 406
    .line 407
    const v3, 0x170c1

    .line 408
    .line 409
    .line 410
    if-eq v2, v3, :cond_b

    .line 411
    .line 412
    const v3, 0x170c7

    .line 413
    .line 414
    .line 415
    if-eq v2, v3, :cond_a

    .line 416
    .line 417
    goto :goto_9

    .line 418
    :cond_a
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 419
    .line 420
    .line 421
    move-result v0

    .line 422
    if-eqz v0, :cond_d

    .line 423
    .line 424
    const/4 v0, 0x1

    .line 425
    goto :goto_a

    .line 426
    :cond_b
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 427
    .line 428
    .line 429
    move-result v0

    .line 430
    if-eqz v0, :cond_d

    .line 431
    .line 432
    const/4 v0, 0x0

    .line 433
    goto :goto_a

    .line 434
    :cond_c
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 435
    .line 436
    .line 437
    move-result v0

    .line 438
    if-eqz v0, :cond_d

    .line 439
    .line 440
    const/4 v0, 0x2

    .line 441
    goto :goto_a

    .line 442
    :cond_d
    :goto_9
    const/4 v0, -0x1

    .line 443
    :goto_a
    iget-object p1, p1, LA1/r;->w:Lcom/google/android/gms/internal/ads/dd;

    .line 444
    .line 445
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/j9;->m:Ljava/lang/Object;

    .line 446
    .line 447
    check-cast v2, Ljava/util/HashMap;

    .line 448
    .line 449
    if-eqz v0, :cond_10

    .line 450
    .line 451
    if-eq v0, v7, :cond_f

    .line 452
    .line 453
    if-eq v0, v4, :cond_e

    .line 454
    .line 455
    const-string p1, "logScionEvent gmsg contained unsupported eventName"

    .line 456
    .line 457
    invoke-static {p1}, LE1/k;->e(Ljava/lang/String;)V

    .line 458
    .line 459
    .line 460
    goto :goto_b

    .line 461
    :cond_e
    const/4 v0, 0x0

    .line 462
    invoke-virtual {p1, v1, v5, p2, v0}, Lcom/google/android/gms/internal/ads/dd;->l(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 463
    .line 464
    .line 465
    goto :goto_b

    .line 466
    :cond_f
    invoke-interface {v2, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 467
    .line 468
    .line 469
    move-result-object v0

    .line 470
    check-cast v0, Ljava/util/Map;

    .line 471
    .line 472
    invoke-virtual {p1, v1, p2, v0}, Lcom/google/android/gms/internal/ads/dd;->e(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;)V

    .line 473
    .line 474
    .line 475
    goto :goto_b

    .line 476
    :cond_10
    invoke-interface {v2, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 477
    .line 478
    .line 479
    move-result-object v0

    .line 480
    check-cast v0, Ljava/util/Map;

    .line 481
    .line 482
    invoke-virtual {p1, v1, p2, v0}, Lcom/google/android/gms/internal/ads/dd;->d(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;)V

    .line 483
    .line 484
    .line 485
    :goto_b
    return-void

    .line 486
    :pswitch_4
    check-cast p1, Lcom/google/android/gms/internal/ads/Ie;

    .line 487
    .line 488
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/j9;->l:Ljava/lang/Object;

    .line 489
    .line 490
    check-cast v0, Lcom/google/android/gms/internal/ads/Ri;

    .line 491
    .line 492
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/ads/l9;->b(Ljava/util/Map;Lcom/google/android/gms/internal/ads/Ri;)V

    .line 493
    .line 494
    .line 495
    const-string v0, "u"

    .line 496
    .line 497
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 498
    .line 499
    .line 500
    move-result-object p2

    .line 501
    check-cast p2, Ljava/lang/String;

    .line 502
    .line 503
    if-nez p2, :cond_11

    .line 504
    .line 505
    const-string p1, "URL missing from click GMSG."

    .line 506
    .line 507
    invoke-static {p1}, LE1/k;->h(Ljava/lang/String;)V

    .line 508
    .line 509
    .line 510
    goto :goto_c

    .line 511
    :cond_11
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/ads/l9;->a(Lcom/google/android/gms/internal/ads/Ie;Ljava/lang/String;)LW2/a;

    .line 512
    .line 513
    .line 514
    move-result-object v0

    .line 515
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Ov;->r(LW2/a;)Lcom/google/android/gms/internal/ads/Ov;

    .line 516
    .line 517
    .line 518
    move-result-object v0

    .line 519
    new-instance v1, Lcom/google/android/gms/internal/ads/k9;

    .line 520
    .line 521
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/j9;->m:Ljava/lang/Object;

    .line 522
    .line 523
    check-cast v2, Lcom/google/android/gms/internal/ads/cg;

    .line 524
    .line 525
    const/4 v3, 0x0

    .line 526
    invoke-direct {v1, v2, p2, v3}, Lcom/google/android/gms/internal/ads/k9;-><init>(Lcom/google/android/gms/internal/ads/cg;Ljava/lang/String;I)V

    .line 527
    .line 528
    .line 529
    sget-object p2, Lcom/google/android/gms/internal/ads/Bd;->a:Lcom/google/android/gms/internal/ads/Ad;

    .line 530
    .line 531
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/ads/At;->Z(LW2/a;Lcom/google/android/gms/internal/ads/Gv;Ljava/util/concurrent/Executor;)Lcom/google/android/gms/internal/ads/yv;

    .line 532
    .line 533
    .line 534
    move-result-object v0

    .line 535
    new-instance v1, Lcom/google/android/gms/internal/ads/O4;

    .line 536
    .line 537
    const/16 v2, 0xc

    .line 538
    .line 539
    invoke-direct {v1, v2, p1}, Lcom/google/android/gms/internal/ads/O4;-><init>(ILjava/lang/Object;)V

    .line 540
    .line 541
    .line 542
    new-instance p1, Lcom/google/android/gms/internal/ads/Rv;

    .line 543
    .line 544
    const/4 v2, 0x0

    .line 545
    invoke-direct {p1, v2, v0, v1}, Lcom/google/android/gms/internal/ads/Rv;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 546
    .line 547
    .line 548
    invoke-virtual {v0, p1, p2}, Lcom/google/android/gms/internal/ads/vv;->a(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 549
    .line 550
    .line 551
    :goto_c
    return-void

    .line 552
    nop

    .line 553
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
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
.end method
