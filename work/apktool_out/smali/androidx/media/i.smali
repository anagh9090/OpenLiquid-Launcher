.class public final Landroidx/media/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:LI0/j;

.field public final synthetic m:Lc/d;

.field public final synthetic n:Lf5/h;


# direct methods
.method public constructor <init>(Lf5/h;LI0/j;Ljava/lang/String;Landroid/os/Bundle;Lc/d;)V
    .locals 0

    const/4 p3, 0x1

    iput p3, p0, Landroidx/media/i;->k:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media/i;->n:Lf5/h;

    iput-object p2, p0, Landroidx/media/i;->l:LI0/j;

    iput-object p5, p0, Landroidx/media/i;->m:Lc/d;

    return-void
.end method

.method public constructor <init>(Lf5/h;LI0/j;Ljava/lang/String;Lc/d;)V
    .locals 0

    const/4 p3, 0x0

    iput p3, p0, Landroidx/media/i;->k:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media/i;->n:Lf5/h;

    iput-object p2, p0, Landroidx/media/i;->l:LI0/j;

    iput-object p4, p0, Landroidx/media/i;->m:Lc/d;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, Landroidx/media/i;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/media/i;->l:LI0/j;

    .line 7
    .line 8
    iget-object v0, v0, LI0/j;->l:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Landroid/os/Messenger;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Landroidx/media/i;->n:Lf5/h;

    .line 17
    .line 18
    iget-object v1, v1, Lf5/h;->l:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v1, Landroidx/media/MediaBrowserServiceCompat;

    .line 21
    .line 22
    iget-object v1, v1, Landroidx/media/MediaBrowserServiceCompat;->l:Lr/e;

    .line 23
    .line 24
    invoke-virtual {v1, v0}, Lr/j;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroidx/media/a;

    .line 29
    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object v0, p0, Landroidx/media/i;->m:Lc/d;

    .line 34
    .line 35
    const/4 v1, -0x1

    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-virtual {v0, v1, v2}, Lc/d;->c(ILandroid/os/Bundle;)V

    .line 38
    .line 39
    .line 40
    :goto_0
    return-void

    .line 41
    :pswitch_0
    iget-object v0, p0, Landroidx/media/i;->l:LI0/j;

    .line 42
    .line 43
    iget-object v0, v0, LI0/j;->l:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v0, Landroid/os/Messenger;

    .line 46
    .line 47
    invoke-virtual {v0}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iget-object v1, p0, Landroidx/media/i;->n:Lf5/h;

    .line 52
    .line 53
    iget-object v1, v1, Lf5/h;->l:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v1, Landroidx/media/MediaBrowserServiceCompat;

    .line 56
    .line 57
    iget-object v1, v1, Landroidx/media/MediaBrowserServiceCompat;->l:Lr/e;

    .line 58
    .line 59
    invoke-virtual {v1, v0}, Lr/j;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Landroidx/media/a;

    .line 64
    .line 65
    if-nez v0, :cond_1

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    iget-object v0, p0, Landroidx/media/i;->m:Lc/d;

    .line 69
    .line 70
    const/4 v1, 0x2

    .line 71
    and-int/2addr v1, v1

    .line 72
    const/4 v2, 0x0

    .line 73
    if-eqz v1, :cond_2

    .line 74
    .line 75
    const/4 v1, -0x1

    .line 76
    invoke-virtual {v0, v1, v2}, Lc/d;->c(ILandroid/os/Bundle;)V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    new-instance v1, Landroid/os/Bundle;

    .line 81
    .line 82
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 83
    .line 84
    .line 85
    const-string v3, "media_item"

    .line 86
    .line 87
    invoke-virtual {v1, v3, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 88
    .line 89
    .line 90
    const/4 v2, 0x0

    .line 91
    invoke-virtual {v0, v2, v1}, Lc/d;->c(ILandroid/os/Bundle;)V

    .line 92
    .line 93
    .line 94
    :goto_1
    return-void

    .line 95
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method
