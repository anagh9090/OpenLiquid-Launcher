.class public final synthetic Lcom/anagh/openliquid/internal/q1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/Launcher;

.field public final synthetic m:Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/Launcher;Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/anagh/openliquid/internal/q1;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/q1;->l:Lcom/anagh/openliquid/internal/Launcher;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/q1;->m:Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/q1;->m:Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/q1;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 4
    .line 5
    iget v2, p0, Lcom/anagh/openliquid/internal/q1;->k:I

    .line 6
    .line 7
    packed-switch v2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    sget-object v2, Lcom/anagh/openliquid/internal/Launcher;->USER_HAS_MIGRATED:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v1}, Landroid/app/Activity;->isFinishing()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    invoke-virtual {v1}, Landroid/app/Activity;->isDestroyed()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->clearFocus()V

    .line 26
    .line 27
    .line 28
    const/16 v1, 0x8

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 31
    .line 32
    .line 33
    sget-object v1, LA3/e;->l:LA3/e;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, LA3/f;->setPanelStateInternal(LA3/e;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, LA3/f;->q()V

    .line 39
    .line 40
    .line 41
    :cond_1
    :goto_0
    return-void

    .line 42
    :pswitch_0
    sget-object v2, Lcom/anagh/openliquid/internal/Launcher;->USER_HAS_MIGRATED:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v1}, Landroid/app/Activity;->isFinishing()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-nez v2, :cond_3

    .line 49
    .line 50
    invoke-virtual {v1}, Landroid/app/Activity;->isDestroyed()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_2

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_2
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->A()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    .line 61
    .line 62
    .line 63
    const/4 v1, 0x0

    .line 64
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 65
    .line 66
    .line 67
    sget-object v1, LA3/e;->k:LA3/e;

    .line 68
    .line 69
    invoke-virtual {v0, v1}, LA3/f;->setPanelState(LA3/e;)V

    .line 70
    .line 71
    .line 72
    :cond_3
    :goto_1
    return-void

    .line 73
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
