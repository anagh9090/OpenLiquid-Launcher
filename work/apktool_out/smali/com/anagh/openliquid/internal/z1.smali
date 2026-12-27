.class public final Lcom/anagh/openliquid/internal/z1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnDrawListener;


# instance fields
.field public a:Z

.field public final synthetic b:Lcom/anagh/openliquid/internal/Launcher;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/Launcher;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/anagh/openliquid/internal/z1;->b:Lcom/anagh/openliquid/internal/Launcher;

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/z1;->a:Z

    .line 8
    .line 9
    return-void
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
.method public final onDraw()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/z1;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/z1;->a:Z

    .line 8
    .line 9
    iget-object v0, p0, Lcom/anagh/openliquid/internal/z1;->b:Lcom/anagh/openliquid/internal/Launcher;

    .line 10
    .line 11
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Launcher;->mWorkspace:Lcom/anagh/openliquid/internal/Workspace;

    .line 12
    .line 13
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Launcher;->mBuildLayersRunnable:Ljava/lang/Runnable;

    .line 14
    .line 15
    const-wide/16 v3, 0x1f4

    .line 16
    .line 17
    invoke-virtual {v1, v2, v3, v4}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 18
    .line 19
    .line 20
    iget-object v0, v0, Lcom/anagh/openliquid/internal/Launcher;->mWorkspace:Lcom/anagh/openliquid/internal/Workspace;

    .line 21
    .line 22
    new-instance v1, Lcom/anagh/openliquid/internal/y1;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-direct {v1, v2, p0, p0}, Lcom/anagh/openliquid/internal/y1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 29
    .line 30
    .line 31
    return-void
    .line 32
    .line 33
.end method
