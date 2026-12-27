.class public final synthetic Lcom/anagh/openliquid/internal/r1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/Launcher;

.field public final synthetic m:I

.field public final synthetic n:Ljava/util/ArrayList;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/Launcher;ILjava/util/ArrayList;I)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/anagh/openliquid/internal/r1;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/r1;->l:Lcom/anagh/openliquid/internal/Launcher;

    iput p2, p0, Lcom/anagh/openliquid/internal/r1;->m:I

    iput-object p3, p0, Lcom/anagh/openliquid/internal/r1;->n:Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/r1;->n:Ljava/util/ArrayList;

    .line 2
    .line 3
    iget v1, p0, Lcom/anagh/openliquid/internal/r1;->m:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/anagh/openliquid/internal/r1;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 6
    .line 7
    iget v3, p0, Lcom/anagh/openliquid/internal/r1;->k:I

    .line 8
    .line 9
    packed-switch v3, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    sget-object v3, Lcom/anagh/openliquid/internal/Launcher;->USER_HAS_MIGRATED:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v2, v1, v0}, Lcom/anagh/openliquid/internal/Launcher;->S(ILjava/util/ArrayList;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    sget-object v3, Lcom/anagh/openliquid/internal/Launcher;->USER_HAS_MIGRATED:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v2, v1, v0}, Lcom/anagh/openliquid/internal/Launcher;->S(ILjava/util/ArrayList;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method
