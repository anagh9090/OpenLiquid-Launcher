.class public final Lm3/v;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final c:D

.field public static final d:D

.field public static final e:D

.field public static final f:D

.field public static final g:D

.field public static final h:D

.field public static final i:D

.field public static final j:D

.field public static final k:D

.field public static final l:D


# instance fields
.field public final a:[[[D

.field public final b:LJ4/b;


# direct methods
.method static constructor <clinit>()V
    .locals 30

    .line 1
    const-wide v0, 0x3fd921fb54442d18L    # 0.39269908169872414

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 7
    .line 8
    .line 9
    move-result-wide v2

    .line 10
    sput-wide v2, Lm3/v;->c:D

    .line 11
    .line 12
    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    .line 13
    .line 14
    .line 15
    move-result-wide v4

    .line 16
    sput-wide v4, Lm3/v;->d:D

    .line 17
    .line 18
    const-wide/high16 v6, 0x3ff0000000000000L    # 1.0

    .line 19
    .line 20
    invoke-static {v0, v1}, Ljava/lang/Math;->tan(D)D

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    div-double/2addr v6, v0

    .line 25
    sput-wide v6, Lm3/v;->e:D

    .line 26
    .line 27
    mul-double v0, v2, v2

    .line 28
    .line 29
    sput-wide v0, Lm3/v;->f:D

    .line 30
    .line 31
    mul-double v8, v4, v4

    .line 32
    .line 33
    sput-wide v8, Lm3/v;->g:D

    .line 34
    .line 35
    mul-double v10, v0, v2

    .line 36
    .line 37
    mul-double v12, v8, v4

    .line 38
    .line 39
    sput-wide v12, Lm3/v;->h:D

    .line 40
    .line 41
    const-wide/high16 v14, 0x4018000000000000L    # 6.0

    .line 42
    .line 43
    mul-double v14, v14, v2

    .line 44
    .line 45
    const-wide v16, 0x3ff6a09e667f3bcdL    # 1.4142135623730951

    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    sub-double v14, v16, v14

    .line 51
    .line 52
    const-wide v18, 0x4020f876ccdf6cdaL    # 8.485281374238571

    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    mul-double v18, v18, v0

    .line 58
    .line 59
    add-double v18, v18, v14

    .line 60
    .line 61
    const-wide/high16 v14, 0x4010000000000000L    # 4.0

    .line 62
    .line 63
    mul-double v10, v10, v14

    .line 64
    .line 65
    sub-double v18, v18, v10

    .line 66
    .line 67
    const-wide/high16 v10, 0x403b000000000000L    # 27.0

    .line 68
    .line 69
    mul-double v18, v18, v10

    .line 70
    .line 71
    mul-double v18, v18, v6

    .line 72
    .line 73
    const-wide/high16 v10, 0x4000000000000000L    # 2.0

    .line 74
    .line 75
    mul-double v20, v4, v10

    .line 76
    .line 77
    sub-double v22, v16, v20

    .line 78
    .line 79
    mul-double v22, v22, v10

    .line 80
    .line 81
    mul-double v22, v22, v12

    .line 82
    .line 83
    const-wide/high16 v24, -0x3fde000000000000L    # -9.0

    .line 84
    .line 85
    add-double v22, v22, v24

    .line 86
    .line 87
    const-wide v24, 0x4006a09e667f3bcdL    # 2.8284271247461903

    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    mul-double v24, v24, v2

    .line 93
    .line 94
    const-wide/high16 v26, 0x4022000000000000L    # 9.0

    .line 95
    .line 96
    add-double v28, v8, v26

    .line 97
    .line 98
    mul-double v24, v24, v28

    .line 99
    .line 100
    add-double v24, v24, v22

    .line 101
    .line 102
    mul-double v22, v0, v10

    .line 103
    .line 104
    mul-double v8, v8, v10

    .line 105
    .line 106
    add-double v8, v8, v26

    .line 107
    .line 108
    mul-double v8, v8, v22

    .line 109
    .line 110
    sub-double v24, v24, v8

    .line 111
    .line 112
    mul-double v24, v24, v20

    .line 113
    .line 114
    add-double v24, v24, v18

    .line 115
    .line 116
    sput-wide v24, Lm3/v;->i:D

    .line 117
    .line 118
    const-wide v8, 0x3ffa827999fcef34L    # 1.6568542494923806

    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    mul-double v8, v8, v2

    .line 124
    .line 125
    const-wide v10, -0x401d413cccfe779aL    # -0.5857864376269049

    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    add-double/2addr v8, v10

    .line 131
    const-wide v18, -0x400d413cccfe779aL    # -1.1715728752538097

    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    mul-double v0, v0, v18

    .line 137
    .line 138
    add-double/2addr v0, v8

    .line 139
    const-wide v8, -0x3fabc00000000000L    # -81.0

    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    mul-double v0, v0, v8

    .line 145
    .line 146
    mul-double v0, v0, v6

    .line 147
    .line 148
    mul-double v14, v14, v4

    .line 149
    .line 150
    const-wide v8, 0x400dd2c8cd3c8d1cL    # 3.727922061357857

    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    mul-double v12, v12, v16

    .line 156
    .line 157
    add-double/2addr v12, v8

    .line 158
    mul-double v10, v10, v2

    .line 159
    .line 160
    mul-double v10, v10, v28

    .line 161
    .line 162
    add-double/2addr v10, v12

    .line 163
    mul-double v10, v10, v14

    .line 164
    .line 165
    sub-double/2addr v0, v10

    .line 166
    sput-wide v0, Lm3/v;->j:D

    .line 167
    .line 168
    const-wide v0, -0x402a09e667f3bcd0L    # -0.3431457505076194

    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    mul-double v2, v2, v0

    .line 174
    .line 175
    const-wide v8, 0x3fcf0ed99bed9b40L    # 0.24264068711928566

    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    add-double/2addr v2, v8

    .line 181
    mul-double v2, v2, v26

    .line 182
    .line 183
    mul-double v2, v2, v6

    .line 184
    .line 185
    mul-double v4, v4, v0

    .line 186
    .line 187
    add-double/2addr v4, v2

    .line 188
    mul-double v4, v4, v26

    .line 189
    .line 190
    sput-wide v4, Lm3/v;->k:D

    .line 191
    .line 192
    const-wide v0, 0x4005b5872a086cfcL    # 2.7136367114850355

    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    mul-double v6, v6, v0

    .line 198
    .line 199
    sput-wide v6, Lm3/v;->l:D

    .line 200
    .line 201
    return-void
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

.method public constructor <init>()V
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x2

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    .line 7
    const/16 v3, 0x14

    .line 8
    .line 9
    new-array v4, v3, [D

    .line 10
    .line 11
    const-wide/16 v5, 0x0

    .line 12
    .line 13
    invoke-static {v5, v6, v4}, Lm3/v;->a(D[D)V

    .line 14
    .line 15
    .line 16
    new-array v7, v3, [D

    .line 17
    .line 18
    const-wide/high16 v8, 0x3ff0000000000000L    # 1.0

    .line 19
    .line 20
    invoke-static {v5, v6, v8, v9, v7}, Lm3/v;->b(DD[D)V

    .line 21
    .line 22
    .line 23
    new-array v10, v2, [[D

    .line 24
    .line 25
    aput-object v4, v10, v1

    .line 26
    .line 27
    aput-object v7, v10, v0

    .line 28
    .line 29
    new-array v4, v3, [D

    .line 30
    .line 31
    invoke-static {v8, v9, v5, v6, v4}, Lm3/v;->b(DD[D)V

    .line 32
    .line 33
    .line 34
    new-array v3, v3, [D

    .line 35
    .line 36
    invoke-static {v8, v9, v3}, Lm3/v;->a(D[D)V

    .line 37
    .line 38
    .line 39
    new-array v5, v2, [[D

    .line 40
    .line 41
    aput-object v4, v5, v1

    .line 42
    .line 43
    aput-object v3, v5, v0

    .line 44
    .line 45
    new-array v2, v2, [[[D

    .line 46
    .line 47
    aput-object v10, v2, v1

    .line 48
    .line 49
    aput-object v5, v2, v0

    .line 50
    .line 51
    iput-object v2, p0, Lm3/v;->a:[[[D

    .line 52
    .line 53
    new-instance v0, LJ4/b;

    .line 54
    .line 55
    const/16 v1, 0x10

    .line 56
    .line 57
    invoke-direct {v0, v1}, LJ4/b;-><init>(I)V

    .line 58
    .line 59
    .line 60
    iput-object v0, p0, Lm3/v;->b:LJ4/b;

    .line 61
    .line 62
    return-void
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

.method public static a(D[D)V
    .locals 34

    .line 1
    const-wide v0, 0x3fe5555555555555L    # 0.6666666666666666

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    mul-double v0, v0, p0

    .line 7
    .line 8
    neg-double v0, v0

    .line 9
    const-wide/high16 v2, 0x4020000000000000L    # 8.0

    .line 10
    .line 11
    mul-double v2, v2, v0

    .line 12
    .line 13
    sget-wide v4, Lm3/v;->h:D

    .line 14
    .line 15
    mul-double v2, v2, v4

    .line 16
    .line 17
    sget-wide v6, Lm3/v;->d:D

    .line 18
    .line 19
    mul-double v2, v2, v6

    .line 20
    .line 21
    sget-wide v8, Lm3/v;->j:D

    .line 22
    .line 23
    add-double v14, v2, v8

    .line 24
    .line 25
    sget-wide v10, Lm3/v;->l:D

    .line 26
    .line 27
    sget-wide v12, Lm3/v;->k:D

    .line 28
    .line 29
    sget-wide v16, Lm3/v;->i:D

    .line 30
    .line 31
    invoke-static/range {v10 .. v17}, Lm3/w;->a(DDDD)D

    .line 32
    .line 33
    .line 34
    move-result-wide v2

    .line 35
    const-wide v8, -0x40195f619980c433L    # -0.7071067811865476

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    add-double/2addr v8, v6

    .line 41
    div-double/2addr v8, v2

    .line 42
    const-wide v10, 0x3fe6a09e667f3bcdL    # 0.7071067811865476

    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    add-double/2addr v8, v10

    .line 48
    sget-wide v12, Lm3/v;->c:D

    .line 49
    .line 50
    sub-double/2addr v10, v12

    .line 51
    div-double/2addr v10, v2

    .line 52
    const-wide v14, 0x3fd2bec333018866L    # 0.2928932188134524

    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    add-double/2addr v10, v14

    .line 58
    sget-wide v14, Lm3/v;->e:D

    .line 59
    .line 60
    mul-double v14, v14, v10

    .line 61
    .line 62
    sub-double v14, v8, v14

    .line 63
    .line 64
    const-wide/high16 v16, 0x3ff8000000000000L    # 1.5

    .line 65
    .line 66
    mul-double v2, v2, v16

    .line 67
    .line 68
    mul-double v16, v2, v10

    .line 69
    .line 70
    mul-double v16, v16, v10

    .line 71
    .line 72
    div-double v16, v16, v4

    .line 73
    .line 74
    sub-double v4, v14, v16

    .line 75
    .line 76
    const-wide/high16 v16, 0x3ff0000000000000L    # 1.0

    .line 77
    .line 78
    sub-double v18, v16, v10

    .line 79
    .line 80
    sub-double v20, v16, v8

    .line 81
    .line 82
    sub-double v22, v16, v14

    .line 83
    .line 84
    sub-double v24, v16, v4

    .line 85
    .line 86
    sub-double v26, v16, v0

    .line 87
    .line 88
    sget-wide v28, Lm3/v;->f:D

    .line 89
    .line 90
    sget-wide v30, Lm3/v;->g:D

    .line 91
    .line 92
    move-wide/from16 p0, v0

    .line 93
    .line 94
    sub-double v0, v28, v30

    .line 95
    .line 96
    sub-double v28, v18, v8

    .line 97
    .line 98
    sub-double v30, v20, v10

    .line 99
    .line 100
    mul-double v30, v30, v12

    .line 101
    .line 102
    mul-double v28, v28, v6

    .line 103
    .line 104
    move-wide/from16 v32, v2

    .line 105
    .line 106
    sub-double v2, v30, v28

    .line 107
    .line 108
    neg-double v2, v2

    .line 109
    move-wide/from16 v28, v2

    .line 110
    .line 111
    neg-double v2, v0

    .line 112
    mul-double v0, v0, v0

    .line 113
    .line 114
    const-wide/high16 v30, 0x4010000000000000L    # 4.0

    .line 115
    .line 116
    mul-double v30, v30, v32

    .line 117
    .line 118
    mul-double v30, v30, v28

    .line 119
    .line 120
    sub-double v0, v0, v30

    .line 121
    .line 122
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 123
    .line 124
    .line 125
    move-result-wide v0

    .line 126
    add-double/2addr v0, v2

    .line 127
    const-wide/high16 v2, 0x4000000000000000L    # 2.0

    .line 128
    .line 129
    mul-double v2, v2, v32

    .line 130
    .line 131
    div-double/2addr v0, v2

    .line 132
    mul-double v12, v12, v0

    .line 133
    .line 134
    add-double v2, v12, v8

    .line 135
    .line 136
    mul-double v0, v0, v6

    .line 137
    .line 138
    add-double v6, v0, v10

    .line 139
    .line 140
    sub-double v0, v18, v0

    .line 141
    .line 142
    sub-double v12, v20, v12

    .line 143
    .line 144
    const/16 v28, 0x0

    .line 145
    .line 146
    aput-wide p0, p2, v28

    .line 147
    .line 148
    const/16 v28, 0x1

    .line 149
    .line 150
    const-wide/16 v29, 0x0

    .line 151
    .line 152
    aput-wide v29, p2, v28

    .line 153
    .line 154
    const/16 v28, 0x2

    .line 155
    .line 156
    aput-wide v4, p2, v28

    .line 157
    .line 158
    const/4 v4, 0x3

    .line 159
    aput-wide v29, p2, v4

    .line 160
    .line 161
    const/4 v4, 0x4

    .line 162
    aput-wide v14, p2, v4

    .line 163
    .line 164
    const/4 v4, 0x5

    .line 165
    aput-wide v29, p2, v4

    .line 166
    .line 167
    const/4 v4, 0x6

    .line 168
    aput-wide v8, p2, v4

    .line 169
    .line 170
    const/4 v4, 0x7

    .line 171
    aput-wide v10, p2, v4

    .line 172
    .line 173
    const/16 v4, 0x8

    .line 174
    .line 175
    aput-wide v2, p2, v4

    .line 176
    .line 177
    const/16 v2, 0x9

    .line 178
    .line 179
    aput-wide v6, p2, v2

    .line 180
    .line 181
    const/16 v2, 0xa

    .line 182
    .line 183
    aput-wide v0, p2, v2

    .line 184
    .line 185
    const/16 v0, 0xb

    .line 186
    .line 187
    aput-wide v12, p2, v0

    .line 188
    .line 189
    const/16 v0, 0xc

    .line 190
    .line 191
    aput-wide v18, p2, v0

    .line 192
    .line 193
    const/16 v0, 0xd

    .line 194
    .line 195
    aput-wide v20, p2, v0

    .line 196
    .line 197
    const/16 v0, 0xe

    .line 198
    .line 199
    aput-wide v16, p2, v0

    .line 200
    .line 201
    const/16 v0, 0xf

    .line 202
    .line 203
    aput-wide v22, p2, v0

    .line 204
    .line 205
    const/16 v0, 0x10

    .line 206
    .line 207
    aput-wide v16, p2, v0

    .line 208
    .line 209
    const/16 v0, 0x11

    .line 210
    .line 211
    aput-wide v24, p2, v0

    .line 212
    .line 213
    const/16 v0, 0x12

    .line 214
    .line 215
    aput-wide v16, p2, v0

    .line 216
    .line 217
    const/16 v0, 0x13

    .line 218
    .line 219
    aput-wide v26, p2, v0

    .line 220
    .line 221
    return-void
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

.method public static b(DD[D)V
    .locals 50

    .line 1
    const-wide v0, 0x3fe5555555555555L    # 0.6666666666666666

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    mul-double v2, p0, v0

    .line 7
    .line 8
    mul-double v0, v0, p2

    .line 9
    .line 10
    neg-double v2, v2

    .line 11
    const-wide/high16 v4, 0x4020000000000000L    # 8.0

    .line 12
    .line 13
    mul-double v6, v2, v4

    .line 14
    .line 15
    sget-wide v8, Lm3/v;->h:D

    .line 16
    .line 17
    mul-double v6, v6, v8

    .line 18
    .line 19
    sget-wide v10, Lm3/v;->d:D

    .line 20
    .line 21
    mul-double v6, v6, v10

    .line 22
    .line 23
    sget-wide v12, Lm3/v;->j:D

    .line 24
    .line 25
    add-double v18, v6, v12

    .line 26
    .line 27
    sget-wide v14, Lm3/v;->l:D

    .line 28
    .line 29
    sget-wide v16, Lm3/v;->k:D

    .line 30
    .line 31
    sget-wide v20, Lm3/v;->i:D

    .line 32
    .line 33
    invoke-static/range {v14 .. v21}, Lm3/w;->a(DDDD)D

    .line 34
    .line 35
    .line 36
    move-result-wide v6

    .line 37
    neg-double v0, v0

    .line 38
    mul-double v18, v0, v4

    .line 39
    .line 40
    mul-double v18, v18, v8

    .line 41
    .line 42
    mul-double v18, v18, v10

    .line 43
    .line 44
    add-double v24, v18, v12

    .line 45
    .line 46
    move-wide/from16 v22, v16

    .line 47
    .line 48
    move-wide/from16 v26, v20

    .line 49
    .line 50
    move-wide/from16 v20, v14

    .line 51
    .line 52
    invoke-static/range {v20 .. v27}, Lm3/w;->a(DDDD)D

    .line 53
    .line 54
    .line 55
    move-result-wide v12

    .line 56
    const-wide v14, -0x40195f619980c433L    # -0.7071067811865476

    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    add-double/2addr v14, v10

    .line 62
    div-double v16, v14, v6

    .line 63
    .line 64
    const-wide v18, 0x3fe6a09e667f3bcdL    # 0.7071067811865476

    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    add-double v16, v16, v18

    .line 70
    .line 71
    sget-wide v20, Lm3/v;->c:D

    .line 72
    .line 73
    sub-double v22, v18, v20

    .line 74
    .line 75
    div-double v24, v22, v6

    .line 76
    .line 77
    const-wide v26, 0x3fd2bec333018866L    # 0.2928932188134524

    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    add-double v24, v24, v26

    .line 83
    .line 84
    sget-wide v28, Lm3/v;->e:D

    .line 85
    .line 86
    mul-double v30, v24, v28

    .line 87
    .line 88
    sub-double v30, v16, v30

    .line 89
    .line 90
    const-wide/high16 v32, 0x3ff8000000000000L    # 1.5

    .line 91
    .line 92
    mul-double v6, v6, v32

    .line 93
    .line 94
    mul-double v34, v6, v24

    .line 95
    .line 96
    mul-double v34, v34, v24

    .line 97
    .line 98
    div-double v34, v34, v8

    .line 99
    .line 100
    sub-double v34, v30, v34

    .line 101
    .line 102
    div-double/2addr v14, v12

    .line 103
    add-double v14, v14, v18

    .line 104
    .line 105
    div-double v22, v22, v12

    .line 106
    .line 107
    add-double v22, v22, v26

    .line 108
    .line 109
    mul-double v28, v28, v22

    .line 110
    .line 111
    sub-double v18, v14, v28

    .line 112
    .line 113
    mul-double v12, v12, v32

    .line 114
    .line 115
    mul-double v26, v12, v22

    .line 116
    .line 117
    mul-double v26, v26, v22

    .line 118
    .line 119
    div-double v26, v26, v8

    .line 120
    .line 121
    sub-double v8, v18, v26

    .line 122
    .line 123
    const-wide/high16 v26, 0x3ff0000000000000L    # 1.0

    .line 124
    .line 125
    sub-double v22, v26, v22

    .line 126
    .line 127
    sub-double v14, v26, v14

    .line 128
    .line 129
    sub-double v18, v26, v18

    .line 130
    .line 131
    sub-double v8, v26, v8

    .line 132
    .line 133
    sub-double v0, v26, v0

    .line 134
    .line 135
    sget-wide v28, Lm3/v;->f:D

    .line 136
    .line 137
    sget-wide v32, Lm3/v;->g:D

    .line 138
    .line 139
    sub-double v28, v28, v32

    .line 140
    .line 141
    sub-double v32, v22, v16

    .line 142
    .line 143
    sub-double v36, v14, v24

    .line 144
    .line 145
    mul-double v38, v20, v36

    .line 146
    .line 147
    mul-double v40, v10, v32

    .line 148
    .line 149
    move-wide/from16 p0, v4

    .line 150
    .line 151
    sub-double v4, v38, v40

    .line 152
    .line 153
    neg-double v4, v4

    .line 154
    mul-double v36, v36, v10

    .line 155
    .line 156
    mul-double v32, v32, v20

    .line 157
    .line 158
    move-wide/from16 p2, v0

    .line 159
    .line 160
    sub-double v0, v36, v32

    .line 161
    .line 162
    div-double v32, v0, v12

    .line 163
    .line 164
    const-wide/high16 v36, 0x4000000000000000L    # 2.0

    .line 165
    .line 166
    move-wide/from16 v38, v2

    .line 167
    .line 168
    mul-double v2, v32, v36

    .line 169
    .line 170
    mul-double v32, v28, v28

    .line 171
    .line 172
    mul-double v32, v32, v28

    .line 173
    .line 174
    mul-double v40, v6, v12

    .line 175
    .line 176
    mul-double v40, v40, v12

    .line 177
    .line 178
    div-double v32, v32, v40

    .line 179
    .line 180
    mul-double v6, v6, v0

    .line 181
    .line 182
    mul-double v6, v6, v0

    .line 183
    .line 184
    mul-double v4, v4, v28

    .line 185
    .line 186
    mul-double v4, v4, v28

    .line 187
    .line 188
    add-double/2addr v4, v6

    .line 189
    div-double v4, v4, v40

    .line 190
    .line 191
    neg-double v6, v2

    .line 192
    div-double v6, v6, v36

    .line 193
    .line 194
    move-wide/from16 v40, v2

    .line 195
    .line 196
    neg-double v2, v4

    .line 197
    mul-double v4, v4, v40

    .line 198
    .line 199
    div-double v4, v4, v36

    .line 200
    .line 201
    mul-double v42, v32, v32

    .line 202
    .line 203
    div-double v42, v42, p0

    .line 204
    .line 205
    sub-double v4, v4, v42

    .line 206
    .line 207
    const-wide/high16 v42, 0x4008000000000000L    # 3.0

    .line 208
    .line 209
    mul-double v44, v2, v42

    .line 210
    .line 211
    mul-double v46, v6, v6

    .line 212
    .line 213
    sub-double v44, v44, v46

    .line 214
    .line 215
    move-wide/from16 v46, v2

    .line 216
    .line 217
    div-double v2, v44, v42

    .line 218
    .line 219
    mul-double v44, v6, v36

    .line 220
    .line 221
    mul-double v44, v44, v6

    .line 222
    .line 223
    mul-double v44, v44, v6

    .line 224
    .line 225
    const-wide/high16 v48, 0x4022000000000000L    # 9.0

    .line 226
    .line 227
    mul-double v48, v48, v6

    .line 228
    .line 229
    mul-double v48, v48, v46

    .line 230
    .line 231
    sub-double v44, v44, v48

    .line 232
    .line 233
    const-wide/high16 v46, 0x403b000000000000L    # 27.0

    .line 234
    .line 235
    mul-double v4, v4, v46

    .line 236
    .line 237
    add-double v4, v4, v44

    .line 238
    .line 239
    div-double v4, v4, v46

    .line 240
    .line 241
    move-wide/from16 p0, v6

    .line 242
    .line 243
    neg-double v6, v2

    .line 244
    mul-double v44, v6, v2

    .line 245
    .line 246
    mul-double v44, v44, v2

    .line 247
    .line 248
    div-double v44, v44, v46

    .line 249
    .line 250
    invoke-static/range {v44 .. v45}, Ljava/lang/Math;->sqrt(D)D

    .line 251
    .line 252
    .line 253
    move-result-wide v2

    .line 254
    neg-double v4, v4

    .line 255
    mul-double v2, v2, v36

    .line 256
    .line 257
    div-double/2addr v4, v2

    .line 258
    invoke-static {v4, v5}, Ljava/lang/Math;->acos(D)D

    .line 259
    .line 260
    .line 261
    move-result-wide v2

    .line 262
    div-double v6, v6, v42

    .line 263
    .line 264
    invoke-static {v6, v7}, Ljava/lang/Math;->sqrt(D)D

    .line 265
    .line 266
    .line 267
    move-result-wide v4

    .line 268
    mul-double v4, v4, v36

    .line 269
    .line 270
    div-double v2, v2, v42

    .line 271
    .line 272
    invoke-static {v2, v3}, Ljava/lang/Math;->cos(D)D

    .line 273
    .line 274
    .line 275
    move-result-wide v2

    .line 276
    mul-double v2, v2, v4

    .line 277
    .line 278
    div-double v6, p0, v42

    .line 279
    .line 280
    sub-double/2addr v2, v6

    .line 281
    mul-double v4, v2, v36

    .line 282
    .line 283
    sub-double v4, v4, v40

    .line 284
    .line 285
    invoke-static {v4, v5}, Ljava/lang/Math;->sqrt(D)D

    .line 286
    .line 287
    .line 288
    move-result-wide v4

    .line 289
    mul-double v6, v4, v4

    .line 290
    .line 291
    mul-double v40, v4, v36

    .line 292
    .line 293
    div-double v32, v32, v40

    .line 294
    .line 295
    add-double v32, v32, v2

    .line 296
    .line 297
    const-wide/high16 v2, 0x4010000000000000L    # 4.0

    .line 298
    .line 299
    mul-double v32, v32, v2

    .line 300
    .line 301
    sub-double v6, v6, v32

    .line 302
    .line 303
    invoke-static {v6, v7}, Ljava/lang/Math;->sqrt(D)D

    .line 304
    .line 305
    .line 306
    move-result-wide v2

    .line 307
    sub-double/2addr v4, v2

    .line 308
    div-double v4, v4, v36

    .line 309
    .line 310
    neg-double v0, v0

    .line 311
    mul-double v12, v12, v4

    .line 312
    .line 313
    mul-double v12, v12, v4

    .line 314
    .line 315
    sub-double/2addr v0, v12

    .line 316
    div-double v0, v0, v28

    .line 317
    .line 318
    mul-double v2, v0, v20

    .line 319
    .line 320
    add-double v2, v2, v16

    .line 321
    .line 322
    mul-double v0, v0, v10

    .line 323
    .line 324
    add-double v0, v0, v24

    .line 325
    .line 326
    mul-double v10, v10, v4

    .line 327
    .line 328
    sub-double v6, v22, v10

    .line 329
    .line 330
    mul-double v4, v4, v20

    .line 331
    .line 332
    sub-double v4, v14, v4

    .line 333
    .line 334
    const/4 v10, 0x0

    .line 335
    aput-wide v38, p4, v10

    .line 336
    .line 337
    const/4 v10, 0x1

    .line 338
    const-wide/16 v11, 0x0

    .line 339
    .line 340
    aput-wide v11, p4, v10

    .line 341
    .line 342
    const/4 v10, 0x2

    .line 343
    aput-wide v34, p4, v10

    .line 344
    .line 345
    const/4 v10, 0x3

    .line 346
    aput-wide v11, p4, v10

    .line 347
    .line 348
    const/4 v10, 0x4

    .line 349
    aput-wide v30, p4, v10

    .line 350
    .line 351
    const/4 v10, 0x5

    .line 352
    aput-wide v11, p4, v10

    .line 353
    .line 354
    const/4 v10, 0x6

    .line 355
    aput-wide v16, p4, v10

    .line 356
    .line 357
    const/4 v10, 0x7

    .line 358
    aput-wide v24, p4, v10

    .line 359
    .line 360
    const/16 v10, 0x8

    .line 361
    .line 362
    aput-wide v2, p4, v10

    .line 363
    .line 364
    const/16 v2, 0x9

    .line 365
    .line 366
    aput-wide v0, p4, v2

    .line 367
    .line 368
    const/16 v0, 0xa

    .line 369
    .line 370
    aput-wide v6, p4, v0

    .line 371
    .line 372
    const/16 v0, 0xb

    .line 373
    .line 374
    aput-wide v4, p4, v0

    .line 375
    .line 376
    const/16 v0, 0xc

    .line 377
    .line 378
    aput-wide v22, p4, v0

    .line 379
    .line 380
    const/16 v0, 0xd

    .line 381
    .line 382
    aput-wide v14, p4, v0

    .line 383
    .line 384
    const/16 v0, 0xe

    .line 385
    .line 386
    aput-wide v26, p4, v0

    .line 387
    .line 388
    const/16 v0, 0xf

    .line 389
    .line 390
    aput-wide v18, p4, v0

    .line 391
    .line 392
    const/16 v0, 0x10

    .line 393
    .line 394
    aput-wide v26, p4, v0

    .line 395
    .line 396
    const/16 v0, 0x11

    .line 397
    .line 398
    aput-wide v8, p4, v0

    .line 399
    .line 400
    const/16 v0, 0x12

    .line 401
    .line 402
    aput-wide v26, p4, v0

    .line 403
    .line 404
    const/16 v0, 0x13

    .line 405
    .line 406
    aput-wide p2, p4, v0

    .line 407
    .line 408
    return-void
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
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
.end method


# virtual methods
.method public final c(DD)[D
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    const-wide/high16 v1, 0x3ff0000000000000L    # 1.0

    .line 3
    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v4, -0x1

    .line 6
    const-wide/16 v5, 0x0

    .line 7
    .line 8
    cmpl-double v7, p1, v5

    .line 9
    .line 10
    if-nez v7, :cond_0

    .line 11
    .line 12
    const/4 v7, 0x0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    cmpl-double v7, p1, v1

    .line 15
    .line 16
    if-nez v7, :cond_1

    .line 17
    .line 18
    const/4 v7, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 v7, -0x1

    .line 21
    :goto_0
    cmpl-double v8, p3, v5

    .line 22
    .line 23
    if-nez v8, :cond_2

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    goto :goto_1

    .line 27
    :cond_2
    cmpl-double v3, p3, v1

    .line 28
    .line 29
    if-nez v3, :cond_3

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_3
    const/4 v0, -0x1

    .line 33
    :goto_1
    if-eq v7, v4, :cond_4

    .line 34
    .line 35
    if-eq v0, v4, :cond_4

    .line 36
    .line 37
    iget-object p1, p0, Lm3/v;->a:[[[D

    .line 38
    .line 39
    aget-object p1, p1, v7

    .line 40
    .line 41
    aget-object p1, p1, v0

    .line 42
    .line 43
    return-object p1

    .line 44
    :cond_4
    iget-object v0, p0, Lm3/v;->b:LJ4/b;

    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, [D

    .line 51
    .line 52
    cmpl-double v1, p1, p3

    .line 53
    .line 54
    if-nez v1, :cond_5

    .line 55
    .line 56
    invoke-static {p1, p2, v0}, Lm3/v;->a(D[D)V

    .line 57
    .line 58
    .line 59
    return-object v0

    .line 60
    :cond_5
    invoke-static {p1, p2, p3, p4, v0}, Lm3/v;->b(DD[D)V

    .line 61
    .line 62
    .line 63
    return-object v0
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
