.class public final LR3/b;
.super Landroid/view/View;
.source "SourceFile"


# instance fields
.field public final A:F

.field public final B:F

.field public C:I

.field public D:I

.field public E:I

.field public F:Ljava/lang/String;

.field public G:Ljava/lang/String;

.field public final H:F

.field public I:Z

.field public J:Z

.field public K:Landroid/widget/TextView;

.field public L:F

.field public M:F

.field public N:F

.field public O:LR3/a;

.field public final k:Landroid/graphics/Paint;

.field public final l:Landroid/graphics/Paint;

.field public final m:Landroid/graphics/Paint;

.field public final n:Landroid/graphics/Paint;

.field public final o:Landroid/graphics/Paint;

.field public final p:Landroid/graphics/Paint;

.field public final q:Landroid/graphics/Paint;

.field public final r:Landroid/graphics/RectF;

.field public final s:Landroid/graphics/RectF;

.field public final t:Landroid/graphics/RectF;

.field public final u:I

.field public final v:I

.field public final w:F

.field public final x:F

.field public final y:F

.field public final z:F


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;)V
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-direct {p0, p1, v0, v1}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Landroid/graphics/Paint;

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-direct {v0, v2}, Landroid/graphics/Paint;-><init>(I)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, LR3/b;->k:Landroid/graphics/Paint;

    .line 13
    .line 14
    new-instance v3, Landroid/graphics/Paint;

    .line 15
    .line 16
    invoke-direct {v3, v2}, Landroid/graphics/Paint;-><init>(I)V

    .line 17
    .line 18
    .line 19
    iput-object v3, p0, LR3/b;->l:Landroid/graphics/Paint;

    .line 20
    .line 21
    new-instance v4, Landroid/graphics/Paint;

    .line 22
    .line 23
    invoke-direct {v4, v2}, Landroid/graphics/Paint;-><init>(I)V

    .line 24
    .line 25
    .line 26
    iput-object v4, p0, LR3/b;->m:Landroid/graphics/Paint;

    .line 27
    .line 28
    new-instance v5, Landroid/graphics/Paint;

    .line 29
    .line 30
    invoke-direct {v5, v2}, Landroid/graphics/Paint;-><init>(I)V

    .line 31
    .line 32
    .line 33
    iput-object v5, p0, LR3/b;->n:Landroid/graphics/Paint;

    .line 34
    .line 35
    new-instance v6, Landroid/graphics/Paint;

    .line 36
    .line 37
    invoke-direct {v6, v2}, Landroid/graphics/Paint;-><init>(I)V

    .line 38
    .line 39
    .line 40
    iput-object v6, p0, LR3/b;->o:Landroid/graphics/Paint;

    .line 41
    .line 42
    new-instance v7, Landroid/graphics/Paint;

    .line 43
    .line 44
    invoke-direct {v7, v2}, Landroid/graphics/Paint;-><init>(I)V

    .line 45
    .line 46
    .line 47
    iput-object v7, p0, LR3/b;->p:Landroid/graphics/Paint;

    .line 48
    .line 49
    new-instance v8, Landroid/graphics/Paint;

    .line 50
    .line 51
    invoke-direct {v8, v2}, Landroid/graphics/Paint;-><init>(I)V

    .line 52
    .line 53
    .line 54
    iput-object v8, p0, LR3/b;->q:Landroid/graphics/Paint;

    .line 55
    .line 56
    new-instance v9, Landroid/graphics/RectF;

    .line 57
    .line 58
    invoke-direct {v9}, Landroid/graphics/RectF;-><init>()V

    .line 59
    .line 60
    .line 61
    iput-object v9, p0, LR3/b;->r:Landroid/graphics/RectF;

    .line 62
    .line 63
    new-instance v9, Landroid/graphics/RectF;

    .line 64
    .line 65
    invoke-direct {v9}, Landroid/graphics/RectF;-><init>()V

    .line 66
    .line 67
    .line 68
    iput-object v9, p0, LR3/b;->s:Landroid/graphics/RectF;

    .line 69
    .line 70
    new-instance v9, Landroid/graphics/RectF;

    .line 71
    .line 72
    invoke-direct {v9}, Landroid/graphics/RectF;-><init>()V

    .line 73
    .line 74
    .line 75
    iput-object v9, p0, LR3/b;->t:Landroid/graphics/RectF;

    .line 76
    .line 77
    iput v1, p0, LR3/b;->C:I

    .line 78
    .line 79
    const/16 v9, 0x64

    .line 80
    .line 81
    iput v9, p0, LR3/b;->D:I

    .line 82
    .line 83
    const/16 v9, 0x46

    .line 84
    .line 85
    iput v9, p0, LR3/b;->E:I

    .line 86
    .line 87
    const-string v9, "%"

    .line 88
    .line 89
    iput-object v9, p0, LR3/b;->F:Ljava/lang/String;

    .line 90
    .line 91
    const-string v9, "70%"

    .line 92
    .line 93
    iput-object v9, p0, LR3/b;->G:Ljava/lang/String;

    .line 94
    .line 95
    const/4 v9, 0x0

    .line 96
    iput v9, p0, LR3/b;->H:F

    .line 97
    .line 98
    iput-boolean v1, p0, LR3/b;->I:Z

    .line 99
    .line 100
    iput-boolean v1, p0, LR3/b;->J:Z

    .line 101
    .line 102
    invoke-virtual {p1}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    .line 111
    .line 112
    iput v1, p0, LR3/b;->w:F

    .line 113
    .line 114
    const/high16 v9, 0x40b00000    # 5.5f

    .line 115
    .line 116
    mul-float v9, v9, v1

    .line 117
    .line 118
    iput v9, p0, LR3/b;->x:F

    .line 119
    .line 120
    const/high16 v9, 0x41180000    # 9.5f

    .line 121
    .line 122
    mul-float v9, v9, v1

    .line 123
    .line 124
    iput v9, p0, LR3/b;->y:F

    .line 125
    .line 126
    const/high16 v9, 0x42300000    # 44.0f

    .line 127
    .line 128
    mul-float v9, v9, v1

    .line 129
    .line 130
    iput v9, p0, LR3/b;->z:F

    .line 131
    .line 132
    const/high16 v9, 0x41c00000    # 24.0f

    .line 133
    .line 134
    mul-float v9, v9, v1

    .line 135
    .line 136
    iput v9, p0, LR3/b;->A:F

    .line 137
    .line 138
    const/high16 v9, 0x41100000    # 9.0f

    .line 139
    .line 140
    mul-float v9, v9, v1

    .line 141
    .line 142
    iput v9, p0, LR3/b;->B:F

    .line 143
    .line 144
    const v9, 0x7f0602f5

    .line 145
    .line 146
    .line 147
    invoke-static {p1, v9}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 148
    .line 149
    .line 150
    move-result v9

    .line 151
    iput v9, p0, LR3/b;->u:I

    .line 152
    .line 153
    const v9, 0x7f0602f4

    .line 154
    .line 155
    .line 156
    invoke-static {p1, v9}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 157
    .line 158
    .line 159
    move-result v9

    .line 160
    iput v9, p0, LR3/b;->v:I

    .line 161
    .line 162
    sget-object v9, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 163
    .line 164
    invoke-virtual {v0, v9}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 165
    .line 166
    .line 167
    const v10, 0x7f0602f7

    .line 168
    .line 169
    .line 170
    invoke-static {p1, v10}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 171
    .line 172
    .line 173
    move-result v10

    .line 174
    invoke-virtual {v0, v10}, Landroid/graphics/Paint;->setColor(I)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v3, v9}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v4, v9}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 181
    .line 182
    .line 183
    const v0, 0x7f0602f6

    .line 184
    .line 185
    .line 186
    invoke-static {p1, v0}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 187
    .line 188
    .line 189
    move-result v0

    .line 190
    invoke-virtual {v4, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v5, v9}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 194
    .line 195
    .line 196
    const/high16 v0, 0x36000000

    .line 197
    .line 198
    invoke-virtual {v5, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v6, v9}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 202
    .line 203
    .line 204
    const v0, 0x3dffffff    # 0.12499999f

    .line 205
    .line 206
    .line 207
    invoke-virtual {v6, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 208
    .line 209
    .line 210
    sget-object v0, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 211
    .line 212
    invoke-virtual {v7, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 213
    .line 214
    .line 215
    const v0, 0x3f59999a    # 0.85f

    .line 216
    .line 217
    .line 218
    mul-float v1, v1, v0

    .line 219
    .line 220
    const/high16 v0, 0x3f800000    # 1.0f

    .line 221
    .line 222
    invoke-static {v0, v1}, Ljava/lang/Math;->max(FF)F

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    invoke-virtual {v7, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 227
    .line 228
    .line 229
    const v0, 0x6bffffff

    .line 230
    .line 231
    .line 232
    invoke-virtual {v7, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 233
    .line 234
    .line 235
    const/4 v0, -0x1

    .line 236
    invoke-virtual {v8, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 237
    .line 238
    .line 239
    sget-object v0, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 240
    .line 241
    invoke-virtual {v8, v0}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 242
    .line 243
    .line 244
    sget-object v0, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    .line 245
    .line 246
    invoke-static {v0, v2}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    invoke-virtual {v8, v0}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 251
    .line 252
    .line 253
    invoke-virtual {p1}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 258
    .line 259
    .line 260
    move-result-object p1

    .line 261
    const/4 v0, 0x2

    .line 262
    const/high16 v1, 0x41280000    # 10.5f

    .line 263
    .line 264
    invoke-static {v0, v1, p1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 265
    .line 266
    .line 267
    move-result p1

    .line 268
    invoke-virtual {v8, p1}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v8}, Landroid/graphics/Paint;->getFontMetrics()Landroid/graphics/Paint$FontMetrics;

    .line 272
    .line 273
    .line 274
    move-result-object p1

    .line 275
    iget v0, p1, Landroid/graphics/Paint$FontMetrics;->ascent:F

    .line 276
    .line 277
    iget p1, p1, Landroid/graphics/Paint$FontMetrics;->descent:F

    .line 278
    .line 279
    add-float/2addr v0, p1

    .line 280
    neg-float p1, v0

    .line 281
    const/high16 v0, 0x3f000000    # 0.5f

    .line 282
    .line 283
    mul-float p1, p1, v0

    .line 284
    .line 285
    iput p1, p0, LR3/b;->H:F

    .line 286
    .line 287
    return-void
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
.end method

.method private getFraction()F
    .locals 3

    .line 1
    iget v0, p0, LR3/b;->E:I

    .line 2
    .line 3
    iget v1, p0, LR3/b;->C:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    int-to-float v0, v0

    .line 7
    iget v2, p0, LR3/b;->D:I

    .line 8
    .line 9
    sub-int/2addr v2, v1

    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    int-to-float v1, v1

    .line 16
    div-float/2addr v0, v1

    .line 17
    return v0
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


# virtual methods
.method public final a(Landroid/widget/TextView;)V
    .locals 1

    .line 1
    iput-object p1, p0, LR3/b;->K:Landroid/widget/TextView;

    .line 2
    .line 3
    iget-object v0, p0, LR3/b;->G:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    return-void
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

.method public final b(I)V
    .locals 2

    .line 1
    iget v0, p0, LR3/b;->C:I

    .line 2
    .line 3
    iget v1, p0, LR3/b;->D:I

    .line 4
    .line 5
    invoke-static {v1, p1}, Ljava/lang/Math;->min(II)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    iput p1, p0, LR3/b;->E:I

    .line 14
    .line 15
    new-instance p1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    iget v0, p0, LR3/b;->E:I

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, LR3/b;->F:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, LR3/b;->G:Ljava/lang/String;

    .line 35
    .line 36
    iget-object v0, p0, LR3/b;->K:Landroid/widget/TextView;

    .line 37
    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    invoke-virtual {p0}, LR3/b;->c()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 47
    .line 48
    .line 49
    return-void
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

.method public final c()V
    .locals 9

    .line 1
    iget v0, p0, LR3/b;->M:F

    .line 2
    .line 3
    iget v1, p0, LR3/b;->L:F

    .line 4
    .line 5
    cmpg-float v0, v0, v1

    .line 6
    .line 7
    if-gtz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, LR3/b;->l:Landroid/graphics/Paint;

    .line 11
    .line 12
    new-instance v1, Landroid/graphics/LinearGradient;

    .line 13
    .line 14
    iget v2, p0, LR3/b;->L:F

    .line 15
    .line 16
    iget v3, p0, LR3/b;->N:F

    .line 17
    .line 18
    iget v4, p0, LR3/b;->M:F

    .line 19
    .line 20
    iget v7, p0, LR3/b;->v:I

    .line 21
    .line 22
    sget-object v8, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 23
    .line 24
    iget v6, p0, LR3/b;->u:I

    .line 25
    .line 26
    move v5, v3

    .line 27
    invoke-direct/range {v1 .. v8}, Landroid/graphics/LinearGradient;-><init>(FFFFIILandroid/graphics/Shader$TileMode;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final d(II)V
    .locals 10

    .line 1
    if-lez p1, :cond_2

    .line 2
    .line 3
    if-gtz p2, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    int-to-float p2, p2

    .line 7
    const/high16 v0, 0x3f000000    # 0.5f

    .line 8
    .line 9
    mul-float p2, p2, v0

    .line 10
    .line 11
    iput p2, p0, LR3/b;->N:F

    .line 12
    .line 13
    iget p2, p0, LR3/b;->y:F

    .line 14
    .line 15
    iget v1, p0, LR3/b;->w:F

    .line 16
    .line 17
    add-float v2, p2, v1

    .line 18
    .line 19
    iget-boolean v3, p0, LR3/b;->J:Z

    .line 20
    .line 21
    iget v4, p0, LR3/b;->z:F

    .line 22
    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    iget v3, p0, LR3/b;->B:F

    .line 26
    .line 27
    add-float/2addr v3, v4

    .line 28
    add-float/2addr v3, v1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    add-float v3, p2, v1

    .line 31
    .line 32
    :goto_0
    iput v2, p0, LR3/b;->L:F

    .line 33
    .line 34
    const/high16 v5, 0x41200000    # 10.0f

    .line 35
    .line 36
    add-float/2addr v2, v5

    .line 37
    int-to-float p1, p1

    .line 38
    sub-float v3, p1, v3

    .line 39
    .line 40
    const/high16 v5, 0x3e800000    # 0.25f

    .line 41
    .line 42
    mul-float v5, v5, p2

    .line 43
    .line 44
    sub-float/2addr v3, v5

    .line 45
    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    iput v2, p0, LR3/b;->M:F

    .line 50
    .line 51
    iget-object v3, p0, LR3/b;->r:Landroid/graphics/RectF;

    .line 52
    .line 53
    iget v5, p0, LR3/b;->L:F

    .line 54
    .line 55
    const v6, 0x3e4ccccd    # 0.2f

    .line 56
    .line 57
    .line 58
    mul-float v7, p2, v6

    .line 59
    .line 60
    sub-float/2addr v5, v7

    .line 61
    iget v7, p0, LR3/b;->N:F

    .line 62
    .line 63
    iget v8, p0, LR3/b;->x:F

    .line 64
    .line 65
    mul-float v9, v8, v0

    .line 66
    .line 67
    sub-float v9, v7, v9

    .line 68
    .line 69
    mul-float p2, p2, v6

    .line 70
    .line 71
    add-float/2addr p2, v2

    .line 72
    mul-float v8, v8, v0

    .line 73
    .line 74
    add-float/2addr v8, v7

    .line 75
    invoke-virtual {v3, v5, v9, p2, v8}, Landroid/graphics/RectF;->set(FFFF)V

    .line 76
    .line 77
    .line 78
    sub-float/2addr p1, v1

    .line 79
    sub-float p2, p1, v4

    .line 80
    .line 81
    iget-object v1, p0, LR3/b;->t:Landroid/graphics/RectF;

    .line 82
    .line 83
    iget v2, p0, LR3/b;->N:F

    .line 84
    .line 85
    iget v3, p0, LR3/b;->A:F

    .line 86
    .line 87
    mul-float v4, v3, v0

    .line 88
    .line 89
    sub-float v4, v2, v4

    .line 90
    .line 91
    mul-float v3, v3, v0

    .line 92
    .line 93
    add-float/2addr v3, v2

    .line 94
    invoke-virtual {v1, p2, v4, p1, v3}, Landroid/graphics/RectF;->set(FFFF)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, LR3/b;->c()V

    .line 98
    .line 99
    .line 100
    :cond_2
    :goto_1
    return-void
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

.method public final e(F)V
    .locals 3

    .line 1
    iget v0, p0, LR3/b;->M:F

    .line 2
    .line 3
    iget v1, p0, LR3/b;->L:F

    .line 4
    .line 5
    sub-float/2addr v0, v1

    .line 6
    const/high16 v1, 0x3f800000    # 1.0f

    .line 7
    .line 8
    invoke-static {v1, v0}, Ljava/lang/Math;->max(FF)F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iget v2, p0, LR3/b;->L:F

    .line 13
    .line 14
    sub-float/2addr p1, v2

    .line 15
    div-float/2addr p1, v0

    .line 16
    invoke-static {v1, p1}, Ljava/lang/Math;->min(FF)F

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    iget v0, p0, LR3/b;->C:I

    .line 26
    .line 27
    iget v1, p0, LR3/b;->D:I

    .line 28
    .line 29
    sub-int/2addr v1, v0

    .line 30
    int-to-float v1, v1

    .line 31
    mul-float p1, p1, v1

    .line 32
    .line 33
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    add-int/2addr p1, v0

    .line 38
    iget v0, p0, LR3/b;->E:I

    .line 39
    .line 40
    if-eq p1, v0, :cond_1

    .line 41
    .line 42
    iput p1, p0, LR3/b;->E:I

    .line 43
    .line 44
    new-instance p1, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    iget v0, p0, LR3/b;->E:I

    .line 50
    .line 51
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, LR3/b;->F:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iput-object p1, p0, LR3/b;->G:Ljava/lang/String;

    .line 64
    .line 65
    iget-object v0, p0, LR3/b;->K:Landroid/widget/TextView;

    .line 66
    .line 67
    if-eqz v0, :cond_0

    .line 68
    .line 69
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 70
    .line 71
    .line 72
    :cond_0
    const/4 p1, 0x4

    .line 73
    invoke-virtual {p0, p1}, Landroid/view/View;->performHapticFeedback(I)Z

    .line 74
    .line 75
    .line 76
    iget-object p1, p0, LR3/b;->O:LR3/a;

    .line 77
    .line 78
    if-eqz p1, :cond_1

    .line 79
    .line 80
    iget v0, p0, LR3/b;->E:I

    .line 81
    .line 82
    const/4 v1, 0x1

    .line 83
    invoke-interface {p1, v0, v1}, LR3/a;->b(IZ)V

    .line 84
    .line 85
    .line 86
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 87
    .line 88
    .line 89
    return-void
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

.method public getValue()I
    .locals 1

    .line 1
    iget v0, p0, LR3/b;->E:I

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

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_2

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-gtz v0, :cond_0

    .line 12
    .line 13
    goto/16 :goto_0

    .line 14
    .line 15
    :cond_0
    iget v0, p0, LR3/b;->x:F

    .line 16
    .line 17
    const/high16 v1, 0x3f000000    # 0.5f

    .line 18
    .line 19
    mul-float v0, v0, v1

    .line 20
    .line 21
    iget-object v2, p0, LR3/b;->r:Landroid/graphics/RectF;

    .line 22
    .line 23
    iget-object v3, p0, LR3/b;->k:Landroid/graphics/Paint;

    .line 24
    .line 25
    invoke-virtual {p1, v2, v0, v0, v3}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 26
    .line 27
    .line 28
    invoke-direct {p0}, LR3/b;->getFraction()F

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    iget v4, p0, LR3/b;->L:F

    .line 33
    .line 34
    iget v5, p0, LR3/b;->M:F

    .line 35
    .line 36
    invoke-static {v5, v4, v3, v4}, Lw3/a0;->a(FFFF)F

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    iget-object v4, p0, LR3/b;->s:Landroid/graphics/RectF;

    .line 41
    .line 42
    iget v5, v2, Landroid/graphics/RectF;->left:F

    .line 43
    .line 44
    iget v6, v2, Landroid/graphics/RectF;->top:F

    .line 45
    .line 46
    const/high16 v7, 0x40000000    # 2.0f

    .line 47
    .line 48
    mul-float v7, v7, v0

    .line 49
    .line 50
    add-float/2addr v7, v5

    .line 51
    invoke-static {v7, v3}, Ljava/lang/Math;->max(FF)F

    .line 52
    .line 53
    .line 54
    move-result v7

    .line 55
    iget v2, v2, Landroid/graphics/RectF;->bottom:F

    .line 56
    .line 57
    invoke-virtual {v4, v5, v6, v7, v2}, Landroid/graphics/RectF;->set(FFFF)V

    .line 58
    .line 59
    .line 60
    iget-object v2, p0, LR3/b;->l:Landroid/graphics/Paint;

    .line 61
    .line 62
    invoke-virtual {p1, v4, v0, v0, v2}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 63
    .line 64
    .line 65
    iget-boolean v0, p0, LR3/b;->I:Z

    .line 66
    .line 67
    iget v2, p0, LR3/b;->y:F

    .line 68
    .line 69
    if-eqz v0, :cond_1

    .line 70
    .line 71
    const v0, 0x3f8b851f    # 1.09f

    .line 72
    .line 73
    .line 74
    mul-float v2, v2, v0

    .line 75
    .line 76
    :cond_1
    iget v0, p0, LR3/b;->N:F

    .line 77
    .line 78
    const v4, 0x3f99999a    # 1.2f

    .line 79
    .line 80
    .line 81
    iget v5, p0, LR3/b;->w:F

    .line 82
    .line 83
    mul-float v4, v4, v5

    .line 84
    .line 85
    add-float/2addr v4, v0

    .line 86
    const v0, 0x3f19999a    # 0.6f

    .line 87
    .line 88
    .line 89
    mul-float v5, v5, v0

    .line 90
    .line 91
    add-float/2addr v5, v2

    .line 92
    iget-object v0, p0, LR3/b;->n:Landroid/graphics/Paint;

    .line 93
    .line 94
    invoke-virtual {p1, v3, v4, v5, v0}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 95
    .line 96
    .line 97
    iget v0, p0, LR3/b;->N:F

    .line 98
    .line 99
    iget-object v4, p0, LR3/b;->m:Landroid/graphics/Paint;

    .line 100
    .line 101
    invoke-virtual {p1, v3, v0, v2, v4}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 102
    .line 103
    .line 104
    iget-boolean v0, p0, LR3/b;->J:Z

    .line 105
    .line 106
    if-eqz v0, :cond_2

    .line 107
    .line 108
    iget v0, p0, LR3/b;->A:F

    .line 109
    .line 110
    mul-float v0, v0, v1

    .line 111
    .line 112
    iget-object v1, p0, LR3/b;->t:Landroid/graphics/RectF;

    .line 113
    .line 114
    iget-object v2, p0, LR3/b;->o:Landroid/graphics/Paint;

    .line 115
    .line 116
    invoke-virtual {p1, v1, v0, v0, v2}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 117
    .line 118
    .line 119
    iget-object v2, p0, LR3/b;->p:Landroid/graphics/Paint;

    .line 120
    .line 121
    invoke-virtual {p1, v1, v0, v0, v2}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 122
    .line 123
    .line 124
    iget-object v0, p0, LR3/b;->G:Ljava/lang/String;

    .line 125
    .line 126
    invoke-virtual {v1}, Landroid/graphics/RectF;->centerX()F

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    invoke-virtual {v1}, Landroid/graphics/RectF;->centerY()F

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    iget v3, p0, LR3/b;->H:F

    .line 135
    .line 136
    add-float/2addr v1, v3

    .line 137
    iget-object v3, p0, LR3/b;->q:Landroid/graphics/Paint;

    .line 138
    .line 139
    invoke-virtual {p1, v0, v2, v1, v3}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 140
    .line 141
    .line 142
    :cond_2
    :goto_0
    return-void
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

.method public final onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, p2}, LR3/b;->d(II)V

    .line 5
    .line 6
    .line 7
    return-void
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
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v2, 0x1

    .line 14
    if-eqz v0, :cond_4

    .line 15
    .line 16
    if-eq v0, v2, :cond_3

    .line 17
    .line 18
    const/4 v3, 0x2

    .line 19
    if-eq v0, v3, :cond_1

    .line 20
    .line 21
    const/4 v3, 0x3

    .line 22
    if-eq v0, v3, :cond_3

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-boolean v0, p0, LR3/b;->I:Z

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    invoke-virtual {p0, p1}, LR3/b;->e(F)V

    .line 34
    .line 35
    .line 36
    return v2

    .line 37
    :cond_2
    :goto_0
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    return p1

    .line 42
    :cond_3
    iput-boolean v1, p0, LR3/b;->I:Z

    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 45
    .line 46
    .line 47
    invoke-super {p0}, Landroid/view/View;->performClick()Z

    .line 48
    .line 49
    .line 50
    return v2

    .line 51
    :cond_4
    iput-boolean v2, p0, LR3/b;->I:Z

    .line 52
    .line 53
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-eqz v0, :cond_5

    .line 58
    .line 59
    invoke-interface {v0, v2}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 60
    .line 61
    .line 62
    :cond_5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    invoke-virtual {p0, p1}, LR3/b;->e(F)V

    .line 67
    .line 68
    .line 69
    return v2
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

.method public setOnValueChangedListener(LR3/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR3/b;->O:LR3/a;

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

.method public setShowBadge(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LR3/b;->J:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, LR3/b;->J:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p0, p1, v0}, LR3/b;->d(II)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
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
