.class public final LB3/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Lcom/anagh/openliquid/internal/c2;

.field public final synthetic l:LB3/i;


# direct methods
.method public constructor <init>(LB3/i;Lcom/anagh/openliquid/internal/c2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LB3/h;->l:LB3/i;

    .line 5
    .line 6
    iput-object p2, p0, LB3/h;->k:Lcom/anagh/openliquid/internal/c2;

    .line 7
    .line 8
    return-void
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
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
    .line 40
    .line 41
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
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, LB3/h;->l:LB3/i;

    .line 2
    .line 3
    :try_start_0
    iget v1, v0, LB3/i;->q:I

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    if-ne v1, v2, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v1, v0, LB3/i;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getAppWidgetHost()Lcom/anagh/openliquid/internal/V1;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v3, v0, LB3/i;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 16
    .line 17
    iget v4, v0, LB3/i;->q:I

    .line 18
    .line 19
    iget-object v5, p0, LB3/h;->k:Lcom/anagh/openliquid/internal/c2;

    .line 20
    .line 21
    invoke-virtual {v1, v3, v4, v5}, Lcom/anagh/openliquid/internal/V1;->b(Landroid/content/Context;ILcom/anagh/openliquid/internal/c2;)Landroid/appwidget/AppWidgetHostView;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v3, v0, LB3/i;->p:LB3/c;

    .line 26
    .line 27
    iput-object v1, v3, LB3/c;->E:Landroid/appwidget/AppWidgetHostView;

    .line 28
    .line 29
    iput v2, v0, LB3/i;->q:I

    .line 30
    .line 31
    const/4 v2, 0x4

    .line 32
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 33
    .line 34
    .line 35
    iget-object v2, v0, LB3/i;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 36
    .line 37
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    iget-object v3, v0, LB3/i;->p:LB3/c;

    .line 42
    .line 43
    const/4 v4, 0x0

    .line 44
    invoke-virtual {v2, v3, v4}, Lcom/anagh/openliquid/internal/Workspace;->M0(Lcom/anagh/openliquid/internal/i1;Z)[I

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    new-instance v3, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;

    .line 49
    .line 50
    aget v5, v2, v4

    .line 51
    .line 52
    const/4 v6, 0x1

    .line 53
    aget v2, v2, v6

    .line 54
    .line 55
    invoke-direct {v3, v5, v2}, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;-><init>(II)V

    .line 56
    .line 57
    .line 58
    iput v4, v3, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->c:I

    .line 59
    .line 60
    iput v4, v3, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->b:I

    .line 61
    .line 62
    iput-boolean v6, v3, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->d:Z

    .line 63
    .line 64
    invoke-virtual {v1, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 65
    .line 66
    .line 67
    iget-object v2, v0, LB3/i;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 68
    .line 69
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 74
    .line 75
    .line 76
    iget-object v1, v0, LB3/i;->o:Landroid/view/View;

    .line 77
    .line 78
    iget-object v0, v0, LB3/i;->p:LB3/c;

    .line 79
    .line 80
    invoke-virtual {v1, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :catchall_0
    move-exception v0

    .line 85
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    :goto_0
    return-void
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
