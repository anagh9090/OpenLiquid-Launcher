.class public final Lcom/anagh/openliquid/internal/B0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/Folder;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/Folder;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/internal/B0;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/B0;->l:Lcom/anagh/openliquid/internal/Folder;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lcom/anagh/openliquid/internal/B0;->k:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Lcom/anagh/openliquid/internal/B0;->l:Lcom/anagh/openliquid/internal/Folder;

    .line 9
    .line 10
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Folder;->s:Lcom/anagh/openliquid/internal/P0;

    .line 11
    .line 12
    iget-object v2, v2, Lcom/anagh/openliquid/internal/P0;->B:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    const/4 v3, 0x1

    .line 19
    if-gt v2, v3, :cond_2

    .line 20
    .line 21
    iget-object v4, v1, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 22
    .line 23
    if-ne v2, v3, :cond_0

    .line 24
    .line 25
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Folder;->s:Lcom/anagh/openliquid/internal/P0;

    .line 26
    .line 27
    iget-wide v5, v2, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 28
    .line 29
    iget-wide v7, v2, Lcom/anagh/openliquid/internal/i1;->n:J

    .line 30
    .line 31
    invoke-virtual {v4, v5, v6, v7, v8}, Lcom/anagh/openliquid/internal/Launcher;->getCellLayout(JJ)Lcom/anagh/openliquid/internal/CellLayout;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    iget-object v5, v1, Lcom/anagh/openliquid/internal/Folder;->s:Lcom/anagh/openliquid/internal/P0;

    .line 36
    .line 37
    iget-object v5, v5, Lcom/anagh/openliquid/internal/P0;->B:Ljava/util/ArrayList;

    .line 38
    .line 39
    const/4 v6, 0x0

    .line 40
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    move-object v7, v5

    .line 45
    check-cast v7, Lcom/anagh/openliquid/internal/W2;

    .line 46
    .line 47
    invoke-virtual {v4, v2, v7}, Lcom/anagh/openliquid/internal/Launcher;->createShortcut(Landroid/view/ViewGroup;Lcom/anagh/openliquid/internal/W2;)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    iget-object v5, v1, Lcom/anagh/openliquid/internal/Folder;->s:Lcom/anagh/openliquid/internal/P0;

    .line 52
    .line 53
    iget-wide v8, v5, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 54
    .line 55
    iget-wide v10, v5, Lcom/anagh/openliquid/internal/i1;->n:J

    .line 56
    .line 57
    iget v12, v5, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 58
    .line 59
    iget v13, v5, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 60
    .line 61
    iget-object v6, v1, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 62
    .line 63
    invoke-static/range {v6 .. v13}, Lcom/anagh/openliquid/internal/LauncherModel;->d(Landroid/content/Context;Lcom/anagh/openliquid/internal/i1;JJII)V

    .line 64
    .line 65
    .line 66
    :goto_0
    move-object v6, v2

    .line 67
    goto :goto_1

    .line 68
    :cond_0
    const/4 v2, 0x0

    .line 69
    goto :goto_0

    .line 70
    :goto_1
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 71
    .line 72
    invoke-virtual {v2}, Landroid/view/View;->clearAnimation()V

    .line 73
    .line 74
    .line 75
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 76
    .line 77
    iget-object v5, v1, Lcom/anagh/openliquid/internal/Folder;->s:Lcom/anagh/openliquid/internal/P0;

    .line 78
    .line 79
    invoke-virtual {v4, v2, v5, v3}, Lcom/anagh/openliquid/internal/Launcher;->removeItem(Landroid/view/View;Lcom/anagh/openliquid/internal/i1;Z)Z

    .line 80
    .line 81
    .line 82
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 83
    .line 84
    instance-of v3, v2, Lcom/anagh/openliquid/internal/q0;

    .line 85
    .line 86
    if-eqz v3, :cond_1

    .line 87
    .line 88
    iget-object v3, v1, Lcom/anagh/openliquid/internal/Folder;->r:Lcom/anagh/openliquid/internal/d0;

    .line 89
    .line 90
    check-cast v2, Lcom/anagh/openliquid/internal/q0;

    .line 91
    .line 92
    iget-object v3, v3, Lcom/anagh/openliquid/internal/d0;->l:Ljava/util/ArrayList;

    .line 93
    .line 94
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    :cond_1
    if-eqz v6, :cond_2

    .line 98
    .line 99
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    iget-object v1, v1, Lcom/anagh/openliquid/internal/Folder;->s:Lcom/anagh/openliquid/internal/P0;

    .line 104
    .line 105
    iget-wide v7, v1, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 106
    .line 107
    iget-wide v9, v1, Lcom/anagh/openliquid/internal/i1;->n:J

    .line 108
    .line 109
    iget v11, v1, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 110
    .line 111
    iget v12, v1, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 112
    .line 113
    iget v13, v1, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 114
    .line 115
    iget v14, v1, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 116
    .line 117
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    .line 119
    .line 120
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    const/4 v15, 0x0

    .line 124
    const/16 v16, 0x1

    .line 125
    .line 126
    invoke-virtual/range {v5 .. v16}, Lcom/anagh/openliquid/internal/Workspace;->x0(Landroid/view/View;JJIIIIZZ)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v6}, Landroid/view/View;->requestFocus()Z

    .line 130
    .line 131
    .line 132
    :cond_2
    return-void

    .line 133
    :pswitch_0
    iget-object v1, v0, Lcom/anagh/openliquid/internal/B0;->l:Lcom/anagh/openliquid/internal/Folder;

    .line 134
    .line 135
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Folder;->getItemCount()I

    .line 136
    .line 137
    .line 138
    move-result v2

    .line 139
    const/4 v3, 0x1

    .line 140
    if-gt v2, v3, :cond_3

    .line 141
    .line 142
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Folder;->Y()V

    .line 143
    .line 144
    .line 145
    :cond_3
    return-void

    .line 146
    :pswitch_1
    iget-object v1, v0, Lcom/anagh/openliquid/internal/B0;->l:Lcom/anagh/openliquid/internal/Folder;

    .line 147
    .line 148
    iget-object v1, v1, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 149
    .line 150
    const/16 v2, 0x12c

    .line 151
    .line 152
    const/4 v3, 0x0

    .line 153
    const/4 v4, 0x1

    .line 154
    invoke-virtual {v1, v4, v2, v3}, Lcom/anagh/openliquid/internal/Launcher;->exitSpringLoadedDragModeDelayed(ZILjava/lang/Runnable;)V

    .line 155
    .line 156
    .line 157
    return-void

    .line 158
    nop

    .line 159
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
