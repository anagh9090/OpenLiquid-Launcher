.class public final LH2/c;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# instance fields
.field public final synthetic k:I

.field public l:Z

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LH2/c;->k:I

    iput-object p2, p0, LH2/c;->m:Ljava/lang/Object;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    const/4 p1, 0x0

    iput-boolean p1, p0, LH2/c;->l:Z

    return-void
.end method

.method public constructor <init>(LH2/i;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LH2/c;->k:I

    .line 2
    iput-object p1, p0, LH2/c;->m:Ljava/lang/Object;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAnimationCancel(Landroid/animation/Animator;)V
    .locals 2

    .line 1
    iget v0, p0, LH2/c;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, LH2/c;->l:Z

    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, LH2/c;->l:Z

    .line 12
    .line 13
    iget-object v0, p0, LH2/c;->m:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;

    .line 16
    .line 17
    iget-object v1, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->R:Landroid/animation/ValueAnimator;

    .line 18
    .line 19
    if-ne v1, p1, :cond_0

    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    iput-object p1, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->R:Landroid/animation/ValueAnimator;

    .line 23
    .line 24
    :cond_0
    return-void

    .line 25
    :pswitch_1
    const/4 p1, 0x1

    .line 26
    iput-boolean p1, p0, LH2/c;->l:Z

    .line 27
    .line 28
    return-void

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
    .locals 3

    .line 1
    iget v0, p0, LH2/c;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean p1, p0, LH2/c;->l:Z

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iput-boolean v0, p0, LH2/c;->l:Z

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object p1, p0, LH2/c;->m:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p1, Lr0/i;

    .line 17
    .line 18
    iget-object v1, p1, Lr0/i;->J:Landroid/animation/ValueAnimator;

    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/lang/Float;

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const/4 v2, 0x0

    .line 31
    cmpl-float v1, v1, v2

    .line 32
    .line 33
    if-nez v1, :cond_1

    .line 34
    .line 35
    iput v0, p1, Lr0/i;->K:I

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Lr0/i;->l(I)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const/4 v0, 0x2

    .line 42
    iput v0, p1, Lr0/i;->K:I

    .line 43
    .line 44
    iget-object p1, p1, Lr0/i;->C:Landroidx/recyclerview/widget/RecyclerView;

    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 47
    .line 48
    .line 49
    :goto_0
    return-void

    .line 50
    :pswitch_0
    iget-object v0, p0, LH2/c;->m:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;

    .line 53
    .line 54
    iget-object v1, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->R:Landroid/animation/ValueAnimator;

    .line 55
    .line 56
    if-ne v1, p1, :cond_2

    .line 57
    .line 58
    const/4 p1, 0x0

    .line 59
    iput-object p1, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->R:Landroid/animation/ValueAnimator;

    .line 60
    .line 61
    :cond_2
    iget-boolean p1, p0, LH2/c;->l:Z

    .line 62
    .line 63
    if-nez p1, :cond_3

    .line 64
    .line 65
    iget-boolean p1, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->L:Z

    .line 66
    .line 67
    if-eqz p1, :cond_3

    .line 68
    .line 69
    const/high16 p1, 0x3f800000    # 1.0f

    .line 70
    .line 71
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->g(F)V

    .line 72
    .line 73
    .line 74
    :cond_3
    return-void

    .line 75
    :pswitch_1
    iget-object p1, p0, LH2/c;->m:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast p1, LH2/i;

    .line 78
    .line 79
    const/4 v0, 0x0

    .line 80
    iput v0, p1, LH2/i;->r:I

    .line 81
    .line 82
    const/4 v1, 0x0

    .line 83
    iput-object v1, p1, LH2/i;->l:Landroid/animation/Animator;

    .line 84
    .line 85
    iget-boolean v1, p0, LH2/c;->l:Z

    .line 86
    .line 87
    if-nez v1, :cond_4

    .line 88
    .line 89
    const/4 v1, 0x4

    .line 90
    iget-object p1, p1, LH2/i;->s:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    .line 91
    .line 92
    invoke-virtual {p1, v1, v0}, LI2/G;->a(IZ)V

    .line 93
    .line 94
    .line 95
    :cond_4
    return-void

    .line 96
    nop

    .line 97
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 3

    .line 1
    iget v0, p0, LH2/c;->k:I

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
    return-void

    .line 10
    :pswitch_0
    iget-object v0, p0, LH2/c;->m:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, LH2/i;

    .line 13
    .line 14
    iget-object v1, v0, LH2/i;->s:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-virtual {v1, v2, v2}, LI2/G;->a(IZ)V

    .line 18
    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    iput v1, v0, LH2/i;->r:I

    .line 22
    .line 23
    iput-object p1, v0, LH2/i;->l:Landroid/animation/Animator;

    .line 24
    .line 25
    iput-boolean v2, p0, LH2/c;->l:Z

    .line 26
    .line 27
    return-void

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
