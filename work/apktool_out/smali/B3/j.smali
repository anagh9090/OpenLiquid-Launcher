.class public final synthetic LB3/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;I)V
    .locals 0

    .line 1
    iput p2, p0, LB3/j;->k:I

    iput-object p1, p0, LB3/j;->l:Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, LB3/j;->l:Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;

    .line 2
    .line 3
    iget v0, p0, LB3/j;->k:I

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget v0, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;->u0:I

    .line 9
    .line 10
    sget-object v0, LA3/e;->l:LA3/e;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, LA3/f;->setPanelState(LA3/e;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    iget-object v0, p1, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;->g0:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/widget/TextView;->length()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-lez v0, :cond_0

    .line 23
    .line 24
    iget-object p1, p1, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;->g0:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 25
    .line 26
    const-string v0, ""

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
