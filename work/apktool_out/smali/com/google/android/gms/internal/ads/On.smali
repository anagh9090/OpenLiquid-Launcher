.class public abstract Lcom/google/android/gms/internal/ads/On;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/en;


# virtual methods
.method public final a(Lcom/google/android/gms/internal/ads/Eq;Lcom/google/android/gms/internal/ads/zq;)LW2/a;
    .locals 37

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const-string v3, "pubid"

    .line 7
    .line 8
    const-string v4, ""

    .line 9
    .line 10
    iget-object v5, v1, Lcom/google/android/gms/internal/ads/zq;->v:Lorg/json/JSONObject;

    .line 11
    .line 12
    invoke-virtual {v5, v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    iget-object v4, v0, Lcom/google/android/gms/internal/ads/Eq;->a:Lcom/google/android/gms/internal/ads/Yi;

    .line 17
    .line 18
    iget-object v4, v4, Lcom/google/android/gms/internal/ads/Yi;->l:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v4, Lcom/google/android/gms/internal/ads/Iq;

    .line 21
    .line 22
    new-instance v6, Lcom/google/android/gms/internal/ads/Hq;

    .line 23
    .line 24
    invoke-direct {v6}, Lcom/google/android/gms/internal/ads/Hq;-><init>()V

    .line 25
    .line 26
    .line 27
    iget-object v7, v4, Lcom/google/android/gms/internal/ads/Iq;->o:LJ0/n;

    .line 28
    .line 29
    iget v7, v7, LJ0/n;->l:I

    .line 30
    .line 31
    iget-object v8, v6, Lcom/google/android/gms/internal/ads/Hq;->o:LJ0/n;

    .line 32
    .line 33
    iput v7, v8, LJ0/n;->l:I

    .line 34
    .line 35
    iget-object v7, v4, Lcom/google/android/gms/internal/ads/Iq;->d:LB1/V0;

    .line 36
    .line 37
    iput-object v7, v6, Lcom/google/android/gms/internal/ads/Hq;->a:LB1/V0;

    .line 38
    .line 39
    iget-object v8, v4, Lcom/google/android/gms/internal/ads/Iq;->e:LB1/Y0;

    .line 40
    .line 41
    iput-object v8, v6, Lcom/google/android/gms/internal/ads/Hq;->b:LB1/Y0;

    .line 42
    .line 43
    iget-object v8, v4, Lcom/google/android/gms/internal/ads/Iq;->t:LB1/S;

    .line 44
    .line 45
    iput-object v8, v6, Lcom/google/android/gms/internal/ads/Hq;->u:LB1/S;

    .line 46
    .line 47
    iget-object v8, v4, Lcom/google/android/gms/internal/ads/Iq;->f:Ljava/lang/String;

    .line 48
    .line 49
    iput-object v8, v6, Lcom/google/android/gms/internal/ads/Hq;->c:Ljava/lang/String;

    .line 50
    .line 51
    iget-object v8, v4, Lcom/google/android/gms/internal/ads/Iq;->a:LB1/S0;

    .line 52
    .line 53
    iput-object v8, v6, Lcom/google/android/gms/internal/ads/Hq;->d:LB1/S0;

    .line 54
    .line 55
    iget-object v8, v4, Lcom/google/android/gms/internal/ads/Iq;->g:Ljava/util/ArrayList;

    .line 56
    .line 57
    iput-object v8, v6, Lcom/google/android/gms/internal/ads/Hq;->f:Ljava/util/ArrayList;

    .line 58
    .line 59
    iget-object v8, v4, Lcom/google/android/gms/internal/ads/Iq;->h:Ljava/util/ArrayList;

    .line 60
    .line 61
    iput-object v8, v6, Lcom/google/android/gms/internal/ads/Hq;->g:Ljava/util/ArrayList;

    .line 62
    .line 63
    iget-object v8, v4, Lcom/google/android/gms/internal/ads/Iq;->i:Lcom/google/android/gms/internal/ads/q8;

    .line 64
    .line 65
    iput-object v8, v6, Lcom/google/android/gms/internal/ads/Hq;->h:Lcom/google/android/gms/internal/ads/q8;

    .line 66
    .line 67
    iget-object v8, v4, Lcom/google/android/gms/internal/ads/Iq;->j:LB1/b1;

    .line 68
    .line 69
    iput-object v8, v6, Lcom/google/android/gms/internal/ads/Hq;->i:LB1/b1;

    .line 70
    .line 71
    iget-object v8, v4, Lcom/google/android/gms/internal/ads/Iq;->l:Lx1/a;

    .line 72
    .line 73
    iput-object v8, v6, Lcom/google/android/gms/internal/ads/Hq;->j:Lx1/a;

    .line 74
    .line 75
    if-eqz v8, :cond_0

    .line 76
    .line 77
    iget-boolean v8, v8, Lx1/a;->k:Z

    .line 78
    .line 79
    iput-boolean v8, v6, Lcom/google/android/gms/internal/ads/Hq;->e:Z

    .line 80
    .line 81
    :cond_0
    iget-object v8, v4, Lcom/google/android/gms/internal/ads/Iq;->m:Lx1/d;

    .line 82
    .line 83
    iput-object v8, v6, Lcom/google/android/gms/internal/ads/Hq;->k:Lx1/d;

    .line 84
    .line 85
    if-eqz v8, :cond_1

    .line 86
    .line 87
    iget-boolean v9, v8, Lx1/d;->k:Z

    .line 88
    .line 89
    iput-boolean v9, v6, Lcom/google/android/gms/internal/ads/Hq;->e:Z

    .line 90
    .line 91
    iget-object v8, v8, Lx1/d;->l:LB1/O;

    .line 92
    .line 93
    iput-object v8, v6, Lcom/google/android/gms/internal/ads/Hq;->l:LB1/O;

    .line 94
    .line 95
    :cond_1
    iget-boolean v8, v4, Lcom/google/android/gms/internal/ads/Iq;->p:Z

    .line 96
    .line 97
    iput-boolean v8, v6, Lcom/google/android/gms/internal/ads/Hq;->p:Z

    .line 98
    .line 99
    iget-boolean v8, v4, Lcom/google/android/gms/internal/ads/Iq;->q:Z

    .line 100
    .line 101
    iput-boolean v8, v6, Lcom/google/android/gms/internal/ads/Hq;->q:Z

    .line 102
    .line 103
    iget-object v8, v4, Lcom/google/android/gms/internal/ads/Iq;->c:Lcom/google/android/gms/internal/ads/Ao;

    .line 104
    .line 105
    iput-object v8, v6, Lcom/google/android/gms/internal/ads/Hq;->r:Lcom/google/android/gms/internal/ads/Ao;

    .line 106
    .line 107
    iget-boolean v8, v4, Lcom/google/android/gms/internal/ads/Iq;->r:Z

    .line 108
    .line 109
    iput-boolean v8, v6, Lcom/google/android/gms/internal/ads/Hq;->s:Z

    .line 110
    .line 111
    iget-object v4, v4, Lcom/google/android/gms/internal/ads/Iq;->s:Landroid/os/Bundle;

    .line 112
    .line 113
    iput-object v4, v6, Lcom/google/android/gms/internal/ads/Hq;->t:Landroid/os/Bundle;

    .line 114
    .line 115
    iput-object v3, v6, Lcom/google/android/gms/internal/ads/Hq;->c:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v3, v7, LB1/V0;->w:Landroid/os/Bundle;

    .line 118
    .line 119
    if-nez v3, :cond_2

    .line 120
    .line 121
    new-instance v3, Landroid/os/Bundle;

    .line 122
    .line 123
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_2
    new-instance v4, Landroid/os/Bundle;

    .line 128
    .line 129
    invoke-direct {v4, v3}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 130
    .line 131
    .line 132
    move-object v3, v4

    .line 133
    :goto_0
    const-string v4, "com.google.ads.mediation.admob.AdMobAdapter"

    .line 134
    .line 135
    invoke-virtual {v3, v4}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 136
    .line 137
    .line 138
    move-result-object v8

    .line 139
    if-nez v8, :cond_3

    .line 140
    .line 141
    new-instance v8, Landroid/os/Bundle;

    .line 142
    .line 143
    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 144
    .line 145
    .line 146
    move-object v12, v8

    .line 147
    goto :goto_1

    .line 148
    :cond_3
    new-instance v9, Landroid/os/Bundle;

    .line 149
    .line 150
    invoke-direct {v9, v8}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 151
    .line 152
    .line 153
    move-object v12, v9

    .line 154
    :goto_1
    const-string v8, "gw"

    .line 155
    .line 156
    invoke-virtual {v12, v8, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 157
    .line 158
    .line 159
    const-string v8, "mad_hac"

    .line 160
    .line 161
    const/4 v9, 0x0

    .line 162
    invoke-virtual {v5, v8, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v10

    .line 166
    if-eqz v10, :cond_4

    .line 167
    .line 168
    invoke-virtual {v12, v8, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    :cond_4
    const-string v8, "adJson"

    .line 172
    .line 173
    invoke-virtual {v5, v8, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v5

    .line 177
    if-eqz v5, :cond_5

    .line 178
    .line 179
    const-string v8, "_ad"

    .line 180
    .line 181
    invoke-virtual {v12, v8, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    :cond_5
    const-string v5, "_noRefresh"

    .line 185
    .line 186
    invoke-virtual {v12, v5, v2}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 187
    .line 188
    .line 189
    iget-object v5, v1, Lcom/google/android/gms/internal/ads/zq;->D:Lorg/json/JSONObject;

    .line 190
    .line 191
    invoke-virtual {v5}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    .line 192
    .line 193
    .line 194
    move-result-object v8

    .line 195
    :cond_6
    :goto_2
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 196
    .line 197
    .line 198
    move-result v10

    .line 199
    if-eqz v10, :cond_7

    .line 200
    .line 201
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v10

    .line 205
    check-cast v10, Ljava/lang/String;

    .line 206
    .line 207
    invoke-virtual {v5, v10, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v11

    .line 211
    if-eqz v10, :cond_6

    .line 212
    .line 213
    invoke-virtual {v12, v10, v11}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    goto :goto_2

    .line 217
    :cond_7
    invoke-virtual {v3, v4, v12}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 218
    .line 219
    .line 220
    new-instance v8, LB1/V0;

    .line 221
    .line 222
    iget-object v4, v7, LB1/V0;->H:Ljava/lang/String;

    .line 223
    .line 224
    iget v5, v7, LB1/V0;->I:I

    .line 225
    .line 226
    iget v9, v7, LB1/V0;->k:I

    .line 227
    .line 228
    iget-wide v10, v7, LB1/V0;->l:J

    .line 229
    .line 230
    iget v13, v7, LB1/V0;->n:I

    .line 231
    .line 232
    iget-object v14, v7, LB1/V0;->o:Ljava/util/List;

    .line 233
    .line 234
    iget-boolean v15, v7, LB1/V0;->p:Z

    .line 235
    .line 236
    iget v2, v7, LB1/V0;->q:I

    .line 237
    .line 238
    move/from16 v16, v2

    .line 239
    .line 240
    iget-boolean v2, v7, LB1/V0;->r:Z

    .line 241
    .line 242
    move/from16 v17, v2

    .line 243
    .line 244
    iget-object v2, v7, LB1/V0;->s:Ljava/lang/String;

    .line 245
    .line 246
    move-object/from16 v18, v2

    .line 247
    .line 248
    iget-object v2, v7, LB1/V0;->t:LB1/R0;

    .line 249
    .line 250
    move-object/from16 v19, v2

    .line 251
    .line 252
    iget-object v2, v7, LB1/V0;->u:Landroid/location/Location;

    .line 253
    .line 254
    move-object/from16 v20, v2

    .line 255
    .line 256
    iget-object v2, v7, LB1/V0;->v:Ljava/lang/String;

    .line 257
    .line 258
    move-object/from16 v21, v2

    .line 259
    .line 260
    iget-object v2, v7, LB1/V0;->x:Landroid/os/Bundle;

    .line 261
    .line 262
    move-object/from16 v23, v2

    .line 263
    .line 264
    iget-object v2, v7, LB1/V0;->y:Ljava/util/List;

    .line 265
    .line 266
    move-object/from16 v24, v2

    .line 267
    .line 268
    iget-object v2, v7, LB1/V0;->z:Ljava/lang/String;

    .line 269
    .line 270
    move-object/from16 v25, v2

    .line 271
    .line 272
    iget-object v2, v7, LB1/V0;->A:Ljava/lang/String;

    .line 273
    .line 274
    move-object/from16 v26, v2

    .line 275
    .line 276
    iget-boolean v2, v7, LB1/V0;->B:Z

    .line 277
    .line 278
    move/from16 v27, v2

    .line 279
    .line 280
    iget-object v2, v7, LB1/V0;->C:LB1/N;

    .line 281
    .line 282
    move-object/from16 v28, v2

    .line 283
    .line 284
    iget v2, v7, LB1/V0;->D:I

    .line 285
    .line 286
    move/from16 v29, v2

    .line 287
    .line 288
    iget-object v2, v7, LB1/V0;->E:Ljava/lang/String;

    .line 289
    .line 290
    move-object/from16 v30, v2

    .line 291
    .line 292
    iget-object v2, v7, LB1/V0;->F:Ljava/util/List;

    .line 293
    .line 294
    move-object/from16 v31, v2

    .line 295
    .line 296
    iget v2, v7, LB1/V0;->G:I

    .line 297
    .line 298
    move/from16 v32, v2

    .line 299
    .line 300
    move-object/from16 v22, v3

    .line 301
    .line 302
    iget-wide v2, v7, LB1/V0;->J:J

    .line 303
    .line 304
    move-wide/from16 v35, v2

    .line 305
    .line 306
    move-object/from16 v33, v4

    .line 307
    .line 308
    move/from16 v34, v5

    .line 309
    .line 310
    invoke-direct/range {v8 .. v36}, LB1/V0;-><init>(IJLandroid/os/Bundle;ILjava/util/List;ZIZLjava/lang/String;LB1/R0;Landroid/location/Location;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLB1/N;ILjava/lang/String;Ljava/util/List;ILjava/lang/String;IJ)V

    .line 311
    .line 312
    .line 313
    iput-object v8, v6, Lcom/google/android/gms/internal/ads/Hq;->a:LB1/V0;

    .line 314
    .line 315
    invoke-virtual {v6}, Lcom/google/android/gms/internal/ads/Hq;->a()Lcom/google/android/gms/internal/ads/Iq;

    .line 316
    .line 317
    .line 318
    move-result-object v2

    .line 319
    new-instance v3, Landroid/os/Bundle;

    .line 320
    .line 321
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 322
    .line 323
    .line 324
    iget-object v4, v0, Lcom/google/android/gms/internal/ads/Eq;->b:Lq3/b;

    .line 325
    .line 326
    new-instance v5, Landroid/os/Bundle;

    .line 327
    .line 328
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 329
    .line 330
    .line 331
    new-instance v6, Ljava/util/ArrayList;

    .line 332
    .line 333
    iget-object v4, v4, Lq3/b;->l:Ljava/lang/Object;

    .line 334
    .line 335
    check-cast v4, Lcom/google/android/gms/internal/ads/Bq;

    .line 336
    .line 337
    iget-object v7, v4, Lcom/google/android/gms/internal/ads/Bq;->a:Ljava/util/List;

    .line 338
    .line 339
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 340
    .line 341
    .line 342
    const-string v7, "nofill_urls"

    .line 343
    .line 344
    invoke-virtual {v5, v7, v6}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 345
    .line 346
    .line 347
    const-string v6, "refresh_interval"

    .line 348
    .line 349
    iget v7, v4, Lcom/google/android/gms/internal/ads/Bq;->c:I

    .line 350
    .line 351
    invoke-virtual {v5, v6, v7}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 352
    .line 353
    .line 354
    const-string v6, "gws_query_id"

    .line 355
    .line 356
    iget-object v4, v4, Lcom/google/android/gms/internal/ads/Bq;->b:Ljava/lang/String;

    .line 357
    .line 358
    invoke-virtual {v5, v6, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    const-string v4, "parent_common_config"

    .line 362
    .line 363
    invoke-virtual {v3, v4, v5}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 364
    .line 365
    .line 366
    iget-object v4, v0, Lcom/google/android/gms/internal/ads/Eq;->a:Lcom/google/android/gms/internal/ads/Yi;

    .line 367
    .line 368
    iget-object v4, v4, Lcom/google/android/gms/internal/ads/Yi;->l:Ljava/lang/Object;

    .line 369
    .line 370
    check-cast v4, Lcom/google/android/gms/internal/ads/Iq;

    .line 371
    .line 372
    new-instance v5, Landroid/os/Bundle;

    .line 373
    .line 374
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 375
    .line 376
    .line 377
    const-string v6, "initial_ad_unit_id"

    .line 378
    .line 379
    iget-object v4, v4, Lcom/google/android/gms/internal/ads/Iq;->f:Ljava/lang/String;

    .line 380
    .line 381
    invoke-virtual {v5, v6, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 382
    .line 383
    .line 384
    iget-object v4, v1, Lcom/google/android/gms/internal/ads/zq;->w:Ljava/lang/String;

    .line 385
    .line 386
    const-string v6, "allocation_id"

    .line 387
    .line 388
    invoke-virtual {v5, v6, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 389
    .line 390
    .line 391
    iget-object v4, v1, Lcom/google/android/gms/internal/ads/zq;->F:Ljava/lang/String;

    .line 392
    .line 393
    const-string v6, "ad_source_name"

    .line 394
    .line 395
    invoke-virtual {v5, v6, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    new-instance v4, Ljava/util/ArrayList;

    .line 399
    .line 400
    iget-object v6, v1, Lcom/google/android/gms/internal/ads/zq;->c:Ljava/util/List;

    .line 401
    .line 402
    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 403
    .line 404
    .line 405
    const-string v6, "click_urls"

    .line 406
    .line 407
    invoke-virtual {v5, v6, v4}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 408
    .line 409
    .line 410
    new-instance v4, Ljava/util/ArrayList;

    .line 411
    .line 412
    iget-object v6, v1, Lcom/google/android/gms/internal/ads/zq;->d:Ljava/util/List;

    .line 413
    .line 414
    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 415
    .line 416
    .line 417
    const-string v6, "imp_urls"

    .line 418
    .line 419
    invoke-virtual {v5, v6, v4}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 420
    .line 421
    .line 422
    new-instance v4, Ljava/util/ArrayList;

    .line 423
    .line 424
    iget-object v6, v1, Lcom/google/android/gms/internal/ads/zq;->p:Ljava/util/List;

    .line 425
    .line 426
    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 427
    .line 428
    .line 429
    const-string v6, "manual_tracking_urls"

    .line 430
    .line 431
    invoke-virtual {v5, v6, v4}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 432
    .line 433
    .line 434
    new-instance v4, Ljava/util/ArrayList;

    .line 435
    .line 436
    iget-object v6, v1, Lcom/google/android/gms/internal/ads/zq;->m:Ljava/util/List;

    .line 437
    .line 438
    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 439
    .line 440
    .line 441
    const-string v6, "fill_urls"

    .line 442
    .line 443
    invoke-virtual {v5, v6, v4}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 444
    .line 445
    .line 446
    new-instance v4, Ljava/util/ArrayList;

    .line 447
    .line 448
    iget-object v6, v1, Lcom/google/android/gms/internal/ads/zq;->g:Ljava/util/List;

    .line 449
    .line 450
    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 451
    .line 452
    .line 453
    const-string v6, "video_start_urls"

    .line 454
    .line 455
    invoke-virtual {v5, v6, v4}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 456
    .line 457
    .line 458
    new-instance v4, Ljava/util/ArrayList;

    .line 459
    .line 460
    iget-object v6, v1, Lcom/google/android/gms/internal/ads/zq;->h:Ljava/util/List;

    .line 461
    .line 462
    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 463
    .line 464
    .line 465
    const-string v6, "video_reward_urls"

    .line 466
    .line 467
    invoke-virtual {v5, v6, v4}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 468
    .line 469
    .line 470
    new-instance v4, Ljava/util/ArrayList;

    .line 471
    .line 472
    iget-object v6, v1, Lcom/google/android/gms/internal/ads/zq;->i:Ljava/util/List;

    .line 473
    .line 474
    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 475
    .line 476
    .line 477
    const-string v6, "video_complete_urls"

    .line 478
    .line 479
    invoke-virtual {v5, v6, v4}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 480
    .line 481
    .line 482
    iget-object v4, v1, Lcom/google/android/gms/internal/ads/zq;->j:Ljava/lang/String;

    .line 483
    .line 484
    const-string v6, "transaction_id"

    .line 485
    .line 486
    invoke-virtual {v5, v6, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 487
    .line 488
    .line 489
    iget-object v4, v1, Lcom/google/android/gms/internal/ads/zq;->k:Ljava/lang/String;

    .line 490
    .line 491
    const-string v6, "valid_from_timestamp"

    .line 492
    .line 493
    invoke-virtual {v5, v6, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 494
    .line 495
    .line 496
    iget-boolean v4, v1, Lcom/google/android/gms/internal/ads/zq;->P:Z

    .line 497
    .line 498
    const-string v6, "is_closable_area_disabled"

    .line 499
    .line 500
    invoke-virtual {v5, v6, v4}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 501
    .line 502
    .line 503
    iget-object v4, v1, Lcom/google/android/gms/internal/ads/zq;->o0:Ljava/lang/String;

    .line 504
    .line 505
    const-string v6, "recursive_server_response_data"

    .line 506
    .line 507
    invoke-virtual {v5, v6, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 508
    .line 509
    .line 510
    iget-object v4, v1, Lcom/google/android/gms/internal/ads/zq;->l:Lcom/google/android/gms/internal/ads/yc;

    .line 511
    .line 512
    if-eqz v4, :cond_8

    .line 513
    .line 514
    new-instance v6, Landroid/os/Bundle;

    .line 515
    .line 516
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 517
    .line 518
    .line 519
    iget v7, v4, Lcom/google/android/gms/internal/ads/yc;->l:I

    .line 520
    .line 521
    const-string v8, "rb_amount"

    .line 522
    .line 523
    invoke-virtual {v6, v8, v7}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 524
    .line 525
    .line 526
    iget-object v4, v4, Lcom/google/android/gms/internal/ads/yc;->k:Ljava/lang/String;

    .line 527
    .line 528
    const-string v7, "rb_type"

    .line 529
    .line 530
    invoke-virtual {v6, v7, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 531
    .line 532
    .line 533
    const/4 v4, 0x1

    .line 534
    new-array v4, v4, [Landroid/os/Bundle;

    .line 535
    .line 536
    const/4 v7, 0x0

    .line 537
    aput-object v6, v4, v7

    .line 538
    .line 539
    const-string v6, "rewards"

    .line 540
    .line 541
    invoke-virtual {v5, v6, v4}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 542
    .line 543
    .line 544
    :cond_8
    const-string v4, "parent_ad_config"

    .line 545
    .line 546
    invoke-virtual {v3, v4, v5}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 547
    .line 548
    .line 549
    move-object/from16 v4, p0

    .line 550
    .line 551
    invoke-virtual {v4, v2, v3, v1, v0}, Lcom/google/android/gms/internal/ads/On;->c(Lcom/google/android/gms/internal/ads/Iq;Landroid/os/Bundle;Lcom/google/android/gms/internal/ads/zq;Lcom/google/android/gms/internal/ads/Eq;)Lcom/google/android/gms/internal/ads/lr;

    .line 552
    .line 553
    .line 554
    move-result-object v0

    .line 555
    return-object v0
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

.method public final b(Lcom/google/android/gms/internal/ads/Eq;Lcom/google/android/gms/internal/ads/zq;)Z
    .locals 1

    .line 1
    const-string p1, "pubid"

    .line 2
    .line 3
    const-string v0, ""

    .line 4
    .line 5
    iget-object p2, p2, Lcom/google/android/gms/internal/ads/zq;->v:Lorg/json/JSONObject;

    .line 6
    .line 7
    invoke-virtual {p2, p1, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    return p1

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return p1
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
.end method

.method public abstract c(Lcom/google/android/gms/internal/ads/Iq;Landroid/os/Bundle;Lcom/google/android/gms/internal/ads/zq;Lcom/google/android/gms/internal/ads/Eq;)Lcom/google/android/gms/internal/ads/lr;
.end method
