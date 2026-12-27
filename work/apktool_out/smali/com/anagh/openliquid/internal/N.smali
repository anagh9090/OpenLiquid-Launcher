.class public final Lcom/anagh/openliquid/internal/N;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field public k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/O;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/O;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/anagh/openliquid/internal/N;->l:Lcom/anagh/openliquid/internal/O;

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput p1, p0, Lcom/anagh/openliquid/internal/N;->k:I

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


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 2

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    .line 3
    check-cast p2, Landroid/view/View;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/N;->l:Lcom/anagh/openliquid/internal/O;

    .line 6
    .line 7
    iget-object v1, v0, Lcom/anagh/openliquid/internal/O;->b:Lcom/anagh/openliquid/internal/K;

    .line 8
    .line 9
    iget-object v1, v1, Lcom/anagh/openliquid/internal/K;->a:Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/anagh/openliquid/internal/I;

    .line 16
    .line 17
    iget-object v0, v0, Lcom/anagh/openliquid/internal/O;->b:Lcom/anagh/openliquid/internal/K;

    .line 18
    .line 19
    iget-object v0, v0, Lcom/anagh/openliquid/internal/K;->a:Ljava/util/HashMap;

    .line 20
    .line 21
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    check-cast p2, Lcom/anagh/openliquid/internal/I;

    .line 26
    .line 27
    iget v0, p0, Lcom/anagh/openliquid/internal/N;->k:I

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    if-eq v0, v1, :cond_1

    .line 33
    .line 34
    const/4 v1, 0x2

    .line 35
    if-eq v0, v1, :cond_0

    .line 36
    .line 37
    iget p1, p1, Lcom/anagh/openliquid/internal/I;->b:I

    .line 38
    .line 39
    iget p2, p2, Lcom/anagh/openliquid/internal/I;->b:I

    .line 40
    .line 41
    :goto_0
    sub-int/2addr p1, p2

    .line 42
    return p1

    .line 43
    :cond_0
    iget p1, p1, Lcom/anagh/openliquid/internal/I;->a:I

    .line 44
    .line 45
    iget p2, p2, Lcom/anagh/openliquid/internal/I;->a:I

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    iget v0, p2, Lcom/anagh/openliquid/internal/I;->b:I

    .line 49
    .line 50
    iget p2, p2, Lcom/anagh/openliquid/internal/I;->d:I

    .line 51
    .line 52
    add-int/2addr v0, p2

    .line 53
    iget p2, p1, Lcom/anagh/openliquid/internal/I;->b:I

    .line 54
    .line 55
    iget p1, p1, Lcom/anagh/openliquid/internal/I;->d:I

    .line 56
    .line 57
    :goto_1
    add-int/2addr p2, p1

    .line 58
    sub-int/2addr v0, p2

    .line 59
    return v0

    .line 60
    :cond_2
    iget v0, p2, Lcom/anagh/openliquid/internal/I;->a:I

    .line 61
    .line 62
    iget p2, p2, Lcom/anagh/openliquid/internal/I;->c:I

    .line 63
    .line 64
    add-int/2addr v0, p2

    .line 65
    iget p2, p1, Lcom/anagh/openliquid/internal/I;->a:I

    .line 66
    .line 67
    iget p1, p1, Lcom/anagh/openliquid/internal/I;->c:I

    .line 68
    .line 69
    goto :goto_1
    .line 70
    .line 71
    .line 72
    .line 73
.end method
