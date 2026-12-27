.class public final synthetic Lcom/google/android/gms/internal/ads/pr;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/zi;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/google/android/gms/internal/ads/lr;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/lr;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/google/android/gms/internal/ads/pr;->k:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/pr;->l:Lcom/google/android/gms/internal/ads/lr;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final k(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/pr;->k:I

    .line 2
    .line 3
    check-cast p1, Lcom/google/android/gms/internal/ads/sr;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/pr;->l:Lcom/google/android/gms/internal/ads/lr;

    .line 9
    .line 10
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/lr;->k:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lcom/google/android/gms/internal/ads/or;

    .line 13
    .line 14
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/lr;->l:Ljava/lang/String;

    .line 15
    .line 16
    invoke-interface {p1, v1, v0}, Lcom/google/android/gms/internal/ads/sr;->p(Lcom/google/android/gms/internal/ads/or;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/pr;->l:Lcom/google/android/gms/internal/ads/lr;

    .line 21
    .line 22
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/lr;->k:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, Lcom/google/android/gms/internal/ads/or;

    .line 25
    .line 26
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/lr;->l:Ljava/lang/String;

    .line 27
    .line 28
    invoke-interface {p1, v1, v0}, Lcom/google/android/gms/internal/ads/sr;->w(Lcom/google/android/gms/internal/ads/or;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
