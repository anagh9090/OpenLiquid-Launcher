.class public final synthetic Lcom/anagh/openliquid/internal/leftpage/widgets/h0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/h0;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/h0;->l:Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/h0;->l:Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget;

    .line 2
    .line 3
    iget v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/h0;->k:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->K0()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    sget v1, Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget;->A1:I

    .line 13
    .line 14
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->p1:Z

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    new-instance v1, Lcom/anagh/openliquid/internal/leftpage/widgets/h0;

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    invoke-direct {v1, v0, v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/h0;-><init>(Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget;I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 30
    .line 31
    .line 32
    .line 33
.end method
