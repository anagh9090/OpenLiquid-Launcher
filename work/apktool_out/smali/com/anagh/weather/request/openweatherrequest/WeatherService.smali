.class public interface abstract Lcom/anagh/weather/request/openweatherrequest/WeatherService;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation


# virtual methods
.method public abstract getCurrentWeatherData(DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lh5/c;
    .param p1    # D
        .annotation runtime Lj5/t;
            value = "lat"
        .end annotation
    .end param
    .param p3    # D
        .annotation runtime Lj5/t;
            value = "lon"
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation runtime Lj5/t;
            value = "units"
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation runtime Lj5/t;
            value = "lang"
        .end annotation
    .end param
    .param p7    # Ljava/lang/String;
        .annotation runtime Lj5/t;
            value = "appid"
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(DD",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lh5/c<",
            "Lcom/anagh/weather/model/openweathermodel/CurrentResponse;",
            ">;"
        }
    .end annotation

    .annotation runtime Lj5/f;
        value = "data/2.5/weather?"
    .end annotation
.end method

.method public abstract getDailyWeatherData(DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lh5/c;
    .param p1    # D
        .annotation runtime Lj5/t;
            value = "lat"
        .end annotation
    .end param
    .param p3    # D
        .annotation runtime Lj5/t;
            value = "lon"
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation runtime Lj5/t;
            value = "units"
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation runtime Lj5/t;
            value = "lang"
        .end annotation
    .end param
    .param p7    # Ljava/lang/String;
        .annotation runtime Lj5/t;
            value = "appid"
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(DD",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lh5/c<",
            "Lcom/anagh/weather/model/openweathermodel/DailyResponse;",
            ">;"
        }
    .end annotation

    .annotation runtime Lj5/f;
        value = "data/2.5/forecast/daily?"
    .end annotation
.end method

.method public abstract getFreeForecastData(DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lh5/c;
    .param p1    # D
        .annotation runtime Lj5/t;
            value = "lat"
        .end annotation
    .end param
    .param p3    # D
        .annotation runtime Lj5/t;
            value = "lon"
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation runtime Lj5/t;
            value = "units"
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation runtime Lj5/t;
            value = "lang"
        .end annotation
    .end param
    .param p7    # Ljava/lang/String;
        .annotation runtime Lj5/t;
            value = "appid"
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(DD",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lh5/c<",
            "Lcom/anagh/weather/model/openweathermodel/HourlyResponse;",
            ">;"
        }
    .end annotation

    .annotation runtime Lj5/f;
        value = "data/2.5/forecast"
    .end annotation
.end method

.method public abstract getHourlyWeatherData(DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lh5/c;
    .param p1    # D
        .annotation runtime Lj5/t;
            value = "lat"
        .end annotation
    .end param
    .param p3    # D
        .annotation runtime Lj5/t;
            value = "lon"
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation runtime Lj5/t;
            value = "units"
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation runtime Lj5/t;
            value = "lang"
        .end annotation
    .end param
    .param p7    # Ljava/lang/String;
        .annotation runtime Lj5/t;
            value = "appid"
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(DD",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lh5/c<",
            "Lcom/anagh/weather/model/openweathermodel/HourlyResponse;",
            ">;"
        }
    .end annotation

    .annotation runtime Lj5/f;
        value = "data/2.5/forecast/hourly?"
    .end annotation
.end method
