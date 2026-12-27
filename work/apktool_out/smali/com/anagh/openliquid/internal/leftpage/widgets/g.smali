.class public final synthetic Lcom/anagh/openliquid/internal/leftpage/widgets/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/g;->k:I

    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/g;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onLongClick(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/g;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/g;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lp3/g;

    .line 9
    .line 10
    iget-object p1, p1, Lp3/g;->q:Lo3/d;

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-boolean v0, p1, Lo3/d;->C:Z

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p1, Lo3/d;->q:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/CustomZoomButton;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p1, Lo3/d;->p:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/CustomZoomButton;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Lo3/d;->G()V

    .line 30
    .line 31
    .line 32
    :cond_0
    const/4 p1, 0x1

    .line 33
    return p1

    .line 34
    :pswitch_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/g;->l:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p1, Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 37
    .line 38
    iget-object p1, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->n:Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;

    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/view/View;->performLongClick()Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    return p1

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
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
