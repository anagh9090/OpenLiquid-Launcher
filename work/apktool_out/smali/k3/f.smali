.class public final Lk3/f;
.super Lf3/d;
.source "SourceFile"


# instance fields
.field public b:I

.field public c:[B


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lf3/d;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lk3/f;->b:I

    .line 6
    .line 7
    sget-object v0, Lf3/e;->a:[B

    .line 8
    .line 9
    iput-object v0, p0, Lk3/f;->c:[B

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    iput v0, p0, Lf3/d;->a:I

    .line 13
    .line 14
    return-void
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
.end method


# virtual methods
.method public final a()I
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iget v1, p0, Lk3/f;->b:I

    .line 3
    .line 4
    invoke-static {v0, v1}, Lf3/a;->c(II)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iget-object v1, p0, Lk3/f;->c:[B

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    invoke-static {v2}, Lf3/a;->i(I)I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    array-length v3, v1

    .line 16
    invoke-static {v3}, Lf3/a;->g(I)I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    array-length v1, v1

    .line 21
    add-int/2addr v3, v1

    .line 22
    add-int/2addr v3, v2

    .line 23
    add-int/2addr v3, v0

    .line 24
    return v3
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
    const/16 v1, 0x8

    .line 8
    .line 9
    if-eq v0, v1, :cond_2

    .line 10
    .line 11
    const/16 v1, 0x12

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
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/f0;->a()[B

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lk3/f;->c:[B

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/f0;->g()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iput v0, p0, Lk3/f;->b:I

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
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iget v1, p0, Lk3/f;->b:I

    .line 3
    .line 4
    invoke-virtual {p1, v0, v1}, Lf3/a;->o(II)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x2

    .line 8
    iget-object v1, p0, Lk3/f;->c:[B

    .line 9
    .line 10
    invoke-virtual {p1, v0, v1}, Lf3/a;->m(I[B)V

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
