.class public Landroidx/constraintlayout/widget/ConstraintLayout;
.super Landroid/view/ViewGroup;
.source "SourceFile"


# static fields
.field private static final DEBUG:Z = false

.field private static final DEBUG_DRAW_CONSTRAINTS:Z = false

.field public static final DESIGN_INFO_ID:I = 0x0

.field private static final OPTIMIZE_HEIGHT_CHANGE:Z = false

.field private static final TAG:Ljava/lang/String; = "ConstraintLayout"

.field private static final USE_CONSTRAINTS_HELPER:Z = true

.field public static final VERSION:Ljava/lang/String; = "ConstraintLayout-2.2.0-alpha04"

.field private static sSharedValues:Landroidx/constraintlayout/widget/u;


# instance fields
.field mChildrenByIds:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field private mConstraintHelpers:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/widget/b;",
            ">;"
        }
    .end annotation
.end field

.field protected mConstraintLayoutSpec:Landroidx/constraintlayout/widget/i;

.field private mConstraintSet:Landroidx/constraintlayout/widget/p;

.field private mConstraintSetId:I

.field private mDesignIds:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field protected mDirtyHierarchy:Z

.field private mLastMeasureHeight:I

.field mLastMeasureHeightMode:I

.field mLastMeasureHeightSize:I

.field private mLastMeasureWidth:I

.field mLastMeasureWidthMode:I

.field mLastMeasureWidthSize:I

.field protected mLayoutWidget:Lw/f;

.field private mMaxHeight:I

.field private mMaxWidth:I

.field mMeasurer:Landroidx/constraintlayout/widget/e;

.field private mMetrics:Lu/d;

.field private mMinHeight:I

.field private mMinWidth:I

.field private mModifiers:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/widget/f;",
            ">;"
        }
    .end annotation
.end field

.field private mOnMeasureHeightMeasureSpec:I

.field private mOnMeasureWidthMeasureSpec:I

.field private mOptimizationLevel:I

