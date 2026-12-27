.class public final Lcom/anagh/openliquid/internal/appslibrary/t;
.super Lr0/J;
.source "SourceFile"


# instance fields
.field public k:Landroid/content/res/Resources;

.field public l:I


# virtual methods
.method public final f(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 3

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
    rem-int/lit8 p3, p2, 0x2

    .line 9
    .line 10
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/t;->k:Landroid/content/res/Resources;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/anagh/openliquid/internal/f3;->z(Landroid/content/res/Resources;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget v1, p0, Lcom/anagh/openliquid/internal/appslibrary/t;->l:I

    .line 17
    .line 18
    const/4 v2, 0x2

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    mul-int v0, p3, v1

    .line 22
    .line 23
    div-int/2addr v0, v2

    .line 24
    iput v0, p1, Landroid/graphics/Rect;->right:I

    .line 25
    .line 26
    add-int/lit8 p3, p3, 0x1

    .line 27
    .line 28
    mul-int p3, p3, v1

    .line 29
    .line 30
    div-int/2addr p3, v2

    .line 31
    sub-int p3, v1, p3

    .line 32
    .line 33
    iput p3, p1, Landroid/graphics/Rect;->left:I

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    mul-int v0, p3, v1

    .line 37
    .line 38
    div-int/2addr v0, v2

    .line 39
    iput v0, p1, Landroid/graphics/Rect;->left:I

    .line 40
    .line 41
    add-int/lit8 p3, p3, 0x1

    .line 42
    .line 43
    mul-int p3, p3, v1

    .line 44
    .line 45
    div-int/2addr p3, v2

    .line 46
    sub-int p3, v1, p3

    .line 47
    .line 48
    iput p3, p1, Landroid/graphics/Rect;->right:I

    .line 49
    .line 50
    :goto_0
    if-lt p2, v2, :cond_1

    .line 51
    .line 52
    div-int/2addr v1, v2

    .line 53
    iput v1, p1, Landroid/graphics/Rect;->top:I

    .line 54
    .line 55
    :cond_1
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
