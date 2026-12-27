.class public final Lcom/anagh/openliquid/internal/ioslauncher/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/anagh/openliquid/internal/e2;


# instance fields
.field public final synthetic k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->I0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;Z)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/high16 v2, 0x3f800000    # 1.0f

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Landroid/view/View;->setScaleX(F)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1, v2}, Landroid/view/View;->setScaleY(F)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->y0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Ljava/lang/Runnable;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v1, v2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->C0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Ljava/lang/Runnable;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v1, v2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 49
    .line 50
    .line 51
    :cond_0
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->P0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_1

    .line 56
    .line 57
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getStateTransitionAnimation()Lcom/anagh/openliquid/internal/D2;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/D2;->c()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/D2;->d()V

    .line 65
    .line 66
    .line 67
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/Launcher;->isUnlockAnim:Z

    .line 68
    .line 69
    if-eqz v1, :cond_2

    .line 70
    .line 71
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->t0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-nez v1, :cond_2

    .line 76
    .line 77
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->prepareOpenAnimation()V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_1
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->B0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Ljava/lang/Runnable;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-interface {v1}, Ljava/lang/Runnable;->run()V

    .line 86
    .line 87
    .line 88
    :cond_2
    :goto_0
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->A0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Lw3/d0;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    if-eqz v1, :cond_3

    .line 93
    .line 94
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->A0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Lw3/d0;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {v1}, Lw3/d0;->b()Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-eqz v1, :cond_3

    .line 103
    .line 104
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->A0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Lw3/d0;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {v1}, Lw3/d0;->a()V

    .line 109
    .line 110
    .line 111
    :cond_3
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->s0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Landroidx/appcompat/app/h;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    invoke-static {v1}, Lcom/bumptech/glide/d;->N(Landroid/app/Dialog;)V

    .line 116
    .line 117
    .line 118
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->G0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V

    .line 119
    .line 120
    .line 121
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->z0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Landroidx/appcompat/app/h;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-static {v1}, Lcom/bumptech/glide/d;->N(Landroid/app/Dialog;)V

    .line 126
    .line 127
    .line 128
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->L0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V

    .line 129
    .line 130
    .line 131
    return-void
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

.method public final b()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->E0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Ljava/util/concurrent/ExecutorService;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, Ljava/util/concurrent/ExecutorService;->isShutdown()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    :try_start_0
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->E0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Ljava/util/concurrent/ExecutorService;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, Lcom/anagh/openliquid/internal/ioslauncher/g;

    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    invoke-direct {v1, p0, v2}, Lcom/anagh/openliquid/internal/ioslauncher/g;-><init>(Lcom/anagh/openliquid/internal/ioslauncher/i;I)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :catch_0
    move-exception v0

    .line 34
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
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

