.class public abstract Lw3/f0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lw3/e0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lw3/e0;

    .line 2
    .line 3
    invoke-direct {v0}, Lw3/e0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lw3/f0;->a:Lw3/e0;

    .line 7
    .line 8
    return-void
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

.method public static a(DDDD)D
    .locals 14

    .line 1
    const-wide/high16 v0, 0x4008000000000000L    # 3.0

    .line 2
    .line 3
    mul-double v2, p4, v0

    .line 4
    .line 5
    div-double/2addr v2, p0

    .line 6
    mul-double v4, p2, p2

    .line 7
    .line 8
    mul-double v6, p0, p0

    .line 9
    .line 10
    div-double/2addr v4, v6

    .line 11
    sub-double/2addr v2, v4

    .line 12
    div-double/2addr v2, v0

    .line 13
    const-wide/high16 v4, 0x4000000000000000L    # 2.0

    .line 14
    .line 15
    mul-double v8, p2, v4

    .line 16
    .line 17
    mul-double v8, v8, p2

    .line 18
    .line 19
    mul-double v8, v8, p2

    .line 20
    .line 21
    mul-double v10, v6, p0

    .line 22
    .line 23
    div-double/2addr v8, v10

    .line 24
    const-wide/high16 v10, 0x4022000000000000L    # 9.0

    .line 25
    .line 26
    mul-double v10, v10, p2

    .line 27
    .line 28
    mul-double v10, v10, p4

    .line 29
    .line 30
    div-double/2addr v10, v6

    .line 31
    sub-double/2addr v8, v10

    .line 32
    const-wide/high16 v6, 0x403b000000000000L    # 27.0

    .line 33
    .line 34
    mul-double v10, p6, v6

    .line 35
    .line 36
    div-double/2addr v10, p0

    .line 37
    add-double/2addr v10, v8

    .line 38
    div-double/2addr v10, v6

    .line 39
    mul-double v8, v10, v10

    .line 40
    .line 41
    const-wide/high16 v12, 0x4010000000000000L    # 4.0

    .line 42
    .line 43
    div-double/2addr v8, v12

    .line 44
    mul-double v12, v2, v2

    .line 45
    .line 46
    mul-double v12, v12, v2

    .line 47
    .line 48
    div-double/2addr v12, v6

    .line 49
    add-double/2addr v12, v8

    .line 50
    invoke-static {v12, v13}, Ljava/lang/Math;->sqrt(D)D

    .line 51
    .line 52
    .line 53
    move-result-wide v2

    .line 54
    neg-double v6, v10

    .line 55
    div-double/2addr v6, v4

    .line 56
    add-double v4, v6, v2

    .line 57
    .line 58
    invoke-static {v4, v5}, Ljava/lang/Math;->cbrt(D)D

    .line 59
    .line 60
    .line 61
    move-result-wide v4

    .line 62
    sub-double/2addr v6, v2

    .line 63
    invoke-static {v6, v7}, Ljava/lang/Math;->cbrt(D)D

    .line 64
    .line 65
    .line 66
    move-result-wide v2

    .line 67
    add-double/2addr v2, v4

    .line 68
    mul-double p0, p0, v0

    .line 69
    .line 70
    div-double p0, p2, p0

    .line 71
    .line 72
    sub-double/2addr v2, p0

    .line 73
    return-wide v2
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
.end method

.method public static b(DD)D
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-static {p2, p3, p0, p1}, Ljava/lang/Math;->min(DD)D

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    invoke-static {v0, v1, p0, p1}, Ljava/lang/Math;->max(DD)D

    .line 8
    .line 9
    .line 10
    move-result-wide p0

    .line 11
    return-wide p0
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

