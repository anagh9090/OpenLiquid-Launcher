.class public final Lcom/google/android/gms/internal/ads/z8;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lcom/google/android/gms/internal/ads/y8;

.field public final b:Landroid/graphics/drawable/Drawable;

.field public final c:Landroid/net/Uri;

.field public final d:D

.field public final e:I

.field public final f:I


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/ads/y8;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/z8;->a:Lcom/google/android/gms/internal/ads/y8;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    :try_start_0
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/y8;->c()Ld2/a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Ld2/b;->U2(Ld2/a;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Landroid/graphics/drawable/Drawable;
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :goto_0
    move-object p1, v0

    .line 21
    goto :goto_1

    .line 22
    :catch_0
    invoke-static {}, LE1/k;->f()V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :goto_1
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/z8;->b:Landroid/graphics/drawable/Drawable;

    .line 27
    .line 28
    :try_start_1
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/z8;->a:Lcom/google/android/gms/internal/ads/y8;

    .line 29
    .line 30
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/y8;->a()Landroid/net/Uri;

    .line 31
    .line 32
    .line 33
    move-result-object v0
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 34
    goto :goto_2

    .line 35
    :catch_1
    invoke-static {}, LE1/k;->f()V

    .line 36
    .line 37
    .line 38
    :goto_2
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/z8;->c:Landroid/net/Uri;

    .line 39
    .line 40
    :try_start_2
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/z8;->a:Lcom/google/android/gms/internal/ads/y8;

    .line 41
    .line 42
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/y8;->e()D

    .line 43
    .line 44
    .line 45
    move-result-wide v0
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_2

    .line 46
    goto :goto_3

    .line 47
    :catch_2
    invoke-static {}, LE1/k;->f()V

    .line 48
    .line 49
    .line 50
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 51
    .line 52
    :goto_3
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/z8;->d:D

    .line 53
    .line 54
    const/4 p1, -0x1

    .line 55
    :try_start_3
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/z8;->a:Lcom/google/android/gms/internal/ads/y8;

    .line 56
    .line 57
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/y8;->j()I

    .line 58
    .line 59
    .line 60
    move-result v0
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_3

    .line 61
    goto :goto_4

    .line 62
    :catch_3
    invoke-static {}, LE1/k;->f()V

    .line 63
    .line 64
    .line 65
    const/4 v0, -0x1

    .line 66
    :goto_4
    iput v0, p0, Lcom/google/android/gms/internal/ads/z8;->e:I

    .line 67
    .line 68
    :try_start_4
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/z8;->a:Lcom/google/android/gms/internal/ads/y8;

    .line 69
    .line 70
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/y8;->f()I

    .line 71
    .line 72
    .line 73
    move-result p1
    :try_end_4
    .catch Landroid/os/RemoteException; {:try_start_4 .. :try_end_4} :catch_4

    .line 74
    goto :goto_5

    .line 75
    :catch_4
    invoke-static {}, LE1/k;->f()V

    .line 76
    .line 77
    .line 78
    :goto_5
    iput p1, p0, Lcom/google/android/gms/internal/ads/z8;->f:I

    .line 79
    .line 80
    return-void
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
