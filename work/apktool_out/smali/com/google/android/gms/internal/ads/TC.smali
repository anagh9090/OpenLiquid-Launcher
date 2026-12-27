.class public final synthetic Lcom/google/android/gms/internal/ads/TC;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/Ul;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/google/android/gms/internal/ads/tD;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/tD;I)V
    .locals 0

    const/4 p2, 0x0

    iput p2, p0, Lcom/google/android/gms/internal/ads/TC;->k:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/TC;->l:Lcom/google/android/gms/internal/ads/tD;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/tD;IB)V
    .locals 0

    .line 2
    iput p2, p0, Lcom/google/android/gms/internal/ads/TC;->k:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/TC;->l:Lcom/google/android/gms/internal/ads/tD;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final k(Ljava/lang/Object;)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/TC;->l:Lcom/google/android/gms/internal/ads/tD;

    .line 3
    .line 4
    iget v2, p0, Lcom/google/android/gms/internal/ads/TC;->k:I

    .line 5
    .line 6
    check-cast p1, Lcom/google/android/gms/internal/ads/HD;

    .line 7
    .line 8
    packed-switch v2, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    sget v0, Lcom/google/android/gms/internal/ads/ZC;->g0:I

    .line 12
    .line 13
    iget v0, v1, Lcom/google/android/gms/internal/ads/tD;->e:I

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/HD;->e()Lcom/google/android/gms/internal/ads/DD;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    new-instance v2, LJ0/n;

    .line 20
    .line 21
    invoke-direct {v2, v1, v0}, LJ0/n;-><init>(Lcom/google/android/gms/internal/ads/DD;I)V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    invoke-virtual {p1, v1, v0, v2}, Lcom/google/android/gms/internal/ads/HD;->i(Lcom/google/android/gms/internal/ads/DD;ILcom/google/android/gms/internal/ads/Ul;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :pswitch_0
    sget v0, Lcom/google/android/gms/internal/ads/ZC;->g0:I

    .line 30
    .line 31
    iget-boolean v0, v1, Lcom/google/android/gms/internal/ads/tD;->g:Z

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/HD;->e()Lcom/google/android/gms/internal/ads/DD;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    new-instance v1, Lcom/google/android/gms/internal/ads/Gy;

    .line 38
    .line 39
    const/16 v2, 0x1a

    .line 40
    .line 41
    invoke-direct {v1, v2}, Lcom/google/android/gms/internal/ads/Gy;-><init>(I)V

    .line 42
    .line 43
    .line 44
    const/4 v2, 0x3

    .line 45
    invoke-virtual {p1, v0, v2, v1}, Lcom/google/android/gms/internal/ads/HD;->i(Lcom/google/android/gms/internal/ads/DD;ILcom/google/android/gms/internal/ads/Ul;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :pswitch_1
    sget v0, Lcom/google/android/gms/internal/ads/ZC;->g0:I

    .line 50
    .line 51
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/tD;->f:Lcom/google/android/gms/internal/ads/PC;

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Lcom/google/android/gms/internal/ads/HD;->m(Lcom/google/android/gms/internal/ads/La;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :pswitch_2
    sget v0, Lcom/google/android/gms/internal/ads/ZC;->g0:I

    .line 58
    .line 59
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/tD;->n:Lcom/google/android/gms/internal/ads/Ya;

    .line 60
    .line 61
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/HD;->e()Lcom/google/android/gms/internal/ads/DD;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    new-instance v1, Lcom/google/android/gms/internal/ads/Gy;

    .line 66
    .line 67
    const/16 v2, 0x17

    .line 68
    .line 69
    invoke-direct {v1, v2}, Lcom/google/android/gms/internal/ads/Gy;-><init>(I)V

    .line 70
    .line 71
    .line 72
    const/16 v2, 0xc

    .line 73
    .line 74
    invoke-virtual {p1, v0, v2, v1}, Lcom/google/android/gms/internal/ads/HD;->i(Lcom/google/android/gms/internal/ads/DD;ILcom/google/android/gms/internal/ads/Ul;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :pswitch_3
    sget v0, Lcom/google/android/gms/internal/ads/ZC;->g0:I

    .line 79
    .line 80
    iget v0, v1, Lcom/google/android/gms/internal/ads/tD;->m:I

    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/HD;->e()Lcom/google/android/gms/internal/ads/DD;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    new-instance v1, Lcom/google/android/gms/internal/ads/FD;

    .line 87
    .line 88
    const/16 v2, 0xb

    .line 89
    .line 90
    invoke-direct {v1, v2}, Lcom/google/android/gms/internal/ads/FD;-><init>(I)V

    .line 91
    .line 92
    .line 93
    const/4 v2, 0x6

    .line 94
    invoke-virtual {p1, v0, v2, v1}, Lcom/google/android/gms/internal/ads/HD;->i(Lcom/google/android/gms/internal/ads/DD;ILcom/google/android/gms/internal/ads/Ul;)V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :pswitch_4
    sget v2, Lcom/google/android/gms/internal/ads/ZC;->g0:I

    .line 99
    .line 100
    iget-object v1, v1, Lcom/google/android/gms/internal/ads/tD;->a:Lcom/google/android/gms/internal/ads/ce;

    .line 101
    .line 102
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/HD;->q:Lcom/google/android/gms/internal/ads/BD;

    .line 103
    .line 104
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    iget-object v2, p1, Lcom/google/android/gms/internal/ads/HD;->n:Lcom/google/android/gms/internal/ads/g6;

    .line 108
    .line 109
    iget-object v3, v2, Lcom/google/android/gms/internal/ads/g6;->l:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast v3, Lcom/google/android/gms/internal/ads/ru;

    .line 112
    .line 113
    iget-object v4, v2, Lcom/google/android/gms/internal/ads/g6;->o:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v4, Lcom/google/android/gms/internal/ads/wF;

    .line 116
    .line 117
    iget-object v5, v2, Lcom/google/android/gms/internal/ads/g6;->k:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v5, Lcom/google/android/gms/internal/ads/Gd;

    .line 120
    .line 121
    invoke-static {v1, v3, v4, v5}, Lcom/google/android/gms/internal/ads/g6;->w(Lcom/google/android/gms/internal/ads/BD;Lcom/google/android/gms/internal/ads/ru;Lcom/google/android/gms/internal/ads/wF;Lcom/google/android/gms/internal/ads/Gd;)Lcom/google/android/gms/internal/ads/wF;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    iput-object v3, v2, Lcom/google/android/gms/internal/ads/g6;->n:Ljava/lang/Object;

    .line 126
    .line 127
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/BD;->e1()Lcom/google/android/gms/internal/ads/ce;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/ads/g6;->z(Lcom/google/android/gms/internal/ads/ce;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/HD;->e()Lcom/google/android/gms/internal/ads/DD;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    new-instance v2, Lcom/google/android/gms/internal/ads/FD;

    .line 139
    .line 140
    invoke-direct {v2, v0}, Lcom/google/android/gms/internal/ads/FD;-><init>(I)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p1, v1, v0, v2}, Lcom/google/android/gms/internal/ads/HD;->i(Lcom/google/android/gms/internal/ads/DD;ILcom/google/android/gms/internal/ads/Ul;)V

    .line 144
    .line 145
    .line 146
    return-void

    .line 147
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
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
