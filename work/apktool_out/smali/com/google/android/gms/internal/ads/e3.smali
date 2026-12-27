.class public final Lcom/google/android/gms/internal/ads/e3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/F;


# instance fields
.field public final a:Lcom/google/android/gms/internal/ads/op;

.field public final b:Landroid/util/SparseArray;

.field public final c:Lcom/google/android/gms/internal/ads/fo;

.field public final d:Lcom/google/android/gms/internal/ads/c3;

.field public e:Z

.field public f:Z

.field public g:Z

.field public h:J

.field public i:Lcom/google/android/gms/internal/ads/r0;

.field public j:Lcom/google/android/gms/internal/ads/H;

.field public k:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/ads/op;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/gms/internal/ads/op;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/e3;->a:Lcom/google/android/gms/internal/ads/op;

    .line 10
    .line 11
    new-instance v0, Lcom/google/android/gms/internal/ads/fo;

    .line 12
    .line 13
    const/16 v1, 0x1000

    .line 14
    .line 15
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/ads/fo;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/e3;->c:Lcom/google/android/gms/internal/ads/fo;

    .line 19
    .line 20
    new-instance v0, Landroid/util/SparseArray;

    .line 21
    .line 22
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/e3;->b:Landroid/util/SparseArray;

    .line 26
    .line 27
    new-instance v0, Lcom/google/android/gms/internal/ads/c3;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/ads/c3;-><init>(I)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/e3;->d:Lcom/google/android/gms/internal/ads/c3;

    .line 34
    .line 35
    return-void
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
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
.end method


# virtual methods
.method public final c()V
    .locals 0

    .line 1
    return-void
.end method

