.class public final Lv/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv/m;


# instance fields
.field public a:D

.field public b:D

.field public c:D

.field public d:F

.field public e:F

.field public f:F

.field public g:F

.field public h:F

.field public i:I


# virtual methods
.method public final a()Z
    .locals 8

    .line 1
    iget v0, p0, Lv/k;->e:F

    .line 2
    .line 3
    float-to-double v0, v0

    .line 4
    iget-wide v2, p0, Lv/k;->c:D

    .line 5
    .line 6
    sub-double/2addr v0, v2

    .line 7
    iget-wide v2, p0, Lv/k;->b:D

    .line 8
    .line 9
    iget v4, p0, Lv/k;->f:F

    .line 10
    .line 11
    float-to-double v4, v4

    .line 12
    iget v6, p0, Lv/k;->g:F

    .line 13
    .line 14
    float-to-double v6, v6

    .line 15
    mul-double v4, v4, v4

    .line 16
    .line 17
    mul-double v4, v4, v6

    .line 18
    .line 19
    mul-double v6, v2, v0

    .line 20
    .line 21
    mul-double v6, v6, v0

    .line 22
    .line 23
    add-double/2addr v6, v4

    .line 24
    div-double/2addr v6, v2

    .line 25
    invoke-static {v6, v7}, Ljava/lang/Math;->sqrt(D)D

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    iget v2, p0, Lv/k;->h:F

    .line 30
    .line 31
    float-to-double v2, v2

    .line 32
    cmpg-double v4, v0, v2

    .line 33
    .line 34
    if-gtz v4, :cond_0

    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    return v0

    .line 38
    :cond_0
    const/4 v0, 0x0

    .line 39
    return v0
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

.method public final b()F
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
    .line 3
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
.end method

