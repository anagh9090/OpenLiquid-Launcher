.class public final synthetic Lw3/S;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Landroid/view/View;I)V
    .locals 0

    .line 1
    iput p3, p0, Lw3/S;->k:I

    iput-object p1, p0, Lw3/S;->l:Ljava/lang/Object;

    iput-object p2, p0, Lw3/S;->m:Landroid/view/View;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 2

    .line 1
    iget p1, p0, Lw3/S;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lw3/S;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, LI0/j;

    .line 9
    .line 10
    iget-object p1, p1, LI0/j;->l:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p1, Landroidx/appcompat/app/C;

    .line 13
    .line 14
    iget-object p1, p1, Landroidx/appcompat/app/C;->l:Landroidx/appcompat/widget/ActionBarContainer;

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Landroid/view/View;

    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_0
    iget-object p1, p0, Lw3/S;->l:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p1, Lw3/W;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lw3/S;->m:Landroid/view/View;

    .line 34
    .line 35
    check-cast v0, Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 36
    .line 37
    invoke-virtual {v0}, Landroid/view/View;->getAlpha()F

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    iget-boolean v1, p1, Lw3/W;->n:Z

    .line 42
    .line 43
    if-eqz v1, :cond_0

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Lw3/W;->g(F)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    iget-object p1, p1, Lw3/W;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 50
    .line 51
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/Launcher;->showFolderBlurBackground(F)V

    .line 52
    .line 53
    .line 54
    :goto_0
    return-void

    .line 55
    :pswitch_1
    iget-object p1, p0, Lw3/S;->l:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p1, Lw3/W;

    .line 58
    .line 59
    iget-boolean v0, p1, Lw3/W;->n:Z

    .line 60
    .line 61
    iget-object v1, p0, Lw3/S;->m:Landroid/view/View;

    .line 62
    .line 63
    check-cast v1, Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 64
    .line 65
    if-eqz v0, :cond_1

    .line 66
    .line 67
    invoke-virtual {v1}, Landroid/view/View;->getAlpha()F

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    invoke-virtual {p1, v0}, Lw3/W;->g(F)V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_1
    iget-object p1, p1, Lw3/W;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 76
    .line 77
    invoke-virtual {v1}, Landroid/view/View;->getAlpha()F

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/Launcher;->showFolderBlurBackground(F)V

    .line 82
    .line 83
    .line 84
    :goto_1
    return-void

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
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
