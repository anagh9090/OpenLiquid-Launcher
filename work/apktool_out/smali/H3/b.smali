.class public final synthetic LH3/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LH3/b;->k:I

    iput-object p2, p0, LH3/b;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LH3/b;->l:Ljava/lang/Object;

    .line 3
    .line 4
    iget v2, p0, LH3/b;->k:I

    .line 5
    .line 6
    packed-switch v2, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast v1, Lw3/d0;

    .line 10
    .line 11
    iget-object v2, v1, Lw3/d0;->b:Landroidx/appcompat/app/h;

    .line 12
    .line 13
    if-ne v2, p1, :cond_0

    .line 14
    .line 15
    iput-object v0, v1, Lw3/d0;->b:Landroidx/appcompat/app/h;

    .line 16
    .line 17
    :cond_0
    return-void

    .line 18
    :pswitch_0
    check-cast v1, Lcom/anagh/openliquid/MainActivity;

    .line 19
    .line 20
    iput-object v0, v1, Lcom/anagh/openliquid/MainActivity;->V:Landroidx/appcompat/app/h;

    .line 21
    .line 22
    invoke-virtual {v1}, Lcom/anagh/openliquid/MainActivity;->L()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_1
    check-cast v1, Lcom/anagh/openliquid/internal/appslibrary/y;

    .line 27
    .line 28
    iget-object p1, v1, Lcom/anagh/openliquid/internal/appslibrary/y;->q:Landroidx/appcompat/widget/AppCompatEditText;

    .line 29
    .line 30
    invoke-static {p1}, Lcom/bumptech/glide/d;->y(Landroid/view/View;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :pswitch_2
    check-cast v1, LI3/j;

    .line 35
    .line 36
    iput-object v0, v1, LI3/j;->u:Ljava/lang/ref/WeakReference;

    .line 37
    .line 38
    const-wide/16 v2, -0x1

    .line 39
    .line 40
    iput-wide v2, v1, LI3/j;->v:J

    .line 41
    .line 42
    const/4 p1, 0x0

    .line 43
    iput p1, v1, LI3/j;->w:I

    .line 44
    .line 45
    return-void

    .line 46
    :pswitch_3
    sget p1, Lcom/anagh/openliquid/customsettings/SettingsView;->m0:I

    .line 47
    .line 48
    check-cast v1, Landroidx/appcompat/widget/AppCompatImageView;

    .line 49
    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-eqz p1, :cond_1

    .line 57
    .line 58
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    if-eqz p1, :cond_1

    .line 67
    .line 68
    invoke-static {p1}, Lcom/bumptech/glide/c;->c(Landroid/content/Context;)Lcom/bumptech/glide/manager/p;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v0, p1}, Lcom/bumptech/glide/manager/p;->c(Landroid/content/Context;)Lcom/bumptech/glide/o;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    new-instance v0, Lcom/bumptech/glide/m;

    .line 80
    .line 81
    invoke-direct {v0, v1}, Lcom/bumptech/glide/m;-><init>(Landroid/view/View;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/o;->o(Lp1/f;)V

    .line 85
    .line 86
    .line 87
    :cond_1
    return-void

    .line 88
    nop

    .line 89
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
