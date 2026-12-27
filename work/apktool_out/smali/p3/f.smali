.class public final Lp3/f;
.super Lr0/e0;
.source "SourceFile"


# instance fields
.field public final E:Lcom/anagh/openliquid/internal/util/DeleteCircleView;

.field public F:Landroid/animation/ObjectAnimator;

.field public final synthetic G:Lp3/g;


# direct methods
.method public constructor <init>(Lp3/g;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp3/f;->G:Lp3/g;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lr0/e0;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    const p1, 0x7f0a0221

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lcom/anagh/openliquid/internal/util/DeleteCircleView;

    .line 14
    .line 15
    iput-object p1, p0, Lp3/f;->E:Lcom/anagh/openliquid/internal/util/DeleteCircleView;

    .line 16
    .line 17
    return-void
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

.method public static G(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    instance-of v0, p0, LD3/y;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    check-cast p0, LD3/y;

    .line 13
    .line 14
    invoke-virtual {p0}, LD3/y;->k0()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    instance-of v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 19
    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    check-cast p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->a0()V

    .line 31
    .line 32
    .line 33
    :cond_2
    :goto_0
    return-void
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method


# virtual methods
.method public final F()V
    .locals 3

    .line 1
    iget-object v0, p0, Lp3/f;->E:Lcom/anagh/openliquid/internal/util/DeleteCircleView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/16 v1, 0x8

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-virtual {v0, v1, v2}, Lcom/anagh/openliquid/internal/util/DeleteCircleView;->b(IZ)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lp3/f;->F:Landroid/animation/ObjectAnimator;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 16
    .line 17
    .line 18
    :cond_1
    iget-object v0, p0, Lr0/e0;->k:Landroid/view/View;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {v0, v1}, Landroid/view/View;->setRotation(F)V

    .line 22
    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-virtual {v0, v1, v2}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-lez v1, :cond_2

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-lez v1, :cond_2

    .line 40
    .line 41
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    int-to-float v1, v1

    .line 46
    const/high16 v2, 0x40000000    # 2.0f

    .line 47
    .line 48
    div-float/2addr v1, v2

    .line 49
    invoke-virtual {v0, v1}, Landroid/view/View;->setPivotX(F)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    int-to-float v1, v1

    .line 57
    div-float/2addr v1, v2

    .line 58
    invoke-virtual {v0, v1}, Landroid/view/View;->setPivotY(F)V

    .line 59
    .line 60
    .line 61
    :cond_2
    invoke-static {v0}, Lp3/f;->G(Landroid/view/View;)V

    .line 62
    .line 63
    .line 64
    return-void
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

.method public final H()V
    .locals 9

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object v3, p0, Lp3/f;->E:Lcom/anagh/openliquid/internal/util/DeleteCircleView;

    .line 5
    .line 6
    if-eqz v3, :cond_0

    .line 7
    .line 8
    invoke-virtual {v3, v2, v1}, Lcom/anagh/openliquid/internal/util/DeleteCircleView;->b(IZ)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v3, p0, Lp3/f;->F:Landroid/animation/ObjectAnimator;

    .line 12
    .line 13
    iget-object v4, p0, Lr0/e0;->k:Landroid/view/View;

    .line 14
    .line 15
    if-eqz v3, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 19
    .line 20
    .line 21
    move-result-wide v5

    .line 22
    const-wide v7, 0x3fb99999a0000000L    # 0.10000000149011612

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    mul-double v5, v5, v7

    .line 28
    .line 29
    double-to-float v3, v5

    .line 30
    const v5, -0x40f9f56e

    .line 31
    .line 32
    .line 33
    add-float/2addr v3, v5

    .line 34
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 35
    .line 36
    .line 37
    move-result-wide v5

    .line 38
    mul-double v5, v5, v7

    .line 39
    .line 40
    double-to-float v5, v5

    .line 41
    const v6, 0x3f060a92

    .line 42
    .line 43
    .line 44
    add-float/2addr v5, v6

    .line 45
    const-string v6, "rotation"

    .line 46
    .line 47
    new-array v7, v0, [F

    .line 48
    .line 49
    aput v3, v7, v2

    .line 50
    .line 51
    aput v5, v7, v1

    .line 52
    .line 53
    invoke-static {v6, v7}, Landroid/animation/PropertyValuesHolder;->ofFloat(Ljava/lang/String;[F)Landroid/animation/PropertyValuesHolder;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    new-array v1, v1, [Landroid/animation/PropertyValuesHolder;

    .line 58
    .line 59
    aput-object v3, v1, v2

    .line 60
    .line 61
    invoke-static {v4, v1}, Lcom/anagh/openliquid/internal/S1;->c(Landroid/view/View;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    iput-object v1, p0, Lp3/f;->F:Landroid/animation/ObjectAnimator;

    .line 66
    .line 67
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 68
    .line 69
    .line 70
    move-result-wide v2

    .line 71
    const-wide/high16 v5, 0x4042000000000000L    # 36.0

    .line 72
    .line 73
    mul-double v2, v2, v5

    .line 74
    .line 75
    const-wide v5, 0x405c400000000000L    # 113.0

    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    add-double/2addr v2, v5

    .line 81
    double-to-long v2, v2

    .line 82
    invoke-virtual {v1, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 83
    .line 84
    .line 85
    iget-object v1, p0, Lp3/f;->F:Landroid/animation/ObjectAnimator;

    .line 86
    .line 87
    const/4 v2, -0x1

    .line 88
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 89
    .line 90
    .line 91
    iget-object v1, p0, Lp3/f;->F:Landroid/animation/ObjectAnimator;

    .line 92
    .line 93
    invoke-virtual {v1, v0}, Landroid/animation/ValueAnimator;->setRepeatMode(I)V

    .line 94
    .line 95
    .line 96
    iget-object v0, p0, Lp3/f;->F:Landroid/animation/ObjectAnimator;

    .line 97
    .line 98
    new-instance v1, Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 99
    .line 100
    invoke-direct {v1}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, Lp3/f;->F:Landroid/animation/ObjectAnimator;

    .line 107
    .line 108
    new-instance v1, LD3/k;

    .line 109
    .line 110
    const/16 v2, 0xa

    .line 111
    .line 112
    invoke-direct {v1, v2, p0}, LD3/k;-><init>(ILjava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 116
    .line 117
    .line 118
    :goto_0
    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    if-lez v0, :cond_2

    .line 127
    .line 128
    if-lez v1, :cond_2

    .line 129
    .line 130
    int-to-float v0, v0

    .line 131
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 132
    .line 133
    .line 134
    move-result-wide v2

    .line 135
    double-to-float v2, v2

    .line 136
    const v3, 0x3e99999a    # 0.3f

    .line 137
    .line 138
    .line 139
    mul-float v2, v2, v3

    .line 140
    .line 141
    const v5, 0x3eb33333    # 0.35f

    .line 142
    .line 143
    .line 144
    add-float/2addr v2, v5

    .line 145
    mul-float v2, v2, v0

    .line 146
    .line 147
    invoke-virtual {v4, v2}, Landroid/view/View;->setPivotX(F)V

    .line 148
    .line 149
    .line 150
    int-to-float v0, v1

    .line 151
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 152
    .line 153
    .line 154
    move-result-wide v1

    .line 155
    double-to-float v1, v1

    .line 156
    mul-float v1, v1, v3

    .line 157
    .line 158
    add-float/2addr v1, v5

    .line 159
    mul-float v1, v1, v0

    .line 160
    .line 161
    invoke-virtual {v4, v1}, Landroid/view/View;->setPivotY(F)V

    .line 162
    .line 163
    .line 164
    goto :goto_1

    .line 165
    :cond_2
    new-instance v0, LB3/l;

    .line 166
    .line 167
    const/16 v1, 0x1c

    .line 168
    .line 169
    invoke-direct {v0, v1, p0}, LB3/l;-><init>(ILjava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v4, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 173
    .line 174
    .line 175
    :goto_1
    iget-object v0, p0, Lp3/f;->F:Landroid/animation/ObjectAnimator;

    .line 176
    .line 177
    if-eqz v0, :cond_3

    .line 178
    .line 179
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 180
    .line 181
    .line 182
    move-result v0

    .line 183
    if-nez v0, :cond_3

    .line 184
    .line 185
    iget-object v0, p0, Lp3/f;->F:Landroid/animation/ObjectAnimator;

    .line 186
    .line 187
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    .line 188
    .line 189
    .line 190
    :cond_3
    return-void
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
