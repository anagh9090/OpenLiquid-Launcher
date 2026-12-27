.class public final synthetic Lcom/anagh/openliquid/internal/leftpage/widgets/g0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget;

.field public final synthetic m:Ljava/util/ArrayList;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget;Ljava/util/ArrayList;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/g0;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/g0;->l:Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/g0;->m:Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/g0;->m:Ljava/util/ArrayList;

    .line 3
    .line 4
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/g0;->l:Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget;

    .line 5
    .line 6
    iget v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/g0;->k:I

    .line 7
    .line 8
    packed-switch v3, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    sget v3, Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget;->A1:I

    .line 12
    .line 13
    iget-boolean v3, v2, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->p1:Z

    .line 14
    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    iget-object v2, v2, Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget;->z1:LX3/k;

    .line 18
    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    invoke-virtual {v2, v1, v0}, LX3/k;->s(Ljava/util/ArrayList;Z)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void

    .line 25
    :pswitch_0
    iget-object v2, v2, Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget;->z1:LX3/k;

    .line 26
    .line 27
    invoke-virtual {v2, v1, v0}, LX3/k;->s(Ljava/util/ArrayList;Z)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 32
    .line 33
.end method
