.class public final Ln3/h;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Z

.field public final synthetic m:Ln3/j;


# direct methods
.method public synthetic constructor <init>(Ln3/j;ZI)V
    .locals 0

    .line 1
    iput p3, p0, Ln3/h;->k:I

    iput-object p1, p0, Ln3/h;->m:Ln3/j;

    iput-boolean p2, p0, Ln3/h;->l:Z

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 5

    .line 1
    iget p1, p0, Ln3/h;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Ln3/h;->m:Ln3/j;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p1, Ln3/j;->h1:Landroid/animation/ValueAnimator;

    .line 10
    .line 11
    iget-boolean v0, p0, Ln3/h;->l:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-static {v0, p1}, Lcom/anagh/openliquid/internal/S1;->e(ILandroid/view/View;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-virtual {p1}, Ln3/j;->q0()V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_0
    const/4 p1, 0x0

    .line 24
    iget-object v0, p0, Ln3/h;->m:Ln3/j;

    .line 25
    .line 26
    iput-object p1, v0, Ln3/j;->h1:Landroid/animation/ValueAnimator;

    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    iput-boolean p1, v0, Ln3/j;->v1:Z

    .line 30
    .line 31
    const/high16 v1, 0x3f800000    # 1.0f

    .line 32
    .line 33
    iput v1, v0, Ln3/j;->z1:F

    .line 34
    .line 35
    iput-boolean p1, v0, Ln3/j;->l1:Z

    .line 36
    .line 37
    invoke-virtual {v0}, Ln3/j;->t0()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;

    .line 45
    .line 46
    iget v2, v0, Ln3/j;->V0:I

    .line 47
    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    iget v3, v0, Ln3/j;->U1:I

    .line 51
    .line 52
    iput v3, p1, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->b:I

    .line 53
    .line 54
    iget v3, v0, Ln3/j;->V1:I

    .line 55
    .line 56
    iput v3, p1, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->c:I

    .line 57
    .line 58
    iput v2, p1, Landroid/widget/FrameLayout$LayoutParams;->width:I

    .line 59
    .line 60
    iget v3, v0, Ln3/j;->W0:I

    .line 61
    .line 62
    iput v3, p1, Landroid/widget/FrameLayout$LayoutParams;->height:I

    .line 63
    .line 64
    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    iget v3, v0, Ln3/j;->U1:I

    .line 69
    .line 70
    if-ne p1, v3, :cond_2

    .line 71
    .line 72
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    iget v3, v0, Ln3/j;->V1:I

    .line 77
    .line 78
    if-ne p1, v3, :cond_2

    .line 79
    .line 80
    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    iget v3, v0, Ln3/j;->U1:I

    .line 85
    .line 86
    add-int/2addr v3, v2

    .line 87
    if-ne p1, v3, :cond_2

    .line 88
    .line 89
    invoke-virtual {v0}, Landroid/view/View;->getBottom()I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    iget v3, v0, Ln3/j;->V1:I

    .line 94
    .line 95
    iget v4, v0, Ln3/j;->W0:I

    .line 96
    .line 97
    add-int/2addr v3, v4

    .line 98
    if-eq p1, v3, :cond_3

    .line 99
    .line 100
    :cond_2
    iget p1, v0, Ln3/j;->U1:I

    .line 101
    .line 102
    iget v3, v0, Ln3/j;->V1:I

    .line 103
    .line 104
    add-int/2addr v2, p1

    .line 105
    iget v4, v0, Ln3/j;->W0:I

    .line 106
    .line 107
    add-int/2addr v4, v3

    .line 108
    invoke-virtual {v0, p1, v3, v2, v4}, Landroid/view/View;->layout(IIII)V

    .line 109
    .line 110
    .line 111
    :cond_3
    const/4 p1, 0x0

    .line 112
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 116
    .line 117
    .line 118
    iget-object v2, v0, Ln3/j;->b1:Ln3/g;

    .line 119
    .line 120
    if-eqz v2, :cond_4

    .line 121
    .line 122
    invoke-virtual {v2, v1}, Landroid/view/View;->setScaleX(F)V

    .line 123
    .line 124
    .line 125
    iget-object v2, v0, Ln3/j;->b1:Ln3/g;

    .line 126
    .line 127
    invoke-virtual {v2, v1}, Landroid/view/View;->setScaleY(F)V

    .line 128
    .line 129
    .line 130
    iget-object v2, v0, Ln3/j;->b1:Ln3/g;

    .line 131
    .line 132
    invoke-virtual {v2, v1}, Landroid/view/View;->setAlpha(F)V

    .line 133
    .line 134
    .line 135
    :cond_4
    invoke-virtual {v0}, Ln3/j;->u0()V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-eqz v1, :cond_5

    .line 143
    .line 144
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setMotionLodEnabled(Z)V

    .line 145
    .line 146
    .line 147
    :cond_5
    iget-boolean v1, p0, Ln3/h;->l:Z

    .line 148
    .line 149
    if-eqz v1, :cond_6

    .line 150
    .line 151
    invoke-static {p1, v0}, Lcom/anagh/openliquid/internal/S1;->e(ILandroid/view/View;)V

    .line 152
    .line 153
    .line 154
    :cond_6
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 155
    .line 156
    .line 157
    return-void

    .line 158
    nop

    .line 159
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
