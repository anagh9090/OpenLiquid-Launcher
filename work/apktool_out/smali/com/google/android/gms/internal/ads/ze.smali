.class public final Lcom/google/android/gms/internal/ads/ze;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/at;


# instance fields
.field public final k:Lcom/google/android/gms/internal/ads/gs;

.field public final l:J

.field public final m:Lcom/google/android/gms/internal/ads/at;

.field public n:J

.field public o:Landroid/net/Uri;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/ads/gs;ILcom/google/android/gms/internal/ads/at;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ze;->k:Lcom/google/android/gms/internal/ads/gs;

    .line 5
    .line 6
    int-to-long p1, p2

    .line 7
    iput-wide p1, p0, Lcom/google/android/gms/internal/ads/ze;->l:J

    .line 8
    .line 9
    iput-object p3, p0, Lcom/google/android/gms/internal/ads/ze;->m:Lcom/google/android/gms/internal/ads/at;

    .line 10
    .line 11
    return-void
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
.method public final a()Ljava/util/Map;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/ads/Nu;->q:Lcom/google/android/gms/internal/ads/Nu;

    return-object v0
.end method

.method public final b(Lcom/google/android/gms/internal/ads/Vz;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final d(Lcom/google/android/gms/internal/ads/xu;)J
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/xu;->a:Landroid/net/Uri;

    .line 6
    .line 7
    iput-object v2, v0, Lcom/google/android/gms/internal/ads/ze;->o:Landroid/net/Uri;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    const-wide/16 v3, -0x1

    .line 11
    .line 12
    iget-wide v5, v1, Lcom/google/android/gms/internal/ads/xu;->d:J

    .line 13
    .line 14
    iget-wide v9, v1, Lcom/google/android/gms/internal/ads/xu;->c:J

    .line 15
    .line 16
    iget-wide v13, v0, Lcom/google/android/gms/internal/ads/ze;->l:J

    .line 17
    .line 18
    cmp-long v7, v9, v13

    .line 19
    .line 20
    if-ltz v7, :cond_0

    .line 21
    .line 22
    move-object v7, v2

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    sub-long v7, v13, v9

    .line 25
    .line 26
    cmp-long v11, v5, v3

    .line 27
    .line 28
    if-eqz v11, :cond_1

    .line 29
    .line 30
    invoke-static {v5, v6, v7, v8}, Ljava/lang/Math;->min(JJ)J

    .line 31
    .line 32
    .line 33
    move-result-wide v7

    .line 34
    :cond_1
    move-wide v11, v7

    .line 35
    new-instance v7, Lcom/google/android/gms/internal/ads/xu;

    .line 36
    .line 37
    iget-object v8, v1, Lcom/google/android/gms/internal/ads/xu;->a:Landroid/net/Uri;

    .line 38
    .line 39
    invoke-direct/range {v7 .. v12}, Lcom/google/android/gms/internal/ads/xu;-><init>(Landroid/net/Uri;JJ)V

    .line 40
    .line 41
    .line 42
    :goto_0
    iget-wide v8, v1, Lcom/google/android/gms/internal/ads/xu;->c:J

    .line 43
    .line 44
    cmp-long v10, v5, v3

    .line 45
    .line 46
    if-eqz v10, :cond_2

    .line 47
    .line 48
    add-long v11, v8, v5

    .line 49
    .line 50
    cmp-long v15, v11, v13

    .line 51
    .line 52
    if-gtz v15, :cond_2

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    invoke-static {v13, v14, v8, v9}, Ljava/lang/Math;->max(JJ)J

    .line 56
    .line 57
    .line 58
    move-result-wide v18

    .line 59
    if-eqz v10, :cond_3

    .line 60
    .line 61
    add-long v10, v8, v5

    .line 62
    .line 63
    sub-long/2addr v10, v13

    .line 64
    invoke-static {v5, v6, v10, v11}, Ljava/lang/Math;->min(JJ)J

    .line 65
    .line 66
    .line 67
    move-result-wide v5

    .line 68
    move-wide/from16 v20, v5

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_3
    move-wide/from16 v20, v3

    .line 72
    .line 73
    :goto_1
    new-instance v16, Lcom/google/android/gms/internal/ads/xu;

    .line 74
    .line 75
    iget-object v1, v1, Lcom/google/android/gms/internal/ads/xu;->a:Landroid/net/Uri;

    .line 76
    .line 77
    move-object/from16 v17, v1

    .line 78
    .line 79
    invoke-direct/range {v16 .. v21}, Lcom/google/android/gms/internal/ads/xu;-><init>(Landroid/net/Uri;JJ)V

    .line 80
    .line 81
    .line 82
    move-object/from16 v2, v16

    .line 83
    .line 84
    :goto_2
    const-wide/16 v5, 0x0

    .line 85
    .line 86
    if-eqz v7, :cond_4

    .line 87
    .line 88
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/ze;->k:Lcom/google/android/gms/internal/ads/gs;

    .line 89
    .line 90
    invoke-virtual {v1, v7}, Lcom/google/android/gms/internal/ads/gs;->d(Lcom/google/android/gms/internal/ads/xu;)J

    .line 91
    .line 92
    .line 93
    move-result-wide v10

    .line 94
    goto :goto_3

    .line 95
    :cond_4
    move-wide v10, v5

    .line 96
    :goto_3
    if-eqz v2, :cond_5

    .line 97
    .line 98
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/ze;->m:Lcom/google/android/gms/internal/ads/at;

    .line 99
    .line 100
    invoke-interface {v1, v2}, Lcom/google/android/gms/internal/ads/at;->d(Lcom/google/android/gms/internal/ads/xu;)J

    .line 101
    .line 102
    .line 103
    move-result-wide v5

    .line 104
    :cond_5
    iput-wide v8, v0, Lcom/google/android/gms/internal/ads/ze;->n:J

    .line 105
    .line 106
    cmp-long v1, v10, v3

    .line 107
    .line 108
    if-eqz v1, :cond_7

    .line 109
    .line 110
    cmp-long v1, v5, v3

    .line 111
    .line 112
    if-nez v1, :cond_6

    .line 113
    .line 114
    goto :goto_4

    .line 115
    :cond_6
    add-long/2addr v10, v5

    .line 116
    return-wide v10

    .line 117
    :cond_7
    :goto_4
    return-wide v3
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

.method public final e([BII)I
    .locals 10

    .line 1
    iget-wide v0, p0, Lcom/google/android/gms/internal/ads/ze;->n:J

    .line 2
    .line 3
    iget-wide v2, p0, Lcom/google/android/gms/internal/ads/ze;->l:J

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-gez v4, :cond_0

    .line 8
    .line 9
    int-to-long v4, p3

    .line 10
    sub-long v0, v2, v0

    .line 11
    .line 12
    invoke-static {v4, v5, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    long-to-int v1, v0

    .line 17
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ze;->k:Lcom/google/android/gms/internal/ads/gs;

    .line 18
    .line 19
    invoke-virtual {v0, p1, p2, v1}, Lcom/google/android/gms/internal/ads/gs;->e([BII)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iget-wide v4, p0, Lcom/google/android/gms/internal/ads/ze;->n:J

    .line 24
    .line 25
    int-to-long v6, v0

    .line 26
    add-long/2addr v4, v6

    .line 27
    iput-wide v4, p0, Lcom/google/android/gms/internal/ads/ze;->n:J

    .line 28
    .line 29
    move-wide v8, v4

    .line 30
    move v4, v0

    .line 31
    move-wide v0, v8

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v4, 0x0

    .line 34
    :goto_0
    cmp-long v5, v0, v2

    .line 35
    .line 36
    if-ltz v5, :cond_1

    .line 37
    .line 38
    sub-int/2addr p3, v4

    .line 39
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ze;->m:Lcom/google/android/gms/internal/ads/at;

    .line 40
    .line 41
    add-int/2addr p2, v4

    .line 42
    invoke-interface {v0, p1, p2, p3}, Lcom/google/android/gms/internal/ads/bE;->e([BII)I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    add-int/2addr v4, p1

    .line 47
    iget-wide p2, p0, Lcom/google/android/gms/internal/ads/ze;->n:J

    .line 48
    .line 49
    int-to-long v0, p1

    .line 50
    add-long/2addr p2, v0

    .line 51
    iput-wide p2, p0, Lcom/google/android/gms/internal/ads/ze;->n:J

    .line 52
    .line 53
    :cond_1
    return v4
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

.method public final f()Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ze;->o:Landroid/net/Uri;

    return-object v0
.end method

.method public final j()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ze;->k:Lcom/google/android/gms/internal/ads/gs;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/gs;->j()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ze;->m:Lcom/google/android/gms/internal/ads/at;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/at;->j()V

    .line 9
    .line 10
    .line 11
    return-void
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
