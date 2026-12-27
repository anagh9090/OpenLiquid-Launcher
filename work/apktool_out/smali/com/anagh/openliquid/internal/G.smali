.class public final Lcom/anagh/openliquid/internal/G;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/L;

.field public final synthetic m:I

.field public final synthetic n:I

.field public final synthetic o:I

.field public final synthetic p:I

.field public final synthetic q:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/L;IIIILandroid/view/View;I)V
    .locals 0

    .line 1
    iput p7, p0, Lcom/anagh/openliquid/internal/G;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/G;->l:Lcom/anagh/openliquid/internal/L;

    iput p2, p0, Lcom/anagh/openliquid/internal/G;->m:I

    iput p3, p0, Lcom/anagh/openliquid/internal/G;->n:I

    iput p4, p0, Lcom/anagh/openliquid/internal/G;->o:I

    iput p5, p0, Lcom/anagh/openliquid/internal/G;->p:I

    iput-object p6, p0, Lcom/anagh/openliquid/internal/G;->q:Landroid/view/View;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/G;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Ljava/lang/Float;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    const/high16 v0, 0x3f800000    # 1.0f

    .line 17
    .line 18
    sub-float/2addr v0, p1

    .line 19
    iget v1, p0, Lcom/anagh/openliquid/internal/G;->m:I

    .line 20
    .line 21
    int-to-float v1, v1

    .line 22
    mul-float v1, v1, v0

    .line 23
    .line 24
    iget v2, p0, Lcom/anagh/openliquid/internal/G;->n:I

    .line 25
    .line 26
    int-to-float v2, v2

    .line 27
    mul-float v2, v2, p1

    .line 28
    .line 29
    add-float/2addr v2, v1

    .line 30
    float-to-int v1, v2

    .line 31
    iget-object v2, p0, Lcom/anagh/openliquid/internal/G;->l:Lcom/anagh/openliquid/internal/L;

    .line 32
    .line 33
    iput v1, v2, Lcom/anagh/openliquid/internal/L;->k:I

    .line 34
    .line 35
    iget v1, p0, Lcom/anagh/openliquid/internal/G;->o:I

    .line 36
    .line 37
    int-to-float v1, v1

    .line 38
    mul-float v0, v0, v1

    .line 39
    .line 40
    iget v1, p0, Lcom/anagh/openliquid/internal/G;->p:I

    .line 41
    .line 42
    int-to-float v1, v1

    .line 43
    mul-float p1, p1, v1

    .line 44
    .line 45
    add-float/2addr p1, v0

    .line 46
    float-to-int p1, p1

    .line 47
    iput p1, v2, Lcom/anagh/openliquid/internal/L;->l:I

    .line 48
    .line 49
    iget-object p1, p0, Lcom/anagh/openliquid/internal/G;->q:Landroid/view/View;

    .line 50
    .line 51
    invoke-virtual {p1}, Landroid/view/View;->requestLayout()V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :pswitch_0
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Ljava/lang/Float;

    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    const/high16 v0, 0x3f800000    # 1.0f

    .line 66
    .line 67
    sub-float/2addr v0, p1

    .line 68
    iget v1, p0, Lcom/anagh/openliquid/internal/G;->m:I

    .line 69
    .line 70
    int-to-float v1, v1

    .line 71
    mul-float v1, v1, v0

    .line 72
    .line 73
    iget v2, p0, Lcom/anagh/openliquid/internal/G;->n:I

    .line 74
    .line 75
    int-to-float v2, v2

    .line 76
    mul-float v2, v2, p1

    .line 77
    .line 78
    add-float/2addr v2, v1

    .line 79
    float-to-int v1, v2

    .line 80
    iget-object v2, p0, Lcom/anagh/openliquid/internal/G;->l:Lcom/anagh/openliquid/internal/L;

    .line 81
    .line 82
    iput v1, v2, Lcom/anagh/openliquid/internal/L;->k:I

    .line 83
    .line 84
    iget v1, p0, Lcom/anagh/openliquid/internal/G;->o:I

    .line 85
    .line 86
    int-to-float v1, v1

    .line 87
    mul-float v0, v0, v1

    .line 88
    .line 89
    iget v1, p0, Lcom/anagh/openliquid/internal/G;->p:I

    .line 90
    .line 91
    int-to-float v1, v1

    .line 92
    mul-float p1, p1, v1

    .line 93
    .line 94
    add-float/2addr p1, v0

    .line 95
    float-to-int p1, p1

    .line 96
    iput p1, v2, Lcom/anagh/openliquid/internal/L;->l:I

    .line 97
    .line 98
    iget-object p1, p0, Lcom/anagh/openliquid/internal/G;->q:Landroid/view/View;

    .line 99
    .line 100
    invoke-virtual {p1}, Landroid/view/View;->requestLayout()V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    nop

    .line 105
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 106
    .line 107
    .line 108
.end method
