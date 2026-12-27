.class public final LV1/z;
.super LV1/s;
.source "SourceFile"


# instance fields
.field public final b:Lr2/g;

.field public final synthetic c:I

.field public final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(ILr2/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LV1/s;-><init>(I)V

    iput-object p2, p0, LV1/z;->b:Lr2/g;

    return-void
.end method

.method public constructor <init>(LV1/g;Lr2/g;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LV1/z;->c:I

    const/4 v0, 0x4

    .line 2
    invoke-direct {p0, v0, p2}, LV1/z;-><init>(ILr2/g;)V

    iput-object p1, p0, LV1/z;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LV1/w;Lr2/g;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LV1/z;->c:I

    const/4 v0, 0x3

    .line 3
    invoke-direct {p0, v0, p2}, LV1/z;-><init>(ILr2/g;)V

    iput-object p1, p0, LV1/z;->d:Ljava/lang/Object;

    return-void
.end method

.method private final bridge synthetic i(Lm2/h;Z)V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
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

.method private final bridge synthetic j(Lm2/h;Z)V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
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


# virtual methods
.method public final a(LV1/o;)Z
    .locals 1

    .line 1
    iget v0, p0, LV1/z;->c:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, LV1/o;->p:Ljava/util/HashMap;

    .line 7
    .line 8
    iget-object v0, p0, LV1/z;->d:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, LV1/g;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, LV1/w;

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    :goto_0
    return p1

    .line 24
    :pswitch_0
    iget-object p1, p0, LV1/z;->d:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p1, LV1/w;

    .line 27
    .line 28
    iget-object p1, p1, LV1/w;->a:Lg2/g;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    return p1

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final b(LV1/o;)[LT1/d;
    .locals 1

    .line 1
    iget v0, p0, LV1/z;->c:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, LV1/o;->p:Ljava/util/HashMap;

    .line 7
    .line 8
    iget-object v0, p0, LV1/z;->d:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, LV1/g;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, LV1/w;

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    return-object p1

    .line 20
    :pswitch_0
    iget-object p1, p0, LV1/z;->d:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p1, LV1/w;

    .line 23
    .line 24
    iget-object p1, p1, LV1/w;->a:Lg2/g;

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    return-object p1

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final c(Lcom/google/android/gms/common/api/Status;)V
    .locals 1

    .line 1
    new-instance v0, LU1/d;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LU1/d;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LV1/z;->b:Lr2/g;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lr2/g;->c(Ljava/lang/Exception;)V

    .line 9
    .line 10
    .line 11
    return-void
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

.method public final d(Ljava/lang/RuntimeException;)V
    .locals 1

    .line 1
    iget-object v0, p0, LV1/z;->b:Lr2/g;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lr2/g;->c(Ljava/lang/Exception;)V

    .line 4
    .line 5
    .line 6
    return-void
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
.end method

.method public final e(LV1/o;)V
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, LV1/z;->h(LV1/o;)V
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catch_0
    move-exception p1

    .line 6
    iget-object v0, p0, LV1/z;->b:Lr2/g;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lr2/g;->c(Ljava/lang/Exception;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catch_1
    move-exception p1

    .line 13
    invoke-static {p1}, LV1/s;->g(Landroid/os/RemoteException;)Lcom/google/android/gms/common/api/Status;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0, p1}, LV1/z;->c(Lcom/google/android/gms/common/api/Status;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catch_2
    move-exception p1

    .line 22
    invoke-static {p1}, LV1/s;->g(Landroid/os/RemoteException;)Lcom/google/android/gms/common/api/Status;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0, v0}, LV1/z;->c(Lcom/google/android/gms/common/api/Status;)V

    .line 27
    .line 28
    .line 29
    throw p1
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

.method public final bridge synthetic f(Lm2/h;Z)V
    .locals 0

    .line 1
    iget p1, p0, LV1/z;->c:I

    return-void
.end method

.method public final h(LV1/o;)V
    .locals 3

    .line 1
    iget v0, p0, LV1/z;->c:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, LV1/o;->p:Ljava/util/HashMap;

    .line 7
    .line 8
    iget-object v1, p0, LV1/z;->d:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, LV1/g;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, LV1/w;

    .line 17
    .line 18
    iget-object v1, p0, LV1/z;->b:Lr2/g;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object v2, v0, LV1/w;->b:LR0/f;

    .line 23
    .line 24
    iget-object v2, v2, LR0/f;->l:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v2, LD1/g;

    .line 27
    .line 28
    iget-object v2, v2, LD1/g;->d:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v2, LM/f;

    .line 31
    .line 32
    iget-object p1, p1, LV1/o;->l:LU1/c;

    .line 33
    .line 34
    invoke-virtual {v2, p1, v1}, LM/f;->D(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, v0, LV1/w;->a:Lg2/g;

    .line 38
    .line 39
    iget-object p1, p1, Lg2/g;->l:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p1, LV1/i;

    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    iput-object v0, p1, LV1/i;->b:Ljava/lang/Object;

    .line 45
    .line 46
    iput-object v0, p1, LV1/i;->c:Ljava/lang/Object;

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 50
    .line 51
    iget-object v0, v1, Lr2/g;->a:Lr2/l;

    .line 52
    .line 53
    invoke-virtual {v0, p1}, Lr2/l;->j(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    :goto_0
    return-void

    .line 57
    :pswitch_0
    iget-object v0, p0, LV1/z;->d:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v0, LV1/w;

    .line 60
    .line 61
    iget-object v0, v0, LV1/w;->a:Lg2/g;

    .line 62
    .line 63
    iget-object v1, p1, LV1/o;->l:LU1/c;

    .line 64
    .line 65
    iget-object v2, p0, LV1/z;->b:Lr2/g;

    .line 66
    .line 67
    iget-object v0, v0, Lg2/g;->m:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v0, LD1/g;

    .line 70
    .line 71
    iget-object v0, v0, LD1/g;->c:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v0, LA1/p;

    .line 74
    .line 75
    invoke-virtual {v0, v1, v2}, LA1/p;->D(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, LV1/z;->d:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v0, LV1/w;

    .line 81
    .line 82
    iget-object v0, v0, LV1/w;->a:Lg2/g;

    .line 83
    .line 84
    iget-object v0, v0, Lg2/g;->l:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v0, LV1/i;

    .line 87
    .line 88
    iget-object v0, v0, LV1/i;->c:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v0, LV1/g;

    .line 91
    .line 92
    if-eqz v0, :cond_1

    .line 93
    .line 94
    iget-object p1, p1, LV1/o;->p:Ljava/util/HashMap;

    .line 95
    .line 96
    iget-object v1, p0, LV1/z;->d:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v1, LV1/w;

    .line 99
    .line 100
    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    :cond_1
    return-void

    .line 104
    nop

    .line 105
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 106
    .line 107
    .line 108
.end method
