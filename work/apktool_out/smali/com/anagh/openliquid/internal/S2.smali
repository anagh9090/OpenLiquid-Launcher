.class public final synthetic Lcom/anagh/openliquid/internal/S2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/V2;

.field public final synthetic m:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/V2;Landroid/view/View;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/anagh/openliquid/internal/S2;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/S2;->l:Lcom/anagh/openliquid/internal/V2;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/S2;->m:Landroid/view/View;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 1

    .line 1
    iget p1, p0, Lcom/anagh/openliquid/internal/S2;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/anagh/openliquid/internal/S2;->l:Lcom/anagh/openliquid/internal/V2;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/S2;->m:Landroid/view/View;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/V2;->h(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/S2;->l:Lcom/anagh/openliquid/internal/V2;

    .line 15
    .line 16
    iget-object v0, p0, Lcom/anagh/openliquid/internal/S2;->m:Landroid/view/View;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/V2;->h(Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 24
    .line 25
    .line 26
    .line 27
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
