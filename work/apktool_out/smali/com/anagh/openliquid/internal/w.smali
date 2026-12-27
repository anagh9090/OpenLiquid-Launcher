.class public final synthetic Lcom/anagh/openliquid/internal/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/BlurScreenLayout;

.field public final synthetic m:F


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/BlurScreenLayout;FI)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/anagh/openliquid/internal/w;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/w;->l:Lcom/anagh/openliquid/internal/BlurScreenLayout;

    iput p2, p0, Lcom/anagh/openliquid/internal/w;->m:F

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/w;->m:F

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/w;->l:Lcom/anagh/openliquid/internal/BlurScreenLayout;

    .line 4
    .line 5
    iget v2, p0, Lcom/anagh/openliquid/internal/w;->k:I

    .line 6
    .line 7
    packed-switch v2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    sget-object v2, Lcom/anagh/openliquid/internal/BlurScreenLayout;->T:Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->f(F)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    sget-object v2, Lcom/anagh/openliquid/internal/BlurScreenLayout;->T:Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->h(F)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    sget-object v2, Lcom/anagh/openliquid/internal/BlurScreenLayout;->T:Ljava/lang/Boolean;

    .line 23
    .line 24
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->e(F)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 30
    .line 31
    .line 32
    .line 33
.end method
