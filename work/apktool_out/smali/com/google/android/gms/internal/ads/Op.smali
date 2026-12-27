.class public final Lcom/google/android/gms/internal/ads/Op;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/Gp;


# instance fields
.field public final synthetic a:I

.field public final b:Z

.field public final c:Z

.field public final d:Ljava/util/concurrent/ScheduledExecutorService;

.field public final e:Ljava/lang/Object;

.field public final f:Lcom/google/android/gms/internal/ads/Wv;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/ads/ca;Landroid/content/Context;Ljava/util/concurrent/ScheduledExecutorService;Lcom/google/android/gms/internal/ads/Wv;IZZ)V
    .locals 0

    const/4 p1, 0x0

    iput p1, p0, Lcom/google/android/gms/internal/ads/Op;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/Op;->e:Ljava/lang/Object;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/Op;->d:Ljava/util/concurrent/ScheduledExecutorService;

    iput-object p4, p0, Lcom/google/android/gms/internal/ads/Op;->f:Lcom/google/android/gms/internal/ads/Wv;

    iput-boolean p6, p0, Lcom/google/android/gms/internal/ads/Op;->b:Z

    iput-boolean p7, p0, Lcom/google/android/gms/internal/ads/Op;->c:Z

    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/ads/wd;ZZLcom/google/android/gms/internal/ads/Ad;Ljava/util/concurrent/ScheduledExecutorService;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lcom/google/android/gms/internal/ads/Op;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Op;->e:Ljava/lang/Object;

    iput-boolean p2, p0, Lcom/google/android/gms/internal/ads/Op;->b:Z

    iput-boolean p3, p0, Lcom/google/android/gms/internal/ads/Op;->c:Z

    iput-object p4, p0, Lcom/google/android/gms/internal/ads/Op;->f:Lcom/google/android/gms/internal/ads/Wv;

    iput-object p5, p0, Lcom/google/android/gms/internal/ads/Op;->d:Ljava/util/concurrent/ScheduledExecutorService;

    return-void
.end method


