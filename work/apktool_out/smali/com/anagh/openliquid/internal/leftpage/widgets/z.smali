.class public final synthetic Lcom/anagh/openliquid/internal/leftpage/widgets/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/util/ArrayList;

.field public final synthetic m:[Ljava/lang/String;

.field public final synthetic n:Landroid/content/Context;

.field public final synthetic o:I

.field public final synthetic p:Z


# direct methods
.method public synthetic constructor <init>(Ljava/util/ArrayList;[Ljava/lang/String;Landroid/content/Context;IZI)V
    .locals 0

    .line 1
    iput p6, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/z;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/z;->l:Ljava/util/ArrayList;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/z;->m:[Ljava/lang/String;

    iput-object p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/z;->n:Landroid/content/Context;

    iput p4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/z;->o:I

    iput-boolean p5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/z;->p:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/z;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    const/4 v2, 0x6

    .line 9
    if-ge v1, v2, :cond_3

    .line 10
    .line 11
    sget-object v2, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->g:[Ljava/lang/String;

    .line 12
    .line 13
    aget-object v2, v2, v1

    .line 14
    .line 15
    iget-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/z;->l:Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    check-cast v3, Landroid/view/View;

    .line 22
    .line 23
    iget-object v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/z;->m:[Ljava/lang/String;

    .line 24
    .line 25
    aget-object v4, v4, v0

    .line 26
    .line 27
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    new-instance v5, Landroid/graphics/drawable/GradientDrawable;

    .line 32
    .line 33
    invoke-direct {v5}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 34
    .line 35
    .line 36
    const/4 v6, 0x1

    .line 37
    invoke-virtual {v5, v6}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    .line 38
    .line 39
    .line 40
    iget-object v6, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/z;->n:Landroid/content/Context;

    .line 41
    .line 42
    invoke-static {v6, v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->h(Landroid/content/Context;Ljava/lang/String;)I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    invoke-virtual {v5, v2}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 47
    .line 48
    .line 49
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/z;->p:Z

    .line 50
    .line 51
    if-eqz v4, :cond_1

    .line 52
    .line 53
    iget v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/z;->o:I

    .line 54
    .line 55
    div-int/lit8 v4, v4, 0x9

    .line 56
    .line 57
    const/4 v7, 0x4

    .line 58
    invoke-static {v7, v4}, Ljava/lang/Math;->max(II)I

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    if-eqz v2, :cond_0

    .line 63
    .line 64
    const v2, 0x7f0602c2

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_0
    const v2, 0x7f0602c3

    .line 69
    .line 70
    .line 71
    :goto_1
    invoke-static {v6, v2}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    invoke-virtual {v5, v4, v2}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 76
    .line 77
    .line 78
    goto :goto_3

    .line 79
    :cond_1
    if-eqz v2, :cond_2

    .line 80
    .line 81
    const v2, 0x44ffffff    # 2047.9999f

    .line 82
    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_2
    const/high16 v2, 0x33000000

    .line 86
    .line 87
    :goto_2
    const/4 v4, 0x2

    .line 88
    invoke-virtual {v5, v4, v2}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 89
    .line 90
    .line 91
    :goto_3
    invoke-virtual {v3, v5}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 92
    .line 93
    .line 94
    add-int/lit8 v1, v1, 0x1

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_3
    return-void

    .line 98
    :pswitch_0
    const/4 v0, 0x0

    .line 99
    const/4 v1, 0x0

    .line 100
    :goto_4
    const/4 v2, 0x6

    .line 101
    if-ge v1, v2, :cond_7

    .line 102
    .line 103
    sget-object v2, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->e:[Ljava/lang/String;

    .line 104
    .line 105
    aget-object v2, v2, v1

    .line 106
    .line 107
    iget-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/z;->l:Ljava/util/ArrayList;

    .line 108
    .line 109
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    check-cast v3, Landroid/view/View;

    .line 114
    .line 115
    iget-object v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/z;->m:[Ljava/lang/String;

    .line 116
    .line 117
    aget-object v4, v4, v0

    .line 118
    .line 119
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v4

    .line 123
    new-instance v5, Landroid/graphics/drawable/GradientDrawable;

    .line 124
    .line 125
    invoke-direct {v5}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 126
    .line 127
    .line 128
    const/4 v6, 0x1

    .line 129
    invoke-virtual {v5, v6}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    .line 130
    .line 131
    .line 132
    iget-object v6, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/z;->n:Landroid/content/Context;

    .line 133
    .line 134
    invoke-static {v6, v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->g(Landroid/content/Context;Ljava/lang/String;)I

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    invoke-virtual {v5, v2}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 139
    .line 140
    .line 141
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/z;->p:Z

    .line 142
    .line 143
    if-eqz v4, :cond_5

    .line 144
    .line 145
    iget v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/z;->o:I

    .line 146
    .line 147
    div-int/lit8 v4, v4, 0x9

    .line 148
    .line 149
    const/4 v7, 0x4

    .line 150
    invoke-static {v7, v4}, Ljava/lang/Math;->max(II)I

    .line 151
    .line 152
    .line 153
    move-result v4

    .line 154
    if-eqz v2, :cond_4

    .line 155
    .line 156
    const v2, 0x7f0602c2

    .line 157
    .line 158
    .line 159
    goto :goto_5

    .line 160
    :cond_4
    const v2, 0x7f0602c3

    .line 161
    .line 162
    .line 163
    :goto_5
    invoke-static {v6, v2}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 164
    .line 165
    .line 166
    move-result v2

    .line 167
    invoke-virtual {v5, v4, v2}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 168
    .line 169
    .line 170
    goto :goto_7

    .line 171
    :cond_5
    if-eqz v2, :cond_6

    .line 172
    .line 173
    const v2, 0x44ffffff    # 2047.9999f

    .line 174
    .line 175
    .line 176
    goto :goto_6

    .line 177
    :cond_6
    const/high16 v2, 0x33000000

    .line 178
    .line 179
    :goto_6
    const/4 v4, 0x2

    .line 180
    invoke-virtual {v5, v4, v2}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 181
    .line 182
    .line 183
    :goto_7
    invoke-virtual {v3, v5}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 184
    .line 185
    .line 186
    add-int/lit8 v1, v1, 0x1

    .line 187
    .line 188
    goto :goto_4

    .line 189
    :cond_7
    return-void

    .line 190
    nop

    .line 191
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
