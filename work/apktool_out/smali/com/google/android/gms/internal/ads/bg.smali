.class public final synthetic Lcom/google/android/gms/internal/ads/bg;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/google/android/gms/internal/ads/Nr;

.field public final synthetic m:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/Nr;Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/google/android/gms/internal/ads/bg;->k:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/bg;->l:Lcom/google/android/gms/internal/ads/Nr;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/bg;->m:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/bg;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/bg;->l:Lcom/google/android/gms/internal/ads/Nr;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/Nr;->c:LE1/m;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/bg;->m:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, LE1/m;->e(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/bg;->m:Ljava/lang/String;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/bg;->l:Lcom/google/android/gms/internal/ads/Nr;

    .line 20
    .line 21
    invoke-virtual {v2, v0, v1}, Lcom/google/android/gms/internal/ads/Nr;->a(Ljava/lang/String;Lcom/google/android/gms/internal/ads/yr;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method
