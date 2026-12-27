.class public final synthetic Lcom/anagh/openliquid/themestudio/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Z

.field public final synthetic m:Landroid/view/KeyEvent$Callback;

.field public final synthetic n:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroid/view/KeyEvent$Callback;Ljava/lang/Object;ZI)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/anagh/openliquid/themestudio/n;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/themestudio/n;->m:Landroid/view/KeyEvent$Callback;

    iput-object p2, p0, Lcom/anagh/openliquid/themestudio/n;->n:Ljava/lang/Object;

    iput-boolean p3, p0, Lcom/anagh/openliquid/themestudio/n;->l:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/themestudio/n;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/n;->m:Landroid/view/KeyEvent$Callback;

    .line 7
    .line 8
    check-cast v0, Ln3/j;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iput-object v1, v0, Ln3/j;->n1:Lcom/anagh/openliquid/themestudio/n;

    .line 12
    .line 13
    iget-boolean v1, v0, Ln3/j;->P0:Z

    .line 14
    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    iget-boolean v1, v0, Ln3/j;->w1:Z

    .line 24
    .line 25
    if-nez v1, :cond_2

    .line 26
    .line 27
    iget-object v1, v0, Ln3/j;->h1:Landroid/animation/ValueAnimator;

    .line 28
    .line 29
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/n;->n:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v2, Landroid/animation/ValueAnimator;

    .line 32
    .line 33
    if-eq v1, v2, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-boolean v1, p0, Lcom/anagh/openliquid/themestudio/n;->l:Z

    .line 37
    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-virtual {v0, v1, v1, v1}, Ln3/j;->l0(FFF)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 45
    .line 46
    .line 47
    :cond_1
    invoke-virtual {v2}, Landroid/animation/ValueAnimator;->start()V

    .line 48
    .line 49
    .line 50
    :cond_2
    :goto_0
    return-void

    .line 51
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/n;->m:Landroid/view/KeyEvent$Callback;

    .line 52
    .line 53
    check-cast v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 54
    .line 55
    iget-object v1, p0, Lcom/anagh/openliquid/themestudio/n;->n:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v1, Landroid/content/Context;

    .line 58
    .line 59
    iget-boolean v2, p0, Lcom/anagh/openliquid/themestudio/n;->l:Z

    .line 60
    .line 61
    iget-boolean v0, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->N:Z

    .line 62
    .line 63
    if-eqz v0, :cond_3

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_3
    if-eqz v2, :cond_4

    .line 67
    .line 68
    const v0, 0x7f120219

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_4
    const v0, 0x7f120218

    .line 73
    .line 74
    .line 75
    :goto_1
    const/4 v2, 0x0

    .line 76
    invoke-static {v1, v0, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 81
    .line 82
    .line 83
    :goto_2
    return-void

    .line 84
    nop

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
.end method
