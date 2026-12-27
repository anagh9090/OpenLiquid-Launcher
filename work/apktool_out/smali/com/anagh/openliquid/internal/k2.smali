.class public final Lcom/anagh/openliquid/internal/k2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/l2;

.field public final synthetic m:Ljava/util/ArrayList;

.field public final synthetic n:Lcom/anagh/openliquid/internal/LauncherModel;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/LauncherModel;Lcom/anagh/openliquid/internal/l2;Ljava/util/ArrayList;I)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/anagh/openliquid/internal/k2;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/k2;->n:Lcom/anagh/openliquid/internal/LauncherModel;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/k2;->l:Lcom/anagh/openliquid/internal/l2;

    iput-object p3, p0, Lcom/anagh/openliquid/internal/k2;->m:Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/k2;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/anagh/openliquid/internal/d;

    .line 7
    .line 8
    const/16 v1, 0x8

    .line 9
    .line 10
    invoke-direct {v0, v1, p0}, Lcom/anagh/openliquid/internal/d;-><init>(ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lcom/anagh/openliquid/internal/k2;->n:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/LauncherModel;->z(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/k2;->n:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/LauncherModel;->m()Lcom/anagh/openliquid/internal/l2;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    iget-object v1, p0, Lcom/anagh/openliquid/internal/k2;->l:Lcom/anagh/openliquid/internal/l2;

    .line 28
    .line 29
    if-ne v1, v0, :cond_0

    .line 30
    .line 31
    iget-object v1, p0, Lcom/anagh/openliquid/internal/k2;->m:Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-interface {v0, v1}, Lcom/anagh/openliquid/internal/l2;->bindAppsUpdated(Ljava/util/ArrayList;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void

    .line 37
    :pswitch_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/k2;->n:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/LauncherModel;->m()Lcom/anagh/openliquid/internal/l2;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    iget-object v1, p0, Lcom/anagh/openliquid/internal/k2;->l:Lcom/anagh/openliquid/internal/l2;

    .line 46
    .line 47
    if-ne v1, v0, :cond_1

    .line 48
    .line 49
    iget-object v1, p0, Lcom/anagh/openliquid/internal/k2;->m:Ljava/util/ArrayList;

    .line 50
    .line 51
    invoke-interface {v0, v1}, Lcom/anagh/openliquid/internal/l2;->bindAppsUpdated(Ljava/util/ArrayList;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    return-void

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
