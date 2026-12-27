.class public final Lcom/anagh/openliquid/internal/F;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/BubbleTextView;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/BubbleTextView;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/internal/F;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/F;->l:Lcom/anagh/openliquid/internal/BubbleTextView;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAnimationCancel(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget p1, p0, Lcom/anagh/openliquid/internal/F;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/anagh/openliquid/internal/F;->l:Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-static {p1, v0}, Lcom/anagh/openliquid/internal/BubbleTextView;->i0(Lcom/anagh/openliquid/internal/BubbleTextView;Z)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :pswitch_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/F;->l:Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-static {p1, v0}, Lcom/anagh/openliquid/internal/BubbleTextView;->i0(Lcom/anagh/openliquid/internal/BubbleTextView;Z)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    nop

    .line 21
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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

.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget p1, p0, Lcom/anagh/openliquid/internal/F;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/anagh/openliquid/internal/F;->l:Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-static {p1, v0}, Lcom/anagh/openliquid/internal/BubbleTextView;->i0(Lcom/anagh/openliquid/internal/BubbleTextView;Z)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :pswitch_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/F;->l:Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-static {p1, v0}, Lcom/anagh/openliquid/internal/BubbleTextView;->i0(Lcom/anagh/openliquid/internal/BubbleTextView;Z)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    nop

    .line 21
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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

.method public final onAnimationStart(Landroid/animation/Animator;)V
    .locals 6

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/F;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/animation/AnimatorListenerAdapter;->onAnimationStart(Landroid/animation/Animator;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/anagh/openliquid/internal/F;->l:Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-static {p1, v0}, Lcom/anagh/openliquid/internal/BubbleTextView;->i0(Lcom/anagh/openliquid/internal/BubbleTextView;Z)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/F;->l:Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    iput-boolean v1, v0, Lcom/anagh/openliquid/internal/BubbleTextView;->n1:Z

    .line 20
    .line 21
    invoke-static {v0, v1}, Lcom/anagh/openliquid/internal/BubbleTextView;->i0(Lcom/anagh/openliquid/internal/BubbleTextView;Z)V

    .line 22
    .line 23
    .line 24
    iget-object v1, v0, Lcom/anagh/openliquid/internal/BubbleTextView;->g1:Lcom/anagh/openliquid/internal/util/CustomIconView;

    .line 25
    .line 26
    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    int-to-float v2, v2

    .line 37
    iget v3, v0, Lcom/anagh/openliquid/internal/BubbleTextView;->W0:I

    .line 38
    .line 39
    int-to-float v4, v3

    .line 40
    const/high16 v5, 0x40000000    # 2.0f

    .line 41
    .line 42
    div-float/2addr v4, v5

    .line 43
    add-float/2addr v4, v2

    .line 44
    invoke-virtual {v0, v4}, Landroid/view/View;->setPivotX(F)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    int-to-float v1, v1

    .line 52
    int-to-float v2, v3

    .line 53
    div-float/2addr v2, v5

    .line 54
    add-float/2addr v2, v1

    .line 55
    invoke-virtual {v0, v2}, Landroid/view/View;->setPivotY(F)V

    .line 56
    .line 57
    .line 58
    invoke-super {p0, p1}, Landroid/animation/AnimatorListenerAdapter;->onAnimationStart(Landroid/animation/Animator;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    nop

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
    .line 108
.end method
