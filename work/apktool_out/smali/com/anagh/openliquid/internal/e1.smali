.class public final Lcom/anagh/openliquid/internal/e1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lcom/anagh/openliquid/internal/compat/f;

.field public final b:Landroid/content/Intent;

.field public final c:Landroid/content/Context;

.field public final d:Landroid/content/Intent;

.field public final e:Ljava/lang/String;

.field public final f:Lcom/anagh/openliquid/internal/compat/q;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Lcom/anagh/openliquid/internal/e1;->b:Landroid/content/Intent;

    .line 3
    iput-object p1, p0, Lcom/anagh/openliquid/internal/e1;->c:Landroid/content/Context;

    .line 4
    const-string p1, "android.intent.extra.shortcut.INTENT"

    invoke-virtual {p2, p1}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroid/content/Intent;

    iput-object p1, p0, Lcom/anagh/openliquid/internal/e1;->d:Landroid/content/Intent;

    .line 5
    const-string p1, "android.intent.extra.shortcut.NAME"

    invoke-virtual {p2, p1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/anagh/openliquid/internal/e1;->e:Ljava/lang/String;

    .line 6
    invoke-static {}, Lcom/anagh/openliquid/internal/compat/q;->b()Lcom/anagh/openliquid/internal/compat/q;

    move-result-object p1

    iput-object p1, p0, Lcom/anagh/openliquid/internal/e1;->f:Lcom/anagh/openliquid/internal/compat/q;

    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, Lcom/anagh/openliquid/internal/e1;->a:Lcom/anagh/openliquid/internal/compat/f;

    return-void
.end method

.method public constructor <init>(Lcom/anagh/openliquid/internal/compat/f;Landroid/content/Context;)V
    .locals 1

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/anagh/openliquid/internal/e1;->b:Landroid/content/Intent;

    .line 10
    iput-object p2, p0, Lcom/anagh/openliquid/internal/e1;->c:Landroid/content/Context;

    .line 11
    iput-object p1, p0, Lcom/anagh/openliquid/internal/e1;->a:Lcom/anagh/openliquid/internal/compat/f;

    .line 12
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/compat/f;->f()Lcom/anagh/openliquid/internal/compat/q;

    move-result-object v0

    iput-object v0, p0, Lcom/anagh/openliquid/internal/e1;->f:Lcom/anagh/openliquid/internal/compat/q;

    .line 13
    invoke-static {p2, p1, v0}, Lcom/anagh/openliquid/internal/c;->h(Landroid/content/Context;Lcom/anagh/openliquid/internal/compat/f;Lcom/anagh/openliquid/internal/compat/q;)Landroid/content/Intent;

    move-result-object p2

    iput-object p2, p0, Lcom/anagh/openliquid/internal/e1;->d:Landroid/content/Intent;

    .line 14
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/compat/f;->e()Ljava/lang/CharSequence;

    move-result-object p1

    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/anagh/openliquid/internal/e1;->e:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/e1;->a:Lcom/anagh/openliquid/internal/compat/f;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object v2, p0, Lcom/anagh/openliquid/internal/e1;->c:Landroid/content/Context;

    .line 5
    .line 6
    const-string v3, "intent.launch"

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    iget-object v5, p0, Lcom/anagh/openliquid/internal/e1;->d:Landroid/content/Intent;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    :try_start_0
    new-instance v0, Lorg/json/JSONStringer;

    .line 14
    .line 15
    invoke-direct {v0}, Lorg/json/JSONStringer;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Lorg/json/JSONStringer;->object()Lorg/json/JSONStringer;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, v3}, Lorg/json/JSONStringer;->key(Ljava/lang/String;)Lorg/json/JSONStringer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v5, v4}, Landroid/content/Intent;->toUri(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v0, v3}, Lorg/json/JSONStringer;->value(Ljava/lang/Object;)Lorg/json/JSONStringer;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v3, "isAppShortcut"

    .line 35
    .line 36
    invoke-virtual {v0, v3}, Lorg/json/JSONStringer;->key(Ljava/lang/String;)Lorg/json/JSONStringer;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const/4 v3, 0x1

    .line 41
    invoke-virtual {v0, v3}, Lorg/json/JSONStringer;->value(Z)Lorg/json/JSONStringer;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const-string v3, "userHandle"

    .line 46
    .line 47
    invoke-virtual {v0, v3}, Lorg/json/JSONStringer;->key(Ljava/lang/String;)Lorg/json/JSONStringer;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {v2}, Lcom/anagh/openliquid/internal/compat/r;->e(Landroid/content/Context;)Lcom/anagh/openliquid/internal/compat/r;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    iget-object v3, p0, Lcom/anagh/openliquid/internal/e1;->f:Lcom/anagh/openliquid/internal/compat/q;

    .line 56
    .line 57
    invoke-virtual {v2, v3}, Lcom/anagh/openliquid/internal/compat/r;->f(Lcom/anagh/openliquid/internal/compat/q;)J

    .line 58
    .line 59
    .line 60
    move-result-wide v2

    .line 61
    invoke-virtual {v0, v2, v3}, Lorg/json/JSONStringer;->value(J)Lorg/json/JSONStringer;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0}, Lorg/json/JSONStringer;->endObject()Lorg/json/JSONStringer;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {v0}, Lorg/json/JSONStringer;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 73
    return-object v0

    .line 74
    :catch_0
    move-exception v0

    .line 75
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    return-object v1

    .line 79
    :cond_0
    invoke-virtual {v5}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    if-nez v0, :cond_1

    .line 84
    .line 85
    const-string v0, "android.intent.action.VIEW"

    .line 86
    .line 87
    invoke-virtual {v5, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_1
    invoke-virtual {v5}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    const-string v6, "android.intent.action.MAIN"

    .line 96
    .line 97
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_2

    .line 102
    .line 103
    invoke-virtual {v5}, Landroid/content/Intent;->getCategories()Ljava/util/Set;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    if-eqz v0, :cond_2

    .line 108
    .line 109
    invoke-virtual {v5}, Landroid/content/Intent;->getCategories()Ljava/util/Set;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    const-string v6, "android.intent.category.LAUNCHER"

    .line 114
    .line 115
    invoke-interface {v0, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-eqz v0, :cond_2

    .line 120
    .line 121
    const/high16 v0, 0x10200000

    .line 122
    .line 123
    invoke-virtual {v5, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 124
    .line 125
    .line 126
    :cond_2
    :goto_0
    sget-object v0, Lcom/anagh/openliquid/internal/InstallShortcutReceiver;->a:Ljava/lang/Object;

    .line 127
    .line 128
    iget-object v0, p0, Lcom/anagh/openliquid/internal/e1;->e:Ljava/lang/String;

    .line 129
    .line 130
    if-nez v0, :cond_3

    .line 131
    .line 132
    :try_start_1
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    invoke-virtual {v5}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    invoke-virtual {v0, v2, v4}, Landroid/content/pm/PackageManager;->getActivityInfo(Landroid/content/ComponentName;I)Landroid/content/pm/ActivityInfo;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    invoke-virtual {v2, v0}, Landroid/content/pm/PackageItemInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    .line 145
    .line 146
    .line 147
    move-result-object v0
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    .line 148
    goto :goto_1

    .line 149
    :catch_1
    const-string v0, ""

    .line 150
    .line 151
    :cond_3
    :goto_1
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    const-string v2, "android.intent.extra.shortcut.ICON"

    .line 156
    .line 157
    iget-object v6, p0, Lcom/anagh/openliquid/internal/e1;->b:Landroid/content/Intent;

    .line 158
    .line 159
    invoke-virtual {v6, v2}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    check-cast v2, Landroid/graphics/Bitmap;

    .line 164
    .line 165
    const-string v7, "android.intent.extra.shortcut.ICON_RESOURCE"

    .line 166
    .line 167
    invoke-virtual {v6, v7}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 168
    .line 169
    .line 170
    move-result-object v6

    .line 171
    check-cast v6, Landroid/content/Intent$ShortcutIconResource;

    .line 172
    .line 173
    :try_start_2
    new-instance v7, Lorg/json/JSONStringer;

    .line 174
    .line 175
    invoke-direct {v7}, Lorg/json/JSONStringer;-><init>()V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v7}, Lorg/json/JSONStringer;->object()Lorg/json/JSONStringer;

    .line 179
    .line 180
    .line 181
    move-result-object v7

    .line 182
    invoke-virtual {v7, v3}, Lorg/json/JSONStringer;->key(Ljava/lang/String;)Lorg/json/JSONStringer;

    .line 183
    .line 184
    .line 185
    move-result-object v3

    .line 186
    invoke-virtual {v5, v4}, Landroid/content/Intent;->toUri(I)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v5

    .line 190
    invoke-virtual {v3, v5}, Lorg/json/JSONStringer;->value(Ljava/lang/Object;)Lorg/json/JSONStringer;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    const-string v5, "name"

    .line 195
    .line 196
    invoke-virtual {v3, v5}, Lorg/json/JSONStringer;->key(Ljava/lang/String;)Lorg/json/JSONStringer;

    .line 197
    .line 198
    .line 199
    move-result-object v3

    .line 200
    invoke-virtual {v3, v0}, Lorg/json/JSONStringer;->value(Ljava/lang/Object;)Lorg/json/JSONStringer;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    if-eqz v2, :cond_4

    .line 205
    .line 206
    invoke-static {v2}, Lcom/anagh/openliquid/internal/f3;->s(Landroid/graphics/Bitmap;)[B

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    const-string v3, "icon"

    .line 211
    .line 212
    invoke-virtual {v0, v3}, Lorg/json/JSONStringer;->key(Ljava/lang/String;)Lorg/json/JSONStringer;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    array-length v3, v2

    .line 217
    invoke-static {v2, v4, v3, v4}, Landroid/util/Base64;->encodeToString([BIII)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    invoke-virtual {v0, v2}, Lorg/json/JSONStringer;->value(Ljava/lang/Object;)Lorg/json/JSONStringer;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    goto :goto_2

    .line 226
    :catch_2
    move-exception v0

    .line 227
    goto :goto_3

    .line 228
    :cond_4
    :goto_2
    if-eqz v6, :cond_5

    .line 229
    .line 230
    const-string v2, "iconResource"

    .line 231
    .line 232
    invoke-virtual {v0, v2}, Lorg/json/JSONStringer;->key(Ljava/lang/String;)Lorg/json/JSONStringer;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    iget-object v2, v6, Landroid/content/Intent$ShortcutIconResource;->resourceName:Ljava/lang/String;

    .line 237
    .line 238
    invoke-virtual {v0, v2}, Lorg/json/JSONStringer;->value(Ljava/lang/Object;)Lorg/json/JSONStringer;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    const-string v2, "iconResourcePackage"

    .line 243
    .line 244
    invoke-virtual {v0, v2}, Lorg/json/JSONStringer;->key(Ljava/lang/String;)Lorg/json/JSONStringer;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    iget-object v2, v6, Landroid/content/Intent$ShortcutIconResource;->packageName:Ljava/lang/String;

    .line 249
    .line 250
    invoke-virtual {v0, v2}, Lorg/json/JSONStringer;->value(Ljava/lang/Object;)Lorg/json/JSONStringer;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    :cond_5
    invoke-virtual {v0}, Lorg/json/JSONStringer;->endObject()Lorg/json/JSONStringer;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    invoke-virtual {v0}, Lorg/json/JSONStringer;->toString()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v0
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_2

    .line 262
    return-object v0

    .line 263
    :goto_3
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    return-object v1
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

.method public final b()Lcom/anagh/openliquid/internal/W2;
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/e1;->c:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/e1;->a:Lcom/anagh/openliquid/internal/compat/f;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-static {v1, v0}, Lcom/anagh/openliquid/internal/W2;->f(Lcom/anagh/openliquid/internal/compat/f;Landroid/content/Context;)Lcom/anagh/openliquid/internal/W2;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->b()Lcom/anagh/openliquid/internal/T1;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iget-object v1, v1, Lcom/anagh/openliquid/internal/T1;->a:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    iget-object v2, p0, Lcom/anagh/openliquid/internal/e1;->b:Landroid/content/Intent;

    .line 25
    .line 26
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    const-string v3, "android.intent.extra.shortcut.INTENT"

    .line 30
    .line 31
    invoke-virtual {v2, v3}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Landroid/content/Intent;

    .line 36
    .line 37
    const-string v4, "android.intent.extra.shortcut.NAME"

    .line 38
    .line 39
    invoke-virtual {v2, v4}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    const-string v5, "android.intent.extra.shortcut.ICON"

    .line 44
    .line 45
    invoke-virtual {v2, v5}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    const/4 v6, 0x0

    .line 50
    if-nez v3, :cond_1

    .line 51
    .line 52
    return-object v6

    .line 53
    :cond_1
    instance-of v7, v5, Landroid/graphics/Bitmap;

    .line 54
    .line 55
    if-eqz v7, :cond_2

    .line 56
    .line 57
    check-cast v5, Landroid/graphics/Bitmap;

    .line 58
    .line 59
    invoke-static {v0, v5}, Lcom/anagh/openliquid/internal/f3;->f(Landroid/content/Context;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    :goto_0
    move-object v9, v6

    .line 64
    move-object v6, v2

    .line 65
    move-object v2, v9

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    const-string v5, "android.intent.extra.shortcut.ICON_RESOURCE"

    .line 68
    .line 69
    invoke-virtual {v2, v5}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    instance-of v5, v2, Landroid/content/Intent$ShortcutIconResource;

    .line 74
    .line 75
    if-eqz v5, :cond_3

    .line 76
    .line 77
    move-object v6, v2

    .line 78
    check-cast v6, Landroid/content/Intent$ShortcutIconResource;

    .line 79
    .line 80
    iget-object v2, v6, Landroid/content/Intent$ShortcutIconResource;->packageName:Ljava/lang/String;

    .line 81
    .line 82
    iget-object v5, v6, Landroid/content/Intent$ShortcutIconResource;->resourceName:Ljava/lang/String;

    .line 83
    .line 84
    invoke-static {v0, v2, v5}, Lcom/anagh/openliquid/internal/f3;->g(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/graphics/Bitmap;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    goto :goto_0

    .line 89
    :cond_3
    move-object v2, v6

    .line 90
    :goto_1
    new-instance v5, Lcom/anagh/openliquid/internal/W2;

    .line 91
    .line 92
    invoke-direct {v5}, Lcom/anagh/openliquid/internal/W2;-><init>()V

    .line 93
    .line 94
    .line 95
    invoke-static {}, Lcom/anagh/openliquid/internal/compat/q;->b()Lcom/anagh/openliquid/internal/compat/q;

    .line 96
    .line 97
    .line 98
    move-result-object v7

    .line 99
    iput-object v7, v5, Lcom/anagh/openliquid/internal/i1;->A:Lcom/anagh/openliquid/internal/compat/q;

    .line 100
    .line 101
    const/4 v8, 0x1

    .line 102
    if-nez v6, :cond_4

    .line 103
    .line 104
    iget-object v6, v1, Lcom/anagh/openliquid/internal/LauncherModel;->x:Lcom/anagh/openliquid/internal/X0;

    .line 105
    .line 106
    invoke-virtual {v6, v7}, Lcom/anagh/openliquid/internal/X0;->m(Lcom/anagh/openliquid/internal/compat/q;)Landroid/graphics/Bitmap;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    iput-boolean v8, v5, Lcom/anagh/openliquid/internal/W2;->D:Z

    .line 111
    .line 112
    :cond_4
    invoke-static {v0, v6}, Lcom/anagh/openliquid/internal/f3;->t(Landroid/content/Context;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    iput-object v0, v5, Lcom/anagh/openliquid/internal/W2;->G:Landroid/graphics/Bitmap;

    .line 117
    .line 118
    invoke-static {v4}, Lcom/anagh/openliquid/internal/f3;->J(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    iput-object v0, v5, Lcom/anagh/openliquid/internal/i1;->y:Ljava/lang/CharSequence;

    .line 123
    .line 124
    iget-object v1, v1, Lcom/anagh/openliquid/internal/LauncherModel;->z:Lcom/anagh/openliquid/internal/compat/r;

    .line 125
    .line 126
    iget-object v4, v5, Lcom/anagh/openliquid/internal/i1;->A:Lcom/anagh/openliquid/internal/compat/q;

    .line 127
    .line 128
    invoke-virtual {v1, v0, v4}, Lcom/anagh/openliquid/internal/compat/r;->b(Ljava/lang/CharSequence;Lcom/anagh/openliquid/internal/compat/q;)Ljava/lang/CharSequence;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    iput-object v0, v5, Lcom/anagh/openliquid/internal/i1;->z:Ljava/lang/CharSequence;

    .line 133
    .line 134
    iput-object v3, v5, Lcom/anagh/openliquid/internal/W2;->B:Landroid/content/Intent;

    .line 135
    .line 136
    iput-boolean v8, v5, Lcom/anagh/openliquid/internal/W2;->C:Z

    .line 137
    .line 138
    iput-object v2, v5, Lcom/anagh/openliquid/internal/W2;->F:Landroid/content/Intent$ShortcutIconResource;

    .line 139
    .line 140
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/W2;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    iget-object v0, v5, Lcom/anagh/openliquid/internal/W2;->F:Landroid/content/Intent$ShortcutIconResource;

    .line 144
    .line 145
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    return-object v5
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
