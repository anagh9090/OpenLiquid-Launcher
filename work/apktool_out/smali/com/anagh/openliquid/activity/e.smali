.class public final synthetic Lcom/anagh/openliquid/activity/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/activity/BaseActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/activity/BaseActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/activity/e;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/activity/e;->l:Lcom/anagh/openliquid/activity/BaseActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 9

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/activity/e;->l:Lcom/anagh/openliquid/activity/BaseActivity;

    .line 2
    .line 3
    iget v0, p0, Lcom/anagh/openliquid/activity/e;->k:I

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    const-string v0, "hide_navigation"

    .line 9
    .line 10
    check-cast p1, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;

    .line 11
    .line 12
    iget-object v1, p1, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->P:Landroidx/appcompat/widget/AppCompatCheckBox;

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    :try_start_0
    iget-object v2, p1, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->S:Landroid/content/SharedPreferences;

    .line 19
    .line 20
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-interface {v2, v0, v1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 25
    .line 26
    .line 27
    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    :goto_0
    invoke-static {p1}, Lcom/anagh/openliquid/internal/f3;->D(Landroid/content/Context;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :pswitch_0
    sget v0, Lcom/anagh/openliquid/activity/IconChangeActivity;->W:I

    .line 40
    .line 41
    move-object v1, p1

    .line 42
    check-cast v1, Lcom/anagh/openliquid/activity/IconChangeActivity;

    .line 43
    .line 44
    new-instance v7, Lcom/anagh/openliquid/activity/T;

    .line 45
    .line 46
    const/4 p1, 0x1

    .line 47
    invoke-direct {v7, p1, v1}, Lcom/anagh/openliquid/activity/T;-><init>(ILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    const/high16 v4, 0x1040000

    .line 51
    .line 52
    const/4 v8, 0x0

    .line 53
    const v2, 0x7f1201c5

    .line 54
    .line 55
    .line 56
    const v3, 0x7f1201c4

    .line 57
    .line 58
    .line 59
    const v5, 0x7f1201c3

    .line 60
    .line 61
    .line 62
    const/4 v6, 0x1

    .line 63
    invoke-static/range {v1 .. v8}, Lcom/bumptech/glide/d;->T(Landroid/content/Context;IIIIZLjava/lang/Runnable;Lcom/anagh/openliquid/internal/s1;)Landroidx/appcompat/app/h;

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :pswitch_1
    sget v0, Lcom/anagh/openliquid/activity/BaseActivity;->J:I

    .line 68
    .line 69
    invoke-virtual {p1}, Lcom/anagh/openliquid/activity/BaseActivity;->onBackPressed()V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
