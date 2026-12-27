.class public final synthetic Lcom/anagh/openliquid/internal/C2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/internal/C2;->k:I

    iput-object p2, p0, Lcom/anagh/openliquid/internal/C2;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 11

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/C2;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/C2;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/anagh/openliquid/internal/V2;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Ljava/lang/Float;

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    const/4 v1, 0x0

    .line 24
    :goto_0
    iget v2, v0, Lcom/anagh/openliquid/internal/V2;->H:I

    .line 25
    .line 26
    if-ge v1, v2, :cond_8

    .line 27
    .line 28
    iget-object v2, v0, Lcom/anagh/openliquid/internal/V2;->B:[Landroid/view/View;

    .line 29
    .line 30
    aget-object v2, v2, v1

    .line 31
    .line 32
    if-nez v2, :cond_0

    .line 33
    .line 34
    goto/16 :goto_1

    .line 35
    .line 36
    :cond_0
    iget-object v3, v0, Lcom/anagh/openliquid/internal/V2;->F:[F

    .line 37
    .line 38
    aget v3, v3, v1

    .line 39
    .line 40
    cmpg-float v4, p1, v3

    .line 41
    .line 42
    if-gtz v4, :cond_1

    .line 43
    .line 44
    goto/16 :goto_1

    .line 45
    .line 46
    :cond_1
    sub-float v3, p1, v3

    .line 47
    .line 48
    const v4, 0x3f421084

    .line 49
    .line 50
    .line 51
    div-float/2addr v3, v4

    .line 52
    const/high16 v4, 0x3f800000    # 1.0f

    .line 53
    .line 54
    cmpl-float v5, v3, v4

    .line 55
    .line 56
    if-ltz v5, :cond_6

    .line 57
    .line 58
    invoke-virtual {v2}, Landroid/view/View;->getAlpha()F

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    cmpl-float v3, v3, v4

    .line 63
    .line 64
    if-eqz v3, :cond_2

    .line 65
    .line 66
    invoke-virtual {v2, v4}, Landroid/view/View;->setAlpha(F)V

    .line 67
    .line 68
    .line 69
    :cond_2
    invoke-virtual {v2}, Landroid/view/View;->getTranslationX()F

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    const/4 v5, 0x0

    .line 74
    cmpl-float v3, v3, v5

    .line 75
    .line 76
    if-eqz v3, :cond_3

    .line 77
    .line 78
    invoke-virtual {v2, v5}, Landroid/view/View;->setTranslationX(F)V

    .line 79
    .line 80
    .line 81
    :cond_3
    invoke-virtual {v2}, Landroid/view/View;->getTranslationY()F

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    cmpl-float v3, v3, v5

    .line 86
    .line 87
    if-eqz v3, :cond_4

    .line 88
    .line 89
    invoke-virtual {v2, v5}, Landroid/view/View;->setTranslationY(F)V

    .line 90
    .line 91
    .line 92
    :cond_4
    invoke-virtual {v2}, Landroid/view/View;->getScaleX()F

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    cmpl-float v3, v3, v4

    .line 97
    .line 98
    if-eqz v3, :cond_5

    .line 99
    .line 100
    invoke-virtual {v2, v4}, Landroid/view/View;->setScaleX(F)V

    .line 101
    .line 102
    .line 103
    :cond_5
    invoke-virtual {v2}, Landroid/view/View;->getScaleY()F

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    cmpl-float v3, v3, v4

    .line 108
    .line 109
    if-eqz v3, :cond_7

    .line 110
    .line 111
    invoke-virtual {v2, v4}, Landroid/view/View;->setScaleY(F)V

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_6
    sget-object v5, Lcom/anagh/openliquid/internal/V2;->N:Landroid/view/animation/PathInterpolator;

    .line 116
    .line 117
    invoke-virtual {v5, v3}, Landroid/view/animation/PathInterpolator;->getInterpolation(F)F

    .line 118
    .line 119
    .line 120
    move-result v5

    .line 121
    sub-float v5, v4, v5

    .line 122
    .line 123
    iget-object v6, v0, Lcom/anagh/openliquid/internal/V2;->C:[F

    .line 124
    .line 125
    aget v6, v6, v1

    .line 126
    .line 127
    mul-float v6, v6, v5

    .line 128
    .line 129
    invoke-virtual {v2, v6}, Landroid/view/View;->setTranslationX(F)V

    .line 130
    .line 131
    .line 132
    iget-object v6, v0, Lcom/anagh/openliquid/internal/V2;->D:[F

    .line 133
    .line 134
    aget v6, v6, v1

    .line 135
    .line 136
    mul-float v6, v6, v5

    .line 137
    .line 138
    invoke-virtual {v2, v6}, Landroid/view/View;->setTranslationY(F)V

    .line 139
    .line 140
    .line 141
    iget-object v6, v0, Lcom/anagh/openliquid/internal/V2;->E:[F

    .line 142
    .line 143
    aget v6, v6, v1

    .line 144
    .line 145
    sub-float/2addr v6, v4

    .line 146
    mul-float v6, v6, v5

    .line 147
    .line 148
    add-float/2addr v6, v4

    .line 149
    invoke-virtual {v2, v6}, Landroid/view/View;->setScaleX(F)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v2, v6}, Landroid/view/View;->setScaleY(F)V

    .line 153
    .line 154
    .line 155
    const v5, 0x3feccccd    # 1.85f

    .line 156
    .line 157
    .line 158
    mul-float v3, v3, v5

    .line 159
    .line 160
    invoke-static {v4, v3}, Ljava/lang/Math;->min(FF)F

    .line 161
    .line 162
    .line 163
    move-result v3

    .line 164
    mul-float v4, v3, v3

    .line 165
    .line 166
    const/high16 v5, 0x40000000    # 2.0f

    .line 167
    .line 168
    mul-float v3, v3, v5

    .line 169
    .line 170
    const/high16 v5, 0x40400000    # 3.0f

    .line 171
    .line 172
    sub-float/2addr v5, v3

    .line 173
    mul-float v5, v5, v4

    .line 174
    .line 175
    invoke-virtual {v2, v5}, Landroid/view/View;->setAlpha(F)V

    .line 176
    .line 177
    .line 178
    :cond_7
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 179
    .line 180
    goto/16 :goto_0

    .line 181
    .line 182
    :cond_8
    return-void

    .line 183
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/C2;->l:Ljava/lang/Object;

    .line 184
    .line 185
    check-cast v0, Lcom/anagh/openliquid/internal/D2;

    .line 186
    .line 187
    iget-object v1, v0, Lcom/anagh/openliquid/internal/D2;->b:Lcom/anagh/openliquid/internal/util/AppTransitionOverlayView;

    .line 188
    .line 189
    if-eqz v1, :cond_b

    .line 190
    .line 191
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/D2;->q:Z

    .line 192
    .line 193
    if-nez v1, :cond_9

    .line 194
    .line 195
    goto :goto_3

    .line 196
    :cond_9
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 197
    .line 198
    .line 199
    move-result p1

    .line 200
    const/high16 v1, 0x3f800000    # 1.0f

    .line 201
    .line 202
    sub-float p1, v1, p1

    .line 203
    .line 204
    mul-float v2, p1, p1

    .line 205
    .line 206
    mul-float v2, v2, p1

    .line 207
    .line 208
    iget p1, v0, Lcom/anagh/openliquid/internal/D2;->s:F

    .line 209
    .line 210
    iget v3, v0, Lcom/anagh/openliquid/internal/D2;->w:F

    .line 211
    .line 212
    invoke-static {v3, p1, v2, p1}, Lw3/a0;->a(FFFF)F

    .line 213
    .line 214
    .line 215
    move-result v5

    .line 216
    iget p1, v0, Lcom/anagh/openliquid/internal/D2;->t:F

    .line 217
    .line 218
    iget v3, v0, Lcom/anagh/openliquid/internal/D2;->x:F

    .line 219
    .line 220
    invoke-static {v3, p1, v2, p1}, Lw3/a0;->a(FFFF)F

    .line 221
    .line 222
    .line 223
    move-result v6

    .line 224
    iget p1, v0, Lcom/anagh/openliquid/internal/D2;->u:F

    .line 225
    .line 226
    iget v3, v0, Lcom/anagh/openliquid/internal/D2;->y:F

    .line 227
    .line 228
    invoke-static {v3, p1, v2, p1}, Lw3/a0;->a(FFFF)F

    .line 229
    .line 230
    .line 231
    move-result v7

    .line 232
    iget p1, v0, Lcom/anagh/openliquid/internal/D2;->v:F

    .line 233
    .line 234
    iget v3, v0, Lcom/anagh/openliquid/internal/D2;->z:F

    .line 235
    .line 236
    invoke-static {v3, p1, v2, p1}, Lw3/a0;->a(FFFF)F

    .line 237
    .line 238
    .line 239
    move-result v8

    .line 240
    const p1, 0x3e3851ec    # 0.18f

    .line 241
    .line 242
    .line 243
    sub-float p1, v2, p1

    .line 244
    .line 245
    const v3, 0x3ed70a3d    # 0.42f

    .line 246
    .line 247
    .line 248
    div-float/2addr p1, v3

    .line 249
    const/4 v4, 0x0

    .line 250
    cmpg-float v9, p1, v4

    .line 251
    .line 252
    if-gtz v9, :cond_a

    .line 253
    .line 254
    goto :goto_2

    .line 255
    :cond_a
    invoke-static {v1, p1}, Ljava/lang/Math;->min(FF)F

    .line 256
    .line 257
    .line 258
    move-result v4

    .line 259
    :goto_2
    mul-float p1, v4, v4

    .line 260
    .line 261
    const/high16 v9, 0x40000000    # 2.0f

    .line 262
    .line 263
    mul-float v4, v4, v9

    .line 264
    .line 265
    const/high16 v9, 0x40400000    # 3.0f

    .line 266
    .line 267
    sub-float/2addr v9, v4

    .line 268
    mul-float v9, v9, p1

    .line 269
    .line 270
    const p1, 0x3f4ccccd    # 0.8f

    .line 271
    .line 272
    .line 273
    mul-float v9, v9, p1

    .line 274
    .line 275
    mul-float v2, v2, v3

    .line 276
    .line 277
    add-float v10, v2, v1

    .line 278
    .line 279
    iget-object v4, v0, Lcom/anagh/openliquid/internal/D2;->b:Lcom/anagh/openliquid/internal/util/AppTransitionOverlayView;

    .line 280
    .line 281
    invoke-virtual/range {v4 .. v10}, Lcom/anagh/openliquid/internal/util/AppTransitionOverlayView;->updateFrame(FFFFFF)V

    .line 282
    .line 283
    .line 284
    :cond_b
    :goto_3
    return-void

    .line 285
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
.end method
