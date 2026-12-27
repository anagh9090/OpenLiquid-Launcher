.class public final Lcom/google/android/gms/internal/ads/Lo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/Gp;


# instance fields
.field public final synthetic a:I

.field public final b:Lcom/google/android/gms/internal/ads/Ad;

.field public final c:Landroid/content/Context;

.field public final d:Ljava/lang/Object;

.field public final e:Ljava/lang/Object;

.field public final f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/google/android/gms/internal/ads/wd;Ljava/util/concurrent/ScheduledExecutorService;Lcom/google/android/gms/internal/ads/Ad;)V
    .locals 2

    const/4 v0, 0x1

    iput v0, p0, Lcom/google/android/gms/internal/ads/Lo;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->A2:Lcom/google/android/gms/internal/ads/r7;

    .line 3
    sget-object v1, LB1/r;->d:LB1/r;

    iget-object v1, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 4
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    .line 6
    new-instance v0, Lg2/g;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lg2/g;-><init>(Landroid/content/Context;I)V

    .line 7
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/Lo;->e:Ljava/lang/Object;

    :cond_0
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Lo;->c:Landroid/content/Context;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/Lo;->d:Ljava/lang/Object;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/Lo;->f:Ljava/lang/Object;

    iput-object p4, p0, Lcom/google/android/gms/internal/ads/Lo;->b:Lcom/google/android/gms/internal/ads/Ad;

    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/ads/Wv;Lcom/google/android/gms/internal/ads/Ad;Landroid/content/Context;Lcom/google/android/gms/internal/ads/Iq;Landroid/widget/FrameLayout;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lcom/google/android/gms/internal/ads/Lo;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Lo;->d:Ljava/lang/Object;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/Lo;->b:Lcom/google/android/gms/internal/ads/Ad;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/Lo;->c:Landroid/content/Context;

    iput-object p4, p0, Lcom/google/android/gms/internal/ads/Lo;->e:Ljava/lang/Object;

    iput-object p5, p0, Lcom/google/android/gms/internal/ads/Lo;->f:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a()Ljava/util/ArrayList;
    .locals 6

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/Lo;->f:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v1, Landroid/view/ViewGroup;

    .line 9
    .line 10
    :goto_0
    if-eqz v1, :cond_2

    .line 11
    .line 12
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    goto :goto_2

    .line 19
    :cond_0
    instance-of v3, v2, Landroid/view/ViewGroup;

    .line 20
    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    move-object v3, v2

    .line 24
    check-cast v3, Landroid/view/ViewGroup;

    .line 25
    .line 26
    invoke-virtual {v3, v1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    const/4 v1, -0x1

    .line 32
    :goto_1
    new-instance v3, Landroid/os/Bundle;

    .line 33
    .line 34
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    invoke-virtual {v4}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    const-string v5, "type"

    .line 46
    .line 47
    invoke-virtual {v3, v5, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    const-string v4, "index_of_child"

    .line 51
    .line 52
    invoke-virtual {v3, v4, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    instance-of v1, v2, Landroid/view/View;

    .line 59
    .line 60
    if-eqz v1, :cond_2

    .line 61
    .line 62
    move-object v1, v2

    .line 63
    check-cast v1, Landroid/view/View;

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    :goto_2
    return-object v0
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

.method public final b()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/Lo;->a:I

    packed-switch v0, :pswitch_data_0

    const/16 v0, 0xb

    return v0

    :pswitch_0
    const/4 v0, 0x3

    return v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final e()LW2/a;
    .locals 5

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/Lo;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->w2:Lcom/google/android/gms/internal/ads/r7;

    .line 7
    .line 8
    sget-object v1, LB1/r;->d:LB1/r;

    .line 9
    .line 10
    iget-object v2, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 11
    .line 12
    invoke-virtual {v2, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v2, -0x1

    .line 23
    const/4 v3, 0x0

    .line 24
    if-eqz v0, :cond_4

    .line 25
    .line 26
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->B2:Lcom/google/android/gms/internal/ads/r7;

    .line 27
    .line 28
    iget-object v4, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 29
    .line 30
    invoke-virtual {v4, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Ljava/lang/Boolean;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_4

    .line 41
    .line 42
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->x2:Lcom/google/android/gms/internal/ads/r7;

    .line 43
    .line 44
    iget-object v4, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 45
    .line 46
    invoke-virtual {v4, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Ljava/lang/Boolean;

    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-nez v0, :cond_0

    .line 57
    .line 58
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Lo;->e:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v0, Lg2/g;

    .line 61
    .line 62
    invoke-virtual {v0}, Lg2/g;->h()Lr2/l;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/K;->k(Lr2/l;)Lcom/google/android/gms/internal/ads/dt;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    new-instance v1, Lcom/google/android/gms/internal/ads/w1;

    .line 71
    .line 72
    const/16 v2, 0xb

    .line 73
    .line 74
    invoke-direct {v1, v2}, Lcom/google/android/gms/internal/ads/w1;-><init>(I)V

    .line 75
    .line 76
    .line 77
    sget-object v2, Lcom/google/android/gms/internal/ads/Bd;->f:Lcom/google/android/gms/internal/ads/Ad;

    .line 78
    .line 79
    invoke-static {v0, v1, v2}, Lcom/google/android/gms/internal/ads/At;->X(LW2/a;Lcom/google/android/gms/internal/ads/zt;Ljava/util/concurrent/Executor;)Lcom/google/android/gms/internal/ads/zv;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    goto/16 :goto_1

    .line 84
    .line 85
    :cond_0
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->A2:Lcom/google/android/gms/internal/ads/r7;

    .line 86
    .line 87
    iget-object v4, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 88
    .line 89
    invoke-virtual {v4, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, Ljava/lang/Boolean;

    .line 94
    .line 95
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_1

    .line 100
    .line 101
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Lo;->c:Landroid/content/Context;

    .line 102
    .line 103
    const/4 v4, 0x0

    .line 104
    invoke-static {v0, v4}, Lcom/google/android/gms/internal/ads/jb;->k(Landroid/content/Context;Z)V

    .line 105
    .line 106
    .line 107
    sget-object v0, Lcom/google/android/gms/internal/ads/jb;->H:Ljava/lang/Object;

    .line 108
    .line 109
    monitor-enter v0

    .line 110
    :try_start_0
    sget-object v4, Lcom/google/android/gms/internal/ads/jb;->F:Lr2/l;

    .line 111
    .line 112
    monitor-exit v0

    .line 113
    goto :goto_0

    .line 114
    :catchall_0
    move-exception v1

    .line 115
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 116
    throw v1

    .line 117
    :cond_1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Lo;->e:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v0, Lg2/g;

    .line 120
    .line 121
    invoke-virtual {v0}, Lg2/g;->h()Lr2/l;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    :goto_0
    if-nez v4, :cond_2

    .line 126
    .line 127
    new-instance v0, Lcom/google/android/gms/internal/ads/dp;

    .line 128
    .line 129
    const/4 v1, 0x0

    .line 130
    invoke-direct {v0, v3, v2, v1}, Lcom/google/android/gms/internal/ads/dp;-><init>(Ljava/lang/String;II)V

    .line 131
    .line 132
    .line 133
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/At;->Q(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Tv;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    goto :goto_1

    .line 138
    :cond_2
    invoke-static {v4}, Lcom/google/android/gms/internal/ads/K;->k(Lr2/l;)Lcom/google/android/gms/internal/ads/dt;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    new-instance v2, Lcom/google/android/gms/internal/ads/Tf;

    .line 143
    .line 144
    const/16 v3, 0x12

    .line 145
    .line 146
    invoke-direct {v2, v3}, Lcom/google/android/gms/internal/ads/Tf;-><init>(I)V

    .line 147
    .line 148
    .line 149
    sget-object v3, Lcom/google/android/gms/internal/ads/Bd;->f:Lcom/google/android/gms/internal/ads/Ad;

    .line 150
    .line 151
    invoke-static {v0, v2, v3}, Lcom/google/android/gms/internal/ads/At;->Z(LW2/a;Lcom/google/android/gms/internal/ads/Gv;Ljava/util/concurrent/Executor;)Lcom/google/android/gms/internal/ads/yv;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    sget-object v2, Lcom/google/android/gms/internal/ads/u7;->y2:Lcom/google/android/gms/internal/ads/r7;

    .line 156
    .line 157
    iget-object v3, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 158
    .line 159
    invoke-virtual {v3, v2}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    check-cast v2, Ljava/lang/Boolean;

    .line 164
    .line 165
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 166
    .line 167
    .line 168
    move-result v2

    .line 169
    if-eqz v2, :cond_3

    .line 170
    .line 171
    sget-object v2, Lcom/google/android/gms/internal/ads/u7;->z2:Lcom/google/android/gms/internal/ads/r7;

    .line 172
    .line 173
    iget-object v1, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 174
    .line 175
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    check-cast v1, Ljava/lang/Long;

    .line 180
    .line 181
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 182
    .line 183
    .line 184
    move-result-wide v1

    .line 185
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/Lo;->f:Ljava/lang/Object;

    .line 186
    .line 187
    check-cast v3, Ljava/util/concurrent/ScheduledExecutorService;

    .line 188
    .line 189
    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 190
    .line 191
    invoke-static {v0, v1, v2, v4, v3}, Lcom/google/android/gms/internal/ads/At;->a0(LW2/a;JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)LW2/a;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    :cond_3
    new-instance v1, Lcom/google/android/gms/internal/ads/jc;

    .line 196
    .line 197
    const/4 v2, 0x5

    .line 198
    invoke-direct {v1, v2, p0}, Lcom/google/android/gms/internal/ads/jc;-><init>(ILjava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/Lo;->b:Lcom/google/android/gms/internal/ads/Ad;

    .line 202
    .line 203
    const-class v3, Ljava/lang/Exception;

    .line 204
    .line 205
    invoke-static {v0, v3, v1, v2}, Lcom/google/android/gms/internal/ads/At;->I(LW2/a;Ljava/lang/Class;Lcom/google/android/gms/internal/ads/zt;Ljava/util/concurrent/Executor;)Lcom/google/android/gms/internal/ads/iv;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    goto :goto_1

    .line 210
    :cond_4
    new-instance v0, Lcom/google/android/gms/internal/ads/dp;

    .line 211
    .line 212
    const/4 v1, 0x0

    .line 213
    invoke-direct {v0, v3, v2, v1}, Lcom/google/android/gms/internal/ads/dp;-><init>(Ljava/lang/String;II)V

    .line 214
    .line 215
    .line 216
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/At;->Q(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Tv;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    :goto_1
    return-object v0

    .line 221
    :pswitch_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Lo;->c:Landroid/content/Context;

    .line 222
    .line 223
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/u7;->a(Landroid/content/Context;)V

    .line 224
    .line 225
    .line 226
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->ca:Lcom/google/android/gms/internal/ads/r7;

    .line 227
    .line 228
    sget-object v1, LB1/r;->d:LB1/r;

    .line 229
    .line 230
    iget-object v1, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 231
    .line 232
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    check-cast v0, Ljava/lang/Boolean;

    .line 237
    .line 238
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 239
    .line 240
    .line 241
    move-result v0

    .line 242
    if-eqz v0, :cond_5

    .line 243
    .line 244
    new-instance v0, Lcom/google/android/gms/internal/ads/Ko;

    .line 245
    .line 246
    const/4 v1, 0x0

    .line 247
    invoke-direct {v0, p0, v1}, Lcom/google/android/gms/internal/ads/Ko;-><init>(Lcom/google/android/gms/internal/ads/Lo;I)V

    .line 248
    .line 249
    .line 250
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/Lo;->b:Lcom/google/android/gms/internal/ads/Ad;

    .line 251
    .line 252
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/Ad;->c(Ljava/util/concurrent/Callable;)LW2/a;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    goto :goto_2

    .line 257
    :cond_5
    new-instance v0, Lcom/google/android/gms/internal/ads/Ko;

    .line 258
    .line 259
    const/4 v1, 0x1

    .line 260
    invoke-direct {v0, p0, v1}, Lcom/google/android/gms/internal/ads/Ko;-><init>(Lcom/google/android/gms/internal/ads/Lo;I)V

    .line 261
    .line 262
    .line 263
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/Lo;->d:Ljava/lang/Object;

    .line 264
    .line 265
    check-cast v1, Lcom/google/android/gms/internal/ads/Wv;

    .line 266
    .line 267
    check-cast v1, Lcom/google/android/gms/internal/ads/Ad;

    .line 268
    .line 269
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/Ad;->c(Ljava/util/concurrent/Callable;)LW2/a;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    :goto_2
    return-object v0

    .line 274
    nop

    .line 275
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
