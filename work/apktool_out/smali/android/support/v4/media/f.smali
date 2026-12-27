.class public final Landroid/support/v4/media/f;
.super Landroid/media/browse/MediaBrowser$ConnectionCallback;
.source "SourceFile"


# instance fields
.field public final a:LR0/f;


# direct methods
.method public constructor <init>(LR0/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/media/browse/MediaBrowser$ConnectionCallback;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroid/support/v4/media/f;->a:LR0/f;

    .line 5
    .line 6
    return-void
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


# virtual methods
.method public final onConnected()V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Landroid/support/v4/media/f;->a:LR0/f;

    .line 3
    .line 4
    iget-object v1, v1, LR0/f;->l:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast v1, LA1/p;

    .line 7
    .line 8
    iget-object v2, v1, LA1/p;->l:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v2, Landroid/support/v4/media/b;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    if-eqz v2, :cond_5

    .line 14
    .line 15
    iget-object v4, v2, Landroid/support/v4/media/b;->b:Landroid/media/browse/MediaBrowser;

    .line 16
    .line 17
    invoke-virtual {v4}, Landroid/media/browse/MediaBrowser;->getExtras()Landroid/os/Bundle;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    if-nez v5, :cond_0

    .line 22
    .line 23
    goto/16 :goto_2

    .line 24
    .line 25
    :cond_0
    const-string v6, "extra_service_version"

    .line 26
    .line 27
    invoke-virtual {v5, v6, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 28
    .line 29
    .line 30
    const-string v6, "extra_messenger"

    .line 31
    .line 32
    invoke-virtual {v5, v6}, Landroid/os/Bundle;->getBinder(Ljava/lang/String;)Landroid/os/IBinder;

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    if-eqz v6, :cond_1

    .line 37
    .line 38
    new-instance v7, Lm2/h;

    .line 39
    .line 40
    const/16 v8, 0xe

    .line 41
    .line 42
    invoke-direct {v7, v8, v0}, Lm2/h;-><init>(IZ)V

    .line 43
    .line 44
    .line 45
    new-instance v0, Landroid/os/Messenger;

    .line 46
    .line 47
    invoke-direct {v0, v6}, Landroid/os/Messenger;-><init>(Landroid/os/IBinder;)V

    .line 48
    .line 49
    .line 50
    iput-object v0, v7, Lm2/h;->l:Ljava/lang/Object;

    .line 51
    .line 52
    iget-object v0, v2, Landroid/support/v4/media/b;->c:Landroid/os/Bundle;

    .line 53
    .line 54
    iput-object v0, v7, Lm2/h;->m:Ljava/lang/Object;

    .line 55
    .line 56
    iput-object v7, v2, Landroid/support/v4/media/b;->f:Lm2/h;

    .line 57
    .line 58
    new-instance v0, Landroid/os/Messenger;

    .line 59
    .line 60
    iget-object v6, v2, Landroid/support/v4/media/b;->d:Landroid/support/v4/media/a;

    .line 61
    .line 62
    invoke-direct {v0, v6}, Landroid/os/Messenger;-><init>(Landroid/os/Handler;)V

    .line 63
    .line 64
    .line 65
    iput-object v0, v2, Landroid/support/v4/media/b;->g:Landroid/os/Messenger;

    .line 66
    .line 67
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    new-instance v7, Ljava/lang/ref/WeakReference;

    .line 71
    .line 72
    invoke-direct {v7, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    iput-object v7, v6, Landroid/support/v4/media/a;->b:Ljava/lang/ref/WeakReference;

    .line 76
    .line 77
    :try_start_0
    iget-object v0, v2, Landroid/support/v4/media/b;->f:Lm2/h;

    .line 78
    .line 79
    iget-object v6, v2, Landroid/support/v4/media/b;->a:Landroid/content/Context;

    .line 80
    .line 81
    iget-object v7, v2, Landroid/support/v4/media/b;->g:Landroid/os/Messenger;

    .line 82
    .line 83
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    new-instance v8, Landroid/os/Bundle;

    .line 87
    .line 88
    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 89
    .line 90
    .line 91
    const-string v9, "data_package_name"

    .line 92
    .line 93
    invoke-virtual {v6}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v6

    .line 97
    invoke-virtual {v8, v9, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    const-string v6, "data_root_hints"

    .line 101
    .line 102
    iget-object v9, v0, Lm2/h;->m:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v9, Landroid/os/Bundle;

    .line 105
    .line 106
    invoke-virtual {v8, v6, v9}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 107
    .line 108
    .line 109
    const/4 v6, 0x6

    .line 110
    invoke-virtual {v0, v6, v8, v7}, Lm2/h;->d0(ILandroid/os/Bundle;Landroid/os/Messenger;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 111
    .line 112
    .line 113
    :catch_0
    :cond_1
    const-string v0, "extra_session_binder"

    .line 114
    .line 115
    invoke-virtual {v5, v0}, Landroid/os/Bundle;->getBinder(Ljava/lang/String;)Landroid/os/IBinder;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    sget v5, Landroid/support/v4/media/session/b;->k:I

    .line 120
    .line 121
    if-nez v0, :cond_2

    .line 122
    .line 123
    move-object v5, v3

    .line 124
    goto :goto_0

    .line 125
    :cond_2
    const-string v5, "android.support.v4.media.session.IMediaSession"

    .line 126
    .line 127
    invoke-interface {v0, v5}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    if-eqz v5, :cond_3

    .line 132
    .line 133
    instance-of v6, v5, Landroid/support/v4/media/session/c;

    .line 134
    .line 135
    if-eqz v6, :cond_3

    .line 136
    .line 137
    check-cast v5, Landroid/support/v4/media/session/c;

    .line 138
    .line 139
    goto :goto_0

    .line 140
    :cond_3
    new-instance v5, Landroid/support/v4/media/session/a;

    .line 141
    .line 142
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 143
    .line 144
    .line 145
    iput-object v0, v5, Landroid/support/v4/media/session/a;->k:Landroid/os/IBinder;

    .line 146
    .line 147
    :goto_0
    if-eqz v5, :cond_5

    .line 148
    .line 149
    invoke-virtual {v4}, Landroid/media/browse/MediaBrowser;->getSessionToken()Landroid/media/session/MediaSession$Token;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    if-eqz v0, :cond_4

    .line 154
    .line 155
    new-instance v4, Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 156
    .line 157
    invoke-direct {v4, v0, v5}, Landroid/support/v4/media/session/MediaSessionCompat$Token;-><init>(Landroid/os/Parcelable;Landroid/support/v4/media/session/c;)V

    .line 158
    .line 159
    .line 160
    goto :goto_1

    .line 161
    :cond_4
    move-object v4, v3

    .line 162
    :goto_1
    iput-object v4, v2, Landroid/support/v4/media/b;->h:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 163
    .line 164
    :cond_5
    :goto_2
    :try_start_1
    iget-object v0, v1, LA1/p;->m:Ljava/lang/Object;

    .line 165
    .line 166
    check-cast v0, Landroid/content/Context;

    .line 167
    .line 168
    iget-object v2, v1, LA1/p;->p:Ljava/lang/Object;

    .line 169
    .line 170
    check-cast v2, Landroid/support/v4/media/e;

    .line 171
    .line 172
    iget-object v2, v2, Landroid/support/v4/media/e;->a:Landroid/support/v4/media/b;

    .line 173
    .line 174
    iget-object v4, v2, Landroid/support/v4/media/b;->h:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 175
    .line 176
    if-nez v4, :cond_7

    .line 177
    .line 178
    iget-object v4, v2, Landroid/support/v4/media/b;->b:Landroid/media/browse/MediaBrowser;

    .line 179
    .line 180
    invoke-virtual {v4}, Landroid/media/browse/MediaBrowser;->getSessionToken()Landroid/media/session/MediaSession$Token;

    .line 181
    .line 182
    .line 183
    move-result-object v4

    .line 184
    if-eqz v4, :cond_6

    .line 185
    .line 186
    new-instance v5, Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 187
    .line 188
    invoke-direct {v5, v4, v3}, Landroid/support/v4/media/session/MediaSessionCompat$Token;-><init>(Landroid/os/Parcelable;Landroid/support/v4/media/session/c;)V

    .line 189
    .line 190
    .line 191
    move-object v3, v5

    .line 192
    :cond_6
    iput-object v3, v2, Landroid/support/v4/media/b;->h:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 193
    .line 194
    :cond_7
    iget-object v2, v2, Landroid/support/v4/media/b;->h:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 195
    .line 196
    new-instance v3, Ljava/util/HashSet;

    .line 197
    .line 198
    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    .line 199
    .line 200
    .line 201
    if-eqz v2, :cond_b

    .line 202
    .line 203
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 204
    .line 205
    const/16 v4, 0x18

    .line 206
    .line 207
    if-lt v3, v4, :cond_8

    .line 208
    .line 209
    new-instance v3, Landroid/support/v4/media/session/g;

    .line 210
    .line 211
    invoke-direct {v3, v0, v2}, Landroid/support/v4/media/session/e;-><init>(Landroid/content/Context;Landroid/support/v4/media/session/MediaSessionCompat$Token;)V

    .line 212
    .line 213
    .line 214
    goto :goto_3

    .line 215
    :cond_8
    const/16 v4, 0x17

    .line 216
    .line 217
    if-lt v3, v4, :cond_9

    .line 218
    .line 219
    new-instance v3, Landroid/support/v4/media/session/f;

    .line 220
    .line 221
    invoke-direct {v3, v0, v2}, Landroid/support/v4/media/session/e;-><init>(Landroid/content/Context;Landroid/support/v4/media/session/MediaSessionCompat$Token;)V

    .line 222
    .line 223
    .line 224
    goto :goto_3

    .line 225
    :cond_9
    new-instance v3, Landroid/support/v4/media/session/e;

    .line 226
    .line 227
    invoke-direct {v3, v0, v2}, Landroid/support/v4/media/session/e;-><init>(Landroid/content/Context;Landroid/support/v4/media/session/MediaSessionCompat$Token;)V

    .line 228
    .line 229
    .line 230
    :goto_3
    iget-object v0, v1, LA1/p;->n:Ljava/lang/Object;

    .line 231
    .line 232
    check-cast v0, Landroid/content/Intent;

    .line 233
    .line 234
    const-string v2, "android.intent.extra.KEY_EVENT"

    .line 235
    .line 236
    invoke-virtual {v0, v2}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    check-cast v0, Landroid/view/KeyEvent;

    .line 241
    .line 242
    if-eqz v0, :cond_a

    .line 243
    .line 244
    iget-object v2, v3, Landroid/support/v4/media/session/e;->a:Landroid/media/session/MediaController;

    .line 245
    .line 246
    invoke-virtual {v2, v0}, Landroid/media/session/MediaController;->dispatchMediaButtonEvent(Landroid/view/KeyEvent;)Z

    .line 247
    .line 248
    .line 249
    goto :goto_4

    .line 250
    :cond_a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 251
    .line 252
    const-string v2, "KeyEvent may not be null"

    .line 253
    .line 254
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    throw v0

    .line 258
    :cond_b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 259
    .line 260
    const-string v2, "sessionToken must not be null"

    .line 261
    .line 262
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    throw v0
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 266
    :catch_1
    :goto_4
    invoke-virtual {v1}, LA1/p;->e()V

    .line 267
    .line 268
    .line 269
    return-void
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

.method public final onConnectionFailed()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroid/support/v4/media/f;->a:LR0/f;

    .line 2
    .line 3
    iget-object v0, v0, LR0/f;->l:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LA1/p;

    .line 6
    .line 7
    iget-object v1, v0, LA1/p;->l:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-virtual {v0}, LA1/p;->e()V

    .line 10
    .line 11
    .line 12
    return-void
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

.method public final onConnectionSuspended()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroid/support/v4/media/f;->a:LR0/f;

    .line 2
    .line 3
    iget-object v0, v0, LR0/f;->l:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LA1/p;

    .line 6
    .line 7
    iget-object v1, v0, LA1/p;->l:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Landroid/support/v4/media/b;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    iput-object v2, v1, Landroid/support/v4/media/b;->f:Lm2/h;

    .line 15
    .line 16
    iput-object v2, v1, Landroid/support/v4/media/b;->g:Landroid/os/Messenger;

    .line 17
    .line 18
    iput-object v2, v1, Landroid/support/v4/media/b;->h:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 19
    .line 20
    iget-object v1, v1, Landroid/support/v4/media/b;->d:Landroid/support/v4/media/a;

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    new-instance v3, Ljava/lang/ref/WeakReference;

    .line 26
    .line 27
    invoke-direct {v3, v2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iput-object v3, v1, Landroid/support/v4/media/a;->b:Ljava/lang/ref/WeakReference;

    .line 31
    .line 32
    :cond_0
    invoke-virtual {v0}, LA1/p;->e()V

    .line 33
    .line 34
    .line 35
    return-void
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
.end method
