.class public final Lcom/google/android/gms/internal/ads/UE;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final e:Lcom/google/android/gms/internal/ads/UE;


# instance fields
.field public final a:J

.field public final b:J

.field public final c:J

.field public final d:Lcom/google/android/gms/internal/ads/s1;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, Lcom/google/android/gms/internal/ads/UE;

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    move-wide v3, v1

    move-wide v5, v1

    invoke-direct/range {v0 .. v6}, Lcom/google/android/gms/internal/ads/UE;-><init>(JJJ)V

    sput-object v0, Lcom/google/android/gms/internal/ads/UE;->e:Lcom/google/android/gms/internal/ads/UE;

    return-void
.end method

.method public constructor <init>(JJJ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lcom/google/android/gms/internal/ads/UE;->a:J

    iput-wide p3, p0, Lcom/google/android/gms/internal/ads/UE;->b:J

    iput-wide p5, p0, Lcom/google/android/gms/internal/ads/UE;->c:J

    new-instance p1, Lcom/google/android/gms/internal/ads/s1;

    invoke-direct {p1}, Lcom/google/android/gms/internal/ads/s1;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/UE;->d:Lcom/google/android/gms/internal/ads/s1;

    return-void
.end method
