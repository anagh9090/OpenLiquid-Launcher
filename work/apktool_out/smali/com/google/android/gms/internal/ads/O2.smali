.class public final Lcom/google/android/gms/internal/ads/O2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/M2;


# static fields
.field public static final q:[D


# instance fields
.field public a:Ljava/lang/String;

.field public b:Lcom/google/android/gms/internal/ads/b0;

.field public final c:Lcom/google/android/gms/internal/ads/h3;

.field public final d:Lcom/google/android/gms/internal/ads/fo;

.field public final e:Lcom/google/android/gms/internal/ads/a3;

.field public final f:[Z

.field public final g:Lcom/google/android/gms/internal/ads/N2;

.field public h:J

.field public i:Z

.field public j:Z

.field public k:J

.field public l:J

.field public m:J

.field public n:J

.field public o:Z

.field public p:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x8

    new-array v0, v0, [D

    fill-array-data v0, :array_0

    sput-object v0, Lcom/google/android/gms/internal/ads/O2;->q:[D

    return-void

    :array_0
    .array-data 8
        0x4037f9dcb5112287L    # 23.976023976023978
        0x4038000000000000L    # 24.0
        0x4039000000000000L    # 25.0
        0x403df853e2556b28L    # 29.97002997002997
        0x403e000000000000L    # 30.0
        0x4049000000000000L    # 50.0
        0x404df853e2556b28L    # 59.94005994005994
        0x404e000000000000L    # 60.0
    .end array-data
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/ads/h3;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/O2;->c:Lcom/google/android/gms/internal/ads/h3;

    .line 5
    .line 6
    const/4 v0, 0x4

    .line 7
    new-array v0, v0, [Z

    .line 8
    .line 9
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/O2;->f:[Z

    .line 10
    .line 11
    new-instance v0, Lcom/google/android/gms/internal/ads/N2;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    const/16 v1, 0x80

    .line 17
    .line 18
    new-array v1, v1, [B

    .line 19
    .line 20
    iput-object v1, v0, Lcom/google/android/gms/internal/ads/N2;->d:[B

    .line 21
    .line 22
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/O2;->g:Lcom/google/android/gms/internal/ads/N2;

    .line 23
    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    new-instance p1, Lcom/google/android/gms/internal/ads/a3;

    .line 27
    .line 28
    const/16 v0, 0xb2

    .line 29
    .line 30
    invoke-direct {p1, v0}, Lcom/google/android/gms/internal/ads/a3;-><init>(I)V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/O2;->e:Lcom/google/android/gms/internal/ads/a3;

    .line 34
    .line 35
    new-instance p1, Lcom/google/android/gms/internal/ads/fo;

    .line 36
    .line 37
    invoke-direct {p1}, Lcom/google/android/gms/internal/ads/fo;-><init>()V

    .line 38
    .line 39
    .line 40
    :goto_0
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/O2;->d:Lcom/google/android/gms/internal/ads/fo;

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_0
    const/4 p1, 0x0

    .line 44
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/O2;->e:Lcom/google/android/gms/internal/ads/a3;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :goto_1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/O2;->l:J

    .line 53
    .line 54
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/O2;->n:J

    .line 55
    .line 56
    return-void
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
    .line 108
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/O2;->f:[Z

    .line 2
    .line 3
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/jb;->y([Z)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/O2;->g:Lcom/google/android/gms/internal/ads/N2;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    iput-boolean v1, v0, Lcom/google/android/gms/internal/ads/N2;->a:Z

    .line 10
    .line 11
    iput v1, v0, Lcom/google/android/gms/internal/ads/N2;->b:I

    .line 12
    .line 13
    iput v1, v0, Lcom/google/android/gms/internal/ads/N2;->c:I

    .line 14
    .line 15
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/O2;->e:Lcom/google/android/gms/internal/ads/a3;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/a3;->f()V

    .line 20
    .line 21
    .line 22
    :cond_0
    const-wide/16 v2, 0x0

    .line 23
    .line 24
    iput-wide v2, p0, Lcom/google/android/gms/internal/ads/O2;->h:J

    .line 25
    .line 26
    iput-boolean v1, p0, Lcom/google/android/gms/internal/ads/O2;->i:Z

    .line 27
    .line 28
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/O2;->l:J

    .line 34
    .line 35
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/O2;->n:J

    .line 36
    .line 37
    return-void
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

.method public final c(Lcom/google/android/gms/internal/ads/fo;)V
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v5, 0x3

    .line 6
    iget-object v6, v0, Lcom/google/android/gms/internal/ads/O2;->b:Lcom/google/android/gms/internal/ads/b0;

    .line 7
    .line 8
    invoke-static {v6}, Lcom/google/android/gms/internal/ads/K;->w(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget v6, v1, Lcom/google/android/gms/internal/ads/fo;->b:I

    .line 12
    .line 13
    iget v7, v1, Lcom/google/android/gms/internal/ads/fo;->c:I

    .line 14
    .line 15
    iget-object v8, v1, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 16
    .line 17
    iget-wide v9, v0, Lcom/google/android/gms/internal/ads/O2;->h:J

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->n()I

    .line 20
    .line 21
    .line 22
    move-result v11

    .line 23
    int-to-long v11, v11

    .line 24
    add-long/2addr v9, v11

    .line 25
    iput-wide v9, v0, Lcom/google/android/gms/internal/ads/O2;->h:J

    .line 26
    .line 27
    iget-object v9, v0, Lcom/google/android/gms/internal/ads/O2;->b:Lcom/google/android/gms/internal/ads/b0;

    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->n()I

    .line 30
    .line 31
    .line 32
    move-result v10

    .line 33
    invoke-interface {v9, v10, v1}, Lcom/google/android/gms/internal/ads/b0;->f(ILcom/google/android/gms/internal/ads/fo;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    iget-object v9, v0, Lcom/google/android/gms/internal/ads/O2;->f:[Z

    .line 37
    .line 38
    invoke-static {v8, v6, v7, v9}, Lcom/google/android/gms/internal/ads/jb;->a([BII[Z)I

    .line 39
    .line 40
    .line 41
    move-result v9

    .line 42
    iget-object v10, v0, Lcom/google/android/gms/internal/ads/O2;->g:Lcom/google/android/gms/internal/ads/N2;

    .line 43
    .line 44
    iget-object v11, v0, Lcom/google/android/gms/internal/ads/O2;->e:Lcom/google/android/gms/internal/ads/a3;

    .line 45
    .line 46
    if-ne v9, v7, :cond_2

    .line 47
    .line 48
    iget-boolean v1, v0, Lcom/google/android/gms/internal/ads/O2;->j:Z

    .line 49
    .line 50
    if-nez v1, :cond_0

    .line 51
    .line 52
    invoke-virtual {v10, v8, v6, v7}, Lcom/google/android/gms/internal/ads/N2;->a([BII)V

    .line 53
    .line 54
    .line 55
    :cond_0
    if-eqz v11, :cond_1

    .line 56
    .line 57
    invoke-virtual {v11, v8, v6, v7}, Lcom/google/android/gms/internal/ads/a3;->e([BII)V

    .line 58
    .line 59
    .line 60
    :cond_1
    return-void

    .line 61
    :cond_2
    iget-object v12, v1, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 62
    .line 63
    add-int/lit8 v13, v9, 0x3

    .line 64
    .line 65
    aget-byte v12, v12, v13

    .line 66
    .line 67
    and-int/lit16 v12, v12, 0xff

    .line 68
    .line 69
    sub-int v14, v9, v6

    .line 70
    .line 71
    iget-boolean v15, v0, Lcom/google/android/gms/internal/ads/O2;->j:Z

    .line 72
    .line 73
    const/16 v16, 0x1

    .line 74
    .line 75
    const/4 v4, 0x0

    .line 76
    if-nez v15, :cond_d

    .line 77
    .line 78
    if-lez v14, :cond_3

    .line 79
    .line 80
    invoke-virtual {v10, v8, v6, v9}, Lcom/google/android/gms/internal/ads/N2;->a([BII)V

    .line 81
    .line 82
    .line 83
    :cond_3
    if-gez v14, :cond_4

    .line 84
    .line 85
    neg-int v15, v14

    .line 86
    :goto_1
    const/16 v17, 0x4

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_4
    const/4 v15, 0x0

    .line 90
    goto :goto_1

    .line 91
    :goto_2
    iget-boolean v3, v10, Lcom/google/android/gms/internal/ads/N2;->a:Z

    .line 92
    .line 93
    if-eqz v3, :cond_b

    .line 94
    .line 95
    iget v3, v10, Lcom/google/android/gms/internal/ads/N2;->b:I

    .line 96
    .line 97
    sub-int/2addr v3, v15

    .line 98
    iput v3, v10, Lcom/google/android/gms/internal/ads/N2;->b:I

    .line 99
    .line 100
    iget v15, v10, Lcom/google/android/gms/internal/ads/N2;->c:I

    .line 101
    .line 102
    if-nez v15, :cond_5

    .line 103
    .line 104
    const/16 v15, 0xb5

    .line 105
    .line 106
    if-ne v12, v15, :cond_5

    .line 107
    .line 108
    iput v3, v10, Lcom/google/android/gms/internal/ads/N2;->c:I

    .line 109
    .line 110
    goto/16 :goto_6

    .line 111
    .line 112
    :cond_5
    iput-boolean v4, v10, Lcom/google/android/gms/internal/ads/N2;->a:Z

    .line 113
    .line 114
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/O2;->a:Ljava/lang/String;

    .line 115
    .line 116
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    iget-object v15, v10, Lcom/google/android/gms/internal/ads/N2;->d:[B

    .line 120
    .line 121
    iget v4, v10, Lcom/google/android/gms/internal/ads/N2;->b:I

    .line 122
    .line 123
    invoke-static {v15, v4}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    aget-byte v15, v4, v17

    .line 128
    .line 129
    and-int/lit16 v15, v15, 0xff

    .line 130
    .line 131
    const/16 v18, 0x5

    .line 132
    .line 133
    aget-byte v5, v4, v18

    .line 134
    .line 135
    and-int/lit16 v2, v5, 0xff

    .line 136
    .line 137
    const/16 v21, 0x6

    .line 138
    .line 139
    move/from16 v22, v2

    .line 140
    .line 141
    aget-byte v2, v4, v21

    .line 142
    .line 143
    and-int/lit16 v2, v2, 0xff

    .line 144
    .line 145
    const/16 v21, 0x7

    .line 146
    .line 147
    move/from16 v23, v2

    .line 148
    .line 149
    aget-byte v2, v4, v21

    .line 150
    .line 151
    and-int/lit16 v2, v2, 0xf0

    .line 152
    .line 153
    and-int/lit8 v5, v5, 0xf

    .line 154
    .line 155
    shl-int/lit8 v15, v15, 0x4

    .line 156
    .line 157
    shr-int/lit8 v22, v22, 0x4

    .line 158
    .line 159
    or-int v15, v15, v22

    .line 160
    .line 161
    shr-int/lit8 v2, v2, 0x4

    .line 162
    .line 163
    move-object/from16 v22, v4

    .line 164
    .line 165
    const/16 v4, 0x8

    .line 166
    .line 167
    shl-int/2addr v5, v4

    .line 168
    or-int v5, v5, v23

    .line 169
    .line 170
    const/4 v4, 0x2

    .line 171
    if-eq v2, v4, :cond_8

    .line 172
    .line 173
    const/4 v4, 0x3

    .line 174
    if-eq v2, v4, :cond_7

    .line 175
    .line 176
    const/4 v4, 0x4

    .line 177
    if-eq v2, v4, :cond_6

    .line 178
    .line 179
    const/high16 v2, 0x3f800000    # 1.0f

    .line 180
    .line 181
    :goto_3
    const/16 v17, 0x4

    .line 182
    .line 183
    goto :goto_5

    .line 184
    :cond_6
    mul-int/lit8 v2, v5, 0x79

    .line 185
    .line 186
    mul-int/lit8 v4, v15, 0x64

    .line 187
    .line 188
    :goto_4
    int-to-float v2, v2

    .line 189
    int-to-float v4, v4

    .line 190
    div-float/2addr v2, v4

    .line 191
    goto :goto_3

    .line 192
    :cond_7
    mul-int/lit8 v2, v5, 0x10

    .line 193
    .line 194
    mul-int/lit8 v4, v15, 0x9

    .line 195
    .line 196
    goto :goto_4

    .line 197
    :cond_8
    mul-int/lit8 v2, v5, 0x4

    .line 198
    .line 199
    const/16 v19, 0x3

    .line 200
    .line 201
    mul-int/lit8 v4, v15, 0x3

    .line 202
    .line 203
    int-to-float v2, v2

    .line 204
    int-to-float v4, v4

    .line 205
    div-float/2addr v2, v4

    .line 206
    :goto_5
    new-instance v4, Lcom/google/android/gms/internal/ads/S;

    .line 207
    .line 208
    invoke-direct {v4}, Lcom/google/android/gms/internal/ads/S;-><init>()V

    .line 209
    .line 210
    .line 211
    iput-object v3, v4, Lcom/google/android/gms/internal/ads/S;->a:Ljava/lang/String;

    .line 212
    .line 213
    const-string v3, "video/mpeg2"

    .line 214
    .line 215
    invoke-virtual {v4, v3}, Lcom/google/android/gms/internal/ads/S;->b(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    iput v15, v4, Lcom/google/android/gms/internal/ads/S;->q:I

    .line 219
    .line 220
    iput v5, v4, Lcom/google/android/gms/internal/ads/S;->r:I

    .line 221
    .line 222
    iput v2, v4, Lcom/google/android/gms/internal/ads/S;->u:F

    .line 223
    .line 224
    invoke-static/range {v22 .. v22}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    iput-object v2, v4, Lcom/google/android/gms/internal/ads/S;->n:Ljava/util/List;

    .line 229
    .line 230
    new-instance v2, Lcom/google/android/gms/internal/ads/A0;

    .line 231
    .line 232
    invoke-direct {v2, v4}, Lcom/google/android/gms/internal/ads/A0;-><init>(Lcom/google/android/gms/internal/ads/S;)V

    .line 233
    .line 234
    .line 235
    aget-byte v3, v22, v21

    .line 236
    .line 237
    and-int/lit8 v3, v3, 0xf

    .line 238
    .line 239
    add-int/lit8 v3, v3, -0x1

    .line 240
    .line 241
    const-wide/16 v4, 0x0

    .line 242
    .line 243
    if-ltz v3, :cond_a

    .line 244
    .line 245
    const/16 v15, 0x8

    .line 246
    .line 247
    if-ge v3, v15, :cond_a

    .line 248
    .line 249
    sget-object v4, Lcom/google/android/gms/internal/ads/O2;->q:[D

    .line 250
    .line 251
    aget-wide v3, v4, v3

    .line 252
    .line 253
    iget v5, v10, Lcom/google/android/gms/internal/ads/N2;->c:I

    .line 254
    .line 255
    add-int/lit8 v5, v5, 0x9

    .line 256
    .line 257
    aget-byte v5, v22, v5

    .line 258
    .line 259
    and-int/lit8 v10, v5, 0x60

    .line 260
    .line 261
    shr-int/lit8 v10, v10, 0x5

    .line 262
    .line 263
    and-int/lit8 v5, v5, 0x1f

    .line 264
    .line 265
    move-wide/from16 v21, v3

    .line 266
    .line 267
    if-eq v10, v5, :cond_9

    .line 268
    .line 269
    int-to-double v3, v10

    .line 270
    add-int/lit8 v5, v5, 0x1

    .line 271
    .line 272
    const-wide/high16 v23, 0x3ff0000000000000L    # 1.0

    .line 273
    .line 274
    add-double v3, v3, v23

    .line 275
    .line 276
    move-wide/from16 v23, v3

    .line 277
    .line 278
    int-to-double v3, v5

    .line 279
    div-double v3, v23, v3

    .line 280
    .line 281
    mul-double v3, v3, v21

    .line 282
    .line 283
    :cond_9
    const-wide v21, 0x412e848000000000L    # 1000000.0

    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    div-double v3, v21, v3

    .line 289
    .line 290
    double-to-long v4, v3

    .line 291
    :cond_a
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 292
    .line 293
    .line 294
    move-result-object v3

    .line 295
    invoke-static {v2, v3}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/O2;->b:Lcom/google/android/gms/internal/ads/b0;

    .line 300
    .line 301
    iget-object v4, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 302
    .line 303
    check-cast v4, Lcom/google/android/gms/internal/ads/A0;

    .line 304
    .line 305
    invoke-interface {v3, v4}, Lcom/google/android/gms/internal/ads/b0;->c(Lcom/google/android/gms/internal/ads/A0;)V

    .line 306
    .line 307
    .line 308
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 309
    .line 310
    check-cast v2, Ljava/lang/Long;

    .line 311
    .line 312
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 313
    .line 314
    .line 315
    move-result-wide v2

    .line 316
    iput-wide v2, v0, Lcom/google/android/gms/internal/ads/O2;->k:J

    .line 317
    .line 318
    const/4 v2, 0x1

    .line 319
    iput-boolean v2, v0, Lcom/google/android/gms/internal/ads/O2;->j:Z

    .line 320
    .line 321
    const/4 v4, 0x3

    .line 322
    goto :goto_7

    .line 323
    :cond_b
    const/4 v2, 0x1

    .line 324
    const/16 v3, 0xb3

    .line 325
    .line 326
    if-ne v12, v3, :cond_c

    .line 327
    .line 328
    iput-boolean v2, v10, Lcom/google/android/gms/internal/ads/N2;->a:Z

    .line 329
    .line 330
    :cond_c
    :goto_6
    sget-object v2, Lcom/google/android/gms/internal/ads/N2;->e:[B

    .line 331
    .line 332
    const/4 v3, 0x0

    .line 333
    const/4 v4, 0x3

    .line 334
    invoke-virtual {v10, v2, v3, v4}, Lcom/google/android/gms/internal/ads/N2;->a([BII)V

    .line 335
    .line 336
    .line 337
    goto :goto_7

    .line 338
    :cond_d
    const/4 v4, 0x3

    .line 339
    const/16 v17, 0x4

    .line 340
    .line 341
    :goto_7
    if-eqz v11, :cond_11

    .line 342
    .line 343
    if-lez v14, :cond_e

    .line 344
    .line 345
    invoke-virtual {v11, v8, v6, v9}, Lcom/google/android/gms/internal/ads/a3;->e([BII)V

    .line 346
    .line 347
    .line 348
    const/4 v3, 0x0

    .line 349
    goto :goto_8

    .line 350
    :cond_e
    neg-int v3, v14

    .line 351
    :goto_8
    invoke-virtual {v11, v3}, Lcom/google/android/gms/internal/ads/a3;->h(I)Z

    .line 352
    .line 353
    .line 354
    move-result v2

    .line 355
    if-eqz v2, :cond_f

    .line 356
    .line 357
    iget-object v2, v11, Lcom/google/android/gms/internal/ads/a3;->f:Ljava/lang/Object;

    .line 358
    .line 359
    check-cast v2, [B

    .line 360
    .line 361
    iget v3, v11, Lcom/google/android/gms/internal/ads/a3;->c:I

    .line 362
    .line 363
    invoke-static {v3, v2}, Lcom/google/android/gms/internal/ads/jb;->f(I[B)I

    .line 364
    .line 365
    .line 366
    move-result v2

    .line 367
    sget v3, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 368
    .line 369
    iget-object v3, v11, Lcom/google/android/gms/internal/ads/a3;->f:Ljava/lang/Object;

    .line 370
    .line 371
    check-cast v3, [B

    .line 372
    .line 373
    iget-object v5, v0, Lcom/google/android/gms/internal/ads/O2;->d:Lcom/google/android/gms/internal/ads/fo;

    .line 374
    .line 375
    invoke-virtual {v5, v2, v3}, Lcom/google/android/gms/internal/ads/fo;->g(I[B)V

    .line 376
    .line 377
    .line 378
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/O2;->c:Lcom/google/android/gms/internal/ads/h3;

    .line 379
    .line 380
    iget-wide v14, v0, Lcom/google/android/gms/internal/ads/O2;->n:J

    .line 381
    .line 382
    invoke-virtual {v2, v14, v15, v5}, Lcom/google/android/gms/internal/ads/h3;->a(JLcom/google/android/gms/internal/ads/fo;)V

    .line 383
    .line 384
    .line 385
    :cond_f
    const/16 v2, 0xb2

    .line 386
    .line 387
    if-ne v12, v2, :cond_11

    .line 388
    .line 389
    iget-object v3, v1, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 390
    .line 391
    const/16 v20, 0x2

    .line 392
    .line 393
    add-int/lit8 v5, v9, 0x2

    .line 394
    .line 395
    aget-byte v3, v3, v5

    .line 396
    .line 397
    const/4 v5, 0x1

    .line 398
    if-ne v3, v5, :cond_10

    .line 399
    .line 400
    invoke-virtual {v11, v2}, Lcom/google/android/gms/internal/ads/a3;->g(I)V

    .line 401
    .line 402
    .line 403
    :cond_10
    const/16 v12, 0xb2

    .line 404
    .line 405
    goto :goto_9

    .line 406
    :cond_11
    const/16 v20, 0x2

    .line 407
    .line 408
    :goto_9
    if-eqz v12, :cond_14

    .line 409
    .line 410
    const/16 v3, 0xb3

    .line 411
    .line 412
    if-ne v12, v3, :cond_12

    .line 413
    .line 414
    goto :goto_a

    .line 415
    :cond_12
    const/16 v2, 0xb8

    .line 416
    .line 417
    if-ne v12, v2, :cond_13

    .line 418
    .line 419
    const/4 v2, 0x1

    .line 420
    iput-boolean v2, v0, Lcom/google/android/gms/internal/ads/O2;->o:Z

    .line 421
    .line 422
    goto :goto_e

    .line 423
    :cond_13
    const/4 v2, 0x1

    .line 424
    goto :goto_e

    .line 425
    :cond_14
    :goto_a
    sub-int v26, v7, v9

    .line 426
    .line 427
    iget-boolean v2, v0, Lcom/google/android/gms/internal/ads/O2;->p:Z

    .line 428
    .line 429
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    if-eqz v2, :cond_15

    .line 435
    .line 436
    iget-boolean v2, v0, Lcom/google/android/gms/internal/ads/O2;->j:Z

    .line 437
    .line 438
    if-eqz v2, :cond_15

    .line 439
    .line 440
    iget-wide v2, v0, Lcom/google/android/gms/internal/ads/O2;->n:J

    .line 441
    .line 442
    cmp-long v9, v2, v5

    .line 443
    .line 444
    if-eqz v9, :cond_15

    .line 445
    .line 446
    iget-boolean v9, v0, Lcom/google/android/gms/internal/ads/O2;->o:Z

    .line 447
    .line 448
    iget-wide v10, v0, Lcom/google/android/gms/internal/ads/O2;->h:J

    .line 449
    .line 450
    iget-wide v14, v0, Lcom/google/android/gms/internal/ads/O2;->m:J

    .line 451
    .line 452
    sub-long/2addr v10, v14

    .line 453
    long-to-int v11, v10

    .line 454
    sub-int v25, v11, v26

    .line 455
    .line 456
    iget-object v10, v0, Lcom/google/android/gms/internal/ads/O2;->b:Lcom/google/android/gms/internal/ads/b0;

    .line 457
    .line 458
    const/16 v27, 0x0

    .line 459
    .line 460
    move-wide/from16 v22, v2

    .line 461
    .line 462
    move/from16 v24, v9

    .line 463
    .line 464
    move-object/from16 v21, v10

    .line 465
    .line 466
    invoke-interface/range {v21 .. v27}, Lcom/google/android/gms/internal/ads/b0;->e(JIIILcom/google/android/gms/internal/ads/a0;)V

    .line 467
    .line 468
    .line 469
    :cond_15
    move/from16 v2, v26

    .line 470
    .line 471
    iget-boolean v3, v0, Lcom/google/android/gms/internal/ads/O2;->i:Z

    .line 472
    .line 473
    if-eqz v3, :cond_17

    .line 474
    .line 475
    iget-boolean v3, v0, Lcom/google/android/gms/internal/ads/O2;->p:Z

    .line 476
    .line 477
    if-eqz v3, :cond_16

    .line 478
    .line 479
    goto :goto_b

    .line 480
    :cond_16
    const/4 v2, 0x1

    .line 481
    const/4 v3, 0x0

    .line 482
    goto :goto_d

    .line 483
    :cond_17
    :goto_b
    iget-wide v9, v0, Lcom/google/android/gms/internal/ads/O2;->h:J

    .line 484
    .line 485
    int-to-long v2, v2

    .line 486
    sub-long/2addr v9, v2

    .line 487
    iput-wide v9, v0, Lcom/google/android/gms/internal/ads/O2;->m:J

    .line 488
    .line 489
    iget-wide v2, v0, Lcom/google/android/gms/internal/ads/O2;->l:J

    .line 490
    .line 491
    cmp-long v9, v2, v5

    .line 492
    .line 493
    if-eqz v9, :cond_18

    .line 494
    .line 495
    goto :goto_c

    .line 496
    :cond_18
    iget-wide v2, v0, Lcom/google/android/gms/internal/ads/O2;->n:J

    .line 497
    .line 498
    cmp-long v9, v2, v5

    .line 499
    .line 500
    if-eqz v9, :cond_19

    .line 501
    .line 502
    iget-wide v9, v0, Lcom/google/android/gms/internal/ads/O2;->k:J

    .line 503
    .line 504
    add-long/2addr v2, v9

    .line 505
    goto :goto_c

    .line 506
    :cond_19
    move-wide v2, v5

    .line 507
    :goto_c
    iput-wide v2, v0, Lcom/google/android/gms/internal/ads/O2;->n:J

    .line 508
    .line 509
    const/4 v3, 0x0

    .line 510
    iput-boolean v3, v0, Lcom/google/android/gms/internal/ads/O2;->o:Z

    .line 511
    .line 512
    iput-wide v5, v0, Lcom/google/android/gms/internal/ads/O2;->l:J

    .line 513
    .line 514
    const/4 v2, 0x1

    .line 515
    iput-boolean v2, v0, Lcom/google/android/gms/internal/ads/O2;->i:Z

    .line 516
    .line 517
    :goto_d
    if-nez v12, :cond_1a

    .line 518
    .line 519
    const/4 v3, 0x1

    .line 520
    :cond_1a
    iput-boolean v3, v0, Lcom/google/android/gms/internal/ads/O2;->p:Z

    .line 521
    .line 522
    :goto_e
    move v6, v13

    .line 523
    const/4 v5, 0x3

    .line 524
    goto/16 :goto_0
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
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
.end method

.method public final d(Z)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/O2;->b:Lcom/google/android/gms/internal/ads/b0;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/K;->w(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-boolean v4, p0, Lcom/google/android/gms/internal/ads/O2;->o:Z

    .line 9
    .line 10
    iget-wide v0, p0, Lcom/google/android/gms/internal/ads/O2;->h:J

    .line 11
    .line 12
    iget-wide v2, p0, Lcom/google/android/gms/internal/ads/O2;->m:J

    .line 13
    .line 14
    sub-long/2addr v0, v2

    .line 15
    move-wide v2, v0

    .line 16
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/O2;->b:Lcom/google/android/gms/internal/ads/b0;

    .line 17
    .line 18
    move-wide v5, v2

    .line 19
    iget-wide v2, p0, Lcom/google/android/gms/internal/ads/O2;->n:J

    .line 20
    .line 21
    long-to-int v5, v5

    .line 22
    const/4 v6, 0x0

    .line 23
    const/4 v7, 0x0

    .line 24
    invoke-interface/range {v1 .. v7}, Lcom/google/android/gms/internal/ads/b0;->e(JIIILcom/google/android/gms/internal/ads/a0;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final e(Lcom/google/android/gms/internal/ads/H;Lcom/google/android/gms/internal/ads/k3;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/k3;->b()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/k3;->c()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p2, Lcom/google/android/gms/internal/ads/k3;->e:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/O2;->a:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/k3;->c()V

    .line 14
    .line 15
    .line 16
    iget v0, p2, Lcom/google/android/gms/internal/ads/k3;->c:I

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    invoke-interface {p1, v0, v1}, Lcom/google/android/gms/internal/ads/H;->r(II)Lcom/google/android/gms/internal/ads/b0;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/O2;->b:Lcom/google/android/gms/internal/ads/b0;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/O2;->c:Lcom/google/android/gms/internal/ads/h3;

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0, p1, p2}, Lcom/google/android/gms/internal/ads/h3;->b(Lcom/google/android/gms/internal/ads/H;Lcom/google/android/gms/internal/ads/k3;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
    .line 33
    .line 34
    .line 35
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
.end method

.method public final f(IJ)V
    .locals 0

    .line 1
    iput-wide p2, p0, Lcom/google/android/gms/internal/ads/O2;->l:J

    .line 2
    .line 3
    return-void
    .line 4
    .line 5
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
    .line 34
    .line 35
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
.end method
