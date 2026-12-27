.class public final Lj2/g;
.super Li2/a;
.source "SourceFile"


# instance fields
.field public l:Lm2/g;


# virtual methods
.method public final v2(Landroid/os/Parcel;I)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-ne p2, v1, :cond_3

    .line 4
    .line 5
    sget-object p2, Lm2/e;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 6
    .line 7
    invoke-static {p1, p2}, Lj2/j;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lm2/e;

    .line 12
    .line 13
    iget-object p2, p0, Lj2/g;->l:Lm2/g;

    .line 14
    .line 15
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    iget-object p1, p1, Lm2/e;->k:Lcom/google/android/gms/common/api/Status;

    .line 19
    .line 20
    iget v2, p1, Lcom/google/android/gms/common/api/Status;->k:I

    .line 21
    .line 22
    if-gtz v2, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    :cond_0
    iget-object p2, p2, Lm2/g;->k:Lr2/g;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    new-instance p1, Lm2/d;

    .line 30
    .line 31
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p2, p1}, Lr2/g;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    iget-object v0, p1, Lcom/google/android/gms/common/api/Status;->m:Landroid/app/PendingIntent;

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    new-instance v0, LU1/j;

    .line 43
    .line 44
    invoke-direct {v0, p1}, LU1/d;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, v0}, Lr2/g;->a(Ljava/lang/Exception;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    new-instance v0, LU1/d;

    .line 52
    .line 53
    invoke-direct {v0, p1}, LU1/d;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p2, v0}, Lr2/g;->a(Ljava/lang/Exception;)V

    .line 57
    .line 58
    .line 59
    :goto_0
    const/4 p1, 0x0

    .line 60
    iput-object p1, p0, Lj2/g;->l:Lm2/g;

    .line 61
    .line 62
    return v1

    .line 63
    :cond_3
    return v0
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
