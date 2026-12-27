.class public final Lcom/anagh/openliquid/internal/p2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field public final synthetic k:Lcom/anagh/openliquid/internal/g1;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/g1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/anagh/openliquid/internal/p2;->k:Lcom/anagh/openliquid/internal/g1;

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


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 11

    .line 1
    check-cast p1, Lcom/anagh/openliquid/internal/i1;

    .line 2
    .line 3
    check-cast p2, Lcom/anagh/openliquid/internal/i1;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/p2;->k:Lcom/anagh/openliquid/internal/g1;

    .line 6
    .line 7
    iget v1, v0, Lcom/anagh/openliquid/internal/g1;->d:I

    .line 8
    .line 9
    iget v0, v0, Lcom/anagh/openliquid/internal/g1;->c:I

    .line 10
    .line 11
    mul-int v0, v0, v1

    .line 12
    .line 13
    mul-int/lit8 v2, v0, 0x6

    .line 14
    .line 15
    iget-wide v3, p1, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 16
    .line 17
    int-to-long v5, v2

    .line 18
    mul-long v3, v3, v5

    .line 19
    .line 20
    iget-wide v7, p1, Lcom/anagh/openliquid/internal/i1;->n:J

    .line 21
    .line 22
    int-to-long v9, v0

    .line 23
    mul-long v7, v7, v9

    .line 24
    .line 25
    add-long/2addr v7, v3

    .line 26
    iget v0, p1, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 27
    .line 28
    int-to-long v2, v0

    .line 29
    int-to-long v0, v1

    .line 30
    mul-long v2, v2, v0

    .line 31
    .line 32
    add-long/2addr v2, v7

    .line 33
    iget p1, p1, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 34
    .line 35
    int-to-long v7, p1

    .line 36
    add-long/2addr v2, v7

    .line 37
    iget-wide v7, p2, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 38
    .line 39
    mul-long v7, v7, v5

    .line 40
    .line 41
    iget-wide v4, p2, Lcom/anagh/openliquid/internal/i1;->n:J

    .line 42
    .line 43
    mul-long v4, v4, v9

    .line 44
    .line 45
    add-long/2addr v4, v7

    .line 46
    iget p1, p2, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 47
    .line 48
    int-to-long v6, p1

    .line 49
    mul-long v6, v6, v0

    .line 50
    .line 51
    add-long/2addr v6, v4

    .line 52
    iget p1, p2, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 53
    .line 54
    int-to-long p1, p1

    .line 55
    add-long/2addr v6, p1

    .line 56
    sget-object p1, Lcom/anagh/openliquid/internal/f3;->a:Landroid/graphics/Rect;

    .line 57
    .line 58
    cmp-long p1, v2, v6

    .line 59
    .line 60
    if-gez p1, :cond_0

    .line 61
    .line 62
    const/4 p1, -0x1

    .line 63
    return p1

    .line 64
    :cond_0
    if-nez p1, :cond_1

    .line 65
    .line 66
    const/4 p1, 0x0

    .line 67
    return p1

    .line 68
    :cond_1
    const/4 p1, 0x1

    .line 69
    return p1
    .line 70
    .line 71
    .line 72
    .line 73
.end method
