.class public final synthetic Lcom/google/android/gms/internal/ads/zp;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/Fv;
.implements Lcom/google/android/gms/internal/ads/jD;


# instance fields
.field public k:Z

.field public l:Z

.field public final m:Ljava/lang/Object;

.field public final n:Ljava/lang/Object;

.field public o:Ljava/lang/Object;

.field public p:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/Ap;Ljava/lang/String;Ljava/util/List;Landroid/os/Bundle;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/zp;->m:Ljava/lang/Object;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/zp;->n:Ljava/lang/Object;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/zp;->o:Ljava/lang/Object;

    iput-object p4, p0, Lcom/google/android/gms/internal/ads/zp;->p:Ljava/lang/Object;

    iput-boolean p5, p0, Lcom/google/android/gms/internal/ads/zp;->k:Z

    iput-boolean p6, p0, Lcom/google/android/gms/internal/ads/zp;->l:Z

    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/ads/dD;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/zp;->n:Ljava/lang/Object;

    new-instance p1, Lcom/google/android/gms/internal/ads/CD;

    .line 3
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lcom/google/android/gms/internal/ads/Ya;->d:Lcom/google/android/gms/internal/ads/Ya;

    iput-object v0, p1, Lcom/google/android/gms/internal/ads/CD;->n:Lcom/google/android/gms/internal/ads/Ya;

    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/zp;->m:Ljava/lang/Object;

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/google/android/gms/internal/ads/zp;->k:Z

    return-void
.end method


# virtual methods
.method public b()J
    .locals 1

    const/4 v0, 0x0

    .line 1
    throw v0
.end method

