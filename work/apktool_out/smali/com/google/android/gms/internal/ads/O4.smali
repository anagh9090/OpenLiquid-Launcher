.class public final Lcom/google/android/gms/internal/ads/O4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/x;
.implements Lcom/google/android/gms/internal/ads/R3;
.implements Lcom/google/android/gms/internal/ads/Ds;
.implements LW1/c;
.implements Lcom/google/android/gms/internal/ads/Qv;
.implements Lcom/google/android/gms/internal/ads/Ed;
.implements LG1/c;
.implements Lcom/google/android/gms/internal/ads/zi;


# static fields
.field public static final m:Lcom/google/android/gms/internal/ads/Gy;


# instance fields
.field public final synthetic k:I

.field public l:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/ads/Gy;

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/ads/Gy;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/google/android/gms/internal/ads/O4;->m:Lcom/google/android/gms/internal/ads/Gy;

    .line 9
    .line 10
    return-void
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
.end method

.method public constructor <init>(I)V
    .locals 3

    const/4 v0, 0x0

    iput p1, p0, Lcom/google/android/gms/internal/ads/O4;->k:I

    sparse-switch p1, :sswitch_data_0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void

    .line 32
    :sswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    return-void

    .line 33
    :sswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p1, Lcom/google/android/gms/internal/ads/fo;

    const/16 v0, 0xa

    invoke-direct {p1, v0}, Lcom/google/android/gms/internal/ads/fo;-><init>(I)V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    return-void

    .line 34
    :sswitch_2
    new-instance p1, Lcom/google/android/gms/internal/ads/pt;

    sget-object v1, Lcom/google/android/gms/internal/ads/iB;->c:Lcom/google/android/gms/internal/ads/iB;

    const/4 v1, 0x2

    new-array v1, v1, [Lcom/google/android/gms/internal/ads/bB;

    sget-object v2, Lcom/google/android/gms/internal/ads/q;->v:Lcom/google/android/gms/internal/ads/q;

    aput-object v2, v1, v0

    sget-object v0, Lcom/google/android/gms/internal/ads/O4;->m:Lcom/google/android/gms/internal/ads/Gy;

    const/4 v2, 0x1

    aput-object v0, v1, v2

    const/4 v0, 0x5

    invoke-direct {p1, v0, v1}, Lcom/google/android/gms/internal/ads/pt;-><init>(ILjava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 35
    sget-object v0, Lcom/google/android/gms/internal/ads/RA;->a:Ljava/nio/charset/Charset;

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    return-void

    :sswitch_data_0
    .sparse-switch
        0x1 -> :sswitch_2
        0x2 -> :sswitch_1
        0x9 -> :sswitch_0
    .end sparse-switch
.end method

.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/google/android/gms/internal/ads/O4;->k:I

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/os/Handler;)V
    .locals 2

    const/4 v0, 0x6

    iput v0, p0, Lcom/google/android/gms/internal/ads/O4;->k:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/google/android/gms/internal/ads/A3;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lcom/google/android/gms/internal/ads/A3;-><init>(Landroid/os/Handler;I)V

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/ads/t8;)V
    .locals 5

    const/16 v0, 0xb

    iput v0, p0, Lcom/google/android/gms/internal/ads/O4;->k:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 5
    :try_start_0
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/t8;->h()Ljava/lang/String;
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 6
    :catch_0
    invoke-static {}, LE1/k;->f()V

    .line 7
    :goto_0
    :try_start_1
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/t8;->g()Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :cond_0
    :goto_1
    if-ge v1, v0, :cond_4

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    add-int/lit8 v1, v1, 0x1

    .line 8
    instance-of v3, v2, Landroid/os/IBinder;

    const/4 v4, 0x0

    if-eqz v3, :cond_3

    .line 9
    check-cast v2, Landroid/os/IBinder;

    if-nez v2, :cond_1

    goto :goto_2

    .line 10
    :cond_1
    const-string v3, "com.google.android.gms.ads.internal.formats.client.INativeAdImage"

    .line 11
    invoke-interface {v2, v3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v3

    instance-of v4, v3, Lcom/google/android/gms/internal/ads/y8;

    if-eqz v4, :cond_2

    .line 12
    move-object v4, v3

    check-cast v4, Lcom/google/android/gms/internal/ads/y8;

    goto :goto_2

    :cond_2
    new-instance v4, Lcom/google/android/gms/internal/ads/x8;

    invoke-direct {v4, v2}, Lcom/google/android/gms/internal/ads/x8;-><init>(Landroid/os/IBinder;)V

    :cond_3
    :goto_2
    if-eqz v4, :cond_0

    .line 13
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayList;

    new-instance v3, Lcom/google/android/gms/internal/ads/z8;

    .line 14
    invoke-direct {v3, v4}, Lcom/google/android/gms/internal/ads/z8;-><init>(Lcom/google/android/gms/internal/ads/y8;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    .line 15
    :catch_1
    invoke-static {}, LE1/k;->f()V

    :cond_4
    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/ads/y8;)V
    .locals 1

    const/16 v0, 0x13

    iput v0, p0, Lcom/google/android/gms/internal/ads/O4;->k:I

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    :try_start_0
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/y8;->c()Ld2/a;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 18
    invoke-static {p1}, Ld2/b;->U2(Ld2/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/graphics/drawable/Drawable;
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 19
    :catch_0
    invoke-static {}, LE1/k;->f()V

    .line 20
    :cond_0
    :goto_0
    :try_start_1
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    check-cast p1, Lcom/google/android/gms/internal/ads/y8;

    .line 21
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/y8;->a()Landroid/net/Uri;
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    .line 22
    :catch_1
    invoke-static {}, LE1/k;->f()V

    .line 23
    :goto_1
    :try_start_2
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    check-cast p1, Lcom/google/android/gms/internal/ads/y8;

    .line 24
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/y8;->e()D
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_2

    .line 25
    :catch_2
    invoke-static {}, LE1/k;->f()V

    .line 26
    :goto_2
    :try_start_3
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    check-cast p1, Lcom/google/android/gms/internal/ads/y8;

    .line 27
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/y8;->j()I
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_3

    .line 28
    :catch_3
    invoke-static {}, LE1/k;->f()V

    .line 29
    :goto_3
    :try_start_4
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    check-cast p1, Lcom/google/android/gms/internal/ads/y8;

    .line 30
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/y8;->f()I
    :try_end_4
    .catch Landroid/os/RemoteException; {:try_start_4 .. :try_end_4} :catch_4

    goto :goto_4

    .line 31
    :catch_4
    invoke-static {}, LE1/k;->f()V

    :goto_4
    return-void
.end method

.method private final i(Ljava/lang/Throwable;)V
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
.end method

.method public static m(Landroid/content/Context;)Lcom/google/android/gms/internal/ads/O4;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_2

    .line 3
    .line 4
    const-string v1, "connectivity"

    .line 5
    .line 6
    new-instance v2, Lcom/google/android/gms/internal/ads/O4;

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Landroid/net/ConnectivityManager;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/ads/O4;-><init>(I)V

    .line 16
    .line 17
    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 21
    .line 22
    const/16 v3, 0x18

    .line 23
    .line 24
    if-ge v1, v3, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    :try_start_0
    new-instance v1, Landroidx/work/impl/constraints/trackers/e;

    .line 28
    .line 29
    const/4 v3, 0x2

    .line 30
    invoke-direct {v1, v3, v2}, Landroidx/work/impl/constraints/trackers/e;-><init>(ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-static {p0, v1}, LB2/a;->C(Landroid/net/ConnectivityManager;Landroidx/work/impl/constraints/trackers/e;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    .line 35
    .line 36
    return-object v2

    .line 37
    :catch_0
    const-class p0, Lcom/google/android/gms/internal/ads/O4;

    .line 38
    .line 39
    monitor-enter p0

    .line 40
    :try_start_1
    iput-object v0, v2, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 41
    .line 42
    monitor-exit p0

    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception v0

    .line 45
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    throw v0

    .line 47
    :cond_1
    :goto_0
    return-object v2

    .line 48
    :cond_2
    return-object v0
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
    .line 108
.end method


# virtual methods
.method public a(Lcom/google/android/gms/internal/ads/B;Lcom/google/android/gms/internal/ads/q;)Lcom/google/android/gms/internal/ads/y9;
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/16 v2, 0xa

    .line 5
    .line 6
    move-object/from16 v3, p0

    .line 7
    .line 8
    iget-object v4, v3, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v4, Lcom/google/android/gms/internal/ads/fo;

    .line 11
    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v6, 0x0

    .line 14
    move-object v7, v5

    .line 15
    const/4 v8, 0x0

    .line 16
    :goto_0
    :try_start_0
    iget-object v9, v4, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 17
    .line 18
    invoke-virtual {v0, v9, v6, v2, v6}, Lcom/google/android/gms/internal/ads/B;->D([BIIZ)Z
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    invoke-virtual {v4, v6}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v4}, Lcom/google/android/gms/internal/ads/fo;->w()I

    .line 25
    .line 26
    .line 27
    move-result v9

    .line 28
    const v10, 0x494433

    .line 29
    .line 30
    .line 31
    if-eq v9, v10, :cond_0

    .line 32
    .line 33
    goto/16 :goto_a

    .line 34
    .line 35
    :cond_0
    const/4 v9, 0x3

    .line 36
    invoke-virtual {v4, v9}, Lcom/google/android/gms/internal/ads/fo;->j(I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v4}, Lcom/google/android/gms/internal/ads/fo;->t()I

    .line 40
    .line 41
    .line 42
    move-result v11

    .line 43
    add-int/lit8 v12, v11, 0xa

    .line 44
    .line 45
    if-nez v7, :cond_10

    .line 46
    .line 47
    new-array v7, v12, [B

    .line 48
    .line 49
    iget-object v13, v4, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 50
    .line 51
    invoke-static {v13, v6, v7, v6, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v7, v2, v11, v6}, Lcom/google/android/gms/internal/ads/B;->D([BIIZ)Z

    .line 55
    .line 56
    .line 57
    new-instance v11, Ljava/util/ArrayList;

    .line 58
    .line 59
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 60
    .line 61
    .line 62
    new-instance v13, Lcom/google/android/gms/internal/ads/fo;

    .line 63
    .line 64
    invoke-direct {v13, v12, v7}, Lcom/google/android/gms/internal/ads/fo;-><init>(I[B)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v13}, Lcom/google/android/gms/internal/ads/fo;->n()I

    .line 68
    .line 69
    .line 70
    move-result v7

    .line 71
    const/4 v14, 0x2

    .line 72
    const/4 v15, 0x4

    .line 73
    if-ge v7, v2, :cond_1

    .line 74
    .line 75
    const-string v7, "Data too short to be an ID3 tag"

    .line 76
    .line 77
    invoke-static {v7}, Lcom/google/android/gms/internal/ads/jb;->x(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    :goto_1
    move-object v10, v5

    .line 81
    goto/16 :goto_5

    .line 82
    .line 83
    :cond_1
    invoke-virtual {v13}, Lcom/google/android/gms/internal/ads/fo;->w()I

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    if-eq v7, v10, :cond_2

    .line 88
    .line 89
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    new-array v9, v1, [Ljava/lang/Object;

    .line 94
    .line 95
    aput-object v7, v9, v6

    .line 96
    .line 97
    const-string v7, "%06X"

    .line 98
    .line 99
    invoke-static {v7, v9}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v7

    .line 103
    const-string v9, "Unexpected first three bytes of ID3 tag header: 0x"

    .line 104
    .line 105
    invoke-virtual {v9, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v7

    .line 109
    invoke-static {v7}, Lcom/google/android/gms/internal/ads/jb;->x(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_2
    invoke-virtual {v13}, Lcom/google/android/gms/internal/ads/fo;->u()I

    .line 114
    .line 115
    .line 116
    move-result v7

    .line 117
    invoke-virtual {v13, v1}, Lcom/google/android/gms/internal/ads/fo;->j(I)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v13}, Lcom/google/android/gms/internal/ads/fo;->u()I

    .line 121
    .line 122
    .line 123
    move-result v10

    .line 124
    invoke-virtual {v13}, Lcom/google/android/gms/internal/ads/fo;->t()I

    .line 125
    .line 126
    .line 127
    move-result v16

    .line 128
    if-ne v7, v14, :cond_3

    .line 129
    .line 130
    and-int/lit8 v9, v10, 0x40

    .line 131
    .line 132
    if-eqz v9, :cond_4

    .line 133
    .line 134
    const-string v7, "Skipped ID3 tag with majorVersion=2 and undefined compression scheme"

    .line 135
    .line 136
    invoke-static {v7}, Lcom/google/android/gms/internal/ads/jb;->x(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_3
    if-ne v7, v9, :cond_5

    .line 141
    .line 142
    and-int/lit8 v9, v10, 0x40

    .line 143
    .line 144
    if-eqz v9, :cond_4

    .line 145
    .line 146
    invoke-virtual {v13}, Lcom/google/android/gms/internal/ads/fo;->p()I

    .line 147
    .line 148
    .line 149
    move-result v9

    .line 150
    invoke-virtual {v13, v9}, Lcom/google/android/gms/internal/ads/fo;->j(I)V

    .line 151
    .line 152
    .line 153
    add-int/2addr v9, v15

    .line 154
    sub-int v16, v16, v9

    .line 155
    .line 156
    :cond_4
    :goto_2
    move/from16 v2, v16

    .line 157
    .line 158
    goto :goto_3

    .line 159
    :cond_5
    if-ne v7, v15, :cond_8

    .line 160
    .line 161
    and-int/lit8 v9, v10, 0x40

    .line 162
    .line 163
    if-eqz v9, :cond_6

    .line 164
    .line 165
    invoke-virtual {v13}, Lcom/google/android/gms/internal/ads/fo;->t()I

    .line 166
    .line 167
    .line 168
    move-result v9

    .line 169
    add-int/lit8 v2, v9, -0x4

    .line 170
    .line 171
    invoke-virtual {v13, v2}, Lcom/google/android/gms/internal/ads/fo;->j(I)V

    .line 172
    .line 173
    .line 174
    sub-int v16, v16, v9

    .line 175
    .line 176
    :cond_6
    and-int/lit8 v2, v10, 0x10

    .line 177
    .line 178
    if-eqz v2, :cond_4

    .line 179
    .line 180
    add-int/lit8 v16, v16, -0xa

    .line 181
    .line 182
    goto :goto_2

    .line 183
    :goto_3
    if-ge v7, v15, :cond_7

    .line 184
    .line 185
    and-int/lit16 v9, v10, 0x80

    .line 186
    .line 187
    if-eqz v9, :cond_7

    .line 188
    .line 189
    const/4 v9, 0x1

    .line 190
    goto :goto_4

    .line 191
    :cond_7
    const/4 v9, 0x0

    .line 192
    :goto_4
    new-instance v10, Lcom/google/android/gms/internal/ads/N0;

    .line 193
    .line 194
    invoke-direct {v10, v7, v2, v9}, Lcom/google/android/gms/internal/ads/N0;-><init>(IIZ)V

    .line 195
    .line 196
    .line 197
    goto :goto_5

    .line 198
    :cond_8
    const-string v2, "Skipped ID3 tag with unsupported majorVersion="

    .line 199
    .line 200
    invoke-static {v2, v7}, Lk0/a;->t(Ljava/lang/String;I)V

    .line 201
    .line 202
    .line 203
    goto :goto_1

    .line 204
    :goto_5
    if-nez v10, :cond_9

    .line 205
    .line 206
    :goto_6
    move-object/from16 v10, p2

    .line 207
    .line 208
    move-object v7, v5

    .line 209
    goto :goto_9

    .line 210
    :cond_9
    iget v2, v13, Lcom/google/android/gms/internal/ads/fo;->b:I

    .line 211
    .line 212
    iget v7, v10, Lcom/google/android/gms/internal/ads/N0;->a:I

    .line 213
    .line 214
    if-ne v7, v14, :cond_a

    .line 215
    .line 216
    const/4 v9, 0x6

    .line 217
    goto :goto_7

    .line 218
    :cond_a
    const/16 v9, 0xa

    .line 219
    .line 220
    :goto_7
    iget-boolean v14, v10, Lcom/google/android/gms/internal/ads/N0;->b:Z

    .line 221
    .line 222
    iget v10, v10, Lcom/google/android/gms/internal/ads/N0;->c:I

    .line 223
    .line 224
    if-eqz v14, :cond_b

    .line 225
    .line 226
    invoke-static {v10, v13}, Lcom/google/android/gms/internal/ads/jb;->t(ILcom/google/android/gms/internal/ads/fo;)I

    .line 227
    .line 228
    .line 229
    move-result v10

    .line 230
    :cond_b
    add-int/2addr v2, v10

    .line 231
    invoke-virtual {v13, v2}, Lcom/google/android/gms/internal/ads/fo;->h(I)V

    .line 232
    .line 233
    .line 234
    invoke-static {v13, v7, v9, v6}, Lcom/google/android/gms/internal/ads/jb;->D(Lcom/google/android/gms/internal/ads/fo;IIZ)Z

    .line 235
    .line 236
    .line 237
    move-result v2

    .line 238
    if-nez v2, :cond_d

    .line 239
    .line 240
    if-ne v7, v15, :cond_c

    .line 241
    .line 242
    invoke-static {v13, v15, v9, v1}, Lcom/google/android/gms/internal/ads/jb;->D(Lcom/google/android/gms/internal/ads/fo;IIZ)Z

    .line 243
    .line 244
    .line 245
    move-result v2

    .line 246
    if-eqz v2, :cond_c

    .line 247
    .line 248
    const/4 v2, 0x1

    .line 249
    goto :goto_8

    .line 250
    :cond_c
    const-string v2, "Failed to validate ID3 tag with majorVersion="

    .line 251
    .line 252
    invoke-static {v2, v7}, Lk0/a;->t(Ljava/lang/String;I)V

    .line 253
    .line 254
    .line 255
    goto :goto_6

    .line 256
    :cond_d
    const/4 v2, 0x0

    .line 257
    :cond_e
    :goto_8
    invoke-virtual {v13}, Lcom/google/android/gms/internal/ads/fo;->n()I

    .line 258
    .line 259
    .line 260
    move-result v10

    .line 261
    if-lt v10, v9, :cond_f

    .line 262
    .line 263
    move-object/from16 v10, p2

    .line 264
    .line 265
    invoke-static {v7, v13, v2, v10}, Lcom/google/android/gms/internal/ads/jb;->E(ILcom/google/android/gms/internal/ads/fo;ZLcom/google/android/gms/internal/ads/q;)Lcom/google/android/gms/internal/ads/O0;

    .line 266
    .line 267
    .line 268
    move-result-object v14

    .line 269
    if-eqz v14, :cond_e

    .line 270
    .line 271
    invoke-virtual {v11, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    goto :goto_8

    .line 275
    :cond_f
    move-object/from16 v10, p2

    .line 276
    .line 277
    new-instance v2, Lcom/google/android/gms/internal/ads/y9;

    .line 278
    .line 279
    invoke-direct {v2, v11}, Lcom/google/android/gms/internal/ads/y9;-><init>(Ljava/util/List;)V

    .line 280
    .line 281
    .line 282
    move-object v7, v2

    .line 283
    goto :goto_9

    .line 284
    :cond_10
    move-object/from16 v10, p2

    .line 285
    .line 286
    invoke-virtual {v0, v11, v6}, Lcom/google/android/gms/internal/ads/B;->g(IZ)Z

    .line 287
    .line 288
    .line 289
    :goto_9
    add-int/2addr v8, v12

    .line 290
    const/16 v2, 0xa

    .line 291
    .line 292
    goto/16 :goto_0

    .line 293
    .line 294
    :catch_0
    :goto_a
    iput v6, v0, Lcom/google/android/gms/internal/ads/B;->p:I

    .line 295
    .line 296
    invoke-virtual {v0, v8, v6}, Lcom/google/android/gms/internal/ads/B;->g(IZ)Z

    .line 297
    .line 298
    .line 299
    return-object v7
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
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
.end method

.method public b()Ljava/io/File;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/io/File;

    .line 4
    .line 5
    return-object v0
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
.end method

.method public c(Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReference;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 3
    .line 4
    check-cast v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v1, Ljava/util/HashMap;

    .line 20
    .line 21
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v0, Ljava/util/HashMap;

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 37
    .line 38
    return-object p1

    .line 39
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    throw p1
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
    .line 108
.end method

.method public d(LD1/g;)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/O4;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/google/android/gms/internal/ads/eb;

    .line 9
    .line 10
    invoke-virtual {p1}, LD1/g;->d()LB1/A0;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {v0, p1}, Lcom/google/android/gms/internal/ads/eb;->q(LB1/A0;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catch_0
    invoke-static {}, LE1/k;->f()V

    .line 19
    .line 20
    .line 21
    :goto_0
    return-void

    .line 22
    :pswitch_0
    :try_start_1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lcom/google/android/gms/internal/ads/cb;

    .line 25
    .line 26
    invoke-virtual {p1}, LD1/g;->d()LB1/A0;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-interface {v0, p1}, Lcom/google/android/gms/internal/ads/cb;->q(LB1/A0;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :catch_1
    invoke-static {}, LE1/k;->f()V

    .line 35
    .line 36
    .line 37
    :goto_1
    return-void

    .line 38
    :pswitch_1
    :try_start_2
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, Lcom/google/android/gms/internal/ads/ab;

    .line 41
    .line 42
    invoke-virtual {p1}, LD1/g;->d()LB1/A0;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-interface {v0, p1}, Lcom/google/android/gms/internal/ads/ab;->q(LB1/A0;)V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_2

    .line 47
    .line 48
    .line 49
    goto :goto_2

    .line 50
    :catch_2
    invoke-static {}, LE1/k;->f()V

    .line 51
    .line 52
    .line 53
    :goto_2
    return-void

    .line 54
    :pswitch_2
    :try_start_3
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v0, Lcom/google/android/gms/internal/ads/Xa;

    .line 57
    .line 58
    invoke-virtual {p1}, LD1/g;->d()LB1/A0;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-interface {v0, p1}, Lcom/google/android/gms/internal/ads/Xa;->q(LB1/A0;)V
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_3

    .line 63
    .line 64
    .line 65
    goto :goto_3

    .line 66
    :catch_3
    invoke-static {}, LE1/k;->f()V

    .line 67
    .line 68
    .line 69
    :goto_3
    return-void

    .line 70
    nop

    .line 71
    :pswitch_data_0
    .packed-switch 0xf
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
    .line 108
.end method

.method public e(IJ)V
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    sub-long/2addr v0, p2

    .line 6
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p2, LV0/b;

    .line 9
    .line 10
    invoke-virtual {p2, p1, v0, v1}, LV0/b;->h(IJ)V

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

.method public f(J)J
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/google/android/gms/internal/ads/N;

    .line 4
    .line 5
    iget v1, v0, Lcom/google/android/gms/internal/ads/N;->e:I

    .line 6
    .line 7
    int-to-long v1, v1

    .line 8
    mul-long p1, p1, v1

    .line 9
    .line 10
    const-wide/32 v1, 0xf4240

    .line 11
    .line 12
    .line 13
    div-long/2addr p1, v1

    .line 14
    const-wide/16 v1, -0x1

    .line 15
    .line 16
    iget-wide v3, v0, Lcom/google/android/gms/internal/ads/N;->j:J

    .line 17
    .line 18
    add-long/2addr v3, v1

    .line 19
    invoke-static {p1, p2, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 20
    .line 21
    .line 22
    move-result-wide p1

    .line 23
    const-wide/16 v0, 0x0

    .line 24
    .line 25
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->max(JJ)J

    .line 26
    .line 27
    .line 28
    move-result-wide p1

    .line 29
    return-wide p1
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

.method public f0(LT1/b;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lcom/google/android/gms/internal/ads/g6;

    .line 4
    .line 5
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/g6;->m:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter p1

    .line 8
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lcom/google/android/gms/internal/ads/g6;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    iput-object v1, v0, Lcom/google/android/gms/internal/ads/g6;->p:Ljava/lang/Object;

    .line 14
    .line 15
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/g6;->n:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v2, Lcom/google/android/gms/internal/ads/i6;

    .line 18
    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    iput-object v1, v0, Lcom/google/android/gms/internal/ads/g6;->n:Ljava/lang/Object;

    .line 22
    .line 23
    :cond_0
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/g6;->m:Ljava/lang/Object;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 26
    .line 27
    .line 28
    monitor-exit p1

    .line 29
    return-void

    .line 30
    :catchall_0
    move-exception v0

    .line 31
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    throw v0
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public g(IJLjava/lang/String;)V
    .locals 9

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    sub-long v4, v0, p2

    .line 6
    .line 7
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 8
    .line 9
    move-object v2, p2

    .line 10
    check-cast v2, LV0/b;

    .line 11
    .line 12
    const/4 v7, 0x0

    .line 13
    const/4 v6, 0x0

    .line 14
    move v3, p1

    .line 15
    move-object v8, p4

    .line 16
    invoke-virtual/range {v2 .. v8}, LV0/b;->k(IJLjava/lang/Exception;Ljava/lang/String;Ljava/lang/String;)Lr2/l;

    .line 17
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
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
.end method

.method public h(Landroid/os/Handler;Lcom/google/android/gms/internal/ads/WC;Lcom/google/android/gms/internal/ads/WC;)[Lcom/google/android/gms/internal/ads/VE;
    .locals 10

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x1

    .line 4
    new-instance v3, Lcom/google/android/gms/internal/ads/wE;

    .line 5
    .line 6
    new-instance v4, Lcom/google/android/gms/internal/ads/Ns;

    .line 7
    .line 8
    iget-object v5, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 9
    .line 10
    move-object v9, v5

    .line 11
    check-cast v9, Lcom/google/android/gms/internal/ads/Be;

    .line 12
    .line 13
    move-object v5, v4

    .line 14
    iget-object v4, v9, Lcom/google/android/gms/internal/ads/Be;->k:Landroid/content/Context;

    .line 15
    .line 16
    invoke-direct {v5, v4}, Lcom/google/android/gms/internal/ads/Ns;-><init>(Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    iget-boolean v6, v5, Lcom/google/android/gms/internal/ads/Ns;->k:Z

    .line 20
    .line 21
    xor-int/2addr v6, v2

    .line 22
    invoke-static {v6}, Lcom/google/android/gms/internal/ads/K;->W(Z)V

    .line 23
    .line 24
    .line 25
    iput-boolean v2, v5, Lcom/google/android/gms/internal/ads/Ns;->k:Z

    .line 26
    .line 27
    iget-object v6, v5, Lcom/google/android/gms/internal/ads/Ns;->n:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v6, Lcom/google/android/gms/internal/ads/Bt;

    .line 30
    .line 31
    if-nez v6, :cond_0

    .line 32
    .line 33
    new-instance v6, Lcom/google/android/gms/internal/ads/Bt;

    .line 34
    .line 35
    new-array v7, v1, [Lcom/google/android/gms/internal/ads/eh;

    .line 36
    .line 37
    invoke-direct {v6, v7}, Lcom/google/android/gms/internal/ads/Bt;-><init>([Lcom/google/android/gms/internal/ads/eh;)V

    .line 38
    .line 39
    .line 40
    iput-object v6, v5, Lcom/google/android/gms/internal/ads/Ns;->n:Ljava/lang/Object;

    .line 41
    .line 42
    :cond_0
    iget-object v6, v5, Lcom/google/android/gms/internal/ads/Ns;->o:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v6, Lcom/google/android/gms/internal/ads/oy;

    .line 45
    .line 46
    if-nez v6, :cond_1

    .line 47
    .line 48
    new-instance v6, Lcom/google/android/gms/internal/ads/oy;

    .line 49
    .line 50
    invoke-direct {v6, v4}, Lcom/google/android/gms/internal/ads/oy;-><init>(Landroid/content/Context;)V

    .line 51
    .line 52
    .line 53
    iput-object v6, v5, Lcom/google/android/gms/internal/ads/Ns;->o:Ljava/lang/Object;

    .line 54
    .line 55
    :cond_1
    new-instance v8, Lcom/google/android/gms/internal/ads/uE;

    .line 56
    .line 57
    invoke-direct {v8, v5}, Lcom/google/android/gms/internal/ads/uE;-><init>(Lcom/google/android/gms/internal/ads/Ns;)V

    .line 58
    .line 59
    .line 60
    new-instance v5, Lcom/google/android/gms/internal/ads/an;

    .line 61
    .line 62
    invoke-direct {v5, v4, v0}, Lcom/google/android/gms/internal/ads/an;-><init>(Landroid/content/Context;I)V

    .line 63
    .line 64
    .line 65
    move-object v6, p1

    .line 66
    move-object v7, p3

    .line 67
    invoke-direct/range {v3 .. v8}, Lcom/google/android/gms/internal/ads/wE;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/ads/an;Landroid/os/Handler;Lcom/google/android/gms/internal/ads/WC;Lcom/google/android/gms/internal/ads/uE;)V

    .line 68
    .line 69
    .line 70
    new-instance p1, Lcom/google/android/gms/internal/ads/b;

    .line 71
    .line 72
    new-instance p3, Lcom/google/android/gms/internal/ads/an;

    .line 73
    .line 74
    iget-object v4, v9, Lcom/google/android/gms/internal/ads/Be;->k:Landroid/content/Context;

    .line 75
    .line 76
    invoke-direct {p3, v4, v0}, Lcom/google/android/gms/internal/ads/an;-><init>(Landroid/content/Context;I)V

    .line 77
    .line 78
    .line 79
    invoke-direct {p1, v4, p3, v6, p2}, Lcom/google/android/gms/internal/ads/b;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/ads/an;Landroid/os/Handler;Lcom/google/android/gms/internal/ads/WC;)V

    .line 80
    .line 81
    .line 82
    const/4 p2, 0x2

    .line 83
    new-array p2, p2, [Lcom/google/android/gms/internal/ads/VE;

    .line 84
    .line 85
    aput-object v3, p2, v1

    .line 86
    .line 87
    aput-object p1, p2, v2

    .line 88
    .line 89
    return-object p2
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
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
.end method

.method public j(Lcom/google/android/gms/internal/ads/I3;LV0/b;Lcom/google/android/gms/internal/ads/Rv;)V
    .locals 2

    .line 1
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/I3;->o:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x1

    .line 5
    :try_start_0
    iput-boolean v1, p1, Lcom/google/android/gms/internal/ads/I3;->s:Z

    .line 6
    .line 7
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    const-string v0, "post-response"

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lcom/google/android/gms/internal/ads/I3;->d(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    new-instance v0, Lcom/google/android/gms/internal/ads/o;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-direct {v0, p1, p2, p3, v1}, Lcom/google/android/gms/internal/ads/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p1, Lcom/google/android/gms/internal/ads/A3;

    .line 22
    .line 23
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/A3;->l:Landroid/os/Handler;

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    throw p1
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
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
.end method

.method public k(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/O4;->k:I

    .line 2
    .line 3
    sparse-switch v0, :sswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/google/android/gms/internal/ads/E5;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lcom/google/android/gms/internal/ads/D5;

    .line 11
    .line 12
    invoke-interface {p1, v0}, Lcom/google/android/gms/internal/ads/E5;->C0(Lcom/google/android/gms/internal/ads/D5;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :sswitch_0
    check-cast p1, Lcom/google/android/gms/internal/ads/wi;

    .line 17
    .line 18
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lcom/google/android/gms/internal/ads/T6;

    .line 21
    .line 22
    invoke-interface {p1, v0}, Lcom/google/android/gms/internal/ads/wi;->U(Lcom/google/android/gms/internal/ads/T6;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :sswitch_1
    check-cast p1, Lcom/google/android/gms/internal/ads/ji;

    .line 27
    .line 28
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v0, Lcom/google/android/gms/internal/ads/Eq;

    .line 31
    .line 32
    invoke-interface {p1, v0}, Lcom/google/android/gms/internal/ads/ji;->k(Lcom/google/android/gms/internal/ads/Eq;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :sswitch_2
    check-cast p1, Lcom/google/android/gms/internal/ads/Xh;

    .line 37
    .line 38
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, Lcom/google/android/gms/internal/ads/Sg;

    .line 41
    .line 42
    invoke-interface {p1, v0}, Lcom/google/android/gms/internal/ads/Xh;->t0(Lcom/google/android/gms/internal/ads/Sg;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :sswitch_3
    check-cast p1, Lcom/google/android/gms/internal/ads/Ih;

    .line 47
    .line 48
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v0, Lcom/google/android/gms/internal/ads/hj;

    .line 51
    .line 52
    invoke-interface {p1, v0}, Lcom/google/android/gms/internal/ads/Ih;->q0(Lcom/google/android/gms/internal/ads/hj;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :sswitch_4
    check-cast p1, Lcom/google/android/gms/internal/ads/V9;

    .line 57
    .line 58
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v0, LW4/h;

    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/V9;->k:Lcom/google/android/gms/internal/ads/Qe;

    .line 66
    .line 67
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Qe;->k:Lcom/google/android/gms/internal/ads/Se;

    .line 68
    .line 69
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/Se;->N()Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-eqz p1, :cond_0

    .line 74
    .line 75
    const/4 p1, 0x1

    .line 76
    iput p1, v0, LW4/h;->a:I

    .line 77
    .line 78
    :cond_0
    return-void

    .line 79
    :sswitch_data_0
    .sparse-switch
        0xe -> :sswitch_4
        0x18 -> :sswitch_3
        0x19 -> :sswitch_2
        0x1a -> :sswitch_1
        0x1c -> :sswitch_0
    .end sparse-switch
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

.method public l(Ljava/lang/Object;)V
    .locals 8

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/O4;->k:I

    .line 2
    .line 3
    sparse-switch v0, :sswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v6, p1

    .line 7
    check-cast v6, Ljava/lang/String;

    .line 8
    .line 9
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p1, Lcom/google/android/gms/internal/ads/ig;

    .line 12
    .line 13
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/ig;->r:Lcom/google/android/gms/internal/ads/Lq;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/google/android/gms/internal/ads/ig;->p:Lcom/google/android/gms/internal/ads/zq;

    .line 16
    .line 17
    iget-object v7, v3, Lcom/google/android/gms/internal/ads/zq;->c:Ljava/util/List;

    .line 18
    .line 19
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/ig;->q:Lcom/google/android/gms/internal/ads/Mr;

    .line 20
    .line 21
    iget-object v2, p1, Lcom/google/android/gms/internal/ads/ig;->o:Lcom/google/android/gms/internal/ads/Eq;

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    const-string v5, ""

    .line 25
    .line 26
    invoke-virtual/range {v1 .. v7}, Lcom/google/android/gms/internal/ads/Mr;->b(Lcom/google/android/gms/internal/ads/Eq;Lcom/google/android/gms/internal/ads/zq;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;)Ljava/util/ArrayList;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    sget-object v2, LA1/r;->A:LA1/r;

    .line 31
    .line 32
    iget-object v2, v2, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 33
    .line 34
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/ig;->k:Landroid/content/Context;

    .line 35
    .line 36
    invoke-virtual {v2, p1}, Lcom/google/android/gms/internal/ads/wd;->a(Landroid/content/Context;)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    const/4 v2, 0x1

    .line 41
    if-eq v2, p1, :cond_0

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const/4 v2, 0x2

    .line 45
    :goto_0
    invoke-virtual {v0, v2, v1}, Lcom/google/android/gms/internal/ads/Lq;->c(ILjava/util/ArrayList;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :sswitch_0
    check-cast p1, Ljava/lang/Void;

    .line 50
    .line 51
    sget-object p1, Lcom/google/android/gms/internal/ads/Sc;->l:Ljava/util/List;

    .line 52
    .line 53
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v0, LW2/a;

    .line 56
    .line 57
    invoke-interface {p1, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :sswitch_1
    check-cast p1, Ljava/lang/String;

    .line 62
    .line 63
    new-instance v0, Lcom/google/android/gms/ads/internal/util/w;

    .line 64
    .line 65
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v1, Lcom/google/android/gms/internal/ads/Ie;

    .line 68
    .line 69
    invoke-interface {v1}, Lcom/google/android/gms/internal/ads/Ie;->getContext()Landroid/content/Context;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-interface {v1}, Lcom/google/android/gms/internal/ads/Ie;->m()LE1/a;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    iget-object v1, v1, LE1/a;->k:Ljava/lang/String;

    .line 78
    .line 79
    invoke-direct {v0, v2, v1, p1}, Lcom/google/android/gms/ads/internal/util/w;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, LD/u;->e()LW2/a;

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    nop

    .line 87
    :sswitch_data_0
    .sparse-switch
        0xc -> :sswitch_1
        0x14 -> :sswitch_0
    .end sparse-switch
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

.method public n(Lcom/google/android/gms/internal/ads/O3;)Ljava/util/List;
    .locals 11

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/ads/fo;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/O3;->n:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p1, [B

    .line 6
    .line 7
    invoke-direct {v0, p1}, Lcom/google/android/gms/internal/ads/fo;-><init>([B)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p1, Lcom/google/android/gms/internal/ads/Iu;

    .line 13
    .line 14
    :goto_0
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->n()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-lez v1, :cond_5

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->u()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->u()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    iget v3, v0, Lcom/google/android/gms/internal/ads/fo;->b:I

    .line 29
    .line 30
    add-int/2addr v3, v2

    .line 31
    const/16 v2, 0x86

    .line 32
    .line 33
    if-ne v1, v2, :cond_4

    .line 34
    .line 35
    new-instance p1, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->u()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    and-int/lit8 v1, v1, 0x1f

    .line 45
    .line 46
    const/4 v2, 0x0

    .line 47
    const/4 v4, 0x0

    .line 48
    :goto_1
    if-ge v4, v1, :cond_4

    .line 49
    .line 50
    const/4 v5, 0x3

    .line 51
    sget-object v6, Lcom/google/android/gms/internal/ads/yt;->c:Ljava/nio/charset/Charset;

    .line 52
    .line 53
    invoke-virtual {v0, v5, v6}, Lcom/google/android/gms/internal/ads/fo;->a(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->u()I

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    and-int/lit16 v7, v6, 0x80

    .line 62
    .line 63
    const/4 v8, 0x1

    .line 64
    if-eqz v7, :cond_0

    .line 65
    .line 66
    const/4 v7, 0x1

    .line 67
    goto :goto_2

    .line 68
    :cond_0
    const/4 v7, 0x0

    .line 69
    :goto_2
    if-eqz v7, :cond_1

    .line 70
    .line 71
    and-int/lit8 v6, v6, 0x3f

    .line 72
    .line 73
    const-string v9, "application/cea-708"

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_1
    const-string v9, "application/cea-608"

    .line 77
    .line 78
    const/4 v6, 0x1

    .line 79
    :goto_3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->u()I

    .line 80
    .line 81
    .line 82
    move-result v10

    .line 83
    int-to-byte v10, v10

    .line 84
    invoke-virtual {v0, v8}, Lcom/google/android/gms/internal/ads/fo;->j(I)V

    .line 85
    .line 86
    .line 87
    if-eqz v7, :cond_3

    .line 88
    .line 89
    and-int/lit8 v7, v10, 0x40

    .line 90
    .line 91
    if-eqz v7, :cond_2

    .line 92
    .line 93
    new-array v7, v8, [B

    .line 94
    .line 95
    aput-byte v8, v7, v2

    .line 96
    .line 97
    goto :goto_4

    .line 98
    :cond_2
    new-array v7, v8, [B

    .line 99
    .line 100
    aput-byte v2, v7, v2

    .line 101
    .line 102
    :goto_4
    invoke-static {v7}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v7

    .line 106
    goto :goto_5

    .line 107
    :cond_3
    const/4 v7, 0x0

    .line 108
    :goto_5
    new-instance v8, Lcom/google/android/gms/internal/ads/S;

    .line 109
    .line 110
    invoke-direct {v8}, Lcom/google/android/gms/internal/ads/S;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v8, v9}, Lcom/google/android/gms/internal/ads/S;->b(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    iput-object v5, v8, Lcom/google/android/gms/internal/ads/S;->d:Ljava/lang/String;

    .line 117
    .line 118
    iput v6, v8, Lcom/google/android/gms/internal/ads/S;->D:I

    .line 119
    .line 120
    iput-object v7, v8, Lcom/google/android/gms/internal/ads/S;->n:Ljava/util/List;

    .line 121
    .line 122
    new-instance v5, Lcom/google/android/gms/internal/ads/A0;

    .line 123
    .line 124
    invoke-direct {v5, v8}, Lcom/google/android/gms/internal/ads/A0;-><init>(Lcom/google/android/gms/internal/ads/S;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    add-int/lit8 v4, v4, 0x1

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_4
    invoke-virtual {v0, v3}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 134
    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_5
    return-object p1
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
.end method

.method public w(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/O4;->k:I

    .line 2
    .line 3
    sparse-switch v0, :sswitch_data_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :sswitch_0
    sget-object p1, Lcom/google/android/gms/internal/ads/Sc;->l:Ljava/util/List;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/O4;->l:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v0, LW2/a;

    .line 12
    .line 13
    invoke-interface {p1, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :sswitch_1
    sget-object v0, LA1/r;->A:LA1/r;

    .line 18
    .line 19
    iget-object v0, v0, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 20
    .line 21
    const-string v1, "DefaultGmsgHandlers.attributionReportingManager"

    .line 22
    .line 23
    invoke-virtual {v0, v1, p1}, Lcom/google/android/gms/internal/ads/wd;->i(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :sswitch_data_0
    .sparse-switch
        0xc -> :sswitch_1
        0x14 -> :sswitch_0
    .end sparse-switch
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
