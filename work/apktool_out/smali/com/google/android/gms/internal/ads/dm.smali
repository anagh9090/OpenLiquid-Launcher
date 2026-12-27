.class public final Lcom/google/android/gms/internal/ads/dm;
.super Lcom/google/android/gms/internal/ads/gm;
.source "SourceFile"


# instance fields
.field public final synthetic q:I

.field public final r:Landroid/content/Context;

.field public final s:Lcom/google/android/gms/internal/ads/Wv;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/google/android/gms/internal/ads/Wv;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/google/android/gms/internal/ads/dm;->q:I

    .line 2
    .line 3
    packed-switch p3, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/google/android/gms/internal/ads/gm;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/dm;->r:Landroid/content/Context;

    .line 10
    .line 11
    iput-object p2, p0, Lcom/google/android/gms/internal/ads/dm;->s:Lcom/google/android/gms/internal/ads/Wv;

    .line 12
    .line 13
    sget-object p2, LA1/r;->A:LA1/r;

    .line 14
    .line 15
    iget-object p2, p2, LA1/r;->r:LD1/g;

    .line 16
    .line 17
    invoke-virtual {p2}, LD1/g;->e()Landroid/os/Looper;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    new-instance p3, Lcom/google/android/gms/internal/ads/i6;

    .line 22
    .line 23
    invoke-direct {p3, p1, p2, p0, p0}, Lcom/google/android/gms/internal/ads/i6;-><init>(Landroid/content/Context;Landroid/os/Looper;Lcom/google/android/gms/internal/ads/gm;Lcom/google/android/gms/internal/ads/gm;)V

    .line 24
    .line 25
    .line 26
    iput-object p3, p0, Lcom/google/android/gms/internal/ads/gm;->p:Lcom/google/android/gms/internal/ads/i6;

    .line 27
    .line 28
    return-void

    .line 29
    :pswitch_0
    invoke-direct {p0}, Lcom/google/android/gms/internal/ads/gm;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/dm;->r:Landroid/content/Context;

    .line 33
    .line 34
    iput-object p2, p0, Lcom/google/android/gms/internal/ads/dm;->s:Lcom/google/android/gms/internal/ads/Wv;

    .line 35
    .line 36
    sget-object p2, LA1/r;->A:LA1/r;

    .line 37
    .line 38
    iget-object p2, p2, LA1/r;->r:LD1/g;

    .line 39
    .line 40
    invoke-virtual {p2}, LD1/g;->e()Landroid/os/Looper;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    new-instance p3, Lcom/google/android/gms/internal/ads/i6;

    .line 45
    .line 46
    invoke-direct {p3, p1, p2, p0, p0}, Lcom/google/android/gms/internal/ads/i6;-><init>(Landroid/content/Context;Landroid/os/Looper;Lcom/google/android/gms/internal/ads/gm;Lcom/google/android/gms/internal/ads/gm;)V

    .line 47
    .line 48
    .line 49
    iput-object p3, p0, Lcom/google/android/gms/internal/ads/gm;->p:Lcom/google/android/gms/internal/ads/i6;

    .line 50
    .line 51
    return-void

    .line 52
    nop

    .line 53
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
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

