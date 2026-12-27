.class public final synthetic Lcom/anagh/openliquid/activity/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/activity/HiddenAppsActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/activity/HiddenAppsActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/activity/j;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/activity/j;->l:Lcom/anagh/openliquid/activity/HiddenAppsActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/j;->l:Lcom/anagh/openliquid/activity/HiddenAppsActivity;

    iget v1, p0, Lcom/anagh/openliquid/activity/j;->k:I

    packed-switch v1, :pswitch_data_0

    sget v1, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->d0:I

    invoke-virtual {v0}, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->L()V

    return-void

    :pswitch_0
    sget v1, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->d0:I

    invoke-virtual {v0}, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->M()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
