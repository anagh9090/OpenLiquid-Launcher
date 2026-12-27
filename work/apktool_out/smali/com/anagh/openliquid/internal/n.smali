.class public abstract Lcom/anagh/openliquid/internal/n;
.super Landroidx/recyclerview/widget/RecyclerView;
.source "SourceFile"

# interfaces
.implements Lr0/P;


# instance fields
.field public U0:I

.field public V0:F

.field public W0:Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;

.field public X0:I

.field public Y0:I

.field public Z0:I

.field public a1:Landroid/graphics/Rect;


# virtual methods
.method public abstract A0(I)V
.end method

.method public final b(Landroid/view/MotionEvent;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/n;->z0(Landroid/view/MotionEvent;)Z

    .line 2
    .line 3
    .line 4
    return-void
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final d(Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/n;->z0(Landroid/view/MotionEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 10

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/n;->A0(I)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/anagh/openliquid/internal/n;->W0:Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;

    .line 9
    .line 10
    iget-object v2, v1, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;->f:Landroid/graphics/Point;

    .line 11
    .line 12
    iget v3, v2, Landroid/graphics/Point;->x:I

    .line 13
    .line 14
    if-ltz v3, :cond_2

    .line 15
    .line 16
    iget v3, v2, Landroid/graphics/Point;->y:I

    .line 17
    .line 18
    if-gez v3, :cond_0

    .line 19
    .line 20
    goto/16 :goto_1

    .line 21
    .line 22
    :cond_0
    iget-object v9, v1, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;->n:Landroid/graphics/Paint;

    .line 23
    .line 24
    invoke-virtual {v9}, Landroid/graphics/Paint;->getAlpha()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-lez v3, :cond_1

    .line 29
    .line 30
    iget v2, v2, Landroid/graphics/Point;->x:I

    .line 31
    .line 32
    int-to-float v5, v2

    .line 33
    iget v3, v1, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;->j:I

    .line 34
    .line 35
    add-int/2addr v2, v3

    .line 36
    int-to-float v7, v2

    .line 37
    iget-object v2, v1, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;->a:Lcom/anagh/openliquid/internal/allapps/AllAppsRecyclerView;

    .line 38
    .line 39
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    int-to-float v8, v2

    .line 44
    const/4 v6, 0x0

    .line 45
    move-object v4, p1

    .line 46
    invoke-virtual/range {v4 .. v9}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    move-object v4, p1

    .line 51
    :goto_0
    iget-object p1, v1, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;->m:Landroid/graphics/Path;

    .line 52
    .line 53
    iget-object v2, v1, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;->g:Landroid/graphics/Paint;

    .line 54
    .line 55
    invoke-virtual {v4, p1, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 56
    .line 57
    .line 58
    iget-object p1, v1, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;->b:Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollPopup;

    .line 59
    .line 60
    iget v1, p1, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollPopup;->k:F

    .line 61
    .line 62
    const/4 v2, 0x0

    .line 63
    cmpl-float v1, v1, v2

    .line 64
    .line 65
    if-lez v1, :cond_2

    .line 66
    .line 67
    iget-object v1, p1, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollPopup;->h:Ljava/lang/String;

    .line 68
    .line 69
    if-eqz v1, :cond_2

    .line 70
    .line 71
    invoke-virtual {v4}, Landroid/graphics/Canvas;->save()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    iget-object v2, p1, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollPopup;->d:Landroid/graphics/Rect;

    .line 76
    .line 77
    iget v3, v2, Landroid/graphics/Rect;->left:I

    .line 78
    .line 79
    int-to-float v3, v3

    .line 80
    iget v5, v2, Landroid/graphics/Rect;->top:I

    .line 81
    .line 82
    int-to-float v5, v5

    .line 83
    invoke-virtual {v4, v3, v5}, Landroid/graphics/Canvas;->translate(FF)V

    .line 84
    .line 85
    .line 86
    iget-object v3, p1, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollPopup;->g:Landroid/graphics/Rect;

    .line 87
    .line 88
    invoke-virtual {v3, v2}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v3, v0, v0}, Landroid/graphics/Rect;->offsetTo(II)V

    .line 92
    .line 93
    .line 94
    iget-object v0, p1, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollPopup;->c:Landroid/graphics/drawable/Drawable;

    .line 95
    .line 96
    invoke-virtual {v0, v3}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 97
    .line 98
    .line 99
    iget v3, p1, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollPopup;->k:F

    .line 100
    .line 101
    const/high16 v5, 0x437f0000    # 255.0f

    .line 102
    .line 103
    mul-float v3, v3, v5

    .line 104
    .line 105
    float-to-int v3, v3

    .line 106
    invoke-virtual {v0, v3}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, v4}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 110
    .line 111
    .line 112
    iget-object v0, p1, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollPopup;->i:Landroid/graphics/Paint;

    .line 113
    .line 114
    iget v3, p1, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollPopup;->k:F

    .line 115
    .line 116
    mul-float v3, v3, v5

    .line 117
    .line 118
    float-to-int v3, v3

    .line 119
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 120
    .line 121
    .line 122
    iget-object v3, p1, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollPopup;->h:Ljava/lang/String;

    .line 123
    .line 124
    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    .line 125
    .line 126
    .line 127
    move-result v5

    .line 128
    iget-object p1, p1, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollPopup;->j:Landroid/graphics/Rect;

    .line 129
    .line 130
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    .line 131
    .line 132
    .line 133
    move-result v6

    .line 134
    sub-int/2addr v5, v6

    .line 135
    int-to-float v5, v5

    .line 136
    const/high16 v6, 0x40000000    # 2.0f

    .line 137
    .line 138
    div-float/2addr v5, v6

    .line 139
    invoke-virtual {v2}, Landroid/graphics/Rect;->height()I

    .line 140
    .line 141
    .line 142
    move-result v7

    .line 143
    int-to-float v7, v7

    .line 144
    invoke-virtual {v2}, Landroid/graphics/Rect;->height()I

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    sub-int/2addr v2, p1

    .line 153
    int-to-float p1, v2

    .line 154
    div-float/2addr p1, v6

    .line 155
    sub-float/2addr v7, p1

    .line 156
    invoke-virtual {v4, v3, v5, v7, v0}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v4, v1}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 160
    .line 161
    .line 162
    :cond_2
    :goto_1
    return-void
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
.end method

.method public final e(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public getAvailableScrollBarHeight()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/n;->getVisibleHeight()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/anagh/openliquid/internal/n;->W0:Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;

    .line 6
    .line 7
    iget v1, v1, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;->k:I

    .line 8
    .line 9
    sub-int/2addr v0, v1

    .line 10
    return v0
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

.method public getBackgroundPadding()Landroid/graphics/Rect;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/n;->a1:Landroid/graphics/Rect;

    .line 2
    .line 3
    return-object v0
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

.method public getMaxScrollbarWidth()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/n;->W0:Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;

    .line 2
    .line 3
    iget v0, v0, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;->i:I

    .line 4
    .line 5
    return v0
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

.method public getScrollBar()Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/n;->W0:Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;

    .line 2
    .line 3
    return-object v0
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

.method public getVisibleHeight()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/anagh/openliquid/internal/n;->a1:Landroid/graphics/Rect;

    .line 6
    .line 7
    iget v2, v1, Landroid/graphics/Rect;->top:I

    .line 8
    .line 9
    sub-int/2addr v0, v2

    .line 10
    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    .line 11
    .line 12
    sub-int/2addr v0, v1

    .line 13
    return v0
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

.method public final onFinishInflate()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onFinishInflate()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->A:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    return-void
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

.method public final x0(I)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/n;->y0(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    add-int/2addr p1, v0

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    add-int/2addr v0, p1

    .line 15
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/n;->getVisibleHeight()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    sub-int/2addr v0, p1

    .line 20
    return v0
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
.end method

.method public abstract y0(I)I
.end method

.method public final z0(Landroid/view/MotionEvent;)Z
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    float-to-int v1, v1

    .line 10
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    float-to-int v2, v2

    .line 15
    iget-object v3, p0, Lcom/anagh/openliquid/internal/n;->W0:Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    if-eq v0, v1, :cond_1

    .line 21
    .line 22
    const/4 v1, 0x2

    .line 23
    if-eq v0, v1, :cond_0

    .line 24
    .line 25
    const/4 v1, 0x3

    .line 26
    if-eq v0, v1, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput v2, p0, Lcom/anagh/openliquid/internal/n;->Z0:I

    .line 30
    .line 31
    iget v0, p0, Lcom/anagh/openliquid/internal/n;->X0:I

    .line 32
    .line 33
    iget v1, p0, Lcom/anagh/openliquid/internal/n;->Y0:I

    .line 34
    .line 35
    invoke-virtual {v3, v0, v1, v2, p1}, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;->a(IIILandroid/view/MotionEvent;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    move-object v0, p0

    .line 40
    check-cast v0, Lcom/anagh/openliquid/internal/allapps/AllAppsRecyclerView;

    .line 41
    .line 42
    iget-object v0, v0, Lcom/anagh/openliquid/internal/allapps/AllAppsRecyclerView;->c1:Lh3/b;

    .line 43
    .line 44
    iget-object v1, v0, Lh3/b;->k:Lh3/a;

    .line 45
    .line 46
    iget-object v2, v0, Lh3/b;->a:Lcom/anagh/openliquid/internal/allapps/AllAppsRecyclerView;

    .line 47
    .line 48
    invoke-virtual {v2, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 49
    .line 50
    .line 51
    iget-object v1, v0, Lh3/b;->l:Lh3/a;

    .line 52
    .line 53
    invoke-virtual {v2, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 54
    .line 55
    .line 56
    const/4 v1, 0x0

    .line 57
    iput-boolean v1, v0, Lh3/b;->f:Z

    .line 58
    .line 59
    iput-boolean v1, v0, Lh3/b;->g:Z

    .line 60
    .line 61
    const/4 v1, 0x0

    .line 62
    iput-object v1, v0, Lh3/b;->d:Ljava/lang/String;

    .line 63
    .line 64
    iput-object v1, v0, Lh3/b;->e:Ljava/lang/String;

    .line 65
    .line 66
    const/4 v1, -0x1

    .line 67
    iput v1, v0, Lh3/b;->c:I

    .line 68
    .line 69
    invoke-virtual {v0}, Lh3/b;->a()V

    .line 70
    .line 71
    .line 72
    iget-object v0, v0, Lh3/b;->h:Ljava/util/HashSet;

    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    .line 75
    .line 76
    .line 77
    iget v0, p0, Lcom/anagh/openliquid/internal/n;->X0:I

    .line 78
    .line 79
    iget v1, p0, Lcom/anagh/openliquid/internal/n;->Y0:I

    .line 80
    .line 81
    iget v2, p0, Lcom/anagh/openliquid/internal/n;->Z0:I

    .line 82
    .line 83
    invoke-virtual {v3, v0, v1, v2, p1}, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;->a(IIILandroid/view/MotionEvent;)V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_2
    iput v1, p0, Lcom/anagh/openliquid/internal/n;->X0:I

    .line 88
    .line 89
    iput v2, p0, Lcom/anagh/openliquid/internal/n;->Z0:I

    .line 90
    .line 91
    iput v2, p0, Lcom/anagh/openliquid/internal/n;->Y0:I

    .line 92
    .line 93
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-nez v0, :cond_3

    .line 98
    .line 99
    iget v0, p0, Lcom/anagh/openliquid/internal/n;->U0:I

    .line 100
    .line 101
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    int-to-float v0, v0

    .line 106
    iget v1, p0, Lcom/anagh/openliquid/internal/n;->V0:F

    .line 107
    .line 108
    cmpg-float v0, v0, v1

    .line 109
    .line 110
    if-gez v0, :cond_3

    .line 111
    .line 112
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getScrollState()I

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_3

    .line 117
    .line 118
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->w0()V

    .line 119
    .line 120
    .line 121
    :cond_3
    iget v0, p0, Lcom/anagh/openliquid/internal/n;->X0:I

    .line 122
    .line 123
    iget v1, p0, Lcom/anagh/openliquid/internal/n;->Y0:I

    .line 124
    .line 125
    iget v2, p0, Lcom/anagh/openliquid/internal/n;->Z0:I

    .line 126
    .line 127
    invoke-virtual {v3, v0, v1, v2, p1}, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;->a(IIILandroid/view/MotionEvent;)V

    .line 128
    .line 129
    .line 130
    :goto_0
    iget-boolean p1, v3, Lcom/anagh/openliquid/internal/BaseRecyclerViewFastScrollBar;->r:Z

    .line 131
    .line 132
    return p1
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
.end method
