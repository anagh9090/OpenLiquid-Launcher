.class public final LM0/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LK0/c;


# static fields
.field public static final synthetic o:I


# instance fields
.field public final k:Landroid/content/Context;

.field public final l:Landroid/app/job/JobScheduler;

.field public final m:LK0/m;

.field public final n:LM0/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "SystemJobScheduler"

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

.method public constructor <init>(Landroid/content/Context;LK0/m;)V
    .locals 2

    .line 1
    const-string v0, "jobscheduler"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/app/job/JobScheduler;

    .line 8
    .line 9
    new-instance v1, LM0/c;

    .line 10
    .line 11
    invoke-direct {v1, p1}, LM0/c;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, LM0/d;->k:Landroid/content/Context;

    .line 18
    .line 19
    iput-object p2, p0, LM0/d;->m:LK0/m;

    .line 20
    .line 21
    iput-object v0, p0, LM0/d;->l:Landroid/app/job/JobScheduler;

    .line 22
    .line 23
    iput-object v1, p0, LM0/d;->n:LM0/c;

    .line 24
    .line 25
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

.method public static a(Landroid/app/job/JobScheduler;I)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    :try_start_0
    invoke-virtual {p0, p1}, Landroid/app/job/JobScheduler;->cancel(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catchall_0
    move-exception p0

    .line 8
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-array v4, v1, [Ljava/lang/Object;

    .line 21
    .line 22
    aput-object p1, v4, v0

    .line 23
    .line 24
    const-string p1, "Exception while trying to cancel job (%d)"

    .line 25
    .line 26
    invoke-static {v3, p1, v4}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    new-array p1, v1, [Ljava/lang/Throwable;

    .line 30
    .line 31
    aput-object p0, p1, v0

    .line 32
    .line 33
    invoke-virtual {v2, p1}, LJ0/n;->b([Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    return-void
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

.method public static d(Landroid/content/Context;Landroid/app/job/JobScheduler;Ljava/lang/String;)Ljava/util/ArrayList;
    .locals 7

    .line 1
    invoke-static {p0, p1}, LM0/d;->e(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/ArrayList;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 p1, 0x0

    .line 6
    if-nez p0, :cond_0

    .line 7
    .line 8
    return-object p1

    .line 9
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x0

    .line 20
    :cond_1
    :goto_0
    if-ge v2, v1, :cond_3

    .line 21
    .line 22
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    add-int/lit8 v2, v2, 0x1

    .line 27
    .line 28
    check-cast v3, Landroid/app/job/JobInfo;

    .line 29
    .line 30
    const-string v4, "EXTRA_WORK_SPEC_ID"

    .line 31
    .line 32
    invoke-virtual {v3}, Landroid/app/job/JobInfo;->getExtras()Landroid/os/PersistableBundle;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    if-eqz v5, :cond_2

    .line 37
    .line 38
    :try_start_0
    invoke-virtual {v5, v4}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    if-eqz v6, :cond_2

    .line 43
    .line 44
    invoke-virtual {v5, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v4
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    goto :goto_1

    .line 49
    :catch_0
    nop

    .line 50
    :cond_2
    move-object v4, p1

    .line 51
    :goto_1
    invoke-virtual {p2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    if-eqz v4, :cond_1

    .line 56
    .line 57
    invoke-virtual {v3}, Landroid/app/job/JobInfo;->getId()I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    return-object v0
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

.method public static e(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/ArrayList;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Landroid/app/job/JobScheduler;->getAllPendingJobs()Ljava/util/List;

    .line 3
    .line 4
    .line 5
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    goto :goto_0

    .line 7
    :catchall_0
    move-exception p1

    .line 8
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/4 v2, 0x1

    .line 13
    new-array v2, v2, [Ljava/lang/Throwable;

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    aput-object p1, v2, v3

    .line 17
    .line 18
    invoke-virtual {v1, v2}, LJ0/n;->b([Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    move-object p1, v0

    .line 22
    :goto_0
    if-nez p1, :cond_0

    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 32
    .line 33
    .line 34
    new-instance v1, Landroid/content/ComponentName;

    .line 35
    .line 36
    const-class v2, Landroidx/work/impl/background/systemjob/SystemJobService;

    .line 37
    .line 38
    invoke-direct {v1, p0, v2}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 39
    .line 40
    .line 41
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    :cond_1
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_2

    .line 50
    .line 51
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Landroid/app/job/JobInfo;

    .line 56
    .line 57
    invoke-virtual {p1}, Landroid/app/job/JobInfo;->getService()Landroid/content/ComponentName;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {v1, v2}, Landroid/content/ComponentName;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_1

    .line 66
    .line 67
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_2
    return-object v0
    .line 72
    .line 73
.end method


# virtual methods
.method public final b(Ljava/lang/String;)V
    .locals 5

    .line 1
    iget-object v0, p0, LM0/d;->k:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, LM0/d;->l:Landroid/app/job/JobScheduler;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, LM0/d;->d(Landroid/content/Context;Landroid/app/job/JobScheduler;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/4 v3, 0x0

    .line 22
    :goto_0
    if-ge v3, v2, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    add-int/lit8 v3, v3, 0x1

    .line 29
    .line 30
    check-cast v4, Ljava/lang/Integer;

    .line 31
    .line 32
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    invoke-static {v1, v4}, LM0/d;->a(Landroid/app/job/JobScheduler;I)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget-object v0, p0, LM0/d;->m:LK0/m;

    .line 41
    .line 42
    iget-object v0, v0, LK0/m;->m:Landroidx/work/impl/WorkDatabase;

    .line 43
    .line 44
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->q()Lg2/e;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0, p1}, Lg2/e;->H(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    return-void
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

.method public final varargs c([LQ0/i;)V
    .locals 11

    .line 1
    iget-object v0, p0, LM0/d;->m:LK0/m;

    .line 2
    .line 3
    iget-object v1, v0, LK0/m;->m:Landroidx/work/impl/WorkDatabase;

    .line 4
    .line 5
    new-instance v2, LR0/f;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v2, v3, v1}, LR0/f;-><init>(ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    array-length v3, p1

    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    :goto_0
    if-ge v5, v3, :cond_7

    .line 15
    .line 16
    aget-object v6, p1, v5

    .line 17
    .line 18
    invoke-virtual {v1}, Ls0/m;->c()V

    .line 19
    .line 20
    .line 21
    :try_start_0
    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->t()LQ0/j;

    .line 22
    .line 23
    .line 24
    move-result-object v7

    .line 25
    iget-object v8, v6, LQ0/i;->a:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v7, v8}, LQ0/j;->h(Ljava/lang/String;)LQ0/i;

    .line 28
    .line 29
    .line 30
    move-result-object v7

    .line 31
    if-nez v7, :cond_0

    .line 32
    .line 33
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    new-array v7, v4, [Ljava/lang/Throwable;

    .line 38
    .line 39
    invoke-virtual {v6, v7}, LJ0/n;->f([Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Ls0/m;->m()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    .line 45
    :goto_1
    invoke-virtual {v1}, Ls0/m;->j()V

    .line 46
    .line 47
    .line 48
    goto/16 :goto_4

    .line 49
    .line 50
    :catchall_0
    move-exception p1

    .line 51
    goto/16 :goto_5

    .line 52
    .line 53
    :cond_0
    :try_start_1
    iget v7, v7, LQ0/i;->b:I

    .line 54
    .line 55
    const/4 v8, 0x1

    .line 56
    if-eq v7, v8, :cond_1

    .line 57
    .line 58
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    new-array v7, v4, [Ljava/lang/Throwable;

    .line 63
    .line 64
    invoke-virtual {v6, v7}, LJ0/n;->f([Ljava/lang/Throwable;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1}, Ls0/m;->m()V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_1
    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->q()Lg2/e;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    iget-object v8, v6, LQ0/i;->a:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {v7, v8}, Lg2/e;->y(Ljava/lang/String;)LQ0/d;

    .line 78
    .line 79
    .line 80
    move-result-object v7

    .line 81
    if-eqz v7, :cond_2

    .line 82
    .line 83
    iget v8, v7, LQ0/d;->b:I

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_2
    iget-object v8, v0, LK0/m;->l:LJ0/b;

    .line 87
    .line 88
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    .line 90
    .line 91
    iget-object v8, v0, LK0/m;->l:LJ0/b;

    .line 92
    .line 93
    iget v8, v8, LJ0/b;->g:I

    .line 94
    .line 95
    invoke-virtual {v2, v8}, LR0/f;->x(I)I

    .line 96
    .line 97
    .line 98
    move-result v8

    .line 99
    :goto_2
    if-nez v7, :cond_3

    .line 100
    .line 101
    new-instance v7, LQ0/d;

    .line 102
    .line 103
    iget-object v9, v6, LQ0/i;->a:Ljava/lang/String;

    .line 104
    .line 105
    invoke-direct {v7, v9, v8}, LQ0/d;-><init>(Ljava/lang/String;I)V

    .line 106
    .line 107
    .line 108
    iget-object v9, v0, LK0/m;->m:Landroidx/work/impl/WorkDatabase;

    .line 109
    .line 110
    invoke-virtual {v9}, Landroidx/work/impl/WorkDatabase;->q()Lg2/e;

    .line 111
    .line 112
    .line 113
    move-result-object v9

    .line 114
    invoke-virtual {v9, v7}, Lg2/e;->z(LQ0/d;)V

    .line 115
    .line 116
    .line 117
    :cond_3
    invoke-virtual {p0, v6, v8}, LM0/d;->g(LQ0/i;I)V

    .line 118
    .line 119
    .line 120
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 121
    .line 122
    const/16 v9, 0x17

    .line 123
    .line 124
    if-ne v7, v9, :cond_6

    .line 125
    .line 126
    iget-object v7, p0, LM0/d;->k:Landroid/content/Context;

    .line 127
    .line 128
    iget-object v9, p0, LM0/d;->l:Landroid/app/job/JobScheduler;

    .line 129
    .line 130
    iget-object v10, v6, LQ0/i;->a:Ljava/lang/String;

    .line 131
    .line 132
    invoke-static {v7, v9, v10}, LM0/d;->d(Landroid/content/Context;Landroid/app/job/JobScheduler;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 133
    .line 134
    .line 135
    move-result-object v7

    .line 136
    if-eqz v7, :cond_6

    .line 137
    .line 138
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 139
    .line 140
    .line 141
    move-result-object v8

    .line 142
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 143
    .line 144
    .line 145
    move-result v8

    .line 146
    if-ltz v8, :cond_4

    .line 147
    .line 148
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    :cond_4
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 152
    .line 153
    .line 154
    move-result v8

    .line 155
    if-nez v8, :cond_5

    .line 156
    .line 157
    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v7

    .line 161
    check-cast v7, Ljava/lang/Integer;

    .line 162
    .line 163
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 164
    .line 165
    .line 166
    move-result v7

    .line 167
    goto :goto_3

    .line 168
    :cond_5
    iget-object v7, v0, LK0/m;->l:LJ0/b;

    .line 169
    .line 170
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 171
    .line 172
    .line 173
    iget-object v7, v0, LK0/m;->l:LJ0/b;

    .line 174
    .line 175
    iget v7, v7, LJ0/b;->g:I

    .line 176
    .line 177
    invoke-virtual {v2, v7}, LR0/f;->x(I)I

    .line 178
    .line 179
    .line 180
    move-result v7

    .line 181
    :goto_3
    invoke-virtual {p0, v6, v7}, LM0/d;->g(LQ0/i;I)V

    .line 182
    .line 183
    .line 184
    :cond_6
    invoke-virtual {v1}, Ls0/m;->m()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 185
    .line 186
    .line 187
    goto/16 :goto_1

    .line 188
    .line 189
    :goto_4
    add-int/lit8 v5, v5, 0x1

    .line 190
    .line 191
    goto/16 :goto_0

    .line 192
    .line 193
    :goto_5
    invoke-virtual {v1}, Ls0/m;->j()V

    .line 194
    .line 195
    .line 196
    throw p1

    .line 197
    :cond_7
    return-void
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

.method public final f()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
    .line 3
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

.method public final g(LQ0/i;I)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    const/4 v3, 0x3

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x2

    .line 8
    const/4 v6, 0x1

    .line 9
    iget-object v7, v1, LM0/d;->l:Landroid/app/job/JobScheduler;

    .line 10
    .line 11
    iget-object v0, v1, LM0/d;->n:LM0/c;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    iget-object v8, v2, LQ0/i;->j:LJ0/c;

    .line 17
    .line 18
    new-instance v9, Landroid/os/PersistableBundle;

    .line 19
    .line 20
    invoke-direct {v9}, Landroid/os/PersistableBundle;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v10, "EXTRA_WORK_SPEC_ID"

    .line 24
    .line 25
    iget-object v11, v2, LQ0/i;->a:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v9, v10, v11}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2}, LQ0/i;->c()Z

    .line 31
    .line 32
    .line 33
    move-result v10

    .line 34
    invoke-static {v9, v10}, LM0/a;->a(Landroid/os/PersistableBundle;Z)V

    .line 35
    .line 36
    .line 37
    new-instance v10, Landroid/app/job/JobInfo$Builder;

    .line 38
    .line 39
    iget-object v0, v0, LM0/c;->a:Landroid/content/ComponentName;

    .line 40
    .line 41
    move/from16 v11, p2

    .line 42
    .line 43
    invoke-direct {v10, v11, v0}, Landroid/app/job/JobInfo$Builder;-><init>(ILandroid/content/ComponentName;)V

    .line 44
    .line 45
    .line 46
    iget-boolean v0, v8, LJ0/c;->b:Z

    .line 47
    .line 48
    invoke-virtual {v10, v0}, Landroid/app/job/JobInfo$Builder;->setRequiresCharging(Z)Landroid/app/job/JobInfo$Builder;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iget-boolean v10, v8, LJ0/c;->c:Z

    .line 53
    .line 54
    invoke-virtual {v0, v10}, Landroid/app/job/JobInfo$Builder;->setRequiresDeviceIdle(Z)Landroid/app/job/JobInfo$Builder;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0, v9}, Landroid/app/job/JobInfo$Builder;->setExtras(Landroid/os/PersistableBundle;)Landroid/app/job/JobInfo$Builder;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iget v9, v8, LJ0/c;->a:I

    .line 63
    .line 64
    sget v10, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 65
    .line 66
    const/16 v12, 0x1e

    .line 67
    .line 68
    const/16 v13, 0x18

    .line 69
    .line 70
    const/16 v14, 0x1a

    .line 71
    .line 72
    if-lt v10, v12, :cond_0

    .line 73
    .line 74
    const/4 v12, 0x6

    .line 75
    if-ne v9, v12, :cond_0

    .line 76
    .line 77
    new-instance v9, Landroid/net/NetworkRequest$Builder;

    .line 78
    .line 79
    invoke-direct {v9}, Landroid/net/NetworkRequest$Builder;-><init>()V

    .line 80
    .line 81
    .line 82
    const/16 v12, 0x19

    .line 83
    .line 84
    invoke-virtual {v9, v12}, Landroid/net/NetworkRequest$Builder;->addCapability(I)Landroid/net/NetworkRequest$Builder;

    .line 85
    .line 86
    .line 87
    move-result-object v9

    .line 88
    invoke-virtual {v9}, Landroid/net/NetworkRequest$Builder;->build()Landroid/net/NetworkRequest;

    .line 89
    .line 90
    .line 91
    move-result-object v9

    .line 92
    invoke-static {v0, v9}, LB0/t;->t(Landroid/app/job/JobInfo$Builder;Landroid/net/NetworkRequest;)V

    .line 93
    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_0
    invoke-static {v9}, Lu/f;->a(I)I

    .line 97
    .line 98
    .line 99
    move-result v9

    .line 100
    if-eqz v9, :cond_6

    .line 101
    .line 102
    if-eq v9, v6, :cond_4

    .line 103
    .line 104
    if-eq v9, v5, :cond_5

    .line 105
    .line 106
    if-eq v9, v3, :cond_2

    .line 107
    .line 108
    const/4 v12, 0x4

    .line 109
    if-eq v9, v12, :cond_1

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_1
    if-lt v10, v14, :cond_3

    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_2
    if-lt v10, v13, :cond_3

    .line 116
    .line 117
    const/4 v12, 0x3

    .line 118
    goto :goto_1

    .line 119
    :cond_3
    :goto_0
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 120
    .line 121
    .line 122
    move-result-object v9

    .line 123
    new-array v12, v4, [Ljava/lang/Throwable;

    .line 124
    .line 125
    sget v15, LM0/c;->b:I

    .line 126
    .line 127
    invoke-virtual {v9, v12}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 128
    .line 129
    .line 130
    :cond_4
    const/4 v12, 0x1

    .line 131
    goto :goto_1

    .line 132
    :cond_5
    const/4 v12, 0x2

    .line 133
    goto :goto_1

    .line 134
    :cond_6
    const/4 v12, 0x0

    .line 135
    :goto_1
    invoke-virtual {v0, v12}, Landroid/app/job/JobInfo$Builder;->setRequiredNetworkType(I)Landroid/app/job/JobInfo$Builder;

    .line 136
    .line 137
    .line 138
    :goto_2
    iget-boolean v9, v8, LJ0/c;->c:Z

    .line 139
    .line 140
    if-nez v9, :cond_8

    .line 141
    .line 142
    iget v9, v2, LQ0/i;->l:I

    .line 143
    .line 144
    if-ne v9, v5, :cond_7

    .line 145
    .line 146
    const/4 v9, 0x0

    .line 147
    :goto_3
    const/4 v12, 0x2

    .line 148
    goto :goto_4

    .line 149
    :cond_7
    const/4 v9, 0x1

    .line 150
    goto :goto_3

    .line 151
    :goto_4
    iget-wide v5, v2, LQ0/i;->m:J

    .line 152
    .line 153
    invoke-virtual {v0, v5, v6, v9}, Landroid/app/job/JobInfo$Builder;->setBackoffCriteria(JI)Landroid/app/job/JobInfo$Builder;

    .line 154
    .line 155
    .line 156
    goto :goto_5

    .line 157
    :cond_8
    const/4 v12, 0x2

    .line 158
    :goto_5
    invoke-virtual {v2}, LQ0/i;->a()J

    .line 159
    .line 160
    .line 161
    move-result-wide v5

    .line 162
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 163
    .line 164
    .line 165
    move-result-wide v16

    .line 166
    sub-long v5, v5, v16

    .line 167
    .line 168
    const-wide/16 v14, 0x0

    .line 169
    .line 170
    invoke-static {v5, v6, v14, v15}, Ljava/lang/Math;->max(JJ)J

    .line 171
    .line 172
    .line 173
    move-result-wide v5

    .line 174
    const/16 v9, 0x1c

    .line 175
    .line 176
    if-gt v10, v9, :cond_9

    .line 177
    .line 178
    invoke-virtual {v0, v5, v6}, Landroid/app/job/JobInfo$Builder;->setMinimumLatency(J)Landroid/app/job/JobInfo$Builder;

    .line 179
    .line 180
    .line 181
    goto :goto_6

    .line 182
    :cond_9
    cmp-long v9, v5, v14

    .line 183
    .line 184
    if-lez v9, :cond_a

    .line 185
    .line 186
    invoke-virtual {v0, v5, v6}, Landroid/app/job/JobInfo$Builder;->setMinimumLatency(J)Landroid/app/job/JobInfo$Builder;

    .line 187
    .line 188
    .line 189
    goto :goto_6

    .line 190
    :cond_a
    iget-boolean v5, v2, LQ0/i;->q:Z

    .line 191
    .line 192
    if-nez v5, :cond_b

    .line 193
    .line 194
    invoke-static {v0}, LB0/t;->s(Landroid/app/job/JobInfo$Builder;)V

    .line 195
    .line 196
    .line 197
    :cond_b
    :goto_6
    if-lt v10, v13, :cond_d

    .line 198
    .line 199
    iget-object v5, v8, LJ0/c;->h:LJ0/e;

    .line 200
    .line 201
    iget-object v5, v5, LJ0/e;->a:Ljava/util/HashSet;

    .line 202
    .line 203
    invoke-virtual {v5}, Ljava/util/HashSet;->size()I

    .line 204
    .line 205
    .line 206
    move-result v5

    .line 207
    if-lez v5, :cond_d

    .line 208
    .line 209
    iget-object v5, v8, LJ0/c;->h:LJ0/e;

    .line 210
    .line 211
    iget-object v5, v5, LJ0/e;->a:Ljava/util/HashSet;

    .line 212
    .line 213
    invoke-virtual {v5}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 214
    .line 215
    .line 216
    move-result-object v5

    .line 217
    :goto_7
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 218
    .line 219
    .line 220
    move-result v6

    .line 221
    if-eqz v6, :cond_c

    .line 222
    .line 223
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v6

    .line 227
    check-cast v6, LJ0/d;

    .line 228
    .line 229
    iget-boolean v9, v6, LJ0/d;->b:Z

    .line 230
    .line 231
    invoke-static {}, LB2/a;->l()V

    .line 232
    .line 233
    .line 234
    iget-object v6, v6, LJ0/d;->a:Landroid/net/Uri;

    .line 235
    .line 236
    invoke-static {v6, v9}, LB2/a;->b(Landroid/net/Uri;I)Landroid/app/job/JobInfo$TriggerContentUri;

    .line 237
    .line 238
    .line 239
    move-result-object v6

    .line 240
    invoke-static {v0, v6}, LB2/a;->n(Landroid/app/job/JobInfo$Builder;Landroid/app/job/JobInfo$TriggerContentUri;)V

    .line 241
    .line 242
    .line 243
    goto :goto_7

    .line 244
    :cond_c
    iget-wide v5, v8, LJ0/c;->f:J

    .line 245
    .line 246
    invoke-static {v0, v5, v6}, LB2/a;->m(Landroid/app/job/JobInfo$Builder;J)V

    .line 247
    .line 248
    .line 249
    iget-wide v5, v8, LJ0/c;->g:J

    .line 250
    .line 251
    invoke-static {v0, v5, v6}, LB2/a;->B(Landroid/app/job/JobInfo$Builder;J)V

    .line 252
    .line 253
    .line 254
    :cond_d
    invoke-virtual {v0, v4}, Landroid/app/job/JobInfo$Builder;->setPersisted(Z)Landroid/app/job/JobInfo$Builder;

    .line 255
    .line 256
    .line 257
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 258
    .line 259
    const/16 v9, 0x1a

    .line 260
    .line 261
    if-lt v5, v9, :cond_e

    .line 262
    .line 263
    iget-boolean v5, v8, LJ0/c;->d:Z

    .line 264
    .line 265
    invoke-static {v0, v5}, LD/l;->q(Landroid/app/job/JobInfo$Builder;Z)V

    .line 266
    .line 267
    .line 268
    iget-boolean v5, v8, LJ0/c;->e:Z

    .line 269
    .line 270
    invoke-static {v0, v5}, LD/l;->D(Landroid/app/job/JobInfo$Builder;Z)V

    .line 271
    .line 272
    .line 273
    :cond_e
    iget v5, v2, LQ0/i;->k:I

    .line 274
    .line 275
    if-lez v5, :cond_f

    .line 276
    .line 277
    const/4 v15, 0x1

    .line 278
    goto :goto_8

    .line 279
    :cond_f
    const/4 v15, 0x0

    .line 280
    :goto_8
    invoke-static {}, LK/a;->a()Z

    .line 281
    .line 282
    .line 283
    move-result v5

    .line 284
    if-eqz v5, :cond_10

    .line 285
    .line 286
    iget-boolean v5, v2, LQ0/i;->q:Z

    .line 287
    .line 288
    if-eqz v5, :cond_10

    .line 289
    .line 290
    if-nez v15, :cond_10

    .line 291
    .line 292
    invoke-static {v0}, LM0/b;->t(Landroid/app/job/JobInfo$Builder;)V

    .line 293
    .line 294
    .line 295
    :cond_10
    invoke-virtual {v0}, Landroid/app/job/JobInfo$Builder;->build()Landroid/app/job/JobInfo;

    .line 296
    .line 297
    .line 298
    move-result-object v0

    .line 299
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 300
    .line 301
    .line 302
    move-result-object v5

    .line 303
    new-array v6, v4, [Ljava/lang/Throwable;

    .line 304
    .line 305
    invoke-virtual {v5, v6}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 306
    .line 307
    .line 308
    :try_start_0
    invoke-virtual {v7, v0}, Landroid/app/job/JobScheduler;->schedule(Landroid/app/job/JobInfo;)I

    .line 309
    .line 310
    .line 311
    move-result v0

    .line 312
    if-nez v0, :cond_11

    .line 313
    .line 314
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 315
    .line 316
    .line 317
    move-result-object v0

    .line 318
    new-array v5, v4, [Ljava/lang/Throwable;

    .line 319
    .line 320
    invoke-virtual {v0, v5}, LJ0/n;->f([Ljava/lang/Throwable;)V

    .line 321
    .line 322
    .line 323
    iget-boolean v0, v2, LQ0/i;->q:Z

    .line 324
    .line 325
    if-eqz v0, :cond_11

    .line 326
    .line 327
    iget v0, v2, LQ0/i;->r:I

    .line 328
    .line 329
    const/4 v15, 0x1

    .line 330
    if-ne v0, v15, :cond_11

    .line 331
    .line 332
    iput-boolean v4, v2, LQ0/i;->q:Z

    .line 333
    .line 334
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    new-array v5, v4, [Ljava/lang/Throwable;

    .line 339
    .line 340
    invoke-virtual {v0, v5}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 341
    .line 342
    .line 343
    invoke-virtual/range {p0 .. p2}, LM0/d;->g(LQ0/i;I)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 344
    .line 345
    .line 346
    return-void

    .line 347
    :catchall_0
    move-exception v0

    .line 348
    goto :goto_9

    .line 349
    :catch_0
    move-exception v0

    .line 350
    goto :goto_a

    .line 351
    :goto_9
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 352
    .line 353
    .line 354
    move-result-object v3

    .line 355
    invoke-virtual {v2}, LQ0/i;->toString()Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    const/4 v15, 0x1

    .line 359
    new-array v2, v15, [Ljava/lang/Throwable;

    .line 360
    .line 361
    aput-object v0, v2, v4

    .line 362
    .line 363
    invoke-virtual {v3, v2}, LJ0/n;->b([Ljava/lang/Throwable;)V

    .line 364
    .line 365
    .line 366
    :cond_11
    return-void

    .line 367
    :goto_a
    iget-object v2, v1, LM0/d;->k:Landroid/content/Context;

    .line 368
    .line 369
    invoke-static {v2, v7}, LM0/d;->e(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/ArrayList;

    .line 370
    .line 371
    .line 372
    move-result-object v2

    .line 373
    if-eqz v2, :cond_12

    .line 374
    .line 375
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 376
    .line 377
    .line 378
    move-result v2

    .line 379
    goto :goto_b

    .line 380
    :cond_12
    const/4 v2, 0x0

    .line 381
    :goto_b
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 382
    .line 383
    .line 384
    move-result-object v5

    .line 385
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 386
    .line 387
    .line 388
    move-result-object v2

    .line 389
    iget-object v6, v1, LM0/d;->m:LK0/m;

    .line 390
    .line 391
    iget-object v7, v6, LK0/m;->m:Landroidx/work/impl/WorkDatabase;

    .line 392
    .line 393
    invoke-virtual {v7}, Landroidx/work/impl/WorkDatabase;->t()LQ0/j;

    .line 394
    .line 395
    .line 396
    move-result-object v7

    .line 397
    invoke-virtual {v7}, LQ0/j;->d()Ljava/util/ArrayList;

    .line 398
    .line 399
    .line 400
    move-result-object v7

    .line 401
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 402
    .line 403
    .line 404
    move-result v7

    .line 405
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 406
    .line 407
    .line 408
    move-result-object v7

    .line 409
    iget-object v6, v6, LK0/m;->l:LJ0/b;

    .line 410
    .line 411
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 412
    .line 413
    iget v6, v6, LJ0/b;->h:I

    .line 414
    .line 415
    const/16 v9, 0x17

    .line 416
    .line 417
    if-ne v8, v9, :cond_13

    .line 418
    .line 419
    div-int/2addr v6, v12

    .line 420
    :cond_13
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 421
    .line 422
    .line 423
    move-result-object v6

    .line 424
    new-array v3, v3, [Ljava/lang/Object;

    .line 425
    .line 426
    aput-object v2, v3, v4

    .line 427
    .line 428
    const/4 v15, 0x1

    .line 429
    aput-object v7, v3, v15

    .line 430
    .line 431
    aput-object v6, v3, v12

    .line 432
    .line 433
    const-string v2, "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d."

    .line 434
    .line 435
    invoke-static {v5, v2, v3}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 436
    .line 437
    .line 438
    move-result-object v2

    .line 439
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 440
    .line 441
    .line 442
    move-result-object v3

    .line 443
    new-array v4, v4, [Ljava/lang/Throwable;

    .line 444
    .line 445
    invoke-virtual {v3, v4}, LJ0/n;->b([Ljava/lang/Throwable;)V

    .line 446
    .line 447
    .line 448
    new-instance v3, Ljava/lang/IllegalStateException;

    .line 449
    .line 450
    invoke-direct {v3, v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 451
    .line 452
    .line 453
    throw v3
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
.end method
