.class public final Ls3/h;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/ArrayList;

.field public final b:Ljava/util/ArrayList;

.field public final c:Ljava/util/HashMap;

.field public final d:Ljava/util/HashMap;

.field public final e:Lcom/anagh/openliquid/internal/compat/c;

.field public final f:Ls3/g;

.field public final g:Lcom/anagh/openliquid/internal/X0;

.field public h:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/anagh/openliquid/internal/X0;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-static {p1}, Lcom/anagh/openliquid/internal/compat/c;->f(Landroid/content/Context;)Lcom/anagh/openliquid/internal/compat/c;

    move-result-object v0

    iput-object v0, p0, Ls3/h;->e:Lcom/anagh/openliquid/internal/compat/c;

    .line 3
    new-instance v0, Ls3/g;

    invoke-direct {v0, p1}, Ls3/g;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Ls3/h;->f:Ls3/g;

    .line 4
    iput-object p2, p0, Ls3/h;->g:Lcom/anagh/openliquid/internal/X0;

    .line 5
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Ls3/h;->a:Ljava/util/ArrayList;

    .line 6
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Ls3/h;->b:Ljava/util/ArrayList;

    .line 7
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Ls3/h;->c:Ljava/util/HashMap;

    .line 8
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Ls3/h;->d:Ljava/util/HashMap;

    .line 9
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Ls3/h;->h:Ljava/util/ArrayList;

    return-void
.end method

.method public constructor <init>(Ls3/h;)V
    .locals 1

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    iget-object v0, p1, Ls3/h;->e:Lcom/anagh/openliquid/internal/compat/c;

    iput-object v0, p0, Ls3/h;->e:Lcom/anagh/openliquid/internal/compat/c;

    .line 12
    iget-object v0, p1, Ls3/h;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    iput-object v0, p0, Ls3/h;->a:Ljava/util/ArrayList;

    .line 13
    iget-object v0, p1, Ls3/h;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    iput-object v0, p0, Ls3/h;->b:Ljava/util/ArrayList;

    .line 14
    iget-object v0, p1, Ls3/h;->c:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/HashMap;

    iput-object v0, p0, Ls3/h;->c:Ljava/util/HashMap;

    .line 15
    iget-object v0, p1, Ls3/h;->c:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/HashMap;

    iput-object v0, p0, Ls3/h;->d:Ljava/util/HashMap;

    .line 16
    iget-object v0, p1, Ls3/h;->f:Ls3/g;

    iput-object v0, p0, Ls3/h;->f:Ls3/g;

    .line 17
    iget-object v0, p1, Ls3/h;->g:Lcom/anagh/openliquid/internal/X0;

    iput-object v0, p0, Ls3/h;->g:Lcom/anagh/openliquid/internal/X0;

    .line 18
    iget-object p1, p1, Ls3/h;->h:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->clone()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/ArrayList;

    iput-object p1, p0, Ls3/h;->h:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public final declared-synchronized a()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Ls3/h;->d:Ljava/util/HashMap;

    .line 3
    .line 4
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Ls3/h;->d:Ljava/util/HashMap;

    .line 8
    .line 9
    iget-object v1, p0, Ls3/h;->c:Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Ls3/h;->b:Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Ls3/h;->b:Ljava/util/ArrayList;

    .line 20
    .line 21
    iget-object v1, p0, Ls3/h;->a:Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    monitor-exit p0

    .line 27
    return-void

    .line 28
    :catchall_0
    move-exception v0

    .line 29
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 30
    throw v0
    .line 31
    .line 32
    .line 33
.end method

