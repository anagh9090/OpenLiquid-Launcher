.class public final synthetic Lcom/google/android/gms/internal/ads/Rh;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/zi;


# instance fields
.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/google/android/gms/internal/ads/Rh;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/google/android/gms/internal/ads/fi;

    .line 2
    .line 3
    check-cast p1, Lcom/google/android/gms/internal/ads/yo;

    .line 4
    .line 5
    monitor-enter p1

    .line 6
    :try_start_0
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/yo;->l:Lcom/google/android/gms/internal/ads/bq;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/bq;->e()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/yo;->l:Lcom/google/android/gms/internal/ads/bq;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/bq;->d()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    monitor-exit p1

    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    :try_start_1
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/yo;->l:Lcom/google/android/gms/internal/ads/bq;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/bq;->c()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    .line 27
    .line 28
    monitor-exit p1

    .line 29
    return-void

    .line 30
    :goto_0
    :try_start_2
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 31
    throw v0
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method


# virtual methods
.method public final k(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/Rh;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/google/android/gms/internal/ads/Ri;

    .line 7
    .line 8
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/Ri;->j0()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    check-cast p1, Lcom/google/android/gms/internal/ads/Ri;

    .line 13
    .line 14
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/Ri;->v0()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_1
    check-cast p1, Lcom/google/android/gms/internal/ads/Ni;

    .line 19
    .line 20
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/Ni;->w()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_2
    check-cast p1, Lcom/google/android/gms/internal/ads/Ji;

    .line 25
    .line 26
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/Ji;->b()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :pswitch_3
    check-cast p1, Lcom/google/android/gms/internal/ads/Ji;

    .line 31
    .line 32
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/Ji;->f()V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :pswitch_4
    check-cast p1, Lcom/google/android/gms/internal/ads/Hi;

    .line 37
    .line 38
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/Hi;->k()V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :pswitch_5
    check-cast p1, Lcom/google/android/gms/internal/ads/Hi;

    .line 43
    .line 44
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/Hi;->l()V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :pswitch_6
    check-cast p1, Lcom/google/android/gms/internal/ads/Gi;

    .line 49
    .line 50
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/Gi;->a()V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :pswitch_7
    check-cast p1, Lcom/google/android/gms/internal/ads/Gi;

    .line 55
    .line 56
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/Gi;->c()V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :pswitch_8
    check-cast p1, Lcom/google/android/gms/internal/ads/Gi;

    .line 61
    .line 62
    const-string v0, "MalformedJson"

    .line 63
    .line 64
    invoke-interface {p1, v0}, Lcom/google/android/gms/internal/ads/Gi;->e(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :pswitch_9
    check-cast p1, Lcom/google/android/gms/internal/ads/yi;

    .line 69
    .line 70
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/yi;->f()V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :pswitch_a
    check-cast p1, Lcom/google/android/gms/internal/ads/wi;

    .line 75
    .line 76
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/wi;->g()V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :pswitch_b
    check-cast p1, Lcom/google/android/gms/internal/ads/qi;

    .line 81
    .line 82
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/qi;->i()V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :pswitch_c
    check-cast p1, Lcom/google/android/gms/internal/ads/qi;

    .line 87
    .line 88
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/qi;->d()V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :pswitch_d
    check-cast p1, Lcom/google/android/gms/internal/ads/oi;

    .line 93
    .line 94
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/oi;->f()V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :pswitch_e
    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/ads/Rh;->a(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :pswitch_f
    check-cast p1, Lcom/google/android/gms/internal/ads/fi;

    .line 103
    .line 104
    move-object v0, p1

    .line 105
    check-cast v0, Lcom/google/android/gms/internal/ads/yo;

    .line 106
    .line 107
    monitor-enter v0

    .line 108
    :try_start_0
    iget-object p1, v0, Lcom/google/android/gms/internal/ads/yo;->l:Lcom/google/android/gms/internal/ads/bq;

    .line 109
    .line 110
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/bq;->e()Z

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    if-eqz p1, :cond_1

    .line 115
    .line 116
    iget-object p1, v0, Lcom/google/android/gms/internal/ads/yo;->p:Lcom/google/android/gms/internal/ads/Hq;

    .line 117
    .line 118
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Hq;->b:LB1/Y0;

    .line 119
    .line 120
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/yo;->s:Lcom/google/android/gms/internal/ads/wg;

    .line 121
    .line 122
    if-eqz v1, :cond_0

    .line 123
    .line 124
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/wg;->g()Lcom/google/android/gms/internal/ads/Aq;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    if-eqz v1, :cond_0

    .line 129
    .line 130
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/yo;->p:Lcom/google/android/gms/internal/ads/Hq;

    .line 131
    .line 132
    iget-boolean v1, v1, Lcom/google/android/gms/internal/ads/Hq;->q:Z

    .line 133
    .line 134
    if-eqz v1, :cond_0

    .line 135
    .line 136
    iget-object p1, v0, Lcom/google/android/gms/internal/ads/yo;->k:Landroid/content/Context;

    .line 137
    .line 138
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/yo;->s:Lcom/google/android/gms/internal/ads/wg;

    .line 139
    .line 140
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/wg;->g()Lcom/google/android/gms/internal/ads/Aq;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-static {p1, v1}, Lcom/google/android/gms/internal/ads/L;->f(Landroid/content/Context;Ljava/util/List;)LB1/Y0;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    goto :goto_0

    .line 153
    :catchall_0
    move-exception p1

    .line 154
    goto :goto_3

    .line 155
    :cond_0
    :goto_0
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/ads/yo;->G3(LB1/Y0;)V

    .line 156
    .line 157
    .line 158
    iget-object p1, v0, Lcom/google/android/gms/internal/ads/yo;->p:Lcom/google/android/gms/internal/ads/Hq;

    .line 159
    .line 160
    const/4 v1, 0x1

    .line 161
    iput-boolean v1, p1, Lcom/google/android/gms/internal/ads/Hq;->p:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 162
    .line 163
    :try_start_1
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Hq;->a:LB1/V0;

    .line 164
    .line 165
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/ads/yo;->H3(LB1/V0;)Z
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 166
    .line 167
    .line 168
    goto :goto_1

    .line 169
    :catch_0
    :try_start_2
    const-string p1, "Failed to refresh the banner ad."

    .line 170
    .line 171
    invoke-static {p1}, LE1/k;->h(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    :goto_1
    iget-object p1, v0, Lcom/google/android/gms/internal/ads/yo;->p:Lcom/google/android/gms/internal/ads/Hq;

    .line 175
    .line 176
    const/4 v1, 0x0

    .line 177
    iput-boolean v1, p1, Lcom/google/android/gms/internal/ads/Hq;->p:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 178
    .line 179
    monitor-exit v0

    .line 180
    goto :goto_2

    .line 181
    :cond_1
    :try_start_3
    iget-object p1, v0, Lcom/google/android/gms/internal/ads/yo;->l:Lcom/google/android/gms/internal/ads/bq;

    .line 182
    .line 183
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/bq;->h:Lcom/google/android/gms/internal/ads/hi;

    .line 184
    .line 185
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/bq;->j:Lcom/google/android/gms/internal/ads/si;

    .line 186
    .line 187
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/si;->a()I

    .line 188
    .line 189
    .line 190
    move-result p1

    .line 191
    invoke-virtual {v1, p1}, Lcom/google/android/gms/internal/ads/hi;->i1(I)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 192
    .line 193
    .line 194
    monitor-exit v0

    .line 195
    :goto_2
    return-void

    .line 196
    :goto_3
    :try_start_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 197
    throw p1

    .line 198
    :pswitch_10
    check-cast p1, LD1/j;

    .line 199
    .line 200
    invoke-interface {p1}, LD1/j;->d3()V

    .line 201
    .line 202
    .line 203
    return-void

    .line 204
    :pswitch_11
    check-cast p1, LD1/j;

    .line 205
    .line 206
    invoke-interface {p1}, LD1/j;->v2()V

    .line 207
    .line 208
    .line 209
    return-void

    .line 210
    :pswitch_12
    check-cast p1, LD1/j;

    .line 211
    .line 212
    invoke-interface {p1}, LD1/j;->O()V

    .line 213
    .line 214
    .line 215
    return-void

    .line 216
    :pswitch_13
    check-cast p1, LD1/j;

    .line 217
    .line 218
    invoke-interface {p1}, LD1/j;->w3()V

    .line 219
    .line 220
    .line 221
    return-void

    .line 222
    :pswitch_14
    check-cast p1, LD1/j;

    .line 223
    .line 224
    invoke-interface {p1}, LD1/j;->f0()V

    .line 225
    .line 226
    .line 227
    return-void

    .line 228
    :pswitch_15
    check-cast p1, Lcom/google/android/gms/internal/ads/ai;

    .line 229
    .line 230
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/ai;->h()V

    .line 231
    .line 232
    .line 233
    return-void

    .line 234
    :pswitch_16
    check-cast p1, LN1/a;

    .line 235
    .line 236
    invoke-interface {p1}, LN1/a;->e()V

    .line 237
    .line 238
    .line 239
    return-void

    .line 240
    :pswitch_17
    check-cast p1, Lcom/google/android/gms/internal/ads/Vh;

    .line 241
    .line 242
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/Vh;->a0()V

    .line 243
    .line 244
    .line 245
    return-void

    .line 246
    :pswitch_18
    check-cast p1, Lcom/google/android/gms/internal/ads/Eh;

    .line 247
    .line 248
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/Eh;->a()V

    .line 249
    .line 250
    .line 251
    return-void

    .line 252
    :pswitch_19
    check-cast p1, Lcom/google/android/gms/internal/ads/Eh;

    .line 253
    .line 254
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/Eh;->c()V

    .line 255
    .line 256
    .line 257
    return-void

    .line 258
    :pswitch_1a
    check-cast p1, Lcom/google/android/gms/internal/ads/Eh;

    .line 259
    .line 260
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/Eh;->r()V

    .line 261
    .line 262
    .line 263
    return-void

    .line 264
    :pswitch_1b
    check-cast p1, Lcom/google/android/gms/internal/ads/Eh;

    .line 265
    .line 266
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/Eh;->b()V

    .line 267
    .line 268
    .line 269
    return-void

    .line 270
    :pswitch_1c
    check-cast p1, Lcom/google/android/gms/internal/ads/Eh;

    .line 271
    .line 272
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/Eh;->f()V

    .line 273
    .line 274
    .line 275
    return-void

    .line 276
    nop

    .line 277
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