.method private final c()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/gm;->l:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lcom/google/android/gms/internal/ads/gm;->n:Z

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    iput-boolean v1, p0, Lcom/google/android/gms/internal/ads/gm;->n:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 10
    .line 11
    :try_start_1
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/gm;->p:Lcom/google/android/gms/internal/ads/i6;

    .line 12
    .line 13
    invoke-virtual {v2}, LW1/e;->u()Landroid/os/IInterface;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lcom/google/android/gms/internal/ads/bc;

    .line 18
    .line 19
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/gm;->o:Lcom/google/android/gms/internal/ads/lc;

    .line 20
    .line 21
    new-instance v4, Lcom/google/android/gms/internal/ads/em;

    .line 22
    .line 23
    invoke-direct {v4, p0}, Lcom/google/android/gms/internal/ads/em;-><init>(Lcom/google/android/gms/internal/ads/gm;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v2, v3, v4}, Lcom/google/android/gms/internal/ads/bc;->Y0(Lcom/google/android/gms/internal/ads/lc;Lcom/google/android/gms/internal/ads/ic;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception v2

    .line 31
    :try_start_2
    sget-object v3, LA1/r;->A:LA1/r;

    .line 32
    .line 33
    iget-object v3, v3, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 34
    .line 35
    const-string v4, "RemoteAdRequestClientTask.onConnected"

    .line 36
    .line 37
    invoke-virtual {v3, v4, v2}, Lcom/google/android/gms/internal/ads/wd;->i(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/gm;->k:Lcom/google/android/gms/internal/ads/Cd;

    .line 41
    .line 42
    new-instance v3, Lcom/google/android/gms/internal/ads/nm;

    .line 43
    .line 44
    invoke-direct {v3, v1}, Lcom/google/android/gms/internal/ads/Xl;-><init>(I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/ads/Cd;->c(Ljava/lang/Throwable;)Z

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :catchall_1
    move-exception v1

    .line 52
    goto :goto_1

    .line 53
    :catch_0
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/gm;->k:Lcom/google/android/gms/internal/ads/Cd;

    .line 54
    .line 55
    new-instance v3, Lcom/google/android/gms/internal/ads/nm;

    .line 56
    .line 57
    invoke-direct {v3, v1}, Lcom/google/android/gms/internal/ads/Xl;-><init>(I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/ads/Cd;->c(Ljava/lang/Throwable;)Z

    .line 61
    .line 62
    .line 63
    :cond_0
    :goto_0
    monitor-exit v0

    .line 64
    return-void

    .line 65
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 66
    throw v1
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
.method public final Q()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/dm;->q:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/gm;->l:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-boolean v1, p0, Lcom/google/android/gms/internal/ads/gm;->n:Z

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    iput-boolean v1, p0, Lcom/google/android/gms/internal/ads/gm;->n:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 15
    .line 16
    :try_start_1
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/gm;->p:Lcom/google/android/gms/internal/ads/i6;

    .line 17
    .line 18
    invoke-virtual {v2}, LW1/e;->u()Landroid/os/IInterface;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lcom/google/android/gms/internal/ads/bc;

    .line 23
    .line 24
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/gm;->o:Lcom/google/android/gms/internal/ads/lc;

    .line 25
    .line 26
    new-instance v4, Lcom/google/android/gms/internal/ads/em;

    .line 27
    .line 28
    invoke-direct {v4, p0}, Lcom/google/android/gms/internal/ads/em;-><init>(Lcom/google/android/gms/internal/ads/gm;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {v2, v3, v4}, Lcom/google/android/gms/internal/ads/bc;->M1(Lcom/google/android/gms/internal/ads/lc;Lcom/google/android/gms/internal/ads/ic;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception v2

    .line 36
    :try_start_2
    sget-object v3, LA1/r;->A:LA1/r;

    .line 37
    .line 38
    iget-object v3, v3, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 39
    .line 40
    const-string v4, "RemoteSignalsClientTask.onConnected"

    .line 41
    .line 42
    invoke-virtual {v3, v4, v2}, Lcom/google/android/gms/internal/ads/wd;->i(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/gm;->k:Lcom/google/android/gms/internal/ads/Cd;

    .line 46
    .line 47
    new-instance v3, Lcom/google/android/gms/internal/ads/nm;

    .line 48
    .line 49
    invoke-direct {v3, v1}, Lcom/google/android/gms/internal/ads/Xl;-><init>(I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/ads/Cd;->c(Ljava/lang/Throwable;)Z

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catchall_1
    move-exception v1

    .line 57
    goto :goto_1

    .line 58
    :catch_0
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/gm;->k:Lcom/google/android/gms/internal/ads/Cd;

    .line 59
    .line 60
    new-instance v3, Lcom/google/android/gms/internal/ads/nm;

    .line 61
    .line 62
    invoke-direct {v3, v1}, Lcom/google/android/gms/internal/ads/Xl;-><init>(I)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/ads/Cd;->c(Ljava/lang/Throwable;)Z

    .line 66
    .line 67
    .line 68
    :cond_0
    :goto_0
    monitor-exit v0

    .line 69
    return-void

    .line 70
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 71
    throw v1

    .line 72
    :pswitch_0
    invoke-direct {p0}, Lcom/google/android/gms/internal/ads/dm;->c()V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    nop

    .line 77
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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

.method public d(Lcom/google/android/gms/internal/ads/lc;)LW2/a;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/gm;->l:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lcom/google/android/gms/internal/ads/gm;->m:Z

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/gm;->k:Lcom/google/android/gms/internal/ads/Cd;

    .line 9
    .line 10
    monitor-exit v0

    .line 11
    return-object p1

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x1

    .line 15
    iput-boolean v1, p0, Lcom/google/android/gms/internal/ads/gm;->m:Z

    .line 16
    .line 17
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/gm;->o:Lcom/google/android/gms/internal/ads/lc;

    .line 18
    .line 19
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/gm;->p:Lcom/google/android/gms/internal/ads/i6;

    .line 20
    .line 21
    invoke-virtual {p1}, LW1/e;->n()V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/gm;->k:Lcom/google/android/gms/internal/ads/Cd;

    .line 25
    .line 26
    new-instance v1, Lcom/google/android/gms/internal/ads/hm;

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-direct {v1, v2, p0}, Lcom/google/android/gms/internal/ads/hm;-><init>(ILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    sget-object v2, Lcom/google/android/gms/internal/ads/Bd;->f:Lcom/google/android/gms/internal/ads/Ad;

    .line 33
    .line 34
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Cd;->k:Lcom/google/android/gms/internal/ads/bw;

    .line 35
    .line 36
    invoke-virtual {p1, v1, v2}, Lcom/google/android/gms/internal/ads/vv;->a(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/dm;->r:Landroid/content/Context;

    .line 40
    .line 41
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/gm;->k:Lcom/google/android/gms/internal/ads/Cd;

    .line 42
    .line 43
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/dm;->s:Lcom/google/android/gms/internal/ads/Wv;

    .line 44
    .line 45
    invoke-static {p1, v1, v2}, Lcom/google/android/gms/internal/ads/gm;->b(Landroid/content/Context;Lcom/google/android/gms/internal/ads/Cd;Lcom/google/android/gms/internal/ads/Wv;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/gm;->k:Lcom/google/android/gms/internal/ads/Cd;

    .line 49
    .line 50
    monitor-exit v0

    .line 51
    return-object p1

    .line 52
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    throw p1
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

.method public f0(LT1/b;)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/dm;->q:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/google/android/gms/internal/ads/gm;->f0(LT1/b;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    const-string p1, "Cannot connect to remote service, fallback to local instance."

    .line 11
    .line 12
    invoke-static {p1}, LE1/k;->d(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    new-instance p1, Lcom/google/android/gms/internal/ads/nm;

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    invoke-direct {p1, v0}, Lcom/google/android/gms/internal/ads/Xl;-><init>(I)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/gm;->k:Lcom/google/android/gms/internal/ads/Cd;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/ads/Cd;->c(Ljava/lang/Throwable;)Z

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
