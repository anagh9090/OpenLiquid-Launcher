.class public final synthetic Lcom/anagh/openliquid/activity/T;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/activity/T;->k:I

    iput-object p2, p0, Lcom/anagh/openliquid/activity/T;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, Lcom/anagh/openliquid/activity/T;->l:Ljava/lang/Object;

    .line 4
    .line 5
    iget v3, p0, Lcom/anagh/openliquid/activity/T;->k:I

    .line 6
    .line 7
    packed-switch v3, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Landroidx/work/impl/constraints/trackers/e;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->E0:I

    .line 16
    .line 17
    iget-object v1, v2, Landroidx/work/impl/constraints/trackers/e;->b:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v1, Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->T(Z)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :pswitch_0
    sget v0, Lcom/anagh/openliquid/activity/SplashActivity;->M:I

    .line 26
    .line 27
    check-cast v2, Lcom/anagh/openliquid/activity/SplashActivity;

    .line 28
    .line 29
    invoke-virtual {v2}, Landroid/app/Activity;->isFinishing()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    invoke-virtual {v2}, Landroid/app/Activity;->isDestroyed()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 43
    .line 44
    const-class v1, Lcom/anagh/openliquid/MainActivity;

    .line 45
    .line 46
    invoke-direct {v0, v2, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 50
    .line 51
    .line 52
    const/high16 v0, 0x10a0000

    .line 53
    .line 54
    const v1, 0x10a0001

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2, v0, v1}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2}, Landroid/app/Activity;->finish()V

    .line 61
    .line 62
    .line 63
    :cond_1
    :goto_0
    return-void

    .line 64
    :pswitch_1
    const/4 v0, 0x0

    .line 65
    check-cast v2, Lcom/anagh/openliquid/activity/RatingActivity;

    .line 66
    .line 67
    iput-object v0, v2, Lcom/anagh/openliquid/activity/RatingActivity;->G:Landroidx/appcompat/app/h;

    .line 68
    .line 69
    invoke-virtual {v2}, Landroid/app/Activity;->isFinishing()Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-nez v0, :cond_2

    .line 74
    .line 75
    invoke-virtual {v2}, Landroid/app/Activity;->isDestroyed()Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-nez v0, :cond_2

    .line 80
    .line 81
    invoke-virtual {v2}, Landroid/app/Activity;->finish()V

    .line 82
    .line 83
    .line 84
    :cond_2
    return-void

    .line 85
    :pswitch_2
    sget v3, Lcom/anagh/openliquid/activity/IconChangeActivity;->W:I

    .line 86
    .line 87
    check-cast v2, Lcom/anagh/openliquid/activity/IconChangeActivity;

    .line 88
    .line 89
    iget-object v3, v2, Lcom/anagh/openliquid/activity/IconChangeActivity;->L:Landroid/widget/LinearLayout;

    .line 90
    .line 91
    invoke-virtual {v3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 92
    .line 93
    .line 94
    iget-object v3, v2, Lcom/anagh/openliquid/activity/IconChangeActivity;->M:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 95
    .line 96
    if-eqz v3, :cond_3

    .line 97
    .line 98
    invoke-virtual {v3, v0}, Lcom/anagh/openliquid/internal/editscreen/SmoothButton;->setEnabled(Z)V

    .line 99
    .line 100
    .line 101
    :cond_3
    new-instance v0, Lcom/anagh/openliquid/activity/r;

    .line 102
    .line 103
    invoke-direct {v0, v2, v1}, Lcom/anagh/openliquid/activity/r;-><init>(Lcom/anagh/openliquid/activity/IconChangeActivity;I)V

    .line 104
    .line 105
    .line 106
    new-instance v3, Lp4/a;

    .line 107
    .line 108
    invoke-direct {v3, v0}, Lp4/a;-><init>(Ljava/util/concurrent/Callable;)V

    .line 109
    .line 110
    .line 111
    sget-object v0, Lt4/f;->b:Lf4/e;

    .line 112
    .line 113
    invoke-virtual {v3, v0}, Landroid/support/v4/media/session/i;->P(Lf4/e;)Lp4/b;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-static {}, Lg4/b;->a()Lg4/e;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    new-instance v4, Lcom/anagh/openliquid/activity/q;

    .line 122
    .line 123
    invoke-direct {v4, v2, v1}, Lcom/anagh/openliquid/activity/q;-><init>(Lcom/anagh/openliquid/activity/IconChangeActivity;I)V

    .line 124
    .line 125
    .line 126
    new-instance v5, Lcom/anagh/openliquid/activity/q;

    .line 127
    .line 128
    const/4 v6, 0x2

    .line 129
    invoke-direct {v5, v2, v6}, Lcom/anagh/openliquid/activity/q;-><init>(Lcom/anagh/openliquid/activity/IconChangeActivity;I)V

    .line 130
    .line 131
    .line 132
    new-instance v6, Lm4/a;

    .line 133
    .line 134
    invoke-direct {v6, v4, v5, v1}, Lm4/a;-><init>(Lj4/b;Ljava/lang/Object;I)V

    .line 135
    .line 136
    .line 137
    :try_start_0
    new-instance v4, Lo4/b;

    .line 138
    .line 139
    invoke-direct {v4, v6, v3, v1}, Lo4/b;-><init>(Ljava/lang/Object;Lg4/e;I)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0, v4}, Landroid/support/v4/media/session/i;->N(Lf4/f;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 143
    .line 144
    .line 145
    iget-object v0, v2, Lcom/anagh/openliquid/activity/IconChangeActivity;->U:Lh4/a;

    .line 146
    .line 147
    invoke-virtual {v0, v6}, Lh4/a;->a(Lh4/b;)Z

    .line 148
    .line 149
    .line 150
    return-void

    .line 151
    :catchall_0
    move-exception v0

    .line 152
    const-string v1, "subscribeActual failed"

    .line 153
    .line 154
    invoke-static {v0, v1, v0}, Lcom/google/android/gms/internal/ads/Up;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/NullPointerException;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    throw v0

    .line 159
    :catch_0
    move-exception v0

    .line 160
    throw v0

    .line 161
    :pswitch_3
    sget v1, Lcom/anagh/openliquid/activity/WallpaperActivity$8;->b:I

    .line 162
    .line 163
    check-cast v2, Lcom/anagh/openliquid/activity/WallpaperActivity$8;

    .line 164
    .line 165
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 166
    .line 167
    .line 168
    sget v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->E0:I

    .line 169
    .line 170
    iget-object v1, v2, Lcom/anagh/openliquid/activity/WallpaperActivity$8;->a:Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 171
    .line 172
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->T(Z)V

    .line 173
    .line 174
    .line 175
    return-void

    .line 176
    nop

    .line 177
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
