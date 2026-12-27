.class public final Lcom/google/android/gms/internal/ads/y0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/F;


# instance fields
.field public final a:Lcom/google/android/gms/internal/ads/fo;

.field public b:Lcom/google/android/gms/internal/ads/H;

.field public c:I

.field public d:I

.field public e:I

.field public f:J

.field public g:Lcom/google/android/gms/internal/ads/V0;

.field public h:Lcom/google/android/gms/internal/ads/B;

.field public i:LA1/e;

.field public j:Lcom/google/android/gms/internal/ads/B1;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/google/android/gms/internal/ads/fo;

    .line 5
    .line 6
    const/4 v1, 0x6

    .line 7
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/ads/fo;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/y0;->a:Lcom/google/android/gms/internal/ads/fo;

    .line 11
    .line 12
    const-wide/16 v0, -0x1

    .line 13
    .line 14
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/y0;->f:J

    .line 15
    .line 16
    return-void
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


# virtual methods
.method public final a(Lcom/google/android/gms/internal/ads/B;)I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/y0;->a:Lcom/google/android/gms/internal/ads/fo;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/fo;->f(I)V

    .line 5
    .line 6
    .line 7
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-virtual {p1, v2, v3, v1, v3}, Lcom/google/android/gms/internal/ads/B;->D([BIIZ)Z

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->y()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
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
.end method

.method public final b()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/y0;->b:Lcom/google/android/gms/internal/ads/H;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/H;->q()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/y0;->b:Lcom/google/android/gms/internal/ads/H;

    .line 10
    .line 11
    new-instance v1, Lcom/google/android/gms/internal/ads/M;

    .line 12
    .line 13
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    const-wide/16 v4, 0x0

    .line 19
    .line 20
    invoke-direct {v1, v2, v3, v4, v5}, Lcom/google/android/gms/internal/ads/M;-><init>(JJ)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0, v1}, Lcom/google/android/gms/internal/ads/H;->t(Lcom/google/android/gms/internal/ads/V;)V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x6

    .line 27
    iput v0, p0, Lcom/google/android/gms/internal/ads/y0;->c:I

    .line 28
    .line 29
    return-void
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final c()V
    .locals 0

    .line 1
    return-void
.end method

.method public final e(JJ)V
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    iput p1, p0, Lcom/google/android/gms/internal/ads/y0;->c:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/y0;->j:Lcom/google/android/gms/internal/ads/B1;

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget v0, p0, Lcom/google/android/gms/internal/ads/y0;->c:I

    .line 15
    .line 16
    const/4 v1, 0x5

    .line 17
    if-ne v0, v1, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/y0;->j:Lcom/google/android/gms/internal/ads/B1;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/google/android/gms/internal/ads/B1;->e(JJ)V

    .line 25
    .line 26
    .line 27
    :cond_1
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

