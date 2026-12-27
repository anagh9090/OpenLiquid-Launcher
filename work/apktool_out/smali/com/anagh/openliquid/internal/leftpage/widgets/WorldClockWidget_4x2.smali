.class public Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;
.super LD3/d;
.source "SourceFile"

# interfaces
.implements Lw3/X;


# static fields
.field public static final synthetic t1:I


# instance fields
.field public b1:I

.field public final c1:I

.field public d1:Z

.field public e1:Z

.field public f1:Z

.field public g1:Z

.field public final h1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

.field public final i1:[Landroid/view/View;

.field public final j1:[Landroidx/appcompat/widget/AppCompatImageView;

.field public final k1:[Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public final l1:[Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public final m1:[Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public final n1:[Landroid/view/View;

.field public final o1:Ljava/text/SimpleDateFormat;

.field public final p1:Ljava/text/SimpleDateFormat;

.field public q1:[Ljava/lang/String;

.field public r1:Landroid/view/View$OnClickListener;

.field public final s1:Landroid/content/BroadcastReceiver;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 9

    .line 3
    invoke-direct {p0, p1, p2, p3}, LD3/d;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p3, -0x1

    .line 4
    iput p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->b1:I

    const/4 p3, 0x0

    .line 5
    iput-boolean p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->f1:Z

    .line 6
    iput-boolean p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->g1:Z

    const/4 v0, 0x4

    .line 7
    new-array v1, v0, [Landroid/view/View;

    iput-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->i1:[Landroid/view/View;

    .line 8
    new-array v1, v0, [Landroidx/appcompat/widget/AppCompatImageView;

    iput-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->j1:[Landroidx/appcompat/widget/AppCompatImageView;

    .line 9
    new-array v1, v0, [Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    iput-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->k1:[Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 10
    new-array v1, v0, [Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    iput-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->l1:[Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 11
    new-array v1, v0, [Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    iput-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->m1:[Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    const/4 v1, 0x3

    .line 12
    new-array v1, v1, [Landroid/view/View;

    iput-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->n1:[Landroid/view/View;

    .line 13
    new-instance v1, Ljava/text/SimpleDateFormat;

    const-string v2, "HH:mm"

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v3

    invoke-direct {v1, v2, v3}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    iput-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->o1:Ljava/text/SimpleDateFormat;

    .line 14
    new-instance v1, Ljava/text/SimpleDateFormat;

    const-string v2, "h:mm a"

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v3

    invoke-direct {v1, v2, v3}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    iput-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->p1:Ljava/text/SimpleDateFormat;

    .line 15
    sget-object v1, Lcom/anagh/openliquid/internal/leftpage/widgets/m0;->a:[Ljava/lang/String;

    invoke-virtual {v1}, [Ljava/lang/String;->clone()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    .line 16
    iput-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->q1:[Ljava/lang/String;

    .line 17
    new-instance v1, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2$1;

    invoke-direct {v1, p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2$1;-><init>(Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;)V

    iput-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->s1:Landroid/content/BroadcastReceiver;

    if-eqz p2, :cond_0

    .line 18
    sget-object v1, Lcom/anagh/openliquid/g;->J:[I

    invoke-virtual {p1, p2, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p2

    .line 19
    invoke-virtual {p2, p3, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    iput-boolean v1, p0, LD3/d;->X0:Z

    .line 20
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 21
    :cond_0
    invoke-virtual {p0}, LD3/d;->getDefaultWidgetPadding()I

    move-result p2

    iput p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->c1:I

    .line 22
    invoke-virtual {p0}, LD3/d;->o0()Z

    move-result p2

    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->d1:Z

    .line 23
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    const p2, 0x7f0d0142

    const/4 v1, 0x1

    invoke-virtual {p1, p2, p0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    const p1, 0x7f0a0523

    .line 24
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->h1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    const p1, 0x7f0a04c0

    const p2, 0x7f0a04c1

    const v1, 0x7f0a04be

    const v2, 0x7f0a04bf

    .line 25
    filled-new-array {v1, v2, p1, p2}, [I

    move-result-object p1

    const p2, 0x7f0a04b8

    const v1, 0x7f0a04b9

    const v2, 0x7f0a04b6

    const v3, 0x7f0a04b7

    .line 26
    filled-new-array {v2, v3, p2, v1}, [I

    move-result-object p2

    const v1, 0x7f0a04b1

    const v2, 0x7f0a04b2

    const v3, 0x7f0a04af

    const v4, 0x7f0a04b0

    .line 27
    filled-new-array {v3, v4, v1, v2}, [I

    move-result-object v1

    const v2, 0x7f0a04c4

    const v3, 0x7f0a04c5

    const v4, 0x7f0a04c2

    const v5, 0x7f0a04c3

    .line 28
    filled-new-array {v4, v5, v2, v3}, [I

    move-result-object v2

    const v3, 0x7f0a04bc

    const v4, 0x7f0a04bd

    const v5, 0x7f0a04ba

    const v6, 0x7f0a04bb

    .line 29
    filled-new-array {v5, v6, v3, v4}, [I

    move-result-object v3

    const v4, 0x7f0a04b3

    const v5, 0x7f0a04b4

    const v6, 0x7f0a04b5

    .line 30
    filled-new-array {v4, v5, v6}, [I

    move-result-object v4

    const/4 v5, 0x0

    :goto_0
    if-ge v5, v0, :cond_2

    .line 31
    aget v6, p1, v5

    invoke-virtual {p0, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    iget-object v7, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->i1:[Landroid/view/View;

    aput-object v6, v7, v5

    .line 32
    aget v6, p2, v5

    invoke-virtual {p0, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Landroidx/appcompat/widget/AppCompatImageView;

    iget-object v8, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->j1:[Landroidx/appcompat/widget/AppCompatImageView;

    aput-object v6, v8, v5

    .line 33
    aget v6, v1, v5

    invoke-virtual {p0, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    iget-object v8, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->k1:[Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    aput-object v6, v8, v5

    .line 34
    aget v6, v2, v5

    invoke-virtual {p0, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    iget-object v8, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->l1:[Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    aput-object v6, v8, v5

    .line 35
    aget v6, v3, v5

    invoke-virtual {p0, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    iget-object v8, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->m1:[Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    aput-object v6, v8, v5

    .line 36
    aget-object v6, v7, v5

    if-eqz v6, :cond_1

    .line 37
    new-instance v7, LD3/g;

    const/4 v8, 0x4

    invoke-direct {v7, v5, v8, p0}, LD3/g;-><init>(IILjava/lang/Object;)V

    invoke-virtual {v6, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_1
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    .line 38
    :cond_2
    :goto_1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->n1:[Landroid/view/View;

    array-length p2, p1

    if-ge p3, p2, :cond_3

    .line 39
    aget p2, v4, p3

    invoke-virtual {p0, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    aput-object p2, p1, p3

    add-int/lit8 p3, p3, 0x1

    goto :goto_1

    .line 40
    :cond_3
    new-instance p1, Lcom/anagh/openliquid/internal/leftpage/widgets/o0;

    const/4 p2, 0x1

    invoke-direct {p1, p0, p2}, Lcom/anagh/openliquid/internal/leftpage/widgets/o0;-><init>(Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;I)V

    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 41
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->K0()V

    return-void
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
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->I0()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->L()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->J0()V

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

.method public final I0()V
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

.method public final J0()V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->h1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto/16 :goto_11

    .line 8
    .line 9
    :cond_0
    iget-boolean v2, v0, LD3/d;->X0:Z

    .line 10
    .line 11
    iget v3, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->c1:I

    .line 12
    .line 13
    invoke-virtual {v0, v3, v1, v2}, LD3/d;->z0(ILandroid/view/View;Z)F

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    iput-boolean v2, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->e1:Z

    .line 22
    .line 23
    invoke-virtual {v0}, LD3/d;->o0()Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    iget-object v4, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->h1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 28
    .line 29
    invoke-static {v4, v2, v3, v1}, LD3/d;->l0(Landroid/view/View;ZZF)V

    .line 30
    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    if-nez v2, :cond_2

    .line 34
    .line 35
    if-eqz v3, :cond_1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v2, 0x0

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    :goto_0
    const/4 v2, 0x1

    .line 41
    :goto_1
    if-eqz v2, :cond_3

    .line 42
    .line 43
    const/4 v3, -0x1

    .line 44
    goto :goto_2

    .line 45
    :cond_3
    const/high16 v3, -0x1000000

    .line 46
    .line 47
    :goto_2
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    if-eqz v2, :cond_4

    .line 52
    .line 53
    const v6, 0x7f06035d

    .line 54
    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_4
    const v6, 0x7f06035e

    .line 58
    .line 59
    .line 60
    :goto_3
    invoke-static {v5, v6}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    if-eqz v2, :cond_5

    .line 69
    .line 70
    const v2, 0x7f060372

    .line 71
    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_5
    const v2, 0x7f060373

    .line 75
    .line 76
    .line 77
    :goto_4
    invoke-static {v6, v2}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    const v7, 0x7f060371

    .line 86
    .line 87
    .line 88
    invoke-static {v6, v7}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 89
    .line 90
    .line 91
    move-result v6

    .line 92
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 93
    .line 94
    .line 95
    move-result-object v7

    .line 96
    const v8, 0x7f060374

    .line 97
    .line 98
    .line 99
    invoke-static {v7, v8}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    iget-object v8, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->n1:[Landroid/view/View;

    .line 104
    .line 105
    array-length v9, v8

    .line 106
    const/4 v10, 0x0

    .line 107
    :goto_5
    if-ge v10, v9, :cond_7

    .line 108
    .line 109
    aget-object v11, v8, v10

    .line 110
    .line 111
    if-eqz v11, :cond_6

    .line 112
    .line 113
    invoke-virtual {v11, v2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 114
    .line 115
    .line 116
    :cond_6
    add-int/lit8 v10, v10, 0x1

    .line 117
    .line 118
    goto :goto_5

    .line 119
    :cond_7
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    invoke-static {v2}, Landroid/text/format/DateFormat;->is24HourFormat(Landroid/content/Context;)Z

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    if-eqz v2, :cond_8

    .line 128
    .line 129
    iget-object v8, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->o1:Ljava/text/SimpleDateFormat;

    .line 130
    .line 131
    goto :goto_6

    .line 132
    :cond_8
    iget-object v8, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->p1:Ljava/text/SimpleDateFormat;

    .line 133
    .line 134
    :goto_6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 135
    .line 136
    .line 137
    move-result-wide v9

    .line 138
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    .line 139
    .line 140
    .line 141
    move-result-object v11

    .line 142
    invoke-static {v11}, Ljava/util/Calendar;->getInstance(Ljava/util/TimeZone;)Ljava/util/Calendar;

    .line 143
    .line 144
    .line 145
    move-result-object v12

    .line 146
    invoke-virtual {v12, v9, v10}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v12, v1}, Ljava/util/Calendar;->get(I)I

    .line 150
    .line 151
    .line 152
    move-result v13

    .line 153
    mul-int/lit16 v13, v13, 0x190

    .line 154
    .line 155
    const/4 v14, 0x6

    .line 156
    invoke-virtual {v12, v14}, Ljava/util/Calendar;->get(I)I

    .line 157
    .line 158
    .line 159
    move-result v12

    .line 160
    add-int/2addr v12, v13

    .line 161
    invoke-virtual {v11, v9, v10}, Ljava/util/TimeZone;->getOffset(J)I

    .line 162
    .line 163
    .line 164
    move-result v13

    .line 165
    const/4 v15, 0x0

    .line 166
    :goto_7
    const/4 v4, 0x4

    .line 167
    if-ge v15, v4, :cond_17

    .line 168
    .line 169
    iget-object v4, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->q1:[Ljava/lang/String;

    .line 170
    .line 171
    aget-object v4, v4, v15

    .line 172
    .line 173
    const-string v1, "LOCAL"

    .line 174
    .line 175
    invoke-virtual {v1, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 176
    .line 177
    .line 178
    move-result v1

    .line 179
    if-eqz v1, :cond_9

    .line 180
    .line 181
    move-object v1, v11

    .line 182
    goto :goto_8

    .line 183
    :cond_9
    invoke-static {v4}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    :goto_8
    invoke-static {v1}, Ljava/util/Calendar;->getInstance(Ljava/util/TimeZone;)Ljava/util/Calendar;

    .line 188
    .line 189
    .line 190
    move-result-object v14

    .line 191
    invoke-virtual {v14, v9, v10}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 192
    .line 193
    .line 194
    move/from16 v16, v2

    .line 195
    .line 196
    const/16 v2, 0xb

    .line 197
    .line 198
    invoke-virtual {v14, v2}, Ljava/util/Calendar;->get(I)I

    .line 199
    .line 200
    .line 201
    move-result v2

    .line 202
    move/from16 v17, v6

    .line 203
    .line 204
    const/4 v6, 0x6

    .line 205
    if-lt v2, v6, :cond_a

    .line 206
    .line 207
    const/16 v6, 0x12

    .line 208
    .line 209
    if-ge v2, v6, :cond_a

    .line 210
    .line 211
    const/4 v2, 0x1

    .line 212
    goto :goto_9

    .line 213
    :cond_a
    const/4 v2, 0x0

    .line 214
    :goto_9
    iget-object v6, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->j1:[Landroidx/appcompat/widget/AppCompatImageView;

    .line 215
    .line 216
    move/from16 v18, v2

    .line 217
    .line 218
    aget-object v2, v6, v15

    .line 219
    .line 220
    if-eqz v2, :cond_d

    .line 221
    .line 222
    if-eqz v18, :cond_b

    .line 223
    .line 224
    const v19, 0x7f08016c

    .line 225
    .line 226
    .line 227
    move-object/from16 v20, v6

    .line 228
    .line 229
    const v6, 0x7f08016c

    .line 230
    .line 231
    .line 232
    goto :goto_a

    .line 233
    :cond_b
    const v19, 0x7f080160

    .line 234
    .line 235
    .line 236
    move-object/from16 v20, v6

    .line 237
    .line 238
    const v6, 0x7f080160

    .line 239
    .line 240
    .line 241
    :goto_a
    invoke-virtual {v2, v6}, Landroidx/appcompat/widget/AppCompatImageView;->setImageResource(I)V

    .line 242
    .line 243
    .line 244
    aget-object v2, v20, v15

    .line 245
    .line 246
    if-eqz v18, :cond_c

    .line 247
    .line 248
    move/from16 v6, v17

    .line 249
    .line 250
    goto :goto_b

    .line 251
    :cond_c
    move v6, v7

    .line 252
    :goto_b
    invoke-static {v6}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 253
    .line 254
    .line 255
    move-result-object v6

    .line 256
    invoke-static {v2, v6}, Landroid/support/v4/media/session/i;->H(Landroid/widget/ImageView;Landroid/content/res/ColorStateList;)V

    .line 257
    .line 258
    .line 259
    :cond_d
    iget-object v2, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->k1:[Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 260
    .line 261
    aget-object v6, v2, v15

    .line 262
    .line 263
    if-eqz v6, :cond_e

    .line 264
    .line 265
    move-object/from16 v18, v2

    .line 266
    .line 267
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 268
    .line 269
    .line 270
    move-result-object v2

    .line 271
    invoke-static {v2, v4}, Lcom/anagh/openliquid/internal/leftpage/widgets/m0;->b(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v2

    .line 275
    invoke-virtual {v6, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 276
    .line 277
    .line 278
    aget-object v2, v18, v15

    .line 279
    .line 280
    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 281
    .line 282
    .line 283
    :cond_e
    iget-object v2, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->l1:[Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 284
    .line 285
    aget-object v4, v2, v15

    .line 286
    .line 287
    if-eqz v4, :cond_10

    .line 288
    .line 289
    invoke-virtual {v8, v1}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 290
    .line 291
    .line 292
    aget-object v4, v2, v15

    .line 293
    .line 294
    invoke-virtual {v14}, Ljava/util/Calendar;->getTime()Ljava/util/Date;

    .line 295
    .line 296
    .line 297
    move-result-object v6

    .line 298
    invoke-virtual {v8, v6}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v6

    .line 302
    invoke-virtual {v4, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 303
    .line 304
    .line 305
    aget-object v4, v2, v15

    .line 306
    .line 307
    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 308
    .line 309
    .line 310
    aget-object v2, v2, v15

    .line 311
    .line 312
    if-eqz v16, :cond_f

    .line 313
    .line 314
    const/high16 v4, 0x41900000    # 18.0f

    .line 315
    .line 316
    goto :goto_c

    .line 317
    :cond_f
    const/high16 v4, 0x41600000    # 14.0f

    .line 318
    .line 319
    :goto_c
    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setTextSize(F)V

    .line 320
    .line 321
    .line 322
    :cond_10
    iget-object v2, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->m1:[Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 323
    .line 324
    aget-object v4, v2, v15

    .line 325
    .line 326
    if-eqz v4, :cond_16

    .line 327
    .line 328
    const/4 v4, 0x1

    .line 329
    invoke-virtual {v14, v4}, Ljava/util/Calendar;->get(I)I

    .line 330
    .line 331
    .line 332
    move-result v6

    .line 333
    mul-int/lit16 v6, v6, 0x190

    .line 334
    .line 335
    const/4 v4, 0x6

    .line 336
    invoke-virtual {v14, v4}, Ljava/util/Calendar;->get(I)I

    .line 337
    .line 338
    .line 339
    move-result v14

    .line 340
    add-int/2addr v14, v6

    .line 341
    if-le v14, v12, :cond_11

    .line 342
    .line 343
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 344
    .line 345
    .line 346
    move-result-object v6

    .line 347
    const v14, 0x7f1202de

    .line 348
    .line 349
    .line 350
    invoke-virtual {v6, v14}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v6

    .line 354
    goto :goto_d

    .line 355
    :cond_11
    if-ge v14, v12, :cond_12

    .line 356
    .line 357
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 358
    .line 359
    .line 360
    move-result-object v6

    .line 361
    const v14, 0x7f1202df

    .line 362
    .line 363
    .line 364
    invoke-virtual {v6, v14}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v6

    .line 368
    goto :goto_d

    .line 369
    :cond_12
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 370
    .line 371
    .line 372
    move-result-object v6

    .line 373
    const v14, 0x7f1202dd

    .line 374
    .line 375
    .line 376
    invoke-virtual {v6, v14}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v6

    .line 380
    :goto_d
    invoke-virtual {v1, v9, v10}, Ljava/util/TimeZone;->getOffset(J)I

    .line 381
    .line 382
    .line 383
    move-result v1

    .line 384
    sub-int/2addr v1, v13

    .line 385
    const v14, 0xea60

    .line 386
    .line 387
    .line 388
    div-int/2addr v1, v14

    .line 389
    if-nez v1, :cond_13

    .line 390
    .line 391
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 392
    .line 393
    .line 394
    move-result-object v1

    .line 395
    const v14, 0x7f1202da

    .line 396
    .line 397
    .line 398
    invoke-virtual {v1, v14}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object v1

    .line 402
    move-object/from16 v18, v2

    .line 403
    .line 404
    goto :goto_10

    .line 405
    :cond_13
    if-lez v1, :cond_14

    .line 406
    .line 407
    const-string v14, "+"

    .line 408
    .line 409
    goto :goto_e

    .line 410
    :cond_14
    const-string v14, "-"

    .line 411
    .line 412
    :goto_e
    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    .line 413
    .line 414
    .line 415
    move-result v1

    .line 416
    div-int/lit8 v4, v1, 0x3c

    .line 417
    .line 418
    rem-int/lit8 v1, v1, 0x3c

    .line 419
    .line 420
    const-string v0, "h"

    .line 421
    .line 422
    if-nez v1, :cond_15

    .line 423
    .line 424
    new-instance v1, Ljava/lang/StringBuilder;

    .line 425
    .line 426
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 427
    .line 428
    .line 429
    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 430
    .line 431
    .line 432
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 433
    .line 434
    .line 435
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 436
    .line 437
    .line 438
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 439
    .line 440
    .line 441
    move-result-object v0

    .line 442
    move-object/from16 v18, v2

    .line 443
    .line 444
    :goto_f
    move-object v1, v0

    .line 445
    goto :goto_10

    .line 446
    :cond_15
    move-object/from16 v18, v2

    .line 447
    .line 448
    new-instance v2, Ljava/lang/StringBuilder;

    .line 449
    .line 450
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 451
    .line 452
    .line 453
    invoke-virtual {v2, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 454
    .line 455
    .line 456
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 457
    .line 458
    .line 459
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 460
    .line 461
    .line 462
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 463
    .line 464
    .line 465
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 466
    .line 467
    .line 468
    move-result-object v0

    .line 469
    goto :goto_f

    .line 470
    :goto_10
    aget-object v0, v18, v15

    .line 471
    .line 472
    new-instance v2, Ljava/lang/StringBuilder;

    .line 473
    .line 474
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 475
    .line 476
    .line 477
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 478
    .line 479
    .line 480
    const-string v4, " "

    .line 481
    .line 482
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 483
    .line 484
    .line 485
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 486
    .line 487
    .line 488
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 489
    .line 490
    .line 491
    move-result-object v1

    .line 492
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 493
    .line 494
    .line 495
    aget-object v0, v18, v15

    .line 496
    .line 497
    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 498
    .line 499
    .line 500
    :cond_16
    add-int/lit8 v15, v15, 0x1

    .line 501
    .line 502
    move/from16 v2, v16

    .line 503
    .line 504
    move/from16 v6, v17

    .line 505
    .line 506
    const/4 v1, 0x1

    .line 507
    const/4 v14, 0x6

    .line 508
    move-object/from16 v0, p0

    .line 509
    .line 510
    goto/16 :goto_7

    .line 511
    .line 512
    :cond_17
    :goto_11
    return-void
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
    .line 1146
    .line 1147
    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    .line 1170
    .line 1171
    .line 1172
    .line 1173
    .line 1174
    .line 1175
    .line 1176
    .line 1177
    .line 1178
    .line 1179
    .line 1180
    .line 1181
    .line 1182
    .line 1183
    .line 1184
    .line 1185
    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    .line 1280
    .line 1281
    .line 1282
    .line 1283
    .line 1284
    .line 1285
    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    .line 1326
    .line 1327
    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    .line 1334
    .line 1335
    .line 1336
    .line 1337
    .line 1338
    .line 1339
    .line 1340
.end method

.method public final K0()V
    .locals 2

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
    const/4 v0, -0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->getWidgetId()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v1, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/m0;->c(Landroid/content/Context;I)[Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->q1:[Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->J0()V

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

.method public final b(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->d1:Z

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->J0()V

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

.method public getGlassHeight()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->h1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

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
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->h1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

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
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->h1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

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
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->h1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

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
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->h1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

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
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->h1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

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

.method public getWidgetId()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->b1:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    :goto_0
    if-eqz v0, :cond_2

    .line 11
    .line 12
    instance-of v1, v0, Lcom/anagh/openliquid/internal/a2;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    move-object v1, v0

    .line 17
    check-cast v1, Lcom/anagh/openliquid/internal/a2;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/a2;->getAppWidgetId()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-lez v1, :cond_1

    .line 24
    .line 25
    iput v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->b1:I

    .line 26
    .line 27
    return v1

    .line 28
    :cond_1
    invoke-interface {v0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    goto :goto_0

    .line 33
    :cond_2
    const/4 v0, -0x1

    .line 34
    return v0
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
.end method

.method public final j0(Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LD3/d;->o0()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->I0()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->d1:Z

    .line 13
    .line 14
    if-ne v1, p1, :cond_0

    .line 15
    .line 16
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->e1:Z

    .line 17
    .line 18
    if-eq v1, v0, :cond_1

    .line 19
    .line 20
    :cond_0
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->d1:Z

    .line 21
    .line 22
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->J0()V

    .line 23
    .line 24
    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 28
    .line 29
    .line 30
    :cond_2
    return-void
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

.method public final n0(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->b1:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    iput p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->b1:I

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->K0()V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-void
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

.method public final onAttachedToWindow()V
    .locals 5

    .line 1
    invoke-super {p0}, LD3/d;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->I0()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LD3/d;->F0()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_3

    .line 15
    .line 16
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->g1:Z

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, LD3/d;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Lcom/anagh/openliquid/internal/Launcher;->setOnTinyDBChangeListener(Lw3/X;)V

    .line 26
    .line 27
    .line 28
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->g1:Z

    .line 29
    .line 30
    :cond_0
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->f1:Z

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    :try_start_0
    new-instance v0, Landroid/content/IntentFilter;

    .line 36
    .line 37
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v2, "android.intent.action.TIME_TICK"

    .line 41
    .line 42
    invoke-virtual {v0, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const-string v2, "android.intent.action.TIME_SET"

    .line 46
    .line 47
    invoke-virtual {v0, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    const-string v2, "android.intent.action.TIMEZONE_CHANGED"

    .line 51
    .line 52
    invoke-virtual {v0, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    sget-boolean v3, Lcom/anagh/openliquid/internal/f3;->i:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    .line 65
    iget-object v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->s1:Landroid/content/BroadcastReceiver;

    .line 66
    .line 67
    if-eqz v3, :cond_2

    .line 68
    .line 69
    :try_start_1
    invoke-static {v2, v4, v0}, Landroidx/appcompat/app/p;->D(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_2
    invoke-virtual {v2, v4, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 74
    .line 75
    .line 76
    :goto_0
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->f1:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 77
    .line 78
    :catchall_0
    :cond_3
    :goto_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->K0()V

    .line 79
    .line 80
    .line 81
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
.end method

.method public final onDetachedFromWindow()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->f1:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->s1:Landroid/content/BroadcastReceiver;

    .line 16
    .line 17
    invoke-virtual {v0, v2}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    :catchall_0
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->f1:Z

    .line 21
    .line 22
    :goto_0
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->g1:Z

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v0, p0, LD3/d;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0, p0}, Lcom/anagh/openliquid/internal/Launcher;->removeOnTinyDBChangeListener(Lw3/X;)V

    .line 31
    .line 32
    .line 33
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->g1:Z

    .line 34
    .line 35
    :cond_1
    const/4 v0, 0x0

    .line 36
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 37
    .line 38
    .line 39
    invoke-super {p0}, LD3/d;->onDetachedFromWindow()V

    .line 40
    .line 41
    .line 42
    return-void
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

.method public final onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    sget-boolean p2, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 16
    .line 17
    if-eqz p2, :cond_2

    .line 18
    .line 19
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-nez p2, :cond_2

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->I0()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    if-eqz p2, :cond_2

    .line 33
    .line 34
    iget-boolean p2, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->e1:Z

    .line 35
    .line 36
    if-nez p2, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->J0()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 42
    .line 43
    .line 44
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-void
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
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LD3/d;->u0(II)V

    .line 2
    .line 3
    .line 4
    return-void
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
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onWindowVisibilityChanged(I)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->J0()V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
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

.method public setOnClickListener(Landroid/view/View$OnClickListener;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->r1:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    new-instance p1, Lcom/anagh/openliquid/internal/leftpage/widgets/o0;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-direct {p1, p0, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/o0;-><init>(Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;I)V

    .line 7
    .line 8
    .line 9
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 10
    .line 11
    .line 12
    return-void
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
    .locals 7

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->h1:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    new-instance v2, Lcom/anagh/openliquid/internal/leftpage/widgets/n0;

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-direct {v2, p0, p1, v3}, Lcom/anagh/openliquid/internal/leftpage/widgets/n0;-><init>(Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;Landroid/view/View$OnLongClickListener;I)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object v2, v1

    .line 19
    :goto_0
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->i1:[Landroid/view/View;

    .line 23
    .line 24
    array-length v2, v0

    .line 25
    const/4 v3, 0x0

    .line 26
    :goto_1
    if-ge v3, v2, :cond_4

    .line 27
    .line 28
    aget-object v4, v0, v3

    .line 29
    .line 30
    if-eqz v4, :cond_3

    .line 31
    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    new-instance v5, Lcom/anagh/openliquid/internal/leftpage/widgets/n0;

    .line 35
    .line 36
    const/4 v6, 0x1

    .line 37
    invoke-direct {v5, p0, p1, v6}, Lcom/anagh/openliquid/internal/leftpage/widgets/n0;-><init>(Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;Landroid/view/View$OnLongClickListener;I)V

    .line 38
    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_2
    move-object v5, v1

    .line 42
    :goto_2
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 43
    .line 44
    .line 45
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_4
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
