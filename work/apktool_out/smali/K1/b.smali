.class public final synthetic LK1/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LK1/b;->k:I

    iput-object p1, p0, LK1/b;->l:Ljava/lang/Object;

    iput-object p2, p0, LK1/b;->m:Ljava/lang/Object;

    iput-object p3, p0, LK1/b;->n:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 9

    .line 1
    iget v0, p0, LK1/b;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LK1/b;->m:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Landroid/net/Uri;

    .line 9
    .line 10
    iget-object v1, p0, LK1/b;->l:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, LK1/g;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    :try_start_0
    sget-object v2, Lcom/google/android/gms/internal/ads/u7;->Xa:Lcom/google/android/gms/internal/ads/r7;

    .line 18
    .line 19
    sget-object v3, LB1/r;->d:LB1/r;

    .line 20
    .line 21
    iget-object v3, v3, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 22
    .line 23
    invoke-virtual {v3, v2}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Ljava/lang/Boolean;

    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 30
    .line 31
    .line 32
    move-result v2
    :try_end_0
    .catch Lcom/google/android/gms/internal/ads/M4; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    iget-object v3, p0, LK1/b;->n:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v3, Ld2/a;

    .line 36
    .line 37
    const/4 v4, 0x0

    .line 38
    if-eqz v2, :cond_0

    .line 39
    .line 40
    :try_start_1
    iget-object v2, v1, LK1/g;->o:Lcom/google/android/gms/internal/ads/Jq;

    .line 41
    .line 42
    if-eqz v2, :cond_0

    .line 43
    .line 44
    iget-object v1, v1, LK1/g;->m:Landroid/content/Context;

    .line 45
    .line 46
    invoke-static {v3}, Ld2/b;->U2(Ld2/a;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    check-cast v3, Landroid/view/View;

    .line 51
    .line 52
    invoke-virtual {v2, v0, v1, v3, v4}, Lcom/google/android/gms/internal/ads/Jq;->a(Landroid/net/Uri;Landroid/content/Context;Landroid/view/View;Landroid/app/Activity;)Landroid/net/Uri;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    iget-object v2, v1, LK1/g;->n:Lcom/google/android/gms/internal/ads/L4;

    .line 58
    .line 59
    iget-object v1, v1, LK1/g;->m:Landroid/content/Context;

    .line 60
    .line 61
    invoke-static {v3}, Ld2/b;->U2(Ld2/a;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    check-cast v3, Landroid/view/View;

    .line 66
    .line 67
    invoke-virtual {v2, v0, v1, v3, v4}, Lcom/google/android/gms/internal/ads/L4;->a(Landroid/net/Uri;Landroid/content/Context;Landroid/view/View;Landroid/app/Activity;)Landroid/net/Uri;

    .line 68
    .line 69
    .line 70
    move-result-object v0
    :try_end_1
    .catch Lcom/google/android/gms/internal/ads/M4; {:try_start_1 .. :try_end_1} :catch_0

    .line 71
    goto :goto_0

    .line 72
    :catch_0
    const/4 v1, 0x5

    .line 73
    invoke-static {v1}, LE1/k;->j(I)Z

    .line 74
    .line 75
    .line 76
    :goto_0
    const-string v1, "ms"

    .line 77
    .line 78
    invoke-virtual {v0, v1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    if-eqz v1, :cond_1

    .line 83
    .line 84
    return-object v0

    .line 85
    :cond_1
    new-instance v0, Ljava/lang/Exception;

    .line 86
    .line 87
    const-string v1, "Failed to append spam signals to click url."

    .line 88
    .line 89
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw v0

    .line 93
    :pswitch_0
    iget-object v0, p0, LK1/b;->l:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v0, LK1/s;

    .line 96
    .line 97
    iget-object v0, v0, LK1/s;->c:Landroid/content/Context;

    .line 98
    .line 99
    iget-object v1, p0, LK1/b;->m:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v1, Lu1/d;

    .line 102
    .line 103
    iget-object v2, p0, LK1/b;->n:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v2, LK1/t;

    .line 106
    .line 107
    invoke-static {v0, v1, v2}, LI0/j;->h(Landroid/content/Context;Lu1/d;LM1/a;)V

    .line 108
    .line 109
    .line 110
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 111
    .line 112
    return-object v0

    .line 113
    :pswitch_1
    iget-object v0, p0, LK1/b;->l:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v0, LK1/g;

    .line 116
    .line 117
    iget-object v1, v0, LK1/g;->n:Lcom/google/android/gms/internal/ads/L4;

    .line 118
    .line 119
    iget-object v1, v1, Lcom/google/android/gms/internal/ads/L4;->b:Lcom/google/android/gms/internal/ads/J4;

    .line 120
    .line 121
    if-eqz v1, :cond_2

    .line 122
    .line 123
    iget-object v2, v0, LK1/g;->m:Landroid/content/Context;

    .line 124
    .line 125
    iget-object v3, p0, LK1/b;->n:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast v3, Ld2/a;

    .line 128
    .line 129
    invoke-static {v3}, Ld2/b;->U2(Ld2/a;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    check-cast v3, Landroid/view/View;

    .line 134
    .line 135
    const/4 v4, 0x0

    .line 136
    invoke-interface {v1, v2, v3, v4}, Lcom/google/android/gms/internal/ads/J4;->d(Landroid/content/Context;Landroid/view/View;Landroid/app/Activity;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    goto :goto_1

    .line 141
    :cond_2
    const-string v1, ""

    .line 142
    .line 143
    :goto_1
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 144
    .line 145
    .line 146
    move-result v2

    .line 147
    if-nez v2, :cond_6

    .line 148
    .line 149
    new-instance v2, Ljava/util/ArrayList;

    .line 150
    .line 151
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 152
    .line 153
    .line 154
    iget-object v3, p0, LK1/b;->m:Ljava/lang/Object;

    .line 155
    .line 156
    check-cast v3, Ljava/util/ArrayList;

    .line 157
    .line 158
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 159
    .line 160
    .line 161
    move-result v4

    .line 162
    const/4 v5, 0x0

    .line 163
    :goto_2
    if-ge v5, v4, :cond_4

    .line 164
    .line 165
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    add-int/lit8 v5, v5, 0x1

    .line 170
    .line 171
    check-cast v6, Landroid/net/Uri;

    .line 172
    .line 173
    iget-object v7, v0, LK1/g;->J:Ljava/util/ArrayList;

    .line 174
    .line 175
    iget-object v8, v0, LK1/g;->K:Ljava/util/ArrayList;

    .line 176
    .line 177
    invoke-static {v6, v7, v8}, LK1/g;->M3(Landroid/net/Uri;Ljava/util/ArrayList;Ljava/util/ArrayList;)Z

    .line 178
    .line 179
    .line 180
    move-result v7

    .line 181
    if-nez v7, :cond_3

    .line 182
    .line 183
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v7

    .line 187
    const-string v8, "Not a Google URL: "

    .line 188
    .line 189
    invoke-virtual {v8, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v7

    .line 193
    invoke-static {v7}, LE1/k;->h(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    goto :goto_2

    .line 200
    :cond_3
    const-string v7, "ms"

    .line 201
    .line 202
    invoke-static {v6, v7, v1}, LK1/g;->N3(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 203
    .line 204
    .line 205
    move-result-object v6

    .line 206
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    goto :goto_2

    .line 210
    :cond_4
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    if-nez v0, :cond_5

    .line 215
    .line 216
    return-object v2

    .line 217
    :cond_5
    new-instance v0, Ljava/lang/Exception;

    .line 218
    .line 219
    const-string v1, "Empty impression URLs result."

    .line 220
    .line 221
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    throw v0

    .line 225
    :cond_6
    new-instance v0, Ljava/lang/Exception;

    .line 226
    .line 227
    const-string v1, "Failed to get view signals."

    .line 228
    .line 229
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    throw v0

    .line 233
    :pswitch_2
    iget-object v0, p0, LK1/b;->l:Ljava/lang/Object;

    .line 234
    .line 235
    move-object v1, v0

    .line 236
    check-cast v1, LK1/g;

    .line 237
    .line 238
    iget-object v2, v1, LK1/g;->m:Landroid/content/Context;

    .line 239
    .line 240
    iget-object v0, p0, LK1/b;->m:Ljava/lang/Object;

    .line 241
    .line 242
    check-cast v0, Lcom/google/android/gms/internal/ads/pd;

    .line 243
    .line 244
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/pd;->k:Ljava/lang/String;

    .line 245
    .line 246
    iget-object v6, v0, Lcom/google/android/gms/internal/ads/pd;->n:LB1/V0;

    .line 247
    .line 248
    iget-object v4, v0, Lcom/google/android/gms/internal/ads/pd;->l:Ljava/lang/String;

    .line 249
    .line 250
    iget-object v5, v0, Lcom/google/android/gms/internal/ads/pd;->m:LB1/Y0;

    .line 251
    .line 252
    iget-object v0, p0, LK1/b;->n:Ljava/lang/Object;

    .line 253
    .line 254
    move-object v7, v0

    .line 255
    check-cast v7, Landroid/os/Bundle;

    .line 256
    .line 257
    invoke-virtual/range {v1 .. v7}, LK1/g;->G3(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;LB1/Y0;LB1/V0;Landroid/os/Bundle;)Lcom/google/android/gms/internal/ads/Hf;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    return-object v0

    .line 262
    nop

    .line 263
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
