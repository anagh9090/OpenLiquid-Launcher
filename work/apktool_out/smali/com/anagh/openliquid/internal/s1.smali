.class public final synthetic Lcom/anagh/openliquid/internal/s1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/internal/s1;->k:I

    iput-object p2, p0, Lcom/anagh/openliquid/internal/s1;->l:Ljava/lang/Object;

    iput-object p3, p0, Lcom/anagh/openliquid/internal/s1;->m:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a()V
    .locals 12

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/s1;->l:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v2, v0

    .line 4
    check-cast v2, Lcom/anagh/openliquid/internal/LauncherModel;

    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/s1;->m:Ljava/lang/Object;

    .line 7
    .line 8
    move-object v6, v0

    .line 9
    check-cast v6, Lcom/anagh/openliquid/internal/x1;

    .line 10
    .line 11
    sget-object v0, Lcom/anagh/openliquid/internal/LauncherModel;->A:Landroid/os/HandlerThread;

    .line 12
    .line 13
    invoke-static {}, Lw3/M;->N()V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lw3/p;->c()V

    .line 17
    .line 18
    .line 19
    iget-object v0, v2, Lcom/anagh/openliquid/internal/LauncherModel;->x:Lcom/anagh/openliquid/internal/X0;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/X0;->D()V

    .line 22
    .line 23
    .line 24
    new-instance v4, Ljava/util/HashMap;

    .line 25
    .line 26
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 27
    .line 28
    .line 29
    new-instance v0, Ljava/util/HashMap;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 32
    .line 33
    .line 34
    new-instance v5, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 37
    .line 38
    .line 39
    sget-object v1, Lcom/anagh/openliquid/internal/LauncherModel;->E:Ljava/lang/Object;

    .line 40
    .line 41
    monitor-enter v1

    .line 42
    :try_start_0
    sget-object v3, Lcom/anagh/openliquid/internal/LauncherModel;->F:Lw3/Q;

    .line 43
    .line 44
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    const/4 v7, 0x0

    .line 48
    const/4 v8, 0x0

    .line 49
    :goto_0
    invoke-virtual {v3}, Landroid/util/LongSparseArray;->size()I

    .line 50
    .line 51
    .line 52
    move-result v9

    .line 53
    if-ge v8, v9, :cond_2

    .line 54
    .line 55
    add-int/lit8 v9, v8, 0x1

    .line 56
    .line 57
    invoke-virtual {v3, v8}, Landroid/util/LongSparseArray;->valueAt(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v8

    .line 61
    check-cast v8, Lcom/anagh/openliquid/internal/i1;

    .line 62
    .line 63
    instance-of v10, v8, Lcom/anagh/openliquid/internal/W2;

    .line 64
    .line 65
    if-eqz v10, :cond_1

    .line 66
    .line 67
    move-object v10, v8

    .line 68
    check-cast v10, Lcom/anagh/openliquid/internal/W2;

    .line 69
    .line 70
    iget v11, v8, Lcom/anagh/openliquid/internal/i1;->l:I

    .line 71
    .line 72
    if-nez v11, :cond_1

    .line 73
    .line 74
    iget-object v8, v8, Lcom/anagh/openliquid/internal/i1;->A:Lcom/anagh/openliquid/internal/compat/q;

    .line 75
    .line 76
    if-eqz v8, :cond_1

    .line 77
    .line 78
    iget-object v8, v2, Lcom/anagh/openliquid/internal/LauncherModel;->x:Lcom/anagh/openliquid/internal/X0;

    .line 79
    .line 80
    invoke-virtual {v10, v8}, Lcom/anagh/openliquid/internal/W2;->i(Lcom/anagh/openliquid/internal/X0;)V

    .line 81
    .line 82
    .line 83
    iget-object v8, v10, Lcom/anagh/openliquid/internal/i1;->A:Lcom/anagh/openliquid/internal/compat/q;

    .line 84
    .line 85
    invoke-virtual {v4, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v8

    .line 89
    check-cast v8, Ljava/util/ArrayList;

    .line 90
    .line 91
    if-nez v8, :cond_0

    .line 92
    .line 93
    new-instance v8, Ljava/util/ArrayList;

    .line 94
    .line 95
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 96
    .line 97
    .line 98
    iget-object v11, v10, Lcom/anagh/openliquid/internal/i1;->A:Lcom/anagh/openliquid/internal/compat/q;

    .line 99
    .line 100
    invoke-virtual {v4, v11, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :catchall_0
    move-exception v0

    .line 105
    goto/16 :goto_5

    .line 106
    .line 107
    :cond_0
    :goto_1
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    :cond_1
    move v8, v9

    .line 111
    goto :goto_0

    .line 112
    :cond_2
    :goto_2
    iget-object v3, v2, Lcom/anagh/openliquid/internal/LauncherModel;->v:LB1/n;

    .line 113
    .line 114
    iget-object v3, v3, LB1/n;->l:Ljava/lang/Object;

    .line 115
    .line 116
    check-cast v3, Ljava/util/ArrayList;

    .line 117
    .line 118
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    if-ge v7, v3, :cond_7

    .line 123
    .line 124
    iget-object v3, v2, Lcom/anagh/openliquid/internal/LauncherModel;->v:LB1/n;

    .line 125
    .line 126
    iget-object v3, v3, LB1/n;->l:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast v3, Ljava/util/ArrayList;

    .line 129
    .line 130
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    check-cast v3, Lcom/anagh/openliquid/internal/c;

    .line 135
    .line 136
    if-eqz v3, :cond_6

    .line 137
    .line 138
    iget-object v8, v3, Lcom/anagh/openliquid/internal/i1;->A:Lcom/anagh/openliquid/internal/compat/q;

    .line 139
    .line 140
    if-eqz v8, :cond_6

    .line 141
    .line 142
    iget-object v8, v3, Lcom/anagh/openliquid/internal/c;->B:Landroid/content/Intent;

    .line 143
    .line 144
    if-nez v8, :cond_3

    .line 145
    .line 146
    goto :goto_3

    .line 147
    :cond_3
    invoke-virtual {v8}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 148
    .line 149
    .line 150
    move-result-object v8

    .line 151
    if-nez v8, :cond_4

    .line 152
    .line 153
    goto :goto_3

    .line 154
    :cond_4
    iget-object v9, v3, Lcom/anagh/openliquid/internal/i1;->A:Lcom/anagh/openliquid/internal/compat/q;

    .line 155
    .line 156
    invoke-virtual {v0, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v9

    .line 160
    check-cast v9, Ljava/util/HashSet;

    .line 161
    .line 162
    if-nez v9, :cond_5

    .line 163
    .line 164
    new-instance v9, Ljava/util/HashSet;

    .line 165
    .line 166
    invoke-direct {v9}, Ljava/util/HashSet;-><init>()V

    .line 167
    .line 168
    .line 169
    iget-object v3, v3, Lcom/anagh/openliquid/internal/i1;->A:Lcom/anagh/openliquid/internal/compat/q;

    .line 170
    .line 171
    invoke-virtual {v0, v3, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    :cond_5
    invoke-virtual {v8}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    invoke-virtual {v9, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    :cond_6
    :goto_3
    add-int/lit8 v7, v7, 0x1

    .line 182
    .line 183
    goto :goto_2

    .line 184
    :cond_7
    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 193
    .line 194
    .line 195
    move-result v3

    .line 196
    if-eqz v3, :cond_8

    .line 197
    .line 198
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v3

    .line 202
    check-cast v3, Ljava/util/Map$Entry;

    .line 203
    .line 204
    iget-object v7, v2, Lcom/anagh/openliquid/internal/LauncherModel;->v:LB1/n;

    .line 205
    .line 206
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v8

    .line 210
    check-cast v8, Ljava/util/HashSet;

    .line 211
    .line 212
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v3

    .line 216
    check-cast v3, Lcom/anagh/openliquid/internal/compat/q;

    .line 217
    .line 218
    invoke-virtual {v7, v8, v3, v5}, LB1/n;->o(Ljava/util/HashSet;Lcom/anagh/openliquid/internal/compat/q;Ljava/util/ArrayList;)V

    .line 219
    .line 220
    .line 221
    goto :goto_4

    .line 222
    :cond_8
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 223
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/LauncherModel;->m()Lcom/anagh/openliquid/internal/l2;

    .line 224
    .line 225
    .line 226
    move-result-object v3

    .line 227
    iget-object v0, v2, Lcom/anagh/openliquid/internal/LauncherModel;->n:Lcom/anagh/openliquid/internal/P2;

    .line 228
    .line 229
    new-instance v1, Lcom/anagh/openliquid/internal/j2;

    .line 230
    .line 231
    invoke-direct/range {v1 .. v6}, Lcom/anagh/openliquid/internal/j2;-><init>(Lcom/anagh/openliquid/internal/LauncherModel;Lcom/anagh/openliquid/internal/l2;Ljava/util/HashMap;Ljava/util/ArrayList;Lcom/anagh/openliquid/internal/x1;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/P2;->d(Ljava/lang/Runnable;)V

    .line 235
    .line 236
    .line 237
    return-void

    .line 238
    :goto_5
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 239
    throw v0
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

.method private final b()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/s1;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/anagh/openliquid/internal/P2;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/anagh/openliquid/internal/s1;->m:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Landroid/graphics/Bitmap;

    .line 8
    .line 9
    iget-object v2, v0, Lcom/anagh/openliquid/internal/P2;->m:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, Lcom/anagh/openliquid/internal/l3;

    .line 12
    .line 13
    iget-object v2, v2, Lcom/anagh/openliquid/internal/l3;->b:Ljava/util/Set;

    .line 14
    .line 15
    monitor-enter v2

    .line 16
    :try_start_0
    iget-object v0, v0, Lcom/anagh/openliquid/internal/P2;->m:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Lcom/anagh/openliquid/internal/l3;

    .line 19
    .line 20
    iget-object v0, v0, Lcom/anagh/openliquid/internal/l3;->b:Ljava/util/Set;

    .line 21
    .line 22
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    monitor-exit v2

    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception v0

    .line 28
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    throw v0
    .line 30
    .line 31
    .line 32
    .line 33
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    iget v1, p0, Lcom/anagh/openliquid/internal/s1;->k:I

    .line 3
    .line 4
    packed-switch v1, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/s1;->l:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lcom/anagh/openliquid/internal/j3;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/anagh/openliquid/internal/s1;->m:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v1, Landroid/graphics/Bitmap;

    .line 14
    .line 15
    iget-object v2, v0, Lcom/anagh/openliquid/internal/j3;->i:Lcom/anagh/openliquid/internal/l3;

    .line 16
    .line 17
    iget-object v2, v2, Lcom/anagh/openliquid/internal/l3;->b:Ljava/util/Set;

    .line 18
    .line 19
    monitor-enter v2

    .line 20
    :try_start_0
    iget-object v0, v0, Lcom/anagh/openliquid/internal/j3;->i:Lcom/anagh/openliquid/internal/l3;

    .line 21
    .line 22
    iget-object v0, v0, Lcom/anagh/openliquid/internal/l3;->b:Ljava/util/Set;

    .line 23
    .line 24
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    monitor-exit v2

    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception v0

    .line 30
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    throw v0

    .line 32
    :pswitch_0
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/s1;->b()V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :pswitch_1
    iget-object v1, p0, Lcom/anagh/openliquid/internal/s1;->l:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v1, Lcom/anagh/openliquid/internal/T2;

    .line 39
    .line 40
    iget-object v2, p0, Lcom/anagh/openliquid/internal/s1;->m:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v2, Landroid/view/View;

    .line 43
    .line 44
    instance-of v3, v2, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 45
    .line 46
    const/16 v4, 0x8

    .line 47
    .line 48
    if-eqz v3, :cond_0

    .line 49
    .line 50
    move-object v3, v2

    .line 51
    check-cast v3, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 52
    .line 53
    iget-object v3, v3, Lcom/anagh/openliquid/internal/BubbleTextView;->i1:Lcom/anagh/openliquid/internal/util/DeleteCircleView;

    .line 54
    .line 55
    invoke-virtual {v3, v4, v0}, Lcom/anagh/openliquid/internal/util/DeleteCircleView;->b(IZ)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    instance-of v3, v2, Lcom/anagh/openliquid/internal/a2;

    .line 60
    .line 61
    if-eqz v3, :cond_1

    .line 62
    .line 63
    move-object v3, v2

    .line 64
    check-cast v3, Lcom/anagh/openliquid/internal/a2;

    .line 65
    .line 66
    iget-object v3, v3, Lcom/anagh/openliquid/internal/a2;->r:Lcom/anagh/openliquid/internal/util/DeleteCircleView;

    .line 67
    .line 68
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    if-eqz v3, :cond_1

    .line 72
    .line 73
    invoke-virtual {v3, v4, v0}, Lcom/anagh/openliquid/internal/util/DeleteCircleView;->b(IZ)V

    .line 74
    .line 75
    .line 76
    :cond_1
    :goto_0
    iget-object v0, v1, Lcom/anagh/openliquid/internal/T2;->l:Lcom/anagh/openliquid/internal/V2;

    .line 77
    .line 78
    iget-object v1, v0, Lcom/anagh/openliquid/internal/V2;->x:Ljava/util/HashMap;

    .line 79
    .line 80
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    check-cast v1, Landroid/animation/Animator;

    .line 85
    .line 86
    if-eqz v1, :cond_2

    .line 87
    .line 88
    invoke-virtual {v1}, Landroid/animation/Animator;->cancel()V

    .line 89
    .line 90
    .line 91
    :cond_2
    iget-object v0, v0, Lcom/anagh/openliquid/internal/V2;->y:Ljava/util/HashMap;

    .line 92
    .line 93
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    check-cast v0, Landroid/animation/Animator;

    .line 98
    .line 99
    if-eqz v0, :cond_3

    .line 100
    .line 101
    invoke-virtual {v0}, Landroid/animation/Animator;->start()V

    .line 102
    .line 103
    .line 104
    :cond_3
    return-void

    .line 105
    :pswitch_2
    sget v0, Lcom/anagh/openliquid/internal/LauncherRootView;->q:I

    .line 106
    .line 107
    iget-object v0, p0, Lcom/anagh/openliquid/internal/s1;->l:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v0, Lcom/anagh/openliquid/internal/LauncherRootView;

    .line 110
    .line 111
    iget-object v1, p0, Lcom/anagh/openliquid/internal/s1;->m:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v1, Landroid/graphics/Canvas;

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/LauncherRootView;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 116
    .line 117
    .line 118
    return-void

    .line 119
    :pswitch_3
    sget-object v0, Lcom/anagh/openliquid/internal/LauncherModel;->A:Landroid/os/HandlerThread;

    .line 120
    .line 121
    iget-object v0, p0, Lcom/anagh/openliquid/internal/s1;->l:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v0, Lcom/anagh/openliquid/internal/W1;

    .line 124
    .line 125
    iget-object v1, v0, Lcom/anagh/openliquid/internal/W1;->b:Landroid/view/KeyEvent$Callback;

    .line 126
    .line 127
    check-cast v1, Lcom/anagh/openliquid/internal/Launcher;

    .line 128
    .line 129
    iget-object v2, p0, Lcom/anagh/openliquid/internal/s1;->m:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast v2, Ljava/util/ArrayList;

    .line 132
    .line 133
    iget-object v0, v0, Lcom/anagh/openliquid/internal/W1;->c:Landroid/view/View;

    .line 134
    .line 135
    check-cast v0, Lcom/anagh/openliquid/internal/appslibrary/n;

    .line 136
    .line 137
    invoke-static {v1, v0, v2}, Lcom/anagh/openliquid/internal/Launcher;->h(Lcom/anagh/openliquid/internal/Launcher;Lcom/anagh/openliquid/internal/appslibrary/n;Ljava/util/ArrayList;)V

    .line 138
    .line 139
    .line 140
    return-void

    .line 141
    :pswitch_4
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/s1;->a()V

    .line 142
    .line 143
    .line 144
    return-void

    .line 145
    :pswitch_5
    sget-object v0, Lcom/anagh/openliquid/internal/LauncherModel;->A:Landroid/os/HandlerThread;

    .line 146
    .line 147
    iget-object v0, p0, Lcom/anagh/openliquid/internal/s1;->l:Ljava/lang/Object;

    .line 148
    .line 149
    check-cast v0, Lcom/anagh/openliquid/internal/LauncherModel;

    .line 150
    .line 151
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 152
    .line 153
    .line 154
    new-instance v1, Ljava/util/ArrayList;

    .line 155
    .line 156
    iget-object v2, v0, Lcom/anagh/openliquid/internal/LauncherModel;->v:LB1/n;

    .line 157
    .line 158
    iget-object v2, v2, LB1/n;->l:Ljava/lang/Object;

    .line 159
    .line 160
    check-cast v2, Ljava/util/ArrayList;

    .line 161
    .line 162
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 163
    .line 164
    .line 165
    new-instance v2, Lcom/anagh/openliquid/internal/s1;

    .line 166
    .line 167
    iget-object v3, p0, Lcom/anagh/openliquid/internal/s1;->m:Ljava/lang/Object;

    .line 168
    .line 169
    check-cast v3, Lcom/anagh/openliquid/internal/W1;

    .line 170
    .line 171
    const/4 v4, 0x5

    .line 172
    invoke-direct {v2, v4, v3, v1}, Lcom/anagh/openliquid/internal/s1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    iget-object v0, v0, Lcom/anagh/openliquid/internal/LauncherModel;->n:Lcom/anagh/openliquid/internal/P2;

    .line 176
    .line 177
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/P2;->d(Ljava/lang/Runnable;)V

    .line 178
    .line 179
    .line 180
    return-void

    .line 181
    :pswitch_6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/s1;->l:Ljava/lang/Object;

    .line 182
    .line 183
    check-cast v0, Lcom/anagh/openliquid/internal/Launcher;

    .line 184
    .line 185
    iget-object v1, p0, Lcom/anagh/openliquid/internal/s1;->m:Ljava/lang/Object;

    .line 186
    .line 187
    check-cast v1, Landroid/util/Pair;

    .line 188
    .line 189
    invoke-static {v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->f(Lcom/anagh/openliquid/internal/Launcher;Landroid/util/Pair;)V

    .line 190
    .line 191
    .line 192
    return-void

    .line 193
    :pswitch_7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/s1;->l:Ljava/lang/Object;

    .line 194
    .line 195
    check-cast v0, Lcom/anagh/openliquid/internal/R0;

    .line 196
    .line 197
    iget-object v1, p0, Lcom/anagh/openliquid/internal/s1;->m:Ljava/lang/Object;

    .line 198
    .line 199
    check-cast v1, Landroid/graphics/Canvas;

    .line 200
    .line 201
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/R0;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 202
    .line 203
    .line 204
    return-void

    .line 205
    :pswitch_8
    sget-object v1, Lcom/anagh/openliquid/internal/Launcher;->USER_HAS_MIGRATED:Ljava/lang/String;

    .line 206
    .line 207
    iget-object v1, p0, Lcom/anagh/openliquid/internal/s1;->l:Ljava/lang/Object;

    .line 208
    .line 209
    check-cast v1, Lcom/anagh/openliquid/internal/Launcher;

    .line 210
    .line 211
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 212
    .line 213
    .line 214
    invoke-static {}, Lcom/anagh/openliquid/internal/compat/q;->b()Lcom/anagh/openliquid/internal/compat/q;

    .line 215
    .line 216
    .line 217
    move-result-object v2

    .line 218
    iget-object v1, v1, Lcom/anagh/openliquid/internal/Launcher;->mWorkspace:Lcom/anagh/openliquid/internal/Workspace;

    .line 219
    .line 220
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 221
    .line 222
    .line 223
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    new-instance v3, Ljava/util/HashSet;

    .line 227
    .line 228
    invoke-direct {v3, v0}, Ljava/util/HashSet;-><init>(I)V

    .line 229
    .line 230
    .line 231
    iget-object v0, p0, Lcom/anagh/openliquid/internal/s1;->m:Ljava/lang/Object;

    .line 232
    .line 233
    check-cast v0, Ljava/lang/String;

    .line 234
    .line 235
    invoke-virtual {v3, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    iget-object v4, v1, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 239
    .line 240
    sget-object v5, Lcom/anagh/openliquid/internal/LauncherModel;->A:Landroid/os/HandlerThread;

    .line 241
    .line 242
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    new-instance v5, Lcom/anagh/openliquid/internal/P2;

    .line 252
    .line 253
    const/4 v6, 0x4

    .line 254
    invoke-direct {v5, v6, v0, v2}, Lcom/anagh/openliquid/internal/P2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 255
    .line 256
    .line 257
    sget-object v0, Lcom/anagh/openliquid/internal/LauncherModel;->F:Lw3/Q;

    .line 258
    .line 259
    invoke-static {v0, v5}, Lcom/anagh/openliquid/internal/LauncherModel;->i(Ljava/lang/Iterable;Lcom/anagh/openliquid/internal/n2;)Ljava/util/ArrayList;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    invoke-static {v4, v0}, Lcom/anagh/openliquid/internal/LauncherModel;->g(Landroid/content/Context;Ljava/util/ArrayList;)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v1, v3, v2}, Lcom/anagh/openliquid/internal/Workspace;->q1(Ljava/util/HashSet;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 267
    .line 268
    .line 269
    return-void

    .line 270
    nop

    .line 271
    :pswitch_data_0
    .packed-switch 0x0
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
