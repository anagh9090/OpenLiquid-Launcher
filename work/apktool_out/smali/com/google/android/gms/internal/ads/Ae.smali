.class public final synthetic Lcom/google/android/gms/internal/ads/Ae;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/Vs;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/google/android/gms/internal/ads/Be;

.field public final synthetic m:Ljava/lang/String;

.field public final synthetic n:Z


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/Be;Ljava/lang/String;ZI)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/google/android/gms/internal/ads/Ae;->k:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Ae;->l:Lcom/google/android/gms/internal/ads/Be;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/Ae;->m:Ljava/lang/String;

    iput-boolean p3, p0, Lcom/google/android/gms/internal/ads/Ae;->n:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b()Lcom/google/android/gms/internal/ads/at;
    .locals 11

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/Ae;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Ae;->l:Lcom/google/android/gms/internal/ads/Be;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    new-instance v6, Lcom/google/android/gms/internal/ads/oy;

    .line 12
    .line 13
    invoke-direct {v6}, Lcom/google/android/gms/internal/ads/oy;-><init>()V

    .line 14
    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    iget-boolean v2, p0, Lcom/google/android/gms/internal/ads/Ae;->n:Z

    .line 18
    .line 19
    if-eq v1, v2, :cond_0

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    move-object v7, v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object v7, v0

    .line 25
    :goto_0
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/Be;->n:Lcom/google/android/gms/internal/ads/Vd;

    .line 26
    .line 27
    iget v3, v0, Lcom/google/android/gms/internal/ads/Vd;->d:I

    .line 28
    .line 29
    new-instance v1, Lcom/google/android/gms/internal/ads/Kw;

    .line 30
    .line 31
    iget v4, v0, Lcom/google/android/gms/internal/ads/Vd;->e:I

    .line 32
    .line 33
    const/4 v5, 0x1

    .line 34
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/Ae;->m:Ljava/lang/String;

    .line 35
    .line 36
    invoke-direct/range {v1 .. v6}, Lcom/google/android/gms/internal/ads/Kw;-><init>(Ljava/lang/String;IIZLcom/google/android/gms/internal/ads/oy;)V

    .line 37
    .line 38
    .line 39
    if-eqz v7, :cond_1

    .line 40
    .line 41
    invoke-virtual {v1, v7}, Lcom/google/android/gms/internal/ads/Jr;->b(Lcom/google/android/gms/internal/ads/Vz;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    return-object v1

    .line 45
    :pswitch_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Ae;->l:Lcom/google/android/gms/internal/ads/Be;

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    const/4 v1, 0x1

    .line 51
    iget-boolean v2, p0, Lcom/google/android/gms/internal/ads/Ae;->n:Z

    .line 52
    .line 53
    if-eq v1, v2, :cond_2

    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    move-object v4, v1

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    move-object v4, v0

    .line 59
    :goto_1
    new-instance v2, Lcom/google/android/gms/internal/ads/we;

    .line 60
    .line 61
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/Be;->n:Lcom/google/android/gms/internal/ads/Vd;

    .line 62
    .line 63
    iget v5, v1, Lcom/google/android/gms/internal/ads/Vd;->d:I

    .line 64
    .line 65
    iget v7, v1, Lcom/google/android/gms/internal/ads/Vd;->h:I

    .line 66
    .line 67
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/Ae;->m:Ljava/lang/String;

    .line 68
    .line 69
    iget v6, v1, Lcom/google/android/gms/internal/ads/Vd;->e:I

    .line 70
    .line 71
    invoke-direct/range {v2 .. v7}, Lcom/google/android/gms/internal/ads/we;-><init>(Ljava/lang/String;Lcom/google/android/gms/internal/ads/Be;III)V

    .line 72
    .line 73
    .line 74
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 75
    .line 76
    invoke-direct {v1, v2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/Be;->D:Ljava/util/HashSet;

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    return-object v2

    .line 85
    :pswitch_1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Ae;->l:Lcom/google/android/gms/internal/ads/Be;

    .line 86
    .line 87
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    const/4 v1, 0x1

    .line 91
    iget-boolean v2, p0, Lcom/google/android/gms/internal/ads/Ae;->n:Z

    .line 92
    .line 93
    if-eq v1, v2, :cond_3

    .line 94
    .line 95
    const/4 v1, 0x0

    .line 96
    move-object v4, v1

    .line 97
    goto :goto_2

    .line 98
    :cond_3
    move-object v4, v0

    .line 99
    :goto_2
    new-instance v2, Lcom/google/android/gms/internal/ads/De;

    .line 100
    .line 101
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/Be;->n:Lcom/google/android/gms/internal/ads/Vd;

    .line 102
    .line 103
    iget v5, v0, Lcom/google/android/gms/internal/ads/Vd;->d:I

    .line 104
    .line 105
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/Ae;->m:Ljava/lang/String;

    .line 106
    .line 107
    iget-wide v7, v0, Lcom/google/android/gms/internal/ads/Vd;->m:J

    .line 108
    .line 109
    iget v6, v0, Lcom/google/android/gms/internal/ads/Vd;->e:I

    .line 110
    .line 111
    iget-wide v9, v0, Lcom/google/android/gms/internal/ads/Vd;->n:J

    .line 112
    .line 113
    invoke-direct/range {v2 .. v10}, Lcom/google/android/gms/internal/ads/De;-><init>(Ljava/lang/String;Lcom/google/android/gms/internal/ads/Be;IIJJ)V

    .line 114
    .line 115
    .line 116
    return-object v2

    .line 117
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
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
