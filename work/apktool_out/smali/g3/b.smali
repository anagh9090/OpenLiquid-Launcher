.class public final Lg3/b;
.super Lg3/a;
.source "SourceFile"


# instance fields
.field public final F:I

.field public final G:Lcom/anagh/openliquid/internal/FolderPagedView;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/CellLayout;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lg3/a;-><init>(Lcom/anagh/openliquid/internal/CellLayout;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 9
    .line 10
    iput-object v0, p0, Lg3/b;->G:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/CellLayout;->getCountX()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    mul-int v1, v1, v0

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/CellLayout;->getCountY()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    mul-int p1, p1, v1

    .line 27
    .line 28
    iput p1, p0, Lg3/b;->F:I

    .line 29
    .line 30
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
.method public final H(I)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p1, p0, Lg3/a;->B:Landroid/content/Context;

    .line 2
    .line 3
    const v0, 0x7f1200f6

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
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

.method public final J(I)Ljava/lang/String;
    .locals 2

    .line 1
    iget v0, p0, Lg3/b;->F:I

    .line 2
    .line 3
    add-int/2addr p1, v0

    .line 4
    const/4 v0, 0x1

    .line 5
    add-int/2addr p1, v0

    .line 6
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-array v0, v0, [Ljava/lang/Object;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    aput-object p1, v0, v1

    .line 14
    .line 15
    iget-object p1, p0, Lg3/a;->B:Landroid/content/Context;

    .line 16
    .line 17
    const v1, 0x7f120134

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v1, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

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

.method public final K(I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lg3/b;->G:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/FolderPagedView;->getAllocatedContentSize()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lg3/b;->F:I

    .line 8
    .line 9
    sub-int/2addr v0, v1

    .line 10
    add-int/lit8 v0, v0, -0x1

    .line 11
    .line 12
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1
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
