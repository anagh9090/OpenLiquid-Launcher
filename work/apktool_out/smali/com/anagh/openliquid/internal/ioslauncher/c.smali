.class public final synthetic Lcom/anagh/openliquid/internal/ioslauncher/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/internal/ioslauncher/c;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/ioslauncher/c;->l:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/c;->k:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/c;->l:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->i0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/c;->l:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->q0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/c;->l:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->k0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ioslauncher/c;->l:Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;

    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;->o0(Lcom/anagh/openliquid/internal/ioslauncher/IOSLauncher;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
