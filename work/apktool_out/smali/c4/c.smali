.class public final synthetic Lc4/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/location/Geocoder$GeocodeListener;


# instance fields
.field public final synthetic a:Lcom/anagh/weather/network/visualcrossing/VisualCrossingWeather;

.field public final synthetic b:D

.field public final synthetic c:D


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/weather/network/visualcrossing/VisualCrossingWeather;DD)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc4/c;->a:Lcom/anagh/weather/network/visualcrossing/VisualCrossingWeather;

    iput-wide p2, p0, Lc4/c;->b:D

    iput-wide p4, p0, Lc4/c;->c:D

    return-void
.end method


# virtual methods
.method public final onGeocode(Ljava/util/List;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lc4/c;->a:Lcom/anagh/weather/network/visualcrossing/VisualCrossingWeather;

    .line 2
    .line 3
    iget-wide v2, p0, Lc4/c;->b:D

    .line 4
    .line 5
    iget-wide v4, p0, Lc4/c;->c:D

    .line 6
    .line 7
    move-object v1, p1

    .line 8
    invoke-static/range {v0 .. v5}, Lcom/anagh/weather/network/visualcrossing/VisualCrossingWeather;->d(Lcom/anagh/weather/network/visualcrossing/VisualCrossingWeather;Ljava/util/List;DD)V

    .line 9
    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
