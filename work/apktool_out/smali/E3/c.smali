.class public final LE3/c;
.super Lr0/J;
.source "SourceFile"


# instance fields
.field public final k:I

.field public final l:I

.field public final m:Z

.field public final n:I


# direct methods
.method public constructor <init>(I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    const/4 v1, 0x3

    .line 6
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    iput v1, p0, LE3/c;->k:I

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-static {v1, p1}, Ljava/lang/Math;->max(II)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iput p1, p0, LE3/c;->l:I

    .line 18
    .line 19
    iput-boolean v0, p0, LE3/c;->m:Z

    .line 20
    .line 21
    invoke-static {v1, v1}, Ljava/lang/Math;->max(II)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    iput p1, p0, LE3/c;->n:I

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
.method public final f(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 4

    .line 1
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Landroidx/recyclerview/widget/RecyclerView;->Q(Landroid/view/View;)I

    .line 5
    .line 6
    .line 7
    move-result p2

    .line 8
    const/4 v0, -0x1

    .line 9
    if-eq p2, v0, :cond_5

    .line 10
    .line 11
    iget v0, p0, LE3/c;->n:I

    .line 12
    .line 13
    if-ge p2, v0, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    invoke-virtual {p3}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Lr0/D;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    if-eqz p3, :cond_1

    .line 21
    .line 22
    invoke-virtual {p3, p2}, Lr0/D;->e(I)I

    .line 23
    .line 24
    .line 25
    move-result p3

    .line 26
    const/4 v1, 0x2

    .line 27
    if-ne p3, v1, :cond_1

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/graphics/Rect;->setEmpty()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    sub-int/2addr p2, v0

    .line 34
    iget p3, p0, LE3/c;->k:I

    .line 35
    .line 36
    rem-int v0, p2, p3

    .line 37
    .line 38
    iget-boolean v1, p0, LE3/c;->m:Z

    .line 39
    .line 40
    iget v2, p0, LE3/c;->l:I

    .line 41
    .line 42
    const/4 v3, 0x0

    .line 43
    if-eqz v1, :cond_3

    .line 44
    .line 45
    mul-int v1, v0, v2

    .line 46
    .line 47
    div-int/2addr v1, p3

    .line 48
    sub-int v1, v2, v1

    .line 49
    .line 50
    iput v1, p1, Landroid/graphics/Rect;->left:I

    .line 51
    .line 52
    add-int/lit8 v0, v0, 0x1

    .line 53
    .line 54
    mul-int v0, v0, v2

    .line 55
    .line 56
    div-int/2addr v0, p3

    .line 57
    iput v0, p1, Landroid/graphics/Rect;->right:I

    .line 58
    .line 59
    if-ge p2, p3, :cond_2

    .line 60
    .line 61
    move v3, v2

    .line 62
    :cond_2
    iput v3, p1, Landroid/graphics/Rect;->top:I

    .line 63
    .line 64
    iput v2, p1, Landroid/graphics/Rect;->bottom:I

    .line 65
    .line 66
    return-void

    .line 67
    :cond_3
    mul-int v1, v0, v2

    .line 68
    .line 69
    div-int/2addr v1, p3

    .line 70
    iput v1, p1, Landroid/graphics/Rect;->left:I

    .line 71
    .line 72
    add-int/lit8 v0, v0, 0x1

    .line 73
    .line 74
    mul-int v0, v0, v2

    .line 75
    .line 76
    div-int/2addr v0, p3

    .line 77
    sub-int v0, v2, v0

    .line 78
    .line 79
    iput v0, p1, Landroid/graphics/Rect;->right:I

    .line 80
    .line 81
    if-lt p2, p3, :cond_4

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_4
    const/4 v2, 0x0

    .line 85
    :goto_0
    iput v2, p1, Landroid/graphics/Rect;->top:I

    .line 86
    .line 87
    iput v3, p1, Landroid/graphics/Rect;->bottom:I

    .line 88
    .line 89
    return-void

    .line 90
    :cond_5
    :goto_1
    invoke-virtual {p1}, Landroid/graphics/Rect;->setEmpty()V

    .line 91
    .line 92
    .line 93
    return-void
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
