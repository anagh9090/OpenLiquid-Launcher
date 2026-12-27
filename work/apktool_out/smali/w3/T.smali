.class public final synthetic Lw3/T;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lw3/W;


# direct methods
.method public synthetic constructor <init>(Lw3/W;I)V
    .locals 0

    .line 1
    iput p2, p0, Lw3/T;->k:I

    iput-object p1, p0, Lw3/T;->l:Lw3/W;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lw3/T;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lw3/T;->l:Lw3/W;

    .line 7
    .line 8
    iget-object v0, v0, Lw3/W;->m:Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->setState(Z)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void

    .line 17
    :pswitch_0
    iget-object v0, p0, Lw3/T;->l:Lw3/W;

    .line 18
    .line 19
    iget-object v0, v0, Lw3/W;->m:Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->setState(Z)V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 30
    .line 31
    .line 32
    .line 33
.end method
