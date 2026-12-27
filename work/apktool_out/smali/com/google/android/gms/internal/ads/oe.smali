.class public final Lcom/google/android/gms/internal/ads/oe;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:J

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;

.field public final synthetic o:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/Hp;JLcom/google/android/gms/internal/ads/Gp;Landroid/os/Bundle;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lcom/google/android/gms/internal/ads/oe;->k:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/oe;->m:Ljava/lang/Object;

    iput-wide p2, p0, Lcom/google/android/gms/internal/ads/oe;->l:J

    iput-object p4, p0, Lcom/google/android/gms/internal/ads/oe;->n:Ljava/lang/Object;

    iput-object p5, p0, Lcom/google/android/gms/internal/ads/oe;->o:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/ads/pe;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lcom/google/android/gms/internal/ads/oe;->k:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/oe;->m:Ljava/lang/Object;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/oe;->n:Ljava/lang/Object;

    iput-wide p4, p0, Lcom/google/android/gms/internal/ads/oe;->l:J

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/oe;->o:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lg3/d;Lcom/anagh/openliquid/internal/i1;J[I)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lcom/google/android/gms/internal/ads/oe;->k:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/oe;->o:Ljava/lang/Object;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/oe;->m:Ljava/lang/Object;

    iput-wide p3, p0, Lcom/google/android/gms/internal/ads/oe;->l:J

    iput-object p5, p0, Lcom/google/android/gms/internal/ads/oe;->n:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lcom/google/android/gms/internal/ads/oe;->k:I

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/oe;->m:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lcom/anagh/openliquid/internal/i1;

    .line 11
    .line 12
    instance-of v2, v0, Lcom/anagh/openliquid/internal/c;

    .line 13
    .line 14
    iget-object v3, v1, Lcom/google/android/gms/internal/ads/oe;->o:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v3, Lg3/d;

    .line 17
    .line 18
    iget-object v4, v1, Lcom/google/android/gms/internal/ads/oe;->n:Ljava/lang/Object;

    .line 19
    .line 20
    move-object v11, v4

    .line 21
    check-cast v11, [I

    .line 22
    .line 23
    iget-object v4, v3, Lg3/d;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 24
    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    check-cast v0, Lcom/anagh/openliquid/internal/c;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/c;->i()Lcom/anagh/openliquid/internal/W2;

    .line 30
    .line 31
    .line 32
    move-result-object v13

    .line 33
    const/4 v0, 0x0

    .line 34
    aget v18, v11, v0

    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    aget v19, v11, v2

    .line 38
    .line 39
    const-wide/16 v14, -0x64

    .line 40
    .line 41
    iget-wide v5, v1, Lcom/google/android/gms/internal/ads/oe;->l:J

    .line 42
    .line 43
    iget-object v12, v3, Lg3/d;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 44
    .line 45
    move-wide/from16 v16, v5

    .line 46
    .line 47
    invoke-static/range {v12 .. v19}, Lcom/anagh/openliquid/internal/LauncherModel;->c(Landroid/content/Context;Lcom/anagh/openliquid/internal/i1;JJII)V

    .line 48
    .line 49
    .line 50
    new-instance v3, Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v3, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    invoke-virtual {v4, v3, v0, v5, v2}, Lcom/anagh/openliquid/internal/Launcher;->bindItems(Ljava/util/ArrayList;IIZ)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    instance-of v2, v0, Lcom/anagh/openliquid/internal/Q2;

    .line 67
    .line 68
    if-eqz v2, :cond_1

    .line 69
    .line 70
    move-object v6, v0

    .line 71
    check-cast v6, Lcom/anagh/openliquid/internal/Q2;

    .line 72
    .line 73
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    iget-wide v7, v1, Lcom/google/android/gms/internal/ads/oe;->l:J

    .line 78
    .line 79
    invoke-virtual {v0, v7, v8}, Lcom/anagh/openliquid/internal/Workspace;->T0(J)I

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/O2;->n0(I)V

    .line 84
    .line 85
    .line 86
    iget v12, v6, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 87
    .line 88
    iget v13, v6, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 89
    .line 90
    iget-wide v9, v1, Lcom/google/android/gms/internal/ads/oe;->l:J

    .line 91
    .line 92
    iget-object v5, v3, Lg3/d;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 93
    .line 94
    const-wide/16 v7, -0x64

    .line 95
    .line 96
    invoke-virtual/range {v5 .. v13}, Lcom/anagh/openliquid/internal/Launcher;->addPendingItem(Lcom/anagh/openliquid/internal/Q2;JJ[III)V

    .line 97
    .line 98
    .line 99
    :cond_1
    :goto_0
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    const v2, 0x7f1200f5

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    invoke-virtual {v2, v0}, Landroid/view/View;->announceForAccessibility(Ljava/lang/CharSequence;)V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :pswitch_0
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/oe;->m:Ljava/lang/Object;

    .line 119
    .line 120
    move-object v2, v0

    .line 121
    check-cast v2, Lcom/google/android/gms/internal/ads/Hp;

    .line 122
    .line 123
    iget-wide v3, v1, Lcom/google/android/gms/internal/ads/oe;->l:J

    .line 124
    .line 125
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/oe;->n:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast v0, Lcom/google/android/gms/internal/ads/Gp;

    .line 128
    .line 129
    iget-object v5, v1, Lcom/google/android/gms/internal/ads/oe;->o:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast v5, Landroid/os/Bundle;

    .line 132
    .line 133
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    .line 135
    .line 136
    const-string v6, "sig"

    .line 137
    .line 138
    sget-object v7, LA1/r;->A:LA1/r;

    .line 139
    .line 140
    iget-object v8, v7, LA1/r;->j:La2/a;

    .line 141
    .line 142
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 143
    .line 144
    .line 145
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 146
    .line 147
    .line 148
    move-result-wide v8

    .line 149
    sub-long/2addr v8, v3

    .line 150
    sget-object v3, Lcom/google/android/gms/internal/ads/X7;->a:Lcom/google/android/gms/internal/ads/O3;

    .line 151
    .line 152
    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    check-cast v3, Ljava/lang/Boolean;

    .line 157
    .line 158
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 159
    .line 160
    .line 161
    move-result v3

    .line 162
    if-eqz v3, :cond_3

    .line 163
    .line 164
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    invoke-virtual {v3}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    if-nez v3, :cond_2

    .line 173
    .line 174
    const-string v3, ""

    .line 175
    .line 176
    :cond_2
    new-instance v4, Ljava/lang/StringBuilder;

    .line 177
    .line 178
    const-string v10, "Signal runtime (ms) : "

    .line 179
    .line 180
    invoke-direct {v4, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    const-string v3, " = "

    .line 187
    .line 188
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {v4, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    invoke-static {v3}, Lcom/google/android/gms/ads/internal/util/E;->k(Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    :cond_3
    sget-object v3, Lcom/google/android/gms/internal/ads/u7;->S1:Lcom/google/android/gms/internal/ads/r7;

    .line 202
    .line 203
    sget-object v4, LB1/r;->d:LB1/r;

    .line 204
    .line 205
    iget-object v10, v4, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 206
    .line 207
    invoke-virtual {v10, v3}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v3

    .line 211
    check-cast v3, Ljava/lang/Boolean;

    .line 212
    .line 213
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 214
    .line 215
    .line 216
    move-result v3

    .line 217
    if-eqz v3, :cond_4

    .line 218
    .line 219
    sget-object v3, Lcom/google/android/gms/internal/ads/u7;->T1:Lcom/google/android/gms/internal/ads/r7;

    .line 220
    .line 221
    iget-object v10, v4, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 222
    .line 223
    invoke-virtual {v10, v3}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v3

    .line 227
    check-cast v3, Ljava/lang/Boolean;

    .line 228
    .line 229
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 230
    .line 231
    .line 232
    move-result v3

    .line 233
    if-eqz v3, :cond_4

    .line 234
    .line 235
    monitor-enter v2

    .line 236
    :try_start_0
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/Gp;->b()I

    .line 237
    .line 238
    .line 239
    move-result v3

    .line 240
    new-instance v10, Ljava/lang/StringBuilder;

    .line 241
    .line 242
    invoke-direct {v10, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v3

    .line 252
    invoke-virtual {v5, v3, v8, v9}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 253
    .line 254
    .line 255
    monitor-exit v2

    .line 256
    goto :goto_1

    .line 257
    :catchall_0
    move-exception v0

    .line 258
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 259
    throw v0

    .line 260
    :cond_4
    :goto_1
    sget-object v3, Lcom/google/android/gms/internal/ads/u7;->Q1:Lcom/google/android/gms/internal/ads/r7;

    .line 261
    .line 262
    iget-object v5, v4, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 263
    .line 264
    invoke-virtual {v5, v3}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v3

    .line 268
    check-cast v3, Ljava/lang/Boolean;

    .line 269
    .line 270
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 271
    .line 272
    .line 273
    move-result v3

    .line 274
    if-nez v3, :cond_5

    .line 275
    .line 276
    goto/16 :goto_5

    .line 277
    .line 278
    :cond_5
    iget-object v3, v2, Lcom/google/android/gms/internal/ads/Hp;->e:Lcom/google/android/gms/internal/ads/kl;

    .line 279
    .line 280
    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/kl;->a()Lcom/google/android/gms/internal/ads/oj;

    .line 281
    .line 282
    .line 283
    move-result-object v3

    .line 284
    const-string v5, "action"

    .line 285
    .line 286
    const-string v6, "lat_ms"

    .line 287
    .line 288
    invoke-virtual {v3, v5, v6}, Lcom/google/android/gms/internal/ads/oj;->p(Ljava/lang/String;Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    const-string v5, "lat_grp"

    .line 292
    .line 293
    const-string v6, "sig_lat_grp"

    .line 294
    .line 295
    invoke-virtual {v3, v5, v6}, Lcom/google/android/gms/internal/ads/oj;->p(Ljava/lang/String;Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/Gp;->b()I

    .line 299
    .line 300
    .line 301
    move-result v5

    .line 302
    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v5

    .line 306
    const-string v6, "lat_id"

    .line 307
    .line 308
    invoke-virtual {v3, v6, v5}, Lcom/google/android/gms/internal/ads/oj;->p(Ljava/lang/String;Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    invoke-static {v8, v9}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v5

    .line 315
    const-string v6, "clat_ms"

    .line 316
    .line 317
    invoke-virtual {v3, v6, v5}, Lcom/google/android/gms/internal/ads/oj;->p(Ljava/lang/String;Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    sget-object v5, Lcom/google/android/gms/internal/ads/u7;->R1:Lcom/google/android/gms/internal/ads/r7;

    .line 321
    .line 322
    iget-object v4, v4, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 323
    .line 324
    invoke-virtual {v4, v5}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object v4

    .line 328
    check-cast v4, Ljava/lang/Boolean;

    .line 329
    .line 330
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 331
    .line 332
    .line 333
    move-result v4

    .line 334
    if-eqz v4, :cond_8

    .line 335
    .line 336
    monitor-enter v2

    .line 337
    :try_start_1
    iget v4, v2, Lcom/google/android/gms/internal/ads/Hp;->g:I

    .line 338
    .line 339
    add-int/lit8 v4, v4, 0x1

    .line 340
    .line 341
    iput v4, v2, Lcom/google/android/gms/internal/ads/Hp;->g:I

    .line 342
    .line 343
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 344
    iget-object v4, v7, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 345
    .line 346
    iget-object v4, v4, Lcom/google/android/gms/internal/ads/wd;->c:Lcom/google/android/gms/internal/ads/yd;

    .line 347
    .line 348
    iget-object v4, v4, Lcom/google/android/gms/internal/ads/yd;->c:Lcom/google/android/gms/internal/ads/Ob;

    .line 349
    .line 350
    invoke-virtual {v4}, Lcom/google/android/gms/internal/ads/Ob;->j()Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v4

    .line 354
    const-string v5, "seq_num"

    .line 355
    .line 356
    invoke-virtual {v3, v5, v4}, Lcom/google/android/gms/internal/ads/oj;->p(Ljava/lang/String;Ljava/lang/String;)V

    .line 357
    .line 358
    .line 359
    monitor-enter v2

    .line 360
    :try_start_2
    iget v4, v2, Lcom/google/android/gms/internal/ads/Hp;->g:I

    .line 361
    .line 362
    iget-object v5, v2, Lcom/google/android/gms/internal/ads/Hp;->b:Ljava/util/Set;

    .line 363
    .line 364
    invoke-interface {v5}, Ljava/util/Set;->size()I

    .line 365
    .line 366
    .line 367
    move-result v5

    .line 368
    if-ne v4, v5, :cond_7

    .line 369
    .line 370
    iget-wide v4, v2, Lcom/google/android/gms/internal/ads/Hp;->f:J

    .line 371
    .line 372
    const-wide/16 v8, 0x0

    .line 373
    .line 374
    cmp-long v6, v4, v8

    .line 375
    .line 376
    if-eqz v6, :cond_7

    .line 377
    .line 378
    const/4 v4, 0x0

    .line 379
    iput v4, v2, Lcom/google/android/gms/internal/ads/Hp;->g:I

    .line 380
    .line 381
    iget-object v4, v7, LA1/r;->j:La2/a;

    .line 382
    .line 383
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 384
    .line 385
    .line 386
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 387
    .line 388
    .line 389
    move-result-wide v4

    .line 390
    iget-wide v6, v2, Lcom/google/android/gms/internal/ads/Hp;->f:J

    .line 391
    .line 392
    sub-long/2addr v4, v6

    .line 393
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v4

    .line 397
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/Gp;->b()I

    .line 398
    .line 399
    .line 400
    move-result v5

    .line 401
    const/16 v6, 0x27

    .line 402
    .line 403
    if-le v5, v6, :cond_6

    .line 404
    .line 405
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/Gp;->b()I

    .line 406
    .line 407
    .line 408
    move-result v0

    .line 409
    const/16 v5, 0x34

    .line 410
    .line 411
    if-ge v0, v5, :cond_6

    .line 412
    .line 413
    const-string v0, "lat_gmssg"

    .line 414
    .line 415
    invoke-virtual {v3, v0, v4}, Lcom/google/android/gms/internal/ads/oj;->p(Ljava/lang/String;Ljava/lang/String;)V

    .line 416
    .line 417
    .line 418
    goto :goto_2

    .line 419
    :catchall_1
    move-exception v0

    .line 420
    goto :goto_3

    .line 421
    :cond_6
    const-string v0, "lat_clsg"

    .line 422
    .line 423
    invoke-virtual {v3, v0, v4}, Lcom/google/android/gms/internal/ads/oj;->p(Ljava/lang/String;Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    :cond_7
    :goto_2
    monitor-exit v2

    .line 427
    goto :goto_4

    .line 428
    :goto_3
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 429
    throw v0

    .line 430
    :catchall_2
    move-exception v0

    .line 431
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 432
    throw v0

    .line 433
    :cond_8
    :goto_4
    iget-object v0, v3, Lcom/google/android/gms/internal/ads/oj;->m:Ljava/lang/Object;

    .line 434
    .line 435
    check-cast v0, Lcom/google/android/gms/internal/ads/kl;

    .line 436
    .line 437
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/kl;->b:Lcom/google/android/gms/internal/ads/Wv;

    .line 438
    .line 439
    new-instance v2, Lcom/google/android/gms/internal/ads/jl;

    .line 440
    .line 441
    const/4 v4, 0x1

    .line 442
    invoke-direct {v2, v3, v4}, Lcom/google/android/gms/internal/ads/jl;-><init>(Lcom/google/android/gms/internal/ads/oj;I)V

    .line 443
    .line 444
    .line 445
    invoke-interface {v0, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 446
    .line 447
    .line 448
    :goto_5
    return-void

    .line 449
    :pswitch_1
    new-instance v0, Ljava/util/HashMap;

    .line 450
    .line 451
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 452
    .line 453
    .line 454
    const-string v2, "event"

    .line 455
    .line 456
    const-string v3, "precacheComplete"

    .line 457
    .line 458
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 459
    .line 460
    .line 461
    const-string v2, "src"

    .line 462
    .line 463
    iget-object v3, v1, Lcom/google/android/gms/internal/ads/oe;->m:Ljava/lang/Object;

    .line 464
    .line 465
    check-cast v3, Ljava/lang/String;

    .line 466
    .line 467
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 468
    .line 469
    .line 470
    const-string v2, "cachedSrc"

    .line 471
    .line 472
    iget-object v3, v1, Lcom/google/android/gms/internal/ads/oe;->n:Ljava/lang/Object;

    .line 473
    .line 474
    check-cast v3, Ljava/lang/String;

    .line 475
    .line 476
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 477
    .line 478
    .line 479
    iget-wide v2, v1, Lcom/google/android/gms/internal/ads/oe;->l:J

    .line 480
    .line 481
    invoke-static {v2, v3}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v2

    .line 485
    const-string v3, "totalDuration"

    .line 486
    .line 487
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 488
    .line 489
    .line 490
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/oe;->o:Ljava/lang/Object;

    .line 491
    .line 492
    check-cast v2, Lcom/google/android/gms/internal/ads/pe;

    .line 493
    .line 494
    invoke-static {v2, v0}, Lcom/google/android/gms/internal/ads/pe;->h(Lcom/google/android/gms/internal/ads/pe;Ljava/util/HashMap;)V

    .line 495
    .line 496
    .line 497
    return-void

    .line 498
    nop

    .line 499
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
