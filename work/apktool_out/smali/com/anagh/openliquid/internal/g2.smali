.class public final Lcom/anagh/openliquid/internal/g2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# instance fields
.field public final synthetic k:Lcom/anagh/openliquid/internal/i2;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/i2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/anagh/openliquid/internal/g2;->k:Lcom/anagh/openliquid/internal/i2;

    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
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


# virtual methods
.method public final onLongClick(Landroid/view/View;)Z
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/g2;->k:Lcom/anagh/openliquid/internal/i2;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/anagh/openliquid/internal/i2;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->showOverviewMode(Z)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lcom/anagh/openliquid/internal/f2;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-direct {v0, p1, v2}, Lcom/anagh/openliquid/internal/f2;-><init>(Lcom/anagh/openliquid/internal/i2;I)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p1, Lcom/anagh/openliquid/internal/i2;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 22
    .line 23
    .line 24
    return v1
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
