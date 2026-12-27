.class public final synthetic Lcom/anagh/openliquid/internal/leftpage/widgets/n0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;

.field public final synthetic m:Landroid/view/View$OnLongClickListener;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;Landroid/view/View$OnLongClickListener;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/n0;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/n0;->l:Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/n0;->m:Landroid/view/View$OnLongClickListener;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onLongClick(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/n0;->m:Landroid/view/View$OnLongClickListener;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/n0;->l:Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;

    .line 4
    .line 5
    iget v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/n0;->k:I

    .line 6
    .line 7
    packed-switch v1, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    sget v1, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->t1:I

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-interface {p1, v0}, Landroid/view/View$OnLongClickListener;->onLongClick(Landroid/view/View;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    :pswitch_0
    sget v1, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->t1:I

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    invoke-interface {p1, v0}, Landroid/view/View$OnLongClickListener;->onLongClick(Landroid/view/View;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
