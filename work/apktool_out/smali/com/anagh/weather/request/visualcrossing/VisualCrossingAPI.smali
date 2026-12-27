.class public interface abstract Lcom/anagh/weather/request/visualcrossing/VisualCrossingAPI;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation


# virtual methods
.method public abstract getTimelineNext7Days(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lh5/c;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lj5/s;
            encoded = true
            value = "coords"
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lj5/t;
            value = "unitGroup"
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation runtime Lj5/t;
            value = "include"
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation runtime Lj5/t;
            value = "iconSet"
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation runtime Lj5/t;
            value = "elements"
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation runtime Lj5/t;
            value = "lang"
        .end annotation
    .end param
    .param p7    # Ljava/lang/String;
        .annotation runtime Lj5/t;
            value = "key"
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lh5/c<",
            "Lcom/anagh/weather/model/visualcrossing/VisualCrossingWeatherResponse;",
            ">;"
        }
    .end annotation

    .annotation runtime Lj5/f;
        value = "{coords}/next7days"
    .end annotation
.end method

.method public abstract getWeatherData(DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lh5/c;
    .param p1    # D
        .annotation runtime Lj5/s;
            value = "lat"
        .end annotation
    .end param
    .param p3    # D
        .annotation runtime Lj5/s;
            value = "lon"
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation runtime Lj5/t;
            value = "unitGroup"
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation runtime Lj5/t;
            value = "lang"
        .end annotation
    .end param
    .param p7    # Ljava/lang/String;
        .annotation runtime Lj5/t;
            value = "key"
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
            "Lcom/anagh/weather/model/visualcrossing/VisualCrossingWeatherResponse;",
            ">;"
        }
    .end annotation

    .annotation runtime Lj5/f;
        value = "{lat},{lon}?"
    .end annotation
.end method
