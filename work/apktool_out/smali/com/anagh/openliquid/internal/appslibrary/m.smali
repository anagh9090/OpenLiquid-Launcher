.class public final synthetic Lcom/anagh/openliquid/internal/appslibrary/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/anagh/openliquid/internal/appslibrary/u;
.implements Lj4/b;
.implements Lr2/b;
.implements Lcom/anagh/openliquid/internal/appslibrary/x;


# instance fields
.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/m;->k:Ljava/lang/Object;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/appslibrary/m;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/m;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/String;

    .line 4
    .line 5
    const-string v1, "list_protected_apps"

    .line 6
    .line 7
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/m;->k:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, Lt3/e;

    .line 10
    .line 11
    iget-object v3, v2, Lt3/e;->R0:Lw3/k0;

    .line 12
    .line 13
    iget-object v4, v2, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 14
    .line 15
    :try_start_0
    invoke-virtual {v2}, Lt3/e;->m0()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v3, v1}, Lw3/k0;->e(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    if-nez v5, :cond_0

    .line 27
    .line 28
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    invoke-virtual {v3, v1, v2}, Lw3/k0;->j(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 32
    .line 33
    .line 34
    new-instance v1, Landroid/content/Intent;

    .line 35
    .line 36
    const-string v2, "com.anagh.openliquid.ACTION_HIDDEN_APPS_IN_WORKSPACE"

    .line 37
    .line 38
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v2, "HIDDEN_APPS_UPDATED"

    .line 42
    .line 43
    const/4 v3, 0x0

    .line 44
    new-array v5, v3, [Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v1, v2, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[Ljava/lang/String;)Landroid/content/Intent;

    .line 47
    .line 48
    .line 49
    const-string v2, "HIDDEN_APPS_REMOVED"

    .line 50
    .line 51
    filled-new-array {v0}, [Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v1, v2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[Ljava/lang/String;)Landroid/content/Intent;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v1, v0}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v4, v1}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 66
    .line 67
    .line 68
    const v0, 0x7f120044

    .line 69
    .line 70
    .line 71
    invoke-static {v4, v0, v3}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :catchall_0
    move-exception v0

    .line 80
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    :cond_0
    return-void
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

.method public d(Lr2/l;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/m;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/anagh/weather/network/j;

    .line 4
    .line 5
    iget-object v1, v0, Lcom/anagh/weather/network/j;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {p1}, Lr2/l;->f()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x0

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Lr2/l;->d()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Landroid/location/Location;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move-object p1, v2

    .line 29
    :goto_0
    if-eqz p1, :cond_2

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/location/Location;->getProvider()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1}, Landroid/location/Location;->getAccuracy()F

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, p1, v2}, Lcom/anagh/weather/network/j;->a(Landroid/location/Location;Lcom/anagh/weather/network/i;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_2
    sget-object p1, Lt4/f;->b:Lf4/e;

    .line 42
    .line 43
    new-instance v1, Lcom/anagh/weather/network/e;

    .line 44
    .line 45
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/m;->l:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v2, Landroid/content/Context;

    .line 48
    .line 49
    const/4 v3, 0x3

    .line 50
    invoke-direct {v1, v0, v2, v3}, Lcom/anagh/weather/network/e;-><init>(Lcom/anagh/weather/network/j;Landroid/content/Context;I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, v1}, Lf4/e;->b(Ljava/lang/Runnable;)Lh4/b;

    .line 54
    .line 55
    .line 56
    return-void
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

.method public f(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Lcom/anagh/weather/k;

    .line 2
    .line 3
    sget-object v0, Lcom/anagh/weather/WeatherFragment;->Y0:LJ4/b;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/m;->k:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lcom/anagh/weather/WeatherFragment;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/anagh/weather/WeatherFragment;->g0()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/m;->l:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v1, Lcom/anagh/weather/model/openweathermodel/DailyResponse;

    .line 20
    .line 21
    invoke-virtual {v0, v1, p1}, Lcom/anagh/weather/WeatherFragment;->W(Lcom/anagh/weather/model/openweathermodel/DailyResponse;Lcom/anagh/weather/k;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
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
