.class public final synthetic Lcom/anagh/openliquid/internal/X1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/a2;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/a2;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/internal/X1;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/X1;->l:Lcom/anagh/openliquid/internal/a2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/X1;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X1;->l:Lcom/anagh/openliquid/internal/a2;

    .line 7
    .line 8
    iget-object v1, v0, Lcom/anagh/openliquid/internal/a2;->r:Lcom/anagh/openliquid/internal/util/DeleteCircleView;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x1

    .line 12
    invoke-virtual {v1, v2, v3}, Lcom/anagh/openliquid/internal/util/DeleteCircleView;->b(IZ)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->bringChildToFront(Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X1;->l:Lcom/anagh/openliquid/internal/a2;

    .line 20
    .line 21
    iget-object v1, v0, Lcom/anagh/openliquid/internal/a2;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 22
    .line 23
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Launcher;->mDeviceProfile:Lcom/anagh/openliquid/internal/b0;

    .line 24
    .line 25
    iget v2, v2, Lcom/anagh/openliquid/internal/b0;->C:I

    .line 26
    .line 27
    neg-int v2, v2

    .line 28
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    .line 29
    .line 30
    iget-object v4, v1, Lcom/anagh/openliquid/internal/Launcher;->mDeviceProfile:Lcom/anagh/openliquid/internal/b0;

    .line 31
    .line 32
    iget v4, v4, Lcom/anagh/openliquid/internal/b0;->B:I

    .line 33
    .line 34
    const v5, 0x800033

    .line 35
    .line 36
    .line 37
    invoke-direct {v3, v4, v4, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    .line 38
    .line 39
    .line 40
    iget-boolean v1, v1, Lcom/anagh/openliquid/internal/Launcher;->isRTL:Z

    .line 41
    .line 42
    if-eqz v1, :cond_0

    .line 43
    .line 44
    neg-int v1, v2

    .line 45
    int-to-float v1, v1

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    int-to-float v1, v2

    .line 48
    :goto_0
    iget-object v4, v0, Lcom/anagh/openliquid/internal/a2;->r:Lcom/anagh/openliquid/internal/util/DeleteCircleView;

    .line 49
    .line 50
    invoke-virtual {v4, v1}, Landroid/view/View;->setTranslationX(F)V

    .line 51
    .line 52
    .line 53
    int-to-float v1, v2

    .line 54
    invoke-virtual {v4, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    if-eq v1, v0, :cond_2

    .line 62
    .line 63
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    instance-of v2, v1, Landroid/view/ViewGroup;

    .line 68
    .line 69
    if-eqz v2, :cond_1

    .line 70
    .line 71
    check-cast v1, Landroid/view/ViewGroup;

    .line 72
    .line 73
    invoke-virtual {v1, v4}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 74
    .line 75
    .line 76
    :cond_1
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    invoke-virtual {v0, v4, v1, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_2
    invoke-virtual {v4, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 85
    .line 86
    .line 87
    :goto_1
    const/4 v1, 0x0

    .line 88
    invoke-virtual {v4, v1, v1}, Landroid/view/View;->measure(II)V

    .line 89
    .line 90
    .line 91
    new-instance v1, Lcom/anagh/openliquid/internal/p1;

    .line 92
    .line 93
    const/4 v2, 0x5

    .line 94
    invoke-direct {v1, v0, v2}, Lcom/anagh/openliquid/internal/p1;-><init>(Landroid/view/KeyEvent$Callback;I)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v4, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method
