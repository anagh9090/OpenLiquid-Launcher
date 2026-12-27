.class public final synthetic Lcom/anagh/weather/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/weather/WeatherActivity;

.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/weather/WeatherActivity;II)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/anagh/weather/c;->k:I

    iput-object p1, p0, Lcom/anagh/weather/c;->l:Lcom/anagh/weather/WeatherActivity;

    iput p2, p0, Lcom/anagh/weather/c;->m:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget v0, p0, Lcom/anagh/weather/c;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/weather/c;->l:Lcom/anagh/weather/WeatherActivity;

    .line 7
    .line 8
    iget-object v1, v0, Lcom/anagh/weather/WeatherActivity;->U:LY3/b;

    .line 9
    .line 10
    iget v2, v0, Lcom/anagh/weather/WeatherActivity;->Y:I

    .line 11
    .line 12
    iget v3, v0, Lcom/anagh/weather/WeatherActivity;->Z:I

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    iget v4, p0, Lcom/anagh/weather/c;->m:I

    .line 18
    .line 19
    const/4 v5, 0x1

    .line 20
    if-ge v4, v5, :cond_0

    .line 21
    .line 22
    const/4 v4, 0x1

    .line 23
    :cond_0
    iput v4, v1, LY3/b;->o:I

    .line 24
    .line 25
    iput v2, v1, LY3/b;->m:I

    .line 26
    .line 27
    iput v3, v1, LY3/b;->n:I

    .line 28
    .line 29
    invoke-virtual {v1}, LY3/b;->a()V

    .line 30
    .line 31
    .line 32
    iget-object v1, v0, Lcom/anagh/weather/WeatherActivity;->U:LY3/b;

    .line 33
    .line 34
    const/high16 v2, 0x40c00000    # 6.0f

    .line 35
    .line 36
    invoke-virtual {v1, v2}, LY3/b;->setWaterRadius(F)V

    .line 37
    .line 38
    .line 39
    iget-object v1, v0, Lcom/anagh/weather/WeatherActivity;->U:LY3/b;

    .line 40
    .line 41
    const/high16 v2, 0x3f000000    # 0.5f

    .line 42
    .line 43
    invoke-virtual {v1, v2}, LY3/b;->setMaxAlpha(F)V

    .line 44
    .line 45
    .line 46
    iget-object v1, v0, Lcom/anagh/weather/WeatherActivity;->U:LY3/b;

    .line 47
    .line 48
    const/high16 v2, 0x41a00000    # 20.0f

    .line 49
    .line 50
    invoke-virtual {v1, v2}, LY3/b;->setMaxLength(F)V

    .line 51
    .line 52
    .line 53
    iget-object v0, v0, Lcom/anagh/weather/WeatherActivity;->U:LY3/b;

    .line 54
    .line 55
    const/16 v1, 0x14

    .line 56
    .line 57
    invoke-virtual {v0, v1}, LY3/b;->setMaxSpeed(I)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/weather/c;->l:Lcom/anagh/weather/WeatherActivity;

    .line 62
    .line 63
    iget-object v0, v0, Lcom/anagh/weather/WeatherActivity;->V:LZ3/b;

    .line 64
    .line 65
    iget v1, p0, Lcom/anagh/weather/c;->m:I

    .line 66
    .line 67
    invoke-virtual {v0, v1}, LZ3/b;->setSnowCount(I)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :pswitch_1
    iget-object v0, p0, Lcom/anagh/weather/c;->l:Lcom/anagh/weather/WeatherActivity;

    .line 72
    .line 73
    iget-object v1, v0, Lcom/anagh/weather/WeatherActivity;->T:LY3/b;

    .line 74
    .line 75
    iget v2, v0, Lcom/anagh/weather/WeatherActivity;->Y:I

    .line 76
    .line 77
    iget v0, v0, Lcom/anagh/weather/WeatherActivity;->Z:I

    .line 78
    .line 79
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    iget v3, p0, Lcom/anagh/weather/c;->m:I

    .line 83
    .line 84
    const/4 v4, 0x1

    .line 85
    if-ge v3, v4, :cond_1

    .line 86
    .line 87
    const/4 v3, 0x1

    .line 88
    :cond_1
    iput v3, v1, LY3/b;->o:I

    .line 89
    .line 90
    iput v2, v1, LY3/b;->m:I

    .line 91
    .line 92
    iput v0, v1, LY3/b;->n:I

    .line 93
    .line 94
    invoke-virtual {v1}, LY3/b;->a()V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    nop

    .line 99
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method
