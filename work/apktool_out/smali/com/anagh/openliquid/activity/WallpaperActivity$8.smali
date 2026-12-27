.class Lcom/anagh/openliquid/activity/WallpaperActivity$8;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# static fields
.field public static final synthetic b:I


# instance fields
.field public final synthetic a:Lcom/anagh/openliquid/activity/WallpaperActivity;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/activity/WallpaperActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity$8;->a:Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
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
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity$8;->a:Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 2
    .line 3
    iget-boolean p1, p1, Lcom/anagh/openliquid/activity/WallpaperActivity;->x0:Z

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity$8;->a:Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 8
    .line 9
    iget-boolean p2, p1, Lcom/anagh/openliquid/activity/WallpaperActivity;->w0:Z

    .line 10
    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    iget-object p1, p1, Lcom/anagh/openliquid/activity/WallpaperActivity;->n0:Landroid/os/Handler;

    .line 14
    .line 15
    new-instance p2, Lcom/anagh/openliquid/activity/T;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-direct {p2, v0, p0}, Lcom/anagh/openliquid/activity/T;-><init>(ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    const-wide/16 v0, 0x320

    .line 22
    .line 23
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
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
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
.end method
