.class public Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget_2x2;
.super Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;
.source "SourceFile"


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget_2x2;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget_2x2;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 6

    const/4 v4, 0x1

    const v5, 0x7f0d0125

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    .line 3
    invoke-direct/range {v0 .. v5}, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;III)V

    .line 4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->K0()V

    return-void
.end method
