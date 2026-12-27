.class public final synthetic Lcom/anagh/openliquid/internal/e0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/DragLayer;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/DragLayer;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/internal/e0;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/e0;->l:Lcom/anagh/openliquid/internal/DragLayer;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/e0;->k:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lcom/anagh/openliquid/internal/e0;->l:Lcom/anagh/openliquid/internal/DragLayer;

    invoke-static {v0}, Lcom/anagh/openliquid/internal/DragLayer;->a(Lcom/anagh/openliquid/internal/DragLayer;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/e0;->l:Lcom/anagh/openliquid/internal/DragLayer;

    invoke-static {v0}, Lcom/anagh/openliquid/internal/DragLayer;->b(Lcom/anagh/openliquid/internal/DragLayer;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
