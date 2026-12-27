.class public final synthetic Lc4/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Landroid/location/Geocoder;

.field public final synthetic m:D

.field public final synthetic n:D


# direct methods
.method public synthetic constructor <init>(Landroid/location/Geocoder;DDI)V
    .locals 0

    .line 1
    iput p6, p0, Lc4/a;->k:I

    iput-object p1, p0, Lc4/a;->l:Landroid/location/Geocoder;

    iput-wide p2, p0, Lc4/a;->m:D

    iput-wide p4, p0, Lc4/a;->n:D

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, Lc4/a;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lc4/a;->l:Landroid/location/Geocoder;

    .line 7
    .line 8
    iget-wide v2, p0, Lc4/a;->m:D

    .line 9
    .line 10
    iget-wide v4, p0, Lc4/a;->n:D

    .line 11
    .line 12
    const/4 v6, 0x1

    .line 13
    :try_start_0
    invoke-virtual/range {v1 .. v6}, Landroid/location/Geocoder;->getFromLocation(DDI)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-exception v0

    .line 19
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    new-instance v0, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    :goto_0
    return-object v0

    .line 28
    :pswitch_0
    iget-object v0, p0, Lc4/a;->l:Landroid/location/Geocoder;

    .line 29
    .line 30
    iget-wide v1, p0, Lc4/a;->m:D

    .line 31
    .line 32
    iget-wide v3, p0, Lc4/a;->n:D

    .line 33
    .line 34
    invoke-static {v0, v1, v2, v3, v4}, Lcom/anagh/weather/network/visualcrossing/VisualCrossingWeather;->a(Landroid/location/Geocoder;DD)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    return-object v0

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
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
.end method