# virtual methods
.method public final b()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/Op;->a:I

    packed-switch v0, :pswitch_data_0

    const/16 v0, 0x32

    return v0

    :pswitch_0
    const/16 v0, 0x28

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final e()LW2/a;
    .locals 6

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/Op;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->u6:Lcom/google/android/gms/internal/ads/r7;

    .line 7
    .line 8
    sget-object v1, LB1/r;->d:LB1/r;

    .line 9
    .line 10
    iget-object v1, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/Op;->c:Z

    .line 25
    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    sget-object v0, Lcom/google/android/gms/internal/ads/Tv;->l:Lcom/google/android/gms/internal/ads/Tv;

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    :goto_0
    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/Op;->b:Z

    .line 33
    .line 34
    if-nez v0, :cond_2

    .line 35
    .line 36
    sget-object v0, Lcom/google/android/gms/internal/ads/Tv;->l:Lcom/google/android/gms/internal/ads/Tv;

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    sget-object v0, Lcom/google/android/gms/internal/ads/Tv;->l:Lcom/google/android/gms/internal/ads/Tv;

    .line 40
    .line 41
    new-instance v1, Lcom/google/android/gms/internal/ads/w1;

    .line 42
    .line 43
    const/16 v2, 0x11

    .line 44
    .line 45
    invoke-direct {v1, v2}, Lcom/google/android/gms/internal/ads/w1;-><init>(I)V

    .line 46
    .line 47
    .line 48
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/Op;->f:Lcom/google/android/gms/internal/ads/Wv;

    .line 49
    .line 50
    check-cast v2, Lcom/google/android/gms/internal/ads/Ad;

    .line 51
    .line 52
    invoke-static {v0, v1, v2}, Lcom/google/android/gms/internal/ads/At;->X(LW2/a;Lcom/google/android/gms/internal/ads/zt;Ljava/util/concurrent/Executor;)Lcom/google/android/gms/internal/ads/zv;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    sget-object v1, Lcom/google/android/gms/internal/ads/j8;->a:Lcom/google/android/gms/internal/ads/O3;

    .line 57
    .line 58
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Ljava/lang/Long;

    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 65
    .line 66
    .line 67
    move-result-wide v3

    .line 68
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/Op;->d:Ljava/util/concurrent/ScheduledExecutorService;

    .line 69
    .line 70
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 71
    .line 72
    invoke-static {v0, v3, v4, v5, v1}, Lcom/google/android/gms/internal/ads/At;->a0(LW2/a;JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)LW2/a;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    new-instance v1, Lcom/google/android/gms/internal/ads/jc;

    .line 77
    .line 78
    const/16 v3, 0x8

    .line 79
    .line 80
    invoke-direct {v1, v3, p0}, Lcom/google/android/gms/internal/ads/jc;-><init>(ILjava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    const-class v3, Ljava/lang/Exception;

    .line 84
    .line 85
    invoke-static {v0, v3, v1, v2}, Lcom/google/android/gms/internal/ads/At;->I(LW2/a;Ljava/lang/Class;Lcom/google/android/gms/internal/ads/zt;Ljava/util/concurrent/Executor;)Lcom/google/android/gms/internal/ads/iv;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    :goto_1
    return-object v0

    .line 90
    :pswitch_0
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->L0:Lcom/google/android/gms/internal/ads/r7;

    .line 91
    .line 92
    sget-object v1, LB1/r;->d:LB1/r;

    .line 93
    .line 94
    iget-object v2, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 95
    .line 96
    invoke-virtual {v2, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    check-cast v0, Ljava/lang/Boolean;

    .line 101
    .line 102
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    if-eqz v0, :cond_5

    .line 107
    .line 108
    new-instance v0, Lcom/google/android/gms/internal/ads/Cd;

    .line 109
    .line 110
    invoke-direct {v0}, Lcom/google/android/gms/internal/ads/Cd;-><init>()V

    .line 111
    .line 112
    .line 113
    sget-object v2, LB1/p;->f:LB1/p;

    .line 114
    .line 115
    iget-object v2, v2, LB1/p;->a:LE1/f;

    .line 116
    .line 117
    sget-object v2, LT1/f;->b:LT1/f;

    .line 118
    .line 119
    const v3, 0xbdfcb8

    .line 120
    .line 121
    .line 122
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/Op;->e:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast v4, Landroid/content/Context;

    .line 125
    .line 126
    invoke-virtual {v2, v4, v3}, LT1/f;->c(Landroid/content/Context;I)I

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    if-eqz v2, :cond_3

    .line 131
    .line 132
    const/4 v3, 0x2

    .line 133
    if-ne v2, v3, :cond_4

    .line 134
    .line 135
    :cond_3
    sget-object v2, Lcom/google/android/gms/internal/ads/Bd;->a:Lcom/google/android/gms/internal/ads/Ad;

    .line 136
    .line 137
    new-instance v3, Lcom/google/android/gms/internal/ads/Rv;

    .line 138
    .line 139
    const/16 v5, 0xc

    .line 140
    .line 141
    invoke-direct {v3, v5, v4, v0}, Lcom/google/android/gms/internal/ads/Rv;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/ads/Ad;->execute(Ljava/lang/Runnable;)V

    .line 145
    .line 146
    .line 147
    :cond_4
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Ov;->r(LW2/a;)Lcom/google/android/gms/internal/ads/Ov;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    new-instance v2, Lcom/google/android/gms/internal/ads/Np;

    .line 152
    .line 153
    const/4 v3, 0x0

    .line 154
    invoke-direct {v2, p0, v3}, Lcom/google/android/gms/internal/ads/Np;-><init>(Lcom/google/android/gms/internal/ads/Op;I)V

    .line 155
    .line 156
    .line 157
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/Op;->f:Lcom/google/android/gms/internal/ads/Wv;

    .line 158
    .line 159
    invoke-static {v0, v2, v3}, Lcom/google/android/gms/internal/ads/At;->X(LW2/a;Lcom/google/android/gms/internal/ads/zt;Ljava/util/concurrent/Executor;)Lcom/google/android/gms/internal/ads/zv;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    sget-object v2, Lcom/google/android/gms/internal/ads/u7;->M0:Lcom/google/android/gms/internal/ads/r7;

    .line 164
    .line 165
    iget-object v1, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 166
    .line 167
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    check-cast v1, Ljava/lang/Long;

    .line 172
    .line 173
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 174
    .line 175
    .line 176
    move-result-wide v1

    .line 177
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/Op;->d:Ljava/util/concurrent/ScheduledExecutorService;

    .line 178
    .line 179
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 180
    .line 181
    invoke-static {v0, v1, v2, v5, v4}, Lcom/google/android/gms/internal/ads/At;->a0(LW2/a;JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)LW2/a;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    check-cast v0, Lcom/google/android/gms/internal/ads/Ov;

    .line 186
    .line 187
    new-instance v1, Lcom/google/android/gms/internal/ads/Np;

    .line 188
    .line 189
    const/4 v2, 0x1

    .line 190
    invoke-direct {v1, p0, v2}, Lcom/google/android/gms/internal/ads/Np;-><init>(Lcom/google/android/gms/internal/ads/Op;I)V

    .line 191
    .line 192
    .line 193
    const-class v2, Ljava/lang/Throwable;

    .line 194
    .line 195
    invoke-static {v0, v2, v1, v3}, Lcom/google/android/gms/internal/ads/At;->I(LW2/a;Ljava/lang/Class;Lcom/google/android/gms/internal/ads/zt;Ljava/util/concurrent/Executor;)Lcom/google/android/gms/internal/ads/iv;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    goto :goto_2

    .line 200
    :cond_5
    new-instance v0, Ljava/lang/Exception;

    .line 201
    .line 202
    const-string v1, "Did not ad Ad ID into query param."

    .line 203
    .line 204
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/At;->N(Ljava/lang/Throwable;)Lcom/google/android/gms/internal/ads/Sv;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    :goto_2
    return-object v0

    .line 212
    nop

    .line 213
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
