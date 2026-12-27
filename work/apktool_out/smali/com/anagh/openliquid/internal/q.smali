.class public final synthetic Lcom/anagh/openliquid/internal/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:F

.field public final synthetic m:F

.field public final synthetic n:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;FFI)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/anagh/openliquid/internal/q;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/q;->n:Ljava/lang/Object;

    iput p2, p0, Lcom/anagh/openliquid/internal/q;->l:F

    iput p3, p0, Lcom/anagh/openliquid/internal/q;->m:F

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/q;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/q;->n:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lt3/c;

    .line 9
    .line 10
    iget-boolean v1, v0, Lt3/c;->k:Z

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    iget-object v1, v0, Lt3/c;->g:Landroid/animation/ValueAnimator;

    .line 15
    .line 16
    if-ne v1, p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    iget v1, p0, Lcom/anagh/openliquid/internal/q;->m:F

    .line 23
    .line 24
    mul-float p1, p1, v1

    .line 25
    .line 26
    iget v1, p0, Lcom/anagh/openliquid/internal/q;->l:F

    .line 27
    .line 28
    add-float/2addr p1, v1

    .line 29
    invoke-virtual {v0, p1}, Lt3/c;->c(F)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void

    .line 33
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/q;->n:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, Lcom/anagh/openliquid/internal/H0;

    .line 36
    .line 37
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/H0;->L:Z

    .line 38
    .line 39
    if-nez v1, :cond_1

    .line 40
    .line 41
    iget-object v1, v0, Lcom/anagh/openliquid/internal/H0;->H:Landroid/animation/ValueAnimator;

    .line 42
    .line 43
    if-ne v1, p1, :cond_1

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    iget v1, p0, Lcom/anagh/openliquid/internal/q;->m:F

    .line 50
    .line 51
    mul-float p1, p1, v1

    .line 52
    .line 53
    iget v1, p0, Lcom/anagh/openliquid/internal/q;->l:F

    .line 54
    .line 55
    add-float/2addr p1, v1

    .line 56
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/H0;->a(F)V

    .line 57
    .line 58
    .line 59
    :cond_1
    return-void

    .line 60
    :pswitch_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/q;->n:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;

    .line 63
    .line 64
    iget-object v1, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->R:Landroid/animation/ValueAnimator;

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

    .line 67
    .line 68
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->L:Z

    .line 69
    .line 70
    if-eqz v1, :cond_2

    .line 71
    .line 72
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    iget v1, p0, Lcom/anagh/openliquid/internal/q;->m:F

    .line 77
    .line 78
    mul-float p1, p1, v1

    .line 79
    .line 80
    iget v1, p0, Lcom/anagh/openliquid/internal/q;->l:F

    .line 81
    .line 82
    add-float/2addr p1, v1

    .line 83
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->g(F)V

    .line 84
    .line 85
    .line 86
    :cond_2
    return-void

    .line 87
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
