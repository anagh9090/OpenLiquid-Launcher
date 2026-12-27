.class public final LB/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LB/g;->k:I

    iput-object p2, p0, LB/g;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onPreDraw()Z
    .locals 4

    .line 1
    iget v0, p0, LB/g;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LB/g;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lt3/c;

    .line 9
    .line 10
    invoke-virtual {v0}, Lt3/c;->h()V

    .line 11
    .line 12
    .line 13
    iget-object v1, v0, Lt3/c;->F:Lt3/e;

    .line 14
    .line 15
    iget-boolean v2, v1, Lt3/e;->P0:Z

    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    iget-boolean v1, v0, Lt3/c;->l:Z

    .line 27
    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {v0}, Lt3/c;->d()V

    .line 32
    .line 33
    .line 34
    :cond_1
    :goto_0
    return v3

    .line 35
    :pswitch_0
    iget-object v0, p0, LB/g;->l:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v0, LH2/i;

    .line 38
    .line 39
    iget-object v1, v0, LH2/i;->s:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    .line 40
    .line 41
    invoke-virtual {v1}, Landroid/view/View;->getRotation()F

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    iget v2, v0, LH2/i;->o:F

    .line 46
    .line 47
    cmpl-float v2, v2, v1

    .line 48
    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    iput v1, v0, LH2/i;->o:F

    .line 52
    .line 53
    invoke-virtual {v0}, LH2/i;->p()V

    .line 54
    .line 55
    .line 56
    :cond_2
    const/4 v0, 0x1

    .line 57
    return v0

    .line 58
    :pswitch_1
    iget-object v0, p0, LB/g;->l:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v0, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 61
    .line 62
    const/4 v1, 0x0

    .line 63
    invoke-virtual {v0, v1}, Landroidx/coordinatorlayout/widget/CoordinatorLayout;->i(I)V

    .line 64
    .line 65
    .line 66
    const/4 v0, 0x1

    .line 67
    return v0

    .line 68
    nop

    .line 69
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
.end method
