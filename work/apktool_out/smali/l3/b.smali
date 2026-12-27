.class public final synthetic Ll3/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/Launcher;

.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/Launcher;II)V
    .locals 0

    .line 1
    iput p3, p0, Ll3/b;->k:I

    iput-object p1, p0, Ll3/b;->l:Lcom/anagh/openliquid/internal/Launcher;

    iput p2, p0, Ll3/b;->m:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Ll3/b;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ll3/b;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 7
    .line 8
    iget v1, p0, Ll3/b;->m:I

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->updateIconTextColor(I)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, Ll3/b;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 15
    .line 16
    iget v1, p0, Ll3/b;->m:I

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->updateIconTextColor(I)V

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
.end method
