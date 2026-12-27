.class public final Landroidx/media/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/bumptech/glide/b;
.implements Lf4/b;
.implements Ld1/t;
.implements Ld1/a;
.implements Ld1/D;
.implements Lh5/f;
.implements Ll/v;
.implements Lcom/anagh/openliquid/internal/N1;
.implements Lq1/d;
.implements Lr0/m0;
.implements Lr2/d;
.implements Lz2/a;


# instance fields
.field public final synthetic k:I

.field public l:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 3

    iput p1, p0, Landroidx/media/j;->k:I

    packed-switch p1, :pswitch_data_0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    return-void

    .line 5
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p1, LB1/x0;

    invoke-direct {p1}, LB1/x0;-><init>()V

    iput-object p1, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 6
    iget-object p1, p1, LB1/x0;->d:Ljava/util/HashSet;

    const-string v0, "B3EEABB8EE11C2BE770B684D95219ECB"

    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    return-void

    .line 7
    :pswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    new-instance p1, Ljava/util/LinkedHashMap;

    const/4 v0, 0x1

    const/4 v1, 0x0

    const/high16 v2, 0x3f400000    # 0.75f

    invoke-direct {p1, v1, v2, v0}, Ljava/util/LinkedHashMap;-><init>(IFZ)V

    iput-object p1, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x15
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/media/j;->k:I

    iput-object p2, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(IZ)V
    .locals 0

    .line 2
    iput p1, p0, Landroidx/media/j;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x1

    iput v0, p0, Landroidx/media/j;->k:I

    .line 9
    new-instance v0, LK0/f;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, LK0/f;-><init>(Landroid/content/Context;I)V

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    iput-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public B(Landroid/view/View;)I
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lr0/M;

    .line 6
    .line 7
    iget-object v1, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Lr0/L;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {p1}, Lr0/L;->B(Landroid/view/View;)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 19
    .line 20
    add-int/2addr p1, v0

    .line 21
    return p1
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

