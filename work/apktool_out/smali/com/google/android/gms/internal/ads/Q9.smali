.class public final Lcom/google/android/gms/internal/ads/Q9;
.super LF1/a;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LB1/X0;

.field public final c:LB1/J;

.field public final d:J


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v5, Lcom/google/android/gms/internal/ads/ya;

    .line 5
    .line 6
    invoke-direct {v5}, Lcom/google/android/gms/internal/ads/ya;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/Q9;->d:J

    .line 14
    .line 15
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Q9;->a:Landroid/content/Context;

    .line 16
    .line 17
    sget-object v0, LB1/X0;->k:LB1/X0;

    .line 18
    .line 19
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/Q9;->b:LB1/X0;

    .line 20
    .line 21
    sget-object v0, LB1/p;->f:LB1/p;

    .line 22
    .line 23
    iget-object v1, v0, LB1/p;->b:LB1/n;

    .line 24
    .line 25
    new-instance v3, LB1/Y0;

    .line 26
    .line 27
    invoke-direct {v3}, LB1/Y0;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    new-instance v0, LB1/i;

    .line 34
    .line 35
    move-object v2, p1

    .line 36
    move-object v4, p2

    .line 37
    invoke-direct/range {v0 .. v5}, LB1/i;-><init>(LB1/n;Landroid/content/Context;LB1/Y0;Ljava/lang/String;Lcom/google/android/gms/internal/ads/ya;)V

    .line 38
    .line 39
    .line 40
    const/4 p1, 0x0

    .line 41
    invoke-virtual {v0, v2, p1}, LB1/o;->d(Landroid/content/Context;Z)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    check-cast p1, LB1/J;

    .line 46
    .line 47
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Q9;->c:LB1/J;

    .line 48
    .line 49
    return-void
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
.method public final b(Lu1/p;)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Q9;->c:LB1/J;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, LB1/s;

    .line 6
    .line 7
    invoke-direct {v1, p1}, LB1/s;-><init>(Lu1/p;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, LB1/J;->o1(LB1/U;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :catch_0
    move-exception p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-void

    .line 17
    :goto_0
    const-string v0, "#007 Could not call remote method."

    .line 18
    .line 19
    invoke-static {v0, p1}, LE1/k;->i(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 20
    .line 21
    .line 22
    return-void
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

.method public final c(Landroid/app/Activity;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string v0, "The activity for show is null, will proceed with show using the context provided when loading the ad."

    .line 4
    .line 5
    invoke-static {v0}, LE1/k;->h(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Q9;->c:LB1/J;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    new-instance v1, Ld2/b;

    .line 13
    .line 14
    invoke-direct {v1, p1}, Ld2/b;-><init>(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v0, v1}, LB1/J;->M2(Ld2/a;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catch_0
    move-exception p1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    return-void

    .line 24
    :goto_0
    const-string v0, "#007 Could not call remote method."

    .line 25
    .line 26
    invoke-static {v0, p1}, LE1/k;->i(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 27
    .line 28
    .line 29
    return-void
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

.method public final d(LB1/y0;Lu1/p;)V
    .locals 7

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Q9;->c:LB1/J;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-wide v1, p0, Lcom/google/android/gms/internal/ads/Q9;->d:J

    .line 6
    .line 7
    iput-wide v1, p1, LB1/y0;->j:J

    .line 8
    .line 9
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/Q9;->b:LB1/X0;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/Q9;->a:Landroid/content/Context;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-static {v2, p1}, LB1/X0;->a(Landroid/content/Context;LB1/y0;)LB1/V0;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance v1, LB1/U0;

    .line 21
    .line 22
    invoke-direct {v1, p2, p0}, LB1/U0;-><init>(Lu1/p;Lcom/google/android/gms/internal/ads/Q9;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0, p1, v1}, LB1/J;->p2(LB1/V0;LB1/z;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :catch_0
    move-exception v0

    .line 30
    move-object p1, v0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return-void

    .line 33
    :goto_0
    const-string v0, "#007 Could not call remote method."

    .line 34
    .line 35
    invoke-static {v0, p1}, LE1/k;->i(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 36
    .line 37
    .line 38
    new-instance v1, Lu1/i;

    .line 39
    .line 40
    const-string v3, "Internal Error."

    .line 41
    .line 42
    const-string v4, "com.google.android.gms.ads"

    .line 43
    .line 44
    const/4 v2, 0x0

    .line 45
    const/4 v5, 0x0

    .line 46
    const/4 v6, 0x0

    .line 47
    invoke-direct/range {v1 .. v6}, Lu1/i;-><init>(ILjava/lang/String;Ljava/lang/String;LD1/g;Lu1/m;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2, v1}, Lu1/p;->c(Lu1/i;)V

    .line 51
    .line 52
    .line 53
    return-void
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
