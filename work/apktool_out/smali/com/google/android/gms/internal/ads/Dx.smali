.class public Lcom/google/android/gms/internal/ads/Dx;
.super Lcom/google/android/gms/internal/ads/ot;
.source "SourceFile"


# instance fields
.field public final l:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/android/gms/internal/ads/ot;-><init>()V

    const/4 v0, 0x1

    iput v0, p0, Lcom/google/android/gms/internal/ads/Dx;->l:I

    return-void
.end method

.method public constructor <init>(IILjava/io/IOException;)V
    .locals 1

    const/16 v0, 0x7d0

    if-ne p1, v0, :cond_1

    const/4 p1, 0x1

    if-eq p2, p1, :cond_0

    const/16 p1, 0x7d0

    goto :goto_0

    :cond_0
    const/16 p1, 0x7d1

    .line 2
    :cond_1
    :goto_0
    invoke-direct {p0, p1, p3}, Lcom/google/android/gms/internal/ads/ot;-><init>(ILjava/lang/Exception;)V

    iput p2, p0, Lcom/google/android/gms/internal/ads/Dx;->l:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 1

    const/16 v0, 0x7d0

    if-ne p2, v0, :cond_1

    const/4 p2, 0x1

    if-eq p3, p2, :cond_0

    const/16 p2, 0x7d0

    goto :goto_0

    :cond_0
    const/16 p2, 0x7d1

    .line 3
    :cond_1
    :goto_0
    invoke-direct {p0, p1, p2}, Lcom/google/android/gms/internal/ads/ot;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Lcom/google/android/gms/internal/ads/Dx;->l:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/io/IOException;II)V
    .locals 1

    const/16 v0, 0x7d0

    if-ne p3, v0, :cond_1

    const/4 p3, 0x1

    if-eq p4, p3, :cond_0

    const/16 p3, 0x7d0

    goto :goto_0

    :cond_0
    const/16 p3, 0x7d1

    .line 4
    :cond_1
    :goto_0
    invoke-direct {p0, p1, p2, p3}, Lcom/google/android/gms/internal/ads/ot;-><init>(Ljava/lang/String;Ljava/lang/Exception;I)V

    iput p4, p0, Lcom/google/android/gms/internal/ads/Dx;->l:I

    return-void
.end method

.method public static a(ILjava/io/IOException;)Lcom/google/android/gms/internal/ads/Dx;
    .locals 4

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, p1, Ljava/net/SocketTimeoutException;

    .line 6
    .line 7
    const/16 v2, 0x7d7

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    const/16 v0, 0x7d2

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    instance-of v1, p1, Ljava/io/InterruptedIOException;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    const/16 v0, 0x3ec

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/16 v1, 0x7d1

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/L;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v3, "cleartext.*not permitted.*"

    .line 30
    .line 31
    invoke-virtual {v0, v3}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    const/16 v0, 0x7d7

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    const/16 v0, 0x7d1

    .line 41
    .line 42
    :goto_0
    if-ne v0, v2, :cond_3

    .line 43
    .line 44
    new-instance p0, Lcom/google/android/gms/internal/ads/sx;

    .line 45
    .line 46
    const/4 v0, 0x1

    .line 47
    const-string v1, "Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted"

    .line 48
    .line 49
    invoke-direct {p0, v1, p1, v2, v0}, Lcom/google/android/gms/internal/ads/Dx;-><init>(Ljava/lang/String;Ljava/io/IOException;II)V

    .line 50
    .line 51
    .line 52
    return-object p0

    .line 53
    :cond_3
    new-instance v1, Lcom/google/android/gms/internal/ads/Dx;

    .line 54
    .line 55
    invoke-direct {v1, v0, p0, p1}, Lcom/google/android/gms/internal/ads/Dx;-><init>(IILjava/io/IOException;)V

    .line 56
    .line 57
    .line 58
    return-object v1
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
