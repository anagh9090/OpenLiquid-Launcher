.class public final synthetic Ln3/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ln3/j;


# direct methods
.method public synthetic constructor <init>(Ln3/j;I)V
    .locals 0

    .line 1
    iput p2, p0, Ln3/d;->k:I

    iput-object p1, p0, Ln3/d;->l:Ln3/j;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x2

    .line 3
    iget-object v2, p0, Ln3/d;->l:Ln3/j;

    .line 4
    .line 5
    const/4 v3, 0x1

    .line 6
    iget v4, p0, Ln3/d;->k:I

    .line 7
    .line 8
    packed-switch v4, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    iget-boolean v4, v2, Ln3/j;->P0:Z

    .line 12
    .line 13
    if-eqz v4, :cond_6

    .line 14
    .line 15
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    if-eqz v4, :cond_6

    .line 20
    .line 21
    invoke-virtual {v2}, Ln3/j;->v0()Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-nez v4, :cond_0

    .line 26
    .line 27
    goto/16 :goto_2

    .line 28
    .line 29
    :cond_0
    invoke-virtual {v2}, Ln3/j;->o0()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    xor-int/lit8 v5, v4, 0x1

    .line 37
    .line 38
    if-nez v4, :cond_1

    .line 39
    .line 40
    invoke-static {v1, v2}, Lcom/anagh/openliquid/internal/S1;->e(ILandroid/view/View;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    iput-boolean v0, v2, Ln3/j;->v1:Z

    .line 44
    .line 45
    iput-boolean v0, v2, Ln3/j;->w1:Z

    .line 46
    .line 47
    iput-boolean v3, v2, Ln3/j;->x1:Z

    .line 48
    .line 49
    iput-boolean v0, v2, Ln3/j;->y1:Z

    .line 50
    .line 51
    const/4 v4, 0x0

    .line 52
    iput v4, v2, Ln3/j;->z1:F

    .line 53
    .line 54
    iput v4, v2, Ln3/j;->A1:F

    .line 55
    .line 56
    invoke-virtual {v2}, Ln3/j;->n0()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    if-eqz v6, :cond_2

    .line 64
    .line 65
    invoke-virtual {v2, v3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setMotionLodEnabled(Z)V

    .line 66
    .line 67
    .line 68
    :cond_2
    iget-boolean v6, v2, Ln3/j;->m1:Z

    .line 69
    .line 70
    if-nez v6, :cond_3

    .line 71
    .line 72
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 73
    .line 74
    .line 75
    move-result v6

    .line 76
    if-eqz v6, :cond_3

    .line 77
    .line 78
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 79
    .line 80
    const/16 v7, 0x21

    .line 81
    .line 82
    if-lt v6, v7, :cond_3

    .line 83
    .line 84
    const/4 v6, 0x1

    .line 85
    goto :goto_0

    .line 86
    :cond_3
    const/4 v6, 0x0

    .line 87
    :goto_0
    const/high16 v7, 0x3f800000    # 1.0f

    .line 88
    .line 89
    if-eqz v6, :cond_4

    .line 90
    .line 91
    invoke-virtual {v2, v7, v7, v7}, Ln3/j;->l0(FFF)V

    .line 92
    .line 93
    .line 94
    iput-boolean v0, v2, Ln3/j;->l1:Z

    .line 95
    .line 96
    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 97
    .line 98
    .line 99
    const v4, 0x3b83126f    # 0.004f

    .line 100
    .line 101
    .line 102
    invoke-virtual {v2, v4}, Landroid/view/View;->setAlpha(F)V

    .line 103
    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_4
    invoke-virtual {v2, v4, v4, v4}, Ln3/j;->l0(FFF)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v2, v4}, Landroid/view/View;->setAlpha(F)V

    .line 113
    .line 114
    .line 115
    :goto_1
    const v4, 0x44068000    # 538.0f

    .line 116
    .line 117
    .line 118
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 119
    .line 120
    .line 121
    move-result v4

    .line 122
    int-to-long v7, v4

    .line 123
    const-wide/16 v9, 0x1

    .line 124
    .line 125
    invoke-static {v9, v10, v7, v8}, Ljava/lang/Math;->max(JJ)J

    .line 126
    .line 127
    .line 128
    move-result-wide v7

    .line 129
    new-array v1, v1, [F

    .line 130
    .line 131
    fill-array-data v1, :array_0

    .line 132
    .line 133
    .line 134
    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-virtual {v1, v7, v8}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 139
    .line 140
    .line 141
    const/4 v4, 0x0

    .line 142
    invoke-virtual {v1, v4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 143
    .line 144
    .line 145
    new-instance v4, Ln3/e;

    .line 146
    .line 147
    invoke-direct {v4, v2, v3}, Ln3/e;-><init>(Ln3/j;I)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1, v4}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 151
    .line 152
    .line 153
    new-instance v4, Ln3/h;

    .line 154
    .line 155
    invoke-direct {v4, v2, v5, v0}, Ln3/h;-><init>(Ln3/j;ZI)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v1, v4}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 159
    .line 160
    .line 161
    iput-object v1, v2, Ln3/j;->h1:Landroid/animation/ValueAnimator;

    .line 162
    .line 163
    iget-boolean v0, v2, Ln3/j;->m1:Z

    .line 164
    .line 165
    if-nez v0, :cond_5

    .line 166
    .line 167
    iput-boolean v3, v2, Ln3/j;->m1:Z

    .line 168
    .line 169
    new-instance v0, Lcom/anagh/openliquid/themestudio/n;

    .line 170
    .line 171
    invoke-direct {v0, v2, v1, v6, v3}, Lcom/anagh/openliquid/themestudio/n;-><init>(Landroid/view/KeyEvent$Callback;Ljava/lang/Object;ZI)V

    .line 172
    .line 173
    .line 174
    iput-object v0, v2, Ln3/j;->n1:Lcom/anagh/openliquid/themestudio/n;

    .line 175
    .line 176
    invoke-virtual {v2, v0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 177
    .line 178
    .line 179
    goto :goto_3

    .line 180
    :cond_5
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->start()V

    .line 181
    .line 182
    .line 183
    goto :goto_3

    .line 184
    :cond_6
    :goto_2
    invoke-virtual {v2}, Ln3/j;->q0()V

    .line 185
    .line 186
    .line 187
    :goto_3
    return-void

    .line 188
    :pswitch_0
    iget-object v0, v2, Ln3/j;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 189
    .line 190
    if-eqz v0, :cond_7

    .line 191
    .line 192
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->cancelShakingAnimation()V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v0, v3, v3}, Lcom/anagh/openliquid/internal/Launcher;->openWidgetView(ZZ)V

    .line 196
    .line 197
    .line 198
    :cond_7
    return-void

    .line 199
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch

    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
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
