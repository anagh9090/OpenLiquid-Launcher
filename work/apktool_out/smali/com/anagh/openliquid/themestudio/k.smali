.class public final synthetic Lcom/anagh/openliquid/themestudio/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/themestudio/k;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/themestudio/k;->l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget v1, p0, Lcom/anagh/openliquid/themestudio/k;->k:I

    .line 3
    .line 4
    packed-switch v1, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    sget v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L0:I

    .line 8
    .line 9
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/k;->l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 10
    .line 11
    new-instance v1, Landroid/content/Intent;

    .line 12
    .line 13
    const-class v2, Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 14
    .line 15
    invoke-direct {v1, v0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 16
    .line 17
    .line 18
    iget-object v2, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->D0:Landroidx/activity/result/c;

    .line 19
    .line 20
    invoke-virtual {v2, v1}, Landroidx/activity/result/c;->Y(Landroid/content/Intent;)V

    .line 21
    .line 22
    .line 23
    const v1, 0x7f01002d

    .line 24
    .line 25
    .line 26
    const v2, 0x7f01002e

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1, v2}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_0
    sget v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L0:I

    .line 34
    .line 35
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/k;->l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->G()V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :pswitch_1
    iget-object v1, p0, Lcom/anagh/openliquid/themestudio/k;->l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 42
    .line 43
    iget-boolean v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->N:Z

    .line 44
    .line 45
    if-nez v2, :cond_0

    .line 46
    .line 47
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->c0:Landroid/graphics/Bitmap;

    .line 48
    .line 49
    iget-object v3, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->b0:Landroid/graphics/Bitmap;

    .line 50
    .line 51
    if-eq v2, v3, :cond_0

    .line 52
    .line 53
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->e0:Landroid/widget/ImageView;

    .line 54
    .line 55
    invoke-virtual {v2, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 56
    .line 57
    .line 58
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->c0:Landroid/graphics/Bitmap;

    .line 59
    .line 60
    invoke-static {v2}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L(Landroid/graphics/Bitmap;)V

    .line 61
    .line 62
    .line 63
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->c0:Landroid/graphics/Bitmap;

    .line 64
    .line 65
    :cond_0
    return-void

    .line 66
    :pswitch_2
    iget-object v1, p0, Lcom/anagh/openliquid/themestudio/k;->l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 67
    .line 68
    iget-boolean v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->N:Z

    .line 69
    .line 70
    if-nez v2, :cond_1

    .line 71
    .line 72
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->c0:Landroid/graphics/Bitmap;

    .line 73
    .line 74
    iget-object v3, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->b0:Landroid/graphics/Bitmap;

    .line 75
    .line 76
    if-eq v2, v3, :cond_1

    .line 77
    .line 78
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->f0:Landroid/widget/ImageView;

    .line 79
    .line 80
    invoke-virtual {v2, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 81
    .line 82
    .line 83
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->c0:Landroid/graphics/Bitmap;

    .line 84
    .line 85
    invoke-static {v2}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L(Landroid/graphics/Bitmap;)V

    .line 86
    .line 87
    .line 88
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->c0:Landroid/graphics/Bitmap;

    .line 89
    .line 90
    :cond_1
    return-void

    .line 91
    :pswitch_3
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/k;->l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 92
    .line 93
    iget-object v1, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->H:Landroid/os/Handler;

    .line 94
    .line 95
    new-instance v2, Lcom/anagh/openliquid/themestudio/k;

    .line 96
    .line 97
    const/4 v3, 0x0

    .line 98
    invoke-direct {v2, v0, v3}, Lcom/anagh/openliquid/themestudio/k;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;I)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :pswitch_4
    sget v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L0:I

    .line 106
    .line 107
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/k;->l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 108
    .line 109
    invoke-virtual {v0}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->R()V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :pswitch_5
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/k;->l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 114
    .line 115
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 116
    .line 117
    .line 118
    return-void

    .line 119
    :pswitch_6
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/k;->l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 120
    .line 121
    iget-boolean v1, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->N:Z

    .line 122
    .line 123
    if-nez v1, :cond_2

    .line 124
    .line 125
    iget-object v1, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->x0:LO3/b;

    .line 126
    .line 127
    if-eqz v1, :cond_2

    .line 128
    .line 129
    iget-object v1, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 130
    .line 131
    iget-object v1, v1, LP3/n;->b:Ljava/lang/String;

    .line 132
    .line 133
    invoke-static {v1}, LP3/g;->e(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    iput-object v1, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->M:Ljava/util/ArrayList;

    .line 138
    .line 139
    iget-object v0, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->x0:LO3/b;

    .line 140
    .line 141
    iget-object v2, v0, LO3/b;->o:Ljava/util/ArrayList;

    .line 142
    .line 143
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 147
    .line 148
    .line 149
    iget v1, v0, LO3/b;->u:I

    .line 150
    .line 151
    add-int/lit8 v1, v1, 0x1

    .line 152
    .line 153
    iput v1, v0, LO3/b;->u:I

    .line 154
    .line 155
    iget-object v1, v0, LO3/b;->t:Ljava/util/HashSet;

    .line 156
    .line 157
    invoke-virtual {v1}, Ljava/util/HashSet;->clear()V

    .line 158
    .line 159
    .line 160
    iget-object v1, v0, LO3/b;->s:Landroid/util/LruCache;

    .line 161
    .line 162
    invoke-virtual {v1}, Landroid/util/LruCache;->evictAll()V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v0}, Lr0/D;->f()V

    .line 166
    .line 167
    .line 168
    :cond_2
    return-void

    .line 169
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