.field private mTempMapIdToWidget:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lw/e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mChildrenByIds:Landroid/util/SparseArray;

    .line 3
    new-instance p1, Ljava/util/ArrayList;

    const/4 v0, 0x4

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintHelpers:Ljava/util/ArrayList;

    .line 4
    new-instance p1, Lw/f;

    invoke-direct {p1}, Lw/f;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    const/4 p1, 0x0

    .line 5
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMinWidth:I

    .line 6
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMinHeight:I

    const v0, 0x7fffffff

    .line 7
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMaxWidth:I

    .line 8
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMaxHeight:I

    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mDirtyHierarchy:Z

    const/16 v0, 0x101

    .line 10
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mOptimizationLevel:I

    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintSet:Landroidx/constraintlayout/widget/p;

    .line 12
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintLayoutSpec:Landroidx/constraintlayout/widget/i;

    const/4 v0, -0x1

    .line 13
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintSetId:I

    .line 14
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mDesignIds:Ljava/util/HashMap;

    .line 15
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureWidth:I

    .line 16
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureHeight:I

    .line 17
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureWidthSize:I

    .line 18
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureHeightSize:I

    .line 19
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureWidthMode:I

    .line 20
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureHeightMode:I

    .line 21
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mTempMapIdToWidget:Landroid/util/SparseArray;

    .line 22
    new-instance v0, Landroidx/constraintlayout/widget/e;

    invoke-direct {v0, p0, p0}, Landroidx/constraintlayout/widget/e;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;)V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMeasurer:Landroidx/constraintlayout/widget/e;

    .line 23
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mOnMeasureWidthMeasureSpec:I

    .line 24
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mOnMeasureHeightMeasureSpec:I

    .line 25
    invoke-virtual {p0, p2, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->t(Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    .line 26
    invoke-direct {p0, p1, p2, p3}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 27
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mChildrenByIds:Landroid/util/SparseArray;

    .line 28
    new-instance p1, Ljava/util/ArrayList;

    const/4 v0, 0x4

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintHelpers:Ljava/util/ArrayList;

    .line 29
    new-instance p1, Lw/f;

    invoke-direct {p1}, Lw/f;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    const/4 p1, 0x0

    .line 30
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMinWidth:I

    .line 31
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMinHeight:I

    const v0, 0x7fffffff

    .line 32
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMaxWidth:I

    .line 33
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMaxHeight:I

    const/4 v0, 0x1

    .line 34
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mDirtyHierarchy:Z

    const/16 v0, 0x101

    .line 35
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mOptimizationLevel:I

    const/4 v0, 0x0

    .line 36
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintSet:Landroidx/constraintlayout/widget/p;

    .line 37
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintLayoutSpec:Landroidx/constraintlayout/widget/i;

    const/4 v0, -0x1

    .line 38
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintSetId:I

    .line 39
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mDesignIds:Ljava/util/HashMap;

    .line 40
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureWidth:I

    .line 41
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureHeight:I

    .line 42
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureWidthSize:I

    .line 43
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureHeightSize:I

    .line 44
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureWidthMode:I

    .line 45
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureHeightMode:I

    .line 46
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mTempMapIdToWidget:Landroid/util/SparseArray;

    .line 47
    new-instance v0, Landroidx/constraintlayout/widget/e;

    invoke-direct {v0, p0, p0}, Landroidx/constraintlayout/widget/e;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;)V

    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMeasurer:Landroidx/constraintlayout/widget/e;

    .line 48
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mOnMeasureWidthMeasureSpec:I

    .line 49
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mOnMeasureHeightMeasureSpec:I

    .line 50
    invoke-virtual {p0, p2, p3}, Landroidx/constraintlayout/widget/ConstraintLayout;->t(Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public static synthetic access$000(Landroidx/constraintlayout/widget/ConstraintLayout;)Lu/d;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return-object p0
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

.method public static synthetic access$100(Landroidx/constraintlayout/widget/ConstraintLayout;)I
    .locals 0

    .line 1
    iget p0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mOptimizationLevel:I

    .line 2
    .line 3
    return p0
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

.method public static synthetic access$200(Landroidx/constraintlayout/widget/ConstraintLayout;)Ljava/util/ArrayList;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintHelpers:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p0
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

.method private getPaddingWidth()I
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    add-int/2addr v2, v0

    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getPaddingStart()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getPaddingEnd()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    add-int/2addr v1, v0

    .line 36
    if-lez v1, :cond_0

    .line 37
    .line 38
    return v1

    .line 39
    :cond_0
    return v2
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

.method public static getSharedValues()Landroidx/constraintlayout/widget/u;
    .locals 2

    .line 1
    sget-object v0, Landroidx/constraintlayout/widget/ConstraintLayout;->sSharedValues:Landroidx/constraintlayout/widget/u;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/constraintlayout/widget/u;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v1, Landroid/util/SparseIntArray;

    .line 11
    .line 12
    invoke-direct {v1}, Landroid/util/SparseIntArray;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance v1, Ljava/util/HashMap;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v1, v0, Landroidx/constraintlayout/widget/u;->a:Ljava/util/HashMap;

    .line 21
    .line 22
    sput-object v0, Landroidx/constraintlayout/widget/ConstraintLayout;->sSharedValues:Landroidx/constraintlayout/widget/u;

    .line 23
    .line 24
    :cond_0
    sget-object v0, Landroidx/constraintlayout/widget/ConstraintLayout;->sSharedValues:Landroidx/constraintlayout/widget/u;

    .line 25
    .line 26
    return-object v0
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method


# virtual methods
.method public addValueModifier(Landroidx/constraintlayout/widget/f;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mModifiers:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mModifiers:Ljava/util/ArrayList;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mModifiers:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-void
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

.method public applyConstraintsFromLayoutParams(ZLandroid/view/View;Lw/e;Landroidx/constraintlayout/widget/d;Landroid/util/SparseArray;)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Landroid/view/View;",
            "Lw/e;",
            "Landroidx/constraintlayout/widget/d;",
            "Landroid/util/SparseArray<",
            "Lw/e;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v6, p4

    .line 6
    .line 7
    move-object/from16 v7, p5

    .line 8
    .line 9
    invoke-virtual {v6}, Landroidx/constraintlayout/widget/d;->a()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    iput v2, v1, Lw/e;->h0:I

    .line 17
    .line 18
    iput-object v0, v1, Lw/e;->g0:Landroid/view/View;

    .line 19
    .line 20
    instance-of v2, v0, Landroidx/constraintlayout/widget/b;

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    check-cast v0, Landroidx/constraintlayout/widget/b;

    .line 25
    .line 26
    move-object/from16 v8, p0

    .line 27
    .line 28
    iget-object v2, v8, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 29
    .line 30
    iget-boolean v2, v2, Lw/f;->y0:Z

    .line 31
    .line 32
    check-cast v0, Landroidx/constraintlayout/widget/Barrier;

    .line 33
    .line 34
    iget v3, v0, Landroidx/constraintlayout/widget/Barrier;->r:I

    .line 35
    .line 36
    invoke-virtual {v0, v1, v3, v2}, Landroidx/constraintlayout/widget/Barrier;->h(Lw/e;IZ)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    move-object/from16 v8, p0

    .line 41
    .line 42
    :goto_0
    iget-boolean v0, v6, Landroidx/constraintlayout/widget/d;->d0:Z

    .line 43
    .line 44
    const/4 v9, -0x1

    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    move-object v0, v1

    .line 48
    check-cast v0, Lw/h;

    .line 49
    .line 50
    iget v1, v6, Landroidx/constraintlayout/widget/d;->m0:I

    .line 51
    .line 52
    iget v2, v6, Landroidx/constraintlayout/widget/d;->n0:I

    .line 53
    .line 54
    iget v3, v6, Landroidx/constraintlayout/widget/d;->o0:F

    .line 55
    .line 56
    const/high16 v4, -0x40800000    # -1.0f

    .line 57
    .line 58
    cmpl-float v5, v3, v4

    .line 59
    .line 60
    if-eqz v5, :cond_1

    .line 61
    .line 62
    if-lez v5, :cond_2e

    .line 63
    .line 64
    iput v3, v0, Lw/h;->t0:F

    .line 65
    .line 66
    iput v9, v0, Lw/h;->u0:I

    .line 67
    .line 68
    iput v9, v0, Lw/h;->v0:I

    .line 69
    .line 70
    return-void

    .line 71
    :cond_1
    if-eq v1, v9, :cond_2

    .line 72
    .line 73
    if-le v1, v9, :cond_2e

    .line 74
    .line 75
    iput v4, v0, Lw/h;->t0:F

    .line 76
    .line 77
    iput v1, v0, Lw/h;->u0:I

    .line 78
    .line 79
    iput v9, v0, Lw/h;->v0:I

    .line 80
    .line 81
    return-void

    .line 82
    :cond_2
    if-eq v2, v9, :cond_2e

    .line 83
    .line 84
    if-le v2, v9, :cond_2e

    .line 85
    .line 86
    iput v4, v0, Lw/h;->t0:F

    .line 87
    .line 88
    iput v9, v0, Lw/h;->u0:I

    .line 89
    .line 90
    iput v2, v0, Lw/h;->v0:I

    .line 91
    .line 92
    return-void

    .line 93
    :cond_3
    iget v0, v6, Landroidx/constraintlayout/widget/d;->f0:I

    .line 94
    .line 95
    iget v2, v6, Landroidx/constraintlayout/widget/d;->g0:I

    .line 96
    .line 97
    iget v10, v6, Landroidx/constraintlayout/widget/d;->h0:I

    .line 98
    .line 99
    iget v11, v6, Landroidx/constraintlayout/widget/d;->i0:I

    .line 100
    .line 101
    iget v5, v6, Landroidx/constraintlayout/widget/d;->j0:I

    .line 102
    .line 103
    iget v12, v6, Landroidx/constraintlayout/widget/d;->k0:I

    .line 104
    .line 105
    iget v13, v6, Landroidx/constraintlayout/widget/d;->l0:F

    .line 106
    .line 107
    iget v3, v6, Landroidx/constraintlayout/widget/d;->p:I

    .line 108
    .line 109
    const/4 v14, 0x4

    .line 110
    const/4 v15, 0x2

    .line 111
    const/4 v4, 0x0

    .line 112
    const/16 v16, 0x5

    .line 113
    .line 114
    const/16 v17, 0x3

    .line 115
    .line 116
    if-eq v3, v9, :cond_5

    .line 117
    .line 118
    invoke-virtual {v7, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    move-object v2, v0

    .line 123
    check-cast v2, Lw/e;

    .line 124
    .line 125
    if-eqz v2, :cond_4

    .line 126
    .line 127
    iget v7, v6, Landroidx/constraintlayout/widget/d;->r:F

    .line 128
    .line 129
    const/4 v0, 0x0

    .line 130
    iget v4, v6, Landroidx/constraintlayout/widget/d;->q:I

    .line 131
    .line 132
    const/4 v1, 0x7

    .line 133
    const/4 v5, 0x0

    .line 134
    move v3, v1

    .line 135
    move-object/from16 v0, p3

    .line 136
    .line 137
    const/4 v10, 0x0

    .line 138
    invoke-virtual/range {v0 .. v5}, Lw/e;->v(ILw/e;III)V

    .line 139
    .line 140
    .line 141
    move-object v1, v0

    .line 142
    iput v7, v1, Lw/e;->D:F

    .line 143
    .line 144
    goto :goto_1

    .line 145
    :cond_4
    const/4 v10, 0x0

    .line 146
    :goto_1
    move-object v0, v1

    .line 147
    move-object v2, v6

    .line 148
    const/4 v1, 0x5

    .line 149
    const/4 v10, 0x2

    .line 150
    const/4 v11, 0x4

    .line 151
    const/4 v12, 0x3

    .line 152
    const/4 v15, 0x0

    .line 153
    goto/16 :goto_d

    .line 154
    .line 155
    :cond_5
    const/4 v3, 0x0

    .line 156
    if-eq v0, v9, :cond_8

    .line 157
    .line 158
    invoke-virtual {v7, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    move-object v2, v0

    .line 163
    check-cast v2, Lw/e;

    .line 164
    .line 165
    if-eqz v2, :cond_6

    .line 166
    .line 167
    iget v4, v6, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 168
    .line 169
    const/4 v0, 0x0

    .line 170
    move v3, v15

    .line 171
    move-object v0, v1

    .line 172
    const/4 v1, 0x2

    .line 173
    const/4 v15, 0x0

    .line 174
    invoke-virtual/range {v0 .. v5}, Lw/e;->v(ILw/e;III)V

    .line 175
    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_6
    const/4 v1, 0x2

    .line 179
    const/4 v15, 0x0

    .line 180
    :cond_7
    :goto_2
    const/4 v1, 0x4

    .line 181
    const/4 v3, 0x2

    .line 182
    goto :goto_3

    .line 183
    :cond_8
    const/4 v1, 0x2

    .line 184
    const/4 v15, 0x0

    .line 185
    if-eq v2, v9, :cond_7

    .line 186
    .line 187
    invoke-virtual {v7, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    move-object v2, v0

    .line 192
    check-cast v2, Lw/e;

    .line 193
    .line 194
    if-eqz v2, :cond_7

    .line 195
    .line 196
    iget v4, v6, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 197
    .line 198
    move-object/from16 v0, p3

    .line 199
    .line 200
    const/4 v3, 0x4

    .line 201
    invoke-virtual/range {v0 .. v5}, Lw/e;->v(ILw/e;III)V

    .line 202
    .line 203
    .line 204
    goto :goto_2

    .line 205
    :goto_3
    if-eq v10, v9, :cond_b

    .line 206
    .line 207
    invoke-virtual {v7, v10}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    move-object v2, v0

    .line 212
    check-cast v2, Lw/e;

    .line 213
    .line 214
    if-eqz v2, :cond_9

    .line 215
    .line 216
    iget v4, v6, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 217
    .line 218
    move-object/from16 v0, p3

    .line 219
    .line 220
    move v5, v12

    .line 221
    invoke-virtual/range {v0 .. v5}, Lw/e;->v(ILw/e;III)V

    .line 222
    .line 223
    .line 224
    :cond_9
    const/4 v10, 0x2

    .line 225
    :cond_a
    :goto_4
    const/4 v11, 0x4

    .line 226
    goto :goto_5

    .line 227
    :cond_b
    move v5, v12

    .line 228
    const/4 v10, 0x2

    .line 229
    if-eq v11, v9, :cond_a

    .line 230
    .line 231
    invoke-virtual {v7, v11}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    move-object v2, v0

    .line 236
    check-cast v2, Lw/e;

    .line 237
    .line 238
    if-eqz v2, :cond_a

    .line 239
    .line 240
    iget v4, v6, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 241
    .line 242
    move v3, v1

    .line 243
    move-object/from16 v0, p3

    .line 244
    .line 245
    invoke-virtual/range {v0 .. v5}, Lw/e;->v(ILw/e;III)V

    .line 246
    .line 247
    .line 248
    goto :goto_4

    .line 249
    :goto_5
    iget v0, v6, Landroidx/constraintlayout/widget/d;->i:I

    .line 250
    .line 251
    if-eq v0, v9, :cond_e

    .line 252
    .line 253
    invoke-virtual {v7, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    move-object v2, v0

    .line 258
    check-cast v2, Lw/e;

    .line 259
    .line 260
    if-eqz v2, :cond_c

    .line 261
    .line 262
    iget v4, v6, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 263
    .line 264
    iget v5, v6, Landroidx/constraintlayout/widget/d;->x:I

    .line 265
    .line 266
    move/from16 v3, v17

    .line 267
    .line 268
    move-object/from16 v0, p3

    .line 269
    .line 270
    const/4 v1, 0x3

    .line 271
    invoke-virtual/range {v0 .. v5}, Lw/e;->v(ILw/e;III)V

    .line 272
    .line 273
    .line 274
    goto :goto_6

    .line 275
    :cond_c
    const/4 v1, 0x3

    .line 276
    :cond_d
    :goto_6
    const/4 v1, 0x5

    .line 277
    const/4 v3, 0x3

    .line 278
    goto :goto_7

    .line 279
    :cond_e
    const/4 v1, 0x3

    .line 280
    iget v0, v6, Landroidx/constraintlayout/widget/d;->j:I

    .line 281
    .line 282
    if-eq v0, v9, :cond_d

    .line 283
    .line 284
    invoke-virtual {v7, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    move-object v2, v0

    .line 289
    check-cast v2, Lw/e;

    .line 290
    .line 291
    if-eqz v2, :cond_d

    .line 292
    .line 293
    iget v4, v6, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 294
    .line 295
    iget v5, v6, Landroidx/constraintlayout/widget/d;->x:I

    .line 296
    .line 297
    move-object/from16 v0, p3

    .line 298
    .line 299
    const/4 v3, 0x5

    .line 300
    invoke-virtual/range {v0 .. v5}, Lw/e;->v(ILw/e;III)V

    .line 301
    .line 302
    .line 303
    goto :goto_6

    .line 304
    :goto_7
    iget v0, v6, Landroidx/constraintlayout/widget/d;->k:I

    .line 305
    .line 306
    if-eq v0, v9, :cond_11

    .line 307
    .line 308
    invoke-virtual {v7, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v0

    .line 312
    move-object v2, v0

    .line 313
    check-cast v2, Lw/e;

    .line 314
    .line 315
    if-eqz v2, :cond_f

    .line 316
    .line 317
    iget v4, v6, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 318
    .line 319
    iget v5, v6, Landroidx/constraintlayout/widget/d;->z:I

    .line 320
    .line 321
    move-object/from16 v0, p3

    .line 322
    .line 323
    invoke-virtual/range {v0 .. v5}, Lw/e;->v(ILw/e;III)V

    .line 324
    .line 325
    .line 326
    :cond_f
    const/4 v12, 0x3

    .line 327
    :cond_10
    :goto_8
    const/4 v14, 0x5

    .line 328
    goto :goto_9

    .line 329
    :cond_11
    const/4 v12, 0x3

    .line 330
    iget v0, v6, Landroidx/constraintlayout/widget/d;->l:I

    .line 331
    .line 332
    if-eq v0, v9, :cond_10

    .line 333
    .line 334
    invoke-virtual {v7, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    move-object v2, v0

    .line 339
    check-cast v2, Lw/e;

    .line 340
    .line 341
    if-eqz v2, :cond_10

    .line 342
    .line 343
    iget v4, v6, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 344
    .line 345
    iget v5, v6, Landroidx/constraintlayout/widget/d;->z:I

    .line 346
    .line 347
    move v3, v1

    .line 348
    move-object/from16 v0, p3

    .line 349
    .line 350
    invoke-virtual/range {v0 .. v5}, Lw/e;->v(ILw/e;III)V

    .line 351
    .line 352
    .line 353
    goto :goto_8

    .line 354
    :goto_9
    iget v4, v6, Landroidx/constraintlayout/widget/d;->m:I

    .line 355
    .line 356
    if-eq v4, v9, :cond_13

    .line 357
    .line 358
    const/4 v5, 0x6

    .line 359
    move-object/from16 v1, p3

    .line 360
    .line 361
    move-object v2, v6

    .line 362
    move-object v3, v7

    .line 363
    move-object v0, v8

    .line 364
    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/widget/ConstraintLayout;->v(Lw/e;Landroidx/constraintlayout/widget/d;Landroid/util/SparseArray;II)V

    .line 365
    .line 366
    .line 367
    :cond_12
    :goto_a
    move-object/from16 v0, p3

    .line 368
    .line 369
    :goto_b
    const/4 v1, 0x5

    .line 370
    goto :goto_c

    .line 371
    :cond_13
    move-object v2, v6

    .line 372
    iget v4, v2, Landroidx/constraintlayout/widget/d;->n:I

    .line 373
    .line 374
    if-eq v4, v9, :cond_14

    .line 375
    .line 376
    move-object/from16 v0, p0

    .line 377
    .line 378
    move-object/from16 v1, p3

    .line 379
    .line 380
    move-object/from16 v3, p5

    .line 381
    .line 382
    const/4 v5, 0x3

    .line 383
    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/widget/ConstraintLayout;->v(Lw/e;Landroidx/constraintlayout/widget/d;Landroid/util/SparseArray;II)V

    .line 384
    .line 385
    .line 386
    const/4 v12, 0x3

    .line 387
    goto :goto_a

    .line 388
    :cond_14
    iget v4, v2, Landroidx/constraintlayout/widget/d;->o:I

    .line 389
    .line 390
    if-eq v4, v9, :cond_12

    .line 391
    .line 392
    move-object/from16 v0, p0

    .line 393
    .line 394
    move-object/from16 v1, p3

    .line 395
    .line 396
    move-object/from16 v3, p5

    .line 397
    .line 398
    const/4 v5, 0x5

    .line 399
    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/widget/ConstraintLayout;->v(Lw/e;Landroidx/constraintlayout/widget/d;Landroid/util/SparseArray;II)V

    .line 400
    .line 401
    .line 402
    move-object v0, v1

    .line 403
    goto :goto_b

    .line 404
    :goto_c
    cmpl-float v3, v13, v15

    .line 405
    .line 406
    if-ltz v3, :cond_15

    .line 407
    .line 408
    iput v13, v0, Lw/e;->e0:F

    .line 409
    .line 410
    :cond_15
    iget v3, v2, Landroidx/constraintlayout/widget/d;->F:F

    .line 411
    .line 412
    cmpl-float v4, v3, v15

    .line 413
    .line 414
    if-ltz v4, :cond_16

    .line 415
    .line 416
    iput v3, v0, Lw/e;->f0:F

    .line 417
    .line 418
    :cond_16
    :goto_d
    if-eqz p1, :cond_18

    .line 419
    .line 420
    iget v3, v2, Landroidx/constraintlayout/widget/d;->T:I

    .line 421
    .line 422
    if-ne v3, v9, :cond_17

    .line 423
    .line 424
    iget v4, v2, Landroidx/constraintlayout/widget/d;->U:I

    .line 425
    .line 426
    if-eq v4, v9, :cond_18

    .line 427
    .line 428
    :cond_17
    iget v4, v2, Landroidx/constraintlayout/widget/d;->U:I

    .line 429
    .line 430
    iput v3, v0, Lw/e;->Z:I

    .line 431
    .line 432
    iput v4, v0, Lw/e;->a0:I

    .line 433
    .line 434
    :cond_18
    iget-boolean v3, v2, Landroidx/constraintlayout/widget/d;->a0:Z

    .line 435
    .line 436
    sget-object v4, Lw/d;->l:Lw/d;

    .line 437
    .line 438
    sget-object v5, Lw/d;->k:Lw/d;

    .line 439
    .line 440
    sget-object v6, Lw/d;->n:Lw/d;

    .line 441
    .line 442
    sget-object v7, Lw/d;->m:Lw/d;

    .line 443
    .line 444
    const/4 v8, -0x2

    .line 445
    const/4 v13, 0x0

    .line 446
    if-nez v3, :cond_1b

    .line 447
    .line 448
    iget v3, v2, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    .line 449
    .line 450
    if-ne v3, v9, :cond_1a

    .line 451
    .line 452
    iget-boolean v3, v2, Landroidx/constraintlayout/widget/d;->W:Z

    .line 453
    .line 454
    if-eqz v3, :cond_19

    .line 455
    .line 456
    invoke-virtual {v0, v7}, Lw/e;->K(Lw/d;)V

    .line 457
    .line 458
    .line 459
    goto :goto_e

    .line 460
    :cond_19
    invoke-virtual {v0, v6}, Lw/e;->K(Lw/d;)V

    .line 461
    .line 462
    .line 463
    :goto_e
    invoke-virtual {v0, v10}, Lw/e;->i(I)Lw/c;

    .line 464
    .line 465
    .line 466
    move-result-object v3

    .line 467
    iget v10, v2, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 468
    .line 469
    iput v10, v3, Lw/c;->g:I

    .line 470
    .line 471
    invoke-virtual {v0, v11}, Lw/e;->i(I)Lw/c;

    .line 472
    .line 473
    .line 474
    move-result-object v3

    .line 475
    iget v10, v2, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 476
    .line 477
    iput v10, v3, Lw/c;->g:I

    .line 478
    .line 479
    goto :goto_f

    .line 480
    :cond_1a
    invoke-virtual {v0, v7}, Lw/e;->K(Lw/d;)V

    .line 481
    .line 482
    .line 483
    invoke-virtual {v0, v13}, Lw/e;->M(I)V

    .line 484
    .line 485
    .line 486
    goto :goto_f

    .line 487
    :cond_1b
    invoke-virtual {v0, v5}, Lw/e;->K(Lw/d;)V

    .line 488
    .line 489
    .line 490
    iget v3, v2, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    .line 491
    .line 492
    invoke-virtual {v0, v3}, Lw/e;->M(I)V

    .line 493
    .line 494
    .line 495
    iget v3, v2, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    .line 496
    .line 497
    if-ne v3, v8, :cond_1c

    .line 498
    .line 499
    invoke-virtual {v0, v4}, Lw/e;->K(Lw/d;)V

    .line 500
    .line 501
    .line 502
    :cond_1c
    :goto_f
    iget-boolean v3, v2, Landroidx/constraintlayout/widget/d;->b0:Z

    .line 503
    .line 504
    if-nez v3, :cond_1f

    .line 505
    .line 506
    iget v3, v2, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 507
    .line 508
    if-ne v3, v9, :cond_1e

    .line 509
    .line 510
    iget-boolean v3, v2, Landroidx/constraintlayout/widget/d;->X:Z

    .line 511
    .line 512
    if-eqz v3, :cond_1d

    .line 513
    .line 514
    invoke-virtual {v0, v7}, Lw/e;->L(Lw/d;)V

    .line 515
    .line 516
    .line 517
    goto :goto_10

    .line 518
    :cond_1d
    invoke-virtual {v0, v6}, Lw/e;->L(Lw/d;)V

    .line 519
    .line 520
    .line 521
    :goto_10
    invoke-virtual {v0, v12}, Lw/e;->i(I)Lw/c;

    .line 522
    .line 523
    .line 524
    move-result-object v3

    .line 525
    iget v4, v2, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 526
    .line 527
    iput v4, v3, Lw/c;->g:I

    .line 528
    .line 529
    invoke-virtual {v0, v1}, Lw/e;->i(I)Lw/c;

    .line 530
    .line 531
    .line 532
    move-result-object v1

    .line 533
    iget v3, v2, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 534
    .line 535
    iput v3, v1, Lw/c;->g:I

    .line 536
    .line 537
    goto :goto_11

    .line 538
    :cond_1e
    invoke-virtual {v0, v7}, Lw/e;->L(Lw/d;)V

    .line 539
    .line 540
    .line 541
    invoke-virtual {v0, v13}, Lw/e;->J(I)V

    .line 542
    .line 543
    .line 544
    goto :goto_11

    .line 545
    :cond_1f
    invoke-virtual {v0, v5}, Lw/e;->L(Lw/d;)V

    .line 546
    .line 547
    .line 548
    iget v1, v2, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 549
    .line 550
    invoke-virtual {v0, v1}, Lw/e;->J(I)V

    .line 551
    .line 552
    .line 553
    iget v1, v2, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 554
    .line 555
    if-ne v1, v8, :cond_20

    .line 556
    .line 557
    invoke-virtual {v0, v4}, Lw/e;->L(Lw/d;)V

    .line 558
    .line 559
    .line 560
    :cond_20
    :goto_11
    iget-object v1, v2, Landroidx/constraintlayout/widget/d;->G:Ljava/lang/String;

    .line 561
    .line 562
    const/4 v3, 0x1

    .line 563
    if-eqz v1, :cond_28

    .line 564
    .line 565
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 566
    .line 567
    .line 568
    move-result v4

    .line 569
    if-nez v4, :cond_21

    .line 570
    .line 571
    goto/16 :goto_15

    .line 572
    .line 573
    :cond_21
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 574
    .line 575
    .line 576
    move-result v4

    .line 577
    const/16 v5, 0x2c

    .line 578
    .line 579
    invoke-virtual {v1, v5}, Ljava/lang/String;->indexOf(I)I

    .line 580
    .line 581
    .line 582
    move-result v5

    .line 583
    if-lez v5, :cond_24

    .line 584
    .line 585
    add-int/lit8 v6, v4, -0x1

    .line 586
    .line 587
    if-ge v5, v6, :cond_24

    .line 588
    .line 589
    invoke-virtual {v1, v13, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 590
    .line 591
    .line 592
    move-result-object v6

    .line 593
    const-string v7, "W"

    .line 594
    .line 595
    invoke-virtual {v6, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 596
    .line 597
    .line 598
    move-result v7

    .line 599
    if-eqz v7, :cond_22

    .line 600
    .line 601
    const/4 v9, 0x0

    .line 602
    goto :goto_12

    .line 603
    :cond_22
    const-string v7, "H"

    .line 604
    .line 605
    invoke-virtual {v6, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 606
    .line 607
    .line 608
    move-result v6

    .line 609
    if-eqz v6, :cond_23

    .line 610
    .line 611
    const/4 v9, 0x1

    .line 612
    :cond_23
    :goto_12
    add-int/2addr v5, v3

    .line 613
    goto :goto_13

    .line 614
    :cond_24
    const/4 v5, 0x0

    .line 615
    :goto_13
    const/16 v6, 0x3a

    .line 616
    .line 617
    invoke-virtual {v1, v6}, Ljava/lang/String;->indexOf(I)I

    .line 618
    .line 619
    .line 620
    move-result v6

    .line 621
    if-ltz v6, :cond_26

    .line 622
    .line 623
    sub-int/2addr v4, v3

    .line 624
    if-ge v6, v4, :cond_26

    .line 625
    .line 626
    invoke-virtual {v1, v5, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 627
    .line 628
    .line 629
    move-result-object v4

    .line 630
    add-int/2addr v6, v3

    .line 631
    invoke-virtual {v1, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 632
    .line 633
    .line 634
    move-result-object v1

    .line 635
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 636
    .line 637
    .line 638
    move-result v5

    .line 639
    if-lez v5, :cond_27

    .line 640
    .line 641
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 642
    .line 643
    .line 644
    move-result v5

    .line 645
    if-lez v5, :cond_27

    .line 646
    .line 647
    :try_start_0
    invoke-static {v4}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 648
    .line 649
    .line 650
    move-result v4

    .line 651
    invoke-static {v1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 652
    .line 653
    .line 654
    move-result v1

    .line 655
    cmpl-float v5, v4, v15

    .line 656
    .line 657
    if-lez v5, :cond_27

    .line 658
    .line 659
    cmpl-float v5, v1, v15

    .line 660
    .line 661
    if-lez v5, :cond_27

    .line 662
    .line 663
    if-ne v9, v3, :cond_25

    .line 664
    .line 665
    div-float/2addr v1, v4

    .line 666
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 667
    .line 668
    .line 669
    move-result v4

    .line 670
    goto :goto_14

    .line 671
    :cond_25
    div-float/2addr v4, v1

    .line 672
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 673
    .line 674
    .line 675
    move-result v4
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 676
    goto :goto_14

    .line 677
    :cond_26
    invoke-virtual {v1, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 678
    .line 679
    .line 680
    move-result-object v1

    .line 681
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 682
    .line 683
    .line 684
    move-result v4

    .line 685
    if-lez v4, :cond_27

    .line 686
    .line 687
    :try_start_1
    invoke-static {v1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 688
    .line 689
    .line 690
    move-result v4
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    .line 691
    goto :goto_14

    .line 692
    :catch_0
    nop

    .line 693
    :cond_27
    const/4 v4, 0x0

    .line 694
    :goto_14
    cmpl-float v1, v4, v15

    .line 695
    .line 696
    if-lez v1, :cond_29

    .line 697
    .line 698
    iput v4, v0, Lw/e;->X:F

    .line 699
    .line 700
    iput v9, v0, Lw/e;->Y:I

    .line 701
    .line 702
    goto :goto_16

    .line 703
    :cond_28
    :goto_15
    iput v15, v0, Lw/e;->X:F

    .line 704
    .line 705
    :cond_29
    :goto_16
    iget v1, v2, Landroidx/constraintlayout/widget/d;->H:F

    .line 706
    .line 707
    iget-object v4, v0, Lw/e;->m0:[F

    .line 708
    .line 709
    aput v1, v4, v13

    .line 710
    .line 711
    iget v1, v2, Landroidx/constraintlayout/widget/d;->I:F

    .line 712
    .line 713
    aput v1, v4, v3

    .line 714
    .line 715
    iget v1, v2, Landroidx/constraintlayout/widget/d;->J:I

    .line 716
    .line 717
    iput v1, v0, Lw/e;->k0:I

    .line 718
    .line 719
    iget v1, v2, Landroidx/constraintlayout/widget/d;->K:I

    .line 720
    .line 721
    iput v1, v0, Lw/e;->l0:I

    .line 722
    .line 723
    iget v1, v2, Landroidx/constraintlayout/widget/d;->Z:I

    .line 724
    .line 725
    if-ltz v1, :cond_2a

    .line 726
    .line 727
    const/4 v3, 0x3

    .line 728
    if-gt v1, v3, :cond_2a

    .line 729
    .line 730
    iput v1, v0, Lw/e;->q:I

    .line 731
    .line 732
    :cond_2a
    iget v1, v2, Landroidx/constraintlayout/widget/d;->L:I

    .line 733
    .line 734
    iget v3, v2, Landroidx/constraintlayout/widget/d;->N:I

    .line 735
    .line 736
    iget v4, v2, Landroidx/constraintlayout/widget/d;->P:I

    .line 737
    .line 738
    iget v5, v2, Landroidx/constraintlayout/widget/d;->R:F

    .line 739
    .line 740
    iput v1, v0, Lw/e;->r:I

    .line 741
    .line 742
    iput v3, v0, Lw/e;->u:I

    .line 743
    .line 744
    const v3, 0x7fffffff

    .line 745
    .line 746
    .line 747
    if-ne v4, v3, :cond_2b

    .line 748
    .line 749
    const/4 v4, 0x0

    .line 750
    :cond_2b
    iput v4, v0, Lw/e;->v:I

    .line 751
    .line 752
    iput v5, v0, Lw/e;->w:F

    .line 753
    .line 754
    const/4 v4, 0x2

    .line 755
    const/high16 v6, 0x3f800000    # 1.0f

    .line 756
    .line 757
    cmpl-float v7, v5, v15

    .line 758
    .line 759
    if-lez v7, :cond_2c

    .line 760
    .line 761
    cmpg-float v5, v5, v6

    .line 762
    .line 763
    if-gez v5, :cond_2c

    .line 764
    .line 765
    if-nez v1, :cond_2c

    .line 766
    .line 767
    iput v4, v0, Lw/e;->r:I

    .line 768
    .line 769
    :cond_2c
    iget v1, v2, Landroidx/constraintlayout/widget/d;->M:I

    .line 770
    .line 771
    iget v5, v2, Landroidx/constraintlayout/widget/d;->O:I

    .line 772
    .line 773
    iget v7, v2, Landroidx/constraintlayout/widget/d;->Q:I

    .line 774
    .line 775
    iget v2, v2, Landroidx/constraintlayout/widget/d;->S:F

    .line 776
    .line 777
    iput v1, v0, Lw/e;->s:I

    .line 778
    .line 779
    iput v5, v0, Lw/e;->x:I

    .line 780
    .line 781
    if-ne v7, v3, :cond_2d

    .line 782
    .line 783
    goto :goto_17

    .line 784
    :cond_2d
    move v13, v7

    .line 785
    :goto_17
    iput v13, v0, Lw/e;->y:I

    .line 786
    .line 787
    iput v2, v0, Lw/e;->z:F

    .line 788
    .line 789
    cmpl-float v3, v2, v15

    .line 790
    .line 791
    if-lez v3, :cond_2e

    .line 792
    .line 793
    cmpg-float v2, v2, v6

    .line 794
    .line 795
    if-gez v2, :cond_2e

    .line 796
    .line 797
    if-nez v1, :cond_2e

    .line 798
    .line 799
    iput v4, v0, Lw/e;->s:I

    .line 800
    .line 801
    :cond_2e
    return-void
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
    .line 1341
    .line 1342
    .line 1343
    .line 1344
    .line 1345
    .line 1346
    .line 1347
    .line 1348
    .line 1349
    .line 1350
    .line 1351
    .line 1352
    .line 1353
    .line 1354
    .line 1355
    .line 1356
    .line 1357
    .line 1358
    .line 1359
    .line 1360
    .line 1361
    .line 1362
    .line 1363
    .line 1364
    .line 1365
    .line 1366
    .line 1367
    .line 1368
    .line 1369
    .line 1370
    .line 1371
    .line 1372
    .line 1373
    .line 1374
    .line 1375
    .line 1376
    .line 1377
    .line 1378
    .line 1379
    .line 1380
    .line 1381
    .line 1382
    .line 1383
    .line 1384
    .line 1385
    .line 1386
    .line 1387
    .line 1388
    .line 1389
    .line 1390
    .line 1391
    .line 1392
    .line 1393
    .line 1394
    .line 1395
    .line 1396
    .line 1397
    .line 1398
    .line 1399
    .line 1400
    .line 1401
    .line 1402
    .line 1403
    .line 1404
    .line 1405
    .line 1406
    .line 1407
    .line 1408
    .line 1409
    .line 1410
    .line 1411
    .line 1412
    .line 1413
    .line 1414
    .line 1415
    .line 1416
    .line 1417
    .line 1418
    .line 1419
    .line 1420
    .line 1421
    .line 1422
    .line 1423
    .line 1424
    .line 1425
    .line 1426
    .line 1427
    .line 1428
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    .line 1443
    .line 1444
    .line 1445
    .line 1446
    .line 1447
    .line 1448
    .line 1449
    .line 1450
    .line 1451
    .line 1452
    .line 1453
    .line 1454
    .line 1455
    .line 1456
    .line 1457
    .line 1458
    .line 1459
    .line 1460
    .line 1461
    .line 1462
    .line 1463
    .line 1464
    .line 1465
    .line 1466
    .line 1467
    .line 1468
    .line 1469
    .line 1470
    .line 1471
    .line 1472
    .line 1473
    .line 1474
    .line 1475
    .line 1476
    .line 1477
    .line 1478
    .line 1479
    .line 1480
    .line 1481
    .line 1482
    .line 1483
    .line 1484
    .line 1485
    .line 1486
    .line 1487
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
    .line 1529
    .line 1530
    .line 1531
    .line 1532
    .line 1533
    .line 1534
    .line 1535
    .line 1536
    .line 1537
    .line 1538
    .line 1539
    .line 1540
    .line 1541
    .line 1542
    .line 1543
    .line 1544
    .line 1545
    .line 1546
    .line 1547
    .line 1548
    .line 1549
    .line 1550
    .line 1551
    .line 1552
    .line 1553
    .line 1554
    .line 1555
    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
    .line 1833
    .line 1834
    .line 1835
    .line 1836
    .line 1837
    .line 1838
    .line 1839
    .line 1840
    .line 1841
    .line 1842
    .line 1843
    .line 1844
    .line 1845
    .line 1846
    .line 1847
    .line 1848
    .line 1849
    .line 1850
    .line 1851
    .line 1852
    .line 1853
    .line 1854
    .line 1855
.end method

.method public checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z
    .locals 0

    .line 1
    instance-of p1, p1, Landroidx/constraintlayout/widget/d;

    .line 2
    .line 3
    return p1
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

.method public dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintHelpers:Ljava/util/ArrayList;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-lez v1, :cond_0

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    :goto_0
    if-ge v3, v1, :cond_0

    .line 16
    .line 17
    iget-object v4, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintHelpers:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    check-cast v4, Landroidx/constraintlayout/widget/b;

    .line 24
    .line 25
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    add-int/lit8 v3, v3, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-super/range {p0 .. p1}, Landroid/view/ViewGroup;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/view/View;->isInEditMode()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_3

    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    int-to-float v1, v1

    .line 45
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    int-to-float v3, v3

    .line 50
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    const/4 v5, 0x0

    .line 55
    :goto_1
    if-ge v5, v4, :cond_3

    .line 56
    .line 57
    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    .line 62
    .line 63
    .line 64
    move-result v7

    .line 65
    const/16 v8, 0x8

    .line 66
    .line 67
    if-ne v7, v8, :cond_1

    .line 68
    .line 69
    goto/16 :goto_2

    .line 70
    .line 71
    :cond_1
    invoke-virtual {v6}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    if-eqz v6, :cond_2

    .line 76
    .line 77
    instance-of v7, v6, Ljava/lang/String;

    .line 78
    .line 79
    if-eqz v7, :cond_2

    .line 80
    .line 81
    check-cast v6, Ljava/lang/String;

    .line 82
    .line 83
    const-string v7, ","

    .line 84
    .line 85
    invoke-virtual {v6, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    array-length v7, v6

    .line 90
    const/4 v8, 0x4

    .line 91
    if-ne v7, v8, :cond_2

    .line 92
    .line 93
    aget-object v7, v6, v2

    .line 94
    .line 95
    invoke-static {v7}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 96
    .line 97
    .line 98
    move-result v7

    .line 99
    const/4 v8, 0x1

    .line 100
    aget-object v8, v6, v8

    .line 101
    .line 102
    invoke-static {v8}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 103
    .line 104
    .line 105
    move-result v8

    .line 106
    const/4 v9, 0x2

    .line 107
    aget-object v9, v6, v9

    .line 108
    .line 109
    invoke-static {v9}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 110
    .line 111
    .line 112
    move-result v9

    .line 113
    const/4 v10, 0x3

    .line 114
    aget-object v6, v6, v10

    .line 115
    .line 116
    invoke-static {v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 117
    .line 118
    .line 119
    move-result v6

    .line 120
    int-to-float v7, v7

    .line 121
    const/high16 v10, 0x44870000    # 1080.0f

    .line 122
    .line 123
    div-float/2addr v7, v10

    .line 124
    mul-float v7, v7, v1

    .line 125
    .line 126
    float-to-int v7, v7

    .line 127
    int-to-float v8, v8

    .line 128
    const/high16 v11, 0x44f00000    # 1920.0f

    .line 129
    .line 130
    div-float/2addr v8, v11

    .line 131
    mul-float v8, v8, v3

    .line 132
    .line 133
    float-to-int v8, v8

    .line 134
    int-to-float v9, v9

    .line 135
    div-float/2addr v9, v10

    .line 136
    mul-float v9, v9, v1

    .line 137
    .line 138
    float-to-int v9, v9

    .line 139
    int-to-float v6, v6

    .line 140
    div-float/2addr v6, v11

    .line 141
    mul-float v6, v6, v3

    .line 142
    .line 143
    float-to-int v6, v6

    .line 144
    new-instance v15, Landroid/graphics/Paint;

    .line 145
    .line 146
    invoke-direct {v15}, Landroid/graphics/Paint;-><init>()V

    .line 147
    .line 148
    .line 149
    const/high16 v10, -0x10000

    .line 150
    .line 151
    invoke-virtual {v15, v10}, Landroid/graphics/Paint;->setColor(I)V

    .line 152
    .line 153
    .line 154
    int-to-float v11, v7

    .line 155
    int-to-float v12, v8

    .line 156
    add-int/2addr v7, v9

    .line 157
    int-to-float v13, v7

    .line 158
    move v14, v12

    .line 159
    move-object/from16 v10, p1

    .line 160
    .line 161
    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 162
    .line 163
    .line 164
    move v7, v11

    .line 165
    add-int/2addr v8, v6

    .line 166
    int-to-float v14, v8

    .line 167
    move v11, v13

    .line 168
    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 169
    .line 170
    .line 171
    move v6, v12

    .line 172
    move v12, v14

    .line 173
    move v13, v7

    .line 174
    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 175
    .line 176
    .line 177
    move v7, v11

    .line 178
    move v11, v13

    .line 179
    move v14, v6

    .line 180
    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 181
    .line 182
    .line 183
    move/from16 v16, v14

    .line 184
    .line 185
    move v14, v12

    .line 186
    move/from16 v12, v16

    .line 187
    .line 188
    const v6, -0xff0100

    .line 189
    .line 190
    .line 191
    invoke-virtual {v15, v6}, Landroid/graphics/Paint;->setColor(I)V

    .line 192
    .line 193
    .line 194
    move v13, v7

    .line 195
    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 196
    .line 197
    .line 198
    move/from16 v16, v14

    .line 199
    .line 200
    move v14, v12

    .line 201
    move/from16 v12, v16

    .line 202
    .line 203
    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 204
    .line 205
    .line 206
    :cond_2
    :goto_2
    add-int/lit8 v5, v5, 0x1

    .line 207
    .line 208
    goto/16 :goto_1

    .line 209
    .line 210
    :cond_3
    return-void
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

.method public dynamicUpdateConstraints(II)Z
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mModifiers:Ljava/util/ArrayList;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto :goto_1

    .line 7
    :cond_0
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 8
    .line 9
    .line 10
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mModifiers:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    const/4 v0, 0x0

    .line 20
    :goto_0
    if-ge v0, p2, :cond_3

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    if-nez v2, :cond_2

    .line 29
    .line 30
    iget-object v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 31
    .line 32
    iget-object v2, v2, Lw/f;->t0:Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-nez v3, :cond_1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Lw/e;

    .line 50
    .line 51
    iget-object p1, p1, Lw/e;->g0:Landroid/view/View;

    .line 52
    .line 53
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Landroidx/constraintlayout/widget/d;

    .line 61
    .line 62
    const/4 p1, 0x0

    .line 63
    throw p1

    .line 64
    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    .line 65
    .line 66
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 67
    .line 68
    .line 69
    throw p1

    .line 70
    :cond_3
    :goto_1
    return v1
    .line 71
    .line 72
    .line 73
.end method

.method public fillMetrics(Lu/d;)V
    .locals 0

    .line 1
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 2
    .line 3
    iget-object p1, p1, Lw/f;->z0:Lu/c;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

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

.method public forceLayout()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mDirtyHierarchy:Z

    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureWidth:I

    .line 6
    .line 7
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureHeight:I

    .line 8
    .line 9
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureWidthSize:I

    .line 10
    .line 11
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureHeightSize:I

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureWidthMode:I

    .line 15
    .line 16
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureHeightMode:I

    .line 17
    .line 18
    invoke-super {p0}, Landroid/view/ViewGroup;->forceLayout()V

    .line 19
    .line 20
    .line 21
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
.end method

.method public bridge synthetic generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->generateDefaultLayoutParams()Landroidx/constraintlayout/widget/d;

    move-result-object v0

    return-object v0
.end method

.method public generateDefaultLayoutParams()Landroidx/constraintlayout/widget/d;
    .locals 2

    .line 2
    new-instance v0, Landroidx/constraintlayout/widget/d;

    const/4 v1, -0x2

    invoke-direct {v0, v1, v1}, Landroidx/constraintlayout/widget/d;-><init>(II)V

    return-object v0
.end method

.method public bridge synthetic generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->generateLayoutParams(Landroid/util/AttributeSet;)Landroidx/constraintlayout/widget/d;

    move-result-object p1

    return-object p1
.end method

.method public generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    .line 3
    new-instance v0, Landroidx/constraintlayout/widget/d;

    invoke-direct {v0, p1}, Landroidx/constraintlayout/widget/d;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0
.end method

.method public generateLayoutParams(Landroid/util/AttributeSet;)Landroidx/constraintlayout/widget/d;
    .locals 2

    .line 2
    new-instance v0, Landroidx/constraintlayout/widget/d;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Landroidx/constraintlayout/widget/d;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-object v0
.end method

.method public getDesignInformation(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    instance-of p1, p2, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    check-cast p2, Ljava/lang/String;

    .line 8
    .line 9
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mDesignIds:Ljava/util/HashMap;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mDesignIds:Ljava/util/HashMap;

    .line 20
    .line 21
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    return-object p1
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

.method public getMaxHeight()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMaxHeight:I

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

.method public getMaxWidth()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMaxWidth:I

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

.method public getMinHeight()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMinHeight:I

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

.method public getMinWidth()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMinWidth:I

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

.method public getOptimizationLevel()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 2
    .line 3
    iget v0, v0, Lw/f;->G0:I

    .line 4
    .line 5
    return v0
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

.method public getSceneString()Ljava/lang/String;
    .locals 8

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 7
    .line 8
    iget-object v1, v1, Lw/e;->j:Ljava/lang/String;

    .line 9
    .line 10
    const/4 v2, -0x1

    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eq v1, v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v3, v1}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget-object v3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 32
    .line 33
    iput-object v1, v3, Lw/e;->j:Ljava/lang/String;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 37
    .line 38
    const-string v3, "parent"

    .line 39
    .line 40
    iput-object v3, v1, Lw/e;->j:Ljava/lang/String;

    .line 41
    .line 42
    :cond_1
    :goto_0
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 43
    .line 44
    iget-object v3, v1, Lw/e;->j0:Ljava/lang/String;

    .line 45
    .line 46
    if-nez v3, :cond_2

    .line 47
    .line 48
    iget-object v3, v1, Lw/e;->j:Ljava/lang/String;

    .line 49
    .line 50
    iput-object v3, v1, Lw/e;->j0:Ljava/lang/String;

    .line 51
    .line 52
    :cond_2
    iget-object v1, v1, Lw/f;->t0:Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    const/4 v4, 0x0

    .line 59
    :cond_3
    :goto_1
    if-ge v4, v3, :cond_5

    .line 60
    .line 61
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    add-int/lit8 v4, v4, 0x1

    .line 66
    .line 67
    check-cast v5, Lw/e;

    .line 68
    .line 69
    iget-object v6, v5, Lw/e;->g0:Landroid/view/View;

    .line 70
    .line 71
    if-eqz v6, :cond_3

    .line 72
    .line 73
    iget-object v7, v5, Lw/e;->j:Ljava/lang/String;

    .line 74
    .line 75
    if-nez v7, :cond_4

    .line 76
    .line 77
    invoke-virtual {v6}, Landroid/view/View;->getId()I

    .line 78
    .line 79
    .line 80
    move-result v6

    .line 81
    if-eq v6, v2, :cond_4

    .line 82
    .line 83
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 84
    .line 85
    .line 86
    move-result-object v7

    .line 87
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    invoke-virtual {v7, v6}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    iput-object v6, v5, Lw/e;->j:Ljava/lang/String;

    .line 96
    .line 97
    :cond_4
    iget-object v6, v5, Lw/e;->j0:Ljava/lang/String;

    .line 98
    .line 99
    if-nez v6, :cond_3

    .line 100
    .line 101
    iget-object v6, v5, Lw/e;->j:Ljava/lang/String;

    .line 102
    .line 103
    iput-object v6, v5, Lw/e;->j0:Ljava/lang/String;

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_5
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 107
    .line 108
    invoke-virtual {v1, v0}, Lw/f;->n(Ljava/lang/StringBuilder;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    return-object v0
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

.method public getViewById(I)Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mChildrenByIds:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroid/view/View;

    .line 8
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

.method public final getViewWidget(Landroid/view/View;)Lw/e;
    .locals 1

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    if-eqz p1, :cond_2

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    instance-of v0, v0, Landroidx/constraintlayout/widget/d;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Landroidx/constraintlayout/widget/d;

    .line 21
    .line 22
    iget-object p1, p1, Landroidx/constraintlayout/widget/d;->p0:Lw/e;

    .line 23
    .line 24
    return-object p1

    .line 25
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/widget/ConstraintLayout;->generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    instance-of v0, v0, Landroidx/constraintlayout/widget/d;

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Landroidx/constraintlayout/widget/d;

    .line 49
    .line 50
    iget-object p1, p1, Landroidx/constraintlayout/widget/d;->p0:Lw/e;

    .line 51
    .line 52
    return-object p1

    .line 53
    :cond_2
    const/4 p1, 0x0

    .line 54
    return-object p1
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

.method public isRtl()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v0, v0, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 10
    .line 11
    const/high16 v1, 0x400000

    .line 12
    .line 13
    and-int/2addr v0, v1

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x1

    .line 21
    if-ne v1, v0, :cond_0

    .line 22
    .line 23
    return v1

    .line 24
    :cond_0
    const/4 v0, 0x0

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

.method public loadLayoutDescription(I)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    :try_start_0
    new-instance v1, Landroidx/constraintlayout/widget/i;

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-direct {v1, v2, p0, p1}, Landroidx/constraintlayout/widget/i;-><init>(Landroid/content/Context;Landroidx/constraintlayout/widget/ConstraintLayout;I)V

    .line 11
    .line 12
    .line 13
    iput-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintLayoutSpec:Landroidx/constraintlayout/widget/i;
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    return-void

    .line 16
    :catch_0
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintLayoutSpec:Landroidx/constraintlayout/widget/i;

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintLayoutSpec:Landroidx/constraintlayout/widget/i;

    .line 20
    .line 21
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

.method public onLayout(ZIIII)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const/4 p3, 0x0

    .line 10
    const/4 p4, 0x0

    .line 11
    :goto_0
    if-ge p4, p1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0, p4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p5

    .line 17
    invoke-virtual {p5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroidx/constraintlayout/widget/d;

    .line 22
    .line 23
    iget-object v1, v0, Landroidx/constraintlayout/widget/d;->p0:Lw/e;

    .line 24
    .line 25
    invoke-virtual {p5}, Landroid/view/View;->getVisibility()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const/16 v3, 0x8

    .line 30
    .line 31
    if-ne v2, v3, :cond_0

    .line 32
    .line 33
    iget-boolean v2, v0, Landroidx/constraintlayout/widget/d;->d0:Z

    .line 34
    .line 35
    if-nez v2, :cond_0

    .line 36
    .line 37
    iget-boolean v0, v0, Landroidx/constraintlayout/widget/d;->e0:Z

    .line 38
    .line 39
    if-nez v0, :cond_0

    .line 40
    .line 41
    if-nez p2, :cond_0

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_0
    invoke-virtual {v1}, Lw/e;->r()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    invoke-virtual {v1}, Lw/e;->s()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    invoke-virtual {v1}, Lw/e;->q()I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    add-int/2addr v3, v0

    .line 57
    invoke-virtual {v1}, Lw/e;->k()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    add-int/2addr v1, v2

    .line 62
    invoke-virtual {p5, v0, v2, v3, v1}, Landroid/view/View;->layout(IIII)V

    .line 63
    .line 64
    .line 65
    :goto_1
    add-int/lit8 p4, p4, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintHelpers:Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-lez p1, :cond_2

    .line 75
    .line 76
    :goto_2
    if-ge p3, p1, :cond_2

    .line 77
    .line 78
    iget-object p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintHelpers:Ljava/util/ArrayList;

    .line 79
    .line 80
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    check-cast p2, Landroidx/constraintlayout/widget/b;

    .line 85
    .line 86
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    add-int/lit8 p3, p3, 0x1

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_2
    return-void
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

.method public onMeasure(II)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v6, p1

    .line 4
    .line 5
    move/from16 v7, p2

    .line 6
    .line 7
    iget-boolean v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mDirtyHierarchy:Z

    .line 8
    .line 9
    invoke-virtual/range {p0 .. p2}, Landroidx/constraintlayout/widget/ConstraintLayout;->dynamicUpdateConstraints(II)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    or-int/2addr v1, v2

    .line 14
    iput-boolean v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mDirtyHierarchy:Z

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x1

    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const/4 v4, 0x0

    .line 25
    :goto_0
    if-ge v4, v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v0, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    invoke-virtual {v5}, Landroid/view/View;->isLayoutRequested()Z

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-eqz v5, :cond_0

    .line 36
    .line 37
    iput-boolean v3, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mDirtyHierarchy:Z

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    :goto_1
    iput v6, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mOnMeasureWidthMeasureSpec:I

    .line 44
    .line 45
    iput v7, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mOnMeasureHeightMeasureSpec:I

    .line 46
    .line 47
    iget-object v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 48
    .line 49
    invoke-virtual {v0}, Landroidx/constraintlayout/widget/ConstraintLayout;->isRtl()Z

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    iput-boolean v4, v1, Lw/f;->y0:Z

    .line 54
    .line 55
    iget-boolean v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mDirtyHierarchy:Z

    .line 56
    .line 57
    if-eqz v1, :cond_19

    .line 58
    .line 59
    iput-boolean v2, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mDirtyHierarchy:Z

    .line 60
    .line 61
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    const/4 v4, 0x0

    .line 66
    :goto_2
    if-ge v4, v1, :cond_3

    .line 67
    .line 68
    invoke-virtual {v0, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    invoke-virtual {v5}, Landroid/view/View;->isLayoutRequested()Z

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    if-eqz v5, :cond_2

    .line 77
    .line 78
    const/4 v8, 0x1

    .line 79
    goto :goto_3

    .line 80
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_3
    const/4 v8, 0x0

    .line 84
    :goto_3
    if-eqz v8, :cond_18

    .line 85
    .line 86
    invoke-virtual {v0}, Landroid/view/View;->isInEditMode()Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 91
    .line 92
    .line 93
    move-result v9

    .line 94
    const/4 v3, 0x0

    .line 95
    :goto_4
    if-ge v3, v9, :cond_5

    .line 96
    .line 97
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    invoke-virtual {v0, v4}, Landroidx/constraintlayout/widget/ConstraintLayout;->getViewWidget(Landroid/view/View;)Lw/e;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    if-nez v4, :cond_4

    .line 106
    .line 107
    goto :goto_5

    .line 108
    :cond_4
    invoke-virtual {v4}, Lw/e;->C()V

    .line 109
    .line 110
    .line 111
    :goto_5
    add-int/lit8 v3, v3, 0x1

    .line 112
    .line 113
    goto :goto_4

    .line 114
    :cond_5
    const/4 v3, 0x0

    .line 115
    const/4 v4, -0x1

    .line 116
    if-eqz v1, :cond_b

    .line 117
    .line 118
    const/4 v5, 0x0

    .line 119
    :goto_6
    if-ge v5, v9, :cond_b

    .line 120
    .line 121
    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 122
    .line 123
    .line 124
    move-result-object v10

    .line 125
    :try_start_0
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 126
    .line 127
    .line 128
    move-result-object v11

    .line 129
    invoke-virtual {v10}, Landroid/view/View;->getId()I

    .line 130
    .line 131
    .line 132
    move-result v12

    .line 133
    invoke-virtual {v11, v12}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v11

    .line 137
    invoke-virtual {v10}, Landroid/view/View;->getId()I

    .line 138
    .line 139
    .line 140
    move-result v12

    .line 141
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 142
    .line 143
    .line 144
    move-result-object v12

    .line 145
    invoke-virtual {v0, v2, v11, v12}, Landroidx/constraintlayout/widget/ConstraintLayout;->setDesignInformation(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    const/16 v12, 0x2f

    .line 149
    .line 150
    invoke-virtual {v11, v12}, Ljava/lang/String;->indexOf(I)I

    .line 151
    .line 152
    .line 153
    move-result v12

    .line 154
    if-eq v12, v4, :cond_6

    .line 155
    .line 156
    add-int/lit8 v12, v12, 0x1

    .line 157
    .line 158
    invoke-virtual {v11, v12}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v11

    .line 162
    :cond_6
    invoke-virtual {v10}, Landroid/view/View;->getId()I

    .line 163
    .line 164
    .line 165
    move-result v10

    .line 166
    if-nez v10, :cond_7

    .line 167
    .line 168
    iget-object v10, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 169
    .line 170
    goto :goto_7

    .line 171
    :cond_7
    iget-object v12, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mChildrenByIds:Landroid/util/SparseArray;

    .line 172
    .line 173
    invoke-virtual {v12, v10}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v12

    .line 177
    check-cast v12, Landroid/view/View;

    .line 178
    .line 179
    if-nez v12, :cond_8

    .line 180
    .line 181
    invoke-virtual {v0, v10}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 182
    .line 183
    .line 184
    move-result-object v12

    .line 185
    if-eqz v12, :cond_8

    .line 186
    .line 187
    if-eq v12, v0, :cond_8

    .line 188
    .line 189
    invoke-virtual {v12}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 190
    .line 191
    .line 192
    move-result-object v10

    .line 193
    if-ne v10, v0, :cond_8

    .line 194
    .line 195
    invoke-virtual {v0, v12}, Landroidx/constraintlayout/widget/ConstraintLayout;->onViewAdded(Landroid/view/View;)V

    .line 196
    .line 197
    .line 198
    :cond_8
    if-ne v12, v0, :cond_9

    .line 199
    .line 200
    iget-object v10, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 201
    .line 202
    goto :goto_7

    .line 203
    :cond_9
    if-nez v12, :cond_a

    .line 204
    .line 205
    move-object v10, v3

    .line 206
    goto :goto_7

    .line 207
    :cond_a
    invoke-virtual {v12}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 208
    .line 209
    .line 210
    move-result-object v10

    .line 211
    check-cast v10, Landroidx/constraintlayout/widget/d;

    .line 212
    .line 213
    iget-object v10, v10, Landroidx/constraintlayout/widget/d;->p0:Lw/e;

    .line 214
    .line 215
    :goto_7
    iput-object v11, v10, Lw/e;->j0:Ljava/lang/String;
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 216
    .line 217
    :catch_0
    add-int/lit8 v5, v5, 0x1

    .line 218
    .line 219
    goto :goto_6

    .line 220
    :cond_b
    iget v5, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintSetId:I

    .line 221
    .line 222
    if-eq v5, v4, :cond_c

    .line 223
    .line 224
    const/4 v4, 0x0

    .line 225
    :goto_8
    if-ge v4, v9, :cond_c

    .line 226
    .line 227
    invoke-virtual {v0, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 228
    .line 229
    .line 230
    move-result-object v5

    .line 231
    invoke-virtual {v5}, Landroid/view/View;->getId()I

    .line 232
    .line 233
    .line 234
    add-int/lit8 v4, v4, 0x1

    .line 235
    .line 236
    goto :goto_8

    .line 237
    :cond_c
    iget-object v4, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintSet:Landroidx/constraintlayout/widget/p;

    .line 238
    .line 239
    if-eqz v4, :cond_d

    .line 240
    .line 241
    invoke-virtual {v4, v0}, Landroidx/constraintlayout/widget/p;->c(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    .line 242
    .line 243
    .line 244
    :cond_d
    iget-object v4, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 245
    .line 246
    iget-object v4, v4, Lw/f;->t0:Ljava/util/ArrayList;

    .line 247
    .line 248
    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V

    .line 249
    .line 250
    .line 251
    iget-object v4, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintHelpers:Ljava/util/ArrayList;

    .line 252
    .line 253
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 254
    .line 255
    .line 256
    move-result v4

    .line 257
    if-lez v4, :cond_13

    .line 258
    .line 259
    const/4 v5, 0x0

    .line 260
    :goto_9
    if-ge v5, v4, :cond_13

    .line 261
    .line 262
    iget-object v10, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintHelpers:Ljava/util/ArrayList;

    .line 263
    .line 264
    invoke-virtual {v10, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v10

    .line 268
    check-cast v10, Landroidx/constraintlayout/widget/b;

    .line 269
    .line 270
    invoke-virtual {v10}, Landroid/view/View;->isInEditMode()Z

    .line 271
    .line 272
    .line 273
    move-result v11

    .line 274
    if-eqz v11, :cond_e

    .line 275
    .line 276
    iget-object v11, v10, Landroidx/constraintlayout/widget/b;->o:Ljava/lang/String;

    .line 277
    .line 278
    invoke-virtual {v10, v11}, Landroidx/constraintlayout/widget/b;->setIds(Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    :cond_e
    iget-object v11, v10, Landroidx/constraintlayout/widget/b;->n:Lw/a;

    .line 282
    .line 283
    if-nez v11, :cond_f

    .line 284
    .line 285
    goto :goto_b

    .line 286
    :cond_f
    iput v2, v11, Lw/i;->u0:I

    .line 287
    .line 288
    iget-object v11, v11, Lw/i;->t0:[Lw/e;

    .line 289
    .line 290
    invoke-static {v11, v3}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 291
    .line 292
    .line 293
    const/4 v11, 0x0

    .line 294
    :goto_a
    iget v12, v10, Landroidx/constraintlayout/widget/b;->l:I

    .line 295
    .line 296
    if-ge v11, v12, :cond_12

    .line 297
    .line 298
    iget-object v12, v10, Landroidx/constraintlayout/widget/b;->k:[I

    .line 299
    .line 300
    aget v12, v12, v11

    .line 301
    .line 302
    invoke-virtual {v0, v12}, Landroidx/constraintlayout/widget/ConstraintLayout;->getViewById(I)Landroid/view/View;

    .line 303
    .line 304
    .line 305
    move-result-object v13

    .line 306
    if-nez v13, :cond_10

    .line 307
    .line 308
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 309
    .line 310
    .line 311
    move-result-object v12

    .line 312
    iget-object v14, v10, Landroidx/constraintlayout/widget/b;->q:Ljava/util/HashMap;

    .line 313
    .line 314
    invoke-virtual {v14, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v12

    .line 318
    check-cast v12, Ljava/lang/String;

    .line 319
    .line 320
    invoke-virtual {v10, v0, v12}, Landroidx/constraintlayout/widget/b;->d(Landroidx/constraintlayout/widget/ConstraintLayout;Ljava/lang/String;)I

    .line 321
    .line 322
    .line 323
    move-result v15

    .line 324
    if-eqz v15, :cond_10

    .line 325
    .line 326
    iget-object v13, v10, Landroidx/constraintlayout/widget/b;->k:[I

    .line 327
    .line 328
    aput v15, v13, v11

    .line 329
    .line 330
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 331
    .line 332
    .line 333
    move-result-object v13

    .line 334
    invoke-virtual {v14, v13, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    invoke-virtual {v0, v15}, Landroidx/constraintlayout/widget/ConstraintLayout;->getViewById(I)Landroid/view/View;

    .line 338
    .line 339
    .line 340
    move-result-object v13

    .line 341
    :cond_10
    if-eqz v13, :cond_11

    .line 342
    .line 343
    iget-object v12, v10, Landroidx/constraintlayout/widget/b;->n:Lw/a;

    .line 344
    .line 345
    invoke-virtual {v0, v13}, Landroidx/constraintlayout/widget/ConstraintLayout;->getViewWidget(Landroid/view/View;)Lw/e;

    .line 346
    .line 347
    .line 348
    move-result-object v13

    .line 349
    invoke-virtual {v12, v13}, Lw/i;->P(Lw/e;)V

    .line 350
    .line 351
    .line 352
    :cond_11
    add-int/lit8 v11, v11, 0x1

    .line 353
    .line 354
    goto :goto_a

    .line 355
    :cond_12
    iget-object v10, v10, Landroidx/constraintlayout/widget/b;->n:Lw/a;

    .line 356
    .line 357
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 358
    .line 359
    .line 360
    :goto_b
    add-int/lit8 v5, v5, 0x1

    .line 361
    .line 362
    goto :goto_9

    .line 363
    :cond_13
    const/4 v3, 0x0

    .line 364
    :goto_c
    if-ge v3, v9, :cond_14

    .line 365
    .line 366
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 367
    .line 368
    .line 369
    add-int/lit8 v3, v3, 0x1

    .line 370
    .line 371
    goto :goto_c

    .line 372
    :cond_14
    iget-object v3, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mTempMapIdToWidget:Landroid/util/SparseArray;

    .line 373
    .line 374
    invoke-virtual {v3}, Landroid/util/SparseArray;->clear()V

    .line 375
    .line 376
    .line 377
    iget-object v3, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mTempMapIdToWidget:Landroid/util/SparseArray;

    .line 378
    .line 379
    iget-object v4, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 380
    .line 381
    invoke-virtual {v3, v2, v4}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 382
    .line 383
    .line 384
    iget-object v3, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mTempMapIdToWidget:Landroid/util/SparseArray;

    .line 385
    .line 386
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 387
    .line 388
    .line 389
    move-result v4

    .line 390
    iget-object v5, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 391
    .line 392
    invoke-virtual {v3, v4, v5}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 393
    .line 394
    .line 395
    const/4 v3, 0x0

    .line 396
    :goto_d
    if-ge v3, v9, :cond_15

    .line 397
    .line 398
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 399
    .line 400
    .line 401
    move-result-object v4

    .line 402
    invoke-virtual {v0, v4}, Landroidx/constraintlayout/widget/ConstraintLayout;->getViewWidget(Landroid/view/View;)Lw/e;

    .line 403
    .line 404
    .line 405
    move-result-object v5

    .line 406
    iget-object v10, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mTempMapIdToWidget:Landroid/util/SparseArray;

    .line 407
    .line 408
    invoke-virtual {v4}, Landroid/view/View;->getId()I

    .line 409
    .line 410
    .line 411
    move-result v4

    .line 412
    invoke-virtual {v10, v4, v5}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 413
    .line 414
    .line 415
    add-int/lit8 v3, v3, 0x1

    .line 416
    .line 417
    goto :goto_d

    .line 418
    :cond_15
    const/4 v10, 0x0

    .line 419
    :goto_e
    if-ge v10, v9, :cond_18

    .line 420
    .line 421
    invoke-virtual {v0, v10}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 422
    .line 423
    .line 424
    move-result-object v2

    .line 425
    invoke-virtual {v0, v2}, Landroidx/constraintlayout/widget/ConstraintLayout;->getViewWidget(Landroid/view/View;)Lw/e;

    .line 426
    .line 427
    .line 428
    move-result-object v3

    .line 429
    if-nez v3, :cond_16

    .line 430
    .line 431
    goto :goto_f

    .line 432
    :cond_16
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 433
    .line 434
    .line 435
    move-result-object v4

    .line 436
    check-cast v4, Landroidx/constraintlayout/widget/d;

    .line 437
    .line 438
    iget-object v5, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 439
    .line 440
    iget-object v11, v5, Lw/f;->t0:Ljava/util/ArrayList;

    .line 441
    .line 442
    invoke-virtual {v11, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 443
    .line 444
    .line 445
    iget-object v11, v3, Lw/e;->U:Lw/e;

    .line 446
    .line 447
    if-eqz v11, :cond_17

    .line 448
    .line 449
    check-cast v11, Lw/f;

    .line 450
    .line 451
    iget-object v11, v11, Lw/f;->t0:Ljava/util/ArrayList;

    .line 452
    .line 453
    invoke-virtual {v11, v3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 454
    .line 455
    .line 456
    invoke-virtual {v3}, Lw/e;->C()V

    .line 457
    .line 458
    .line 459
    :cond_17
    iput-object v5, v3, Lw/e;->U:Lw/e;

    .line 460
    .line 461
    iget-object v5, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mTempMapIdToWidget:Landroid/util/SparseArray;

    .line 462
    .line 463
    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/widget/ConstraintLayout;->applyConstraintsFromLayoutParams(ZLandroid/view/View;Lw/e;Landroidx/constraintlayout/widget/d;Landroid/util/SparseArray;)V

    .line 464
    .line 465
    .line 466
    :goto_f
    add-int/lit8 v10, v10, 0x1

    .line 467
    .line 468
    goto :goto_e

    .line 469
    :cond_18
    if-eqz v8, :cond_19

    .line 470
    .line 471
    iget-object v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 472
    .line 473
    iget-object v2, v1, Lw/f;->u0:Lt1/b;

    .line 474
    .line 475
    invoke-virtual {v2, v1}, Lt1/b;->e(Lw/f;)V

    .line 476
    .line 477
    .line 478
    :cond_19
    iget-object v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 479
    .line 480
    iget-object v1, v1, Lw/f;->z0:Lu/c;

    .line 481
    .line 482
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 483
    .line 484
    .line 485
    iget-object v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 486
    .line 487
    iget v2, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mOptimizationLevel:I

    .line 488
    .line 489
    invoke-virtual {v0, v1, v2, v6, v7}, Landroidx/constraintlayout/widget/ConstraintLayout;->resolveSystem(Lw/f;III)V

    .line 490
    .line 491
    .line 492
    iget-object v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 493
    .line 494
    invoke-virtual {v1}, Lw/e;->q()I

    .line 495
    .line 496
    .line 497
    move-result v3

    .line 498
    iget-object v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 499
    .line 500
    invoke-virtual {v1}, Lw/e;->k()I

    .line 501
    .line 502
    .line 503
    move-result v4

    .line 504
    iget-object v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 505
    .line 506
    iget-boolean v5, v1, Lw/f;->H0:Z

    .line 507
    .line 508
    iget-boolean v1, v1, Lw/f;->I0:Z

    .line 509
    .line 510
    move v2, v6

    .line 511
    move v6, v1

    .line 512
    move v1, v2

    .line 513
    move v2, v7

    .line 514
    invoke-virtual/range {v0 .. v6}, Landroidx/constraintlayout/widget/ConstraintLayout;->resolveMeasuredDimension(IIIIZZ)V

    .line 515
    .line 516
    .line 517
    return-void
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
.end method

.method public onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->isAttachedToWindow()Z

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

.method public onViewAdded(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onViewAdded(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->getViewWidget(Landroid/view/View;)Lw/e;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    instance-of v1, p1, Landroidx/constraintlayout/widget/Guideline;

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    instance-of v0, v0, Lw/h;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroidx/constraintlayout/widget/d;

    .line 22
    .line 23
    new-instance v1, Lw/h;

    .line 24
    .line 25
    invoke-direct {v1}, Lw/h;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v1, v0, Landroidx/constraintlayout/widget/d;->p0:Lw/e;

    .line 29
    .line 30
    iput-boolean v2, v0, Landroidx/constraintlayout/widget/d;->d0:Z

    .line 31
    .line 32
    iget v0, v0, Landroidx/constraintlayout/widget/d;->V:I

    .line 33
    .line 34
    invoke-virtual {v1, v0}, Lw/h;->Q(I)V

    .line 35
    .line 36
    .line 37
    :cond_0
    instance-of v0, p1, Landroidx/constraintlayout/widget/b;

    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    move-object v0, p1

    .line 42
    check-cast v0, Landroidx/constraintlayout/widget/b;

    .line 43
    .line 44
    invoke-virtual {v0}, Landroidx/constraintlayout/widget/b;->f()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Landroidx/constraintlayout/widget/d;

    .line 52
    .line 53
    iput-boolean v2, v1, Landroidx/constraintlayout/widget/d;->e0:Z

    .line 54
    .line 55
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintHelpers:Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-nez v1, :cond_1

    .line 62
    .line 63
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintHelpers:Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    :cond_1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mChildrenByIds:Landroid/util/SparseArray;

    .line 69
    .line 70
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    invoke-virtual {v0, v1, p1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    iput-boolean v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mDirtyHierarchy:Z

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

.method public onViewRemoved(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onViewRemoved(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mChildrenByIds:Landroid/util/SparseArray;

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->remove(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->getViewWidget(Landroid/view/View;)Lw/e;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 18
    .line 19
    iget-object v1, v1, Lw/f;->t0:Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Lw/e;->C()V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintHelpers:Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    const/4 p1, 0x1

    .line 33
    iput-boolean p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mDirtyHierarchy:Z

    .line 34
    .line 35
    return-void
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public parseLayoutDescription(I)V
    .locals 2

    .line 1
    new-instance v0, Landroidx/constraintlayout/widget/i;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1, p0, p1}, Landroidx/constraintlayout/widget/i;-><init>(Landroid/content/Context;Landroidx/constraintlayout/widget/ConstraintLayout;I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintLayoutSpec:Landroidx/constraintlayout/widget/i;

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

.method public removeValueModifier(Landroidx/constraintlayout/widget/f;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mModifiers:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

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

.method public requestLayout()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mDirtyHierarchy:Z

    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureWidth:I

    .line 6
    .line 7
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureHeight:I

    .line 8
    .line 9
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureWidthSize:I

    .line 10
    .line 11
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureHeightSize:I

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureWidthMode:I

    .line 15
    .line 16
    iput v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureHeightMode:I

    .line 17
    .line 18
    invoke-super {p0}, Landroid/view/ViewGroup;->requestLayout()V

    .line 19
    .line 20
    .line 21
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
.end method

.method public resolveMeasuredDimension(IIIIZZ)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMeasurer:Landroidx/constraintlayout/widget/e;

    .line 2
    .line 3
    iget v1, v0, Landroidx/constraintlayout/widget/e;->e:I

    .line 4
    .line 5
    iget v0, v0, Landroidx/constraintlayout/widget/e;->d:I

    .line 6
    .line 7
    add-int/2addr p3, v0

    .line 8
    add-int/2addr p4, v1

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-static {p3, p1, v0}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    invoke-static {p4, p2, v0}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    const p3, 0xffffff

    .line 19
    .line 20
    .line 21
    and-int/2addr p1, p3

    .line 22
    and-int/2addr p2, p3

    .line 23
    iget p3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMaxWidth:I

    .line 24
    .line 25
    invoke-static {p3, p1}, Ljava/lang/Math;->min(II)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iget p3, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMaxHeight:I

    .line 30
    .line 31
    invoke-static {p3, p2}, Ljava/lang/Math;->min(II)I

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    const/high16 p3, 0x1000000

    .line 36
    .line 37
    if-eqz p5, :cond_0

    .line 38
    .line 39
    or-int/2addr p1, p3

    .line 40
    :cond_0
    if-eqz p6, :cond_1

    .line 41
    .line 42
    or-int/2addr p2, p3

    .line 43
    :cond_1
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 44
    .line 45
    .line 46
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureWidth:I

    .line 47
    .line 48
    iput p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLastMeasureHeight:I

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
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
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
.end method

.method public resolveSystem(Lw/f;III)V
    .locals 26

    .line 1
    move/from16 v6, p2

    .line 2
    .line 3
    invoke-static/range {p3 .. p3}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    invoke-static/range {p3 .. p3}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static/range {p4 .. p4}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    invoke-static/range {p4 .. p4}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getPaddingTop()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    const/4 v7, 0x0

    .line 24
    invoke-static {v7, v3}, Ljava/lang/Math;->max(II)I

    .line 25
    .line 26
    .line 27
    move-result v8

    .line 28
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getPaddingBottom()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    invoke-static {v7, v3}, Ljava/lang/Math;->max(II)I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    add-int v5, v8, v3

    .line 37
    .line 38
    invoke-direct/range {p0 .. p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->getPaddingWidth()I

    .line 39
    .line 40
    .line 41
    move-result v9

    .line 42
    move-object/from16 v10, p0

    .line 43
    .line 44
    iget-object v11, v10, Landroidx/constraintlayout/widget/ConstraintLayout;->mMeasurer:Landroidx/constraintlayout/widget/e;

    .line 45
    .line 46
    iput v8, v11, Landroidx/constraintlayout/widget/e;->b:I

    .line 47
    .line 48
    iput v3, v11, Landroidx/constraintlayout/widget/e;->c:I

    .line 49
    .line 50
    iput v9, v11, Landroidx/constraintlayout/widget/e;->d:I

    .line 51
    .line 52
    iput v5, v11, Landroidx/constraintlayout/widget/e;->e:I

    .line 53
    .line 54
    move/from16 v3, p3

    .line 55
    .line 56
    iput v3, v11, Landroidx/constraintlayout/widget/e;->f:I

    .line 57
    .line 58
    move/from16 v3, p4

    .line 59
    .line 60
    iput v3, v11, Landroidx/constraintlayout/widget/e;->g:I

    .line 61
    .line 62
    invoke-virtual {v10}, Landroid/view/View;->getPaddingStart()I

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    invoke-static {v7, v3}, Ljava/lang/Math;->max(II)I

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    invoke-virtual {v10}, Landroid/view/View;->getPaddingEnd()I

    .line 71
    .line 72
    .line 73
    move-result v11

    .line 74
    invoke-static {v7, v11}, Ljava/lang/Math;->max(II)I

    .line 75
    .line 76
    .line 77
    move-result v11

    .line 78
    if-gtz v3, :cond_2

    .line 79
    .line 80
    if-lez v11, :cond_0

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_0
    invoke-virtual {v10}, Landroid/view/View;->getPaddingLeft()I

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    invoke-static {v7, v3}, Ljava/lang/Math;->max(II)I

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    :cond_1
    move v11, v3

    .line 92
    goto :goto_1

    .line 93
    :cond_2
    :goto_0
    invoke-virtual {v10}, Landroidx/constraintlayout/widget/ConstraintLayout;->isRtl()Z

    .line 94
    .line 95
    .line 96
    move-result v12

    .line 97
    if-eqz v12, :cond_1

    .line 98
    .line 99
    :goto_1
    sub-int v3, v0, v9

    .line 100
    .line 101
    sub-int v5, v1, v5

    .line 102
    .line 103
    move-object/from16 v1, p1

    .line 104
    .line 105
    move-object v0, v10

    .line 106
    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/widget/ConstraintLayout;->setSelfDimensionBehaviour(Lw/f;IIII)V

    .line 107
    .line 108
    .line 109
    iput v11, v1, Lw/f;->A0:I

    .line 110
    .line 111
    iput v8, v1, Lw/f;->B0:I

    .line 112
    .line 113
    iget-object v0, v1, Lw/f;->u0:Lt1/b;

    .line 114
    .line 115
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    .line 117
    .line 118
    iget-object v8, v1, Lw/f;->x0:Landroidx/constraintlayout/widget/e;

    .line 119
    .line 120
    iget-object v9, v1, Lw/f;->t0:Ljava/util/ArrayList;

    .line 121
    .line 122
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 123
    .line 124
    .line 125
    move-result v9

    .line 126
    invoke-virtual {v1}, Lw/e;->q()I

    .line 127
    .line 128
    .line 129
    move-result v10

    .line 130
    invoke-virtual {v1}, Lw/e;->k()I

    .line 131
    .line 132
    .line 133
    move-result v11

    .line 134
    const/16 v12, 0x80

    .line 135
    .line 136
    invoke-static {v6, v12}, Lw/j;->c(II)Z

    .line 137
    .line 138
    .line 139
    move-result v12

    .line 140
    const/16 v14, 0x40

    .line 141
    .line 142
    if-nez v12, :cond_4

    .line 143
    .line 144
    invoke-static {v6, v14}, Lw/j;->c(II)Z

    .line 145
    .line 146
    .line 147
    move-result v6

    .line 148
    if-eqz v6, :cond_3

    .line 149
    .line 150
    goto :goto_2

    .line 151
    :cond_3
    const/4 v6, 0x0

    .line 152
    goto :goto_3

    .line 153
    :cond_4
    :goto_2
    const/4 v6, 0x1

    .line 154
    :goto_3
    sget-object v15, Lw/d;->m:Lw/d;

    .line 155
    .line 156
    const/16 v16, 0x0

    .line 157
    .line 158
    if-eqz v6, :cond_d

    .line 159
    .line 160
    const/4 v14, 0x0

    .line 161
    :goto_4
    if-ge v14, v9, :cond_d

    .line 162
    .line 163
    const/16 v17, 0x0

    .line 164
    .line 165
    iget-object v7, v1, Lw/f;->t0:Ljava/util/ArrayList;

    .line 166
    .line 167
    invoke-virtual {v7, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v7

    .line 171
    check-cast v7, Lw/e;

    .line 172
    .line 173
    const/16 p4, 0x1

    .line 174
    .line 175
    iget-object v13, v7, Lw/e;->T:[Lw/d;

    .line 176
    .line 177
    move/from16 p2, v6

    .line 178
    .line 179
    aget-object v6, v13, v17

    .line 180
    .line 181
    if-ne v6, v15, :cond_5

    .line 182
    .line 183
    const/4 v6, 0x1

    .line 184
    goto :goto_5

    .line 185
    :cond_5
    const/4 v6, 0x0

    .line 186
    :goto_5
    aget-object v13, v13, p4

    .line 187
    .line 188
    if-ne v13, v15, :cond_6

    .line 189
    .line 190
    const/4 v13, 0x1

    .line 191
    goto :goto_6

    .line 192
    :cond_6
    const/4 v13, 0x0

    .line 193
    :goto_6
    if-eqz v6, :cond_7

    .line 194
    .line 195
    if-eqz v13, :cond_7

    .line 196
    .line 197
    iget v6, v7, Lw/e;->X:F

    .line 198
    .line 199
    cmpl-float v6, v6, v16

    .line 200
    .line 201
    if-lez v6, :cond_7

    .line 202
    .line 203
    const/4 v6, 0x1

    .line 204
    goto :goto_7

    .line 205
    :cond_7
    const/4 v6, 0x0

    .line 206
    :goto_7
    invoke-virtual {v7}, Lw/e;->x()Z

    .line 207
    .line 208
    .line 209
    move-result v13

    .line 210
    if-eqz v13, :cond_9

    .line 211
    .line 212
    if-eqz v6, :cond_9

    .line 213
    .line 214
    :cond_8
    :goto_8
    const/4 v6, 0x0

    .line 215
    goto :goto_9

    .line 216
    :cond_9
    invoke-virtual {v7}, Lw/e;->y()Z

    .line 217
    .line 218
    .line 219
    move-result v13

    .line 220
    if-eqz v13, :cond_a

    .line 221
    .line 222
    if-eqz v6, :cond_a

    .line 223
    .line 224
    goto :goto_8

    .line 225
    :cond_a
    instance-of v6, v7, Lw/l;

    .line 226
    .line 227
    if-eqz v6, :cond_b

    .line 228
    .line 229
    goto :goto_8

    .line 230
    :cond_b
    invoke-virtual {v7}, Lw/e;->x()Z

    .line 231
    .line 232
    .line 233
    move-result v6

    .line 234
    if-nez v6, :cond_8

    .line 235
    .line 236
    invoke-virtual {v7}, Lw/e;->y()Z

    .line 237
    .line 238
    .line 239
    move-result v6

    .line 240
    if-eqz v6, :cond_c

    .line 241
    .line 242
    goto :goto_8

    .line 243
    :cond_c
    add-int/lit8 v14, v14, 0x1

    .line 244
    .line 245
    move/from16 v6, p2

    .line 246
    .line 247
    const/4 v7, 0x0

    .line 248
    goto :goto_4

    .line 249
    :cond_d
    move/from16 p2, v6

    .line 250
    .line 251
    const/16 p4, 0x1

    .line 252
    .line 253
    const/16 v17, 0x0

    .line 254
    .line 255
    move/from16 v6, p2

    .line 256
    .line 257
    :goto_9
    const/high16 v7, 0x40000000    # 2.0f

    .line 258
    .line 259
    if-ne v2, v7, :cond_e

    .line 260
    .line 261
    if-eq v4, v7, :cond_f

    .line 262
    .line 263
    :cond_e
    if-eqz v12, :cond_10

    .line 264
    .line 265
    :cond_f
    const/4 v13, 0x1

    .line 266
    goto :goto_a

    .line 267
    :cond_10
    const/4 v13, 0x0

    .line 268
    :goto_a
    and-int/2addr v6, v13

    .line 269
    sget-object v13, Lw/d;->l:Lw/d;

    .line 270
    .line 271
    if-eqz v6, :cond_30

    .line 272
    .line 273
    iget-object v14, v1, Lw/e;->C:[I

    .line 274
    .line 275
    aget v14, v14, v17

    .line 276
    .line 277
    invoke-static {v14, v3}, Ljava/lang/Math;->min(II)I

    .line 278
    .line 279
    .line 280
    move-result v3

    .line 281
    iget-object v14, v1, Lw/e;->C:[I

    .line 282
    .line 283
    aget v14, v14, p4

    .line 284
    .line 285
    invoke-static {v14, v5}, Ljava/lang/Math;->min(II)I

    .line 286
    .line 287
    .line 288
    move-result v5

    .line 289
    if-ne v2, v7, :cond_11

    .line 290
    .line 291
    invoke-virtual {v1}, Lw/e;->q()I

    .line 292
    .line 293
    .line 294
    move-result v14

    .line 295
    if-eq v14, v3, :cond_11

    .line 296
    .line 297
    invoke-virtual {v1, v3}, Lw/e;->M(I)V

    .line 298
    .line 299
    .line 300
    iget-object v3, v1, Lw/f;->v0:Lx/e;

    .line 301
    .line 302
    const/4 v14, 0x1

    .line 303
    iput-boolean v14, v3, Lx/e;->b:Z

    .line 304
    .line 305
    goto :goto_b

    .line 306
    :cond_11
    const/4 v14, 0x1

    .line 307
    :goto_b
    if-ne v4, v7, :cond_12

    .line 308
    .line 309
    invoke-virtual {v1}, Lw/e;->k()I

    .line 310
    .line 311
    .line 312
    move-result v3

    .line 313
    if-eq v3, v5, :cond_12

    .line 314
    .line 315
    invoke-virtual {v1, v5}, Lw/e;->J(I)V

    .line 316
    .line 317
    .line 318
    iget-object v3, v1, Lw/f;->v0:Lx/e;

    .line 319
    .line 320
    iput-boolean v14, v3, Lx/e;->b:Z

    .line 321
    .line 322
    :cond_12
    iget-object v3, v1, Lw/f;->v0:Lx/e;

    .line 323
    .line 324
    if-ne v2, v7, :cond_29

    .line 325
    .line 326
    if-ne v4, v7, :cond_29

    .line 327
    .line 328
    iget-boolean v5, v3, Lx/e;->b:Z

    .line 329
    .line 330
    iget-object v14, v3, Lx/e;->a:Lw/f;

    .line 331
    .line 332
    if-nez v5, :cond_14

    .line 333
    .line 334
    iget-boolean v5, v3, Lx/e;->c:Z

    .line 335
    .line 336
    if-eqz v5, :cond_13

    .line 337
    .line 338
    goto :goto_c

    .line 339
    :cond_13
    move/from16 v19, v6

    .line 340
    .line 341
    const/4 v6, 0x0

    .line 342
    goto :goto_e

    .line 343
    :cond_14
    :goto_c
    iget-object v5, v14, Lw/f;->t0:Ljava/util/ArrayList;

    .line 344
    .line 345
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 346
    .line 347
    .line 348
    move-result v7

    .line 349
    move/from16 v19, v6

    .line 350
    .line 351
    const/4 v6, 0x0

    .line 352
    :goto_d
    if-ge v6, v7, :cond_15

    .line 353
    .line 354
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 355
    .line 356
    .line 357
    move-result-object v20

    .line 358
    add-int/lit8 v6, v6, 0x1

    .line 359
    .line 360
    move-object/from16 v21, v5

    .line 361
    .line 362
    move-object/from16 v5, v20

    .line 363
    .line 364
    check-cast v5, Lw/e;

    .line 365
    .line 366
    invoke-virtual {v5}, Lw/e;->h()V

    .line 367
    .line 368
    .line 369
    move/from16 v20, v6

    .line 370
    .line 371
    const/4 v6, 0x0

    .line 372
    iput-boolean v6, v5, Lw/e;->a:Z

    .line 373
    .line 374
    iget-object v6, v5, Lw/e;->d:Lx/k;

    .line 375
    .line 376
    invoke-virtual {v6}, Lx/k;->n()V

    .line 377
    .line 378
    .line 379
    iget-object v5, v5, Lw/e;->e:Lx/m;

    .line 380
    .line 381
    invoke-virtual {v5}, Lx/m;->m()V

    .line 382
    .line 383
    .line 384
    move/from16 v6, v20

    .line 385
    .line 386
    move-object/from16 v5, v21

    .line 387
    .line 388
    const/16 v17, 0x0

    .line 389
    .line 390
    goto :goto_d

    .line 391
    :cond_15
    invoke-virtual {v14}, Lw/e;->h()V

    .line 392
    .line 393
    .line 394
    const/4 v6, 0x0

    .line 395
    iput-boolean v6, v14, Lw/e;->a:Z

    .line 396
    .line 397
    iget-object v5, v14, Lw/e;->d:Lx/k;

    .line 398
    .line 399
    invoke-virtual {v5}, Lx/k;->n()V

    .line 400
    .line 401
    .line 402
    iget-object v5, v14, Lw/e;->e:Lx/m;

    .line 403
    .line 404
    invoke-virtual {v5}, Lx/m;->m()V

    .line 405
    .line 406
    .line 407
    iput-boolean v6, v3, Lx/e;->c:Z

    .line 408
    .line 409
    :goto_e
    iget-object v5, v3, Lx/e;->d:Lw/f;

    .line 410
    .line 411
    invoke-virtual {v3, v5}, Lx/e;->b(Lw/f;)V

    .line 412
    .line 413
    .line 414
    iput v6, v14, Lw/e;->Z:I

    .line 415
    .line 416
    iput v6, v14, Lw/e;->a0:I

    .line 417
    .line 418
    invoke-virtual {v14, v6}, Lw/e;->j(I)Lw/d;

    .line 419
    .line 420
    .line 421
    move-result-object v5

    .line 422
    const/4 v6, 0x1

    .line 423
    invoke-virtual {v14, v6}, Lw/e;->j(I)Lw/d;

    .line 424
    .line 425
    .line 426
    move-result-object v7

    .line 427
    iget-boolean v6, v3, Lx/e;->b:Z

    .line 428
    .line 429
    if-eqz v6, :cond_16

    .line 430
    .line 431
    invoke-virtual {v3}, Lx/e;->c()V

    .line 432
    .line 433
    .line 434
    :cond_16
    invoke-virtual {v14}, Lw/e;->r()I

    .line 435
    .line 436
    .line 437
    move-result v6

    .line 438
    move/from16 v20, v9

    .line 439
    .line 440
    invoke-virtual {v14}, Lw/e;->s()I

    .line 441
    .line 442
    .line 443
    move-result v9

    .line 444
    move-object/from16 v21, v8

    .line 445
    .line 446
    iget-object v8, v14, Lw/e;->d:Lx/k;

    .line 447
    .line 448
    iget-object v8, v8, Lx/o;->h:Lx/f;

    .line 449
    .line 450
    invoke-virtual {v8, v6}, Lx/f;->d(I)V

    .line 451
    .line 452
    .line 453
    iget-object v8, v14, Lw/e;->e:Lx/m;

    .line 454
    .line 455
    iget-object v8, v8, Lx/o;->h:Lx/f;

    .line 456
    .line 457
    invoke-virtual {v8, v9}, Lx/f;->d(I)V

    .line 458
    .line 459
    .line 460
    invoke-virtual {v3}, Lx/e;->g()V

    .line 461
    .line 462
    .line 463
    sget-object v8, Lw/d;->k:Lw/d;

    .line 464
    .line 465
    move/from16 v22, v6

    .line 466
    .line 467
    iget-object v6, v3, Lx/e;->e:Ljava/util/ArrayList;

    .line 468
    .line 469
    if-eq v5, v13, :cond_18

    .line 470
    .line 471
    if-ne v7, v13, :cond_17

    .line 472
    .line 473
    goto :goto_f

    .line 474
    :cond_17
    move/from16 v23, v9

    .line 475
    .line 476
    move/from16 v24, v10

    .line 477
    .line 478
    goto :goto_11

    .line 479
    :cond_18
    :goto_f
    move/from16 v23, v9

    .line 480
    .line 481
    if-eqz v12, :cond_1a

    .line 482
    .line 483
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 484
    .line 485
    .line 486
    move-result v9

    .line 487
    move/from16 v24, v10

    .line 488
    .line 489
    const/4 v10, 0x0

    .line 490
    :cond_19
    if-ge v10, v9, :cond_1b

    .line 491
    .line 492
    invoke-virtual {v6, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 493
    .line 494
    .line 495
    move-result-object v25

    .line 496
    add-int/lit8 v10, v10, 0x1

    .line 497
    .line 498
    check-cast v25, Lx/o;

    .line 499
    .line 500
    invoke-virtual/range {v25 .. v25}, Lx/o;->k()Z

    .line 501
    .line 502
    .line 503
    move-result v25

    .line 504
    if-nez v25, :cond_19

    .line 505
    .line 506
    const/4 v12, 0x0

    .line 507
    goto :goto_10

    .line 508
    :cond_1a
    move/from16 v24, v10

    .line 509
    .line 510
    :cond_1b
    :goto_10
    if-eqz v12, :cond_1c

    .line 511
    .line 512
    if-ne v5, v13, :cond_1c

    .line 513
    .line 514
    invoke-virtual {v14, v8}, Lw/e;->K(Lw/d;)V

    .line 515
    .line 516
    .line 517
    const/4 v9, 0x0

    .line 518
    invoke-virtual {v3, v14, v9}, Lx/e;->d(Lw/f;I)I

    .line 519
    .line 520
    .line 521
    move-result v10

    .line 522
    invoke-virtual {v14, v10}, Lw/e;->M(I)V

    .line 523
    .line 524
    .line 525
    iget-object v9, v14, Lw/e;->d:Lx/k;

    .line 526
    .line 527
    iget-object v9, v9, Lx/o;->e:Lx/g;

    .line 528
    .line 529
    invoke-virtual {v14}, Lw/e;->q()I

    .line 530
    .line 531
    .line 532
    move-result v10

    .line 533
    invoke-virtual {v9, v10}, Lx/g;->d(I)V

    .line 534
    .line 535
    .line 536
    :cond_1c
    if-eqz v12, :cond_1d

    .line 537
    .line 538
    if-ne v7, v13, :cond_1d

    .line 539
    .line 540
    invoke-virtual {v14, v8}, Lw/e;->L(Lw/d;)V

    .line 541
    .line 542
    .line 543
    const/4 v9, 0x1

    .line 544
    invoke-virtual {v3, v14, v9}, Lx/e;->d(Lw/f;I)I

    .line 545
    .line 546
    .line 547
    move-result v10

    .line 548
    invoke-virtual {v14, v10}, Lw/e;->J(I)V

    .line 549
    .line 550
    .line 551
    iget-object v9, v14, Lw/e;->e:Lx/m;

    .line 552
    .line 553
    iget-object v9, v9, Lx/o;->e:Lx/g;

    .line 554
    .line 555
    invoke-virtual {v14}, Lw/e;->k()I

    .line 556
    .line 557
    .line 558
    move-result v10

    .line 559
    invoke-virtual {v9, v10}, Lx/g;->d(I)V

    .line 560
    .line 561
    .line 562
    :cond_1d
    :goto_11
    iget-object v9, v14, Lw/e;->T:[Lw/d;

    .line 563
    .line 564
    const/16 v17, 0x0

    .line 565
    .line 566
    aget-object v9, v9, v17

    .line 567
    .line 568
    sget-object v10, Lw/d;->n:Lw/d;

    .line 569
    .line 570
    if-eq v9, v8, :cond_1f

    .line 571
    .line 572
    if-ne v9, v10, :cond_1e

    .line 573
    .line 574
    goto :goto_12

    .line 575
    :cond_1e
    const/4 v3, 0x0

    .line 576
    goto :goto_13

    .line 577
    :cond_1f
    :goto_12
    invoke-virtual {v14}, Lw/e;->q()I

    .line 578
    .line 579
    .line 580
    move-result v9

    .line 581
    add-int v9, v9, v22

    .line 582
    .line 583
    iget-object v12, v14, Lw/e;->d:Lx/k;

    .line 584
    .line 585
    iget-object v12, v12, Lx/o;->i:Lx/f;

    .line 586
    .line 587
    invoke-virtual {v12, v9}, Lx/f;->d(I)V

    .line 588
    .line 589
    .line 590
    iget-object v12, v14, Lw/e;->d:Lx/k;

    .line 591
    .line 592
    iget-object v12, v12, Lx/o;->e:Lx/g;

    .line 593
    .line 594
    sub-int v9, v9, v22

    .line 595
    .line 596
    invoke-virtual {v12, v9}, Lx/g;->d(I)V

    .line 597
    .line 598
    .line 599
    invoke-virtual {v3}, Lx/e;->g()V

    .line 600
    .line 601
    .line 602
    iget-object v9, v14, Lw/e;->T:[Lw/d;

    .line 603
    .line 604
    const/4 v12, 0x1

    .line 605
    aget-object v9, v9, v12

    .line 606
    .line 607
    if-eq v9, v8, :cond_20

    .line 608
    .line 609
    if-ne v9, v10, :cond_21

    .line 610
    .line 611
    :cond_20
    invoke-virtual {v14}, Lw/e;->k()I

    .line 612
    .line 613
    .line 614
    move-result v8

    .line 615
    add-int v8, v8, v23

    .line 616
    .line 617
    iget-object v9, v14, Lw/e;->e:Lx/m;

    .line 618
    .line 619
    iget-object v9, v9, Lx/o;->i:Lx/f;

    .line 620
    .line 621
    invoke-virtual {v9, v8}, Lx/f;->d(I)V

    .line 622
    .line 623
    .line 624
    iget-object v9, v14, Lw/e;->e:Lx/m;

    .line 625
    .line 626
    iget-object v9, v9, Lx/o;->e:Lx/g;

    .line 627
    .line 628
    sub-int v8, v8, v23

    .line 629
    .line 630
    invoke-virtual {v9, v8}, Lx/g;->d(I)V

    .line 631
    .line 632
    .line 633
    :cond_21
    invoke-virtual {v3}, Lx/e;->g()V

    .line 634
    .line 635
    .line 636
    const/4 v3, 0x1

    .line 637
    :goto_13
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 638
    .line 639
    .line 640
    move-result v8

    .line 641
    const/4 v9, 0x0

    .line 642
    :goto_14
    if-ge v9, v8, :cond_23

    .line 643
    .line 644
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 645
    .line 646
    .line 647
    move-result-object v10

    .line 648
    add-int/lit8 v9, v9, 0x1

    .line 649
    .line 650
    check-cast v10, Lx/o;

    .line 651
    .line 652
    iget-object v12, v10, Lx/o;->b:Lw/e;

    .line 653
    .line 654
    if-ne v12, v14, :cond_22

    .line 655
    .line 656
    iget-boolean v12, v10, Lx/o;->g:Z

    .line 657
    .line 658
    if-nez v12, :cond_22

    .line 659
    .line 660
    goto :goto_14

    .line 661
    :cond_22
    invoke-virtual {v10}, Lx/o;->e()V

    .line 662
    .line 663
    .line 664
    goto :goto_14

    .line 665
    :cond_23
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 666
    .line 667
    .line 668
    move-result v8

    .line 669
    const/4 v9, 0x0

    .line 670
    :cond_24
    :goto_15
    if-ge v9, v8, :cond_28

    .line 671
    .line 672
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 673
    .line 674
    .line 675
    move-result-object v10

    .line 676
    add-int/lit8 v9, v9, 0x1

    .line 677
    .line 678
    check-cast v10, Lx/o;

    .line 679
    .line 680
    if-nez v3, :cond_25

    .line 681
    .line 682
    iget-object v12, v10, Lx/o;->b:Lw/e;

    .line 683
    .line 684
    if-ne v12, v14, :cond_25

    .line 685
    .line 686
    goto :goto_15

    .line 687
    :cond_25
    iget-object v12, v10, Lx/o;->h:Lx/f;

    .line 688
    .line 689
    iget-boolean v12, v12, Lx/f;->j:Z

    .line 690
    .line 691
    if-nez v12, :cond_26

    .line 692
    .line 693
    :goto_16
    const/4 v3, 0x0

    .line 694
    goto :goto_17

    .line 695
    :cond_26
    iget-object v12, v10, Lx/o;->i:Lx/f;

    .line 696
    .line 697
    iget-boolean v12, v12, Lx/f;->j:Z

    .line 698
    .line 699
    if-nez v12, :cond_27

    .line 700
    .line 701
    instance-of v12, v10, Lx/i;

    .line 702
    .line 703
    if-nez v12, :cond_27

    .line 704
    .line 705
    goto :goto_16

    .line 706
    :cond_27
    iget-object v12, v10, Lx/o;->e:Lx/g;

    .line 707
    .line 708
    iget-boolean v12, v12, Lx/f;->j:Z

    .line 709
    .line 710
    if-nez v12, :cond_24

    .line 711
    .line 712
    instance-of v12, v10, Lx/c;

    .line 713
    .line 714
    if-nez v12, :cond_24

    .line 715
    .line 716
    instance-of v10, v10, Lx/i;

    .line 717
    .line 718
    if-nez v10, :cond_24

    .line 719
    .line 720
    goto :goto_16

    .line 721
    :cond_28
    const/4 v3, 0x1

    .line 722
    :goto_17
    invoke-virtual {v14, v5}, Lw/e;->K(Lw/d;)V

    .line 723
    .line 724
    .line 725
    invoke-virtual {v14, v7}, Lw/e;->L(Lw/d;)V

    .line 726
    .line 727
    .line 728
    move v5, v3

    .line 729
    const/high16 v3, 0x40000000    # 2.0f

    .line 730
    .line 731
    const/4 v6, 0x2

    .line 732
    goto/16 :goto_1b

    .line 733
    .line 734
    :cond_29
    move/from16 v19, v6

    .line 735
    .line 736
    move-object/from16 v21, v8

    .line 737
    .line 738
    move/from16 v20, v9

    .line 739
    .line 740
    move/from16 v24, v10

    .line 741
    .line 742
    iget-boolean v5, v3, Lx/e;->b:Z

    .line 743
    .line 744
    iget-object v6, v3, Lx/e;->a:Lw/f;

    .line 745
    .line 746
    if-eqz v5, :cond_2b

    .line 747
    .line 748
    iget-object v5, v6, Lw/f;->t0:Ljava/util/ArrayList;

    .line 749
    .line 750
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 751
    .line 752
    .line 753
    move-result v7

    .line 754
    const/4 v8, 0x0

    .line 755
    :goto_18
    if-ge v8, v7, :cond_2a

    .line 756
    .line 757
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 758
    .line 759
    .line 760
    move-result-object v9

    .line 761
    add-int/lit8 v8, v8, 0x1

    .line 762
    .line 763
    check-cast v9, Lw/e;

    .line 764
    .line 765
    invoke-virtual {v9}, Lw/e;->h()V

    .line 766
    .line 767
    .line 768
    const/4 v10, 0x0

    .line 769
    iput-boolean v10, v9, Lw/e;->a:Z

    .line 770
    .line 771
    iget-object v14, v9, Lw/e;->d:Lx/k;

    .line 772
    .line 773
    move-object/from16 v17, v5

    .line 774
    .line 775
    iget-object v5, v14, Lx/o;->e:Lx/g;

    .line 776
    .line 777
    iput-boolean v10, v5, Lx/f;->j:Z

    .line 778
    .line 779
    iput-boolean v10, v14, Lx/o;->g:Z

    .line 780
    .line 781
    invoke-virtual {v14}, Lx/k;->n()V

    .line 782
    .line 783
    .line 784
    iget-object v5, v9, Lw/e;->e:Lx/m;

    .line 785
    .line 786
    iget-object v9, v5, Lx/o;->e:Lx/g;

    .line 787
    .line 788
    iput-boolean v10, v9, Lx/f;->j:Z

    .line 789
    .line 790
    iput-boolean v10, v5, Lx/o;->g:Z

    .line 791
    .line 792
    invoke-virtual {v5}, Lx/m;->m()V

    .line 793
    .line 794
    .line 795
    move-object/from16 v5, v17

    .line 796
    .line 797
    goto :goto_18

    .line 798
    :cond_2a
    const/4 v10, 0x0

    .line 799
    invoke-virtual {v6}, Lw/e;->h()V

    .line 800
    .line 801
    .line 802
    iput-boolean v10, v6, Lw/e;->a:Z

    .line 803
    .line 804
    iget-object v5, v6, Lw/e;->d:Lx/k;

    .line 805
    .line 806
    iget-object v7, v5, Lx/o;->e:Lx/g;

    .line 807
    .line 808
    iput-boolean v10, v7, Lx/f;->j:Z

    .line 809
    .line 810
    iput-boolean v10, v5, Lx/o;->g:Z

    .line 811
    .line 812
    invoke-virtual {v5}, Lx/k;->n()V

    .line 813
    .line 814
    .line 815
    iget-object v5, v6, Lw/e;->e:Lx/m;

    .line 816
    .line 817
    iget-object v7, v5, Lx/o;->e:Lx/g;

    .line 818
    .line 819
    iput-boolean v10, v7, Lx/f;->j:Z

    .line 820
    .line 821
    iput-boolean v10, v5, Lx/o;->g:Z

    .line 822
    .line 823
    invoke-virtual {v5}, Lx/m;->m()V

    .line 824
    .line 825
    .line 826
    invoke-virtual {v3}, Lx/e;->c()V

    .line 827
    .line 828
    .line 829
    goto :goto_19

    .line 830
    :cond_2b
    const/4 v10, 0x0

    .line 831
    :goto_19
    iget-object v5, v3, Lx/e;->d:Lw/f;

    .line 832
    .line 833
    invoke-virtual {v3, v5}, Lx/e;->b(Lw/f;)V

    .line 834
    .line 835
    .line 836
    iput v10, v6, Lw/e;->Z:I

    .line 837
    .line 838
    iput v10, v6, Lw/e;->a0:I

    .line 839
    .line 840
    iget-object v3, v6, Lw/e;->d:Lx/k;

    .line 841
    .line 842
    iget-object v3, v3, Lx/o;->h:Lx/f;

    .line 843
    .line 844
    invoke-virtual {v3, v10}, Lx/f;->d(I)V

    .line 845
    .line 846
    .line 847
    iget-object v3, v6, Lw/e;->e:Lx/m;

    .line 848
    .line 849
    iget-object v3, v3, Lx/o;->h:Lx/f;

    .line 850
    .line 851
    invoke-virtual {v3, v10}, Lx/f;->d(I)V

    .line 852
    .line 853
    .line 854
    const/high16 v3, 0x40000000    # 2.0f

    .line 855
    .line 856
    if-ne v2, v3, :cond_2c

    .line 857
    .line 858
    invoke-virtual {v1, v10, v12}, Lw/f;->R(IZ)Z

    .line 859
    .line 860
    .line 861
    move-result v5

    .line 862
    const/4 v6, 0x1

    .line 863
    goto :goto_1a

    .line 864
    :cond_2c
    const/4 v5, 0x1

    .line 865
    const/4 v6, 0x0

    .line 866
    :goto_1a
    if-ne v4, v3, :cond_2d

    .line 867
    .line 868
    const/4 v14, 0x1

    .line 869
    invoke-virtual {v1, v14, v12}, Lw/f;->R(IZ)Z

    .line 870
    .line 871
    .line 872
    move-result v7

    .line 873
    and-int/2addr v5, v7

    .line 874
    add-int/lit8 v6, v6, 0x1

    .line 875
    .line 876
    :cond_2d
    :goto_1b
    if-eqz v5, :cond_31

    .line 877
    .line 878
    if-ne v2, v3, :cond_2e

    .line 879
    .line 880
    const/4 v2, 0x1

    .line 881
    goto :goto_1c

    .line 882
    :cond_2e
    const/4 v2, 0x0

    .line 883
    :goto_1c
    if-ne v4, v3, :cond_2f

    .line 884
    .line 885
    const/4 v3, 0x1

    .line 886
    goto :goto_1d

    .line 887
    :cond_2f
    const/4 v3, 0x0

    .line 888
    :goto_1d
    invoke-virtual {v1, v2, v3}, Lw/f;->N(ZZ)V

    .line 889
    .line 890
    .line 891
    goto :goto_1e

    .line 892
    :cond_30
    move/from16 v19, v6

    .line 893
    .line 894
    move-object/from16 v21, v8

    .line 895
    .line 896
    move/from16 v20, v9

    .line 897
    .line 898
    move/from16 v24, v10

    .line 899
    .line 900
    const/4 v5, 0x0

    .line 901
    const/4 v6, 0x0

    .line 902
    :cond_31
    :goto_1e
    if-eqz v5, :cond_33

    .line 903
    .line 904
    const/4 v2, 0x2

    .line 905
    if-eq v6, v2, :cond_32

    .line 906
    .line 907
    goto :goto_1f

    .line 908
    :cond_32
    return-void

    .line 909
    :cond_33
    :goto_1f
    iget v2, v1, Lw/f;->G0:I

    .line 910
    .line 911
    if-lez v20, :cond_40

    .line 912
    .line 913
    iget-object v3, v1, Lw/f;->t0:Ljava/util/ArrayList;

    .line 914
    .line 915
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 916
    .line 917
    .line 918
    move-result v3

    .line 919
    const/16 v4, 0x40

    .line 920
    .line 921
    invoke-virtual {v1, v4}, Lw/f;->U(I)Z

    .line 922
    .line 923
    .line 924
    move-result v4

    .line 925
    iget-object v5, v1, Lw/f;->x0:Landroidx/constraintlayout/widget/e;

    .line 926
    .line 927
    const/4 v6, 0x0

    .line 928
    :goto_20
    if-ge v6, v3, :cond_3e

    .line 929
    .line 930
    iget-object v7, v1, Lw/f;->t0:Ljava/util/ArrayList;

    .line 931
    .line 932
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 933
    .line 934
    .line 935
    move-result-object v7

    .line 936
    check-cast v7, Lw/e;

    .line 937
    .line 938
    instance-of v8, v7, Lw/h;

    .line 939
    .line 940
    if-eqz v8, :cond_34

    .line 941
    .line 942
    goto/16 :goto_22

    .line 943
    .line 944
    :cond_34
    instance-of v8, v7, Lw/a;

    .line 945
    .line 946
    if-eqz v8, :cond_35

    .line 947
    .line 948
    goto/16 :goto_22

    .line 949
    .line 950
    :cond_35
    iget-boolean v8, v7, Lw/e;->F:Z

    .line 951
    .line 952
    if-eqz v8, :cond_36

    .line 953
    .line 954
    goto/16 :goto_22

    .line 955
    .line 956
    :cond_36
    if-eqz v4, :cond_37

    .line 957
    .line 958
    iget-object v8, v7, Lw/e;->d:Lx/k;

    .line 959
    .line 960
    if-eqz v8, :cond_37

    .line 961
    .line 962
    iget-object v9, v7, Lw/e;->e:Lx/m;

    .line 963
    .line 964
    if-eqz v9, :cond_37

    .line 965
    .line 966
    iget-object v8, v8, Lx/o;->e:Lx/g;

    .line 967
    .line 968
    iget-boolean v8, v8, Lx/f;->j:Z

    .line 969
    .line 970
    if-eqz v8, :cond_37

    .line 971
    .line 972
    iget-object v8, v9, Lx/o;->e:Lx/g;

    .line 973
    .line 974
    iget-boolean v8, v8, Lx/f;->j:Z

    .line 975
    .line 976
    if-eqz v8, :cond_37

    .line 977
    .line 978
    goto :goto_22

    .line 979
    :cond_37
    const/4 v9, 0x0

    .line 980
    invoke-virtual {v7, v9}, Lw/e;->j(I)Lw/d;

    .line 981
    .line 982
    .line 983
    move-result-object v8

    .line 984
    const/4 v14, 0x1

    .line 985
    invoke-virtual {v7, v14}, Lw/e;->j(I)Lw/d;

    .line 986
    .line 987
    .line 988
    move-result-object v9

    .line 989
    if-ne v8, v15, :cond_38

    .line 990
    .line 991
    iget v10, v7, Lw/e;->r:I

    .line 992
    .line 993
    if-eq v10, v14, :cond_38

    .line 994
    .line 995
    if-ne v9, v15, :cond_38

    .line 996
    .line 997
    iget v10, v7, Lw/e;->s:I

    .line 998
    .line 999
    if-eq v10, v14, :cond_38

    .line 1000
    .line 1001
    const/4 v10, 0x1

    .line 1002
    goto :goto_21

    .line 1003
    :cond_38
    const/4 v10, 0x0

    .line 1004
    :goto_21
    if-nez v10, :cond_3c

    .line 1005
    .line 1006
    invoke-virtual {v1, v14}, Lw/f;->U(I)Z

    .line 1007
    .line 1008
    .line 1009
    move-result v12

    .line 1010
    if-eqz v12, :cond_3c

    .line 1011
    .line 1012
    instance-of v12, v7, Lw/l;

    .line 1013
    .line 1014
    if-nez v12, :cond_3c

    .line 1015
    .line 1016
    if-ne v8, v15, :cond_39

    .line 1017
    .line 1018
    iget v12, v7, Lw/e;->r:I

    .line 1019
    .line 1020
    if-nez v12, :cond_39

    .line 1021
    .line 1022
    if-eq v9, v15, :cond_39

    .line 1023
    .line 1024
    invoke-virtual {v7}, Lw/e;->x()Z

    .line 1025
    .line 1026
    .line 1027
    move-result v12

    .line 1028
    if-nez v12, :cond_39

    .line 1029
    .line 1030
    const/4 v10, 0x1

    .line 1031
    :cond_39
    if-ne v9, v15, :cond_3a

    .line 1032
    .line 1033
    iget v12, v7, Lw/e;->s:I

    .line 1034
    .line 1035
    if-nez v12, :cond_3a

    .line 1036
    .line 1037
    if-eq v8, v15, :cond_3a

    .line 1038
    .line 1039
    invoke-virtual {v7}, Lw/e;->x()Z

    .line 1040
    .line 1041
    .line 1042
    move-result v12

    .line 1043
    if-nez v12, :cond_3a

    .line 1044
    .line 1045
    const/4 v10, 0x1

    .line 1046
    :cond_3a
    if-eq v8, v15, :cond_3b

    .line 1047
    .line 1048
    if-ne v9, v15, :cond_3c

    .line 1049
    .line 1050
    :cond_3b
    iget v8, v7, Lw/e;->X:F

    .line 1051
    .line 1052
    cmpl-float v8, v8, v16

    .line 1053
    .line 1054
    if-lez v8, :cond_3c

    .line 1055
    .line 1056
    const/4 v10, 0x1

    .line 1057
    :cond_3c
    if-eqz v10, :cond_3d

    .line 1058
    .line 1059
    goto :goto_22

    .line 1060
    :cond_3d
    const/4 v9, 0x0

    .line 1061
    invoke-virtual {v0, v9, v5, v7}, Lt1/b;->b(ILandroidx/constraintlayout/widget/e;Lw/e;)Z

    .line 1062
    .line 1063
    .line 1064
    :goto_22
    add-int/lit8 v6, v6, 0x1

    .line 1065
    .line 1066
    goto/16 :goto_20

    .line 1067
    .line 1068
    :cond_3e
    iget-object v3, v5, Landroidx/constraintlayout/widget/e;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 1069
    .line 1070
    invoke-virtual {v3}, Landroid/view/ViewGroup;->getChildCount()I

    .line 1071
    .line 1072
    .line 1073
    move-result v4

    .line 1074
    const/4 v6, 0x0

    .line 1075
    :goto_23
    if-ge v6, v4, :cond_3f

    .line 1076
    .line 1077
    invoke-virtual {v3, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 1078
    .line 1079
    .line 1080
    add-int/lit8 v6, v6, 0x1

    .line 1081
    .line 1082
    goto :goto_23

    .line 1083
    :cond_3f
    invoke-static {v3}, Landroidx/constraintlayout/widget/ConstraintLayout;->access$200(Landroidx/constraintlayout/widget/ConstraintLayout;)Ljava/util/ArrayList;

    .line 1084
    .line 1085
    .line 1086
    move-result-object v4

    .line 1087
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 1088
    .line 1089
    .line 1090
    move-result v4

    .line 1091
    if-lez v4, :cond_40

    .line 1092
    .line 1093
    const/4 v6, 0x0

    .line 1094
    :goto_24
    if-ge v6, v4, :cond_40

    .line 1095
    .line 1096
    invoke-static {v3}, Landroidx/constraintlayout/widget/ConstraintLayout;->access$200(Landroidx/constraintlayout/widget/ConstraintLayout;)Ljava/util/ArrayList;

    .line 1097
    .line 1098
    .line 1099
    move-result-object v5

    .line 1100
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1101
    .line 1102
    .line 1103
    move-result-object v5

    .line 1104
    check-cast v5, Landroidx/constraintlayout/widget/b;

    .line 1105
    .line 1106
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1107
    .line 1108
    .line 1109
    add-int/lit8 v6, v6, 0x1

    .line 1110
    .line 1111
    goto :goto_24

    .line 1112
    :cond_40
    invoke-virtual {v0, v1}, Lt1/b;->e(Lw/f;)V

    .line 1113
    .line 1114
    .line 1115
    iget-object v3, v0, Lt1/b;->a:Ljava/lang/Object;

    .line 1116
    .line 1117
    check-cast v3, Ljava/util/ArrayList;

    .line 1118
    .line 1119
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 1120
    .line 1121
    .line 1122
    move-result v4

    .line 1123
    move/from16 v5, v24

    .line 1124
    .line 1125
    const/4 v9, 0x0

    .line 1126
    if-lez v20, :cond_41

    .line 1127
    .line 1128
    invoke-virtual {v0, v1, v9, v5, v11}, Lt1/b;->d(Lw/f;III)V

    .line 1129
    .line 1130
    .line 1131
    :cond_41
    if-lez v4, :cond_57

    .line 1132
    .line 1133
    iget-object v6, v1, Lw/e;->T:[Lw/d;

    .line 1134
    .line 1135
    aget-object v7, v6, v9

    .line 1136
    .line 1137
    if-ne v7, v13, :cond_42

    .line 1138
    .line 1139
    const/4 v14, 0x1

    .line 1140
    :goto_25
    const/4 v12, 0x1

    .line 1141
    goto :goto_26

    .line 1142
    :cond_42
    const/4 v14, 0x0

    .line 1143
    goto :goto_25

    .line 1144
    :goto_26
    aget-object v6, v6, v12

    .line 1145
    .line 1146
    if-ne v6, v13, :cond_43

    .line 1147
    .line 1148
    const/4 v6, 0x1

    .line 1149
    goto :goto_27

    .line 1150
    :cond_43
    const/4 v6, 0x0

    .line 1151
    :goto_27
    invoke-virtual {v1}, Lw/e;->q()I

    .line 1152
    .line 1153
    .line 1154
    move-result v7

    .line 1155
    iget-object v8, v0, Lt1/b;->c:Ljava/lang/Object;

    .line 1156
    .line 1157
    check-cast v8, Lw/f;

    .line 1158
    .line 1159
    iget v10, v8, Lw/e;->c0:I

    .line 1160
    .line 1161
    invoke-static {v7, v10}, Ljava/lang/Math;->max(II)I

    .line 1162
    .line 1163
    .line 1164
    move-result v7

    .line 1165
    invoke-virtual {v1}, Lw/e;->k()I

    .line 1166
    .line 1167
    .line 1168
    move-result v10

    .line 1169
    iget v8, v8, Lw/e;->d0:I

    .line 1170
    .line 1171
    invoke-static {v10, v8}, Ljava/lang/Math;->max(II)I

    .line 1172
    .line 1173
    .line 1174
    move-result v8

    .line 1175
    move v10, v7

    .line 1176
    move v12, v8

    .line 1177
    const/4 v7, 0x0

    .line 1178
    const/4 v8, 0x0

    .line 1179
    :goto_28
    if-ge v7, v4, :cond_49

    .line 1180
    .line 1181
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v16

    .line 1185
    move-object/from16 v9, v16

    .line 1186
    .line 1187
    check-cast v9, Lw/e;

    .line 1188
    .line 1189
    instance-of v13, v9, Lw/l;

    .line 1190
    .line 1191
    if-nez v13, :cond_44

    .line 1192
    .line 1193
    move/from16 v18, v6

    .line 1194
    .line 1195
    move/from16 v20, v7

    .line 1196
    .line 1197
    move-object/from16 v6, v21

    .line 1198
    .line 1199
    goto/16 :goto_29

    .line 1200
    .line 1201
    :cond_44
    invoke-virtual {v9}, Lw/e;->q()I

    .line 1202
    .line 1203
    .line 1204
    move-result v13

    .line 1205
    invoke-virtual {v9}, Lw/e;->k()I

    .line 1206
    .line 1207
    .line 1208
    move-result v15

    .line 1209
    move/from16 v18, v6

    .line 1210
    .line 1211
    move/from16 v20, v7

    .line 1212
    .line 1213
    move-object/from16 v6, v21

    .line 1214
    .line 1215
    const/4 v7, 0x1

    .line 1216
    invoke-virtual {v0, v7, v6, v9}, Lt1/b;->b(ILandroidx/constraintlayout/widget/e;Lw/e;)Z

    .line 1217
    .line 1218
    .line 1219
    move-result v21

    .line 1220
    or-int v7, v8, v21

    .line 1221
    .line 1222
    invoke-virtual {v9}, Lw/e;->q()I

    .line 1223
    .line 1224
    .line 1225
    move-result v8

    .line 1226
    move/from16 v21, v7

    .line 1227
    .line 1228
    invoke-virtual {v9}, Lw/e;->k()I

    .line 1229
    .line 1230
    .line 1231
    move-result v7

    .line 1232
    if-eq v8, v13, :cond_46

    .line 1233
    .line 1234
    invoke-virtual {v9, v8}, Lw/e;->M(I)V

    .line 1235
    .line 1236
    .line 1237
    if-eqz v14, :cond_45

    .line 1238
    .line 1239
    invoke-virtual {v9}, Lw/e;->r()I

    .line 1240
    .line 1241
    .line 1242
    move-result v8

    .line 1243
    iget v13, v9, Lw/e;->V:I

    .line 1244
    .line 1245
    add-int/2addr v8, v13

    .line 1246
    if-le v8, v10, :cond_45

    .line 1247
    .line 1248
    invoke-virtual {v9}, Lw/e;->r()I

    .line 1249
    .line 1250
    .line 1251
    move-result v8

    .line 1252
    iget v13, v9, Lw/e;->V:I

    .line 1253
    .line 1254
    add-int/2addr v8, v13

    .line 1255
    const/4 v13, 0x4

    .line 1256
    invoke-virtual {v9, v13}, Lw/e;->i(I)Lw/c;

    .line 1257
    .line 1258
    .line 1259
    move-result-object v13

    .line 1260
    invoke-virtual {v13}, Lw/c;->e()I

    .line 1261
    .line 1262
    .line 1263
    move-result v13

    .line 1264
    add-int/2addr v13, v8

    .line 1265
    invoke-static {v10, v13}, Ljava/lang/Math;->max(II)I

    .line 1266
    .line 1267
    .line 1268
    move-result v10

    .line 1269
    :cond_45
    const/16 v21, 0x1

    .line 1270
    .line 1271
    :cond_46
    if-eq v7, v15, :cond_48

    .line 1272
    .line 1273
    invoke-virtual {v9, v7}, Lw/e;->J(I)V

    .line 1274
    .line 1275
    .line 1276
    if-eqz v18, :cond_47

    .line 1277
    .line 1278
    invoke-virtual {v9}, Lw/e;->s()I

    .line 1279
    .line 1280
    .line 1281
    move-result v7

    .line 1282
    iget v8, v9, Lw/e;->W:I

    .line 1283
    .line 1284
    add-int/2addr v7, v8

    .line 1285
    if-le v7, v12, :cond_47

    .line 1286
    .line 1287
    invoke-virtual {v9}, Lw/e;->s()I

    .line 1288
    .line 1289
    .line 1290
    move-result v7

    .line 1291
    iget v8, v9, Lw/e;->W:I

    .line 1292
    .line 1293
    add-int/2addr v7, v8

    .line 1294
    const/4 v8, 0x5

    .line 1295
    invoke-virtual {v9, v8}, Lw/e;->i(I)Lw/c;

    .line 1296
    .line 1297
    .line 1298
    move-result-object v8

    .line 1299
    invoke-virtual {v8}, Lw/c;->e()I

    .line 1300
    .line 1301
    .line 1302
    move-result v8

    .line 1303
    add-int/2addr v8, v7

    .line 1304
    invoke-static {v12, v8}, Ljava/lang/Math;->max(II)I

    .line 1305
    .line 1306
    .line 1307
    move-result v12

    .line 1308
    :cond_47
    const/16 v21, 0x1

    .line 1309
    .line 1310
    :cond_48
    check-cast v9, Lw/l;

    .line 1311
    .line 1312
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1313
    .line 1314
    .line 1315
    move/from16 v8, v21

    .line 1316
    .line 1317
    :goto_29
    add-int/lit8 v7, v20, 0x1

    .line 1318
    .line 1319
    move-object/from16 v21, v6

    .line 1320
    .line 1321
    move/from16 v6, v18

    .line 1322
    .line 1323
    const/4 v9, 0x0

    .line 1324
    goto/16 :goto_28

    .line 1325
    .line 1326
    :cond_49
    move/from16 v18, v6

    .line 1327
    .line 1328
    move-object/from16 v6, v21

    .line 1329
    .line 1330
    const/4 v7, 0x0

    .line 1331
    :goto_2a
    const/4 v9, 0x2

    .line 1332
    if-ge v7, v9, :cond_57

    .line 1333
    .line 1334
    move v13, v8

    .line 1335
    const/4 v8, 0x0

    .line 1336
    :goto_2b
    if-ge v8, v4, :cond_56

    .line 1337
    .line 1338
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1339
    .line 1340
    .line 1341
    move-result-object v15

    .line 1342
    check-cast v15, Lw/e;

    .line 1343
    .line 1344
    instance-of v9, v15, Lw/i;

    .line 1345
    .line 1346
    if-eqz v9, :cond_4b

    .line 1347
    .line 1348
    instance-of v9, v15, Lw/l;

    .line 1349
    .line 1350
    if-eqz v9, :cond_4a

    .line 1351
    .line 1352
    goto :goto_2d

    .line 1353
    :cond_4a
    :goto_2c
    move-object/from16 v20, v3

    .line 1354
    .line 1355
    goto :goto_2e

    .line 1356
    :cond_4b
    :goto_2d
    instance-of v9, v15, Lw/h;

    .line 1357
    .line 1358
    if-eqz v9, :cond_4c

    .line 1359
    .line 1360
    goto :goto_2c

    .line 1361
    :cond_4c
    iget v9, v15, Lw/e;->h0:I

    .line 1362
    .line 1363
    move-object/from16 v20, v3

    .line 1364
    .line 1365
    const/16 v3, 0x8

    .line 1366
    .line 1367
    if-ne v9, v3, :cond_4d

    .line 1368
    .line 1369
    goto :goto_2e

    .line 1370
    :cond_4d
    if-eqz v19, :cond_4e

    .line 1371
    .line 1372
    iget-object v3, v15, Lw/e;->d:Lx/k;

    .line 1373
    .line 1374
    iget-object v3, v3, Lx/o;->e:Lx/g;

    .line 1375
    .line 1376
    iget-boolean v3, v3, Lx/f;->j:Z

    .line 1377
    .line 1378
    if-eqz v3, :cond_4e

    .line 1379
    .line 1380
    iget-object v3, v15, Lw/e;->e:Lx/m;

    .line 1381
    .line 1382
    iget-object v3, v3, Lx/o;->e:Lx/g;

    .line 1383
    .line 1384
    iget-boolean v3, v3, Lx/f;->j:Z

    .line 1385
    .line 1386
    if-eqz v3, :cond_4e

    .line 1387
    .line 1388
    goto :goto_2e

    .line 1389
    :cond_4e
    instance-of v3, v15, Lw/l;

    .line 1390
    .line 1391
    if-eqz v3, :cond_4f

    .line 1392
    .line 1393
    :goto_2e
    move/from16 v21, v4

    .line 1394
    .line 1395
    move-object/from16 v23, v6

    .line 1396
    .line 1397
    move/from16 v22, v8

    .line 1398
    .line 1399
    move v8, v13

    .line 1400
    const/4 v6, 0x5

    .line 1401
    const/4 v13, 0x4

    .line 1402
    goto/16 :goto_33

    .line 1403
    .line 1404
    :cond_4f
    invoke-virtual {v15}, Lw/e;->q()I

    .line 1405
    .line 1406
    .line 1407
    move-result v3

    .line 1408
    invoke-virtual {v15}, Lw/e;->k()I

    .line 1409
    .line 1410
    .line 1411
    move-result v9

    .line 1412
    move/from16 v21, v4

    .line 1413
    .line 1414
    iget v4, v15, Lw/e;->b0:I

    .line 1415
    .line 1416
    move/from16 v22, v8

    .line 1417
    .line 1418
    const/4 v8, 0x1

    .line 1419
    if-ne v7, v8, :cond_50

    .line 1420
    .line 1421
    const/4 v8, 0x2

    .line 1422
    :cond_50
    invoke-virtual {v0, v8, v6, v15}, Lt1/b;->b(ILandroidx/constraintlayout/widget/e;Lw/e;)Z

    .line 1423
    .line 1424
    .line 1425
    move-result v8

    .line 1426
    or-int/2addr v8, v13

    .line 1427
    invoke-virtual {v15}, Lw/e;->q()I

    .line 1428
    .line 1429
    .line 1430
    move-result v13

    .line 1431
    move-object/from16 v23, v6

    .line 1432
    .line 1433
    invoke-virtual {v15}, Lw/e;->k()I

    .line 1434
    .line 1435
    .line 1436
    move-result v6

    .line 1437
    if-eq v13, v3, :cond_52

    .line 1438
    .line 1439
    invoke-virtual {v15, v13}, Lw/e;->M(I)V

    .line 1440
    .line 1441
    .line 1442
    if-eqz v14, :cond_51

    .line 1443
    .line 1444
    invoke-virtual {v15}, Lw/e;->r()I

    .line 1445
    .line 1446
    .line 1447
    move-result v3

    .line 1448
    iget v8, v15, Lw/e;->V:I

    .line 1449
    .line 1450
    add-int/2addr v3, v8

    .line 1451
    if-le v3, v10, :cond_51

    .line 1452
    .line 1453
    invoke-virtual {v15}, Lw/e;->r()I

    .line 1454
    .line 1455
    .line 1456
    move-result v3

    .line 1457
    iget v8, v15, Lw/e;->V:I

    .line 1458
    .line 1459
    add-int/2addr v3, v8

    .line 1460
    const/4 v13, 0x4

    .line 1461
    invoke-virtual {v15, v13}, Lw/e;->i(I)Lw/c;

    .line 1462
    .line 1463
    .line 1464
    move-result-object v8

    .line 1465
    invoke-virtual {v8}, Lw/c;->e()I

    .line 1466
    .line 1467
    .line 1468
    move-result v8

    .line 1469
    add-int/2addr v8, v3

    .line 1470
    invoke-static {v10, v8}, Ljava/lang/Math;->max(II)I

    .line 1471
    .line 1472
    .line 1473
    move-result v10

    .line 1474
    goto :goto_2f

    .line 1475
    :cond_51
    const/4 v13, 0x4

    .line 1476
    :goto_2f
    const/4 v8, 0x1

    .line 1477
    goto :goto_30

    .line 1478
    :cond_52
    const/4 v13, 0x4

    .line 1479
    :goto_30
    if-eq v6, v9, :cond_54

    .line 1480
    .line 1481
    invoke-virtual {v15, v6}, Lw/e;->J(I)V

    .line 1482
    .line 1483
    .line 1484
    if-eqz v18, :cond_53

    .line 1485
    .line 1486
    invoke-virtual {v15}, Lw/e;->s()I

    .line 1487
    .line 1488
    .line 1489
    move-result v3

    .line 1490
    iget v6, v15, Lw/e;->W:I

    .line 1491
    .line 1492
    add-int/2addr v3, v6

    .line 1493
    if-le v3, v12, :cond_53

    .line 1494
    .line 1495
    invoke-virtual {v15}, Lw/e;->s()I

    .line 1496
    .line 1497
    .line 1498
    move-result v3

    .line 1499
    iget v6, v15, Lw/e;->W:I

    .line 1500
    .line 1501
    add-int/2addr v3, v6

    .line 1502
    const/4 v6, 0x5

    .line 1503
    invoke-virtual {v15, v6}, Lw/e;->i(I)Lw/c;

    .line 1504
    .line 1505
    .line 1506
    move-result-object v8

    .line 1507
    invoke-virtual {v8}, Lw/c;->e()I

    .line 1508
    .line 1509
    .line 1510
    move-result v8

    .line 1511
    add-int/2addr v8, v3

    .line 1512
    invoke-static {v12, v8}, Ljava/lang/Math;->max(II)I

    .line 1513
    .line 1514
    .line 1515
    move-result v12

    .line 1516
    goto :goto_31

    .line 1517
    :cond_53
    const/4 v6, 0x5

    .line 1518
    :goto_31
    const/4 v8, 0x1

    .line 1519
    goto :goto_32

    .line 1520
    :cond_54
    const/4 v6, 0x5

    .line 1521
    :goto_32
    iget-boolean v3, v15, Lw/e;->E:Z

    .line 1522
    .line 1523
    if-eqz v3, :cond_55

    .line 1524
    .line 1525
    iget v3, v15, Lw/e;->b0:I

    .line 1526
    .line 1527
    if-eq v4, v3, :cond_55

    .line 1528
    .line 1529
    const/4 v8, 0x1

    .line 1530
    :cond_55
    :goto_33
    add-int/lit8 v3, v22, 0x1

    .line 1531
    .line 1532
    move v13, v8

    .line 1533
    move/from16 v4, v21

    .line 1534
    .line 1535
    move-object/from16 v6, v23

    .line 1536
    .line 1537
    const/4 v9, 0x2

    .line 1538
    move v8, v3

    .line 1539
    move-object/from16 v3, v20

    .line 1540
    .line 1541
    goto/16 :goto_2b

    .line 1542
    .line 1543
    :cond_56
    move-object/from16 v20, v3

    .line 1544
    .line 1545
    move/from16 v21, v4

    .line 1546
    .line 1547
    move-object/from16 v23, v6

    .line 1548
    .line 1549
    const/4 v6, 0x5

    .line 1550
    const/16 v16, 0x4

    .line 1551
    .line 1552
    if-eqz v13, :cond_57

    .line 1553
    .line 1554
    add-int/lit8 v7, v7, 0x1

    .line 1555
    .line 1556
    invoke-virtual {v0, v1, v7, v5, v11}, Lt1/b;->d(Lw/f;III)V

    .line 1557
    .line 1558
    .line 1559
    move-object/from16 v3, v20

    .line 1560
    .line 1561
    move/from16 v4, v21

    .line 1562
    .line 1563
    move-object/from16 v6, v23

    .line 1564
    .line 1565
    const/4 v8, 0x0

    .line 1566
    goto/16 :goto_2a

    .line 1567
    .line 1568
    :cond_57
    iput v2, v1, Lw/f;->G0:I

    .line 1569
    .line 1570
    const/16 v0, 0x200

    .line 1571
    .line 1572
    invoke-virtual {v1, v0}, Lw/f;->U(I)Z

    .line 1573
    .line 1574
    .line 1575
    move-result v0

    .line 1576
    sput-boolean v0, Lu/c;->q:Z

    .line 1577
    .line 1578
    return-void
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
    .line 1833
    .line 1834
    .line 1835
    .line 1836
    .line 1837
    .line 1838
    .line 1839
    .line 1840
    .line 1841
    .line 1842
    .line 1843
    .line 1844
    .line 1845
    .line 1846
    .line 1847
    .line 1848
    .line 1849
    .line 1850
    .line 1851
    .line 1852
    .line 1853
    .line 1854
    .line 1855
    .line 1856
    .line 1857
    .line 1858
    .line 1859
    .line 1860
    .line 1861
    .line 1862
    .line 1863
    .line 1864
    .line 1865
    .line 1866
    .line 1867
    .line 1868
    .line 1869
    .line 1870
    .line 1871
    .line 1872
    .line 1873
    .line 1874
    .line 1875
    .line 1876
    .line 1877
    .line 1878
    .line 1879
    .line 1880
    .line 1881
    .line 1882
    .line 1883
    .line 1884
    .line 1885
    .line 1886
    .line 1887
    .line 1888
    .line 1889
    .line 1890
    .line 1891
    .line 1892
    .line 1893
    .line 1894
    .line 1895
    .line 1896
    .line 1897
    .line 1898
    .line 1899
    .line 1900
    .line 1901
    .line 1902
    .line 1903
    .line 1904
    .line 1905
    .line 1906
    .line 1907
    .line 1908
    .line 1909
    .line 1910
    .line 1911
    .line 1912
    .line 1913
    .line 1914
    .line 1915
    .line 1916
    .line 1917
    .line 1918
    .line 1919
    .line 1920
    .line 1921
    .line 1922
    .line 1923
    .line 1924
    .line 1925
    .line 1926
    .line 1927
    .line 1928
    .line 1929
    .line 1930
    .line 1931
    .line 1932
    .line 1933
    .line 1934
    .line 1935
    .line 1936
    .line 1937
    .line 1938
    .line 1939
    .line 1940
    .line 1941
    .line 1942
    .line 1943
    .line 1944
    .line 1945
    .line 1946
    .line 1947
    .line 1948
    .line 1949
    .line 1950
    .line 1951
    .line 1952
    .line 1953
    .line 1954
    .line 1955
    .line 1956
    .line 1957
    .line 1958
    .line 1959
    .line 1960
    .line 1961
    .line 1962
    .line 1963
    .line 1964
    .line 1965
    .line 1966
    .line 1967
    .line 1968
    .line 1969
    .line 1970
    .line 1971
    .line 1972
    .line 1973
    .line 1974
    .line 1975
    .line 1976
    .line 1977
    .line 1978
    .line 1979
    .line 1980
    .line 1981
    .line 1982
    .line 1983
    .line 1984
    .line 1985
    .line 1986
    .line 1987
    .line 1988
    .line 1989
    .line 1990
    .line 1991
    .line 1992
    .line 1993
    .line 1994
    .line 1995
    .line 1996
    .line 1997
    .line 1998
    .line 1999
    .line 2000
    .line 2001
    .line 2002
    .line 2003
    .line 2004
    .line 2005
    .line 2006
    .line 2007
    .line 2008
    .line 2009
    .line 2010
    .line 2011
    .line 2012
    .line 2013
    .line 2014
    .line 2015
    .line 2016
    .line 2017
    .line 2018
    .line 2019
    .line 2020
    .line 2021
    .line 2022
    .line 2023
    .line 2024
    .line 2025
    .line 2026
    .line 2027
    .line 2028
    .line 2029
    .line 2030
    .line 2031
    .line 2032
    .line 2033
    .line 2034
    .line 2035
    .line 2036
    .line 2037
    .line 2038
    .line 2039
    .line 2040
    .line 2041
    .line 2042
    .line 2043
    .line 2044
    .line 2045
    .line 2046
    .line 2047
    .line 2048
    .line 2049
    .line 2050
    .line 2051
    .line 2052
    .line 2053
    .line 2054
    .line 2055
    .line 2056
    .line 2057
    .line 2058
    .line 2059
    .line 2060
    .line 2061
    .line 2062
    .line 2063
    .line 2064
    .line 2065
    .line 2066
    .line 2067
    .line 2068
    .line 2069
    .line 2070
    .line 2071
    .line 2072
    .line 2073
    .line 2074
    .line 2075
    .line 2076
    .line 2077
    .line 2078
    .line 2079
    .line 2080
    .line 2081
    .line 2082
    .line 2083
    .line 2084
    .line 2085
    .line 2086
    .line 2087
    .line 2088
    .line 2089
    .line 2090
    .line 2091
    .line 2092
    .line 2093
    .line 2094
    .line 2095
    .line 2096
    .line 2097
    .line 2098
    .line 2099
    .line 2100
    .line 2101
    .line 2102
    .line 2103
    .line 2104
    .line 2105
    .line 2106
    .line 2107
    .line 2108
    .line 2109
    .line 2110
    .line 2111
    .line 2112
    .line 2113
    .line 2114
    .line 2115
    .line 2116
    .line 2117
    .line 2118
    .line 2119
    .line 2120
    .line 2121
    .line 2122
    .line 2123
    .line 2124
    .line 2125
    .line 2126
    .line 2127
    .line 2128
    .line 2129
    .line 2130
    .line 2131
    .line 2132
    .line 2133
    .line 2134
    .line 2135
    .line 2136
    .line 2137
    .line 2138
    .line 2139
    .line 2140
    .line 2141
    .line 2142
    .line 2143
    .line 2144
    .line 2145
    .line 2146
    .line 2147
    .line 2148
    .line 2149
    .line 2150
    .line 2151
    .line 2152
    .line 2153
    .line 2154
    .line 2155
    .line 2156
    .line 2157
    .line 2158
    .line 2159
    .line 2160
    .line 2161
    .line 2162
    .line 2163
    .line 2164
    .line 2165
    .line 2166
    .line 2167
    .line 2168
    .line 2169
    .line 2170
    .line 2171
    .line 2172
    .line 2173
    .line 2174
    .line 2175
    .line 2176
    .line 2177
    .line 2178
    .line 2179
    .line 2180
    .line 2181
    .line 2182
    .line 2183
    .line 2184
    .line 2185
    .line 2186
    .line 2187
    .line 2188
    .line 2189
    .line 2190
    .line 2191
    .line 2192
    .line 2193
    .line 2194
    .line 2195
    .line 2196
    .line 2197
    .line 2198
    .line 2199
    .line 2200
    .line 2201
    .line 2202
    .line 2203
    .line 2204
    .line 2205
    .line 2206
    .line 2207
    .line 2208
    .line 2209
    .line 2210
    .line 2211
    .line 2212
    .line 2213
    .line 2214
    .line 2215
    .line 2216
    .line 2217
    .line 2218
    .line 2219
    .line 2220
    .line 2221
    .line 2222
    .line 2223
    .line 2224
    .line 2225
    .line 2226
    .line 2227
    .line 2228
    .line 2229
    .line 2230
    .line 2231
    .line 2232
    .line 2233
    .line 2234
    .line 2235
    .line 2236
    .line 2237
    .line 2238
    .line 2239
    .line 2240
    .line 2241
    .line 2242
    .line 2243
    .line 2244
    .line 2245
    .line 2246
    .line 2247
    .line 2248
    .line 2249
    .line 2250
    .line 2251
    .line 2252
    .line 2253
    .line 2254
    .line 2255
    .line 2256
    .line 2257
    .line 2258
    .line 2259
    .line 2260
    .line 2261
    .line 2262
    .line 2263
    .line 2264
    .line 2265
    .line 2266
    .line 2267
    .line 2268
    .line 2269
    .line 2270
    .line 2271
    .line 2272
    .line 2273
    .line 2274
    .line 2275
    .line 2276
    .line 2277
    .line 2278
    .line 2279
    .line 2280
    .line 2281
    .line 2282
    .line 2283
    .line 2284
    .line 2285
    .line 2286
    .line 2287
    .line 2288
    .line 2289
    .line 2290
    .line 2291
    .line 2292
    .line 2293
    .line 2294
    .line 2295
    .line 2296
    .line 2297
    .line 2298
    .line 2299
    .line 2300
    .line 2301
    .line 2302
    .line 2303
    .line 2304
    .line 2305
    .line 2306
    .line 2307
    .line 2308
    .line 2309
    .line 2310
    .line 2311
    .line 2312
    .line 2313
    .line 2314
    .line 2315
    .line 2316
    .line 2317
    .line 2318
    .line 2319
    .line 2320
    .line 2321
    .line 2322
    .line 2323
    .line 2324
    .line 2325
    .line 2326
    .line 2327
    .line 2328
    .line 2329
    .line 2330
    .line 2331
    .line 2332
    .line 2333
    .line 2334
    .line 2335
    .line 2336
    .line 2337
    .line 2338
    .line 2339
    .line 2340
    .line 2341
    .line 2342
    .line 2343
    .line 2344
    .line 2345
    .line 2346
    .line 2347
    .line 2348
    .line 2349
    .line 2350
    .line 2351
    .line 2352
    .line 2353
    .line 2354
    .line 2355
    .line 2356
    .line 2357
    .line 2358
    .line 2359
    .line 2360
    .line 2361
    .line 2362
    .line 2363
    .line 2364
    .line 2365
    .line 2366
    .line 2367
    .line 2368
    .line 2369
    .line 2370
    .line 2371
    .line 2372
    .line 2373
    .line 2374
    .line 2375
    .line 2376
    .line 2377
    .line 2378
    .line 2379
    .line 2380
    .line 2381
    .line 2382
    .line 2383
    .line 2384
    .line 2385
    .line 2386
    .line 2387
    .line 2388
    .line 2389
    .line 2390
    .line 2391
    .line 2392
    .line 2393
    .line 2394
    .line 2395
    .line 2396
    .line 2397
    .line 2398
    .line 2399
    .line 2400
    .line 2401
    .line 2402
    .line 2403
    .line 2404
    .line 2405
    .line 2406
    .line 2407
    .line 2408
    .line 2409
    .line 2410
    .line 2411
    .line 2412
    .line 2413
    .line 2414
    .line 2415
    .line 2416
    .line 2417
    .line 2418
    .line 2419
    .line 2420
    .line 2421
    .line 2422
    .line 2423
    .line 2424
    .line 2425
    .line 2426
    .line 2427
    .line 2428
    .line 2429
    .line 2430
    .line 2431
    .line 2432
    .line 2433
    .line 2434
    .line 2435
    .line 2436
    .line 2437
    .line 2438
    .line 2439
    .line 2440
    .line 2441
    .line 2442
    .line 2443
    .line 2444
    .line 2445
    .line 2446
    .line 2447
    .line 2448
    .line 2449
    .line 2450
    .line 2451
    .line 2452
    .line 2453
    .line 2454
    .line 2455
    .line 2456
    .line 2457
    .line 2458
    .line 2459
    .line 2460
    .line 2461
    .line 2462
    .line 2463
    .line 2464
    .line 2465
    .line 2466
    .line 2467
    .line 2468
    .line 2469
    .line 2470
    .line 2471
    .line 2472
    .line 2473
    .line 2474
    .line 2475
    .line 2476
    .line 2477
    .line 2478
    .line 2479
    .line 2480
    .line 2481
    .line 2482
    .line 2483
    .line 2484
    .line 2485
    .line 2486
    .line 2487
    .line 2488
    .line 2489
    .line 2490
    .line 2491
    .line 2492
    .line 2493
    .line 2494
    .line 2495
    .line 2496
    .line 2497
    .line 2498
    .line 2499
    .line 2500
    .line 2501
    .line 2502
    .line 2503
    .line 2504
    .line 2505
    .line 2506
    .line 2507
    .line 2508
    .line 2509
    .line 2510
    .line 2511
    .line 2512
    .line 2513
    .line 2514
    .line 2515
    .line 2516
    .line 2517
    .line 2518
    .line 2519
    .line 2520
    .line 2521
    .line 2522
    .line 2523
    .line 2524
    .line 2525
    .line 2526
    .line 2527
    .line 2528
    .line 2529
    .line 2530
    .line 2531
    .line 2532
    .line 2533
    .line 2534
    .line 2535
    .line 2536
    .line 2537
    .line 2538
    .line 2539
    .line 2540
    .line 2541
    .line 2542
    .line 2543
    .line 2544
    .line 2545
    .line 2546
    .line 2547
    .line 2548
    .line 2549
    .line 2550
    .line 2551
    .line 2552
    .line 2553
    .line 2554
    .line 2555
    .line 2556
    .line 2557
    .line 2558
    .line 2559
    .line 2560
    .line 2561
    .line 2562
    .line 2563
    .line 2564
    .line 2565
    .line 2566
    .line 2567
    .line 2568
    .line 2569
    .line 2570
    .line 2571
    .line 2572
    .line 2573
    .line 2574
    .line 2575
    .line 2576
    .line 2577
    .line 2578
    .line 2579
    .line 2580
    .line 2581
    .line 2582
    .line 2583
    .line 2584
    .line 2585
    .line 2586
    .line 2587
    .line 2588
    .line 2589
    .line 2590
    .line 2591
    .line 2592
    .line 2593
    .line 2594
    .line 2595
    .line 2596
    .line 2597
    .line 2598
    .line 2599
    .line 2600
    .line 2601
    .line 2602
    .line 2603
    .line 2604
    .line 2605
    .line 2606
    .line 2607
    .line 2608
    .line 2609
    .line 2610
    .line 2611
    .line 2612
    .line 2613
    .line 2614
    .line 2615
    .line 2616
    .line 2617
    .line 2618
    .line 2619
    .line 2620
    .line 2621
    .line 2622
    .line 2623
    .line 2624
    .line 2625
    .line 2626
    .line 2627
    .line 2628
    .line 2629
    .line 2630
    .line 2631
    .line 2632
    .line 2633
.end method

.method public setConstraintSet(Landroidx/constraintlayout/widget/p;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintSet:Landroidx/constraintlayout/widget/p;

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

.method public setDesignInformation(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    .line 1
    if-nez p1, :cond_2

    .line 2
    .line 3
    instance-of p1, p2, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz p1, :cond_2

    .line 6
    .line 7
    instance-of p1, p3, Ljava/lang/Integer;

    .line 8
    .line 9
    if-eqz p1, :cond_2

    .line 10
    .line 11
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mDesignIds:Ljava/util/HashMap;

    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    new-instance p1, Ljava/util/HashMap;

    .line 16
    .line 17
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mDesignIds:Ljava/util/HashMap;

    .line 21
    .line 22
    :cond_0
    check-cast p2, Ljava/lang/String;

    .line 23
    .line 24
    const-string p1, "/"

    .line 25
    .line 26
    invoke-virtual {p2, p1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    const/4 v0, -0x1

    .line 31
    if-eq p1, v0, :cond_1

    .line 32
    .line 33
    add-int/lit8 p1, p1, 0x1

    .line 34
    .line 35
    invoke-virtual {p2, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    :cond_1
    check-cast p3, Ljava/lang/Integer;

    .line 40
    .line 41
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mDesignIds:Ljava/util/HashMap;

    .line 45
    .line 46
    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    :cond_2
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

.method public setId(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mChildrenByIds:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->remove(I)V

    .line 8
    .line 9
    .line 10
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setId(I)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mChildrenByIds:Landroid/util/SparseArray;

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p1, v0, p0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 20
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setMaxHeight(I)V
    .locals 1

    .line 1
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMaxHeight:I

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMaxHeight:I

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->requestLayout()V

    .line 9
    .line 10
    .line 11
    return-void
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

.method public setMaxWidth(I)V
    .locals 1

    .line 1
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMaxWidth:I

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMaxWidth:I

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->requestLayout()V

    .line 9
    .line 10
    .line 11
    return-void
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

.method public setMinHeight(I)V
    .locals 1

    .line 1
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMinHeight:I

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMinHeight:I

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->requestLayout()V

    .line 9
    .line 10
    .line 11
    return-void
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

.method public setMinWidth(I)V
    .locals 1

    .line 1
    iget v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMinWidth:I

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMinWidth:I

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->requestLayout()V

    .line 9
    .line 10
    .line 11
    return-void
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

.method public setOnConstraintsChanged(Landroidx/constraintlayout/widget/r;)V
    .locals 0

    .line 1
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintLayoutSpec:Landroidx/constraintlayout/widget/i;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setOptimizationLevel(I)V
    .locals 1

    .line 1
    iput p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mOptimizationLevel:I

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 4
    .line 5
    iput p1, v0, Lw/f;->G0:I

    .line 6
    .line 7
    const/16 p1, 0x200

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lw/f;->U(I)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    sput-boolean p1, Lu/c;->q:Z

    .line 14
    .line 15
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

.method public setSelfDimensionBehaviour(Lw/f;IIII)V
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMeasurer:Landroidx/constraintlayout/widget/e;

    .line 2
    .line 3
    iget v1, v0, Landroidx/constraintlayout/widget/e;->e:I

    .line 4
    .line 5
    iget v0, v0, Landroidx/constraintlayout/widget/e;->d:I

    .line 6
    .line 7
    sget-object v2, Lw/d;->k:Lw/d;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    sget-object v4, Lw/d;->l:Lw/d;

    .line 14
    .line 15
    const/4 v5, 0x0

    .line 16
    const/high16 v6, 0x40000000    # 2.0f

    .line 17
    .line 18
    const/high16 v7, -0x80000000

    .line 19
    .line 20
    if-eq p2, v7, :cond_4

    .line 21
    .line 22
    if-eqz p2, :cond_1

    .line 23
    .line 24
    if-eq p2, v6, :cond_0

    .line 25
    .line 26
    move-object p2, v2

    .line 27
    :goto_0
    const/4 p3, 0x0

    .line 28
    goto :goto_2

    .line 29
    :cond_0
    iget p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMaxWidth:I

    .line 30
    .line 31
    sub-int/2addr p2, v0

    .line 32
    invoke-static {p2, p3}, Ljava/lang/Math;->min(II)I

    .line 33
    .line 34
    .line 35
    move-result p3

    .line 36
    move-object p2, v2

    .line 37
    goto :goto_2

    .line 38
    :cond_1
    if-nez v3, :cond_3

    .line 39
    .line 40
    iget p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMinWidth:I

    .line 41
    .line 42
    invoke-static {v5, p2}, Ljava/lang/Math;->max(II)I

    .line 43
    .line 44
    .line 45
    move-result p3

    .line 46
    :cond_2
    :goto_1
    move-object p2, v4

    .line 47
    goto :goto_2

    .line 48
    :cond_3
    move-object p2, v4

    .line 49
    goto :goto_0

    .line 50
    :cond_4
    if-nez v3, :cond_2

    .line 51
    .line 52
    iget p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMinWidth:I

    .line 53
    .line 54
    invoke-static {v5, p2}, Ljava/lang/Math;->max(II)I

    .line 55
    .line 56
    .line 57
    move-result p3

    .line 58
    goto :goto_1

    .line 59
    :goto_2
    if-eq p4, v7, :cond_9

    .line 60
    .line 61
    if-eqz p4, :cond_6

    .line 62
    .line 63
    if-eq p4, v6, :cond_5

    .line 64
    .line 65
    :goto_3
    const/4 p5, 0x0

    .line 66
    goto :goto_5

    .line 67
    :cond_5
    iget p4, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMaxHeight:I

    .line 68
    .line 69
    sub-int/2addr p4, v1

    .line 70
    invoke-static {p4, p5}, Ljava/lang/Math;->min(II)I

    .line 71
    .line 72
    .line 73
    move-result p5

    .line 74
    goto :goto_5

    .line 75
    :cond_6
    if-nez v3, :cond_8

    .line 76
    .line 77
    iget p4, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMinHeight:I

    .line 78
    .line 79
    invoke-static {v5, p4}, Ljava/lang/Math;->max(II)I

    .line 80
    .line 81
    .line 82
    move-result p5

    .line 83
    :cond_7
    :goto_4
    move-object v2, v4

    .line 84
    goto :goto_5

    .line 85
    :cond_8
    move-object v2, v4

    .line 86
    goto :goto_3

    .line 87
    :cond_9
    if-nez v3, :cond_7

    .line 88
    .line 89
    iget p4, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMinHeight:I

    .line 90
    .line 91
    invoke-static {v5, p4}, Ljava/lang/Math;->max(II)I

    .line 92
    .line 93
    .line 94
    move-result p5

    .line 95
    goto :goto_4

    .line 96
    :goto_5
    invoke-virtual {p1}, Lw/e;->q()I

    .line 97
    .line 98
    .line 99
    move-result p4

    .line 100
    const/4 v3, 0x1

    .line 101
    if-ne p3, p4, :cond_a

    .line 102
    .line 103
    invoke-virtual {p1}, Lw/e;->k()I

    .line 104
    .line 105
    .line 106
    move-result p4

    .line 107
    if-eq p5, p4, :cond_b

    .line 108
    .line 109
    :cond_a
    iget-object p4, p1, Lw/f;->v0:Lx/e;

    .line 110
    .line 111
    iput-boolean v3, p4, Lx/e;->c:Z

    .line 112
    .line 113
    :cond_b
    iput v5, p1, Lw/e;->Z:I

    .line 114
    .line 115
    iput v5, p1, Lw/e;->a0:I

    .line 116
    .line 117
    iget p4, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMaxWidth:I

    .line 118
    .line 119
    sub-int/2addr p4, v0

    .line 120
    iget-object v4, p1, Lw/e;->C:[I

    .line 121
    .line 122
    aput p4, v4, v5

    .line 123
    .line 124
    iget p4, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMaxHeight:I

    .line 125
    .line 126
    sub-int/2addr p4, v1

    .line 127
    aput p4, v4, v3

    .line 128
    .line 129
    iput v5, p1, Lw/e;->c0:I

    .line 130
    .line 131
    iput v5, p1, Lw/e;->d0:I

    .line 132
    .line 133
    invoke-virtual {p1, p2}, Lw/e;->K(Lw/d;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p1, p3}, Lw/e;->M(I)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1, v2}, Lw/e;->L(Lw/d;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1, p5}, Lw/e;->J(I)V

    .line 143
    .line 144
    .line 145
    iget p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMinWidth:I

    .line 146
    .line 147
    sub-int/2addr p2, v0

    .line 148
    if-gez p2, :cond_c

    .line 149
    .line 150
    iput v5, p1, Lw/e;->c0:I

    .line 151
    .line 152
    goto :goto_6

    .line 153
    :cond_c
    iput p2, p1, Lw/e;->c0:I

    .line 154
    .line 155
    :goto_6
    iget p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMinHeight:I

    .line 156
    .line 157
    sub-int/2addr p2, v1

    .line 158
    if-gez p2, :cond_d

    .line 159
    .line 160
    iput v5, p1, Lw/e;->d0:I

    .line 161
    .line 162
    return-void

    .line 163
    :cond_d
    iput p2, p1, Lw/e;->d0:I

    .line 164
    .line 165
    return-void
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

.method public setState(III)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintLayoutSpec:Landroidx/constraintlayout/widget/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    int-to-float p2, p2

    .line 6
    int-to-float p3, p3

    .line 7
    invoke-virtual {v0, p1, p2, p3}, Landroidx/constraintlayout/widget/i;->b(IFF)V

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

.method public shouldDelayChildPressedState()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final t(Landroid/util/AttributeSet;I)V
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 2
    .line 3
    iput-object p0, v0, Lw/e;->g0:Landroid/view/View;

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMeasurer:Landroidx/constraintlayout/widget/e;

    .line 6
    .line 7
    iput-object v1, v0, Lw/f;->x0:Landroidx/constraintlayout/widget/e;

    .line 8
    .line 9
    iget-object v0, v0, Lw/f;->v0:Lx/e;

    .line 10
    .line 11
    iput-object v1, v0, Lx/e;->f:Landroidx/constraintlayout/widget/e;

    .line 12
    .line 13
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mChildrenByIds:Landroid/util/SparseArray;

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-virtual {v0, v1, p0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintSet:Landroidx/constraintlayout/widget/p;

    .line 24
    .line 25
    if-eqz p1, :cond_8

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    sget-object v2, Landroidx/constraintlayout/widget/t;->b:[I

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    invoke-virtual {v1, p1, v2, p2, v3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    const/4 v1, 0x0

    .line 43
    :goto_0
    if-ge v1, p2, :cond_7

    .line 44
    .line 45
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getIndex(I)I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    const/16 v4, 0x10

    .line 50
    .line 51
    if-ne v2, v4, :cond_0

    .line 52
    .line 53
    iget v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMinWidth:I

    .line 54
    .line 55
    invoke-virtual {p1, v2, v4}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMinWidth:I

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_0
    const/16 v4, 0x11

    .line 63
    .line 64
    if-ne v2, v4, :cond_1

    .line 65
    .line 66
    iget v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMinHeight:I

    .line 67
    .line 68
    invoke-virtual {p1, v2, v4}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMinHeight:I

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_1
    const/16 v4, 0xe

    .line 76
    .line 77
    if-ne v2, v4, :cond_2

    .line 78
    .line 79
    iget v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMaxWidth:I

    .line 80
    .line 81
    invoke-virtual {p1, v2, v4}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMaxWidth:I

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_2
    const/16 v4, 0xf

    .line 89
    .line 90
    if-ne v2, v4, :cond_3

    .line 91
    .line 92
    iget v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMaxHeight:I

    .line 93
    .line 94
    invoke-virtual {p1, v2, v4}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mMaxHeight:I

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_3
    const/16 v4, 0x71

    .line 102
    .line 103
    if-ne v2, v4, :cond_4

    .line 104
    .line 105
    iget v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mOptimizationLevel:I

    .line 106
    .line 107
    invoke-virtual {p1, v2, v4}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mOptimizationLevel:I

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_4
    const/16 v4, 0x38

    .line 115
    .line 116
    if-ne v2, v4, :cond_5

    .line 117
    .line 118
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    if-eqz v2, :cond_6

    .line 123
    .line 124
    :try_start_0
    invoke-virtual {p0, v2}, Landroidx/constraintlayout/widget/ConstraintLayout;->parseLayoutDescription(I)V
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 125
    .line 126
    .line 127
    goto :goto_2

    .line 128
    :catch_0
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintLayoutSpec:Landroidx/constraintlayout/widget/i;

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_5
    const/16 v4, 0x22

    .line 132
    .line 133
    if-ne v2, v4, :cond_6

    .line 134
    .line 135
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 136
    .line 137
    .line 138
    move-result v2

    .line 139
    :try_start_1
    new-instance v4, Landroidx/constraintlayout/widget/p;

    .line 140
    .line 141
    invoke-direct {v4}, Landroidx/constraintlayout/widget/p;-><init>()V

    .line 142
    .line 143
    .line 144
    iput-object v4, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintSet:Landroidx/constraintlayout/widget/p;

    .line 145
    .line 146
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    invoke-virtual {v4, v5, v2}, Landroidx/constraintlayout/widget/p;->l(Landroid/content/Context;I)V
    :try_end_1
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    .line 151
    .line 152
    .line 153
    goto :goto_1

    .line 154
    :catch_1
    iput-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintSet:Landroidx/constraintlayout/widget/p;

    .line 155
    .line 156
    :goto_1
    iput v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mConstraintSetId:I

    .line 157
    .line 158
    :cond_6
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 159
    .line 160
    goto :goto_0

    .line 161
    :cond_7
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 162
    .line 163
    .line 164
    :cond_8
    iget-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mLayoutWidget:Lw/f;

    .line 165
    .line 166
    iget p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mOptimizationLevel:I

    .line 167
    .line 168
    iput p2, p1, Lw/f;->G0:I

    .line 169
    .line 170
    const/16 p2, 0x200

    .line 171
    .line 172
    invoke-virtual {p1, p2}, Lw/f;->U(I)Z

    .line 173
    .line 174
    .line 175
    move-result p1

    .line 176
    sput-boolean p1, Lu/c;->q:Z

    .line 177
    .line 178
    return-void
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

.method public final v(Lw/e;Landroidx/constraintlayout/widget/d;Landroid/util/SparseArray;II)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->mChildrenByIds:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0, p4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/view/View;

    .line 8
    .line 9
    invoke-virtual {p3, p4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    check-cast p3, Lw/e;

    .line 14
    .line 15
    if-eqz p3, :cond_1

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 20
    .line 21
    .line 22
    move-result-object p4

    .line 23
    instance-of p4, p4, Landroidx/constraintlayout/widget/d;

    .line 24
    .line 25
    if-eqz p4, :cond_1

    .line 26
    .line 27
    const/4 p4, 0x1

    .line 28
    iput-boolean p4, p2, Landroidx/constraintlayout/widget/d;->c0:Z

    .line 29
    .line 30
    const/4 v1, 0x6

    .line 31
    if-ne p5, v1, :cond_0

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Landroidx/constraintlayout/widget/d;

    .line 38
    .line 39
    iput-boolean p4, v0, Landroidx/constraintlayout/widget/d;->c0:Z

    .line 40
    .line 41
    iget-object v0, v0, Landroidx/constraintlayout/widget/d;->p0:Lw/e;

    .line 42
    .line 43
    iput-boolean p4, v0, Lw/e;->E:Z

    .line 44
    .line 45
    :cond_0
    invoke-virtual {p1, v1}, Lw/e;->i(I)Lw/c;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {p3, p5}, Lw/e;->i(I)Lw/c;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    iget p5, p2, Landroidx/constraintlayout/widget/d;->D:I

    .line 54
    .line 55
    iget p2, p2, Landroidx/constraintlayout/widget/d;->C:I

    .line 56
    .line 57
    invoke-virtual {v0, p3, p5, p2, p4}, Lw/c;->b(Lw/c;IIZ)Z

    .line 58
    .line 59
    .line 60
    iput-boolean p4, p1, Lw/e;->E:Z

    .line 61
    .line 62
    const/4 p2, 0x3

    .line 63
    invoke-virtual {p1, p2}, Lw/e;->i(I)Lw/c;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    invoke-virtual {p2}, Lw/c;->j()V

    .line 68
    .line 69
    .line 70
    const/4 p2, 0x5

    .line 71
    invoke-virtual {p1, p2}, Lw/e;->i(I)Lw/c;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1}, Lw/c;->j()V

    .line 76
    .line 77
    .line 78
    :cond_1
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
