.class public final LK1/r;
.super LM1/a;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput p1, p0, LK1/r;->a:I

    iput-object p3, p0, LK1/r;->b:Ljava/lang/String;

    iput-object p2, p0, LK1/r;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LK1/r;->b:Ljava/lang/String;

    .line 3
    .line 4
    iget-object v2, p0, LK1/r;->c:Ljava/lang/Object;

    .line 5
    .line 6
    iget v3, p0, LK1/r;->a:I

    .line 7
    .line 8
    packed-switch v3, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v3, "Failed to generate query info for Custom Tab error: "

    .line 16
    .line 17
    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, LE1/k;->h(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :try_start_0
    check-cast v2, Lcom/google/android/gms/internal/ads/k;

    .line 25
    .line 26
    iget-object v0, v2, Lcom/google/android/gms/internal/ads/k;->g:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, Lm3/d;

    .line 29
    .line 30
    invoke-virtual {v2, v1, p1}, Lcom/google/android/gms/internal/ads/k;->h(Ljava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {v0, p1}, Lm3/d;->e(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catch_0
    invoke-static {}, LE1/k;->f()V

    .line 43
    .line 44
    .line 45
    :goto_0
    return-void

    .line 46
    :pswitch_0
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    const-string v4, "Failed to generate query info for the tagging library, error: "

    .line 51
    .line 52
    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-static {v3}, LE1/k;->h(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    sget-object v4, Lcom/google/android/gms/internal/ads/a8;->a:Lcom/google/android/gms/internal/ads/O3;

    .line 64
    .line 65
    invoke-virtual {v4}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    check-cast v5, Ljava/lang/Boolean;

    .line 70
    .line 71
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    if-eqz v5, :cond_0

    .line 76
    .line 77
    sget-object v5, Lcom/google/android/gms/internal/ads/u7;->V8:Lcom/google/android/gms/internal/ads/r7;

    .line 78
    .line 79
    sget-object v6, LB1/r;->d:LB1/r;

    .line 80
    .line 81
    iget-object v6, v6, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 82
    .line 83
    invoke-virtual {v6, v5}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    check-cast v5, Ljava/lang/Long;

    .line 88
    .line 89
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 90
    .line 91
    .line 92
    move-result-wide v5

    .line 93
    goto :goto_1

    .line 94
    :cond_0
    const-wide/16 v5, 0x0

    .line 95
    .line 96
    :goto_1
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    const/4 v6, 0x3

    .line 101
    new-array v6, v6, [Ljava/lang/Object;

    .line 102
    .line 103
    aput-object v1, v6, v0

    .line 104
    .line 105
    const/4 v1, 0x1

    .line 106
    aput-object p1, v6, v1

    .line 107
    .line 108
    const/4 p1, 0x2

    .line 109
    aput-object v5, v6, p1

    .line 110
    .line 111
    const-string p1, "window.postMessage({\'paw_id\': \'%1$s\', \'error\': \'%2$s\', \'sdk_ttl_ms\': %3$d}, \'*\');"

    .line 112
    .line 113
    invoke-static {v3, p1, v6}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {v4}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    check-cast v1, Ljava/lang/Boolean;

    .line 122
    .line 123
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    check-cast v2, LK1/a;

    .line 128
    .line 129
    if-eqz v1, :cond_1

    .line 130
    .line 131
    :try_start_1
    iget-object v1, v2, LK1/a;->h:Lcom/google/android/gms/internal/ads/Ad;

    .line 132
    .line 133
    new-instance v2, LK1/q;

    .line 134
    .line 135
    invoke-direct {v2, p0, p1, v0}, LK1/q;-><init>(LK1/r;Ljava/lang/String;I)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/Ad;->execute(Ljava/lang/Runnable;)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    .line 139
    .line 140
    .line 141
    goto :goto_2

    .line 142
    :catch_1
    move-exception p1

    .line 143
    sget-object v0, LA1/r;->A:LA1/r;

    .line 144
    .line 145
    iget-object v0, v0, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 146
    .line 147
    const-string v1, "TaggingLibraryJsInterface.getQueryInfo.onFailure"

    .line 148
    .line 149
    invoke-virtual {v0, v1, p1}, Lcom/google/android/gms/internal/ads/wd;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 150
    .line 151
    .line 152
    goto :goto_2

    .line 153
    :cond_1
    const/4 v0, 0x0

    .line 154
    iget-object v1, v2, LK1/a;->b:Landroid/webkit/WebView;

    .line 155
    .line 156
    invoke-virtual {v1, p1, v0}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 157
    .line 158
    .line 159
    :goto_2
    return-void

    .line 160
    nop

    .line 161
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
.end method

.method public final b(LI0/j;)V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LK1/r;->b:Ljava/lang/String;

    .line 3
    .line 4
    iget-object v2, p0, LK1/r;->c:Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v3, 0x1

    .line 7
    iget v4, p0, LK1/r;->a:I

    .line 8
    .line 9
    packed-switch v4, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    iget-object p1, p1, LI0/j;->l:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p1, LB1/G0;

    .line 15
    .line 16
    iget-object p1, p1, LB1/G0;->a:Ljava/lang/String;

    .line 17
    .line 18
    :try_start_0
    check-cast v2, Lcom/google/android/gms/internal/ads/k;

    .line 19
    .line 20
    iget-object v0, v2, Lcom/google/android/gms/internal/ads/k;->g:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, Lm3/d;

    .line 23
    .line 24
    invoke-virtual {v2, v1, p1}, Lcom/google/android/gms/internal/ads/k;->i(Ljava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v0, p1}, Lm3/d;->e(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catch_0
    invoke-static {}, LE1/k;->f()V

    .line 37
    .line 38
    .line 39
    :goto_0
    return-void

    .line 40
    :pswitch_0
    iget-object v4, p1, LI0/j;->l:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v4, LB1/G0;

    .line 43
    .line 44
    iget-object v4, v4, LB1/G0;->a:Ljava/lang/String;

    .line 45
    .line 46
    const-wide/16 v5, 0x0

    .line 47
    .line 48
    :try_start_1
    new-instance v7, Lorg/json/JSONObject;

    .line 49
    .line 50
    invoke-direct {v7}, Lorg/json/JSONObject;-><init>()V

    .line 51
    .line 52
    .line 53
    const-string v8, "paw_id"

    .line 54
    .line 55
    invoke-virtual {v7, v8, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 56
    .line 57
    .line 58
    const-string v8, "signal"

    .line 59
    .line 60
    invoke-virtual {v7, v8, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 61
    .line 62
    .line 63
    const-string v4, "sdk_ttl_ms"

    .line 64
    .line 65
    sget-object v8, Lcom/google/android/gms/internal/ads/a8;->a:Lcom/google/android/gms/internal/ads/O3;

    .line 66
    .line 67
    invoke-virtual {v8}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v8

    .line 71
    check-cast v8, Ljava/lang/Boolean;

    .line 72
    .line 73
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 74
    .line 75
    .line 76
    move-result v8

    .line 77
    if-eqz v8, :cond_0

    .line 78
    .line 79
    sget-object v8, Lcom/google/android/gms/internal/ads/u7;->V8:Lcom/google/android/gms/internal/ads/r7;

    .line 80
    .line 81
    sget-object v9, LB1/r;->d:LB1/r;

    .line 82
    .line 83
    iget-object v9, v9, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 84
    .line 85
    invoke-virtual {v9, v8}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v8

    .line 89
    check-cast v8, Ljava/lang/Long;

    .line 90
    .line 91
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 92
    .line 93
    .line 94
    move-result-wide v8

    .line 95
    goto :goto_1

    .line 96
    :cond_0
    move-wide v8, v5

    .line 97
    :goto_1
    invoke-virtual {v7, v4, v8, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 98
    .line 99
    .line 100
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    const-string v8, "window.postMessage(%1$s, \'*\');"

    .line 105
    .line 106
    new-array v9, v3, [Ljava/lang/Object;

    .line 107
    .line 108
    aput-object v7, v9, v0

    .line 109
    .line 110
    invoke-static {v4, v8, v9}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 114
    goto :goto_2

    .line 115
    :catch_1
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    iget-object p1, p1, LI0/j;->l:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast p1, LB1/G0;

    .line 122
    .line 123
    sget-object v7, Lcom/google/android/gms/internal/ads/a8;->a:Lcom/google/android/gms/internal/ads/O3;

    .line 124
    .line 125
    invoke-virtual {v7}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v7

    .line 129
    check-cast v7, Ljava/lang/Boolean;

    .line 130
    .line 131
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 132
    .line 133
    .line 134
    move-result v7

    .line 135
    if-eqz v7, :cond_1

    .line 136
    .line 137
    sget-object v5, Lcom/google/android/gms/internal/ads/u7;->V8:Lcom/google/android/gms/internal/ads/r7;

    .line 138
    .line 139
    sget-object v6, LB1/r;->d:LB1/r;

    .line 140
    .line 141
    iget-object v6, v6, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 142
    .line 143
    invoke-virtual {v6, v5}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    check-cast v5, Ljava/lang/Long;

    .line 148
    .line 149
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 150
    .line 151
    .line 152
    move-result-wide v5

    .line 153
    :cond_1
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    iget-object p1, p1, LB1/G0;->a:Ljava/lang/String;

    .line 158
    .line 159
    const/4 v6, 0x3

    .line 160
    new-array v6, v6, [Ljava/lang/Object;

    .line 161
    .line 162
    aput-object v1, v6, v0

    .line 163
    .line 164
    aput-object p1, v6, v3

    .line 165
    .line 166
    const/4 p1, 0x2

    .line 167
    aput-object v5, v6, p1

    .line 168
    .line 169
    const-string p1, "window.postMessage({\'paw_id\': \'%1$s\', \'signal\': \'%2$s\', \'sdk_ttl_ms\': %3$d}, \'*\');"

    .line 170
    .line 171
    invoke-static {v4, p1, v6}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    :goto_2
    sget-object v0, Lcom/google/android/gms/internal/ads/a8;->a:Lcom/google/android/gms/internal/ads/O3;

    .line 176
    .line 177
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    check-cast v0, Ljava/lang/Boolean;

    .line 182
    .line 183
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    check-cast v2, LK1/a;

    .line 188
    .line 189
    if-eqz v0, :cond_2

    .line 190
    .line 191
    :try_start_2
    iget-object v0, v2, LK1/a;->h:Lcom/google/android/gms/internal/ads/Ad;

    .line 192
    .line 193
    new-instance v1, LK1/q;

    .line 194
    .line 195
    invoke-direct {v1, p0, p1, v3}, LK1/q;-><init>(LK1/r;Ljava/lang/String;I)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/Ad;->execute(Ljava/lang/Runnable;)V
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_2

    .line 199
    .line 200
    .line 201
    goto :goto_3

    .line 202
    :catch_2
    move-exception p1

    .line 203
    sget-object v0, LA1/r;->A:LA1/r;

    .line 204
    .line 205
    iget-object v0, v0, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 206
    .line 207
    const-string v1, "TaggingLibraryJsInterface.getQueryInfo.onSuccess"

    .line 208
    .line 209
    invoke-virtual {v0, v1, p1}, Lcom/google/android/gms/internal/ads/wd;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 210
    .line 211
    .line 212
    goto :goto_3

    .line 213
    :cond_2
    const/4 v0, 0x0

    .line 214
    iget-object v1, v2, LK1/a;->b:Landroid/webkit/WebView;

    .line 215
    .line 216
    invoke-virtual {v1, p1, v0}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 217
    .line 218
    .line 219
    :goto_3
    return-void

    .line 220
    nop

    .line 221
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
