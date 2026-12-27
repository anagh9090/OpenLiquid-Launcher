.class public final synthetic LI3/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LI3/r;
.implements Lr2/b;


# instance fields
.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI3/l;->k:Ljava/lang/Object;

    iput-object p2, p0, LI3/l;->l:Ljava/lang/Object;

    iput-object p3, p0, LI3/l;->m:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public b(I)V
    .locals 4

    .line 1
    iget-object v0, p0, LI3/l;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, [Ljava/lang/String;

    .line 4
    .line 5
    aget-object v0, v0, p1

    .line 6
    .line 7
    iget-object v1, p0, LI3/l;->m:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, [Ljava/lang/String;

    .line 10
    .line 11
    aget-object p1, v1, p1

    .line 12
    .line 13
    iget-object v1, p0, LI3/l;->k:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, LI3/l;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    sget v2, Lcom/anagh/openliquid/activity/WeatherConfigActivity;->f0:I

    .line 21
    .line 22
    iget-object v2, v1, LI3/l;->k:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v2, Lcom/anagh/openliquid/activity/WeatherConfigActivity;

    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    iget-object v3, v1, LI3/l;->l:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v3, Landroid/widget/TextView;

    .line 32
    .line 33
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, v2, Lcom/anagh/openliquid/activity/WeatherConfigActivity;->K:Landroid/content/SharedPreferences;

    .line 37
    .line 38
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iget-object v1, v1, LI3/l;->m:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v1, Ljava/lang/String;

    .line 45
    .line 46
    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 51
    .line 52
    .line 53
    new-instance v0, Landroid/content/Intent;

    .line 54
    .line 55
    const-string v3, "com.anagh.openliquid.ACTION_WEATHER_CONFIG_CHANGED"

    .line 56
    .line 57
    invoke-direct {v0, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {v0, v3}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 65
    .line 66
    .line 67
    const-string v3, "extra_pref_key"

    .line 68
    .line 69
    invoke-virtual {v0, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 70
    .line 71
    .line 72
    const-string v1, "extra_pref_value"

    .line 73
    .line 74
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 78
    .line 79
    .line 80
    return-void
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

.method public d(Lr2/l;)V
    .locals 7

    .line 1
    iget-object v0, p0, LI3/l;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/anagh/weather/network/j;

    .line 4
    .line 5
    iget-object v1, p0, LI3/l;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Landroid/content/Context;

    .line 8
    .line 9
    iget-object v2, p0, LI3/l;->m:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, Lm2/a;

    .line 12
    .line 13
    iget-object v3, v0, Lcom/anagh/weather/network/j;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-virtual {p1}, Lr2/l;->f()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    const/4 v4, 0x0

    .line 27
    if-eqz v3, :cond_1

    .line 28
    .line 29
    invoke-virtual {p1}, Lr2/l;->d()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Landroid/location/Location;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    move-object p1, v4

    .line 37
    :goto_0
    if-eqz p1, :cond_2

    .line 38
    .line 39
    sput-object p1, Lcom/anagh/weather/network/j;->n:Landroid/location/Location;

    .line 40
    .line 41
    :cond_2
    const-wide/32 v5, 0x927c0

    .line 42
    .line 43
    .line 44
    invoke-static {p1, v5, v6}, Lcom/anagh/weather/network/j;->g(Landroid/location/Location;J)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_3

    .line 49
    .line 50
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1}, Landroid/location/Location;->getTime()J

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, p1, v4}, Lcom/anagh/weather/network/j;->a(Landroid/location/Location;Lcom/anagh/weather/network/i;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_3
    sget-object p1, Lt4/f;->b:Lf4/e;

    .line 61
    .line 62
    new-instance v3, LD3/n;

    .line 63
    .line 64
    const/16 v4, 0xa

    .line 65
    .line 66
    invoke-direct {v3, v0, v1, v2, v4}, LD3/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, v3}, Lf4/e;->b(Ljava/lang/Runnable;)Lh4/b;

    .line 70
    .line 71
    .line 72
    return-void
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
