.class public final synthetic Lcom/anagh/openliquid/activity/H;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/activity/WallpaperActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/activity/WallpaperActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/activity/H;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/activity/H;->l:Lcom/anagh/openliquid/activity/WallpaperActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    const/4 p1, 0x0

    .line 2
    const/4 v0, 0x1

    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/activity/H;->l:Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 4
    .line 5
    iget v2, p0, Lcom/anagh/openliquid/activity/H;->k:I

    .line 6
    .line 7
    packed-switch v2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    iget-boolean v2, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->f0:Z

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->R(Z)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iput-boolean v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->f0:Z

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/anagh/openliquid/activity/WallpaperActivity;->c0()V

    .line 21
    .line 22
    .line 23
    iget-object v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->W:Landroid/view/View;

    .line 24
    .line 25
    const/4 v2, 0x4

    .line 26
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    iget-object v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->X:Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;

    .line 30
    .line 31
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 32
    .line 33
    .line 34
    iget-object p1, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->V:Lcom/anagh/openliquid/wallpaper/CircularIconButton;

    .line 35
    .line 36
    const v0, 0x7f080144

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->setIconResource(I)V

    .line 40
    .line 41
    .line 42
    iget-object p1, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->Y:Landroid/widget/EditText;

    .line 43
    .line 44
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 45
    .line 46
    .line 47
    iget-object p1, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->Y:Landroid/widget/EditText;

    .line 48
    .line 49
    const-string v0, "input_method"

    .line 50
    .line 51
    invoke-virtual {v1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 56
    .line 57
    if-eqz v0, :cond_1

    .line 58
    .line 59
    new-instance v1, LB3/t;

    .line 60
    .line 61
    const/16 v2, 0xd

    .line 62
    .line 63
    invoke-direct {v1, v2, v0, p1}, LB3/t;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 67
    .line 68
    .line 69
    :cond_1
    :goto_0
    return-void

    .line 70
    :pswitch_0
    sget p1, Lcom/anagh/openliquid/activity/WallpaperActivity;->E0:I

    .line 71
    .line 72
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->M(Z)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :pswitch_1
    sget v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->E0:I

    .line 77
    .line 78
    invoke-virtual {v1, p1}, Lcom/anagh/openliquid/activity/WallpaperActivity;->M(Z)V

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    nop

    .line 83
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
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
    .line 108
.end method
