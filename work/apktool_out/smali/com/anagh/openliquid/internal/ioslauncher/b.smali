.class public final synthetic Lcom/anagh/openliquid/internal/ioslauncher/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Z

.field public final synthetic m:I

.field public final synthetic n:Ljava/lang/Object;

.field public final synthetic o:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILcom/anagh/openliquid/internal/r1;Ljava/util/ArrayList;Z)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    iput v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/b;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, Lcom/anagh/openliquid/internal/ioslauncher/b;->n:Ljava/lang/Object;

    iput p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/b;->m:I

    iput-boolean p4, p0, Lcom/anagh/openliquid/internal/ioslauncher/b;->l:Z

    iput-object p2, p0, Lcom/anagh/openliquid/internal/ioslauncher/b;->o:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;Lcom/anagh/openliquid/internal/Workspace;IZ)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/b;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/b;->n:Ljava/lang/Object;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/ioslauncher/b;->o:Ljava/lang/Object;

    iput p3, p0, Lcom/anagh/openliquid/internal/ioslauncher/b;->m:I

    iput-boolean p4, p0, Lcom/anagh/openliquid/internal/ioslauncher/b;->l:Z

    return-void
.end method

.method public synthetic constructor <init>(Lm3/k;ZILandroid/graphics/Bitmap;)V
    .locals 1

    .line 3
    const/4 v0, 0x1

    iput v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/b;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/b;->n:Ljava/lang/Object;

    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/ioslauncher/b;->l:Z

    iput p3, p0, Lcom/anagh/openliquid/internal/ioslauncher/b;->m:I

    iput-object p4, p0, Lcom/anagh/openliquid/internal/ioslauncher/b;->o:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    iget v3, v1, Lcom/anagh/openliquid/internal/ioslauncher/b;->k:I

    .line 6
    .line 7
    packed-switch v3, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    iget-object v3, v1, Lcom/anagh/openliquid/internal/ioslauncher/b;->n:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v3, Ljava/util/ArrayList;

    .line 13
    .line 14
    iget v4, v1, Lcom/anagh/openliquid/internal/ioslauncher/b;->m:I

    .line 15
    .line 16
    iget-boolean v5, v1, Lcom/anagh/openliquid/internal/ioslauncher/b;->l:Z

    .line 17
    .line 18
    iget-object v6, v1, Lcom/anagh/openliquid/internal/ioslauncher/b;->o:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v6, Lcom/anagh/openliquid/internal/r1;

    .line 21
    .line 22
    :try_start_0
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 23
    .line 24
    .line 25
    move-result v7

    .line 26
    :goto_0
    if-ge v0, v7, :cond_3

    .line 27
    .line 28
    if-lez v4, :cond_0

    .line 29
    .line 30
    sget v8, Lw3/M;->x:I

    .line 31
    .line 32
    if-eq v8, v4, :cond_0

    .line 33
    .line 34
    goto :goto_3

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    goto :goto_2

    .line 37
    :cond_0
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v8

    .line 41
    check-cast v8, Landroid/graphics/Bitmap;

    .line 42
    .line 43
    if-eqz v8, :cond_2

    .line 44
    .line 45
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 46
    .line 47
    .line 48
    move-result v9

    .line 49
    if-eqz v9, :cond_1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    invoke-static {v8}, Lw3/M;->r(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 53
    .line 54
    .line 55
    move-result-object v9

    .line 56
    if-eqz v5, :cond_2

    .line 57
    .line 58
    if-eqz v9, :cond_2

    .line 59
    .line 60
    if-eq v9, v8, :cond_2

    .line 61
    .line 62
    invoke-virtual {v9}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 63
    .line 64
    .line 65
    move-result v8

    .line 66
    if-nez v8, :cond_2

    .line 67
    .line 68
    sget-object v8, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->G:Lcom/anagh/openliquid/internal/s0;

    .line 69
    .line 70
    invoke-virtual {v9}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 71
    .line 72
    .line 73
    move-result v8

    .line 74
    if-nez v8, :cond_2

    .line 75
    .line 76
    invoke-static {v9, v2}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->g(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    .line 78
    .line 79
    :cond_2
    :goto_1
    add-int/2addr v0, v2

    .line 80
    goto :goto_0

    .line 81
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    :cond_3
    if-eqz v6, :cond_5

    .line 85
    .line 86
    if-lez v4, :cond_4

    .line 87
    .line 88
    sget v0, Lw3/M;->x:I

    .line 89
    .line 90
    if-ne v0, v4, :cond_5

    .line 91
    .line 92
    :cond_4
    sget-object v0, Lw3/M;->h0:Landroid/os/Handler;

    .line 93
    .line 94
    new-instance v3, Lw3/H;

    .line 95
    .line 96
    invoke-direct {v3, v4, v6, v2}, Lw3/H;-><init>(ILcom/anagh/openliquid/internal/r1;I)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 100
    .line 101
    .line 102
    :cond_5
    :goto_3
    return-void

    .line 103
    :pswitch_0
    iget-object v2, v1, Lcom/anagh/openliquid/internal/ioslauncher/b;->n:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v2, Lm3/k;

    .line 106
    .line 107
    iget-boolean v3, v2, Lm3/k;->C:Z

    .line 108
    .line 109
    if-eqz v3, :cond_6

    .line 110
    .line 111
    goto :goto_4

    .line 112
    :cond_6
    iput-boolean v0, v2, Lm3/k;->z:Z

    .line 113
    .line 114
    iget-boolean v3, v1, Lcom/anagh/openliquid/internal/ioslauncher/b;->l:Z

    .line 115
    .line 116
    if-eqz v3, :cond_7

    .line 117
    .line 118
    iget-object v3, v2, Lm3/k;->a:Ljava/lang/ref/WeakReference;

    .line 119
    .line 120
    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    move-object v4, v3

    .line 125
    check-cast v4, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 126
    .line 127
    if-eqz v4, :cond_7

    .line 128
    .line 129
    invoke-virtual {v4}, Landroid/view/View;->isAttachedToWindow()Z

    .line 130
    .line 131
    .line 132
    move-result v3

    .line 133
    if-eqz v3, :cond_7

    .line 134
    .line 135
    iget v3, v1, Lcom/anagh/openliquid/internal/ioslauncher/b;->m:I

    .line 136
    .line 137
    iput v3, v2, Lm3/k;->y:I

    .line 138
    .line 139
    iget v9, v2, Lm3/k;->t:I

    .line 140
    .line 141
    iget v10, v2, Lm3/k;->u:I

    .line 142
    .line 143
    const/4 v7, 0x0

    .line 144
    iget-object v3, v1, Lcom/anagh/openliquid/internal/ioslauncher/b;->o:Ljava/lang/Object;

    .line 145
    .line 146
    move-object v5, v3

    .line 147
    check-cast v5, Landroid/graphics/Bitmap;

    .line 148
    .line 149
    const/4 v6, 0x0

    .line 150
    const/4 v8, 0x0

    .line 151
    invoke-virtual/range {v4 .. v10}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->R(Landroid/graphics/Bitmap;IIZII)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 155
    .line 156
    .line 157
    iget-object v3, v2, Lm3/k;->H:Lcom/anagh/openliquid/internal/A0;

    .line 158
    .line 159
    if-eqz v3, :cond_7

    .line 160
    .line 161
    iget v15, v2, Lm3/k;->t:I

    .line 162
    .line 163
    iget v4, v2, Lm3/k;->u:I

    .line 164
    .line 165
    sget-object v6, Lcom/anagh/openliquid/internal/Folder;->l0:Ljava/lang/String;

    .line 166
    .line 167
    iget-object v3, v3, Lcom/anagh/openliquid/internal/A0;->k:Ljava/lang/Object;

    .line 168
    .line 169
    check-cast v3, Lcom/anagh/openliquid/internal/Folder;

    .line 170
    .line 171
    invoke-virtual {v3}, Landroid/view/View;->isAttachedToWindow()Z

    .line 172
    .line 173
    .line 174
    move-result v6

    .line 175
    if-eqz v6, :cond_7

    .line 176
    .line 177
    iget-object v11, v3, Lcom/anagh/openliquid/internal/Folder;->x:Lm3/e;

    .line 178
    .line 179
    if-eqz v11, :cond_7

    .line 180
    .line 181
    const/4 v13, 0x0

    .line 182
    const/4 v14, 0x0

    .line 183
    move/from16 v16, v4

    .line 184
    .line 185
    move-object v12, v5

    .line 186
    invoke-virtual/range {v11 .. v16}, Lm3/e;->f(Landroid/graphics/Bitmap;IIII)V

    .line 187
    .line 188
    .line 189
    :cond_7
    iget-boolean v3, v2, Lm3/k;->A:Z

    .line 190
    .line 191
    if-eqz v3, :cond_8

    .line 192
    .line 193
    iput-boolean v0, v2, Lm3/k;->A:Z

    .line 194
    .line 195
    iget-wide v3, v2, Lm3/k;->J:J

    .line 196
    .line 197
    const-wide/16 v5, 0x0

    .line 198
    .line 199
    iput-wide v5, v2, Lm3/k;->J:J

    .line 200
    .line 201
    invoke-virtual {v2, v3, v4}, Lm3/k;->d(J)V

    .line 202
    .line 203
    .line 204
    :cond_8
    :goto_4
    return-void

    .line 205
    :pswitch_1
    iget-object v0, v1, Lcom/anagh/openliquid/internal/ioslauncher/b;->n:Ljava/lang/Object;

    .line 206
    .line 207
    check-cast v0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 208
    .line 209
    iget-object v2, v1, Lcom/anagh/openliquid/internal/ioslauncher/b;->o:Ljava/lang/Object;

    .line 210
    .line 211
    check-cast v2, Lcom/anagh/openliquid/internal/Workspace;

    .line 212
    .line 213
    iget v3, v1, Lcom/anagh/openliquid/internal/ioslauncher/b;->m:I

    .line 214
    .line 215
    iget-boolean v4, v1, Lcom/anagh/openliquid/internal/ioslauncher/b;->l:Z

    .line 216
    .line 217
    invoke-static {v0, v2, v3, v4}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->j0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;Lcom/anagh/openliquid/internal/Workspace;IZ)V

    .line 218
    .line 219
    .line 220
    return-void

    .line 221
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
