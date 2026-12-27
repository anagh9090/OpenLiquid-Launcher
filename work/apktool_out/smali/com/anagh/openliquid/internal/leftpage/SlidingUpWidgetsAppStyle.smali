.class public Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;
.super LA3/f;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Lcom/anagh/openliquid/internal/d1;


# static fields
.field public static final synthetic f0:I


# instance fields
.field public final V:Lcom/anagh/openliquid/internal/Launcher;

.field public W:Lp3/l;

.field public a0:Landroidx/viewpager2/widget/ViewPager2;

.field public b0:Z

.field public c0:Lcom/anagh/openliquid/internal/editscreen/FrameLayoutRound;

.field public final d0:Landroid/graphics/Rect;

.field public e0:Lo3/e;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LA3/f;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    new-instance p2, Landroid/graphics/Rect;

    .line 5
    .line 6
    invoke-direct {p2}, Landroid/graphics/Rect;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->d0:Landroid/graphics/Rect;

    .line 10
    .line 11
    check-cast p1, Lcom/anagh/openliquid/internal/Launcher;

    .line 12
    .line 13
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->V:Lcom/anagh/openliquid/internal/Launcher;

    .line 14
    .line 15
    iget-boolean p1, p1, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 16
    .line 17
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->b0:Z

    .line 18
    .line 19
    return-void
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
.method public onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->W:Lp3/l;

    .line 2
    .line 3
    if-eqz p1, :cond_3

    .line 4
    .line 5
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->a0:Landroidx/viewpager2/widget/ViewPager2;

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    goto :goto_2

    .line 10
    :cond_0
    invoke-virtual {p1}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->W:Lp3/l;

    .line 15
    .line 16
    iget-object v0, v0, Lp3/l;->n:Ljava/util/ArrayList;

    .line 17
    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    if-ltz p1, :cond_2

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-lt p1, v1, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Lr3/c;

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 37
    :goto_1
    if-eqz p1, :cond_3

    .line 38
    .line 39
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->e0:Lo3/e;

    .line 40
    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    check-cast v0, LB3/o;

    .line 44
    .line 45
    iget-object v0, v0, LB3/o;->l:Landroid/view/KeyEvent$Callback;

    .line 46
    .line 47
    check-cast v0, Lo3/d;

    .line 48
    .line 49
    invoke-virtual {v0}, Lo3/d;->G()V

    .line 50
    .line 51
    .line 52
    new-instance v1, Lr3/a;

    .line 53
    .line 54
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 55
    .line 56
    .line 57
    iget-object v2, v0, Lo3/d;->y:Ljava/util/ArrayList;

    .line 58
    .line 59
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    iput v3, v1, Lr3/a;->c:I

    .line 64
    .line 65
    iget p1, p1, Lr3/c;->b:I

    .line 66
    .line 67
    iput p1, v1, Lr3/a;->e:I

    .line 68
    .line 69
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    new-instance p1, Ljava/lang/Thread;

    .line 73
    .line 74
    new-instance v2, Lo3/b;

    .line 75
    .line 76
    const/4 v3, 0x1

    .line 77
    invoke-direct {v2, v0, v1, v3}, Lo3/b;-><init>(Lo3/d;Lr3/a;I)V

    .line 78
    .line 79
    .line 80
    invoke-direct {p1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, Lo3/d;->x()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0}, Lo3/d;->y()V

    .line 90
    .line 91
    .line 92
    iget-object p1, v0, Lo3/d;->q:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 93
    .line 94
    const/4 v1, 0x0

    .line 95
    invoke-virtual {p1, v1}, Lcom/anagh/openliquid/internal/util/CustomZoomButton;->setVisibility(I)V

    .line 96
    .line 97
    .line 98
    iget-object p1, v0, Lo3/d;->p:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 99
    .line 100
    invoke-virtual {p1, v1}, Lcom/anagh/openliquid/internal/util/CustomZoomButton;->setVisibility(I)V

    .line 101
    .line 102
    .line 103
    :cond_3
    :goto_2
    return-void
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
.end method

