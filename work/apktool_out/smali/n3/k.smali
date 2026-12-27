.class public final synthetic Ln3/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;I)V
    .locals 0

    .line 1
    iput p2, p0, Ln3/k;->k:I

    iput-object p1, p0, Ln3/k;->l:Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, Ln3/k;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ln3/k;->l:Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->V:Lcom/anagh/openliquid/internal/Launcher;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->closeCustomizeColorAppStyle()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void

    .line 16
    :pswitch_0
    const/4 v0, 0x0

    .line 17
    iget-object v1, p0, Ln3/k;->l:Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;

    .line 18
    .line 19
    iput-boolean v0, v1, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->D0:Z

    .line 20
    .line 21
    iget v0, v1, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->w0:I

    .line 22
    .line 23
    iget v2, v1, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->x0:I

    .line 24
    .line 25
    iget v3, v1, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->y0:I

    .line 26
    .line 27
    const/4 v4, 0x2

    .line 28
    invoke-static {v4, v0, v2, v3}, Lw3/M;->S(IIII)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->J()V

    .line 32
    .line 33
    .line 34
    iget-object v0, v1, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->V:Lcom/anagh/openliquid/internal/Launcher;

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->applyIconStyleToVisibleScreen()V

    .line 39
    .line 40
    .line 41
    :cond_1
    iget-object v0, v1, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->F0:Lm3/k;

    .line 42
    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    iget-object v0, v1, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->b0:Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;

    .line 46
    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    iget-object v0, v1, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->F0:Lm3/k;

    .line 56
    .line 57
    const-wide/16 v1, 0x40

    .line 58
    .line 59
    invoke-virtual {v0, v1, v2}, Lm3/k;->d(J)V

    .line 60
    .line 61
    .line 62
    :cond_2
    return-void

    .line 63
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