.method public final getInterpolation(F)F
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, Lv/k;->d:F

    .line 6
    .line 7
    sub-float v2, v1, v2

    .line 8
    .line 9
    float-to-double v2, v2

    .line 10
    const-wide/16 v4, 0x0

    .line 11
    .line 12
    cmpg-double v6, v2, v4

    .line 13
    .line 14
    if-gtz v6, :cond_0

    .line 15
    .line 16
    goto/16 :goto_1

    .line 17
    .line 18
    :cond_0
    iget-wide v4, v0, Lv/k;->b:D

    .line 19
    .line 20
    iget-wide v6, v0, Lv/k;->a:D

    .line 21
    .line 22
    iget v8, v0, Lv/k;->g:F

    .line 23
    .line 24
    float-to-double v8, v8

    .line 25
    div-double v8, v4, v8

    .line 26
    .line 27
    invoke-static {v8, v9}, Ljava/lang/Math;->sqrt(D)D

    .line 28
    .line 29
    .line 30
    move-result-wide v8

    .line 31
    mul-double v8, v8, v2

    .line 32
    .line 33
    const-wide/high16 v10, 0x4010000000000000L    # 4.0

    .line 34
    .line 35
    mul-double v8, v8, v10

    .line 36
    .line 37
    const-wide/high16 v10, 0x4022000000000000L    # 9.0

    .line 38
    .line 39
    div-double/2addr v10, v8

    .line 40
    const-wide/high16 v8, 0x3ff0000000000000L    # 1.0

    .line 41
    .line 42
    add-double/2addr v10, v8

    .line 43
    double-to-int v8, v10

    .line 44
    int-to-double v9, v8

    .line 45
    div-double/2addr v2, v9

    .line 46
    const/4 v9, 0x0

    .line 47
    :goto_0
    if-ge v9, v8, :cond_3

    .line 48
    .line 49
    iget v10, v0, Lv/k;->e:F

    .line 50
    .line 51
    float-to-double v11, v10

    .line 52
    iget-wide v13, v0, Lv/k;->c:D

    .line 53
    .line 54
    sub-double v15, v11, v13

    .line 55
    .line 56
    move-wide/from16 v17, v2

    .line 57
    .line 58
    neg-double v2, v4

    .line 59
    mul-double v2, v2, v15

    .line 60
    .line 61
    iget v15, v0, Lv/k;->f:F

    .line 62
    .line 63
    move-wide/from16 v19, v2

    .line 64
    .line 65
    float-to-double v2, v15

    .line 66
    mul-double v21, v6, v2

    .line 67
    .line 68
    sub-double v19, v19, v21

    .line 69
    .line 70
    move-wide/from16 v21, v2

    .line 71
    .line 72
    iget v2, v0, Lv/k;->g:F

    .line 73
    .line 74
    float-to-double v2, v2

    .line 75
    div-double v19, v19, v2

    .line 76
    .line 77
    mul-double v19, v19, v17

    .line 78
    .line 79
    const-wide/high16 v23, 0x4000000000000000L    # 2.0

    .line 80
    .line 81
    div-double v19, v19, v23

    .line 82
    .line 83
    add-double v19, v19, v21

    .line 84
    .line 85
    mul-double v25, v17, v19

    .line 86
    .line 87
    div-double v25, v25, v23

    .line 88
    .line 89
    add-double v25, v25, v11

    .line 90
    .line 91
    sub-double v11, v25, v13

    .line 92
    .line 93
    neg-double v11, v11

    .line 94
    mul-double v11, v11, v4

    .line 95
    .line 96
    mul-double v19, v19, v6

    .line 97
    .line 98
    sub-double v11, v11, v19

    .line 99
    .line 100
    div-double/2addr v11, v2

    .line 101
    mul-double v11, v11, v17

    .line 102
    .line 103
    div-double v2, v11, v23

    .line 104
    .line 105
    add-double v2, v2, v21

    .line 106
    .line 107
    double-to-float v11, v11

    .line 108
    add-float/2addr v15, v11

    .line 109
    iput v15, v0, Lv/k;->f:F

    .line 110
    .line 111
    mul-double v2, v2, v17

    .line 112
    .line 113
    double-to-float v2, v2

    .line 114
    add-float/2addr v10, v2

    .line 115
    iput v10, v0, Lv/k;->e:F

    .line 116
    .line 117
    iget v2, v0, Lv/k;->i:I

    .line 118
    .line 119
    if-lez v2, :cond_2

    .line 120
    .line 121
    const/4 v3, 0x0

    .line 122
    cmpg-float v3, v10, v3

    .line 123
    .line 124
    if-gez v3, :cond_1

    .line 125
    .line 126
    and-int/lit8 v3, v2, 0x1

    .line 127
    .line 128
    const/4 v11, 0x1

    .line 129
    if-ne v3, v11, :cond_1

    .line 130
    .line 131
    neg-float v3, v10

    .line 132
    iput v3, v0, Lv/k;->e:F

    .line 133
    .line 134
    neg-float v3, v15

    .line 135
    iput v3, v0, Lv/k;->f:F

    .line 136
    .line 137
    :cond_1
    iget v3, v0, Lv/k;->e:F

    .line 138
    .line 139
    const/high16 v10, 0x3f800000    # 1.0f

    .line 140
    .line 141
    cmpl-float v10, v3, v10

    .line 142
    .line 143
    if-lez v10, :cond_2

    .line 144
    .line 145
    and-int/lit8 v2, v2, 0x2

    .line 146
    .line 147
    const/4 v10, 0x2

    .line 148
    if-ne v2, v10, :cond_2

    .line 149
    .line 150
    const/high16 v2, 0x40000000    # 2.0f

    .line 151
    .line 152
    sub-float/2addr v2, v3

    .line 153
    iput v2, v0, Lv/k;->e:F

    .line 154
    .line 155
    iget v2, v0, Lv/k;->f:F

    .line 156
    .line 157
    neg-float v2, v2

    .line 158
    iput v2, v0, Lv/k;->f:F

    .line 159
    .line 160
    :cond_2
    add-int/lit8 v9, v9, 0x1

    .line 161
    .line 162
    move-wide/from16 v2, v17

    .line 163
    .line 164
    goto :goto_0

    .line 165
    :cond_3
    :goto_1
    iput v1, v0, Lv/k;->d:F

    .line 166
    .line 167
    invoke-virtual {v0}, Lv/k;->a()Z

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    if-eqz v1, :cond_4

    .line 172
    .line 173
    iget-wide v1, v0, Lv/k;->c:D

    .line 174
    .line 175
    double-to-float v1, v1

    .line 176
    iput v1, v0, Lv/k;->e:F

    .line 177
    .line 178
    :cond_4
    iget v1, v0, Lv/k;->e:F

    .line 179
    .line 180
    return v1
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
