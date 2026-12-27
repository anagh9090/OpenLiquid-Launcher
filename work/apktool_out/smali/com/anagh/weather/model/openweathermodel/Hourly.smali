.class public Lcom/anagh/weather/model/openweathermodel/Hourly;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/anagh/weather/model/openweathermodel/Hourly$Sys;
    }
.end annotation


# instance fields
.field private clouds:Lcom/anagh/weather/model/openweathermodel/Clouds;
    .annotation runtime LY2/b;
        value = "clouds"
    .end annotation
.end field

.field private dt:J
    .annotation runtime LY2/b;
        value = "dt"
    .end annotation
.end field

.field private dt_txt:Ljava/lang/String;
    .annotation runtime LY2/b;
        value = "dt_txt"
    .end annotation
.end field

.field private main:Lcom/anagh/weather/model/openweathermodel/Main;
    .annotation runtime LY2/b;
        value = "main"
    .end annotation
.end field

.field private pop:D
    .annotation runtime LY2/b;
        value = "pop"
    .end annotation
.end field

.field private rain:Lcom/anagh/weather/model/openweathermodel/Rain;
    .annotation runtime LY2/b;
        value = "rain"
    .end annotation
.end field

.field private snow:Lcom/anagh/weather/model/openweathermodel/Snow;
    .annotation runtime LY2/b;
        value = "snow"
    .end annotation
.end field

.field private sys:Lcom/anagh/weather/model/openweathermodel/Hourly$Sys;
    .annotation runtime LY2/b;
        value = "sys"
    .end annotation
.end field

.field private visibility:J
    .annotation runtime LY2/b;
        value = "visibility"
    .end annotation
.end field

.field private weather:Ljava/util/List;
    .annotation runtime LY2/b;
        value = "weather"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/anagh/weather/model/openweathermodel/Weather;",
            ">;"
        }
    .end annotation
.end field

.field private wind:Lcom/anagh/weather/model/openweathermodel/Wind;
    .annotation runtime LY2/b;
        value = "wind"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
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
.end method


# virtual methods
.method public getClouds()Lcom/anagh/weather/model/openweathermodel/Clouds;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/weather/model/openweathermodel/Hourly;->clouds:Lcom/anagh/weather/model/openweathermodel/Clouds;

    .line 2
    .line 3
    return-object v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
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
.end method

.method public getDt()J
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/anagh/weather/model/openweathermodel/Hourly;->dt:J

    .line 2
    .line 3
    const-wide/16 v2, 0x3e8

    .line 4
    .line 5
    mul-long v0, v0, v2

    .line 6
    .line 7
    return-wide v0
    .line 8
    .line 9
    .line 10
    .line 11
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
.end method

.method public getDtTxt()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/weather/model/openweathermodel/Hourly;->dt_txt:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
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
.end method

.method public getMain()Lcom/anagh/weather/model/openweathermodel/Main;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/weather/model/openweathermodel/Hourly;->main:Lcom/anagh/weather/model/openweathermodel/Main;

    .line 2
    .line 3
    return-object v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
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
.end method

.method public getPop()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/anagh/weather/model/openweathermodel/Hourly;->pop:D

    .line 2
    .line 3
    return-wide v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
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
.end method

.method public getRain()Lcom/anagh/weather/model/openweathermodel/Rain;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/weather/model/openweathermodel/Hourly;->rain:Lcom/anagh/weather/model/openweathermodel/Rain;

    .line 2
    .line 3
    return-object v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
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
.end method

.method public getSnow()Lcom/anagh/weather/model/openweathermodel/Snow;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/weather/model/openweathermodel/Hourly;->snow:Lcom/anagh/weather/model/openweathermodel/Snow;

    .line 2
    .line 3
    return-object v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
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
.end method

.method public getSys()Lcom/anagh/weather/model/openweathermodel/Hourly$Sys;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/weather/model/openweathermodel/Hourly;->sys:Lcom/anagh/weather/model/openweathermodel/Hourly$Sys;

    .line 2
    .line 3
    return-object v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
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
.end method

.method public getVisibility()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/anagh/weather/model/openweathermodel/Hourly;->visibility:J

    .line 2
    .line 3
    return-wide v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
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
.end method

.method public getWeather()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/anagh/weather/model/openweathermodel/Weather;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/anagh/weather/model/openweathermodel/Hourly;->weather:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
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
.end method

.method public getWind()Lcom/anagh/weather/model/openweathermodel/Wind;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/weather/model/openweathermodel/Hourly;->wind:Lcom/anagh/weather/model/openweathermodel/Wind;

    .line 2
    .line 3
    return-object v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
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
.end method

.method public setClouds(Lcom/anagh/weather/model/openweathermodel/Clouds;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/weather/model/openweathermodel/Hourly;->clouds:Lcom/anagh/weather/model/openweathermodel/Clouds;

    .line 2
    .line 3
    return-void
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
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

.method public setDt(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/anagh/weather/model/openweathermodel/Hourly;->dt:J

    .line 2
    .line 3
    return-void
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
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

.method public setDtTxt(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/weather/model/openweathermodel/Hourly;->dt_txt:Ljava/lang/String;

    .line 2
    .line 3
    return-void
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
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

.method public setMain(Lcom/anagh/weather/model/openweathermodel/Main;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/weather/model/openweathermodel/Hourly;->main:Lcom/anagh/weather/model/openweathermodel/Main;

    .line 2
    .line 3
    return-void
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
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

.method public setPop(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/anagh/weather/model/openweathermodel/Hourly;->pop:D

    .line 2
    .line 3
    return-void
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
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

.method public setRain(Lcom/anagh/weather/model/openweathermodel/Rain;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/weather/model/openweathermodel/Hourly;->rain:Lcom/anagh/weather/model/openweathermodel/Rain;

    .line 2
    .line 3
    return-void
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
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

.method public setSnow(Lcom/anagh/weather/model/openweathermodel/Snow;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/weather/model/openweathermodel/Hourly;->snow:Lcom/anagh/weather/model/openweathermodel/Snow;

    .line 2
    .line 3
    return-void
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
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

.method public setSys(Lcom/anagh/weather/model/openweathermodel/Hourly$Sys;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/weather/model/openweathermodel/Hourly;->sys:Lcom/anagh/weather/model/openweathermodel/Hourly$Sys;

    .line 2
    .line 3
    return-void
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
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

.method public setVisibility(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/anagh/weather/model/openweathermodel/Hourly;->visibility:J

    .line 2
    .line 3
    return-void
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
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

.method public setWeather(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/anagh/weather/model/openweathermodel/Weather;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/anagh/weather/model/openweathermodel/Hourly;->weather:Ljava/util/List;

    .line 2
    .line 3
    return-void
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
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

.method public setWind(Lcom/anagh/weather/model/openweathermodel/Wind;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/weather/model/openweathermodel/Hourly;->wind:Lcom/anagh/weather/model/openweathermodel/Wind;

    .line 2
    .line 3
    return-void
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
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
