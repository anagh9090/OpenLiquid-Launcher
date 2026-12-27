.class public final Lcom/anagh/openliquid/internal/f1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field public final synthetic k:F

.field public final synthetic l:F

.field public final synthetic m:Lcom/anagh/openliquid/internal/g1;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/g1;FF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/anagh/openliquid/internal/f1;->m:Lcom/anagh/openliquid/internal/g1;

    .line 5
    .line 6
    iput p2, p0, Lcom/anagh/openliquid/internal/f1;->k:F

    .line 7
    .line 8
    iput p3, p0, Lcom/anagh/openliquid/internal/f1;->l:F

    .line 9
    .line 10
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


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 6

    .line 1
    check-cast p1, Lcom/anagh/openliquid/internal/g1;

    .line 2
    .line 3
    check-cast p2, Lcom/anagh/openliquid/internal/g1;

    .line 4
    .line 5
    iget v0, p1, Lcom/anagh/openliquid/internal/g1;->s:F

    .line 6
    .line 7
    iget p1, p1, Lcom/anagh/openliquid/internal/g1;->t:F

    .line 8
    .line 9
    iget-object v1, p0, Lcom/anagh/openliquid/internal/f1;->m:Lcom/anagh/openliquid/internal/g1;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget v1, p0, Lcom/anagh/openliquid/internal/f1;->k:F

    .line 15
    .line 16
    sub-float/2addr v0, v1

    .line 17
    float-to-double v2, v0

    .line 18
    iget v0, p0, Lcom/anagh/openliquid/internal/f1;->l:F

    .line 19
    .line 20
    sub-float/2addr p1, v0

    .line 21
    float-to-double v4, p1

    .line 22
    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->hypot(DD)D

    .line 23
    .line 24
    .line 25
    move-result-wide v2

    .line 26
    double-to-float p1, v2

    .line 27
    iget v2, p2, Lcom/anagh/openliquid/internal/g1;->s:F

    .line 28
    .line 29
    iget p2, p2, Lcom/anagh/openliquid/internal/g1;->t:F

    .line 30
    .line 31
    sub-float/2addr v2, v1

    .line 32
    float-to-double v1, v2

    .line 33
    sub-float/2addr p2, v0

    .line 34
    float-to-double v3, p2

    .line 35
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->hypot(DD)D

    .line 36
    .line 37
    .line 38
    move-result-wide v0

    .line 39
    double-to-float p2, v0

    .line 40
    invoke-static {p1, p2}, Ljava/lang/Float;->compare(FF)I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    return p1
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
