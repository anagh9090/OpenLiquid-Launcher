.class public final Lcom/anagh/openliquid/internal/r2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public k:Landroid/content/Context;

.field public l:Z

.field public m:Z

.field public n:I

.field public final synthetic o:Lcom/anagh/openliquid/internal/LauncherModel;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/LauncherModel;Landroid/content/Context;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/anagh/openliquid/internal/r2;->k:Landroid/content/Context;

    .line 7
    .line 8
    iput p3, p0, Lcom/anagh/openliquid/internal/r2;->n:I

    .line 9
    .line 10
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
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
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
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
.end method

.method public static e()V
    .locals 2

    .line 1
    sget-object v0, Lcom/anagh/openliquid/internal/LauncherModel;->E:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/anagh/openliquid/internal/LauncherModel;->G:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lcom/anagh/openliquid/internal/LauncherModel;->H:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 12
    .line 13
    .line 14
    sget-object v1, Lcom/anagh/openliquid/internal/LauncherModel;->I:Lw3/Q;

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/util/LongSparseArray;->clear()V

    .line 17
    .line 18
    .line 19
    sget-object v1, Lcom/anagh/openliquid/internal/LauncherModel;->F:Lw3/Q;

    .line 20
    .line 21
    invoke-virtual {v1}, Landroid/util/LongSparseArray;->clear()V

    .line 22
    .line 23
    .line 24
    sget-object v1, Lcom/anagh/openliquid/internal/LauncherModel;->J:Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 27
    .line 28
    .line 29
    monitor-exit v0

    .line 30
    return-void

    .line 31
    :catchall_0
    move-exception v1

    .line 32
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    throw v1
.end method


