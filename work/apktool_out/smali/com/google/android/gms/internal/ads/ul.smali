.class public final Lcom/google/android/gms/internal/ads/ul;
.super LB1/w;
.source "SourceFile"


# instance fields
.field public final synthetic k:Lcom/google/android/gms/internal/ads/Yi;

.field public final synthetic l:Lcom/google/android/gms/internal/ads/vl;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/ads/vl;Lcom/google/android/gms/internal/ads/Yi;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/google/android/gms/internal/ads/ul;->k:Lcom/google/android/gms/internal/ads/Yi;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ul;->l:Lcom/google/android/gms/internal/ads/vl;

    .line 4
    .line 5
    invoke-direct {p0}, LB1/w;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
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
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
.end method


# virtual methods
.method public final D(I)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ul;->l:Lcom/google/android/gms/internal/ads/vl;

    .line 2
    .line 3
    iget-wide v0, v0, Lcom/google/android/gms/internal/ads/vl;->a:J

    .line 4
    .line 5
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/ul;->k:Lcom/google/android/gms/internal/ads/Yi;

    .line 6
    .line 7
    new-instance v3, Lcom/google/android/gms/internal/ads/g6;

    .line 8
    .line 9
    const-string v4, "interstitial"

    .line 10
    .line 11
    invoke-direct {v3, v4}, Lcom/google/android/gms/internal/ads/g6;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, v3, Lcom/google/android/gms/internal/ads/g6;->k:Ljava/lang/Object;

    .line 19
    .line 20
    const-string v0, "onAdFailedToLoad"

    .line 21
    .line 22
    iput-object v0, v3, Lcom/google/android/gms/internal/ads/g6;->m:Ljava/lang/Object;

    .line 23
    .line 24
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, v3, Lcom/google/android/gms/internal/ads/g6;->n:Ljava/lang/Object;

    .line 29
    .line 30
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/ads/Yi;->t0(Lcom/google/android/gms/internal/ads/g6;)V

    .line 31
    .line 32
    .line 33
    return-void
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final d()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ul;->l:Lcom/google/android/gms/internal/ads/vl;

    .line 2
    .line 3
    iget-wide v0, v0, Lcom/google/android/gms/internal/ads/vl;->a:J

    .line 4
    .line 5
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/ul;->k:Lcom/google/android/gms/internal/ads/Yi;

    .line 6
    .line 7
    new-instance v3, Lcom/google/android/gms/internal/ads/g6;

    .line 8
    .line 9
    const-string v4, "interstitial"

    .line 10
    .line 11
    invoke-direct {v3, v4}, Lcom/google/android/gms/internal/ads/g6;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, v3, Lcom/google/android/gms/internal/ads/g6;->k:Ljava/lang/Object;

    .line 19
    .line 20
    const-string v0, "onAdLoaded"

    .line 21
    .line 22
    iput-object v0, v3, Lcom/google/android/gms/internal/ads/g6;->m:Ljava/lang/Object;

    .line 23
    .line 24
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/ads/Yi;->t0(Lcom/google/android/gms/internal/ads/g6;)V

    .line 25
    .line 26
    .line 27
    return-void
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final g()V
    .locals 0

    .line 1
    return-void
.end method

.method public final h()V
    .locals 0

    .line 1
    return-void
.end method

