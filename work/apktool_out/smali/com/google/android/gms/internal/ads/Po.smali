.class public final Lcom/google/android/gms/internal/ads/Po;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/Gp;


# instance fields
.field public final synthetic a:I

.field public final b:Lcom/google/android/gms/internal/ads/Ad;

.field public final c:Lcom/google/android/gms/internal/ads/Iq;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/Ad;Lcom/google/android/gms/internal/ads/Iq;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/google/android/gms/internal/ads/Po;->a:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Po;->b:Lcom/google/android/gms/internal/ads/Ad;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/Po;->c:Lcom/google/android/gms/internal/ads/Iq;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/Po;->a:I

    packed-switch v0, :pswitch_data_0

    const/16 v0, 0x15

    return v0

    :pswitch_0
    const/4 v0, 0x5

    return v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final e()LW2/a;
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/Po;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/google/android/gms/internal/ads/td;

    .line 7
    .line 8
    const/16 v1, 0x10

    .line 9
    .line 10
    invoke-direct {v0, v1, p0}, Lcom/google/android/gms/internal/ads/td;-><init>(ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/Po;->b:Lcom/google/android/gms/internal/ads/Ad;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/Ad;->c(Ljava/util/concurrent/Callable;)LW2/a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :pswitch_0
    new-instance v0, Lcom/google/android/gms/internal/ads/td;

    .line 21
    .line 22
    const/4 v1, 0x6

    .line 23
    invoke-direct {v0, v1, p0}, Lcom/google/android/gms/internal/ads/td;-><init>(ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/Po;->b:Lcom/google/android/gms/internal/ads/Ad;

    .line 27
    .line 28
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/Ad;->c(Ljava/util/concurrent/Callable;)LW2/a;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    return-object v0

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
