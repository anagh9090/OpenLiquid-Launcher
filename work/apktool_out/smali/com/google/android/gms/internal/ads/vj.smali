.class public final Lcom/google/android/gms/internal/ads/vj;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/yC;


# instance fields
.field public final synthetic a:I

.field public final b:Lcom/google/android/gms/internal/ads/xC;

.field public final c:Lcom/google/android/gms/internal/ads/xC;

.field public final d:Lcom/google/android/gms/internal/ads/xC;

.field public final e:Lcom/google/android/gms/internal/ads/xC;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/xC;Lcom/google/android/gms/internal/ads/xC;Lcom/google/android/gms/internal/ads/xC;Lcom/google/android/gms/internal/ads/xC;I)V
    .locals 0

    .line 1
    iput p5, p0, Lcom/google/android/gms/internal/ads/vj;->a:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/vj;->b:Lcom/google/android/gms/internal/ads/xC;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/vj;->c:Lcom/google/android/gms/internal/ads/xC;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/vj;->d:Lcom/google/android/gms/internal/ads/xC;

    iput-object p4, p0, Lcom/google/android/gms/internal/ads/vj;->e:Lcom/google/android/gms/internal/ads/xC;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()LQ0/j;
    .locals 7

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/ads/Bd;->a:Lcom/google/android/gms/internal/ads/Ad;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Ct;->C(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/vj;->b:Lcom/google/android/gms/internal/ads/xC;

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/xC;->e()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Ljava/util/concurrent/ScheduledExecutorService;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/vj;->c:Lcom/google/android/gms/internal/ads/xC;

    .line 15
    .line 16
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/xC;->e()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Lcom/google/android/gms/internal/ads/Ug;

    .line 21
    .line 22
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/vj;->d:Lcom/google/android/gms/internal/ads/xC;

    .line 23
    .line 24
    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/xC;->e()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    check-cast v3, Lcom/google/android/gms/internal/ads/Tn;

    .line 29
    .line 30
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/vj;->e:Lcom/google/android/gms/internal/ads/xC;

    .line 31
    .line 32
    invoke-virtual {v4}, Lcom/google/android/gms/internal/ads/xC;->e()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    check-cast v4, Lcom/google/android/gms/internal/ads/Mr;

    .line 37
    .line 38
    new-instance v5, LQ0/j;

    .line 39
    .line 40
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 41
    .line 42
    .line 43
    new-instance v6, Lcom/google/android/gms/internal/ads/bw;

    .line 44
    .line 45
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 46
    .line 47
    .line 48
    iput-object v6, v5, LQ0/j;->f:Ljava/lang/Object;

    .line 49
    .line 50
    new-instance v6, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 51
    .line 52
    invoke-direct {v6}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-object v6, v5, LQ0/j;->g:Ljava/lang/Object;

    .line 56
    .line 57
    iput-object v0, v5, LQ0/j;->a:Ljava/lang/Object;

    .line 58
    .line 59
    iput-object v1, v5, LQ0/j;->b:Ljava/lang/Object;

    .line 60
    .line 61
    iput-object v2, v5, LQ0/j;->c:Ljava/lang/Object;

    .line 62
    .line 63
    iput-object v3, v5, LQ0/j;->d:Ljava/lang/Object;

    .line 64
    .line 65
    iput-object v4, v5, LQ0/j;->e:Ljava/lang/Object;

    .line 66
    .line 67
    return-object v5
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

.method public final bridge synthetic e()Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/vj;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/vj;->a()LQ0/j;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0

    .line 11
    :pswitch_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/vj;->b:Lcom/google/android/gms/internal/ads/xC;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/xC;->e()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/util/concurrent/Executor;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/vj;->c:Lcom/google/android/gms/internal/ads/xC;

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/xC;->e()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/google/android/gms/internal/ads/qg;

    .line 26
    .line 27
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/vj;->d:Lcom/google/android/gms/internal/ads/xC;

    .line 28
    .line 29
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/xC;->e()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Lcom/google/android/gms/internal/ads/Pi;

    .line 34
    .line 35
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/vj;->e:Lcom/google/android/gms/internal/ads/xC;

    .line 36
    .line 37
    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/xC;->e()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Lcom/google/android/gms/internal/ads/cg;

    .line 42
    .line 43
    new-instance v4, Lcom/google/android/gms/internal/ads/pk;

    .line 44
    .line 45
    invoke-direct {v4, v0, v1, v2, v3}, Lcom/google/android/gms/internal/ads/pk;-><init>(Ljava/util/concurrent/Executor;Lcom/google/android/gms/internal/ads/qg;Lcom/google/android/gms/internal/ads/Pi;Lcom/google/android/gms/internal/ads/cg;)V

    .line 46
    .line 47
    .line 48
    return-object v4

    .line 49
    :pswitch_1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/vj;->b:Lcom/google/android/gms/internal/ads/xC;

    .line 50
    .line 51
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/xC;->e()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Lcom/google/android/gms/internal/ads/C5;

    .line 56
    .line 57
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/vj;->c:Lcom/google/android/gms/internal/ads/xC;

    .line 58
    .line 59
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/xC;->e()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    check-cast v1, Ljava/util/concurrent/Executor;

    .line 64
    .line 65
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/vj;->d:Lcom/google/android/gms/internal/ads/xC;

    .line 66
    .line 67
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/xC;->e()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    check-cast v2, Landroid/content/Context;

    .line 72
    .line 73
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/vj;->e:Lcom/google/android/gms/internal/ads/xC;

    .line 74
    .line 75
    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/xC;->e()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    check-cast v3, La2/a;

    .line 80
    .line 81
    new-instance v4, Lcom/google/android/gms/internal/ads/qg;

    .line 82
    .line 83
    new-instance v5, Lcom/google/android/gms/internal/ads/mg;

    .line 84
    .line 85
    invoke-direct {v5, v2, v0}, Lcom/google/android/gms/internal/ads/mg;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/ads/C5;)V

    .line 86
    .line 87
    .line 88
    invoke-direct {v4, v1, v5, v3}, Lcom/google/android/gms/internal/ads/qg;-><init>(Ljava/util/concurrent/Executor;Lcom/google/android/gms/internal/ads/mg;La2/a;)V

    .line 89
    .line 90
    .line 91
    return-object v4

    .line 92
    nop

    .line 93
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
