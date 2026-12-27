.class public final LY4/e;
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
    iput-object p1, p0, LY4/e;->m:LY4/g;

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
    iput-object v0, p0, LY4/e;->k:Ld5/k;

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
    iget-object v0, p0, LY4/e;->k:Ld5/k;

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

.method public final close()V
    .locals 4

    .line 1
    iget-boolean v0, p0, LY4/e;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, LY4/e;->l:Z

    .line 8
    .line 9
    iget-object v0, p0, LY4/e;->m:LY4/g;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, LY4/e;->k:Ld5/k;

    .line 15
    .line 16
    iget-object v2, v1, Ld5/k;->e:Ld5/x;

    .line 17
    .line 18
    sget-object v3, Ld5/x;->d:Ld5/w;

    .line 19
    .line 20
    iput-object v3, v1, Ld5/k;->e:Ld5/x;

    .line 21
    .line 22
    invoke-virtual {v2}, Ld5/x;->a()Ld5/x;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2}, Ld5/x;->b()Ld5/x;

    .line 26
    .line 27
    .line 28
    const/4 v1, 0x3

    .line 29
    iput v1, v0, LY4/g;->e:I

    .line 30
    .line 31
    return-void
    .line 32
    .line 33
.end method

.method public final flush()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LY4/e;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, LY4/e;->m:LY4/g;

    .line 7
    .line 8
    iget-object v0, v0, LY4/g;->d:Ld5/p;

    .line 9
    .line 10
    invoke-virtual {v0}, Ld5/p;->flush()V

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
.end method

.method public final t(Ld5/f;J)V
    .locals 5

    .line 1
    iget-boolean v0, p0, LY4/e;->l:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-wide v0, p1, Ld5/f;->l:J

    .line 6
    .line 7
    sget-object v2, LU4/b;->a:[B

    .line 8
    .line 9
    const-wide/16 v2, 0x0

    .line 10
    .line 11
    cmp-long v4, p2, v2

    .line 12
    .line 13
    if-ltz v4, :cond_0

    .line 14
    .line 15
    cmp-long v4, v2, v0

    .line 16
    .line 17
    if-gtz v4, :cond_0

    .line 18
    .line 19
    cmp-long v2, v0, p2

    .line 20
    .line 21
    if-ltz v2, :cond_0

    .line 22
    .line 23
    iget-object v0, p0, LY4/e;->m:LY4/g;

    .line 24
    .line 25
    iget-object v0, v0, LY4/g;->d:Ld5/p;

    .line 26
    .line 27
    invoke-virtual {v0, p1, p2, p3}, Ld5/p;->t(Ld5/f;J)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    new-instance p1, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 32
    .line 33
    invoke-direct {p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    .line 34
    .line 35
    .line 36
    throw p1

    .line 37
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 38
    .line 39
    const-string p2, "closed"

    .line 40
    .line 41
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p1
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