.method public final e(JJ)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/e3;->a:Lcom/google/android/gms/internal/ads/op;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/op;->e()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    cmp-long p2, v0, v2

    .line 13
    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/op;->d()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    cmp-long p2, v0, v2

    .line 21
    .line 22
    if-eqz p2, :cond_1

    .line 23
    .line 24
    const-wide/16 v2, 0x0

    .line 25
    .line 26
    cmp-long p2, v0, v2

    .line 27
    .line 28
    if-eqz p2, :cond_1

    .line 29
    .line 30
    cmp-long p2, v0, p3

    .line 31
    .line 32
    if-eqz p2, :cond_1

    .line 33
    .line 34
    :cond_0
    invoke-virtual {p1, p3, p4}, Lcom/google/android/gms/internal/ads/op;->f(J)V

    .line 35
    .line 36
    .line 37
    :cond_1
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/e3;->i:Lcom/google/android/gms/internal/ads/r0;

    .line 38
    .line 39
    const/4 p2, 0x0

    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    invoke-virtual {p1, p3, p4}, Lcom/google/android/gms/internal/ads/r0;->b(J)V

    .line 43
    .line 44
    .line 45
    :cond_2
    const/4 p1, 0x0

    .line 46
    :goto_0
    iget-object p3, p0, Lcom/google/android/gms/internal/ads/e3;->b:Landroid/util/SparseArray;

    .line 47
    .line 48
    invoke-virtual {p3}, Landroid/util/SparseArray;->size()I

    .line 49
    .line 50
    .line 51
    move-result p4

    .line 52
    if-ge p1, p4, :cond_3

    .line 53
    .line 54
    invoke-virtual {p3, p1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p3

    .line 58
    check-cast p3, Lcom/google/android/gms/internal/ads/d3;

    .line 59
    .line 60
    iput-boolean p2, p3, Lcom/google/android/gms/internal/ads/d3;->f:Z

    .line 61
    .line 62
    iget-object p3, p3, Lcom/google/android/gms/internal/ads/d3;->a:Lcom/google/android/gms/internal/ads/M2;

    .line 63
    .line 64
    invoke-interface {p3}, Lcom/google/android/gms/internal/ads/M2;->a()V

    .line 65
    .line 66
    .line 67
    add-int/lit8 p1, p1, 0x1

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_3
    return-void
    .line 71
    .line 72
    .line 73
.end method

.method public final synthetic f()Lcom/google/android/gms/internal/ads/F;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final h(Lcom/google/android/gms/internal/ads/G;Lcom/google/android/gms/internal/ads/J;)I
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/e3;->j:Lcom/google/android/gms/internal/ads/H;

    .line 6
    .line 7
    invoke-static {v2}, Lcom/google/android/gms/internal/ads/K;->w(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    move-object/from16 v2, p1

    .line 11
    .line 12
    check-cast v2, Lcom/google/android/gms/internal/ads/B;

    .line 13
    .line 14
    iget-wide v12, v2, Lcom/google/android/gms/internal/ads/B;->m:J

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    const/4 v3, 0x0

    .line 18
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    const/16 v6, 0x1ba

    .line 24
    .line 25
    iget-object v7, v0, Lcom/google/android/gms/internal/ads/e3;->d:Lcom/google/android/gms/internal/ads/c3;

    .line 26
    .line 27
    const-wide/16 v8, 0x0

    .line 28
    .line 29
    const-wide/16 v17, -0x1

    .line 30
    .line 31
    cmp-long v19, v12, v17

    .line 32
    .line 33
    if-eqz v19, :cond_b

    .line 34
    .line 35
    iget-boolean v10, v7, Lcom/google/android/gms/internal/ads/c3;->c:Z

    .line 36
    .line 37
    if-eqz v10, :cond_0

    .line 38
    .line 39
    goto/16 :goto_4

    .line 40
    .line 41
    :cond_0
    iget-boolean v10, v7, Lcom/google/android/gms/internal/ads/c3;->e:Z

    .line 42
    .line 43
    iget-object v11, v7, Lcom/google/android/gms/internal/ads/c3;->b:Lcom/google/android/gms/internal/ads/fo;

    .line 44
    .line 45
    const-wide/16 v12, 0x4e20

    .line 46
    .line 47
    if-nez v10, :cond_4

    .line 48
    .line 49
    move-object/from16 v8, p1

    .line 50
    .line 51
    check-cast v8, Lcom/google/android/gms/internal/ads/B;

    .line 52
    .line 53
    iget-wide v9, v8, Lcom/google/android/gms/internal/ads/B;->m:J

    .line 54
    .line 55
    invoke-static {v12, v13, v9, v10}, Ljava/lang/Math;->min(JJ)J

    .line 56
    .line 57
    .line 58
    move-result-wide v12

    .line 59
    long-to-int v13, v12

    .line 60
    int-to-long v14, v13

    .line 61
    sub-long/2addr v9, v14

    .line 62
    iget-wide v14, v8, Lcom/google/android/gms/internal/ads/B;->n:J

    .line 63
    .line 64
    cmp-long v12, v14, v9

    .line 65
    .line 66
    if-eqz v12, :cond_1

    .line 67
    .line 68
    iput-wide v9, v1, Lcom/google/android/gms/internal/ads/J;->k:J

    .line 69
    .line 70
    return v2

    .line 71
    :cond_1
    invoke-virtual {v11, v13}, Lcom/google/android/gms/internal/ads/fo;->f(I)V

    .line 72
    .line 73
    .line 74
    iput v3, v8, Lcom/google/android/gms/internal/ads/B;->p:I

    .line 75
    .line 76
    iget-object v1, v11, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 77
    .line 78
    move-object/from16 v8, p1

    .line 79
    .line 80
    check-cast v8, Lcom/google/android/gms/internal/ads/B;

    .line 81
    .line 82
    invoke-virtual {v8, v1, v3, v13, v3}, Lcom/google/android/gms/internal/ads/B;->D([BIIZ)Z

    .line 83
    .line 84
    .line 85
    iget v1, v11, Lcom/google/android/gms/internal/ads/fo;->b:I

    .line 86
    .line 87
    iget v8, v11, Lcom/google/android/gms/internal/ads/fo;->c:I

    .line 88
    .line 89
    add-int/lit8 v8, v8, -0x4

    .line 90
    .line 91
    :goto_0
    if-lt v8, v1, :cond_3

    .line 92
    .line 93
    iget-object v9, v11, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 94
    .line 95
    invoke-static {v8, v9}, Lcom/google/android/gms/internal/ads/c3;->c(I[B)I

    .line 96
    .line 97
    .line 98
    move-result v9

    .line 99
    if-ne v9, v6, :cond_2

    .line 100
    .line 101
    add-int/lit8 v9, v8, 0x4

    .line 102
    .line 103
    invoke-virtual {v11, v9}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 104
    .line 105
    .line 106
    invoke-static {v11}, Lcom/google/android/gms/internal/ads/c3;->a(Lcom/google/android/gms/internal/ads/fo;)J

    .line 107
    .line 108
    .line 109
    move-result-wide v9

    .line 110
    cmp-long v12, v9, v4

    .line 111
    .line 112
    if-eqz v12, :cond_2

    .line 113
    .line 114
    move-wide v4, v9

    .line 115
    goto :goto_1

    .line 116
    :cond_2
    add-int/lit8 v8, v8, -0x1

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_3
    :goto_1
    iput-wide v4, v7, Lcom/google/android/gms/internal/ads/c3;->g:J

    .line 120
    .line 121
    iput-boolean v2, v7, Lcom/google/android/gms/internal/ads/c3;->e:Z

    .line 122
    .line 123
    return v3

    .line 124
    :cond_4
    iget-wide v14, v7, Lcom/google/android/gms/internal/ads/c3;->g:J

    .line 125
    .line 126
    cmp-long v10, v14, v4

    .line 127
    .line 128
    if-nez v10, :cond_5

    .line 129
    .line 130
    move-object/from16 v1, p1

    .line 131
    .line 132
    check-cast v1, Lcom/google/android/gms/internal/ads/B;

    .line 133
    .line 134
    sget-object v4, Lcom/google/android/gms/internal/ads/sp;->f:[B

    .line 135
    .line 136
    array-length v5, v4

    .line 137
    invoke-virtual {v11, v3, v4}, Lcom/google/android/gms/internal/ads/fo;->g(I[B)V

    .line 138
    .line 139
    .line 140
    iput-boolean v2, v7, Lcom/google/android/gms/internal/ads/c3;->c:Z

    .line 141
    .line 142
    iput v3, v1, Lcom/google/android/gms/internal/ads/B;->p:I

    .line 143
    .line 144
    return v3

    .line 145
    :cond_5
    iget-boolean v10, v7, Lcom/google/android/gms/internal/ads/c3;->d:Z

    .line 146
    .line 147
    if-nez v10, :cond_9

    .line 148
    .line 149
    move-object/from16 v10, p1

    .line 150
    .line 151
    check-cast v10, Lcom/google/android/gms/internal/ads/B;

    .line 152
    .line 153
    iget-wide v14, v10, Lcom/google/android/gms/internal/ads/B;->m:J

    .line 154
    .line 155
    invoke-static {v12, v13, v14, v15}, Ljava/lang/Math;->min(JJ)J

    .line 156
    .line 157
    .line 158
    move-result-wide v12

    .line 159
    long-to-int v13, v12

    .line 160
    iget-wide v14, v10, Lcom/google/android/gms/internal/ads/B;->n:J

    .line 161
    .line 162
    cmp-long v12, v14, v8

    .line 163
    .line 164
    if-eqz v12, :cond_6

    .line 165
    .line 166
    iput-wide v8, v1, Lcom/google/android/gms/internal/ads/J;->k:J

    .line 167
    .line 168
    return v2

    .line 169
    :cond_6
    invoke-virtual {v11, v13}, Lcom/google/android/gms/internal/ads/fo;->f(I)V

    .line 170
    .line 171
    .line 172
    iput v3, v10, Lcom/google/android/gms/internal/ads/B;->p:I

    .line 173
    .line 174
    iget-object v1, v11, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 175
    .line 176
    move-object/from16 v8, p1

    .line 177
    .line 178
    check-cast v8, Lcom/google/android/gms/internal/ads/B;

    .line 179
    .line 180
    invoke-virtual {v8, v1, v3, v13, v3}, Lcom/google/android/gms/internal/ads/B;->D([BIIZ)Z

    .line 181
    .line 182
    .line 183
    iget v1, v11, Lcom/google/android/gms/internal/ads/fo;->b:I

    .line 184
    .line 185
    iget v8, v11, Lcom/google/android/gms/internal/ads/fo;->c:I

    .line 186
    .line 187
    :goto_2
    add-int/lit8 v9, v8, -0x3

    .line 188
    .line 189
    if-ge v1, v9, :cond_8

    .line 190
    .line 191
    iget-object v9, v11, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 192
    .line 193
    invoke-static {v1, v9}, Lcom/google/android/gms/internal/ads/c3;->c(I[B)I

    .line 194
    .line 195
    .line 196
    move-result v9

    .line 197
    if-ne v9, v6, :cond_7

    .line 198
    .line 199
    add-int/lit8 v9, v1, 0x4

    .line 200
    .line 201
    invoke-virtual {v11, v9}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 202
    .line 203
    .line 204
    invoke-static {v11}, Lcom/google/android/gms/internal/ads/c3;->a(Lcom/google/android/gms/internal/ads/fo;)J

    .line 205
    .line 206
    .line 207
    move-result-wide v9

    .line 208
    cmp-long v12, v9, v4

    .line 209
    .line 210
    if-eqz v12, :cond_7

    .line 211
    .line 212
    move-wide v4, v9

    .line 213
    goto :goto_3

    .line 214
    :cond_7
    add-int/lit8 v1, v1, 0x1

    .line 215
    .line 216
    goto :goto_2

    .line 217
    :cond_8
    :goto_3
    iput-wide v4, v7, Lcom/google/android/gms/internal/ads/c3;->f:J

    .line 218
    .line 219
    iput-boolean v2, v7, Lcom/google/android/gms/internal/ads/c3;->d:Z

    .line 220
    .line 221
    return v3

    .line 222
    :cond_9
    iget-wide v8, v7, Lcom/google/android/gms/internal/ads/c3;->f:J

    .line 223
    .line 224
    cmp-long v1, v8, v4

    .line 225
    .line 226
    if-nez v1, :cond_a

    .line 227
    .line 228
    move-object/from16 v1, p1

    .line 229
    .line 230
    check-cast v1, Lcom/google/android/gms/internal/ads/B;

    .line 231
    .line 232
    sget-object v4, Lcom/google/android/gms/internal/ads/sp;->f:[B

    .line 233
    .line 234
    array-length v5, v4

    .line 235
    invoke-virtual {v11, v3, v4}, Lcom/google/android/gms/internal/ads/fo;->g(I[B)V

    .line 236
    .line 237
    .line 238
    iput-boolean v2, v7, Lcom/google/android/gms/internal/ads/c3;->c:Z

    .line 239
    .line 240
    iput v3, v1, Lcom/google/android/gms/internal/ads/B;->p:I

    .line 241
    .line 242
    return v3

    .line 243
    :cond_a
    iget-object v1, v7, Lcom/google/android/gms/internal/ads/c3;->a:Lcom/google/android/gms/internal/ads/op;

    .line 244
    .line 245
    invoke-virtual {v1, v8, v9}, Lcom/google/android/gms/internal/ads/op;->b(J)J

    .line 246
    .line 247
    .line 248
    move-result-wide v4

    .line 249
    iget-wide v8, v7, Lcom/google/android/gms/internal/ads/c3;->g:J

    .line 250
    .line 251
    invoke-virtual {v1, v8, v9}, Lcom/google/android/gms/internal/ads/op;->c(J)J

    .line 252
    .line 253
    .line 254
    move-result-wide v8

    .line 255
    sub-long/2addr v8, v4

    .line 256
    iput-wide v8, v7, Lcom/google/android/gms/internal/ads/c3;->h:J

    .line 257
    .line 258
    move-object/from16 v1, p1

    .line 259
    .line 260
    check-cast v1, Lcom/google/android/gms/internal/ads/B;

    .line 261
    .line 262
    sget-object v4, Lcom/google/android/gms/internal/ads/sp;->f:[B

    .line 263
    .line 264
    array-length v5, v4

    .line 265
    invoke-virtual {v11, v3, v4}, Lcom/google/android/gms/internal/ads/fo;->g(I[B)V

    .line 266
    .line 267
    .line 268
    iput-boolean v2, v7, Lcom/google/android/gms/internal/ads/c3;->c:Z

    .line 269
    .line 270
    iput v3, v1, Lcom/google/android/gms/internal/ads/B;->p:I

    .line 271
    .line 272
    return v3

    .line 273
    :cond_b
    :goto_4
    iget-boolean v10, v0, Lcom/google/android/gms/internal/ads/e3;->k:Z

    .line 274
    .line 275
    if-nez v10, :cond_d

    .line 276
    .line 277
    iput-boolean v2, v0, Lcom/google/android/gms/internal/ads/e3;->k:Z

    .line 278
    .line 279
    iget-wide v10, v7, Lcom/google/android/gms/internal/ads/c3;->h:J

    .line 280
    .line 281
    cmp-long v14, v10, v4

    .line 282
    .line 283
    if-eqz v14, :cond_c

    .line 284
    .line 285
    const/4 v4, 0x0

    .line 286
    new-instance v3, Lcom/google/android/gms/internal/ads/r0;

    .line 287
    .line 288
    const/4 v5, 0x0

    .line 289
    new-instance v4, Lcom/google/android/gms/internal/ads/q;

    .line 290
    .line 291
    const/16 v14, 0xa

    .line 292
    .line 293
    invoke-direct {v4, v14}, Lcom/google/android/gms/internal/ads/q;-><init>(I)V

    .line 294
    .line 295
    .line 296
    const/4 v14, 0x0

    .line 297
    new-instance v5, Lcom/google/android/gms/internal/ads/Ob;

    .line 298
    .line 299
    iget-object v7, v7, Lcom/google/android/gms/internal/ads/c3;->a:Lcom/google/android/gms/internal/ads/op;

    .line 300
    .line 301
    invoke-direct {v5, v7}, Lcom/google/android/gms/internal/ads/Ob;-><init>(Lcom/google/android/gms/internal/ads/op;)V

    .line 302
    .line 303
    .line 304
    const-wide/16 v15, 0x1

    .line 305
    .line 306
    add-long/2addr v15, v10

    .line 307
    move-wide/from16 v20, v8

    .line 308
    .line 309
    move-wide v8, v15

    .line 310
    const/4 v7, 0x0

    .line 311
    const-wide/16 v14, 0xbc

    .line 312
    .line 313
    const/16 v16, 0x3e8

    .line 314
    .line 315
    move-wide v6, v10

    .line 316
    const/16 v22, 0x0

    .line 317
    .line 318
    const/16 v23, 0x1ba

    .line 319
    .line 320
    const-wide/16 v10, 0x0

    .line 321
    .line 322
    move-wide/from16 v1, v20

    .line 323
    .line 324
    invoke-direct/range {v3 .. v16}, Lcom/google/android/gms/internal/ads/r0;-><init>(Lcom/google/android/gms/internal/ads/x;Lcom/google/android/gms/internal/ads/z;JJJJJI)V

    .line 325
    .line 326
    .line 327
    iput-object v3, v0, Lcom/google/android/gms/internal/ads/e3;->i:Lcom/google/android/gms/internal/ads/r0;

    .line 328
    .line 329
    iget-object v4, v0, Lcom/google/android/gms/internal/ads/e3;->j:Lcom/google/android/gms/internal/ads/H;

    .line 330
    .line 331
    iget-object v3, v3, Lcom/google/android/gms/internal/ads/r0;->a:Lcom/google/android/gms/internal/ads/v;

    .line 332
    .line 333
    invoke-interface {v4, v3}, Lcom/google/android/gms/internal/ads/H;->t(Lcom/google/android/gms/internal/ads/V;)V

    .line 334
    .line 335
    .line 336
    goto :goto_5

    .line 337
    :cond_c
    move-wide v1, v8

    .line 338
    move-wide v6, v10

    .line 339
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/e3;->j:Lcom/google/android/gms/internal/ads/H;

    .line 340
    .line 341
    new-instance v4, Lcom/google/android/gms/internal/ads/M;

    .line 342
    .line 343
    invoke-direct {v4, v6, v7, v1, v2}, Lcom/google/android/gms/internal/ads/M;-><init>(JJ)V

    .line 344
    .line 345
    .line 346
    invoke-interface {v3, v4}, Lcom/google/android/gms/internal/ads/H;->t(Lcom/google/android/gms/internal/ads/V;)V

    .line 347
    .line 348
    .line 349
    goto :goto_5

    .line 350
    :cond_d
    move-wide v1, v8

    .line 351
    :goto_5
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/e3;->i:Lcom/google/android/gms/internal/ads/r0;

    .line 352
    .line 353
    if-eqz v3, :cond_e

    .line 354
    .line 355
    iget-object v4, v3, Lcom/google/android/gms/internal/ads/r0;->c:Lcom/google/android/gms/internal/ads/w;

    .line 356
    .line 357
    if-eqz v4, :cond_e

    .line 358
    .line 359
    move-object/from16 v1, p1

    .line 360
    .line 361
    check-cast v1, Lcom/google/android/gms/internal/ads/B;

    .line 362
    .line 363
    move-object/from16 v2, p2

    .line 364
    .line 365
    invoke-virtual {v3, v1, v2}, Lcom/google/android/gms/internal/ads/r0;->a(Lcom/google/android/gms/internal/ads/B;Lcom/google/android/gms/internal/ads/J;)I

    .line 366
    .line 367
    .line 368
    move-result v1

    .line 369
    return v1

    .line 370
    :cond_e
    move-object/from16 v3, p1

    .line 371
    .line 372
    check-cast v3, Lcom/google/android/gms/internal/ads/B;

    .line 373
    .line 374
    const/4 v14, 0x0

    .line 375
    iput v14, v3, Lcom/google/android/gms/internal/ads/B;->p:I

    .line 376
    .line 377
    if-eqz v19, :cond_f

    .line 378
    .line 379
    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/B;->a()J

    .line 380
    .line 381
    .line 382
    move-result-wide v4

    .line 383
    sub-long/2addr v12, v4

    .line 384
    goto :goto_6

    .line 385
    :cond_f
    move-wide/from16 v12, v17

    .line 386
    .line 387
    :goto_6
    cmp-long v4, v12, v17

    .line 388
    .line 389
    if-eqz v4, :cond_10

    .line 390
    .line 391
    const-wide/16 v4, 0x4

    .line 392
    .line 393
    cmp-long v6, v12, v4

    .line 394
    .line 395
    if-ltz v6, :cond_12

    .line 396
    .line 397
    :cond_10
    iget-object v4, v0, Lcom/google/android/gms/internal/ads/e3;->c:Lcom/google/android/gms/internal/ads/fo;

    .line 398
    .line 399
    iget-object v5, v4, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 400
    .line 401
    const/4 v6, 0x4

    .line 402
    const/4 v7, 0x1

    .line 403
    invoke-virtual {v3, v5, v14, v6, v7}, Lcom/google/android/gms/internal/ads/B;->D([BIIZ)Z

    .line 404
    .line 405
    .line 406
    move-result v5

    .line 407
    if-nez v5, :cond_11

    .line 408
    .line 409
    goto :goto_7

    .line 410
    :cond_11
    invoke-virtual {v4, v14}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 411
    .line 412
    .line 413
    invoke-virtual {v4}, Lcom/google/android/gms/internal/ads/fo;->p()I

    .line 414
    .line 415
    .line 416
    move-result v5

    .line 417
    const/16 v7, 0x1b9

    .line 418
    .line 419
    if-ne v5, v7, :cond_13

    .line 420
    .line 421
    :cond_12
    :goto_7
    const/4 v1, -0x1

    .line 422
    return v1

    .line 423
    :cond_13
    const/16 v7, 0x1ba

    .line 424
    .line 425
    if-ne v5, v7, :cond_14

    .line 426
    .line 427
    iget-object v1, v4, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 428
    .line 429
    move-object/from16 v2, p1

    .line 430
    .line 431
    check-cast v2, Lcom/google/android/gms/internal/ads/B;

    .line 432
    .line 433
    const/16 v3, 0xa

    .line 434
    .line 435
    invoke-virtual {v2, v1, v14, v3, v14}, Lcom/google/android/gms/internal/ads/B;->D([BIIZ)Z

    .line 436
    .line 437
    .line 438
    const/16 v1, 0x9

    .line 439
    .line 440
    invoke-virtual {v4, v1}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 441
    .line 442
    .line 443
    invoke-virtual {v4}, Lcom/google/android/gms/internal/ads/fo;->u()I

    .line 444
    .line 445
    .line 446
    move-result v1

    .line 447
    and-int/lit8 v1, v1, 0x7

    .line 448
    .line 449
    add-int/lit8 v1, v1, 0xe

    .line 450
    .line 451
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/ads/B;->h(I)V

    .line 452
    .line 453
    .line 454
    return v14

    .line 455
    :cond_14
    const/16 v7, 0x1bb

    .line 456
    .line 457
    const/4 v8, 0x2

    .line 458
    const/4 v9, 0x6

    .line 459
    if-ne v5, v7, :cond_15

    .line 460
    .line 461
    iget-object v1, v4, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 462
    .line 463
    move-object/from16 v2, p1

    .line 464
    .line 465
    check-cast v2, Lcom/google/android/gms/internal/ads/B;

    .line 466
    .line 467
    invoke-virtual {v2, v1, v14, v8, v14}, Lcom/google/android/gms/internal/ads/B;->D([BIIZ)Z

    .line 468
    .line 469
    .line 470
    invoke-virtual {v4, v14}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 471
    .line 472
    .line 473
    invoke-virtual {v4}, Lcom/google/android/gms/internal/ads/fo;->y()I

    .line 474
    .line 475
    .line 476
    move-result v1

    .line 477
    add-int/2addr v1, v9

    .line 478
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/ads/B;->h(I)V

    .line 479
    .line 480
    .line 481
    return v14

    .line 482
    :cond_15
    shr-int/lit8 v7, v5, 0x8

    .line 483
    .line 484
    const/4 v10, 0x1

    .line 485
    if-eq v7, v10, :cond_16

    .line 486
    .line 487
    move-object/from16 v1, p1

    .line 488
    .line 489
    check-cast v1, Lcom/google/android/gms/internal/ads/B;

    .line 490
    .line 491
    invoke-virtual {v1, v10}, Lcom/google/android/gms/internal/ads/B;->h(I)V

    .line 492
    .line 493
    .line 494
    return v14

    .line 495
    :cond_16
    and-int/lit16 v7, v5, 0xff

    .line 496
    .line 497
    iget-object v10, v0, Lcom/google/android/gms/internal/ads/e3;->b:Landroid/util/SparseArray;

    .line 498
    .line 499
    invoke-virtual {v10, v7}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 500
    .line 501
    .line 502
    move-result-object v11

    .line 503
    check-cast v11, Lcom/google/android/gms/internal/ads/d3;

    .line 504
    .line 505
    iget-boolean v12, v0, Lcom/google/android/gms/internal/ads/e3;->e:Z

    .line 506
    .line 507
    if-nez v12, :cond_1c

    .line 508
    .line 509
    if-nez v11, :cond_1a

    .line 510
    .line 511
    const/16 v12, 0xbd

    .line 512
    .line 513
    const/4 v13, 0x0

    .line 514
    if-ne v7, v12, :cond_17

    .line 515
    .line 516
    new-instance v5, Lcom/google/android/gms/internal/ads/H2;

    .line 517
    .line 518
    const/4 v12, 0x0

    .line 519
    invoke-direct {v5, v13, v14, v12}, Lcom/google/android/gms/internal/ads/H2;-><init>(Ljava/lang/String;II)V

    .line 520
    .line 521
    .line 522
    const/4 v12, 0x1

    .line 523
    iput-boolean v12, v0, Lcom/google/android/gms/internal/ads/e3;->f:Z

    .line 524
    .line 525
    iget-wide v12, v3, Lcom/google/android/gms/internal/ads/B;->n:J

    .line 526
    .line 527
    iput-wide v12, v0, Lcom/google/android/gms/internal/ads/e3;->h:J

    .line 528
    .line 529
    :goto_8
    move-object v13, v5

    .line 530
    goto :goto_9

    .line 531
    :cond_17
    and-int/lit16 v12, v5, 0xe0

    .line 532
    .line 533
    const/16 v15, 0xc0

    .line 534
    .line 535
    if-ne v12, v15, :cond_18

    .line 536
    .line 537
    new-instance v5, Lcom/google/android/gms/internal/ads/X2;

    .line 538
    .line 539
    invoke-direct {v5, v13, v14}, Lcom/google/android/gms/internal/ads/X2;-><init>(Ljava/lang/String;I)V

    .line 540
    .line 541
    .line 542
    const/4 v12, 0x1

    .line 543
    iput-boolean v12, v0, Lcom/google/android/gms/internal/ads/e3;->f:Z

    .line 544
    .line 545
    iget-wide v12, v3, Lcom/google/android/gms/internal/ads/B;->n:J

    .line 546
    .line 547
    iput-wide v12, v0, Lcom/google/android/gms/internal/ads/e3;->h:J

    .line 548
    .line 549
    goto :goto_8

    .line 550
    :cond_18
    and-int/lit16 v5, v5, 0xf0

    .line 551
    .line 552
    const/16 v12, 0xe0

    .line 553
    .line 554
    if-ne v5, v12, :cond_19

    .line 555
    .line 556
    new-instance v5, Lcom/google/android/gms/internal/ads/O2;

    .line 557
    .line 558
    invoke-direct {v5, v13}, Lcom/google/android/gms/internal/ads/O2;-><init>(Lcom/google/android/gms/internal/ads/h3;)V

    .line 559
    .line 560
    .line 561
    const/4 v12, 0x1

    .line 562
    iput-boolean v12, v0, Lcom/google/android/gms/internal/ads/e3;->g:Z

    .line 563
    .line 564
    iget-wide v12, v3, Lcom/google/android/gms/internal/ads/B;->n:J

    .line 565
    .line 566
    iput-wide v12, v0, Lcom/google/android/gms/internal/ads/e3;->h:J

    .line 567
    .line 568
    goto :goto_8

    .line 569
    :cond_19
    :goto_9
    if-eqz v13, :cond_1a

    .line 570
    .line 571
    new-instance v5, Lcom/google/android/gms/internal/ads/k3;

    .line 572
    .line 573
    const/high16 v11, -0x80000000

    .line 574
    .line 575
    const/16 v12, 0x100

    .line 576
    .line 577
    invoke-direct {v5, v11, v7, v12}, Lcom/google/android/gms/internal/ads/k3;-><init>(III)V

    .line 578
    .line 579
    .line 580
    iget-object v11, v0, Lcom/google/android/gms/internal/ads/e3;->j:Lcom/google/android/gms/internal/ads/H;

    .line 581
    .line 582
    invoke-interface {v13, v11, v5}, Lcom/google/android/gms/internal/ads/M2;->e(Lcom/google/android/gms/internal/ads/H;Lcom/google/android/gms/internal/ads/k3;)V

    .line 583
    .line 584
    .line 585
    new-instance v11, Lcom/google/android/gms/internal/ads/d3;

    .line 586
    .line 587
    iget-object v5, v0, Lcom/google/android/gms/internal/ads/e3;->a:Lcom/google/android/gms/internal/ads/op;

    .line 588
    .line 589
    invoke-direct {v11, v13, v5}, Lcom/google/android/gms/internal/ads/d3;-><init>(Lcom/google/android/gms/internal/ads/M2;Lcom/google/android/gms/internal/ads/op;)V

    .line 590
    .line 591
    .line 592
    invoke-virtual {v10, v7, v11}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 593
    .line 594
    .line 595
    :cond_1a
    iget-boolean v5, v0, Lcom/google/android/gms/internal/ads/e3;->f:Z

    .line 596
    .line 597
    const-wide/32 v12, 0x100000

    .line 598
    .line 599
    .line 600
    if-eqz v5, :cond_1b

    .line 601
    .line 602
    iget-boolean v5, v0, Lcom/google/android/gms/internal/ads/e3;->g:Z

    .line 603
    .line 604
    if-eqz v5, :cond_1b

    .line 605
    .line 606
    iget-wide v12, v0, Lcom/google/android/gms/internal/ads/e3;->h:J

    .line 607
    .line 608
    const-wide/16 v15, 0x2000

    .line 609
    .line 610
    add-long/2addr v12, v15

    .line 611
    :cond_1b
    iget-wide v1, v3, Lcom/google/android/gms/internal/ads/B;->n:J

    .line 612
    .line 613
    cmp-long v3, v1, v12

    .line 614
    .line 615
    if-lez v3, :cond_1c

    .line 616
    .line 617
    const/4 v12, 0x1

    .line 618
    iput-boolean v12, v0, Lcom/google/android/gms/internal/ads/e3;->e:Z

    .line 619
    .line 620
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/e3;->j:Lcom/google/android/gms/internal/ads/H;

    .line 621
    .line 622
    invoke-interface {v1}, Lcom/google/android/gms/internal/ads/H;->q()V

    .line 623
    .line 624
    .line 625
    :cond_1c
    iget-object v1, v4, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 626
    .line 627
    move-object/from16 v2, p1

    .line 628
    .line 629
    check-cast v2, Lcom/google/android/gms/internal/ads/B;

    .line 630
    .line 631
    invoke-virtual {v2, v1, v14, v8, v14}, Lcom/google/android/gms/internal/ads/B;->D([BIIZ)Z

    .line 632
    .line 633
    .line 634
    invoke-virtual {v4, v14}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 635
    .line 636
    .line 637
    invoke-virtual {v4}, Lcom/google/android/gms/internal/ads/fo;->y()I

    .line 638
    .line 639
    .line 640
    move-result v1

    .line 641
    add-int/2addr v1, v9

    .line 642
    if-nez v11, :cond_1d

    .line 643
    .line 644
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/ads/B;->h(I)V

    .line 645
    .line 646
    .line 647
    return v14

    .line 648
    :cond_1d
    invoke-virtual {v4, v1}, Lcom/google/android/gms/internal/ads/fo;->f(I)V

    .line 649
    .line 650
    .line 651
    iget-object v3, v4, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 652
    .line 653
    invoke-virtual {v2, v3, v14, v1, v14}, Lcom/google/android/gms/internal/ads/B;->C([BIIZ)Z

    .line 654
    .line 655
    .line 656
    invoke-virtual {v4, v9}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 657
    .line 658
    .line 659
    iget-object v1, v11, Lcom/google/android/gms/internal/ads/d3;->c:Lcom/google/android/gms/internal/ads/d0;

    .line 660
    .line 661
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/d0;->b:[B

    .line 662
    .line 663
    const/4 v3, 0x3

    .line 664
    invoke-virtual {v4, v2, v14, v3}, Lcom/google/android/gms/internal/ads/fo;->e([BII)V

    .line 665
    .line 666
    .line 667
    invoke-virtual {v1, v14}, Lcom/google/android/gms/internal/ads/d0;->r(I)V

    .line 668
    .line 669
    .line 670
    const/16 v2, 0x8

    .line 671
    .line 672
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/d0;->t(I)V

    .line 673
    .line 674
    .line 675
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/d0;->v()Z

    .line 676
    .line 677
    .line 678
    move-result v5

    .line 679
    iput-boolean v5, v11, Lcom/google/android/gms/internal/ads/d3;->d:Z

    .line 680
    .line 681
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/d0;->v()Z

    .line 682
    .line 683
    .line 684
    move-result v5

    .line 685
    iput-boolean v5, v11, Lcom/google/android/gms/internal/ads/d3;->e:Z

    .line 686
    .line 687
    invoke-virtual {v1, v9}, Lcom/google/android/gms/internal/ads/d0;->t(I)V

    .line 688
    .line 689
    .line 690
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/d0;->f(I)I

    .line 691
    .line 692
    .line 693
    move-result v2

    .line 694
    iget-object v5, v1, Lcom/google/android/gms/internal/ads/d0;->b:[B

    .line 695
    .line 696
    invoke-virtual {v4, v5, v14, v2}, Lcom/google/android/gms/internal/ads/fo;->e([BII)V

    .line 697
    .line 698
    .line 699
    invoke-virtual {v1, v14}, Lcom/google/android/gms/internal/ads/d0;->r(I)V

    .line 700
    .line 701
    .line 702
    iget-boolean v2, v11, Lcom/google/android/gms/internal/ads/d3;->d:Z

    .line 703
    .line 704
    if-eqz v2, :cond_1f

    .line 705
    .line 706
    invoke-virtual {v1, v6}, Lcom/google/android/gms/internal/ads/d0;->t(I)V

    .line 707
    .line 708
    .line 709
    invoke-virtual {v1, v3}, Lcom/google/android/gms/internal/ads/d0;->f(I)I

    .line 710
    .line 711
    .line 712
    move-result v2

    .line 713
    int-to-long v7, v2

    .line 714
    const/4 v12, 0x1

    .line 715
    invoke-virtual {v1, v12}, Lcom/google/android/gms/internal/ads/d0;->t(I)V

    .line 716
    .line 717
    .line 718
    const/16 v2, 0xf

    .line 719
    .line 720
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/d0;->f(I)I

    .line 721
    .line 722
    .line 723
    move-result v5

    .line 724
    shl-int/2addr v5, v2

    .line 725
    invoke-virtual {v1, v12}, Lcom/google/android/gms/internal/ads/d0;->t(I)V

    .line 726
    .line 727
    .line 728
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/d0;->f(I)I

    .line 729
    .line 730
    .line 731
    move-result v9

    .line 732
    int-to-long v9, v9

    .line 733
    invoke-virtual {v1, v12}, Lcom/google/android/gms/internal/ads/d0;->t(I)V

    .line 734
    .line 735
    .line 736
    iget-boolean v13, v11, Lcom/google/android/gms/internal/ads/d3;->f:Z

    .line 737
    .line 738
    iget-object v15, v11, Lcom/google/android/gms/internal/ads/d3;->b:Lcom/google/android/gms/internal/ads/op;

    .line 739
    .line 740
    const/16 v16, 0x1e

    .line 741
    .line 742
    if-nez v13, :cond_1e

    .line 743
    .line 744
    iget-boolean v13, v11, Lcom/google/android/gms/internal/ads/d3;->e:Z

    .line 745
    .line 746
    if-eqz v13, :cond_1e

    .line 747
    .line 748
    invoke-virtual {v1, v6}, Lcom/google/android/gms/internal/ads/d0;->t(I)V

    .line 749
    .line 750
    .line 751
    invoke-virtual {v1, v3}, Lcom/google/android/gms/internal/ads/d0;->f(I)I

    .line 752
    .line 753
    .line 754
    move-result v3

    .line 755
    move-wide/from16 v17, v7

    .line 756
    .line 757
    int-to-long v6, v3

    .line 758
    shl-long v6, v6, v16

    .line 759
    .line 760
    invoke-virtual {v1, v12}, Lcom/google/android/gms/internal/ads/d0;->t(I)V

    .line 761
    .line 762
    .line 763
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/d0;->f(I)I

    .line 764
    .line 765
    .line 766
    move-result v3

    .line 767
    shl-int/2addr v3, v2

    .line 768
    invoke-virtual {v1, v12}, Lcom/google/android/gms/internal/ads/d0;->t(I)V

    .line 769
    .line 770
    .line 771
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/d0;->f(I)I

    .line 772
    .line 773
    .line 774
    move-result v2

    .line 775
    move-object v8, v15

    .line 776
    int-to-long v14, v2

    .line 777
    invoke-virtual {v1, v12}, Lcom/google/android/gms/internal/ads/d0;->t(I)V

    .line 778
    .line 779
    .line 780
    int-to-long v1, v3

    .line 781
    or-long/2addr v1, v6

    .line 782
    or-long/2addr v1, v14

    .line 783
    invoke-virtual {v8, v1, v2}, Lcom/google/android/gms/internal/ads/op;->b(J)J

    .line 784
    .line 785
    .line 786
    iput-boolean v12, v11, Lcom/google/android/gms/internal/ads/d3;->f:Z

    .line 787
    .line 788
    goto :goto_a

    .line 789
    :cond_1e
    move-wide/from16 v17, v7

    .line 790
    .line 791
    move-object v8, v15

    .line 792
    :goto_a
    shl-long v1, v17, v16

    .line 793
    .line 794
    int-to-long v5, v5

    .line 795
    or-long/2addr v1, v5

    .line 796
    or-long/2addr v1, v9

    .line 797
    invoke-virtual {v8, v1, v2}, Lcom/google/android/gms/internal/ads/op;->b(J)J

    .line 798
    .line 799
    .line 800
    move-result-wide v8

    .line 801
    goto :goto_b

    .line 802
    :cond_1f
    const-wide/16 v8, 0x0

    .line 803
    .line 804
    :goto_b
    iget-object v1, v11, Lcom/google/android/gms/internal/ads/d3;->a:Lcom/google/android/gms/internal/ads/M2;

    .line 805
    .line 806
    const/4 v2, 0x4

    .line 807
    invoke-interface {v1, v2, v8, v9}, Lcom/google/android/gms/internal/ads/M2;->f(IJ)V

    .line 808
    .line 809
    .line 810
    invoke-interface {v1, v4}, Lcom/google/android/gms/internal/ads/M2;->c(Lcom/google/android/gms/internal/ads/fo;)V

    .line 811
    .line 812
    .line 813
    const/4 v14, 0x0

    .line 814
    invoke-interface {v1, v14}, Lcom/google/android/gms/internal/ads/M2;->d(Z)V

    .line 815
    .line 816
    .line 817
    iget-object v1, v4, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 818
    .line 819
    array-length v1, v1

    .line 820
    invoke-virtual {v4, v1}, Lcom/google/android/gms/internal/ads/fo;->h(I)V

    .line 821
    .line 822
    .line 823
    return v14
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

.method public final i(Lcom/google/android/gms/internal/ads/H;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/e3;->j:Lcom/google/android/gms/internal/ads/H;

    return-void
.end method

.method public final j()Ljava/util/List;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/ads/ru;->l:Lcom/google/android/gms/internal/ads/pu;

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/gms/internal/ads/Iu;->o:Lcom/google/android/gms/internal/ads/Iu;

    .line 4
    .line 5
    return-object v0
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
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

.method public final k(Lcom/google/android/gms/internal/ads/G;)Z
    .locals 9

    .line 1
    const/16 v0, 0xe

    .line 2
    .line 3
    new-array v1, v0, [B

    .line 4
    .line 5
    check-cast p1, Lcom/google/android/gms/internal/ads/B;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {p1, v1, v2, v0, v2}, Lcom/google/android/gms/internal/ads/B;->D([BIIZ)Z

    .line 9
    .line 10
    .line 11
    aget-byte v0, v1, v2

    .line 12
    .line 13
    and-int/lit16 v0, v0, 0xff

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    aget-byte v4, v1, v3

    .line 17
    .line 18
    and-int/lit16 v4, v4, 0xff

    .line 19
    .line 20
    const/4 v5, 0x2

    .line 21
    aget-byte v6, v1, v5

    .line 22
    .line 23
    and-int/lit16 v6, v6, 0xff

    .line 24
    .line 25
    const/4 v7, 0x3

    .line 26
    aget-byte v8, v1, v7

    .line 27
    .line 28
    and-int/lit16 v8, v8, 0xff

    .line 29
    .line 30
    shl-int/lit8 v0, v0, 0x18

    .line 31
    .line 32
    shl-int/lit8 v4, v4, 0x10

    .line 33
    .line 34
    or-int/2addr v0, v4

    .line 35
    const/16 v4, 0x8

    .line 36
    .line 37
    shl-int/2addr v6, v4

    .line 38
    or-int/2addr v0, v6

    .line 39
    or-int/2addr v0, v8

    .line 40
    const/16 v6, 0x1ba

    .line 41
    .line 42
    if-eq v0, v6, :cond_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/4 v0, 0x4

    .line 46
    aget-byte v6, v1, v0

    .line 47
    .line 48
    and-int/lit16 v6, v6, 0xc4

    .line 49
    .line 50
    const/16 v8, 0x44

    .line 51
    .line 52
    if-eq v6, v8, :cond_1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    const/4 v6, 0x6

    .line 56
    aget-byte v6, v1, v6

    .line 57
    .line 58
    and-int/2addr v6, v0

    .line 59
    if-eq v6, v0, :cond_2

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    aget-byte v6, v1, v4

    .line 63
    .line 64
    and-int/2addr v6, v0

    .line 65
    if-eq v6, v0, :cond_3

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_3
    const/16 v0, 0x9

    .line 69
    .line 70
    aget-byte v0, v1, v0

    .line 71
    .line 72
    and-int/2addr v0, v3

    .line 73
    if-eq v0, v3, :cond_4

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_4
    const/16 v0, 0xc

    .line 77
    .line 78
    aget-byte v0, v1, v0

    .line 79
    .line 80
    and-int/2addr v0, v7

    .line 81
    if-eq v0, v7, :cond_5

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_5
    const/16 v0, 0xd

    .line 85
    .line 86
    aget-byte v0, v1, v0

    .line 87
    .line 88
    and-int/lit8 v0, v0, 0x7

    .line 89
    .line 90
    invoke-virtual {p1, v0, v2}, Lcom/google/android/gms/internal/ads/B;->g(IZ)Z

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, v1, v2, v7, v2}, Lcom/google/android/gms/internal/ads/B;->D([BIIZ)Z

    .line 94
    .line 95
    .line 96
    aget-byte p1, v1, v2

    .line 97
    .line 98
    and-int/lit16 p1, p1, 0xff

    .line 99
    .line 100
    shl-int/lit8 p1, p1, 0x10

    .line 101
    .line 102
    aget-byte v0, v1, v3

    .line 103
    .line 104
    and-int/lit16 v0, v0, 0xff

    .line 105
    .line 106
    shl-int/2addr v0, v4

    .line 107
    aget-byte v1, v1, v5

    .line 108
    .line 109
    and-int/lit16 v1, v1, 0xff

    .line 110
    .line 111
    or-int/2addr p1, v0

    .line 112
    or-int/2addr p1, v1

    .line 113
    if-ne p1, v3, :cond_6

    .line 114
    .line 115
    return v3

    .line 116
    :cond_6
    :goto_0
    return v2
    .line 117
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
.end method
