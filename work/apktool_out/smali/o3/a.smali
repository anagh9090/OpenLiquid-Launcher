.class public final synthetic Lo3/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lo3/d;


# direct methods
.method public synthetic constructor <init>(Lo3/d;I)V
    .locals 0

    .line 1
    iput p2, p0, Lo3/a;->k:I

    iput-object p1, p0, Lo3/a;->l:Lo3/d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, Lo3/a;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lo3/a;->l:Lo3/d;

    .line 7
    .line 8
    iget-object v1, v0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v1}, Landroid/view/View;->clearFocus()V

    .line 14
    .line 15
    .line 16
    iget-object v1, v0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 17
    .line 18
    const/16 v2, 0x8

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 21
    .line 22
    .line 23
    iget-object v1, v0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 24
    .line 25
    sget-object v2, LA3/e;->l:LA3/e;

    .line 26
    .line 27
    invoke-virtual {v1, v2}, LA3/f;->setPanelStateInternal(LA3/e;)V

    .line 28
    .line 29
    .line 30
    iget-object v1, v0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 31
    .line 32
    invoke-virtual {v1}, LA3/f;->q()V

    .line 33
    .line 34
    .line 35
    iget-object v0, v0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->v()V

    .line 38
    .line 39
    .line 40
    :goto_0
    return-void

    .line 41
    :pswitch_0
    iget-object v0, p0, Lo3/a;->l:Lo3/d;

    .line 42
    .line 43
    iget-object v1, v0, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 44
    .line 45
    if-nez v1, :cond_1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    iget-object v1, v0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 49
    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    invoke-virtual {v1}, Landroid/view/View;->isShown()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_2

    .line 57
    .line 58
    invoke-virtual {v0}, Lo3/d;->x()V

    .line 59
    .line 60
    .line 61
    :cond_2
    iget-object v1, v0, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 62
    .line 63
    invoke-virtual {v1}, Landroid/view/View;->clearFocus()V

    .line 64
    .line 65
    .line 66
    iget-object v1, v0, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 67
    .line 68
    const/16 v2, 0x8

    .line 69
    .line 70
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 71
    .line 72
    .line 73
    iget-object v1, v0, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 74
    .line 75
    sget-object v2, LA3/e;->l:LA3/e;

    .line 76
    .line 77
    invoke-virtual {v1, v2}, LA3/f;->setPanelStateInternal(LA3/e;)V

    .line 78
    .line 79
    .line 80
    iget-object v1, v0, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 81
    .line 82
    invoke-virtual {v1}, LA3/f;->q()V

    .line 83
    .line 84
    .line 85
    iget-object v1, v0, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 86
    .line 87
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;->v()V

    .line 88
    .line 89
    .line 90
    iget-object v0, v0, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 91
    .line 92
    invoke-virtual {v0}, LA3/f;->getDragView()Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    if-eqz v0, :cond_3

    .line 97
    .line 98
    const/high16 v1, 0x3f800000    # 1.0f

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Landroid/view/View;->setScaleX(F)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, v1}, Landroid/view/View;->setScaleY(F)V

    .line 104
    .line 105
    .line 106
    :cond_3
    :goto_1
    return-void

    .line 107
    :pswitch_1
    const/4 v0, 0x0

    .line 108
    :goto_2
    iget-object v1, p0, Lo3/a;->l:Lo3/d;

    .line 109
    .line 110
    iget-object v2, v1, Lo3/d;->y:Ljava/util/ArrayList;

    .line 111
    .line 112
    :try_start_0
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    if-ge v0, v3, :cond_4

    .line 117
    .line 118
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    check-cast v3, Lr3/a;

    .line 123
    .line 124
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    iput v2, v3, Lr3/a;->c:I

    .line 129
    .line 130
    iget-object v1, v1, Lo3/d;->z:Lq3/b;

    .line 131
    .line 132
    iget v3, v3, Lr3/a;->a:I

    .line 133
    .line 134
    invoke-virtual {v1, v3, v2}, Lq3/b;->o(II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 135
    .line 136
    .line 137
    add-int/lit8 v0, v0, 0x1

    .line 138
    .line 139
    goto :goto_2

    .line 140
    :catchall_0
    move-exception v0

    .line 141
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    :cond_4
    return-void

    .line 145
    :pswitch_2
    iget-object v0, p0, Lo3/a;->l:Lo3/d;

    .line 146
    .line 147
    iget-object v1, v0, Lo3/d;->z:Lq3/b;

    .line 148
    .line 149
    invoke-virtual {v1}, Lq3/b;->i()Ljava/util/ArrayList;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    if-eqz v2, :cond_5

    .line 158
    .line 159
    iget-object v1, v0, Lo3/d;->z:Lq3/b;

    .line 160
    .line 161
    invoke-virtual {v1}, Lq3/b;->i()Ljava/util/ArrayList;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    :cond_5
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 166
    .line 167
    .line 168
    move-result v2

    .line 169
    if-eqz v2, :cond_6

    .line 170
    .line 171
    :try_start_1
    new-instance v1, Lr3/a;

    .line 172
    .line 173
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 174
    .line 175
    .line 176
    const/16 v2, 0xb

    .line 177
    .line 178
    iput v2, v1, Lr3/a;->e:I

    .line 179
    .line 180
    const/4 v2, 0x0

    .line 181
    iput v2, v1, Lr3/a;->c:I

    .line 182
    .line 183
    iget-object v2, v0, Lo3/d;->z:Lq3/b;

    .line 184
    .line 185
    invoke-virtual {v2, v1}, Lq3/b;->j(Lr3/a;)J

    .line 186
    .line 187
    .line 188
    new-instance v1, Lr3/a;

    .line 189
    .line 190
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 191
    .line 192
    .line 193
    const/16 v2, 0x3c

    .line 194
    .line 195
    iput v2, v1, Lr3/a;->e:I

    .line 196
    .line 197
    const/4 v2, 0x1

    .line 198
    iput v2, v1, Lr3/a;->c:I

    .line 199
    .line 200
    iget-object v2, v0, Lo3/d;->z:Lq3/b;

    .line 201
    .line 202
    invoke-virtual {v2, v1}, Lq3/b;->j(Lr3/a;)J

    .line 203
    .line 204
    .line 205
    new-instance v1, Lr3/a;

    .line 206
    .line 207
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 208
    .line 209
    .line 210
    const/16 v2, 0x16

    .line 211
    .line 212
    iput v2, v1, Lr3/a;->e:I

    .line 213
    .line 214
    const/4 v2, 0x2

    .line 215
    iput v2, v1, Lr3/a;->c:I

    .line 216
    .line 217
    iget-object v2, v0, Lo3/d;->z:Lq3/b;

    .line 218
    .line 219
    invoke-virtual {v2, v1}, Lq3/b;->j(Lr3/a;)J

    .line 220
    .line 221
    .line 222
    new-instance v1, Lr3/a;

    .line 223
    .line 224
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 225
    .line 226
    .line 227
    const/16 v2, 0x47

    .line 228
    .line 229
    iput v2, v1, Lr3/a;->e:I

    .line 230
    .line 231
    const/4 v2, 0x3

    .line 232
    iput v2, v1, Lr3/a;->c:I

    .line 233
    .line 234
    iget-object v2, v0, Lo3/d;->z:Lq3/b;

    .line 235
    .line 236
    invoke-virtual {v2, v1}, Lq3/b;->j(Lr3/a;)J
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 237
    .line 238
    .line 239
    goto :goto_3

    .line 240
    :catch_0
    move-exception v1

    .line 241
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    :goto_3
    iget-object v1, v0, Lo3/d;->z:Lq3/b;

    .line 245
    .line 246
    invoke-virtual {v1}, Lq3/b;->i()Ljava/util/ArrayList;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    :cond_6
    new-instance v2, LB3/t;

    .line 251
    .line 252
    const/16 v3, 0x1c

    .line 253
    .line 254
    invoke-direct {v2, v3, v0, v1}, LB3/t;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v0, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 258
    .line 259
    .line 260
    return-void

    .line 261
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
