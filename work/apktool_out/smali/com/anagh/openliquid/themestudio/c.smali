.class public final synthetic Lcom/anagh/openliquid/themestudio/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Landroid/graphics/Bitmap;

.field public final synthetic m:I

.field public final synthetic n:I

.field public final synthetic o:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Landroid/graphics/Bitmap;III)V
    .locals 0

    .line 1
    iput p5, p0, Lcom/anagh/openliquid/themestudio/c;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/themestudio/c;->o:Ljava/lang/Object;

    iput-object p2, p0, Lcom/anagh/openliquid/themestudio/c;->l:Landroid/graphics/Bitmap;

    iput p3, p0, Lcom/anagh/openliquid/themestudio/c;->m:I

    iput p4, p0, Lcom/anagh/openliquid/themestudio/c;->n:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/themestudio/c;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/c;->o:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Ljava/lang/ref/WeakReference;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    move-object v1, v0

    .line 15
    check-cast v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 16
    .line 17
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/c;->l:Landroid/graphics/Bitmap;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    iget v6, p0, Lcom/anagh/openliquid/themestudio/c;->m:I

    .line 28
    .line 29
    iget v7, p0, Lcom/anagh/openliquid/themestudio/c;->n:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x1

    .line 34
    invoke-virtual/range {v1 .. v7}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->R(Landroid/graphics/Bitmap;IIZII)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_1

    .line 43
    .line 44
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->recycle()V

    .line 45
    .line 46
    .line 47
    :cond_1
    :goto_0
    return-void

    .line 48
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/c;->o:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v0, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;

    .line 51
    .line 52
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/c;->l:Landroid/graphics/Bitmap;

    .line 53
    .line 54
    iget v1, p0, Lcom/anagh/openliquid/themestudio/c;->m:I

    .line 55
    .line 56
    iget v3, p0, Lcom/anagh/openliquid/themestudio/c;->n:I

    .line 57
    .line 58
    iget-boolean v4, v0, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->i0:Z

    .line 59
    .line 60
    if-eqz v4, :cond_2

    .line 61
    .line 62
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-nez v0, :cond_6

    .line 67
    .line 68
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->recycle()V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_2
    iget-object v7, v0, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->M:Landroid/graphics/Bitmap;

    .line 73
    .line 74
    iput-object v2, v0, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->M:Landroid/graphics/Bitmap;

    .line 75
    .line 76
    iget-object v4, v0, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->N:Landroid/widget/ImageView;

    .line 77
    .line 78
    invoke-virtual {v4, v2}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 79
    .line 80
    .line 81
    iget-object v4, v0, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->K:Lm3/e;

    .line 82
    .line 83
    if-eqz v4, :cond_5

    .line 84
    .line 85
    iget-object v4, v0, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->N:Landroid/widget/ImageView;

    .line 86
    .line 87
    if-eqz v4, :cond_3

    .line 88
    .line 89
    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    if-lez v4, :cond_3

    .line 94
    .line 95
    iget-object v1, v0, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->N:Landroid/widget/ImageView;

    .line 96
    .line 97
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    :cond_3
    move v5, v1

    .line 102
    iget-object v1, v0, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->N:Landroid/widget/ImageView;

    .line 103
    .line 104
    if-eqz v1, :cond_4

    .line 105
    .line 106
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    if-lez v1, :cond_4

    .line 111
    .line 112
    iget-object v1, v0, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->N:Landroid/widget/ImageView;

    .line 113
    .line 114
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    :cond_4
    move v6, v3

    .line 119
    iget-object v1, v0, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->K:Lm3/e;

    .line 120
    .line 121
    const/4 v3, 0x0

    .line 122
    const/4 v4, 0x0

    .line 123
    invoke-virtual/range {v1 .. v6}, Lm3/e;->f(Landroid/graphics/Bitmap;IIII)V

    .line 124
    .line 125
    .line 126
    :cond_5
    if-eqz v7, :cond_6

    .line 127
    .line 128
    if-eq v7, v2, :cond_6

    .line 129
    .line 130
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-nez v0, :cond_6

    .line 135
    .line 136
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->recycle()V

    .line 137
    .line 138
    .line 139
    :cond_6
    :goto_1
    return-void

    .line 140
    nop

    .line 141
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
