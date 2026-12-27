.class public final LG3/d;
.super Landroid/os/AsyncTask;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/ref/WeakReference;

.field public final b:Landroid/net/Uri;

.field public final c:Landroid/content/Context;

.field public final d:I

.field public final e:I


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/cropper/CropImageView;Landroid/net/Uri;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LG3/d;->b:Landroid/net/Uri;

    .line 5
    .line 6
    new-instance p2, Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    invoke-direct {p2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, LG3/d;->a:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    iput-object p2, p0, LG3/d;->c:Landroid/content/Context;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget p2, p1, Landroid/util/DisplayMetrics;->density:F

    .line 28
    .line 29
    const/high16 v0, 0x3f800000    # 1.0f

    .line 30
    .line 31
    cmpl-float v1, p2, v0

    .line 32
    .line 33
    if-lez v1, :cond_0

    .line 34
    .line 35
    div-float/2addr v0, p2

    .line 36
    float-to-double v0, v0

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 39
    .line 40
    :goto_0
    iget p2, p1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 41
    .line 42
    int-to-double v2, p2

    .line 43
    mul-double v2, v2, v0

    .line 44
    .line 45
    double-to-int p2, v2

    .line 46
    iput p2, p0, LG3/d;->d:I

    .line 47
    .line 48
    iget p1, p1, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 49
    .line 50
    int-to-double p1, p1

    .line 51
    mul-double p1, p1, v0

    .line 52
    .line 53
    double-to-int p1, p1

    .line 54
    iput p1, p0, LG3/d;->e:I

    .line 55
    .line 56
    return-void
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
.method public final doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, [Ljava/lang/Void;

    .line 2
    .line 3
    iget-object p1, p0, LG3/d;->c:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v0, p0, LG3/d;->b:Landroid/net/Uri;

    .line 6
    .line 7
    :try_start_0
    invoke-virtual {p0}, Landroid/os/AsyncTask;->isCancelled()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_5

    .line 13
    .line 14
    iget v1, p0, LG3/d;->d:I

    .line 15
    .line 16
    iget v3, p0, LG3/d;->e:I

    .line 17
    .line 18
    invoke-static {p1, v0, v1, v3}, LG3/f;->j(Landroid/content/Context;Landroid/net/Uri;II)LG3/e;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {p0}, Landroid/os/AsyncTask;->isCancelled()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-nez v3, :cond_5

    .line 27
    .line 28
    iget-object v3, v1, LG3/e;->a:Landroid/graphics/Bitmap;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    .line 29
    .line 30
    :try_start_1
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1, v0}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    if-eqz p1, :cond_0

    .line 39
    .line 40
    new-instance v4, La0/g;

    .line 41
    .line 42
    invoke-direct {v4, p1}, La0/g;-><init>(Ljava/io/InputStream;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 43
    .line 44
    .line 45
    :try_start_2
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 46
    .line 47
    .line 48
    :goto_0
    move-object v2, v4

    .line 49
    goto :goto_1

    .line 50
    :catch_0
    nop

    .line 51
    goto :goto_0

    .line 52
    :catch_1
    nop

    .line 53
    :cond_0
    :goto_1
    const/4 p1, 0x0

    .line 54
    if-eqz v2, :cond_4

    .line 55
    .line 56
    :try_start_3
    invoke-virtual {v2}, La0/g;->c()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    const/4 v4, 0x3

    .line 61
    if-eq v2, v4, :cond_3

    .line 62
    .line 63
    const/4 v4, 0x6

    .line 64
    if-eq v2, v4, :cond_2

    .line 65
    .line 66
    const/16 v4, 0x8

    .line 67
    .line 68
    if-eq v2, v4, :cond_1

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_1
    const/16 p1, 0x10e

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_2
    const/16 p1, 0x5a

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_3
    const/16 p1, 0xb4

    .line 78
    .line 79
    :goto_2
    new-instance v2, LG3/e;

    .line 80
    .line 81
    invoke-direct {v2, v3, p1}, LG3/e;-><init>(Landroid/graphics/Bitmap;I)V

    .line 82
    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_4
    new-instance v2, LG3/e;

    .line 86
    .line 87
    invoke-direct {v2, v3, p1}, LG3/e;-><init>(Landroid/graphics/Bitmap;I)V

    .line 88
    .line 89
    .line 90
    :goto_3
    new-instance p1, LG3/c;

    .line 91
    .line 92
    iget-object v3, v2, LG3/e;->a:Landroid/graphics/Bitmap;

    .line 93
    .line 94
    iget v1, v1, LG3/e;->b:I

    .line 95
    .line 96
    iget v2, v2, LG3/e;->b:I

    .line 97
    .line 98
    invoke-direct {p1, v0, v3, v1, v2}, LG3/c;-><init>(Landroid/net/Uri;Landroid/graphics/Bitmap;II)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    .line 99
    .line 100
    .line 101
    goto :goto_5

    .line 102
    :catch_2
    move-exception p1

    .line 103
    goto :goto_4

    .line 104
    :cond_5
    return-object v2

    .line 105
    :goto_4
    new-instance v1, LG3/c;

    .line 106
    .line 107
    invoke-direct {v1, v0, p1}, LG3/c;-><init>(Landroid/net/Uri;Ljava/lang/Exception;)V

    .line 108
    .line 109
    .line 110
    move-object p1, v1

    .line 111
    :goto_5
    return-object p1
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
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

.method public final onPostExecute(Ljava/lang/Object;)V
    .locals 8

    .line 1
    check-cast p1, LG3/c;

    .line 2
    .line 3
    if-eqz p1, :cond_4

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/os/AsyncTask;->isCancelled()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_3

    .line 10
    .line 11
    iget-object v0, p0, LG3/d;->a:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    move-object v1, v0

    .line 18
    check-cast v1, Lcom/anagh/openliquid/cropper/CropImageView;

    .line 19
    .line 20
    if-eqz v1, :cond_3

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput-object v0, v1, Lcom/anagh/openliquid/cropper/CropImageView;->R:Ljava/lang/ref/WeakReference;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/anagh/openliquid/cropper/CropImageView;->g()V

    .line 26
    .line 27
    .line 28
    iget-object v7, p1, LG3/c;->e:Ljava/lang/Exception;

    .line 29
    .line 30
    if-nez v7, :cond_0

    .line 31
    .line 32
    iget v6, p1, LG3/c;->d:I

    .line 33
    .line 34
    iput v6, v1, Lcom/anagh/openliquid/cropper/CropImageView;->t:I

    .line 35
    .line 36
    iget-object v4, p1, LG3/c;->a:Landroid/net/Uri;

    .line 37
    .line 38
    iget v5, p1, LG3/c;->c:I

    .line 39
    .line 40
    iget-object v2, p1, LG3/c;->b:Landroid/graphics/Bitmap;

    .line 41
    .line 42
    const/4 v3, 0x0

    .line 43
    invoke-virtual/range {v1 .. v6}, Lcom/anagh/openliquid/cropper/CropImageView;->e(Landroid/graphics/Bitmap;ILandroid/net/Uri;II)V

    .line 44
    .line 45
    .line 46
    :cond_0
    iget-object p1, v1, Lcom/anagh/openliquid/cropper/CropImageView;->G:LG3/q;

    .line 47
    .line 48
    if-eqz p1, :cond_4

    .line 49
    .line 50
    check-cast p1, Lcom/anagh/openliquid/cropper/CropImageActivity;

    .line 51
    .line 52
    if-nez v7, :cond_2

    .line 53
    .line 54
    iget-object v0, p1, Lcom/anagh/openliquid/cropper/CropImageActivity;->M:LG3/j;

    .line 55
    .line 56
    iget-object v0, v0, LG3/j;->W:Landroid/graphics/Rect;

    .line 57
    .line 58
    if-eqz v0, :cond_1

    .line 59
    .line 60
    iget-object v1, p1, Lcom/anagh/openliquid/cropper/CropImageActivity;->K:Lcom/anagh/openliquid/cropper/CropImageView;

    .line 61
    .line 62
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/cropper/CropImageView;->setCropRect(Landroid/graphics/Rect;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    iget-object v0, p1, Lcom/anagh/openliquid/cropper/CropImageActivity;->M:LG3/j;

    .line 66
    .line 67
    iget v0, v0, LG3/j;->X:I

    .line 68
    .line 69
    const/4 v1, -0x1

    .line 70
    if-le v0, v1, :cond_4

    .line 71
    .line 72
    iget-object p1, p1, Lcom/anagh/openliquid/cropper/CropImageActivity;->K:Lcom/anagh/openliquid/cropper/CropImageView;

    .line 73
    .line 74
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/cropper/CropImageView;->setRotatedDegrees(I)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_2
    const/4 v1, 0x1

    .line 79
    invoke-virtual {p1, v0, v7, v1}, Lcom/anagh/openliquid/cropper/CropImageActivity;->L(Landroid/net/Uri;Ljava/lang/Exception;I)V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :cond_3
    iget-object p1, p1, LG3/c;->b:Landroid/graphics/Bitmap;

    .line 84
    .line 85
    if-eqz p1, :cond_4

    .line 86
    .line 87
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    .line 88
    .line 89
    .line 90
    :cond_4
    return-void
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
.end method
