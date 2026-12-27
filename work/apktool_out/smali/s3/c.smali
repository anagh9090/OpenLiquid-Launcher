.class public final Ls3/c;
.super Lcom/anagh/openliquid/internal/i1;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# instance fields
.field public B:F


# virtual methods
.method public final compareTo(Ljava/lang/Object;)I
    .locals 2

    .line 1
    check-cast p1, Ls3/c;

    .line 2
    .line 3
    iget v0, p0, Lcom/anagh/openliquid/internal/i1;->l:I

    .line 4
    .line 5
    const/4 v1, 0x4

    .line 6
    if-ne v0, v1, :cond_1

    .line 7
    .line 8
    iget v0, p1, Lcom/anagh/openliquid/internal/i1;->l:I

    .line 9
    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    iget v0, p1, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 13
    .line 14
    iget p1, p1, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 15
    .line 16
    mul-int v0, v0, p1

    .line 17
    .line 18
    iget p1, p0, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 19
    .line 20
    iget v1, p0, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 21
    .line 22
    mul-int p1, p1, v1

    .line 23
    .line 24
    sub-int/2addr v0, p1

    .line 25
    return v0

    .line 26
    :cond_0
    const/4 p1, -0x1

    .line 27
    return p1

    .line 28
    :cond_1
    iget v0, p1, Lcom/anagh/openliquid/internal/i1;->l:I

    .line 29
    .line 30
    if-ne v0, v1, :cond_2

    .line 31
    .line 32
    const/4 p1, 0x1

    .line 33
    return p1

    .line 34
    :cond_2
    iget p1, p1, Ls3/c;->B:F

    .line 35
    .line 36
    iget v0, p0, Ls3/c;->B:F

    .line 37
    .line 38
    invoke-static {p1, v0}, Ljava/lang/Float;->compare(FF)I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    return p1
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
.end method
