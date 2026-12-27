.class public final synthetic Lcom/anagh/openliquid/activity/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Landroidx/appcompat/app/h;


# direct methods
.method public synthetic constructor <init>(Landroidx/appcompat/app/h;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/activity/d;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/activity/d;->l:Landroidx/appcompat/app/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/activity/d;->l:Landroidx/appcompat/app/h;

    .line 2
    .line 3
    iget v0, p0, Lcom/anagh/openliquid/activity/d;->k:I

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget v0, Lcom/anagh/openliquid/activity/LabelChangeActivity;->O:I

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/app/Dialog;->cancel()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    sget v0, Lcom/anagh/openliquid/activity/IconChangeActivity;->W:I

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/app/Dialog;->cancel()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_1
    sget v0, Lcom/anagh/openliquid/activity/AppsLibraryCategoryActivity;->Q:I

    .line 21
    .line 22
    invoke-virtual {p1}, Landroidx/appcompat/app/h;->dismiss()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    nop

    .line 27
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