.method public final b(Ljava/util/ArrayList;)V
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iput-object p1, p0, Ls3/h;->h:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    new-instance v2, Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 11
    .line 12
    .line 13
    iget-object v3, p0, Ls3/h;->c:Ljava/util/HashMap;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/util/HashMap;->clear()V

    .line 16
    .line 17
    .line 18
    iget-object v3, p0, Ls3/h;->b:Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 21
    .line 22
    .line 23
    iget-object v3, p0, Ls3/h;->f:Ls3/g;

    .line 24
    .line 25
    iget-object v3, v3, Ls3/g;->m:Ljava/util/HashMap;

    .line 26
    .line 27
    invoke-virtual {v3}, Ljava/util/HashMap;->clear()V

    .line 28
    .line 29
    .line 30
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->b()Lcom/anagh/openliquid/internal/T1;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    iget-object v3, v3, Lcom/anagh/openliquid/internal/T1;->e:Lcom/anagh/openliquid/internal/g1;

    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    const/4 v5, 0x0

    .line 41
    :goto_0
    if-ge v5, v4, :cond_6

    .line 42
    .line 43
    invoke-virtual {p1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    add-int/2addr v5, v1

    .line 48
    instance-of v7, v6, Lcom/anagh/openliquid/internal/c2;

    .line 49
    .line 50
    if-eqz v7, :cond_1

    .line 51
    .line 52
    move-object v7, v6

    .line 53
    check-cast v7, Lcom/anagh/openliquid/internal/c2;

    .line 54
    .line 55
    iget v8, v7, Lcom/anagh/openliquid/internal/c2;->l:I

    .line 56
    .line 57
    iget v9, v7, Lcom/anagh/openliquid/internal/c2;->n:I

    .line 58
    .line 59
    invoke-static {v8, v9}, Ljava/lang/Math;->min(II)I

    .line 60
    .line 61
    .line 62
    move-result v8

    .line 63
    iget v9, v7, Lcom/anagh/openliquid/internal/c2;->m:I

    .line 64
    .line 65
    iget v10, v7, Lcom/anagh/openliquid/internal/c2;->o:I

    .line 66
    .line 67
    invoke-static {v9, v10}, Ljava/lang/Math;->min(II)I

    .line 68
    .line 69
    .line 70
    move-result v9

    .line 71
    iget v10, v3, Lcom/anagh/openliquid/internal/g1;->d:I

    .line 72
    .line 73
    if-gt v8, v10, :cond_0

    .line 74
    .line 75
    iget v10, v3, Lcom/anagh/openliquid/internal/g1;->c:I

    .line 76
    .line 77
    if-gt v9, v10, :cond_0

    .line 78
    .line 79
    iget-object v8, v7, Landroid/appwidget/AppWidgetProviderInfo;->provider:Landroid/content/ComponentName;

    .line 80
    .line 81
    invoke-virtual {v8}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v9

    .line 85
    iget-object v10, p0, Ls3/h;->e:Lcom/anagh/openliquid/internal/compat/c;

    .line 86
    .line 87
    invoke-virtual {v10, v7}, Lcom/anagh/openliquid/internal/compat/c;->h(Lcom/anagh/openliquid/internal/c2;)Lcom/anagh/openliquid/internal/compat/q;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    goto :goto_1

    .line 92
    :cond_0
    iget-object v6, v7, Landroid/appwidget/AppWidgetProviderInfo;->provider:Landroid/content/ComponentName;

    .line 93
    .line 94
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 95
    .line 96
    .line 97
    move-result-object v7

    .line 98
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    const/4 v9, 0x3

    .line 103
    new-array v9, v9, [Ljava/lang/Object;

    .line 104
    .line 105
    aput-object v6, v9, v0

    .line 106
    .line 107
    aput-object v7, v9, v1

    .line 108
    .line 109
    const/4 v6, 0x2

    .line 110
    aput-object v8, v9, v6

    .line 111
    .line 112
    const-string v6, "Widget %s : (%d X %d) can\'t fit on this device"

    .line 113
    .line 114
    invoke-static {v6, v9}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_1
    instance-of v7, v6, Landroid/content/pm/ResolveInfo;

    .line 119
    .line 120
    if-eqz v7, :cond_2

    .line 121
    .line 122
    move-object v7, v6

    .line 123
    check-cast v7, Landroid/content/pm/ResolveInfo;

    .line 124
    .line 125
    new-instance v8, Landroid/content/ComponentName;

    .line 126
    .line 127
    iget-object v9, v7, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 128
    .line 129
    iget-object v10, v9, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 130
    .line 131
    iget-object v9, v9, Landroid/content/pm/ActivityInfo;->name:Ljava/lang/String;

    .line 132
    .line 133
    invoke-direct {v8, v10, v9}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    iget-object v7, v7, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 137
    .line 138
    iget-object v9, v7, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 139
    .line 140
    invoke-static {}, Lcom/anagh/openliquid/internal/compat/q;->b()Lcom/anagh/openliquid/internal/compat/q;

    .line 141
    .line 142
    .line 143
    move-result-object v7

    .line 144
    goto :goto_1

    .line 145
    :cond_2
    const/4 v8, 0x0

    .line 146
    const-string v9, ""

    .line 147
    .line 148
    move-object v7, v8

    .line 149
    :goto_1
    if-eqz v8, :cond_5

    .line 150
    .line 151
    if-nez v7, :cond_3

    .line 152
    .line 153
    goto :goto_2

    .line 154
    :cond_3
    invoke-virtual {v2, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v8

    .line 158
    check-cast v8, Ls3/f;

    .line 159
    .line 160
    iget-object v10, p0, Ls3/h;->c:Ljava/util/HashMap;

    .line 161
    .line 162
    invoke-virtual {v10, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v8

    .line 166
    check-cast v8, Ljava/util/ArrayList;

    .line 167
    .line 168
    if-eqz v8, :cond_4

    .line 169
    .line 170
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    goto/16 :goto_0

    .line 174
    .line 175
    :cond_4
    new-instance v8, Ljava/util/ArrayList;

    .line 176
    .line 177
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    new-instance v6, Ls3/f;

    .line 184
    .line 185
    invoke-direct {v6}, Lcom/anagh/openliquid/internal/i1;-><init>()V

    .line 186
    .line 187
    .line 188
    iput-object v9, v6, Ls3/f;->D:Ljava/lang/String;

    .line 189
    .line 190
    iget-object v10, p0, Ls3/h;->g:Lcom/anagh/openliquid/internal/X0;

    .line 191
    .line 192
    invoke-virtual {v10, v9, v7, v1, v6}, Lcom/anagh/openliquid/internal/X0;->C(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;ZLs3/f;)V

    .line 193
    .line 194
    .line 195
    iget-object v7, p0, Ls3/h;->c:Ljava/util/HashMap;

    .line 196
    .line 197
    invoke-virtual {v7, v6, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v2, v9, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    iget-object v7, p0, Ls3/h;->a:Ljava/util/ArrayList;

    .line 204
    .line 205
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    goto/16 :goto_0

    .line 209
    .line 210
    :cond_5
    :goto_2
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 211
    .line 212
    .line 213
    move-result-object v6

    .line 214
    invoke-virtual {v6}, Ljava/lang/Class;->toString()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    goto/16 :goto_0

    .line 218
    .line 219
    :cond_6
    return-void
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

.method public final clone()Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Ls3/h;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ls3/h;-><init>(Ls3/h;)V

    .line 4
    .line 5
    .line 6
    return-object v0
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
