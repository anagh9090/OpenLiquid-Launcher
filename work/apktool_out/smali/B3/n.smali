.class public final synthetic LB3/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;I)V
    .locals 0

    .line 1
    iput p2, p0, LB3/n;->k:I

    iput-object p1, p0, LB3/n;->l:Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, LB3/n;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LB3/n;->l:Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;

    .line 7
    .line 8
    iget-object v1, v0, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;->V:Lcom/anagh/openliquid/internal/Launcher;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Launcher;->mWidgetsAppStyle:Lcom/anagh/openliquid/internal/widget/view/SlidingUpWidgetsCellAppStyle;

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {v2}, Landroid/view/View;->isShown()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;->w()V

    .line 23
    .line 24
    .line 25
    :cond_0
    if-eqz v1, :cond_1

    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/Launcher;->closeWidgetView(Z)V

    .line 29
    .line 30
    .line 31
    :cond_1
    invoke-virtual {v0}, LA3/f;->getDragView()Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    const/high16 v1, 0x3f800000    # 1.0f

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/view/View;->setScaleX(F)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/view/View;->setScaleY(F)V

    .line 43
    .line 44
    .line 45
    :cond_2
    return-void

    .line 46
    :pswitch_0
    iget-object v0, p0, LB3/n;->l:Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;

    .line 47
    .line 48
    iget-object v1, v0, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;->V:Lcom/anagh/openliquid/internal/Launcher;

    .line 49
    .line 50
    if-eqz v1, :cond_5

    .line 51
    .line 52
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Launcher;->mWidgetsAppStyle:Lcom/anagh/openliquid/internal/widget/view/SlidingUpWidgetsCellAppStyle;

    .line 53
    .line 54
    if-nez v2, :cond_3

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    invoke-virtual {v2}, Landroid/view/View;->clearFocus()V

    .line 58
    .line 59
    .line 60
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Launcher;->mWidgetsAppStyle:Lcom/anagh/openliquid/internal/widget/view/SlidingUpWidgetsCellAppStyle;

    .line 61
    .line 62
    const/16 v3, 0x8

    .line 63
    .line 64
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 65
    .line 66
    .line 67
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Launcher;->mWidgetsAppStyle:Lcom/anagh/openliquid/internal/widget/view/SlidingUpWidgetsCellAppStyle;

    .line 68
    .line 69
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/widget/view/SlidingUpWidgetsCellAppStyle;->v()V

    .line 70
    .line 71
    .line 72
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Launcher;->mWidgetsAppStyle:Lcom/anagh/openliquid/internal/widget/view/SlidingUpWidgetsCellAppStyle;

    .line 73
    .line 74
    sget-object v3, LA3/e;->l:LA3/e;

    .line 75
    .line 76
    invoke-virtual {v2, v3}, LA3/f;->setPanelStateInternal(LA3/e;)V

    .line 77
    .line 78
    .line 79
    iget-object v1, v1, Lcom/anagh/openliquid/internal/Launcher;->mWidgetsAppStyle:Lcom/anagh/openliquid/internal/widget/view/SlidingUpWidgetsCellAppStyle;

    .line 80
    .line 81
    invoke-virtual {v1}, LA3/f;->q()V

    .line 82
    .line 83
    .line 84
    iget-object v1, v0, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;->j0:Lcom/anagh/openliquid/internal/l3;

    .line 85
    .line 86
    if-eqz v1, :cond_4

    .line 87
    .line 88
    iget-object v2, v1, Lcom/anagh/openliquid/internal/l3;->j:Landroid/os/Handler;

    .line 89
    .line 90
    new-instance v3, Lcom/anagh/openliquid/internal/x1;

    .line 91
    .line 92
    const/16 v4, 0x8

    .line 93
    .line 94
    invoke-direct {v3, v4, v1}, Lcom/anagh/openliquid/internal/x1;-><init>(ILjava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 98
    .line 99
    .line 100
    :cond_4
    :try_start_0
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-static {v0}, Lcom/bumptech/glide/c;->b(Landroid/content/Context;)Lcom/bumptech/glide/c;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    const/16 v1, 0x14

    .line 113
    .line 114
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/c;->e(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 115
    .line 116
    .line 117
    :catchall_0
    :cond_5
    :goto_0
    return-void

    .line 118
    nop

    .line 119
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
