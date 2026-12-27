.class public final Lcom/anagh/openliquid/internal/x2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final A:F

.field public static final B:F

.field public static final x:F

.field public static final y:[F

.field public static final z:[F


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:I

.field public j:J

.field public k:I

.field public l:F

.field public m:F

.field public n:F

.field public o:Z

.field public p:Landroid/animation/TimeInterpolator;

.field public final q:Z

.field public r:F

.field public s:F

.field public t:I

.field public final u:F

.field public final v:F

.field public final w:F


# direct methods
.method static constructor <clinit>()V
    .locals 21

    .line 1
    const-wide v0, 0x3fe8f5c28f5c28f6L    # 0.78

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Ljava/lang/Math;->log(D)D

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    const-wide v2, 0x3feccccccccccccdL    # 0.9

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    invoke-static {v2, v3}, Ljava/lang/Math;->log(D)D

    .line 16
    .line 17
    .line 18
    move-result-wide v2

    .line 19
    div-double/2addr v0, v2

    .line 20
    double-to-float v0, v0

    .line 21
    sput v0, Lcom/anagh/openliquid/internal/x2;->x:F

    .line 22
    .line 23
    const/16 v0, 0x65

    .line 24
    .line 25
    new-array v1, v0, [F

    .line 26
    .line 27
    sput-object v1, Lcom/anagh/openliquid/internal/x2;->y:[F

    .line 28
    .line 29
    new-array v0, v0, [F

    .line 30
    .line 31
    sput-object v0, Lcom/anagh/openliquid/internal/x2;->z:[F

    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    const/4 v1, 0x0

    .line 35
    const/4 v1, 0x0

    .line 36
    const/4 v2, 0x0

    .line 37
    :goto_0
    const/16 v3, 0x64

    .line 38
    .line 39
    const/high16 v4, 0x3f800000    # 1.0f

    .line 40
    .line 41
    if-ge v2, v3, :cond_4

    .line 42
    .line 43
    int-to-float v3, v2

    .line 44
    const/high16 v5, 0x42c80000    # 100.0f

    .line 45
    .line 46
    div-float v5, v3, v5

    .line 47
    .line 48
    const/high16 v3, 0x3f800000    # 1.0f

    .line 49
    .line 50
    :goto_1
    sub-float v6, v3, v0

    .line 51
    .line 52
    const/high16 v7, 0x40000000    # 2.0f

    .line 53
    .line 54
    div-float/2addr v6, v7

    .line 55
    add-float/2addr v6, v0

    .line 56
    const/high16 v8, 0x40400000    # 3.0f

    .line 57
    .line 58
    mul-float v9, v6, v8

    .line 59
    .line 60
    sub-float v10, v4, v6

    .line 61
    .line 62
    mul-float v9, v9, v10

    .line 63
    .line 64
    const v11, 0x3e333333    # 0.175f

    .line 65
    .line 66
    .line 67
    mul-float v12, v10, v11

    .line 68
    .line 69
    const v13, 0x3eb33334    # 0.35000002f

    .line 70
    .line 71
    .line 72
    mul-float v14, v6, v13

    .line 73
    .line 74
    add-float/2addr v14, v12

    .line 75
    mul-float v14, v14, v9

    .line 76
    .line 77
    mul-float v12, v6, v6

    .line 78
    .line 79
    mul-float v12, v12, v6

    .line 80
    .line 81
    add-float/2addr v14, v12

    .line 82
    sub-float v15, v14, v5

    .line 83
    .line 84
    invoke-static {v15}, Ljava/lang/Math;->abs(F)F

    .line 85
    .line 86
    .line 87
    move-result v15

    .line 88
    move/from16 v17, v5

    .line 89
    .line 90
    const/high16 v16, 0x3f800000    # 1.0f

    .line 91
    .line 92
    float-to-double v4, v15

    .line 93
    const-wide v18, 0x3ee4f8b588e368f1L    # 1.0E-5

    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    cmpg-double v15, v4, v18

    .line 99
    .line 100
    if-gez v15, :cond_2

    .line 101
    .line 102
    sget-object v3, Lcom/anagh/openliquid/internal/x2;->y:[F

    .line 103
    .line 104
    const/high16 v4, 0x3f000000    # 0.5f

    .line 105
    .line 106
    mul-float v10, v10, v4

    .line 107
    .line 108
    add-float/2addr v10, v6

    .line 109
    mul-float v10, v10, v9

    .line 110
    .line 111
    add-float/2addr v10, v12

    .line 112
    aput v10, v3, v2

    .line 113
    .line 114
    const/high16 v3, 0x3f800000    # 1.0f

    .line 115
    .line 116
    :goto_2
    sub-float v5, v3, v1

    .line 117
    .line 118
    div-float/2addr v5, v7

    .line 119
    add-float/2addr v5, v1

    .line 120
    mul-float v6, v5, v8

    .line 121
    .line 122
    sub-float v9, v16, v5

    .line 123
    .line 124
    mul-float v6, v6, v9

    .line 125
    .line 126
    mul-float v10, v9, v4

    .line 127
    .line 128
    add-float/2addr v10, v5

    .line 129
    mul-float v10, v10, v6

    .line 130
    .line 131
    mul-float v12, v5, v5

    .line 132
    .line 133
    mul-float v12, v12, v5

    .line 134
    .line 135
    add-float/2addr v10, v12

    .line 136
    sub-float v14, v10, v17

    .line 137
    .line 138
    invoke-static {v14}, Ljava/lang/Math;->abs(F)F

    .line 139
    .line 140
    .line 141
    move-result v14

    .line 142
    float-to-double v14, v14

    .line 143
    cmpg-double v20, v14, v18

    .line 144
    .line 145
    if-gez v20, :cond_0

    .line 146
    .line 147
    sget-object v3, Lcom/anagh/openliquid/internal/x2;->z:[F

    .line 148
    .line 149
    mul-float v9, v9, v11

    .line 150
    .line 151
    mul-float v5, v5, v13

    .line 152
    .line 153
    add-float/2addr v5, v9

    .line 154
    mul-float v5, v5, v6

    .line 155
    .line 156
    add-float/2addr v5, v12

    .line 157
    aput v5, v3, v2

    .line 158
    .line 159
    add-int/lit8 v2, v2, 0x1

    .line 160
    .line 161
    goto :goto_0

    .line 162
    :cond_0
    cmpl-float v6, v10, v17

    .line 163
    .line 164
    if-lez v6, :cond_1

    .line 165
    .line 166
    move v3, v5

    .line 167
    goto :goto_2

    .line 168
    :cond_1
    move v1, v5

    .line 169
    goto :goto_2

    .line 170
    :cond_2
    cmpl-float v4, v14, v17

    .line 171
    .line 172
    if-lez v4, :cond_3

    .line 173
    .line 174
    move v3, v6

    .line 175
    :goto_3
    move/from16 v5, v17

    .line 176
    .line 177
    const/high16 v4, 0x3f800000    # 1.0f

    .line 178
    .line 179
    goto/16 :goto_1

    .line 180
    .line 181
    :cond_3
    move v0, v6

    .line 182
    goto :goto_3

    .line 183
    :cond_4
    const/high16 v16, 0x3f800000    # 1.0f

    .line 184
    .line 185
    sget-object v0, Lcom/anagh/openliquid/internal/x2;->y:[F

    .line 186
    .line 187
    sget-object v1, Lcom/anagh/openliquid/internal/x2;->z:[F

    .line 188
    .line 189
    aput v16, v1, v3

    .line 190
    .line 191
    aput v16, v0, v3

    .line 192
    .line 193
    const/high16 v0, 0x41000000    # 8.0f

    .line 194
    .line 195
    sput v0, Lcom/anagh/openliquid/internal/x2;->A:F

    .line 196
    .line 197
    sput v16, Lcom/anagh/openliquid/internal/x2;->B:F

    .line 198
    .line 199
    invoke-static/range {v16 .. v16}, Lcom/anagh/openliquid/internal/x2;->b(F)F

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    div-float v4, v16, v0

    .line 204
    .line 205
    sput v4, Lcom/anagh/openliquid/internal/x2;->B:F

    .line 206
    .line 207
    return-void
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

.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v0, v0, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I

    .line 6
    .line 7
    const/16 v1, 0xb

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-lt v0, v1, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Landroid/view/ViewConfiguration;->getScrollFriction()F

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    iput v1, p0, Lcom/anagh/openliquid/internal/x2;->u:F

    .line 23
    .line 24
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/x2;->o:Z

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    iput-object v1, p0, Lcom/anagh/openliquid/internal/x2;->p:Landroid/animation/TimeInterpolator;

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 38
    .line 39
    const/high16 v1, 0x43200000    # 160.0f

    .line 40
    .line 41
    mul-float p1, p1, v1

    .line 42
    .line 43
    invoke-static {}, Landroid/view/ViewConfiguration;->getScrollFriction()F

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    const v2, 0x43c10b3d

    .line 48
    .line 49
    .line 50
    mul-float v3, p1, v2

    .line 51
    .line 52
    mul-float v3, v3, v1

    .line 53
    .line 54
    iput v3, p0, Lcom/anagh/openliquid/internal/x2;->v:F

    .line 55
    .line 56
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/x2;->q:Z

    .line 57
    .line 58
    mul-float p1, p1, v2

    .line 59
    .line 60
    const v0, 0x3f570a3d    # 0.84f

    .line 61
    .line 62
    .line 63
    mul-float p1, p1, v0

    .line 64
    .line 65
    iput p1, p0, Lcom/anagh/openliquid/internal/x2;->w:F

    .line 66
    .line 67
    return-void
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

.method public static b(F)F
    .locals 3

    .line 1
    sget v0, Lcom/anagh/openliquid/internal/x2;->A:F

    .line 2
    .line 3
    mul-float p0, p0, v0

    .line 4
    .line 5
    const/high16 v0, 0x3f800000    # 1.0f

    .line 6
    .line 7
    cmpg-float v1, p0, v0

    .line 8
    .line 9
    if-gez v1, :cond_0

    .line 10
    .line 11
    neg-float v1, p0

    .line 12
    float-to-double v1, v1

    .line 13
    invoke-static {v1, v2}, Ljava/lang/Math;->exp(D)D

    .line 14
    .line 15
    .line 16
    move-result-wide v1

    .line 17
    double-to-float v1, v1

    .line 18
    sub-float/2addr v0, v1

    .line 19
    sub-float/2addr p0, v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    sub-float p0, v0, p0

    .line 22
    .line 23
    float-to-double v1, p0

    .line 24
    invoke-static {v1, v2}, Ljava/lang/Math;->exp(D)D

    .line 25
    .line 26
    .line 27
    move-result-wide v1

    .line 28
    double-to-float p0, v1

    .line 29
    const v1, 0x3f21d2a7

    .line 30
    .line 31
    .line 32
    const v2, 0x3ebc5ab2

    .line 33
    .line 34
    .line 35
    invoke-static {v0, p0, v1, v2}, Lw3/a0;->a(FFFF)F

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    :goto_0
    sget v0, Lcom/anagh/openliquid/internal/x2;->B:F

    .line 40
    .line 41
    mul-float p0, p0, v0

    .line 42
    .line 43
    return p0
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
.end method


# virtual methods
.method public final a(III)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/anagh/openliquid/internal/x2;->a:I

    .line 3
    .line 4
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/x2;->o:Z

    .line 5
    .line 6
    iput p3, p0, Lcom/anagh/openliquid/internal/x2;->k:I

    .line 7
    .line 8
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    iput-wide v1, p0, Lcom/anagh/openliquid/internal/x2;->j:J

    .line 13
    .line 14
    iput p1, p0, Lcom/anagh/openliquid/internal/x2;->b:I

    .line 15
    .line 16
    iput v0, p0, Lcom/anagh/openliquid/internal/x2;->c:I

    .line 17
    .line 18
    add-int/2addr p1, p2

    .line 19
    iput p1, p0, Lcom/anagh/openliquid/internal/x2;->d:I

    .line 20
    .line 21
    iput v0, p0, Lcom/anagh/openliquid/internal/x2;->e:I

    .line 22
    .line 23
    int-to-float p1, p2

    .line 24
    iput p1, p0, Lcom/anagh/openliquid/internal/x2;->m:F

    .line 25
    .line 26
    int-to-float p1, v0

    .line 27
    iput p1, p0, Lcom/anagh/openliquid/internal/x2;->n:F

    .line 28
    .line 29
    iget p1, p0, Lcom/anagh/openliquid/internal/x2;->k:I

    .line 30
    .line 31
    int-to-float p1, p1

    .line 32
    const/high16 p2, 0x3f800000    # 1.0f

    .line 33
    .line 34
    div-float/2addr p2, p1

    .line 35
    iput p2, p0, Lcom/anagh/openliquid/internal/x2;->l:F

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
