.class public final synthetic Lcom/anagh/openliquid/internal/ioslauncher/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Z

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ZI)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/anagh/openliquid/internal/ioslauncher/h;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/h;->m:Ljava/lang/Object;

    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/ioslauncher/h;->l:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/h;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/h;->m:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 9
    .line 10
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/ioslauncher/h;->l:Z

    .line 11
    .line 12
    iget-boolean v2, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->N:Z

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    if-eqz v1, :cond_1

    .line 18
    .line 19
    const-wide/16 v1, 0x1c2

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const-wide/16 v1, 0xbb8

    .line 23
    .line 24
    :goto_0
    new-instance v3, Lcom/anagh/openliquid/themestudio/k;

    .line 25
    .line 26
    const/4 v4, 0x6

    .line 27
    invoke-direct {v3, v0, v4}, Lcom/anagh/openliquid/themestudio/k;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;I)V

    .line 28
    .line 29
    .line 30
    iput-object v3, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->T:Lcom/anagh/openliquid/themestudio/k;

    .line 31
    .line 32
    iget-object v0, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->H:Landroid/os/Handler;

    .line 33
    .line 34
    invoke-virtual {v0, v3, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 35
    .line 36
    .line 37
    :goto_1
    return-void

    .line 38
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/h;->m:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, Lcom/anagh/openliquid/internal/ioslauncher/i;

    .line 41
    .line 42
    iget-object v0, v0, Lcom/anagh/openliquid/internal/ioslauncher/i;->k:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    .line 43
    .line 44
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-nez v1, :cond_4

    .line 49
    .line 50
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_4

    .line 55
    .line 56
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->A0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Lw3/d0;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    if-nez v1, :cond_2

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_2
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/ioslauncher/h;->l:Z

    .line 64
    .line 65
    if-eqz v1, :cond_3

    .line 66
    .line 67
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->A0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Lw3/d0;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v1}, Lw3/d0;->b()Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_4

    .line 76
    .line 77
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->A0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Lw3/d0;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v0}, Lw3/d0;->a()V

    .line 82
    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_3
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->A0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Lw3/d0;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v1}, Lw3/d0;->b()Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-nez v1, :cond_4

    .line 94
    .line 95
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->A0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)Lw3/d0;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {v0}, Lw3/d0;->c()V

    .line 100
    .line 101
    .line 102
    :cond_4
    :goto_2
    return-void

    .line 103
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 104
    .line 105
    .line 106
    .line 107
.end method
