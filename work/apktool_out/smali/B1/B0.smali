.class public final LB1/B0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;

.field public g:[Ljava/lang/Object;

.field public h:Ljava/lang/Object;

.field public i:Ljava/lang/Object;

.field public j:Ljava/io/Serializable;

.field public final k:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LP3/h;Lcom/google/android/gms/internal/ads/lo;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/ads/O4;

    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/ads/O4;-><init>(Landroid/os/Handler;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    invoke-direct {v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    iput-object v1, p0, LB1/B0;->a:Ljava/lang/Object;

    new-instance v1, Ljava/util/HashSet;

    .line 3
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    iput-object v1, p0, LB1/B0;->b:Ljava/lang/Object;

    .line 4
    new-instance v1, Ljava/util/concurrent/PriorityBlockingQueue;

    invoke-direct {v1}, Ljava/util/concurrent/PriorityBlockingQueue;-><init>()V

    iput-object v1, p0, LB1/B0;->c:Ljava/lang/Object;

    new-instance v1, Ljava/util/concurrent/PriorityBlockingQueue;

    .line 5
    invoke-direct {v1}, Ljava/util/concurrent/PriorityBlockingQueue;-><init>()V

    iput-object v1, p0, LB1/B0;->d:Ljava/lang/Object;

    new-instance v1, Ljava/util/ArrayList;

    .line 6
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, LB1/B0;->i:Ljava/lang/Object;

    new-instance v1, Ljava/util/ArrayList;

    .line 7
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, LB1/B0;->j:Ljava/io/Serializable;

    iput-object p1, p0, LB1/B0;->e:Ljava/lang/Object;

    iput-object p2, p0, LB1/B0;->f:Ljava/lang/Object;

    const/4 p1, 0x4

    new-array p1, p1, [Lcom/google/android/gms/internal/ads/E3;

    iput-object p1, p0, LB1/B0;->g:[Ljava/lang/Object;

    iput-object v0, p0, LB1/B0;->k:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lu1/h;)V
    .locals 3

    .line 8
    sget-object v0, LB1/X0;->k:LB1/X0;

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Lcom/google/android/gms/internal/ads/ya;

    invoke-direct {v1}, Lcom/google/android/gms/internal/ads/ya;-><init>()V

    iput-object v1, p0, LB1/B0;->a:Ljava/lang/Object;

    new-instance v1, Lm2/h;

    const/16 v2, 0x1d

    invoke-direct {v1, v2}, Lm2/h;-><init>(I)V

    iput-object v1, p0, LB1/B0;->c:Ljava/lang/Object;

    new-instance v1, LB1/z0;

    invoke-direct {v1, p0}, LB1/z0;-><init>(LB1/B0;)V

    iput-object v1, p0, LB1/B0;->d:Ljava/lang/Object;

    iput-object p1, p0, LB1/B0;->k:Ljava/lang/Object;

    iput-object v0, p0, LB1/B0;->b:Ljava/lang/Object;

    const/4 p1, 0x0

    iput-object p1, p0, LB1/B0;->i:Ljava/lang/Object;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    .line 10
    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    return-void
.end method

.method public static a(Landroid/content/Context;[Lu1/e;)LB1/Y0;
    .locals 21

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    :goto_0
    if-ge v3, v1, :cond_1

    .line 7
    .line 8
    aget-object v4, v0, v3

    .line 9
    .line 10
    sget-object v5, Lu1/e;->j:Lu1/e;

    .line 11
    .line 12
    invoke-virtual {v4, v5}, Lu1/e;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    new-instance v5, LB1/Y0;

    .line 19
    .line 20
    const/16 v17, 0x0

    .line 21
    .line 22
    const/16 v18, 0x0

    .line 23
    .line 24
    const-string v6, "invalid"

    .line 25
    .line 26
    const/4 v7, 0x0

    .line 27
    const/4 v8, 0x0

    .line 28
    const/4 v9, 0x0

    .line 29
    const/4 v10, 0x0

    .line 30
    const/4 v11, 0x0

    .line 31
    const/4 v12, 0x0

    .line 32
    const/4 v13, 0x0

    .line 33
    const/4 v14, 0x0

    .line 34
    const/4 v15, 0x0

    .line 35
    const/16 v16, 0x1

    .line 36
    .line 37
    const/16 v19, 0x0

    .line 38
    .line 39
    const/16 v20, 0x0

    .line 40
    .line 41
    invoke-direct/range {v5 .. v20}, LB1/Y0;-><init>(Ljava/lang/String;IIZII[LB1/Y0;ZZZZZZZZ)V

    .line 42
    .line 43
    .line 44
    return-object v5

    .line 45
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    new-instance v1, LB1/Y0;

    .line 49
    .line 50
    move-object/from16 v3, p0

    .line 51
    .line 52
    invoke-direct {v1, v3, v0}, LB1/Y0;-><init>(Landroid/content/Context;[Lu1/e;)V

    .line 53
    .line 54
    .line 55
    iput-boolean v2, v1, LB1/Y0;->t:Z

    .line 56
    .line 57
    return-object v1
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
.method public b(Lcom/google/android/gms/internal/ads/I3;)V
    .locals 2

    .line 1
    iput-object p0, p1, Lcom/google/android/gms/internal/ads/I3;->r:LB1/B0;

    .line 2
    .line 3
    iget-object v0, p0, LB1/B0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Ljava/util/HashSet;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, LB1/B0;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Ljava/util/HashSet;

    .line 11
    .line 12
    invoke-virtual {v1, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    iget-object v0, p0, LB1/B0;->a:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p1, Lcom/google/android/gms/internal/ads/I3;->q:Ljava/lang/Integer;

    .line 29
    .line 30
    const-string v0, "add-to-queue"

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Lcom/google/android/gms/internal/ads/I3;->d(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, LB1/B0;->c()V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, LB1/B0;->c:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, Ljava/util/concurrent/PriorityBlockingQueue;

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Ljava/util/concurrent/PriorityBlockingQueue;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    throw p1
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

.method public c()V
    .locals 3

    .line 1
    iget-object v0, p0, LB1/B0;->j:Ljava/io/Serializable;

    .line 2
    .line 3
    check-cast v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, p0, LB1/B0;->j:Ljava/io/Serializable;

    .line 7
    .line 8
    check-cast v1, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-nez v2, :cond_0

    .line 19
    .line 20
    monitor-exit v0

    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-nez v1, :cond_1

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    throw v1

    .line 32
    :cond_1
    new-instance v1, Ljava/lang/ClassCastException;

    .line 33
    .line 34
    invoke-direct {v1}, Ljava/lang/ClassCastException;-><init>()V

    .line 35
    .line 36
    .line 37
    throw v1

    .line 38
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    throw v1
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
.end method

.method public d()V
    .locals 7

    .line 1
    iget-object v0, p0, LB1/B0;->h:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/google/android/gms/internal/ads/y3;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iput-boolean v1, v0, Lcom/google/android/gms/internal/ads/y3;->n:Z

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, LB1/B0;->g:[Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, [Lcom/google/android/gms/internal/ads/E3;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    :goto_0
    const/4 v4, 0x4

    .line 20
    if-ge v3, v4, :cond_2

    .line 21
    .line 22
    aget-object v4, v0, v3

    .line 23
    .line 24
    if-eqz v4, :cond_1

    .line 25
    .line 26
    iput-boolean v1, v4, Lcom/google/android/gms/internal/ads/E3;->n:Z

    .line 27
    .line 28
    invoke-virtual {v4}, Ljava/lang/Thread;->interrupt()V

    .line 29
    .line 30
    .line 31
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    iget-object v0, p0, LB1/B0;->c:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v0, Ljava/util/concurrent/PriorityBlockingQueue;

    .line 37
    .line 38
    iget-object v1, p0, LB1/B0;->d:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v1, Ljava/util/concurrent/PriorityBlockingQueue;

    .line 41
    .line 42
    iget-object v3, p0, LB1/B0;->e:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v3, LP3/h;

    .line 45
    .line 46
    iget-object v5, p0, LB1/B0;->k:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v5, Lcom/google/android/gms/internal/ads/O4;

    .line 49
    .line 50
    new-instance v6, Lcom/google/android/gms/internal/ads/y3;

    .line 51
    .line 52
    invoke-direct {v6, v0, v1, v3, v5}, Lcom/google/android/gms/internal/ads/y3;-><init>(Ljava/util/concurrent/PriorityBlockingQueue;Ljava/util/concurrent/PriorityBlockingQueue;LP3/h;Lcom/google/android/gms/internal/ads/O4;)V

    .line 53
    .line 54
    .line 55
    iput-object v6, p0, LB1/B0;->h:Ljava/lang/Object;

    .line 56
    .line 57
    invoke-virtual {v6}, Ljava/lang/Thread;->start()V

    .line 58
    .line 59
    .line 60
    :goto_1
    if-ge v2, v4, :cond_3

    .line 61
    .line 62
    iget-object v0, p0, LB1/B0;->d:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v0, Ljava/util/concurrent/PriorityBlockingQueue;

    .line 65
    .line 66
    iget-object v1, p0, LB1/B0;->f:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v1, Lcom/google/android/gms/internal/ads/lo;

    .line 69
    .line 70
    iget-object v3, p0, LB1/B0;->e:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v3, LP3/h;

    .line 73
    .line 74
    iget-object v5, p0, LB1/B0;->k:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v5, Lcom/google/android/gms/internal/ads/O4;

    .line 77
    .line 78
    new-instance v6, Lcom/google/android/gms/internal/ads/E3;

    .line 79
    .line 80
    invoke-direct {v6, v0, v1, v3, v5}, Lcom/google/android/gms/internal/ads/E3;-><init>(Ljava/util/concurrent/PriorityBlockingQueue;Lcom/google/android/gms/internal/ads/lo;LP3/h;Lcom/google/android/gms/internal/ads/O4;)V

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, LB1/B0;->g:[Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v0, [Lcom/google/android/gms/internal/ads/E3;

    .line 86
    .line 87
    aput-object v6, v0, v2

    .line 88
    .line 89
    invoke-virtual {v6}, Ljava/lang/Thread;->start()V

    .line 90
    .line 91
    .line 92
    add-int/lit8 v2, v2, 0x1

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_3
    return-void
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

.method public e(LB1/y0;)V
    .locals 12

    .line 1
    const-string v1, "#007 Could not call remote method."

    .line 2
    .line 3
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 4
    .line 5
    .line 6
    move-result-wide v2

    .line 7
    iget-object v0, p0, LB1/B0;->i:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, LB1/J;
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    iget-object v4, p0, LB1/B0;->k:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v4, Lu1/h;

    .line 14
    .line 15
    if-nez v0, :cond_6

    .line 16
    .line 17
    :try_start_1
    iget-object v0, p0, LB1/B0;->g:[Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, [Lu1/e;

    .line 20
    .line 21
    if-eqz v0, :cond_5

    .line 22
    .line 23
    iget-object v0, p0, LB1/B0;->j:Ljava/io/Serializable;

    .line 24
    .line 25
    check-cast v0, Ljava/lang/String;

    .line 26
    .line 27
    if-eqz v0, :cond_5

    .line 28
    .line 29
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    iget-object v0, p0, LB1/B0;->g:[Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, [Lu1/e;

    .line 36
    .line 37
    invoke-static {v7, v0}, LB1/B0;->a(Landroid/content/Context;[Lu1/e;)LB1/Y0;

    .line 38
    .line 39
    .line 40
    move-result-object v8

    .line 41
    const-string v0, "search_v2"

    .line 42
    .line 43
    iget-object v5, v8, LB1/Y0;->k:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    const/4 v11, 0x0

    .line 50
    if-eqz v0, :cond_0

    .line 51
    .line 52
    sget-object v0, LB1/p;->f:LB1/p;

    .line 53
    .line 54
    iget-object v0, v0, LB1/p;->b:LB1/n;

    .line 55
    .line 56
    iget-object v5, p0, LB1/B0;->j:Ljava/io/Serializable;

    .line 57
    .line 58
    check-cast v5, Ljava/lang/String;

    .line 59
    .line 60
    new-instance v6, LB1/h;

    .line 61
    .line 62
    invoke-direct {v6, v0, v7, v8, v5}, LB1/h;-><init>(LB1/n;Landroid/content/Context;LB1/Y0;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v6, v7, v11}, LB1/o;->d(Landroid/content/Context;Z)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, LB1/J;

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :catch_0
    move-exception v0

    .line 73
    move-object p1, v0

    .line 74
    goto/16 :goto_3

    .line 75
    .line 76
    :cond_0
    sget-object v0, LB1/p;->f:LB1/p;

    .line 77
    .line 78
    iget-object v6, v0, LB1/p;->b:LB1/n;

    .line 79
    .line 80
    iget-object v0, p0, LB1/B0;->j:Ljava/io/Serializable;

    .line 81
    .line 82
    move-object v9, v0

    .line 83
    check-cast v9, Ljava/lang/String;

    .line 84
    .line 85
    iget-object v0, p0, LB1/B0;->a:Ljava/lang/Object;

    .line 86
    .line 87
    move-object v10, v0

    .line 88
    check-cast v10, Lcom/google/android/gms/internal/ads/ya;

    .line 89
    .line 90
    new-instance v5, LB1/f;

    .line 91
    .line 92
    invoke-direct/range {v5 .. v10}, LB1/f;-><init>(LB1/n;Landroid/content/Context;LB1/Y0;Ljava/lang/String;Lcom/google/android/gms/internal/ads/Aa;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v5, v7, v11}, LB1/o;->d(Landroid/content/Context;Z)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    check-cast v0, LB1/J;

    .line 100
    .line 101
    :goto_0
    iput-object v0, p0, LB1/B0;->i:Ljava/lang/Object;

    .line 102
    .line 103
    new-instance v5, LB1/T0;

    .line 104
    .line 105
    iget-object v6, p0, LB1/B0;->d:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v6, LB1/z0;

    .line 108
    .line 109
    invoke-direct {v5, v6}, LB1/T0;-><init>(Lu1/a;)V

    .line 110
    .line 111
    .line 112
    invoke-interface {v0, v5}, LB1/J;->C1(LB1/x;)V

    .line 113
    .line 114
    .line 115
    iget-object v0, p0, LB1/B0;->e:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v0, LB1/a;

    .line 118
    .line 119
    if-eqz v0, :cond_1

    .line 120
    .line 121
    iget-object v5, p0, LB1/B0;->i:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v5, LB1/J;

    .line 124
    .line 125
    new-instance v6, LB1/q;

    .line 126
    .line 127
    invoke-direct {v6, v0}, LB1/q;-><init>(LB1/a;)V

    .line 128
    .line 129
    .line 130
    invoke-interface {v5, v6}, LB1/J;->Q1(LB1/u;)V

    .line 131
    .line 132
    .line 133
    :cond_1
    iget-object v0, p0, LB1/B0;->h:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v0, Lv1/b;

    .line 136
    .line 137
    if-eqz v0, :cond_2

    .line 138
    .line 139
    iget-object v5, p0, LB1/B0;->i:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast v5, LB1/J;

    .line 142
    .line 143
    new-instance v6, Lcom/google/android/gms/internal/ads/I5;

    .line 144
    .line 145
    invoke-direct {v6, v0}, Lcom/google/android/gms/internal/ads/I5;-><init>(Lv1/b;)V

    .line 146
    .line 147
    .line 148
    invoke-interface {v5, v6}, LB1/J;->D3(LB1/O;)V

    .line 149
    .line 150
    .line 151
    :cond_2
    iget-object v0, p0, LB1/B0;->i:Ljava/lang/Object;

    .line 152
    .line 153
    check-cast v0, LB1/J;

    .line 154
    .line 155
    new-instance v5, LB1/P0;

    .line 156
    .line 157
    invoke-direct {v5}, LB1/P0;-><init>()V

    .line 158
    .line 159
    .line 160
    invoke-interface {v0, v5}, LB1/J;->u0(LB1/m0;)V

    .line 161
    .line 162
    .line 163
    iget-object v0, p0, LB1/B0;->i:Ljava/lang/Object;

    .line 164
    .line 165
    check-cast v0, LB1/J;

    .line 166
    .line 167
    invoke-interface {v0, v11}, LB1/J;->t3(Z)V

    .line 168
    .line 169
    .line 170
    iget-object v0, p0, LB1/B0;->i:Ljava/lang/Object;

    .line 171
    .line 172
    check-cast v0, LB1/J;
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0

    .line 173
    .line 174
    if-nez v0, :cond_3

    .line 175
    .line 176
    goto :goto_2

    .line 177
    :cond_3
    :try_start_2
    invoke-interface {v0}, LB1/J;->m()Ld2/a;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    if-eqz v0, :cond_6

    .line 182
    .line 183
    sget-object v5, Lcom/google/android/gms/internal/ads/T7;->f:Lcom/google/android/gms/internal/ads/O3;

    .line 184
    .line 185
    invoke-virtual {v5}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v5

    .line 189
    check-cast v5, Ljava/lang/Boolean;

    .line 190
    .line 191
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 192
    .line 193
    .line 194
    move-result v5

    .line 195
    if-eqz v5, :cond_4

    .line 196
    .line 197
    sget-object v5, Lcom/google/android/gms/internal/ads/u7;->ia:Lcom/google/android/gms/internal/ads/r7;

    .line 198
    .line 199
    sget-object v6, LB1/r;->d:LB1/r;

    .line 200
    .line 201
    iget-object v6, v6, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 202
    .line 203
    invoke-virtual {v6, v5}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v5

    .line 207
    check-cast v5, Ljava/lang/Boolean;

    .line 208
    .line 209
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 210
    .line 211
    .line 212
    move-result v5

    .line 213
    if-eqz v5, :cond_4

    .line 214
    .line 215
    sget-object v5, LE1/f;->b:Lcom/google/android/gms/internal/ads/Xs;

    .line 216
    .line 217
    new-instance v6, LA1/d;

    .line 218
    .line 219
    const/4 v7, 0x1

    .line 220
    invoke-direct {v6, v7, p0, v0}, LA1/d;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v5, v6}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 224
    .line 225
    .line 226
    goto :goto_2

    .line 227
    :catch_1
    move-exception v0

    .line 228
    goto :goto_1

    .line 229
    :cond_4
    invoke-static {v0}, Ld2/b;->U2(Ld2/a;)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    check-cast v0, Landroid/view/View;

    .line 234
    .line 235
    invoke-virtual {v4, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_1

    .line 236
    .line 237
    .line 238
    goto :goto_2

    .line 239
    :goto_1
    :try_start_3
    invoke-static {v1, v0}, LE1/k;->i(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 240
    .line 241
    .line 242
    goto :goto_2

    .line 243
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 244
    .line 245
    const-string v0, "The ad size and ad unit ID must be set before loadAd is called."

    .line 246
    .line 247
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    throw p1

    .line 251
    :cond_6
    :goto_2
    if-eqz p1, :cond_7

    .line 252
    .line 253
    iput-wide v2, p1, LB1/y0;->j:J

    .line 254
    .line 255
    :cond_7
    iget-object v0, p0, LB1/B0;->i:Ljava/lang/Object;

    .line 256
    .line 257
    check-cast v0, LB1/J;

    .line 258
    .line 259
    if-eqz v0, :cond_8

    .line 260
    .line 261
    iget-object v2, p0, LB1/B0;->b:Ljava/lang/Object;

    .line 262
    .line 263
    check-cast v2, LB1/X0;

    .line 264
    .line 265
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 266
    .line 267
    .line 268
    move-result-object v3

    .line 269
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 270
    .line 271
    .line 272
    invoke-static {v3, p1}, LB1/X0;->a(Landroid/content/Context;LB1/y0;)LB1/V0;

    .line 273
    .line 274
    .line 275
    move-result-object p1

    .line 276
    invoke-interface {v0, p1}, LB1/J;->W2(LB1/V0;)Z

    .line 277
    .line 278
    .line 279
    return-void

    .line 280
    :cond_8
    const/4 p1, 0x0

    .line 281
    throw p1
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_0

    .line 282
    :goto_3
    invoke-static {v1, p1}, LE1/k;->i(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 283
    .line 284
    .line 285
    return-void
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
.end method

.method public f(LB1/a;)V
    .locals 2

    .line 1
    :try_start_0
    iput-object p1, p0, LB1/B0;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v0, p0, LB1/B0;->i:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LB1/J;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    new-instance v1, LB1/q;

    .line 12
    .line 13
    invoke-direct {v1, p1}, LB1/q;-><init>(LB1/a;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catch_0
    move-exception p1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const/4 v1, 0x0

    .line 20
    :goto_0
    invoke-interface {v0, v1}, LB1/J;->Q1(LB1/u;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void

    .line 24
    :goto_1
    const-string v0, "#007 Could not call remote method."

    .line 25
    .line 26
    invoke-static {v0, p1}, LE1/k;->i(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 27
    .line 28
    .line 29
    return-void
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
