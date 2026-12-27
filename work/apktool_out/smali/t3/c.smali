.class public final Lt3/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public A:F

.field public B:F

.field public C:Z

.field public D:Landroid/view/ViewOutlineProvider;

.field public final E:LB2/c;

.field public final synthetic F:Lt3/e;

.field public final a:Landroid/view/animation/PathInterpolator;

.field public final b:Landroid/view/animation/PathInterpolator;

.field public final c:F

.field public final d:F

.field public final e:F

.field public final f:F

.field public g:Landroid/animation/ValueAnimator;

.field public h:LB/g;

.field public i:Lt3/b;

.field public j:Z

.field public k:Z

.field public l:Z

.field public m:Z

.field public n:Z

.field public o:Z

.field public p:F

.field public q:F

.field public r:F

.field public s:F

.field public t:F

.field public u:F

.field public v:F

.field public w:F

.field public x:F

.field public y:F

.field public z:F


# direct methods
.method public constructor <init>(Lt3/e;F)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lt3/c;->F:Lt3/e;

    .line 5
    .line 6
    new-instance p1, Landroid/view/animation/PathInterpolator;

    .line 7
    .line 8
    const v0, 0x3e75c28f    # 0.24f

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    const v2, 0x3e3851ec    # 0.18f

    .line 13
    .line 14
    .line 15
    const/high16 v3, 0x3f800000    # 1.0f

    .line 16
    .line 17
    invoke-direct {p1, v0, v1, v2, v3}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lt3/c;->a:Landroid/view/animation/PathInterpolator;

    .line 21
    .line 22
    new-instance p1, Landroid/view/animation/PathInterpolator;

    .line 23
    .line 24
    const v2, 0x3e99999a    # 0.3f

    .line 25
    .line 26
    .line 27
    const v4, 0x3e6147ae    # 0.22f

    .line 28
    .line 29
    .line 30
    invoke-direct {p1, v2, v1, v4, v3}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lt3/c;->b:Landroid/view/animation/PathInterpolator;

    .line 34
    .line 35
    const/4 p1, 0x0

    .line 36
    iput-boolean p1, p0, Lt3/c;->j:Z

    .line 37
    .line 38
    iput-boolean p1, p0, Lt3/c;->k:Z

    .line 39
    .line 40
    iput-boolean p1, p0, Lt3/c;->l:Z

    .line 41
    .line 42
    const/4 v2, 0x1

    .line 43
    iput-boolean v2, p0, Lt3/c;->m:Z

    .line 44
    .line 45
    iput-boolean p1, p0, Lt3/c;->n:Z

    .line 46
    .line 47
    iput-boolean p1, p0, Lt3/c;->o:Z

    .line 48
    .line 49
    iput v1, p0, Lt3/c;->p:F

    .line 50
    .line 51
    iput v3, p0, Lt3/c;->q:F

    .line 52
    .line 53
    iput v3, p0, Lt3/c;->r:F

    .line 54
    .line 55
    const/high16 v2, 0x3f000000    # 0.5f

    .line 56
    .line 57
    iput v2, p0, Lt3/c;->s:F

    .line 58
    .line 59
    iput v1, p0, Lt3/c;->t:F

    .line 60
    .line 61
    iput v1, p0, Lt3/c;->u:F

    .line 62
    .line 63
    iput v0, p0, Lt3/c;->v:F

    .line 64
    .line 65
    iput v4, p0, Lt3/c;->w:F

    .line 66
    .line 67
    const v0, 0x4019999a    # 2.4f

    .line 68
    .line 69
    .line 70
    iput v0, p0, Lt3/c;->x:F

    .line 71
    .line 72
    const/high16 v0, -0x40800000    # -1.0f

    .line 73
    .line 74
    iput v0, p0, Lt3/c;->y:F

    .line 75
    .line 76
    iput v0, p0, Lt3/c;->z:F

    .line 77
    .line 78
    iput v0, p0, Lt3/c;->A:F

    .line 79
    .line 80
    iput v0, p0, Lt3/c;->B:F

    .line 81
    .line 82
    iput-boolean p1, p0, Lt3/c;->C:Z

    .line 83
    .line 84
    new-instance p1, LB2/c;

    .line 85
    .line 86
    const/16 v0, 0xa

    .line 87
    .line 88
    invoke-direct {p1, v0, p0}, LB2/c;-><init>(ILjava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    iput-object p1, p0, Lt3/c;->E:LB2/c;

    .line 92
    .line 93
    const/high16 p1, 0x41800000    # 16.0f

    .line 94
    .line 95
    mul-float p1, p1, p2

    .line 96
    .line 97
    iput p1, p0, Lt3/c;->c:F

    .line 98
    .line 99
    const/high16 p1, 0x42700000    # 60.0f

    .line 100
    .line 101
    mul-float p1, p1, p2

    .line 102
    .line 103
    iput p1, p0, Lt3/c;->d:F

    .line 104
    .line 105
    const/high16 p1, 0x41400000    # 12.0f

    .line 106
    .line 107
    mul-float p1, p1, p2

    .line 108
    .line 109
    iput p1, p0, Lt3/c;->e:F

    .line 110
    .line 111
    const/high16 p1, 0x41200000    # 10.0f

    .line 112
    .line 113
    mul-float p2, p2, p1

    .line 114
    .line 115
    iput p2, p0, Lt3/c;->f:F

    .line 116
    .line 117
    return-void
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


# virtual methods
.method public final a()V
    .locals 10

    .line 1
    iget-object v0, p0, Lt3/c;->h:LB/g;

    .line 2
    .line 3
    iget-object v1, p0, Lt3/c;->F:Lt3/e;

    .line 4
    .line 5
    if-nez v0, :cond_3

    .line 6
    .line 7
    iget-object v0, p0, Lt3/c;->i:Lt3/b;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-boolean v0, p0, Lt3/c;->l:Z

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lt3/c;->g:Landroid/animation/ValueAnimator;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    iget v0, p0, Lt3/c;->p:F

    .line 28
    .line 29
    const/high16 v2, 0x3f800000    # 1.0f

    .line 30
    .line 31
    const v3, 0x3c23d70a    # 0.01f

    .line 32
    .line 33
    .line 34
    cmpl-float v4, v0, v3

    .line 35
    .line 36
    if-lez v4, :cond_2

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    const/high16 v0, 0x3f800000    # 1.0f

    .line 40
    .line 41
    :goto_0
    invoke-static {v0, v3, v2}, Lm3/n;->a(FFF)F

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    invoke-virtual {p0}, Lt3/c;->f()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Lt3/c;->g()V

    .line 49
    .line 50
    .line 51
    const/4 v0, 0x1

    .line 52
    iput-boolean v0, p0, Lt3/c;->l:Z

    .line 53
    .line 54
    const/4 v0, 0x0

    .line 55
    iput-boolean v0, p0, Lt3/c;->k:Z

    .line 56
    .line 57
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const v1, 0x7f0b000c

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getInteger(I)I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    int-to-long v0, v0

    .line 69
    const-wide/16 v2, 0x104

    .line 70
    .line 71
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 72
    .line 73
    .line 74
    move-result-wide v0

    .line 75
    long-to-float v0, v0

    .line 76
    invoke-static {v5}, Lm3/n;->b(F)F

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    mul-float v1, v1, v0

    .line 81
    .line 82
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    int-to-long v0, v0

    .line 87
    const-wide/16 v2, 0xa8

    .line 88
    .line 89
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 90
    .line 91
    .line 92
    move-result-wide v7

    .line 93
    invoke-virtual {p0, v5}, Lt3/c;->c(F)V

    .line 94
    .line 95
    .line 96
    iget-object v9, p0, Lt3/c;->b:Landroid/view/animation/PathInterpolator;

    .line 97
    .line 98
    const/4 v6, 0x0

    .line 99
    move-object v4, p0

    .line 100
    invoke-virtual/range {v4 .. v9}, Lt3/c;->k(FFJLandroid/view/animation/PathInterpolator;)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_3
    :goto_1
    invoke-virtual {p0}, Lt3/c;->h()V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1}, Lt3/e;->l0()V

    .line 108
    .line 109
    .line 110
    return-void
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

