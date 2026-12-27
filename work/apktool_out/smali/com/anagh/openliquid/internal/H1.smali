.class public final Lcom/anagh/openliquid/internal/H1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/util/ArrayList;

.field public final synthetic m:Lcom/anagh/openliquid/internal/Launcher;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/Launcher;Ljava/util/ArrayList;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/anagh/openliquid/internal/H1;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/H1;->m:Lcom/anagh/openliquid/internal/Launcher;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/H1;->l:Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/H1;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/H1;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/anagh/openliquid/internal/H1;->l:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->bindAppInfosRemoved(Ljava/util/ArrayList;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/H1;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/anagh/openliquid/internal/H1;->l:Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->bindWidgetsRestored(Ljava/util/ArrayList;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/H1;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/anagh/openliquid/internal/H1;->l:Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->bindAppsUpdated(Ljava/util/ArrayList;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 32
    .line 33
.end method
