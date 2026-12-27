.class public final Lcom/google/android/gms/internal/ads/ys;
.super Lcom/google/android/gms/internal/ads/Jr;
.source "SourceFile"


# instance fields
.field public final synthetic o:I

.field public p:Landroid/content/res/AssetFileDescriptor;

.field public q:Ljava/io/FileInputStream;

.field public r:J

.field public s:Z

.field public final t:Ljava/lang/Object;

.field public u:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/google/android/gms/internal/ads/ys;->o:I

    .line 2
    .line 3
    packed-switch p2, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 p2, 0x0

    .line 7
    invoke-direct {p0, p2}, Lcom/google/android/gms/internal/ads/Jr;-><init>(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ys;->t:Ljava/lang/Object;

    .line 15
    .line 16
    return-void

    .line 17
    :pswitch_0
    const/4 p2, 0x0

    .line 18
    invoke-direct {p0, p2}, Lcom/google/android/gms/internal/ads/Jr;-><init>(Z)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ys;->t:Ljava/lang/Object;

    .line 26
    .line 27
    return-void

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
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
.end method


# virtual methods
.method public final d(Lcom/google/android/gms/internal/ads/xu;)J
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget v2, v1, Lcom/google/android/gms/internal/ads/ys;->o:I

    .line 6
    .line 7
    packed-switch v2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    iput-object v0, v1, Lcom/google/android/gms/internal/ads/ys;->u:Ljava/lang/Object;

    .line 11
    .line 12
    invoke-virtual/range {p0 .. p1}, Lcom/google/android/gms/internal/ads/Jr;->h(Lcom/google/android/gms/internal/ads/xu;)V

    .line 13
    .line 14
    .line 15
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/xu;->a:Landroid/net/Uri;

    .line 16
    .line 17
    invoke-virtual {v2}, Landroid/net/Uri;->normalizeScheme()Landroid/net/Uri;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v2}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    const-string v4, "rawresource"

    .line 26
    .line 27
    invoke-static {v4, v3}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    const-string v4, "Resource identifier must be an integer."

    .line 32
    .line 33
    const/16 v5, 0x3ec

    .line 34
    .line 35
    const/4 v6, 0x0

    .line 36
    const/4 v7, 0x1

    .line 37
    const/16 v8, 0x7d0

    .line 38
    .line 39
    iget-object v9, v1, Lcom/google/android/gms/internal/ads/ys;->t:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v9, Landroid/content/Context;

    .line 42
    .line 43
    const/16 v10, 0x7d5

    .line 44
    .line 45
    if-eqz v3, :cond_1

    .line 46
    .line 47
    invoke-virtual {v9}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-virtual {v2}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object v9

    .line 55
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 56
    .line 57
    .line 58
    move-result v11

    .line 59
    if-ne v11, v7, :cond_0

    .line 60
    .line 61
    const/4 v11, 0x0

    .line 62
    invoke-interface {v9, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v9

    .line 66
    check-cast v9, Ljava/lang/String;

    .line 67
    .line 68
    :try_start_0
    invoke-static {v9}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 69
    .line 70
    .line 71
    move-result v4
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 72
    goto/16 :goto_3

    .line 73
    .line 74
    :catch_0
    new-instance v0, Lcom/google/android/gms/internal/ads/Uy;

    .line 75
    .line 76
    invoke-direct {v0, v4, v6, v5}, Lcom/google/android/gms/internal/ads/ot;-><init>(Ljava/lang/String;Ljava/lang/Exception;I)V

    .line 77
    .line 78
    .line 79
    throw v0

    .line 80
    :cond_0
    new-instance v0, Lcom/google/android/gms/internal/ads/Uy;

    .line 81
    .line 82
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    const-string v3, "rawresource:// URI must have exactly one path element, found "

    .line 87
    .line 88
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/ads/Up;->j(ILjava/lang/String;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-direct {v0, v2, v6, v8}, Lcom/google/android/gms/internal/ads/ot;-><init>(Ljava/lang/String;Ljava/lang/Exception;I)V

    .line 93
    .line 94
    .line 95
    throw v0

    .line 96
    :cond_1
    invoke-virtual {v2}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    const-string v11, "android.resource"

    .line 101
    .line 102
    invoke-static {v11, v3}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    if-eqz v3, :cond_12

    .line 107
    .line 108
    invoke-virtual {v2}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    .line 114
    .line 115
    const-string v11, "/"

    .line 116
    .line 117
    invoke-virtual {v3, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 118
    .line 119
    .line 120
    move-result v11

    .line 121
    if-eqz v11, :cond_2

    .line 122
    .line 123
    invoke-virtual {v3, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    :cond_2
    invoke-virtual {v2}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v11

    .line 131
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 132
    .line 133
    .line 134
    move-result v11

    .line 135
    if-eqz v11, :cond_3

    .line 136
    .line 137
    invoke-virtual {v9}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v11

    .line 141
    goto :goto_0

    .line 142
    :cond_3
    invoke-virtual {v2}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v11

    .line 146
    :goto_0
    invoke-virtual {v9}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v12

    .line 150
    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v12

    .line 154
    if-eqz v12, :cond_4

    .line 155
    .line 156
    invoke-virtual {v9}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 157
    .line 158
    .line 159
    move-result-object v9

    .line 160
    goto :goto_1

    .line 161
    :cond_4
    :try_start_1
    invoke-virtual {v9}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 162
    .line 163
    .line 164
    move-result-object v9

    .line 165
    invoke-virtual {v9, v11}, Landroid/content/pm/PackageManager;->getResourcesForApplication(Ljava/lang/String;)Landroid/content/res/Resources;

    .line 166
    .line 167
    .line 168
    move-result-object v9
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_5

    .line 169
    :goto_1
    const-string v12, "\\d+"

    .line 170
    .line 171
    invoke-virtual {v3, v12}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 172
    .line 173
    .line 174
    move-result v12

    .line 175
    if-eqz v12, :cond_5

    .line 176
    .line 177
    :try_start_2
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 178
    .line 179
    .line 180
    move-result v4
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_1

    .line 181
    :goto_2
    move-object v3, v9

    .line 182
    goto :goto_3

    .line 183
    :catch_1
    new-instance v0, Lcom/google/android/gms/internal/ads/Uy;

    .line 184
    .line 185
    invoke-direct {v0, v4, v6, v5}, Lcom/google/android/gms/internal/ads/ot;-><init>(Ljava/lang/String;Ljava/lang/Exception;I)V

    .line 186
    .line 187
    .line 188
    throw v0

    .line 189
    :cond_5
    const-string v4, ":"

    .line 190
    .line 191
    invoke-static {v11, v4, v3}, Lcom/google/android/gms/internal/ads/Up;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v3

    .line 195
    const-string v4, "raw"

    .line 196
    .line 197
    invoke-virtual {v9, v3, v4, v6}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 198
    .line 199
    .line 200
    move-result v4

    .line 201
    if-eqz v4, :cond_11

    .line 202
    .line 203
    goto :goto_2

    .line 204
    :goto_3
    :try_start_3
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->openRawResourceFd(I)Landroid/content/res/AssetFileDescriptor;

    .line 205
    .line 206
    .line 207
    move-result-object v3
    :try_end_3
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_3 .. :try_end_3} :catch_4

    .line 208
    if-eqz v3, :cond_10

    .line 209
    .line 210
    iput-object v3, v1, Lcom/google/android/gms/internal/ads/ys;->p:Landroid/content/res/AssetFileDescriptor;

    .line 211
    .line 212
    invoke-virtual {v3}, Landroid/content/res/AssetFileDescriptor;->getLength()J

    .line 213
    .line 214
    .line 215
    move-result-wide v2

    .line 216
    new-instance v4, Ljava/io/FileInputStream;

    .line 217
    .line 218
    iget-object v5, v1, Lcom/google/android/gms/internal/ads/ys;->p:Landroid/content/res/AssetFileDescriptor;

    .line 219
    .line 220
    invoke-virtual {v5}, Landroid/content/res/AssetFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 221
    .line 222
    .line 223
    move-result-object v5

    .line 224
    invoke-direct {v4, v5}, Ljava/io/FileInputStream;-><init>(Ljava/io/FileDescriptor;)V

    .line 225
    .line 226
    .line 227
    iput-object v4, v1, Lcom/google/android/gms/internal/ads/ys;->q:Ljava/io/FileInputStream;

    .line 228
    .line 229
    const/16 v5, 0x7d8

    .line 230
    .line 231
    const-wide/16 v9, -0x1

    .line 232
    .line 233
    iget-wide v11, v0, Lcom/google/android/gms/internal/ads/xu;->c:J

    .line 234
    .line 235
    cmp-long v13, v2, v9

    .line 236
    .line 237
    if-eqz v13, :cond_7

    .line 238
    .line 239
    cmp-long v14, v11, v2

    .line 240
    .line 241
    if-gtz v14, :cond_6

    .line 242
    .line 243
    goto :goto_4

    .line 244
    :cond_6
    :try_start_4
    new-instance v0, Lcom/google/android/gms/internal/ads/Uy;

    .line 245
    .line 246
    invoke-direct {v0, v6, v6, v5}, Lcom/google/android/gms/internal/ads/ot;-><init>(Ljava/lang/String;Ljava/lang/Exception;I)V

    .line 247
    .line 248
    .line 249
    throw v0

    .line 250
    :catch_2
    move-exception v0

    .line 251
    goto/16 :goto_8

    .line 252
    .line 253
    :catch_3
    move-exception v0

    .line 254
    goto/16 :goto_9

    .line 255
    .line 256
    :cond_7
    :goto_4
    iget-object v14, v1, Lcom/google/android/gms/internal/ads/ys;->p:Landroid/content/res/AssetFileDescriptor;

    .line 257
    .line 258
    invoke-virtual {v14}, Landroid/content/res/AssetFileDescriptor;->getStartOffset()J

    .line 259
    .line 260
    .line 261
    move-result-wide v14

    .line 262
    add-long v7, v14, v11

    .line 263
    .line 264
    invoke-virtual {v4, v7, v8}, Ljava/io/FileInputStream;->skip(J)J

    .line 265
    .line 266
    .line 267
    move-result-wide v7

    .line 268
    sub-long/2addr v7, v14

    .line 269
    cmp-long v14, v7, v11

    .line 270
    .line 271
    if-nez v14, :cond_f

    .line 272
    .line 273
    const-wide/16 v11, 0x0

    .line 274
    .line 275
    if-nez v13, :cond_a

    .line 276
    .line 277
    invoke-virtual {v4}, Ljava/io/FileInputStream;->getChannel()Ljava/nio/channels/FileChannel;

    .line 278
    .line 279
    .line 280
    move-result-object v2

    .line 281
    invoke-virtual {v2}, Ljava/nio/channels/FileChannel;->size()J

    .line 282
    .line 283
    .line 284
    move-result-wide v3

    .line 285
    cmp-long v7, v3, v11

    .line 286
    .line 287
    if-nez v7, :cond_8

    .line 288
    .line 289
    iput-wide v9, v1, Lcom/google/android/gms/internal/ads/ys;->r:J

    .line 290
    .line 291
    move-wide v3, v9

    .line 292
    goto :goto_5

    .line 293
    :cond_8
    invoke-virtual {v2}, Ljava/nio/channels/FileChannel;->size()J

    .line 294
    .line 295
    .line 296
    move-result-wide v3

    .line 297
    invoke-virtual {v2}, Ljava/nio/channels/FileChannel;->position()J

    .line 298
    .line 299
    .line 300
    move-result-wide v7

    .line 301
    sub-long/2addr v3, v7

    .line 302
    iput-wide v3, v1, Lcom/google/android/gms/internal/ads/ys;->r:J

    .line 303
    .line 304
    cmp-long v2, v3, v11

    .line 305
    .line 306
    if-ltz v2, :cond_9

    .line 307
    .line 308
    goto :goto_5

    .line 309
    :cond_9
    new-instance v0, Lcom/google/android/gms/internal/ads/Uy;

    .line 310
    .line 311
    invoke-direct {v0, v6, v6, v5}, Lcom/google/android/gms/internal/ads/ot;-><init>(Ljava/lang/String;Ljava/lang/Exception;I)V

    .line 312
    .line 313
    .line 314
    throw v0

    .line 315
    :cond_a
    sub-long/2addr v2, v7

    .line 316
    iput-wide v2, v1, Lcom/google/android/gms/internal/ads/ys;->r:J
    :try_end_4
    .catch Lcom/google/android/gms/internal/ads/Uy; {:try_start_4 .. :try_end_4} :catch_3
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2

    .line 317
    .line 318
    cmp-long v4, v2, v11

    .line 319
    .line 320
    if-ltz v4, :cond_e

    .line 321
    .line 322
    move-wide v3, v2

    .line 323
    :goto_5
    iget-wide v5, v0, Lcom/google/android/gms/internal/ads/xu;->d:J

    .line 324
    .line 325
    cmp-long v2, v5, v9

    .line 326
    .line 327
    if-eqz v2, :cond_c

    .line 328
    .line 329
    cmp-long v7, v3, v9

    .line 330
    .line 331
    if-nez v7, :cond_b

    .line 332
    .line 333
    move-wide v3, v5

    .line 334
    goto :goto_6

    .line 335
    :cond_b
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Math;->min(JJ)J

    .line 336
    .line 337
    .line 338
    move-result-wide v3

    .line 339
    :goto_6
    iput-wide v3, v1, Lcom/google/android/gms/internal/ads/ys;->r:J

    .line 340
    .line 341
    :cond_c
    const/4 v3, 0x1

    .line 342
    iput-boolean v3, v1, Lcom/google/android/gms/internal/ads/ys;->s:Z

    .line 343
    .line 344
    invoke-virtual/range {p0 .. p1}, Lcom/google/android/gms/internal/ads/Jr;->k(Lcom/google/android/gms/internal/ads/xu;)V

    .line 345
    .line 346
    .line 347
    if-eqz v2, :cond_d

    .line 348
    .line 349
    goto :goto_7

    .line 350
    :cond_d
    iget-wide v5, v1, Lcom/google/android/gms/internal/ads/ys;->r:J

    .line 351
    .line 352
    :goto_7
    return-wide v5

    .line 353
    :cond_e
    :try_start_5
    new-instance v0, Lcom/google/android/gms/internal/ads/ot;

    .line 354
    .line 355
    invoke-direct {v0}, Lcom/google/android/gms/internal/ads/ot;-><init>()V

    .line 356
    .line 357
    .line 358
    throw v0

    .line 359
    :cond_f
    new-instance v0, Lcom/google/android/gms/internal/ads/Uy;

    .line 360
    .line 361
    invoke-direct {v0, v6, v6, v5}, Lcom/google/android/gms/internal/ads/ot;-><init>(Ljava/lang/String;Ljava/lang/Exception;I)V

    .line 362
    .line 363
    .line 364
    throw v0
    :try_end_5
    .catch Lcom/google/android/gms/internal/ads/Uy; {:try_start_5 .. :try_end_5} :catch_3
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_2

    .line 365
    :goto_8
    new-instance v2, Lcom/google/android/gms/internal/ads/Uy;

    .line 366
    .line 367
    const/16 v3, 0x7d0

    .line 368
    .line 369
    invoke-direct {v2, v6, v0, v3}, Lcom/google/android/gms/internal/ads/ot;-><init>(Ljava/lang/String;Ljava/lang/Exception;I)V

    .line 370
    .line 371
    .line 372
    throw v2

    .line 373
    :goto_9
    throw v0

    .line 374
    :cond_10
    const/16 v3, 0x7d0

    .line 375
    .line 376
    new-instance v0, Lcom/google/android/gms/internal/ads/Uy;

    .line 377
    .line 378
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v2

    .line 382
    const-string v4, "Resource is compressed: "

    .line 383
    .line 384
    invoke-virtual {v4, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v2

    .line 388
    invoke-direct {v0, v2, v6, v3}, Lcom/google/android/gms/internal/ads/ot;-><init>(Ljava/lang/String;Ljava/lang/Exception;I)V

    .line 389
    .line 390
    .line 391
    throw v0

    .line 392
    :catch_4
    move-exception v0

    .line 393
    new-instance v2, Lcom/google/android/gms/internal/ads/Uy;

    .line 394
    .line 395
    invoke-direct {v2, v6, v0, v10}, Lcom/google/android/gms/internal/ads/ot;-><init>(Ljava/lang/String;Ljava/lang/Exception;I)V

    .line 396
    .line 397
    .line 398
    throw v2

    .line 399
    :cond_11
    new-instance v0, Lcom/google/android/gms/internal/ads/Uy;

    .line 400
    .line 401
    const-string v2, "Resource not found."

    .line 402
    .line 403
    invoke-direct {v0, v2, v6, v10}, Lcom/google/android/gms/internal/ads/ot;-><init>(Ljava/lang/String;Ljava/lang/Exception;I)V

    .line 404
    .line 405
    .line 406
    throw v0

    .line 407
    :catch_5
    move-exception v0

    .line 408
    new-instance v2, Lcom/google/android/gms/internal/ads/Uy;

    .line 409
    .line 410
    const-string v3, "Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility."

    .line 411
    .line 412
    invoke-direct {v2, v3, v0, v10}, Lcom/google/android/gms/internal/ads/ot;-><init>(Ljava/lang/String;Ljava/lang/Exception;I)V

    .line 413
    .line 414
    .line 415
    throw v2

    .line 416
    :cond_12
    new-instance v0, Lcom/google/android/gms/internal/ads/Uy;

    .line 417
    .line 418
    invoke-virtual {v2}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v2

    .line 422
    const-string v3, "Unsupported URI scheme ("

    .line 423
    .line 424
    const-string v4, "). Only android.resource is supported."

    .line 425
    .line 426
    invoke-static {v3, v2, v4}, Lk0/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v2

    .line 430
    invoke-direct {v0, v2, v6, v5}, Lcom/google/android/gms/internal/ads/ot;-><init>(Ljava/lang/String;Ljava/lang/Exception;I)V

    .line 431
    .line 432
    .line 433
    throw v0

    .line 434
    :pswitch_0
    const-string v2, "Could not open file descriptor for: "

    .line 435
    .line 436
    const/4 v4, 0x1

    .line 437
    :try_start_6
    iget-object v5, v0, Lcom/google/android/gms/internal/ads/xu;->a:Landroid/net/Uri;

    .line 438
    .line 439
    invoke-virtual {v5}, Landroid/net/Uri;->normalizeScheme()Landroid/net/Uri;

    .line 440
    .line 441
    .line 442
    move-result-object v5

    .line 443
    iput-object v5, v1, Lcom/google/android/gms/internal/ads/ys;->u:Ljava/lang/Object;

    .line 444
    .line 445
    invoke-virtual/range {p0 .. p1}, Lcom/google/android/gms/internal/ads/Jr;->h(Lcom/google/android/gms/internal/ads/xu;)V

    .line 446
    .line 447
    .line 448
    const-string v6, "content"

    .line 449
    .line 450
    invoke-virtual {v5}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    move-result-object v7

    .line 454
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 455
    .line 456
    .line 457
    move-result v6
    :try_end_6
    .catch Lcom/google/android/gms/internal/ads/ps; {:try_start_6 .. :try_end_6} :catch_7
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_6

    .line 458
    iget-object v7, v1, Lcom/google/android/gms/internal/ads/ys;->t:Ljava/lang/Object;

    .line 459
    .line 460
    check-cast v7, Landroid/content/ContentResolver;

    .line 461
    .line 462
    if-eqz v6, :cond_13

    .line 463
    .line 464
    :try_start_7
    new-instance v6, Landroid/os/Bundle;

    .line 465
    .line 466
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 467
    .line 468
    .line 469
    const-string v8, "android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT"

    .line 470
    .line 471
    invoke-virtual {v6, v8, v4}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 472
    .line 473
    .line 474
    const-string v8, "*/*"

    .line 475
    .line 476
    invoke-virtual {v7, v5, v8, v6}, Landroid/content/ContentResolver;->openTypedAssetFileDescriptor(Landroid/net/Uri;Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/res/AssetFileDescriptor;

    .line 477
    .line 478
    .line 479
    move-result-object v6

    .line 480
    goto :goto_a

    .line 481
    :catch_6
    move-exception v0

    .line 482
    const/16 v6, 0x7d0

    .line 483
    .line 484
    goto/16 :goto_f

    .line 485
    .line 486
    :catch_7
    move-exception v0

    .line 487
    goto/16 :goto_11

    .line 488
    .line 489
    :cond_13
    const-string v6, "r"

    .line 490
    .line 491
    invoke-virtual {v7, v5, v6}, Landroid/content/ContentResolver;->openAssetFileDescriptor(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/res/AssetFileDescriptor;

    .line 492
    .line 493
    .line 494
    move-result-object v6

    .line 495
    :goto_a
    iput-object v6, v1, Lcom/google/android/gms/internal/ads/ys;->p:Landroid/content/res/AssetFileDescriptor;

    .line 496
    .line 497
    if-eqz v6, :cond_1e

    .line 498
    .line 499
    invoke-virtual {v6}, Landroid/content/res/AssetFileDescriptor;->getLength()J

    .line 500
    .line 501
    .line 502
    move-result-wide v7

    .line 503
    new-instance v2, Ljava/io/FileInputStream;

    .line 504
    .line 505
    invoke-virtual {v6}, Landroid/content/res/AssetFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 506
    .line 507
    .line 508
    move-result-object v5

    .line 509
    invoke-direct {v2, v5}, Ljava/io/FileInputStream;-><init>(Ljava/io/FileDescriptor;)V

    .line 510
    .line 511
    .line 512
    iput-object v2, v1, Lcom/google/android/gms/internal/ads/ys;->q:Ljava/io/FileInputStream;
    :try_end_7
    .catch Lcom/google/android/gms/internal/ads/ps; {:try_start_7 .. :try_end_7} :catch_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_6

    .line 513
    .line 514
    const/16 v5, 0x7d8

    .line 515
    .line 516
    const/4 v9, 0x0

    .line 517
    const-wide/16 v10, -0x1

    .line 518
    .line 519
    iget-wide v12, v0, Lcom/google/android/gms/internal/ads/xu;->c:J

    .line 520
    .line 521
    cmp-long v14, v7, v10

    .line 522
    .line 523
    if-eqz v14, :cond_15

    .line 524
    .line 525
    cmp-long v15, v12, v7

    .line 526
    .line 527
    if-gtz v15, :cond_14

    .line 528
    .line 529
    goto :goto_b

    .line 530
    :cond_14
    :try_start_8
    new-instance v0, Lcom/google/android/gms/internal/ads/ps;

    .line 531
    .line 532
    invoke-direct {v0, v5, v9}, Lcom/google/android/gms/internal/ads/ot;-><init>(ILjava/lang/Exception;)V

    .line 533
    .line 534
    .line 535
    throw v0

    .line 536
    :cond_15
    :goto_b
    invoke-virtual {v6}, Landroid/content/res/AssetFileDescriptor;->getStartOffset()J

    .line 537
    .line 538
    .line 539
    move-result-wide v15

    .line 540
    add-long v3, v15, v12

    .line 541
    .line 542
    invoke-virtual {v2, v3, v4}, Ljava/io/FileInputStream;->skip(J)J

    .line 543
    .line 544
    .line 545
    move-result-wide v3

    .line 546
    sub-long/2addr v3, v15

    .line 547
    cmp-long v15, v3, v12

    .line 548
    .line 549
    if-nez v15, :cond_1d

    .line 550
    .line 551
    const-wide/16 v12, 0x0

    .line 552
    .line 553
    if-nez v14, :cond_18

    .line 554
    .line 555
    invoke-virtual {v2}, Ljava/io/FileInputStream;->getChannel()Ljava/nio/channels/FileChannel;

    .line 556
    .line 557
    .line 558
    move-result-object v2

    .line 559
    invoke-virtual {v2}, Ljava/nio/channels/FileChannel;->size()J

    .line 560
    .line 561
    .line 562
    move-result-wide v3

    .line 563
    cmp-long v7, v3, v12

    .line 564
    .line 565
    if-nez v7, :cond_16

    .line 566
    .line 567
    iput-wide v10, v1, Lcom/google/android/gms/internal/ads/ys;->r:J

    .line 568
    .line 569
    move-wide v3, v10

    .line 570
    goto :goto_c

    .line 571
    :cond_16
    invoke-virtual {v2}, Ljava/nio/channels/FileChannel;->position()J

    .line 572
    .line 573
    .line 574
    move-result-wide v7

    .line 575
    sub-long/2addr v3, v7

    .line 576
    iput-wide v3, v1, Lcom/google/android/gms/internal/ads/ys;->r:J

    .line 577
    .line 578
    cmp-long v2, v3, v12

    .line 579
    .line 580
    if-ltz v2, :cond_17

    .line 581
    .line 582
    goto :goto_c

    .line 583
    :cond_17
    new-instance v0, Lcom/google/android/gms/internal/ads/ps;

    .line 584
    .line 585
    invoke-direct {v0, v5, v9}, Lcom/google/android/gms/internal/ads/ot;-><init>(ILjava/lang/Exception;)V

    .line 586
    .line 587
    .line 588
    throw v0

    .line 589
    :cond_18
    sub-long v3, v7, v3

    .line 590
    .line 591
    iput-wide v3, v1, Lcom/google/android/gms/internal/ads/ys;->r:J
    :try_end_8
    .catch Lcom/google/android/gms/internal/ads/ps; {:try_start_8 .. :try_end_8} :catch_7
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_6

    .line 592
    .line 593
    cmp-long v2, v3, v12

    .line 594
    .line 595
    if-ltz v2, :cond_1c

    .line 596
    .line 597
    :goto_c
    iget-wide v5, v0, Lcom/google/android/gms/internal/ads/xu;->d:J

    .line 598
    .line 599
    cmp-long v2, v5, v10

    .line 600
    .line 601
    if-eqz v2, :cond_1a

    .line 602
    .line 603
    cmp-long v7, v3, v10

    .line 604
    .line 605
    if-nez v7, :cond_19

    .line 606
    .line 607
    move-wide v3, v5

    .line 608
    goto :goto_d

    .line 609
    :cond_19
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Math;->min(JJ)J

    .line 610
    .line 611
    .line 612
    move-result-wide v3

    .line 613
    :goto_d
    iput-wide v3, v1, Lcom/google/android/gms/internal/ads/ys;->r:J

    .line 614
    .line 615
    :cond_1a
    const/4 v3, 0x1

    .line 616
    iput-boolean v3, v1, Lcom/google/android/gms/internal/ads/ys;->s:Z

    .line 617
    .line 618
    invoke-virtual/range {p0 .. p1}, Lcom/google/android/gms/internal/ads/Jr;->k(Lcom/google/android/gms/internal/ads/xu;)V

    .line 619
    .line 620
    .line 621
    if-eqz v2, :cond_1b

    .line 622
    .line 623
    goto :goto_e

    .line 624
    :cond_1b
    iget-wide v5, v1, Lcom/google/android/gms/internal/ads/ys;->r:J

    .line 625
    .line 626
    :goto_e
    return-wide v5

    .line 627
    :cond_1c
    :try_start_9
    new-instance v0, Lcom/google/android/gms/internal/ads/ps;

    .line 628
    .line 629
    invoke-direct {v0, v5, v9}, Lcom/google/android/gms/internal/ads/ot;-><init>(ILjava/lang/Exception;)V

    .line 630
    .line 631
    .line 632
    throw v0

    .line 633
    :cond_1d
    new-instance v0, Lcom/google/android/gms/internal/ads/ps;

    .line 634
    .line 635
    invoke-direct {v0, v5, v9}, Lcom/google/android/gms/internal/ads/ot;-><init>(ILjava/lang/Exception;)V

    .line 636
    .line 637
    .line 638
    throw v0

    .line 639
    :cond_1e
    new-instance v0, Lcom/google/android/gms/internal/ads/ps;

    .line 640
    .line 641
    new-instance v3, Ljava/io/IOException;

    .line 642
    .line 643
    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 644
    .line 645
    .line 646
    move-result-object v4

    .line 647
    invoke-virtual {v2, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 648
    .line 649
    .line 650
    move-result-object v2

    .line 651
    invoke-direct {v3, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V
    :try_end_9
    .catch Lcom/google/android/gms/internal/ads/ps; {:try_start_9 .. :try_end_9} :catch_7
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_6

    .line 652
    .line 653
    .line 654
    const/16 v6, 0x7d0

    .line 655
    .line 656
    :try_start_a
    invoke-direct {v0, v6, v3}, Lcom/google/android/gms/internal/ads/ot;-><init>(ILjava/lang/Exception;)V

    .line 657
    .line 658
    .line 659
    throw v0
    :try_end_a
    .catch Lcom/google/android/gms/internal/ads/ps; {:try_start_a .. :try_end_a} :catch_7
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_8

    .line 660
    :catch_8
    move-exception v0

    .line 661
    :goto_f
    new-instance v2, Lcom/google/android/gms/internal/ads/ps;

    .line 662
    .line 663
    instance-of v3, v0, Ljava/io/FileNotFoundException;

    .line 664
    .line 665
    const/4 v4, 0x1

    .line 666
    if-eq v4, v3, :cond_1f

    .line 667
    .line 668
    const/16 v3, 0x7d0

    .line 669
    .line 670
    goto :goto_10

    .line 671
    :cond_1f
    const/16 v3, 0x7d5

    .line 672
    .line 673
    :goto_10
    invoke-direct {v2, v3, v0}, Lcom/google/android/gms/internal/ads/ot;-><init>(ILjava/lang/Exception;)V

    .line 674
    .line 675
    .line 676
    throw v2

    .line 677
    :goto_11
    throw v0

    .line 678
    nop

    .line 679
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
.end method

.method public final e([BII)I
    .locals 9

    .line 1
    const-wide/16 v0, -0x1

    .line 2
    .line 3
    const/16 v2, 0x7d0

    .line 4
    .line 5
    const/4 v3, -0x1

    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    const/4 v6, 0x0

    .line 9
    iget v7, p0, Lcom/google/android/gms/internal/ads/ys;->o:I

    .line 10
    .line 11
    packed-switch v7, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    if-nez p3, :cond_0

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    goto :goto_2

    .line 18
    :cond_0
    iget-wide v6, p0, Lcom/google/android/gms/internal/ads/ys;->r:J

    .line 19
    .line 20
    cmp-long v8, v6, v4

    .line 21
    .line 22
    if-eqz v8, :cond_5

    .line 23
    .line 24
    cmp-long v4, v6, v0

    .line 25
    .line 26
    if-eqz v4, :cond_1

    .line 27
    .line 28
    int-to-long v4, p3

    .line 29
    :try_start_0
    invoke-static {v6, v7, v4, v5}, Ljava/lang/Math;->min(JJ)J

    .line 30
    .line 31
    .line 32
    move-result-wide v4

    .line 33
    long-to-int p3, v4

    .line 34
    goto :goto_0

    .line 35
    :catch_0
    move-exception p1

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    :goto_0
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/ys;->q:Ljava/io/FileInputStream;

    .line 38
    .line 39
    sget v5, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 40
    .line 41
    invoke-virtual {v4, p1, p2, p3}, Ljava/io/InputStream;->read([BII)I

    .line 42
    .line 43
    .line 44
    move-result p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    if-ne p1, v3, :cond_3

    .line 46
    .line 47
    iget-wide p1, p0, Lcom/google/android/gms/internal/ads/ys;->r:J

    .line 48
    .line 49
    cmp-long p3, p1, v0

    .line 50
    .line 51
    if-nez p3, :cond_2

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    new-instance p1, Lcom/google/android/gms/internal/ads/Uy;

    .line 55
    .line 56
    new-instance p2, Ljava/io/EOFException;

    .line 57
    .line 58
    invoke-direct {p2}, Ljava/io/EOFException;-><init>()V

    .line 59
    .line 60
    .line 61
    const-string p3, "End of stream reached having not read sufficient data."

    .line 62
    .line 63
    invoke-direct {p1, p3, p2, v2}, Lcom/google/android/gms/internal/ads/ot;-><init>(Ljava/lang/String;Ljava/lang/Exception;I)V

    .line 64
    .line 65
    .line 66
    throw p1

    .line 67
    :cond_3
    iget-wide p2, p0, Lcom/google/android/gms/internal/ads/ys;->r:J

    .line 68
    .line 69
    cmp-long v2, p2, v0

    .line 70
    .line 71
    if-eqz v2, :cond_4

    .line 72
    .line 73
    int-to-long v0, p1

    .line 74
    sub-long/2addr p2, v0

    .line 75
    iput-wide p2, p0, Lcom/google/android/gms/internal/ads/ys;->r:J

    .line 76
    .line 77
    :cond_4
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/ads/Jr;->y(I)V

    .line 78
    .line 79
    .line 80
    move v3, p1

    .line 81
    goto :goto_2

    .line 82
    :goto_1
    new-instance p2, Lcom/google/android/gms/internal/ads/Uy;

    .line 83
    .line 84
    const/4 p3, 0x0

    .line 85
    invoke-direct {p2, p3, p1, v2}, Lcom/google/android/gms/internal/ads/ot;-><init>(Ljava/lang/String;Ljava/lang/Exception;I)V

    .line 86
    .line 87
    .line 88
    throw p2

    .line 89
    :cond_5
    :goto_2
    return v3

    .line 90
    :pswitch_0
    if-nez p3, :cond_6

    .line 91
    .line 92
    const/4 v3, 0x0

    .line 93
    goto :goto_5

    .line 94
    :cond_6
    iget-wide v6, p0, Lcom/google/android/gms/internal/ads/ys;->r:J

    .line 95
    .line 96
    cmp-long v8, v6, v4

    .line 97
    .line 98
    if-eqz v8, :cond_a

    .line 99
    .line 100
    cmp-long v4, v6, v0

    .line 101
    .line 102
    if-eqz v4, :cond_7

    .line 103
    .line 104
    int-to-long v4, p3

    .line 105
    :try_start_1
    invoke-static {v6, v7, v4, v5}, Ljava/lang/Math;->min(JJ)J

    .line 106
    .line 107
    .line 108
    move-result-wide v4

    .line 109
    long-to-int p3, v4

    .line 110
    goto :goto_3

    .line 111
    :catch_1
    move-exception p1

    .line 112
    goto :goto_4

    .line 113
    :cond_7
    :goto_3
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/ys;->q:Ljava/io/FileInputStream;

    .line 114
    .line 115
    sget v5, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 116
    .line 117
    invoke-virtual {v4, p1, p2, p3}, Ljava/io/FileInputStream;->read([BII)I

    .line 118
    .line 119
    .line 120
    move-result p1
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 121
    if-ne p1, v3, :cond_8

    .line 122
    .line 123
    goto :goto_5

    .line 124
    :cond_8
    iget-wide p2, p0, Lcom/google/android/gms/internal/ads/ys;->r:J

    .line 125
    .line 126
    cmp-long v2, p2, v0

    .line 127
    .line 128
    if-eqz v2, :cond_9

    .line 129
    .line 130
    int-to-long v0, p1

    .line 131
    sub-long/2addr p2, v0

    .line 132
    iput-wide p2, p0, Lcom/google/android/gms/internal/ads/ys;->r:J

    .line 133
    .line 134
    :cond_9
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/ads/Jr;->y(I)V

    .line 135
    .line 136
    .line 137
    move v3, p1

    .line 138
    goto :goto_5

    .line 139
    :goto_4
    new-instance p2, Lcom/google/android/gms/internal/ads/ps;

    .line 140
    .line 141
    invoke-direct {p2, v2, p1}, Lcom/google/android/gms/internal/ads/ot;-><init>(ILjava/lang/Exception;)V

    .line 142
    .line 143
    .line 144
    throw p2

    .line 145
    :cond_a
    :goto_5
    return v3

    .line 146
    nop

    .line 147
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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

.method public final f()Landroid/net/Uri;
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/ys;->o:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ys;->u:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/google/android/gms/internal/ads/xu;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/xu;->a:Landroid/net/Uri;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    return-object v0

    .line 17
    :pswitch_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ys;->u:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Landroid/net/Uri;

    .line 20
    .line 21
    return-object v0

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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

.method public final j()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/ys;->o:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/ys;->u:Ljava/lang/Object;

    .line 8
    .line 9
    const/16 v1, 0x7d0

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    :try_start_0
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/ys;->q:Ljava/io/FileInputStream;

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v3

    .line 21
    goto :goto_4

    .line 22
    :catch_0
    move-exception v3

    .line 23
    goto :goto_3

    .line 24
    :cond_0
    :goto_0
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/ys;->q:Ljava/io/FileInputStream;

    .line 25
    .line 26
    :try_start_1
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/ys;->p:Landroid/content/res/AssetFileDescriptor;

    .line 27
    .line 28
    if-eqz v3, :cond_1

    .line 29
    .line 30
    invoke-virtual {v3}, Landroid/content/res/AssetFileDescriptor;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :catch_1
    move-exception v3

    .line 35
    goto :goto_2

    .line 36
    :cond_1
    :goto_1
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/ys;->p:Landroid/content/res/AssetFileDescriptor;

    .line 37
    .line 38
    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/ys;->s:Z

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    iput-boolean v2, p0, Lcom/google/android/gms/internal/ads/ys;->s:Z

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/Jr;->g()V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-void

    .line 48
    :goto_2
    :try_start_2
    new-instance v4, Lcom/google/android/gms/internal/ads/Uy;

    .line 49
    .line 50
    invoke-direct {v4, v0, v3, v1}, Lcom/google/android/gms/internal/ads/ot;-><init>(Ljava/lang/String;Ljava/lang/Exception;I)V

    .line 51
    .line 52
    .line 53
    throw v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 54
    :catchall_1
    move-exception v1

    .line 55
    goto :goto_7

    .line 56
    :goto_3
    :try_start_3
    new-instance v4, Lcom/google/android/gms/internal/ads/Uy;

    .line 57
    .line 58
    invoke-direct {v4, v0, v3, v1}, Lcom/google/android/gms/internal/ads/ot;-><init>(Ljava/lang/String;Ljava/lang/Exception;I)V

    .line 59
    .line 60
    .line 61
    throw v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 62
    :goto_4
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/ys;->q:Ljava/io/FileInputStream;

    .line 63
    .line 64
    :try_start_4
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/ys;->p:Landroid/content/res/AssetFileDescriptor;

    .line 65
    .line 66
    if-eqz v4, :cond_3

    .line 67
    .line 68
    invoke-virtual {v4}, Landroid/content/res/AssetFileDescriptor;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 69
    .line 70
    .line 71
    goto :goto_5

    .line 72
    :catch_2
    move-exception v3

    .line 73
    goto :goto_6

    .line 74
    :cond_3
    :goto_5
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/ys;->p:Landroid/content/res/AssetFileDescriptor;

    .line 75
    .line 76
    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/ys;->s:Z

    .line 77
    .line 78
    if-eqz v0, :cond_4

    .line 79
    .line 80
    iput-boolean v2, p0, Lcom/google/android/gms/internal/ads/ys;->s:Z

    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/Jr;->g()V

    .line 83
    .line 84
    .line 85
    :cond_4
    throw v3

    .line 86
    :goto_6
    :try_start_5
    new-instance v4, Lcom/google/android/gms/internal/ads/Uy;

    .line 87
    .line 88
    invoke-direct {v4, v0, v3, v1}, Lcom/google/android/gms/internal/ads/ot;-><init>(Ljava/lang/String;Ljava/lang/Exception;I)V

    .line 89
    .line 90
    .line 91
    throw v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 92
    :goto_7
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/ys;->p:Landroid/content/res/AssetFileDescriptor;

    .line 93
    .line 94
    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/ys;->s:Z

    .line 95
    .line 96
    if-eqz v0, :cond_5

    .line 97
    .line 98
    iput-boolean v2, p0, Lcom/google/android/gms/internal/ads/ys;->s:Z

    .line 99
    .line 100
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/Jr;->g()V

    .line 101
    .line 102
    .line 103
    :cond_5
    throw v1

    .line 104
    :pswitch_0
    const/4 v0, 0x0

    .line 105
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/ys;->u:Ljava/lang/Object;

    .line 106
    .line 107
    const/16 v1, 0x7d0

    .line 108
    .line 109
    const/4 v2, 0x0

    .line 110
    :try_start_6
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/ys;->q:Ljava/io/FileInputStream;

    .line 111
    .line 112
    if-eqz v3, :cond_6

    .line 113
    .line 114
    invoke-virtual {v3}, Ljava/io/FileInputStream;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_3
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 115
    .line 116
    .line 117
    goto :goto_8

    .line 118
    :catchall_2
    move-exception v3

    .line 119
    goto :goto_c

    .line 120
    :catch_3
    move-exception v3

    .line 121
    goto :goto_b

    .line 122
    :cond_6
    :goto_8
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/ys;->q:Ljava/io/FileInputStream;

    .line 123
    .line 124
    :try_start_7
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/ys;->p:Landroid/content/res/AssetFileDescriptor;

    .line 125
    .line 126
    if-eqz v3, :cond_7

    .line 127
    .line 128
    invoke-virtual {v3}, Landroid/content/res/AssetFileDescriptor;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_4
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 129
    .line 130
    .line 131
    goto :goto_9

    .line 132
    :catch_4
    move-exception v3

    .line 133
    goto :goto_a

    .line 134
    :cond_7
    :goto_9
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/ys;->p:Landroid/content/res/AssetFileDescriptor;

    .line 135
    .line 136
    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/ys;->s:Z

    .line 137
    .line 138
    if-eqz v0, :cond_8

    .line 139
    .line 140
    iput-boolean v2, p0, Lcom/google/android/gms/internal/ads/ys;->s:Z

    .line 141
    .line 142
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/Jr;->g()V

    .line 143
    .line 144
    .line 145
    :cond_8
    return-void

    .line 146
    :goto_a
    :try_start_8
    new-instance v4, Lcom/google/android/gms/internal/ads/ps;

    .line 147
    .line 148
    invoke-direct {v4, v1, v3}, Lcom/google/android/gms/internal/ads/ot;-><init>(ILjava/lang/Exception;)V

    .line 149
    .line 150
    .line 151
    throw v4
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 152
    :catchall_3
    move-exception v1

    .line 153
    goto :goto_f

    .line 154
    :goto_b
    :try_start_9
    new-instance v4, Lcom/google/android/gms/internal/ads/ps;

    .line 155
    .line 156
    invoke-direct {v4, v1, v3}, Lcom/google/android/gms/internal/ads/ot;-><init>(ILjava/lang/Exception;)V

    .line 157
    .line 158
    .line 159
    throw v4
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 160
    :goto_c
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/ys;->q:Ljava/io/FileInputStream;

    .line 161
    .line 162
    :try_start_a
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/ys;->p:Landroid/content/res/AssetFileDescriptor;

    .line 163
    .line 164
    if-eqz v4, :cond_9

    .line 165
    .line 166
    invoke-virtual {v4}, Landroid/content/res/AssetFileDescriptor;->close()V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_5
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 167
    .line 168
    .line 169
    goto :goto_d

    .line 170
    :catch_5
    move-exception v3

    .line 171
    goto :goto_e

    .line 172
    :cond_9
    :goto_d
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/ys;->p:Landroid/content/res/AssetFileDescriptor;

    .line 173
    .line 174
    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/ys;->s:Z

    .line 175
    .line 176
    if-eqz v0, :cond_a

    .line 177
    .line 178
    iput-boolean v2, p0, Lcom/google/android/gms/internal/ads/ys;->s:Z

    .line 179
    .line 180
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/Jr;->g()V

    .line 181
    .line 182
    .line 183
    :cond_a
    throw v3

    .line 184
    :goto_e
    :try_start_b
    new-instance v4, Lcom/google/android/gms/internal/ads/ps;

    .line 185
    .line 186
    invoke-direct {v4, v1, v3}, Lcom/google/android/gms/internal/ads/ot;-><init>(ILjava/lang/Exception;)V

    .line 187
    .line 188
    .line 189
    throw v4
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    .line 190
    :goto_f
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/ys;->p:Landroid/content/res/AssetFileDescriptor;

    .line 191
    .line 192
    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/ys;->s:Z

    .line 193
    .line 194
    if-eqz v0, :cond_b

    .line 195
    .line 196
    iput-boolean v2, p0, Lcom/google/android/gms/internal/ads/ys;->s:Z

    .line 197
    .line 198
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/Jr;->g()V

    .line 199
    .line 200
    .line 201
    :cond_b
    throw v1

    .line 202
    nop

    .line 203
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
