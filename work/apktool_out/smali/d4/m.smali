.class public final Ld4/m;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final m:Ld4/m;


# instance fields
.field public volatile a:Lcom/anagh/weather/network/d;

.field public final b:Landroid/os/Handler;

.field public final c:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public final d:Ljava/lang/Object;

.field public e:Z

.field public f:Z

.field public g:J

.field public h:Ljava/lang/String;

.field public i:Ljava/lang/String;

.field public j:J

.field public k:I

.field public volatile l:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ld4/m;

    .line 2
    .line 3
    invoke-direct {v0}, Ld4/m;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ld4/m;->m:Ld4/m;

    .line 7
    .line 8
    return-void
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

.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/anagh/weather/network/d;->l:Lcom/anagh/weather/network/d;

    .line 5
    .line 6
    iput-object v0, p0, Ld4/m;->a:Lcom/anagh/weather/network/d;

    .line 7
    .line 8
    new-instance v0, Landroid/os/Handler;

    .line 9
    .line 10
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Ld4/m;->b:Landroid/os/Handler;

    .line 18
    .line 19
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Ld4/m;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 25
    .line 26
    new-instance v0, Ljava/lang/Object;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Ld4/m;->d:Ljava/lang/Object;

    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    iput-boolean v0, p0, Ld4/m;->e:Z

    .line 35
    .line 36
    iput-boolean v0, p0, Ld4/m;->f:Z

    .line 37
    .line 38
    const-wide/16 v1, 0x0

    .line 39
    .line 40
    iput-wide v1, p0, Ld4/m;->g:J

    .line 41
    .line 42
    const-string v3, ""

    .line 43
    .line 44
    iput-object v3, p0, Ld4/m;->h:Ljava/lang/String;

    .line 45
    .line 46
    iput-object v3, p0, Ld4/m;->i:Ljava/lang/String;

    .line 47
    .line 48
    iput-wide v1, p0, Ld4/m;->j:J

    .line 49
    .line 50
    iput v0, p0, Ld4/m;->k:I

    .line 51
    .line 52
    iput-wide v1, p0, Ld4/m;->l:J

    .line 53
    .line 54
    return-void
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

.method public static f(Ljava/util/List;)Ljava/lang/String;
    .locals 3

    .line 1
    if-eqz p0, :cond_2

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Landroid/location/Address;

    .line 15
    .line 16
    if-eqz p0, :cond_2

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/location/Address;->getLocality()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p0}, Landroid/location/Address;->getSubAdminArea()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {p0}, Landroid/location/Address;->getAdminArea()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_1

    .line 42
    .line 43
    move-object v0, v1

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    move-object v0, p0

    .line 46
    :goto_0
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    if-nez p0, :cond_2

    .line 51
    .line 52
    return-object v0

    .line 53
    :cond_2
    const/4 p0, 0x0

    .line 54
    return-object p0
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
    .line 108
.end method


