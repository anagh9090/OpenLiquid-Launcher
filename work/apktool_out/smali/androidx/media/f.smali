.class public final Landroidx/media/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:LI0/j;

.field public final synthetic m:Ljava/lang/String;

.field public final synthetic n:I

.field public final synthetic o:I

.field public final synthetic p:Lf5/h;


# direct methods
.method public synthetic constructor <init>(Lf5/h;LI0/j;Ljava/lang/String;IILandroid/os/Bundle;I)V
    .locals 0

    .line 1
    iput p7, p0, Landroidx/media/f;->k:I

    iput-object p1, p0, Landroidx/media/f;->p:Lf5/h;

    iput-object p2, p0, Landroidx/media/f;->l:LI0/j;

    iput-object p3, p0, Landroidx/media/f;->m:Ljava/lang/String;

    iput p4, p0, Landroidx/media/f;->n:I

    iput p5, p0, Landroidx/media/f;->o:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget v0, p0, Landroidx/media/f;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v6, p0, Landroidx/media/f;->l:LI0/j;

    .line 7
    .line 8
    iget-object v0, v6, LI0/j;->l:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Landroid/os/Messenger;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Landroidx/media/f;->p:Lf5/h;

    .line 17
    .line 18
    iget-object v2, v1, Lf5/h;->l:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v2, Landroidx/media/MediaBrowserServiceCompat;

    .line 21
    .line 22
    iget-object v2, v2, Landroidx/media/MediaBrowserServiceCompat;->l:Lr/e;

    .line 23
    .line 24
    invoke-virtual {v2, v0}, Lr/j;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-object v2, v1

    .line 28
    new-instance v1, Landroidx/media/a;

    .line 29
    .line 30
    iget-object v2, v2, Lf5/h;->l:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v2, Landroidx/media/MediaBrowserServiceCompat;

    .line 33
    .line 34
    iget v4, p0, Landroidx/media/f;->n:I

    .line 35
    .line 36
    iget v5, p0, Landroidx/media/f;->o:I

    .line 37
    .line 38
    iget-object v3, p0, Landroidx/media/f;->m:Ljava/lang/String;

    .line 39
    .line 40
    invoke-direct/range {v1 .. v6}, Landroidx/media/a;-><init>(Landroidx/media/MediaBrowserServiceCompat;Ljava/lang/String;IILI0/j;)V

    .line 41
    .line 42
    .line 43
    iget-object v2, v2, Landroidx/media/MediaBrowserServiceCompat;->l:Lr/e;

    .line 44
    .line 45
    invoke-virtual {v2, v0, v1}, Lr/j;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    const/4 v2, 0x0

    .line 49
    :try_start_0
    invoke-interface {v0, v1, v2}, Landroid/os/IBinder;->linkToDeath(Landroid/os/IBinder$DeathRecipient;I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    .line 52
    :catch_0
    return-void

    .line 53
    :pswitch_0
    iget-object v0, p0, Landroidx/media/f;->l:LI0/j;

    .line 54
    .line 55
    iget-object v0, v0, LI0/j;->l:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v0, Landroid/os/Messenger;

    .line 58
    .line 59
    invoke-virtual {v0}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    iget-object v2, p0, Landroidx/media/f;->p:Lf5/h;

    .line 64
    .line 65
    iget-object v3, v2, Lf5/h;->l:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v3, Landroidx/media/MediaBrowserServiceCompat;

    .line 68
    .line 69
    iget-object v3, v3, Landroidx/media/MediaBrowserServiceCompat;->l:Lr/e;

    .line 70
    .line 71
    invoke-virtual {v3, v1}, Lr/j;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    new-instance v1, Ljava/util/HashMap;

    .line 75
    .line 76
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 77
    .line 78
    .line 79
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 80
    .line 81
    iget-object v3, p0, Landroidx/media/f;->m:Ljava/lang/String;

    .line 82
    .line 83
    const/16 v4, 0x1c

    .line 84
    .line 85
    if-lt v1, v4, :cond_0

    .line 86
    .line 87
    iget v1, p0, Landroidx/media/f;->n:I

    .line 88
    .line 89
    iget v4, p0, Landroidx/media/f;->o:I

    .line 90
    .line 91
    invoke-static {v3, v1, v4}, LR0/h;->k(Ljava/lang/String;II)Landroid/media/session/MediaSessionManager$RemoteUserInfo;

    .line 92
    .line 93
    .line 94
    :cond_0
    iget-object v1, v2, Lf5/h;->l:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v1, Landroidx/media/MediaBrowserServiceCompat;

    .line 97
    .line 98
    invoke-virtual {v1}, Landroidx/media/MediaBrowserServiceCompat;->a()Lc2/a;

    .line 99
    .line 100
    .line 101
    :try_start_1
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    const/4 v2, 0x2

    .line 106
    iput v2, v1, Landroid/os/Message;->what:I

    .line 107
    .line 108
    iput v2, v1, Landroid/os/Message;->arg1:I

    .line 109
    .line 110
    const/4 v2, 0x0

    .line 111
    invoke-virtual {v1, v2}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v1}, Landroid/os/Messenger;->send(Landroid/os/Message;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 115
    .line 116
    .line 117
    :catch_1
    return-void

    .line 118
    nop

    .line 119
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
