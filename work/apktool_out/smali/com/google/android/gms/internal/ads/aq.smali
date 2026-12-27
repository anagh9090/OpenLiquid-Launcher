.class public final synthetic Lcom/google/android/gms/internal/ads/aq;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/google/android/gms/internal/ads/bq;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/bq;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/google/android/gms/internal/ads/aq;->k:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/aq;->l:Lcom/google/android/gms/internal/ads/bq;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/aq;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/aq;->l:Lcom/google/android/gms/internal/ads/bq;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x6

    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-static {v1, v2, v2}, Lcom/google/android/gms/internal/ads/K;->G(ILjava/lang/String;LB1/A0;)LB1/A0;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/bq;->d:Lcom/google/android/gms/internal/ads/Ao;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/Ao;->z0(LB1/A0;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/aq;->l:Lcom/google/android/gms/internal/ads/bq;

    .line 24
    .line 25
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/bq;->d:Lcom/google/android/gms/internal/ads/Ao;

    .line 26
    .line 27
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/bq;->n:LB1/A0;

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/Ao;->z0(LB1/A0;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
