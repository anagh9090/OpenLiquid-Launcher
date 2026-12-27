.class public final synthetic Lcom/anagh/openliquid/activity/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/activity/x;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/activity/x;->l:Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget p1, p0, Lcom/anagh/openliquid/activity/x;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/anagh/openliquid/activity/x;->l:Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;

    .line 7
    .line 8
    iget-boolean v0, p1, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->I0:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p1, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->A0:Lcom/anagh/openliquid/customsettings/SwitchView;

    .line 13
    .line 14
    iget-boolean v0, v0, Lcom/anagh/openliquid/customsettings/SwitchView;->r:Z

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object p1, p1, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->k0:Lcom/anagh/openliquid/customsettings/SwitchView;

    .line 19
    .line 20
    iget-boolean v0, p1, Lcom/anagh/openliquid/customsettings/SwitchView;->r:Z

    .line 21
    .line 22
    xor-int/lit8 v0, v0, 0x1

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/customsettings/SwitchView;->c(Z)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void

    .line 28
    :pswitch_0
    iget-object p1, p0, Lcom/anagh/openliquid/activity/x;->l:Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;

    .line 29
    .line 30
    iget-object v0, p1, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->A0:Lcom/anagh/openliquid/customsettings/SwitchView;

    .line 31
    .line 32
    iget-boolean v0, v0, Lcom/anagh/openliquid/customsettings/SwitchView;->r:Z

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    iget-object p1, p1, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->W:Lcom/anagh/openliquid/customsettings/SwitchView;

    .line 37
    .line 38
    iget-boolean v0, p1, Lcom/anagh/openliquid/customsettings/SwitchView;->r:Z

    .line 39
    .line 40
    xor-int/lit8 v0, v0, 0x1

    .line 41
    .line 42
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/customsettings/SwitchView;->c(Z)V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void

    .line 46
    :pswitch_1
    iget-object p1, p0, Lcom/anagh/openliquid/activity/x;->l:Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;

    .line 47
    .line 48
    iget-object p1, p1, Lcom/anagh/openliquid/activity/LiquidGlassConfigActivity;->A0:Lcom/anagh/openliquid/customsettings/SwitchView;

    .line 49
    .line 50
    iget-boolean v0, p1, Lcom/anagh/openliquid/customsettings/SwitchView;->r:Z

    .line 51
    .line 52
    xor-int/lit8 v0, v0, 0x1

    .line 53
    .line 54
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/customsettings/SwitchView;->c(Z)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    nop

    .line 59
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
