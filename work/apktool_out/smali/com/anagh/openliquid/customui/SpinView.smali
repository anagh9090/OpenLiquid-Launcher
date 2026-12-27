.class public Lcom/anagh/openliquid/customui/SpinView;
.super Landroid/view/View;
.source "SourceFile"


# static fields
.field public static final synthetic D:I


# instance fields
.field public final A:Landroid/os/HandlerThread;

.field public final B:Landroid/os/Handler;

.field public final C:Landroid/graphics/RectF;

.field public k:I

.field public l:F

.field public m:F

.field public n:F

.field public o:F

.field public p:F

.field public q:I

.field public r:I

.field public s:I

.field public t:I

.field public u:I

.field public v:F

.field public w:F

.field public final x:Landroid/graphics/Paint;

.field public final y:Landroid/graphics/Paint;

.field public z:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 6

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget-object v1, Lcom/anagh/openliquid/g;->D:[I

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-virtual {v0, p2, v1, v2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    const/4 v0, 0x5

    .line 24
    const/16 v1, 0xc

    .line 25
    .line 26
    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iput v0, p0, Lcom/anagh/openliquid/customui/SpinView;->k:I

    .line 31
    .line 32
    const/4 v0, 0x1

    .line 33
    const/high16 v3, 0x41400000    # 12.0f

    .line 34
    .line 35
    invoke-static {v0, v3, p1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    const/4 v4, 0x4

    .line 40
    invoke-virtual {p2, v4, v3}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    iput v3, p0, Lcom/anagh/openliquid/customui/SpinView;->l:F

    .line 45
    .line 46
    const/high16 v3, 0x40800000    # 4.0f

    .line 47
    .line 48
    invoke-static {v0, v3, p1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    invoke-virtual {p2, v1, v3}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    iput v1, p0, Lcom/anagh/openliquid/customui/SpinView;->m:F

    .line 57
    .line 58
    const/high16 v1, 0x41200000    # 10.0f

    .line 59
    .line 60
    invoke-static {v0, v1, p1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    const/4 v1, 0x7

    .line 65
    invoke-virtual {p2, v1, p1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    iput p1, p0, Lcom/anagh/openliquid/customui/SpinView;->n:F

    .line 70
    .line 71
    const/16 p1, 0x9

    .line 72
    .line 73
    const/high16 v1, 0x3f800000    # 1.0f

    .line 74
    .line 75
    invoke-virtual {p2, p1, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    iput p1, p0, Lcom/anagh/openliquid/customui/SpinView;->o:F

    .line 80
    .line 81
    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    iput p1, p0, Lcom/anagh/openliquid/customui/SpinView;->p:F

    .line 86
    .line 87
    const/4 p1, -0x1

    .line 88
    invoke-virtual {p2, v2, p1}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    iput p1, p0, Lcom/anagh/openliquid/customui/SpinView;->q:I

    .line 93
    .line 94
    const/4 p1, 0x3

    .line 95
    invoke-virtual {p2, p1, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    iput p1, p0, Lcom/anagh/openliquid/customui/SpinView;->r:I

    .line 100
    .line 101
    const/4 p1, 0x6

    .line 102
    const/high16 v3, 0x3e800000    # 0.25f

    .line 103
    .line 104
    invoke-virtual {p2, p1, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    const/high16 v3, 0x437f0000    # 255.0f

    .line 109
    .line 110
    mul-float p1, p1, v3

    .line 111
    .line 112
    float-to-int p1, p1

    .line 113
    iput p1, p0, Lcom/anagh/openliquid/customui/SpinView;->s:I

    .line 114
    .line 115
    const/16 p1, 0x8

    .line 116
    .line 117
    invoke-virtual {p2, p1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    iput p1, p0, Lcom/anagh/openliquid/customui/SpinView;->t:I

    .line 122
    .line 123
    const/4 p1, 0x2

    .line 124
    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    iput p1, p0, Lcom/anagh/openliquid/customui/SpinView;->u:I

    .line 129
    .line 130
    const/16 p1, 0xa

    .line 131
    .line 132
    invoke-virtual {p2, p1, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    iput p1, p0, Lcom/anagh/openliquid/customui/SpinView;->v:F

    .line 137
    .line 138
    const/16 p1, 0xb

    .line 139
    .line 140
    const/16 v1, 0x3c

    .line 141
    .line 142
    invoke-virtual {p2, p1, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 143
    .line 144
    .line 145
    move-result p1

    .line 146
    int-to-float p1, p1

    .line 147
    const/high16 v1, 0x42c80000    # 100.0f

    .line 148
    .line 149
    div-float/2addr p1, v1

    .line 150
    iput p1, p0, Lcom/anagh/openliquid/customui/SpinView;->w:F

    .line 151
    .line 152
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 153
    .line 154
    .line 155
    new-instance p1, Landroid/graphics/Paint;

    .line 156
    .line 157
    invoke-direct {p1, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 158
    .line 159
    .line 160
    iput-object p1, p0, Lcom/anagh/openliquid/customui/SpinView;->x:Landroid/graphics/Paint;

    .line 161
    .line 162
    iget p2, p0, Lcom/anagh/openliquid/customui/SpinView;->q:I

    .line 163
    .line 164
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 165
    .line 166
    .line 167
    new-instance p1, Landroid/graphics/Paint;

    .line 168
    .line 169
    invoke-direct {p1, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 170
    .line 171
    .line 172
    iput-object p1, p0, Lcom/anagh/openliquid/customui/SpinView;->y:Landroid/graphics/Paint;

    .line 173
    .line 174
    iget p2, p0, Lcom/anagh/openliquid/customui/SpinView;->r:I

    .line 175
    .line 176
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 177
    .line 178
    .line 179
    new-instance p1, Landroid/os/HandlerThread;

    .line 180
    .line 181
    const-string p2, "SpinView"

    .line 182
    .line 183
    invoke-direct {p1, p2}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    iput-object p1, p0, Lcom/anagh/openliquid/customui/SpinView;->A:Landroid/os/HandlerThread;

    .line 187
    .line 188
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 189
    .line 190
    .line 191
    new-instance p1, Landroid/os/Handler;

    .line 192
    .line 193
    iget-object p2, p0, Lcom/anagh/openliquid/customui/SpinView;->A:Landroid/os/HandlerThread;

    .line 194
    .line 195
    invoke-virtual {p2}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 196
    .line 197
    .line 198
    move-result-object p2

    .line 199
    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 200
    .line 201
    .line 202
    iput-object p1, p0, Lcom/anagh/openliquid/customui/SpinView;->B:Landroid/os/Handler;

    .line 203
    .line 204
    new-instance p1, Landroid/graphics/RectF;

    .line 205
    .line 206
    iget p2, p0, Lcom/anagh/openliquid/customui/SpinView;->n:F

    .line 207
    .line 208
    iget v0, p0, Lcom/anagh/openliquid/customui/SpinView;->o:F

    .line 209
    .line 210
    mul-float v1, p2, v0

    .line 211
    .line 212
    iget v2, p0, Lcom/anagh/openliquid/customui/SpinView;->m:F

    .line 213
    .line 214
    neg-float v3, v2

    .line 215
    const/high16 v4, 0x40000000    # 2.0f

    .line 216
    .line 217
    div-float/2addr v3, v4

    .line 218
    mul-float v3, v3, v0

    .line 219
    .line 220
    iget v5, p0, Lcom/anagh/openliquid/customui/SpinView;->l:F

    .line 221
    .line 222
    add-float/2addr p2, v5

    .line 223
    mul-float p2, p2, v0

    .line 224
    .line 225
    div-float/2addr v2, v4

    .line 226
    mul-float v2, v2, v0

    .line 227
    .line 228
    invoke-direct {p1, v1, v3, p2, v2}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 229
    .line 230
    .line 231
    iput-object p1, p0, Lcom/anagh/openliquid/customui/SpinView;->C:Landroid/graphics/RectF;

    .line 232
    .line 233
    return-void
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
.end method


# virtual methods
.method public getColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/SpinView;->q:I

    .line 2
    .line 3
    return v0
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
.end method

.method public getCorners()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/SpinView;->p:F

    .line 2
    .line 3
    return v0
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
.end method

.method public getDirection()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/SpinView;->u:I

    .line 2
    .line 3
    return v0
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
.end method

.method public getFadeColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/SpinView;->r:I

    .line 2
    .line 3
    return v0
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
.end method

.method public getLength()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/SpinView;->l:F

    .line 2
    .line 3
    return v0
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
.end method

.method public getLineWidth()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/SpinView;->m:F

    .line 2
    .line 3
    return v0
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
.end method

.method public getLines()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/SpinView;->k:I

    .line 2
    .line 3
    return v0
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
.end method

.method public getOpacity()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/SpinView;->s:I

    .line 2
    .line 3
    return v0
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
.end method

.method public getRadius()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/SpinView;->n:F

    .line 2
    .line 3
    return v0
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
.end method

.method public getRotate()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/SpinView;->t:I

    .line 2
    .line 3
    return v0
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
.end method

.method public getScale()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/SpinView;->o:F

    .line 2
    .line 3
    return v0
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
.end method

.method public getSpeed()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/SpinView;->v:F

    .line 2
    .line 3
    return v0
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
.end method

.method public getTrail()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/SpinView;->w:F

    .line 2
    .line 3
    return v0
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
.end method

.method public final onAttachedToWindow()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/customui/SpinView;->B:Landroid/os/Handler;

    .line 5
    .line 6
    new-instance v1, LA3/h;

    .line 7
    .line 8
    const/16 v2, 0x8

    .line 9
    .line 10
    invoke-direct {v1, v2, p0}, LA3/h;-><init>(ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    return-void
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
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 7

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    :goto_0
    iget v1, p0, Lcom/anagh/openliquid/customui/SpinView;->k:I

    .line 6
    .line 7
    if-ge v0, v1, :cond_4

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    int-to-float v1, v1

    .line 17
    const/high16 v2, 0x40000000    # 2.0f

    .line 18
    .line 19
    div-float/2addr v1, v2

    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    int-to-float v3, v3

    .line 25
    div-float/2addr v3, v2

    .line 26
    invoke-virtual {p1, v1, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 27
    .line 28
    .line 29
    iget v1, p0, Lcom/anagh/openliquid/customui/SpinView;->k:I

    .line 30
    .line 31
    int-to-float v1, v1

    .line 32
    const/high16 v2, 0x43b40000    # 360.0f

    .line 33
    .line 34
    div-float/2addr v2, v1

    .line 35
    int-to-float v1, v0

    .line 36
    mul-float v2, v2, v1

    .line 37
    .line 38
    iget v1, p0, Lcom/anagh/openliquid/customui/SpinView;->t:I

    .line 39
    .line 40
    int-to-float v1, v1

    .line 41
    add-float/2addr v2, v1

    .line 42
    float-to-double v1, v2

    .line 43
    invoke-static {v1, v2}, Ljava/lang/Math;->floor(D)D

    .line 44
    .line 45
    .line 46
    move-result-wide v1

    .line 47
    double-to-float v1, v1

    .line 48
    invoke-virtual {p1, v1}, Landroid/graphics/Canvas;->rotate(F)V

    .line 49
    .line 50
    .line 51
    iget v1, p0, Lcom/anagh/openliquid/customui/SpinView;->r:I

    .line 52
    .line 53
    invoke-static {v1}, Landroid/graphics/Color;->alpha(I)I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-lez v1, :cond_0

    .line 58
    .line 59
    iget-object v1, p0, Lcom/anagh/openliquid/customui/SpinView;->C:Landroid/graphics/RectF;

    .line 60
    .line 61
    iget v2, p0, Lcom/anagh/openliquid/customui/SpinView;->p:F

    .line 62
    .line 63
    iget v3, p0, Lcom/anagh/openliquid/customui/SpinView;->m:F

    .line 64
    .line 65
    mul-float v4, v2, v3

    .line 66
    .line 67
    iget v5, p0, Lcom/anagh/openliquid/customui/SpinView;->o:F

    .line 68
    .line 69
    mul-float v4, v4, v5

    .line 70
    .line 71
    mul-float v2, v2, v3

    .line 72
    .line 73
    mul-float v2, v2, v5

    .line 74
    .line 75
    iget-object v3, p0, Lcom/anagh/openliquid/customui/SpinView;->y:Landroid/graphics/Paint;

    .line 76
    .line 77
    invoke-virtual {p1, v1, v4, v2, v3}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 78
    .line 79
    .line 80
    :cond_0
    iget-object v1, p0, Lcom/anagh/openliquid/customui/SpinView;->x:Landroid/graphics/Paint;

    .line 81
    .line 82
    iget v2, p0, Lcom/anagh/openliquid/customui/SpinView;->z:I

    .line 83
    .line 84
    int-to-float v2, v2

    .line 85
    const/16 v3, 0x32

    .line 86
    .line 87
    int-to-float v3, v3

    .line 88
    div-float/2addr v2, v3

    .line 89
    iget v3, p0, Lcom/anagh/openliquid/customui/SpinView;->v:F

    .line 90
    .line 91
    mul-float v2, v2, v3

    .line 92
    .line 93
    const/high16 v3, 0x3f800000    # 1.0f

    .line 94
    .line 95
    rem-float/2addr v2, v3

    .line 96
    add-int/lit8 v0, v0, 0x1

    .line 97
    .line 98
    int-to-float v4, v0

    .line 99
    iget v5, p0, Lcom/anagh/openliquid/customui/SpinView;->k:I

    .line 100
    .line 101
    int-to-float v5, v5

    .line 102
    div-float/2addr v4, v5

    .line 103
    iget v5, p0, Lcom/anagh/openliquid/customui/SpinView;->u:I

    .line 104
    .line 105
    int-to-float v5, v5

    .line 106
    mul-float v4, v4, v5

    .line 107
    .line 108
    sub-float/2addr v2, v4

    .line 109
    const/4 v4, 0x0

    .line 110
    cmpg-float v6, v2, v4

    .line 111
    .line 112
    if-ltz v6, :cond_1

    .line 113
    .line 114
    cmpl-float v6, v2, v3

    .line 115
    .line 116
    if-lez v6, :cond_2

    .line 117
    .line 118
    :cond_1
    add-float/2addr v2, v5

    .line 119
    :cond_2
    iget v5, p0, Lcom/anagh/openliquid/customui/SpinView;->w:F

    .line 120
    .line 121
    div-float/2addr v2, v5

    .line 122
    sub-float/2addr v3, v2

    .line 123
    cmpg-float v2, v3, v4

    .line 124
    .line 125
    if-gez v2, :cond_3

    .line 126
    .line 127
    iget v2, p0, Lcom/anagh/openliquid/customui/SpinView;->s:I

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_3
    iget v2, p0, Lcom/anagh/openliquid/customui/SpinView;->s:I

    .line 131
    .line 132
    rsub-int v4, v2, 0xff

    .line 133
    .line 134
    int-to-float v4, v4

    .line 135
    mul-float v4, v4, v3

    .line 136
    .line 137
    float-to-int v3, v4

    .line 138
    add-int/2addr v2, v3

    .line 139
    :goto_1
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 140
    .line 141
    .line 142
    iget-object v1, p0, Lcom/anagh/openliquid/customui/SpinView;->C:Landroid/graphics/RectF;

    .line 143
    .line 144
    iget v2, p0, Lcom/anagh/openliquid/customui/SpinView;->p:F

    .line 145
    .line 146
    iget v3, p0, Lcom/anagh/openliquid/customui/SpinView;->m:F

    .line 147
    .line 148
    mul-float v4, v2, v3

    .line 149
    .line 150
    iget v5, p0, Lcom/anagh/openliquid/customui/SpinView;->o:F

    .line 151
    .line 152
    mul-float v4, v4, v5

    .line 153
    .line 154
    mul-float v2, v2, v3

    .line 155
    .line 156
    mul-float v2, v2, v5

    .line 157
    .line 158
    iget-object v3, p0, Lcom/anagh/openliquid/customui/SpinView;->x:Landroid/graphics/Paint;

    .line 159
    .line 160
    invoke-virtual {p1, v1, v4, v2, v3}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 164
    .line 165
    .line 166
    goto/16 :goto_0

    .line 167
    .line 168
    :cond_4
    return-void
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

.method public final onMeasure(II)V
    .locals 3

    .line 1
    iget p1, p0, Lcom/anagh/openliquid/customui/SpinView;->n:F

    .line 2
    .line 3
    iget p2, p0, Lcom/anagh/openliquid/customui/SpinView;->l:F

    .line 4
    .line 5
    add-float/2addr p1, p2

    .line 6
    const/high16 p2, 0x40000000    # 2.0f

    .line 7
    .line 8
    mul-float p1, p1, p2

    .line 9
    .line 10
    iget v0, p0, Lcom/anagh/openliquid/customui/SpinView;->o:F

    .line 11
    .line 12
    mul-float p1, p1, v0

    .line 13
    .line 14
    float-to-int p1, p1

    .line 15
    const/high16 v0, 0x40000000    # 2.0f

    .line 16
    .line 17
    invoke-static {p1, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iget v1, p0, Lcom/anagh/openliquid/customui/SpinView;->n:F

    .line 22
    .line 23
    iget v2, p0, Lcom/anagh/openliquid/customui/SpinView;->l:F

    .line 24
    .line 25
    add-float/2addr v1, v2

    .line 26
    mul-float v1, v1, p2

    .line 27
    .line 28
    iget p2, p0, Lcom/anagh/openliquid/customui/SpinView;->o:F

    .line 29
    .line 30
    mul-float v1, v1, p2

    .line 31
    .line 32
    float-to-int p2, v1

    .line 33
    invoke-static {p2, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 38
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
.end method

.method public setColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/customui/SpinView;->q:I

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

.method public setCorners(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/customui/SpinView;->p:F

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

.method public setDirection(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/customui/SpinView;->u:I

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

.method public setFadeColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/customui/SpinView;->r:I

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

.method public setLength(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/customui/SpinView;->l:F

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

.method public setLineWidth(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/customui/SpinView;->m:F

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

.method public setLines(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/customui/SpinView;->k:I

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

.method public setOpacity(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/customui/SpinView;->s:I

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

.method public setRadius(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/customui/SpinView;->n:F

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

.method public setRotate(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/customui/SpinView;->t:I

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

.method public setScale(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/customui/SpinView;->o:F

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

.method public setSpeed(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/customui/SpinView;->v:F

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

.method public setTrail(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/customui/SpinView;->w:F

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
