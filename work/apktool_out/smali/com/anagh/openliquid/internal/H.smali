.class public final Lcom/anagh/openliquid/internal/H;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# instance fields
.field public final synthetic k:I

.field public l:Z

.field public final synthetic m:Lcom/anagh/openliquid/internal/L;

.field public final synthetic n:Landroid/view/View;

.field public final synthetic o:Lcom/anagh/openliquid/internal/CellLayout;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/CellLayout;Lcom/anagh/openliquid/internal/L;Landroid/view/View;I)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/anagh/openliquid/internal/H;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/H;->o:Lcom/anagh/openliquid/internal/CellLayout;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/H;->m:Lcom/anagh/openliquid/internal/L;

    iput-object p3, p0, Lcom/anagh/openliquid/internal/H;->n:Landroid/view/View;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/H;->l:Z

    return-void
.end method


# virtual methods
.method public final onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    iget p1, p0, Lcom/anagh/openliquid/internal/H;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/H;->l:Z

    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    const/4 p1, 0x1

    .line 11
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/H;->l:Z

    .line 12
    .line 13
    return-void

    .line 14
    nop

    .line 15
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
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
    iget p1, p0, Lcom/anagh/openliquid/internal/H;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/H;->l:Z

    .line 7
    .line 8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/H;->m:Lcom/anagh/openliquid/internal/L;

    .line 9
    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    iput-boolean p1, v0, Lcom/anagh/openliquid/internal/L;->h:Z

    .line 14
    .line 15
    iget-object p1, p0, Lcom/anagh/openliquid/internal/H;->n:Landroid/view/View;

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/view/View;->requestLayout()V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/H;->o:Lcom/anagh/openliquid/internal/CellLayout;

    .line 21
    .line 22
    iget-object p1, p1, Lcom/anagh/openliquid/internal/CellLayout;->H:Ljava/util/HashMap;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :pswitch_0
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/H;->l:Z

    .line 29
    .line 30
    iget-object v0, p0, Lcom/anagh/openliquid/internal/H;->m:Lcom/anagh/openliquid/internal/L;

    .line 31
    .line 32
    if-nez p1, :cond_1

    .line 33
    .line 34
    const/4 p1, 0x1

    .line 35
    iput-boolean p1, v0, Lcom/anagh/openliquid/internal/L;->h:Z

    .line 36
    .line 37
    iget-object p1, p0, Lcom/anagh/openliquid/internal/H;->n:Landroid/view/View;

    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/view/View;->requestLayout()V

    .line 40
    .line 41
    .line 42
    :cond_1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/H;->o:Lcom/anagh/openliquid/internal/CellLayout;

    .line 43
    .line 44
    iget-object p1, p1, Lcom/anagh/openliquid/internal/CellLayout;->H:Ljava/util/HashMap;

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    nop

    .line 51
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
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
