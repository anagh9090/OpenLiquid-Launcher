.class public final Lcom/google/android/gms/internal/ads/l1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/j1;


# instance fields
.field public final a:J

.field public final b:I

.field public final c:J

.field public final d:I

.field public final e:J

.field public final f:J

.field public final g:[J


# direct methods
.method public constructor <init>(JIJIJ[J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lcom/google/android/gms/internal/ads/l1;->a:J

    iput p3, p0, Lcom/google/android/gms/internal/ads/l1;->b:I

    iput-wide p4, p0, Lcom/google/android/gms/internal/ads/l1;->c:J

    iput p6, p0, Lcom/google/android/gms/internal/ads/l1;->d:I

    iput-wide p7, p0, Lcom/google/android/gms/internal/ads/l1;->e:J

    iput-object p9, p0, Lcom/google/android/gms/internal/ads/l1;->g:[J

    const-wide/16 p3, -0x1

    cmp-long p5, p7, p3

    if-nez p5, :cond_0

    goto :goto_0

    :cond_0
    add-long p3, p1, p7

    :goto_0
    iput-wide p3, p0, Lcom/google/android/gms/internal/ads/l1;->f:J

    return-void
.end method


# virtual methods
.method public final a(J)J
    .locals 13

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/l1;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    iget-wide v0, p0, Lcom/google/android/gms/internal/ads/l1;->a:J

    .line 8
    .line 9
    sub-long/2addr p1, v0

    .line 10
    iget v0, p0, Lcom/google/android/gms/internal/ads/l1;->b:I

    .line 11
    .line 12
    int-to-long v0, v0

    .line 13
    cmp-long v2, p1, v0

    .line 14
    .line 15
    if-gtz v2, :cond_0

    .line 16
    .line 17
    goto :goto_2

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/l1;->g:[J

    .line 19
    .line 20
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/K;->w(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    long-to-double p1, p1

    .line 24
    const-wide/high16 v1, 0x4070000000000000L    # 256.0

    .line 25
    .line 26
    mul-double p1, p1, v1

    .line 27
    .line 28
    iget-wide v1, p0, Lcom/google/android/gms/internal/ads/l1;->e:J

    .line 29
    .line 30
    long-to-double v1, v1

    .line 31
    div-double/2addr p1, v1

    .line 32
    double-to-long v1, p1

    .line 33
    const/4 v3, 0x1

    .line 34
    invoke-static {v0, v1, v2, v3}, Lcom/google/android/gms/internal/ads/sp;->l([JJZ)I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    int-to-long v2, v1

    .line 39
    iget-wide v4, p0, Lcom/google/android/gms/internal/ads/l1;->c:J

    .line 40
    .line 41
    mul-long v2, v2, v4

    .line 42
    .line 43
    const-wide/16 v6, 0x64

    .line 44
    .line 45
    div-long/2addr v2, v6

    .line 46
    aget-wide v8, v0, v1

    .line 47
    .line 48
    add-int/lit8 v10, v1, 0x1

    .line 49
    .line 50
    int-to-long v11, v10

    .line 51
    mul-long v4, v4, v11

    .line 52
    .line 53
    div-long/2addr v4, v6

    .line 54
    const/16 v6, 0x63

    .line 55
    .line 56
    if-ne v1, v6, :cond_1

    .line 57
    .line 58
    const-wide/16 v0, 0x100

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    aget-wide v6, v0, v10

    .line 62
    .line 63
    move-wide v0, v6

    .line 64
    :goto_0
    cmp-long v6, v8, v0

    .line 65
    .line 66
    if-nez v6, :cond_2

    .line 67
    .line 68
    const-wide/16 p1, 0x0

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_2
    long-to-double v6, v8

    .line 72
    sub-double/2addr p1, v6

    .line 73
    sub-long/2addr v0, v8

    .line 74
    long-to-double v0, v0

    .line 75
    div-double/2addr p1, v0

    .line 76
    :goto_1
    sub-long/2addr v4, v2

    .line 77
    long-to-double v0, v4

    .line 78
    mul-double p1, p1, v0

    .line 79
    .line 80
    invoke-static {p1, p2}, Ljava/lang/Math;->round(D)J

    .line 81
    .line 82
    .line 83
    move-result-wide p1

    .line 84
    add-long/2addr p1, v2

    .line 85
    return-wide p1

    .line 86
    :cond_3
    :goto_2
    const-wide/16 p1, 0x0

    .line 87
    .line 88
    return-wide p1
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
.end method

.method public final b()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/google/android/gms/internal/ads/l1;->c:J

    return-wide v0
.end method

.method public final d(J)Lcom/google/android/gms/internal/ads/U;
    .locals 14

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/l1;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    iget v3, p0, Lcom/google/android/gms/internal/ads/l1;->b:I

    .line 8
    .line 9
    iget-wide v4, p0, Lcom/google/android/gms/internal/ads/l1;->a:J

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Lcom/google/android/gms/internal/ads/U;

    .line 14
    .line 15
    new-instance v6, Lcom/google/android/gms/internal/ads/W;

    .line 16
    .line 17
    int-to-long v7, v3

    .line 18
    add-long/2addr v4, v7

    .line 19
    invoke-direct {v6, v1, v2, v4, v5}, Lcom/google/android/gms/internal/ads/W;-><init>(JJ)V

    .line 20
    .line 21
    .line 22
    invoke-direct {v0, v6, v6}, Lcom/google/android/gms/internal/ads/U;-><init>(Lcom/google/android/gms/internal/ads/W;Lcom/google/android/gms/internal/ads/W;)V

    .line 23
    .line 24
    .line 25
    return-object v0

    .line 26
    :cond_0
    iget-wide v6, p0, Lcom/google/android/gms/internal/ads/l1;->c:J

    .line 27
    .line 28
    move-wide v8, p1

    .line 29
    invoke-static {v8, v9, v6, v7}, Ljava/lang/Math;->min(JJ)J

    .line 30
    .line 31
    .line 32
    move-result-wide v8

    .line 33
    invoke-static {v1, v2, v8, v9}, Ljava/lang/Math;->max(JJ)J

    .line 34
    .line 35
    .line 36
    move-result-wide v0

    .line 37
    long-to-double v8, v0

    .line 38
    const-wide/high16 v10, 0x4059000000000000L    # 100.0

    .line 39
    .line 40
    mul-double v8, v8, v10

    .line 41
    .line 42
    long-to-double v6, v6

    .line 43
    div-double/2addr v8, v6

    .line 44
    const-wide/16 v6, 0x0

    .line 45
    .line 46
    cmpg-double v2, v8, v6

    .line 47
    .line 48
    if-gtz v2, :cond_1

    .line 49
    .line 50
    const-wide/high16 p1, 0x4070000000000000L    # 256.0

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    cmpl-double v2, v8, v10

    .line 54
    .line 55
    if-ltz v2, :cond_2

    .line 56
    .line 57
    const-wide/high16 p1, 0x4070000000000000L    # 256.0

    .line 58
    .line 59
    const-wide/high16 v6, 0x4070000000000000L    # 256.0

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_2
    double-to-int v2, v8

    .line 63
    iget-object v6, p0, Lcom/google/android/gms/internal/ads/l1;->g:[J

    .line 64
    .line 65
    invoke-static {v6}, Lcom/google/android/gms/internal/ads/K;->w(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    aget-wide v10, v6, v2

    .line 69
    .line 70
    long-to-double v10, v10

    .line 71
    const/16 v7, 0x63

    .line 72
    .line 73
    if-ne v2, v7, :cond_3

    .line 74
    .line 75
    const-wide/high16 p1, 0x4070000000000000L    # 256.0

    .line 76
    .line 77
    const-wide/high16 v6, 0x4070000000000000L    # 256.0

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    add-int/lit8 v7, v2, 0x1

    .line 81
    .line 82
    const-wide/high16 p1, 0x4070000000000000L    # 256.0

    .line 83
    .line 84
    aget-wide v12, v6, v7

    .line 85
    .line 86
    long-to-double v6, v12

    .line 87
    :goto_0
    int-to-double v12, v2

    .line 88
    sub-double/2addr v8, v12

    .line 89
    sub-double/2addr v6, v10

    .line 90
    mul-double v6, v6, v8

    .line 91
    .line 92
    add-double/2addr v6, v10

    .line 93
    :goto_1
    div-double/2addr v6, p1

    .line 94
    iget-wide v8, p0, Lcom/google/android/gms/internal/ads/l1;->e:J

    .line 95
    .line 96
    long-to-double v10, v8

    .line 97
    mul-double v6, v6, v10

    .line 98
    .line 99
    invoke-static {v6, v7}, Ljava/lang/Math;->round(D)J

    .line 100
    .line 101
    .line 102
    move-result-wide v6

    .line 103
    const-wide/16 v10, -0x1

    .line 104
    .line 105
    add-long/2addr v8, v10

    .line 106
    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->min(JJ)J

    .line 107
    .line 108
    .line 109
    move-result-wide v6

    .line 110
    int-to-long v2, v3

    .line 111
    invoke-static {v2, v3, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 112
    .line 113
    .line 114
    move-result-wide v2

    .line 115
    add-long/2addr v2, v4

    .line 116
    new-instance v4, Lcom/google/android/gms/internal/ads/U;

    .line 117
    .line 118
    new-instance v5, Lcom/google/android/gms/internal/ads/W;

    .line 119
    .line 120
    invoke-direct {v5, v0, v1, v2, v3}, Lcom/google/android/gms/internal/ads/W;-><init>(JJ)V

    .line 121
    .line 122
    .line 123
    invoke-direct {v4, v5, v5}, Lcom/google/android/gms/internal/ads/U;-><init>(Lcom/google/android/gms/internal/ads/W;Lcom/google/android/gms/internal/ads/W;)V

    .line 124
    .line 125
    .line 126
    return-object v4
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
.end method

.method public final f()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/l1;->d:I

    return v0
.end method

.method public final g()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/l1;->g:[J

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final j()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/google/android/gms/internal/ads/l1;->f:J

    return-wide v0
.end method
