.class public final LK0/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field public static final synthetic D:I


# instance fields
.field public A:LS0/k;

.field public B:LW2/a;

.field public volatile C:Z

.field public k:Landroid/content/Context;

.field public l:Ljava/lang/String;

.field public m:Ljava/util/List;

.field public n:Lg2/e;

.field public o:LQ0/i;

.field public p:Landroidx/work/ListenableWorker;

.field public q:Lg2/e;

.field public r:LJ0/m;

.field public s:LJ0/b;

.field public t:LK0/b;

.field public u:Landroidx/work/impl/WorkDatabase;

.field public v:LQ0/j;

.field public w:Lm2/h;

.field public x:Lg2/g;

.field public y:Ljava/util/ArrayList;

.field public z:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "WorkerWrapper"

    .line 2
    .line 3
    invoke-static {v0}, LJ0/n;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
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
.end method


# virtual methods
.method public final a(LJ0/m;)V
    .locals 13

    .line 1
    instance-of v0, p1, LJ0/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_5

    .line 5
    .line 6
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-array v0, v1, [Ljava/lang/Throwable;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, LJ0/n;->d([Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, LK0/n;->o:LQ0/i;

    .line 16
    .line 17
    invoke-virtual {p1}, LQ0/i;->c()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, LK0/n;->d()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    iget-object p1, p0, LK0/n;->w:Lm2/h;

    .line 28
    .line 29
    iget-object v0, p0, LK0/n;->l:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v2, p0, LK0/n;->v:LQ0/j;

    .line 32
    .line 33
    iget-object v3, p0, LK0/n;->u:Landroidx/work/impl/WorkDatabase;

    .line 34
    .line 35
    invoke-virtual {v3}, Ls0/m;->c()V

    .line 36
    .line 37
    .line 38
    :try_start_0
    filled-new-array {v0}, [Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    const/4 v5, 0x3

    .line 43
    invoke-virtual {v2, v5, v4}, LQ0/j;->l(I[Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget-object v4, p0, LK0/n;->r:LJ0/m;

    .line 47
    .line 48
    check-cast v4, LJ0/l;

    .line 49
    .line 50
    iget-object v4, v4, LJ0/l;->a:LJ0/g;

    .line 51
    .line 52
    invoke-virtual {v2, v0, v4}, LQ0/j;->j(Ljava/lang/String;LJ0/g;)V

    .line 53
    .line 54
    .line 55
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 56
    .line 57
    .line 58
    move-result-wide v4

    .line 59
    invoke-virtual {p1, v0}, Lm2/h;->Q(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    const/4 v7, 0x0

    .line 68
    :cond_1
    :goto_0
    if-ge v7, v6, :cond_4

    .line 69
    .line 70
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    add-int/lit8 v7, v7, 0x1

    .line 75
    .line 76
    check-cast v8, Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {v2, v8}, LQ0/j;->e(Ljava/lang/String;)I

    .line 79
    .line 80
    .line 81
    move-result v9

    .line 82
    const/4 v10, 0x5

    .line 83
    if-ne v9, v10, :cond_1

    .line 84
    .line 85
    const-string v9, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)"

    .line 86
    .line 87
    const/4 v10, 0x1

    .line 88
    invoke-static {v10, v9}, Ls0/n;->g(ILjava/lang/String;)Ls0/n;

    .line 89
    .line 90
    .line 91
    move-result-object v9

    .line 92
    if-nez v8, :cond_2

    .line 93
    .line 94
    invoke-virtual {v9, v10}, Ls0/n;->h(I)V

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_2
    invoke-virtual {v9, v10, v8}, Ls0/n;->f(ILjava/lang/String;)V

    .line 99
    .line 100
    .line 101
    :goto_1
    iget-object v11, p1, Lm2/h;->l:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v11, Landroidx/work/impl/WorkDatabase_Impl;

    .line 104
    .line 105
    invoke-virtual {v11}, Ls0/m;->b()V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v11, v9}, Ls0/m;->l(Lw0/d;)Landroid/database/Cursor;

    .line 109
    .line 110
    .line 111
    move-result-object v11
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 112
    :try_start_1
    invoke-interface {v11}, Landroid/database/Cursor;->moveToFirst()Z

    .line 113
    .line 114
    .line 115
    move-result v12

    .line 116
    if-eqz v12, :cond_3

    .line 117
    .line 118
    invoke-interface {v11, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 119
    .line 120
    .line 121
    move-result v12
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 122
    if-eqz v12, :cond_3

    .line 123
    .line 124
    const/4 v12, 0x1

    .line 125
    goto :goto_2

    .line 126
    :catchall_0
    move-exception p1

    .line 127
    goto :goto_3

    .line 128
    :cond_3
    const/4 v12, 0x0

    .line 129
    :goto_2
    :try_start_2
    invoke-interface {v11}, Landroid/database/Cursor;->close()V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v9}, Ls0/n;->j()V

    .line 133
    .line 134
    .line 135
    if-eqz v12, :cond_1

    .line 136
    .line 137
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 138
    .line 139
    .line 140
    move-result-object v9

    .line 141
    new-array v11, v1, [Ljava/lang/Throwable;

    .line 142
    .line 143
    invoke-virtual {v9, v11}, LJ0/n;->d([Ljava/lang/Throwable;)V

    .line 144
    .line 145
    .line 146
    filled-new-array {v8}, [Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v9

    .line 150
    invoke-virtual {v2, v10, v9}, LQ0/j;->l(I[Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v2, v8, v4, v5}, LQ0/j;->k(Ljava/lang/String;J)V

    .line 154
    .line 155
    .line 156
    goto :goto_0

    .line 157
    :catchall_1
    move-exception p1

    .line 158
    goto :goto_4

    .line 159
    :goto_3
    invoke-interface {v11}, Landroid/database/Cursor;->close()V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v9}, Ls0/n;->j()V

    .line 163
    .line 164
    .line 165
    throw p1

    .line 166
    :cond_4
    invoke-virtual {v3}, Ls0/m;->m()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 167
    .line 168
    .line 169
    invoke-virtual {v3}, Ls0/m;->j()V

    .line 170
    .line 171
    .line 172
    invoke-virtual {p0, v1}, LK0/n;->e(Z)V

    .line 173
    .line 174
    .line 175
    return-void

    .line 176
    :goto_4
    invoke-virtual {v3}, Ls0/m;->j()V

    .line 177
    .line 178
    .line 179
    invoke-virtual {p0, v1}, LK0/n;->e(Z)V

    .line 180
    .line 181
    .line 182
    throw p1

    .line 183
    :cond_5
    instance-of p1, p1, LJ0/k;

    .line 184
    .line 185
    if-eqz p1, :cond_6

    .line 186
    .line 187
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    new-array v0, v1, [Ljava/lang/Throwable;

    .line 192
    .line 193
    invoke-virtual {p1, v0}, LJ0/n;->d([Ljava/lang/Throwable;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p0}, LK0/n;->c()V

    .line 197
    .line 198
    .line 199
    return-void

    .line 200
    :cond_6
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    new-array v0, v1, [Ljava/lang/Throwable;

    .line 205
    .line 206
    invoke-virtual {p1, v0}, LJ0/n;->d([Ljava/lang/Throwable;)V

    .line 207
    .line 208
    .line 209
    iget-object p1, p0, LK0/n;->o:LQ0/i;

    .line 210
    .line 211
    invoke-virtual {p1}, LQ0/i;->c()Z

    .line 212
    .line 213
    .line 214
    move-result p1

    .line 215
    if-eqz p1, :cond_7

    .line 216
    .line 217
    invoke-virtual {p0}, LK0/n;->d()V

    .line 218
    .line 219
    .line 220
    return-void

    .line 221
    :cond_7
    invoke-virtual {p0}, LK0/n;->g()V

    .line 222
    .line 223
    .line 224
    return-void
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
.end method

.method public final b()V
    .locals 7

    .line 1
    invoke-virtual {p0}, LK0/n;->h()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, LK0/n;->l:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p0, LK0/n;->u:Landroidx/work/impl/WorkDatabase;

    .line 8
    .line 9
    if-nez v0, :cond_4

    .line 10
    .line 11
    invoke-virtual {v2}, Ls0/m;->c()V

    .line 12
    .line 13
    .line 14
    :try_start_0
    iget-object v0, p0, LK0/n;->v:LQ0/j;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, LQ0/j;->e(Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->s()Lm3/d;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    iget-object v4, v3, Lm3/d;->l:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v4, Landroidx/work/impl/WorkDatabase_Impl;

    .line 27
    .line 28
    invoke-virtual {v4}, Ls0/m;->b()V

    .line 29
    .line 30
    .line 31
    iget-object v3, v3, Lm3/d;->n:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v3, LQ0/e;

    .line 34
    .line 35
    invoke-virtual {v3}, Ls0/p;->a()Lx0/j;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    const/4 v6, 0x1

    .line 40
    if-nez v1, :cond_0

    .line 41
    .line 42
    invoke-interface {v5, v6}, Lw0/c;->h(I)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    invoke-interface {v5, v6, v1}, Lw0/c;->f(ILjava/lang/String;)V

    .line 47
    .line 48
    .line 49
    :goto_0
    invoke-virtual {v4}, Ls0/m;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    .line 52
    :try_start_1
    invoke-virtual {v5}, Lx0/j;->c()I

    .line 53
    .line 54
    .line 55
    invoke-virtual {v4}, Ls0/m;->m()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 56
    .line 57
    .line 58
    :try_start_2
    invoke-virtual {v4}, Ls0/m;->j()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v3, v5}, Ls0/p;->c(Lx0/j;)V

    .line 62
    .line 63
    .line 64
    if-nez v0, :cond_1

    .line 65
    .line 66
    const/4 v0, 0x0

    .line 67
    invoke-virtual {p0, v0}, LK0/n;->e(Z)V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :catchall_0
    move-exception v0

    .line 72
    goto :goto_2

    .line 73
    :cond_1
    const/4 v3, 0x2

    .line 74
    if-ne v0, v3, :cond_2

    .line 75
    .line 76
    iget-object v0, p0, LK0/n;->r:LJ0/m;

    .line 77
    .line 78
    invoke-virtual {p0, v0}, LK0/n;->a(LJ0/m;)V

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_2
    invoke-static {v0}, Lk0/a;->d(I)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-nez v0, :cond_3

    .line 87
    .line 88
    invoke-virtual {p0}, LK0/n;->c()V

    .line 89
    .line 90
    .line 91
    :cond_3
    :goto_1
    invoke-virtual {v2}, Ls0/m;->m()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 92
    .line 93
    .line 94
    invoke-virtual {v2}, Ls0/m;->j()V

    .line 95
    .line 96
    .line 97
    goto :goto_3

    .line 98
    :catchall_1
    move-exception v0

    .line 99
    :try_start_3
    invoke-virtual {v4}, Ls0/m;->j()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v3, v5}, Ls0/p;->c(Lx0/j;)V

    .line 103
    .line 104
    .line 105
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 106
    :goto_2
    invoke-virtual {v2}, Ls0/m;->j()V

    .line 107
    .line 108
    .line 109
    throw v0

    .line 110
    :cond_4
    :goto_3
    iget-object v0, p0, LK0/n;->m:Ljava/util/List;

    .line 111
    .line 112
    if-eqz v0, :cond_6

    .line 113
    .line 114
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 119
    .line 120
    .line 121
    move-result v4

    .line 122
    if-eqz v4, :cond_5

    .line 123
    .line 124
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    check-cast v4, LK0/c;

    .line 129
    .line 130
    invoke-interface {v4, v1}, LK0/c;->b(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    goto :goto_4

    .line 134
    :cond_5
    iget-object v1, p0, LK0/n;->s:LJ0/b;

    .line 135
    .line 136
    invoke-static {v1, v2, v0}, LK0/d;->a(LJ0/b;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    .line 137
    .line 138
    .line 139
    :cond_6
    return-void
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

.method public final c()V
    .locals 6

    .line 1
    iget-object v0, p0, LK0/n;->l:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, LK0/n;->v:LQ0/j;

    .line 4
    .line 5
    iget-object v2, p0, LK0/n;->u:Landroidx/work/impl/WorkDatabase;

    .line 6
    .line 7
    invoke-virtual {v2}, Ls0/m;->c()V

    .line 8
    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    :try_start_0
    filled-new-array {v0}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {v1, v3, v4}, LQ0/j;->l(I[Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 19
    .line 20
    .line 21
    move-result-wide v4

    .line 22
    invoke-virtual {v1, v0, v4, v5}, LQ0/j;->k(Ljava/lang/String;J)V

    .line 23
    .line 24
    .line 25
    const-wide/16 v4, -0x1

    .line 26
    .line 27
    invoke-virtual {v1, v0, v4, v5}, LQ0/j;->i(Ljava/lang/String;J)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2}, Ls0/m;->m()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2}, Ls0/m;->j()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v3}, LK0/n;->e(Z)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :catchall_0
    move-exception v0

    .line 41
    invoke-virtual {v2}, Ls0/m;->j()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v3}, LK0/n;->e(Z)V

    .line 45
    .line 46
    .line 47
    throw v0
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

.method public final d()V
    .locals 8

    .line 1
    iget-object v0, p0, LK0/n;->l:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, LK0/n;->v:LQ0/j;

    .line 4
    .line 5
    iget-object v2, p0, LK0/n;->u:Landroidx/work/impl/WorkDatabase;

    .line 6
    .line 7
    invoke-virtual {v2}, Ls0/m;->c()V

    .line 8
    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 12
    .line 13
    .line 14
    move-result-wide v4

    .line 15
    invoke-virtual {v1, v0, v4, v5}, LQ0/j;->k(Ljava/lang/String;J)V

    .line 16
    .line 17
    .line 18
    filled-new-array {v0}, [Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    const/4 v5, 0x1

    .line 23
    invoke-virtual {v1, v5, v4}, LQ0/j;->l(I[Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v4, v1, LQ0/j;->a:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v4, Landroidx/work/impl/WorkDatabase_Impl;

    .line 29
    .line 30
    invoke-virtual {v4}, Ls0/m;->b()V

    .line 31
    .line 32
    .line 33
    iget-object v6, v1, LQ0/j;->g:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v6, LQ0/e;

    .line 36
    .line 37
    invoke-virtual {v6}, Ls0/p;->a()Lx0/j;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    if-nez v0, :cond_0

    .line 42
    .line 43
    invoke-interface {v7, v5}, Lw0/c;->h(I)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    invoke-interface {v7, v5, v0}, Lw0/c;->f(ILjava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    invoke-virtual {v4}, Ls0/m;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    .line 53
    :try_start_1
    invoke-virtual {v7}, Lx0/j;->c()I

    .line 54
    .line 55
    .line 56
    invoke-virtual {v4}, Ls0/m;->m()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 57
    .line 58
    .line 59
    :try_start_2
    invoke-virtual {v4}, Ls0/m;->j()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v6, v7}, Ls0/p;->c(Lx0/j;)V

    .line 63
    .line 64
    .line 65
    const-wide/16 v4, -0x1

    .line 66
    .line 67
    invoke-virtual {v1, v0, v4, v5}, LQ0/j;->i(Ljava/lang/String;J)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2}, Ls0/m;->m()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2}, Ls0/m;->j()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, v3}, LK0/n;->e(Z)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :catchall_0
    move-exception v0

    .line 81
    goto :goto_1

    .line 82
    :catchall_1
    move-exception v0

    .line 83
    :try_start_3
    invoke-virtual {v4}, Ls0/m;->j()V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v6, v7}, Ls0/p;->c(Lx0/j;)V

    .line 87
    .line 88
    .line 89
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 90
    :goto_1
    invoke-virtual {v2}, Ls0/m;->j()V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, v3}, LK0/n;->e(Z)V

    .line 94
    .line 95
    .line 96
    throw v0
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

.method public final e(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, LK0/n;->u:Landroidx/work/impl/WorkDatabase;

    .line 2
    .line 3
    invoke-virtual {v0}, Ls0/m;->c()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, LK0/n;->u:Landroidx/work/impl/WorkDatabase;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->t()LQ0/j;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    const-string v1, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1"

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-static {v2, v1}, Ls0/n;->g(ILjava/lang/String;)Ls0/n;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget-object v0, v0, LQ0/j;->a:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Landroidx/work/impl/WorkDatabase_Impl;

    .line 25
    .line 26
    invoke-virtual {v0}, Ls0/m;->b()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ls0/m;->l(Lw0/d;)Landroid/database/Cursor;

    .line 30
    .line 31
    .line 32
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 33
    :try_start_1
    invoke-interface {v0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    const/4 v4, 0x1

    .line 38
    if-eqz v3, :cond_0

    .line 39
    .line 40
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 41
    .line 42
    .line 43
    move-result v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    if-eqz v3, :cond_0

    .line 45
    .line 46
    const/4 v3, 0x1

    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception p1

    .line 49
    goto :goto_3

    .line 50
    :cond_0
    const/4 v3, 0x0

    .line 51
    :goto_0
    :try_start_2
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Ls0/n;->j()V

    .line 55
    .line 56
    .line 57
    if-nez v3, :cond_1

    .line 58
    .line 59
    iget-object v0, p0, LK0/n;->k:Landroid/content/Context;

    .line 60
    .line 61
    const-class v1, Landroidx/work/impl/background/systemalarm/RescheduleReceiver;

    .line 62
    .line 63
    invoke-static {v0, v1, v2}, LR0/g;->a(Landroid/content/Context;Ljava/lang/Class;Z)V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :catchall_1
    move-exception p1

    .line 68
    goto :goto_4

    .line 69
    :cond_1
    :goto_1
    if-eqz p1, :cond_2

    .line 70
    .line 71
    iget-object v0, p0, LK0/n;->v:LQ0/j;

    .line 72
    .line 73
    iget-object v1, p0, LK0/n;->l:Ljava/lang/String;

    .line 74
    .line 75
    filled-new-array {v1}, [Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v0, v4, v1}, LQ0/j;->l(I[Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    iget-object v0, p0, LK0/n;->v:LQ0/j;

    .line 83
    .line 84
    iget-object v1, p0, LK0/n;->l:Ljava/lang/String;

    .line 85
    .line 86
    const-wide/16 v2, -0x1

    .line 87
    .line 88
    invoke-virtual {v0, v1, v2, v3}, LQ0/j;->i(Ljava/lang/String;J)V

    .line 89
    .line 90
    .line 91
    :cond_2
    iget-object v0, p0, LK0/n;->o:LQ0/i;

    .line 92
    .line 93
    if-eqz v0, :cond_3

    .line 94
    .line 95
    iget-object v0, p0, LK0/n;->p:Landroidx/work/ListenableWorker;

    .line 96
    .line 97
    if-eqz v0, :cond_3

    .line 98
    .line 99
    invoke-virtual {v0}, Landroidx/work/ListenableWorker;->isRunInForeground()Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_3

    .line 104
    .line 105
    iget-object v0, p0, LK0/n;->t:LK0/b;

    .line 106
    .line 107
    iget-object v1, p0, LK0/n;->l:Ljava/lang/String;

    .line 108
    .line 109
    iget-object v2, v0, LK0/b;->u:Ljava/lang/Object;

    .line 110
    .line 111
    monitor-enter v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 112
    :try_start_3
    iget-object v3, v0, LK0/b;->p:Ljava/util/HashMap;

    .line 113
    .line 114
    invoke-virtual {v3, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0}, LK0/b;->i()V

    .line 118
    .line 119
    .line 120
    monitor-exit v2

    .line 121
    goto :goto_2

    .line 122
    :catchall_2
    move-exception p1

    .line 123
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 124
    :try_start_4
    throw p1

    .line 125
    :cond_3
    :goto_2
    iget-object v0, p0, LK0/n;->u:Landroidx/work/impl/WorkDatabase;

    .line 126
    .line 127
    invoke-virtual {v0}, Ls0/m;->m()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 128
    .line 129
    .line 130
    iget-object v0, p0, LK0/n;->u:Landroidx/work/impl/WorkDatabase;

    .line 131
    .line 132
    invoke-virtual {v0}, Ls0/m;->j()V

    .line 133
    .line 134
    .line 135
    iget-object v0, p0, LK0/n;->A:LS0/k;

    .line 136
    .line 137
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {v0, p1}, LS0/k;->j(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    return-void

    .line 145
    :goto_3
    :try_start_5
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v1}, Ls0/n;->j()V

    .line 149
    .line 150
    .line 151
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 152
    :goto_4
    iget-object v0, p0, LK0/n;->u:Landroidx/work/impl/WorkDatabase;

    .line 153
    .line 154
    invoke-virtual {v0}, Ls0/m;->j()V

    .line 155
    .line 156
    .line 157
    throw p1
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
.end method

.method public final f()V
    .locals 3

    .line 1
    iget-object v0, p0, LK0/n;->v:LQ0/j;

    .line 2
    .line 3
    iget-object v1, p0, LK0/n;->l:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LQ0/j;->e(Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x2

    .line 10
    const/4 v2, 0x0

    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-array v1, v2, [Ljava/lang/Throwable;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    invoke-virtual {p0, v0}, LK0/n;->e(Z)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    new-array v1, v2, [Ljava/lang/Throwable;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v2}, LK0/n;->e(Z)V

    .line 37
    .line 38
    .line 39
    return-void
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

.method public final g()V
    .locals 8

    .line 1
    iget-object v0, p0, LK0/n;->l:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, LK0/n;->u:Landroidx/work/impl/WorkDatabase;

    .line 4
    .line 5
    invoke-virtual {v1}, Ls0/m;->c()V

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    :try_start_0
    new-instance v3, Ljava/util/LinkedList;

    .line 10
    .line 11
    invoke-direct {v3}, Ljava/util/LinkedList;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v3, v0}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    :goto_0
    invoke-virtual {v3}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-nez v4, :cond_1

    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/util/LinkedList;->remove()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    check-cast v4, Ljava/lang/String;

    .line 28
    .line 29
    iget-object v5, p0, LK0/n;->v:LQ0/j;

    .line 30
    .line 31
    invoke-virtual {v5, v4}, LQ0/j;->e(Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    const/4 v7, 0x6

    .line 36
    if-eq v6, v7, :cond_0

    .line 37
    .line 38
    filled-new-array {v4}, [Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    const/4 v7, 0x4

    .line 43
    invoke-virtual {v5, v7, v6}, LQ0/j;->l(I[Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    iget-object v5, p0, LK0/n;->w:Lm2/h;

    .line 47
    .line 48
    invoke-virtual {v5, v4}, Lm2/h;->Q(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    invoke-virtual {v3, v4}, Ljava/util/LinkedList;->addAll(Ljava/util/Collection;)Z

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    iget-object v3, p0, LK0/n;->r:LJ0/m;

    .line 57
    .line 58
    check-cast v3, LJ0/j;

    .line 59
    .line 60
    iget-object v3, v3, LJ0/j;->a:LJ0/g;

    .line 61
    .line 62
    iget-object v4, p0, LK0/n;->v:LQ0/j;

    .line 63
    .line 64
    invoke-virtual {v4, v0, v3}, LQ0/j;->j(Ljava/lang/String;LJ0/g;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1}, Ls0/m;->m()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1}, Ls0/m;->j()V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, v2}, LK0/n;->e(Z)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :catchall_0
    move-exception v0

    .line 78
    invoke-virtual {v1}, Ls0/m;->j()V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v2}, LK0/n;->e(Z)V

    .line 82
    .line 83
    .line 84
    throw v0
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

.method public final h()Z
    .locals 3

    .line 1
    iget-boolean v0, p0, LK0/n;->C:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-array v2, v1, [Ljava/lang/Throwable;

    .line 11
    .line 12
    invoke-virtual {v0, v2}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, LK0/n;->v:LQ0/j;

    .line 16
    .line 17
    iget-object v2, p0, LK0/n;->l:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v0, v2}, LQ0/j;->e(Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/4 v2, 0x1

    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0, v1}, LK0/n;->e(Z)V

    .line 27
    .line 28
    .line 29
    return v2

    .line 30
    :cond_0
    invoke-static {v0}, Lk0/a;->d(I)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    xor-int/2addr v0, v2

    .line 35
    invoke-virtual {p0, v0}, LK0/n;->e(Z)V

    .line 36
    .line 37
    .line 38
    return v2

    .line 39
    :cond_1
    return v1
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

.method public final run()V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x1

    .line 5
    iget-object v0, v1, LK0/n;->x:Lg2/g;

    .line 6
    .line 7
    iget-object v4, v1, LK0/n;->l:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, v4}, Lg2/g;->J(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, v1, LK0/n;->y:Ljava/util/ArrayList;

    .line 14
    .line 15
    const-string v5, "Work [ id="

    .line 16
    .line 17
    const-string v6, ", tags={ "

    .line 18
    .line 19
    invoke-static {v5, v4, v6}, Lk0/a;->p(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    const/4 v7, 0x1

    .line 28
    const/4 v8, 0x0

    .line 29
    :goto_0
    if-ge v8, v6, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v9

    .line 35
    add-int/2addr v8, v3

    .line 36
    check-cast v9, Ljava/lang/String;

    .line 37
    .line 38
    if-eqz v7, :cond_0

    .line 39
    .line 40
    const/4 v7, 0x0

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    const-string v10, ", "

    .line 43
    .line 44
    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    :goto_1
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    const-string v0, " } ]"

    .line 52
    .line 53
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, v1, LK0/n;->z:Ljava/lang/String;

    .line 61
    .line 62
    iget-object v5, v1, LK0/n;->v:LQ0/j;

    .line 63
    .line 64
    invoke-virtual {v1}, LK0/n;->h()Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    goto/16 :goto_a

    .line 71
    .line 72
    :cond_2
    iget-object v6, v1, LK0/n;->u:Landroidx/work/impl/WorkDatabase;

    .line 73
    .line 74
    invoke-virtual {v6}, Ls0/m;->c()V

    .line 75
    .line 76
    .line 77
    :try_start_0
    invoke-virtual {v5, v4}, LQ0/j;->h(Ljava/lang/String;)LQ0/i;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iput-object v0, v1, LK0/n;->o:LQ0/i;

    .line 82
    .line 83
    if-nez v0, :cond_3

    .line 84
    .line 85
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    new-array v3, v2, [Ljava/lang/Throwable;

    .line 90
    .line 91
    invoke-virtual {v0, v3}, LJ0/n;->b([Ljava/lang/Throwable;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1, v2}, LK0/n;->e(Z)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v6}, Ls0/m;->m()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 98
    .line 99
    .line 100
    invoke-virtual {v6}, Ls0/m;->j()V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :catchall_0
    move-exception v0

    .line 105
    goto/16 :goto_d

    .line 106
    .line 107
    :cond_3
    :try_start_1
    iget v7, v0, LQ0/i;->b:I

    .line 108
    .line 109
    if-eq v7, v3, :cond_4

    .line 110
    .line 111
    invoke-virtual {v1}, LK0/n;->f()V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v6}, Ls0/m;->m()V

    .line 115
    .line 116
    .line 117
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    iget-object v3, v1, LK0/n;->o:LQ0/i;

    .line 122
    .line 123
    iget-object v3, v3, LQ0/i;->c:Ljava/lang/String;

    .line 124
    .line 125
    new-array v2, v2, [Ljava/lang/Throwable;

    .line 126
    .line 127
    invoke-virtual {v0, v2}, LJ0/n;->a([Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 128
    .line 129
    .line 130
    invoke-virtual {v6}, Ls0/m;->j()V

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    :cond_4
    :try_start_2
    invoke-virtual {v0}, LQ0/i;->c()Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-nez v0, :cond_6

    .line 139
    .line 140
    iget-object v0, v1, LK0/n;->o:LQ0/i;

    .line 141
    .line 142
    iget v7, v0, LQ0/i;->b:I

    .line 143
    .line 144
    if-ne v7, v3, :cond_5

    .line 145
    .line 146
    iget v0, v0, LQ0/i;->k:I

    .line 147
    .line 148
    if-lez v0, :cond_5

    .line 149
    .line 150
    const/4 v0, 0x1

    .line 151
    goto :goto_2

    .line 152
    :cond_5
    const/4 v0, 0x0

    .line 153
    :goto_2
    if-eqz v0, :cond_8

    .line 154
    .line 155
    :cond_6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 156
    .line 157
    .line 158
    move-result-wide v7

    .line 159
    iget-object v0, v1, LK0/n;->o:LQ0/i;

    .line 160
    .line 161
    iget-wide v9, v0, LQ0/i;->n:J

    .line 162
    .line 163
    const-wide/16 v11, 0x0

    .line 164
    .line 165
    cmp-long v13, v9, v11

    .line 166
    .line 167
    if-nez v13, :cond_7

    .line 168
    .line 169
    goto :goto_3

    .line 170
    :cond_7
    invoke-virtual {v0}, LQ0/i;->a()J

    .line 171
    .line 172
    .line 173
    move-result-wide v9

    .line 174
    cmp-long v0, v7, v9

    .line 175
    .line 176
    if-gez v0, :cond_8

    .line 177
    .line 178
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    iget-object v4, v1, LK0/n;->o:LQ0/i;

    .line 183
    .line 184
    iget-object v4, v4, LQ0/i;->c:Ljava/lang/String;

    .line 185
    .line 186
    new-array v2, v2, [Ljava/lang/Throwable;

    .line 187
    .line 188
    invoke-virtual {v0, v2}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v1, v3}, LK0/n;->e(Z)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v6}, Ls0/m;->m()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 195
    .line 196
    .line 197
    invoke-virtual {v6}, Ls0/m;->j()V

    .line 198
    .line 199
    .line 200
    return-void

    .line 201
    :cond_8
    :goto_3
    :try_start_3
    invoke-virtual {v6}, Ls0/m;->m()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 202
    .line 203
    .line 204
    invoke-virtual {v6}, Ls0/m;->j()V

    .line 205
    .line 206
    .line 207
    iget-object v0, v1, LK0/n;->o:LQ0/i;

    .line 208
    .line 209
    invoke-virtual {v0}, LQ0/i;->c()Z

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    iget-object v7, v5, LQ0/j;->a:Ljava/lang/Object;

    .line 214
    .line 215
    check-cast v7, Landroidx/work/impl/WorkDatabase_Impl;

    .line 216
    .line 217
    iget-object v8, v1, LK0/n;->s:LJ0/b;

    .line 218
    .line 219
    if-eqz v0, :cond_9

    .line 220
    .line 221
    iget-object v0, v1, LK0/n;->o:LQ0/i;

    .line 222
    .line 223
    iget-object v0, v0, LQ0/i;->e:LJ0/g;

    .line 224
    .line 225
    goto/16 :goto_7

    .line 226
    .line 227
    :cond_9
    iget-object v0, v8, LJ0/b;->d:LP2/e;

    .line 228
    .line 229
    iget-object v9, v1, LK0/n;->o:LQ0/i;

    .line 230
    .line 231
    iget-object v9, v9, LQ0/i;->d:Ljava/lang/String;

    .line 232
    .line 233
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 234
    .line 235
    .line 236
    sget v0, LJ0/i;->a:I

    .line 237
    .line 238
    :try_start_4
    invoke-static {v9}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    invoke-virtual {v0}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    check-cast v0, LJ0/i;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 247
    .line 248
    goto :goto_4

    .line 249
    :catch_0
    move-exception v0

    .line 250
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 251
    .line 252
    .line 253
    move-result-object v9

    .line 254
    new-array v10, v3, [Ljava/lang/Throwable;

    .line 255
    .line 256
    aput-object v0, v10, v2

    .line 257
    .line 258
    sget v0, LJ0/i;->a:I

    .line 259
    .line 260
    invoke-virtual {v9, v10}, LJ0/n;->b([Ljava/lang/Throwable;)V

    .line 261
    .line 262
    .line 263
    const/4 v0, 0x0

    .line 264
    :goto_4
    if-nez v0, :cond_a

    .line 265
    .line 266
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    iget-object v3, v1, LK0/n;->o:LQ0/i;

    .line 271
    .line 272
    iget-object v3, v3, LQ0/i;->d:Ljava/lang/String;

    .line 273
    .line 274
    new-array v2, v2, [Ljava/lang/Throwable;

    .line 275
    .line 276
    invoke-virtual {v0, v2}, LJ0/n;->b([Ljava/lang/Throwable;)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v1}, LK0/n;->g()V

    .line 280
    .line 281
    .line 282
    goto/16 :goto_a

    .line 283
    .line 284
    :cond_a
    new-instance v9, Ljava/util/ArrayList;

    .line 285
    .line 286
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 287
    .line 288
    .line 289
    iget-object v10, v1, LK0/n;->o:LQ0/i;

    .line 290
    .line 291
    iget-object v10, v10, LQ0/i;->e:LJ0/g;

    .line 292
    .line 293
    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    const-string v10, "SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)"

    .line 297
    .line 298
    invoke-static {v3, v10}, Ls0/n;->g(ILjava/lang/String;)Ls0/n;

    .line 299
    .line 300
    .line 301
    move-result-object v10

    .line 302
    if-nez v4, :cond_b

    .line 303
    .line 304
    invoke-virtual {v10, v3}, Ls0/n;->h(I)V

    .line 305
    .line 306
    .line 307
    goto :goto_5

    .line 308
    :cond_b
    invoke-virtual {v10, v3, v4}, Ls0/n;->f(ILjava/lang/String;)V

    .line 309
    .line 310
    .line 311
    :goto_5
    invoke-virtual {v7}, Ls0/m;->b()V

    .line 312
    .line 313
    .line 314
    invoke-virtual {v7, v10}, Ls0/m;->l(Lw0/d;)Landroid/database/Cursor;

    .line 315
    .line 316
    .line 317
    move-result-object v11

    .line 318
    :try_start_5
    new-instance v12, Ljava/util/ArrayList;

    .line 319
    .line 320
    invoke-interface {v11}, Landroid/database/Cursor;->getCount()I

    .line 321
    .line 322
    .line 323
    move-result v13

    .line 324
    invoke-direct {v12, v13}, Ljava/util/ArrayList;-><init>(I)V

    .line 325
    .line 326
    .line 327
    :goto_6
    invoke-interface {v11}, Landroid/database/Cursor;->moveToNext()Z

    .line 328
    .line 329
    .line 330
    move-result v13

    .line 331
    if-eqz v13, :cond_c

    .line 332
    .line 333
    invoke-interface {v11, v2}, Landroid/database/Cursor;->getBlob(I)[B

    .line 334
    .line 335
    .line 336
    move-result-object v13

    .line 337
    invoke-static {v13}, LJ0/g;->a([B)LJ0/g;

    .line 338
    .line 339
    .line 340
    move-result-object v13

    .line 341
    invoke-virtual {v12, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 342
    .line 343
    .line 344
    goto :goto_6

    .line 345
    :catchall_1
    move-exception v0

    .line 346
    goto/16 :goto_c

    .line 347
    .line 348
    :cond_c
    invoke-interface {v11}, Landroid/database/Cursor;->close()V

    .line 349
    .line 350
    .line 351
    invoke-virtual {v10}, Ls0/n;->j()V

    .line 352
    .line 353
    .line 354
    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 355
    .line 356
    .line 357
    invoke-virtual {v0, v9}, LJ0/i;->a(Ljava/util/ArrayList;)LJ0/g;

    .line 358
    .line 359
    .line 360
    move-result-object v0

    .line 361
    :goto_7
    new-instance v9, Landroidx/work/WorkerParameters;

    .line 362
    .line 363
    invoke-static {v4}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 364
    .line 365
    .line 366
    move-result-object v10

    .line 367
    iget-object v11, v1, LK0/n;->y:Ljava/util/ArrayList;

    .line 368
    .line 369
    iget-object v12, v1, LK0/n;->o:LQ0/i;

    .line 370
    .line 371
    iget v12, v12, LQ0/i;->k:I

    .line 372
    .line 373
    iget-object v13, v8, LJ0/b;->a:Ljava/util/concurrent/ExecutorService;

    .line 374
    .line 375
    new-instance v14, LR0/q;

    .line 376
    .line 377
    iget-object v15, v1, LK0/n;->q:Lg2/e;

    .line 378
    .line 379
    invoke-direct {v14, v6, v15}, LR0/q;-><init>(Landroidx/work/impl/WorkDatabase;Lg2/e;)V

    .line 380
    .line 381
    .line 382
    new-instance v3, LR0/p;

    .line 383
    .line 384
    iget-object v2, v1, LK0/n;->t:LK0/b;

    .line 385
    .line 386
    invoke-direct {v3, v6, v2, v15}, LR0/p;-><init>(Landroidx/work/impl/WorkDatabase;LK0/b;Lg2/e;)V

    .line 387
    .line 388
    .line 389
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 390
    .line 391
    .line 392
    iput-object v10, v9, Landroidx/work/WorkerParameters;->a:Ljava/util/UUID;

    .line 393
    .line 394
    iput-object v0, v9, Landroidx/work/WorkerParameters;->b:LJ0/g;

    .line 395
    .line 396
    new-instance v0, Ljava/util/HashSet;

    .line 397
    .line 398
    invoke-direct {v0, v11}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 399
    .line 400
    .line 401
    iput-object v0, v9, Landroidx/work/WorkerParameters;->c:Ljava/util/HashSet;

    .line 402
    .line 403
    iget-object v0, v1, LK0/n;->n:Lg2/e;

    .line 404
    .line 405
    iput-object v0, v9, Landroidx/work/WorkerParameters;->d:Lg2/e;

    .line 406
    .line 407
    iput v12, v9, Landroidx/work/WorkerParameters;->e:I

    .line 408
    .line 409
    iput-object v13, v9, Landroidx/work/WorkerParameters;->f:Ljava/util/concurrent/ExecutorService;

    .line 410
    .line 411
    iput-object v15, v9, Landroidx/work/WorkerParameters;->g:Lg2/e;

    .line 412
    .line 413
    iget-object v0, v8, LJ0/b;->c:LJ0/t;

    .line 414
    .line 415
    iput-object v0, v9, Landroidx/work/WorkerParameters;->h:LJ0/t;

    .line 416
    .line 417
    iput-object v14, v9, Landroidx/work/WorkerParameters;->i:LR0/q;

    .line 418
    .line 419
    iput-object v3, v9, Landroidx/work/WorkerParameters;->j:LR0/p;

    .line 420
    .line 421
    iget-object v2, v1, LK0/n;->p:Landroidx/work/ListenableWorker;

    .line 422
    .line 423
    if-nez v2, :cond_d

    .line 424
    .line 425
    iget-object v2, v1, LK0/n;->o:LQ0/i;

    .line 426
    .line 427
    iget-object v2, v2, LQ0/i;->c:Ljava/lang/String;

    .line 428
    .line 429
    iget-object v8, v1, LK0/n;->k:Landroid/content/Context;

    .line 430
    .line 431
    invoke-virtual {v0, v8, v2, v9}, LJ0/u;->a(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)Landroidx/work/ListenableWorker;

    .line 432
    .line 433
    .line 434
    move-result-object v0

    .line 435
    iput-object v0, v1, LK0/n;->p:Landroidx/work/ListenableWorker;

    .line 436
    .line 437
    :cond_d
    iget-object v0, v1, LK0/n;->p:Landroidx/work/ListenableWorker;

    .line 438
    .line 439
    if-nez v0, :cond_e

    .line 440
    .line 441
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 442
    .line 443
    .line 444
    move-result-object v0

    .line 445
    iget-object v2, v1, LK0/n;->o:LQ0/i;

    .line 446
    .line 447
    iget-object v2, v2, LQ0/i;->c:Ljava/lang/String;

    .line 448
    .line 449
    const/4 v2, 0x0

    .line 450
    new-array v2, v2, [Ljava/lang/Throwable;

    .line 451
    .line 452
    invoke-virtual {v0, v2}, LJ0/n;->b([Ljava/lang/Throwable;)V

    .line 453
    .line 454
    .line 455
    invoke-virtual {v1}, LK0/n;->g()V

    .line 456
    .line 457
    .line 458
    goto/16 :goto_a

    .line 459
    .line 460
    :cond_e
    const/4 v2, 0x0

    .line 461
    invoke-virtual {v0}, Landroidx/work/ListenableWorker;->isUsed()Z

    .line 462
    .line 463
    .line 464
    move-result v0

    .line 465
    if-eqz v0, :cond_f

    .line 466
    .line 467
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 468
    .line 469
    .line 470
    move-result-object v0

    .line 471
    iget-object v3, v1, LK0/n;->o:LQ0/i;

    .line 472
    .line 473
    iget-object v3, v3, LQ0/i;->c:Ljava/lang/String;

    .line 474
    .line 475
    new-array v2, v2, [Ljava/lang/Throwable;

    .line 476
    .line 477
    invoke-virtual {v0, v2}, LJ0/n;->b([Ljava/lang/Throwable;)V

    .line 478
    .line 479
    .line 480
    invoke-virtual {v1}, LK0/n;->g()V

    .line 481
    .line 482
    .line 483
    goto/16 :goto_a

    .line 484
    .line 485
    :cond_f
    iget-object v0, v1, LK0/n;->p:Landroidx/work/ListenableWorker;

    .line 486
    .line 487
    invoke-virtual {v0}, Landroidx/work/ListenableWorker;->setUsed()V

    .line 488
    .line 489
    .line 490
    invoke-virtual {v6}, Ls0/m;->c()V

    .line 491
    .line 492
    .line 493
    :try_start_6
    invoke-virtual {v5, v4}, LQ0/j;->e(Ljava/lang/String;)I

    .line 494
    .line 495
    .line 496
    move-result v0

    .line 497
    const/4 v8, 0x1

    .line 498
    if-ne v0, v8, :cond_11

    .line 499
    .line 500
    filled-new-array {v4}, [Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object v0

    .line 504
    const/4 v2, 0x2

    .line 505
    invoke-virtual {v5, v2, v0}, LQ0/j;->l(I[Ljava/lang/String;)V

    .line 506
    .line 507
    .line 508
    invoke-virtual {v7}, Ls0/m;->b()V

    .line 509
    .line 510
    .line 511
    iget-object v0, v5, LQ0/j;->f:Ljava/lang/Object;

    .line 512
    .line 513
    move-object v2, v0

    .line 514
    check-cast v2, LQ0/e;

    .line 515
    .line 516
    invoke-virtual {v2}, Ls0/p;->a()Lx0/j;

    .line 517
    .line 518
    .line 519
    move-result-object v5

    .line 520
    if-nez v4, :cond_10

    .line 521
    .line 522
    const/4 v8, 0x1

    .line 523
    invoke-interface {v5, v8}, Lw0/c;->h(I)V

    .line 524
    .line 525
    .line 526
    goto :goto_8

    .line 527
    :cond_10
    const/4 v8, 0x1

    .line 528
    invoke-interface {v5, v8, v4}, Lw0/c;->f(ILjava/lang/String;)V

    .line 529
    .line 530
    .line 531
    :goto_8
    invoke-virtual {v7}, Ls0/m;->c()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 532
    .line 533
    .line 534
    :try_start_7
    invoke-virtual {v5}, Lx0/j;->c()I

    .line 535
    .line 536
    .line 537
    invoke-virtual {v7}, Ls0/m;->m()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 538
    .line 539
    .line 540
    :try_start_8
    invoke-virtual {v7}, Ls0/m;->j()V

    .line 541
    .line 542
    .line 543
    invoke-virtual {v2, v5}, Ls0/p;->c(Lx0/j;)V

    .line 544
    .line 545
    .line 546
    const/4 v2, 0x1

    .line 547
    goto :goto_9

    .line 548
    :catchall_2
    move-exception v0

    .line 549
    invoke-virtual {v7}, Ls0/m;->j()V

    .line 550
    .line 551
    .line 552
    invoke-virtual {v2, v5}, Ls0/p;->c(Lx0/j;)V

    .line 553
    .line 554
    .line 555
    throw v0

    .line 556
    :catchall_3
    move-exception v0

    .line 557
    goto :goto_b

    .line 558
    :cond_11
    :goto_9
    invoke-virtual {v6}, Ls0/m;->m()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 559
    .line 560
    .line 561
    invoke-virtual {v6}, Ls0/m;->j()V

    .line 562
    .line 563
    .line 564
    if-eqz v2, :cond_13

    .line 565
    .line 566
    invoke-virtual {v1}, LK0/n;->h()Z

    .line 567
    .line 568
    .line 569
    move-result v0

    .line 570
    if-eqz v0, :cond_12

    .line 571
    .line 572
    goto :goto_a

    .line 573
    :cond_12
    new-instance v0, LS0/k;

    .line 574
    .line 575
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 576
    .line 577
    .line 578
    new-instance v16, LR0/n;

    .line 579
    .line 580
    iget-object v2, v1, LK0/n;->o:LQ0/i;

    .line 581
    .line 582
    iget-object v4, v1, LK0/n;->p:Landroidx/work/ListenableWorker;

    .line 583
    .line 584
    iget-object v5, v1, LK0/n;->q:Lg2/e;

    .line 585
    .line 586
    iget-object v6, v1, LK0/n;->k:Landroid/content/Context;

    .line 587
    .line 588
    move-object/from16 v18, v2

    .line 589
    .line 590
    move-object/from16 v20, v3

    .line 591
    .line 592
    move-object/from16 v19, v4

    .line 593
    .line 594
    move-object/from16 v21, v5

    .line 595
    .line 596
    move-object/from16 v17, v6

    .line 597
    .line 598
    invoke-direct/range {v16 .. v21}, LR0/n;-><init>(Landroid/content/Context;LQ0/i;Landroidx/work/ListenableWorker;LR0/p;Lg2/e;)V

    .line 599
    .line 600
    .line 601
    move-object/from16 v2, v16

    .line 602
    .line 603
    iget-object v3, v15, Lg2/e;->n:Ljava/lang/Object;

    .line 604
    .line 605
    check-cast v3, LT0/b;

    .line 606
    .line 607
    invoke-virtual {v3, v2}, LT0/b;->execute(Ljava/lang/Runnable;)V

    .line 608
    .line 609
    .line 610
    new-instance v3, LB3/g;

    .line 611
    .line 612
    iget-object v2, v2, LR0/n;->k:LS0/k;

    .line 613
    .line 614
    const/4 v4, 0x3

    .line 615
    invoke-direct {v3, v1, v2, v0, v4}, LB3/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 616
    .line 617
    .line 618
    iget-object v4, v15, Lg2/e;->n:Ljava/lang/Object;

    .line 619
    .line 620
    check-cast v4, LT0/b;

    .line 621
    .line 622
    invoke-virtual {v2, v3, v4}, LS0/i;->a(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 623
    .line 624
    .line 625
    iget-object v2, v1, LK0/n;->z:Ljava/lang/String;

    .line 626
    .line 627
    new-instance v3, LA1/d;

    .line 628
    .line 629
    invoke-direct {v3, v1, v0, v2}, LA1/d;-><init>(LK0/n;LS0/k;Ljava/lang/String;)V

    .line 630
    .line 631
    .line 632
    iget-object v2, v15, Lg2/e;->l:Ljava/lang/Object;

    .line 633
    .line 634
    check-cast v2, LR0/j;

    .line 635
    .line 636
    invoke-virtual {v0, v3, v2}, LS0/i;->a(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 637
    .line 638
    .line 639
    goto :goto_a

    .line 640
    :cond_13
    invoke-virtual {v1}, LK0/n;->f()V

    .line 641
    .line 642
    .line 643
    :goto_a
    return-void

    .line 644
    :goto_b
    invoke-virtual {v6}, Ls0/m;->j()V

    .line 645
    .line 646
    .line 647
    throw v0

    .line 648
    :goto_c
    invoke-interface {v11}, Landroid/database/Cursor;->close()V

    .line 649
    .line 650
    .line 651
    invoke-virtual {v10}, Ls0/n;->j()V

    .line 652
    .line 653
    .line 654
    throw v0

    .line 655
    :goto_d
    invoke-virtual {v6}, Ls0/m;->j()V

    .line 656
    .line 657
    .line 658
    throw v0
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
