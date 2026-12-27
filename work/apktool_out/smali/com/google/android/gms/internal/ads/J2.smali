.class public final Lcom/google/android/gms/internal/ads/J2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/M2;


# static fields
.field public static final w:[B


# instance fields
.field public final a:Z

.field public final b:Lcom/google/android/gms/internal/ads/d0;

.field public final c:Lcom/google/android/gms/internal/ads/fo;

.field public final d:Ljava/lang/String;

.field public final e:I

.field public f:Ljava/lang/String;

.field public g:Lcom/google/android/gms/internal/ads/b0;

.field public h:Lcom/google/android/gms/internal/ads/b0;

.field public i:I

.field public j:I

.field public k:I

.field public l:Z

.field public m:Z

.field public n:I

.field public o:I

.field public p:I

.field public q:Z

.field public r:J

.field public s:I

.field public t:J

.field public u:Lcom/google/android/gms/internal/ads/b0;

.field public v:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/4 v0, 0x3

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    sput-object v0, Lcom/google/android/gms/internal/ads/J2;->w:[B

    return-void

    nop

    :array_0
    .array-data 1
        0x49t
        0x44t
        0x33t
    .end array-data
.end method

.method public constructor <init>(ILjava/lang/String;Z)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/google/android/gms/internal/ads/d0;

    .line 5
    .line 6
    const/4 v1, 0x7

    .line 7
    new-array v2, v1, [B

    .line 8
    .line 9
    invoke-direct {v0, v1, v2}, Lcom/google/android/gms/internal/ads/d0;-><init>(I[B)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/J2;->b:Lcom/google/android/gms/internal/ads/d0;

    .line 13
    .line 14
    new-instance v0, Lcom/google/android/gms/internal/ads/fo;

    .line 15
    .line 16
    sget-object v1, Lcom/google/android/gms/internal/ads/J2;->w:[B

    .line 17
    .line 18
    const/16 v2, 0xa

    .line 19
    .line 20
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/ads/fo;-><init>([B)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/J2;->c:Lcom/google/android/gms/internal/ads/fo;

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    iput v0, p0, Lcom/google/android/gms/internal/ads/J2;->i:I

    .line 31
    .line 32
    iput v0, p0, Lcom/google/android/gms/internal/ads/J2;->j:I

    .line 33
    .line 34
    const/16 v0, 0x100

    .line 35
    .line 36
    iput v0, p0, Lcom/google/android/gms/internal/ads/J2;->k:I

    .line 37
    .line 38
    const/4 v0, -0x1

    .line 39
    iput v0, p0, Lcom/google/android/gms/internal/ads/J2;->n:I

    .line 40
    .line 41
    iput v0, p0, Lcom/google/android/gms/internal/ads/J2;->o:I

    .line 42
    .line 43
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/J2;->r:J

    .line 49
    .line 50
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/J2;->t:J

    .line 51
    .line 52
    iput-boolean p3, p0, Lcom/google/android/gms/internal/ads/J2;->a:Z

    .line 53
    .line 54
    iput-object p2, p0, Lcom/google/android/gms/internal/ads/J2;->d:Ljava/lang/String;

    .line 55
    .line 56
    iput p1, p0, Lcom/google/android/gms/internal/ads/J2;->e:I

    .line 57
    .line 58
    return-void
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
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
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
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/J2;->t:J

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/google/android/gms/internal/ads/J2;->m:Z

    .line 10
    .line 11
    iput v0, p0, Lcom/google/android/gms/internal/ads/J2;->i:I

    .line 12
    .line 13
    iput v0, p0, Lcom/google/android/gms/internal/ads/J2;->j:I

    .line 14
    .line 15
    const/16 v0, 0x100

    .line 16
    .line 17
    iput v0, p0, Lcom/google/android/gms/internal/ads/J2;->k:I

    .line 18
    .line 19
    return-void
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

.method public final c(Lcom/google/android/gms/internal/ads/fo;)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, -0x1

    .line 7
    const/4 v4, 0x2

    .line 8
    const/4 v5, 0x1

    .line 9
    iget-object v6, v0, Lcom/google/android/gms/internal/ads/J2;->g:Lcom/google/android/gms/internal/ads/b0;

    .line 10
    .line 11
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    sget v6, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 15
    .line 16
    :cond_0
    :goto_0
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->n()I

    .line 17
    .line 18
    .line 19
    move-result v6

    .line 20
    if-lez v6, :cond_1f

    .line 21
    .line 22
    iget v6, v0, Lcom/google/android/gms/internal/ads/J2;->i:I

    .line 23
    .line 24
    iget-object v7, v0, Lcom/google/android/gms/internal/ads/J2;->b:Lcom/google/android/gms/internal/ads/d0;

    .line 25
    .line 26
    const/16 v8, 0x100

    .line 27
    .line 28
    const/4 v9, 0x3

    .line 29
    const/4 v10, 0x4

    .line 30
    const/16 v11, 0xd

    .line 31
    .line 32
    iget-object v13, v0, Lcom/google/android/gms/internal/ads/J2;->c:Lcom/google/android/gms/internal/ads/fo;

    .line 33
    .line 34
    if-eqz v6, :cond_b

    .line 35
    .line 36
    if-eq v6, v5, :cond_8

    .line 37
    .line 38
    const/16 v14, 0xa

    .line 39
    .line 40
    if-eq v6, v4, :cond_7

    .line 41
    .line 42
    if-eq v6, v9, :cond_2

    .line 43
    .line 44
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->n()I

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    iget v7, v0, Lcom/google/android/gms/internal/ads/J2;->s:I

    .line 49
    .line 50
    iget v9, v0, Lcom/google/android/gms/internal/ads/J2;->j:I

    .line 51
    .line 52
    sub-int/2addr v7, v9

    .line 53
    invoke-static {v6, v7}, Ljava/lang/Math;->min(II)I

    .line 54
    .line 55
    .line 56
    move-result v6

    .line 57
    iget-object v7, v0, Lcom/google/android/gms/internal/ads/J2;->u:Lcom/google/android/gms/internal/ads/b0;

    .line 58
    .line 59
    invoke-interface {v7, v6, v1}, Lcom/google/android/gms/internal/ads/b0;->f(ILcom/google/android/gms/internal/ads/fo;)V

    .line 60
    .line 61
    .line 62
    iget v7, v0, Lcom/google/android/gms/internal/ads/J2;->j:I

    .line 63
    .line 64
    add-int/2addr v7, v6

    .line 65
    iput v7, v0, Lcom/google/android/gms/internal/ads/J2;->j:I

    .line 66
    .line 67
    iget v6, v0, Lcom/google/android/gms/internal/ads/J2;->s:I

    .line 68
    .line 69
    if-ne v7, v6, :cond_0

    .line 70
    .line 71
    iget-wide v6, v0, Lcom/google/android/gms/internal/ads/J2;->t:J

    .line 72
    .line 73
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    cmp-long v11, v6, v9

    .line 79
    .line 80
    if-eqz v11, :cond_1

    .line 81
    .line 82
    const/4 v6, 0x1

    .line 83
    goto :goto_1

    .line 84
    :cond_1
    const/4 v6, 0x0

    .line 85
    :goto_1
    invoke-static {v6}, Lcom/google/android/gms/internal/ads/K;->W(Z)V

    .line 86
    .line 87
    .line 88
    iget-object v9, v0, Lcom/google/android/gms/internal/ads/J2;->u:Lcom/google/android/gms/internal/ads/b0;

    .line 89
    .line 90
    iget-wide v10, v0, Lcom/google/android/gms/internal/ads/J2;->t:J

    .line 91
    .line 92
    iget v13, v0, Lcom/google/android/gms/internal/ads/J2;->s:I

    .line 93
    .line 94
    const/4 v15, 0x0

    .line 95
    const/4 v12, 0x1

    .line 96
    const/4 v14, 0x0

    .line 97
    invoke-interface/range {v9 .. v15}, Lcom/google/android/gms/internal/ads/b0;->e(JIIILcom/google/android/gms/internal/ads/a0;)V

    .line 98
    .line 99
    .line 100
    iget-wide v6, v0, Lcom/google/android/gms/internal/ads/J2;->t:J

    .line 101
    .line 102
    iget-wide v9, v0, Lcom/google/android/gms/internal/ads/J2;->v:J

    .line 103
    .line 104
    add-long/2addr v6, v9

    .line 105
    iput-wide v6, v0, Lcom/google/android/gms/internal/ads/J2;->t:J

    .line 106
    .line 107
    iput v2, v0, Lcom/google/android/gms/internal/ads/J2;->i:I

    .line 108
    .line 109
    iput v2, v0, Lcom/google/android/gms/internal/ads/J2;->j:I

    .line 110
    .line 111
    iput v8, v0, Lcom/google/android/gms/internal/ads/J2;->k:I

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_2
    iget-boolean v6, v0, Lcom/google/android/gms/internal/ads/J2;->l:Z

    .line 115
    .line 116
    const/4 v8, 0x5

    .line 117
    if-eq v5, v6, :cond_3

    .line 118
    .line 119
    const/4 v6, 0x5

    .line 120
    goto :goto_2

    .line 121
    :cond_3
    const/4 v6, 0x7

    .line 122
    :goto_2
    iget-object v13, v7, Lcom/google/android/gms/internal/ads/d0;->b:[B

    .line 123
    .line 124
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->n()I

    .line 125
    .line 126
    .line 127
    move-result v15

    .line 128
    const/16 v16, 0x7

    .line 129
    .line 130
    iget v12, v0, Lcom/google/android/gms/internal/ads/J2;->j:I

    .line 131
    .line 132
    sub-int v12, v6, v12

    .line 133
    .line 134
    invoke-static {v15, v12}, Ljava/lang/Math;->min(II)I

    .line 135
    .line 136
    .line 137
    move-result v12

    .line 138
    iget v15, v0, Lcom/google/android/gms/internal/ads/J2;->j:I

    .line 139
    .line 140
    invoke-virtual {v1, v13, v15, v12}, Lcom/google/android/gms/internal/ads/fo;->e([BII)V

    .line 141
    .line 142
    .line 143
    iget v13, v0, Lcom/google/android/gms/internal/ads/J2;->j:I

    .line 144
    .line 145
    add-int/2addr v13, v12

    .line 146
    iput v13, v0, Lcom/google/android/gms/internal/ads/J2;->j:I

    .line 147
    .line 148
    if-ne v13, v6, :cond_0

    .line 149
    .line 150
    invoke-virtual {v7, v2}, Lcom/google/android/gms/internal/ads/d0;->r(I)V

    .line 151
    .line 152
    .line 153
    iget-boolean v6, v0, Lcom/google/android/gms/internal/ads/J2;->q:Z

    .line 154
    .line 155
    if-nez v6, :cond_5

    .line 156
    .line 157
    invoke-virtual {v7, v4}, Lcom/google/android/gms/internal/ads/d0;->f(I)I

    .line 158
    .line 159
    .line 160
    move-result v6

    .line 161
    add-int/2addr v6, v5

    .line 162
    if-eq v6, v4, :cond_4

    .line 163
    .line 164
    new-instance v12, Ljava/lang/StringBuilder;

    .line 165
    .line 166
    const-string v13, "Detected audio object type: "

    .line 167
    .line 168
    invoke-direct {v12, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v12, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    const-string v6, ", but assuming AAC LC."

    .line 175
    .line 176
    invoke-virtual {v12, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v6

    .line 183
    invoke-static {v6}, Lcom/google/android/gms/internal/ads/jb;->x(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    :cond_4
    invoke-virtual {v7, v8}, Lcom/google/android/gms/internal/ads/d0;->t(I)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v7, v9}, Lcom/google/android/gms/internal/ads/d0;->f(I)I

    .line 190
    .line 191
    .line 192
    move-result v6

    .line 193
    iget v8, v0, Lcom/google/android/gms/internal/ads/J2;->o:I

    .line 194
    .line 195
    shr-int/lit8 v12, v8, 0x1

    .line 196
    .line 197
    and-int/lit8 v12, v12, 0x7

    .line 198
    .line 199
    or-int/lit8 v12, v12, 0x10

    .line 200
    .line 201
    int-to-byte v12, v12

    .line 202
    shl-int/lit8 v8, v8, 0x7

    .line 203
    .line 204
    shl-int/2addr v6, v9

    .line 205
    and-int/lit16 v8, v8, 0x80

    .line 206
    .line 207
    and-int/lit8 v6, v6, 0x78

    .line 208
    .line 209
    or-int/2addr v6, v8

    .line 210
    int-to-byte v6, v6

    .line 211
    new-array v8, v4, [B

    .line 212
    .line 213
    aput-byte v12, v8, v2

    .line 214
    .line 215
    aput-byte v6, v8, v5

    .line 216
    .line 217
    new-instance v6, Lcom/google/android/gms/internal/ads/d0;

    .line 218
    .line 219
    invoke-direct {v6, v4, v8}, Lcom/google/android/gms/internal/ads/d0;-><init>(I[B)V

    .line 220
    .line 221
    .line 222
    invoke-static {v6, v2}, Lcom/google/android/gms/internal/ads/jb;->g(Lcom/google/android/gms/internal/ads/d0;Z)Lcom/google/android/gms/internal/ads/t;

    .line 223
    .line 224
    .line 225
    move-result-object v6

    .line 226
    new-instance v9, Lcom/google/android/gms/internal/ads/S;

    .line 227
    .line 228
    invoke-direct {v9}, Lcom/google/android/gms/internal/ads/S;-><init>()V

    .line 229
    .line 230
    .line 231
    iget-object v12, v0, Lcom/google/android/gms/internal/ads/J2;->f:Ljava/lang/String;

    .line 232
    .line 233
    iput-object v12, v9, Lcom/google/android/gms/internal/ads/S;->a:Ljava/lang/String;

    .line 234
    .line 235
    const-string v12, "audio/mp4a-latm"

    .line 236
    .line 237
    invoke-virtual {v9, v12}, Lcom/google/android/gms/internal/ads/S;->b(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    iget-object v12, v6, Lcom/google/android/gms/internal/ads/t;->a:Ljava/lang/String;

    .line 241
    .line 242
    iput-object v12, v9, Lcom/google/android/gms/internal/ads/S;->i:Ljava/lang/String;

    .line 243
    .line 244
    iget v12, v6, Lcom/google/android/gms/internal/ads/t;->c:I

    .line 245
    .line 246
    iput v12, v9, Lcom/google/android/gms/internal/ads/S;->y:I

    .line 247
    .line 248
    iget v6, v6, Lcom/google/android/gms/internal/ads/t;->b:I

    .line 249
    .line 250
    iput v6, v9, Lcom/google/android/gms/internal/ads/S;->z:I

    .line 251
    .line 252
    invoke-static {v8}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 253
    .line 254
    .line 255
    move-result-object v6

    .line 256
    iput-object v6, v9, Lcom/google/android/gms/internal/ads/S;->n:Ljava/util/List;

    .line 257
    .line 258
    iget-object v6, v0, Lcom/google/android/gms/internal/ads/J2;->d:Ljava/lang/String;

    .line 259
    .line 260
    iput-object v6, v9, Lcom/google/android/gms/internal/ads/S;->d:Ljava/lang/String;

    .line 261
    .line 262
    iget v6, v0, Lcom/google/android/gms/internal/ads/J2;->e:I

    .line 263
    .line 264
    iput v6, v9, Lcom/google/android/gms/internal/ads/S;->f:I

    .line 265
    .line 266
    new-instance v6, Lcom/google/android/gms/internal/ads/A0;

    .line 267
    .line 268
    invoke-direct {v6, v9}, Lcom/google/android/gms/internal/ads/A0;-><init>(Lcom/google/android/gms/internal/ads/S;)V

    .line 269
    .line 270
    .line 271
    iget v8, v6, Lcom/google/android/gms/internal/ads/A0;->A:I

    .line 272
    .line 273
    int-to-long v8, v8

    .line 274
    const-wide/32 v12, 0x3d090000

    .line 275
    .line 276
    .line 277
    div-long/2addr v12, v8

    .line 278
    iput-wide v12, v0, Lcom/google/android/gms/internal/ads/J2;->r:J

    .line 279
    .line 280
    iget-object v8, v0, Lcom/google/android/gms/internal/ads/J2;->g:Lcom/google/android/gms/internal/ads/b0;

    .line 281
    .line 282
    invoke-interface {v8, v6}, Lcom/google/android/gms/internal/ads/b0;->c(Lcom/google/android/gms/internal/ads/A0;)V

    .line 283
    .line 284
    .line 285
    iput-boolean v5, v0, Lcom/google/android/gms/internal/ads/J2;->q:Z

    .line 286
    .line 287
    goto :goto_3

    .line 288
    :cond_5
    invoke-virtual {v7, v14}, Lcom/google/android/gms/internal/ads/d0;->t(I)V

    .line 289
    .line 290
    .line 291
    :goto_3
    invoke-virtual {v7, v10}, Lcom/google/android/gms/internal/ads/d0;->t(I)V

    .line 292
    .line 293
    .line 294
    invoke-virtual {v7, v11}, Lcom/google/android/gms/internal/ads/d0;->f(I)I

    .line 295
    .line 296
    .line 297
    move-result v6

    .line 298
    add-int/lit8 v7, v6, -0x7

    .line 299
    .line 300
    iget-boolean v8, v0, Lcom/google/android/gms/internal/ads/J2;->l:Z

    .line 301
    .line 302
    if-eqz v8, :cond_6

    .line 303
    .line 304
    add-int/lit8 v7, v6, -0x9

    .line 305
    .line 306
    :cond_6
    iget-object v6, v0, Lcom/google/android/gms/internal/ads/J2;->g:Lcom/google/android/gms/internal/ads/b0;

    .line 307
    .line 308
    iget-wide v8, v0, Lcom/google/android/gms/internal/ads/J2;->r:J

    .line 309
    .line 310
    iput v10, v0, Lcom/google/android/gms/internal/ads/J2;->i:I

    .line 311
    .line 312
    iput v2, v0, Lcom/google/android/gms/internal/ads/J2;->j:I

    .line 313
    .line 314
    iput-object v6, v0, Lcom/google/android/gms/internal/ads/J2;->u:Lcom/google/android/gms/internal/ads/b0;

    .line 315
    .line 316
    iput-wide v8, v0, Lcom/google/android/gms/internal/ads/J2;->v:J

    .line 317
    .line 318
    iput v7, v0, Lcom/google/android/gms/internal/ads/J2;->s:I

    .line 319
    .line 320
    goto/16 :goto_0

    .line 321
    .line 322
    :cond_7
    iget-object v6, v13, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 323
    .line 324
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->n()I

    .line 325
    .line 326
    .line 327
    move-result v7

    .line 328
    iget v8, v0, Lcom/google/android/gms/internal/ads/J2;->j:I

    .line 329
    .line 330
    rsub-int/lit8 v8, v8, 0xa

    .line 331
    .line 332
    invoke-static {v7, v8}, Ljava/lang/Math;->min(II)I

    .line 333
    .line 334
    .line 335
    move-result v7

    .line 336
    iget v8, v0, Lcom/google/android/gms/internal/ads/J2;->j:I

    .line 337
    .line 338
    invoke-virtual {v1, v6, v8, v7}, Lcom/google/android/gms/internal/ads/fo;->e([BII)V

    .line 339
    .line 340
    .line 341
    iget v6, v0, Lcom/google/android/gms/internal/ads/J2;->j:I

    .line 342
    .line 343
    add-int/2addr v6, v7

    .line 344
    iput v6, v0, Lcom/google/android/gms/internal/ads/J2;->j:I

    .line 345
    .line 346
    if-ne v6, v14, :cond_0

    .line 347
    .line 348
    iget-object v6, v0, Lcom/google/android/gms/internal/ads/J2;->h:Lcom/google/android/gms/internal/ads/b0;

    .line 349
    .line 350
    invoke-interface {v6, v14, v13}, Lcom/google/android/gms/internal/ads/b0;->f(ILcom/google/android/gms/internal/ads/fo;)V

    .line 351
    .line 352
    .line 353
    const/4 v6, 0x6

    .line 354
    invoke-virtual {v13, v6}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 355
    .line 356
    .line 357
    iget-object v6, v0, Lcom/google/android/gms/internal/ads/J2;->h:Lcom/google/android/gms/internal/ads/b0;

    .line 358
    .line 359
    invoke-virtual {v13}, Lcom/google/android/gms/internal/ads/fo;->t()I

    .line 360
    .line 361
    .line 362
    move-result v7

    .line 363
    add-int/2addr v7, v14

    .line 364
    iput v10, v0, Lcom/google/android/gms/internal/ads/J2;->i:I

    .line 365
    .line 366
    iput v14, v0, Lcom/google/android/gms/internal/ads/J2;->j:I

    .line 367
    .line 368
    iput-object v6, v0, Lcom/google/android/gms/internal/ads/J2;->u:Lcom/google/android/gms/internal/ads/b0;

    .line 369
    .line 370
    const-wide/16 v8, 0x0

    .line 371
    .line 372
    iput-wide v8, v0, Lcom/google/android/gms/internal/ads/J2;->v:J

    .line 373
    .line 374
    iput v7, v0, Lcom/google/android/gms/internal/ads/J2;->s:I

    .line 375
    .line 376
    goto/16 :goto_0

    .line 377
    .line 378
    :cond_8
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->n()I

    .line 379
    .line 380
    .line 381
    move-result v6

    .line 382
    if-eqz v6, :cond_0

    .line 383
    .line 384
    iget-object v6, v7, Lcom/google/android/gms/internal/ads/d0;->b:[B

    .line 385
    .line 386
    iget-object v11, v1, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 387
    .line 388
    iget v12, v1, Lcom/google/android/gms/internal/ads/fo;->b:I

    .line 389
    .line 390
    aget-byte v11, v11, v12

    .line 391
    .line 392
    aput-byte v11, v6, v2

    .line 393
    .line 394
    invoke-virtual {v7, v4}, Lcom/google/android/gms/internal/ads/d0;->r(I)V

    .line 395
    .line 396
    .line 397
    invoke-virtual {v7, v10}, Lcom/google/android/gms/internal/ads/d0;->f(I)I

    .line 398
    .line 399
    .line 400
    move-result v6

    .line 401
    iget v7, v0, Lcom/google/android/gms/internal/ads/J2;->o:I

    .line 402
    .line 403
    if-eq v7, v3, :cond_9

    .line 404
    .line 405
    if-eq v6, v7, :cond_9

    .line 406
    .line 407
    iput-boolean v2, v0, Lcom/google/android/gms/internal/ads/J2;->m:Z

    .line 408
    .line 409
    iput v2, v0, Lcom/google/android/gms/internal/ads/J2;->i:I

    .line 410
    .line 411
    iput v2, v0, Lcom/google/android/gms/internal/ads/J2;->j:I

    .line 412
    .line 413
    iput v8, v0, Lcom/google/android/gms/internal/ads/J2;->k:I

    .line 414
    .line 415
    goto/16 :goto_0

    .line 416
    .line 417
    :cond_9
    iget-boolean v7, v0, Lcom/google/android/gms/internal/ads/J2;->m:Z

    .line 418
    .line 419
    if-nez v7, :cond_a

    .line 420
    .line 421
    iput-boolean v5, v0, Lcom/google/android/gms/internal/ads/J2;->m:Z

    .line 422
    .line 423
    iget v7, v0, Lcom/google/android/gms/internal/ads/J2;->p:I

    .line 424
    .line 425
    iput v7, v0, Lcom/google/android/gms/internal/ads/J2;->n:I

    .line 426
    .line 427
    iput v6, v0, Lcom/google/android/gms/internal/ads/J2;->o:I

    .line 428
    .line 429
    :cond_a
    iput v9, v0, Lcom/google/android/gms/internal/ads/J2;->i:I

    .line 430
    .line 431
    iput v2, v0, Lcom/google/android/gms/internal/ads/J2;->j:I

    .line 432
    .line 433
    goto/16 :goto_0

    .line 434
    .line 435
    :cond_b
    const/16 v16, 0x7

    .line 436
    .line 437
    iget-object v6, v1, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 438
    .line 439
    iget v12, v1, Lcom/google/android/gms/internal/ads/fo;->b:I

    .line 440
    .line 441
    iget v14, v1, Lcom/google/android/gms/internal/ads/fo;->c:I

    .line 442
    .line 443
    :goto_4
    if-ge v12, v14, :cond_1e

    .line 444
    .line 445
    add-int/lit8 v15, v12, 0x1

    .line 446
    .line 447
    aget-byte v8, v6, v12

    .line 448
    .line 449
    const/16 v17, 0x3

    .line 450
    .line 451
    and-int/lit16 v9, v8, 0xff

    .line 452
    .line 453
    iget v11, v0, Lcom/google/android/gms/internal/ads/J2;->k:I

    .line 454
    .line 455
    const/16 v4, 0x200

    .line 456
    .line 457
    if-ne v11, v4, :cond_c

    .line 458
    .line 459
    int-to-byte v11, v9

    .line 460
    and-int/lit16 v11, v11, 0xff

    .line 461
    .line 462
    const v19, 0xff00

    .line 463
    .line 464
    .line 465
    or-int v11, v11, v19

    .line 466
    .line 467
    const v20, 0xfff6

    .line 468
    .line 469
    .line 470
    and-int v11, v11, v20

    .line 471
    .line 472
    const v4, 0xfff0

    .line 473
    .line 474
    .line 475
    if-ne v11, v4, :cond_c

    .line 476
    .line 477
    iget-boolean v11, v0, Lcom/google/android/gms/internal/ads/J2;->m:Z

    .line 478
    .line 479
    if-nez v11, :cond_10

    .line 480
    .line 481
    add-int/lit8 v11, v12, -0x1

    .line 482
    .line 483
    invoke-virtual {v1, v12}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 484
    .line 485
    .line 486
    iget-object v4, v7, Lcom/google/android/gms/internal/ads/d0;->b:[B

    .line 487
    .line 488
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->n()I

    .line 489
    .line 490
    .line 491
    move-result v3

    .line 492
    if-ge v3, v5, :cond_e

    .line 493
    .line 494
    :cond_c
    const/4 v2, -0x1

    .line 495
    :cond_d
    const/4 v4, 0x1

    .line 496
    goto/16 :goto_a

    .line 497
    .line 498
    :cond_e
    invoke-virtual {v1, v4, v2, v5}, Lcom/google/android/gms/internal/ads/fo;->e([BII)V

    .line 499
    .line 500
    .line 501
    invoke-virtual {v7, v10}, Lcom/google/android/gms/internal/ads/d0;->r(I)V

    .line 502
    .line 503
    .line 504
    invoke-virtual {v7, v5}, Lcom/google/android/gms/internal/ads/d0;->f(I)I

    .line 505
    .line 506
    .line 507
    move-result v3

    .line 508
    iget v4, v0, Lcom/google/android/gms/internal/ads/J2;->n:I

    .line 509
    .line 510
    const/4 v10, -0x1

    .line 511
    if-eq v4, v10, :cond_f

    .line 512
    .line 513
    if-ne v3, v4, :cond_c

    .line 514
    .line 515
    :cond_f
    iget v4, v0, Lcom/google/android/gms/internal/ads/J2;->o:I

    .line 516
    .line 517
    if-eq v4, v10, :cond_12

    .line 518
    .line 519
    iget-object v4, v7, Lcom/google/android/gms/internal/ads/d0;->b:[B

    .line 520
    .line 521
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->n()I

    .line 522
    .line 523
    .line 524
    move-result v10

    .line 525
    if-ge v10, v5, :cond_11

    .line 526
    .line 527
    :cond_10
    const/4 v2, -0x1

    .line 528
    const/16 v21, 0x1

    .line 529
    .line 530
    goto/16 :goto_6

    .line 531
    .line 532
    :cond_11
    invoke-virtual {v1, v4, v2, v5}, Lcom/google/android/gms/internal/ads/fo;->e([BII)V

    .line 533
    .line 534
    .line 535
    const/4 v4, 0x2

    .line 536
    invoke-virtual {v7, v4}, Lcom/google/android/gms/internal/ads/d0;->r(I)V

    .line 537
    .line 538
    .line 539
    const/4 v4, 0x4

    .line 540
    invoke-virtual {v7, v4}, Lcom/google/android/gms/internal/ads/d0;->f(I)I

    .line 541
    .line 542
    .line 543
    move-result v10

    .line 544
    const/16 v21, 0x1

    .line 545
    .line 546
    iget v5, v0, Lcom/google/android/gms/internal/ads/J2;->o:I

    .line 547
    .line 548
    if-ne v10, v5, :cond_c

    .line 549
    .line 550
    invoke-virtual {v1, v15}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 551
    .line 552
    .line 553
    goto :goto_5

    .line 554
    :cond_12
    const/4 v4, 0x4

    .line 555
    const/16 v21, 0x1

    .line 556
    .line 557
    :goto_5
    iget-object v5, v7, Lcom/google/android/gms/internal/ads/d0;->b:[B

    .line 558
    .line 559
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->n()I

    .line 560
    .line 561
    .line 562
    move-result v10

    .line 563
    if-ge v10, v4, :cond_14

    .line 564
    .line 565
    :cond_13
    const/4 v2, -0x1

    .line 566
    goto :goto_6

    .line 567
    :cond_14
    invoke-virtual {v1, v5, v2, v4}, Lcom/google/android/gms/internal/ads/fo;->e([BII)V

    .line 568
    .line 569
    .line 570
    const/16 v5, 0xe

    .line 571
    .line 572
    invoke-virtual {v7, v5}, Lcom/google/android/gms/internal/ads/d0;->r(I)V

    .line 573
    .line 574
    .line 575
    const/16 v5, 0xd

    .line 576
    .line 577
    invoke-virtual {v7, v5}, Lcom/google/android/gms/internal/ads/d0;->f(I)I

    .line 578
    .line 579
    .line 580
    move-result v10

    .line 581
    const/4 v4, 0x7

    .line 582
    if-lt v10, v4, :cond_c

    .line 583
    .line 584
    iget-object v4, v1, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 585
    .line 586
    iget v5, v1, Lcom/google/android/gms/internal/ads/fo;->c:I

    .line 587
    .line 588
    add-int/2addr v11, v10

    .line 589
    if-ge v11, v5, :cond_13

    .line 590
    .line 591
    aget-byte v10, v4, v11

    .line 592
    .line 593
    const/4 v2, -0x1

    .line 594
    if-ne v10, v2, :cond_15

    .line 595
    .line 596
    add-int/lit8 v11, v11, 0x1

    .line 597
    .line 598
    if-eq v11, v5, :cond_16

    .line 599
    .line 600
    aget-byte v4, v4, v11

    .line 601
    .line 602
    and-int/lit16 v5, v4, 0xff

    .line 603
    .line 604
    or-int v5, v5, v19

    .line 605
    .line 606
    and-int v5, v5, v20

    .line 607
    .line 608
    const v10, 0xfff0

    .line 609
    .line 610
    .line 611
    if-ne v5, v10, :cond_d

    .line 612
    .line 613
    and-int/lit8 v4, v4, 0x8

    .line 614
    .line 615
    shr-int/lit8 v4, v4, 0x3

    .line 616
    .line 617
    if-ne v4, v3, :cond_d

    .line 618
    .line 619
    goto :goto_6

    .line 620
    :cond_15
    const/16 v3, 0x49

    .line 621
    .line 622
    if-ne v10, v3, :cond_d

    .line 623
    .line 624
    add-int/lit8 v3, v11, 0x1

    .line 625
    .line 626
    if-eq v3, v5, :cond_16

    .line 627
    .line 628
    aget-byte v3, v4, v3

    .line 629
    .line 630
    const/16 v10, 0x44

    .line 631
    .line 632
    if-ne v3, v10, :cond_d

    .line 633
    .line 634
    const/16 v18, 0x2

    .line 635
    .line 636
    add-int/lit8 v11, v11, 0x2

    .line 637
    .line 638
    if-eq v11, v5, :cond_16

    .line 639
    .line 640
    aget-byte v3, v4, v11

    .line 641
    .line 642
    const/16 v4, 0x33

    .line 643
    .line 644
    if-ne v3, v4, :cond_d

    .line 645
    .line 646
    :cond_16
    :goto_6
    and-int/lit8 v3, v8, 0x8

    .line 647
    .line 648
    shr-int/lit8 v3, v3, 0x3

    .line 649
    .line 650
    iput v3, v0, Lcom/google/android/gms/internal/ads/J2;->p:I

    .line 651
    .line 652
    and-int/lit8 v3, v8, 0x1

    .line 653
    .line 654
    xor-int/lit8 v3, v3, 0x1

    .line 655
    .line 656
    const/4 v4, 0x1

    .line 657
    if-eq v4, v3, :cond_17

    .line 658
    .line 659
    const/4 v3, 0x0

    .line 660
    goto :goto_7

    .line 661
    :cond_17
    const/4 v3, 0x1

    .line 662
    :goto_7
    iput-boolean v3, v0, Lcom/google/android/gms/internal/ads/J2;->l:Z

    .line 663
    .line 664
    iget-boolean v3, v0, Lcom/google/android/gms/internal/ads/J2;->m:Z

    .line 665
    .line 666
    if-nez v3, :cond_18

    .line 667
    .line 668
    iput v4, v0, Lcom/google/android/gms/internal/ads/J2;->i:I

    .line 669
    .line 670
    const/4 v3, 0x0

    .line 671
    iput v3, v0, Lcom/google/android/gms/internal/ads/J2;->j:I

    .line 672
    .line 673
    goto :goto_8

    .line 674
    :cond_18
    const/4 v3, 0x0

    .line 675
    const/4 v5, 0x3

    .line 676
    iput v5, v0, Lcom/google/android/gms/internal/ads/J2;->i:I

    .line 677
    .line 678
    iput v3, v0, Lcom/google/android/gms/internal/ads/J2;->j:I

    .line 679
    .line 680
    :goto_8
    invoke-virtual {v1, v15}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 681
    .line 682
    .line 683
    :goto_9
    const/4 v2, 0x0

    .line 684
    const/4 v3, -0x1

    .line 685
    const/4 v4, 0x2

    .line 686
    const/4 v5, 0x1

    .line 687
    goto/16 :goto_0

    .line 688
    .line 689
    :goto_a
    iget v3, v0, Lcom/google/android/gms/internal/ads/J2;->k:I

    .line 690
    .line 691
    or-int v5, v3, v9

    .line 692
    .line 693
    const/16 v8, 0x149

    .line 694
    .line 695
    if-eq v5, v8, :cond_1d

    .line 696
    .line 697
    const/16 v8, 0x1ff

    .line 698
    .line 699
    if-eq v5, v8, :cond_1c

    .line 700
    .line 701
    const/16 v8, 0x344

    .line 702
    .line 703
    if-eq v5, v8, :cond_1b

    .line 704
    .line 705
    const/16 v8, 0x433

    .line 706
    .line 707
    if-eq v5, v8, :cond_1a

    .line 708
    .line 709
    const/16 v5, 0x100

    .line 710
    .line 711
    if-eq v3, v5, :cond_19

    .line 712
    .line 713
    iput v5, v0, Lcom/google/android/gms/internal/ads/J2;->k:I

    .line 714
    .line 715
    :goto_b
    const/4 v2, 0x0

    .line 716
    const/4 v3, -0x1

    .line 717
    const/4 v4, 0x2

    .line 718
    const/4 v5, 0x1

    .line 719
    const/16 v8, 0x100

    .line 720
    .line 721
    const/4 v9, 0x3

    .line 722
    const/4 v10, 0x4

    .line 723
    const/16 v11, 0xd

    .line 724
    .line 725
    const/16 v16, 0x7

    .line 726
    .line 727
    goto/16 :goto_4

    .line 728
    .line 729
    :cond_19
    const/4 v3, 0x2

    .line 730
    const/4 v8, 0x3

    .line 731
    const/4 v9, 0x0

    .line 732
    goto :goto_d

    .line 733
    :cond_1a
    const/4 v3, 0x2

    .line 734
    iput v3, v0, Lcom/google/android/gms/internal/ads/J2;->i:I

    .line 735
    .line 736
    const/4 v8, 0x3

    .line 737
    iput v8, v0, Lcom/google/android/gms/internal/ads/J2;->j:I

    .line 738
    .line 739
    const/4 v9, 0x0

    .line 740
    iput v9, v0, Lcom/google/android/gms/internal/ads/J2;->s:I

    .line 741
    .line 742
    invoke-virtual {v13, v9}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 743
    .line 744
    .line 745
    invoke-virtual {v1, v15}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 746
    .line 747
    .line 748
    goto :goto_9

    .line 749
    :cond_1b
    const/4 v3, 0x2

    .line 750
    const/16 v5, 0x100

    .line 751
    .line 752
    const/4 v8, 0x3

    .line 753
    const/4 v9, 0x0

    .line 754
    const/16 v10, 0x400

    .line 755
    .line 756
    :goto_c
    iput v10, v0, Lcom/google/android/gms/internal/ads/J2;->k:I

    .line 757
    .line 758
    goto :goto_d

    .line 759
    :cond_1c
    const/4 v3, 0x2

    .line 760
    const/16 v5, 0x100

    .line 761
    .line 762
    const/4 v8, 0x3

    .line 763
    const/4 v9, 0x0

    .line 764
    const/16 v10, 0x200

    .line 765
    .line 766
    goto :goto_c

    .line 767
    :cond_1d
    const/4 v3, 0x2

    .line 768
    const/16 v5, 0x100

    .line 769
    .line 770
    const/4 v8, 0x3

    .line 771
    const/4 v9, 0x0

    .line 772
    const/16 v10, 0x300

    .line 773
    .line 774
    goto :goto_c

    .line 775
    :goto_d
    move v12, v15

    .line 776
    goto :goto_b

    .line 777
    :cond_1e
    const/4 v2, -0x1

    .line 778
    const/4 v3, 0x2

    .line 779
    const/4 v4, 0x1

    .line 780
    const/4 v9, 0x0

    .line 781
    invoke-virtual {v1, v12}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 782
    .line 783
    .line 784
    goto :goto_9

    .line 785
    :cond_1f
    return-void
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
    .locals 0

    .line 1
    return-void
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
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/J2;->f:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/k3;->c()V

    .line 14
    .line 15
    .line 16
    iget v0, p2, Lcom/google/android/gms/internal/ads/k3;->c:I

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-interface {p1, v0, v1}, Lcom/google/android/gms/internal/ads/H;->r(II)Lcom/google/android/gms/internal/ads/b0;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/J2;->g:Lcom/google/android/gms/internal/ads/b0;

    .line 24
    .line 25
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/J2;->u:Lcom/google/android/gms/internal/ads/b0;

    .line 26
    .line 27
    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/J2;->a:Z

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/k3;->b()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/k3;->c()V

    .line 35
    .line 36
    .line 37
    iget v0, p2, Lcom/google/android/gms/internal/ads/k3;->c:I

    .line 38
    .line 39
    const/4 v1, 0x5

    .line 40
    invoke-interface {p1, v0, v1}, Lcom/google/android/gms/internal/ads/H;->r(II)Lcom/google/android/gms/internal/ads/b0;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/J2;->h:Lcom/google/android/gms/internal/ads/b0;

    .line 45
    .line 46
    new-instance v0, Lcom/google/android/gms/internal/ads/S;

    .line 47
    .line 48
    invoke-direct {v0}, Lcom/google/android/gms/internal/ads/S;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/k3;->c()V

    .line 52
    .line 53
    .line 54
    iget-object p2, p2, Lcom/google/android/gms/internal/ads/k3;->e:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast p2, Ljava/lang/String;

    .line 57
    .line 58
    iput-object p2, v0, Lcom/google/android/gms/internal/ads/S;->a:Ljava/lang/String;

    .line 59
    .line 60
    const-string p2, "application/id3"

    .line 61
    .line 62
    invoke-virtual {v0, p2}, Lcom/google/android/gms/internal/ads/S;->b(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    new-instance p2, Lcom/google/android/gms/internal/ads/A0;

    .line 66
    .line 67
    invoke-direct {p2, v0}, Lcom/google/android/gms/internal/ads/A0;-><init>(Lcom/google/android/gms/internal/ads/S;)V

    .line 68
    .line 69
    .line 70
    invoke-interface {p1, p2}, Lcom/google/android/gms/internal/ads/b0;->c(Lcom/google/android/gms/internal/ads/A0;)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_0
    new-instance p1, Lcom/google/android/gms/internal/ads/E;

    .line 75
    .line 76
    invoke-direct {p1}, Lcom/google/android/gms/internal/ads/E;-><init>()V

    .line 77
    .line 78
    .line 79
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/J2;->h:Lcom/google/android/gms/internal/ads/b0;

    .line 80
    .line 81
    return-void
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
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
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
.end method

.method public final f(IJ)V
    .locals 0

    .line 1
    iput-wide p2, p0, Lcom/google/android/gms/internal/ads/J2;->t:J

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
