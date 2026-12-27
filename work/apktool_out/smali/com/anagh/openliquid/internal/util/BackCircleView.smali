.class public Lcom/anagh/openliquid/internal/util/BackCircleView;
.super Landroid/view/View;
.source "SourceFile"


# static fields
.field public static final x:[I

.field public static final y:[I

.field public static final z:[F


# instance fields
.field public final k:Landroid/graphics/Paint;

.field public final l:Landroid/graphics/Paint;

.field public final m:Landroid/graphics/Paint;

.field public n:F

.field public o:F

.field public p:F

.field public q:F

.field public final r:Landroid/graphics/Path;

.field public s:Z

.field public t:Z

.field public u:I

.field public v:I

.field public w:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/high16 v0, -0x1000000

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    filled-new-array {v0, v1, v0, v1, v0}, [I

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sput-object v0, Lcom/anagh/openliquid/internal/util/BackCircleView;->x:[I

    .line 9
    .line 10
    const/4 v0, -0x1

    .line 11
    filled-new-array {v0, v1, v0, v1, v0}, [I

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/anagh/openliquid/internal/util/BackCircleView;->y:[I

    .line 16
    .line 17
    const/4 v0, 0x5

    .line 18
    new-array v0, v0, [F

    .line 19
    .line 20
    fill-array-data v0, :array_0

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/anagh/openliquid/internal/util/BackCircleView;->z:[F

    .line 24
    .line 25
    return-void

    .line 26
    nop

    .line 27
    :array_0
    .array-data 4
        0x0
        0x3e000000    # 0.125f
        0x3f000000    # 0.5f
        0x3f200000    # 0.625f
        0x3f800000    # 1.0f
    .end array-data
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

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
    iput-object p1, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->k:Landroid/graphics/Paint;

    .line 12
    .line 13
    new-instance v1, Landroid/graphics/Paint;

    .line 14
    .line 15
    invoke-direct {v1, p2}, Landroid/graphics/Paint;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->l:Landroid/graphics/Paint;

    .line 19
    .line 20
    new-instance v2, Landroid/graphics/Paint;

    .line 21
    .line 22
    invoke-direct {v2, p2}, Landroid/graphics/Paint;-><init>(I)V

    .line 23
    .line 24
    .line 25
    iput-object v2, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->m:Landroid/graphics/Paint;

    .line 26
    .line 27
    new-instance p2, Landroid/graphics/Path;

    .line 28
    .line 29
    invoke-direct {p2}, Landroid/graphics/Path;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object p2, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->r:Landroid/graphics/Path;

    .line 33
    .line 34
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->s:Z

    .line 35
    .line 36
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->t:Z

    .line 37
    .line 38
    const/4 p2, -0x1

    .line 39
    iput p2, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->u:I

    .line 40
    .line 41
    iput p2, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->v:I

    .line 42
    .line 43
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->w:Z

    .line 44
    .line 45
    sget-object p2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 46
    .line 47
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 48
    .line 49
    .line 50
    const p2, -0x7f333334

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 54
    .line 55
    .line 56
    sget-object p1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 57
    .line 58
    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 59
    .line 60
    .line 61
    sget-object p2, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 62
    .line 63
    invoke-virtual {v1, p2}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 64
    .line 65
    .line 66
    sget-object p2, Landroid/graphics/Paint$Join;->ROUND:Landroid/graphics/Paint$Join;

    .line 67
    .line 68
    invoke-virtual {v1, p2}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 69
    .line 70
    .line 71
    const/high16 p2, -0x1000000

    .line 72
    .line 73
    invoke-virtual {v1, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 77
    .line 78
    .line 79
    const/high16 p1, 0x3f800000    # 1.0f

    .line 80
    .line 81
    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 82
    .line 83
    .line 84
    return-void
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
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->k:Landroid/graphics/Paint;

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->t:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const/16 v1, 0xb4

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/16 v1, 0x80

    .line 11
    .line 12
    :goto_0
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->l:Landroid/graphics/Paint;

    .line 16
    .line 17
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->t:Z

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    const/16 v1, 0xa0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    const/16 v1, 0xff

    .line 25
    .line 26
    :goto_1
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 27
    .line 28
    .line 29
    return-void
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final b(II)V
    .locals 4

    .line 1
    if-lez p1, :cond_3

    .line 2
    .line 3
    if-gtz p2, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget v0, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->u:I

    .line 7
    .line 8
    if-ne v0, p1, :cond_1

    .line 9
    .line 10
    iget v0, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->v:I

    .line 11
    .line 12
    if-ne v0, p2, :cond_1

    .line 13
    .line 14
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->w:Z

    .line 15
    .line 16
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->s:Z

    .line 17
    .line 18
    if-ne v0, v1, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    iput p1, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->u:I

    .line 22
    .line 23
    iput p2, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->v:I

    .line 24
    .line 25
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->s:Z

    .line 26
    .line 27
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->w:Z

    .line 28
    .line 29
    iget-object p1, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->m:Landroid/graphics/Paint;

    .line 30
    .line 31
    new-instance p2, Landroid/graphics/SweepGradient;

    .line 32
    .line 33
    iget v0, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->n:F

    .line 34
    .line 35
    iget v1, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->o:F

    .line 36
    .line 37
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->s:Z

    .line 38
    .line 39
    if-eqz v2, :cond_2

    .line 40
    .line 41
    sget-object v2, Lcom/anagh/openliquid/internal/util/BackCircleView;->y:[I

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    sget-object v2, Lcom/anagh/openliquid/internal/util/BackCircleView;->x:[I

    .line 45
    .line 46
    :goto_0
    sget-object v3, Lcom/anagh/openliquid/internal/util/BackCircleView;->z:[F

    .line 47
    .line 48
    invoke-direct {p2, v0, v1, v2, v3}, Landroid/graphics/SweepGradient;-><init>(FF[I[F)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 52
    .line 53
    .line 54
    :cond_3
    :goto_1
    return-void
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

.method public final drawableStateChanged()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->drawableStateChanged()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->isPressed()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->t:Z

    .line 9
    .line 10
    if-eq v1, v0, :cond_0

    .line 11
    .line 12
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->t:Z

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/BackCircleView;->a()V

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
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->p:F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    cmpg-float v1, v0, v1

    .line 5
    .line 6
    if-gtz v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget v1, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->n:F

    .line 10
    .line 11
    iget v2, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->o:F

    .line 12
    .line 13
    iget-object v3, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->k:Landroid/graphics/Paint;

    .line 14
    .line 15
    invoke-virtual {p1, v1, v2, v0, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 16
    .line 17
    .line 18
    iget v0, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->n:F

    .line 19
    .line 20
    iget v1, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->o:F

    .line 21
    .line 22
    iget v2, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->q:F

    .line 23
    .line 24
    iget-object v3, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->m:Landroid/graphics/Paint;

    .line 25
    .line 26
    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->r:Landroid/graphics/Path;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->l:Landroid/graphics/Paint;

    .line 32
    .line 33
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 34
    .line 35
    .line 36
    return-void
    .line 37
    .line 38
    .line 39
.end method

.method public final onSizeChanged(IIII)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    if-lez p1, :cond_1

    .line 5
    .line 6
    if-gtz p2, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    int-to-float p3, p1

    .line 10
    const/high16 p4, 0x3f000000    # 0.5f

    .line 11
    .line 12
    mul-float p3, p3, p4

    .line 13
    .line 14
    iput p3, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->n:F

    .line 15
    .line 16
    int-to-float p3, p2

    .line 17
    mul-float p3, p3, p4

    .line 18
    .line 19
    iput p3, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->o:F

    .line 20
    .line 21
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 22
    .line 23
    .line 24
    move-result p3

    .line 25
    int-to-float p3, p3

    .line 26
    mul-float p3, p3, p4

    .line 27
    .line 28
    const v0, 0x3f666666    # 0.9f

    .line 29
    .line 30
    .line 31
    mul-float p3, p3, v0

    .line 32
    .line 33
    iput p3, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->p:F

    .line 34
    .line 35
    iget-object p3, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->m:Landroid/graphics/Paint;

    .line 36
    .line 37
    invoke-virtual {p3}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 38
    .line 39
    .line 40
    move-result p3

    .line 41
    iget v0, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->p:F

    .line 42
    .line 43
    mul-float p3, p3, p4

    .line 44
    .line 45
    sub-float p3, v0, p3

    .line 46
    .line 47
    iput p3, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->q:F

    .line 48
    .line 49
    iget-object p3, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->l:Landroid/graphics/Paint;

    .line 50
    .line 51
    const/high16 v1, 0x41100000    # 9.0f

    .line 52
    .line 53
    div-float/2addr v0, v1

    .line 54
    invoke-virtual {p3, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, p1, p2}, Lcom/anagh/openliquid/internal/util/BackCircleView;->b(II)V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->r:Landroid/graphics/Path;

    .line 61
    .line 62
    invoke-virtual {p1}, Landroid/graphics/Path;->reset()V

    .line 63
    .line 64
    .line 65
    iget p2, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->p:F

    .line 66
    .line 67
    const p3, 0x3ec28f5c    # 0.38f

    .line 68
    .line 69
    .line 70
    mul-float p3, p3, p2

    .line 71
    .line 72
    const v0, 0x3f4ccccd    # 0.8f

    .line 73
    .line 74
    .line 75
    mul-float p2, p2, v0

    .line 76
    .line 77
    iget v0, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->n:F

    .line 78
    .line 79
    mul-float p3, p3, p4

    .line 80
    .line 81
    add-float v1, v0, p3

    .line 82
    .line 83
    sub-float/2addr v0, p3

    .line 84
    iget p3, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->o:F

    .line 85
    .line 86
    mul-float p2, p2, p4

    .line 87
    .line 88
    sub-float p4, p3, p2

    .line 89
    .line 90
    add-float/2addr p3, p2

    .line 91
    invoke-virtual {p1, v1, p4}, Landroid/graphics/Path;->moveTo(FF)V

    .line 92
    .line 93
    .line 94
    iget p2, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->o:F

    .line 95
    .line 96
    invoke-virtual {p1, v0, p2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1, v1, p3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 100
    .line 101
    .line 102
    :cond_1
    :goto_0
    return-void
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

.method public setDarkMode(Z)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->s:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->s:Z

    .line 7
    .line 8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->k:Landroid/graphics/Paint;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    const v1, -0x7fc5c5c4

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const v1, -0x7f333334

    .line 17
    .line 18
    .line 19
    :goto_0
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/BackCircleView;->l:Landroid/graphics/Paint;

    .line 23
    .line 24
    if-eqz p1, :cond_2

    .line 25
    .line 26
    const/4 p1, -0x1

    .line 27
    goto :goto_1

    .line 28
    :cond_2
    const/high16 p1, -0x1000000

    .line 29
    .line 30
    :goto_1
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/BackCircleView;->a()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    invoke-virtual {p0, p1, v0}, Lcom/anagh/openliquid/internal/util/BackCircleView;->b(II)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 48
    .line 49
    .line 50
    return-void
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
