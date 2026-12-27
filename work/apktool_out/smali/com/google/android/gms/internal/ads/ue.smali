.class public final Lcom/google/android/gms/internal/ads/ue;
.super Lcom/google/android/gms/internal/ads/pe;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/Rd;


# instance fields
.field public n:Lcom/google/android/gms/internal/ads/Be;

.field public o:Ljava/lang/String;

.field public p:Z

.field public q:Z

.field public r:Lcom/google/android/gms/internal/ads/ie;

.field public s:J

.field public t:J


# direct methods
.method public static final t(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "MD5"

    .line 2
    .line 3
    invoke-static {p0, v0}, LE1/f;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v0, "cache:"

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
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

.method public static u(Ljava/lang/String;Ljava/lang/Exception;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string p0, "/"

    .line 22
    .line 23
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string p0, ":"

    .line 30
    .line 31
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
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
.method public final A()V
    .locals 1

    .line 1
    const-string v0, "Precache onRenderedFirstFrame"

    .line 2
    .line 3
    invoke-static {v0}, LE1/k;->h(Ljava/lang/String;)V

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

.method public final b(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final c(II)V
    .locals 0

    .line 1
    return-void
.end method

.method public final d(JZ)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/pe;->m:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v2, v0

    .line 8
    check-cast v2, Lcom/google/android/gms/internal/ads/Ie;

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    sget-object v0, Lcom/google/android/gms/internal/ads/Bd;->e:Lcom/google/android/gms/internal/ads/Ad;

    .line 13
    .line 14
    new-instance v1, Lcom/google/android/gms/internal/ads/ae;

    .line 15
    .line 16
    const/4 v6, 0x1

    .line 17
    move-wide v4, p1

    .line 18
    move v3, p3

    .line 19
    invoke-direct/range {v1 .. v6}, Lcom/google/android/gms/internal/ads/ae;-><init>(Ljava/lang/Object;ZJI)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/Ad;->execute(Ljava/lang/Runnable;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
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

.method public final e(Ljava/io/IOException;)V
    .locals 2

    .line 1
    const/4 v0, 0x5

    .line 2
    invoke-static {v0}, LE1/k;->j(I)Z

    .line 3
    .line 4
    .line 5
    sget-object v0, LA1/r;->A:LA1/r;

    .line 6
    .line 7
    iget-object v0, v0, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 8
    .line 9
    const-string v1, "VideoStreamExoPlayerCache.onException"

    .line 10
    .line 11
    invoke-virtual {v0, v1, p1}, Lcom/google/android/gms/internal/ads/wd;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    return-void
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

.method public final f(Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    const/4 p1, 0x5

    .line 2
    invoke-static {p1}, LE1/k;->j(I)Z

    .line 3
    .line 4
    .line 5
    sget-object p1, LA1/r;->A:LA1/r;

    .line 6
    .line 7
    iget-object p1, p1, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 8
    .line 9
    const-string v0, "VideoStreamExoPlayerCache.onError"

    .line 10
    .line 11
    invoke-virtual {p1, v0, p2}, Lcom/google/android/gms/internal/ads/wd;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    return-void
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

.method public final g()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ue;->n:Lcom/google/android/gms/internal/ads/Be;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iput-object v1, v0, Lcom/google/android/gms/internal/ads/Be;->t:Lcom/google/android/gms/internal/ads/Rd;

    .line 7
    .line 8
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/Be;->q:Lcom/google/android/gms/internal/ads/BD;

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    iget-object v3, v2, Lcom/google/android/gms/internal/ads/BD;->n:Lcom/google/android/gms/internal/ads/e0;

    .line 13
    .line 14
    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/e0;->a()V

    .line 15
    .line 16
    .line 17
    iget-object v2, v2, Lcom/google/android/gms/internal/ads/BD;->m:Lcom/google/android/gms/internal/ads/ZC;

    .line 18
    .line 19
    invoke-virtual {v2, v0}, Lcom/google/android/gms/internal/ads/ZC;->i1(Lcom/google/android/gms/internal/ads/Be;)V

    .line 20
    .line 21
    .line 22
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/Be;->q:Lcom/google/android/gms/internal/ads/BD;

    .line 23
    .line 24
    iget-object v3, v2, Lcom/google/android/gms/internal/ads/BD;->n:Lcom/google/android/gms/internal/ads/e0;

    .line 25
    .line 26
    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/e0;->a()V

    .line 27
    .line 28
    .line 29
    iget-object v2, v2, Lcom/google/android/gms/internal/ads/BD;->m:Lcom/google/android/gms/internal/ads/ZC;

    .line 30
    .line 31
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/ZC;->C1()V

    .line 32
    .line 33
    .line 34
    iput-object v1, v0, Lcom/google/android/gms/internal/ads/Be;->q:Lcom/google/android/gms/internal/ads/BD;

    .line 35
    .line 36
    sget-object v0, Lcom/google/android/gms/internal/ads/Be;->F:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 39
    .line 40
    .line 41
    :cond_0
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

.method public final j()V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    :try_start_0
    iput-boolean v0, p0, Lcom/google/android/gms/internal/ads/ue;->p:Z

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/ue;->g()V

    .line 9
    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ue;->o:Ljava/lang/String;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/ue;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/ue;->o:Ljava/lang/String;

    .line 21
    .line 22
    const-string v2, "externalAbort"

    .line 23
    .line 24
    const-string v3, "Programmatic precache abort."

    .line 25
    .line 26
    invoke-virtual {p0, v1, v0, v2, v3}, Lcom/google/android/gms/internal/ads/pe;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void

    .line 30
    :catchall_0
    move-exception v0

    .line 31
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    throw v0
    .line 33
.end method

.method public final m(I)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ue;->n:Lcom/google/android/gms/internal/ads/Be;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/Be;->l:Lcom/google/android/gms/internal/ads/xe;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    int-to-long v1, p1

    .line 7
    const-wide/16 v3, 0x3e8

    .line 8
    .line 9
    mul-long v1, v1, v3

    .line 10
    .line 11
    :try_start_0
    iput-wide v1, v0, Lcom/google/android/gms/internal/ads/xe;->d:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    monitor-exit v0

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    throw p1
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

.method public final n(I)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ue;->n:Lcom/google/android/gms/internal/ads/Be;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/Be;->l:Lcom/google/android/gms/internal/ads/xe;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    int-to-long v1, p1

    .line 7
    const-wide/16 v3, 0x3e8

    .line 8
    .line 9
    mul-long v1, v1, v3

    .line 10
    .line 11
    :try_start_0
    iput-wide v1, v0, Lcom/google/android/gms/internal/ads/xe;->e:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    monitor-exit v0

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    throw p1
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

.method public final o(I)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ue;->n:Lcom/google/android/gms/internal/ads/Be;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/Be;->l:Lcom/google/android/gms/internal/ads/xe;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    int-to-long v1, p1

    .line 7
    const-wide/16 v3, 0x3e8

    .line 8
    .line 9
    mul-long v1, v1, v3

    .line 10
    .line 11
    :try_start_0
    iput-wide v1, v0, Lcom/google/android/gms/internal/ads/xe;->c:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    monitor-exit v0

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    throw p1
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

.method public final p(I)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ue;->n:Lcom/google/android/gms/internal/ads/Be;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/Be;->l:Lcom/google/android/gms/internal/ads/xe;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    int-to-long v1, p1

    .line 7
    const-wide/16 v3, 0x3e8

    .line 8
    .line 9
    mul-long v1, v1, v3

    .line 10
    .line 11
    :try_start_0
    iput-wide v1, v0, Lcom/google/android/gms/internal/ads/xe;->b:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    monitor-exit v0

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    throw p1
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

.method public final q(Ljava/lang/String;)Z
    .locals 1

    .line 1
    filled-new-array {p1}, [Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, v0}, Lcom/google/android/gms/internal/ads/ue;->r(Ljava/lang/String;[Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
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

.method public final r(Ljava/lang/String;[Ljava/lang/String;)Z
    .locals 40

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    iput-object v2, v1, Lcom/google/android/gms/internal/ads/ue;->o:Ljava/lang/String;

    .line 8
    .line 9
    const-string v17, "error"

    .line 10
    .line 11
    invoke-static {v2}, Lcom/google/android/gms/internal/ads/ue;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    const/4 v4, 0x0

    .line 16
    :try_start_0
    array-length v5, v0

    .line 17
    new-array v5, v5, [Landroid/net/Uri;

    .line 18
    .line 19
    const/4 v6, 0x0

    .line 20
    :goto_0
    array-length v7, v0

    .line 21
    if-ge v6, v7, :cond_0

    .line 22
    .line 23
    aget-object v7, v0, v6

    .line 24
    .line 25
    invoke-static {v7}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    aput-object v7, v5, v6

    .line 30
    .line 31
    add-int/lit8 v6, v6, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catch_0
    move-exception v0

    .line 35
    const/16 v26, 0x0

    .line 36
    .line 37
    goto/16 :goto_b

    .line 38
    .line 39
    :cond_0
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/ue;->n:Lcom/google/android/gms/internal/ads/Be;

    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    invoke-static {v4}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 45
    .line 46
    .line 47
    move-result-object v6

    .line 48
    invoke-virtual {v0, v5, v6, v4}, Lcom/google/android/gms/internal/ads/Be;->p([Landroid/net/Uri;Ljava/nio/ByteBuffer;Z)V

    .line 49
    .line 50
    .line 51
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/pe;->m:Ljava/lang/ref/WeakReference;

    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Lcom/google/android/gms/internal/ads/Ie;

    .line 58
    .line 59
    if-eqz v0, :cond_1

    .line 60
    .line 61
    invoke-interface {v0, v3, v1}, Lcom/google/android/gms/internal/ads/Ie;->y0(Ljava/lang/String;Lcom/google/android/gms/internal/ads/pe;)V

    .line 62
    .line 63
    .line 64
    :cond_1
    sget-object v0, LA1/r;->A:LA1/r;

    .line 65
    .line 66
    iget-object v0, v0, LA1/r;->j:La2/a;

    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 72
    .line 73
    .line 74
    move-result-wide v18

    .line 75
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->s:Lcom/google/android/gms/internal/ads/r7;

    .line 76
    .line 77
    sget-object v5, LB1/r;->d:LB1/r;

    .line 78
    .line 79
    iget-object v6, v5, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 80
    .line 81
    invoke-virtual {v6, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    check-cast v0, Ljava/lang/Long;

    .line 86
    .line 87
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 88
    .line 89
    .line 90
    move-result-wide v6

    .line 91
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->r:Lcom/google/android/gms/internal/ads/r7;

    .line 92
    .line 93
    iget-object v8, v5, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 94
    .line 95
    invoke-virtual {v8, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    check-cast v0, Ljava/lang/Long;

    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 102
    .line 103
    .line 104
    move-result-wide v8

    .line 105
    const-wide/16 v10, 0x3e8

    .line 106
    .line 107
    mul-long v8, v8, v10

    .line 108
    .line 109
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->q:Lcom/google/android/gms/internal/ads/r7;

    .line 110
    .line 111
    iget-object v10, v5, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 112
    .line 113
    invoke-virtual {v10, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Ljava/lang/Integer;

    .line 118
    .line 119
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    int-to-long v10, v0

    .line 124
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->G1:Lcom/google/android/gms/internal/ads/r7;

    .line 125
    .line 126
    iget-object v5, v5, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 127
    .line 128
    invoke-virtual {v5, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    check-cast v0, Ljava/lang/Boolean;

    .line 133
    .line 134
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 135
    .line 136
    .line 137
    move-result v20

    .line 138
    const-wide/16 v21, -0x1

    .line 139
    .line 140
    move-wide/from16 v12, v21

    .line 141
    .line 142
    :goto_1
    monitor-enter p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 143
    :try_start_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 144
    .line 145
    .line 146
    move-result-wide v14

    .line 147
    sub-long v14, v14, v18

    .line 148
    .line 149
    cmp-long v0, v14, v8

    .line 150
    .line 151
    if-gtz v0, :cond_f

    .line 152
    .line 153
    iget-boolean v0, v1, Lcom/google/android/gms/internal/ads/ue;->p:Z

    .line 154
    .line 155
    if-nez v0, :cond_e

    .line 156
    .line 157
    iget-boolean v0, v1, Lcom/google/android/gms/internal/ads/ue;->q:Z

    .line 158
    .line 159
    const/16 v23, 0x1

    .line 160
    .line 161
    if-eqz v0, :cond_2

    .line 162
    .line 163
    monitor-exit p0

    .line 164
    return v23

    .line 165
    :cond_2
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/ue;->n:Lcom/google/android/gms/internal/ads/Be;

    .line 166
    .line 167
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/Be;->q:Lcom/google/android/gms/internal/ads/BD;

    .line 168
    .line 169
    if-eqz v0, :cond_3

    .line 170
    .line 171
    const/4 v5, 0x1

    .line 172
    goto :goto_2

    .line 173
    :cond_3
    const/4 v5, 0x0

    .line 174
    :goto_2
    if-eqz v5, :cond_d

    .line 175
    .line 176
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/BD;->m1()J

    .line 177
    .line 178
    .line 179
    move-result-wide v14

    .line 180
    const-wide/16 v24, 0x0

    .line 181
    .line 182
    cmp-long v0, v14, v24

    .line 183
    .line 184
    if-lez v0, :cond_c

    .line 185
    .line 186
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/ue;->n:Lcom/google/android/gms/internal/ads/Be;

    .line 187
    .line 188
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/Be;->q:Lcom/google/android/gms/internal/ads/BD;

    .line 189
    .line 190
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/BD;->k1()J

    .line 191
    .line 192
    .line 193
    move-result-wide v26

    .line 194
    cmp-long v0, v26, v12

    .line 195
    .line 196
    if-eqz v0, :cond_9

    .line 197
    .line 198
    cmp-long v0, v26, v24

    .line 199
    .line 200
    if-lez v0, :cond_4

    .line 201
    .line 202
    move-wide v12, v6

    .line 203
    move-wide v6, v14

    .line 204
    const/4 v14, 0x1

    .line 205
    goto :goto_3

    .line 206
    :cond_4
    move-wide v12, v6

    .line 207
    move-wide v6, v14

    .line 208
    const/4 v14, 0x0

    .line 209
    :goto_3
    if-eqz v20, :cond_6

    .line 210
    .line 211
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/ue;->n:Lcom/google/android/gms/internal/ads/Be;

    .line 212
    .line 213
    iget-object v5, v0, Lcom/google/android/gms/internal/ads/Be;->C:Lcom/google/android/gms/internal/ads/ye;

    .line 214
    .line 215
    if-eqz v5, :cond_5

    .line 216
    .line 217
    iget-object v5, v0, Lcom/google/android/gms/internal/ads/Be;->C:Lcom/google/android/gms/internal/ads/ye;

    .line 218
    .line 219
    iget-boolean v5, v5, Lcom/google/android/gms/internal/ads/ye;->y:Z

    .line 220
    .line 221
    if-eqz v5, :cond_5

    .line 222
    .line 223
    move-wide/from16 v4, v24

    .line 224
    .line 225
    goto :goto_4

    .line 226
    :cond_5
    iget v0, v0, Lcom/google/android/gms/internal/ads/Be;->u:I

    .line 227
    .line 228
    int-to-long v4, v0

    .line 229
    goto :goto_4

    .line 230
    :cond_6
    move-wide/from16 v4, v21

    .line 231
    .line 232
    :goto_4
    if-eqz v20, :cond_7

    .line 233
    .line 234
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/ue;->n:Lcom/google/android/gms/internal/ads/Be;

    .line 235
    .line 236
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Be;->s()J

    .line 237
    .line 238
    .line 239
    move-result-wide v28

    .line 240
    goto :goto_5

    .line 241
    :cond_7
    move-wide/from16 v28, v21

    .line 242
    .line 243
    :goto_5
    if-eqz v20, :cond_8

    .line 244
    .line 245
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/ue;->n:Lcom/google/android/gms/internal/ads/Be;

    .line 246
    .line 247
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Be;->o()J

    .line 248
    .line 249
    .line 250
    move-result-wide v30
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 251
    goto :goto_6

    .line 252
    :cond_8
    move-wide/from16 v30, v21

    .line 253
    .line 254
    :goto_6
    :try_start_2
    sget-object v0, Lcom/google/android/gms/internal/ads/Be;->E:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 255
    .line 256
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 257
    .line 258
    .line 259
    move-result v0

    .line 260
    sget-object v16, Lcom/google/android/gms/internal/ads/Be;->F:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 261
    .line 262
    invoke-virtual/range {v16 .. v16}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 263
    .line 264
    .line 265
    move-result v16

    .line 266
    move/from16 p2, v0

    .line 267
    .line 268
    sget-object v0, LE1/f;->b:Lcom/google/android/gms/internal/ads/Xs;

    .line 269
    .line 270
    move-object/from16 v32, v0

    .line 271
    .line 272
    new-instance v0, Lcom/google/android/gms/internal/ads/le;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 273
    .line 274
    move/from16 v15, p2

    .line 275
    .line 276
    move-wide/from16 v35, v8

    .line 277
    .line 278
    move-wide/from16 v33, v12

    .line 279
    .line 280
    move-wide/from16 v12, v30

    .line 281
    .line 282
    move-object/from16 v37, v32

    .line 283
    .line 284
    move-wide v8, v4

    .line 285
    move-wide/from16 v4, v26

    .line 286
    .line 287
    const/16 v26, 0x0

    .line 288
    .line 289
    move-wide/from16 v38, v28

    .line 290
    .line 291
    move-wide/from16 v27, v10

    .line 292
    .line 293
    move-wide/from16 v10, v38

    .line 294
    .line 295
    :try_start_3
    invoke-direct/range {v0 .. v16}, Lcom/google/android/gms/internal/ads/le;-><init>(Lcom/google/android/gms/internal/ads/pe;Ljava/lang/String;Ljava/lang/String;JJJJJZII)V

    .line 296
    .line 297
    .line 298
    move-object/from16 v1, v37

    .line 299
    .line 300
    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 301
    .line 302
    .line 303
    move-wide v12, v4

    .line 304
    goto :goto_7

    .line 305
    :catchall_0
    move-exception v0

    .line 306
    const/16 v26, 0x0

    .line 307
    .line 308
    goto :goto_8

    .line 309
    :cond_9
    move-wide/from16 v33, v6

    .line 310
    .line 311
    move-wide/from16 v35, v8

    .line 312
    .line 313
    move-wide v6, v14

    .line 314
    move-wide/from16 v4, v26

    .line 315
    .line 316
    const/16 v26, 0x0

    .line 317
    .line 318
    move-wide/from16 v27, v10

    .line 319
    .line 320
    :goto_7
    cmp-long v0, v4, v6

    .line 321
    .line 322
    if-ltz v0, :cond_a

    .line 323
    .line 324
    sget-object v8, LE1/f;->b:Lcom/google/android/gms/internal/ads/Xs;

    .line 325
    .line 326
    new-instance v0, Lcom/google/android/gms/internal/ads/oe;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 327
    .line 328
    move-object/from16 v1, p0

    .line 329
    .line 330
    move-object/from16 v2, p1

    .line 331
    .line 332
    move-wide v4, v6

    .line 333
    :try_start_4
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/oe;-><init>(Lcom/google/android/gms/internal/ads/pe;Ljava/lang/String;Ljava/lang/String;J)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {v8, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 337
    .line 338
    .line 339
    monitor-exit p0

    .line 340
    return v23

    .line 341
    :catchall_1
    move-exception v0

    .line 342
    goto/16 :goto_a

    .line 343
    .line 344
    :catchall_2
    move-exception v0

    .line 345
    :goto_8
    move-object/from16 v1, p0

    .line 346
    .line 347
    move-object/from16 v2, p1

    .line 348
    .line 349
    goto/16 :goto_a

    .line 350
    .line 351
    :cond_a
    move-object/from16 v1, p0

    .line 352
    .line 353
    move-object/from16 v2, p1

    .line 354
    .line 355
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/ue;->n:Lcom/google/android/gms/internal/ads/Be;

    .line 356
    .line 357
    iget v0, v0, Lcom/google/android/gms/internal/ads/Be;->u:I

    .line 358
    .line 359
    int-to-long v6, v0

    .line 360
    cmp-long v0, v6, v27

    .line 361
    .line 362
    if-ltz v0, :cond_b

    .line 363
    .line 364
    cmp-long v0, v4, v24

    .line 365
    .line 366
    if-lez v0, :cond_b

    .line 367
    .line 368
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 369
    return v23

    .line 370
    :cond_b
    move-wide/from16 v4, v33

    .line 371
    .line 372
    goto :goto_9

    .line 373
    :catchall_3
    move-exception v0

    .line 374
    const/16 v26, 0x0

    .line 375
    .line 376
    goto :goto_a

    .line 377
    :cond_c
    move-wide/from16 v35, v8

    .line 378
    .line 379
    move-wide/from16 v27, v10

    .line 380
    .line 381
    const/16 v26, 0x0

    .line 382
    .line 383
    move-wide v4, v6

    .line 384
    :goto_9
    :try_start_5
    invoke-virtual {v1, v4, v5}, Ljava/lang/Object;->wait(J)V
    :try_end_5
    .catch Ljava/lang/InterruptedException; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 385
    .line 386
    .line 387
    :try_start_6
    monitor-exit p0

    .line 388
    move-wide v6, v4

    .line 389
    move-wide/from16 v10, v27

    .line 390
    .line 391
    move-wide/from16 v8, v35

    .line 392
    .line 393
    const/4 v4, 0x0

    .line 394
    goto/16 :goto_1

    .line 395
    .line 396
    :catch_1
    const-string v17, "interrupted"

    .line 397
    .line 398
    new-instance v0, Ljava/io/IOException;

    .line 399
    .line 400
    const-string v4, "Wait interrupted."

    .line 401
    .line 402
    invoke-direct {v0, v4}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 403
    .line 404
    .line 405
    throw v0

    .line 406
    :cond_d
    const/16 v26, 0x0

    .line 407
    .line 408
    const-string v17, "exoPlayerReleased"

    .line 409
    .line 410
    new-instance v0, Ljava/io/IOException;

    .line 411
    .line 412
    const-string v4, "ExoPlayer was released during preloading."

    .line 413
    .line 414
    invoke-direct {v0, v4}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 415
    .line 416
    .line 417
    throw v0

    .line 418
    :cond_e
    const/16 v26, 0x0

    .line 419
    .line 420
    const-string v17, "externalAbort"

    .line 421
    .line 422
    new-instance v0, Ljava/io/IOException;

    .line 423
    .line 424
    const-string v4, "Abort requested before buffering finished. "

    .line 425
    .line 426
    invoke-direct {v0, v4}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 427
    .line 428
    .line 429
    throw v0

    .line 430
    :cond_f
    move-wide/from16 v35, v8

    .line 431
    .line 432
    const/16 v26, 0x0

    .line 433
    .line 434
    const-string v17, "downloadTimeout"

    .line 435
    .line 436
    new-instance v0, Ljava/io/IOException;

    .line 437
    .line 438
    new-instance v4, Ljava/lang/StringBuilder;

    .line 439
    .line 440
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 441
    .line 442
    .line 443
    const-string v5, "Timeout reached. Limit: "

    .line 444
    .line 445
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 446
    .line 447
    .line 448
    move-wide/from16 v8, v35

    .line 449
    .line 450
    invoke-virtual {v4, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 451
    .line 452
    .line 453
    const-string v5, " ms"

    .line 454
    .line 455
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 456
    .line 457
    .line 458
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    move-result-object v4

    .line 462
    invoke-direct {v0, v4}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 463
    .line 464
    .line 465
    throw v0

    .line 466
    :goto_a
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 467
    :try_start_7
    throw v0
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_2

    .line 468
    :catch_2
    move-exception v0

    .line 469
    :goto_b
    move-object/from16 v4, v17

    .line 470
    .line 471
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object v5

    .line 475
    new-instance v6, Ljava/lang/StringBuilder;

    .line 476
    .line 477
    const-string v7, "Failed to preload url "

    .line 478
    .line 479
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 480
    .line 481
    .line 482
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 483
    .line 484
    .line 485
    const-string v7, " Exception: "

    .line 486
    .line 487
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 488
    .line 489
    .line 490
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 491
    .line 492
    .line 493
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 494
    .line 495
    .line 496
    move-result-object v5

    .line 497
    invoke-static {v5}, LE1/k;->h(Ljava/lang/String;)V

    .line 498
    .line 499
    .line 500
    const-string v5, "VideoStreamExoPlayerCache.preload"

    .line 501
    .line 502
    sget-object v6, LA1/r;->A:LA1/r;

    .line 503
    .line 504
    iget-object v6, v6, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 505
    .line 506
    invoke-virtual {v6, v5, v0}, Lcom/google/android/gms/internal/ads/wd;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 507
    .line 508
    .line 509
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/ue;->g()V

    .line 510
    .line 511
    .line 512
    invoke-static {v4, v0}, Lcom/google/android/gms/internal/ads/ue;->u(Ljava/lang/String;Ljava/lang/Exception;)Ljava/lang/String;

    .line 513
    .line 514
    .line 515
    move-result-object v0

    .line 516
    invoke-virtual {v1, v2, v3, v4, v0}, Lcom/google/android/gms/internal/ads/pe;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 517
    .line 518
    .line 519
    return v26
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
.end method

.method public final s(Ljava/lang/String;[Ljava/lang/String;Lcom/google/android/gms/internal/ads/ie;)Z
    .locals 4

    .line 1
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ue;->o:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p3, p0, Lcom/google/android/gms/internal/ads/ue;->r:Lcom/google/android/gms/internal/ads/ie;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/ue;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    const/4 v0, 0x0

    .line 10
    :try_start_0
    array-length v1, p2

    .line 11
    new-array v1, v1, [Landroid/net/Uri;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    array-length v3, p2

    .line 15
    if-ge v2, v3, :cond_0

    .line 16
    .line 17
    aget-object v3, p2, v2

    .line 18
    .line 19
    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    aput-object v3, v1, v2

    .line 24
    .line 25
    add-int/lit8 v2, v2, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catch_0
    move-exception p2

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/ue;->n:Lcom/google/android/gms/internal/ads/Be;

    .line 31
    .line 32
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {p2, v1, v2, v0}, Lcom/google/android/gms/internal/ads/Be;->p([Landroid/net/Uri;Ljava/nio/ByteBuffer;Z)V

    .line 40
    .line 41
    .line 42
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/pe;->m:Ljava/lang/ref/WeakReference;

    .line 43
    .line 44
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    check-cast p2, Lcom/google/android/gms/internal/ads/Ie;

    .line 49
    .line 50
    if-eqz p2, :cond_1

    .line 51
    .line 52
    invoke-interface {p2, p3, p0}, Lcom/google/android/gms/internal/ads/Ie;->y0(Ljava/lang/String;Lcom/google/android/gms/internal/ads/pe;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    sget-object p2, LA1/r;->A:LA1/r;

    .line 56
    .line 57
    iget-object p2, p2, LA1/r;->j:La2/a;

    .line 58
    .line 59
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 63
    .line 64
    .line 65
    move-result-wide v1

    .line 66
    iput-wide v1, p0, Lcom/google/android/gms/internal/ads/ue;->s:J

    .line 67
    .line 68
    const-wide/16 v1, -0x1

    .line 69
    .line 70
    iput-wide v1, p0, Lcom/google/android/gms/internal/ads/ue;->t:J

    .line 71
    .line 72
    sget-object p2, Lcom/google/android/gms/ads/internal/util/J;->l:Lcom/google/android/gms/ads/internal/util/F;

    .line 73
    .line 74
    new-instance v1, Lcom/google/android/gms/internal/ads/G4;

    .line 75
    .line 76
    const/16 v2, 0xd

    .line 77
    .line 78
    invoke-direct {v1, v2, p0}, Lcom/google/android/gms/internal/ads/G4;-><init>(ILjava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    const-wide/16 v2, 0x0

    .line 82
    .line 83
    invoke-virtual {p2, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 84
    .line 85
    .line 86
    const/4 p1, 0x1

    .line 87
    return p1

    .line 88
    :goto_1
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    new-instance v2, Ljava/lang/StringBuilder;

    .line 93
    .line 94
    const-string v3, "Failed to preload url "

    .line 95
    .line 96
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    const-string v3, " Exception: "

    .line 103
    .line 104
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-static {v1}, LE1/k;->h(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    sget-object v1, LA1/r;->A:LA1/r;

    .line 118
    .line 119
    iget-object v1, v1, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 120
    .line 121
    const-string v2, "VideoStreamExoPlayerCache.preload"

    .line 122
    .line 123
    invoke-virtual {v1, v2, p2}, Lcom/google/android/gms/internal/ads/wd;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/ue;->g()V

    .line 127
    .line 128
    .line 129
    const-string v1, "error"

    .line 130
    .line 131
    invoke-static {v1, p2}, Lcom/google/android/gms/internal/ads/ue;->u(Ljava/lang/String;Ljava/lang/Exception;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    invoke-virtual {p0, p1, p3, v1, p2}, Lcom/google/android/gms/internal/ads/pe;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    return v0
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
