.class public final Lcom/bumptech/glide/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/ComponentCallbacks2;


# static fields
.field public static volatile r:Lcom/bumptech/glide/c;

.field public static volatile s:Z


# instance fields
.field public final k:La1/a;

.field public final l:Lb1/e;

.field public final m:Lcom/bumptech/glide/g;

.field public final n:La1/f;

.field public final o:Lcom/bumptech/glide/manager/p;

.field public final p:Lcom/bumptech/glide/manager/d;

.field public final q:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Landroid/content/Context;LZ0/m;Lb1/e;La1/a;La1/f;Lcom/bumptech/glide/manager/p;Lcom/bumptech/glide/manager/d;ILcom/bumptech/glide/b;Lr/e;Ljava/util/List;Ljava/util/List;Lcom/bumptech/glide/module/AppGlideModule;LI0/j;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/bumptech/glide/c;->q:Ljava/util/ArrayList;

    .line 10
    .line 11
    iput-object p4, p0, Lcom/bumptech/glide/c;->k:La1/a;

    .line 12
    .line 13
    iput-object p5, p0, Lcom/bumptech/glide/c;->n:La1/f;

    .line 14
    .line 15
    iput-object p3, p0, Lcom/bumptech/glide/c;->l:Lb1/e;

    .line 16
    .line 17
    iput-object p6, p0, Lcom/bumptech/glide/c;->o:Lcom/bumptech/glide/manager/p;

    .line 18
    .line 19
    iput-object p7, p0, Lcom/bumptech/glide/c;->p:Lcom/bumptech/glide/manager/d;

    .line 20
    .line 21
    new-instance p4, LV0/b;

    .line 22
    .line 23
    invoke-direct {p4, p0, p12, p13}, LV0/b;-><init>(Lcom/bumptech/glide/c;Ljava/util/List;Lcom/bumptech/glide/module/AppGlideModule;)V

    .line 24
    .line 25
    .line 26
    move-object p3, p5

    .line 27
    new-instance p5, Lcom/bumptech/glide/manager/e;

    .line 28
    .line 29
    const/16 p6, 0x13

    .line 30
    .line 31
    invoke-direct {p5, p6}, Lcom/bumptech/glide/manager/e;-><init>(I)V

    .line 32
    .line 33
    .line 34
    move-object p6, p9

    .line 35
    move-object p9, p2

    .line 36
    move-object p2, p1

    .line 37
    new-instance p1, Lcom/bumptech/glide/g;

    .line 38
    .line 39
    move-object p7, p11

    .line 40
    move p11, p8

    .line 41
    move-object p8, p7

    .line 42
    move-object p7, p10

    .line 43
    move-object p10, p14

    .line 44
    invoke-direct/range {p1 .. p11}, Lcom/bumptech/glide/g;-><init>(Landroid/content/Context;La1/f;LV0/b;Lcom/bumptech/glide/manager/e;Lcom/bumptech/glide/b;Lr/e;Ljava/util/List;LZ0/m;LI0/j;I)V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, Lcom/bumptech/glide/c;->m:Lcom/bumptech/glide/g;

    .line 48
    .line 49
    return-void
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
.end method

