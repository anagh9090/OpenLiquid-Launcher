.class public final synthetic Lcom/google/android/gms/internal/ads/Bl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:J

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;

.field public final synthetic o:Ljava/lang/Object;

.field public final synthetic p:Ljava/lang/Object;

.field public final synthetic q:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JLjava/lang/Object;I)V
    .locals 0

    .line 1
    iput p8, p0, Lcom/google/android/gms/internal/ads/Bl;->k:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Bl;->m:Ljava/lang/Object;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/Bl;->n:Ljava/lang/Object;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/Bl;->o:Ljava/lang/Object;

    iput-object p4, p0, Lcom/google/android/gms/internal/ads/Bl;->p:Ljava/lang/Object;

    iput-wide p5, p0, Lcom/google/android/gms/internal/ads/Bl;->l:J

    iput-object p7, p0, Lcom/google/android/gms/internal/ads/Bl;->q:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/Bl;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Bl;->o:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Landroid/content/ContentValues;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/Bl;->m:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v2, Landroid/content/ContentResolver;

    .line 14
    .line 15
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/Bl;->n:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v3, Landroid/net/Uri;

    .line 18
    .line 19
    invoke-virtual {v2, v3, v0, v1, v1}, Landroid/content/ContentResolver;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    iget-wide v0, p0, Lcom/google/android/gms/internal/ads/Bl;->l:J

    .line 23
    .line 24
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/Bl;->q:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v2, [Ljava/lang/StackTraceElement;

    .line 27
    .line 28
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/Bl;->p:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v3, Lcom/anagh/openliquid/internal/i1;

    .line 31
    .line 32
    invoke-static {v0, v1, v3, v2}, Lcom/anagh/openliquid/internal/LauncherModel;->F(JLcom/anagh/openliquid/internal/i1;[Ljava/lang/StackTraceElement;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :pswitch_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Bl;->m:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v0, Lcom/google/android/gms/internal/ads/El;

    .line 39
    .line 40
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/Bl;->n:Ljava/lang/Object;

    .line 41
    .line 42
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/Bl;->o:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v2, Lcom/google/android/gms/internal/ads/Cd;

    .line 45
    .line 46
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/Bl;->p:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v3, Ljava/lang/String;

    .line 49
    .line 50
    iget-wide v4, p0, Lcom/google/android/gms/internal/ads/Bl;->l:J

    .line 51
    .line 52
    iget-object v6, p0, Lcom/google/android/gms/internal/ads/Bl;->q:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v6, Lcom/google/android/gms/internal/ads/ur;

    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    monitor-enter v1

    .line 60
    :try_start_0
    iget-object v7, v2, Lcom/google/android/gms/internal/ads/Cd;->k:Lcom/google/android/gms/internal/ads/bw;

    .line 61
    .line 62
    invoke-virtual {v7}, Lcom/google/android/gms/internal/ads/vv;->isDone()Z

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    if-nez v7, :cond_0

    .line 67
    .line 68
    const-string v7, "Timeout."

    .line 69
    .line 70
    sget-object v8, LA1/r;->A:LA1/r;

    .line 71
    .line 72
    iget-object v8, v8, LA1/r;->j:La2/a;

    .line 73
    .line 74
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 78
    .line 79
    .line 80
    move-result-wide v8

    .line 81
    sub-long/2addr v8, v4

    .line 82
    long-to-int v4, v8

    .line 83
    const/4 v5, 0x0

    .line 84
    invoke-virtual {v0, v3, v4, v7, v5}, Lcom/google/android/gms/internal/ads/El;->d(Ljava/lang/String;ILjava/lang/String;Z)V

    .line 85
    .line 86
    .line 87
    iget-object v4, v0, Lcom/google/android/gms/internal/ads/El;->l:Lcom/google/android/gms/internal/ads/ol;

    .line 88
    .line 89
    const-string v7, "timeout"

    .line 90
    .line 91
    invoke-virtual {v4, v3, v7}, Lcom/google/android/gms/internal/ads/ol;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    iget-object v4, v0, Lcom/google/android/gms/internal/ads/El;->o:Lcom/google/android/gms/internal/ads/Fi;

    .line 95
    .line 96
    const-string v7, "timeout"

    .line 97
    .line 98
    invoke-virtual {v4, v3, v7}, Lcom/google/android/gms/internal/ads/Fi;->j(Ljava/lang/String;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/El;->p:Lcom/google/android/gms/internal/ads/zr;

    .line 102
    .line 103
    const-string v3, "Timeout"

    .line 104
    .line 105
    invoke-interface {v6, v3}, Lcom/google/android/gms/internal/ads/ur;->B(Ljava/lang/String;)Lcom/google/android/gms/internal/ads/ur;

    .line 106
    .line 107
    .line 108
    invoke-interface {v6, v5}, Lcom/google/android/gms/internal/ads/ur;->g(Z)Lcom/google/android/gms/internal/ads/ur;

    .line 109
    .line 110
    .line 111
    invoke-interface {v6}, Lcom/google/android/gms/internal/ads/ur;->o()Lcom/google/android/gms/internal/ads/wr;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    invoke-virtual {v0, v3}, Lcom/google/android/gms/internal/ads/zr;->b(Lcom/google/android/gms/internal/ads/wr;)V

    .line 116
    .line 117
    .line 118
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 119
    .line 120
    invoke-virtual {v2, v0}, Lcom/google/android/gms/internal/ads/Cd;->b(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    goto :goto_0

    .line 124
    :catchall_0
    move-exception v0

    .line 125
    goto :goto_1

    .line 126
    :cond_0
    :goto_0
    monitor-exit v1

    .line 127
    return-void

    .line 128
    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 129
    throw v0

    .line 130
    nop

    .line 131
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
