.class public final synthetic Lcom/google/android/gms/internal/ads/T9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/google/android/gms/internal/ads/V9;

.field public final synthetic m:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/V9;Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/google/android/gms/internal/ads/T9;->k:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/T9;->l:Lcom/google/android/gms/internal/ads/V9;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/T9;->m:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/T9;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/T9;->l:Lcom/google/android/gms/internal/ads/V9;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/V9;->k:Lcom/google/android/gms/internal/ads/Qe;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/Qe;->k:Lcom/google/android/gms/internal/ads/Se;

    .line 11
    .line 12
    const-string v1, "text/html"

    .line 13
    .line 14
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/T9;->m:Ljava/lang/String;

    .line 15
    .line 16
    const-string v3, "UTF-8"

    .line 17
    .line 18
    invoke-virtual {v0, v2, v1, v3}, Lcom/google/android/gms/internal/ads/Se;->loadData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/T9;->l:Lcom/google/android/gms/internal/ads/V9;

    .line 23
    .line 24
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/V9;->k:Lcom/google/android/gms/internal/ads/Qe;

    .line 25
    .line 26
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/Qe;->k:Lcom/google/android/gms/internal/ads/Se;

    .line 27
    .line 28
    const-string v1, "text/html"

    .line 29
    .line 30
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/T9;->m:Ljava/lang/String;

    .line 31
    .line 32
    const-string v3, "UTF-8"

    .line 33
    .line 34
    invoke-virtual {v0, v2, v1, v3}, Lcom/google/android/gms/internal/ads/Se;->loadData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/T9;->l:Lcom/google/android/gms/internal/ads/V9;

    .line 39
    .line 40
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/V9;->k:Lcom/google/android/gms/internal/ads/Qe;

    .line 41
    .line 42
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/T9;->m:Ljava/lang/String;

    .line 43
    .line 44
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/Qe;->k:Lcom/google/android/gms/internal/ads/Se;

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/Se;->K(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :pswitch_2
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/T9;->l:Lcom/google/android/gms/internal/ads/V9;

    .line 51
    .line 52
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/V9;->k:Lcom/google/android/gms/internal/ads/Qe;

    .line 53
    .line 54
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/Qe;->k:Lcom/google/android/gms/internal/ads/Se;

    .line 55
    .line 56
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/T9;->m:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/Se;->loadUrl(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    nop

    .line 63
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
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
