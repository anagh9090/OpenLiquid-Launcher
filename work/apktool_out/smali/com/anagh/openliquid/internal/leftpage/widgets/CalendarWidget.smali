.class public Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;
.super LD3/d;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Lw3/X;


# static fields
.field public static final synthetic J1:I


# instance fields
.field public A1:I

.field public B1:Ljava/lang/String;

.field public C1:Ljava/lang/String;

.field public D1:Landroid/view/View$OnClickListener;

.field public final E1:Landroid/os/Handler;

.field public final F1:LB3/l;

.field public G1:Ljava/util/concurrent/atomic/AtomicReference;

.field public final H1:LM3/a;

.field public final I1:I

.field public final b1:Landroid/content/Context;

.field public final c1:Ljava/util/Locale;

.field public final d1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

.field public final e1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

.field public final f1:Landroidx/appcompat/widget/AppCompatImageView;

.field public final g1:Landroid/widget/TextView;

.field public final h1:Landroid/widget/TextView;

.field public final i1:Landroidx/recyclerview/widget/RecyclerView;

.field public final j1:LC3/d;

.field public final k1:LC3/d;

.field public final l1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public final m1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public final n1:Landroid/view/View;

.field public final o1:Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;

.field public p1:Ljava/util/ArrayList;

.field public q1:Ljava/util/ArrayList;

