.class public final Lcom/anagh/openliquid/internal/M1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:I

.field public final synthetic m:I

.field public final synthetic n:Lcom/anagh/openliquid/internal/Launcher;

.field public final synthetic o:Landroid/view/ViewGroup;


# direct methods
.method public constructor <init>(IILandroid/appwidget/AppWidgetHostView;Lcom/anagh/openliquid/internal/Launcher;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lcom/anagh/openliquid/internal/M1;->k:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p4, p0, Lcom/anagh/openliquid/internal/M1;->n:Lcom/anagh/openliquid/internal/Launcher;

    iput p1, p0, Lcom/anagh/openliquid/internal/M1;->l:I

    iput-object p3, p0, Lcom/anagh/openliquid/internal/M1;->o:Landroid/view/ViewGroup;

    iput p2, p0, Lcom/anagh/openliquid/internal/M1;->m:I

    return-void
.end method

.method public constructor <init>(Lcom/anagh/openliquid/internal/Launcher;IILcom/anagh/openliquid/internal/CellLayout;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lcom/anagh/openliquid/internal/M1;->k:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/M1;->n:Lcom/anagh/openliquid/internal/Launcher;

    iput p2, p0, Lcom/anagh/openliquid/internal/M1;->l:I

    iput p3, p0, Lcom/anagh/openliquid/internal/M1;->m:I

    iput-object p4, p0, Lcom/anagh/openliquid/internal/M1;->o:Landroid/view/ViewGroup;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/M1;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lcom/anagh/openliquid/internal/M1;->l:I

    .line 7
    .line 8
    iget v1, p0, Lcom/anagh/openliquid/internal/M1;->m:I

    .line 9
    .line 10
    iget-object v2, p0, Lcom/anagh/openliquid/internal/M1;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 11
    .line 12
    invoke-virtual {v2, v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->completeTwoStageWidgetDrop(II)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/anagh/openliquid/internal/M1;->o:Landroid/view/ViewGroup;

    .line 16
    .line 17
    check-cast v0, Lcom/anagh/openliquid/internal/CellLayout;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/CellLayout;->setDropPending(Z)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_0
    iget-object v2, p0, Lcom/anagh/openliquid/internal/M1;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 25
    .line 26
    iget-object v0, v2, Lcom/anagh/openliquid/internal/Launcher;->mPendingAddInfo:Lcom/anagh/openliquid/internal/Q2;

    .line 27
    .line 28
    iget-wide v4, v0, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 29
    .line 30
    iget-wide v6, v0, Lcom/anagh/openliquid/internal/i1;->n:J

    .line 31
    .line 32
    iget-object v0, p0, Lcom/anagh/openliquid/internal/M1;->o:Landroid/view/ViewGroup;

    .line 33
    .line 34
    move-object v8, v0

    .line 35
    check-cast v8, Landroid/appwidget/AppWidgetHostView;

    .line 36
    .line 37
    const/4 v9, 0x0

    .line 38
    iget v3, p0, Lcom/anagh/openliquid/internal/M1;->l:I

    .line 39
    .line 40
    invoke-virtual/range {v2 .. v9}, Lcom/anagh/openliquid/internal/Launcher;->completeAddAppWidget(IJJLandroid/appwidget/AppWidgetHostView;Lcom/anagh/openliquid/internal/c2;)V

    .line 41
    .line 42
    .line 43
    iget v0, p0, Lcom/anagh/openliquid/internal/M1;->m:I

    .line 44
    .line 45
    if-eqz v0, :cond_0

    .line 46
    .line 47
    const/4 v0, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/4 v0, 0x0

    .line 50
    :goto_0
    const/16 v1, 0x12c

    .line 51
    .line 52
    const/4 v2, 0x0

    .line 53
    iget-object v3, p0, Lcom/anagh/openliquid/internal/M1;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 54
    .line 55
    invoke-virtual {v3, v0, v1, v2}, Lcom/anagh/openliquid/internal/Launcher;->exitSpringLoadedDragModeDelayed(ZILjava/lang/Runnable;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
.end method
