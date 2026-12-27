.class public final synthetic Lcom/google/android/gms/internal/ads/rs;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr2/a;
.implements Lcom/google/android/gms/internal/ads/Lt;
.implements Lcom/google/android/gms/internal/ads/Kt;
.implements Lcom/google/android/gms/internal/ads/ay;
.implements Lcom/google/android/gms/internal/ads/Yx;
.implements Lcom/google/android/gms/internal/ads/Wx;
.implements Lcom/google/android/gms/internal/ads/Gx;
.implements Lcom/google/android/gms/internal/ads/Ex;


# instance fields
.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/google/android/gms/internal/ads/rs;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/google/android/gms/internal/ads/At;)Lcom/google/android/gms/internal/ads/hy;
    .locals 6

    iget v0, p0, Lcom/google/android/gms/internal/ads/rs;->k:I

    sparse-switch v0, :sswitch_data_0

    check-cast p1, Lcom/google/android/gms/internal/ads/Iw;

    .line 1
    invoke-static {}, Lcom/google/android/gms/internal/ads/bz;->y()Lcom/google/android/gms/internal/ads/az;

    move-result-object v0

    .line 2
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/Iw;->c:Lcom/google/android/gms/internal/ads/Lw;

    .line 3
    invoke-static {}, Lcom/google/android/gms/internal/ads/fz;->y()Lcom/google/android/gms/internal/ads/ez;

    move-result-object v2

    .line 4
    iget v1, v1, Lcom/google/android/gms/internal/ads/Lw;->b:I

    .line 5
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 6
    iget-object v3, v2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 7
    check-cast v3, Lcom/google/android/gms/internal/ads/fz;

    invoke-static {v3, v1}, Lcom/google/android/gms/internal/ads/fz;->A(Lcom/google/android/gms/internal/ads/fz;I)V

    .line 8
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    move-result-object v1

    check-cast v1, Lcom/google/android/gms/internal/ads/fz;

    .line 9
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 10
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 11
    check-cast v2, Lcom/google/android/gms/internal/ads/bz;

    invoke-static {v2, v1}, Lcom/google/android/gms/internal/ads/bz;->D(Lcom/google/android/gms/internal/ads/bz;Lcom/google/android/gms/internal/ads/fz;)V

    .line 12
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/Iw;->d:Lcom/google/android/gms/internal/ads/pt;

    iget-object v1, v1, Lcom/google/android/gms/internal/ads/pt;->l:Ljava/lang/Object;

    check-cast v1, Lcom/google/android/gms/internal/ads/kA;

    .line 13
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object v1

    .line 14
    array-length v2, v1

    const/4 v3, 0x0

    .line 15
    invoke-static {v1, v3, v2}, Lcom/google/android/gms/internal/ads/uA;->s([BII)Lcom/google/android/gms/internal/ads/sA;

    move-result-object v1

    .line 16
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/HA;->e()V

    iget-object v2, v0, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 17
    check-cast v2, Lcom/google/android/gms/internal/ads/bz;

    invoke-static {v2, v1}, Lcom/google/android/gms/internal/ads/bz;->E(Lcom/google/android/gms/internal/ads/bz;Lcom/google/android/gms/internal/ads/sA;)V

    .line 18
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/ads/bz;

    .line 19
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/lA;->b()Lcom/google/android/gms/internal/ads/sA;

    move-result-object v0

    .line 20
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/Iw;->c:Lcom/google/android/gms/internal/ads/Lw;

    iget-object v1, v1, Lcom/google/android/gms/internal/ads/Lw;->c:Lcom/google/android/gms/internal/ads/Gw;

    .line 21
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/mx;->b(Lcom/google/android/gms/internal/ads/Gw;)Lcom/google/android/gms/internal/ads/Uz;

    move-result-object v1

    const-string v2, "type.googleapis.com/google.crypto.tink.AesEaxKey"

    .line 22
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Iw;->f:Ljava/lang/Integer;

    const/4 v3, 0x2

    invoke-static {v2, v0, v3, v1, p1}, Lcom/google/android/gms/internal/ads/hy;->a(Ljava/lang/String;Lcom/google/android/gms/internal/ads/uA;ILcom/google/android/gms/internal/ads/Uz;Ljava/lang/Integer;)Lcom/google/android/gms/internal/ads/hy;

    move-result-object p1

    return-object p1

    .line 23
    :sswitch_0
    check-cast p1, Lcom/google/android/gms/internal/ads/Cw;

    .line 24
    invoke-static {}, Lcom/google/android/gms/internal/ads/Qy;->y()Lcom/google/android/gms/internal/ads/Py;

    move-result-object v0

    .line 25
    invoke-static {}, Lcom/google/android/gms/internal/ads/Vy;->y()Lcom/google/android/gms/internal/ads/Ty;

    move-result-object v1

    .line 26
    invoke-static {}, Lcom/google/android/gms/internal/ads/Zy;->y()Lcom/google/android/gms/internal/ads/Yy;

    move-result-object v2

    .line 27
    iget-object v3, p1, Lcom/google/android/gms/internal/ads/Cw;->c:Lcom/google/android/gms/internal/ads/Hw;

    .line 28
    iget v3, v3, Lcom/google/android/gms/internal/ads/Hw;->c:I

    .line 29
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    iget-object v4, v2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 30
    check-cast v4, Lcom/google/android/gms/internal/ads/Zy;

    invoke-static {v4, v3}, Lcom/google/android/gms/internal/ads/Zy;->A(Lcom/google/android/gms/internal/ads/Zy;I)V

    .line 31
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    move-result-object v2

    check-cast v2, Lcom/google/android/gms/internal/ads/Zy;

    .line 32
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 33
    iget-object v3, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 34
    check-cast v3, Lcom/google/android/gms/internal/ads/Vy;

    invoke-static {v3, v2}, Lcom/google/android/gms/internal/ads/Vy;->C(Lcom/google/android/gms/internal/ads/Vy;Lcom/google/android/gms/internal/ads/Zy;)V

    .line 35
    iget-object v2, p1, Lcom/google/android/gms/internal/ads/Cw;->d:Lcom/google/android/gms/internal/ads/pt;

    iget-object v2, v2, Lcom/google/android/gms/internal/ads/pt;->l:Ljava/lang/Object;

    check-cast v2, Lcom/google/android/gms/internal/ads/kA;

    .line 36
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object v2

    .line 37
    array-length v3, v2

    const/4 v4, 0x0

    .line 38
    invoke-static {v2, v4, v3}, Lcom/google/android/gms/internal/ads/uA;->s([BII)Lcom/google/android/gms/internal/ads/sA;

    move-result-object v2

    .line 39
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    iget-object v3, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 40
    check-cast v3, Lcom/google/android/gms/internal/ads/Vy;

    invoke-static {v3, v2}, Lcom/google/android/gms/internal/ads/Vy;->D(Lcom/google/android/gms/internal/ads/Vy;Lcom/google/android/gms/internal/ads/sA;)V

    .line 41
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    move-result-object v1

    check-cast v1, Lcom/google/android/gms/internal/ads/Vy;

    .line 42
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 43
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 44
    check-cast v2, Lcom/google/android/gms/internal/ads/Qy;

    invoke-static {v2, v1}, Lcom/google/android/gms/internal/ads/Qy;->D(Lcom/google/android/gms/internal/ads/Qy;Lcom/google/android/gms/internal/ads/Vy;)V

    .line 45
    invoke-static {}, Lcom/google/android/gms/internal/ads/tz;->y()Lcom/google/android/gms/internal/ads/sz;

    move-result-object v1

    .line 46
    iget-object v2, p1, Lcom/google/android/gms/internal/ads/Cw;->c:Lcom/google/android/gms/internal/ads/Hw;

    invoke-static {v2}, Lcom/google/android/gms/internal/ads/kx;->c(Lcom/google/android/gms/internal/ads/Hw;)Lcom/google/android/gms/internal/ads/xz;

    move-result-object v3

    .line 47
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    iget-object v5, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 48
    check-cast v5, Lcom/google/android/gms/internal/ads/tz;

    invoke-static {v5, v3}, Lcom/google/android/gms/internal/ads/tz;->E(Lcom/google/android/gms/internal/ads/tz;Lcom/google/android/gms/internal/ads/xz;)V

    .line 49
    iget-object v3, p1, Lcom/google/android/gms/internal/ads/Cw;->e:Lcom/google/android/gms/internal/ads/pt;

    iget-object v3, v3, Lcom/google/android/gms/internal/ads/pt;->l:Ljava/lang/Object;

    check-cast v3, Lcom/google/android/gms/internal/ads/kA;

    .line 50
    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object v3

    .line 51
    array-length v5, v3

    .line 52
    invoke-static {v3, v4, v5}, Lcom/google/android/gms/internal/ads/uA;->s([BII)Lcom/google/android/gms/internal/ads/sA;

    move-result-object v3

    .line 53
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    iget-object v4, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 54
    check-cast v4, Lcom/google/android/gms/internal/ads/tz;

    invoke-static {v4, v3}, Lcom/google/android/gms/internal/ads/tz;->F(Lcom/google/android/gms/internal/ads/tz;Lcom/google/android/gms/internal/ads/sA;)V

    .line 55
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    move-result-object v1

    check-cast v1, Lcom/google/android/gms/internal/ads/tz;

    .line 56
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/HA;->e()V

    iget-object v3, v0, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 57
    check-cast v3, Lcom/google/android/gms/internal/ads/Qy;

    invoke-static {v3, v1}, Lcom/google/android/gms/internal/ads/Qy;->E(Lcom/google/android/gms/internal/ads/Qy;Lcom/google/android/gms/internal/ads/tz;)V

    .line 58
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/ads/Qy;

    .line 59
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/lA;->b()Lcom/google/android/gms/internal/ads/sA;

    move-result-object v0

    .line 60
    iget-object v1, v2, Lcom/google/android/gms/internal/ads/Hw;->e:Lcom/google/android/gms/internal/ads/mw;

    invoke-static {v1}, Lcom/google/android/gms/internal/ads/kx;->d(Lcom/google/android/gms/internal/ads/mw;)Lcom/google/android/gms/internal/ads/Uz;

    move-result-object v1

    const-string v2, "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey"

    .line 61
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Cw;->g:Ljava/lang/Integer;

    const/4 v3, 0x2

    invoke-static {v2, v0, v3, v1, p1}, Lcom/google/android/gms/internal/ads/hy;->a(Ljava/lang/String;Lcom/google/android/gms/internal/ads/uA;ILcom/google/android/gms/internal/ads/Uz;Ljava/lang/Integer;)Lcom/google/android/gms/internal/ads/hy;

    move-result-object p1

    return-object p1

    .line 62
    :sswitch_1
    check-cast p1, Lcom/google/android/gms/internal/ads/bx;

    .line 63
    invoke-static {}, Lcom/google/android/gms/internal/ads/Rz;->y()Lcom/google/android/gms/internal/ads/Qz;

    move-result-object v0

    .line 64
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/bx;->c:Lcom/google/android/gms/internal/ads/dx;

    .line 65
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/ex;->b(Lcom/google/android/gms/internal/ads/dx;)Lcom/google/android/gms/internal/ads/Tz;

    move-result-object v1

    .line 66
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 67
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 68
    check-cast v2, Lcom/google/android/gms/internal/ads/Rz;

    invoke-static {v2, v1}, Lcom/google/android/gms/internal/ads/Rz;->C(Lcom/google/android/gms/internal/ads/Rz;Lcom/google/android/gms/internal/ads/Tz;)V

    .line 69
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/ads/Rz;

    .line 70
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/lA;->b()Lcom/google/android/gms/internal/ads/sA;

    move-result-object v0

    .line 71
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/bx;->c:Lcom/google/android/gms/internal/ads/dx;

    iget-object v1, v1, Lcom/google/android/gms/internal/ads/dx;->a:Lcom/google/android/gms/internal/ads/Gw;

    .line 72
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/ex;->c(Lcom/google/android/gms/internal/ads/Gw;)Lcom/google/android/gms/internal/ads/Uz;

    move-result-object v1

    const-string v2, "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey"

    .line 73
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/bx;->d:Ljava/lang/Integer;

    const/4 v3, 0x5

    invoke-static {v2, v0, v3, v1, p1}, Lcom/google/android/gms/internal/ads/hy;->a(Ljava/lang/String;Lcom/google/android/gms/internal/ads/uA;ILcom/google/android/gms/internal/ads/Uz;Ljava/lang/Integer;)Lcom/google/android/gms/internal/ads/hy;

    move-result-object p1

    return-object p1

    .line 74
    :sswitch_2
    check-cast p1, Lcom/google/android/gms/internal/ads/Yw;

    .line 75
    invoke-static {}, Lcom/google/android/gms/internal/ads/Nz;->y()Lcom/google/android/gms/internal/ads/Mz;

    move-result-object v0

    .line 76
    invoke-static {}, Lcom/google/android/gms/internal/ads/Pz;->x()Lcom/google/android/gms/internal/ads/Oz;

    move-result-object v1

    .line 77
    iget-object v2, p1, Lcom/google/android/gms/internal/ads/Yw;->c:Lcom/google/android/gms/internal/ads/Zw;

    .line 78
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    iget-object v3, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 79
    check-cast v3, Lcom/google/android/gms/internal/ads/Pz;

    iget-object v2, v2, Lcom/google/android/gms/internal/ads/Zw;->a:Ljava/lang/String;

    invoke-static {v3, v2}, Lcom/google/android/gms/internal/ads/Pz;->B(Lcom/google/android/gms/internal/ads/Pz;Ljava/lang/String;)V

    .line 80
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    move-result-object v1

    check-cast v1, Lcom/google/android/gms/internal/ads/Pz;

    .line 81
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 82
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 83
    check-cast v2, Lcom/google/android/gms/internal/ads/Nz;

    invoke-static {v2, v1}, Lcom/google/android/gms/internal/ads/Nz;->C(Lcom/google/android/gms/internal/ads/Nz;Lcom/google/android/gms/internal/ads/Pz;)V

    .line 84
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/ads/Nz;

    .line 85
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/lA;->b()Lcom/google/android/gms/internal/ads/sA;

    move-result-object v0

    .line 86
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/Yw;->c:Lcom/google/android/gms/internal/ads/Zw;

    iget-object v1, v1, Lcom/google/android/gms/internal/ads/Zw;->b:Lcom/google/android/gms/internal/ads/Gw;

    .line 87
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/ax;->b(Lcom/google/android/gms/internal/ads/Gw;)Lcom/google/android/gms/internal/ads/Uz;

    move-result-object v1

    const-string v2, "type.googleapis.com/google.crypto.tink.KmsAeadKey"

    .line 88
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Yw;->d:Ljava/lang/Integer;

    const/4 v3, 0x5

    invoke-static {v2, v0, v3, v1, p1}, Lcom/google/android/gms/internal/ads/hy;->a(Ljava/lang/String;Lcom/google/android/gms/internal/ads/uA;ILcom/google/android/gms/internal/ads/Uz;Ljava/lang/Integer;)Lcom/google/android/gms/internal/ads/hy;

    move-result-object p1

    return-object p1

    :sswitch_data_0
    .sparse-switch
        0x10 -> :sswitch_2
        0x14 -> :sswitch_1
        0x19 -> :sswitch_0
    .end sparse-switch
.end method

.method public a(Lcom/google/android/gms/internal/ads/At;)Ljava/lang/Object;
    .locals 9

    const/4 v0, 0x3

    const/4 v1, 0x0

    const/4 v2, 0x4

    const/4 v3, 0x1

    iget v4, p0, Lcom/google/android/gms/internal/ads/rs;->k:I

    packed-switch v4, :pswitch_data_0

    check-cast p1, Lcom/google/android/gms/internal/ads/gx;

    sget-object v0, Lcom/google/android/gms/internal/ads/hx;->a:Lcom/google/android/gms/internal/ads/Zx;

    .line 89
    sget-object v0, Lcom/google/android/gms/internal/ads/px;->f:LJ4/b;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljavax/crypto/Cipher;

    .line 90
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/gx;->e:Lcom/google/android/gms/internal/ads/kA;

    iget-object p1, p1, Lcom/google/android/gms/internal/ads/gx;->d:Lcom/google/android/gms/internal/ads/pt;

    if-eqz v0, :cond_0

    .line 91
    new-instance v0, Lcom/google/android/gms/internal/ads/xx;

    .line 92
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/pt;->l:Ljava/lang/Object;

    check-cast p1, Lcom/google/android/gms/internal/ads/kA;

    .line 93
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object p1

    .line 94
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object v1

    invoke-direct {v0, v3, p1, v1}, Lcom/google/android/gms/internal/ads/xx;-><init>(I[B[B)V

    goto :goto_0

    .line 95
    :cond_0
    new-instance v0, Lcom/google/android/gms/internal/ads/xx;

    .line 96
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/pt;->l:Ljava/lang/Object;

    check-cast p1, Lcom/google/android/gms/internal/ads/kA;

    .line 97
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object p1

    .line 98
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object v1

    invoke-direct {v0, v2, p1, v1}, Lcom/google/android/gms/internal/ads/xx;-><init>(I[B[B)V

    :goto_0
    return-object v0

    .line 99
    :pswitch_0
    check-cast p1, Lcom/google/android/gms/internal/ads/bx;

    sget-object v0, Lcom/google/android/gms/internal/ads/Xw;->a:Lcom/google/android/gms/internal/ads/Hx;

    .line 100
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/bx;->c:Lcom/google/android/gms/internal/ads/dx;

    .line 101
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/dx;->b:Ljava/lang/String;

    invoke-static {p1}, Lcom/google/android/gms/internal/ads/pw;->a(Ljava/lang/String;)V

    throw v1

    .line 102
    :pswitch_1
    check-cast p1, Lcom/google/android/gms/internal/ads/Yw;

    sget-object v0, Lcom/google/android/gms/internal/ads/Ww;->a:Lcom/google/android/gms/internal/ads/Zx;

    .line 103
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Yw;->c:Lcom/google/android/gms/internal/ads/Zw;

    .line 104
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Zw;->a:Ljava/lang/String;

    invoke-static {p1}, Lcom/google/android/gms/internal/ads/pw;->a(Ljava/lang/String;)V

    throw v1

    .line 105
    :pswitch_2
    check-cast p1, Lcom/google/android/gms/internal/ads/Tw;

    sget-object v1, Lcom/google/android/gms/internal/ads/Uw;->a:Lcom/google/android/gms/internal/ads/Zx;

    .line 106
    sget-object v1, Lcom/google/android/gms/internal/ads/px;->f:LJ4/b;

    invoke-virtual {v1}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v1

    iget-object v2, p1, Lcom/google/android/gms/internal/ads/Tw;->e:Lcom/google/android/gms/internal/ads/kA;

    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Tw;->d:Lcom/google/android/gms/internal/ads/pt;

    if-eqz v1, :cond_1

    .line 107
    new-instance v0, Lcom/google/android/gms/internal/ads/px;

    .line 108
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/pt;->l:Ljava/lang/Object;

    check-cast p1, Lcom/google/android/gms/internal/ads/kA;

    .line 109
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object p1

    .line 110
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object v1

    invoke-direct {v0, p1, v1}, Lcom/google/android/gms/internal/ads/px;-><init>([B[B)V

    goto :goto_1

    .line 111
    :cond_1
    new-instance v1, Lcom/google/android/gms/internal/ads/xx;

    .line 112
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/pt;->l:Ljava/lang/Object;

    check-cast p1, Lcom/google/android/gms/internal/ads/kA;

    .line 113
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object p1

    .line 114
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object v2

    invoke-direct {v1, v0, p1, v2}, Lcom/google/android/gms/internal/ads/xx;-><init>(I[B[B)V

    move-object v0, v1

    :goto_1
    return-object v0

    .line 115
    :pswitch_3
    check-cast p1, Lcom/google/android/gms/internal/ads/Pw;

    .line 116
    new-instance v0, Lcom/google/android/gms/internal/ads/zx;

    .line 117
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/Pw;->d:Lcom/google/android/gms/internal/ads/pt;

    iget-object v1, v1, Lcom/google/android/gms/internal/ads/pt;->l:Ljava/lang/Object;

    check-cast v1, Lcom/google/android/gms/internal/ads/kA;

    .line 118
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object v1

    .line 119
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Pw;->e:Lcom/google/android/gms/internal/ads/kA;

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object p1

    invoke-direct {v0, v1, p1}, Lcom/google/android/gms/internal/ads/zx;-><init>([B[B)V

    return-object v0

    .line 120
    :pswitch_4
    check-cast p1, Lcom/google/android/gms/internal/ads/Mw;

    .line 121
    new-instance v0, Lcom/google/android/gms/internal/ads/xx;

    .line 122
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/Mw;->d:Lcom/google/android/gms/internal/ads/pt;

    iget-object v1, v1, Lcom/google/android/gms/internal/ads/pt;->l:Ljava/lang/Object;

    check-cast v1, Lcom/google/android/gms/internal/ads/kA;

    .line 123
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object v1

    .line 124
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Mw;->e:Lcom/google/android/gms/internal/ads/kA;

    invoke-direct {v0, v1, p1}, Lcom/google/android/gms/internal/ads/xx;-><init>([BLcom/google/android/gms/internal/ads/kA;)V

    return-object v0

    .line 125
    :pswitch_5
    check-cast p1, Lcom/google/android/gms/internal/ads/Iw;

    sget-object v0, Lcom/google/android/gms/internal/ads/bA;->f:LJ4/b;

    .line 126
    invoke-static {v3}, Lcom/google/android/gms/internal/ads/At;->j(I)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 127
    new-instance v0, Lcom/google/android/gms/internal/ads/bA;

    .line 128
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/Iw;->d:Lcom/google/android/gms/internal/ads/pt;

    iget-object v1, v1, Lcom/google/android/gms/internal/ads/pt;->l:Ljava/lang/Object;

    check-cast v1, Lcom/google/android/gms/internal/ads/kA;

    .line 129
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object v1

    .line 130
    iget-object v2, p1, Lcom/google/android/gms/internal/ads/Iw;->c:Lcom/google/android/gms/internal/ads/Lw;

    iget v2, v2, Lcom/google/android/gms/internal/ads/Lw;->b:I

    .line 131
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Iw;->e:Lcom/google/android/gms/internal/ads/kA;

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object p1

    invoke-direct {v0, v2, v1, p1}, Lcom/google/android/gms/internal/ads/bA;-><init>(I[B[B)V

    return-object v0

    .line 132
    :cond_2
    new-instance p1, Ljava/security/GeneralSecurityException;

    const-string v0, "Can not use AES-EAX in FIPS-mode."

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 133
    :pswitch_6
    check-cast p1, Lcom/google/android/gms/internal/ads/Cw;

    .line 134
    new-instance v0, Lcom/google/android/gms/internal/ads/cA;

    new-instance v1, Lcom/google/android/gms/internal/ads/aA;

    .line 135
    iget-object v2, p1, Lcom/google/android/gms/internal/ads/Cw;->d:Lcom/google/android/gms/internal/ads/pt;

    iget-object v2, v2, Lcom/google/android/gms/internal/ads/pt;->l:Ljava/lang/Object;

    check-cast v2, Lcom/google/android/gms/internal/ads/kA;

    .line 136
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object v2

    .line 137
    iget-object v3, p1, Lcom/google/android/gms/internal/ads/Cw;->c:Lcom/google/android/gms/internal/ads/Hw;

    iget v4, v3, Lcom/google/android/gms/internal/ads/Hw;->c:I

    .line 138
    invoke-direct {v1, v4, v2}, Lcom/google/android/gms/internal/ads/aA;-><init>(I[B)V

    new-instance v2, Lcom/google/android/gms/internal/ads/jA;

    new-instance v4, Lcom/google/android/gms/internal/ads/Mn;

    .line 139
    iget-object v5, v3, Lcom/google/android/gms/internal/ads/Hw;->f:Lcom/google/android/gms/internal/ads/Gw;

    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    new-instance v6, Ljavax/crypto/spec/SecretKeySpec;

    .line 140
    iget-object v7, p1, Lcom/google/android/gms/internal/ads/Cw;->e:Lcom/google/android/gms/internal/ads/pt;

    iget-object v7, v7, Lcom/google/android/gms/internal/ads/pt;->l:Ljava/lang/Object;

    check-cast v7, Lcom/google/android/gms/internal/ads/kA;

    .line 141
    invoke-virtual {v7}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object v7

    .line 142
    const-string v8, "HMAC"

    invoke-direct {v6, v7, v8}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    invoke-virtual {v8, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v4, v5, v6}, Lcom/google/android/gms/internal/ads/Mn;-><init>(Ljava/lang/String;Ljavax/crypto/spec/SecretKeySpec;)V

    .line 143
    iget v3, v3, Lcom/google/android/gms/internal/ads/Hw;->d:I

    invoke-direct {v2, v4, v3}, Lcom/google/android/gms/internal/ads/jA;-><init>(Lcom/google/android/gms/internal/ads/Mn;I)V

    .line 144
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Cw;->f:Lcom/google/android/gms/internal/ads/kA;

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object p1

    invoke-direct {v0, v1, v2, v3, p1}, Lcom/google/android/gms/internal/ads/cA;-><init>(Lcom/google/android/gms/internal/ads/aA;Lcom/google/android/gms/internal/ads/jA;I[B)V

    return-object v0

    .line 145
    :pswitch_7
    check-cast p1, Lcom/google/android/gms/internal/ads/Jx;

    .line 146
    sget-object v1, Lcom/google/android/gms/internal/ads/Ix;->b:[I

    .line 147
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Jx;->c:Lcom/google/android/gms/internal/ads/hy;

    iget v4, p1, Lcom/google/android/gms/internal/ads/hy;->d:I

    .line 148
    invoke-static {v4}, Lu/f;->a(I)I

    move-result v4

    aget v1, v1, v4

    .line 149
    invoke-static {}, Lcom/google/android/gms/internal/ads/zz;->x()Lcom/google/android/gms/internal/ads/yz;

    move-result-object v1

    .line 150
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 151
    iget-object v4, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 152
    check-cast v4, Lcom/google/android/gms/internal/ads/zz;

    iget-object v5, p1, Lcom/google/android/gms/internal/ads/hy;->a:Ljava/lang/String;

    invoke-static {v4, v5}, Lcom/google/android/gms/internal/ads/zz;->C(Lcom/google/android/gms/internal/ads/zz;Ljava/lang/String;)V

    .line 153
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    iget-object v4, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 154
    check-cast v4, Lcom/google/android/gms/internal/ads/zz;

    iget-object v5, p1, Lcom/google/android/gms/internal/ads/hy;->c:Lcom/google/android/gms/internal/ads/uA;

    invoke-static {v4, v5}, Lcom/google/android/gms/internal/ads/zz;->D(Lcom/google/android/gms/internal/ads/zz;Lcom/google/android/gms/internal/ads/uA;)V

    .line 155
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    iget-object v4, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 156
    check-cast v4, Lcom/google/android/gms/internal/ads/zz;

    iget v5, p1, Lcom/google/android/gms/internal/ads/hy;->d:I

    invoke-static {v4, v5}, Lcom/google/android/gms/internal/ads/zz;->E(Lcom/google/android/gms/internal/ads/zz;I)V

    .line 157
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    move-result-object v1

    check-cast v1, Lcom/google/android/gms/internal/ads/zz;

    const-class v4, Lcom/google/android/gms/internal/ads/hw;

    .line 158
    invoke-static {v1, v4}, Lcom/google/android/gms/internal/ads/uw;->a(Lcom/google/android/gms/internal/ads/zz;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    .line 159
    check-cast v1, Lcom/google/android/gms/internal/ads/hw;

    .line 160
    iget-object v4, p1, Lcom/google/android/gms/internal/ads/hy;->e:Lcom/google/android/gms/internal/ads/Uz;

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    if-eq v5, v3, :cond_6

    const/4 v3, 0x2

    if-eq v5, v3, :cond_5

    if-eq v5, v0, :cond_4

    if-ne v5, v2, :cond_3

    goto :goto_2

    .line 161
    :cond_3
    new-instance p1, Ljava/security/GeneralSecurityException;

    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "unknown output prefix type "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 162
    :cond_4
    sget-object p1, Lcom/google/android/gms/internal/ads/Ux;->a:Lcom/google/android/gms/internal/ads/kA;

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object p1

    goto :goto_3

    .line 163
    :cond_5
    :goto_2
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/hy;->f:Ljava/lang/Integer;

    .line 164
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-static {p1}, Lcom/google/android/gms/internal/ads/Ux;->a(I)Lcom/google/android/gms/internal/ads/kA;

    move-result-object p1

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object p1

    goto :goto_3

    .line 165
    :cond_6
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/hy;->f:Ljava/lang/Integer;

    .line 166
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-static {p1}, Lcom/google/android/gms/internal/ads/Ux;->b(I)Lcom/google/android/gms/internal/ads/kA;

    move-result-object p1

    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/kA;->b()[B

    move-result-object p1

    :goto_3
    new-instance v0, Lcom/google/android/gms/internal/ads/xx;

    .line 167
    invoke-direct {v0, v1, p1}, Lcom/google/android/gms/internal/ads/xx;-><init>(Lcom/google/android/gms/internal/ads/hw;[B)V

    return-object v0

    :pswitch_data_0
    .packed-switch 0x6
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public b()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/rs;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 9
    .line 10
    .line 11
    throw v0

    .line 12
    :pswitch_0
    new-instance v0, Landroid/os/HandlerThread;

    .line 13
    .line 14
    const-string v1, "OverlayDisplayService"

    .line 15
    .line 16
    const/16 v2, 0xa

    .line 17
    .line 18
    invoke-direct {v0, v1, v2}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 22
    .line 23
    .line 24
    new-instance v1, Landroid/os/Handler;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-direct {v1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 31
    .line 32
    .line 33
    return-object v1

    .line 34
    :pswitch_1
    const/4 v0, -0x1

    .line 35
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    return-object v0

    .line 40
    :pswitch_2
    const/4 v0, -0x1

    .line 41
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    return-object v0

    .line 46
    nop

    .line 47
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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

.method public c(Lcom/google/android/gms/internal/ads/hy;)Lcom/google/android/gms/internal/ads/At;
    .locals 4

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/rs;->k:I

    .line 2
    .line 3
    sparse-switch v0, :sswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey"

    .line 7
    .line 8
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/hy;->a:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_3

    .line 15
    .line 16
    :try_start_0
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/hy;->c:Lcom/google/android/gms/internal/ads/uA;

    .line 17
    .line 18
    sget-object v1, Lcom/google/android/gms/internal/ads/CA;->a:Lcom/google/android/gms/internal/ads/CA;

    .line 19
    .line 20
    sget-object v1, Lcom/google/android/gms/internal/ads/iB;->c:Lcom/google/android/gms/internal/ads/iB;

    .line 21
    .line 22
    sget-object v1, Lcom/google/android/gms/internal/ads/CA;->b:Lcom/google/android/gms/internal/ads/CA;

    .line 23
    .line 24
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/ads/Qy;->z(Lcom/google/android/gms/internal/ads/uA;Lcom/google/android/gms/internal/ads/CA;)Lcom/google/android/gms/internal/ads/Qy;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Qy;->x()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Qy;->A()Lcom/google/android/gms/internal/ads/Vy;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/Vy;->x()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_1

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Qy;->B()Lcom/google/android/gms/internal/ads/tz;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/tz;->x()I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_0

    .line 53
    .line 54
    new-instance v1, Lcom/google/android/gms/internal/ads/g6;

    .line 55
    .line 56
    const/4 v2, 0x7

    .line 57
    invoke-direct {v1, v2}, Lcom/google/android/gms/internal/ads/g6;-><init>(I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Qy;->A()Lcom/google/android/gms/internal/ads/Vy;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/Vy;->B()Lcom/google/android/gms/internal/ads/uA;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/uA;->h()I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/g6;->c(I)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Qy;->B()Lcom/google/android/gms/internal/ads/tz;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/tz;->C()Lcom/google/android/gms/internal/ads/uA;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/uA;->h()I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/g6;->i(I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Qy;->A()Lcom/google/android/gms/internal/ads/Vy;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/Vy;->A()Lcom/google/android/gms/internal/ads/Zy;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/Zy;->x()I

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/g6;->l(I)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Qy;->B()Lcom/google/android/gms/internal/ads/tz;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/tz;->B()Lcom/google/android/gms/internal/ads/xz;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/xz;->x()I

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/g6;->n(I)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Qy;->B()Lcom/google/android/gms/internal/ads/tz;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/tz;->B()Lcom/google/android/gms/internal/ads/xz;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/xz;->y()Lcom/google/android/gms/internal/ads/rz;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    invoke-static {v2}, Lcom/google/android/gms/internal/ads/kx;->a(Lcom/google/android/gms/internal/ads/rz;)Lcom/google/android/gms/internal/ads/Gw;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    iput-object v2, v1, Lcom/google/android/gms/internal/ads/g6;->o:Ljava/lang/Object;

    .line 137
    .line 138
    iget-object v2, p1, Lcom/google/android/gms/internal/ads/hy;->e:Lcom/google/android/gms/internal/ads/Uz;

    .line 139
    .line 140
    invoke-static {v2}, Lcom/google/android/gms/internal/ads/kx;->b(Lcom/google/android/gms/internal/ads/Uz;)Lcom/google/android/gms/internal/ads/mw;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    iput-object v2, v1, Lcom/google/android/gms/internal/ads/g6;->p:Ljava/lang/Object;

    .line 145
    .line 146
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/g6;->r()Lcom/google/android/gms/internal/ads/Hw;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    new-instance v2, Lq3/b;

    .line 151
    .line 152
    const/16 v3, 0x9

    .line 153
    .line 154
    invoke-direct {v2, v3}, Lq3/b;-><init>(I)V

    .line 155
    .line 156
    .line 157
    iput-object v1, v2, Lq3/b;->k:Ljava/lang/Object;

    .line 158
    .line 159
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Qy;->A()Lcom/google/android/gms/internal/ads/Vy;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/Vy;->B()Lcom/google/android/gms/internal/ads/uA;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/uA;->c()[B

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/pt;->v([B)Lcom/google/android/gms/internal/ads/pt;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    iput-object v1, v2, Lq3/b;->l:Ljava/lang/Object;

    .line 176
    .line 177
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Qy;->B()Lcom/google/android/gms/internal/ads/tz;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/tz;->C()Lcom/google/android/gms/internal/ads/uA;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/uA;->c()[B

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/pt;->v([B)Lcom/google/android/gms/internal/ads/pt;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    iput-object v0, v2, Lq3/b;->m:Ljava/lang/Object;

    .line 194
    .line 195
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/hy;->f:Ljava/lang/Integer;

    .line 196
    .line 197
    iput-object p1, v2, Lq3/b;->n:Ljava/lang/Object;

    .line 198
    .line 199
    invoke-virtual {v2}, Lq3/b;->u()Lcom/google/android/gms/internal/ads/Cw;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    return-object p1

    .line 204
    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 205
    .line 206
    const-string v0, "Only version 0 keys inner HMAC keys are accepted"

    .line 207
    .line 208
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    throw p1

    .line 212
    :cond_1
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 213
    .line 214
    const-string v0, "Only version 0 keys inner AES CTR keys are accepted"

    .line 215
    .line 216
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    throw p1

    .line 220
    :cond_2
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 221
    .line 222
    const-string v0, "Only version 0 keys are accepted"

    .line 223
    .line 224
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    throw p1
    :try_end_0
    .catch Lcom/google/android/gms/internal/ads/TA; {:try_start_0 .. :try_end_0} :catch_0

    .line 228
    :catch_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 229
    .line 230
    const-string v0, "Parsing AesCtrHmacAeadKey failed"

    .line 231
    .line 232
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    throw p1

    .line 236
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 237
    .line 238
    const-string v0, "Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey"

    .line 239
    .line 240
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    throw p1

    .line 244
    :sswitch_0
    const-string v0, "KmsEnvelopeAeadKeys are only accepted with version 0, got "

    .line 245
    .line 246
    const-string v1, "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey"

    .line 247
    .line 248
    iget-object v2, p1, Lcom/google/android/gms/internal/ads/hy;->a:Ljava/lang/String;

    .line 249
    .line 250
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v1

    .line 254
    if-eqz v1, :cond_5

    .line 255
    .line 256
    :try_start_1
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/hy;->c:Lcom/google/android/gms/internal/ads/uA;

    .line 257
    .line 258
    sget-object v2, Lcom/google/android/gms/internal/ads/CA;->a:Lcom/google/android/gms/internal/ads/CA;

    .line 259
    .line 260
    sget-object v2, Lcom/google/android/gms/internal/ads/iB;->c:Lcom/google/android/gms/internal/ads/iB;

    .line 261
    .line 262
    sget-object v2, Lcom/google/android/gms/internal/ads/CA;->b:Lcom/google/android/gms/internal/ads/CA;

    .line 263
    .line 264
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/ads/Rz;->z(Lcom/google/android/gms/internal/ads/uA;Lcom/google/android/gms/internal/ads/CA;)Lcom/google/android/gms/internal/ads/Rz;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/Rz;->x()I

    .line 269
    .line 270
    .line 271
    move-result v2

    .line 272
    if-nez v2, :cond_4

    .line 273
    .line 274
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/Rz;->A()Lcom/google/android/gms/internal/ads/Tz;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/hy;->e:Lcom/google/android/gms/internal/ads/Uz;

    .line 279
    .line 280
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/ads/ex;->a(Lcom/google/android/gms/internal/ads/Tz;Lcom/google/android/gms/internal/ads/Uz;)Lcom/google/android/gms/internal/ads/dx;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/hy;->f:Ljava/lang/Integer;

    .line 285
    .line 286
    invoke-static {v0, p1}, Lcom/google/android/gms/internal/ads/bx;->d0(Lcom/google/android/gms/internal/ads/dx;Ljava/lang/Integer;)Lcom/google/android/gms/internal/ads/bx;

    .line 287
    .line 288
    .line 289
    move-result-object p1

    .line 290
    return-object p1

    .line 291
    :catch_1
    move-exception p1

    .line 292
    goto :goto_0

    .line 293
    :cond_4
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 294
    .line 295
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    throw p1
    :try_end_1
    .catch Lcom/google/android/gms/internal/ads/TA; {:try_start_1 .. :try_end_1} :catch_1

    .line 307
    :goto_0
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 308
    .line 309
    const-string v1, "Parsing KmsEnvelopeAeadKey failed: "

    .line 310
    .line 311
    invoke-direct {v0, v1, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 312
    .line 313
    .line 314
    throw v0

    .line 315
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 316
    .line 317
    const-string v0, "Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseKey"

    .line 318
    .line 319
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    throw p1

    .line 323
    :sswitch_1
    const-string v0, "KmsAeadKey are only accepted with version 0, got "

    .line 324
    .line 325
    const-string v1, "type.googleapis.com/google.crypto.tink.KmsAeadKey"

    .line 326
    .line 327
    iget-object v2, p1, Lcom/google/android/gms/internal/ads/hy;->a:Ljava/lang/String;

    .line 328
    .line 329
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result v1

    .line 333
    if-eqz v1, :cond_7

    .line 334
    .line 335
    :try_start_2
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/hy;->c:Lcom/google/android/gms/internal/ads/uA;

    .line 336
    .line 337
    sget-object v2, Lcom/google/android/gms/internal/ads/CA;->a:Lcom/google/android/gms/internal/ads/CA;

    .line 338
    .line 339
    sget-object v2, Lcom/google/android/gms/internal/ads/iB;->c:Lcom/google/android/gms/internal/ads/iB;

    .line 340
    .line 341
    sget-object v2, Lcom/google/android/gms/internal/ads/CA;->b:Lcom/google/android/gms/internal/ads/CA;

    .line 342
    .line 343
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/ads/Nz;->z(Lcom/google/android/gms/internal/ads/uA;Lcom/google/android/gms/internal/ads/CA;)Lcom/google/android/gms/internal/ads/Nz;

    .line 344
    .line 345
    .line 346
    move-result-object v1

    .line 347
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/Nz;->x()I

    .line 348
    .line 349
    .line 350
    move-result v2

    .line 351
    if-nez v2, :cond_6

    .line 352
    .line 353
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/Nz;->A()Lcom/google/android/gms/internal/ads/Pz;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Pz;->A()Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v0

    .line 361
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/hy;->e:Lcom/google/android/gms/internal/ads/Uz;

    .line 362
    .line 363
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/ax;->a(Lcom/google/android/gms/internal/ads/Uz;)Lcom/google/android/gms/internal/ads/Gw;

    .line 364
    .line 365
    .line 366
    move-result-object v1

    .line 367
    new-instance v2, Lcom/google/android/gms/internal/ads/Zw;

    .line 368
    .line 369
    invoke-direct {v2, v0, v1}, Lcom/google/android/gms/internal/ads/Zw;-><init>(Ljava/lang/String;Lcom/google/android/gms/internal/ads/Gw;)V

    .line 370
    .line 371
    .line 372
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/hy;->f:Ljava/lang/Integer;

    .line 373
    .line 374
    invoke-static {v2, p1}, Lcom/google/android/gms/internal/ads/Yw;->d0(Lcom/google/android/gms/internal/ads/Zw;Ljava/lang/Integer;)Lcom/google/android/gms/internal/ads/Yw;

    .line 375
    .line 376
    .line 377
    move-result-object p1

    .line 378
    return-object p1

    .line 379
    :catch_2
    move-exception p1

    .line 380
    goto :goto_1

    .line 381
    :cond_6
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 382
    .line 383
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v1

    .line 387
    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v0

    .line 391
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 392
    .line 393
    .line 394
    throw p1
    :try_end_2
    .catch Lcom/google/android/gms/internal/ads/TA; {:try_start_2 .. :try_end_2} :catch_2

    .line 395
    :goto_1
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 396
    .line 397
    const-string v1, "Parsing KmsAeadKey failed: "

    .line 398
    .line 399
    invoke-direct {v0, v1, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 400
    .line 401
    .line 402
    throw v0

    .line 403
    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 404
    .line 405
    const-string v0, "Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseKey"

    .line 406
    .line 407
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 408
    .line 409
    .line 410
    throw p1

    .line 411
    :sswitch_data_0
    .sparse-switch
        0x11 -> :sswitch_1
        0x15 -> :sswitch_0
    .end sparse-switch
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
.end method

.method public d(Lcom/google/android/gms/internal/ads/rw;)Lcom/google/android/gms/internal/ads/iy;
    .locals 6

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/rs;->k:I

    .line 2
    .line 3
    sparse-switch v0, :sswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/google/android/gms/internal/ads/Lw;

    .line 7
    .line 8
    invoke-static {}, Lcom/google/android/gms/internal/ads/Bz;->x()Lcom/google/android/gms/internal/ads/Az;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "type.googleapis.com/google.crypto.tink.AesEaxKey"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/Az;->h(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lcom/google/android/gms/internal/ads/dz;->y()Lcom/google/android/gms/internal/ads/cz;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {}, Lcom/google/android/gms/internal/ads/fz;->y()Lcom/google/android/gms/internal/ads/ez;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    iget v3, p1, Lcom/google/android/gms/internal/ads/Lw;->b:I

    .line 26
    .line 27
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 28
    .line 29
    .line 30
    iget-object v4, v2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 31
    .line 32
    check-cast v4, Lcom/google/android/gms/internal/ads/fz;

    .line 33
    .line 34
    invoke-static {v4, v3}, Lcom/google/android/gms/internal/ads/fz;->A(Lcom/google/android/gms/internal/ads/fz;I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    check-cast v2, Lcom/google/android/gms/internal/ads/fz;

    .line 42
    .line 43
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 44
    .line 45
    .line 46
    iget-object v3, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 47
    .line 48
    check-cast v3, Lcom/google/android/gms/internal/ads/dz;

    .line 49
    .line 50
    invoke-static {v3, v2}, Lcom/google/android/gms/internal/ads/dz;->B(Lcom/google/android/gms/internal/ads/dz;Lcom/google/android/gms/internal/ads/fz;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 54
    .line 55
    .line 56
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 57
    .line 58
    check-cast v2, Lcom/google/android/gms/internal/ads/dz;

    .line 59
    .line 60
    iget v3, p1, Lcom/google/android/gms/internal/ads/Lw;->a:I

    .line 61
    .line 62
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/ads/dz;->C(Lcom/google/android/gms/internal/ads/dz;I)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Lcom/google/android/gms/internal/ads/dz;

    .line 70
    .line 71
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/lA;->b()Lcom/google/android/gms/internal/ads/sA;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/Az;->i(Lcom/google/android/gms/internal/ads/uA;)V

    .line 76
    .line 77
    .line 78
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Lw;->c:Lcom/google/android/gms/internal/ads/Gw;

    .line 79
    .line 80
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/mx;->b(Lcom/google/android/gms/internal/ads/Gw;)Lcom/google/android/gms/internal/ads/Uz;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/ads/Az;->f(Lcom/google/android/gms/internal/ads/Uz;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    check-cast p1, Lcom/google/android/gms/internal/ads/Bz;

    .line 92
    .line 93
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/iy;->a(Lcom/google/android/gms/internal/ads/Bz;)Lcom/google/android/gms/internal/ads/iy;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    return-object p1

    .line 98
    :sswitch_0
    check-cast p1, Lcom/google/android/gms/internal/ads/Hw;

    .line 99
    .line 100
    invoke-static {}, Lcom/google/android/gms/internal/ads/Bz;->x()Lcom/google/android/gms/internal/ads/Az;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    const-string v1, "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey"

    .line 105
    .line 106
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/Az;->h(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-static {}, Lcom/google/android/gms/internal/ads/Sy;->x()Lcom/google/android/gms/internal/ads/Ry;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-static {}, Lcom/google/android/gms/internal/ads/Xy;->y()Lcom/google/android/gms/internal/ads/Wy;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    invoke-static {}, Lcom/google/android/gms/internal/ads/Zy;->y()Lcom/google/android/gms/internal/ads/Yy;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    iget v4, p1, Lcom/google/android/gms/internal/ads/Hw;->c:I

    .line 122
    .line 123
    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 124
    .line 125
    .line 126
    iget-object v5, v3, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 127
    .line 128
    check-cast v5, Lcom/google/android/gms/internal/ads/Zy;

    .line 129
    .line 130
    invoke-static {v5, v4}, Lcom/google/android/gms/internal/ads/Zy;->A(Lcom/google/android/gms/internal/ads/Zy;I)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    check-cast v3, Lcom/google/android/gms/internal/ads/Zy;

    .line 138
    .line 139
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 140
    .line 141
    .line 142
    iget-object v4, v2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 143
    .line 144
    check-cast v4, Lcom/google/android/gms/internal/ads/Xy;

    .line 145
    .line 146
    invoke-static {v4, v3}, Lcom/google/android/gms/internal/ads/Xy;->B(Lcom/google/android/gms/internal/ads/Xy;Lcom/google/android/gms/internal/ads/Zy;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 150
    .line 151
    .line 152
    iget-object v3, v2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 153
    .line 154
    check-cast v3, Lcom/google/android/gms/internal/ads/Xy;

    .line 155
    .line 156
    iget v4, p1, Lcom/google/android/gms/internal/ads/Hw;->a:I

    .line 157
    .line 158
    invoke-static {v3, v4}, Lcom/google/android/gms/internal/ads/Xy;->C(Lcom/google/android/gms/internal/ads/Xy;I)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    check-cast v2, Lcom/google/android/gms/internal/ads/Xy;

    .line 166
    .line 167
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 168
    .line 169
    .line 170
    iget-object v3, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 171
    .line 172
    check-cast v3, Lcom/google/android/gms/internal/ads/Sy;

    .line 173
    .line 174
    invoke-static {v3, v2}, Lcom/google/android/gms/internal/ads/Sy;->B(Lcom/google/android/gms/internal/ads/Sy;Lcom/google/android/gms/internal/ads/Xy;)V

    .line 175
    .line 176
    .line 177
    invoke-static {}, Lcom/google/android/gms/internal/ads/vz;->z()Lcom/google/android/gms/internal/ads/uz;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/kx;->c(Lcom/google/android/gms/internal/ads/Hw;)Lcom/google/android/gms/internal/ads/xz;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 186
    .line 187
    .line 188
    iget-object v4, v2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 189
    .line 190
    check-cast v4, Lcom/google/android/gms/internal/ads/vz;

    .line 191
    .line 192
    invoke-static {v4, v3}, Lcom/google/android/gms/internal/ads/vz;->D(Lcom/google/android/gms/internal/ads/vz;Lcom/google/android/gms/internal/ads/xz;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 196
    .line 197
    .line 198
    iget-object v3, v2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 199
    .line 200
    check-cast v3, Lcom/google/android/gms/internal/ads/vz;

    .line 201
    .line 202
    iget v4, p1, Lcom/google/android/gms/internal/ads/Hw;->b:I

    .line 203
    .line 204
    invoke-static {v3, v4}, Lcom/google/android/gms/internal/ads/vz;->E(Lcom/google/android/gms/internal/ads/vz;I)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    .line 208
    .line 209
    .line 210
    move-result-object v2

    .line 211
    check-cast v2, Lcom/google/android/gms/internal/ads/vz;

    .line 212
    .line 213
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 214
    .line 215
    .line 216
    iget-object v3, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 217
    .line 218
    check-cast v3, Lcom/google/android/gms/internal/ads/Sy;

    .line 219
    .line 220
    invoke-static {v3, v2}, Lcom/google/android/gms/internal/ads/Sy;->C(Lcom/google/android/gms/internal/ads/Sy;Lcom/google/android/gms/internal/ads/vz;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    check-cast v1, Lcom/google/android/gms/internal/ads/Sy;

    .line 228
    .line 229
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/lA;->b()Lcom/google/android/gms/internal/ads/sA;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/Az;->i(Lcom/google/android/gms/internal/ads/uA;)V

    .line 234
    .line 235
    .line 236
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Hw;->e:Lcom/google/android/gms/internal/ads/mw;

    .line 237
    .line 238
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/kx;->d(Lcom/google/android/gms/internal/ads/mw;)Lcom/google/android/gms/internal/ads/Uz;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/ads/Az;->f(Lcom/google/android/gms/internal/ads/Uz;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    .line 246
    .line 247
    .line 248
    move-result-object p1

    .line 249
    check-cast p1, Lcom/google/android/gms/internal/ads/Bz;

    .line 250
    .line 251
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/iy;->a(Lcom/google/android/gms/internal/ads/Bz;)Lcom/google/android/gms/internal/ads/iy;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    return-object p1

    .line 256
    :sswitch_1
    check-cast p1, Lcom/google/android/gms/internal/ads/dx;

    .line 257
    .line 258
    invoke-static {}, Lcom/google/android/gms/internal/ads/Bz;->x()Lcom/google/android/gms/internal/ads/Az;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    const-string v1, "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey"

    .line 263
    .line 264
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/Az;->h(Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/ex;->b(Lcom/google/android/gms/internal/ads/dx;)Lcom/google/android/gms/internal/ads/Tz;

    .line 268
    .line 269
    .line 270
    move-result-object v1

    .line 271
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/lA;->b()Lcom/google/android/gms/internal/ads/sA;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/Az;->i(Lcom/google/android/gms/internal/ads/uA;)V

    .line 276
    .line 277
    .line 278
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/dx;->a:Lcom/google/android/gms/internal/ads/Gw;

    .line 279
    .line 280
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/ex;->c(Lcom/google/android/gms/internal/ads/Gw;)Lcom/google/android/gms/internal/ads/Uz;

    .line 281
    .line 282
    .line 283
    move-result-object p1

    .line 284
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/ads/Az;->f(Lcom/google/android/gms/internal/ads/Uz;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    .line 288
    .line 289
    .line 290
    move-result-object p1

    .line 291
    check-cast p1, Lcom/google/android/gms/internal/ads/Bz;

    .line 292
    .line 293
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/iy;->a(Lcom/google/android/gms/internal/ads/Bz;)Lcom/google/android/gms/internal/ads/iy;

    .line 294
    .line 295
    .line 296
    move-result-object p1

    .line 297
    return-object p1

    .line 298
    :sswitch_2
    check-cast p1, Lcom/google/android/gms/internal/ads/Zw;

    .line 299
    .line 300
    invoke-static {}, Lcom/google/android/gms/internal/ads/Bz;->x()Lcom/google/android/gms/internal/ads/Az;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    const-string v1, "type.googleapis.com/google.crypto.tink.KmsAeadKey"

    .line 305
    .line 306
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/Az;->h(Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    invoke-static {}, Lcom/google/android/gms/internal/ads/Pz;->x()Lcom/google/android/gms/internal/ads/Oz;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    iget-object v2, p1, Lcom/google/android/gms/internal/ads/Zw;->a:Ljava/lang/String;

    .line 314
    .line 315
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 316
    .line 317
    .line 318
    iget-object v3, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 319
    .line 320
    check-cast v3, Lcom/google/android/gms/internal/ads/Pz;

    .line 321
    .line 322
    invoke-static {v3, v2}, Lcom/google/android/gms/internal/ads/Pz;->B(Lcom/google/android/gms/internal/ads/Pz;Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    .line 326
    .line 327
    .line 328
    move-result-object v1

    .line 329
    check-cast v1, Lcom/google/android/gms/internal/ads/Pz;

    .line 330
    .line 331
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/lA;->b()Lcom/google/android/gms/internal/ads/sA;

    .line 332
    .line 333
    .line 334
    move-result-object v1

    .line 335
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/Az;->i(Lcom/google/android/gms/internal/ads/uA;)V

    .line 336
    .line 337
    .line 338
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Zw;->b:Lcom/google/android/gms/internal/ads/Gw;

    .line 339
    .line 340
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/ax;->b(Lcom/google/android/gms/internal/ads/Gw;)Lcom/google/android/gms/internal/ads/Uz;

    .line 341
    .line 342
    .line 343
    move-result-object p1

    .line 344
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/ads/Az;->f(Lcom/google/android/gms/internal/ads/Uz;)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    .line 348
    .line 349
    .line 350
    move-result-object p1

    .line 351
    check-cast p1, Lcom/google/android/gms/internal/ads/Bz;

    .line 352
    .line 353
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/iy;->a(Lcom/google/android/gms/internal/ads/Bz;)Lcom/google/android/gms/internal/ads/iy;

    .line 354
    .line 355
    .line 356
    move-result-object p1

    .line 357
    return-object p1

    .line 358
    nop

    .line 359
    :sswitch_data_0
    .sparse-switch
        0xe -> :sswitch_2
        0x12 -> :sswitch_1
        0x17 -> :sswitch_0
    .end sparse-switch
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
.end method

.method public e(Lcom/google/android/gms/internal/ads/iy;)Lcom/google/android/gms/internal/ads/rw;
    .locals 3

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/rs;->k:I

    .line 2
    .line 3
    sparse-switch v0, :sswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/iy;->b:Lcom/google/android/gms/internal/ads/Bz;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/Bz;->C()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "type.googleapis.com/google.crypto.tink.AesEaxKey"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    :try_start_0
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/Bz;->B()Lcom/google/android/gms/internal/ads/uA;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget-object v1, Lcom/google/android/gms/internal/ads/CA;->a:Lcom/google/android/gms/internal/ads/CA;

    .line 25
    .line 26
    sget-object v1, Lcom/google/android/gms/internal/ads/iB;->c:Lcom/google/android/gms/internal/ads/iB;

    .line 27
    .line 28
    sget-object v1, Lcom/google/android/gms/internal/ads/CA;->b:Lcom/google/android/gms/internal/ads/CA;

    .line 29
    .line 30
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/ads/dz;->z(Lcom/google/android/gms/internal/ads/uA;Lcom/google/android/gms/internal/ads/CA;)Lcom/google/android/gms/internal/ads/dz;

    .line 31
    .line 32
    .line 33
    move-result-object v0
    :try_end_0
    .catch Lcom/google/android/gms/internal/ads/TA; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    new-instance v1, Landroidx/work/impl/constraints/trackers/h;

    .line 35
    .line 36
    const/16 v2, 0xa

    .line 37
    .line 38
    invoke-direct {v1, v2}, Landroidx/work/impl/constraints/trackers/h;-><init>(I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/dz;->x()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    invoke-virtual {v1, v2}, Landroidx/work/impl/constraints/trackers/h;->u(I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/dz;->A()Lcom/google/android/gms/internal/ads/fz;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fz;->x()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    invoke-virtual {v1, v0}, Landroidx/work/impl/constraints/trackers/h;->s(I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1}, Landroidx/work/impl/constraints/trackers/h;->x()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/Bz;->A()Lcom/google/android/gms/internal/ads/Uz;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/mx;->a(Lcom/google/android/gms/internal/ads/Uz;)Lcom/google/android/gms/internal/ads/Gw;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iput-object p1, v1, Landroidx/work/impl/constraints/trackers/h;->n:Ljava/lang/Object;

    .line 71
    .line 72
    invoke-virtual {v1}, Landroidx/work/impl/constraints/trackers/h;->z()Lcom/google/android/gms/internal/ads/Lw;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    return-object p1

    .line 77
    :catch_0
    move-exception p1

    .line 78
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 79
    .line 80
    const-string v1, "Parsing AesEaxParameters failed: "

    .line 81
    .line 82
    invoke-direct {v0, v1, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 83
    .line 84
    .line 85
    throw v0

    .line 86
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 87
    .line 88
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/Bz;->C()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    const-string v1, "Wrong type URL in call to AesEaxProtoSerialization.parseParameters: "

    .line 97
    .line 98
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    throw v0

    .line 106
    :sswitch_0
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/iy;->b:Lcom/google/android/gms/internal/ads/Bz;

    .line 107
    .line 108
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/Bz;->C()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    const-string v1, "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey"

    .line 113
    .line 114
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-eqz v0, :cond_2

    .line 119
    .line 120
    :try_start_1
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/Bz;->B()Lcom/google/android/gms/internal/ads/uA;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    sget-object v1, Lcom/google/android/gms/internal/ads/CA;->a:Lcom/google/android/gms/internal/ads/CA;

    .line 125
    .line 126
    sget-object v1, Lcom/google/android/gms/internal/ads/iB;->c:Lcom/google/android/gms/internal/ads/iB;

    .line 127
    .line 128
    sget-object v1, Lcom/google/android/gms/internal/ads/CA;->b:Lcom/google/android/gms/internal/ads/CA;

    .line 129
    .line 130
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/ads/Sy;->y(Lcom/google/android/gms/internal/ads/uA;Lcom/google/android/gms/internal/ads/CA;)Lcom/google/android/gms/internal/ads/Sy;

    .line 131
    .line 132
    .line 133
    move-result-object v0
    :try_end_1
    .catch Lcom/google/android/gms/internal/ads/TA; {:try_start_1 .. :try_end_1} :catch_1

    .line 134
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Sy;->A()Lcom/google/android/gms/internal/ads/vz;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/vz;->y()I

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-nez v1, :cond_1

    .line 143
    .line 144
    new-instance v1, Lcom/google/android/gms/internal/ads/g6;

    .line 145
    .line 146
    const/4 v2, 0x7

    .line 147
    invoke-direct {v1, v2}, Lcom/google/android/gms/internal/ads/g6;-><init>(I)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Sy;->z()Lcom/google/android/gms/internal/ads/Xy;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/Xy;->x()I

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/g6;->c(I)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Sy;->A()Lcom/google/android/gms/internal/ads/vz;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/vz;->x()I

    .line 166
    .line 167
    .line 168
    move-result v2

    .line 169
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/g6;->i(I)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Sy;->z()Lcom/google/android/gms/internal/ads/Xy;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/Xy;->A()Lcom/google/android/gms/internal/ads/Zy;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/Zy;->x()I

    .line 181
    .line 182
    .line 183
    move-result v2

    .line 184
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/g6;->l(I)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Sy;->A()Lcom/google/android/gms/internal/ads/vz;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/vz;->C()Lcom/google/android/gms/internal/ads/xz;

    .line 192
    .line 193
    .line 194
    move-result-object v2

    .line 195
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/xz;->x()I

    .line 196
    .line 197
    .line 198
    move-result v2

    .line 199
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/g6;->n(I)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Sy;->A()Lcom/google/android/gms/internal/ads/vz;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/vz;->C()Lcom/google/android/gms/internal/ads/xz;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/xz;->y()Lcom/google/android/gms/internal/ads/rz;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/kx;->a(Lcom/google/android/gms/internal/ads/rz;)Lcom/google/android/gms/internal/ads/Gw;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    iput-object v0, v1, Lcom/google/android/gms/internal/ads/g6;->o:Ljava/lang/Object;

    .line 219
    .line 220
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/Bz;->A()Lcom/google/android/gms/internal/ads/Uz;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/kx;->b(Lcom/google/android/gms/internal/ads/Uz;)Lcom/google/android/gms/internal/ads/mw;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    iput-object p1, v1, Lcom/google/android/gms/internal/ads/g6;->p:Ljava/lang/Object;

    .line 229
    .line 230
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/g6;->r()Lcom/google/android/gms/internal/ads/Hw;

    .line 231
    .line 232
    .line 233
    move-result-object p1

    .line 234
    return-object p1

    .line 235
    :cond_1
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 236
    .line 237
    const-string v0, "Only version 0 keys are accepted"

    .line 238
    .line 239
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    throw p1

    .line 243
    :catch_1
    move-exception p1

    .line 244
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 245
    .line 246
    const-string v1, "Parsing AesCtrHmacAeadParameters failed: "

    .line 247
    .line 248
    invoke-direct {v0, v1, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 249
    .line 250
    .line 251
    throw v0

    .line 252
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 253
    .line 254
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/Bz;->C()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object p1

    .line 258
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object p1

    .line 262
    const-string v1, "Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: "

    .line 263
    .line 264
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object p1

    .line 268
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    throw v0

    .line 272
    :sswitch_1
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/iy;->b:Lcom/google/android/gms/internal/ads/Bz;

    .line 273
    .line 274
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/Bz;->C()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    const-string v1, "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey"

    .line 279
    .line 280
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result v0

    .line 284
    if-eqz v0, :cond_3

    .line 285
    .line 286
    :try_start_2
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/Bz;->B()Lcom/google/android/gms/internal/ads/uA;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    sget-object v1, Lcom/google/android/gms/internal/ads/CA;->a:Lcom/google/android/gms/internal/ads/CA;

    .line 291
    .line 292
    sget-object v1, Lcom/google/android/gms/internal/ads/iB;->c:Lcom/google/android/gms/internal/ads/iB;

    .line 293
    .line 294
    sget-object v1, Lcom/google/android/gms/internal/ads/CA;->b:Lcom/google/android/gms/internal/ads/CA;

    .line 295
    .line 296
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/ads/Tz;->A(Lcom/google/android/gms/internal/ads/uA;Lcom/google/android/gms/internal/ads/CA;)Lcom/google/android/gms/internal/ads/Tz;

    .line 297
    .line 298
    .line 299
    move-result-object v0
    :try_end_2
    .catch Lcom/google/android/gms/internal/ads/TA; {:try_start_2 .. :try_end_2} :catch_2

    .line 300
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/Bz;->A()Lcom/google/android/gms/internal/ads/Uz;

    .line 301
    .line 302
    .line 303
    move-result-object p1

    .line 304
    invoke-static {v0, p1}, Lcom/google/android/gms/internal/ads/ex;->a(Lcom/google/android/gms/internal/ads/Tz;Lcom/google/android/gms/internal/ads/Uz;)Lcom/google/android/gms/internal/ads/dx;

    .line 305
    .line 306
    .line 307
    move-result-object p1

    .line 308
    return-object p1

    .line 309
    :catch_2
    move-exception p1

    .line 310
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 311
    .line 312
    const-string v1, "Parsing KmsEnvelopeAeadKeyFormat failed: "

    .line 313
    .line 314
    invoke-direct {v0, v1, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 315
    .line 316
    .line 317
    throw v0

    .line 318
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 319
    .line 320
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/Bz;->C()Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object p1

    .line 324
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object p1

    .line 328
    const-string v1, "Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseParameters: "

    .line 329
    .line 330
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object p1

    .line 334
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    throw v0

    .line 338
    :sswitch_2
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/iy;->b:Lcom/google/android/gms/internal/ads/Bz;

    .line 339
    .line 340
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/Bz;->C()Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    const-string v1, "type.googleapis.com/google.crypto.tink.KmsAeadKey"

    .line 345
    .line 346
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 347
    .line 348
    .line 349
    move-result v0

    .line 350
    if-eqz v0, :cond_4

    .line 351
    .line 352
    :try_start_3
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/Bz;->B()Lcom/google/android/gms/internal/ads/uA;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    sget-object v1, Lcom/google/android/gms/internal/ads/CA;->a:Lcom/google/android/gms/internal/ads/CA;

    .line 357
    .line 358
    sget-object v1, Lcom/google/android/gms/internal/ads/iB;->c:Lcom/google/android/gms/internal/ads/iB;

    .line 359
    .line 360
    sget-object v1, Lcom/google/android/gms/internal/ads/CA;->b:Lcom/google/android/gms/internal/ads/CA;

    .line 361
    .line 362
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/ads/Pz;->z(Lcom/google/android/gms/internal/ads/uA;Lcom/google/android/gms/internal/ads/CA;)Lcom/google/android/gms/internal/ads/Pz;

    .line 363
    .line 364
    .line 365
    move-result-object v0
    :try_end_3
    .catch Lcom/google/android/gms/internal/ads/TA; {:try_start_3 .. :try_end_3} :catch_3

    .line 366
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Pz;->A()Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v0

    .line 370
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/Bz;->A()Lcom/google/android/gms/internal/ads/Uz;

    .line 371
    .line 372
    .line 373
    move-result-object p1

    .line 374
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/ax;->a(Lcom/google/android/gms/internal/ads/Uz;)Lcom/google/android/gms/internal/ads/Gw;

    .line 375
    .line 376
    .line 377
    move-result-object p1

    .line 378
    new-instance v1, Lcom/google/android/gms/internal/ads/Zw;

    .line 379
    .line 380
    invoke-direct {v1, v0, p1}, Lcom/google/android/gms/internal/ads/Zw;-><init>(Ljava/lang/String;Lcom/google/android/gms/internal/ads/Gw;)V

    .line 381
    .line 382
    .line 383
    return-object v1

    .line 384
    :catch_3
    move-exception p1

    .line 385
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 386
    .line 387
    const-string v1, "Parsing KmsAeadKeyFormat failed: "

    .line 388
    .line 389
    invoke-direct {v0, v1, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 390
    .line 391
    .line 392
    throw v0

    .line 393
    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 394
    .line 395
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/Bz;->C()Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object p1

    .line 399
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object p1

    .line 403
    const-string v1, "Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseParameters: "

    .line 404
    .line 405
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object p1

    .line 409
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 410
    .line 411
    .line 412
    throw v0

    .line 413
    :sswitch_data_0
    .sparse-switch
        0xf -> :sswitch_2
        0x13 -> :sswitch_1
        0x18 -> :sswitch_0
    .end sparse-switch
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
.end method

.method public m(Lcom/google/android/gms/internal/ads/Cl;Ljava/lang/CharSequence;)Ljava/util/Iterator;
    .locals 0

    .line 1
    new-instance p1, Lcom/google/android/gms/internal/ads/It;

    .line 2
    .line 3
    invoke-direct {p1, p2}, Lcom/google/android/gms/internal/ads/Jt;-><init>(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-object p1
    .line 7
    .line 8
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

.method public p(Lr2/l;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p1}, Lr2/l;->f()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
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
.end method
