.class public final synthetic Lcom/google/android/gms/internal/ads/GD;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/Ul;
.implements Lcom/google/android/gms/internal/ads/aF;


# instance fields
.field public final synthetic k:Lcom/google/android/gms/internal/ads/A0;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/A0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/GD;->k:Lcom/google/android/gms/internal/ads/A0;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/DD;Lcom/google/android/gms/internal/ads/A0;Lcom/google/android/gms/internal/ads/LC;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/GD;->k:Lcom/google/android/gms/internal/ads/A0;

    return-void
.end method


# virtual methods
.method public k(Ljava/lang/Object;)I
    .locals 5

    check-cast p1, Lcom/google/android/gms/internal/ads/OE;

    sget-object v0, Lcom/google/android/gms/internal/ads/bF;->a:Ljava/util/regex/Pattern;

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/GD;->k:Lcom/google/android/gms/internal/ads/A0;

    iget-object v1, v0, Lcom/google/android/gms/internal/ads/A0;->m:Ljava/lang/String;

    iget-object v2, p1, Lcom/google/android/gms/internal/ads/OE;->b:Ljava/lang/String;

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-nez v1, :cond_1

    .line 3
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/bF;->b(Lcom/google/android/gms/internal/ads/A0;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v1, 0x1

    :goto_1
    if-eqz v1, :cond_2

    .line 4
    invoke-virtual {p1, v0, v4}, Lcom/google/android/gms/internal/ads/OE;->i(Lcom/google/android/gms/internal/ads/A0;Z)Z

    move-result p1

    if-eqz p1, :cond_2

    return v3

    :cond_2
    return v4
.end method

.method public k(Ljava/lang/Object;)V
    .locals 1

    check-cast p1, Lcom/google/android/gms/internal/ads/ED;

    .line 5
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/GD;->k:Lcom/google/android/gms/internal/ads/A0;

    invoke-interface {p1, v0}, Lcom/google/android/gms/internal/ads/ED;->d(Lcom/google/android/gms/internal/ads/A0;)V

    return-void
.end method
