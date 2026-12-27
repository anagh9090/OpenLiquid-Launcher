.class public final Lcom/google/android/gms/internal/ads/Lj;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/yC;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/google/android/gms/internal/ads/Lj;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final e()Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/Lj;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/google/android/gms/internal/ads/Mq;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/ads/xw;->a()V
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catch_0
    move-exception v1

    .line 16
    const-string v2, "Failed to Configure Aead. "

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {v2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-static {v2}, Lcom/google/android/gms/ads/internal/util/E;->k(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    sget-object v2, LA1/r;->A:LA1/r;

    .line 30
    .line 31
    iget-object v2, v2, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 32
    .line 33
    const-string v3, "CryptoUtils.registerAead"

    .line 34
    .line 35
    invoke-virtual {v2, v3, v1}, Lcom/google/android/gms/internal/ads/wd;->i(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    return-object v0

    .line 39
    :pswitch_0
    new-instance v0, Lcom/google/android/gms/internal/ads/Fq;

    .line 40
    .line 41
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 42
    .line 43
    .line 44
    return-object v0

    .line 45
    :pswitch_1
    new-instance v0, Lcom/google/android/gms/internal/ads/Gq;

    .line 46
    .line 47
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 48
    .line 49
    .line 50
    return-object v0

    .line 51
    :pswitch_2
    sget-object v0, Lcom/google/android/gms/internal/ads/Bd;->a:Lcom/google/android/gms/internal/ads/Ad;

    .line 52
    .line 53
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Ct;->C(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    new-instance v1, Lcom/google/android/gms/internal/ads/mp;

    .line 57
    .line 58
    const/4 v2, 0x5

    .line 59
    invoke-direct {v1, v0, v2}, Lcom/google/android/gms/internal/ads/mp;-><init>(Lcom/google/android/gms/internal/ads/Ad;I)V

    .line 60
    .line 61
    .line 62
    return-object v1

    .line 63
    :pswitch_3
    sget-object v0, Lcom/google/android/gms/internal/ads/Bd;->a:Lcom/google/android/gms/internal/ads/Ad;

    .line 64
    .line 65
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Ct;->C(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    new-instance v1, Lcom/google/android/gms/internal/ads/mp;

    .line 69
    .line 70
    const/4 v2, 0x3

    .line 71
    invoke-direct {v1, v0, v2}, Lcom/google/android/gms/internal/ads/mp;-><init>(Lcom/google/android/gms/internal/ads/Ad;I)V

    .line 72
    .line 73
    .line 74
    return-object v1

    .line 75
    :pswitch_4
    sget-object v0, Lcom/google/android/gms/internal/ads/Bd;->a:Lcom/google/android/gms/internal/ads/Ad;

    .line 76
    .line 77
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Ct;->C(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    new-instance v1, Lcom/google/android/gms/internal/ads/mp;

    .line 81
    .line 82
    const/4 v2, 0x2

    .line 83
    invoke-direct {v1, v0, v2}, Lcom/google/android/gms/internal/ads/mp;-><init>(Lcom/google/android/gms/internal/ads/Ad;I)V

    .line 84
    .line 85
    .line 86
    return-object v1

    .line 87
    :pswitch_5
    sget-object v0, Lcom/google/android/gms/internal/ads/Bd;->a:Lcom/google/android/gms/internal/ads/Ad;

    .line 88
    .line 89
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Ct;->C(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    new-instance v1, Lcom/google/android/gms/internal/ads/mp;

    .line 93
    .line 94
    const/4 v2, 0x0

    .line 95
    invoke-direct {v1, v0, v2}, Lcom/google/android/gms/internal/ads/mp;-><init>(Lcom/google/android/gms/internal/ads/Ad;I)V

    .line 96
    .line 97
    .line 98
    return-object v1

    .line 99
    :pswitch_6
    new-instance v0, Lcom/google/android/gms/internal/ads/Yo;

    .line 100
    .line 101
    invoke-direct {v0}, Lcom/google/android/gms/internal/ads/Yo;-><init>()V

    .line 102
    .line 103
    .line 104
    return-object v0

    .line 105
    :pswitch_7
    new-instance v0, Lcom/google/android/gms/internal/ads/Co;

    .line 106
    .line 107
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 108
    .line 109
    .line 110
    return-object v0

    .line 111
    :pswitch_8
    sget-object v0, Lcom/google/android/gms/internal/ads/Bd;->a:Lcom/google/android/gms/internal/ads/Ad;

    .line 112
    .line 113
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Ct;->C(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    new-instance v1, Lcom/google/android/gms/internal/ads/ro;

    .line 117
    .line 118
    invoke-direct {v1, v0}, Lcom/google/android/gms/internal/ads/ro;-><init>(Lcom/google/android/gms/internal/ads/Wv;)V

    .line 119
    .line 120
    .line 121
    return-object v1

    .line 122
    :pswitch_9
    new-instance v0, Lcom/google/android/gms/internal/ads/Km;

    .line 123
    .line 124
    invoke-direct {v0}, Lcom/google/android/gms/internal/ads/Km;-><init>()V

    .line 125
    .line 126
    .line 127
    return-object v0

    .line 128
    :pswitch_a
    sget-object v0, LA1/r;->A:LA1/r;

    .line 129
    .line 130
    iget-object v0, v0, LA1/r;->c:Lcom/google/android/gms/ads/internal/util/J;

    .line 131
    .line 132
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Ct;->C(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    return-object v0

    .line 144
    :pswitch_b
    new-instance v0, Lcom/google/android/gms/internal/ads/Fl;

    .line 145
    .line 146
    invoke-direct {v0}, Lcom/google/android/gms/internal/ads/Fl;-><init>()V

    .line 147
    .line 148
    .line 149
    return-object v0

    .line 150
    :pswitch_c
    new-instance v0, Lcom/google/android/gms/internal/ads/ll;

    .line 151
    .line 152
    sget-object v1, Lcom/google/android/gms/internal/ads/or;->J:Lcom/google/android/gms/internal/ads/or;

    .line 153
    .line 154
    const-string v2, "t_load_as"

    .line 155
    .line 156
    invoke-direct {v0, v1, v2}, Lcom/google/android/gms/internal/ads/ll;-><init>(Lcom/google/android/gms/internal/ads/or;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    return-object v0

    .line 160
    :pswitch_d
    new-instance v0, Lcom/google/android/gms/internal/ads/ll;

    .line 161
    .line 162
    sget-object v1, Lcom/google/android/gms/internal/ads/or;->l:Lcom/google/android/gms/internal/ads/or;

    .line 163
    .line 164
    const-string v2, "ttc"

    .line 165
    .line 166
    invoke-direct {v0, v1, v2}, Lcom/google/android/gms/internal/ads/ll;-><init>(Lcom/google/android/gms/internal/ads/or;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    return-object v0

    .line 170
    :pswitch_e
    new-instance v0, Lcom/google/android/gms/internal/ads/cl;

    .line 171
    .line 172
    const/16 v1, 0x12

    .line 173
    .line 174
    const/16 v2, 0x3ee

    .line 175
    .line 176
    const/16 v3, 0x11

    .line 177
    .line 178
    invoke-direct {v0, v3, v1, v2}, Lcom/google/android/gms/internal/ads/cl;-><init>(III)V

    .line 179
    .line 180
    .line 181
    return-object v0

    .line 182
    :pswitch_f
    new-instance v0, Lcom/google/android/gms/internal/ads/cl;

    .line 183
    .line 184
    const/16 v1, 0x10

    .line 185
    .line 186
    const/16 v2, 0x3ed

    .line 187
    .line 188
    const/16 v3, 0xf

    .line 189
    .line 190
    invoke-direct {v0, v3, v1, v2}, Lcom/google/android/gms/internal/ads/cl;-><init>(III)V

    .line 191
    .line 192
    .line 193
    return-object v0

    .line 194
    :pswitch_10
    new-instance v0, Lcom/google/android/gms/internal/ads/cl;

    .line 195
    .line 196
    const/16 v1, 0x3ea

    .line 197
    .line 198
    const/16 v2, 0x3eb

    .line 199
    .line 200
    const/16 v3, 0x3e9

    .line 201
    .line 202
    invoke-direct {v0, v3, v1, v2}, Lcom/google/android/gms/internal/ads/cl;-><init>(III)V

    .line 203
    .line 204
    .line 205
    return-object v0

    .line 206
    :pswitch_11
    new-instance v0, Lcom/google/android/gms/internal/ads/cl;

    .line 207
    .line 208
    const/16 v1, 0xe

    .line 209
    .line 210
    const/16 v2, 0x3ec

    .line 211
    .line 212
    const/16 v3, 0xd

    .line 213
    .line 214
    invoke-direct {v0, v3, v1, v2}, Lcom/google/android/gms/internal/ads/cl;-><init>(III)V

    .line 215
    .line 216
    .line 217
    return-object v0

    .line 218
    :pswitch_12
    new-instance v0, Lcom/google/android/gms/internal/ads/cl;

    .line 219
    .line 220
    const/16 v1, 0x14

    .line 221
    .line 222
    const/16 v2, 0x3f0

    .line 223
    .line 224
    const/16 v3, 0x13

    .line 225
    .line 226
    invoke-direct {v0, v3, v1, v2}, Lcom/google/android/gms/internal/ads/cl;-><init>(III)V

    .line 227
    .line 228
    .line 229
    return-object v0

    .line 230
    :pswitch_13
    new-instance v0, Lcom/google/android/gms/internal/ads/cl;

    .line 231
    .line 232
    const/16 v1, 0xc

    .line 233
    .line 234
    const/16 v2, 0x3ef

    .line 235
    .line 236
    const/16 v3, 0xb

    .line 237
    .line 238
    invoke-direct {v0, v3, v1, v2}, Lcom/google/android/gms/internal/ads/cl;-><init>(III)V

    .line 239
    .line 240
    .line 241
    return-object v0

    .line 242
    :pswitch_14
    sget-object v0, Lcom/google/android/gms/internal/ads/Bd;->a:Lcom/google/android/gms/internal/ads/Ad;

    .line 243
    .line 244
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Ct;->C(Ljava/lang/Object;)V

    .line 245
    .line 246
    .line 247
    new-instance v1, Lcom/google/android/gms/internal/ads/al;

    .line 248
    .line 249
    invoke-direct {v1, v0}, Lcom/google/android/gms/internal/ads/al;-><init>(Lcom/google/android/gms/internal/ads/Wv;)V

    .line 250
    .line 251
    .line 252
    return-object v1

    .line 253
    :pswitch_15
    new-instance v0, Lcom/google/android/gms/internal/ads/Wk;

    .line 254
    .line 255
    invoke-direct {v0}, Lcom/google/android/gms/internal/ads/Wk;-><init>()V

    .line 256
    .line 257
    .line 258
    return-object v0

    .line 259
    :pswitch_16
    new-instance v0, Lcom/google/android/gms/internal/ads/Uk;

    .line 260
    .line 261
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 262
    .line 263
    .line 264
    return-object v0

    .line 265
    :pswitch_17
    new-instance v0, Lcom/google/android/gms/internal/ads/Gk;

    .line 266
    .line 267
    invoke-direct {v0}, Lcom/google/android/gms/internal/ads/Gk;-><init>()V

    .line 268
    .line 269
    .line 270
    return-object v0

    .line 271
    :pswitch_18
    const/4 v0, 0x0

    .line 272
    return-object v0

    .line 273
    :pswitch_19
    const/4 v0, 0x0

    .line 274
    return-object v0

    .line 275
    :pswitch_1a
    const/4 v0, 0x0

    .line 276
    return-object v0

    .line 277
    :pswitch_1b
    new-instance v0, Lcom/google/android/gms/internal/ads/Bo;

    .line 278
    .line 279
    invoke-direct {v0}, Lcom/google/android/gms/internal/ads/Bo;-><init>()V

    .line 280
    .line 281
    .line 282
    return-object v0

    .line 283
    :pswitch_1c
    const/4 v0, 0x0

    .line 284
    return-object v0

    .line 285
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
