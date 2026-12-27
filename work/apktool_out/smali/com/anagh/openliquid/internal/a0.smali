.class public final Lcom/anagh/openliquid/internal/a0;
.super Landroid/os/Handler;
.source "SourceFile"

# interfaces
.implements Landroid/os/MessageQueue$IdleHandler;


# instance fields
.field public final synthetic k:Lcom/anagh/openliquid/internal/P2;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/P2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/a0;->k:Lcom/anagh/openliquid/internal/P2;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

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


# virtual methods
.method public final handleMessage(Landroid/os/Message;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/a0;->k:Lcom/anagh/openliquid/internal/P2;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/anagh/openliquid/internal/P2;->l:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p1, Ljava/util/LinkedList;

    .line 6
    .line 7
    monitor-enter p1

    .line 8
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/a0;->k:Lcom/anagh/openliquid/internal/P2;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/anagh/openliquid/internal/P2;->l:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Ljava/util/LinkedList;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/util/LinkedList;->size()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    monitor-exit p1

    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/a0;->k:Lcom/anagh/openliquid/internal/P2;

    .line 25
    .line 26
    iget-object v0, v0, Lcom/anagh/openliquid/internal/P2;->l:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, Ljava/util/LinkedList;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/util/LinkedList;->removeFirst()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Ljava/lang/Runnable;

    .line 35
    .line 36
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/anagh/openliquid/internal/a0;->k:Lcom/anagh/openliquid/internal/P2;

    .line 41
    .line 42
    iget-object p1, p1, Lcom/anagh/openliquid/internal/P2;->l:Ljava/lang/Object;

    .line 43
    .line 44
    move-object v0, p1

    .line 45
    check-cast v0, Ljava/util/LinkedList;

    .line 46
    .line 47
    monitor-enter v0

    .line 48
    :try_start_1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/a0;->k:Lcom/anagh/openliquid/internal/P2;

    .line 49
    .line 50
    iget-object v1, p1, Lcom/anagh/openliquid/internal/P2;->l:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v1, Ljava/util/LinkedList;

    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/util/LinkedList;->size()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-lez v2, :cond_1

    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/util/LinkedList;->getFirst()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    check-cast v1, Ljava/lang/Runnable;

    .line 65
    .line 66
    iget-object p1, p1, Lcom/anagh/openliquid/internal/P2;->m:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast p1, Lcom/anagh/openliquid/internal/a0;

    .line 69
    .line 70
    const/4 v1, 0x1

    .line 71
    invoke-virtual {p1, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 72
    .line 73
    .line 74
    :cond_1
    monitor-exit v0

    .line 75
    return-void

    .line 76
    :catchall_1
    move-exception p1

    .line 77
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 78
    throw p1

    .line 79
    :goto_0
    :try_start_2
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 80
    throw v0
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

.method public final queueIdle()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/a0;->handleMessage(Landroid/os/Message;)V

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0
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
