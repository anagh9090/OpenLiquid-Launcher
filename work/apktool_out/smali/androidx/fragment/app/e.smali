.class public final Landroidx/fragment/app/e;
.super Landroidx/fragment/app/f;
.source "SourceFile"


# instance fields
.field public m:Z

.field public n:Z

.field public o:Lg2/g;


# virtual methods
.method public final l(Landroid/content/Context;)Lg2/g;
    .locals 8

    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/e;->n:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Landroidx/fragment/app/e;->o:Lg2/g;

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/f;->k:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Landroidx/fragment/app/M;

    .line 11
    .line 12
    iget v1, v0, Landroidx/fragment/app/M;->a:I

    .line 13
    .line 14
    const/4 v2, 0x2

    .line 15
    const/4 v3, 0x1

    .line 16
    if-ne v1, v2, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 v1, 0x0

    .line 21
    :goto_0
    iget-boolean v2, p0, Landroidx/fragment/app/e;->m:Z

    .line 22
    .line 23
    iget-object v0, v0, Landroidx/fragment/app/M;->c:Landroidx/fragment/app/o;

    .line 24
    .line 25
    iget-object v4, v0, Landroidx/fragment/app/o;->S:Landroidx/fragment/app/n;

    .line 26
    .line 27
    const/4 v5, 0x0

    .line 28
    if-nez v4, :cond_2

    .line 29
    .line 30
    const/4 v6, 0x0

    .line 31
    goto :goto_1

    .line 32
    :cond_2
    iget v6, v4, Landroidx/fragment/app/n;->f:I

    .line 33
    .line 34
    :goto_1
    if-eqz v2, :cond_6

    .line 35
    .line 36
    if-eqz v1, :cond_4

    .line 37
    .line 38
    if-nez v4, :cond_3

    .line 39
    .line 40
    :goto_2
    const/4 v2, 0x0

    .line 41
    goto :goto_3

    .line 42
    :cond_3
    iget v2, v4, Landroidx/fragment/app/n;->d:I

    .line 43
    .line 44
    goto :goto_3

    .line 45
    :cond_4
    if-nez v4, :cond_5

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_5
    iget v2, v4, Landroidx/fragment/app/n;->e:I

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_6
    if-eqz v1, :cond_8

    .line 52
    .line 53
    if-nez v4, :cond_7

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_7
    iget v2, v4, Landroidx/fragment/app/n;->b:I

    .line 57
    .line 58
    goto :goto_3

    .line 59
    :cond_8
    if-nez v4, :cond_9

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_9
    iget v2, v4, Landroidx/fragment/app/n;->c:I

    .line 63
    .line 64
    :goto_3
    invoke-virtual {v0, v5, v5, v5, v5}, Landroidx/fragment/app/o;->Q(IIII)V

    .line 65
    .line 66
    .line 67
    iget-object v4, v0, Landroidx/fragment/app/o;->O:Landroid/view/ViewGroup;

    .line 68
    .line 69
    const/4 v5, 0x0

    .line 70
    if-eqz v4, :cond_a

    .line 71
    .line 72
    const v7, 0x7f0a04a7

    .line 73
    .line 74
    .line 75
    invoke-virtual {v4, v7}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    if-eqz v4, :cond_a

    .line 80
    .line 81
    iget-object v4, v0, Landroidx/fragment/app/o;->O:Landroid/view/ViewGroup;

    .line 82
    .line 83
    invoke-virtual {v4, v7, v5}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_a
    iget-object v0, v0, Landroidx/fragment/app/o;->O:Landroid/view/ViewGroup;

    .line 87
    .line 88
    if-eqz v0, :cond_b

    .line 89
    .line 90
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getLayoutTransition()Landroid/animation/LayoutTransition;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    if-eqz v0, :cond_b

    .line 95
    .line 96
    goto/16 :goto_6

    .line 97
    .line 98
    :cond_b
    if-nez v2, :cond_12

    .line 99
    .line 100
    if-eqz v6, :cond_12

    .line 101
    .line 102
    const/16 v0, 0x1001

    .line 103
    .line 104
    if-eq v6, v0, :cond_10

    .line 105
    .line 106
    const/16 v0, 0x1003

    .line 107
    .line 108
    if-eq v6, v0, :cond_e

    .line 109
    .line 110
    const/16 v0, 0x2002

    .line 111
    .line 112
    if-eq v6, v0, :cond_c

    .line 113
    .line 114
    const/4 v0, -0x1

    .line 115
    const/4 v2, -0x1

    .line 116
    goto :goto_4

    .line 117
    :cond_c
    if-eqz v1, :cond_d

    .line 118
    .line 119
    const v0, 0x7f020003

    .line 120
    .line 121
    .line 122
    const v2, 0x7f020003

    .line 123
    .line 124
    .line 125
    goto :goto_4

    .line 126
    :cond_d
    const v0, 0x7f020004

    .line 127
    .line 128
    .line 129
    const v2, 0x7f020004

    .line 130
    .line 131
    .line 132
    goto :goto_4

    .line 133
    :cond_e
    if-eqz v1, :cond_f

    .line 134
    .line 135
    const v0, 0x7f020005

    .line 136
    .line 137
    .line 138
    const v2, 0x7f020005

    .line 139
    .line 140
    .line 141
    goto :goto_4

    .line 142
    :cond_f
    const v0, 0x7f020006

    .line 143
    .line 144
    .line 145
    const v2, 0x7f020006

    .line 146
    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_10
    if-eqz v1, :cond_11

    .line 150
    .line 151
    const v0, 0x7f020007

    .line 152
    .line 153
    .line 154
    const v2, 0x7f020007

    .line 155
    .line 156
    .line 157
    goto :goto_4

    .line 158
    :cond_11
    const v0, 0x7f020008

    .line 159
    .line 160
    .line 161
    const v2, 0x7f020008

    .line 162
    .line 163
    .line 164
    :cond_12
    :goto_4
    if-eqz v2, :cond_15

    .line 165
    .line 166
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getResourceTypeName(I)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    const-string v1, "anim"

    .line 175
    .line 176
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v0

    .line 180
    if-eqz v0, :cond_13

    .line 181
    .line 182
    :try_start_0
    invoke-static {p1, v2}, Landroid/view/animation/AnimationUtils;->loadAnimation(Landroid/content/Context;I)Landroid/view/animation/Animation;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    if-eqz v1, :cond_15

    .line 187
    .line 188
    new-instance v4, Lg2/g;

    .line 189
    .line 190
    invoke-direct {v4, v1}, Lg2/g;-><init>(Landroid/view/animation/Animation;)V
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_1

    .line 191
    .line 192
    .line 193
    :goto_5
    move-object v5, v4

    .line 194
    goto :goto_6

    .line 195
    :catch_0
    move-exception p1

    .line 196
    throw p1

    .line 197
    :catch_1
    :cond_13
    :try_start_1
    invoke-static {p1, v2}, Landroid/animation/AnimatorInflater;->loadAnimator(Landroid/content/Context;I)Landroid/animation/Animator;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    if-eqz v1, :cond_15

    .line 202
    .line 203
    new-instance v4, Lg2/g;

    .line 204
    .line 205
    invoke-direct {v4, v1}, Lg2/g;-><init>(Landroid/animation/Animator;)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_2

    .line 206
    .line 207
    .line 208
    goto :goto_5

    .line 209
    :catch_2
    move-exception v1

    .line 210
    if-nez v0, :cond_14

    .line 211
    .line 212
    invoke-static {p1, v2}, Landroid/view/animation/AnimationUtils;->loadAnimation(Landroid/content/Context;I)Landroid/view/animation/Animation;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    if-eqz p1, :cond_15

    .line 217
    .line 218
    new-instance v5, Lg2/g;

    .line 219
    .line 220
    invoke-direct {v5, p1}, Lg2/g;-><init>(Landroid/view/animation/Animation;)V

    .line 221
    .line 222
    .line 223
    goto :goto_6

    .line 224
    :cond_14
    throw v1

    .line 225
    :cond_15
    :goto_6
    iput-object v5, p0, Landroidx/fragment/app/e;->o:Lg2/g;

    .line 226
    .line 227
    iput-boolean v3, p0, Landroidx/fragment/app/e;->n:Z

    .line 228
    .line 229
    return-object v5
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
