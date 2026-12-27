.class public final Lcom/google/android/gms/internal/ads/ke;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:I

.field public final synthetic m:I

.field public final synthetic n:Ljava/lang/Object;

.field public final synthetic o:Ljava/io/Serializable;

.field public final synthetic p:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;III)V
    .locals 0

    .line 1
    iput p6, p0, Lcom/google/android/gms/internal/ads/ke;->k:I

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/ke;->n:Ljava/lang/Object;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/ke;->o:Ljava/io/Serializable;

    iput p4, p0, Lcom/google/android/gms/internal/ads/ke;->l:I

    iput p5, p0, Lcom/google/android/gms/internal/ads/ke;->m:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ke;->p:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/ke;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ke;->p:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/anagh/openliquid/internal/r2;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/ke;->n:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lcom/anagh/openliquid/internal/l2;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/r2;->n(Lcom/anagh/openliquid/internal/l2;)Lcom/anagh/openliquid/internal/l2;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget v1, p0, Lcom/google/android/gms/internal/ads/ke;->m:I

    .line 21
    .line 22
    iget v2, p0, Lcom/google/android/gms/internal/ads/ke;->l:I

    .line 23
    .line 24
    add-int/2addr v1, v2

    .line 25
    const/4 v3, 0x0

    .line 26
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/ke;->o:Ljava/io/Serializable;

    .line 27
    .line 28
    check-cast v4, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-interface {v0, v4, v2, v1, v3}, Lcom/anagh/openliquid/internal/l2;->bindItems(Ljava/util/ArrayList;IIZ)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void

    .line 34
    :pswitch_0
    new-instance v0, Ljava/util/HashMap;

    .line 35
    .line 36
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v1, "event"

    .line 40
    .line 41
    const-string v2, "precacheProgress"

    .line 42
    .line 43
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    const-string v1, "src"

    .line 47
    .line 48
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/ke;->n:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v2, Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    const-string v1, "cachedSrc"

    .line 56
    .line 57
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/ke;->o:Ljava/io/Serializable;

    .line 58
    .line 59
    check-cast v2, Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    iget v1, p0, Lcom/google/android/gms/internal/ads/ke;->l:I

    .line 65
    .line 66
    invoke-static {v1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    const-string v2, "bytesLoaded"

    .line 71
    .line 72
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    iget v1, p0, Lcom/google/android/gms/internal/ads/ke;->m:I

    .line 76
    .line 77
    invoke-static {v1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    const-string v2, "totalBytes"

    .line 82
    .line 83
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    const-string v1, "cacheReady"

    .line 87
    .line 88
    const-string v2, "0"

    .line 89
    .line 90
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/ke;->p:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v1, Lcom/google/android/gms/internal/ads/qe;

    .line 96
    .line 97
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/ads/pe;->h(Lcom/google/android/gms/internal/ads/pe;Ljava/util/HashMap;)V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method
