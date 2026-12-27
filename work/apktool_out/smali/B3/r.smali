.class public final LB3/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA3/d;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/view/ViewGroup;


# direct methods
.method public synthetic constructor <init>(Landroid/view/ViewGroup;I)V
    .locals 0

    .line 1
    iput p2, p0, LB3/r;->a:I

    iput-object p1, p0, LB3/r;->b:Landroid/view/ViewGroup;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(LA3/e;)V
    .locals 1

    .line 1
    iget v0, p0, LB3/r;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object v0, LA3/e;->l:LA3/e;

    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, LB3/r;->b:Landroid/view/ViewGroup;

    .line 11
    .line 12
    check-cast p1, Lo3/d;

    .line 13
    .line 14
    invoke-virtual {p1}, Lo3/d;->x()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void

    .line 18
    :pswitch_0
    sget-object v0, LA3/e;->l:LA3/e;

    .line 19
    .line 20
    if-ne p1, v0, :cond_1

    .line 21
    .line 22
    iget-object p1, p0, LB3/r;->b:Landroid/view/ViewGroup;

    .line 23
    .line 24
    check-cast p1, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;->w()V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final b(F)V
    .locals 2

    .line 1
    iget v0, p0, LB3/r;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LB3/r;->b:Landroid/view/ViewGroup;

    .line 7
    .line 8
    check-cast v0, Lo3/d;

    .line 9
    .line 10
    iget-object v0, v0, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, LA3/f;->getDragView()Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    const v1, 0x3d4ccccd    # 0.05f

    .line 21
    .line 22
    .line 23
    mul-float p1, p1, v1

    .line 24
    .line 25
    const/high16 v1, 0x3f800000    # 1.0f

    .line 26
    .line 27
    sub-float/2addr v1, p1

    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->setScaleX(F)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/view/View;->setScaleY(F)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void

    .line 35
    :pswitch_0
    iget-object v0, p0, LB3/r;->b:Landroid/view/ViewGroup;

    .line 36
    .line 37
    check-cast v0, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;

    .line 38
    .line 39
    invoke-virtual {v0}, LA3/f;->getDragView()Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    const v1, 0x3d4ccccd    # 0.05f

    .line 46
    .line 47
    .line 48
    mul-float p1, p1, v1

    .line 49
    .line 50
    const/high16 v1, 0x3f800000    # 1.0f

    .line 51
    .line 52
    sub-float/2addr v1, p1

    .line 53
    invoke-virtual {v0, v1}, Landroid/view/View;->setScaleX(F)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v1}, Landroid/view/View;->setScaleY(F)V

    .line 57
    .line 58
    .line 59
    :cond_1
    return-void

    .line 60
    nop

    .line 61
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 62
    .line 63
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
