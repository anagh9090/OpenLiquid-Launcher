.class public final Lcom/anagh/openliquid/internal/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/internal/d;->k:I

    iput-object p2, p0, Lcom/anagh/openliquid/internal/d;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/d;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/anagh/openliquid/internal/O2;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/O2;->X()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d;->l:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lcom/anagh/openliquid/internal/v2;

    .line 17
    .line 18
    iget-object v0, v0, Lcom/anagh/openliquid/internal/v2;->o:Lcom/anagh/openliquid/internal/Launcher;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-interface {v0}, Lcom/anagh/openliquid/internal/w2;->onAppWidgetHostReset()V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void

    .line 26
    :pswitch_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d;->l:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    const/4 v2, 0x0

    .line 35
    :goto_0
    if-ge v2, v1, :cond_1

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    add-int/lit8 v2, v2, 0x1

    .line 42
    .line 43
    check-cast v3, Lcom/anagh/openliquid/internal/i1;

    .line 44
    .line 45
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/i1;->e()V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    return-void

    .line 50
    :pswitch_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d;->l:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v0, Lcom/anagh/openliquid/internal/k2;

    .line 53
    .line 54
    iget-object v1, v0, Lcom/anagh/openliquid/internal/k2;->n:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 55
    .line 56
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/LauncherModel;->m()Lcom/anagh/openliquid/internal/l2;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    iget-object v2, v0, Lcom/anagh/openliquid/internal/k2;->l:Lcom/anagh/openliquid/internal/l2;

    .line 61
    .line 62
    if-ne v2, v1, :cond_2

    .line 63
    .line 64
    if-eqz v1, :cond_2

    .line 65
    .line 66
    iget-object v0, v0, Lcom/anagh/openliquid/internal/k2;->m:Ljava/util/ArrayList;

    .line 67
    .line 68
    const/4 v1, 0x0

    .line 69
    invoke-interface {v2, v1, v1, v1, v0}, Lcom/anagh/openliquid/internal/l2;->bindAppsAdded(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 70
    .line 71
    .line 72
    :cond_2
    return-void

    .line 73
    :pswitch_3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d;->l:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v0, Lcom/anagh/openliquid/internal/f2;

    .line 76
    .line 77
    iget-object v0, v0, Lcom/anagh/openliquid/internal/f2;->l:Lcom/anagh/openliquid/internal/i2;

    .line 78
    .line 79
    const/4 v1, 0x0

    .line 80
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/i2;->b(Z)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :pswitch_4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d;->l:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v0, Landroid/view/View;

    .line 87
    .line 88
    check-cast v0, Landroid/widget/Advanceable;

    .line 89
    .line 90
    invoke-interface {v0}, Landroid/widget/Advanceable;->advance()V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :pswitch_5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d;->l:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v0, LB3/g;

    .line 97
    .line 98
    iget-object v1, v0, LB3/g;->l:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v1, Lcom/anagh/openliquid/internal/i1;

    .line 101
    .line 102
    iget-object v0, v0, LB3/g;->m:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v0, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 105
    .line 106
    invoke-virtual {v0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    if-ne v2, v1, :cond_8

    .line 111
    .line 112
    sget-object v2, Lcom/anagh/openliquid/internal/u0;->n:Lcom/anagh/openliquid/internal/u0;

    .line 113
    .line 114
    iget-object v3, v0, Lcom/anagh/openliquid/internal/BubbleTextView;->Q0:Landroid/graphics/drawable/Drawable;

    .line 115
    .line 116
    instance-of v4, v3, Lcom/anagh/openliquid/internal/FastBitmapDrawable;

    .line 117
    .line 118
    if-eqz v4, :cond_3

    .line 119
    .line 120
    check-cast v3, Lcom/anagh/openliquid/internal/FastBitmapDrawable;

    .line 121
    .line 122
    iget-object v2, v3, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->d:Lcom/anagh/openliquid/internal/u0;

    .line 123
    .line 124
    :cond_3
    const/4 v3, 0x0

    .line 125
    iput-object v3, v0, Lcom/anagh/openliquid/internal/BubbleTextView;->l1:Lcom/anagh/openliquid/internal/P2;

    .line 126
    .line 127
    const/4 v3, 0x1

    .line 128
    iput-boolean v3, v0, Lcom/anagh/openliquid/internal/BubbleTextView;->c1:Z

    .line 129
    .line 130
    instance-of v3, v1, Lcom/anagh/openliquid/internal/c;

    .line 131
    .line 132
    const/4 v4, 0x0

    .line 133
    if-eqz v3, :cond_4

    .line 134
    .line 135
    check-cast v1, Lcom/anagh/openliquid/internal/c;

    .line 136
    .line 137
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/BubbleTextView;->k0(Lcom/anagh/openliquid/internal/c;)V

    .line 138
    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_4
    instance-of v3, v1, Lcom/anagh/openliquid/internal/W2;

    .line 142
    .line 143
    if-eqz v3, :cond_5

    .line 144
    .line 145
    move-object v3, v1

    .line 146
    check-cast v3, Lcom/anagh/openliquid/internal/W2;

    .line 147
    .line 148
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->b()Lcom/anagh/openliquid/internal/T1;

    .line 149
    .line 150
    .line 151
    move-result-object v5

    .line 152
    iget-object v5, v5, Lcom/anagh/openliquid/internal/T1;->b:Lcom/anagh/openliquid/internal/X0;

    .line 153
    .line 154
    invoke-virtual {v0, v3, v5, v4}, Lcom/anagh/openliquid/internal/BubbleTextView;->m0(Lcom/anagh/openliquid/internal/W2;Lcom/anagh/openliquid/internal/X0;Z)V

    .line 155
    .line 156
    .line 157
    iget v3, v1, Lcom/anagh/openliquid/internal/i1;->u:I

    .line 158
    .line 159
    const/16 v5, 0x9

    .line 160
    .line 161
    if-ge v3, v5, :cond_6

    .line 162
    .line 163
    iget-wide v5, v1, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 164
    .line 165
    const-wide/16 v7, 0x0

    .line 166
    .line 167
    cmp-long v3, v5, v7

    .line 168
    .line 169
    if-ltz v3, :cond_6

    .line 170
    .line 171
    iget-object v3, v0, Lcom/anagh/openliquid/internal/BubbleTextView;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 172
    .line 173
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 174
    .line 175
    .line 176
    move-result-object v3

    .line 177
    iget-wide v5, v1, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 178
    .line 179
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 180
    .line 181
    .line 182
    new-instance v1, Lcom/google/android/gms/internal/ads/J;

    .line 183
    .line 184
    invoke-direct {v1, v5, v6}, Lcom/google/android/gms/internal/ads/J;-><init>(J)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v3, v1}, Lcom/anagh/openliquid/internal/Workspace;->Q0(Lcom/anagh/openliquid/internal/r3;)Landroid/view/View;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    if-eqz v1, :cond_6

    .line 192
    .line 193
    invoke-virtual {v1}, Landroid/view/View;->invalidate()V

    .line 194
    .line 195
    .line 196
    goto :goto_1

    .line 197
    :cond_5
    instance-of v3, v1, Ls3/f;

    .line 198
    .line 199
    if-eqz v3, :cond_6

    .line 200
    .line 201
    check-cast v1, Ls3/f;

    .line 202
    .line 203
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/BubbleTextView;->l0(Ls3/f;)V

    .line 204
    .line 205
    .line 206
    :cond_6
    :goto_1
    iget-object v1, v0, Lcom/anagh/openliquid/internal/BubbleTextView;->Q0:Landroid/graphics/drawable/Drawable;

    .line 207
    .line 208
    instance-of v3, v1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;

    .line 209
    .line 210
    if-eqz v3, :cond_7

    .line 211
    .line 212
    check-cast v1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;

    .line 213
    .line 214
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->i(Lcom/anagh/openliquid/internal/u0;)Z

    .line 215
    .line 216
    .line 217
    :cond_7
    iput-boolean v4, v0, Lcom/anagh/openliquid/internal/BubbleTextView;->c1:Z

    .line 218
    .line 219
    :cond_8
    return-void

    .line 220
    :pswitch_6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d;->l:Ljava/lang/Object;

    .line 221
    .line 222
    check-cast v0, Lcom/anagh/openliquid/internal/o0;

    .line 223
    .line 224
    iget-object v0, v0, Lcom/anagh/openliquid/internal/o0;->s:Landroid/animation/ValueAnimator;

    .line 225
    .line 226
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    .line 227
    .line 228
    .line 229
    return-void

    .line 230
    :pswitch_7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d;->l:Ljava/lang/Object;

    .line 231
    .line 232
    check-cast v0, LV1/l;

    .line 233
    .line 234
    iget-object v1, v0, LV1/l;->d:Ljava/lang/Object;

    .line 235
    .line 236
    check-cast v1, Landroid/widget/FrameLayout;

    .line 237
    .line 238
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    if-eqz v1, :cond_9

    .line 243
    .line 244
    iget-object v1, v0, LV1/l;->d:Ljava/lang/Object;

    .line 245
    .line 246
    check-cast v1, Landroid/widget/FrameLayout;

    .line 247
    .line 248
    invoke-virtual {v1}, Landroid/view/View;->hasWindowFocus()Z

    .line 249
    .line 250
    .line 251
    move-result v1

    .line 252
    if-eqz v1, :cond_9

    .line 253
    .line 254
    iget-boolean v1, v0, LV1/l;->b:Z

    .line 255
    .line 256
    if-nez v1, :cond_9

    .line 257
    .line 258
    iget-object v1, v0, LV1/l;->d:Ljava/lang/Object;

    .line 259
    .line 260
    check-cast v1, Landroid/widget/FrameLayout;

    .line 261
    .line 262
    invoke-virtual {v1}, Landroid/view/View;->performLongClick()Z

    .line 263
    .line 264
    .line 265
    move-result v1

    .line 266
    if-eqz v1, :cond_9

    .line 267
    .line 268
    iget-object v1, v0, LV1/l;->d:Ljava/lang/Object;

    .line 269
    .line 270
    check-cast v1, Landroid/widget/FrameLayout;

    .line 271
    .line 272
    const/4 v2, 0x0

    .line 273
    invoke-virtual {v1, v2}, Landroid/view/View;->setPressed(Z)V

    .line 274
    .line 275
    .line 276
    const/4 v1, 0x1

    .line 277
    iput-boolean v1, v0, LV1/l;->b:Z

    .line 278
    .line 279
    :cond_9
    return-void

    .line 280
    :pswitch_8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d;->l:Ljava/lang/Object;

    .line 281
    .line 282
    check-cast v0, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 283
    .line 284
    iget-object v0, v0, Lcom/anagh/openliquid/internal/BubbleTextView;->o1:Landroid/animation/ObjectAnimator;

    .line 285
    .line 286
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    .line 287
    .line 288
    .line 289
    return-void

    .line 290
    :pswitch_9
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d;->l:Ljava/lang/Object;

    .line 291
    .line 292
    check-cast v0, Lcom/anagh/openliquid/internal/m;

    .line 293
    .line 294
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/m;->a()V

    .line 295
    .line 296
    .line 297
    return-void

    .line 298
    :pswitch_a
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d;->l:Ljava/lang/Object;

    .line 299
    .line 300
    check-cast v0, Lcom/anagh/openliquid/internal/f;

    .line 301
    .line 302
    const/4 v1, 0x1

    .line 303
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/f;->c(Z)V

    .line 304
    .line 305
    .line 306
    return-void

    .line 307
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
