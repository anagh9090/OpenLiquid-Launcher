.class public final synthetic Lcom/anagh/openliquid/internal/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# instance fields
.field public final synthetic k:Lcom/anagh/openliquid/internal/BlurScreenLayout;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/BlurScreenLayout;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/p;->k:Lcom/anagh/openliquid/internal/BlurScreenLayout;

    return-void
.end method


# virtual methods
.method public final onPreDraw()Z
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/p;->k:Lcom/anagh/openliquid/internal/BlurScreenLayout;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_6

    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v3, 0x0

    .line 13
    if-eqz v1, :cond_5

    .line 14
    .line 15
    iget-object v1, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 16
    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    goto/16 :goto_0

    .line 20
    .line 21
    :cond_0
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    goto/16 :goto_0

    .line 28
    .line 29
    :cond_1
    iget-object v4, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 30
    .line 31
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    instance-of v5, v4, Landroid/view/View;

    .line 36
    .line 37
    if-nez v5, :cond_2

    .line 38
    .line 39
    goto/16 :goto_0

    .line 40
    .line 41
    :cond_2
    check-cast v4, Landroid/view/View;

    .line 42
    .line 43
    iget-object v5, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->w:[I

    .line 44
    .line 45
    invoke-virtual {v1, v4, v5}, Lcom/anagh/openliquid/internal/DragLayer;->getLocationInDragLayer(Landroid/view/View;[I)F

    .line 46
    .line 47
    .line 48
    iget-object v4, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->x:[I

    .line 49
    .line 50
    invoke-virtual {v1, v0, v4}, Lcom/anagh/openliquid/internal/DragLayer;->getLocationInDragLayer(Landroid/view/View;[I)F

    .line 51
    .line 52
    .line 53
    aget v1, v5, v3

    .line 54
    .line 55
    iget-object v6, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 56
    .line 57
    invoke-virtual {v6}, Landroid/view/View;->getLeft()I

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    add-int/2addr v6, v1

    .line 62
    iget-object v1, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 63
    .line 64
    invoke-virtual {v1}, Landroid/view/View;->getScrollX()I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    sub-int/2addr v6, v1

    .line 69
    aget v1, v4, v3

    .line 70
    .line 71
    sub-int/2addr v6, v1

    .line 72
    int-to-float v1, v6

    .line 73
    aget v5, v5, v2

    .line 74
    .line 75
    iget-object v6, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 76
    .line 77
    invoke-virtual {v6}, Landroid/view/View;->getTop()I

    .line 78
    .line 79
    .line 80
    move-result v6

    .line 81
    add-int/2addr v6, v5

    .line 82
    iget-object v5, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 83
    .line 84
    invoke-virtual {v5}, Landroid/view/View;->getScrollY()I

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    sub-int/2addr v6, v5

    .line 89
    aget v4, v4, v2

    .line 90
    .line 91
    sub-int/2addr v6, v4

    .line 92
    int-to-float v4, v6

    .line 93
    iget-object v5, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 94
    .line 95
    invoke-virtual {v5}, Landroid/view/View;->getScaleX()F

    .line 96
    .line 97
    .line 98
    move-result v5

    .line 99
    iget-object v6, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 100
    .line 101
    invoke-virtual {v6}, Landroid/view/View;->getScaleY()F

    .line 102
    .line 103
    .line 104
    move-result v6

    .line 105
    iget-object v7, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 106
    .line 107
    invoke-virtual {v7}, Landroid/view/View;->getTranslationX()F

    .line 108
    .line 109
    .line 110
    move-result v7

    .line 111
    iget-object v8, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 112
    .line 113
    invoke-virtual {v8}, Landroid/view/View;->getTranslationY()F

    .line 114
    .line 115
    .line 116
    move-result v8

    .line 117
    iget-object v9, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 118
    .line 119
    invoke-virtual {v9}, Landroid/view/View;->getRotation()F

    .line 120
    .line 121
    .line 122
    move-result v9

    .line 123
    iget-object v10, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 124
    .line 125
    invoke-virtual {v10}, Landroid/view/View;->getAlpha()F

    .line 126
    .line 127
    .line 128
    move-result v10

    .line 129
    iget-object v11, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 130
    .line 131
    invoke-virtual {v11}, Landroid/view/View;->getVisibility()I

    .line 132
    .line 133
    .line 134
    move-result v11

    .line 135
    iget-object v12, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 136
    .line 137
    invoke-virtual {v12}, Landroid/view/View;->isDirty()Z

    .line 138
    .line 139
    .line 140
    move-result v12

    .line 141
    if-nez v12, :cond_3

    .line 142
    .line 143
    iget v12, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->y:F

    .line 144
    .line 145
    invoke-static {v1, v12}, Ljava/lang/Float;->compare(FF)I

    .line 146
    .line 147
    .line 148
    move-result v12

    .line 149
    if-nez v12, :cond_3

    .line 150
    .line 151
    iget v12, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z:F

    .line 152
    .line 153
    invoke-static {v4, v12}, Ljava/lang/Float;->compare(FF)I

    .line 154
    .line 155
    .line 156
    move-result v12

    .line 157
    if-nez v12, :cond_3

    .line 158
    .line 159
    iget v12, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->A:F

    .line 160
    .line 161
    invoke-static {v5, v12}, Ljava/lang/Float;->compare(FF)I

    .line 162
    .line 163
    .line 164
    move-result v12

    .line 165
    if-nez v12, :cond_3

    .line 166
    .line 167
    iget v12, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->B:F

    .line 168
    .line 169
    invoke-static {v6, v12}, Ljava/lang/Float;->compare(FF)I

    .line 170
    .line 171
    .line 172
    move-result v12

    .line 173
    if-nez v12, :cond_3

    .line 174
    .line 175
    iget v12, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->C:F

    .line 176
    .line 177
    invoke-static {v7, v12}, Ljava/lang/Float;->compare(FF)I

    .line 178
    .line 179
    .line 180
    move-result v12

    .line 181
    if-nez v12, :cond_3

    .line 182
    .line 183
    iget v12, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->D:F

    .line 184
    .line 185
    invoke-static {v8, v12}, Ljava/lang/Float;->compare(FF)I

    .line 186
    .line 187
    .line 188
    move-result v12

    .line 189
    if-nez v12, :cond_3

    .line 190
    .line 191
    iget v12, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->E:F

    .line 192
    .line 193
    invoke-static {v9, v12}, Ljava/lang/Float;->compare(FF)I

    .line 194
    .line 195
    .line 196
    move-result v12

    .line 197
    if-nez v12, :cond_3

    .line 198
    .line 199
    iget v12, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->F:F

    .line 200
    .line 201
    invoke-static {v10, v12}, Ljava/lang/Float;->compare(FF)I

    .line 202
    .line 203
    .line 204
    move-result v12

    .line 205
    if-nez v12, :cond_3

    .line 206
    .line 207
    iget v12, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->G:I

    .line 208
    .line 209
    if-eq v11, v12, :cond_4

    .line 210
    .line 211
    :cond_3
    const/4 v3, 0x1

    .line 212
    :cond_4
    if-eqz v3, :cond_5

    .line 213
    .line 214
    iput v1, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->y:F

    .line 215
    .line 216
    iput v4, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z:F

    .line 217
    .line 218
    iput v5, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->A:F

    .line 219
    .line 220
    iput v6, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->B:F

    .line 221
    .line 222
    iput v7, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->C:F

    .line 223
    .line 224
    iput v8, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->D:F

    .line 225
    .line 226
    iput v9, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->E:F

    .line 227
    .line 228
    iput v10, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->F:F

    .line 229
    .line 230
    iput v11, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->G:I

    .line 231
    .line 232
    :cond_5
    :goto_0
    if-eqz v3, :cond_6

    .line 233
    .line 234
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 235
    .line 236
    .line 237
    :cond_6
    return v2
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