.method public static b(Landroid/content/Context;)Lcom/bumptech/glide/c;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    sget-object v2, Lcom/bumptech/glide/c;->r:Lcom/bumptech/glide/c;

    .line 4
    .line 5
    if-nez v2, :cond_2

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    :try_start_0
    const-class v3, Lcom/bumptech/glide/GeneratedAppGlideModuleImpl;

    .line 12
    .line 13
    new-array v4, v1, [Ljava/lang/Class;

    .line 14
    .line 15
    const-class v5, Landroid/content/Context;

    .line 16
    .line 17
    aput-object v5, v4, v0

    .line 18
    .line 19
    invoke-virtual {v3, v4}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    new-array v4, v1, [Ljava/lang/Object;

    .line 28
    .line 29
    aput-object v2, v4, v0

    .line 30
    .line 31
    invoke-virtual {v3, v4}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Lcom/bumptech/glide/GeneratedAppGlideModule;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catch_0
    move-exception p0

    .line 39
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 40
    .line 41
    const-string v1, "GeneratedAppGlideModuleImpl is implemented incorrectly. If you\'ve manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation."

    .line 42
    .line 43
    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    throw v0

    .line 47
    :catch_1
    move-exception p0

    .line 48
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string v1, "GeneratedAppGlideModuleImpl is implemented incorrectly. If you\'ve manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation."

    .line 51
    .line 52
    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    throw v0

    .line 56
    :catch_2
    move-exception p0

    .line 57
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string v1, "GeneratedAppGlideModuleImpl is implemented incorrectly. If you\'ve manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation."

    .line 60
    .line 61
    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    throw v0

    .line 65
    :catch_3
    move-exception p0

    .line 66
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 67
    .line 68
    const-string v1, "GeneratedAppGlideModuleImpl is implemented incorrectly. If you\'ve manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation."

    .line 69
    .line 70
    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 71
    .line 72
    .line 73
    throw v0

    .line 74
    :catch_4
    const-string v2, "Glide"

    .line 75
    .line 76
    const/4 v3, 0x5

    .line 77
    invoke-static {v2, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 78
    .line 79
    .line 80
    const/4 v2, 0x0

    .line 81
    :goto_0
    const-class v3, Lcom/bumptech/glide/c;

    .line 82
    .line 83
    monitor-enter v3

    .line 84
    :try_start_1
    sget-object v4, Lcom/bumptech/glide/c;->r:Lcom/bumptech/glide/c;

    .line 85
    .line 86
    if-nez v4, :cond_1

    .line 87
    .line 88
    sget-boolean v4, Lcom/bumptech/glide/c;->s:Z

    .line 89
    .line 90
    if-nez v4, :cond_0

    .line 91
    .line 92
    sput-boolean v1, Lcom/bumptech/glide/c;->s:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 93
    .line 94
    :try_start_2
    invoke-static {p0, v2}, Lcom/bumptech/glide/c;->d(Landroid/content/Context;Lcom/bumptech/glide/GeneratedAppGlideModule;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 95
    .line 96
    .line 97
    :try_start_3
    sput-boolean v0, Lcom/bumptech/glide/c;->s:Z

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :catchall_0
    move-exception p0

    .line 101
    sput-boolean v0, Lcom/bumptech/glide/c;->s:Z

    .line 102
    .line 103
    throw p0

    .line 104
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 105
    .line 106
    const-string v0, "Glide has been called recursively, this is probably an internal library error!"

    .line 107
    .line 108
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw p0

    .line 112
    :cond_1
    :goto_1
    monitor-exit v3

    .line 113
    goto :goto_2

    .line 114
    :catchall_1
    move-exception p0

    .line 115
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 116
    throw p0

    .line 117
    :cond_2
    :goto_2
    sget-object p0, Lcom/bumptech/glide/c;->r:Lcom/bumptech/glide/c;

    .line 118
    .line 119
    return-object p0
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

.method public static c(Landroid/content/Context;)Lcom/bumptech/glide/manager/p;
    .locals 1

    .line 1
    const-string v0, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed)."

    .line 2
    .line 3
    invoke-static {p0, v0}, Ls1/f;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/bumptech/glide/c;->b(Landroid/content/Context;)Lcom/bumptech/glide/c;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    iget-object p0, p0, Lcom/bumptech/glide/c;->o:Lcom/bumptech/glide/manager/p;

    .line 11
    .line 12
    return-object p0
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
.end method

.method public static d(Landroid/content/Context;Lcom/bumptech/glide/GeneratedAppGlideModule;)V
    .locals 25

    .line 1
    move-object/from16 v13, p1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x4

    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x2

    .line 7
    new-instance v4, Lcom/bumptech/glide/f;

    .line 8
    .line 9
    invoke-direct {v4}, Lcom/bumptech/glide/f;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v5

    .line 16
    sget-object v6, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 17
    .line 18
    const/4 v7, 0x0

    .line 19
    if-eqz v13, :cond_1

    .line 20
    .line 21
    invoke-virtual {v13}, Lcom/bumptech/glide/module/AppGlideModule;->isManifestParsingEnabled()Z

    .line 22
    .line 23
    .line 24
    move-result v8

    .line 25
    if-eqz v8, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object v12, v6

    .line 29
    goto :goto_4

    .line 30
    :cond_1
    :goto_0
    const-string v6, "ManifestParser"

    .line 31
    .line 32
    invoke-static {v6, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 33
    .line 34
    .line 35
    new-instance v8, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    :try_start_0
    invoke-virtual {v5}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 41
    .line 42
    .line 43
    move-result-object v9

    .line 44
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v10

    .line 48
    const/16 v11, 0x80

    .line 49
    .line 50
    invoke-virtual {v9, v10, v11}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 51
    .line 52
    .line 53
    move-result-object v9

    .line 54
    if-eqz v9, :cond_6

    .line 55
    .line 56
    iget-object v10, v9, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 57
    .line 58
    if-nez v10, :cond_2

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_2
    invoke-static {v6, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 62
    .line 63
    .line 64
    move-result v10

    .line 65
    if-eqz v10, :cond_3

    .line 66
    .line 67
    iget-object v10, v9, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 68
    .line 69
    invoke-static {v10}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    :cond_3
    iget-object v10, v9, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 73
    .line 74
    invoke-virtual {v10}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 75
    .line 76
    .line 77
    move-result-object v10

    .line 78
    invoke-interface {v10}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 79
    .line 80
    .line 81
    move-result-object v10

    .line 82
    :goto_1
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 83
    .line 84
    .line 85
    move-result v11

    .line 86
    if-eqz v11, :cond_5

    .line 87
    .line 88
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v11

    .line 92
    check-cast v11, Ljava/lang/String;

    .line 93
    .line 94
    const-string v12, "GlideModule"

    .line 95
    .line 96
    iget-object v14, v9, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 97
    .line 98
    invoke-virtual {v14, v11}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v14

    .line 102
    invoke-virtual {v12, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v12

    .line 106
    if-nez v12, :cond_4

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_4
    invoke-static {v11}, Landroid/support/v4/media/session/i;->z(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    throw v7

    .line 113
    :cond_5
    invoke-static {v6, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 114
    .line 115
    .line 116
    goto :goto_3

    .line 117
    :cond_6
    :goto_2
    invoke-static {v6, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 118
    .line 119
    .line 120
    goto :goto_3

    .line 121
    :catch_0
    const/4 v9, 0x6

    .line 122
    invoke-static {v6, v9}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 123
    .line 124
    .line 125
    :goto_3
    move-object v12, v8

    .line 126
    :goto_4
    if-eqz v13, :cond_8

    .line 127
    .line 128
    invoke-virtual {v13}, Lcom/bumptech/glide/GeneratedAppGlideModule;->getExcludedModuleClasses()Ljava/util/Set;

    .line 129
    .line 130
    .line 131
    move-result-object v6

    .line 132
    invoke-interface {v6}, Ljava/util/Set;->isEmpty()Z

    .line 133
    .line 134
    .line 135
    move-result v6

    .line 136
    if-nez v6, :cond_8

    .line 137
    .line 138
    invoke-virtual {v13}, Lcom/bumptech/glide/GeneratedAppGlideModule;->getExcludedModuleClasses()Ljava/util/Set;

    .line 139
    .line 140
    .line 141
    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 142
    .line 143
    .line 144
    move-result-object v6

    .line 145
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 146
    .line 147
    .line 148
    move-result v8

    .line 149
    if-nez v8, :cond_7

    .line 150
    .line 151
    goto :goto_5

    .line 152
    :cond_7
    invoke-static {v6}, Lk0/a;->m(Ljava/util/Iterator;)Ljava/lang/ClassCastException;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    throw v0

    .line 157
    :cond_8
    :goto_5
    const-string v6, "Glide"

    .line 158
    .line 159
    invoke-static {v6, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 160
    .line 161
    .line 162
    move-result v6

    .line 163
    if-eqz v6, :cond_a

    .line 164
    .line 165
    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 170
    .line 171
    .line 172
    move-result v8

    .line 173
    if-nez v8, :cond_9

    .line 174
    .line 175
    goto :goto_6

    .line 176
    :cond_9
    invoke-static {v6}, Lk0/a;->m(Ljava/util/Iterator;)Ljava/lang/ClassCastException;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    throw v0

    .line 181
    :cond_a
    :goto_6
    if-eqz v13, :cond_b

    .line 182
    .line 183
    invoke-virtual {v13}, Lcom/bumptech/glide/GeneratedAppGlideModule;->getRequestManagerFactory()Lcom/bumptech/glide/manager/o;

    .line 184
    .line 185
    .line 186
    move-result-object v7

    .line 187
    :cond_b
    iput-object v7, v4, Lcom/bumptech/glide/f;->n:Lcom/bumptech/glide/manager/o;

    .line 188
    .line 189
    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 190
    .line 191
    .line 192
    move-result-object v6

    .line 193
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 194
    .line 195
    .line 196
    move-result v7

    .line 197
    if-nez v7, :cond_23

    .line 198
    .line 199
    if-eqz v13, :cond_c

    .line 200
    .line 201
    invoke-virtual {v13, v5, v4}, Lcom/bumptech/glide/module/AppGlideModule;->applyOptions(Landroid/content/Context;Lcom/bumptech/glide/f;)V

    .line 202
    .line 203
    .line 204
    :cond_c
    iget-object v6, v4, Lcom/bumptech/glide/f;->g:Lc1/e;

    .line 205
    .line 206
    if-nez v6, :cond_f

    .line 207
    .line 208
    new-instance v6, Lc1/b;

    .line 209
    .line 210
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 211
    .line 212
    .line 213
    sget v7, Lc1/e;->m:I

    .line 214
    .line 215
    if-nez v7, :cond_d

    .line 216
    .line 217
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 218
    .line 219
    .line 220
    move-result-object v7

    .line 221
    invoke-virtual {v7}, Ljava/lang/Runtime;->availableProcessors()I

    .line 222
    .line 223
    .line 224
    move-result v7

    .line 225
    invoke-static {v1, v7}, Ljava/lang/Math;->min(II)I

    .line 226
    .line 227
    .line 228
    move-result v7

    .line 229
    sput v7, Lc1/e;->m:I

    .line 230
    .line 231
    :cond_d
    sget v15, Lc1/e;->m:I

    .line 232
    .line 233
    const-string v7, "source"

    .line 234
    .line 235
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 236
    .line 237
    .line 238
    move-result v8

    .line 239
    if-nez v8, :cond_e

    .line 240
    .line 241
    new-instance v14, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 242
    .line 243
    sget-object v19, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 244
    .line 245
    new-instance v20, Ljava/util/concurrent/PriorityBlockingQueue;

    .line 246
    .line 247
    invoke-direct/range {v20 .. v20}, Ljava/util/concurrent/PriorityBlockingQueue;-><init>()V

    .line 248
    .line 249
    .line 250
    new-instance v8, Lc1/c;

    .line 251
    .line 252
    invoke-direct {v8, v6, v7, v0}, Lc1/c;-><init>(Lc1/b;Ljava/lang/String;Z)V

    .line 253
    .line 254
    .line 255
    const-wide/16 v17, 0x0

    .line 256
    .line 257
    move/from16 v16, v15

    .line 258
    .line 259
    move-object/from16 v21, v8

    .line 260
    .line 261
    invoke-direct/range {v14 .. v21}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 262
    .line 263
    .line 264
    new-instance v6, Lc1/e;

    .line 265
    .line 266
    invoke-direct {v6, v14}, Lc1/e;-><init>(Ljava/util/concurrent/ThreadPoolExecutor;)V

    .line 267
    .line 268
    .line 269
    iput-object v6, v4, Lcom/bumptech/glide/f;->g:Lc1/e;

    .line 270
    .line 271
    goto :goto_7

    .line 272
    :cond_e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 273
    .line 274
    const-string v1, "Name must be non-null and non-empty, but given: source"

    .line 275
    .line 276
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    throw v0

    .line 280
    :cond_f
    :goto_7
    iget-object v6, v4, Lcom/bumptech/glide/f;->h:Lc1/e;

    .line 281
    .line 282
    if-nez v6, :cond_11

    .line 283
    .line 284
    sget v6, Lc1/e;->m:I

    .line 285
    .line 286
    new-instance v6, Lc1/b;

    .line 287
    .line 288
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 289
    .line 290
    .line 291
    const-string v7, "disk-cache"

    .line 292
    .line 293
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 294
    .line 295
    .line 296
    move-result v8

    .line 297
    if-nez v8, :cond_10

    .line 298
    .line 299
    new-instance v14, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 300
    .line 301
    sget-object v19, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 302
    .line 303
    new-instance v20, Ljava/util/concurrent/PriorityBlockingQueue;

    .line 304
    .line 305
    invoke-direct/range {v20 .. v20}, Ljava/util/concurrent/PriorityBlockingQueue;-><init>()V

    .line 306
    .line 307
    .line 308
    new-instance v8, Lc1/c;

    .line 309
    .line 310
    const/4 v15, 0x1

    .line 311
    invoke-direct {v8, v6, v7, v15}, Lc1/c;-><init>(Lc1/b;Ljava/lang/String;Z)V

    .line 312
    .line 313
    .line 314
    const-wide/16 v17, 0x0

    .line 315
    .line 316
    move/from16 v16, v15

    .line 317
    .line 318
    move-object/from16 v21, v8

    .line 319
    .line 320
    invoke-direct/range {v14 .. v21}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 321
    .line 322
    .line 323
    new-instance v6, Lc1/e;

    .line 324
    .line 325
    invoke-direct {v6, v14}, Lc1/e;-><init>(Ljava/util/concurrent/ThreadPoolExecutor;)V

    .line 326
    .line 327
    .line 328
    iput-object v6, v4, Lcom/bumptech/glide/f;->h:Lc1/e;

    .line 329
    .line 330
    goto :goto_8

    .line 331
    :cond_10
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 332
    .line 333
    const-string v1, "Name must be non-null and non-empty, but given: disk-cache"

    .line 334
    .line 335
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    throw v0

    .line 339
    :cond_11
    :goto_8
    iget-object v6, v4, Lcom/bumptech/glide/f;->o:Lc1/e;

    .line 340
    .line 341
    if-nez v6, :cond_15

    .line 342
    .line 343
    sget v6, Lc1/e;->m:I

    .line 344
    .line 345
    if-nez v6, :cond_12

    .line 346
    .line 347
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 348
    .line 349
    .line 350
    move-result-object v6

    .line 351
    invoke-virtual {v6}, Ljava/lang/Runtime;->availableProcessors()I

    .line 352
    .line 353
    .line 354
    move-result v6

    .line 355
    invoke-static {v1, v6}, Ljava/lang/Math;->min(II)I

    .line 356
    .line 357
    .line 358
    move-result v6

    .line 359
    sput v6, Lc1/e;->m:I

    .line 360
    .line 361
    :cond_12
    sget v6, Lc1/e;->m:I

    .line 362
    .line 363
    const/4 v7, 0x1

    .line 364
    if-lt v6, v1, :cond_13

    .line 365
    .line 366
    const/4 v15, 0x2

    .line 367
    goto :goto_9

    .line 368
    :cond_13
    const/4 v15, 0x1

    .line 369
    :goto_9
    new-instance v6, Lc1/b;

    .line 370
    .line 371
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 372
    .line 373
    .line 374
    const-string v8, "animation"

    .line 375
    .line 376
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 377
    .line 378
    .line 379
    move-result v9

    .line 380
    if-nez v9, :cond_14

    .line 381
    .line 382
    new-instance v14, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 383
    .line 384
    sget-object v19, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 385
    .line 386
    new-instance v20, Ljava/util/concurrent/PriorityBlockingQueue;

    .line 387
    .line 388
    invoke-direct/range {v20 .. v20}, Ljava/util/concurrent/PriorityBlockingQueue;-><init>()V

    .line 389
    .line 390
    .line 391
    new-instance v9, Lc1/c;

    .line 392
    .line 393
    invoke-direct {v9, v6, v8, v7}, Lc1/c;-><init>(Lc1/b;Ljava/lang/String;Z)V

    .line 394
    .line 395
    .line 396
    const-wide/16 v17, 0x0

    .line 397
    .line 398
    move/from16 v16, v15

    .line 399
    .line 400
    move-object/from16 v21, v9

    .line 401
    .line 402
    invoke-direct/range {v14 .. v21}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 403
    .line 404
    .line 405
    new-instance v6, Lc1/e;

    .line 406
    .line 407
    invoke-direct {v6, v14}, Lc1/e;-><init>(Ljava/util/concurrent/ThreadPoolExecutor;)V

    .line 408
    .line 409
    .line 410
    iput-object v6, v4, Lcom/bumptech/glide/f;->o:Lc1/e;

    .line 411
    .line 412
    goto :goto_a

    .line 413
    :cond_14
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 414
    .line 415
    const-string v1, "Name must be non-null and non-empty, but given: animation"

    .line 416
    .line 417
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 418
    .line 419
    .line 420
    throw v0

    .line 421
    :cond_15
    :goto_a
    iget-object v6, v4, Lcom/bumptech/glide/f;->j:LI2/F;

    .line 422
    .line 423
    if-nez v6, :cond_1a

    .line 424
    .line 425
    new-instance v6, Lb1/f;

    .line 426
    .line 427
    invoke-direct {v6, v5}, Lb1/f;-><init>(Landroid/content/Context;)V

    .line 428
    .line 429
    .line 430
    new-instance v7, LI2/F;

    .line 431
    .line 432
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 433
    .line 434
    .line 435
    iget-object v8, v6, Lb1/f;->a:Landroid/content/Context;

    .line 436
    .line 437
    iget-object v9, v6, Lb1/f;->b:Landroid/app/ActivityManager;

    .line 438
    .line 439
    invoke-virtual {v9}, Landroid/app/ActivityManager;->isLowRamDevice()Z

    .line 440
    .line 441
    .line 442
    move-result v10

    .line 443
    if-eqz v10, :cond_16

    .line 444
    .line 445
    const/high16 v10, 0x200000

    .line 446
    .line 447
    goto :goto_b

    .line 448
    :cond_16
    const/high16 v10, 0x400000

    .line 449
    .line 450
    :goto_b
    iput v10, v7, LI2/F;->c:I

    .line 451
    .line 452
    invoke-virtual {v9}, Landroid/app/ActivityManager;->getMemoryClass()I

    .line 453
    .line 454
    .line 455
    move-result v11

    .line 456
    const/high16 v14, 0x100000

    .line 457
    .line 458
    mul-int v11, v11, v14

    .line 459
    .line 460
    invoke-virtual {v9}, Landroid/app/ActivityManager;->isLowRamDevice()Z

    .line 461
    .line 462
    .line 463
    move-result v14

    .line 464
    int-to-float v11, v11

    .line 465
    if-eqz v14, :cond_17

    .line 466
    .line 467
    const v14, 0x3ea8f5c3    # 0.33f

    .line 468
    .line 469
    .line 470
    goto :goto_c

    .line 471
    :cond_17
    const v14, 0x3ecccccd    # 0.4f

    .line 472
    .line 473
    .line 474
    :goto_c
    mul-float v11, v11, v14

    .line 475
    .line 476
    invoke-static {v11}, Ljava/lang/Math;->round(F)I

    .line 477
    .line 478
    .line 479
    move-result v11

    .line 480
    iget-object v14, v6, Lb1/f;->c:Lf5/h;

    .line 481
    .line 482
    iget-object v14, v14, Lf5/h;->l:Ljava/lang/Object;

    .line 483
    .line 484
    check-cast v14, Landroid/util/DisplayMetrics;

    .line 485
    .line 486
    iget v15, v14, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 487
    .line 488
    iget v14, v14, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 489
    .line 490
    mul-int v15, v15, v14

    .line 491
    .line 492
    mul-int/lit8 v15, v15, 0x4

    .line 493
    .line 494
    int-to-float v1, v15

    .line 495
    iget v6, v6, Lb1/f;->d:F

    .line 496
    .line 497
    mul-float v14, v1, v6

    .line 498
    .line 499
    invoke-static {v14}, Ljava/lang/Math;->round(F)I

    .line 500
    .line 501
    .line 502
    move-result v14

    .line 503
    const/high16 v15, 0x40000000    # 2.0f

    .line 504
    .line 505
    mul-float v1, v1, v15

    .line 506
    .line 507
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 508
    .line 509
    .line 510
    move-result v1

    .line 511
    const/high16 p0, 0x40000000    # 2.0f

    .line 512
    .line 513
    sub-int v15, v11, v10

    .line 514
    .line 515
    add-int v3, v1, v14

    .line 516
    .line 517
    if-gt v3, v15, :cond_18

    .line 518
    .line 519
    iput v1, v7, LI2/F;->b:I

    .line 520
    .line 521
    iput v14, v7, LI2/F;->a:I

    .line 522
    .line 523
    goto :goto_d

    .line 524
    :cond_18
    int-to-float v1, v15

    .line 525
    add-float v15, v6, p0

    .line 526
    .line 527
    div-float/2addr v1, v15

    .line 528
    mul-float v15, v1, p0

    .line 529
    .line 530
    invoke-static {v15}, Ljava/lang/Math;->round(F)I

    .line 531
    .line 532
    .line 533
    move-result v3

    .line 534
    iput v3, v7, LI2/F;->b:I

    .line 535
    .line 536
    mul-float v1, v1, v6

    .line 537
    .line 538
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 539
    .line 540
    .line 541
    move-result v1

    .line 542
    iput v1, v7, LI2/F;->a:I

    .line 543
    .line 544
    :goto_d
    const-string v1, "MemorySizeCalculator"

    .line 545
    .line 546
    invoke-static {v1, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 547
    .line 548
    .line 549
    move-result v1

    .line 550
    if-eqz v1, :cond_19

    .line 551
    .line 552
    iget v1, v7, LI2/F;->b:I

    .line 553
    .line 554
    int-to-long v1, v1

    .line 555
    invoke-static {v8, v1, v2}, Landroid/text/format/Formatter;->formatFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 556
    .line 557
    .line 558
    iget v1, v7, LI2/F;->a:I

    .line 559
    .line 560
    int-to-long v1, v1

    .line 561
    invoke-static {v8, v1, v2}, Landroid/text/format/Formatter;->formatFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 562
    .line 563
    .line 564
    int-to-long v1, v10

    .line 565
    invoke-static {v8, v1, v2}, Landroid/text/format/Formatter;->formatFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    int-to-long v1, v11

    .line 569
    invoke-static {v8, v1, v2}, Landroid/text/format/Formatter;->formatFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 570
    .line 571
    .line 572
    invoke-virtual {v9}, Landroid/app/ActivityManager;->getMemoryClass()I

    .line 573
    .line 574
    .line 575
    invoke-virtual {v9}, Landroid/app/ActivityManager;->isLowRamDevice()Z

    .line 576
    .line 577
    .line 578
    :cond_19
    iput-object v7, v4, Lcom/bumptech/glide/f;->j:LI2/F;

    .line 579
    .line 580
    :cond_1a
    iget-object v1, v4, Lcom/bumptech/glide/f;->k:Lcom/bumptech/glide/manager/d;

    .line 581
    .line 582
    if-nez v1, :cond_1b

    .line 583
    .line 584
    new-instance v1, Lcom/bumptech/glide/manager/d;

    .line 585
    .line 586
    invoke-direct {v1, v0}, Lcom/bumptech/glide/manager/d;-><init>(I)V

    .line 587
    .line 588
    .line 589
    iput-object v1, v4, Lcom/bumptech/glide/f;->k:Lcom/bumptech/glide/manager/d;

    .line 590
    .line 591
    :cond_1b
    iget-object v1, v4, Lcom/bumptech/glide/f;->d:La1/a;

    .line 592
    .line 593
    if-nez v1, :cond_1d

    .line 594
    .line 595
    iget-object v1, v4, Lcom/bumptech/glide/f;->j:LI2/F;

    .line 596
    .line 597
    iget v1, v1, LI2/F;->a:I

    .line 598
    .line 599
    if-lez v1, :cond_1c

    .line 600
    .line 601
    new-instance v2, La1/g;

    .line 602
    .line 603
    int-to-long v6, v1

    .line 604
    invoke-direct {v2, v6, v7}, La1/g;-><init>(J)V

    .line 605
    .line 606
    .line 607
    iput-object v2, v4, Lcom/bumptech/glide/f;->d:La1/a;

    .line 608
    .line 609
    goto :goto_e

    .line 610
    :cond_1c
    new-instance v1, LP2/e;

    .line 611
    .line 612
    const/16 v2, 0x16

    .line 613
    .line 614
    invoke-direct {v1, v2}, LP2/e;-><init>(I)V

    .line 615
    .line 616
    .line 617
    iput-object v1, v4, Lcom/bumptech/glide/f;->d:La1/a;

    .line 618
    .line 619
    :cond_1d
    :goto_e
    iget-object v1, v4, Lcom/bumptech/glide/f;->e:La1/f;

    .line 620
    .line 621
    if-nez v1, :cond_1e

    .line 622
    .line 623
    new-instance v1, La1/f;

    .line 624
    .line 625
    iget-object v2, v4, Lcom/bumptech/glide/f;->j:LI2/F;

    .line 626
    .line 627
    iget v2, v2, LI2/F;->c:I

    .line 628
    .line 629
    invoke-direct {v1, v2}, La1/f;-><init>(I)V

    .line 630
    .line 631
    .line 632
    iput-object v1, v4, Lcom/bumptech/glide/f;->e:La1/f;

    .line 633
    .line 634
    :cond_1e
    iget-object v1, v4, Lcom/bumptech/glide/f;->f:Lb1/e;

    .line 635
    .line 636
    if-nez v1, :cond_1f

    .line 637
    .line 638
    new-instance v1, Lb1/e;

    .line 639
    .line 640
    iget-object v2, v4, Lcom/bumptech/glide/f;->j:LI2/F;

    .line 641
    .line 642
    iget v2, v2, LI2/F;->b:I

    .line 643
    .line 644
    int-to-long v2, v2

    .line 645
    const/4 v6, 0x2

    .line 646
    invoke-direct {v1, v6, v2, v3}, Lcom/google/android/gms/ads/internal/util/x;-><init>(IJ)V

    .line 647
    .line 648
    .line 649
    iput-object v1, v4, Lcom/bumptech/glide/f;->f:Lb1/e;

    .line 650
    .line 651
    :cond_1f
    iget-object v1, v4, Lcom/bumptech/glide/f;->i:Landroidx/media/j;

    .line 652
    .line 653
    if-nez v1, :cond_20

    .line 654
    .line 655
    new-instance v1, Landroidx/media/j;

    .line 656
    .line 657
    invoke-direct {v1, v5}, Landroidx/media/j;-><init>(Landroid/content/Context;)V

    .line 658
    .line 659
    .line 660
    iput-object v1, v4, Lcom/bumptech/glide/f;->i:Landroidx/media/j;

    .line 661
    .line 662
    :cond_20
    iget-object v1, v4, Lcom/bumptech/glide/f;->c:LZ0/m;

    .line 663
    .line 664
    if-nez v1, :cond_21

    .line 665
    .line 666
    new-instance v14, LZ0/m;

    .line 667
    .line 668
    iget-object v15, v4, Lcom/bumptech/glide/f;->f:Lb1/e;

    .line 669
    .line 670
    iget-object v1, v4, Lcom/bumptech/glide/f;->i:Landroidx/media/j;

    .line 671
    .line 672
    iget-object v2, v4, Lcom/bumptech/glide/f;->h:Lc1/e;

    .line 673
    .line 674
    iget-object v3, v4, Lcom/bumptech/glide/f;->g:Lc1/e;

    .line 675
    .line 676
    new-instance v6, Lc1/e;

    .line 677
    .line 678
    new-instance v16, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 679
    .line 680
    sget-object v21, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 681
    .line 682
    new-instance v22, Ljava/util/concurrent/SynchronousQueue;

    .line 683
    .line 684
    invoke-direct/range {v22 .. v22}, Ljava/util/concurrent/SynchronousQueue;-><init>()V

    .line 685
    .line 686
    .line 687
    new-instance v7, Lc1/c;

    .line 688
    .line 689
    new-instance v8, Lc1/b;

    .line 690
    .line 691
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 692
    .line 693
    .line 694
    const-string v9, "source-unlimited"

    .line 695
    .line 696
    invoke-direct {v7, v8, v9, v0}, Lc1/c;-><init>(Lc1/b;Ljava/lang/String;Z)V

    .line 697
    .line 698
    .line 699
    sget-wide v19, Lc1/e;->l:J

    .line 700
    .line 701
    const/16 v17, 0x0

    .line 702
    .line 703
    const v18, 0x7fffffff

    .line 704
    .line 705
    .line 706
    move-object/from16 v23, v7

    .line 707
    .line 708
    invoke-direct/range {v16 .. v23}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 709
    .line 710
    .line 711
    move-object/from16 v0, v16

    .line 712
    .line 713
    invoke-direct {v6, v0}, Lc1/e;-><init>(Ljava/util/concurrent/ThreadPoolExecutor;)V

    .line 714
    .line 715
    .line 716
    iget-object v0, v4, Lcom/bumptech/glide/f;->o:Lc1/e;

    .line 717
    .line 718
    move-object/from16 v20, v0

    .line 719
    .line 720
    move-object/from16 v16, v1

    .line 721
    .line 722
    move-object/from16 v17, v2

    .line 723
    .line 724
    move-object/from16 v18, v3

    .line 725
    .line 726
    move-object/from16 v19, v6

    .line 727
    .line 728
    invoke-direct/range {v14 .. v20}, LZ0/m;-><init>(Lb1/e;Landroidx/media/j;Lc1/e;Lc1/e;Lc1/e;Lc1/e;)V

    .line 729
    .line 730
    .line 731
    iput-object v14, v4, Lcom/bumptech/glide/f;->c:LZ0/m;

    .line 732
    .line 733
    :cond_21
    iget-object v0, v4, Lcom/bumptech/glide/f;->p:Ljava/util/List;

    .line 734
    .line 735
    if-nez v0, :cond_22

    .line 736
    .line 737
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 738
    .line 739
    iput-object v0, v4, Lcom/bumptech/glide/f;->p:Ljava/util/List;

    .line 740
    .line 741
    goto :goto_f

    .line 742
    :cond_22
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 743
    .line 744
    .line 745
    move-result-object v0

    .line 746
    iput-object v0, v4, Lcom/bumptech/glide/f;->p:Ljava/util/List;

    .line 747
    .line 748
    :goto_f
    iget-object v0, v4, Lcom/bumptech/glide/f;->b:LJ0/f;

    .line 749
    .line 750
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 751
    .line 752
    .line 753
    new-instance v14, LI0/j;

    .line 754
    .line 755
    invoke-direct {v14, v0}, LI0/j;-><init>(LJ0/f;)V

    .line 756
    .line 757
    .line 758
    new-instance v6, Lcom/bumptech/glide/manager/p;

    .line 759
    .line 760
    iget-object v0, v4, Lcom/bumptech/glide/f;->n:Lcom/bumptech/glide/manager/o;

    .line 761
    .line 762
    invoke-direct {v6, v0}, Lcom/bumptech/glide/manager/p;-><init>(Lcom/bumptech/glide/manager/o;)V

    .line 763
    .line 764
    .line 765
    new-instance v0, Lcom/bumptech/glide/c;

    .line 766
    .line 767
    iget-object v2, v4, Lcom/bumptech/glide/f;->c:LZ0/m;

    .line 768
    .line 769
    iget-object v3, v4, Lcom/bumptech/glide/f;->f:Lb1/e;

    .line 770
    .line 771
    iget-object v1, v4, Lcom/bumptech/glide/f;->d:La1/a;

    .line 772
    .line 773
    move-object v7, v1

    .line 774
    move-object v1, v5

    .line 775
    iget-object v5, v4, Lcom/bumptech/glide/f;->e:La1/f;

    .line 776
    .line 777
    move-object v8, v7

    .line 778
    iget-object v7, v4, Lcom/bumptech/glide/f;->k:Lcom/bumptech/glide/manager/d;

    .line 779
    .line 780
    iget-object v9, v4, Lcom/bumptech/glide/f;->m:Lcom/bumptech/glide/b;

    .line 781
    .line 782
    iget-object v10, v4, Lcom/bumptech/glide/f;->a:Lr/e;

    .line 783
    .line 784
    iget-object v11, v4, Lcom/bumptech/glide/f;->p:Ljava/util/List;

    .line 785
    .line 786
    iget v4, v4, Lcom/bumptech/glide/f;->l:I

    .line 787
    .line 788
    move-object/from16 v24, v8

    .line 789
    .line 790
    move v8, v4

    .line 791
    move-object/from16 v4, v24

    .line 792
    .line 793
    invoke-direct/range {v0 .. v14}, Lcom/bumptech/glide/c;-><init>(Landroid/content/Context;LZ0/m;Lb1/e;La1/a;La1/f;Lcom/bumptech/glide/manager/p;Lcom/bumptech/glide/manager/d;ILcom/bumptech/glide/b;Lr/e;Ljava/util/List;Ljava/util/List;Lcom/bumptech/glide/module/AppGlideModule;LI0/j;)V

    .line 794
    .line 795
    .line 796
    invoke-virtual {v1, v0}, Landroid/content/Context;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    .line 797
    .line 798
    .line 799
    sput-object v0, Lcom/bumptech/glide/c;->r:Lcom/bumptech/glide/c;

    .line 800
    .line 801
    return-void

    .line 802
    :cond_23
    invoke-static {v6}, Lk0/a;->m(Ljava/util/Iterator;)Ljava/lang/ClassCastException;

    .line 803
    .line 804
    .line 805
    move-result-object v0

    .line 806
    throw v0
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
.end method

.method public static g(Landroid/content/Context;)Lcom/bumptech/glide/o;
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/bumptech/glide/c;->c(Landroid/content/Context;)Lcom/bumptech/glide/manager/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/manager/p;->c(Landroid/content/Context;)Lcom/bumptech/glide/o;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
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
.end method

.method public static h(Landroid/widget/ImageView;)Lcom/bumptech/glide/o;
    .locals 13

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/bumptech/glide/c;->c(Landroid/content/Context;)Lcom/bumptech/glide/manager/p;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Ls1/m;->a:[C

    .line 13
    .line 14
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x1

    .line 24
    if-ne v1, v2, :cond_0

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v1, 0x0

    .line 29
    :goto_0
    if-nez v1, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/manager/p;->c(Landroid/content/Context;)Lcom/bumptech/glide/o;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const-string v2, "Unable to obtain a request manager for a view without a Context"

    .line 49
    .line 50
    invoke-static {v1, v2}, Ls1/f;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-static {v1}, Lcom/bumptech/glide/manager/p;->a(Landroid/content/Context;)Landroid/app/Activity;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    if-nez v1, :cond_2

    .line 62
    .line 63
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/manager/p;->c(Landroid/content/Context;)Lcom/bumptech/glide/o;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    return-object p0

    .line 76
    :cond_2
    instance-of v2, v1, Landroidx/fragment/app/FragmentActivity;

    .line 77
    .line 78
    if-eqz v2, :cond_a

    .line 79
    .line 80
    check-cast v1, Landroidx/fragment/app/FragmentActivity;

    .line 81
    .line 82
    iget-object v2, v0, Lcom/bumptech/glide/manager/p;->m:Lr/e;

    .line 83
    .line 84
    invoke-virtual {v2}, Lr/j;->clear()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1}, Landroidx/fragment/app/FragmentActivity;->B()Landroidx/fragment/app/B;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    iget-object v5, v5, Landroidx/fragment/app/B;->c:Lg2/e;

    .line 92
    .line 93
    invoke-virtual {v5}, Lg2/e;->w()Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    check-cast v5, Ljava/util/List;

    .line 98
    .line 99
    invoke-static {v5, v2}, Lcom/bumptech/glide/manager/p;->b(Ljava/util/List;Lr/e;)V

    .line 100
    .line 101
    .line 102
    const v5, 0x1020002

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1, v5}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    const/4 v6, 0x0

    .line 110
    :goto_1
    invoke-virtual {p0, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v7

    .line 114
    if-nez v7, :cond_4

    .line 115
    .line 116
    invoke-virtual {v2, p0}, Lr/j;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v6

    .line 120
    check-cast v6, Landroidx/fragment/app/o;

    .line 121
    .line 122
    if-eqz v6, :cond_3

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 126
    .line 127
    .line 128
    move-result-object v7

    .line 129
    instance-of v7, v7, Landroid/view/View;

    .line 130
    .line 131
    if-eqz v7, :cond_4

    .line 132
    .line 133
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    check-cast p0, Landroid/view/View;

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_4
    :goto_2
    invoke-virtual {v2}, Lr/j;->clear()V

    .line 141
    .line 142
    .line 143
    if-eqz v6, :cond_9

    .line 144
    .line 145
    invoke-virtual {v6}, Landroidx/fragment/app/o;->m()Landroid/content/Context;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    const-string v1, "You cannot start a load on a fragment before it is attached or after it is destroyed"

    .line 150
    .line 151
    invoke-static {p0, v1}, Ls1/f;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    if-ne p0, v1, :cond_5

    .line 163
    .line 164
    const/4 p0, 0x1

    .line 165
    goto :goto_3

    .line 166
    :cond_5
    const/4 p0, 0x0

    .line 167
    :goto_3
    if-nez p0, :cond_6

    .line 168
    .line 169
    invoke-virtual {v6}, Landroidx/fragment/app/o;->m()Landroid/content/Context;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/manager/p;->c(Landroid/content/Context;)Lcom/bumptech/glide/o;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    return-object p0

    .line 182
    :cond_6
    invoke-virtual {v6}, Landroidx/fragment/app/o;->k()Landroidx/fragment/app/FragmentActivity;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    if-eqz p0, :cond_7

    .line 187
    .line 188
    iget-object p0, v0, Lcom/bumptech/glide/manager/p;->n:Lcom/bumptech/glide/manager/i;

    .line 189
    .line 190
    invoke-virtual {v6}, Landroidx/fragment/app/o;->k()Landroidx/fragment/app/FragmentActivity;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    invoke-interface {p0, v1}, Lcom/bumptech/glide/manager/i;->a(Landroidx/fragment/app/FragmentActivity;)V

    .line 195
    .line 196
    .line 197
    :cond_7
    invoke-virtual {v6}, Landroidx/fragment/app/o;->l()Landroidx/fragment/app/B;

    .line 198
    .line 199
    .line 200
    move-result-object v11

    .line 201
    invoke-virtual {v6}, Landroidx/fragment/app/o;->m()Landroid/content/Context;

    .line 202
    .line 203
    .line 204
    move-result-object v8

    .line 205
    invoke-virtual {v8}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 206
    .line 207
    .line 208
    move-result-object p0

    .line 209
    invoke-static {p0}, Lcom/bumptech/glide/c;->b(Landroid/content/Context;)Lcom/bumptech/glide/c;

    .line 210
    .line 211
    .line 212
    move-result-object v9

    .line 213
    iget-object v10, v6, Landroidx/fragment/app/o;->W:Landroidx/lifecycle/t;

    .line 214
    .line 215
    iget-object p0, v6, Landroidx/fragment/app/o;->D:Landroidx/fragment/app/p;

    .line 216
    .line 217
    if-eqz p0, :cond_8

    .line 218
    .line 219
    iget-boolean p0, v6, Landroidx/fragment/app/o;->v:Z

    .line 220
    .line 221
    if-eqz p0, :cond_8

    .line 222
    .line 223
    iget-boolean p0, v6, Landroidx/fragment/app/o;->J:Z

    .line 224
    .line 225
    if-nez p0, :cond_8

    .line 226
    .line 227
    iget-object p0, v6, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 228
    .line 229
    if-eqz p0, :cond_8

    .line 230
    .line 231
    invoke-virtual {p0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    if-eqz p0, :cond_8

    .line 236
    .line 237
    iget-object p0, v6, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 238
    .line 239
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 240
    .line 241
    .line 242
    move-result p0

    .line 243
    if-nez p0, :cond_8

    .line 244
    .line 245
    const/4 v12, 0x1

    .line 246
    goto :goto_4

    .line 247
    :cond_8
    const/4 v12, 0x0

    .line 248
    :goto_4
    iget-object v7, v0, Lcom/bumptech/glide/manager/p;->o:Lcom/bumptech/glide/manager/m;

    .line 249
    .line 250
    invoke-virtual/range {v7 .. v12}, Lcom/bumptech/glide/manager/m;->a(Landroid/content/Context;Lcom/bumptech/glide/c;Landroidx/lifecycle/t;Landroidx/fragment/app/B;Z)Lcom/bumptech/glide/o;

    .line 251
    .line 252
    .line 253
    move-result-object p0

    .line 254
    return-object p0

    .line 255
    :cond_9
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/manager/p;->d(Landroidx/fragment/app/FragmentActivity;)Lcom/bumptech/glide/o;

    .line 256
    .line 257
    .line 258
    move-result-object p0

    .line 259
    return-object p0

    .line 260
    :cond_a
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 261
    .line 262
    .line 263
    move-result-object p0

    .line 264
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 265
    .line 266
    .line 267
    move-result-object p0

    .line 268
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/manager/p;->c(Landroid/content/Context;)Lcom/bumptech/glide/o;

    .line 269
    .line 270
    .line 271
    move-result-object p0

    .line 272
    return-object p0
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


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    invoke-static {}, Ls1/m;->a()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iget-object v2, p0, Lcom/bumptech/glide/c;->l:Lb1/e;

    .line 7
    .line 8
    invoke-virtual {v2, v0, v1}, Lcom/google/android/gms/ads/internal/util/x;->g(J)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/bumptech/glide/c;->k:La1/a;

    .line 12
    .line 13
    invoke-interface {v0}, La1/a;->f()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/bumptech/glide/c;->n:La1/f;

    .line 17
    .line 18
    invoke-virtual {v0}, La1/f;->a()V

    .line 19
    .line 20
    .line 21
    return-void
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

.method public final e(I)V
    .locals 5

    .line 1
    invoke-static {}, Ls1/m;->a()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/bumptech/glide/c;->q:Ljava/util/ArrayList;

    .line 5
    .line 6
    monitor-enter v0

    .line 7
    :try_start_0
    iget-object v1, p0, Lcom/bumptech/glide/c;->q:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x0

    .line 14
    :goto_0
    if-ge v3, v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    add-int/lit8 v3, v3, 0x1

    .line 21
    .line 22
    check-cast v4, Lcom/bumptech/glide/o;

    .line 23
    .line 24
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception p1

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    iget-object v0, p0, Lcom/bumptech/glide/c;->l:Lb1/e;

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Lb1/e;->j(I)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/bumptech/glide/c;->k:La1/a;

    .line 37
    .line 38
    invoke-interface {v0, p1}, La1/a;->d(I)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/bumptech/glide/c;->n:La1/f;

    .line 42
    .line 43
    invoke-virtual {v0, p1}, La1/f;->i(I)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    throw p1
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

.method public final f(Lcom/bumptech/glide/o;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/c;->q:Ljava/util/ArrayList;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/bumptech/glide/c;->q:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lcom/bumptech/glide/c;->q:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    monitor-exit v0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string v1, "Cannot unregister not yet registered manager"

    .line 24
    .line 25
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p1

    .line 29
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    throw p1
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

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    return-void
.end method

.method public final onLowMemory()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/bumptech/glide/c;->a()V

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

.method public final onTrimMemory(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/c;->e(I)V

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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
