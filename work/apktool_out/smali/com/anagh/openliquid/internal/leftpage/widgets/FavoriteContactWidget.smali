.class public Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;
.super LD3/d;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# static fields
.field public static final synthetic s1:I


# instance fields
.field public final b1:Landroid/content/Context;

.field public final c1:Landroid/view/View;

.field public final d1:Landroid/widget/TextView;

.field public final e1:Landroidx/recyclerview/widget/RecyclerView;

.field public final f1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public final g1:LC3/d;

.field public h1:Ljava/util/ArrayList;

.field public i1:Z

.field public j1:Z

.field public final k1:Landroid/os/Handler;

.field public final l1:Lcom/google/android/gms/ads/internal/util/G;

.field public m1:Ljava/util/concurrent/atomic/AtomicReference;

.field public final n1:LM3/a;

.field public final o1:I

.field public final p1:Z

.field public q1:Landroid/view/View$OnClickListener;

.field public r1:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 3

    .line 3
    invoke-direct {p0, p1, p2, p3}, LD3/d;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    iput-object p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->h1:Ljava/util/ArrayList;

    const/4 p3, 0x0

    .line 5
    iput-boolean p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->j1:Z

    .line 6
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    iput-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->k1:Landroid/os/Handler;

    .line 7
    new-instance v0, Lcom/google/android/gms/ads/internal/util/G;

    const/4 v1, 0x1

    invoke-direct {v0, v1, p0}, Lcom/google/android/gms/ads/internal/util/G;-><init>(ILjava/lang/Object;)V

    iput-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->l1:Lcom/google/android/gms/ads/internal/util/G;

    .line 8
    new-instance v0, LM3/a;

    new-instance v1, Landroid/os/Handler;

    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    const/4 v2, 0x3

    invoke-direct {v0, p0, v1, v2}, LM3/a;-><init>(Ljava/lang/Object;Landroid/os/Handler;I)V

    iput-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->n1:LM3/a;

    .line 9
    iput-boolean p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->p1:Z

    .line 10
    iput-boolean p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->r1:Z

    if-eqz p2, :cond_0

    .line 11
    sget-object v0, Lcom/anagh/openliquid/g;->l:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p2

    .line 12
    invoke-virtual {p2, p3, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v0

    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->p1:Z

    .line 13
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 14
    :cond_0
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->b1:Landroid/content/Context;

    .line 15
    invoke-virtual {p0}, LD3/d;->o0()Z

    move-result p1

    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->i1:Z

    .line 16
    invoke-virtual {p0}, LD3/d;->getDefaultWidgetPadding()I

    move-result p1

    iput p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->o1:I

    .line 17
    iput-boolean p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->j1:Z

    .line 18
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->b1:Landroid/content/Context;

    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    const p2, 0x7f0d0071

    const/4 v0, 0x1

    invoke-virtual {p1, p2, p0, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->c1:Landroid/view/View;

    const p2, 0x7f0a01db

    .line 19
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->e1:Landroidx/recyclerview/widget/RecyclerView;

    .line 20
    invoke-virtual {p1, p3}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 21
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->c1:Landroid/view/View;

    const p2, 0x7f0a0122

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->d1:Landroid/widget/TextView;

    .line 22
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->c1:Landroid/view/View;

    const p2, 0x7f0a00d0

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->f1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 23
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 24
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->e1:Landroidx/recyclerview/widget/RecyclerView;

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Lr0/I;)V

    .line 25
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->e1:Landroidx/recyclerview/widget/RecyclerView;

    new-instance p2, LC3/d;

    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->b1:Landroid/content/Context;

    invoke-virtual {p0}, LD3/d;->o0()Z

    move-result v1

    .line 26
    invoke-direct {p2}, LC3/d;-><init>()V

    .line 27
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, p2, LC3/d;->q:Ljava/util/List;

    const/4 v2, -0x1

    .line 28
    iput v2, p2, LC3/d;->r:I

    .line 29
    iput-object v0, p2, LC3/d;->o:Landroid/content/Context;

    .line 30
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v2

    iput-object v2, p2, LC3/d;->p:Landroid/view/LayoutInflater;

    const/high16 v2, 0x10a0000

    .line 31
    invoke-static {v0, v2}, Landroid/view/animation/AnimationUtils;->loadAnimation(Landroid/content/Context;I)Landroid/view/animation/Animation;

    move-result-object v0

    iput-object v0, p2, LC3/d;->s:Landroid/view/animation/Animation;

    .line 32
    iput-boolean v1, p2, LC3/d;->t:Z

    .line 33
    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->g1:LC3/d;

    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Lr0/D;)V

    .line 34
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->e1:Landroidx/recyclerview/widget/RecyclerView;

    new-instance p2, Landroidx/recyclerview/widget/GridLayoutManager;

    const/4 v0, 0x4

    invoke-direct {p2, v0, p3}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(II)V

    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Lr0/L;)V

    .line 35
    invoke-virtual {p0, p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public static bridge synthetic I0(Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->getFavoriteContacts()V

    return-void
.end method

.method private getFavoriteContacts()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->b1:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lw3/j0;->x(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->j1:Z

    .line 11
    .line 12
    new-instance v0, Lcom/anagh/openliquid/internal/appslibrary/k;

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-direct {v0, v1, p0}, Lcom/anagh/openliquid/internal/appslibrary/k;-><init>(ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    new-instance v1, Lo4/a;

    .line 19
    .line 20
    invoke-direct {v1, v0}, Lo4/a;-><init>(Ljava/util/concurrent/Callable;)V

    .line 21
    .line 22
    .line 23
    sget-object v0, Lt4/f;->b:Lf4/e;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Le5/b;->T(Lf4/e;)Lo4/c;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {}, Lg4/b;->a()Lg4/e;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    new-instance v2, Lf5/h;

    .line 34
    .line 35
    const/16 v3, 0x1c

    .line 36
    .line 37
    invoke-direct {v2, v3, p0}, Lf5/h;-><init>(ILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    :try_start_0
    new-instance v3, Lo4/b;

    .line 41
    .line 42
    const/4 v4, 0x0

    .line 43
    invoke-direct {v3, v2, v1, v4}, Lo4/b;-><init>(Ljava/lang/Object;Lg4/e;I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v3}, Le5/b;->R(Lf4/b;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :catchall_0
    move-exception v0

    .line 51
    const-string v1, "subscribeActual failed"

    .line 52
    .line 53
    invoke-static {v0, v1, v0}, Lcom/google/android/gms/internal/ads/Up;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/NullPointerException;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    throw v0

    .line 58
    :catch_0
    move-exception v0

    .line 59
    throw v0

    .line 60
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->d1:Landroid/widget/TextView;

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->e1:Landroidx/recyclerview/widget/RecyclerView;

    .line 66
    .line 67
    const/4 v1, 0x4

    .line 68
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 69
    .line 70
    .line 71
    return-void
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


# virtual methods
.method public final C0()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->J0()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->L()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->L0()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 24
    .line 25
    .line 26
    :cond_1
    :goto_0
    return-void
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final E0(F)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 8
    .line 9
    .line 10
    :cond_0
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

.method public final J0()V
    .locals 2

    .line 1
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setGlassEnabled(Z)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getBackdropManager()Lm3/e;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, Lw3/j0;->l(Landroid/content/Context;)Lcom/anagh/openliquid/internal/Launcher;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void

    .line 46
    :cond_2
    :goto_0
    const/4 v0, 0x0

    .line 47
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setGlassEnabled(Z)V

    .line 48
    .line 49
    .line 50
    return-void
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

.method public final K0()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->b1:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lw3/j0;->x(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const v1, 0x7f0a01d8

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const v2, 0x7f0a01d9

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const/4 v3, 0x1

    .line 22
    const/4 v4, 0x0

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    if-nez v5, :cond_0

    .line 30
    .line 31
    const/4 v5, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v5, 0x0

    .line 34
    :goto_0
    const/16 v6, 0x8

    .line 35
    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    const/4 v7, 0x0

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/16 v7, 0x8

    .line 43
    .line 44
    :goto_1
    invoke-virtual {v1, v7}, Landroid/view/View;->setVisibility(I)V

    .line 45
    .line 46
    .line 47
    :cond_2
    if-eqz v2, :cond_4

    .line 48
    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    const/16 v1, 0x8

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_3
    const/4 v1, 0x0

    .line 55
    :goto_2
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 56
    .line 57
    .line 58
    :cond_4
    if-eqz v0, :cond_a

    .line 59
    .line 60
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->d1:Landroid/widget/TextView;

    .line 61
    .line 62
    invoke-virtual {v0, v6}, Landroid/view/View;->setVisibility(I)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->f1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 66
    .line 67
    invoke-virtual {v0, v6}, Landroid/view/View;->setVisibility(I)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-nez v0, :cond_5

    .line 75
    .line 76
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->r1:Z

    .line 77
    .line 78
    if-nez v0, :cond_5

    .line 79
    .line 80
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->b1:Landroid/content/Context;

    .line 81
    .line 82
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    sget-object v1, Landroid/provider/ContactsContract$Contacts;->CONTENT_STREQUENT_URI:Landroid/net/Uri;

    .line 87
    .line 88
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->n1:LM3/a;

    .line 89
    .line 90
    invoke-virtual {v0, v1, v3, v2}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 91
    .line 92
    .line 93
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->r1:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :catchall_0
    move-exception v0

    .line 97
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    :cond_5
    :goto_3
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->j1:Z

    .line 101
    .line 102
    if-eqz v0, :cond_7

    .line 103
    .line 104
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->h1:Ljava/util/ArrayList;

    .line 105
    .line 106
    if-eqz v0, :cond_6

    .line 107
    .line 108
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-lez v0, :cond_7

    .line 113
    .line 114
    :cond_6
    if-eqz v5, :cond_9

    .line 115
    .line 116
    :cond_7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->k1:Landroid/os/Handler;

    .line 117
    .line 118
    const/4 v1, 0x0

    .line 119
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    if-eqz v5, :cond_8

    .line 123
    .line 124
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->getFavoriteContacts()V

    .line 125
    .line 126
    .line 127
    goto :goto_4

    .line 128
    :cond_8
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->l1:Lcom/google/android/gms/ads/internal/util/G;

    .line 129
    .line 130
    const-wide/16 v2, 0x3e8

    .line 131
    .line 132
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 133
    .line 134
    .line 135
    :cond_9
    :goto_4
    return-void

    .line 136
    :cond_a
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->d1:Landroid/widget/TextView;

    .line 137
    .line 138
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 139
    .line 140
    .line 141
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->f1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 142
    .line 143
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 144
    .line 145
    .line 146
    return-void
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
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
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
.end method

.method public final L0()V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->b1:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v1}, Lw3/j0;->x(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const v2, 0x7f0a01d8

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Lcom/anagh/openliquid/internal/editscreen/ConstraintLayoutRound;

    .line 17
    .line 18
    const v3, 0x7f0a01d9

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    check-cast v3, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 26
    .line 27
    iget v4, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->o1:I

    .line 28
    .line 29
    invoke-virtual {v0}, LD3/d;->p0()Z

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    const/4 v6, 0x0

    .line 34
    if-eqz v5, :cond_0

    .line 35
    .line 36
    const/4 v4, 0x0

    .line 37
    const/4 v5, 0x0

    .line 38
    const/4 v8, 0x0

    .line 39
    const/4 v9, 0x0

    .line 40
    :goto_0
    const/4 v10, 0x0

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    iget-boolean v5, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->p1:Z

    .line 43
    .line 44
    if-eqz v5, :cond_1

    .line 45
    .line 46
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    const v5, 0x7f0703cf

    .line 51
    .line 52
    .line 53
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    const v8, 0x7f0703d0

    .line 62
    .line 63
    .line 64
    invoke-virtual {v5, v8}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 69
    .line 70
    .line 71
    move-result-object v8

    .line 72
    const v9, 0x7f0703ca

    .line 73
    .line 74
    .line 75
    invoke-virtual {v8, v9}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 76
    .line 77
    .line 78
    move-result v8

    .line 79
    int-to-float v9, v8

    .line 80
    move v10, v9

    .line 81
    move v9, v8

    .line 82
    move v8, v4

    .line 83
    goto :goto_1

    .line 84
    :cond_1
    move v5, v4

    .line 85
    move v8, v5

    .line 86
    move v9, v8

    .line 87
    goto :goto_0

    .line 88
    :goto_1
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 89
    .line 90
    .line 91
    move-result v11

    .line 92
    const v12, 0x7f0801c5

    .line 93
    .line 94
    .line 95
    const v13, 0x7f0801c4

    .line 96
    .line 97
    .line 98
    const/16 v14, 0x8

    .line 99
    .line 100
    if-eqz v2, :cond_9

    .line 101
    .line 102
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 103
    .line 104
    .line 105
    move-result-object v15

    .line 106
    check-cast v15, Landroid/widget/FrameLayout$LayoutParams;

    .line 107
    .line 108
    iget v7, v15, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 109
    .line 110
    if-ne v7, v4, :cond_2

    .line 111
    .line 112
    iget v7, v15, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 113
    .line 114
    if-ne v7, v5, :cond_2

    .line 115
    .line 116
    iget v7, v15, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 117
    .line 118
    if-ne v7, v8, :cond_2

    .line 119
    .line 120
    iget v7, v15, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 121
    .line 122
    if-eq v7, v9, :cond_3

    .line 123
    .line 124
    :cond_2
    invoke-virtual {v15, v4, v5, v8, v9}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v2, v15}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 128
    .line 129
    .line 130
    :cond_3
    if-eqz v1, :cond_4

    .line 131
    .line 132
    if-nez v11, :cond_4

    .line 133
    .line 134
    move v7, v10

    .line 135
    goto :goto_2

    .line 136
    :cond_4
    const/4 v7, 0x0

    .line 137
    :goto_2
    invoke-virtual {v2}, Landroid/view/View;->getElevation()F

    .line 138
    .line 139
    .line 140
    move-result v15

    .line 141
    cmpl-float v15, v15, v7

    .line 142
    .line 143
    if-eqz v15, :cond_5

    .line 144
    .line 145
    invoke-virtual {v2, v7}, Landroid/view/View;->setElevation(F)V

    .line 146
    .line 147
    .line 148
    :cond_5
    if-eqz v1, :cond_6

    .line 149
    .line 150
    const/4 v7, 0x0

    .line 151
    goto :goto_3

    .line 152
    :cond_6
    const/16 v7, 0x8

    .line 153
    .line 154
    :goto_3
    invoke-virtual {v2, v7}, Landroid/view/View;->setVisibility(I)V

    .line 155
    .line 156
    .line 157
    if-eqz v11, :cond_7

    .line 158
    .line 159
    invoke-virtual {v2, v6}, Landroid/view/View;->setBackgroundResource(I)V

    .line 160
    .line 161
    .line 162
    goto :goto_5

    .line 163
    :cond_7
    invoke-virtual {v0}, LD3/d;->o0()Z

    .line 164
    .line 165
    .line 166
    move-result v7

    .line 167
    if-eqz v7, :cond_8

    .line 168
    .line 169
    const v7, 0x7f0801c4

    .line 170
    .line 171
    .line 172
    goto :goto_4

    .line 173
    :cond_8
    const v7, 0x7f0801c5

    .line 174
    .line 175
    .line 176
    :goto_4
    invoke-virtual {v2, v7}, Landroid/view/View;->setBackgroundResource(I)V

    .line 177
    .line 178
    .line 179
    :cond_9
    :goto_5
    if-eqz v3, :cond_11

    .line 180
    .line 181
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    check-cast v2, Landroid/widget/FrameLayout$LayoutParams;

    .line 186
    .line 187
    iget v7, v2, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 188
    .line 189
    if-ne v7, v4, :cond_a

    .line 190
    .line 191
    iget v7, v2, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 192
    .line 193
    if-ne v7, v5, :cond_a

    .line 194
    .line 195
    iget v7, v2, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 196
    .line 197
    if-ne v7, v8, :cond_a

    .line 198
    .line 199
    iget v7, v2, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 200
    .line 201
    if-eq v7, v9, :cond_b

    .line 202
    .line 203
    :cond_a
    invoke-virtual {v2, v4, v5, v8, v9}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v3, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 207
    .line 208
    .line 209
    :cond_b
    if-nez v1, :cond_c

    .line 210
    .line 211
    if-nez v11, :cond_c

    .line 212
    .line 213
    move v7, v10

    .line 214
    goto :goto_6

    .line 215
    :cond_c
    const/4 v7, 0x0

    .line 216
    :goto_6
    invoke-virtual {v3}, Landroid/view/View;->getElevation()F

    .line 217
    .line 218
    .line 219
    move-result v2

    .line 220
    cmpl-float v2, v2, v7

    .line 221
    .line 222
    if-eqz v2, :cond_d

    .line 223
    .line 224
    invoke-virtual {v3, v7}, Landroid/view/View;->setElevation(F)V

    .line 225
    .line 226
    .line 227
    :cond_d
    if-eqz v1, :cond_e

    .line 228
    .line 229
    goto :goto_7

    .line 230
    :cond_e
    const/4 v14, 0x0

    .line 231
    :goto_7
    invoke-virtual {v3, v14}, Landroid/view/View;->setVisibility(I)V

    .line 232
    .line 233
    .line 234
    if-eqz v11, :cond_f

    .line 235
    .line 236
    invoke-virtual {v3, v6}, Landroid/view/View;->setBackgroundResource(I)V

    .line 237
    .line 238
    .line 239
    goto :goto_8

    .line 240
    :cond_f
    invoke-virtual {v0}, LD3/d;->o0()Z

    .line 241
    .line 242
    .line 243
    move-result v1

    .line 244
    if-eqz v1, :cond_10

    .line 245
    .line 246
    const v12, 0x7f0801c4

    .line 247
    .line 248
    .line 249
    :cond_10
    invoke-virtual {v3, v12}, Landroid/view/View;->setBackgroundResource(I)V

    .line 250
    .line 251
    .line 252
    :cond_11
    :goto_8
    iget-object v1, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->g1:LC3/d;

    .line 253
    .line 254
    if-eqz v1, :cond_14

    .line 255
    .line 256
    if-nez v11, :cond_12

    .line 257
    .line 258
    invoke-virtual {v0}, LD3/d;->o0()Z

    .line 259
    .line 260
    .line 261
    move-result v2

    .line 262
    if-eqz v2, :cond_13

    .line 263
    .line 264
    :cond_12
    const/4 v6, 0x1

    .line 265
    :cond_13
    iput-boolean v6, v1, LC3/d;->t:Z

    .line 266
    .line 267
    invoke-virtual {v1}, Lr0/D;->f()V

    .line 268
    .line 269
    .line 270
    :cond_14
    invoke-virtual {v0, v4, v5, v8}, LD3/d;->A0(III)V

    .line 271
    .line 272
    .line 273
    return-void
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
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
.end method

.method public getGlassHeight()I
    .locals 2

    .line 1
    const v0, 0x7f0a01d8

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-lez v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    return v0

    .line 21
    :cond_0
    invoke-super {p0}, LD3/d;->getGlassHeight()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    return v0
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public getGlassLeft()F
    .locals 1

    .line 1
    const v0, 0x7f0a01d8

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    int-to-float v0, v0

    .line 15
    return v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0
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

.method public getGlassTop()F
    .locals 1

    .line 1
    const v0, 0x7f0a01d8

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    int-to-float v0, v0

    .line 15
    return v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0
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

.method public getGlassWidth()I
    .locals 2

    .line 1
    const v0, 0x7f0a01d8

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-lez v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    return v0

    .line 21
    :cond_0
    invoke-super {p0}, LD3/d;->getGlassWidth()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    return v0
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final i0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->m1:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lh4/b;->b()V

    .line 6
    .line 7
    .line 8
    :cond_0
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
.end method

.method public final j0(Z)V
    .locals 4

    .line 1
    const v0, 0x7f0a01d9

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    iget-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->b1:Landroid/content/Context;

    .line 22
    .line 23
    invoke-static {v3}, Lw3/j0;->x(Landroid/content/Context;)Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    :cond_1
    if-nez p1, :cond_2

    .line 33
    .line 34
    if-nez v1, :cond_2

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_a

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_2
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->i1:Z

    .line 47
    .line 48
    invoke-virtual {p0}, LD3/d;->o0()Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-ne p1, v0, :cond_3

    .line 53
    .line 54
    if-eqz v1, :cond_6

    .line 55
    .line 56
    :cond_3
    invoke-virtual {p0}, LD3/d;->o0()Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->i1:Z

    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->L0()V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->g1:LC3/d;

    .line 66
    .line 67
    if-eqz v0, :cond_6

    .line 68
    .line 69
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    if-nez v2, :cond_5

    .line 74
    .line 75
    if-eqz p1, :cond_4

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_4
    const/4 p1, 0x0

    .line 79
    goto :goto_2

    .line 80
    :cond_5
    :goto_1
    const/4 p1, 0x1

    .line 81
    :goto_2
    iput-boolean p1, v0, LC3/d;->t:Z

    .line 82
    .line 83
    invoke-virtual {v0}, Lr0/D;->f()V

    .line 84
    .line 85
    .line 86
    :cond_6
    if-nez v1, :cond_7

    .line 87
    .line 88
    if-eqz v3, :cond_9

    .line 89
    .line 90
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->j1:Z

    .line 91
    .line 92
    if-nez p1, :cond_9

    .line 93
    .line 94
    :cond_7
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    if-eqz p1, :cond_8

    .line 99
    .line 100
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 101
    .line 102
    .line 103
    :cond_8
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->K0()V

    .line 104
    .line 105
    .line 106
    :cond_9
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    if-eqz p1, :cond_a

    .line 111
    .line 112
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 113
    .line 114
    .line 115
    :cond_a
    return-void
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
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

.method public final onAttachedToWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, LD3/d;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->J0()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LD3/d;->F0()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->L0()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->K0()V

    .line 14
    .line 15
    .line 16
    return-void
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

.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a00d0

    .line 6
    .line 7
    .line 8
    if-ne p1, v0, :cond_1

    .line 9
    .line 10
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->b1:Landroid/content/Context;

    .line 11
    .line 12
    instance-of v0, p1, Lcom/anagh/openliquid/internal/Launcher;

    .line 13
    .line 14
    if-eqz v0, :cond_3

    .line 15
    .line 16
    check-cast p1, Lcom/anagh/openliquid/internal/Launcher;

    .line 17
    .line 18
    sget-boolean v0, Lcom/anagh/openliquid/internal/f3;->h:Z

    .line 19
    .line 20
    if-eqz v0, :cond_3

    .line 21
    .line 22
    invoke-static {p1}, Lk/k;->z(Landroid/app/Activity;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const-string v1, "android.permission.READ_CONTACTS"

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    filled-new-array {v1}, [Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const/16 v1, 0x44

    .line 35
    .line 36
    invoke-static {p1, v0, v1}, Landroid/support/v4/media/session/i;->E(Landroid/app/Activity;[Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    invoke-static {p1, v1}, Lw3/j0;->E(Landroid/app/Activity;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->q1:Landroid/view/View$OnClickListener;

    .line 51
    .line 52
    if-eqz p1, :cond_3

    .line 53
    .line 54
    if-eq p1, p0, :cond_3

    .line 55
    .line 56
    invoke-interface {p1, p0}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-static {p1}, Lw3/j0;->l(Landroid/content/Context;)Lcom/anagh/openliquid/internal/Launcher;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    if-eqz p1, :cond_3

    .line 69
    .line 70
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->isShaking()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-nez p1, :cond_3

    .line 75
    .line 76
    :try_start_0
    new-instance p1, Landroid/content/Intent;

    .line 77
    .line 78
    const-string v0, "android.intent.action.VIEW"

    .line 79
    .line 80
    sget-object v1, Landroid/provider/ContactsContract$Contacts;->CONTENT_URI:Landroid/net/Uri;

    .line 81
    .line 82
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 83
    .line 84
    .line 85
    const/high16 v0, 0x10000000

    .line 86
    .line 87
    invoke-virtual {p1, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 88
    .line 89
    .line 90
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->b1:Landroid/content/Context;

    .line 91
    .line 92
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :catch_0
    move-exception p1

    .line 97
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    :cond_3
    return-void
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
.end method

.method public final onDetachedFromWindow()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->k1:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->m1:Ljava/util/concurrent/atomic/AtomicReference;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Lh4/b;->e()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->m1:Ljava/util/concurrent/atomic/AtomicReference;

    .line 18
    .line 19
    invoke-interface {v0}, Lh4/b;->b()V

    .line 20
    .line 21
    .line 22
    :cond_0
    iput-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->m1:Ljava/util/concurrent/atomic/AtomicReference;

    .line 23
    .line 24
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 25
    .line 26
    .line 27
    invoke-super {p0}, LD3/d;->onDetachedFromWindow()V

    .line 28
    .line 29
    .line 30
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->r1:Z

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->b1:Landroid/content/Context;

    .line 36
    .line 37
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->n1:LM3/a;

    .line 42
    .line 43
    invoke-virtual {v0, v2}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    :catchall_0
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->r1:Z

    .line 47
    .line 48
    :cond_1
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_4

    .line 53
    .line 54
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->h1:Ljava/util/ArrayList;

    .line 55
    .line 56
    if-eqz v0, :cond_2

    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 59
    .line 60
    .line 61
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->g1:LC3/d;

    .line 62
    .line 63
    if-eqz v0, :cond_3

    .line 64
    .line 65
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 66
    .line 67
    iput-object v2, v0, LC3/d;->q:Ljava/util/List;

    .line 68
    .line 69
    invoke-virtual {v0}, Lr0/D;->f()V

    .line 70
    .line 71
    .line 72
    :cond_3
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->j1:Z

    .line 73
    .line 74
    :cond_4
    return-void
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

.method public final onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    sget-boolean p1, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-nez p1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->J0()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 34
    .line 35
    .line 36
    :cond_1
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
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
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
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
.end method

.method public final onMeasure(II)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LD3/d;->p0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/high16 v1, 0x40000000    # 2.0f

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    :cond_0
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-lez v0, :cond_1

    .line 24
    .line 25
    if-lez p2, :cond_1

    .line 26
    .line 27
    invoke-static {v0, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    invoke-static {p2, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onMeasure(II)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-gtz p1, :cond_3

    .line 44
    .line 45
    iget-object p2, p0, LD3/d;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 46
    .line 47
    if-eqz p2, :cond_2

    .line 48
    .line 49
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    if-eqz p2, :cond_2

    .line 54
    .line 55
    iget-object p1, p0, LD3/d;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iget p1, p1, Lcom/anagh/openliquid/internal/b0;->n:I

    .line 62
    .line 63
    :cond_2
    if-gtz p1, :cond_3

    .line 64
    .line 65
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iget p1, p1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 74
    .line 75
    :cond_3
    div-int/lit8 p2, p1, 0x2

    .line 76
    .line 77
    invoke-static {p1, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    invoke-static {p2, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 82
    .line 83
    .line 84
    move-result p2

    .line 85
    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onMeasure(II)V

    .line 86
    .line 87
    .line 88
    return-void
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
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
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
.end method

.method public final onWindowVisibilityChanged(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onWindowVisibilityChanged(I)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_1

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    const p1, 0x7f0a01d9

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-nez p1, :cond_1

    .line 32
    .line 33
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->b1:Landroid/content/Context;

    .line 34
    .line 35
    invoke-static {p1}, Lw3/j0;->x(Landroid/content/Context;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->L0()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_0

    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 51
    .line 52
    .line 53
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->K0()V

    .line 54
    .line 55
    .line 56
    :cond_1
    return-void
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

.method public setOnClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    if-eq p1, p0, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->q1:Landroid/view/View$OnClickListener;

    .line 4
    .line 5
    :cond_0
    invoke-super {p0, p0}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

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
.end method
