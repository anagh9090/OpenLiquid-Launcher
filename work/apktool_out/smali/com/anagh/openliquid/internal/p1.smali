.class public final synthetic Lcom/anagh/openliquid/internal/p1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Landroid/view/KeyEvent$Callback;


# direct methods
.method public synthetic constructor <init>(Landroid/view/KeyEvent$Callback;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/internal/p1;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/p1;->l:Landroid/view/KeyEvent$Callback;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/p1;->l:Landroid/view/KeyEvent$Callback;

    .line 2
    .line 3
    iget v1, p0, Lcom/anagh/openliquid/internal/p1;->k:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lcom/anagh/openliquid/internal/a2;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    :try_start_0
    invoke-virtual {v0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    instance-of v1, p1, Lcom/anagh/openliquid/internal/b2;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    move-object v1, p1

    .line 22
    check-cast v1, Lcom/anagh/openliquid/internal/b2;

    .line 23
    .line 24
    invoke-static {p1}, Lcom/anagh/openliquid/internal/Launcher;->getAppInfoFlags(Ljava/lang/Object;)Landroid/util/Pair;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    iget p1, v1, Lcom/anagh/openliquid/internal/i1;->l:I

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    if-eq p1, v2, :cond_0

    .line 34
    .line 35
    const/4 v2, 0x4

    .line 36
    if-eq p1, v2, :cond_0

    .line 37
    .line 38
    const/4 v2, 0x5

    .line 39
    if-ne p1, v2, :cond_1

    .line 40
    .line 41
    :cond_0
    iget-object p1, v0, Lcom/anagh/openliquid/internal/a2;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 42
    .line 43
    invoke-static {p1, v1, v0}, Lcom/anagh/openliquid/internal/DeleteDropTarget;->A(Lcom/anagh/openliquid/internal/Launcher;Lcom/anagh/openliquid/internal/i1;Landroid/view/View;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception p1

    .line 48
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    :cond_1
    :goto_0
    return-void

    .line 52
    :pswitch_0
    sget-object p1, Lcom/anagh/openliquid/internal/Launcher;->USER_HAS_MIGRATED:Ljava/lang/String;

    .line 53
    .line 54
    check-cast v0, Lcom/anagh/openliquid/internal/Launcher;

    .line 55
    .line 56
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->cancelShakingAnimation()V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :pswitch_1
    check-cast v0, Lcom/anagh/openliquid/internal/Launcher;

    .line 61
    .line 62
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Launcher;->mWorkspace:Lcom/anagh/openliquid/internal/Workspace;

    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/Launcher;->onClickAddWidgetButton(Landroid/view/View;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :pswitch_2
    check-cast v0, Lcom/anagh/openliquid/internal/Launcher;

    .line 72
    .line 73
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Launcher;->mWorkspace:Lcom/anagh/openliquid/internal/Workspace;

    .line 74
    .line 75
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/Launcher;->onClickSettingsButton(Landroid/view/View;)V

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :pswitch_3
    check-cast v0, Lcom/anagh/openliquid/internal/Launcher;

    .line 83
    .line 84
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Launcher;->mWorkspace:Lcom/anagh/openliquid/internal/Workspace;

    .line 85
    .line 86
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/Launcher;->onClickAddWidgetButton(Landroid/view/View;)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :pswitch_4
    check-cast v0, Lcom/anagh/openliquid/internal/Launcher;

    .line 94
    .line 95
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Launcher;->mWorkspace:Lcom/anagh/openliquid/internal/Workspace;

    .line 96
    .line 97
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/Launcher;->startWallpaperPicker(Landroid/view/View;)Z

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    nop

    .line 105
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 106
    .line 107
    .line 108
.end method
