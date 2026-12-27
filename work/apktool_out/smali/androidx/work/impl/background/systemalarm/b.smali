.class public final Landroidx/work/impl/background/systemalarm/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LK0/a;


# static fields
.field public static final synthetic n:I


# instance fields
.field public final k:Landroid/content/Context;

.field public final l:Ljava/util/HashMap;

.field public final m:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "CommandHandler"

    .line 2
    .line 3
    invoke-static {v0}, LJ0/n;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 4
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
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/work/impl/background/systemalarm/b;->k:Landroid/content/Context;

    .line 5
    .line 6
    new-instance p1, Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Landroidx/work/impl/background/systemalarm/b;->l:Ljava/util/HashMap;

    .line 12
    .line 13
    new-instance p1, Ljava/lang/Object;

    .line 14
    .line 15
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Landroidx/work/impl/background/systemalarm/b;->m:Ljava/lang/Object;

    .line 19
    .line 20
    return-void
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

.method public static b(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Landroidx/work/impl/background/systemalarm/SystemAlarmService;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    const-string p0, "ACTION_DELAY_MET"

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    const-string p0, "KEY_WORKSPEC_ID"

    .line 14
    .line 15
    invoke-virtual {v0, p0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 16
    .line 17
    .line 18
    return-object v0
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

.method public static c(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Landroidx/work/impl/background/systemalarm/SystemAlarmService;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    const-string p0, "ACTION_SCHEDULE_WORK"

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    const-string p0, "KEY_WORKSPEC_ID"

    .line 14
    .line 15
    invoke-virtual {v0, p0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 16
    .line 17
    .line 18
    return-object v0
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
.method public final a(Ljava/lang/String;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/work/impl/background/systemalarm/b;->m:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/work/impl/background/systemalarm/b;->l:Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, LK0/a;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-interface {v1, p1, p2}, LK0/a;->a(Ljava/lang/String;Z)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :goto_0
    monitor-exit v0

    .line 21
    return-void

    .line 22
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw p1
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

.method public final d()Z
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/work/impl/background/systemalarm/b;->m:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/work/impl/background/systemalarm/b;->l:Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/util/HashMap;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    xor-int/lit8 v1, v1, 0x1

    .line 11
    .line 12
    monitor-exit v0

    .line 13
    return v1

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    throw v1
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

.method public final e(Landroid/content/Intent;ILandroidx/work/impl/background/systemalarm/g;)V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x4

    .line 9
    const/4 v5, 0x1

    .line 10
    invoke-virtual/range {p1 .. p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v6

    .line 14
    const-string v7, "ACTION_CONSTRAINTS_CHANGED"

    .line 15
    .line 16
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v7

    .line 20
    const/4 v8, 0x0

    .line 21
    if-eqz v7, :cond_7

    .line 22
    .line 23
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const-string v6, "Handling constraints changed %s"

    .line 28
    .line 29
    new-array v7, v5, [Ljava/lang/Object;

    .line 30
    .line 31
    aput-object p1, v7, v8

    .line 32
    .line 33
    invoke-static {v6, v7}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    new-array v6, v8, [Ljava/lang/Throwable;

    .line 37
    .line 38
    invoke-virtual {v3, v6}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    new-instance v3, Landroidx/work/impl/background/systemalarm/d;

    .line 42
    .line 43
    iget-object v6, v1, Landroidx/work/impl/background/systemalarm/b;->k:Landroid/content/Context;

    .line 44
    .line 45
    invoke-direct {v3, v6, v0, v2}, Landroidx/work/impl/background/systemalarm/d;-><init>(Landroid/content/Context;ILandroidx/work/impl/background/systemalarm/g;)V

    .line 46
    .line 47
    .line 48
    iget-object v0, v2, Landroidx/work/impl/background/systemalarm/g;->o:LK0/m;

    .line 49
    .line 50
    iget-object v0, v0, LK0/m;->m:Landroidx/work/impl/WorkDatabase;

    .line 51
    .line 52
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->t()LQ0/j;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, LQ0/j;->d()Ljava/util/ArrayList;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    sget v6, Landroidx/work/impl/background/systemalarm/ConstraintProxy;->a:I

    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    const/4 v7, 0x0

    .line 67
    const/4 v9, 0x0

    .line 68
    const/4 v10, 0x0

    .line 69
    const/4 v11, 0x0

    .line 70
    const/4 v12, 0x0

    .line 71
    :cond_0
    if-ge v12, v6, :cond_2

    .line 72
    .line 73
    invoke-virtual {v0, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v13

    .line 77
    add-int/2addr v12, v5

    .line 78
    check-cast v13, LQ0/i;

    .line 79
    .line 80
    iget-object v13, v13, LQ0/i;->j:LJ0/c;

    .line 81
    .line 82
    iget-boolean v14, v13, LJ0/c;->d:Z

    .line 83
    .line 84
    or-int/2addr v7, v14

    .line 85
    iget-boolean v14, v13, LJ0/c;->b:Z

    .line 86
    .line 87
    or-int/2addr v9, v14

    .line 88
    iget-boolean v14, v13, LJ0/c;->e:Z

    .line 89
    .line 90
    or-int/2addr v10, v14

    .line 91
    iget v13, v13, LJ0/c;->a:I

    .line 92
    .line 93
    if-eq v13, v5, :cond_1

    .line 94
    .line 95
    const/4 v13, 0x1

    .line 96
    goto :goto_0

    .line 97
    :cond_1
    const/4 v13, 0x0

    .line 98
    :goto_0
    or-int/2addr v11, v13

    .line 99
    if-eqz v7, :cond_0

    .line 100
    .line 101
    if-eqz v9, :cond_0

    .line 102
    .line 103
    if-eqz v10, :cond_0

    .line 104
    .line 105
    if-eqz v11, :cond_0

    .line 106
    .line 107
    :cond_2
    sget v6, Landroidx/work/impl/background/systemalarm/ConstraintProxyUpdateReceiver;->a:I

    .line 108
    .line 109
    new-instance v6, Landroid/content/Intent;

    .line 110
    .line 111
    const-string v12, "androidx.work.impl.background.systemalarm.UpdateProxies"

    .line 112
    .line 113
    invoke-direct {v6, v12}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    new-instance v12, Landroid/content/ComponentName;

    .line 117
    .line 118
    iget-object v13, v3, Landroidx/work/impl/background/systemalarm/d;->a:Landroid/content/Context;

    .line 119
    .line 120
    const-class v14, Landroidx/work/impl/background/systemalarm/ConstraintProxyUpdateReceiver;

    .line 121
    .line 122
    invoke-direct {v12, v13, v14}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v6, v12}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 126
    .line 127
    .line 128
    const-string v12, "KEY_BATTERY_NOT_LOW_PROXY_ENABLED"

    .line 129
    .line 130
    invoke-virtual {v6, v12, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    const-string v12, "KEY_BATTERY_CHARGING_PROXY_ENABLED"

    .line 135
    .line 136
    invoke-virtual {v7, v12, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 137
    .line 138
    .line 139
    move-result-object v7

    .line 140
    const-string v9, "KEY_STORAGE_NOT_LOW_PROXY_ENABLED"

    .line 141
    .line 142
    invoke-virtual {v7, v9, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 143
    .line 144
    .line 145
    move-result-object v7

    .line 146
    const-string v9, "KEY_NETWORK_STATE_PROXY_ENABLED"

    .line 147
    .line 148
    invoke-virtual {v7, v9, v11}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v13, v6}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 152
    .line 153
    .line 154
    iget-object v6, v3, Landroidx/work/impl/background/systemalarm/d;->c:LN0/c;

    .line 155
    .line 156
    invoke-virtual {v6, v0}, LN0/c;->c(Ljava/util/Collection;)V

    .line 157
    .line 158
    .line 159
    new-instance v7, Ljava/util/ArrayList;

    .line 160
    .line 161
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 162
    .line 163
    .line 164
    move-result v9

    .line 165
    invoke-direct {v7, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 166
    .line 167
    .line 168
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 169
    .line 170
    .line 171
    move-result-wide v9

    .line 172
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 173
    .line 174
    .line 175
    move-result v11

    .line 176
    const/4 v12, 0x0

    .line 177
    :cond_3
    :goto_1
    if-ge v12, v11, :cond_5

    .line 178
    .line 179
    invoke-virtual {v0, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v14

    .line 183
    add-int/2addr v12, v5

    .line 184
    check-cast v14, LQ0/i;

    .line 185
    .line 186
    iget-object v15, v14, LQ0/i;->a:Ljava/lang/String;

    .line 187
    .line 188
    invoke-virtual {v14}, LQ0/i;->a()J

    .line 189
    .line 190
    .line 191
    move-result-wide v16

    .line 192
    cmp-long v18, v9, v16

    .line 193
    .line 194
    if-ltz v18, :cond_3

    .line 195
    .line 196
    invoke-virtual {v14}, LQ0/i;->b()Z

    .line 197
    .line 198
    .line 199
    move-result v16

    .line 200
    if-eqz v16, :cond_4

    .line 201
    .line 202
    invoke-virtual {v6, v15}, LN0/c;->a(Ljava/lang/String;)Z

    .line 203
    .line 204
    .line 205
    move-result v15

    .line 206
    if-eqz v15, :cond_3

    .line 207
    .line 208
    :cond_4
    invoke-virtual {v7, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    goto :goto_1

    .line 212
    :cond_5
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    const/4 v9, 0x0

    .line 217
    :goto_2
    if-ge v9, v0, :cond_6

    .line 218
    .line 219
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v10

    .line 223
    add-int/2addr v9, v5

    .line 224
    check-cast v10, LQ0/i;

    .line 225
    .line 226
    iget-object v10, v10, LQ0/i;->a:Ljava/lang/String;

    .line 227
    .line 228
    invoke-static {v13, v10}, Landroidx/work/impl/background/systemalarm/b;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    .line 229
    .line 230
    .line 231
    move-result-object v10

    .line 232
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 233
    .line 234
    .line 235
    move-result-object v11

    .line 236
    new-array v12, v8, [Ljava/lang/Throwable;

    .line 237
    .line 238
    sget v14, Landroidx/work/impl/background/systemalarm/d;->d:I

    .line 239
    .line 240
    invoke-virtual {v11, v12}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 241
    .line 242
    .line 243
    new-instance v11, LD/b;

    .line 244
    .line 245
    iget v12, v3, Landroidx/work/impl/background/systemalarm/d;->b:I

    .line 246
    .line 247
    invoke-direct {v11, v2, v10, v12, v4}, LD/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v2, v11}, Landroidx/work/impl/background/systemalarm/g;->f(Ljava/lang/Runnable;)V

    .line 251
    .line 252
    .line 253
    goto :goto_2

    .line 254
    :cond_6
    invoke-virtual {v6}, LN0/c;->d()V

    .line 255
    .line 256
    .line 257
    return-void

    .line 258
    :cond_7
    const-string v7, "ACTION_RESCHEDULE"

    .line 259
    .line 260
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    move-result v7

    .line 264
    if-eqz v7, :cond_8

    .line 265
    .line 266
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 267
    .line 268
    .line 269
    move-result-object v4

    .line 270
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    new-array v3, v3, [Ljava/lang/Object;

    .line 275
    .line 276
    aput-object p1, v3, v8

    .line 277
    .line 278
    aput-object v0, v3, v5

    .line 279
    .line 280
    const-string v0, "Handling reschedule %s, %s"

    .line 281
    .line 282
    invoke-static {v0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    new-array v0, v8, [Ljava/lang/Throwable;

    .line 286
    .line 287
    invoke-virtual {v4, v0}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 288
    .line 289
    .line 290
    iget-object v0, v2, Landroidx/work/impl/background/systemalarm/g;->o:LK0/m;

    .line 291
    .line 292
    invoke-virtual {v0}, LK0/m;->c0()V

    .line 293
    .line 294
    .line 295
    return-void

    .line 296
    :cond_8
    invoke-virtual/range {p1 .. p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 297
    .line 298
    .line 299
    move-result-object v7

    .line 300
    const-string v9, "KEY_WORKSPEC_ID"

    .line 301
    .line 302
    filled-new-array {v9}, [Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v9

    .line 306
    if-eqz v7, :cond_14

    .line 307
    .line 308
    invoke-virtual {v7}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 309
    .line 310
    .line 311
    move-result v10

    .line 312
    if-eqz v10, :cond_9

    .line 313
    .line 314
    goto/16 :goto_7

    .line 315
    .line 316
    :cond_9
    aget-object v9, v9, v8

    .line 317
    .line 318
    invoke-virtual {v7, v9}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object v7

    .line 322
    if-nez v7, :cond_a

    .line 323
    .line 324
    goto/16 :goto_7

    .line 325
    .line 326
    :cond_a
    const-string v7, "ACTION_SCHEDULE_WORK"

    .line 327
    .line 328
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 329
    .line 330
    .line 331
    move-result v7

    .line 332
    if-eqz v7, :cond_e

    .line 333
    .line 334
    invoke-virtual/range {p1 .. p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 335
    .line 336
    .line 337
    move-result-object v3

    .line 338
    const-string v5, "KEY_WORKSPEC_ID"

    .line 339
    .line 340
    invoke-virtual {v3, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v3

    .line 344
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 345
    .line 346
    .line 347
    move-result-object v5

    .line 348
    new-array v6, v8, [Ljava/lang/Throwable;

    .line 349
    .line 350
    invoke-virtual {v5, v6}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 351
    .line 352
    .line 353
    iget-object v5, v2, Landroidx/work/impl/background/systemalarm/g;->o:LK0/m;

    .line 354
    .line 355
    iget-object v5, v5, LK0/m;->m:Landroidx/work/impl/WorkDatabase;

    .line 356
    .line 357
    invoke-virtual {v5}, Ls0/m;->c()V

    .line 358
    .line 359
    .line 360
    :try_start_0
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->t()LQ0/j;

    .line 361
    .line 362
    .line 363
    move-result-object v6

    .line 364
    invoke-virtual {v6, v3}, LQ0/j;->h(Ljava/lang/String;)LQ0/i;

    .line 365
    .line 366
    .line 367
    move-result-object v6

    .line 368
    if-nez v6, :cond_b

    .line 369
    .line 370
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 371
    .line 372
    .line 373
    move-result-object v0

    .line 374
    new-array v2, v8, [Ljava/lang/Throwable;

    .line 375
    .line 376
    invoke-virtual {v0, v2}, LJ0/n;->f([Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 377
    .line 378
    .line 379
    invoke-virtual {v5}, Ls0/m;->j()V

    .line 380
    .line 381
    .line 382
    return-void

    .line 383
    :catchall_0
    move-exception v0

    .line 384
    goto :goto_4

    .line 385
    :cond_b
    :try_start_1
    iget v7, v6, LQ0/i;->b:I

    .line 386
    .line 387
    invoke-static {v7}, Lk0/a;->d(I)Z

    .line 388
    .line 389
    .line 390
    move-result v7

    .line 391
    if-eqz v7, :cond_c

    .line 392
    .line 393
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    new-array v2, v8, [Ljava/lang/Throwable;

    .line 398
    .line 399
    invoke-virtual {v0, v2}, LJ0/n;->f([Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 400
    .line 401
    .line 402
    invoke-virtual {v5}, Ls0/m;->j()V

    .line 403
    .line 404
    .line 405
    return-void

    .line 406
    :cond_c
    :try_start_2
    invoke-virtual {v6}, LQ0/i;->a()J

    .line 407
    .line 408
    .line 409
    move-result-wide v9

    .line 410
    invoke-virtual {v6}, LQ0/i;->b()Z

    .line 411
    .line 412
    .line 413
    move-result v6
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 414
    iget-object v7, v1, Landroidx/work/impl/background/systemalarm/b;->k:Landroid/content/Context;

    .line 415
    .line 416
    iget-object v11, v2, Landroidx/work/impl/background/systemalarm/g;->o:LK0/m;

    .line 417
    .line 418
    if-nez v6, :cond_d

    .line 419
    .line 420
    :try_start_3
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 421
    .line 422
    .line 423
    move-result-object v0

    .line 424
    new-array v2, v8, [Ljava/lang/Throwable;

    .line 425
    .line 426
    invoke-virtual {v0, v2}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 427
    .line 428
    .line 429
    invoke-static {v7, v11, v3, v9, v10}, Landroidx/work/impl/background/systemalarm/a;->b(Landroid/content/Context;LK0/m;Ljava/lang/String;J)V

    .line 430
    .line 431
    .line 432
    goto :goto_3

    .line 433
    :cond_d
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 434
    .line 435
    .line 436
    move-result-object v6

    .line 437
    new-array v8, v8, [Ljava/lang/Throwable;

    .line 438
    .line 439
    invoke-virtual {v6, v8}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 440
    .line 441
    .line 442
    invoke-static {v7, v11, v3, v9, v10}, Landroidx/work/impl/background/systemalarm/a;->b(Landroid/content/Context;LK0/m;Ljava/lang/String;J)V

    .line 443
    .line 444
    .line 445
    new-instance v3, Landroid/content/Intent;

    .line 446
    .line 447
    const-class v6, Landroidx/work/impl/background/systemalarm/SystemAlarmService;

    .line 448
    .line 449
    invoke-direct {v3, v7, v6}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 450
    .line 451
    .line 452
    const-string v6, "ACTION_CONSTRAINTS_CHANGED"

    .line 453
    .line 454
    invoke-virtual {v3, v6}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 455
    .line 456
    .line 457
    new-instance v6, LD/b;

    .line 458
    .line 459
    invoke-direct {v6, v2, v3, v0, v4}, LD/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 460
    .line 461
    .line 462
    invoke-virtual {v2, v6}, Landroidx/work/impl/background/systemalarm/g;->f(Ljava/lang/Runnable;)V

    .line 463
    .line 464
    .line 465
    :goto_3
    invoke-virtual {v5}, Ls0/m;->m()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 466
    .line 467
    .line 468
    invoke-virtual {v5}, Ls0/m;->j()V

    .line 469
    .line 470
    .line 471
    return-void

    .line 472
    :goto_4
    invoke-virtual {v5}, Ls0/m;->j()V

    .line 473
    .line 474
    .line 475
    throw v0

    .line 476
    :cond_e
    const-string v4, "ACTION_DELAY_MET"

    .line 477
    .line 478
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 479
    .line 480
    .line 481
    move-result v4

    .line 482
    if-eqz v4, :cond_10

    .line 483
    .line 484
    invoke-virtual/range {p1 .. p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 485
    .line 486
    .line 487
    move-result-object v3

    .line 488
    iget-object v4, v1, Landroidx/work/impl/background/systemalarm/b;->m:Ljava/lang/Object;

    .line 489
    .line 490
    monitor-enter v4

    .line 491
    :try_start_4
    const-string v5, "KEY_WORKSPEC_ID"

    .line 492
    .line 493
    invoke-virtual {v3, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 494
    .line 495
    .line 496
    move-result-object v3

    .line 497
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 498
    .line 499
    .line 500
    move-result-object v5

    .line 501
    new-array v6, v8, [Ljava/lang/Throwable;

    .line 502
    .line 503
    invoke-virtual {v5, v6}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 504
    .line 505
    .line 506
    iget-object v5, v1, Landroidx/work/impl/background/systemalarm/b;->l:Ljava/util/HashMap;

    .line 507
    .line 508
    invoke-virtual {v5, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 509
    .line 510
    .line 511
    move-result v5

    .line 512
    if-nez v5, :cond_f

    .line 513
    .line 514
    new-instance v5, Landroidx/work/impl/background/systemalarm/e;

    .line 515
    .line 516
    iget-object v6, v1, Landroidx/work/impl/background/systemalarm/b;->k:Landroid/content/Context;

    .line 517
    .line 518
    invoke-direct {v5, v6, v0, v3, v2}, Landroidx/work/impl/background/systemalarm/e;-><init>(Landroid/content/Context;ILjava/lang/String;Landroidx/work/impl/background/systemalarm/g;)V

    .line 519
    .line 520
    .line 521
    iget-object v0, v1, Landroidx/work/impl/background/systemalarm/b;->l:Ljava/util/HashMap;

    .line 522
    .line 523
    invoke-virtual {v0, v3, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 524
    .line 525
    .line 526
    invoke-virtual {v5}, Landroidx/work/impl/background/systemalarm/e;->c()V

    .line 527
    .line 528
    .line 529
    goto :goto_5

    .line 530
    :catchall_1
    move-exception v0

    .line 531
    goto :goto_6

    .line 532
    :cond_f
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 533
    .line 534
    .line 535
    move-result-object v0

    .line 536
    new-array v2, v8, [Ljava/lang/Throwable;

    .line 537
    .line 538
    invoke-virtual {v0, v2}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 539
    .line 540
    .line 541
    :goto_5
    monitor-exit v4

    .line 542
    return-void

    .line 543
    :goto_6
    monitor-exit v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 544
    throw v0

    .line 545
    :cond_10
    const-string v4, "ACTION_STOP_WORK"

    .line 546
    .line 547
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 548
    .line 549
    .line 550
    move-result v4

    .line 551
    if-eqz v4, :cond_12

    .line 552
    .line 553
    invoke-virtual/range {p1 .. p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 554
    .line 555
    .line 556
    move-result-object v0

    .line 557
    const-string v3, "KEY_WORKSPEC_ID"

    .line 558
    .line 559
    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 560
    .line 561
    .line 562
    move-result-object v0

    .line 563
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 564
    .line 565
    .line 566
    move-result-object v3

    .line 567
    new-array v4, v8, [Ljava/lang/Throwable;

    .line 568
    .line 569
    invoke-virtual {v3, v4}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 570
    .line 571
    .line 572
    iget-object v3, v2, Landroidx/work/impl/background/systemalarm/g;->o:LK0/m;

    .line 573
    .line 574
    invoke-virtual {v3, v0}, LK0/m;->e0(Ljava/lang/String;)V

    .line 575
    .line 576
    .line 577
    sget v3, Landroidx/work/impl/background/systemalarm/a;->a:I

    .line 578
    .line 579
    iget-object v3, v2, Landroidx/work/impl/background/systemalarm/g;->o:LK0/m;

    .line 580
    .line 581
    iget-object v3, v3, LK0/m;->m:Landroidx/work/impl/WorkDatabase;

    .line 582
    .line 583
    invoke-virtual {v3}, Landroidx/work/impl/WorkDatabase;->q()Lg2/e;

    .line 584
    .line 585
    .line 586
    move-result-object v3

    .line 587
    invoke-virtual {v3, v0}, Lg2/e;->y(Ljava/lang/String;)LQ0/d;

    .line 588
    .line 589
    .line 590
    move-result-object v4

    .line 591
    if-eqz v4, :cond_11

    .line 592
    .line 593
    iget v4, v4, LQ0/d;->b:I

    .line 594
    .line 595
    iget-object v5, v1, Landroidx/work/impl/background/systemalarm/b;->k:Landroid/content/Context;

    .line 596
    .line 597
    invoke-static {v4, v5, v0}, Landroidx/work/impl/background/systemalarm/a;->a(ILandroid/content/Context;Ljava/lang/String;)V

    .line 598
    .line 599
    .line 600
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 601
    .line 602
    .line 603
    move-result-object v4

    .line 604
    new-array v5, v8, [Ljava/lang/Throwable;

    .line 605
    .line 606
    invoke-virtual {v4, v5}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 607
    .line 608
    .line 609
    invoke-virtual {v3, v0}, Lg2/e;->H(Ljava/lang/String;)V

    .line 610
    .line 611
    .line 612
    :cond_11
    invoke-virtual {v2, v0, v8}, Landroidx/work/impl/background/systemalarm/g;->a(Ljava/lang/String;Z)V

    .line 613
    .line 614
    .line 615
    return-void

    .line 616
    :cond_12
    const-string v2, "ACTION_EXECUTION_COMPLETED"

    .line 617
    .line 618
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 619
    .line 620
    .line 621
    move-result v2

    .line 622
    if-eqz v2, :cond_13

    .line 623
    .line 624
    invoke-virtual/range {p1 .. p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 625
    .line 626
    .line 627
    move-result-object v2

    .line 628
    const-string v4, "KEY_WORKSPEC_ID"

    .line 629
    .line 630
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 631
    .line 632
    .line 633
    move-result-object v4

    .line 634
    const-string v6, "KEY_NEEDS_RESCHEDULE"

    .line 635
    .line 636
    invoke-virtual {v2, v6}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 637
    .line 638
    .line 639
    move-result v2

    .line 640
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 641
    .line 642
    .line 643
    move-result-object v6

    .line 644
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 645
    .line 646
    .line 647
    move-result-object v0

    .line 648
    new-array v3, v3, [Ljava/lang/Object;

    .line 649
    .line 650
    aput-object p1, v3, v8

    .line 651
    .line 652
    aput-object v0, v3, v5

    .line 653
    .line 654
    const-string v0, "Handling onExecutionCompleted %s, %s"

    .line 655
    .line 656
    invoke-static {v0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 657
    .line 658
    .line 659
    new-array v0, v8, [Ljava/lang/Throwable;

    .line 660
    .line 661
    invoke-virtual {v6, v0}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 662
    .line 663
    .line 664
    invoke-virtual {v1, v4, v2}, Landroidx/work/impl/background/systemalarm/b;->a(Ljava/lang/String;Z)V

    .line 665
    .line 666
    .line 667
    return-void

    .line 668
    :cond_13
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 669
    .line 670
    .line 671
    move-result-object v0

    .line 672
    const-string v2, "Ignoring intent %s"

    .line 673
    .line 674
    new-array v3, v5, [Ljava/lang/Object;

    .line 675
    .line 676
    aput-object p1, v3, v8

    .line 677
    .line 678
    invoke-static {v2, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 679
    .line 680
    .line 681
    new-array v2, v8, [Ljava/lang/Throwable;

    .line 682
    .line 683
    invoke-virtual {v0, v2}, LJ0/n;->f([Ljava/lang/Throwable;)V

    .line 684
    .line 685
    .line 686
    return-void

    .line 687
    :cond_14
    :goto_7
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 688
    .line 689
    .line 690
    move-result-object v0

    .line 691
    new-array v2, v8, [Ljava/lang/Throwable;

    .line 692
    .line 693
    invoke-virtual {v0, v2}, LJ0/n;->b([Ljava/lang/Throwable;)V

    .line 694
    .line 695
    .line 696
    return-void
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
.end method
