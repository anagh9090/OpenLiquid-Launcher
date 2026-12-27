.class public final synthetic Lcom/google/android/gms/internal/ads/yp;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Lcom/google/android/gms/internal/ads/Ap;

.field public final synthetic l:Lcom/google/android/gms/internal/ads/gb;

.field public final synthetic m:Landroid/os/Bundle;

.field public final synthetic n:Ljava/util/List;

.field public final synthetic o:Lcom/google/android/gms/internal/ads/to;

.field public final synthetic p:Lcom/google/android/gms/internal/ads/Cd;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/Ap;Lcom/google/android/gms/internal/ads/gb;Landroid/os/Bundle;Ljava/util/List;Lcom/google/android/gms/internal/ads/to;Lcom/google/android/gms/internal/ads/Cd;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/yp;->k:Lcom/google/android/gms/internal/ads/Ap;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/yp;->l:Lcom/google/android/gms/internal/ads/gb;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/yp;->m:Landroid/os/Bundle;

    iput-object p4, p0, Lcom/google/android/gms/internal/ads/yp;->n:Ljava/util/List;

    iput-object p5, p0, Lcom/google/android/gms/internal/ads/yp;->o:Lcom/google/android/gms/internal/ads/to;

    iput-object p6, p0, Lcom/google/android/gms/internal/ads/yp;->p:Lcom/google/android/gms/internal/ads/Cd;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/yp;->l:Lcom/google/android/gms/internal/ads/gb;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/yp;->m:Landroid/os/Bundle;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/yp;->n:Ljava/util/List;

    .line 6
    .line 7
    iget-object v6, p0, Lcom/google/android/gms/internal/ads/yp;->o:Lcom/google/android/gms/internal/ads/to;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/yp;->k:Lcom/google/android/gms/internal/ads/Ap;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-object v4, v1

    .line 15
    :try_start_0
    new-instance v1, Ld2/b;

    .line 16
    .line 17
    iget-object v5, v2, Lcom/google/android/gms/internal/ads/Ap;->d:Landroid/content/Context;

    .line 18
    .line 19
    invoke-direct {v1, v5}, Ld2/b;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    const/4 v5, 0x0

    .line 23
    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    check-cast v4, Landroid/os/Bundle;

    .line 28
    .line 29
    iget-object v5, v2, Lcom/google/android/gms/internal/ads/Ap;->e:Lcom/google/android/gms/internal/ads/Iq;

    .line 30
    .line 31
    iget-object v5, v5, Lcom/google/android/gms/internal/ads/Iq;->e:LB1/Y0;

    .line 32
    .line 33
    iget-object v2, v2, Lcom/google/android/gms/internal/ads/Ap;->i:Ljava/lang/String;

    .line 34
    .line 35
    invoke-interface/range {v0 .. v6}, Lcom/google/android/gms/internal/ads/gb;->m0(Ld2/a;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;LB1/Y0;Lcom/google/android/gms/internal/ads/ib;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :catch_0
    move-exception v0

    .line 40
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/yp;->p:Lcom/google/android/gms/internal/ads/Cd;

    .line 41
    .line 42
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/Cd;->c(Ljava/lang/Throwable;)Z

    .line 43
    .line 44
    .line 45
    return-void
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
