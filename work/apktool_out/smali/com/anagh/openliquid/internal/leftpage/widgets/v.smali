.class public final synthetic Lcom/anagh/openliquid/internal/leftpage/widgets/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Landroid/content/Context;

.field public final synthetic m:Z

.field public final synthetic n:Ljava/lang/Object;

.field public final synthetic o:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;ZLjava/util/ArrayList;[Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/v;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/v;->l:Landroid/content/Context;

    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/v;->m:Z

    iput-object p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/v;->n:Ljava/lang/Object;

    iput-object p4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/v;->o:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/editscreen/SmoothButton;[ZZLandroid/content/Context;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/v;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/v;->n:Ljava/lang/Object;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/v;->o:Ljava/lang/Object;

    iput-boolean p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/v;->m:Z

    iput-object p4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/v;->l:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/v;->o:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/v;->n:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/v;->l:Landroid/content/Context;

    .line 6
    .line 7
    iget-boolean v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/v;->m:Z

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x0

    .line 11
    iget v6, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/v;->k:I

    .line 12
    .line 13
    packed-switch v6, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    const v6, 0x7f0602c2

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const v6, 0x7f0602c3

    .line 23
    .line 24
    .line 25
    :goto_0
    invoke-static {v2, v6}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    const v7, 0x7f0602cd

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const v7, 0x7f0602ce

    .line 36
    .line 37
    .line 38
    :goto_1
    invoke-static {v2, v7}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 39
    .line 40
    .line 41
    move-result v7

    .line 42
    if-eqz v3, :cond_2

    .line 43
    .line 44
    const v8, 0x7f0602c8

    .line 45
    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const v8, 0x7f0602c9

    .line 49
    .line 50
    .line 51
    :goto_2
    invoke-static {v2, v8}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 52
    .line 53
    .line 54
    move-result v8

    .line 55
    if-eqz v3, :cond_3

    .line 56
    .line 57
    const v3, 0x7f0602d1

    .line 58
    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_3
    const v3, 0x7f0602d2

    .line 62
    .line 63
    .line 64
    :goto_3
    invoke-static {v2, v3}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    const/4 v3, 0x0

    .line 69
    :goto_4
    const/4 v9, 0x5

    .line 70
    if-ge v3, v9, :cond_6

    .line 71
    .line 72
    sget-object v9, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->d:[Ljava/lang/String;

    .line 73
    .line 74
    aget-object v9, v9, v3

    .line 75
    .line 76
    move-object v10, v1

    .line 77
    check-cast v10, Ljava/util/ArrayList;

    .line 78
    .line 79
    invoke-virtual {v10, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v10

    .line 83
    check-cast v10, Landroidx/appcompat/widget/AppCompatImageView;

    .line 84
    .line 85
    move-object v11, v0

    .line 86
    check-cast v11, [Ljava/lang/String;

    .line 87
    .line 88
    aget-object v11, v11, v5

    .line 89
    .line 90
    invoke-virtual {v9, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v9

    .line 94
    new-instance v11, Landroid/graphics/drawable/GradientDrawable;

    .line 95
    .line 96
    invoke-direct {v11}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v11, v4}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    .line 100
    .line 101
    .line 102
    if-eqz v9, :cond_4

    .line 103
    .line 104
    move v12, v8

    .line 105
    goto :goto_5

    .line 106
    :cond_4
    move v12, v7

    .line 107
    :goto_5
    invoke-virtual {v11, v12}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v10, v11}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 111
    .line 112
    .line 113
    if-eqz v9, :cond_5

    .line 114
    .line 115
    move v9, v6

    .line 116
    goto :goto_6

    .line 117
    :cond_5
    move v9, v2

    .line 118
    :goto_6
    invoke-virtual {v10, v9}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 119
    .line 120
    .line 121
    add-int/2addr v3, v4

    .line 122
    goto :goto_4

    .line 123
    :cond_6
    return-void

    .line 124
    :pswitch_0
    check-cast v0, [Z

    .line 125
    .line 126
    aget-boolean v6, v0, v5

    .line 127
    .line 128
    check-cast v1, Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 129
    .line 130
    invoke-static {v1, v6, v3}, Lcom/bumptech/glide/d;->Z(Lcom/anagh/openliquid/internal/editscreen/SmoothButton;ZZ)V

    .line 131
    .line 132
    .line 133
    const v3, 0x7f1202b4

    .line 134
    .line 135
    .line 136
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    aget-boolean v0, v0, v5

    .line 141
    .line 142
    if-eqz v0, :cond_7

    .line 143
    .line 144
    const v0, 0x7f1201df

    .line 145
    .line 146
    .line 147
    new-array v4, v4, [Ljava/lang/Object;

    .line 148
    .line 149
    aput-object v3, v4, v5

    .line 150
    .line 151
    invoke-virtual {v2, v0, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    :cond_7
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 156
    .line 157
    .line 158
    return-void

    .line 159
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
