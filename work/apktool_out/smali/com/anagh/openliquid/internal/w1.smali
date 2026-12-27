.class public final Lcom/anagh/openliquid/internal/w1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/Launcher;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/Launcher;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/internal/w1;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/w1;->l:Lcom/anagh/openliquid/internal/Launcher;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/w1;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x0

    .line 8
    iget-object v2, p0, Lcom/anagh/openliquid/internal/w1;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 9
    .line 10
    invoke-virtual {v2, v0, v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->exitSpringLoadedDragModeDelayed(ZILjava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/w1;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 15
    .line 16
    const/4 v1, -0x1

    .line 17
    invoke-virtual {v0, v1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/w1;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->setOrientation()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :pswitch_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/w1;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->finishBindingItems()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/w1;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 34
    .line 35
    invoke-static {v0}, Lcom/anagh/openliquid/internal/Launcher;->D(Lcom/anagh/openliquid/internal/Launcher;)Landroid/view/ViewGroup;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    if-eqz v1, :cond_0

    .line 40
    .line 41
    invoke-static {v0}, Lcom/anagh/openliquid/internal/Launcher;->D(Lcom/anagh/openliquid/internal/Launcher;)Landroid/view/ViewGroup;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Landroid/view/View;->requestFocusFromTouch()Z

    .line 46
    .line 47
    .line 48
    :cond_0
    return-void

    .line 49
    :pswitch_4
    const/16 v0, 0x12c

    .line 50
    .line 51
    const/4 v1, 0x0

    .line 52
    iget-object v2, p0, Lcom/anagh/openliquid/internal/w1;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 53
    .line 54
    const/4 v3, 0x1

    .line 55
    invoke-virtual {v2, v3, v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->exitSpringLoadedDragModeDelayed(ZILjava/lang/Runnable;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :pswitch_5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/w1;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 60
    .line 61
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Launcher;->mDragLayer:Lcom/anagh/openliquid/internal/DragLayer;

    .line 62
    .line 63
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/DragLayer;->dismissOverlayView()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->showFirstRunClings()V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :pswitch_6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/w1;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 71
    .line 72
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Launcher;->mWidgetsModel:Ls3/h;

    .line 73
    .line 74
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->bindWidgetsModel(Ls3/h;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :pswitch_7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/w1;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 79
    .line 80
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Launcher;->mTmpAppsList:Ljava/util/ArrayList;

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->bindAllApplications(Ljava/util/ArrayList;)V

    .line 83
    .line 84
    .line 85
    const/4 v1, 0x0

    .line 86
    iput-object v1, v0, Lcom/anagh/openliquid/internal/Launcher;->mTmpAppsList:Ljava/util/ArrayList;

    .line 87
    .line 88
    return-void

    .line 89
    :pswitch_8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/w1;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 90
    .line 91
    iget-object v0, v0, Lcom/anagh/openliquid/internal/Launcher;->mWorkspace:Lcom/anagh/openliquid/internal/Workspace;

    .line 92
    .line 93
    if-eqz v0, :cond_4

    .line 94
    .line 95
    const/4 v1, 0x1

    .line 96
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Workspace;->v1(Z)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    const/4 v2, 0x0

    .line 104
    if-eqz v1, :cond_3

    .line 105
    .line 106
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    const/4 v3, 0x0

    .line 111
    :goto_0
    if-ge v3, v1, :cond_3

    .line 112
    .line 113
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    check-cast v4, Lcom/anagh/openliquid/internal/CellLayout;

    .line 118
    .line 119
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    .line 121
    .line 122
    sget-boolean v5, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 123
    .line 124
    if-nez v5, :cond_2

    .line 125
    .line 126
    invoke-static {}, Lw3/M;->K()Z

    .line 127
    .line 128
    .line 129
    move-result v5

    .line 130
    if-nez v5, :cond_2

    .line 131
    .line 132
    sget-boolean v5, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->j:Z

    .line 133
    .line 134
    if-eqz v5, :cond_1

    .line 135
    .line 136
    iget-object v5, v4, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 137
    .line 138
    iget v5, v5, Lcom/anagh/openliquid/internal/V2;->J:I

    .line 139
    .line 140
    if-lez v5, :cond_1

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_1
    new-instance v5, Lcom/anagh/openliquid/internal/x1;

    .line 144
    .line 145
    const/4 v6, 0x1

    .line 146
    invoke-direct {v5, v6, v4}, Lcom/anagh/openliquid/internal/x1;-><init>(ILjava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v4, v5}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 150
    .line 151
    .line 152
    :cond_2
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 153
    .line 154
    goto :goto_0

    .line 155
    :cond_3
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/Workspace;->v1(Z)V

    .line 156
    .line 157
    .line 158
    :cond_4
    return-void

    .line 159
    :pswitch_9
    iget-object v0, p0, Lcom/anagh/openliquid/internal/w1;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 160
    .line 161
    iget-object v0, v0, Lcom/anagh/openliquid/internal/Launcher;->mWorkspace:Lcom/anagh/openliquid/internal/Workspace;

    .line 162
    .line 163
    if-eqz v0, :cond_6

    .line 164
    .line 165
    iget v1, v0, Lcom/anagh/openliquid/internal/Workspace;->C0:I

    .line 166
    .line 167
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->A1()Z

    .line 168
    .line 169
    .line 170
    move-result v2

    .line 171
    if-nez v2, :cond_5

    .line 172
    .line 173
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/O2;->n0(I)V

    .line 174
    .line 175
    .line 176
    :cond_5
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    if-eqz v0, :cond_6

    .line 181
    .line 182
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    .line 183
    .line 184
    .line 185
    :cond_6
    return-void

    .line 186
    :pswitch_a
    iget-object v0, p0, Lcom/anagh/openliquid/internal/w1;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 187
    .line 188
    invoke-static {v0}, Lcom/anagh/openliquid/internal/Launcher;->E(Lcom/anagh/openliquid/internal/Launcher;)Z

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    if-nez v1, :cond_c

    .line 193
    .line 194
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 195
    .line 196
    .line 197
    move-result v1

    .line 198
    if-nez v1, :cond_c

    .line 199
    .line 200
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 201
    .line 202
    .line 203
    move-result v1

    .line 204
    if-nez v1, :cond_c

    .line 205
    .line 206
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Launcher;->mWorkspace:Lcom/anagh/openliquid/internal/Workspace;

    .line 207
    .line 208
    if-nez v1, :cond_7

    .line 209
    .line 210
    goto :goto_6

    .line 211
    :cond_7
    :try_start_0
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/O2;->getPageCount()I

    .line 212
    .line 213
    .line 214
    move-result v1

    .line 215
    invoke-static {v0}, Lcom/anagh/openliquid/internal/Launcher;->v(Lcom/anagh/openliquid/internal/Launcher;)I

    .line 216
    .line 217
    .line 218
    move-result v2

    .line 219
    invoke-static {v0}, Lcom/anagh/openliquid/internal/Launcher;->w(Lcom/anagh/openliquid/internal/Launcher;)Z

    .line 220
    .line 221
    .line 222
    move-result v3

    .line 223
    if-eqz v3, :cond_8

    .line 224
    .line 225
    if-ltz v2, :cond_8

    .line 226
    .line 227
    if-ge v2, v1, :cond_8

    .line 228
    .line 229
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Launcher;->mWorkspace:Lcom/anagh/openliquid/internal/Workspace;

    .line 230
    .line 231
    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 232
    .line 233
    .line 234
    move-result-object v3

    .line 235
    instance-of v4, v3, Lcom/anagh/openliquid/internal/CellLayout;

    .line 236
    .line 237
    if-eqz v4, :cond_8

    .line 238
    .line 239
    check-cast v3, Lcom/anagh/openliquid/internal/CellLayout;

    .line 240
    .line 241
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 242
    .line 243
    .line 244
    move-result-object v3

    .line 245
    invoke-static {v3}, Lcom/anagh/openliquid/internal/Launcher;->V(Lcom/anagh/openliquid/internal/V2;)V

    .line 246
    .line 247
    .line 248
    goto :goto_2

    .line 249
    :catchall_0
    move-exception v0

    .line 250
    goto :goto_5

    .line 251
    :cond_8
    :goto_2
    const/4 v3, 0x0

    .line 252
    :goto_3
    if-ge v3, v1, :cond_b

    .line 253
    .line 254
    if-ne v3, v2, :cond_9

    .line 255
    .line 256
    goto :goto_4

    .line 257
    :cond_9
    iget-object v4, v0, Lcom/anagh/openliquid/internal/Launcher;->mWorkspace:Lcom/anagh/openliquid/internal/Workspace;

    .line 258
    .line 259
    invoke-virtual {v4, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 260
    .line 261
    .line 262
    move-result-object v4

    .line 263
    instance-of v5, v4, Lcom/anagh/openliquid/internal/CellLayout;

    .line 264
    .line 265
    if-eqz v5, :cond_a

    .line 266
    .line 267
    check-cast v4, Lcom/anagh/openliquid/internal/CellLayout;

    .line 268
    .line 269
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 270
    .line 271
    .line 272
    move-result-object v4

    .line 273
    invoke-static {v4}, Lcom/anagh/openliquid/internal/Launcher;->V(Lcom/anagh/openliquid/internal/V2;)V

    .line 274
    .line 275
    .line 276
    :cond_a
    :goto_4
    add-int/lit8 v3, v3, 0x1

    .line 277
    .line 278
    goto :goto_3

    .line 279
    :cond_b
    invoke-static {v0}, Lcom/anagh/openliquid/internal/Launcher;->x(Lcom/anagh/openliquid/internal/Launcher;)Z

    .line 280
    .line 281
    .line 282
    move-result v1

    .line 283
    if-nez v1, :cond_c

    .line 284
    .line 285
    iget-object v0, v0, Lcom/anagh/openliquid/internal/Launcher;->leftPage:Lo3/d;

    .line 286
    .line 287
    if-eqz v0, :cond_c

    .line 288
    .line 289
    invoke-static {v0}, Lcom/anagh/openliquid/internal/Launcher;->W(Landroid/view/View;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 290
    .line 291
    .line 292
    goto :goto_6

    .line 293
    :goto_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    :cond_c
    :goto_6
    return-void

    .line 297
    :pswitch_data_0
    .packed-switch 0x0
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
