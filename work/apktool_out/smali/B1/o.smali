.class public abstract LB1/o;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LB1/Q;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const-string v0, "com.google.android.gms.ads.internal.client.IClientApi"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    const-class v2, LB1/n;

    .line 5
    .line 6
    invoke-virtual {v2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    const-string v3, "com.google.android.gms.ads.internal.ClientApi"

    .line 11
    .line 12
    invoke-virtual {v2, v3}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2, v1}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    instance-of v3, v2, Landroid/os/IBinder;

    .line 25
    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    const-string v0, "ClientApi class is not an instance of IBinder."

    .line 29
    .line 30
    invoke-static {v0}, LE1/k;->h(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_0
    check-cast v2, Landroid/os/IBinder;

    .line 35
    .line 36
    if-nez v2, :cond_1

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    invoke-interface {v2, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    instance-of v4, v3, LB1/Q;

    .line 44
    .line 45
    if-eqz v4, :cond_2

    .line 46
    .line 47
    check-cast v3, LB1/Q;

    .line 48
    .line 49
    :goto_0
    move-object v1, v3

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    new-instance v3, LB1/P;

    .line 52
    .line 53
    const/4 v4, 0x0

    .line 54
    invoke-direct {v3, v2, v0, v4}, Lcom/google/android/gms/internal/ads/w5;-><init>(Landroid/os/IBinder;Ljava/lang/String;I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :catch_0
    const-string v0, "Failed to instantiate ClientApi class."

    .line 59
    .line 60
    invoke-static {v0}, LE1/k;->h(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    :goto_1
    sput-object v1, LB1/o;->a:LB1/Q;

    .line 64
    .line 65
    return-void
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


# virtual methods
.method public abstract a()Ljava/lang/Object;
.end method

.method public abstract b(LB1/Q;)Ljava/lang/Object;
.end method

.method public abstract c()Ljava/lang/Object;
.end method

.method public final d(Landroid/content/Context;Z)Ljava/lang/Object;
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p2, :cond_1

    .line 3
    .line 4
    sget-object v1, LB1/p;->f:LB1/p;

    .line 5
    .line 6
    iget-object v1, v1, LB1/p;->a:LE1/f;

    .line 7
    .line 8
    sget-object v1, LT1/f;->b:LT1/f;

    .line 9
    .line 10
    const v2, 0xbdfcb8

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1, v2}, LT1/f;->c(Landroid/content/Context;I)I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const-string p2, "Google Play Services is not available."

    .line 21
    .line 22
    invoke-static {p2}, LE1/k;->d(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const/4 p2, 0x1

    .line 26
    :cond_1
    :goto_0
    const-string v1, "com.google.android.gms.ads.dynamite"

    .line 27
    .line 28
    invoke-static {p1, v1}, Le2/d;->a(Landroid/content/Context;Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    const/4 v3, 0x0

    .line 33
    invoke-static {p1, v1, v3}, Le2/d;->d(Landroid/content/Context;Ljava/lang/String;Z)I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-le v2, v1, :cond_2

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    const/4 v1, 0x1

    .line 42
    :goto_1
    xor-int/2addr v1, v0

    .line 43
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/u7;->a(Landroid/content/Context;)V

    .line 44
    .line 45
    .line 46
    sget-object v2, Lcom/google/android/gms/internal/ads/Q7;->a:Lcom/google/android/gms/internal/ads/O3;

    .line 47
    .line 48
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    check-cast v2, Ljava/lang/Boolean;

    .line 53
    .line 54
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_3

    .line 59
    .line 60
    :goto_2
    const/4 p2, 0x0

    .line 61
    goto :goto_3

    .line 62
    :cond_3
    sget-object v2, Lcom/google/android/gms/internal/ads/Q7;->b:Lcom/google/android/gms/internal/ads/O3;

    .line 63
    .line 64
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    check-cast v2, Ljava/lang/Boolean;

    .line 69
    .line 70
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-eqz v2, :cond_4

    .line 75
    .line 76
    const/4 p2, 0x1

    .line 77
    const/4 v3, 0x1

    .line 78
    goto :goto_3

    .line 79
    :cond_4
    or-int/2addr p2, v1

    .line 80
    move v3, p2

    .line 81
    goto :goto_2

    .line 82
    :goto_3
    const-string v1, "ClientApi class cannot be loaded."

    .line 83
    .line 84
    sget-object v2, LB1/o;->a:LB1/Q;

    .line 85
    .line 86
    const/4 v4, 0x5

    .line 87
    const/4 v5, 0x0

    .line 88
    if-eqz v3, :cond_6

    .line 89
    .line 90
    if-eqz v2, :cond_5

    .line 91
    .line 92
    :try_start_0
    invoke-virtual {p0, v2}, LB1/o;->b(LB1/Q;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p1
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 96
    goto :goto_5

    .line 97
    :catch_0
    invoke-static {v4}, LE1/k;->j(I)Z

    .line 98
    .line 99
    .line 100
    :goto_4
    move-object p1, v5

    .line 101
    goto :goto_5

    .line 102
    :cond_5
    invoke-static {v1}, LE1/k;->h(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    goto :goto_4

    .line 106
    :goto_5
    if-nez p1, :cond_a

    .line 107
    .line 108
    if-nez p2, :cond_a

    .line 109
    .line 110
    :try_start_1
    invoke-virtual {p0}, LB1/o;->c()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v5
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 114
    goto :goto_6

    .line 115
    :catch_1
    invoke-static {v4}, LE1/k;->j(I)Z

    .line 116
    .line 117
    .line 118
    :goto_6
    move-object p1, v5

    .line 119
    goto :goto_8

    .line 120
    :cond_6
    :try_start_2
    invoke-virtual {p0}, LB1/o;->c()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p2
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_2

    .line 124
    goto :goto_7

    .line 125
    :catch_2
    invoke-static {v4}, LE1/k;->j(I)Z

    .line 126
    .line 127
    .line 128
    move-object p2, v5

    .line 129
    :goto_7
    if-nez p2, :cond_7

    .line 130
    .line 131
    sget-object v3, Lcom/google/android/gms/internal/ads/e8;->a:Lcom/google/android/gms/internal/ads/O3;

    .line 132
    .line 133
    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    check-cast v3, Ljava/lang/Long;

    .line 138
    .line 139
    invoke-virtual {v3}, Ljava/lang/Long;->intValue()I

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    sget-object v6, LB1/p;->f:LB1/p;

    .line 144
    .line 145
    iget-object v7, v6, LB1/p;->e:Ljava/util/Random;

    .line 146
    .line 147
    invoke-virtual {v7, v3}, Ljava/util/Random;->nextInt(I)I

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    if-nez v3, :cond_7

    .line 152
    .line 153
    new-instance v3, Landroid/os/Bundle;

    .line 154
    .line 155
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 156
    .line 157
    .line 158
    const-string v7, "action"

    .line 159
    .line 160
    const-string v8, "dynamite_load"

    .line 161
    .line 162
    invoke-virtual {v3, v7, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    const-string v7, "is_missing"

    .line 166
    .line 167
    invoke-virtual {v3, v7, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 168
    .line 169
    .line 170
    iget-object v0, v6, LB1/p;->d:LE1/a;

    .line 171
    .line 172
    iget-object v0, v0, LE1/a;->k:Ljava/lang/String;

    .line 173
    .line 174
    iget-object v6, v6, LB1/p;->a:LE1/f;

    .line 175
    .line 176
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 177
    .line 178
    .line 179
    new-instance v7, LP2/e;

    .line 180
    .line 181
    const/4 v8, 0x5

    .line 182
    invoke-direct {v7, v8, v6}, LP2/e;-><init>(ILjava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    invoke-static {p1, v0, v3, v7}, LE1/f;->m(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;LE1/e;)V

    .line 186
    .line 187
    .line 188
    :cond_7
    if-nez p2, :cond_9

    .line 189
    .line 190
    if-eqz v2, :cond_8

    .line 191
    .line 192
    :try_start_3
    invoke-virtual {p0, v2}, LB1/o;->b(LB1/Q;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v5
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_3

    .line 196
    goto :goto_6

    .line 197
    :catch_3
    invoke-static {v4}, LE1/k;->j(I)Z

    .line 198
    .line 199
    .line 200
    goto :goto_6

    .line 201
    :cond_8
    invoke-static {v1}, LE1/k;->h(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    goto :goto_6

    .line 205
    :cond_9
    move-object p1, p2

    .line 206
    :cond_a
    :goto_8
    if-nez p1, :cond_b

    .line 207
    .line 208
    invoke-virtual {p0}, LB1/o;->a()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    :cond_b
    return-object p1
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
