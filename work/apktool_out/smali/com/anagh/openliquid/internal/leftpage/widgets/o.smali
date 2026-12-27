.class public final synthetic Lcom/anagh/openliquid/internal/leftpage/widgets/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Lcom/anagh/openliquid/internal/leftpage/widgets/BatteryWidget;

.field public final synthetic l:J

.field public final synthetic m:Ljava/util/concurrent/atomic/AtomicLong;

.field public final synthetic n:Ljava/util/ArrayList;

.field public final synthetic o:Z


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/leftpage/widgets/BatteryWidget;JLjava/util/concurrent/atomic/AtomicLong;Ljava/util/ArrayList;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/o;->k:Lcom/anagh/openliquid/internal/leftpage/widgets/BatteryWidget;

    iput-wide p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/o;->l:J

    iput-object p4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/o;->m:Ljava/util/concurrent/atomic/AtomicLong;

    iput-object p5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/o;->n:Ljava/util/ArrayList;

    iput-boolean p6, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/o;->o:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    sget v0, Lcom/anagh/openliquid/internal/leftpage/widgets/BatteryWidget;->I1:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/o;->k:Lcom/anagh/openliquid/internal/leftpage/widgets/BatteryWidget;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/o;->m:Ljava/util/concurrent/atomic/AtomicLong;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 11
    .line 12
    .line 13
    move-result-wide v1

    .line 14
    iget-wide v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/o;->l:J

    .line 15
    .line 16
    cmp-long v5, v3, v1

    .line 17
    .line 18
    if-nez v5, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/o;->n:Ljava/util/ArrayList;

    .line 27
    .line 28
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/o;->o:Z

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/BatteryWidget;->J0(Ljava/util/ArrayList;Z)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method
