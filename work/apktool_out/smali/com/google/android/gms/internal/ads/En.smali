.class public final Lcom/google/android/gms/internal/ads/En;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/yC;


# instance fields
.field public final synthetic a:I

.field public final b:Lcom/google/android/gms/internal/ads/xC;

.field public final c:Lcom/google/android/gms/internal/ads/zC;

.field public final d:Lcom/google/android/gms/internal/ads/mf;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/ads/xC;Lcom/google/android/gms/internal/ads/mf;Lcom/google/android/gms/internal/ads/zC;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lcom/google/android/gms/internal/ads/En;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/En;->b:Lcom/google/android/gms/internal/ads/xC;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/En;->d:Lcom/google/android/gms/internal/ads/mf;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/En;->c:Lcom/google/android/gms/internal/ads/zC;

    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/ads/xC;Lcom/google/android/gms/internal/ads/zC;Lcom/google/android/gms/internal/ads/mf;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lcom/google/android/gms/internal/ads/En;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/En;->b:Lcom/google/android/gms/internal/ads/xC;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/En;->c:Lcom/google/android/gms/internal/ads/zC;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/En;->d:Lcom/google/android/gms/internal/ads/mf;

    return-void
.end method


# virtual methods
.method public final e()Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/En;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/En;->b:Lcom/google/android/gms/internal/ads/xC;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/xC;->e()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/content/Context;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/En;->c:Lcom/google/android/gms/internal/ads/zC;

    .line 15
    .line 16
    iget-object v1, v1, Lcom/google/android/gms/internal/ads/zC;->a:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v1, Lcom/google/android/gms/internal/ads/pf;

    .line 19
    .line 20
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/En;->d:Lcom/google/android/gms/internal/ads/mf;

    .line 21
    .line 22
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/mf;->a()LE1/a;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    new-instance v3, Lcom/google/android/gms/internal/ads/zn;

    .line 27
    .line 28
    invoke-direct {v3, v0, v1, v2}, Lcom/google/android/gms/internal/ads/zn;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/ads/pf;LE1/a;)V

    .line 29
    .line 30
    .line 31
    return-object v3

    .line 32
    :pswitch_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/En;->b:Lcom/google/android/gms/internal/ads/xC;

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/xC;->e()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Landroid/content/Context;

    .line 39
    .line 40
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/En;->d:Lcom/google/android/gms/internal/ads/mf;

    .line 41
    .line 42
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/mf;->a()LE1/a;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/En;->c:Lcom/google/android/gms/internal/ads/zC;

    .line 47
    .line 48
    iget-object v2, v2, Lcom/google/android/gms/internal/ads/zC;->a:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v2, Lcom/google/android/gms/internal/ads/Df;

    .line 51
    .line 52
    sget-object v3, Lcom/google/android/gms/internal/ads/Bd;->a:Lcom/google/android/gms/internal/ads/Ad;

    .line 53
    .line 54
    invoke-static {v3}, Lcom/google/android/gms/internal/ads/Ct;->C(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    new-instance v4, Lcom/google/android/gms/internal/ads/zn;

    .line 58
    .line 59
    invoke-direct {v4, v0, v1, v2, v3}, Lcom/google/android/gms/internal/ads/zn;-><init>(Landroid/content/Context;LE1/a;Lcom/google/android/gms/internal/ads/Df;Lcom/google/android/gms/internal/ads/Wv;)V

    .line 60
    .line 61
    .line 62
    return-object v4

    .line 63
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
