.class public final synthetic Lcom/google/android/gms/internal/ads/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:J

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;


# direct methods
.method public constructor <init>(JLcom/anagh/openliquid/internal/i1;[Ljava/lang/StackTraceElement;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lcom/google/android/gms/internal/ads/n;->k:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lcom/google/android/gms/internal/ads/n;->l:J

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/n;->m:Ljava/lang/Object;

    iput-object p4, p0, Lcom/google/android/gms/internal/ads/n;->n:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/ads/I3;Ljava/lang/String;J)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lcom/google/android/gms/internal/ads/n;->k:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/n;->m:Ljava/lang/Object;

    iput-wide p3, p0, Lcom/google/android/gms/internal/ads/n;->l:J

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/n;->n:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/p;Ljava/lang/Object;J)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lcom/google/android/gms/internal/ads/n;->k:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/n;->m:Ljava/lang/Object;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/n;->n:Ljava/lang/Object;

    iput-wide p3, p0, Lcom/google/android/gms/internal/ads/n;->l:J

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/n;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/anagh/openliquid/internal/LauncherModel;->E:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-wide v1, p0, Lcom/google/android/gms/internal/ads/n;->l:J

    .line 10
    .line 11
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/n;->m:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v3, Lcom/anagh/openliquid/internal/i1;

    .line 14
    .line 15
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/n;->n:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v4, [Ljava/lang/StackTraceElement;

    .line 18
    .line 19
    invoke-static {v1, v2, v3, v4}, Lcom/anagh/openliquid/internal/LauncherModel;->e(JLcom/anagh/openliquid/internal/i1;[Ljava/lang/StackTraceElement;)V

    .line 20
    .line 21
    .line 22
    monitor-exit v0

    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception v1

    .line 25
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    throw v1

    .line 27
    :pswitch_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/n;->n:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Lcom/google/android/gms/internal/ads/I3;

    .line 30
    .line 31
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/I3;->k:Lcom/google/android/gms/internal/ads/M3;

    .line 32
    .line 33
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/n;->m:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v2, Ljava/lang/String;

    .line 36
    .line 37
    iget-wide v3, p0, Lcom/google/android/gms/internal/ads/n;->l:J

    .line 38
    .line 39
    invoke-virtual {v1, v2, v3, v4}, Lcom/google/android/gms/internal/ads/M3;->a(Ljava/lang/String;J)V

    .line 40
    .line 41
    .line 42
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/I3;->k:Lcom/google/android/gms/internal/ads/M3;

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/I3;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/M3;->b(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :pswitch_1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/n;->m:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v0, Lcom/google/android/gms/internal/ads/p;

    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    sget v1, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 60
    .line 61
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/p;->b:Lcom/google/android/gms/internal/ads/WC;

    .line 62
    .line 63
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/WC;->k:Lcom/google/android/gms/internal/ads/ZC;

    .line 64
    .line 65
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/ZC;->A:Lcom/google/android/gms/internal/ads/HD;

    .line 66
    .line 67
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HD;->l()Lcom/google/android/gms/internal/ads/DD;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    new-instance v3, Lcom/google/android/gms/internal/ads/Cl;

    .line 72
    .line 73
    iget-wide v4, p0, Lcom/google/android/gms/internal/ads/n;->l:J

    .line 74
    .line 75
    iget-object v6, p0, Lcom/google/android/gms/internal/ads/n;->n:Ljava/lang/Object;

    .line 76
    .line 77
    invoke-direct {v3, v2, v6, v4, v5}, Lcom/google/android/gms/internal/ads/Cl;-><init>(Lcom/google/android/gms/internal/ads/DD;Ljava/lang/Object;J)V

    .line 78
    .line 79
    .line 80
    const/16 v4, 0x1a

    .line 81
    .line 82
    invoke-virtual {v1, v2, v4, v3}, Lcom/google/android/gms/internal/ads/HD;->i(Lcom/google/android/gms/internal/ads/DD;ILcom/google/android/gms/internal/ads/Ul;)V

    .line 83
    .line 84
    .line 85
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/ZC;->Q:Landroid/view/Surface;

    .line 86
    .line 87
    if-ne v1, v6, :cond_0

    .line 88
    .line 89
    new-instance v1, Lcom/google/android/gms/internal/ads/Gy;

    .line 90
    .line 91
    const/16 v2, 0x16

    .line 92
    .line 93
    invoke-direct {v1, v2}, Lcom/google/android/gms/internal/ads/Gy;-><init>(I)V

    .line 94
    .line 95
    .line 96
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/ZC;->v:Lcom/google/android/gms/internal/ads/qm;

    .line 97
    .line 98
    invoke-virtual {v0, v4, v1}, Lcom/google/android/gms/internal/ads/qm;->c(ILcom/google/android/gms/internal/ads/Ul;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/qm;->b()V

    .line 102
    .line 103
    .line 104
    :cond_0
    return-void

    .line 105
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 106
    .line 107
.end method
