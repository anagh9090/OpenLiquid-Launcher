.class public final synthetic LB3/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LB3/w;->k:I

    iput-object p2, p0, LB3/w;->l:Ljava/lang/Object;

    iput-object p3, p0, LB3/w;->m:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 8

    .line 1
    const/4 p1, 0x0

    .line 2
    const/4 v0, -0x1

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    iget-object v3, p0, LB3/w;->l:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v4, p0, LB3/w;->m:Ljava/lang/Object;

    .line 8
    .line 9
    iget v5, p0, LB3/w;->k:I

    .line 10
    .line 11
    packed-switch v5, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    check-cast v4, Landroid/content/Intent;

    .line 15
    .line 16
    check-cast v3, Lw3/d0;

    .line 17
    .line 18
    iget-object p1, v3, Lw3/d0;->a:Landroid/content/Context;

    .line 19
    .line 20
    :try_start_0
    invoke-virtual {v3}, Lw3/d0;->a()V

    .line 21
    .line 22
    .line 23
    const v0, 0x10808000

    .line 24
    .line 25
    .line 26
    invoke-virtual {v4, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v4}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catch_0
    invoke-static {p1}, Lw3/d0;->d(Landroid/content/Context;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    return-void

    .line 37
    :pswitch_0
    check-cast v4, Landroid/content/pm/ShortcutInfo;

    .line 38
    .line 39
    check-cast v3, Lt3/e;

    .line 40
    .line 41
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    :try_start_1
    sget-boolean p1, Lcom/anagh/openliquid/internal/f3;->e:Z

    .line 45
    .line 46
    if-eqz p1, :cond_0

    .line 47
    .line 48
    iget-object p1, v3, Lt3/e;->b1:Landroid/content/pm/LauncherApps;

    .line 49
    .line 50
    invoke-static {p1, v4}, LQ/a;->j(Landroid/content/pm/LauncherApps;Landroid/content/pm/ShortcutInfo;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    .line 52
    .line 53
    iget-object p1, v3, Lt3/e;->v1:LB3/l;

    .line 54
    .line 55
    :try_start_2
    invoke-virtual {v3, p1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 56
    .line 57
    .line 58
    const-wide/16 v0, 0x2b1

    .line 59
    .line 60
    invoke-virtual {v3, p1, v0, v1}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :catchall_0
    iget-object p1, v3, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 65
    .line 66
    const v0, 0x7f12002e

    .line 67
    .line 68
    .line 69
    invoke-static {p1, v0, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 74
    .line 75
    .line 76
    :cond_0
    :goto_1
    return-void

    .line 77
    :pswitch_1
    check-cast v3, Lt3/e;

    .line 78
    .line 79
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    check-cast v4, Lcom/anagh/openliquid/internal/a2;

    .line 83
    .line 84
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/a2;->getLabel()Ljava/lang/CharSequence;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/a2;->getAppWidgetId()I

    .line 88
    .line 89
    .line 90
    iget-object p1, v3, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 91
    .line 92
    invoke-virtual {p1, v4}, Lcom/anagh/openliquid/internal/Launcher;->showPopupToChangeLabel(Lcom/anagh/openliquid/internal/a2;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v3}, Lt3/e;->m0()V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :pswitch_2
    check-cast v3, Lp3/j;

    .line 100
    .line 101
    iget-object p1, v3, Lp3/j;->s:Lp3/i;

    .line 102
    .line 103
    if-eqz p1, :cond_7

    .line 104
    .line 105
    check-cast v4, Lp3/h;

    .line 106
    .line 107
    invoke-virtual {v4}, Lr0/e0;->h()I

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    if-eq p1, v0, :cond_7

    .line 112
    .line 113
    iget-object v0, v3, Lp3/j;->s:Lp3/i;

    .line 114
    .line 115
    check-cast v0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 116
    .line 117
    iget-object v2, v0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;->f0:Lo3/f;

    .line 118
    .line 119
    if-eqz v2, :cond_7

    .line 120
    .line 121
    if-ltz p1, :cond_7

    .line 122
    .line 123
    iget-object v2, v0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;->b0:Ljava/util/ArrayList;

    .line 124
    .line 125
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    if-ge p1, v3, :cond_7

    .line 130
    .line 131
    iget-object v0, v0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;->f0:Lo3/f;

    .line 132
    .line 133
    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    check-cast p1, Lr3/b;

    .line 138
    .line 139
    iget-object p1, p1, Lr3/b;->c:Ljava/util/ArrayList;

    .line 140
    .line 141
    check-cast v0, Lo3/d;

    .line 142
    .line 143
    iget-object v2, v0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 144
    .line 145
    if-nez v2, :cond_4

    .line 146
    .line 147
    const v2, 0x7f0a03e1

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    check-cast v2, Landroid/view/ViewStub;

    .line 155
    .line 156
    if-eqz v2, :cond_1

    .line 157
    .line 158
    invoke-virtual {v2}, Landroid/view/ViewStub;->inflate()Landroid/view/View;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    instance-of v3, v2, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 163
    .line 164
    if-eqz v3, :cond_2

    .line 165
    .line 166
    check-cast v2, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 167
    .line 168
    iput-object v2, v0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 169
    .line 170
    goto :goto_2

    .line 171
    :cond_1
    const v2, 0x7f0a0263

    .line 172
    .line 173
    .line 174
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    check-cast v2, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 179
    .line 180
    iput-object v2, v0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 181
    .line 182
    :cond_2
    :goto_2
    iget-object v2, v0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 183
    .line 184
    if-eqz v2, :cond_4

    .line 185
    .line 186
    const/16 v3, 0x8

    .line 187
    .line 188
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 189
    .line 190
    .line 191
    iget-object v2, v0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 192
    .line 193
    if-eqz v2, :cond_4

    .line 194
    .line 195
    iget v2, v2, Lcom/anagh/openliquid/internal/Launcher;->screenHeight:I

    .line 196
    .line 197
    if-lez v2, :cond_4

    .line 198
    .line 199
    iget-object v2, v0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 200
    .line 201
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    check-cast v2, Landroidx/constraintlayout/widget/d;

    .line 206
    .line 207
    if-eqz v2, :cond_3

    .line 208
    .line 209
    iget v3, v2, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 210
    .line 211
    iget-object v4, v0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 212
    .line 213
    iget v4, v4, Lcom/anagh/openliquid/internal/Launcher;->screenHeight:I

    .line 214
    .line 215
    if-eq v3, v4, :cond_3

    .line 216
    .line 217
    iput v4, v2, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 218
    .line 219
    iget-object v3, v0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 220
    .line 221
    invoke-virtual {v3, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 222
    .line 223
    .line 224
    :cond_3
    iget-object v2, v0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 225
    .line 226
    iget-object v3, v0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 227
    .line 228
    iget-boolean v3, v3, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 229
    .line 230
    invoke-virtual {v2, v3}, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->setDarkMode(Z)V

    .line 231
    .line 232
    .line 233
    :cond_4
    iget-object v2, v0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 234
    .line 235
    if-eqz v2, :cond_5

    .line 236
    .line 237
    iget-boolean v3, v0, Lo3/d;->u:Z

    .line 238
    .line 239
    if-nez v3, :cond_5

    .line 240
    .line 241
    iput-boolean v1, v0, Lo3/d;->u:Z

    .line 242
    .line 243
    new-instance v3, LB3/r;

    .line 244
    .line 245
    invoke-direct {v3, v0, v1}, LB3/r;-><init>(Landroid/view/ViewGroup;I)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v2, v3}, LA3/f;->a(LA3/d;)V

    .line 249
    .line 250
    .line 251
    iget-object v1, v0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 252
    .line 253
    new-instance v2, LB3/o;

    .line 254
    .line 255
    const/4 v3, 0x6

    .line 256
    invoke-direct {v2, v0, v3}, LB3/o;-><init>(Landroid/view/KeyEvent$Callback;I)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->setOnAddWidgetButtonClickListener(Lo3/e;)V

    .line 260
    .line 261
    .line 262
    :cond_5
    iget-object v0, v0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 263
    .line 264
    if-nez v0, :cond_6

    .line 265
    .line 266
    goto :goto_3

    .line 267
    :cond_6
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->setWidgetsAppStyleList(Ljava/util/ArrayList;)V

    .line 268
    .line 269
    .line 270
    new-instance p1, LB3/l;

    .line 271
    .line 272
    const/16 v1, 0x1a

    .line 273
    .line 274
    invoke-direct {p1, v1, v0}, LB3/l;-><init>(ILjava/lang/Object;)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v0, p1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 278
    .line 279
    .line 280
    :cond_7
    :goto_3
    return-void

    .line 281
    :pswitch_3
    check-cast v3, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;

    .line 282
    .line 283
    iget-object p1, v3, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->f0:Ljava/lang/String;

    .line 284
    .line 285
    check-cast v4, LP3/f;

    .line 286
    .line 287
    iget-object v0, v4, LP3/f;->a:Ljava/lang/String;

    .line 288
    .line 289
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result p1

    .line 293
    if-nez p1, :cond_8

    .line 294
    .line 295
    iget-object p1, v4, LP3/f;->a:Ljava/lang/String;

    .line 296
    .line 297
    iput-object p1, v3, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->f0:Ljava/lang/String;

    .line 298
    .line 299
    invoke-virtual {v3}, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->H()V

    .line 300
    .line 301
    .line 302
    invoke-virtual {v3}, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->F()V

    .line 303
    .line 304
    .line 305
    :cond_8
    return-void

    .line 306
    :pswitch_4
    sget p1, Lcom/anagh/openliquid/activity/ProtectAppsActivity;->e0:I

    .line 307
    .line 308
    check-cast v3, Lcom/anagh/openliquid/activity/ProtectAppsActivity;

    .line 309
    .line 310
    check-cast v4, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 311
    .line 312
    invoke-virtual {v3, v4}, Lcom/anagh/openliquid/activity/ProtectAppsActivity;->O(Lcom/anagh/openliquid/internal/util/TextViewCustomFont;)V

    .line 313
    .line 314
    .line 315
    return-void

    .line 316
    :pswitch_5
    check-cast v3, Lcom/anagh/openliquid/internal/leftpage/widgets/l0;

    .line 317
    .line 318
    iget-object p1, v3, Lcom/anagh/openliquid/internal/leftpage/widgets/l0;->q:Lcom/anagh/openliquid/internal/appslibrary/m;

    .line 319
    .line 320
    iget-object v0, p1, Lcom/anagh/openliquid/internal/appslibrary/m;->k:Ljava/lang/Object;

    .line 321
    .line 322
    check-cast v0, Landroid/app/Dialog;

    .line 323
    .line 324
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 325
    .line 326
    .line 327
    check-cast v4, LD3/q;

    .line 328
    .line 329
    iget-object p1, p1, Lcom/anagh/openliquid/internal/appslibrary/m;->l:Ljava/lang/Object;

    .line 330
    .line 331
    check-cast p1, Lcom/anagh/openliquid/internal/leftpage/widgets/p0;

    .line 332
    .line 333
    sget v0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->t1:I

    .line 334
    .line 335
    iget-object v0, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/p0;->m:Landroid/view/KeyEvent$Callback;

    .line 336
    .line 337
    check-cast v0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;

    .line 338
    .line 339
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    sget-object v2, Lcom/anagh/openliquid/internal/leftpage/widgets/m0;->a:[Ljava/lang/String;

    .line 344
    .line 345
    iget-object v2, v4, LD3/q;->c:Ljava/lang/String;

    .line 346
    .line 347
    iget v3, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/p0;->l:I

    .line 348
    .line 349
    if-ltz v3, :cond_c

    .line 350
    .line 351
    const/4 v4, 0x4

    .line 352
    if-lt v3, v4, :cond_9

    .line 353
    .line 354
    goto :goto_5

    .line 355
    :cond_9
    iget p1, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/p0;->k:I

    .line 356
    .line 357
    invoke-static {v1, p1}, Lcom/anagh/openliquid/internal/leftpage/widgets/m0;->c(Landroid/content/Context;I)[Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v4

    .line 361
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 362
    .line 363
    .line 364
    move-result v5

    .line 365
    if-eqz v5, :cond_a

    .line 366
    .line 367
    const-string v5, "LOCAL"

    .line 368
    .line 369
    goto :goto_4

    .line 370
    :cond_a
    move-object v5, v2

    .line 371
    :goto_4
    aput-object v5, v4, v3

    .line 372
    .line 373
    if-gtz p1, :cond_b

    .line 374
    .line 375
    goto :goto_5

    .line 376
    :cond_b
    invoke-virtual {v4}, [Ljava/lang/String;->clone()Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v4

    .line 380
    check-cast v4, [Ljava/lang/String;

    .line 381
    .line 382
    sget-object v5, Lcom/anagh/openliquid/internal/leftpage/widgets/m0;->b:Ljava/util/concurrent/ConcurrentHashMap;

    .line 383
    .line 384
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 385
    .line 386
    .line 387
    move-result-object v6

    .line 388
    invoke-virtual {v4}, [Ljava/lang/String;->clone()Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    move-result-object v7

    .line 392
    check-cast v7, [Ljava/lang/String;

    .line 393
    .line 394
    invoke-virtual {v5, v6, v7}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 398
    .line 399
    .line 400
    move-result-object v1

    .line 401
    sget-object v5, Lcom/anagh/openliquid/internal/f3;->o:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 402
    .line 403
    new-instance v6, Lcom/anagh/openliquid/internal/leftpage/widgets/B;

    .line 404
    .line 405
    const/4 v7, 0x2

    .line 406
    invoke-direct {v6, v4, v1, p1, v7}, Lcom/anagh/openliquid/internal/leftpage/widgets/B;-><init>(Ljava/lang/Object;Landroid/content/Context;II)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v5, v6}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 410
    .line 411
    .line 412
    :cond_c
    :goto_5
    iget-object p1, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->q1:[Ljava/lang/String;

    .line 413
    .line 414
    aput-object v2, p1, v3

    .line 415
    .line 416
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->J0()V

    .line 417
    .line 418
    .line 419
    return-void

    .line 420
    :pswitch_6
    check-cast v3, [Z

    .line 421
    .line 422
    aget-boolean p1, v3, v2

    .line 423
    .line 424
    xor-int/2addr p1, v1

    .line 425
    aput-boolean p1, v3, v2

    .line 426
    .line 427
    check-cast v4, Lcom/anagh/openliquid/internal/leftpage/widgets/v;

    .line 428
    .line 429
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/leftpage/widgets/v;->run()V

    .line 430
    .line 431
    .line 432
    return-void

    .line 433
    :pswitch_7
    check-cast v3, LQ3/n;

    .line 434
    .line 435
    iget-object v0, v3, LQ3/n;->b:LP3/n;

    .line 436
    .line 437
    iget-object v5, v0, LP3/n;->c:Ljava/lang/String;

    .line 438
    .line 439
    check-cast v4, Ljava/lang/String;

    .line 440
    .line 441
    invoke-static {v5, v4}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 442
    .line 443
    .line 444
    move-result v5

    .line 445
    if-eqz v5, :cond_e

    .line 446
    .line 447
    iget-object v5, v0, LP3/n;->d:Ljava/lang/String;

    .line 448
    .line 449
    if-eqz v5, :cond_d

    .line 450
    .line 451
    goto :goto_6

    .line 452
    :cond_d
    const/4 v5, 0x0

    .line 453
    goto :goto_7

    .line 454
    :cond_e
    :goto_6
    const/4 v5, 0x1

    .line 455
    :goto_7
    iput-object v4, v0, LP3/n;->c:Ljava/lang/String;

    .line 456
    .line 457
    iput-object p1, v0, LP3/n;->d:Ljava/lang/String;

    .line 458
    .line 459
    if-eqz v5, :cond_10

    .line 460
    .line 461
    iput-boolean v1, v0, LP3/n;->e:Z

    .line 462
    .line 463
    invoke-static {v4}, LP3/g;->c(Ljava/lang/String;)LP3/l;

    .line 464
    .line 465
    .line 466
    move-result-object p1

    .line 467
    if-eqz p1, :cond_f

    .line 468
    .line 469
    iget v2, p1, LP3/l;->s:I

    .line 470
    .line 471
    :cond_f
    iput v2, v0, LP3/n;->o:I

    .line 472
    .line 473
    invoke-virtual {v0}, LP3/n;->d()V

    .line 474
    .line 475
    .line 476
    :cond_10
    if-eqz v5, :cond_11

    .line 477
    .line 478
    const/4 p1, 0x7

    .line 479
    invoke-virtual {v0, p1}, LP3/n;->f(I)V

    .line 480
    .line 481
    .line 482
    :cond_11
    invoke-virtual {v3, v0}, LQ3/n;->b(LP3/n;)V

    .line 483
    .line 484
    .line 485
    return-void

    .line 486
    :pswitch_8
    check-cast v3, LO3/e;

    .line 487
    .line 488
    iget-object p1, v3, LO3/e;->s:LB3/o;

    .line 489
    .line 490
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 491
    .line 492
    .line 493
    sget v1, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->k0:I

    .line 494
    .line 495
    iget-object p1, p1, LB3/o;->l:Landroid/view/KeyEvent$Callback;

    .line 496
    .line 497
    check-cast p1, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;

    .line 498
    .line 499
    new-instance v1, Landroid/content/Intent;

    .line 500
    .line 501
    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    .line 502
    .line 503
    .line 504
    check-cast v4, LP3/l;

    .line 505
    .line 506
    iget-object v2, v4, LP3/l;->a:Ljava/lang/String;

    .line 507
    .line 508
    const-string v3, "extra_selected_theme_id"

    .line 509
    .line 510
    invoke-virtual {v1, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 511
    .line 512
    .line 513
    invoke-virtual {p1, v0, v1}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    .line 514
    .line 515
    .line 516
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 517
    .line 518
    .line 519
    const v0, 0x7f010029

    .line 520
    .line 521
    .line 522
    const v1, 0x7f010028

    .line 523
    .line 524
    .line 525
    invoke-virtual {p1, v0, v1}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 526
    .line 527
    .line 528
    return-void

    .line 529
    :pswitch_9
    check-cast v3, LO3/b;

    .line 530
    .line 531
    iget-object p1, v3, LO3/b;->r:Lcom/anagh/openliquid/themestudio/i;

    .line 532
    .line 533
    iget-object p1, p1, Lcom/anagh/openliquid/themestudio/i;->l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 534
    .line 535
    iget-object v0, p1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 536
    .line 537
    check-cast v4, LP3/l;

    .line 538
    .line 539
    invoke-virtual {v0, v4}, LP3/n;->a(LP3/l;)V

    .line 540
    .line 541
    .line 542
    invoke-virtual {p1}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->O()V

    .line 543
    .line 544
    .line 545
    iget-object p1, p1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->x0:LO3/b;

    .line 546
    .line 547
    iget-object v0, v4, LP3/l;->a:Ljava/lang/String;

    .line 548
    .line 549
    invoke-virtual {p1, v0}, LO3/b;->u(Ljava/lang/String;)V

    .line 550
    .line 551
    .line 552
    return-void

    .line 553
    :pswitch_a
    check-cast v3, Landroid/content/Context;

    .line 554
    .line 555
    invoke-static {v3}, Lcom/bumptech/glide/d;->J(Landroid/content/Context;)V

    .line 556
    .line 557
    .line 558
    check-cast v4, Landroidx/appcompat/app/h;

    .line 559
    .line 560
    invoke-static {v4}, Lcom/bumptech/glide/d;->N(Landroid/app/Dialog;)V

    .line 561
    .line 562
    .line 563
    return-void

    .line 564
    :pswitch_b
    check-cast v3, Landroidx/appcompat/app/h;

    .line 565
    .line 566
    invoke-virtual {v3}, Landroidx/appcompat/app/h;->dismiss()V

    .line 567
    .line 568
    .line 569
    check-cast v4, Ljava/lang/Runnable;

    .line 570
    .line 571
    if-eqz v4, :cond_12

    .line 572
    .line 573
    invoke-interface {v4}, Ljava/lang/Runnable;->run()V

    .line 574
    .line 575
    .line 576
    :cond_12
    return-void

    .line 577
    :pswitch_c
    check-cast v3, Landroidx/appcompat/app/h;

    .line 578
    .line 579
    invoke-virtual {v3}, Landroidx/appcompat/app/h;->dismiss()V

    .line 580
    .line 581
    .line 582
    check-cast v4, Lcom/anagh/openliquid/internal/s1;

    .line 583
    .line 584
    if-eqz v4, :cond_13

    .line 585
    .line 586
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/s1;->run()V

    .line 587
    .line 588
    .line 589
    :cond_13
    return-void

    .line 590
    :pswitch_d
    check-cast v3, Landroidx/appcompat/app/h;

    .line 591
    .line 592
    invoke-virtual {v3}, Landroidx/appcompat/app/h;->dismiss()V

    .line 593
    .line 594
    .line 595
    check-cast v4, LD3/n;

    .line 596
    .line 597
    invoke-virtual {v4}, LD3/n;->run()V

    .line 598
    .line 599
    .line 600
    return-void

    .line 601
    :pswitch_e
    check-cast v3, Landroidx/appcompat/app/h;

    .line 602
    .line 603
    invoke-virtual {v3}, Landroidx/appcompat/app/h;->dismiss()V

    .line 604
    .line 605
    .line 606
    check-cast v4, Lcom/anagh/openliquid/internal/s1;

    .line 607
    .line 608
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/s1;->run()V

    .line 609
    .line 610
    .line 611
    return-void

    .line 612
    :pswitch_f
    check-cast v3, Landroidx/appcompat/widget/AppCompatEditText;

    .line 613
    .line 614
    invoke-static {v3}, Lcom/bumptech/glide/d;->y(Landroid/view/View;)V

    .line 615
    .line 616
    .line 617
    check-cast v4, Landroidx/appcompat/app/h;

    .line 618
    .line 619
    invoke-static {v4}, Lcom/bumptech/glide/d;->N(Landroid/app/Dialog;)V

    .line 620
    .line 621
    .line 622
    return-void

    .line 623
    :pswitch_10
    check-cast v4, LB3/y;

    .line 624
    .line 625
    check-cast v3, LB3/x;

    .line 626
    .line 627
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 628
    .line 629
    .line 630
    :try_start_3
    invoke-virtual {v4}, Lr0/e0;->h()I

    .line 631
    .line 632
    .line 633
    move-result v4

    .line 634
    if-ne v4, v0, :cond_14

    .line 635
    .line 636
    goto :goto_b

    .line 637
    :cond_14
    iget-object v0, v3, LB3/x;->p:Ls3/h;

    .line 638
    .line 639
    if-eqz v0, :cond_17

    .line 640
    .line 641
    iget-object v5, v0, Ls3/h;->b:Ljava/util/ArrayList;

    .line 642
    .line 643
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 644
    .line 645
    .line 646
    move-result v6

    .line 647
    if-ge v4, v6, :cond_17

    .line 648
    .line 649
    if-gez v4, :cond_15

    .line 650
    .line 651
    goto :goto_8

    .line 652
    :cond_15
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 653
    .line 654
    .line 655
    move-result-object v4

    .line 656
    check-cast v4, Ls3/f;

    .line 657
    .line 658
    if-nez v4, :cond_16

    .line 659
    .line 660
    goto :goto_8

    .line 661
    :cond_16
    iget-object v0, v0, Ls3/h;->d:Ljava/util/HashMap;

    .line 662
    .line 663
    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 664
    .line 665
    .line 666
    move-result-object v0

    .line 667
    check-cast v0, Ljava/util/ArrayList;

    .line 668
    .line 669
    goto :goto_9

    .line 670
    :cond_17
    :goto_8
    move-object v0, p1

    .line 671
    :goto_9
    iget-object v3, v3, LB3/x;->t:Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;

    .line 672
    .line 673
    if-eqz v3, :cond_1b

    .line 674
    .line 675
    if-eqz v0, :cond_1b

    .line 676
    .line 677
    iget-object v4, v3, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;->V:Lcom/anagh/openliquid/internal/Launcher;

    .line 678
    .line 679
    if-nez v4, :cond_18

    .line 680
    .line 681
    goto :goto_a

    .line 682
    :cond_18
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/Launcher;->ensureWidgetsAppStyle()Lcom/anagh/openliquid/internal/widget/view/SlidingUpWidgetsCellAppStyle;

    .line 683
    .line 684
    .line 685
    move-result-object p1

    .line 686
    if-eqz p1, :cond_19

    .line 687
    .line 688
    iget-boolean v4, v3, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;->r0:Z

    .line 689
    .line 690
    if-nez v4, :cond_19

    .line 691
    .line 692
    iput-boolean v1, v3, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;->r0:Z

    .line 693
    .line 694
    new-instance v1, LB3/o;

    .line 695
    .line 696
    invoke-direct {v1, v3, v2}, LB3/o;-><init>(Landroid/view/KeyEvent$Callback;I)V

    .line 697
    .line 698
    .line 699
    invoke-virtual {p1, v1}, Lcom/anagh/openliquid/internal/widget/view/SlidingUpWidgetsCellAppStyle;->setOnAddWidgetButtonClickListener(LD3/A;)V

    .line 700
    .line 701
    .line 702
    new-instance v1, LB3/r;

    .line 703
    .line 704
    invoke-direct {v1, v3, v2}, LB3/r;-><init>(Landroid/view/ViewGroup;I)V

    .line 705
    .line 706
    .line 707
    invoke-virtual {p1, v1}, LA3/f;->a(LA3/d;)V

    .line 708
    .line 709
    .line 710
    :cond_19
    :goto_a
    if-nez p1, :cond_1a

    .line 711
    .line 712
    goto :goto_b

    .line 713
    :cond_1a
    invoke-virtual {p1, v0, v3, v3}, Lcom/anagh/openliquid/internal/widget/view/SlidingUpWidgetsCellAppStyle;->w(Ljava/util/ArrayList;Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;)V

    .line 714
    .line 715
    .line 716
    new-instance v0, LB3/l;

    .line 717
    .line 718
    invoke-direct {v0, v2, p1}, LB3/l;-><init>(ILjava/lang/Object;)V

    .line 719
    .line 720
    .line 721
    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 722
    .line 723
    .line 724
    goto :goto_b

    .line 725
    :catchall_1
    move-exception p1

    .line 726
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 727
    .line 728
    .line 729
    :cond_1b
    :goto_b
    return-void

    .line 730
    nop

    .line 731
    :pswitch_data_0
    .packed-switch 0x0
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
