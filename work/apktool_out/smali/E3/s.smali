.class public final LE3/s;
.super Lr0/e0;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final E:Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;

.field public final F:Landroidx/appcompat/widget/AppCompatImageView;

.field public final synthetic G:LE3/t;


# direct methods
.method public constructor <init>(LE3/t;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE3/s;->G:LE3/t;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lr0/e0;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    const p1, 0x7f0a03c1

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;

    .line 14
    .line 15
    iput-object p1, p0, LE3/s;->E:Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;

    .line 16
    .line 17
    const p1, 0x7f0a022c

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Landroidx/appcompat/widget/AppCompatImageView;

    .line 25
    .line 26
    iput-object p1, p0, LE3/s;->F:Landroidx/appcompat/widget/AppCompatImageView;

    .line 27
    .line 28
    invoke-virtual {p2, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    return-void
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


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Lr0/e0;->h()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object v0, p0, LE3/s;->G:LE3/t;

    .line 6
    .line 7
    iget-object v1, v0, LE3/t;->v:Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 8
    .line 9
    if-eqz v1, :cond_4

    .line 10
    .line 11
    if-gtz p1, :cond_0

    .line 12
    .line 13
    goto/16 :goto_1

    .line 14
    .line 15
    :cond_0
    add-int/lit8 p1, p1, -0x1

    .line 16
    .line 17
    iget-object v1, v0, LE3/t;->p:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-ge p1, v2, :cond_4

    .line 24
    .line 25
    iget-object v0, v0, LE3/t;->v:Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 26
    .line 27
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, LS3/c;

    .line 32
    .line 33
    iget-boolean v1, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->f0:Z

    .line 34
    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->V()V

    .line 38
    .line 39
    .line 40
    :cond_1
    iget-object v1, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->q0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    invoke-virtual {v0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->P()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->O()V

    .line 50
    .line 51
    .line 52
    iget-object v2, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->h0:Lcom/anagh/openliquid/wallpaper/WallpaperCropView;

    .line 53
    .line 54
    const/4 v3, 0x0

    .line 55
    invoke-virtual {v2, v3}, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->b0()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->a0()V

    .line 62
    .line 63
    .line 64
    iget v2, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->O:I

    .line 65
    .line 66
    iget v4, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->P:I

    .line 67
    .line 68
    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    int-to-float v2, v2

    .line 73
    const v4, 0x3fcccccd    # 1.6f

    .line 74
    .line 75
    .line 76
    mul-float v2, v2, v4

    .line 77
    .line 78
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    const/16 v4, 0xa00

    .line 83
    .line 84
    invoke-static {v4, v2}, Ljava/lang/Math;->max(II)I

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    const/16 v4, 0xf00

    .line 89
    .line 90
    invoke-static {v4, v2}, Ljava/lang/Math;->min(II)I

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    new-instance v4, Lcom/anagh/openliquid/activity/S;

    .line 95
    .line 96
    invoke-direct {v4, v0, v1}, Lcom/anagh/openliquid/activity/S;-><init>(Lcom/anagh/openliquid/activity/WallpaperActivity;I)V

    .line 97
    .line 98
    .line 99
    iput-object v4, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->u0:Lcom/anagh/openliquid/activity/S;

    .line 100
    .line 101
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    sget-object v1, LX0/a;->k:LX0/a;

    .line 105
    .line 106
    iget-object v5, p1, LS3/c;->c:Ljava/lang/String;

    .line 107
    .line 108
    iget-object p1, p1, LS3/c;->d:Ljava/lang/String;

    .line 109
    .line 110
    if-eqz p1, :cond_2

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_2
    move-object p1, v5

    .line 114
    :goto_0
    iget-object v6, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->K:Landroid/content/Context;

    .line 115
    .line 116
    invoke-static {v6}, Lcom/bumptech/glide/c;->g(Landroid/content/Context;)Lcom/bumptech/glide/o;

    .line 117
    .line 118
    .line 119
    move-result-object v6

    .line 120
    invoke-virtual {v6}, Lcom/bumptech/glide/o;->l()Lcom/bumptech/glide/l;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    invoke-virtual {v6, p1}, Lcom/bumptech/glide/l;->Y(Ljava/lang/String;)Lcom/bumptech/glide/l;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    if-eqz v5, :cond_3

    .line 129
    .line 130
    iget-object v0, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->K:Landroid/content/Context;

    .line 131
    .line 132
    invoke-static {v0}, Lcom/bumptech/glide/c;->g(Landroid/content/Context;)Lcom/bumptech/glide/o;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    invoke-virtual {v0}, Lcom/bumptech/glide/o;->l()Lcom/bumptech/glide/l;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-virtual {v0, v5}, Lcom/bumptech/glide/l;->Y(Ljava/lang/String;)Lcom/bumptech/glide/l;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-virtual {v0, v1}, Lo1/a;->o(LX0/a;)Lo1/a;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    check-cast v0, Lcom/bumptech/glide/l;

    .line 149
    .line 150
    sget-object v3, Lg1/n;->b:Lg1/n;

    .line 151
    .line 152
    invoke-virtual {v0, v3}, Lo1/a;->m(Lg1/n;)Lo1/a;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    check-cast v0, Lcom/bumptech/glide/l;

    .line 157
    .line 158
    invoke-virtual {v0, v2, v2}, Lo1/a;->x(II)Lo1/a;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    move-object v3, v0

    .line 163
    check-cast v3, Lcom/bumptech/glide/l;

    .line 164
    .line 165
    :cond_3
    invoke-virtual {p1, v3}, Lcom/bumptech/glide/l;->R(Lcom/bumptech/glide/l;)Lcom/bumptech/glide/l;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    sget-object v0, LZ0/k;->b:LZ0/k;

    .line 170
    .line 171
    invoke-virtual {p1, v0}, Lo1/a;->i(LZ0/k;)Lo1/a;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    check-cast p1, Lcom/bumptech/glide/l;

    .line 176
    .line 177
    invoke-virtual {p1, v1}, Lo1/a;->o(LX0/a;)Lo1/a;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    check-cast p1, Lcom/bumptech/glide/l;

    .line 182
    .line 183
    sget-object v0, Lg1/n;->b:Lg1/n;

    .line 184
    .line 185
    invoke-virtual {p1, v0}, Lo1/a;->m(Lg1/n;)Lo1/a;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    check-cast p1, Lcom/bumptech/glide/l;

    .line 190
    .line 191
    invoke-virtual {p1, v2, v2}, Lo1/a;->x(II)Lo1/a;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    check-cast p1, Lcom/bumptech/glide/l;

    .line 196
    .line 197
    invoke-virtual {p1, v4, p1}, Lcom/bumptech/glide/l;->T(Lp1/f;Lo1/a;)V

    .line 198
    .line 199
    .line 200
    :cond_4
    :goto_1
    return-void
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
