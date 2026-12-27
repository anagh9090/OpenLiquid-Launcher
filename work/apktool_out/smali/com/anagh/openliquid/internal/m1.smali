.class public final synthetic Lcom/anagh/openliquid/internal/m1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/Launcher;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/Launcher;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/internal/m1;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/m1;->l:Lcom/anagh/openliquid/internal/Launcher;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/m1;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/m1;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/anagh/openliquid/internal/Launcher;->q(Lcom/anagh/openliquid/internal/Launcher;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/m1;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/anagh/openliquid/internal/Launcher;->b(Lcom/anagh/openliquid/internal/Launcher;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/m1;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 19
    .line 20
    invoke-static {v0}, Lcom/anagh/openliquid/internal/Launcher;->r(Lcom/anagh/openliquid/internal/Launcher;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/m1;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 25
    .line 26
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/Launcher;->autoRearrange:Z

    .line 27
    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->rearrangeApps(Z)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void

    .line 35
    :pswitch_3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/m1;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 36
    .line 37
    iget-object v0, v0, Lcom/anagh/openliquid/internal/Launcher;->mWorkspace:Lcom/anagh/openliquid/internal/Workspace;

    .line 38
    .line 39
    iget v1, v0, Lcom/anagh/openliquid/internal/Workspace;->C0:I

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->A1()Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-nez v2, :cond_1

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/O2;->setCurrentPage(I)V

    .line 48
    .line 49
    .line 50
    :cond_1
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    .line 57
    .line 58
    .line 59
    :cond_2
    return-void

    .line 60
    nop

    .line 61
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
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
.end method
