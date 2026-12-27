.class public final Lcom/google/android/gms/internal/ads/To;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/Gp;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Lcom/google/android/gms/internal/ads/Wv;

.field public final d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/wd;Ljava/util/concurrent/ScheduledExecutorService;Lcom/google/android/gms/internal/ads/Wv;I)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/google/android/gms/internal/ads/To;->a:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/To;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/To;->d:Ljava/lang/Object;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/To;->c:Lcom/google/android/gms/internal/ads/Wv;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Lcom/google/android/gms/internal/ads/Wv;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, Lcom/google/android/gms/internal/ads/To;->a:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/To;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/To;->c:Lcom/google/android/gms/internal/ads/Wv;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/To;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/To;->a:I

    packed-switch v0, :pswitch_data_0

    const/16 v0, 0x2c

    return v0

    :pswitch_0
    const/16 v0, 0x2b

    return v0

    :pswitch_1
    const/16 v0, 0x22

    return v0

    :pswitch_2
    const/4 v0, 0x6

    return v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final e()LW2/a;
    .locals 6

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/To;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/google/android/gms/internal/ads/Si;

    .line 7
    .line 8
    const/16 v1, 0x16

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {v0, v1, v2}, Lcom/google/android/gms/internal/ads/Si;-><init>(IB)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/To;->c:Lcom/google/android/gms/internal/ads/Wv;

    .line 15
    .line 16
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/ads/At;->V(Lcom/google/android/gms/internal/ads/Fv;Ljava/util/concurrent/Executor;)Lcom/google/android/gms/internal/ads/fw;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Ov;->r(LW2/a;)Lcom/google/android/gms/internal/ads/Ov;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-instance v2, Lcom/google/android/gms/internal/ads/w1;

    .line 25
    .line 26
    const/16 v3, 0xf

    .line 27
    .line 28
    invoke-direct {v2, v3}, Lcom/google/android/gms/internal/ads/w1;-><init>(I)V

    .line 29
    .line 30
    .line 31
    invoke-static {v0, v2, v1}, Lcom/google/android/gms/internal/ads/At;->X(LW2/a;Lcom/google/android/gms/internal/ads/zt;Ljava/util/concurrent/Executor;)Lcom/google/android/gms/internal/ads/zv;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sget-object v1, Lcom/google/android/gms/internal/ads/u7;->M0:Lcom/google/android/gms/internal/ads/r7;

    .line 36
    .line 37
    sget-object v2, LB1/r;->d:LB1/r;

    .line 38
    .line 39
    iget-object v2, v2, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 40
    .line 41
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    check-cast v1, Ljava/lang/Long;

    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 48
    .line 49
    .line 50
    move-result-wide v1

    .line 51
    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 52
    .line 53
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/To;->d:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v4, Ljava/util/concurrent/ScheduledExecutorService;

    .line 56
    .line 57
    invoke-static {v0, v1, v2, v3, v4}, Lcom/google/android/gms/internal/ads/At;->a0(LW2/a;JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)LW2/a;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Lcom/google/android/gms/internal/ads/Ov;

    .line 62
    .line 63
    new-instance v1, Lcom/google/android/gms/internal/ads/jc;

    .line 64
    .line 65
    const/4 v2, 0x7

    .line 66
    invoke-direct {v1, v2, p0}, Lcom/google/android/gms/internal/ads/jc;-><init>(ILjava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    sget-object v2, Lcom/google/android/gms/internal/ads/Lv;->k:Lcom/google/android/gms/internal/ads/Lv;

    .line 70
    .line 71
    const-class v3, Ljava/lang/Exception;

    .line 72
    .line 73
    invoke-static {v0, v3, v1, v2}, Lcom/google/android/gms/internal/ads/At;->I(LW2/a;Ljava/lang/Class;Lcom/google/android/gms/internal/ads/zt;Ljava/util/concurrent/Executor;)Lcom/google/android/gms/internal/ads/iv;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    return-object v0

    .line 78
    :pswitch_0
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->w2:Lcom/google/android/gms/internal/ads/r7;

    .line 79
    .line 80
    sget-object v1, LB1/r;->d:LB1/r;

    .line 81
    .line 82
    iget-object v2, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 83
    .line 84
    invoke-virtual {v2, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Ljava/lang/Boolean;

    .line 89
    .line 90
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    const/4 v2, 0x0

    .line 95
    if-eqz v0, :cond_1

    .line 96
    .line 97
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->B2:Lcom/google/android/gms/internal/ads/r7;

    .line 98
    .line 99
    iget-object v1, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 100
    .line 101
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    check-cast v0, Ljava/lang/Boolean;

    .line 106
    .line 107
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_1

    .line 112
    .line 113
    new-instance v0, Lr2/l;

    .line 114
    .line 115
    invoke-direct {v0}, Lr2/l;-><init>()V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0, v2}, Lr2/l;->h(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/K;->k(Lr2/l;)Lcom/google/android/gms/internal/ads/dt;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    new-instance v1, Lcom/google/android/gms/internal/ads/Tf;

    .line 126
    .line 127
    const/16 v2, 0x14

    .line 128
    .line 129
    invoke-direct {v1, v2}, Lcom/google/android/gms/internal/ads/Tf;-><init>(I)V

    .line 130
    .line 131
    .line 132
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/To;->c:Lcom/google/android/gms/internal/ads/Wv;

    .line 133
    .line 134
    check-cast v2, Lcom/google/android/gms/internal/ads/Ad;

    .line 135
    .line 136
    invoke-static {v0, v1, v2}, Lcom/google/android/gms/internal/ads/At;->Z(LW2/a;Lcom/google/android/gms/internal/ads/Gv;Ljava/util/concurrent/Executor;)Lcom/google/android/gms/internal/ads/yv;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    sget-object v1, Lcom/google/android/gms/internal/ads/J7;->a:Lcom/google/android/gms/internal/ads/O3;

    .line 141
    .line 142
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    check-cast v1, Ljava/lang/Boolean;

    .line 147
    .line 148
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    if-eqz v1, :cond_0

    .line 153
    .line 154
    sget-object v1, Lcom/google/android/gms/internal/ads/J7;->b:Lcom/google/android/gms/internal/ads/O3;

    .line 155
    .line 156
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    check-cast v1, Ljava/lang/Long;

    .line 161
    .line 162
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 163
    .line 164
    .line 165
    move-result-wide v3

    .line 166
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/To;->d:Ljava/lang/Object;

    .line 167
    .line 168
    check-cast v1, Ljava/util/concurrent/ScheduledExecutorService;

    .line 169
    .line 170
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 171
    .line 172
    invoke-static {v0, v3, v4, v5, v1}, Lcom/google/android/gms/internal/ads/At;->a0(LW2/a;JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)LW2/a;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    :cond_0
    new-instance v1, Lcom/google/android/gms/internal/ads/jc;

    .line 177
    .line 178
    const/4 v3, 0x6

    .line 179
    invoke-direct {v1, v3, p0}, Lcom/google/android/gms/internal/ads/jc;-><init>(ILjava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    const-class v3, Ljava/lang/Exception;

    .line 183
    .line 184
    invoke-static {v0, v3, v1, v2}, Lcom/google/android/gms/internal/ads/At;->I(LW2/a;Ljava/lang/Class;Lcom/google/android/gms/internal/ads/zt;Ljava/util/concurrent/Executor;)Lcom/google/android/gms/internal/ads/iv;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    goto :goto_0

    .line 189
    :cond_1
    new-instance v0, Lcom/google/android/gms/internal/ads/dp;

    .line 190
    .line 191
    const/4 v1, -0x1

    .line 192
    const/4 v3, 0x2

    .line 193
    invoke-direct {v0, v2, v1, v3}, Lcom/google/android/gms/internal/ads/dp;-><init>(Ljava/lang/String;II)V

    .line 194
    .line 195
    .line 196
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/At;->Q(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Tv;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    :goto_0
    return-object v0

    .line 201
    :pswitch_1
    new-instance v0, Lcom/google/android/gms/internal/ads/td;

    .line 202
    .line 203
    const/16 v1, 0x16

    .line 204
    .line 205
    invoke-direct {v0, v1, p0}, Lcom/google/android/gms/internal/ads/td;-><init>(ILjava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/To;->c:Lcom/google/android/gms/internal/ads/Wv;

    .line 209
    .line 210
    check-cast v1, Lcom/google/android/gms/internal/ads/Ad;

    .line 211
    .line 212
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/Ad;->c(Ljava/util/concurrent/Callable;)LW2/a;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    return-object v0

    .line 217
    :pswitch_2
    new-instance v0, Lcom/google/android/gms/internal/ads/Tf;

    .line 218
    .line 219
    const/16 v1, 0x10

    .line 220
    .line 221
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/ads/Tf;-><init>(I)V

    .line 222
    .line 223
    .line 224
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/To;->b:Ljava/lang/Object;

    .line 225
    .line 226
    check-cast v1, LW2/a;

    .line 227
    .line 228
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/To;->c:Lcom/google/android/gms/internal/ads/Wv;

    .line 229
    .line 230
    invoke-static {v1, v0, v2}, Lcom/google/android/gms/internal/ads/At;->Z(LW2/a;Lcom/google/android/gms/internal/ads/Gv;Ljava/util/concurrent/Executor;)Lcom/google/android/gms/internal/ads/yv;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    sget-object v1, Lcom/google/android/gms/internal/ads/u7;->wb:Lcom/google/android/gms/internal/ads/r7;

    .line 235
    .line 236
    sget-object v3, LB1/r;->d:LB1/r;

    .line 237
    .line 238
    iget-object v4, v3, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 239
    .line 240
    invoke-virtual {v4, v1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v4

    .line 244
    check-cast v4, Ljava/lang/Integer;

    .line 245
    .line 246
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 247
    .line 248
    .line 249
    move-result v4

    .line 250
    if-lez v4, :cond_2

    .line 251
    .line 252
    iget-object v3, v3, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 253
    .line 254
    invoke-virtual {v3, v1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    check-cast v1, Ljava/lang/Integer;

    .line 259
    .line 260
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 261
    .line 262
    .line 263
    move-result v1

    .line 264
    int-to-long v3, v1

    .line 265
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/To;->d:Ljava/lang/Object;

    .line 266
    .line 267
    check-cast v1, Ljava/util/concurrent/ScheduledExecutorService;

    .line 268
    .line 269
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 270
    .line 271
    invoke-static {v0, v3, v4, v5, v1}, Lcom/google/android/gms/internal/ads/At;->a0(LW2/a;JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)LW2/a;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    :cond_2
    new-instance v1, Lcom/google/android/gms/internal/ads/Tf;

    .line 276
    .line 277
    const/16 v3, 0x11

    .line 278
    .line 279
    invoke-direct {v1, v3}, Lcom/google/android/gms/internal/ads/Tf;-><init>(I)V

    .line 280
    .line 281
    .line 282
    const-class v3, Ljava/lang/Throwable;

    .line 283
    .line 284
    invoke-static {v0, v3, v1, v2}, Lcom/google/android/gms/internal/ads/At;->L(LW2/a;Ljava/lang/Class;Lcom/google/android/gms/internal/ads/Gv;Ljava/util/concurrent/Executor;)Lcom/google/android/gms/internal/ads/hv;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    return-object v0

    .line 289
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
