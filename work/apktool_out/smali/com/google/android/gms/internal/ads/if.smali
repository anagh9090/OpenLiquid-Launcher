.class public final Lcom/google/android/gms/internal/ads/if;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/yC;


# instance fields
.field public final synthetic a:I

.field public final b:Lcom/google/android/gms/internal/ads/ff;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/ff;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/google/android/gms/internal/ads/if;->a:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/if;->b:Lcom/google/android/gms/internal/ads/ff;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final e()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/if;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/if;->b:Lcom/google/android/gms/internal/ads/ff;

    .line 7
    .line 8
    iget-wide v0, v0, Lcom/google/android/gms/internal/ads/ff;->c:J

    .line 9
    .line 10
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0

    .line 15
    :pswitch_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/if;->b:Lcom/google/android/gms/internal/ads/ff;

    .line 16
    .line 17
    sget-object v1, LA1/r;->A:LA1/r;

    .line 18
    .line 19
    iget-object v1, v1, LA1/r;->c:Lcom/google/android/gms/ads/internal/util/J;

    .line 20
    .line 21
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/ff;->a:LE1/a;

    .line 22
    .line 23
    iget-object v2, v2, LE1/a;->k:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/ff;->b:Landroid/content/Context;

    .line 26
    .line 27
    invoke-virtual {v1, v0, v2}, Lcom/google/android/gms/ads/internal/util/J;->w(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Ct;->C(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    return-object v0

    .line 35
    :pswitch_1
    new-instance v0, LA1/h;

    .line 36
    .line 37
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/if;->b:Lcom/google/android/gms/internal/ads/ff;

    .line 38
    .line 39
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/ff;->b:Landroid/content/Context;

    .line 40
    .line 41
    iget-object v1, v1, Lcom/google/android/gms/internal/ads/ff;->a:LE1/a;

    .line 42
    .line 43
    invoke-direct {v0, v2, v1}, LA1/h;-><init>(Landroid/content/Context;LE1/a;)V

    .line 44
    .line 45
    .line 46
    return-object v0

    .line 47
    :pswitch_2
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/if;->b:Lcom/google/android/gms/internal/ads/ff;

    .line 48
    .line 49
    new-instance v1, Lcom/google/android/gms/internal/ads/cs;

    .line 50
    .line 51
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/ff;->b:Landroid/content/Context;

    .line 52
    .line 53
    const/4 v2, 0x2

    .line 54
    invoke-direct {v1, v0, v2}, Lcom/google/android/gms/internal/ads/cs;-><init>(Landroid/content/Context;I)V

    .line 55
    .line 56
    .line 57
    return-object v1

    .line 58
    :pswitch_3
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/if;->b:Lcom/google/android/gms/internal/ads/ff;

    .line 59
    .line 60
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/ff;->d:Ljava/lang/ref/WeakReference;

    .line 61
    .line 62
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Ct;->C(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    return-object v0

    .line 66
    nop

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
