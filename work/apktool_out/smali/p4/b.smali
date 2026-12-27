.class public final Lp4/b;
.super Landroid/support/v4/media/session/i;
.source "SourceFile"


# instance fields
.field public final synthetic i:I

.field public final j:Landroid/support/v4/media/session/i;

.field public final k:Lf4/e;


# direct methods
.method public synthetic constructor <init>(Landroid/support/v4/media/session/i;Lf4/e;I)V
    .locals 0

    .line 1
    iput p3, p0, Lp4/b;->i:I

    iput-object p1, p0, Lp4/b;->j:Landroid/support/v4/media/session/i;

    iput-object p2, p0, Lp4/b;->k:Lf4/e;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final O(Lf4/f;)V
    .locals 3

    .line 1
    iget v0, p0, Lp4/b;->i:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Ln4/a;

    .line 7
    .line 8
    iget-object v1, p0, Lp4/b;->j:Landroid/support/v4/media/session/i;

    .line 9
    .line 10
    invoke-direct {v0, p1, v1}, Ln4/a;-><init>(Lf4/f;Landroid/support/v4/media/session/i;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p1, v0}, Lf4/f;->c(Lh4/b;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lp4/b;->k:Lf4/e;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lf4/e;->b(Ljava/lang/Runnable;)Lh4/b;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object v0, v0, Ln4/a;->m:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lh4/c;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    invoke-static {v0, p1}, Lk4/a;->d(Ljava/util/concurrent/atomic/AtomicReference;Lh4/b;)Z

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_0
    new-instance v0, Lo4/b;

    .line 34
    .line 35
    iget-object v1, p0, Lp4/b;->k:Lf4/e;

    .line 36
    .line 37
    check-cast v1, Lg4/e;

    .line 38
    .line 39
    const/4 v2, 0x1

    .line 40
    invoke-direct {v0, p1, v1, v2}, Lo4/b;-><init>(Ljava/lang/Object;Lg4/e;I)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lp4/b;->j:Landroid/support/v4/media/session/i;

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Landroid/support/v4/media/session/i;->N(Lf4/f;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
