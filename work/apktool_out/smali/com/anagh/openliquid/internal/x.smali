.class public final synthetic Lcom/anagh/openliquid/internal/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/BlurScreenLayout;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/BlurScreenLayout;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/internal/x;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/x;->l:Lcom/anagh/openliquid/internal/BlurScreenLayout;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/x;->l:Lcom/anagh/openliquid/internal/BlurScreenLayout;

    .line 2
    .line 3
    iget v1, p0, Lcom/anagh/openliquid/internal/x;->k:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    invoke-static {v0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->a(Lcom/anagh/openliquid/internal/BlurScreenLayout;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    sget-object v1, Lcom/anagh/openliquid/internal/BlurScreenLayout;->T:Ljava/lang/Boolean;

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->A(Z)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_1
    invoke-static {v0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->b(Lcom/anagh/openliquid/internal/BlurScreenLayout;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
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
.end method
