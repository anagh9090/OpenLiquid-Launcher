.class public final Lcom/anagh/openliquid/internal/L2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:I

.field public final synthetic m:Lcom/anagh/openliquid/internal/O2;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/O2;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/anagh/openliquid/internal/L2;->m:Lcom/anagh/openliquid/internal/O2;

    .line 5
    .line 6
    iput p2, p0, Lcom/anagh/openliquid/internal/L2;->k:I

    .line 7
    .line 8
    iput p3, p0, Lcom/anagh/openliquid/internal/L2;->l:I

    .line 9
    .line 10
    return-void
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


# virtual methods
.method public final run()V
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/anagh/openliquid/internal/L2;->m:Lcom/anagh/openliquid/internal/O2;

    .line 3
    .line 4
    iget v2, p0, Lcom/anagh/openliquid/internal/L2;->k:I

    .line 5
    .line 6
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/O2;->n0(I)V

    .line 7
    .line 8
    .line 9
    const/4 v3, -0x1

    .line 10
    const/4 v4, 0x1

    .line 11
    iget v5, p0, Lcom/anagh/openliquid/internal/L2;->l:I

    .line 12
    .line 13
    if-ge v5, v2, :cond_0

    .line 14
    .line 15
    const/4 v6, -0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v6, 0x1

    .line 18
    :goto_0
    if-ge v5, v2, :cond_1

    .line 19
    .line 20
    add-int/lit8 v7, v5, 0x1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v7, v2

    .line 24
    :goto_1
    if-le v5, v2, :cond_2

    .line 25
    .line 26
    sub-int/2addr v5, v4

    .line 27
    goto :goto_2

    .line 28
    :cond_2
    move v5, v2

    .line 29
    :goto_2
    if-gt v7, v5, :cond_4

    .line 30
    .line 31
    invoke-virtual {v1, v7}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v8

    .line 35
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/O2;->getViewportOffsetX()I

    .line 36
    .line 37
    .line 38
    move-result v9

    .line 39
    invoke-virtual {v1, v7}, Lcom/anagh/openliquid/internal/O2;->J(I)I

    .line 40
    .line 41
    .line 42
    move-result v10

    .line 43
    add-int/2addr v10, v9

    .line 44
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/O2;->getViewportOffsetX()I

    .line 45
    .line 46
    .line 47
    move-result v9

    .line 48
    add-int v11, v7, v6

    .line 49
    .line 50
    invoke-virtual {v1, v11}, Lcom/anagh/openliquid/internal/O2;->J(I)I

    .line 51
    .line 52
    .line 53
    move-result v11

    .line 54
    add-int/2addr v11, v9

    .line 55
    const/16 v9, 0x64

    .line 56
    .line 57
    invoke-virtual {v8, v9}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v9

    .line 61
    check-cast v9, Landroid/animation/AnimatorSet;

    .line 62
    .line 63
    if-eqz v9, :cond_3

    .line 64
    .line 65
    invoke-virtual {v9}, Landroid/animation/AnimatorSet;->cancel()V

    .line 66
    .line 67
    .line 68
    :cond_3
    sub-int/2addr v10, v11

    .line 69
    int-to-float v9, v10

    .line 70
    invoke-virtual {v8, v9}, Landroid/view/View;->setTranslationX(F)V

    .line 71
    .line 72
    .line 73
    new-instance v9, Landroid/animation/AnimatorSet;

    .line 74
    .line 75
    invoke-direct {v9}, Landroid/animation/AnimatorSet;-><init>()V

    .line 76
    .line 77
    .line 78
    sget-object v10, Lcom/anagh/openliquid/internal/O2;->u0:Landroid/graphics/Matrix;

    .line 79
    .line 80
    const/16 v10, 0x12c

    .line 81
    .line 82
    int-to-long v10, v10

    .line 83
    invoke-virtual {v9, v10, v11}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 84
    .line 85
    .line 86
    new-array v10, v4, [F

    .line 87
    .line 88
    const/4 v11, 0x0

    .line 89
    aput v11, v10, v0

    .line 90
    .line 91
    const-string v11, "translationX"

    .line 92
    .line 93
    invoke-static {v8, v11, v10}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    .line 94
    .line 95
    .line 96
    move-result-object v10

    .line 97
    new-array v11, v4, [Landroid/animation/Animator;

    .line 98
    .line 99
    aput-object v10, v11, v0

    .line 100
    .line 101
    invoke-virtual {v9, v11}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v9}, Landroid/animation/AnimatorSet;->start()V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v8, v9}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    add-int/2addr v7, v4

    .line 111
    goto :goto_2

    .line 112
    :cond_4
    iget-object v0, v1, Lcom/anagh/openliquid/internal/O2;->l0:Landroid/view/View;

    .line 113
    .line 114
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/O2;->removeView(Landroid/view/View;)V

    .line 115
    .line 116
    .line 117
    iget-object v0, v1, Lcom/anagh/openliquid/internal/O2;->l0:Landroid/view/View;

    .line 118
    .line 119
    invoke-virtual {v1, v0, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 120
    .line 121
    .line 122
    iput v3, v1, Lcom/anagh/openliquid/internal/O2;->n0:I

    .line 123
    .line 124
    iget-object v0, v1, Lcom/anagh/openliquid/internal/O2;->h0:Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

    .line 125
    .line 126
    if-eqz v0, :cond_5

    .line 127
    .line 128
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->setActiveMarker(I)V

    .line 133
    .line 134
    .line 135
    :cond_5
    return-void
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
