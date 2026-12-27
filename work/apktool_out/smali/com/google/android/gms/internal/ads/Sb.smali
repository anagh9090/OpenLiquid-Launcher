.class public final Lcom/google/android/gms/internal/ads/Sb;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/Tb;
.implements Lcom/google/android/gms/internal/ads/ij;


# static fields
.field public static final u:Ljava/lang/Object;

.field public static v:Lcom/google/android/gms/internal/ads/Tb;

.field public static w:Lcom/google/android/gms/internal/ads/Tb;

.field public static x:Lcom/google/android/gms/internal/ads/Tb;

.field public static y:Ljava/lang/Boolean;


# instance fields
.field public final k:Landroid/content/Context;

.field public l:Z

.field public final m:Ljava/lang/Object;

.field public final n:Ljava/lang/Object;

.field public final o:Ljava/lang/Object;

.field public final p:Ljava/lang/Object;

.field public q:Ljava/lang/Object;

.field public r:Ljava/lang/Object;

.field public s:Ljava/lang/Object;

.field public t:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/google/android/gms/internal/ads/Sb;->u:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LE1/a;)V
    .locals 3

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/Sb;->m:Ljava/lang/Object;

    new-instance v0, Ljava/util/WeakHashMap;

    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/Sb;->n:Ljava/lang/Object;

    .line 3
    invoke-static {}, Ljava/util/concurrent/Executors;->newCachedThreadPool()Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    invoke-static {v0}, Ljava/util/concurrent/Executors;->unconfigurableExecutorService(Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/Sb;->o:Ljava/lang/Object;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/Sb;->t:Ljava/lang/Object;

    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    :cond_0
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Sb;->k:Landroid/content/Context;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/Sb;->p:Ljava/lang/Object;

    .line 6
    sget-object p2, Lcom/google/android/gms/internal/ads/u7;->X6:Lcom/google/android/gms/internal/ads/r7;

    .line 7
    sget-object v0, LB1/r;->d:LB1/r;

    iget-object v0, v0, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 8
    invoke-virtual {v0, p2}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    move-result-object p2

    .line 9
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    const/4 v0, 0x0

    if-eqz p2, :cond_1

    .line 10
    sget-object p2, LE1/f;->b:Lcom/google/android/gms/internal/ads/Xs;

    if-eqz p1, :cond_1

    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object p2

    if-nez p2, :cond_2

    :catch_0
    :cond_1
    move-object p1, v0

    goto :goto_0

    .line 12
    :cond_2
    :try_start_0
    invoke-static {p1}, Lc2/b;->a(Landroid/content/Context;)LK0/f;

    move-result-object p2

    .line 13
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object p1

    iget-object p1, p1, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    const/4 v1, 0x0

    invoke-virtual {p2, v1, p1}, LK0/f;->e(ILjava/lang/String;)Landroid/content/pm/PackageInfo;

    move-result-object p1
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    :goto_0
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Sb;->q:Ljava/lang/Object;

    sget-object p1, Lcom/google/android/gms/internal/ads/u7;->V6:Lcom/google/android/gms/internal/ads/r7;

    .line 15
    sget-object p2, LB1/r;->d:LB1/r;

    iget-object v1, p2, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 16
    invoke-virtual {v1, p1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    move-result-object v1

    .line 17
    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const-string v2, "unknown"

    if-eqz v1, :cond_3

    .line 18
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    :cond_3
    move-object v1, v2

    :goto_1
    iput-object v1, p0, Lcom/google/android/gms/internal/ads/Sb;->r:Ljava/lang/Object;

    .line 19
    iget-object p2, p2, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    move-result-object p1

    .line 20
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_6

    iget-object p1, p0, Lcom/google/android/gms/internal/ads/Sb;->k:Landroid/content/Context;

    .line 21
    sget-object p2, LE1/f;->b:Lcom/google/android/gms/internal/ads/Xs;

    if-nez p1, :cond_4

    goto :goto_2

    .line 22
    :cond_4
    :try_start_1
    invoke-static {p1}, Lc2/b;->a(Landroid/content/Context;)LK0/f;

    move-result-object p1

    const-string p2, "com.android.vending"

    const/16 v1, 0x80

    .line 23
    invoke-virtual {p1, v1, p2}, LK0/f;->e(ILjava/lang/String;)Landroid/content/pm/PackageInfo;

    move-result-object p1

    if-nez p1, :cond_5

    goto :goto_2

    .line 24
    :cond_5
    iget p1, p1, Landroid/content/pm/PackageInfo;->versionCode:I

    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v0
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_2

    :cond_6
    move-object v0, v2

    .line 25
    :catch_1
    :goto_2
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/Sb;->s:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/google/android/gms/internal/ads/Gw;Landroid/content/Intent;)V
    .locals 1

    .line 40
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/Sb;->o:Ljava/lang/Object;

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Sb;->k:Landroid/content/Context;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/Sb;->n:Ljava/lang/Object;

    const-string p1, "OverlayDisplayService"

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Sb;->r:Ljava/lang/Object;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/Sb;->p:Ljava/lang/Object;

    new-instance p1, Lcom/google/android/gms/internal/ads/rs;

    const/4 p2, 0x3

    .line 41
    invoke-direct {p1, p2}, Lcom/google/android/gms/internal/ads/rs;-><init>(I)V

    .line 42
    instance-of p2, p1, Ljava/io/Serializable;

    if-eqz p2, :cond_0

    new-instance p2, Lcom/google/android/gms/internal/ads/Mt;

    .line 43
    invoke-direct {p2, p1}, Lcom/google/android/gms/internal/ads/Mt;-><init>(Lcom/google/android/gms/internal/ads/Lt;)V

    goto :goto_0

    :cond_0
    new-instance p2, Lcom/google/android/gms/internal/ads/Nt;

    .line 44
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    iput-object p1, p2, Lcom/google/android/gms/internal/ads/Nt;->k:Lcom/google/android/gms/internal/ads/Lt;

    .line 45
    :goto_0
    iput-object p2, p0, Lcom/google/android/gms/internal/ads/Sb;->m:Ljava/lang/Object;

    new-instance p1, Lcom/google/android/gms/internal/ads/st;

    invoke-direct {p1, p0}, Lcom/google/android/gms/internal/ads/st;-><init>(Lcom/google/android/gms/internal/ads/Sb;)V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Sb;->q:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/google/android/gms/internal/ads/Rk;Lcom/google/android/gms/internal/ads/Iq;LE1/a;Lcom/google/android/gms/internal/ads/zq;Lcom/google/android/gms/internal/ads/Cd;Lcom/google/android/gms/internal/ads/Qe;Lcom/google/android/gms/internal/ads/p9;ZLcom/google/android/gms/internal/ads/Vm;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Sb;->k:Landroid/content/Context;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/Sb;->m:Ljava/lang/Object;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/Sb;->n:Ljava/lang/Object;

    iput-object p4, p0, Lcom/google/android/gms/internal/ads/Sb;->p:Ljava/lang/Object;

    iput-object p5, p0, Lcom/google/android/gms/internal/ads/Sb;->o:Ljava/lang/Object;

    iput-object p6, p0, Lcom/google/android/gms/internal/ads/Sb;->q:Ljava/lang/Object;

    iput-object p7, p0, Lcom/google/android/gms/internal/ads/Sb;->r:Ljava/lang/Object;

    iput-object p8, p0, Lcom/google/android/gms/internal/ads/Sb;->s:Ljava/lang/Object;

    iput-boolean p9, p0, Lcom/google/android/gms/internal/ads/Sb;->l:Z

    iput-object p10, p0, Lcom/google/android/gms/internal/ads/Sb;->t:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/google/android/gms/internal/ads/pt;Lcom/google/android/gms/internal/ads/mB;Lcom/google/android/gms/internal/ads/YD;)V
    .locals 1

    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Sb;->k:Landroid/content/Context;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/Sb;->t:Ljava/lang/Object;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/Sb;->s:Ljava/lang/Object;

    iput-object p4, p0, Lcom/google/android/gms/internal/ads/Sb;->r:Ljava/lang/Object;

    .line 27
    sget p2, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 28
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p2

    if-eqz p2, :cond_0

    goto :goto_0

    .line 29
    :cond_0
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p2

    .line 30
    :goto_0
    new-instance p3, Landroid/os/Handler;

    const/4 p4, 0x0

    .line 31
    invoke-direct {p3, p2, p4}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/Sb;->m:Ljava/lang/Object;

    sget p2, Lcom/google/android/gms/internal/ads/sp;->a:I

    const/16 v0, 0x17

    if-lt p2, v0, :cond_1

    .line 32
    new-instance p2, Lcom/google/android/gms/internal/ads/WD;

    invoke-direct {p2, p0}, Lcom/google/android/gms/internal/ads/WD;-><init>(Lcom/google/android/gms/internal/ads/Sb;)V

    goto :goto_1

    :cond_1
    move-object p2, p4

    :goto_1
    iput-object p2, p0, Lcom/google/android/gms/internal/ads/Sb;->n:Ljava/lang/Object;

    new-instance p2, Lcom/google/android/gms/internal/ads/zzol;

    .line 33
    invoke-direct {p2, p0}, Lcom/google/android/gms/internal/ads/zzol;-><init>(Lcom/google/android/gms/internal/ads/Sb;)V

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/Sb;->o:Ljava/lang/Object;

    .line 34
    sget-object p2, Lcom/google/android/gms/internal/ads/UD;->c:Lcom/google/android/gms/internal/ads/UD;

    .line 35
    sget-object p2, Lcom/google/android/gms/internal/ads/sp;->c:Ljava/lang/String;

    const-string v0, "Amazon"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    const-string v0, "Xiaomi"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_2

    goto :goto_2

    :cond_2
    move-object p2, p4

    goto :goto_3

    .line 36
    :cond_3
    :goto_2
    const-string p2, "external_surround_sound_enabled"

    .line 37
    invoke-static {p2}, Landroid/provider/Settings$Global;->getUriFor(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p2

    :goto_3
    if-eqz p2, :cond_4

    .line 38
    new-instance p4, Lcom/google/android/gms/internal/ads/XD;

    .line 39
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p1

    invoke-direct {p4, p0, p3, p1, p2}, Lcom/google/android/gms/internal/ads/XD;-><init>(Lcom/google/android/gms/internal/ads/Sb;Landroid/os/Handler;Landroid/content/ContentResolver;Landroid/net/Uri;)V

    :cond_4
    iput-object p4, p0, Lcom/google/android/gms/internal/ads/Sb;->p:Ljava/lang/Object;

    return-void
.end method

.method public static b(Landroid/content/Context;)Lcom/google/android/gms/internal/ads/Tb;
    .locals 3

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/ads/Sb;->u:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/google/android/gms/internal/ads/Sb;->v:Lcom/google/android/gms/internal/ads/Tb;

    .line 5
    .line 6
    if-nez v1, :cond_1

    .line 7
    .line 8
    invoke-static {}, Lcom/google/android/gms/internal/ads/Sb;->l()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    new-instance v1, Lcom/google/android/gms/internal/ads/Sb;

    .line 15
    .line 16
    invoke-static {}, LE1/a;->b()LE1/a;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-direct {v1, p0, v2}, Lcom/google/android/gms/internal/ads/Sb;-><init>(Landroid/content/Context;LE1/a;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, Lcom/google/android/gms/internal/ads/Sb;->v:Lcom/google/android/gms/internal/ads/Tb;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p0

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    new-instance p0, Lcom/google/android/gms/internal/ads/ca;

    .line 29
    .line 30
    const/16 v1, 0xa

    .line 31
    .line 32
    invoke-direct {p0, v1}, Lcom/google/android/gms/internal/ads/ca;-><init>(I)V

    .line 33
    .line 34
    .line 35
    sput-object p0, Lcom/google/android/gms/internal/ads/Sb;->v:Lcom/google/android/gms/internal/ads/Tb;

    .line 36
    .line 37
    :cond_1
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    sget-object p0, Lcom/google/android/gms/internal/ads/Sb;->v:Lcom/google/android/gms/internal/ads/Tb;

    .line 39
    .line 40
    return-object p0

    .line 41
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    throw p0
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

.method public static e(Landroid/content/Context;LE1/a;)Lcom/google/android/gms/internal/ads/Tb;
    .locals 5

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/ads/Sb;->u:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/google/android/gms/internal/ads/Sb;->x:Lcom/google/android/gms/internal/ads/Tb;

    .line 5
    .line 6
    if-nez v1, :cond_4

    .line 7
    .line 8
    sget-object v1, Lcom/google/android/gms/internal/ads/N7;->c:Lcom/google/android/gms/internal/ads/O3;

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Ljava/lang/Boolean;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x0

    .line 21
    const/4 v3, 0x1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    sget-object v1, Lcom/google/android/gms/internal/ads/u7;->Q6:Lcom/google/android/gms/internal/ads/r7;

    .line 25
    .line 26
    sget-object v4, LB1/r;->d:LB1/r;

    .line 27
    .line 28
    iget-object v4, v4, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 29
    .line 30
    invoke-virtual {v4, v1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Ljava/lang/Boolean;

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    sget-object v1, Lcom/google/android/gms/internal/ads/N7;->a:Lcom/google/android/gms/internal/ads/O3;

    .line 43
    .line 44
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Ljava/lang/Boolean;

    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_1

    .line 55
    .line 56
    :cond_0
    const/4 v2, 0x1

    .line 57
    goto :goto_0

    .line 58
    :catchall_0
    move-exception p0

    .line 59
    goto :goto_2

    .line 60
    :cond_1
    :goto_0
    invoke-static {}, Lcom/google/android/gms/internal/ads/Sb;->l()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_2

    .line 65
    .line 66
    new-instance v1, Lcom/google/android/gms/internal/ads/Sb;

    .line 67
    .line 68
    invoke-direct {v1, p0, p1}, Lcom/google/android/gms/internal/ads/Sb;-><init>(Landroid/content/Context;LE1/a;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/Sb;->k()V

    .line 72
    .line 73
    .line 74
    invoke-static {}, Ljava/lang/Thread;->getDefaultUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    new-instance p1, Lcom/google/android/gms/internal/ads/Rb;

    .line 79
    .line 80
    const/4 v2, 0x0

    .line 81
    invoke-direct {p1, v1, p0, v2}, Lcom/google/android/gms/internal/ads/Rb;-><init>(Lcom/google/android/gms/internal/ads/Sb;Ljava/lang/Thread$UncaughtExceptionHandler;I)V

    .line 82
    .line 83
    .line 84
    invoke-static {p1}, Ljava/lang/Thread;->setDefaultUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    .line 85
    .line 86
    .line 87
    sput-object v1, Lcom/google/android/gms/internal/ads/Sb;->x:Lcom/google/android/gms/internal/ads/Tb;

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_2
    if-eqz v2, :cond_3

    .line 91
    .line 92
    new-instance v1, Lcom/google/android/gms/internal/ads/Sb;

    .line 93
    .line 94
    invoke-direct {v1, p0, p1}, Lcom/google/android/gms/internal/ads/Sb;-><init>(Landroid/content/Context;LE1/a;)V

    .line 95
    .line 96
    .line 97
    iput-boolean v3, v1, Lcom/google/android/gms/internal/ads/Sb;->l:Z

    .line 98
    .line 99
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/Sb;->k()V

    .line 100
    .line 101
    .line 102
    invoke-static {}, Ljava/lang/Thread;->getDefaultUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    new-instance p1, Lcom/google/android/gms/internal/ads/Rb;

    .line 107
    .line 108
    const/4 v2, 0x0

    .line 109
    invoke-direct {p1, v1, p0, v2}, Lcom/google/android/gms/internal/ads/Rb;-><init>(Lcom/google/android/gms/internal/ads/Sb;Ljava/lang/Thread$UncaughtExceptionHandler;I)V

    .line 110
    .line 111
    .line 112
    invoke-static {p1}, Ljava/lang/Thread;->setDefaultUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    .line 113
    .line 114
    .line 115
    sput-object v1, Lcom/google/android/gms/internal/ads/Sb;->x:Lcom/google/android/gms/internal/ads/Tb;

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_3
    new-instance p0, Lcom/google/android/gms/internal/ads/ca;

    .line 119
    .line 120
    const/16 p1, 0xa

    .line 121
    .line 122
    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/ads/ca;-><init>(I)V

    .line 123
    .line 124
    .line 125
    sput-object p0, Lcom/google/android/gms/internal/ads/Sb;->x:Lcom/google/android/gms/internal/ads/Tb;

    .line 126
    .line 127
    :cond_4
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 128
    sget-object p0, Lcom/google/android/gms/internal/ads/Sb;->x:Lcom/google/android/gms/internal/ads/Tb;

    .line 129
    .line 130
    return-object p0

    .line 131
    :goto_2
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 132
    throw p0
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
.end method

.method public static f(Landroid/content/Context;)Lcom/google/android/gms/internal/ads/Tb;
    .locals 4

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/ads/Sb;->u:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/google/android/gms/internal/ads/Sb;->w:Lcom/google/android/gms/internal/ads/Tb;

    .line 5
    .line 6
    if-nez v1, :cond_1

    .line 7
    .line 8
    sget-object v1, Lcom/google/android/gms/internal/ads/u7;->R6:Lcom/google/android/gms/internal/ads/r7;

    .line 9
    .line 10
    sget-object v2, LB1/r;->d:LB1/r;

    .line 11
    .line 12
    iget-object v3, v2, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 13
    .line 14
    invoke-virtual {v3, v1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Ljava/lang/Boolean;

    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    sget-object v1, Lcom/google/android/gms/internal/ads/u7;->Q6:Lcom/google/android/gms/internal/ads/r7;

    .line 27
    .line 28
    iget-object v2, v2, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 29
    .line 30
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Ljava/lang/Boolean;

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-nez v1, :cond_0

    .line 41
    .line 42
    new-instance v1, Lcom/google/android/gms/internal/ads/Sb;

    .line 43
    .line 44
    invoke-static {}, LE1/a;->b()LE1/a;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-direct {v1, p0, v2}, Lcom/google/android/gms/internal/ads/Sb;-><init>(Landroid/content/Context;LE1/a;)V

    .line 49
    .line 50
    .line 51
    sput-object v1, Lcom/google/android/gms/internal/ads/Sb;->w:Lcom/google/android/gms/internal/ads/Tb;

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catchall_0
    move-exception p0

    .line 55
    goto :goto_1

    .line 56
    :cond_0
    new-instance p0, Lcom/google/android/gms/internal/ads/ca;

    .line 57
    .line 58
    const/16 v1, 0xa

    .line 59
    .line 60
    invoke-direct {p0, v1}, Lcom/google/android/gms/internal/ads/ca;-><init>(I)V

    .line 61
    .line 62
    .line 63
    sput-object p0, Lcom/google/android/gms/internal/ads/Sb;->w:Lcom/google/android/gms/internal/ads/Tb;

    .line 64
    .line 65
    :cond_1
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    sget-object p0, Lcom/google/android/gms/internal/ads/Sb;->w:Lcom/google/android/gms/internal/ads/Tb;

    .line 67
    .line 68
    return-object p0

    .line 69
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 70
    throw p0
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

.method public static g(Ljava/lang/Throwable;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/io/StringWriter;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/io/StringWriter;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/io/PrintWriter;

    .line 7
    .line 8
    invoke-direct {v1, v0}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v1}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintWriter;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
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

.method public static l()Z
    .locals 7

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->Lb:Lcom/google/android/gms/internal/ads/r7;

    .line 2
    .line 3
    sget-object v1, LB1/r;->d:LB1/r;

    .line 4
    .line 5
    iget-object v2, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 6
    .line 7
    invoke-virtual {v2, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x1

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    sget-object v0, Lcom/google/android/gms/internal/ads/e8;->e:Lcom/google/android/gms/internal/ads/O3;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Ljava/lang/Boolean;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_3

    .line 34
    .line 35
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->Q6:Lcom/google/android/gms/internal/ads/r7;

    .line 36
    .line 37
    iget-object v1, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Ljava/lang/Boolean;

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_3

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_0
    sget-object v0, Lcom/google/android/gms/internal/ads/Sb;->u:Ljava/lang/Object;

    .line 53
    .line 54
    monitor-enter v0

    .line 55
    :try_start_0
    sget-object v4, Lcom/google/android/gms/internal/ads/Sb;->y:Ljava/lang/Boolean;

    .line 56
    .line 57
    if-nez v4, :cond_2

    .line 58
    .line 59
    sget-object v4, LB1/p;->f:LB1/p;

    .line 60
    .line 61
    iget-object v4, v4, LB1/p;->e:Ljava/util/Random;

    .line 62
    .line 63
    const/16 v5, 0x64

    .line 64
    .line 65
    invoke-virtual {v4, v5}, Ljava/util/Random;->nextInt(I)I

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    sget-object v5, Lcom/google/android/gms/internal/ads/u7;->Ib:Lcom/google/android/gms/internal/ads/r7;

    .line 70
    .line 71
    iget-object v6, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 72
    .line 73
    invoke-virtual {v6, v5}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    check-cast v5, Ljava/lang/Integer;

    .line 78
    .line 79
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    if-ge v4, v5, :cond_1

    .line 84
    .line 85
    const/4 v4, 0x1

    .line 86
    goto :goto_0

    .line 87
    :cond_1
    const/4 v4, 0x0

    .line 88
    :goto_0
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    sput-object v4, Lcom/google/android/gms/internal/ads/Sb;->y:Ljava/lang/Boolean;

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :catchall_0
    move-exception v1

    .line 96
    goto :goto_3

    .line 97
    :cond_2
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 98
    sget-object v0, Lcom/google/android/gms/internal/ads/Sb;->y:Ljava/lang/Boolean;

    .line 99
    .line 100
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-eqz v0, :cond_3

    .line 105
    .line 106
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->Q6:Lcom/google/android/gms/internal/ads/r7;

    .line 107
    .line 108
    iget-object v1, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 109
    .line 110
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    check-cast v0, Ljava/lang/Boolean;

    .line 115
    .line 116
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-nez v0, :cond_3

    .line 121
    .line 122
    :goto_2
    return v3

    .line 123
    :cond_3
    return v2

    .line 124
    :goto_3
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 125
    throw v1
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
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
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
.end method


# virtual methods
.method public a(ZLandroid/content/Context;Lcom/google/android/gms/internal/ads/Lh;)V
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/Sb;->r:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lcom/google/android/gms/internal/ads/Qe;

    .line 6
    .line 7
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Sb;->q:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, Lcom/google/android/gms/internal/ads/Cd;

    .line 10
    .line 11
    invoke-static {v2}, Lcom/google/android/gms/internal/ads/At;->c0(Lcom/google/android/gms/internal/ads/Cd;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    check-cast v2, Lcom/google/android/gms/internal/ads/Ff;

    .line 16
    .line 17
    :try_start_0
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/Qe;->m:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 18
    .line 19
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 20
    .line 21
    .line 22
    move-result v3
    :try_end_0
    .catch Lcom/google/android/gms/internal/ads/Ne; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    iget-object v4, v1, Lcom/google/android/gms/internal/ads/Sb;->n:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v4, Lcom/google/android/gms/internal/ads/Iq;

    .line 26
    .line 27
    iget-object v5, v1, Lcom/google/android/gms/internal/ads/Sb;->o:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v5, Lcom/google/android/gms/internal/ads/zq;

    .line 30
    .line 31
    iget-object v6, v1, Lcom/google/android/gms/internal/ads/Sb;->s:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v6, Lcom/google/android/gms/internal/ads/p9;

    .line 34
    .line 35
    iget-boolean v7, v1, Lcom/google/android/gms/internal/ads/Sb;->l:Z

    .line 36
    .line 37
    const/4 v8, 0x1

    .line 38
    const/4 v9, 0x0

    .line 39
    if-nez v3, :cond_0

    .line 40
    .line 41
    :goto_0
    move-object v13, v0

    .line 42
    goto :goto_2

    .line 43
    :cond_0
    :try_start_1
    sget-object v3, Lcom/google/android/gms/internal/ads/u7;->E0:Lcom/google/android/gms/internal/ads/r7;

    .line 44
    .line 45
    sget-object v10, LB1/r;->d:LB1/r;

    .line 46
    .line 47
    iget-object v10, v10, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 48
    .line 49
    invoke-virtual {v10, v3}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    check-cast v3, Ljava/lang/Boolean;

    .line 54
    .line 55
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-nez v3, :cond_1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/Sb;->m:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v0, Lcom/google/android/gms/internal/ads/Rk;

    .line 65
    .line 66
    iget-object v3, v4, Lcom/google/android/gms/internal/ads/Iq;->e:LB1/Y0;

    .line 67
    .line 68
    invoke-virtual {v0, v3, v9, v9}, Lcom/google/android/gms/internal/ads/Rk;->a(LB1/Y0;Lcom/google/android/gms/internal/ads/zq;Lcom/google/android/gms/internal/ads/Bq;)Lcom/google/android/gms/internal/ads/Qe;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    iget-object v3, v2, Lcom/google/android/gms/internal/ads/Ff;->K:Lcom/google/android/gms/internal/ads/xC;

    .line 73
    .line 74
    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/xC;->e()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    check-cast v3, Lcom/google/android/gms/internal/ads/Vi;

    .line 79
    .line 80
    new-instance v10, Lcom/google/android/gms/internal/ads/e9;

    .line 81
    .line 82
    const/4 v11, 0x4

    .line 83
    invoke-direct {v10, v11, v3}, Lcom/google/android/gms/internal/ads/e9;-><init>(ILjava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    const-string v3, "/reward"

    .line 87
    .line 88
    invoke-virtual {v0, v3, v10}, Lcom/google/android/gms/internal/ads/Qe;->K0(Ljava/lang/String;Lcom/google/android/gms/internal/ads/m9;)V

    .line 89
    .line 90
    .line 91
    new-instance v3, Lcom/google/android/gms/internal/ads/Si;

    .line 92
    .line 93
    const/16 v10, 0x8

    .line 94
    .line 95
    const/4 v11, 0x0

    .line 96
    invoke-direct {v3, v10, v11}, Lcom/google/android/gms/internal/ads/Si;-><init>(IB)V

    .line 97
    .line 98
    .line 99
    iget-object v10, v2, Lcom/google/android/gms/internal/ads/Ff;->L:Lcom/google/android/gms/internal/ads/xC;

    .line 100
    .line 101
    invoke-virtual {v10}, Lcom/google/android/gms/internal/ads/xC;->e()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v10

    .line 105
    check-cast v10, Lcom/google/android/gms/internal/ads/Qk;

    .line 106
    .line 107
    if-eqz v7, :cond_2

    .line 108
    .line 109
    move-object v11, v6

    .line 110
    goto :goto_1

    .line 111
    :cond_2
    move-object v11, v9

    .line 112
    :goto_1
    invoke-virtual {v10, v0, v8, v11}, Lcom/google/android/gms/internal/ads/Qk;->a(Lcom/google/android/gms/internal/ads/Qe;ZLcom/google/android/gms/internal/ads/p9;)V

    .line 113
    .line 114
    .line 115
    iget-object v10, v0, Lcom/google/android/gms/internal/ads/Qe;->k:Lcom/google/android/gms/internal/ads/Se;

    .line 116
    .line 117
    iget-object v10, v10, Lcom/google/android/gms/internal/ads/Se;->x:Lcom/google/android/gms/internal/ads/We;

    .line 118
    .line 119
    new-instance v11, Lcom/google/android/gms/internal/ads/Yi;

    .line 120
    .line 121
    invoke-direct {v11, v3, v0}, Lcom/google/android/gms/internal/ads/Yi;-><init>(Lcom/google/android/gms/internal/ads/Si;Lcom/google/android/gms/internal/ads/Qe;)V

    .line 122
    .line 123
    .line 124
    iput-object v11, v10, Lcom/google/android/gms/internal/ads/We;->q:Lcom/google/android/gms/internal/ads/Ye;

    .line 125
    .line 126
    new-instance v3, Lcom/google/android/gms/internal/ads/Pe;

    .line 127
    .line 128
    invoke-direct {v3, v0}, Lcom/google/android/gms/internal/ads/Pe;-><init>(Lcom/google/android/gms/internal/ads/Qe;)V

    .line 129
    .line 130
    .line 131
    iput-object v3, v10, Lcom/google/android/gms/internal/ads/We;->r:Lcom/google/android/gms/internal/ads/af;

    .line 132
    .line 133
    iget-object v3, v5, Lcom/google/android/gms/internal/ads/zq;->s:Lcom/google/android/gms/internal/ads/Cq;

    .line 134
    .line 135
    iget-object v10, v3, Lcom/google/android/gms/internal/ads/Cq;->b:Ljava/lang/String;

    .line 136
    .line 137
    iget-object v3, v3, Lcom/google/android/gms/internal/ads/Cq;->a:Ljava/lang/String;

    .line 138
    .line 139
    invoke-virtual {v0, v10, v3}, Lcom/google/android/gms/internal/ads/Qe;->H(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Lcom/google/android/gms/internal/ads/Ne; {:try_start_1 .. :try_end_1} :catch_0

    .line 140
    .line 141
    .line 142
    goto :goto_0

    .line 143
    :goto_2
    invoke-virtual {v13, v8}, Lcom/google/android/gms/internal/ads/Qe;->o0(Z)V

    .line 144
    .line 145
    .line 146
    new-instance v14, LA1/i;

    .line 147
    .line 148
    const/4 v0, 0x0

    .line 149
    if-eqz v7, :cond_3

    .line 150
    .line 151
    invoke-virtual {v6, v0}, Lcom/google/android/gms/internal/ads/p9;->c(Z)Z

    .line 152
    .line 153
    .line 154
    move-result v3

    .line 155
    move v15, v3

    .line 156
    goto :goto_3

    .line 157
    :cond_3
    const/4 v15, 0x0

    .line 158
    :goto_3
    sget-object v3, LA1/r;->A:LA1/r;

    .line 159
    .line 160
    iget-object v3, v3, LA1/r;->c:Lcom/google/android/gms/ads/internal/util/J;

    .line 161
    .line 162
    iget-object v3, v1, Lcom/google/android/gms/internal/ads/Sb;->k:Landroid/content/Context;

    .line 163
    .line 164
    invoke-static {v3}, Lcom/google/android/gms/ads/internal/util/J;->g(Landroid/content/Context;)Z

    .line 165
    .line 166
    .line 167
    move-result v16

    .line 168
    if-eqz v7, :cond_4

    .line 169
    .line 170
    monitor-enter v6

    .line 171
    :try_start_2
    iget-boolean v0, v6, Lcom/google/android/gms/internal/ads/p9;->b:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 172
    .line 173
    monitor-exit v6

    .line 174
    move/from16 v17, v0

    .line 175
    .line 176
    goto :goto_4

    .line 177
    :catchall_0
    move-exception v0

    .line 178
    :try_start_3
    monitor-exit v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 179
    throw v0

    .line 180
    :cond_4
    const/16 v17, 0x0

    .line 181
    .line 182
    :goto_4
    if-eqz v7, :cond_5

    .line 183
    .line 184
    invoke-virtual {v6}, Lcom/google/android/gms/internal/ads/p9;->a()F

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    move/from16 v18, v0

    .line 189
    .line 190
    goto :goto_5

    .line 191
    :cond_5
    const/4 v0, 0x0

    .line 192
    const/16 v18, 0x0

    .line 193
    .line 194
    :goto_5
    iget-boolean v0, v5, Lcom/google/android/gms/internal/ads/zq;->O:Z

    .line 195
    .line 196
    iget-boolean v3, v5, Lcom/google/android/gms/internal/ads/zq;->P:Z

    .line 197
    .line 198
    move/from16 v19, p1

    .line 199
    .line 200
    move/from16 v20, v0

    .line 201
    .line 202
    move/from16 v21, v3

    .line 203
    .line 204
    invoke-direct/range {v14 .. v21}, LA1/i;-><init>(ZZZFZZZ)V

    .line 205
    .line 206
    .line 207
    if-eqz p3, :cond_6

    .line 208
    .line 209
    invoke-virtual/range {p3 .. p3}, Lcom/google/android/gms/internal/ads/Lh;->c()V

    .line 210
    .line 211
    .line 212
    :cond_6
    new-instance v11, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    .line 213
    .line 214
    iget-object v0, v2, Lcom/google/android/gms/internal/ads/Ff;->J:Lcom/google/android/gms/internal/ads/xC;

    .line 215
    .line 216
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/xC;->e()Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    move-object v12, v0

    .line 221
    check-cast v12, Lcom/google/android/gms/internal/ads/gj;

    .line 222
    .line 223
    move-object/from16 v17, v14

    .line 224
    .line 225
    iget v14, v5, Lcom/google/android/gms/internal/ads/zq;->Q:I

    .line 226
    .line 227
    iget-object v0, v5, Lcom/google/android/gms/internal/ads/zq;->s:Lcom/google/android/gms/internal/ads/Cq;

    .line 228
    .line 229
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/Cq;->b:Ljava/lang/String;

    .line 230
    .line 231
    iget-boolean v3, v5, Lcom/google/android/gms/internal/ads/zq;->i0:Z

    .line 232
    .line 233
    if-eqz v3, :cond_7

    .line 234
    .line 235
    iget-object v3, v1, Lcom/google/android/gms/internal/ads/Sb;->t:Ljava/lang/Object;

    .line 236
    .line 237
    move-object v9, v3

    .line 238
    check-cast v9, Lcom/google/android/gms/internal/ads/Vm;

    .line 239
    .line 240
    :cond_7
    move-object/from16 v22, v9

    .line 241
    .line 242
    iget-object v3, v4, Lcom/google/android/gms/internal/ads/Iq;->f:Ljava/lang/String;

    .line 243
    .line 244
    iget-object v4, v1, Lcom/google/android/gms/internal/ads/Sb;->p:Ljava/lang/Object;

    .line 245
    .line 246
    move-object v15, v4

    .line 247
    check-cast v15, LE1/a;

    .line 248
    .line 249
    iget-object v4, v5, Lcom/google/android/gms/internal/ads/zq;->B:Ljava/lang/String;

    .line 250
    .line 251
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/Cq;->a:Ljava/lang/String;

    .line 252
    .line 253
    move-object/from16 v21, p3

    .line 254
    .line 255
    move-object/from16 v19, v0

    .line 256
    .line 257
    move-object/from16 v18, v2

    .line 258
    .line 259
    move-object/from16 v20, v3

    .line 260
    .line 261
    move-object/from16 v16, v4

    .line 262
    .line 263
    invoke-direct/range {v11 .. v22}, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;-><init>(Lcom/google/android/gms/internal/ads/gj;Lcom/google/android/gms/internal/ads/Ie;ILE1/a;Ljava/lang/String;LA1/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/gms/internal/ads/Lh;Lcom/google/android/gms/internal/ads/Vm;)V

    .line 264
    .line 265
    .line 266
    move-object/from16 v0, p2

    .line 267
    .line 268
    invoke-static {v0, v11, v8}, LP2/e;->l(Landroid/content/Context;Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;Z)V

    .line 269
    .line 270
    .line 271
    return-void

    .line 272
    :catch_0
    invoke-static {}, LE1/k;->f()V

    .line 273
    .line 274
    .line 275
    return-void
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
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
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
.end method

.method public c(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/Sb;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 7
    .line 8
    invoke-virtual {p0, p2, p1, v0}, Lcom/google/android/gms/internal/ads/Sb;->d(Ljava/lang/Throwable;Ljava/lang/String;F)V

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

.method public d(Ljava/lang/Throwable;Ljava/lang/String;F)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p3

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/Sb;->k:Landroid/content/Context;

    .line 7
    .line 8
    iget-boolean v4, v0, Lcom/google/android/gms/internal/ads/Sb;->l:Z

    .line 9
    .line 10
    if-eqz v4, :cond_0

    .line 11
    .line 12
    goto/16 :goto_15

    .line 13
    .line 14
    :cond_0
    sget-object v4, LE1/f;->b:Lcom/google/android/gms/internal/ads/Xs;

    .line 15
    .line 16
    sget-object v4, Lcom/google/android/gms/internal/ads/e8;->f:Lcom/google/android/gms/internal/ads/O3;

    .line 17
    .line 18
    invoke-virtual {v4}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    check-cast v4, Ljava/lang/Boolean;

    .line 23
    .line 24
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_2

    .line 29
    .line 30
    move-object/from16 v7, p1

    .line 31
    .line 32
    :cond_1
    const/4 v5, 0x0

    .line 33
    goto/16 :goto_9

    .line 34
    .line 35
    :cond_2
    new-instance v4, Ljava/util/LinkedList;

    .line 36
    .line 37
    invoke-direct {v4}, Ljava/util/LinkedList;-><init>()V

    .line 38
    .line 39
    .line 40
    move-object/from16 v7, p1

    .line 41
    .line 42
    :goto_0
    if-eqz v7, :cond_3

    .line 43
    .line 44
    invoke-virtual {v4, v7}, Ljava/util/LinkedList;->push(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v7}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 48
    .line 49
    .line 50
    move-result-object v7

    .line 51
    goto :goto_0

    .line 52
    :cond_3
    const/4 v7, 0x0

    .line 53
    :cond_4
    :goto_1
    invoke-virtual {v4}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 54
    .line 55
    .line 56
    move-result v8

    .line 57
    if-nez v8, :cond_1

    .line 58
    .line 59
    invoke-virtual {v4}, Ljava/util/LinkedList;->pop()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v8

    .line 63
    check-cast v8, Ljava/lang/Throwable;

    .line 64
    .line 65
    invoke-virtual {v8}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 66
    .line 67
    .line 68
    move-result-object v9

    .line 69
    sget-object v10, Lcom/google/android/gms/internal/ads/u7;->Y1:Lcom/google/android/gms/internal/ads/r7;

    .line 70
    .line 71
    sget-object v11, LB1/r;->d:LB1/r;

    .line 72
    .line 73
    iget-object v11, v11, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 74
    .line 75
    invoke-virtual {v11, v10}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v10

    .line 79
    check-cast v10, Ljava/lang/Boolean;

    .line 80
    .line 81
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 82
    .line 83
    .line 84
    move-result v10

    .line 85
    if-eqz v10, :cond_5

    .line 86
    .line 87
    if-eqz v9, :cond_5

    .line 88
    .line 89
    array-length v10, v9

    .line 90
    if-nez v10, :cond_5

    .line 91
    .line 92
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    move-result-object v10

    .line 96
    invoke-virtual {v10}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v10

    .line 100
    invoke-static {v10}, LE1/f;->j(Ljava/lang/String;)Z

    .line 101
    .line 102
    .line 103
    move-result v10

    .line 104
    if-eqz v10, :cond_5

    .line 105
    .line 106
    const/4 v10, 0x1

    .line 107
    goto :goto_2

    .line 108
    :cond_5
    const/4 v10, 0x0

    .line 109
    :goto_2
    new-instance v11, Ljava/util/ArrayList;

    .line 110
    .line 111
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 112
    .line 113
    .line 114
    new-instance v12, Ljava/lang/StackTraceElement;

    .line 115
    .line 116
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    move-result-object v13

    .line 120
    invoke-virtual {v13}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v13

    .line 124
    const-string v14, "<filtered>"

    .line 125
    .line 126
    invoke-direct {v12, v13, v14, v14, v2}, Ljava/lang/StackTraceElement;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    array-length v12, v9

    .line 133
    const/4 v13, 0x0

    .line 134
    :goto_3
    if-ge v13, v12, :cond_a

    .line 135
    .line 136
    aget-object v15, v9, v13

    .line 137
    .line 138
    invoke-virtual {v15}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v16

    .line 142
    invoke-static/range {v16 .. v16}, LE1/f;->j(Ljava/lang/String;)Z

    .line 143
    .line 144
    .line 145
    move-result v16

    .line 146
    if-eqz v16, :cond_6

    .line 147
    .line 148
    invoke-virtual {v11, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    const/4 v10, 0x1

    .line 152
    goto :goto_6

    .line 153
    :cond_6
    invoke-virtual {v15}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 158
    .line 159
    .line 160
    move-result v17

    .line 161
    if-eqz v17, :cond_7

    .line 162
    .line 163
    goto :goto_4

    .line 164
    :cond_7
    const-string v6, "android."

    .line 165
    .line 166
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 167
    .line 168
    .line 169
    move-result v6

    .line 170
    if-nez v6, :cond_9

    .line 171
    .line 172
    const-string v6, "java."

    .line 173
    .line 174
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 175
    .line 176
    .line 177
    move-result v5

    .line 178
    if-eqz v5, :cond_8

    .line 179
    .line 180
    goto :goto_5

    .line 181
    :cond_8
    :goto_4
    new-instance v5, Ljava/lang/StackTraceElement;

    .line 182
    .line 183
    invoke-direct {v5, v14, v14, v14, v2}, Ljava/lang/StackTraceElement;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v11, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    goto :goto_6

    .line 190
    :cond_9
    :goto_5
    invoke-virtual {v11, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    :goto_6
    add-int/2addr v13, v2

    .line 194
    goto :goto_3

    .line 195
    :cond_a
    if-eqz v10, :cond_4

    .line 196
    .line 197
    if-nez v7, :cond_b

    .line 198
    .line 199
    new-instance v5, Ljava/lang/Throwable;

    .line 200
    .line 201
    invoke-virtual {v8}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v6

    .line 205
    invoke-direct {v5, v6}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    :goto_7
    move-object v7, v5

    .line 209
    const/4 v5, 0x0

    .line 210
    goto :goto_8

    .line 211
    :cond_b
    new-instance v5, Ljava/lang/Throwable;

    .line 212
    .line 213
    invoke-virtual {v8}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v6

    .line 217
    invoke-direct {v5, v6, v7}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 218
    .line 219
    .line 220
    goto :goto_7

    .line 221
    :goto_8
    new-array v6, v5, [Ljava/lang/StackTraceElement;

    .line 222
    .line 223
    invoke-virtual {v11, v6}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v6

    .line 227
    check-cast v6, [Ljava/lang/StackTraceElement;

    .line 228
    .line 229
    invoke-virtual {v7, v6}, Ljava/lang/Throwable;->setStackTrace([Ljava/lang/StackTraceElement;)V

    .line 230
    .line 231
    .line 232
    goto/16 :goto_1

    .line 233
    .line 234
    :goto_9
    if-eqz v7, :cond_1c

    .line 235
    .line 236
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 237
    .line 238
    .line 239
    move-result-object v4

    .line 240
    invoke-virtual {v4}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v4

    .line 244
    invoke-static/range {p1 .. p1}, Lcom/google/android/gms/internal/ads/Sb;->g(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v6

    .line 248
    sget-object v7, Lcom/google/android/gms/internal/ads/u7;->T7:Lcom/google/android/gms/internal/ads/r7;

    .line 249
    .line 250
    sget-object v8, LB1/r;->d:LB1/r;

    .line 251
    .line 252
    iget-object v8, v8, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 253
    .line 254
    invoke-virtual {v8, v7}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v7

    .line 258
    check-cast v7, Ljava/lang/Boolean;

    .line 259
    .line 260
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 261
    .line 262
    .line 263
    move-result v7

    .line 264
    const-string v8, ""

    .line 265
    .line 266
    if-eqz v7, :cond_d

    .line 267
    .line 268
    invoke-static/range {p1 .. p1}, Lcom/google/android/gms/internal/ads/Sb;->g(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v7

    .line 272
    const-string v9, "SHA-256"

    .line 273
    .line 274
    invoke-static {v7, v9}, LE1/f;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v7

    .line 278
    if-nez v7, :cond_c

    .line 279
    .line 280
    goto :goto_a

    .line 281
    :cond_c
    move-object v8, v7

    .line 282
    :cond_d
    :goto_a
    float-to-double v9, v1

    .line 283
    const/4 v7, 0x0

    .line 284
    cmpl-float v7, v1, v7

    .line 285
    .line 286
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 287
    .line 288
    .line 289
    move-result-wide v11

    .line 290
    if-lez v7, :cond_e

    .line 291
    .line 292
    const/high16 v7, 0x3f800000    # 1.0f

    .line 293
    .line 294
    div-float/2addr v7, v1

    .line 295
    float-to-int v1, v7

    .line 296
    goto :goto_b

    .line 297
    :cond_e
    const/4 v1, 0x1

    .line 298
    :goto_b
    cmpg-double v7, v11, v9

    .line 299
    .line 300
    if-gez v7, :cond_1c

    .line 301
    .line 302
    new-instance v7, Ljava/util/ArrayList;

    .line 303
    .line 304
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 305
    .line 306
    .line 307
    :try_start_0
    invoke-static {v3}, Lc2/b;->a(Landroid/content/Context;)LK0/f;

    .line 308
    .line 309
    .line 310
    move-result-object v9

    .line 311
    invoke-virtual {v9}, LK0/f;->f()Z

    .line 312
    .line 313
    .line 314
    move-result v9
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 315
    goto :goto_c

    .line 316
    :catchall_0
    invoke-static {}, LE1/k;->f()V

    .line 317
    .line 318
    .line 319
    const/4 v9, 0x0

    .line 320
    :goto_c
    :try_start_1
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v10
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 324
    goto :goto_d

    .line 325
    :catchall_1
    const-string v10, "Cannot obtain package name, proceeding."

    .line 326
    .line 327
    invoke-static {v10}, LE1/k;->h(Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    const-string v10, "unknown"

    .line 331
    .line 332
    :goto_d
    new-instance v11, Landroid/net/Uri$Builder;

    .line 333
    .line 334
    invoke-direct {v11}, Landroid/net/Uri$Builder;-><init>()V

    .line 335
    .line 336
    .line 337
    const-string v12, "https"

    .line 338
    .line 339
    invoke-virtual {v11, v12}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 340
    .line 341
    .line 342
    move-result-object v11

    .line 343
    const-string v12, "//pagead2.googlesyndication.com/pagead/gen_204"

    .line 344
    .line 345
    invoke-virtual {v11, v12}, Landroid/net/Uri$Builder;->path(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 346
    .line 347
    .line 348
    move-result-object v11

    .line 349
    invoke-static {v9}, Ljava/lang/Boolean;->toString(Z)Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v9

    .line 353
    const-string v12, "is_aia"

    .line 354
    .line 355
    invoke-virtual {v11, v12, v9}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 356
    .line 357
    .line 358
    move-result-object v9

    .line 359
    const-string v11, "id"

    .line 360
    .line 361
    const-string v12, "gmob-apps-report-exception"

    .line 362
    .line 363
    invoke-virtual {v9, v11, v12}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 364
    .line 365
    .line 366
    move-result-object v9

    .line 367
    const-string v11, "os"

    .line 368
    .line 369
    sget-object v12, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 370
    .line 371
    invoke-virtual {v9, v11, v12}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 372
    .line 373
    .line 374
    move-result-object v9

    .line 375
    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 376
    .line 377
    invoke-static {v11}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v12

    .line 381
    const-string v13, "api"

    .line 382
    .line 383
    invoke-virtual {v9, v13, v12}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 384
    .line 385
    .line 386
    move-result-object v9

    .line 387
    sget-object v12, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 388
    .line 389
    sget-object v13, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 390
    .line 391
    invoke-virtual {v13, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 392
    .line 393
    .line 394
    move-result v14

    .line 395
    if-eqz v14, :cond_f

    .line 396
    .line 397
    goto :goto_e

    .line 398
    :cond_f
    const-string v14, " "

    .line 399
    .line 400
    invoke-static {v12, v14, v13}, Lcom/google/android/gms/internal/ads/Up;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v13

    .line 404
    :goto_e
    const-string v12, "device"

    .line 405
    .line 406
    invoke-virtual {v9, v12, v13}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 407
    .line 408
    .line 409
    move-result-object v9

    .line 410
    iget-object v12, v0, Lcom/google/android/gms/internal/ads/Sb;->p:Ljava/lang/Object;

    .line 411
    .line 412
    check-cast v12, LE1/a;

    .line 413
    .line 414
    iget-object v13, v12, LE1/a;->k:Ljava/lang/String;

    .line 415
    .line 416
    const-string v14, "js"

    .line 417
    .line 418
    invoke-virtual {v9, v14, v13}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 419
    .line 420
    .line 421
    move-result-object v9

    .line 422
    const-string v13, "appid"

    .line 423
    .line 424
    invoke-virtual {v9, v13, v10}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 425
    .line 426
    .line 427
    move-result-object v9

    .line 428
    const-string v10, "exceptiontype"

    .line 429
    .line 430
    invoke-virtual {v9, v10, v4}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 431
    .line 432
    .line 433
    move-result-object v4

    .line 434
    const-string v9, "stacktrace"

    .line 435
    .line 436
    invoke-virtual {v4, v9, v6}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 437
    .line 438
    .line 439
    move-result-object v4

    .line 440
    sget-object v6, LB1/r;->d:LB1/r;

    .line 441
    .line 442
    iget-object v9, v6, LB1/r;->a:Lcom/google/android/gms/internal/ads/Qq;

    .line 443
    .line 444
    invoke-virtual {v9}, Lcom/google/android/gms/internal/ads/Qq;->o()Ljava/util/ArrayList;

    .line 445
    .line 446
    .line 447
    move-result-object v9

    .line 448
    const-string v10, ","

    .line 449
    .line 450
    invoke-static {v10, v9}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    move-result-object v9

    .line 454
    const-string v10, "eids"

    .line 455
    .line 456
    invoke-virtual {v4, v10, v9}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 457
    .line 458
    .line 459
    move-result-object v4

    .line 460
    const-string v9, "exceptionkey"

    .line 461
    .line 462
    move-object/from16 v10, p2

    .line 463
    .line 464
    invoke-virtual {v4, v9, v10}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 465
    .line 466
    .line 467
    move-result-object v4

    .line 468
    const-string v9, "cl"

    .line 469
    .line 470
    const-string v10, "661295874"

    .line 471
    .line 472
    invoke-virtual {v4, v9, v10}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 473
    .line 474
    .line 475
    move-result-object v4

    .line 476
    const-string v9, "rc"

    .line 477
    .line 478
    const-string v10, "dev"

    .line 479
    .line 480
    invoke-virtual {v4, v9, v10}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 481
    .line 482
    .line 483
    move-result-object v4

    .line 484
    invoke-static {v1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 485
    .line 486
    .line 487
    move-result-object v1

    .line 488
    const-string v9, "sampling_rate"

    .line 489
    .line 490
    invoke-virtual {v4, v9, v1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 491
    .line 492
    .line 493
    move-result-object v1

    .line 494
    sget-object v4, Lcom/google/android/gms/internal/ads/e8;->c:Lcom/google/android/gms/internal/ads/O3;

    .line 495
    .line 496
    invoke-virtual {v4}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 497
    .line 498
    .line 499
    move-result-object v4

    .line 500
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object v4

    .line 504
    const-string v9, "pb_tm"

    .line 505
    .line 506
    invoke-virtual {v1, v9, v4}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 507
    .line 508
    .line 509
    move-result-object v1

    .line 510
    sget-object v4, LT1/f;->b:LT1/f;

    .line 511
    .line 512
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 513
    .line 514
    .line 515
    invoke-static {v3}, LT1/f;->a(Landroid/content/Context;)I

    .line 516
    .line 517
    .line 518
    move-result v4

    .line 519
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object v4

    .line 523
    const-string v9, "gmscv"

    .line 524
    .line 525
    invoke-virtual {v1, v9, v4}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 526
    .line 527
    .line 528
    move-result-object v1

    .line 529
    iget-boolean v4, v12, LE1/a;->o:Z

    .line 530
    .line 531
    const-string v9, "1"

    .line 532
    .line 533
    const-string v10, "0"

    .line 534
    .line 535
    if-eq v2, v4, :cond_10

    .line 536
    .line 537
    move-object v4, v10

    .line 538
    goto :goto_f

    .line 539
    :cond_10
    move-object v4, v9

    .line 540
    :goto_f
    const-string v12, "lite"

    .line 541
    .line 542
    invoke-virtual {v1, v12, v4}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 543
    .line 544
    .line 545
    move-result-object v1

    .line 546
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 547
    .line 548
    .line 549
    move-result v4

    .line 550
    if-nez v4, :cond_11

    .line 551
    .line 552
    const-string v4, "hash"

    .line 553
    .line 554
    invoke-virtual {v1, v4, v8}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 555
    .line 556
    .line 557
    :cond_11
    sget-object v4, Lcom/google/android/gms/internal/ads/u7;->W6:Lcom/google/android/gms/internal/ads/r7;

    .line 558
    .line 559
    iget-object v6, v6, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 560
    .line 561
    invoke-virtual {v6, v4}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 562
    .line 563
    .line 564
    move-result-object v4

    .line 565
    check-cast v4, Ljava/lang/Boolean;

    .line 566
    .line 567
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 568
    .line 569
    .line 570
    move-result v4

    .line 571
    if-eqz v4, :cond_15

    .line 572
    .line 573
    if-nez v3, :cond_12

    .line 574
    .line 575
    :goto_10
    const/4 v8, 0x0

    .line 576
    goto :goto_11

    .line 577
    :cond_12
    const-string v4, "activity"

    .line 578
    .line 579
    invoke-virtual {v3, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 580
    .line 581
    .line 582
    move-result-object v4

    .line 583
    check-cast v4, Landroid/app/ActivityManager;

    .line 584
    .line 585
    if-nez v4, :cond_13

    .line 586
    .line 587
    goto :goto_10

    .line 588
    :cond_13
    new-instance v8, Landroid/app/ActivityManager$MemoryInfo;

    .line 589
    .line 590
    invoke-direct {v8}, Landroid/app/ActivityManager$MemoryInfo;-><init>()V

    .line 591
    .line 592
    .line 593
    :try_start_2
    invoke-virtual {v4, v8}, Landroid/app/ActivityManager;->getMemoryInfo(Landroid/app/ActivityManager$MemoryInfo;)V
    :try_end_2
    .catch Ljava/lang/NullPointerException; {:try_start_2 .. :try_end_2} :catch_0

    .line 594
    .line 595
    .line 596
    goto :goto_11

    .line 597
    :catch_0
    const-string v4, "Error retrieving the memory information."

    .line 598
    .line 599
    invoke-static {v4}, LE1/k;->h(Ljava/lang/String;)V

    .line 600
    .line 601
    .line 602
    :goto_11
    if-eqz v8, :cond_15

    .line 603
    .line 604
    iget-wide v12, v8, Landroid/app/ActivityManager$MemoryInfo;->availMem:J

    .line 605
    .line 606
    invoke-static {v12, v13}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 607
    .line 608
    .line 609
    move-result-object v4

    .line 610
    const-string v12, "available_memory"

    .line 611
    .line 612
    invoke-virtual {v1, v12, v4}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 613
    .line 614
    .line 615
    iget-wide v12, v8, Landroid/app/ActivityManager$MemoryInfo;->totalMem:J

    .line 616
    .line 617
    invoke-static {v12, v13}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 618
    .line 619
    .line 620
    move-result-object v4

    .line 621
    const-string v12, "total_memory"

    .line 622
    .line 623
    invoke-virtual {v1, v12, v4}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 624
    .line 625
    .line 626
    iget-boolean v4, v8, Landroid/app/ActivityManager$MemoryInfo;->lowMemory:Z

    .line 627
    .line 628
    if-eq v2, v4, :cond_14

    .line 629
    .line 630
    move-object v9, v10

    .line 631
    :cond_14
    const-string v4, "is_low_memory"

    .line 632
    .line 633
    invoke-virtual {v1, v4, v9}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 634
    .line 635
    .line 636
    :cond_15
    sget-object v4, Lcom/google/android/gms/internal/ads/u7;->V6:Lcom/google/android/gms/internal/ads/r7;

    .line 637
    .line 638
    invoke-virtual {v6, v4}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 639
    .line 640
    .line 641
    move-result-object v4

    .line 642
    check-cast v4, Ljava/lang/Boolean;

    .line 643
    .line 644
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 645
    .line 646
    .line 647
    move-result v4

    .line 648
    if-eqz v4, :cond_1a

    .line 649
    .line 650
    iget-object v4, v0, Lcom/google/android/gms/internal/ads/Sb;->r:Ljava/lang/Object;

    .line 651
    .line 652
    check-cast v4, Ljava/lang/String;

    .line 653
    .line 654
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 655
    .line 656
    .line 657
    move-result v6

    .line 658
    if-nez v6, :cond_16

    .line 659
    .line 660
    const-string v6, "countrycode"

    .line 661
    .line 662
    invoke-virtual {v1, v6, v4}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 663
    .line 664
    .line 665
    :cond_16
    iget-object v4, v0, Lcom/google/android/gms/internal/ads/Sb;->s:Ljava/lang/Object;

    .line 666
    .line 667
    check-cast v4, Ljava/lang/String;

    .line 668
    .line 669
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 670
    .line 671
    .line 672
    move-result v6

    .line 673
    if-nez v6, :cond_17

    .line 674
    .line 675
    const-string v6, "psv"

    .line 676
    .line 677
    invoke-virtual {v1, v6, v4}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 678
    .line 679
    .line 680
    :cond_17
    const/16 v4, 0x1a

    .line 681
    .line 682
    if-lt v11, v4, :cond_18

    .line 683
    .line 684
    invoke-static {}, LD/l;->f()Landroid/content/pm/PackageInfo;

    .line 685
    .line 686
    .line 687
    move-result-object v3

    .line 688
    goto :goto_13

    .line 689
    :cond_18
    if-nez v3, :cond_19

    .line 690
    .line 691
    :goto_12
    const/4 v3, 0x0

    .line 692
    goto :goto_13

    .line 693
    :cond_19
    :try_start_3
    invoke-static {v3}, Lc2/b;->a(Landroid/content/Context;)LK0/f;

    .line 694
    .line 695
    .line 696
    move-result-object v3

    .line 697
    const-string v4, "com.android.webview"

    .line 698
    .line 699
    const/16 v6, 0x80

    .line 700
    .line 701
    invoke-virtual {v3, v6, v4}, LK0/f;->e(ILjava/lang/String;)Landroid/content/pm/PackageInfo;

    .line 702
    .line 703
    .line 704
    move-result-object v3
    :try_end_3
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_3 .. :try_end_3} :catch_1

    .line 705
    goto :goto_13

    .line 706
    :catch_1
    nop

    .line 707
    goto :goto_12

    .line 708
    :goto_13
    if-eqz v3, :cond_1a

    .line 709
    .line 710
    iget v4, v3, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 711
    .line 712
    invoke-static {v4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 713
    .line 714
    .line 715
    move-result-object v4

    .line 716
    const-string v6, "wvvc"

    .line 717
    .line 718
    invoke-virtual {v1, v6, v4}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 719
    .line 720
    .line 721
    const-string v4, "wvvn"

    .line 722
    .line 723
    iget-object v6, v3, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 724
    .line 725
    invoke-virtual {v1, v4, v6}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 726
    .line 727
    .line 728
    const-string v4, "wvpn"

    .line 729
    .line 730
    iget-object v3, v3, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 731
    .line 732
    invoke-virtual {v1, v4, v3}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 733
    .line 734
    .line 735
    :cond_1a
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/Sb;->q:Ljava/lang/Object;

    .line 736
    .line 737
    check-cast v3, Landroid/content/pm/PackageInfo;

    .line 738
    .line 739
    if-eqz v3, :cond_1b

    .line 740
    .line 741
    iget v4, v3, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 742
    .line 743
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 744
    .line 745
    .line 746
    move-result-object v4

    .line 747
    const-string v6, "appvc"

    .line 748
    .line 749
    invoke-virtual {v1, v6, v4}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 750
    .line 751
    .line 752
    const-string v4, "appvn"

    .line 753
    .line 754
    iget-object v3, v3, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 755
    .line 756
    invoke-virtual {v1, v4, v3}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 757
    .line 758
    .line 759
    :cond_1b
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->toString()Ljava/lang/String;

    .line 760
    .line 761
    .line 762
    move-result-object v1

    .line 763
    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 764
    .line 765
    .line 766
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 767
    .line 768
    .line 769
    move-result v1

    .line 770
    const/4 v6, 0x0

    .line 771
    :goto_14
    if-ge v6, v1, :cond_1c

    .line 772
    .line 773
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 774
    .line 775
    .line 776
    move-result-object v3

    .line 777
    add-int/2addr v6, v2

    .line 778
    check-cast v3, Ljava/lang/String;

    .line 779
    .line 780
    new-instance v4, LE1/m;

    .line 781
    .line 782
    const/4 v5, 0x0

    .line 783
    invoke-direct {v4, v5}, LE1/m;-><init>(Ljava/lang/String;)V

    .line 784
    .line 785
    .line 786
    new-instance v8, Lcom/google/android/gms/internal/ads/Rv;

    .line 787
    .line 788
    const/16 v9, 0xa

    .line 789
    .line 790
    invoke-direct {v8, v9, v4, v3}, Lcom/google/android/gms/internal/ads/Rv;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 791
    .line 792
    .line 793
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/Sb;->o:Ljava/lang/Object;

    .line 794
    .line 795
    check-cast v3, Ljava/util/concurrent/ExecutorService;

    .line 796
    .line 797
    invoke-interface {v3, v8}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 798
    .line 799
    .line 800
    goto :goto_14

    .line 801
    :cond_1c
    :goto_15
    return-void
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
.end method

.method public h(Ljava/lang/Throwable;)V
    .locals 9

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    move-object v1, p1

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    :goto_0
    if-eqz v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    array-length v5, v4

    .line 14
    const/4 v6, 0x0

    .line 15
    :goto_1
    if-ge v6, v5, :cond_0

    .line 16
    .line 17
    aget-object v7, v4, v6

    .line 18
    .line 19
    invoke-virtual {v7}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v8

    .line 23
    invoke-static {v8}, LE1/f;->j(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result v8

    .line 27
    or-int/2addr v2, v8

    .line 28
    const-class v8, Lcom/google/android/gms/internal/ads/Sb;

    .line 29
    .line 30
    invoke-virtual {v8}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v8

    .line 34
    invoke-virtual {v7}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v7

    .line 38
    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v7

    .line 42
    or-int/2addr v3, v7

    .line 43
    add-int/lit8 v6, v6, 0x1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    if-eqz v2, :cond_4

    .line 52
    .line 53
    if-nez v3, :cond_4

    .line 54
    .line 55
    iget-boolean v1, p0, Lcom/google/android/gms/internal/ads/Sb;->l:Z

    .line 56
    .line 57
    if-nez v1, :cond_2

    .line 58
    .line 59
    const-string v1, ""

    .line 60
    .line 61
    invoke-virtual {p0, v1, p1}, Lcom/google/android/gms/internal/ads/Sb;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    :cond_2
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/Sb;->t:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 67
    .line 68
    const/4 v1, 0x1

    .line 69
    invoke-virtual {p1, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-nez p1, :cond_4

    .line 74
    .line 75
    sget-object p1, Lcom/google/android/gms/internal/ads/N7;->c:Lcom/google/android/gms/internal/ads/O3;

    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Ljava/lang/Boolean;

    .line 82
    .line 83
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_4

    .line 88
    .line 89
    const-string p1, "admob"

    .line 90
    .line 91
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/Sb;->k:Landroid/content/Context;

    .line 92
    .line 93
    invoke-virtual {v2, p1, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    if-nez p1, :cond_3

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_3
    const-string v0, "crash_without_write"

    .line 101
    .line 102
    invoke-static {v2, v0}, Lcom/google/android/gms/internal/ads/K;->T(Landroid/content/Context;Ljava/lang/String;)I

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    add-int/2addr v2, v1

    .line 107
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-interface {p1, v0, v2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 116
    .line 117
    .line 118
    :cond_4
    :goto_2
    return-void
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

.method public i(Landroid/media/AudioDeviceInfo;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Sb;->r:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/google/android/gms/internal/ads/YD;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    move-object v0, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/YD;->a:Landroid/media/AudioDeviceInfo;

    .line 11
    .line 12
    :goto_0
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/ads/sp;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    if-eqz p1, :cond_2

    .line 20
    .line 21
    new-instance v1, Lcom/google/android/gms/internal/ads/YD;

    .line 22
    .line 23
    invoke-direct {v1, p1}, Lcom/google/android/gms/internal/ads/YD;-><init>(Landroid/media/AudioDeviceInfo;)V

    .line 24
    .line 25
    .line 26
    :cond_2
    iput-object v1, p0, Lcom/google/android/gms/internal/ads/Sb;->r:Ljava/lang/Object;

    .line 27
    .line 28
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/Sb;->k:Landroid/content/Context;

    .line 29
    .line 30
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Sb;->s:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v0, Lcom/google/android/gms/internal/ads/mB;

    .line 33
    .line 34
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/ads/UD;->b(Landroid/content/Context;Lcom/google/android/gms/internal/ads/mB;Lcom/google/android/gms/internal/ads/YD;)Lcom/google/android/gms/internal/ads/UD;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/ads/Sb;->j(Lcom/google/android/gms/internal/ads/UD;)V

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

.method public j(Lcom/google/android/gms/internal/ads/UD;)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/Sb;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Sb;->q:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lcom/google/android/gms/internal/ads/UD;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lcom/google/android/gms/internal/ads/UD;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_3

    .line 14
    .line 15
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Sb;->q:Ljava/lang/Object;

    .line 16
    .line 17
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Sb;->t:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Lcom/google/android/gms/internal/ads/pt;

    .line 20
    .line 21
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/pt;->l:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lcom/google/android/gms/internal/ads/uE;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/uE;->U:Landroid/os/Looper;

    .line 33
    .line 34
    if-eq v2, v1, :cond_2

    .line 35
    .line 36
    if-nez v2, :cond_0

    .line 37
    .line 38
    const-string p1, "null"

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {v2}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    :goto_0
    if-nez v1, :cond_1

    .line 50
    .line 51
    const-string v0, "null"

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    :goto_1
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 63
    .line 64
    new-instance v2, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    const-string v3, "Current looper ("

    .line 67
    .line 68
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string v0, ") is not the playback looper ("

    .line 75
    .line 76
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    const-string p1, ")"

    .line 83
    .line 84
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-direct {v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    throw v1

    .line 95
    :cond_2
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/uE;->r:Lcom/google/android/gms/internal/ads/UD;

    .line 96
    .line 97
    invoke-virtual {p1, v1}, Lcom/google/android/gms/internal/ads/UD;->equals(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    if-nez v1, :cond_3

    .line 102
    .line 103
    iput-object p1, v0, Lcom/google/android/gms/internal/ads/uE;->r:Lcom/google/android/gms/internal/ads/UD;

    .line 104
    .line 105
    iget-object p1, v0, Lcom/google/android/gms/internal/ads/uE;->m:Lcom/google/android/gms/internal/ads/pt;

    .line 106
    .line 107
    if-eqz p1, :cond_3

    .line 108
    .line 109
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/pt;->l:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast p1, Lcom/google/android/gms/internal/ads/wE;

    .line 112
    .line 113
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/VE;->k:Ljava/lang/Object;

    .line 114
    .line 115
    monitor-enter v0

    .line 116
    :try_start_0
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/VE;->A:Lcom/google/android/gms/internal/ads/kG;

    .line 117
    .line 118
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 119
    if-eqz p1, :cond_3

    .line 120
    .line 121
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/kG;->a()V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :catchall_0
    move-exception p1

    .line 126
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 127
    throw p1

    .line 128
    :cond_3
    return-void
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

.method public k()V
    .locals 4

    .line 1
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/Sb;->m:Ljava/lang/Object;

    .line 13
    .line 14
    monitor-enter v1

    .line 15
    :try_start_0
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/Sb;->n:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v2, Ljava/util/WeakHashMap;

    .line 18
    .line 19
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 20
    .line 21
    invoke-virtual {v2, v0, v3}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    invoke-virtual {v0}, Ljava/lang/Thread;->getUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    new-instance v2, Lcom/google/android/gms/internal/ads/Rb;

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    invoke-direct {v2, p0, v1, v3}, Lcom/google/android/gms/internal/ads/Rb;-><init>(Lcom/google/android/gms/internal/ads/Sb;Ljava/lang/Thread$UncaughtExceptionHandler;I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v2}, Ljava/lang/Thread;->setUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    throw v0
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
.end method

.method public m(Ljava/lang/Runnable;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Sb;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/google/android/gms/internal/ads/Lt;

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/Lt;->b()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/os/Handler;

    .line 10
    .line 11
    new-instance v1, Lcom/google/android/gms/internal/ads/tt;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-direct {v1, p0, p1, v2}, Lcom/google/android/gms/internal/ads/tt;-><init>(Lcom/google/android/gms/internal/ads/Sb;Ljava/lang/Runnable;I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 18
    .line 19
    .line 20
    return-void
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
