.class public final Lk3/a;
.super Lf3/d;
.source "SourceFile"


# instance fields
.field public b:[B

.field public c:J


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lf3/d;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lf3/e;->a:[B

    .line 5
    .line 6
    iput-object v0, p0, Lk3/a;->b:[B

    .line 7
    .line 8
    const-wide/16 v0, 0x0

    .line 9
    .line 10
    iput-wide v0, p0, Lk3/a;->c:J

    .line 11
    .line 12
    const/4 v0, -0x1

    .line 13
    iput v0, p0, Lf3/d;->a:I

    .line 14
    .line 15
    return-void
    .line 16
    .line 17
    .line 18
    .line 19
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
.method public final a()I
    .locals 5

    .line 1
    iget-object v0, p0, Lk3/a;->b:[B

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v1}, Lf3/a;->i(I)I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    array-length v2, v0

    .line 9
    invoke-static {v2}, Lf3/a;->g(I)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    array-length v0, v0

    .line 14
    add-int/2addr v2, v0

    .line 15
    add-int/2addr v2, v1

    .line 16
    const/4 v0, 0x2

    .line 17
    iget-wide v3, p0, Lk3/a;->c:J

    .line 18
    .line 19
    invoke-static {v0, v3, v4}, Lf3/a;->e(IJ)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    add-int/2addr v0, v2

    .line 24
    return v0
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

.method public final b(Lcom/google/android/gms/internal/ads/f0;)Lf3/d;
    .locals 2

    .line 1
    :cond_0
    :goto_0
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/f0;->i()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    const/16 v1, 0xa

    .line 8
    .line 9
    if-eq v0, v1, :cond_2

    .line 10
    .line 11
    const/16 v1, 0x10

    .line 12
    .line 13
    if-eq v0, v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Lcom/google/android/gms/internal/ads/f0;->j(I)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/f0;->b()J

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    iput-wide v0, p0, Lk3/a;->c:J

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/f0;->a()[B

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lk3/a;->b:[B

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    :goto_1
    return-object p0
    .line 37
    .line 38
    .line 39
.end method

.method public final e(Lf3/a;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lk3/a;->b:[B

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {p1, v1, v0}, Lf3/a;->m(I[B)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x2

    .line 8
    iget-wide v1, p0, Lk3/a;->c:J

    .line 9
    .line 10
    invoke-virtual {p1, v0, v1, v2}, Lf3/a;->p(IJ)V

    .line 11
    .line 12
    .line 13
    return-void
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
