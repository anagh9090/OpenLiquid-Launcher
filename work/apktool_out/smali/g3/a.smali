.class public abstract Lg3/a;
.super LV/b;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# static fields
.field public static final E:[I


# instance fields
.field public final A:Lcom/anagh/openliquid/internal/CellLayout;

.field public final B:Landroid/content/Context;

.field public final C:Lg3/d;

.field public final D:Landroid/graphics/Rect;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    sput-object v0, Lg3/a;->E:[I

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

.method public constructor <init>(Lcom/anagh/openliquid/internal/CellLayout;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, LV/b;-><init>(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/Rect;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lg3/a;->D:Landroid/graphics/Rect;

    .line 10
    .line 11
    iput-object p1, p0, Lg3/a;->A:Lcom/anagh/openliquid/internal/CellLayout;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lg3/a;->B:Landroid/content/Context;

    .line 18
    .line 19
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->b()Lcom/anagh/openliquid/internal/T1;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget-object p1, p1, Lcom/anagh/openliquid/internal/T1;->f:Lg3/d;

    .line 24
    .line 25
    iput-object p1, p0, Lg3/a;->C:Lg3/d;

    .line 26
    .line 27
    return-void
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


# virtual methods
.method public final A(II)Z
    .locals 2

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    const/high16 p2, -0x80000000

    .line 6
    .line 7
    if-eq p1, p2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lg3/a;->H(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p0, p1}, Lg3/a;->I(I)Landroid/graphics/Rect;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v0, p0, Lg3/a;->C:Lg3/d;

    .line 18
    .line 19
    iget-object v1, p0, Lg3/a;->A:Lcom/anagh/openliquid/internal/CellLayout;

    .line 20
    .line 21
    invoke-virtual {v0, v1, p1, p2}, Lg3/d;->c(Landroid/view/View;Landroid/graphics/Rect;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const/4 p1, 0x1

    .line 25
    return p1

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    return p1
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

.method public final B(ILandroid/view/accessibility/AccessibilityEvent;)V
    .locals 1

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lg3/a;->B:Landroid/content/Context;

    .line 6
    .line 7
    const v0, 0x7f120027

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityRecord;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 19
    .line 20
    const-string p2, "Invalid virtual view id"

    .line 21
    .line 22
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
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

.method public final D(ILP/g;)V
    .locals 1

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lg3/a;->J(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p2, v0}, LP/g;->k(Ljava/lang/CharSequence;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lg3/a;->I(I)Landroid/graphics/Rect;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object v0, p2, LP/g;->a:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setBoundsInParent(Landroid/graphics/Rect;)V

    .line 19
    .line 20
    .line 21
    const/16 p1, 0x10

    .line 22
    .line 23
    invoke-virtual {p2, p1}, LP/g;->a(I)V

    .line 24
    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    invoke-virtual {v0, p1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClickable(Z)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setFocusable(Z)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 35
    .line 36
    const-string p2, "Invalid virtual view id"

    .line 37
    .line 38
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p1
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

.method public abstract H(I)Ljava/lang/String;
.end method

.method public final I(I)Landroid/graphics/Rect;
    .locals 8

    .line 1
    iget-object v0, p0, Lg3/a;->A:Lcom/anagh/openliquid/internal/CellLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getCountX()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    rem-int v3, p1, v1

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getCountX()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    div-int v4, p1, v0

    .line 14
    .line 15
    iget-object p1, p0, Lg3/a;->C:Lg3/d;

    .line 16
    .line 17
    iget-object p1, p1, Lg3/d;->m:LG/d;

    .line 18
    .line 19
    iget-object p1, p1, LG/d;->c:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p1, Lcom/anagh/openliquid/internal/i1;

    .line 22
    .line 23
    iget v5, p1, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 24
    .line 25
    iget v6, p1, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 26
    .line 27
    iget-object v7, p0, Lg3/a;->D:Landroid/graphics/Rect;

    .line 28
    .line 29
    iget-object v2, p0, Lg3/a;->A:Lcom/anagh/openliquid/internal/CellLayout;

    .line 30
    .line 31
    invoke-virtual/range {v2 .. v7}, Lcom/anagh/openliquid/internal/CellLayout;->g(IIIILandroid/graphics/Rect;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lg3/a;->D:Landroid/graphics/Rect;

    .line 35
    .line 36
    return-object p1
    .line 37
    .line 38
    .line 39
.end method

.method public abstract J(I)Ljava/lang/String;
.end method

.method public abstract K(I)I
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget p1, p0, LV/b;->u:I

    .line 2
    .line 3
    const/16 v0, 0x10

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0}, Lg3/a;->A(II)Z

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

.method public final w(FF)I
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p1, v0

    .line 3
    .line 4
    if-ltz v1, :cond_1

    .line 5
    .line 6
    cmpg-float v0, p2, v0

    .line 7
    .line 8
    if-ltz v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Lg3/a;->A:Lcom/anagh/openliquid/internal/CellLayout;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    int-to-float v1, v1

    .line 17
    cmpl-float v1, p1, v1

    .line 18
    .line 19
    if-gtz v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    int-to-float v1, v1

    .line 26
    cmpl-float v1, p2, v1

    .line 27
    .line 28
    if-lez v1, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    float-to-int p1, p1

    .line 32
    float-to-int p2, p2

    .line 33
    sget-object v1, Lg3/a;->E:[I

    .line 34
    .line 35
    invoke-virtual {v0, p1, p2, v1}, Lcom/anagh/openliquid/internal/CellLayout;->C(II[I)V

    .line 36
    .line 37
    .line 38
    const/4 p1, 0x0

    .line 39
    aget p1, v1, p1

    .line 40
    .line 41
    const/4 p2, 0x1

    .line 42
    aget p2, v1, p2

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getCountX()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    mul-int v0, v0, p2

    .line 49
    .line 50
    add-int/2addr v0, p1

    .line 51
    invoke-virtual {p0, v0}, Lg3/a;->K(I)I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    return p1

    .line 56
    :cond_1
    :goto_0
    const/high16 p1, -0x80000000

    .line 57
    .line 58
    return p1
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

.method public final x(Ljava/util/ArrayList;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lg3/a;->A:Lcom/anagh/openliquid/internal/CellLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getCountX()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getCountY()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    mul-int v0, v0, v1

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    if-ge v1, v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0, v1}, Lg3/a;->K(I)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-ne v2, v1, :cond_0

    .line 21
    .line 22
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object v2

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
