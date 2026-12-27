.class public final synthetic Lcom/google/android/gms/internal/ads/Np;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/zt;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/google/android/gms/internal/ads/Op;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/Op;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/google/android/gms/internal/ads/Np;->a:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Np;->b:Lcom/google/android/gms/internal/ads/Op;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/Np;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Throwable;

    .line 7
    .line 8
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/Np;->b:Lcom/google/android/gms/internal/ads/Op;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    sget-object v0, LB1/p;->f:LB1/p;

    .line 14
    .line 15
    iget-object v0, v0, LB1/p;->a:LE1/f;

    .line 16
    .line 17
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Op;->e:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p1, Landroid/content/Context;

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const/4 v0, 0x0

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    move-object p1, v0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const-string v1, "android_id"

    .line 31
    .line 32
    invoke-static {p1, v1}, Landroid/provider/Settings$Secure;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    :goto_0
    new-instance v1, Lcom/google/android/gms/internal/ads/Mo;

    .line 37
    .line 38
    new-instance v2, LA1/e;

    .line 39
    .line 40
    const/4 v3, 0x6

    .line 41
    invoke-direct {v2, v3}, LA1/e;-><init>(I)V

    .line 42
    .line 43
    .line 44
    const/4 v3, 0x2

    .line 45
    invoke-direct {v1, v0, p1, v2, v3}, Lcom/google/android/gms/internal/ads/Mo;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 46
    .line 47
    .line 48
    return-object v1

    .line 49
    :pswitch_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Np;->b:Lcom/google/android/gms/internal/ads/Op;

    .line 50
    .line 51
    check-cast p1, Ly1/a;

    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    new-instance v1, LA1/e;

    .line 57
    .line 58
    const/4 v2, 0x6

    .line 59
    invoke-direct {v1, v2}, LA1/e;-><init>(I)V

    .line 60
    .line 61
    .line 62
    iget-boolean v2, v0, Lcom/google/android/gms/internal/ads/Op;->b:Z

    .line 63
    .line 64
    if-nez v2, :cond_1

    .line 65
    .line 66
    sget-object v2, Lcom/google/android/gms/internal/ads/u7;->L2:Lcom/google/android/gms/internal/ads/r7;

    .line 67
    .line 68
    sget-object v3, LB1/r;->d:LB1/r;

    .line 69
    .line 70
    iget-object v3, v3, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 71
    .line 72
    invoke-virtual {v3, v2}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    check-cast v2, Ljava/lang/Boolean;

    .line 77
    .line 78
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    if-nez v2, :cond_2

    .line 83
    .line 84
    :cond_1
    iget-boolean v2, v0, Lcom/google/android/gms/internal/ads/Op;->b:Z

    .line 85
    .line 86
    if-eqz v2, :cond_3

    .line 87
    .line 88
    sget-object v2, Lcom/google/android/gms/internal/ads/u7;->M2:Lcom/google/android/gms/internal/ads/r7;

    .line 89
    .line 90
    sget-object v3, LB1/r;->d:LB1/r;

    .line 91
    .line 92
    iget-object v3, v3, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 93
    .line 94
    invoke-virtual {v3, v2}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    check-cast v2, Ljava/lang/Boolean;

    .line 99
    .line 100
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    if-eqz v2, :cond_3

    .line 105
    .line 106
    :cond_2
    :try_start_0
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/Op;->e:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v1, Landroid/content/Context;

    .line 109
    .line 110
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/bt;->f(Landroid/content/Context;)Lcom/google/android/gms/internal/ads/bt;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    iget-object v3, p1, Ly1/a;->a:Ljava/lang/String;

    .line 118
    .line 119
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/Op;->e:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast v1, Landroid/content/Context;

    .line 125
    .line 126
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    sget-object v1, Lcom/google/android/gms/internal/ads/u7;->R2:Lcom/google/android/gms/internal/ads/r7;

    .line 131
    .line 132
    sget-object v5, LB1/r;->d:LB1/r;

    .line 133
    .line 134
    iget-object v5, v5, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 135
    .line 136
    invoke-virtual {v5, v1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    check-cast v1, Ljava/lang/Long;

    .line 141
    .line 142
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 143
    .line 144
    .line 145
    move-result-wide v5

    .line 146
    iget-boolean v7, v0, Lcom/google/android/gms/internal/ads/Op;->c:Z

    .line 147
    .line 148
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    .line 150
    .line 151
    const-class v1, Lcom/google/android/gms/internal/ads/bt;

    .line 152
    .line 153
    monitor-enter v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 154
    :try_start_1
    invoke-virtual/range {v2 .. v7}, Lcom/google/android/gms/internal/ads/Zs;->a(Ljava/lang/String;Ljava/lang/String;JZ)LA1/e;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    monitor-exit v1

    .line 159
    move-object v1, v0

    .line 160
    goto :goto_2

    .line 161
    :catchall_0
    move-exception v0

    .line 162
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 163
    :try_start_2
    throw v0
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_0

    .line 164
    :catch_0
    move-exception v0

    .line 165
    goto :goto_1

    .line 166
    :catch_1
    move-exception v0

    .line 167
    :goto_1
    const-string v1, "AdIdInfoSignalSource.getPaidV1"

    .line 168
    .line 169
    sget-object v2, LA1/r;->A:LA1/r;

    .line 170
    .line 171
    iget-object v2, v2, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 172
    .line 173
    invoke-virtual {v2, v1, v0}, Lcom/google/android/gms/internal/ads/wd;->i(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 174
    .line 175
    .line 176
    new-instance v1, LA1/e;

    .line 177
    .line 178
    const/4 v0, 0x6

    .line 179
    invoke-direct {v1, v0}, LA1/e;-><init>(I)V

    .line 180
    .line 181
    .line 182
    :cond_3
    :goto_2
    new-instance v0, Lcom/google/android/gms/internal/ads/Mo;

    .line 183
    .line 184
    const/4 v2, 0x0

    .line 185
    const/4 v3, 0x2

    .line 186
    invoke-direct {v0, p1, v2, v1, v3}, Lcom/google/android/gms/internal/ads/Mo;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 187
    .line 188
    .line 189
    return-object v0

    .line 190
    nop

    .line 191
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
