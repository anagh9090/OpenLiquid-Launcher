.class public final synthetic Lcom/google/android/gms/internal/ads/Jf;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/google/android/gms/internal/ads/Kf;

.field public final synthetic m:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/Kf;Ljava/lang/Runnable;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/google/android/gms/internal/ads/Jf;->k:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Jf;->l:Lcom/google/android/gms/internal/ads/Kf;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/Jf;->m:Ljava/lang/Runnable;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/Jf;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Jf;->l:Lcom/google/android/gms/internal/ads/Kf;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    const-string v1, "Adapters must be initialized on the main thread."

    .line 12
    .line 13
    invoke-static {v1}, LW1/w;->b(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v1, LA1/r;->A:LA1/r;

    .line 17
    .line 18
    iget-object v1, v1, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/wd;->d()Lcom/google/android/gms/ads/internal/util/H;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Lcom/google/android/gms/ads/internal/util/H;->y()Lcom/google/android/gms/internal/ads/sd;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object v1, v1, Lcom/google/android/gms/internal/ads/sd;->c:Ljava/util/HashMap;

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/util/HashMap;->isEmpty()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_0

    .line 35
    .line 36
    goto/16 :goto_3

    .line 37
    .line 38
    :cond_0
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/Jf;->m:Ljava/lang/Runnable;

    .line 39
    .line 40
    const/4 v3, 0x5

    .line 41
    if-eqz v2, :cond_1

    .line 42
    .line 43
    :try_start_0
    invoke-interface {v2}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    invoke-static {v3}, LE1/k;->j(I)Z

    .line 48
    .line 49
    .line 50
    goto/16 :goto_3

    .line 51
    .line 52
    :cond_1
    :goto_0
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/Kf;->m:Lcom/google/android/gms/internal/ads/Yk;

    .line 53
    .line 54
    iget-object v2, v2, Lcom/google/android/gms/internal/ads/Yk;->a:Lcom/google/android/gms/internal/ads/Qq;

    .line 55
    .line 56
    iget-object v2, v2, Lcom/google/android/gms/internal/ads/Qq;->n:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v2, Ljava/util/concurrent/atomic/AtomicReference;

    .line 59
    .line 60
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    check-cast v2, Lcom/google/android/gms/internal/ads/Aa;

    .line 65
    .line 66
    if-eqz v2, :cond_8

    .line 67
    .line 68
    new-instance v2, Ljava/util/HashMap;

    .line 69
    .line 70
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    if-eqz v4, :cond_6

    .line 86
    .line 87
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    check-cast v4, Lcom/google/android/gms/internal/ads/xa;

    .line 92
    .line 93
    iget-object v4, v4, Lcom/google/android/gms/internal/ads/xa;->a:Ljava/util/List;

    .line 94
    .line 95
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    :cond_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    if-eqz v5, :cond_2

    .line 104
    .line 105
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    check-cast v5, Lcom/google/android/gms/internal/ads/wa;

    .line 110
    .line 111
    iget-object v6, v5, Lcom/google/android/gms/internal/ads/wa;->b:Ljava/lang/String;

    .line 112
    .line 113
    iget-object v5, v5, Lcom/google/android/gms/internal/ads/wa;->a:Ljava/util/List;

    .line 114
    .line 115
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    :cond_4
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 120
    .line 121
    .line 122
    move-result v7

    .line 123
    if-eqz v7, :cond_3

    .line 124
    .line 125
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v7

    .line 129
    check-cast v7, Ljava/lang/String;

    .line 130
    .line 131
    invoke-virtual {v2, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v8

    .line 135
    if-nez v8, :cond_5

    .line 136
    .line 137
    new-instance v8, Ljava/util/ArrayList;

    .line 138
    .line 139
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v2, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    :cond_5
    if-eqz v6, :cond_4

    .line 146
    .line 147
    invoke-virtual {v2, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v7

    .line 151
    check-cast v7, Ljava/util/List;

    .line 152
    .line 153
    invoke-interface {v7, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_6
    new-instance v1, Lorg/json/JSONObject;

    .line 158
    .line 159
    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v2}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    :cond_7
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 171
    .line 172
    .line 173
    move-result v4

    .line 174
    if-eqz v4, :cond_8

    .line 175
    .line 176
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v4

    .line 180
    check-cast v4, Ljava/util/Map$Entry;

    .line 181
    .line 182
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v5

    .line 186
    check-cast v5, Ljava/lang/String;

    .line 187
    .line 188
    :try_start_1
    iget-object v6, v0, Lcom/google/android/gms/internal/ads/Kf;->n:Lcom/google/android/gms/internal/ads/gn;

    .line 189
    .line 190
    invoke-interface {v6, v5, v1}, Lcom/google/android/gms/internal/ads/gn;->a(Ljava/lang/String;Lorg/json/JSONObject;)Lcom/google/android/gms/internal/ads/hn;

    .line 191
    .line 192
    .line 193
    move-result-object v6

    .line 194
    if-eqz v6, :cond_7

    .line 195
    .line 196
    iget-object v7, v6, Lcom/google/android/gms/internal/ads/hn;->b:Ljava/lang/Object;

    .line 197
    .line 198
    check-cast v7, Lcom/google/android/gms/internal/ads/Rq;

    .line 199
    .line 200
    invoke-virtual {v7}, Lcom/google/android/gms/internal/ads/Rq;->a()Z

    .line 201
    .line 202
    .line 203
    move-result v8
    :try_end_1
    .catch Lcom/google/android/gms/internal/ads/Kq; {:try_start_1 .. :try_end_1} :catch_0

    .line 204
    iget-object v7, v7, Lcom/google/android/gms/internal/ads/Rq;->a:Lcom/google/android/gms/internal/ads/Ca;

    .line 205
    .line 206
    if-nez v8, :cond_7

    .line 207
    .line 208
    :try_start_2
    invoke-interface {v7}, Lcom/google/android/gms/internal/ads/Ca;->G()Z

    .line 209
    .line 210
    .line 211
    move-result v8
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 212
    if-eqz v8, :cond_7

    .line 213
    .line 214
    :try_start_3
    iget-object v6, v6, Lcom/google/android/gms/internal/ads/hn;->c:Lcom/google/android/gms/internal/ads/x5;

    .line 215
    .line 216
    check-cast v6, Lcom/google/android/gms/internal/ads/Cn;

    .line 217
    .line 218
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v4

    .line 222
    check-cast v4, Ljava/util/List;

    .line 223
    .line 224
    iget-object v8, v0, Lcom/google/android/gms/internal/ads/Kf;->k:Landroid/content/Context;
    :try_end_3
    .catch Lcom/google/android/gms/internal/ads/Kq; {:try_start_3 .. :try_end_3} :catch_0

    .line 225
    .line 226
    :try_start_4
    new-instance v9, Ld2/b;

    .line 227
    .line 228
    invoke-direct {v9, v8}, Ld2/b;-><init>(Ljava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    invoke-interface {v7, v9, v6, v4}, Lcom/google/android/gms/internal/ads/Ca;->C3(Ld2/a;Lcom/google/android/gms/internal/ads/xc;Ljava/util/List;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 232
    .line 233
    .line 234
    :try_start_5
    new-instance v4, Ljava/lang/StringBuilder;

    .line 235
    .line 236
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 237
    .line 238
    .line 239
    const-string v6, "Initialized rewarded video mediation adapter "

    .line 240
    .line 241
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v4

    .line 251
    invoke-static {v4}, LE1/k;->d(Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    goto :goto_2

    .line 255
    :catchall_1
    move-exception v4

    .line 256
    new-instance v5, Lcom/google/android/gms/internal/ads/Kq;

    .line 257
    .line 258
    invoke-direct {v5, v4}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 259
    .line 260
    .line 261
    throw v5

    .line 262
    :catchall_2
    move-exception v4

    .line 263
    new-instance v5, Lcom/google/android/gms/internal/ads/Kq;

    .line 264
    .line 265
    invoke-direct {v5, v4}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 266
    .line 267
    .line 268
    throw v5
    :try_end_5
    .catch Lcom/google/android/gms/internal/ads/Kq; {:try_start_5 .. :try_end_5} :catch_0

    .line 269
    :catch_0
    invoke-static {v3}, LE1/k;->j(I)Z

    .line 270
    .line 271
    .line 272
    goto :goto_2

    .line 273
    :cond_8
    :goto_3
    return-void

    .line 274
    :pswitch_0
    sget-object v0, Lcom/google/android/gms/internal/ads/Bd;->e:Lcom/google/android/gms/internal/ads/Ad;

    .line 275
    .line 276
    new-instance v1, Lcom/google/android/gms/internal/ads/Jf;

    .line 277
    .line 278
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/Jf;->l:Lcom/google/android/gms/internal/ads/Kf;

    .line 279
    .line 280
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/Jf;->m:Ljava/lang/Runnable;

    .line 281
    .line 282
    const/4 v4, 0x1

    .line 283
    invoke-direct {v1, v2, v3, v4}, Lcom/google/android/gms/internal/ads/Jf;-><init>(Lcom/google/android/gms/internal/ads/Kf;Ljava/lang/Runnable;I)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/Ad;->execute(Ljava/lang/Runnable;)V

    .line 287
    .line 288
    .line 289
    return-void

    .line 290
    nop

    .line 291
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
