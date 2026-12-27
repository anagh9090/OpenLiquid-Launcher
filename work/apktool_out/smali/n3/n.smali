.class public final synthetic Ln3/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic k:Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;

.field public final synthetic l:I

.field public final synthetic m:I

.field public final synthetic n:F

.field public final synthetic o:F

.field public final synthetic p:F

.field public final synthetic q:F


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;IIFFFF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln3/n;->k:Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;

    iput p2, p0, Ln3/n;->l:I

    iput p3, p0, Ln3/n;->m:I

    iput p4, p0, Ln3/n;->n:F

    iput p5, p0, Ln3/n;->o:F

    iput p6, p0, Ln3/n;->p:F

    iput p7, p0, Ln3/n;->q:F

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->H0:Landroid/view/animation/PathInterpolator;

    .line 2
    .line 3
    iget-object v0, p0, Ln3/n;->k:Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Ljava/lang/Float;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iget v1, p0, Ln3/n;->l:I

    .line 19
    .line 20
    int-to-float v2, v1

    .line 21
    iget v3, p0, Ln3/n;->m:I

    .line 22
    .line 23
    sub-int/2addr v3, v1

    .line 24
    int-to-float v1, v3

    .line 25
    mul-float v1, v1, p1

    .line 26
    .line 27
    add-float/2addr v1, v2

    .line 28
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    iget-object v2, v0, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->b0:Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;

    .line 33
    .line 34
    invoke-virtual {v2, v1}, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->setExtraRevealHeightPx(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, LA3/f;->getCurrentSlideOffset()F

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->H(F)V

    .line 42
    .line 43
    .line 44
    iget-object v1, v0, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->h0:Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;

    .line 45
    .line 46
    if-eqz v1, :cond_0

    .line 47
    .line 48
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_0

    .line 53
    .line 54
    iget-object v1, v0, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->h0:Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;

    .line 55
    .line 56
    iget v2, p0, Ln3/n;->o:F

    .line 57
    .line 58
    iget v3, p0, Ln3/n;->n:F

    .line 59
    .line 60
    sub-float/2addr v2, v3

    .line 61
    mul-float v2, v2, p1

    .line 62
    .line 63
    add-float/2addr v2, v3

    .line 64
    invoke-virtual {v1, v2}, Landroid/view/View;->setAlpha(F)V

    .line 65
    .line 66
    .line 67
    :cond_0
    iget-object v1, v0, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->i0:Lcom/anagh/openliquid/customui/ColorSeekBar;

    .line 68
    .line 69
    if-eqz v1, :cond_1

    .line 70
    .line 71
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-nez v1, :cond_1

    .line 76
    .line 77
    iget-object v0, v0, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->i0:Lcom/anagh/openliquid/customui/ColorSeekBar;

    .line 78
    .line 79
    iget v1, p0, Ln3/n;->q:F

    .line 80
    .line 81
    iget v2, p0, Ln3/n;->p:F

    .line 82
    .line 83
    sub-float/2addr v1, v2

    .line 84
    mul-float v1, v1, p1

    .line 85
    .line 86
    add-float/2addr v1, v2

    .line 87
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 88
    .line 89
    .line 90
    :cond_1
    return-void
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
