.class public final Lcom/google/android/gms/internal/ads/Cg;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/yC;


# instance fields
.field public final synthetic a:I

.field public final b:Lcom/google/android/gms/internal/ads/xC;

.field public final c:Lcom/google/android/gms/internal/ads/mf;

.field public final d:Lcom/google/android/gms/internal/ads/ah;

.field public final e:Lcom/google/android/gms/internal/ads/Ah;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/xC;Lcom/google/android/gms/internal/ads/mf;Lcom/google/android/gms/internal/ads/ah;Lcom/google/android/gms/internal/ads/Ah;I)V
    .locals 0

    .line 1
    iput p5, p0, Lcom/google/android/gms/internal/ads/Cg;->a:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Cg;->b:Lcom/google/android/gms/internal/ads/xC;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/Cg;->c:Lcom/google/android/gms/internal/ads/mf;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/Cg;->d:Lcom/google/android/gms/internal/ads/ah;

    iput-object p4, p0, Lcom/google/android/gms/internal/ads/Cg;->e:Lcom/google/android/gms/internal/ads/Ah;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final e()Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/Cg;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Cg;->b:Lcom/google/android/gms/internal/ads/xC;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/xC;->e()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    move-object v2, v0

    .line 13
    check-cast v2, Landroid/content/Context;

    .line 14
    .line 15
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Cg;->c:Lcom/google/android/gms/internal/ads/mf;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/mf;->a()LE1/a;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Cg;->d:Lcom/google/android/gms/internal/ads/ah;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/ah;->a()Lcom/google/android/gms/internal/ads/zq;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Cg;->e:Lcom/google/android/gms/internal/ads/Ah;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Ah;->a()Lcom/google/android/gms/internal/ads/Iq;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    new-instance v0, Lcom/google/android/gms/internal/ads/Oi;

    .line 34
    .line 35
    new-instance v1, Lcom/google/android/gms/internal/ads/zg;

    .line 36
    .line 37
    const/4 v6, 0x1

    .line 38
    invoke-direct/range {v1 .. v6}, Lcom/google/android/gms/internal/ads/zg;-><init>(Landroid/content/Context;LE1/a;Lcom/google/android/gms/internal/ads/zq;Lcom/google/android/gms/internal/ads/Iq;I)V

    .line 39
    .line 40
    .line 41
    sget-object v2, Lcom/google/android/gms/internal/ads/Bd;->f:Lcom/google/android/gms/internal/ads/Ad;

    .line 42
    .line 43
    invoke-direct {v0, v1, v2}, Lcom/google/android/gms/internal/ads/Oi;-><init>(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    .line 44
    .line 45
    .line 46
    return-object v0

    .line 47
    :pswitch_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Cg;->b:Lcom/google/android/gms/internal/ads/xC;

    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/xC;->e()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    move-object v2, v0

    .line 54
    check-cast v2, Landroid/content/Context;

    .line 55
    .line 56
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Cg;->c:Lcom/google/android/gms/internal/ads/mf;

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/mf;->a()LE1/a;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Cg;->d:Lcom/google/android/gms/internal/ads/ah;

    .line 63
    .line 64
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/ah;->a()Lcom/google/android/gms/internal/ads/zq;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Cg;->e:Lcom/google/android/gms/internal/ads/Ah;

    .line 69
    .line 70
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Ah;->a()Lcom/google/android/gms/internal/ads/Iq;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    new-instance v0, Lcom/google/android/gms/internal/ads/Oi;

    .line 75
    .line 76
    new-instance v1, Lcom/google/android/gms/internal/ads/zg;

    .line 77
    .line 78
    const/4 v6, 0x0

    .line 79
    invoke-direct/range {v1 .. v6}, Lcom/google/android/gms/internal/ads/zg;-><init>(Landroid/content/Context;LE1/a;Lcom/google/android/gms/internal/ads/zq;Lcom/google/android/gms/internal/ads/Iq;I)V

    .line 80
    .line 81
    .line 82
    sget-object v2, Lcom/google/android/gms/internal/ads/Bd;->f:Lcom/google/android/gms/internal/ads/Ad;

    .line 83
    .line 84
    invoke-direct {v0, v1, v2}, Lcom/google/android/gms/internal/ads/Oi;-><init>(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    .line 85
    .line 86
    .line 87
    return-object v0

    .line 88
    nop

    .line 89
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
