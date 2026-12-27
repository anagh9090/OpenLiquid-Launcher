.class public final Landroidx/lifecycle/G;
.super LI4/e;
.source "SourceFile"

# interfaces
.implements LH4/a;


# instance fields
.field public final synthetic l:I

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/lifecycle/G;->l:I

    iput-object p2, p0, Landroidx/lifecycle/G;->m:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LI4/e;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 8

    .line 1
    iget v0, p0, Landroidx/lifecycle/G;->l:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 7
    .line 8
    const/16 v1, 0x17

    .line 9
    .line 10
    iget-object v2, p0, Landroidx/lifecycle/G;->m:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v2, Lx0/h;

    .line 13
    .line 14
    if-lt v0, v1, :cond_0

    .line 15
    .line 16
    iget-object v0, v2, Lx0/h;->l:Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-boolean v0, v2, Lx0/h;->n:Z

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    new-instance v0, Ljava/io/File;

    .line 25
    .line 26
    const-string v1, "context"

    .line 27
    .line 28
    iget-object v3, v2, Lx0/h;->k:Landroid/content/Context;

    .line 29
    .line 30
    invoke-static {v3, v1}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v3}, Landroid/content/Context;->getNoBackupFilesDir()Ljava/io/File;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const-string v4, "context.noBackupFilesDir"

    .line 38
    .line 39
    invoke-static {v1, v4}, LI4/d;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget-object v4, v2, Lx0/h;->l:Ljava/lang/String;

    .line 43
    .line 44
    invoke-direct {v0, v1, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    new-instance v1, Lx0/g;

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    new-instance v4, Lx0/d;

    .line 54
    .line 55
    invoke-direct {v4}, Lx0/d;-><init>()V

    .line 56
    .line 57
    .line 58
    iget-object v5, v2, Lx0/h;->m:Lcom/google/android/gms/ads/internal/util/p;

    .line 59
    .line 60
    invoke-direct {v1, v3, v0, v4, v5}, Lx0/g;-><init>(Landroid/content/Context;Ljava/lang/String;Lx0/d;Lcom/google/android/gms/ads/internal/util/p;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    new-instance v1, Lx0/g;

    .line 65
    .line 66
    iget-object v0, v2, Lx0/h;->k:Landroid/content/Context;

    .line 67
    .line 68
    new-instance v3, Lx0/d;

    .line 69
    .line 70
    invoke-direct {v3}, Lx0/d;-><init>()V

    .line 71
    .line 72
    .line 73
    iget-object v4, v2, Lx0/h;->l:Ljava/lang/String;

    .line 74
    .line 75
    iget-object v5, v2, Lx0/h;->m:Lcom/google/android/gms/ads/internal/util/p;

    .line 76
    .line 77
    invoke-direct {v1, v0, v4, v3, v5}, Lx0/g;-><init>(Landroid/content/Context;Ljava/lang/String;Lx0/d;Lcom/google/android/gms/ads/internal/util/p;)V

    .line 78
    .line 79
    .line 80
    :goto_0
    iget-boolean v0, v2, Lx0/h;->p:Z

    .line 81
    .line 82
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteOpenHelper;->setWriteAheadLoggingEnabled(Z)V

    .line 83
    .line 84
    .line 85
    return-object v1

    .line 86
    :pswitch_0
    iget-object v0, p0, Landroidx/lifecycle/G;->m:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v0, Ls0/p;

    .line 89
    .line 90
    invoke-virtual {v0}, Ls0/p;->b()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    iget-object v0, v0, Ls0/p;->a:Ls0/m;

    .line 95
    .line 96
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0}, Ls0/m;->a()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0}, Ls0/m;->b()V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0}, Ls0/m;->g()Lw0/b;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-interface {v0}, Lw0/b;->v()Lx0/c;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {v0, v1}, Lx0/c;->g(Ljava/lang/String;)Lx0/j;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    return-object v0

    .line 118
    :pswitch_1
    iget-object v0, p0, Landroidx/lifecycle/G;->m:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v0, Landroidx/activity/ComponentActivity;

    .line 121
    .line 122
    new-instance v1, Ljava/util/ArrayList;

    .line 123
    .line 124
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 125
    .line 126
    .line 127
    sget-object v2, LI4/h;->a:LI4/i;

    .line 128
    .line 129
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    .line 131
    .line 132
    new-instance v2, LI4/b;

    .line 133
    .line 134
    const-class v3, Landroidx/lifecycle/I;

    .line 135
    .line 136
    invoke-direct {v2, v3}, LI4/b;-><init>(Ljava/lang/Class;)V

    .line 137
    .line 138
    .line 139
    new-instance v4, Ld0/c;

    .line 140
    .line 141
    invoke-interface {v2}, LI4/a;->a()Ljava/lang/Class;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    const-string v5, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>"

    .line 146
    .line 147
    invoke-static {v2, v5}, LI4/d;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    invoke-direct {v4, v2}, Ld0/c;-><init>(Ljava/lang/Class;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    const/4 v2, 0x0

    .line 157
    new-array v4, v2, [Ld0/c;

    .line 158
    .line 159
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    check-cast v1, [Ld0/c;

    .line 164
    .line 165
    array-length v4, v1

    .line 166
    invoke-static {v1, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    check-cast v1, [Ld0/c;

    .line 171
    .line 172
    const-string v4, "initializers"

    .line 173
    .line 174
    invoke-static {v1, v4}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->t()Landroidx/lifecycle/M;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    invoke-interface {v0}, Landroidx/lifecycle/h;->s()LD/u;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    const-string v5, "store"

    .line 186
    .line 187
    invoke-static {v4, v5}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    const-string v5, "defaultCreationExtras"

    .line 191
    .line 192
    invoke-static {v0, v5}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    iget-object v4, v4, Landroidx/lifecycle/M;->a:Ljava/util/LinkedHashMap;

    .line 196
    .line 197
    const-string v5, "androidx.lifecycle.internal.SavedStateHandlesVM"

    .line 198
    .line 199
    invoke-virtual {v4, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v6

    .line 203
    check-cast v6, Landroidx/lifecycle/K;

    .line 204
    .line 205
    invoke-virtual {v3, v6}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v7

    .line 209
    if-eqz v7, :cond_1

    .line 210
    .line 211
    const-string v0, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get"

    .line 212
    .line 213
    invoke-static {v6, v0}, LI4/d;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    goto :goto_2

    .line 217
    :cond_1
    new-instance v6, Ld0/b;

    .line 218
    .line 219
    invoke-direct {v6, v0}, Ld0/b;-><init>(LD/u;)V

    .line 220
    .line 221
    .line 222
    sget-object v0, Landroidx/lifecycle/L;->b:Landroidx/lifecycle/L;

    .line 223
    .line 224
    iget-object v6, v6, LD/u;->k:Ljava/lang/Object;

    .line 225
    .line 226
    check-cast v6, Ljava/util/LinkedHashMap;

    .line 227
    .line 228
    invoke-interface {v6, v0, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    :try_start_0
    array-length v0, v1

    .line 232
    const/4 v6, 0x0

    .line 233
    :goto_1
    if-ge v2, v0, :cond_3

    .line 234
    .line 235
    aget-object v7, v1, v2

    .line 236
    .line 237
    iget-object v7, v7, Ld0/c;->a:Ljava/lang/Class;

    .line 238
    .line 239
    invoke-virtual {v7, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v7

    .line 243
    if-eqz v7, :cond_2

    .line 244
    .line 245
    new-instance v6, Landroidx/lifecycle/I;

    .line 246
    .line 247
    invoke-direct {v6}, Landroidx/lifecycle/I;-><init>()V
    :try_end_0
    .catch Ljava/lang/AbstractMethodError; {:try_start_0 .. :try_end_0} :catch_0

    .line 248
    .line 249
    .line 250
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 251
    .line 252
    goto :goto_1

    .line 253
    :cond_3
    if-eqz v6, :cond_5

    .line 254
    .line 255
    invoke-interface {v4, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    check-cast v0, Landroidx/lifecycle/K;

    .line 260
    .line 261
    if-eqz v0, :cond_4

    .line 262
    .line 263
    invoke-virtual {v0}, Landroidx/lifecycle/K;->a()V

    .line 264
    .line 265
    .line 266
    :cond_4
    :goto_2
    check-cast v6, Landroidx/lifecycle/I;

    .line 267
    .line 268
    return-object v6

    .line 269
    :cond_5
    :try_start_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 270
    .line 271
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    const-string v2, "No initializer set for given class "

    .line 276
    .line 277
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    throw v0
    :try_end_1
    .catch Ljava/lang/AbstractMethodError; {:try_start_1 .. :try_end_1} :catch_0

    .line 285
    :catch_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 286
    .line 287
    const-string v1, "Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method."

    .line 288
    .line 289
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    throw v0

    .line 293
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
