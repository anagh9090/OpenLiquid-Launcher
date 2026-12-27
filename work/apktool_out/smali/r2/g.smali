.class public final Lr2/g;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lr2/l;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lr2/l;

    invoke-direct {v0}, Lr2/l;-><init>()V

    iput-object v0, p0, Lr2/g;->a:Lr2/l;

    return-void
.end method

.method public constructor <init>(Ld1/b;)V
    .locals 3

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lr2/l;

    invoke-direct {v0}, Lr2/l;-><init>()V

    iput-object v0, p0, Lr2/g;->a:Lr2/l;

    new-instance v0, Lm2/o;

    invoke-direct {v0, p0}, Lm2/o;-><init>(Lr2/g;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    new-instance v1, Landroidx/media/j;

    const/16 v2, 0x14

    invoke-direct {v1, v2, v0}, Landroidx/media/j;-><init>(ILjava/lang/Object;)V

    sget-object v0, Lr2/h;->a:LT0/b;

    iget-object p1, p1, Ld1/b;->l:Ljava/lang/Object;

    check-cast p1, Lr2/l;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance v2, Lr2/i;

    invoke-direct {v2, v0, v1}, Lr2/i;-><init>(Ljava/util/concurrent/Executor;Lr2/d;)V

    iget-object v0, p1, Lr2/l;->b:Lcom/bumptech/glide/manager/w;

    invoke-virtual {v0, v2}, Lcom/bumptech/glide/manager/w;->h(Lr2/i;)V

    .line 5
    invoke-virtual {p1}, Lr2/l;->l()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr2/g;->a:Lr2/l;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lr2/l;->g(Ljava/lang/Exception;)V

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

.method public final b(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr2/g;->a:Lr2/l;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lr2/l;->h(Ljava/lang/Object;)V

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

.method public final c(Ljava/lang/Exception;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lr2/g;->a:Lr2/l;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const-string v1, "Exception must not be null"

    .line 7
    .line 8
    invoke-static {p1, v1}, LW1/w;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, v0, Lr2/l;->a:Ljava/lang/Object;

    .line 12
    .line 13
    monitor-enter v1

    .line 14
    :try_start_0
    iget-boolean v2, v0, Lr2/l;->c:Z

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    monitor-exit v1

    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v2, 0x1

    .line 23
    iput-boolean v2, v0, Lr2/l;->c:Z

    .line 24
    .line 25
    iput-object p1, v0, Lr2/l;->f:Ljava/lang/Exception;

    .line 26
    .line 27
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    iget-object p1, v0, Lr2/l;->b:Lcom/bumptech/glide/manager/w;

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/manager/w;->k(Lr2/l;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :goto_0
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    throw p1
    .line 36
    .line 37
    .line 38
    .line 39
.end method
