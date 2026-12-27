.class public Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;
.super Landroid/view/View;
.source "SourceFile"


# static fields
.field public static final w:[Ljava/lang/String;


# instance fields
.field public k:[Ljava/lang/String;

.field public final l:Landroid/graphics/Paint;

.field public final m:Landroid/graphics/Paint$FontMetrics;

.field public final n:F

.field public final o:F

.field public p:F

.field public q:F

.field public r:F

.field public s:F

.field public final t:F

.field public u:I

.field public v:Lcom/anagh/openliquid/internal/appslibrary/u;


# direct methods
.method static constructor <clinit>()V
    .locals 28

    .line 1
    const-string v26, "Z"

    .line 2
    .line 3
    const-string v27, "#"

    .line 4
    .line 5
    const-string v1, "A"

    .line 6
    .line 7
    const-string v2, "B"

    .line 8
    .line 9
    const-string v3, "C"

    .line 10
    .line 11
    const-string v4, "D"

    .line 12
    .line 13
    const-string v5, "E"

    .line 14
    .line 15
    const-string v6, "F"

    .line 16
    .line 17
    const-string v7, "G"

    .line 18
    .line 19
    const-string v8, "H"

    .line 20
    .line 21
    const-string v9, "I"

    .line 22
    .line 23
    const-string v10, "J"

    .line 24
    .line 25
    const-string v11, "K"

    .line 26
    .line 27
    const-string v12, "L"

    .line 28
    .line 29
    const-string v13, "M"

    .line 30
    .line 31
    const-string v14, "N"

    .line 32
    .line 33
    const-string v15, "O"

    .line 34
    .line 35
    const-string v16, "P"

    .line 36
    .line 37
    const-string v17, "Q"

    .line 38
    .line 39
    const-string v18, "R"

    .line 40
    .line 41
    const-string v19, "S"

    .line 42
    .line 43
    const-string v20, "T"

    .line 44
    .line 45
    const-string v21, "U"

    .line 46
    .line 47
    const-string v22, "V"

    .line 48
    .line 49
    const-string v23, "W"

    .line 50
    .line 51
    const-string v24, "X"

    .line 52
    .line 53
    const-string v25, "Y"

    .line 54
    .line 55
    filled-new-array/range {v1 .. v27}, [Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    sput-object v0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->w:[Ljava/lang/String;

    .line 60
    .line 61
    return-void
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

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 4

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    sget-object p2, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->w:[Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->k:[Ljava/lang/String;

    .line 7
    .line 8
    const/4 p2, -0x1

    .line 9
    iput p2, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->u:I

    .line 10
    .line 11
    new-instance v0, Landroid/graphics/Paint;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->l:Landroid/graphics/Paint;

    .line 18
    .line 19
    invoke-virtual {v0, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 20
    .line 21
    .line 22
    iget-object p2, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->l:Landroid/graphics/Paint;

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const/4 v2, 0x2

    .line 33
    const/high16 v3, 0x41300000    # 11.0f

    .line 34
    .line 35
    invoke-static {v2, v3, v0}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 40
    .line 41
    .line 42
    iget-object p2, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->l:Landroid/graphics/Paint;

    .line 43
    .line 44
    sget-object v0, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 45
    .line 46
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 47
    .line 48
    .line 49
    iget-object p2, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->l:Landroid/graphics/Paint;

    .line 50
    .line 51
    invoke-virtual {p2}, Landroid/graphics/Paint;->getFontMetrics()Landroid/graphics/Paint$FontMetrics;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    iput-object p2, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->m:Landroid/graphics/Paint$FontMetrics;

    .line 56
    .line 57
    iget v0, p2, Landroid/graphics/Paint$FontMetrics;->descent:F

    .line 58
    .line 59
    iget p2, p2, Landroid/graphics/Paint$FontMetrics;->ascent:F

    .line 60
    .line 61
    sub-float/2addr v0, p2

    .line 62
    iput v0, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->n:F

    .line 63
    .line 64
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    const/high16 p2, 0x3f800000    # 1.0f

    .line 73
    .line 74
    invoke-static {v1, p2, p1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    iput p1, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->o:F

    .line 79
    .line 80
    iget-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->l:Landroid/graphics/Paint;

    .line 81
    .line 82
    const-string p2, "W"

    .line 83
    .line 84
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    iput p1, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->t:F

    .line 89
    .line 90
    const/4 p1, 0x0

    .line 91
    invoke-virtual {p0, p1}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 92
    .line 93
    .line 94
    return-void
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
.end method


# virtual methods
.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->k:[Ljava/lang/String;

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    array-length v0, v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_2

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->k:[Ljava/lang/String;

    .line 15
    .line 16
    array-length v2, v2

    .line 17
    if-ge v1, v2, :cond_2

    .line 18
    .line 19
    iget v2, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->p:F

    .line 20
    .line 21
    int-to-float v3, v1

    .line 22
    iget v4, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->q:F

    .line 23
    .line 24
    mul-float v3, v3, v4

    .line 25
    .line 26
    add-float/2addr v3, v2

    .line 27
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->m:Landroid/graphics/Paint$FontMetrics;

    .line 28
    .line 29
    iget v2, v2, Landroid/graphics/Paint$FontMetrics;->ascent:F

    .line 30
    .line 31
    sub-float/2addr v3, v2

    .line 32
    iget v2, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->u:I

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->l:Landroid/graphics/Paint;

    .line 37
    .line 38
    const v4, -0x888889

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 42
    .line 43
    .line 44
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->l:Landroid/graphics/Paint;

    .line 45
    .line 46
    const/4 v4, 0x1

    .line 47
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setFakeBoldText(Z)V

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->l:Landroid/graphics/Paint;

    .line 52
    .line 53
    const/4 v4, -0x1

    .line 54
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 55
    .line 56
    .line 57
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->l:Landroid/graphics/Paint;

    .line 58
    .line 59
    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setFakeBoldText(Z)V

    .line 60
    .line 61
    .line 62
    :goto_1
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->k:[Ljava/lang/String;

    .line 63
    .line 64
    aget-object v2, v2, v1

    .line 65
    .line 66
    iget v4, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->s:F

    .line 67
    .line 68
    iget-object v5, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->l:Landroid/graphics/Paint;

    .line 69
    .line 70
    invoke-virtual {p1, v2, v4, v3, v5}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 71
    .line 72
    .line 73
    add-int/lit8 v1, v1, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    :goto_2
    return-void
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

.method public final onMeasure(II)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->k:[Ljava/lang/String;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    int-to-float v1, v1

    .line 5
    iget v2, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->n:F

    .line 6
    .line 7
    mul-float v1, v1, v2

    .line 8
    .line 9
    array-length v0, v0

    .line 10
    add-int/lit8 v0, v0, -0x1

    .line 11
    .line 12
    int-to-float v0, v0

    .line 13
    iget v2, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->o:F

    .line 14
    .line 15
    mul-float v0, v0, v2

    .line 16
    .line 17
    add-float/2addr v0, v1

    .line 18
    iget v1, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->t:F

    .line 19
    .line 20
    const/high16 v2, 0x40000000    # 2.0f

    .line 21
    .line 22
    mul-float v1, v1, v2

    .line 23
    .line 24
    float-to-int v1, v1

    .line 25
    float-to-double v2, v0

    .line 26
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 27
    .line 28
    .line 29
    move-result-wide v2

    .line 30
    double-to-int v0, v2

    .line 31
    invoke-static {v1, p1}, Landroid/view/View;->resolveSize(II)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    invoke-static {v0, p2}, Landroid/view/View;->resolveSize(II)I

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 40
    .line 41
    .line 42
    return-void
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

.method public final onSizeChanged(IIII)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    iget-object p3, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->k:[Ljava/lang/String;

    .line 5
    .line 6
    array-length p4, p3

    .line 7
    int-to-float p4, p4

    .line 8
    iget v0, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->n:F

    .line 9
    .line 10
    mul-float p4, p4, v0

    .line 11
    .line 12
    array-length p3, p3

    .line 13
    add-int/lit8 p3, p3, -0x1

    .line 14
    .line 15
    int-to-float p3, p3

    .line 16
    iget v1, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->o:F

    .line 17
    .line 18
    mul-float p3, p3, v1

    .line 19
    .line 20
    add-float/2addr p3, p4

    .line 21
    int-to-float p2, p2

    .line 22
    sub-float/2addr p2, p3

    .line 23
    const/high16 p3, 0x40000000    # 2.0f

    .line 24
    .line 25
    div-float/2addr p2, p3

    .line 26
    iput p2, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->p:F

    .line 27
    .line 28
    int-to-float p1, p1

    .line 29
    div-float/2addr p1, p3

    .line 30
    iput p1, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->s:F

    .line 31
    .line 32
    add-float/2addr v0, v1

    .line 33
    iput v0, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->q:F

    .line 34
    .line 35
    const/high16 p1, 0x3f800000    # 1.0f

    .line 36
    .line 37
    div-float/2addr p1, v0

    .line 38
    iput p1, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->r:F

    .line 39
    .line 40
    return-void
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
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->k:[Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_7

    .line 5
    .line 6
    array-length v0, v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iget v2, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->p:F

    .line 15
    .line 16
    sub-float/2addr v0, v2

    .line 17
    iget v2, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->r:F

    .line 18
    .line 19
    mul-float v0, v0, v2

    .line 20
    .line 21
    float-to-int v0, v0

    .line 22
    if-gez v0, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    move v1, v0

    .line 26
    :goto_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->k:[Ljava/lang/String;

    .line 27
    .line 28
    array-length v2, v0

    .line 29
    const/4 v3, 0x1

    .line 30
    if-lt v1, v2, :cond_2

    .line 31
    .line 32
    array-length v0, v0

    .line 33
    add-int/lit8 v1, v0, -0x1

    .line 34
    .line 35
    :cond_2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_4

    .line 40
    .line 41
    if-eq v0, v3, :cond_3

    .line 42
    .line 43
    const/4 v2, 0x2

    .line 44
    if-eq v0, v2, :cond_4

    .line 45
    .line 46
    const/4 v1, 0x3

    .line 47
    if-eq v0, v1, :cond_3

    .line 48
    .line 49
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    return p1

    .line 54
    :cond_3
    const/4 p1, -0x1

    .line 55
    iput p1, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->u:I

    .line 56
    .line 57
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 58
    .line 59
    .line 60
    return v3

    .line 61
    :cond_4
    iget p1, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->u:I

    .line 62
    .line 63
    if-eq v1, p1, :cond_6

    .line 64
    .line 65
    iput v1, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->u:I

    .line 66
    .line 67
    iget-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->v:Lcom/anagh/openliquid/internal/appslibrary/u;

    .line 68
    .line 69
    if-eqz p1, :cond_5

    .line 70
    .line 71
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->k:[Ljava/lang/String;

    .line 72
    .line 73
    aget-object v0, v0, v1

    .line 74
    .line 75
    check-cast p1, Lcom/anagh/openliquid/internal/appslibrary/m;

    .line 76
    .line 77
    iget-object v0, p1, Lcom/anagh/openliquid/internal/appslibrary/m;->k:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v0, Lcom/anagh/openliquid/internal/appslibrary/l;

    .line 80
    .line 81
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    if-ltz v1, :cond_5

    .line 85
    .line 86
    iget-object p1, p1, Lcom/anagh/openliquid/internal/appslibrary/m;->l:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast p1, [I

    .line 89
    .line 90
    array-length v2, p1

    .line 91
    if-ge v1, v2, :cond_5

    .line 92
    .line 93
    aget p1, p1, v1

    .line 94
    .line 95
    iget-object v0, v0, Lcom/anagh/openliquid/internal/appslibrary/l;->k:Lcom/anagh/openliquid/internal/appslibrary/n;

    .line 96
    .line 97
    iget-object v0, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->m:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 98
    .line 99
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->s0(I)V

    .line 100
    .line 101
    .line 102
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 103
    .line 104
    .line 105
    :cond_6
    return v3

    .line 106
    :cond_7
    :goto_1
    return v1
    .line 107
    .line 108
.end method

.method public setLetters([Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    array-length v0, p1

    .line 4
    if-lez v0, :cond_0

    .line 5
    .line 6
    iput-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->k:[Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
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

.method public setOnLetterChangeListener(Lcom/anagh/openliquid/internal/appslibrary/u;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;->v:Lcom/anagh/openliquid/internal/appslibrary/u;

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