# virtual methods
.method public final a(Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/CurrentResponse;Lcom/anagh/weather/model/openweathermodel/HourlyResponse;Lcom/anagh/weather/model/openweathermodel/DailyResponse;)V
    .locals 2

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    move-object v0, p1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p2}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :goto_0
    const/4 v1, 0x0

    .line 16
    invoke-virtual {p0, v0, p2, v1}, Ld4/m;->b(Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/CurrentResponse;Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    iget-object p2, p0, Ld4/m;->b:Landroid/os/Handler;

    .line 20
    .line 21
    if-eqz p3, :cond_2

    .line 22
    .line 23
    new-instance v0, LB3/t;

    .line 24
    .line 25
    const/16 v1, 0x18

    .line 26
    .line 27
    invoke-direct {v0, p0, p1, p3, v1}, LB3/t;-><init>(Ld4/m;Ljava/lang/String;Ljava/lang/Object;I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 31
    .line 32
    .line 33
    :cond_2
    if-eqz p4, :cond_3

    .line 34
    .line 35
    new-instance p3, LB3/t;

    .line 36
    .line 37
    const/16 v0, 0x16

    .line 38
    .line 39
    invoke-direct {p3, p0, p1, p4, v0}, LB3/t;-><init>(Ld4/m;Ljava/lang/String;Ljava/lang/Object;I)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2, p3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 43
    .line 44
    .line 45
    :cond_3
    return-void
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
.end method

.method public final b(Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/CurrentResponse;Ljava/lang/Throwable;)V
    .locals 7

    .line 1
    iget-object v0, p0, Ld4/m;->b:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, Lcom/anagh/openliquid/internal/z;

    .line 4
    .line 5
    const/4 v6, 0x5

    .line 6
    move-object v2, p0

    .line 7
    move-object v3, p1

    .line 8
    move-object v4, p2

    .line 9
    move-object v5, p3

    .line 10
    invoke-direct/range {v1 .. v6}, Lcom/anagh/openliquid/internal/z;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    return-void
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
.end method

.method public final c(Lcom/anagh/weather/network/o;Lcom/anagh/weather/network/m;)V
    .locals 3

    .line 1
    iget-object v0, p0, Ld4/m;->b:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, LB3/t;

    .line 4
    .line 5
    const/16 v2, 0x19

    .line 6
    .line 7
    invoke-direct {v1, v2, p2, p1}, LB3/t;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    return-void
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

.method public final d(Landroid/content/Context;Lcom/anagh/weather/network/o;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lcom/anagh/weather/network/n;->x(Landroid/content/Context;)Lcom/anagh/weather/network/m;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p1, Lcom/anagh/weather/network/m;->b:Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p1, Lcom/anagh/weather/network/m;->c:Lcom/anagh/weather/model/openweathermodel/HourlyResponse;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p1, Lcom/anagh/weather/network/m;->d:Lcom/anagh/weather/model/openweathermodel/DailyResponse;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object p1, p0, Ld4/m;->b:Landroid/os/Handler;

    .line 19
    .line 20
    new-instance v0, LB3/l;

    .line 21
    .line 22
    const/16 v1, 0x13

    .line 23
    .line 24
    invoke-direct {v0, v1, p2}, LB3/l;-><init>(ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    :goto_0
    invoke-virtual {p0, p2, p1}, Ld4/m;->c(Lcom/anagh/weather/network/o;Lcom/anagh/weather/network/m;)V

    .line 32
    .line 33
    .line 34
    return-void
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

.method public final e(Landroid/content/Context;Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    invoke-static {p1}, Lcom/anagh/weather/network/n;->x(Landroid/content/Context;)Lcom/anagh/weather/network/m;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p1, Lcom/anagh/weather/network/m;->d:Lcom/anagh/weather/model/openweathermodel/DailyResponse;

    .line 6
    .line 7
    iget-object v1, p1, Lcom/anagh/weather/network/m;->c:Lcom/anagh/weather/model/openweathermodel/HourlyResponse;

    .line 8
    .line 9
    iget-object v2, p1, Lcom/anagh/weather/network/m;->b:Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 10
    .line 11
    if-nez v2, :cond_2

    .line 12
    .line 13
    if-nez v1, :cond_2

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    if-eqz p2, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "ConnectionFailed"

    .line 24
    .line 25
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    const/4 p1, 0x0

    .line 29
    invoke-virtual {p0, p1, p1, p2}, Ld4/m;->b(Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/CurrentResponse;Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_2
    :goto_1
    iget-object p1, p1, Lcom/anagh/weather/network/m;->a:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {p0, p1, v2, v1, v0}, Ld4/m;->a(Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/CurrentResponse;Lcom/anagh/weather/model/openweathermodel/HourlyResponse;Lcom/anagh/weather/model/openweathermodel/DailyResponse;)V

    .line 36
    .line 37
    .line 38
    return-void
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

.method public final g(Landroid/content/Context;Ljava/lang/String;DDZZLjava/lang/String;Ljava/lang/String;I)V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v4, p9

    .line 4
    .line 5
    move-object/from16 v5, p10

    .line 6
    .line 7
    move/from16 v12, p11

    .line 8
    .line 9
    const-string v2, ""

    .line 10
    .line 11
    :try_start_0
    invoke-virtual {v1, v12}, Ld4/m;->m(I)Z

    .line 12
    .line 13
    .line 14
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_f

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v1, v12}, Ld4/m;->h(I)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    :try_start_1
    invoke-static/range {p3 .. p4}, Lcom/anagh/weather/network/n;->E(D)D

    .line 22
    .line 23
    .line 24
    move-result-wide v14

    .line 25
    invoke-static/range {p5 .. p6}, Lcom/anagh/weather/network/n;->E(D)D

    .line 26
    .line 27
    .line 28
    move-result-wide v16

    .line 29
    new-instance v0, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-static/range {p3 .. p6}, Lcom/anagh/weather/network/n;->b(DD)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v3, "|"

    .line 42
    .line 43
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v3, "|"

    .line 50
    .line 51
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_f

    .line 61
    const/16 v18, 0x1

    .line 62
    .line 63
    if-nez p7, :cond_4

    .line 64
    .line 65
    :try_start_2
    invoke-static/range {p1 .. p1}, Lcom/anagh/weather/network/n;->l(Landroid/content/Context;)J

    .line 66
    .line 67
    .line 68
    move-result-wide v6
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 69
    const/4 v3, 0x1

    .line 70
    move-wide/from16 v8, p3

    .line 71
    .line 72
    move-wide/from16 v10, p5

    .line 73
    .line 74
    move-object v13, v2

    .line 75
    move-object/from16 v2, p1

    .line 76
    .line 77
    :try_start_3
    invoke-static/range {v2 .. v11}, Lcom/anagh/weather/network/n;->t(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;JDD)Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_1

    .line 82
    .line 83
    const/4 v3, 0x2

    .line 84
    move-object/from16 v2, p1

    .line 85
    .line 86
    move-wide/from16 v8, p3

    .line 87
    .line 88
    move-wide/from16 v10, p5

    .line 89
    .line 90
    move-object/from16 v4, p9

    .line 91
    .line 92
    move-object/from16 v5, p10

    .line 93
    .line 94
    invoke-static/range {v2 .. v11}, Lcom/anagh/weather/network/n;->t(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;JDD)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_1

    .line 99
    .line 100
    const/4 v3, 0x3

    .line 101
    move-object/from16 v2, p1

    .line 102
    .line 103
    move-wide/from16 v8, p3

    .line 104
    .line 105
    move-wide/from16 v10, p5

    .line 106
    .line 107
    move-object/from16 v4, p9

    .line 108
    .line 109
    move-object/from16 v5, p10

    .line 110
    .line 111
    invoke-static/range {v2 .. v11}, Lcom/anagh/weather/network/n;->t(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;JDD)Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-eqz v0, :cond_2

    .line 116
    .line 117
    const/4 v0, 0x1

    .line 118
    goto :goto_0

    .line 119
    :cond_1
    move-object/from16 v2, p1

    .line 120
    .line 121
    :cond_2
    const/4 v0, 0x0

    .line 122
    :goto_0
    if-eqz v0, :cond_5

    .line 123
    .line 124
    invoke-static {v2}, Lcom/anagh/weather/network/n;->x(Landroid/content/Context;)Lcom/anagh/weather/network/m;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    iget-object v3, v0, Lcom/anagh/weather/network/m;->b:Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 129
    .line 130
    if-eqz v3, :cond_5

    .line 131
    .line 132
    iget-object v3, v0, Lcom/anagh/weather/network/m;->c:Lcom/anagh/weather/model/openweathermodel/HourlyResponse;

    .line 133
    .line 134
    if-eqz v3, :cond_5

    .line 135
    .line 136
    iget-object v3, v0, Lcom/anagh/weather/network/m;->d:Lcom/anagh/weather/model/openweathermodel/DailyResponse;

    .line 137
    .line 138
    if-eqz v3, :cond_5

    .line 139
    .line 140
    invoke-static/range {p2 .. p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    if-nez v3, :cond_3

    .line 145
    .line 146
    move-object/from16 v3, p2

    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_3
    iget-object v3, v0, Lcom/anagh/weather/network/m;->a:Ljava/lang/String;

    .line 150
    .line 151
    :goto_1
    iget-object v4, v0, Lcom/anagh/weather/network/m;->b:Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 152
    .line 153
    iget-object v5, v0, Lcom/anagh/weather/network/m;->c:Lcom/anagh/weather/model/openweathermodel/HourlyResponse;

    .line 154
    .line 155
    iget-object v0, v0, Lcom/anagh/weather/network/m;->d:Lcom/anagh/weather/model/openweathermodel/DailyResponse;

    .line 156
    .line 157
    invoke-virtual {v1, v3, v4, v5, v0}, Ld4/m;->a(Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/CurrentResponse;Lcom/anagh/weather/model/openweathermodel/HourlyResponse;Lcom/anagh/weather/model/openweathermodel/DailyResponse;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 158
    .line 159
    .line 160
    invoke-virtual {v1, v12}, Ld4/m;->h(I)V

    .line 161
    .line 162
    .line 163
    return-void

    .line 164
    :catchall_0
    move-exception v0

    .line 165
    :goto_2
    move-object v3, v2

    .line 166
    :goto_3
    move-object v2, v13

    .line 167
    :goto_4
    const/4 v13, 0x0

    .line 168
    goto/16 :goto_1f

    .line 169
    .line 170
    :catchall_1
    move-exception v0

    .line 171
    move-object v13, v2

    .line 172
    move-object/from16 v2, p1

    .line 173
    .line 174
    goto :goto_2

    .line 175
    :cond_4
    move-object v13, v2

    .line 176
    move-object/from16 v2, p1

    .line 177
    .line 178
    :cond_5
    :try_start_4
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 179
    .line 180
    .line 181
    move-result-wide v3

    .line 182
    iget-object v5, v1, Ld4/m;->d:Ljava/lang/Object;

    .line 183
    .line 184
    monitor-enter v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 185
    :try_start_5
    iget-object v0, v1, Ld4/m;->i:Ljava/lang/String;

    .line 186
    .line 187
    invoke-virtual {v13, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v0

    .line 191
    if-eqz v0, :cond_7

    .line 192
    .line 193
    iget-wide v6, v1, Ld4/m;->j:J

    .line 194
    .line 195
    sub-long/2addr v3, v6

    .line 196
    const-wide/16 v6, 0x0

    .line 197
    .line 198
    cmp-long v0, v3, v6

    .line 199
    .line 200
    if-ltz v0, :cond_7

    .line 201
    .line 202
    const-wide/16 v6, 0x1388

    .line 203
    .line 204
    cmp-long v0, v3, v6

    .line 205
    .line 206
    if-gez v0, :cond_7

    .line 207
    .line 208
    invoke-static {v2}, Lcom/anagh/weather/network/n;->x(Landroid/content/Context;)Lcom/anagh/weather/network/m;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    iget-object v3, v0, Lcom/anagh/weather/network/m;->b:Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 213
    .line 214
    if-nez v3, :cond_6

    .line 215
    .line 216
    iget-object v4, v0, Lcom/anagh/weather/network/m;->c:Lcom/anagh/weather/model/openweathermodel/HourlyResponse;

    .line 217
    .line 218
    if-nez v4, :cond_6

    .line 219
    .line 220
    iget-object v4, v0, Lcom/anagh/weather/network/m;->d:Lcom/anagh/weather/model/openweathermodel/DailyResponse;

    .line 221
    .line 222
    if-eqz v4, :cond_7

    .line 223
    .line 224
    goto :goto_5

    .line 225
    :catchall_2
    move-exception v0

    .line 226
    move-object v3, v2

    .line 227
    goto/16 :goto_1e

    .line 228
    .line 229
    :cond_6
    :goto_5
    iget-object v4, v0, Lcom/anagh/weather/network/m;->a:Ljava/lang/String;

    .line 230
    .line 231
    iget-object v6, v0, Lcom/anagh/weather/network/m;->c:Lcom/anagh/weather/model/openweathermodel/HourlyResponse;

    .line 232
    .line 233
    iget-object v0, v0, Lcom/anagh/weather/network/m;->d:Lcom/anagh/weather/model/openweathermodel/DailyResponse;

    .line 234
    .line 235
    invoke-virtual {v1, v4, v3, v6, v0}, Ld4/m;->a(Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/CurrentResponse;Lcom/anagh/weather/model/openweathermodel/HourlyResponse;Lcom/anagh/weather/model/openweathermodel/DailyResponse;)V

    .line 236
    .line 237
    .line 238
    monitor-exit v5
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 239
    invoke-virtual {v1, v12}, Ld4/m;->h(I)V

    .line 240
    .line 241
    .line 242
    return-void

    .line 243
    :cond_7
    :try_start_6
    monitor-exit v5
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 244
    :try_start_7
    invoke-static {v2, v13}, Lcom/anagh/weather/network/n;->M(Landroid/content/Context;Ljava/lang/String;)Z

    .line 245
    .line 246
    .line 247
    move-result v0

    .line 248
    if-nez v0, :cond_a

    .line 249
    .line 250
    invoke-static {v2}, Lcom/anagh/weather/network/n;->x(Landroid/content/Context;)Lcom/anagh/weather/network/m;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    iget-object v3, v0, Lcom/anagh/weather/network/m;->b:Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 255
    .line 256
    if-nez v3, :cond_8

    .line 257
    .line 258
    iget-object v4, v0, Lcom/anagh/weather/network/m;->c:Lcom/anagh/weather/model/openweathermodel/HourlyResponse;

    .line 259
    .line 260
    if-nez v4, :cond_8

    .line 261
    .line 262
    iget-object v4, v0, Lcom/anagh/weather/network/m;->d:Lcom/anagh/weather/model/openweathermodel/DailyResponse;

    .line 263
    .line 264
    if-eqz v4, :cond_9

    .line 265
    .line 266
    :cond_8
    iget-object v4, v0, Lcom/anagh/weather/network/m;->a:Ljava/lang/String;

    .line 267
    .line 268
    iget-object v5, v0, Lcom/anagh/weather/network/m;->c:Lcom/anagh/weather/model/openweathermodel/HourlyResponse;

    .line 269
    .line 270
    iget-object v0, v0, Lcom/anagh/weather/network/m;->d:Lcom/anagh/weather/model/openweathermodel/DailyResponse;

    .line 271
    .line 272
    invoke-virtual {v1, v4, v3, v5, v0}, Ld4/m;->a(Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/CurrentResponse;Lcom/anagh/weather/model/openweathermodel/HourlyResponse;Lcom/anagh/weather/model/openweathermodel/DailyResponse;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 273
    .line 274
    .line 275
    :cond_9
    invoke-virtual {v1, v12}, Ld4/m;->h(I)V

    .line 276
    .line 277
    .line 278
    return-void

    .line 279
    :cond_a
    :try_start_8
    invoke-static {v2}, Ld4/a;->b(Landroid/content/Context;)Z

    .line 280
    .line 281
    .line 282
    move-result v0

    .line 283
    const/4 v9, 0x0

    .line 284
    if-eqz v0, :cond_b

    .line 285
    .line 286
    invoke-static {v2, v13}, Lcom/anagh/weather/network/n;->d(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 287
    .line 288
    .line 289
    :try_start_9
    invoke-virtual {v1, v2, v9}, Ld4/m;->e(Landroid/content/Context;Ljava/lang/Throwable;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 290
    .line 291
    .line 292
    invoke-virtual {v1, v12}, Ld4/m;->h(I)V

    .line 293
    .line 294
    .line 295
    return-void

    .line 296
    :catchall_3
    move-exception v0

    .line 297
    :goto_6
    move-object v3, v2

    .line 298
    move-object v2, v13

    .line 299
    const/4 v13, 0x1

    .line 300
    goto/16 :goto_1f

    .line 301
    .line 302
    :cond_b
    :try_start_a
    invoke-static {v2}, Ld4/a;->d(Landroid/content/Context;)V

    .line 303
    .line 304
    .line 305
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 306
    .line 307
    .line 308
    move-result-wide v3

    .line 309
    sget-wide v5, Ld4/a;->d:J

    .line 310
    .line 311
    const/16 v11, 0x258

    .line 312
    .line 313
    const/16 v10, 0x1f4

    .line 314
    .line 315
    const/16 v7, 0x1ad

    .line 316
    .line 317
    cmp-long v0, v3, v5

    .line 318
    .line 319
    if-ltz v0, :cond_c

    .line 320
    .line 321
    sget-wide v5, Ld4/a;->e:J
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_c

    .line 322
    .line 323
    cmp-long v0, v3, v5

    .line 324
    .line 325
    if-gez v0, :cond_d

    .line 326
    .line 327
    :cond_c
    const/16 v14, 0x1ad

    .line 328
    .line 329
    const/16 v15, 0x1f4

    .line 330
    .line 331
    goto/16 :goto_10

    .line 332
    .line 333
    :cond_d
    move-object/from16 v7, p2

    .line 334
    .line 335
    move/from16 v8, p8

    .line 336
    .line 337
    move-wide v3, v14

    .line 338
    move-wide/from16 v5, v16

    .line 339
    .line 340
    const/16 v14, 0x1ad

    .line 341
    .line 342
    :try_start_b
    invoke-static/range {v3 .. v8}, Lb4/c;->a(DDLjava/lang/String;Z)Lm3/d;

    .line 343
    .line 344
    .line 345
    move-result-object v4

    .line 346
    invoke-virtual {v1, v12}, Ld4/m;->m(I)Z

    .line 347
    .line 348
    .line 349
    move-result v0
    :try_end_b
    .catch Ld4/b; {:try_start_b .. :try_end_b} :catch_2
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 350
    if-nez v0, :cond_f

    .line 351
    .line 352
    invoke-static {v13}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 353
    .line 354
    .line 355
    move-result v0

    .line 356
    if-nez v0, :cond_e

    .line 357
    .line 358
    invoke-static {v2, v13}, Lcom/anagh/weather/network/n;->d(Landroid/content/Context;Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    :cond_e
    invoke-virtual {v1, v12}, Ld4/m;->h(I)V

    .line 362
    .line 363
    .line 364
    return-void

    .line 365
    :cond_f
    :try_start_c
    invoke-static/range {p2 .. p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 366
    .line 367
    .line 368
    move-result v0

    .line 369
    if-nez v0, :cond_10

    .line 370
    .line 371
    move-object/from16 v3, p2

    .line 372
    .line 373
    :goto_7
    move-wide/from16 v7, p3

    .line 374
    .line 375
    move-wide/from16 v9, p5

    .line 376
    .line 377
    move-object/from16 v5, p9

    .line 378
    .line 379
    move-object/from16 v6, p10

    .line 380
    .line 381
    const/16 v15, 0x1f4

    .line 382
    .line 383
    goto :goto_8

    .line 384
    :cond_10
    iget-object v0, v4, Lm3/d;->l:Ljava/lang/Object;

    .line 385
    .line 386
    check-cast v0, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 387
    .line 388
    invoke-virtual {v0}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getName()Ljava/lang/String;

    .line 389
    .line 390
    .line 391
    move-result-object v0
    :try_end_c
    .catch Ld4/b; {:try_start_c .. :try_end_c} :catch_2
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 392
    move-object v3, v0

    .line 393
    goto :goto_7

    .line 394
    :goto_8
    :try_start_d
    invoke-static/range {v2 .. v10}, Lcom/anagh/weather/network/n;->F(Landroid/content/Context;Ljava/lang/String;Lm3/d;Ljava/lang/String;Ljava/lang/String;DD)V
    :try_end_d
    .catch Ld4/b; {:try_start_d .. :try_end_d} :catch_1
    .catchall {:try_start_d .. :try_end_d} :catchall_5

    .line 395
    .line 396
    .line 397
    move-object v0, v3

    .line 398
    :try_start_e
    invoke-virtual {v1, v13}, Ld4/m;->n(Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    iget-object v3, v4, Lm3/d;->l:Ljava/lang/Object;

    .line 402
    .line 403
    check-cast v3, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 404
    .line 405
    iget-object v5, v4, Lm3/d;->m:Ljava/lang/Object;

    .line 406
    .line 407
    check-cast v5, Lcom/anagh/weather/model/openweathermodel/HourlyResponse;

    .line 408
    .line 409
    iget-object v4, v4, Lm3/d;->n:Ljava/lang/Object;

    .line 410
    .line 411
    check-cast v4, Lcom/anagh/weather/model/openweathermodel/DailyResponse;

    .line 412
    .line 413
    invoke-virtual {v1, v0, v3, v5, v4}, Ld4/m;->a(Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/CurrentResponse;Lcom/anagh/weather/model/openweathermodel/HourlyResponse;Lcom/anagh/weather/model/openweathermodel/DailyResponse;)V
    :try_end_e
    .catch Ld4/b; {:try_start_e .. :try_end_e} :catch_0
    .catchall {:try_start_e .. :try_end_e} :catchall_4

    .line 414
    .line 415
    .line 416
    invoke-virtual {v1, v12}, Ld4/m;->h(I)V

    .line 417
    .line 418
    .line 419
    return-void

    .line 420
    :catchall_4
    move-exception v0

    .line 421
    move-object v9, v0

    .line 422
    const/4 v3, 0x0

    .line 423
    goto :goto_b

    .line 424
    :catch_0
    move-exception v0

    .line 425
    move-object v9, v0

    .line 426
    const/4 v3, 0x0

    .line 427
    goto :goto_d

    .line 428
    :catchall_5
    move-exception v0

    .line 429
    :goto_9
    move-object v9, v0

    .line 430
    const/4 v3, 0x1

    .line 431
    goto :goto_b

    .line 432
    :catch_1
    move-exception v0

    .line 433
    :goto_a
    move-object v9, v0

    .line 434
    const/4 v3, 0x1

    .line 435
    goto :goto_d

    .line 436
    :catchall_6
    move-exception v0

    .line 437
    const/16 v15, 0x1f4

    .line 438
    .line 439
    goto :goto_9

    .line 440
    :catch_2
    move-exception v0

    .line 441
    const/16 v15, 0x1f4

    .line 442
    .line 443
    goto :goto_a

    .line 444
    :goto_b
    :try_start_f
    invoke-virtual {v9}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    :cond_11
    :goto_c
    move/from16 v16, v3

    .line 448
    .line 449
    goto :goto_11

    .line 450
    :catchall_7
    move-exception v0

    .line 451
    move/from16 v19, v3

    .line 452
    .line 453
    move-object v3, v2

    .line 454
    move-object v2, v13

    .line 455
    move/from16 v13, v19

    .line 456
    .line 457
    goto/16 :goto_1f

    .line 458
    .line 459
    :goto_d
    invoke-virtual {v9}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    iget v0, v9, Ld4/b;->k:I

    .line 463
    .line 464
    if-ne v0, v14, :cond_12

    .line 465
    .line 466
    const/4 v4, 0x1

    .line 467
    goto :goto_e

    .line 468
    :cond_12
    const/4 v4, 0x0

    .line 469
    :goto_e
    if-eqz v4, :cond_13

    .line 470
    .line 471
    invoke-static {v2}, Ld4/a;->f(Landroid/content/Context;)V

    .line 472
    .line 473
    .line 474
    invoke-static {v2, v13}, Lcom/anagh/weather/network/n;->d(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 475
    .line 476
    .line 477
    :try_start_10
    invoke-virtual {v1, v2, v9}, Ld4/m;->e(Landroid/content/Context;Ljava/lang/Throwable;)V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_0

    .line 478
    .line 479
    .line 480
    invoke-virtual {v1, v12}, Ld4/m;->h(I)V

    .line 481
    .line 482
    .line 483
    return-void

    .line 484
    :cond_13
    if-lt v0, v15, :cond_14

    .line 485
    .line 486
    if-ge v0, v11, :cond_14

    .line 487
    .line 488
    const/4 v0, 0x1

    .line 489
    goto :goto_f

    .line 490
    :cond_14
    const/4 v0, 0x0

    .line 491
    :goto_f
    if-eqz v0, :cond_11

    .line 492
    .line 493
    :try_start_11
    invoke-static {v2}, Ld4/a;->h(Landroid/content/Context;)V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_7

    .line 494
    .line 495
    .line 496
    goto :goto_c

    .line 497
    :goto_10
    const/16 v16, 0x1

    .line 498
    .line 499
    :goto_11
    :try_start_12
    invoke-virtual {v1, v12}, Ld4/m;->m(I)Z

    .line 500
    .line 501
    .line 502
    move-result v0

    .line 503
    if-eqz v0, :cond_16

    .line 504
    .line 505
    invoke-static {v2}, Ld4/a;->d(Landroid/content/Context;)V

    .line 506
    .line 507
    .line 508
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 509
    .line 510
    .line 511
    move-result-wide v3

    .line 512
    sget-wide v5, Ld4/a;->d:J

    .line 513
    .line 514
    cmp-long v0, v3, v5

    .line 515
    .line 516
    if-gez v0, :cond_15

    .line 517
    .line 518
    goto :goto_12

    .line 519
    :cond_15
    invoke-static {v2}, Ld4/a;->d(Landroid/content/Context;)V

    .line 520
    .line 521
    .line 522
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 523
    .line 524
    .line 525
    move-result-wide v3

    .line 526
    sget-wide v5, Ld4/a;->d:J

    .line 527
    .line 528
    cmp-long v0, v3, v5

    .line 529
    .line 530
    if-ltz v0, :cond_16

    .line 531
    .line 532
    sget-wide v5, Ld4/a;->f:J
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_b

    .line 533
    .line 534
    cmp-long v0, v3, v5

    .line 535
    .line 536
    if-gez v0, :cond_17

    .line 537
    .line 538
    :cond_16
    :goto_12
    move-object v3, v2

    .line 539
    goto/16 :goto_1c

    .line 540
    .line 541
    :cond_17
    move-wide/from16 v3, p3

    .line 542
    .line 543
    move-wide/from16 v5, p5

    .line 544
    .line 545
    move/from16 v7, p8

    .line 546
    .line 547
    move-object/from16 v8, p10

    .line 548
    .line 549
    :try_start_13
    invoke-static/range {v2 .. v8}, Lb4/b;->a(Landroid/content/Context;DDZLjava/lang/String;)Lm3/d;

    .line 550
    .line 551
    .line 552
    move-result-object v0

    .line 553
    invoke-virtual {v1, v12}, Ld4/m;->m(I)Z

    .line 554
    .line 555
    .line 556
    move-result v3
    :try_end_13
    .catch Ld4/b; {:try_start_13 .. :try_end_13} :catch_4
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 557
    if-nez v3, :cond_19

    .line 558
    .line 559
    if-eqz v16, :cond_18

    .line 560
    .line 561
    invoke-static {v13}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 562
    .line 563
    .line 564
    move-result v0

    .line 565
    if-nez v0, :cond_18

    .line 566
    .line 567
    invoke-static {v2, v13}, Lcom/anagh/weather/network/n;->d(Landroid/content/Context;Ljava/lang/String;)V

    .line 568
    .line 569
    .line 570
    :cond_18
    invoke-virtual {v1, v12}, Ld4/m;->h(I)V

    .line 571
    .line 572
    .line 573
    return-void

    .line 574
    :cond_19
    :try_start_14
    invoke-static/range {p2 .. p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 575
    .line 576
    .line 577
    move-result v3

    .line 578
    if-nez v3, :cond_1a

    .line 579
    .line 580
    move-object/from16 v3, p2

    .line 581
    .line 582
    :goto_13
    move-wide/from16 v7, p3

    .line 583
    .line 584
    move-wide/from16 v9, p5

    .line 585
    .line 586
    move-object/from16 v5, p9

    .line 587
    .line 588
    move-object/from16 v6, p10

    .line 589
    .line 590
    move-object v4, v0

    .line 591
    goto :goto_14

    .line 592
    :cond_1a
    iget-object v3, v0, Lm3/d;->l:Ljava/lang/Object;

    .line 593
    .line 594
    check-cast v3, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 595
    .line 596
    invoke-virtual {v3}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getName()Ljava/lang/String;

    .line 597
    .line 598
    .line 599
    move-result-object v3

    .line 600
    goto :goto_13

    .line 601
    :goto_14
    invoke-static/range {v2 .. v10}, Lcom/anagh/weather/network/n;->F(Landroid/content/Context;Ljava/lang/String;Lm3/d;Ljava/lang/String;Ljava/lang/String;DD)V
    :try_end_14
    .catch Ld4/b; {:try_start_14 .. :try_end_14} :catch_4
    .catchall {:try_start_14 .. :try_end_14} :catchall_9

    .line 602
    .line 603
    .line 604
    move-object v0, v3

    .line 605
    move-object v3, v2

    .line 606
    move-object v2, v0

    .line 607
    move-object v0, v4

    .line 608
    move-object v4, v5

    .line 609
    move-object v5, v6

    .line 610
    :try_start_15
    invoke-virtual {v1, v13}, Ld4/m;->n(Ljava/lang/String;)V

    .line 611
    .line 612
    .line 613
    iget-object v6, v0, Lm3/d;->m:Ljava/lang/Object;

    .line 614
    .line 615
    check-cast v6, Lcom/anagh/weather/model/openweathermodel/HourlyResponse;

    .line 616
    .line 617
    if-eqz v6, :cond_1b

    .line 618
    .line 619
    goto :goto_15

    .line 620
    :cond_1b
    invoke-static {v3, v4, v5}, Lcom/anagh/weather/network/n;->j(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/anagh/weather/model/openweathermodel/HourlyResponse;

    .line 621
    .line 622
    .line 623
    move-result-object v6

    .line 624
    :goto_15
    iget-object v7, v0, Lm3/d;->n:Ljava/lang/Object;

    .line 625
    .line 626
    check-cast v7, Lcom/anagh/weather/model/openweathermodel/DailyResponse;

    .line 627
    .line 628
    if-eqz v7, :cond_1c

    .line 629
    .line 630
    goto :goto_16

    .line 631
    :cond_1c
    invoke-static {v3, v4, v5}, Lcom/anagh/weather/network/n;->i(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/anagh/weather/model/openweathermodel/DailyResponse;

    .line 632
    .line 633
    .line 634
    move-result-object v7

    .line 635
    :goto_16
    iget-object v0, v0, Lm3/d;->l:Ljava/lang/Object;

    .line 636
    .line 637
    check-cast v0, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 638
    .line 639
    invoke-virtual {v1, v2, v0, v6, v7}, Ld4/m;->a(Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/CurrentResponse;Lcom/anagh/weather/model/openweathermodel/HourlyResponse;Lcom/anagh/weather/model/openweathermodel/DailyResponse;)V
    :try_end_15
    .catch Ld4/b; {:try_start_15 .. :try_end_15} :catch_3
    .catchall {:try_start_15 .. :try_end_15} :catchall_8

    .line 640
    .line 641
    .line 642
    invoke-virtual {v1, v12}, Ld4/m;->h(I)V

    .line 643
    .line 644
    .line 645
    return-void

    .line 646
    :catchall_8
    move-exception v0

    .line 647
    move-object v9, v0

    .line 648
    const/16 v16, 0x0

    .line 649
    .line 650
    goto :goto_17

    .line 651
    :catch_3
    move-exception v0

    .line 652
    move-object v9, v0

    .line 653
    const/16 v16, 0x0

    .line 654
    .line 655
    goto :goto_19

    .line 656
    :catchall_9
    move-exception v0

    .line 657
    move-object v3, v2

    .line 658
    move-object v9, v0

    .line 659
    goto :goto_17

    .line 660
    :catch_4
    move-exception v0

    .line 661
    move-object v3, v2

    .line 662
    move-object v9, v0

    .line 663
    goto :goto_19

    .line 664
    :goto_17
    :try_start_16
    invoke-virtual {v9}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 665
    .line 666
    .line 667
    goto :goto_1c

    .line 668
    :catchall_a
    move-exception v0

    .line 669
    :goto_18
    move-object v2, v13

    .line 670
    move/from16 v13, v16

    .line 671
    .line 672
    goto :goto_1f

    .line 673
    :goto_19
    invoke-virtual {v9}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 674
    .line 675
    .line 676
    iget v0, v9, Ld4/b;->k:I

    .line 677
    .line 678
    if-ne v0, v14, :cond_1d

    .line 679
    .line 680
    const/4 v2, 0x1

    .line 681
    goto :goto_1a

    .line 682
    :cond_1d
    const/4 v2, 0x0

    .line 683
    :goto_1a
    if-eqz v2, :cond_1e

    .line 684
    .line 685
    invoke-static {v3}, Ld4/a;->f(Landroid/content/Context;)V

    .line 686
    .line 687
    .line 688
    goto :goto_1c

    .line 689
    :cond_1e
    if-lt v0, v15, :cond_1f

    .line 690
    .line 691
    if-ge v0, v11, :cond_1f

    .line 692
    .line 693
    goto :goto_1b

    .line 694
    :cond_1f
    const/16 v18, 0x0

    .line 695
    .line 696
    :goto_1b
    if-nez v18, :cond_20

    .line 697
    .line 698
    const/16 v2, 0x191

    .line 699
    .line 700
    if-ne v0, v2, :cond_21

    .line 701
    .line 702
    :cond_20
    invoke-static {v3}, Ld4/a;->g(Landroid/content/Context;)V

    .line 703
    .line 704
    .line 705
    :cond_21
    :goto_1c
    if-eqz v16, :cond_22

    .line 706
    .line 707
    invoke-static {v3, v13}, Lcom/anagh/weather/network/n;->d(Landroid/content/Context;Ljava/lang/String;)V

    .line 708
    .line 709
    .line 710
    const/16 v16, 0x0

    .line 711
    .line 712
    :cond_22
    invoke-virtual {v1, v12}, Ld4/m;->m(I)Z

    .line 713
    .line 714
    .line 715
    move-result v0

    .line 716
    if-eqz v0, :cond_23

    .line 717
    .line 718
    invoke-virtual {v1, v3, v9}, Ld4/m;->e(Landroid/content/Context;Ljava/lang/Throwable;)V
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_a

    .line 719
    .line 720
    .line 721
    :cond_23
    if-eqz v16, :cond_24

    .line 722
    .line 723
    invoke-static {v13}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 724
    .line 725
    .line 726
    move-result v0

    .line 727
    if-nez v0, :cond_24

    .line 728
    .line 729
    invoke-static {v3, v13}, Lcom/anagh/weather/network/n;->d(Landroid/content/Context;Ljava/lang/String;)V

    .line 730
    .line 731
    .line 732
    :cond_24
    :goto_1d
    invoke-virtual {v1, v12}, Ld4/m;->h(I)V

    .line 733
    .line 734
    .line 735
    goto :goto_21

    .line 736
    :catchall_b
    move-exception v0

    .line 737
    move-object v3, v2

    .line 738
    goto :goto_18

    .line 739
    :catchall_c
    move-exception v0

    .line 740
    goto/16 :goto_6

    .line 741
    .line 742
    :goto_1e
    :try_start_17
    monitor-exit v5
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_e

    .line 743
    :try_start_18
    throw v0
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_d

    .line 744
    :catchall_d
    move-exception v0

    .line 745
    goto/16 :goto_3

    .line 746
    .line 747
    :catchall_e
    move-exception v0

    .line 748
    goto :goto_1e

    .line 749
    :catchall_f
    move-exception v0

    .line 750
    move-object/from16 v3, p1

    .line 751
    .line 752
    goto/16 :goto_4

    .line 753
    .line 754
    :goto_1f
    :try_start_19
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 755
    .line 756
    .line 757
    invoke-virtual {v1, v12}, Ld4/m;->m(I)Z

    .line 758
    .line 759
    .line 760
    move-result v4

    .line 761
    if-eqz v4, :cond_25

    .line 762
    .line 763
    invoke-virtual {v1, v3, v0}, Ld4/m;->e(Landroid/content/Context;Ljava/lang/Throwable;)V
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_10

    .line 764
    .line 765
    .line 766
    goto :goto_20

    .line 767
    :catchall_10
    move-exception v0

    .line 768
    goto :goto_22

    .line 769
    :cond_25
    :goto_20
    if-eqz v13, :cond_24

    .line 770
    .line 771
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 772
    .line 773
    .line 774
    move-result v0

    .line 775
    if-nez v0, :cond_24

    .line 776
    .line 777
    invoke-static {v3, v2}, Lcom/anagh/weather/network/n;->d(Landroid/content/Context;Ljava/lang/String;)V

    .line 778
    .line 779
    .line 780
    goto :goto_1d

    .line 781
    :goto_21
    return-void

    .line 782
    :goto_22
    if-eqz v13, :cond_26

    .line 783
    .line 784
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 785
    .line 786
    .line 787
    move-result v4

    .line 788
    if-nez v4, :cond_26

    .line 789
    .line 790
    invoke-static {v3, v2}, Lcom/anagh/weather/network/n;->d(Landroid/content/Context;Ljava/lang/String;)V

    .line 791
    .line 792
    .line 793
    :cond_26
    invoke-virtual {v1, v12}, Ld4/m;->h(I)V

    .line 794
    .line 795
    .line 796
    throw v0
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
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
    .line 1146
    .line 1147
    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
.end method

.method public final h(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Ld4/m;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Ld4/m;->k:I

    .line 5
    .line 6
    if-ne p1, v1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-boolean p1, p0, Ld4/m;->e:Z

    .line 10
    .line 11
    iput-boolean p1, p0, Ld4/m;->f:Z

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    :goto_0
    monitor-exit v0

    .line 17
    return-void

    .line 18
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw p1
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

.method public final i(Landroid/content/Context;ZLjava/lang/String;Ljava/lang/String;ILcom/anagh/weather/network/i;ZZLcom/anagh/weather/network/o;)V
    .locals 12

    .line 1
    move/from16 v9, p5

    .line 2
    .line 3
    move-object/from16 v0, p6

    .line 4
    .line 5
    invoke-virtual {p0, v9}, Ld4/m;->m(I)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v9}, Ld4/m;->h(I)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-static {p1}, Lcom/anagh/weather/network/n;->n(Landroid/content/Context;)[D

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const/4 v2, 0x2

    .line 20
    const/4 v3, 0x1

    .line 21
    const/4 v4, 0x0

    .line 22
    if-nez v1, :cond_2

    .line 23
    .line 24
    invoke-static {p1}, Lcom/anagh/weather/network/j;->d(Landroid/content/Context;)Landroid/location/Location;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    if-eqz v5, :cond_2

    .line 29
    .line 30
    invoke-virtual {v5}, Landroid/location/Location;->getLatitude()D

    .line 31
    .line 32
    .line 33
    move-result-wide v6

    .line 34
    const-wide/16 v10, 0x0

    .line 35
    .line 36
    cmpl-double v8, v6, v10

    .line 37
    .line 38
    if-nez v8, :cond_1

    .line 39
    .line 40
    invoke-virtual {v5}, Landroid/location/Location;->getLongitude()D

    .line 41
    .line 42
    .line 43
    move-result-wide v6

    .line 44
    cmpl-double v8, v6, v10

    .line 45
    .line 46
    if-eqz v8, :cond_2

    .line 47
    .line 48
    :cond_1
    new-array v1, v2, [D

    .line 49
    .line 50
    invoke-virtual {v5}, Landroid/location/Location;->getLatitude()D

    .line 51
    .line 52
    .line 53
    move-result-wide v6

    .line 54
    aput-wide v6, v1, v4

    .line 55
    .line 56
    invoke-virtual {v5}, Landroid/location/Location;->getLongitude()D

    .line 57
    .line 58
    .line 59
    move-result-wide v5

    .line 60
    aput-wide v5, v1, v3

    .line 61
    .line 62
    :cond_2
    if-eqz v1, :cond_4

    .line 63
    .line 64
    if-eqz p7, :cond_3

    .line 65
    .line 66
    aget-wide v4, v1, v4

    .line 67
    .line 68
    aget-wide v0, v1, v3

    .line 69
    .line 70
    move v6, p2

    .line 71
    move-object v7, p3

    .line 72
    move-object/from16 v8, p4

    .line 73
    .line 74
    move-object/from16 v10, p9

    .line 75
    .line 76
    move-wide v2, v4

    .line 77
    move-wide v4, v0

    .line 78
    move-object v0, p0

    .line 79
    move-object v1, p1

    .line 80
    invoke-virtual/range {v0 .. v10}, Ld4/m;->j(Landroid/content/Context;DDZLjava/lang/String;Ljava/lang/String;ILcom/anagh/weather/network/o;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_3
    aget-wide v4, v1, v4

    .line 85
    .line 86
    aget-wide v0, v1, v3

    .line 87
    .line 88
    move v7, p2

    .line 89
    move-object v8, p3

    .line 90
    move-object/from16 v9, p4

    .line 91
    .line 92
    move/from16 v10, p5

    .line 93
    .line 94
    move/from16 v6, p8

    .line 95
    .line 96
    move-wide v2, v4

    .line 97
    move-wide v4, v0

    .line 98
    move-object v0, p0

    .line 99
    move-object v1, p1

    .line 100
    invoke-virtual/range {v0 .. v10}, Ld4/m;->p(Landroid/content/Context;DDZZLjava/lang/String;Ljava/lang/String;I)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_4
    move-object/from16 v10, p9

    .line 105
    .line 106
    invoke-static {p1}, Lcom/anagh/weather/network/n;->x(Landroid/content/Context;)Lcom/anagh/weather/network/m;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    iget-object v1, p1, Lcom/anagh/weather/network/m;->d:Lcom/anagh/weather/model/openweathermodel/DailyResponse;

    .line 111
    .line 112
    iget-object v3, p1, Lcom/anagh/weather/network/m;->c:Lcom/anagh/weather/model/openweathermodel/HourlyResponse;

    .line 113
    .line 114
    iget-object v4, p1, Lcom/anagh/weather/network/m;->b:Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 115
    .line 116
    if-nez v4, :cond_d

    .line 117
    .line 118
    if-nez v3, :cond_d

    .line 119
    .line 120
    if-eqz v1, :cond_5

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_5
    invoke-virtual {p0, v9}, Ld4/m;->h(I)V

    .line 124
    .line 125
    .line 126
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 127
    .line 128
    sget-object v1, Lcom/anagh/weather/network/i;->k:Lcom/anagh/weather/network/i;

    .line 129
    .line 130
    if-eq v0, v1, :cond_6

    .line 131
    .line 132
    sget-object v1, Lcom/anagh/weather/network/i;->l:Lcom/anagh/weather/network/i;

    .line 133
    .line 134
    if-ne v0, v1, :cond_7

    .line 135
    .line 136
    :cond_6
    const/4 v2, 0x4

    .line 137
    :cond_7
    const/4 v0, 0x1

    .line 138
    if-eq v2, v0, :cond_c

    .line 139
    .line 140
    const/4 v0, 0x2

    .line 141
    if-eq v2, v0, :cond_b

    .line 142
    .line 143
    const/4 v0, 0x3

    .line 144
    if-eq v2, v0, :cond_a

    .line 145
    .line 146
    const/4 v0, 0x4

    .line 147
    if-eq v2, v0, :cond_9

    .line 148
    .line 149
    const/4 v0, 0x5

    .line 150
    if-ne v2, v0, :cond_8

    .line 151
    .line 152
    const-string v0, "Unknown"

    .line 153
    .line 154
    goto :goto_0

    .line 155
    :cond_8
    const/4 p1, 0x0

    .line 156
    throw p1

    .line 157
    :cond_9
    const-string v0, "NoLocationPermissionOrFunction"

    .line 158
    .line 159
    goto :goto_0

    .line 160
    :cond_a
    const-string v0, "ParsingFailed"

    .line 161
    .line 162
    goto :goto_0

    .line 163
    :cond_b
    const-string v0, "NoLocationFound"

    .line 164
    .line 165
    goto :goto_0

    .line 166
    :cond_c
    const-string v0, "ConnectionFailed"

    .line 167
    .line 168
    :goto_0
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    const/4 v0, 0x0

    .line 172
    invoke-virtual {p0, v0, v0, p1}, Ld4/m;->b(Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/CurrentResponse;Ljava/lang/Throwable;)V

    .line 173
    .line 174
    .line 175
    return-void

    .line 176
    :cond_d
    :goto_1
    if-eqz v10, :cond_e

    .line 177
    .line 178
    invoke-virtual {p0, v10, p1}, Ld4/m;->c(Lcom/anagh/weather/network/o;Lcom/anagh/weather/network/m;)V

    .line 179
    .line 180
    .line 181
    goto :goto_2

    .line 182
    :cond_e
    iget-object p1, p1, Lcom/anagh/weather/network/m;->a:Ljava/lang/String;

    .line 183
    .line 184
    invoke-virtual {p0, p1, v4, v3, v1}, Ld4/m;->a(Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/CurrentResponse;Lcom/anagh/weather/model/openweathermodel/HourlyResponse;Lcom/anagh/weather/model/openweathermodel/DailyResponse;)V

    .line 185
    .line 186
    .line 187
    :goto_2
    invoke-virtual {p0, v9}, Ld4/m;->h(I)V

    .line 188
    .line 189
    .line 190
    return-void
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
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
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
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
    .line 1146
    .line 1147
    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
.end method

.method public final j(Landroid/content/Context;DDZLjava/lang/String;Ljava/lang/String;ILcom/anagh/weather/network/o;)V
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v11, p9

    .line 4
    .line 5
    move-object/from16 v0, p10

    .line 6
    .line 7
    invoke-virtual {v1, v11}, Ld4/m;->m(I)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1, v11}, Ld4/m;->h(I)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-static/range {p1 .. p5}, Lcom/anagh/weather/network/n;->w(Landroid/content/Context;DD)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-static/range {p1 .. p5}, Lcom/anagh/weather/network/n;->u(Landroid/content/Context;DD)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-nez v2, :cond_4

    .line 26
    .line 27
    if-eqz v3, :cond_4

    .line 28
    .line 29
    const/4 v13, 0x1

    .line 30
    const-wide/32 v18, 0xdbba0

    .line 31
    .line 32
    .line 33
    move-object/from16 v12, p1

    .line 34
    .line 35
    move-wide/from16 v20, p4

    .line 36
    .line 37
    move-object/from16 v14, p7

    .line 38
    .line 39
    move-object/from16 v15, p8

    .line 40
    .line 41
    move-wide/from16 v16, v18

    .line 42
    .line 43
    move-wide/from16 v18, p2

    .line 44
    .line 45
    invoke-static/range {v12 .. v21}, Lcom/anagh/weather/network/n;->t(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;JDD)Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    move-wide/from16 v18, v16

    .line 50
    .line 51
    if-eqz v2, :cond_4

    .line 52
    .line 53
    const/4 v15, 0x2

    .line 54
    move-object/from16 v14, p1

    .line 55
    .line 56
    move-wide/from16 v20, p2

    .line 57
    .line 58
    move-wide/from16 v22, p4

    .line 59
    .line 60
    move-object/from16 v16, p7

    .line 61
    .line 62
    move-object/from16 v17, p8

    .line 63
    .line 64
    invoke-static/range {v14 .. v23}, Lcom/anagh/weather/network/n;->t(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;JDD)Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-eqz v2, :cond_4

    .line 69
    .line 70
    const/4 v15, 0x3

    .line 71
    move-object/from16 v14, p1

    .line 72
    .line 73
    move-wide/from16 v20, p2

    .line 74
    .line 75
    move-wide/from16 v22, p4

    .line 76
    .line 77
    move-object/from16 v16, p7

    .line 78
    .line 79
    move-object/from16 v17, p8

    .line 80
    .line 81
    invoke-static/range {v14 .. v23}, Lcom/anagh/weather/network/n;->t(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;JDD)Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    if-eqz v2, :cond_4

    .line 86
    .line 87
    invoke-static/range {p1 .. p1}, Lcom/anagh/weather/network/n;->m(Landroid/content/Context;)Lcom/anagh/weather/network/m;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    if-nez v2, :cond_1

    .line 92
    .line 93
    invoke-static/range {p1 .. p1}, Lcom/anagh/weather/network/n;->x(Landroid/content/Context;)Lcom/anagh/weather/network/m;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    :cond_1
    iget-object v3, v2, Lcom/anagh/weather/network/m;->b:Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 98
    .line 99
    if-eqz v3, :cond_4

    .line 100
    .line 101
    iget-object v3, v2, Lcom/anagh/weather/network/m;->c:Lcom/anagh/weather/model/openweathermodel/HourlyResponse;

    .line 102
    .line 103
    if-eqz v3, :cond_4

    .line 104
    .line 105
    iget-object v3, v2, Lcom/anagh/weather/network/m;->d:Lcom/anagh/weather/model/openweathermodel/DailyResponse;

    .line 106
    .line 107
    if-eqz v3, :cond_4

    .line 108
    .line 109
    iget-object v3, v1, Ld4/m;->d:Ljava/lang/Object;

    .line 110
    .line 111
    monitor-enter v3

    .line 112
    :try_start_0
    iget-boolean v4, v1, Ld4/m;->f:Z

    .line 113
    .line 114
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 115
    if-eqz v4, :cond_2

    .line 116
    .line 117
    iget-object v0, v2, Lcom/anagh/weather/network/m;->a:Ljava/lang/String;

    .line 118
    .line 119
    iget-object v3, v2, Lcom/anagh/weather/network/m;->b:Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 120
    .line 121
    iget-object v4, v2, Lcom/anagh/weather/network/m;->c:Lcom/anagh/weather/model/openweathermodel/HourlyResponse;

    .line 122
    .line 123
    iget-object v2, v2, Lcom/anagh/weather/network/m;->d:Lcom/anagh/weather/model/openweathermodel/DailyResponse;

    .line 124
    .line 125
    invoke-virtual {v1, v0, v3, v4, v2}, Ld4/m;->a(Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/CurrentResponse;Lcom/anagh/weather/model/openweathermodel/HourlyResponse;Lcom/anagh/weather/model/openweathermodel/DailyResponse;)V

    .line 126
    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_2
    if-eqz v0, :cond_3

    .line 130
    .line 131
    invoke-virtual {v1, v0, v2}, Ld4/m;->c(Lcom/anagh/weather/network/o;Lcom/anagh/weather/network/m;)V

    .line 132
    .line 133
    .line 134
    :cond_3
    :goto_0
    invoke-virtual {v1, v11}, Ld4/m;->h(I)V

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    :catchall_0
    move-exception v0

    .line 139
    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 140
    throw v0

    .line 141
    :cond_4
    const/4 v7, 0x1

    .line 142
    move-object/from16 v2, p1

    .line 143
    .line 144
    move-wide/from16 v3, p2

    .line 145
    .line 146
    move-wide/from16 v5, p4

    .line 147
    .line 148
    move/from16 v8, p6

    .line 149
    .line 150
    move-object/from16 v9, p7

    .line 151
    .line 152
    move-object/from16 v10, p8

    .line 153
    .line 154
    invoke-virtual/range {v1 .. v11}, Ld4/m;->p(Landroid/content/Context;DDZZLjava/lang/String;Ljava/lang/String;I)V

    .line 155
    .line 156
    .line 157
    return-void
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
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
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
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
    .line 1146
    .line 1147
    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    .line 1170
    .line 1171
    .line 1172
    .line 1173
    .line 1174
    .line 1175
    .line 1176
    .line 1177
    .line 1178
    .line 1179
    .line 1180
    .line 1181
    .line 1182
    .line 1183
    .line 1184
    .line 1185
    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    .line 1280
    .line 1281
    .line 1282
    .line 1283
    .line 1284
    .line 1285
    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    .line 1326
    .line 1327
    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    .line 1334
    .line 1335
    .line 1336
    .line 1337
    .line 1338
    .line 1339
    .line 1340
    .line 1341
    .line 1342
    .line 1343
    .line 1344
    .line 1345
    .line 1346
    .line 1347
    .line 1348
    .line 1349
    .line 1350
    .line 1351
    .line 1352
    .line 1353
    .line 1354
    .line 1355
    .line 1356
    .line 1357
    .line 1358
    .line 1359
    .line 1360
    .line 1361
    .line 1362
    .line 1363
    .line 1364
    .line 1365
    .line 1366
    .line 1367
    .line 1368
    .line 1369
    .line 1370
    .line 1371
    .line 1372
    .line 1373
    .line 1374
    .line 1375
    .line 1376
    .line 1377
    .line 1378
    .line 1379
    .line 1380
    .line 1381
    .line 1382
    .line 1383
    .line 1384
    .line 1385
    .line 1386
    .line 1387
    .line 1388
    .line 1389
    .line 1390
    .line 1391
    .line 1392
    .line 1393
    .line 1394
    .line 1395
    .line 1396
    .line 1397
    .line 1398
    .line 1399
    .line 1400
    .line 1401
    .line 1402
    .line 1403
    .line 1404
    .line 1405
    .line 1406
    .line 1407
    .line 1408
    .line 1409
    .line 1410
    .line 1411
    .line 1412
    .line 1413
    .line 1414
    .line 1415
    .line 1416
    .line 1417
    .line 1418
    .line 1419
    .line 1420
    .line 1421
    .line 1422
    .line 1423
    .line 1424
    .line 1425
    .line 1426
    .line 1427
    .line 1428
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    .line 1443
    .line 1444
    .line 1445
    .line 1446
    .line 1447
    .line 1448
    .line 1449
    .line 1450
    .line 1451
    .line 1452
    .line 1453
    .line 1454
    .line 1455
    .line 1456
    .line 1457
    .line 1458
    .line 1459
    .line 1460
    .line 1461
    .line 1462
    .line 1463
    .line 1464
    .line 1465
    .line 1466
    .line 1467
    .line 1468
    .line 1469
    .line 1470
    .line 1471
    .line 1472
    .line 1473
    .line 1474
    .line 1475
    .line 1476
    .line 1477
    .line 1478
    .line 1479
    .line 1480
    .line 1481
    .line 1482
    .line 1483
    .line 1484
    .line 1485
    .line 1486
    .line 1487
.end method

.method public final k()Z
    .locals 5

    .line 1
    iget-object v0, p0, Ld4/m;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    if-eqz v3, :cond_1

    .line 13
    .line 14
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Ljava/lang/ref/WeakReference;

    .line 19
    .line 20
    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    if-nez v4, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0, v3}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v2, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return v2
    .line 33
.end method

.method public final l(Ljava/lang/String;)Z
    .locals 6

    .line 1
    iget-boolean v0, p0, Ld4/m;->e:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    iget-wide v4, p0, Ld4/m;->g:J

    .line 12
    .line 13
    sub-long/2addr v2, v4

    .line 14
    const-wide/16 v4, 0x61a8

    .line 15
    .line 16
    cmp-long v0, v2, v4

    .line 17
    .line 18
    if-ltz v0, :cond_1

    .line 19
    .line 20
    iput-boolean v1, p0, Ld4/m;->e:Z

    .line 21
    .line 22
    return v1

    .line 23
    :cond_1
    iget-object v0, p0, Ld4/m;->h:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1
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

.method public final m(I)Z
    .locals 2

    .line 1
    iget-object v0, p0, Ld4/m;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Ld4/m;->k:I

    .line 5
    .line 6
    if-ne p1, v1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    monitor-exit v0

    .line 12
    return p1

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    throw p1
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

.method public final n(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Ld4/m;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iput-object p1, p0, Ld4/m;->i:Ljava/lang/String;

    .line 5
    .line 6
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 7
    .line 8
    .line 9
    move-result-wide v1

    .line 10
    iput-wide v1, p0, Ld4/m;->j:J

    .line 11
    .line 12
    monitor-exit v0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    throw p1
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

.method public final o(Lcom/anagh/weather/network/o;)V
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    iget-object v0, p0, Ld4/m;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_3

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Ljava/lang/ref/WeakReference;

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Lcom/anagh/weather/network/o;

    .line 27
    .line 28
    if-nez v3, :cond_2

    .line 29
    .line 30
    invoke-virtual {v0, v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    if-ne v3, p1, :cond_1

    .line 35
    .line 36
    :goto_1
    return-void

    .line 37
    :cond_3
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 38
    .line 39
    invoke-direct {v1, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    return-void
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
    .line 108
.end method

.method public final p(Landroid/content/Context;DDZZLjava/lang/String;Ljava/lang/String;I)V
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v12, p10

    .line 4
    .line 5
    invoke-virtual {v1, v12}, Ld4/m;->m(I)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1, v12}, Ld4/m;->h(I)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    sget-object v0, Lcom/anagh/weather/network/n;->a:Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v13, 0x1

    .line 18
    const/4 v14, 0x0

    .line 19
    const-wide/16 v2, 0x0

    .line 20
    .line 21
    cmpl-double v0, p2, v2

    .line 22
    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    cmpl-double v0, p4, v2

    .line 26
    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    :goto_0
    move-object/from16 v11, p9

    .line 30
    .line 31
    :cond_1
    :goto_1
    const/4 v3, 0x0

    .line 32
    goto/16 :goto_3

    .line 33
    .line 34
    :cond_2
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {v0}, Lcom/anagh/weather/network/n;->o(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const-string v4, "cached_city_schema"

    .line 43
    .line 44
    invoke-interface {v0, v4, v14}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    const/4 v5, 0x2

    .line 49
    if-ge v4, v5, :cond_3

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_3
    const-string v4, "cached_city"

    .line 53
    .line 54
    const-string v5, ""

    .line 55
    .line 56
    invoke-interface {v0, v4, v5}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    const-string v6, "cached_city_lang"

    .line 61
    .line 62
    invoke-interface {v0, v6, v5}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    move-object/from16 v11, p9

    .line 71
    .line 72
    if-nez v6, :cond_1

    .line 73
    .line 74
    invoke-virtual {v11, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-nez v5, :cond_4

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_4
    const-string v5, "cached_city_lat"

    .line 82
    .line 83
    invoke-interface {v0, v5}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 84
    .line 85
    .line 86
    move-result v6

    .line 87
    if-eqz v6, :cond_1

    .line 88
    .line 89
    const-string v6, "cached_city_lon"

    .line 90
    .line 91
    invoke-interface {v0, v6}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    if-nez v7, :cond_5

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_5
    const-wide/16 v7, 0x0

    .line 99
    .line 100
    invoke-interface {v0, v5, v7, v8}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 101
    .line 102
    .line 103
    move-result-wide v9

    .line 104
    invoke-interface {v0, v6, v7, v8}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 105
    .line 106
    .line 107
    move-result-wide v5

    .line 108
    cmp-long v0, v9, v7

    .line 109
    .line 110
    if-nez v0, :cond_6

    .line 111
    .line 112
    cmp-long v0, v5, v7

    .line 113
    .line 114
    if-nez v0, :cond_6

    .line 115
    .line 116
    :goto_2
    goto :goto_1

    .line 117
    :cond_6
    invoke-static {v9, v10}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 118
    .line 119
    .line 120
    move-result-wide v20

    .line 121
    invoke-static {v5, v6}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 122
    .line 123
    .line 124
    move-result-wide v22

    .line 125
    cmpl-double v0, v20, v2

    .line 126
    .line 127
    if-nez v0, :cond_7

    .line 128
    .line 129
    cmpl-double v0, v22, v2

    .line 130
    .line 131
    if-nez v0, :cond_7

    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_7
    new-array v0, v13, [F

    .line 135
    .line 136
    move-wide/from16 v16, p2

    .line 137
    .line 138
    move-wide/from16 v18, p4

    .line 139
    .line 140
    move-object/from16 v24, v0

    .line 141
    .line 142
    invoke-static/range {v16 .. v24}, Landroid/location/Location;->distanceBetween(DDDD[F)V

    .line 143
    .line 144
    .line 145
    aget v0, v24, v14

    .line 146
    .line 147
    const/high16 v2, 0x44fa0000    # 2000.0f

    .line 148
    .line 149
    cmpg-float v0, v0, v2

    .line 150
    .line 151
    if-gez v0, :cond_1

    .line 152
    .line 153
    move-object v3, v4

    .line 154
    :goto_3
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    if-nez v0, :cond_8

    .line 159
    .line 160
    move-object/from16 v2, p1

    .line 161
    .line 162
    move-wide/from16 v4, p2

    .line 163
    .line 164
    move-wide/from16 v6, p4

    .line 165
    .line 166
    move/from16 v8, p6

    .line 167
    .line 168
    move/from16 v9, p7

    .line 169
    .line 170
    move-object/from16 v10, p8

    .line 171
    .line 172
    invoke-virtual/range {v1 .. v12}, Ld4/m;->g(Landroid/content/Context;Ljava/lang/String;DDZZLjava/lang/String;Ljava/lang/String;I)V

    .line 173
    .line 174
    .line 175
    return-void

    .line 176
    :cond_8
    :try_start_0
    invoke-static {}, Landroid/location/Geocoder;->isPresent()Z

    .line 177
    .line 178
    .line 179
    move-result v0

    .line 180
    if-nez v0, :cond_9

    .line 181
    .line 182
    const/4 v3, 0x0

    .line 183
    move-object/from16 v1, p0

    .line 184
    .line 185
    move-object/from16 v2, p1

    .line 186
    .line 187
    move-wide/from16 v4, p2

    .line 188
    .line 189
    move-wide/from16 v6, p4

    .line 190
    .line 191
    move/from16 v8, p6

    .line 192
    .line 193
    move/from16 v9, p7

    .line 194
    .line 195
    move-object/from16 v10, p8

    .line 196
    .line 197
    move-object/from16 v11, p9

    .line 198
    .line 199
    move/from16 v12, p10

    .line 200
    .line 201
    invoke-virtual/range {v1 .. v12}, Ld4/m;->g(Landroid/content/Context;Ljava/lang/String;DDZZLjava/lang/String;Ljava/lang/String;I)V

    .line 202
    .line 203
    .line 204
    return-void

    .line 205
    :catchall_0
    move-exception v0

    .line 206
    goto/16 :goto_4

    .line 207
    .line 208
    :cond_9
    move-object/from16 v1, p0

    .line 209
    .line 210
    new-instance v0, Landroid/location/Geocoder;

    .line 211
    .line 212
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    move-object/from16 v3, p1

    .line 217
    .line 218
    invoke-direct {v0, v3, v2}, Landroid/location/Geocoder;-><init>(Landroid/content/Context;Ljava/util/Locale;)V

    .line 219
    .line 220
    .line 221
    sget-boolean v2, Lcom/anagh/openliquid/internal/f3;->i:Z

    .line 222
    .line 223
    if-eqz v2, :cond_a

    .line 224
    .line 225
    iget-object v2, v1, Ld4/m;->b:Landroid/os/Handler;

    .line 226
    .line 227
    new-instance v1, Ld4/j;

    .line 228
    .line 229
    move-wide/from16 v4, p2

    .line 230
    .line 231
    move-wide/from16 v6, p4

    .line 232
    .line 233
    move/from16 v9, p6

    .line 234
    .line 235
    move/from16 v10, p7

    .line 236
    .line 237
    move-object/from16 v11, p8

    .line 238
    .line 239
    move-object/from16 v8, p9

    .line 240
    .line 241
    move/from16 v12, p10

    .line 242
    .line 243
    move-object v15, v2

    .line 244
    move-object/from16 v2, p0

    .line 245
    .line 246
    invoke-direct/range {v1 .. v12}, Ld4/j;-><init>(Ld4/m;Landroid/content/Context;DDLjava/lang/String;ZZLjava/lang/String;I)V

    .line 247
    .line 248
    .line 249
    new-instance v2, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 250
    .line 251
    invoke-direct {v2, v14}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 252
    .line 253
    .line 254
    new-instance v3, LB3/t;

    .line 255
    .line 256
    const/16 v4, 0x1a

    .line 257
    .line 258
    invoke-direct {v3, v4, v2, v1}, LB3/t;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 259
    .line 260
    .line 261
    const-wide/16 v4, 0xfa0

    .line 262
    .line 263
    invoke-virtual {v15, v3, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 264
    .line 265
    .line 266
    :try_start_1
    new-instance v10, Ld4/l;

    .line 267
    .line 268
    invoke-direct {v10, v15, v3, v2, v1}, Ld4/l;-><init>(Landroid/os/Handler;LB3/t;Ljava/util/concurrent/atomic/AtomicBoolean;Ld4/j;)V

    .line 269
    .line 270
    .line 271
    move-wide/from16 v6, p2

    .line 272
    .line 273
    move-wide/from16 v8, p4

    .line 274
    .line 275
    move-object v5, v0

    .line 276
    invoke-static/range {v5 .. v10}, LP/d;->q(Landroid/location/Geocoder;DDLd4/l;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 277
    .line 278
    .line 279
    goto/16 :goto_5

    .line 280
    .line 281
    :catchall_1
    move-exception v0

    .line 282
    :try_start_2
    invoke-virtual {v15, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    invoke-virtual {v2, v14, v13}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 289
    .line 290
    .line 291
    move-result v0

    .line 292
    if-eqz v0, :cond_b

    .line 293
    .line 294
    const/4 v2, 0x0

    .line 295
    invoke-virtual {v1, v2}, Ld4/j;->a(Ljava/util/List;)V

    .line 296
    .line 297
    .line 298
    goto :goto_5

    .line 299
    :cond_a
    move-object v5, v0

    .line 300
    new-instance v0, Lc4/a;

    .line 301
    .line 302
    const/4 v11, 0x1

    .line 303
    move-wide/from16 v7, p2

    .line 304
    .line 305
    move-wide/from16 v9, p4

    .line 306
    .line 307
    move-object v6, v5

    .line 308
    move-object v5, v0

    .line 309
    invoke-direct/range {v5 .. v11}, Lc4/a;-><init>(Landroid/location/Geocoder;DDI)V

    .line 310
    .line 311
    .line 312
    new-instance v0, Lo4/a;

    .line 313
    .line 314
    invoke-direct {v0, v5}, Lo4/a;-><init>(Ljava/util/concurrent/Callable;)V

    .line 315
    .line 316
    .line 317
    sget-object v1, Lt4/f;->b:Lf4/e;

    .line 318
    .line 319
    invoke-virtual {v0, v1}, Le5/b;->T(Lf4/e;)Lo4/c;

    .line 320
    .line 321
    .line 322
    move-result-object v12

    .line 323
    new-instance v0, Ld4/k;

    .line 324
    .line 325
    move-object/from16 v1, p0

    .line 326
    .line 327
    move-object/from16 v2, p1

    .line 328
    .line 329
    move-wide/from16 v3, p2

    .line 330
    .line 331
    move-wide/from16 v5, p4

    .line 332
    .line 333
    move/from16 v8, p6

    .line 334
    .line 335
    move/from16 v9, p7

    .line 336
    .line 337
    move-object/from16 v10, p8

    .line 338
    .line 339
    move-object/from16 v7, p9

    .line 340
    .line 341
    move/from16 v11, p10

    .line 342
    .line 343
    invoke-direct/range {v0 .. v11}, Ld4/k;-><init>(Ld4/m;Landroid/content/Context;DDLjava/lang/String;ZZLjava/lang/String;I)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v12, v0}, Le5/b;->R(Lf4/b;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 347
    .line 348
    .line 349
    goto :goto_5

    .line 350
    :goto_4
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    const/4 v3, 0x0

    .line 354
    move-object/from16 v1, p0

    .line 355
    .line 356
    move-object/from16 v2, p1

    .line 357
    .line 358
    move-wide/from16 v4, p2

    .line 359
    .line 360
    move-wide/from16 v6, p4

    .line 361
    .line 362
    move/from16 v8, p6

    .line 363
    .line 364
    move/from16 v9, p7

    .line 365
    .line 366
    move-object/from16 v10, p8

    .line 367
    .line 368
    move-object/from16 v11, p9

    .line 369
    .line 370
    move/from16 v12, p10

    .line 371
    .line 372
    invoke-virtual/range {v1 .. v12}, Ld4/m;->g(Landroid/content/Context;Ljava/lang/String;DDZZLjava/lang/String;Ljava/lang/String;I)V

    .line 373
    .line 374
    .line 375
    :cond_b
    :goto_5
    return-void
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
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
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
    .line 1146
    .line 1147
    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    .line 1170
    .line 1171
    .line 1172
    .line 1173
    .line 1174
    .line 1175
    .line 1176
    .line 1177
    .line 1178
    .line 1179
    .line 1180
    .line 1181
    .line 1182
    .line 1183
    .line 1184
    .line 1185
    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    .line 1280
    .line 1281
    .line 1282
    .line 1283
    .line 1284
    .line 1285
    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    .line 1326
    .line 1327
    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    .line 1334
    .line 1335
    .line 1336
    .line 1337
    .line 1338
    .line 1339
    .line 1340
    .line 1341
    .line 1342
    .line 1343
    .line 1344
    .line 1345
    .line 1346
    .line 1347
    .line 1348
    .line 1349
    .line 1350
    .line 1351
    .line 1352
    .line 1353
    .line 1354
    .line 1355
    .line 1356
    .line 1357
    .line 1358
    .line 1359
    .line 1360
    .line 1361
    .line 1362
    .line 1363
    .line 1364
    .line 1365
    .line 1366
    .line 1367
    .line 1368
    .line 1369
    .line 1370
    .line 1371
    .line 1372
    .line 1373
    .line 1374
    .line 1375
    .line 1376
    .line 1377
    .line 1378
    .line 1379
    .line 1380
    .line 1381
    .line 1382
    .line 1383
    .line 1384
    .line 1385
    .line 1386
    .line 1387
    .line 1388
    .line 1389
    .line 1390
    .line 1391
    .line 1392
    .line 1393
    .line 1394
    .line 1395
    .line 1396
    .line 1397
    .line 1398
    .line 1399
    .line 1400
    .line 1401
    .line 1402
    .line 1403
    .line 1404
    .line 1405
    .line 1406
    .line 1407
    .line 1408
    .line 1409
    .line 1410
    .line 1411
    .line 1412
    .line 1413
    .line 1414
    .line 1415
    .line 1416
    .line 1417
    .line 1418
    .line 1419
    .line 1420
    .line 1421
    .line 1422
    .line 1423
    .line 1424
    .line 1425
    .line 1426
    .line 1427
    .line 1428
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    .line 1443
    .line 1444
    .line 1445
    .line 1446
    .line 1447
    .line 1448
    .line 1449
    .line 1450
    .line 1451
    .line 1452
    .line 1453
    .line 1454
    .line 1455
    .line 1456
    .line 1457
    .line 1458
    .line 1459
    .line 1460
    .line 1461
    .line 1462
    .line 1463
    .line 1464
    .line 1465
    .line 1466
    .line 1467
    .line 1468
    .line 1469
    .line 1470
    .line 1471
    .line 1472
    .line 1473
    .line 1474
    .line 1475
    .line 1476
    .line 1477
    .line 1478
    .line 1479
    .line 1480
    .line 1481
    .line 1482
    .line 1483
    .line 1484
    .line 1485
    .line 1486
    .line 1487
.end method
