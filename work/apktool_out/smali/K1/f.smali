.class public final LK1/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/Qv;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/google/android/gms/internal/ads/Mb;

.field public final synthetic m:Z

.field public final synthetic n:LK1/g;


# direct methods
.method public synthetic constructor <init>(LK1/g;Lcom/google/android/gms/internal/ads/Mb;ZI)V
    .locals 0

    .line 1
    iput p4, p0, LK1/f;->k:I

    iput-object p2, p0, LK1/f;->l:Lcom/google/android/gms/internal/ads/Mb;

    iput-boolean p3, p0, LK1/f;->m:Z

    iput-object p1, p0, LK1/f;->n:LK1/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final l(Ljava/lang/Object;)V
    .locals 8

    .line 1
    iget v0, p0, LK1/f;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/util/List;

    .line 7
    .line 8
    :try_start_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    iget-object v2, p0, LK1/f;->n:LK1/g;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    :try_start_1
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Landroid/net/Uri;

    .line 25
    .line 26
    iget-object v3, v2, LK1/g;->H:Ljava/util/ArrayList;

    .line 27
    .line 28
    iget-object v4, v2, LK1/g;->I:Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-static {v1, v3, v4}, LK1/g;->M3(Landroid/net/Uri;Ljava/util/ArrayList;Ljava/util/ArrayList;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    iget-object v0, v2, LK1/g;->D:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 39
    .line 40
    .line 41
    :cond_1
    iget-object v0, p0, LK1/f;->l:Lcom/google/android/gms/internal/ads/Mb;

    .line 42
    .line 43
    check-cast v0, Lcom/google/android/gms/internal/ads/Kb;

    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/w5;->Q()Landroid/os/Parcel;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v1, p1}, Landroid/os/Parcel;->writeTypedList(Ljava/util/List;)V

    .line 50
    .line 51
    .line 52
    const/4 v3, 0x1

    .line 53
    invoke-virtual {v0, v1, v3}, Lcom/google/android/gms/internal/ads/w5;->s2(Landroid/os/Parcel;I)V

    .line 54
    .line 55
    .line 56
    iget-boolean v0, v2, LK1/g;->y:Z

    .line 57
    .line 58
    if-nez v0, :cond_2

    .line 59
    .line 60
    iget-boolean v0, p0, LK1/f;->m:Z

    .line 61
    .line 62
    if-eqz v0, :cond_5

    .line 63
    .line 64
    :cond_2
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    :cond_3
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_5

    .line 73
    .line 74
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    check-cast v0, Landroid/net/Uri;

    .line 79
    .line 80
    iget-object v1, v2, LK1/g;->H:Ljava/util/ArrayList;

    .line 81
    .line 82
    iget-object v3, v2, LK1/g;->I:Ljava/util/ArrayList;

    .line 83
    .line 84
    invoke-static {v0, v1, v3}, LK1/g;->M3(Landroid/net/Uri;Ljava/util/ArrayList;Ljava/util/ArrayList;)Z

    .line 85
    .line 86
    .line 87
    move-result v1
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0

    .line 88
    iget-object v3, v2, LK1/g;->w:Lcom/google/android/gms/internal/ads/Nr;

    .line 89
    .line 90
    const/4 v4, 0x0

    .line 91
    if-eqz v1, :cond_4

    .line 92
    .line 93
    :try_start_2
    iget-object v1, v2, LK1/g;->G:Ljava/lang/String;

    .line 94
    .line 95
    const-string v5, "1"

    .line 96
    .line 97
    invoke-static {v0, v1, v5}, LK1/g;->N3(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-virtual {v3, v0, v4}, Lcom/google/android/gms/internal/ads/Nr;->a(Ljava/lang/String;Lcom/google/android/gms/internal/ads/yr;)V

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_4
    sget-object v1, Lcom/google/android/gms/internal/ads/u7;->J6:Lcom/google/android/gms/internal/ads/r7;

    .line 110
    .line 111
    sget-object v5, LB1/r;->d:LB1/r;

    .line 112
    .line 113
    iget-object v5, v5, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 114
    .line 115
    invoke-virtual {v5, v1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    check-cast v1, Ljava/lang/Boolean;

    .line 120
    .line 121
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    if-eqz v1, :cond_3

    .line 126
    .line 127
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-virtual {v3, v0, v4}, Lcom/google/android/gms/internal/ads/Nr;->a(Ljava/lang/String;Lcom/google/android/gms/internal/ads/yr;)V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_0

    .line 132
    .line 133
    .line 134
    goto :goto_0

    .line 135
    :catch_0
    invoke-static {}, LE1/k;->f()V

    .line 136
    .line 137
    .line 138
    :cond_5
    return-void

    .line 139
    :pswitch_0
    iget-object v0, p0, LK1/f;->n:LK1/g;

    .line 140
    .line 141
    check-cast p1, Ljava/util/ArrayList;

    .line 142
    .line 143
    :try_start_3
    iget-object v1, p0, LK1/f;->l:Lcom/google/android/gms/internal/ads/Mb;

    .line 144
    .line 145
    check-cast v1, Lcom/google/android/gms/internal/ads/Kb;

    .line 146
    .line 147
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/w5;->Q()Landroid/os/Parcel;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-virtual {v2, p1}, Landroid/os/Parcel;->writeTypedList(Ljava/util/List;)V

    .line 152
    .line 153
    .line 154
    const/4 v3, 0x1

    .line 155
    invoke-virtual {v1, v2, v3}, Lcom/google/android/gms/internal/ads/w5;->s2(Landroid/os/Parcel;I)V

    .line 156
    .line 157
    .line 158
    iget-boolean v1, v0, LK1/g;->x:Z

    .line 159
    .line 160
    if-nez v1, :cond_6

    .line 161
    .line 162
    iget-boolean v1, p0, LK1/f;->m:Z

    .line 163
    .line 164
    if-eqz v1, :cond_9

    .line 165
    .line 166
    :cond_6
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    const/4 v2, 0x0

    .line 171
    :cond_7
    :goto_1
    if-ge v2, v1, :cond_9

    .line 172
    .line 173
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v3

    .line 177
    add-int/lit8 v2, v2, 0x1

    .line 178
    .line 179
    check-cast v3, Landroid/net/Uri;

    .line 180
    .line 181
    iget-object v4, v0, LK1/g;->J:Ljava/util/ArrayList;

    .line 182
    .line 183
    iget-object v5, v0, LK1/g;->K:Ljava/util/ArrayList;

    .line 184
    .line 185
    invoke-static {v3, v4, v5}, LK1/g;->M3(Landroid/net/Uri;Ljava/util/ArrayList;Ljava/util/ArrayList;)Z

    .line 186
    .line 187
    .line 188
    move-result v4
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_1

    .line 189
    iget-object v5, v0, LK1/g;->w:Lcom/google/android/gms/internal/ads/Nr;

    .line 190
    .line 191
    const/4 v6, 0x0

    .line 192
    if-eqz v4, :cond_8

    .line 193
    .line 194
    :try_start_4
    iget-object v4, v0, LK1/g;->G:Ljava/lang/String;

    .line 195
    .line 196
    const-string v7, "1"

    .line 197
    .line 198
    invoke-static {v3, v4, v7}, LK1/g;->N3(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 199
    .line 200
    .line 201
    move-result-object v3

    .line 202
    invoke-virtual {v3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v3

    .line 206
    invoke-virtual {v5, v3, v6}, Lcom/google/android/gms/internal/ads/Nr;->a(Ljava/lang/String;Lcom/google/android/gms/internal/ads/yr;)V

    .line 207
    .line 208
    .line 209
    goto :goto_1

    .line 210
    :cond_8
    sget-object v4, Lcom/google/android/gms/internal/ads/u7;->J6:Lcom/google/android/gms/internal/ads/r7;

    .line 211
    .line 212
    sget-object v7, LB1/r;->d:LB1/r;

    .line 213
    .line 214
    iget-object v7, v7, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 215
    .line 216
    invoke-virtual {v7, v4}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v4

    .line 220
    check-cast v4, Ljava/lang/Boolean;

    .line 221
    .line 222
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 223
    .line 224
    .line 225
    move-result v4

    .line 226
    if-eqz v4, :cond_7

    .line 227
    .line 228
    invoke-virtual {v3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v3

    .line 232
    invoke-virtual {v5, v3, v6}, Lcom/google/android/gms/internal/ads/Nr;->a(Ljava/lang/String;Lcom/google/android/gms/internal/ads/yr;)V
    :try_end_4
    .catch Landroid/os/RemoteException; {:try_start_4 .. :try_end_4} :catch_1

    .line 233
    .line 234
    .line 235
    goto :goto_1

    .line 236
    :catch_1
    invoke-static {}, LE1/k;->f()V

    .line 237
    .line 238
    .line 239
    :cond_9
    return-void

    .line 240
    nop

    .line 241
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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

.method public final w(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget v0, p0, LK1/f;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "Internal error: "

    .line 7
    .line 8
    :try_start_0
    iget-object v1, p0, LK1/f;->l:Lcom/google/android/gms/internal/ads/Mb;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    new-instance v2, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast v1, Lcom/google/android/gms/internal/ads/Kb;

    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/w5;->Q()Landroid/os/Parcel;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0, p1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const/4 p1, 0x2

    .line 36
    invoke-virtual {v1, v0, p1}, Lcom/google/android/gms/internal/ads/w5;->s2(Landroid/os/Parcel;I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catch_0
    invoke-static {}, LE1/k;->f()V

    .line 41
    .line 42
    .line 43
    :goto_0
    return-void

    .line 44
    :pswitch_0
    const-string v0, "Internal error: "

    .line 45
    .line 46
    :try_start_1
    iget-object v1, p0, LK1/f;->l:Lcom/google/android/gms/internal/ads/Mb;

    .line 47
    .line 48
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    new-instance v2, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    check-cast v1, Lcom/google/android/gms/internal/ads/Kb;

    .line 65
    .line 66
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/w5;->Q()Landroid/os/Parcel;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0, p1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    const/4 p1, 0x2

    .line 74
    invoke-virtual {v1, v0, p1}, Lcom/google/android/gms/internal/ads/w5;->s2(Landroid/os/Parcel;I)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :catch_1
    invoke-static {}, LE1/k;->f()V

    .line 79
    .line 80
    .line 81
    :goto_1
    return-void

    .line 82
    nop

    .line 83
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
