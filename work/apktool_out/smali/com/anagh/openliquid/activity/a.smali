.class public final synthetic Lcom/anagh/openliquid/activity/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LH3/g;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/activity/AnimationsActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/activity/AnimationsActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/activity/a;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/activity/a;->l:Lcom/anagh/openliquid/activity/AnimationsActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/a;->l:Lcom/anagh/openliquid/activity/AnimationsActivity;

    .line 2
    .line 3
    iget v1, p0, Lcom/anagh/openliquid/activity/a;->k:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget v1, Lcom/anagh/openliquid/activity/AnimationsActivity;->Y:I

    .line 9
    .line 10
    const-string v1, "parallax_zoom_animations"

    .line 11
    .line 12
    invoke-virtual {v0, v1, p1}, Lcom/anagh/openliquid/activity/AnimationsActivity;->L(Ljava/lang/String;Z)V

    .line 13
    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object p1, v0, Lcom/anagh/openliquid/activity/AnimationsActivity;->U:Lcom/anagh/openliquid/customsettings/SwitchView;

    .line 18
    .line 19
    iget-object v0, v0, Lcom/anagh/openliquid/activity/AnimationsActivity;->X:Lcom/google/android/gms/ads/internal/util/G;

    .line 20
    .line 21
    const-wide/16 v1, 0xc8

    .line 22
    .line 23
    invoke-virtual {p1, v0, v1, v2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 24
    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    iget-object p1, v0, Lcom/anagh/openliquid/activity/AnimationsActivity;->W:Ljava/util/concurrent/ExecutorService;

    .line 28
    .line 29
    invoke-interface {p1}, Ljava/util/concurrent/ExecutorService;->isShutdown()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    iget-object v0, v0, Lcom/anagh/openliquid/activity/AnimationsActivity;->V:Landroid/app/WallpaperManager;

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-static {v1}, Landroid/app/WallpaperManager;->getInstance(Landroid/content/Context;)Landroid/app/WallpaperManager;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    :goto_0
    :try_start_0
    new-instance v2, LB3/t;

    .line 50
    .line 51
    const/16 v3, 0xb

    .line 52
    .line 53
    invoke-direct {v2, v3, v1, v0}, LB3/t;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-interface {p1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :catchall_0
    move-exception p1

    .line 61
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    :goto_1
    return-void

    .line 65
    :pswitch_0
    sget v1, Lcom/anagh/openliquid/activity/AnimationsActivity;->Y:I

    .line 66
    .line 67
    const-string v1, "open_close_animation"

    .line 68
    .line 69
    invoke-virtual {v0, v1, p1}, Lcom/anagh/openliquid/activity/AnimationsActivity;->L(Ljava/lang/String;Z)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :pswitch_1
    sget v1, Lcom/anagh/openliquid/activity/AnimationsActivity;->Y:I

    .line 74
    .line 75
    const-string v1, "unlock_animation"

    .line 76
    .line 77
    invoke-virtual {v0, v1, p1}, Lcom/anagh/openliquid/activity/AnimationsActivity;->L(Ljava/lang/String;Z)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
