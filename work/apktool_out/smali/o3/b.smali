.class public final synthetic Lo3/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lo3/d;

.field public final synthetic m:Lr3/a;


# direct methods
.method public synthetic constructor <init>(Lo3/d;Lr3/a;I)V
    .locals 0

    .line 1
    iput p3, p0, Lo3/b;->k:I

    iput-object p1, p0, Lo3/b;->l:Lo3/d;

    iput-object p2, p0, Lo3/b;->m:Lr3/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget v0, p0, Lo3/b;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lo3/b;->l:Lo3/d;

    .line 7
    .line 8
    iget-object v1, v0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    iget-object v1, v0, Lo3/d;->A:Lp3/g;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    iget-object v1, v0, Lo3/d;->y:Ljava/util/ArrayList;

    .line 17
    .line 18
    iget-object v2, p0, Lo3/b;->m:Lr3/a;

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const/4 v2, -0x1

    .line 25
    if-eq v1, v2, :cond_0

    .line 26
    .line 27
    iget-object v0, v0, Lo3/d;->A:Lp3/g;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lp3/g;->u(I)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object v0, v0, Lo3/d;->A:Lp3/g;

    .line 34
    .line 35
    invoke-virtual {v0}, Lp3/g;->t()V

    .line 36
    .line 37
    .line 38
    :cond_1
    :goto_0
    return-void

    .line 39
    :pswitch_0
    iget-object v0, p0, Lo3/b;->l:Lo3/d;

    .line 40
    .line 41
    iget-object v1, v0, Lo3/d;->z:Lq3/b;

    .line 42
    .line 43
    iget-object v2, p0, Lo3/b;->m:Lr3/a;

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Lq3/b;->j(Lr3/a;)J

    .line 46
    .line 47
    .line 48
    move-result-wide v3

    .line 49
    long-to-int v1, v3

    .line 50
    iput v1, v2, Lr3/a;->a:I

    .line 51
    .line 52
    new-instance v1, Lo3/b;

    .line 53
    .line 54
    const/4 v3, 0x2

    .line 55
    invoke-direct {v1, v0, v2, v3}, Lo3/b;-><init>(Lo3/d;Lr3/a;I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :pswitch_1
    iget-object v0, p0, Lo3/b;->l:Lo3/d;

    .line 63
    .line 64
    iget-object v1, v0, Lo3/d;->y:Ljava/util/ArrayList;

    .line 65
    .line 66
    iget-object v2, p0, Lo3/b;->m:Lr3/a;

    .line 67
    .line 68
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    iget-object v1, v0, Lo3/d;->z:Lq3/b;

    .line 72
    .line 73
    iget-object v3, v1, Lq3/b;->k:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v3, Lcom/anagh/openliquid/internal/leftpage/database/LeftPageWidgetDatabase_Impl;

    .line 76
    .line 77
    invoke-virtual {v3}, Ls0/m;->b()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3}, Ls0/m;->c()V

    .line 81
    .line 82
    .line 83
    :try_start_0
    iget-object v1, v1, Lq3/b;->m:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v1, Lq3/a;

    .line 86
    .line 87
    invoke-virtual {v1}, Ls0/p;->a()Lx0/j;

    .line 88
    .line 89
    .line 90
    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 91
    :try_start_1
    iget v2, v2, Lr3/a;->a:I

    .line 92
    .line 93
    int-to-long v5, v2

    .line 94
    const/4 v2, 0x1

    .line 95
    invoke-interface {v4, v2, v5, v6}, Lw0/c;->o(IJ)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v4}, Lx0/j;->c()I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 99
    .line 100
    .line 101
    :try_start_2
    invoke-virtual {v1, v4}, Ls0/p;->c(Lx0/j;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v3}, Ls0/m;->m()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 105
    .line 106
    .line 107
    invoke-virtual {v3}, Ls0/m;->j()V

    .line 108
    .line 109
    .line 110
    new-instance v1, Ljava/lang/Thread;

    .line 111
    .line 112
    new-instance v2, Lo3/a;

    .line 113
    .line 114
    const/4 v3, 0x1

    .line 115
    invoke-direct {v2, v0, v3}, Lo3/a;-><init>(Lo3/d;I)V

    .line 116
    .line 117
    .line 118
    invoke-direct {v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :catchall_0
    move-exception v0

    .line 126
    goto :goto_1

    .line 127
    :catchall_1
    move-exception v0

    .line 128
    :try_start_3
    invoke-virtual {v1, v4}, Ls0/p;->c(Lx0/j;)V

    .line 129
    .line 130
    .line 131
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 132
    :goto_1
    invoke-virtual {v3}, Ls0/m;->j()V

    .line 133
    .line 134
    .line 135
    throw v0

    .line 136
    nop

    .line 137
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
