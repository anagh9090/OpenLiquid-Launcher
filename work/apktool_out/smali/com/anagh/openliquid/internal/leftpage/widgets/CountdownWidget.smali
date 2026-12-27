.class public abstract Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;
.super LD3/d;
.source "SourceFile"

# interfaces
.implements Lw3/X;


# static fields
.field public static final synthetic r1:I


# instance fields
.field public final b1:I

.field public final c1:I

.field public d1:Z

.field public e1:Z

.field public f1:Z

.field public final g1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

.field public final h1:Landroidx/appcompat/widget/AppCompatImageView;

.field public final i1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public final j1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public final k1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public final l1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public final m1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public n1:Lcom/anagh/openliquid/internal/leftpage/widgets/C;

.field public o1:Landroid/view/View$OnClickListener;

.field public final p1:Landroid/content/BroadcastReceiver;

.field public final q1:LC3/b;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LD3/d;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 2
    .line 3
    .line 4
    const/4 p2, 0x0

    .line 5
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->f1:Z

    .line 6
    .line 7
    new-instance p2, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget$1;

    .line 8
    .line 9
    invoke-direct {p2, p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget$1;-><init>(Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;)V

    .line 10
    .line 11
    .line 12
    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->p1:Landroid/content/BroadcastReceiver;

    .line 13
    .line 14
    new-instance p2, LC3/b;

    .line 15
    .line 16
    const/16 p3, 0x9

    .line 17
    .line 18
    invoke-direct {p2, p3, p0}, LC3/b;-><init>(ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->q1:LC3/b;

    .line 22
    .line 23
    iput p4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->b1:I

    .line 24
    .line 25
    invoke-virtual {p0}, LD3/d;->getDefaultWidgetPadding()I

    .line 26
    .line 27
    .line 28
    move-result p3

    .line 29
    iput p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->c1:I

    .line 30
    .line 31
    invoke-virtual {p0}, LD3/d;->o0()Z

    .line 32
    .line 33
    .line 34
    move-result p3

    .line 35
    iput-boolean p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->d1:Z

    .line 36
    .line 37
    const/4 p3, 0x2

    .line 38
    if-ne p4, p3, :cond_0

    .line 39
    .line 40
    const p3, 0x7f0d004a

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const p3, 0x7f0d0049

    .line 45
    .line 46
    .line 47
    :goto_0
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    const/4 p4, 0x1

    .line 52
    invoke-virtual {p1, p3, p0, p4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    const p1, 0x7f0a013e

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    check-cast p1, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 63
    .line 64
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->g1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 65
    .line 66
    const p1, 0x7f0a0134

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    check-cast p1, Landroidx/appcompat/widget/AppCompatImageView;

    .line 74
    .line 75
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->h1:Landroidx/appcompat/widget/AppCompatImageView;

    .line 76
    .line 77
    const p1, 0x7f0a0139

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 85
    .line 86
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->i1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 87
    .line 88
    const p1, 0x7f0a0132

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 96
    .line 97
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->j1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 98
    .line 99
    const p1, 0x7f0a0133

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 107
    .line 108
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->k1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 109
    .line 110
    const p1, 0x7f0a013d

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 118
    .line 119
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->l1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 120
    .line 121
    const p1, 0x7f0a013a

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 129
    .line 130
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->m1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 131
    .line 132
    invoke-super {p0, p2}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 133
    .line 134
    .line 135
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->g1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 136
    .line 137
    if-eqz p1, :cond_1

    .line 138
    .line 139
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 140
    .line 141
    .line 142
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->J0()V

    .line 143
    .line 144
    .line 145
    return-void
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
.end method


# virtual methods
.method public final C0()V
    .locals 9

    .line 1
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->n1:Lcom/anagh/openliquid/internal/leftpage/widgets/C;

    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 13
    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    invoke-static {}, Lw3/M;->u()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x3

    .line 21
    if-ne v0, v1, :cond_2

    .line 22
    .line 23
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->n1:Lcom/anagh/openliquid/internal/leftpage/widgets/C;

    .line 24
    .line 25
    iget-object v0, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/C;->g:Ljava/lang/String;

    .line 26
    .line 27
    const-string v1, "glass"

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_2

    .line 34
    .line 35
    new-instance v1, Lcom/anagh/openliquid/internal/leftpage/widgets/C;

    .line 36
    .line 37
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->n1:Lcom/anagh/openliquid/internal/leftpage/widgets/C;

    .line 38
    .line 39
    iget-object v2, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/C;->a:Ljava/lang/String;

    .line 40
    .line 41
    iget v3, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/C;->b:I

    .line 42
    .line 43
    iget v4, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/C;->c:I

    .line 44
    .line 45
    iget v5, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/C;->d:I

    .line 46
    .line 47
    iget-boolean v6, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/C;->e:Z

    .line 48
    .line 49
    iget-object v7, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/C;->f:Ljava/lang/String;

    .line 50
    .line 51
    const-string v8, "glass"

    .line 52
    .line 53
    invoke-direct/range {v1 .. v8}, Lcom/anagh/openliquid/internal/leftpage/widgets/C;-><init>(Ljava/lang/String;IIIZLjava/lang/String;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iput-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->n1:Lcom/anagh/openliquid/internal/leftpage/widgets/C;

    .line 57
    .line 58
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {p0}, LD3/d;->getWidgetId()I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->n1:Lcom/anagh/openliquid/internal/leftpage/widgets/C;

    .line 67
    .line 68
    if-gtz v1, :cond_1

    .line 69
    .line 70
    sget-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/D;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    sget-object v3, Lcom/anagh/openliquid/internal/leftpage/widgets/D;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 74
    .line 75
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    invoke-virtual {v3, v4, v2}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    sget-object v3, Lcom/anagh/openliquid/internal/f3;->o:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 87
    .line 88
    new-instance v4, Lcom/anagh/openliquid/internal/leftpage/widgets/B;

    .line 89
    .line 90
    const/4 v5, 0x0

    .line 91
    invoke-direct {v4, v2, v0, v1, v5}, Lcom/anagh/openliquid/internal/leftpage/widgets/B;-><init>(Ljava/lang/Object;Landroid/content/Context;II)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v3, v4}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 95
    .line 96
    .line 97
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->n1:Lcom/anagh/openliquid/internal/leftpage/widgets/C;

    .line 98
    .line 99
    if-eqz v0, :cond_3

    .line 100
    .line 101
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->I0(Lcom/anagh/openliquid/internal/leftpage/widgets/C;)V

    .line 102
    .line 103
    .line 104
    :cond_3
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->L()V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_4

    .line 112
    .line 113
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 114
    .line 115
    .line 116
    :cond_4
    :goto_1
    return-void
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

.method public final I0(Lcom/anagh/openliquid/internal/leftpage/widgets/C;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->g1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    goto/16 :goto_f

    .line 10
    .line 11
    :cond_0
    iget v3, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->b1:I

    .line 12
    .line 13
    iget v4, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->c1:I

    .line 14
    .line 15
    const/4 v5, 0x1

    .line 16
    invoke-virtual {v0, v3, v2, v5, v4}, LD3/d;->x0(ILandroid/view/View;ZI)F

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->K0()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    invoke-virtual {v0, v3}, LD3/d;->m0(Z)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, LD3/d;->o0()Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    iput-boolean v4, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->e1:Z

    .line 36
    .line 37
    iget-object v6, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/C;->g:Ljava/lang/String;

    .line 38
    .line 39
    const-string v7, "glass"

    .line 40
    .line 41
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    const/4 v7, 0x2

    .line 46
    const/4 v8, -0x1

    .line 47
    const/4 v9, 0x0

    .line 48
    if-eqz v6, :cond_3

    .line 49
    .line 50
    iget-object v6, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->g1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 51
    .line 52
    invoke-static {v6, v4, v3, v2}, LD3/d;->l0(Landroid/view/View;ZZF)V

    .line 53
    .line 54
    .line 55
    if-nez v4, :cond_2

    .line 56
    .line 57
    if-eqz v3, :cond_1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    const/4 v2, 0x0

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    :goto_0
    const/4 v2, 0x1

    .line 63
    :goto_1
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    const v4, 0x7f06034f

    .line 68
    .line 69
    .line 70
    invoke-static {v3, v4}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    goto :goto_3

    .line 75
    :cond_3
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    iget-object v4, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/C;->g:Ljava/lang/String;

    .line 80
    .line 81
    const-string v6, "dark"

    .line 82
    .line 83
    invoke-virtual {v6, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v6

    .line 87
    if-eqz v6, :cond_4

    .line 88
    .line 89
    const v4, 0x7f060350

    .line 90
    .line 91
    .line 92
    invoke-static {v3, v4}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    goto :goto_2

    .line 97
    :cond_4
    invoke-static {v3, v4}, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->g(Landroid/content/Context;Ljava/lang/String;)I

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    const/4 v4, 0x3

    .line 102
    new-array v4, v4, [F

    .line 103
    .line 104
    invoke-static {v3, v4}, Landroid/graphics/Color;->colorToHSV(I[F)V

    .line 105
    .line 106
    .line 107
    aget v3, v4, v7

    .line 108
    .line 109
    const v6, 0x3f59999a    # 0.85f

    .line 110
    .line 111
    .line 112
    invoke-static {v3, v6}, Ljava/lang/Math;->min(FF)F

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    aput v3, v4, v7

    .line 117
    .line 118
    invoke-static {v4}, Landroid/graphics/Color;->HSVToColor([F)I

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    :goto_2
    iget-object v4, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->g1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 123
    .line 124
    invoke-virtual {v4, v3}, Landroid/view/View;->setBackgroundColor(I)V

    .line 125
    .line 126
    .line 127
    iget-object v3, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->g1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 128
    .line 129
    invoke-virtual {v3}, Landroid/view/View;->getElevation()F

    .line 130
    .line 131
    .line 132
    move-result v3

    .line 133
    cmpl-float v3, v3, v2

    .line 134
    .line 135
    if-eqz v3, :cond_5

    .line 136
    .line 137
    iget-object v3, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->g1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 138
    .line 139
    invoke-virtual {v3, v2}, Landroid/view/View;->setElevation(F)V

    .line 140
    .line 141
    .line 142
    :cond_5
    iget-object v2, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->g1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 143
    .line 144
    invoke-virtual {v2}, Landroid/view/View;->getClipToOutline()Z

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    if-nez v2, :cond_6

    .line 149
    .line 150
    iget-object v2, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->g1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 151
    .line 152
    invoke-virtual {v2, v5}, Landroid/view/View;->setClipToOutline(Z)V

    .line 153
    .line 154
    .line 155
    :cond_6
    iget-object v2, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->g1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 156
    .line 157
    sget-boolean v3, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 158
    .line 159
    invoke-virtual {v2, v3}, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->setGlassEdgeEnabled(Z)V

    .line 160
    .line 161
    .line 162
    iget-object v2, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->g1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 163
    .line 164
    iput-boolean v9, v2, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->B:Z

    .line 165
    .line 166
    const/4 v2, 0x1

    .line 167
    const/4 v3, -0x1

    .line 168
    :goto_3
    if-eqz v2, :cond_7

    .line 169
    .line 170
    goto :goto_4

    .line 171
    :cond_7
    const/high16 v8, -0x1000000

    .line 172
    .line 173
    :goto_4
    if-eqz v2, :cond_8

    .line 174
    .line 175
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    const v4, 0x7f06035d

    .line 180
    .line 181
    .line 182
    invoke-static {v2, v4}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 183
    .line 184
    .line 185
    move-result v2

    .line 186
    goto :goto_5

    .line 187
    :cond_8
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    const v4, 0x7f06035e

    .line 192
    .line 193
    .line 194
    invoke-static {v2, v4}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 195
    .line 196
    .line 197
    move-result v2

    .line 198
    :goto_5
    iget-object v4, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->h1:Landroidx/appcompat/widget/AppCompatImageView;

    .line 199
    .line 200
    if-eqz v4, :cond_9

    .line 201
    .line 202
    iget-object v6, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/C;->f:Ljava/lang/String;

    .line 203
    .line 204
    invoke-static {v6}, Lcom/anagh/openliquid/internal/leftpage/widgets/D;->f(Ljava/lang/String;)I

    .line 205
    .line 206
    .line 207
    move-result v6

    .line 208
    invoke-virtual {v4, v6}, Landroidx/appcompat/widget/AppCompatImageView;->setImageResource(I)V

    .line 209
    .line 210
    .line 211
    iget-object v4, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->h1:Landroidx/appcompat/widget/AppCompatImageView;

    .line 212
    .line 213
    invoke-static {v3}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    invoke-static {v4, v3}, Landroid/support/v4/media/session/i;->H(Landroid/widget/ImageView;Landroid/content/res/ColorStateList;)V

    .line 218
    .line 219
    .line 220
    :cond_9
    sget-object v3, Lcom/anagh/openliquid/internal/leftpage/widgets/D;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 221
    .line 222
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 223
    .line 224
    .line 225
    move-result-object v3

    .line 226
    invoke-static {v3}, Lcom/anagh/openliquid/internal/leftpage/widgets/D;->c(Ljava/util/Calendar;)V

    .line 227
    .line 228
    .line 229
    iget-boolean v4, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/C;->e:Z

    .line 230
    .line 231
    if-eqz v4, :cond_a

    .line 232
    .line 233
    invoke-virtual {v3, v5}, Ljava/util/Calendar;->get(I)I

    .line 234
    .line 235
    .line 236
    move-result v4

    .line 237
    goto :goto_6

    .line 238
    :cond_a
    iget v4, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/C;->b:I

    .line 239
    .line 240
    :goto_6
    iget v6, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/C;->c:I

    .line 241
    .line 242
    iget v10, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/C;->d:I

    .line 243
    .line 244
    invoke-static {v4, v6, v10}, Lcom/anagh/openliquid/internal/leftpage/widgets/D;->b(III)Ljava/util/Calendar;

    .line 245
    .line 246
    .line 247
    move-result-object v4

    .line 248
    iget-boolean v11, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/C;->e:Z

    .line 249
    .line 250
    if-eqz v11, :cond_b

    .line 251
    .line 252
    invoke-virtual {v4}, Ljava/util/Calendar;->getTimeInMillis()J

    .line 253
    .line 254
    .line 255
    move-result-wide v11

    .line 256
    invoke-virtual {v3}, Ljava/util/Calendar;->getTimeInMillis()J

    .line 257
    .line 258
    .line 259
    move-result-wide v13

    .line 260
    cmp-long v15, v11, v13

    .line 261
    .line 262
    if-gez v15, :cond_b

    .line 263
    .line 264
    invoke-virtual {v3, v5}, Ljava/util/Calendar;->get(I)I

    .line 265
    .line 266
    .line 267
    move-result v4

    .line 268
    add-int/2addr v4, v5

    .line 269
    invoke-static {v4, v6, v10}, Lcom/anagh/openliquid/internal/leftpage/widgets/D;->b(III)Ljava/util/Calendar;

    .line 270
    .line 271
    .line 272
    move-result-object v4

    .line 273
    :cond_b
    invoke-virtual {v4}, Ljava/util/Calendar;->getTimeInMillis()J

    .line 274
    .line 275
    .line 276
    move-result-wide v10

    .line 277
    invoke-virtual {v3}, Ljava/util/Calendar;->getTimeInMillis()J

    .line 278
    .line 279
    .line 280
    move-result-wide v3

    .line 281
    sub-long/2addr v10, v3

    .line 282
    long-to-double v3, v10

    .line 283
    const-wide v10, 0x4194997000000000L    # 8.64E7

    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    div-double/2addr v3, v10

    .line 289
    invoke-static {v3, v4}, Ljava/lang/Math;->round(D)J

    .line 290
    .line 291
    .line 292
    move-result-wide v3

    .line 293
    invoke-static {v3, v4}, Ljava/lang/Math;->abs(J)J

    .line 294
    .line 295
    .line 296
    move-result-wide v10

    .line 297
    iget v6, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->b1:I

    .line 298
    .line 299
    if-ne v6, v7, :cond_c

    .line 300
    .line 301
    const/4 v6, 0x1

    .line 302
    goto :goto_7

    .line 303
    :cond_c
    const/4 v6, 0x0

    .line 304
    :goto_7
    iget-object v7, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->j1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 305
    .line 306
    const v12, 0x7f1202b6

    .line 307
    .line 308
    .line 309
    const-wide/16 v13, 0x0

    .line 310
    .line 311
    if-eqz v7, :cond_10

    .line 312
    .line 313
    cmp-long v15, v3, v13

    .line 314
    .line 315
    if-nez v15, :cond_e

    .line 316
    .line 317
    invoke-virtual {v7, v12}, Landroid/widget/TextView;->setText(I)V

    .line 318
    .line 319
    .line 320
    iget-object v7, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->j1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 321
    .line 322
    if-eqz v6, :cond_d

    .line 323
    .line 324
    const/high16 v6, 0x41c00000    # 24.0f

    .line 325
    .line 326
    goto :goto_8

    .line 327
    :cond_d
    const/high16 v6, 0x41d00000    # 26.0f

    .line 328
    .line 329
    :goto_8
    invoke-virtual {v7, v6}, Landroid/widget/TextView;->setTextSize(F)V

    .line 330
    .line 331
    .line 332
    goto :goto_a

    .line 333
    :cond_e
    invoke-static {v10, v11}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object v15

    .line 337
    invoke-virtual {v7, v15}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 338
    .line 339
    .line 340
    iget-object v7, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->j1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 341
    .line 342
    if-eqz v6, :cond_f

    .line 343
    .line 344
    const/high16 v6, 0x42200000    # 40.0f

    .line 345
    .line 346
    goto :goto_9

    .line 347
    :cond_f
    const/high16 v6, 0x42100000    # 36.0f

    .line 348
    .line 349
    :goto_9
    invoke-virtual {v7, v6}, Landroid/widget/TextView;->setTextSize(F)V

    .line 350
    .line 351
    .line 352
    :goto_a
    iget-object v6, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->j1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 353
    .line 354
    invoke-virtual {v6, v8}, Landroid/widget/TextView;->setTextColor(I)V

    .line 355
    .line 356
    .line 357
    :cond_10
    iget-object v6, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->k1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 358
    .line 359
    if-eqz v6, :cond_13

    .line 360
    .line 361
    cmp-long v7, v3, v13

    .line 362
    .line 363
    if-nez v7, :cond_11

    .line 364
    .line 365
    const/16 v7, 0x8

    .line 366
    .line 367
    invoke-virtual {v6, v7}, Landroid/view/View;->setVisibility(I)V

    .line 368
    .line 369
    .line 370
    goto :goto_c

    .line 371
    :cond_11
    invoke-virtual {v6, v9}, Landroid/view/View;->setVisibility(I)V

    .line 372
    .line 373
    .line 374
    iget-object v6, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->k1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 375
    .line 376
    const-wide/16 v15, 0x1

    .line 377
    .line 378
    cmp-long v7, v10, v15

    .line 379
    .line 380
    if-nez v7, :cond_12

    .line 381
    .line 382
    const v7, 0x7f1202ac

    .line 383
    .line 384
    .line 385
    goto :goto_b

    .line 386
    :cond_12
    const v7, 0x7f1202ad

    .line 387
    .line 388
    .line 389
    :goto_b
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setText(I)V

    .line 390
    .line 391
    .line 392
    iget-object v6, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->k1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 393
    .line 394
    invoke-virtual {v6, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 395
    .line 396
    .line 397
    :cond_13
    :goto_c
    iget-object v6, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->i1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 398
    .line 399
    if-eqz v6, :cond_16

    .line 400
    .line 401
    cmp-long v7, v3, v13

    .line 402
    .line 403
    if-nez v7, :cond_14

    .line 404
    .line 405
    invoke-virtual {v6, v12}, Landroid/widget/TextView;->setText(I)V

    .line 406
    .line 407
    .line 408
    goto :goto_d

    .line 409
    :cond_14
    if-lez v7, :cond_15

    .line 410
    .line 411
    const v3, 0x7f1202ae

    .line 412
    .line 413
    .line 414
    invoke-virtual {v6, v3}, Landroid/widget/TextView;->setText(I)V

    .line 415
    .line 416
    .line 417
    goto :goto_d

    .line 418
    :cond_15
    const v3, 0x7f1202af

    .line 419
    .line 420
    .line 421
    invoke-virtual {v6, v3}, Landroid/widget/TextView;->setText(I)V

    .line 422
    .line 423
    .line 424
    :goto_d
    iget-object v3, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->i1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 425
    .line 426
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 427
    .line 428
    .line 429
    :cond_16
    iget-object v3, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->l1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 430
    .line 431
    if-eqz v3, :cond_17

    .line 432
    .line 433
    iget-object v4, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/C;->a:Ljava/lang/String;

    .line 434
    .line 435
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 436
    .line 437
    .line 438
    iget-object v3, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->l1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 439
    .line 440
    invoke-virtual {v3, v8}, Landroid/widget/TextView;->setTextColor(I)V

    .line 441
    .line 442
    .line 443
    :cond_17
    iget-object v3, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->m1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 444
    .line 445
    if-eqz v3, :cond_1a

    .line 446
    .line 447
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 448
    .line 449
    .line 450
    move-result-object v3

    .line 451
    invoke-static {v3}, Lcom/anagh/openliquid/internal/leftpage/widgets/D;->c(Ljava/util/Calendar;)V

    .line 452
    .line 453
    .line 454
    iget-boolean v4, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/C;->e:Z

    .line 455
    .line 456
    if-eqz v4, :cond_18

    .line 457
    .line 458
    invoke-virtual {v3, v5}, Ljava/util/Calendar;->get(I)I

    .line 459
    .line 460
    .line 461
    move-result v4

    .line 462
    goto :goto_e

    .line 463
    :cond_18
    iget v4, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/C;->b:I

    .line 464
    .line 465
    :goto_e
    iget v6, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/C;->c:I

    .line 466
    .line 467
    iget v7, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/C;->d:I

    .line 468
    .line 469
    invoke-static {v4, v6, v7}, Lcom/anagh/openliquid/internal/leftpage/widgets/D;->b(III)Ljava/util/Calendar;

    .line 470
    .line 471
    .line 472
    move-result-object v4

    .line 473
    iget-boolean v1, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/C;->e:Z

    .line 474
    .line 475
    if-eqz v1, :cond_19

    .line 476
    .line 477
    invoke-virtual {v4}, Ljava/util/Calendar;->getTimeInMillis()J

    .line 478
    .line 479
    .line 480
    move-result-wide v8

    .line 481
    invoke-virtual {v3}, Ljava/util/Calendar;->getTimeInMillis()J

    .line 482
    .line 483
    .line 484
    move-result-wide v10

    .line 485
    cmp-long v1, v8, v10

    .line 486
    .line 487
    if-gez v1, :cond_19

    .line 488
    .line 489
    invoke-virtual {v3, v5}, Ljava/util/Calendar;->get(I)I

    .line 490
    .line 491
    .line 492
    move-result v1

    .line 493
    add-int/2addr v1, v5

    .line 494
    invoke-static {v1, v6, v7}, Lcom/anagh/openliquid/internal/leftpage/widgets/D;->b(III)Ljava/util/Calendar;

    .line 495
    .line 496
    .line 497
    move-result-object v4

    .line 498
    :cond_19
    iget-object v1, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->m1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 499
    .line 500
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 501
    .line 502
    .line 503
    move-result-object v3

    .line 504
    invoke-static {v3}, Landroid/text/format/DateFormat;->getMediumDateFormat(Landroid/content/Context;)Ljava/text/DateFormat;

    .line 505
    .line 506
    .line 507
    move-result-object v3

    .line 508
    invoke-virtual {v4}, Ljava/util/Calendar;->getTime()Ljava/util/Date;

    .line 509
    .line 510
    .line 511
    move-result-object v4

    .line 512
    invoke-virtual {v3, v4}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 513
    .line 514
    .line 515
    move-result-object v3

    .line 516
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 517
    .line 518
    .line 519
    iget-object v1, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->m1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 520
    .line 521
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 522
    .line 523
    .line 524
    :cond_1a
    :goto_f
    return-void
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

.method public final J0()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0}, LD3/d;->getWidgetId()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v1, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/D;->e(Landroid/content/Context;I)Lcom/anagh/openliquid/internal/leftpage/widgets/C;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->n1:Lcom/anagh/openliquid/internal/leftpage/widgets/C;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->K0()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-virtual {p0, v0}, LD3/d;->m0(Z)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->n1:Lcom/anagh/openliquid/internal/leftpage/widgets/C;

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->I0(Lcom/anagh/openliquid/internal/leftpage/widgets/C;)V

    .line 33
    .line 34
    .line 35
    return-void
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

.method public final K0()Z
    .locals 2

    .line 1
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->n1:Lcom/anagh/openliquid/internal/leftpage/widgets/C;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const-string v1, "glass"

    .line 10
    .line 11
    iget-object v0, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/C;->g:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    return v0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    return v0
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

.method public final b(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->d1:Z

    .line 2
    .line 3
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->n1:Lcom/anagh/openliquid/internal/leftpage/widgets/C;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->I0(Lcom/anagh/openliquid/internal/leftpage/widgets/C;)V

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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public getGlassCardView()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->g1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 2
    .line 3
    return-object v0
    .line 4
    .line 5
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

.method public final j0(Z)V
    .locals 3

    .line 1
    invoke-virtual {p0}, LD3/d;->o0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->K0()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, v1}, LD3/d;->m0(Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->d1:Z

    .line 17
    .line 18
    if-ne v2, v0, :cond_0

    .line 19
    .line 20
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->e1:Z

    .line 21
    .line 22
    if-ne v2, v1, :cond_0

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    :cond_0
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->d1:Z

    .line 27
    .line 28
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->n1:Lcom/anagh/openliquid/internal/leftpage/widgets/C;

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->I0(Lcom/anagh/openliquid/internal/leftpage/widgets/C;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    if-eqz v1, :cond_2

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 38
    .line 39
    .line 40
    :cond_2
    return-void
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
.end method

.method public final onAttachedToWindow()V
    .locals 4

    .line 1
    invoke-super {p0}, LD3/d;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_2

    .line 9
    .line 10
    invoke-virtual {p0, p0}, LD3/d;->w0(Lw3/X;)V

    .line 11
    .line 12
    .line 13
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->f1:Z

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :try_start_0
    new-instance v0, Landroid/content/IntentFilter;

    .line 19
    .line 20
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v1, "android.intent.action.DATE_CHANGED"

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string v1, "android.intent.action.TIMEZONE_CHANGED"

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    sget-boolean v2, Lcom/anagh/openliquid/internal/f3;->i:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    .line 43
    iget-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->p1:Landroid/content/BroadcastReceiver;

    .line 44
    .line 45
    if-eqz v2, :cond_1

    .line 46
    .line 47
    :try_start_1
    invoke-static {v1, v3, v0}, Landroidx/appcompat/app/p;->D(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    invoke-virtual {v1, v3, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 52
    .line 53
    .line 54
    :goto_0
    const/4 v0, 0x1

    .line 55
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->f1:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 56
    .line 57
    :catchall_0
    :cond_2
    :goto_1
    invoke-virtual {p0}, LD3/d;->F0()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->J0()V

    .line 61
    .line 62
    .line 63
    return-void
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

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->f1:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->p1:Landroid/content/BroadcastReceiver;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    :catchall_0
    const/4 v0, 0x0

    .line 20
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->f1:Z

    .line 21
    .line 22
    :goto_0
    invoke-virtual {p0, p0}, LD3/d;->D0(Lw3/X;)V

    .line 23
    .line 24
    .line 25
    invoke-super {p0}, LD3/d;->onDetachedFromWindow()V

    .line 26
    .line 27
    .line 28
    return-void
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->K0()Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    iget-boolean p3, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->e1:Z

    .line 10
    .line 11
    invoke-virtual {p0, p2, p3}, LD3/d;->B0(ZZ)Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    iget-object p2, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->n1:Lcom/anagh/openliquid/internal/leftpage/widgets/C;

    .line 18
    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->I0(Lcom/anagh/openliquid/internal/leftpage/widgets/C;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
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
.end method

.method public final onMeasure(II)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->b1:I

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1, p2}, LD3/d;->s0(III)V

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
.end method

.method public setOnClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->o1:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->q1:LC3/b;

    .line 4
    .line 5
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 6
    .line 7
    .line 8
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

.method public setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->g1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    new-instance v1, Lcom/anagh/openliquid/internal/leftpage/widgets/a;

    .line 11
    .line 12
    const/4 v2, 0x4

    .line 13
    invoke-direct {v1, p0, p1, v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/a;-><init>(LD3/d;Landroid/view/View$OnLongClickListener;I)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v1, 0x0

    .line 18
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    return-void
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

.method public final v0(Z)V
    .locals 0

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->n1:Lcom/anagh/openliquid/internal/leftpage/widgets/C;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    return-void

    .line 9
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CountdownWidget;->J0()V

    .line 10
    .line 11
    .line 12
    return-void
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
