.class public Lcom/anagh/openliquid/internal/BubbleTextView;
.super Lcom/anagh/openliquid/internal/core/LiquidGlassView;
.source "SourceFile"

# interfaces
.implements Lcom/anagh/openliquid/internal/o;
.implements Lm3/i;


# static fields
.field public static A1:F

.field public static B1:F

.field public static C1:F

.field public static final x1:Landroid/util/SparseArray;

.field public static y1:Z

.field public static z1:F


# instance fields
.field public final P0:Lcom/anagh/openliquid/internal/Launcher;

.field public Q0:Landroid/graphics/drawable/Drawable;

.field public R0:Landroid/graphics/Bitmap;

.field public final S0:LV1/l;

.field public final T0:Lcom/anagh/openliquid/internal/Z2;

.field public U0:F

.field public final V0:Z

.field public final W0:I

.field public final X0:F

.field public final Y0:I

.field public Z0:I

.field public a1:Z

.field public b1:Z

.field public c1:Z

.field public d1:Z

.field public e1:I

.field public f1:I

.field public final g1:Lcom/anagh/openliquid/internal/util/CustomIconView;

.field public final h1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public final i1:Lcom/anagh/openliquid/internal/util/DeleteCircleView;

.field public final j1:Lcom/anagh/openliquid/internal/util/BadgeTextView;

.field public k1:Ljava/lang/String;

.field public l1:Lcom/anagh/openliquid/internal/P2;

