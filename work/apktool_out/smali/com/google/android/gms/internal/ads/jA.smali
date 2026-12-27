.class public final Lcom/google/android/gms/internal/ads/jA;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/qw;


# static fields
.field public static final e:[B


# instance fields
.field public final a:Lcom/google/android/gms/internal/ads/Iy;

.field public final b:I

.field public final c:[B

.field public final d:[B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v0, 0x1

    new-array v0, v0, [B

    const/4 v1, 0x0

    aput-byte v1, v0, v1

    sput-object v0, Lcom/google/android/gms/internal/ads/jA;->e:[B

    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/ads/Mn;I)V
    .locals 2

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/jA;->a:Lcom/google/android/gms/internal/ads/Iy;

    iput p2, p0, Lcom/google/android/gms/internal/ads/jA;->b:I

    const/4 v0, 0x0

    new-array v1, v0, [B

    iput-object v1, p0, Lcom/google/android/gms/internal/ads/jA;->c:[B

    new-array v1, v0, [B

    iput-object v1, p0, Lcom/google/android/gms/internal/ads/jA;->d:[B

    new-array v0, v0, [B

    invoke-virtual {p1, p2, v0}, Lcom/google/android/gms/internal/ads/Mn;->b(I[B)[B

    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/ads/qy;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/google/android/gms/internal/ads/hA;

    .line 2
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/qy;->d:Lcom/google/android/gms/internal/ads/pt;

    iget-object v1, v1, Lcom/google/android/gms/internal/ads/pt;->l:Ljava/lang/Object;

    check-cast v1, Lcom/google/android/gms/internal/ads/kA;

    .line 3
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object v1

    .line 4
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/ads/hA;-><init>([B)V

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/jA;->a:Lcom/google/android/gms/internal/ads/Iy;

    .line 5
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/qy;->c:Lcom/google/android/gms/internal/ads/sy;

    iget v1, v0, Lcom/google/android/gms/internal/ads/sy;->b:I

    .line 6
    iput v1, p0, Lcom/google/android/gms/internal/ads/jA;->b:I

    .line 7
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/qy;->e:Lcom/google/android/gms/internal/ads/kA;

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/jA;->c:[B

    .line 8
    iget-object p1, v0, Lcom/google/android/gms/internal/ads/sy;->c:Lcom/google/android/gms/internal/ads/Gw;

    .line 9
    sget-object v0, Lcom/google/android/gms/internal/ads/Gw;->D:Lcom/google/android/gms/internal/ads/Gw;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    sget-object p1, Lcom/google/android/gms/internal/ads/jA;->e:[B

    const/4 v0, 0x1

    .line 10
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/jA;->d:[B

    return-void

    :cond_0
    const/4 p1, 0x0

    new-array p1, p1, [B

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/jA;->d:[B

    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/ads/uy;)V
    .locals 6

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/google/android/gms/internal/ads/Mn;

    .line 12
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/uy;->c:Lcom/google/android/gms/internal/ads/zy;

    iget-object v2, v1, Lcom/google/android/gms/internal/ads/zy;->d:Lcom/google/android/gms/internal/ads/xy;

    .line 13
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljavax/crypto/spec/SecretKeySpec;

    .line 14
    iget-object v4, p1, Lcom/google/android/gms/internal/ads/uy;->d:Lcom/google/android/gms/internal/ads/pt;

    iget-object v4, v4, Lcom/google/android/gms/internal/ads/pt;->l:Ljava/lang/Object;

    check-cast v4, Lcom/google/android/gms/internal/ads/kA;

    .line 15
    invoke-virtual {v4}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object v4

    .line 16
    const-string v5, "HMAC"

    invoke-direct {v3, v4, v5}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    invoke-virtual {v5, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2, v3}, Lcom/google/android/gms/internal/ads/Mn;-><init>(Ljava/lang/String;Ljavax/crypto/spec/SecretKeySpec;)V

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/jA;->a:Lcom/google/android/gms/internal/ads/Iy;

    .line 17
    iget v0, v1, Lcom/google/android/gms/internal/ads/zy;->b:I

    .line 18
    iput v0, p0, Lcom/google/android/gms/internal/ads/jA;->b:I

    .line 19
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/uy;->e:Lcom/google/android/gms/internal/ads/kA;

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/jA;->c:[B

    .line 20
    iget-object p1, v1, Lcom/google/android/gms/internal/ads/zy;->c:Lcom/google/android/gms/internal/ads/yy;

    .line 21
    sget-object v0, Lcom/google/android/gms/internal/ads/yy;->d:Lcom/google/android/gms/internal/ads/yy;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    sget-object p1, Lcom/google/android/gms/internal/ads/jA;->e:[B

    const/4 v0, 0x1

    .line 22
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/jA;->d:[B

    return-void

    :cond_0
    const/4 p1, 0x0

    new-array p1, p1, [B

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/jA;->d:[B

    return-void
.end method
