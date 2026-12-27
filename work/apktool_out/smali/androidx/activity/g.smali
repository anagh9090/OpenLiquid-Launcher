.class public final Landroidx/activity/g;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LA3/h;

.field public final b:Ljava/util/ArrayDeque;


# direct methods
.method public constructor <init>(LA3/h;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayDeque;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Landroidx/activity/g;->b:Ljava/util/ArrayDeque;

    .line 10
    .line 11
    iput-object p1, p0, Landroidx/activity/g;->a:LA3/h;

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


# virtual methods
.method public final a(Landroidx/lifecycle/r;Landroidx/fragment/app/u;)V
    .locals 2

    .line 1
    invoke-interface {p1}, Landroidx/lifecycle/r;->u()Landroidx/lifecycle/t;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p1, Landroidx/lifecycle/t;->c:Landroidx/lifecycle/m;

    .line 6
    .line 7
    sget-object v1, Landroidx/lifecycle/m;->k:Landroidx/lifecycle/m;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, Landroidx/activity/OnBackPressedDispatcher$LifecycleOnBackPressedCancellable;

    .line 13
    .line 14
    invoke-direct {v0, p0, p1, p2}, Landroidx/activity/OnBackPressedDispatcher$LifecycleOnBackPressedCancellable;-><init>(Landroidx/activity/g;Landroidx/lifecycle/t;Landroidx/fragment/app/u;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p2, Landroidx/fragment/app/u;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    return-void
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

.method public final b()V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    const v1, 0x7f010028

    .line 3
    .line 4
    .line 5
    const v2, 0x7f010029

    .line 6
    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    iget-object v4, p0, Landroidx/activity/g;->b:Ljava/util/ArrayDeque;

    .line 10
    .line 11
    invoke-virtual {v4}, Ljava/util/ArrayDeque;->descendingIterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    :cond_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    if-eqz v5, :cond_6

    .line 20
    .line 21
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    check-cast v5, Landroidx/fragment/app/u;

    .line 26
    .line 27
    iget-boolean v6, v5, Landroidx/fragment/app/u;->a:Z

    .line 28
    .line 29
    if-eqz v6, :cond_0

    .line 30
    .line 31
    iget v4, v5, Landroidx/fragment/app/u;->c:I

    .line 32
    .line 33
    packed-switch v4, :pswitch_data_0

    .line 34
    .line 35
    .line 36
    sget v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L0:I

    .line 37
    .line 38
    iget-object v0, v5, Landroidx/fragment/app/u;->d:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->I()V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :pswitch_0
    sget v0, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->k0:I

    .line 47
    .line 48
    iget-object v0, v5, Landroidx/fragment/app/u;->d:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v0, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;

    .line 51
    .line 52
    iget-boolean v4, v0, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->h0:Z

    .line 53
    .line 54
    if-eqz v4, :cond_1

    .line 55
    .line 56
    invoke-virtual {v0, v3}, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->G(Z)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v2, v1}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :pswitch_1
    sget v4, Lcom/anagh/openliquid/activity/WallpaperActivity;->E0:I

    .line 68
    .line 69
    iget-object v4, v5, Landroidx/fragment/app/u;->d:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v4, Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 72
    .line 73
    iget-object v6, v4, Lcom/anagh/openliquid/activity/WallpaperActivity;->p0:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 74
    .line 75
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 76
    .line 77
    .line 78
    move-result v6

    .line 79
    if-eqz v6, :cond_2

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_2
    invoke-virtual {v4}, Lcom/anagh/openliquid/activity/WallpaperActivity;->Y()Z

    .line 83
    .line 84
    .line 85
    move-result v6

    .line 86
    if-eqz v6, :cond_3

    .line 87
    .line 88
    invoke-virtual {v4}, Lcom/anagh/openliquid/activity/WallpaperActivity;->X()V

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_3
    iget-boolean v6, v4, Lcom/anagh/openliquid/activity/WallpaperActivity;->f0:Z

    .line 93
    .line 94
    if-eqz v6, :cond_4

    .line 95
    .line 96
    invoke-virtual {v4, v0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->R(Z)V

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_4
    iput-boolean v3, v5, Landroidx/fragment/app/u;->a:Z

    .line 101
    .line 102
    invoke-virtual {v4}, Landroid/app/Activity;->finish()V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v4, v2, v1}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :pswitch_2
    iget-object v1, v5, Landroidx/fragment/app/u;->d:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast v1, Landroidx/fragment/app/B;

    .line 112
    .line 113
    invoke-virtual {v1, v0}, Landroidx/fragment/app/B;->t(Z)Z

    .line 114
    .line 115
    .line 116
    iget-object v0, v1, Landroidx/fragment/app/B;->h:Landroidx/fragment/app/u;

    .line 117
    .line 118
    iget-boolean v0, v0, Landroidx/fragment/app/u;->a:Z

    .line 119
    .line 120
    if-eqz v0, :cond_5

    .line 121
    .line 122
    invoke-virtual {v1}, Landroidx/fragment/app/B;->G()Z

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_5
    iget-object v0, v1, Landroidx/fragment/app/B;->g:Landroidx/activity/g;

    .line 127
    .line 128
    invoke-virtual {v0}, Landroidx/activity/g;->b()V

    .line 129
    .line 130
    .line 131
    :goto_0
    return-void

    .line 132
    :cond_6
    iget-object v0, p0, Landroidx/activity/g;->a:LA3/h;

    .line 133
    .line 134
    if-eqz v0, :cond_7

    .line 135
    .line 136
    invoke-virtual {v0}, LA3/h;->run()V

    .line 137
    .line 138
    .line 139
    :cond_7
    return-void

    .line 140
    nop

    .line 141
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
