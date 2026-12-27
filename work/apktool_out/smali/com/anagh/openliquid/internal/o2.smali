.class public final Lcom/anagh/openliquid/internal/o2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/l2;

.field public final synthetic m:Ljava/util/ArrayList;

.field public final synthetic n:Lcom/anagh/openliquid/internal/r2;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/r2;Lcom/anagh/openliquid/internal/l2;Ljava/util/ArrayList;I)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/anagh/openliquid/internal/o2;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/o2;->n:Lcom/anagh/openliquid/internal/r2;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/o2;->l:Lcom/anagh/openliquid/internal/l2;

    iput-object p3, p0, Lcom/anagh/openliquid/internal/o2;->m:Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/o2;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/o2;->n:Lcom/anagh/openliquid/internal/r2;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/anagh/openliquid/internal/o2;->l:Lcom/anagh/openliquid/internal/l2;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/r2;->n(Lcom/anagh/openliquid/internal/l2;)Lcom/anagh/openliquid/internal/l2;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, Lcom/anagh/openliquid/internal/o2;->m:Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-interface {v0, v1}, Lcom/anagh/openliquid/internal/l2;->bindScreens(Ljava/util/ArrayList;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void

    .line 22
    :pswitch_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/anagh/openliquid/internal/o2;->n:Lcom/anagh/openliquid/internal/r2;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/anagh/openliquid/internal/o2;->l:Lcom/anagh/openliquid/internal/l2;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/r2;->n(Lcom/anagh/openliquid/internal/l2;)Lcom/anagh/openliquid/internal/l2;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget-object v1, p0, Lcom/anagh/openliquid/internal/o2;->m:Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-interface {v0, v1}, Lcom/anagh/openliquid/internal/l2;->bindAllApplications(Ljava/util/ArrayList;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    return-void

    .line 41
    :pswitch_1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/anagh/openliquid/internal/o2;->n:Lcom/anagh/openliquid/internal/r2;

    .line 45
    .line 46
    iget-object v1, p0, Lcom/anagh/openliquid/internal/o2;->l:Lcom/anagh/openliquid/internal/l2;

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/r2;->n(Lcom/anagh/openliquid/internal/l2;)Lcom/anagh/openliquid/internal/l2;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    iget-object v1, p0, Lcom/anagh/openliquid/internal/o2;->m:Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-interface {v0, v1}, Lcom/anagh/openliquid/internal/l2;->bindAllApplications(Ljava/util/ArrayList;)V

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
