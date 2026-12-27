.class public final synthetic LG/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:I

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LG/l;->k:I

    iput-object p3, p0, LG/l;->m:Ljava/lang/Object;

    iput p1, p0, LG/l;->l:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, LG/l;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG/l;->m:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/anagh/openliquid/activity/S;

    .line 9
    .line 10
    iget v1, p0, LG/l;->l:I

    .line 11
    .line 12
    iget-object v2, v0, Lcom/anagh/openliquid/activity/S;->o:Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 13
    .line 14
    iget-boolean v2, v2, Lcom/anagh/openliquid/activity/WallpaperActivity;->x0:Z

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    iget-object v2, v0, Lcom/anagh/openliquid/activity/S;->o:Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 19
    .line 20
    iget-object v2, v2, Lcom/anagh/openliquid/activity/WallpaperActivity;->q0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-ne v1, v2, :cond_1

    .line 27
    .line 28
    iget-object v1, v0, Lcom/anagh/openliquid/activity/S;->o:Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/anagh/openliquid/activity/WallpaperActivity;->Y()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    iget-object v0, v0, Lcom/anagh/openliquid/activity/S;->o:Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 37
    .line 38
    iget-object v0, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->h0:Lcom/anagh/openliquid/wallpaper/WallpaperCropView;

    .line 39
    .line 40
    iget-object v1, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->r:Landroid/graphics/Bitmap;

    .line 41
    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-nez v1, :cond_1

    .line 49
    .line 50
    iget-boolean v1, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->v:Z

    .line 51
    .line 52
    if-nez v1, :cond_0

    .line 53
    .line 54
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-lez v1, :cond_0

    .line 59
    .line 60
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-lez v1, :cond_0

    .line 65
    .line 66
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    invoke-virtual {v0, v1, v2}, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->e(II)V

    .line 75
    .line 76
    .line 77
    :cond_0
    invoke-virtual {v0}, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->g()V

    .line 78
    .line 79
    .line 80
    :cond_1
    return-void

    .line 81
    :pswitch_0
    iget-object v0, p0, LG/l;->m:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v0, Landroid/widget/ImageView;

    .line 84
    .line 85
    iget v1, p0, LG/l;->l:I

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :pswitch_1
    sget v0, Lcom/anagh/openliquid/internal/leftpage/widgets/BatteryWidget;->I1:I

    .line 92
    .line 93
    iget-object v0, p0, LG/l;->m:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v0, Lcom/anagh/openliquid/internal/leftpage/widgets/BatteryWidget;

    .line 96
    .line 97
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    if-eqz v1, :cond_2

    .line 102
    .line 103
    iget v1, p0, LG/l;->l:I

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/leftpage/widgets/BatteryWidget;->S0(I)V

    .line 106
    .line 107
    .line 108
    :cond_2
    return-void

    .line 109
    :pswitch_2
    sget v0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->e1:I

    .line 110
    .line 111
    iget-object v0, p0, LG/l;->m:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

    .line 114
    .line 115
    iget v1, v0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->V0:I

    .line 116
    .line 117
    iget v2, p0, LG/l;->l:I

    .line 118
    .line 119
    if-ne v2, v1, :cond_4

    .line 120
    .line 121
    iget-object v1, v0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->Q0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 122
    .line 123
    if-nez v1, :cond_3

    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_3
    const/high16 v2, 0x3f800000    # 1.0f

    .line 127
    .line 128
    invoke-virtual {v1, v2}, Landroid/view/View;->setAlpha(F)V

    .line 129
    .line 130
    .line 131
    iget-object v0, v0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->Q0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 132
    .line 133
    const/4 v1, 0x0

    .line 134
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 135
    .line 136
    .line 137
    :cond_4
    :goto_0
    return-void

    .line 138
    :pswitch_3
    iget-object v0, p0, LG/l;->m:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast v0, LG/b;

    .line 141
    .line 142
    iget v1, p0, LG/l;->l:I

    .line 143
    .line 144
    invoke-virtual {v0, v1}, LG/b;->i(I)V

    .line 145
    .line 146
    .line 147
    return-void

    .line 148
    nop

    .line 149
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
