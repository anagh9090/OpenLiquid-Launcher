.class public final Lcom/anagh/weather/network/j;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static volatile n:Landroid/location/Location;


# instance fields
.field public volatile a:Landroid/location/LocationManager;

.field public volatile b:Lcom/anagh/openliquid/activity/u;

.field public volatile c:Lcom/anagh/weather/network/h;

.field public d:Z

.field public e:Z

.field public final f:Landroid/os/Handler;

.field public volatile g:Lcom/anagh/weather/network/e;

.field public volatile h:Lcom/anagh/weather/network/f;

.field public i:Lcom/anagh/weather/network/i;

.field public final j:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final k:Ljava/lang/Object;

.field public final l:Lcom/anagh/weather/network/g;

.field public final m:Lcom/anagh/weather/network/g;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/anagh/weather/network/j;->d:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/anagh/weather/network/j;->e:Z

    .line 8
    .line 9
    new-instance v1, Landroid/os/Handler;

    .line 10
    .line 11
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, Lcom/anagh/weather/network/j;->f:Landroid/os/Handler;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    iput-object v1, p0, Lcom/anagh/weather/network/j;->i:Lcom/anagh/weather/network/i;

    .line 22
    .line 23
    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 24
    .line 25
    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Lcom/anagh/weather/network/j;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 29
    .line 30
    new-instance v0, Ljava/lang/Object;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lcom/anagh/weather/network/j;->k:Ljava/lang/Object;

    .line 36
    .line 37
    new-instance v0, Lcom/anagh/weather/network/g;

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-direct {v0, p0, v1}, Lcom/anagh/weather/network/g;-><init>(Lcom/anagh/weather/network/j;I)V

    .line 41
    .line 42
    .line 43
    iput-object v0, p0, Lcom/anagh/weather/network/j;->l:Lcom/anagh/weather/network/g;

    .line 44
    .line 45
    new-instance v0, Lcom/anagh/weather/network/g;

    .line 46
    .line 47
    const/4 v1, 0x1

    .line 48
    invoke-direct {v0, p0, v1}, Lcom/anagh/weather/network/g;-><init>(Lcom/anagh/weather/network/j;I)V

    .line 49
    .line 50
    .line 51
    iput-object v0, p0, Lcom/anagh/weather/network/j;->m:Lcom/anagh/weather/network/g;

    .line 52
    .line 53
    return-void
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

