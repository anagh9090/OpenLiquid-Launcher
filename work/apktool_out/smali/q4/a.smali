.class public final Lq4/a;
.super Lf4/d;
.source "SourceFile"


# instance fields
.field public final k:Lh4/a;

.field public final l:Lh4/a;

.field public final m:Lq4/c;

.field public volatile n:Z


# direct methods
.method public constructor <init>(Lq4/c;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq4/a;->m:Lq4/c;

    .line 5
    .line 6
    new-instance p1, Lh4/a;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-direct {p1, v0}, Lh4/a;-><init>(I)V

    .line 10
    .line 11
    .line 12
    new-instance v0, Lh4/a;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {v0, v1}, Lh4/a;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lq4/a;->k:Lh4/a;

    .line 19
    .line 20
    new-instance v1, Lh4/a;

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    invoke-direct {v1, v2}, Lh4/a;-><init>(I)V

    .line 24
    .line 25
    .line 26
    iput-object v1, p0, Lq4/a;->l:Lh4/a;

    .line 27
    .line 28
    invoke-virtual {v1, p1}, Lh4/a;->a(Lh4/b;)Z

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v0}, Lh4/a;->a(Lh4/b;)Z

    .line 32
    .line 33
    .line 34
    return-void
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method


# virtual methods
.method public final a(Lf4/c;)Lh4/b;
    .locals 2

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    iget-boolean v0, p0, Lq4/a;->n:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object p1, Lk4/b;->k:Lk4/b;

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    iget-object v0, p0, Lq4/a;->m:Lq4/c;

    .line 11
    .line 12
    iget-object v1, p0, Lq4/a;->k:Lh4/a;

    .line 13
    .line 14
    invoke-virtual {v0, p1, v1}, Lq4/j;->c(Ljava/lang/Runnable;Lh4/a;)Lq4/m;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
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

.method public final b()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lq4/a;->n:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lq4/a;->n:Z

    .line 7
    .line 8
    iget-object v0, p0, Lq4/a;->l:Lh4/a;

    .line 9
    .line 10
    invoke-virtual {v0}, Lh4/a;->b()V

    .line 11
    .line 12
    .line 13
    :cond_0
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
.end method

.method public final e()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lq4/a;->n:Z

    .line 2
    .line 3
    return v0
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
