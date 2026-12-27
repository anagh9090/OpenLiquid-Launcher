.class public final Lcom/google/android/gms/ads/internal/util/s;
.super Lcom/google/android/gms/internal/ads/I3;
.source "SourceFile"


# instance fields
.field public final w:Lcom/google/android/gms/internal/ads/Cd;

.field public final x:LE1/j;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/google/android/gms/internal/ads/Cd;)V
    .locals 3

    .line 1
    new-instance v0, Lf5/h;

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, Lf5/h;-><init>(ILjava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {p0, v1, p1, v0}, Lcom/google/android/gms/internal/ads/I3;-><init>(ILjava/lang/String;Lcom/google/android/gms/internal/ads/J3;)V

    .line 10
    .line 11
    .line 12
    iput-object p2, p0, Lcom/google/android/gms/ads/internal/util/s;->w:Lcom/google/android/gms/internal/ads/Cd;

    .line 13
    .line 14
    new-instance p2, LE1/j;

    .line 15
    .line 16
    invoke-direct {p2}, LE1/j;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p2, p0, Lcom/google/android/gms/ads/internal/util/s;->x:LE1/j;

    .line 20
    .line 21
    invoke-static {}, LE1/j;->c()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    new-instance v0, Lq3/b;

    .line 29
    .line 30
    const-string v1, "GET"

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-direct {v0, p1, v1, v2, v2}, Lq3/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[B)V

    .line 34
    .line 35
    .line 36
    const-string p1, "onNetworkRequest"

    .line 37
    .line 38
    invoke-virtual {p2, p1, v0}, LE1/j;->d(Ljava/lang/String;LE1/i;)V

    .line 39
    .line 40
    .line 41
    return-void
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
.method public final a(Lcom/google/android/gms/internal/ads/G3;)LV0/b;
    .locals 2

    .line 1
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/L;->A(Lcom/google/android/gms/internal/ads/G3;)Lcom/google/android/gms/internal/ads/x3;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LV0/b;

    .line 6
    .line 7
    invoke-direct {v1, p1, v0}, LV0/b;-><init>(Ljava/lang/Object;Lcom/google/android/gms/internal/ads/x3;)V

    .line 8
    .line 9
    .line 10
    return-object v1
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
.end method

.method public final e(Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Lcom/google/android/gms/internal/ads/G3;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/G3;->c:Ljava/util/Map;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/google/android/gms/ads/internal/util/s;->x:LE1/j;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {}, LE1/j;->c()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance v2, LE1/h;

    .line 18
    .line 19
    iget v3, p1, Lcom/google/android/gms/internal/ads/G3;->a:I

    .line 20
    .line 21
    invoke-direct {v2, v3, v0}, LE1/h;-><init>(ILjava/util/Map;)V

    .line 22
    .line 23
    .line 24
    const-string v0, "onNetworkResponse"

    .line 25
    .line 26
    invoke-virtual {v1, v0, v2}, LE1/j;->d(Ljava/lang/String;LE1/i;)V

    .line 27
    .line 28
    .line 29
    const/16 v0, 0xc8

    .line 30
    .line 31
    if-lt v3, v0, :cond_1

    .line 32
    .line 33
    const/16 v0, 0x12c

    .line 34
    .line 35
    if-lt v3, v0, :cond_2

    .line 36
    .line 37
    :cond_1
    new-instance v0, LE1/g;

    .line 38
    .line 39
    const/4 v2, 0x0

    .line 40
    const/4 v3, 0x0

    .line 41
    invoke-direct {v0, v2, v3}, LE1/g;-><init>(Ljava/lang/String;I)V

    .line 42
    .line 43
    .line 44
    const-string v2, "onNetworkRequestError"

    .line 45
    .line 46
    invoke-virtual {v1, v2, v0}, LE1/j;->d(Ljava/lang/String;LE1/i;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    :goto_0
    invoke-static {}, LE1/j;->c()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-nez v0, :cond_3

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/G3;->b:[B

    .line 57
    .line 58
    if-eqz v0, :cond_4

    .line 59
    .line 60
    new-instance v2, LR0/f;

    .line 61
    .line 62
    const/4 v3, 0x3

    .line 63
    invoke-direct {v2, v3, v0}, LR0/f;-><init>(ILjava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    const-string v0, "onNetworkResponseBody"

    .line 67
    .line 68
    invoke-virtual {v1, v0, v2}, LE1/j;->d(Ljava/lang/String;LE1/i;)V

    .line 69
    .line 70
    .line 71
    :cond_4
    :goto_1
    iget-object v0, p0, Lcom/google/android/gms/ads/internal/util/s;->w:Lcom/google/android/gms/internal/ads/Cd;

    .line 72
    .line 73
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/ads/Cd;->b(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    return-void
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
    .line 108
.end method
