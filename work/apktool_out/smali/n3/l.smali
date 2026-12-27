.class public final synthetic Ln3/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;I)V
    .locals 0

    .line 1
    iput p2, p0, Ln3/l;->k:I

    iput-object p1, p0, Ln3/l;->l:Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Ln3/l;->l:Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;

    .line 2
    .line 3
    iget v0, p0, Ln3/l;->k:I

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->H0:Landroid/view/animation/PathInterpolator;

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->D(I)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :pswitch_0
    sget-object v0, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->H0:Landroid/view/animation/PathInterpolator;

    .line 16
    .line 17
    const/4 v0, 0x3

    .line 18
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->D(I)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    sget-object v0, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->H0:Landroid/view/animation/PathInterpolator;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->D(I)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :pswitch_2
    sget-object v0, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->H0:Landroid/view/animation/PathInterpolator;

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->D(I)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 38
    .line 39
.end method
