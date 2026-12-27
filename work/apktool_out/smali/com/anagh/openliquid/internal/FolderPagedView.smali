.class public Lcom/anagh/openliquid/internal/FolderPagedView;
.super Lcom/anagh/openliquid/internal/O2;
.source "SourceFile"


# static fields
.field public static final M0:[I


# instance fields
.field public final A0:Lcom/anagh/openliquid/internal/X0;

.field public final B0:Ljava/util/HashMap;

.field public final C0:I

.field public final D0:I

.field public final E0:I

.field public F0:I

.field public G0:I

.field public H0:I

.field public I0:Lcom/anagh/openliquid/internal/Folder;

.field public J0:Lcom/anagh/openliquid/internal/FocusIndicatorView;

.field public K0:Lcom/anagh/openliquid/internal/x0;

.field public L0:Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

.field public final y0:Z

.field public final z0:Landroid/view/LayoutInflater;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    sput-object v0, Lcom/anagh/openliquid/internal/FolderPagedView;->M0:[I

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
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/anagh/openliquid/internal/O2;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    new-instance p2, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->B0:Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->b()Lcom/anagh/openliquid/internal/T1;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object v0, p2, Lcom/anagh/openliquid/internal/T1;->e:Lcom/anagh/openliquid/internal/g1;

    .line 16
    .line 17
    iget v1, v0, Lcom/anagh/openliquid/internal/g1;->f:I

    .line 18
    .line 19
    iput v1, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->C0:I

    .line 20
    .line 21
    iget v0, v0, Lcom/anagh/openliquid/internal/g1;->e:I

    .line 22
    .line 23
    iput v0, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->D0:I

    .line 24
    .line 25
    mul-int v1, v1, v0

    .line 26
    .line 27
    iput v1, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->E0:I

    .line 28
    .line 29
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->z0:Landroid/view/LayoutInflater;

    .line 34
    .line 35
    iget-object p1, p2, Lcom/anagh/openliquid/internal/T1;->b:Lcom/anagh/openliquid/internal/X0;

    .line 36
    .line 37
    iput-object p1, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->A0:Lcom/anagh/openliquid/internal/X0;

    .line 38
    .line 39
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-static {p1}, Lcom/anagh/openliquid/internal/f3;->z(Landroid/content/res/Resources;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->y0:Z

    .line 48
    .line 49
    const/4 p1, 0x1

    .line 50
    invoke-virtual {p0, p1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 51
    .line 52
    .line 53
    return-void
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

.method private setupContentDimensions(I)V
    .locals 3

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->F0:I

    .line 2
    .line 3
    iget p1, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->C0:I

    .line 4
    .line 5
    iput p1, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->G0:I

    .line 6
    .line 7
    iget p1, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->D0:I

    .line 8
    .line 9
    iput p1, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->H0:I

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getPageCount()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    add-int/lit8 p1, p1, -0x1

    .line 16
    .line 17
    :goto_0
    if-ltz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lcom/anagh/openliquid/internal/CellLayout;

    .line 24
    .line 25
    iget v1, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->G0:I

    .line 26
    .line 27
    iget v2, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->H0:I

    .line 28
    .line 29
    invoke-virtual {v0, v1, v2}, Lcom/anagh/openliquid/internal/CellLayout;->H(II)V

    .line 30
    .line 31
    .line 32
    add-int/lit8 p1, p1, -0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    return-void
    .line 36
    .line 37
    .line 38
    .line 39
.end method


# virtual methods
.method public final A0(Lcom/anagh/openliquid/internal/W2;)Lcom/anagh/openliquid/internal/BubbleTextView;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->z0:Landroid/view/LayoutInflater;

    .line 2
    .line 3
    const v1, 0x7f0d0072

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-virtual {v0, v1, v2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 13
    .line 14
    iget-object v1, p1, Lcom/anagh/openliquid/internal/W2;->G:Landroid/graphics/Bitmap;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->A0:Lcom/anagh/openliquid/internal/X0;

    .line 17
    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1, v2}, Lcom/anagh/openliquid/internal/W2;->i(Lcom/anagh/openliquid/internal/X0;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object v1, p1, Lcom/anagh/openliquid/internal/W2;->G:Landroid/graphics/Bitmap;

    .line 24
    .line 25
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, p1, v2, v3}, Lcom/anagh/openliquid/internal/BubbleTextView;->m0(Lcom/anagh/openliquid/internal/W2;Lcom/anagh/openliquid/internal/X0;Z)V

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->I0:Lcom/anagh/openliquid/internal/Folder;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->I0:Lcom/anagh/openliquid/internal/Folder;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->J0:Lcom/anagh/openliquid/internal/FocusIndicatorView;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 44
    .line 45
    .line 46
    const/16 v1, 0x559

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/BubbleTextView;->setLongPressTimeout(I)V

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->K0:Lcom/anagh/openliquid/internal/x0;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->I0:Lcom/anagh/openliquid/internal/Folder;

    .line 57
    .line 58
    iget-object v1, v1, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 59
    .line 60
    iget v1, v1, Lcom/anagh/openliquid/internal/Launcher;->mIconTextColor:I

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/BubbleTextView;->setTextColor(I)V

    .line 63
    .line 64
    .line 65
    new-instance v1, Lcom/anagh/openliquid/internal/L;

    .line 66
    .line 67
    iget v2, p1, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 68
    .line 69
    iget v3, p1, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 70
    .line 71
    iget v4, p1, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 72
    .line 73
    iget p1, p1, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 74
    .line 75
    invoke-direct {v1, v2, v3, v4, p1}, Lcom/anagh/openliquid/internal/L;-><init>(IIII)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 79
    .line 80
    .line 81
    return-object v0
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

.method public final B0()V
    .locals 2

    .line 1
    invoke-static {}, Lw3/M;->K()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/FolderPagedView;->getCurrentCellLayout()Lcom/anagh/openliquid/internal/CellLayout;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/V2;->r(F)V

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

.method public final C0(I)V
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/anagh/openliquid/internal/CellLayout;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    add-int/lit8 v0, v0, -0x1

    .line 18
    .line 19
    :goto_0
    if-ltz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/BubbleTextView;->x0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    .line 30
    add-int/lit8 v0, v0, -0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
    .line 38
    .line 39
.end method

.method public final M(I)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/anagh/openliquid/internal/CellLayout;

    .line 6
    .line 7
    return-object p1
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

.method public final N(I)Lcom/bumptech/glide/manager/e;
    .locals 1

    .line 1
    new-instance p1, Lcom/bumptech/glide/manager/e;

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    invoke-direct {p1, v0}, Lcom/bumptech/glide/manager/e;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-object p1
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

.method public final W()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/O2;->b0:Lcom/anagh/openliquid/internal/N2;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/FolderPagedView;->M(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-interface {v0, v1, v2}, Lcom/anagh/openliquid/internal/N2;->onPageSwitch(Landroid/view/View;I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/O2;->h0:Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getPageIndicatorDescription()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/O2;->p0:Z

    .line 32
    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    iget-object v0, p0, Lcom/anagh/openliquid/internal/O2;->h0:Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->setActiveMarker(I)V

    .line 42
    .line 43
    .line 44
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->I0:Lcom/anagh/openliquid/internal/Folder;

    .line 45
    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Folder;->f0()V

    .line 49
    .line 50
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

.method public final Y()V
    .locals 3

    .line 1
    sget-object v0, Lcom/anagh/openliquid/internal/FolderPagedView;->M0:[I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/O2;->P([I)V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    aget v1, v0, v1

    .line 8
    .line 9
    :goto_0
    const/4 v2, 0x1

    .line 10
    aget v2, v0, v2

    .line 11
    .line 12
    if-gt v1, v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/FolderPagedView;->C0(I)V

    .line 15
    .line 16
    .line 17
    add-int/lit8 v1, v1, 0x1

    .line 18
    .line 19
    goto :goto_0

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

.method public final Z()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/O2;->d0:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/FolderPagedView;->B0()V

    .line 5
    .line 6
    .line 7
    return-void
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

.method public getAccessibilityDescription()Ljava/lang/String;
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f1200c4

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget v1, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->G0:I

    .line 13
    .line 14
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget v2, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->H0:I

    .line 19
    .line 20
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const/4 v3, 0x2

    .line 25
    new-array v3, v3, [Ljava/lang/Object;

    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    aput-object v1, v3, v4

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    aput-object v2, v3, v1

    .line 32
    .line 33
    invoke-static {v0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    return-object v0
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

.method public getAllocatedContentSize()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->F0:I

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

.method public getChildGap()I
    .locals 2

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
    add-int/2addr v1, v0

    .line 10
    return v1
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

.method public getCurrentCellLayout()Lcom/anagh/openliquid/internal/CellLayout;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/anagh/openliquid/internal/CellLayout;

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

.method public getDesiredHeight()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getPageCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-lez v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/anagh/openliquid/internal/CellLayout;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getDesiredHeight()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    add-int/2addr v1, v0

    .line 23
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    add-int/2addr v0, v1

    .line 28
    return v0

    .line 29
    :cond_0
    return v1
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public getDesiredWidth()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getPageCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-lez v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/anagh/openliquid/internal/CellLayout;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getDesiredWidth()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    add-int/2addr v1, v0

    .line 23
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    add-int/2addr v0, v1

    .line 28
    return v0

    .line 29
    :cond_0
    return v1
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public getFirstItem()Landroid/view/View;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ge v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    return-object v0

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/FolderPagedView;->getCurrentCellLayout()Lcom/anagh/openliquid/internal/CellLayout;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget v1, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->G0:I

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    if-lez v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0, v2, v2}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0

    .line 28
    :cond_1
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    return-object v0
    .line 33
.end method

.method public getItemCount()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 6
    .line 7
    if-gez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return v0

    .line 11
    :cond_0
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Lcom/anagh/openliquid/internal/CellLayout;

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    iget v2, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->E0:I

    .line 26
    .line 27
    mul-int v0, v0, v2

    .line 28
    .line 29
    add-int/2addr v0, v1

    .line 30
    return v0
    .line 31
    .line 32
    .line 33
.end method

.method public getLastItem()Landroid/view/View;
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ge v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    return-object v0

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/FolderPagedView;->getCurrentCellLayout()Lcom/anagh/openliquid/internal/CellLayout;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    sub-int/2addr v2, v1

    .line 23
    iget v1, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->G0:I

    .line 24
    .line 25
    if-lez v1, :cond_1

    .line 26
    .line 27
    rem-int v3, v2, v1

    .line 28
    .line 29
    div-int/2addr v2, v1

    .line 30
    invoke-virtual {v0, v3, v2}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    return-object v0

    .line 35
    :cond_1
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    return-object v0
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

.method public final h0(I)V
    .locals 8

    .line 1
    invoke-static {}, Lw3/M;->K()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getCurrentPage()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    add-int/lit8 v1, p1, -0x1

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    :goto_0
    add-int/lit8 v3, v0, -0x1

    .line 24
    .line 25
    add-int/lit8 v4, p1, 0x1

    .line 26
    .line 27
    invoke-static {v3, v4}, Ljava/lang/Math;->min(II)I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-gt v1, v3, :cond_4

    .line 32
    .line 33
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Lcom/anagh/openliquid/internal/CellLayout;

    .line 38
    .line 39
    if-eqz v3, :cond_3

    .line 40
    .line 41
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    if-eqz v4, :cond_3

    .line 46
    .line 47
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-virtual {v3}, Landroid/view/ViewGroup;->getChildCount()I

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    const/4 v5, 0x0

    .line 56
    :goto_1
    if-ge v5, v4, :cond_2

    .line 57
    .line 58
    invoke-virtual {v3, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    instance-of v7, v6, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 63
    .line 64
    if-eqz v7, :cond_1

    .line 65
    .line 66
    check-cast v6, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 67
    .line 68
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 69
    .line 70
    .line 71
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_2
    const/high16 v4, 0x3f800000    # 1.0f

    .line 75
    .line 76
    invoke-virtual {v3, v4}, Lcom/anagh/openliquid/internal/V2;->r(F)V

    .line 77
    .line 78
    .line 79
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_4
    :goto_2
    return-void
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

.method public setFolder(Lcom/anagh/openliquid/internal/Folder;)V
    .locals 5

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->I0:Lcom/anagh/openliquid/internal/Folder;

    .line 2
    .line 3
    const v0, 0x7f0a01ec

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/anagh/openliquid/internal/FocusIndicatorView;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->J0:Lcom/anagh/openliquid/internal/FocusIndicatorView;

    .line 13
    .line 14
    new-instance v0, Lcom/anagh/openliquid/internal/x0;

    .line 15
    .line 16
    invoke-direct {v0, p1}, Lcom/anagh/openliquid/internal/x0;-><init>(Lcom/anagh/openliquid/internal/Folder;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->K0:Lcom/anagh/openliquid/internal/x0;

    .line 20
    .line 21
    const v0, 0x7f0a01f1

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

    .line 29
    .line 30
    iput-object p1, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->L0:Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

    .line 31
    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->setHasBackground(Z)V

    .line 36
    .line 37
    .line 38
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->b()Lcom/anagh/openliquid/internal/T1;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/T1;->d()Lcom/anagh/openliquid/internal/Launcher;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iget-object v0, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->L0:Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iget p1, p1, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 57
    .line 58
    int-to-double v1, p1

    .line 59
    const-wide v3, 0x3ff999999999999aL    # 1.6

    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    mul-double v1, v1, v3

    .line 65
    .line 66
    double-to-int p1, v1

    .line 67
    iput p1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 68
    .line 69
    :cond_0
    return-void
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

.method public setMarkerScale(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->L0:Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->setMarkerScale(F)V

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

.method public final w0(Landroid/view/View;Lcom/anagh/openliquid/internal/W2;I)V
    .locals 7

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->E0:I

    .line 2
    .line 3
    rem-int v1, p3, v0

    .line 4
    .line 5
    div-int v0, p3, v0

    .line 6
    .line 7
    iput p3, p2, Lcom/anagh/openliquid/internal/i1;->u:I

    .line 8
    .line 9
    iget p3, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->G0:I

    .line 10
    .line 11
    rem-int v2, v1, p3

    .line 12
    .line 13
    iput v2, p2, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 14
    .line 15
    div-int/2addr v1, p3

    .line 16
    iput v1, p2, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    move-object v5, p3

    .line 23
    check-cast v5, Lcom/anagh/openliquid/internal/L;

    .line 24
    .line 25
    iget p3, p2, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 26
    .line 27
    iput p3, v5, Lcom/anagh/openliquid/internal/L;->a:I

    .line 28
    .line 29
    iget p3, p2, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 30
    .line 31
    iput p3, v5, Lcom/anagh/openliquid/internal/L;->b:I

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    move-object v1, p3

    .line 38
    check-cast v1, Lcom/anagh/openliquid/internal/CellLayout;

    .line 39
    .line 40
    iget-object p3, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->I0:Lcom/anagh/openliquid/internal/Folder;

    .line 41
    .line 42
    iget-object p3, p3, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 43
    .line 44
    invoke-virtual {p3, p2}, Lcom/anagh/openliquid/internal/Launcher;->getViewIdForItem(Lcom/anagh/openliquid/internal/i1;)I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    const/4 v6, 0x1

    .line 49
    const/4 v3, -0x1

    .line 50
    move-object v2, p1

    .line 51
    invoke-virtual/range {v1 .. v6}, Lcom/anagh/openliquid/internal/CellLayout;->a(Landroid/view/View;IILcom/anagh/openliquid/internal/L;Z)Z

    .line 52
    .line 53
    .line 54
    return-void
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

.method public final x0()I
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/FolderPagedView;->getItemCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->I0:Lcom/anagh/openliquid/internal/Folder;

    .line 8
    .line 9
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Folder;->getItemsInReadingOrder()Ljava/util/ArrayList;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-virtual {v1, v0, v2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-virtual {p0, v2, v1, v3}, Lcom/anagh/openliquid/internal/FolderPagedView;->y0(ILjava/util/ArrayList;Z)V

    .line 26
    .line 27
    .line 28
    iget v1, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->E0:I

    .line 29
    .line 30
    div-int v1, v0, v1

    .line 31
    .line 32
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/O2;->setCurrentPage(I)V

    .line 33
    .line 34
    .line 35
    return v0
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

.method public final y0(ILjava/util/ArrayList;Z)V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    :goto_0
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    if-ge v3, v4, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    check-cast v4, Lcom/anagh/openliquid/internal/CellLayout;

    .line 21
    .line 22
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/CellLayout;->removeAllViews()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    add-int/lit8 v3, v3, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-direct/range {p0 .. p1}, Lcom/anagh/openliquid/internal/FolderPagedView;->setupContentDimensions(I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const/4 v3, 0x0

    .line 39
    move-object v5, v3

    .line 40
    const/4 v4, 0x0

    .line 41
    const/4 v6, 0x0

    .line 42
    const/4 v7, 0x0

    .line 43
    :goto_1
    const/4 v8, 0x1

    .line 44
    move/from16 v9, p1

    .line 45
    .line 46
    if-ge v4, v9, :cond_9

    .line 47
    .line 48
    invoke-virtual/range {p2 .. p2}, Ljava/util/ArrayList;->size()I

    .line 49
    .line 50
    .line 51
    move-result v10

    .line 52
    if-le v10, v4, :cond_1

    .line 53
    .line 54
    move-object/from16 v10, p2

    .line 55
    .line 56
    invoke-virtual {v10, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v11

    .line 60
    check-cast v11, Landroid/view/View;

    .line 61
    .line 62
    move-object v13, v11

    .line 63
    goto :goto_2

    .line 64
    :cond_1
    move-object/from16 v10, p2

    .line 65
    .line 66
    move-object v13, v3

    .line 67
    :goto_2
    if-eqz v5, :cond_3

    .line 68
    .line 69
    iget v11, v0, Lcom/anagh/openliquid/internal/FolderPagedView;->E0:I

    .line 70
    .line 71
    if-lt v6, v11, :cond_2

    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_2
    :goto_3
    move-object v12, v5

    .line 75
    goto :goto_6

    .line 76
    :cond_3
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    if-eqz v5, :cond_4

    .line 81
    .line 82
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    check-cast v5, Lcom/anagh/openliquid/internal/CellLayout;

    .line 87
    .line 88
    goto :goto_5

    .line 89
    :cond_4
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    check-cast v5, Lcom/anagh/openliquid/internal/Launcher;

    .line 94
    .line 95
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    new-instance v6, Lcom/anagh/openliquid/internal/CellLayout;

    .line 100
    .line 101
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 102
    .line 103
    .line 104
    move-result-object v11

    .line 105
    invoke-direct {v6, v11, v3}, Lcom/anagh/openliquid/internal/CellLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 106
    .line 107
    .line 108
    iget v11, v5, Lcom/anagh/openliquid/internal/b0;->N:I

    .line 109
    .line 110
    iget v5, v5, Lcom/anagh/openliquid/internal/b0;->O:I

    .line 111
    .line 112
    iput v11, v6, Lcom/anagh/openliquid/internal/CellLayout;->l:I

    .line 113
    .line 114
    iput v11, v6, Lcom/anagh/openliquid/internal/CellLayout;->n:I

    .line 115
    .line 116
    iput v5, v6, Lcom/anagh/openliquid/internal/CellLayout;->m:I

    .line 117
    .line 118
    iput v5, v6, Lcom/anagh/openliquid/internal/CellLayout;->o:I

    .line 119
    .line 120
    iget v12, v6, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 121
    .line 122
    iget v14, v6, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 123
    .line 124
    iget-object v15, v6, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 125
    .line 126
    invoke-virtual {v15, v11, v5, v12, v14}, Lcom/anagh/openliquid/internal/V2;->o(IIII)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    invoke-virtual {v5, v2}, Landroid/view/ViewGroup;->setMotionEventSplittingEnabled(Z)V

    .line 134
    .line 135
    .line 136
    const/4 v5, 0x2

    .line 137
    invoke-virtual {v6, v5}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v6, v8}, Lcom/anagh/openliquid/internal/CellLayout;->setInvertIfRtl(Z)V

    .line 141
    .line 142
    .line 143
    iget v5, v0, Lcom/anagh/openliquid/internal/FolderPagedView;->G0:I

    .line 144
    .line 145
    iget v8, v0, Lcom/anagh/openliquid/internal/FolderPagedView;->H0:I

    .line 146
    .line 147
    invoke-virtual {v6, v5, v8}, Lcom/anagh/openliquid/internal/CellLayout;->H(II)V

    .line 148
    .line 149
    .line 150
    new-instance v5, Lcom/anagh/openliquid/internal/M2;

    .line 151
    .line 152
    const/4 v8, -0x2

    .line 153
    invoke-direct {v5, v8, v8}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 154
    .line 155
    .line 156
    iput-boolean v2, v5, Lcom/anagh/openliquid/internal/M2;->a:Z

    .line 157
    .line 158
    const/4 v8, -0x1

    .line 159
    invoke-virtual {v0, v6, v8, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 160
    .line 161
    .line 162
    move-object v5, v6

    .line 163
    :goto_5
    const/4 v6, 0x0

    .line 164
    goto :goto_3

    .line 165
    :goto_6
    if-eqz v13, :cond_7

    .line 166
    .line 167
    invoke-virtual {v13}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 168
    .line 169
    .line 170
    move-result-object v5

    .line 171
    check-cast v5, Lcom/anagh/openliquid/internal/L;

    .line 172
    .line 173
    iget v8, v0, Lcom/anagh/openliquid/internal/FolderPagedView;->G0:I

    .line 174
    .line 175
    rem-int v11, v6, v8

    .line 176
    .line 177
    div-int v8, v6, v8

    .line 178
    .line 179
    invoke-virtual {v13}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v14

    .line 183
    check-cast v14, Lcom/anagh/openliquid/internal/i1;

    .line 184
    .line 185
    iget v15, v14, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 186
    .line 187
    if-ne v15, v11, :cond_6

    .line 188
    .line 189
    iget v15, v14, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 190
    .line 191
    if-ne v15, v8, :cond_6

    .line 192
    .line 193
    iget v15, v14, Lcom/anagh/openliquid/internal/i1;->u:I

    .line 194
    .line 195
    if-eq v15, v7, :cond_5

    .line 196
    .line 197
    goto :goto_7

    .line 198
    :cond_5
    move/from16 v23, v4

    .line 199
    .line 200
    goto :goto_8

    .line 201
    :cond_6
    :goto_7
    iput v11, v14, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 202
    .line 203
    iput v8, v14, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 204
    .line 205
    iput v7, v14, Lcom/anagh/openliquid/internal/i1;->u:I

    .line 206
    .line 207
    if-eqz p3, :cond_5

    .line 208
    .line 209
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 210
    .line 211
    .line 212
    move-result-object v15

    .line 213
    iget-object v8, v0, Lcom/anagh/openliquid/internal/FolderPagedView;->I0:Lcom/anagh/openliquid/internal/Folder;

    .line 214
    .line 215
    iget-object v8, v8, Lcom/anagh/openliquid/internal/Folder;->s:Lcom/anagh/openliquid/internal/P0;

    .line 216
    .line 217
    move/from16 v23, v4

    .line 218
    .line 219
    iget-wide v3, v8, Lcom/anagh/openliquid/internal/i1;->k:J

    .line 220
    .line 221
    iget v8, v14, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 222
    .line 223
    iget v11, v14, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 224
    .line 225
    const-wide/16 v19, 0x0

    .line 226
    .line 227
    move-wide/from16 v17, v3

    .line 228
    .line 229
    move/from16 v21, v8

    .line 230
    .line 231
    move/from16 v22, v11

    .line 232
    .line 233
    move-object/from16 v16, v14

    .line 234
    .line 235
    invoke-static/range {v15 .. v22}, Lcom/anagh/openliquid/internal/LauncherModel;->d(Landroid/content/Context;Lcom/anagh/openliquid/internal/i1;JJII)V

    .line 236
    .line 237
    .line 238
    :goto_8
    iget v3, v14, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 239
    .line 240
    iput v3, v5, Lcom/anagh/openliquid/internal/L;->a:I

    .line 241
    .line 242
    iget v3, v14, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 243
    .line 244
    iput v3, v5, Lcom/anagh/openliquid/internal/L;->b:I

    .line 245
    .line 246
    iget-object v3, v0, Lcom/anagh/openliquid/internal/FolderPagedView;->I0:Lcom/anagh/openliquid/internal/Folder;

    .line 247
    .line 248
    iget-object v3, v3, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 249
    .line 250
    invoke-virtual {v3, v14}, Lcom/anagh/openliquid/internal/Launcher;->getViewIdForItem(Lcom/anagh/openliquid/internal/i1;)I

    .line 251
    .line 252
    .line 253
    move-result v15

    .line 254
    const/16 v17, 0x1

    .line 255
    .line 256
    const/4 v14, -0x1

    .line 257
    move-object/from16 v16, v5

    .line 258
    .line 259
    invoke-virtual/range {v12 .. v17}, Lcom/anagh/openliquid/internal/CellLayout;->a(Landroid/view/View;IILcom/anagh/openliquid/internal/L;Z)Z

    .line 260
    .line 261
    .line 262
    const/16 v3, 0x9

    .line 263
    .line 264
    if-ge v7, v3, :cond_8

    .line 265
    .line 266
    instance-of v3, v13, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 267
    .line 268
    if-eqz v3, :cond_8

    .line 269
    .line 270
    check-cast v13, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 271
    .line 272
    invoke-virtual {v13}, Lcom/anagh/openliquid/internal/BubbleTextView;->x0()V

    .line 273
    .line 274
    .line 275
    goto :goto_9

    .line 276
    :cond_7
    move/from16 v23, v4

    .line 277
    .line 278
    :cond_8
    :goto_9
    add-int/lit8 v7, v7, 0x1

    .line 279
    .line 280
    add-int/lit8 v6, v6, 0x1

    .line 281
    .line 282
    add-int/lit8 v4, v23, 0x1

    .line 283
    .line 284
    move-object v5, v12

    .line 285
    const/4 v3, 0x0

    .line 286
    goto/16 :goto_1

    .line 287
    .line 288
    :cond_9
    const/4 v3, 0x0

    .line 289
    :goto_a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 290
    .line 291
    .line 292
    move-result v4

    .line 293
    if-eqz v4, :cond_a

    .line 294
    .line 295
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v3

    .line 299
    check-cast v3, Landroid/view/View;

    .line 300
    .line 301
    invoke-virtual {v0, v3}, Lcom/anagh/openliquid/internal/O2;->removeView(Landroid/view/View;)V

    .line 302
    .line 303
    .line 304
    const/4 v3, 0x1

    .line 305
    goto :goto_a

    .line 306
    :cond_a
    if-eqz v3, :cond_b

    .line 307
    .line 308
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/O2;->setCurrentPage(I)V

    .line 309
    .line 310
    .line 311
    :cond_b
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/O2;->getPageCount()I

    .line 312
    .line 313
    .line 314
    move-result v1

    .line 315
    if-le v1, v8, :cond_c

    .line 316
    .line 317
    const/4 v1, 0x1

    .line 318
    goto :goto_b

    .line 319
    :cond_c
    const/4 v1, 0x0

    .line 320
    :goto_b
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/O2;->setEnableOverscroll(Z)V

    .line 321
    .line 322
    .line 323
    iget-object v1, v0, Lcom/anagh/openliquid/internal/FolderPagedView;->L0:Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

    .line 324
    .line 325
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/O2;->getPageCount()I

    .line 326
    .line 327
    .line 328
    move-result v3

    .line 329
    if-le v3, v8, :cond_d

    .line 330
    .line 331
    goto :goto_c

    .line 332
    :cond_d
    const/16 v2, 0x8

    .line 333
    .line 334
    :goto_c
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 335
    .line 336
    .line 337
    return-void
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
.end method

.method public final z0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/FolderPagedView;->B0:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    new-instance v1, Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Ljava/util/Map$Entry;

    .line 33
    .line 34
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Landroid/view/View;

    .line 39
    .line 40
    invoke-virtual {v2}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v2}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 45
    .line 46
    .line 47
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Ljava/lang/Runnable;

    .line 52
    .line 53
    invoke-interface {v1}, Ljava/lang/Runnable;->run()V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    return-void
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
