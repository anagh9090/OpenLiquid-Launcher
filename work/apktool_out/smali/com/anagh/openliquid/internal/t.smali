.class public final synthetic Lcom/anagh/openliquid/internal/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:I

.field public final synthetic m:I

.field public final synthetic n:Z

.field public final synthetic o:Ljava/lang/Object;

.field public final synthetic p:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/BlurScreenLayout;ILcom/anagh/openliquid/internal/C;IZ)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lcom/anagh/openliquid/internal/t;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/t;->o:Ljava/lang/Object;

    iput p2, p0, Lcom/anagh/openliquid/internal/t;->l:I

    iput-object p3, p0, Lcom/anagh/openliquid/internal/t;->p:Ljava/lang/Object;

    iput p4, p0, Lcom/anagh/openliquid/internal/t;->m:I

    iput-boolean p5, p0, Lcom/anagh/openliquid/internal/t;->n:Z

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/ArrayList;IIZLcom/anagh/openliquid/internal/r1;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lcom/anagh/openliquid/internal/t;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/t;->o:Ljava/lang/Object;

    iput p2, p0, Lcom/anagh/openliquid/internal/t;->l:I

    iput p3, p0, Lcom/anagh/openliquid/internal/t;->m:I

    iput-boolean p4, p0, Lcom/anagh/openliquid/internal/t;->n:Z

    iput-object p5, p0, Lcom/anagh/openliquid/internal/t;->p:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 13

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    iget v2, p0, Lcom/anagh/openliquid/internal/t;->k:I

    .line 4
    .line 5
    packed-switch v2, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, Lcom/anagh/openliquid/internal/t;->o:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v2, Ljava/util/ArrayList;

    .line 11
    .line 12
    iget v3, p0, Lcom/anagh/openliquid/internal/t;->l:I

    .line 13
    .line 14
    iget v4, p0, Lcom/anagh/openliquid/internal/t;->m:I

    .line 15
    .line 16
    iget-boolean v5, p0, Lcom/anagh/openliquid/internal/t;->n:Z

    .line 17
    .line 18
    iget-object v6, p0, Lcom/anagh/openliquid/internal/t;->p:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v6, Lcom/anagh/openliquid/internal/r1;

    .line 21
    .line 22
    :try_start_0
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 23
    .line 24
    .line 25
    move-result v7

    .line 26
    const/4 v8, 0x0

    .line 27
    const/4 v9, 0x0

    .line 28
    :goto_0
    if-ge v9, v7, :cond_8

    .line 29
    .line 30
    if-lez v3, :cond_0

    .line 31
    .line 32
    sget v10, Lw3/M;->x:I

    .line 33
    .line 34
    if-eq v10, v3, :cond_0

    .line 35
    .line 36
    goto :goto_5

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    goto :goto_4

    .line 39
    :cond_0
    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v10

    .line 43
    check-cast v10, Landroid/graphics/Bitmap;

    .line 44
    .line 45
    if-eqz v10, :cond_7

    .line 46
    .line 47
    invoke-virtual {v10}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 48
    .line 49
    .line 50
    move-result v11

    .line 51
    if-eqz v11, :cond_1

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_1
    const/4 v11, 0x3

    .line 55
    if-ne v4, v11, :cond_5

    .line 56
    .line 57
    invoke-static {v10}, Lw3/b;->p(Landroid/graphics/Bitmap;)Z

    .line 58
    .line 59
    .line 60
    move-result v11

    .line 61
    if-eqz v11, :cond_2

    .line 62
    .line 63
    invoke-static {v10, v5}, Lw3/M;->v(Landroid/graphics/Bitmap;Z)Landroid/graphics/Bitmap;

    .line 64
    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_2
    invoke-static {v10}, Lw3/M;->f(Landroid/graphics/Bitmap;)I

    .line 68
    .line 69
    .line 70
    move-result v11

    .line 71
    if-nez v11, :cond_3

    .line 72
    .line 73
    const/4 v11, 0x1

    .line 74
    goto :goto_1

    .line 75
    :cond_3
    const/4 v11, 0x0

    .line 76
    :goto_1
    sget-object v12, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->G:Lcom/anagh/openliquid/internal/s0;

    .line 77
    .line 78
    invoke-virtual {v10}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 79
    .line 80
    .line 81
    move-result v12

    .line 82
    if-nez v12, :cond_7

    .line 83
    .line 84
    if-eqz v11, :cond_4

    .line 85
    .line 86
    const/4 v11, 0x0

    .line 87
    goto :goto_2

    .line 88
    :cond_4
    const/4 v11, 0x2

    .line 89
    :goto_2
    invoke-static {v10, v11}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->g(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 90
    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_5
    if-ne v4, v0, :cond_7

    .line 94
    .line 95
    invoke-static {v10}, Lw3/b;->p(Landroid/graphics/Bitmap;)Z

    .line 96
    .line 97
    .line 98
    move-result v11

    .line 99
    if-eqz v11, :cond_6

    .line 100
    .line 101
    invoke-static {v10}, Lw3/M;->A(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 102
    .line 103
    .line 104
    goto :goto_3

    .line 105
    :cond_6
    invoke-static {v10}, Lw3/M;->f(Landroid/graphics/Bitmap;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 106
    .line 107
    .line 108
    :cond_7
    :goto_3
    add-int/2addr v9, v1

    .line 109
    goto :goto_0

    .line 110
    :goto_4
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    :cond_8
    if-lez v3, :cond_9

    .line 114
    .line 115
    sget v0, Lw3/M;->x:I

    .line 116
    .line 117
    if-ne v0, v3, :cond_a

    .line 118
    .line 119
    :cond_9
    sget-object v0, Lw3/M;->h0:Landroid/os/Handler;

    .line 120
    .line 121
    new-instance v2, Lw3/I;

    .line 122
    .line 123
    invoke-direct {v2, v3, v6, v1}, Lw3/I;-><init>(ILcom/anagh/openliquid/internal/r1;I)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 127
    .line 128
    .line 129
    :cond_a
    :goto_5
    return-void

    .line 130
    :pswitch_0
    sget-object v1, Lcom/anagh/openliquid/internal/BlurScreenLayout;->T:Ljava/lang/Boolean;

    .line 131
    .line 132
    iget-object v1, p0, Lcom/anagh/openliquid/internal/t;->p:Ljava/lang/Object;

    .line 133
    .line 134
    check-cast v1, Lcom/anagh/openliquid/internal/C;

    .line 135
    .line 136
    iget v2, p0, Lcom/anagh/openliquid/internal/t;->m:I

    .line 137
    .line 138
    iget-boolean v3, p0, Lcom/anagh/openliquid/internal/t;->n:Z

    .line 139
    .line 140
    iget-object v4, p0, Lcom/anagh/openliquid/internal/t;->o:Ljava/lang/Object;

    .line 141
    .line 142
    check-cast v4, Lcom/anagh/openliquid/internal/BlurScreenLayout;

    .line 143
    .line 144
    iget v5, p0, Lcom/anagh/openliquid/internal/t;->l:I

    .line 145
    .line 146
    invoke-virtual {v4, v5, v2, v1, v3}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->i(IILcom/anagh/openliquid/internal/C;Z)Landroid/graphics/Bitmap;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    iget-object v2, v4, Lcom/anagh/openliquid/internal/BlurScreenLayout;->n:Landroid/os/Handler;

    .line 151
    .line 152
    new-instance v3, Lcom/anagh/openliquid/internal/s;

    .line 153
    .line 154
    invoke-direct {v3, v4, v5, v1, v0}, Lcom/anagh/openliquid/internal/s;-><init>(Lcom/anagh/openliquid/internal/BlurScreenLayout;ILandroid/graphics/Bitmap;I)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 158
    .line 159
    .line 160
    return-void

    .line 161
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
