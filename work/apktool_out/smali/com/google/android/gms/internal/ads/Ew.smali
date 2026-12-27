.class public final synthetic Lcom/google/android/gms/internal/ads/Ew;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/google/android/gms/internal/ads/Ew;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lcom/google/android/gms/internal/ads/rw;Ljava/lang/Integer;)Lcom/google/android/gms/internal/ads/At;
    .locals 4

    .line 1
    const-string v0, "192 bit AES GCM Parameters are not valid"

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    const/16 v2, 0x20

    .line 6
    .line 7
    iget v3, p0, Lcom/google/android/gms/internal/ads/Ew;->a:I

    .line 8
    .line 9
    packed-switch v3, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast p1, Lcom/google/android/gms/internal/ads/zy;

    .line 13
    .line 14
    new-instance v0, Lcom/google/android/gms/internal/ads/Bt;

    .line 15
    .line 16
    const/16 v1, 0x8

    .line 17
    .line 18
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/ads/Bt;-><init>(I)V

    .line 19
    .line 20
    .line 21
    iput-object p1, v0, Lcom/google/android/gms/internal/ads/Bt;->b:Ljava/lang/Object;

    .line 22
    .line 23
    iget p1, p1, Lcom/google/android/gms/internal/ads/zy;->a:I

    .line 24
    .line 25
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/pt;->x(I)Lcom/google/android/gms/internal/ads/pt;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, v0, Lcom/google/android/gms/internal/ads/Bt;->c:Ljava/lang/Object;

    .line 30
    .line 31
    iput-object p2, v0, Lcom/google/android/gms/internal/ads/Bt;->d:Ljava/lang/Object;

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Bt;->j()Lcom/google/android/gms/internal/ads/uy;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    return-object p1

    .line 38
    :pswitch_0
    check-cast p1, Lcom/google/android/gms/internal/ads/sy;

    .line 39
    .line 40
    iget v0, p1, Lcom/google/android/gms/internal/ads/sy;->a:I

    .line 41
    .line 42
    if-ne v0, v2, :cond_0

    .line 43
    .line 44
    new-instance v1, Lcom/google/android/gms/internal/ads/Bt;

    .line 45
    .line 46
    const/4 v2, 0x6

    .line 47
    invoke-direct {v1, v2}, Lcom/google/android/gms/internal/ads/Bt;-><init>(I)V

    .line 48
    .line 49
    .line 50
    iput-object p1, v1, Lcom/google/android/gms/internal/ads/Bt;->b:Ljava/lang/Object;

    .line 51
    .line 52
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/pt;->x(I)Lcom/google/android/gms/internal/ads/pt;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iput-object p1, v1, Lcom/google/android/gms/internal/ads/Bt;->c:Ljava/lang/Object;

    .line 57
    .line 58
    iput-object p2, v1, Lcom/google/android/gms/internal/ads/Bt;->d:Ljava/lang/Object;

    .line 59
    .line 60
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/Bt;->h()Lcom/google/android/gms/internal/ads/qy;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    return-object p1

    .line 65
    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 66
    .line 67
    const-string p2, "AesCmacKey size wrong, must be 32 bytes"

    .line 68
    .line 69
    invoke-direct {p1, p2}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw p1

    .line 73
    :pswitch_1
    check-cast p1, Lcom/google/android/gms/internal/ads/Kx;

    .line 74
    .line 75
    sget-object v0, Lcom/google/android/gms/internal/ads/Nx;->b:Lcom/google/android/gms/internal/ads/Nx;

    .line 76
    .line 77
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Kx;->a:Lcom/google/android/gms/internal/ads/iy;

    .line 78
    .line 79
    sget-object v0, Lcom/google/android/gms/internal/ads/Bx;->d:Lcom/google/android/gms/internal/ads/Bx;

    .line 80
    .line 81
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/iy;->b:Lcom/google/android/gms/internal/ads/Bz;

    .line 82
    .line 83
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/Bz;->C()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/Bx;->c(Ljava/lang/String;)Lcom/google/android/gms/internal/ads/Hx;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/Bz;->C()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/Bx;->b:Ljava/util/concurrent/ConcurrentHashMap;

    .line 96
    .line 97
    invoke-virtual {v0, v2}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    check-cast v0, Ljava/lang/Boolean;

    .line 102
    .line 103
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_1

    .line 108
    .line 109
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/Bz;->B()Lcom/google/android/gms/internal/ads/uA;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 114
    .line 115
    .line 116
    invoke-static {}, Lcom/google/android/gms/internal/ads/Bz;->x()Lcom/google/android/gms/internal/ads/Az;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    iget-object v1, v1, Lcom/google/android/gms/internal/ads/Hx;->a:Ljava/lang/String;

    .line 121
    .line 122
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/ads/Az;->h(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v2, v0}, Lcom/google/android/gms/internal/ads/Az;->i(Lcom/google/android/gms/internal/ads/uA;)V

    .line 126
    .line 127
    .line 128
    sget-object v0, Lcom/google/android/gms/internal/ads/Uz;->o:Lcom/google/android/gms/internal/ads/Uz;

    .line 129
    .line 130
    invoke-virtual {v2, v0}, Lcom/google/android/gms/internal/ads/Az;->f(Lcom/google/android/gms/internal/ads/Uz;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    check-cast v0, Lcom/google/android/gms/internal/ads/Bz;

    .line 138
    .line 139
    new-instance v1, Lcom/google/android/gms/internal/ads/iy;

    .line 140
    .line 141
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Bz;->C()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    invoke-static {v2}, Lcom/google/android/gms/internal/ads/py;->a(Ljava/lang/String;)Lcom/google/android/gms/internal/ads/kA;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    invoke-direct {v1, v0, v2}, Lcom/google/android/gms/internal/ads/iy;-><init>(Lcom/google/android/gms/internal/ads/Bz;Lcom/google/android/gms/internal/ads/kA;)V

    .line 150
    .line 151
    .line 152
    sget-object v0, Lcom/google/android/gms/internal/ads/Tx;->b:Lcom/google/android/gms/internal/ads/Tx;

    .line 153
    .line 154
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/Tx;->b(Lcom/google/android/gms/internal/ads/iy;)Lcom/google/android/gms/internal/ads/rw;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    sget-object v2, Lcom/google/android/gms/internal/ads/Nx;->b:Lcom/google/android/gms/internal/ads/Nx;

    .line 159
    .line 160
    const/4 v3, 0x0

    .line 161
    invoke-virtual {v2, v1, v3}, Lcom/google/android/gms/internal/ads/Nx;->a(Lcom/google/android/gms/internal/ads/rw;Ljava/lang/Integer;)Lcom/google/android/gms/internal/ads/At;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/Tx;->c(Lcom/google/android/gms/internal/ads/At;)Lcom/google/android/gms/internal/ads/ky;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    invoke-static {}, Lcom/google/android/gms/internal/ads/zz;->x()Lcom/google/android/gms/internal/ads/yz;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    check-cast v0, Lcom/google/android/gms/internal/ads/hy;

    .line 174
    .line 175
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 176
    .line 177
    .line 178
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 179
    .line 180
    check-cast v2, Lcom/google/android/gms/internal/ads/zz;

    .line 181
    .line 182
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/hy;->a:Ljava/lang/String;

    .line 183
    .line 184
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/ads/zz;->C(Lcom/google/android/gms/internal/ads/zz;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 188
    .line 189
    .line 190
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 191
    .line 192
    check-cast v2, Lcom/google/android/gms/internal/ads/zz;

    .line 193
    .line 194
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/hy;->c:Lcom/google/android/gms/internal/ads/uA;

    .line 195
    .line 196
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/ads/zz;->D(Lcom/google/android/gms/internal/ads/zz;Lcom/google/android/gms/internal/ads/uA;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 200
    .line 201
    .line 202
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 203
    .line 204
    check-cast v2, Lcom/google/android/gms/internal/ads/zz;

    .line 205
    .line 206
    iget v0, v0, Lcom/google/android/gms/internal/ads/hy;->d:I

    .line 207
    .line 208
    invoke-static {v2, v0}, Lcom/google/android/gms/internal/ads/zz;->E(Lcom/google/android/gms/internal/ads/zz;I)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    check-cast v0, Lcom/google/android/gms/internal/ads/zz;

    .line 216
    .line 217
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zz;->B()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zz;->A()Lcom/google/android/gms/internal/ads/uA;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/zz;->y()I

    .line 226
    .line 227
    .line 228
    move-result v0

    .line 229
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/Bz;->A()Lcom/google/android/gms/internal/ads/Uz;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    invoke-static {v1, v2, v0, p1, p2}, Lcom/google/android/gms/internal/ads/hy;->a(Ljava/lang/String;Lcom/google/android/gms/internal/ads/uA;ILcom/google/android/gms/internal/ads/Uz;Ljava/lang/Integer;)Lcom/google/android/gms/internal/ads/hy;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    new-instance p2, Lcom/google/android/gms/internal/ads/Jx;

    .line 238
    .line 239
    invoke-direct {p2, p1}, Lcom/google/android/gms/internal/ads/Jx;-><init>(Lcom/google/android/gms/internal/ads/hy;)V

    .line 240
    .line 241
    .line 242
    return-object p2

    .line 243
    :cond_1
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 244
    .line 245
    const-string p2, "Creating new keys is not allowed."

    .line 246
    .line 247
    invoke-direct {p1, p2}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    throw p1

    .line 251
    :pswitch_2
    check-cast p1, Lcom/google/android/gms/internal/ads/ix;

    .line 252
    .line 253
    sget-object v0, Lcom/google/android/gms/internal/ads/hx;->a:Lcom/google/android/gms/internal/ads/Zx;

    .line 254
    .line 255
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/ix;->a:Lcom/google/android/gms/internal/ads/mw;

    .line 256
    .line 257
    invoke-static {v2}, Lcom/google/android/gms/internal/ads/pt;->x(I)Lcom/google/android/gms/internal/ads/pt;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    invoke-static {p1, v0, p2}, Lcom/google/android/gms/internal/ads/gx;->d0(Lcom/google/android/gms/internal/ads/mw;Lcom/google/android/gms/internal/ads/pt;Ljava/lang/Integer;)Lcom/google/android/gms/internal/ads/gx;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    return-object p1

    .line 266
    :pswitch_3
    check-cast p1, Lcom/google/android/gms/internal/ads/dx;

    .line 267
    .line 268
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/ads/bx;->d0(Lcom/google/android/gms/internal/ads/dx;Ljava/lang/Integer;)Lcom/google/android/gms/internal/ads/bx;

    .line 269
    .line 270
    .line 271
    move-result-object p1

    .line 272
    return-object p1

    .line 273
    :pswitch_4
    check-cast p1, Lcom/google/android/gms/internal/ads/Zw;

    .line 274
    .line 275
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/ads/Yw;->d0(Lcom/google/android/gms/internal/ads/Zw;Ljava/lang/Integer;)Lcom/google/android/gms/internal/ads/Yw;

    .line 276
    .line 277
    .line 278
    move-result-object p1

    .line 279
    return-object p1

    .line 280
    :pswitch_5
    check-cast p1, Lcom/google/android/gms/internal/ads/Vw;

    .line 281
    .line 282
    sget-object v0, Lcom/google/android/gms/internal/ads/Uw;->a:Lcom/google/android/gms/internal/ads/Zx;

    .line 283
    .line 284
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Vw;->a:Lcom/google/android/gms/internal/ads/mw;

    .line 285
    .line 286
    invoke-static {v2}, Lcom/google/android/gms/internal/ads/pt;->x(I)Lcom/google/android/gms/internal/ads/pt;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    invoke-static {p1, v0, p2}, Lcom/google/android/gms/internal/ads/Tw;->d0(Lcom/google/android/gms/internal/ads/mw;Lcom/google/android/gms/internal/ads/pt;Ljava/lang/Integer;)Lcom/google/android/gms/internal/ads/Tw;

    .line 291
    .line 292
    .line 293
    move-result-object p1

    .line 294
    return-object p1

    .line 295
    :pswitch_6
    check-cast p1, Lcom/google/android/gms/internal/ads/Sw;

    .line 296
    .line 297
    new-instance v0, Lcom/google/android/gms/internal/ads/Bt;

    .line 298
    .line 299
    const/4 v1, 0x4

    .line 300
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/ads/Bt;-><init>(I)V

    .line 301
    .line 302
    .line 303
    iput-object p1, v0, Lcom/google/android/gms/internal/ads/Bt;->b:Ljava/lang/Object;

    .line 304
    .line 305
    iput-object p2, v0, Lcom/google/android/gms/internal/ads/Bt;->d:Ljava/lang/Object;

    .line 306
    .line 307
    iget p1, p1, Lcom/google/android/gms/internal/ads/Sw;->a:I

    .line 308
    .line 309
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/pt;->x(I)Lcom/google/android/gms/internal/ads/pt;

    .line 310
    .line 311
    .line 312
    move-result-object p1

    .line 313
    iput-object p1, v0, Lcom/google/android/gms/internal/ads/Bt;->c:Ljava/lang/Object;

    .line 314
    .line 315
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Bt;->g()Lcom/google/android/gms/internal/ads/Pw;

    .line 316
    .line 317
    .line 318
    move-result-object p1

    .line 319
    return-object p1

    .line 320
    :pswitch_7
    check-cast p1, Lcom/google/android/gms/internal/ads/Ow;

    .line 321
    .line 322
    sget-object v2, Lcom/google/android/gms/internal/ads/Nw;->a:Lcom/google/android/gms/internal/ads/Zx;

    .line 323
    .line 324
    iget v2, p1, Lcom/google/android/gms/internal/ads/Ow;->a:I

    .line 325
    .line 326
    if-eq v2, v1, :cond_2

    .line 327
    .line 328
    new-instance v0, Lcom/google/android/gms/internal/ads/Bt;

    .line 329
    .line 330
    const/4 v1, 0x3

    .line 331
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/ads/Bt;-><init>(I)V

    .line 332
    .line 333
    .line 334
    iput-object p1, v0, Lcom/google/android/gms/internal/ads/Bt;->b:Ljava/lang/Object;

    .line 335
    .line 336
    iput-object p2, v0, Lcom/google/android/gms/internal/ads/Bt;->d:Ljava/lang/Object;

    .line 337
    .line 338
    invoke-static {v2}, Lcom/google/android/gms/internal/ads/pt;->x(I)Lcom/google/android/gms/internal/ads/pt;

    .line 339
    .line 340
    .line 341
    move-result-object p1

    .line 342
    iput-object p1, v0, Lcom/google/android/gms/internal/ads/Bt;->c:Ljava/lang/Object;

    .line 343
    .line 344
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Bt;->f()Lcom/google/android/gms/internal/ads/Mw;

    .line 345
    .line 346
    .line 347
    move-result-object p1

    .line 348
    return-object p1

    .line 349
    :cond_2
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 350
    .line 351
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 352
    .line 353
    .line 354
    throw p1

    .line 355
    :pswitch_8
    check-cast p1, Lcom/google/android/gms/internal/ads/Lw;

    .line 356
    .line 357
    sget-object v2, Lcom/google/android/gms/internal/ads/Jw;->a:Lcom/google/android/gms/internal/ads/Zx;

    .line 358
    .line 359
    iget v2, p1, Lcom/google/android/gms/internal/ads/Lw;->a:I

    .line 360
    .line 361
    if-eq v2, v1, :cond_3

    .line 362
    .line 363
    new-instance v0, Lcom/google/android/gms/internal/ads/Bt;

    .line 364
    .line 365
    const/4 v1, 0x2

    .line 366
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/ads/Bt;-><init>(I)V

    .line 367
    .line 368
    .line 369
    iput-object p1, v0, Lcom/google/android/gms/internal/ads/Bt;->b:Ljava/lang/Object;

    .line 370
    .line 371
    iput-object p2, v0, Lcom/google/android/gms/internal/ads/Bt;->d:Ljava/lang/Object;

    .line 372
    .line 373
    invoke-static {v2}, Lcom/google/android/gms/internal/ads/pt;->x(I)Lcom/google/android/gms/internal/ads/pt;

    .line 374
    .line 375
    .line 376
    move-result-object p1

    .line 377
    iput-object p1, v0, Lcom/google/android/gms/internal/ads/Bt;->c:Ljava/lang/Object;

    .line 378
    .line 379
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Bt;->e()Lcom/google/android/gms/internal/ads/Iw;

    .line 380
    .line 381
    .line 382
    move-result-object p1

    .line 383
    return-object p1

    .line 384
    :cond_3
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 385
    .line 386
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 387
    .line 388
    .line 389
    throw p1

    .line 390
    :pswitch_9
    check-cast p1, Lcom/google/android/gms/internal/ads/Hw;

    .line 391
    .line 392
    sget-object v0, Lcom/google/android/gms/internal/ads/Fw;->a:Lcom/google/android/gms/internal/ads/Zx;

    .line 393
    .line 394
    const/16 v0, 0x10

    .line 395
    .line 396
    iget v1, p1, Lcom/google/android/gms/internal/ads/Hw;->a:I

    .line 397
    .line 398
    if-eq v1, v0, :cond_5

    .line 399
    .line 400
    if-ne v1, v2, :cond_4

    .line 401
    .line 402
    goto :goto_0

    .line 403
    :cond_4
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 404
    .line 405
    const-string p2, "AES key size must be 16 or 32 bytes"

    .line 406
    .line 407
    invoke-direct {p1, p2}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 408
    .line 409
    .line 410
    throw p1

    .line 411
    :cond_5
    :goto_0
    new-instance v0, Lq3/b;

    .line 412
    .line 413
    const/16 v2, 0x9

    .line 414
    .line 415
    invoke-direct {v0, v2}, Lq3/b;-><init>(I)V

    .line 416
    .line 417
    .line 418
    iput-object p1, v0, Lq3/b;->k:Ljava/lang/Object;

    .line 419
    .line 420
    iput-object p2, v0, Lq3/b;->n:Ljava/lang/Object;

    .line 421
    .line 422
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/pt;->x(I)Lcom/google/android/gms/internal/ads/pt;

    .line 423
    .line 424
    .line 425
    move-result-object p2

    .line 426
    iput-object p2, v0, Lq3/b;->l:Ljava/lang/Object;

    .line 427
    .line 428
    iget p1, p1, Lcom/google/android/gms/internal/ads/Hw;->b:I

    .line 429
    .line 430
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/pt;->x(I)Lcom/google/android/gms/internal/ads/pt;

    .line 431
    .line 432
    .line 433
    move-result-object p1

    .line 434
    iput-object p1, v0, Lq3/b;->m:Ljava/lang/Object;

    .line 435
    .line 436
    invoke-virtual {v0}, Lq3/b;->u()Lcom/google/android/gms/internal/ads/Cw;

    .line 437
    .line 438
    .line 439
    move-result-object p1

    .line 440
    return-object p1

    .line 441
    :pswitch_data_0
    .packed-switch 0x0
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
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
.end method