# virtual methods
.method public final a(I)V
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 4
    .line 5
    .line 6
    iget-object v0, v1, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/anagh/openliquid/internal/LauncherModel;->u:Ljava/lang/ref/WeakReference;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    move-object v2, v0

    .line 15
    check-cast v2, Lcom/anagh/openliquid/internal/l2;

    .line 16
    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    sget-object v3, Lcom/anagh/openliquid/internal/LauncherModel;->E:Ljava/lang/Object;

    .line 21
    .line 22
    monitor-enter v3

    .line 23
    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    .line 24
    .line 25
    sget-object v4, Lcom/anagh/openliquid/internal/LauncherModel;->G:Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    invoke-direct {v0, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 35
    .line 36
    .line 37
    new-instance v4, Ljava/util/ArrayList;

    .line 38
    .line 39
    sget-object v5, Lcom/anagh/openliquid/internal/LauncherModel;->H:Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 49
    .line 50
    .line 51
    move-object v5, v3

    .line 52
    :try_start_1
    new-instance v3, Ljava/util/ArrayList;

    .line 53
    .line 54
    sget-object v6, Lcom/anagh/openliquid/internal/LauncherModel;->J:Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    invoke-direct {v3, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 64
    .line 65
    .line 66
    sget-object v6, Lcom/anagh/openliquid/internal/LauncherModel;->I:Lw3/Q;

    .line 67
    .line 68
    invoke-virtual {v6}, Lw3/Q;->d()Lw3/Q;

    .line 69
    .line 70
    .line 71
    move-result-object v6

    .line 72
    sget-object v7, Lcom/anagh/openliquid/internal/LauncherModel;->F:Lw3/Q;

    .line 73
    .line 74
    invoke-virtual {v7}, Lw3/Q;->d()Lw3/Q;

    .line 75
    .line 76
    .line 77
    move-result-object v7

    .line 78
    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 79
    const/16 v5, -0x3e9

    .line 80
    .line 81
    const/4 v8, 0x0

    .line 82
    move/from16 v9, p1

    .line 83
    .line 84
    if-eq v9, v5, :cond_1

    .line 85
    .line 86
    const/4 v10, 0x1

    .line 87
    goto :goto_0

    .line 88
    :cond_1
    const/4 v10, 0x0

    .line 89
    :goto_0
    if-eqz v10, :cond_2

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_2
    invoke-interface {v2}, Lcom/anagh/openliquid/internal/l2;->getCurrentWorkspaceScreen()I

    .line 93
    .line 94
    .line 95
    move-result v9

    .line 96
    :goto_1
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 97
    .line 98
    .line 99
    move-result v11

    .line 100
    if-lt v9, v11, :cond_3

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_3
    move v5, v9

    .line 104
    :goto_2
    if-gez v5, :cond_4

    .line 105
    .line 106
    const-wide/16 v11, -0x1

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_4
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v9

    .line 113
    check-cast v9, Ljava/lang/Long;

    .line 114
    .line 115
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 116
    .line 117
    .line 118
    move-result-wide v11

    .line 119
    :goto_3
    iget-object v9, v1, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 120
    .line 121
    invoke-virtual {v9}, Lcom/anagh/openliquid/internal/LauncherModel;->E()V

    .line 122
    .line 123
    .line 124
    new-instance v9, Ljava/util/ArrayList;

    .line 125
    .line 126
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 127
    .line 128
    .line 129
    new-instance v13, Ljava/util/ArrayList;

    .line 130
    .line 131
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 132
    .line 133
    .line 134
    move v8, v5

    .line 135
    const/4 v14, 0x0

    .line 136
    new-instance v5, Ljava/util/ArrayList;

    .line 137
    .line 138
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 139
    .line 140
    .line 141
    new-instance v15, Ljava/util/ArrayList;

    .line 142
    .line 143
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 144
    .line 145
    .line 146
    new-instance v14, Lw3/Q;

    .line 147
    .line 148
    invoke-direct {v14}, Landroid/util/LongSparseArray;-><init>()V

    .line 149
    .line 150
    .line 151
    move/from16 v16, v10

    .line 152
    .line 153
    new-instance v10, Lw3/Q;

    .line 154
    .line 155
    invoke-direct {v10}, Landroid/util/LongSparseArray;-><init>()V

    .line 156
    .line 157
    .line 158
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    invoke-static {v9}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    invoke-static {v13}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 171
    .line 172
    .line 173
    move-result-object v17

    .line 174
    :cond_5
    :goto_4
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    .line 175
    .line 176
    .line 177
    move-result v18

    .line 178
    if-eqz v18, :cond_6

    .line 179
    .line 180
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v18

    .line 184
    check-cast v18, Lcom/anagh/openliquid/internal/i1;

    .line 185
    .line 186
    if-nez v18, :cond_5

    .line 187
    .line 188
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->remove()V

    .line 189
    .line 190
    .line 191
    goto :goto_4

    .line 192
    :cond_6
    new-instance v1, Ljava/util/HashSet;

    .line 193
    .line 194
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 195
    .line 196
    .line 197
    move-object/from16 v17, v2

    .line 198
    .line 199
    new-instance v2, LB/j;

    .line 200
    .line 201
    move-object/from16 v18, v3

    .line 202
    .line 203
    const/4 v3, 0x7

    .line 204
    invoke-direct {v2, v3}, LB/j;-><init>(I)V

    .line 205
    .line 206
    .line 207
    invoke-static {v0, v2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 211
    .line 212
    .line 213
    move-result v2

    .line 214
    const/4 v3, 0x0

    .line 215
    :goto_5
    const-wide/16 v19, -0x64

    .line 216
    .line 217
    if-ge v3, v2, :cond_b

    .line 218
    .line 219
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v21

    .line 223
    add-int/lit8 v3, v3, 0x1

    .line 224
    .line 225
    move-object/from16 v22, v0

    .line 226
    .line 227
    move-object/from16 v0, v21

    .line 228
    .line 229
    check-cast v0, Lcom/anagh/openliquid/internal/i1;

    .line 230
    .line 231
    move/from16 v21, v2

    .line 232
    .line 233
    move/from16 v23, v3

    .line 234
    .line 235
    iget-wide v2, v0, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 236
    .line 237
    cmp-long v24, v2, v19

    .line 238
    .line 239
    if-nez v24, :cond_8

    .line 240
    .line 241
    iget-wide v2, v0, Lcom/anagh/openliquid/internal/i1;->n:J

    .line 242
    .line 243
    cmp-long v19, v2, v11

    .line 244
    .line 245
    if-nez v19, :cond_7

    .line 246
    .line 247
    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    iget-wide v2, v0, Lcom/anagh/openliquid/internal/i1;->k:J

    .line 251
    .line 252
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    invoke-virtual {v1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    goto :goto_6

    .line 260
    :cond_7
    invoke-virtual {v13, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    goto :goto_6

    .line 264
    :cond_8
    const-wide/16 v19, -0x65

    .line 265
    .line 266
    cmp-long v24, v2, v19

    .line 267
    .line 268
    if-nez v24, :cond_9

    .line 269
    .line 270
    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    iget-wide v2, v0, Lcom/anagh/openliquid/internal/i1;->k:J

    .line 274
    .line 275
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    invoke-virtual {v1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    goto :goto_6

    .line 283
    :cond_9
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 284
    .line 285
    .line 286
    move-result-object v2

    .line 287
    invoke-virtual {v1, v2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 288
    .line 289
    .line 290
    move-result v2

    .line 291
    if-eqz v2, :cond_a

    .line 292
    .line 293
    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    iget-wide v2, v0, Lcom/anagh/openliquid/internal/i1;->k:J

    .line 297
    .line 298
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    invoke-virtual {v1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    goto :goto_6

    .line 306
    :cond_a
    invoke-virtual {v13, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    :goto_6
    move/from16 v2, v21

    .line 310
    .line 311
    move-object/from16 v0, v22

    .line 312
    .line 313
    move/from16 v3, v23

    .line 314
    .line 315
    goto :goto_5

    .line 316
    :cond_b
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 317
    .line 318
    .line 319
    move-result v0

    .line 320
    const/4 v1, 0x0

    .line 321
    :goto_7
    if-ge v1, v0, :cond_e

    .line 322
    .line 323
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    move-result-object v2

    .line 327
    add-int/lit8 v1, v1, 0x1

    .line 328
    .line 329
    check-cast v2, Lcom/anagh/openliquid/internal/b2;

    .line 330
    .line 331
    if-nez v2, :cond_c

    .line 332
    .line 333
    goto :goto_7

    .line 334
    :cond_c
    move v3, v0

    .line 335
    move/from16 v21, v1

    .line 336
    .line 337
    iget-wide v0, v2, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 338
    .line 339
    cmp-long v22, v0, v19

    .line 340
    .line 341
    if-nez v22, :cond_d

    .line 342
    .line 343
    iget-wide v0, v2, Lcom/anagh/openliquid/internal/i1;->n:J

    .line 344
    .line 345
    cmp-long v22, v0, v11

    .line 346
    .line 347
    if-nez v22, :cond_d

    .line 348
    .line 349
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    goto :goto_8

    .line 353
    :cond_d
    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 354
    .line 355
    .line 356
    :goto_8
    move v0, v3

    .line 357
    move/from16 v1, v21

    .line 358
    .line 359
    goto :goto_7

    .line 360
    :cond_e
    invoke-static {v7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    invoke-static {v14}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    invoke-static {v10}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    invoke-virtual {v6}, Landroid/util/LongSparseArray;->size()I

    .line 373
    .line 374
    .line 375
    move-result v0

    .line 376
    const/4 v1, 0x0

    .line 377
    :goto_9
    if-ge v1, v0, :cond_12

    .line 378
    .line 379
    invoke-virtual {v6, v1}, Landroid/util/LongSparseArray;->keyAt(I)J

    .line 380
    .line 381
    .line 382
    move-result-wide v2

    .line 383
    invoke-virtual {v6, v1}, Landroid/util/LongSparseArray;->valueAt(I)Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object v4

    .line 387
    check-cast v4, Lcom/anagh/openliquid/internal/P0;

    .line 388
    .line 389
    invoke-virtual {v7, v2, v3}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    move-result-object v21

    .line 393
    move/from16 p1, v0

    .line 394
    .line 395
    move-object/from16 v0, v21

    .line 396
    .line 397
    check-cast v0, Lcom/anagh/openliquid/internal/i1;

    .line 398
    .line 399
    if-eqz v0, :cond_f

    .line 400
    .line 401
    if-nez v4, :cond_10

    .line 402
    .line 403
    :cond_f
    move-object/from16 v22, v5

    .line 404
    .line 405
    move-object/from16 v21, v6

    .line 406
    .line 407
    goto :goto_a

    .line 408
    :cond_10
    move-object/from16 v22, v5

    .line 409
    .line 410
    move-object/from16 v21, v6

    .line 411
    .line 412
    iget-wide v5, v0, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 413
    .line 414
    cmp-long v23, v5, v19

    .line 415
    .line 416
    if-nez v23, :cond_11

    .line 417
    .line 418
    iget-wide v5, v0, Lcom/anagh/openliquid/internal/i1;->n:J

    .line 419
    .line 420
    cmp-long v0, v5, v11

    .line 421
    .line 422
    if-nez v0, :cond_11

    .line 423
    .line 424
    invoke-virtual {v14, v2, v3, v4}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 425
    .line 426
    .line 427
    goto :goto_a

    .line 428
    :cond_11
    invoke-virtual {v10, v2, v3, v4}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 429
    .line 430
    .line 431
    :goto_a
    add-int/lit8 v1, v1, 0x1

    .line 432
    .line 433
    move/from16 v0, p1

    .line 434
    .line 435
    move-object/from16 v6, v21

    .line 436
    .line 437
    move-object/from16 v5, v22

    .line 438
    .line 439
    goto :goto_9

    .line 440
    :cond_12
    move-object/from16 v22, v5

    .line 441
    .line 442
    invoke-static {v9}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->b()Lcom/anagh/openliquid/internal/T1;

    .line 446
    .line 447
    .line 448
    move-result-object v0

    .line 449
    iget-object v0, v0, Lcom/anagh/openliquid/internal/T1;->e:Lcom/anagh/openliquid/internal/g1;

    .line 450
    .line 451
    new-instance v1, Lcom/anagh/openliquid/internal/p2;

    .line 452
    .line 453
    invoke-direct {v1, v0}, Lcom/anagh/openliquid/internal/p2;-><init>(Lcom/anagh/openliquid/internal/g1;)V

    .line 454
    .line 455
    .line 456
    invoke-static {v9, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 457
    .line 458
    .line 459
    new-instance v0, Lcom/anagh/openliquid/internal/q2;

    .line 460
    .line 461
    move-object/from16 v1, p0

    .line 462
    .line 463
    move-object v4, v9

    .line 464
    move-object v6, v14

    .line 465
    move/from16 v7, v16

    .line 466
    .line 467
    move-object/from16 v2, v17

    .line 468
    .line 469
    move-object/from16 v3, v18

    .line 470
    .line 471
    move-object/from16 v5, v22

    .line 472
    .line 473
    invoke-direct/range {v0 .. v8}, Lcom/anagh/openliquid/internal/q2;-><init>(Lcom/anagh/openliquid/internal/r2;Lcom/anagh/openliquid/internal/l2;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Lw3/Q;ZI)V

    .line 474
    .line 475
    .line 476
    iget-object v3, v1, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 477
    .line 478
    invoke-virtual {v3, v0}, Lcom/anagh/openliquid/internal/LauncherModel;->z(Ljava/lang/Runnable;)V

    .line 479
    .line 480
    .line 481
    sget-object v7, Lcom/anagh/openliquid/internal/LauncherModel;->C:Ljava/util/ArrayList;

    .line 482
    .line 483
    monitor-enter v7

    .line 484
    :try_start_2
    invoke-virtual {v7}, Ljava/util/ArrayList;->clear()V

    .line 485
    .line 486
    .line 487
    monitor-exit v7
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 488
    invoke-static {v13}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 489
    .line 490
    .line 491
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->b()Lcom/anagh/openliquid/internal/T1;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    iget-object v0, v0, Lcom/anagh/openliquid/internal/T1;->e:Lcom/anagh/openliquid/internal/g1;

    .line 496
    .line 497
    new-instance v3, Lcom/anagh/openliquid/internal/p2;

    .line 498
    .line 499
    invoke-direct {v3, v0}, Lcom/anagh/openliquid/internal/p2;-><init>(Lcom/anagh/openliquid/internal/g1;)V

    .line 500
    .line 501
    .line 502
    invoke-static {v13, v3}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 503
    .line 504
    .line 505
    if-eqz v16, :cond_13

    .line 506
    .line 507
    move-object v6, v7

    .line 508
    :goto_b
    move-object v5, v10

    .line 509
    move-object v3, v13

    .line 510
    move-object v4, v15

    .line 511
    goto :goto_c

    .line 512
    :cond_13
    const/4 v0, 0x0

    .line 513
    move-object v6, v0

    .line 514
    goto :goto_b

    .line 515
    :goto_c
    invoke-virtual/range {v1 .. v6}, Lcom/anagh/openliquid/internal/r2;->b(Lcom/anagh/openliquid/internal/l2;Ljava/util/ArrayList;Ljava/util/ArrayList;Lw3/Q;Ljava/util/ArrayList;)V

    .line 516
    .line 517
    .line 518
    new-instance v0, Lcom/anagh/openliquid/internal/y1;

    .line 519
    .line 520
    const/16 v3, 0x12

    .line 521
    .line 522
    invoke-direct {v0, v3, v1, v2}, Lcom/anagh/openliquid/internal/y1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 523
    .line 524
    .line 525
    if-eqz v16, :cond_14

    .line 526
    .line 527
    monitor-enter v7

    .line 528
    :try_start_3
    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 529
    .line 530
    .line 531
    monitor-exit v7

    .line 532
    return-void

    .line 533
    :catchall_0
    move-exception v0

    .line 534
    monitor-exit v7
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 535
    throw v0

    .line 536
    :cond_14
    iget-object v2, v1, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 537
    .line 538
    invoke-virtual {v2, v0}, Lcom/anagh/openliquid/internal/LauncherModel;->z(Ljava/lang/Runnable;)V

    .line 539
    .line 540
    .line 541
    return-void

    .line 542
    :catchall_1
    move-exception v0

    .line 543
    :try_start_4
    monitor-exit v7
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 544
    throw v0

    .line 545
    :catchall_2
    move-exception v0

    .line 546
    goto :goto_d

    .line 547
    :catchall_3
    move-exception v0

    .line 548
    move-object v5, v3

    .line 549
    :goto_d
    :try_start_5
    monitor-exit v5
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 550
    throw v0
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
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
.end method

.method public final b(Lcom/anagh/openliquid/internal/l2;Ljava/util/ArrayList;Ljava/util/ArrayList;Lw3/Q;Ljava/util/ArrayList;)V
    .locals 12

    .line 1
    move-object/from16 v1, p5

    .line 2
    .line 3
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-static/range {p4 .. p4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v2, 0x0

    .line 24
    :goto_0
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    const/4 v8, 0x0

    .line 29
    :goto_1
    if-ge v8, v3, :cond_3

    .line 30
    .line 31
    add-int/lit8 v11, v8, 0x6

    .line 32
    .line 33
    if-gt v11, v3, :cond_1

    .line 34
    .line 35
    const/4 v4, 0x6

    .line 36
    const/4 v9, 0x6

    .line 37
    goto :goto_2

    .line 38
    :cond_1
    sub-int v4, v3, v8

    .line 39
    .line 40
    move v9, v4

    .line 41
    :goto_2
    new-instance v4, Lcom/google/android/gms/internal/ads/ke;

    .line 42
    .line 43
    const/4 v10, 0x1

    .line 44
    move-object v5, p0

    .line 45
    move-object v6, p1

    .line 46
    move-object v7, p2

    .line 47
    invoke-direct/range {v4 .. v10}, Lcom/google/android/gms/internal/ads/ke;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;III)V

    .line 48
    .line 49
    .line 50
    if-eqz v2, :cond_2

    .line 51
    .line 52
    monitor-enter p5

    .line 53
    :try_start_0
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    monitor-exit p5

    .line 57
    goto :goto_3

    .line 58
    :catchall_0
    move-exception v0

    .line 59
    move-object p1, v0

    .line 60
    monitor-exit p5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    throw p1

    .line 62
    :cond_2
    iget-object v7, p0, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 63
    .line 64
    invoke-virtual {v7, v4}, Lcom/anagh/openliquid/internal/LauncherModel;->z(Ljava/lang/Runnable;)V

    .line 65
    .line 66
    .line 67
    :goto_3
    move v8, v11

    .line 68
    goto :goto_1

    .line 69
    :cond_3
    invoke-virtual/range {p4 .. p4}, Landroid/util/LongSparseArray;->size()I

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    if-gtz p2, :cond_4

    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_4
    new-instance p2, LB3/g;

    .line 77
    .line 78
    const/16 v3, 0x12

    .line 79
    .line 80
    move-object/from16 v4, p4

    .line 81
    .line 82
    invoke-direct {p2, p0, p1, v4, v3}, LB3/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 83
    .line 84
    .line 85
    if-eqz v2, :cond_5

    .line 86
    .line 87
    monitor-enter p5

    .line 88
    :try_start_1
    invoke-virtual {v1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    monitor-exit p5

    .line 92
    goto :goto_4

    .line 93
    :catchall_1
    move-exception v0

    .line 94
    move-object p1, v0

    .line 95
    monitor-exit p5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 96
    throw p1

    .line 97
    :cond_5
    iget-object v3, p0, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 98
    .line 99
    invoke-virtual {v3, p2}, Lcom/anagh/openliquid/internal/LauncherModel;->z(Ljava/lang/Runnable;)V

    .line 100
    .line 101
    .line 102
    :goto_4
    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    .line 103
    .line 104
    .line 105
    move-result p2

    .line 106
    :goto_5
    if-ge v0, p2, :cond_7

    .line 107
    .line 108
    invoke-virtual {p3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    check-cast v3, Lcom/anagh/openliquid/internal/b2;

    .line 113
    .line 114
    new-instance v4, LB3/g;

    .line 115
    .line 116
    const/16 v7, 0x13

    .line 117
    .line 118
    invoke-direct {v4, p0, p1, v3, v7}, LB3/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 119
    .line 120
    .line 121
    if-eqz v2, :cond_6

    .line 122
    .line 123
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    goto :goto_6

    .line 127
    :cond_6
    iget-object v3, p0, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 128
    .line 129
    invoke-virtual {v3, v4}, Lcom/anagh/openliquid/internal/LauncherModel;->z(Ljava/lang/Runnable;)V

    .line 130
    .line 131
    .line 132
    :goto_6
    add-int/lit8 v0, v0, 0x1

    .line 133
    .line 134
    goto :goto_5

    .line 135
    :cond_7
    return-void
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
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
.end method

.method public final c(Lw3/Q;Lcom/anagh/openliquid/internal/i1;Ljava/util/ArrayList;)Z
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    invoke-static/range {p3 .. p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->b()Lcom/anagh/openliquid/internal/T1;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    iget-object v2, v2, Lcom/anagh/openliquid/internal/T1;->e:Lcom/anagh/openliquid/internal/g1;

    .line 19
    .line 20
    iget v3, v2, Lcom/anagh/openliquid/internal/g1;->d:I

    .line 21
    .line 22
    iget v4, v2, Lcom/anagh/openliquid/internal/g1;->c:I

    .line 23
    .line 24
    iget-wide v5, v1, Lcom/anagh/openliquid/internal/i1;->n:J

    .line 25
    .line 26
    iget-wide v7, v1, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 27
    .line 28
    const/4 v9, 0x1

    .line 29
    const-class v10, Lcom/anagh/openliquid/internal/i1;

    .line 30
    .line 31
    const/4 v11, 0x2

    .line 32
    const-wide/16 v12, -0x65

    .line 33
    .line 34
    const/4 v14, 0x0

    .line 35
    cmp-long v15, v7, v12

    .line 36
    .line 37
    if-nez v15, :cond_5

    .line 38
    .line 39
    move-object/from16 v15, p0

    .line 40
    .line 41
    iget-object v3, v15, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 42
    .line 43
    iget-object v3, v3, Lcom/anagh/openliquid/internal/LauncherModel;->u:Ljava/lang/ref/WeakReference;

    .line 44
    .line 45
    if-eqz v3, :cond_4

    .line 46
    .line 47
    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    check-cast v3, Lcom/anagh/openliquid/internal/l2;

    .line 52
    .line 53
    iget-wide v4, v1, Lcom/anagh/openliquid/internal/i1;->n:J

    .line 54
    .line 55
    long-to-int v5, v4

    .line 56
    invoke-interface {v3, v5}, Lcom/anagh/openliquid/internal/l2;->isAllAppsButtonRank(I)Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_0

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    invoke-virtual {v0, v12, v13}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    check-cast v3, [[Lcom/anagh/openliquid/internal/i1;

    .line 68
    .line 69
    iget-wide v4, v1, Lcom/anagh/openliquid/internal/i1;->n:J

    .line 70
    .line 71
    iget v2, v2, Lcom/anagh/openliquid/internal/g1;->k:I

    .line 72
    .line 73
    int-to-long v6, v2

    .line 74
    cmp-long v8, v4, v6

    .line 75
    .line 76
    if-ltz v8, :cond_1

    .line 77
    .line 78
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/i1;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    return v14

    .line 82
    :cond_1
    if-eqz v3, :cond_3

    .line 83
    .line 84
    long-to-int v2, v4

    .line 85
    aget-object v2, v3, v2

    .line 86
    .line 87
    aget-object v3, v2, v14

    .line 88
    .line 89
    if-eqz v3, :cond_2

    .line 90
    .line 91
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/i1;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, v12, v13}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    check-cast v0, [[Lcom/anagh/openliquid/internal/i1;

    .line 99
    .line 100
    iget-wide v1, v1, Lcom/anagh/openliquid/internal/i1;->n:J

    .line 101
    .line 102
    long-to-int v2, v1

    .line 103
    aget-object v0, v0, v2

    .line 104
    .line 105
    aget-object v0, v0, v14

    .line 106
    .line 107
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    return v14

    .line 111
    :cond_2
    aput-object v1, v2, v14

    .line 112
    .line 113
    return v9

    .line 114
    :cond_3
    new-array v3, v11, [I

    .line 115
    .line 116
    aput v9, v3, v9

    .line 117
    .line 118
    aput v2, v3, v14

    .line 119
    .line 120
    invoke-static {v10, v3}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    check-cast v2, [[Lcom/anagh/openliquid/internal/i1;

    .line 125
    .line 126
    iget-wide v3, v1, Lcom/anagh/openliquid/internal/i1;->n:J

    .line 127
    .line 128
    long-to-int v4, v3

    .line 129
    aget-object v3, v2, v4

    .line 130
    .line 131
    aput-object v1, v3, v14

    .line 132
    .line 133
    invoke-virtual {v0, v12, v13, v2}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    return v9

    .line 137
    :cond_4
    :goto_0
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/i1;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    return v14

    .line 141
    :cond_5
    move-object/from16 v15, p0

    .line 142
    .line 143
    const-wide/16 v12, -0x64

    .line 144
    .line 145
    cmp-long v2, v7, v12

    .line 146
    .line 147
    if-nez v2, :cond_f

    .line 148
    .line 149
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    move-object/from16 v5, p3

    .line 154
    .line 155
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v2

    .line 159
    if-nez v2, :cond_6

    .line 160
    .line 161
    return v14

    .line 162
    :cond_6
    iget-wide v5, v1, Lcom/anagh/openliquid/internal/i1;->n:J

    .line 163
    .line 164
    invoke-virtual {v0, v5, v6}, Lw3/Q;->e(J)Z

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    if-nez v2, :cond_7

    .line 169
    .line 170
    add-int/lit8 v2, v3, 0x1

    .line 171
    .line 172
    add-int/lit8 v5, v4, 0x1

    .line 173
    .line 174
    new-array v6, v11, [I

    .line 175
    .line 176
    aput v5, v6, v9

    .line 177
    .line 178
    aput v2, v6, v14

    .line 179
    .line 180
    invoke-static {v10, v6}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    check-cast v2, [[Lcom/anagh/openliquid/internal/i1;

    .line 185
    .line 186
    iget-wide v5, v1, Lcom/anagh/openliquid/internal/i1;->n:J

    .line 187
    .line 188
    invoke-virtual {v0, v5, v6, v2}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    :cond_7
    iget-wide v5, v1, Lcom/anagh/openliquid/internal/i1;->n:J

    .line 192
    .line 193
    invoke-virtual {v0, v5, v6}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    check-cast v0, [[Lcom/anagh/openliquid/internal/i1;

    .line 198
    .line 199
    iget-wide v5, v1, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 200
    .line 201
    cmp-long v2, v5, v12

    .line 202
    .line 203
    if-nez v2, :cond_8

    .line 204
    .line 205
    iget v2, v1, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 206
    .line 207
    if-ltz v2, :cond_e

    .line 208
    .line 209
    :cond_8
    iget v2, v1, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 210
    .line 211
    if-ltz v2, :cond_e

    .line 212
    .line 213
    iget v5, v1, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 214
    .line 215
    iget v6, v1, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 216
    .line 217
    add-int/2addr v6, v5

    .line 218
    if-gt v6, v3, :cond_e

    .line 219
    .line 220
    iget v3, v1, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 221
    .line 222
    add-int/2addr v2, v3

    .line 223
    if-le v2, v4, :cond_9

    .line 224
    .line 225
    goto :goto_5

    .line 226
    :cond_9
    :goto_1
    iget v2, v1, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 227
    .line 228
    iget v3, v1, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 229
    .line 230
    add-int/2addr v3, v2

    .line 231
    if-ge v5, v3, :cond_c

    .line 232
    .line 233
    iget v2, v1, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 234
    .line 235
    :goto_2
    iget v3, v1, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 236
    .line 237
    iget v4, v1, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 238
    .line 239
    add-int/2addr v3, v4

    .line 240
    if-ge v2, v3, :cond_b

    .line 241
    .line 242
    aget-object v3, v0, v5

    .line 243
    .line 244
    aget-object v3, v3, v2

    .line 245
    .line 246
    if-eqz v3, :cond_a

    .line 247
    .line 248
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/i1;->toString()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    aget-object v0, v0, v5

    .line 252
    .line 253
    aget-object v0, v0, v2

    .line 254
    .line 255
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    return v14

    .line 259
    :cond_a
    add-int/lit8 v2, v2, 0x1

    .line 260
    .line 261
    goto :goto_2

    .line 262
    :cond_b
    add-int/lit8 v5, v5, 0x1

    .line 263
    .line 264
    goto :goto_1

    .line 265
    :cond_c
    :goto_3
    iget v3, v1, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 266
    .line 267
    iget v4, v1, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 268
    .line 269
    add-int/2addr v3, v4

    .line 270
    if-ge v2, v3, :cond_f

    .line 271
    .line 272
    iget v3, v1, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 273
    .line 274
    :goto_4
    iget v4, v1, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 275
    .line 276
    iget v5, v1, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 277
    .line 278
    add-int/2addr v4, v5

    .line 279
    if-ge v3, v4, :cond_d

    .line 280
    .line 281
    aget-object v4, v0, v2

    .line 282
    .line 283
    aput-object v1, v4, v3

    .line 284
    .line 285
    add-int/lit8 v3, v3, 0x1

    .line 286
    .line 287
    goto :goto_4

    .line 288
    :cond_d
    add-int/lit8 v2, v2, 0x1

    .line 289
    .line 290
    goto :goto_3

    .line 291
    :cond_e
    :goto_5
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/i1;->toString()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    return v14

    .line 295
    :cond_f
    return v9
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
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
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
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
.end method

.method public final d()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/anagh/openliquid/internal/LauncherModel;->m:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 7
    .line 8
    iget-object v2, v1, Lcom/anagh/openliquid/internal/LauncherModel;->o:Lcom/anagh/openliquid/internal/r2;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    if-ne v2, p0, :cond_0

    .line 12
    .line 13
    iput-object v3, v1, Lcom/anagh/openliquid/internal/LauncherModel;->o:Lcom/anagh/openliquid/internal/r2;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    const/4 v2, 0x0

    .line 19
    iput-boolean v2, v1, Lcom/anagh/openliquid/internal/LauncherModel;->p:Z

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    iput-boolean v2, v1, Lcom/anagh/openliquid/internal/LauncherModel;->q:Z

    .line 23
    .line 24
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    iput-object v3, p0, Lcom/anagh/openliquid/internal/r2;->k:Landroid/content/Context;

    .line 26
    .line 27
    return-void

    .line 28
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    throw v1
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final f()V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 11
    .line 12
    .line 13
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 14
    .line 15
    .line 16
    iget-object v0, v1, Lcom/anagh/openliquid/internal/r2;->k:Landroid/content/Context;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v2, v1, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 23
    .line 24
    iget-object v2, v2, Lcom/anagh/openliquid/internal/LauncherModel;->u:Ljava/lang/ref/WeakReference;

    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/anagh/openliquid/internal/l2;

    .line 31
    .line 32
    if-nez v2, :cond_0

    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    iget-object v3, v1, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 36
    .line 37
    iget-object v3, v3, Lcom/anagh/openliquid/internal/LauncherModel;->z:Lcom/anagh/openliquid/internal/compat/r;

    .line 38
    .line 39
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/compat/r;->i()Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-static {}, Lcom/anagh/openliquid/internal/compat/q;->b()Lcom/anagh/openliquid/internal/compat/q;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    sget-object v5, Lcom/anagh/openliquid/internal/LauncherModel;->K:Ljava/util/Set;

    .line 48
    .line 49
    const/4 v6, 0x0

    .line 50
    if-eqz v5, :cond_1

    .line 51
    .line 52
    invoke-interface {v5}, Ljava/util/Set;->isEmpty()Z

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    if-nez v5, :cond_1

    .line 57
    .line 58
    new-instance v5, Ljava/util/HashSet;

    .line 59
    .line 60
    invoke-direct {v5}, Ljava/util/HashSet;-><init>()V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    move-object v5, v6

    .line 65
    :goto_0
    iget-object v7, v1, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 66
    .line 67
    iget-object v7, v7, Lcom/anagh/openliquid/internal/LauncherModel;->v:LB1/n;

    .line 68
    .line 69
    iget-object v8, v7, LB1/n;->l:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v8, Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-virtual {v8}, Ljava/util/ArrayList;->clear()V

    .line 74
    .line 75
    .line 76
    iget-object v8, v7, LB1/n;->m:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v8, Ljava/util/ArrayList;

    .line 79
    .line 80
    invoke-virtual {v8}, Ljava/util/ArrayList;->clear()V

    .line 81
    .line 82
    .line 83
    iget-object v8, v7, LB1/n;->n:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v8, Ljava/util/ArrayList;

    .line 86
    .line 87
    invoke-virtual {v8}, Ljava/util/ArrayList;->clear()V

    .line 88
    .line 89
    .line 90
    iget-object v7, v7, LB1/n;->o:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v7, Ljava/util/ArrayList;

    .line 93
    .line 94
    invoke-virtual {v7}, Ljava/util/ArrayList;->clear()V

    .line 95
    .line 96
    .line 97
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 98
    .line 99
    .line 100
    move-result-object v7

    .line 101
    :cond_2
    :goto_1
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 102
    .line 103
    .line 104
    move-result v8

    .line 105
    if-eqz v8, :cond_a

    .line 106
    .line 107
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v8

    .line 111
    move-object v12, v8

    .line 112
    check-cast v12, Lcom/anagh/openliquid/internal/compat/q;

    .line 113
    .line 114
    invoke-virtual {v12, v4}, Lcom/anagh/openliquid/internal/compat/q;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v8

    .line 118
    iget-object v9, v1, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 119
    .line 120
    iget-object v9, v9, Lcom/anagh/openliquid/internal/LauncherModel;->y:Lcom/anagh/openliquid/internal/compat/j;

    .line 121
    .line 122
    invoke-virtual {v9, v6, v12}, Lcom/anagh/openliquid/internal/compat/j;->b(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;)Ljava/util/List;

    .line 123
    .line 124
    .line 125
    move-result-object v15

    .line 126
    if-eqz v15, :cond_2

    .line 127
    .line 128
    invoke-interface {v15}, Ljava/util/List;->isEmpty()Z

    .line 129
    .line 130
    .line 131
    move-result v9

    .line 132
    if-eqz v9, :cond_3

    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_3
    iget-object v9, v1, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 136
    .line 137
    iget-object v9, v9, Lcom/anagh/openliquid/internal/LauncherModel;->z:Lcom/anagh/openliquid/internal/compat/r;

    .line 138
    .line 139
    invoke-virtual {v9, v12}, Lcom/anagh/openliquid/internal/compat/r;->j(Lcom/anagh/openliquid/internal/compat/q;)Z

    .line 140
    .line 141
    .line 142
    move-result v14

    .line 143
    const/4 v9, 0x0

    .line 144
    const/4 v10, 0x0

    .line 145
    :goto_2
    invoke-interface {v15}, Ljava/util/List;->size()I

    .line 146
    .line 147
    .line 148
    move-result v11

    .line 149
    if-ge v10, v11, :cond_8

    .line 150
    .line 151
    invoke-interface {v15, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v11

    .line 155
    check-cast v11, Lcom/anagh/openliquid/internal/compat/f;

    .line 156
    .line 157
    :try_start_0
    invoke-virtual {v11}, Lcom/anagh/openliquid/internal/compat/f;->a()Landroid/content/pm/ApplicationInfo;

    .line 158
    .line 159
    .line 160
    move-result-object v13

    .line 161
    if-eqz v13, :cond_5

    .line 162
    .line 163
    iget-object v6, v13, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    .line 164
    .line 165
    if-nez v6, :cond_4

    .line 166
    .line 167
    goto :goto_3

    .line 168
    :cond_4
    iget v6, v13, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 169
    .line 170
    const/high16 v16, 0x800000

    .line 171
    .line 172
    and-int v6, v6, v16

    .line 173
    .line 174
    if-nez v6, :cond_6

    .line 175
    .line 176
    invoke-virtual {v11}, Lcom/anagh/openliquid/internal/compat/f;->b()Landroid/content/ComponentName;

    .line 177
    .line 178
    .line 179
    move-result-object v6

    .line 180
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    :catch_0
    :catchall_0
    :cond_5
    :goto_3
    move/from16 v17, v10

    .line 184
    .line 185
    const/16 v16, 0x0

    .line 186
    .line 187
    goto :goto_4

    .line 188
    :cond_6
    if-eqz v8, :cond_7

    .line 189
    .line 190
    iget-object v6, v13, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    .line 191
    .line 192
    invoke-virtual {v0, v6, v9}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 193
    .line 194
    .line 195
    if-eqz v5, :cond_7

    .line 196
    .line 197
    iget-object v6, v13, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    .line 198
    .line 199
    invoke-virtual {v5, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    :cond_7
    iget-object v6, v1, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 203
    .line 204
    iget-object v13, v6, Lcom/anagh/openliquid/internal/LauncherModel;->v:LB1/n;
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 205
    .line 206
    const/16 v16, 0x0

    .line 207
    .line 208
    :try_start_1
    new-instance v9, Lcom/anagh/openliquid/internal/c;
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 209
    .line 210
    move/from16 v17, v10

    .line 211
    .line 212
    :try_start_2
    iget-object v10, v1, Lcom/anagh/openliquid/internal/r2;->k:Landroid/content/Context;

    .line 213
    .line 214
    iget-object v6, v6, Lcom/anagh/openliquid/internal/LauncherModel;->x:Lcom/anagh/openliquid/internal/X0;

    .line 215
    .line 216
    move-object/from16 v18, v13

    .line 217
    .line 218
    move-object v13, v6

    .line 219
    move-object/from16 v6, v18

    .line 220
    .line 221
    invoke-direct/range {v9 .. v14}, Lcom/anagh/openliquid/internal/c;-><init>(Landroid/content/Context;Lcom/anagh/openliquid/internal/compat/f;Lcom/anagh/openliquid/internal/compat/q;Lcom/anagh/openliquid/internal/X0;Z)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v6, v9}, LB1/n;->a(Lcom/anagh/openliquid/internal/c;)V
    :try_end_2
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 225
    .line 226
    .line 227
    goto :goto_4

    .line 228
    :catch_1
    :catchall_1
    move/from16 v17, v10

    .line 229
    .line 230
    :catch_2
    :catchall_2
    :goto_4
    add-int/lit8 v10, v17, 0x1

    .line 231
    .line 232
    const/4 v6, 0x0

    .line 233
    const/4 v9, 0x0

    .line 234
    goto :goto_2

    .line 235
    :cond_8
    iget-object v6, v1, Lcom/anagh/openliquid/internal/r2;->k:Landroid/content/Context;

    .line 236
    .line 237
    invoke-static {v6, v12}, Lcom/google/android/gms/internal/ads/k;->c(Landroid/content/Context;Lcom/anagh/openliquid/internal/compat/q;)Lcom/google/android/gms/internal/ads/k;

    .line 238
    .line 239
    .line 240
    move-result-object v6

    .line 241
    if-eqz v6, :cond_9

    .line 242
    .line 243
    new-instance v8, Lcom/anagh/openliquid/internal/y1;

    .line 244
    .line 245
    const/16 v9, 0x10

    .line 246
    .line 247
    const/4 v10, 0x0

    .line 248
    invoke-direct {v8, v6, v15, v9, v10}, Lcom/anagh/openliquid/internal/y1;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 249
    .line 250
    .line 251
    iget-object v6, v1, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 252
    .line 253
    new-instance v9, Lcom/anagh/openliquid/internal/y1;

    .line 254
    .line 255
    const/16 v10, 0x11

    .line 256
    .line 257
    invoke-direct {v9, v10, v1, v8}, Lcom/anagh/openliquid/internal/y1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v6, v9}, Lcom/anagh/openliquid/internal/LauncherModel;->z(Ljava/lang/Runnable;)V

    .line 261
    .line 262
    .line 263
    :cond_9
    const/4 v6, 0x0

    .line 264
    goto/16 :goto_1

    .line 265
    .line 266
    :cond_a
    if-eqz v5, :cond_d

    .line 267
    .line 268
    invoke-virtual {v5}, Ljava/util/HashSet;->isEmpty()Z

    .line 269
    .line 270
    .line 271
    move-result v0

    .line 272
    if-nez v0, :cond_d

    .line 273
    .line 274
    sget-object v4, Lcom/anagh/openliquid/internal/LauncherModel;->E:Ljava/lang/Object;

    .line 275
    .line 276
    monitor-enter v4

    .line 277
    :try_start_3
    sget-object v0, Lcom/anagh/openliquid/internal/LauncherModel;->L:Ljava/util/HashMap;

    .line 278
    .line 279
    invoke-virtual {v0}, Ljava/util/HashMap;->isEmpty()Z

    .line 280
    .line 281
    .line 282
    move-result v0

    .line 283
    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 284
    if-eqz v0, :cond_d

    .line 285
    .line 286
    iget-object v0, v1, Lcom/anagh/openliquid/internal/r2;->k:Landroid/content/Context;

    .line 287
    .line 288
    if-eqz v0, :cond_d

    .line 289
    .line 290
    sget-object v4, Lcom/anagh/openliquid/internal/LauncherModel;->K:Ljava/util/Set;

    .line 291
    .line 292
    if-eqz v4, :cond_d

    .line 293
    .line 294
    sget-object v4, Lcom/anagh/openliquid/internal/LauncherModel;->K:Ljava/util/Set;

    .line 295
    .line 296
    invoke-interface {v4}, Ljava/util/Set;->isEmpty()Z

    .line 297
    .line 298
    .line 299
    move-result v4

    .line 300
    if-eqz v4, :cond_b

    .line 301
    .line 302
    goto :goto_5

    .line 303
    :cond_b
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    new-instance v4, Lw3/k0;

    .line 308
    .line 309
    invoke-direct {v4, v0}, Lw3/k0;-><init>(Landroid/content/Context;)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    const-string v6, "list_hidden_apps"

    .line 317
    .line 318
    invoke-static {v4, v6, v0, v5}, Lcom/anagh/openliquid/internal/LauncherModel;->w(Lw3/k0;Ljava/lang/String;Landroid/content/pm/PackageManager;Ljava/util/HashSet;)Z

    .line 319
    .line 320
    .line 321
    move-result v6

    .line 322
    const-string v7, "list_protected_apps"

    .line 323
    .line 324
    invoke-static {v4, v7, v0, v5}, Lcom/anagh/openliquid/internal/LauncherModel;->w(Lw3/k0;Ljava/lang/String;Landroid/content/pm/PackageManager;Ljava/util/HashSet;)Z

    .line 325
    .line 326
    .line 327
    move-result v0

    .line 328
    if-nez v6, :cond_c

    .line 329
    .line 330
    if-eqz v0, :cond_d

    .line 331
    .line 332
    :cond_c
    invoke-static {v4}, Lcom/anagh/openliquid/internal/Launcher;->getCombinedHiddenAndProtectedApps(Lw3/k0;)Ljava/util/Set;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    sput-object v0, Lcom/anagh/openliquid/internal/LauncherModel;->K:Ljava/util/Set;

    .line 337
    .line 338
    invoke-static {}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->Q0()V

    .line 339
    .line 340
    .line 341
    goto :goto_5

    .line 342
    :catchall_3
    move-exception v0

    .line 343
    :try_start_4
    monitor-exit v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 344
    throw v0

    .line 345
    :cond_d
    :goto_5
    iget-object v0, v1, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 346
    .line 347
    iget-object v0, v0, Lcom/anagh/openliquid/internal/LauncherModel;->v:LB1/n;

    .line 348
    .line 349
    iget-object v4, v0, LB1/n;->m:Ljava/lang/Object;

    .line 350
    .line 351
    check-cast v4, Ljava/util/ArrayList;

    .line 352
    .line 353
    new-instance v5, Ljava/util/ArrayList;

    .line 354
    .line 355
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 356
    .line 357
    .line 358
    iput-object v5, v0, LB1/n;->m:Ljava/lang/Object;

    .line 359
    .line 360
    iget-object v0, v1, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 361
    .line 362
    iget-object v0, v0, Lcom/anagh/openliquid/internal/LauncherModel;->n:Lcom/anagh/openliquid/internal/P2;

    .line 363
    .line 364
    new-instance v5, Lcom/anagh/openliquid/internal/o2;

    .line 365
    .line 366
    const/4 v6, 0x1

    .line 367
    invoke-direct {v5, v1, v2, v4, v6}, Lcom/anagh/openliquid/internal/o2;-><init>(Lcom/anagh/openliquid/internal/r2;Lcom/anagh/openliquid/internal/l2;Ljava/util/ArrayList;I)V

    .line 368
    .line 369
    .line 370
    invoke-virtual {v0, v5}, Lcom/anagh/openliquid/internal/P2;->d(Ljava/lang/Runnable;)V

    .line 371
    .line 372
    .line 373
    iget-object v0, v1, Lcom/anagh/openliquid/internal/r2;->k:Landroid/content/Context;

    .line 374
    .line 375
    invoke-static {v0, v3}, Lcom/google/android/gms/internal/ads/k;->e(Landroid/content/Context;Ljava/util/List;)V

    .line 376
    .line 377
    .line 378
    return-void
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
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
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
    .line 1146
    .line 1147
    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    .line 1170
    .line 1171
    .line 1172
    .line 1173
    .line 1174
    .line 1175
    .line 1176
    .line 1177
    .line 1178
    .line 1179
    .line 1180
    .line 1181
    .line 1182
    .line 1183
    .line 1184
    .line 1185
    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    .line 1280
    .line 1281
    .line 1282
    .line 1283
    .line 1284
    .line 1285
    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    .line 1326
    .line 1327
    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    .line 1334
    .line 1335
    .line 1336
    .line 1337
    .line 1338
    .line 1339
    .line 1340
.end method

.method public final g()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 2
    .line 3
    iget-boolean v0, v0, Lcom/anagh/openliquid/internal/LauncherModel;->s:Z

    .line 4
    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/r2;->f()V

    .line 8
    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/r2;->m:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    monitor-exit p0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/r2;->o()V

    .line 21
    .line 22
    .line 23
    monitor-enter p0

    .line 24
    :try_start_1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/r2;->m:Z

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    monitor-exit p0

    .line 29
    return-void

    .line 30
    :catchall_1
    move-exception v0

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    iput-boolean v1, v0, Lcom/anagh/openliquid/internal/LauncherModel;->s:Z

    .line 36
    .line 37
    monitor-exit p0

    .line 38
    return-void

    .line 39
    :goto_0
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 40
    throw v0

    .line 41
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 42
    throw v0

    .line 43
    :cond_2
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/r2;->k()V

    .line 44
    .line 45
    .line 46
    return-void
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
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method

.method public final h()V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 2
    .line 3
    iget-boolean v0, v0, Lcom/anagh/openliquid/internal/LauncherModel;->s:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/r2;->g()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 11
    .line 12
    iget-boolean v0, v0, Lcom/anagh/openliquid/internal/LauncherModel;->t:Z

    .line 13
    .line 14
    if-nez v0, :cond_3

    .line 15
    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    sget-object v1, Lcom/anagh/openliquid/internal/LauncherModel;->E:Ljava/lang/Object;

    .line 22
    .line 23
    monitor-enter v1

    .line 24
    :try_start_0
    iget-object v2, p0, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 25
    .line 26
    iget-object v2, v2, Lcom/anagh/openliquid/internal/LauncherModel;->v:LB1/n;

    .line 27
    .line 28
    iget-object v2, v2, LB1/n;->l:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v2, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    const/4 v4, 0x0

    .line 37
    :cond_1
    :goto_0
    if-ge v4, v3, :cond_2

    .line 38
    .line 39
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    add-int/lit8 v4, v4, 0x1

    .line 44
    .line 45
    check-cast v5, Lcom/anagh/openliquid/internal/c;

    .line 46
    .line 47
    iget-object v6, p0, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 48
    .line 49
    iget-object v7, v5, Lcom/anagh/openliquid/internal/c;->E:Landroid/content/ComponentName;

    .line 50
    .line 51
    iget-object v8, v5, Lcom/anagh/openliquid/internal/i1;->A:Lcom/anagh/openliquid/internal/compat/q;

    .line 52
    .line 53
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    invoke-static {v7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    new-instance v6, Lcom/anagh/openliquid/internal/P2;

    .line 63
    .line 64
    const/4 v9, 0x5

    .line 65
    invoke-direct {v6, v9, v7, v8}, Lcom/anagh/openliquid/internal/P2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    sget-object v7, Lcom/anagh/openliquid/internal/LauncherModel;->F:Lw3/Q;

    .line 69
    .line 70
    invoke-static {v7, v6}, Lcom/anagh/openliquid/internal/LauncherModel;->i(Ljava/lang/Iterable;Lcom/anagh/openliquid/internal/n2;)Ljava/util/ArrayList;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 75
    .line 76
    .line 77
    move-result v6

    .line 78
    if-eqz v6, :cond_1

    .line 79
    .line 80
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :catchall_0
    move-exception v0

    .line 85
    goto :goto_1

    .line 86
    :cond_2
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    if-nez v1, :cond_3

    .line 92
    .line 93
    iget-object v1, p0, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 94
    .line 95
    iget-object v2, p0, Lcom/anagh/openliquid/internal/r2;->k:Landroid/content/Context;

    .line 96
    .line 97
    invoke-virtual {v1, v2, v0}, Lcom/anagh/openliquid/internal/LauncherModel;->b(Landroid/content/Context;Ljava/util/ArrayList;)V

    .line 98
    .line 99
    .line 100
    iget-object v0, p0, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 101
    .line 102
    const/4 v1, 0x1

    .line 103
    iput-boolean v1, v0, Lcom/anagh/openliquid/internal/LauncherModel;->t:Z

    .line 104
    .line 105
    return-void

    .line 106
    :goto_1
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 107
    throw v0

    .line 108
    :cond_3
    return-void
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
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

.method public final i()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/r2;->l:Z

    .line 3
    .line 4
    iget-object v1, p0, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 5
    .line 6
    iget-boolean v1, v1, Lcom/anagh/openliquid/internal/LauncherModel;->r:Z

    .line 7
    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/r2;->j()V

    .line 11
    .line 12
    .line 13
    monitor-enter p0

    .line 14
    :try_start_0
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/r2;->m:Z

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    monitor-exit p0

    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 23
    .line 24
    iput-boolean v0, v1, Lcom/anagh/openliquid/internal/LauncherModel;->r:Z

    .line 25
    .line 26
    monitor-exit p0

    .line 27
    goto :goto_1

    .line 28
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    throw v0

    .line 30
    :cond_1
    :goto_1
    const/4 v0, -0x1

    .line 31
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/r2;->a(I)V

    .line 32
    .line 33
    .line 34
    return-void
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
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method

.method public final j()V
    .locals 65

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v5, v1, Lcom/anagh/openliquid/internal/r2;->k:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {v5}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 6
    .line 7
    .line 8
    move-result-object v6

    .line 9
    invoke-virtual {v5}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 10
    .line 11
    .line 12
    move-result-object v12

    .line 13
    invoke-virtual {v12}, Landroid/content/pm/PackageManager;->isSafeMode()Z

    .line 14
    .line 15
    .line 16
    move-result v13

    .line 17
    invoke-static {v5}, Lcom/anagh/openliquid/internal/compat/j;->c(Landroid/content/Context;)Lcom/anagh/openliquid/internal/compat/j;

    .line 18
    .line 19
    .line 20
    move-result-object v14

    .line 21
    sget-boolean v0, Lcom/anagh/openliquid/internal/f3;->i:Z

    .line 22
    .line 23
    const/4 v15, 0x0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    new-instance v0, Landroid/content/IntentFilter;

    .line 27
    .line 28
    const-string v2, "com.anagh.openliquid.internal.SYSTEM_READY"

    .line 29
    .line 30
    invoke-direct {v0, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v5, v0}, Landroidx/appcompat/app/p;->B(Landroid/content/Context;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    new-instance v0, Landroid/content/IntentFilter;

    .line 39
    .line 40
    const-string v2, "com.anagh.openliquid.internal.SYSTEM_READY"

    .line 41
    .line 42
    invoke-direct {v0, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v5, v15, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    :goto_0
    const/4 v2, 0x1

    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    const/16 v16, 0x1

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    const/16 v16, 0x0

    .line 56
    .line 57
    :goto_1
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->b()Lcom/anagh/openliquid/internal/T1;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/T1;->c()Lcom/anagh/openliquid/internal/g1;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iget v0, v0, Lcom/anagh/openliquid/internal/g1;->d:I

    .line 66
    .line 67
    sget-boolean v0, Ls3/e;->q:Z

    .line 68
    .line 69
    if-eqz v0, :cond_2

    .line 70
    .line 71
    iget-object v0, v1, Lcom/anagh/openliquid/internal/r2;->k:Landroid/content/Context;

    .line 72
    .line 73
    invoke-static {v0}, Ls3/e;->g(Landroid/content/Context;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_2

    .line 78
    .line 79
    iget v0, v1, Lcom/anagh/openliquid/internal/r2;->n:I

    .line 80
    .line 81
    or-int/2addr v0, v2

    .line 82
    iput v0, v1, Lcom/anagh/openliquid/internal/r2;->n:I

    .line 83
    .line 84
    :cond_2
    iget v0, v1, Lcom/anagh/openliquid/internal/r2;->n:I

    .line 85
    .line 86
    and-int/2addr v0, v2

    .line 87
    if-eqz v0, :cond_3

    .line 88
    .line 89
    const-string v0, "LauncherModel"

    .line 90
    .line 91
    const-string v4, "loadWorkspace: resetting launcher database"

    .line 92
    .line 93
    invoke-static {v0, v4, v2}, Lcom/anagh/openliquid/internal/Launcher;->addDumpLog(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 94
    .line 95
    .line 96
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->e()Lcom/anagh/openliquid/internal/LauncherProvider;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/LauncherProvider;->c()V

    .line 101
    .line 102
    .line 103
    :cond_3
    iget v0, v1, Lcom/anagh/openliquid/internal/r2;->n:I

    .line 104
    .line 105
    const/4 v4, 0x2

    .line 106
    and-int/2addr v0, v4

    .line 107
    if-eqz v0, :cond_4

    .line 108
    .line 109
    const-string v0, "LauncherModel"

    .line 110
    .line 111
    const-string v7, "loadWorkspace: migrating from launcher2"

    .line 112
    .line 113
    invoke-static {v0, v7, v2}, Lcom/anagh/openliquid/internal/Launcher;->addDumpLog(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 114
    .line 115
    .line 116
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->e()Lcom/anagh/openliquid/internal/LauncherProvider;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/LauncherProvider;->g()V

    .line 121
    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_4
    const-string v0, "LauncherModel"

    .line 125
    .line 126
    const-string v7, "loadWorkspace: loading default favorites"

    .line 127
    .line 128
    invoke-static {v0, v7, v2}, Lcom/anagh/openliquid/internal/Launcher;->addDumpLog(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 129
    .line 130
    .line 131
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->e()Lcom/anagh/openliquid/internal/LauncherProvider;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/LauncherProvider;->f()V

    .line 136
    .line 137
    .line 138
    :goto_2
    sget-object v17, Lcom/anagh/openliquid/internal/LauncherModel;->E:Ljava/lang/Object;

    .line 139
    .line 140
    monitor-enter v17

    .line 141
    :try_start_0
    invoke-static {}, Lcom/anagh/openliquid/internal/r2;->e()V

    .line 142
    .line 143
    .line 144
    iget-object v0, v1, Lcom/anagh/openliquid/internal/r2;->k:Landroid/content/Context;

    .line 145
    .line 146
    invoke-static {v0}, Lcom/anagh/openliquid/internal/compat/j;->d(Landroid/content/Context;)Lcom/anagh/openliquid/internal/compat/j;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/compat/j;->j()Ljava/util/HashMap;

    .line 151
    .line 152
    .line 153
    move-result-object v7

    .line 154
    sget-object v0, Lcom/anagh/openliquid/internal/LauncherModel;->J:Ljava/util/ArrayList;

    .line 155
    .line 156
    iget-object v8, v1, Lcom/anagh/openliquid/internal/r2;->k:Landroid/content/Context;

    .line 157
    .line 158
    invoke-static {v8}, Lcom/anagh/openliquid/internal/LauncherModel;->s(Landroid/content/Context;)Ljava/util/ArrayList;

    .line 159
    .line 160
    .line 161
    move-result-object v8

    .line 162
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 163
    .line 164
    .line 165
    new-instance v8, Ljava/util/ArrayList;

    .line 166
    .line 167
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 168
    .line 169
    .line 170
    new-instance v9, Ljava/util/ArrayList;

    .line 171
    .line 172
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 173
    .line 174
    .line 175
    new-instance v10, Ljava/util/HashMap;

    .line 176
    .line 177
    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    .line 178
    .line 179
    .line 180
    move-object v11, v7

    .line 181
    sget-object v7, Lcom/anagh/openliquid/internal/z2;->a:Landroid/net/Uri;

    .line 182
    .line 183
    move-object/from16 v18, v8

    .line 184
    .line 185
    const/4 v8, 0x0

    .line 186
    move-object/from16 v19, v9

    .line 187
    .line 188
    const/4 v9, 0x0

    .line 189
    move-object/from16 v20, v10

    .line 190
    .line 191
    const/4 v10, 0x0

    .line 192
    move-object/from16 v21, v11

    .line 193
    .line 194
    const/4 v11, 0x0

    .line 195
    move-object/from16 v3, v18

    .line 196
    .line 197
    move-object/from16 v22, v19

    .line 198
    .line 199
    move-object/from16 v23, v20

    .line 200
    .line 201
    move-object/from16 v15, v21

    .line 202
    .line 203
    invoke-virtual/range {v6 .. v11}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 204
    .line 205
    .line 206
    move-result-object v10

    .line 207
    move-object v11, v6

    .line 208
    if-nez v10, :cond_5

    .line 209
    .line 210
    monitor-exit v17

    .line 211
    return-void

    .line 212
    :catchall_0
    move-exception v0

    .line 213
    move-object v2, v1

    .line 214
    goto/16 :goto_a9

    .line 215
    .line 216
    :cond_5
    new-instance v6, Landroid/util/LongSparseArray;

    .line 217
    .line 218
    invoke-direct {v6}, Landroid/util/LongSparseArray;-><init>()V

    .line 219
    .line 220
    .line 221
    new-instance v7, Landroid/util/LongSparseArray;

    .line 222
    .line 223
    invoke-direct {v7}, Landroid/util/LongSparseArray;-><init>()V

    .line 224
    .line 225
    .line 226
    new-instance v8, Lw3/Q;

    .line 227
    .line 228
    invoke-direct {v8}, Lw3/Q;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 229
    .line 230
    .line 231
    :try_start_1
    const-string v0, "_id"

    .line 232
    .line 233
    invoke-interface {v10, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 234
    .line 235
    .line 236
    move-result v9

    .line 237
    const-string v0, "intent"

    .line 238
    .line 239
    invoke-interface {v10, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 240
    .line 241
    .line 242
    move-result v4

    .line 243
    const-string v0, "title"

    .line 244
    .line 245
    invoke-interface {v10, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 246
    .line 247
    .line 248
    move-result v2

    .line 249
    const-string v0, "container"

    .line 250
    .line 251
    move/from16 v21, v13

    .line 252
    .line 253
    invoke-interface {v10, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 254
    .line 255
    .line 256
    move-result v13

    .line 257
    const-string v0, "itemType"

    .line 258
    .line 259
    move-object/from16 v24, v11

    .line 260
    .line 261
    invoke-interface {v10, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 262
    .line 263
    .line 264
    move-result v11

    .line 265
    const-string v0, "appWidgetId"

    .line 266
    .line 267
    move-object/from16 v25, v5

    .line 268
    .line 269
    invoke-interface {v10, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 270
    .line 271
    .line 272
    move-result v5

    .line 273
    const-string v0, "appWidgetProvider"

    .line 274
    .line 275
    move-object/from16 v26, v12

    .line 276
    .line 277
    invoke-interface {v10, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 278
    .line 279
    .line 280
    move-result v12

    .line 281
    const-string v0, "screen"

    .line 282
    .line 283
    move-object/from16 v27, v7

    .line 284
    .line 285
    invoke-interface {v10, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 286
    .line 287
    .line 288
    move-result v7

    .line 289
    const-string v0, "cellX"

    .line 290
    .line 291
    move-object/from16 v28, v14

    .line 292
    .line 293
    invoke-interface {v10, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 294
    .line 295
    .line 296
    move-result v14

    .line 297
    const-string v0, "cellY"

    .line 298
    .line 299
    move-object/from16 v29, v6

    .line 300
    .line 301
    invoke-interface {v10, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 302
    .line 303
    .line 304
    move-result v6

    .line 305
    const-string v0, "spanX"

    .line 306
    .line 307
    move/from16 v30, v4

    .line 308
    .line 309
    invoke-interface {v10, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 310
    .line 311
    .line 312
    move-result v4

    .line 313
    const-string v0, "spanY"

    .line 314
    .line 315
    move/from16 v31, v2

    .line 316
    .line 317
    invoke-interface {v10, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 318
    .line 319
    .line 320
    move-result v2

    .line 321
    const-string v0, "rank"

    .line 322
    .line 323
    move-object/from16 v32, v8

    .line 324
    .line 325
    invoke-interface {v10, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 326
    .line 327
    .line 328
    move-result v8

    .line 329
    const-string v0, "restored"

    .line 330
    .line 331
    move/from16 v33, v8

    .line 332
    .line 333
    invoke-interface {v10, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 334
    .line 335
    .line 336
    move-result v8

    .line 337
    const-string v0, "profileId"

    .line 338
    .line 339
    move/from16 v34, v2

    .line 340
    .line 341
    invoke-interface {v10, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 342
    .line 343
    .line 344
    move-result v2

    .line 345
    const-string v0, "options"

    .line 346
    .line 347
    move/from16 v35, v4

    .line 348
    .line 349
    invoke-interface {v10, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 350
    .line 351
    .line 352
    move-result v4

    .line 353
    move/from16 v36, v4

    .line 354
    .line 355
    new-instance v4, LD1/k;

    .line 356
    .line 357
    invoke-direct {v4, v10}, LD1/k;-><init>(Landroid/database/Cursor;)V

    .line 358
    .line 359
    .line 360
    move-object/from16 v37, v4

    .line 361
    .line 362
    new-instance v4, Landroid/util/LongSparseArray;

    .line 363
    .line 364
    invoke-direct {v4}, Landroid/util/LongSparseArray;-><init>()V

    .line 365
    .line 366
    .line 367
    move/from16 v38, v6

    .line 368
    .line 369
    new-instance v6, Landroid/util/LongSparseArray;

    .line 370
    .line 371
    invoke-direct {v6}, Landroid/util/LongSparseArray;-><init>()V

    .line 372
    .line 373
    .line 374
    iget-object v0, v1, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 375
    .line 376
    iget-object v0, v0, Lcom/anagh/openliquid/internal/LauncherModel;->z:Lcom/anagh/openliquid/internal/compat/r;

    .line 377
    .line 378
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/compat/r;->i()Ljava/util/List;

    .line 379
    .line 380
    .line 381
    move-result-object v0

    .line 382
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 383
    .line 384
    .line 385
    move-result-object v0

    .line 386
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 387
    .line 388
    .line 389
    move-result v39

    .line 390
    if-eqz v39, :cond_6

    .line 391
    .line 392
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v39

    .line 396
    move/from16 v40, v14

    .line 397
    .line 398
    move-object/from16 v14, v39

    .line 399
    .line 400
    check-cast v14, Lcom/anagh/openliquid/internal/compat/q;

    .line 401
    .line 402
    move/from16 v39, v7

    .line 403
    .line 404
    iget-object v7, v1, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 405
    .line 406
    iget-object v7, v7, Lcom/anagh/openliquid/internal/LauncherModel;->z:Lcom/anagh/openliquid/internal/compat/r;

    .line 407
    .line 408
    move/from16 v42, v2

    .line 409
    .line 410
    move-object/from16 v41, v3

    .line 411
    .line 412
    invoke-virtual {v7, v14}, Lcom/anagh/openliquid/internal/compat/r;->f(Lcom/anagh/openliquid/internal/compat/q;)J

    .line 413
    .line 414
    .line 415
    move-result-wide v2

    .line 416
    invoke-virtual {v4, v2, v3, v14}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 417
    .line 418
    .line 419
    iget-object v7, v1, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 420
    .line 421
    iget-object v7, v7, Lcom/anagh/openliquid/internal/LauncherModel;->z:Lcom/anagh/openliquid/internal/compat/r;

    .line 422
    .line 423
    invoke-virtual {v7, v14}, Lcom/anagh/openliquid/internal/compat/r;->j(Lcom/anagh/openliquid/internal/compat/q;)Z

    .line 424
    .line 425
    .line 426
    move-result v7

    .line 427
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 428
    .line 429
    .line 430
    move-result-object v7

    .line 431
    invoke-virtual {v6, v2, v3, v7}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 432
    .line 433
    .line 434
    move/from16 v7, v39

    .line 435
    .line 436
    move/from16 v14, v40

    .line 437
    .line 438
    move-object/from16 v3, v41

    .line 439
    .line 440
    move/from16 v2, v42

    .line 441
    .line 442
    goto :goto_3

    .line 443
    :catchall_1
    move-exception v0

    .line 444
    move-object v2, v1

    .line 445
    :goto_4
    move-object/from16 v19, v10

    .line 446
    .line 447
    goto/16 :goto_a8

    .line 448
    .line 449
    :cond_6
    move/from16 v42, v2

    .line 450
    .line 451
    move-object/from16 v41, v3

    .line 452
    .line 453
    move/from16 v39, v7

    .line 454
    .line 455
    move/from16 v40, v14

    .line 456
    .line 457
    const/4 v14, 0x0

    .line 458
    :goto_5
    iget-boolean v0, v1, Lcom/anagh/openliquid/internal/r2;->m:Z

    .line 459
    .line 460
    if-nez v0, :cond_64

    .line 461
    .line 462
    invoke-interface {v10}, Landroid/database/Cursor;->moveToNext()Z

    .line 463
    .line 464
    .line 465
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 466
    if-eqz v0, :cond_64

    .line 467
    .line 468
    :try_start_2
    invoke-interface {v10, v11}, Landroid/database/Cursor;->getInt(I)I

    .line 469
    .line 470
    .line 471
    move-result v7

    .line 472
    invoke-interface {v10, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 473
    .line 474
    .line 475
    move-result v0

    .line 476
    if-eqz v0, :cond_7

    .line 477
    .line 478
    const/4 v0, 0x1

    .line 479
    goto :goto_6

    .line 480
    :cond_7
    const/4 v0, 0x0

    .line 481
    :goto_6
    invoke-interface {v10, v13}, Landroid/database/Cursor;->getInt(I)I

    .line 482
    .line 483
    .line 484
    move-result v2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_7b
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 485
    const/16 v43, 0x8

    .line 486
    .line 487
    if-eqz v7, :cond_38

    .line 488
    .line 489
    const/4 v3, 0x1

    .line 490
    if-eq v7, v3, :cond_37

    .line 491
    .line 492
    const/4 v3, 0x2

    .line 493
    if-eq v7, v3, :cond_31

    .line 494
    .line 495
    const/4 v0, 0x5

    .line 496
    const/4 v3, 0x4

    .line 497
    if-eq v7, v3, :cond_8

    .line 498
    .line 499
    if-eq v7, v0, :cond_8

    .line 500
    .line 501
    move-object v2, v1

    .line 502
    move-object/from16 v52, v6

    .line 503
    .line 504
    move/from16 v57, v8

    .line 505
    .line 506
    move/from16 v58, v9

    .line 507
    .line 508
    move-object/from16 v19, v10

    .line 509
    .line 510
    move/from16 v46, v11

    .line 511
    .line 512
    move/from16 v48, v12

    .line 513
    .line 514
    move/from16 v49, v13

    .line 515
    .line 516
    move-object/from16 v51, v14

    .line 517
    .line 518
    move-object v11, v15

    .line 519
    move-object/from16 v55, v29

    .line 520
    .line 521
    move-object/from16 v3, v32

    .line 522
    .line 523
    move/from16 v9, v38

    .line 524
    .line 525
    move-object/from16 v10, v41

    .line 526
    .line 527
    move/from16 v54, v42

    .line 528
    .line 529
    move-object/from16 v41, v4

    .line 530
    .line 531
    move/from16 v42, v5

    .line 532
    .line 533
    move-object/from16 v5, v25

    .line 534
    .line 535
    goto/16 :goto_92

    .line 536
    .line 537
    :cond_8
    :try_start_3
    invoke-interface {v10, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 538
    .line 539
    .line 540
    move-result-object v3
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_20
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 541
    if-eqz v3, :cond_9

    .line 542
    .line 543
    :try_start_4
    invoke-static {v3}, Landroid/content/ComponentName;->unflattenFromString(Ljava/lang/String;)Landroid/content/ComponentName;

    .line 544
    .line 545
    .line 546
    move-result-object v46
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 547
    move-object/from16 v64, v46

    .line 548
    .line 549
    move/from16 v46, v11

    .line 550
    .line 551
    move-object/from16 v11, v64

    .line 552
    .line 553
    goto :goto_a

    .line 554
    :catch_0
    move-exception v0

    .line 555
    move-object v2, v1

    .line 556
    move-object/from16 v52, v6

    .line 557
    .line 558
    move/from16 v57, v8

    .line 559
    .line 560
    move/from16 v58, v9

    .line 561
    .line 562
    move-object/from16 v19, v10

    .line 563
    .line 564
    move/from16 v46, v11

    .line 565
    .line 566
    :goto_7
    move/from16 v48, v12

    .line 567
    .line 568
    move/from16 v49, v13

    .line 569
    .line 570
    :goto_8
    move-object v11, v15

    .line 571
    move-object/from16 v55, v29

    .line 572
    .line 573
    move-object/from16 v3, v32

    .line 574
    .line 575
    move/from16 v9, v38

    .line 576
    .line 577
    move-object/from16 v10, v41

    .line 578
    .line 579
    move/from16 v54, v42

    .line 580
    .line 581
    :goto_9
    move-object/from16 v41, v4

    .line 582
    .line 583
    move/from16 v42, v5

    .line 584
    .line 585
    move-object/from16 v5, v25

    .line 586
    .line 587
    goto/16 :goto_a1

    .line 588
    .line 589
    :cond_9
    move/from16 v46, v11

    .line 590
    .line 591
    const/4 v11, 0x0

    .line 592
    :goto_a
    if-eqz v11, :cond_a

    .line 593
    .line 594
    :try_start_5
    invoke-virtual {v11}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 595
    .line 596
    .line 597
    move-result-object v47
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 598
    goto :goto_b

    .line 599
    :catch_1
    move-exception v0

    .line 600
    move-object v2, v1

    .line 601
    move-object/from16 v52, v6

    .line 602
    .line 603
    move/from16 v57, v8

    .line 604
    .line 605
    move/from16 v58, v9

    .line 606
    .line 607
    move-object/from16 v19, v10

    .line 608
    .line 609
    goto :goto_7

    .line 610
    :cond_a
    move-object/from16 v47, v3

    .line 611
    .line 612
    :goto_b
    :try_start_6
    invoke-static/range {v47 .. v47}, Lcom/anagh/openliquid/internal/Launcher;->getCustomAppWidget(Ljava/lang/String;)Lcom/anagh/openliquid/internal/S;

    .line 613
    .line 614
    .line 615
    move-result-object v47
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1f
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 616
    if-nez v47, :cond_b

    .line 617
    .line 618
    if-eqz v3, :cond_b

    .line 619
    .line 620
    :try_start_7
    invoke-static {v3}, Lcom/anagh/openliquid/internal/Launcher;->getCustomAppWidget(Ljava/lang/String;)Lcom/anagh/openliquid/internal/S;

    .line 621
    .line 622
    .line 623
    move-result-object v47
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 624
    :cond_b
    if-eq v7, v0, :cond_f

    .line 625
    .line 626
    if-nez v47, :cond_f

    .line 627
    .line 628
    if-eqz v11, :cond_d

    .line 629
    .line 630
    move/from16 v48, v12

    .line 631
    .line 632
    :try_start_8
    iget-object v12, v1, Lcom/anagh/openliquid/internal/r2;->k:Landroid/content/Context;

    .line 633
    .line 634
    invoke-virtual {v12}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 635
    .line 636
    .line 637
    move-result-object v12
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_3
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 638
    move/from16 v49, v13

    .line 639
    .line 640
    :try_start_9
    invoke-virtual {v11}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 641
    .line 642
    .line 643
    move-result-object v13

    .line 644
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 645
    .line 646
    .line 647
    move-result v12

    .line 648
    if-nez v12, :cond_c

    .line 649
    .line 650
    invoke-virtual {v11}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 651
    .line 652
    .line 653
    move-result-object v12

    .line 654
    const-string v13, "com.anagh."

    .line 655
    .line 656
    invoke-virtual {v12, v13}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 657
    .line 658
    .line 659
    move-result v12

    .line 660
    if-eqz v12, :cond_e

    .line 661
    .line 662
    goto :goto_d

    .line 663
    :catch_2
    move-exception v0

    .line 664
    :goto_c
    move-object v2, v1

    .line 665
    move-object/from16 v52, v6

    .line 666
    .line 667
    move/from16 v57, v8

    .line 668
    .line 669
    move/from16 v58, v9

    .line 670
    .line 671
    move-object/from16 v19, v10

    .line 672
    .line 673
    goto :goto_8

    .line 674
    :cond_c
    :goto_d
    invoke-virtual {v11}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 675
    .line 676
    .line 677
    move-result-object v12

    .line 678
    invoke-static {v12}, Lcom/anagh/openliquid/internal/Launcher;->getCustomAppWidget(Ljava/lang/String;)Lcom/anagh/openliquid/internal/S;

    .line 679
    .line 680
    .line 681
    move-result-object v12
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_2
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 682
    if-eqz v12, :cond_e

    .line 683
    .line 684
    goto :goto_e

    .line 685
    :catch_3
    move-exception v0

    .line 686
    move/from16 v49, v13

    .line 687
    .line 688
    goto :goto_c

    .line 689
    :cond_d
    move/from16 v48, v12

    .line 690
    .line 691
    move/from16 v49, v13

    .line 692
    .line 693
    :cond_e
    const/4 v12, 0x0

    .line 694
    goto :goto_f

    .line 695
    :cond_f
    move/from16 v48, v12

    .line 696
    .line 697
    move/from16 v49, v13

    .line 698
    .line 699
    :goto_e
    const/4 v12, 0x1

    .line 700
    :goto_f
    if-eqz v47, :cond_10

    .line 701
    .line 702
    :try_start_a
    new-instance v13, Landroid/content/ComponentName;

    .line 703
    .line 704
    move/from16 v50, v12

    .line 705
    .line 706
    iget-object v12, v1, Lcom/anagh/openliquid/internal/r2;->k:Landroid/content/Context;
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_5
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 707
    .line 708
    move-object/from16 v51, v14

    .line 709
    .line 710
    :try_start_b
    move-object/from16 v14, v47

    .line 711
    .line 712
    check-cast v14, Lcom/anagh/openliquid/internal/T;

    .line 713
    .line 714
    iget-object v14, v14, Lcom/anagh/openliquid/internal/T;->a:Ljava/lang/String;

    .line 715
    .line 716
    invoke-direct {v13, v12, v14}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_4
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    .line 717
    .line 718
    .line 719
    goto :goto_10

    .line 720
    :catch_4
    move-exception v0

    .line 721
    move-object v2, v1

    .line 722
    move-object/from16 v52, v6

    .line 723
    .line 724
    move/from16 v57, v8

    .line 725
    .line 726
    move/from16 v58, v9

    .line 727
    .line 728
    move-object/from16 v19, v10

    .line 729
    .line 730
    move-object v11, v15

    .line 731
    move-object/from16 v55, v29

    .line 732
    .line 733
    move-object/from16 v3, v32

    .line 734
    .line 735
    move/from16 v9, v38

    .line 736
    .line 737
    move-object/from16 v10, v41

    .line 738
    .line 739
    move/from16 v54, v42

    .line 740
    .line 741
    move-object/from16 v14, v51

    .line 742
    .line 743
    goto/16 :goto_9

    .line 744
    .line 745
    :catch_5
    move-exception v0

    .line 746
    move-object/from16 v51, v14

    .line 747
    .line 748
    goto :goto_c

    .line 749
    :cond_10
    move/from16 v50, v12

    .line 750
    .line 751
    move-object/from16 v51, v14

    .line 752
    .line 753
    move-object v13, v11

    .line 754
    :goto_10
    :try_start_c
    invoke-interface {v10, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 755
    .line 756
    .line 757
    move-result v12
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_1e
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    .line 758
    move-object/from16 v52, v6

    .line 759
    .line 760
    move/from16 v14, v42

    .line 761
    .line 762
    move/from16 v42, v5

    .line 763
    .line 764
    :try_start_d
    invoke-interface {v10, v14}, Landroid/database/Cursor;->getLong(I)J

    .line 765
    .line 766
    .line 767
    move-result-wide v5
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_1d
    .catchall {:try_start_d .. :try_end_d} :catchall_1

    .line 768
    move-object/from16 v53, v13

    .line 769
    .line 770
    move/from16 v54, v14

    .line 771
    .line 772
    :try_start_e
    invoke-interface {v10, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 773
    .line 774
    .line 775
    move-result-wide v13

    .line 776
    invoke-virtual {v4, v5, v6}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 777
    .line 778
    .line 779
    move-result-object v5

    .line 780
    check-cast v5, Lcom/anagh/openliquid/internal/compat/q;
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_1c
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    .line 781
    .line 782
    if-nez v5, :cond_11

    .line 783
    .line 784
    :try_start_f
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 785
    .line 786
    .line 787
    move-result-object v0
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_7
    .catchall {:try_start_f .. :try_end_f} :catchall_1

    .line 788
    move-object/from16 v6, v41

    .line 789
    .line 790
    :try_start_10
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_6
    .catchall {:try_start_10 .. :try_end_10} :catchall_1

    .line 791
    .line 792
    .line 793
    move-object v2, v1

    .line 794
    move-object/from16 v41, v4

    .line 795
    .line 796
    move/from16 v57, v8

    .line 797
    .line 798
    move/from16 v58, v9

    .line 799
    .line 800
    move-object/from16 v19, v10

    .line 801
    .line 802
    move-object v11, v15

    .line 803
    move-object/from16 v5, v25

    .line 804
    .line 805
    move-object/from16 v55, v29

    .line 806
    .line 807
    move-object/from16 v3, v32

    .line 808
    .line 809
    move/from16 v9, v38

    .line 810
    .line 811
    :goto_11
    move-object v10, v6

    .line 812
    goto/16 :goto_9d

    .line 813
    .line 814
    :catch_6
    move-exception v0

    .line 815
    :goto_12
    move-object v2, v1

    .line 816
    move-object/from16 v41, v4

    .line 817
    .line 818
    move/from16 v57, v8

    .line 819
    .line 820
    :goto_13
    move/from16 v58, v9

    .line 821
    .line 822
    move-object/from16 v19, v10

    .line 823
    .line 824
    move-object v11, v15

    .line 825
    move-object/from16 v5, v25

    .line 826
    .line 827
    move-object/from16 v55, v29

    .line 828
    .line 829
    move-object/from16 v3, v32

    .line 830
    .line 831
    move/from16 v9, v38

    .line 832
    .line 833
    :goto_14
    move-object/from16 v14, v51

    .line 834
    .line 835
    :goto_15
    move-object v10, v6

    .line 836
    goto/16 :goto_a1

    .line 837
    .line 838
    :catch_7
    move-exception v0

    .line 839
    move-object/from16 v6, v41

    .line 840
    .line 841
    goto :goto_12

    .line 842
    :cond_11
    move-object/from16 v6, v41

    .line 843
    .line 844
    move-object/from16 v41, v4

    .line 845
    .line 846
    :try_start_11
    invoke-interface {v10, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 847
    .line 848
    .line 849
    move-result v4
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_1b
    .catchall {:try_start_11 .. :try_end_11} :catchall_1

    .line 850
    and-int/lit8 v55, v4, 0x1

    .line 851
    .line 852
    if-nez v55, :cond_12

    .line 853
    .line 854
    const/16 v55, 0x1

    .line 855
    .line 856
    goto :goto_16

    .line 857
    :cond_12
    const/16 v55, 0x0

    .line 858
    .line 859
    :goto_16
    and-int/lit8 v56, v4, 0x2

    .line 860
    .line 861
    if-nez v56, :cond_13

    .line 862
    .line 863
    const/16 v56, 0x1

    .line 864
    .line 865
    goto :goto_17

    .line 866
    :cond_13
    const/16 v56, 0x0

    .line 867
    .line 868
    :goto_17
    if-nez v51, :cond_14

    .line 869
    .line 870
    move/from16 v57, v8

    .line 871
    .line 872
    :try_start_12
    iget-object v8, v1, Lcom/anagh/openliquid/internal/r2;->k:Landroid/content/Context;

    .line 873
    .line 874
    invoke-static {v8}, Lcom/anagh/openliquid/internal/compat/c;->f(Landroid/content/Context;)Lcom/anagh/openliquid/internal/compat/c;

    .line 875
    .line 876
    .line 877
    move-result-object v8

    .line 878
    invoke-virtual {v8}, Lcom/anagh/openliquid/internal/compat/c;->d()Ljava/util/HashMap;

    .line 879
    .line 880
    .line 881
    move-result-object v8
    :try_end_12
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_8
    .catchall {:try_start_12 .. :try_end_12} :catchall_1

    .line 882
    goto :goto_18

    .line 883
    :catch_8
    move-exception v0

    .line 884
    move-object v2, v1

    .line 885
    goto :goto_13

    .line 886
    :cond_14
    move/from16 v57, v8

    .line 887
    .line 888
    move-object/from16 v8, v51

    .line 889
    .line 890
    :goto_18
    if-eqz v11, :cond_15

    .line 891
    .line 892
    move/from16 v58, v9

    .line 893
    .line 894
    :try_start_13
    new-instance v9, Lw3/m;

    .line 895
    .line 896
    invoke-direct {v9, v11, v5}, Lw3/m;-><init>(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 897
    .line 898
    .line 899
    invoke-virtual {v8, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 900
    .line 901
    .line 902
    move-result-object v9

    .line 903
    check-cast v9, Landroid/appwidget/AppWidgetProviderInfo;

    .line 904
    .line 905
    goto :goto_19

    .line 906
    :catch_9
    move-exception v0

    .line 907
    move-object v2, v1

    .line 908
    move-object v14, v8

    .line 909
    move-object/from16 v19, v10

    .line 910
    .line 911
    move-object v11, v15

    .line 912
    move-object/from16 v5, v25

    .line 913
    .line 914
    move-object/from16 v55, v29

    .line 915
    .line 916
    move-object/from16 v3, v32

    .line 917
    .line 918
    move/from16 v9, v38

    .line 919
    .line 920
    goto :goto_15

    .line 921
    :cond_15
    move/from16 v58, v9

    .line 922
    .line 923
    const/4 v9, 0x0

    .line 924
    :goto_19
    if-eqz v50, :cond_18

    .line 925
    .line 926
    if-nez v47, :cond_17

    .line 927
    .line 928
    if-eqz v11, :cond_16

    .line 929
    .line 930
    invoke-virtual {v11}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 931
    .line 932
    .line 933
    move-result-object v51

    .line 934
    invoke-static/range {v51 .. v51}, Lcom/anagh/openliquid/internal/Launcher;->getCustomAppWidget(Ljava/lang/String;)Lcom/anagh/openliquid/internal/S;

    .line 935
    .line 936
    .line 937
    move-result-object v51

    .line 938
    if-nez v51, :cond_17

    .line 939
    .line 940
    invoke-static {v9}, Lcom/anagh/openliquid/internal/LauncherModel;->r(Landroid/appwidget/AppWidgetProviderInfo;)Z

    .line 941
    .line 942
    .line 943
    move-result v51
    :try_end_13
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_9
    .catchall {:try_start_13 .. :try_end_13} :catchall_1

    .line 944
    if-eqz v51, :cond_16

    .line 945
    .line 946
    goto :goto_1a

    .line 947
    :cond_16
    const/16 v51, 0x0

    .line 948
    .line 949
    goto :goto_1b

    .line 950
    :cond_17
    :goto_1a
    const/16 v51, 0x1

    .line 951
    .line 952
    goto :goto_1b

    .line 953
    :cond_18
    :try_start_14
    invoke-static {v9}, Lcom/anagh/openliquid/internal/LauncherModel;->r(Landroid/appwidget/AppWidgetProviderInfo;)Z

    .line 954
    .line 955
    .line 956
    move-result v51
    :try_end_14
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_14} :catch_1a
    .catchall {:try_start_14 .. :try_end_14} :catchall_1

    .line 957
    :goto_1b
    if-eqz v47, :cond_1a

    .line 958
    .line 959
    if-ne v7, v0, :cond_19

    .line 960
    .line 961
    const/16 v7, -0x64

    .line 962
    .line 963
    if-ne v12, v7, :cond_19

    .line 964
    .line 965
    if-eqz v11, :cond_19

    .line 966
    .line 967
    :try_start_15
    invoke-virtual {v11}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 968
    .line 969
    .line 970
    move-result-object v7
    :try_end_15
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_b
    .catchall {:try_start_15 .. :try_end_15} :catchall_1

    .line 971
    move-object/from16 v59, v8

    .line 972
    .line 973
    :try_start_16
    move-object/from16 v8, v47

    .line 974
    .line 975
    check-cast v8, Lcom/anagh/openliquid/internal/T;

    .line 976
    .line 977
    iget-object v8, v8, Lcom/anagh/openliquid/internal/T;->a:Ljava/lang/String;

    .line 978
    .line 979
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 980
    .line 981
    .line 982
    move-result v7

    .line 983
    if-nez v7, :cond_1b

    .line 984
    .line 985
    goto :goto_1e

    .line 986
    :catch_a
    move-exception v0

    .line 987
    :goto_1c
    move-object v2, v1

    .line 988
    move-object/from16 v19, v10

    .line 989
    .line 990
    move-object v11, v15

    .line 991
    move-object/from16 v5, v25

    .line 992
    .line 993
    move-object/from16 v55, v29

    .line 994
    .line 995
    move-object/from16 v3, v32

    .line 996
    .line 997
    move/from16 v9, v38

    .line 998
    .line 999
    :goto_1d
    move-object/from16 v14, v59

    .line 1000
    .line 1001
    goto/16 :goto_15

    .line 1002
    .line 1003
    :catch_b
    move-exception v0

    .line 1004
    move-object/from16 v59, v8

    .line 1005
    .line 1006
    goto :goto_1c

    .line 1007
    :cond_19
    move-object/from16 v59, v8

    .line 1008
    .line 1009
    :goto_1e
    const/4 v7, 0x1

    .line 1010
    goto :goto_1f

    .line 1011
    :cond_1a
    move-object/from16 v59, v8

    .line 1012
    .line 1013
    :cond_1b
    const/4 v7, 0x0

    .line 1014
    :goto_1f
    if-eqz v7, :cond_1f

    .line 1015
    .line 1016
    if-lez v12, :cond_1d

    .line 1017
    .line 1018
    const-wide/16 v60, 0x0

    .line 1019
    .line 1020
    cmp-long v8, v13, v60

    .line 1021
    .line 1022
    if-lez v8, :cond_1d

    .line 1023
    .line 1024
    const-class v8, Lcom/anagh/openliquid/internal/leftpage/widgets/PhotoWidget_2x2;

    .line 1025
    .line 1026
    invoke-virtual {v8}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 1027
    .line 1028
    .line 1029
    move-result-object v8

    .line 1030
    move/from16 v60, v7

    .line 1031
    .line 1032
    move-object/from16 v7, v47

    .line 1033
    .line 1034
    check-cast v7, Lcom/anagh/openliquid/internal/T;

    .line 1035
    .line 1036
    move-object/from16 v61, v3

    .line 1037
    .line 1038
    iget-object v3, v7, Lcom/anagh/openliquid/internal/T;->a:Ljava/lang/String;

    .line 1039
    .line 1040
    invoke-virtual {v8, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1041
    .line 1042
    .line 1043
    move-result v3

    .line 1044
    if-nez v3, :cond_1c

    .line 1045
    .line 1046
    const-class v3, Lcom/anagh/openliquid/internal/leftpage/widgets/PhotoWidget_4x2;

    .line 1047
    .line 1048
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 1049
    .line 1050
    .line 1051
    move-result-object v3

    .line 1052
    iget-object v7, v7, Lcom/anagh/openliquid/internal/T;->a:Ljava/lang/String;

    .line 1053
    .line 1054
    invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1055
    .line 1056
    .line 1057
    move-result v3

    .line 1058
    if-eqz v3, :cond_1e

    .line 1059
    .line 1060
    :cond_1c
    iget-object v3, v1, Lcom/anagh/openliquid/internal/r2;->k:Landroid/content/Context;

    .line 1061
    .line 1062
    long-to-int v7, v13

    .line 1063
    invoke-static {v3, v12, v7}, Lcom/anagh/openliquid/internal/leftpage/widgets/PhotoWidget;->P0(Landroid/content/Context;II)V

    .line 1064
    .line 1065
    .line 1066
    goto :goto_20

    .line 1067
    :cond_1d
    move-object/from16 v61, v3

    .line 1068
    .line 1069
    move/from16 v60, v7

    .line 1070
    .line 1071
    :cond_1e
    :goto_20
    const/16 v12, -0x64

    .line 1072
    .line 1073
    goto :goto_21

    .line 1074
    :cond_1f
    move-object/from16 v61, v3

    .line 1075
    .line 1076
    move/from16 v60, v7

    .line 1077
    .line 1078
    :goto_21
    if-nez v21, :cond_20

    .line 1079
    .line 1080
    if-nez v50, :cond_20

    .line 1081
    .line 1082
    if-eqz v56, :cond_20

    .line 1083
    .line 1084
    if-nez v51, :cond_20

    .line 1085
    .line 1086
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1087
    .line 1088
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 1089
    .line 1090
    .line 1091
    const-string v2, "Deleting widget that isn\'t installed anymore: id="

    .line 1092
    .line 1093
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1094
    .line 1095
    .line 1096
    invoke-virtual {v0, v13, v14}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 1097
    .line 1098
    .line 1099
    const-string v2, " appWidgetId="

    .line 1100
    .line 1101
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1102
    .line 1103
    .line 1104
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1105
    .line 1106
    .line 1107
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1108
    .line 1109
    .line 1110
    move-result-object v0

    .line 1111
    const-string v2, "LauncherModel"

    .line 1112
    .line 1113
    const/4 v3, 0x0

    .line 1114
    invoke-static {v2, v0, v3}, Lcom/anagh/openliquid/internal/Launcher;->addDumpLog(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 1115
    .line 1116
    .line 1117
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1118
    .line 1119
    .line 1120
    move-result-object v0

    .line 1121
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1122
    .line 1123
    .line 1124
    move-object/from16 v12, v23

    .line 1125
    .line 1126
    move-object/from16 v5, v32

    .line 1127
    .line 1128
    move/from16 v7, v34

    .line 1129
    .line 1130
    move/from16 v9, v38

    .line 1131
    .line 1132
    move/from16 v8, v39

    .line 1133
    .line 1134
    move/from16 v11, v40

    .line 1135
    .line 1136
    goto/16 :goto_31

    .line 1137
    .line 1138
    :cond_20
    if-eqz v51, :cond_25

    .line 1139
    .line 1140
    if-eqz v50, :cond_21

    .line 1141
    .line 1142
    if-eqz v53, :cond_22

    .line 1143
    .line 1144
    move-object/from16 v11, v53

    .line 1145
    .line 1146
    goto :goto_22

    .line 1147
    :cond_21
    iget-object v11, v9, Landroid/appwidget/AppWidgetProviderInfo;->provider:Landroid/content/ComponentName;

    .line 1148
    .line 1149
    :cond_22
    :goto_22
    new-instance v3, Lcom/anagh/openliquid/internal/b2;

    .line 1150
    .line 1151
    invoke-direct {v3, v12, v11}, Lcom/anagh/openliquid/internal/b2;-><init>(ILandroid/content/ComponentName;)V

    .line 1152
    .line 1153
    .line 1154
    and-int/lit8 v7, v4, -0x9

    .line 1155
    .line 1156
    if-nez v56, :cond_24

    .line 1157
    .line 1158
    if-eqz v55, :cond_23

    .line 1159
    .line 1160
    const/4 v7, 0x4

    .line 1161
    goto :goto_23

    .line 1162
    :cond_23
    and-int/lit8 v7, v4, -0xb

    .line 1163
    .line 1164
    :cond_24
    :goto_23
    iput v7, v3, Lcom/anagh/openliquid/internal/b2;->D:I
    :try_end_16
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_a
    .catchall {:try_start_16 .. :try_end_16} :catchall_1

    .line 1165
    .line 1166
    goto :goto_26

    .line 1167
    :cond_25
    :try_start_17
    new-instance v3, Lcom/anagh/openliquid/internal/b2;

    .line 1168
    .line 1169
    invoke-direct {v3, v12, v11}, Lcom/anagh/openliquid/internal/b2;-><init>(ILandroid/content/ComponentName;)V

    .line 1170
    .line 1171
    .line 1172
    iput v4, v3, Lcom/anagh/openliquid/internal/b2;->D:I

    .line 1173
    .line 1174
    invoke-virtual {v11}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 1175
    .line 1176
    .line 1177
    move-result-object v7

    .line 1178
    invoke-virtual {v15, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1179
    .line 1180
    .line 1181
    move-result-object v7

    .line 1182
    check-cast v7, Ljava/lang/Integer;
    :try_end_17
    .catch Ljava/lang/Exception; {:try_start_17 .. :try_end_17} :catch_19
    .catchall {:try_start_17 .. :try_end_17} :catchall_1

    .line 1183
    .line 1184
    and-int/lit8 v8, v4, 0x8

    .line 1185
    .line 1186
    if-eqz v8, :cond_26

    .line 1187
    .line 1188
    goto :goto_24

    .line 1189
    :cond_26
    if-eqz v7, :cond_27

    .line 1190
    .line 1191
    :try_start_18
    iget v8, v3, Lcom/anagh/openliquid/internal/b2;->D:I

    .line 1192
    .line 1193
    or-int/lit8 v8, v8, 0x8

    .line 1194
    .line 1195
    iput v8, v3, Lcom/anagh/openliquid/internal/b2;->D:I

    .line 1196
    .line 1197
    goto :goto_24

    .line 1198
    :cond_27
    if-nez v21, :cond_28

    .line 1199
    .line 1200
    const-string v0, "LauncherModel"

    .line 1201
    .line 1202
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1203
    .line 1204
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 1205
    .line 1206
    .line 1207
    const-string v3, "Unrestored widget removed: "

    .line 1208
    .line 1209
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1210
    .line 1211
    .line 1212
    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1213
    .line 1214
    .line 1215
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1216
    .line 1217
    .line 1218
    move-result-object v2

    .line 1219
    const/4 v3, 0x1

    .line 1220
    invoke-static {v0, v2, v3}, Lcom/anagh/openliquid/internal/Launcher;->addDumpLog(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 1221
    .line 1222
    .line 1223
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1224
    .line 1225
    .line 1226
    move-result-object v0

    .line 1227
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_18
    .catch Ljava/lang/Exception; {:try_start_18 .. :try_end_18} :catch_a
    .catchall {:try_start_18 .. :try_end_18} :catchall_1

    .line 1228
    .line 1229
    .line 1230
    move/from16 v7, v34

    .line 1231
    .line 1232
    move/from16 v9, v38

    .line 1233
    .line 1234
    move/from16 v8, v39

    .line 1235
    .line 1236
    move/from16 v11, v40

    .line 1237
    .line 1238
    const/4 v5, 0x2

    .line 1239
    goto/16 :goto_2b

    .line 1240
    .line 1241
    :cond_28
    :goto_24
    if-nez v7, :cond_29

    .line 1242
    .line 1243
    const/4 v7, 0x0

    .line 1244
    goto :goto_25

    .line 1245
    :cond_29
    :try_start_19
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 1246
    .line 1247
    .line 1248
    move-result v7

    .line 1249
    :goto_25
    iput v7, v3, Lcom/anagh/openliquid/internal/b2;->E:I

    .line 1250
    .line 1251
    :goto_26
    iput-wide v13, v3, Lcom/anagh/openliquid/internal/i1;->k:J
    :try_end_19
    .catch Ljava/lang/Exception; {:try_start_19 .. :try_end_19} :catch_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_1

    .line 1252
    .line 1253
    move/from16 v8, v39

    .line 1254
    .line 1255
    :try_start_1a
    invoke-interface {v10, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 1256
    .line 1257
    .line 1258
    move-result v7

    .line 1259
    int-to-long v11, v7

    .line 1260
    iput-wide v11, v3, Lcom/anagh/openliquid/internal/i1;->n:J
    :try_end_1a
    .catch Ljava/lang/Exception; {:try_start_1a .. :try_end_1a} :catch_18
    .catchall {:try_start_1a .. :try_end_1a} :catchall_1

    .line 1261
    .line 1262
    move/from16 v11, v40

    .line 1263
    .line 1264
    :try_start_1b
    invoke-interface {v10, v11}, Landroid/database/Cursor;->getInt(I)I

    .line 1265
    .line 1266
    .line 1267
    move-result v7

    .line 1268
    iput v7, v3, Lcom/anagh/openliquid/internal/i1;->o:I
    :try_end_1b
    .catch Ljava/lang/Exception; {:try_start_1b .. :try_end_1b} :catch_17
    .catchall {:try_start_1b .. :try_end_1b} :catchall_1

    .line 1269
    .line 1270
    move/from16 v9, v38

    .line 1271
    .line 1272
    :try_start_1c
    invoke-interface {v10, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 1273
    .line 1274
    .line 1275
    move-result v7

    .line 1276
    iput v7, v3, Lcom/anagh/openliquid/internal/i1;->p:I
    :try_end_1c
    .catch Ljava/lang/Exception; {:try_start_1c .. :try_end_1c} :catch_16
    .catchall {:try_start_1c .. :try_end_1c} :catchall_1

    .line 1277
    .line 1278
    move/from16 v12, v35

    .line 1279
    .line 1280
    :try_start_1d
    invoke-interface {v10, v12}, Landroid/database/Cursor;->getInt(I)I

    .line 1281
    .line 1282
    .line 1283
    move-result v7

    .line 1284
    iput v7, v3, Lcom/anagh/openliquid/internal/i1;->q:I
    :try_end_1d
    .catch Ljava/lang/Exception; {:try_start_1d .. :try_end_1d} :catch_15
    .catchall {:try_start_1d .. :try_end_1d} :catchall_1

    .line 1285
    .line 1286
    move/from16 v35, v12

    .line 1287
    .line 1288
    move/from16 v7, v34

    .line 1289
    .line 1290
    :try_start_1e
    invoke-interface {v10, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 1291
    .line 1292
    .line 1293
    move-result v12

    .line 1294
    iput v12, v3, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 1295
    .line 1296
    iput-object v5, v3, Lcom/anagh/openliquid/internal/i1;->A:Lcom/anagh/openliquid/internal/compat/q;
    :try_end_1e
    .catch Ljava/lang/Exception; {:try_start_1e .. :try_end_1e} :catch_14
    .catchall {:try_start_1e .. :try_end_1e} :catchall_1

    .line 1297
    .line 1298
    if-eqz v47, :cond_2a

    .line 1299
    .line 1300
    :try_start_1f
    iget v5, v3, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 1301
    .line 1302
    if-lez v5, :cond_2b

    .line 1303
    .line 1304
    if-lez v12, :cond_2b

    .line 1305
    .line 1306
    if-eqz v60, :cond_2a

    .line 1307
    .line 1308
    goto :goto_28

    .line 1309
    :cond_2a
    const/4 v5, 0x2

    .line 1310
    :goto_27
    const/16 v12, -0x64

    .line 1311
    .line 1312
    goto :goto_2a

    .line 1313
    :cond_2b
    :goto_28
    check-cast v47, Lcom/anagh/openliquid/internal/T;

    .line 1314
    .line 1315
    invoke-virtual/range {v47 .. v47}, Lcom/anagh/openliquid/internal/T;->b()I

    .line 1316
    .line 1317
    .line 1318
    move-result v5

    .line 1319
    iput v5, v3, Lcom/anagh/openliquid/internal/i1;->q:I
    :try_end_1f
    .catch Ljava/lang/Exception; {:try_start_1f .. :try_end_1f} :catch_d
    .catchall {:try_start_1f .. :try_end_1f} :catchall_1

    .line 1320
    .line 1321
    const/4 v5, 0x2

    .line 1322
    :try_start_20
    iput v5, v3, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 1323
    .line 1324
    invoke-virtual/range {v47 .. v47}, Lcom/anagh/openliquid/internal/T;->a()I

    .line 1325
    .line 1326
    .line 1327
    move-result v12

    .line 1328
    iput v12, v3, Lcom/anagh/openliquid/internal/i1;->s:I

    .line 1329
    .line 1330
    iput v5, v3, Lcom/anagh/openliquid/internal/i1;->t:I

    .line 1331
    .line 1332
    goto :goto_27

    .line 1333
    :catch_c
    move-exception v0

    .line 1334
    :goto_29
    move-object v2, v1

    .line 1335
    move/from16 v34, v7

    .line 1336
    .line 1337
    move/from16 v39, v8

    .line 1338
    .line 1339
    move-object/from16 v19, v10

    .line 1340
    .line 1341
    move/from16 v40, v11

    .line 1342
    .line 1343
    move-object v11, v15

    .line 1344
    move-object/from16 v5, v25

    .line 1345
    .line 1346
    move-object/from16 v55, v29

    .line 1347
    .line 1348
    move-object/from16 v3, v32

    .line 1349
    .line 1350
    goto/16 :goto_1d

    .line 1351
    .line 1352
    :catch_d
    move-exception v0

    .line 1353
    const/4 v5, 0x2

    .line 1354
    goto :goto_29

    .line 1355
    :goto_2a
    if-eq v2, v12, :cond_2c

    .line 1356
    .line 1357
    const/16 v12, -0x65

    .line 1358
    .line 1359
    if-eq v2, v12, :cond_2c

    .line 1360
    .line 1361
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1362
    .line 1363
    .line 1364
    move-result-object v0

    .line 1365
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_20
    .catch Ljava/lang/Exception; {:try_start_20 .. :try_end_20} :catch_c
    .catchall {:try_start_20 .. :try_end_20} :catchall_1

    .line 1366
    .line 1367
    .line 1368
    :goto_2b
    move/from16 v34, v7

    .line 1369
    .line 1370
    move/from16 v39, v8

    .line 1371
    .line 1372
    move/from16 v38, v9

    .line 1373
    .line 1374
    move/from16 v40, v11

    .line 1375
    .line 1376
    move-object/from16 v4, v41

    .line 1377
    .line 1378
    move/from16 v5, v42

    .line 1379
    .line 1380
    move/from16 v11, v46

    .line 1381
    .line 1382
    move/from16 v12, v48

    .line 1383
    .line 1384
    move/from16 v13, v49

    .line 1385
    .line 1386
    move/from16 v42, v54

    .line 1387
    .line 1388
    move/from16 v8, v57

    .line 1389
    .line 1390
    move/from16 v9, v58

    .line 1391
    .line 1392
    move-object/from16 v14, v59

    .line 1393
    .line 1394
    move-object/from16 v41, v6

    .line 1395
    .line 1396
    move-object/from16 v6, v52

    .line 1397
    .line 1398
    goto/16 :goto_5

    .line 1399
    .line 1400
    :cond_2c
    move-object v12, v6

    .line 1401
    int-to-long v5, v2

    .line 1402
    :try_start_21
    iput-wide v5, v3, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 1403
    .line 1404
    sget-object v2, Lcom/anagh/openliquid/internal/LauncherModel;->J:Ljava/util/ArrayList;
    :try_end_21
    .catch Ljava/lang/Exception; {:try_start_21 .. :try_end_21} :catch_13
    .catchall {:try_start_21 .. :try_end_21} :catchall_1

    .line 1405
    .line 1406
    move-object/from16 v5, v32

    .line 1407
    .line 1408
    :try_start_22
    invoke-virtual {v1, v5, v3, v2}, Lcom/anagh/openliquid/internal/r2;->c(Lw3/Q;Lcom/anagh/openliquid/internal/i1;Ljava/util/ArrayList;)Z

    .line 1409
    .line 1410
    .line 1411
    move-result v2
    :try_end_22
    .catch Ljava/lang/Exception; {:try_start_22 .. :try_end_22} :catch_12
    .catchall {:try_start_22 .. :try_end_22} :catchall_1

    .line 1412
    if-nez v2, :cond_2d

    .line 1413
    .line 1414
    :try_start_23
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1415
    .line 1416
    .line 1417
    move-result-object v0
    :try_end_23
    .catch Ljava/lang/Exception; {:try_start_23 .. :try_end_23} :catch_f
    .catchall {:try_start_23 .. :try_end_23} :catchall_1

    .line 1418
    move-object v6, v12

    .line 1419
    :try_start_24
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_24
    .catch Ljava/lang/Exception; {:try_start_24 .. :try_end_24} :catch_e
    .catchall {:try_start_24 .. :try_end_24} :catchall_1

    .line 1420
    .line 1421
    .line 1422
    move-object/from16 v12, v23

    .line 1423
    .line 1424
    goto/16 :goto_31

    .line 1425
    .line 1426
    :catch_e
    move-exception v0

    .line 1427
    :goto_2c
    move-object v2, v1

    .line 1428
    move-object v3, v5

    .line 1429
    move/from16 v34, v7

    .line 1430
    .line 1431
    :goto_2d
    move/from16 v39, v8

    .line 1432
    .line 1433
    move-object/from16 v19, v10

    .line 1434
    .line 1435
    move/from16 v40, v11

    .line 1436
    .line 1437
    :goto_2e
    move-object v11, v15

    .line 1438
    move-object/from16 v5, v25

    .line 1439
    .line 1440
    move-object/from16 v55, v29

    .line 1441
    .line 1442
    goto/16 :goto_1d

    .line 1443
    .line 1444
    :catch_f
    move-exception v0

    .line 1445
    move-object v6, v12

    .line 1446
    goto :goto_2c

    .line 1447
    :cond_2d
    move-object v6, v12

    .line 1448
    if-eqz v60, :cond_2e

    .line 1449
    .line 1450
    :try_start_25
    new-instance v2, Landroid/content/ContentValues;

    .line 1451
    .line 1452
    invoke-direct {v2}, Landroid/content/ContentValues;-><init>()V

    .line 1453
    .line 1454
    .line 1455
    const-string v4, "itemType"

    .line 1456
    .line 1457
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1458
    .line 1459
    .line 1460
    move-result-object v0

    .line 1461
    invoke-virtual {v2, v4, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 1462
    .line 1463
    .line 1464
    const-string v0, "appWidgetId"

    .line 1465
    .line 1466
    const/16 v45, -0x64

    .line 1467
    .line 1468
    invoke-static/range {v45 .. v45}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1469
    .line 1470
    .line 1471
    move-result-object v4

    .line 1472
    invoke-virtual {v2, v0, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 1473
    .line 1474
    .line 1475
    const-string v0, "appWidgetProvider"

    .line 1476
    .line 1477
    iget-object v4, v3, Lcom/anagh/openliquid/internal/b2;->C:Landroid/content/ComponentName;

    .line 1478
    .line 1479
    invoke-virtual {v4}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 1480
    .line 1481
    .line 1482
    move-result-object v4

    .line 1483
    invoke-virtual {v2, v0, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 1484
    .line 1485
    .line 1486
    const-string v0, "restored"

    .line 1487
    .line 1488
    const/16 v18, 0x0

    .line 1489
    .line 1490
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1491
    .line 1492
    .line 1493
    move-result-object v4

    .line 1494
    invoke-virtual {v2, v0, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 1495
    .line 1496
    .line 1497
    const-string v0, "spanX"

    .line 1498
    .line 1499
    iget v4, v3, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 1500
    .line 1501
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1502
    .line 1503
    .line 1504
    move-result-object v4

    .line 1505
    invoke-virtual {v2, v0, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 1506
    .line 1507
    .line 1508
    const-string v0, "spanY"

    .line 1509
    .line 1510
    iget v4, v3, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 1511
    .line 1512
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1513
    .line 1514
    .line 1515
    move-result-object v4

    .line 1516
    invoke-virtual {v2, v0, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 1517
    .line 1518
    .line 1519
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1520
    .line 1521
    .line 1522
    move-result-object v0
    :try_end_25
    .catch Ljava/lang/Exception; {:try_start_25 .. :try_end_25} :catch_11
    .catchall {:try_start_25 .. :try_end_25} :catchall_1

    .line 1523
    move-object/from16 v12, v23

    .line 1524
    .line 1525
    :try_start_26
    invoke-virtual {v12, v0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1526
    .line 1527
    .line 1528
    goto :goto_30

    .line 1529
    :catch_10
    move-exception v0

    .line 1530
    move-object v2, v1

    .line 1531
    move-object v3, v5

    .line 1532
    move/from16 v34, v7

    .line 1533
    .line 1534
    move/from16 v39, v8

    .line 1535
    .line 1536
    move-object/from16 v19, v10

    .line 1537
    .line 1538
    move/from16 v40, v11

    .line 1539
    .line 1540
    move-object/from16 v23, v12

    .line 1541
    .line 1542
    goto :goto_2e

    .line 1543
    :catch_11
    move-exception v0

    .line 1544
    :goto_2f
    move-object/from16 v12, v23

    .line 1545
    .line 1546
    goto :goto_2c

    .line 1547
    :cond_2e
    move-object/from16 v12, v23

    .line 1548
    .line 1549
    if-nez v50, :cond_30

    .line 1550
    .line 1551
    iget-object v0, v3, Lcom/anagh/openliquid/internal/b2;->C:Landroid/content/ComponentName;

    .line 1552
    .line 1553
    invoke-virtual {v0}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 1554
    .line 1555
    .line 1556
    move-result-object v0

    .line 1557
    move-object/from16 v2, v61

    .line 1558
    .line 1559
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1560
    .line 1561
    .line 1562
    move-result v2

    .line 1563
    if-eqz v2, :cond_2f

    .line 1564
    .line 1565
    iget v2, v3, Lcom/anagh/openliquid/internal/b2;->D:I

    .line 1566
    .line 1567
    if-eq v2, v4, :cond_30

    .line 1568
    .line 1569
    :cond_2f
    new-instance v2, Landroid/content/ContentValues;

    .line 1570
    .line 1571
    invoke-direct {v2}, Landroid/content/ContentValues;-><init>()V

    .line 1572
    .line 1573
    .line 1574
    const-string v4, "appWidgetProvider"

    .line 1575
    .line 1576
    invoke-virtual {v2, v4, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 1577
    .line 1578
    .line 1579
    const-string v0, "restored"

    .line 1580
    .line 1581
    iget v4, v3, Lcom/anagh/openliquid/internal/b2;->D:I

    .line 1582
    .line 1583
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1584
    .line 1585
    .line 1586
    move-result-object v4

    .line 1587
    invoke-virtual {v2, v0, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 1588
    .line 1589
    .line 1590
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1591
    .line 1592
    .line 1593
    move-result-object v0

    .line 1594
    invoke-virtual {v12, v0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1595
    .line 1596
    .line 1597
    :cond_30
    :goto_30
    sget-object v0, Lcom/anagh/openliquid/internal/LauncherModel;->F:Lw3/Q;

    .line 1598
    .line 1599
    iget-wide v13, v3, Lcom/anagh/openliquid/internal/i1;->k:J

    .line 1600
    .line 1601
    invoke-virtual {v0, v13, v14, v3}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 1602
    .line 1603
    .line 1604
    sget-object v0, Lcom/anagh/openliquid/internal/LauncherModel;->H:Ljava/util/ArrayList;

    .line 1605
    .line 1606
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_26
    .catch Ljava/lang/Exception; {:try_start_26 .. :try_end_26} :catch_10
    .catchall {:try_start_26 .. :try_end_26} :catchall_1

    .line 1607
    .line 1608
    .line 1609
    :goto_31
    move-object v2, v1

    .line 1610
    move-object v3, v5

    .line 1611
    move/from16 v34, v7

    .line 1612
    .line 1613
    move/from16 v39, v8

    .line 1614
    .line 1615
    move-object/from16 v19, v10

    .line 1616
    .line 1617
    move/from16 v40, v11

    .line 1618
    .line 1619
    move-object/from16 v23, v12

    .line 1620
    .line 1621
    move-object v11, v15

    .line 1622
    move-object/from16 v5, v25

    .line 1623
    .line 1624
    move-object/from16 v55, v29

    .line 1625
    .line 1626
    move-object/from16 v14, v59

    .line 1627
    .line 1628
    move-object v10, v6

    .line 1629
    goto/16 :goto_93

    .line 1630
    .line 1631
    :catch_12
    move-exception v0

    .line 1632
    move-object v6, v12

    .line 1633
    goto :goto_2f

    .line 1634
    :catch_13
    move-exception v0

    .line 1635
    move-object v6, v12

    .line 1636
    :goto_32
    move-object/from16 v12, v23

    .line 1637
    .line 1638
    move-object/from16 v5, v32

    .line 1639
    .line 1640
    goto/16 :goto_2c

    .line 1641
    .line 1642
    :catch_14
    move-exception v0

    .line 1643
    goto :goto_32

    .line 1644
    :catch_15
    move-exception v0

    .line 1645
    move/from16 v35, v12

    .line 1646
    .line 1647
    :goto_33
    move-object/from16 v12, v23

    .line 1648
    .line 1649
    move-object/from16 v5, v32

    .line 1650
    .line 1651
    move/from16 v7, v34

    .line 1652
    .line 1653
    :goto_34
    move-object v2, v1

    .line 1654
    move-object v3, v5

    .line 1655
    goto/16 :goto_2d

    .line 1656
    .line 1657
    :catch_16
    move-exception v0

    .line 1658
    goto :goto_33

    .line 1659
    :catch_17
    move-exception v0

    .line 1660
    move-object/from16 v12, v23

    .line 1661
    .line 1662
    move-object/from16 v5, v32

    .line 1663
    .line 1664
    move/from16 v7, v34

    .line 1665
    .line 1666
    move/from16 v9, v38

    .line 1667
    .line 1668
    goto :goto_34

    .line 1669
    :catch_18
    move-exception v0

    .line 1670
    move-object/from16 v12, v23

    .line 1671
    .line 1672
    move-object/from16 v5, v32

    .line 1673
    .line 1674
    move/from16 v7, v34

    .line 1675
    .line 1676
    move/from16 v9, v38

    .line 1677
    .line 1678
    move/from16 v11, v40

    .line 1679
    .line 1680
    move-object v2, v1

    .line 1681
    move-object v3, v5

    .line 1682
    move/from16 v39, v8

    .line 1683
    .line 1684
    :goto_35
    move-object/from16 v19, v10

    .line 1685
    .line 1686
    goto/16 :goto_2e

    .line 1687
    .line 1688
    :catch_19
    move-exception v0

    .line 1689
    :goto_36
    move-object/from16 v12, v23

    .line 1690
    .line 1691
    move-object/from16 v5, v32

    .line 1692
    .line 1693
    move/from16 v7, v34

    .line 1694
    .line 1695
    move/from16 v9, v38

    .line 1696
    .line 1697
    move/from16 v8, v39

    .line 1698
    .line 1699
    move/from16 v11, v40

    .line 1700
    .line 1701
    move-object v2, v1

    .line 1702
    move-object v3, v5

    .line 1703
    goto :goto_35

    .line 1704
    :catch_1a
    move-exception v0

    .line 1705
    move-object/from16 v59, v8

    .line 1706
    .line 1707
    goto :goto_36

    .line 1708
    :catch_1b
    move-exception v0

    .line 1709
    move/from16 v57, v8

    .line 1710
    .line 1711
    move/from16 v58, v9

    .line 1712
    .line 1713
    move-object/from16 v12, v23

    .line 1714
    .line 1715
    move-object/from16 v5, v32

    .line 1716
    .line 1717
    move/from16 v7, v34

    .line 1718
    .line 1719
    move/from16 v9, v38

    .line 1720
    .line 1721
    move/from16 v8, v39

    .line 1722
    .line 1723
    move/from16 v11, v40

    .line 1724
    .line 1725
    :goto_37
    move-object v2, v1

    .line 1726
    move-object v3, v5

    .line 1727
    move-object/from16 v19, v10

    .line 1728
    .line 1729
    move-object v11, v15

    .line 1730
    move-object/from16 v5, v25

    .line 1731
    .line 1732
    move-object/from16 v55, v29

    .line 1733
    .line 1734
    goto/16 :goto_14

    .line 1735
    .line 1736
    :catch_1c
    move-exception v0

    .line 1737
    move/from16 v57, v8

    .line 1738
    .line 1739
    move/from16 v58, v9

    .line 1740
    .line 1741
    :goto_38
    move-object/from16 v12, v23

    .line 1742
    .line 1743
    move-object/from16 v5, v32

    .line 1744
    .line 1745
    move/from16 v7, v34

    .line 1746
    .line 1747
    move/from16 v9, v38

    .line 1748
    .line 1749
    move/from16 v8, v39

    .line 1750
    .line 1751
    move/from16 v11, v40

    .line 1752
    .line 1753
    move-object/from16 v6, v41

    .line 1754
    .line 1755
    move-object/from16 v41, v4

    .line 1756
    .line 1757
    goto :goto_37

    .line 1758
    :catch_1d
    move-exception v0

    .line 1759
    move/from16 v57, v8

    .line 1760
    .line 1761
    move/from16 v58, v9

    .line 1762
    .line 1763
    move/from16 v54, v14

    .line 1764
    .line 1765
    goto :goto_38

    .line 1766
    :catch_1e
    move-exception v0

    .line 1767
    move-object/from16 v52, v6

    .line 1768
    .line 1769
    move/from16 v57, v8

    .line 1770
    .line 1771
    move/from16 v58, v9

    .line 1772
    .line 1773
    move-object/from16 v12, v23

    .line 1774
    .line 1775
    move/from16 v7, v34

    .line 1776
    .line 1777
    move/from16 v9, v38

    .line 1778
    .line 1779
    move/from16 v8, v39

    .line 1780
    .line 1781
    move/from16 v11, v40

    .line 1782
    .line 1783
    move-object/from16 v6, v41

    .line 1784
    .line 1785
    move/from16 v54, v42

    .line 1786
    .line 1787
    move-object/from16 v41, v4

    .line 1788
    .line 1789
    move/from16 v42, v5

    .line 1790
    .line 1791
    move-object/from16 v5, v32

    .line 1792
    .line 1793
    goto :goto_37

    .line 1794
    :catch_1f
    move-exception v0

    .line 1795
    move-object/from16 v52, v6

    .line 1796
    .line 1797
    move/from16 v57, v8

    .line 1798
    .line 1799
    move/from16 v58, v9

    .line 1800
    .line 1801
    :goto_39
    move/from16 v48, v12

    .line 1802
    .line 1803
    move/from16 v49, v13

    .line 1804
    .line 1805
    move-object/from16 v51, v14

    .line 1806
    .line 1807
    move-object/from16 v12, v23

    .line 1808
    .line 1809
    move/from16 v7, v34

    .line 1810
    .line 1811
    move/from16 v9, v38

    .line 1812
    .line 1813
    move/from16 v8, v39

    .line 1814
    .line 1815
    move/from16 v11, v40

    .line 1816
    .line 1817
    move-object/from16 v6, v41

    .line 1818
    .line 1819
    move/from16 v54, v42

    .line 1820
    .line 1821
    move-object/from16 v41, v4

    .line 1822
    .line 1823
    move/from16 v42, v5

    .line 1824
    .line 1825
    move-object/from16 v5, v32

    .line 1826
    .line 1827
    move-object v2, v1

    .line 1828
    move-object v3, v5

    .line 1829
    move-object/from16 v19, v10

    .line 1830
    .line 1831
    move-object v11, v15

    .line 1832
    move-object/from16 v5, v25

    .line 1833
    .line 1834
    move-object/from16 v55, v29

    .line 1835
    .line 1836
    goto/16 :goto_15

    .line 1837
    .line 1838
    :catch_20
    move-exception v0

    .line 1839
    move-object/from16 v52, v6

    .line 1840
    .line 1841
    move/from16 v57, v8

    .line 1842
    .line 1843
    move/from16 v58, v9

    .line 1844
    .line 1845
    move/from16 v46, v11

    .line 1846
    .line 1847
    goto :goto_39

    .line 1848
    :cond_31
    move-object/from16 v52, v6

    .line 1849
    .line 1850
    move/from16 v57, v8

    .line 1851
    .line 1852
    move v3, v9

    .line 1853
    move/from16 v46, v11

    .line 1854
    .line 1855
    move/from16 v48, v12

    .line 1856
    .line 1857
    move/from16 v49, v13

    .line 1858
    .line 1859
    move-object/from16 v51, v14

    .line 1860
    .line 1861
    move-object/from16 v12, v23

    .line 1862
    .line 1863
    move/from16 v7, v34

    .line 1864
    .line 1865
    move/from16 v9, v38

    .line 1866
    .line 1867
    move/from16 v8, v39

    .line 1868
    .line 1869
    move/from16 v11, v40

    .line 1870
    .line 1871
    move-object/from16 v6, v41

    .line 1872
    .line 1873
    move/from16 v54, v42

    .line 1874
    .line 1875
    move-object/from16 v41, v4

    .line 1876
    .line 1877
    move/from16 v42, v5

    .line 1878
    .line 1879
    move-object/from16 v5, v32

    .line 1880
    .line 1881
    :try_start_27
    invoke-interface {v10, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 1882
    .line 1883
    .line 1884
    move-result-wide v13

    .line 1885
    sget-object v4, Lcom/anagh/openliquid/internal/LauncherModel;->I:Lw3/Q;
    :try_end_27
    .catch Ljava/lang/Exception; {:try_start_27 .. :try_end_27} :catch_27
    .catchall {:try_start_27 .. :try_end_27} :catchall_1

    .line 1886
    .line 1887
    :try_start_28
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1888
    .line 1889
    .line 1890
    invoke-virtual {v4, v13, v14}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 1891
    .line 1892
    .line 1893
    move-result-object v23

    .line 1894
    check-cast v23, Lcom/anagh/openliquid/internal/P0;
    :try_end_28
    .catch Ljava/lang/Exception; {:try_start_28 .. :try_end_28} :catch_26
    .catchall {:try_start_28 .. :try_end_28} :catchall_1

    .line 1895
    .line 1896
    if-nez v23, :cond_32

    .line 1897
    .line 1898
    move/from16 v34, v7

    .line 1899
    .line 1900
    :try_start_29
    new-instance v7, Lcom/anagh/openliquid/internal/P0;

    .line 1901
    .line 1902
    invoke-direct {v7}, Lcom/anagh/openliquid/internal/P0;-><init>()V

    .line 1903
    .line 1904
    .line 1905
    invoke-virtual {v4, v13, v14, v7}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V
    :try_end_29
    .catch Ljava/lang/Exception; {:try_start_29 .. :try_end_29} :catch_21
    .catchall {:try_start_29 .. :try_end_29} :catchall_1

    .line 1906
    .line 1907
    .line 1908
    :goto_3a
    move-object/from16 v23, v15

    .line 1909
    .line 1910
    move/from16 v15, v31

    .line 1911
    .line 1912
    move-object/from16 v31, v12

    .line 1913
    .line 1914
    goto :goto_3b

    .line 1915
    :catch_21
    move-exception v0

    .line 1916
    goto/16 :goto_45

    .line 1917
    .line 1918
    :cond_32
    move/from16 v34, v7

    .line 1919
    .line 1920
    move-object/from16 v7, v23

    .line 1921
    .line 1922
    goto :goto_3a

    .line 1923
    :goto_3b
    :try_start_2a
    invoke-interface {v10, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 1924
    .line 1925
    .line 1926
    move-result-object v12

    .line 1927
    iput-object v12, v7, Lcom/anagh/openliquid/internal/i1;->y:Ljava/lang/CharSequence;

    .line 1928
    .line 1929
    iput-wide v13, v7, Lcom/anagh/openliquid/internal/i1;->k:J

    .line 1930
    .line 1931
    move-wide/from16 v38, v13

    .line 1932
    .line 1933
    int-to-long v12, v2

    .line 1934
    iput-wide v12, v7, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 1935
    .line 1936
    invoke-interface {v10, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 1937
    .line 1938
    .line 1939
    move-result v12

    .line 1940
    int-to-long v12, v12

    .line 1941
    iput-wide v12, v7, Lcom/anagh/openliquid/internal/i1;->n:J

    .line 1942
    .line 1943
    invoke-interface {v10, v11}, Landroid/database/Cursor;->getInt(I)I

    .line 1944
    .line 1945
    .line 1946
    move-result v12

    .line 1947
    iput v12, v7, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 1948
    .line 1949
    invoke-interface {v10, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 1950
    .line 1951
    .line 1952
    move-result v12

    .line 1953
    iput v12, v7, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 1954
    .line 1955
    const/4 v12, 0x1

    .line 1956
    iput v12, v7, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 1957
    .line 1958
    iput v12, v7, Lcom/anagh/openliquid/internal/i1;->r:I
    :try_end_2a
    .catch Ljava/lang/Exception; {:try_start_2a .. :try_end_2a} :catch_25
    .catchall {:try_start_2a .. :try_end_2a} :catchall_1

    .line 1959
    .line 1960
    move/from16 v12, v36

    .line 1961
    .line 1962
    :try_start_2b
    invoke-interface {v10, v12}, Landroid/database/Cursor;->getInt(I)I

    .line 1963
    .line 1964
    .line 1965
    move-result v13

    .line 1966
    iput v13, v7, Lcom/anagh/openliquid/internal/i1;->v:I

    .line 1967
    .line 1968
    sget-object v13, Lcom/anagh/openliquid/internal/LauncherModel;->J:Ljava/util/ArrayList;

    .line 1969
    .line 1970
    invoke-virtual {v1, v5, v7, v13}, Lcom/anagh/openliquid/internal/r2;->c(Lw3/Q;Lcom/anagh/openliquid/internal/i1;Ljava/util/ArrayList;)Z

    .line 1971
    .line 1972
    .line 1973
    move-result v13
    :try_end_2b
    .catch Ljava/lang/Exception; {:try_start_2b .. :try_end_2b} :catch_24
    .catchall {:try_start_2b .. :try_end_2b} :catchall_1

    .line 1974
    if-nez v13, :cond_33

    .line 1975
    .line 1976
    :try_start_2c
    invoke-static/range {v38 .. v39}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1977
    .line 1978
    .line 1979
    move-result-object v0

    .line 1980
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_2c
    .catch Ljava/lang/Exception; {:try_start_2c .. :try_end_2c} :catch_22
    .catchall {:try_start_2c .. :try_end_2c} :catchall_1

    .line 1981
    .line 1982
    .line 1983
    move-object v2, v1

    .line 1984
    move/from16 v58, v3

    .line 1985
    .line 1986
    move-object v3, v5

    .line 1987
    move/from16 v39, v8

    .line 1988
    .line 1989
    move-object/from16 v19, v10

    .line 1990
    .line 1991
    move/from16 v40, v11

    .line 1992
    .line 1993
    move/from16 v36, v12

    .line 1994
    .line 1995
    move-object/from16 v11, v23

    .line 1996
    .line 1997
    move-object/from16 v5, v25

    .line 1998
    .line 1999
    move-object/from16 v55, v29

    .line 2000
    .line 2001
    move-object/from16 v23, v31

    .line 2002
    .line 2003
    :goto_3c
    move-object v10, v6

    .line 2004
    move/from16 v31, v15

    .line 2005
    .line 2006
    goto/16 :goto_92

    .line 2007
    .line 2008
    :catch_22
    move-exception v0

    .line 2009
    move-object v2, v1

    .line 2010
    move/from16 v58, v3

    .line 2011
    .line 2012
    move-object v3, v5

    .line 2013
    move/from16 v39, v8

    .line 2014
    .line 2015
    move-object/from16 v19, v10

    .line 2016
    .line 2017
    move/from16 v40, v11

    .line 2018
    .line 2019
    move/from16 v36, v12

    .line 2020
    .line 2021
    move-object/from16 v11, v23

    .line 2022
    .line 2023
    move-object/from16 v5, v25

    .line 2024
    .line 2025
    move-object/from16 v55, v29

    .line 2026
    .line 2027
    move-object/from16 v23, v31

    .line 2028
    .line 2029
    :goto_3d
    move-object/from16 v14, v51

    .line 2030
    .line 2031
    :goto_3e
    move-object v10, v6

    .line 2032
    move/from16 v31, v15

    .line 2033
    .line 2034
    goto/16 :goto_a1

    .line 2035
    .line 2036
    :cond_33
    const/16 v13, -0x65

    .line 2037
    .line 2038
    if-eq v2, v13, :cond_34

    .line 2039
    .line 2040
    const/16 v14, -0x64

    .line 2041
    .line 2042
    if-eq v2, v14, :cond_34

    .line 2043
    .line 2044
    goto :goto_3f

    .line 2045
    :cond_34
    :try_start_2d
    sget-object v2, Lcom/anagh/openliquid/internal/LauncherModel;->G:Ljava/util/ArrayList;
    :try_end_2d
    .catch Ljava/lang/Exception; {:try_start_2d .. :try_end_2d} :catch_24
    .catchall {:try_start_2d .. :try_end_2d} :catchall_1

    .line 2046
    .line 2047
    if-eqz v2, :cond_35

    .line 2048
    .line 2049
    :try_start_2e
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 2050
    .line 2051
    .line 2052
    move-result v13

    .line 2053
    if-nez v13, :cond_35

    .line 2054
    .line 2055
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_2e
    .catch Ljava/lang/Exception; {:try_start_2e .. :try_end_2e} :catch_22
    .catchall {:try_start_2e .. :try_end_2e} :catchall_1

    .line 2056
    .line 2057
    .line 2058
    :cond_35
    :goto_3f
    if-eqz v0, :cond_36

    .line 2059
    .line 2060
    :try_start_2f
    invoke-static/range {v38 .. v39}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 2061
    .line 2062
    .line 2063
    move-result-object v0
    :try_end_2f
    .catch Ljava/lang/Exception; {:try_start_2f .. :try_end_2f} :catch_24
    .catchall {:try_start_2f .. :try_end_2f} :catchall_1

    .line 2064
    move-object/from16 v2, v22

    .line 2065
    .line 2066
    :try_start_30
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2067
    .line 2068
    .line 2069
    goto :goto_43

    .line 2070
    :catch_23
    move-exception v0

    .line 2071
    :goto_40
    move-object/from16 v22, v2

    .line 2072
    .line 2073
    :goto_41
    move/from16 v58, v3

    .line 2074
    .line 2075
    move-object v3, v5

    .line 2076
    move/from16 v39, v8

    .line 2077
    .line 2078
    move-object/from16 v19, v10

    .line 2079
    .line 2080
    move/from16 v40, v11

    .line 2081
    .line 2082
    move/from16 v36, v12

    .line 2083
    .line 2084
    :goto_42
    move-object/from16 v11, v23

    .line 2085
    .line 2086
    move-object/from16 v5, v25

    .line 2087
    .line 2088
    move-object/from16 v55, v29

    .line 2089
    .line 2090
    move-object/from16 v23, v31

    .line 2091
    .line 2092
    move-object/from16 v14, v51

    .line 2093
    .line 2094
    move-object v2, v1

    .line 2095
    goto :goto_3e

    .line 2096
    :catch_24
    move-exception v0

    .line 2097
    move-object/from16 v2, v22

    .line 2098
    .line 2099
    goto :goto_41

    .line 2100
    :cond_36
    move-object/from16 v2, v22

    .line 2101
    .line 2102
    :goto_43
    sget-object v0, Lcom/anagh/openliquid/internal/LauncherModel;->F:Lw3/Q;

    .line 2103
    .line 2104
    iget-wide v13, v7, Lcom/anagh/openliquid/internal/i1;->k:J

    .line 2105
    .line 2106
    invoke-virtual {v0, v13, v14, v7}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 2107
    .line 2108
    .line 2109
    iget-wide v13, v7, Lcom/anagh/openliquid/internal/i1;->k:J

    .line 2110
    .line 2111
    invoke-virtual {v4, v13, v14, v7}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V
    :try_end_30
    .catch Ljava/lang/Exception; {:try_start_30 .. :try_end_30} :catch_23
    .catchall {:try_start_30 .. :try_end_30} :catchall_1

    .line 2112
    .line 2113
    .line 2114
    move-object/from16 v22, v2

    .line 2115
    .line 2116
    move/from16 v58, v3

    .line 2117
    .line 2118
    move-object v3, v5

    .line 2119
    move/from16 v39, v8

    .line 2120
    .line 2121
    move-object/from16 v19, v10

    .line 2122
    .line 2123
    move/from16 v40, v11

    .line 2124
    .line 2125
    move/from16 v36, v12

    .line 2126
    .line 2127
    move-object/from16 v11, v23

    .line 2128
    .line 2129
    move-object/from16 v5, v25

    .line 2130
    .line 2131
    move-object/from16 v55, v29

    .line 2132
    .line 2133
    move-object/from16 v23, v31

    .line 2134
    .line 2135
    move-object v2, v1

    .line 2136
    goto/16 :goto_3c

    .line 2137
    .line 2138
    :catch_25
    move-exception v0

    .line 2139
    move-object/from16 v2, v22

    .line 2140
    .line 2141
    :goto_44
    move/from16 v12, v36

    .line 2142
    .line 2143
    move/from16 v58, v3

    .line 2144
    .line 2145
    move-object v3, v5

    .line 2146
    move/from16 v39, v8

    .line 2147
    .line 2148
    move-object/from16 v19, v10

    .line 2149
    .line 2150
    move/from16 v40, v11

    .line 2151
    .line 2152
    goto :goto_42

    .line 2153
    :catch_26
    move-exception v0

    .line 2154
    move/from16 v34, v7

    .line 2155
    .line 2156
    :goto_45
    move-object/from16 v23, v15

    .line 2157
    .line 2158
    move-object/from16 v2, v22

    .line 2159
    .line 2160
    move/from16 v15, v31

    .line 2161
    .line 2162
    move-object/from16 v31, v12

    .line 2163
    .line 2164
    move/from16 v12, v36

    .line 2165
    .line 2166
    goto :goto_40

    .line 2167
    :catch_27
    move-exception v0

    .line 2168
    move/from16 v34, v7

    .line 2169
    .line 2170
    move-object/from16 v23, v15

    .line 2171
    .line 2172
    move-object/from16 v2, v22

    .line 2173
    .line 2174
    move/from16 v15, v31

    .line 2175
    .line 2176
    move-object/from16 v31, v12

    .line 2177
    .line 2178
    goto :goto_44

    .line 2179
    :cond_37
    move-object/from16 v51, v14

    .line 2180
    .line 2181
    :goto_46
    move-object/from16 v3, v23

    .line 2182
    .line 2183
    move-object/from16 v23, v15

    .line 2184
    .line 2185
    move/from16 v15, v31

    .line 2186
    .line 2187
    move-object/from16 v31, v3

    .line 2188
    .line 2189
    move-object/from16 v52, v6

    .line 2190
    .line 2191
    move/from16 v57, v8

    .line 2192
    .line 2193
    move v3, v9

    .line 2194
    move/from16 v46, v11

    .line 2195
    .line 2196
    move/from16 v48, v12

    .line 2197
    .line 2198
    move/from16 v49, v13

    .line 2199
    .line 2200
    move/from16 v12, v36

    .line 2201
    .line 2202
    move/from16 v9, v38

    .line 2203
    .line 2204
    move/from16 v8, v39

    .line 2205
    .line 2206
    move/from16 v11, v40

    .line 2207
    .line 2208
    move-object/from16 v6, v41

    .line 2209
    .line 2210
    move/from16 v54, v42

    .line 2211
    .line 2212
    move-object/from16 v41, v4

    .line 2213
    .line 2214
    move/from16 v42, v5

    .line 2215
    .line 2216
    move-object/from16 v4, v22

    .line 2217
    .line 2218
    move-object/from16 v5, v32

    .line 2219
    .line 2220
    goto :goto_47

    .line 2221
    :cond_38
    move-object/from16 v51, v14

    .line 2222
    .line 2223
    const/16 v14, -0x64

    .line 2224
    .line 2225
    goto :goto_46

    .line 2226
    :goto_47
    :try_start_31
    invoke-interface {v10, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 2227
    .line 2228
    .line 2229
    move-result-wide v13
    :try_end_31
    .catch Ljava/lang/Exception; {:try_start_31 .. :try_end_31} :catch_7a
    .catchall {:try_start_31 .. :try_end_31} :catchall_1

    .line 2230
    move/from16 v22, v2

    .line 2231
    .line 2232
    move/from16 v58, v3

    .line 2233
    .line 2234
    move/from16 v2, v30

    .line 2235
    .line 2236
    :try_start_32
    invoke-interface {v10, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 2237
    .line 2238
    .line 2239
    move-result-object v3
    :try_end_32
    .catch Ljava/lang/Exception; {:try_start_32 .. :try_end_32} :catch_79
    .catchall {:try_start_32 .. :try_end_32} :catchall_1

    .line 2240
    move/from16 v30, v2

    .line 2241
    .line 2242
    move/from16 v40, v11

    .line 2243
    .line 2244
    move/from16 v36, v12

    .line 2245
    .line 2246
    move/from16 v2, v54

    .line 2247
    .line 2248
    :try_start_33
    invoke-interface {v10, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 2249
    .line 2250
    .line 2251
    move-result-wide v11
    :try_end_33
    .catch Ljava/lang/Exception; {:try_start_33 .. :try_end_33} :catch_78
    .catchall {:try_start_33 .. :try_end_33} :catchall_1

    .line 2252
    move/from16 v54, v2

    .line 2253
    .line 2254
    move-object/from16 v2, v41

    .line 2255
    .line 2256
    :try_start_34
    invoke-virtual {v2, v11, v12}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 2257
    .line 2258
    .line 2259
    move-result-object v32
    :try_end_34
    .catch Ljava/lang/Exception; {:try_start_34 .. :try_end_34} :catch_77
    .catchall {:try_start_34 .. :try_end_34} :catchall_1

    .line 2260
    move-object/from16 v41, v2

    .line 2261
    .line 2262
    :try_start_35
    move-object/from16 v2, v32

    .line 2263
    .line 2264
    check-cast v2, Lcom/anagh/openliquid/internal/compat/q;
    :try_end_35
    .catch Ljava/lang/Exception; {:try_start_35 .. :try_end_35} :catch_76
    .catchall {:try_start_35 .. :try_end_35} :catchall_1

    .line 2265
    .line 2266
    move-object/from16 v32, v5

    .line 2267
    .line 2268
    move/from16 v38, v7

    .line 2269
    .line 2270
    move/from16 v5, v57

    .line 2271
    .line 2272
    :try_start_36
    invoke-interface {v10, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 2273
    .line 2274
    .line 2275
    move-result v7
    :try_end_36
    .catch Ljava/lang/Exception; {:try_start_36 .. :try_end_36} :catch_75
    .catchall {:try_start_36 .. :try_end_36} :catchall_1

    .line 2276
    if-nez v2, :cond_39

    .line 2277
    .line 2278
    :try_start_37
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 2279
    .line 2280
    .line 2281
    move-result-object v0

    .line 2282
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_37
    .catch Ljava/lang/Exception; {:try_start_37 .. :try_end_37} :catch_28
    .catchall {:try_start_37 .. :try_end_37} :catchall_1

    .line 2283
    .line 2284
    .line 2285
    move-object v2, v1

    .line 2286
    move-object/from16 v22, v4

    .line 2287
    .line 2288
    move/from16 v57, v5

    .line 2289
    .line 2290
    move/from16 v39, v8

    .line 2291
    .line 2292
    move-object/from16 v19, v10

    .line 2293
    .line 2294
    move-object/from16 v11, v23

    .line 2295
    .line 2296
    move-object/from16 v5, v25

    .line 2297
    .line 2298
    move-object/from16 v55, v29

    .line 2299
    .line 2300
    move-object/from16 v23, v31

    .line 2301
    .line 2302
    move-object/from16 v3, v32

    .line 2303
    .line 2304
    :goto_48
    move-object v10, v6

    .line 2305
    move/from16 v31, v15

    .line 2306
    .line 2307
    goto/16 :goto_9d

    .line 2308
    .line 2309
    :catch_28
    move-exception v0

    .line 2310
    move-object v2, v1

    .line 2311
    move-object/from16 v22, v4

    .line 2312
    .line 2313
    move/from16 v57, v5

    .line 2314
    .line 2315
    move/from16 v39, v8

    .line 2316
    .line 2317
    move-object/from16 v19, v10

    .line 2318
    .line 2319
    move-object/from16 v11, v23

    .line 2320
    .line 2321
    move-object/from16 v5, v25

    .line 2322
    .line 2323
    move-object/from16 v55, v29

    .line 2324
    .line 2325
    move-object/from16 v23, v31

    .line 2326
    .line 2327
    move-object/from16 v3, v32

    .line 2328
    .line 2329
    goto/16 :goto_3d

    .line 2330
    .line 2331
    :cond_39
    move/from16 v57, v5

    .line 2332
    .line 2333
    const/4 v5, 0x0

    .line 2334
    :try_start_38
    invoke-static {v3, v5}, Landroid/content/Intent;->parseUri(Ljava/lang/String;I)Landroid/content/Intent;

    .line 2335
    .line 2336
    .line 2337
    move-result-object v39

    .line 2338
    invoke-virtual/range {v39 .. v39}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 2339
    .line 2340
    .line 2341
    move-result-object v5
    :try_end_38
    .catch Ljava/net/URISyntaxException; {:try_start_38 .. :try_end_38} :catch_74
    .catch Ljava/lang/Exception; {:try_start_38 .. :try_end_38} :catch_73
    .catchall {:try_start_38 .. :try_end_38} :catchall_1

    .line 2342
    if-eqz v5, :cond_52

    .line 2343
    .line 2344
    :try_start_39
    invoke-virtual {v5}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 2345
    .line 2346
    .line 2347
    move-result-object v47

    .line 2348
    if-eqz v47, :cond_52

    .line 2349
    .line 2350
    sget-object v47, Lcom/anagh/openliquid/internal/LauncherModel;->K:Ljava/util/Set;
    :try_end_39
    .catch Ljava/net/URISyntaxException; {:try_start_39 .. :try_end_39} :catch_5b
    .catch Ljava/lang/Exception; {:try_start_39 .. :try_end_39} :catch_5a
    .catchall {:try_start_39 .. :try_end_39} :catchall_2

    .line 2351
    .line 2352
    if-eqz v47, :cond_3b

    .line 2353
    .line 2354
    move/from16 v47, v8

    .line 2355
    .line 2356
    :try_start_3a
    invoke-static {}, Lcom/anagh/openliquid/internal/compat/q;->b()Lcom/anagh/openliquid/internal/compat/q;

    .line 2357
    .line 2358
    .line 2359
    move-result-object v8

    .line 2360
    invoke-virtual {v2, v8}, Lcom/anagh/openliquid/internal/compat/q;->equals(Ljava/lang/Object;)Z

    .line 2361
    .line 2362
    .line 2363
    move-result v8

    .line 2364
    if-eqz v8, :cond_3a

    .line 2365
    .line 2366
    sget-object v8, Lcom/anagh/openliquid/internal/LauncherModel;->K:Ljava/util/Set;
    :try_end_3a
    .catch Ljava/net/URISyntaxException; {:try_start_3a .. :try_end_3a} :catch_2c
    .catch Ljava/lang/Exception; {:try_start_3a .. :try_end_3a} :catch_2b
    .catchall {:try_start_3a .. :try_end_3a} :catchall_1

    .line 2367
    .line 2368
    move/from16 v50, v9

    .line 2369
    .line 2370
    :try_start_3b
    invoke-virtual {v5}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 2371
    .line 2372
    .line 2373
    move-result-object v9

    .line 2374
    invoke-interface {v8, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 2375
    .line 2376
    .line 2377
    move-result v8

    .line 2378
    if-eqz v8, :cond_3c

    .line 2379
    .line 2380
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 2381
    .line 2382
    .line 2383
    move-result-object v0

    .line 2384
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2385
    .line 2386
    .line 2387
    invoke-virtual {v5}, Landroid/content/ComponentName;->flattenToShortString()Ljava/lang/String;
    :try_end_3b
    .catch Ljava/net/URISyntaxException; {:try_start_3b .. :try_end_3b} :catch_2a
    .catch Ljava/lang/Exception; {:try_start_3b .. :try_end_3b} :catch_29
    .catchall {:try_start_3b .. :try_end_3b} :catchall_1

    .line 2388
    .line 2389
    .line 2390
    move-object v2, v1

    .line 2391
    move-object/from16 v22, v4

    .line 2392
    .line 2393
    move-object/from16 v19, v10

    .line 2394
    .line 2395
    move-object/from16 v11, v23

    .line 2396
    .line 2397
    move-object/from16 v5, v25

    .line 2398
    .line 2399
    move-object/from16 v55, v29

    .line 2400
    .line 2401
    move-object/from16 v23, v31

    .line 2402
    .line 2403
    move-object/from16 v3, v32

    .line 2404
    .line 2405
    move/from16 v39, v47

    .line 2406
    .line 2407
    move/from16 v9, v50

    .line 2408
    .line 2409
    goto :goto_48

    .line 2410
    :catch_29
    move-exception v0

    .line 2411
    move-object v2, v1

    .line 2412
    move-object/from16 v22, v4

    .line 2413
    .line 2414
    move-object/from16 v19, v10

    .line 2415
    .line 2416
    move-object/from16 v11, v23

    .line 2417
    .line 2418
    move-object/from16 v5, v25

    .line 2419
    .line 2420
    move-object/from16 v55, v29

    .line 2421
    .line 2422
    move-object/from16 v23, v31

    .line 2423
    .line 2424
    move-object/from16 v3, v32

    .line 2425
    .line 2426
    move/from16 v39, v47

    .line 2427
    .line 2428
    move/from16 v9, v50

    .line 2429
    .line 2430
    goto/16 :goto_3d

    .line 2431
    .line 2432
    :catch_2a
    move-object v2, v1

    .line 2433
    move-object/from16 v56, v3

    .line 2434
    .line 2435
    :goto_49
    move-object/from16 v22, v4

    .line 2436
    .line 2437
    move-object/from16 v19, v10

    .line 2438
    .line 2439
    move-object/from16 v11, v23

    .line 2440
    .line 2441
    move-object/from16 v5, v25

    .line 2442
    .line 2443
    move-object/from16 v55, v29

    .line 2444
    .line 2445
    :goto_4a
    move-object/from16 v23, v31

    .line 2446
    .line 2447
    move-object/from16 v3, v32

    .line 2448
    .line 2449
    move/from16 v39, v47

    .line 2450
    .line 2451
    move/from16 v9, v50

    .line 2452
    .line 2453
    :goto_4b
    move-object v10, v6

    .line 2454
    move/from16 v31, v15

    .line 2455
    .line 2456
    goto/16 :goto_9c

    .line 2457
    .line 2458
    :catch_2b
    move-exception v0

    .line 2459
    move/from16 v50, v9

    .line 2460
    .line 2461
    move-object v2, v1

    .line 2462
    move-object/from16 v22, v4

    .line 2463
    .line 2464
    move-object/from16 v19, v10

    .line 2465
    .line 2466
    move-object/from16 v11, v23

    .line 2467
    .line 2468
    move-object/from16 v5, v25

    .line 2469
    .line 2470
    move-object/from16 v55, v29

    .line 2471
    .line 2472
    move-object/from16 v23, v31

    .line 2473
    .line 2474
    move-object/from16 v3, v32

    .line 2475
    .line 2476
    move/from16 v39, v47

    .line 2477
    .line 2478
    goto/16 :goto_3d

    .line 2479
    .line 2480
    :catch_2c
    move-object v2, v1

    .line 2481
    move-object/from16 v56, v3

    .line 2482
    .line 2483
    move-object/from16 v22, v4

    .line 2484
    .line 2485
    move-object/from16 v19, v10

    .line 2486
    .line 2487
    move-object/from16 v11, v23

    .line 2488
    .line 2489
    move-object/from16 v5, v25

    .line 2490
    .line 2491
    move-object/from16 v55, v29

    .line 2492
    .line 2493
    move-object/from16 v23, v31

    .line 2494
    .line 2495
    move-object/from16 v3, v32

    .line 2496
    .line 2497
    move/from16 v39, v47

    .line 2498
    .line 2499
    goto :goto_4b

    .line 2500
    :cond_3a
    :goto_4c
    move/from16 v50, v9

    .line 2501
    .line 2502
    goto :goto_4d

    .line 2503
    :cond_3b
    move/from16 v47, v8

    .line 2504
    .line 2505
    goto :goto_4c

    .line 2506
    :cond_3c
    :goto_4d
    :try_start_3c
    invoke-virtual {v5}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 2507
    .line 2508
    .line 2509
    move-result-object v8
    :try_end_3c
    .catch Ljava/net/URISyntaxException; {:try_start_3c .. :try_end_3c} :catch_59
    .catch Ljava/lang/Exception; {:try_start_3c .. :try_end_3c} :catch_58
    .catchall {:try_start_3c .. :try_end_3c} :catchall_2

    .line 2510
    move-object/from16 v9, v29

    .line 2511
    .line 2512
    :try_start_3d
    invoke-virtual {v9, v11, v12}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 2513
    .line 2514
    .line 2515
    move-result-object v29

    .line 2516
    check-cast v29, Ljava/util/HashMap;
    :try_end_3d
    .catch Ljava/net/URISyntaxException; {:try_start_3d .. :try_end_3d} :catch_57
    .catch Ljava/lang/Exception; {:try_start_3d .. :try_end_3d} :catch_56
    .catchall {:try_start_3d .. :try_end_3d} :catchall_2

    .line 2517
    .line 2518
    if-nez v29, :cond_3d

    .line 2519
    .line 2520
    move/from16 v53, v15

    .line 2521
    .line 2522
    :try_start_3e
    new-instance v15, Ljava/util/HashMap;

    .line 2523
    .line 2524
    invoke-direct {v15}, Ljava/util/HashMap;-><init>()V

    .line 2525
    .line 2526
    .line 2527
    invoke-virtual {v9, v11, v12, v15}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V
    :try_end_3e
    .catch Ljava/net/URISyntaxException; {:try_start_3e .. :try_end_3e} :catch_2e
    .catch Ljava/lang/Exception; {:try_start_3e .. :try_end_3e} :catch_2d
    .catchall {:try_start_3e .. :try_end_3e} :catchall_1

    .line 2528
    .line 2529
    .line 2530
    goto :goto_55

    .line 2531
    :catch_2d
    move-exception v0

    .line 2532
    move-object v2, v1

    .line 2533
    move-object/from16 v22, v4

    .line 2534
    .line 2535
    move-object/from16 v55, v9

    .line 2536
    .line 2537
    :goto_4e
    move-object/from16 v19, v10

    .line 2538
    .line 2539
    :goto_4f
    move-object/from16 v11, v23

    .line 2540
    .line 2541
    move-object/from16 v5, v25

    .line 2542
    .line 2543
    move-object/from16 v23, v31

    .line 2544
    .line 2545
    :goto_50
    move-object/from16 v3, v32

    .line 2546
    .line 2547
    move/from16 v39, v47

    .line 2548
    .line 2549
    move/from16 v9, v50

    .line 2550
    .line 2551
    move-object/from16 v14, v51

    .line 2552
    .line 2553
    move/from16 v31, v53

    .line 2554
    .line 2555
    goto/16 :goto_15

    .line 2556
    .line 2557
    :catch_2e
    move-object v2, v1

    .line 2558
    move-object/from16 v56, v3

    .line 2559
    .line 2560
    :goto_51
    move-object/from16 v22, v4

    .line 2561
    .line 2562
    move-object/from16 v55, v9

    .line 2563
    .line 2564
    :goto_52
    move-object/from16 v19, v10

    .line 2565
    .line 2566
    :goto_53
    move-object/from16 v11, v23

    .line 2567
    .line 2568
    move-object/from16 v5, v25

    .line 2569
    .line 2570
    move-object/from16 v23, v31

    .line 2571
    .line 2572
    :goto_54
    move-object/from16 v3, v32

    .line 2573
    .line 2574
    move/from16 v39, v47

    .line 2575
    .line 2576
    move/from16 v9, v50

    .line 2577
    .line 2578
    move/from16 v31, v53

    .line 2579
    .line 2580
    move-object v10, v6

    .line 2581
    goto/16 :goto_9c

    .line 2582
    .line 2583
    :cond_3d
    move/from16 v53, v15

    .line 2584
    .line 2585
    move-object/from16 v15, v29

    .line 2586
    .line 2587
    :goto_55
    :try_start_3f
    invoke-virtual {v15, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2588
    .line 2589
    .line 2590
    move-result-object v29

    .line 2591
    check-cast v29, Ljava/lang/Boolean;
    :try_end_3f
    .catch Ljava/net/URISyntaxException; {:try_start_3f .. :try_end_3f} :catch_55
    .catch Ljava/lang/Exception; {:try_start_3f .. :try_end_3f} :catch_54
    .catchall {:try_start_3f .. :try_end_3f} :catchall_2

    .line 2592
    .line 2593
    if-nez v29, :cond_3e

    .line 2594
    .line 2595
    move-object/from16 v55, v9

    .line 2596
    .line 2597
    move-object/from16 v9, v28

    .line 2598
    .line 2599
    :try_start_40
    invoke-virtual {v9, v8, v2}, Lcom/anagh/openliquid/internal/compat/j;->f(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;)Z

    .line 2600
    .line 2601
    .line 2602
    move-result v28
    :try_end_40
    .catch Ljava/net/URISyntaxException; {:try_start_40 .. :try_end_40} :catch_31
    .catch Ljava/lang/Exception; {:try_start_40 .. :try_end_40} :catch_2f
    .catchall {:try_start_40 .. :try_end_40} :catchall_1

    .line 2603
    move-object/from16 v56, v3

    .line 2604
    .line 2605
    :try_start_41
    invoke-static/range {v28 .. v28}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2606
    .line 2607
    .line 2608
    move-result-object v3

    .line 2609
    invoke-virtual {v15, v8, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_41
    .catch Ljava/net/URISyntaxException; {:try_start_41 .. :try_end_41} :catch_30
    .catch Ljava/lang/Exception; {:try_start_41 .. :try_end_41} :catch_2f
    .catchall {:try_start_41 .. :try_end_41} :catchall_1

    .line 2610
    .line 2611
    .line 2612
    move-object/from16 v29, v3

    .line 2613
    .line 2614
    goto :goto_58

    .line 2615
    :catch_2f
    move-exception v0

    .line 2616
    move-object v2, v1

    .line 2617
    move-object/from16 v22, v4

    .line 2618
    .line 2619
    move-object/from16 v28, v9

    .line 2620
    .line 2621
    goto :goto_4e

    .line 2622
    :catch_30
    :goto_56
    move-object v2, v1

    .line 2623
    :goto_57
    move-object/from16 v22, v4

    .line 2624
    .line 2625
    move-object/from16 v28, v9

    .line 2626
    .line 2627
    goto :goto_52

    .line 2628
    :catch_31
    move-object/from16 v56, v3

    .line 2629
    .line 2630
    goto :goto_56

    .line 2631
    :cond_3e
    move-object/from16 v56, v3

    .line 2632
    .line 2633
    move-object/from16 v55, v9

    .line 2634
    .line 2635
    move-object/from16 v9, v28

    .line 2636
    .line 2637
    :goto_58
    :try_start_42
    invoke-virtual {v5}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 2638
    .line 2639
    .line 2640
    move-result-object v3
    :try_end_42
    .catch Ljava/net/URISyntaxException; {:try_start_42 .. :try_end_42} :catch_53
    .catch Ljava/lang/Exception; {:try_start_42 .. :try_end_42} :catch_52
    .catchall {:try_start_42 .. :try_end_42} :catchall_2

    .line 2641
    move-object/from16 v15, v27

    .line 2642
    .line 2643
    :try_start_43
    invoke-virtual {v15, v11, v12}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 2644
    .line 2645
    .line 2646
    move-result-object v27

    .line 2647
    check-cast v27, Ljava/util/HashMap;
    :try_end_43
    .catch Ljava/net/URISyntaxException; {:try_start_43 .. :try_end_43} :catch_51
    .catch Ljava/lang/Exception; {:try_start_43 .. :try_end_43} :catch_50
    .catchall {:try_start_43 .. :try_end_43} :catchall_2

    .line 2648
    .line 2649
    if-nez v27, :cond_3f

    .line 2650
    .line 2651
    :try_start_44
    new-instance v1, Ljava/util/HashMap;

    .line 2652
    .line 2653
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 2654
    .line 2655
    .line 2656
    invoke-virtual {v15, v11, v12, v1}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V
    :try_end_44
    .catch Ljava/net/URISyntaxException; {:try_start_44 .. :try_end_44} :catch_33
    .catch Ljava/lang/Exception; {:try_start_44 .. :try_end_44} :catch_32
    .catchall {:try_start_44 .. :try_end_44} :catchall_2

    .line 2657
    .line 2658
    .line 2659
    goto :goto_5c

    .line 2660
    :catchall_2
    move-exception v0

    .line 2661
    move-object/from16 v2, p0

    .line 2662
    .line 2663
    goto/16 :goto_4

    .line 2664
    .line 2665
    :catch_32
    move-exception v0

    .line 2666
    move-object/from16 v2, p0

    .line 2667
    .line 2668
    move-object/from16 v22, v4

    .line 2669
    .line 2670
    move-object/from16 v28, v9

    .line 2671
    .line 2672
    :goto_59
    move-object/from16 v19, v10

    .line 2673
    .line 2674
    move-object/from16 v27, v15

    .line 2675
    .line 2676
    goto/16 :goto_4f

    .line 2677
    .line 2678
    :catch_33
    :goto_5a
    move-object/from16 v2, p0

    .line 2679
    .line 2680
    move-object/from16 v22, v4

    .line 2681
    .line 2682
    move-object/from16 v28, v9

    .line 2683
    .line 2684
    :goto_5b
    move-object/from16 v19, v10

    .line 2685
    .line 2686
    move-object/from16 v27, v15

    .line 2687
    .line 2688
    goto :goto_53

    .line 2689
    :cond_3f
    move-object/from16 v1, v27

    .line 2690
    .line 2691
    :goto_5c
    :try_start_45
    invoke-virtual {v1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2692
    .line 2693
    .line 2694
    move-result-object v27

    .line 2695
    check-cast v27, Ljava/lang/Boolean;
    :try_end_45
    .catch Ljava/net/URISyntaxException; {:try_start_45 .. :try_end_45} :catch_51
    .catch Ljava/lang/Exception; {:try_start_45 .. :try_end_45} :catch_50
    .catchall {:try_start_45 .. :try_end_45} :catchall_2

    .line 2696
    .line 2697
    if-nez v27, :cond_41

    .line 2698
    .line 2699
    :try_start_46
    invoke-virtual/range {v29 .. v29}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2700
    .line 2701
    .line 2702
    move-result v27
    :try_end_46
    .catch Ljava/net/URISyntaxException; {:try_start_46 .. :try_end_46} :catch_33
    .catch Ljava/lang/Exception; {:try_start_46 .. :try_end_46} :catch_36
    .catchall {:try_start_46 .. :try_end_46} :catchall_2

    .line 2703
    if-eqz v27, :cond_40

    .line 2704
    .line 2705
    :try_start_47
    invoke-virtual {v9, v5, v2}, Lcom/anagh/openliquid/internal/compat/j;->e(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)Z

    .line 2706
    .line 2707
    .line 2708
    move-result v27
    :try_end_47
    .catch Ljava/net/URISyntaxException; {:try_start_47 .. :try_end_47} :catch_33
    .catch Ljava/lang/Exception; {:try_start_47 .. :try_end_47} :catch_32
    .catchall {:try_start_47 .. :try_end_47} :catchall_2

    .line 2709
    if-eqz v27, :cond_40

    .line 2710
    .line 2711
    const/16 v27, 0x1

    .line 2712
    .line 2713
    :goto_5d
    move-object/from16 v28, v9

    .line 2714
    .line 2715
    goto :goto_5e

    .line 2716
    :cond_40
    const/16 v27, 0x0

    .line 2717
    .line 2718
    goto :goto_5d

    .line 2719
    :goto_5e
    :try_start_48
    invoke-static/range {v27 .. v27}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2720
    .line 2721
    .line 2722
    move-result-object v9

    .line 2723
    invoke-virtual {v1, v3, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_48
    .catch Ljava/net/URISyntaxException; {:try_start_48 .. :try_end_48} :catch_35
    .catch Ljava/lang/Exception; {:try_start_48 .. :try_end_48} :catch_34
    .catchall {:try_start_48 .. :try_end_48} :catchall_2

    .line 2724
    .line 2725
    .line 2726
    move-object/from16 v27, v9

    .line 2727
    .line 2728
    goto :goto_63

    .line 2729
    :catch_34
    move-exception v0

    .line 2730
    :goto_5f
    move-object/from16 v2, p0

    .line 2731
    .line 2732
    :goto_60
    move-object/from16 v22, v4

    .line 2733
    .line 2734
    goto :goto_59

    .line 2735
    :catch_35
    :goto_61
    move-object/from16 v2, p0

    .line 2736
    .line 2737
    :goto_62
    move-object/from16 v22, v4

    .line 2738
    .line 2739
    goto :goto_5b

    .line 2740
    :catch_36
    move-exception v0

    .line 2741
    move-object/from16 v28, v9

    .line 2742
    .line 2743
    goto :goto_5f

    .line 2744
    :cond_41
    move-object/from16 v28, v9

    .line 2745
    .line 2746
    :goto_63
    :try_start_49
    invoke-virtual/range {v29 .. v29}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2747
    .line 2748
    .line 2749
    move-result v1

    .line 2750
    if-eqz v1, :cond_42

    .line 2751
    .line 2752
    move-object v1, v8

    .line 2753
    goto :goto_64

    .line 2754
    :cond_42
    const/4 v1, 0x0

    .line 2755
    :goto_64
    invoke-virtual/range {v27 .. v27}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2756
    .line 2757
    .line 2758
    move-result v3
    :try_end_49
    .catch Ljava/net/URISyntaxException; {:try_start_49 .. :try_end_49} :catch_4f
    .catch Ljava/lang/Exception; {:try_start_49 .. :try_end_49} :catch_4e
    .catchall {:try_start_49 .. :try_end_49} :catchall_2

    .line 2759
    if-eqz v3, :cond_45

    .line 2760
    .line 2761
    if-eqz v0, :cond_43

    .line 2762
    .line 2763
    :try_start_4a
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 2764
    .line 2765
    .line 2766
    move-result-object v0

    .line 2767
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_4a
    .catch Ljava/net/URISyntaxException; {:try_start_4a .. :try_end_4a} :catch_35
    .catch Ljava/lang/Exception; {:try_start_4a .. :try_end_4a} :catch_34
    .catchall {:try_start_4a .. :try_end_4a} :catchall_2

    .line 2768
    .line 2769
    .line 2770
    const/4 v0, 0x0

    .line 2771
    :cond_43
    move-object/from16 v3, v52

    .line 2772
    .line 2773
    :try_start_4b
    invoke-virtual {v3, v11, v12}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 2774
    .line 2775
    .line 2776
    move-result-object v5

    .line 2777
    check-cast v5, Ljava/lang/Boolean;

    .line 2778
    .line 2779
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2780
    .line 2781
    .line 2782
    move-result v5
    :try_end_4b
    .catch Ljava/net/URISyntaxException; {:try_start_4b .. :try_end_4b} :catch_38
    .catch Ljava/lang/Exception; {:try_start_4b .. :try_end_4b} :catch_37
    .catchall {:try_start_4b .. :try_end_4b} :catchall_2

    .line 2783
    move-object/from16 v52, v3

    .line 2784
    .line 2785
    move-wide/from16 v59, v11

    .line 2786
    .line 2787
    move-object/from16 v27, v15

    .line 2788
    .line 2789
    move-object/from16 v11, v23

    .line 2790
    .line 2791
    move-object/from16 v9, v26

    .line 2792
    .line 2793
    move-object/from16 v15, v31

    .line 2794
    .line 2795
    const/4 v3, 0x0

    .line 2796
    const/16 v18, 0x0

    .line 2797
    .line 2798
    if-eqz v5, :cond_44

    .line 2799
    .line 2800
    :goto_65
    move-object/from16 v26, v1

    .line 2801
    .line 2802
    const/4 v1, 0x0

    .line 2803
    goto/16 :goto_76

    .line 2804
    .line 2805
    :cond_44
    const/16 v43, 0x0

    .line 2806
    .line 2807
    goto :goto_65

    .line 2808
    :catch_37
    move-exception v0

    .line 2809
    move-object/from16 v2, p0

    .line 2810
    .line 2811
    move-object/from16 v52, v3

    .line 2812
    .line 2813
    goto :goto_60

    .line 2814
    :catch_38
    :goto_66
    move-object/from16 v2, p0

    .line 2815
    .line 2816
    move-object/from16 v52, v3

    .line 2817
    .line 2818
    goto :goto_62

    .line 2819
    :cond_45
    move-object/from16 v3, v52

    .line 2820
    .line 2821
    :try_start_4c
    invoke-virtual/range {v29 .. v29}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2822
    .line 2823
    .line 2824
    move-result v9
    :try_end_4c
    .catch Ljava/net/URISyntaxException; {:try_start_4c .. :try_end_4c} :catch_4d
    .catch Ljava/lang/Exception; {:try_start_4c .. :try_end_4c} :catch_4c
    .catchall {:try_start_4c .. :try_end_4c} :catchall_2

    .line 2825
    if-eqz v9, :cond_49

    .line 2826
    .line 2827
    and-int/lit8 v0, v7, 0x2

    .line 2828
    .line 2829
    if-eqz v0, :cond_47

    .line 2830
    .line 2831
    move-object/from16 v9, v26

    .line 2832
    .line 2833
    :try_start_4d
    invoke-virtual {v9, v8}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 2834
    .line 2835
    .line 2836
    move-result-object v0

    .line 2837
    if-eqz v0, :cond_46

    .line 2838
    .line 2839
    new-instance v8, Landroid/content/ContentValues;

    .line 2840
    .line 2841
    invoke-direct {v8}, Landroid/content/ContentValues;-><init>()V

    .line 2842
    .line 2843
    .line 2844
    move-object/from16 v26, v1

    .line 2845
    .line 2846
    const-string v1, "intent"
    :try_end_4d
    .catch Ljava/net/URISyntaxException; {:try_start_4d .. :try_end_4d} :catch_3e
    .catch Ljava/lang/Exception; {:try_start_4d .. :try_end_4d} :catch_3d
    .catchall {:try_start_4d .. :try_end_4d} :catchall_2

    .line 2847
    .line 2848
    move-object/from16 v52, v3

    .line 2849
    .line 2850
    move-object/from16 v27, v15

    .line 2851
    .line 2852
    const/4 v3, 0x0

    .line 2853
    :try_start_4e
    invoke-virtual {v0, v3}, Landroid/content/Intent;->toUri(I)Ljava/lang/String;

    .line 2854
    .line 2855
    .line 2856
    move-result-object v15

    .line 2857
    invoke-virtual {v8, v1, v15}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 2858
    .line 2859
    .line 2860
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 2861
    .line 2862
    .line 2863
    move-result-object v1
    :try_end_4e
    .catch Ljava/net/URISyntaxException; {:try_start_4e .. :try_end_4e} :catch_3c
    .catch Ljava/lang/Exception; {:try_start_4e .. :try_end_4e} :catch_3b
    .catchall {:try_start_4e .. :try_end_4e} :catchall_2

    .line 2864
    move-object/from16 v15, v31

    .line 2865
    .line 2866
    :try_start_4f
    invoke-virtual {v15, v1, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2867
    .line 2868
    .line 2869
    goto/16 :goto_6a

    .line 2870
    .line 2871
    :catch_39
    move-exception v0

    .line 2872
    :goto_67
    move-object/from16 v2, p0

    .line 2873
    .line 2874
    move-object/from16 v22, v4

    .line 2875
    .line 2876
    move-object/from16 v26, v9

    .line 2877
    .line 2878
    move-object/from16 v19, v10

    .line 2879
    .line 2880
    move-object/from16 v11, v23

    .line 2881
    .line 2882
    move-object/from16 v5, v25

    .line 2883
    .line 2884
    move-object/from16 v3, v32

    .line 2885
    .line 2886
    move/from16 v39, v47

    .line 2887
    .line 2888
    move/from16 v9, v50

    .line 2889
    .line 2890
    move-object/from16 v14, v51

    .line 2891
    .line 2892
    move/from16 v31, v53

    .line 2893
    .line 2894
    move-object v10, v6

    .line 2895
    move-object/from16 v23, v15

    .line 2896
    .line 2897
    goto/16 :goto_a1

    .line 2898
    .line 2899
    :catch_3a
    :goto_68
    move-object/from16 v2, p0

    .line 2900
    .line 2901
    move-object/from16 v22, v4

    .line 2902
    .line 2903
    move-object/from16 v26, v9

    .line 2904
    .line 2905
    move-object/from16 v19, v10

    .line 2906
    .line 2907
    move-object/from16 v11, v23

    .line 2908
    .line 2909
    move-object/from16 v5, v25

    .line 2910
    .line 2911
    move-object/from16 v3, v32

    .line 2912
    .line 2913
    move/from16 v39, v47

    .line 2914
    .line 2915
    move/from16 v9, v50

    .line 2916
    .line 2917
    move/from16 v31, v53

    .line 2918
    .line 2919
    move-object v10, v6

    .line 2920
    move-object/from16 v23, v15

    .line 2921
    .line 2922
    goto/16 :goto_9c

    .line 2923
    .line 2924
    :catch_3b
    move-exception v0

    .line 2925
    :goto_69
    move-object/from16 v15, v31

    .line 2926
    .line 2927
    goto :goto_67

    .line 2928
    :catch_3c
    move-object/from16 v2, p0

    .line 2929
    .line 2930
    move-object/from16 v22, v4

    .line 2931
    .line 2932
    move-object/from16 v26, v9

    .line 2933
    .line 2934
    goto/16 :goto_52

    .line 2935
    .line 2936
    :catch_3d
    move-exception v0

    .line 2937
    move-object/from16 v52, v3

    .line 2938
    .line 2939
    move-object/from16 v27, v15

    .line 2940
    .line 2941
    goto :goto_69

    .line 2942
    :catch_3e
    move-object/from16 v2, p0

    .line 2943
    .line 2944
    move-object/from16 v52, v3

    .line 2945
    .line 2946
    move-object/from16 v22, v4

    .line 2947
    .line 2948
    move-object/from16 v26, v9

    .line 2949
    .line 2950
    goto/16 :goto_5b

    .line 2951
    .line 2952
    :cond_46
    move-object/from16 v26, v1

    .line 2953
    .line 2954
    move-object/from16 v52, v3

    .line 2955
    .line 2956
    move-object/from16 v27, v15

    .line 2957
    .line 2958
    move-object/from16 v15, v31

    .line 2959
    .line 2960
    goto :goto_6a

    .line 2961
    :cond_47
    move-object/from16 v52, v3

    .line 2962
    .line 2963
    move-object/from16 v27, v15

    .line 2964
    .line 2965
    move-object/from16 v9, v26

    .line 2966
    .line 2967
    move-object/from16 v15, v31

    .line 2968
    .line 2969
    move-object/from16 v26, v1

    .line 2970
    .line 2971
    const/4 v0, 0x0

    .line 2972
    :goto_6a
    if-nez v0, :cond_48

    .line 2973
    .line 2974
    const-string v0, "LauncherModel"

    .line 2975
    .line 2976
    new-instance v1, Ljava/lang/StringBuilder;

    .line 2977
    .line 2978
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 2979
    .line 2980
    .line 2981
    const-string v2, "itemsToRemove 2 Invalid component removed: "

    .line 2982
    .line 2983
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2984
    .line 2985
    .line 2986
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 2987
    .line 2988
    .line 2989
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2990
    .line 2991
    .line 2992
    move-result-object v1

    .line 2993
    const/4 v3, 0x1

    .line 2994
    invoke-static {v0, v1, v3}, Lcom/anagh/openliquid/internal/Launcher;->addDumpLog(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 2995
    .line 2996
    .line 2997
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 2998
    .line 2999
    .line 3000
    move-result-object v0

    .line 3001
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 3002
    .line 3003
    .line 3004
    move-object/from16 v2, p0

    .line 3005
    .line 3006
    move-object/from16 v22, v4

    .line 3007
    .line 3008
    move-object/from16 v26, v9

    .line 3009
    .line 3010
    move-object/from16 v19, v10

    .line 3011
    .line 3012
    move-object/from16 v11, v23

    .line 3013
    .line 3014
    move-object/from16 v5, v25

    .line 3015
    .line 3016
    move-object/from16 v3, v32

    .line 3017
    .line 3018
    move/from16 v39, v47

    .line 3019
    .line 3020
    move/from16 v9, v50

    .line 3021
    .line 3022
    move/from16 v31, v53

    .line 3023
    .line 3024
    move-object v10, v6

    .line 3025
    move-object/from16 v23, v15

    .line 3026
    .line 3027
    goto/16 :goto_9d

    .line 3028
    .line 3029
    :cond_48
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 3030
    .line 3031
    .line 3032
    move-result-object v1

    .line 3033
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_4f
    .catch Ljava/net/URISyntaxException; {:try_start_4f .. :try_end_4f} :catch_3a
    .catch Ljava/lang/Exception; {:try_start_4f .. :try_end_4f} :catch_39
    .catchall {:try_start_4f .. :try_end_4f} :catchall_2

    .line 3034
    .line 3035
    .line 3036
    move-object/from16 v39, v0

    .line 3037
    .line 3038
    move-wide/from16 v59, v11

    .line 3039
    .line 3040
    move-object/from16 v11, v23

    .line 3041
    .line 3042
    const/4 v0, 0x0

    .line 3043
    :goto_6b
    const/4 v1, 0x0

    .line 3044
    const/4 v3, 0x0

    .line 3045
    const/16 v18, 0x0

    .line 3046
    .line 3047
    :goto_6c
    const/16 v43, 0x0

    .line 3048
    .line 3049
    goto/16 :goto_76

    .line 3050
    .line 3051
    :cond_49
    move-object/from16 v52, v3

    .line 3052
    .line 3053
    move-object/from16 v27, v15

    .line 3054
    .line 3055
    move-object/from16 v9, v26

    .line 3056
    .line 3057
    move-object/from16 v15, v31

    .line 3058
    .line 3059
    move-object/from16 v26, v1

    .line 3060
    .line 3061
    if-eqz v0, :cond_4e

    .line 3062
    .line 3063
    :try_start_50
    const-string v1, "LauncherModel"

    .line 3064
    .line 3065
    new-instance v3, Ljava/lang/StringBuilder;

    .line 3066
    .line 3067
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 3068
    .line 3069
    .line 3070
    move-wide/from16 v59, v11

    .line 3071
    .line 3072
    const-string v11, "package not yet restored: "

    .line 3073
    .line 3074
    invoke-virtual {v3, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3075
    .line 3076
    .line 3077
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 3078
    .line 3079
    .line 3080
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 3081
    .line 3082
    .line 3083
    move-result-object v3

    .line 3084
    const/4 v12, 0x1

    .line 3085
    invoke-static {v1, v3, v12}, Lcom/anagh/openliquid/internal/Launcher;->addDumpLog(Ljava/lang/String;Ljava/lang/String;Z)V
    :try_end_50
    .catch Ljava/net/URISyntaxException; {:try_start_50 .. :try_end_50} :catch_48
    .catch Ljava/lang/Exception; {:try_start_50 .. :try_end_50} :catch_47
    .catchall {:try_start_50 .. :try_end_50} :catchall_2

    .line 3086
    .line 3087
    .line 3088
    and-int/lit8 v1, v7, 0x8

    .line 3089
    .line 3090
    if-eqz v1, :cond_4a

    .line 3091
    .line 3092
    move-object/from16 v11, v23

    .line 3093
    .line 3094
    goto :goto_6b

    .line 3095
    :cond_4a
    move-object/from16 v11, v23

    .line 3096
    .line 3097
    :try_start_51
    invoke-virtual {v11, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 3098
    .line 3099
    .line 3100
    move-result v1
    :try_end_51
    .catch Ljava/net/URISyntaxException; {:try_start_51 .. :try_end_51} :catch_46
    .catch Ljava/lang/Exception; {:try_start_51 .. :try_end_51} :catch_45
    .catchall {:try_start_51 .. :try_end_51} :catchall_2

    .line 3101
    if-eqz v1, :cond_4b

    .line 3102
    .line 3103
    or-int/lit8 v7, v7, 0x8

    .line 3104
    .line 3105
    :try_start_52
    new-instance v1, Landroid/content/ContentValues;

    .line 3106
    .line 3107
    invoke-direct {v1}, Landroid/content/ContentValues;-><init>()V

    .line 3108
    .line 3109
    .line 3110
    const-string v3, "restored"

    .line 3111
    .line 3112
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 3113
    .line 3114
    .line 3115
    move-result-object v5

    .line 3116
    invoke-virtual {v1, v3, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 3117
    .line 3118
    .line 3119
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 3120
    .line 3121
    .line 3122
    move-result-object v3

    .line 3123
    invoke-virtual {v15, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_52
    .catch Ljava/net/URISyntaxException; {:try_start_52 .. :try_end_52} :catch_40
    .catch Ljava/lang/Exception; {:try_start_52 .. :try_end_52} :catch_3f
    .catchall {:try_start_52 .. :try_end_52} :catchall_2

    .line 3124
    .line 3125
    .line 3126
    goto :goto_6b

    .line 3127
    :catch_3f
    move-exception v0

    .line 3128
    :goto_6d
    move-object/from16 v2, p0

    .line 3129
    .line 3130
    move-object/from16 v22, v4

    .line 3131
    .line 3132
    move-object/from16 v26, v9

    .line 3133
    .line 3134
    :goto_6e
    move-object/from16 v19, v10

    .line 3135
    .line 3136
    move-object/from16 v23, v15

    .line 3137
    .line 3138
    move-object/from16 v5, v25

    .line 3139
    .line 3140
    goto/16 :goto_50

    .line 3141
    .line 3142
    :catch_40
    :goto_6f
    move-object/from16 v2, p0

    .line 3143
    .line 3144
    move-object/from16 v22, v4

    .line 3145
    .line 3146
    move-object/from16 v26, v9

    .line 3147
    .line 3148
    move-object/from16 v19, v10

    .line 3149
    .line 3150
    move-object/from16 v23, v15

    .line 3151
    .line 3152
    move-object/from16 v5, v25

    .line 3153
    .line 3154
    goto/16 :goto_54

    .line 3155
    .line 3156
    :cond_4b
    and-int/lit16 v0, v7, 0xf0

    .line 3157
    .line 3158
    if-eqz v0, :cond_4d

    .line 3159
    .line 3160
    :try_start_53
    invoke-static {v7}, Lcom/anagh/openliquid/internal/CommonAppTypeParser;->decodeItemTypeFromFlag(I)I

    .line 3161
    .line 3162
    .line 3163
    move-result v0

    .line 3164
    new-instance v1, Lcom/anagh/openliquid/internal/CommonAppTypeParser;
    :try_end_53
    .catch Ljava/net/URISyntaxException; {:try_start_53 .. :try_end_53} :catch_46
    .catch Ljava/lang/Exception; {:try_start_53 .. :try_end_53} :catch_45
    .catchall {:try_start_53 .. :try_end_53} :catchall_2

    .line 3165
    .line 3166
    move-object/from16 v3, v25

    .line 3167
    .line 3168
    :try_start_54
    invoke-direct {v1, v13, v14, v0, v3}, Lcom/anagh/openliquid/internal/CommonAppTypeParser;-><init>(JILandroid/content/Context;)V

    .line 3169
    .line 3170
    .line 3171
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/CommonAppTypeParser;->findDefaultApp()Z

    .line 3172
    .line 3173
    .line 3174
    move-result v0

    .line 3175
    if-eqz v0, :cond_4c

    .line 3176
    .line 3177
    iget-object v0, v1, Lcom/anagh/openliquid/internal/CommonAppTypeParser;->parsedIntent:Landroid/content/Intent;

    .line 3178
    .line 3179
    invoke-virtual {v0}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 3180
    .line 3181
    .line 3182
    iget-object v1, v1, Lcom/anagh/openliquid/internal/CommonAppTypeParser;->parsedValues:Landroid/content/ContentValues;

    .line 3183
    .line 3184
    const-string v5, "restored"
    :try_end_54
    .catch Ljava/net/URISyntaxException; {:try_start_54 .. :try_end_54} :catch_44
    .catch Ljava/lang/Exception; {:try_start_54 .. :try_end_54} :catch_43
    .catchall {:try_start_54 .. :try_end_54} :catchall_2

    .line 3185
    .line 3186
    const/16 v18, 0x0

    .line 3187
    .line 3188
    :try_start_55
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 3189
    .line 3190
    .line 3191
    move-result-object v8

    .line 3192
    invoke-virtual {v1, v5, v8}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 3193
    .line 3194
    .line 3195
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 3196
    .line 3197
    .line 3198
    move-result-object v5

    .line 3199
    invoke-virtual {v15, v5, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 3200
    .line 3201
    .line 3202
    move-object/from16 v39, v0

    .line 3203
    .line 3204
    move-object/from16 v25, v3

    .line 3205
    .line 3206
    const/4 v0, 0x0

    .line 3207
    const/4 v1, 0x1

    .line 3208
    const/4 v3, 0x0

    .line 3209
    goto/16 :goto_6c

    .line 3210
    .line 3211
    :catch_41
    move-exception v0

    .line 3212
    :goto_70
    move-object/from16 v2, p0

    .line 3213
    .line 3214
    move-object v5, v3

    .line 3215
    move-object/from16 v22, v4

    .line 3216
    .line 3217
    move-object/from16 v26, v9

    .line 3218
    .line 3219
    move-object/from16 v19, v10

    .line 3220
    .line 3221
    move-object/from16 v23, v15

    .line 3222
    .line 3223
    goto/16 :goto_50

    .line 3224
    .line 3225
    :catch_42
    :goto_71
    move-object/from16 v2, p0

    .line 3226
    .line 3227
    move-object v5, v3

    .line 3228
    move-object/from16 v22, v4

    .line 3229
    .line 3230
    move-object/from16 v26, v9

    .line 3231
    .line 3232
    move-object/from16 v19, v10

    .line 3233
    .line 3234
    move-object/from16 v23, v15

    .line 3235
    .line 3236
    goto/16 :goto_54

    .line 3237
    .line 3238
    :catch_43
    move-exception v0

    .line 3239
    :goto_72
    const/16 v18, 0x0

    .line 3240
    .line 3241
    goto :goto_70

    .line 3242
    :catch_44
    const/16 v18, 0x0

    .line 3243
    .line 3244
    goto :goto_71

    .line 3245
    :cond_4c
    const/16 v18, 0x0

    .line 3246
    .line 3247
    const-string v0, "LauncherModel"

    .line 3248
    .line 3249
    new-instance v1, Ljava/lang/StringBuilder;

    .line 3250
    .line 3251
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 3252
    .line 3253
    .line 3254
    const-string v2, "itemsToRemove 3 Unrestored package removed: "

    .line 3255
    .line 3256
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3257
    .line 3258
    .line 3259
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 3260
    .line 3261
    .line 3262
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 3263
    .line 3264
    .line 3265
    move-result-object v1

    .line 3266
    const/4 v12, 0x1

    .line 3267
    invoke-static {v0, v1, v12}, Lcom/anagh/openliquid/internal/Launcher;->addDumpLog(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 3268
    .line 3269
    .line 3270
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 3271
    .line 3272
    .line 3273
    move-result-object v0

    .line 3274
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 3275
    .line 3276
    .line 3277
    :goto_73
    move-object/from16 v2, p0

    .line 3278
    .line 3279
    move-object v5, v3

    .line 3280
    move-object/from16 v22, v4

    .line 3281
    .line 3282
    move-object/from16 v26, v9

    .line 3283
    .line 3284
    move-object/from16 v19, v10

    .line 3285
    .line 3286
    move-object/from16 v23, v15

    .line 3287
    .line 3288
    :goto_74
    move-object/from16 v3, v32

    .line 3289
    .line 3290
    move/from16 v39, v47

    .line 3291
    .line 3292
    move/from16 v9, v50

    .line 3293
    .line 3294
    move/from16 v31, v53

    .line 3295
    .line 3296
    goto/16 :goto_11

    .line 3297
    .line 3298
    :catch_45
    move-exception v0

    .line 3299
    :goto_75
    move-object/from16 v3, v25

    .line 3300
    .line 3301
    goto :goto_72

    .line 3302
    :catch_46
    const/16 v18, 0x0

    .line 3303
    .line 3304
    goto/16 :goto_6f

    .line 3305
    .line 3306
    :cond_4d
    move-object/from16 v3, v25

    .line 3307
    .line 3308
    const/16 v18, 0x0

    .line 3309
    .line 3310
    const-string v0, "LauncherModel"

    .line 3311
    .line 3312
    new-instance v1, Ljava/lang/StringBuilder;

    .line 3313
    .line 3314
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 3315
    .line 3316
    .line 3317
    const-string v2, "itemsToRemove 4 Unrestored package removed: "

    .line 3318
    .line 3319
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3320
    .line 3321
    .line 3322
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 3323
    .line 3324
    .line 3325
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 3326
    .line 3327
    .line 3328
    move-result-object v1

    .line 3329
    const/4 v12, 0x1

    .line 3330
    invoke-static {v0, v1, v12}, Lcom/anagh/openliquid/internal/Launcher;->addDumpLog(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 3331
    .line 3332
    .line 3333
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 3334
    .line 3335
    .line 3336
    move-result-object v0

    .line 3337
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_55
    .catch Ljava/net/URISyntaxException; {:try_start_55 .. :try_end_55} :catch_42
    .catch Ljava/lang/Exception; {:try_start_55 .. :try_end_55} :catch_41
    .catchall {:try_start_55 .. :try_end_55} :catchall_2

    .line 3338
    .line 3339
    .line 3340
    goto :goto_73

    .line 3341
    :catch_47
    move-exception v0

    .line 3342
    move-object/from16 v11, v23

    .line 3343
    .line 3344
    goto :goto_75

    .line 3345
    :catch_48
    const/16 v18, 0x0

    .line 3346
    .line 3347
    goto/16 :goto_68

    .line 3348
    .line 3349
    :cond_4e
    move-wide/from16 v59, v11

    .line 3350
    .line 3351
    move-object/from16 v11, v23

    .line 3352
    .line 3353
    move-object/from16 v3, v25

    .line 3354
    .line 3355
    const/16 v18, 0x0

    .line 3356
    .line 3357
    :try_start_56
    invoke-static {v9, v8}, Lw3/j0;->s(Landroid/content/pm/PackageManager;Ljava/lang/String;)Z

    .line 3358
    .line 3359
    .line 3360
    move-result v1
    :try_end_56
    .catch Ljava/net/URISyntaxException; {:try_start_56 .. :try_end_56} :catch_42
    .catch Ljava/lang/Exception; {:try_start_56 .. :try_end_56} :catch_4b
    .catchall {:try_start_56 .. :try_end_56} :catchall_2

    .line 3361
    if-eqz v1, :cond_4f

    .line 3362
    .line 3363
    move-object/from16 v25, v3

    .line 3364
    .line 3365
    const/4 v1, 0x0

    .line 3366
    const/4 v3, 0x1

    .line 3367
    const/16 v43, 0x2

    .line 3368
    .line 3369
    goto :goto_76

    .line 3370
    :cond_4f
    if-nez v16, :cond_51

    .line 3371
    .line 3372
    :try_start_57
    const-string v1, "LauncherModel"

    .line 3373
    .line 3374
    new-instance v12, Ljava/lang/StringBuilder;

    .line 3375
    .line 3376
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V
    :try_end_57
    .catch Ljava/net/URISyntaxException; {:try_start_57 .. :try_end_57} :catch_42
    .catch Ljava/lang/Exception; {:try_start_57 .. :try_end_57} :catch_49
    .catchall {:try_start_57 .. :try_end_57} :catchall_2

    .line 3377
    .line 3378
    .line 3379
    move-object/from16 v25, v3

    .line 3380
    .line 3381
    :try_start_58
    const-string v3, "Invalid package: "

    .line 3382
    .line 3383
    invoke-virtual {v12, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3384
    .line 3385
    .line 3386
    invoke-virtual {v12, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 3387
    .line 3388
    .line 3389
    const-string v3, " (check again later)"

    .line 3390
    .line 3391
    invoke-virtual {v12, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3392
    .line 3393
    .line 3394
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 3395
    .line 3396
    .line 3397
    move-result-object v3

    .line 3398
    const/4 v12, 0x1

    .line 3399
    invoke-static {v1, v3, v12}, Lcom/anagh/openliquid/internal/Launcher;->addDumpLog(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 3400
    .line 3401
    .line 3402
    sget-object v1, Lcom/anagh/openliquid/internal/LauncherModel;->L:Ljava/util/HashMap;

    .line 3403
    .line 3404
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3405
    .line 3406
    .line 3407
    move-result-object v3

    .line 3408
    check-cast v3, Ljava/util/HashSet;

    .line 3409
    .line 3410
    if-nez v3, :cond_50

    .line 3411
    .line 3412
    new-instance v3, Ljava/util/HashSet;

    .line 3413
    .line 3414
    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    .line 3415
    .line 3416
    .line 3417
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 3418
    .line 3419
    .line 3420
    :cond_50
    invoke-virtual {v3, v8}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z
    :try_end_58
    .catch Ljava/net/URISyntaxException; {:try_start_58 .. :try_end_58} :catch_40
    .catch Ljava/lang/Exception; {:try_start_58 .. :try_end_58} :catch_3f
    .catchall {:try_start_58 .. :try_end_58} :catchall_2

    .line 3421
    .line 3422
    .line 3423
    const/4 v1, 0x0

    .line 3424
    const/4 v3, 0x1

    .line 3425
    goto/16 :goto_6c

    .line 3426
    .line 3427
    :goto_76
    move v5, v3

    .line 3428
    move v3, v1

    .line 3429
    move-object/from16 v1, v26

    .line 3430
    .line 3431
    move-object/from16 v26, v9

    .line 3432
    .line 3433
    move v9, v5

    .line 3434
    move/from16 v8, v33

    .line 3435
    .line 3436
    move-object/from16 v5, v39

    .line 3437
    .line 3438
    const/4 v12, 0x1

    .line 3439
    goto/16 :goto_7e

    .line 3440
    .line 3441
    :catch_49
    move-exception v0

    .line 3442
    move-object/from16 v25, v3

    .line 3443
    .line 3444
    goto/16 :goto_6d

    .line 3445
    .line 3446
    :cond_51
    move-object/from16 v25, v3

    .line 3447
    .line 3448
    :try_start_59
    const-string v0, "LauncherModel"

    .line 3449
    .line 3450
    new-instance v1, Ljava/lang/StringBuilder;

    .line 3451
    .line 3452
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 3453
    .line 3454
    .line 3455
    const-string v2, "itemsToRemove 5 Invalid package removed: "

    .line 3456
    .line 3457
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3458
    .line 3459
    .line 3460
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 3461
    .line 3462
    .line 3463
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 3464
    .line 3465
    .line 3466
    move-result-object v1
    :try_end_59
    .catch Ljava/net/URISyntaxException; {:try_start_59 .. :try_end_59} :catch_40
    .catch Ljava/lang/Exception; {:try_start_59 .. :try_end_59} :catch_4a
    .catchall {:try_start_59 .. :try_end_59} :catchall_2

    .line 3467
    const/4 v12, 0x1

    .line 3468
    :try_start_5a
    invoke-static {v0, v1, v12}, Lcom/anagh/openliquid/internal/Launcher;->addDumpLog(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 3469
    .line 3470
    .line 3471
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 3472
    .line 3473
    .line 3474
    move-result-object v0

    .line 3475
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 3476
    .line 3477
    .line 3478
    move-object/from16 v2, p0

    .line 3479
    .line 3480
    move-object/from16 v22, v4

    .line 3481
    .line 3482
    move-object/from16 v26, v9

    .line 3483
    .line 3484
    move-object/from16 v19, v10

    .line 3485
    .line 3486
    move-object/from16 v23, v15

    .line 3487
    .line 3488
    move-object/from16 v5, v25

    .line 3489
    .line 3490
    goto/16 :goto_74

    .line 3491
    .line 3492
    :catch_4a
    move-exception v0

    .line 3493
    :goto_77
    const/4 v12, 0x1

    .line 3494
    goto/16 :goto_6d

    .line 3495
    .line 3496
    :catch_4b
    move-exception v0

    .line 3497
    move-object/from16 v25, v3

    .line 3498
    .line 3499
    goto :goto_77

    .line 3500
    :catch_4c
    move-exception v0

    .line 3501
    move-object/from16 v52, v3

    .line 3502
    .line 3503
    :goto_78
    move-object/from16 v27, v15

    .line 3504
    .line 3505
    :goto_79
    move-object/from16 v11, v23

    .line 3506
    .line 3507
    move-object/from16 v9, v26

    .line 3508
    .line 3509
    :goto_7a
    move-object/from16 v15, v31

    .line 3510
    .line 3511
    const/4 v12, 0x1

    .line 3512
    const/16 v18, 0x0

    .line 3513
    .line 3514
    move-object/from16 v2, p0

    .line 3515
    .line 3516
    move-object/from16 v22, v4

    .line 3517
    .line 3518
    goto/16 :goto_6e

    .line 3519
    .line 3520
    :catch_4d
    const/16 v18, 0x0

    .line 3521
    .line 3522
    goto/16 :goto_66

    .line 3523
    .line 3524
    :catch_4e
    move-exception v0

    .line 3525
    goto :goto_78

    .line 3526
    :catch_4f
    const/16 v18, 0x0

    .line 3527
    .line 3528
    goto/16 :goto_61

    .line 3529
    .line 3530
    :catch_50
    move-exception v0

    .line 3531
    move-object/from16 v28, v9

    .line 3532
    .line 3533
    goto :goto_78

    .line 3534
    :catch_51
    const/16 v18, 0x0

    .line 3535
    .line 3536
    goto/16 :goto_5a

    .line 3537
    .line 3538
    :catch_52
    move-exception v0

    .line 3539
    move-object/from16 v28, v9

    .line 3540
    .line 3541
    goto :goto_79

    .line 3542
    :catch_53
    const/16 v18, 0x0

    .line 3543
    .line 3544
    move-object/from16 v2, p0

    .line 3545
    .line 3546
    goto/16 :goto_57

    .line 3547
    .line 3548
    :catch_54
    move-exception v0

    .line 3549
    move-object/from16 v55, v9

    .line 3550
    .line 3551
    goto :goto_79

    .line 3552
    :catch_55
    move-object/from16 v56, v3

    .line 3553
    .line 3554
    const/16 v18, 0x0

    .line 3555
    .line 3556
    move-object/from16 v2, p0

    .line 3557
    .line 3558
    goto/16 :goto_51

    .line 3559
    .line 3560
    :catch_56
    move-exception v0

    .line 3561
    move-object/from16 v55, v9

    .line 3562
    .line 3563
    move/from16 v53, v15

    .line 3564
    .line 3565
    goto :goto_79

    .line 3566
    :catch_57
    move-object/from16 v56, v3

    .line 3567
    .line 3568
    const/16 v18, 0x0

    .line 3569
    .line 3570
    move-object/from16 v2, p0

    .line 3571
    .line 3572
    move-object/from16 v22, v4

    .line 3573
    .line 3574
    move-object/from16 v55, v9

    .line 3575
    .line 3576
    move-object/from16 v19, v10

    .line 3577
    .line 3578
    move-object/from16 v11, v23

    .line 3579
    .line 3580
    move-object/from16 v5, v25

    .line 3581
    .line 3582
    goto/16 :goto_4a

    .line 3583
    .line 3584
    :catch_58
    move-exception v0

    .line 3585
    :goto_7b
    move/from16 v53, v15

    .line 3586
    .line 3587
    move-object/from16 v11, v23

    .line 3588
    .line 3589
    move-object/from16 v9, v26

    .line 3590
    .line 3591
    move-object/from16 v55, v29

    .line 3592
    .line 3593
    goto :goto_7a

    .line 3594
    :catch_59
    move-object/from16 v56, v3

    .line 3595
    .line 3596
    const/16 v18, 0x0

    .line 3597
    .line 3598
    move-object/from16 v2, p0

    .line 3599
    .line 3600
    goto/16 :goto_49

    .line 3601
    .line 3602
    :catch_5a
    move-exception v0

    .line 3603
    move/from16 v47, v8

    .line 3604
    .line 3605
    move/from16 v50, v9

    .line 3606
    .line 3607
    goto :goto_7b

    .line 3608
    :catch_5b
    move-object/from16 v56, v3

    .line 3609
    .line 3610
    move/from16 v50, v9

    .line 3611
    .line 3612
    const/16 v18, 0x0

    .line 3613
    .line 3614
    move-object/from16 v2, p0

    .line 3615
    .line 3616
    :goto_7c
    move-object/from16 v22, v4

    .line 3617
    .line 3618
    move/from16 v39, v8

    .line 3619
    .line 3620
    move-object/from16 v19, v10

    .line 3621
    .line 3622
    move-object/from16 v11, v23

    .line 3623
    .line 3624
    move-object/from16 v5, v25

    .line 3625
    .line 3626
    move-object/from16 v55, v29

    .line 3627
    .line 3628
    move-object/from16 v23, v31

    .line 3629
    .line 3630
    move-object/from16 v3, v32

    .line 3631
    .line 3632
    goto/16 :goto_4b

    .line 3633
    .line 3634
    :cond_52
    move-object/from16 v56, v3

    .line 3635
    .line 3636
    move/from16 v47, v8

    .line 3637
    .line 3638
    move/from16 v50, v9

    .line 3639
    .line 3640
    move-wide/from16 v59, v11

    .line 3641
    .line 3642
    move/from16 v53, v15

    .line 3643
    .line 3644
    move-object/from16 v11, v23

    .line 3645
    .line 3646
    move-object/from16 v9, v26

    .line 3647
    .line 3648
    move-object/from16 v55, v29

    .line 3649
    .line 3650
    move-object/from16 v15, v31

    .line 3651
    .line 3652
    const/4 v12, 0x1

    .line 3653
    const/16 v18, 0x0

    .line 3654
    .line 3655
    if-nez v5, :cond_53

    .line 3656
    .line 3657
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 3658
    .line 3659
    .line 3660
    move-result-object v0

    .line 3661
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_5a
    .catch Ljava/net/URISyntaxException; {:try_start_5a .. :try_end_5a} :catch_40
    .catch Ljava/lang/Exception; {:try_start_5a .. :try_end_5a} :catch_3f
    .catchall {:try_start_5a .. :try_end_5a} :catchall_2

    .line 3662
    .line 3663
    .line 3664
    move-object/from16 v26, v9

    .line 3665
    .line 3666
    move/from16 v8, v33

    .line 3667
    .line 3668
    move-object/from16 v5, v39

    .line 3669
    .line 3670
    const/4 v0, 0x0

    .line 3671
    :goto_7d
    const/4 v1, 0x0

    .line 3672
    const/4 v3, 0x0

    .line 3673
    const/4 v9, 0x0

    .line 3674
    const/16 v43, 0x0

    .line 3675
    .line 3676
    goto :goto_7e

    .line 3677
    :cond_53
    move-object/from16 v26, v9

    .line 3678
    .line 3679
    move/from16 v8, v33

    .line 3680
    .line 3681
    move-object/from16 v5, v39

    .line 3682
    .line 3683
    goto :goto_7d

    .line 3684
    :goto_7e
    :try_start_5b
    invoke-interface {v10, v8}, Landroid/database/Cursor;->getInt(I)I
    :try_end_5b
    .catch Ljava/lang/Exception; {:try_start_5b .. :try_end_5b} :catch_72
    .catchall {:try_start_5b .. :try_end_5b} :catchall_2

    .line 3685
    .line 3686
    .line 3687
    if-eqz v3, :cond_55

    .line 3688
    .line 3689
    :try_start_5c
    invoke-static {}, Lcom/anagh/openliquid/internal/compat/q;->b()Lcom/anagh/openliquid/internal/compat/q;

    .line 3690
    .line 3691
    .line 3692
    move-result-object v1

    .line 3693
    invoke-virtual {v2, v1}, Lcom/anagh/openliquid/internal/compat/q;->equals(Ljava/lang/Object;)Z

    .line 3694
    .line 3695
    .line 3696
    move-result v1
    :try_end_5c
    .catch Ljava/lang/Exception; {:try_start_5c .. :try_end_5c} :catch_5f
    .catchall {:try_start_5c .. :try_end_5c} :catchall_5

    .line 3697
    if-eqz v1, :cond_54

    .line 3698
    .line 3699
    move-object/from16 v1, p0

    .line 3700
    .line 3701
    move-object v3, v4

    .line 3702
    move-object v4, v2

    .line 3703
    :try_start_5d
    iget-object v2, v1, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;
    :try_end_5d
    .catch Ljava/lang/Exception; {:try_start_5d .. :try_end_5d} :catch_5e
    .catchall {:try_start_5d .. :try_end_5d} :catchall_4

    .line 3704
    .line 3705
    move-object/from16 v7, v37

    .line 3706
    .line 3707
    :try_start_5e
    iget v9, v7, LD1/k;->d:I
    :try_end_5e
    .catch Ljava/lang/Exception; {:try_start_5e .. :try_end_5e} :catch_5d
    .catchall {:try_start_5e .. :try_end_5e} :catchall_4

    .line 3708
    .line 3709
    move-object/from16 v37, v7

    .line 3710
    .line 3711
    move v7, v9

    .line 3712
    const/4 v9, 0x0

    .line 3713
    move-object/from16 v20, v6

    .line 3714
    .line 3715
    const/4 v6, 0x0

    .line 3716
    move/from16 v62, v8

    .line 3717
    .line 3718
    move-object/from16 v19, v10

    .line 3719
    .line 3720
    move-object/from16 v23, v15

    .line 3721
    .line 3722
    move-object/from16 v10, v20

    .line 3723
    .line 3724
    move/from16 v15, v22

    .line 3725
    .line 3726
    move-object/from16 v12, v26

    .line 3727
    .line 3728
    move/from16 v63, v36

    .line 3729
    .line 3730
    move/from16 v8, v53

    .line 3731
    .line 3732
    const/16 v44, 0x4

    .line 3733
    .line 3734
    move-object/from16 v22, v3

    .line 3735
    .line 3736
    move-object v3, v5

    .line 3737
    move-object/from16 v5, v25

    .line 3738
    .line 3739
    move-object/from16 v25, v11

    .line 3740
    .line 3741
    move/from16 v11, v47

    .line 3742
    .line 3743
    :try_start_5f
    invoke-virtual/range {v2 .. v9}, Lcom/anagh/openliquid/internal/LauncherModel;->l(Landroid/content/Intent;Lcom/anagh/openliquid/internal/compat/q;Landroid/content/Context;Landroid/database/Cursor;IIZ)Lcom/anagh/openliquid/internal/W2;

    .line 3744
    .line 3745
    .line 3746
    move-result-object v2

    .line 3747
    move-object v4, v2

    .line 3748
    move-object/from16 v6, v19

    .line 3749
    .line 3750
    move-object/from16 v7, v37

    .line 3751
    .line 3752
    :goto_7f
    move-object v2, v1

    .line 3753
    goto/16 :goto_8b

    .line 3754
    .line 3755
    :catchall_3
    move-exception v0

    .line 3756
    :goto_80
    move-object v2, v1

    .line 3757
    goto/16 :goto_a8

    .line 3758
    .line 3759
    :catch_5c
    move-exception v0

    .line 3760
    :goto_81
    move-object v2, v1

    .line 3761
    :goto_82
    move/from16 v31, v8

    .line 3762
    .line 3763
    move/from16 v39, v11

    .line 3764
    .line 3765
    move-object/from16 v26, v12

    .line 3766
    .line 3767
    move-object/from16 v11, v25

    .line 3768
    .line 3769
    move-object/from16 v3, v32

    .line 3770
    .line 3771
    move/from16 v9, v50

    .line 3772
    .line 3773
    move-object/from16 v14, v51

    .line 3774
    .line 3775
    move/from16 v33, v62

    .line 3776
    .line 3777
    move/from16 v36, v63

    .line 3778
    .line 3779
    goto/16 :goto_a1

    .line 3780
    .line 3781
    :catchall_4
    move-exception v0

    .line 3782
    :goto_83
    move-object/from16 v19, v10

    .line 3783
    .line 3784
    goto :goto_80

    .line 3785
    :catch_5d
    move-exception v0

    .line 3786
    move-object/from16 v22, v3

    .line 3787
    .line 3788
    move-object/from16 v37, v7

    .line 3789
    .line 3790
    :goto_84
    move/from16 v62, v8

    .line 3791
    .line 3792
    move-object/from16 v19, v10

    .line 3793
    .line 3794
    move-object/from16 v23, v15

    .line 3795
    .line 3796
    move-object/from16 v5, v25

    .line 3797
    .line 3798
    move-object/from16 v12, v26

    .line 3799
    .line 3800
    move/from16 v63, v36

    .line 3801
    .line 3802
    move/from16 v8, v53

    .line 3803
    .line 3804
    move-object v10, v6

    .line 3805
    move-object/from16 v25, v11

    .line 3806
    .line 3807
    move/from16 v11, v47

    .line 3808
    .line 3809
    move-object v2, v1

    .line 3810
    move/from16 v31, v8

    .line 3811
    .line 3812
    move/from16 v39, v11

    .line 3813
    .line 3814
    move-object/from16 v11, v25

    .line 3815
    .line 3816
    move-object/from16 v3, v32

    .line 3817
    .line 3818
    move/from16 v9, v50

    .line 3819
    .line 3820
    move-object/from16 v14, v51

    .line 3821
    .line 3822
    move/from16 v33, v62

    .line 3823
    .line 3824
    goto/16 :goto_a1

    .line 3825
    .line 3826
    :catch_5e
    move-exception v0

    .line 3827
    move-object/from16 v22, v3

    .line 3828
    .line 3829
    goto :goto_84

    .line 3830
    :cond_54
    move-object/from16 v1, p0

    .line 3831
    .line 3832
    move-object/from16 v22, v4

    .line 3833
    .line 3834
    move/from16 v62, v8

    .line 3835
    .line 3836
    move-object/from16 v19, v10

    .line 3837
    .line 3838
    move-object/from16 v23, v15

    .line 3839
    .line 3840
    move-object/from16 v5, v25

    .line 3841
    .line 3842
    move-object/from16 v12, v26

    .line 3843
    .line 3844
    move/from16 v63, v36

    .line 3845
    .line 3846
    move/from16 v8, v53

    .line 3847
    .line 3848
    move-object v10, v6

    .line 3849
    move-object/from16 v25, v11

    .line 3850
    .line 3851
    move/from16 v11, v47

    .line 3852
    .line 3853
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 3854
    .line 3855
    .line 3856
    move-result-object v0

    .line 3857
    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_5f
    .catch Ljava/lang/Exception; {:try_start_5f .. :try_end_5f} :catch_5c
    .catchall {:try_start_5f .. :try_end_5f} :catchall_3

    .line 3858
    .line 3859
    .line 3860
    move-object v2, v1

    .line 3861
    :goto_85
    move/from16 v31, v8

    .line 3862
    .line 3863
    move/from16 v39, v11

    .line 3864
    .line 3865
    move-object/from16 v26, v12

    .line 3866
    .line 3867
    move-object/from16 v11, v25

    .line 3868
    .line 3869
    move-object/from16 v3, v32

    .line 3870
    .line 3871
    move/from16 v9, v50

    .line 3872
    .line 3873
    move/from16 v33, v62

    .line 3874
    .line 3875
    move/from16 v36, v63

    .line 3876
    .line 3877
    goto/16 :goto_9d

    .line 3878
    .line 3879
    :catchall_5
    move-exception v0

    .line 3880
    move-object/from16 v1, p0

    .line 3881
    .line 3882
    goto :goto_83

    .line 3883
    :catch_5f
    move-exception v0

    .line 3884
    move-object/from16 v1, p0

    .line 3885
    .line 3886
    move-object/from16 v22, v4

    .line 3887
    .line 3888
    goto :goto_84

    .line 3889
    :cond_55
    move-object v3, v5

    .line 3890
    move/from16 v62, v8

    .line 3891
    .line 3892
    move-object/from16 v19, v10

    .line 3893
    .line 3894
    move-object/from16 v23, v15

    .line 3895
    .line 3896
    move/from16 v15, v22

    .line 3897
    .line 3898
    move-object/from16 v5, v25

    .line 3899
    .line 3900
    move-object/from16 v12, v26

    .line 3901
    .line 3902
    move/from16 v63, v36

    .line 3903
    .line 3904
    move/from16 v8, v53

    .line 3905
    .line 3906
    const/16 v44, 0x4

    .line 3907
    .line 3908
    move-object/from16 v22, v4

    .line 3909
    .line 3910
    move-object v10, v6

    .line 3911
    move-object/from16 v25, v11

    .line 3912
    .line 3913
    move/from16 v11, v47

    .line 3914
    .line 3915
    move-object v4, v2

    .line 3916
    if-eqz v0, :cond_57

    .line 3917
    .line 3918
    :try_start_60
    invoke-static {}, Lcom/anagh/openliquid/internal/compat/q;->b()Lcom/anagh/openliquid/internal/compat/q;

    .line 3919
    .line 3920
    .line 3921
    move-result-object v1

    .line 3922
    invoke-virtual {v4, v1}, Lcom/anagh/openliquid/internal/compat/q;->equals(Ljava/lang/Object;)Z

    .line 3923
    .line 3924
    .line 3925
    move-result v1

    .line 3926
    if-eqz v1, :cond_56

    .line 3927
    .line 3928
    const-string v1, "LauncherModel"

    .line 3929
    .line 3930
    const-string v4, "constructing info for partially restored package"

    .line 3931
    .line 3932
    const/4 v6, 0x1

    .line 3933
    invoke-static {v1, v4, v6}, Lcom/anagh/openliquid/internal/Launcher;->addDumpLog(Ljava/lang/String;Ljava/lang/String;Z)V
    :try_end_60
    .catch Ljava/lang/Exception; {:try_start_60 .. :try_end_60} :catch_63
    .catchall {:try_start_60 .. :try_end_60} :catchall_8

    .line 3934
    .line 3935
    .line 3936
    move-object/from16 v1, p0

    .line 3937
    .line 3938
    :try_start_61
    iget-object v2, v1, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;
    :try_end_61
    .catch Ljava/lang/Exception; {:try_start_61 .. :try_end_61} :catch_62
    .catchall {:try_start_61 .. :try_end_61} :catchall_7

    .line 3939
    .line 3940
    move-object v9, v5

    .line 3941
    move v6, v7

    .line 3942
    move v4, v8

    .line 3943
    move-object/from16 v8, v37

    .line 3944
    .line 3945
    move/from16 v7, v38

    .line 3946
    .line 3947
    move-object v5, v3

    .line 3948
    move-object/from16 v3, v19

    .line 3949
    .line 3950
    :try_start_62
    invoke-virtual/range {v2 .. v9}, Lcom/anagh/openliquid/internal/LauncherModel;->o(Landroid/database/Cursor;ILandroid/content/Intent;IILD1/k;Landroid/content/Context;)Lcom/anagh/openliquid/internal/W2;

    .line 3951
    .line 3952
    .line 3953
    move-result-object v2
    :try_end_62
    .catch Ljava/lang/Exception; {:try_start_62 .. :try_end_62} :catch_61
    .catchall {:try_start_62 .. :try_end_62} :catchall_6

    .line 3954
    move-object v7, v5

    .line 3955
    move-object v6, v8

    .line 3956
    move-object v5, v9

    .line 3957
    move v8, v4

    .line 3958
    :try_start_63
    iget-object v4, v1, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 3959
    .line 3960
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3961
    .line 3962
    .line 3963
    invoke-static {v3, v5, v7}, Lcom/anagh/openliquid/internal/LauncherModel;->p(Landroid/database/Cursor;Landroid/content/Context;Landroid/content/Intent;)Landroid/content/Intent;

    .line 3964
    .line 3965
    .line 3966
    move-result-object v4

    .line 3967
    move-object v7, v6

    .line 3968
    move-object v6, v3

    .line 3969
    move-object v3, v4

    .line 3970
    move-object v4, v2

    .line 3971
    goto/16 :goto_7f

    .line 3972
    .line 3973
    :goto_86
    move-object v2, v1

    .line 3974
    move-object/from16 v19, v3

    .line 3975
    .line 3976
    goto/16 :goto_a8

    .line 3977
    .line 3978
    :goto_87
    move-object v2, v1

    .line 3979
    move-object/from16 v19, v3

    .line 3980
    .line 3981
    move-object/from16 v37, v6

    .line 3982
    .line 3983
    goto/16 :goto_82

    .line 3984
    .line 3985
    :catchall_6
    move-exception v0

    .line 3986
    goto :goto_86

    .line 3987
    :catch_60
    move-exception v0

    .line 3988
    goto :goto_87

    .line 3989
    :catch_61
    move-exception v0

    .line 3990
    move-object v6, v8

    .line 3991
    move-object v5, v9

    .line 3992
    move v8, v4

    .line 3993
    goto :goto_87

    .line 3994
    :catchall_7
    move-exception v0

    .line 3995
    :goto_88
    move-object/from16 v3, v19

    .line 3996
    .line 3997
    goto/16 :goto_80

    .line 3998
    .line 3999
    :catch_62
    move-exception v0

    .line 4000
    :goto_89
    move-object/from16 v3, v19

    .line 4001
    .line 4002
    move-object/from16 v6, v37

    .line 4003
    .line 4004
    goto/16 :goto_81

    .line 4005
    .line 4006
    :catchall_8
    move-exception v0

    .line 4007
    move-object/from16 v1, p0

    .line 4008
    .line 4009
    goto :goto_88

    .line 4010
    :catch_63
    move-exception v0

    .line 4011
    move-object/from16 v1, p0

    .line 4012
    .line 4013
    goto :goto_89

    .line 4014
    :cond_56
    move-object/from16 v1, p0

    .line 4015
    .line 4016
    move-object/from16 v3, v19

    .line 4017
    .line 4018
    move-object/from16 v6, v37

    .line 4019
    .line 4020
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4021
    .line 4022
    .line 4023
    move-result-object v0

    .line 4024
    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_63
    .catch Ljava/lang/Exception; {:try_start_63 .. :try_end_63} :catch_60
    .catchall {:try_start_63 .. :try_end_63} :catchall_6

    .line 4025
    .line 4026
    .line 4027
    move-object v2, v1

    .line 4028
    move-object/from16 v19, v3

    .line 4029
    .line 4030
    move-object/from16 v37, v6

    .line 4031
    .line 4032
    goto/16 :goto_85

    .line 4033
    .line 4034
    :cond_57
    move-object v7, v3

    .line 4035
    move-object/from16 v3, v19

    .line 4036
    .line 4037
    move-object/from16 v6, v37

    .line 4038
    .line 4039
    if-nez v38, :cond_58

    .line 4040
    .line 4041
    move-object/from16 v19, v3

    .line 4042
    .line 4043
    move-object/from16 v3, p0

    .line 4044
    .line 4045
    :try_start_64
    iget-object v2, v3, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 4046
    .line 4047
    move-object v3, v7

    .line 4048
    iget v7, v6, LD1/k;->d:I
    :try_end_64
    .catch Ljava/lang/Exception; {:try_start_64 .. :try_end_64} :catch_65
    .catchall {:try_start_64 .. :try_end_64} :catchall_a

    .line 4049
    .line 4050
    move-object/from16 v37, v6

    .line 4051
    .line 4052
    move-object/from16 v6, v19

    .line 4053
    .line 4054
    :try_start_65
    invoke-virtual/range {v2 .. v9}, Lcom/anagh/openliquid/internal/LauncherModel;->l(Landroid/content/Intent;Lcom/anagh/openliquid/internal/compat/q;Landroid/content/Context;Landroid/database/Cursor;IIZ)Lcom/anagh/openliquid/internal/W2;

    .line 4055
    .line 4056
    .line 4057
    move-result-object v2
    :try_end_65
    .catch Ljava/lang/Exception; {:try_start_65 .. :try_end_65} :catch_64
    .catchall {:try_start_65 .. :try_end_65} :catchall_9

    .line 4058
    move-object v4, v2

    .line 4059
    move-object/from16 v7, v37

    .line 4060
    .line 4061
    move-object/from16 v2, p0

    .line 4062
    .line 4063
    goto/16 :goto_8b

    .line 4064
    .line 4065
    :catchall_9
    move-exception v0

    .line 4066
    move-object/from16 v2, p0

    .line 4067
    .line 4068
    :goto_8a
    move-object/from16 v19, v6

    .line 4069
    .line 4070
    goto/16 :goto_a8

    .line 4071
    .line 4072
    :catch_64
    move-exception v0

    .line 4073
    move-object/from16 v2, p0

    .line 4074
    .line 4075
    move-object/from16 v19, v6

    .line 4076
    .line 4077
    goto/16 :goto_82

    .line 4078
    .line 4079
    :catchall_a
    move-exception v0

    .line 4080
    move-object/from16 v6, v19

    .line 4081
    .line 4082
    move-object/from16 v2, p0

    .line 4083
    .line 4084
    goto/16 :goto_a8

    .line 4085
    .line 4086
    :catch_65
    move-exception v0

    .line 4087
    move-object/from16 v37, v6

    .line 4088
    .line 4089
    move-object/from16 v6, v19

    .line 4090
    .line 4091
    move-object/from16 v2, p0

    .line 4092
    .line 4093
    goto/16 :goto_82

    .line 4094
    .line 4095
    :cond_58
    move-object v2, v6

    .line 4096
    move-object v6, v3

    .line 4097
    move-object v3, v7

    .line 4098
    move-object v7, v2

    .line 4099
    move-object/from16 v2, p0

    .line 4100
    .line 4101
    :try_start_66
    iget-object v4, v2, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 4102
    .line 4103
    invoke-virtual {v4, v6, v5, v8, v7}, Lcom/anagh/openliquid/internal/LauncherModel;->q(Landroid/database/Cursor;Landroid/content/Context;ILD1/k;)Lcom/anagh/openliquid/internal/W2;

    .line 4104
    .line 4105
    .line 4106
    move-result-object v4

    .line 4107
    invoke-static {v12, v1}, Lw3/j0;->u(Landroid/content/pm/PackageManager;Ljava/lang/String;)Z

    .line 4108
    .line 4109
    .line 4110
    move-result v1

    .line 4111
    if-eqz v1, :cond_59

    .line 4112
    .line 4113
    or-int/lit8 v43, v43, 0x4

    .line 4114
    .line 4115
    :cond_59
    invoke-virtual {v3}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 4116
    .line 4117
    .line 4118
    move-result-object v1
    :try_end_66
    .catch Ljava/lang/Exception; {:try_start_66 .. :try_end_66} :catch_71
    .catchall {:try_start_66 .. :try_end_66} :catchall_b

    .line 4119
    if-eqz v1, :cond_5a

    .line 4120
    .line 4121
    :try_start_67
    invoke-virtual {v3}, Landroid/content/Intent;->getCategories()Ljava/util/Set;

    .line 4122
    .line 4123
    .line 4124
    move-result-object v1

    .line 4125
    if-eqz v1, :cond_5a

    .line 4126
    .line 4127
    invoke-virtual {v3}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 4128
    .line 4129
    .line 4130
    move-result-object v1

    .line 4131
    const-string v9, "android.intent.action.MAIN"

    .line 4132
    .line 4133
    invoke-virtual {v1, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4134
    .line 4135
    .line 4136
    move-result v1

    .line 4137
    if-eqz v1, :cond_5a

    .line 4138
    .line 4139
    invoke-virtual {v3}, Landroid/content/Intent;->getCategories()Ljava/util/Set;

    .line 4140
    .line 4141
    .line 4142
    move-result-object v1

    .line 4143
    const-string v9, "android.intent.category.LAUNCHER"

    .line 4144
    .line 4145
    invoke-interface {v1, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 4146
    .line 4147
    .line 4148
    move-result v1

    .line 4149
    if-eqz v1, :cond_5a

    .line 4150
    .line 4151
    const/high16 v1, 0x10200000

    .line 4152
    .line 4153
    invoke-virtual {v3, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;
    :try_end_67
    .catch Ljava/lang/Exception; {:try_start_67 .. :try_end_67} :catch_66
    .catchall {:try_start_67 .. :try_end_67} :catchall_b

    .line 4154
    .line 4155
    .line 4156
    goto :goto_8b

    .line 4157
    :catchall_b
    move-exception v0

    .line 4158
    goto :goto_8a

    .line 4159
    :catch_66
    move-exception v0

    .line 4160
    move-object/from16 v19, v6

    .line 4161
    .line 4162
    move-object/from16 v37, v7

    .line 4163
    .line 4164
    goto/16 :goto_82

    .line 4165
    .line 4166
    :cond_5a
    :goto_8b
    if-eqz v4, :cond_63

    .line 4167
    .line 4168
    :try_start_68
    iput-wide v13, v4, Lcom/anagh/openliquid/internal/i1;->k:J

    .line 4169
    .line 4170
    iput-object v3, v4, Lcom/anagh/openliquid/internal/W2;->B:Landroid/content/Intent;
    :try_end_68
    .catch Ljava/lang/Exception; {:try_start_68 .. :try_end_68} :catch_71
    .catchall {:try_start_68 .. :try_end_68} :catchall_b

    .line 4171
    .line 4172
    move-object/from16 v37, v7

    .line 4173
    .line 4174
    move/from16 v31, v8

    .line 4175
    .line 4176
    int-to-long v7, v15

    .line 4177
    :try_start_69
    iput-wide v7, v4, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 4178
    .line 4179
    invoke-interface {v6, v11}, Landroid/database/Cursor;->getInt(I)I

    .line 4180
    .line 4181
    .line 4182
    move-result v1
    :try_end_69
    .catch Ljava/lang/Exception; {:try_start_69 .. :try_end_69} :catch_70
    .catchall {:try_start_69 .. :try_end_69} :catchall_b

    .line 4183
    move/from16 v39, v11

    .line 4184
    .line 4185
    move-object/from16 v26, v12

    .line 4186
    .line 4187
    int-to-long v11, v1

    .line 4188
    :try_start_6a
    iput-wide v11, v4, Lcom/anagh/openliquid/internal/i1;->n:J
    :try_end_6a
    .catch Ljava/lang/Exception; {:try_start_6a .. :try_end_6a} :catch_6f
    .catchall {:try_start_6a .. :try_end_6a} :catchall_b

    .line 4189
    .line 4190
    move/from16 v11, v40

    .line 4191
    .line 4192
    :try_start_6b
    invoke-interface {v6, v11}, Landroid/database/Cursor;->getInt(I)I

    .line 4193
    .line 4194
    .line 4195
    move-result v1

    .line 4196
    iput v1, v4, Lcom/anagh/openliquid/internal/i1;->o:I
    :try_end_6b
    .catch Ljava/lang/Exception; {:try_start_6b .. :try_end_6b} :catch_6e
    .catchall {:try_start_6b .. :try_end_6b} :catchall_b

    .line 4197
    .line 4198
    move/from16 v9, v50

    .line 4199
    .line 4200
    :try_start_6c
    invoke-interface {v6, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 4201
    .line 4202
    .line 4203
    move-result v1

    .line 4204
    iput v1, v4, Lcom/anagh/openliquid/internal/i1;->p:I
    :try_end_6c
    .catch Ljava/lang/Exception; {:try_start_6c .. :try_end_6c} :catch_6d
    .catchall {:try_start_6c .. :try_end_6c} :catchall_b

    .line 4205
    .line 4206
    move/from16 v1, v62

    .line 4207
    .line 4208
    :try_start_6d
    invoke-interface {v6, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 4209
    .line 4210
    .line 4211
    move-result v12

    .line 4212
    iput v12, v4, Lcom/anagh/openliquid/internal/i1;->u:I
    :try_end_6d
    .catch Ljava/lang/Exception; {:try_start_6d .. :try_end_6d} :catch_6c
    .catchall {:try_start_6d .. :try_end_6d} :catchall_b

    .line 4213
    .line 4214
    move/from16 v33, v1

    .line 4215
    .line 4216
    move/from16 v12, v63

    .line 4217
    .line 4218
    :try_start_6e
    invoke-interface {v6, v12}, Landroid/database/Cursor;->getInt(I)I

    .line 4219
    .line 4220
    .line 4221
    move-result v1

    .line 4222
    iput v1, v4, Lcom/anagh/openliquid/internal/i1;->v:I

    .line 4223
    .line 4224
    const/4 v1, 0x1

    .line 4225
    iput v1, v4, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 4226
    .line 4227
    iput v1, v4, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 4228
    .line 4229
    iget-object v1, v4, Lcom/anagh/openliquid/internal/W2;->B:Landroid/content/Intent;
    :try_end_6e
    .catch Ljava/lang/Exception; {:try_start_6e .. :try_end_6e} :catch_6b
    .catchall {:try_start_6e .. :try_end_6e} :catchall_b

    .line 4230
    .line 4231
    move-object/from16 v19, v6

    .line 4232
    .line 4233
    :try_start_6f
    const-string v6, "profile"
    :try_end_6f
    .catch Ljava/lang/Exception; {:try_start_6f .. :try_end_6f} :catch_6a
    .catchall {:try_start_6f .. :try_end_6f} :catchall_c

    .line 4234
    .line 4235
    move/from16 v40, v11

    .line 4236
    .line 4237
    move/from16 v36, v12

    .line 4238
    .line 4239
    move-wide/from16 v11, v59

    .line 4240
    .line 4241
    :try_start_70
    invoke-virtual {v1, v6, v11, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 4242
    .line 4243
    .line 4244
    iget-object v1, v4, Lcom/anagh/openliquid/internal/W2;->L:Landroid/content/Intent;

    .line 4245
    .line 4246
    if-eqz v1, :cond_5b

    .line 4247
    .line 4248
    const-string v6, "profile"

    .line 4249
    .line 4250
    invoke-virtual {v1, v6, v11, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 4251
    .line 4252
    .line 4253
    goto :goto_8e

    .line 4254
    :catchall_c
    move-exception v0

    .line 4255
    goto/16 :goto_a8

    .line 4256
    .line 4257
    :catch_67
    move-exception v0

    .line 4258
    :goto_8c
    move-object/from16 v11, v25

    .line 4259
    .line 4260
    move-object/from16 v3, v32

    .line 4261
    .line 4262
    :goto_8d
    move-object/from16 v14, v51

    .line 4263
    .line 4264
    goto/16 :goto_a1

    .line 4265
    .line 4266
    :cond_5b
    :goto_8e
    iget v1, v4, Lcom/anagh/openliquid/internal/W2;->H:I

    .line 4267
    .line 4268
    or-int v1, v1, v43

    .line 4269
    .line 4270
    iput v1, v4, Lcom/anagh/openliquid/internal/W2;->H:I

    .line 4271
    .line 4272
    if-eqz v21, :cond_5c

    .line 4273
    .line 4274
    invoke-static {v5, v3}, Lcom/anagh/openliquid/internal/f3;->B(Landroid/content/Context;Landroid/content/Intent;)Z

    .line 4275
    .line 4276
    .line 4277
    move-result v1

    .line 4278
    if-nez v1, :cond_5c

    .line 4279
    .line 4280
    iget v1, v4, Lcom/anagh/openliquid/internal/W2;->H:I

    .line 4281
    .line 4282
    const/16 v20, 0x1

    .line 4283
    .line 4284
    or-int/lit8 v1, v1, 0x1

    .line 4285
    .line 4286
    iput v1, v4, Lcom/anagh/openliquid/internal/W2;->H:I

    .line 4287
    .line 4288
    :cond_5c
    sget-object v1, Lcom/anagh/openliquid/internal/LauncherModel;->J:Ljava/util/ArrayList;
    :try_end_70
    .catch Ljava/lang/Exception; {:try_start_70 .. :try_end_70} :catch_67
    .catchall {:try_start_70 .. :try_end_70} :catchall_c

    .line 4289
    .line 4290
    move-object/from16 v3, v32

    .line 4291
    .line 4292
    :try_start_71
    invoke-virtual {v2, v3, v4, v1}, Lcom/anagh/openliquid/internal/r2;->c(Lw3/Q;Lcom/anagh/openliquid/internal/i1;Ljava/util/ArrayList;)Z

    .line 4293
    .line 4294
    .line 4295
    move-result v1

    .line 4296
    if-nez v1, :cond_5d

    .line 4297
    .line 4298
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4299
    .line 4300
    .line 4301
    move-result-object v0

    .line 4302
    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 4303
    .line 4304
    .line 4305
    move-object/from16 v11, v25

    .line 4306
    .line 4307
    goto/16 :goto_92

    .line 4308
    .line 4309
    :catch_68
    move-exception v0

    .line 4310
    move-object/from16 v11, v25

    .line 4311
    .line 4312
    goto :goto_8d

    .line 4313
    :cond_5d
    if-eqz v0, :cond_5f

    .line 4314
    .line 4315
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/W2;->g()Landroid/content/ComponentName;

    .line 4316
    .line 4317
    .line 4318
    move-result-object v0

    .line 4319
    if-eqz v0, :cond_5f

    .line 4320
    .line 4321
    invoke-virtual {v0}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 4322
    .line 4323
    .line 4324
    move-result-object v0
    :try_end_71
    .catch Ljava/lang/Exception; {:try_start_71 .. :try_end_71} :catch_68
    .catchall {:try_start_71 .. :try_end_71} :catchall_c

    .line 4325
    move-object/from16 v11, v25

    .line 4326
    .line 4327
    :try_start_72
    invoke-virtual {v11, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4328
    .line 4329
    .line 4330
    move-result-object v0

    .line 4331
    check-cast v0, Ljava/lang/Integer;

    .line 4332
    .line 4333
    if-eqz v0, :cond_5e

    .line 4334
    .line 4335
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 4336
    .line 4337
    .line 4338
    move-result v0

    .line 4339
    iput v0, v4, Lcom/anagh/openliquid/internal/W2;->J:I

    .line 4340
    .line 4341
    iget v0, v4, Lcom/anagh/openliquid/internal/W2;->I:I

    .line 4342
    .line 4343
    or-int/lit8 v0, v0, 0x4

    .line 4344
    .line 4345
    iput v0, v4, Lcom/anagh/openliquid/internal/W2;->I:I

    .line 4346
    .line 4347
    :goto_8f
    const/16 v12, -0x65

    .line 4348
    .line 4349
    goto :goto_90

    .line 4350
    :catch_69
    move-exception v0

    .line 4351
    goto :goto_8d

    .line 4352
    :cond_5e
    iget v0, v4, Lcom/anagh/openliquid/internal/W2;->I:I

    .line 4353
    .line 4354
    and-int/lit8 v0, v0, -0x5

    .line 4355
    .line 4356
    iput v0, v4, Lcom/anagh/openliquid/internal/W2;->I:I

    .line 4357
    .line 4358
    goto :goto_8f

    .line 4359
    :cond_5f
    move-object/from16 v11, v25

    .line 4360
    .line 4361
    goto :goto_8f

    .line 4362
    :goto_90
    if-eq v15, v12, :cond_61

    .line 4363
    .line 4364
    const/16 v12, -0x64

    .line 4365
    .line 4366
    if-eq v15, v12, :cond_61

    .line 4367
    .line 4368
    sget-object v0, Lcom/anagh/openliquid/internal/LauncherModel;->I:Lw3/Q;

    .line 4369
    .line 4370
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4371
    .line 4372
    .line 4373
    invoke-virtual {v0, v7, v8}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 4374
    .line 4375
    .line 4376
    move-result-object v1

    .line 4377
    check-cast v1, Lcom/anagh/openliquid/internal/P0;

    .line 4378
    .line 4379
    if-nez v1, :cond_60

    .line 4380
    .line 4381
    new-instance v1, Lcom/anagh/openliquid/internal/P0;

    .line 4382
    .line 4383
    invoke-direct {v1}, Lcom/anagh/openliquid/internal/P0;-><init>()V

    .line 4384
    .line 4385
    .line 4386
    invoke-virtual {v0, v7, v8, v1}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 4387
    .line 4388
    .line 4389
    :cond_60
    invoke-virtual {v1, v4}, Lcom/anagh/openliquid/internal/P0;->f(Lcom/anagh/openliquid/internal/W2;)V

    .line 4390
    .line 4391
    .line 4392
    goto :goto_91

    .line 4393
    :cond_61
    sget-object v0, Lcom/anagh/openliquid/internal/LauncherModel;->G:Ljava/util/ArrayList;

    .line 4394
    .line 4395
    if-eqz v0, :cond_62

    .line 4396
    .line 4397
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 4398
    .line 4399
    .line 4400
    move-result v1

    .line 4401
    if-nez v1, :cond_62

    .line 4402
    .line 4403
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 4404
    .line 4405
    .line 4406
    :cond_62
    :goto_91
    sget-object v0, Lcom/anagh/openliquid/internal/LauncherModel;->F:Lw3/Q;

    .line 4407
    .line 4408
    iget-wide v6, v4, Lcom/anagh/openliquid/internal/i1;->k:J

    .line 4409
    .line 4410
    invoke-virtual {v0, v6, v7, v4}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 4411
    .line 4412
    .line 4413
    :goto_92
    move-object/from16 v14, v51

    .line 4414
    .line 4415
    :goto_93
    move-object v1, v2

    .line 4416
    move-object/from16 v32, v3

    .line 4417
    .line 4418
    move-object/from16 v25, v5

    .line 4419
    .line 4420
    move/from16 v38, v9

    .line 4421
    .line 4422
    move-object v15, v11

    .line 4423
    move-object/from16 v4, v41

    .line 4424
    .line 4425
    move/from16 v5, v42

    .line 4426
    .line 4427
    move/from16 v11, v46

    .line 4428
    .line 4429
    move/from16 v12, v48

    .line 4430
    .line 4431
    move/from16 v13, v49

    .line 4432
    .line 4433
    :goto_94
    move-object/from16 v6, v52

    .line 4434
    .line 4435
    move/from16 v42, v54

    .line 4436
    .line 4437
    move-object/from16 v29, v55

    .line 4438
    .line 4439
    move/from16 v8, v57

    .line 4440
    .line 4441
    move/from16 v9, v58

    .line 4442
    .line 4443
    move-object/from16 v41, v10

    .line 4444
    .line 4445
    move-object/from16 v10, v19

    .line 4446
    .line 4447
    goto/16 :goto_5

    .line 4448
    .line 4449
    :catch_6a
    move-exception v0

    .line 4450
    :goto_95
    move/from16 v40, v11

    .line 4451
    .line 4452
    move/from16 v36, v12

    .line 4453
    .line 4454
    goto/16 :goto_8c

    .line 4455
    .line 4456
    :catch_6b
    move-exception v0

    .line 4457
    move-object/from16 v19, v6

    .line 4458
    .line 4459
    goto :goto_95

    .line 4460
    :catch_6c
    move-exception v0

    .line 4461
    move/from16 v33, v1

    .line 4462
    .line 4463
    move-object/from16 v19, v6

    .line 4464
    .line 4465
    move/from16 v40, v11

    .line 4466
    .line 4467
    move-object/from16 v11, v25

    .line 4468
    .line 4469
    move-object/from16 v3, v32

    .line 4470
    .line 4471
    :goto_96
    move/from16 v36, v63

    .line 4472
    .line 4473
    goto/16 :goto_8d

    .line 4474
    .line 4475
    :catch_6d
    move-exception v0

    .line 4476
    move-object/from16 v19, v6

    .line 4477
    .line 4478
    move/from16 v40, v11

    .line 4479
    .line 4480
    move-object/from16 v11, v25

    .line 4481
    .line 4482
    move-object/from16 v3, v32

    .line 4483
    .line 4484
    :goto_97
    move/from16 v33, v62

    .line 4485
    .line 4486
    goto :goto_96

    .line 4487
    :catch_6e
    move-exception v0

    .line 4488
    move-object/from16 v19, v6

    .line 4489
    .line 4490
    move/from16 v40, v11

    .line 4491
    .line 4492
    :goto_98
    move-object/from16 v11, v25

    .line 4493
    .line 4494
    move-object/from16 v3, v32

    .line 4495
    .line 4496
    move/from16 v9, v50

    .line 4497
    .line 4498
    goto :goto_97

    .line 4499
    :catch_6f
    move-exception v0

    .line 4500
    move-object/from16 v19, v6

    .line 4501
    .line 4502
    goto :goto_98

    .line 4503
    :catch_70
    move-exception v0

    .line 4504
    move-object/from16 v19, v6

    .line 4505
    .line 4506
    :goto_99
    move/from16 v39, v11

    .line 4507
    .line 4508
    move-object/from16 v26, v12

    .line 4509
    .line 4510
    goto :goto_98

    .line 4511
    :catch_71
    move-exception v0

    .line 4512
    move-object/from16 v19, v6

    .line 4513
    .line 4514
    move-object/from16 v37, v7

    .line 4515
    .line 4516
    move/from16 v31, v8

    .line 4517
    .line 4518
    goto :goto_99

    .line 4519
    :cond_63
    move-object/from16 v19, v6

    .line 4520
    .line 4521
    move-object/from16 v37, v7

    .line 4522
    .line 4523
    move/from16 v31, v8

    .line 4524
    .line 4525
    move/from16 v39, v11

    .line 4526
    .line 4527
    move-object/from16 v26, v12

    .line 4528
    .line 4529
    move-object/from16 v11, v25

    .line 4530
    .line 4531
    move-object/from16 v3, v32

    .line 4532
    .line 4533
    move/from16 v9, v50

    .line 4534
    .line 4535
    move/from16 v33, v62

    .line 4536
    .line 4537
    move/from16 v36, v63

    .line 4538
    .line 4539
    new-instance v0, Ljava/lang/RuntimeException;

    .line 4540
    .line 4541
    const-string v1, "Unexpected null ShortcutInfo"

    .line 4542
    .line 4543
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 4544
    .line 4545
    .line 4546
    throw v0

    .line 4547
    :catch_72
    move-exception v0

    .line 4548
    move-object/from16 v2, p0

    .line 4549
    .line 4550
    move-object/from16 v22, v4

    .line 4551
    .line 4552
    move/from16 v33, v8

    .line 4553
    .line 4554
    move-object/from16 v19, v10

    .line 4555
    .line 4556
    move-object/from16 v23, v15

    .line 4557
    .line 4558
    move-object/from16 v5, v25

    .line 4559
    .line 4560
    move-object/from16 v3, v32

    .line 4561
    .line 4562
    move/from16 v39, v47

    .line 4563
    .line 4564
    move/from16 v9, v50

    .line 4565
    .line 4566
    move/from16 v31, v53

    .line 4567
    .line 4568
    move-object v10, v6

    .line 4569
    goto/16 :goto_8d

    .line 4570
    .line 4571
    :catch_73
    move-exception v0

    .line 4572
    move-object v2, v1

    .line 4573
    move-object/from16 v22, v4

    .line 4574
    .line 4575
    :goto_9a
    move/from16 v39, v8

    .line 4576
    .line 4577
    move-object/from16 v19, v10

    .line 4578
    .line 4579
    move-object/from16 v11, v23

    .line 4580
    .line 4581
    move-object/from16 v5, v25

    .line 4582
    .line 4583
    move-object/from16 v55, v29

    .line 4584
    .line 4585
    move-object/from16 v23, v31

    .line 4586
    .line 4587
    move-object/from16 v3, v32

    .line 4588
    .line 4589
    :goto_9b
    move-object v10, v6

    .line 4590
    move/from16 v31, v15

    .line 4591
    .line 4592
    goto/16 :goto_8d

    .line 4593
    .line 4594
    :catch_74
    move-object v2, v1

    .line 4595
    move-object/from16 v56, v3

    .line 4596
    .line 4597
    goto/16 :goto_7c

    .line 4598
    .line 4599
    :goto_9c
    const-string v0, "LauncherModel"

    .line 4600
    .line 4601
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4602
    .line 4603
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 4604
    .line 4605
    .line 4606
    const-string v4, "itemsToRemove 6 Invalid uri: "

    .line 4607
    .line 4608
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4609
    .line 4610
    .line 4611
    move-object/from16 v4, v56

    .line 4612
    .line 4613
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4614
    .line 4615
    .line 4616
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 4617
    .line 4618
    .line 4619
    move-result-object v1

    .line 4620
    const/4 v12, 0x1

    .line 4621
    invoke-static {v0, v1, v12}, Lcom/anagh/openliquid/internal/Launcher;->addDumpLog(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 4622
    .line 4623
    .line 4624
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4625
    .line 4626
    .line 4627
    move-result-object v0

    .line 4628
    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_72
    .catch Ljava/lang/Exception; {:try_start_72 .. :try_end_72} :catch_69
    .catchall {:try_start_72 .. :try_end_72} :catchall_c

    .line 4629
    .line 4630
    .line 4631
    :goto_9d
    move-object v1, v2

    .line 4632
    move-object/from16 v32, v3

    .line 4633
    .line 4634
    move-object/from16 v25, v5

    .line 4635
    .line 4636
    move/from16 v38, v9

    .line 4637
    .line 4638
    move-object v15, v11

    .line 4639
    move-object/from16 v4, v41

    .line 4640
    .line 4641
    move/from16 v5, v42

    .line 4642
    .line 4643
    move/from16 v11, v46

    .line 4644
    .line 4645
    move/from16 v12, v48

    .line 4646
    .line 4647
    move/from16 v13, v49

    .line 4648
    .line 4649
    move-object/from16 v14, v51

    .line 4650
    .line 4651
    goto/16 :goto_94

    .line 4652
    .line 4653
    :catch_75
    move-exception v0

    .line 4654
    move-object v2, v1

    .line 4655
    move-object/from16 v22, v4

    .line 4656
    .line 4657
    move/from16 v57, v5

    .line 4658
    .line 4659
    goto :goto_9a

    .line 4660
    :catch_76
    move-exception v0

    .line 4661
    move-object v2, v1

    .line 4662
    move-object/from16 v22, v4

    .line 4663
    .line 4664
    move-object v3, v5

    .line 4665
    move/from16 v39, v8

    .line 4666
    .line 4667
    move-object/from16 v19, v10

    .line 4668
    .line 4669
    :goto_9e
    move-object/from16 v11, v23

    .line 4670
    .line 4671
    move-object/from16 v5, v25

    .line 4672
    .line 4673
    move-object/from16 v55, v29

    .line 4674
    .line 4675
    move-object/from16 v23, v31

    .line 4676
    .line 4677
    goto :goto_9b

    .line 4678
    :catch_77
    move-exception v0

    .line 4679
    move-object/from16 v41, v2

    .line 4680
    .line 4681
    :goto_9f
    move-object/from16 v22, v4

    .line 4682
    .line 4683
    move-object v3, v5

    .line 4684
    move/from16 v39, v8

    .line 4685
    .line 4686
    move-object/from16 v19, v10

    .line 4687
    .line 4688
    :goto_a0
    move-object/from16 v11, v23

    .line 4689
    .line 4690
    move-object/from16 v5, v25

    .line 4691
    .line 4692
    move-object/from16 v55, v29

    .line 4693
    .line 4694
    move-object/from16 v23, v31

    .line 4695
    .line 4696
    move-object v2, v1

    .line 4697
    goto :goto_9b

    .line 4698
    :catch_78
    move-exception v0

    .line 4699
    move/from16 v54, v2

    .line 4700
    .line 4701
    goto :goto_9f

    .line 4702
    :catch_79
    move-exception v0

    .line 4703
    move/from16 v30, v2

    .line 4704
    .line 4705
    move-object/from16 v22, v4

    .line 4706
    .line 4707
    move-object v3, v5

    .line 4708
    move/from16 v39, v8

    .line 4709
    .line 4710
    move-object/from16 v19, v10

    .line 4711
    .line 4712
    move/from16 v40, v11

    .line 4713
    .line 4714
    move/from16 v36, v12

    .line 4715
    .line 4716
    goto :goto_a0

    .line 4717
    :catch_7a
    move-exception v0

    .line 4718
    move-object v2, v1

    .line 4719
    move/from16 v58, v3

    .line 4720
    .line 4721
    move-object/from16 v22, v4

    .line 4722
    .line 4723
    move-object v3, v5

    .line 4724
    move/from16 v39, v8

    .line 4725
    .line 4726
    move-object/from16 v19, v10

    .line 4727
    .line 4728
    move/from16 v40, v11

    .line 4729
    .line 4730
    move/from16 v36, v12

    .line 4731
    .line 4732
    goto :goto_9e

    .line 4733
    :catch_7b
    move-exception v0

    .line 4734
    move-object v2, v1

    .line 4735
    move-object/from16 v52, v6

    .line 4736
    .line 4737
    move/from16 v57, v8

    .line 4738
    .line 4739
    move/from16 v58, v9

    .line 4740
    .line 4741
    move-object/from16 v19, v10

    .line 4742
    .line 4743
    move/from16 v46, v11

    .line 4744
    .line 4745
    move/from16 v48, v12

    .line 4746
    .line 4747
    move/from16 v49, v13

    .line 4748
    .line 4749
    move-object/from16 v51, v14

    .line 4750
    .line 4751
    goto/16 :goto_8

    .line 4752
    .line 4753
    :goto_a1
    :try_start_73
    const-string v1, "LauncherModel"

    .line 4754
    .line 4755
    const-string v4, "Desktop items loading interrupted"

    .line 4756
    .line 4757
    const/4 v12, 0x1

    .line 4758
    invoke-static {v1, v4, v0, v12}, Lcom/anagh/openliquid/internal/Launcher;->addDumpLog(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;Z)V
    :try_end_73
    .catchall {:try_start_73 .. :try_end_73} :catchall_c

    .line 4759
    .line 4760
    .line 4761
    goto/16 :goto_93

    .line 4762
    .line 4763
    :cond_64
    move-object v2, v1

    .line 4764
    move-object/from16 v19, v10

    .line 4765
    .line 4766
    move-object/from16 v5, v25

    .line 4767
    .line 4768
    move-object/from16 v10, v41

    .line 4769
    .line 4770
    :try_start_74
    invoke-interface/range {v19 .. v19}, Landroid/database/Cursor;->close()V

    .line 4771
    .line 4772
    .line 4773
    iget-boolean v0, v2, Lcom/anagh/openliquid/internal/r2;->m:Z

    .line 4774
    .line 4775
    if-eqz v0, :cond_65

    .line 4776
    .line 4777
    invoke-static {}, Lcom/anagh/openliquid/internal/r2;->e()V

    .line 4778
    .line 4779
    .line 4780
    monitor-exit v17

    .line 4781
    goto/16 :goto_a7

    .line 4782
    .line 4783
    :catchall_d
    move-exception v0

    .line 4784
    goto/16 :goto_a9

    .line 4785
    .line 4786
    :cond_65
    invoke-virtual/range {v23 .. v23}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 4787
    .line 4788
    .line 4789
    move-result-object v0

    .line 4790
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 4791
    .line 4792
    .line 4793
    move-result-object v0

    .line 4794
    :goto_a2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 4795
    .line 4796
    .line 4797
    move-result v1

    .line 4798
    if-eqz v1, :cond_66

    .line 4799
    .line 4800
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 4801
    .line 4802
    .line 4803
    move-result-object v1

    .line 4804
    check-cast v1, Ljava/util/Map$Entry;

    .line 4805
    .line 4806
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 4807
    .line 4808
    .line 4809
    move-result-object v3

    .line 4810
    check-cast v3, Ljava/lang/Long;

    .line 4811
    .line 4812
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 4813
    .line 4814
    .line 4815
    move-result-wide v3

    .line 4816
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 4817
    .line 4818
    .line 4819
    move-result-object v1

    .line 4820
    check-cast v1, Landroid/content/ContentValues;

    .line 4821
    .line 4822
    invoke-virtual {v2, v3, v4, v1}, Lcom/anagh/openliquid/internal/r2;->p(JLandroid/content/ContentValues;)V

    .line 4823
    .line 4824
    .line 4825
    goto :goto_a2

    .line 4826
    :cond_66
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 4827
    .line 4828
    .line 4829
    move-result v0

    .line 4830
    if-lez v0, :cond_67

    .line 4831
    .line 4832
    sget-object v0, Lcom/anagh/openliquid/internal/z2;->a:Landroid/net/Uri;

    .line 4833
    .line 4834
    invoke-static {v10}, Lcom/anagh/openliquid/internal/f3;->e(Ljava/util/AbstractCollection;)Ljava/lang/String;

    .line 4835
    .line 4836
    .line 4837
    move-result-object v1

    .line 4838
    move-object/from16 v6, v24

    .line 4839
    .line 4840
    const/4 v3, 0x0

    .line 4841
    invoke-virtual {v6, v0, v1, v3}, Landroid/content/ContentResolver;->delete(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I

    .line 4842
    .line 4843
    .line 4844
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->e()Lcom/anagh/openliquid/internal/LauncherProvider;

    .line 4845
    .line 4846
    .line 4847
    move-result-object v0

    .line 4848
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/LauncherProvider;->d()Ljava/util/ArrayList;

    .line 4849
    .line 4850
    .line 4851
    move-result-object v0

    .line 4852
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4853
    .line 4854
    .line 4855
    move-result v1

    .line 4856
    const/4 v3, 0x0

    .line 4857
    :goto_a3
    if-ge v3, v1, :cond_68

    .line 4858
    .line 4859
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4860
    .line 4861
    .line 4862
    move-result-object v4

    .line 4863
    add-int/lit8 v3, v3, 0x1

    .line 4864
    .line 4865
    check-cast v4, Ljava/lang/Long;

    .line 4866
    .line 4867
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 4868
    .line 4869
    .line 4870
    move-result-wide v7

    .line 4871
    sget-object v4, Lcom/anagh/openliquid/internal/LauncherModel;->G:Ljava/util/ArrayList;

    .line 4872
    .line 4873
    sget-object v9, Lcom/anagh/openliquid/internal/LauncherModel;->I:Lw3/Q;

    .line 4874
    .line 4875
    invoke-virtual {v9, v7, v8}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 4876
    .line 4877
    .line 4878
    move-result-object v10

    .line 4879
    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 4880
    .line 4881
    .line 4882
    invoke-virtual {v9, v7, v8}, Landroid/util/LongSparseArray;->remove(J)V

    .line 4883
    .line 4884
    .line 4885
    sget-object v4, Lcom/anagh/openliquid/internal/LauncherModel;->F:Lw3/Q;

    .line 4886
    .line 4887
    invoke-virtual {v4, v7, v8}, Landroid/util/LongSparseArray;->remove(J)V

    .line 4888
    .line 4889
    .line 4890
    goto :goto_a3

    .line 4891
    :cond_67
    move-object/from16 v6, v24

    .line 4892
    .line 4893
    :cond_68
    sget-object v0, Lcom/anagh/openliquid/internal/LauncherModel;->I:Lw3/Q;

    .line 4894
    .line 4895
    invoke-virtual {v0}, Lw3/Q;->iterator()Ljava/util/Iterator;

    .line 4896
    .line 4897
    .line 4898
    move-result-object v0

    .line 4899
    :goto_a4
    move-object v1, v0

    .line 4900
    check-cast v1, LO/V;

    .line 4901
    .line 4902
    invoke-virtual {v1}, LO/V;->hasNext()Z

    .line 4903
    .line 4904
    .line 4905
    move-result v3

    .line 4906
    if-eqz v3, :cond_6d

    .line 4907
    .line 4908
    invoke-virtual {v1}, LO/V;->next()Ljava/lang/Object;

    .line 4909
    .line 4910
    .line 4911
    move-result-object v1

    .line 4912
    check-cast v1, Lcom/anagh/openliquid/internal/P0;

    .line 4913
    .line 4914
    iget-object v3, v1, Lcom/anagh/openliquid/internal/P0;->B:Ljava/util/ArrayList;

    .line 4915
    .line 4916
    sget-object v4, Lcom/anagh/openliquid/internal/Folder;->n0:LB/j;

    .line 4917
    .line 4918
    invoke-static {v3, v4}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 4919
    .line 4920
    .line 4921
    iget-object v1, v1, Lcom/anagh/openliquid/internal/P0;->B:Ljava/util/ArrayList;

    .line 4922
    .line 4923
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 4924
    .line 4925
    .line 4926
    move-result v3

    .line 4927
    const/4 v4, 0x0

    .line 4928
    const/4 v7, 0x0

    .line 4929
    :cond_69
    if-ge v7, v3, :cond_6c

    .line 4930
    .line 4931
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4932
    .line 4933
    .line 4934
    move-result-object v8

    .line 4935
    add-int/lit8 v7, v7, 0x1

    .line 4936
    .line 4937
    check-cast v8, Lcom/anagh/openliquid/internal/W2;

    .line 4938
    .line 4939
    iget-boolean v9, v8, Lcom/anagh/openliquid/internal/W2;->E:Z

    .line 4940
    .line 4941
    if-eqz v9, :cond_6b

    .line 4942
    .line 4943
    iget-object v9, v2, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 4944
    .line 4945
    iget-object v9, v9, Lcom/anagh/openliquid/internal/LauncherModel;->x:Lcom/anagh/openliquid/internal/X0;

    .line 4946
    .line 4947
    iget v10, v8, Lcom/anagh/openliquid/internal/i1;->l:I

    .line 4948
    .line 4949
    if-nez v10, :cond_6b

    .line 4950
    .line 4951
    iget-object v10, v8, Lcom/anagh/openliquid/internal/W2;->L:Landroid/content/Intent;

    .line 4952
    .line 4953
    if-eqz v10, :cond_6a

    .line 4954
    .line 4955
    goto :goto_a5

    .line 4956
    :cond_6a
    iget-object v10, v8, Lcom/anagh/openliquid/internal/W2;->B:Landroid/content/Intent;

    .line 4957
    .line 4958
    :goto_a5
    iget-object v11, v8, Lcom/anagh/openliquid/internal/i1;->A:Lcom/anagh/openliquid/internal/compat/q;

    .line 4959
    .line 4960
    const/4 v12, 0x0

    .line 4961
    invoke-virtual {v9, v8, v10, v11, v12}, Lcom/anagh/openliquid/internal/X0;->B(Lcom/anagh/openliquid/internal/W2;Landroid/content/Intent;Lcom/anagh/openliquid/internal/compat/q;Z)V

    .line 4962
    .line 4963
    .line 4964
    :cond_6b
    const/16 v20, 0x1

    .line 4965
    .line 4966
    add-int/lit8 v4, v4, 0x1

    .line 4967
    .line 4968
    const/16 v8, 0x9

    .line 4969
    .line 4970
    if-lt v4, v8, :cond_69

    .line 4971
    .line 4972
    goto :goto_a4

    .line 4973
    :cond_6c
    const/16 v20, 0x1

    .line 4974
    .line 4975
    goto :goto_a4

    .line 4976
    :cond_6d
    invoke-virtual/range {v22 .. v22}, Ljava/util/ArrayList;->size()I

    .line 4977
    .line 4978
    .line 4979
    move-result v0

    .line 4980
    if-lez v0, :cond_6e

    .line 4981
    .line 4982
    new-instance v0, Landroid/content/ContentValues;

    .line 4983
    .line 4984
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 4985
    .line 4986
    .line 4987
    const-string v1, "restored"

    .line 4988
    .line 4989
    const/16 v18, 0x0

    .line 4990
    .line 4991
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4992
    .line 4993
    .line 4994
    move-result-object v3

    .line 4995
    invoke-virtual {v0, v1, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 4996
    .line 4997
    .line 4998
    sget-object v1, Lcom/anagh/openliquid/internal/z2;->a:Landroid/net/Uri;

    .line 4999
    .line 5000
    invoke-static/range {v22 .. v22}, Lcom/anagh/openliquid/internal/f3;->e(Ljava/util/AbstractCollection;)Ljava/lang/String;

    .line 5001
    .line 5002
    .line 5003
    move-result-object v3

    .line 5004
    const/4 v4, 0x0

    .line 5005
    invoke-virtual {v6, v1, v0, v3, v4}, Landroid/content/ContentResolver;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 5006
    .line 5007
    .line 5008
    :cond_6e
    if-nez v16, :cond_6f

    .line 5009
    .line 5010
    sget-object v0, Lcom/anagh/openliquid/internal/LauncherModel;->L:Ljava/util/HashMap;

    .line 5011
    .line 5012
    invoke-virtual {v0}, Ljava/util/HashMap;->isEmpty()Z

    .line 5013
    .line 5014
    .line 5015
    move-result v0

    .line 5016
    if-nez v0, :cond_6f

    .line 5017
    .line 5018
    new-instance v0, Lcom/anagh/openliquid/internal/LauncherModel$AppsAvailabilityCheck;

    .line 5019
    .line 5020
    iget-object v1, v2, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 5021
    .line 5022
    invoke-direct {v0, v1}, Lcom/anagh/openliquid/internal/LauncherModel$AppsAvailabilityCheck;-><init>(Lcom/anagh/openliquid/internal/LauncherModel;)V

    .line 5023
    .line 5024
    .line 5025
    new-instance v1, Landroid/content/IntentFilter;

    .line 5026
    .line 5027
    const-string v3, "com.anagh.openliquid.internal.SYSTEM_READY"

    .line 5028
    .line 5029
    invoke-direct {v1, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 5030
    .line 5031
    .line 5032
    sget-object v3, Lcom/anagh/openliquid/internal/LauncherModel;->B:Landroid/os/Handler;

    .line 5033
    .line 5034
    const/4 v4, 0x2

    .line 5035
    invoke-static {v5, v0, v1, v3, v4}, Landroid/support/v4/media/session/i;->D(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Landroid/os/Handler;I)Landroid/content/Intent;

    .line 5036
    .line 5037
    .line 5038
    :cond_6f
    new-instance v0, Ljava/util/ArrayList;

    .line 5039
    .line 5040
    sget-object v1, Lcom/anagh/openliquid/internal/LauncherModel;->J:Ljava/util/ArrayList;

    .line 5041
    .line 5042
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 5043
    .line 5044
    .line 5045
    sget-object v1, Lcom/anagh/openliquid/internal/LauncherModel;->F:Lw3/Q;

    .line 5046
    .line 5047
    invoke-virtual {v1}, Lw3/Q;->iterator()Ljava/util/Iterator;

    .line 5048
    .line 5049
    .line 5050
    move-result-object v1

    .line 5051
    :cond_70
    :goto_a6
    move-object v3, v1

    .line 5052
    check-cast v3, LO/V;

    .line 5053
    .line 5054
    invoke-virtual {v3}, LO/V;->hasNext()Z

    .line 5055
    .line 5056
    .line 5057
    move-result v4

    .line 5058
    if-eqz v4, :cond_71

    .line 5059
    .line 5060
    invoke-virtual {v3}, LO/V;->next()Ljava/lang/Object;

    .line 5061
    .line 5062
    .line 5063
    move-result-object v3

    .line 5064
    check-cast v3, Lcom/anagh/openliquid/internal/i1;

    .line 5065
    .line 5066
    iget-wide v6, v3, Lcom/anagh/openliquid/internal/i1;->n:J

    .line 5067
    .line 5068
    iget-wide v3, v3, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 5069
    .line 5070
    const-wide/16 v8, -0x64

    .line 5071
    .line 5072
    cmp-long v10, v3, v8

    .line 5073
    .line 5074
    if-nez v10, :cond_70

    .line 5075
    .line 5076
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 5077
    .line 5078
    .line 5079
    move-result-object v3

    .line 5080
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 5081
    .line 5082
    .line 5083
    goto :goto_a6

    .line 5084
    :cond_71
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 5085
    .line 5086
    .line 5087
    move-result v1

    .line 5088
    if-eqz v1, :cond_72

    .line 5089
    .line 5090
    sget-object v1, Lcom/anagh/openliquid/internal/LauncherModel;->J:Ljava/util/ArrayList;

    .line 5091
    .line 5092
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    .line 5093
    .line 5094
    .line 5095
    iget-object v0, v2, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 5096
    .line 5097
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5098
    .line 5099
    .line 5100
    invoke-static {v5, v1}, Lcom/anagh/openliquid/internal/LauncherModel;->I(Landroid/content/Context;Ljava/util/ArrayList;)V

    .line 5101
    .line 5102
    .line 5103
    :cond_72
    monitor-exit v17

    .line 5104
    :goto_a7
    return-void

    .line 5105
    :goto_a8
    invoke-interface/range {v19 .. v19}, Landroid/database/Cursor;->close()V

    .line 5106
    .line 5107
    .line 5108
    throw v0

    .line 5109
    :goto_a9
    monitor-exit v17
    :try_end_74
    .catchall {:try_start_74 .. :try_end_74} :catchall_d

    .line 5110
    throw v0
    .line 5111
    .line 5112
    .line 5113
    .line 5114
    .line 5115
    .line 5116
    .line 5117
    .line 5118
    .line 5119
    .line 5120
    .line 5121
    .line 5122
    .line 5123
    .line 5124
    .line 5125
    .line 5126
    .line 5127
    .line 5128
    .line 5129
    .line 5130
    .line 5131
    .line 5132
    .line 5133
    .line 5134
    .line 5135
    .line 5136
    .line 5137
    .line 5138
    .line 5139
    .line 5140
    .line 5141
    .line 5142
    .line 5143
    .line 5144
    .line 5145
    .line 5146
    .line 5147
    .line 5148
    .line 5149
    .line 5150
    .line 5151
    .line 5152
    .line 5153
    .line 5154
    .line 5155
    .line 5156
    .line 5157
    .line 5158
    .line 5159
    .line 5160
    .line 5161
    .line 5162
    .line 5163
    .line 5164
    .line 5165
    .line 5166
    .line 5167
    .line 5168
    .line 5169
    .line 5170
    .line 5171
    .line 5172
    .line 5173
    .line 5174
    .line 5175
    .line 5176
    .line 5177
    .line 5178
    .line 5179
    .line 5180
    .line 5181
    .line 5182
    .line 5183
    .line 5184
    .line 5185
    .line 5186
    .line 5187
    .line 5188
    .line 5189
    .line 5190
    .line 5191
    .line 5192
    .line 5193
    .line 5194
    .line 5195
    .line 5196
    .line 5197
    .line 5198
    .line 5199
    .line 5200
    .line 5201
    .line 5202
    .line 5203
    .line 5204
    .line 5205
    .line 5206
    .line 5207
    .line 5208
    .line 5209
    .line 5210
    .line 5211
    .line 5212
    .line 5213
    .line 5214
    .line 5215
    .line 5216
    .line 5217
    .line 5218
    .line 5219
    .line 5220
    .line 5221
    .line 5222
    .line 5223
    .line 5224
    .line 5225
    .line 5226
    .line 5227
    .line 5228
    .line 5229
    .line 5230
    .line 5231
    .line 5232
    .line 5233
    .line 5234
    .line 5235
    .line 5236
    .line 5237
    .line 5238
    .line 5239
    .line 5240
    .line 5241
    .line 5242
    .line 5243
    .line 5244
    .line 5245
    .line 5246
    .line 5247
    .line 5248
    .line 5249
    .line 5250
    .line 5251
    .line 5252
    .line 5253
    .line 5254
    .line 5255
    .line 5256
    .line 5257
    .line 5258
    .line 5259
    .line 5260
    .line 5261
    .line 5262
    .line 5263
    .line 5264
    .line 5265
    .line 5266
    .line 5267
    .line 5268
    .line 5269
    .line 5270
    .line 5271
    .line 5272
    .line 5273
    .line 5274
    .line 5275
    .line 5276
    .line 5277
    .line 5278
    .line 5279
    .line 5280
    .line 5281
    .line 5282
    .line 5283
    .line 5284
    .line 5285
    .line 5286
    .line 5287
    .line 5288
    .line 5289
    .line 5290
    .line 5291
    .line 5292
    .line 5293
    .line 5294
    .line 5295
    .line 5296
    .line 5297
    .line 5298
    .line 5299
    .line 5300
    .line 5301
    .line 5302
    .line 5303
    .line 5304
    .line 5305
    .line 5306
    .line 5307
    .line 5308
    .line 5309
    .line 5310
    .line 5311
    .line 5312
    .line 5313
    .line 5314
    .line 5315
    .line 5316
    .line 5317
    .line 5318
    .line 5319
    .line 5320
    .line 5321
    .line 5322
    .line 5323
    .line 5324
    .line 5325
    .line 5326
    .line 5327
    .line 5328
    .line 5329
    .line 5330
    .line 5331
    .line 5332
    .line 5333
    .line 5334
    .line 5335
    .line 5336
    .line 5337
    .line 5338
    .line 5339
    .line 5340
    .line 5341
    .line 5342
    .line 5343
    .line 5344
    .line 5345
    .line 5346
    .line 5347
    .line 5348
    .line 5349
    .line 5350
    .line 5351
    .line 5352
    .line 5353
    .line 5354
    .line 5355
    .line 5356
    .line 5357
    .line 5358
    .line 5359
    .line 5360
    .line 5361
    .line 5362
    .line 5363
    .line 5364
    .line 5365
    .line 5366
    .line 5367
    .line 5368
    .line 5369
    .line 5370
    .line 5371
    .line 5372
    .line 5373
    .line 5374
    .line 5375
    .line 5376
    .line 5377
    .line 5378
    .line 5379
    .line 5380
    .line 5381
    .line 5382
    .line 5383
    .line 5384
    .line 5385
    .line 5386
    .line 5387
    .line 5388
    .line 5389
    .line 5390
    .line 5391
    .line 5392
    .line 5393
    .line 5394
    .line 5395
    .line 5396
    .line 5397
    .line 5398
    .line 5399
    .line 5400
    .line 5401
    .line 5402
    .line 5403
    .line 5404
    .line 5405
    .line 5406
    .line 5407
    .line 5408
    .line 5409
    .line 5410
    .line 5411
    .line 5412
    .line 5413
    .line 5414
    .line 5415
    .line 5416
    .line 5417
    .line 5418
    .line 5419
    .line 5420
    .line 5421
    .line 5422
    .line 5423
    .line 5424
    .line 5425
    .line 5426
    .line 5427
    .line 5428
    .line 5429
    .line 5430
    .line 5431
    .line 5432
    .line 5433
    .line 5434
    .line 5435
    .line 5436
    .line 5437
    .line 5438
    .line 5439
    .line 5440
    .line 5441
    .line 5442
    .line 5443
    .line 5444
    .line 5445
    .line 5446
    .line 5447
    .line 5448
    .line 5449
    .line 5450
    .line 5451
    .line 5452
    .line 5453
    .line 5454
    .line 5455
    .line 5456
    .line 5457
    .line 5458
    .line 5459
    .line 5460
    .line 5461
    .line 5462
    .line 5463
    .line 5464
    .line 5465
    .line 5466
    .line 5467
    .line 5468
    .line 5469
    .line 5470
    .line 5471
    .line 5472
    .line 5473
    .line 5474
    .line 5475
    .line 5476
    .line 5477
    .line 5478
    .line 5479
    .line 5480
    .line 5481
    .line 5482
    .line 5483
    .line 5484
    .line 5485
    .line 5486
    .line 5487
    .line 5488
    .line 5489
    .line 5490
    .line 5491
    .line 5492
    .line 5493
    .line 5494
    .line 5495
    .line 5496
    .line 5497
    .line 5498
    .line 5499
    .line 5500
    .line 5501
    .line 5502
    .line 5503
    .line 5504
    .line 5505
    .line 5506
    .line 5507
    .line 5508
    .line 5509
    .line 5510
    .line 5511
    .line 5512
    .line 5513
    .line 5514
    .line 5515
    .line 5516
    .line 5517
    .line 5518
    .line 5519
    .line 5520
    .line 5521
    .line 5522
    .line 5523
    .line 5524
    .line 5525
    .line 5526
    .line 5527
    .line 5528
    .line 5529
    .line 5530
    .line 5531
    .line 5532
    .line 5533
    .line 5534
    .line 5535
    .line 5536
    .line 5537
    .line 5538
    .line 5539
    .line 5540
    .line 5541
    .line 5542
    .line 5543
    .line 5544
    .line 5545
    .line 5546
    .line 5547
    .line 5548
    .line 5549
    .line 5550
    .line 5551
    .line 5552
    .line 5553
    .line 5554
    .line 5555
    .line 5556
    .line 5557
    .line 5558
    .line 5559
    .line 5560
    .line 5561
    .line 5562
    .line 5563
    .line 5564
    .line 5565
    .line 5566
    .line 5567
    .line 5568
    .line 5569
    .line 5570
    .line 5571
    .line 5572
    .line 5573
    .line 5574
    .line 5575
    .line 5576
    .line 5577
    .line 5578
    .line 5579
    .line 5580
    .line 5581
    .line 5582
    .line 5583
    .line 5584
    .line 5585
    .line 5586
    .line 5587
    .line 5588
    .line 5589
    .line 5590
    .line 5591
    .line 5592
    .line 5593
    .line 5594
    .line 5595
    .line 5596
    .line 5597
    .line 5598
    .line 5599
    .line 5600
    .line 5601
    .line 5602
    .line 5603
    .line 5604
    .line 5605
    .line 5606
    .line 5607
    .line 5608
    .line 5609
    .line 5610
    .line 5611
    .line 5612
    .line 5613
    .line 5614
    .line 5615
    .line 5616
    .line 5617
    .line 5618
    .line 5619
    .line 5620
    .line 5621
    .line 5622
    .line 5623
    .line 5624
    .line 5625
    .line 5626
    .line 5627
    .line 5628
    .line 5629
    .line 5630
    .line 5631
    .line 5632
    .line 5633
    .line 5634
    .line 5635
    .line 5636
    .line 5637
    .line 5638
    .line 5639
    .line 5640
    .line 5641
    .line 5642
    .line 5643
    .line 5644
    .line 5645
    .line 5646
    .line 5647
    .line 5648
    .line 5649
    .line 5650
    .line 5651
    .line 5652
    .line 5653
    .line 5654
    .line 5655
    .line 5656
    .line 5657
    .line 5658
    .line 5659
    .line 5660
    .line 5661
    .line 5662
    .line 5663
    .line 5664
    .line 5665
    .line 5666
    .line 5667
    .line 5668
    .line 5669
    .line 5670
    .line 5671
    .line 5672
    .line 5673
    .line 5674
    .line 5675
    .line 5676
    .line 5677
    .line 5678
    .line 5679
    .line 5680
    .line 5681
    .line 5682
    .line 5683
    .line 5684
    .line 5685
    .line 5686
    .line 5687
    .line 5688
    .line 5689
    .line 5690
    .line 5691
    .line 5692
    .line 5693
    .line 5694
    .line 5695
    .line 5696
    .line 5697
    .line 5698
    .line 5699
    .line 5700
    .line 5701
    .line 5702
    .line 5703
    .line 5704
    .line 5705
    .line 5706
    .line 5707
    .line 5708
    .line 5709
    .line 5710
    .line 5711
    .line 5712
    .line 5713
    .line 5714
    .line 5715
    .line 5716
    .line 5717
    .line 5718
    .line 5719
    .line 5720
    .line 5721
    .line 5722
    .line 5723
    .line 5724
    .line 5725
    .line 5726
    .line 5727
    .line 5728
    .line 5729
    .line 5730
    .line 5731
    .line 5732
    .line 5733
    .line 5734
    .line 5735
    .line 5736
    .line 5737
    .line 5738
    .line 5739
    .line 5740
    .line 5741
    .line 5742
    .line 5743
    .line 5744
    .line 5745
    .line 5746
    .line 5747
    .line 5748
    .line 5749
    .line 5750
    .line 5751
    .line 5752
    .line 5753
    .line 5754
    .line 5755
    .line 5756
    .line 5757
    .line 5758
    .line 5759
    .line 5760
    .line 5761
    .line 5762
    .line 5763
    .line 5764
    .line 5765
    .line 5766
    .line 5767
    .line 5768
    .line 5769
    .line 5770
    .line 5771
    .line 5772
    .line 5773
    .line 5774
    .line 5775
    .line 5776
    .line 5777
    .line 5778
    .line 5779
    .line 5780
    .line 5781
    .line 5782
    .line 5783
    .line 5784
    .line 5785
    .line 5786
    .line 5787
    .line 5788
    .line 5789
    .line 5790
    .line 5791
    .line 5792
    .line 5793
    .line 5794
    .line 5795
    .line 5796
    .line 5797
    .line 5798
    .line 5799
    .line 5800
    .line 5801
    .line 5802
    .line 5803
    .line 5804
    .line 5805
    .line 5806
    .line 5807
    .line 5808
    .line 5809
    .line 5810
    .line 5811
    .line 5812
    .line 5813
    .line 5814
    .line 5815
    .line 5816
    .line 5817
    .line 5818
    .line 5819
    .line 5820
    .line 5821
    .line 5822
    .line 5823
    .line 5824
    .line 5825
    .line 5826
    .line 5827
    .line 5828
    .line 5829
    .line 5830
    .line 5831
    .line 5832
    .line 5833
    .line 5834
    .line 5835
    .line 5836
    .line 5837
    .line 5838
    .line 5839
    .line 5840
    .line 5841
    .line 5842
    .line 5843
    .line 5844
    .line 5845
    .line 5846
    .line 5847
    .line 5848
    .line 5849
    .line 5850
    .line 5851
    .line 5852
    .line 5853
    .line 5854
    .line 5855
    .line 5856
    .line 5857
    .line 5858
    .line 5859
    .line 5860
    .line 5861
    .line 5862
    .line 5863
    .line 5864
    .line 5865
    .line 5866
    .line 5867
    .line 5868
    .line 5869
    .line 5870
    .line 5871
    .line 5872
    .line 5873
    .line 5874
    .line 5875
    .line 5876
    .line 5877
    .line 5878
    .line 5879
    .line 5880
    .line 5881
    .line 5882
    .line 5883
    .line 5884
    .line 5885
    .line 5886
    .line 5887
    .line 5888
    .line 5889
    .line 5890
    .line 5891
    .line 5892
    .line 5893
    .line 5894
    .line 5895
    .line 5896
    .line 5897
    .line 5898
    .line 5899
    .line 5900
    .line 5901
    .line 5902
    .line 5903
    .line 5904
    .line 5905
    .line 5906
    .line 5907
    .line 5908
    .line 5909
    .line 5910
    .line 5911
    .line 5912
    .line 5913
    .line 5914
    .line 5915
    .line 5916
    .line 5917
    .line 5918
    .line 5919
    .line 5920
    .line 5921
    .line 5922
    .line 5923
    .line 5924
    .line 5925
    .line 5926
    .line 5927
    .line 5928
    .line 5929
    .line 5930
    .line 5931
    .line 5932
    .line 5933
    .line 5934
    .line 5935
    .line 5936
    .line 5937
    .line 5938
    .line 5939
    .line 5940
    .line 5941
    .line 5942
    .line 5943
    .line 5944
    .line 5945
    .line 5946
    .line 5947
    .line 5948
    .line 5949
    .line 5950
    .line 5951
    .line 5952
    .line 5953
    .line 5954
    .line 5955
    .line 5956
    .line 5957
    .line 5958
    .line 5959
    .line 5960
    .line 5961
    .line 5962
    .line 5963
    .line 5964
    .line 5965
    .line 5966
    .line 5967
    .line 5968
    .line 5969
    .line 5970
    .line 5971
    .line 5972
    .line 5973
    .line 5974
    .line 5975
    .line 5976
    .line 5977
    .line 5978
    .line 5979
    .line 5980
    .line 5981
    .line 5982
    .line 5983
    .line 5984
    .line 5985
    .line 5986
    .line 5987
    .line 5988
    .line 5989
    .line 5990
    .line 5991
    .line 5992
    .line 5993
    .line 5994
    .line 5995
    .line 5996
    .line 5997
    .line 5998
    .line 5999
    .line 6000
    .line 6001
    .line 6002
    .line 6003
    .line 6004
    .line 6005
    .line 6006
    .line 6007
    .line 6008
    .line 6009
    .line 6010
    .line 6011
    .line 6012
    .line 6013
    .line 6014
    .line 6015
    .line 6016
    .line 6017
    .line 6018
    .line 6019
    .line 6020
    .line 6021
    .line 6022
    .line 6023
    .line 6024
    .line 6025
    .line 6026
    .line 6027
    .line 6028
    .line 6029
    .line 6030
    .line 6031
    .line 6032
    .line 6033
    .line 6034
    .line 6035
    .line 6036
    .line 6037
    .line 6038
    .line 6039
    .line 6040
    .line 6041
    .line 6042
    .line 6043
    .line 6044
    .line 6045
    .line 6046
    .line 6047
    .line 6048
    .line 6049
    .line 6050
    .line 6051
    .line 6052
    .line 6053
    .line 6054
.end method

.method public final k()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/anagh/openliquid/internal/LauncherModel;->u:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Lcom/anagh/openliquid/internal/l2;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v2, v0, Lcom/anagh/openliquid/internal/LauncherModel;->v:LB1/n;

    .line 15
    .line 16
    iget-object v2, v2, LB1/n;->l:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v2, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/util/ArrayList;->clone()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Ljava/util/ArrayList;

    .line 25
    .line 26
    new-instance v3, Lcom/anagh/openliquid/internal/o2;

    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    invoke-direct {v3, p0, v1, v2, v4}, Lcom/anagh/openliquid/internal/o2;-><init>(Lcom/anagh/openliquid/internal/r2;Lcom/anagh/openliquid/internal/l2;Ljava/util/ArrayList;I)V

    .line 30
    .line 31
    .line 32
    sget-object v1, Lcom/anagh/openliquid/internal/LauncherModel;->A:Landroid/os/HandlerThread;

    .line 33
    .line 34
    invoke-virtual {v1}, Landroid/os/HandlerThread;->getThreadId()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-static {}, Landroid/os/Process;->myTid()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eq v1, v2, :cond_1

    .line 43
    .line 44
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/o2;->run()V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_1
    iget-object v0, v0, Lcom/anagh/openliquid/internal/LauncherModel;->n:Lcom/anagh/openliquid/internal/P2;

    .line 49
    .line 50
    invoke-virtual {v0, v3}, Lcom/anagh/openliquid/internal/P2;->d(Ljava/lang/Runnable;)V

    .line 51
    .line 52
    .line 53
    return-void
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
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method

.method public final l(I)V
    .locals 3

    .line 1
    const/16 v0, -0x3e9

    .line 2
    .line 3
    if-eq p1, v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 6
    .line 7
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/LauncherModel;->s:Z

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/LauncherModel;->r:Z

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    iget-object v0, v0, Lcom/anagh/openliquid/internal/LauncherModel;->m:Ljava/lang/Object;

    .line 16
    .line 17
    monitor-enter v0

    .line 18
    :try_start_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 19
    .line 20
    iget-boolean v2, v1, Lcom/anagh/openliquid/internal/LauncherModel;->p:Z

    .line 21
    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    iget-object v0, v1, Lcom/anagh/openliquid/internal/LauncherModel;->n:Lcom/anagh/openliquid/internal/P2;

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/P2;->b()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/r2;->a(I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/r2;->k()V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    :try_start_1
    new-instance p1, Ljava/lang/RuntimeException;

    .line 40
    .line 41
    const-string v1, "Error! Background loading is already running"

    .line 42
    .line 43
    invoke-direct {p1, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p1

    .line 47
    :goto_0
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    throw p1

    .line 49
    :cond_1
    new-instance p1, Ljava/lang/RuntimeException;

    .line 50
    .line 51
    const-string v0, "Expecting AllApps and Workspace to be loaded"

    .line 52
    .line 53
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1

    .line 57
    :cond_2
    new-instance p1, Ljava/lang/RuntimeException;

    .line 58
    .line 59
    const-string v0, "Should not call runBindSynchronousPage() without valid page index"

    .line 60
    .line 61
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p1
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
.end method

.method public final m()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    :try_start_0
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/r2;->m:Z

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V

    .line 6
    .line 7
    .line 8
    monitor-exit p0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    throw v0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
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
.end method

.method public final n(Lcom/anagh/openliquid/internal/l2;)Lcom/anagh/openliquid/internal/l2;
    .locals 3

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 5
    .line 6
    iget-object v0, v0, Lcom/anagh/openliquid/internal/LauncherModel;->m:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/r2;->m:Z

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-object v2

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 19
    .line 20
    iget-object v1, v1, Lcom/anagh/openliquid/internal/LauncherModel;->u:Ljava/lang/ref/WeakReference;

    .line 21
    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    monitor-exit v0

    .line 25
    return-object v2

    .line 26
    :cond_1
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Lcom/anagh/openliquid/internal/l2;

    .line 31
    .line 32
    if-eq v1, p1, :cond_2

    .line 33
    .line 34
    monitor-exit v0

    .line 35
    return-object v2

    .line 36
    :cond_2
    if-nez v1, :cond_3

    .line 37
    .line 38
    monitor-exit v0

    .line 39
    return-object v2

    .line 40
    :cond_3
    monitor-exit v0

    .line 41
    return-object v1

    .line 42
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    throw p1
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
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
.end method

.method public final o()V
    .locals 6

    .line 1
    :try_start_0
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/anagh/openliquid/internal/LauncherModel;->E:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 9
    :try_start_1
    sget-object v2, Lcom/anagh/openliquid/internal/LauncherModel;->F:Lw3/Q;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    :goto_0
    invoke-virtual {v2}, Landroid/util/LongSparseArray;->size()I

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    if-ge v3, v4, :cond_2

    .line 20
    .line 21
    add-int/lit8 v4, v3, 0x1

    .line 22
    .line 23
    invoke-virtual {v2, v3}, Landroid/util/LongSparseArray;->valueAt(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    check-cast v3, Lcom/anagh/openliquid/internal/i1;

    .line 28
    .line 29
    instance-of v5, v3, Lcom/anagh/openliquid/internal/W2;

    .line 30
    .line 31
    if-eqz v5, :cond_0

    .line 32
    .line 33
    check-cast v3, Lcom/anagh/openliquid/internal/W2;

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-virtual {v3, v5}, Lcom/anagh/openliquid/internal/W2;->h(I)Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-eqz v5, :cond_1

    .line 41
    .line 42
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/W2;->g()Landroid/content/ComponentName;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    if-eqz v5, :cond_1

    .line 47
    .line 48
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/W2;->g()Landroid/content/ComponentName;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {v3}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-virtual {v0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :catchall_0
    move-exception v0

    .line 61
    goto :goto_2

    .line 62
    :cond_0
    instance-of v5, v3, Lcom/anagh/openliquid/internal/b2;

    .line 63
    .line 64
    if-eqz v5, :cond_1

    .line 65
    .line 66
    check-cast v3, Lcom/anagh/openliquid/internal/b2;

    .line 67
    .line 68
    const/4 v5, 0x2

    .line 69
    invoke-virtual {v3, v5}, Lcom/anagh/openliquid/internal/b2;->f(I)Z

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    if-eqz v5, :cond_1

    .line 74
    .line 75
    iget-object v3, v3, Lcom/anagh/openliquid/internal/b2;->C:Landroid/content/ComponentName;

    .line 76
    .line 77
    invoke-virtual {v3}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-virtual {v0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    :cond_1
    :goto_1
    move v3, v4

    .line 85
    goto :goto_0

    .line 86
    :cond_2
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 87
    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    iget-object v1, p0, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 91
    .line 92
    iget-object v1, v1, Lcom/anagh/openliquid/internal/LauncherModel;->x:Lcom/anagh/openliquid/internal/X0;

    .line 93
    .line 94
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/X0;->U(Ljava/util/HashSet;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :catchall_1
    move-exception v0

    .line 99
    goto :goto_3

    .line 100
    :goto_2
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 101
    :try_start_4
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 102
    :goto_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    return-void
    .line 106
    .line 107
.end method

.method public final p(JLandroid/content/ContentValues;)V
    .locals 2

    .line 1
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/r2;->k:Landroid/content/Context;

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lcom/anagh/openliquid/internal/z2;->a:Landroid/net/Uri;

    .line 11
    .line 12
    invoke-static {p1, p2}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    filled-new-array {p1}, [Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const-string p2, "_id= ?"

    .line 21
    .line 22
    invoke-virtual {v0, v1, p3, p2, p1}, Landroid/content/ContentResolver;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 23
    .line 24
    .line 25
    return-void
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

.method public final run()V
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 9
    .line 10
    .line 11
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 15
    .line 16
    iget-object v0, v0, Lcom/anagh/openliquid/internal/LauncherModel;->m:Ljava/lang/Object;

    .line 17
    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/r2;->m:Z

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    monitor-exit v0

    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception v1

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/r2;->o:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 28
    .line 29
    const/4 v2, 0x1

    .line 30
    iput-boolean v2, v1, Lcom/anagh/openliquid/internal/LauncherModel;->p:Z

    .line 31
    .line 32
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/r2;->i()V

    .line 34
    .line 35
    .line 36
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/r2;->m:Z

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/r2;->d()V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    sget-object v0, Lcom/anagh/openliquid/internal/m2;->a:Landroid/os/Handler;

    .line 45
    .line 46
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    if-eq v0, v1, :cond_4

    .line 55
    .line 56
    new-instance v0, Ljava/util/concurrent/CountDownLatch;

    .line 57
    .line 58
    invoke-direct {v0, v2}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 59
    .line 60
    .line 61
    sget-object v1, Lcom/anagh/openliquid/internal/m2;->a:Landroid/os/Handler;

    .line 62
    .line 63
    new-instance v2, Lcom/anagh/openliquid/internal/x1;

    .line 64
    .line 65
    const/4 v3, 0x5

    .line 66
    invoke-direct {v2, v3, v0}, Lcom/anagh/openliquid/internal/x1;-><init>(ILjava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 70
    .line 71
    .line 72
    :try_start_1
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->await()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 81
    .line 82
    .line 83
    :goto_0
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/r2;->m:Z

    .line 84
    .line 85
    if-eqz v0, :cond_2

    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/r2;->d()V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :cond_2
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 99
    .line 100
    .line 101
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/r2;->g()V

    .line 105
    .line 106
    .line 107
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->b()Lcom/anagh/openliquid/internal/T1;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    iget-object v0, v0, Lcom/anagh/openliquid/internal/T1;->e:Lcom/anagh/openliquid/internal/g1;

    .line 112
    .line 113
    iget-boolean v0, v0, Lcom/anagh/openliquid/internal/g1;->b:Z

    .line 114
    .line 115
    if-eqz v0, :cond_3

    .line 116
    .line 117
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/r2;->h()V

    .line 118
    .line 119
    .line 120
    :cond_3
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/r2;->d()V

    .line 121
    .line 122
    .line 123
    return-void

    .line 124
    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 125
    .line 126
    const-string v1, "waitForMainThreadIdle() must be called from worker thread"

    .line 127
    .line 128
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    throw v0

    .line 132
    :goto_1
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 133
    throw v1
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
