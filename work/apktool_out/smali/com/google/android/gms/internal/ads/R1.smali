.class public abstract Lcom/google/android/gms/internal/ads/R1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lcom/google/android/gms/internal/ads/N1;

.field public b:Lcom/google/android/gms/internal/ads/b0;

.field public c:Lcom/google/android/gms/internal/ads/H;

.field public d:Lcom/google/android/gms/internal/ads/P1;

.field public e:J

.field public f:J

.field public g:J

.field public h:I

.field public i:I

.field public j:Lcom/google/android/gms/internal/ads/Ob;

.field public k:J

.field public l:Z

.field public m:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/google/android/gms/internal/ads/N1;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/google/android/gms/internal/ads/N1;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/R1;->a:Lcom/google/android/gms/internal/ads/N1;

    .line 10
    .line 11
    new-instance v0, Lcom/google/android/gms/internal/ads/Ob;

    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/ads/Ob;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/R1;->j:Lcom/google/android/gms/internal/ads/Ob;

    .line 18
    .line 19
    return-void
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method


# virtual methods
.method public abstract a(Lcom/google/android/gms/internal/ads/fo;)J
.end method

.method public b(Z)V
    .locals 4

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    new-instance p1, Lcom/google/android/gms/internal/ads/Ob;

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    invoke-direct {p1, v2}, Lcom/google/android/gms/internal/ads/Ob;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/R1;->j:Lcom/google/android/gms/internal/ads/Ob;

    .line 12
    .line 13
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/R1;->f:J

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    :goto_0
    iput p1, p0, Lcom/google/android/gms/internal/ads/R1;->h:I

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const/4 p1, 0x1

    .line 20
    goto :goto_0

    .line 21
    :goto_1
    const-wide/16 v2, -0x1

    .line 22
    .line 23
    iput-wide v2, p0, Lcom/google/android/gms/internal/ads/R1;->e:J

    .line 24
    .line 25
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/R1;->g:J

    .line 26
    .line 27
    return-void
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public abstract c(Lcom/google/android/gms/internal/ads/fo;JLcom/google/android/gms/internal/ads/Ob;)Z
.end method

.method public d(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/google/android/gms/internal/ads/R1;->g:J

    return-void
.end method
