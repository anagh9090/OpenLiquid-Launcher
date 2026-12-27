.class public final Lcom/anagh/openliquid/internal/C0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm3/q;
.implements Lcom/anagh/openliquid/internal/r0;
.implements Lcom/anagh/openliquid/internal/I2;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/Folder;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/Folder;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/internal/C0;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/C0;->l:Lcom/anagh/openliquid/internal/Folder;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public A()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    return v0
.end method

.method public E()J
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/C0;->l:Lcom/anagh/openliquid/internal/Folder;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    :goto_0
    if-eqz v1, :cond_2

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/DragLayer;->isBackdropTarget(Landroid/view/View;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_1

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/DragLayer;->isOverlayUnderlyingFolder(Landroid/view/View;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    :cond_1
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/DragLayer;->getFolderBackdropGeneration()J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    return-wide v0

    .line 32
    :cond_2
    const-wide/16 v0, 0x0

    .line 33
    .line 34
    return-wide v0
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

.method public G()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/C0;->l:Lcom/anagh/openliquid/internal/Folder;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    sget-boolean v1, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 14
    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    iget-object v1, p0, Lcom/anagh/openliquid/internal/C0;->l:Lcom/anagh/openliquid/internal/Folder;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/DragLayer;->isBackdropTarget(Landroid/view/View;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    iget-object v1, p0, Lcom/anagh/openliquid/internal/C0;->l:Lcom/anagh/openliquid/internal/Folder;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/DragLayer;->isOverlayUnderlyingFolder(Landroid/view/View;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    :cond_1
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/DragLayer;->isRecordingBackdrop()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_2

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/DragLayer;->hasValidFolderBackdropNode()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    const/4 v0, 0x1

    .line 48
    return v0

    .line 49
    :cond_2
    const/4 v0, 0x0

    .line 50
    return v0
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

.method public i()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/C0;->l:Lcom/anagh/openliquid/internal/Folder;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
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

.method public j(Lcom/anagh/openliquid/internal/a;)V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lcom/anagh/openliquid/internal/C0;->k:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Lcom/anagh/openliquid/internal/C0;->l:Lcom/anagh/openliquid/internal/Folder;

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Folder;->M()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v1, v0, Lcom/anagh/openliquid/internal/C0;->l:Lcom/anagh/openliquid/internal/Folder;

    .line 15
    .line 16
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 17
    .line 18
    iget v3, v1, Lcom/anagh/openliquid/internal/Folder;->L:I

    .line 19
    .line 20
    iget v4, v1, Lcom/anagh/openliquid/internal/Folder;->J:I

    .line 21
    .line 22
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/FolderPagedView;->z0()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    iget v6, v2, Lcom/anagh/openliquid/internal/FolderPagedView;->E0:I

    .line 30
    .line 31
    div-int v7, v4, v6

    .line 32
    .line 33
    rem-int v7, v4, v6

    .line 34
    .line 35
    rem-int v8, v3, v6

    .line 36
    .line 37
    div-int v9, v3, v6

    .line 38
    .line 39
    if-ne v4, v3, :cond_0

    .line 40
    .line 41
    goto/16 :goto_8

    .line 42
    .line 43
    :cond_0
    const/4 v10, 0x1

    .line 44
    const/4 v11, -0x1

    .line 45
    if-le v4, v3, :cond_2

    .line 46
    .line 47
    if-ge v9, v5, :cond_1

    .line 48
    .line 49
    mul-int v11, v5, v6

    .line 50
    .line 51
    const/4 v8, 0x0

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const/4 v3, -0x1

    .line 54
    :goto_0
    const/4 v4, 0x1

    .line 55
    goto :goto_2

    .line 56
    :cond_2
    if-le v9, v5, :cond_3

    .line 57
    .line 58
    add-int/lit8 v4, v5, 0x1

    .line 59
    .line 60
    mul-int v4, v4, v6

    .line 61
    .line 62
    sub-int/2addr v4, v10

    .line 63
    add-int/lit8 v8, v6, -0x1

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_3
    const/4 v3, -0x1

    .line 67
    const/4 v4, -0x1

    .line 68
    :goto_1
    move v11, v4

    .line 69
    const/4 v4, -0x1

    .line 70
    :goto_2
    if-eq v3, v11, :cond_8

    .line 71
    .line 72
    add-int v9, v3, v4

    .line 73
    .line 74
    div-int v13, v9, v6

    .line 75
    .line 76
    rem-int v14, v9, v6

    .line 77
    .line 78
    iget v15, v2, Lcom/anagh/openliquid/internal/FolderPagedView;->G0:I

    .line 79
    .line 80
    rem-int v10, v14, v15

    .line 81
    .line 82
    div-int/2addr v14, v15

    .line 83
    invoke-virtual {v2, v13}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 84
    .line 85
    .line 86
    move-result-object v15

    .line 87
    check-cast v15, Lcom/anagh/openliquid/internal/CellLayout;

    .line 88
    .line 89
    iget-object v12, v15, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 90
    .line 91
    invoke-virtual {v12, v10, v14}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object v10

    .line 95
    if-eqz v10, :cond_7

    .line 96
    .line 97
    if-eq v5, v13, :cond_4

    .line 98
    .line 99
    invoke-virtual {v15, v10}, Lcom/anagh/openliquid/internal/CellLayout;->removeView(Landroid/view/View;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v10}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v12

    .line 106
    check-cast v12, Lcom/anagh/openliquid/internal/W2;

    .line 107
    .line 108
    invoke-virtual {v2, v10, v12, v3}, Lcom/anagh/openliquid/internal/FolderPagedView;->w0(Landroid/view/View;Lcom/anagh/openliquid/internal/W2;I)V

    .line 109
    .line 110
    .line 111
    goto :goto_6

    .line 112
    :cond_4
    invoke-virtual {v10}, Landroid/view/View;->getTranslationX()F

    .line 113
    .line 114
    .line 115
    move-result v12

    .line 116
    new-instance v13, Lcom/anagh/openliquid/internal/Q0;

    .line 117
    .line 118
    invoke-direct {v13, v2, v10, v12, v3}, Lcom/anagh/openliquid/internal/Q0;-><init>(Lcom/anagh/openliquid/internal/FolderPagedView;Landroid/view/View;FI)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v10}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    if-lez v4, :cond_5

    .line 126
    .line 127
    const/4 v12, 0x1

    .line 128
    goto :goto_3

    .line 129
    :cond_5
    const/4 v12, 0x0

    .line 130
    :goto_3
    iget-boolean v14, v2, Lcom/anagh/openliquid/internal/FolderPagedView;->y0:Z

    .line 131
    .line 132
    xor-int/2addr v12, v14

    .line 133
    if-eqz v12, :cond_6

    .line 134
    .line 135
    invoke-virtual {v10}, Landroid/view/View;->getWidth()I

    .line 136
    .line 137
    .line 138
    move-result v12

    .line 139
    neg-int v12, v12

    .line 140
    :goto_4
    int-to-float v12, v12

    .line 141
    goto :goto_5

    .line 142
    :cond_6
    invoke-virtual {v10}, Landroid/view/View;->getWidth()I

    .line 143
    .line 144
    .line 145
    move-result v12

    .line 146
    goto :goto_4

    .line 147
    :goto_5
    invoke-virtual {v3, v12}, Landroid/view/ViewPropertyAnimator;->translationXBy(F)Landroid/view/ViewPropertyAnimator;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    const-wide/16 v14, 0xe6

    .line 152
    .line 153
    invoke-virtual {v3, v14, v15}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    const-wide/16 v14, 0x0

    .line 158
    .line 159
    invoke-virtual {v3, v14, v15}, Landroid/view/ViewPropertyAnimator;->setStartDelay(J)Landroid/view/ViewPropertyAnimator;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    invoke-virtual {v3, v13}, Landroid/view/ViewPropertyAnimator;->withEndAction(Ljava/lang/Runnable;)Landroid/view/ViewPropertyAnimator;

    .line 164
    .line 165
    .line 166
    iget-object v3, v2, Lcom/anagh/openliquid/internal/FolderPagedView;->B0:Ljava/util/HashMap;

    .line 167
    .line 168
    invoke-virtual {v3, v10, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    :cond_7
    :goto_6
    move v3, v9

    .line 172
    const/4 v10, 0x1

    .line 173
    goto :goto_2

    .line 174
    :cond_8
    sub-int v3, v7, v8

    .line 175
    .line 176
    mul-int v3, v3, v4

    .line 177
    .line 178
    if-gtz v3, :cond_9

    .line 179
    .line 180
    goto :goto_8

    .line 181
    :cond_9
    invoke-virtual {v2, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    check-cast v3, Lcom/anagh/openliquid/internal/CellLayout;

    .line 186
    .line 187
    const/high16 v5, 0x41f00000    # 30.0f

    .line 188
    .line 189
    const/16 v21, 0x0

    .line 190
    .line 191
    :goto_7
    if-eq v8, v7, :cond_c

    .line 192
    .line 193
    add-int v6, v8, v4

    .line 194
    .line 195
    iget v9, v2, Lcom/anagh/openliquid/internal/FolderPagedView;->G0:I

    .line 196
    .line 197
    rem-int v10, v6, v9

    .line 198
    .line 199
    div-int v9, v6, v9

    .line 200
    .line 201
    iget-object v11, v3, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 202
    .line 203
    invoke-virtual {v11, v10, v9}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 204
    .line 205
    .line 206
    move-result-object v17

    .line 207
    if-eqz v17, :cond_a

    .line 208
    .line 209
    invoke-virtual/range {v17 .. v17}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v9

    .line 213
    check-cast v9, Lcom/anagh/openliquid/internal/i1;

    .line 214
    .line 215
    iget v10, v9, Lcom/anagh/openliquid/internal/i1;->u:I

    .line 216
    .line 217
    sub-int/2addr v10, v4

    .line 218
    iput v10, v9, Lcom/anagh/openliquid/internal/i1;->u:I

    .line 219
    .line 220
    :cond_a
    iget v9, v2, Lcom/anagh/openliquid/internal/FolderPagedView;->G0:I

    .line 221
    .line 222
    rem-int v18, v8, v9

    .line 223
    .line 224
    div-int v19, v8, v9

    .line 225
    .line 226
    const/16 v20, 0xe6

    .line 227
    .line 228
    const/16 v22, 0x1

    .line 229
    .line 230
    const/16 v23, 0x1

    .line 231
    .line 232
    move-object/from16 v16, v3

    .line 233
    .line 234
    invoke-virtual/range {v16 .. v23}, Lcom/anagh/openliquid/internal/CellLayout;->c(Landroid/view/View;IIIIZZ)Z

    .line 235
    .line 236
    .line 237
    move-result v3

    .line 238
    if-eqz v3, :cond_b

    .line 239
    .line 240
    float-to-int v3, v5

    .line 241
    add-int v21, v21, v3

    .line 242
    .line 243
    const v3, 0x3f666666    # 0.9f

    .line 244
    .line 245
    .line 246
    mul-float v5, v5, v3

    .line 247
    .line 248
    :cond_b
    move v8, v6

    .line 249
    move-object/from16 v3, v16

    .line 250
    .line 251
    goto :goto_7

    .line 252
    :cond_c
    :goto_8
    iget v2, v1, Lcom/anagh/openliquid/internal/Folder;->J:I

    .line 253
    .line 254
    iput v2, v1, Lcom/anagh/openliquid/internal/Folder;->L:I

    .line 255
    .line 256
    return-void

    .line 257
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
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

.method public r()Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/C0;->l:Lcom/anagh/openliquid/internal/Folder;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Folder;->Z()Landroid/graphics/Bitmap;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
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

.method public t()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/C0;->l:Lcom/anagh/openliquid/internal/Folder;

    .line 2
    .line 3
    iget v0, v0, Lcom/anagh/openliquid/internal/Folder;->F:F

    .line 4
    .line 5
    return v0
    .line 6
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

.method public y()Landroid/graphics/RenderNode;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/C0;->l:Lcom/anagh/openliquid/internal/Folder;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v1, v2

    .line 14
    :goto_0
    if-eqz v1, :cond_2

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/DragLayer;->isBackdropTarget(Landroid/view/View;)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-nez v3, :cond_1

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/DragLayer;->isOverlayUnderlyingFolder(Landroid/view/View;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    :cond_1
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/DragLayer;->isRecordingBackdrop()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/DragLayer;->getFolderBackdropNode()Landroid/graphics/RenderNode;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    return-object v0

    .line 39
    :cond_2
    return-object v2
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