.field public final r1:[Z

.field public s1:Z

.field public t1:Z

.field public u1:Z

.field public v1:Z

.field public w1:Z

.field public final x1:I

.field public y1:I

.field public z1:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    const/4 v0, 0x2

    .line 3
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 6

    .line 4
    invoke-direct {p0, p1, p2, p3}, LD3/d;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 5
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->p1:Ljava/util/ArrayList;

    .line 6
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->q1:Ljava/util/ArrayList;

    const/4 p2, 0x0

    .line 7
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->t1:Z

    .line 8
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->u1:Z

    .line 9
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->v1:Z

    .line 10
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->w1:Z

    const/4 p3, -0x1

    .line 11
    iput p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->y1:I

    .line 12
    iput p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->z1:I

    .line 13
    iput p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->A1:I

    .line 14
    new-instance p3, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p3, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->E1:Landroid/os/Handler;

    .line 15
    new-instance v0, LB3/l;

    const/16 v1, 0xb

    invoke-direct {v0, v1, p0}, LB3/l;-><init>(ILjava/lang/Object;)V

    iput-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->F1:LB3/l;

    .line 16
    new-instance v0, LM3/a;

    const/4 v1, 0x2

    invoke-direct {v0, p0, p3, v1}, LM3/a;-><init>(Ljava/lang/Object;Landroid/os/Handler;I)V

    iput-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->H1:LM3/a;

    .line 17
    iput p4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->I1:I

    const/4 p3, 0x2

    const/4 v0, 0x0

    if-ne p4, p3, :cond_0

    const/16 v1, 0x20

    .line 18
    new-array v1, v1, [Z

    goto :goto_0

    :cond_0
    move-object v1, v0

    .line 19
    :goto_0
    iput-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->r1:[Z

    .line 20
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->b1:Landroid/content/Context;

    .line 21
    invoke-virtual {p0}, LD3/d;->o0()Z

    move-result p1

    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->v1:Z

    .line 22
    invoke-virtual {p0}, LD3/d;->getDefaultWidgetPadding()I

    move-result p1

    iput p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->x1:I

    .line 23
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->t1:Z

    .line 24
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p1

    invoke-static {p1}, Lc2/a;->s(Landroid/content/res/Configuration;)LK/e;

    move-result-object p1

    .line 25
    iget-object p1, p1, LK/e;->a:LK/g;

    invoke-interface {p1}, LK/g;->get()Ljava/util/Locale;

    move-result-object p1

    .line 26
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->c1:Ljava/util/Locale;

    if-nez p1, :cond_1

    .line 27
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object p1

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->c1:Ljava/util/Locale;

    :cond_1
    if-ne p4, p3, :cond_2

    const p1, 0x7f0d0046

    goto :goto_1

    :cond_2
    const p1, 0x7f0d0047

    .line 28
    :goto_1
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->b1:Landroid/content/Context;

    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v1, p1, p0, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    const v1, 0x7f0a00d9

    .line 29
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    iput-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->d1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    const v1, 0x7f0a00da

    .line 30
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    iput-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->e1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    const v1, 0x7f0a01cf

    .line 31
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroidx/recyclerview/widget/RecyclerView;

    const v3, 0x7f0a01cc

    .line 32
    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroidx/recyclerview/widget/RecyclerView;

    const v4, 0x7f0a02a5

    .line 33
    invoke-virtual {p1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroidx/appcompat/widget/AppCompatImageView;

    iput-object v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->f1:Landroidx/appcompat/widget/AppCompatImageView;

    const v4, 0x7f0a00d4

    .line 34
    invoke-virtual {p1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    iput-object v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->l1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    const v4, 0x7f0a00d5

    .line 35
    invoke-virtual {p1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    iput-object v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->m1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    const v4, 0x7f0a00d6

    .line 36
    invoke-virtual {p1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/TextView;

    iput-object v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->g1:Landroid/widget/TextView;

    const v4, 0x7f0a00cf

    .line 37
    invoke-virtual {p1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/TextView;

    iput-object v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->h1:Landroid/widget/TextView;

    const v4, 0x7f0a00d8

    .line 38
    invoke-virtual {p1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    iput-object v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->n1:Landroid/view/View;

    const v4, 0x7f0a00d7

    .line 39
    invoke-virtual {p1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->o1:Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;

    .line 40
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->f1:Landroidx/appcompat/widget/AppCompatImageView;

    if-eqz p1, :cond_3

    .line 41
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 42
    :cond_3
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->h1:Landroid/widget/TextView;

    if-eqz p1, :cond_4

    .line 43
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 44
    :cond_4
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->d1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    if-eqz p1, :cond_5

    .line 45
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 46
    :cond_5
    invoke-super {p0, p0}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 47
    new-instance p1, LC3/d;

    iget-object v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->b1:Landroid/content/Context;

    invoke-virtual {p0}, LD3/d;->o0()Z

    move-result v5

    invoke-direct {p1, v4, v5}, LC3/d;-><init>(Landroid/content/Context;Z)V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->j1:LC3/d;

    if-ne p4, p3, :cond_6

    if-eqz v1, :cond_6

    .line 48
    invoke-virtual {v1, p2}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 49
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Lr0/I;)V

    .line 50
    new-instance p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 51
    invoke-direct {p1, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 52
    invoke-virtual {v1, p1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Lr0/L;)V

    .line 53
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->j1:LC3/d;

    invoke-virtual {v1, p1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Lr0/D;)V

    .line 54
    iput-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->i1:Landroidx/recyclerview/widget/RecyclerView;

    if-eqz v3, :cond_7

    .line 55
    invoke-virtual {v3, p2}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 56
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->i1:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Lr0/I;)V

    .line 57
    new-instance p1, LC3/d;

    iget-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->b1:Landroid/content/Context;

    invoke-virtual {p0}, LD3/d;->o0()Z

    move-result p3

    invoke-direct {p1, p2, p3}, LC3/d;-><init>(Landroid/content/Context;Z)V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->k1:LC3/d;

    .line 58
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->i1:Landroidx/recyclerview/widget/RecyclerView;

    new-instance p2, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 59
    invoke-direct {p2, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 60
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Lr0/L;)V

    .line 61
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->i1:Landroidx/recyclerview/widget/RecyclerView;

    iget-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->k1:LC3/d;

    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Lr0/D;)V

    goto :goto_2

    :cond_6
    if-eqz v3, :cond_7

    .line 62
    invoke-virtual {v3, p2}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 63
    invoke-virtual {v3, v0}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Lr0/I;)V

    .line 64
    new-instance p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 65
    invoke-direct {p1, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 66
    invoke-virtual {v3, p1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Lr0/L;)V

    .line 67
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->j1:LC3/d;

    invoke-virtual {v3, p1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Lr0/D;)V

    .line 68
    iput-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->i1:Landroidx/recyclerview/widget/RecyclerView;

    .line 69
    iput-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->k1:LC3/d;

    .line 70
    :cond_7
    :goto_2
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->K0()Z

    .line 71
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->L0()V

    return-void
.end method

.method public static synthetic I0(Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->getEvents()V

    return-void
.end method

.method private getEvents()V
    .locals 5

    .line 1
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_4

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->t1:Z

    .line 16
    .line 17
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->b1:Landroid/content/Context;

    .line 18
    .line 19
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->c1:Ljava/util/Locale;

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    :goto_0
    iget-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->o1:Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;

    .line 33
    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    :cond_2
    iget-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->G1:Ljava/util/concurrent/atomic/AtomicReference;

    .line 38
    .line 39
    if-eqz v3, :cond_3

    .line 40
    .line 41
    invoke-interface {v3}, Lh4/b;->e()Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-nez v3, :cond_3

    .line 46
    .line 47
    iget-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->G1:Ljava/util/concurrent/atomic/AtomicReference;

    .line 48
    .line 49
    invoke-interface {v3}, Lh4/b;->b()V

    .line 50
    .line 51
    .line 52
    :cond_3
    new-instance v3, Lcom/anagh/openliquid/internal/leftpage/widgets/s;

    .line 53
    .line 54
    invoke-direct {v3, v0, v1, v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/s;-><init>(ZLandroid/content/Context;Ljava/util/Locale;)V

    .line 55
    .line 56
    .line 57
    new-instance v0, Lo4/a;

    .line 58
    .line 59
    invoke-direct {v0, v3}, Lo4/a;-><init>(Ljava/util/concurrent/Callable;)V

    .line 60
    .line 61
    .line 62
    sget-object v1, Lt4/f;->b:Lf4/e;

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Le5/b;->T(Lf4/e;)Lo4/c;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-static {}, Lg4/b;->a()Lg4/e;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    new-instance v3, Lm2/h;

    .line 73
    .line 74
    const/16 v4, 0x14

    .line 75
    .line 76
    invoke-direct {v3, v4, p0, v2}, Lm2/h;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    :try_start_0
    new-instance v2, Lo4/b;

    .line 80
    .line 81
    const/4 v4, 0x0

    .line 82
    invoke-direct {v2, v3, v1, v4}, Lo4/b;-><init>(Ljava/lang/Object;Lg4/e;I)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v2}, Le5/b;->R(Lf4/b;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :catchall_0
    move-exception v0

    .line 90
    const-string v1, "subscribeActual failed"

    .line 91
    .line 92
    invoke-static {v0, v1, v0}, Lcom/google/android/gms/internal/ads/Up;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/NullPointerException;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    throw v0

    .line 97
    :catch_0
    move-exception v0

    .line 98
    throw v0

    .line 99
    :cond_4
    :goto_1
    return-void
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
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 9
    .line 10
    invoke-virtual {p0, v0}, LD3/d;->m0(Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->L()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->L0()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 26
    .line 27
    .line 28
    :cond_1
    :goto_0
    return-void
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final J0()V
    .locals 10

    .line 1
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x8

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v0, :cond_9

    .line 10
    .line 11
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->e1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->d1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 23
    .line 24
    .line 25
    :cond_1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->t1:Z

    .line 26
    .line 27
    if-nez v0, :cond_14

    .line 28
    .line 29
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->j1:LC3/d;

    .line 30
    .line 31
    if-eqz v0, :cond_14

    .line 32
    .line 33
    new-instance v0, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 36
    .line 37
    .line 38
    new-instance v4, LC3/a;

    .line 39
    .line 40
    iget-object v5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->b1:Landroid/content/Context;

    .line 41
    .line 42
    const v6, 0x7f120161

    .line 43
    .line 44
    .line 45
    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    const-string v6, ""

    .line 50
    .line 51
    const v7, -0xcb38a7

    .line 52
    .line 53
    .line 54
    invoke-direct {v4, v2, v7, v5, v6}, LC3/a;-><init>(IILjava/lang/String;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    iget-object v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->j1:LC3/d;

    .line 61
    .line 62
    iput-object v0, v4, LC3/d;->q:Ljava/util/List;

    .line 63
    .line 64
    invoke-virtual {v4}, Lr0/D;->f()V

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->f1:Landroidx/appcompat/widget/AppCompatImageView;

    .line 68
    .line 69
    if-eqz v0, :cond_2

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 72
    .line 73
    .line 74
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->o1:Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;

    .line 75
    .line 76
    if-eqz v0, :cond_8

    .line 77
    .line 78
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->r1:[Z

    .line 79
    .line 80
    if-eqz v0, :cond_8

    .line 81
    .line 82
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {v1, v3}, Ljava/util/Calendar;->get(I)I

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    const/4 v4, 0x2

    .line 91
    invoke-virtual {v1, v4}, Ljava/util/Calendar;->get(I)I

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    const/4 v4, 0x5

    .line 96
    invoke-virtual {v1, v4}, Ljava/util/Calendar;->get(I)I

    .line 97
    .line 98
    .line 99
    move-result v7

    .line 100
    invoke-virtual {v1, v4}, Ljava/util/Calendar;->getActualMaximum(I)I

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    const/4 v4, 0x1

    .line 105
    :goto_0
    const/16 v8, 0x1f

    .line 106
    .line 107
    if-gt v4, v8, :cond_3

    .line 108
    .line 109
    aput-boolean v2, v0, v4

    .line 110
    .line 111
    add-int/lit8 v4, v4, 0x1

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_3
    aput-boolean v3, v0, v7

    .line 115
    .line 116
    add-int/lit8 v2, v7, 0x3

    .line 117
    .line 118
    if-gt v2, v1, :cond_4

    .line 119
    .line 120
    aput-boolean v3, v0, v2

    .line 121
    .line 122
    :cond_4
    add-int/lit8 v2, v7, -0x2

    .line 123
    .line 124
    if-lt v2, v3, :cond_5

    .line 125
    .line 126
    aput-boolean v3, v0, v2

    .line 127
    .line 128
    :cond_5
    add-int/lit8 v2, v7, 0x7

    .line 129
    .line 130
    if-gt v2, v1, :cond_6

    .line 131
    .line 132
    aput-boolean v3, v0, v2

    .line 133
    .line 134
    :cond_6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->c1:Ljava/util/Locale;

    .line 135
    .line 136
    if-eqz v0, :cond_7

    .line 137
    .line 138
    :goto_1
    move-object v9, v0

    .line 139
    goto :goto_2

    .line 140
    :cond_7
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    goto :goto_1

    .line 145
    :goto_2
    iget-object v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->o1:Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;

    .line 146
    .line 147
    iget-object v8, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->r1:[Z

    .line 148
    .line 149
    invoke-virtual/range {v4 .. v9}, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->b(III[ZLjava/util/Locale;)V

    .line 150
    .line 151
    .line 152
    :cond_8
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->t1:Z

    .line 153
    .line 154
    return-void

    .line 155
    :cond_9
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->e1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 156
    .line 157
    if-eqz v0, :cond_a

    .line 158
    .line 159
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    if-nez v0, :cond_a

    .line 164
    .line 165
    const/4 v4, 0x1

    .line 166
    goto :goto_3

    .line 167
    :cond_a
    const/4 v4, 0x0

    .line 168
    :goto_3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->b1:Landroid/content/Context;

    .line 169
    .line 170
    invoke-static {v0}, Lw3/j0;->w(Landroid/content/Context;)Z

    .line 171
    .line 172
    .line 173
    move-result v0

    .line 174
    if-eqz v0, :cond_11

    .line 175
    .line 176
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->e1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 177
    .line 178
    if-eqz v0, :cond_b

    .line 179
    .line 180
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 181
    .line 182
    .line 183
    :cond_b
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->d1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 184
    .line 185
    if-eqz v0, :cond_c

    .line 186
    .line 187
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 188
    .line 189
    .line 190
    :cond_c
    if-eqz v4, :cond_d

    .line 191
    .line 192
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->L0()V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    if-eqz v0, :cond_d

    .line 200
    .line 201
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 202
    .line 203
    .line 204
    :cond_d
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->u1:Z

    .line 205
    .line 206
    if-nez v0, :cond_e

    .line 207
    .line 208
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->b1:Landroid/content/Context;

    .line 209
    .line 210
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    sget-object v1, Landroid/provider/CalendarContract$Events;->CONTENT_URI:Landroid/net/Uri;

    .line 215
    .line 216
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->H1:LM3/a;

    .line 217
    .line 218
    invoke-virtual {v0, v1, v3, v2}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 219
    .line 220
    .line 221
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->u1:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 222
    .line 223
    goto :goto_4

    .line 224
    :catchall_0
    move-exception v0

    .line 225
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    :cond_e
    :goto_4
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->t1:Z

    .line 229
    .line 230
    if-eqz v0, :cond_f

    .line 231
    .line 232
    if-nez v4, :cond_f

    .line 233
    .line 234
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->p1:Ljava/util/ArrayList;

    .line 235
    .line 236
    if-eqz v0, :cond_f

    .line 237
    .line 238
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 239
    .line 240
    .line 241
    move-result v0

    .line 242
    if-eqz v0, :cond_14

    .line 243
    .line 244
    :cond_f
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->E1:Landroid/os/Handler;

    .line 245
    .line 246
    const/4 v1, 0x0

    .line 247
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 248
    .line 249
    .line 250
    if-eqz v4, :cond_10

    .line 251
    .line 252
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->getEvents()V

    .line 253
    .line 254
    .line 255
    goto :goto_5

    .line 256
    :cond_10
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->F1:LB3/l;

    .line 257
    .line 258
    const-wide/16 v2, 0x12c

    .line 259
    .line 260
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 261
    .line 262
    .line 263
    goto :goto_5

    .line 264
    :cond_11
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->d1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 265
    .line 266
    if-eqz v0, :cond_12

    .line 267
    .line 268
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 269
    .line 270
    .line 271
    :cond_12
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->e1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 272
    .line 273
    if-eqz v0, :cond_13

    .line 274
    .line 275
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 276
    .line 277
    .line 278
    :cond_13
    if-nez v4, :cond_14

    .line 279
    .line 280
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 281
    .line 282
    .line 283
    move-result v0

    .line 284
    if-eqz v0, :cond_14

    .line 285
    .line 286
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 287
    .line 288
    .line 289
    :cond_14
    :goto_5
    return-void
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

.method public final K0()Z
    .locals 9

    .line 1
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, Ljava/util/Calendar;->get(I)I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    const/4 v2, 0x2

    .line 11
    invoke-virtual {v0, v2}, Ljava/util/Calendar;->get(I)I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    const/4 v2, 0x5

    .line 16
    invoke-virtual {v0, v2}, Ljava/util/Calendar;->get(I)I

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    iget v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->y1:I

    .line 21
    .line 22
    if-ne v2, v3, :cond_1

    .line 23
    .line 24
    iget v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->z1:I

    .line 25
    .line 26
    if-ne v2, v4, :cond_1

    .line 27
    .line 28
    iget v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->A1:I

    .line 29
    .line 30
    if-eq v2, v5, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v1, 0x0

    .line 34
    :cond_1
    :goto_0
    invoke-virtual {v0}, Ljava/util/Calendar;->getTime()Ljava/util/Date;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->c1:Ljava/util/Locale;

    .line 39
    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    :goto_1
    move-object v7, v2

    .line 43
    goto :goto_2

    .line 44
    :cond_2
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    goto :goto_1

    .line 49
    :goto_2
    new-instance v2, Ljava/text/SimpleDateFormat;

    .line 50
    .line 51
    const-string v6, "dd"

    .line 52
    .line 53
    invoke-direct {v2, v6, v7}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v2, v0}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    new-instance v6, Ljava/text/SimpleDateFormat;

    .line 61
    .line 62
    const-string v8, "EEEE"

    .line 63
    .line 64
    invoke-direct {v6, v8, v7}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v6, v0}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    iget-object v6, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->B1:Ljava/lang/String;

    .line 72
    .line 73
    invoke-static {v6, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    if-nez v6, :cond_3

    .line 78
    .line 79
    iget-object v6, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->l1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 80
    .line 81
    if-eqz v6, :cond_3

    .line 82
    .line 83
    iput-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->B1:Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {v6, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 86
    .line 87
    .line 88
    :cond_3
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->C1:Ljava/lang/String;

    .line 89
    .line 90
    invoke-static {v2, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    if-nez v2, :cond_4

    .line 95
    .line 96
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->m1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 97
    .line 98
    if-eqz v2, :cond_4

    .line 99
    .line 100
    iput-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->C1:Ljava/lang/String;

    .line 101
    .line 102
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 103
    .line 104
    .line 105
    :cond_4
    if-eqz v1, :cond_5

    .line 106
    .line 107
    iput v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->y1:I

    .line 108
    .line 109
    iput v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->z1:I

    .line 110
    .line 111
    iput v5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->A1:I

    .line 112
    .line 113
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->o1:Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;

    .line 114
    .line 115
    if-eqz v2, :cond_5

    .line 116
    .line 117
    iget-object v6, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->r1:[Z

    .line 118
    .line 119
    if-eqz v6, :cond_5

    .line 120
    .line 121
    invoke-virtual/range {v2 .. v7}, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->b(III[ZLjava/util/Locale;)V

    .line 122
    .line 123
    .line 124
    :cond_5
    return v1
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
.end method

.method public final L0()V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->d1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 2
    .line 3
    iget v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->x1:I

    .line 4
    .line 5
    iget v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->I1:I

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    invoke-virtual {p0, v2, v0, v3, v1}, LD3/d;->x0(ILandroid/view/View;ZI)F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->e1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 13
    .line 14
    iget v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->x1:I

    .line 15
    .line 16
    invoke-virtual {p0, v2, v1, v3, v4}, LD3/d;->x0(ILandroid/view/View;ZI)F

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->w1:Z

    .line 24
    .line 25
    invoke-virtual {p0}, LD3/d;->o0()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    iget-object v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->d1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 30
    .line 31
    invoke-static {v4, v1, v2, v0}, LD3/d;->l0(Landroid/view/View;ZZF)V

    .line 32
    .line 33
    .line 34
    iget-object v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->e1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 35
    .line 36
    invoke-static {v4, v1, v2, v0}, LD3/d;->l0(Landroid/view/View;ZZF)V

    .line 37
    .line 38
    .line 39
    const/4 v0, 0x0

    .line 40
    if-nez v1, :cond_1

    .line 41
    .line 42
    if-eqz v2, :cond_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/4 v1, 0x0

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 48
    :goto_1
    const/4 v2, -0x1

    .line 49
    if-eqz v1, :cond_2

    .line 50
    .line 51
    const/4 v4, -0x1

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/high16 v4, -0x1000000

    .line 54
    .line 55
    :goto_2
    iget-object v5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->b1:Landroid/content/Context;

    .line 56
    .line 57
    if-eqz v1, :cond_3

    .line 58
    .line 59
    const v6, 0x7f06034c

    .line 60
    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_3
    const v6, 0x7f06034d

    .line 64
    .line 65
    .line 66
    :goto_3
    invoke-static {v5, v6}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    iget-object v6, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->b1:Landroid/content/Context;

    .line 71
    .line 72
    if-eqz v1, :cond_4

    .line 73
    .line 74
    const v7, 0x7f06034a

    .line 75
    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_4
    const v7, 0x7f06034b

    .line 79
    .line 80
    .line 81
    :goto_4
    invoke-static {v6, v7}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    iget-object v7, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->b1:Landroid/content/Context;

    .line 86
    .line 87
    const v8, 0x7f060347

    .line 88
    .line 89
    .line 90
    invoke-static {v7, v8}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 91
    .line 92
    .line 93
    move-result v7

    .line 94
    iget-object v8, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->b1:Landroid/content/Context;

    .line 95
    .line 96
    if-eqz v1, :cond_5

    .line 97
    .line 98
    const v9, 0x7f060348

    .line 99
    .line 100
    .line 101
    goto :goto_5

    .line 102
    :cond_5
    const v9, 0x7f060349

    .line 103
    .line 104
    .line 105
    :goto_5
    invoke-static {v8, v9}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 106
    .line 107
    .line 108
    move-result v8

    .line 109
    iget-object v9, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->l1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 110
    .line 111
    if-eqz v9, :cond_6

    .line 112
    .line 113
    invoke-virtual {v9, v4}, Landroid/widget/TextView;->setTextColor(I)V

    .line 114
    .line 115
    .line 116
    :cond_6
    iget-object v9, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->f1:Landroidx/appcompat/widget/AppCompatImageView;

    .line 117
    .line 118
    if-eqz v9, :cond_7

    .line 119
    .line 120
    invoke-static {v4}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 121
    .line 122
    .line 123
    move-result-object v10

    .line 124
    invoke-static {v9, v10}, Landroid/support/v4/media/session/i;->H(Landroid/widget/ImageView;Landroid/content/res/ColorStateList;)V

    .line 125
    .line 126
    .line 127
    :cond_7
    iget-object v9, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->g1:Landroid/widget/TextView;

    .line 128
    .line 129
    if-eqz v9, :cond_9

    .line 130
    .line 131
    if-eqz v1, :cond_8

    .line 132
    .line 133
    goto :goto_6

    .line 134
    :cond_8
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->b1:Landroid/content/Context;

    .line 135
    .line 136
    const v10, 0x7f060053

    .line 137
    .line 138
    .line 139
    invoke-static {v2, v10}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 140
    .line 141
    .line 142
    move-result v2

    .line 143
    :goto_6
    invoke-virtual {v9, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 144
    .line 145
    .line 146
    :cond_9
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->n1:Landroid/view/View;

    .line 147
    .line 148
    if-eqz v2, :cond_a

    .line 149
    .line 150
    invoke-virtual {v2, v8}, Landroid/view/View;->setBackgroundColor(I)V

    .line 151
    .line 152
    .line 153
    :cond_a
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->o1:Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;

    .line 154
    .line 155
    if-eqz v2, :cond_f

    .line 156
    .line 157
    iget v8, v2, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->D:I

    .line 158
    .line 159
    if-eq v8, v4, :cond_b

    .line 160
    .line 161
    iput v4, v2, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->D:I

    .line 162
    .line 163
    iget-object v0, v2, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->m:Landroid/graphics/Paint;

    .line 164
    .line 165
    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 166
    .line 167
    .line 168
    const/4 v0, 0x1

    .line 169
    :cond_b
    iget v4, v2, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->E:I

    .line 170
    .line 171
    if-eq v4, v5, :cond_c

    .line 172
    .line 173
    iput v5, v2, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->E:I

    .line 174
    .line 175
    iget-object v0, v2, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->l:Landroid/graphics/Paint;

    .line 176
    .line 177
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 178
    .line 179
    .line 180
    const/4 v0, 0x1

    .line 181
    :cond_c
    iget v4, v2, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->F:I

    .line 182
    .line 183
    if-eq v4, v7, :cond_d

    .line 184
    .line 185
    iput v7, v2, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->F:I

    .line 186
    .line 187
    iget-object v0, v2, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->k:Landroid/graphics/Paint;

    .line 188
    .line 189
    invoke-virtual {v0, v7}, Landroid/graphics/Paint;->setColor(I)V

    .line 190
    .line 191
    .line 192
    iget-object v0, v2, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->o:Landroid/graphics/Paint;

    .line 193
    .line 194
    invoke-virtual {v0, v7}, Landroid/graphics/Paint;->setColor(I)V

    .line 195
    .line 196
    .line 197
    const/4 v0, 0x1

    .line 198
    :cond_d
    iget v4, v2, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->G:I

    .line 199
    .line 200
    if-eq v4, v6, :cond_e

    .line 201
    .line 202
    iput v6, v2, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->G:I

    .line 203
    .line 204
    iget-object v0, v2, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->p:Landroid/graphics/Paint;

    .line 205
    .line 206
    invoke-virtual {v0, v6}, Landroid/graphics/Paint;->setColor(I)V

    .line 207
    .line 208
    .line 209
    goto :goto_7

    .line 210
    :cond_e
    move v3, v0

    .line 211
    :goto_7
    if-eqz v3, :cond_f

    .line 212
    .line 213
    invoke-virtual {v2}, Landroid/view/View;->invalidate()V

    .line 214
    .line 215
    .line 216
    :cond_f
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->j1:LC3/d;

    .line 217
    .line 218
    if-eqz v0, :cond_10

    .line 219
    .line 220
    iput-boolean v1, v0, LC3/d;->t:Z

    .line 221
    .line 222
    invoke-virtual {v0}, Lr0/D;->f()V

    .line 223
    .line 224
    .line 225
    :cond_10
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->k1:LC3/d;

    .line 226
    .line 227
    if-eqz v0, :cond_11

    .line 228
    .line 229
    iput-boolean v1, v0, LC3/d;->t:Z

    .line 230
    .line 231
    invoke-virtual {v0}, Lr0/D;->f()V

    .line 232
    .line 233
    .line 234
    :cond_11
    return-void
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

.method public final b(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->v1:Z

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->L0()V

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

.method public getGlassCardView()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->e1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->e1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->d1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 15
    .line 16
    return-object v0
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

.method public final i0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->E1:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->G1:Ljava/util/concurrent/atomic/AtomicReference;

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
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->G1:Ljava/util/concurrent/atomic/AtomicReference;

    .line 18
    .line 19
    invoke-interface {v0}, Lh4/b;->b()V

    .line 20
    .line 21
    .line 22
    :cond_0
    iput-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->G1:Ljava/util/concurrent/atomic/AtomicReference;

    .line 23
    .line 24
    return-void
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
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->K0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, LD3/d;->o0()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sget-boolean v2, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 10
    .line 11
    invoke-virtual {p0, v2}, LD3/d;->m0(Z)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    iget-boolean v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->v1:Z

    .line 19
    .line 20
    if-ne v3, v1, :cond_0

    .line 21
    .line 22
    iget-boolean v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->w1:Z

    .line 23
    .line 24
    if-eq v3, v2, :cond_1

    .line 25
    .line 26
    :cond_0
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->v1:Z

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->L0()V

    .line 29
    .line 30
    .line 31
    :cond_1
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->e1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-nez v1, :cond_2

    .line 41
    .line 42
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->b1:Landroid/content/Context;

    .line 43
    .line 44
    invoke-static {v1}, Lw3/j0;->w(Landroid/content/Context;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    const/4 v1, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    const/4 v1, 0x0

    .line 53
    :goto_0
    if-nez p1, :cond_3

    .line 54
    .line 55
    if-nez v0, :cond_3

    .line 56
    .line 57
    if-eqz v1, :cond_5

    .line 58
    .line 59
    :cond_3
    if-eqz v0, :cond_4

    .line 60
    .line 61
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->t1:Z

    .line 62
    .line 63
    :cond_4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->J0()V

    .line 64
    .line 65
    .line 66
    :cond_5
    if-eqz v2, :cond_6

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 69
    .line 70
    .line 71
    :cond_6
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
.end method

.method public final onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, LD3/d;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LD3/d;->m0(Z)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, LD3/d;->F0()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p0}, LD3/d;->w0(Lw3/X;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->L0()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->K0()Z

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->J0()V

    .line 22
    .line 23
    .line 24
    return-void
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
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a00cf

    .line 6
    .line 7
    .line 8
    if-ne p1, v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {p1}, Lw3/j0;->l(Landroid/content/Context;)Lcom/anagh/openliquid/internal/Launcher;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-eqz p1, :cond_5

    .line 19
    .line 20
    sget-boolean v0, Lcom/anagh/openliquid/internal/f3;->h:Z

    .line 21
    .line 22
    if-eqz v0, :cond_5

    .line 23
    .line 24
    invoke-static {p1}, Lk/k;->t(Lcom/anagh/openliquid/internal/Launcher;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const-string v1, "android.permission.READ_CALENDAR"

    .line 29
    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    filled-new-array {v1}, [Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const/16 v1, 0x44

    .line 37
    .line 38
    invoke-static {p1, v0, v1}, Landroid/support/v4/media/session/i;->E(Landroid/app/Activity;[Ljava/lang/String;I)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_0
    invoke-static {p1, v1}, Lw3/j0;->E(Landroid/app/Activity;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->D1:Landroid/view/View$OnClickListener;

    .line 53
    .line 54
    if-eqz p1, :cond_5

    .line 55
    .line 56
    if-eq p1, p0, :cond_5

    .line 57
    .line 58
    invoke-interface {p1, p0}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_2
    const v0, 0x7f0a02a5

    .line 63
    .line 64
    .line 65
    if-ne p1, v0, :cond_4

    .line 66
    .line 67
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->f1:Landroidx/appcompat/widget/AppCompatImageView;

    .line 68
    .line 69
    if-eqz p1, :cond_4

    .line 70
    .line 71
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->i1:Landroidx/recyclerview/widget/RecyclerView;

    .line 72
    .line 73
    if-eqz v0, :cond_4

    .line 74
    .line 75
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->s1:Z

    .line 76
    .line 77
    xor-int/lit8 v1, v0, 0x1

    .line 78
    .line 79
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->s1:Z

    .line 80
    .line 81
    const-wide/16 v1, 0x10c

    .line 82
    .line 83
    if-nez v0, :cond_3

    .line 84
    .line 85
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->withLayer()Landroid/view/ViewPropertyAnimator;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    const/high16 v0, 0x42b40000    # 90.0f

    .line 94
    .line 95
    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->rotation(F)Landroid/view/ViewPropertyAnimator;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-virtual {p1, v1, v2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 104
    .line 105
    .line 106
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->i1:Landroidx/recyclerview/widget/RecyclerView;

    .line 107
    .line 108
    const/4 v0, 0x1

    .line 109
    invoke-virtual {p0, p1, v0}, LD3/d;->H0(Landroid/view/View;Z)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->withLayer()Landroid/view/ViewPropertyAnimator;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    const/4 v0, 0x0

    .line 122
    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->rotation(F)Landroid/view/ViewPropertyAnimator;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-virtual {p1, v1, v2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 131
    .line 132
    .line 133
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->i1:Landroidx/recyclerview/widget/RecyclerView;

    .line 134
    .line 135
    const/4 v0, 0x0

    .line 136
    invoke-virtual {p0, p1, v0}, LD3/d;->H0(Landroid/view/View;Z)V

    .line 137
    .line 138
    .line 139
    return-void

    .line 140
    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    invoke-static {p1}, Lw3/j0;->l(Landroid/content/Context;)Lcom/anagh/openliquid/internal/Launcher;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    if-eqz p1, :cond_5

    .line 149
    .line 150
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->isShaking()Z

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    if-nez p1, :cond_5

    .line 155
    .line 156
    :try_start_0
    sget-object p1, Landroid/provider/CalendarContract;->CONTENT_URI:Landroid/net/Uri;

    .line 157
    .line 158
    invoke-virtual {p1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    const-string v0, "time"

    .line 163
    .line 164
    invoke-virtual {p1, v0}, Landroid/net/Uri$Builder;->appendPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 165
    .line 166
    .line 167
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 168
    .line 169
    .line 170
    move-result-wide v0

    .line 171
    invoke-static {p1, v0, v1}, Landroid/content/ContentUris;->appendId(Landroid/net/Uri$Builder;J)Landroid/net/Uri$Builder;

    .line 172
    .line 173
    .line 174
    new-instance v0, Landroid/content/Intent;

    .line 175
    .line 176
    const-string v1, "android.intent.action.VIEW"

    .line 177
    .line 178
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    invoke-virtual {v0, p1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    const/high16 v0, 0x10000000

    .line 190
    .line 191
    invoke-virtual {p1, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 192
    .line 193
    .line 194
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->b1:Landroid/content/Context;

    .line 195
    .line 196
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 197
    .line 198
    .line 199
    return-void

    .line 200
    :catch_0
    move-exception p1

    .line 201
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    :cond_5
    return-void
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

.method public final onDetachedFromWindow()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->E1:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->G1:Ljava/util/concurrent/atomic/AtomicReference;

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
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->G1:Ljava/util/concurrent/atomic/AtomicReference;

    .line 18
    .line 19
    invoke-interface {v0}, Lh4/b;->b()V

    .line 20
    .line 21
    .line 22
    :cond_0
    iput-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->G1:Ljava/util/concurrent/atomic/AtomicReference;

    .line 23
    .line 24
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->u1:Z

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->b1:Landroid/content/Context;

    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->H1:LM3/a;

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    .line 39
    .line 40
    :catchall_0
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->u1:Z

    .line 41
    .line 42
    :cond_1
    invoke-virtual {p0, p0}, LD3/d;->D0(Lw3/X;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_4

    .line 50
    .line 51
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->j1:LC3/d;

    .line 52
    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 56
    .line 57
    iput-object v2, v0, LC3/d;->q:Ljava/util/List;

    .line 58
    .line 59
    invoke-virtual {v0}, Lr0/D;->f()V

    .line 60
    .line 61
    .line 62
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->k1:LC3/d;

    .line 63
    .line 64
    if-eqz v0, :cond_3

    .line 65
    .line 66
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 67
    .line 68
    iput-object v2, v0, LC3/d;->q:Ljava/util/List;

    .line 69
    .line 70
    invoke-virtual {v0}, Lr0/D;->f()V

    .line 71
    .line 72
    .line 73
    :cond_3
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->t1:Z

    .line 74
    .line 75
    :cond_4
    invoke-super {p0}, LD3/d;->onDetachedFromWindow()V

    .line 76
    .line 77
    .line 78
    return-void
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
    move-object p1, p0

    .line 5
    sget-boolean p2, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 6
    .line 7
    iget-boolean p3, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->w1:Z

    .line 8
    .line 9
    invoke-virtual {p0, p2, p3}, LD3/d;->B0(ZZ)Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->L0()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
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
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->I1:I

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1, p2}, LD3/d;->s0(III)V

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

.method public final onWindowVisibilityChanged(I)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onWindowVisibilityChanged(I)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_3

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_3

    .line 11
    .line 12
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_3

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->K0()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->e1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->b1:Landroid/content/Context;

    .line 34
    .line 35
    invoke-static {v0}, Lw3/j0;->w(Landroid/content/Context;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    const/4 v0, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 v0, 0x0

    .line 44
    :goto_0
    if-nez p1, :cond_1

    .line 45
    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    :cond_1
    if-eqz p1, :cond_2

    .line 49
    .line 50
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->t1:Z

    .line 51
    .line 52
    :cond_2
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->J0()V

    .line 53
    .line 54
    .line 55
    :cond_3
    return-void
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

.method public setOnClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    if-eq p1, p0, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->D1:Landroid/view/View$OnClickListener;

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

.method public setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->d1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    new-instance v1, Lcom/anagh/openliquid/internal/leftpage/widgets/a;

    .line 11
    .line 12
    const/4 v2, 0x3

    .line 13
    invoke-direct {v1, p0, p1, v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/a;-><init>(LD3/d;Landroid/view/View$OnLongClickListener;I)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v1, 0x0

    .line 18
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    return-void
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
