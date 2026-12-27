.class public final synthetic Lcom/anagh/openliquid/activity/C;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/anagh/openliquid/internal/appslibrary/x;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/activity/ProtectAppsActivity;

.field public final synthetic m:I

.field public final synthetic n:Ljava/lang/String;

.field public final synthetic o:Ljava/lang/String;

.field public final synthetic p:Landroid/graphics/Bitmap;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/activity/ProtectAppsActivity;ILjava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;I)V
    .locals 0

    .line 1
    iput p6, p0, Lcom/anagh/openliquid/activity/C;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/activity/C;->l:Lcom/anagh/openliquid/activity/ProtectAppsActivity;

    iput p2, p0, Lcom/anagh/openliquid/activity/C;->m:I

    iput-object p3, p0, Lcom/anagh/openliquid/activity/C;->n:Ljava/lang/String;

    iput-object p4, p0, Lcom/anagh/openliquid/activity/C;->o:Ljava/lang/String;

    iput-object p5, p0, Lcom/anagh/openliquid/activity/C;->p:Landroid/graphics/Bitmap;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 10

    .line 1
    const-wide/16 v0, 0x1f4

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object v3, p0, Lcom/anagh/openliquid/activity/C;->o:Ljava/lang/String;

    .line 5
    .line 6
    iget-object v4, p0, Lcom/anagh/openliquid/activity/C;->n:Ljava/lang/String;

    .line 7
    .line 8
    iget v5, p0, Lcom/anagh/openliquid/activity/C;->m:I

    .line 9
    .line 10
    iget-object v6, p0, Lcom/anagh/openliquid/activity/C;->p:Landroid/graphics/Bitmap;

    .line 11
    .line 12
    iget-object v7, p0, Lcom/anagh/openliquid/activity/C;->l:Lcom/anagh/openliquid/activity/ProtectAppsActivity;

    .line 13
    .line 14
    iget v8, p0, Lcom/anagh/openliquid/activity/C;->k:I

    .line 15
    .line 16
    packed-switch v8, :pswitch_data_0

    .line 17
    .line 18
    .line 19
    sget v8, Lcom/anagh/openliquid/activity/ProtectAppsActivity;->e0:I

    .line 20
    .line 21
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    new-instance v8, LE3/h;

    .line 25
    .line 26
    invoke-direct {v8, v5, v4, v3, v6}, LE3/h;-><init>(ILjava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 27
    .line 28
    .line 29
    iget-object v4, v7, Lcom/anagh/openliquid/activity/ProtectAppsActivity;->Y:LE3/k;

    .line 30
    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    if-eqz v3, :cond_1

    .line 34
    .line 35
    :goto_0
    iget-object v5, v4, LE3/k;->n:Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    if-ge v2, v6, :cond_1

    .line 42
    .line 43
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    check-cast v6, LE3/h;

    .line 48
    .line 49
    if-eqz v6, :cond_0

    .line 50
    .line 51
    iget-object v6, v6, LE3/h;->c:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v6

    .line 57
    if-eqz v6, :cond_0

    .line 58
    .line 59
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v4, v2}, Lr0/D;->h(I)V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    :goto_1
    iget v2, v7, Lcom/anagh/openliquid/activity/ProtectAppsActivity;->P:I

    .line 70
    .line 71
    add-int/lit8 v3, v2, 0x1

    .line 72
    .line 73
    iput v3, v7, Lcom/anagh/openliquid/activity/ProtectAppsActivity;->P:I

    .line 74
    .line 75
    iget-object v3, v7, Lcom/anagh/openliquid/activity/ProtectAppsActivity;->Z:LE3/n;

    .line 76
    .line 77
    if-eqz v3, :cond_2

    .line 78
    .line 79
    invoke-virtual {v3, v2, v8}, LE3/n;->s(ILE3/h;)V

    .line 80
    .line 81
    .line 82
    :cond_2
    invoke-virtual {v7}, Lcom/anagh/openliquid/activity/BaseActivity;->F()V

    .line 83
    .line 84
    .line 85
    iget-object v2, v7, Lcom/anagh/openliquid/activity/ProtectAppsActivity;->K:Landroid/os/Handler;

    .line 86
    .line 87
    iget-object v3, v7, Lcom/anagh/openliquid/activity/ProtectAppsActivity;->c0:Lcom/anagh/openliquid/activity/B;

    .line 88
    .line 89
    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v2, v3, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :pswitch_0
    sget v8, Lcom/anagh/openliquid/activity/ProtectAppsActivity;->e0:I

    .line 97
    .line 98
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    .line 100
    .line 101
    new-instance v8, LE3/h;

    .line 102
    .line 103
    invoke-direct {v8, v5, v4, v3, v6}, LE3/h;-><init>(ILjava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 104
    .line 105
    .line 106
    iget v4, v7, Lcom/anagh/openliquid/activity/ProtectAppsActivity;->P:I

    .line 107
    .line 108
    add-int/lit8 v4, v4, -0x1

    .line 109
    .line 110
    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    iput v4, v7, Lcom/anagh/openliquid/activity/ProtectAppsActivity;->P:I

    .line 115
    .line 116
    iget-object v4, v7, Lcom/anagh/openliquid/activity/ProtectAppsActivity;->Z:LE3/n;

    .line 117
    .line 118
    if-eqz v4, :cond_4

    .line 119
    .line 120
    if-eqz v3, :cond_4

    .line 121
    .line 122
    :goto_2
    iget-object v6, v4, LE3/n;->p:Ljava/util/ArrayList;

    .line 123
    .line 124
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 125
    .line 126
    .line 127
    move-result v9

    .line 128
    if-ge v2, v9, :cond_4

    .line 129
    .line 130
    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v9

    .line 134
    check-cast v9, LE3/h;

    .line 135
    .line 136
    if-eqz v9, :cond_3

    .line 137
    .line 138
    iget-object v9, v9, LE3/h;->c:Ljava/lang/String;

    .line 139
    .line 140
    invoke-virtual {v3, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v9

    .line 144
    if-eqz v9, :cond_3

    .line 145
    .line 146
    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v4, v2}, Lr0/D;->h(I)V

    .line 150
    .line 151
    .line 152
    goto :goto_3

    .line 153
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 154
    .line 155
    goto :goto_2

    .line 156
    :cond_4
    :goto_3
    iget-object v2, v7, Lcom/anagh/openliquid/activity/ProtectAppsActivity;->Y:LE3/k;

    .line 157
    .line 158
    if-eqz v2, :cond_5

    .line 159
    .line 160
    invoke-virtual {v2, v5}, LE3/k;->u(I)I

    .line 161
    .line 162
    .line 163
    move-result v3

    .line 164
    invoke-virtual {v2, v3, v8}, LE3/k;->s(ILE3/h;)V

    .line 165
    .line 166
    .line 167
    :cond_5
    invoke-virtual {v7}, Lcom/anagh/openliquid/activity/BaseActivity;->F()V

    .line 168
    .line 169
    .line 170
    iget-object v2, v7, Lcom/anagh/openliquid/activity/ProtectAppsActivity;->K:Landroid/os/Handler;

    .line 171
    .line 172
    iget-object v3, v7, Lcom/anagh/openliquid/activity/ProtectAppsActivity;->c0:Lcom/anagh/openliquid/activity/B;

    .line 173
    .line 174
    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v2, v3, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 178
    .line 179
    .line 180
    return-void

    .line 181
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
