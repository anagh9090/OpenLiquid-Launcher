.class public final LM3/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:J

.field public final synthetic l:LA3/h;


# direct methods
.method public constructor <init>(LA3/h;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM3/b;->l:LA3/h;

    .line 5
    .line 6
    iput-wide p2, p0, LM3/b;->k:J

    .line 7
    .line 8
    return-void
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
.method public final run()V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, LM3/b;->l:LA3/h;

    .line 4
    .line 5
    iget-object v0, v0, LA3/h;->l:Ljava/lang/Object;

    .line 6
    .line 7
    move-object v2, v0

    .line 8
    check-cast v2, LM3/c;

    .line 9
    .line 10
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    new-instance v3, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    sget-object v0, Landroid/provider/ContactsContract$CommonDataKinds$Phone;->CONTENT_URI:Landroid/net/Uri;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v4, "remove_duplicate_entries"

    .line 25
    .line 26
    const-string v5, "true"

    .line 27
    .line 28
    invoke-virtual {v0, v4, v5}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    const-string v10, "contact_last_updated_timestamp"

    .line 37
    .line 38
    const-string v11, "is_super_primary"

    .line 39
    .line 40
    const-string v6, "contact_id"

    .line 41
    .line 42
    const-string v7, "display_name"

    .line 43
    .line 44
    const-string v8, "data1"

    .line 45
    .line 46
    const-string v9, "photo_thumb_uri"

    .line 47
    .line 48
    const-string v12, "is_primary"

    .line 49
    .line 50
    const-string v13, "_id"

    .line 51
    .line 52
    filled-new-array/range {v6 .. v13}, [Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    const-string v9, "display_name COLLATE LOCALIZED ASC, contact_id ASC, is_super_primary DESC, is_primary DESC, _id ASC"

    .line 57
    .line 58
    const/4 v10, 0x0

    .line 59
    :try_start_0
    iget-object v4, v2, LM3/c;->a:Landroid/content/ContentResolver;

    .line 60
    .line 61
    const/4 v7, 0x0

    .line 62
    const/4 v8, 0x0

    .line 63
    invoke-virtual/range {v4 .. v9}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 64
    .line 65
    .line 66
    move-result-object v4
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 67
    if-nez v4, :cond_1

    .line 68
    .line 69
    if-eqz v4, :cond_8

    .line 70
    .line 71
    :cond_0
    :goto_0
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 72
    .line 73
    .line 74
    goto/16 :goto_8

    .line 75
    .line 76
    :cond_1
    :try_start_1
    const-string v0, "contact_id"

    .line 77
    .line 78
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    const-string v5, "display_name"

    .line 83
    .line 84
    invoke-interface {v4, v5}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    const-string v6, "data1"

    .line 89
    .line 90
    invoke-interface {v4, v6}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    const-string v7, "photo_thumb_uri"

    .line 95
    .line 96
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 97
    .line 98
    .line 99
    move-result v7

    .line 100
    const-string v8, "contact_last_updated_timestamp"

    .line 101
    .line 102
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 103
    .line 104
    .line 105
    move-result v8

    .line 106
    if-ltz v0, :cond_0

    .line 107
    .line 108
    if-ltz v5, :cond_0

    .line 109
    .line 110
    if-gez v6, :cond_2

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_2
    const-wide/high16 v11, -0x8000000000000000L

    .line 114
    .line 115
    :cond_3
    :goto_1
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    .line 116
    .line 117
    .line 118
    move-result v9

    .line 119
    if-eqz v9, :cond_0

    .line 120
    .line 121
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 122
    .line 123
    .line 124
    move-result-wide v14

    .line 125
    cmp-long v9, v14, v11

    .line 126
    .line 127
    if-nez v9, :cond_4

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_4
    invoke-interface {v4, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v16

    .line 134
    invoke-interface {v4, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v17

    .line 138
    if-eqz v17, :cond_3

    .line 139
    .line 140
    invoke-virtual/range {v17 .. v17}, Ljava/lang/String;->isEmpty()Z

    .line 141
    .line 142
    .line 143
    move-result v9

    .line 144
    if-eqz v9, :cond_5

    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_5
    if-ltz v7, :cond_6

    .line 148
    .line 149
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v9

    .line 153
    if-eqz v9, :cond_6

    .line 154
    .line 155
    invoke-virtual {v9}, Ljava/lang/String;->isEmpty()Z

    .line 156
    .line 157
    .line 158
    move-result v11

    .line 159
    if-nez v11, :cond_6

    .line 160
    .line 161
    invoke-static {v9}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 162
    .line 163
    .line 164
    move-result-object v9

    .line 165
    move-object/from16 v18, v9

    .line 166
    .line 167
    goto :goto_2

    .line 168
    :catchall_0
    move-exception v0

    .line 169
    move-object v10, v4

    .line 170
    goto :goto_9

    .line 171
    :catch_0
    move-exception v0

    .line 172
    move-object v10, v4

    .line 173
    goto :goto_5

    .line 174
    :catch_1
    move-exception v0

    .line 175
    move-object v10, v4

    .line 176
    goto :goto_7

    .line 177
    :cond_6
    move-object/from16 v18, v10

    .line 178
    .line 179
    :goto_2
    if-ltz v8, :cond_7

    .line 180
    .line 181
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 182
    .line 183
    .line 184
    move-result-wide v11

    .line 185
    :goto_3
    move-wide/from16 v19, v11

    .line 186
    .line 187
    goto :goto_4

    .line 188
    :cond_7
    const-wide/16 v11, 0x0

    .line 189
    .line 190
    goto :goto_3

    .line 191
    :goto_4
    new-instance v13, LN3/a;

    .line 192
    .line 193
    invoke-direct/range {v13 .. v20}, LN3/a;-><init>(JLjava/lang/String;Ljava/lang/String;Landroid/net/Uri;J)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v3, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 197
    .line 198
    .line 199
    move-wide v11, v14

    .line 200
    goto :goto_1

    .line 201
    :catchall_1
    move-exception v0

    .line 202
    goto :goto_9

    .line 203
    :catch_2
    move-exception v0

    .line 204
    goto :goto_5

    .line 205
    :catch_3
    move-exception v0

    .line 206
    goto :goto_7

    .line 207
    :goto_5
    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 208
    .line 209
    .line 210
    if-eqz v10, :cond_8

    .line 211
    .line 212
    :goto_6
    invoke-interface {v10}, Landroid/database/Cursor;->close()V

    .line 213
    .line 214
    .line 215
    goto :goto_8

    .line 216
    :goto_7
    :try_start_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 217
    .line 218
    .line 219
    if-eqz v10, :cond_8

    .line 220
    .line 221
    goto :goto_6

    .line 222
    :cond_8
    :goto_8
    iget-object v0, v2, LM3/c;->c:Landroid/os/Handler;

    .line 223
    .line 224
    new-instance v2, LA1/d;

    .line 225
    .line 226
    const/16 v4, 0xc

    .line 227
    .line 228
    const/4 v5, 0x0

    .line 229
    invoke-direct {v2, v1, v3, v4, v5}, LA1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 233
    .line 234
    .line 235
    return-void

    .line 236
    :goto_9
    if-eqz v10, :cond_9

    .line 237
    .line 238
    invoke-interface {v10}, Landroid/database/Cursor;->close()V

    .line 239
    .line 240
    .line 241
    :cond_9
    throw v0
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
