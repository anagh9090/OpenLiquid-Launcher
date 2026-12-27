.class public final synthetic LH3/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/customsettings/SettingsView;

.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/customsettings/SettingsView;II)V
    .locals 0

    .line 1
    iput p3, p0, LH3/a;->k:I

    iput-object p1, p0, LH3/a;->l:Lcom/anagh/openliquid/customsettings/SettingsView;

    iput p2, p0, LH3/a;->m:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget p1, p0, LH3/a;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LH3/a;->l:Lcom/anagh/openliquid/customsettings/SettingsView;

    .line 7
    .line 8
    iget-object v0, p1, Lcom/anagh/openliquid/customsettings/SettingsView;->h0:Landroidx/appcompat/app/h;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/appcompat/app/h;->dismiss()V

    .line 11
    .line 12
    .line 13
    iget v0, p0, LH3/a;->m:I

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    if-eq v0, v1, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x2

    .line 21
    if-eq v0, v1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const-string v0, "com.anagh.controlcenter"

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/customsettings/SettingsView;->C(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const-string v0, "com.anagh.assistivetouch"

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/customsettings/SettingsView;->C(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const-string v0, "com.anagh.lockscreennotificationsios"

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/customsettings/SettingsView;->C(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :goto_0
    return-void

    .line 42
    :pswitch_0
    iget-object p1, p0, LH3/a;->l:Lcom/anagh/openliquid/customsettings/SettingsView;

    .line 43
    .line 44
    iget-object v0, p1, Lcom/anagh/openliquid/customsettings/SettingsView;->h0:Landroidx/appcompat/app/h;

    .line 45
    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_3

    .line 53
    .line 54
    iget-object v0, p1, Lcom/anagh/openliquid/customsettings/SettingsView;->h0:Landroidx/appcompat/app/h;

    .line 55
    .line 56
    invoke-virtual {v0}, Landroidx/appcompat/app/h;->dismiss()V

    .line 57
    .line 58
    .line 59
    :cond_3
    iget v0, p0, LH3/a;->m:I

    .line 60
    .line 61
    if-eqz v0, :cond_6

    .line 62
    .line 63
    const/4 v1, 0x1

    .line 64
    if-eq v0, v1, :cond_5

    .line 65
    .line 66
    const/4 v1, 0x2

    .line 67
    if-eq v0, v1, :cond_4

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_4
    const-string v0, "com.anagh.controlcenter"

    .line 71
    .line 72
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/customsettings/SettingsView;->C(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_5
    const-string v0, "com.anagh.assistivetouch"

    .line 77
    .line 78
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/customsettings/SettingsView;->C(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_6
    const-string v0, "com.anagh.lockscreennotificationsios"

    .line 83
    .line 84
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/customsettings/SettingsView;->C(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    :goto_1
    return-void

    .line 88
    nop

    .line 89
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