.field public m1:[I

.field public n1:Z

.field public final o1:Landroid/animation/ObjectAnimator;

.field public final p1:Landroid/animation/ObjectAnimator;

.field public final q1:Landroid/animation/PropertyValuesHolder;

.field public final r1:Landroid/animation/PropertyValuesHolder;

.field public final s1:Lcom/anagh/openliquid/internal/d;

.field public final t1:Landroid/content/pm/LauncherApps;

.field public u1:Ljava/util/List;

.field public v1:Z

.field public w1:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Landroid/util/SparseArray;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Landroid/util/SparseArray;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/anagh/openliquid/internal/BubbleTextView;->x1:Landroid/util/SparseArray;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    sput-boolean v0, Lcom/anagh/openliquid/internal/BubbleTextView;->y1:Z

    .line 11
    .line 12
    const v0, 0x3ecccccd    # 0.4f

    .line 13
    .line 14
    .line 15
    sput v0, Lcom/anagh/openliquid/internal/BubbleTextView;->z1:F

    .line 16
    .line 17
    const v0, 0x3eb33333    # 0.35f

    .line 18
    .line 19
    .line 20
    sput v0, Lcom/anagh/openliquid/internal/BubbleTextView;->A1:F

    .line 21
    .line 22
    const v0, 0x3e99999a    # 0.3f

    .line 23
    .line 24
    .line 25
    sput v0, Lcom/anagh/openliquid/internal/BubbleTextView;->B1:F

    .line 26
    .line 27
    const/high16 v0, 0x40000000    # 2.0f

    .line 28
    .line 29
    sput v0, Lcom/anagh/openliquid/internal/BubbleTextView;->C1:F

    .line 30
    .line 31
    return-void
    .line 32
    .line 33
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0}, Lcom/anagh/openliquid/internal/BubbleTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 6

    const/4 p3, 0x3

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 v1, -0x1

    .line 3
    iput v1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->Z0:I

    .line 4
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->b1:Z

    .line 5
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->c1:Z

    const/4 v2, 0x1

    .line 6
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->d1:Z

    .line 7
    iput v1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->e1:I

    .line 8
    iput v1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->f1:I

    .line 9
    const-string v1, ""

    iput-object v1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->k1:Ljava/lang/String;

    .line 10
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->n1:Z

    .line 11
    new-instance v1, Lcom/anagh/openliquid/internal/d;

    const/4 v3, 0x2

    invoke-direct {v1, v3, p0}, Lcom/anagh/openliquid/internal/d;-><init>(ILjava/lang/Object;)V

    iput-object v1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->s1:Lcom/anagh/openliquid/internal/d;

    const/4 v1, 0x0

    .line 12
    iput-object v1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->t1:Landroid/content/pm/LauncherApps;

    .line 13
    iput-object v1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->u1:Ljava/util/List;

    .line 14
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->v1:Z

    .line 15
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->w1:Z

    .line 16
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    const v4, 0x7f0d0045

    invoke-virtual {v1, v4, p0, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    const v1, 0x7f0a021d

    .line 17
    invoke-virtual {p0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Lcom/anagh/openliquid/internal/util/CustomIconView;

    iput-object v1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->g1:Lcom/anagh/openliquid/internal/util/CustomIconView;

    const v1, 0x7f0a0224

    .line 18
    invoke-virtual {p0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    iput-object v1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->h1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    const v4, 0x7f0a0220

    .line 19
    invoke-virtual {p0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Lcom/anagh/openliquid/internal/util/DeleteCircleView;

    iput-object v4, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->i1:Lcom/anagh/openliquid/internal/util/DeleteCircleView;

    const v4, 0x7f0a021e

    .line 20
    invoke-virtual {p0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Lcom/anagh/openliquid/internal/util/BadgeTextView;

    iput-object v4, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->j1:Lcom/anagh/openliquid/internal/util/BadgeTextView;

    .line 21
    sget-object v4, Lcom/anagh/openliquid/g;->f:[I

    invoke-virtual {p1, p2, v4, v0, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p2

    const/4 v4, 0x4

    .line 22
    invoke-virtual {p2, v4, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v4

    iput-boolean v4, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->V0:Z

    .line 23
    invoke-virtual {p2, v2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v4

    if-eqz v4, :cond_0

    const/16 v4, 0x8

    goto :goto_0

    :cond_0
    const/4 v4, 0x0

    :goto_0
    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 24
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 25
    move-object p2, p1

    check-cast p2, Lcom/anagh/openliquid/internal/Launcher;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 26
    sget-boolean v4, Lcom/anagh/openliquid/internal/f3;->e:Z

    if-eqz v4, :cond_1

    .line 27
    const-string v4, "launcherapps"

    invoke-virtual {p1, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/pm/LauncherApps;

    iput-object p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->t1:Landroid/content/pm/LauncherApps;

    .line 28
    :cond_1
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    move-result-object p1

    .line 29
    iget p2, p1, Lcom/anagh/openliquid/internal/b0;->G:I

    iput p2, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->W0:I

    .line 30
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const v4, 0x7f070134

    invoke-virtual {p2, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p2

    int-to-float p2, p2

    iput p2, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->X0:F

    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const v4, 0x7f070129

    invoke-virtual {p2, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p2

    iput p2, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->Y0:I

    .line 32
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 33
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 34
    iget p1, p1, Lcom/anagh/openliquid/internal/b0;->H:I

    int-to-float p1, p1

    .line 35
    invoke-virtual {v1, v0, p1}, Lm/P;->setTextSize(IF)V

    .line 36
    iget p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->Z0:I

    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/BubbleTextView;->setTextColor(I)V

    .line 37
    invoke-virtual {v1, v0, v0}, Landroid/view/View;->measure(II)V

    .line 38
    new-array p1, p3, [F

    fill-array-data p1, :array_0

    .line 39
    const-string p2, "scaleX"

    invoke-static {p2, p1}, Landroid/animation/PropertyValuesHolder;->ofFloat(Ljava/lang/String;[F)Landroid/animation/PropertyValuesHolder;

    move-result-object p1

    new-array p3, p3, [F

    fill-array-data p3, :array_1

    .line 40
    const-string v1, "scaleY"

    invoke-static {v1, p3}, Landroid/animation/PropertyValuesHolder;->ofFloat(Ljava/lang/String;[F)Landroid/animation/PropertyValuesHolder;

    move-result-object p3

    new-array v4, v3, [Landroid/animation/PropertyValuesHolder;

    aput-object p1, v4, v0

    aput-object p3, v4, v2

    .line 41
    invoke-static {p0, v4}, Lcom/anagh/openliquid/internal/S1;->c(Landroid/view/View;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    move-result-object p1

    .line 42
    new-instance p3, Lcom/anagh/openliquid/internal/F;

    invoke-direct {p3, p0, v0}, Lcom/anagh/openliquid/internal/F;-><init>(Lcom/anagh/openliquid/internal/BubbleTextView;I)V

    invoke-virtual {p1, p3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    const-wide/16 v4, 0x170

    .line 43
    invoke-virtual {p1, v4, v5}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 44
    iput-object p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->o1:Landroid/animation/ObjectAnimator;

    .line 45
    new-array p1, v3, [F

    fill-array-data p1, :array_2

    invoke-static {p2, p1}, Landroid/animation/PropertyValuesHolder;->ofFloat(Ljava/lang/String;[F)Landroid/animation/PropertyValuesHolder;

    move-result-object p1

    iput-object p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->q1:Landroid/animation/PropertyValuesHolder;

    .line 46
    new-array p1, v3, [F

    fill-array-data p1, :array_3

    invoke-static {v1, p1}, Landroid/animation/PropertyValuesHolder;->ofFloat(Ljava/lang/String;[F)Landroid/animation/PropertyValuesHolder;

    move-result-object p1

    iput-object p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->r1:Landroid/animation/PropertyValuesHolder;

    .line 47
    iget-object p2, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->q1:Landroid/animation/PropertyValuesHolder;

    new-array p3, v3, [Landroid/animation/PropertyValuesHolder;

    aput-object p2, p3, v0

    aput-object p1, p3, v2

    invoke-static {p0, p3}, Lcom/anagh/openliquid/internal/S1;->c(Landroid/view/View;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    move-result-object p1

    .line 48
    new-instance p2, Lcom/anagh/openliquid/internal/F;

    invoke-direct {p2, p0, v2}, Lcom/anagh/openliquid/internal/F;-><init>(Lcom/anagh/openliquid/internal/BubbleTextView;I)V

    invoke-virtual {p1, p2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    const-wide/16 p2, 0x10c

    .line 49
    invoke-virtual {p1, p2, p3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 50
    iput-object p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->p1:Landroid/animation/ObjectAnimator;

    .line 51
    new-instance p1, LV1/l;

    invoke-direct {p1, p0}, LV1/l;-><init>(Landroid/widget/FrameLayout;)V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->S0:LV1/l;

    .line 52
    new-instance p1, Lcom/anagh/openliquid/internal/Z2;

    invoke-direct {p1, p0}, Lcom/anagh/openliquid/internal/Z2;-><init>(Landroid/view/ViewGroup;)V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->T0:Lcom/anagh/openliquid/internal/Z2;

    .line 53
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->b()Lcom/anagh/openliquid/internal/T1;

    move-result-object p1

    .line 54
    iget-object p1, p1, Lcom/anagh/openliquid/internal/T1;->f:Lg3/d;

    .line 55
    invoke-virtual {p0, p1}, Landroid/view/View;->setAccessibilityDelegate(Landroid/view/View$AccessibilityDelegate;)V

    return-void

    nop

    :array_0
    .array-data 4
        0x3f800000    # 1.0f
        0x3f75c28f    # 0.96f
        0x3f8ccccd    # 1.1f
    .end array-data

    :array_1
    .array-data 4
        0x3f800000    # 1.0f
        0x3f75c28f    # 0.96f
        0x3f8ccccd    # 1.1f
    .end array-data

    :array_2
    .array-data 4
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
    .end array-data

    :array_3
    .array-data 4
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
    .end array-data
.end method

.method private getPreloaderTheme()Landroid/content/res/Resources$Theme;
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/anagh/openliquid/internal/W2;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Lcom/anagh/openliquid/internal/W2;

    .line 10
    .line 11
    iget-wide v0, v0, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 12
    .line 13
    const-wide/16 v2, 0x0

    .line 14
    .line 15
    cmp-long v4, v0, v2

    .line 16
    .line 17
    if-ltz v4, :cond_0

    .line 18
    .line 19
    const v0, 0x7f130162

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const v0, 0x7f130161

    .line 24
    .line 25
    .line 26
    :goto_0
    sget-object v1, Lcom/anagh/openliquid/internal/BubbleTextView;->x1:Landroid/util/SparseArray;

    .line 27
    .line 28
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Landroid/content/res/Resources$Theme;

    .line 33
    .line 34
    if-nez v2, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v2}, Landroid/content/res/Resources;->newTheme()Landroid/content/res/Resources$Theme;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    const/4 v3, 0x1

    .line 45
    invoke-virtual {v2, v0, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1, v0, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    return-object v2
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

.method public static bridge synthetic i0(Lcom/anagh/openliquid/internal/BubbleTextView;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/anagh/openliquid/internal/BubbleTextView;->setIconNameHardwareLayer(Z)V

    return-void
.end method

.method public static j0(Landroid/graphics/drawable/Drawable;ZZ)Z
    .locals 3

    .line 1
    instance-of v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    check-cast p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lw3/b;->q()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->m:Z

    .line 21
    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->A:Z

    .line 25
    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    iget-object p1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->b:Landroid/graphics/Bitmap;

    .line 29
    .line 30
    invoke-static {p1}, Lw3/b;->p(Landroid/graphics/Bitmap;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    const/4 p1, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 p1, 0x0

    .line 39
    :goto_0
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->B:Z

    .line 40
    .line 41
    if-eq v0, p1, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    if-nez p2, :cond_2

    .line 45
    .line 46
    goto/16 :goto_6

    .line 47
    .line 48
    :cond_2
    :goto_1
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->B:Z

    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->h()V

    .line 51
    .line 52
    .line 53
    return v1

    .line 54
    :cond_3
    instance-of v0, p0, Lw3/n;

    .line 55
    .line 56
    if-eqz v0, :cond_8

    .line 57
    .line 58
    check-cast p0, Lw3/n;

    .line 59
    .line 60
    if-eqz p1, :cond_4

    .line 61
    .line 62
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    invoke-static {}, Lw3/b;->q()Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-eqz p1, :cond_4

    .line 70
    .line 71
    const/4 p1, 0x1

    .line 72
    goto :goto_2

    .line 73
    :cond_4
    const/4 p1, 0x0

    .line 74
    :goto_2
    iget-boolean v0, p0, Lw3/n;->I:Z

    .line 75
    .line 76
    if-eq v0, p1, :cond_5

    .line 77
    .line 78
    const/4 v0, 0x1

    .line 79
    goto :goto_3

    .line 80
    :cond_5
    const/4 v0, 0x0

    .line 81
    :goto_3
    if-nez v0, :cond_6

    .line 82
    .line 83
    if-nez p2, :cond_6

    .line 84
    .line 85
    goto :goto_6

    .line 86
    :cond_6
    iput-boolean p1, p0, Lw3/n;->I:Z

    .line 87
    .line 88
    invoke-virtual {p0}, Lw3/n;->a()Z

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    if-nez v0, :cond_7

    .line 93
    .line 94
    if-eqz p1, :cond_e

    .line 95
    .line 96
    :cond_7
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 97
    .line 98
    .line 99
    return v1

    .line 100
    :cond_8
    instance-of v0, p0, Lw3/p;

    .line 101
    .line 102
    if-eqz v0, :cond_e

    .line 103
    .line 104
    check-cast p0, Lw3/p;

    .line 105
    .line 106
    if-eqz p1, :cond_9

    .line 107
    .line 108
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    invoke-static {}, Lw3/b;->q()Z

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    if-eqz p1, :cond_9

    .line 116
    .line 117
    const/4 p1, 0x1

    .line 118
    goto :goto_4

    .line 119
    :cond_9
    const/4 p1, 0x0

    .line 120
    :goto_4
    iget-boolean v0, p0, Lw3/p;->C:Z

    .line 121
    .line 122
    if-eq v0, p1, :cond_a

    .line 123
    .line 124
    const/4 v0, 0x1

    .line 125
    goto :goto_5

    .line 126
    :cond_a
    const/4 v0, 0x0

    .line 127
    :goto_5
    if-nez v0, :cond_b

    .line 128
    .line 129
    if-nez p2, :cond_b

    .line 130
    .line 131
    goto :goto_6

    .line 132
    :cond_b
    iput-boolean p1, p0, Lw3/p;->C:Z

    .line 133
    .line 134
    if-eqz v0, :cond_c

    .line 135
    .line 136
    iput-boolean v1, p0, Lw3/p;->t:Z

    .line 137
    .line 138
    :cond_c
    invoke-virtual {p0}, Lw3/p;->a()Z

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    if-nez v0, :cond_d

    .line 143
    .line 144
    if-eqz p1, :cond_e

    .line 145
    .line 146
    :cond_d
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 147
    .line 148
    .line 149
    return v1

    .line 150
    :cond_e
    :goto_6
    return v2
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
.end method

.method public static n0(Lcom/anagh/openliquid/internal/core/LiquidGlassView;)V
    .locals 5

    .line 1
    invoke-static {}, Lw3/b;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-boolean v1, Lcom/anagh/openliquid/internal/BubbleTextView;->y1:Z

    .line 13
    .line 14
    if-nez v1, :cond_2

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    new-instance v1, Landroid/util/TypedValue;

    .line 20
    .line 21
    invoke-direct {v1}, Landroid/util/TypedValue;-><init>()V

    .line 22
    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    :try_start_0
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    const v4, 0x7f07012e

    .line 30
    .line 31
    .line 32
    invoke-virtual {v3, v4, v1, v2}, Landroid/content/res/Resources;->getValue(ILandroid/util/TypedValue;Z)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Landroid/util/TypedValue;->getFloat()F

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    sput v3, Lcom/anagh/openliquid/internal/BubbleTextView;->z1:F

    .line 40
    .line 41
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    const v4, 0x7f07012d

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3, v4, v1, v2}, Landroid/content/res/Resources;->getValue(ILandroid/util/TypedValue;Z)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, Landroid/util/TypedValue;->getFloat()F

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    sput v3, Lcom/anagh/openliquid/internal/BubbleTextView;->A1:F

    .line 56
    .line 57
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    const v4, 0x7f07012b

    .line 62
    .line 63
    .line 64
    invoke-virtual {v3, v4, v1, v2}, Landroid/content/res/Resources;->getValue(ILandroid/util/TypedValue;Z)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1}, Landroid/util/TypedValue;->getFloat()F

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    sput v1, Lcom/anagh/openliquid/internal/BubbleTextView;->B1:F

    .line 72
    .line 73
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    const v1, 0x7f07012f

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimension(I)F

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    sput v0, Lcom/anagh/openliquid/internal/BubbleTextView;->C1:F
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 85
    .line 86
    :catchall_0
    sput-boolean v2, Lcom/anagh/openliquid/internal/BubbleTextView;->y1:Z

    .line 87
    .line 88
    :cond_2
    :goto_0
    sget v0, Lcom/anagh/openliquid/internal/ioslauncher/j;->c:F

    .line 89
    .line 90
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setCornerRadiusFraction(F)V

    .line 91
    .line 92
    .line 93
    sget v0, Lcom/anagh/openliquid/internal/BubbleTextView;->z1:F

    .line 94
    .line 95
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setRefractionHeightFraction(F)V

    .line 96
    .line 97
    .line 98
    sget v0, Lcom/anagh/openliquid/internal/BubbleTextView;->A1:F

    .line 99
    .line 100
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setRefractionAmountFraction(F)V

    .line 101
    .line 102
    .line 103
    sget v0, Lcom/anagh/openliquid/internal/BubbleTextView;->B1:F

    .line 104
    .line 105
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setChromaticAberration(F)V

    .line 106
    .line 107
    .line 108
    sget v0, Lw3/P;->c:F

    .line 109
    .line 110
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setHighlightAngle(F)V

    .line 111
    .line 112
    .line 113
    sget v0, Lcom/anagh/openliquid/internal/BubbleTextView;->C1:F

    .line 114
    .line 115
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setStrokeWidthPx(F)V

    .line 116
    .line 117
    .line 118
    return-void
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

.method private setIconNameHardwareLayer(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->h1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    if-eqz p1, :cond_2

    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    goto :goto_0

    .line 19
    :cond_2
    const/4 p1, 0x0

    .line 20
    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->getLayerType()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eq v1, p1, :cond_3

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {v0, p1, v1}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 28
    .line 29
    .line 30
    :cond_3
    :goto_1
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


# virtual methods
.method public final X()Z
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->X()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->g1:Lcom/anagh/openliquid/internal/util/CustomIconView;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/view/View;->getAlpha()F

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const v1, 0x3c23d70a    # 0.01f

    .line 22
    .line 23
    .line 24
    cmpl-float v0, v0, v1

    .line 25
    .line 26
    if-lez v0, :cond_0

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    return v0

    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    return v0
    .line 32
    .line 33
.end method

.method public final cancelLongPress()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/widget/FrameLayout;->cancelLongPress()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->S0:LV1/l;

    .line 5
    .line 6
    invoke-virtual {v0}, LV1/l;->c()V

    .line 7
    .line 8
    .line 9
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
.end method

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->v1:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-super {p0, p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->draw(Landroid/graphics/Canvas;)V

    .line 7
    .line 8
    .line 9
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

.method public final drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->w1:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->h1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 6
    .line 7
    if-ne p2, v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/FrameLayout;->drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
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
.end method

.method public getBitmapIcon()Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->R0:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object v0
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
.end method

.method public getComponentName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->k1:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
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
.end method

.method public getCornerRadius()F
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getCornerRadiusFraction()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    cmpl-float v0, v0, v1

    .line 7
    .line 8
    if-ltz v0, :cond_0

    .line 9
    .line 10
    invoke-super {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getCornerRadius()F

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    return v0

    .line 15
    :cond_0
    iget v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->X0:F

    .line 16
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

.method public getDefaultGlassEnabled()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public getGlassHeight()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->g1:Lcom/anagh/openliquid/internal/util/CustomIconView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-lez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0

    .line 16
    :cond_0
    iget v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->W0:I

    .line 17
    .line 18
    return v0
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

.method public getGlassLeft()F
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->g1:Lcom/anagh/openliquid/internal/util/CustomIconView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-lez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-lez v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    int-to-float v0, v0

    .line 22
    return v0

    .line 23
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iget v1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->W0:I

    .line 28
    .line 29
    if-lez v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 37
    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    iget-object v0, v0, Lcom/anagh/openliquid/internal/Launcher;->mDeviceProfile:Lcom/anagh/openliquid/internal/b0;

    .line 41
    .line 42
    iget v0, v0, Lcom/anagh/openliquid/internal/b0;->N:I

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    move v0, v1

    .line 46
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    sub-int/2addr v0, v2

    .line 51
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    sub-int/2addr v0, v2

    .line 56
    const/4 v2, 0x0

    .line 57
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    int-to-float v2, v2

    .line 66
    sub-int/2addr v0, v1

    .line 67
    int-to-float v0, v0

    .line 68
    const/high16 v1, 0x3f000000    # 0.5f

    .line 69
    .line 70
    mul-float v0, v0, v1

    .line 71
    .line 72
    add-float/2addr v0, v2

    .line 73
    return v0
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

.method public getGlassTop()F
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->g1:Lcom/anagh/openliquid/internal/util/CustomIconView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-lez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-lez v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    int-to-float v0, v0

    .line 22
    return v0

    .line 23
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iget-object v1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 28
    .line 29
    iget v2, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->W0:I

    .line 30
    .line 31
    if-lez v0, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    if-eqz v1, :cond_2

    .line 39
    .line 40
    iget-object v0, v1, Lcom/anagh/openliquid/internal/Launcher;->mDeviceProfile:Lcom/anagh/openliquid/internal/b0;

    .line 41
    .line 42
    iget v0, v0, Lcom/anagh/openliquid/internal/b0;->O:I

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    move v0, v2

    .line 46
    :goto_0
    const/4 v3, 0x0

    .line 47
    iget-object v4, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->h1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 48
    .line 49
    if-eqz v4, :cond_5

    .line 50
    .line 51
    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    const/16 v6, 0x8

    .line 56
    .line 57
    if-eq v5, v6, :cond_5

    .line 58
    .line 59
    invoke-virtual {v4}, Landroid/view/View;->getMeasuredHeight()I

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    if-lez v5, :cond_3

    .line 64
    .line 65
    invoke-virtual {v4}, Landroid/view/View;->getMeasuredHeight()I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    goto :goto_1

    .line 70
    :cond_3
    if-eqz v1, :cond_4

    .line 71
    .line 72
    iget-object v1, v1, Lcom/anagh/openliquid/internal/Launcher;->mDeviceProfile:Lcom/anagh/openliquid/internal/b0;

    .line 73
    .line 74
    iget v3, v1, Lcom/anagh/openliquid/internal/b0;->I:I

    .line 75
    .line 76
    :cond_4
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    sub-int/2addr v0, v1

    .line 81
    sub-int/2addr v0, v3

    .line 82
    sub-int/2addr v0, v2

    .line 83
    int-to-float v0, v0

    .line 84
    return v0

    .line 85
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    sub-int/2addr v0, v1

    .line 90
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    sub-int/2addr v0, v1

    .line 95
    invoke-static {v3, v0}, Ljava/lang/Math;->max(II)I

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    int-to-float v1, v1

    .line 104
    sub-int/2addr v0, v2

    .line 105
    invoke-static {v3, v0}, Ljava/lang/Math;->max(II)I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    int-to-float v0, v0

    .line 110
    const/high16 v2, 0x3f000000    # 0.5f

    .line 111
    .line 112
    mul-float v0, v0, v2

    .line 113
    .line 114
    add-float/2addr v0, v1

    .line 115
    return v0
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
.end method

.method public getGlassWidth()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->g1:Lcom/anagh/openliquid/internal/util/CustomIconView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-lez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0

    .line 16
    :cond_0
    iget v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->W0:I

    .line 17
    .line 18
    return v0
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

.method public getIcon()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->Q0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object v0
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
.end method

.method public getIconSize()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->W0:I

    .line 2
    .line 3
    return v0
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
.end method

.method public getIconView()Lcom/anagh/openliquid/internal/util/CustomIconView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->g1:Lcom/anagh/openliquid/internal/util/CustomIconView;

    .line 2
    .line 3
    return-object v0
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
.end method

.method public getLocationIcon()[I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->m1:[I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BubbleTextView;->getLocationIconViewOnScreen()[I

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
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

.method public getLocationIconViewOnScreen()[I
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BubbleTextView;->getIconView()Lcom/anagh/openliquid/internal/util/CustomIconView;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1, v0}, Landroid/view/View;->getLocationOnScreen([I)V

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
.end method

.method public getName()Landroid/widget/TextView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->h1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 2
    .line 3
    return-object v0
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
.end method

.method public getPackageName()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->k1:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    const-string v2, "/"

    .line 7
    .line 8
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->k1:Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {v0}, Landroid/content/ComponentName;->unflattenFromString(Ljava/lang/String;)Landroid/content/ComponentName;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    return-object v0

    .line 27
    :cond_0
    return-object v1

    .line 28
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->k1:Ljava/lang/String;

    .line 29
    .line 30
    return-object v0

    .line 31
    :cond_2
    return-object v1
    .line 32
    .line 33
.end method

.method public getShortcutInfoList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/content/pm/ShortcutInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->u1:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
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
.end method

.method public k0(Lcom/anagh/openliquid/internal/c;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    iget-object v0, p1, Lcom/anagh/openliquid/internal/c;->E:Landroid/content/ComponentName;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->k1:Ljava/lang/String;

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 14
    .line 15
    iget-object v1, p1, Lcom/anagh/openliquid/internal/c;->C:Landroid/graphics/Bitmap;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->createIconDrawable(Landroid/graphics/Bitmap;)Lcom/anagh/openliquid/internal/FastBitmapDrawable;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/c;->c()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    sget-object v1, Lcom/anagh/openliquid/internal/u0;->r:Lcom/anagh/openliquid/internal/u0;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->i(Lcom/anagh/openliquid/internal/u0;)Z

    .line 30
    .line 31
    .line 32
    :cond_1
    iget v1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->W0:I

    .line 33
    .line 34
    invoke-virtual {p0, v0, v1}, Lcom/anagh/openliquid/internal/BubbleTextView;->r0(Landroid/graphics/drawable/Drawable;I)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p1, Lcom/anagh/openliquid/internal/i1;->y:Ljava/lang/CharSequence;

    .line 38
    .line 39
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/BubbleTextView;->setText(Ljava/lang/CharSequence;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p1, Lcom/anagh/openliquid/internal/i1;->z:Ljava/lang/CharSequence;

    .line 43
    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    invoke-virtual {p0, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setTag(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BubbleTextView;->x0()V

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

.method public final l0(Ls3/f;)V
    .locals 2

    .line 1
    iget-object v0, p1, Ls3/f;->D:Ljava/lang/String;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->k1:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 6
    .line 7
    iget-object v1, p1, Ls3/f;->B:Landroid/graphics/Bitmap;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->createIconDrawable(Landroid/graphics/Bitmap;)Lcom/anagh/openliquid/internal/FastBitmapDrawable;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget v1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->W0:I

    .line 14
    .line 15
    invoke-virtual {p0, v0, v1}, Lcom/anagh/openliquid/internal/BubbleTextView;->r0(Landroid/graphics/drawable/Drawable;I)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p1, Lcom/anagh/openliquid/internal/i1;->y:Ljava/lang/CharSequence;

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/BubbleTextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p1, Lcom/anagh/openliquid/internal/i1;->z:Ljava/lang/CharSequence;

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setTag(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BubbleTextView;->x0()V

    .line 34
    .line 35
    .line 36
    return-void
    .line 37
    .line 38
    .line 39
.end method

.method public final m0(Lcom/anagh/openliquid/internal/W2;Lcom/anagh/openliquid/internal/X0;Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_5

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/W2;->g()Landroid/content/ComponentName;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/W2;->g()Landroid/content/ComponentName;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->k1:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p1, Lcom/anagh/openliquid/internal/W2;->G:Landroid/graphics/Bitmap;

    .line 20
    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Lcom/anagh/openliquid/internal/W2;->i(Lcom/anagh/openliquid/internal/X0;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget-object p2, p1, Lcom/anagh/openliquid/internal/W2;->G:Landroid/graphics/Bitmap;

    .line 27
    .line 28
    iput-object p2, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->R0:Landroid/graphics/Bitmap;

    .line 29
    .line 30
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 31
    .line 32
    .line 33
    iget-object p2, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->R0:Landroid/graphics/Bitmap;

    .line 34
    .line 35
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 36
    .line 37
    .line 38
    iget-object p2, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 39
    .line 40
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->R0:Landroid/graphics/Bitmap;

    .line 41
    .line 42
    invoke-virtual {p2, v0}, Lcom/anagh/openliquid/internal/Launcher;->createIconDrawable(Landroid/graphics/Bitmap;)Lcom/anagh/openliquid/internal/FastBitmapDrawable;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/W2;->c()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    sget-object v0, Lcom/anagh/openliquid/internal/u0;->r:Lcom/anagh/openliquid/internal/u0;

    .line 53
    .line 54
    invoke-virtual {p2, v0}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->i(Lcom/anagh/openliquid/internal/u0;)Z

    .line 55
    .line 56
    .line 57
    :cond_2
    iget v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->W0:I

    .line 58
    .line 59
    invoke-virtual {p0, p2, v0}, Lcom/anagh/openliquid/internal/BubbleTextView;->r0(Landroid/graphics/drawable/Drawable;I)V

    .line 60
    .line 61
    .line 62
    iget-object p2, p1, Lcom/anagh/openliquid/internal/i1;->z:Ljava/lang/CharSequence;

    .line 63
    .line 64
    if-eqz p2, :cond_3

    .line 65
    .line 66
    invoke-virtual {p0, p2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 67
    .line 68
    .line 69
    :cond_3
    iget-object p2, p1, Lcom/anagh/openliquid/internal/i1;->y:Ljava/lang/CharSequence;

    .line 70
    .line 71
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/BubbleTextView;->setText(Ljava/lang/CharSequence;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/BubbleTextView;->setTag(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    if-nez p3, :cond_4

    .line 78
    .line 79
    const/4 p2, 0x3

    .line 80
    invoke-virtual {p1, p2}, Lcom/anagh/openliquid/internal/W2;->h(I)Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_5

    .line 85
    .line 86
    :cond_4
    invoke-virtual {p0, p3}, Lcom/anagh/openliquid/internal/BubbleTextView;->o0(Z)V

    .line 87
    .line 88
    .line 89
    :cond_5
    return-void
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
.end method

.method public final o0(Z)V
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v3

    .line 8
    instance-of v3, v3, Lcom/anagh/openliquid/internal/W2;

    .line 9
    .line 10
    if-eqz v3, :cond_7

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    check-cast v3, Lcom/anagh/openliquid/internal/W2;

    .line 17
    .line 18
    if-eqz v3, :cond_7

    .line 19
    .line 20
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/W2;->g()Landroid/content/ComponentName;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    if-eqz v4, :cond_0

    .line 25
    .line 26
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/W2;->g()Landroid/content/ComponentName;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {v4}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    iput-object v4, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->k1:Ljava/lang/String;

    .line 35
    .line 36
    :cond_0
    const/4 v4, 0x3

    .line 37
    invoke-virtual {v3, v4}, Lcom/anagh/openliquid/internal/W2;->h(I)Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-eqz v4, :cond_2

    .line 42
    .line 43
    const/4 v4, 0x4

    .line 44
    invoke-virtual {v3, v4}, Lcom/anagh/openliquid/internal/W2;->h(I)Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_1

    .line 49
    .line 50
    iget v4, v3, Lcom/anagh/openliquid/internal/W2;->J:I

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const/4 v4, 0x0

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    const/16 v4, 0x64

    .line 56
    .line 57
    :goto_0
    if-lez v4, :cond_3

    .line 58
    .line 59
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    iget-object v3, v3, Lcom/anagh/openliquid/internal/i1;->y:Ljava/lang/CharSequence;

    .line 64
    .line 65
    invoke-static {}, Ljava/text/NumberFormat;->getPercentInstance()Ljava/text/NumberFormat;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    int-to-double v7, v4

    .line 70
    const-wide v9, 0x3f847ae147ae147bL    # 0.01

    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    mul-double v7, v7, v9

    .line 76
    .line 77
    invoke-virtual {v6, v7, v8}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    new-array v7, v1, [Ljava/lang/Object;

    .line 82
    .line 83
    aput-object v3, v7, v2

    .line 84
    .line 85
    aput-object v6, v7, v0

    .line 86
    .line 87
    const v0, 0x7f120045

    .line 88
    .line 89
    .line 90
    invoke-virtual {v5, v0, v7}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    goto :goto_1

    .line 95
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    iget-object v3, v3, Lcom/anagh/openliquid/internal/i1;->y:Ljava/lang/CharSequence;

    .line 100
    .line 101
    new-array v0, v0, [Ljava/lang/Object;

    .line 102
    .line 103
    aput-object v3, v0, v2

    .line 104
    .line 105
    const v2, 0x7f12004b

    .line 106
    .line 107
    .line 108
    invoke-virtual {v5, v2, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    :goto_1
    invoke-virtual {p0, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 113
    .line 114
    .line 115
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->Q0:Landroid/graphics/drawable/Drawable;

    .line 116
    .line 117
    if-eqz v0, :cond_7

    .line 118
    .line 119
    instance-of v2, v0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;

    .line 120
    .line 121
    if-eqz v2, :cond_4

    .line 122
    .line 123
    check-cast v0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_4
    new-instance v0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;

    .line 127
    .line 128
    iget-object v2, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->Q0:Landroid/graphics/drawable/Drawable;

    .line 129
    .line 130
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/BubbleTextView;->getPreloaderTheme()Landroid/content/res/Resources$Theme;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    invoke-direct {v0, v2, v3}, Lcom/anagh/openliquid/internal/PreloadIconDrawable;-><init>(Landroid/graphics/drawable/Drawable;Landroid/content/res/Resources$Theme;)V

    .line 135
    .line 136
    .line 137
    iget v2, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->W0:I

    .line 138
    .line 139
    invoke-virtual {p0, v0, v2}, Lcom/anagh/openliquid/internal/BubbleTextView;->r0(Landroid/graphics/drawable/Drawable;I)V

    .line 140
    .line 141
    .line 142
    :goto_2
    invoke-virtual {v0, v4}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 143
    .line 144
    .line 145
    if-eqz p1, :cond_7

    .line 146
    .line 147
    iget p1, v0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->i:F

    .line 148
    .line 149
    const/high16 v2, -0x40800000    # -1.0f

    .line 150
    .line 151
    cmpl-float p1, p1, v2

    .line 152
    .line 153
    if-lez p1, :cond_5

    .line 154
    .line 155
    goto :goto_3

    .line 156
    :cond_5
    iget-object p1, v0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->j:Landroid/animation/ObjectAnimator;

    .line 157
    .line 158
    if-eqz p1, :cond_6

    .line 159
    .line 160
    invoke-virtual {p1}, Landroid/animation/Animator;->cancel()V

    .line 161
    .line 162
    .line 163
    :cond_6
    const/4 p1, 0x0

    .line 164
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->setAnimationProgress(F)V

    .line 165
    .line 166
    .line 167
    new-array p1, v1, [F

    .line 168
    .line 169
    fill-array-data p1, :array_0

    .line 170
    .line 171
    .line 172
    const-string v1, "animationProgress"

    .line 173
    .line 174
    invoke-static {v0, v1, p1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    iput-object p1, v0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->j:Landroid/animation/ObjectAnimator;

    .line 179
    .line 180
    invoke-virtual {p1}, Landroid/animation/ObjectAnimator;->start()V

    .line 181
    .line 182
    .line 183
    :cond_7
    :goto_3
    return-void

    .line 184
    nop

    .line 185
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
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
    .locals 2

    .line 1
    :try_start_0
    invoke-super {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->onAttachedToWindow()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    goto :goto_0

    .line 5
    :catchall_0
    nop

    .line 6
    :goto_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->Q0:Landroid/graphics/drawable/Drawable;

    .line 7
    .line 8
    instance-of v1, v0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    check-cast v0, Lcom/anagh/openliquid/internal/PreloadIconDrawable;

    .line 13
    .line 14
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/BubbleTextView;->getPreloaderTheme()Landroid/content/res/Resources$Theme;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/PreloadIconDrawable;->a(Landroid/content/res/Resources$Theme;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    int-to-float v0, v0

    .line 34
    iput v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->U0:F

    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/BubbleTextView;->t0(Z)V

    .line 38
    .line 39
    .line 40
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
.end method

.method public onDetachedFromWindow()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->s1:Lcom/anagh/openliquid/internal/d;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->o1:Landroid/animation/ObjectAnimator;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->o1:Landroid/animation/ObjectAnimator;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->p1:Landroid/animation/ObjectAnimator;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->p1:Landroid/animation/ObjectAnimator;

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 34
    .line 35
    .line 36
    :cond_1
    const/4 v0, 0x0

    .line 37
    invoke-direct {p0, v0}, Lcom/anagh/openliquid/internal/BubbleTextView;->setIconNameHardwareLayer(Z)V

    .line 38
    .line 39
    .line 40
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->n1:Z

    .line 41
    .line 42
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->Q0:Landroid/graphics/drawable/Drawable;

    .line 43
    .line 44
    instance-of v1, v0, Lw3/p;

    .line 45
    .line 46
    iget-object v2, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 47
    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    check-cast v0, Lw3/p;

    .line 51
    .line 52
    invoke-virtual {v2, v0}, Lcom/anagh/openliquid/internal/Launcher;->removeOnTinyDBChangeListener(Lw3/X;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    instance-of v1, v0, Lw3/n;

    .line 57
    .line 58
    if-eqz v1, :cond_3

    .line 59
    .line 60
    check-cast v0, Lw3/n;

    .line 61
    .line 62
    invoke-virtual {v2, v0}, Lcom/anagh/openliquid/internal/Launcher;->removeOnTinyDBChangeListener(Lw3/X;)V

    .line 63
    .line 64
    .line 65
    :cond_3
    :goto_0
    :try_start_0
    invoke-super {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->onDetachedFromWindow()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    .line 67
    .line 68
    :catchall_0
    return-void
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

.method public final onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->b1:Z

    .line 3
    .line 4
    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onKeyUp(ILandroid/view/KeyEvent;)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    const/4 p2, 0x0

    .line 9
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->b1:Z

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BubbleTextView;->w0()V

    .line 12
    .line 13
    .line 14
    return p1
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

.method public final onLayout(ZIIII)V
    .locals 10

    .line 1
    sub-int/2addr p4, p2

    .line 2
    sub-int/2addr p5, p3

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 12
    .line 13
    .line 14
    move-result p3

    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    sub-int v1, p4, p1

    .line 20
    .line 21
    sub-int/2addr v1, p2

    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    sub-int v3, p5, p3

    .line 28
    .line 29
    sub-int/2addr v3, v0

    .line 30
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    iget-object v4, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->g1:Lcom/anagh/openliquid/internal/util/CustomIconView;

    .line 35
    .line 36
    invoke-virtual {v4}, Landroid/view/View;->getMeasuredWidth()I

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    iget v6, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->W0:I

    .line 41
    .line 42
    if-lez v5, :cond_0

    .line 43
    .line 44
    invoke-virtual {v4}, Landroid/view/View;->getMeasuredWidth()I

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    move v5, v6

    .line 50
    :goto_0
    invoke-virtual {v4}, Landroid/view/View;->getMeasuredHeight()I

    .line 51
    .line 52
    .line 53
    move-result v7

    .line 54
    if-lez v7, :cond_1

    .line 55
    .line 56
    invoke-virtual {v4}, Landroid/view/View;->getMeasuredHeight()I

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    :cond_1
    sub-int/2addr v1, v5

    .line 61
    div-int/lit8 v1, v1, 0x2

    .line 62
    .line 63
    add-int/2addr v1, p1

    .line 64
    iget-object v7, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->h1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 65
    .line 66
    invoke-virtual {v7}, Landroid/view/View;->getVisibility()I

    .line 67
    .line 68
    .line 69
    move-result v8

    .line 70
    const/16 v9, 0x8

    .line 71
    .line 72
    if-eq v8, v9, :cond_2

    .line 73
    .line 74
    invoke-virtual {v7}, Landroid/view/View;->getMeasuredHeight()I

    .line 75
    .line 76
    .line 77
    move-result p3

    .line 78
    sub-int/2addr p5, v0

    .line 79
    sub-int p3, p5, p3

    .line 80
    .line 81
    sub-int/2addr p4, p2

    .line 82
    invoke-virtual {v7, p1, p3, p4, p5}, Landroid/view/View;->layout(IIII)V

    .line 83
    .line 84
    .line 85
    sub-int/2addr p3, v6

    .line 86
    goto :goto_1

    .line 87
    :cond_2
    sub-int/2addr v3, v6

    .line 88
    div-int/lit8 v3, v3, 0x2

    .line 89
    .line 90
    add-int/2addr p3, v3

    .line 91
    :goto_1
    add-int/2addr v5, v1

    .line 92
    add-int/2addr v6, p3

    .line 93
    invoke-virtual {v4, v1, p3, v5, v6}, Landroid/view/View;->layout(IIII)V

    .line 94
    .line 95
    .line 96
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 97
    .line 98
    if-eqz p1, :cond_3

    .line 99
    .line 100
    iget-boolean p2, p1, Lcom/anagh/openliquid/internal/Launcher;->isRTL:Z

    .line 101
    .line 102
    if-eqz p2, :cond_3

    .line 103
    .line 104
    const/4 p2, 0x1

    .line 105
    goto :goto_2

    .line 106
    :cond_3
    const/4 p2, 0x0

    .line 107
    :goto_2
    if-eqz p1, :cond_4

    .line 108
    .line 109
    iget-object p1, p1, Lcom/anagh/openliquid/internal/Launcher;->mDeviceProfile:Lcom/anagh/openliquid/internal/b0;

    .line 110
    .line 111
    goto :goto_3

    .line 112
    :cond_4
    const/4 p1, 0x0

    .line 113
    :goto_3
    iget-object p4, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->i1:Lcom/anagh/openliquid/internal/util/DeleteCircleView;

    .line 114
    .line 115
    invoke-virtual {p4}, Landroid/view/View;->getVisibility()I

    .line 116
    .line 117
    .line 118
    move-result p5

    .line 119
    if-eq p5, v9, :cond_6

    .line 120
    .line 121
    invoke-virtual {p4}, Landroid/view/View;->getMeasuredWidth()I

    .line 122
    .line 123
    .line 124
    move-result p5

    .line 125
    invoke-virtual {p4}, Landroid/view/View;->getMeasuredHeight()I

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-eqz p2, :cond_5

    .line 130
    .line 131
    sub-int v3, v5, p5

    .line 132
    .line 133
    goto :goto_4

    .line 134
    :cond_5
    move v3, v1

    .line 135
    :goto_4
    add-int/2addr p5, v3

    .line 136
    add-int/2addr v0, p3

    .line 137
    invoke-virtual {p4, v3, p3, p5, v0}, Landroid/view/View;->layout(IIII)V

    .line 138
    .line 139
    .line 140
    :cond_6
    iget-object p5, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->j1:Lcom/anagh/openliquid/internal/util/BadgeTextView;

    .line 141
    .line 142
    invoke-virtual {p5}, Landroid/view/View;->getVisibility()I

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    if-eq v0, v9, :cond_a

    .line 147
    .line 148
    invoke-virtual {p5}, Landroid/view/View;->getMeasuredWidth()I

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    invoke-virtual {p5}, Landroid/view/View;->getMeasuredHeight()I

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    if-eqz p1, :cond_7

    .line 157
    .line 158
    iget v4, p1, Lcom/anagh/openliquid/internal/b0;->B:I

    .line 159
    .line 160
    goto :goto_5

    .line 161
    :cond_7
    iget v4, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->Y0:I

    .line 162
    .line 163
    :goto_5
    if-eqz p1, :cond_8

    .line 164
    .line 165
    iget v6, p1, Lcom/anagh/openliquid/internal/b0;->C:I

    .line 166
    .line 167
    goto :goto_6

    .line 168
    :cond_8
    const/4 v6, 0x0

    .line 169
    :goto_6
    const/high16 v8, 0x3f000000    # 0.5f

    .line 170
    .line 171
    if-eqz p2, :cond_9

    .line 172
    .line 173
    sub-int/2addr v1, v6

    .line 174
    int-to-float v1, v1

    .line 175
    int-to-float v5, v4

    .line 176
    mul-float v5, v5, v8

    .line 177
    .line 178
    add-float/2addr v5, v1

    .line 179
    goto :goto_7

    .line 180
    :cond_9
    add-int/2addr v5, v6

    .line 181
    int-to-float v1, v5

    .line 182
    int-to-float v5, v4

    .line 183
    mul-float v5, v5, v8

    .line 184
    .line 185
    sub-float v5, v1, v5

    .line 186
    .line 187
    :goto_7
    sub-int/2addr p3, v6

    .line 188
    int-to-float p3, p3

    .line 189
    int-to-float v1, v4

    .line 190
    mul-float v1, v1, v8

    .line 191
    .line 192
    add-float/2addr v1, p3

    .line 193
    int-to-float p3, v0

    .line 194
    mul-float p3, p3, v8

    .line 195
    .line 196
    sub-float/2addr v5, p3

    .line 197
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 198
    .line 199
    .line 200
    move-result p3

    .line 201
    int-to-float v4, v3

    .line 202
    mul-float v4, v4, v8

    .line 203
    .line 204
    sub-float/2addr v1, v4

    .line 205
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 206
    .line 207
    .line 208
    move-result v1

    .line 209
    add-int/2addr v0, p3

    .line 210
    add-int/2addr v3, v1

    .line 211
    invoke-virtual {p5, p3, v1, v0, v3}, Landroid/view/View;->layout(IIII)V

    .line 212
    .line 213
    .line 214
    :cond_a
    invoke-virtual {v7}, Landroid/view/View;->getMeasuredHeight()I

    .line 215
    .line 216
    .line 217
    move-result p3

    .line 218
    if-eqz p1, :cond_d

    .line 219
    .line 220
    if-lez p3, :cond_b

    .line 221
    .line 222
    iput p3, p1, Lcom/anagh/openliquid/internal/b0;->I:I

    .line 223
    .line 224
    iget p5, p1, Lcom/anagh/openliquid/internal/b0;->O:I

    .line 225
    .line 226
    iget v0, p1, Lcom/anagh/openliquid/internal/b0;->M:I

    .line 227
    .line 228
    sub-int/2addr p5, v0

    .line 229
    invoke-static {v2, p3}, Ljava/lang/Math;->max(II)I

    .line 230
    .line 231
    .line 232
    move-result p3

    .line 233
    sub-int/2addr p5, p3

    .line 234
    invoke-static {v2, p5}, Ljava/lang/Math;->max(II)I

    .line 235
    .line 236
    .line 237
    move-result p3

    .line 238
    iget p5, p1, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 239
    .line 240
    mul-int/lit8 p5, p5, 0x2

    .line 241
    .line 242
    sub-int/2addr p5, p3

    .line 243
    invoke-static {v2, p5}, Ljava/lang/Math;->max(II)I

    .line 244
    .line 245
    .line 246
    move-result p3

    .line 247
    iput p3, p1, Lcom/anagh/openliquid/internal/b0;->P:I

    .line 248
    .line 249
    :cond_b
    iget p1, p1, Lcom/anagh/openliquid/internal/b0;->C:I

    .line 250
    .line 251
    neg-int p1, p1

    .line 252
    if-eqz p2, :cond_c

    .line 253
    .line 254
    neg-int p2, p1

    .line 255
    int-to-float p2, p2

    .line 256
    goto :goto_8

    .line 257
    :cond_c
    int-to-float p2, p1

    .line 258
    :goto_8
    invoke-virtual {p4, p2}, Landroid/view/View;->setTranslationX(F)V

    .line 259
    .line 260
    .line 261
    int-to-float p1, p1

    .line 262
    invoke-virtual {p4, p1}, Landroid/view/View;->setTranslationY(F)V

    .line 263
    .line 264
    .line 265
    :cond_d
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 266
    .line 267
    .line 268
    move-result p1

    .line 269
    if-eqz p1, :cond_e

    .line 270
    .line 271
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 272
    .line 273
    .line 274
    :cond_e
    return-void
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
    .locals 14

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    iget v4, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->W0:I

    .line 18
    .line 19
    const/high16 v5, 0x40000000    # 2.0f

    .line 20
    .line 21
    invoke-static {v4, v5}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 22
    .line 23
    .line 24
    move-result v6

    .line 25
    iget-object v7, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->g1:Lcom/anagh/openliquid/internal/util/CustomIconView;

    .line 26
    .line 27
    invoke-virtual {v7, v6, v6}, Landroid/view/View;->measure(II)V

    .line 28
    .line 29
    .line 30
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 35
    .line 36
    .line 37
    move-result v7

    .line 38
    iget-object v8, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->h1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 39
    .line 40
    invoke-virtual {v8}, Landroid/view/View;->getVisibility()I

    .line 41
    .line 42
    .line 43
    move-result v9

    .line 44
    const/4 v10, 0x1

    .line 45
    const/4 v11, 0x0

    .line 46
    const/16 v12, 0x8

    .line 47
    .line 48
    if-eq v9, v12, :cond_0

    .line 49
    .line 50
    const/4 v9, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const/4 v9, 0x0

    .line 53
    :goto_0
    if-ne v6, v5, :cond_1

    .line 54
    .line 55
    sub-int p1, v7, v0

    .line 56
    .line 57
    sub-int/2addr p1, v1

    .line 58
    invoke-static {v11, p1}, Ljava/lang/Math;->max(II)I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-eqz v9, :cond_5

    .line 63
    .line 64
    invoke-static {p1, v5}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    invoke-static {v11, v11}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    invoke-virtual {v8, p1, v0}, Landroid/view/View;->measure(II)V

    .line 73
    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_1
    if-eqz v9, :cond_4

    .line 77
    .line 78
    const/high16 v13, -0x80000000

    .line 79
    .line 80
    if-ne v6, v13, :cond_2

    .line 81
    .line 82
    sub-int/2addr v7, v0

    .line 83
    sub-int/2addr v7, v1

    .line 84
    invoke-static {v11, v7}, Ljava/lang/Math;->max(II)I

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    goto :goto_1

    .line 89
    :cond_2
    const/4 v7, 0x0

    .line 90
    :goto_1
    if-ne v6, v13, :cond_3

    .line 91
    .line 92
    invoke-static {v7, v13}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 93
    .line 94
    .line 95
    move-result v6

    .line 96
    goto :goto_2

    .line 97
    :cond_3
    invoke-static {v11, v11}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    :goto_2
    invoke-static {v11, v11}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 102
    .line 103
    .line 104
    move-result v7

    .line 105
    invoke-virtual {v8, v6, v7}, Landroid/view/View;->measure(II)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v8}, Landroid/view/View;->getMeasuredWidth()I

    .line 109
    .line 110
    .line 111
    move-result v6

    .line 112
    goto :goto_3

    .line 113
    :cond_4
    const/4 v6, 0x0

    .line 114
    :goto_3
    invoke-static {v4, v6}, Ljava/lang/Math;->max(II)I

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    add-int/2addr v6, v0

    .line 119
    add-int/2addr v6, v1

    .line 120
    invoke-static {v6, p1}, Landroid/view/View;->resolveSize(II)I

    .line 121
    .line 122
    .line 123
    move-result v7

    .line 124
    sub-int p1, v7, v0

    .line 125
    .line 126
    sub-int/2addr p1, v1

    .line 127
    invoke-static {v11, p1}, Ljava/lang/Math;->max(II)I

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    if-eqz v9, :cond_5

    .line 132
    .line 133
    invoke-virtual {v8}, Landroid/view/View;->getMeasuredWidth()I

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-eq v0, p1, :cond_5

    .line 138
    .line 139
    invoke-static {p1, v5}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    invoke-static {v11, v11}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    invoke-virtual {v8, p1, v0}, Landroid/view/View;->measure(II)V

    .line 148
    .line 149
    .line 150
    :cond_5
    :goto_4
    if-eqz v9, :cond_6

    .line 151
    .line 152
    invoke-virtual {v8}, Landroid/view/View;->getMeasuredHeight()I

    .line 153
    .line 154
    .line 155
    move-result v11

    .line 156
    :cond_6
    add-int/2addr v2, v3

    .line 157
    add-int/2addr v2, v4

    .line 158
    add-int/2addr v2, v11

    .line 159
    move/from16 p1, p2

    .line 160
    .line 161
    invoke-static {v2, p1}, Landroid/view/View;->resolveSize(II)I

    .line 162
    .line 163
    .line 164
    move-result p1

    .line 165
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->i1:Lcom/anagh/openliquid/internal/util/DeleteCircleView;

    .line 166
    .line 167
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    iget-object v2, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 172
    .line 173
    if-eq v1, v12, :cond_7

    .line 174
    .line 175
    iget-object v1, v2, Lcom/anagh/openliquid/internal/Launcher;->mDeviceProfile:Lcom/anagh/openliquid/internal/b0;

    .line 176
    .line 177
    iget v1, v1, Lcom/anagh/openliquid/internal/b0;->B:I

    .line 178
    .line 179
    invoke-static {v1, v5}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 180
    .line 181
    .line 182
    move-result v1

    .line 183
    invoke-virtual {v0, v1, v1}, Landroid/view/View;->measure(II)V

    .line 184
    .line 185
    .line 186
    :cond_7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->j1:Lcom/anagh/openliquid/internal/util/BadgeTextView;

    .line 187
    .line 188
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    if-eq v1, v12, :cond_9

    .line 193
    .line 194
    if-eqz v2, :cond_8

    .line 195
    .line 196
    iget-object v1, v2, Lcom/anagh/openliquid/internal/Launcher;->mDeviceProfile:Lcom/anagh/openliquid/internal/b0;

    .line 197
    .line 198
    if-eqz v1, :cond_8

    .line 199
    .line 200
    iget v1, v1, Lcom/anagh/openliquid/internal/b0;->B:I

    .line 201
    .line 202
    int-to-float v1, v1

    .line 203
    const v2, 0x3f666666    # 0.9f

    .line 204
    .line 205
    .line 206
    invoke-static {v10, v1, v2}, Lcom/google/android/gms/internal/ads/Up;->d(IFF)I

    .line 207
    .line 208
    .line 209
    move-result v1

    .line 210
    goto :goto_5

    .line 211
    :cond_8
    iget v1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->Y0:I

    .line 212
    .line 213
    :goto_5
    invoke-static {v1, v5}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 214
    .line 215
    .line 216
    move-result v1

    .line 217
    invoke-virtual {v0, v1, v1}, Landroid/view/View;->measure(II)V

    .line 218
    .line 219
    .line 220
    :cond_9
    invoke-virtual {p0, v7, p1}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 221
    .line 222
    .line 223
    return-void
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

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 8

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->T0:Lcom/anagh/openliquid/internal/Z2;

    .line 6
    .line 7
    invoke-virtual {v1, p1}, Lcom/anagh/openliquid/internal/Z2;->a(Landroid/view/MotionEvent;)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x1

    .line 12
    iget-object v4, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->S0:LV1/l;

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {v4}, LV1/l;->c()V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const/4 v5, 0x0

    .line 25
    iget-object v6, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 26
    .line 27
    iget-object v7, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->s1:Lcom/anagh/openliquid/internal/d;

    .line 28
    .line 29
    if-eqz v2, :cond_3

    .line 30
    .line 31
    if-eq v2, v3, :cond_2

    .line 32
    .line 33
    const/4 v1, 0x2

    .line 34
    if-eq v2, v1, :cond_1

    .line 35
    .line 36
    const/4 v1, 0x3

    .line 37
    if-eq v2, v1, :cond_2

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    iget v2, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->U0:F

    .line 49
    .line 50
    invoke-static {p0, v1, p1, v2}, Lcom/anagh/openliquid/internal/f3;->C(Landroid/view/ViewGroup;FFF)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-nez p1, :cond_6

    .line 55
    .line 56
    invoke-virtual {p0, v7}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4}, LV1/l;->c()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/Launcher;->isOpeningFloatingMenu()Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-nez p1, :cond_6

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BubbleTextView;->p0()V

    .line 69
    .line 70
    .line 71
    return v0

    .line 72
    :cond_2
    invoke-virtual {p0, v7}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0, v5}, Lcom/anagh/openliquid/internal/BubbleTextView;->setStayPressed(Z)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v6, p0, p1}, Lcom/anagh/openliquid/internal/Launcher;->onTouchIcon(Lcom/anagh/openliquid/internal/BubbleTextView;Landroid/view/MotionEvent;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v4}, LV1/l;->c()V

    .line 82
    .line 83
    .line 84
    return v0

    .line 85
    :cond_3
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->b1:Z

    .line 86
    .line 87
    if-nez p1, :cond_4

    .line 88
    .line 89
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->a1:Z

    .line 90
    .line 91
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BubbleTextView;->w0()V

    .line 92
    .line 93
    .line 94
    :cond_4
    iget-boolean p1, v1, Lcom/anagh/openliquid/internal/Z2;->a:Z

    .line 95
    .line 96
    if-nez p1, :cond_5

    .line 97
    .line 98
    invoke-virtual {v4}, LV1/l;->e()V

    .line 99
    .line 100
    .line 101
    :cond_5
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/Launcher;->isShaking()Z

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    if-nez p1, :cond_6

    .line 106
    .line 107
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/Launcher;->isWidgetsViewVisible()Z

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    if-nez p1, :cond_6

    .line 112
    .line 113
    invoke-virtual {p0, v7}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 114
    .line 115
    .line 116
    iput-boolean v5, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->n1:Z

    .line 117
    .line 118
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BubbleTextView;->getLocationIconViewOnScreen()[I

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    iput-object p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->m1:[I

    .line 123
    .line 124
    invoke-static {}, Landroid/view/ViewConfiguration;->getTapTimeout()I

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    add-int/lit16 p1, p1, 0xc8

    .line 129
    .line 130
    int-to-long v1, p1

    .line 131
    invoke-virtual {p0, v7, v1, v2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 132
    .line 133
    .line 134
    :cond_6
    :goto_0
    return v0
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

.method public final p0()V
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    iget-object v2, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->r1:Landroid/animation/PropertyValuesHolder;

    .line 4
    .line 5
    iget-object v3, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->q1:Landroid/animation/PropertyValuesHolder;

    .line 6
    .line 7
    iget-object v4, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->p1:Landroid/animation/ObjectAnimator;

    .line 8
    .line 9
    const/4 v5, 0x0

    .line 10
    iget-object v6, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->s1:Lcom/anagh/openliquid/internal/d;

    .line 11
    .line 12
    invoke-virtual {p0, v6}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 13
    .line 14
    .line 15
    iget-object v6, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->o1:Landroid/animation/ObjectAnimator;

    .line 16
    .line 17
    if-eqz v6, :cond_0

    .line 18
    .line 19
    invoke-virtual {v6}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 20
    .line 21
    .line 22
    move-result v7

    .line 23
    if-eqz v7, :cond_0

    .line 24
    .line 25
    invoke-virtual {v6}, Landroid/animation/ValueAnimator;->cancel()V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-boolean v6, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->n1:Z

    .line 29
    .line 30
    iput-boolean v5, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->n1:Z

    .line 31
    .line 32
    invoke-virtual {p0}, Landroid/view/View;->getScaleX()F

    .line 33
    .line 34
    .line 35
    move-result v7

    .line 36
    invoke-virtual {p0}, Landroid/view/View;->getScaleY()F

    .line 37
    .line 38
    .line 39
    move-result v8

    .line 40
    const/high16 v9, 0x3f800000    # 1.0f

    .line 41
    .line 42
    sub-float v10, v7, v9

    .line 43
    .line 44
    invoke-static {v10}, Ljava/lang/Math;->abs(F)F

    .line 45
    .line 46
    .line 47
    move-result v10

    .line 48
    const v11, 0x3a83126f    # 0.001f

    .line 49
    .line 50
    .line 51
    cmpg-float v10, v10, v11

    .line 52
    .line 53
    if-gez v10, :cond_2

    .line 54
    .line 55
    sub-float v10, v8, v9

    .line 56
    .line 57
    invoke-static {v10}, Ljava/lang/Math;->abs(F)F

    .line 58
    .line 59
    .line 60
    move-result v10

    .line 61
    cmpg-float v10, v10, v11

    .line 62
    .line 63
    if-gez v10, :cond_2

    .line 64
    .line 65
    if-eqz v6, :cond_1

    .line 66
    .line 67
    invoke-virtual {p0, v9}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v9}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 71
    .line 72
    .line 73
    :cond_1
    return-void

    .line 74
    :cond_2
    if-eqz v4, :cond_4

    .line 75
    .line 76
    if-eqz v3, :cond_4

    .line 77
    .line 78
    if-eqz v2, :cond_4

    .line 79
    .line 80
    invoke-virtual {v4}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    if-eqz v6, :cond_3

    .line 85
    .line 86
    invoke-virtual {v4}, Landroid/animation/ValueAnimator;->cancel()V

    .line 87
    .line 88
    .line 89
    :cond_3
    new-array v6, v1, [F

    .line 90
    .line 91
    aput v7, v6, v5

    .line 92
    .line 93
    aput v9, v6, v0

    .line 94
    .line 95
    invoke-virtual {v3, v6}, Landroid/animation/PropertyValuesHolder;->setFloatValues([F)V

    .line 96
    .line 97
    .line 98
    new-array v1, v1, [F

    .line 99
    .line 100
    aput v8, v1, v5

    .line 101
    .line 102
    aput v9, v1, v0

    .line 103
    .line 104
    invoke-virtual {v2, v1}, Landroid/animation/PropertyValuesHolder;->setFloatValues([F)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v4}, Landroid/animation/ValueAnimator;->start()V

    .line 108
    .line 109
    .line 110
    return-void

    .line 111
    :cond_4
    invoke-virtual {p0, v9}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0, v9}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 115
    .line 116
    .line 117
    return-void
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
.end method

.method public q0()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/BubbleTextView;->t0(Z)V

    .line 3
    .line 4
    .line 5
    return-void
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
.end method

.method public final r0(Landroid/graphics/drawable/Drawable;I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->g1:Lcom/anagh/openliquid/internal/util/CustomIconView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->Q0:Landroid/graphics/drawable/Drawable;

    .line 7
    .line 8
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->k1:Ljava/lang/String;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    const-string v1, "clock"

    .line 13
    .line 14
    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->k1:Ljava/lang/String;

    .line 21
    .line 22
    const-string v1, "ch.bitspin.timely"

    .line 23
    .line 24
    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-nez p1, :cond_0

    .line 29
    .line 30
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->k1:Ljava/lang/String;

    .line 31
    .line 32
    const-string v1, "organizer"

    .line 33
    .line 34
    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_1

    .line 39
    .line 40
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->k1:Ljava/lang/String;

    .line 41
    .line 42
    const-string v1, "microsoft"

    .line 43
    .line 44
    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-nez p1, :cond_1

    .line 49
    .line 50
    :cond_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->k1:Ljava/lang/String;

    .line 51
    .line 52
    const-string v1, "wearable"

    .line 53
    .line 54
    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-nez p1, :cond_1

    .line 59
    .line 60
    const/4 p1, 0x1

    .line 61
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/util/CustomIconView;->setClockView(Z)V

    .line 62
    .line 63
    .line 64
    new-instance p1, Lw3/p;

    .line 65
    .line 66
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    int-to-float v2, p2

    .line 71
    invoke-direct {p1, v1, v2, v2}, Lw3/p;-><init>(Landroid/content/Context;FF)V

    .line 72
    .line 73
    .line 74
    iput-object p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->Q0:Landroid/graphics/drawable/Drawable;

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->k1:Ljava/lang/String;

    .line 78
    .line 79
    if-eqz p1, :cond_2

    .line 80
    .line 81
    const-string v1, "calendar"

    .line 82
    .line 83
    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_2

    .line 88
    .line 89
    new-instance p1, Lw3/n;

    .line 90
    .line 91
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    int-to-float v2, p2

    .line 96
    invoke-direct {p1, v1, v2, v2}, Lw3/n;-><init>(Landroid/content/Context;FF)V

    .line 97
    .line 98
    .line 99
    iput-object p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->Q0:Landroid/graphics/drawable/Drawable;

    .line 100
    .line 101
    :cond_2
    :goto_0
    const/4 p1, -0x1

    .line 102
    const/4 v1, 0x0

    .line 103
    if-eq p2, p1, :cond_3

    .line 104
    .line 105
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->Q0:Landroid/graphics/drawable/Drawable;

    .line 106
    .line 107
    if-eqz p1, :cond_3

    .line 108
    .line 109
    invoke-virtual {p1, v1, v1, p2, p2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 110
    .line 111
    .line 112
    :cond_3
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->Q0:Landroid/graphics/drawable/Drawable;

    .line 113
    .line 114
    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/AppCompatImageView;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/BubbleTextView;->t0(Z)V

    .line 118
    .line 119
    .line 120
    return-void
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

.method public final requestLayout()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->c1:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Landroid/widget/FrameLayout;->requestLayout()V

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

.method public final s0()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/anagh/openliquid/internal/c;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    move-object v1, v0

    .line 10
    check-cast v1, Lcom/anagh/openliquid/internal/c;

    .line 11
    .line 12
    iget-object v2, v1, Lcom/anagh/openliquid/internal/c;->E:Landroid/content/ComponentName;

    .line 13
    .line 14
    iget v1, v1, Lcom/anagh/openliquid/internal/c;->G:I

    .line 15
    .line 16
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-static {v2, v1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    instance-of v1, v0, Lcom/anagh/openliquid/internal/W2;

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    move-object v1, v0

    .line 30
    check-cast v1, Lcom/anagh/openliquid/internal/W2;

    .line 31
    .line 32
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/W2;->g()Landroid/content/ComponentName;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    iget v3, v1, Lcom/anagh/openliquid/internal/i1;->l:I

    .line 37
    .line 38
    if-nez v3, :cond_1

    .line 39
    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    iget v1, v1, Lcom/anagh/openliquid/internal/W2;->K:I

    .line 43
    .line 44
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-static {v2, v1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const/4 v1, 0x0

    .line 54
    :goto_0
    const/4 v2, 0x0

    .line 55
    iget-object v3, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->i1:Lcom/anagh/openliquid/internal/util/DeleteCircleView;

    .line 56
    .line 57
    const/4 v4, 0x1

    .line 58
    if-nez v1, :cond_2

    .line 59
    .line 60
    instance-of v5, v0, Lcom/anagh/openliquid/internal/W2;

    .line 61
    .line 62
    if-eqz v5, :cond_2

    .line 63
    .line 64
    check-cast v0, Lcom/anagh/openliquid/internal/W2;

    .line 65
    .line 66
    iget v0, v0, Lcom/anagh/openliquid/internal/i1;->l:I

    .line 67
    .line 68
    if-ne v0, v4, :cond_3

    .line 69
    .line 70
    invoke-virtual {v3, v2, v4}, Lcom/anagh/openliquid/internal/util/DeleteCircleView;->b(IZ)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_2
    if-eqz v1, :cond_3

    .line 75
    .line 76
    invoke-virtual {v3, v2, v4}, Lcom/anagh/openliquid/internal/util/DeleteCircleView;->b(IZ)V

    .line 77
    .line 78
    .line 79
    :cond_3
    return-void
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

.method public setGlassEligibleSurface(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->d1:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->d1:Z

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/BubbleTextView;->t0(Z)V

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

.method public setLongPressTimeout(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->S0:LV1/l;

    .line 2
    .line 3
    iput p1, v0, LV1/l;->c:I

    .line 4
    .line 5
    return-void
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

.method public setStayPressed(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->a1:Z

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BubbleTextView;->w0()V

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

.method public setSuppressDrawForCapture(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->v1:Z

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

.method public setSuppressNameDraw(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->w1:Z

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

.method public setTag(Ljava/lang/Object;)V
    .locals 5

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    move-object v0, p1

    .line 4
    check-cast v0, Lcom/anagh/openliquid/internal/i1;

    .line 5
    .line 6
    sget-object v1, Lcom/anagh/openliquid/internal/LauncherModel;->A:Landroid/os/HandlerThread;

    .line 7
    .line 8
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    new-instance v1, Ljava/lang/Throwable;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/Throwable;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iget-wide v2, v0, Lcom/anagh/openliquid/internal/i1;->k:J

    .line 21
    .line 22
    new-instance v4, Lcom/google/android/gms/internal/ads/n;

    .line 23
    .line 24
    invoke-direct {v4, v2, v3, v0, v1}, Lcom/google/android/gms/internal/ads/n;-><init>(JLcom/anagh/openliquid/internal/i1;[Ljava/lang/StackTraceElement;)V

    .line 25
    .line 26
    .line 27
    invoke-static {v4}, Lcom/anagh/openliquid/internal/LauncherModel;->A(Ljava/lang/Runnable;)V

    .line 28
    .line 29
    .line 30
    new-instance v0, Lcom/anagh/openliquid/internal/E;

    .line 31
    .line 32
    invoke-direct {v0, p0, p1}, Lcom/anagh/openliquid/internal/E;-><init>(Lcom/anagh/openliquid/internal/BubbleTextView;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    new-instance v1, Lp4/a;

    .line 36
    .line 37
    invoke-direct {v1, v0}, Lp4/a;-><init>(Ljava/util/concurrent/Callable;)V

    .line 38
    .line 39
    .line 40
    sget-object v0, Lt4/f;->b:Lf4/e;

    .line 41
    .line 42
    invoke-virtual {v1, v0}, Landroid/support/v4/media/session/i;->P(Lf4/e;)Lp4/b;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {}, Lg4/b;->a()Lg4/e;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    new-instance v2, Lcom/bumptech/glide/manager/d;

    .line 51
    .line 52
    const/4 v3, 0x3

    .line 53
    invoke-direct {v2, v3}, Lcom/bumptech/glide/manager/d;-><init>(I)V

    .line 54
    .line 55
    .line 56
    :try_start_0
    new-instance v3, Lo4/b;

    .line 57
    .line 58
    const/4 v4, 0x1

    .line 59
    invoke-direct {v3, v2, v1, v4}, Lo4/b;-><init>(Ljava/lang/Object;Lg4/e;I)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v3}, Landroid/support/v4/media/session/i;->N(Lf4/f;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catchall_0
    move-exception p1

    .line 67
    const-string v0, "subscribeActual failed"

    .line 68
    .line 69
    invoke-static {p1, v0, p1}, Lcom/google/android/gms/internal/ads/Up;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/NullPointerException;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    throw p1

    .line 74
    :catch_0
    move-exception p1

    .line 75
    throw p1

    .line 76
    :cond_0
    :goto_0
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setTag(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    return-void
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

.method public setText(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->h1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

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

.method public setTextColor(I)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->Z0:I

    .line 2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->h1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    return-void
.end method

.method public setTextColor(Landroid/content/res/ColorStateList;)V
    .locals 1

    .line 3
    invoke-virtual {p1}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v0

    iput v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->Z0:I

    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->h1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public setTextVisibility(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->h1:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/16 p1, 0x8

    .line 10
    .line 11
    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eq v1, p1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BubbleTextView;->requestLayout()V

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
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

.method public final t0(Z)V
    .locals 6

    .line 1
    invoke-static {}, Lw3/b;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    if-eqz p1, :cond_f

    .line 8
    .line 9
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->g1:Lcom/anagh/openliquid/internal/util/CustomIconView;

    .line 10
    .line 11
    if-eqz p1, :cond_f

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lcom/anagh/openliquid/internal/util/CustomIconView;->e(Landroid/graphics/drawable/Drawable;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p1}, Lcom/anagh/openliquid/internal/util/CustomIconView;->e(Landroid/graphics/drawable/Drawable;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->d1:Z

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    const/4 v2, 0x0

    .line 32
    if-eqz v0, :cond_4

    .line 33
    .line 34
    invoke-static {}, Lw3/M;->K()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_4

    .line 39
    .line 40
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 41
    .line 42
    if-eqz v0, :cond_4

    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    instance-of v3, v0, Lcom/anagh/openliquid/internal/i1;

    .line 49
    .line 50
    if-eqz v3, :cond_1

    .line 51
    .line 52
    check-cast v0, Lcom/anagh/openliquid/internal/i1;

    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/i1;->c()Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->Q0:Landroid/graphics/drawable/Drawable;

    .line 62
    .line 63
    instance-of v3, v0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;

    .line 64
    .line 65
    if-eqz v3, :cond_2

    .line 66
    .line 67
    check-cast v0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;

    .line 68
    .line 69
    iget-boolean v3, v0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->A:Z

    .line 70
    .line 71
    if-nez v3, :cond_4

    .line 72
    .line 73
    iget-object v3, v0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->d:Lcom/anagh/openliquid/internal/u0;

    .line 74
    .line 75
    sget-object v4, Lcom/anagh/openliquid/internal/u0;->r:Lcom/anagh/openliquid/internal/u0;

    .line 76
    .line 77
    if-eq v3, v4, :cond_4

    .line 78
    .line 79
    iget-object v0, v0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->b:Landroid/graphics/Bitmap;

    .line 80
    .line 81
    invoke-static {v0}, Lw3/b;->p(Landroid/graphics/Bitmap;)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_4

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_2
    instance-of v3, v0, Lw3/n;

    .line 89
    .line 90
    if-nez v3, :cond_3

    .line 91
    .line 92
    instance-of v0, v0, Lw3/p;

    .line 93
    .line 94
    if-eqz v0, :cond_4

    .line 95
    .line 96
    :cond_3
    :goto_0
    const/4 v0, 0x1

    .line 97
    goto :goto_2

    .line 98
    :cond_4
    :goto_1
    const/4 v0, 0x0

    .line 99
    :goto_2
    iget-boolean v3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G0:Z

    .line 100
    .line 101
    if-eqz v0, :cond_b

    .line 102
    .line 103
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setIgnoreGlobalToggle(Z)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setFollowGlobalGlassStyleWhenIgnored(Z)V

    .line 107
    .line 108
    .line 109
    sget v0, Lcom/anagh/openliquid/internal/ioslauncher/j;->e:I

    .line 110
    .line 111
    sget-object v4, Lw3/P;->b:Lw3/O;

    .line 112
    .line 113
    iget v4, v4, Lw3/O;->a:I

    .line 114
    .line 115
    iget v5, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->e1:I

    .line 116
    .line 117
    if-ne v5, v0, :cond_5

    .line 118
    .line 119
    iget v5, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->f1:I

    .line 120
    .line 121
    if-eq v5, v4, :cond_7

    .line 122
    .line 123
    :cond_5
    invoke-static {}, Lw3/b;->q()Z

    .line 124
    .line 125
    .line 126
    move-result v5

    .line 127
    if-nez v5, :cond_6

    .line 128
    .line 129
    goto :goto_3

    .line 130
    :cond_6
    invoke-static {p0}, Lcom/anagh/openliquid/internal/BubbleTextView;->n0(Lcom/anagh/openliquid/internal/core/LiquidGlassView;)V

    .line 131
    .line 132
    .line 133
    iput v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->e1:I

    .line 134
    .line 135
    iput v4, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->f1:I

    .line 136
    .line 137
    :cond_7
    :goto_3
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getBackdropManager()Lm3/e;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    if-nez v0, :cond_8

    .line 142
    .line 143
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 144
    .line 145
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 150
    .line 151
    .line 152
    :cond_8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->Q0:Landroid/graphics/drawable/Drawable;

    .line 153
    .line 154
    invoke-static {v0, v1, p1}, Lcom/anagh/openliquid/internal/BubbleTextView;->j0(Landroid/graphics/drawable/Drawable;ZZ)Z

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    iget-object v4, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->Q0:Landroid/graphics/drawable/Drawable;

    .line 159
    .line 160
    instance-of v5, v4, Lcom/anagh/openliquid/internal/FastBitmapDrawable;

    .line 161
    .line 162
    if-eqz v5, :cond_9

    .line 163
    .line 164
    check-cast v4, Lcom/anagh/openliquid/internal/FastBitmapDrawable;

    .line 165
    .line 166
    iget-boolean v5, v4, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->B:Z

    .line 167
    .line 168
    if-eqz v5, :cond_a

    .line 169
    .line 170
    iget-object v4, v4, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->F:Landroid/graphics/Bitmap;

    .line 171
    .line 172
    if-eqz v4, :cond_a

    .line 173
    .line 174
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 175
    .line 176
    .line 177
    move-result v4

    .line 178
    if-nez v4, :cond_a

    .line 179
    .line 180
    :cond_9
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 181
    .line 182
    .line 183
    move-result v4

    .line 184
    if-eqz v4, :cond_a

    .line 185
    .line 186
    goto :goto_4

    .line 187
    :cond_a
    const/4 v1, 0x0

    .line 188
    :goto_4
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setGlassEnabled(Z)V

    .line 189
    .line 190
    .line 191
    if-eqz v1, :cond_c

    .line 192
    .line 193
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 194
    .line 195
    .line 196
    goto :goto_5

    .line 197
    :cond_b
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->Q0:Landroid/graphics/drawable/Drawable;

    .line 198
    .line 199
    invoke-static {v0, v2, p1}, Lcom/anagh/openliquid/internal/BubbleTextView;->j0(Landroid/graphics/drawable/Drawable;ZZ)Z

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    invoke-virtual {p0, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setGlassEnabled(Z)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p0, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setFollowGlobalGlassStyleWhenIgnored(Z)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {p0, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setIgnoreGlobalToggle(Z)V

    .line 210
    .line 211
    .line 212
    :cond_c
    :goto_5
    iget-object v1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->g1:Lcom/anagh/openliquid/internal/util/CustomIconView;

    .line 213
    .line 214
    if-eqz v1, :cond_f

    .line 215
    .line 216
    if-eqz p1, :cond_d

    .line 217
    .line 218
    if-nez v0, :cond_d

    .line 219
    .line 220
    invoke-virtual {v1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    invoke-static {p1}, Lcom/anagh/openliquid/internal/util/CustomIconView;->e(Landroid/graphics/drawable/Drawable;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 228
    .line 229
    .line 230
    move-result-object p1

    .line 231
    invoke-static {p1}, Lcom/anagh/openliquid/internal/util/CustomIconView;->e(Landroid/graphics/drawable/Drawable;)V

    .line 232
    .line 233
    .line 234
    return-void

    .line 235
    :cond_d
    if-nez p1, :cond_e

    .line 236
    .line 237
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G0:Z

    .line 238
    .line 239
    if-eq v3, p1, :cond_f

    .line 240
    .line 241
    :cond_e
    invoke-virtual {v1}, Landroid/view/View;->invalidate()V

    .line 242
    .line 243
    .line 244
    :cond_f
    return-void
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

.method public u0()V
    .locals 1

    .line 1
    invoke-static {}, Lw3/b;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lw3/b;->q()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setMotionLodEnabled(Z)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public v0()V
    .locals 1

    .line 1
    invoke-static {}, Lw3/b;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setMotionLodEnabled(Z)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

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

.method public final w0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->Q0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;

    .line 4
    .line 5
    if-eqz v1, :cond_2

    .line 6
    .line 7
    check-cast v0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    instance-of v1, v1, Lcom/anagh/openliquid/internal/i1;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/anagh/openliquid/internal/i1;

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/i1;->c()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    sget-object v1, Lcom/anagh/openliquid/internal/u0;->r:Lcom/anagh/openliquid/internal/u0;

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->a(Lcom/anagh/openliquid/internal/u0;)Z

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->a1:Z

    .line 36
    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    sget-object v1, Lcom/anagh/openliquid/internal/u0;->o:Lcom/anagh/openliquid/internal/u0;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->a(Lcom/anagh/openliquid/internal/u0;)Z

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    sget-object v1, Lcom/anagh/openliquid/internal/u0;->n:Lcom/anagh/openliquid/internal/u0;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->a(Lcom/anagh/openliquid/internal/u0;)Z

    .line 48
    .line 49
    .line 50
    :cond_2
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

.method public final x0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->l1:Lcom/anagh/openliquid/internal/P2;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, v0, Lcom/anagh/openliquid/internal/P2;->m:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Landroid/os/Handler;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/anagh/openliquid/internal/P2;->l:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v0, LB3/g;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->l1:Lcom/anagh/openliquid/internal/P2;

    .line 18
    .line 19
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    instance-of v0, v0, Lcom/anagh/openliquid/internal/c;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lcom/anagh/openliquid/internal/c;

    .line 32
    .line 33
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/c;->D:Z

    .line 34
    .line 35
    if-eqz v1, :cond_3

    .line 36
    .line 37
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->b()Lcom/anagh/openliquid/internal/T1;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iget-object v1, v1, Lcom/anagh/openliquid/internal/T1;->b:Lcom/anagh/openliquid/internal/X0;

    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    new-instance v2, LB3/g;

    .line 47
    .line 48
    const/16 v3, 0xe

    .line 49
    .line 50
    invoke-direct {v2, v1, v0, p0, v3}, LB3/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 51
    .line 52
    .line 53
    iget-object v0, v1, Lcom/anagh/openliquid/internal/X0;->d:Landroid/os/Handler;

    .line 54
    .line 55
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 56
    .line 57
    .line 58
    new-instance v1, Lcom/anagh/openliquid/internal/P2;

    .line 59
    .line 60
    const/4 v3, 0x3

    .line 61
    invoke-direct {v1, v3, v2, v0}, Lcom/anagh/openliquid/internal/P2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iput-object v1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->l1:Lcom/anagh/openliquid/internal/P2;

    .line 65
    .line 66
    return-void

    .line 67
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    instance-of v0, v0, Lcom/anagh/openliquid/internal/W2;

    .line 72
    .line 73
    if-eqz v0, :cond_2

    .line 74
    .line 75
    invoke-virtual {p0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Lcom/anagh/openliquid/internal/W2;

    .line 80
    .line 81
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/W2;->E:Z

    .line 82
    .line 83
    if-eqz v1, :cond_3

    .line 84
    .line 85
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->b()Lcom/anagh/openliquid/internal/T1;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    iget-object v1, v1, Lcom/anagh/openliquid/internal/T1;->b:Lcom/anagh/openliquid/internal/X0;

    .line 90
    .line 91
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 92
    .line 93
    .line 94
    new-instance v2, LB3/g;

    .line 95
    .line 96
    const/16 v3, 0xe

    .line 97
    .line 98
    invoke-direct {v2, v1, v0, p0, v3}, LB3/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 99
    .line 100
    .line 101
    iget-object v0, v1, Lcom/anagh/openliquid/internal/X0;->d:Landroid/os/Handler;

    .line 102
    .line 103
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 104
    .line 105
    .line 106
    new-instance v1, Lcom/anagh/openliquid/internal/P2;

    .line 107
    .line 108
    const/4 v3, 0x3

    .line 109
    invoke-direct {v1, v3, v2, v0}, Lcom/anagh/openliquid/internal/P2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    iput-object v1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->l1:Lcom/anagh/openliquid/internal/P2;

    .line 113
    .line 114
    return-void

    .line 115
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    instance-of v0, v0, Ls3/f;

    .line 120
    .line 121
    if-eqz v0, :cond_3

    .line 122
    .line 123
    invoke-virtual {p0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    check-cast v0, Ls3/f;

    .line 128
    .line 129
    iget-boolean v1, v0, Ls3/f;->C:Z

    .line 130
    .line 131
    if-eqz v1, :cond_3

    .line 132
    .line 133
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->b()Lcom/anagh/openliquid/internal/T1;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    iget-object v1, v1, Lcom/anagh/openliquid/internal/T1;->b:Lcom/anagh/openliquid/internal/X0;

    .line 138
    .line 139
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    new-instance v2, LB3/g;

    .line 143
    .line 144
    const/16 v3, 0xe

    .line 145
    .line 146
    invoke-direct {v2, v1, v0, p0, v3}, LB3/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 147
    .line 148
    .line 149
    iget-object v0, v1, Lcom/anagh/openliquid/internal/X0;->d:Landroid/os/Handler;

    .line 150
    .line 151
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 152
    .line 153
    .line 154
    new-instance v1, Lcom/anagh/openliquid/internal/P2;

    .line 155
    .line 156
    const/4 v3, 0x3

    .line 157
    invoke-direct {v1, v3, v2, v0}, Lcom/anagh/openliquid/internal/P2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    iput-object v1, p0, Lcom/anagh/openliquid/internal/BubbleTextView;->l1:Lcom/anagh/openliquid/internal/P2;

    .line 161
    .line 162
    :cond_3
    return-void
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
