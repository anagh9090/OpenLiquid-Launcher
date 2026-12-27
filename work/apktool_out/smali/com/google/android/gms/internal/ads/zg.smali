.class public final synthetic Lcom/google/android/gms/internal/ads/zg;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/Vh;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Landroid/content/Context;

.field public final synthetic m:LE1/a;

.field public final synthetic n:Lcom/google/android/gms/internal/ads/zq;

.field public final synthetic o:Lcom/google/android/gms/internal/ads/Iq;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;LE1/a;Lcom/google/android/gms/internal/ads/zq;Lcom/google/android/gms/internal/ads/Iq;I)V
    .locals 0

    .line 1
    iput p5, p0, Lcom/google/android/gms/internal/ads/zg;->k:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/zg;->l:Landroid/content/Context;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/zg;->m:LE1/a;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/zg;->n:Lcom/google/android/gms/internal/ads/zq;

    iput-object p4, p0, Lcom/google/android/gms/internal/ads/zg;->o:Lcom/google/android/gms/internal/ads/Iq;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a0()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/zg;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object v0, LA1/r;->A:LA1/r;

    .line 7
    .line 8
    iget-object v0, v0, LA1/r;->m:LB1/E0;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zg;->m:LE1/a;

    .line 11
    .line 12
    iget-object v1, v1, LE1/a;->k:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/zg;->n:Lcom/google/android/gms/internal/ads/zq;

    .line 15
    .line 16
    iget-object v2, v2, Lcom/google/android/gms/internal/ads/zq;->C:Lorg/json/JSONObject;

    .line 17
    .line 18
    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/zg;->o:Lcom/google/android/gms/internal/ads/Iq;

    .line 23
    .line 24
    iget-object v3, v3, Lcom/google/android/gms/internal/ads/Iq;->f:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/zg;->l:Landroid/content/Context;

    .line 27
    .line 28
    invoke-virtual {v0, v4, v1, v2, v3}, LB1/E0;->l(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :pswitch_0
    sget-object v0, LA1/r;->A:LA1/r;

    .line 33
    .line 34
    iget-object v0, v0, LA1/r;->m:LB1/E0;

    .line 35
    .line 36
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/zg;->m:LE1/a;

    .line 37
    .line 38
    iget-object v1, v1, LE1/a;->k:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/zg;->n:Lcom/google/android/gms/internal/ads/zq;

    .line 41
    .line 42
    iget-object v2, v2, Lcom/google/android/gms/internal/ads/zq;->C:Lorg/json/JSONObject;

    .line 43
    .line 44
    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/zg;->o:Lcom/google/android/gms/internal/ads/Iq;

    .line 49
    .line 50
    iget-object v3, v3, Lcom/google/android/gms/internal/ads/Iq;->f:Ljava/lang/String;

    .line 51
    .line 52
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/zg;->l:Landroid/content/Context;

    .line 53
    .line 54
    invoke-virtual {v0, v4, v1, v2, v3}, LB1/E0;->l(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    nop

    .line 59
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