.method public static d(Landroid/content/Context;)Landroid/location/Location;
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x3

    .line 4
    invoke-static {p0}, Lw3/j0;->y(Landroid/content/Context;)Z

    .line 5
    .line 6
    .line 7
    move-result v3

    .line 8
    const/4 v4, 0x0

    .line 9
    if-nez v3, :cond_0

    .line 10
    .line 11
    return-object v4

    .line 12
    :cond_0
    sget-object v3, Lcom/anagh/weather/network/j;->n:Landroid/location/Location;

    .line 13
    .line 14
    invoke-static {v3}, Lcom/anagh/weather/network/j;->f(Landroid/location/Location;)Z

    .line 15
    .line 16
    .line 17
    move-result v5

    .line 18
    if-eqz v5, :cond_1

    .line 19
    .line 20
    move-object v4, v3

    .line 21
    :cond_1
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    const-string v5, "location"

    .line 26
    .line 27
    invoke-virtual {p0, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Landroid/location/LocationManager;

    .line 32
    .line 33
    if-eqz p0, :cond_4

    .line 34
    .line 35
    const-string v5, "gps"

    .line 36
    .line 37
    invoke-static {p0, v5}, Lcom/anagh/weather/network/j;->j(Landroid/location/LocationManager;Ljava/lang/String;)Landroid/location/Location;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    const-string v6, "network"

    .line 42
    .line 43
    invoke-static {p0, v6}, Lcom/anagh/weather/network/j;->j(Landroid/location/LocationManager;Ljava/lang/String;)Landroid/location/Location;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    const-string v7, "passive"

    .line 48
    .line 49
    invoke-static {p0, v7}, Lcom/anagh/weather/network/j;->j(Landroid/location/LocationManager;Ljava/lang/String;)Landroid/location/Location;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    new-array v7, v2, [Landroid/location/Location;

    .line 54
    .line 55
    aput-object v5, v7, v1

    .line 56
    .line 57
    aput-object v6, v7, v0

    .line 58
    .line 59
    const/4 v5, 0x2

    .line 60
    aput-object p0, v7, v5

    .line 61
    .line 62
    :goto_0
    if-ge v1, v2, :cond_4

    .line 63
    .line 64
    aget-object p0, v7, v1

    .line 65
    .line 66
    if-nez p0, :cond_2

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    invoke-static {v3, p0}, Lcom/anagh/weather/network/j;->h(Landroid/location/Location;Landroid/location/Location;)Landroid/location/Location;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    invoke-static {p0}, Lcom/anagh/weather/network/j;->f(Landroid/location/Location;)Z

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    if-eqz v5, :cond_3

    .line 78
    .line 79
    invoke-static {v4, p0}, Lcom/anagh/weather/network/j;->h(Landroid/location/Location;Landroid/location/Location;)Landroid/location/Location;

    .line 80
    .line 81
    .line 82
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 83
    move-object v4, p0

    .line 84
    :cond_3
    :goto_1
    add-int/2addr v1, v0

    .line 85
    goto :goto_0

    .line 86
    :catchall_0
    nop

    .line 87
    :cond_4
    if-eqz v4, :cond_5

    .line 88
    .line 89
    move-object v3, v4

    .line 90
    :cond_5
    return-object v3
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

.method public static e(Landroid/content/Context;J)Landroid/location/Location;
    .locals 4

    .line 1
    invoke-static {p0}, Lw3/j0;->y(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string v0, "location"

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Landroid/location/LocationManager;

    .line 20
    .line 21
    if-eqz p0, :cond_3

    .line 22
    .line 23
    const-string v0, "passive"

    .line 24
    .line 25
    invoke-static {p0, v0}, Lcom/anagh/weather/network/j;->j(Landroid/location/LocationManager;Ljava/lang/String;)Landroid/location/Location;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v2, "network"

    .line 30
    .line 31
    invoke-static {p0, v2}, Lcom/anagh/weather/network/j;->j(Landroid/location/LocationManager;Ljava/lang/String;)Landroid/location/Location;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    const-string v3, "gps"

    .line 36
    .line 37
    invoke-static {p0, v3}, Lcom/anagh/weather/network/j;->j(Landroid/location/LocationManager;Ljava/lang/String;)Landroid/location/Location;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-static {v0, p1, p2}, Lcom/anagh/weather/network/j;->g(Landroid/location/Location;J)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_1

    .line 46
    .line 47
    move-object v1, v0

    .line 48
    :cond_1
    invoke-static {v2, p1, p2}, Lcom/anagh/weather/network/j;->g(Landroid/location/Location;J)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    invoke-static {v1, v2}, Lcom/anagh/weather/network/j;->h(Landroid/location/Location;Landroid/location/Location;)Landroid/location/Location;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    move-object v1, v0

    .line 59
    goto :goto_0

    .line 60
    :catchall_0
    nop

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    :goto_0
    invoke-static {p0, p1, p2}, Lcom/anagh/weather/network/j;->g(Landroid/location/Location;J)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_3

    .line 67
    .line 68
    invoke-static {v1, p0}, Lcom/anagh/weather/network/j;->h(Landroid/location/Location;Landroid/location/Location;)Landroid/location/Location;

    .line 69
    .line 70
    .line 71
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    :cond_3
    :goto_1
    sget-object p0, Lcom/anagh/weather/network/j;->n:Landroid/location/Location;

    .line 73
    .line 74
    invoke-static {p0, p1, p2}, Lcom/anagh/weather/network/j;->g(Landroid/location/Location;J)Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-eqz p1, :cond_4

    .line 79
    .line 80
    invoke-static {v1, p0}, Lcom/anagh/weather/network/j;->h(Landroid/location/Location;Landroid/location/Location;)Landroid/location/Location;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    :cond_4
    return-object v1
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
.end method

.method public static f(Landroid/location/Location;)Z
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p0}, Landroid/location/Location;->hasAccuracy()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/location/Location;->getAccuracy()F

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    const v0, 0x44bb8000    # 1500.0f

    .line 15
    .line 16
    .line 17
    cmpg-float p0, p0, v0

    .line 18
    .line 19
    if-gtz p0, :cond_1

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 23
    return p0

    .line 24
    :cond_2
    :goto_1
    const/4 p0, 0x1

    .line 25
    return p0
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

.method public static g(Landroid/location/Location;J)Z
    .locals 6

    .line 1
    if-eqz p0, :cond_2

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/location/Location;->getTime()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    cmp-long v4, v0, v2

    .line 10
    .line 11
    if-gtz v4, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    invoke-virtual {p0}, Landroid/location/Location;->getTime()J

    .line 19
    .line 20
    .line 21
    move-result-wide v4

    .line 22
    sub-long/2addr v0, v4

    .line 23
    cmp-long v4, v0, v2

    .line 24
    .line 25
    if-ltz v4, :cond_2

    .line 26
    .line 27
    cmp-long v2, v0, p1

    .line 28
    .line 29
    if-lez v2, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-static {p0}, Lcom/anagh/weather/network/j;->f(Landroid/location/Location;)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    return p0

    .line 37
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 38
    return p0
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

.method public static h(Landroid/location/Location;Landroid/location/Location;)Landroid/location/Location;
    .locals 5

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-object p1

    .line 4
    :cond_0
    if-nez p1, :cond_1

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_1
    invoke-virtual {p0}, Landroid/location/Location;->getTime()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-virtual {p1}, Landroid/location/Location;->getTime()J

    .line 12
    .line 13
    .line 14
    move-result-wide v2

    .line 15
    cmp-long v4, v0, v2

    .line 16
    .line 17
    if-ltz v4, :cond_2

    .line 18
    .line 19
    :goto_0
    return-object p0

    .line 20
    :cond_2
    return-object p1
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

.method public static j(Landroid/location/LocationManager;Ljava/lang/String;)Landroid/location/Location;
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Landroid/location/LocationManager;->getLastKnownLocation(Ljava/lang/String;)Landroid/location/Location;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    return-object p0

    .line 6
    :catchall_0
    const/4 p0, 0x0

    .line 7
    return-object p0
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
.method public final a(Landroid/location/Location;Lcom/anagh/weather/network/i;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/weather/network/j;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    if-eqz p1, :cond_1

    .line 13
    .line 14
    sput-object p1, Lcom/anagh/weather/network/j;->n:Landroid/location/Location;

    .line 15
    .line 16
    :cond_1
    iget-object v0, p0, Lcom/anagh/weather/network/j;->g:Lcom/anagh/weather/network/e;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    iget-object v2, p0, Lcom/anagh/weather/network/j;->f:Landroid/os/Handler;

    .line 22
    .line 23
    invoke-virtual {v2, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 24
    .line 25
    .line 26
    iput-object v1, p0, Lcom/anagh/weather/network/j;->g:Lcom/anagh/weather/network/e;

    .line 27
    .line 28
    :cond_2
    iget-object v0, p0, Lcom/anagh/weather/network/j;->h:Lcom/anagh/weather/network/f;

    .line 29
    .line 30
    if-eqz v0, :cond_3

    .line 31
    .line 32
    iget-object v2, p0, Lcom/anagh/weather/network/j;->f:Landroid/os/Handler;

    .line 33
    .line 34
    invoke-virtual {v2, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 35
    .line 36
    .line 37
    iput-object v1, p0, Lcom/anagh/weather/network/j;->h:Lcom/anagh/weather/network/f;

    .line 38
    .line 39
    :cond_3
    new-instance v0, LB3/l;

    .line 40
    .line 41
    const/16 v2, 0x12

    .line 42
    .line 43
    invoke-direct {v0, v2, p0}, LB3/l;-><init>(ILjava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    if-ne v2, v3, :cond_4

    .line 55
    .line 56
    sget-object v2, Lt4/f;->b:Lf4/e;

    .line 57
    .line 58
    invoke-virtual {v2, v0}, Lf4/e;->b(Ljava/lang/Runnable;)Lh4/b;

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_4
    invoke-virtual {v0}, LB3/l;->run()V

    .line 63
    .line 64
    .line 65
    :goto_0
    iget-object v0, p0, Lcom/anagh/weather/network/j;->c:Lcom/anagh/weather/network/h;

    .line 66
    .line 67
    iput-object v1, p0, Lcom/anagh/weather/network/j;->c:Lcom/anagh/weather/network/h;

    .line 68
    .line 69
    if-eqz v0, :cond_5

    .line 70
    .line 71
    invoke-interface {v0, p1, p2}, Lcom/anagh/weather/network/h;->gotLocation(Landroid/location/Location;Lcom/anagh/weather/network/i;)V

    .line 72
    .line 73
    .line 74
    :cond_5
    :goto_1
    return-void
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
.end method

.method public final b(Landroid/content/Context;Lcom/anagh/weather/network/h;)V
    .locals 2

    .line 1
    iput-object p2, p0, Lcom/anagh/weather/network/j;->c:Lcom/anagh/weather/network/h;

    .line 2
    .line 3
    iget-object p2, p0, Lcom/anagh/weather/network/j;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p2, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 7
    .line 8
    .line 9
    const/4 p2, 0x0

    .line 10
    iput-object p2, p0, Lcom/anagh/weather/network/j;->i:Lcom/anagh/weather/network/i;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-ne p2, v0, :cond_0

    .line 25
    .line 26
    sget-object p2, Lt4/f;->b:Lf4/e;

    .line 27
    .line 28
    new-instance v0, Lcom/anagh/weather/network/e;

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-direct {v0, p0, p1, v1}, Lcom/anagh/weather/network/e;-><init>(Lcom/anagh/weather/network/j;Landroid/content/Context;I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p2, v0}, Lf4/e;->b(Ljava/lang/Runnable;)Lh4/b;

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    invoke-virtual {p0, p1}, Lcom/anagh/weather/network/j;->c(Landroid/content/Context;)V

    .line 39
    .line 40
    .line 41
    return-void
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

.method public final c(Landroid/content/Context;)V
    .locals 6

    .line 1
    invoke-static {p1}, Lw3/j0;->y(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sget-object v1, Lcom/anagh/weather/network/i;->k:Lcom/anagh/weather/network/i;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, v2, v1}, Lcom/anagh/weather/network/j;->a(Landroid/location/Location;Lcom/anagh/weather/network/i;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/anagh/weather/network/j;->a:Landroid/location/LocationManager;

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    const-string v0, "location"

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Landroid/location/LocationManager;

    .line 25
    .line 26
    iput-object v0, p0, Lcom/anagh/weather/network/j;->a:Landroid/location/LocationManager;

    .line 27
    .line 28
    :cond_1
    iget-object v0, p0, Lcom/anagh/weather/network/j;->a:Landroid/location/LocationManager;

    .line 29
    .line 30
    sget-object v3, Lcom/anagh/weather/network/i;->l:Lcom/anagh/weather/network/i;

    .line 31
    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0, v2, v3}, Lcom/anagh/weather/network/j;->a(Landroid/location/Location;Lcom/anagh/weather/network/i;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_2
    const-wide/32 v4, 0x1d4c0

    .line 39
    .line 40
    .line 41
    invoke-static {p1, v4, v5}, Lcom/anagh/weather/network/j;->e(Landroid/content/Context;J)Landroid/location/Location;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Landroid/location/Location;->getTime()J

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v0, v2}, Lcom/anagh/weather/network/j;->a(Landroid/location/Location;Lcom/anagh/weather/network/i;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_3
    :try_start_0
    iget-object v0, p0, Lcom/anagh/weather/network/j;->a:Landroid/location/LocationManager;

    .line 58
    .line 59
    const-string v4, "gps"

    .line 60
    .line 61
    invoke-virtual {v0, v4}, Landroid/location/LocationManager;->isProviderEnabled(Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    iput-boolean v0, p0, Lcom/anagh/weather/network/j;->d:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :catchall_0
    iput-object v3, p0, Lcom/anagh/weather/network/j;->i:Lcom/anagh/weather/network/i;

    .line 69
    .line 70
    :goto_0
    :try_start_1
    iget-object v0, p0, Lcom/anagh/weather/network/j;->a:Landroid/location/LocationManager;

    .line 71
    .line 72
    const-string v4, "network"

    .line 73
    .line 74
    invoke-virtual {v0, v4}, Landroid/location/LocationManager;->isProviderEnabled(Ljava/lang/String;)Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    iput-boolean v0, p0, Lcom/anagh/weather/network/j;->e:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :catchall_1
    iput-object v3, p0, Lcom/anagh/weather/network/j;->i:Lcom/anagh/weather/network/i;

    .line 82
    .line 83
    :goto_1
    new-instance v0, Lcom/anagh/weather/network/e;

    .line 84
    .line 85
    const/4 v3, 0x1

    .line 86
    invoke-direct {v0, p0, p1, v3}, Lcom/anagh/weather/network/e;-><init>(Lcom/anagh/weather/network/j;Landroid/content/Context;I)V

    .line 87
    .line 88
    .line 89
    iput-object v0, p0, Lcom/anagh/weather/network/j;->g:Lcom/anagh/weather/network/e;

    .line 90
    .line 91
    iget-object v0, p0, Lcom/anagh/weather/network/j;->f:Landroid/os/Handler;

    .line 92
    .line 93
    iget-object v3, p0, Lcom/anagh/weather/network/j;->g:Lcom/anagh/weather/network/e;

    .line 94
    .line 95
    const-wide/16 v4, 0x2710

    .line 96
    .line 97
    invoke-virtual {v0, v3, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 98
    .line 99
    .line 100
    invoke-static {p1}, Lcom/anagh/openliquid/LauncherIOSApplication;->b(Landroid/content/Context;)Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-nez v0, :cond_4

    .line 105
    .line 106
    :try_start_2
    invoke-static {p1}, Lm2/b;->a(Landroid/content/Context;)Lm2/a;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-static {}, LV1/l;->b()LV1/l;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    new-instance v4, Ld1/b;

    .line 115
    .line 116
    const/16 v5, 0xa

    .line 117
    .line 118
    invoke-direct {v4, v5, v0}, Ld1/b;-><init>(ILjava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    iput-object v4, v3, LV1/l;->d:Ljava/lang/Object;

    .line 122
    .line 123
    const/16 v4, 0x96e

    .line 124
    .line 125
    iput v4, v3, LV1/l;->c:I

    .line 126
    .line 127
    invoke-virtual {v3}, LV1/l;->a()LV1/l;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    const/4 v4, 0x0

    .line 132
    invoke-virtual {v0, v4, v3}, LU1/f;->b(ILV1/l;)Lr2/l;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    new-instance v4, LI3/l;

    .line 137
    .line 138
    invoke-direct {v4, p0, p1, v0}, LI3/l;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    .line 143
    .line 144
    sget-object v0, Lr2/h;->a:LT0/b;

    .line 145
    .line 146
    new-instance v5, Lr2/i;

    .line 147
    .line 148
    invoke-direct {v5, v0, v4}, Lr2/i;-><init>(Ljava/util/concurrent/Executor;Lr2/b;)V

    .line 149
    .line 150
    .line 151
    iget-object v0, v3, Lr2/l;->b:Lcom/bumptech/glide/manager/w;

    .line 152
    .line 153
    invoke-virtual {v0, v5}, Lcom/bumptech/glide/manager/w;->h(Lr2/i;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v3}, Lr2/l;->l()V
    :try_end_2
    .catch Ljava/lang/SecurityException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 157
    .line 158
    .line 159
    goto :goto_2

    .line 160
    :catchall_2
    move-exception v0

    .line 161
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    invoke-virtual {p0, p1}, Lcom/anagh/weather/network/j;->i(Landroid/content/Context;)V

    .line 165
    .line 166
    .line 167
    goto :goto_2

    .line 168
    :catch_0
    iput-object v1, p0, Lcom/anagh/weather/network/j;->i:Lcom/anagh/weather/network/i;

    .line 169
    .line 170
    invoke-virtual {p0, v2, v1}, Lcom/anagh/weather/network/j;->a(Landroid/location/Location;Lcom/anagh/weather/network/i;)V

    .line 171
    .line 172
    .line 173
    goto :goto_2

    .line 174
    :cond_4
    invoke-virtual {p0, p1}, Lcom/anagh/weather/network/j;->i(Landroid/content/Context;)V

    .line 175
    .line 176
    .line 177
    :goto_2
    return-void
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

.method public final i(Landroid/content/Context;)V
    .locals 12

    .line 1
    iget-object v0, p0, Lcom/anagh/weather/network/j;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_9

    .line 10
    .line 11
    :cond_0
    iget-object v1, p0, Lcom/anagh/weather/network/j;->a:Landroid/location/LocationManager;

    .line 12
    .line 13
    const/4 v8, 0x0

    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    sget-object p1, Lcom/anagh/weather/network/i;->l:Lcom/anagh/weather/network/i;

    .line 17
    .line 18
    invoke-virtual {p0, v8, p1}, Lcom/anagh/weather/network/j;->a(Landroid/location/Location;Lcom/anagh/weather/network/i;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    iget-boolean v0, p0, Lcom/anagh/weather/network/j;->e:Z

    .line 23
    .line 24
    const/4 v9, 0x1

    .line 25
    const/4 v10, 0x0

    .line 26
    if-eqz v0, :cond_3

    .line 27
    .line 28
    iget-object v11, p0, Lcom/anagh/weather/network/j;->k:Ljava/lang/Object;

    .line 29
    .line 30
    monitor-enter v11

    .line 31
    :try_start_0
    iget-object v0, p0, Lcom/anagh/weather/network/j;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    monitor-exit v11
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    return-void

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    move-object p1, v0

    .line 43
    goto :goto_2

    .line 44
    :cond_2
    :try_start_1
    const-string v2, "network"

    .line 45
    .line 46
    iget-object v6, p0, Lcom/anagh/weather/network/j;->m:Lcom/anagh/weather/network/g;

    .line 47
    .line 48
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 49
    .line 50
    .line 51
    move-result-object v7

    .line 52
    const-wide/16 v3, 0x0

    .line 53
    .line 54
    const/4 v5, 0x0

    .line 55
    invoke-virtual/range {v1 .. v7}, Landroid/location/LocationManager;->requestLocationUpdates(Ljava/lang/String;JFLandroid/location/LocationListener;Landroid/os/Looper;)V
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 56
    .line 57
    .line 58
    const/4 v0, 0x1

    .line 59
    goto :goto_1

    .line 60
    :catchall_1
    move-exception v0

    .line 61
    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :catch_0
    sget-object v0, Lcom/anagh/weather/network/i;->k:Lcom/anagh/weather/network/i;

    .line 66
    .line 67
    iput-object v0, p0, Lcom/anagh/weather/network/j;->i:Lcom/anagh/weather/network/i;

    .line 68
    .line 69
    :goto_0
    const/4 v0, 0x0

    .line 70
    :goto_1
    monitor-exit v11

    .line 71
    move v11, v0

    .line 72
    goto :goto_3

    .line 73
    :goto_2
    monitor-exit v11
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 74
    throw p1

    .line 75
    :cond_3
    const/4 v11, 0x0

    .line 76
    :goto_3
    if-eqz v11, :cond_5

    .line 77
    .line 78
    iget-boolean v0, p0, Lcom/anagh/weather/network/j;->d:Z

    .line 79
    .line 80
    if-eqz v0, :cond_5

    .line 81
    .line 82
    iget-object v0, p0, Lcom/anagh/weather/network/j;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-nez v0, :cond_5

    .line 89
    .line 90
    iget-object v0, p0, Lcom/anagh/weather/network/j;->h:Lcom/anagh/weather/network/f;

    .line 91
    .line 92
    if-eqz v0, :cond_4

    .line 93
    .line 94
    iget-object v1, p0, Lcom/anagh/weather/network/j;->f:Landroid/os/Handler;

    .line 95
    .line 96
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 97
    .line 98
    .line 99
    :cond_4
    new-instance v0, Lcom/anagh/weather/network/f;

    .line 100
    .line 101
    const/4 v1, 0x0

    .line 102
    invoke-direct {v0, p0, v10, v1}, Lcom/anagh/weather/network/f;-><init>(Lcom/anagh/weather/network/j;ZI)V

    .line 103
    .line 104
    .line 105
    iput-object v0, p0, Lcom/anagh/weather/network/j;->h:Lcom/anagh/weather/network/f;

    .line 106
    .line 107
    iget-object v1, p0, Lcom/anagh/weather/network/j;->f:Landroid/os/Handler;

    .line 108
    .line 109
    const-wide/16 v2, 0x9c4

    .line 110
    .line 111
    invoke-virtual {v1, v0, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 112
    .line 113
    .line 114
    goto :goto_7

    .line 115
    :cond_5
    if-nez v11, :cond_7

    .line 116
    .line 117
    iget-boolean v0, p0, Lcom/anagh/weather/network/j;->d:Z

    .line 118
    .line 119
    if-eqz v0, :cond_7

    .line 120
    .line 121
    iget-object v10, p0, Lcom/anagh/weather/network/j;->k:Ljava/lang/Object;

    .line 122
    .line 123
    monitor-enter v10

    .line 124
    :try_start_3
    iget-object v0, p0, Lcom/anagh/weather/network/j;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 125
    .line 126
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-eqz v0, :cond_6

    .line 131
    .line 132
    monitor-exit v10
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 133
    goto :goto_9

    .line 134
    :catchall_2
    move-exception v0

    .line 135
    move-object p1, v0

    .line 136
    goto :goto_6

    .line 137
    :cond_6
    :try_start_4
    const-string v2, "gps"

    .line 138
    .line 139
    iget-object v6, p0, Lcom/anagh/weather/network/j;->l:Lcom/anagh/weather/network/g;

    .line 140
    .line 141
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 142
    .line 143
    .line 144
    move-result-object v7

    .line 145
    const-wide/16 v3, 0x0

    .line 146
    .line 147
    const/4 v5, 0x0

    .line 148
    invoke-virtual/range {v1 .. v7}, Landroid/location/LocationManager;->requestLocationUpdates(Ljava/lang/String;JFLandroid/location/LocationListener;Landroid/os/Looper;)V
    :try_end_4
    .catch Ljava/lang/SecurityException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 149
    .line 150
    .line 151
    goto :goto_5

    .line 152
    :catchall_3
    move-exception v0

    .line 153
    :try_start_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    goto :goto_4

    .line 157
    :catch_1
    sget-object v0, Lcom/anagh/weather/network/i;->k:Lcom/anagh/weather/network/i;

    .line 158
    .line 159
    iput-object v0, p0, Lcom/anagh/weather/network/j;->i:Lcom/anagh/weather/network/i;

    .line 160
    .line 161
    :goto_4
    move v9, v11

    .line 162
    :goto_5
    monitor-exit v10

    .line 163
    move v11, v9

    .line 164
    goto :goto_7

    .line 165
    :goto_6
    monitor-exit v10
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 166
    throw p1

    .line 167
    :cond_7
    :goto_7
    if-nez v11, :cond_a

    .line 168
    .line 169
    invoke-static {p1}, Lcom/anagh/weather/network/j;->d(Landroid/content/Context;)Landroid/location/Location;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    if-eqz p1, :cond_8

    .line 174
    .line 175
    invoke-virtual {p0, p1, v8}, Lcom/anagh/weather/network/j;->a(Landroid/location/Location;Lcom/anagh/weather/network/i;)V

    .line 176
    .line 177
    .line 178
    goto :goto_9

    .line 179
    :cond_8
    iget-object p1, p0, Lcom/anagh/weather/network/j;->i:Lcom/anagh/weather/network/i;

    .line 180
    .line 181
    if-eqz p1, :cond_9

    .line 182
    .line 183
    goto :goto_8

    .line 184
    :cond_9
    sget-object p1, Lcom/anagh/weather/network/i;->l:Lcom/anagh/weather/network/i;

    .line 185
    .line 186
    :goto_8
    invoke-virtual {p0, v8, p1}, Lcom/anagh/weather/network/j;->a(Landroid/location/Location;Lcom/anagh/weather/network/i;)V

    .line 187
    .line 188
    .line 189
    :cond_a
    :goto_9
    return-void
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
