.class public final Lcom/anagh/openliquid/internal/i3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Landroid/graphics/Bitmap;

.field public final synthetic m:Lcom/anagh/openliquid/internal/j3;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/j3;Landroid/graphics/Bitmap;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/anagh/openliquid/internal/i3;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/i3;->m:Lcom/anagh/openliquid/internal/j3;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/i3;->l:Landroid/graphics/Bitmap;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i3;->m:Lcom/anagh/openliquid/internal/j3;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/os/AsyncTask;->isCancelled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i3;->m:Lcom/anagh/openliquid/internal/j3;

    .line 10
    .line 11
    iget-object v1, v0, Lcom/anagh/openliquid/internal/j3;->i:Lcom/anagh/openliquid/internal/l3;

    .line 12
    .line 13
    iget-object v2, v0, Lcom/anagh/openliquid/internal/j3;->a:Lcom/anagh/openliquid/internal/k3;

    .line 14
    .line 15
    iget-object v0, v0, Lcom/anagh/openliquid/internal/j3;->g:[J

    .line 16
    .line 17
    iget-object v3, p0, Lcom/anagh/openliquid/internal/i3;->l:Landroid/graphics/Bitmap;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    new-instance v4, Landroid/content/ContentValues;

    .line 29
    .line 30
    invoke-direct {v4}, Landroid/content/ContentValues;-><init>()V

    .line 31
    .line 32
    .line 33
    iget-object v5, v2, Lw3/m;->a:Landroid/content/ComponentName;

    .line 34
    .line 35
    invoke-virtual {v5}, Landroid/content/ComponentName;->flattenToShortString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    const-string v6, "componentName"

    .line 40
    .line 41
    invoke-virtual {v4, v6, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget-object v5, v1, Lcom/anagh/openliquid/internal/l3;->e:Lcom/anagh/openliquid/internal/compat/r;

    .line 45
    .line 46
    iget-object v6, v2, Lw3/m;->b:Lcom/anagh/openliquid/internal/compat/q;

    .line 47
    .line 48
    invoke-virtual {v5, v6}, Lcom/anagh/openliquid/internal/compat/r;->f(Lcom/anagh/openliquid/internal/compat/q;)J

    .line 49
    .line 50
    .line 51
    move-result-wide v5

    .line 52
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    const-string v6, "profileId"

    .line 57
    .line 58
    invoke-virtual {v4, v6, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 59
    .line 60
    .line 61
    const-string v5, "size"

    .line 62
    .line 63
    iget-object v6, v2, Lcom/anagh/openliquid/internal/k3;->d:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {v4, v5, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    iget-object v2, v2, Lw3/m;->a:Landroid/content/ComponentName;

    .line 69
    .line 70
    invoke-virtual {v2}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    const-string v5, "packageName"

    .line 75
    .line 76
    invoke-virtual {v4, v5, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    const/4 v2, 0x0

    .line 80
    aget-wide v5, v0, v2

    .line 81
    .line 82
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    const-string v5, "version"

    .line 87
    .line 88
    invoke-virtual {v4, v5, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 89
    .line 90
    .line 91
    const/4 v2, 0x1

    .line 92
    aget-wide v5, v0, v2

    .line 93
    .line 94
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    const-string v5, "lastUpdated"

    .line 99
    .line 100
    invoke-virtual {v4, v5, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 101
    .line 102
    .line 103
    const-string v0, "preview_bitmap"

    .line 104
    .line 105
    invoke-static {v3}, Lcom/anagh/openliquid/internal/f3;->s(Landroid/graphics/Bitmap;)[B

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    invoke-virtual {v4, v0, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 110
    .line 111
    .line 112
    iget-object v0, v1, Lcom/anagh/openliquid/internal/l3;->g:Lcom/anagh/openliquid/internal/h3;

    .line 113
    .line 114
    iget-boolean v1, v0, Lr0/n;->a:Z

    .line 115
    .line 116
    if-eqz v1, :cond_0

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_0
    :try_start_0
    iget-object v1, v0, Lr0/n;->c:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v1, Lcom/anagh/weather/g;

    .line 122
    .line 123
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    iget-object v3, v0, Lr0/n;->b:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast v3, Ljava/lang/String;

    .line 130
    .line 131
    const/4 v5, 0x0

    .line 132
    const/4 v6, 0x5

    .line 133
    invoke-virtual {v1, v3, v5, v4, v6}, Landroid/database/sqlite/SQLiteDatabase;->insertWithOnConflict(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;I)J
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_1

    .line 134
    .line 135
    .line 136
    goto :goto_0

    .line 137
    :catch_0
    iput-boolean v2, v0, Lr0/n;->a:Z

    .line 138
    .line 139
    :catch_1
    :goto_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i3;->m:Lcom/anagh/openliquid/internal/j3;

    .line 140
    .line 141
    iget-object v1, p0, Lcom/anagh/openliquid/internal/i3;->l:Landroid/graphics/Bitmap;

    .line 142
    .line 143
    iput-object v1, v0, Lcom/anagh/openliquid/internal/j3;->h:Landroid/graphics/Bitmap;

    .line 144
    .line 145
    return-void

    .line 146
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i3;->m:Lcom/anagh/openliquid/internal/j3;

    .line 147
    .line 148
    iget-object v0, v0, Lcom/anagh/openliquid/internal/j3;->i:Lcom/anagh/openliquid/internal/l3;

    .line 149
    .line 150
    iget-object v0, v0, Lcom/anagh/openliquid/internal/l3;->b:Ljava/util/Set;

    .line 151
    .line 152
    monitor-enter v0

    .line 153
    :try_start_1
    iget-object v1, p0, Lcom/anagh/openliquid/internal/i3;->m:Lcom/anagh/openliquid/internal/j3;

    .line 154
    .line 155
    iget-object v1, v1, Lcom/anagh/openliquid/internal/j3;->i:Lcom/anagh/openliquid/internal/l3;

    .line 156
    .line 157
    iget-object v1, v1, Lcom/anagh/openliquid/internal/l3;->b:Ljava/util/Set;

    .line 158
    .line 159
    iget-object v2, p0, Lcom/anagh/openliquid/internal/i3;->l:Landroid/graphics/Bitmap;

    .line 160
    .line 161
    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    monitor-exit v0

    .line 165
    return-void

    .line 166
    :catchall_0
    move-exception v1

    .line 167
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 168
    throw v1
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
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/i3;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i3;->m:Lcom/anagh/openliquid/internal/j3;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/anagh/openliquid/internal/j3;->i:Lcom/anagh/openliquid/internal/l3;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/anagh/openliquid/internal/l3;->b:Ljava/util/Set;

    .line 11
    .line 12
    monitor-enter v0

    .line 13
    :try_start_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/i3;->m:Lcom/anagh/openliquid/internal/j3;

    .line 14
    .line 15
    iget-object v1, v1, Lcom/anagh/openliquid/internal/j3;->i:Lcom/anagh/openliquid/internal/l3;

    .line 16
    .line 17
    iget-object v1, v1, Lcom/anagh/openliquid/internal/l3;->b:Ljava/util/Set;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/anagh/openliquid/internal/i3;->l:Landroid/graphics/Bitmap;

    .line 20
    .line 21
    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    monitor-exit v0

    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception v1

    .line 27
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    throw v1

    .line 29
    :pswitch_0
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/i3;->a()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
