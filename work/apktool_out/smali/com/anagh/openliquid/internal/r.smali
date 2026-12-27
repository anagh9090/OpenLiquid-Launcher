.class public final synthetic Lcom/anagh/openliquid/internal/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:F

.field public final synthetic m:Landroid/widget/FrameLayout;


# direct methods
.method public synthetic constructor <init>(Landroid/widget/FrameLayout;FI)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/anagh/openliquid/internal/r;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/r;->m:Landroid/widget/FrameLayout;

    iput p2, p0, Lcom/anagh/openliquid/internal/r;->l:F

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/r;->l:F

    .line 2
    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    .line 5
    iget-object v2, p0, Lcom/anagh/openliquid/internal/r;->m:Landroid/widget/FrameLayout;

    .line 6
    .line 7
    iget v3, p0, Lcom/anagh/openliquid/internal/r;->k:I

    .line 8
    .line 9
    packed-switch v3, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    sget-object v3, Lcom/anagh/openliquid/internal/Hotseat;->i1:Landroid/view/animation/PathInterpolator;

    .line 13
    .line 14
    check-cast v2, Lcom/anagh/openliquid/internal/Hotseat;

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Ljava/lang/Float;

    .line 24
    .line 25
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    sub-float v3, v1, v3

    .line 30
    .line 31
    mul-float v3, v3, v0

    .line 32
    .line 33
    invoke-virtual {v2, v3}, Lcom/anagh/openliquid/internal/Hotseat;->setTranslationY(F)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    const v0, 0x3feccccd    # 1.85f

    .line 41
    .line 42
    .line 43
    mul-float p1, p1, v0

    .line 44
    .line 45
    invoke-static {v1, p1}, Ljava/lang/Math;->min(FF)F

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    mul-float v0, p1, p1

    .line 50
    .line 51
    const/high16 v1, 0x40000000    # 2.0f

    .line 52
    .line 53
    mul-float p1, p1, v1

    .line 54
    .line 55
    const/high16 v1, 0x40400000    # 3.0f

    .line 56
    .line 57
    sub-float/2addr v1, p1

    .line 58
    mul-float v1, v1, v0

    .line 59
    .line 60
    invoke-virtual {v2, v1}, Landroid/view/View;->setAlpha(F)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :pswitch_0
    check-cast v2, Lcom/anagh/openliquid/internal/BlurScreenLayout;

    .line 65
    .line 66
    iget-object v3, v2, Lcom/anagh/openliquid/internal/BlurScreenLayout;->R:Landroid/animation/ValueAnimator;

    .line 67
    .line 68
    if-ne v3, p1, :cond_0

    .line 69
    .line 70
    iget-boolean v3, v2, Lcom/anagh/openliquid/internal/BlurScreenLayout;->L:Z

    .line 71
    .line 72
    if-eqz v3, :cond_0

    .line 73
    .line 74
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    sub-float/2addr v1, p1

    .line 79
    mul-float v1, v1, v0

    .line 80
    .line 81
    invoke-virtual {v2, v1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->g(F)V

    .line 82
    .line 83
    .line 84
    :cond_0
    return-void

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
    .line 108
.end method