.method public a(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, Landroidx/media/j;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Void;

    .line 7
    .line 8
    iget-object p1, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p1, Lr2/e;

    .line 11
    .line 12
    invoke-interface {p1}, Lr2/e;->p()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    check-cast p1, Ljava/util/ArrayList;

    .line 17
    .line 18
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lcom/anagh/openliquid/activity/AppsLibraryCategoryActivity;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget-object v1, v0, Lcom/anagh/openliquid/activity/AppsLibraryCategoryActivity;->O:LE3/b;

    .line 36
    .line 37
    iput-object p1, v1, LE3/b;->o:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-virtual {v1}, Lr0/D;->f()V

    .line 40
    .line 41
    .line 42
    iget-object p1, v0, Lcom/anagh/openliquid/activity/AppsLibraryCategoryActivity;->L:Landroid/widget/LinearLayout;

    .line 43
    .line 44
    const/16 v1, 0x8

    .line 45
    .line 46
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/anagh/openliquid/activity/BaseActivity;->F()V

    .line 50
    .line 51
    .line 52
    :cond_1
    :goto_0
    return-void

    .line 53
    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_0
    .end packed-switch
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
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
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

.method public b()Lo1/e;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lo1/e;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    new-instance v0, Lo1/e;

    .line 9
    .line 10
    invoke-direct {v0}, Lo1/a;-><init>()V

    .line 11
    .line 12
    .line 13
    return-object v0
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
.end method

.method public c(Lh4/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/anagh/openliquid/activity/AppsLibraryCategoryActivity;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/anagh/openliquid/activity/AppsLibraryCategoryActivity;->N:Lh4/a;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lh4/a;->a(Lh4/b;)Z

    .line 8
    .line 9
    .line 10
    return-void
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

.method public d()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/anagh/openliquid/activity/AppsLibraryCategoryActivity;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const v1, 0x7f1201e2

    .line 19
    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-static {v0, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Landroid/widget/Toast;->show()V

    .line 27
    .line 28
    .line 29
    iget-object v0, v0, Lcom/anagh/openliquid/activity/AppsLibraryCategoryActivity;->L:Landroid/widget/LinearLayout;

    .line 30
    .line 31
    const/16 v1, 0x8

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_0
    return-void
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
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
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
.end method

.method public e(Ll/k;Z)V
    .locals 2

    .line 1
    instance-of v0, p1, Ll/C;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Ll/C;

    .line 7
    .line 8
    iget-object v0, v0, Ll/C;->J:Ll/k;

    .line 9
    .line 10
    invoke-virtual {v0}, Ll/k;->k()Ll/k;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, v1}, Ll/k;->c(Z)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lm/k;

    .line 21
    .line 22
    iget-object v0, v0, Lm/k;->o:Ll/v;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-interface {v0, p1, p2}, Ll/v;->e(Ll/k;Z)V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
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

.method public f()I
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lr0/L;

    .line 4
    .line 5
    iget v1, v0, Lr0/L;->n:I

    .line 6
    .line 7
    invoke-virtual {v0}, Lr0/L;->G()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    sub-int/2addr v1, v0

    .line 12
    return v1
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
.end method

.method public g(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lo3/d;

    .line 4
    .line 5
    iget-object v1, v0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 6
    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    iget-object v0, v0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 10
    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Lo3/d;

    .line 20
    .line 21
    iget-object v0, v0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurGlassWallpaper()Landroid/graphics/Bitmap;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v0, Lo3/d;

    .line 32
    .line 33
    iget-object v1, v0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 34
    .line 35
    iget-object v0, v0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurGlassWallpaper()Landroid/graphics/Bitmap;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->setBitmapBackground(Landroid/graphics/Bitmap;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 46
    .line 47
    if-nez v0, :cond_1

    .line 48
    .line 49
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v0, Lo3/d;

    .line 52
    .line 53
    iget-object v0, v0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    if-eqz v0, :cond_1

    .line 60
    .line 61
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v0, Lo3/d;

    .line 64
    .line 65
    iget-object v1, v0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 66
    .line 67
    iget-object v0, v0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 68
    .line 69
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iget-object v0, v0, Ll3/f;->g:Landroid/graphics/Bitmap;

    .line 74
    .line 75
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->setBitmapBackground(Landroid/graphics/Bitmap;)V

    .line 76
    .line 77
    .line 78
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v0, Lo3/d;

    .line 81
    .line 82
    iget-object v0, v0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 83
    .line 84
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->j()V

    .line 85
    .line 86
    .line 87
    :cond_2
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v0, Lo3/d;

    .line 90
    .line 91
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v0, Lo3/d;

    .line 97
    .line 98
    invoke-virtual {v0}, Landroid/view/View;->getAlpha()F

    .line 99
    .line 100
    .line 101
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v0, Lo3/d;

    .line 104
    .line 105
    iget-object v0, v0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 106
    .line 107
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 108
    .line 109
    .line 110
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v0, Lo3/d;

    .line 113
    .line 114
    iget-object v0, v0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 115
    .line 116
    invoke-virtual {v0}, Landroid/view/View;->getAlpha()F

    .line 117
    .line 118
    .line 119
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v0, Lo3/d;

    .line 122
    .line 123
    invoke-virtual {v0}, Landroid/view/View;->getX()F

    .line 124
    .line 125
    .line 126
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast v0, Lo3/d;

    .line 129
    .line 130
    invoke-virtual {v0}, Landroid/view/View;->getY()F

    .line 131
    .line 132
    .line 133
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v0, Lo3/d;

    .line 136
    .line 137
    iget-object v0, v0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 138
    .line 139
    invoke-virtual {v0}, Landroid/view/View;->getX()F

    .line 140
    .line 141
    .line 142
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 143
    .line 144
    check-cast v0, Lo3/d;

    .line 145
    .line 146
    iget-object v0, v0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 147
    .line 148
    invoke-virtual {v0}, Landroid/view/View;->getY()F

    .line 149
    .line 150
    .line 151
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 152
    .line 153
    check-cast v0, Lo3/d;

    .line 154
    .line 155
    iget-object v0, v0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 156
    .line 157
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    const/4 v1, 0x0

    .line 162
    :goto_1
    if-ge v1, v0, :cond_4

    .line 163
    .line 164
    iget-object v2, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 165
    .line 166
    check-cast v2, Lo3/d;

    .line 167
    .line 168
    iget-object v2, v2, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 169
    .line 170
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    instance-of v3, v2, LD3/y;

    .line 175
    .line 176
    if-eqz v3, :cond_3

    .line 177
    .line 178
    check-cast v2, LD3/y;

    .line 179
    .line 180
    invoke-virtual {v2, p1}, LD3/y;->j0(Z)V

    .line 181
    .line 182
    .line 183
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 184
    .line 185
    goto :goto_1

    .line 186
    :cond_4
    return-void
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
.end method

.method public h(Landroid/net/Uri;)Lcom/bumptech/glide/load/data/e;
    .locals 3

    .line 1
    new-instance v0, Lcom/bumptech/glide/load/data/a;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Landroid/content/ContentResolver;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v0, v1, p1, v2}, Lcom/bumptech/glide/load/data/a;-><init>(Landroid/content/ContentResolver;Landroid/net/Uri;I)V

    .line 9
    .line 10
    .line 11
    return-object v0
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

.method public i()V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lo3/d;

    .line 4
    .line 5
    iget-object v1, v0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 6
    .line 7
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v1, :cond_1

    .line 13
    .line 14
    iget-object v3, v0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 15
    .line 16
    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    instance-of v4, v3, LD3/y;

    .line 21
    .line 22
    if-eqz v4, :cond_0

    .line 23
    .line 24
    check-cast v3, LD3/y;

    .line 25
    .line 26
    invoke-virtual {v3}, LD3/y;->i0()V

    .line 27
    .line 28
    .line 29
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iget-object v1, v0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 33
    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->l()V

    .line 37
    .line 38
    .line 39
    :cond_2
    iget-object v1, v0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 40
    .line 41
    if-eqz v1, :cond_3

    .line 42
    .line 43
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->getRecycledViewPool()Lr0/T;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v1}, Lr0/T;->a()V

    .line 48
    .line 49
    .line 50
    :cond_3
    invoke-virtual {v0}, Lo3/d;->A()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Lo3/d;->w()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Lo3/d;->y()V

    .line 57
    .line 58
    .line 59
    return-void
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
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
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
.end method

.method public j(I)Lq1/c;
    .locals 1

    .line 1
    const/4 v0, 0x5

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    sget-object p1, Lq1/b;->k:Lq1/b;

    .line 5
    .line 6
    return-object p1

    .line 7
    :cond_0
    iget-object p1, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p1, Lq1/a;

    .line 10
    .line 11
    if-nez p1, :cond_1

    .line 12
    .line 13
    new-instance p1, Lq1/a;

    .line 14
    .line 15
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 19
    .line 20
    :cond_1
    iget-object p1, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p1, Lq1/a;

    .line 23
    .line 24
    return-object p1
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

.method public k(Lh5/c;Lh5/M;)V
    .locals 1

    .line 1
    iget v0, p0, Landroidx/media/j;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "call"

    .line 7
    .line 8
    invoke-static {p1, v0}, LI4/d;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p1, LP4/d;

    .line 14
    .line 15
    invoke-virtual {p1, p2}, LP4/d;->d(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_0
    iget-object p1, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p1, Lh5/g;

    .line 22
    .line 23
    invoke-static {p1, p2}, Lcom/anagh/openliquid/internal/compat/u;->q(Lh5/g;Lh5/M;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :pswitch_data_0
    .packed-switch 0x9
        :pswitch_0
    .end packed-switch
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

.method public l(Landroid/view/View;)I
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lr0/M;

    .line 6
    .line 7
    iget-object v1, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Lr0/L;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {p1}, Lr0/L;->z(Landroid/view/View;)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 19
    .line 20
    sub-int/2addr p1, v0

    .line 21
    return p1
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

.method public m(Landroid/content/res/AssetManager;Ljava/lang/String;)Lcom/bumptech/glide/load/data/e;
    .locals 2

    .line 1
    new-instance v0, Lcom/bumptech/glide/load/data/k;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, p2, v1}, Lcom/bumptech/glide/load/data/k;-><init>(Landroid/content/res/AssetManager;Ljava/lang/String;I)V

    .line 5
    .line 6
    .line 7
    return-object v0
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

.method public n(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LB1/x0;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const-class v1, Lcom/google/ads/mediation/admob/AdMobAdapter;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    iget-object v3, v0, LB1/x0;->b:Landroid/os/Bundle;

    .line 15
    .line 16
    invoke-virtual {v3, v2, p1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    const-string v1, "_emulatorLiveAds"

    .line 26
    .line 27
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    iget-object p1, v0, LB1/x0;->d:Ljava/util/HashSet;

    .line 34
    .line 35
    const-string v0, "B3EEABB8EE11C2BE770B684D95219ECB"

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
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
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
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

.method public o(F)V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lo3/d;

    .line 4
    .line 5
    iget-object v1, v0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 6
    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    iget-object v1, v0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroidx/constraintlayout/widget/ConstraintLayout;->isRtl()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    iget-object v2, v0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 18
    .line 19
    iget v2, v2, Lcom/anagh/openliquid/internal/Launcher;->screenWidth:I

    .line 20
    .line 21
    int-to-float v2, v2

    .line 22
    add-float/2addr v2, p1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v2, v0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 25
    .line 26
    iget v2, v2, Lcom/anagh/openliquid/internal/Launcher;->screenWidth:I

    .line 27
    .line 28
    int-to-float v2, v2

    .line 29
    sub-float v2, p1, v2

    .line 30
    .line 31
    :goto_0
    invoke-virtual {v0}, Landroidx/constraintlayout/widget/ConstraintLayout;->isRtl()Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    invoke-virtual {v1, v2, v3}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->n(FZ)V

    .line 36
    .line 37
    .line 38
    iget-object v1, v0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 39
    .line 40
    iget v1, v1, Lcom/anagh/openliquid/internal/Launcher;->screenWidth:I

    .line 41
    .line 42
    if-lez v1, :cond_1

    .line 43
    .line 44
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    iget-object v2, v0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 49
    .line 50
    iget v2, v2, Lcom/anagh/openliquid/internal/Launcher;->screenWidth:I

    .line 51
    .line 52
    int-to-float v2, v2

    .line 53
    div-float/2addr v1, v2

    .line 54
    const/high16 v2, 0x3f800000    # 1.0f

    .line 55
    .line 56
    invoke-static {v2, v1}, Ljava/lang/Math;->min(FF)F

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    goto :goto_1

    .line 61
    :cond_1
    const/4 v1, 0x0

    .line 62
    :goto_1
    :try_start_0
    iget-object v2, v0, Lo3/d;->B:Landroid/view/animation/PathInterpolator;

    .line 63
    .line 64
    invoke-virtual {v2, v1}, Landroid/view/animation/PathInterpolator;->getInterpolation(F)F

    .line 65
    .line 66
    .line 67
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 68
    goto :goto_2

    .line 69
    :catchall_0
    move-exception v2

    .line 70
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    :goto_2
    iget-object v2, v0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 74
    .line 75
    invoke-virtual {v2, v1}, Lcom/anagh/openliquid/internal/Launcher;->showBlurWallpaperBackground(F)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, p1}, Lo3/d;->J(F)V

    .line 79
    .line 80
    .line 81
    :cond_2
    return-void
    .line 82
    .line 83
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

.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object p1, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lcom/anagh/openliquid/activity/AppsLibraryCategoryActivity;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/app/Activity;->isDestroyed()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget v0, Lcom/anagh/openliquid/activity/AppsLibraryCategoryActivity;->Q:I

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-static {p1}, Lw3/j0;->A(Landroid/content/Context;)V

    .line 24
    .line 25
    .line 26
    const v0, 0x7f1201e2

    .line 27
    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 38
    .line 39
    .line 40
    :cond_1
    :goto_0
    return-void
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
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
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

.method public p()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lo3/d;

    .line 4
    .line 5
    iget-object v1, v0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->isShaking()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v0, v0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->cancelShakingAnimation()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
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
.end method

.method public q(Ll/k;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lm/k;

    .line 4
    .line 5
    iget-object v1, v0, Lm/k;->m:Ll/k;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne p1, v1, :cond_0

    .line 9
    .line 10
    return v2

    .line 11
    :cond_0
    move-object v1, p1

    .line 12
    check-cast v1, Ll/C;

    .line 13
    .line 14
    iget-object v1, v1, Ll/C;->K:Ll/m;

    .line 15
    .line 16
    iget v1, v1, Ll/m;->k:I

    .line 17
    .line 18
    iput v1, v0, Lm/k;->I:I

    .line 19
    .line 20
    iget-object v0, v0, Lm/k;->o:Ll/v;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-interface {v0, p1}, Ll/v;->q(Ll/k;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    return p1

    .line 29
    :cond_1
    return v2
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

.method public r(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->u(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/view/View;->clearAnimation()V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->removeViewAt(I)V

    .line 18
    .line 19
    .line 20
    return-void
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

.method public s()Lj2/e;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lj2/h;

    .line 4
    .line 5
    invoke-virtual {v0}, LW1/e;->u()Landroid/os/IInterface;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lj2/e;

    .line 10
    .line 11
    return-object v0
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
.end method

.method public v(I)Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lr0/L;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lr0/L;->u(I)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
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

.method public w(Ld1/y;)Ld1/s;
    .locals 3

    .line 1
    iget v0, p0, Landroidx/media/j;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p1, Ld1/E;

    .line 7
    .line 8
    invoke-direct {p1, p0}, Ld1/E;-><init>(Ld1/D;)V

    .line 9
    .line 10
    .line 11
    return-object p1

    .line 12
    :pswitch_0
    new-instance v0, Ld1/c;

    .line 13
    .line 14
    const-class v1, Landroid/net/Uri;

    .line 15
    .line 16
    const-class v2, Landroid/content/res/AssetFileDescriptor;

    .line 17
    .line 18
    invoke-virtual {p1, v1, v2}, Ld1/y;->b(Ljava/lang/Class;Ljava/lang/Class;)Ld1/s;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object v1, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, Landroid/content/res/Resources;

    .line 25
    .line 26
    invoke-direct {v0, v1, p1}, Ld1/c;-><init>(Landroid/content/res/Resources;Ld1/s;)V

    .line 27
    .line 28
    .line 29
    return-object v0

    .line 30
    :pswitch_1
    new-instance p1, Ld1/c;

    .line 31
    .line 32
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, Landroid/content/res/AssetManager;

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-direct {p1, v1, v0, p0}, Ld1/c;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-object p1

    .line 41
    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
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

.method public x()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lr0/L;

    .line 4
    .line 5
    invoke-virtual {v0}, Lr0/L;->F()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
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
.end method

.method public z(Lh5/c;Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget v0, p0, Landroidx/media/j;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "call"

    .line 7
    .line 8
    invoke-static {p1, v0}, LI4/d;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p2}, Lcom/bumptech/glide/e;->s(Ljava/lang/Throwable;)Lv4/c;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object p2, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p2, LP4/d;

    .line 18
    .line 19
    invoke-virtual {p2, p1}, LP4/d;->d(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_0
    iget-object p1, p0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p1, Lh5/g;

    .line 26
    .line 27
    invoke-static {p1, p2}, Lcom/anagh/openliquid/internal/compat/u;->s(Lh5/g;Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :pswitch_data_0
    .packed-switch 0x9
        :pswitch_0
    .end packed-switch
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
