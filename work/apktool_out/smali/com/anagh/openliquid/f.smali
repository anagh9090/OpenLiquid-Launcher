.class public final synthetic Lcom/anagh/openliquid/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/MainActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/MainActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/f;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/f;->l:Lcom/anagh/openliquid/MainActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget p1, p0, Lcom/anagh/openliquid/f;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/f;->l:Lcom/anagh/openliquid/MainActivity;

    .line 8
    .line 9
    iput-boolean p1, v0, Lcom/anagh/openliquid/MainActivity;->S:Z

    .line 10
    .line 11
    iget-object p1, v0, Lcom/anagh/openliquid/MainActivity;->V:Landroidx/appcompat/app/h;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/bumptech/glide/d;->N(Landroid/app/Dialog;)V

    .line 14
    .line 15
    .line 16
    new-instance p1, Landroid/content/Intent;

    .line 17
    .line 18
    const-class v1, Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 19
    .line 20
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :pswitch_0
    const/4 p1, 0x1

    .line 28
    iget-object v0, p0, Lcom/anagh/openliquid/f;->l:Lcom/anagh/openliquid/MainActivity;

    .line 29
    .line 30
    iput-boolean p1, v0, Lcom/anagh/openliquid/MainActivity;->S:Z

    .line 31
    .line 32
    iget-object p1, v0, Lcom/anagh/openliquid/MainActivity;->V:Landroidx/appcompat/app/h;

    .line 33
    .line 34
    invoke-static {p1}, Lcom/bumptech/glide/d;->N(Landroid/app/Dialog;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_1
    iget-object p1, p0, Lcom/anagh/openliquid/f;->l:Lcom/anagh/openliquid/MainActivity;

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    iput-boolean v0, p1, Lcom/anagh/openliquid/MainActivity;->S:Z

    .line 42
    .line 43
    iget-object v1, p1, Lcom/anagh/openliquid/MainActivity;->K:Landroid/content/SharedPreferences;

    .line 44
    .line 45
    if-eqz v1, :cond_0

    .line 46
    .line 47
    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    const-string v2, "not_show_suggest_blur_effect_dialog"

    .line 52
    .line 53
    invoke-interface {v1, v2, v0}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 58
    .line 59
    .line 60
    :cond_0
    new-instance v1, Landroid/content/Intent;

    .line 61
    .line 62
    const-string v2, "com.anagh.openliquid.MY_ACTION_WALLPAPER_CHANGED"

    .line 63
    .line 64
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 72
    .line 73
    .line 74
    const-string v2, "extra_sync_prefs_only"

    .line 75
    .line 76
    invoke-virtual {v1, v2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 77
    .line 78
    .line 79
    const-string v2, "extra_not_show_blur_dialog"

    .line 80
    .line 81
    invoke-virtual {v1, v2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, v1}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 85
    .line 86
    .line 87
    iget-object p1, p1, Lcom/anagh/openliquid/MainActivity;->V:Landroidx/appcompat/app/h;

    .line 88
    .line 89
    invoke-static {p1}, Lcom/bumptech/glide/d;->N(Landroid/app/Dialog;)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