.method public final i()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ul;->l:Lcom/google/android/gms/internal/ads/vl;

    .line 2
    .line 3
    iget-wide v0, v0, Lcom/google/android/gms/internal/ads/vl;->a:J

    .line 4
    .line 5
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/ul;->k:Lcom/google/android/gms/internal/ads/Yi;

    .line 6
    .line 7
    new-instance v3, Lcom/google/android/gms/internal/ads/g6;

    .line 8
    .line 9
    const-string v4, "interstitial"

    .line 10
    .line 11
    invoke-direct {v3, v4}, Lcom/google/android/gms/internal/ads/g6;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, v3, Lcom/google/android/gms/internal/ads/g6;->k:Ljava/lang/Object;

    .line 19
    .line 20
    const-string v0, "onAdOpened"

    .line 21
    .line 22
    iput-object v0, v3, Lcom/google/android/gms/internal/ads/g6;->m:Ljava/lang/Object;

    .line 23
    .line 24
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/ads/Yi;->t0(Lcom/google/android/gms/internal/ads/g6;)V

    .line 25
    .line 26
    .line 27
    return-void
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final j()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ul;->l:Lcom/google/android/gms/internal/ads/vl;

    .line 2
    .line 3
    iget-wide v0, v0, Lcom/google/android/gms/internal/ads/vl;->a:J

    .line 4
    .line 5
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/ul;->k:Lcom/google/android/gms/internal/ads/Yi;

    .line 6
    .line 7
    new-instance v3, Lcom/google/android/gms/internal/ads/g6;

    .line 8
    .line 9
    const-string v4, "interstitial"

    .line 10
    .line 11
    invoke-direct {v3, v4}, Lcom/google/android/gms/internal/ads/g6;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, v3, Lcom/google/android/gms/internal/ads/g6;->k:Ljava/lang/Object;

    .line 19
    .line 20
    const-string v0, "onAdClosed"

    .line 21
    .line 22
    iput-object v0, v3, Lcom/google/android/gms/internal/ads/g6;->m:Ljava/lang/Object;

    .line 23
    .line 24
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/ads/Yi;->t0(Lcom/google/android/gms/internal/ads/g6;)V

    .line 25
    .line 26
    .line 27
    return-void
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final k()V
    .locals 0

    .line 1
    return-void
.end method

.method public final q(LB1/A0;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ul;->l:Lcom/google/android/gms/internal/ads/vl;

    .line 2
    .line 3
    iget-wide v0, v0, Lcom/google/android/gms/internal/ads/vl;->a:J

    .line 4
    .line 5
    iget p1, p1, LB1/A0;->k:I

    .line 6
    .line 7
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/ul;->k:Lcom/google/android/gms/internal/ads/Yi;

    .line 8
    .line 9
    new-instance v3, Lcom/google/android/gms/internal/ads/g6;

    .line 10
    .line 11
    const-string v4, "interstitial"

    .line 12
    .line 13
    invoke-direct {v3, v4}, Lcom/google/android/gms/internal/ads/g6;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, v3, Lcom/google/android/gms/internal/ads/g6;->k:Ljava/lang/Object;

    .line 21
    .line 22
    const-string v0, "onAdFailedToLoad"

    .line 23
    .line 24
    iput-object v0, v3, Lcom/google/android/gms/internal/ads/g6;->m:Ljava/lang/Object;

    .line 25
    .line 26
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, v3, Lcom/google/android/gms/internal/ads/g6;->n:Ljava/lang/Object;

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/ads/Yi;->t0(Lcom/google/android/gms/internal/ads/g6;)V

    .line 33
    .line 34
    .line 35
    return-void
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final r()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ul;->l:Lcom/google/android/gms/internal/ads/vl;

    .line 2
    .line 3
    iget-wide v0, v0, Lcom/google/android/gms/internal/ads/vl;->a:J

    .line 4
    .line 5
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/ul;->k:Lcom/google/android/gms/internal/ads/Yi;

    .line 6
    .line 7
    new-instance v3, Lcom/google/android/gms/internal/ads/g6;

    .line 8
    .line 9
    const-string v4, "interstitial"

    .line 10
    .line 11
    invoke-direct {v3, v4}, Lcom/google/android/gms/internal/ads/g6;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, v3, Lcom/google/android/gms/internal/ads/g6;->k:Ljava/lang/Object;

    .line 19
    .line 20
    const-string v0, "onAdClicked"

    .line 21
    .line 22
    iput-object v0, v3, Lcom/google/android/gms/internal/ads/g6;->m:Ljava/lang/Object;

    .line 23
    .line 24
    invoke-static {v3}, Lcom/google/android/gms/internal/ads/g6;->b(Lcom/google/android/gms/internal/ads/g6;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v1, v2, Lcom/google/android/gms/internal/ads/Yi;->l:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v1, Lcom/google/android/gms/internal/ads/x9;

    .line 31
    .line 32
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/w5;->Q()Landroid/os/Parcel;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v2, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const/4 v0, 0x1

    .line 40
    invoke-virtual {v1, v2, v0}, Lcom/google/android/gms/internal/ads/w5;->s2(Landroid/os/Parcel;I)V

    .line 41
    .line 42
    .line 43
    return-void
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method
