.class public final synthetic Lcom/google/android/gms/internal/ads/bj;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/google/android/gms/internal/ads/Ie;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/Ie;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/google/android/gms/internal/ads/bj;->k:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/bj;->l:Lcom/google/android/gms/internal/ads/Ie;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/bj;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/bj;->l:Lcom/google/android/gms/internal/ads/Ie;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/Ie;->destroy()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    new-instance v0, Lr/e;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {v0, v1}, Lr/j;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/bj;->l:Lcom/google/android/gms/internal/ads/Ie;

    .line 19
    .line 20
    const-string v2, "onSdkImpression"

    .line 21
    .line 22
    invoke-interface {v1, v2, v0}, Lcom/google/android/gms/internal/ads/R9;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/bj;->l:Lcom/google/android/gms/internal/ads/Ie;

    .line 27
    .line 28
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/Ie;->destroy()V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
