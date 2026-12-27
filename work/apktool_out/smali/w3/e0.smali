.class public final Lw3/e0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:D

.field public static final c:D

.field public static final d:D

.field public static final e:D

.field public static final f:D

.field public static final g:D

.field public static final h:D

.field public static final i:D

.field public static final j:D

.field public static final k:D


# instance fields
.field public final a:[[[D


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
    sput-wide v2, Lw3/e0;->b:D

    .line 11
    .line 12
    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    .line 13
    .line 14
    .line 15
    move-result-wide v4

    .line 16
    sput-wide v4, Lw3/e0;->c:D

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
    sput-wide v6, Lw3/e0;->d:D

    .line 26
    .line 27
    mul-double v0, v2, v2

    .line 28
    .line 29
    sput-wide v0, Lw3/e0;->e:D

    .line 30
    .line 31
    mul-double v8, v4, v4

    .line 32
    .line 33
    sput-wide v8, Lw3/e0;->f:D

    .line 34
    .line 35
    mul-double v10, v0, v2

    .line 36
    .line 37
    mul-double v12, v8, v4

    .line 38
    .line 39
    sput-wide v12, Lw3/e0;->g:D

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
    sput-wide v24, Lw3/e0;->h:D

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
    sput-wide v0, Lw3/e0;->i:D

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
    sput-wide v4, Lw3/e0;->j:D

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
    sput-wide v6, Lw3/e0;->k:D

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
    .locals 10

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
    const-wide/16 v3, 0x0

    .line 8
    .line 9
    invoke-static {v3, v4}, Lw3/e0;->a(D)[D

    .line 10
    .line 11
    .line 12
    move-result-object v5

    .line 13
    const-wide/high16 v6, 0x3ff0000000000000L    # 1.0

    .line 14
    .line 15
    invoke-static {v3, v4, v6, v7}, Lw3/e0;->b(DD)[D

    .line 16
    .line 17
    .line 18
    move-result-object v8

    .line 19
    new-array v9, v2, [[D

    .line 20
    .line 21
    aput-object v5, v9, v1

    .line 22
    .line 23
    aput-object v8, v9, v0

    .line 24
    .line 25
    invoke-static {v6, v7, v3, v4}, Lw3/e0;->b(DD)[D

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-static {v6, v7}, Lw3/e0;->a(D)[D

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    new-array v5, v2, [[D

    .line 34
    .line 35
    aput-object v3, v5, v1

    .line 36
    .line 37
    aput-object v4, v5, v0

    .line 38
    .line 39
    new-array v2, v2, [[[D

    .line 40
    .line 41
    aput-object v9, v2, v1

    .line 42
    .line 43
    aput-object v5, v2, v0

    .line 44
    .line 45
    iput-object v2, p0, Lw3/e0;->a:[[[D

    .line 46
    .line 47
    return-void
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

.method public static a(D)[D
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
    sget-wide v4, Lw3/e0;->g:D

    .line 14
    .line 15
    mul-double v2, v2, v4

    .line 16
    .line 17
    sget-wide v6, Lw3/e0;->c:D

    .line 18
    .line 19
    mul-double v2, v2, v6

    .line 20
    .line 21
    sget-wide v8, Lw3/e0;->i:D

    .line 22
    .line 23
    add-double v14, v2, v8

    .line 24
    .line 25
    sget-wide v10, Lw3/e0;->k:D

    .line 26
    .line 27
    sget-wide v12, Lw3/e0;->j:D

    .line 28
    .line 29
    sget-wide v16, Lw3/e0;->h:D

    .line 30
    .line 31
    invoke-static/range {v10 .. v17}, Lw3/f0;->a(DDDD)D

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
    sget-wide v12, Lw3/e0;->b:D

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
    sget-wide v14, Lw3/e0;->d:D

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
    sget-wide v28, Lw3/e0;->e:D

    .line 89
    .line 90
    sget-wide v30, Lw3/e0;->f:D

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
    move-wide/from16 v28, v0

    .line 145
    .line 146
    const/16 v0, 0x14

    .line 147
    .line 148
    new-array v0, v0, [D

    .line 149
    .line 150
    const/4 v1, 0x0

    .line 151
    aput-wide p0, v0, v1

    .line 152
    .line 153
    const-wide/16 v30, 0x0

    .line 154
    .line 155
    const/4 v1, 0x1

    .line 156
    aput-wide v30, v0, v1

    .line 157
    .line 158
    const/4 v1, 0x2

    .line 159
    aput-wide v4, v0, v1

    .line 160
    .line 161
    const/4 v1, 0x3

    .line 162
    aput-wide v30, v0, v1

    .line 163
    .line 164
    const/4 v1, 0x4

    .line 165
    aput-wide v14, v0, v1

    .line 166
    .line 167
    const/4 v1, 0x5

    .line 168
    aput-wide v30, v0, v1

    .line 169
    .line 170
    const/4 v1, 0x6

    .line 171
    aput-wide v8, v0, v1

    .line 172
    .line 173
    const/4 v1, 0x7

    .line 174
    aput-wide v10, v0, v1

    .line 175
    .line 176
    const/16 v1, 0x8

    .line 177
    .line 178
    aput-wide v2, v0, v1

    .line 179
    .line 180
    const/16 v1, 0x9

    .line 181
    .line 182
    aput-wide v6, v0, v1

    .line 183
    .line 184
    const/16 v1, 0xa

    .line 185
    .line 186
    aput-wide v28, v0, v1

    .line 187
    .line 188
    const/16 v1, 0xb

    .line 189
    .line 190
    aput-wide v12, v0, v1

    .line 191
    .line 192
    const/16 v1, 0xc

    .line 193
    .line 194
    aput-wide v18, v0, v1

    .line 195
    .line 196
    const/16 v1, 0xd

    .line 197
    .line 198
    aput-wide v20, v0, v1

    .line 199
    .line 200
    const/16 v1, 0xe

    .line 201
    .line 202
    aput-wide v16, v0, v1

    .line 203
    .line 204
    const/16 v1, 0xf

    .line 205
    .line 206
    aput-wide v22, v0, v1

    .line 207
    .line 208
    const/16 v1, 0x10

    .line 209
    .line 210
    aput-wide v16, v0, v1

    .line 211
    .line 212
    const/16 v1, 0x11

    .line 213
    .line 214
    aput-wide v24, v0, v1

    .line 215
    .line 216
    const/16 v1, 0x12

    .line 217
    .line 218
    aput-wide v16, v0, v1

    .line 219
    .line 220
    const/16 v1, 0x13

    .line 221
    .line 222
    aput-wide v26, v0, v1

    .line 223
    .line 224
    return-object v0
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

.method public static b(DD)[D
    .locals 52

    .line 1
    const-wide v2, 0x3fe5555555555555L    # 0.6666666666666666

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    mul-double v4, p0, v2

    .line 7
    .line 8
    mul-double v2, v2, p2

    .line 9
    .line 10
    neg-double v4, v4

    .line 11
    const-wide/high16 v6, 0x4020000000000000L    # 8.0

    .line 12
    .line 13
    mul-double v8, v4, v6

    .line 14
    .line 15
    sget-wide v10, Lw3/e0;->g:D

    .line 16
    .line 17
    mul-double v8, v8, v10

    .line 18
    .line 19
    sget-wide v12, Lw3/e0;->c:D

    .line 20
    .line 21
    mul-double v8, v8, v12

    .line 22
    .line 23
    sget-wide v14, Lw3/e0;->i:D

    .line 24
    .line 25
    add-double v20, v8, v14

    .line 26
    .line 27
    sget-wide v16, Lw3/e0;->k:D

    .line 28
    .line 29
    sget-wide v18, Lw3/e0;->j:D

    .line 30
    .line 31
    sget-wide v28, Lw3/e0;->h:D

    .line 32
    .line 33
    move-wide/from16 v22, v28

    .line 34
    .line 35
    invoke-static/range {v16 .. v23}, Lw3/f0;->a(DDDD)D

    .line 36
    .line 37
    .line 38
    move-result-wide v8

    .line 39
    neg-double v2, v2

    .line 40
    mul-double v20, v2, v6

    .line 41
    .line 42
    mul-double v20, v20, v10

    .line 43
    .line 44
    mul-double v20, v20, v12

    .line 45
    .line 46
    add-double v26, v20, v14

    .line 47
    .line 48
    move-wide/from16 v22, v16

    .line 49
    .line 50
    move-wide/from16 v24, v18

    .line 51
    .line 52
    invoke-static/range {v22 .. v29}, Lw3/f0;->a(DDDD)D

    .line 53
    .line 54
    .line 55
    move-result-wide v14

    .line 56
    const-wide v16, -0x40195f619980c433L    # -0.7071067811865476

    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    add-double v16, v12, v16

    .line 62
    .line 63
    div-double v18, v16, v8

    .line 64
    .line 65
    const-wide v20, 0x3fe6a09e667f3bcdL    # 0.7071067811865476

    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    add-double v18, v18, v20

    .line 71
    .line 72
    sget-wide v22, Lw3/e0;->b:D

    .line 73
    .line 74
    sub-double v24, v20, v22

    .line 75
    .line 76
    div-double v26, v24, v8

    .line 77
    .line 78
    const-wide v28, 0x3fd2bec333018866L    # 0.2928932188134524

    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    add-double v26, v26, v28

    .line 84
    .line 85
    sget-wide v30, Lw3/e0;->d:D

    .line 86
    .line 87
    mul-double v32, v26, v30

    .line 88
    .line 89
    sub-double v32, v18, v32

    .line 90
    .line 91
    const-wide/high16 v34, 0x3ff8000000000000L    # 1.5

    .line 92
    .line 93
    mul-double v8, v8, v34

    .line 94
    .line 95
    mul-double v36, v8, v26

    .line 96
    .line 97
    mul-double v36, v36, v26

    .line 98
    .line 99
    div-double v36, v36, v10

    .line 100
    .line 101
    sub-double v36, v32, v36

    .line 102
    .line 103
    div-double v16, v16, v14

    .line 104
    .line 105
    add-double v16, v16, v20

    .line 106
    .line 107
    div-double v24, v24, v14

    .line 108
    .line 109
    add-double v24, v24, v28

    .line 110
    .line 111
    mul-double v30, v30, v24

    .line 112
    .line 113
    sub-double v20, v16, v30

    .line 114
    .line 115
    mul-double v14, v14, v34

    .line 116
    .line 117
    mul-double v28, v14, v24

    .line 118
    .line 119
    mul-double v28, v28, v24

    .line 120
    .line 121
    div-double v28, v28, v10

    .line 122
    .line 123
    sub-double v10, v20, v28

    .line 124
    .line 125
    const-wide/high16 v28, 0x3ff0000000000000L    # 1.0

    .line 126
    .line 127
    sub-double v24, v28, v24

    .line 128
    .line 129
    sub-double v16, v28, v16

    .line 130
    .line 131
    sub-double v20, v28, v20

    .line 132
    .line 133
    sub-double v10, v28, v10

    .line 134
    .line 135
    sub-double v2, v28, v2

    .line 136
    .line 137
    sget-wide v30, Lw3/e0;->e:D

    .line 138
    .line 139
    sget-wide v34, Lw3/e0;->f:D

    .line 140
    .line 141
    sub-double v30, v30, v34

    .line 142
    .line 143
    sub-double v34, v24, v18

    .line 144
    .line 145
    sub-double v38, v16, v26

    .line 146
    .line 147
    mul-double v40, v22, v38

    .line 148
    .line 149
    mul-double v42, v12, v34

    .line 150
    .line 151
    const-wide/16 v44, 0x0

    .line 152
    .line 153
    sub-double v0, v40, v42

    .line 154
    .line 155
    neg-double v0, v0

    .line 156
    mul-double v38, v38, v12

    .line 157
    .line 158
    mul-double v34, v34, v22

    .line 159
    .line 160
    move-wide/from16 p0, v6

    .line 161
    .line 162
    sub-double v6, v38, v34

    .line 163
    .line 164
    div-double v34, v6, v14

    .line 165
    .line 166
    const-wide/high16 v38, 0x4000000000000000L    # 2.0

    .line 167
    .line 168
    move-wide/from16 v40, v0

    .line 169
    .line 170
    mul-double v0, v34, v38

    .line 171
    .line 172
    mul-double v34, v30, v30

    .line 173
    .line 174
    mul-double v34, v34, v30

    .line 175
    .line 176
    mul-double v42, v8, v14

    .line 177
    .line 178
    mul-double v42, v42, v14

    .line 179
    .line 180
    div-double v34, v34, v42

    .line 181
    .line 182
    mul-double v8, v8, v6

    .line 183
    .line 184
    mul-double v8, v8, v6

    .line 185
    .line 186
    mul-double v40, v40, v30

    .line 187
    .line 188
    mul-double v40, v40, v30

    .line 189
    .line 190
    add-double v40, v40, v8

    .line 191
    .line 192
    div-double v8, v40, v42

    .line 193
    .line 194
    move-wide/from16 p2, v2

    .line 195
    .line 196
    neg-double v2, v0

    .line 197
    div-double v2, v2, v38

    .line 198
    .line 199
    move-wide/from16 v40, v0

    .line 200
    .line 201
    neg-double v0, v8

    .line 202
    mul-double v8, v8, v40

    .line 203
    .line 204
    div-double v8, v8, v38

    .line 205
    .line 206
    mul-double v42, v34, v34

    .line 207
    .line 208
    div-double v42, v42, p0

    .line 209
    .line 210
    sub-double v8, v8, v42

    .line 211
    .line 212
    const-wide/high16 v42, 0x4008000000000000L    # 3.0

    .line 213
    .line 214
    mul-double v46, v0, v42

    .line 215
    .line 216
    mul-double v48, v2, v2

    .line 217
    .line 218
    sub-double v46, v46, v48

    .line 219
    .line 220
    move-wide/from16 v48, v0

    .line 221
    .line 222
    div-double v0, v46, v42

    .line 223
    .line 224
    mul-double v46, v2, v38

    .line 225
    .line 226
    mul-double v46, v46, v2

    .line 227
    .line 228
    mul-double v46, v46, v2

    .line 229
    .line 230
    const-wide/high16 v50, 0x4022000000000000L    # 9.0

    .line 231
    .line 232
    mul-double v50, v50, v2

    .line 233
    .line 234
    mul-double v50, v50, v48

    .line 235
    .line 236
    sub-double v46, v46, v50

    .line 237
    .line 238
    const-wide/high16 v48, 0x403b000000000000L    # 27.0

    .line 239
    .line 240
    mul-double v8, v8, v48

    .line 241
    .line 242
    add-double v8, v8, v46

    .line 243
    .line 244
    div-double v8, v8, v48

    .line 245
    .line 246
    move-wide/from16 p0, v2

    .line 247
    .line 248
    neg-double v2, v0

    .line 249
    mul-double v46, v2, v0

    .line 250
    .line 251
    mul-double v46, v46, v0

    .line 252
    .line 253
    div-double v46, v46, v48

    .line 254
    .line 255
    invoke-static/range {v46 .. v47}, Ljava/lang/Math;->sqrt(D)D

    .line 256
    .line 257
    .line 258
    move-result-wide v0

    .line 259
    neg-double v8, v8

    .line 260
    mul-double v0, v0, v38

    .line 261
    .line 262
    div-double/2addr v8, v0

    .line 263
    invoke-static {v8, v9}, Ljava/lang/Math;->acos(D)D

    .line 264
    .line 265
    .line 266
    move-result-wide v0

    .line 267
    div-double v2, v2, v42

    .line 268
    .line 269
    invoke-static {v2, v3}, Ljava/lang/Math;->sqrt(D)D

    .line 270
    .line 271
    .line 272
    move-result-wide v2

    .line 273
    mul-double v2, v2, v38

    .line 274
    .line 275
    div-double v0, v0, v42

    .line 276
    .line 277
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 278
    .line 279
    .line 280
    move-result-wide v0

    .line 281
    mul-double v0, v0, v2

    .line 282
    .line 283
    div-double v2, p0, v42

    .line 284
    .line 285
    sub-double/2addr v0, v2

    .line 286
    mul-double v2, v0, v38

    .line 287
    .line 288
    sub-double v2, v2, v40

    .line 289
    .line 290
    invoke-static {v2, v3}, Ljava/lang/Math;->sqrt(D)D

    .line 291
    .line 292
    .line 293
    move-result-wide v2

    .line 294
    mul-double v8, v2, v2

    .line 295
    .line 296
    mul-double v40, v2, v38

    .line 297
    .line 298
    div-double v34, v34, v40

    .line 299
    .line 300
    add-double v34, v34, v0

    .line 301
    .line 302
    const-wide/high16 v0, 0x4010000000000000L    # 4.0

    .line 303
    .line 304
    mul-double v34, v34, v0

    .line 305
    .line 306
    sub-double v8, v8, v34

    .line 307
    .line 308
    invoke-static {v8, v9}, Ljava/lang/Math;->sqrt(D)D

    .line 309
    .line 310
    .line 311
    move-result-wide v0

    .line 312
    sub-double/2addr v2, v0

    .line 313
    div-double v2, v2, v38

    .line 314
    .line 315
    neg-double v0, v6

    .line 316
    mul-double v14, v14, v2

    .line 317
    .line 318
    mul-double v14, v14, v2

    .line 319
    .line 320
    sub-double/2addr v0, v14

    .line 321
    div-double v0, v0, v30

    .line 322
    .line 323
    mul-double v6, v0, v22

    .line 324
    .line 325
    add-double v6, v6, v18

    .line 326
    .line 327
    mul-double v0, v0, v12

    .line 328
    .line 329
    add-double v0, v0, v26

    .line 330
    .line 331
    mul-double v12, v12, v2

    .line 332
    .line 333
    sub-double v8, v24, v12

    .line 334
    .line 335
    mul-double v2, v2, v22

    .line 336
    .line 337
    sub-double v2, v16, v2

    .line 338
    .line 339
    const/16 v12, 0x14

    .line 340
    .line 341
    new-array v12, v12, [D

    .line 342
    .line 343
    const/4 v13, 0x0

    .line 344
    aput-wide v4, v12, v13

    .line 345
    .line 346
    const/4 v4, 0x1

    .line 347
    aput-wide v44, v12, v4

    .line 348
    .line 349
    const/4 v4, 0x2

    .line 350
    aput-wide v36, v12, v4

    .line 351
    .line 352
    const/4 v4, 0x3

    .line 353
    aput-wide v44, v12, v4

    .line 354
    .line 355
    const/4 v4, 0x4

    .line 356
    aput-wide v32, v12, v4

    .line 357
    .line 358
    const/4 v4, 0x5

    .line 359
    aput-wide v44, v12, v4

    .line 360
    .line 361
    const/4 v4, 0x6

    .line 362
    aput-wide v18, v12, v4

    .line 363
    .line 364
    const/4 v4, 0x7

    .line 365
    aput-wide v26, v12, v4

    .line 366
    .line 367
    const/16 v4, 0x8

    .line 368
    .line 369
    aput-wide v6, v12, v4

    .line 370
    .line 371
    const/16 v4, 0x9

    .line 372
    .line 373
    aput-wide v0, v12, v4

    .line 374
    .line 375
    const/16 v0, 0xa

    .line 376
    .line 377
    aput-wide v8, v12, v0

    .line 378
    .line 379
    const/16 v0, 0xb

    .line 380
    .line 381
    aput-wide v2, v12, v0

    .line 382
    .line 383
    const/16 v0, 0xc

    .line 384
    .line 385
    aput-wide v24, v12, v0

    .line 386
    .line 387
    const/16 v0, 0xd

    .line 388
    .line 389
    aput-wide v16, v12, v0

    .line 390
    .line 391
    const/16 v0, 0xe

    .line 392
    .line 393
    aput-wide v28, v12, v0

    .line 394
    .line 395
    const/16 v0, 0xf

    .line 396
    .line 397
    aput-wide v20, v12, v0

    .line 398
    .line 399
    const/16 v0, 0x10

    .line 400
    .line 401
    aput-wide v28, v12, v0

    .line 402
    .line 403
    const/16 v0, 0x11

    .line 404
    .line 405
    aput-wide v10, v12, v0

    .line 406
    .line 407
    const/16 v0, 0x12

    .line 408
    .line 409
    aput-wide v28, v12, v0

    .line 410
    .line 411
    const/16 v0, 0x13

    .line 412
    .line 413
    aput-wide p2, v12, v0

    .line 414
    .line 415
    return-object v12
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
    iget-object p1, p0, Lw3/e0;->a:[[[D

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
    cmpl-double v0, p1, p3

    .line 45
    .line 46
    if-nez v0, :cond_5

    .line 47
    .line 48
    invoke-static {p1, p2}, Lw3/e0;->a(D)[D

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    return-object p1

    .line 53
    :cond_5
    invoke-static {p1, p2, p3, p4}, Lw3/e0;->b(DD)[D

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    return-object p1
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