.method public final synthetic f()Lcom/google/android/gms/internal/ads/F;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final h(Lcom/google/android/gms/internal/ads/G;Lcom/google/android/gms/internal/ads/J;)I
    .locals 32

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const/4 v3, -0x1

    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v5, 0x1

    .line 10
    iget v6, v0, Lcom/google/android/gms/internal/ads/y0;->c:I

    .line 11
    .line 12
    const/4 v7, 0x4

    .line 13
    iget-object v8, v0, Lcom/google/android/gms/internal/ads/y0;->a:Lcom/google/android/gms/internal/ads/fo;

    .line 14
    .line 15
    const-wide/16 v9, -0x1

    .line 16
    .line 17
    const/4 v11, 0x2

    .line 18
    if-eqz v6, :cond_26

    .line 19
    .line 20
    if-eq v6, v5, :cond_25

    .line 21
    .line 22
    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    if-eq v6, v11, :cond_a

    .line 28
    .line 29
    const/4 v9, 0x5

    .line 30
    if-eq v6, v7, :cond_5

    .line 31
    .line 32
    if-eq v6, v9, :cond_1

    .line 33
    .line 34
    const/4 v1, 0x6

    .line 35
    if-ne v6, v1, :cond_0

    .line 36
    .line 37
    return v3

    .line 38
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 39
    .line 40
    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 41
    .line 42
    .line 43
    throw v1

    .line 44
    :cond_1
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/y0;->i:LA1/e;

    .line 45
    .line 46
    if-eqz v3, :cond_2

    .line 47
    .line 48
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/y0;->h:Lcom/google/android/gms/internal/ads/B;

    .line 49
    .line 50
    if-eq v1, v3, :cond_3

    .line 51
    .line 52
    :cond_2
    check-cast v1, Lcom/google/android/gms/internal/ads/B;

    .line 53
    .line 54
    iput-object v1, v0, Lcom/google/android/gms/internal/ads/y0;->h:Lcom/google/android/gms/internal/ads/B;

    .line 55
    .line 56
    new-instance v3, LA1/e;

    .line 57
    .line 58
    iget-wide v6, v0, Lcom/google/android/gms/internal/ads/y0;->f:J

    .line 59
    .line 60
    invoke-direct {v3, v1, v6, v7}, LA1/e;-><init>(Lcom/google/android/gms/internal/ads/B;J)V

    .line 61
    .line 62
    .line 63
    iput-object v3, v0, Lcom/google/android/gms/internal/ads/y0;->i:LA1/e;

    .line 64
    .line 65
    :cond_3
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/y0;->j:Lcom/google/android/gms/internal/ads/B1;

    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/y0;->i:LA1/e;

    .line 71
    .line 72
    invoke-virtual {v1, v3, v2}, Lcom/google/android/gms/internal/ads/B1;->h(Lcom/google/android/gms/internal/ads/G;Lcom/google/android/gms/internal/ads/J;)I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-ne v1, v5, :cond_4

    .line 77
    .line 78
    iget-wide v3, v2, Lcom/google/android/gms/internal/ads/J;->k:J

    .line 79
    .line 80
    iget-wide v5, v0, Lcom/google/android/gms/internal/ads/y0;->f:J

    .line 81
    .line 82
    add-long/2addr v3, v5

    .line 83
    iput-wide v3, v2, Lcom/google/android/gms/internal/ads/J;->k:J

    .line 84
    .line 85
    :cond_4
    return v1

    .line 86
    :cond_5
    move-object v3, v1

    .line 87
    check-cast v3, Lcom/google/android/gms/internal/ads/B;

    .line 88
    .line 89
    iget-wide v10, v3, Lcom/google/android/gms/internal/ads/B;->n:J

    .line 90
    .line 91
    iget-wide v14, v0, Lcom/google/android/gms/internal/ads/y0;->f:J

    .line 92
    .line 93
    cmp-long v3, v10, v14

    .line 94
    .line 95
    if-nez v3, :cond_9

    .line 96
    .line 97
    iget-object v2, v8, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 98
    .line 99
    check-cast v1, Lcom/google/android/gms/internal/ads/B;

    .line 100
    .line 101
    invoke-virtual {v1, v2, v4, v5, v5}, Lcom/google/android/gms/internal/ads/B;->D([BIIZ)Z

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-nez v2, :cond_6

    .line 106
    .line 107
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/y0;->b()V

    .line 108
    .line 109
    .line 110
    return v4

    .line 111
    :cond_6
    iput v4, v1, Lcom/google/android/gms/internal/ads/B;->p:I

    .line 112
    .line 113
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/y0;->j:Lcom/google/android/gms/internal/ads/B1;

    .line 114
    .line 115
    if-nez v2, :cond_7

    .line 116
    .line 117
    new-instance v2, Lcom/google/android/gms/internal/ads/B1;

    .line 118
    .line 119
    sget-object v3, Lcom/google/android/gms/internal/ads/W1;->h:Lcom/google/android/gms/internal/ads/q;

    .line 120
    .line 121
    const/16 v6, 0x8

    .line 122
    .line 123
    invoke-direct {v2, v3, v6}, Lcom/google/android/gms/internal/ads/B1;-><init>(Lcom/google/android/gms/internal/ads/W1;I)V

    .line 124
    .line 125
    .line 126
    iput-object v2, v0, Lcom/google/android/gms/internal/ads/y0;->j:Lcom/google/android/gms/internal/ads/B1;

    .line 127
    .line 128
    :cond_7
    new-instance v2, LA1/e;

    .line 129
    .line 130
    iget-wide v10, v0, Lcom/google/android/gms/internal/ads/y0;->f:J

    .line 131
    .line 132
    invoke-direct {v2, v1, v10, v11}, LA1/e;-><init>(Lcom/google/android/gms/internal/ads/B;J)V

    .line 133
    .line 134
    .line 135
    iput-object v2, v0, Lcom/google/android/gms/internal/ads/y0;->i:LA1/e;

    .line 136
    .line 137
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/y0;->j:Lcom/google/android/gms/internal/ads/B1;

    .line 138
    .line 139
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/B1;->k(Lcom/google/android/gms/internal/ads/G;)Z

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    if-eqz v1, :cond_8

    .line 144
    .line 145
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/y0;->j:Lcom/google/android/gms/internal/ads/B1;

    .line 146
    .line 147
    new-instance v2, LA1/e;

    .line 148
    .line 149
    iget-wide v10, v0, Lcom/google/android/gms/internal/ads/y0;->f:J

    .line 150
    .line 151
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/y0;->b:Lcom/google/android/gms/internal/ads/H;

    .line 152
    .line 153
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 154
    .line 155
    .line 156
    const/4 v6, 0x3

    .line 157
    invoke-direct {v2, v10, v11, v3, v6}, LA1/e;-><init>(JLjava/lang/Object;I)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/B1;->i(Lcom/google/android/gms/internal/ads/H;)V

    .line 161
    .line 162
    .line 163
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/y0;->g:Lcom/google/android/gms/internal/ads/V0;

    .line 164
    .line 165
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 166
    .line 167
    .line 168
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/y0;->b:Lcom/google/android/gms/internal/ads/H;

    .line 169
    .line 170
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 171
    .line 172
    .line 173
    const/16 v3, 0x400

    .line 174
    .line 175
    invoke-interface {v2, v3, v7}, Lcom/google/android/gms/internal/ads/H;->r(II)Lcom/google/android/gms/internal/ads/b0;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    new-instance v3, Lcom/google/android/gms/internal/ads/S;

    .line 180
    .line 181
    invoke-direct {v3}, Lcom/google/android/gms/internal/ads/S;-><init>()V

    .line 182
    .line 183
    .line 184
    const-string v6, "image/jpeg"

    .line 185
    .line 186
    invoke-static {v6}, Lcom/google/android/gms/internal/ads/ha;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v6

    .line 190
    iput-object v6, v3, Lcom/google/android/gms/internal/ads/S;->k:Ljava/lang/String;

    .line 191
    .line 192
    new-instance v6, Lcom/google/android/gms/internal/ads/y9;

    .line 193
    .line 194
    new-array v5, v5, [Lcom/google/android/gms/internal/ads/o9;

    .line 195
    .line 196
    aput-object v1, v5, v4

    .line 197
    .line 198
    invoke-direct {v6, v12, v13, v5}, Lcom/google/android/gms/internal/ads/y9;-><init>(J[Lcom/google/android/gms/internal/ads/o9;)V

    .line 199
    .line 200
    .line 201
    iput-object v6, v3, Lcom/google/android/gms/internal/ads/S;->j:Lcom/google/android/gms/internal/ads/y9;

    .line 202
    .line 203
    new-instance v1, Lcom/google/android/gms/internal/ads/A0;

    .line 204
    .line 205
    invoke-direct {v1, v3}, Lcom/google/android/gms/internal/ads/A0;-><init>(Lcom/google/android/gms/internal/ads/S;)V

    .line 206
    .line 207
    .line 208
    invoke-interface {v2, v1}, Lcom/google/android/gms/internal/ads/b0;->c(Lcom/google/android/gms/internal/ads/A0;)V

    .line 209
    .line 210
    .line 211
    iput v9, v0, Lcom/google/android/gms/internal/ads/y0;->c:I

    .line 212
    .line 213
    return v4

    .line 214
    :cond_8
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/y0;->b()V

    .line 215
    .line 216
    .line 217
    return v4

    .line 218
    :cond_9
    iput-wide v14, v2, Lcom/google/android/gms/internal/ads/J;->k:J

    .line 219
    .line 220
    return v5

    .line 221
    :cond_a
    iget v2, v0, Lcom/google/android/gms/internal/ads/y0;->d:I

    .line 222
    .line 223
    const v6, 0xffe1

    .line 224
    .line 225
    .line 226
    if-ne v2, v6, :cond_23

    .line 227
    .line 228
    new-instance v2, Lcom/google/android/gms/internal/ads/fo;

    .line 229
    .line 230
    iget v6, v0, Lcom/google/android/gms/internal/ads/y0;->e:I

    .line 231
    .line 232
    invoke-direct {v2, v6}, Lcom/google/android/gms/internal/ads/fo;-><init>(I)V

    .line 233
    .line 234
    .line 235
    iget-object v6, v2, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 236
    .line 237
    iget v8, v0, Lcom/google/android/gms/internal/ads/y0;->e:I

    .line 238
    .line 239
    move-object v14, v1

    .line 240
    check-cast v14, Lcom/google/android/gms/internal/ads/B;

    .line 241
    .line 242
    invoke-virtual {v14, v6, v4, v8, v4}, Lcom/google/android/gms/internal/ads/B;->C([BIIZ)Z

    .line 243
    .line 244
    .line 245
    iget-object v6, v0, Lcom/google/android/gms/internal/ads/y0;->g:Lcom/google/android/gms/internal/ads/V0;

    .line 246
    .line 247
    if-nez v6, :cond_24

    .line 248
    .line 249
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/fo;->F()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v6

    .line 253
    const-string v8, "http://ns.adobe.com/xap/1.0/"

    .line 254
    .line 255
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    move-result v6

    .line 259
    if-eqz v6, :cond_24

    .line 260
    .line 261
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/fo;->F()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v2

    .line 265
    if-eqz v2, :cond_24

    .line 266
    .line 267
    check-cast v1, Lcom/google/android/gms/internal/ads/B;

    .line 268
    .line 269
    iget-wide v14, v1, Lcom/google/android/gms/internal/ads/B;->m:J

    .line 270
    .line 271
    const/4 v1, 0x0

    .line 272
    cmp-long v6, v14, v9

    .line 273
    .line 274
    if-nez v6, :cond_b

    .line 275
    .line 276
    goto/16 :goto_f

    .line 277
    .line 278
    :cond_b
    const-string v6, "x:xmpmeta"

    .line 279
    .line 280
    :try_start_0
    invoke-static {}, Lorg/xmlpull/v1/XmlPullParserFactory;->newInstance()Lorg/xmlpull/v1/XmlPullParserFactory;

    .line 281
    .line 282
    .line 283
    move-result-object v8

    .line 284
    invoke-virtual {v8}, Lorg/xmlpull/v1/XmlPullParserFactory;->newPullParser()Lorg/xmlpull/v1/XmlPullParser;

    .line 285
    .line 286
    .line 287
    move-result-object v8
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lcom/google/android/gms/internal/ads/ua; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_1

    .line 288
    const/16 v16, -0x1

    .line 289
    .line 290
    :try_start_1
    new-instance v3, Ljava/io/StringReader;

    .line 291
    .line 292
    invoke-direct {v3, v2}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    invoke-interface {v8, v3}, Lorg/xmlpull/v1/XmlPullParser;->setInput(Ljava/io/Reader;)V

    .line 296
    .line 297
    .line 298
    invoke-interface {v8}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 299
    .line 300
    .line 301
    invoke-static {v8, v6}, Lcom/google/android/gms/internal/ads/L;->R(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 302
    .line 303
    .line 304
    move-result v2

    .line 305
    if-eqz v2, :cond_19

    .line 306
    .line 307
    sget-object v2, Lcom/google/android/gms/internal/ads/ru;->l:Lcom/google/android/gms/internal/ads/pu;

    .line 308
    .line 309
    sget-object v2, Lcom/google/android/gms/internal/ads/Iu;->o:Lcom/google/android/gms/internal/ads/Iu;

    .line 310
    .line 311
    move-wide/from16 v17, v12

    .line 312
    .line 313
    :goto_0
    invoke-interface {v8}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 314
    .line 315
    .line 316
    const-string v3, "rdf:Description"

    .line 317
    .line 318
    invoke-static {v8, v3}, Lcom/google/android/gms/internal/ads/L;->R(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 319
    .line 320
    .line 321
    move-result v3

    .line 322
    if-nez v3, :cond_e

    .line 323
    .line 324
    const-string v3, "Container:Directory"

    .line 325
    .line 326
    invoke-static {v8, v3}, Lcom/google/android/gms/internal/ads/L;->R(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 327
    .line 328
    .line 329
    move-result v3

    .line 330
    if-eqz v3, :cond_d

    .line 331
    .line 332
    const-string v2, "Container"

    .line 333
    .line 334
    const-string v3, "Item"

    .line 335
    .line 336
    invoke-static {v8, v2, v3}, Lcom/google/android/gms/internal/ads/GA;->a(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/gms/internal/ads/Iu;

    .line 337
    .line 338
    .line 339
    move-result-object v2

    .line 340
    :cond_c
    :goto_1
    move-wide/from16 v30, v17

    .line 341
    .line 342
    move-wide/from16 v17, v9

    .line 343
    .line 344
    :goto_2
    move-wide/from16 v9, v30

    .line 345
    .line 346
    goto/16 :goto_8

    .line 347
    .line 348
    :catch_0
    move-wide/from16 v17, v9

    .line 349
    .line 350
    goto/16 :goto_a

    .line 351
    .line 352
    :cond_d
    const-string v3, "GContainer:Directory"

    .line 353
    .line 354
    invoke-static {v8, v3}, Lcom/google/android/gms/internal/ads/L;->R(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 355
    .line 356
    .line 357
    move-result v3

    .line 358
    if-eqz v3, :cond_c

    .line 359
    .line 360
    const-string v2, "GContainer"

    .line 361
    .line 362
    const-string v3, "GContainerItem"

    .line 363
    .line 364
    invoke-static {v8, v2, v3}, Lcom/google/android/gms/internal/ads/GA;->a(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/gms/internal/ads/Iu;

    .line 365
    .line 366
    .line 367
    move-result-object v2

    .line 368
    goto :goto_1

    .line 369
    :cond_e
    sget-object v2, Lcom/google/android/gms/internal/ads/GA;->p:[Ljava/lang/String;
    :try_end_1
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Lcom/google/android/gms/internal/ads/ua; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    .line 370
    .line 371
    const/4 v3, 0x0

    .line 372
    :goto_3
    if-ge v3, v7, :cond_18

    .line 373
    .line 374
    move-wide/from16 v17, v9

    .line 375
    .line 376
    :try_start_2
    aget-object v9, v2, v3

    .line 377
    .line 378
    invoke-static {v8, v9}, Lcom/google/android/gms/internal/ads/L;->l(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v9

    .line 382
    if-eqz v9, :cond_17

    .line 383
    .line 384
    invoke-static {v9}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 385
    .line 386
    .line 387
    move-result v2

    .line 388
    if-ne v2, v5, :cond_14

    .line 389
    .line 390
    sget-object v2, Lcom/google/android/gms/internal/ads/GA;->q:[Ljava/lang/String;

    .line 391
    .line 392
    const/4 v3, 0x0

    .line 393
    :goto_4
    if-ge v3, v7, :cond_f

    .line 394
    .line 395
    aget-object v9, v2, v3

    .line 396
    .line 397
    invoke-static {v8, v9}, Lcom/google/android/gms/internal/ads/L;->l(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v9

    .line 401
    if-eqz v9, :cond_10

    .line 402
    .line 403
    invoke-static {v9}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 404
    .line 405
    .line 406
    move-result-wide v2

    .line 407
    cmp-long v9, v2, v17

    .line 408
    .line 409
    if-nez v9, :cond_11

    .line 410
    .line 411
    :cond_f
    move-wide v2, v12

    .line 412
    goto :goto_5

    .line 413
    :cond_10
    add-int/2addr v3, v5

    .line 414
    goto :goto_4

    .line 415
    :cond_11
    :goto_5
    sget-object v9, Lcom/google/android/gms/internal/ads/GA;->r:[Ljava/lang/String;

    .line 416
    .line 417
    const/4 v10, 0x0

    .line 418
    :goto_6
    if-ge v10, v11, :cond_13

    .line 419
    .line 420
    aget-object v12, v9, v10

    .line 421
    .line 422
    invoke-static {v8, v12}, Lcom/google/android/gms/internal/ads/L;->l(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String;

    .line 423
    .line 424
    .line 425
    move-result-object v12

    .line 426
    if-eqz v12, :cond_12

    .line 427
    .line 428
    invoke-static {v12}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 429
    .line 430
    .line 431
    move-result-wide v22

    .line 432
    new-instance v24, Lcom/google/android/gms/internal/ads/z0;

    .line 433
    .line 434
    const-string v29, "image/jpeg"

    .line 435
    .line 436
    const-wide/16 v25, 0x0

    .line 437
    .line 438
    const-wide/16 v27, 0x0

    .line 439
    .line 440
    invoke-direct/range {v24 .. v29}, Lcom/google/android/gms/internal/ads/z0;-><init>(JJLjava/lang/String;)V

    .line 441
    .line 442
    .line 443
    move-object/from16 v9, v24

    .line 444
    .line 445
    new-instance v21, Lcom/google/android/gms/internal/ads/z0;

    .line 446
    .line 447
    const-string v26, "video/mp4"

    .line 448
    .line 449
    const-wide/16 v24, 0x0

    .line 450
    .line 451
    invoke-direct/range {v21 .. v26}, Lcom/google/android/gms/internal/ads/z0;-><init>(JJLjava/lang/String;)V

    .line 452
    .line 453
    .line 454
    move-object/from16 v10, v21

    .line 455
    .line 456
    invoke-static {v9, v10}, Lcom/google/android/gms/internal/ads/ru;->p(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Iu;

    .line 457
    .line 458
    .line 459
    move-result-object v9

    .line 460
    goto :goto_7

    .line 461
    :cond_12
    add-int/2addr v10, v5

    .line 462
    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    goto :goto_6

    .line 468
    :cond_13
    sget-object v9, Lcom/google/android/gms/internal/ads/Iu;->o:Lcom/google/android/gms/internal/ads/Iu;

    .line 469
    .line 470
    :goto_7
    move-wide/from16 v30, v2

    .line 471
    .line 472
    move-object v2, v9

    .line 473
    goto/16 :goto_2

    .line 474
    .line 475
    :goto_8
    invoke-static {v8, v6}, Lcom/google/android/gms/internal/ads/L;->L(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 476
    .line 477
    .line 478
    move-result v3

    .line 479
    if-eqz v3, :cond_16

    .line 480
    .line 481
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 482
    .line 483
    .line 484
    move-result v3

    .line 485
    if-eqz v3, :cond_15

    .line 486
    .line 487
    :cond_14
    :goto_9
    move-object v3, v1

    .line 488
    goto :goto_b

    .line 489
    :cond_15
    new-instance v3, LA1/e;

    .line 490
    .line 491
    invoke-direct {v3, v9, v10, v2, v5}, LA1/e;-><init>(JLjava/lang/Object;I)V

    .line 492
    .line 493
    .line 494
    goto :goto_b

    .line 495
    :cond_16
    move-wide/from16 v12, v17

    .line 496
    .line 497
    move-wide/from16 v17, v9

    .line 498
    .line 499
    move-wide v9, v12

    .line 500
    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    goto/16 :goto_0

    .line 506
    .line 507
    :cond_17
    add-int/2addr v3, v5

    .line 508
    move-wide/from16 v9, v17

    .line 509
    .line 510
    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    goto/16 :goto_3

    .line 516
    .line 517
    :cond_18
    move-wide/from16 v17, v9

    .line 518
    .line 519
    goto :goto_9

    .line 520
    :cond_19
    move-wide/from16 v17, v9

    .line 521
    .line 522
    const-string v2, "Couldn\'t find xmp metadata"

    .line 523
    .line 524
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/ads/ua;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lcom/google/android/gms/internal/ads/ua;

    .line 525
    .line 526
    .line 527
    move-result-object v2

    .line 528
    throw v2
    :try_end_2
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Lcom/google/android/gms/internal/ads/ua; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_2

    .line 529
    :catch_1
    move-wide/from16 v17, v9

    .line 530
    .line 531
    const/16 v16, -0x1

    .line 532
    .line 533
    :catch_2
    :goto_a
    const-string v2, "Ignoring unexpected XMP metadata"

    .line 534
    .line 535
    invoke-static {v2}, Lcom/google/android/gms/internal/ads/jb;->x(Ljava/lang/String;)V

    .line 536
    .line 537
    .line 538
    goto :goto_9

    .line 539
    :goto_b
    if-nez v3, :cond_1a

    .line 540
    .line 541
    goto/16 :goto_f

    .line 542
    .line 543
    :cond_1a
    iget-object v2, v3, LA1/e;->m:Ljava/lang/Object;

    .line 544
    .line 545
    check-cast v2, Lcom/google/android/gms/internal/ads/Iu;

    .line 546
    .line 547
    iget v5, v2, Lcom/google/android/gms/internal/ads/Iu;->n:I

    .line 548
    .line 549
    if-ge v5, v11, :cond_1b

    .line 550
    .line 551
    goto/16 :goto_f

    .line 552
    .line 553
    :cond_1b
    add-int/lit8 v5, v5, -0x1

    .line 554
    .line 555
    move-wide/from16 v20, v17

    .line 556
    .line 557
    move-wide/from16 v22, v20

    .line 558
    .line 559
    move-wide/from16 v26, v22

    .line 560
    .line 561
    move-wide/from16 v28, v26

    .line 562
    .line 563
    const/4 v6, 0x0

    .line 564
    :goto_c
    if-ltz v5, :cond_20

    .line 565
    .line 566
    invoke-virtual {v2, v5}, Lcom/google/android/gms/internal/ads/Iu;->get(I)Ljava/lang/Object;

    .line 567
    .line 568
    .line 569
    move-result-object v7

    .line 570
    check-cast v7, Lcom/google/android/gms/internal/ads/z0;

    .line 571
    .line 572
    iget-object v8, v7, Lcom/google/android/gms/internal/ads/z0;->a:Ljava/lang/String;

    .line 573
    .line 574
    const-string v9, "video/mp4"

    .line 575
    .line 576
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 577
    .line 578
    .line 579
    move-result v8

    .line 580
    or-int/2addr v6, v8

    .line 581
    if-nez v5, :cond_1c

    .line 582
    .line 583
    iget-wide v7, v7, Lcom/google/android/gms/internal/ads/z0;->c:J

    .line 584
    .line 585
    sub-long/2addr v14, v7

    .line 586
    const-wide/16 v7, 0x0

    .line 587
    .line 588
    :goto_d
    move-wide/from16 v30, v14

    .line 589
    .line 590
    move-wide v14, v7

    .line 591
    move-wide/from16 v7, v30

    .line 592
    .line 593
    goto :goto_e

    .line 594
    :cond_1c
    iget-wide v7, v7, Lcom/google/android/gms/internal/ads/z0;->b:J

    .line 595
    .line 596
    sub-long v7, v14, v7

    .line 597
    .line 598
    goto :goto_d

    .line 599
    :goto_e
    if-eqz v6, :cond_1d

    .line 600
    .line 601
    cmp-long v9, v14, v7

    .line 602
    .line 603
    if-eqz v9, :cond_1d

    .line 604
    .line 605
    sub-long v28, v7, v14

    .line 606
    .line 607
    move-wide/from16 v26, v14

    .line 608
    .line 609
    const/4 v6, 0x0

    .line 610
    :cond_1d
    if-nez v5, :cond_1e

    .line 611
    .line 612
    move-wide/from16 v22, v7

    .line 613
    .line 614
    :cond_1e
    if-nez v5, :cond_1f

    .line 615
    .line 616
    move-wide/from16 v20, v14

    .line 617
    .line 618
    :cond_1f
    add-int/lit8 v5, v5, -0x1

    .line 619
    .line 620
    goto :goto_c

    .line 621
    :cond_20
    cmp-long v2, v26, v17

    .line 622
    .line 623
    if-eqz v2, :cond_22

    .line 624
    .line 625
    cmp-long v2, v28, v17

    .line 626
    .line 627
    if-eqz v2, :cond_22

    .line 628
    .line 629
    cmp-long v2, v20, v17

    .line 630
    .line 631
    if-eqz v2, :cond_22

    .line 632
    .line 633
    cmp-long v2, v22, v17

    .line 634
    .line 635
    if-nez v2, :cond_21

    .line 636
    .line 637
    goto :goto_f

    .line 638
    :cond_21
    new-instance v19, Lcom/google/android/gms/internal/ads/V0;

    .line 639
    .line 640
    iget-wide v1, v3, LA1/e;->l:J

    .line 641
    .line 642
    move-wide/from16 v24, v1

    .line 643
    .line 644
    invoke-direct/range {v19 .. v29}, Lcom/google/android/gms/internal/ads/V0;-><init>(JJJJJ)V

    .line 645
    .line 646
    .line 647
    move-object/from16 v1, v19

    .line 648
    .line 649
    :cond_22
    :goto_f
    iput-object v1, v0, Lcom/google/android/gms/internal/ads/y0;->g:Lcom/google/android/gms/internal/ads/V0;

    .line 650
    .line 651
    if-eqz v1, :cond_24

    .line 652
    .line 653
    iget-wide v1, v1, Lcom/google/android/gms/internal/ads/V0;->n:J

    .line 654
    .line 655
    iput-wide v1, v0, Lcom/google/android/gms/internal/ads/y0;->f:J

    .line 656
    .line 657
    goto :goto_10

    .line 658
    :cond_23
    iget v2, v0, Lcom/google/android/gms/internal/ads/y0;->e:I

    .line 659
    .line 660
    check-cast v1, Lcom/google/android/gms/internal/ads/B;

    .line 661
    .line 662
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/B;->h(I)V

    .line 663
    .line 664
    .line 665
    :cond_24
    :goto_10
    iput v4, v0, Lcom/google/android/gms/internal/ads/y0;->c:I

    .line 666
    .line 667
    return v4

    .line 668
    :cond_25
    invoke-virtual {v8, v11}, Lcom/google/android/gms/internal/ads/fo;->f(I)V

    .line 669
    .line 670
    .line 671
    iget-object v2, v8, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 672
    .line 673
    check-cast v1, Lcom/google/android/gms/internal/ads/B;

    .line 674
    .line 675
    invoke-virtual {v1, v2, v4, v11, v4}, Lcom/google/android/gms/internal/ads/B;->C([BIIZ)Z

    .line 676
    .line 677
    .line 678
    invoke-virtual {v8}, Lcom/google/android/gms/internal/ads/fo;->y()I

    .line 679
    .line 680
    .line 681
    move-result v1

    .line 682
    add-int/lit8 v1, v1, -0x2

    .line 683
    .line 684
    iput v1, v0, Lcom/google/android/gms/internal/ads/y0;->e:I

    .line 685
    .line 686
    iput v11, v0, Lcom/google/android/gms/internal/ads/y0;->c:I

    .line 687
    .line 688
    return v4

    .line 689
    :cond_26
    move-wide/from16 v17, v9

    .line 690
    .line 691
    invoke-virtual {v8, v11}, Lcom/google/android/gms/internal/ads/fo;->f(I)V

    .line 692
    .line 693
    .line 694
    iget-object v2, v8, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 695
    .line 696
    check-cast v1, Lcom/google/android/gms/internal/ads/B;

    .line 697
    .line 698
    invoke-virtual {v1, v2, v4, v11, v4}, Lcom/google/android/gms/internal/ads/B;->C([BIIZ)Z

    .line 699
    .line 700
    .line 701
    invoke-virtual {v8}, Lcom/google/android/gms/internal/ads/fo;->y()I

    .line 702
    .line 703
    .line 704
    move-result v1

    .line 705
    iput v1, v0, Lcom/google/android/gms/internal/ads/y0;->d:I

    .line 706
    .line 707
    const v2, 0xffda

    .line 708
    .line 709
    .line 710
    if-ne v1, v2, :cond_28

    .line 711
    .line 712
    iget-wide v1, v0, Lcom/google/android/gms/internal/ads/y0;->f:J

    .line 713
    .line 714
    cmp-long v3, v1, v17

    .line 715
    .line 716
    if-eqz v3, :cond_27

    .line 717
    .line 718
    iput v7, v0, Lcom/google/android/gms/internal/ads/y0;->c:I

    .line 719
    .line 720
    return v4

    .line 721
    :cond_27
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/y0;->b()V

    .line 722
    .line 723
    .line 724
    return v4

    .line 725
    :cond_28
    const v2, 0xffd0

    .line 726
    .line 727
    .line 728
    if-lt v1, v2, :cond_29

    .line 729
    .line 730
    const v2, 0xffd9

    .line 731
    .line 732
    .line 733
    if-le v1, v2, :cond_2a

    .line 734
    .line 735
    :cond_29
    const v2, 0xff01

    .line 736
    .line 737
    .line 738
    if-eq v1, v2, :cond_2a

    .line 739
    .line 740
    iput v5, v0, Lcom/google/android/gms/internal/ads/y0;->c:I

    .line 741
    .line 742
    :cond_2a
    return v4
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
.end method

.method public final i(Lcom/google/android/gms/internal/ads/H;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/y0;->b:Lcom/google/android/gms/internal/ads/H;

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
    .locals 8

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Lcom/google/android/gms/internal/ads/B;

    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/ads/y0;->a(Lcom/google/android/gms/internal/ads/B;)I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    const v2, 0xffd8

    .line 9
    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    if-eq v1, v2, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/ads/y0;->a(Lcom/google/android/gms/internal/ads/B;)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    iput v1, p0, Lcom/google/android/gms/internal/ads/y0;->d:I

    .line 20
    .line 21
    const v2, 0xffe0

    .line 22
    .line 23
    .line 24
    const/4 v4, 0x2

    .line 25
    iget-object v5, p0, Lcom/google/android/gms/internal/ads/y0;->a:Lcom/google/android/gms/internal/ads/fo;

    .line 26
    .line 27
    if-ne v1, v2, :cond_1

    .line 28
    .line 29
    invoke-virtual {v5, v4}, Lcom/google/android/gms/internal/ads/fo;->f(I)V

    .line 30
    .line 31
    .line 32
    iget-object v1, v5, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 33
    .line 34
    move-object v2, p1

    .line 35
    check-cast v2, Lcom/google/android/gms/internal/ads/B;

    .line 36
    .line 37
    invoke-virtual {v2, v1, v3, v4, v3}, Lcom/google/android/gms/internal/ads/B;->D([BIIZ)Z

    .line 38
    .line 39
    .line 40
    invoke-virtual {v5}, Lcom/google/android/gms/internal/ads/fo;->y()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    add-int/lit8 v1, v1, -0x2

    .line 45
    .line 46
    invoke-virtual {v2, v1, v3}, Lcom/google/android/gms/internal/ads/B;->g(IZ)Z

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/ads/y0;->a(Lcom/google/android/gms/internal/ads/B;)I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    iput v1, p0, Lcom/google/android/gms/internal/ads/y0;->d:I

    .line 54
    .line 55
    :cond_1
    const v0, 0xffe1

    .line 56
    .line 57
    .line 58
    if-ne v1, v0, :cond_2

    .line 59
    .line 60
    check-cast p1, Lcom/google/android/gms/internal/ads/B;

    .line 61
    .line 62
    invoke-virtual {p1, v4, v3}, Lcom/google/android/gms/internal/ads/B;->g(IZ)Z

    .line 63
    .line 64
    .line 65
    const/4 v0, 0x6

    .line 66
    invoke-virtual {v5, v0}, Lcom/google/android/gms/internal/ads/fo;->f(I)V

    .line 67
    .line 68
    .line 69
    iget-object v1, v5, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 70
    .line 71
    invoke-virtual {p1, v1, v3, v0, v3}, Lcom/google/android/gms/internal/ads/B;->D([BIIZ)Z

    .line 72
    .line 73
    .line 74
    invoke-virtual {v5}, Lcom/google/android/gms/internal/ads/fo;->C()J

    .line 75
    .line 76
    .line 77
    move-result-wide v0

    .line 78
    const-wide/32 v6, 0x45786966    # 5.758429993E-315

    .line 79
    .line 80
    .line 81
    cmp-long p1, v0, v6

    .line 82
    .line 83
    if-nez p1, :cond_2

    .line 84
    .line 85
    invoke-virtual {v5}, Lcom/google/android/gms/internal/ads/fo;->y()I

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-nez p1, :cond_2

    .line 90
    .line 91
    const/4 p1, 0x1

    .line 92
    return p1

    .line 93
    :cond_2
    :goto_0
    return v3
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