.method public b()LW2/a;
    .locals 13

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zp;->m:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lcom/google/android/gms/internal/ads/Ap;

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zp;->n:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Ljava/lang/String;

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zp;->o:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zp;->p:Ljava/lang/Object;

    check-cast v1, Landroid/os/Bundle;

    iget-boolean v9, p0, Lcom/google/android/gms/internal/ads/zp;->k:Z

    iget-boolean v3, p0, Lcom/google/android/gms/internal/ads/zp;->l:Z

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    new-instance v6, Lcom/google/android/gms/internal/ads/Cd;

    .line 3
    invoke-direct {v6}, Lcom/google/android/gms/internal/ads/Cd;-><init>()V

    const/4 v5, 0x0

    if-eqz v3, :cond_0

    .line 4
    sget-object v3, Lcom/google/android/gms/internal/ads/u7;->u1:Lcom/google/android/gms/internal/ads/r7;

    .line 5
    sget-object v7, LB1/r;->d:LB1/r;

    iget-object v7, v7, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 6
    invoke-virtual {v7, v3}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    move-result-object v3

    .line 7
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-nez v3, :cond_0

    iget-object v3, v2, Lcom/google/android/gms/internal/ads/Ap;->f:Lcom/google/android/gms/internal/ads/po;

    .line 8
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    :try_start_0
    iget-object v7, v3, Lcom/google/android/gms/internal/ads/po;->b:Lcom/google/android/gms/internal/ads/Yk;

    invoke-virtual {v7, v4}, Lcom/google/android/gms/internal/ads/Yk;->a(Ljava/lang/String;)Lcom/google/android/gms/internal/ads/gb;

    move-result-object v7

    iget-object v3, v3, Lcom/google/android/gms/internal/ads/po;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 10
    invoke-virtual {v3, v4, v7}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 11
    :catch_0
    invoke-static {}, Lcom/google/android/gms/ads/internal/util/E;->l()Z

    .line 12
    :goto_0
    iget-object v3, v2, Lcom/google/android/gms/internal/ads/Ap;->f:Lcom/google/android/gms/internal/ads/po;

    .line 13
    iget-object v3, v3, Lcom/google/android/gms/internal/ads/po;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 14
    invoke-virtual {v3, v4}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_1

    .line 15
    invoke-virtual {v3, v4}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/google/android/gms/internal/ads/gb;

    goto :goto_1

    .line 16
    :cond_0
    :try_start_1
    iget-object v3, v2, Lcom/google/android/gms/internal/ads/Ap;->g:Lcom/google/android/gms/internal/ads/Yk;

    .line 17
    invoke-virtual {v3, v4}, Lcom/google/android/gms/internal/ads/Yk;->a(Ljava/lang/String;)Lcom/google/android/gms/internal/ads/gb;

    move-result-object v3
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    .line 18
    :catch_1
    invoke-static {}, Lcom/google/android/gms/ads/internal/util/E;->l()Z

    :cond_1
    move-object v3, v5

    :goto_1
    if-nez v3, :cond_4

    .line 19
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->k1:Lcom/google/android/gms/internal/ads/r7;

    .line 20
    sget-object v1, LB1/r;->d:LB1/r;

    iget-object v2, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 21
    invoke-virtual {v2, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    move-result-object v0

    .line 22
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 23
    sget v0, Lcom/google/android/gms/internal/ads/to;->o:I

    .line 24
    const-class v2, Lcom/google/android/gms/internal/ads/to;

    monitor-enter v2

    .line 25
    :try_start_2
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    const-string v3, "name"

    .line 26
    invoke-virtual {v0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v3, "signal_error"

    const-string v4, "Adapter failed to instantiate"

    .line 27
    invoke-virtual {v0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 28
    sget-object v3, Lcom/google/android/gms/internal/ads/u7;->q1:Lcom/google/android/gms/internal/ads/r7;

    .line 29
    iget-object v1, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 30
    invoke-virtual {v1, v3}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    move-result-object v1

    .line 31
    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_2

    const-string v1, "signal_error_code"

    const/4 v3, 0x1

    .line 32
    invoke-virtual {v0, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_3

    .line 33
    :cond_2
    :goto_2
    invoke-virtual {v6, v0}, Lcom/google/android/gms/internal/ads/Cd;->b(Ljava/lang/Object;)Z
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :catch_2
    monitor-exit v2

    move-object v0, v6

    goto/16 :goto_4

    :goto_3
    :try_start_4
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    throw v0

    .line 34
    :cond_3
    throw v5

    .line 35
    :cond_4
    new-instance v11, Lcom/google/android/gms/internal/ads/to;

    .line 36
    sget-object v5, LA1/r;->A:LA1/r;

    iget-object v5, v5, LA1/r;->j:La2/a;

    .line 37
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v7

    move-object v5, v3

    move-object v3, v11

    .line 39
    invoke-direct/range {v3 .. v8}, Lcom/google/android/gms/internal/ads/to;-><init>(Ljava/lang/String;Lcom/google/android/gms/internal/ads/gb;Lcom/google/android/gms/internal/ads/Cd;J)V

    .line 40
    sget-object v4, Lcom/google/android/gms/internal/ads/u7;->p1:Lcom/google/android/gms/internal/ads/r7;

    .line 41
    sget-object v7, LB1/r;->d:LB1/r;

    iget-object v8, v7, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 42
    invoke-virtual {v8, v4}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    move-result-object v4

    .line 43
    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_5

    iget-object v4, v2, Lcom/google/android/gms/internal/ads/Ap;->b:Ljava/util/concurrent/ScheduledExecutorService;

    .line 44
    new-instance v8, Lcom/google/android/gms/internal/ads/hm;

    const/4 v10, 0x4

    invoke-direct {v8, v10, v3}, Lcom/google/android/gms/internal/ads/hm;-><init>(ILjava/lang/Object;)V

    sget-object v10, Lcom/google/android/gms/internal/ads/u7;->i1:Lcom/google/android/gms/internal/ads/r7;

    .line 45
    iget-object v11, v7, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 46
    invoke-virtual {v11, v10}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    move-result-object v10

    .line 47
    check-cast v10, Ljava/lang/Long;

    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    move-result-wide v10

    sget-object v12, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 48
    invoke-interface {v4, v8, v10, v11, v12}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    :cond_5
    if-eqz v9, :cond_7

    sget-object v4, Lcom/google/android/gms/internal/ads/u7;->w1:Lcom/google/android/gms/internal/ads/r7;

    .line 49
    iget-object v7, v7, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 50
    invoke-virtual {v7, v4}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    move-result-object v4

    .line 51
    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_6

    iget-object v8, v2, Lcom/google/android/gms/internal/ads/Ap;->a:Lcom/google/android/gms/internal/ads/Ad;

    move-object v4, v1

    new-instance v1, Lcom/google/android/gms/internal/ads/yp;

    move-object v7, v6

    move-object v6, v3

    move-object v3, v5

    move-object v5, v0

    invoke-direct/range {v1 .. v7}, Lcom/google/android/gms/internal/ads/yp;-><init>(Lcom/google/android/gms/internal/ads/Ap;Lcom/google/android/gms/internal/ads/gb;Landroid/os/Bundle;Ljava/util/List;Lcom/google/android/gms/internal/ads/to;Lcom/google/android/gms/internal/ads/Cd;)V

    move-object v0, v7

    .line 52
    invoke-virtual {v8, v1}, Lcom/google/android/gms/internal/ads/Ad;->a(Ljava/lang/Runnable;)LW2/a;

    goto :goto_4

    :cond_6
    move-object v4, v5

    move-object v5, v0

    move-object v0, v6

    move-object v6, v3

    move-object v3, v4

    move-object v4, v1

    .line 53
    new-instance v1, Ld2/b;

    iget-object v7, v2, Lcom/google/android/gms/internal/ads/Ap;->d:Landroid/content/Context;

    invoke-direct {v1, v7}, Ld2/b;-><init>(Ljava/lang/Object;)V

    const/4 v7, 0x0

    .line 54
    invoke-interface {v5, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    move-object v9, v5

    check-cast v9, Landroid/os/Bundle;

    iget-object v5, v2, Lcom/google/android/gms/internal/ads/Ap;->e:Lcom/google/android/gms/internal/ads/Iq;

    iget-object v10, v5, Lcom/google/android/gms/internal/ads/Iq;->e:LB1/Y0;

    .line 55
    iget-object v7, v2, Lcom/google/android/gms/internal/ads/Ap;->i:Ljava/lang/String;

    move-object v5, v3

    move-object v8, v4

    move-object v11, v6

    move-object v6, v1

    invoke-interface/range {v5 .. v11}, Lcom/google/android/gms/internal/ads/gb;->m0(Ld2/a;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;LB1/Y0;Lcom/google/android/gms/internal/ads/ib;)V

    goto :goto_4

    :cond_7
    move-object v0, v6

    .line 56
    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/to;->j()V

    :goto_4
    return-object v0
.end method

.method public c(Lcom/google/android/gms/internal/ads/Ya;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zp;->p:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/google/android/gms/internal/ads/jD;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p1}, Lcom/google/android/gms/internal/ads/jD;->c(Lcom/google/android/gms/internal/ads/Ya;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/zp;->p:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p1, Lcom/google/android/gms/internal/ads/jD;

    .line 13
    .line 14
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/jD;->f()Lcom/google/android/gms/internal/ads/Ya;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zp;->m:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lcom/google/android/gms/internal/ads/CD;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/ads/CD;->c(Lcom/google/android/gms/internal/ads/Ya;)V

    .line 23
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
.end method

.method public f()Lcom/google/android/gms/internal/ads/Ya;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zp;->p:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/google/android/gms/internal/ads/jD;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/jD;->f()Lcom/google/android/gms/internal/ads/Ya;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zp;->m:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lcom/google/android/gms/internal/ads/CD;

    .line 15
    .line 16
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/CD;->n:Lcom/google/android/gms/internal/ads/Ya;

    .line 17
    .line 18
    return-object v0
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

.method public i()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/zp;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/zp;->p:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lcom/google/android/gms/internal/ads/jD;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/jD;->i()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    return v0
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
