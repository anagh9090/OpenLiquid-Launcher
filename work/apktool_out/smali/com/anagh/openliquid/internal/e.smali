.class public final Lcom/anagh/openliquid/internal/e;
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
    iput p1, p0, Lcom/anagh/openliquid/internal/e;->k:I

    iput-object p2, p0, Lcom/anagh/openliquid/internal/e;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 6

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/e;->l:Ljava/lang/Object;

    .line 4
    .line 5
    iget v2, p0, Lcom/anagh/openliquid/internal/e;->k:I

    .line 6
    .line 7
    packed-switch v2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Ljava/lang/Float;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    check-cast v1, Lcom/anagh/openliquid/internal/DragLayer;

    .line 21
    .line 22
    invoke-virtual {v1, p1}, Lcom/anagh/openliquid/internal/DragLayer;->setBackgroundAlpha(F)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_0
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Ljava/lang/Float;

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    sget-object v2, Lcom/anagh/openliquid/internal/M0;->h:Landroid/graphics/RectF;

    .line 37
    .line 38
    const v2, 0x3e4ccccd    # 0.2f

    .line 39
    .line 40
    .line 41
    mul-float p1, p1, v2

    .line 42
    .line 43
    add-float/2addr p1, v0

    .line 44
    sget v0, Lcom/anagh/openliquid/internal/M0;->k:I

    .line 45
    .line 46
    int-to-float v0, v0

    .line 47
    mul-float p1, p1, v0

    .line 48
    .line 49
    check-cast v1, Lcom/anagh/openliquid/internal/M0;

    .line 50
    .line 51
    iput p1, v1, Lcom/anagh/openliquid/internal/M0;->d:F

    .line 52
    .line 53
    iget-object p1, v1, Lcom/anagh/openliquid/internal/M0;->c:Lcom/anagh/openliquid/internal/CellLayout;

    .line 54
    .line 55
    if-eqz p1, :cond_0

    .line 56
    .line 57
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 58
    .line 59
    .line 60
    :cond_0
    return-void

    .line 61
    :pswitch_1
    check-cast v1, Lcom/anagh/openliquid/internal/o0;

    .line 62
    .line 63
    iget-object p1, v1, Lcom/anagh/openliquid/internal/o0;->l:Landroid/graphics/Paint;

    .line 64
    .line 65
    new-instance v0, Landroid/graphics/ColorMatrixColorFilter;

    .line 66
    .line 67
    iget-object v2, v1, Lcom/anagh/openliquid/internal/o0;->x:[F

    .line 68
    .line 69
    invoke-direct {v0, v2}, Landroid/graphics/ColorMatrixColorFilter;-><init>([F)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1}, Landroid/view/View;->invalidate()V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :pswitch_2
    check-cast v1, Lcom/anagh/openliquid/internal/M;

    .line 80
    .line 81
    :try_start_0
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    check-cast p1, Ljava/lang/Float;

    .line 86
    .line 87
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    iget v2, v1, Lcom/anagh/openliquid/internal/M;->h:I

    .line 92
    .line 93
    if-nez v2, :cond_1

    .line 94
    .line 95
    iget-boolean v2, v1, Lcom/anagh/openliquid/internal/M;->i:Z

    .line 96
    .line 97
    if-eqz v2, :cond_1

    .line 98
    .line 99
    const/high16 v2, 0x3f800000    # 1.0f

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :catchall_0
    move-exception p1

    .line 103
    goto :goto_1

    .line 104
    :cond_1
    move v2, p1

    .line 105
    :goto_0
    iget v3, v1, Lcom/anagh/openliquid/internal/M;->b:F

    .line 106
    .line 107
    mul-float v3, v3, v2

    .line 108
    .line 109
    sub-float v4, v0, v2

    .line 110
    .line 111
    iget v5, v1, Lcom/anagh/openliquid/internal/M;->d:F

    .line 112
    .line 113
    mul-float v5, v5, v4

    .line 114
    .line 115
    add-float/2addr v3, v5

    .line 116
    iget v5, v1, Lcom/anagh/openliquid/internal/M;->c:F

    .line 117
    .line 118
    mul-float v2, v2, v5

    .line 119
    .line 120
    iget v5, v1, Lcom/anagh/openliquid/internal/M;->e:F

    .line 121
    .line 122
    mul-float v4, v4, v5

    .line 123
    .line 124
    add-float/2addr v2, v4

    .line 125
    iget-object v4, v1, Lcom/anagh/openliquid/internal/M;->a:Landroid/view/View;

    .line 126
    .line 127
    invoke-virtual {v4, v3}, Landroid/view/View;->setTranslationX(F)V

    .line 128
    .line 129
    .line 130
    iget-object v3, v1, Lcom/anagh/openliquid/internal/M;->a:Landroid/view/View;

    .line 131
    .line 132
    invoke-virtual {v3, v2}, Landroid/view/View;->setTranslationY(F)V

    .line 133
    .line 134
    .line 135
    iget v2, v1, Lcom/anagh/openliquid/internal/M;->f:F

    .line 136
    .line 137
    mul-float v2, v2, p1

    .line 138
    .line 139
    sub-float/2addr v0, p1

    .line 140
    iget p1, v1, Lcom/anagh/openliquid/internal/M;->g:F

    .line 141
    .line 142
    mul-float v0, v0, p1

    .line 143
    .line 144
    add-float/2addr v2, v0

    .line 145
    iget-object p1, v1, Lcom/anagh/openliquid/internal/M;->a:Landroid/view/View;

    .line 146
    .line 147
    invoke-virtual {p1, v2}, Landroid/view/View;->setScaleX(F)V

    .line 148
    .line 149
    .line 150
    iget-object p1, v1, Lcom/anagh/openliquid/internal/M;->a:Landroid/view/View;

    .line 151
    .line 152
    invoke-virtual {p1, v2}, Landroid/view/View;->setScaleY(F)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 153
    .line 154
    .line 155
    goto :goto_2

    .line 156
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    :goto_2
    return-void

    .line 160
    :pswitch_3
    check-cast v1, Lcom/anagh/openliquid/internal/ButtonDropTarget;

    .line 161
    .line 162
    iget-object p1, v1, Lcom/anagh/openliquid/internal/ButtonDropTarget;->s:Landroid/graphics/drawable/Drawable;

    .line 163
    .line 164
    new-instance v0, Landroid/graphics/ColorMatrixColorFilter;

    .line 165
    .line 166
    iget-object v2, v1, Lcom/anagh/openliquid/internal/ButtonDropTarget;->w:Landroid/graphics/ColorMatrix;

    .line 167
    .line 168
    invoke-direct {v0, v2}, Landroid/graphics/ColorMatrixColorFilter;-><init>(Landroid/graphics/ColorMatrix;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v1}, Landroid/view/View;->invalidate()V

    .line 175
    .line 176
    .line 177
    return-void

    .line 178
    :pswitch_4
    check-cast v1, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;

    .line 179
    .line 180
    iget-object v0, v1, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;->g:Landroid/graphics/Paint;

    .line 181
    .line 182
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    check-cast p1, Ljava/lang/Integer;

    .line 187
    .line 188
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 189
    .line 190
    .line 191
    move-result p1

    .line 192
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 193
    .line 194
    .line 195
    iget-object p1, v1, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;->a:Lcom/anagh/openliquid/internal/allapps/AllAppsRecyclerView;

    .line 196
    .line 197
    iget-object v0, v1, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;->f:Landroid/graphics/Point;

    .line 198
    .line 199
    iget v2, v0, Landroid/graphics/Point;->x:I

    .line 200
    .line 201
    iget v0, v0, Landroid/graphics/Point;->y:I

    .line 202
    .line 203
    iget v3, v1, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;->j:I

    .line 204
    .line 205
    add-int/2addr v3, v2

    .line 206
    iget v1, v1, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;->k:I

    .line 207
    .line 208
    add-int/2addr v1, v0

    .line 209
    invoke-virtual {p1, v2, v0, v3, v1}, Landroid/view/View;->invalidate(IIII)V

    .line 210
    .line 211
    .line 212
    return-void

    .line 213
    :pswitch_5
    check-cast v1, Lcom/anagh/openliquid/internal/f;

    .line 214
    .line 215
    invoke-virtual {v1}, Landroid/view/View;->requestLayout()V

    .line 216
    .line 217
    .line 218
    return-void

    .line 219
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
