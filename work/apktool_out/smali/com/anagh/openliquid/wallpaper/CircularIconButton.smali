.class public Lcom/anagh/openliquid/wallpaper/CircularIconButton;
.super Landroid/view/View;
.source "SourceFile"


# static fields
.field public static final C:[F

.field public static final D:[I

.field public static final E:[I


# instance fields
.field public A:Z

.field public B:Landroid/graphics/drawable/Drawable;

.field public final k:Landroid/graphics/Paint;

.field public final l:Landroid/graphics/Paint;

.field public final m:Landroid/graphics/Paint;

.field public final n:Landroid/graphics/Path;

.field public final o:I

.field public final p:I

.field public final q:I

.field public final r:I

.field public s:F

.field public t:F

.field public u:F

.field public v:F

.field public w:Z

.field public x:Z

.field public y:I

.field public z:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [F

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->C:[F

    .line 8
    .line 9
    const v0, 0x18ffffff

    .line 10
    .line 11
    .line 12
    const/high16 v1, -0x80000000

    .line 13
    .line 14
    const v2, -0x4f000001

    .line 15
    .line 16
    .line 17
    filled-new-array {v2, v0, v1, v0, v2}, [I

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->D:[I

    .line 22
    .line 23
    const v0, 0x20ffffff

    .line 24
    .line 25
    .line 26
    const v1, -0x77000001

    .line 27
    .line 28
    .line 29
    const v2, -0x33000001    # -1.3421772E8f

    .line 30
    .line 31
    .line 32
    filled-new-array {v2, v0, v1, v0, v2}, [I

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    sput-object v0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->E:[I

    .line 37
    .line 38
    return-void

    .line 39
    :array_0
    .array-data 4
        0x0
        0x3e19999a    # 0.15f
        0x3f000000    # 0.5f
        0x3f266666    # 0.65f
        0x3f800000    # 1.0f
    .end array-data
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
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    .line 4
    .line 5
    new-instance p2, Landroid/graphics/Paint;

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-direct {p2, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->k:Landroid/graphics/Paint;

    .line 12
    .line 13
    new-instance v1, Landroid/graphics/Paint;

    .line 14
    .line 15
    invoke-direct {v1, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->l:Landroid/graphics/Paint;

    .line 19
    .line 20
    new-instance v2, Landroid/graphics/Paint;

    .line 21
    .line 22
    invoke-direct {v2, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 23
    .line 24
    .line 25
    iput-object v2, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->m:Landroid/graphics/Paint;

    .line 26
    .line 27
    new-instance v3, Landroid/graphics/Path;

    .line 28
    .line 29
    invoke-direct {v3}, Landroid/graphics/Path;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v3, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->n:Landroid/graphics/Path;

    .line 33
    .line 34
    const/4 v3, -0x1

    .line 35
    iput v3, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->y:I

    .line 36
    .line 37
    iput v3, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->z:I

    .line 38
    .line 39
    invoke-virtual {p0, v0}, Landroid/view/View;->setClickable(Z)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v0}, Landroid/view/View;->setFocusable(Z)V

    .line 43
    .line 44
    .line 45
    const v0, 0x7f06030d

    .line 46
    .line 47
    .line 48
    invoke-static {p1, v0}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    iput v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->o:I

    .line 53
    .line 54
    const v0, 0x7f06030c

    .line 55
    .line 56
    .line 57
    invoke-static {p1, v0}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    iput v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->p:I

    .line 62
    .line 63
    const v0, 0x7f06030f

    .line 64
    .line 65
    .line 66
    invoke-static {p1, v0}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    iput v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->q:I

    .line 71
    .line 72
    const v0, 0x7f06030e

    .line 73
    .line 74
    .line 75
    invoke-static {p1, v0}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    iput v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->r:I

    .line 80
    .line 81
    sget-object v0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 82
    .line 83
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 84
    .line 85
    .line 86
    iget v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->o:I

    .line 87
    .line 88
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 100
    .line 101
    const p2, 0x3f59999a    # 0.85f

    .line 102
    .line 103
    .line 104
    mul-float p1, p1, p2

    .line 105
    .line 106
    const/high16 p2, 0x3f800000    # 1.0f

    .line 107
    .line 108
    invoke-static {p2, p1}, Ljava/lang/Math;->max(FF)F

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    sget-object p2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 113
    .line 114
    invoke-virtual {v1, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v2, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 121
    .line 122
    .line 123
    sget-object p1, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 124
    .line 125
    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 126
    .line 127
    .line 128
    sget-object p1, Landroid/graphics/Paint$Join;->ROUND:Landroid/graphics/Paint$Join;

    .line 129
    .line 130
    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 131
    .line 132
    .line 133
    iget p1, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->q:I

    .line 134
    .line 135
    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 136
    .line 137
    .line 138
    return-void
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
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->w:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->p:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->o:I

    .line 9
    .line 10
    :goto_0
    invoke-static {v0}, Landroid/graphics/Color;->alpha(I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iget-object v1, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->k:Landroid/graphics/Paint;

    .line 15
    .line 16
    iget-boolean v2, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->x:Z

    .line 17
    .line 18
    const/16 v3, 0xff

    .line 19
    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    add-int/lit8 v0, v0, 0x34

    .line 23
    .line 24
    invoke-static {v3, v0}, Ljava/lang/Math;->min(II)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    :cond_1
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->m:Landroid/graphics/Paint;

    .line 32
    .line 33
    iget-boolean v1, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->x:Z

    .line 34
    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    const/16 v3, 0xb9

    .line 38
    .line 39
    :cond_2
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setAlpha(I)V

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

.method public final b()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->B:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->u:F

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    cmpg-float v1, v0, v1

    .line 9
    .line 10
    if-gtz v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const v1, 0x3ef5c28f    # 0.48f

    .line 14
    .line 15
    .line 16
    mul-float v0, v0, v1

    .line 17
    .line 18
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget v1, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->s:F

    .line 23
    .line 24
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    iget v2, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->t:F

    .line 29
    .line 30
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    iget-object v3, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->B:Landroid/graphics/drawable/Drawable;

    .line 35
    .line 36
    sub-int v4, v1, v0

    .line 37
    .line 38
    sub-int v5, v2, v0

    .line 39
    .line 40
    add-int/2addr v1, v0

    .line 41
    add-int/2addr v2, v0

    .line 42
    invoke-virtual {v3, v4, v5, v1, v2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 43
    .line 44
    .line 45
    :cond_1
    :goto_0
    return-void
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
.end method

.method public final c(II)V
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
    iget v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->y:I

    .line 7
    .line 8
    if-ne v0, p1, :cond_1

    .line 9
    .line 10
    iget v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->z:I

    .line 11
    .line 12
    if-ne v0, p2, :cond_1

    .line 13
    .line 14
    iget-boolean v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->A:Z

    .line 15
    .line 16
    iget-boolean v1, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->w:Z

    .line 17
    .line 18
    if-ne v0, v1, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    iput p1, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->y:I

    .line 22
    .line 23
    iput p2, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->z:I

    .line 24
    .line 25
    iget-boolean p1, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->w:Z

    .line 26
    .line 27
    iput-boolean p1, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->A:Z

    .line 28
    .line 29
    iget-object p1, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->l:Landroid/graphics/Paint;

    .line 30
    .line 31
    new-instance p2, Landroid/graphics/SweepGradient;

    .line 32
    .line 33
    iget v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->s:F

    .line 34
    .line 35
    iget v1, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->t:F

    .line 36
    .line 37
    iget-boolean v2, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->w:Z

    .line 38
    .line 39
    if-eqz v2, :cond_2

    .line 40
    .line 41
    sget-object v2, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->E:[I

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    sget-object v2, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->D:[I

    .line 45
    .line 46
    :goto_0
    sget-object v3, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->C:[F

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
    iget-boolean v1, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->x:Z

    .line 9
    .line 10
    if-eq v1, v0, :cond_1

    .line 11
    .line 12
    iput-boolean v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->x:Z

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->a()V

    .line 15
    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const v0, 0x3f6b851f    # 0.92f

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 24
    .line 25
    :goto_0
    invoke-virtual {p0, v0}, Landroid/view/View;->setScaleX(F)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v0}, Landroid/view/View;->setScaleY(F)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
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
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->u:F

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
    iget v1, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->s:F

    .line 10
    .line 11
    iget v2, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->t:F

    .line 12
    .line 13
    iget-object v3, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->k:Landroid/graphics/Paint;

    .line 14
    .line 15
    invoke-virtual {p1, v1, v2, v0, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 16
    .line 17
    .line 18
    iget v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->s:F

    .line 19
    .line 20
    iget v1, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->t:F

    .line 21
    .line 22
    iget v2, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->v:F

    .line 23
    .line 24
    iget-object v3, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->l:Landroid/graphics/Paint;

    .line 25
    .line 26
    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->B:Landroid/graphics/drawable/Drawable;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->n:Landroid/graphics/Path;

    .line 38
    .line 39
    iget-object v1, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->m:Landroid/graphics/Paint;

    .line 40
    .line 41
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 42
    .line 43
    .line 44
    return-void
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

.method public final onSizeChanged(IIII)V
    .locals 3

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
    iput p3, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->s:F

    .line 15
    .line 16
    int-to-float p3, p2

    .line 17
    mul-float p3, p3, p4

    .line 18
    .line 19
    iput p3, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->t:F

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
    const v0, 0x3f6b851f    # 0.92f

    .line 29
    .line 30
    .line 31
    mul-float p3, p3, v0

    .line 32
    .line 33
    iput p3, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->u:F

    .line 34
    .line 35
    iget-object v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->l:Landroid/graphics/Paint;

    .line 36
    .line 37
    invoke-virtual {v0}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    mul-float v0, v0, p4

    .line 42
    .line 43
    sub-float/2addr p3, v0

    .line 44
    const/4 v0, 0x0

    .line 45
    invoke-static {v0, p3}, Ljava/lang/Math;->max(FF)F

    .line 46
    .line 47
    .line 48
    move-result p3

    .line 49
    iput p3, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->v:F

    .line 50
    .line 51
    iget-object p3, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->m:Landroid/graphics/Paint;

    .line 52
    .line 53
    iget v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->u:F

    .line 54
    .line 55
    const v1, 0x3deb851f    # 0.115f

    .line 56
    .line 57
    .line 58
    mul-float v0, v0, v1

    .line 59
    .line 60
    const/high16 v1, 0x40000000    # 2.0f

    .line 61
    .line 62
    invoke-static {v1, v0}, Ljava/lang/Math;->max(FF)F

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    invoke-virtual {p3, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, p1, p2}, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->c(II)V

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->n:Landroid/graphics/Path;

    .line 73
    .line 74
    invoke-virtual {p1}, Landroid/graphics/Path;->rewind()V

    .line 75
    .line 76
    .line 77
    iget p2, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->u:F

    .line 78
    .line 79
    const p3, 0x3eae147b    # 0.34f

    .line 80
    .line 81
    .line 82
    mul-float p3, p3, p2

    .line 83
    .line 84
    const v0, 0x3f3851ec    # 0.72f

    .line 85
    .line 86
    .line 87
    mul-float p2, p2, v0

    .line 88
    .line 89
    iget v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->s:F

    .line 90
    .line 91
    const v1, 0x3ed70a3d    # 0.42f

    .line 92
    .line 93
    .line 94
    mul-float v1, v1, p3

    .line 95
    .line 96
    add-float/2addr v1, v0

    .line 97
    const v2, 0x3f147ae1    # 0.58f

    .line 98
    .line 99
    .line 100
    mul-float p3, p3, v2

    .line 101
    .line 102
    sub-float/2addr v0, p3

    .line 103
    iget p3, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->t:F

    .line 104
    .line 105
    mul-float p2, p2, p4

    .line 106
    .line 107
    sub-float/2addr p3, p2

    .line 108
    invoke-virtual {p1, v1, p3}, Landroid/graphics/Path;->moveTo(FF)V

    .line 109
    .line 110
    .line 111
    iget p3, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->t:F

    .line 112
    .line 113
    invoke-virtual {p1, v0, p3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 114
    .line 115
    .line 116
    iget p3, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->t:F

    .line 117
    .line 118
    add-float/2addr p3, p2

    .line 119
    invoke-virtual {p1, v1, p3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0}, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->b()V

    .line 123
    .line 124
    .line 125
    :cond_1
    :goto_0
    return-void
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
    iget-boolean v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->w:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->w:Z

    .line 7
    .line 8
    iget-object v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->k:Landroid/graphics/Paint;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    iget v1, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->p:I

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    iget v1, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->o:I

    .line 16
    .line 17
    :goto_0
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 18
    .line 19
    .line 20
    if-eqz p1, :cond_2

    .line 21
    .line 22
    iget p1, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->r:I

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_2
    iget p1, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->q:I

    .line 26
    .line 27
    :goto_1
    iget-object v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->m:Landroid/graphics/Paint;

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->B:Landroid/graphics/drawable/Drawable;

    .line 33
    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 37
    .line 38
    .line 39
    :cond_3
    invoke-virtual {p0}, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->a()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    invoke-virtual {p0, p1, v0}, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->c(II)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 54
    .line 55
    .line 56
    return-void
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

.method public setIconResource(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p1}, Landroid/support/v4/media/session/i;->R(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->B:Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    iget-boolean v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->w:Z

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->r:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget v0, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->q:I

    .line 29
    .line 30
    :goto_0
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->b()V

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/4 p1, 0x0

    .line 38
    iput-object p1, p0, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->B:Landroid/graphics/drawable/Drawable;

    .line 39
    .line 40
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 41
    .line 42
    .line 43
    return-void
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
