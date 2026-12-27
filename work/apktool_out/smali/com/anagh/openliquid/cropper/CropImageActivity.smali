.class public Lcom/anagh/openliquid/cropper/CropImageActivity;
.super Lcom/anagh/openliquid/activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements LG3/q;
.implements LG3/m;
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public K:Lcom/anagh/openliquid/cropper/CropImageView;

.field public L:Landroid/net/Uri;

.field public M:LG3/j;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/anagh/openliquid/activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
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
.end method


# virtual methods
.method public final L(Landroid/net/Uri;Ljava/lang/Exception;I)V
    .locals 10

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/16 v0, 0xcc

    .line 6
    .line 7
    :goto_0
    new-instance v1, LG3/h;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->K:Lcom/anagh/openliquid/cropper/CropImageView;

    .line 10
    .line 11
    invoke-virtual {v2}, Lcom/anagh/openliquid/cropper/CropImageView;->getImageUri()Landroid/net/Uri;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-object v3, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->K:Lcom/anagh/openliquid/cropper/CropImageView;

    .line 16
    .line 17
    invoke-virtual {v3}, Lcom/anagh/openliquid/cropper/CropImageView;->getCropPoints()[F

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    iget-object v3, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->K:Lcom/anagh/openliquid/cropper/CropImageView;

    .line 22
    .line 23
    invoke-virtual {v3}, Lcom/anagh/openliquid/cropper/CropImageView;->getCropRect()Landroid/graphics/Rect;

    .line 24
    .line 25
    .line 26
    move-result-object v6

    .line 27
    iget-object v3, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->K:Lcom/anagh/openliquid/cropper/CropImageView;

    .line 28
    .line 29
    invoke-virtual {v3}, Lcom/anagh/openliquid/cropper/CropImageView;->getRotatedDegrees()I

    .line 30
    .line 31
    .line 32
    move-result v8

    .line 33
    iget-object v3, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->K:Lcom/anagh/openliquid/cropper/CropImageView;

    .line 34
    .line 35
    invoke-virtual {v3}, Lcom/anagh/openliquid/cropper/CropImageView;->getWholeImageRect()Landroid/graphics/Rect;

    .line 36
    .line 37
    .line 38
    move-result-object v7

    .line 39
    move-object v3, p1

    .line 40
    move-object v4, p2

    .line 41
    move v9, p3

    .line 42
    invoke-direct/range {v1 .. v9}, LG3/h;-><init>(Landroid/net/Uri;Landroid/net/Uri;Ljava/lang/Exception;[FLandroid/graphics/Rect;Landroid/graphics/Rect;II)V

    .line 43
    .line 44
    .line 45
    new-instance p1, Landroid/content/Intent;

    .line 46
    .line 47
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-virtual {p1, p2}, Landroid/content/Intent;->putExtras(Landroid/content/Intent;)Landroid/content/Intent;

    .line 55
    .line 56
    .line 57
    const-string p2, "CROP_IMAGE_EXTRA_RESULT"

    .line 58
    .line 59
    invoke-virtual {p1, p2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v0, p1}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 66
    .line 67
    .line 68
    return-void
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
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
    .line 109
    .line 110
    .line 111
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
.end method

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/FragmentActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0xc8

    .line 5
    .line 6
    if-ne p1, v0, :cond_6

    .line 7
    .line 8
    if-nez p2, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setResult(I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 15
    .line 16
    .line 17
    :cond_0
    const/4 p1, -0x1

    .line 18
    if-ne p2, p1, :cond_6

    .line 19
    .line 20
    if-eqz p3, :cond_3

    .line 21
    .line 22
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_3

    .line 27
    .line 28
    invoke-virtual {p3}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    const-string p2, "android.media.action.IMAGE_CAPTURE"

    .line 35
    .line 36
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    if-nez p1, :cond_2

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    :goto_0
    invoke-virtual {p0}, Landroid/content/Context;->getExternalCacheDir()Ljava/io/File;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-eqz p1, :cond_4

    .line 60
    .line 61
    new-instance p2, Ljava/io/File;

    .line 62
    .line 63
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const-string p3, "pickImageResult.jpeg"

    .line 68
    .line 69
    invoke-direct {p2, p1, p3}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-static {p2}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    goto :goto_1

    .line 77
    :cond_4
    const/4 p1, 0x0

    .line 78
    :goto_1
    iput-object p1, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->L:Landroid/net/Uri;

    .line 79
    .line 80
    invoke-static {p0, p1}, Landroid/support/v4/media/session/i;->t(Lcom/anagh/openliquid/cropper/CropImageActivity;Landroid/net/Uri;)Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_5

    .line 85
    .line 86
    const-string p1, "android.permission.READ_EXTERNAL_STORAGE"

    .line 87
    .line 88
    filled-new-array {p1}, [Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-static {p0, p1}, LG3/g;->y(Lcom/anagh/openliquid/cropper/CropImageActivity;[Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_5
    iget-object p1, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->K:Lcom/anagh/openliquid/cropper/CropImageView;

    .line 97
    .line 98
    iget-object p2, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->L:Landroid/net/Uri;

    .line 99
    .line 100
    invoke-virtual {p1, p2}, Lcom/anagh/openliquid/cropper/CropImageView;->setImageUriAsync(Landroid/net/Uri;)V

    .line 101
    .line 102
    .line 103
    :cond_6
    return-void
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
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
.end method

.method public final onBackPressed()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/anagh/openliquid/activity/BaseActivity;->onBackPressed()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setResult(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 9
    .line 10
    .line 11
    return-void
    .line 12
    .line 13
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
.end method

.method public onClick(Landroid/view/View;)V
    .locals 7

    .line 1
    if-eqz p1, :cond_6

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const v0, 0x7f0a0301

    .line 8
    .line 9
    .line 10
    if-ne p1, v0, :cond_6

    .line 11
    .line 12
    iget-object p1, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->M:LG3/j;

    .line 13
    .line 14
    iget-boolean v0, p1, LG3/j;->V:Z

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p0, v0, v0, p1}, Lcom/anagh/openliquid/cropper/CropImageActivity;->L(Landroid/net/Uri;Ljava/lang/Exception;I)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    iget-object p1, p1, LG3/j;->Q:Landroid/net/Uri;

    .line 25
    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    sget-object v0, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    :goto_0
    move-object v4, p1

    .line 38
    goto :goto_3

    .line 39
    :cond_2
    :goto_1
    :try_start_0
    iget-object p1, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->M:LG3/j;

    .line 40
    .line 41
    iget-object p1, p1, LG3/j;->R:Landroid/graphics/Bitmap$CompressFormat;

    .line 42
    .line 43
    sget-object v0, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    .line 44
    .line 45
    if-ne p1, v0, :cond_3

    .line 46
    .line 47
    const-string p1, ".jpg"

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :catch_0
    move-exception v0

    .line 51
    move-object p1, v0

    .line 52
    goto :goto_4

    .line 53
    :cond_3
    sget-object v0, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    .line 54
    .line 55
    if-ne p1, v0, :cond_4

    .line 56
    .line 57
    const-string p1, ".png"

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_4
    const-string p1, ".webp"

    .line 61
    .line 62
    :goto_2
    const-string v0, "cropped"

    .line 63
    .line 64
    invoke-virtual {p0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-static {v0, p1, v1}, Ljava/io/File;->createTempFile(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)Ljava/io/File;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-static {p1}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 73
    .line 74
    .line 75
    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 76
    goto :goto_0

    .line 77
    :goto_3
    iget-object v0, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->K:Lcom/anagh/openliquid/cropper/CropImageView;

    .line 78
    .line 79
    iget-object p1, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->M:LG3/j;

    .line 80
    .line 81
    iget-object v5, p1, LG3/j;->R:Landroid/graphics/Bitmap$CompressFormat;

    .line 82
    .line 83
    iget v6, p1, LG3/j;->S:I

    .line 84
    .line 85
    iget v1, p1, LG3/j;->T:I

    .line 86
    .line 87
    iget v2, p1, LG3/j;->U:I

    .line 88
    .line 89
    iget v3, p1, LG3/j;->g0:I

    .line 90
    .line 91
    iget-object p1, v0, Lcom/anagh/openliquid/cropper/CropImageView;->H:LG3/m;

    .line 92
    .line 93
    if-eqz p1, :cond_5

    .line 94
    .line 95
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/cropper/CropImageView;->h(IIILandroid/net/Uri;Landroid/graphics/Bitmap$CompressFormat;I)V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 100
    .line 101
    const-string v0, "mOnCropImageCompleteListener is not set"

    .line 102
    .line 103
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    throw p1

    .line 107
    :goto_4
    new-instance v0, Ljava/lang/RuntimeException;

    .line 108
    .line 109
    const-string v1, "Failed to create temp file for output image"

    .line 110
    .line 111
    invoke-direct {v0, v1, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 112
    .line 113
    .line 114
    throw v0

    .line 115
    :cond_6
    return-void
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

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/anagh/openliquid/activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0d004b

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    const v0, 0x7f0a0140

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/anagh/openliquid/cropper/CropImageView;

    .line 18
    .line 19
    iput-object v0, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->K:Lcom/anagh/openliquid/cropper/CropImageView;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "CROP_IMAGE_EXTRA_BUNDLE"

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v1, "CROP_IMAGE_EXTRA_SOURCE"

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Landroid/net/Uri;

    .line 38
    .line 39
    iput-object v1, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->L:Landroid/net/Uri;

    .line 40
    .line 41
    const-string v1, "CROP_IMAGE_EXTRA_OPTIONS"

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, LG3/j;

    .line 48
    .line 49
    iput-object v0, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->M:LG3/j;

    .line 50
    .line 51
    if-eqz v0, :cond_0

    .line 52
    .line 53
    iget-object v0, v0, LG3/j;->O:Ljava/lang/CharSequence;

    .line 54
    .line 55
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-nez v0, :cond_0

    .line 60
    .line 61
    iget-object v0, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->M:LG3/j;

    .line 62
    .line 63
    iget-object v0, v0, LG3/j;->O:Ljava/lang/CharSequence;

    .line 64
    .line 65
    iget-object v1, p0, Lcom/anagh/openliquid/activity/BaseActivity;->H:Landroid/widget/TextView;

    .line 66
    .line 67
    if-eqz v1, :cond_1

    .line 68
    .line 69
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    const v0, 0x7f120183

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/activity/BaseActivity;->K(I)V

    .line 77
    .line 78
    .line 79
    :cond_1
    :goto_0
    if-nez p1, :cond_6

    .line 80
    .line 81
    iget-object p1, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->L:Landroid/net/Uri;

    .line 82
    .line 83
    if-eqz p1, :cond_4

    .line 84
    .line 85
    sget-object v0, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 86
    .line 87
    invoke-virtual {p1, v0}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    if-eqz p1, :cond_2

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_2
    iget-object p1, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->L:Landroid/net/Uri;

    .line 95
    .line 96
    invoke-static {p0, p1}, Landroid/support/v4/media/session/i;->t(Lcom/anagh/openliquid/cropper/CropImageActivity;Landroid/net/Uri;)Z

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    if-eqz p1, :cond_3

    .line 101
    .line 102
    const-string p1, "android.permission.READ_EXTERNAL_STORAGE"

    .line 103
    .line 104
    filled-new-array {p1}, [Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-static {p0, p1}, LG3/g;->y(Lcom/anagh/openliquid/cropper/CropImageActivity;[Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_3
    iget-object p1, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->K:Lcom/anagh/openliquid/cropper/CropImageView;

    .line 113
    .line 114
    iget-object v0, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->L:Landroid/net/Uri;

    .line 115
    .line 116
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/cropper/CropImageView;->setImageUriAsync(Landroid/net/Uri;)V

    .line 117
    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_4
    :goto_1
    invoke-static {p0}, Landroid/support/v4/media/session/i;->s(Landroid/app/Activity;)Z

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    if-eqz p1, :cond_5

    .line 125
    .line 126
    const-string p1, "android.permission.CAMERA"

    .line 127
    .line 128
    filled-new-array {p1}, [Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-static {p0, p1}, LG3/g;->u(Lcom/anagh/openliquid/cropper/CropImageActivity;[Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_5
    invoke-static {p0}, Landroid/support/v4/media/session/i;->L(Lcom/anagh/openliquid/cropper/CropImageActivity;)V

    .line 137
    .line 138
    .line 139
    :cond_6
    :goto_2
    const p1, 0x7f0a0301

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 147
    .line 148
    .line 149
    invoke-static {p0}, Lcom/bumptech/glide/d;->F(Landroid/content/Context;)Z

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    const v1, 0x7f0a0367

    .line 154
    .line 155
    .line 156
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    xor-int/lit8 v2, v0, 0x1

    .line 161
    .line 162
    invoke-virtual {p0, v1, v2}, Lcom/anagh/openliquid/activity/BaseActivity;->H(Landroid/view/View;Z)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/activity/BaseActivity;->I(Z)V

    .line 166
    .line 167
    .line 168
    if-eqz v1, :cond_8

    .line 169
    .line 170
    if-eqz v0, :cond_7

    .line 171
    .line 172
    const v2, 0x7f06001e

    .line 173
    .line 174
    .line 175
    goto :goto_3

    .line 176
    :cond_7
    const v2, 0x7f06001d

    .line 177
    .line 178
    .line 179
    :goto_3
    invoke-static {p0, v2}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    invoke-virtual {v1, v2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 184
    .line 185
    .line 186
    :cond_8
    instance-of v1, p1, Landroid/widget/TextView;

    .line 187
    .line 188
    if-eqz v1, :cond_a

    .line 189
    .line 190
    check-cast p1, Landroid/widget/TextView;

    .line 191
    .line 192
    if-eqz v0, :cond_9

    .line 193
    .line 194
    const v0, 0x7f0602c2

    .line 195
    .line 196
    .line 197
    goto :goto_4

    .line 198
    :cond_9
    const v0, 0x7f0602c3

    .line 199
    .line 200
    .line 201
    :goto_4
    invoke-static {p0, v0}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 206
    .line 207
    .line 208
    :cond_a
    return-void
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

.method public final onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/FragmentActivity;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    .line 2
    .line 3
    .line 4
    const/16 p2, 0xc9

    .line 5
    .line 6
    if-ne p1, p2, :cond_1

    .line 7
    .line 8
    iget-object p2, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->L:Landroid/net/Uri;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    array-length v1, p3

    .line 14
    if-lez v1, :cond_0

    .line 15
    .line 16
    aget p3, p3, v0

    .line 17
    .line 18
    if-nez p3, :cond_0

    .line 19
    .line 20
    iget-object p3, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->K:Lcom/anagh/openliquid/cropper/CropImageView;

    .line 21
    .line 22
    invoke-virtual {p3, p2}, Lcom/anagh/openliquid/cropper/CropImageView;->setImageUriAsync(Landroid/net/Uri;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const p2, 0x7f12008c

    .line 27
    .line 28
    .line 29
    const/4 p3, 0x1

    .line 30
    invoke-static {p0, p2, p3}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {p2}, Landroid/widget/Toast;->show()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setResult(I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 41
    .line 42
    .line 43
    :cond_1
    :goto_0
    const/16 p2, 0x7db

    .line 44
    .line 45
    if-ne p1, p2, :cond_2

    .line 46
    .line 47
    invoke-static {p0}, Landroid/support/v4/media/session/i;->L(Lcom/anagh/openliquid/cropper/CropImageActivity;)V

    .line 48
    .line 49
    .line 50
    :cond_2
    return-void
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
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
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
    .line 109
    .line 110
    .line 111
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
.end method

.method public final onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->K:Lcom/anagh/openliquid/cropper/CropImageView;

    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/anagh/openliquid/cropper/CropImageView;->setOnSetImageUriCompleteListener(LG3/q;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->K:Lcom/anagh/openliquid/cropper/CropImageView;

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Lcom/anagh/openliquid/cropper/CropImageView;->setOnCropImageCompleteListener(LG3/m;)V

    .line 12
    .line 13
    .line 14
    return-void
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
.end method

.method public final onStop()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->K:Lcom/anagh/openliquid/cropper/CropImageView;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/cropper/CropImageView;->setOnSetImageUriCompleteListener(LG3/q;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/anagh/openliquid/cropper/CropImageActivity;->K:Lcom/anagh/openliquid/cropper/CropImageView;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/cropper/CropImageView;->setOnCropImageCompleteListener(LG3/m;)V

    .line 13
    .line 14
    .line 15
    return-void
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
.end method
