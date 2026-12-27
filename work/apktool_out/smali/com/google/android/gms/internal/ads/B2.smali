.class public final synthetic Lcom/google/android/gms/internal/ads/B2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/google/android/gms/internal/ads/B2;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 7

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/B2;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/google/android/gms/internal/ads/wG;

    .line 7
    .line 8
    check-cast p2, Lcom/google/android/gms/internal/ads/wG;

    .line 9
    .line 10
    iget p1, p1, Lcom/google/android/gms/internal/ads/wG;->c:F

    .line 11
    .line 12
    iget p2, p2, Lcom/google/android/gms/internal/ads/wG;->c:F

    .line 13
    .line 14
    invoke-static {p1, p2}, Ljava/lang/Float;->compare(FF)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1

    .line 19
    :pswitch_0
    check-cast p1, Lcom/google/android/gms/internal/ads/wG;

    .line 20
    .line 21
    check-cast p2, Lcom/google/android/gms/internal/ads/wG;

    .line 22
    .line 23
    iget p1, p1, Lcom/google/android/gms/internal/ads/wG;->a:I

    .line 24
    .line 25
    iget p2, p2, Lcom/google/android/gms/internal/ads/wG;->a:I

    .line 26
    .line 27
    sub-int/2addr p1, p2

    .line 28
    return p1

    .line 29
    :pswitch_1
    check-cast p1, Lcom/google/android/gms/internal/ads/jG;

    .line 30
    .line 31
    check-cast p2, Lcom/google/android/gms/internal/ads/jG;

    .line 32
    .line 33
    iget-boolean v0, p1, Lcom/google/android/gms/internal/ads/jG;->o:Z

    .line 34
    .line 35
    sget-object v1, Lcom/google/android/gms/internal/ads/kG;->j:Lcom/google/android/gms/internal/ads/hu;

    .line 36
    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    iget-boolean v0, p1, Lcom/google/android/gms/internal/ads/jG;->r:Z

    .line 40
    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    new-instance v1, Lcom/google/android/gms/internal/ads/Pu;

    .line 45
    .line 46
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 47
    .line 48
    .line 49
    :goto_0
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/jG;->p:Lcom/google/android/gms/internal/ads/eG;

    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    iget v0, p1, Lcom/google/android/gms/internal/ads/jG;->u:I

    .line 55
    .line 56
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iget v2, p2, Lcom/google/android/gms/internal/ads/jG;->u:I

    .line 61
    .line 62
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-interface {v1, v0, v2}, Ljava/util/Comparator;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/iu;->f(I)Lcom/google/android/gms/internal/ads/ku;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iget p1, p1, Lcom/google/android/gms/internal/ads/jG;->t:I

    .line 75
    .line 76
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    iget p2, p2, Lcom/google/android/gms/internal/ads/jG;->t:I

    .line 81
    .line 82
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-virtual {v0, p1, p2, v1}, Lcom/google/android/gms/internal/ads/ku;->c(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lcom/google/android/gms/internal/ads/ku;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/ku;->a()I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    return p1

    .line 95
    :pswitch_2
    check-cast p1, Lcom/google/android/gms/internal/ads/jG;

    .line 96
    .line 97
    check-cast p2, Lcom/google/android/gms/internal/ads/jG;

    .line 98
    .line 99
    sget-object v0, Lcom/google/android/gms/internal/ads/ku;->a:Lcom/google/android/gms/internal/ads/iu;

    .line 100
    .line 101
    iget-boolean v1, p1, Lcom/google/android/gms/internal/ads/jG;->r:Z

    .line 102
    .line 103
    iget-boolean v2, p2, Lcom/google/android/gms/internal/ads/jG;->r:Z

    .line 104
    .line 105
    invoke-virtual {v0, v1, v2}, Lcom/google/android/gms/internal/ads/iu;->d(ZZ)Lcom/google/android/gms/internal/ads/ku;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    iget v1, p1, Lcom/google/android/gms/internal/ads/jG;->w:I

    .line 110
    .line 111
    iget v2, p2, Lcom/google/android/gms/internal/ads/jG;->w:I

    .line 112
    .line 113
    invoke-virtual {v0, v1, v2}, Lcom/google/android/gms/internal/ads/ku;->b(II)Lcom/google/android/gms/internal/ads/ku;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    iget-boolean v1, p1, Lcom/google/android/gms/internal/ads/jG;->x:Z

    .line 118
    .line 119
    iget-boolean v2, p2, Lcom/google/android/gms/internal/ads/jG;->x:Z

    .line 120
    .line 121
    invoke-virtual {v0, v1, v2}, Lcom/google/android/gms/internal/ads/ku;->d(ZZ)Lcom/google/android/gms/internal/ads/ku;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    iget-boolean v1, p1, Lcom/google/android/gms/internal/ads/jG;->s:Z

    .line 126
    .line 127
    iget-boolean v2, p2, Lcom/google/android/gms/internal/ads/jG;->s:Z

    .line 128
    .line 129
    invoke-virtual {v0, v1, v2}, Lcom/google/android/gms/internal/ads/ku;->d(ZZ)Lcom/google/android/gms/internal/ads/ku;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    iget-boolean v1, p1, Lcom/google/android/gms/internal/ads/jG;->o:Z

    .line 134
    .line 135
    iget-boolean v2, p2, Lcom/google/android/gms/internal/ads/jG;->o:Z

    .line 136
    .line 137
    invoke-virtual {v0, v1, v2}, Lcom/google/android/gms/internal/ads/ku;->d(ZZ)Lcom/google/android/gms/internal/ads/ku;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    iget-boolean v1, p1, Lcom/google/android/gms/internal/ads/jG;->q:Z

    .line 142
    .line 143
    iget-boolean v2, p2, Lcom/google/android/gms/internal/ads/jG;->q:Z

    .line 144
    .line 145
    invoke-virtual {v0, v1, v2}, Lcom/google/android/gms/internal/ads/ku;->d(ZZ)Lcom/google/android/gms/internal/ads/ku;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    iget v1, p1, Lcom/google/android/gms/internal/ads/jG;->v:I

    .line 150
    .line 151
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    iget v2, p2, Lcom/google/android/gms/internal/ads/jG;->v:I

    .line 156
    .line 157
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    sget-object v3, Lcom/google/android/gms/internal/ads/Gu;->m:Lcom/google/android/gms/internal/ads/Gu;

    .line 162
    .line 163
    invoke-virtual {v0, v1, v2, v3}, Lcom/google/android/gms/internal/ads/ku;->c(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lcom/google/android/gms/internal/ads/ku;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    iget-boolean v1, p2, Lcom/google/android/gms/internal/ads/jG;->z:Z

    .line 168
    .line 169
    iget-boolean v2, p1, Lcom/google/android/gms/internal/ads/jG;->z:Z

    .line 170
    .line 171
    invoke-virtual {v0, v2, v1}, Lcom/google/android/gms/internal/ads/ku;->d(ZZ)Lcom/google/android/gms/internal/ads/ku;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    iget-boolean v1, p2, Lcom/google/android/gms/internal/ads/jG;->A:Z

    .line 176
    .line 177
    iget-boolean v3, p1, Lcom/google/android/gms/internal/ads/jG;->A:Z

    .line 178
    .line 179
    invoke-virtual {v0, v3, v1}, Lcom/google/android/gms/internal/ads/ku;->d(ZZ)Lcom/google/android/gms/internal/ads/ku;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    if-eqz v2, :cond_1

    .line 184
    .line 185
    if-eqz v3, :cond_1

    .line 186
    .line 187
    iget p1, p1, Lcom/google/android/gms/internal/ads/jG;->B:I

    .line 188
    .line 189
    iget p2, p2, Lcom/google/android/gms/internal/ads/jG;->B:I

    .line 190
    .line 191
    invoke-virtual {v0, p1, p2}, Lcom/google/android/gms/internal/ads/ku;->b(II)Lcom/google/android/gms/internal/ads/ku;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    :cond_1
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/ku;->a()I

    .line 196
    .line 197
    .line 198
    move-result p1

    .line 199
    return p1

    .line 200
    :pswitch_3
    check-cast p1, Ljava/util/List;

    .line 201
    .line 202
    check-cast p2, Ljava/util/List;

    .line 203
    .line 204
    const/4 v0, 0x0

    .line 205
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    check-cast p1, Lcom/google/android/gms/internal/ads/gG;

    .line 210
    .line 211
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object p2

    .line 215
    check-cast p2, Lcom/google/android/gms/internal/ads/gG;

    .line 216
    .line 217
    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/ads/gG;->c(Lcom/google/android/gms/internal/ads/gG;)I

    .line 218
    .line 219
    .line 220
    move-result p1

    .line 221
    return p1

    .line 222
    :pswitch_4
    check-cast p1, Ljava/util/List;

    .line 223
    .line 224
    check-cast p2, Ljava/util/List;

    .line 225
    .line 226
    new-instance v0, Lcom/google/android/gms/internal/ads/B2;

    .line 227
    .line 228
    const/16 v1, 0xb

    .line 229
    .line 230
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/ads/B2;-><init>(I)V

    .line 231
    .line 232
    .line 233
    invoke-static {p1, v0}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    check-cast v0, Lcom/google/android/gms/internal/ads/jG;

    .line 238
    .line 239
    new-instance v1, Lcom/google/android/gms/internal/ads/B2;

    .line 240
    .line 241
    const/16 v2, 0xb

    .line 242
    .line 243
    invoke-direct {v1, v2}, Lcom/google/android/gms/internal/ads/B2;-><init>(I)V

    .line 244
    .line 245
    .line 246
    invoke-static {p2, v1}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    check-cast v1, Lcom/google/android/gms/internal/ads/jG;

    .line 251
    .line 252
    new-instance v2, Lcom/google/android/gms/internal/ads/B2;

    .line 253
    .line 254
    const/16 v3, 0xb

    .line 255
    .line 256
    invoke-direct {v2, v3}, Lcom/google/android/gms/internal/ads/B2;-><init>(I)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v2, v0, v1}, Lcom/google/android/gms/internal/ads/B2;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    .line 260
    .line 261
    .line 262
    move-result v0

    .line 263
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/iu;->f(I)Lcom/google/android/gms/internal/ads/ku;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 268
    .line 269
    .line 270
    move-result v1

    .line 271
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 272
    .line 273
    .line 274
    move-result v2

    .line 275
    invoke-virtual {v0, v1, v2}, Lcom/google/android/gms/internal/ads/ku;->b(II)Lcom/google/android/gms/internal/ads/ku;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    new-instance v1, Lcom/google/android/gms/internal/ads/B2;

    .line 280
    .line 281
    const/16 v2, 0xc

    .line 282
    .line 283
    invoke-direct {v1, v2}, Lcom/google/android/gms/internal/ads/B2;-><init>(I)V

    .line 284
    .line 285
    .line 286
    invoke-static {p1, v1}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object p1

    .line 290
    check-cast p1, Lcom/google/android/gms/internal/ads/jG;

    .line 291
    .line 292
    new-instance v1, Lcom/google/android/gms/internal/ads/B2;

    .line 293
    .line 294
    const/16 v2, 0xc

    .line 295
    .line 296
    invoke-direct {v1, v2}, Lcom/google/android/gms/internal/ads/B2;-><init>(I)V

    .line 297
    .line 298
    .line 299
    invoke-static {p2, v1}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object p2

    .line 303
    check-cast p2, Lcom/google/android/gms/internal/ads/jG;

    .line 304
    .line 305
    new-instance v1, Lcom/google/android/gms/internal/ads/B2;

    .line 306
    .line 307
    const/16 v2, 0xc

    .line 308
    .line 309
    invoke-direct {v1, v2}, Lcom/google/android/gms/internal/ads/B2;-><init>(I)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v0, p1, p2, v1}, Lcom/google/android/gms/internal/ads/ku;->c(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lcom/google/android/gms/internal/ads/ku;

    .line 313
    .line 314
    .line 315
    move-result-object p1

    .line 316
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/ku;->a()I

    .line 317
    .line 318
    .line 319
    move-result p1

    .line 320
    return p1

    .line 321
    :pswitch_5
    check-cast p1, Ljava/util/List;

    .line 322
    .line 323
    check-cast p2, Ljava/util/List;

    .line 324
    .line 325
    invoke-static {p1}, Ljava/util/Collections;->max(Ljava/util/Collection;)Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object p1

    .line 329
    check-cast p1, Lcom/google/android/gms/internal/ads/aG;

    .line 330
    .line 331
    invoke-static {p2}, Ljava/util/Collections;->max(Ljava/util/Collection;)Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object p2

    .line 335
    check-cast p2, Lcom/google/android/gms/internal/ads/aG;

    .line 336
    .line 337
    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/ads/aG;->c(Lcom/google/android/gms/internal/ads/aG;)I

    .line 338
    .line 339
    .line 340
    move-result p1

    .line 341
    return p1

    .line 342
    :pswitch_6
    check-cast p1, Ljava/util/List;

    .line 343
    .line 344
    check-cast p2, Ljava/util/List;

    .line 345
    .line 346
    const/4 v0, 0x0

    .line 347
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 348
    .line 349
    .line 350
    move-result-object p1

    .line 351
    check-cast p1, Lcom/google/android/gms/internal/ads/bG;

    .line 352
    .line 353
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object p2

    .line 357
    check-cast p2, Lcom/google/android/gms/internal/ads/bG;

    .line 358
    .line 359
    iget p1, p1, Lcom/google/android/gms/internal/ads/bG;->p:I

    .line 360
    .line 361
    iget p2, p2, Lcom/google/android/gms/internal/ads/bG;->p:I

    .line 362
    .line 363
    invoke-static {p1, p2}, Ljava/lang/Integer;->compare(II)I

    .line 364
    .line 365
    .line 366
    move-result p1

    .line 367
    return p1

    .line 368
    :pswitch_7
    check-cast p1, Ljava/lang/Integer;

    .line 369
    .line 370
    check-cast p2, Ljava/lang/Integer;

    .line 371
    .line 372
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 373
    .line 374
    .line 375
    move-result v0

    .line 376
    const/4 v1, -0x1

    .line 377
    if-ne v0, v1, :cond_2

    .line 378
    .line 379
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 380
    .line 381
    .line 382
    move-result p1

    .line 383
    if-ne p1, v1, :cond_4

    .line 384
    .line 385
    const/4 v1, 0x0

    .line 386
    goto :goto_1

    .line 387
    :cond_2
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 388
    .line 389
    .line 390
    move-result v0

    .line 391
    if-ne v0, v1, :cond_3

    .line 392
    .line 393
    const/4 v1, 0x1

    .line 394
    goto :goto_1

    .line 395
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 396
    .line 397
    .line 398
    move-result p1

    .line 399
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 400
    .line 401
    .line 402
    move-result p2

    .line 403
    sub-int v1, p1, p2

    .line 404
    .line 405
    :cond_4
    :goto_1
    return v1

    .line 406
    :pswitch_8
    check-cast p1, Lcom/google/android/gms/internal/ads/A0;

    .line 407
    .line 408
    check-cast p2, Lcom/google/android/gms/internal/ads/A0;

    .line 409
    .line 410
    iget p2, p2, Lcom/google/android/gms/internal/ads/A0;->i:I

    .line 411
    .line 412
    iget p1, p1, Lcom/google/android/gms/internal/ads/A0;->i:I

    .line 413
    .line 414
    sub-int/2addr p2, p1

    .line 415
    return p2

    .line 416
    :pswitch_9
    check-cast p1, Lcom/google/android/gms/internal/ads/O5;

    .line 417
    .line 418
    check-cast p2, Lcom/google/android/gms/internal/ads/O5;

    .line 419
    .line 420
    iget v0, p1, Lcom/google/android/gms/internal/ads/O5;->b:F

    .line 421
    .line 422
    iget v1, p2, Lcom/google/android/gms/internal/ads/O5;->b:F

    .line 423
    .line 424
    const/4 v2, -0x1

    .line 425
    cmpg-float v3, v0, v1

    .line 426
    .line 427
    if-gez v3, :cond_5

    .line 428
    .line 429
    goto :goto_3

    .line 430
    :cond_5
    const/4 v3, 0x1

    .line 431
    cmpl-float v4, v0, v1

    .line 432
    .line 433
    if-lez v4, :cond_6

    .line 434
    .line 435
    :goto_2
    const/4 v2, 0x1

    .line 436
    goto :goto_3

    .line 437
    :cond_6
    iget v4, p1, Lcom/google/android/gms/internal/ads/O5;->a:F

    .line 438
    .line 439
    iget v5, p2, Lcom/google/android/gms/internal/ads/O5;->a:F

    .line 440
    .line 441
    cmpg-float v6, v4, v5

    .line 442
    .line 443
    if-gez v6, :cond_7

    .line 444
    .line 445
    goto :goto_3

    .line 446
    :cond_7
    cmpl-float v6, v4, v5

    .line 447
    .line 448
    if-lez v6, :cond_8

    .line 449
    .line 450
    goto :goto_2

    .line 451
    :cond_8
    iget v6, p1, Lcom/google/android/gms/internal/ads/O5;->d:F

    .line 452
    .line 453
    sub-float/2addr v6, v0

    .line 454
    iget p1, p1, Lcom/google/android/gms/internal/ads/O5;->c:F

    .line 455
    .line 456
    sub-float/2addr p1, v4

    .line 457
    iget v0, p2, Lcom/google/android/gms/internal/ads/O5;->d:F

    .line 458
    .line 459
    sub-float/2addr v0, v1

    .line 460
    iget p2, p2, Lcom/google/android/gms/internal/ads/O5;->c:F

    .line 461
    .line 462
    sub-float/2addr p2, v5

    .line 463
    mul-float v6, v6, p1

    .line 464
    .line 465
    mul-float v0, v0, p2

    .line 466
    .line 467
    cmpl-float p1, v6, v0

    .line 468
    .line 469
    if-lez p1, :cond_9

    .line 470
    .line 471
    goto :goto_3

    .line 472
    :cond_9
    cmpg-float p1, v6, v0

    .line 473
    .line 474
    if-gez p1, :cond_a

    .line 475
    .line 476
    goto :goto_2

    .line 477
    :cond_a
    const/4 v2, 0x0

    .line 478
    :goto_3
    return v2

    .line 479
    :pswitch_a
    check-cast p1, Lcom/google/android/gms/internal/ads/R5;

    .line 480
    .line 481
    check-cast p2, Lcom/google/android/gms/internal/ads/R5;

    .line 482
    .line 483
    iget v0, p1, Lcom/google/android/gms/internal/ads/R5;->c:I

    .line 484
    .line 485
    iget v1, p2, Lcom/google/android/gms/internal/ads/R5;->c:I

    .line 486
    .line 487
    sub-int/2addr v0, v1

    .line 488
    if-eqz v0, :cond_b

    .line 489
    .line 490
    goto :goto_4

    .line 491
    :cond_b
    iget-wide v0, p1, Lcom/google/android/gms/internal/ads/R5;->a:J

    .line 492
    .line 493
    iget-wide p1, p2, Lcom/google/android/gms/internal/ads/R5;->a:J

    .line 494
    .line 495
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Long;->compare(JJ)I

    .line 496
    .line 497
    .line 498
    move-result v0

    .line 499
    :goto_4
    return v0

    .line 500
    :pswitch_b
    check-cast p1, [B

    .line 501
    .line 502
    check-cast p2, [B

    .line 503
    .line 504
    array-length p1, p1

    .line 505
    array-length p2, p2

    .line 506
    sub-int/2addr p1, p2

    .line 507
    return p1

    .line 508
    :pswitch_c
    check-cast p1, Lcom/google/android/gms/internal/ads/A2;

    .line 509
    .line 510
    check-cast p2, Lcom/google/android/gms/internal/ads/A2;

    .line 511
    .line 512
    iget-wide v0, p1, Lcom/google/android/gms/internal/ads/A2;->b:J

    .line 513
    .line 514
    iget-wide p1, p2, Lcom/google/android/gms/internal/ads/A2;->b:J

    .line 515
    .line 516
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Long;->compare(JJ)I

    .line 517
    .line 518
    .line 519
    move-result p1

    .line 520
    return p1

    .line 521
    :pswitch_d
    check-cast p1, Lcom/google/android/gms/internal/ads/C2;

    .line 522
    .line 523
    check-cast p2, Lcom/google/android/gms/internal/ads/C2;

    .line 524
    .line 525
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/C2;->a:Lcom/google/android/gms/internal/ads/D2;

    .line 526
    .line 527
    iget p1, p1, Lcom/google/android/gms/internal/ads/D2;->b:I

    .line 528
    .line 529
    iget-object p2, p2, Lcom/google/android/gms/internal/ads/C2;->a:Lcom/google/android/gms/internal/ads/D2;

    .line 530
    .line 531
    iget p2, p2, Lcom/google/android/gms/internal/ads/D2;->b:I

    .line 532
    .line 533
    invoke-static {p1, p2}, Ljava/lang/Integer;->compare(II)I

    .line 534
    .line 535
    .line 536
    move-result p1

    .line 537
    return p1

    .line 538
    nop

    .line 539
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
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
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
.end method
