.class public final synthetic Lcom/anagh/openliquid/internal/n1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Z

.field public final synthetic m:Landroid/view/KeyEvent$Callback;


# direct methods
.method public synthetic constructor <init>(Landroid/view/KeyEvent$Callback;ZI)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/anagh/openliquid/internal/n1;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/n1;->m:Landroid/view/KeyEvent$Callback;

    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/n1;->l:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/n1;->l:Z

    .line 4
    .line 5
    iget-object v3, p0, Lcom/anagh/openliquid/internal/n1;->m:Landroid/view/KeyEvent$Callback;

    .line 6
    .line 7
    iget v4, p0, Lcom/anagh/openliquid/internal/n1;->k:I

    .line 8
    .line 9
    packed-switch v4, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast v3, Lcom/anagh/openliquid/internal/Workspace;

    .line 13
    .line 14
    iget-object v4, v3, Lcom/anagh/openliquid/internal/Workspace;->N0:Lcom/anagh/openliquid/internal/b0;

    .line 15
    .line 16
    if-eqz v4, :cond_4

    .line 17
    .line 18
    iget-object v4, v4, Lcom/anagh/openliquid/internal/b0;->a:Lcom/anagh/openliquid/internal/g1;

    .line 19
    .line 20
    if-nez v4, :cond_0

    .line 21
    .line 22
    goto :goto_2

    .line 23
    :cond_0
    if-eqz v2, :cond_3

    .line 24
    .line 25
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Workspace;->getNumLeftCustomPages()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/O2;->getPageCount()I

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Workspace;->getNumRightCustomPages()I

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    sub-int/2addr v5, v6

    .line 38
    :goto_0
    if-ge v2, v5, :cond_4

    .line 39
    .line 40
    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    instance-of v7, v6, Lcom/anagh/openliquid/internal/CellLayout;

    .line 45
    .line 46
    if-eqz v7, :cond_2

    .line 47
    .line 48
    check-cast v6, Lcom/anagh/openliquid/internal/CellLayout;

    .line 49
    .line 50
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/O2;->getCurrentPage()I

    .line 51
    .line 52
    .line 53
    move-result v7

    .line 54
    if-ne v2, v7, :cond_1

    .line 55
    .line 56
    const/4 v7, 0x1

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    const/4 v7, 0x0

    .line 59
    :goto_1
    invoke-virtual {v6, v4, v7}, Lcom/anagh/openliquid/internal/CellLayout;->e(Lcom/anagh/openliquid/internal/g1;Z)V

    .line 60
    .line 61
    .line 62
    :cond_2
    add-int/2addr v2, v1

    .line 63
    goto :goto_0

    .line 64
    :cond_3
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Workspace;->getCurrentCellLayout()Lcom/anagh/openliquid/internal/CellLayout;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    if-eqz v0, :cond_4

    .line 69
    .line 70
    invoke-virtual {v0, v4, v1}, Lcom/anagh/openliquid/internal/CellLayout;->e(Lcom/anagh/openliquid/internal/g1;Z)V

    .line 71
    .line 72
    .line 73
    :cond_4
    :goto_2
    return-void

    .line 74
    :pswitch_0
    sget-object v1, Lcom/anagh/openliquid/internal/BlurScreenLayout;->T:Ljava/lang/Boolean;

    .line 75
    .line 76
    check-cast v3, Lcom/anagh/openliquid/internal/BlurScreenLayout;

    .line 77
    .line 78
    invoke-virtual {v3, v0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->A(Z)V

    .line 79
    .line 80
    .line 81
    if-eqz v2, :cond_5

    .line 82
    .line 83
    iget-object v0, v3, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 84
    .line 85
    if-eqz v0, :cond_5

    .line 86
    .line 87
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    if-eqz v1, :cond_5

    .line 92
    .line 93
    invoke-virtual {v3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    if-ne v1, v2, :cond_5

    .line 102
    .line 103
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 108
    .line 109
    .line 110
    :cond_5
    return-void

    .line 111
    :pswitch_1
    check-cast v3, Lcom/anagh/openliquid/internal/Launcher;

    .line 112
    .line 113
    iget-object v0, v3, Lcom/anagh/openliquid/internal/Launcher;->mState:Lcom/anagh/openliquid/internal/Q1;

    .line 114
    .line 115
    sget-object v1, Lcom/anagh/openliquid/internal/Q1;->o:Lcom/anagh/openliquid/internal/Q1;

    .line 116
    .line 117
    if-eq v0, v1, :cond_7

    .line 118
    .line 119
    iget-object v0, v3, Lcom/anagh/openliquid/internal/Launcher;->mWidgetsView:Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;

    .line 120
    .line 121
    if-nez v0, :cond_6

    .line 122
    .line 123
    goto :goto_3

    .line 124
    :cond_6
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;->clearFocus()V

    .line 125
    .line 126
    .line 127
    iget-object v0, v3, Lcom/anagh/openliquid/internal/Launcher;->mWidgetsView:Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;

    .line 128
    .line 129
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;->w()V

    .line 130
    .line 131
    .line 132
    iget-object v0, v3, Lcom/anagh/openliquid/internal/Launcher;->mWidgetsView:Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;

    .line 133
    .line 134
    const/16 v1, 0x8

    .line 135
    .line 136
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;->setVisibility(I)V

    .line 137
    .line 138
    .line 139
    iget-object v0, v3, Lcom/anagh/openliquid/internal/Launcher;->mWidgetsView:Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;

    .line 140
    .line 141
    sget-object v1, LA3/e;->l:LA3/e;

    .line 142
    .line 143
    invoke-virtual {v0, v1}, LA3/f;->setPanelStateInternal(LA3/e;)V

    .line 144
    .line 145
    .line 146
    iget-object v0, v3, Lcom/anagh/openliquid/internal/Launcher;->mWidgetsView:Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;

    .line 147
    .line 148
    invoke-virtual {v0}, LA3/f;->q()V

    .line 149
    .line 150
    .line 151
    iget-object v0, v3, Lcom/anagh/openliquid/internal/Launcher;->mWidgetsView:Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;

    .line 152
    .line 153
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;->A()V

    .line 154
    .line 155
    .line 156
    if-eqz v2, :cond_7

    .line 157
    .line 158
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Launcher;->onShakingAllApps()V

    .line 159
    .line 160
    .line 161
    :cond_7
    :goto_3
    return-void

    .line 162
    nop

    .line 163
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
