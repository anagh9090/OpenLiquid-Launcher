.class public abstract Lcom/anagh/openliquid/internal/compat/j;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:Lcom/anagh/openliquid/internal/compat/j;

.field public static final b:Ljava/lang/Object;

.field public static final c:Ljava/lang/Object;

.field public static d:Lcom/anagh/openliquid/internal/compat/j;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/anagh/openliquid/internal/compat/j;->b:Ljava/lang/Object;

    .line 7
    .line 8
    new-instance v0, Ljava/lang/Object;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/anagh/openliquid/internal/compat/j;->c:Ljava/lang/Object;

    .line 14
    .line 15
    return-void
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

.method public static c(Landroid/content/Context;)Lcom/anagh/openliquid/internal/compat/j;
    .locals 3

    .line 1
    sget-object v0, Lcom/anagh/openliquid/internal/compat/j;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/anagh/openliquid/internal/compat/j;->a:Lcom/anagh/openliquid/internal/compat/j;

    .line 5
    .line 6
    if-nez v1, :cond_1

    .line 7
    .line 8
    sget-boolean v1, Lcom/anagh/openliquid/internal/f3;->k:Z

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/anagh/openliquid/internal/compat/m;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    new-instance v2, Ljava/util/HashMap;

    .line 22
    .line 23
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v2, v1, Lcom/anagh/openliquid/internal/compat/m;->f:Ljava/util/HashMap;

    .line 27
    .line 28
    const-string v2, "launcherapps"

    .line 29
    .line 30
    invoke-virtual {p0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Landroid/content/pm/LauncherApps;

    .line 35
    .line 36
    iput-object p0, v1, Lcom/anagh/openliquid/internal/compat/m;->e:Landroid/content/pm/LauncherApps;

    .line 37
    .line 38
    sput-object v1, Lcom/anagh/openliquid/internal/compat/j;->a:Lcom/anagh/openliquid/internal/compat/j;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception p0

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    new-instance v1, Lcom/anagh/openliquid/internal/compat/k;

    .line 44
    .line 45
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 50
    .line 51
    .line 52
    new-instance v2, Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 55
    .line 56
    .line 57
    iput-object v2, v1, Lcom/anagh/openliquid/internal/compat/k;->g:Ljava/util/ArrayList;

    .line 58
    .line 59
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    iput-object v2, v1, Lcom/anagh/openliquid/internal/compat/k;->e:Landroid/content/pm/PackageManager;

    .line 64
    .line 65
    iput-object p0, v1, Lcom/anagh/openliquid/internal/compat/k;->f:Landroid/content/Context;

    .line 66
    .line 67
    new-instance p0, Lcom/anagh/openliquid/internal/compat/LauncherAppsCompatV16$PackageMonitor;

    .line 68
    .line 69
    invoke-direct {p0, v1}, Lcom/anagh/openliquid/internal/compat/LauncherAppsCompatV16$PackageMonitor;-><init>(Lcom/anagh/openliquid/internal/compat/k;)V

    .line 70
    .line 71
    .line 72
    iput-object p0, v1, Lcom/anagh/openliquid/internal/compat/k;->h:Lcom/anagh/openliquid/internal/compat/LauncherAppsCompatV16$PackageMonitor;

    .line 73
    .line 74
    sput-object v1, Lcom/anagh/openliquid/internal/compat/j;->a:Lcom/anagh/openliquid/internal/compat/j;

    .line 75
    .line 76
    :cond_1
    :goto_0
    sget-object p0, Lcom/anagh/openliquid/internal/compat/j;->a:Lcom/anagh/openliquid/internal/compat/j;

    .line 77
    .line 78
    monitor-exit v0

    .line 79
    return-object p0

    .line 80
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 81
    throw p0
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

.method public static d(Landroid/content/Context;)Lcom/anagh/openliquid/internal/compat/j;
    .locals 2

    .line 1
    sget-object v0, Lcom/anagh/openliquid/internal/compat/j;->c:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/anagh/openliquid/internal/compat/j;->d:Lcom/anagh/openliquid/internal/compat/j;

    .line 5
    .line 6
    if-nez v1, :cond_1

    .line 7
    .line 8
    sget-boolean v1, Lcom/anagh/openliquid/internal/f3;->k:Z

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/anagh/openliquid/internal/compat/p;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/anagh/openliquid/internal/compat/p;-><init>(Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/anagh/openliquid/internal/compat/j;->d:Lcom/anagh/openliquid/internal/compat/j;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    new-instance p0, Lcom/anagh/openliquid/internal/compat/n;

    .line 23
    .line 24
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object p0, Lcom/anagh/openliquid/internal/compat/j;->d:Lcom/anagh/openliquid/internal/compat/j;

    .line 28
    .line 29
    :cond_1
    :goto_0
    sget-object p0, Lcom/anagh/openliquid/internal/compat/j;->d:Lcom/anagh/openliquid/internal/compat/j;

    .line 30
    .line 31
    monitor-exit v0

    .line 32
    return-object p0

    .line 33
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    throw p0
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method


# virtual methods
.method public abstract a(Lcom/anagh/openliquid/internal/LauncherModel;)V
.end method

.method public abstract b(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;)Ljava/util/List;
.end method

.method public abstract e(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)Z
.end method

.method public abstract f(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;)Z
.end method

.method public abstract g(Landroid/content/Intent;Lcom/anagh/openliquid/internal/compat/q;)Lcom/anagh/openliquid/internal/compat/f;
.end method

.method public abstract h(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)V
.end method

.method public abstract i(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;Landroid/graphics/Rect;Landroid/os/Bundle;)V
.end method

.method public abstract j()Ljava/util/HashMap;
.end method