.method public final b(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lt3/c;->F:Lt3/e;

    .line 2
    .line 3
    iget-boolean v1, v0, Lt3/e;->P0:Z

    .line 4
    .line 5
    if-eqz v1, :cond_2

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0}, Lt3/c;->h()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lt3/c;->f()V

    .line 18
    .line 19
    .line 20
    iput-boolean p1, p0, Lt3/c;->m:Z

    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    iput-boolean p1, p0, Lt3/c;->l:Z

    .line 24
    .line 25
    iput-boolean p1, p0, Lt3/c;->k:Z

    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    new-instance v1, LB/g;

    .line 42
    .line 43
    const/4 v2, 0x2

    .line 44
    invoke-direct {v1, v2, p0}, LB/g;-><init>(ILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iput-object v1, p0, Lt3/c;->h:LB/g;

    .line 48
    .line 49
    invoke-virtual {p1, v1}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_1
    invoke-virtual {p0}, Lt3/c;->d()V

    .line 60
    .line 61
    .line 62
    :cond_2
    :goto_0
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
    .line 108
.end method

.method public final c(F)V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-static/range {p1 .. p1}, Lm3/n;->b(F)F

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iput v1, v0, Lt3/c;->p:F

    .line 8
    .line 9
    iget v2, v0, Lt3/c;->q:F

    .line 10
    .line 11
    iget v3, v0, Lt3/c;->r:F

    .line 12
    .line 13
    invoke-static {v2, v3}, Ljava/lang/Math;->min(FF)F

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    iget v3, v0, Lt3/c;->d:F

    .line 18
    .line 19
    invoke-static {v3, v2}, Ljava/lang/Math;->min(FF)F

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/high16 v3, 0x3f000000    # 0.5f

    .line 24
    .line 25
    mul-float v4, v2, v3

    .line 26
    .line 27
    iget v5, v0, Lt3/c;->c:F

    .line 28
    .line 29
    invoke-static {v5, v4}, Ljava/lang/Math;->min(FF)F

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    const v6, 0x3f3d70a4    # 0.74f

    .line 34
    .line 35
    .line 36
    const/4 v7, 0x0

    .line 37
    const/high16 v8, 0x3f800000    # 1.0f

    .line 38
    .line 39
    const v9, 0x3e851eb8    # 0.26f

    .line 40
    .line 41
    .line 42
    cmpg-float v10, v1, v9

    .line 43
    .line 44
    if-gez v10, :cond_0

    .line 45
    .line 46
    div-float v4, v1, v9

    .line 47
    .line 48
    invoke-static {v5, v2, v4}, Lm3/n;->n(FFF)F

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    mul-float v5, v2, v3

    .line 53
    .line 54
    const v10, 0x3f0ccccd    # 0.55f

    .line 55
    .line 56
    .line 57
    invoke-static {v7, v10, v4}, Lm3/n;->o(FFF)F

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    move v10, v5

    .line 62
    const/4 v11, 0x0

    .line 63
    move v5, v4

    .line 64
    move v4, v2

    .line 65
    goto :goto_0

    .line 66
    :cond_0
    sub-float v5, v1, v9

    .line 67
    .line 68
    div-float/2addr v5, v6

    .line 69
    iget v10, v0, Lt3/c;->q:F

    .line 70
    .line 71
    invoke-static {v2, v10, v5}, Lm3/n;->n(FFF)F

    .line 72
    .line 73
    .line 74
    move-result v10

    .line 75
    iget v11, v0, Lt3/c;->r:F

    .line 76
    .line 77
    invoke-static {v2, v11, v5}, Lm3/n;->n(FFF)F

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    invoke-static {v10, v2}, Ljava/lang/Math;->min(FF)F

    .line 82
    .line 83
    .line 84
    move-result v11

    .line 85
    mul-float v11, v11, v3

    .line 86
    .line 87
    iget v12, v0, Lt3/c;->u:F

    .line 88
    .line 89
    const v13, 0x3f59999a    # 0.85f

    .line 90
    .line 91
    .line 92
    invoke-static {v7, v13, v5}, Lm3/n;->o(FFF)F

    .line 93
    .line 94
    .line 95
    move-result v13

    .line 96
    invoke-static {v4, v12, v13}, Lm3/n;->n(FFF)F

    .line 97
    .line 98
    .line 99
    move-result v4

    .line 100
    invoke-static {v11, v4}, Ljava/lang/Math;->min(FF)F

    .line 101
    .line 102
    .line 103
    move-result v4

    .line 104
    move v11, v4

    .line 105
    move v4, v2

    .line 106
    move v2, v10

    .line 107
    move v10, v11

    .line 108
    move v11, v5

    .line 109
    const/high16 v5, 0x3f800000    # 1.0f

    .line 110
    .line 111
    :goto_0
    iput v10, v0, Lt3/c;->y:F

    .line 112
    .line 113
    iget-boolean v12, v0, Lt3/c;->m:Z

    .line 114
    .line 115
    if-eqz v12, :cond_1

    .line 116
    .line 117
    const/high16 v12, -0x40800000    # -1.0f

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_1
    const/high16 v12, 0x3f800000    # 1.0f

    .line 121
    .line 122
    :goto_1
    iget v14, v0, Lt3/c;->e:F

    .line 123
    .line 124
    mul-float v12, v12, v14

    .line 125
    .line 126
    sub-float v14, v8, v1

    .line 127
    .line 128
    mul-float v14, v14, v12

    .line 129
    .line 130
    iget v12, v0, Lt3/c;->q:F

    .line 131
    .line 132
    div-float/2addr v2, v12

    .line 133
    const v12, 0x3d4ccccd    # 0.05f

    .line 134
    .line 135
    .line 136
    invoke-static {v12, v2}, Ljava/lang/Math;->max(FF)F

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    iget v15, v0, Lt3/c;->r:F

    .line 141
    .line 142
    div-float/2addr v4, v15

    .line 143
    invoke-static {v12, v4}, Ljava/lang/Math;->max(FF)F

    .line 144
    .line 145
    .line 146
    move-result v4

    .line 147
    iget v12, v0, Lt3/c;->s:F

    .line 148
    .line 149
    iget v15, v0, Lt3/c;->q:F

    .line 150
    .line 151
    mul-float v12, v12, v15

    .line 152
    .line 153
    iget v15, v0, Lt3/c;->t:F

    .line 154
    .line 155
    const/high16 p1, 0x3f000000    # 0.5f

    .line 156
    .line 157
    iget v3, v0, Lt3/c;->r:F

    .line 158
    .line 159
    mul-float v15, v15, v3

    .line 160
    .line 161
    iget-object v3, v0, Lt3/c;->F:Lt3/e;

    .line 162
    .line 163
    invoke-virtual {v3, v12}, Landroid/view/View;->setPivotX(F)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v3, v15}, Landroid/view/View;->setPivotY(F)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v3, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v3, v4}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v3, v7}, Landroid/view/View;->setTranslationX(F)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v3, v14}, Landroid/view/View;->setTranslationY(F)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v3}, Landroid/view/View;->getAlpha()F

    .line 182
    .line 183
    .line 184
    move-result v16

    .line 185
    cmpl-float v16, v16, v5

    .line 186
    .line 187
    if-eqz v16, :cond_2

    .line 188
    .line 189
    invoke-virtual {v3, v5}, Landroid/view/View;->setAlpha(F)V

    .line 190
    .line 191
    .line 192
    :cond_2
    iget v5, v0, Lt3/c;->q:F

    .line 193
    .line 194
    const v16, 0x3f3d70a4    # 0.74f

    .line 195
    .line 196
    .line 197
    iget v6, v0, Lt3/c;->r:F

    .line 198
    .line 199
    invoke-static {v10, v2, v4, v5, v6}, Lm3/n;->c(FFFFF)F

    .line 200
    .line 201
    .line 202
    move-result v5

    .line 203
    iget v6, v0, Lt3/c;->x:F

    .line 204
    .line 205
    const/high16 v10, 0x40200000    # 2.5f

    .line 206
    .line 207
    invoke-static {v6, v2, v4, v10}, Lm3/n;->d(FFFF)F

    .line 208
    .line 209
    .line 210
    move-result v6

    .line 211
    iget v10, v0, Lt3/c;->v:F

    .line 212
    .line 213
    const/16 v17, 0x0

    .line 214
    .line 215
    const v7, 0x3ee66666    # 0.45f

    .line 216
    .line 217
    .line 218
    invoke-static {v7, v10, v11}, Lm3/n;->n(FFF)F

    .line 219
    .line 220
    .line 221
    move-result v10

    .line 222
    const v18, 0x3e851eb8    # 0.26f

    .line 223
    .line 224
    .line 225
    iget v9, v0, Lt3/c;->w:F

    .line 226
    .line 227
    invoke-static {v7, v9, v11}, Lm3/n;->n(FFF)F

    .line 228
    .line 229
    .line 230
    move-result v7

    .line 231
    iget v9, v0, Lt3/c;->z:F

    .line 232
    .line 233
    sub-float v9, v5, v9

    .line 234
    .line 235
    invoke-static {v9}, Ljava/lang/Math;->abs(F)F

    .line 236
    .line 237
    .line 238
    move-result v9

    .line 239
    const/16 v19, 0x1

    .line 240
    .line 241
    cmpl-float v9, v9, p1

    .line 242
    .line 243
    if-lez v9, :cond_3

    .line 244
    .line 245
    const/4 v9, 0x1

    .line 246
    :goto_2
    const/16 p1, 0x0

    .line 247
    .line 248
    goto :goto_3

    .line 249
    :cond_3
    const/4 v9, 0x0

    .line 250
    goto :goto_2

    .line 251
    :goto_3
    iget v13, v0, Lt3/c;->A:F

    .line 252
    .line 253
    sub-float v13, v6, v13

    .line 254
    .line 255
    invoke-static {v13}, Ljava/lang/Math;->abs(F)F

    .line 256
    .line 257
    .line 258
    move-result v13

    .line 259
    const/high16 v20, 0x3e800000    # 0.25f

    .line 260
    .line 261
    cmpl-float v13, v13, v20

    .line 262
    .line 263
    if-lez v13, :cond_4

    .line 264
    .line 265
    const/4 v13, 0x1

    .line 266
    goto :goto_4

    .line 267
    :cond_4
    const/4 v13, 0x0

    .line 268
    :goto_4
    iget v8, v0, Lt3/c;->B:F

    .line 269
    .line 270
    sub-float v8, v10, v8

    .line 271
    .line 272
    invoke-static {v8}, Ljava/lang/Math;->abs(F)F

    .line 273
    .line 274
    .line 275
    move-result v8

    .line 276
    const v21, 0x3ba3d70a    # 0.005f

    .line 277
    .line 278
    .line 279
    cmpl-float v8, v8, v21

    .line 280
    .line 281
    if-lez v8, :cond_5

    .line 282
    .line 283
    const/4 v8, 0x1

    .line 284
    goto :goto_5

    .line 285
    :cond_5
    const/4 v8, 0x0

    .line 286
    :goto_5
    if-eqz v9, :cond_6

    .line 287
    .line 288
    iput v5, v0, Lt3/c;->y:F

    .line 289
    .line 290
    invoke-virtual {v3}, Landroid/view/View;->invalidateOutline()V

    .line 291
    .line 292
    .line 293
    :cond_6
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 294
    .line 295
    .line 296
    move-result v21

    .line 297
    if-eqz v21, :cond_9

    .line 298
    .line 299
    move/from16 v21, v8

    .line 300
    .line 301
    iget-object v8, v3, Lt3/e;->o1:[I

    .line 302
    .line 303
    aget v22, v8, p1

    .line 304
    .line 305
    move-object/from16 v23, v8

    .line 306
    .line 307
    iget v8, v3, Lt3/e;->k1:I

    .line 308
    .line 309
    add-int v8, v22, v8

    .line 310
    .line 311
    int-to-float v8, v8

    .line 312
    move/from16 v22, v9

    .line 313
    .line 314
    const/high16 v9, 0x3f800000    # 1.0f

    .line 315
    .line 316
    invoke-static {v9, v2, v12, v8}, Lw3/a0;->a(FFFF)F

    .line 317
    .line 318
    .line 319
    move-result v8

    .line 320
    aget v12, v23, v19

    .line 321
    .line 322
    iget v9, v3, Lt3/e;->l1:I

    .line 323
    .line 324
    add-int/2addr v12, v9

    .line 325
    int-to-float v9, v12

    .line 326
    add-float/2addr v9, v14

    .line 327
    const/high16 v12, 0x3f800000    # 1.0f

    .line 328
    .line 329
    invoke-static {v12, v4, v15, v9}, Lw3/a0;->a(FFFF)F

    .line 330
    .line 331
    .line 332
    move-result v9

    .line 333
    if-nez v22, :cond_8

    .line 334
    .line 335
    if-nez v13, :cond_8

    .line 336
    .line 337
    if-eqz v21, :cond_7

    .line 338
    .line 339
    goto :goto_6

    .line 340
    :cond_7
    invoke-virtual {v3, v8, v9, v2, v4}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->c0(FFFF)V

    .line 341
    .line 342
    .line 343
    goto :goto_7

    .line 344
    :cond_8
    :goto_6
    iput v5, v0, Lt3/c;->z:F

    .line 345
    .line 346
    iput v6, v0, Lt3/c;->A:F

    .line 347
    .line 348
    iput v10, v0, Lt3/c;->B:F

    .line 349
    .line 350
    invoke-virtual {v3, v5, v10, v7, v6}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->T(FFFF)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v3, v8, v9, v2, v4}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->Y(FFFF)V

    .line 354
    .line 355
    .line 356
    :goto_7
    const/4 v6, 0x0

    .line 357
    goto :goto_9

    .line 358
    :cond_9
    move/from16 v22, v9

    .line 359
    .line 360
    invoke-virtual {v3}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 361
    .line 362
    .line 363
    move-result-object v2

    .line 364
    if-nez v2, :cond_b

    .line 365
    .line 366
    if-eqz v22, :cond_a

    .line 367
    .line 368
    iput v5, v0, Lt3/c;->z:F

    .line 369
    .line 370
    invoke-virtual {v3, v5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setCornerRadius(F)V

    .line 371
    .line 372
    .line 373
    :cond_a
    const/4 v6, 0x0

    .line 374
    goto :goto_8

    .line 375
    :cond_b
    iget-object v2, v3, Lt3/e;->q1:Landroid/graphics/drawable/GradientDrawable;

    .line 376
    .line 377
    if-eqz v2, :cond_a

    .line 378
    .line 379
    if-eqz v22, :cond_a

    .line 380
    .line 381
    iput v5, v0, Lt3/c;->z:F

    .line 382
    .line 383
    invoke-virtual {v2, v5}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 384
    .line 385
    .line 386
    iget-object v2, v3, Lt3/e;->q1:Landroid/graphics/drawable/GradientDrawable;

    .line 387
    .line 388
    iget v4, v0, Lt3/c;->q:F

    .line 389
    .line 390
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 391
    .line 392
    .line 393
    move-result v4

    .line 394
    iget v5, v0, Lt3/c;->r:F

    .line 395
    .line 396
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 397
    .line 398
    .line 399
    move-result v5

    .line 400
    const/4 v6, 0x0

    .line 401
    invoke-virtual {v2, v6, v6, v4, v5}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 402
    .line 403
    .line 404
    :goto_8
    invoke-virtual {v3}, Landroid/view/View;->invalidate()V

    .line 405
    .line 406
    .line 407
    :goto_9
    iget-boolean v2, v0, Lt3/c;->l:Z

    .line 408
    .line 409
    if-eqz v2, :cond_c

    .line 410
    .line 411
    iget-object v2, v3, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 412
    .line 413
    if-eqz v2, :cond_c

    .line 414
    .line 415
    invoke-virtual {v2, v1}, Lcom/anagh/openliquid/internal/Launcher;->updateFloatingBlurCloseProgress(F)V

    .line 416
    .line 417
    .line 418
    :cond_c
    cmpg-float v1, v11, v17

    .line 419
    .line 420
    if-gtz v1, :cond_d

    .line 421
    .line 422
    const/4 v7, 0x0

    .line 423
    goto :goto_a

    .line 424
    :cond_d
    iget-boolean v1, v0, Lt3/c;->l:Z

    .line 425
    .line 426
    if-eqz v1, :cond_e

    .line 427
    .line 428
    const v1, 0x3e6147ae    # 0.22f

    .line 429
    .line 430
    .line 431
    const v2, 0x3f6147ae    # 0.88f

    .line 432
    .line 433
    .line 434
    invoke-static {v1, v2, v11}, Lm3/n;->o(FFF)F

    .line 435
    .line 436
    .line 437
    move-result v7

    .line 438
    goto :goto_a

    .line 439
    :cond_e
    const v1, 0x3da3d70a    # 0.08f

    .line 440
    .line 441
    .line 442
    const v2, 0x3f6b851f    # 0.92f

    .line 443
    .line 444
    .line 445
    invoke-static {v1, v2, v11}, Lm3/n;->o(FFF)F

    .line 446
    .line 447
    .line 448
    move-result v7

    .line 449
    :goto_a
    const v1, 0x3b03126f    # 0.002f

    .line 450
    .line 451
    .line 452
    cmpl-float v1, v7, v1

    .line 453
    .line 454
    if-lez v1, :cond_f

    .line 455
    .line 456
    const/4 v1, 0x1

    .line 457
    goto :goto_b

    .line 458
    :cond_f
    const/4 v1, 0x0

    .line 459
    :goto_b
    iput-boolean v1, v3, Lt3/e;->n1:Z

    .line 460
    .line 461
    iget-boolean v2, v0, Lt3/c;->o:Z

    .line 462
    .line 463
    if-eq v1, v2, :cond_10

    .line 464
    .line 465
    invoke-virtual {v0, v1}, Lt3/c;->j(Z)V

    .line 466
    .line 467
    .line 468
    :cond_10
    iget-boolean v1, v3, Lt3/e;->n1:Z

    .line 469
    .line 470
    if-eqz v1, :cond_17

    .line 471
    .line 472
    invoke-virtual {v3}, Landroid/view/ViewGroup;->getChildCount()I

    .line 473
    .line 474
    .line 475
    move-result v1

    .line 476
    iget-boolean v2, v0, Lt3/c;->m:Z

    .line 477
    .line 478
    if-eqz v2, :cond_11

    .line 479
    .line 480
    const/high16 v13, -0x40800000    # -1.0f

    .line 481
    .line 482
    goto :goto_c

    .line 483
    :cond_11
    const/high16 v13, 0x3f800000    # 1.0f

    .line 484
    .line 485
    :goto_c
    if-ge v6, v1, :cond_17

    .line 486
    .line 487
    invoke-virtual {v3, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 488
    .line 489
    .line 490
    move-result-object v2

    .line 491
    if-eqz v2, :cond_12

    .line 492
    .line 493
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 494
    .line 495
    .line 496
    move-result v4

    .line 497
    const/16 v5, 0x8

    .line 498
    .line 499
    if-ne v4, v5, :cond_13

    .line 500
    .line 501
    :cond_12
    const/4 v5, 0x1

    .line 502
    const/high16 v9, 0x3f800000    # 1.0f

    .line 503
    .line 504
    goto :goto_f

    .line 505
    :cond_13
    iget-boolean v4, v0, Lt3/c;->m:Z

    .line 506
    .line 507
    const/4 v5, 0x1

    .line 508
    if-gt v1, v5, :cond_14

    .line 509
    .line 510
    invoke-static {v7}, Lm3/n;->b(F)F

    .line 511
    .line 512
    .line 513
    move-result v4

    .line 514
    const/high16 v9, 0x3f800000    # 1.0f

    .line 515
    .line 516
    goto :goto_e

    .line 517
    :cond_14
    if-nez v4, :cond_15

    .line 518
    .line 519
    add-int/lit8 v4, v1, -0x1

    .line 520
    .line 521
    sub-int/2addr v4, v6

    .line 522
    goto :goto_d

    .line 523
    :cond_15
    move v4, v6

    .line 524
    :goto_d
    int-to-float v4, v4

    .line 525
    add-int/lit8 v8, v1, -0x1

    .line 526
    .line 527
    int-to-float v8, v8

    .line 528
    div-float/2addr v4, v8

    .line 529
    mul-float v4, v4, v18

    .line 530
    .line 531
    add-float v8, v16, v4

    .line 532
    .line 533
    const/high16 v9, 0x3f800000    # 1.0f

    .line 534
    .line 535
    invoke-static {v9, v8}, Ljava/lang/Math;->min(FF)F

    .line 536
    .line 537
    .line 538
    move-result v8

    .line 539
    invoke-static {v4, v8, v7}, Lm3/n;->o(FFF)F

    .line 540
    .line 541
    .line 542
    move-result v4

    .line 543
    :goto_e
    invoke-virtual {v2}, Landroid/view/View;->getAlpha()F

    .line 544
    .line 545
    .line 546
    move-result v8

    .line 547
    cmpl-float v8, v8, v4

    .line 548
    .line 549
    if-eqz v8, :cond_16

    .line 550
    .line 551
    invoke-virtual {v2, v4}, Landroid/view/View;->setAlpha(F)V

    .line 552
    .line 553
    .line 554
    :cond_16
    iget v8, v0, Lt3/c;->f:F

    .line 555
    .line 556
    mul-float v8, v8, v13

    .line 557
    .line 558
    sub-float v4, v9, v4

    .line 559
    .line 560
    mul-float v4, v4, v8

    .line 561
    .line 562
    invoke-virtual {v2, v4}, Landroid/view/View;->setTranslationY(F)V

    .line 563
    .line 564
    .line 565
    :goto_f
    add-int/lit8 v6, v6, 0x1

    .line 566
    .line 567
    const/16 v19, 0x1

    .line 568
    .line 569
    goto :goto_c

    .line 570
    :cond_17
    return-void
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

.method public final d()V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lt3/c;->g()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Lt3/c;->c(F)V

    .line 6
    .line 7
    .line 8
    iget-boolean v0, p0, Lt3/c;->j:Z

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Lt3/c;->j:Z

    .line 14
    .line 15
    new-instance v0, Lt3/b;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-direct {v0, v1, p0}, Lt3/b;-><init>(ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lt3/c;->i:Lt3/b;

    .line 22
    .line 23
    iget-object v1, p0, Lt3/c;->F:Lt3/e;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    iget-object v7, p0, Lt3/c;->a:Landroid/view/animation/PathInterpolator;

    .line 30
    .line 31
    const/high16 v4, 0x3f800000    # 1.0f

    .line 32
    .line 33
    const-wide/16 v5, 0x170

    .line 34
    .line 35
    const/4 v3, 0x0

    .line 36
    move-object v2, p0

    .line 37
    invoke-virtual/range {v2 .. v7}, Lt3/c;->k(FFJLandroid/view/animation/PathInterpolator;)V

    .line 38
    .line 39
    .line 40
    return-void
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

.method public final e()V
    .locals 7

    .line 1
    invoke-virtual {p0}, Lt3/c;->h()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lt3/c;->f()V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0}, Lt3/c;->j(Z)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lt3/c;->i()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lt3/c;->j(Z)V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    iput v1, p0, Lt3/c;->p:F

    .line 19
    .line 20
    iget-object v2, p0, Lt3/c;->F:Lt3/e;

    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    iput-boolean v3, v2, Lt3/e;->n1:Z

    .line 24
    .line 25
    const/high16 v3, 0x3f800000    # 1.0f

    .line 26
    .line 27
    invoke-virtual {v2, v3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2, v3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2, v1}, Landroid/view/View;->setTranslationX(F)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2, v3}, Landroid/view/View;->setAlpha(F)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    const/4 v5, 0x0

    .line 47
    :goto_0
    if-ge v5, v4, :cond_1

    .line 48
    .line 49
    invoke-virtual {v2, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    if-eqz v6, :cond_0

    .line 54
    .line 55
    invoke-virtual {v6, v3}, Landroid/view/View;->setAlpha(F)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v6, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 59
    .line 60
    .line 61
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    iput-boolean v0, p0, Lt3/c;->l:Z

    .line 65
    .line 66
    iput-boolean v0, p0, Lt3/c;->k:Z

    .line 67
    .line 68
    return-void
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

.method public final f()V
    .locals 1

    .line 1
    iget-object v0, p0, Lt3/c;->g:Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lt3/c;->k:Z

    .line 13
    .line 14
    iget-object v0, p0, Lt3/c;->g:Landroid/animation/ValueAnimator;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 17
    .line 18
    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    iput-object v0, p0, Lt3/c;->g:Landroid/animation/ValueAnimator;

    .line 21
    .line 22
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

.method public final g()V
    .locals 5

    .line 1
    iget-object v0, p0, Lt3/c;->F:Lt3/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-lez v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    :goto_0
    int-to-float v1, v1

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    iget v1, v0, Lt3/e;->X0:I

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :goto_1
    const/high16 v2, 0x3f800000    # 1.0f

    .line 19
    .line 20
    invoke-static {v2, v1}, Ljava/lang/Math;->max(FF)F

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    iput v1, p0, Lt3/c;->q:F

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const/4 v3, 0x1

    .line 31
    if-lez v1, :cond_1

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    :goto_2
    int-to-float v1, v1

    .line 38
    goto :goto_3

    .line 39
    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    iget v1, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 50
    .line 51
    if-lez v1, :cond_2

    .line 52
    .line 53
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    iget v1, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    const/4 v1, 0x1

    .line 61
    goto :goto_2

    .line 62
    :goto_3
    invoke-static {v2, v1}, Ljava/lang/Math;->max(FF)F

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    iput v1, p0, Lt3/c;->r:F

    .line 67
    .line 68
    invoke-virtual {v0}, Landroid/view/View;->getPivotX()F

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    iget v4, p0, Lt3/c;->q:F

    .line 73
    .line 74
    div-float/2addr v1, v4

    .line 75
    invoke-static {v1}, Lm3/n;->b(F)F

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    iput v1, p0, Lt3/c;->s:F

    .line 80
    .line 81
    iget-boolean v1, p0, Lt3/c;->m:Z

    .line 82
    .line 83
    const/4 v4, 0x0

    .line 84
    if-eqz v1, :cond_3

    .line 85
    .line 86
    const/4 v2, 0x0

    .line 87
    :cond_3
    iput v2, p0, Lt3/c;->t:F

    .line 88
    .line 89
    iget-boolean v1, p0, Lt3/c;->n:Z

    .line 90
    .line 91
    if-eqz v1, :cond_4

    .line 92
    .line 93
    return-void

    .line 94
    :cond_4
    iput-boolean v3, p0, Lt3/c;->n:Z

    .line 95
    .line 96
    iget v1, v0, Lt3/e;->Y0:F

    .line 97
    .line 98
    cmpl-float v2, v1, v4

    .line 99
    .line 100
    if-lez v2, :cond_5

    .line 101
    .line 102
    goto :goto_4

    .line 103
    :cond_5
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getCornerRadius()F

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    :goto_4
    iput v1, p0, Lt3/c;->u:F

    .line 108
    .line 109
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getRefractionHeightFraction()F

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    iput v1, p0, Lt3/c;->v:F

    .line 114
    .line 115
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getRefractionAmountFraction()F

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    iput v1, p0, Lt3/c;->w:F

    .line 120
    .line 121
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getStrokeWidthPx()F

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    iput v1, p0, Lt3/c;->x:F

    .line 126
    .line 127
    const/high16 v1, -0x40800000    # -1.0f

    .line 128
    .line 129
    iput v1, p0, Lt3/c;->y:F

    .line 130
    .line 131
    iput v1, p0, Lt3/c;->z:F

    .line 132
    .line 133
    iput v1, p0, Lt3/c;->A:F

    .line 134
    .line 135
    iput v1, p0, Lt3/c;->B:F

    .line 136
    .line 137
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    if-eqz v1, :cond_7

    .line 142
    .line 143
    invoke-virtual {v0, v3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setMotionLodEnabled(Z)V

    .line 144
    .line 145
    .line 146
    iget-object v1, v0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 147
    .line 148
    if-eqz v1, :cond_6

    .line 149
    .line 150
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    goto :goto_5

    .line 155
    :cond_6
    const/4 v1, 0x0

    .line 156
    :goto_5
    if-eqz v1, :cond_7

    .line 157
    .line 158
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/DragLayer;->isBackdropTarget(Landroid/view/View;)Z

    .line 159
    .line 160
    .line 161
    move-result v2

    .line 162
    if-eqz v2, :cond_7

    .line 163
    .line 164
    invoke-virtual {v1, v3}, Lcom/anagh/openliquid/internal/DragLayer;->setFolderBackdropFrozen(Z)V

    .line 165
    .line 166
    .line 167
    :cond_7
    invoke-virtual {v0}, Landroid/view/View;->getOutlineProvider()Landroid/view/ViewOutlineProvider;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    iput-object v1, p0, Lt3/c;->D:Landroid/view/ViewOutlineProvider;

    .line 172
    .line 173
    invoke-virtual {v0}, Landroid/view/View;->getClipToOutline()Z

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    iput-boolean v1, p0, Lt3/c;->C:Z

    .line 178
    .line 179
    iget-object v1, p0, Lt3/c;->E:LB2/c;

    .line 180
    .line 181
    invoke-virtual {v0, v1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v0, v3}, Landroid/view/View;->setClipToOutline(Z)V

    .line 185
    .line 186
    .line 187
    return-void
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

.method public final h()V
    .locals 4

    .line 1
    iget-object v0, p0, Lt3/c;->h:LB/g;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object v2, p0, Lt3/c;->F:Lt3/e;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {v2}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    iget-object v3, p0, Lt3/c;->h:LB/g;

    .line 19
    .line 20
    invoke-virtual {v0, v3}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    iput-object v1, p0, Lt3/c;->h:LB/g;

    .line 24
    .line 25
    :cond_1
    iget-object v0, p0, Lt3/c;->i:Lt3/b;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    invoke-virtual {v2, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 30
    .line 31
    .line 32
    iput-object v1, p0, Lt3/c;->i:Lt3/b;

    .line 33
    .line 34
    :cond_2
    return-void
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
.end method

.method public final i()V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lt3/c;->j(Z)V

    .line 3
    .line 4
    .line 5
    iget-boolean v1, p0, Lt3/c;->n:Z

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iput-boolean v0, p0, Lt3/c;->n:Z

    .line 11
    .line 12
    const/high16 v1, -0x40800000    # -1.0f

    .line 13
    .line 14
    iput v1, p0, Lt3/c;->y:F

    .line 15
    .line 16
    iput v1, p0, Lt3/c;->z:F

    .line 17
    .line 18
    iput v1, p0, Lt3/c;->A:F

    .line 19
    .line 20
    iput v1, p0, Lt3/c;->B:F

    .line 21
    .line 22
    iget-object v1, p0, Lt3/c;->F:Lt3/e;

    .line 23
    .line 24
    const/high16 v2, 0x3f800000    # 1.0f

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 30
    .line 31
    .line 32
    iget-object v2, p0, Lt3/c;->D:Landroid/view/ViewOutlineProvider;

    .line 33
    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    sget-object v2, Landroid/view/ViewOutlineProvider;->BACKGROUND:Landroid/view/ViewOutlineProvider;

    .line 38
    .line 39
    :goto_0
    invoke-virtual {v1, v2}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 40
    .line 41
    .line 42
    iget-boolean v2, p0, Lt3/c;->C:Z

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Landroid/view/View;->setClipToOutline(Z)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Landroid/view/View;->invalidateOutline()V

    .line 48
    .line 49
    .line 50
    iget-object v2, v1, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 51
    .line 52
    const/4 v3, 0x0

    .line 53
    if-eqz v2, :cond_2

    .line 54
    .line 55
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    goto :goto_1

    .line 60
    :cond_2
    move-object v2, v3

    .line 61
    :goto_1
    if-eqz v2, :cond_3

    .line 62
    .line 63
    invoke-virtual {v2, v1}, Lcom/anagh/openliquid/internal/DragLayer;->isBackdropTarget(Landroid/view/View;)Z

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    if-eqz v4, :cond_3

    .line 68
    .line 69
    invoke-virtual {v2, v0}, Lcom/anagh/openliquid/internal/DragLayer;->setFolderBackdropFrozen(Z)V

    .line 70
    .line 71
    .line 72
    :cond_3
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    if-eqz v2, :cond_4

    .line 77
    .line 78
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setMotionLodEnabled(Z)V

    .line 79
    .line 80
    .line 81
    iget v0, p0, Lt3/c;->u:F

    .line 82
    .line 83
    iget v2, p0, Lt3/c;->v:F

    .line 84
    .line 85
    iget v4, p0, Lt3/c;->w:F

    .line 86
    .line 87
    iget v5, p0, Lt3/c;->x:F

    .line 88
    .line 89
    invoke-virtual {v1, v0, v2, v4, v5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->T(FFFF)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 93
    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_4
    iget-object v2, v1, Lt3/e;->q1:Landroid/graphics/drawable/GradientDrawable;

    .line 97
    .line 98
    if-eqz v2, :cond_5

    .line 99
    .line 100
    iget v4, p0, Lt3/c;->u:F

    .line 101
    .line 102
    invoke-virtual {v2, v4}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 103
    .line 104
    .line 105
    iget-object v2, v1, Lt3/e;->q1:Landroid/graphics/drawable/GradientDrawable;

    .line 106
    .line 107
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    invoke-virtual {v2, v0, v0, v4, v1}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 116
    .line 117
    .line 118
    :cond_5
    :goto_2
    iput-object v3, p0, Lt3/c;->D:Landroid/view/ViewOutlineProvider;

    .line 119
    .line 120
    return-void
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

.method public final j(Z)V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lt3/c;->o:Z

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :cond_0
    iput-boolean p1, p0, Lt3/c;->o:Z

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const/4 v1, 0x0

    .line 16
    :goto_0
    iget-object v2, p0, Lt3/c;->F:Lt3/e;

    .line 17
    .line 18
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    :goto_1
    if-ge v0, v3, :cond_4

    .line 23
    .line 24
    invoke-virtual {v2, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    if-eqz v4, :cond_3

    .line 29
    .line 30
    if-eqz p1, :cond_2

    .line 31
    .line 32
    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    const/16 v6, 0x8

    .line 37
    .line 38
    if-eq v5, v6, :cond_3

    .line 39
    .line 40
    :cond_2
    const/4 v5, 0x0

    .line 41
    invoke-virtual {v4, v1, v5}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 42
    .line 43
    .line 44
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_4
    :goto_2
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
    .line 108
.end method

.method public final k(FFJLandroid/view/animation/PathInterpolator;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lt3/c;->f()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lt3/c;->k:Z

    .line 6
    .line 7
    sub-float/2addr p2, p1

    .line 8
    const/4 v0, 0x2

    .line 9
    new-array v1, v0, [F

    .line 10
    .line 11
    fill-array-data v1, :array_0

    .line 12
    .line 13
    .line 14
    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iput-object v1, p0, Lt3/c;->g:Landroid/animation/ValueAnimator;

    .line 19
    .line 20
    invoke-virtual {v1, p3, p4}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, p5}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 24
    .line 25
    .line 26
    new-instance p3, Lcom/anagh/openliquid/internal/q;

    .line 27
    .line 28
    invoke-direct {p3, p0, p1, p2, v0}, Lcom/anagh/openliquid/internal/q;-><init>(Ljava/lang/Object;FFI)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, p3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 32
    .line 33
    .line 34
    new-instance p1, LB0/l;

    .line 35
    .line 36
    const/16 p2, 0x10

    .line 37
    .line 38
    invoke-direct {p1, p2, p0}, LB0/l;-><init>(ILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, p1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->start()V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    nop

    .line 49
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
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
