.class public final LY4/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld5/u;
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public final k:Ld5/k;

.field public l:Z

.field public final synthetic m:LY4/g;


# direct methods
.method public constructor <init>(LY4/g;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY4/b;->m:LY4/g;

    .line 5
    .line 6
    new-instance v0, Ld5/k;

    .line 7
    .line 8
    iget-object p1, p1, LY4/g;->d:Ld5/p;

    .line 9
    .line 10
    iget-object p1, p1, Ld5/p;->l:Ld5/u;

    .line 11
    .line 12
    invoke-interface {p1}, Ld5/u;->b()Ld5/x;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-direct {v0, p1}, Ld5/k;-><init>(Ld5/x;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, LY4/b;->k:Ld5/k;

    .line 20
    .line 21
    return-void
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
.method public final b()Ld5/x;
    .locals 1

    .line 1
    iget-object v0, p0, LY4/b;->k:Ld5/k;

    .line 2
    .line 3
    return-object v0
    .line 4
    .line 5
    .line 6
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

.method public final declared-synchronized close()V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, LY4/b;->l:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    :try_start_1
    iput-boolean v0, p0, LY4/b;->l:Z

    .line 10
    .line 11
    iget-object v0, p0, LY4/b;->m:LY4/g;

    .line 12
    .line 13
    iget-object v0, v0, LY4/g;->d:Ld5/p;

    .line 14
    .line 15
    const-string v1, "0\r\n\r\n"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ld5/p;->s(Ljava/lang/String;)Ld5/g;

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, LY4/b;->m:LY4/g;

    .line 21
    .line 22
    iget-object v1, p0, LY4/b;->k:Ld5/k;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    iget-object v0, v1, Ld5/k;->e:Ld5/x;

    .line 28
    .line 29
    sget-object v2, Ld5/x;->d:Ld5/w;

    .line 30
    .line 31
    iput-object v2, v1, Ld5/k;->e:Ld5/x;

    .line 32
    .line 33
    invoke-virtual {v0}, Ld5/x;->a()Ld5/x;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ld5/x;->b()Ld5/x;

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, LY4/b;->m:LY4/g;

    .line 40
    .line 41
    const/4 v1, 0x3

    .line 42
    iput v1, v0, LY4/g;->e:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    .line 44
    monitor-exit p0

    .line 45
    return-void

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 48
    throw v0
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

.method public final declared-synchronized flush()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, LY4/b;->l:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    iget-object v0, p0, LY4/b;->m:LY4/g;

    .line 9
    .line 10
    iget-object v0, v0, LY4/g;->d:Ld5/p;

    .line 11
    .line 12
    invoke-virtual {v0}, Ld5/p;->flush()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    .line 14
    .line 15
    monitor-exit p0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 19
    throw v0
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

.method public final t(Ld5/f;J)V
    .locals 4

    .line 1
    iget-boolean v0, p0, LY4/b;->l:Z

    .line 2
    .line 3
    const-string v1, "closed"

    .line 4
    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    cmp-long v0, p2, v2

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, LY4/b;->m:LY4/g;

    .line 15
    .line 16
    iget-object v2, v0, LY4/g;->d:Ld5/p;

    .line 17
    .line 18
    iget-boolean v3, v2, Ld5/p;->m:Z

    .line 19
    .line 20
    if-nez v3, :cond_1

    .line 21
    .line 22
    iget-object v1, v2, Ld5/p;->k:Ld5/f;

    .line 23
    .line 24
    invoke-virtual {v1, p2, p3}, Ld5/f;->Q(J)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2}, Ld5/p;->a()Ld5/g;

    .line 28
    .line 29
    .line 30
    iget-object v0, v0, LY4/g;->d:Ld5/p;

    .line 31
    .line 32
    const-string v1, "\r\n"

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ld5/p;->s(Ljava/lang/String;)Ld5/g;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, p1, p2, p3}, Ld5/p;->t(Ld5/f;J)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ld5/p;->s(Ljava/lang/String;)Ld5/g;

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1

    .line 50
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p1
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
