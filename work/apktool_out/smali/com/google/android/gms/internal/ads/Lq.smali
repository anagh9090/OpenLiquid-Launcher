.class public final Lcom/google/android/gms/internal/ads/Lq;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lcom/google/android/gms/internal/ads/zq;

.field public final b:Lcom/google/android/gms/internal/ads/Bq;

.field public final c:Lcom/google/android/gms/internal/ads/Qm;

.field public final d:Lcom/google/android/gms/internal/ads/Nr;

.field public final e:Lcom/google/android/gms/internal/ads/yr;

.field public final f:Lcom/google/android/gms/internal/ads/cg;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/ads/Qm;Lcom/google/android/gms/internal/ads/Nr;Lcom/google/android/gms/internal/ads/zq;Lcom/google/android/gms/internal/ads/Bq;Lcom/google/android/gms/internal/ads/cg;Lcom/google/android/gms/internal/ads/yr;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/Lq;->a:Lcom/google/android/gms/internal/ads/zq;

    iput-object p4, p0, Lcom/google/android/gms/internal/ads/Lq;->b:Lcom/google/android/gms/internal/ads/Bq;

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Lq;->c:Lcom/google/android/gms/internal/ads/Qm;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/Lq;->d:Lcom/google/android/gms/internal/ads/Nr;

    iput-object p5, p0, Lcom/google/android/gms/internal/ads/Lq;->f:Lcom/google/android/gms/internal/ads/cg;

    iput-object p6, p0, Lcom/google/android/gms/internal/ads/Lq;->e:Lcom/google/android/gms/internal/ads/yr;

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/ArrayList;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    check-cast v2, Ljava/lang/String;

    .line 15
    .line 16
    const/4 v3, 0x2

    .line 17
    invoke-virtual {p0, v3, v2}, Lcom/google/android/gms/internal/ads/Lq;->b(ILjava/lang/String;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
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

.method public final b(ILjava/lang/String;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Lq;->a:Lcom/google/android/gms/internal/ads/zq;

    .line 2
    .line 3
    iget-boolean v0, v0, Lcom/google/android/gms/internal/ads/zq;->i0:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/Lq;->d:Lcom/google/android/gms/internal/ads/Nr;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Lq;->e:Lcom/google/android/gms/internal/ads/yr;

    .line 10
    .line 11
    invoke-virtual {p1, p2, v0}, Lcom/google/android/gms/internal/ads/Nr;->a(Ljava/lang/String;Lcom/google/android/gms/internal/ads/yr;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    new-instance v1, LP3/h;

    .line 16
    .line 17
    sget-object v0, LA1/r;->A:LA1/r;

    .line 18
    .line 19
    iget-object v0, v0, LA1/r;->j:La2/a;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 25
    .line 26
    .line 27
    move-result-wide v2

    .line 28
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Lq;->b:Lcom/google/android/gms/internal/ads/Bq;

    .line 29
    .line 30
    iget-object v4, v0, Lcom/google/android/gms/internal/ads/Bq;->b:Ljava/lang/String;

    .line 31
    .line 32
    move v6, p1

    .line 33
    move-object v5, p2

    .line 34
    invoke-direct/range {v1 .. v6}, LP3/h;-><init>(JLjava/lang/String;Ljava/lang/String;I)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/Lq;->c:Lcom/google/android/gms/internal/ads/Qm;

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    new-instance p2, Lcom/google/android/gms/internal/ads/Ob;

    .line 43
    .line 44
    const/16 v0, 0x18

    .line 45
    .line 46
    invoke-direct {p2, v0, p1, v1}, Lcom/google/android/gms/internal/ads/Ob;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/ads/Qm;->c(Lcom/google/android/gms/internal/ads/jr;)V

    .line 50
    .line 51
    .line 52
    return-void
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

.method public final c(ILjava/util/ArrayList;)V
    .locals 7

    .line 1
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    check-cast v2, Ljava/lang/String;

    .line 15
    .line 16
    sget-object v3, Lcom/google/android/gms/internal/ads/u7;->d9:Lcom/google/android/gms/internal/ads/r7;

    .line 17
    .line 18
    sget-object v4, LB1/r;->d:LB1/r;

    .line 19
    .line 20
    iget-object v4, v4, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 21
    .line 22
    invoke-virtual {v4, v3}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Ljava/lang/Boolean;

    .line 27
    .line 28
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_0

    .line 33
    .line 34
    invoke-static {v2}, Lcom/google/android/gms/internal/ads/cg;->b(Ljava/lang/String;)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_0

    .line 39
    .line 40
    sget-object v3, LB1/p;->f:LB1/p;

    .line 41
    .line 42
    iget-object v3, v3, LB1/p;->e:Ljava/util/Random;

    .line 43
    .line 44
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/Lq;->f:Lcom/google/android/gms/internal/ads/cg;

    .line 45
    .line 46
    invoke-virtual {v4, v2, v3}, Lcom/google/android/gms/internal/ads/cg;->a(Ljava/lang/String;Ljava/util/Random;)LW2/a;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    goto :goto_1

    .line 51
    :cond_0
    invoke-static {v2}, Lcom/google/android/gms/internal/ads/At;->Q(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Tv;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    :goto_1
    new-instance v3, LE1/h;

    .line 56
    .line 57
    invoke-direct {v3, p1, p0}, LE1/h;-><init>(ILjava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    sget-object v4, Lcom/google/android/gms/internal/ads/Bd;->a:Lcom/google/android/gms/internal/ads/Ad;

    .line 61
    .line 62
    new-instance v5, Lcom/google/android/gms/internal/ads/Rv;

    .line 63
    .line 64
    const/4 v6, 0x0

    .line 65
    invoke-direct {v5, v6, v2, v3}, Lcom/google/android/gms/internal/ads/Rv;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-interface {v2, v5, v4}, LW2/a;->a(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    return-void
    .line 73
.end method
