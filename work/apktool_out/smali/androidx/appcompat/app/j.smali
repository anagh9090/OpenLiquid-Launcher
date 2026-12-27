.class public final Landroidx/appcompat/app/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroidx/fragment/app/FragmentActivity;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/FragmentActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Landroidx/appcompat/app/j;->a:I

    iput-object p1, p0, Landroidx/appcompat/app/j;->b:Landroidx/fragment/app/FragmentActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    iget v0, p0, Landroidx/appcompat/app/j;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/appcompat/app/j;->b:Landroidx/fragment/app/FragmentActivity;

    .line 7
    .line 8
    iget-object v1, v0, Landroidx/fragment/app/FragmentActivity;->A:Lf5/h;

    .line 9
    .line 10
    iget-object v1, v1, Lf5/h;->l:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Landroidx/fragment/app/p;

    .line 13
    .line 14
    iget-object v2, v1, Landroidx/fragment/app/p;->n:Landroidx/fragment/app/B;

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-virtual {v2, v1, v1, v3}, Landroidx/fragment/app/B;->b(Landroidx/fragment/app/p;Landroidx/fragment/app/r;Landroidx/fragment/app/o;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, v0, Landroidx/activity/ComponentActivity;->o:Lcom/bumptech/glide/manager/w;

    .line 21
    .line 22
    iget-object v1, v1, Lcom/bumptech/glide/manager/w;->l:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, Lcom/google/android/gms/ads/internal/util/D;

    .line 25
    .line 26
    const-string v2, "android:support:fragments"

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Lcom/google/android/gms/ads/internal/util/D;->c(Ljava/lang/String;)Landroid/os/Bundle;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iget-object v0, v0, Landroidx/fragment/app/FragmentActivity;->A:Lf5/h;

    .line 39
    .line 40
    iget-object v0, v0, Lf5/h;->l:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v0, Landroidx/fragment/app/p;

    .line 43
    .line 44
    iget-object v0, v0, Landroidx/fragment/app/p;->n:Landroidx/fragment/app/B;

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroidx/fragment/app/B;->K(Landroid/os/Parcelable;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void

    .line 50
    :pswitch_0
    iget-object v0, p0, Landroidx/appcompat/app/j;->b:Landroidx/fragment/app/FragmentActivity;

    .line 51
    .line 52
    check-cast v0, Landroidx/appcompat/app/AppCompatActivity;

    .line 53
    .line 54
    invoke-virtual {v0}, Landroidx/appcompat/app/AppCompatActivity;->D()Landroidx/appcompat/app/l;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    move-object v2, v1

    .line 59
    check-cast v2, Landroidx/appcompat/app/u;

    .line 60
    .line 61
    iget-object v3, v2, Landroidx/appcompat/app/u;->n:Landroid/content/Context;

    .line 62
    .line 63
    invoke-static {v3}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-virtual {v3}, Landroid/view/LayoutInflater;->getFactory()Landroid/view/LayoutInflater$Factory;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    if-nez v4, :cond_1

    .line 72
    .line 73
    invoke-virtual {v3, v2}, Landroid/view/LayoutInflater;->setFactory2(Landroid/view/LayoutInflater$Factory2;)V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    invoke-virtual {v3}, Landroid/view/LayoutInflater;->getFactory2()Landroid/view/LayoutInflater$Factory2;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    instance-of v2, v2, Landroidx/appcompat/app/u;

    .line 82
    .line 83
    :goto_0
    iget-object v0, v0, Landroidx/activity/ComponentActivity;->o:Lcom/bumptech/glide/manager/w;

    .line 84
    .line 85
    iget-object v0, v0, Lcom/bumptech/glide/manager/w;->l:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v0, Lcom/google/android/gms/ads/internal/util/D;

    .line 88
    .line 89
    const-string v2, "androidx:appcompat"

    .line 90
    .line 91
    invoke-virtual {v0, v2}, Lcom/google/android/gms/ads/internal/util/D;->c(Ljava/lang/String;)Landroid/os/Bundle;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1}, Landroidx/appcompat/app/l;->c()V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    nop

    .line 99
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method
