.class public final Lcom/anagh/openliquid/internal/T1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static h:Ljava/lang/ref/WeakReference;

.field public static i:Landroid/content/Context;

.field public static j:Lcom/anagh/openliquid/internal/T1;


# instance fields
.field public final a:Lcom/anagh/openliquid/internal/LauncherModel;

.field public final b:Lcom/anagh/openliquid/internal/X0;

.field public final c:Lcom/anagh/openliquid/internal/l3;

.field public d:Z

.field public volatile e:Lcom/anagh/openliquid/internal/g1;

.field public f:Lg3/d;

.field public g:Ljava/lang/ref/WeakReference;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/anagh/openliquid/internal/T1;->h:Ljava/lang/ref/WeakReference;

    .line 8
    .line 9
    return-void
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

.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/anagh/openliquid/internal/T1;->g:Ljava/lang/ref/WeakReference;

    .line 11
    .line 12
    sget-object v0, Lcom/anagh/openliquid/internal/T1;->i:Landroid/content/Context;

    .line 13
    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    new-instance v2, Lcom/anagh/openliquid/internal/g1;

    .line 17
    .line 18
    invoke-direct {v2, v0}, Lcom/anagh/openliquid/internal/g1;-><init>(Landroid/content/Context;)V

    .line 19
    .line 20
    .line 21
    iput-object v2, p0, Lcom/anagh/openliquid/internal/T1;->e:Lcom/anagh/openliquid/internal/g1;

    .line 22
    .line 23
    new-instance v0, Lcom/anagh/openliquid/internal/X0;

    .line 24
    .line 25
    sget-object v2, Lcom/anagh/openliquid/internal/T1;->i:Landroid/content/Context;

    .line 26
    .line 27
    iget-object v3, p0, Lcom/anagh/openliquid/internal/T1;->e:Lcom/anagh/openliquid/internal/g1;

    .line 28
    .line 29
    invoke-direct {v0, v2, v3}, Lcom/anagh/openliquid/internal/X0;-><init>(Landroid/content/Context;Lcom/anagh/openliquid/internal/g1;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/anagh/openliquid/internal/T1;->b:Lcom/anagh/openliquid/internal/X0;

    .line 33
    .line 34
    new-instance v2, Lcom/anagh/openliquid/internal/l3;

    .line 35
    .line 36
    sget-object v3, Lcom/anagh/openliquid/internal/T1;->i:Landroid/content/Context;

    .line 37
    .line 38
    invoke-direct {v2, v3, v0}, Lcom/anagh/openliquid/internal/l3;-><init>(Landroid/content/Context;Lcom/anagh/openliquid/internal/X0;)V

    .line 39
    .line 40
    .line 41
    iput-object v2, p0, Lcom/anagh/openliquid/internal/T1;->c:Lcom/anagh/openliquid/internal/l3;

    .line 42
    .line 43
    sget-object v0, Lcom/anagh/openliquid/internal/T1;->i:Landroid/content/Context;

    .line 44
    .line 45
    const v2, 0x7f120046

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_0

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    :try_start_0
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-static {v0}, Lk0/a;->s(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 72
    .line 73
    .line 74
    :catch_0
    :goto_0
    new-instance v0, Lcom/anagh/openliquid/internal/LauncherModel;

    .line 75
    .line 76
    iget-object v2, p0, Lcom/anagh/openliquid/internal/T1;->b:Lcom/anagh/openliquid/internal/X0;

    .line 77
    .line 78
    invoke-direct {v0, p0, v2}, Lcom/anagh/openliquid/internal/LauncherModel;-><init>(Lcom/anagh/openliquid/internal/T1;Lcom/anagh/openliquid/internal/X0;)V

    .line 79
    .line 80
    .line 81
    iput-object v0, p0, Lcom/anagh/openliquid/internal/T1;->a:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 82
    .line 83
    sget-object v2, Lcom/anagh/openliquid/internal/T1;->i:Landroid/content/Context;

    .line 84
    .line 85
    invoke-static {v2}, Lcom/anagh/openliquid/internal/compat/j;->c(Landroid/content/Context;)Lcom/anagh/openliquid/internal/compat/j;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {v2, v0}, Lcom/anagh/openliquid/internal/compat/j;->a(Lcom/anagh/openliquid/internal/LauncherModel;)V

    .line 90
    .line 91
    .line 92
    new-instance v2, Landroid/content/IntentFilter;

    .line 93
    .line 94
    invoke-direct {v2}, Landroid/content/IntentFilter;-><init>()V

    .line 95
    .line 96
    .line 97
    const-string v3, "android.intent.action.LOCALE_CHANGED"

    .line 98
    .line 99
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    const-string v3, "android.search.action.GLOBAL_SEARCH_ACTIVITY_CHANGED"

    .line 103
    .line 104
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    const-string v3, "android.intent.action.MANAGED_PROFILE_ADDED"

    .line 108
    .line 109
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    const-string v3, "android.intent.action.MANAGED_PROFILE_REMOVED"

    .line 113
    .line 114
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    const-string v3, "android.intent.action.MANAGED_PROFILE_AVAILABLE"

    .line 118
    .line 119
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    const-string v3, "android.intent.action.MANAGED_PROFILE_UNAVAILABLE"

    .line 123
    .line 124
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    const-string v3, "android.intent.action.PROFILE_ADDED"

    .line 128
    .line 129
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    const-string v3, "android.intent.action.PROFILE_REMOVED"

    .line 133
    .line 134
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    const-string v3, "android.intent.action.PROFILE_AVAILABLE"

    .line 138
    .line 139
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    const-string v3, "android.intent.action.PROFILE_UNAVAILABLE"

    .line 143
    .line 144
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    const-string v3, "com.anagh.openliquid.ACTION_HIDDEN_APPS_IN_WORKSPACE"

    .line 148
    .line 149
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    const-string v3, "com.anagh.openliquid.ACTION_RELOAD_ICON"

    .line 153
    .line 154
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    const-string v3, "com.anagh.openliquid.ACTION_UPDATE_LABEL"

    .line 158
    .line 159
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    const-string v3, "com.anagh.openliquid.ACTION_UPDATE_CATEGORY"

    .line 163
    .line 164
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    sget-object v3, Lcom/anagh/openliquid/internal/T1;->i:Landroid/content/Context;

    .line 168
    .line 169
    const/4 v4, 0x2

    .line 170
    invoke-static {v3, v0, v2, v1, v4}, Landroid/support/v4/media/session/i;->D(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Landroid/os/Handler;I)Landroid/content/Intent;

    .line 171
    .line 172
    .line 173
    sget-object v0, Lcom/anagh/openliquid/internal/T1;->i:Landroid/content/Context;

    .line 174
    .line 175
    invoke-static {v0}, Lcom/anagh/openliquid/internal/compat/r;->e(Landroid/content/Context;)Lcom/anagh/openliquid/internal/compat/r;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/compat/r;->a()V

    .line 180
    .line 181
    .line 182
    new-instance v0, Lcom/anagh/openliquid/internal/util/ConfigMonitor;

    .line 183
    .line 184
    sget-object v2, Lcom/anagh/openliquid/internal/T1;->i:Landroid/content/Context;

    .line 185
    .line 186
    invoke-direct {v0, v2}, Lcom/anagh/openliquid/internal/util/ConfigMonitor;-><init>(Landroid/content/Context;)V

    .line 187
    .line 188
    .line 189
    sget-boolean v2, Lcom/anagh/openliquid/internal/f3;->i:Z

    .line 190
    .line 191
    iget-object v3, v0, Lcom/anagh/openliquid/internal/util/ConfigMonitor;->a:Landroid/content/Context;

    .line 192
    .line 193
    const-string v5, "android.intent.action.CONFIGURATION_CHANGED"

    .line 194
    .line 195
    if-eqz v2, :cond_1

    .line 196
    .line 197
    new-instance v2, Landroid/content/IntentFilter;

    .line 198
    .line 199
    invoke-direct {v2, v5}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    invoke-static {v3, v0, v2}, Lorg/lsposed/hiddenapibypass/h;->i(Landroid/content/Context;Lcom/anagh/openliquid/internal/util/ConfigMonitor;Landroid/content/IntentFilter;)V

    .line 203
    .line 204
    .line 205
    goto :goto_1

    .line 206
    :cond_1
    new-instance v2, Landroid/content/IntentFilter;

    .line 207
    .line 208
    invoke-direct {v2, v5}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v3, v0, v2}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 212
    .line 213
    .line 214
    :goto_1
    new-instance v0, Landroid/content/IntentFilter;

    .line 215
    .line 216
    const-string v2, "android.intent.action.WALLPAPER_CHANGED"

    .line 217
    .line 218
    invoke-direct {v0, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    const-string v2, "com.anagh.openliquid.MY_ACTION_WALLPAPER_CHANGED"

    .line 222
    .line 223
    invoke-virtual {v0, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    sget-object v2, Lcom/anagh/openliquid/internal/T1;->i:Landroid/content/Context;

    .line 227
    .line 228
    new-instance v3, Lcom/anagh/openliquid/internal/WallpaperChangedReceiver;

    .line 229
    .line 230
    invoke-direct {v3}, Lcom/anagh/openliquid/internal/WallpaperChangedReceiver;-><init>()V

    .line 231
    .line 232
    .line 233
    invoke-static {v2, v3, v0, v1, v4}, Landroid/support/v4/media/session/i;->D(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Landroid/os/Handler;I)Landroid/content/Intent;

    .line 234
    .line 235
    .line 236
    return-void

    .line 237
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 238
    .line 239
    const-string v1, "LauncherAppState inited before app context set"

    .line 240
    .line 241
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    throw v0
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

.method public static b()Lcom/anagh/openliquid/internal/T1;
    .locals 1

    .line 1
    sget-object v0, Lcom/anagh/openliquid/internal/T1;->j:Lcom/anagh/openliquid/internal/T1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/anagh/openliquid/internal/T1;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/anagh/openliquid/internal/T1;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/anagh/openliquid/internal/T1;->j:Lcom/anagh/openliquid/internal/T1;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/anagh/openliquid/internal/T1;->j:Lcom/anagh/openliquid/internal/T1;

    .line 13
    .line 14
    return-object v0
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

.method public static e()Lcom/anagh/openliquid/internal/LauncherProvider;
    .locals 1

    .line 1
    sget-object v0, Lcom/anagh/openliquid/internal/T1;->h:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/anagh/openliquid/internal/LauncherProvider;

    .line 8
    .line 9
    return-object v0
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
.method public final declared-synchronized a(Lcom/anagh/openliquid/internal/Launcher;)Z
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/T1;->e:Lcom/anagh/openliquid/internal/g1;

    .line 3
    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/g1;->b(Lcom/anagh/openliquid/internal/Launcher;)Z

    .line 7
    .line 8
    .line 9
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    monitor-exit p0

    .line 14
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_1
    :goto_0
    :try_start_1
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/T1;->f(Lcom/anagh/openliquid/internal/Launcher;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    .line 18
    .line 19
    monitor-exit p0

    .line 20
    const/4 p1, 0x1

    .line 21
    return p1

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 24
    throw p1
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

.method public final c()Lcom/anagh/openliquid/internal/g1;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/T1;->e:Lcom/anagh/openliquid/internal/g1;

    .line 2
    .line 3
    return-object v0
    .line 4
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

.method public final d()Lcom/anagh/openliquid/internal/Launcher;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/T1;->g:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/anagh/openliquid/internal/Launcher;

    .line 8
    .line 9
    return-object v0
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

.method public final declared-synchronized f(Lcom/anagh/openliquid/internal/Launcher;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Lcom/anagh/openliquid/internal/g1;

    .line 3
    .line 4
    invoke-direct {v0, p1}, Lcom/anagh/openliquid/internal/g1;-><init>(Landroid/content/Context;)V

    .line 5
    .line 6
    .line 7
    iput-object v0, p0, Lcom/anagh/openliquid/internal/T1;->e:Lcom/anagh/openliquid/internal/g1;

    .line 8
    .line 9
    const/high16 p1, -0x40800000    # -1.0f

    .line 10
    .line 11
    sput p1, Lcom/anagh/openliquid/internal/b0;->n0:F

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    sput-object p1, Lcom/anagh/openliquid/internal/Workspace;->X1:Landroid/graphics/Rect;

    .line 15
    .line 16
    sput-object p1, Lcom/anagh/openliquid/internal/Workspace;->Y1:Landroid/graphics/Rect;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    monitor-exit p0

    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    throw p1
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

.method public final g(Lcom/anagh/openliquid/internal/Launcher;)Lcom/anagh/openliquid/internal/LauncherModel;
    .locals 3

    .line 1
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->e()Lcom/anagh/openliquid/internal/LauncherProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "com.anagh.openliquid.settings"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/ContentResolver;->acquireContentProviderClient(Ljava/lang/String;)Landroid/content/ContentProviderClient;

    .line 16
    .line 17
    .line 18
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    :try_start_1
    invoke-virtual {v0}, Landroid/content/ContentProviderClient;->getLocalContentProvider()Landroid/content/ContentProvider;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    instance-of v2, v1, Lcom/anagh/openliquid/internal/LauncherProvider;

    .line 26
    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    check-cast v1, Lcom/anagh/openliquid/internal/LauncherProvider;

    .line 30
    .line 31
    new-instance v2, Ljava/lang/ref/WeakReference;

    .line 32
    .line 33
    invoke-direct {v2, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    sput-object v2, Lcom/anagh/openliquid/internal/T1;->h:Ljava/lang/ref/WeakReference;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :catchall_0
    move-exception v1

    .line 40
    :try_start_2
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Up;->s(Landroid/content/ContentProviderClient;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_1
    move-exception v0

    .line 45
    :try_start_3
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    :goto_0
    throw v1

    .line 49
    :cond_0
    :goto_1
    if-eqz v0, :cond_1

    .line 50
    .line 51
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Up;->s(Landroid/content/ContentProviderClient;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 52
    .line 53
    .line 54
    :catchall_2
    :cond_1
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->e()Lcom/anagh/openliquid/internal/LauncherProvider;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iput-object p1, v0, Lcom/anagh/openliquid/internal/LauncherProvider;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 59
    .line 60
    iget-object v0, v0, Lcom/anagh/openliquid/internal/LauncherProvider;->l:Lcom/anagh/openliquid/internal/v2;

    .line 61
    .line 62
    iput-object p1, v0, Lcom/anagh/openliquid/internal/v2;->o:Lcom/anagh/openliquid/internal/Launcher;

    .line 63
    .line 64
    iget-object v0, p0, Lcom/anagh/openliquid/internal/T1;->a:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 65
    .line 66
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    iget-object v1, v0, Lcom/anagh/openliquid/internal/LauncherModel;->m:Ljava/lang/Object;

    .line 73
    .line 74
    monitor-enter v1

    .line 75
    :try_start_4
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/LauncherModel;->D()V

    .line 76
    .line 77
    .line 78
    new-instance v2, Ljava/lang/ref/WeakReference;

    .line 79
    .line 80
    invoke-direct {v2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    iput-object v2, v0, Lcom/anagh/openliquid/internal/LauncherModel;->u:Ljava/lang/ref/WeakReference;

    .line 84
    .line 85
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 86
    if-eqz p1, :cond_2

    .line 87
    .line 88
    sget-boolean v0, Lcom/anagh/openliquid/internal/f3;->k:Z

    .line 89
    .line 90
    if-eqz v0, :cond_2

    .line 91
    .line 92
    new-instance v0, Lg3/d;

    .line 93
    .line 94
    invoke-direct {v0, p1}, Lg3/d;-><init>(Lcom/anagh/openliquid/internal/Launcher;)V

    .line 95
    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_2
    const/4 v0, 0x0

    .line 99
    :goto_2
    iput-object v0, p0, Lcom/anagh/openliquid/internal/T1;->f:Lg3/d;

    .line 100
    .line 101
    iget-object p1, p0, Lcom/anagh/openliquid/internal/T1;->a:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 102
    .line 103
    return-object p1

    .line 104
    :catchall_3
    move-exception p1

    .line 105
    :try_start_5
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 106
    throw p1
    .line 107
    .line 108
.end method
