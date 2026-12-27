.class public final synthetic Lcom/anagh/openliquid/internal/leftpage/widgets/o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/o0;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/o0;->l:Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/o0;->l:Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;

    .line 2
    .line 3
    iget v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/o0;->k:I

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget v0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->t1:I

    .line 9
    .line 10
    invoke-virtual {p1}, LD3/d;->q0()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->r1:Landroid/view/View$OnClickListener;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-interface {v0, p1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void

    .line 24
    :pswitch_0
    sget v0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->t1:I

    .line 25
    .line 26
    invoke-virtual {p1}, LD3/d;->q0()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    iget-object v0, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->r1:Landroid/view/View$OnClickListener;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-interface {v0, p1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void

    .line 40
    nop

    .line 41
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 42
    .line 43
    .line 44
    .line 45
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
