.class public final synthetic Lcom/anagh/weather/network/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/weather/network/j;

.field public final synthetic m:Z


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/weather/network/j;ZI)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/anagh/weather/network/f;->k:I

    iput-object p1, p0, Lcom/anagh/weather/network/f;->l:Lcom/anagh/weather/network/j;

    iput-boolean p2, p0, Lcom/anagh/weather/network/f;->m:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget v0, p0, Lcom/anagh/weather/network/f;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/anagh/weather/network/f;->l:Lcom/anagh/weather/network/j;

    .line 7
    .line 8
    iget-boolean v0, p0, Lcom/anagh/weather/network/f;->m:Z

    .line 9
    .line 10
    iget-object v2, v1, Lcom/anagh/weather/network/j;->k:Ljava/lang/Object;

    .line 11
    .line 12
    monitor-enter v2

    .line 13
    :try_start_0
    iget-object v3, v1, Lcom/anagh/weather/network/j;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-nez v3, :cond_3

    .line 20
    .line 21
    iget-object v3, v1, Lcom/anagh/weather/network/j;->a:Landroid/location/LocationManager;

    .line 22
    .line 23
    if-nez v3, :cond_0

    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_0
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-boolean v0, v1, Lcom/anagh/weather/network/j;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    :try_start_1
    iget-object v3, v1, Lcom/anagh/weather/network/j;->a:Landroid/location/LocationManager;

    .line 33
    .line 34
    const-string v4, "network"

    .line 35
    .line 36
    iget-object v8, v1, Lcom/anagh/weather/network/j;->m:Lcom/anagh/weather/network/g;

    .line 37
    .line 38
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 39
    .line 40
    .line 41
    move-result-object v9

    .line 42
    const-wide/16 v5, 0x0

    .line 43
    .line 44
    const/4 v7, 0x0

    .line 45
    invoke-virtual/range {v3 .. v9}, Landroid/location/LocationManager;->requestLocationUpdates(Ljava/lang/String;JFLandroid/location/LocationListener;Landroid/os/Looper;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    move-exception v0

    .line 50
    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catchall_1
    move-exception v0

    .line 55
    goto :goto_4

    .line 56
    :cond_1
    :goto_0
    iget-boolean v0, v1, Lcom/anagh/weather/network/j;->d:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 57
    .line 58
    if-eqz v0, :cond_2

    .line 59
    .line 60
    :try_start_3
    iget-object v3, v1, Lcom/anagh/weather/network/j;->a:Landroid/location/LocationManager;

    .line 61
    .line 62
    const-string v4, "gps"

    .line 63
    .line 64
    iget-object v8, v1, Lcom/anagh/weather/network/j;->l:Lcom/anagh/weather/network/g;

    .line 65
    .line 66
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 67
    .line 68
    .line 69
    move-result-object v9

    .line 70
    const-wide/16 v5, 0x0

    .line 71
    .line 72
    const/4 v7, 0x0

    .line 73
    invoke-virtual/range {v3 .. v9}, Landroid/location/LocationManager;->requestLocationUpdates(Ljava/lang/String;JFLandroid/location/LocationListener;Landroid/os/Looper;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :catchall_2
    move-exception v0

    .line 78
    :try_start_4
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    :cond_2
    :goto_1
    monitor-exit v2

    .line 82
    goto :goto_3

    .line 83
    :cond_3
    :goto_2
    monitor-exit v2

    .line 84
    :goto_3
    return-void

    .line 85
    :goto_4
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 86
    throw v0

    .line 87
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/weather/network/f;->l:Lcom/anagh/weather/network/j;

    .line 88
    .line 89
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    sget-object v1, Lt4/f;->b:Lf4/e;

    .line 93
    .line 94
    new-instance v2, Lcom/anagh/weather/network/f;

    .line 95
    .line 96
    iget-boolean v3, p0, Lcom/anagh/weather/network/f;->m:Z

    .line 97
    .line 98
    const/4 v4, 0x1

    .line 99
    invoke-direct {v2, v0, v3, v4}, Lcom/anagh/weather/network/f;-><init>(Lcom/anagh/weather/network/j;ZI)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v1, v2}, Lf4/e;->b(Ljava/lang/Runnable;)Lh4/b;

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    nop

    .line 107
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
