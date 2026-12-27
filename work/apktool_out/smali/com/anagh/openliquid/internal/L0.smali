.class public final Lcom/anagh/openliquid/internal/L0;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/M0;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/M0;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/internal/L0;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/L0;->l:Lcom/anagh/openliquid/internal/M0;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/L0;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/animation/AnimatorListenerAdapter;->onAnimationEnd(Landroid/animation/Animator;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/L0;->l:Lcom/anagh/openliquid/internal/M0;

    .line 11
    .line 12
    :try_start_0
    iget-object v0, p1, Lcom/anagh/openliquid/internal/M0;->e:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v0, v0, Lcom/anagh/openliquid/internal/FolderIcon;->W0:Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/BubbleTextView;->getIconView()Lcom/anagh/openliquid/internal/util/CustomIconView;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/CustomIconView;->setVisibility(I)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    :goto_0
    iget-object v0, p1, Lcom/anagh/openliquid/internal/M0;->c:Lcom/anagh/openliquid/internal/CellLayout;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    iget-object v1, v0, Lcom/anagh/openliquid/internal/CellLayout;->A:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 42
    .line 43
    .line 44
    iget-object v0, p1, Lcom/anagh/openliquid/internal/M0;->c:Lcom/anagh/openliquid/internal/CellLayout;

    .line 45
    .line 46
    iget v1, p1, Lcom/anagh/openliquid/internal/M0;->a:I

    .line 47
    .line 48
    iget v2, p1, Lcom/anagh/openliquid/internal/M0;->b:I

    .line 49
    .line 50
    iget-object v0, v0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 51
    .line 52
    invoke-virtual {v0, v1, v2}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iget-object p1, p1, Lcom/anagh/openliquid/internal/M0;->c:Lcom/anagh/openliquid/internal/CellLayout;

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/V2;->q(Landroid/view/View;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    .line 64
    .line 65
    goto :goto_2

    .line 66
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    :cond_1
    :goto_2
    return-void

    .line 70
    nop

    .line 71
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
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

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/L0;->k:I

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
    iget-object p1, p0, Lcom/anagh/openliquid/internal/L0;->l:Lcom/anagh/openliquid/internal/M0;

    .line 11
    .line 12
    iget-object v0, p1, Lcom/anagh/openliquid/internal/M0;->e:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v0, v0, Lcom/anagh/openliquid/internal/FolderIcon;->W0:Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/BubbleTextView;->getIconView()Lcom/anagh/openliquid/internal/util/CustomIconView;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const/4 v1, 0x4

    .line 23
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/CustomIconView;->setVisibility(I)V

    .line 24
    .line 25
    .line 26
    :cond_0
    iget-object v0, p1, Lcom/anagh/openliquid/internal/M0;->c:Lcom/anagh/openliquid/internal/CellLayout;

    .line 27
    .line 28
    if-eqz v0, :cond_3

    .line 29
    .line 30
    iget v1, p1, Lcom/anagh/openliquid/internal/M0;->a:I

    .line 31
    .line 32
    iget v2, p1, Lcom/anagh/openliquid/internal/M0;->b:I

    .line 33
    .line 34
    iget-object v0, v0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 35
    .line 36
    invoke-virtual {v0, v1, v2}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget-object p1, p1, Lcom/anagh/openliquid/internal/M0;->c:Lcom/anagh/openliquid/internal/CellLayout;

    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    instance-of v1, v0, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 50
    .line 51
    const/16 v2, 0x8

    .line 52
    .line 53
    const/4 v3, 0x1

    .line 54
    if-eqz v1, :cond_1

    .line 55
    .line 56
    move-object v1, v0

    .line 57
    check-cast v1, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 58
    .line 59
    iget-object v1, v1, Lcom/anagh/openliquid/internal/BubbleTextView;->i1:Lcom/anagh/openliquid/internal/util/DeleteCircleView;

    .line 60
    .line 61
    invoke-virtual {v1, v2, v3}, Lcom/anagh/openliquid/internal/util/DeleteCircleView;->b(IZ)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    instance-of v1, v0, Lcom/anagh/openliquid/internal/a2;

    .line 66
    .line 67
    if-eqz v1, :cond_2

    .line 68
    .line 69
    move-object v1, v0

    .line 70
    check-cast v1, Lcom/anagh/openliquid/internal/a2;

    .line 71
    .line 72
    iget-object v1, v1, Lcom/anagh/openliquid/internal/a2;->r:Lcom/anagh/openliquid/internal/util/DeleteCircleView;

    .line 73
    .line 74
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    if-eqz v1, :cond_2

    .line 78
    .line 79
    invoke-virtual {v1, v2, v3}, Lcom/anagh/openliquid/internal/util/DeleteCircleView;->b(IZ)V

    .line 80
    .line 81
    .line 82
    :cond_2
    :goto_0
    iget-object v1, p1, Lcom/anagh/openliquid/internal/V2;->x:Ljava/util/HashMap;

    .line 83
    .line 84
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    check-cast v1, Landroid/animation/ValueAnimator;

    .line 89
    .line 90
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->end()V

    .line 91
    .line 92
    .line 93
    iget-object p1, p1, Lcom/anagh/openliquid/internal/V2;->y:Ljava/util/HashMap;

    .line 94
    .line 95
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    check-cast p1, Landroid/animation/ValueAnimator;

    .line 100
    .line 101
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 102
    .line 103
    .line 104
    :cond_3
    return-void

    .line 105
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 106
    .line 107
    .line 108
.end method
