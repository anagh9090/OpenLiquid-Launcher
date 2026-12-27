.class public final Lcom/anagh/openliquid/internal/s2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/l2;

.field public final synthetic m:Ljava/util/ArrayList;

.field public final synthetic n:Lcom/anagh/openliquid/internal/u2;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/u2;Lcom/anagh/openliquid/internal/l2;Ljava/util/ArrayList;I)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/anagh/openliquid/internal/s2;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/s2;->n:Lcom/anagh/openliquid/internal/u2;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/s2;->l:Lcom/anagh/openliquid/internal/l2;

    iput-object p3, p0, Lcom/anagh/openliquid/internal/s2;->m:Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/s2;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/s2;->n:Lcom/anagh/openliquid/internal/u2;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/anagh/openliquid/internal/u2;->u:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/LauncherModel;->m()Lcom/anagh/openliquid/internal/l2;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/anagh/openliquid/internal/s2;->l:Lcom/anagh/openliquid/internal/l2;

    .line 15
    .line 16
    if-ne v1, v0, :cond_0

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lcom/anagh/openliquid/internal/s2;->m:Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-interface {v1, v0}, Lcom/anagh/openliquid/internal/l2;->bindAppInfosRemoved(Ljava/util/ArrayList;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void

    .line 26
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/s2;->n:Lcom/anagh/openliquid/internal/u2;

    .line 27
    .line 28
    iget-object v0, v0, Lcom/anagh/openliquid/internal/u2;->u:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/LauncherModel;->m()Lcom/anagh/openliquid/internal/l2;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v1, p0, Lcom/anagh/openliquid/internal/s2;->l:Lcom/anagh/openliquid/internal/l2;

    .line 35
    .line 36
    if-ne v1, v0, :cond_1

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    iget-object v0, p0, Lcom/anagh/openliquid/internal/s2;->m:Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-interface {v1, v0}, Lcom/anagh/openliquid/internal/l2;->bindWidgetsRestored(Ljava/util/ArrayList;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void

    .line 46
    :pswitch_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/s2;->n:Lcom/anagh/openliquid/internal/u2;

    .line 47
    .line 48
    iget-object v0, v0, Lcom/anagh/openliquid/internal/u2;->u:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/LauncherModel;->m()Lcom/anagh/openliquid/internal/l2;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iget-object v1, p0, Lcom/anagh/openliquid/internal/s2;->l:Lcom/anagh/openliquid/internal/l2;

    .line 55
    .line 56
    if-ne v1, v0, :cond_2

    .line 57
    .line 58
    if-eqz v0, :cond_2

    .line 59
    .line 60
    iget-object v0, p0, Lcom/anagh/openliquid/internal/s2;->m:Ljava/util/ArrayList;

    .line 61
    .line 62
    invoke-interface {v1, v0}, Lcom/anagh/openliquid/internal/l2;->bindAppsUpdated(Ljava/util/ArrayList;)V

    .line 63
    .line 64
    .line 65
    :cond_2
    return-void

    .line 66
    nop

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
