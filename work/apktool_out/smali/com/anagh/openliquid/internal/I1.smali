.class public final Lcom/anagh/openliquid/internal/I1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/util/ArrayList;

.field public final synthetic m:Ljava/util/ArrayList;

.field public final synthetic n:Lcom/anagh/openliquid/internal/compat/q;

.field public final synthetic o:Lcom/anagh/openliquid/internal/Launcher;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/Launcher;Ljava/util/ArrayList;Ljava/util/ArrayList;Lcom/anagh/openliquid/internal/compat/q;I)V
    .locals 0

    .line 1
    iput p5, p0, Lcom/anagh/openliquid/internal/I1;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/I1;->o:Lcom/anagh/openliquid/internal/Launcher;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/I1;->l:Ljava/util/ArrayList;

    iput-object p3, p0, Lcom/anagh/openliquid/internal/I1;->m:Ljava/util/ArrayList;

    iput-object p4, p0, Lcom/anagh/openliquid/internal/I1;->n:Lcom/anagh/openliquid/internal/compat/q;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/I1;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/I1;->m:Ljava/util/ArrayList;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/anagh/openliquid/internal/I1;->n:Lcom/anagh/openliquid/internal/compat/q;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/anagh/openliquid/internal/I1;->o:Lcom/anagh/openliquid/internal/Launcher;

    .line 11
    .line 12
    iget-object v3, p0, Lcom/anagh/openliquid/internal/I1;->l:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v2, v3, v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->bindShortcutsHidden(Ljava/util/ArrayList;Ljava/util/ArrayList;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/I1;->m:Ljava/util/ArrayList;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/anagh/openliquid/internal/I1;->n:Lcom/anagh/openliquid/internal/compat/q;

    .line 21
    .line 22
    iget-object v2, p0, Lcom/anagh/openliquid/internal/I1;->o:Lcom/anagh/openliquid/internal/Launcher;

    .line 23
    .line 24
    iget-object v3, p0, Lcom/anagh/openliquid/internal/I1;->l:Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-virtual {v2, v3, v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->bindShortcutsChanged(Ljava/util/ArrayList;Ljava/util/ArrayList;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 32
    .line 33
.end method
