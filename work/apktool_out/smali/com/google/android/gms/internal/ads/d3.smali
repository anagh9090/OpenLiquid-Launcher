.class public final Lcom/google/android/gms/internal/ads/d3;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lcom/google/android/gms/internal/ads/M2;

.field public final b:Lcom/google/android/gms/internal/ads/op;

.field public final c:Lcom/google/android/gms/internal/ads/d0;

.field public d:Z

.field public e:Z

.field public f:Z


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/ads/M2;Lcom/google/android/gms/internal/ads/op;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/d3;->a:Lcom/google/android/gms/internal/ads/M2;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/d3;->b:Lcom/google/android/gms/internal/ads/op;

    new-instance p1, Lcom/google/android/gms/internal/ads/d0;

    const/16 p2, 0x40

    new-array v0, p2, [B

    invoke-direct {p1, p2, v0}, Lcom/google/android/gms/internal/ads/d0;-><init>(I[B)V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/d3;->c:Lcom/google/android/gms/internal/ads/d0;

    return-void
.end method
