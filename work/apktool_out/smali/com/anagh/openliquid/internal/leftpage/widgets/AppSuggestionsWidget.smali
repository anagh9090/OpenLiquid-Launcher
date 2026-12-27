.class public Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;
.super LD3/d;
.source "SourceFile"


# static fields
.field public static final l1:Landroid/os/Handler;

.field public static final m1:Ljava/util/WeakHashMap;

.field public static volatile n1:Ljava/util/List;

.field public static volatile o1:J

.field public static volatile p1:J

.field public static volatile q1:J

.field public static volatile r1:Z

.field public static s1:Z

.field public static t1:Lcom/anagh/openliquid/internal/leftpage/widgets/c;

.field public static u1:Ljava/util/concurrent/atomic/AtomicReference;

.field public static v1:Landroid/content/pm/LauncherApps;

.field public static w1:Lcom/anagh/openliquid/internal/leftpage/widgets/e;

.field public static x1:Landroid/content/BroadcastReceiver;

.field public static y1:Landroid/content/Context;


# instance fields
.field public final b1:Landroid/content/Context;

.field public final c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

.field public d1:Ljava/util/List;

.field public e1:J

.field public final f1:I

.field public final g1:I

.field public h1:I

.field public i1:Z

.field public j1:Z

.field public k1:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->l1:Landroid/os/Handler;

    .line 11
    .line 12
    new-instance v0, Ljava/util/WeakHashMap;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->m1:Ljava/util/WeakHashMap;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    sput-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->n1:Ljava/util/List;

    .line 21
    .line 22
    const-wide/16 v1, 0x0

    .line 23
    .line 24
    sput-wide v1, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->o1:J

    .line 25
    .line 26
    sput-wide v1, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->p1:J

    .line 27
    .line 28
    const-wide/16 v1, -0x1

    .line 29
    .line 30
    sput-wide v1, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->q1:J

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    sput-boolean v1, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->r1:Z

    .line 34
    .line 35
    sput-boolean v1, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->s1:Z

    .line 36
    .line 37
    sput-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->t1:Lcom/anagh/openliquid/internal/leftpage/widgets/c;

    .line 38
    .line 39
    sput-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->u1:Ljava/util/concurrent/atomic/AtomicReference;

    .line 40
    .line 41
    sput-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->v1:Landroid/content/pm/LauncherApps;

    .line 42
    .line 43
    sput-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->w1:Lcom/anagh/openliquid/internal/leftpage/widgets/e;

    .line 44
    .line 45
    sput-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->x1:Landroid/content/BroadcastReceiver;

    .line 46
    .line 47
    sput-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->y1:Landroid/content/Context;

    .line 48
    .line 49
    return-void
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

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    const/4 v0, 0x2

    .line 3
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 2

    .line 4
    invoke-direct {p0, p1, p2, p3}, LD3/d;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p2, 0x0

    .line 5
    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->d1:Ljava/util/List;

    const-wide/16 v0, -0x1

    .line 6
    iput-wide v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->e1:J

    const/4 p3, 0x0

    .line 7
    iput p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->h1:I

    .line 8
    iput-boolean p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->j1:Z

    .line 9
    iput p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->k1:I

    .line 10
    iput p4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->f1:I

    .line 11
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->b1:Landroid/content/Context;

    .line 12
    invoke-virtual {p0}, LD3/d;->o0()Z

    move-result v0

    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->i1:Z

    .line 13
    instance-of v0, p1, Lcom/anagh/openliquid/internal/Launcher;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/anagh/openliquid/internal/Launcher;

    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 14
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    move-result-object v1

    iget v1, v1, Lcom/anagh/openliquid/internal/b0;->E:I

    iput v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->g1:I

    .line 15
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    move-result-object v0

    iget v0, v0, Lcom/anagh/openliquid/internal/b0;->G:I

    iput v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->h1:I

    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f0700b6

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v0

    iput v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->g1:I

    .line 17
    :goto_0
    invoke-virtual {p0, p3}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 18
    invoke-virtual {p0, p3}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    const/4 v0, 0x1

    if-ne p4, v0, :cond_1

    const/4 p4, 0x2

    goto :goto_1

    :cond_1
    const/4 p4, 0x4

    .line 19
    :goto_1
    new-instance v1, Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    invoke-direct {v1, p1, p0, p4}, Lcom/anagh/openliquid/internal/leftpage/widgets/i;-><init>(Landroid/content/Context;Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;I)V

    iput-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 20
    iget p4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->h1:I

    if-lez p4, :cond_2

    .line 21
    iput p4, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->r:I

    .line 22
    :cond_2
    new-instance p4, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v1, -0x1

    invoke-direct {p4, v1, v1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 23
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    invoke-virtual {p0, v1, p3, p4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 24
    iget-object p3, p0, LD3/d;->P0:Lcom/anagh/openliquid/internal/Launcher;

    if-eqz p3, :cond_3

    goto :goto_2

    :cond_3
    invoke-static {p1}, Lw3/j0;->l(Landroid/content/Context;)Lcom/anagh/openliquid/internal/Launcher;

    move-result-object p3

    :goto_2
    if-eqz p3, :cond_4

    .line 25
    new-instance p1, Lcom/anagh/openliquid/internal/util/DeleteCircleView;

    .line 26
    invoke-direct {p1, p3, p2}, Lcom/anagh/openliquid/internal/util/DeleteCircleView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const p2, 0x7f0a0221

    .line 27
    invoke-virtual {p1, p2}, Landroid/view/View;->setId(I)V

    .line 28
    invoke-virtual {p1, v0}, Landroid/view/View;->setClickable(Z)V

    .line 29
    invoke-virtual {p1, v0}, Landroid/view/View;->setFocusable(Z)V

    const/16 p2, 0x8

    .line 30
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const p3, 0x7f07012a

    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p2

    .line 32
    new-instance p3, Landroid/widget/FrameLayout$LayoutParams;

    const p4, 0x800033

    invoke-direct {p3, p2, p2, p4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    .line 33
    invoke-virtual {p0, p1, p3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 34
    :cond_4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->X0()V

    return-void
.end method

.method public static K0()V
    .locals 2

    .line 1
    sget-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->t1:Lcom/anagh/openliquid/internal/leftpage/widgets/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->l1:Landroid/os/Handler;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    sput-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->t1:Lcom/anagh/openliquid/internal/leftpage/widgets/c;

    .line 12
    .line 13
    :cond_0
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
.end method

.method public static M0()V
    .locals 1

    .line 1
    sget-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->u1:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lh4/b;->e()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->u1:Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    .line 13
    invoke-interface {v0}, Lh4/b;->b()V

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    sput-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->u1:Ljava/util/concurrent/atomic/AtomicReference;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    sput-boolean v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->s1:Z

    .line 21
    .line 22
    return-void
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

.method public static N0()V
    .locals 4

    .line 1
    sget-wide v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->p1:J

    .line 2
    .line 3
    const-wide/16 v2, 0x1

    .line 4
    .line 5
    add-long/2addr v0, v2

    .line 6
    sput-wide v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->p1:J

    .line 7
    .line 8
    const-wide/16 v0, 0x0

    .line 9
    .line 10
    sput-wide v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->o1:J

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    sput-boolean v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->r1:Z

    .line 14
    .line 15
    invoke-static {}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->K0()V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->P0()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    const-wide/16 v1, 0xb4

    .line 25
    .line 26
    invoke-static {v1, v2, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->W0(JZ)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public static O0()V
    .locals 4

    .line 1
    sget-wide v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->p1:J

    .line 2
    .line 3
    const-wide/16 v2, 0x1

    .line 4
    .line 5
    add-long/2addr v0, v2

    .line 6
    sput-wide v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->p1:J

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    sput-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->n1:Ljava/util/List;

    .line 10
    .line 11
    const-wide/16 v0, -0x1

    .line 12
    .line 13
    sput-wide v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->q1:J

    .line 14
    .line 15
    const-wide/16 v0, 0x0

    .line 16
    .line 17
    sput-wide v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->o1:J

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    sput-boolean v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->r1:Z

    .line 21
    .line 22
    invoke-static {}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->K0()V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->M0()V

    .line 26
    .line 27
    .line 28
    invoke-static {}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->P0()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    const-wide/16 v1, 0xfa

    .line 35
    .line 36
    invoke-static {v1, v2, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->W0(JZ)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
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

.method public static P0()Z
    .locals 3

    .line 1
    sget-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->m1:Ljava/util/WeakHashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/WeakHashMap;->keySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {v1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    invoke-virtual {v1}, Landroid/view/View;->getWindowVisibility()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_0

    .line 36
    .line 37
    invoke-virtual {v1}, Landroid/view/View;->isShown()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_0

    .line 42
    .line 43
    const/4 v0, 0x1

    .line 44
    return v0

    .line 45
    :cond_1
    const/4 v0, 0x0

    .line 46
    return v0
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

.method public static Q0()V
    .locals 3

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->O0()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    sget-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->l1:Landroid/os/Handler;

    .line 16
    .line 17
    new-instance v1, LD3/j;

    .line 18
    .line 19
    const/4 v2, 0x5

    .line 20
    invoke-direct {v1, v2}, LD3/j;-><init>(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 24
    .line 25
    .line 26
    return-void
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public static R0()V
    .locals 3

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->N0()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    sget-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->l1:Landroid/os/Handler;

    .line 16
    .line 17
    new-instance v1, LD3/j;

    .line 18
    .line 19
    const/4 v2, 0x4

    .line 20
    invoke-direct {v1, v2}, LD3/j;-><init>(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 24
    .line 25
    .line 26
    return-void
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public static S0(Landroid/content/Context;)V
    .locals 4

    .line 1
    sget-boolean v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->s1:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->M0()V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    sput-boolean v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->s1:Z

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    sput-boolean v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->r1:Z

    .line 14
    .line 15
    sget-wide v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->p1:J

    .line 16
    .line 17
    new-instance v2, Lcom/anagh/openliquid/internal/leftpage/widgets/d;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-direct {v2, p0, v3}, Lcom/anagh/openliquid/internal/leftpage/widgets/d;-><init>(Landroid/content/Context;I)V

    .line 21
    .line 22
    .line 23
    new-instance p0, Lo4/a;

    .line 24
    .line 25
    invoke-direct {p0, v2}, Lo4/a;-><init>(Ljava/util/concurrent/Callable;)V

    .line 26
    .line 27
    .line 28
    sget-object v2, Lt4/f;->b:Lf4/e;

    .line 29
    .line 30
    invoke-virtual {p0, v2}, Le5/b;->T(Lf4/e;)Lo4/c;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-static {}, Lg4/b;->a()Lg4/e;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    new-instance v3, Lcom/google/android/gms/internal/ads/J;

    .line 39
    .line 40
    invoke-direct {v3, v0, v1}, Lcom/google/android/gms/internal/ads/J;-><init>(J)V

    .line 41
    .line 42
    .line 43
    :try_start_0
    new-instance v0, Lo4/b;

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-direct {v0, v3, v2, v1}, Lo4/b;-><init>(Ljava/lang/Object;Lg4/e;I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v0}, Le5/b;->R(Lf4/b;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :catchall_0
    move-exception p0

    .line 54
    const-string v0, "subscribeActual failed"

    .line 55
    .line 56
    invoke-static {p0, v0, p0}, Lcom/google/android/gms/internal/ads/Up;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/NullPointerException;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    throw p0

    .line 61
    :catch_0
    move-exception p0

    .line 62
    throw p0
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

.method public static T0()V
    .locals 3

    .line 1
    sget-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->m1:Ljava/util/WeakHashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/WeakHashMap;->keySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {v1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->U0()V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return-void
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

.method public static W0(JZ)V
    .locals 3

    .line 1
    sget-boolean v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->s1:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->t1:Lcom/anagh/openliquid/internal/leftpage/widgets/c;

    .line 9
    .line 10
    const-wide/16 v1, 0x0

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    cmp-long v0, p0, v1

    .line 15
    .line 16
    if-lez v0, :cond_1

    .line 17
    .line 18
    if-nez p2, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-static {}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->getActiveAppContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    :goto_0
    return-void

    .line 28
    :cond_2
    invoke-static {}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->K0()V

    .line 29
    .line 30
    .line 31
    if-eqz p2, :cond_3

    .line 32
    .line 33
    sget-boolean p2, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->s1:Z

    .line 34
    .line 35
    if-eqz p2, :cond_3

    .line 36
    .line 37
    invoke-static {}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->M0()V

    .line 38
    .line 39
    .line 40
    :cond_3
    cmp-long p2, p0, v1

    .line 41
    .line 42
    if-gtz p2, :cond_4

    .line 43
    .line 44
    invoke-static {v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->S0(Landroid/content/Context;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_4
    new-instance p2, Lcom/anagh/openliquid/internal/leftpage/widgets/c;

    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    invoke-direct {p2, v0, v1}, Lcom/anagh/openliquid/internal/leftpage/widgets/c;-><init>(Landroid/content/Context;I)V

    .line 52
    .line 53
    .line 54
    sput-object p2, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->t1:Lcom/anagh/openliquid/internal/leftpage/widgets/c;

    .line 55
    .line 56
    sget-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->l1:Landroid/os/Handler;

    .line 57
    .line 58
    invoke-virtual {v0, p2, p0, p1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 59
    .line 60
    .line 61
    return-void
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

.method private static getActiveAppContext()Landroid/content/Context;
    .locals 3

    .line 1
    sget-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->m1:Ljava/util/WeakHashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/WeakHashMap;->keySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    return-object v0

    .line 40
    :cond_1
    const/4 v0, 0x0

    .line 41
    return-object v0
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
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->J0()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->L()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->X0()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->U0()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    return-void
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final E0(F)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    invoke-static {}, Lw3/M;->K()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 27
    .line 28
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->b(F)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final I0(Ljava/util/List;J)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-wide/from16 v2, p2

    .line 6
    .line 7
    if-eqz v1, :cond_b

    .line 8
    .line 9
    iget-object v4, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 10
    .line 11
    if-nez v4, :cond_0

    .line 12
    .line 13
    goto/16 :goto_7

    .line 14
    .line 15
    :cond_0
    iget-wide v5, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->e1:J

    .line 16
    .line 17
    const/4 v7, 0x0

    .line 18
    const/4 v8, 0x1

    .line 19
    cmp-long v9, v5, v2

    .line 20
    .line 21
    if-eqz v9, :cond_1

    .line 22
    .line 23
    const/4 v5, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 v5, 0x0

    .line 26
    :goto_0
    if-nez v5, :cond_2

    .line 27
    .line 28
    iget-object v6, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->d1:Ljava/util/List;

    .line 29
    .line 30
    if-ne v6, v1, :cond_2

    .line 31
    .line 32
    goto/16 :goto_7

    .line 33
    .line 34
    :cond_2
    iput-object v1, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->d1:Ljava/util/List;

    .line 35
    .line 36
    iput-wide v2, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->e1:J

    .line 37
    .line 38
    invoke-virtual {v0}, LD3/d;->q0()Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    xor-int/2addr v2, v8

    .line 43
    iput-boolean v2, v4, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->s:Z

    .line 44
    .line 45
    iget-object v2, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 46
    .line 47
    invoke-virtual {v0}, LD3/d;->o0()Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    iget v6, v2, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->m:I

    .line 59
    .line 60
    invoke-static {v4, v6}, Ljava/lang/Math;->min(II)I

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    const/4 v9, 0x0

    .line 65
    :goto_1
    if-ge v9, v6, :cond_b

    .line 66
    .line 67
    iget-object v10, v2, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->o:[Lcom/anagh/openliquid/internal/leftpage/widgets/f;

    .line 68
    .line 69
    aget-object v10, v10, v9

    .line 70
    .line 71
    const/4 v11, 0x0

    .line 72
    if-ge v9, v4, :cond_3

    .line 73
    .line 74
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v12

    .line 78
    check-cast v12, LE3/h;

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_3
    move-object v12, v11

    .line 82
    :goto_2
    iget-object v13, v2, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->p:[LE3/h;

    .line 83
    .line 84
    aget-object v14, v13, v9

    .line 85
    .line 86
    if-nez v12, :cond_6

    .line 87
    .line 88
    const/4 v12, 0x4

    .line 89
    if-nez v14, :cond_5

    .line 90
    .line 91
    invoke-virtual {v10}, Landroid/view/View;->getVisibility()I

    .line 92
    .line 93
    .line 94
    move-result v14

    .line 95
    if-eq v14, v12, :cond_4

    .line 96
    .line 97
    goto :goto_4

    .line 98
    :cond_4
    :goto_3
    const/16 v16, 0x1

    .line 99
    .line 100
    goto :goto_6

    .line 101
    :cond_5
    :goto_4
    aput-object v11, v13, v9

    .line 102
    .line 103
    invoke-virtual {v10}, Lcom/anagh/openliquid/internal/leftpage/widgets/f;->j0()V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v10, v12}, Landroid/view/View;->setVisibility(I)V

    .line 107
    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_6
    iget-object v11, v12, LE3/h;->d:Landroid/graphics/Bitmap;

    .line 111
    .line 112
    if-nez v5, :cond_7

    .line 113
    .line 114
    if-eqz v14, :cond_7

    .line 115
    .line 116
    iget-object v15, v14, LE3/h;->c:Ljava/lang/String;

    .line 117
    .line 118
    const/16 v16, 0x1

    .line 119
    .line 120
    iget-object v8, v12, LE3/h;->c:Ljava/lang/String;

    .line 121
    .line 122
    invoke-static {v15, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v8

    .line 126
    if-eqz v8, :cond_8

    .line 127
    .line 128
    iget-object v8, v14, LE3/h;->d:Landroid/graphics/Bitmap;

    .line 129
    .line 130
    if-eq v8, v11, :cond_9

    .line 131
    .line 132
    goto :goto_5

    .line 133
    :cond_7
    const/16 v16, 0x1

    .line 134
    .line 135
    :cond_8
    :goto_5
    aput-object v12, v13, v9

    .line 136
    .line 137
    :cond_9
    iget-boolean v8, v2, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->s:Z

    .line 138
    .line 139
    invoke-virtual {v10, v11, v8, v3}, Lcom/anagh/openliquid/internal/leftpage/widgets/f;->i0(Landroid/graphics/Bitmap;ZZ)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v10}, Landroid/view/View;->getVisibility()I

    .line 143
    .line 144
    .line 145
    move-result v8

    .line 146
    if-eqz v8, :cond_a

    .line 147
    .line 148
    invoke-virtual {v10, v7}, Landroid/view/View;->setVisibility(I)V

    .line 149
    .line 150
    .line 151
    iget-object v8, v2, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->q:[Z

    .line 152
    .line 153
    aget-boolean v11, v8, v9

    .line 154
    .line 155
    if-nez v11, :cond_a

    .line 156
    .line 157
    aput-boolean v16, v8, v9

    .line 158
    .line 159
    invoke-virtual {v10}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 160
    .line 161
    .line 162
    move-result-object v8

    .line 163
    invoke-virtual {v8}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 164
    .line 165
    .line 166
    const/4 v8, 0x0

    .line 167
    invoke-virtual {v10, v8}, Landroid/view/View;->setAlpha(F)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v10}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 171
    .line 172
    .line 173
    move-result-object v8

    .line 174
    const/high16 v10, 0x3f800000    # 1.0f

    .line 175
    .line 176
    invoke-virtual {v8, v10}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 177
    .line 178
    .line 179
    move-result-object v8

    .line 180
    const-wide/16 v10, 0xb4

    .line 181
    .line 182
    invoke-virtual {v8, v10, v11}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 183
    .line 184
    .line 185
    move-result-object v8

    .line 186
    invoke-virtual {v8}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 187
    .line 188
    .line 189
    :cond_a
    :goto_6
    add-int/lit8 v9, v9, 0x1

    .line 190
    .line 191
    const/4 v8, 0x1

    .line 192
    goto :goto_1

    .line 193
    :cond_b
    :goto_7
    return-void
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

.method public final L0(Ljava/util/ArrayList;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    iget v2, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->m:I

    .line 7
    .line 8
    if-ge v1, v2, :cond_1

    .line 9
    .line 10
    iget-object v2, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->p:[LE3/h;

    .line 11
    .line 12
    aget-object v2, v2, v1

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    iget-object v2, v2, LE3/h;->d:Landroid/graphics/Bitmap;

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-nez v3, :cond_0

    .line 25
    .line 26
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return-void
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final U0()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    xor-int/lit8 v1, v1, 0x1

    .line 10
    .line 11
    iput-boolean v1, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->s:Z

    .line 12
    .line 13
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 14
    .line 15
    invoke-virtual {p0}, LD3/d;->o0()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x0

    .line 20
    :goto_0
    iget v3, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->m:I

    .line 21
    .line 22
    if-ge v2, v3, :cond_1

    .line 23
    .line 24
    iget-object v3, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->p:[LE3/h;

    .line 25
    .line 26
    aget-object v3, v3, v2

    .line 27
    .line 28
    if-eqz v3, :cond_0

    .line 29
    .line 30
    iget-object v4, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->o:[Lcom/anagh/openliquid/internal/leftpage/widgets/f;

    .line 31
    .line 32
    aget-object v4, v4, v2

    .line 33
    .line 34
    iget-boolean v5, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->s:Z

    .line 35
    .line 36
    iget-object v3, v3, LE3/h;->d:Landroid/graphics/Bitmap;

    .line 37
    .line 38
    invoke-virtual {v4, v3, v5, v1}, Lcom/anagh/openliquid/internal/leftpage/widgets/f;->i0(Landroid/graphics/Bitmap;ZZ)V

    .line 39
    .line 40
    .line 41
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    return-void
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

.method public final V0()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->h1:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    iget-object v0, p0, LD3/d;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lw3/j0;->l(Landroid/content/Context;)Lcom/anagh/openliquid/internal/Launcher;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :goto_0
    if-eqz v0, :cond_2

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget v0, v0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 32
    .line 33
    iput v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->h1:I

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->b1:Landroid/content/Context;

    .line 37
    .line 38
    instance-of v1, v0, Lcom/anagh/openliquid/internal/Launcher;

    .line 39
    .line 40
    if-eqz v1, :cond_3

    .line 41
    .line 42
    check-cast v0, Lcom/anagh/openliquid/internal/Launcher;

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->b1:Landroid/content/Context;

    .line 51
    .line 52
    check-cast v0, Lcom/anagh/openliquid/internal/Launcher;

    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iget v0, v0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 59
    .line 60
    iput v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->h1:I

    .line 61
    .line 62
    :cond_3
    :goto_1
    iget v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->h1:I

    .line 63
    .line 64
    return v0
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

.method public final X0()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_2

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->k1:I

    .line 14
    .line 15
    if-eqz v2, :cond_3

    .line 16
    .line 17
    iput v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->k1:I

    .line 18
    .line 19
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 20
    .line 21
    invoke-virtual {v2, v1}, Landroid/view/View;->setBackgroundResource(I)V

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    invoke-virtual {p0}, LD3/d;->o0()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    const v2, 0x7f0801c4

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    const v2, 0x7f0801c5

    .line 36
    .line 37
    .line 38
    :goto_0
    iget v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->k1:I

    .line 39
    .line 40
    if-eq v3, v2, :cond_3

    .line 41
    .line 42
    iput v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->k1:I

    .line 43
    .line 44
    iget-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 45
    .line 46
    invoke-virtual {v3, v2}, Landroid/view/View;->setBackgroundResource(I)V

    .line 47
    .line 48
    .line 49
    :cond_3
    :goto_1
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 50
    .line 51
    iget v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->g1:I

    .line 52
    .line 53
    int-to-float v3, v3

    .line 54
    const v4, 0x3f2e147b    # 0.68f

    .line 55
    .line 56
    .line 57
    mul-float v3, v3, v4

    .line 58
    .line 59
    float-to-int v3, v3

    .line 60
    iget v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->f1:I

    .line 61
    .line 62
    invoke-virtual {p0, v4, v2, v1, v3}, LD3/d;->x0(ILandroid/view/View;ZI)F

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-eqz v0, :cond_4

    .line 67
    .line 68
    const/4 v1, 0x0

    .line 69
    :cond_4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 70
    .line 71
    invoke-virtual {v0}, Landroid/view/View;->getElevation()F

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    cmpl-float v0, v0, v1

    .line 76
    .line 77
    if-eqz v0, :cond_5

    .line 78
    .line 79
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Landroid/view/View;->setElevation(F)V

    .line 82
    .line 83
    .line 84
    :cond_5
    :goto_2
    return-void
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

.method public final Y0()V
    .locals 3

    .line 1
    sget-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->n1:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-boolean v1, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->r1:Z

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->d1:Ljava/util/List;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    sget-wide v1, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->q1:J

    .line 28
    .line 29
    invoke-virtual {p0, v0, v1, v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->I0(Ljava/util/List;J)V

    .line 30
    .line 31
    .line 32
    :cond_2
    :goto_0
    return-void
    .line 33
.end method

.method public getGlassHeight()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0

    .line 18
    :cond_0
    invoke-super {p0}, LD3/d;->getGlassHeight()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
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

.method public getGlassLeft()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    int-to-float v0, v0

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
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

.method public getGlassTop()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    int-to-float v0, v0

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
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

.method public getGlassWidth()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0

    .line 18
    :cond_0
    invoke-super {p0}, LD3/d;->getGlassWidth()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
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

.method public final i0()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->P0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->K0()V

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
.end method

.method public final j0(Z)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->Y0()V

    .line 2
    .line 3
    .line 4
    sget-boolean v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->r1:Z

    .line 5
    .line 6
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->d1:Ljava/util/List;

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v1, 0x0

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 22
    :goto_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 23
    .line 24
    .line 25
    move-result-wide v4

    .line 26
    sget-wide v6, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->o1:J

    .line 27
    .line 28
    sub-long/2addr v4, v6

    .line 29
    const-wide/16 v6, 0x5dc

    .line 30
    .line 31
    cmp-long v8, v4, v6

    .line 32
    .line 33
    if-gez v8, :cond_2

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    const/4 v2, 0x0

    .line 37
    :goto_2
    if-nez v0, :cond_3

    .line 38
    .line 39
    if-nez v1, :cond_3

    .line 40
    .line 41
    if-eqz p1, :cond_6

    .line 42
    .line 43
    if-nez v2, :cond_6

    .line 44
    .line 45
    :cond_3
    if-nez v0, :cond_5

    .line 46
    .line 47
    if-eqz v1, :cond_4

    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_4
    const-wide/16 v1, 0xb4

    .line 51
    .line 52
    goto :goto_4

    .line 53
    :cond_5
    :goto_3
    const-wide/16 v1, 0x0

    .line 54
    .line 55
    :goto_4
    invoke-static {v1, v2, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->W0(JZ)V

    .line 56
    .line 57
    .line 58
    :cond_6
    if-eqz p1, :cond_7

    .line 59
    .line 60
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->i1:Z

    .line 61
    .line 62
    invoke-virtual {p0}, LD3/d;->o0()Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eq p1, v0, :cond_7

    .line 67
    .line 68
    invoke-virtual {p0}, LD3/d;->o0()Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->i1:Z

    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->X0()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->U0()V

    .line 78
    .line 79
    .line 80
    :cond_7
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_8

    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 87
    .line 88
    .line 89
    :cond_8
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 90
    .line 91
    if-eqz p1, :cond_9

    .line 92
    .line 93
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    if-nez p1, :cond_9

    .line 98
    .line 99
    invoke-static {}, Lw3/M;->K()Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-eqz p1, :cond_9

    .line 104
    .line 105
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 106
    .line 107
    const/4 v0, 0x0

    .line 108
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->b(F)V

    .line 109
    .line 110
    .line 111
    :cond_9
    return-void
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
.end method

.method public final k0()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->a0()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 11
    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_2

    .line 19
    .line 20
    invoke-static {}, Lw3/M;->K()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    :goto_0
    iget v2, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->m:I

    .line 30
    .line 31
    if-ge v1, v2, :cond_2

    .line 32
    .line 33
    iget-object v2, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->o:[Lcom/anagh/openliquid/internal/leftpage/widgets/f;

    .line 34
    .line 35
    aget-object v3, v2, v1

    .line 36
    .line 37
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-nez v3, :cond_1

    .line 42
    .line 43
    aget-object v2, v2, v1

    .line 44
    .line 45
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->a0()V

    .line 46
    .line 47
    .line 48
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    return-void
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

.method public final onAttachedToWindow()V
    .locals 5

    .line 1
    invoke-super {p0}, LD3/d;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->m1:Ljava/util/WeakHashMap;

    .line 5
    .line 6
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 7
    .line 8
    invoke-virtual {v0, p0, v1}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    sput-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->y1:Landroid/content/Context;

    .line 23
    .line 24
    sget-object v1, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->w1:Lcom/anagh/openliquid/internal/leftpage/widgets/e;

    .line 25
    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    :try_start_0
    const-string v1, "launcherapps"

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Landroid/content/pm/LauncherApps;

    .line 35
    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    sput-object v1, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->v1:Landroid/content/pm/LauncherApps;

    .line 39
    .line 40
    new-instance v1, Lcom/anagh/openliquid/internal/leftpage/widgets/e;

    .line 41
    .line 42
    invoke-direct {v1}, Landroid/content/pm/LauncherApps$Callback;-><init>()V

    .line 43
    .line 44
    .line 45
    sput-object v1, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->w1:Lcom/anagh/openliquid/internal/leftpage/widgets/e;

    .line 46
    .line 47
    sget-object v2, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->v1:Landroid/content/pm/LauncherApps;

    .line 48
    .line 49
    sget-object v3, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->l1:Landroid/os/Handler;

    .line 50
    .line 51
    invoke-virtual {v2, v1, v3}, Landroid/content/pm/LauncherApps;->registerCallback(Landroid/content/pm/LauncherApps$Callback;Landroid/os/Handler;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :catchall_0
    move-exception v1

    .line 56
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    :cond_1
    :goto_0
    sget-object v1, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->x1:Landroid/content/BroadcastReceiver;

    .line 60
    .line 61
    if-nez v1, :cond_2

    .line 62
    .line 63
    :try_start_1
    new-instance v1, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget$2;

    .line 64
    .line 65
    invoke-direct {v1}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 66
    .line 67
    .line 68
    sput-object v1, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->x1:Landroid/content/BroadcastReceiver;

    .line 69
    .line 70
    new-instance v1, Landroid/content/IntentFilter;

    .line 71
    .line 72
    const-string v2, "com.anagh.openliquid.ACTION_HIDDEN_APPS_IN_WORKSPACE"

    .line 73
    .line 74
    invoke-direct {v1, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    sget-object v2, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->x1:Landroid/content/BroadcastReceiver;

    .line 78
    .line 79
    const/4 v3, 0x0

    .line 80
    const/4 v4, 0x4

    .line 81
    invoke-static {v0, v2, v1, v3, v4}, Landroid/support/v4/media/session/i;->D(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Landroid/os/Handler;I)Landroid/content/Intent;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :catchall_1
    move-exception v0

    .line 86
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    :cond_2
    :goto_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->J0()V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0}, LD3/d;->F0()V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->X0()V

    .line 96
    .line 97
    .line 98
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 99
    .line 100
    if-eqz v0, :cond_4

    .line 101
    .line 102
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->V0()I

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    if-lez v1, :cond_3

    .line 107
    .line 108
    iput v1, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->r:I

    .line 109
    .line 110
    :cond_3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 111
    .line 112
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    xor-int/lit8 v1, v1, 0x1

    .line 117
    .line 118
    iput-boolean v1, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->s:Z

    .line 119
    .line 120
    :cond_4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->Y0()V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->U0()V

    .line 124
    .line 125
    .line 126
    sget-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->n1:Ljava/util/List;

    .line 127
    .line 128
    if-eqz v0, :cond_5

    .line 129
    .line 130
    sget-boolean v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->r1:Z

    .line 131
    .line 132
    if-eqz v0, :cond_6

    .line 133
    .line 134
    :cond_5
    const-wide/16 v0, 0x0

    .line 135
    .line 136
    sget-boolean v2, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->r1:Z

    .line 137
    .line 138
    invoke-static {v0, v1, v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->W0(JZ)V

    .line 139
    .line 140
    .line 141
    :cond_6
    return-void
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
.end method

.method public final onDetachedFromWindow()V
    .locals 6

    .line 1
    sget-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->m1:Ljava/util/WeakHashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/util/WeakHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->j1:Z

    .line 8
    .line 9
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    :goto_0
    iget v4, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->m:I

    .line 16
    .line 17
    if-ge v3, v4, :cond_0

    .line 18
    .line 19
    iget-object v4, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->o:[Lcom/anagh/openliquid/internal/leftpage/widgets/f;

    .line 20
    .line 21
    aget-object v5, v4, v3

    .line 22
    .line 23
    invoke-virtual {v5}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    invoke-virtual {v5}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 28
    .line 29
    .line 30
    aget-object v4, v4, v3

    .line 31
    .line 32
    const/high16 v5, 0x3f800000    # 1.0f

    .line 33
    .line 34
    invoke-virtual {v4, v5}, Landroid/view/View;->setAlpha(F)V

    .line 35
    .line 36
    .line 37
    add-int/lit8 v3, v3, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 41
    .line 42
    :goto_1
    iget v3, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->m:I

    .line 43
    .line 44
    if-ge v0, v3, :cond_1

    .line 45
    .line 46
    iget-object v3, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->o:[Lcom/anagh/openliquid/internal/leftpage/widgets/f;

    .line 47
    .line 48
    aget-object v3, v3, v0

    .line 49
    .line 50
    invoke-virtual {v3, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 51
    .line 52
    .line 53
    add-int/lit8 v0, v0, 0x1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    invoke-virtual {p0, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 57
    .line 58
    .line 59
    sget-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->m1:Ljava/util/WeakHashMap;

    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/util/WeakHashMap;->isEmpty()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_4

    .line 66
    .line 67
    invoke-static {}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->K0()V

    .line 68
    .line 69
    .line 70
    invoke-static {}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->M0()V

    .line 71
    .line 72
    .line 73
    sget-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->v1:Landroid/content/pm/LauncherApps;

    .line 74
    .line 75
    if-eqz v0, :cond_2

    .line 76
    .line 77
    sget-object v1, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->w1:Lcom/anagh/openliquid/internal/leftpage/widgets/e;

    .line 78
    .line 79
    if-eqz v1, :cond_2

    .line 80
    .line 81
    :try_start_0
    invoke-virtual {v0, v1}, Landroid/content/pm/LauncherApps;->unregisterCallback(Landroid/content/pm/LauncherApps$Callback;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    .line 83
    .line 84
    goto :goto_2

    .line 85
    :catchall_0
    move-exception v0

    .line 86
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    :cond_2
    :goto_2
    sput-object v2, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->w1:Lcom/anagh/openliquid/internal/leftpage/widgets/e;

    .line 90
    .line 91
    sput-object v2, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->v1:Landroid/content/pm/LauncherApps;

    .line 92
    .line 93
    sget-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->x1:Landroid/content/BroadcastReceiver;

    .line 94
    .line 95
    if-eqz v0, :cond_3

    .line 96
    .line 97
    sget-object v1, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->y1:Landroid/content/Context;

    .line 98
    .line 99
    if-eqz v1, :cond_3

    .line 100
    .line 101
    :try_start_1
    invoke-virtual {v1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 102
    .line 103
    .line 104
    goto :goto_3

    .line 105
    :catchall_1
    move-exception v0

    .line 106
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    :cond_3
    :goto_3
    sput-object v2, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->x1:Landroid/content/BroadcastReceiver;

    .line 110
    .line 111
    sput-object v2, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->y1:Landroid/content/Context;

    .line 112
    .line 113
    sput-object v2, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->n1:Ljava/util/List;

    .line 114
    .line 115
    const-wide/16 v0, 0x0

    .line 116
    .line 117
    sput-wide v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->o1:J

    .line 118
    .line 119
    const-wide/16 v0, -0x1

    .line 120
    .line 121
    sput-wide v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->q1:J

    .line 122
    .line 123
    :cond_4
    invoke-super {p0}, LD3/d;->onDetachedFromWindow()V

    .line 124
    .line 125
    .line 126
    return-void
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
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    move p2, p1

    .line 5
    move-object p1, p0

    .line 6
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 7
    .line 8
    .line 9
    move-result p3

    .line 10
    const/4 p4, 0x1

    .line 11
    if-eqz p3, :cond_1

    .line 12
    .line 13
    if-nez p2, :cond_0

    .line 14
    .line 15
    iget-boolean p2, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->j1:Z

    .line 16
    .line 17
    if-nez p2, :cond_2

    .line 18
    .line 19
    :cond_0
    iput-boolean p4, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->j1:Z

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    sget-boolean p2, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 26
    .line 27
    if-eqz p2, :cond_2

    .line 28
    .line 29
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-nez p2, :cond_2

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->J0()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    if-eqz p2, :cond_2

    .line 43
    .line 44
    iput-boolean p4, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->j1:Z

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 47
    .line 48
    .line 49
    :cond_2
    :goto_0
    iget-object p2, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 50
    .line 51
    if-eqz p2, :cond_3

    .line 52
    .line 53
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    if-nez p2, :cond_3

    .line 58
    .line 59
    invoke-static {}, Lw3/M;->K()Z

    .line 60
    .line 61
    .line 62
    move-result p2

    .line 63
    if-eqz p2, :cond_3

    .line 64
    .line 65
    iget-object p2, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 66
    .line 67
    const/4 p3, 0x0

    .line 68
    invoke-virtual {p2, p3}, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->b(F)V

    .line 69
    .line 70
    .line 71
    :cond_3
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
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->c1:Lcom/anagh/openliquid/internal/leftpage/widgets/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->V0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-lez v1, :cond_0

    .line 10
    .line 11
    iput v1, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->r:I

    .line 12
    .line 13
    :cond_0
    const/4 v0, 0x1

    .line 14
    iget v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->f1:I

    .line 15
    .line 16
    if-ne v1, v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, p1, p2}, LD3/d;->t0(II)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    invoke-virtual {p0, p1, p2}, LD3/d;->u0(II)V

    .line 23
    .line 24
    .line 25
    return-void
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
