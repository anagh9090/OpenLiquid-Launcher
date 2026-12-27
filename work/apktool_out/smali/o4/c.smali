.class public final Lo4/c;
.super Le5/b;
.source "SourceFile"


# instance fields
.field public final k:Le5/b;

.field public final l:Lf4/e;


# direct methods
.method public constructor <init>(Le5/b;Lf4/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo4/c;->k:Le5/b;

    .line 5
    .line 6
    iput-object p2, p0, Lo4/c;->l:Lf4/e;

    .line 7
    .line 8
    return-void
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


# virtual methods
.method public final S(Lf4/b;)V
    .locals 3

    .line 1
    new-instance v0, Lm4/a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lm4/a;-><init>(Lf4/b;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lf4/b;->c(Lh4/b;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Lh5/p;

    .line 10
    .line 11
    iget-object v1, p0, Lo4/c;->k:Le5/b;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-direct {p1, v2, v0, v1}, Lh5/p;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Lo4/c;->l:Lf4/e;

    .line 18
    .line 19
    invoke-virtual {v1, p1}, Lf4/e;->b(Ljava/lang/Runnable;)Lh4/b;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget-object v0, v0, Lm4/a;->l:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, Lh4/c;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    invoke-static {v0, p1}, Lk4/a;->d(Ljava/util/concurrent/atomic/AtomicReference;Lh4/b;)Z

    .line 31
    .line 32
    .line 33
    return-void
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
