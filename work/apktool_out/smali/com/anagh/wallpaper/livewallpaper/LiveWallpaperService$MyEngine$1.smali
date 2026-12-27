.class Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperService$MyEngine$1;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# instance fields
.field public final synthetic a:Landroid/os/PowerManager;

.field public final synthetic b:Lcom/anagh/wallpaper/livewallpaper/d;


# direct methods
.method public constructor <init>(Lcom/anagh/wallpaper/livewallpaper/d;Landroid/os/PowerManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperService$MyEngine$1;->b:Lcom/anagh/wallpaper/livewallpaper/d;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperService$MyEngine$1;->a:Landroid/os/PowerManager;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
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


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperService$MyEngine$1;->a:Landroid/os/PowerManager;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/os/PowerManager;->isPowerSaveMode()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object p2, p0, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperService$MyEngine$1;->b:Lcom/anagh/wallpaper/livewallpaper/d;

    .line 8
    .line 9
    iput-boolean p1, p2, Lcom/anagh/wallpaper/livewallpaper/d;->u:Z

    .line 10
    .line 11
    iget-boolean p1, p2, Lcom/anagh/wallpaper/livewallpaper/d;->u:Z

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p2}, Landroid/service/wallpaper/WallpaperService$Engine;->isVisible()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    iget-object p1, p2, Lcom/anagh/wallpaper/livewallpaper/d;->r:LV3/a;

    .line 22
    .line 23
    invoke-virtual {p1}, LV3/a;->b()V

    .line 24
    .line 25
    .line 26
    iget-object p1, p2, Lcom/anagh/wallpaper/livewallpaper/d;->q:Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;

    .line 27
    .line 28
    const/4 p2, 0x0

    .line 29
    invoke-virtual {p1, p2, p2}, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->setOrientationAngle(FF)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    iget-boolean p1, p2, Lcom/anagh/wallpaper/livewallpaper/d;->u:Z

    .line 34
    .line 35
    if-nez p1, :cond_1

    .line 36
    .line 37
    invoke-virtual {p2}, Landroid/service/wallpaper/WallpaperService$Engine;->isVisible()Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    iget-object p1, p2, Lcom/anagh/wallpaper/livewallpaper/d;->r:LV3/a;

    .line 44
    .line 45
    invoke-virtual {p1}, LV3/a;->a()V

    .line 46
    .line 47
    .line 48
    :cond_1
    return-void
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