.method public static c(FFFFFF)Landroid/graphics/Path;
    .locals 50

    .line 1
    new-instance v0, Landroid/graphics/Path;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    sub-float v2, p0, v1

    .line 8
    .line 9
    float-to-double v7, v2

    .line 10
    const/4 v2, 0x0

    .line 11
    sub-float v3, p1, v2

    .line 12
    .line 13
    float-to-double v9, v3

    .line 14
    const-wide/16 v11, 0x0

    .line 15
    .line 16
    cmpg-double v3, v7, v11

    .line 17
    .line 18
    if-lez v3, :cond_a

    .line 19
    .line 20
    cmpg-double v3, v9, v11

    .line 21
    .line 22
    if-gtz v3, :cond_0

    .line 23
    .line 24
    goto/16 :goto_8

    .line 25
    .line 26
    :cond_0
    invoke-static {v7, v8, v9, v10}, Ljava/lang/Math;->min(DD)D

    .line 27
    .line 28
    .line 29
    move-result-wide v3

    .line 30
    const-wide/high16 v13, 0x3fe0000000000000L    # 0.5

    .line 31
    .line 32
    mul-double v3, v3, v13

    .line 33
    .line 34
    move/from16 v5, p2

    .line 35
    .line 36
    float-to-double v5, v5

    .line 37
    invoke-static {v5, v6, v3, v4}, Lw3/f0;->b(DD)D

    .line 38
    .line 39
    .line 40
    move-result-wide v15

    .line 41
    move/from16 v5, p3

    .line 42
    .line 43
    float-to-double v5, v5

    .line 44
    invoke-static {v5, v6, v3, v4}, Lw3/f0;->b(DD)D

    .line 45
    .line 46
    .line 47
    move-result-wide v17

    .line 48
    move/from16 v5, p4

    .line 49
    .line 50
    float-to-double v5, v5

    .line 51
    invoke-static {v5, v6, v3, v4}, Lw3/f0;->b(DD)D

    .line 52
    .line 53
    .line 54
    move-result-wide v19

    .line 55
    move/from16 v5, p5

    .line 56
    .line 57
    float-to-double v5, v5

    .line 58
    invoke-static {v5, v6, v3, v4}, Lw3/f0;->b(DD)D

    .line 59
    .line 60
    .line 61
    move-result-wide v21

    .line 62
    cmpl-double v23, v15, v11

    .line 63
    .line 64
    if-nez v23, :cond_1

    .line 65
    .line 66
    cmpl-double v3, v17, v11

    .line 67
    .line 68
    if-nez v3, :cond_1

    .line 69
    .line 70
    cmpl-double v3, v19, v11

    .line 71
    .line 72
    if-nez v3, :cond_1

    .line 73
    .line 74
    cmpl-double v3, v21, v11

    .line 75
    .line 76
    if-nez v3, :cond_1

    .line 77
    .line 78
    sget-object v5, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 79
    .line 80
    move/from16 v3, p0

    .line 81
    .line 82
    move/from16 v4, p1

    .line 83
    .line 84
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Path;->addRect(FFFFLandroid/graphics/Path$Direction;)V

    .line 85
    .line 86
    .line 87
    return-object v0

    .line 88
    :cond_1
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 89
    .line 90
    cmpl-double v4, v17, v11

    .line 91
    .line 92
    if-lez v4, :cond_2

    .line 93
    .line 94
    mul-double v5, v7, v13

    .line 95
    .line 96
    sub-double v5, v5, v17

    .line 97
    .line 98
    div-double v5, v5, v17

    .line 99
    .line 100
    invoke-static {v5, v6, v2, v3}, Lw3/f0;->b(DD)D

    .line 101
    .line 102
    .line 103
    move-result-wide v5

    .line 104
    goto :goto_0

    .line 105
    :cond_2
    move-wide v5, v11

    .line 106
    :goto_0
    if-lez v4, :cond_3

    .line 107
    .line 108
    mul-double v24, v9, v13

    .line 109
    .line 110
    sub-double v24, v24, v17

    .line 111
    .line 112
    move-wide/from16 v26, v11

    .line 113
    .line 114
    div-double v11, v24, v17

    .line 115
    .line 116
    invoke-static {v11, v12, v2, v3}, Lw3/f0;->b(DD)D

    .line 117
    .line 118
    .line 119
    move-result-wide v11

    .line 120
    goto :goto_1

    .line 121
    :cond_3
    move-wide/from16 v26, v11

    .line 122
    .line 123
    :goto_1
    sget-object v4, Lw3/f0;->a:Lw3/e0;

    .line 124
    .line 125
    invoke-virtual {v4, v5, v6, v11, v12}, Lw3/e0;->c(DD)[D

    .line 126
    .line 127
    .line 128
    move-result-object v11

    .line 129
    float-to-double v5, v1

    .line 130
    add-double v24, v5, v7

    .line 131
    .line 132
    sub-double v28, v24, v17

    .line 133
    .line 134
    const/4 v12, 0x0

    .line 135
    aget-wide v30, v11, v12

    .line 136
    .line 137
    mul-double v30, v30, v17

    .line 138
    .line 139
    add-double v2, v30, v28

    .line 140
    .line 141
    double-to-float v1, v2

    .line 142
    const/16 v30, 0x1

    .line 143
    .line 144
    aget-wide v2, v11, v30

    .line 145
    .line 146
    mul-double v2, v2, v17

    .line 147
    .line 148
    add-double/2addr v2, v5

    .line 149
    double-to-float v2, v2

    .line 150
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->moveTo(FF)V

    .line 151
    .line 152
    .line 153
    const/16 v31, 0x2

    .line 154
    .line 155
    aget-wide v1, v11, v31

    .line 156
    .line 157
    mul-double v1, v1, v17

    .line 158
    .line 159
    add-double v1, v1, v28

    .line 160
    .line 161
    double-to-float v1, v1

    .line 162
    const/16 v32, 0x3

    .line 163
    .line 164
    aget-wide v2, v11, v32

    .line 165
    .line 166
    mul-double v2, v2, v17

    .line 167
    .line 168
    add-double/2addr v2, v5

    .line 169
    double-to-float v2, v2

    .line 170
    const/16 v33, 0x4

    .line 171
    .line 172
    aget-wide v34, v11, v33

    .line 173
    .line 174
    mul-double v34, v34, v17

    .line 175
    .line 176
    move-wide/from16 v36, v13

    .line 177
    .line 178
    const/16 p2, 0x0

    .line 179
    .line 180
    add-double v12, v34, v28

    .line 181
    .line 182
    double-to-float v3, v12

    .line 183
    const/4 v12, 0x5

    .line 184
    aget-wide v13, v11, v12

    .line 185
    .line 186
    mul-double v13, v13, v17

    .line 187
    .line 188
    add-double/2addr v13, v5

    .line 189
    double-to-float v13, v13

    .line 190
    const/4 v14, 0x6

    .line 191
    aget-wide v34, v11, v14

    .line 192
    .line 193
    mul-double v34, v34, v17

    .line 194
    .line 195
    move/from16 p4, v13

    .line 196
    .line 197
    const/16 p3, 0x5

    .line 198
    .line 199
    add-double v12, v34, v28

    .line 200
    .line 201
    double-to-float v12, v12

    .line 202
    const/4 v13, 0x7

    .line 203
    aget-wide v34, v11, v13

    .line 204
    .line 205
    mul-double v34, v34, v17

    .line 206
    .line 207
    const/16 p5, 0x6

    .line 208
    .line 209
    const/16 v38, 0x7

    .line 210
    .line 211
    add-double v13, v34, v5

    .line 212
    .line 213
    double-to-float v13, v13

    .line 214
    move-object v14, v4

    .line 215
    move-wide/from16 v34, v5

    .line 216
    .line 217
    move v5, v12

    .line 218
    move v6, v13

    .line 219
    const-wide/high16 v12, 0x3ff0000000000000L    # 1.0

    .line 220
    .line 221
    move/from16 v4, p4

    .line 222
    .line 223
    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 224
    .line 225
    .line 226
    const/16 v39, 0x8

    .line 227
    .line 228
    aget-wide v1, v11, v39

    .line 229
    .line 230
    mul-double v1, v1, v17

    .line 231
    .line 232
    add-double v1, v1, v28

    .line 233
    .line 234
    double-to-float v1, v1

    .line 235
    const/16 v40, 0x9

    .line 236
    .line 237
    aget-wide v2, v11, v40

    .line 238
    .line 239
    mul-double v2, v2, v17

    .line 240
    .line 241
    add-double v2, v2, v34

    .line 242
    .line 243
    double-to-float v2, v2

    .line 244
    const/16 v41, 0xa

    .line 245
    .line 246
    aget-wide v3, v11, v41

    .line 247
    .line 248
    mul-double v3, v3, v17

    .line 249
    .line 250
    add-double v3, v3, v28

    .line 251
    .line 252
    double-to-float v3, v3

    .line 253
    const/16 v42, 0xb

    .line 254
    .line 255
    aget-wide v4, v11, v42

    .line 256
    .line 257
    mul-double v4, v4, v17

    .line 258
    .line 259
    add-double v4, v4, v34

    .line 260
    .line 261
    double-to-float v4, v4

    .line 262
    const/16 v43, 0xc

    .line 263
    .line 264
    aget-wide v5, v11, v43

    .line 265
    .line 266
    mul-double v5, v5, v17

    .line 267
    .line 268
    add-double v5, v5, v28

    .line 269
    .line 270
    double-to-float v5, v5

    .line 271
    const/16 v44, 0xd

    .line 272
    .line 273
    aget-wide v45, v11, v44

    .line 274
    .line 275
    mul-double v45, v45, v17

    .line 276
    .line 277
    add-double v12, v45, v34

    .line 278
    .line 279
    double-to-float v6, v12

    .line 280
    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 281
    .line 282
    .line 283
    const/16 v12, 0xe

    .line 284
    .line 285
    aget-wide v1, v11, v12

    .line 286
    .line 287
    mul-double v1, v1, v17

    .line 288
    .line 289
    add-double v1, v1, v28

    .line 290
    .line 291
    double-to-float v1, v1

    .line 292
    const/16 v13, 0xf

    .line 293
    .line 294
    aget-wide v2, v11, v13

    .line 295
    .line 296
    mul-double v2, v2, v17

    .line 297
    .line 298
    add-double v2, v2, v34

    .line 299
    .line 300
    double-to-float v2, v2

    .line 301
    const/16 v45, 0x10

    .line 302
    .line 303
    aget-wide v3, v11, v45

    .line 304
    .line 305
    mul-double v3, v3, v17

    .line 306
    .line 307
    add-double v3, v3, v28

    .line 308
    .line 309
    double-to-float v3, v3

    .line 310
    const/16 v46, 0x11

    .line 311
    .line 312
    aget-wide v4, v11, v46

    .line 313
    .line 314
    mul-double v4, v4, v17

    .line 315
    .line 316
    add-double v4, v4, v34

    .line 317
    .line 318
    double-to-float v4, v4

    .line 319
    const/16 v47, 0x12

    .line 320
    .line 321
    aget-wide v5, v11, v47

    .line 322
    .line 323
    mul-double v5, v5, v17

    .line 324
    .line 325
    add-double v5, v5, v28

    .line 326
    .line 327
    double-to-float v5, v5

    .line 328
    const/16 v28, 0x13

    .line 329
    .line 330
    aget-wide v48, v11, v28

    .line 331
    .line 332
    mul-double v48, v48, v17

    .line 333
    .line 334
    const/16 p4, 0xe

    .line 335
    .line 336
    const/16 v11, 0xf

    .line 337
    .line 338
    add-double v12, v48, v34

    .line 339
    .line 340
    double-to-float v6, v12

    .line 341
    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 342
    .line 343
    .line 344
    cmpl-double v1, v19, v26

    .line 345
    .line 346
    if-lez v1, :cond_4

    .line 347
    .line 348
    mul-double v2, v7, v36

    .line 349
    .line 350
    sub-double v2, v2, v19

    .line 351
    .line 352
    div-double v2, v2, v19

    .line 353
    .line 354
    const-wide/high16 v12, 0x3ff0000000000000L    # 1.0

    .line 355
    .line 356
    invoke-static {v2, v3, v12, v13}, Lw3/f0;->b(DD)D

    .line 357
    .line 358
    .line 359
    move-result-wide v2

    .line 360
    goto :goto_2

    .line 361
    :cond_4
    const-wide/high16 v12, 0x3ff0000000000000L    # 1.0

    .line 362
    .line 363
    move-wide/from16 v2, v26

    .line 364
    .line 365
    :goto_2
    if-lez v1, :cond_5

    .line 366
    .line 367
    mul-double v4, v9, v36

    .line 368
    .line 369
    sub-double v4, v4, v19

    .line 370
    .line 371
    div-double v4, v4, v19

    .line 372
    .line 373
    invoke-static {v4, v5, v12, v13}, Lw3/f0;->b(DD)D

    .line 374
    .line 375
    .line 376
    move-result-wide v4

    .line 377
    goto :goto_3

    .line 378
    :cond_5
    move-wide/from16 v4, v26

    .line 379
    .line 380
    :goto_3
    invoke-virtual {v14, v2, v3, v4, v5}, Lw3/e0;->c(DD)[D

    .line 381
    .line 382
    .line 383
    move-result-object v12

    .line 384
    sub-double v24, v24, v19

    .line 385
    .line 386
    add-double v17, v34, v9

    .line 387
    .line 388
    aget-wide v1, v12, v47

    .line 389
    .line 390
    mul-double v1, v1, v19

    .line 391
    .line 392
    add-double v1, v1, v24

    .line 393
    .line 394
    double-to-float v1, v1

    .line 395
    aget-wide v2, v12, v28

    .line 396
    .line 397
    mul-double v2, v2, v19

    .line 398
    .line 399
    sub-double v2, v17, v2

    .line 400
    .line 401
    double-to-float v2, v2

    .line 402
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 403
    .line 404
    .line 405
    aget-wide v1, v12, v45

    .line 406
    .line 407
    mul-double v1, v1, v19

    .line 408
    .line 409
    add-double v1, v1, v24

    .line 410
    .line 411
    double-to-float v1, v1

    .line 412
    aget-wide v2, v12, v46

    .line 413
    .line 414
    mul-double v2, v2, v19

    .line 415
    .line 416
    sub-double v2, v17, v2

    .line 417
    .line 418
    double-to-float v2, v2

    .line 419
    aget-wide v3, v12, p4

    .line 420
    .line 421
    mul-double v3, v3, v19

    .line 422
    .line 423
    add-double v3, v3, v24

    .line 424
    .line 425
    double-to-float v3, v3

    .line 426
    aget-wide v4, v12, v11

    .line 427
    .line 428
    mul-double v4, v4, v19

    .line 429
    .line 430
    sub-double v4, v17, v4

    .line 431
    .line 432
    double-to-float v4, v4

    .line 433
    aget-wide v5, v12, v43

    .line 434
    .line 435
    mul-double v5, v5, v19

    .line 436
    .line 437
    add-double v5, v5, v24

    .line 438
    .line 439
    double-to-float v5, v5

    .line 440
    aget-wide v48, v12, v44

    .line 441
    .line 442
    mul-double v48, v48, v19

    .line 443
    .line 444
    move-object/from16 v29, v12

    .line 445
    .line 446
    const/16 v13, 0xf

    .line 447
    .line 448
    sub-double v11, v17, v48

    .line 449
    .line 450
    double-to-float v6, v11

    .line 451
    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 452
    .line 453
    .line 454
    aget-wide v1, v29, v41

    .line 455
    .line 456
    mul-double v1, v1, v19

    .line 457
    .line 458
    add-double v1, v1, v24

    .line 459
    .line 460
    double-to-float v1, v1

    .line 461
    aget-wide v2, v29, v42

    .line 462
    .line 463
    mul-double v2, v2, v19

    .line 464
    .line 465
    sub-double v2, v17, v2

    .line 466
    .line 467
    double-to-float v2, v2

    .line 468
    aget-wide v3, v29, v39

    .line 469
    .line 470
    mul-double v3, v3, v19

    .line 471
    .line 472
    add-double v3, v3, v24

    .line 473
    .line 474
    double-to-float v3, v3

    .line 475
    aget-wide v4, v29, v40

    .line 476
    .line 477
    mul-double v4, v4, v19

    .line 478
    .line 479
    sub-double v4, v17, v4

    .line 480
    .line 481
    double-to-float v4, v4

    .line 482
    aget-wide v5, v29, p5

    .line 483
    .line 484
    mul-double v5, v5, v19

    .line 485
    .line 486
    add-double v5, v5, v24

    .line 487
    .line 488
    double-to-float v5, v5

    .line 489
    aget-wide v11, v29, v38

    .line 490
    .line 491
    mul-double v11, v11, v19

    .line 492
    .line 493
    sub-double v11, v17, v11

    .line 494
    .line 495
    double-to-float v6, v11

    .line 496
    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 497
    .line 498
    .line 499
    aget-wide v1, v29, v33

    .line 500
    .line 501
    mul-double v1, v1, v19

    .line 502
    .line 503
    add-double v1, v1, v24

    .line 504
    .line 505
    double-to-float v1, v1

    .line 506
    aget-wide v2, v29, p3

    .line 507
    .line 508
    mul-double v2, v2, v19

    .line 509
    .line 510
    sub-double v2, v17, v2

    .line 511
    .line 512
    double-to-float v2, v2

    .line 513
    aget-wide v3, v29, v31

    .line 514
    .line 515
    mul-double v3, v3, v19

    .line 516
    .line 517
    add-double v3, v3, v24

    .line 518
    .line 519
    double-to-float v3, v3

    .line 520
    aget-wide v4, v29, v32

    .line 521
    .line 522
    mul-double v4, v4, v19

    .line 523
    .line 524
    sub-double v4, v17, v4

    .line 525
    .line 526
    double-to-float v4, v4

    .line 527
    aget-wide v5, v29, p2

    .line 528
    .line 529
    mul-double v5, v5, v19

    .line 530
    .line 531
    add-double v5, v5, v24

    .line 532
    .line 533
    double-to-float v5, v5

    .line 534
    aget-wide v11, v29, v30

    .line 535
    .line 536
    mul-double v11, v11, v19

    .line 537
    .line 538
    sub-double v11, v17, v11

    .line 539
    .line 540
    double-to-float v6, v11

    .line 541
    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 542
    .line 543
    .line 544
    cmpl-double v1, v21, v26

    .line 545
    .line 546
    if-lez v1, :cond_6

    .line 547
    .line 548
    mul-double v2, v7, v36

    .line 549
    .line 550
    sub-double v2, v2, v21

    .line 551
    .line 552
    div-double v2, v2, v21

    .line 553
    .line 554
    const-wide/high16 v4, 0x3ff0000000000000L    # 1.0

    .line 555
    .line 556
    invoke-static {v2, v3, v4, v5}, Lw3/f0;->b(DD)D

    .line 557
    .line 558
    .line 559
    move-result-wide v2

    .line 560
    goto :goto_4

    .line 561
    :cond_6
    const-wide/high16 v4, 0x3ff0000000000000L    # 1.0

    .line 562
    .line 563
    move-wide/from16 v2, v26

    .line 564
    .line 565
    :goto_4
    if-lez v1, :cond_7

    .line 566
    .line 567
    mul-double v11, v9, v36

    .line 568
    .line 569
    sub-double v11, v11, v21

    .line 570
    .line 571
    div-double v11, v11, v21

    .line 572
    .line 573
    invoke-static {v11, v12, v4, v5}, Lw3/f0;->b(DD)D

    .line 574
    .line 575
    .line 576
    move-result-wide v11

    .line 577
    goto :goto_5

    .line 578
    :cond_7
    move-wide/from16 v11, v26

    .line 579
    .line 580
    :goto_5
    invoke-virtual {v14, v2, v3, v11, v12}, Lw3/e0;->c(DD)[D

    .line 581
    .line 582
    .line 583
    move-result-object v11

    .line 584
    add-double v19, v34, v21

    .line 585
    .line 586
    aget-wide v1, v11, p2

    .line 587
    .line 588
    mul-double v1, v1, v21

    .line 589
    .line 590
    sub-double v1, v19, v1

    .line 591
    .line 592
    double-to-float v1, v1

    .line 593
    aget-wide v2, v11, v30

    .line 594
    .line 595
    mul-double v2, v2, v21

    .line 596
    .line 597
    sub-double v2, v17, v2

    .line 598
    .line 599
    double-to-float v2, v2

    .line 600
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 601
    .line 602
    .line 603
    aget-wide v1, v11, v31

    .line 604
    .line 605
    mul-double v1, v1, v21

    .line 606
    .line 607
    sub-double v1, v19, v1

    .line 608
    .line 609
    double-to-float v1, v1

    .line 610
    aget-wide v2, v11, v32

    .line 611
    .line 612
    mul-double v2, v2, v21

    .line 613
    .line 614
    sub-double v2, v17, v2

    .line 615
    .line 616
    double-to-float v2, v2

    .line 617
    aget-wide v3, v11, v33

    .line 618
    .line 619
    mul-double v3, v3, v21

    .line 620
    .line 621
    sub-double v3, v19, v3

    .line 622
    .line 623
    double-to-float v3, v3

    .line 624
    aget-wide v4, v11, p3

    .line 625
    .line 626
    mul-double v4, v4, v21

    .line 627
    .line 628
    sub-double v4, v17, v4

    .line 629
    .line 630
    double-to-float v4, v4

    .line 631
    aget-wide v5, v11, p5

    .line 632
    .line 633
    mul-double v5, v5, v21

    .line 634
    .line 635
    sub-double v5, v19, v5

    .line 636
    .line 637
    double-to-float v5, v5

    .line 638
    aget-wide v24, v11, v38

    .line 639
    .line 640
    mul-double v24, v24, v21

    .line 641
    .line 642
    move-object v12, v14

    .line 643
    const/16 v29, 0xf

    .line 644
    .line 645
    sub-double v13, v17, v24

    .line 646
    .line 647
    double-to-float v6, v13

    .line 648
    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 649
    .line 650
    .line 651
    aget-wide v1, v11, v39

    .line 652
    .line 653
    mul-double v1, v1, v21

    .line 654
    .line 655
    sub-double v1, v19, v1

    .line 656
    .line 657
    double-to-float v1, v1

    .line 658
    aget-wide v2, v11, v40

    .line 659
    .line 660
    mul-double v2, v2, v21

    .line 661
    .line 662
    sub-double v2, v17, v2

    .line 663
    .line 664
    double-to-float v2, v2

    .line 665
    aget-wide v3, v11, v41

    .line 666
    .line 667
    mul-double v3, v3, v21

    .line 668
    .line 669
    sub-double v3, v19, v3

    .line 670
    .line 671
    double-to-float v3, v3

    .line 672
    aget-wide v4, v11, v42

    .line 673
    .line 674
    mul-double v4, v4, v21

    .line 675
    .line 676
    sub-double v4, v17, v4

    .line 677
    .line 678
    double-to-float v4, v4

    .line 679
    aget-wide v5, v11, v43

    .line 680
    .line 681
    mul-double v5, v5, v21

    .line 682
    .line 683
    sub-double v5, v19, v5

    .line 684
    .line 685
    double-to-float v5, v5

    .line 686
    aget-wide v13, v11, v44

    .line 687
    .line 688
    mul-double v13, v13, v21

    .line 689
    .line 690
    sub-double v13, v17, v13

    .line 691
    .line 692
    double-to-float v6, v13

    .line 693
    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 694
    .line 695
    .line 696
    aget-wide v1, v11, p4

    .line 697
    .line 698
    mul-double v1, v1, v21

    .line 699
    .line 700
    sub-double v1, v19, v1

    .line 701
    .line 702
    double-to-float v1, v1

    .line 703
    aget-wide v2, v11, v29

    .line 704
    .line 705
    mul-double v2, v2, v21

    .line 706
    .line 707
    sub-double v2, v17, v2

    .line 708
    .line 709
    double-to-float v2, v2

    .line 710
    aget-wide v3, v11, v45

    .line 711
    .line 712
    mul-double v3, v3, v21

    .line 713
    .line 714
    sub-double v3, v19, v3

    .line 715
    .line 716
    double-to-float v3, v3

    .line 717
    aget-wide v4, v11, v46

    .line 718
    .line 719
    mul-double v4, v4, v21

    .line 720
    .line 721
    sub-double v4, v17, v4

    .line 722
    .line 723
    double-to-float v4, v4

    .line 724
    aget-wide v5, v11, v47

    .line 725
    .line 726
    mul-double v5, v5, v21

    .line 727
    .line 728
    sub-double v5, v19, v5

    .line 729
    .line 730
    double-to-float v5, v5

    .line 731
    aget-wide v13, v11, v28

    .line 732
    .line 733
    mul-double v13, v13, v21

    .line 734
    .line 735
    sub-double v13, v17, v13

    .line 736
    .line 737
    double-to-float v6, v13

    .line 738
    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 739
    .line 740
    .line 741
    if-lez v23, :cond_8

    .line 742
    .line 743
    mul-double v7, v7, v36

    .line 744
    .line 745
    sub-double/2addr v7, v15

    .line 746
    div-double/2addr v7, v15

    .line 747
    const-wide/high16 v4, 0x3ff0000000000000L    # 1.0

    .line 748
    .line 749
    invoke-static {v7, v8, v4, v5}, Lw3/f0;->b(DD)D

    .line 750
    .line 751
    .line 752
    move-result-wide v1

    .line 753
    goto :goto_6

    .line 754
    :cond_8
    const-wide/high16 v4, 0x3ff0000000000000L    # 1.0

    .line 755
    .line 756
    move-wide/from16 v1, v26

    .line 757
    .line 758
    :goto_6
    if-lez v23, :cond_9

    .line 759
    .line 760
    mul-double v9, v9, v36

    .line 761
    .line 762
    sub-double/2addr v9, v15

    .line 763
    div-double/2addr v9, v15

    .line 764
    invoke-static {v9, v10, v4, v5}, Lw3/f0;->b(DD)D

    .line 765
    .line 766
    .line 767
    move-result-wide v3

    .line 768
    move-object v14, v12

    .line 769
    move-wide v11, v3

    .line 770
    goto :goto_7

    .line 771
    :cond_9
    move-object v14, v12

    .line 772
    move-wide/from16 v11, v26

    .line 773
    .line 774
    :goto_7
    invoke-virtual {v14, v1, v2, v11, v12}, Lw3/e0;->c(DD)[D

    .line 775
    .line 776
    .line 777
    move-result-object v7

    .line 778
    add-double v8, v34, v15

    .line 779
    .line 780
    aget-wide v1, v7, v47

    .line 781
    .line 782
    mul-double v1, v1, v15

    .line 783
    .line 784
    sub-double v1, v8, v1

    .line 785
    .line 786
    double-to-float v1, v1

    .line 787
    aget-wide v2, v7, v28

    .line 788
    .line 789
    mul-double v2, v2, v15

    .line 790
    .line 791
    add-double v2, v2, v34

    .line 792
    .line 793
    double-to-float v2, v2

    .line 794
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 795
    .line 796
    .line 797
    aget-wide v1, v7, v45

    .line 798
    .line 799
    mul-double v1, v1, v15

    .line 800
    .line 801
    sub-double v1, v8, v1

    .line 802
    .line 803
    double-to-float v1, v1

    .line 804
    aget-wide v2, v7, v46

    .line 805
    .line 806
    mul-double v2, v2, v15

    .line 807
    .line 808
    add-double v2, v2, v34

    .line 809
    .line 810
    double-to-float v2, v2

    .line 811
    aget-wide v3, v7, p4

    .line 812
    .line 813
    mul-double v3, v3, v15

    .line 814
    .line 815
    sub-double v3, v8, v3

    .line 816
    .line 817
    double-to-float v3, v3

    .line 818
    aget-wide v4, v7, v29

    .line 819
    .line 820
    mul-double v4, v4, v15

    .line 821
    .line 822
    add-double v4, v4, v34

    .line 823
    .line 824
    double-to-float v4, v4

    .line 825
    aget-wide v5, v7, v43

    .line 826
    .line 827
    mul-double v5, v5, v15

    .line 828
    .line 829
    sub-double v5, v8, v5

    .line 830
    .line 831
    double-to-float v5, v5

    .line 832
    aget-wide v10, v7, v44

    .line 833
    .line 834
    mul-double v10, v10, v15

    .line 835
    .line 836
    add-double v10, v10, v34

    .line 837
    .line 838
    double-to-float v6, v10

    .line 839
    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 840
    .line 841
    .line 842
    aget-wide v1, v7, v41

    .line 843
    .line 844
    mul-double v1, v1, v15

    .line 845
    .line 846
    sub-double v1, v8, v1

    .line 847
    .line 848
    double-to-float v1, v1

    .line 849
    aget-wide v2, v7, v42

    .line 850
    .line 851
    mul-double v2, v2, v15

    .line 852
    .line 853
    add-double v2, v2, v34

    .line 854
    .line 855
    double-to-float v2, v2

    .line 856
    aget-wide v3, v7, v39

    .line 857
    .line 858
    mul-double v3, v3, v15

    .line 859
    .line 860
    sub-double v3, v8, v3

    .line 861
    .line 862
    double-to-float v3, v3

    .line 863
    aget-wide v4, v7, v40

    .line 864
    .line 865
    mul-double v4, v4, v15

    .line 866
    .line 867
    add-double v4, v4, v34

    .line 868
    .line 869
    double-to-float v4, v4

    .line 870
    aget-wide v5, v7, p5

    .line 871
    .line 872
    mul-double v5, v5, v15

    .line 873
    .line 874
    sub-double v5, v8, v5

    .line 875
    .line 876
    double-to-float v5, v5

    .line 877
    aget-wide v10, v7, v38

    .line 878
    .line 879
    mul-double v10, v10, v15

    .line 880
    .line 881
    add-double v10, v10, v34

    .line 882
    .line 883
    double-to-float v6, v10

    .line 884
    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 885
    .line 886
    .line 887
    aget-wide v1, v7, v33

    .line 888
    .line 889
    mul-double v1, v1, v15

    .line 890
    .line 891
    sub-double v1, v8, v1

    .line 892
    .line 893
    double-to-float v1, v1

    .line 894
    aget-wide v2, v7, p3

    .line 895
    .line 896
    mul-double v2, v2, v15

    .line 897
    .line 898
    add-double v2, v2, v34

    .line 899
    .line 900
    double-to-float v2, v2

    .line 901
    aget-wide v3, v7, v31

    .line 902
    .line 903
    mul-double v3, v3, v15

    .line 904
    .line 905
    sub-double v3, v8, v3

    .line 906
    .line 907
    double-to-float v3, v3

    .line 908
    aget-wide v4, v7, v32

    .line 909
    .line 910
    mul-double v4, v4, v15

    .line 911
    .line 912
    add-double v4, v4, v34

    .line 913
    .line 914
    double-to-float v4, v4

    .line 915
    aget-wide v5, v7, p2

    .line 916
    .line 917
    mul-double v5, v5, v15

    .line 918
    .line 919
    sub-double/2addr v8, v5

    .line 920
    double-to-float v5, v8

    .line 921
    aget-wide v6, v7, v30

    .line 922
    .line 923
    mul-double v6, v6, v15

    .line 924
    .line 925
    add-double v6, v6, v34

    .line 926
    .line 927
    double-to-float v6, v6

    .line 928
    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 929
    .line 930
    .line 931
    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    .line 932
    .line 933
    .line 934
    :cond_a
    :goto_8
    return-object v0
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
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
    .line 1146
    .line 1147
    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
.end method
