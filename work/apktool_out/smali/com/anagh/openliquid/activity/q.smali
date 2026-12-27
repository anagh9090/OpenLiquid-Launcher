.class public final synthetic Lcom/anagh/openliquid/activity/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj4/b;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/activity/IconChangeActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/activity/IconChangeActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/activity/q;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/activity/q;->l:Lcom/anagh/openliquid/activity/IconChangeActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final f(Ljava/lang/Object;)V
    .locals 9

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget-object v2, p0, Lcom/anagh/openliquid/activity/q;->l:Lcom/anagh/openliquid/activity/IconChangeActivity;

    .line 5
    .line 6
    iget v3, p0, Lcom/anagh/openliquid/activity/q;->k:I

    .line 7
    .line 8
    packed-switch v3, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast p1, Ljava/lang/Throwable;

    .line 12
    .line 13
    sget v0, Lcom/anagh/openliquid/activity/IconChangeActivity;->W:I

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    check-cast p1, Ljava/lang/Throwable;

    .line 23
    .line 24
    sget v3, Lcom/anagh/openliquid/activity/IconChangeActivity;->W:I

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2}, Landroid/app/Activity;->isFinishing()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-nez p1, :cond_0

    .line 34
    .line 35
    invoke-virtual {v2}, Landroid/app/Activity;->isDestroyed()Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-nez p1, :cond_0

    .line 40
    .line 41
    iget-object p1, v2, Lcom/anagh/openliquid/activity/IconChangeActivity;->L:Landroid/widget/LinearLayout;

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 44
    .line 45
    .line 46
    iget-object p1, v2, Lcom/anagh/openliquid/activity/IconChangeActivity;->M:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 47
    .line 48
    if-eqz p1, :cond_0

    .line 49
    .line 50
    invoke-virtual {p1, v1}, Lcom/anagh/openliquid/internal/editscreen/SmoothButton;->setEnabled(Z)V

    .line 51
    .line 52
    .line 53
    :cond_0
    return-void

    .line 54
    :pswitch_1
    check-cast p1, Ljava/util/Map;

    .line 55
    .line 56
    sget v3, Lcom/anagh/openliquid/activity/IconChangeActivity;->W:I

    .line 57
    .line 58
    invoke-virtual {v2}, Landroid/app/Activity;->isFinishing()Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-nez v3, :cond_7

    .line 63
    .line 64
    invoke-virtual {v2}, Landroid/app/Activity;->isDestroyed()Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_1

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_1
    iget-object v3, v2, Lcom/anagh/openliquid/activity/IconChangeActivity;->T:Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 74
    .line 75
    .line 76
    iget-object v3, v2, Lcom/anagh/openliquid/activity/IconChangeActivity;->N:LE3/e;

    .line 77
    .line 78
    iget-object v4, v3, LE3/e;->n:Ljava/util/ArrayList;

    .line 79
    .line 80
    if-eqz v4, :cond_6

    .line 81
    .line 82
    if-eqz p1, :cond_6

    .line 83
    .line 84
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    if-eqz v4, :cond_2

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_2
    const/4 v4, 0x0

    .line 92
    const/4 v5, -0x1

    .line 93
    const/4 v5, 0x0

    .line 94
    const/4 v6, -0x1

    .line 95
    :goto_0
    iget-object v7, v3, LE3/e;->n:Ljava/util/ArrayList;

    .line 96
    .line 97
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 98
    .line 99
    .line 100
    move-result v7

    .line 101
    if-ge v4, v7, :cond_4

    .line 102
    .line 103
    iget-object v7, v3, LE3/e;->n:Ljava/util/ArrayList;

    .line 104
    .line 105
    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v7

    .line 109
    check-cast v7, LJ3/a;

    .line 110
    .line 111
    iget-object v8, v7, LJ3/a;->d:Ljava/lang/String;

    .line 112
    .line 113
    invoke-interface {p1, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v8

    .line 117
    check-cast v8, Landroid/graphics/Bitmap;

    .line 118
    .line 119
    if-eqz v8, :cond_3

    .line 120
    .line 121
    iput-object v8, v7, LJ3/a;->b:Landroid/graphics/Bitmap;

    .line 122
    .line 123
    add-int/2addr v5, v1

    .line 124
    move v6, v4

    .line 125
    :cond_3
    add-int/2addr v4, v1

    .line 126
    goto :goto_0

    .line 127
    :cond_4
    if-ne v5, v1, :cond_5

    .line 128
    .line 129
    invoke-virtual {v3, v6}, Lr0/D;->g(I)V

    .line 130
    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_5
    if-le v5, v1, :cond_6

    .line 134
    .line 135
    invoke-virtual {v3}, Lr0/D;->f()V

    .line 136
    .line 137
    .line 138
    :cond_6
    :goto_1
    iget-object p1, v2, Lcom/anagh/openliquid/activity/IconChangeActivity;->L:Landroid/widget/LinearLayout;

    .line 139
    .line 140
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v2}, Lcom/anagh/openliquid/activity/BaseActivity;->F()V

    .line 144
    .line 145
    .line 146
    iget-object p1, v2, Lcom/anagh/openliquid/activity/IconChangeActivity;->M:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 147
    .line 148
    if-eqz p1, :cond_7

    .line 149
    .line 150
    invoke-virtual {p1, v1}, Lcom/anagh/openliquid/internal/editscreen/SmoothButton;->setEnabled(Z)V

    .line 151
    .line 152
    .line 153
    :cond_7
    :goto_2
    return-void

    .line 154
    :pswitch_2
    check-cast p1, Ljava/lang/Throwable;

    .line 155
    .line 156
    sget v0, Lcom/anagh/openliquid/activity/IconChangeActivity;->W:I

    .line 157
    .line 158
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 159
    .line 160
    .line 161
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    return-void

    .line 165
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
