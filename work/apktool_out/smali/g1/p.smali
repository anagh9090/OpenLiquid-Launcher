.class public final Lg1/p;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final f:LX0/h;

.field public static final g:LX0/h;

.field public static final h:LX0/h;

.field public static final i:LX0/h;

.field public static final j:Ljava/util/Set;

.field public static final k:Lcom/bumptech/glide/manager/d;

.field public static final l:Ljava/util/ArrayDeque;


# instance fields
.field public final a:La1/a;

.field public final b:Landroid/util/DisplayMetrics;

.field public final c:La1/f;

.field public final d:Ljava/util/ArrayList;

.field public final e:Lg1/v;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget-object v0, LX0/a;->m:LX0/a;

    .line 2
    .line 3
    const-string v1, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat"

    .line 4
    .line 5
    invoke-static {v0, v1}, LX0/h;->a(Ljava/lang/Object;Ljava/lang/String;)LX0/h;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lg1/p;->f:LX0/h;

    .line 10
    .line 11
    new-instance v0, LX0/h;

    .line 12
    .line 13
    sget-object v1, LX0/h;->e:LT1/j;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    const-string v3, "com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace"

    .line 17
    .line 18
    invoke-direct {v0, v3, v2, v1}, LX0/h;-><init>(Ljava/lang/String;Ljava/lang/Object;LX0/g;)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lg1/p;->g:LX0/h;

    .line 22
    .line 23
    sget-object v0, Lg1/n;->b:Lg1/n;

    .line 24
    .line 25
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 26
    .line 27
    const-string v1, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize"

    .line 28
    .line 29
    invoke-static {v0, v1}, LX0/h;->a(Ljava/lang/Object;Ljava/lang/String;)LX0/h;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    sput-object v1, Lg1/p;->h:LX0/h;

    .line 34
    .line 35
    const-string v1, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode"

    .line 36
    .line 37
    invoke-static {v0, v1}, LX0/h;->a(Ljava/lang/Object;Ljava/lang/String;)LX0/h;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lg1/p;->i:LX0/h;

    .line 42
    .line 43
    new-instance v0, Ljava/util/HashSet;

    .line 44
    .line 45
    const-string v1, "image/vnd.wap.wbmp"

    .line 46
    .line 47
    const-string v2, "image/x-ico"

    .line 48
    .line 49
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 58
    .line 59
    .line 60
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    sput-object v0, Lg1/p;->j:Ljava/util/Set;

    .line 65
    .line 66
    new-instance v0, Lcom/bumptech/glide/manager/d;

    .line 67
    .line 68
    const/16 v1, 0xa

    .line 69
    .line 70
    invoke-direct {v0, v1}, Lcom/bumptech/glide/manager/d;-><init>(I)V

    .line 71
    .line 72
    .line 73
    sput-object v0, Lg1/p;->k:Lcom/bumptech/glide/manager/d;

    .line 74
    .line 75
    sget-object v0, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->JPEG:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 76
    .line 77
    sget-object v1, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->PNG_A:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 78
    .line 79
    sget-object v2, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->PNG:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 80
    .line 81
    invoke-static {v0, v1, v2}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;Ljava/lang/Enum;Ljava/lang/Enum;)Ljava/util/EnumSet;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 86
    .line 87
    .line 88
    sget-object v0, Ls1/m;->a:[C

    .line 89
    .line 90
    new-instance v0, Ljava/util/ArrayDeque;

    .line 91
    .line 92
    const/4 v1, 0x0

    .line 93
    invoke-direct {v0, v1}, Ljava/util/ArrayDeque;-><init>(I)V

    .line 94
    .line 95
    .line 96
    sput-object v0, Lg1/p;->l:Ljava/util/ArrayDeque;

    .line 97
    .line 98
    return-void
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method

.method public constructor <init>(Ljava/util/ArrayList;Landroid/util/DisplayMetrics;La1/a;La1/f;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lg1/v;->a()Lg1/v;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lg1/p;->e:Lg1/v;

    .line 9
    .line 10
    iput-object p1, p0, Lg1/p;->d:Ljava/util/ArrayList;

    .line 11
    .line 12
    const-string p1, "Argument must not be null"

    .line 13
    .line 14
    invoke-static {p2, p1}, Ls1/f;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iput-object p2, p0, Lg1/p;->b:Landroid/util/DisplayMetrics;

    .line 18
    .line 19
    invoke-static {p3, p1}, Ls1/f;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iput-object p3, p0, Lg1/p;->a:La1/a;

    .line 23
    .line 24
    invoke-static {p4, p1}, Ls1/f;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iput-object p4, p0, Lg1/p;->c:La1/f;

    .line 28
    .line 29
    return-void
    .line 30
    .line 31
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
.end method

.method public static c(Lg2/e;Landroid/graphics/BitmapFactory$Options;Lg1/o;La1/a;)Landroid/graphics/Bitmap;
    .locals 8

    .line 1
    iget-boolean v0, p1, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p2}, Lg1/o;->y()V

    .line 6
    .line 7
    .line 8
    iget v0, p0, Lg2/e;->k:I

    .line 9
    .line 10
    packed-switch v0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :pswitch_0
    iget-object v0, p0, Lg2/e;->l:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lcom/bumptech/glide/load/data/i;

    .line 17
    .line 18
    iget-object v0, v0, Lcom/bumptech/glide/load/data/i;->l:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lg1/w;

    .line 21
    .line 22
    monitor-enter v0

    .line 23
    :try_start_0
    iget-object v1, v0, Lg1/w;->k:[B

    .line 24
    .line 25
    array-length v1, v1

    .line 26
    iput v1, v0, Lg1/w;->m:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    monitor-exit v0

    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p0

    .line 31
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    throw p0

    .line 33
    :cond_0
    :goto_0
    :pswitch_1
    iget v0, p1, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 34
    .line 35
    iget v1, p1, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 36
    .line 37
    iget-object v2, p1, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    .line 38
    .line 39
    sget-object v3, Lg1/y;->b:Ljava/util/concurrent/locks/Lock;

    .line 40
    .line 41
    invoke-interface {v3}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 42
    .line 43
    .line 44
    :try_start_2
    invoke-virtual {p0, p1}, Lg2/e;->n(Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 45
    .line 46
    .line 47
    move-result-object p0
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 48
    invoke-interface {v3}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 49
    .line 50
    .line 51
    return-object p0

    .line 52
    :catch_0
    move-exception v3

    .line 53
    :try_start_3
    new-instance v4, Ljava/io/IOException;

    .line 54
    .line 55
    const-string v5, "Exception decoding bitmap, outWidth: "

    .line 56
    .line 57
    const-string v6, ", outHeight: "

    .line 58
    .line 59
    const-string v7, ", outMimeType: "

    .line 60
    .line 61
    invoke-static {v5, v0, v6, v1, v7}, Lcom/google/android/gms/internal/ads/Up;->r(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string v1, ", inBitmap: "

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    iget-object v1, p1, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 74
    .line 75
    invoke-static {v1}, Lg1/p;->d(Landroid/graphics/Bitmap;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-direct {v4, v0, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    const-string v0, "Downsampler"

    .line 90
    .line 91
    const/4 v1, 0x3

    .line 92
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 93
    .line 94
    .line 95
    iget-object v0, p1, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 96
    .line 97
    if-eqz v0, :cond_1

    .line 98
    .line 99
    :try_start_4
    invoke-interface {p3, v0}, La1/a;->c(Landroid/graphics/Bitmap;)V

    .line 100
    .line 101
    .line 102
    const/4 v0, 0x0

    .line 103
    iput-object v0, p1, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 104
    .line 105
    invoke-static {p0, p1, p2, p3}, Lg1/p;->c(Lg2/e;Landroid/graphics/BitmapFactory$Options;Lg1/o;La1/a;)Landroid/graphics/Bitmap;

    .line 106
    .line 107
    .line 108
    move-result-object p0
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 109
    sget-object p1, Lg1/y;->b:Ljava/util/concurrent/locks/Lock;

    .line 110
    .line 111
    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 112
    .line 113
    .line 114
    return-object p0

    .line 115
    :catch_1
    :try_start_5
    throw v4

    .line 116
    :cond_1
    throw v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 117
    :catchall_1
    move-exception p0

    .line 118
    sget-object p1, Lg1/y;->b:Ljava/util/concurrent/locks/Lock;

    .line 119
    .line 120
    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 121
    .line 122
    .line 123
    throw p0

    .line 124
    nop

    .line 125
    :pswitch_data_0
    .packed-switch 0x17
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
.end method

.method public static d(Landroid/graphics/Bitmap;)Ljava/lang/String;
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v1, " ("

    .line 8
    .line 9
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getAllocationByteCount()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v1, ")"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v1, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    const-string v2, "["

    .line 31
    .line 32
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v2, "x"

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v2, "] "

    .line 55
    .line 56
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0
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
.end method

.method public static e(Landroid/graphics/BitmapFactory$Options;)V
    .locals 1

    .line 1
    invoke-static {p0}, Lg1/p;->f(Landroid/graphics/BitmapFactory$Options;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lg1/p;->l:Ljava/util/ArrayDeque;

    .line 5
    .line 6
    monitor-enter v0

    .line 7
    :try_start_0
    invoke-virtual {v0, p0}, Ljava/util/ArrayDeque;->offer(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    monitor-exit v0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p0

    .line 13
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    throw p0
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public static f(Landroid/graphics/BitmapFactory$Options;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroid/graphics/BitmapFactory$Options;->inTempStorage:[B

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iput-boolean v1, p0, Landroid/graphics/BitmapFactory$Options;->inDither:Z

    .line 6
    .line 7
    iput-boolean v1, p0, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    iput v2, p0, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 11
    .line 12
    iput-object v0, p0, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 13
    .line 14
    iput-boolean v1, p0, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 15
    .line 16
    iput v1, p0, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 17
    .line 18
    iput v1, p0, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 19
    .line 20
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 21
    .line 22
    const/16 v4, 0x1a

    .line 23
    .line 24
    if-lt v3, v4, :cond_0

    .line 25
    .line 26
    invoke-static {p0}, Lf1/a;->s(Landroid/graphics/BitmapFactory$Options;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p0}, Lf1/a;->C(Landroid/graphics/BitmapFactory$Options;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p0}, Lf1/a;->D(Landroid/graphics/BitmapFactory$Options;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    iput v1, p0, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 36
    .line 37
    iput v1, p0, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 38
    .line 39
    iput-object v0, p0, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    .line 40
    .line 41
    iput-object v0, p0, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 42
    .line 43
    iput-boolean v2, p0, Landroid/graphics/BitmapFactory$Options;->inMutable:Z

    .line 44
    .line 45
    return-void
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
.end method


# virtual methods
.method public final a(Lg2/e;IILX0/i;Lg1/o;)Lg1/d;
    .locals 13

    .line 1
    move-object/from16 v0, p4

    .line 2
    .line 3
    iget-object v2, p0, Lg1/p;->c:La1/f;

    .line 4
    .line 5
    const/high16 v3, 0x10000

    .line 6
    .line 7
    const-class v4, [B

    .line 8
    .line 9
    invoke-virtual {v2, v3, v4}, La1/f;->d(ILjava/lang/Class;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    move-object v12, v2

    .line 14
    check-cast v12, [B

    .line 15
    .line 16
    const-class v2, Lg1/p;

    .line 17
    .line 18
    monitor-enter v2

    .line 19
    :try_start_0
    sget-object v3, Lg1/p;->l:Ljava/util/ArrayDeque;

    .line 20
    .line 21
    monitor-enter v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    :try_start_1
    invoke-virtual {v3}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    check-cast v4, Landroid/graphics/BitmapFactory$Options;

    .line 27
    .line 28
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 29
    if-nez v4, :cond_0

    .line 30
    .line 31
    :try_start_2
    new-instance v4, Landroid/graphics/BitmapFactory$Options;

    .line 32
    .line 33
    invoke-direct {v4}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-static {v4}, Lg1/p;->f(Landroid/graphics/BitmapFactory$Options;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 37
    .line 38
    .line 39
    :cond_0
    move-object v3, v4

    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    goto :goto_3

    .line 43
    :goto_0
    monitor-exit v2

    .line 44
    iput-object v12, v3, Landroid/graphics/BitmapFactory$Options;->inTempStorage:[B

    .line 45
    .line 46
    sget-object v2, Lg1/p;->f:LX0/h;

    .line 47
    .line 48
    invoke-virtual {v0, v2}, LX0/i;->c(LX0/h;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    move-object v5, v2

    .line 53
    check-cast v5, LX0/a;

    .line 54
    .line 55
    sget-object v2, Lg1/p;->g:LX0/h;

    .line 56
    .line 57
    invoke-virtual {v0, v2}, LX0/i;->c(LX0/h;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    move-object v6, v2

    .line 62
    check-cast v6, LX0/j;

    .line 63
    .line 64
    sget-object v2, Lg1/n;->h:LX0/h;

    .line 65
    .line 66
    invoke-virtual {v0, v2}, LX0/i;->c(LX0/h;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    move-object v4, v2

    .line 71
    check-cast v4, Lg1/n;

    .line 72
    .line 73
    sget-object v2, Lg1/p;->h:LX0/h;

    .line 74
    .line 75
    invoke-virtual {v0, v2}, LX0/i;->c(LX0/h;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    check-cast v2, Ljava/lang/Boolean;

    .line 80
    .line 81
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 82
    .line 83
    .line 84
    move-result v10

    .line 85
    sget-object v2, Lg1/p;->i:LX0/h;

    .line 86
    .line 87
    invoke-virtual {v0, v2}, LX0/i;->c(LX0/h;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    if-eqz v7, :cond_1

    .line 92
    .line 93
    invoke-virtual {v0, v2}, LX0/i;->c(LX0/h;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    check-cast v0, Ljava/lang/Boolean;

    .line 98
    .line 99
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_1

    .line 104
    .line 105
    const/4 v0, 0x1

    .line 106
    const/4 v7, 0x1

    .line 107
    :goto_1
    move-object v1, p0

    .line 108
    move-object v2, p1

    .line 109
    move v8, p2

    .line 110
    move/from16 v9, p3

    .line 111
    .line 112
    move-object/from16 v11, p5

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_1
    const/4 v0, 0x0

    .line 116
    const/4 v7, 0x0

    .line 117
    goto :goto_1

    .line 118
    :goto_2
    :try_start_3
    invoke-virtual/range {v1 .. v11}, Lg1/p;->b(Lg2/e;Landroid/graphics/BitmapFactory$Options;Lg1/n;LX0/a;LX0/j;ZIIZLg1/o;)Landroid/graphics/Bitmap;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    iget-object v2, p0, Lg1/p;->a:La1/a;

    .line 123
    .line 124
    invoke-static {v2, v0}, Lg1/d;->b(La1/a;Landroid/graphics/Bitmap;)Lg1/d;

    .line 125
    .line 126
    .line 127
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 128
    invoke-static {v3}, Lg1/p;->e(Landroid/graphics/BitmapFactory$Options;)V

    .line 129
    .line 130
    .line 131
    iget-object v2, p0, Lg1/p;->c:La1/f;

    .line 132
    .line 133
    invoke-virtual {v2, v12}, La1/f;->h(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    return-object v0

    .line 137
    :catchall_1
    move-exception v0

    .line 138
    invoke-static {v3}, Lg1/p;->e(Landroid/graphics/BitmapFactory$Options;)V

    .line 139
    .line 140
    .line 141
    iget-object v2, p0, Lg1/p;->c:La1/f;

    .line 142
    .line 143
    invoke-virtual {v2, v12}, La1/f;->h(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    throw v0

    .line 147
    :catchall_2
    move-exception v0

    .line 148
    :try_start_4
    monitor-exit v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 149
    :try_start_5
    throw v0

    .line 150
    :goto_3
    monitor-exit v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 151
    throw v0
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
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
.end method

.method public final b(Lg2/e;Landroid/graphics/BitmapFactory$Options;Lg1/n;LX0/a;LX0/j;ZIIZLg1/o;)Landroid/graphics/Bitmap;
    .locals 31

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v5, p10

    .line 10
    .line 11
    const/4 v7, -0x1

    .line 12
    const/4 v8, 0x0

    .line 13
    const/4 v9, 0x1

    .line 14
    sget v10, Ls1/h;->a:I

    .line 15
    .line 16
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 17
    .line 18
    .line 19
    iput-boolean v9, v2, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 20
    .line 21
    iget-object v10, v1, Lg1/p;->a:La1/a;

    .line 22
    .line 23
    invoke-static {v0, v2, v5, v10}, Lg1/p;->c(Lg2/e;Landroid/graphics/BitmapFactory$Options;Lg1/o;La1/a;)Landroid/graphics/Bitmap;

    .line 24
    .line 25
    .line 26
    iput-boolean v8, v2, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 27
    .line 28
    iget v11, v2, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 29
    .line 30
    iget v12, v2, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 31
    .line 32
    filled-new-array {v11, v12}, [I

    .line 33
    .line 34
    .line 35
    move-result-object v11

    .line 36
    aget v12, v11, v8

    .line 37
    .line 38
    aget v11, v11, v9

    .line 39
    .line 40
    if-eq v12, v7, :cond_1

    .line 41
    .line 42
    if-ne v11, v7, :cond_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    move/from16 v13, p6

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    :goto_0
    const/4 v13, 0x0

    .line 49
    :goto_1
    iget v14, v0, Lg2/e;->k:I

    .line 50
    .line 51
    packed-switch v14, :pswitch_data_0

    .line 52
    .line 53
    .line 54
    iget-object v14, v0, Lg2/e;->n:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v14, Lcom/bumptech/glide/load/data/i;

    .line 57
    .line 58
    iget-object v15, v0, Lg2/e;->l:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v15, La1/f;

    .line 61
    .line 62
    iget-object v6, v0, Lg2/e;->m:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v6, Ljava/util/ArrayList;

    .line 65
    .line 66
    const/16 v16, 0x1

    .line 67
    .line 68
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 69
    .line 70
    .line 71
    move-result v9

    .line 72
    :goto_2
    if-ge v8, v9, :cond_4

    .line 73
    .line 74
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v18

    .line 78
    move-object/from16 v7, v18

    .line 79
    .line 80
    check-cast v7, LX0/e;

    .line 81
    .line 82
    move-object/from16 p6, v6

    .line 83
    .line 84
    :try_start_0
    new-instance v6, Lg1/w;

    .line 85
    .line 86
    move/from16 v18, v8

    .line 87
    .line 88
    new-instance v8, Ljava/io/FileInputStream;

    .line 89
    .line 90
    invoke-virtual {v14}, Lcom/bumptech/glide/load/data/i;->e()Landroid/os/ParcelFileDescriptor;

    .line 91
    .line 92
    .line 93
    move-result-object v20

    .line 94
    move/from16 v21, v9

    .line 95
    .line 96
    invoke-virtual/range {v20 .. v20}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 97
    .line 98
    .line 99
    move-result-object v9

    .line 100
    invoke-direct {v8, v9}, Ljava/io/FileInputStream;-><init>(Ljava/io/FileDescriptor;)V

    .line 101
    .line 102
    .line 103
    invoke-direct {v6, v8, v15}, Lg1/w;-><init>(Ljava/io/InputStream;La1/f;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 104
    .line 105
    .line 106
    :try_start_1
    invoke-interface {v7, v6, v15}, LX0/e;->d(Ljava/io/InputStream;La1/f;)I

    .line 107
    .line 108
    .line 109
    move-result v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 110
    invoke-virtual {v6}, Lg1/w;->c()V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v14}, Lcom/bumptech/glide/load/data/i;->e()Landroid/os/ParcelFileDescriptor;

    .line 114
    .line 115
    .line 116
    const/4 v6, -0x1

    .line 117
    if-eq v7, v6, :cond_2

    .line 118
    .line 119
    goto/16 :goto_6

    .line 120
    .line 121
    :cond_2
    add-int/lit8 v8, v18, 0x1

    .line 122
    .line 123
    move-object/from16 v6, p6

    .line 124
    .line 125
    move/from16 v9, v21

    .line 126
    .line 127
    const/4 v7, -0x1

    .line 128
    goto :goto_2

    .line 129
    :catchall_0
    move-exception v0

    .line 130
    goto :goto_3

    .line 131
    :catchall_1
    move-exception v0

    .line 132
    const/4 v6, 0x0

    .line 133
    :goto_3
    if-eqz v6, :cond_3

    .line 134
    .line 135
    invoke-virtual {v6}, Lg1/w;->c()V

    .line 136
    .line 137
    .line 138
    :cond_3
    invoke-virtual {v14}, Lcom/bumptech/glide/load/data/i;->e()Landroid/os/ParcelFileDescriptor;

    .line 139
    .line 140
    .line 141
    throw v0

    .line 142
    :cond_4
    :goto_4
    const/4 v7, -0x1

    .line 143
    goto :goto_6

    .line 144
    :pswitch_0
    const/16 v16, 0x1

    .line 145
    .line 146
    iget-object v6, v0, Lg2/e;->l:Ljava/lang/Object;

    .line 147
    .line 148
    check-cast v6, Lcom/bumptech/glide/load/data/i;

    .line 149
    .line 150
    iget-object v6, v6, Lcom/bumptech/glide/load/data/i;->l:Ljava/lang/Object;

    .line 151
    .line 152
    check-cast v6, Lg1/w;

    .line 153
    .line 154
    invoke-virtual {v6}, Lg1/w;->reset()V

    .line 155
    .line 156
    .line 157
    iget-object v7, v0, Lg2/e;->n:Ljava/lang/Object;

    .line 158
    .line 159
    check-cast v7, Ljava/util/ArrayList;

    .line 160
    .line 161
    iget-object v8, v0, Lg2/e;->m:Ljava/lang/Object;

    .line 162
    .line 163
    check-cast v8, La1/f;

    .line 164
    .line 165
    invoke-static {v7, v6, v8}, Le2/e;->u(Ljava/util/ArrayList;Ljava/io/InputStream;La1/f;)I

    .line 166
    .line 167
    .line 168
    move-result v7

    .line 169
    goto :goto_6

    .line 170
    :pswitch_1
    const/16 v16, 0x1

    .line 171
    .line 172
    iget-object v6, v0, Lg2/e;->l:Ljava/lang/Object;

    .line 173
    .line 174
    check-cast v6, Ljava/nio/ByteBuffer;

    .line 175
    .line 176
    invoke-static {v6}, Ls1/b;->c(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 177
    .line 178
    .line 179
    move-result-object v6

    .line 180
    iget-object v7, v0, Lg2/e;->n:Ljava/lang/Object;

    .line 181
    .line 182
    check-cast v7, La1/f;

    .line 183
    .line 184
    if-nez v6, :cond_5

    .line 185
    .line 186
    goto :goto_4

    .line 187
    :cond_5
    iget-object v8, v0, Lg2/e;->m:Ljava/lang/Object;

    .line 188
    .line 189
    check-cast v8, Ljava/util/ArrayList;

    .line 190
    .line 191
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 192
    .line 193
    .line 194
    move-result v9

    .line 195
    const/4 v14, 0x0

    .line 196
    :goto_5
    if-ge v14, v9, :cond_4

    .line 197
    .line 198
    invoke-virtual {v8, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v15

    .line 202
    check-cast v15, LX0/e;

    .line 203
    .line 204
    :try_start_2
    invoke-interface {v15, v6, v7}, LX0/e;->b(Ljava/nio/ByteBuffer;La1/f;)I

    .line 205
    .line 206
    .line 207
    move-result v15
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 208
    move-object/from16 p6, v7

    .line 209
    .line 210
    const/4 v7, 0x0

    .line 211
    invoke-virtual {v6, v7}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 212
    .line 213
    .line 214
    move-result-object v17

    .line 215
    check-cast v17, Ljava/nio/ByteBuffer;

    .line 216
    .line 217
    const/4 v7, -0x1

    .line 218
    if-eq v15, v7, :cond_6

    .line 219
    .line 220
    move v7, v15

    .line 221
    goto :goto_6

    .line 222
    :cond_6
    add-int/lit8 v14, v14, 0x1

    .line 223
    .line 224
    move-object/from16 v7, p6

    .line 225
    .line 226
    goto :goto_5

    .line 227
    :catchall_2
    move-exception v0

    .line 228
    const/4 v7, 0x0

    .line 229
    invoke-virtual {v6, v7}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 230
    .line 231
    .line 232
    move-result-object v2

    .line 233
    check-cast v2, Ljava/nio/ByteBuffer;

    .line 234
    .line 235
    throw v0

    .line 236
    :goto_6
    const/16 v6, 0x5a

    .line 237
    .line 238
    packed-switch v7, :pswitch_data_1

    .line 239
    .line 240
    .line 241
    const/4 v9, 0x0

    .line 242
    goto :goto_7

    .line 243
    :pswitch_2
    const/16 v9, 0x10e

    .line 244
    .line 245
    goto :goto_7

    .line 246
    :pswitch_3
    const/16 v9, 0x5a

    .line 247
    .line 248
    goto :goto_7

    .line 249
    :pswitch_4
    const/16 v9, 0xb4

    .line 250
    .line 251
    :goto_7
    packed-switch v7, :pswitch_data_2

    .line 252
    .line 253
    .line 254
    const/4 v14, 0x0

    .line 255
    goto :goto_8

    .line 256
    :pswitch_5
    const/4 v14, 0x1

    .line 257
    :goto_8
    const/high16 v15, -0x80000000

    .line 258
    .line 259
    move/from16 v8, p7

    .line 260
    .line 261
    if-ne v8, v15, :cond_9

    .line 262
    .line 263
    const/16 v8, 0x10e

    .line 264
    .line 265
    if-eq v9, v6, :cond_8

    .line 266
    .line 267
    if-ne v9, v8, :cond_7

    .line 268
    .line 269
    goto :goto_a

    .line 270
    :cond_7
    move/from16 v18, v7

    .line 271
    .line 272
    move v8, v12

    .line 273
    :goto_9
    move/from16 v7, p8

    .line 274
    .line 275
    goto :goto_b

    .line 276
    :cond_8
    :goto_a
    move/from16 v18, v7

    .line 277
    .line 278
    move v8, v11

    .line 279
    goto :goto_9

    .line 280
    :cond_9
    move/from16 v18, v7

    .line 281
    .line 282
    goto :goto_9

    .line 283
    :goto_b
    if-ne v7, v15, :cond_c

    .line 284
    .line 285
    if-eq v9, v6, :cond_b

    .line 286
    .line 287
    const/16 v7, 0x10e

    .line 288
    .line 289
    if-ne v9, v7, :cond_a

    .line 290
    .line 291
    goto :goto_c

    .line 292
    :cond_a
    move v7, v11

    .line 293
    goto :goto_d

    .line 294
    :cond_b
    :goto_c
    move v7, v12

    .line 295
    :cond_c
    :goto_d
    invoke-virtual {v0}, Lg2/e;->x()Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 296
    .line 297
    .line 298
    move-result-object v15

    .line 299
    const/16 p8, 0x0

    .line 300
    .line 301
    const/high16 v21, 0x3f800000    # 1.0f

    .line 302
    .line 303
    const-string v6, "Downsampler"

    .line 304
    .line 305
    if-lez v12, :cond_d

    .line 306
    .line 307
    if-gtz v11, :cond_e

    .line 308
    .line 309
    :cond_d
    move v4, v11

    .line 310
    move v3, v12

    .line 311
    move/from16 v19, v13

    .line 312
    .line 313
    move/from16 v22, v14

    .line 314
    .line 315
    const/4 v1, 0x3

    .line 316
    goto/16 :goto_1b

    .line 317
    .line 318
    :cond_e
    const/16 v4, 0x5a

    .line 319
    .line 320
    if-eq v9, v4, :cond_10

    .line 321
    .line 322
    const/16 v4, 0x10e

    .line 323
    .line 324
    if-ne v9, v4, :cond_f

    .line 325
    .line 326
    goto :goto_f

    .line 327
    :cond_f
    move v9, v11

    .line 328
    move v4, v12

    .line 329
    :goto_e
    move/from16 v19, v13

    .line 330
    .line 331
    goto :goto_10

    .line 332
    :cond_10
    :goto_f
    move v4, v11

    .line 333
    move v9, v12

    .line 334
    goto :goto_e

    .line 335
    :goto_10
    invoke-virtual {v3, v4, v9, v8, v7}, Lg1/n;->b(IIII)F

    .line 336
    .line 337
    .line 338
    move-result v13

    .line 339
    cmpg-float v22, v13, p8

    .line 340
    .line 341
    if-lez v22, :cond_21

    .line 342
    .line 343
    move/from16 v22, v14

    .line 344
    .line 345
    invoke-virtual {v3, v4, v9, v8, v7}, Lg1/n;->a(IIII)I

    .line 346
    .line 347
    .line 348
    move-result v14

    .line 349
    if-eqz v14, :cond_20

    .line 350
    .line 351
    int-to-float v1, v4

    .line 352
    move/from16 p6, v1

    .line 353
    .line 354
    mul-float v1, v13, p6

    .line 355
    .line 356
    move/from16 v24, v11

    .line 357
    .line 358
    move/from16 v23, v12

    .line 359
    .line 360
    float-to-double v11, v1

    .line 361
    const-wide/high16 v25, 0x3fe0000000000000L    # 0.5

    .line 362
    .line 363
    add-double v11, v11, v25

    .line 364
    .line 365
    double-to-int v1, v11

    .line 366
    int-to-float v11, v9

    .line 367
    mul-float v12, v13, v11

    .line 368
    .line 369
    move/from16 v27, v11

    .line 370
    .line 371
    float-to-double v11, v12

    .line 372
    add-double v11, v11, v25

    .line 373
    .line 374
    double-to-int v11, v11

    .line 375
    div-int v1, v4, v1

    .line 376
    .line 377
    div-int v11, v9, v11

    .line 378
    .line 379
    const/4 v12, 0x1

    .line 380
    if-ne v14, v12, :cond_11

    .line 381
    .line 382
    invoke-static {v1, v11}, Ljava/lang/Math;->max(II)I

    .line 383
    .line 384
    .line 385
    move-result v1

    .line 386
    goto :goto_11

    .line 387
    :cond_11
    invoke-static {v1, v11}, Ljava/lang/Math;->min(II)I

    .line 388
    .line 389
    .line 390
    move-result v1

    .line 391
    :goto_11
    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 392
    .line 393
    const/16 v12, 0x17

    .line 394
    .line 395
    if-gt v11, v12, :cond_12

    .line 396
    .line 397
    sget-object v12, Lg1/p;->j:Ljava/util/Set;

    .line 398
    .line 399
    move/from16 v28, v1

    .line 400
    .line 401
    iget-object v1, v2, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    .line 402
    .line 403
    invoke-interface {v12, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 404
    .line 405
    .line 406
    move-result v1

    .line 407
    if-eqz v1, :cond_13

    .line 408
    .line 409
    const/4 v1, 0x1

    .line 410
    goto :goto_12

    .line 411
    :cond_12
    move/from16 v28, v1

    .line 412
    .line 413
    :cond_13
    invoke-static/range {v28 .. v28}, Ljava/lang/Integer;->highestOneBit(I)I

    .line 414
    .line 415
    .line 416
    move-result v1

    .line 417
    const/4 v12, 0x1

    .line 418
    invoke-static {v12, v1}, Ljava/lang/Math;->max(II)I

    .line 419
    .line 420
    .line 421
    move-result v1

    .line 422
    if-ne v14, v12, :cond_14

    .line 423
    .line 424
    int-to-float v14, v1

    .line 425
    div-float v13, v21, v13

    .line 426
    .line 427
    cmpg-float v13, v14, v13

    .line 428
    .line 429
    if-gez v13, :cond_14

    .line 430
    .line 431
    shl-int/2addr v1, v12

    .line 432
    :cond_14
    :goto_12
    iput v1, v2, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 433
    .line 434
    sget-object v12, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->JPEG:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 435
    .line 436
    if-ne v15, v12, :cond_15

    .line 437
    .line 438
    const/16 v4, 0x8

    .line 439
    .line 440
    invoke-static {v1, v4}, Ljava/lang/Math;->min(II)I

    .line 441
    .line 442
    .line 443
    move-result v9

    .line 444
    int-to-float v9, v9

    .line 445
    div-float v11, p6, v9

    .line 446
    .line 447
    float-to-double v11, v11

    .line 448
    invoke-static {v11, v12}, Ljava/lang/Math;->ceil(D)D

    .line 449
    .line 450
    .line 451
    move-result-wide v11

    .line 452
    double-to-int v11, v11

    .line 453
    div-float v9, v27, v9

    .line 454
    .line 455
    float-to-double v12, v9

    .line 456
    invoke-static {v12, v13}, Ljava/lang/Math;->ceil(D)D

    .line 457
    .line 458
    .line 459
    move-result-wide v12

    .line 460
    double-to-int v9, v12

    .line 461
    div-int/2addr v1, v4

    .line 462
    if-lez v1, :cond_1c

    .line 463
    .line 464
    div-int/2addr v11, v1

    .line 465
    div-int/2addr v9, v1

    .line 466
    goto :goto_16

    .line 467
    :cond_15
    sget-object v12, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->PNG:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 468
    .line 469
    if-eq v15, v12, :cond_1b

    .line 470
    .line 471
    sget-object v12, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->PNG_A:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 472
    .line 473
    if-ne v15, v12, :cond_16

    .line 474
    .line 475
    goto :goto_15

    .line 476
    :cond_16
    invoke-virtual {v15}, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->isWebp()Z

    .line 477
    .line 478
    .line 479
    move-result v12

    .line 480
    if-eqz v12, :cond_18

    .line 481
    .line 482
    const/16 v4, 0x18

    .line 483
    .line 484
    if-lt v11, v4, :cond_17

    .line 485
    .line 486
    int-to-float v1, v1

    .line 487
    div-float v4, p6, v1

    .line 488
    .line 489
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 490
    .line 491
    .line 492
    move-result v11

    .line 493
    div-float v1, v27, v1

    .line 494
    .line 495
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 496
    .line 497
    .line 498
    move-result v9

    .line 499
    goto :goto_16

    .line 500
    :cond_17
    int-to-float v1, v1

    .line 501
    div-float v4, p6, v1

    .line 502
    .line 503
    float-to-double v11, v4

    .line 504
    invoke-static {v11, v12}, Ljava/lang/Math;->floor(D)D

    .line 505
    .line 506
    .line 507
    move-result-wide v11

    .line 508
    double-to-int v11, v11

    .line 509
    div-float v1, v27, v1

    .line 510
    .line 511
    float-to-double v12, v1

    .line 512
    invoke-static {v12, v13}, Ljava/lang/Math;->floor(D)D

    .line 513
    .line 514
    .line 515
    move-result-wide v12

    .line 516
    :goto_13
    double-to-int v9, v12

    .line 517
    goto :goto_16

    .line 518
    :cond_18
    rem-int v11, v4, v1

    .line 519
    .line 520
    if-nez v11, :cond_19

    .line 521
    .line 522
    rem-int v11, v9, v1

    .line 523
    .line 524
    if-eqz v11, :cond_1a

    .line 525
    .line 526
    :cond_19
    const/4 v12, 0x1

    .line 527
    goto :goto_14

    .line 528
    :cond_1a
    div-int v11, v4, v1

    .line 529
    .line 530
    div-int/2addr v9, v1

    .line 531
    goto :goto_16

    .line 532
    :goto_14
    iput-boolean v12, v2, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 533
    .line 534
    invoke-static {v0, v2, v5, v10}, Lg1/p;->c(Lg2/e;Landroid/graphics/BitmapFactory$Options;Lg1/o;La1/a;)Landroid/graphics/Bitmap;

    .line 535
    .line 536
    .line 537
    const/4 v1, 0x0

    .line 538
    iput-boolean v1, v2, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 539
    .line 540
    iget v4, v2, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 541
    .line 542
    iget v9, v2, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 543
    .line 544
    filled-new-array {v4, v9}, [I

    .line 545
    .line 546
    .line 547
    move-result-object v4

    .line 548
    aget v11, v4, v1

    .line 549
    .line 550
    aget v9, v4, v12

    .line 551
    .line 552
    goto :goto_16

    .line 553
    :cond_1b
    :goto_15
    int-to-float v1, v1

    .line 554
    div-float v4, p6, v1

    .line 555
    .line 556
    float-to-double v11, v4

    .line 557
    invoke-static {v11, v12}, Ljava/lang/Math;->floor(D)D

    .line 558
    .line 559
    .line 560
    move-result-wide v11

    .line 561
    double-to-int v11, v11

    .line 562
    div-float v1, v27, v1

    .line 563
    .line 564
    float-to-double v12, v1

    .line 565
    invoke-static {v12, v13}, Ljava/lang/Math;->floor(D)D

    .line 566
    .line 567
    .line 568
    move-result-wide v12

    .line 569
    goto :goto_13

    .line 570
    :cond_1c
    :goto_16
    invoke-virtual {v3, v11, v9, v8, v7}, Lg1/n;->b(IIII)F

    .line 571
    .line 572
    .line 573
    move-result v1

    .line 574
    float-to-double v3, v1

    .line 575
    const-wide/high16 v11, 0x3ff0000000000000L    # 1.0

    .line 576
    .line 577
    cmpg-double v1, v3, v11

    .line 578
    .line 579
    if-gtz v1, :cond_1d

    .line 580
    .line 581
    move-wide v13, v3

    .line 582
    goto :goto_17

    .line 583
    :cond_1d
    div-double v13, v11, v3

    .line 584
    .line 585
    :goto_17
    const-wide v27, 0x41dfffffffc00000L    # 2.147483647E9

    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    mul-double v13, v13, v27

    .line 591
    .line 592
    invoke-static {v13, v14}, Ljava/lang/Math;->round(D)J

    .line 593
    .line 594
    .line 595
    move-result-wide v13

    .line 596
    long-to-int v9, v13

    .line 597
    int-to-double v13, v9

    .line 598
    mul-double v13, v13, v3

    .line 599
    .line 600
    add-double v13, v13, v25

    .line 601
    .line 602
    double-to-int v13, v13

    .line 603
    int-to-float v14, v13

    .line 604
    int-to-float v9, v9

    .line 605
    div-float/2addr v14, v9

    .line 606
    float-to-double v14, v14

    .line 607
    div-double v14, v3, v14

    .line 608
    .line 609
    move-wide/from16 v29, v11

    .line 610
    .line 611
    int-to-double v11, v13

    .line 612
    mul-double v14, v14, v11

    .line 613
    .line 614
    add-double v14, v14, v25

    .line 615
    .line 616
    double-to-int v9, v14

    .line 617
    iput v9, v2, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 618
    .line 619
    if-gtz v1, :cond_1e

    .line 620
    .line 621
    goto :goto_18

    .line 622
    :cond_1e
    div-double v3, v29, v3

    .line 623
    .line 624
    :goto_18
    mul-double v3, v3, v27

    .line 625
    .line 626
    invoke-static {v3, v4}, Ljava/lang/Math;->round(D)J

    .line 627
    .line 628
    .line 629
    move-result-wide v3

    .line 630
    long-to-int v1, v3

    .line 631
    iput v1, v2, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 632
    .line 633
    iget v3, v2, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 634
    .line 635
    if-lez v3, :cond_1f

    .line 636
    .line 637
    if-lez v1, :cond_1f

    .line 638
    .line 639
    if-eq v3, v1, :cond_1f

    .line 640
    .line 641
    const/4 v12, 0x1

    .line 642
    iput-boolean v12, v2, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    .line 643
    .line 644
    :goto_19
    const/4 v1, 0x2

    .line 645
    goto :goto_1a

    .line 646
    :cond_1f
    const/4 v1, 0x0

    .line 647
    iput v1, v2, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 648
    .line 649
    iput v1, v2, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 650
    .line 651
    goto :goto_19

    .line 652
    :goto_1a
    invoke-static {v6, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 653
    .line 654
    .line 655
    move-object/from16 v1, p0

    .line 656
    .line 657
    move/from16 v3, v23

    .line 658
    .line 659
    move/from16 v4, v24

    .line 660
    .line 661
    goto :goto_1c

    .line 662
    :cond_20
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 663
    .line 664
    const-string v1, "Cannot round with null rounding"

    .line 665
    .line 666
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 667
    .line 668
    .line 669
    throw v0

    .line 670
    :cond_21
    move/from16 v24, v11

    .line 671
    .line 672
    move/from16 v23, v12

    .line 673
    .line 674
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 675
    .line 676
    new-instance v1, Ljava/lang/StringBuilder;

    .line 677
    .line 678
    const-string v2, "Cannot scale with factor: "

    .line 679
    .line 680
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 681
    .line 682
    .line 683
    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 684
    .line 685
    .line 686
    const-string v2, " from: "

    .line 687
    .line 688
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 689
    .line 690
    .line 691
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 692
    .line 693
    .line 694
    const-string v2, ", source: ["

    .line 695
    .line 696
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 697
    .line 698
    .line 699
    move/from16 v3, v23

    .line 700
    .line 701
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 702
    .line 703
    .line 704
    const-string v2, "x"

    .line 705
    .line 706
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 707
    .line 708
    .line 709
    move/from16 v4, v24

    .line 710
    .line 711
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 712
    .line 713
    .line 714
    const-string v3, "], target: ["

    .line 715
    .line 716
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 717
    .line 718
    .line 719
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 720
    .line 721
    .line 722
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 723
    .line 724
    .line 725
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 726
    .line 727
    .line 728
    const-string v2, "]"

    .line 729
    .line 730
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 731
    .line 732
    .line 733
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 734
    .line 735
    .line 736
    move-result-object v1

    .line 737
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 738
    .line 739
    .line 740
    throw v0

    .line 741
    :goto_1b
    invoke-static {v6, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 742
    .line 743
    .line 744
    move-result v9

    .line 745
    if-eqz v9, :cond_22

    .line 746
    .line 747
    invoke-static {v15}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 748
    .line 749
    .line 750
    :cond_22
    move-object/from16 v1, p0

    .line 751
    .line 752
    :goto_1c
    iget-object v9, v1, Lg1/p;->e:Lg1/v;

    .line 753
    .line 754
    move/from16 v11, v19

    .line 755
    .line 756
    move/from16 v12, v22

    .line 757
    .line 758
    invoke-virtual {v9, v8, v7, v11, v12}, Lg1/v;->c(IIZZ)Z

    .line 759
    .line 760
    .line 761
    move-result v9

    .line 762
    if-eqz v9, :cond_23

    .line 763
    .line 764
    invoke-static {}, LD/l;->g()Landroid/graphics/Bitmap$Config;

    .line 765
    .line 766
    .line 767
    move-result-object v11

    .line 768
    iput-object v11, v2, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 769
    .line 770
    const/4 v11, 0x0

    .line 771
    iput-boolean v11, v2, Landroid/graphics/BitmapFactory$Options;->inMutable:Z

    .line 772
    .line 773
    goto :goto_1d

    .line 774
    :cond_23
    const/4 v11, 0x0

    .line 775
    :goto_1d
    if-eqz v9, :cond_25

    .line 776
    .line 777
    :cond_24
    const/4 v12, 0x1

    .line 778
    goto :goto_20

    .line 779
    :cond_25
    sget-object v9, LX0/a;->k:LX0/a;

    .line 780
    .line 781
    move-object/from16 v12, p4

    .line 782
    .line 783
    if-eq v12, v9, :cond_28

    .line 784
    .line 785
    :try_start_3
    invoke-virtual {v0}, Lg2/e;->x()Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 786
    .line 787
    .line 788
    move-result-object v9

    .line 789
    invoke-virtual {v9}, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->hasAlpha()Z

    .line 790
    .line 791
    .line 792
    move-result v9
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    .line 793
    goto :goto_1e

    .line 794
    :catch_0
    nop

    .line 795
    const/4 v9, 0x3

    .line 796
    invoke-static {v6, v9}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 797
    .line 798
    .line 799
    move-result v9

    .line 800
    if-eqz v9, :cond_26

    .line 801
    .line 802
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 803
    .line 804
    .line 805
    :cond_26
    const/4 v9, 0x0

    .line 806
    :goto_1e
    if-eqz v9, :cond_27

    .line 807
    .line 808
    sget-object v9, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 809
    .line 810
    goto :goto_1f

    .line 811
    :cond_27
    sget-object v9, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 812
    .line 813
    :goto_1f
    iput-object v9, v2, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 814
    .line 815
    sget-object v12, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 816
    .line 817
    if-ne v9, v12, :cond_24

    .line 818
    .line 819
    const/4 v12, 0x1

    .line 820
    iput-boolean v12, v2, Landroid/graphics/BitmapFactory$Options;->inDither:Z

    .line 821
    .line 822
    goto :goto_20

    .line 823
    :cond_28
    const/4 v12, 0x1

    .line 824
    sget-object v9, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 825
    .line 826
    iput-object v9, v2, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 827
    .line 828
    :goto_20
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 829
    .line 830
    if-ltz v3, :cond_29

    .line 831
    .line 832
    if-ltz v4, :cond_29

    .line 833
    .line 834
    if-eqz p9, :cond_29

    .line 835
    .line 836
    goto :goto_23

    .line 837
    :cond_29
    iget v7, v2, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 838
    .line 839
    if-lez v7, :cond_2a

    .line 840
    .line 841
    iget v8, v2, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 842
    .line 843
    if-lez v8, :cond_2a

    .line 844
    .line 845
    if-eq v7, v8, :cond_2a

    .line 846
    .line 847
    const/4 v8, 0x1

    .line 848
    goto :goto_21

    .line 849
    :cond_2a
    const/4 v8, 0x0

    .line 850
    :goto_21
    if-eqz v8, :cond_2b

    .line 851
    .line 852
    int-to-float v7, v7

    .line 853
    iget v8, v2, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 854
    .line 855
    int-to-float v8, v8

    .line 856
    div-float/2addr v7, v8

    .line 857
    goto :goto_22

    .line 858
    :cond_2b
    const/high16 v7, 0x3f800000    # 1.0f

    .line 859
    .line 860
    :goto_22
    iget v8, v2, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 861
    .line 862
    int-to-float v3, v3

    .line 863
    int-to-float v8, v8

    .line 864
    div-float/2addr v3, v8

    .line 865
    float-to-double v13, v3

    .line 866
    invoke-static {v13, v14}, Ljava/lang/Math;->ceil(D)D

    .line 867
    .line 868
    .line 869
    move-result-wide v13

    .line 870
    double-to-int v3, v13

    .line 871
    int-to-float v4, v4

    .line 872
    div-float/2addr v4, v8

    .line 873
    float-to-double v13, v4

    .line 874
    invoke-static {v13, v14}, Ljava/lang/Math;->ceil(D)D

    .line 875
    .line 876
    .line 877
    move-result-wide v13

    .line 878
    double-to-int v4, v13

    .line 879
    int-to-float v3, v3

    .line 880
    mul-float v3, v3, v7

    .line 881
    .line 882
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 883
    .line 884
    .line 885
    move-result v8

    .line 886
    int-to-float v3, v4

    .line 887
    mul-float v3, v3, v7

    .line 888
    .line 889
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 890
    .line 891
    .line 892
    move-result v7

    .line 893
    const/4 v3, 0x2

    .line 894
    invoke-static {v6, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 895
    .line 896
    .line 897
    :goto_23
    const/16 v3, 0x1a

    .line 898
    .line 899
    if-lez v8, :cond_2f

    .line 900
    .line 901
    if-lez v7, :cond_2f

    .line 902
    .line 903
    if-lt v9, v3, :cond_2d

    .line 904
    .line 905
    iget-object v4, v2, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 906
    .line 907
    invoke-static {}, LD/l;->g()Landroid/graphics/Bitmap$Config;

    .line 908
    .line 909
    .line 910
    move-result-object v13

    .line 911
    if-ne v4, v13, :cond_2c

    .line 912
    .line 913
    goto :goto_25

    .line 914
    :cond_2c
    invoke-static {v2}, Lf1/a;->b(Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap$Config;

    .line 915
    .line 916
    .line 917
    move-result-object v4

    .line 918
    goto :goto_24

    .line 919
    :cond_2d
    const/4 v4, 0x0

    .line 920
    :goto_24
    if-nez v4, :cond_2e

    .line 921
    .line 922
    iget-object v4, v2, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 923
    .line 924
    :cond_2e
    invoke-interface {v10, v8, v7, v4}, La1/a;->a(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 925
    .line 926
    .line 927
    move-result-object v4

    .line 928
    iput-object v4, v2, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 929
    .line 930
    :cond_2f
    :goto_25
    if-eqz p5, :cond_33

    .line 931
    .line 932
    const/16 v4, 0x1c

    .line 933
    .line 934
    if-lt v9, v4, :cond_32

    .line 935
    .line 936
    sget-object v3, LX0/j;->k:LX0/j;

    .line 937
    .line 938
    move-object/from16 v4, p5

    .line 939
    .line 940
    if-ne v4, v3, :cond_30

    .line 941
    .line 942
    invoke-static {v2}, Lf1/a;->g(Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/ColorSpace;

    .line 943
    .line 944
    .line 945
    move-result-object v3

    .line 946
    if-eqz v3, :cond_30

    .line 947
    .line 948
    invoke-static {v2}, Lf1/a;->g(Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/ColorSpace;

    .line 949
    .line 950
    .line 951
    move-result-object v3

    .line 952
    invoke-static {v3}, Lf1/a;->z(Landroid/graphics/ColorSpace;)Z

    .line 953
    .line 954
    .line 955
    move-result v3

    .line 956
    if-eqz v3, :cond_30

    .line 957
    .line 958
    const/4 v8, 0x1

    .line 959
    goto :goto_26

    .line 960
    :cond_30
    const/4 v8, 0x0

    .line 961
    :goto_26
    if-eqz v8, :cond_31

    .line 962
    .line 963
    invoke-static {}, Lf1/a;->d()Landroid/graphics/ColorSpace$Named;

    .line 964
    .line 965
    .line 966
    move-result-object v3

    .line 967
    goto :goto_27

    .line 968
    :cond_31
    invoke-static {}, Lf1/a;->A()Landroid/graphics/ColorSpace$Named;

    .line 969
    .line 970
    .line 971
    move-result-object v3

    .line 972
    :goto_27
    invoke-static {v3}, Lf1/a;->h(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    .line 973
    .line 974
    .line 975
    move-result-object v3

    .line 976
    invoke-static {v2, v3}, Lf1/a;->t(Landroid/graphics/BitmapFactory$Options;Landroid/graphics/ColorSpace;)V

    .line 977
    .line 978
    .line 979
    goto :goto_28

    .line 980
    :cond_32
    if-lt v9, v3, :cond_33

    .line 981
    .line 982
    invoke-static {}, Lf1/a;->A()Landroid/graphics/ColorSpace$Named;

    .line 983
    .line 984
    .line 985
    invoke-static {}, Lf1/a;->e()Landroid/graphics/ColorSpace;

    .line 986
    .line 987
    .line 988
    move-result-object v3

    .line 989
    invoke-static {v2, v3}, Lf1/a;->t(Landroid/graphics/BitmapFactory$Options;Landroid/graphics/ColorSpace;)V

    .line 990
    .line 991
    .line 992
    :cond_33
    :goto_28
    invoke-static {v0, v2, v5, v10}, Lg1/p;->c(Lg2/e;Landroid/graphics/BitmapFactory$Options;Lg1/o;La1/a;)Landroid/graphics/Bitmap;

    .line 993
    .line 994
    .line 995
    move-result-object v0

    .line 996
    invoke-interface {v5, v10, v0}, Lg1/o;->m(La1/a;Landroid/graphics/Bitmap;)V

    .line 997
    .line 998
    .line 999
    const/4 v3, 0x2

    .line 1000
    invoke-static {v6, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 1001
    .line 1002
    .line 1003
    move-result v3

    .line 1004
    if-eqz v3, :cond_34

    .line 1005
    .line 1006
    invoke-static {v0}, Lg1/p;->d(Landroid/graphics/Bitmap;)Ljava/lang/String;

    .line 1007
    .line 1008
    .line 1009
    iget-object v2, v2, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 1010
    .line 1011
    invoke-static {v2}, Lg1/p;->d(Landroid/graphics/Bitmap;)Ljava/lang/String;

    .line 1012
    .line 1013
    .line 1014
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 1015
    .line 1016
    .line 1017
    move-result-object v2

    .line 1018
    invoke-virtual {v2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 1019
    .line 1020
    .line 1021
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 1022
    .line 1023
    .line 1024
    :cond_34
    if-eqz v0, :cond_36

    .line 1025
    .line 1026
    iget-object v2, v1, Lg1/p;->b:Landroid/util/DisplayMetrics;

    .line 1027
    .line 1028
    iget v2, v2, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 1029
    .line 1030
    invoke-virtual {v0, v2}, Landroid/graphics/Bitmap;->setDensity(I)V

    .line 1031
    .line 1032
    .line 1033
    packed-switch v18, :pswitch_data_3

    .line 1034
    .line 1035
    .line 1036
    move-object v6, v0

    .line 1037
    goto/16 :goto_2b

    .line 1038
    .line 1039
    :pswitch_6
    new-instance v2, Landroid/graphics/Matrix;

    .line 1040
    .line 1041
    invoke-direct {v2}, Landroid/graphics/Matrix;-><init>()V

    .line 1042
    .line 1043
    .line 1044
    const/high16 v3, 0x43340000    # 180.0f

    .line 1045
    .line 1046
    const/high16 v4, 0x42b40000    # 90.0f

    .line 1047
    .line 1048
    const/high16 v5, -0x3d4c0000    # -90.0f

    .line 1049
    .line 1050
    const/high16 v6, -0x40800000    # -1.0f

    .line 1051
    .line 1052
    packed-switch v18, :pswitch_data_4

    .line 1053
    .line 1054
    .line 1055
    goto :goto_29

    .line 1056
    :pswitch_7
    invoke-virtual {v2, v5}, Landroid/graphics/Matrix;->setRotate(F)V

    .line 1057
    .line 1058
    .line 1059
    goto :goto_29

    .line 1060
    :pswitch_8
    invoke-virtual {v2, v5}, Landroid/graphics/Matrix;->setRotate(F)V

    .line 1061
    .line 1062
    .line 1063
    const/high16 v5, 0x3f800000    # 1.0f

    .line 1064
    .line 1065
    invoke-virtual {v2, v6, v5}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 1066
    .line 1067
    .line 1068
    goto :goto_29

    .line 1069
    :pswitch_9
    invoke-virtual {v2, v4}, Landroid/graphics/Matrix;->setRotate(F)V

    .line 1070
    .line 1071
    .line 1072
    goto :goto_29

    .line 1073
    :pswitch_a
    const/high16 v5, 0x3f800000    # 1.0f

    .line 1074
    .line 1075
    invoke-virtual {v2, v4}, Landroid/graphics/Matrix;->setRotate(F)V

    .line 1076
    .line 1077
    .line 1078
    invoke-virtual {v2, v6, v5}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 1079
    .line 1080
    .line 1081
    goto :goto_29

    .line 1082
    :pswitch_b
    const/high16 v5, 0x3f800000    # 1.0f

    .line 1083
    .line 1084
    invoke-virtual {v2, v3}, Landroid/graphics/Matrix;->setRotate(F)V

    .line 1085
    .line 1086
    .line 1087
    invoke-virtual {v2, v6, v5}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 1088
    .line 1089
    .line 1090
    goto :goto_29

    .line 1091
    :pswitch_c
    invoke-virtual {v2, v3}, Landroid/graphics/Matrix;->setRotate(F)V

    .line 1092
    .line 1093
    .line 1094
    goto :goto_29

    .line 1095
    :pswitch_d
    const/high16 v5, 0x3f800000    # 1.0f

    .line 1096
    .line 1097
    invoke-virtual {v2, v6, v5}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 1098
    .line 1099
    .line 1100
    :goto_29
    new-instance v3, Landroid/graphics/RectF;

    .line 1101
    .line 1102
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 1103
    .line 1104
    .line 1105
    move-result v4

    .line 1106
    int-to-float v4, v4

    .line 1107
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 1108
    .line 1109
    .line 1110
    move-result v5

    .line 1111
    int-to-float v5, v5

    .line 1112
    const/4 v6, 0x0

    .line 1113
    invoke-direct {v3, v6, v6, v4, v5}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 1114
    .line 1115
    .line 1116
    invoke-virtual {v2, v3}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 1117
    .line 1118
    .line 1119
    invoke-virtual {v3}, Landroid/graphics/RectF;->width()F

    .line 1120
    .line 1121
    .line 1122
    move-result v4

    .line 1123
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 1124
    .line 1125
    .line 1126
    move-result v4

    .line 1127
    invoke-virtual {v3}, Landroid/graphics/RectF;->height()F

    .line 1128
    .line 1129
    .line 1130
    move-result v5

    .line 1131
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 1132
    .line 1133
    .line 1134
    move-result v5

    .line 1135
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 1136
    .line 1137
    .line 1138
    move-result-object v6

    .line 1139
    if-eqz v6, :cond_35

    .line 1140
    .line 1141
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 1142
    .line 1143
    .line 1144
    move-result-object v6

    .line 1145
    goto :goto_2a

    .line 1146
    :cond_35
    sget-object v6, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 1147
    .line 1148
    :goto_2a
    invoke-interface {v10, v4, v5, v6}, La1/a;->b(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 1149
    .line 1150
    .line 1151
    move-result-object v4

    .line 1152
    iget v5, v3, Landroid/graphics/RectF;->left:F

    .line 1153
    .line 1154
    neg-float v5, v5

    .line 1155
    iget v3, v3, Landroid/graphics/RectF;->top:F

    .line 1156
    .line 1157
    neg-float v3, v3

    .line 1158
    invoke-virtual {v2, v5, v3}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 1159
    .line 1160
    .line 1161
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->hasAlpha()Z

    .line 1162
    .line 1163
    .line 1164
    move-result v3

    .line 1165
    invoke-virtual {v4, v3}, Landroid/graphics/Bitmap;->setHasAlpha(Z)V

    .line 1166
    .line 1167
    .line 1168
    invoke-static {v0, v4, v2}, Lg1/y;->a(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Matrix;)V

    .line 1169
    .line 1170
    .line 1171
    move-object v6, v4

    .line 1172
    :goto_2b
    invoke-virtual {v0, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1173
    .line 1174
    .line 1175
    move-result v2

    .line 1176
    if-nez v2, :cond_37

    .line 1177
    .line 1178
    invoke-interface {v10, v0}, La1/a;->c(Landroid/graphics/Bitmap;)V

    .line 1179
    .line 1180
    .line 1181
    goto :goto_2c

    .line 1182
    :cond_36
    const/4 v6, 0x0

    .line 1183
    :cond_37
    :goto_2c
    return-object v6

    .line 1184
    nop

    .line 1185
    :pswitch_data_0
    .packed-switch 0x17
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    :pswitch_data_1
    .packed-switch 0x3
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_2
    .end packed-switch

    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    :pswitch_data_2
    .packed-switch 0x2
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
    .end packed-switch

    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    :pswitch_data_3
    .packed-switch 0x2
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_6
    .end packed-switch

    .line 1228
    .line 1229
    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    :pswitch_data_4
    .packed-switch 0x2
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
    .end packed-switch
    .line 1246
    .line 1247
    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    .line 1280
    .line 1281
    .line 1282
    .line 1283
    .line 1284
    .line 1285
    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    .line 1326
    .line 1327
    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    .line 1334
    .line 1335
    .line 1336
    .line 1337
    .line 1338
    .line 1339
    .line 1340
    .line 1341
    .line 1342
    .line 1343
    .line 1344
    .line 1345
    .line 1346
    .line 1347
    .line 1348
    .line 1349
    .line 1350
    .line 1351
    .line 1352
    .line 1353
    .line 1354
    .line 1355
    .line 1356
    .line 1357
    .line 1358
    .line 1359
    .line 1360
    .line 1361
    .line 1362
    .line 1363
    .line 1364
    .line 1365
    .line 1366
    .line 1367
    .line 1368
    .line 1369
    .line 1370
    .line 1371
    .line 1372
    .line 1373
    .line 1374
    .line 1375
    .line 1376
    .line 1377
    .line 1378
    .line 1379
    .line 1380
    .line 1381
    .line 1382
    .line 1383
    .line 1384
    .line 1385
    .line 1386
    .line 1387
    .line 1388
    .line 1389
    .line 1390
    .line 1391
    .line 1392
    .line 1393
    .line 1394
    .line 1395
    .line 1396
    .line 1397
    .line 1398
    .line 1399
    .line 1400
    .line 1401
    .line 1402
    .line 1403
    .line 1404
    .line 1405
    .line 1406
    .line 1407
    .line 1408
    .line 1409
    .line 1410
    .line 1411
    .line 1412
    .line 1413
    .line 1414
    .line 1415
    .line 1416
    .line 1417
    .line 1418
    .line 1419
    .line 1420
    .line 1421
    .line 1422
    .line 1423
    .line 1424
    .line 1425
    .line 1426
    .line 1427
    .line 1428
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    .line 1443
    .line 1444
    .line 1445
    .line 1446
    .line 1447
    .line 1448
    .line 1449
    .line 1450
    .line 1451
    .line 1452
    .line 1453
    .line 1454
    .line 1455
    .line 1456
    .line 1457
    .line 1458
    .line 1459
    .line 1460
    .line 1461
    .line 1462
    .line 1463
    .line 1464
    .line 1465
    .line 1466
    .line 1467
    .line 1468
    .line 1469
    .line 1470
    .line 1471
    .line 1472
    .line 1473
    .line 1474
    .line 1475
    .line 1476
    .line 1477
    .line 1478
    .line 1479
    .line 1480
    .line 1481
    .line 1482
    .line 1483
    .line 1484
    .line 1485
    .line 1486
    .line 1487
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
    .line 1529
    .line 1530
    .line 1531
    .line 1532
    .line 1533
    .line 1534
    .line 1535
    .line 1536
    .line 1537
    .line 1538
    .line 1539
    .line 1540
    .line 1541
    .line 1542
    .line 1543
    .line 1544
    .line 1545
    .line 1546
    .line 1547
    .line 1548
    .line 1549
    .line 1550
    .line 1551
    .line 1552
    .line 1553
    .line 1554
    .line 1555
    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
.end method
