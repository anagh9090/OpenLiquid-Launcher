.class public final synthetic Lcom/anagh/openliquid/internal/leftpage/widgets/P;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:[Ljava/lang/String;

.field public final synthetic m:Lcom/anagh/openliquid/internal/leftpage/widgets/O;


# direct methods
.method public synthetic constructor <init>([Ljava/lang/String;Lcom/anagh/openliquid/internal/leftpage/widgets/O;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/P;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/P;->l:[Ljava/lang/String;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/P;->m:Lcom/anagh/openliquid/internal/leftpage/widgets/O;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/P;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/P;->l:[Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    const-string v1, "checklist"

    .line 10
    .line 11
    aput-object v1, p1, v0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/P;->m:Lcom/anagh/openliquid/internal/leftpage/widgets/O;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/leftpage/widgets/O;->run()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/P;->l:[Ljava/lang/String;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    const-string v1, "note"

    .line 23
    .line 24
    aput-object v1, p1, v0

    .line 25
    .line 26
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/P;->m:Lcom/anagh/openliquid/internal/leftpage/widgets/O;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/leftpage/widgets/O;->run()V

    .line 29
    .line 30
    .line 31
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
