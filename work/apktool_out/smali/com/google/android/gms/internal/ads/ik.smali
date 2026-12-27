.class public final synthetic Lcom/google/android/gms/internal/ads/ik;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/Gv;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LB1/Y0;

.field public final synthetic c:Lcom/google/android/gms/internal/ads/zq;

.field public final synthetic d:Lcom/google/android/gms/internal/ads/Bq;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;LB1/Y0;Lcom/google/android/gms/internal/ads/zq;Lcom/google/android/gms/internal/ads/Bq;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput p7, p0, Lcom/google/android/gms/internal/ads/ik;->a:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ik;->g:Ljava/lang/Object;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/ik;->b:LB1/Y0;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/ik;->c:Lcom/google/android/gms/internal/ads/zq;

    iput-object p4, p0, Lcom/google/android/gms/internal/ads/ik;->d:Lcom/google/android/gms/internal/ads/Bq;

    iput-object p5, p0, Lcom/google/android/gms/internal/ads/ik;->e:Ljava/lang/String;

    iput-object p6, p0, Lcom/google/android/gms/internal/ads/ik;->f:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final k(Ljava/lang/Object;)LW2/a;
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lcom/google/android/gms/internal/ads/ik;->a:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/ik;->g:Ljava/lang/Object;

    .line 9
    .line 10
    move-object v3, v1

    .line 11
    check-cast v3, Lcom/google/android/gms/internal/ads/qk;

    .line 12
    .line 13
    iget-object v1, v3, Lcom/google/android/gms/internal/ads/qk;->c:Lcom/google/android/gms/internal/ads/Rk;

    .line 14
    .line 15
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/ik;->b:LB1/Y0;

    .line 16
    .line 17
    iget-object v4, v0, Lcom/google/android/gms/internal/ads/ik;->c:Lcom/google/android/gms/internal/ads/zq;

    .line 18
    .line 19
    iget-object v5, v0, Lcom/google/android/gms/internal/ads/ik;->d:Lcom/google/android/gms/internal/ads/Bq;

    .line 20
    .line 21
    invoke-virtual {v1, v2, v4, v5}, Lcom/google/android/gms/internal/ads/Rk;->a(LB1/Y0;Lcom/google/android/gms/internal/ads/zq;Lcom/google/android/gms/internal/ads/Bq;)Lcom/google/android/gms/internal/ads/Qe;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    new-instance v5, Lcom/google/android/gms/internal/ads/l6;

    .line 26
    .line 27
    invoke-direct {v5, v4}, Lcom/google/android/gms/internal/ads/l6;-><init>(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object v1, v3, Lcom/google/android/gms/internal/ads/qk;->a:Lcom/google/android/gms/internal/ads/Iq;

    .line 31
    .line 32
    iget-object v2, v4, Lcom/google/android/gms/internal/ads/Qe;->k:Lcom/google/android/gms/internal/ads/Se;

    .line 33
    .line 34
    iget-object v1, v1, Lcom/google/android/gms/internal/ads/Iq;->b:Lcom/google/android/gms/internal/ads/L9;

    .line 35
    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    invoke-virtual {v3, v4}, Lcom/google/android/gms/internal/ads/qk;->a(Lcom/google/android/gms/internal/ads/Qe;)V

    .line 39
    .line 40
    .line 41
    new-instance v1, LI2/F;

    .line 42
    .line 43
    const/4 v6, 0x5

    .line 44
    const/4 v7, 0x0

    .line 45
    invoke-direct {v1, v6, v7, v7}, LI2/F;-><init>(III)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4, v1}, Lcom/google/android/gms/internal/ads/Qe;->P0(LI2/F;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    iget-object v1, v3, Lcom/google/android/gms/internal/ads/qk;->d:Lcom/google/android/gms/internal/ads/Gk;

    .line 53
    .line 54
    iget-object v7, v1, Lcom/google/android/gms/internal/ads/Gk;->a:Lcom/google/android/gms/internal/ads/Ek;

    .line 55
    .line 56
    iget-object v6, v2, Lcom/google/android/gms/internal/ads/Se;->x:Lcom/google/android/gms/internal/ads/We;

    .line 57
    .line 58
    new-instance v14, LA1/a;

    .line 59
    .line 60
    iget-object v1, v3, Lcom/google/android/gms/internal/ads/qk;->e:Landroid/content/Context;

    .line 61
    .line 62
    const/4 v8, 0x0

    .line 63
    invoke-direct {v14, v1, v8}, LA1/a;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/ads/Uc;)V

    .line 64
    .line 65
    .line 66
    const/16 v22, 0x0

    .line 67
    .line 68
    const/16 v25, 0x0

    .line 69
    .line 70
    const/4 v12, 0x0

    .line 71
    const/4 v13, 0x0

    .line 72
    const/4 v15, 0x0

    .line 73
    const/16 v16, 0x0

    .line 74
    .line 75
    iget-object v1, v3, Lcom/google/android/gms/internal/ads/qk;->h:Lcom/google/android/gms/internal/ads/Qm;

    .line 76
    .line 77
    iget-object v8, v3, Lcom/google/android/gms/internal/ads/qk;->g:Lcom/google/android/gms/internal/ads/Nr;

    .line 78
    .line 79
    iget-object v9, v3, Lcom/google/android/gms/internal/ads/qk;->f:Lcom/google/android/gms/internal/ads/kl;

    .line 80
    .line 81
    const/16 v20, 0x0

    .line 82
    .line 83
    const/16 v23, 0x0

    .line 84
    .line 85
    const/16 v24, 0x0

    .line 86
    .line 87
    move-object/from16 v18, v8

    .line 88
    .line 89
    move-object v8, v7

    .line 90
    move-object/from16 v19, v9

    .line 91
    .line 92
    move-object v9, v7

    .line 93
    move-object v10, v7

    .line 94
    move-object v11, v7

    .line 95
    move-object/from16 v21, v7

    .line 96
    .line 97
    move-object/from16 v17, v1

    .line 98
    .line 99
    invoke-virtual/range {v6 .. v25}, Lcom/google/android/gms/internal/ads/We;->r(LB1/a;Lcom/google/android/gms/internal/ads/f9;LD1/j;Lcom/google/android/gms/internal/ads/g9;LD1/a;ZLcom/google/android/gms/internal/ads/p9;LA1/a;Lcom/google/android/gms/internal/ads/Yi;Lcom/google/android/gms/internal/ads/Uc;Lcom/google/android/gms/internal/ads/Qm;Lcom/google/android/gms/internal/ads/Nr;Lcom/google/android/gms/internal/ads/kl;Lcom/google/android/gms/internal/ads/n9;Lcom/google/android/gms/internal/ads/Ri;Lcom/google/android/gms/internal/ads/e9;Lcom/google/android/gms/internal/ads/e9;Lcom/google/android/gms/internal/ads/n9;Lcom/google/android/gms/internal/ads/cg;)V

    .line 100
    .line 101
    .line 102
    invoke-static {v4}, Lcom/google/android/gms/internal/ads/qk;->b(Lcom/google/android/gms/internal/ads/Qe;)V

    .line 103
    .line 104
    .line 105
    :goto_0
    iget-object v1, v2, Lcom/google/android/gms/internal/ads/Se;->x:Lcom/google/android/gms/internal/ads/We;

    .line 106
    .line 107
    new-instance v2, Lcom/google/android/gms/internal/ads/Qq;

    .line 108
    .line 109
    const/16 v6, 0x10

    .line 110
    .line 111
    const/4 v7, 0x0

    .line 112
    invoke-direct/range {v2 .. v7}, Lcom/google/android/gms/internal/ads/Qq;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 113
    .line 114
    .line 115
    iput-object v2, v1, Lcom/google/android/gms/internal/ads/We;->q:Lcom/google/android/gms/internal/ads/Ye;

    .line 116
    .line 117
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/ik;->e:Ljava/lang/String;

    .line 118
    .line 119
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/ik;->f:Ljava/lang/String;

    .line 120
    .line 121
    invoke-virtual {v4, v1, v2}, Lcom/google/android/gms/internal/ads/Qe;->H(Ljava/lang/String;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    return-object v5

    .line 125
    :pswitch_0
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/ik;->g:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast v1, Lcom/google/android/gms/internal/ads/kk;

    .line 128
    .line 129
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/kk;->j:Lcom/google/android/gms/internal/ads/Rk;

    .line 130
    .line 131
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/ik;->b:LB1/Y0;

    .line 132
    .line 133
    iget-object v4, v0, Lcom/google/android/gms/internal/ads/ik;->c:Lcom/google/android/gms/internal/ads/zq;

    .line 134
    .line 135
    iget-object v5, v0, Lcom/google/android/gms/internal/ads/ik;->d:Lcom/google/android/gms/internal/ads/Bq;

    .line 136
    .line 137
    invoke-virtual {v2, v3, v4, v5}, Lcom/google/android/gms/internal/ads/Rk;->a(LB1/Y0;Lcom/google/android/gms/internal/ads/zq;Lcom/google/android/gms/internal/ads/Bq;)Lcom/google/android/gms/internal/ads/Qe;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    new-instance v3, Lcom/google/android/gms/internal/ads/l6;

    .line 142
    .line 143
    invoke-direct {v3, v2}, Lcom/google/android/gms/internal/ads/l6;-><init>(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    iget-object v4, v1, Lcom/google/android/gms/internal/ads/kk;->l:Lcom/google/android/gms/internal/ads/Gk;

    .line 147
    .line 148
    iget-object v6, v4, Lcom/google/android/gms/internal/ads/Gk;->a:Lcom/google/android/gms/internal/ads/Ek;

    .line 149
    .line 150
    iget-object v4, v2, Lcom/google/android/gms/internal/ads/Qe;->k:Lcom/google/android/gms/internal/ads/Se;

    .line 151
    .line 152
    iget-object v5, v4, Lcom/google/android/gms/internal/ads/Se;->x:Lcom/google/android/gms/internal/ads/We;

    .line 153
    .line 154
    new-instance v13, LA1/a;

    .line 155
    .line 156
    iget-object v7, v1, Lcom/google/android/gms/internal/ads/kk;->a:Landroid/content/Context;

    .line 157
    .line 158
    const/4 v8, 0x0

    .line 159
    invoke-direct {v13, v7, v8}, LA1/a;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/ads/Uc;)V

    .line 160
    .line 161
    .line 162
    const/16 v21, 0x0

    .line 163
    .line 164
    const/16 v24, 0x0

    .line 165
    .line 166
    const/4 v11, 0x0

    .line 167
    const/4 v12, 0x0

    .line 168
    const/4 v14, 0x0

    .line 169
    const/4 v15, 0x0

    .line 170
    iget-object v7, v1, Lcom/google/android/gms/internal/ads/kk;->o:Lcom/google/android/gms/internal/ads/Qm;

    .line 171
    .line 172
    iget-object v8, v1, Lcom/google/android/gms/internal/ads/kk;->n:Lcom/google/android/gms/internal/ads/Nr;

    .line 173
    .line 174
    iget-object v1, v1, Lcom/google/android/gms/internal/ads/kk;->m:Lcom/google/android/gms/internal/ads/kl;

    .line 175
    .line 176
    const/16 v19, 0x0

    .line 177
    .line 178
    const/16 v22, 0x0

    .line 179
    .line 180
    const/16 v23, 0x0

    .line 181
    .line 182
    move-object/from16 v16, v7

    .line 183
    .line 184
    move-object v7, v6

    .line 185
    move-object/from16 v17, v8

    .line 186
    .line 187
    move-object v8, v6

    .line 188
    move-object v9, v6

    .line 189
    move-object v10, v6

    .line 190
    move-object/from16 v20, v6

    .line 191
    .line 192
    move-object/from16 v18, v1

    .line 193
    .line 194
    invoke-virtual/range {v5 .. v24}, Lcom/google/android/gms/internal/ads/We;->r(LB1/a;Lcom/google/android/gms/internal/ads/f9;LD1/j;Lcom/google/android/gms/internal/ads/g9;LD1/a;ZLcom/google/android/gms/internal/ads/p9;LA1/a;Lcom/google/android/gms/internal/ads/Yi;Lcom/google/android/gms/internal/ads/Uc;Lcom/google/android/gms/internal/ads/Qm;Lcom/google/android/gms/internal/ads/Nr;Lcom/google/android/gms/internal/ads/kl;Lcom/google/android/gms/internal/ads/n9;Lcom/google/android/gms/internal/ads/Ri;Lcom/google/android/gms/internal/ads/e9;Lcom/google/android/gms/internal/ads/e9;Lcom/google/android/gms/internal/ads/n9;Lcom/google/android/gms/internal/ads/cg;)V

    .line 195
    .line 196
    .line 197
    sget-object v1, Lcom/google/android/gms/internal/ads/l9;->s:Lcom/google/android/gms/internal/ads/h9;

    .line 198
    .line 199
    const-string v5, "/getNativeAdViewSignals"

    .line 200
    .line 201
    invoke-virtual {v2, v5, v1}, Lcom/google/android/gms/internal/ads/Qe;->K0(Ljava/lang/String;Lcom/google/android/gms/internal/ads/m9;)V

    .line 202
    .line 203
    .line 204
    sget-object v1, Lcom/google/android/gms/internal/ads/l9;->t:Lcom/google/android/gms/internal/ads/h9;

    .line 205
    .line 206
    const-string v5, "/getNativeClickMeta"

    .line 207
    .line 208
    invoke-virtual {v2, v5, v1}, Lcom/google/android/gms/internal/ads/Qe;->K0(Ljava/lang/String;Lcom/google/android/gms/internal/ads/m9;)V

    .line 209
    .line 210
    .line 211
    iget-object v1, v4, Lcom/google/android/gms/internal/ads/Se;->x:Lcom/google/android/gms/internal/ads/We;

    .line 212
    .line 213
    new-instance v4, Lcom/google/android/gms/internal/ads/jk;

    .line 214
    .line 215
    invoke-direct {v4, v3}, Lcom/google/android/gms/internal/ads/jk;-><init>(Lcom/google/android/gms/internal/ads/l6;)V

    .line 216
    .line 217
    .line 218
    iput-object v4, v1, Lcom/google/android/gms/internal/ads/We;->q:Lcom/google/android/gms/internal/ads/Ye;

    .line 219
    .line 220
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/ik;->e:Ljava/lang/String;

    .line 221
    .line 222
    iget-object v4, v0, Lcom/google/android/gms/internal/ads/ik;->f:Ljava/lang/String;

    .line 223
    .line 224
    invoke-virtual {v2, v1, v4}, Lcom/google/android/gms/internal/ads/Qe;->H(Ljava/lang/String;Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    return-object v3

    .line 228
    nop

    .line 229
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