.method public final onFinishInflate()V
    .locals 4

    .line 1
    invoke-super {p0}, LA3/f;->onFinishInflate()V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0a0265

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/anagh/openliquid/internal/editscreen/FrameLayoutRound;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->c0:Lcom/anagh/openliquid/internal/editscreen/FrameLayoutRound;

    .line 14
    .line 15
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->b0:Z

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    const v1, -0xe3e3e4

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const v1, -0x272728

    .line 24
    .line 25
    .line 26
    :goto_0
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/editscreen/FrameLayoutRound;->setDarkModeBackgroundColor(I)V

    .line 27
    .line 28
    .line 29
    const v0, 0x7f0a0069

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroidx/appcompat/widget/AppCompatButton;

    .line 37
    .line 38
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 39
    .line 40
    .line 41
    const v0, 0x7f0a049d

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Landroidx/viewpager2/widget/ViewPager2;

    .line 49
    .line 50
    iput-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->a0:Landroidx/viewpager2/widget/ViewPager2;

    .line 51
    .line 52
    const/4 v1, 0x1

    .line 53
    invoke-virtual {v0, v1}, Landroidx/viewpager2/widget/ViewPager2;->setOffscreenPageLimit(I)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->V:Lcom/anagh/openliquid/internal/Launcher;

    .line 57
    .line 58
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    const v2, 0x7f07030d

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    const v2, 0x7f07030e

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->a0:Landroidx/viewpager2/widget/ViewPager2;

    .line 81
    .line 82
    new-instance v3, Lcom/anagh/openliquid/themestudio/j;

    .line 83
    .line 84
    invoke-direct {v3, v0, v1}, Lcom/anagh/openliquid/themestudio/j;-><init>(II)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2, v3}, Landroidx/viewpager2/widget/ViewPager2;->setPageTransformer(LG0/j;)V

    .line 88
    .line 89
    .line 90
    const v0, 0x7f0a0260

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    new-instance v1, LC3/b;

    .line 98
    .line 99
    const/16 v2, 0xe

    .line 100
    .line 101
    invoke-direct {v1, v2, p0}, LC3/b;-><init>(ILjava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 105
    .line 106
    .line 107
    return-void
.end method

.method public setDarkMode(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->b0:Z

    .line 2
    .line 3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->c0:Lcom/anagh/openliquid/internal/editscreen/FrameLayoutRound;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const p1, -0xe3e3e4

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const p1, -0x272728

    .line 14
    .line 15
    .line 16
    :goto_0
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/editscreen/FrameLayoutRound;->setDarkModeBackgroundColor(I)V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void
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

.method public setInsets(Landroid/graphics/Rect;)V
    .locals 3

    .line 1
    new-instance p1, Landroid/graphics/Rect;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p1, v0, v0, v0, v0}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->d0:Landroid/graphics/Rect;

    .line 8
    .line 9
    invoke-virtual {p1, v1}, Landroid/graphics/Rect;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1, p1}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 16
    .line 17
    .line 18
    iget v1, p1, Landroid/graphics/Rect;->top:I

    .line 19
    .line 20
    iget p1, p1, Landroid/graphics/Rect;->bottom:I

    .line 21
    .line 22
    invoke-virtual {p0, v0, v1, v0, p1}, Landroid/view/View;->setPadding(IIII)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v0, v0, v0, v0}, Landroid/view/View;->setPadding(IIII)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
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

.method public setOnAddWidgetButtonClickListener(Lo3/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->e0:Lo3/e;

    .line 2
    .line 3
    return-void
    .line 4
    .line 5
    .line 6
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

.method public setWidgetsAppStyleList(Ljava/util/ArrayList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lr3/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lp3/l;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lp3/l;-><init>(Ljava/util/ArrayList;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->W:Lp3/l;

    .line 7
    .line 8
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->a0:Landroidx/viewpager2/widget/ViewPager2;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroidx/viewpager2/widget/ViewPager2;->setAdapter(Lr0/D;)V

    .line 11
    .line 12
    .line 13
    return-void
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

.method public final v()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->a0:Landroidx/viewpager2/widget/ViewPager2;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroidx/viewpager2/widget/ViewPager2;->setAdapter(Lr0/D;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->a0:Landroidx/viewpager2/widget/ViewPager2;

    .line 10
    .line 11
    iget-object v2, v0, Landroidx/viewpager2/widget/ViewPager2;->w:LI0/j;

    .line 12
    .line 13
    iget-object v2, v2, LI0/j;->l:Ljava/lang/Object;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {v0, v2, v2}, Landroidx/viewpager2/widget/ViewPager2;->b(IZ)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iput-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->W:Lp3/l;

    .line 20
    .line 21
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Lcom/bumptech/glide/c;->b(Landroid/content/Context;)Lcom/bumptech/glide/c;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/16 v1, 0x14

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/c;->e(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    .line 38
    :catchall_0
    return-void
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
