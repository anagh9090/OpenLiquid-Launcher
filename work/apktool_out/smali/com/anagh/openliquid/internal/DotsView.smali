.class public final Lcom/anagh/openliquid/internal/DotsView;
.super Landroid/view/View;
.source "SourceFile"


# instance fields
.field public A:Z

.field public B:J

.field public C:I

.field public D:I

.field public E:I

.field public F:I

.field public G:F

.field public H:F

.field public I:Z

.field public final k:Landroid/graphics/Paint;

.field public final l:I

.field public final m:I

.field public final n:[I

.field public final o:[F

.field public final p:[F

.field public final q:[F

.field public final r:[F

.field public final s:[F

.field public final t:[F

.field public final u:[F

.field public final v:[F

.field public w:I

.field public x:I

.field public y:I

.field public z:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    .line 4
    .line 5
    new-instance p1, Landroid/graphics/Paint;

    .line 6
    .line 7
    const/4 p2, 0x1

    .line 8
    invoke-direct {p1, p2}, Landroid/graphics/Paint;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/anagh/openliquid/internal/DotsView;->k:Landroid/graphics/Paint;

    .line 12
    .line 13
    const/16 v1, 0x8

    .line 14
    .line 15
    new-array v2, v1, [I

    .line 16
    .line 17
    iput-object v2, p0, Lcom/anagh/openliquid/internal/DotsView;->n:[I

    .line 18
    .line 19
    new-array v2, v1, [F

    .line 20
    .line 21
    iput-object v2, p0, Lcom/anagh/openliquid/internal/DotsView;->o:[F

    .line 22
    .line 23
    new-array v2, v1, [F

    .line 24
    .line 25
    iput-object v2, p0, Lcom/anagh/openliquid/internal/DotsView;->p:[F

    .line 26
    .line 27
    new-array v2, v1, [F

    .line 28
    .line 29
    iput-object v2, p0, Lcom/anagh/openliquid/internal/DotsView;->q:[F

    .line 30
    .line 31
    new-array v2, v1, [F

    .line 32
    .line 33
    iput-object v2, p0, Lcom/anagh/openliquid/internal/DotsView;->r:[F

    .line 34
    .line 35
    new-array v2, v1, [F

    .line 36
    .line 37
    iput-object v2, p0, Lcom/anagh/openliquid/internal/DotsView;->s:[F

    .line 38
    .line 39
    new-array v2, v1, [F

    .line 40
    .line 41
    iput-object v2, p0, Lcom/anagh/openliquid/internal/DotsView;->t:[F

    .line 42
    .line 43
    new-array v2, v1, [F

    .line 44
    .line 45
    iput-object v2, p0, Lcom/anagh/openliquid/internal/DotsView;->u:[F

    .line 46
    .line 47
    new-array v1, v1, [F

    .line 48
    .line 49
    iput-object v1, p0, Lcom/anagh/openliquid/internal/DotsView;->v:[F

    .line 50
    .line 51
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/DotsView;->I:Z

    .line 52
    .line 53
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    const v2, 0x7f070100

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    iput v1, p0, Lcom/anagh/openliquid/internal/DotsView;->l:I

    .line 65
    .line 66
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    const v3, 0x7f0700fe

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    shl-int/lit8 p2, v2, 0x1

    .line 78
    .line 79
    add-int/2addr v1, p2

    .line 80
    iput v1, p0, Lcom/anagh/openliquid/internal/DotsView;->m:I

    .line 81
    .line 82
    const/4 p2, -0x1

    .line 83
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 84
    .line 85
    .line 86
    sget-object p2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 87
    .line 88
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 92
    .line 93
    .line 94
    const/4 p1, 0x2

    .line 95
    invoke-virtual {p0, p1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 96
    .line 97
    .line 98
    return-void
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

.method public static b(FFF)F
    .locals 0

    .line 1
    invoke-static {p1, p0, p2, p0}, Lw3/a0;->a(FFFF)F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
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

.method public static g(II)I
    .locals 1

    .line 1
    if-lez p1, :cond_1

    .line 2
    .line 3
    if-ltz p0, :cond_1

    .line 4
    .line 5
    if-lt p0, p1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x5

    .line 9
    sub-int/2addr p1, p0

    .line 10
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0

    .line 15
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 16
    return p0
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
.end method


# virtual methods
.method public final a(J)F
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/DotsView;->A:Z

    .line 2
    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return v1

    .line 8
    :cond_0
    iget-wide v2, p0, Lcom/anagh/openliquid/internal/DotsView;->B:J

    .line 9
    .line 10
    sub-long/2addr p1, v2

    .line 11
    const-wide/16 v2, 0x0

    .line 12
    .line 13
    cmp-long v0, p1, v2

    .line 14
    .line 15
    if-gtz v0, :cond_1

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    long-to-float p1, p1

    .line 20
    const p2, 0x4d3ebc20    # 2.0E8f

    .line 21
    .line 22
    .line 23
    div-float/2addr p1, p2

    .line 24
    invoke-static {v1, p1}, Ljava/lang/Math;->min(FF)F

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    :goto_0
    cmpl-float p2, p1, v1

    .line 29
    .line 30
    if-ltz p2, :cond_3

    .line 31
    .line 32
    const/4 p1, 0x0

    .line 33
    const/4 p2, 0x0

    .line 34
    :goto_1
    iget v0, p0, Lcom/anagh/openliquid/internal/DotsView;->z:I

    .line 35
    .line 36
    if-ge p2, v0, :cond_2

    .line 37
    .line 38
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DotsView;->p:[F

    .line 39
    .line 40
    aget v0, v0, p2

    .line 41
    .line 42
    iget-object v4, p0, Lcom/anagh/openliquid/internal/DotsView;->o:[F

    .line 43
    .line 44
    aput v0, v4, p2

    .line 45
    .line 46
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DotsView;->r:[F

    .line 47
    .line 48
    aget v0, v0, p2

    .line 49
    .line 50
    iget-object v4, p0, Lcom/anagh/openliquid/internal/DotsView;->q:[F

    .line 51
    .line 52
    aput v0, v4, p2

    .line 53
    .line 54
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DotsView;->t:[F

    .line 55
    .line 56
    aget v0, v0, p2

    .line 57
    .line 58
    iget-object v4, p0, Lcom/anagh/openliquid/internal/DotsView;->s:[F

    .line 59
    .line 60
    aput v0, v4, p2

    .line 61
    .line 62
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DotsView;->v:[F

    .line 63
    .line 64
    aget v0, v0, p2

    .line 65
    .line 66
    iget-object v4, p0, Lcom/anagh/openliquid/internal/DotsView;->u:[F

    .line 67
    .line 68
    aput v0, v4, p2

    .line 69
    .line 70
    add-int/lit8 p2, p2, 0x1

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/DotsView;->A:Z

    .line 74
    .line 75
    iput-wide v2, p0, Lcom/anagh/openliquid/internal/DotsView;->B:J

    .line 76
    .line 77
    return v1

    .line 78
    :cond_3
    sub-float p1, v1, p1

    .line 79
    .line 80
    mul-float p1, p1, p1

    .line 81
    .line 82
    sub-float/2addr v1, p1

    .line 83
    return v1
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

.method public final c()V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/DotsView;->A:Z

    .line 3
    .line 4
    const-wide/16 v1, 0x0

    .line 5
    .line 6
    iput-wide v1, p0, Lcom/anagh/openliquid/internal/DotsView;->B:J

    .line 7
    .line 8
    iget v1, p0, Lcom/anagh/openliquid/internal/DotsView;->w:I

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    iput v0, p0, Lcom/anagh/openliquid/internal/DotsView;->x:I

    .line 13
    .line 14
    iput v0, p0, Lcom/anagh/openliquid/internal/DotsView;->y:I

    .line 15
    .line 16
    iput v0, p0, Lcom/anagh/openliquid/internal/DotsView;->z:I

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget v2, p0, Lcom/anagh/openliquid/internal/DotsView;->x:I

    .line 20
    .line 21
    add-int/lit8 v1, v1, -0x1

    .line 22
    .line 23
    if-gez v2, :cond_1

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    :goto_0
    iput v1, p0, Lcom/anagh/openliquid/internal/DotsView;->x:I

    .line 32
    .line 33
    iget v1, p0, Lcom/anagh/openliquid/internal/DotsView;->w:I

    .line 34
    .line 35
    const/4 v2, 0x5

    .line 36
    if-gt v1, v2, :cond_2

    .line 37
    .line 38
    :goto_1
    const/4 v1, 0x0

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    iget v3, p0, Lcom/anagh/openliquid/internal/DotsView;->y:I

    .line 41
    .line 42
    sub-int/2addr v1, v2

    .line 43
    if-gez v3, :cond_3

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_3
    invoke-static {v3, v1}, Ljava/lang/Math;->min(II)I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    :goto_2
    iput v1, p0, Lcom/anagh/openliquid/internal/DotsView;->y:I

    .line 51
    .line 52
    iget v2, p0, Lcom/anagh/openliquid/internal/DotsView;->w:I

    .line 53
    .line 54
    invoke-static {v1, v2}, Lcom/anagh/openliquid/internal/DotsView;->g(II)I

    .line 55
    .line 56
    .line 57
    move-result v8

    .line 58
    iput v8, p0, Lcom/anagh/openliquid/internal/DotsView;->z:I

    .line 59
    .line 60
    const/4 v5, 0x0

    .line 61
    :goto_3
    if-ge v5, v8, :cond_5

    .line 62
    .line 63
    iget v0, p0, Lcom/anagh/openliquid/internal/DotsView;->y:I

    .line 64
    .line 65
    add-int v4, v0, v5

    .line 66
    .line 67
    invoke-virtual {p0, v5, v8}, Lcom/anagh/openliquid/internal/DotsView;->h(II)F

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    iget v6, p0, Lcom/anagh/openliquid/internal/DotsView;->y:I

    .line 72
    .line 73
    iget v7, p0, Lcom/anagh/openliquid/internal/DotsView;->x:I

    .line 74
    .line 75
    move-object v3, p0

    .line 76
    invoke-virtual/range {v3 .. v8}, Lcom/anagh/openliquid/internal/DotsView;->d(IIIII)F

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    iget v2, v3, Lcom/anagh/openliquid/internal/DotsView;->x:I

    .line 81
    .line 82
    const/high16 v6, 0x3f800000    # 1.0f

    .line 83
    .line 84
    if-ne v4, v2, :cond_4

    .line 85
    .line 86
    const/high16 v2, 0x3f800000    # 1.0f

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_4
    const v2, 0x3f008081

    .line 90
    .line 91
    .line 92
    :goto_4
    iget-object v7, v3, Lcom/anagh/openliquid/internal/DotsView;->n:[I

    .line 93
    .line 94
    aput v4, v7, v5

    .line 95
    .line 96
    iget-object v4, v3, Lcom/anagh/openliquid/internal/DotsView;->p:[F

    .line 97
    .line 98
    aput v0, v4, v5

    .line 99
    .line 100
    iget-object v4, v3, Lcom/anagh/openliquid/internal/DotsView;->o:[F

    .line 101
    .line 102
    aput v0, v4, v5

    .line 103
    .line 104
    iget-object v0, v3, Lcom/anagh/openliquid/internal/DotsView;->r:[F

    .line 105
    .line 106
    aput v1, v0, v5

    .line 107
    .line 108
    iget-object v0, v3, Lcom/anagh/openliquid/internal/DotsView;->q:[F

    .line 109
    .line 110
    aput v1, v0, v5

    .line 111
    .line 112
    iget-object v0, v3, Lcom/anagh/openliquid/internal/DotsView;->t:[F

    .line 113
    .line 114
    aput v2, v0, v5

    .line 115
    .line 116
    iget-object v0, v3, Lcom/anagh/openliquid/internal/DotsView;->s:[F

    .line 117
    .line 118
    aput v2, v0, v5

    .line 119
    .line 120
    iget-object v0, v3, Lcom/anagh/openliquid/internal/DotsView;->v:[F

    .line 121
    .line 122
    aput v6, v0, v5

    .line 123
    .line 124
    iget-object v0, v3, Lcom/anagh/openliquid/internal/DotsView;->u:[F

    .line 125
    .line 126
    aput v6, v0, v5

    .line 127
    .line 128
    add-int/lit8 v5, v5, 0x1

    .line 129
    .line 130
    goto :goto_3

    .line 131
    :cond_5
    move-object v3, p0

    .line 132
    return-void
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
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
.end method

.method public final d(IIIII)F
    .locals 4

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    if-ne p1, p4, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    iget p1, p0, Lcom/anagh/openliquid/internal/DotsView;->w:I

    .line 7
    .line 8
    const/4 p4, 0x5

    .line 9
    if-le p1, p4, :cond_4

    .line 10
    .line 11
    const/4 p4, 0x0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-nez p2, :cond_1

    .line 14
    .line 15
    if-lez p3, :cond_1

    .line 16
    .line 17
    const/4 v2, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 v2, 0x0

    .line 20
    :goto_0
    add-int/lit8 v3, p5, -0x1

    .line 21
    .line 22
    if-ne p2, v3, :cond_2

    .line 23
    .line 24
    add-int/2addr p3, p5

    .line 25
    if-ge p3, p1, :cond_2

    .line 26
    .line 27
    const/4 p4, 0x1

    .line 28
    :cond_2
    if-nez v2, :cond_3

    .line 29
    .line 30
    if-eqz p4, :cond_4

    .line 31
    .line 32
    :cond_3
    const/high16 p1, 0x3f000000    # 0.5f

    .line 33
    .line 34
    return p1

    .line 35
    :cond_4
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
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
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
.end method

.method public final e()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/DotsView;->E:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    iget v2, p0, Lcom/anagh/openliquid/internal/DotsView;->E:I

    .line 9
    .line 10
    sub-int/2addr v1, v2

    .line 11
    iget v2, p0, Lcom/anagh/openliquid/internal/DotsView;->F:I

    .line 12
    .line 13
    sub-int/2addr v1, v2

    .line 14
    int-to-float v1, v1

    .line 15
    const/high16 v2, 0x3f000000    # 0.5f

    .line 16
    .line 17
    mul-float v1, v1, v2

    .line 18
    .line 19
    add-float/2addr v1, v0

    .line 20
    iput v1, p0, Lcom/anagh/openliquid/internal/DotsView;->G:F

    .line 21
    .line 22
    iget v0, p0, Lcom/anagh/openliquid/internal/DotsView;->l:I

    .line 23
    .line 24
    int-to-float v0, v0

    .line 25
    mul-float v0, v0, v2

    .line 26
    .line 27
    iput v0, p0, Lcom/anagh/openliquid/internal/DotsView;->H:F

    .line 28
    .line 29
    return-void
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final f()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/anagh/openliquid/internal/DotsView;->C:I

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lcom/anagh/openliquid/internal/DotsView;->D:I

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iput v0, p0, Lcom/anagh/openliquid/internal/DotsView;->E:I

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iput v0, p0, Lcom/anagh/openliquid/internal/DotsView;->F:I

    .line 24
    .line 25
    return-void
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final h(II)F
    .locals 5

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/DotsView;->C:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    iget v2, p0, Lcom/anagh/openliquid/internal/DotsView;->C:I

    .line 9
    .line 10
    sub-int/2addr v1, v2

    .line 11
    iget v2, p0, Lcom/anagh/openliquid/internal/DotsView;->D:I

    .line 12
    .line 13
    sub-int/2addr v1, v2

    .line 14
    int-to-float v1, v1

    .line 15
    const/high16 v2, 0x3f000000    # 0.5f

    .line 16
    .line 17
    mul-float v1, v1, v2

    .line 18
    .line 19
    add-float/2addr v1, v0

    .line 20
    if-gtz p2, :cond_0

    .line 21
    .line 22
    return v1

    .line 23
    :cond_0
    const/4 v0, 0x1

    .line 24
    sub-int/2addr p2, v0

    .line 25
    iget v3, p0, Lcom/anagh/openliquid/internal/DotsView;->m:I

    .line 26
    .line 27
    mul-int v4, p2, v3

    .line 28
    .line 29
    int-to-float v4, v4

    .line 30
    mul-float v4, v4, v2

    .line 31
    .line 32
    sub-float/2addr v1, v4

    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-ne v2, v0, :cond_1

    .line 38
    .line 39
    sub-int/2addr p2, p1

    .line 40
    mul-int p2, p2, v3

    .line 41
    .line 42
    int-to-float p1, p2

    .line 43
    :goto_0
    add-float/2addr v1, p1

    .line 44
    return v1

    .line 45
    :cond_1
    mul-int p1, p1, v3

    .line 46
    .line 47
    int-to-float p1, p1

    .line 48
    goto :goto_0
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

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 7

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/DotsView;->z:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    invoke-virtual {p0, v0, v1}, Lcom/anagh/openliquid/internal/DotsView;->a(J)F

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/DotsView;->A:Z

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 19
    .line 20
    .line 21
    :cond_1
    const/4 v1, 0x0

    .line 22
    :goto_0
    iget v2, p0, Lcom/anagh/openliquid/internal/DotsView;->z:I

    .line 23
    .line 24
    iget-object v3, p0, Lcom/anagh/openliquid/internal/DotsView;->k:Landroid/graphics/Paint;

    .line 25
    .line 26
    if-ge v1, v2, :cond_4

    .line 27
    .line 28
    iget-object v2, p0, Lcom/anagh/openliquid/internal/DotsView;->u:[F

    .line 29
    .line 30
    aget v2, v2, v1

    .line 31
    .line 32
    iget-object v4, p0, Lcom/anagh/openliquid/internal/DotsView;->v:[F

    .line 33
    .line 34
    aget v4, v4, v1

    .line 35
    .line 36
    invoke-static {v2, v4, v0}, Lcom/anagh/openliquid/internal/DotsView;->b(FFF)F

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    const v4, 0x3a83126f    # 0.001f

    .line 41
    .line 42
    .line 43
    cmpg-float v5, v2, v4

    .line 44
    .line 45
    if-gtz v5, :cond_2

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    iget-object v5, p0, Lcom/anagh/openliquid/internal/DotsView;->s:[F

    .line 49
    .line 50
    aget v5, v5, v1

    .line 51
    .line 52
    iget-object v6, p0, Lcom/anagh/openliquid/internal/DotsView;->t:[F

    .line 53
    .line 54
    aget v6, v6, v1

    .line 55
    .line 56
    invoke-static {v5, v6, v0}, Lcom/anagh/openliquid/internal/DotsView;->b(FFF)F

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    mul-float v5, v5, v2

    .line 61
    .line 62
    cmpg-float v2, v5, v4

    .line 63
    .line 64
    if-gtz v2, :cond_3

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_3
    const/high16 v2, 0x437f0000    # 255.0f

    .line 68
    .line 69
    mul-float v5, v5, v2

    .line 70
    .line 71
    const/high16 v2, 0x3f000000    # 0.5f

    .line 72
    .line 73
    add-float/2addr v5, v2

    .line 74
    float-to-int v2, v5

    .line 75
    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 76
    .line 77
    .line 78
    iget-object v2, p0, Lcom/anagh/openliquid/internal/DotsView;->o:[F

    .line 79
    .line 80
    aget v2, v2, v1

    .line 81
    .line 82
    iget-object v4, p0, Lcom/anagh/openliquid/internal/DotsView;->p:[F

    .line 83
    .line 84
    aget v4, v4, v1

    .line 85
    .line 86
    invoke-static {v2, v4, v0}, Lcom/anagh/openliquid/internal/DotsView;->b(FFF)F

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    iget-object v4, p0, Lcom/anagh/openliquid/internal/DotsView;->q:[F

    .line 91
    .line 92
    aget v4, v4, v1

    .line 93
    .line 94
    iget-object v5, p0, Lcom/anagh/openliquid/internal/DotsView;->r:[F

    .line 95
    .line 96
    aget v5, v5, v1

    .line 97
    .line 98
    invoke-static {v4, v5, v0}, Lcom/anagh/openliquid/internal/DotsView;->b(FFF)F

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    iget v5, p0, Lcom/anagh/openliquid/internal/DotsView;->G:F

    .line 103
    .line 104
    iget v6, p0, Lcom/anagh/openliquid/internal/DotsView;->H:F

    .line 105
    .line 106
    mul-float v6, v6, v4

    .line 107
    .line 108
    invoke-virtual {p1, v2, v5, v6, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 109
    .line 110
    .line 111
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_4
    const/16 p1, 0xff

    .line 115
    .line 116
    invoke-virtual {v3, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 117
    .line 118
    .line 119
    return-void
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
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Landroid/view/View;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    move p2, p1

    .line 5
    move-object p1, p0

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/DotsView;->f()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/DotsView;->e()V

    .line 12
    .line 13
    .line 14
    :cond_0
    if-nez p2, :cond_1

    .line 15
    .line 16
    iget-boolean p2, p1, Lcom/anagh/openliquid/internal/DotsView;->I:Z

    .line 17
    .line 18
    if-eqz p2, :cond_2

    .line 19
    .line 20
    :cond_1
    const/4 p2, 0x0

    .line 21
    iput-boolean p2, p1, Lcom/anagh/openliquid/internal/DotsView;->I:Z

    .line 22
    .line 23
    iget p2, p1, Lcom/anagh/openliquid/internal/DotsView;->w:I

    .line 24
    .line 25
    if-lez p2, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/DotsView;->c()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 31
    .line 32
    .line 33
    :cond_2
    return-void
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
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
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
.end method

.method public final onMeasure(II)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/DotsView;->f()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/anagh/openliquid/internal/DotsView;->y:I

    .line 5
    .line 6
    iget v1, p0, Lcom/anagh/openliquid/internal/DotsView;->w:I

    .line 7
    .line 8
    invoke-static {v0, v1}, Lcom/anagh/openliquid/internal/DotsView;->g(II)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iget v1, p0, Lcom/anagh/openliquid/internal/DotsView;->C:I

    .line 13
    .line 14
    iget v2, p0, Lcom/anagh/openliquid/internal/DotsView;->D:I

    .line 15
    .line 16
    add-int/2addr v1, v2

    .line 17
    iget v2, p0, Lcom/anagh/openliquid/internal/DotsView;->l:I

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    add-int/lit8 v4, v0, -0x1

    .line 25
    .line 26
    iget v5, p0, Lcom/anagh/openliquid/internal/DotsView;->m:I

    .line 27
    .line 28
    mul-int v4, v4, v5

    .line 29
    .line 30
    add-int/2addr v4, v2

    .line 31
    :goto_0
    add-int/2addr v1, v4

    .line 32
    iget v4, p0, Lcom/anagh/openliquid/internal/DotsView;->E:I

    .line 33
    .line 34
    iget v5, p0, Lcom/anagh/openliquid/internal/DotsView;->F:I

    .line 35
    .line 36
    add-int/2addr v4, v5

    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    const/4 v2, 0x0

    .line 40
    :cond_1
    add-int/2addr v4, v2

    .line 41
    invoke-static {v1, p1, v3}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    invoke-static {v4, p2, v3}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 50
    .line 51
    .line 52
    return-void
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

.method public final onRtlPropertiesChanged(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onRtlPropertiesChanged(I)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/DotsView;->I:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 8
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
.end method

.method public final onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/DotsView;->f()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/DotsView;->e()V

    .line 8
    .line 9
    .line 10
    iget p1, p0, Lcom/anagh/openliquid/internal/DotsView;->w:I

    .line 11
    .line 12
    if-lez p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/DotsView;->c()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 18
    .line 19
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
