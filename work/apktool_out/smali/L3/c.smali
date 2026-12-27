.class public final synthetic LL3/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/searchview/SearchViewLayout;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/searchview/SearchViewLayout;I)V
    .locals 0

    .line 1
    iput p2, p0, LL3/c;->k:I

    iput-object p1, p0, LL3/c;->l:Lcom/anagh/openliquid/searchview/SearchViewLayout;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget v2, p0, LL3/c;->k:I

    .line 4
    .line 5
    packed-switch v2, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, LL3/c;->l:Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 9
    .line 10
    sget v3, Lcom/anagh/openliquid/searchview/SearchViewLayout;->U:I

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-boolean v3, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    iget-object v3, v2, Lcom/anagh/openliquid/searchview/SearchViewLayout;->s:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 20
    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 24
    .line 25
    .line 26
    :cond_0
    invoke-virtual {v2, v1}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->N(Z)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, v0}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->M(Z)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_0
    sget v2, Lcom/anagh/openliquid/searchview/SearchViewLayout;->U:I

    .line 34
    .line 35
    iget-object v2, p0, LL3/c;->l:Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 36
    .line 37
    invoke-virtual {v2, v1}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->N(Z)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2, v0}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->M(Z)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :pswitch_1
    iget-object v2, p0, LL3/c;->l:Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 45
    .line 46
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    sget-boolean v3, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 50
    .line 51
    if-eqz v3, :cond_1

    .line 52
    .line 53
    iget-object v3, v2, Lcom/anagh/openliquid/searchview/SearchViewLayout;->s:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 54
    .line 55
    if-eqz v3, :cond_1

    .line 56
    .line 57
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 58
    .line 59
    .line 60
    :cond_1
    invoke-virtual {v2, v1}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->N(Z)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2, v0}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->M(Z)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
