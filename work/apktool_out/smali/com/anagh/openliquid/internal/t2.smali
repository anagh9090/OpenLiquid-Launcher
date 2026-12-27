.class public final Lcom/anagh/openliquid/internal/t2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/l2;

.field public final synthetic m:Lcom/anagh/openliquid/internal/u2;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/u2;Lcom/anagh/openliquid/internal/l2;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/anagh/openliquid/internal/t2;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/t2;->m:Lcom/anagh/openliquid/internal/u2;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/t2;->l:Lcom/anagh/openliquid/internal/l2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/t2;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/t2;->m:Lcom/anagh/openliquid/internal/u2;

    .line 7
    .line 8
    iget-object v1, v0, Lcom/anagh/openliquid/internal/u2;->u:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/LauncherModel;->m()Lcom/anagh/openliquid/internal/l2;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v2, p0, Lcom/anagh/openliquid/internal/t2;->l:Lcom/anagh/openliquid/internal/l2;

    .line 15
    .line 16
    if-ne v2, v1, :cond_0

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    iget-object v0, v0, Lcom/anagh/openliquid/internal/u2;->u:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 21
    .line 22
    iget-object v0, v0, Lcom/anagh/openliquid/internal/LauncherModel;->v:LB1/n;

    .line 23
    .line 24
    iget-object v0, v0, LB1/n;->l:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-interface {v2, v0}, Lcom/anagh/openliquid/internal/l2;->onAllAppsChanged(Ljava/util/ArrayList;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void

    .line 32
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/t2;->m:Lcom/anagh/openliquid/internal/u2;

    .line 33
    .line 34
    iget-object v0, v0, Lcom/anagh/openliquid/internal/u2;->u:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/LauncherModel;->m()Lcom/anagh/openliquid/internal/l2;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget-object v1, p0, Lcom/anagh/openliquid/internal/t2;->l:Lcom/anagh/openliquid/internal/l2;

    .line 41
    .line 42
    if-ne v1, v0, :cond_1

    .line 43
    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    invoke-interface {v1}, Lcom/anagh/openliquid/internal/l2;->notifyWidgetProvidersChanged()V

    .line 47
    .line 48
    .line 49
    :cond_1
    return-void

    .line 50
    nop

    .line 51
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
.end method
