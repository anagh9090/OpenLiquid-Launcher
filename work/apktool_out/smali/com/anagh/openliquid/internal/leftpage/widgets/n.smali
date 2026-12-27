.class public final synthetic Lcom/anagh/openliquid/internal/leftpage/widgets/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/leftpage/widgets/BatteryWidget;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/leftpage/widgets/BatteryWidget;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/n;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/n;->l:Lcom/anagh/openliquid/internal/leftpage/widgets/BatteryWidget;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/n;->l:Lcom/anagh/openliquid/internal/leftpage/widgets/BatteryWidget;

    .line 2
    .line 3
    iget v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/n;->k:I

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget v0, Lcom/anagh/openliquid/internal/leftpage/widgets/BatteryWidget;->I1:I

    .line 9
    .line 10
    invoke-virtual {p1}, LD3/d;->q0()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/leftpage/widgets/BatteryWidget;->L0()V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/leftpage/widgets/BatteryWidget;->R0()V

    .line 21
    .line 22
    .line 23
    :goto_0
    return-void

    .line 24
    :pswitch_0
    sget v0, Lcom/anagh/openliquid/internal/leftpage/widgets/BatteryWidget;->I1:I

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/leftpage/widgets/BatteryWidget;->L0()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
