.class public Lcom/anagh/openliquid/internal/leftpage/widgets/ClockWidget;
.super LD3/y;
.source "SourceFile"


# instance fields
.field public final P0:Landroid/content/Context;

.field public final Q0:Landroid/view/View;

.field public final R0:Lcom/anagh/openliquid/internal/widget/view/TimeView;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 10
    invoke-direct {p0, p1, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/ClockWidget;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 11
    invoke-direct {p0, p1, p2, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/ClockWidget;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 2
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/ClockWidget;->P0:Landroid/content/Context;

    .line 3
    move-object p2, p1

    check-cast p2, Lcom/anagh/openliquid/internal/Launcher;

    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    move-result-object p2

    iget p2, p2, Lcom/anagh/openliquid/internal/b0;->E:I

    int-to-double p2, p2

    const-wide v0, 0x3fe5c28f5c28f5c3L    # 0.68

    mul-double p2, p2, v0

    double-to-int p2, p2

    .line 4
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p3

    const v0, 0x7f0d0048

    const/4 v1, 0x1

    invoke-virtual {p3, v0, p0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p3

    iput-object p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/ClockWidget;->Q0:Landroid/view/View;

    const v0, 0x7f0a042b

    .line 5
    invoke-virtual {p3, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Lcom/anagh/openliquid/internal/widget/view/TimeView;

    iput-object p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/ClockWidget;->R0:Lcom/anagh/openliquid/internal/widget/view/TimeView;

    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    const p3, 0x7f070084

    invoke-virtual {p1, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p1

    .line 7
    invoke-virtual {p0, p1, p1, p1, p1}, Landroid/view/View;->setPadding(IIII)V

    .line 8
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/ClockWidget;->R0:Lcom/anagh/openliquid/internal/widget/view/TimeView;

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, Landroid/widget/FrameLayout$LayoutParams;

    .line 9
    invoke-virtual {p1, p2, p2, p2, p2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    return-void
.end method


# virtual methods
.method public final j0(Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/ClockWidget;->R0:Lcom/anagh/openliquid/internal/widget/view/TimeView;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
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

.method public final onAttachedToWindow()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0a0221

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/ClockWidget;->P0:Landroid/content/Context;

    .line 12
    .line 13
    check-cast v1, Lcom/anagh/openliquid/internal/Launcher;

    .line 14
    .line 15
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iget v1, v1, Lcom/anagh/openliquid/internal/b0;->C:I

    .line 20
    .line 21
    neg-int v1, v1

    .line 22
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/ClockWidget;->P0:Landroid/content/Context;

    .line 23
    .line 24
    check-cast v2, Lcom/anagh/openliquid/internal/Launcher;

    .line 25
    .line 26
    iget-boolean v2, v2, Lcom/anagh/openliquid/internal/Launcher;->isRTL:Z

    .line 27
    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    neg-int v2, v1

    .line 31
    int-to-float v2, v2

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    int-to-float v2, v1

    .line 34
    :goto_0
    invoke-virtual {v0, v2}, Landroid/view/View;->setTranslationX(F)V

    .line 35
    .line 36
    .line 37
    int-to-float v1, v1

    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 39
    .line 40
    .line 41
    return-void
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

.method public setTranslationX(F)V
    .locals 0

    return-void
.end method
