.class public final synthetic Lcom/anagh/openliquid/activity/O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/window/OnBackInvokedCallback;


# instance fields
.field public final synthetic a:Lcom/anagh/openliquid/activity/WallpaperActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/activity/WallpaperActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/activity/O;->a:Lcom/anagh/openliquid/activity/WallpaperActivity;

    return-void
.end method


# virtual methods
.method public final onBackInvoked()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/O;->a:Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 2
    .line 3
    sget v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->E0:I

    .line 4
    .line 5
    iget-object v1, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->p0:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {v0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->Y()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->X()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    iget-boolean v1, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->f0:Z

    .line 25
    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/activity/WallpaperActivity;->R(Z)V

    .line 30
    .line 31
    .line 32
    :cond_2
    return-void
    .line 33
.end method
