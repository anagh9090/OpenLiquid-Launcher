.class public Lcom/anagh/openliquid/activity/IconChangeActivity;
.super Lcom/anagh/openliquid/activity/BaseActivity;
.source "SourceFile"


# static fields
.field public static final synthetic W:I


# instance fields
.field public K:Landroid/content/Context;

.field public L:Landroid/widget/LinearLayout;

.field public M:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

.field public N:LE3/e;

.field public O:F

.field public P:I

.field public Q:Landroidx/appcompat/widget/AppCompatImageView;

.field public R:I

.field public S:Ljava/lang/String;

.field public final T:Ljava/util/ArrayList;

.field public final U:Lh4/a;

.field public final V:Ljava/util/List;


# direct methods
.method public constructor <init>()V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0}, Lcom/anagh/openliquid/activity/BaseActivity;-><init>()V

    .line 5
    .line 6
    .line 7
    const/4 v2, -0x1

    .line 8
    iput v2, v0, Lcom/anagh/openliquid/activity/IconChangeActivity;->R:I

    .line 9
    .line 10
    new-instance v2, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v2, v0, Lcom/anagh/openliquid/activity/IconChangeActivity;->T:Ljava/util/ArrayList;

    .line 16
    .line 17
    new-instance v2, Lh4/a;

    .line 18
    .line 19
    invoke-direct {v2, v1}, Lh4/a;-><init>(I)V

    .line 20
    .line 21
    .line 22
    iput-object v2, v0, Lcom/anagh/openliquid/activity/IconChangeActivity;->U:Lh4/a;

    .line 23
    .line 24
    const v2, 0x7f08019b

    .line 25
    .line 26
    .line 27
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    const v3, 0x7f0801a1

    .line 32
    .line 33
    .line 34
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    const v4, 0x7f08019d

    .line 39
    .line 40
    .line 41
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    const v5, 0x7f08019c

    .line 46
    .line 47
    .line 48
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    const v6, 0x7f0801a5

    .line 53
    .line 54
    .line 55
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    const v7, 0x7f0801a6

    .line 60
    .line 61
    .line 62
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v7

    .line 66
    const v8, 0x7f08019e

    .line 67
    .line 68
    .line 69
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 70
    .line 71
    .line 72
    move-result-object v8

    .line 73
    const v9, 0x7f0801a2

    .line 74
    .line 75
    .line 76
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    .line 78
    .line 79
    move-result-object v9

    .line 80
    const v10, 0x7f0801a7

    .line 81
    .line 82
    .line 83
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 84
    .line 85
    .line 86
    move-result-object v10

    .line 87
    const v11, 0x7f0801a8

    .line 88
    .line 89
    .line 90
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object v11

    .line 94
    const v12, 0x7f08019a

    .line 95
    .line 96
    .line 97
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v12

    .line 101
    const v13, 0x7f0801a4

    .line 102
    .line 103
    .line 104
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object v13

    .line 108
    const v14, 0x7f0801a9

    .line 109
    .line 110
    .line 111
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object v14

    .line 115
    const v15, 0x7f08019f

    .line 116
    .line 117
    .line 118
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    .line 120
    .line 121
    move-result-object v15

    .line 122
    const v16, 0x7f0801a0

    .line 123
    .line 124
    .line 125
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 126
    .line 127
    .line 128
    move-result-object v16

    .line 129
    const v17, 0x7f0801a3

    .line 130
    .line 131
    .line 132
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 133
    .line 134
    .line 135
    move-result-object v17

    .line 136
    const v18, 0x7f0801aa

    .line 137
    .line 138
    .line 139
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 140
    .line 141
    .line 142
    move-result-object v18

    .line 143
    const v19, 0x7f08011c

    .line 144
    .line 145
    .line 146
    invoke-static/range {v19 .. v19}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object v19

    .line 150
    const v20, 0x7f08007a

    .line 151
    .line 152
    .line 153
    invoke-static/range {v20 .. v20}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 154
    .line 155
    .line 156
    move-result-object v20

    .line 157
    const v21, 0x7f080074

    .line 158
    .line 159
    .line 160
    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 161
    .line 162
    .line 163
    move-result-object v21

    .line 164
    const v22, 0x7f0801e9

    .line 165
    .line 166
    .line 167
    invoke-static/range {v22 .. v22}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 168
    .line 169
    .line 170
    move-result-object v22

    .line 171
    const v23, 0x7f08005f

    .line 172
    .line 173
    .line 174
    invoke-static/range {v23 .. v23}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 175
    .line 176
    .line 177
    move-result-object v23

    .line 178
    const/16 v24, 0x0

    .line 179
    .line 180
    const/16 v1, 0x16

    .line 181
    .line 182
    new-array v1, v1, [Ljava/lang/Integer;

    .line 183
    .line 184
    aput-object v2, v1, v24

    .line 185
    .line 186
    const/4 v2, 0x1

    .line 187
    aput-object v3, v1, v2

    .line 188
    .line 189
    const/4 v2, 0x2

    .line 190
    aput-object v4, v1, v2

    .line 191
    .line 192
    const/4 v2, 0x3

    .line 193
    aput-object v5, v1, v2

    .line 194
    .line 195
    const/4 v2, 0x4

    .line 196
    aput-object v6, v1, v2

    .line 197
    .line 198
    const/4 v2, 0x5

    .line 199
    aput-object v7, v1, v2

    .line 200
    .line 201
    const/4 v2, 0x6

    .line 202
    aput-object v8, v1, v2

    .line 203
    .line 204
    const/4 v2, 0x7

    .line 205
    aput-object v9, v1, v2

    .line 206
    .line 207
    const/16 v2, 0x8

    .line 208
    .line 209
    aput-object v10, v1, v2

    .line 210
    .line 211
    const/16 v2, 0x9

    .line 212
    .line 213
    aput-object v11, v1, v2

    .line 214
    .line 215
    const/16 v2, 0xa

    .line 216
    .line 217
    aput-object v12, v1, v2

    .line 218
    .line 219
    const/16 v2, 0xb

    .line 220
    .line 221
    aput-object v13, v1, v2

    .line 222
    .line 223
    const/16 v2, 0xc

    .line 224
    .line 225
    aput-object v14, v1, v2

    .line 226
    .line 227
    const/16 v2, 0xd

    .line 228
    .line 229
    aput-object v15, v1, v2

    .line 230
    .line 231
    const/16 v2, 0xe

    .line 232
    .line 233
    aput-object v16, v1, v2

    .line 234
    .line 235
    const/16 v2, 0xf

    .line 236
    .line 237
    aput-object v17, v1, v2

    .line 238
    .line 239
    const/16 v2, 0x10

    .line 240
    .line 241
    aput-object v18, v1, v2

    .line 242
    .line 243
    const/16 v2, 0x11

    .line 244
    .line 245
    aput-object v19, v1, v2

    .line 246
    .line 247
    const/16 v2, 0x12

    .line 248
    .line 249
    aput-object v20, v1, v2

    .line 250
    .line 251
    const/16 v2, 0x13

    .line 252
    .line 253
    aput-object v21, v1, v2

    .line 254
    .line 255
    const/16 v2, 0x14

    .line 256
    .line 257
    aput-object v22, v1, v2

    .line 258
    .line 259
    const/16 v2, 0x15

    .line 260
    .line 261
    aput-object v23, v1, v2

    .line 262
    .line 263
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    iput-object v1, v0, Lcom/anagh/openliquid/activity/IconChangeActivity;->V:Ljava/util/List;

    .line 268
    .line 269
    return-void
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


# virtual methods
.method public final L(Landroidx/appcompat/widget/AppCompatImageView;Ljava/lang/String;I)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/app/Activity;->isDestroyed()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto/16 :goto_0

    .line 14
    .line 15
    :cond_0
    iput-object p1, p0, Lcom/anagh/openliquid/activity/IconChangeActivity;->Q:Landroidx/appcompat/widget/AppCompatImageView;

    .line 16
    .line 17
    iput p3, p0, Lcom/anagh/openliquid/activity/IconChangeActivity;->R:I

    .line 18
    .line 19
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const v0, 0x7f0d0060

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {p1, v0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const v0, 0x7f0a0180

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 39
    .line 40
    const v1, 0x7f0a0187

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Landroid/widget/TextView;

    .line 48
    .line 49
    const v2, 0x7f0a0201

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    check-cast v2, Landroid/widget/GridView;

    .line 57
    .line 58
    const v3, 0x7f0a00c0

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    check-cast v3, Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 66
    .line 67
    const v4, 0x7f0a00c7

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    check-cast v4, Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 75
    .line 76
    invoke-static {p0}, Lcom/bumptech/glide/d;->F(Landroid/content/Context;)Z

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    invoke-static {v0, v5}, Lcom/bumptech/glide/d;->a0(Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;Z)V

    .line 81
    .line 82
    .line 83
    invoke-static {v1, v5}, Lcom/bumptech/glide/d;->f0(Landroid/widget/TextView;Z)V

    .line 84
    .line 85
    .line 86
    invoke-static {v3, v5}, Lcom/bumptech/glide/d;->X(Lcom/anagh/openliquid/internal/editscreen/SmoothButton;Z)V

    .line 87
    .line 88
    .line 89
    invoke-static {v4, v5}, Lcom/bumptech/glide/d;->d0(Lcom/anagh/openliquid/internal/editscreen/SmoothButton;Z)V

    .line 90
    .line 91
    .line 92
    new-instance v0, LE3/g;

    .line 93
    .line 94
    invoke-direct {v0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 95
    .line 96
    .line 97
    iget-object v1, p0, Lcom/anagh/openliquid/activity/IconChangeActivity;->V:Ljava/util/List;

    .line 98
    .line 99
    iput-object v1, v0, LE3/g;->k:Ljava/util/List;

    .line 100
    .line 101
    invoke-virtual {v2, v0}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 102
    .line 103
    .line 104
    new-instance v0, LE1/h;

    .line 105
    .line 106
    invoke-direct {v0, p0}, LE1/h;-><init>(Landroid/content/Context;)V

    .line 107
    .line 108
    .line 109
    iget-object v1, v0, LE1/h;->l:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast v1, Landroidx/appcompat/app/d;

    .line 112
    .line 113
    iput-object p1, v1, Landroidx/appcompat/app/d;->k:Landroid/view/View;

    .line 114
    .line 115
    const/4 p1, 0x1

    .line 116
    iput-boolean p1, v1, Landroidx/appcompat/app/d;->f:Z

    .line 117
    .line 118
    invoke-virtual {v0}, LE1/h;->f()Landroidx/appcompat/app/h;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-static {p1}, Lcom/bumptech/glide/d;->M(Landroid/app/Dialog;)V

    .line 123
    .line 124
    .line 125
    new-instance v0, Lcom/anagh/openliquid/activity/d;

    .line 126
    .line 127
    const/4 v1, 0x1

    .line 128
    invoke-direct {v0, p1, v1}, Lcom/anagh/openliquid/activity/d;-><init>(Landroidx/appcompat/app/h;I)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 132
    .line 133
    .line 134
    new-instance v0, LI3/q;

    .line 135
    .line 136
    invoke-direct {v0, p0, p1, p2}, LI3/q;-><init>(Lcom/anagh/openliquid/activity/IconChangeActivity;Landroidx/appcompat/app/h;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v4, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 140
    .line 141
    .line 142
    new-instance v0, Lcom/anagh/openliquid/activity/n;

    .line 143
    .line 144
    invoke-direct {v0, p0, p2, p3, p1}, Lcom/anagh/openliquid/activity/n;-><init>(Lcom/anagh/openliquid/activity/IconChangeActivity;Ljava/lang/String;ILandroidx/appcompat/app/h;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v2, v0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 151
    .line 152
    .line 153
    const/4 p2, 0x0

    .line 154
    invoke-static {p1, p0, p2}, Lcom/bumptech/glide/d;->b(Landroid/app/Dialog;Landroid/content/Context;Z)V

    .line 155
    .line 156
    .line 157
    :cond_1
    :goto_0
    return-void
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
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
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
.end method

.method public final M(Ljava/lang/String;)V
    .locals 5

    .line 1
    sget-object v0, Lcom/anagh/openliquid/internal/f3;->a:Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->b()Lcom/anagh/openliquid/internal/T1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v0, v0, Lcom/anagh/openliquid/internal/T1;->e:Lcom/anagh/openliquid/internal/g1;

    .line 8
    .line 9
    iget v0, v0, Lcom/anagh/openliquid/internal/g1;->h:I

    .line 10
    .line 11
    if-gtz v0, :cond_0

    .line 12
    .line 13
    iget v0, p0, Lcom/anagh/openliquid/activity/IconChangeActivity;->O:F

    .line 14
    .line 15
    float-to-double v0, v0

    .line 16
    const-wide v2, 0x3fcd70a3d70a3d71L    # 0.23

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    div-double/2addr v0, v2

    .line 22
    double-to-int v0, v0

    .line 23
    :cond_0
    new-instance v1, LG3/j;

    .line 24
    .line 25
    invoke-direct {v1}, LG3/j;-><init>()V

    .line 26
    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    iput v2, v1, LG3/j;->x:I

    .line 30
    .line 31
    iput v2, v1, LG3/j;->y:I

    .line 32
    .line 33
    iput-boolean v2, v1, LG3/j;->w:Z

    .line 34
    .line 35
    sget-object v2, LG3/l;->l:LG3/l;

    .line 36
    .line 37
    iput-object v2, v1, LG3/j;->o:LG3/l;

    .line 38
    .line 39
    const v2, 0x7f120183

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    iput-object v2, v1, LG3/j;->O:Ljava/lang/CharSequence;

    .line 47
    .line 48
    iget v2, p0, Lcom/anagh/openliquid/activity/IconChangeActivity;->O:F

    .line 49
    .line 50
    int-to-float v0, v0

    .line 51
    div-float/2addr v2, v0

    .line 52
    iput v2, v1, LG3/j;->l:F

    .line 53
    .line 54
    sget-object v0, LG3/k;->l:LG3/k;

    .line 55
    .line 56
    iput-object v0, v1, LG3/j;->k:LG3/k;

    .line 57
    .line 58
    const-string v0, "Done"

    .line 59
    .line 60
    iput-object v0, v1, LG3/j;->e0:Ljava/lang/CharSequence;

    .line 61
    .line 62
    sget-object v0, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    .line 63
    .line 64
    iput-object v0, v1, LG3/j;->R:Landroid/graphics/Bitmap$CompressFormat;

    .line 65
    .line 66
    const/16 v0, 0x64

    .line 67
    .line 68
    iput v0, v1, LG3/j;->S:I

    .line 69
    .line 70
    const/16 v0, 0xc8

    .line 71
    .line 72
    iput v0, v1, LG3/j;->T:I

    .line 73
    .line 74
    iput v0, v1, LG3/j;->U:I

    .line 75
    .line 76
    const/4 v0, 0x3

    .line 77
    iput v0, v1, LG3/j;->g0:I

    .line 78
    .line 79
    const/4 v0, 0x0

    .line 80
    :try_start_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 83
    .line 84
    .line 85
    const-string v3, "/"

    .line 86
    .line 87
    const-string v4, "_"

    .line 88
    .line 89
    invoke-virtual {p1, v3, v4}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    const-string p1, ".jpg"

    .line 97
    .line 98
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    new-instance v2, Landroid/content/ContextWrapper;

    .line 106
    .line 107
    invoke-direct {v2, p0}, Landroid/content/ContextWrapper;-><init>(Landroid/content/Context;)V

    .line 108
    .line 109
    .line 110
    const-string v3, "image"

    .line 111
    .line 112
    const/4 v4, 0x0

    .line 113
    invoke-virtual {v2, v3, v4}, Landroid/content/ContextWrapper;->getDir(Ljava/lang/String;I)Ljava/io/File;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    new-instance v3, Ljava/io/File;

    .line 118
    .line 119
    invoke-direct {v3, v2, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-static {v3}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 123
    .line 124
    .line 125
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 126
    goto :goto_0

    .line 127
    :catchall_0
    move-object p1, v0

    .line 128
    :goto_0
    iput-object p1, v1, LG3/j;->Q:Landroid/net/Uri;

    .line 129
    .line 130
    invoke-virtual {v1}, LG3/j;->b()V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v1}, LG3/j;->b()V

    .line 134
    .line 135
    .line 136
    new-instance p1, Landroid/content/Intent;

    .line 137
    .line 138
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 139
    .line 140
    .line 141
    const-class v2, Lcom/anagh/openliquid/cropper/CropImageActivity;

    .line 142
    .line 143
    invoke-virtual {p1, p0, v2}, Landroid/content/Intent;->setClass(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;

    .line 144
    .line 145
    .line 146
    new-instance v2, Landroid/os/Bundle;

    .line 147
    .line 148
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 149
    .line 150
    .line 151
    const-string v3, "CROP_IMAGE_EXTRA_SOURCE"

    .line 152
    .line 153
    invoke-virtual {v2, v3, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 154
    .line 155
    .line 156
    const-string v0, "CROP_IMAGE_EXTRA_OPTIONS"

    .line 157
    .line 158
    invoke-virtual {v2, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 159
    .line 160
    .line 161
    const-string v0, "CROP_IMAGE_EXTRA_BUNDLE"

    .line 162
    .line 163
    invoke-virtual {p1, v0, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 164
    .line 165
    .line 166
    const/16 v0, 0xcb

    .line 167
    .line 168
    invoke-virtual {p0, p1, v0}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 169
    .line 170
    .line 171
    return-void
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

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 5

    .line 1
    const/16 v0, 0xcb

    .line 2
    .line 3
    if-ne p1, v0, :cond_2

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    const-string v0, "CROP_IMAGE_EXTRA_RESULT"

    .line 8
    .line 9
    invoke-virtual {p3, v0}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, LG3/h;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    const/4 v1, -0x1

    .line 18
    const/4 v2, 0x1

    .line 19
    if-ne p2, v1, :cond_1

    .line 20
    .line 21
    iget-object v1, v0, LG3/h;->l:Landroid/net/Uri;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    new-instance v1, Landroid/content/Intent;

    .line 29
    .line 30
    const-string v3, "com.anagh.openliquid.ACTION_RELOAD_ICON"

    .line 31
    .line 32
    invoke-direct {v1, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-string v3, "EXTRA_COMPONENT_NAME"

    .line 36
    .line 37
    iget-object v4, p0, Lcom/anagh/openliquid/activity/IconChangeActivity;->S:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v1, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 40
    .line 41
    .line 42
    iget-object v0, v0, LG3/h;->l:Landroid/net/Uri;

    .line 43
    .line 44
    invoke-virtual {v0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    const-string v4, "EXTRA_ICON_PATH"

    .line 49
    .line 50
    invoke-virtual {v1, v4, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {v1, v3}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v1}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 61
    .line 62
    .line 63
    iget-object v1, p0, Lcom/anagh/openliquid/activity/IconChangeActivity;->K:Landroid/content/Context;

    .line 64
    .line 65
    invoke-static {v1}, Lcom/bumptech/glide/c;->g(Landroid/content/Context;)Lcom/bumptech/glide/o;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v1}, Lcom/bumptech/glide/o;->l()Lcom/bumptech/glide/l;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v1, v2}, Lo1/a;->F(Z)Lo1/a;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    check-cast v1, Lcom/bumptech/glide/l;

    .line 78
    .line 79
    sget-object v2, LZ0/k;->c:LZ0/k;

    .line 80
    .line 81
    invoke-virtual {v1, v2}, Lo1/a;->i(LZ0/k;)Lo1/a;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    check-cast v1, Lcom/bumptech/glide/l;

    .line 86
    .line 87
    invoke-virtual {v1, v0}, Lcom/bumptech/glide/l;->W(Landroid/net/Uri;)Lcom/bumptech/glide/l;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    new-instance v1, Lcom/anagh/openliquid/activity/s;

    .line 92
    .line 93
    invoke-direct {v1, p0}, Lcom/anagh/openliquid/activity/s;-><init>(Lcom/anagh/openliquid/activity/IconChangeActivity;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0, v1, v0}, Lcom/bumptech/glide/l;->T(Lp1/f;Lo1/a;)V

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_1
    const/16 v1, 0xcc

    .line 101
    .line 102
    if-ne p2, v1, :cond_2

    .line 103
    .line 104
    new-instance v1, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    const-string v3, "Cropping failed: "

    .line 107
    .line 108
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    iget-object v0, v0, LG3/h;->m:Ljava/lang/Exception;

    .line 112
    .line 113
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-static {p0, v0, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 125
    .line 126
    .line 127
    :cond_2
    :goto_1
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/FragmentActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 128
    .line 129
    .line 130
    return-void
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
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Lcom/anagh/openliquid/activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d001f

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    const p1, 0x7f120068

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/activity/BaseActivity;->K(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/anagh/openliquid/activity/IconChangeActivity;->K:Landroid/content/Context;

    .line 21
    .line 22
    const p1, 0x7f0a00b2

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 30
    .line 31
    const v0, 0x7f0a0272

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setNestedScrollingEnabled(Z)V

    .line 42
    .line 43
    .line 44
    iget-object v2, p0, Lcom/anagh/openliquid/activity/IconChangeActivity;->K:Landroid/content/Context;

    .line 45
    .line 46
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    const v3, 0x7f070134

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    int-to-float v2, v2

    .line 58
    iput v2, p0, Lcom/anagh/openliquid/activity/IconChangeActivity;->O:F

    .line 59
    .line 60
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    const v3, 0x7f070137

    .line 65
    .line 66
    .line 67
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    iput v2, p0, Lcom/anagh/openliquid/activity/IconChangeActivity;->P:I

    .line 72
    .line 73
    const v2, 0x7f0a033b

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    check-cast v2, Landroid/widget/LinearLayout;

    .line 81
    .line 82
    iput-object v2, p0, Lcom/anagh/openliquid/activity/IconChangeActivity;->L:Landroid/widget/LinearLayout;

    .line 83
    .line 84
    const v2, 0x7f0a00c9

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    check-cast v2, Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 92
    .line 93
    iput-object v2, p0, Lcom/anagh/openliquid/activity/IconChangeActivity;->M:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 94
    .line 95
    new-instance v3, Lcom/anagh/openliquid/activity/e;

    .line 96
    .line 97
    const/4 v4, 0x1

    .line 98
    invoke-direct {v3, p0, v4}, Lcom/anagh/openliquid/activity/e;-><init>(Lcom/anagh/openliquid/activity/BaseActivity;I)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 102
    .line 103
    .line 104
    const v2, 0x7f0a00b0

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    new-array v5, v4, [Landroid/view/View;

    .line 112
    .line 113
    aput-object v0, v5, v1

    .line 114
    .line 115
    invoke-virtual {p0, p1, v3, v5}, Lcom/anagh/openliquid/activity/BaseActivity;->J(Lcom/anagh/openliquid/internal/util/RealTimeBlurView;Landroid/view/View;[Landroid/view/View;)V

    .line 116
    .line 117
    .line 118
    new-instance p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 119
    .line 120
    invoke-direct {p1, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;->e1(I)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v0, v4}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 127
    .line 128
    .line 129
    const/16 v3, 0x14

    .line 130
    .line 131
    invoke-virtual {v0, v3}, Landroidx/recyclerview/widget/RecyclerView;->setItemViewCacheSize(I)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Lr0/L;)V

    .line 135
    .line 136
    .line 137
    new-instance p1, LE3/e;

    .line 138
    .line 139
    invoke-direct {p1}, Lr0/D;-><init>()V

    .line 140
    .line 141
    .line 142
    iput-object p1, p0, Lcom/anagh/openliquid/activity/IconChangeActivity;->N:LE3/e;

    .line 143
    .line 144
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Lr0/D;)V

    .line 145
    .line 146
    .line 147
    iget-object p1, p0, Lcom/anagh/openliquid/activity/IconChangeActivity;->N:LE3/e;

    .line 148
    .line 149
    iput-object p0, p1, LE3/e;->o:Lcom/anagh/openliquid/activity/IconChangeActivity;

    .line 150
    .line 151
    invoke-static {p0}, Lcom/bumptech/glide/d;->F(Landroid/content/Context;)Z

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    const v0, 0x7f0a0367

    .line 156
    .line 157
    .line 158
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    xor-int/lit8 v3, p1, 0x1

    .line 163
    .line 164
    invoke-virtual {p0, v0, v3}, Lcom/anagh/openliquid/activity/BaseActivity;->H(Landroid/view/View;Z)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/activity/BaseActivity;->I(Z)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    if-eqz v0, :cond_1

    .line 175
    .line 176
    if-eqz p1, :cond_0

    .line 177
    .line 178
    const v2, 0x7f06001e

    .line 179
    .line 180
    .line 181
    goto :goto_0

    .line 182
    :cond_0
    const v2, 0x7f06001d

    .line 183
    .line 184
    .line 185
    :goto_0
    invoke-static {p0, v2}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 186
    .line 187
    .line 188
    move-result v2

    .line 189
    invoke-virtual {v0, v2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 190
    .line 191
    .line 192
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/IconChangeActivity;->M:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 193
    .line 194
    invoke-static {v0, p1}, Lcom/bumptech/glide/d;->d0(Lcom/anagh/openliquid/internal/editscreen/SmoothButton;Z)V

    .line 195
    .line 196
    .line 197
    iget-object v0, p0, Lcom/anagh/openliquid/activity/IconChangeActivity;->N:LE3/e;

    .line 198
    .line 199
    if-eqz v0, :cond_2

    .line 200
    .line 201
    iget-boolean v2, v0, LE3/e;->p:Z

    .line 202
    .line 203
    if-eq v2, p1, :cond_2

    .line 204
    .line 205
    iput-boolean p1, v0, LE3/e;->p:Z

    .line 206
    .line 207
    iput-boolean v1, v0, LE3/e;->q:Z

    .line 208
    .line 209
    invoke-virtual {v0}, Lr0/D;->f()V

    .line 210
    .line 211
    .line 212
    :cond_2
    iget-object p1, p0, Lcom/anagh/openliquid/activity/IconChangeActivity;->L:Landroid/widget/LinearLayout;

    .line 213
    .line 214
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 215
    .line 216
    .line 217
    new-instance p1, Lcom/anagh/openliquid/activity/r;

    .line 218
    .line 219
    invoke-direct {p1, p0, v1}, Lcom/anagh/openliquid/activity/r;-><init>(Lcom/anagh/openliquid/activity/IconChangeActivity;I)V

    .line 220
    .line 221
    .line 222
    new-instance v0, Lo4/a;

    .line 223
    .line 224
    invoke-direct {v0, p1}, Lo4/a;-><init>(Ljava/util/concurrent/Callable;)V

    .line 225
    .line 226
    .line 227
    sget-object p1, Lt4/f;->b:Lf4/e;

    .line 228
    .line 229
    invoke-virtual {v0, p1}, Le5/b;->T(Lf4/e;)Lo4/c;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    invoke-static {}, Lg4/b;->a()Lg4/e;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    new-instance v2, Lf5/h;

    .line 238
    .line 239
    const/16 v3, 0x1d

    .line 240
    .line 241
    invoke-direct {v2, v3, p0}, Lf5/h;-><init>(ILjava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    :try_start_0
    new-instance v3, Lo4/b;

    .line 245
    .line 246
    invoke-direct {v3, v2, v0, v1}, Lo4/b;-><init>(Ljava/lang/Object;Lg4/e;I)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {p1, v3}, Le5/b;->R(Lf4/b;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 250
    .line 251
    .line 252
    return-void

    .line 253
    :catchall_0
    move-exception p1

    .line 254
    const-string v0, "subscribeActual failed"

    .line 255
    .line 256
    invoke-static {p1, v0, p1}, Lcom/google/android/gms/internal/ads/Up;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/NullPointerException;

    .line 257
    .line 258
    .line 259
    move-result-object p1

    .line 260
    throw p1

    .line 261
    :catch_0
    move-exception p1

    .line 262
    throw p1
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

.method public final onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/IconChangeActivity;->U:Lh4/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lh4/a;->d()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->onDestroy()V

    .line 7
    .line 8
    .line 9
    return-void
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

.method public final onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/FragmentActivity;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    .line 2
    .line 3
    .line 4
    const/16 p2, 0x44

    .line 5
    .line 6
    if-ne p1, p2, :cond_0

    .line 7
    .line 8
    iget-object p1, p0, Lcom/anagh/openliquid/activity/IconChangeActivity;->S:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/activity/IconChangeActivity;->M(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    :cond_0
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
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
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
.end method
