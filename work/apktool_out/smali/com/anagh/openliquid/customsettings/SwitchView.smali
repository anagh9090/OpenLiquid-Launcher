.class public Lcom/anagh/openliquid/customsettings/SwitchView;
.super Landroid/view/View;
.source "SourceFile"


# instance fields
.field public A:F

.field public B:F

.field public C:F

.field public D:F

.field public E:F

.field public F:F

.field public G:F

.field public H:F

.field public I:F

.field public J:F

.field public K:Z

.field public L:I

.field public M:I

.field public N:I

.field public O:I

.field public P:I

.field public final Q:F

.field public final R:F

.field public S:LH3/g;

.field public final k:Landroid/view/animation/AccelerateInterpolator;

.field public final l:Landroid/graphics/Paint;

.field public final m:Landroid/graphics/Path;

.field public final n:Landroid/graphics/Path;

.field public final o:Landroid/graphics/RectF;

.field public final p:F

.field public final q:F

.field public r:Z

.field public s:Z

.field public t:F

.field public u:F

.field public v:I

.field public w:I

.field public x:Z

.field public y:Landroid/view/View$OnClickListener;

.field public z:F


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 4

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/view/animation/AccelerateInterpolator;

    .line 5
    .line 6
    const/high16 v1, 0x40000000    # 2.0f

    .line 7
    .line 8
    invoke-direct {v0, v1}, Landroid/view/animation/AccelerateInterpolator;-><init>(F)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->k:Landroid/view/animation/AccelerateInterpolator;

    .line 12
    .line 13
    new-instance v0, Landroid/graphics/Paint;

    .line 14
    .line 15
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->l:Landroid/graphics/Paint;

    .line 19
    .line 20
    new-instance v0, Landroid/graphics/Path;

    .line 21
    .line 22
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->m:Landroid/graphics/Path;

    .line 26
    .line 27
    new-instance v0, Landroid/graphics/Path;

    .line 28
    .line 29
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->n:Landroid/graphics/Path;

    .line 33
    .line 34
    new-instance v0, Landroid/graphics/RectF;

    .line 35
    .line 36
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->o:Landroid/graphics/RectF;

    .line 40
    .line 41
    const v0, 0x3f28f5c3    # 0.66f

    .line 42
    .line 43
    .line 44
    iput v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->p:F

    .line 45
    .line 46
    const v1, 0x3da3d70a    # 0.08f

    .line 47
    .line 48
    .line 49
    iput v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->q:F

    .line 50
    .line 51
    const/4 v1, 0x0

    .line 52
    iput-boolean v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->x:Z

    .line 53
    .line 54
    const/4 v2, 0x0

    .line 55
    const/4 v3, 0x1

    .line 56
    invoke-virtual {p0, v3, v2}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 57
    .line 58
    .line 59
    sget-object v2, Lcom/anagh/openliquid/g;->F:[I

    .line 60
    .line 61
    invoke-virtual {p1, p2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    const/4 v2, 0x2

    .line 66
    invoke-virtual {p2, v2, v0}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    iput v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->p:F

    .line 71
    .line 72
    invoke-virtual {p2, v3, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    iput-boolean v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->r:Z

    .line 77
    .line 78
    invoke-virtual {p2, v1, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    iput-boolean v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->s:Z

    .line 83
    .line 84
    iget-boolean v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->r:Z

    .line 85
    .line 86
    if-eqz v0, :cond_0

    .line 87
    .line 88
    const/4 v0, 0x4

    .line 89
    goto :goto_0

    .line 90
    :cond_0
    const/4 v0, 0x1

    .line 91
    :goto_0
    iput v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->v:I

    .line 92
    .line 93
    iput v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->w:I

    .line 94
    .line 95
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    .line 99
    .line 100
    .line 101
    move-result p2

    .line 102
    if-nez p2, :cond_1

    .line 103
    .line 104
    invoke-static {p1}, Lcom/bumptech/glide/d;->F(Landroid/content/Context;)Z

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    if-eqz p1, :cond_1

    .line 109
    .line 110
    const/4 v1, 0x1

    .line 111
    :cond_1
    iput-boolean v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->K:Z

    .line 112
    .line 113
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 122
    .line 123
    const/high16 p2, 0x40200000    # 2.5f

    .line 124
    .line 125
    mul-float p2, p2, p1

    .line 126
    .line 127
    iput p2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->Q:F

    .line 128
    .line 129
    const p2, 0x3f99999a    # 1.2f

    .line 130
    .line 131
    .line 132
    mul-float p1, p1, p2

    .line 133
    .line 134
    iput p1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->R:F

    .line 135
    .line 136
    invoke-virtual {p0}, Lcom/anagh/openliquid/customsettings/SwitchView;->b()V

    .line 137
    .line 138
    .line 139
    return-void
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
.method public final a(I)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->r:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const/4 v2, 0x4

    .line 7
    if-ne p1, v2, :cond_0

    .line 8
    .line 9
    iput-boolean v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->r:Z

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    if-eqz v0, :cond_1

    .line 13
    .line 14
    if-ne p1, v1, :cond_1

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->r:Z

    .line 18
    .line 19
    :cond_1
    :goto_0
    iget v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->v:I

    .line 20
    .line 21
    iput v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->w:I

    .line 22
    .line 23
    iput p1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->v:I

    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/view/View;->postInvalidate()V

    .line 26
    .line 27
    .line 28
    return-void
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

.method public final b()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->K:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const v1, 0x7f0602df

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const v1, 0x7f0602e0

    .line 14
    .line 15
    .line 16
    :goto_0
    invoke-static {v0, v1}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iput v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->L:I

    .line 21
    .line 22
    iget-boolean v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->K:Z

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    const v1, 0x7f0602dd

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const v1, 0x7f0602de

    .line 31
    .line 32
    .line 33
    :goto_1
    invoke-static {v0, v1}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    iput v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->M:I

    .line 38
    .line 39
    iget-boolean v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->K:Z

    .line 40
    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    const v1, 0x7f0602db

    .line 44
    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    const v1, 0x7f0602dc

    .line 48
    .line 49
    .line 50
    :goto_2
    invoke-static {v0, v1}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    iput v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->N:I

    .line 55
    .line 56
    const v1, 0x7f0602d3

    .line 57
    .line 58
    .line 59
    invoke-static {v0, v1}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    iput v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->O:I

    .line 64
    .line 65
    const v1, 0x7f0602da

    .line 66
    .line 67
    .line 68
    invoke-static {v0, v1}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    iput v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->P:I

    .line 73
    .line 74
    return-void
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

.method public final c(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->S:LH3/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, LH3/g;->b(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    const/4 v1, 0x4

    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    const/4 p1, 0x4

    .line 13
    goto :goto_0

    .line 14
    :cond_1
    const/4 p1, 0x1

    .line 15
    :goto_0
    iget v2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->v:I

    .line 16
    .line 17
    if-ne p1, v2, :cond_2

    .line 18
    .line 19
    return-void

    .line 20
    :cond_2
    const/high16 v3, 0x3f800000    # 1.0f

    .line 21
    .line 22
    if-ne p1, v1, :cond_3

    .line 23
    .line 24
    if-eq v2, v0, :cond_4

    .line 25
    .line 26
    const/4 v4, 0x2

    .line 27
    if-eq v2, v4, :cond_4

    .line 28
    .line 29
    :cond_3
    if-ne p1, v0, :cond_5

    .line 30
    .line 31
    if-eq v2, v1, :cond_4

    .line 32
    .line 33
    const/4 v0, 0x3

    .line 34
    if-ne v2, v0, :cond_5

    .line 35
    .line 36
    :cond_4
    iput v3, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->t:F

    .line 37
    .line 38
    :cond_5
    iput v3, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->u:F

    .line 39
    .line 40
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/customsettings/SwitchView;->a(I)V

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

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 12

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->x:Z

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto/16 :goto_7

    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->l:Landroid/graphics/Paint;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 14
    .line 15
    .line 16
    iget v2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->v:I

    .line 17
    .line 18
    const/4 v3, 0x4

    .line 19
    const/4 v4, 0x3

    .line 20
    if-eq v2, v3, :cond_2

    .line 21
    .line 22
    if-ne v2, v4, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 v2, 0x0

    .line 26
    goto :goto_1

    .line 27
    :cond_2
    :goto_0
    const/4 v2, 0x1

    .line 28
    :goto_1
    iget v5, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->t:F

    .line 29
    .line 30
    iget v6, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->q:F

    .line 31
    .line 32
    sub-float v7, v5, v6

    .line 33
    .line 34
    const/4 v8, 0x0

    .line 35
    cmpl-float v7, v7, v8

    .line 36
    .line 37
    if-lez v7, :cond_3

    .line 38
    .line 39
    sub-float/2addr v5, v6

    .line 40
    goto :goto_2

    .line 41
    :cond_3
    const/4 v5, 0x0

    .line 42
    :goto_2
    iput v5, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->t:F

    .line 43
    .line 44
    iget v7, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->u:F

    .line 45
    .line 46
    sub-float v9, v7, v6

    .line 47
    .line 48
    cmpl-float v9, v9, v8

    .line 49
    .line 50
    if-lez v9, :cond_4

    .line 51
    .line 52
    sub-float/2addr v7, v6

    .line 53
    goto :goto_3

    .line 54
    :cond_4
    const/4 v7, 0x0

    .line 55
    :goto_3
    iput v7, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->u:F

    .line 56
    .line 57
    iget-object v6, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->k:Landroid/view/animation/AccelerateInterpolator;

    .line 58
    .line 59
    invoke-virtual {v6, v5}, Landroid/view/animation/AccelerateInterpolator;->getInterpolation(F)F

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    iget v7, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->u:F

    .line 64
    .line 65
    invoke-virtual {v6, v7}, Landroid/view/animation/AccelerateInterpolator;->getInterpolation(F)F

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    sget-object v7, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 70
    .line 71
    invoke-virtual {v0, v7}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 72
    .line 73
    .line 74
    iget-boolean v9, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->s:Z

    .line 75
    .line 76
    const/high16 v10, 0x3f800000    # 1.0f

    .line 77
    .line 78
    if-eqz v9, :cond_6

    .line 79
    .line 80
    if-eqz v2, :cond_5

    .line 81
    .line 82
    sub-float v5, v10, v5

    .line 83
    .line 84
    :cond_5
    iget v2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->M:I

    .line 85
    .line 86
    iget v9, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->L:I

    .line 87
    .line 88
    invoke-static {v2, v5, v9}, LH/a;->c(IFI)I

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 93
    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_6
    iget v2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->N:I

    .line 97
    .line 98
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 99
    .line 100
    .line 101
    :goto_4
    iget-object v2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->m:Landroid/graphics/Path;

    .line 102
    .line 103
    invoke-virtual {p1, v2, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 107
    .line 108
    .line 109
    iget v2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->v:I

    .line 110
    .line 111
    iget v5, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->w:I

    .line 112
    .line 113
    sub-int v5, v2, v5

    .line 114
    .line 115
    const/4 v9, -0x3

    .line 116
    const/4 v11, 0x2

    .line 117
    if-eq v5, v9, :cond_12

    .line 118
    .line 119
    const/4 v9, -0x2

    .line 120
    if-eq v5, v9, :cond_f

    .line 121
    .line 122
    const/4 v9, -0x1

    .line 123
    if-eq v5, v9, :cond_d

    .line 124
    .line 125
    if-eq v5, v1, :cond_b

    .line 126
    .line 127
    if-eq v5, v11, :cond_9

    .line 128
    .line 129
    if-eq v5, v4, :cond_8

    .line 130
    .line 131
    if-ne v2, v1, :cond_7

    .line 132
    .line 133
    iget v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->I:F

    .line 134
    .line 135
    goto :goto_6

    .line 136
    :cond_7
    if-ne v2, v3, :cond_11

    .line 137
    .line 138
    iget v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->F:F

    .line 139
    .line 140
    goto :goto_6

    .line 141
    :cond_8
    iget v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->F:F

    .line 142
    .line 143
    iget v2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->I:F

    .line 144
    .line 145
    :goto_5
    sub-float v2, v1, v2

    .line 146
    .line 147
    mul-float v2, v2, v6

    .line 148
    .line 149
    sub-float/2addr v1, v2

    .line 150
    goto :goto_6

    .line 151
    :cond_9
    if-ne v2, v3, :cond_a

    .line 152
    .line 153
    iget v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->F:F

    .line 154
    .line 155
    iget v2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->I:F

    .line 156
    .line 157
    goto :goto_5

    .line 158
    :cond_a
    if-ne v2, v4, :cond_11

    .line 159
    .line 160
    iget v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->G:F

    .line 161
    .line 162
    iget v2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->I:F

    .line 163
    .line 164
    goto :goto_5

    .line 165
    :cond_b
    if-ne v2, v11, :cond_c

    .line 166
    .line 167
    iget v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->I:F

    .line 168
    .line 169
    goto :goto_6

    .line 170
    :cond_c
    if-ne v2, v3, :cond_11

    .line 171
    .line 172
    iget v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->F:F

    .line 173
    .line 174
    iget v2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->G:F

    .line 175
    .line 176
    goto :goto_5

    .line 177
    :cond_d
    if-ne v2, v4, :cond_e

    .line 178
    .line 179
    iget v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->G:F

    .line 180
    .line 181
    iget v2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->F:F

    .line 182
    .line 183
    invoke-static {v2, v1, v6, v1}, Lw3/a0;->a(FFFF)F

    .line 184
    .line 185
    .line 186
    move-result v1

    .line 187
    goto :goto_6

    .line 188
    :cond_e
    if-ne v2, v1, :cond_11

    .line 189
    .line 190
    iget v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->I:F

    .line 191
    .line 192
    goto :goto_6

    .line 193
    :cond_f
    if-ne v2, v1, :cond_10

    .line 194
    .line 195
    iget v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->I:F

    .line 196
    .line 197
    iget v2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->G:F

    .line 198
    .line 199
    invoke-static {v2, v1, v6, v1}, Lw3/a0;->a(FFFF)F

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    goto :goto_6

    .line 204
    :cond_10
    if-ne v2, v11, :cond_11

    .line 205
    .line 206
    iget v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->H:F

    .line 207
    .line 208
    iget v2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->F:F

    .line 209
    .line 210
    invoke-static {v2, v1, v6, v1}, Lw3/a0;->a(FFFF)F

    .line 211
    .line 212
    .line 213
    move-result v1

    .line 214
    goto :goto_6

    .line 215
    :cond_11
    const/4 v1, 0x0

    .line 216
    goto :goto_6

    .line 217
    :cond_12
    iget v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->I:F

    .line 218
    .line 219
    iget v2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->F:F

    .line 220
    .line 221
    invoke-static {v2, v1, v6, v1}, Lw3/a0;->a(FFFF)F

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    :goto_6
    iget v2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->I:F

    .line 226
    .line 227
    sub-float/2addr v1, v2

    .line 228
    iget v2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->J:F

    .line 229
    .line 230
    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 231
    .line 232
    .line 233
    iget v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->v:I

    .line 234
    .line 235
    if-eq v1, v4, :cond_13

    .line 236
    .line 237
    if-ne v1, v11, :cond_14

    .line 238
    .line 239
    :cond_13
    sub-float v6, v10, v6

    .line 240
    .line 241
    :cond_14
    iget-object v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->n:Landroid/graphics/Path;

    .line 242
    .line 243
    invoke-virtual {v1}, Landroid/graphics/Path;->reset()V

    .line 244
    .line 245
    .line 246
    iget-object v2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->o:Landroid/graphics/RectF;

    .line 247
    .line 248
    iget v3, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->D:F

    .line 249
    .line 250
    iget v4, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->B:F

    .line 251
    .line 252
    const/high16 v5, 0x40000000    # 2.0f

    .line 253
    .line 254
    div-float/2addr v4, v5

    .line 255
    add-float/2addr v3, v4

    .line 256
    iput v3, v2, Landroid/graphics/RectF;->left:F

    .line 257
    .line 258
    iget v3, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->E:F

    .line 259
    .line 260
    sub-float/2addr v3, v4

    .line 261
    iput v3, v2, Landroid/graphics/RectF;->right:F

    .line 262
    .line 263
    const/high16 v3, 0x42b40000    # 90.0f

    .line 264
    .line 265
    const/high16 v4, 0x43340000    # 180.0f

    .line 266
    .line 267
    invoke-virtual {v1, v2, v3, v4}, Landroid/graphics/Path;->arcTo(Landroid/graphics/RectF;FF)V

    .line 268
    .line 269
    .line 270
    iget v3, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->D:F

    .line 271
    .line 272
    iget v9, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->A:F

    .line 273
    .line 274
    mul-float v6, v6, v9

    .line 275
    .line 276
    add-float/2addr v3, v6

    .line 277
    iget v9, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->B:F

    .line 278
    .line 279
    div-float/2addr v9, v5

    .line 280
    add-float/2addr v3, v9

    .line 281
    iput v3, v2, Landroid/graphics/RectF;->left:F

    .line 282
    .line 283
    iget v3, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->E:F

    .line 284
    .line 285
    add-float/2addr v6, v3

    .line 286
    sub-float/2addr v6, v9

    .line 287
    iput v6, v2, Landroid/graphics/RectF;->right:F

    .line 288
    .line 289
    const/high16 v3, 0x43870000    # 270.0f

    .line 290
    .line 291
    invoke-virtual {v1, v2, v3, v4}, Landroid/graphics/Path;->arcTo(Landroid/graphics/RectF;FF)V

    .line 292
    .line 293
    .line 294
    invoke-virtual {v1}, Landroid/graphics/Path;->close()V

    .line 295
    .line 296
    .line 297
    iget v2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->J:F

    .line 298
    .line 299
    neg-float v2, v2

    .line 300
    invoke-virtual {p1, v8, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 301
    .line 302
    .line 303
    iget v2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->C:F

    .line 304
    .line 305
    div-float v3, v2, v5

    .line 306
    .line 307
    div-float/2addr v2, v5

    .line 308
    const v4, 0x3f666666    # 0.9f

    .line 309
    .line 310
    .line 311
    invoke-virtual {p1, v4, v4, v3, v2}, Landroid/graphics/Canvas;->scale(FFFF)V

    .line 312
    .line 313
    .line 314
    invoke-virtual {v0, v7}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 315
    .line 316
    .line 317
    iget v2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->O:I

    .line 318
    .line 319
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 320
    .line 321
    .line 322
    iget v2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->R:F

    .line 323
    .line 324
    iget v3, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->P:I

    .line 325
    .line 326
    iget v4, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->Q:F

    .line 327
    .line 328
    invoke-virtual {v0, v4, v8, v2, v3}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {p1, v1, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v0}, Landroid/graphics/Paint;->clearShadowLayer()V

    .line 335
    .line 336
    .line 337
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 338
    .line 339
    .line 340
    invoke-virtual {v0}, Landroid/graphics/Paint;->reset()V

    .line 341
    .line 342
    .line 343
    iget p1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->t:F

    .line 344
    .line 345
    cmpl-float p1, p1, v8

    .line 346
    .line 347
    if-gtz p1, :cond_16

    .line 348
    .line 349
    iget p1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->u:F

    .line 350
    .line 351
    cmpl-float p1, p1, v8

    .line 352
    .line 353
    if-lez p1, :cond_15

    .line 354
    .line 355
    goto :goto_8

    .line 356
    :cond_15
    :goto_7
    return-void

    .line 357
    :cond_16
    :goto_8
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 358
    .line 359
    .line 360
    return-void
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
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
.end method

.method public final onMeasure(II)V
    .locals 5

    .line 1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/high16 v1, -0x80000000

    .line 10
    .line 11
    const/high16 v2, 0x40000000    # 2.0f

    .line 12
    .line 13
    if-ne p1, v2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    iget v3, v3, Landroid/util/DisplayMetrics;->density:F

    .line 25
    .line 26
    const/high16 v4, 0x42600000    # 56.0f

    .line 27
    .line 28
    mul-float v3, v3, v4

    .line 29
    .line 30
    const/high16 v4, 0x3f000000    # 0.5f

    .line 31
    .line 32
    add-float/2addr v3, v4

    .line 33
    float-to-int v3, v3

    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    add-int/2addr v4, v3

    .line 39
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    add-int/2addr v3, v4

    .line 44
    if-ne p1, v1, :cond_1

    .line 45
    .line 46
    invoke-static {v3, v0}, Ljava/lang/Math;->min(II)I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    move v0, v3

    .line 52
    :goto_0
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    if-ne p2, v2, :cond_2

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    int-to-float v2, v0

    .line 64
    iget v3, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->p:F

    .line 65
    .line 66
    mul-float v2, v2, v3

    .line 67
    .line 68
    float-to-int v2, v2

    .line 69
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    add-int/2addr v3, v2

    .line 74
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    add-int/2addr v2, v3

    .line 79
    if-ne p2, v1, :cond_3

    .line 80
    .line 81
    invoke-static {v2, p1}, Ljava/lang/Math;->min(II)I

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    goto :goto_1

    .line 86
    :cond_3
    move p1, v2

    .line 87
    :goto_1
    invoke-virtual {p0, v0, p1}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 88
    .line 89
    .line 90
    return-void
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

.method public final onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 1

    .line 1
    check-cast p1, LH3/h;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/AbsSavedState;->getSuperState()Landroid/os/Parcelable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-super {p0, v0}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 8
    .line 9
    .line 10
    iget-boolean p1, p1, LH3/h;->k:Z

    .line 11
    .line 12
    iput-boolean p1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->r:Z

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x4

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x1

    .line 19
    :goto_0
    iput p1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->v:I

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 22
    .line 23
    .line 24
    return-void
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

.method public final onSaveInstanceState()Landroid/os/Parcelable;
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->onSaveInstanceState()Landroid/os/Parcelable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LH3/h;

    .line 6
    .line 7
    invoke-direct {v1, v0}, Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcelable;)V

    .line 8
    .line 9
    .line 10
    iget-boolean v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->r:Z

    .line 11
    .line 12
    iput-boolean v0, v1, LH3/h;->k:Z

    .line 13
    .line 14
    return-object v1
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

.method public final onSizeChanged(IIII)V
    .locals 6

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 5
    .line 6
    .line 7
    move-result p3

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 9
    .line 10
    .line 11
    move-result p4

    .line 12
    add-int/2addr p4, p3

    .line 13
    if-le p1, p4, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 16
    .line 17
    .line 18
    move-result p3

    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 20
    .line 21
    .line 22
    move-result p4

    .line 23
    add-int/2addr p4, p3

    .line 24
    if-le p2, p4, :cond_0

    .line 25
    .line 26
    const/4 p3, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p3, 0x0

    .line 29
    :goto_0
    iput-boolean p3, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->x:Z

    .line 30
    .line 31
    if-eqz p3, :cond_2

    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 34
    .line 35
    .line 36
    move-result p3

    .line 37
    sub-int p3, p1, p3

    .line 38
    .line 39
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 40
    .line 41
    .line 42
    move-result p4

    .line 43
    sub-int/2addr p3, p4

    .line 44
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 45
    .line 46
    .line 47
    move-result p4

    .line 48
    sub-int/2addr p2, p4

    .line 49
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 50
    .line 51
    .line 52
    move-result p4

    .line 53
    sub-int/2addr p2, p4

    .line 54
    int-to-float p3, p3

    .line 55
    iget p4, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->p:F

    .line 56
    .line 57
    mul-float v0, p3, p4

    .line 58
    .line 59
    int-to-float p2, p2

    .line 60
    cmpg-float v1, v0, p2

    .line 61
    .line 62
    if-gez v1, :cond_1

    .line 63
    .line 64
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 65
    .line 66
    .line 67
    move-result p3

    .line 68
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 69
    .line 70
    .line 71
    move-result p4

    .line 72
    sub-int/2addr p1, p4

    .line 73
    sub-float/2addr p2, v0

    .line 74
    float-to-int p2, p2

    .line 75
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 76
    .line 77
    .line 78
    move-result p4

    .line 79
    div-int/lit8 p2, p2, 0x2

    .line 80
    .line 81
    add-int/2addr p4, p2

    .line 82
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    sub-int/2addr v0, v1

    .line 91
    sub-int/2addr v0, p2

    .line 92
    goto :goto_1

    .line 93
    :cond_1
    div-float/2addr p2, p4

    .line 94
    sub-float/2addr p3, p2

    .line 95
    float-to-int p1, p3

    .line 96
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 97
    .line 98
    .line 99
    move-result p2

    .line 100
    div-int/lit8 p1, p1, 0x2

    .line 101
    .line 102
    add-int p3, p2, p1

    .line 103
    .line 104
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 105
    .line 106
    .line 107
    move-result p2

    .line 108
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 109
    .line 110
    .line 111
    move-result p4

    .line 112
    sub-int/2addr p2, p4

    .line 113
    sub-int p1, p2, p1

    .line 114
    .line 115
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 116
    .line 117
    .line 118
    move-result p4

    .line 119
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 120
    .line 121
    .line 122
    move-result p2

    .line 123
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    sub-int v0, p2, v0

    .line 128
    .line 129
    :goto_1
    sub-int p2, v0, p4

    .line 130
    .line 131
    int-to-float p2, p2

    .line 132
    const v1, 0x3d8f5c29    # 0.07f

    .line 133
    .line 134
    .line 135
    mul-float p2, p2, v1

    .line 136
    .line 137
    float-to-int p2, p2

    .line 138
    int-to-float p2, p2

    .line 139
    iput p2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->J:F

    .line 140
    .line 141
    int-to-float p3, p3

    .line 142
    int-to-float p4, p4

    .line 143
    add-float/2addr p4, p2

    .line 144
    int-to-float p1, p1

    .line 145
    iput p1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->z:F

    .line 146
    .line 147
    int-to-float v0, v0

    .line 148
    sub-float/2addr v0, p2

    .line 149
    sub-float p2, v0, p4

    .line 150
    .line 151
    iput p3, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->D:F

    .line 152
    .line 153
    iput p2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->C:F

    .line 154
    .line 155
    add-float v1, p3, p2

    .line 156
    .line 157
    iput v1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->E:F

    .line 158
    .line 159
    const/high16 v2, 0x40000000    # 2.0f

    .line 160
    .line 161
    div-float v3, p2, v2

    .line 162
    .line 163
    const v4, 0x3f733333    # 0.95f

    .line 164
    .line 165
    .line 166
    mul-float v4, v4, v3

    .line 167
    .line 168
    const v5, 0x3e4ccccd    # 0.2f

    .line 169
    .line 170
    .line 171
    mul-float v5, v5, v4

    .line 172
    .line 173
    iput v5, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->A:F

    .line 174
    .line 175
    sub-float/2addr v3, v4

    .line 176
    mul-float v3, v3, v2

    .line 177
    .line 178
    iput v3, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->B:F

    .line 179
    .line 180
    sub-float/2addr p1, p2

    .line 181
    iput p1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->F:F

    .line 182
    .line 183
    sub-float/2addr p1, v5

    .line 184
    iput p1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->G:F

    .line 185
    .line 186
    iput p3, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->I:F

    .line 187
    .line 188
    add-float/2addr v5, p3

    .line 189
    iput v5, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->H:F

    .line 190
    .line 191
    iget-object p1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->m:Landroid/graphics/Path;

    .line 192
    .line 193
    invoke-virtual {p1}, Landroid/graphics/Path;->reset()V

    .line 194
    .line 195
    .line 196
    new-instance v3, Landroid/graphics/RectF;

    .line 197
    .line 198
    invoke-direct {v3}, Landroid/graphics/RectF;-><init>()V

    .line 199
    .line 200
    .line 201
    iput p4, v3, Landroid/graphics/RectF;->top:F

    .line 202
    .line 203
    iput v0, v3, Landroid/graphics/RectF;->bottom:F

    .line 204
    .line 205
    iput p3, v3, Landroid/graphics/RectF;->left:F

    .line 206
    .line 207
    iput v1, v3, Landroid/graphics/RectF;->right:F

    .line 208
    .line 209
    const/high16 p3, 0x42b40000    # 90.0f

    .line 210
    .line 211
    const/high16 v1, 0x43340000    # 180.0f

    .line 212
    .line 213
    invoke-virtual {p1, v3, p3, v1}, Landroid/graphics/Path;->arcTo(Landroid/graphics/RectF;FF)V

    .line 214
    .line 215
    .line 216
    iget p3, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->z:F

    .line 217
    .line 218
    sub-float p2, p3, p2

    .line 219
    .line 220
    iput p2, v3, Landroid/graphics/RectF;->left:F

    .line 221
    .line 222
    iput p3, v3, Landroid/graphics/RectF;->right:F

    .line 223
    .line 224
    const/high16 p2, 0x43870000    # 270.0f

    .line 225
    .line 226
    invoke-virtual {p1, v3, p2, v1}, Landroid/graphics/Path;->arcTo(Landroid/graphics/RectF;FF)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {p1}, Landroid/graphics/Path;->close()V

    .line 230
    .line 231
    .line 232
    iget-object p1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->o:Landroid/graphics/RectF;

    .line 233
    .line 234
    iget p2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->D:F

    .line 235
    .line 236
    iput p2, p1, Landroid/graphics/RectF;->left:F

    .line 237
    .line 238
    iget p2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->E:F

    .line 239
    .line 240
    iput p2, p1, Landroid/graphics/RectF;->right:F

    .line 241
    .line 242
    iget p2, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->B:F

    .line 243
    .line 244
    div-float/2addr p2, v2

    .line 245
    add-float/2addr p4, p2

    .line 246
    iput p4, p1, Landroid/graphics/RectF;->top:F

    .line 247
    .line 248
    sub-float/2addr v0, p2

    .line 249
    iput v0, p1, Landroid/graphics/RectF;->bottom:F

    .line 250
    .line 251
    :cond_2
    return-void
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
    iget-boolean v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->s:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->v:I

    .line 8
    .line 9
    const/4 v2, 0x4

    .line 10
    if-eq v0, v2, :cond_1

    .line 11
    .line 12
    if-ne v0, v1, :cond_6

    .line 13
    .line 14
    :cond_1
    iget v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->t:F

    .line 15
    .line 16
    iget v3, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->u:F

    .line 17
    .line 18
    mul-float v0, v0, v3

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    cmpl-float v0, v0, v3

    .line 22
    .line 23
    if-nez v0, :cond_6

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_5

    .line 30
    .line 31
    if-eq v0, v1, :cond_2

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_2
    iget v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->v:I

    .line 35
    .line 36
    iput v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->w:I

    .line 37
    .line 38
    const/high16 v3, 0x3f800000    # 1.0f

    .line 39
    .line 40
    iput v3, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->u:F

    .line 41
    .line 42
    if-ne v0, v1, :cond_3

    .line 43
    .line 44
    const/4 v0, 0x2

    .line 45
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/customsettings/SwitchView;->a(I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/customsettings/SwitchView;->c(Z)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_3
    if-ne v0, v2, :cond_4

    .line 53
    .line 54
    const/4 v0, 0x3

    .line 55
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/customsettings/SwitchView;->a(I)V

    .line 56
    .line 57
    .line 58
    const/4 v0, 0x0

    .line 59
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/customsettings/SwitchView;->c(Z)V

    .line 60
    .line 61
    .line 62
    :cond_4
    :goto_0
    iget-object v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->y:Landroid/view/View$OnClickListener;

    .line 63
    .line 64
    if-eqz v0, :cond_6

    .line 65
    .line 66
    invoke-interface {v0, p0}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_5
    return v1

    .line 71
    :cond_6
    :goto_1
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    return p1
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

.method public setChecked(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x4

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p1, 0x1

    .line 6
    :goto_0
    iget v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->v:I

    .line 7
    .line 8
    if-ne p1, v0, :cond_1

    .line 9
    .line 10
    return-void

    .line 11
    :cond_1
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/customsettings/SwitchView;->a(I)V

    .line 12
    .line 13
    .line 14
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

.method public setDarkMode(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->K:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->K:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/openliquid/customsettings/SwitchView;->b()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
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

.method public setEnable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->s:Z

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

.method public setOnClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->y:Landroid/view/View$OnClickListener;

    .line 5
    .line 6
    return-void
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

.method public setOnSwitchChangeListener(LH3/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/customsettings/SwitchView;->S:LH3/g;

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