.method public final bindAllApplications(Ljava/util/ArrayList;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Launcher;->appsLibraryLayout:Lcom/anagh/openliquid/internal/appslibrary/n;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1, p1}, Lcom/anagh/openliquid/internal/appslibrary/n;->setApps(Ljava/util/ArrayList;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/Launcher;->onAllAppsChanged(Ljava/util/ArrayList;)V

    .line 11
    .line 12
    .line 13
    return-void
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
.end method

.method public final c()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->T0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V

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

.method public final f()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    return v0
.end method

.method public final g()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/anagh/openliquid/internal/Launcher;->appsLibraryLayout:Lcom/anagh/openliquid/internal/appslibrary/n;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/appslibrary/n;->J()V

    .line 8
    .line 9
    .line 10
    :cond_0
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
.end method

.method public final i()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/Launcher;->autoRearrange:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->rearrangeApps(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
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

.method public final l()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/Launcher;->isUnlockAnim:Z

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->t0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->prepareOpenAnimation()V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->trySchedulePlayOpenAnimation()V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void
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

.method public final n()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 2
    .line 3
    invoke-static {v0}, Lw3/P;->e(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Lw3/P;->b:Lw3/O;

    .line 13
    .line 14
    iget-boolean v1, v1, Lw3/O;->g:Z

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->Z0()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    :try_start_0
    new-instance v0, Lcom/anagh/openliquid/internal/appslibrary/n;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 29
    .line 30
    invoke-direct {v0, v1}, Lcom/anagh/openliquid/internal/appslibrary/n;-><init>(Landroid/content/Context;)V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 34
    .line 35
    iput-object v0, v1, Lcom/anagh/openliquid/internal/Launcher;->appsLibraryLayout:Lcom/anagh/openliquid/internal/appslibrary/n;

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/appslibrary/n;->getCallBack()Lcom/anagh/openliquid/internal/N1;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    const-string v3, "apps_library"

    .line 42
    .line 43
    const/4 v4, 0x1

    .line 44
    invoke-virtual {v1, v0, v2, v3, v4}, Lcom/anagh/openliquid/internal/Launcher;->addToCustomContentPage(Landroid/view/View;Lcom/anagh/openliquid/internal/N1;Ljava/lang/String;I)V

    .line 45
    .line 46
    .line 47
    iget-object v1, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 48
    .line 49
    invoke-static {v1, v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->access$000(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;Lcom/anagh/openliquid/internal/appslibrary/n;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :catchall_0
    move-exception v0

    .line 54
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    :cond_0
    return-void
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

.method public final o()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 4
    .line 5
    const-class v2, Lcom/anagh/openliquid/MainActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 11
    .line 12
    .line 13
    return-void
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

.method public final onCreate()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getTinyDB()Lw3/k0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->N0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;Lw3/k0;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Landroid/app/WallpaperManager;->getInstance(Landroid/content/Context;)Landroid/app/WallpaperManager;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iput-object v1, v0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mWallpaperManager:Landroid/app/WallpaperManager;

    .line 15
    .line 16
    new-instance v1, Lw3/d0;

    .line 17
    .line 18
    invoke-direct {v1, v0}, Lw3/d0;-><init>(Landroid/content/Context;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0, v1}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->M0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;Lw3/d0;)V

    .line 22
    .line 23
    .line 24
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->D0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Lw3/k0;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-string v2, "parallax_zoom_animations"

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Lw3/k0;->b(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    iget-object v1, v0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mWallpaperManager:Landroid/app/WallpaperManager;

    .line 37
    .line 38
    if-eqz v1, :cond_0

    .line 39
    .line 40
    invoke-virtual {v1}, Landroid/app/WallpaperManager;->getWallpaperInfo()Landroid/app/WallpaperInfo;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    if-eqz v1, :cond_0

    .line 45
    .line 46
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iget-object v2, v0, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->mWallpaperManager:Landroid/app/WallpaperManager;

    .line 51
    .line 52
    invoke-virtual {v2}, Landroid/app/WallpaperManager;->getWallpaperInfo()Landroid/app/WallpaperInfo;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v2}, Landroid/app/WallpaperInfo;->getPackageName()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_0

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    new-instance v1, Landroid/content/Intent;

    .line 68
    .line 69
    const-string v2, "android.service.wallpaper.CHANGE_LIVE_WALLPAPER"

    .line 70
    .line 71
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    new-instance v2, Landroid/content/ComponentName;

    .line 75
    .line 76
    const-class v3, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperService;

    .line 77
    .line 78
    invoke-direct {v2, v0, v3}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 79
    .line 80
    .line 81
    const-string v3, "android.service.wallpaper.extra.LIVE_WALLPAPER_COMPONENT"

    .line 82
    .line 83
    invoke-virtual {v1, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 87
    .line 88
    .line 89
    :cond_1
    :goto_0
    return-void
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

.method public final onDestroy()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->K0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->y0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Ljava/lang/Runnable;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v1, v2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->B0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Ljava/lang/Runnable;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v1, v2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->C0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Ljava/lang/Runnable;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1, v2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 43
    .line 44
    .line 45
    :cond_0
    :try_start_0
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const/4 v2, 0x0

    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    goto :goto_0

    .line 61
    :catchall_0
    nop

    .line 62
    goto :goto_1

    .line 63
    :cond_1
    move-object v1, v2

    .line 64
    :goto_0
    if-eqz v1, :cond_3

    .line 65
    .line 66
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 67
    .line 68
    const/16 v4, 0x1e

    .line 69
    .line 70
    if-lt v3, v4, :cond_2

    .line 71
    .line 72
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnApplyWindowInsetsListener(Landroid/view/View$OnApplyWindowInsetsListener;)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_2
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnSystemUiVisibilityChangeListener(Landroid/view/View$OnSystemUiVisibilityChangeListener;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    .line 78
    .line 79
    :cond_3
    :goto_1
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->A0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Lw3/d0;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    if-eqz v1, :cond_4

    .line 84
    .line 85
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->A0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Lw3/d0;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v1}, Lw3/d0;->b()Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-eqz v1, :cond_4

    .line 94
    .line 95
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->A0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Lw3/d0;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v1}, Lw3/d0;->a()V

    .line 100
    .line 101
    .line 102
    :cond_4
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->s0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Landroidx/appcompat/app/h;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-static {v1}, Lcom/bumptech/glide/d;->N(Landroid/app/Dialog;)V

    .line 107
    .line 108
    .line 109
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->G0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V

    .line 110
    .line 111
    .line 112
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->z0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Landroidx/appcompat/app/h;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-static {v1}, Lcom/bumptech/glide/d;->N(Landroid/app/Dialog;)V

    .line 117
    .line 118
    .line 119
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->L0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->release()V

    .line 123
    .line 124
    .line 125
    return-void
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

.method public final onPause()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->I0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;Z)V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    invoke-static {v0, v1, v2}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->J0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;J)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->y0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Ljava/lang/Runnable;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v1, v2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->C0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Ljava/lang/Runnable;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v1, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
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

.method public final onResume()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->I0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;Z)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->D0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Lw3/k0;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->D0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Lw3/k0;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const-string v3, "not_show_exit_dialog"

    .line 18
    .line 19
    invoke-virtual {v2, v3}, Lw3/k0;->b(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_1

    .line 24
    .line 25
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->r0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->x0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-lt v2, v3, :cond_0

    .line 34
    .line 35
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->R0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->r0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    add-int/2addr v2, v1

    .line 44
    invoke-static {v0, v2}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->F0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;I)V

    .line 45
    .line 46
    .line 47
    :cond_1
    :goto_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 48
    .line 49
    const/16 v2, 0x1b

    .line 50
    .line 51
    if-lt v1, v2, :cond_2

    .line 52
    .line 53
    invoke-static {v0}, Ll3/f;->v(Landroid/content/Context;)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_2

    .line 58
    .line 59
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->E0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Ljava/util/concurrent/ExecutorService;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-interface {v1}, Ljava/util/concurrent/ExecutorService;->isShutdown()Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-nez v1, :cond_2

    .line 68
    .line 69
    :try_start_0
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->E0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Ljava/util/concurrent/ExecutorService;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    new-instance v2, Lcom/anagh/openliquid/internal/ioslauncher/g;

    .line 74
    .line 75
    const/4 v3, 0x0

    .line 76
    invoke-direct {v2, p0, v3}, Lcom/anagh/openliquid/internal/ioslauncher/g;-><init>(Lcom/anagh/openliquid/internal/ioslauncher/i;I)V

    .line 77
    .line 78
    .line 79
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :catch_0
    move-exception v1

    .line 84
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    :cond_2
    :goto_1
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->trySchedulePlayOpenAnimation()V

    .line 88
    .line 89
    .line 90
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/Launcher;->isOpenCloseAnim:Z

    .line 91
    .line 92
    if-eqz v1, :cond_8

    .line 93
    .line 94
    sget-boolean v1, Lcom/anagh/openliquid/internal/f3;->f:Z

    .line 95
    .line 96
    if-eqz v1, :cond_8

    .line 97
    .line 98
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->t0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-nez v1, :cond_8

    .line 103
    .line 104
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->P0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-nez v1, :cond_8

    .line 109
    .line 110
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getStateTransitionAnimation()Lcom/anagh/openliquid/internal/D2;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/D2;->l()Z

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    if-nez v1, :cond_8

    .line 119
    .line 120
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getStateTransitionAnimation()Lcom/anagh/openliquid/internal/D2;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/D2;->m:Z

    .line 125
    .line 126
    if-nez v1, :cond_3

    .line 127
    .line 128
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/D2;->n:Z

    .line 129
    .line 130
    if-nez v1, :cond_3

    .line 131
    .line 132
    goto :goto_4

    .line 133
    :cond_3
    iget-object v1, v0, Lcom/anagh/openliquid/internal/D2;->a:Lcom/anagh/openliquid/internal/Launcher;

    .line 134
    .line 135
    if-eqz v1, :cond_7

    .line 136
    .line 137
    iget-boolean v2, v1, Lcom/anagh/openliquid/internal/Launcher;->isOpenCloseAnim:Z

    .line 138
    .line 139
    if-eqz v2, :cond_7

    .line 140
    .line 141
    :try_start_1
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    const-string v3, "animator_duration_scale"

    .line 146
    .line 147
    const/high16 v4, 0x3f800000    # 1.0f

    .line 148
    .line 149
    invoke-static {v2, v3, v4}, Landroid/provider/Settings$Global;->getFloat(Landroid/content/ContentResolver;Ljava/lang/String;F)F

    .line 150
    .line 151
    .line 152
    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 153
    const/4 v3, 0x0

    .line 154
    cmpl-float v2, v2, v3

    .line 155
    .line 156
    if-lez v2, :cond_7

    .line 157
    .line 158
    goto :goto_2

    .line 159
    :catchall_0
    nop

    .line 160
    :goto_2
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/D2;->l()Z

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    if-eqz v2, :cond_4

    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_4
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    if-nez v1, :cond_5

    .line 172
    .line 173
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/D2;->d()V

    .line 174
    .line 175
    .line 176
    goto :goto_4

    .line 177
    :cond_5
    iget-object v2, v0, Lcom/anagh/openliquid/internal/D2;->C:Lcom/anagh/openliquid/internal/x1;

    .line 178
    .line 179
    invoke-virtual {v1, v2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 180
    .line 181
    .line 182
    iget-boolean v3, v0, Lcom/anagh/openliquid/internal/D2;->m:Z

    .line 183
    .line 184
    if-eqz v3, :cond_6

    .line 185
    .line 186
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 187
    .line 188
    .line 189
    move-result v3

    .line 190
    if-lez v3, :cond_6

    .line 191
    .line 192
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 193
    .line 194
    .line 195
    move-result v3

    .line 196
    if-lez v3, :cond_6

    .line 197
    .line 198
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/D2;->n(Lcom/anagh/openliquid/internal/DragLayer;)Z

    .line 199
    .line 200
    .line 201
    move-result v0

    .line 202
    if-nez v0, :cond_6

    .line 203
    .line 204
    goto :goto_4

    .line 205
    :cond_6
    invoke-virtual {v1, v2}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 206
    .line 207
    .line 208
    goto :goto_4

    .line 209
    :cond_7
    :goto_3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/D2;->d()V

    .line 210
    .line 211
    .line 212
    goto :goto_4

    .line 213
    :cond_8
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/Launcher;->isOpenCloseAnim:Z

    .line 214
    .line 215
    if-nez v1, :cond_9

    .line 216
    .line 217
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getStateTransitionAnimation()Lcom/anagh/openliquid/internal/D2;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/D2;->c()V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/D2;->d()V

    .line 225
    .line 226
    .line 227
    :cond_9
    :goto_4
    return-void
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

.method public final onWindowFocusChanged(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->trySchedulePlayOpenAnimation()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final q()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->y0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Ljava/lang/Runnable;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/Launcher;->isUnlockAnim:Z

    .line 21
    .line 22
    if-eqz v1, :cond_3

    .line 23
    .line 24
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->t0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->v0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_2

    .line 36
    .line 37
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->w0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)J

    .line 38
    .line 39
    .line 40
    move-result-wide v1

    .line 41
    const-wide/16 v3, 0x0

    .line 42
    .line 43
    cmp-long v5, v1, v3

    .line 44
    .line 45
    if-lez v5, :cond_3

    .line 46
    .line 47
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 48
    .line 49
    .line 50
    move-result-wide v1

    .line 51
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->w0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)J

    .line 52
    .line 53
    .line 54
    move-result-wide v3

    .line 55
    sub-long/2addr v1, v3

    .line 56
    const-wide/16 v3, 0x5dc

    .line 57
    .line 58
    cmp-long v5, v1, v3

    .line 59
    .line 60
    if-gez v5, :cond_3

    .line 61
    .line 62
    :cond_2
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->prepareOpenAnimation()V

    .line 63
    .line 64
    .line 65
    :cond_3
    :goto_0
    return-void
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

.method public final r()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 2
    .line 3
    invoke-static {v0}, Lw3/P;->e(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lw3/P;->b:Lw3/O;

    .line 7
    .line 8
    iget-boolean v0, v0, Lw3/O;->h:Z

    .line 9
    .line 10
    return v0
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

.method public final s()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->trySchedulePlayOpenAnimation()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/anagh/weather/network/OpenWeather;->getInstance()Lcom/anagh/weather/network/OpenWeather;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1, v0}, Lcom/anagh/weather/network/OpenWeather;->checkLocationChangeOnUnlock(Landroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    return-void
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

.method public final t()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 2
    .line 3
    invoke-static {v0}, Lw3/P;->e(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lw3/P;->b:Lw3/O;

    .line 7
    .line 8
    iget-boolean v0, v0, Lw3/O;->g:Z

    .line 9
    .line 10
    return v0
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

.method public final u()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Launcher;->leftPage:Lo3/d;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/ioslauncher/i;->w()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, v0, Lcom/anagh/openliquid/internal/Launcher;->appsLibraryLayout:Lcom/anagh/openliquid/internal/appslibrary/n;

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/ioslauncher/i;->n()V

    .line 15
    .line 16
    .line 17
    :cond_1
    return-void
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

.method public final v()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroid/view/View;->getScaleX()F

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/high16 v2, 0x3f800000    # 1.0f

    .line 18
    .line 19
    cmpl-float v1, v1, v2

    .line 20
    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Landroid/view/View;->getScaleY()F

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    cmpl-float v1, v1, v2

    .line 32
    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    :cond_0
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v1, v2}, Landroid/view/View;->setScaleX(F)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0, v2}, Landroid/view/View;->setScaleY(F)V

    .line 47
    .line 48
    .line 49
    :cond_1
    return-void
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

.method public final w()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 2
    .line 3
    invoke-static {v0}, Lw3/P;->e(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Lw3/P;->b:Lw3/O;

    .line 13
    .line 14
    iget-boolean v1, v1, Lw3/O;->h:Z

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->Y0()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 27
    .line 28
    new-instance v1, Lo3/d;

    .line 29
    .line 30
    iget-object v2, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 31
    .line 32
    invoke-direct {v1, v2}, Lo3/d;-><init>(Landroid/content/Context;)V

    .line 33
    .line 34
    .line 35
    iput-object v1, v0, Lcom/anagh/openliquid/internal/Launcher;->leftPage:Lo3/d;

    .line 36
    .line 37
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 38
    .line 39
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Launcher;->leftPage:Lo3/d;

    .line 40
    .line 41
    invoke-virtual {v1}, Lo3/d;->getCallBack()Lcom/anagh/openliquid/internal/N1;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const-string v3, "custom_content"

    .line 46
    .line 47
    const/4 v4, 0x0

    .line 48
    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/anagh/openliquid/internal/Launcher;->addToCustomContentPage(Landroid/view/View;Lcom/anagh/openliquid/internal/N1;Ljava/lang/String;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :catchall_0
    move-exception v0

    .line 53
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    :cond_0
    return-void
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

.method public final x()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/anagh/openliquid/internal/Launcher;->appsLibraryLayout:Lcom/anagh/openliquid/internal/appslibrary/n;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/appslibrary/n;->J()V

    .line 8
    .line 9
    .line 10
    :cond_0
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
.end method
