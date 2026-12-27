.class public final Lcom/anagh/openliquid/internal/ioslauncher/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/f;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 5
    .line 6
    return-void
    .line 7
    .line 8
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
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/f;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 2
    .line 3
    :try_start_0
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->P0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_4

    .line 8
    .line 9
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->H0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-boolean v1, v1, Lcom/anagh/openliquid/internal/Hotseat;->X0:Z

    .line 24
    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget-object v3, v1, Lcom/anagh/openliquid/internal/Hotseat;->g1:Landroid/animation/ValueAnimator;

    .line 32
    .line 33
    if-eqz v3, :cond_0

    .line 34
    .line 35
    invoke-virtual {v3}, Landroid/animation/ValueAnimator;->cancel()V

    .line 36
    .line 37
    .line 38
    iput-object v2, v1, Lcom/anagh/openliquid/internal/Hotseat;->g1:Landroid/animation/ValueAnimator;

    .line 39
    .line 40
    :cond_0
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Hotseat;->k0()V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception v0

    .line 45
    goto :goto_2

    .line 46
    :cond_1
    :goto_0
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->getAllShortcutAndWidgetContainers()Ljava/util/ArrayList;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    const/4 v3, 0x0

    .line 59
    :cond_2
    :goto_1
    if-ge v3, v1, :cond_4

    .line 60
    .line 61
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    add-int/lit8 v3, v3, 0x1

    .line 66
    .line 67
    check-cast v4, Lcom/anagh/openliquid/internal/V2;

    .line 68
    .line 69
    if-eqz v4, :cond_2

    .line 70
    .line 71
    iget-boolean v5, v4, Lcom/anagh/openliquid/internal/V2;->w:Z

    .line 72
    .line 73
    if-eqz v5, :cond_2

    .line 74
    .line 75
    iget-object v5, v4, Lcom/anagh/openliquid/internal/V2;->A:Landroid/animation/ValueAnimator;

    .line 76
    .line 77
    if-eqz v5, :cond_3

    .line 78
    .line 79
    invoke-virtual {v5}, Landroid/animation/ValueAnimator;->cancel()V

    .line 80
    .line 81
    .line 82
    iput-object v2, v4, Lcom/anagh/openliquid/internal/V2;->A:Landroid/animation/ValueAnimator;

    .line 83
    .line 84
    :cond_3
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/V2;->d()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    :cond_4
    return-void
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
