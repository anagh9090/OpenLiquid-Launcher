.class Lcom/anagh/openliquid/internal/LauncherModel$AppsAvailabilityCheck;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anagh/openliquid/internal/LauncherModel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "AppsAvailabilityCheck"
.end annotation


# instance fields
.field public final synthetic a:Lcom/anagh/openliquid/internal/LauncherModel;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/LauncherModel;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/LauncherModel$AppsAvailabilityCheck;->a:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 10

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    sget-object p2, Lcom/anagh/openliquid/internal/LauncherModel;->E:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter p2

    .line 10
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/LauncherModel$AppsAvailabilityCheck;->a:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/anagh/openliquid/internal/LauncherModel;->l:Lcom/anagh/openliquid/internal/T1;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    sget-object v0, Lcom/anagh/openliquid/internal/T1;->i:Landroid/content/Context;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/anagh/openliquid/internal/compat/j;->c(Landroid/content/Context;)Lcom/anagh/openliquid/internal/compat/j;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance v1, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    new-instance v2, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    sget-object v3, Lcom/anagh/openliquid/internal/LauncherModel;->L:Ljava/util/HashMap;

    .line 38
    .line 39
    invoke-virtual {v3}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    :cond_0
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    if-eqz v4, :cond_5

    .line 52
    .line 53
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    check-cast v4, Ljava/util/Map$Entry;

    .line 58
    .line 59
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    check-cast v5, Lcom/anagh/openliquid/internal/compat/q;

    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 69
    .line 70
    .line 71
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    check-cast v4, Ljava/util/HashSet;

    .line 76
    .line 77
    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    :cond_1
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    if-eqz v6, :cond_3

    .line 86
    .line 87
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    check-cast v6, Ljava/lang/String;

    .line 92
    .line 93
    invoke-virtual {v0, v6, v5}, Lcom/anagh/openliquid/internal/compat/j;->f(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;)Z

    .line 94
    .line 95
    .line 96
    move-result v7

    .line 97
    if-nez v7, :cond_1

    .line 98
    .line 99
    const/16 v7, 0x2000

    .line 100
    .line 101
    invoke-static {p1, v6, v7}, Lw3/j0;->r(Landroid/content/pm/PackageManager;Ljava/lang/String;I)Z

    .line 102
    .line 103
    .line 104
    move-result v7

    .line 105
    if-eqz v7, :cond_2

    .line 106
    .line 107
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :catchall_0
    move-exception p1

    .line 112
    goto :goto_2

    .line 113
    :cond_2
    const-string v7, "LauncherModel"

    .line 114
    .line 115
    new-instance v8, Ljava/lang/StringBuilder;

    .line 116
    .line 117
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 118
    .line 119
    .line 120
    const-string v9, "Package not found: "

    .line 121
    .line 122
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v8

    .line 132
    const/4 v9, 0x1

    .line 133
    invoke-static {v7, v8, v9}, Lcom/anagh/openliquid/internal/Launcher;->addDumpLog(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_3
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 141
    .line 142
    .line 143
    move-result v4

    .line 144
    const/4 v6, 0x0

    .line 145
    if-nez v4, :cond_4

    .line 146
    .line 147
    iget-object v4, p0, Lcom/anagh/openliquid/internal/LauncherModel$AppsAvailabilityCheck;->a:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 148
    .line 149
    new-instance v7, Lcom/anagh/openliquid/internal/u2;

    .line 150
    .line 151
    new-array v8, v6, [Ljava/lang/String;

    .line 152
    .line 153
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v8

    .line 157
    check-cast v8, [Ljava/lang/String;

    .line 158
    .line 159
    const/4 v9, 0x3

    .line 160
    invoke-direct {v7, v4, v9, v8, v5}, Lcom/anagh/openliquid/internal/u2;-><init>(Lcom/anagh/openliquid/internal/LauncherModel;I[Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 164
    .line 165
    .line 166
    invoke-static {v7}, Lcom/anagh/openliquid/internal/LauncherModel;->h(Lcom/anagh/openliquid/internal/u2;)V

    .line 167
    .line 168
    .line 169
    :cond_4
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 170
    .line 171
    .line 172
    move-result v4

    .line 173
    if-nez v4, :cond_0

    .line 174
    .line 175
    iget-object v4, p0, Lcom/anagh/openliquid/internal/LauncherModel$AppsAvailabilityCheck;->a:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 176
    .line 177
    new-instance v7, Lcom/anagh/openliquid/internal/u2;

    .line 178
    .line 179
    new-array v6, v6, [Ljava/lang/String;

    .line 180
    .line 181
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v6

    .line 185
    check-cast v6, [Ljava/lang/String;

    .line 186
    .line 187
    const/4 v8, 0x4

    .line 188
    invoke-direct {v7, v4, v8, v6, v5}, Lcom/anagh/openliquid/internal/u2;-><init>(Lcom/anagh/openliquid/internal/LauncherModel;I[Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    .line 193
    .line 194
    invoke-static {v7}, Lcom/anagh/openliquid/internal/LauncherModel;->h(Lcom/anagh/openliquid/internal/u2;)V

    .line 195
    .line 196
    .line 197
    goto/16 :goto_0

    .line 198
    .line 199
    :cond_5
    sget-object p1, Lcom/anagh/openliquid/internal/LauncherModel;->L:Ljava/util/HashMap;

    .line 200
    .line 201
    invoke-virtual {p1}, Ljava/util/HashMap;->clear()V

    .line 202
    .line 203
    .line 204
    monitor-exit p2

    .line 205
    return-void

    .line 206
    :goto_2
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 207
    throw p1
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
.end method
