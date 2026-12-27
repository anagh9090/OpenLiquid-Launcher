.class public final synthetic Lcom/google/android/gms/internal/ads/ch;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/jr;
.implements Lcom/google/android/gms/internal/ads/Qv;


# instance fields
.field public final synthetic k:Lcom/google/android/gms/internal/ads/fh;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/fh;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ch;->k:Lcom/google/android/gms/internal/ads/fh;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public k(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, Lcom/google/android/gms/internal/ads/Eq;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ch;->k:Lcom/google/android/gms/internal/ads/fh;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/fh;->d:Lcom/google/android/gms/internal/ads/Nf;

    .line 6
    .line 7
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/Eq;->b:Lq3/b;

    .line 8
    .line 9
    iget-object v1, v1, Lq3/b;->m:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v1, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/4 v3, 0x0

    .line 18
    :cond_0
    :goto_0
    if-ge v3, v2, :cond_6

    .line 19
    .line 20
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    add-int/lit8 v3, v3, 0x1

    .line 25
    .line 26
    check-cast v4, Lcom/google/android/gms/internal/ads/Dq;

    .line 27
    .line 28
    iget-object v5, v4, Lcom/google/android/gms/internal/ads/Dq;->a:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v6, v0, Lcom/google/android/gms/internal/ads/Nf;->a:Ljava/util/Map;

    .line 31
    .line 32
    invoke-interface {v6, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    iget-object v7, v4, Lcom/google/android/gms/internal/ads/Dq;->a:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v4, v4, Lcom/google/android/gms/internal/ads/Dq;->b:Lorg/json/JSONObject;

    .line 39
    .line 40
    if-eqz v5, :cond_3

    .line 41
    .line 42
    invoke-interface {v6, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    check-cast v5, Lcom/google/android/gms/internal/ads/Wf;

    .line 47
    .line 48
    iget v6, v5, Lcom/google/android/gms/internal/ads/Wf;->a:I

    .line 49
    .line 50
    packed-switch v6, :pswitch_data_0

    .line 51
    .line 52
    .line 53
    const-string v6, "timestamp"

    .line 54
    .line 55
    invoke-virtual {v4, v6}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;)J

    .line 56
    .line 57
    .line 58
    move-result-wide v6

    .line 59
    const-string v8, "npa_reset"

    .line 60
    .line 61
    invoke-virtual {v4, v8}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    move-result v8

    .line 65
    if-eqz v8, :cond_1

    .line 66
    .line 67
    const/4 v4, -0x1

    .line 68
    goto :goto_1

    .line 69
    :cond_1
    const-string v8, "npa"

    .line 70
    .line 71
    invoke-virtual {v4, v8}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    :goto_1
    iget-object v5, v5, Lcom/google/android/gms/internal/ads/Wf;->b:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v5, Lcom/google/android/gms/internal/ads/oj;

    .line 78
    .line 79
    iget-object v5, v5, Lcom/google/android/gms/internal/ads/oj;->m:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v5, Lcom/google/android/gms/internal/ads/Xc;

    .line 82
    .line 83
    invoke-virtual {v5, v4, v6, v7}, Lcom/google/android/gms/internal/ads/Xc;->a(IJ)V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :pswitch_0
    if-eqz v4, :cond_0

    .line 88
    .line 89
    sget-object v6, Lcom/google/android/gms/internal/ads/u7;->o8:Lcom/google/android/gms/internal/ads/r7;

    .line 90
    .line 91
    sget-object v7, LB1/r;->d:LB1/r;

    .line 92
    .line 93
    iget-object v7, v7, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 94
    .line 95
    invoke-virtual {v7, v6}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    check-cast v6, Ljava/lang/Boolean;

    .line 100
    .line 101
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 102
    .line 103
    .line 104
    move-result v6

    .line 105
    if-nez v6, :cond_2

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_2
    iget-object v5, v5, Lcom/google/android/gms/internal/ads/Wf;->b:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v5, Lcom/google/android/gms/internal/ads/Pl;

    .line 111
    .line 112
    monitor-enter v5

    .line 113
    :try_start_0
    iput-object v4, v5, Lcom/google/android/gms/internal/ads/Pl;->p:Lorg/json/JSONObject;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 114
    .line 115
    monitor-exit v5

    .line 116
    goto :goto_0

    .line 117
    :catchall_0
    move-exception p1

    .line 118
    :try_start_1
    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 119
    throw p1

    .line 120
    :cond_3
    iget-object v5, v0, Lcom/google/android/gms/internal/ads/Nf;->b:Ljava/util/Map;

    .line 121
    .line 122
    invoke-interface {v5, v7}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v6

    .line 126
    if-eqz v6, :cond_0

    .line 127
    .line 128
    invoke-interface {v5, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    check-cast v5, Lcom/google/android/gms/internal/ads/Of;

    .line 133
    .line 134
    new-instance v6, Ljava/util/HashMap;

    .line 135
    .line 136
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v4}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    .line 140
    .line 141
    .line 142
    move-result-object v7

    .line 143
    :cond_4
    :goto_2
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 144
    .line 145
    .line 146
    move-result v8

    .line 147
    if-eqz v8, :cond_5

    .line 148
    .line 149
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v8

    .line 153
    check-cast v8, Ljava/lang/String;

    .line 154
    .line 155
    invoke-virtual {v4, v8}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v9

    .line 159
    if-eqz v9, :cond_4

    .line 160
    .line 161
    invoke-virtual {v6, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_5
    invoke-interface {v5, v6}, Lcom/google/android/gms/internal/ads/Of;->a(Ljava/util/HashMap;)V

    .line 166
    .line 167
    .line 168
    goto/16 :goto_0

    .line 169
    .line 170
    :cond_6
    return-object p1

    .line 171
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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

.method public bridge synthetic l(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/ch;->k:Lcom/google/android/gms/internal/ads/fh;

    .line 4
    .line 5
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/fh;->f:Lcom/google/android/gms/internal/ads/ui;

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-virtual {p1, v0}, Lcom/google/android/gms/internal/ads/ui;->l(Z)V

    .line 9
    .line 10
    .line 11
    return-void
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
.end method

.method public w(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/ch;->k:Lcom/google/android/gms/internal/ads/fh;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/fh;->f:Lcom/google/android/gms/internal/ads/ui;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, v0}, Lcom/google/android/gms/internal/ads/ui;->l(Z)V

    .line 7
    .line 8
    .line 9
    return-void
    .line 10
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
.end method
