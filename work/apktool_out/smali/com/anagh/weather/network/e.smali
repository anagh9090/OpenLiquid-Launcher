.class public final synthetic Lcom/anagh/weather/network/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/weather/network/j;

.field public final synthetic m:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/weather/network/j;Landroid/content/Context;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/anagh/weather/network/e;->k:I

    iput-object p1, p0, Lcom/anagh/weather/network/e;->l:Lcom/anagh/weather/network/j;

    iput-object p2, p0, Lcom/anagh/weather/network/e;->m:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/anagh/weather/network/e;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/weather/network/e;->l:Lcom/anagh/weather/network/j;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/anagh/weather/network/e;->m:Landroid/content/Context;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/anagh/weather/network/j;->i(Landroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/weather/network/e;->l:Lcom/anagh/weather/network/j;

    .line 15
    .line 16
    iget-object v1, v0, Lcom/anagh/weather/network/j;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v1, p0, Lcom/anagh/weather/network/e;->m:Landroid/content/Context;

    .line 26
    .line 27
    invoke-static {v1}, Lcom/anagh/weather/network/j;->d(Landroid/content/Context;)Landroid/location/Location;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const/4 v2, 0x0

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    invoke-virtual {v0, v1, v2}, Lcom/anagh/weather/network/j;->a(Landroid/location/Location;Lcom/anagh/weather/network/i;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    sget-object v1, Lcom/anagh/weather/network/i;->m:Lcom/anagh/weather/network/i;

    .line 39
    .line 40
    invoke-virtual {v0, v2, v1}, Lcom/anagh/weather/network/j;->a(Landroid/location/Location;Lcom/anagh/weather/network/i;)V

    .line 41
    .line 42
    .line 43
    :goto_0
    return-void

    .line 44
    :pswitch_1
    iget-object v0, p0, Lcom/anagh/weather/network/e;->l:Lcom/anagh/weather/network/j;

    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    sget-object v1, Lt4/f;->b:Lf4/e;

    .line 50
    .line 51
    new-instance v2, Lcom/anagh/weather/network/e;

    .line 52
    .line 53
    iget-object v3, p0, Lcom/anagh/weather/network/e;->m:Landroid/content/Context;

    .line 54
    .line 55
    const/4 v4, 0x2

    .line 56
    invoke-direct {v2, v0, v3, v4}, Lcom/anagh/weather/network/e;-><init>(Lcom/anagh/weather/network/j;Landroid/content/Context;I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1, v2}, Lf4/e;->b(Ljava/lang/Runnable;)Lh4/b;

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :pswitch_2
    iget-object v0, p0, Lcom/anagh/weather/network/e;->l:Lcom/anagh/weather/network/j;

    .line 64
    .line 65
    iget-object v1, p0, Lcom/anagh/weather/network/e;->m:Landroid/content/Context;

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Lcom/anagh/weather/network/j;->c(Landroid/content/Context;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
