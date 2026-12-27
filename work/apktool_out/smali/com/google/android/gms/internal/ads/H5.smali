.class public final Lcom/google/android/gms/internal/ads/H5;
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
    iput p1, p0, Lcom/google/android/gms/internal/ads/H5;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(IZ)V
    .locals 0

    .line 2
    iput p1, p0, Lcom/google/android/gms/internal/ads/H5;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final e()Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/H5;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "native"

    .line 7
    .line 8
    return-object v0

    .line 9
    :pswitch_0
    sget-object v0, Lcom/google/android/gms/internal/ads/q6;->r:Lcom/google/android/gms/internal/ads/q6;

    .line 10
    .line 11
    return-object v0

    .line 12
    :pswitch_1
    const-string v0, "interstitial"

    .line 13
    .line 14
    return-object v0

    .line 15
    :pswitch_2
    sget-object v0, Lcom/google/android/gms/internal/ads/q6;->o:Lcom/google/android/gms/internal/ads/q6;

    .line 16
    .line 17
    return-object v0

    .line 18
    :pswitch_3
    new-instance v0, Lcom/google/android/gms/internal/ads/Ii;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    return-object v0

    .line 24
    :pswitch_4
    sget-object v0, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 25
    .line 26
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Ct;->C(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-object v0

    .line 30
    :pswitch_5
    sget-object v0, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 31
    .line 32
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Ct;->C(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-object v0

    .line 36
    :pswitch_6
    sget-object v0, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 37
    .line 38
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Ct;->C(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    return-object v0

    .line 42
    :pswitch_7
    sget-object v0, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 43
    .line 44
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Ct;->C(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    return-object v0

    .line 48
    :pswitch_8
    sget-object v0, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 49
    .line 50
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Ct;->C(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return-object v0

    .line 54
    :pswitch_9
    sget-object v0, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 55
    .line 56
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Ct;->C(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    return-object v0

    .line 60
    :pswitch_a
    sget-object v0, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 61
    .line 62
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Ct;->C(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    return-object v0

    .line 66
    :pswitch_b
    new-instance v0, Lcom/google/android/gms/internal/ads/si;

    .line 67
    .line 68
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 69
    .line 70
    .line 71
    sget-object v1, Lcom/google/android/gms/internal/ads/u7;->X0:Lcom/google/android/gms/internal/ads/r7;

    .line 72
    .line 73
    sget-object v2, LB1/r;->d:LB1/r;

    .line 74
    .line 75
    iget-object v3, v2, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 76
    .line 77
    invoke-virtual {v3, v1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    check-cast v1, Ljava/lang/Integer;

    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    iput v1, v0, Lcom/google/android/gms/internal/ads/si;->k:I

    .line 88
    .line 89
    sget-object v1, Lcom/google/android/gms/internal/ads/u7;->Pb:Lcom/google/android/gms/internal/ads/r7;

    .line 90
    .line 91
    iget-object v2, v2, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 92
    .line 93
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    check-cast v1, Ljava/lang/Integer;

    .line 98
    .line 99
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    iput v1, v0, Lcom/google/android/gms/internal/ads/si;->l:I

    .line 104
    .line 105
    return-object v0

    .line 106
    :pswitch_c
    new-instance v0, Lcom/google/android/gms/internal/ads/mi;

    .line 107
    .line 108
    invoke-direct {v0}, Lcom/google/android/gms/internal/ads/mi;-><init>()V

    .line 109
    .line 110
    .line 111
    return-object v0

    .line 112
    :pswitch_d
    new-instance v0, Lcom/google/android/gms/internal/ads/mh;

    .line 113
    .line 114
    invoke-direct {v0}, Lcom/google/android/gms/internal/ads/mh;-><init>()V

    .line 115
    .line 116
    .line 117
    return-object v0

    .line 118
    :pswitch_e
    const-string v0, "banner"

    .line 119
    .line 120
    return-object v0

    .line 121
    :pswitch_f
    sget-object v0, Lcom/google/android/gms/internal/ads/q6;->m:Lcom/google/android/gms/internal/ads/q6;

    .line 122
    .line 123
    return-object v0

    .line 124
    :pswitch_10
    const-string v0, "app_open_ad"

    .line 125
    .line 126
    return-object v0

    .line 127
    :pswitch_11
    sget-object v0, Lcom/google/android/gms/internal/ads/q6;->v:Lcom/google/android/gms/internal/ads/q6;

    .line 128
    .line 129
    return-object v0

    .line 130
    :pswitch_12
    new-instance v0, Lcom/google/android/gms/internal/ads/Xf;

    .line 131
    .line 132
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 133
    .line 134
    .line 135
    return-object v0

    .line 136
    :pswitch_13
    sget-object v0, LA1/r;->A:LA1/r;

    .line 137
    .line 138
    iget-object v0, v0, LA1/r;->w:Lcom/google/android/gms/internal/ads/dd;

    .line 139
    .line 140
    return-object v0

    .line 141
    :pswitch_14
    new-instance v0, Lcom/google/android/gms/internal/ads/ca;

    .line 142
    .line 143
    const/16 v1, 0xc

    .line 144
    .line 145
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/ads/ca;-><init>(I)V

    .line 146
    .line 147
    .line 148
    return-object v0

    .line 149
    :pswitch_15
    new-instance v0, Lcom/google/android/gms/internal/ads/ca;

    .line 150
    .line 151
    const/16 v1, 0x9

    .line 152
    .line 153
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/ads/ca;-><init>(I)V

    .line 154
    .line 155
    .line 156
    return-object v0

    .line 157
    :pswitch_16
    new-instance v0, Lcom/google/android/gms/internal/ads/q;

    .line 158
    .line 159
    const/16 v1, 0x1a

    .line 160
    .line 161
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/ads/q;-><init>(I)V

    .line 162
    .line 163
    .line 164
    return-object v0

    .line 165
    :pswitch_17
    invoke-static {}, Lm2/h;->g0()Lm2/h;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    return-object v0

    .line 170
    :pswitch_18
    new-instance v0, Ljava/util/ArrayDeque;

    .line 171
    .line 172
    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    .line 173
    .line 174
    .line 175
    return-object v0

    .line 176
    :pswitch_19
    sget-object v0, LB1/p;->f:LB1/p;

    .line 177
    .line 178
    iget-object v0, v0, LB1/p;->c:Ljava/lang/String;

    .line 179
    .line 180
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Ct;->C(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    return-object v0

    .line 184
    :pswitch_1a
    new-instance v0, Landroid/content/Intent;

    .line 185
    .line 186
    const-string v1, "android.intent.action.VIEW"

    .line 187
    .line 188
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    const-string v1, "com.android.vending"

    .line 192
    .line 193
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 194
    .line 195
    .line 196
    const-string v1, "https://play.google.com/d"

    .line 197
    .line 198
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 203
    .line 204
    .line 205
    return-object v0

    .line 206
    :pswitch_1b
    sget-object v0, LA1/r;->A:LA1/r;

    .line 207
    .line 208
    iget-object v0, v0, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 209
    .line 210
    return-object v0

    .line 211
    :pswitch_1c
    new-instance v0, Lcom/google/android/gms/internal/ads/G5;

    .line 212
    .line 213
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 214
    .line 215
    .line 216
    return-object v0

    .line 217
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
