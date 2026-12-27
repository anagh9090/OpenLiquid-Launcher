.class public final LA3/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LA3/h;->k:I

    iput-object p2, p0, LA3/h;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a()V
    .locals 4

    .line 1
    iget-object v0, p0, LA3/h;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroidx/lifecycle/x;

    .line 4
    .line 5
    iget-object v0, v0, Landroidx/lifecycle/x;->a:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, LA3/h;->l:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Landroidx/lifecycle/x;

    .line 11
    .line 12
    iget-object v1, v1, Landroidx/lifecycle/x;->f:Ljava/lang/Object;

    .line 13
    .line 14
    iget-object v2, p0, LA3/h;->l:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, Landroidx/lifecycle/x;

    .line 17
    .line 18
    sget-object v3, Landroidx/lifecycle/x;->k:Ljava/lang/Object;

    .line 19
    .line 20
    iput-object v3, v2, Landroidx/lifecycle/x;->f:Ljava/lang/Object;

    .line 21
    .line 22
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    iget-object v0, p0, LA3/h;->l:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, Landroidx/lifecycle/x;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroidx/lifecycle/x;->e(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :catchall_0
    move-exception v1

    .line 32
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    throw v1
.end method


# virtual methods
.method public final run()V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v0, 0x5

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    iget v4, v1, LA3/h;->k:I

    .line 7
    .line 8
    packed-switch v4, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 12
    .line 13
    .line 14
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, LD/u;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, LD/u;->d()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :pswitch_0
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v0, Lcom/bumptech/glide/o;

    .line 28
    .line 29
    iget-object v2, v0, Lcom/bumptech/glide/o;->m:Lcom/bumptech/glide/manager/j;

    .line 30
    .line 31
    invoke-interface {v2, v0}, Lcom/bumptech/glide/manager/j;->f(Lcom/bumptech/glide/manager/k;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :pswitch_1
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v0, Landroidx/media/a;

    .line 38
    .line 39
    iget-object v2, v0, Landroidx/media/a;->d:Landroidx/media/MediaBrowserServiceCompat;

    .line 40
    .line 41
    iget-object v2, v2, Landroidx/media/MediaBrowserServiceCompat;->l:Lr/e;

    .line 42
    .line 43
    iget-object v0, v0, Landroidx/media/a;->b:LI0/j;

    .line 44
    .line 45
    iget-object v0, v0, LI0/j;->l:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v0, Landroid/os/Messenger;

    .line 48
    .line 49
    invoke-virtual {v0}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v2, v0}, Lr/j;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :pswitch_2
    invoke-direct {v1}, LA3/h;->a()V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :pswitch_3
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v0, Landroidx/fragment/app/B;

    .line 64
    .line 65
    invoke-virtual {v0, v2}, Landroidx/fragment/app/B;->t(Z)Z

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :pswitch_4
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v0, Landroidx/fragment/app/l;

    .line 72
    .line 73
    iget-object v2, v0, Landroidx/fragment/app/l;->d0:Landroidx/fragment/app/j;

    .line 74
    .line 75
    iget-object v0, v0, Landroidx/fragment/app/l;->l0:Landroid/app/Dialog;

    .line 76
    .line 77
    invoke-virtual {v2, v0}, Landroidx/fragment/app/j;->onDismiss(Landroid/content/DialogInterface;)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :pswitch_5
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v0, Landroidx/fragment/app/d;

    .line 84
    .line 85
    iget-object v2, v0, Landroidx/fragment/app/d;->k:Landroid/view/ViewGroup;

    .line 86
    .line 87
    iget-object v3, v0, Landroidx/fragment/app/d;->l:Landroid/view/View;

    .line 88
    .line 89
    invoke-virtual {v2, v3}, Landroid/view/ViewGroup;->endViewTransition(Landroid/view/View;)V

    .line 90
    .line 91
    .line 92
    iget-object v0, v0, Landroidx/fragment/app/d;->m:Landroidx/fragment/app/e;

    .line 93
    .line 94
    invoke-virtual {v0}, Landroidx/fragment/app/f;->c()V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :pswitch_6
    iget-object v4, v1, LA3/h;->l:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v4, Landroidx/drawerlayout/widget/g;

    .line 101
    .line 102
    iget-object v5, v4, Landroidx/drawerlayout/widget/g;->b:LV/e;

    .line 103
    .line 104
    iget v5, v5, LV/e;->o:I

    .line 105
    .line 106
    const/4 v6, 0x3

    .line 107
    iget v7, v4, Landroidx/drawerlayout/widget/g;->a:I

    .line 108
    .line 109
    if-ne v7, v6, :cond_0

    .line 110
    .line 111
    const/4 v8, 0x1

    .line 112
    goto :goto_0

    .line 113
    :cond_0
    const/4 v8, 0x0

    .line 114
    :goto_0
    iget-object v9, v4, Landroidx/drawerlayout/widget/g;->d:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 115
    .line 116
    if-eqz v8, :cond_2

    .line 117
    .line 118
    invoke-virtual {v9, v6}, Landroidx/drawerlayout/widget/DrawerLayout;->findDrawerWithGravity(I)Landroid/view/View;

    .line 119
    .line 120
    .line 121
    move-result-object v10

    .line 122
    if-eqz v10, :cond_1

    .line 123
    .line 124
    invoke-virtual {v10}, Landroid/view/View;->getWidth()I

    .line 125
    .line 126
    .line 127
    move-result v3

    .line 128
    neg-int v3, v3

    .line 129
    :cond_1
    add-int/2addr v3, v5

    .line 130
    goto :goto_1

    .line 131
    :cond_2
    invoke-virtual {v9, v0}, Landroidx/drawerlayout/widget/DrawerLayout;->findDrawerWithGravity(I)Landroid/view/View;

    .line 132
    .line 133
    .line 134
    move-result-object v10

    .line 135
    invoke-virtual {v9}, Landroid/view/View;->getWidth()I

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    sub-int/2addr v3, v5

    .line 140
    :goto_1
    if-eqz v10, :cond_7

    .line 141
    .line 142
    if-eqz v8, :cond_3

    .line 143
    .line 144
    invoke-virtual {v10}, Landroid/view/View;->getLeft()I

    .line 145
    .line 146
    .line 147
    move-result v5

    .line 148
    if-lt v5, v3, :cond_4

    .line 149
    .line 150
    :cond_3
    if-nez v8, :cond_7

    .line 151
    .line 152
    invoke-virtual {v10}, Landroid/view/View;->getLeft()I

    .line 153
    .line 154
    .line 155
    move-result v5

    .line 156
    if-le v5, v3, :cond_7

    .line 157
    .line 158
    :cond_4
    invoke-virtual {v9, v10}, Landroidx/drawerlayout/widget/DrawerLayout;->getDrawerLockMode(Landroid/view/View;)I

    .line 159
    .line 160
    .line 161
    move-result v5

    .line 162
    if-nez v5, :cond_7

    .line 163
    .line 164
    invoke-virtual {v10}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    check-cast v5, Landroidx/drawerlayout/widget/e;

    .line 169
    .line 170
    iget-object v4, v4, Landroidx/drawerlayout/widget/g;->b:LV/e;

    .line 171
    .line 172
    invoke-virtual {v10}, Landroid/view/View;->getTop()I

    .line 173
    .line 174
    .line 175
    move-result v8

    .line 176
    invoke-virtual {v4, v10, v3, v8}, LV/e;->s(Landroid/view/View;II)Z

    .line 177
    .line 178
    .line 179
    iput-boolean v2, v5, Landroidx/drawerlayout/widget/e;->c:Z

    .line 180
    .line 181
    invoke-virtual {v9}, Landroid/view/View;->invalidate()V

    .line 182
    .line 183
    .line 184
    if-ne v7, v6, :cond_5

    .line 185
    .line 186
    goto :goto_2

    .line 187
    :cond_5
    const/4 v0, 0x3

    .line 188
    :goto_2
    invoke-virtual {v9, v0}, Landroidx/drawerlayout/widget/DrawerLayout;->findDrawerWithGravity(I)Landroid/view/View;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    if-eqz v0, :cond_6

    .line 193
    .line 194
    invoke-virtual {v9, v0}, Landroidx/drawerlayout/widget/DrawerLayout;->closeDrawer(Landroid/view/View;)V

    .line 195
    .line 196
    .line 197
    :cond_6
    invoke-virtual {v9}, Landroidx/drawerlayout/widget/DrawerLayout;->cancelChildViewTouch()V

    .line 198
    .line 199
    .line 200
    :cond_7
    return-void

    .line 201
    :pswitch_7
    :try_start_0
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 202
    .line 203
    check-cast v0, Landroidx/activity/ComponentActivity;

    .line 204
    .line 205
    invoke-static {v0}, Landroidx/activity/ComponentActivity;->x(Landroidx/activity/ComponentActivity;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 206
    .line 207
    .line 208
    goto :goto_3

    .line 209
    :catch_0
    move-exception v0

    .line 210
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    const-string v3, "Can not perform this action after onSaveInstanceState"

    .line 215
    .line 216
    invoke-static {v2, v3}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 217
    .line 218
    .line 219
    move-result v2

    .line 220
    if-eqz v2, :cond_8

    .line 221
    .line 222
    :goto_3
    return-void

    .line 223
    :cond_8
    throw v0

    .line 224
    :pswitch_8
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 225
    .line 226
    check-cast v0, Lcom/google/android/gms/internal/ads/ad;

    .line 227
    .line 228
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 229
    .line 230
    .line 231
    :goto_4
    :try_start_1
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/ad;->n:Ljava/lang/Object;

    .line 232
    .line 233
    check-cast v2, Ljava/lang/ref/ReferenceQueue;

    .line 234
    .line 235
    invoke-virtual {v2}, Ljava/lang/ref/ReferenceQueue;->remove()Ljava/lang/ref/Reference;

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    check-cast v2, LZ0/a;

    .line 240
    .line 241
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/ads/ad;->b(LZ0/a;)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1

    .line 242
    .line 243
    .line 244
    goto :goto_4

    .line 245
    :catch_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    invoke-virtual {v2}, Ljava/lang/Thread;->interrupt()V

    .line 250
    .line 251
    .line 252
    goto :goto_4

    .line 253
    :pswitch_9
    const/16 v0, 0xa

    .line 254
    .line 255
    invoke-static {v0}, Landroid/os/Process;->setThreadPriority(I)V

    .line 256
    .line 257
    .line 258
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 259
    .line 260
    check-cast v0, Ljava/lang/Runnable;

    .line 261
    .line 262
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 263
    .line 264
    .line 265
    return-void

    .line 266
    :pswitch_a
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 267
    .line 268
    check-cast v0, LV1/y;

    .line 269
    .line 270
    iget-object v0, v0, LV1/y;->r:LD1/m;

    .line 271
    .line 272
    new-instance v2, LT1/b;

    .line 273
    .line 274
    const/4 v3, 0x4

    .line 275
    invoke-direct {v2, v3}, LT1/b;-><init>(I)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v0, v2}, LD1/m;->j(LT1/b;)V

    .line 279
    .line 280
    .line 281
    return-void

    .line 282
    :pswitch_b
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 283
    .line 284
    check-cast v0, LI0/j;

    .line 285
    .line 286
    iget-object v0, v0, LI0/j;->l:Ljava/lang/Object;

    .line 287
    .line 288
    check-cast v0, LV1/o;

    .line 289
    .line 290
    iget-object v0, v0, LV1/o;->l:LU1/c;

    .line 291
    .line 292
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 293
    .line 294
    .line 295
    move-result-object v2

    .line 296
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v2

    .line 300
    const-string v3, " disconnecting because it was signed out."

    .line 301
    .line 302
    invoke-virtual {v2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v2

    .line 306
    invoke-interface {v0, v2}, LU1/c;->c(Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    return-void

    .line 310
    :pswitch_c
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 311
    .line 312
    check-cast v0, LV1/o;

    .line 313
    .line 314
    invoke-virtual {v0}, LV1/o;->e()V

    .line 315
    .line 316
    .line 317
    return-void

    .line 318
    :pswitch_d
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 319
    .line 320
    check-cast v0, LV/e;

    .line 321
    .line 322
    invoke-virtual {v0, v3}, LV/e;->p(I)V

    .line 323
    .line 324
    .line 325
    return-void

    .line 326
    :pswitch_e
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 327
    .line 328
    move-object v4, v0

    .line 329
    check-cast v4, Landroidx/work/impl/workers/ConstraintTrackingWorker;

    .line 330
    .line 331
    invoke-virtual {v4}, Landroidx/work/ListenableWorker;->getInputData()LJ0/g;

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    const-string v5, "androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME"

    .line 336
    .line 337
    invoke-virtual {v0, v5}, LJ0/g;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v0

    .line 341
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 342
    .line 343
    .line 344
    move-result v5

    .line 345
    if-eqz v5, :cond_9

    .line 346
    .line 347
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 348
    .line 349
    .line 350
    move-result-object v0

    .line 351
    sget v2, Landroidx/work/impl/workers/ConstraintTrackingWorker;->u:I

    .line 352
    .line 353
    new-array v2, v3, [Ljava/lang/Throwable;

    .line 354
    .line 355
    invoke-virtual {v0, v2}, LJ0/n;->b([Ljava/lang/Throwable;)V

    .line 356
    .line 357
    .line 358
    new-instance v0, LJ0/j;

    .line 359
    .line 360
    invoke-direct {v0}, LJ0/j;-><init>()V

    .line 361
    .line 362
    .line 363
    iget-object v2, v4, Landroidx/work/impl/workers/ConstraintTrackingWorker;->s:LS0/k;

    .line 364
    .line 365
    invoke-virtual {v2, v0}, LS0/k;->j(Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    goto/16 :goto_7

    .line 369
    .line 370
    :cond_9
    invoke-virtual {v4}, Landroidx/work/ListenableWorker;->getWorkerFactory()LJ0/u;

    .line 371
    .line 372
    .line 373
    move-result-object v5

    .line 374
    invoke-virtual {v4}, Landroidx/work/ListenableWorker;->getApplicationContext()Landroid/content/Context;

    .line 375
    .line 376
    .line 377
    move-result-object v6

    .line 378
    iget-object v7, v4, Landroidx/work/impl/workers/ConstraintTrackingWorker;->p:Landroidx/work/WorkerParameters;

    .line 379
    .line 380
    invoke-virtual {v5, v6, v0, v7}, LJ0/u;->a(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)Landroidx/work/ListenableWorker;

    .line 381
    .line 382
    .line 383
    move-result-object v0

    .line 384
    iput-object v0, v4, Landroidx/work/impl/workers/ConstraintTrackingWorker;->t:Landroidx/work/ListenableWorker;

    .line 385
    .line 386
    if-nez v0, :cond_a

    .line 387
    .line 388
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 389
    .line 390
    .line 391
    move-result-object v0

    .line 392
    sget v2, Landroidx/work/impl/workers/ConstraintTrackingWorker;->u:I

    .line 393
    .line 394
    new-array v2, v3, [Ljava/lang/Throwable;

    .line 395
    .line 396
    invoke-virtual {v0, v2}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 397
    .line 398
    .line 399
    new-instance v0, LJ0/j;

    .line 400
    .line 401
    invoke-direct {v0}, LJ0/j;-><init>()V

    .line 402
    .line 403
    .line 404
    iget-object v2, v4, Landroidx/work/impl/workers/ConstraintTrackingWorker;->s:LS0/k;

    .line 405
    .line 406
    invoke-virtual {v2, v0}, LS0/k;->j(Ljava/lang/Object;)Z

    .line 407
    .line 408
    .line 409
    goto/16 :goto_7

    .line 410
    .line 411
    :cond_a
    invoke-virtual {v4}, Landroidx/work/ListenableWorker;->getApplicationContext()Landroid/content/Context;

    .line 412
    .line 413
    .line 414
    move-result-object v0

    .line 415
    invoke-static {v0}, LK0/m;->Z(Landroid/content/Context;)LK0/m;

    .line 416
    .line 417
    .line 418
    move-result-object v0

    .line 419
    iget-object v0, v0, LK0/m;->m:Landroidx/work/impl/WorkDatabase;

    .line 420
    .line 421
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->t()LQ0/j;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    invoke-virtual {v4}, Landroidx/work/ListenableWorker;->getId()Ljava/util/UUID;

    .line 426
    .line 427
    .line 428
    move-result-object v5

    .line 429
    invoke-virtual {v5}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object v5

    .line 433
    invoke-virtual {v0, v5}, LQ0/j;->h(Ljava/lang/String;)LQ0/i;

    .line 434
    .line 435
    .line 436
    move-result-object v0

    .line 437
    if-nez v0, :cond_b

    .line 438
    .line 439
    new-instance v0, LJ0/j;

    .line 440
    .line 441
    invoke-direct {v0}, LJ0/j;-><init>()V

    .line 442
    .line 443
    .line 444
    iget-object v2, v4, Landroidx/work/impl/workers/ConstraintTrackingWorker;->s:LS0/k;

    .line 445
    .line 446
    invoke-virtual {v2, v0}, LS0/k;->j(Ljava/lang/Object;)Z

    .line 447
    .line 448
    .line 449
    goto/16 :goto_7

    .line 450
    .line 451
    :cond_b
    new-instance v5, LN0/c;

    .line 452
    .line 453
    invoke-virtual {v4}, Landroidx/work/ListenableWorker;->getApplicationContext()Landroid/content/Context;

    .line 454
    .line 455
    .line 456
    move-result-object v6

    .line 457
    invoke-virtual {v4}, Landroidx/work/impl/workers/ConstraintTrackingWorker;->getTaskExecutor()LT0/a;

    .line 458
    .line 459
    .line 460
    move-result-object v7

    .line 461
    invoke-direct {v5, v6, v7, v4}, LN0/c;-><init>(Landroid/content/Context;LT0/a;LN0/b;)V

    .line 462
    .line 463
    .line 464
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 465
    .line 466
    .line 467
    move-result-object v0

    .line 468
    check-cast v0, Ljava/util/Collection;

    .line 469
    .line 470
    invoke-virtual {v5, v0}, LN0/c;->c(Ljava/util/Collection;)V

    .line 471
    .line 472
    .line 473
    invoke-virtual {v4}, Landroidx/work/ListenableWorker;->getId()Ljava/util/UUID;

    .line 474
    .line 475
    .line 476
    move-result-object v0

    .line 477
    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 478
    .line 479
    .line 480
    move-result-object v0

    .line 481
    invoke-virtual {v5, v0}, LN0/c;->a(Ljava/lang/String;)Z

    .line 482
    .line 483
    .line 484
    move-result v0

    .line 485
    if-eqz v0, :cond_d

    .line 486
    .line 487
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 488
    .line 489
    .line 490
    move-result-object v0

    .line 491
    sget v5, Landroidx/work/impl/workers/ConstraintTrackingWorker;->u:I

    .line 492
    .line 493
    new-array v5, v3, [Ljava/lang/Throwable;

    .line 494
    .line 495
    invoke-virtual {v0, v5}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 496
    .line 497
    .line 498
    :try_start_2
    iget-object v0, v4, Landroidx/work/impl/workers/ConstraintTrackingWorker;->t:Landroidx/work/ListenableWorker;

    .line 499
    .line 500
    invoke-virtual {v0}, Landroidx/work/ListenableWorker;->startWork()LW2/a;

    .line 501
    .line 502
    .line 503
    move-result-object v0

    .line 504
    new-instance v5, LA1/d;

    .line 505
    .line 506
    const/16 v6, 0x13

    .line 507
    .line 508
    invoke-direct {v5, v4, v0, v6, v3}, LA1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 509
    .line 510
    .line 511
    invoke-virtual {v4}, Landroidx/work/ListenableWorker;->getBackgroundExecutor()Ljava/util/concurrent/Executor;

    .line 512
    .line 513
    .line 514
    move-result-object v6

    .line 515
    invoke-interface {v0, v5, v6}, LW2/a;->a(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 516
    .line 517
    .line 518
    goto :goto_7

    .line 519
    :catchall_0
    move-exception v0

    .line 520
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 521
    .line 522
    .line 523
    move-result-object v5

    .line 524
    sget v6, Landroidx/work/impl/workers/ConstraintTrackingWorker;->u:I

    .line 525
    .line 526
    new-array v2, v2, [Ljava/lang/Throwable;

    .line 527
    .line 528
    aput-object v0, v2, v3

    .line 529
    .line 530
    invoke-virtual {v5, v2}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 531
    .line 532
    .line 533
    iget-object v2, v4, Landroidx/work/impl/workers/ConstraintTrackingWorker;->q:Ljava/lang/Object;

    .line 534
    .line 535
    monitor-enter v2

    .line 536
    :try_start_3
    iget-boolean v0, v4, Landroidx/work/impl/workers/ConstraintTrackingWorker;->r:Z

    .line 537
    .line 538
    if-eqz v0, :cond_c

    .line 539
    .line 540
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 541
    .line 542
    .line 543
    move-result-object v0

    .line 544
    new-array v3, v3, [Ljava/lang/Throwable;

    .line 545
    .line 546
    invoke-virtual {v0, v3}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 547
    .line 548
    .line 549
    new-instance v0, LJ0/k;

    .line 550
    .line 551
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 552
    .line 553
    .line 554
    iget-object v3, v4, Landroidx/work/impl/workers/ConstraintTrackingWorker;->s:LS0/k;

    .line 555
    .line 556
    invoke-virtual {v3, v0}, LS0/k;->j(Ljava/lang/Object;)Z

    .line 557
    .line 558
    .line 559
    goto :goto_5

    .line 560
    :catchall_1
    move-exception v0

    .line 561
    goto :goto_6

    .line 562
    :cond_c
    new-instance v0, LJ0/j;

    .line 563
    .line 564
    invoke-direct {v0}, LJ0/j;-><init>()V

    .line 565
    .line 566
    .line 567
    iget-object v3, v4, Landroidx/work/impl/workers/ConstraintTrackingWorker;->s:LS0/k;

    .line 568
    .line 569
    invoke-virtual {v3, v0}, LS0/k;->j(Ljava/lang/Object;)Z

    .line 570
    .line 571
    .line 572
    :goto_5
    monitor-exit v2

    .line 573
    goto :goto_7

    .line 574
    :goto_6
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 575
    throw v0

    .line 576
    :cond_d
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 577
    .line 578
    .line 579
    move-result-object v0

    .line 580
    sget v2, Landroidx/work/impl/workers/ConstraintTrackingWorker;->u:I

    .line 581
    .line 582
    new-array v2, v3, [Ljava/lang/Throwable;

    .line 583
    .line 584
    invoke-virtual {v0, v2}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 585
    .line 586
    .line 587
    new-instance v0, LJ0/k;

    .line 588
    .line 589
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 590
    .line 591
    .line 592
    iget-object v2, v4, Landroidx/work/impl/workers/ConstraintTrackingWorker;->s:LS0/k;

    .line 593
    .line 594
    invoke-virtual {v2, v0}, LS0/k;->j(Ljava/lang/Object;)Z

    .line 595
    .line 596
    .line 597
    :goto_7
    return-void

    .line 598
    :pswitch_f
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 599
    .line 600
    check-cast v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;

    .line 601
    .line 602
    iget-boolean v2, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->y:Z

    .line 603
    .line 604
    if-eqz v2, :cond_12

    .line 605
    .line 606
    iget-object v2, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->r:Landroid/graphics/Bitmap;

    .line 607
    .line 608
    if-eqz v2, :cond_12

    .line 609
    .line 610
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 611
    .line 612
    .line 613
    move-result v2

    .line 614
    if-eqz v2, :cond_e

    .line 615
    .line 616
    goto :goto_8

    .line 617
    :cond_e
    iget-object v2, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->n:Landroid/widget/OverScroller;

    .line 618
    .line 619
    invoke-virtual {v2}, Landroid/widget/OverScroller;->computeScrollOffset()Z

    .line 620
    .line 621
    .line 622
    move-result v4

    .line 623
    if-eqz v4, :cond_11

    .line 624
    .line 625
    invoke-virtual {v2}, Landroid/widget/OverScroller;->getCurrX()I

    .line 626
    .line 627
    .line 628
    move-result v3

    .line 629
    invoke-virtual {v2}, Landroid/widget/OverScroller;->getCurrY()I

    .line 630
    .line 631
    .line 632
    move-result v2

    .line 633
    iget v4, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->w:I

    .line 634
    .line 635
    sub-int v4, v3, v4

    .line 636
    .line 637
    iget v5, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->x:I

    .line 638
    .line 639
    sub-int v5, v2, v5

    .line 640
    .line 641
    iput v3, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->w:I

    .line 642
    .line 643
    iput v2, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->x:I

    .line 644
    .line 645
    if-nez v4, :cond_f

    .line 646
    .line 647
    if-eqz v5, :cond_10

    .line 648
    .line 649
    :cond_f
    iget-object v2, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->k:Landroid/graphics/Matrix;

    .line 650
    .line 651
    int-to-float v3, v4

    .line 652
    int-to-float v4, v5

    .line 653
    invoke-virtual {v2, v3, v4}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 654
    .line 655
    .line 656
    invoke-virtual {v0}, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->d()V

    .line 657
    .line 658
    .line 659
    invoke-virtual {v0}, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->g()V

    .line 660
    .line 661
    .line 662
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 663
    .line 664
    .line 665
    :cond_10
    invoke-virtual {v0, v1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 666
    .line 667
    .line 668
    goto :goto_9

    .line 669
    :cond_11
    iput-boolean v3, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->y:Z

    .line 670
    .line 671
    invoke-virtual {v0}, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->g()V

    .line 672
    .line 673
    .line 674
    goto :goto_9

    .line 675
    :cond_12
    :goto_8
    iput-boolean v3, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->y:Z

    .line 676
    .line 677
    :goto_9
    return-void

    .line 678
    :pswitch_10
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 679
    .line 680
    check-cast v0, LR/e;

    .line 681
    .line 682
    iget-boolean v2, v0, LR/e;->y:Z

    .line 683
    .line 684
    if-nez v2, :cond_13

    .line 685
    .line 686
    goto/16 :goto_b

    .line 687
    .line 688
    :cond_13
    iget-boolean v2, v0, LR/e;->w:Z

    .line 689
    .line 690
    iget-object v4, v0, LR/e;->k:LR/a;

    .line 691
    .line 692
    if-eqz v2, :cond_14

    .line 693
    .line 694
    iput-boolean v3, v0, LR/e;->w:Z

    .line 695
    .line 696
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 697
    .line 698
    .line 699
    move-result-wide v5

    .line 700
    iput-wide v5, v4, LR/a;->e:J

    .line 701
    .line 702
    const-wide/16 v7, -0x1

    .line 703
    .line 704
    iput-wide v7, v4, LR/a;->g:J

    .line 705
    .line 706
    iput-wide v5, v4, LR/a;->f:J

    .line 707
    .line 708
    const/high16 v2, 0x3f000000    # 0.5f

    .line 709
    .line 710
    iput v2, v4, LR/a;->h:F

    .line 711
    .line 712
    :cond_14
    iget-wide v5, v4, LR/a;->g:J

    .line 713
    .line 714
    const-wide/16 v7, 0x0

    .line 715
    .line 716
    cmp-long v2, v5, v7

    .line 717
    .line 718
    if-lez v2, :cond_15

    .line 719
    .line 720
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 721
    .line 722
    .line 723
    move-result-wide v5

    .line 724
    iget-wide v9, v4, LR/a;->g:J

    .line 725
    .line 726
    iget v2, v4, LR/a;->i:I

    .line 727
    .line 728
    int-to-long v11, v2

    .line 729
    add-long/2addr v9, v11

    .line 730
    cmp-long v2, v5, v9

    .line 731
    .line 732
    if-lez v2, :cond_15

    .line 733
    .line 734
    goto :goto_a

    .line 735
    :cond_15
    invoke-virtual {v0}, LR/e;->h()Z

    .line 736
    .line 737
    .line 738
    move-result v2

    .line 739
    if-nez v2, :cond_16

    .line 740
    .line 741
    :goto_a
    iput-boolean v3, v0, LR/e;->y:Z

    .line 742
    .line 743
    goto :goto_b

    .line 744
    :cond_16
    iget-boolean v2, v0, LR/e;->x:Z

    .line 745
    .line 746
    iget-object v5, v0, LR/e;->m:Landroid/widget/ListView;

    .line 747
    .line 748
    if-eqz v2, :cond_17

    .line 749
    .line 750
    iput-boolean v3, v0, LR/e;->x:Z

    .line 751
    .line 752
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 753
    .line 754
    .line 755
    move-result-wide v9

    .line 756
    const/4 v15, 0x0

    .line 757
    const/16 v16, 0x0

    .line 758
    .line 759
    const/4 v13, 0x3

    .line 760
    const/4 v14, 0x0

    .line 761
    move-wide v11, v9

    .line 762
    invoke-static/range {v9 .. v16}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 763
    .line 764
    .line 765
    move-result-object v2

    .line 766
    invoke-virtual {v5, v2}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 767
    .line 768
    .line 769
    invoke-virtual {v2}, Landroid/view/MotionEvent;->recycle()V

    .line 770
    .line 771
    .line 772
    :cond_17
    iget-wide v2, v4, LR/a;->f:J

    .line 773
    .line 774
    cmp-long v6, v2, v7

    .line 775
    .line 776
    if-eqz v6, :cond_18

    .line 777
    .line 778
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 779
    .line 780
    .line 781
    move-result-wide v2

    .line 782
    invoke-virtual {v4, v2, v3}, LR/a;->a(J)F

    .line 783
    .line 784
    .line 785
    move-result v6

    .line 786
    const/high16 v7, -0x3f800000    # -4.0f

    .line 787
    .line 788
    mul-float v7, v7, v6

    .line 789
    .line 790
    mul-float v7, v7, v6

    .line 791
    .line 792
    const/high16 v8, 0x40800000    # 4.0f

    .line 793
    .line 794
    mul-float v6, v6, v8

    .line 795
    .line 796
    add-float/2addr v6, v7

    .line 797
    iget-wide v7, v4, LR/a;->f:J

    .line 798
    .line 799
    sub-long v7, v2, v7

    .line 800
    .line 801
    iput-wide v2, v4, LR/a;->f:J

    .line 802
    .line 803
    long-to-float v2, v7

    .line 804
    mul-float v2, v2, v6

    .line 805
    .line 806
    iget v3, v4, LR/a;->d:F

    .line 807
    .line 808
    mul-float v2, v2, v3

    .line 809
    .line 810
    float-to-int v2, v2

    .line 811
    iget-object v0, v0, LR/e;->A:Lm/d0;

    .line 812
    .line 813
    invoke-virtual {v0, v2}, Landroid/widget/AbsListView;->scrollListBy(I)V

    .line 814
    .line 815
    .line 816
    sget-object v0, LO/S;->a:Ljava/util/WeakHashMap;

    .line 817
    .line 818
    invoke-virtual {v5, v1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 819
    .line 820
    .line 821
    :goto_b
    return-void

    .line 822
    :cond_18
    new-instance v0, Ljava/lang/RuntimeException;

    .line 823
    .line 824
    const-string v2, "Cannot compute scroll delta before calling start()"

    .line 825
    .line 826
    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 827
    .line 828
    .line 829
    throw v0

    .line 830
    :pswitch_11
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 831
    .line 832
    check-cast v0, LM3/c;

    .line 833
    .line 834
    iget-boolean v3, v0, LM3/c;->g:Z

    .line 835
    .line 836
    if-eqz v3, :cond_19

    .line 837
    .line 838
    goto :goto_c

    .line 839
    :cond_19
    iget-boolean v3, v0, LM3/c;->h:Z

    .line 840
    .line 841
    if-eqz v3, :cond_1a

    .line 842
    .line 843
    iput-boolean v2, v0, LM3/c;->i:Z

    .line 844
    .line 845
    goto :goto_c

    .line 846
    :cond_1a
    iget-wide v3, v0, LM3/c;->j:J

    .line 847
    .line 848
    iput-boolean v2, v0, LM3/c;->h:Z

    .line 849
    .line 850
    new-instance v2, LM3/b;

    .line 851
    .line 852
    invoke-direct {v2, v1, v3, v4}, LM3/b;-><init>(LA3/h;J)V

    .line 853
    .line 854
    .line 855
    iget-object v0, v0, LM3/c;->b:Ljava/util/concurrent/ExecutorService;

    .line 856
    .line 857
    invoke-interface {v0, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 858
    .line 859
    .line 860
    :goto_c
    return-void

    .line 861
    :pswitch_12
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 862
    .line 863
    check-cast v0, Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 864
    .line 865
    iget-object v2, v0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->q:Landroid/widget/EditText;

    .line 866
    .line 867
    if-nez v2, :cond_1b

    .line 868
    .line 869
    goto :goto_e

    .line 870
    :cond_1b
    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 871
    .line 872
    .line 873
    move-result-object v2

    .line 874
    if-eqz v2, :cond_1c

    .line 875
    .line 876
    invoke-interface {v2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 877
    .line 878
    .line 879
    move-result-object v2

    .line 880
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 881
    .line 882
    .line 883
    move-result-object v2

    .line 884
    goto :goto_d

    .line 885
    :cond_1c
    const-string v2, ""

    .line 886
    .line 887
    :goto_d
    iget-object v3, v0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->K:LM3/k;

    .line 888
    .line 889
    if-eqz v3, :cond_1d

    .line 890
    .line 891
    iget-object v3, v3, LM3/k;->u:LM3/d;

    .line 892
    .line 893
    invoke-virtual {v3, v2}, Landroid/widget/Filter;->filter(Ljava/lang/CharSequence;)V

    .line 894
    .line 895
    .line 896
    :cond_1d
    iget-object v0, v0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->w:LM3/h;

    .line 897
    .line 898
    if-eqz v0, :cond_1e

    .line 899
    .line 900
    iget-object v0, v0, LM3/h;->v:LM3/d;

    .line 901
    .line 902
    invoke-virtual {v0, v2}, Landroid/widget/Filter;->filter(Ljava/lang/CharSequence;)V

    .line 903
    .line 904
    .line 905
    :cond_1e
    :goto_e
    return-void

    .line 906
    :pswitch_13
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 907
    .line 908
    move-object v2, v0

    .line 909
    check-cast v2, Landroidx/work/Worker;

    .line 910
    .line 911
    :try_start_4
    invoke-virtual {v2}, Landroidx/work/Worker;->doWork()LJ0/m;

    .line 912
    .line 913
    .line 914
    move-result-object v0

    .line 915
    iget-object v3, v2, Landroidx/work/Worker;->p:LS0/k;

    .line 916
    .line 917
    invoke-virtual {v3, v0}, LS0/k;->j(Ljava/lang/Object;)Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 918
    .line 919
    .line 920
    goto :goto_f

    .line 921
    :catchall_2
    move-exception v0

    .line 922
    iget-object v2, v2, Landroidx/work/Worker;->p:LS0/k;

    .line 923
    .line 924
    invoke-virtual {v2, v0}, LS0/k;->k(Ljava/lang/Throwable;)Z

    .line 925
    .line 926
    .line 927
    :goto_f
    return-void

    .line 928
    :pswitch_14
    sget-object v0, LO/S;->a:Ljava/util/WeakHashMap;

    .line 929
    .line 930
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 931
    .line 932
    check-cast v0, Lcom/anagh/openliquid/customui/SpinView;

    .line 933
    .line 934
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 935
    .line 936
    .line 937
    move-result v3

    .line 938
    if-nez v3, :cond_1f

    .line 939
    .line 940
    :try_start_5
    iget-object v0, v0, Lcom/anagh/openliquid/customui/SpinView;->A:Landroid/os/HandlerThread;

    .line 941
    .line 942
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2

    .line 943
    .line 944
    .line 945
    goto :goto_10

    .line 946
    :catch_2
    move-exception v0

    .line 947
    sget v2, Lcom/anagh/openliquid/customui/SpinView;->D:I

    .line 948
    .line 949
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 950
    .line 951
    .line 952
    goto :goto_10

    .line 953
    :cond_1f
    iget v3, v0, Lcom/anagh/openliquid/customui/SpinView;->z:I

    .line 954
    .line 955
    add-int/2addr v3, v2

    .line 956
    const v2, 0x7fffffff

    .line 957
    .line 958
    .line 959
    rem-int/2addr v3, v2

    .line 960
    iput v3, v0, Lcom/anagh/openliquid/customui/SpinView;->z:I

    .line 961
    .line 962
    invoke-virtual {v0}, Landroid/view/View;->postInvalidate()V

    .line 963
    .line 964
    .line 965
    iget-object v0, v0, Lcom/anagh/openliquid/customui/SpinView;->B:Landroid/os/Handler;

    .line 966
    .line 967
    sget v2, Lcom/anagh/openliquid/customui/SpinView;->D:I

    .line 968
    .line 969
    const/16 v2, 0x14

    .line 970
    .line 971
    int-to-long v2, v2

    .line 972
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 973
    .line 974
    .line 975
    :goto_10
    return-void

    .line 976
    :pswitch_15
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 977
    .line 978
    check-cast v0, Landroidx/viewpager/widget/ViewPager;

    .line 979
    .line 980
    invoke-virtual {v0, v3}, Landroidx/viewpager/widget/ViewPager;->setScrollState(I)V

    .line 981
    .line 982
    .line 983
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->p()V

    .line 984
    .line 985
    .line 986
    return-void

    .line 987
    :pswitch_16
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 988
    .line 989
    check-cast v0, LD1/b;

    .line 990
    .line 991
    invoke-virtual {v0}, LD1/b;->r()V

    .line 992
    .line 993
    .line 994
    return-void

    .line 995
    :pswitch_17
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 996
    .line 997
    check-cast v0, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;

    .line 998
    .line 999
    new-instance v2, Landroid/graphics/Rect;

    .line 1000
    .line 1001
    invoke-direct {v2, v3, v3, v3, v3}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 1002
    .line 1003
    .line 1004
    iget-object v4, v0, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;->b0:Landroid/graphics/Rect;

    .line 1005
    .line 1006
    invoke-virtual {v2, v4}, Landroid/graphics/Rect;->equals(Ljava/lang/Object;)Z

    .line 1007
    .line 1008
    .line 1009
    move-result v5

    .line 1010
    if-nez v5, :cond_20

    .line 1011
    .line 1012
    invoke-virtual {v4, v2}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 1013
    .line 1014
    .line 1015
    iget v4, v2, Landroid/graphics/Rect;->top:I

    .line 1016
    .line 1017
    iget v2, v2, Landroid/graphics/Rect;->bottom:I

    .line 1018
    .line 1019
    invoke-virtual {v0, v3, v4, v3, v2}, Landroid/view/View;->setPadding(IIII)V

    .line 1020
    .line 1021
    .line 1022
    invoke-virtual {v0, v3, v3, v3, v3}, Landroid/view/View;->setPadding(IIII)V

    .line 1023
    .line 1024
    .line 1025
    :cond_20
    return-void

    .line 1026
    :pswitch_18
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 1027
    .line 1028
    check-cast v0, Lcom/google/android/gms/internal/ads/Kc;

    .line 1029
    .line 1030
    if-eqz v0, :cond_21

    .line 1031
    .line 1032
    :try_start_6
    invoke-interface {v0, v2}, Lcom/google/android/gms/internal/ads/Kc;->D(I)V
    :try_end_6
    .catch Landroid/os/RemoteException; {:try_start_6 .. :try_end_6} :catch_3

    .line 1033
    .line 1034
    .line 1035
    goto :goto_11

    .line 1036
    :catch_3
    move-exception v0

    .line 1037
    const-string v2, "#007 Could not call remote method."

    .line 1038
    .line 1039
    invoke-static {v2, v0}, LE1/k;->i(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 1040
    .line 1041
    .line 1042
    :cond_21
    :goto_11
    return-void

    .line 1043
    :pswitch_19
    iget-object v2, v1, LA3/h;->l:Ljava/lang/Object;

    .line 1044
    .line 1045
    check-cast v2, LB1/M0;

    .line 1046
    .line 1047
    iget-object v2, v2, LB1/M0;->k:Lcom/google/android/gms/internal/ads/J9;

    .line 1048
    .line 1049
    if-eqz v2, :cond_22

    .line 1050
    .line 1051
    :try_start_7
    sget-object v3, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 1052
    .line 1053
    invoke-interface {v2, v3}, Lcom/google/android/gms/internal/ads/J9;->I1(Ljava/util/List;)V
    :try_end_7
    .catch Landroid/os/RemoteException; {:try_start_7 .. :try_end_7} :catch_4

    .line 1054
    .line 1055
    .line 1056
    goto :goto_12

    .line 1057
    :catch_4
    invoke-static {v0}, LE1/k;->j(I)Z

    .line 1058
    .line 1059
    .line 1060
    :cond_22
    :goto_12
    return-void

    .line 1061
    :pswitch_1a
    iget-object v3, v1, LA3/h;->l:Ljava/lang/Object;

    .line 1062
    .line 1063
    check-cast v3, LB1/L0;

    .line 1064
    .line 1065
    iget-object v3, v3, LB1/L0;->k:LB1/x;

    .line 1066
    .line 1067
    if-eqz v3, :cond_23

    .line 1068
    .line 1069
    :try_start_8
    invoke-interface {v3, v2}, LB1/x;->D(I)V
    :try_end_8
    .catch Landroid/os/RemoteException; {:try_start_8 .. :try_end_8} :catch_5

    .line 1070
    .line 1071
    .line 1072
    goto :goto_13

    .line 1073
    :catch_5
    invoke-static {v0}, LE1/k;->j(I)Z

    .line 1074
    .line 1075
    .line 1076
    :cond_23
    :goto_13
    return-void

    .line 1077
    :pswitch_1b
    iget-object v3, v1, LA3/h;->l:Ljava/lang/Object;

    .line 1078
    .line 1079
    check-cast v3, LB1/J0;

    .line 1080
    .line 1081
    iget-object v3, v3, LB1/J0;->k:LB1/K0;

    .line 1082
    .line 1083
    iget-object v3, v3, LB1/K0;->k:LB1/x;

    .line 1084
    .line 1085
    if-eqz v3, :cond_24

    .line 1086
    .line 1087
    :try_start_9
    invoke-interface {v3, v2}, LB1/x;->D(I)V
    :try_end_9
    .catch Landroid/os/RemoteException; {:try_start_9 .. :try_end_9} :catch_6

    .line 1088
    .line 1089
    .line 1090
    goto :goto_14

    .line 1091
    :catch_6
    invoke-static {v0}, LE1/k;->j(I)Z

    .line 1092
    .line 1093
    .line 1094
    :cond_24
    :goto_14
    return-void

    .line 1095
    :pswitch_1c
    iget-object v0, v1, LA3/h;->l:Ljava/lang/Object;

    .line 1096
    .line 1097
    check-cast v0, LA3/i;

    .line 1098
    .line 1099
    invoke-virtual {v0, v3}, LA3/i;->l(I)V

    .line 1100
    .line 1101
    .line 1102
    return-void

    .line 1103
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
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
