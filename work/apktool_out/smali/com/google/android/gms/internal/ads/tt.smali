.class public final synthetic Lcom/google/android/gms/internal/ads/tt;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/google/android/gms/internal/ads/Sb;

.field public final synthetic m:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/Sb;Ljava/lang/Runnable;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/google/android/gms/internal/ads/tt;->k:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/tt;->l:Lcom/google/android/gms/internal/ads/Sb;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/tt;->m:Ljava/lang/Runnable;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget v2, p0, Lcom/google/android/gms/internal/ads/tt;->k:I

    .line 4
    .line 5
    packed-switch v2, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/tt;->l:Lcom/google/android/gms/internal/ads/Sb;

    .line 9
    .line 10
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/tt;->m:Ljava/lang/Runnable;

    .line 11
    .line 12
    iget-object v4, v2, Lcom/google/android/gms/internal/ads/Sb;->t:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v4, Lcom/google/android/gms/internal/ads/ht;

    .line 15
    .line 16
    if-nez v4, :cond_0

    .line 17
    .line 18
    iget-boolean v4, v2, Lcom/google/android/gms/internal/ads/Sb;->l:Z

    .line 19
    .line 20
    if-nez v4, :cond_0

    .line 21
    .line 22
    iget-object v4, v2, Lcom/google/android/gms/internal/ads/Sb;->n:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v4, Lcom/google/android/gms/internal/ads/Gw;

    .line 25
    .line 26
    new-array v5, v1, [Ljava/lang/Object;

    .line 27
    .line 28
    const-string v6, "Initiate binding to the service."

    .line 29
    .line 30
    invoke-virtual {v4, v6, v5}, Lcom/google/android/gms/internal/ads/Gw;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object v4, v2, Lcom/google/android/gms/internal/ads/Sb;->o:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v4, Ljava/util/ArrayList;

    .line 36
    .line 37
    monitor-enter v4

    .line 38
    :try_start_0
    iget-object v5, v2, Lcom/google/android/gms/internal/ads/Sb;->o:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v5, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    monitor-exit v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 46
    new-instance v3, Lcom/google/android/gms/internal/ads/ut;

    .line 47
    .line 48
    invoke-direct {v3, v2}, Lcom/google/android/gms/internal/ads/ut;-><init>(Lcom/google/android/gms/internal/ads/Sb;)V

    .line 49
    .line 50
    .line 51
    iput-object v3, v2, Lcom/google/android/gms/internal/ads/Sb;->s:Ljava/lang/Object;

    .line 52
    .line 53
    iput-boolean v0, v2, Lcom/google/android/gms/internal/ads/Sb;->l:Z

    .line 54
    .line 55
    iget-object v4, v2, Lcom/google/android/gms/internal/ads/Sb;->k:Landroid/content/Context;

    .line 56
    .line 57
    iget-object v5, v2, Lcom/google/android/gms/internal/ads/Sb;->p:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v5, Landroid/content/Intent;

    .line 60
    .line 61
    invoke-virtual {v4, v5, v3, v0}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_2

    .line 66
    .line 67
    iget-object v0, v2, Lcom/google/android/gms/internal/ads/Sb;->n:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v0, Lcom/google/android/gms/internal/ads/Gw;

    .line 70
    .line 71
    new-array v3, v1, [Ljava/lang/Object;

    .line 72
    .line 73
    const-string v4, "Failed to bind to the service."

    .line 74
    .line 75
    invoke-virtual {v0, v4, v3}, Lcom/google/android/gms/internal/ads/Gw;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    iput-boolean v1, v2, Lcom/google/android/gms/internal/ads/Sb;->l:Z

    .line 79
    .line 80
    iget-object v0, v2, Lcom/google/android/gms/internal/ads/Sb;->o:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v0, Ljava/util/ArrayList;

    .line 83
    .line 84
    monitor-enter v0

    .line 85
    :try_start_1
    iget-object v1, v2, Lcom/google/android/gms/internal/ads/Sb;->o:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v1, Ljava/util/ArrayList;

    .line 88
    .line 89
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 90
    .line 91
    .line 92
    monitor-exit v0

    .line 93
    goto :goto_0

    .line 94
    :catchall_0
    move-exception v1

    .line 95
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 96
    throw v1

    .line 97
    :catchall_1
    move-exception v0

    .line 98
    :try_start_2
    monitor-exit v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 99
    throw v0

    .line 100
    :cond_0
    iget-boolean v0, v2, Lcom/google/android/gms/internal/ads/Sb;->l:Z

    .line 101
    .line 102
    if-eqz v0, :cond_1

    .line 103
    .line 104
    iget-object v0, v2, Lcom/google/android/gms/internal/ads/Sb;->n:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast v0, Lcom/google/android/gms/internal/ads/Gw;

    .line 107
    .line 108
    new-array v1, v1, [Ljava/lang/Object;

    .line 109
    .line 110
    const-string v4, "Waiting to bind to the service."

    .line 111
    .line 112
    invoke-virtual {v0, v4, v1}, Lcom/google/android/gms/internal/ads/Gw;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    iget-object v0, v2, Lcom/google/android/gms/internal/ads/Sb;->o:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v0, Ljava/util/ArrayList;

    .line 118
    .line 119
    monitor-enter v0

    .line 120
    :try_start_3
    iget-object v1, v2, Lcom/google/android/gms/internal/ads/Sb;->o:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast v1, Ljava/util/ArrayList;

    .line 123
    .line 124
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    monitor-exit v0

    .line 128
    goto :goto_0

    .line 129
    :catchall_2
    move-exception v1

    .line 130
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 131
    throw v1

    .line 132
    :cond_1
    invoke-interface {v3}, Ljava/lang/Runnable;->run()V

    .line 133
    .line 134
    .line 135
    :cond_2
    :goto_0
    return-void

    .line 136
    :pswitch_0
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/tt;->m:Ljava/lang/Runnable;

    .line 137
    .line 138
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/tt;->l:Lcom/google/android/gms/internal/ads/Sb;

    .line 139
    .line 140
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    .line 142
    .line 143
    :try_start_4
    invoke-interface {v2}, Ljava/lang/Runnable;->run()V
    :try_end_4
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_0

    .line 144
    .line 145
    .line 146
    goto :goto_1

    .line 147
    :catch_0
    move-exception v2

    .line 148
    new-array v0, v0, [Ljava/lang/Object;

    .line 149
    .line 150
    aput-object v2, v0, v1

    .line 151
    .line 152
    const-string v1, "error caused by "

    .line 153
    .line 154
    iget-object v2, v3, Lcom/google/android/gms/internal/ads/Sb;->n:Ljava/lang/Object;

    .line 155
    .line 156
    check-cast v2, Lcom/google/android/gms/internal/ads/Gw;

    .line 157
    .line 158
    invoke-virtual {v2, v1, v0}, Lcom/google/android/gms/internal/ads/Gw;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    :goto_1
    return-void

    .line 162
    nop

    .line 163
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
