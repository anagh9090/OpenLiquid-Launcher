.class public final synthetic Lcom/anagh/openliquid/themestudio/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

.field public final synthetic l:I

.field public final synthetic m:Z

.field public final synthetic n:Landroid/content/Context;

.field public final synthetic o:Ljava/lang/String;

.field public final synthetic p:Ljava/lang/String;

.field public final synthetic q:I

.field public final synthetic r:I

.field public final synthetic s:I

.field public final synthetic t:Z

.field public final synthetic u:Ljava/lang/String;

.field public final synthetic v:Z


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;IZLandroid/content/Context;Ljava/lang/String;Ljava/lang/String;IIIZLjava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/themestudio/l;->k:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    iput p2, p0, Lcom/anagh/openliquid/themestudio/l;->l:I

    iput-boolean p3, p0, Lcom/anagh/openliquid/themestudio/l;->m:Z

    iput-object p4, p0, Lcom/anagh/openliquid/themestudio/l;->n:Landroid/content/Context;

    iput-object p5, p0, Lcom/anagh/openliquid/themestudio/l;->o:Ljava/lang/String;

    iput-object p6, p0, Lcom/anagh/openliquid/themestudio/l;->p:Ljava/lang/String;

    iput p7, p0, Lcom/anagh/openliquid/themestudio/l;->q:I

    iput p8, p0, Lcom/anagh/openliquid/themestudio/l;->r:I

    iput p9, p0, Lcom/anagh/openliquid/themestudio/l;->s:I

    iput-boolean p10, p0, Lcom/anagh/openliquid/themestudio/l;->t:Z

    iput-object p11, p0, Lcom/anagh/openliquid/themestudio/l;->u:Ljava/lang/String;

    iput-boolean p12, p0, Lcom/anagh/openliquid/themestudio/l;->v:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 13

    .line 1
    iget-object v1, p0, Lcom/anagh/openliquid/themestudio/l;->k:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 2
    .line 3
    iget v2, p0, Lcom/anagh/openliquid/themestudio/l;->l:I

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/anagh/openliquid/themestudio/l;->m:Z

    .line 6
    .line 7
    iget-object v3, p0, Lcom/anagh/openliquid/themestudio/l;->n:Landroid/content/Context;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/anagh/openliquid/themestudio/l;->o:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/anagh/openliquid/themestudio/l;->p:Ljava/lang/String;

    .line 12
    .line 13
    iget v6, p0, Lcom/anagh/openliquid/themestudio/l;->q:I

    .line 14
    .line 15
    iget v7, p0, Lcom/anagh/openliquid/themestudio/l;->r:I

    .line 16
    .line 17
    move v8, v7

    .line 18
    iget v7, p0, Lcom/anagh/openliquid/themestudio/l;->s:I

    .line 19
    .line 20
    iget-boolean v9, p0, Lcom/anagh/openliquid/themestudio/l;->t:Z

    .line 21
    .line 22
    move v10, v6

    .line 23
    iget-object v6, p0, Lcom/anagh/openliquid/themestudio/l;->u:Ljava/lang/String;

    .line 24
    .line 25
    move v11, v9

    .line 26
    iget-boolean v9, p0, Lcom/anagh/openliquid/themestudio/l;->v:Z

    .line 27
    .line 28
    iget-boolean v12, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->N:Z

    .line 29
    .line 30
    if-nez v12, :cond_6

    .line 31
    .line 32
    iget v12, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->W:I

    .line 33
    .line 34
    if-eq v2, v12, :cond_0

    .line 35
    .line 36
    goto :goto_5

    .line 37
    :cond_0
    const/16 v12, 0x21c

    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    invoke-static {v3, v12}, Lc2/a;->I(Landroid/content/Context;I)Landroid/graphics/Bitmap;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    if-eqz v4, :cond_2

    .line 47
    .line 48
    invoke-static {v4}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-static {v3, v0, v12}, Lc2/a;->J(Landroid/content/Context;Landroid/net/Uri;I)Landroid/graphics/Bitmap;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    goto :goto_0

    .line 57
    :cond_2
    const/4 v0, 0x0

    .line 58
    :goto_0
    if-eqz v0, :cond_4

    .line 59
    .line 60
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    if-eqz v4, :cond_3

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_3
    :goto_1
    move-object v5, v0

    .line 68
    goto :goto_3

    .line 69
    :cond_4
    :goto_2
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 70
    .line 71
    invoke-static {v3, v5, v10, v12, v0}, Lc2/a;->L(Landroid/content/Context;Ljava/lang/String;IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    goto :goto_1

    .line 76
    :goto_3
    const/16 v0, 0x168

    .line 77
    .line 78
    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 79
    .line 80
    invoke-static {v5, v8, v0, v3}, Lc2/a;->h(Landroid/graphics/Bitmap;IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    int-to-float v0, v7

    .line 85
    const v3, 0x3e75c28f    # 0.24f

    .line 86
    .line 87
    .line 88
    mul-float v0, v0, v3

    .line 89
    .line 90
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    const/16 v3, 0x19

    .line 95
    .line 96
    invoke-static {v3, v0}, Ljava/lang/Math;->min(II)I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    const/4 v3, 0x0

    .line 101
    invoke-static {v3, v0}, Ljava/lang/Math;->max(II)I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    invoke-static {v4, v0}, Lc2/a;->c(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    if-eqz v11, :cond_5

    .line 110
    .line 111
    invoke-static {v4}, Lw3/j0;->f(Landroid/graphics/Bitmap;)I

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    move v8, v0

    .line 116
    goto :goto_4

    .line 117
    :cond_5
    const/4 v0, -0x1

    .line 118
    const/4 v8, -0x1

    .line 119
    :goto_4
    iget-object v10, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->H:Landroid/os/Handler;

    .line 120
    .line 121
    new-instance v0, Lcom/anagh/openliquid/themestudio/o;

    .line 122
    .line 123
    invoke-direct/range {v0 .. v9}, Lcom/anagh/openliquid/themestudio/o;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;ILandroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Ljava/lang/String;IIZ)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v10, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 127
    .line 128
    .line 129
    :cond_6
    :goto_5
    return-void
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
