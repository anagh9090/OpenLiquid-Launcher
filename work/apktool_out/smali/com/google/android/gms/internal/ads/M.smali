.class public Lcom/google/android/gms/internal/ads/M;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/V;


# instance fields
.field public final synthetic a:I

.field public final b:J

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(JJ)V
    .locals 2

    const/4 v0, 0x1

    iput v0, p0, Lcom/google/android/gms/internal/ads/M;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lcom/google/android/gms/internal/ads/M;->b:J

    const-wide/16 p1, 0x0

    cmp-long v0, p3, p1

    new-instance v1, Lcom/google/android/gms/internal/ads/U;

    if-nez v0, :cond_0

    sget-object p1, Lcom/google/android/gms/internal/ads/W;->c:Lcom/google/android/gms/internal/ads/W;

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/google/android/gms/internal/ads/W;

    invoke-direct {v0, p1, p2, p3, p4}, Lcom/google/android/gms/internal/ads/W;-><init>(JJ)V

    move-object p1, v0

    :goto_0
    invoke-direct {v1, p1, p1}, Lcom/google/android/gms/internal/ads/U;-><init>(Lcom/google/android/gms/internal/ads/W;Lcom/google/android/gms/internal/ads/W;)V

    iput-object v1, p0, Lcom/google/android/gms/internal/ads/M;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;JI)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/google/android/gms/internal/ads/M;->a:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/M;->c:Ljava/lang/Object;

    iput-wide p2, p0, Lcom/google/android/gms/internal/ads/M;->b:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b()J
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/M;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lcom/google/android/gms/internal/ads/M;->b:J

    .line 7
    .line 8
    return-wide v0

    .line 9
    :pswitch_0
    iget-wide v0, p0, Lcom/google/android/gms/internal/ads/M;->b:J

    .line 10
    .line 11
    return-wide v0

    .line 12
    :pswitch_1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/M;->c:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lcom/google/android/gms/internal/ads/N;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/N;->a()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    return-wide v0

    .line 21
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final d(J)Lcom/google/android/gms/internal/ads/U;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    iget v3, v0, Lcom/google/android/gms/internal/ads/M;->a:I

    .line 6
    .line 7
    packed-switch v3, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/M;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v3, Lcom/google/android/gms/internal/ads/i0;

    .line 13
    .line 14
    iget-object v4, v3, Lcom/google/android/gms/internal/ads/i0;->i:[Lcom/google/android/gms/internal/ads/l0;

    .line 15
    .line 16
    const/4 v5, 0x0

    .line 17
    aget-object v4, v4, v5

    .line 18
    .line 19
    invoke-virtual {v4, v1, v2}, Lcom/google/android/gms/internal/ads/l0;->a(J)Lcom/google/android/gms/internal/ads/U;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    const/4 v5, 0x1

    .line 24
    :goto_0
    iget-object v6, v3, Lcom/google/android/gms/internal/ads/i0;->i:[Lcom/google/android/gms/internal/ads/l0;

    .line 25
    .line 26
    array-length v7, v6

    .line 27
    if-ge v5, v7, :cond_1

    .line 28
    .line 29
    aget-object v6, v6, v5

    .line 30
    .line 31
    invoke-virtual {v6, v1, v2}, Lcom/google/android/gms/internal/ads/l0;->a(J)Lcom/google/android/gms/internal/ads/U;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    iget-object v7, v6, Lcom/google/android/gms/internal/ads/U;->a:Lcom/google/android/gms/internal/ads/W;

    .line 36
    .line 37
    iget-wide v7, v7, Lcom/google/android/gms/internal/ads/W;->b:J

    .line 38
    .line 39
    iget-object v9, v4, Lcom/google/android/gms/internal/ads/U;->a:Lcom/google/android/gms/internal/ads/W;

    .line 40
    .line 41
    iget-wide v9, v9, Lcom/google/android/gms/internal/ads/W;->b:J

    .line 42
    .line 43
    cmp-long v11, v7, v9

    .line 44
    .line 45
    if-gez v11, :cond_0

    .line 46
    .line 47
    move-object v4, v6

    .line 48
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    return-object v4

    .line 52
    :pswitch_0
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/M;->c:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v1, Lcom/google/android/gms/internal/ads/U;

    .line 55
    .line 56
    return-object v1

    .line 57
    :pswitch_1
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/M;->c:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v3, Lcom/google/android/gms/internal/ads/N;

    .line 60
    .line 61
    iget-object v4, v3, Lcom/google/android/gms/internal/ads/N;->k:Lcom/google/android/gms/internal/ads/Ob;

    .line 62
    .line 63
    invoke-static {v4}, Lcom/google/android/gms/internal/ads/K;->w(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    iget-object v4, v3, Lcom/google/android/gms/internal/ads/N;->k:Lcom/google/android/gms/internal/ads/Ob;

    .line 67
    .line 68
    iget-object v5, v4, Lcom/google/android/gms/internal/ads/Ob;->l:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v5, [J

    .line 71
    .line 72
    iget v6, v3, Lcom/google/android/gms/internal/ads/N;->e:I

    .line 73
    .line 74
    int-to-long v6, v6

    .line 75
    mul-long v6, v6, v1

    .line 76
    .line 77
    const-wide/32 v8, 0xf4240

    .line 78
    .line 79
    .line 80
    div-long/2addr v6, v8

    .line 81
    const-wide/16 v10, -0x1

    .line 82
    .line 83
    iget-wide v12, v3, Lcom/google/android/gms/internal/ads/N;->j:J

    .line 84
    .line 85
    add-long/2addr v12, v10

    .line 86
    invoke-static {v6, v7, v12, v13}, Ljava/lang/Math;->min(JJ)J

    .line 87
    .line 88
    .line 89
    move-result-wide v6

    .line 90
    const-wide/16 v10, 0x0

    .line 91
    .line 92
    invoke-static {v10, v11, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 93
    .line 94
    .line 95
    move-result-wide v6

    .line 96
    const/4 v12, 0x0

    .line 97
    invoke-static {v5, v6, v7, v12}, Lcom/google/android/gms/internal/ads/sp;->l([JJZ)I

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    const/4 v7, -0x1

    .line 102
    if-ne v6, v7, :cond_2

    .line 103
    .line 104
    move-wide v12, v10

    .line 105
    goto :goto_1

    .line 106
    :cond_2
    aget-wide v12, v5, v6

    .line 107
    .line 108
    :goto_1
    iget-object v4, v4, Lcom/google/android/gms/internal/ads/Ob;->m:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v4, [J

    .line 111
    .line 112
    if-ne v6, v7, :cond_3

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_3
    aget-wide v10, v4, v6

    .line 116
    .line 117
    :goto_2
    iget v3, v3, Lcom/google/android/gms/internal/ads/N;->e:I

    .line 118
    .line 119
    mul-long v12, v12, v8

    .line 120
    .line 121
    int-to-long v14, v3

    .line 122
    div-long/2addr v12, v14

    .line 123
    new-instance v14, Lcom/google/android/gms/internal/ads/W;

    .line 124
    .line 125
    move-wide v15, v8

    .line 126
    const/4 v9, -0x1

    .line 127
    iget-wide v7, v0, Lcom/google/android/gms/internal/ads/M;->b:J

    .line 128
    .line 129
    add-long/2addr v10, v7

    .line 130
    invoke-direct {v14, v12, v13, v10, v11}, Lcom/google/android/gms/internal/ads/W;-><init>(JJ)V

    .line 131
    .line 132
    .line 133
    cmp-long v10, v12, v1

    .line 134
    .line 135
    if-eqz v10, :cond_5

    .line 136
    .line 137
    array-length v1, v5

    .line 138
    add-int/2addr v1, v9

    .line 139
    if-ne v6, v1, :cond_4

    .line 140
    .line 141
    goto :goto_3

    .line 142
    :cond_4
    add-int/lit8 v6, v6, 0x1

    .line 143
    .line 144
    aget-wide v1, v5, v6

    .line 145
    .line 146
    aget-wide v5, v4, v6

    .line 147
    .line 148
    mul-long v1, v1, v15

    .line 149
    .line 150
    int-to-long v3, v3

    .line 151
    div-long/2addr v1, v3

    .line 152
    new-instance v3, Lcom/google/android/gms/internal/ads/W;

    .line 153
    .line 154
    add-long/2addr v7, v5

    .line 155
    invoke-direct {v3, v1, v2, v7, v8}, Lcom/google/android/gms/internal/ads/W;-><init>(JJ)V

    .line 156
    .line 157
    .line 158
    new-instance v1, Lcom/google/android/gms/internal/ads/U;

    .line 159
    .line 160
    invoke-direct {v1, v14, v3}, Lcom/google/android/gms/internal/ads/U;-><init>(Lcom/google/android/gms/internal/ads/W;Lcom/google/android/gms/internal/ads/W;)V

    .line 161
    .line 162
    .line 163
    goto :goto_4

    .line 164
    :cond_5
    :goto_3
    new-instance v1, Lcom/google/android/gms/internal/ads/U;

    .line 165
    .line 166
    invoke-direct {v1, v14, v14}, Lcom/google/android/gms/internal/ads/U;-><init>(Lcom/google/android/gms/internal/ads/W;Lcom/google/android/gms/internal/ads/W;)V

    .line 167
    .line 168
    .line 169
    :goto_4
    return-object v1

    .line 170
    nop

    .line 171
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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

.method public final g()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/M;->a:I

    packed-switch v0, :pswitch_data_0

    const/4 v0, 0x1

    return v0

    :pswitch_0
    const/4 v0, 0x0

    return v0

    :pswitch_1
    const/4 v0, 0x1

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
