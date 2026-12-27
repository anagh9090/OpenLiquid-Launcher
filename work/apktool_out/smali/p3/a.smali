.class public final synthetic Lp3/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lp3/g;


# direct methods
.method public synthetic constructor <init>(Lp3/g;I)V
    .locals 0

    .line 1
    iput p2, p0, Lp3/a;->k:I

    iput-object p1, p0, Lp3/a;->l:Lp3/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget p1, p0, Lp3/a;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lp3/a;->l:Lp3/g;

    .line 7
    .line 8
    iget-object p1, p1, Lp3/g;->q:Lo3/d;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-boolean v0, p1, Lo3/d;->C:Z

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p1, Lo3/d;->q:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/CustomZoomButton;->setVisibility(I)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p1, Lo3/d;->p:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/CustomZoomButton;->setVisibility(I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Lo3/d;->G()V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void

    .line 31
    :pswitch_0
    iget-object p1, p0, Lp3/a;->l:Lp3/g;

    .line 32
    .line 33
    iget-object p1, p1, Lp3/g;->q:Lo3/d;

    .line 34
    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    iget-boolean v0, p1, Lo3/d;->C:Z

    .line 38
    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    iget-object v0, p1, Lo3/d;->q:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/CustomZoomButton;->setVisibility(I)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p1, Lo3/d;->p:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/CustomZoomButton;->setVisibility(I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, Lo3/d;->G()V

    .line 53
    .line 54
    .line 55
    :cond_1
    return-void

    .line 56
    nop

    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
