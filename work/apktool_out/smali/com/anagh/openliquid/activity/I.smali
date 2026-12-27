.class public final synthetic Lcom/anagh/openliquid/activity/I;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LS3/b;
.implements Landroidx/activity/result/b;


# instance fields
.field public final synthetic k:Lcom/anagh/openliquid/activity/WallpaperActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/activity/WallpaperActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/activity/I;->k:Lcom/anagh/openliquid/activity/WallpaperActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public m(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/I;->k:Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 2
    .line 3
    check-cast p1, Landroidx/activity/result/a;

    .line 4
    .line 5
    iget-boolean v1, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->x0:Z

    .line 6
    .line 7
    if-nez v1, :cond_2

    .line 8
    .line 9
    iget v1, p1, Landroidx/activity/result/a;->k:I

    .line 10
    .line 11
    const/4 v2, -0x1

    .line 12
    if-eq v1, v2, :cond_0

    .line 13
    .line 14
    goto/16 :goto_1

    .line 15
    .line 16
    :cond_0
    iget-object p1, p1, Landroidx/activity/result/a;->l:Landroid/content/Intent;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    move-object p1, v1

    .line 27
    :goto_0
    if-eqz p1, :cond_2

    .line 28
    .line 29
    iget-object v2, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->q0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    invoke-virtual {v0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->P()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->O()V

    .line 39
    .line 40
    .line 41
    iget-object v3, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->h0:Lcom/anagh/openliquid/wallpaper/WallpaperCropView;

    .line 42
    .line 43
    invoke-virtual {v3, v1}, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->b0()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->a0()V

    .line 50
    .line 51
    .line 52
    iget v1, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->O:I

    .line 53
    .line 54
    iget v3, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->P:I

    .line 55
    .line 56
    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    int-to-float v1, v1

    .line 61
    const v3, 0x3fcccccd    # 1.6f

    .line 62
    .line 63
    .line 64
    mul-float v1, v1, v3

    .line 65
    .line 66
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    const/16 v3, 0xa00

    .line 71
    .line 72
    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    const/16 v3, 0xf00

    .line 77
    .line 78
    invoke-static {v3, v1}, Ljava/lang/Math;->min(II)I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    new-instance v3, Lcom/anagh/openliquid/activity/S;

    .line 83
    .line 84
    invoke-direct {v3, v0, v2}, Lcom/anagh/openliquid/activity/S;-><init>(Lcom/anagh/openliquid/activity/WallpaperActivity;I)V

    .line 85
    .line 86
    .line 87
    iput-object v3, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->u0:Lcom/anagh/openliquid/activity/S;

    .line 88
    .line 89
    iget-object v0, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->K:Landroid/content/Context;

    .line 90
    .line 91
    invoke-static {v0}, Lcom/bumptech/glide/c;->g(Landroid/content/Context;)Lcom/bumptech/glide/o;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {v0}, Lcom/bumptech/glide/o;->l()Lcom/bumptech/glide/l;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {v0, p1}, Lcom/bumptech/glide/l;->W(Landroid/net/Uri;)Lcom/bumptech/glide/l;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    sget-object v0, LZ0/k;->c:LZ0/k;

    .line 104
    .line 105
    invoke-virtual {p1, v0}, Lo1/a;->i(LZ0/k;)Lo1/a;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    check-cast p1, Lcom/bumptech/glide/l;

    .line 110
    .line 111
    sget-object v0, LX0/a;->k:LX0/a;

    .line 112
    .line 113
    invoke-virtual {p1, v0}, Lo1/a;->o(LX0/a;)Lo1/a;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    check-cast p1, Lcom/bumptech/glide/l;

    .line 118
    .line 119
    sget-object v0, Lg1/n;->b:Lg1/n;

    .line 120
    .line 121
    invoke-virtual {p1, v0}, Lo1/a;->m(Lg1/n;)Lo1/a;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    check-cast p1, Lcom/bumptech/glide/l;

    .line 126
    .line 127
    invoke-virtual {p1, v1, v1}, Lo1/a;->x(II)Lo1/a;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    check-cast p1, Lcom/bumptech/glide/l;

    .line 132
    .line 133
    invoke-virtual {p1, v3, p1}, Lcom/bumptech/glide/l;->T(Lp1/f;Lo1/a;)V

    .line 134
    .line 135
    .line 136
    :cond_2
    :goto_1
    return-void
    .line 137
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
.end method
