.class public final synthetic Lcom/anagh/openliquid/themestudio/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

.field public final synthetic m:I

.field public final synthetic n:Landroid/graphics/Bitmap;

.field public final synthetic o:I


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;ILandroid/graphics/Bitmap;II)V
    .locals 0

    .line 1
    iput p5, p0, Lcom/anagh/openliquid/themestudio/g;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/themestudio/g;->l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    iput p2, p0, Lcom/anagh/openliquid/themestudio/g;->m:I

    iput-object p3, p0, Lcom/anagh/openliquid/themestudio/g;->n:Landroid/graphics/Bitmap;

    iput p4, p0, Lcom/anagh/openliquid/themestudio/g;->o:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/themestudio/g;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/g;->l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 7
    .line 8
    iget v1, p0, Lcom/anagh/openliquid/themestudio/g;->m:I

    .line 9
    .line 10
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/g;->n:Landroid/graphics/Bitmap;

    .line 11
    .line 12
    iget v3, p0, Lcom/anagh/openliquid/themestudio/g;->o:I

    .line 13
    .line 14
    iget-boolean v4, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->N:Z

    .line 15
    .line 16
    if-nez v4, :cond_3

    .line 17
    .line 18
    iget v4, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->J0:I

    .line 19
    .line 20
    if-eq v1, v4, :cond_0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    int-to-float v3, v3

    .line 24
    const v4, 0x3e23d70a    # 0.16f

    .line 25
    .line 26
    .line 27
    mul-float v3, v3, v4

    .line 28
    .line 29
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    const/16 v4, 0x14

    .line 34
    .line 35
    invoke-static {v4, v3}, Ljava/lang/Math;->min(II)I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    const/4 v4, 0x0

    .line 40
    invoke-static {v4, v3}, Ljava/lang/Math;->max(II)I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-gtz v3, :cond_1

    .line 45
    .line 46
    move-object v3, v2

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    invoke-static {v2, v3}, Lc2/a;->c(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    :goto_0
    if-eq v3, v2, :cond_2

    .line 53
    .line 54
    invoke-static {v2}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L(Landroid/graphics/Bitmap;)V

    .line 55
    .line 56
    .line 57
    :cond_2
    iget-object v2, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->H:Landroid/os/Handler;

    .line 58
    .line 59
    new-instance v4, Lcom/anagh/openliquid/themestudio/m;

    .line 60
    .line 61
    const/4 v5, 0x0

    .line 62
    invoke-direct {v4, v0, v1, v3, v5}, Lcom/anagh/openliquid/themestudio/m;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;ILandroid/graphics/Bitmap;I)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 66
    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_3
    :goto_1
    invoke-static {v2}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L(Landroid/graphics/Bitmap;)V

    .line 70
    .line 71
    .line 72
    :goto_2
    return-void

    .line 73
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/g;->l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 74
    .line 75
    iget v1, p0, Lcom/anagh/openliquid/themestudio/g;->m:I

    .line 76
    .line 77
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/g;->n:Landroid/graphics/Bitmap;

    .line 78
    .line 79
    iget v3, p0, Lcom/anagh/openliquid/themestudio/g;->o:I

    .line 80
    .line 81
    iget-boolean v4, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->N:Z

    .line 82
    .line 83
    if-nez v4, :cond_6

    .line 84
    .line 85
    iget v4, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->W:I

    .line 86
    .line 87
    if-eq v1, v4, :cond_4

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :cond_4
    int-to-float v3, v3

    .line 91
    const v4, 0x3e75c28f    # 0.24f

    .line 92
    .line 93
    .line 94
    mul-float v3, v3, v4

    .line 95
    .line 96
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    const/16 v4, 0x19

    .line 101
    .line 102
    invoke-static {v4, v3}, Ljava/lang/Math;->min(II)I

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    const/4 v4, 0x0

    .line 107
    invoke-static {v4, v3}, Ljava/lang/Math;->max(II)I

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    invoke-static {v2, v3}, Lc2/a;->c(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    if-eq v3, v2, :cond_5

    .line 116
    .line 117
    invoke-static {v2}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L(Landroid/graphics/Bitmap;)V

    .line 118
    .line 119
    .line 120
    :cond_5
    iget-object v2, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->H:Landroid/os/Handler;

    .line 121
    .line 122
    new-instance v4, Lcom/anagh/openliquid/themestudio/m;

    .line 123
    .line 124
    const/4 v5, 0x1

    .line 125
    invoke-direct {v4, v0, v1, v3, v5}, Lcom/anagh/openliquid/themestudio/m;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;ILandroid/graphics/Bitmap;I)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v2, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 129
    .line 130
    .line 131
    goto :goto_4

    .line 132
    :cond_6
    :goto_3
    invoke-static {v2}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L(Landroid/graphics/Bitmap;)V

    .line 133
    .line 134
    .line 135
    :goto_4
    return-void

    .line 136
    nop

    .line 137
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
