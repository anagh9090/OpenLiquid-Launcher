.class public final Lx/c;
.super Lx/o;
.source "SourceFile"


# instance fields
.field public final k:Ljava/util/ArrayList;

.field public l:I


# direct methods
.method public constructor <init>(Lw/e;I)V
    .locals 5

    .line 1
    invoke-direct {p0, p1}, Lx/o;-><init>(Lw/e;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lx/c;->k:Ljava/util/ArrayList;

    .line 10
    .line 11
    iput p2, p0, Lx/o;->f:I

    .line 12
    .line 13
    iget-object p1, p0, Lx/o;->b:Lw/e;

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Lw/e;->m(I)Lw/e;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    :goto_0
    move-object v4, p2

    .line 20
    move-object p2, p1

    .line 21
    move-object p1, v4

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    iget p2, p0, Lx/o;->f:I

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Lw/e;->m(I)Lw/e;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iput-object p2, p0, Lx/o;->b:Lw/e;

    .line 32
    .line 33
    iget p1, p0, Lx/o;->f:I

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    const/4 v1, 0x1

    .line 37
    if-nez p1, :cond_1

    .line 38
    .line 39
    iget-object p1, p2, Lw/e;->d:Lx/k;

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    if-ne p1, v1, :cond_2

    .line 43
    .line 44
    iget-object p1, p2, Lw/e;->e:Lx/m;

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    move-object p1, v0

    .line 48
    :goto_1
    iget-object v2, p0, Lx/c;->k:Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    iget p1, p0, Lx/o;->f:I

    .line 54
    .line 55
    invoke-virtual {p2, p1}, Lw/e;->l(I)Lw/e;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    :goto_2
    if-eqz p1, :cond_5

    .line 60
    .line 61
    iget p2, p0, Lx/o;->f:I

    .line 62
    .line 63
    if-nez p2, :cond_3

    .line 64
    .line 65
    iget-object p2, p1, Lw/e;->d:Lx/k;

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_3
    if-ne p2, v1, :cond_4

    .line 69
    .line 70
    iget-object p2, p1, Lw/e;->e:Lx/m;

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_4
    move-object p2, v0

    .line 74
    :goto_3
    invoke-virtual {v2, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    iget p2, p0, Lx/o;->f:I

    .line 78
    .line 79
    invoke-virtual {p1, p2}, Lw/e;->l(I)Lw/e;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    goto :goto_2

    .line 84
    :cond_5
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    const/4 p2, 0x0

    .line 89
    :cond_6
    :goto_4
    if-ge p2, p1, :cond_8

    .line 90
    .line 91
    invoke-virtual {v2, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    add-int/lit8 p2, p2, 0x1

    .line 96
    .line 97
    check-cast v0, Lx/o;

    .line 98
    .line 99
    iget v3, p0, Lx/o;->f:I

    .line 100
    .line 101
    if-nez v3, :cond_7

    .line 102
    .line 103
    iget-object v0, v0, Lx/o;->b:Lw/e;

    .line 104
    .line 105
    iput-object p0, v0, Lw/e;->b:Lx/c;

    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_7
    if-ne v3, v1, :cond_6

    .line 109
    .line 110
    iget-object v0, v0, Lx/o;->b:Lw/e;

    .line 111
    .line 112
    iput-object p0, v0, Lw/e;->c:Lx/c;

    .line 113
    .line 114
    goto :goto_4

    .line 115
    :cond_8
    iget p1, p0, Lx/o;->f:I

    .line 116
    .line 117
    if-nez p1, :cond_9

    .line 118
    .line 119
    iget-object p1, p0, Lx/o;->b:Lw/e;

    .line 120
    .line 121
    iget-object p1, p1, Lw/e;->U:Lw/e;

    .line 122
    .line 123
    check-cast p1, Lw/f;

    .line 124
    .line 125
    iget-boolean p1, p1, Lw/f;->y0:Z

    .line 126
    .line 127
    if-eqz p1, :cond_9

    .line 128
    .line 129
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 130
    .line 131
    .line 132
    move-result p1

    .line 133
    if-le p1, v1, :cond_9

    .line 134
    .line 135
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 136
    .line 137
    .line 138
    move-result p1

    .line 139
    sub-int/2addr p1, v1

    .line 140
    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    check-cast p1, Lx/o;

    .line 145
    .line 146
    iget-object p1, p1, Lx/o;->b:Lw/e;

    .line 147
    .line 148
    iput-object p1, p0, Lx/o;->b:Lw/e;

    .line 149
    .line 150
    :cond_9
    iget p1, p0, Lx/o;->f:I

    .line 151
    .line 152
    if-nez p1, :cond_a

    .line 153
    .line 154
    iget-object p1, p0, Lx/o;->b:Lw/e;

    .line 155
    .line 156
    iget p1, p1, Lw/e;->k0:I

    .line 157
    .line 158
    goto :goto_5

    .line 159
    :cond_a
    iget-object p1, p0, Lx/o;->b:Lw/e;

    .line 160
    .line 161
    iget p1, p1, Lw/e;->l0:I

    .line 162
    .line 163
    :goto_5
    iput p1, p0, Lx/c;->l:I

    .line 164
    .line 165
    return-void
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


# virtual methods
.method public final a(Lx/d;)V
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lx/o;->h:Lx/f;

    .line 4
    .line 5
    iget-boolean v2, v1, Lx/f;->j:Z

    .line 6
    .line 7
    if-eqz v2, :cond_57

    .line 8
    .line 9
    iget-object v2, v0, Lx/o;->i:Lx/f;

    .line 10
    .line 11
    iget-boolean v3, v2, Lx/f;->j:Z

    .line 12
    .line 13
    if-nez v3, :cond_0

    .line 14
    .line 15
    goto/16 :goto_33

    .line 16
    .line 17
    :cond_0
    iget-object v3, v0, Lx/o;->b:Lw/e;

    .line 18
    .line 19
    iget-object v3, v3, Lw/e;->U:Lw/e;

    .line 20
    .line 21
    instance-of v4, v3, Lw/f;

    .line 22
    .line 23
    if-eqz v4, :cond_1

    .line 24
    .line 25
    check-cast v3, Lw/f;

    .line 26
    .line 27
    iget-boolean v3, v3, Lw/f;->y0:Z

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v3, 0x0

    .line 31
    :goto_0
    iget v4, v2, Lx/f;->g:I

    .line 32
    .line 33
    iget v6, v1, Lx/f;->g:I

    .line 34
    .line 35
    sub-int/2addr v4, v6

    .line 36
    iget-object v6, v0, Lx/c;->k:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 39
    .line 40
    .line 41
    move-result v7

    .line 42
    const/4 v8, 0x0

    .line 43
    :goto_1
    const/4 v9, -0x1

    .line 44
    const/16 v10, 0x8

    .line 45
    .line 46
    if-ge v8, v7, :cond_2

    .line 47
    .line 48
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v11

    .line 52
    check-cast v11, Lx/o;

    .line 53
    .line 54
    iget-object v11, v11, Lx/o;->b:Lw/e;

    .line 55
    .line 56
    iget v11, v11, Lw/e;->h0:I

    .line 57
    .line 58
    if-ne v11, v10, :cond_3

    .line 59
    .line 60
    add-int/lit8 v8, v8, 0x1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    const/4 v8, -0x1

    .line 64
    :cond_3
    add-int/lit8 v11, v7, -0x1

    .line 65
    .line 66
    move v12, v11

    .line 67
    :goto_2
    if-ltz v12, :cond_5

    .line 68
    .line 69
    invoke-virtual {v6, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v13

    .line 73
    check-cast v13, Lx/o;

    .line 74
    .line 75
    iget-object v13, v13, Lx/o;->b:Lw/e;

    .line 76
    .line 77
    iget v13, v13, Lw/e;->h0:I

    .line 78
    .line 79
    if-ne v13, v10, :cond_4

    .line 80
    .line 81
    add-int/lit8 v12, v12, -0x1

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_4
    move v9, v12

    .line 85
    :cond_5
    const/4 v12, 0x0

    .line 86
    :goto_3
    sget-object v13, Lw/d;->m:Lw/d;

    .line 87
    .line 88
    const/16 p1, 0x0

    .line 89
    .line 90
    const/4 v15, 0x2

    .line 91
    if-ge v12, v15, :cond_14

    .line 92
    .line 93
    const/4 v5, 0x0

    .line 94
    const/4 v15, 0x0

    .line 95
    const/16 v18, 0x0

    .line 96
    .line 97
    const/16 v19, 0x0

    .line 98
    .line 99
    const/16 v20, 0x0

    .line 100
    .line 101
    :goto_4
    if-ge v5, v7, :cond_11

    .line 102
    .line 103
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v21

    .line 107
    move-object/from16 v14, v21

    .line 108
    .line 109
    check-cast v14, Lx/o;

    .line 110
    .line 111
    iget-object v10, v14, Lx/o;->b:Lw/e;

    .line 112
    .line 113
    move/from16 v23, v3

    .line 114
    .line 115
    iget v3, v10, Lw/e;->h0:I

    .line 116
    .line 117
    move/from16 v24, v12

    .line 118
    .line 119
    const/16 v12, 0x8

    .line 120
    .line 121
    if-ne v3, v12, :cond_6

    .line 122
    .line 123
    goto/16 :goto_a

    .line 124
    .line 125
    :cond_6
    add-int/lit8 v19, v19, 0x1

    .line 126
    .line 127
    if-lez v5, :cond_7

    .line 128
    .line 129
    if-lt v5, v8, :cond_7

    .line 130
    .line 131
    iget-object v3, v14, Lx/o;->h:Lx/f;

    .line 132
    .line 133
    iget v3, v3, Lx/f;->f:I

    .line 134
    .line 135
    add-int/2addr v15, v3

    .line 136
    :cond_7
    iget-object v3, v14, Lx/o;->e:Lx/g;

    .line 137
    .line 138
    iget v12, v3, Lx/f;->g:I

    .line 139
    .line 140
    move/from16 v25, v12

    .line 141
    .line 142
    iget-object v12, v14, Lx/o;->d:Lw/d;

    .line 143
    .line 144
    if-eq v12, v13, :cond_8

    .line 145
    .line 146
    const/4 v12, 0x1

    .line 147
    goto :goto_5

    .line 148
    :cond_8
    const/4 v12, 0x0

    .line 149
    :goto_5
    if-eqz v12, :cond_b

    .line 150
    .line 151
    iget v3, v0, Lx/o;->f:I

    .line 152
    .line 153
    move/from16 v26, v12

    .line 154
    .line 155
    if-nez v3, :cond_9

    .line 156
    .line 157
    iget-object v12, v10, Lw/e;->d:Lx/k;

    .line 158
    .line 159
    iget-object v12, v12, Lx/o;->e:Lx/g;

    .line 160
    .line 161
    iget-boolean v12, v12, Lx/f;->j:Z

    .line 162
    .line 163
    if-nez v12, :cond_9

    .line 164
    .line 165
    goto/16 :goto_33

    .line 166
    .line 167
    :cond_9
    const/4 v12, 0x1

    .line 168
    if-ne v3, v12, :cond_a

    .line 169
    .line 170
    iget-object v3, v10, Lw/e;->e:Lx/m;

    .line 171
    .line 172
    iget-object v3, v3, Lx/o;->e:Lx/g;

    .line 173
    .line 174
    iget-boolean v3, v3, Lx/f;->j:Z

    .line 175
    .line 176
    if-nez v3, :cond_a

    .line 177
    .line 178
    goto/16 :goto_33

    .line 179
    .line 180
    :cond_a
    move/from16 v27, v15

    .line 181
    .line 182
    goto :goto_7

    .line 183
    :cond_b
    move/from16 v26, v12

    .line 184
    .line 185
    move/from16 v27, v15

    .line 186
    .line 187
    const/4 v12, 0x1

    .line 188
    iget v15, v14, Lx/o;->a:I

    .line 189
    .line 190
    if-ne v15, v12, :cond_c

    .line 191
    .line 192
    if-nez v24, :cond_c

    .line 193
    .line 194
    iget v12, v3, Lx/g;->m:I

    .line 195
    .line 196
    add-int/lit8 v18, v18, 0x1

    .line 197
    .line 198
    :goto_6
    const/16 v26, 0x1

    .line 199
    .line 200
    goto :goto_8

    .line 201
    :cond_c
    iget-boolean v3, v3, Lx/f;->j:Z

    .line 202
    .line 203
    if-eqz v3, :cond_d

    .line 204
    .line 205
    move/from16 v12, v25

    .line 206
    .line 207
    goto :goto_6

    .line 208
    :cond_d
    :goto_7
    move/from16 v12, v25

    .line 209
    .line 210
    :goto_8
    if-nez v26, :cond_f

    .line 211
    .line 212
    add-int/lit8 v18, v18, 0x1

    .line 213
    .line 214
    iget-object v3, v10, Lw/e;->m0:[F

    .line 215
    .line 216
    iget v10, v0, Lx/o;->f:I

    .line 217
    .line 218
    aget v3, v3, v10

    .line 219
    .line 220
    cmpl-float v10, v3, p1

    .line 221
    .line 222
    if-ltz v10, :cond_e

    .line 223
    .line 224
    add-float v20, v20, v3

    .line 225
    .line 226
    :cond_e
    move/from16 v15, v27

    .line 227
    .line 228
    goto :goto_9

    .line 229
    :cond_f
    add-int v15, v27, v12

    .line 230
    .line 231
    :goto_9
    if-ge v5, v11, :cond_10

    .line 232
    .line 233
    if-ge v5, v9, :cond_10

    .line 234
    .line 235
    iget-object v3, v14, Lx/o;->i:Lx/f;

    .line 236
    .line 237
    iget v3, v3, Lx/f;->f:I

    .line 238
    .line 239
    neg-int v3, v3

    .line 240
    add-int/2addr v15, v3

    .line 241
    :cond_10
    :goto_a
    add-int/lit8 v5, v5, 0x1

    .line 242
    .line 243
    move/from16 v3, v23

    .line 244
    .line 245
    move/from16 v12, v24

    .line 246
    .line 247
    const/16 v10, 0x8

    .line 248
    .line 249
    goto/16 :goto_4

    .line 250
    .line 251
    :cond_11
    move/from16 v23, v3

    .line 252
    .line 253
    move/from16 v24, v12

    .line 254
    .line 255
    if-lt v15, v4, :cond_13

    .line 256
    .line 257
    if-nez v18, :cond_12

    .line 258
    .line 259
    goto :goto_b

    .line 260
    :cond_12
    add-int/lit8 v12, v24, 0x1

    .line 261
    .line 262
    move/from16 v3, v23

    .line 263
    .line 264
    const/16 v10, 0x8

    .line 265
    .line 266
    goto/16 :goto_3

    .line 267
    .line 268
    :cond_13
    :goto_b
    move/from16 v3, v18

    .line 269
    .line 270
    move/from16 v5, v19

    .line 271
    .line 272
    goto :goto_c

    .line 273
    :cond_14
    move/from16 v23, v3

    .line 274
    .line 275
    const/4 v3, 0x0

    .line 276
    const/4 v5, 0x0

    .line 277
    const/4 v15, 0x0

    .line 278
    const/16 v20, 0x0

    .line 279
    .line 280
    :goto_c
    iget v1, v1, Lx/f;->g:I

    .line 281
    .line 282
    if-eqz v23, :cond_15

    .line 283
    .line 284
    iget v1, v2, Lx/f;->g:I

    .line 285
    .line 286
    :cond_15
    const/high16 v2, 0x3f000000    # 0.5f

    .line 287
    .line 288
    if-le v15, v4, :cond_17

    .line 289
    .line 290
    const/high16 v10, 0x40000000    # 2.0f

    .line 291
    .line 292
    if-eqz v23, :cond_16

    .line 293
    .line 294
    sub-int v12, v15, v4

    .line 295
    .line 296
    int-to-float v12, v12

    .line 297
    div-float/2addr v12, v10

    .line 298
    add-float/2addr v12, v2

    .line 299
    float-to-int v10, v12

    .line 300
    add-int/2addr v1, v10

    .line 301
    goto :goto_d

    .line 302
    :cond_16
    sub-int v12, v15, v4

    .line 303
    .line 304
    int-to-float v12, v12

    .line 305
    div-float/2addr v12, v10

    .line 306
    add-float/2addr v12, v2

    .line 307
    float-to-int v10, v12

    .line 308
    sub-int/2addr v1, v10

    .line 309
    :cond_17
    :goto_d
    if-lez v3, :cond_26

    .line 310
    .line 311
    sub-int v10, v4, v15

    .line 312
    .line 313
    int-to-float v10, v10

    .line 314
    int-to-float v12, v3

    .line 315
    div-float v12, v10, v12

    .line 316
    .line 317
    add-float/2addr v12, v2

    .line 318
    float-to-int v12, v12

    .line 319
    const/4 v14, 0x0

    .line 320
    const/16 v18, 0x0

    .line 321
    .line 322
    :goto_e
    if-ge v14, v7, :cond_1f

    .line 323
    .line 324
    invoke-virtual {v6, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object v19

    .line 328
    const/high16 v24, 0x3f000000    # 0.5f

    .line 329
    .line 330
    move-object/from16 v2, v19

    .line 331
    .line 332
    check-cast v2, Lx/o;

    .line 333
    .line 334
    move/from16 v19, v1

    .line 335
    .line 336
    iget-object v1, v2, Lx/o;->b:Lw/e;

    .line 337
    .line 338
    move/from16 v25, v3

    .line 339
    .line 340
    iget v3, v1, Lw/e;->h0:I

    .line 341
    .line 342
    move/from16 v26, v10

    .line 343
    .line 344
    const/16 v10, 0x8

    .line 345
    .line 346
    if-ne v3, v10, :cond_19

    .line 347
    .line 348
    :cond_18
    move/from16 v27, v12

    .line 349
    .line 350
    move/from16 v28, v14

    .line 351
    .line 352
    goto :goto_12

    .line 353
    :cond_19
    iget-object v3, v2, Lx/o;->d:Lw/d;

    .line 354
    .line 355
    if-ne v3, v13, :cond_18

    .line 356
    .line 357
    iget-object v3, v2, Lx/o;->e:Lx/g;

    .line 358
    .line 359
    iget-boolean v10, v3, Lx/f;->j:Z

    .line 360
    .line 361
    if-nez v10, :cond_18

    .line 362
    .line 363
    cmpl-float v10, v20, p1

    .line 364
    .line 365
    if-lez v10, :cond_1a

    .line 366
    .line 367
    iget-object v10, v1, Lw/e;->m0:[F

    .line 368
    .line 369
    move-object/from16 v27, v10

    .line 370
    .line 371
    iget v10, v0, Lx/o;->f:I

    .line 372
    .line 373
    aget v10, v27, v10

    .line 374
    .line 375
    mul-float v10, v10, v26

    .line 376
    .line 377
    div-float v10, v10, v20

    .line 378
    .line 379
    add-float v10, v10, v24

    .line 380
    .line 381
    float-to-int v10, v10

    .line 382
    move/from16 v27, v12

    .line 383
    .line 384
    goto :goto_f

    .line 385
    :cond_1a
    move v10, v12

    .line 386
    move/from16 v27, v10

    .line 387
    .line 388
    :goto_f
    iget v12, v0, Lx/o;->f:I

    .line 389
    .line 390
    if-nez v12, :cond_1b

    .line 391
    .line 392
    iget v12, v1, Lw/e;->v:I

    .line 393
    .line 394
    iget v1, v1, Lw/e;->u:I

    .line 395
    .line 396
    goto :goto_10

    .line 397
    :cond_1b
    iget v12, v1, Lw/e;->y:I

    .line 398
    .line 399
    iget v1, v1, Lw/e;->x:I

    .line 400
    .line 401
    :goto_10
    iget v2, v2, Lx/o;->a:I

    .line 402
    .line 403
    move/from16 v28, v14

    .line 404
    .line 405
    const/4 v14, 0x1

    .line 406
    if-ne v2, v14, :cond_1c

    .line 407
    .line 408
    iget v2, v3, Lx/g;->m:I

    .line 409
    .line 410
    invoke-static {v10, v2}, Ljava/lang/Math;->min(II)I

    .line 411
    .line 412
    .line 413
    move-result v2

    .line 414
    goto :goto_11

    .line 415
    :cond_1c
    move v2, v10

    .line 416
    :goto_11
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 417
    .line 418
    .line 419
    move-result v1

    .line 420
    if-lez v12, :cond_1d

    .line 421
    .line 422
    invoke-static {v12, v1}, Ljava/lang/Math;->min(II)I

    .line 423
    .line 424
    .line 425
    move-result v1

    .line 426
    :cond_1d
    if-eq v1, v10, :cond_1e

    .line 427
    .line 428
    add-int/lit8 v18, v18, 0x1

    .line 429
    .line 430
    move v10, v1

    .line 431
    :cond_1e
    invoke-virtual {v3, v10}, Lx/g;->d(I)V

    .line 432
    .line 433
    .line 434
    :goto_12
    add-int/lit8 v14, v28, 0x1

    .line 435
    .line 436
    move/from16 v1, v19

    .line 437
    .line 438
    move/from16 v3, v25

    .line 439
    .line 440
    move/from16 v10, v26

    .line 441
    .line 442
    move/from16 v12, v27

    .line 443
    .line 444
    const/high16 v2, 0x3f000000    # 0.5f

    .line 445
    .line 446
    goto :goto_e

    .line 447
    :cond_1f
    move/from16 v19, v1

    .line 448
    .line 449
    move/from16 v25, v3

    .line 450
    .line 451
    const/high16 v24, 0x3f000000    # 0.5f

    .line 452
    .line 453
    if-lez v18, :cond_23

    .line 454
    .line 455
    sub-int v3, v25, v18

    .line 456
    .line 457
    const/4 v1, 0x0

    .line 458
    const/4 v15, 0x0

    .line 459
    :goto_13
    if-ge v1, v7, :cond_24

    .line 460
    .line 461
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 462
    .line 463
    .line 464
    move-result-object v2

    .line 465
    check-cast v2, Lx/o;

    .line 466
    .line 467
    iget-object v10, v2, Lx/o;->b:Lw/e;

    .line 468
    .line 469
    iget v10, v10, Lw/e;->h0:I

    .line 470
    .line 471
    const/16 v12, 0x8

    .line 472
    .line 473
    if-ne v10, v12, :cond_20

    .line 474
    .line 475
    goto :goto_14

    .line 476
    :cond_20
    if-lez v1, :cond_21

    .line 477
    .line 478
    if-lt v1, v8, :cond_21

    .line 479
    .line 480
    iget-object v10, v2, Lx/o;->h:Lx/f;

    .line 481
    .line 482
    iget v10, v10, Lx/f;->f:I

    .line 483
    .line 484
    add-int/2addr v15, v10

    .line 485
    :cond_21
    iget-object v10, v2, Lx/o;->e:Lx/g;

    .line 486
    .line 487
    iget v10, v10, Lx/f;->g:I

    .line 488
    .line 489
    add-int/2addr v15, v10

    .line 490
    if-ge v1, v11, :cond_22

    .line 491
    .line 492
    if-ge v1, v9, :cond_22

    .line 493
    .line 494
    iget-object v2, v2, Lx/o;->i:Lx/f;

    .line 495
    .line 496
    iget v2, v2, Lx/f;->f:I

    .line 497
    .line 498
    neg-int v2, v2

    .line 499
    add-int/2addr v15, v2

    .line 500
    :cond_22
    :goto_14
    add-int/lit8 v1, v1, 0x1

    .line 501
    .line 502
    goto :goto_13

    .line 503
    :cond_23
    move/from16 v3, v25

    .line 504
    .line 505
    :cond_24
    iget v1, v0, Lx/c;->l:I

    .line 506
    .line 507
    const/4 v2, 0x2

    .line 508
    if-ne v1, v2, :cond_25

    .line 509
    .line 510
    if-nez v18, :cond_25

    .line 511
    .line 512
    const/4 v1, 0x0

    .line 513
    iput v1, v0, Lx/c;->l:I

    .line 514
    .line 515
    goto :goto_15

    .line 516
    :cond_25
    const/4 v1, 0x0

    .line 517
    goto :goto_15

    .line 518
    :cond_26
    move/from16 v19, v1

    .line 519
    .line 520
    move/from16 v25, v3

    .line 521
    .line 522
    const/4 v1, 0x0

    .line 523
    const/4 v2, 0x2

    .line 524
    const/high16 v24, 0x3f000000    # 0.5f

    .line 525
    .line 526
    :goto_15
    if-le v15, v4, :cond_27

    .line 527
    .line 528
    iput v2, v0, Lx/c;->l:I

    .line 529
    .line 530
    :cond_27
    if-lez v5, :cond_28

    .line 531
    .line 532
    if-nez v3, :cond_28

    .line 533
    .line 534
    if-ne v8, v9, :cond_28

    .line 535
    .line 536
    iput v2, v0, Lx/c;->l:I

    .line 537
    .line 538
    :cond_28
    iget v2, v0, Lx/c;->l:I

    .line 539
    .line 540
    const/4 v14, 0x1

    .line 541
    if-ne v2, v14, :cond_39

    .line 542
    .line 543
    if-le v5, v14, :cond_29

    .line 544
    .line 545
    sub-int/2addr v4, v15

    .line 546
    sub-int/2addr v5, v14

    .line 547
    div-int/2addr v4, v5

    .line 548
    goto :goto_16

    .line 549
    :cond_29
    if-ne v5, v14, :cond_2a

    .line 550
    .line 551
    sub-int/2addr v4, v15

    .line 552
    const/16 v17, 0x2

    .line 553
    .line 554
    div-int/lit8 v4, v4, 0x2

    .line 555
    .line 556
    goto :goto_16

    .line 557
    :cond_2a
    const/4 v4, 0x0

    .line 558
    :goto_16
    if-lez v3, :cond_2b

    .line 559
    .line 560
    const/4 v4, 0x0

    .line 561
    :cond_2b
    move/from16 v1, v19

    .line 562
    .line 563
    const/4 v5, 0x0

    .line 564
    :goto_17
    if-ge v5, v7, :cond_57

    .line 565
    .line 566
    if-eqz v23, :cond_2c

    .line 567
    .line 568
    add-int/lit8 v2, v5, 0x1

    .line 569
    .line 570
    sub-int v2, v7, v2

    .line 571
    .line 572
    goto :goto_18

    .line 573
    :cond_2c
    move v2, v5

    .line 574
    :goto_18
    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 575
    .line 576
    .line 577
    move-result-object v2

    .line 578
    check-cast v2, Lx/o;

    .line 579
    .line 580
    iget-object v3, v2, Lx/o;->b:Lw/e;

    .line 581
    .line 582
    iget v3, v3, Lw/e;->h0:I

    .line 583
    .line 584
    iget-object v10, v2, Lx/o;->i:Lx/f;

    .line 585
    .line 586
    iget-object v12, v2, Lx/o;->h:Lx/f;

    .line 587
    .line 588
    const/16 v14, 0x8

    .line 589
    .line 590
    if-ne v3, v14, :cond_2d

    .line 591
    .line 592
    invoke-virtual {v12, v1}, Lx/f;->d(I)V

    .line 593
    .line 594
    .line 595
    invoke-virtual {v10, v1}, Lx/f;->d(I)V

    .line 596
    .line 597
    .line 598
    goto :goto_20

    .line 599
    :cond_2d
    if-lez v5, :cond_2f

    .line 600
    .line 601
    if-eqz v23, :cond_2e

    .line 602
    .line 603
    sub-int/2addr v1, v4

    .line 604
    goto :goto_19

    .line 605
    :cond_2e
    add-int/2addr v1, v4

    .line 606
    :cond_2f
    :goto_19
    if-lez v5, :cond_31

    .line 607
    .line 608
    if-lt v5, v8, :cond_31

    .line 609
    .line 610
    if-eqz v23, :cond_30

    .line 611
    .line 612
    iget v3, v12, Lx/f;->f:I

    .line 613
    .line 614
    sub-int/2addr v1, v3

    .line 615
    goto :goto_1a

    .line 616
    :cond_30
    iget v3, v12, Lx/f;->f:I

    .line 617
    .line 618
    add-int/2addr v1, v3

    .line 619
    :cond_31
    :goto_1a
    if-eqz v23, :cond_32

    .line 620
    .line 621
    invoke-virtual {v10, v1}, Lx/f;->d(I)V

    .line 622
    .line 623
    .line 624
    goto :goto_1b

    .line 625
    :cond_32
    invoke-virtual {v12, v1}, Lx/f;->d(I)V

    .line 626
    .line 627
    .line 628
    :goto_1b
    iget-object v3, v2, Lx/o;->e:Lx/g;

    .line 629
    .line 630
    iget v14, v3, Lx/f;->g:I

    .line 631
    .line 632
    iget-object v15, v2, Lx/o;->d:Lw/d;

    .line 633
    .line 634
    if-ne v15, v13, :cond_33

    .line 635
    .line 636
    iget v15, v2, Lx/o;->a:I

    .line 637
    .line 638
    move/from16 v16, v1

    .line 639
    .line 640
    const/4 v1, 0x1

    .line 641
    if-ne v15, v1, :cond_34

    .line 642
    .line 643
    iget v14, v3, Lx/g;->m:I

    .line 644
    .line 645
    goto :goto_1c

    .line 646
    :cond_33
    move/from16 v16, v1

    .line 647
    .line 648
    :cond_34
    :goto_1c
    if-eqz v23, :cond_35

    .line 649
    .line 650
    sub-int v1, v16, v14

    .line 651
    .line 652
    goto :goto_1d

    .line 653
    :cond_35
    add-int v1, v16, v14

    .line 654
    .line 655
    :goto_1d
    if-eqz v23, :cond_36

    .line 656
    .line 657
    invoke-virtual {v12, v1}, Lx/f;->d(I)V

    .line 658
    .line 659
    .line 660
    :goto_1e
    const/4 v14, 0x1

    .line 661
    goto :goto_1f

    .line 662
    :cond_36
    invoke-virtual {v10, v1}, Lx/f;->d(I)V

    .line 663
    .line 664
    .line 665
    goto :goto_1e

    .line 666
    :goto_1f
    iput-boolean v14, v2, Lx/o;->g:Z

    .line 667
    .line 668
    if-ge v5, v11, :cond_38

    .line 669
    .line 670
    if-ge v5, v9, :cond_38

    .line 671
    .line 672
    if-eqz v23, :cond_37

    .line 673
    .line 674
    iget v2, v10, Lx/f;->f:I

    .line 675
    .line 676
    neg-int v2, v2

    .line 677
    sub-int/2addr v1, v2

    .line 678
    goto :goto_20

    .line 679
    :cond_37
    iget v2, v10, Lx/f;->f:I

    .line 680
    .line 681
    neg-int v2, v2

    .line 682
    add-int/2addr v1, v2

    .line 683
    :cond_38
    :goto_20
    add-int/lit8 v5, v5, 0x1

    .line 684
    .line 685
    goto :goto_17

    .line 686
    :cond_39
    if-nez v2, :cond_46

    .line 687
    .line 688
    sub-int/2addr v4, v15

    .line 689
    const/16 v22, 0x1

    .line 690
    .line 691
    add-int/lit8 v5, v5, 0x1

    .line 692
    .line 693
    div-int/2addr v4, v5

    .line 694
    if-lez v3, :cond_3a

    .line 695
    .line 696
    const/4 v4, 0x0

    .line 697
    :cond_3a
    move/from16 v1, v19

    .line 698
    .line 699
    const/4 v5, 0x0

    .line 700
    :goto_21
    if-ge v5, v7, :cond_57

    .line 701
    .line 702
    if-eqz v23, :cond_3b

    .line 703
    .line 704
    add-int/lit8 v2, v5, 0x1

    .line 705
    .line 706
    sub-int v2, v7, v2

    .line 707
    .line 708
    goto :goto_22

    .line 709
    :cond_3b
    move v2, v5

    .line 710
    :goto_22
    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 711
    .line 712
    .line 713
    move-result-object v2

    .line 714
    check-cast v2, Lx/o;

    .line 715
    .line 716
    iget-object v3, v2, Lx/o;->b:Lw/e;

    .line 717
    .line 718
    iget v3, v3, Lw/e;->h0:I

    .line 719
    .line 720
    iget-object v10, v2, Lx/o;->i:Lx/f;

    .line 721
    .line 722
    iget-object v12, v2, Lx/o;->h:Lx/f;

    .line 723
    .line 724
    const/16 v14, 0x8

    .line 725
    .line 726
    if-ne v3, v14, :cond_3c

    .line 727
    .line 728
    invoke-virtual {v12, v1}, Lx/f;->d(I)V

    .line 729
    .line 730
    .line 731
    invoke-virtual {v10, v1}, Lx/f;->d(I)V

    .line 732
    .line 733
    .line 734
    goto :goto_28

    .line 735
    :cond_3c
    if-eqz v23, :cond_3d

    .line 736
    .line 737
    sub-int/2addr v1, v4

    .line 738
    goto :goto_23

    .line 739
    :cond_3d
    add-int/2addr v1, v4

    .line 740
    :goto_23
    if-lez v5, :cond_3f

    .line 741
    .line 742
    if-lt v5, v8, :cond_3f

    .line 743
    .line 744
    if-eqz v23, :cond_3e

    .line 745
    .line 746
    iget v3, v12, Lx/f;->f:I

    .line 747
    .line 748
    sub-int/2addr v1, v3

    .line 749
    goto :goto_24

    .line 750
    :cond_3e
    iget v3, v12, Lx/f;->f:I

    .line 751
    .line 752
    add-int/2addr v1, v3

    .line 753
    :cond_3f
    :goto_24
    if-eqz v23, :cond_40

    .line 754
    .line 755
    invoke-virtual {v10, v1}, Lx/f;->d(I)V

    .line 756
    .line 757
    .line 758
    goto :goto_25

    .line 759
    :cond_40
    invoke-virtual {v12, v1}, Lx/f;->d(I)V

    .line 760
    .line 761
    .line 762
    :goto_25
    iget-object v3, v2, Lx/o;->e:Lx/g;

    .line 763
    .line 764
    iget v14, v3, Lx/f;->g:I

    .line 765
    .line 766
    iget-object v15, v2, Lx/o;->d:Lw/d;

    .line 767
    .line 768
    if-ne v15, v13, :cond_41

    .line 769
    .line 770
    iget v2, v2, Lx/o;->a:I

    .line 771
    .line 772
    const/4 v15, 0x1

    .line 773
    if-ne v2, v15, :cond_41

    .line 774
    .line 775
    iget v2, v3, Lx/g;->m:I

    .line 776
    .line 777
    invoke-static {v14, v2}, Ljava/lang/Math;->min(II)I

    .line 778
    .line 779
    .line 780
    move-result v14

    .line 781
    :cond_41
    if-eqz v23, :cond_42

    .line 782
    .line 783
    sub-int/2addr v1, v14

    .line 784
    goto :goto_26

    .line 785
    :cond_42
    add-int/2addr v1, v14

    .line 786
    :goto_26
    if-eqz v23, :cond_43

    .line 787
    .line 788
    invoke-virtual {v12, v1}, Lx/f;->d(I)V

    .line 789
    .line 790
    .line 791
    goto :goto_27

    .line 792
    :cond_43
    invoke-virtual {v10, v1}, Lx/f;->d(I)V

    .line 793
    .line 794
    .line 795
    :goto_27
    if-ge v5, v11, :cond_45

    .line 796
    .line 797
    if-ge v5, v9, :cond_45

    .line 798
    .line 799
    if-eqz v23, :cond_44

    .line 800
    .line 801
    iget v2, v10, Lx/f;->f:I

    .line 802
    .line 803
    neg-int v2, v2

    .line 804
    sub-int/2addr v1, v2

    .line 805
    goto :goto_28

    .line 806
    :cond_44
    iget v2, v10, Lx/f;->f:I

    .line 807
    .line 808
    neg-int v2, v2

    .line 809
    add-int/2addr v1, v2

    .line 810
    :cond_45
    :goto_28
    add-int/lit8 v5, v5, 0x1

    .line 811
    .line 812
    goto :goto_21

    .line 813
    :cond_46
    const/4 v5, 0x2

    .line 814
    if-ne v2, v5, :cond_57

    .line 815
    .line 816
    iget v2, v0, Lx/o;->f:I

    .line 817
    .line 818
    if-nez v2, :cond_47

    .line 819
    .line 820
    iget-object v2, v0, Lx/o;->b:Lw/e;

    .line 821
    .line 822
    iget v2, v2, Lw/e;->e0:F

    .line 823
    .line 824
    goto :goto_29

    .line 825
    :cond_47
    iget-object v2, v0, Lx/o;->b:Lw/e;

    .line 826
    .line 827
    iget v2, v2, Lw/e;->f0:F

    .line 828
    .line 829
    :goto_29
    if-eqz v23, :cond_48

    .line 830
    .line 831
    const/high16 v5, 0x3f800000    # 1.0f

    .line 832
    .line 833
    sub-float v2, v5, v2

    .line 834
    .line 835
    :cond_48
    sub-int/2addr v4, v15

    .line 836
    int-to-float v4, v4

    .line 837
    mul-float v4, v4, v2

    .line 838
    .line 839
    add-float v4, v4, v24

    .line 840
    .line 841
    float-to-int v2, v4

    .line 842
    if-ltz v2, :cond_49

    .line 843
    .line 844
    if-lez v3, :cond_4a

    .line 845
    .line 846
    :cond_49
    const/4 v2, 0x0

    .line 847
    :cond_4a
    if-eqz v23, :cond_4b

    .line 848
    .line 849
    sub-int v2, v19, v2

    .line 850
    .line 851
    goto :goto_2a

    .line 852
    :cond_4b
    add-int v2, v19, v2

    .line 853
    .line 854
    :goto_2a
    const/4 v5, 0x0

    .line 855
    :goto_2b
    if-ge v5, v7, :cond_57

    .line 856
    .line 857
    if-eqz v23, :cond_4c

    .line 858
    .line 859
    add-int/lit8 v1, v5, 0x1

    .line 860
    .line 861
    sub-int v1, v7, v1

    .line 862
    .line 863
    goto :goto_2c

    .line 864
    :cond_4c
    move v1, v5

    .line 865
    :goto_2c
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 866
    .line 867
    .line 868
    move-result-object v1

    .line 869
    check-cast v1, Lx/o;

    .line 870
    .line 871
    iget-object v3, v1, Lx/o;->b:Lw/e;

    .line 872
    .line 873
    iget v3, v3, Lw/e;->h0:I

    .line 874
    .line 875
    iget-object v4, v1, Lx/o;->i:Lx/f;

    .line 876
    .line 877
    iget-object v10, v1, Lx/o;->h:Lx/f;

    .line 878
    .line 879
    const/16 v14, 0x8

    .line 880
    .line 881
    if-ne v3, v14, :cond_4d

    .line 882
    .line 883
    invoke-virtual {v10, v2}, Lx/f;->d(I)V

    .line 884
    .line 885
    .line 886
    invoke-virtual {v4, v2}, Lx/f;->d(I)V

    .line 887
    .line 888
    .line 889
    const/4 v15, 0x1

    .line 890
    goto :goto_32

    .line 891
    :cond_4d
    if-lez v5, :cond_4f

    .line 892
    .line 893
    if-lt v5, v8, :cond_4f

    .line 894
    .line 895
    if-eqz v23, :cond_4e

    .line 896
    .line 897
    iget v3, v10, Lx/f;->f:I

    .line 898
    .line 899
    sub-int/2addr v2, v3

    .line 900
    goto :goto_2d

    .line 901
    :cond_4e
    iget v3, v10, Lx/f;->f:I

    .line 902
    .line 903
    add-int/2addr v2, v3

    .line 904
    :cond_4f
    :goto_2d
    if-eqz v23, :cond_50

    .line 905
    .line 906
    invoke-virtual {v4, v2}, Lx/f;->d(I)V

    .line 907
    .line 908
    .line 909
    goto :goto_2e

    .line 910
    :cond_50
    invoke-virtual {v10, v2}, Lx/f;->d(I)V

    .line 911
    .line 912
    .line 913
    :goto_2e
    iget-object v3, v1, Lx/o;->e:Lx/g;

    .line 914
    .line 915
    iget v12, v3, Lx/f;->g:I

    .line 916
    .line 917
    iget-object v15, v1, Lx/o;->d:Lw/d;

    .line 918
    .line 919
    if-ne v15, v13, :cond_51

    .line 920
    .line 921
    iget v1, v1, Lx/o;->a:I

    .line 922
    .line 923
    const/4 v15, 0x1

    .line 924
    if-ne v1, v15, :cond_52

    .line 925
    .line 926
    iget v12, v3, Lx/g;->m:I

    .line 927
    .line 928
    goto :goto_2f

    .line 929
    :cond_51
    const/4 v15, 0x1

    .line 930
    :cond_52
    :goto_2f
    if-eqz v23, :cond_53

    .line 931
    .line 932
    sub-int/2addr v2, v12

    .line 933
    goto :goto_30

    .line 934
    :cond_53
    add-int/2addr v2, v12

    .line 935
    :goto_30
    if-eqz v23, :cond_54

    .line 936
    .line 937
    invoke-virtual {v10, v2}, Lx/f;->d(I)V

    .line 938
    .line 939
    .line 940
    goto :goto_31

    .line 941
    :cond_54
    invoke-virtual {v4, v2}, Lx/f;->d(I)V

    .line 942
    .line 943
    .line 944
    :goto_31
    if-ge v5, v11, :cond_56

    .line 945
    .line 946
    if-ge v5, v9, :cond_56

    .line 947
    .line 948
    if-eqz v23, :cond_55

    .line 949
    .line 950
    iget v1, v4, Lx/f;->f:I

    .line 951
    .line 952
    neg-int v1, v1

    .line 953
    sub-int/2addr v2, v1

    .line 954
    goto :goto_32

    .line 955
    :cond_55
    iget v1, v4, Lx/f;->f:I

    .line 956
    .line 957
    neg-int v1, v1

    .line 958
    add-int/2addr v2, v1

    .line 959
    :cond_56
    :goto_32
    add-int/lit8 v5, v5, 0x1

    .line 960
    .line 961
    goto :goto_2b

    .line 962
    :cond_57
    :goto_33
    return-void
.end method

.method public final d()V
    .locals 7

    .line 1
    iget-object v0, p0, Lx/c;->k:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    :goto_0
    if-ge v3, v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    add-int/lit8 v3, v3, 0x1

    .line 16
    .line 17
    check-cast v4, Lx/o;

    .line 18
    .line 19
    invoke-virtual {v4}, Lx/o;->d()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/4 v3, 0x1

    .line 28
    if-ge v1, v3, :cond_1

    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    check-cast v4, Lx/o;

    .line 36
    .line 37
    iget-object v4, v4, Lx/o;->b:Lw/e;

    .line 38
    .line 39
    sub-int/2addr v1, v3

    .line 40
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Lx/o;

    .line 45
    .line 46
    iget-object v0, v0, Lx/o;->b:Lw/e;

    .line 47
    .line 48
    iget v1, p0, Lx/o;->f:I

    .line 49
    .line 50
    iget-object v5, p0, Lx/o;->i:Lx/f;

    .line 51
    .line 52
    iget-object v6, p0, Lx/o;->h:Lx/f;

    .line 53
    .line 54
    if-nez v1, :cond_5

    .line 55
    .line 56
    iget-object v1, v4, Lw/e;->I:Lw/c;

    .line 57
    .line 58
    iget-object v0, v0, Lw/e;->K:Lw/c;

    .line 59
    .line 60
    invoke-static {v1, v2}, Lx/o;->i(Lw/c;I)Lx/f;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {v1}, Lw/c;->e()I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    invoke-virtual {p0}, Lx/c;->m()Lw/e;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    if-eqz v4, :cond_2

    .line 73
    .line 74
    iget-object v1, v4, Lw/e;->I:Lw/c;

    .line 75
    .line 76
    invoke-virtual {v1}, Lw/c;->e()I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    :cond_2
    if-eqz v3, :cond_3

    .line 81
    .line 82
    invoke-static {v6, v3, v1}, Lx/o;->b(Lx/f;Lx/f;I)V

    .line 83
    .line 84
    .line 85
    :cond_3
    invoke-static {v0, v2}, Lx/o;->i(Lw/c;I)Lx/f;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v0}, Lw/c;->e()I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    invoke-virtual {p0}, Lx/c;->n()Lw/e;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    if-eqz v2, :cond_4

    .line 98
    .line 99
    iget-object v0, v2, Lw/e;->K:Lw/c;

    .line 100
    .line 101
    invoke-virtual {v0}, Lw/c;->e()I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    :cond_4
    if-eqz v1, :cond_9

    .line 106
    .line 107
    neg-int v0, v0

    .line 108
    invoke-static {v5, v1, v0}, Lx/o;->b(Lx/f;Lx/f;I)V

    .line 109
    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_5
    iget-object v1, v4, Lw/e;->J:Lw/c;

    .line 113
    .line 114
    iget-object v0, v0, Lw/e;->L:Lw/c;

    .line 115
    .line 116
    invoke-static {v1, v3}, Lx/o;->i(Lw/c;I)Lx/f;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    invoke-virtual {v1}, Lw/c;->e()I

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    invoke-virtual {p0}, Lx/c;->m()Lw/e;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    if-eqz v4, :cond_6

    .line 129
    .line 130
    iget-object v1, v4, Lw/e;->J:Lw/c;

    .line 131
    .line 132
    invoke-virtual {v1}, Lw/c;->e()I

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    :cond_6
    if-eqz v2, :cond_7

    .line 137
    .line 138
    invoke-static {v6, v2, v1}, Lx/o;->b(Lx/f;Lx/f;I)V

    .line 139
    .line 140
    .line 141
    :cond_7
    invoke-static {v0, v3}, Lx/o;->i(Lw/c;I)Lx/f;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-virtual {v0}, Lw/c;->e()I

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    invoke-virtual {p0}, Lx/c;->n()Lw/e;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    if-eqz v2, :cond_8

    .line 154
    .line 155
    iget-object v0, v2, Lw/e;->L:Lw/c;

    .line 156
    .line 157
    invoke-virtual {v0}, Lw/c;->e()I

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    :cond_8
    if-eqz v1, :cond_9

    .line 162
    .line 163
    neg-int v0, v0

    .line 164
    invoke-static {v5, v1, v0}, Lx/o;->b(Lx/f;Lx/f;I)V

    .line 165
    .line 166
    .line 167
    :cond_9
    :goto_1
    iput-object p0, v6, Lx/f;->a:Lx/o;

    .line 168
    .line 169
    iput-object p0, v5, Lx/f;->a:Lx/o;

    .line 170
    .line 171
    return-void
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

.method public final e()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lx/c;->k:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    if-ge v0, v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Lx/o;

    .line 15
    .line 16
    invoke-virtual {v1}, Lx/o;->e()V

    .line 17
    .line 18
    .line 19
    add-int/lit8 v0, v0, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-void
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

.method public final f()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lx/o;->c:Lx/l;

    .line 3
    .line 4
    iget-object v0, p0, Lx/c;->k:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ge v2, v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    add-int/lit8 v2, v2, 0x1

    .line 18
    .line 19
    check-cast v3, Lx/o;

    .line 20
    .line 21
    invoke-virtual {v3}, Lx/o;->f()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final j()J
    .locals 8

    .line 1
    iget-object v0, p0, Lx/c;->k:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    :goto_0
    if-ge v4, v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v5

    .line 16
    check-cast v5, Lx/o;

    .line 17
    .line 18
    iget-object v6, v5, Lx/o;->h:Lx/f;

    .line 19
    .line 20
    iget v6, v6, Lx/f;->f:I

    .line 21
    .line 22
    int-to-long v6, v6

    .line 23
    add-long/2addr v2, v6

    .line 24
    invoke-virtual {v5}, Lx/o;->j()J

    .line 25
    .line 26
    .line 27
    move-result-wide v6

    .line 28
    add-long/2addr v6, v2

    .line 29
    iget-object v2, v5, Lx/o;->i:Lx/f;

    .line 30
    .line 31
    iget v2, v2, Lx/f;->f:I

    .line 32
    .line 33
    int-to-long v2, v2

    .line 34
    add-long/2addr v2, v6

    .line 35
    add-int/lit8 v4, v4, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    return-wide v2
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

.method public final k()Z
    .locals 5

    .line 1
    iget-object v0, p0, Lx/c;->k:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    :goto_0
    if-ge v3, v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    check-cast v4, Lx/o;

    .line 16
    .line 17
    invoke-virtual {v4}, Lx/o;->k()Z

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-nez v4, :cond_0

    .line 22
    .line 23
    return v2

    .line 24
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v0, 0x1

    .line 28
    return v0
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final m()Lw/e;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lx/c;->k:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    if-ge v0, v2, :cond_1

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Lx/o;

    .line 15
    .line 16
    iget-object v1, v1, Lx/o;->b:Lw/e;

    .line 17
    .line 18
    iget v2, v1, Lw/e;->h0:I

    .line 19
    .line 20
    const/16 v3, 0x8

    .line 21
    .line 22
    if-eq v2, v3, :cond_0

    .line 23
    .line 24
    return-object v1

    .line 25
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 v0, 0x0

    .line 29
    return-object v0
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final n()Lw/e;
    .locals 5

    .line 1
    iget-object v0, p0, Lx/c;->k:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    add-int/lit8 v1, v1, -0x1

    .line 8
    .line 9
    :goto_0
    if-ltz v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    check-cast v2, Lx/o;

    .line 16
    .line 17
    iget-object v2, v2, Lx/o;->b:Lw/e;

    .line 18
    .line 19
    iget v3, v2, Lw/e;->h0:I

    .line 20
    .line 21
    const/16 v4, 0x8

    .line 22
    .line 23
    if-eq v3, v4, :cond_0

    .line 24
    .line 25
    return-object v2

    .line 26
    :cond_0
    add-int/lit8 v1, v1, -0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v0, 0x0

    .line 30
    return-object v0
    .line 31
    .line 32
    .line 33
.end method

.method public final toString()Ljava/lang/String;
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "ChainRun "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, Lx/o;->f:I

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    const-string v1, "horizontal : "

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-string v1, "vertical : "

    .line 16
    .line 17
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lx/c;->k:Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const/4 v3, 0x0

    .line 27
    :goto_1
    if-ge v3, v2, :cond_1

    .line 28
    .line 29
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    add-int/lit8 v3, v3, 0x1

    .line 34
    .line 35
    check-cast v4, Lx/o;

    .line 36
    .line 37
    const-string v5, "<"

    .line 38
    .line 39
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v4, "> "

    .line 46
    .line 47
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    return-object v0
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
