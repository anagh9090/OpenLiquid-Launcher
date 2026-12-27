.class public final LI3/j;
.super Landroidx/appcompat/app/h;
.source "SourceFile"


# instance fields
.field public final n:Ljava/lang/ref/WeakReference;

.field public final o:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

.field public final p:Landroid/widget/TextView;

.field public final q:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

.field public final r:Landroidx/appcompat/widget/AppCompatEditText;

.field public final s:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

.field public final t:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

.field public u:Ljava/lang/ref/WeakReference;

.field public v:J

.field public w:I


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/Launcher;)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Landroidx/appcompat/app/h;-><init>(Landroid/view/ContextThemeWrapper;I)V

    .line 3
    .line 4
    .line 5
    const-wide/16 v1, -0x1

    .line 6
    .line 7
    iput-wide v1, p0, LI3/j;->v:J

    .line 8
    .line 9
    iput v0, p0, LI3/j;->w:I

    .line 10
    .line 11
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-direct {v1, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, LI3/j;->n:Ljava/lang/ref/WeakReference;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const v1, 0x7f0d007e

    .line 27
    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-virtual {p1, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const v1, 0x7f0a0180

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 42
    .line 43
    iput-object v1, p0, LI3/j;->o:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 44
    .line 45
    const v1, 0x7f0a0187

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    check-cast v1, Landroid/widget/TextView;

    .line 53
    .line 54
    iput-object v1, p0, LI3/j;->p:Landroid/widget/TextView;

    .line 55
    .line 56
    const v1, 0x7f0a0233

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    check-cast v1, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 64
    .line 65
    iput-object v1, p0, LI3/j;->q:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 66
    .line 67
    const v1, 0x7f0a04e6

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    check-cast v1, Landroidx/appcompat/widget/AppCompatEditText;

    .line 75
    .line 76
    iput-object v1, p0, LI3/j;->r:Landroidx/appcompat/widget/AppCompatEditText;

    .line 77
    .line 78
    const v2, 0x7f0a04e4

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    check-cast v2, Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 86
    .line 87
    iput-object v2, p0, LI3/j;->s:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 88
    .line 89
    const v3, 0x7f0a04e5

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    check-cast v3, Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 97
    .line 98
    iput-object v3, p0, LI3/j;->t:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 99
    .line 100
    new-instance v4, LI3/h;

    .line 101
    .line 102
    const/4 v5, 0x0

    .line 103
    invoke-direct {v4, p0, v5}, LI3/h;-><init>(Landroid/view/KeyEvent$Callback;I)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 107
    .line 108
    .line 109
    if-eqz v2, :cond_0

    .line 110
    .line 111
    new-instance v1, LI3/i;

    .line 112
    .line 113
    const/4 v4, 0x0

    .line 114
    invoke-direct {v1, p0, v4}, LI3/i;-><init>(LI3/j;I)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 118
    .line 119
    .line 120
    :cond_0
    new-instance v1, LI3/i;

    .line 121
    .line 122
    const/4 v2, 0x1

    .line 123
    invoke-direct {v1, p0, v2}, LI3/i;-><init>(LI3/j;I)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v3, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 127
    .line 128
    .line 129
    iget-object v1, p0, Landroidx/appcompat/app/h;->m:Landroidx/appcompat/app/g;

    .line 130
    .line 131
    iput-object p1, v1, Landroidx/appcompat/app/g;->f:Landroid/view/View;

    .line 132
    .line 133
    iput-boolean v0, v1, Landroidx/appcompat/app/g;->g:Z

    .line 134
    .line 135
    new-instance p1, LH3/b;

    .line 136
    .line 137
    const/4 v0, 0x1

    .line 138
    invoke-direct {p1, v0, p0}, LH3/b;-><init>(ILjava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0, p1}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 142
    .line 143
    .line 144
    return-void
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
.end method


# virtual methods
.method public final f()V
    .locals 15

    .line 1
    iget-object v0, p0, LI3/j;->n:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/anagh/openliquid/internal/Launcher;

    .line 8
    .line 9
    if-eqz v0, :cond_a

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_a

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_a

    .line 22
    .line 23
    iget-object v1, p0, LI3/j;->u:Ljava/lang/ref/WeakReference;

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Lcom/anagh/openliquid/internal/a2;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object v1, v2

    .line 36
    :goto_0
    if-eqz v1, :cond_1

    .line 37
    .line 38
    invoke-virtual {v1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_1

    .line 43
    .line 44
    goto/16 :goto_4

    .line 45
    .line 46
    :cond_1
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-nez v0, :cond_2

    .line 51
    .line 52
    goto :goto_4

    .line 53
    :cond_2
    iget-wide v3, p0, LI3/j;->v:J

    .line 54
    .line 55
    const-wide/16 v5, 0x0

    .line 56
    .line 57
    cmp-long v7, v3, v5

    .line 58
    .line 59
    if-lez v7, :cond_7

    .line 60
    .line 61
    if-gtz v7, :cond_3

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    const/4 v6, 0x0

    .line 69
    const/4 v7, 0x0

    .line 70
    :goto_1
    if-ge v7, v5, :cond_6

    .line 71
    .line 72
    invoke-virtual {v0, v7}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v8

    .line 76
    instance-of v9, v8, Lcom/anagh/openliquid/internal/CellLayout;

    .line 77
    .line 78
    if-eqz v9, :cond_5

    .line 79
    .line 80
    check-cast v8, Lcom/anagh/openliquid/internal/CellLayout;

    .line 81
    .line 82
    invoke-virtual {v8}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 83
    .line 84
    .line 85
    move-result-object v8

    .line 86
    if-eqz v8, :cond_5

    .line 87
    .line 88
    invoke-virtual {v8}, Landroid/view/ViewGroup;->getChildCount()I

    .line 89
    .line 90
    .line 91
    move-result v9

    .line 92
    const/4 v10, 0x0

    .line 93
    :goto_2
    if-ge v10, v9, :cond_5

    .line 94
    .line 95
    invoke-virtual {v8, v10}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object v11

    .line 99
    instance-of v12, v11, Lcom/anagh/openliquid/internal/a2;

    .line 100
    .line 101
    if-eqz v12, :cond_4

    .line 102
    .line 103
    move-object v12, v11

    .line 104
    check-cast v12, Lcom/anagh/openliquid/internal/a2;

    .line 105
    .line 106
    invoke-virtual {v11}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v11

    .line 110
    instance-of v13, v11, Lcom/anagh/openliquid/internal/b2;

    .line 111
    .line 112
    if-eqz v13, :cond_4

    .line 113
    .line 114
    check-cast v11, Lcom/anagh/openliquid/internal/b2;

    .line 115
    .line 116
    iget-wide v13, v11, Lcom/anagh/openliquid/internal/i1;->k:J

    .line 117
    .line 118
    cmp-long v11, v13, v3

    .line 119
    .line 120
    if-nez v11, :cond_4

    .line 121
    .line 122
    move-object v2, v12

    .line 123
    goto :goto_3

    .line 124
    :cond_4
    add-int/lit8 v10, v10, 0x1

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_5
    add-int/lit8 v7, v7, 0x1

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_6
    :goto_3
    if-eqz v2, :cond_7

    .line 131
    .line 132
    move-object v1, v2

    .line 133
    goto :goto_4

    .line 134
    :cond_7
    iget v2, p0, LI3/j;->w:I

    .line 135
    .line 136
    if-lez v2, :cond_8

    .line 137
    .line 138
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/Workspace;->X0(I)Lcom/anagh/openliquid/internal/a2;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    if-eqz v0, :cond_8

    .line 143
    .line 144
    move-object v1, v0

    .line 145
    :cond_8
    :goto_4
    if-eqz v1, :cond_a

    .line 146
    .line 147
    iget-object v0, p0, LI3/j;->r:Landroidx/appcompat/widget/AppCompatEditText;

    .line 148
    .line 149
    invoke-virtual {v0}, Landroidx/appcompat/widget/AppCompatEditText;->getText()Landroid/text/Editable;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    if-eqz v0, :cond_9

    .line 154
    .line 155
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    goto :goto_5

    .line 164
    :cond_9
    const-string v0, ""

    .line 165
    .line 166
    :goto_5
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/a2;->setLabel(Ljava/lang/CharSequence;)V

    .line 167
    .line 168
    .line 169
    :cond_a
    invoke-virtual {p0}, Landroidx/appcompat/app/h;->dismiss()V

    .line 170
    .line 171
    .line 172
    return-void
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

.method public final g(Ljava/lang/CharSequence;)V
    .locals 4

    .line 1
    iget-object v0, p0, LI3/j;->n:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/anagh/openliquid/internal/Launcher;

    .line 8
    .line 9
    if-eqz v0, :cond_4

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_4

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    goto :goto_2

    .line 24
    :cond_0
    invoke-static {v0}, Lcom/bumptech/glide/d;->F(Landroid/content/Context;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    iget-object v2, p0, LI3/j;->o:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 29
    .line 30
    invoke-static {v2, v1}, Lcom/bumptech/glide/d;->a0(Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;Z)V

    .line 31
    .line 32
    .line 33
    iget-object v2, p0, LI3/j;->p:Landroid/widget/TextView;

    .line 34
    .line 35
    invoke-static {v2, v1}, Lcom/bumptech/glide/d;->f0(Landroid/widget/TextView;Z)V

    .line 36
    .line 37
    .line 38
    iget-object v2, p0, LI3/j;->q:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 39
    .line 40
    iget-object v3, p0, LI3/j;->r:Landroidx/appcompat/widget/AppCompatEditText;

    .line 41
    .line 42
    invoke-static {v2, v3, v1}, Lcom/bumptech/glide/d;->b0(Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;Landroidx/appcompat/widget/AppCompatEditText;Z)V

    .line 43
    .line 44
    .line 45
    iget-object v2, p0, LI3/j;->s:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 46
    .line 47
    invoke-static {v2, v1}, Lcom/bumptech/glide/d;->X(Lcom/anagh/openliquid/internal/editscreen/SmoothButton;Z)V

    .line 48
    .line 49
    .line 50
    iget-object v2, p0, LI3/j;->t:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 51
    .line 52
    invoke-static {v2, v1}, Lcom/bumptech/glide/d;->d0(Lcom/anagh/openliquid/internal/editscreen/SmoothButton;Z)V

    .line 53
    .line 54
    .line 55
    if-eqz p1, :cond_1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    const-string p1, ""

    .line 59
    .line 60
    :goto_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-nez v1, :cond_2

    .line 65
    .line 66
    invoke-virtual {v3, p1}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_2
    const v1, 0x7f12004f

    .line 71
    .line 72
    .line 73
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setHint(I)V

    .line 74
    .line 75
    .line 76
    :goto_1
    invoke-virtual {v3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 77
    .line 78
    .line 79
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    invoke-virtual {v3, p1}, Landroid/widget/EditText;->setSelection(I)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v3}, Landroid/view/View;->requestFocus()Z

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0}, Landroid/app/Dialog;->isShowing()Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-nez p1, :cond_3

    .line 94
    .line 95
    invoke-virtual {p0}, Landroid/app/Dialog;->show()V

    .line 96
    .line 97
    .line 98
    :cond_3
    const/4 p1, 0x1

    .line 99
    invoke-static {p0, v0, p1}, Lcom/bumptech/glide/d;->b(Landroid/app/Dialog;Landroid/content/Context;Z)V

    .line 100
    .line 101
    .line 102
    :cond_4
    :goto_2
    return-void
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/app/h;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/bumptech/glide/d;->M(Landroid/app/Dialog;)V

    .line 5
    .line 6
    .line 7
    return-void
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
