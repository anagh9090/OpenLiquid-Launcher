.class public final LA3/i;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final u:LA3/g;


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:[F

.field public e:[F

.field public f:[F

.field public g:[F

.field public h:[I

.field public i:[I

.field public j:[I

.field public k:Landroid/view/VelocityTracker;

.field public final l:F

.field public m:F

.field public final n:I

.field public final o:Landroid/widget/OverScroller;

.field public final p:LR0/f;

.field public q:Landroid/view/View;

.field public r:Z

.field public final s:LA3/f;

.field public final t:LA3/h;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LA3/g;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LA3/g;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LA3/i;->u:LA3/g;

    .line 8
    .line 9
    return-void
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

.method public constructor <init>(Landroid/content/Context;LA3/f;Landroid/view/animation/Interpolator;LR0/f;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, LA3/i;->c:I

    .line 6
    .line 7
    new-instance v0, LA3/h;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v0, v1, p0}, LA3/h;-><init>(ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, LA3/i;->t:LA3/h;

    .line 14
    .line 15
    iput-object p2, p0, LA3/i;->s:LA3/f;

    .line 16
    .line 17
    iput-object p4, p0, LA3/i;->p:LR0/f;

    .line 18
    .line 19
    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 24
    .line 25
    .line 26
    move-result-object p4

    .line 27
    invoke-virtual {p4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 28
    .line 29
    .line 30
    move-result-object p4

    .line 31
    iget p4, p4, Landroid/util/DisplayMetrics;->density:F

    .line 32
    .line 33
    const/high16 v0, 0x41a00000    # 20.0f

    .line 34
    .line 35
    mul-float p4, p4, v0

    .line 36
    .line 37
    const/high16 v0, 0x3f000000    # 0.5f

    .line 38
    .line 39
    add-float/2addr p4, v0

    .line 40
    float-to-int p4, p4

    .line 41
    iput p4, p0, LA3/i;->n:I

    .line 42
    .line 43
    invoke-virtual {p2}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    .line 44
    .line 45
    .line 46
    move-result p4

    .line 47
    iput p4, p0, LA3/i;->b:I

    .line 48
    .line 49
    invoke-virtual {p2}, Landroid/view/ViewConfiguration;->getScaledMaximumFlingVelocity()I

    .line 50
    .line 51
    .line 52
    move-result p4

    .line 53
    int-to-float p4, p4

    .line 54
    iput p4, p0, LA3/i;->l:F

    .line 55
    .line 56
    invoke-virtual {p2}, Landroid/view/ViewConfiguration;->getScaledMinimumFlingVelocity()I

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    int-to-float p2, p2

    .line 61
    iput p2, p0, LA3/i;->m:F

    .line 62
    .line 63
    new-instance p2, Landroid/widget/OverScroller;

    .line 64
    .line 65
    if-eqz p3, :cond_0

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    sget-object p3, LA3/i;->u:LA3/g;

    .line 69
    .line 70
    :goto_0
    invoke-direct {p2, p1, p3}, Landroid/widget/OverScroller;-><init>(Landroid/content/Context;Landroid/view/animation/Interpolator;)V

    .line 71
    .line 72
    .line 73
    iput-object p2, p0, LA3/i;->o:Landroid/widget/OverScroller;

    .line 74
    .line 75
    return-void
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


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    invoke-virtual {p0}, LA3/i;->b()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, LA3/i;->a:I

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LA3/i;->o:Landroid/widget/OverScroller;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/widget/OverScroller;->getCurrX()I

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/widget/OverScroller;->getCurrY()I

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/widget/OverScroller;->abortAnimation()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/widget/OverScroller;->getCurrX()I

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/widget/OverScroller;->getCurrY()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iget-object v1, p0, LA3/i;->q:Landroid/view/View;

    .line 28
    .line 29
    iget-object v2, p0, LA3/i;->p:LR0/f;

    .line 30
    .line 31
    invoke-virtual {v2, v0, v1}, LR0/f;->B(ILandroid/view/View;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    invoke-virtual {p0, v0}, LA3/i;->l(I)V

    .line 36
    .line 37
    .line 38
    return-void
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

.method public final b()V
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, LA3/i;->c:I

    .line 3
    .line 4
    iget-object v0, p0, LA3/i;->d:[F

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([FF)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LA3/i;->e:[F

    .line 14
    .line 15
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([FF)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LA3/i;->f:[F

    .line 19
    .line 20
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([FF)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LA3/i;->g:[F

    .line 24
    .line 25
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([FF)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, LA3/i;->h:[I

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([II)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, LA3/i;->i:[I

    .line 35
    .line 36
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([II)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, LA3/i;->j:[I

    .line 40
    .line 41
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([II)V

    .line 42
    .line 43
    .line 44
    :goto_0
    iget-object v0, p0, LA3/i;->k:Landroid/view/VelocityTracker;

    .line 45
    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    invoke-virtual {v0}, Landroid/view/VelocityTracker;->recycle()V

    .line 49
    .line 50
    .line 51
    const/4 v0, 0x0

    .line 52
    iput-object v0, p0, LA3/i;->k:Landroid/view/VelocityTracker;

    .line 53
    .line 54
    :cond_1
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

.method public final c(I)V
    .locals 2

    .line 1
    iget-object v0, p0, LA3/i;->d:[F

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    array-length v1, v0

    .line 6
    if-gt v1, p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    aput v1, v0, p1

    .line 11
    .line 12
    iget-object v0, p0, LA3/i;->e:[F

    .line 13
    .line 14
    aput v1, v0, p1

    .line 15
    .line 16
    iget-object v0, p0, LA3/i;->f:[F

    .line 17
    .line 18
    aput v1, v0, p1

    .line 19
    .line 20
    iget-object v0, p0, LA3/i;->g:[F

    .line 21
    .line 22
    aput v1, v0, p1

    .line 23
    .line 24
    iget-object v0, p0, LA3/i;->h:[I

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    aput v1, v0, p1

    .line 28
    .line 29
    iget-object v0, p0, LA3/i;->i:[I

    .line 30
    .line 31
    aput v1, v0, p1

    .line 32
    .line 33
    iget-object v0, p0, LA3/i;->j:[I

    .line 34
    .line 35
    aput v1, v0, p1

    .line 36
    .line 37
    :cond_1
    :goto_0
    return-void
    .line 38
    .line 39
.end method

.method public final d(III)I
    .locals 6

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return p1

    .line 5
    :cond_0
    iget-object v0, p0, LA3/i;->s:LA3/f;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    div-int/lit8 v1, v0, 0x2

    .line 12
    .line 13
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    int-to-float v2, v2

    .line 18
    int-to-float v0, v0

    .line 19
    div-float/2addr v2, v0

    .line 20
    const/high16 v0, 0x3f800000    # 1.0f

    .line 21
    .line 22
    invoke-static {v0, v2}, Ljava/lang/Math;->min(FF)F

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    int-to-float v1, v1

    .line 27
    const/high16 v3, 0x3f000000    # 0.5f

    .line 28
    .line 29
    sub-float/2addr v2, v3

    .line 30
    float-to-double v2, v2

    .line 31
    const-wide v4, 0x3fde28c7460698c7L    # 0.4712389167638204

    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    mul-double v2, v2, v4

    .line 37
    .line 38
    double-to-float v2, v2

    .line 39
    float-to-double v2, v2

    .line 40
    invoke-static {v2, v3}, Ljava/lang/Math;->sin(D)D

    .line 41
    .line 42
    .line 43
    move-result-wide v2

    .line 44
    double-to-float v2, v2

    .line 45
    mul-float v2, v2, v1

    .line 46
    .line 47
    add-float/2addr v2, v1

    .line 48
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    if-lez p2, :cond_1

    .line 53
    .line 54
    int-to-float p1, p2

    .line 55
    div-float/2addr v2, p1

    .line 56
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    const/high16 p2, 0x447a0000    # 1000.0f

    .line 61
    .line 62
    mul-float p1, p1, p2

    .line 63
    .line 64
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    mul-int/lit8 p1, p1, 0x4

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    int-to-float p1, p1

    .line 76
    int-to-float p2, p3

    .line 77
    div-float/2addr p1, p2

    .line 78
    add-float/2addr p1, v0

    .line 79
    const/high16 p2, 0x43800000    # 256.0f

    .line 80
    .line 81
    mul-float p1, p1, p2

    .line 82
    .line 83
    float-to-int p1, p1

    .line 84
    :goto_0
    const/16 p2, 0x258

    .line 85
    .line 86
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    return p1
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

.method public final e(F)V
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LA3/i;->r:Z

    .line 3
    .line 4
    iget-object v1, p0, LA3/i;->q:Landroid/view/View;

    .line 5
    .line 6
    iget-object v2, p0, LA3/i;->p:LR0/f;

    .line 7
    .line 8
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iget-object v2, v2, LR0/f;->l:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v2, LA3/f;

    .line 14
    .line 15
    iget-boolean v3, v2, LA3/f;->r:Z

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    neg-float p1, p1

    .line 20
    :cond_0
    const/4 v3, 0x0

    .line 21
    cmpl-float v4, p1, v3

    .line 22
    .line 23
    if-lez v4, :cond_1

    .line 24
    .line 25
    iget v5, v2, LA3/f;->D:F

    .line 26
    .line 27
    iget v6, v2, LA3/f;->F:F

    .line 28
    .line 29
    cmpg-float v5, v5, v6

    .line 30
    .line 31
    if-gtz v5, :cond_1

    .line 32
    .line 33
    invoke-virtual {v2, v6}, LA3/f;->e(F)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/high16 v5, 0x3f800000    # 1.0f

    .line 39
    .line 40
    if-lez v4, :cond_2

    .line 41
    .line 42
    iget v4, v2, LA3/f;->D:F

    .line 43
    .line 44
    iget v6, v2, LA3/f;->F:F

    .line 45
    .line 46
    cmpl-float v4, v4, v6

    .line 47
    .line 48
    if-lez v4, :cond_2

    .line 49
    .line 50
    invoke-virtual {v2, v5}, LA3/f;->e(F)I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    cmpg-float p1, p1, v3

    .line 56
    .line 57
    if-gez p1, :cond_3

    .line 58
    .line 59
    iget v4, v2, LA3/f;->D:F

    .line 60
    .line 61
    iget v6, v2, LA3/f;->F:F

    .line 62
    .line 63
    cmpl-float v4, v4, v6

    .line 64
    .line 65
    if-ltz v4, :cond_3

    .line 66
    .line 67
    invoke-virtual {v2, v6}, LA3/f;->e(F)I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    goto :goto_0

    .line 72
    :cond_3
    if-gez p1, :cond_4

    .line 73
    .line 74
    iget p1, v2, LA3/f;->D:F

    .line 75
    .line 76
    iget v4, v2, LA3/f;->F:F

    .line 77
    .line 78
    cmpg-float p1, p1, v4

    .line 79
    .line 80
    if-gez p1, :cond_4

    .line 81
    .line 82
    invoke-virtual {v2, v3}, LA3/f;->e(F)I

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    goto :goto_0

    .line 87
    :cond_4
    iget p1, v2, LA3/f;->D:F

    .line 88
    .line 89
    iget v4, v2, LA3/f;->F:F

    .line 90
    .line 91
    add-float v6, v4, v5

    .line 92
    .line 93
    const/high16 v7, 0x40000000    # 2.0f

    .line 94
    .line 95
    div-float/2addr v6, v7

    .line 96
    cmpl-float v6, p1, v6

    .line 97
    .line 98
    if-ltz v6, :cond_5

    .line 99
    .line 100
    invoke-virtual {v2, v5}, LA3/f;->e(F)I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    goto :goto_0

    .line 105
    :cond_5
    div-float v5, v4, v7

    .line 106
    .line 107
    cmpl-float p1, p1, v5

    .line 108
    .line 109
    if-ltz p1, :cond_6

    .line 110
    .line 111
    invoke-virtual {v2, v4}, LA3/f;->e(F)I

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    goto :goto_0

    .line 116
    :cond_6
    invoke-virtual {v2, v3}, LA3/f;->e(F)I

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    :goto_0
    iget-object v3, v2, LA3/f;->P:LA3/i;

    .line 121
    .line 122
    if-eqz v3, :cond_8

    .line 123
    .line 124
    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    iget-boolean v4, v3, LA3/i;->r:Z

    .line 129
    .line 130
    if-eqz v4, :cond_7

    .line 131
    .line 132
    iget-object v4, v3, LA3/i;->k:Landroid/view/VelocityTracker;

    .line 133
    .line 134
    iget v5, v3, LA3/i;->c:I

    .line 135
    .line 136
    invoke-virtual {v4, v5}, Landroid/view/VelocityTracker;->getXVelocity(I)F

    .line 137
    .line 138
    .line 139
    move-result v4

    .line 140
    float-to-int v4, v4

    .line 141
    iget-object v5, v3, LA3/i;->k:Landroid/view/VelocityTracker;

    .line 142
    .line 143
    iget v6, v3, LA3/i;->c:I

    .line 144
    .line 145
    invoke-virtual {v5, v6}, Landroid/view/VelocityTracker;->getYVelocity(I)F

    .line 146
    .line 147
    .line 148
    move-result v5

    .line 149
    float-to-int v5, v5

    .line 150
    invoke-virtual {v3, v1, p1, v4, v5}, LA3/i;->g(IIII)Z

    .line 151
    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 155
    .line 156
    const-string v0, "Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased"

    .line 157
    .line 158
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    throw p1

    .line 162
    :cond_8
    :goto_1
    invoke-virtual {v2}, Landroid/view/View;->invalidate()V

    .line 163
    .line 164
    .line 165
    const/4 p1, 0x0

    .line 166
    iput-boolean p1, p0, LA3/i;->r:Z

    .line 167
    .line 168
    iget v1, p0, LA3/i;->a:I

    .line 169
    .line 170
    if-ne v1, v0, :cond_9

    .line 171
    .line 172
    invoke-virtual {p0, p1}, LA3/i;->l(I)V

    .line 173
    .line 174
    .line 175
    :cond_9
    return-void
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

.method public final f(II)Landroid/view/View;
    .locals 4

    .line 1
    iget-object v0, p0, LA3/i;->s:LA3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    add-int/lit8 v1, v1, -0x1

    .line 8
    .line 9
    :goto_0
    if-ltz v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-lt p1, v3, :cond_0

    .line 20
    .line 21
    invoke-virtual {v2}, Landroid/view/View;->getRight()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-ge p1, v3, :cond_0

    .line 26
    .line 27
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-lt p2, v3, :cond_0

    .line 32
    .line 33
    invoke-virtual {v2}, Landroid/view/View;->getBottom()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-ge p2, v3, :cond_0

    .line 38
    .line 39
    return-object v2

    .line 40
    :cond_0
    add-int/lit8 v1, v1, -0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const/4 p1, 0x0

    .line 44
    return-object p1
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

.method public final g(IIII)Z
    .locals 11

    .line 1
    iget-object v0, p0, LA3/i;->q:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    iget-object v0, p0, LA3/i;->q:Landroid/view/View;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    sub-int v4, p1, v2

    .line 14
    .line 15
    sub-int v5, p2, v3

    .line 16
    .line 17
    iget-object v1, p0, LA3/i;->o:Landroid/widget/OverScroller;

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    if-nez v4, :cond_0

    .line 21
    .line 22
    if-nez v5, :cond_0

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/widget/OverScroller;->abortAnimation()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p1}, LA3/i;->l(I)V

    .line 28
    .line 29
    .line 30
    return p1

    .line 31
    :cond_0
    iget-object p2, p0, LA3/i;->q:Landroid/view/View;

    .line 32
    .line 33
    iget v0, p0, LA3/i;->m:F

    .line 34
    .line 35
    float-to-int v0, v0

    .line 36
    iget v6, p0, LA3/i;->l:F

    .line 37
    .line 38
    float-to-int v6, v6

    .line 39
    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    .line 40
    .line 41
    .line 42
    move-result v7

    .line 43
    if-ge v7, v0, :cond_1

    .line 44
    .line 45
    const/4 p3, 0x0

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    if-le v7, v6, :cond_3

    .line 48
    .line 49
    if-lez p3, :cond_2

    .line 50
    .line 51
    move p3, v6

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    neg-int p3, v6

    .line 54
    :cond_3
    :goto_0
    iget v0, p0, LA3/i;->m:F

    .line 55
    .line 56
    float-to-int v0, v0

    .line 57
    invoke-static {p4}, Ljava/lang/Math;->abs(I)I

    .line 58
    .line 59
    .line 60
    move-result v7

    .line 61
    if-ge v7, v0, :cond_4

    .line 62
    .line 63
    const/4 p4, 0x0

    .line 64
    goto :goto_1

    .line 65
    :cond_4
    if-le v7, v6, :cond_6

    .line 66
    .line 67
    if-lez p4, :cond_5

    .line 68
    .line 69
    move p4, v6

    .line 70
    goto :goto_1

    .line 71
    :cond_5
    neg-int p4, v6

    .line 72
    :cond_6
    :goto_1
    invoke-static {v4}, Ljava/lang/Math;->abs(I)I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    invoke-static {v5}, Ljava/lang/Math;->abs(I)I

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    .line 81
    .line 82
    .line 83
    move-result v7

    .line 84
    invoke-static {p4}, Ljava/lang/Math;->abs(I)I

    .line 85
    .line 86
    .line 87
    move-result v8

    .line 88
    add-int v9, v7, v8

    .line 89
    .line 90
    add-int v10, v0, v6

    .line 91
    .line 92
    if-eqz p3, :cond_7

    .line 93
    .line 94
    int-to-float v0, v7

    .line 95
    int-to-float v7, v9

    .line 96
    :goto_2
    div-float/2addr v0, v7

    .line 97
    goto :goto_3

    .line 98
    :cond_7
    int-to-float v0, v0

    .line 99
    int-to-float v7, v10

    .line 100
    goto :goto_2

    .line 101
    :goto_3
    if-eqz p4, :cond_8

    .line 102
    .line 103
    int-to-float v6, v8

    .line 104
    int-to-float v7, v9

    .line 105
    :goto_4
    div-float/2addr v6, v7

    .line 106
    goto :goto_5

    .line 107
    :cond_8
    int-to-float v6, v6

    .line 108
    int-to-float v7, v10

    .line 109
    goto :goto_4

    .line 110
    :goto_5
    iget-object v7, p0, LA3/i;->p:LR0/f;

    .line 111
    .line 112
    invoke-virtual {p0, v4, p3, p1}, LA3/i;->d(III)I

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    iget-object p2, v7, LR0/f;->l:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast p2, LA3/f;

    .line 122
    .line 123
    iget p2, p2, LA3/f;->E:I

    .line 124
    .line 125
    invoke-virtual {p0, v5, p4, p2}, LA3/i;->d(III)I

    .line 126
    .line 127
    .line 128
    move-result p2

    .line 129
    int-to-float p1, p1

    .line 130
    mul-float p1, p1, v0

    .line 131
    .line 132
    int-to-float p2, p2

    .line 133
    mul-float p2, p2, v6

    .line 134
    .line 135
    add-float/2addr p2, p1

    .line 136
    float-to-int v6, p2

    .line 137
    invoke-virtual/range {v1 .. v6}, Landroid/widget/OverScroller;->startScroll(IIIII)V

    .line 138
    .line 139
    .line 140
    const/4 p1, 0x2

    .line 141
    invoke-virtual {p0, p1}, LA3/i;->l(I)V

    .line 142
    .line 143
    .line 144
    const/4 p1, 0x1

    .line 145
    return p1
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

.method public final h(Landroid/view/MotionEvent;)V
    .locals 9

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, LA3/i;->b()V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v2, p0, LA3/i;->k:Landroid/view/VelocityTracker;

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    iput-object v2, p0, LA3/i;->k:Landroid/view/VelocityTracker;

    .line 23
    .line 24
    :cond_1
    iget-object v2, p0, LA3/i;->k:Landroid/view/VelocityTracker;

    .line 25
    .line 26
    invoke-virtual {v2, p1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 27
    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    if-eqz v0, :cond_1c

    .line 31
    .line 32
    const/4 v3, 0x1

    .line 33
    if-eq v0, v3, :cond_1a

    .line 34
    .line 35
    const/4 v4, 0x2

    .line 36
    const/4 v5, 0x0

    .line 37
    if-eq v0, v4, :cond_e

    .line 38
    .line 39
    const/4 v4, 0x3

    .line 40
    if-eq v0, v4, :cond_c

    .line 41
    .line 42
    const/4 v4, 0x5

    .line 43
    if-eq v0, v4, :cond_7

    .line 44
    .line 45
    const/4 v4, 0x6

    .line 46
    if-eq v0, v4, :cond_2

    .line 47
    .line 48
    goto/16 :goto_4

    .line 49
    .line 50
    :cond_2
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    iget v1, p0, LA3/i;->a:I

    .line 55
    .line 56
    if-ne v1, v3, :cond_6

    .line 57
    .line 58
    iget v1, p0, LA3/i;->c:I

    .line 59
    .line 60
    if-ne v0, v1, :cond_6

    .line 61
    .line 62
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    :goto_0
    const/4 v3, -0x1

    .line 67
    if-ge v2, v1, :cond_5

    .line 68
    .line 69
    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    iget v5, p0, LA3/i;->c:I

    .line 74
    .line 75
    if-ne v4, v5, :cond_3

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getX(I)F

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getY(I)F

    .line 83
    .line 84
    .line 85
    move-result v6

    .line 86
    float-to-int v5, v5

    .line 87
    float-to-int v6, v6

    .line 88
    invoke-virtual {p0, v5, v6}, LA3/i;->f(II)Landroid/view/View;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    iget-object v6, p0, LA3/i;->q:Landroid/view/View;

    .line 93
    .line 94
    if-ne v5, v6, :cond_4

    .line 95
    .line 96
    invoke-virtual {p0, v4, v6}, LA3/i;->m(ILandroid/view/View;)Z

    .line 97
    .line 98
    .line 99
    move-result v4

    .line 100
    if-eqz v4, :cond_4

    .line 101
    .line 102
    iget p1, p0, LA3/i;->c:I

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_4
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_5
    const/4 p1, -0x1

    .line 109
    :goto_2
    if-ne p1, v3, :cond_6

    .line 110
    .line 111
    invoke-virtual {p0}, LA3/i;->i()V

    .line 112
    .line 113
    .line 114
    :cond_6
    invoke-virtual {p0, v0}, LA3/i;->c(I)V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :cond_7
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getX(I)F

    .line 123
    .line 124
    .line 125
    move-result v4

    .line 126
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getY(I)F

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    invoke-virtual {p0, v0, v4, p1}, LA3/i;->j(IFF)V

    .line 131
    .line 132
    .line 133
    iget v1, p0, LA3/i;->a:I

    .line 134
    .line 135
    if-nez v1, :cond_8

    .line 136
    .line 137
    float-to-int v1, v4

    .line 138
    float-to-int p1, p1

    .line 139
    invoke-virtual {p0, v1, p1}, LA3/i;->f(II)Landroid/view/View;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-virtual {p0, v0, p1}, LA3/i;->m(ILandroid/view/View;)Z

    .line 144
    .line 145
    .line 146
    iget-object p1, p0, LA3/i;->h:[I

    .line 147
    .line 148
    aget p1, p1, v0

    .line 149
    .line 150
    return-void

    .line 151
    :cond_8
    float-to-int v1, v4

    .line 152
    float-to-int p1, p1

    .line 153
    iget-object v4, p0, LA3/i;->q:Landroid/view/View;

    .line 154
    .line 155
    if-nez v4, :cond_9

    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_9
    invoke-virtual {v4}, Landroid/view/View;->getLeft()I

    .line 159
    .line 160
    .line 161
    move-result v5

    .line 162
    if-lt v1, v5, :cond_a

    .line 163
    .line 164
    invoke-virtual {v4}, Landroid/view/View;->getRight()I

    .line 165
    .line 166
    .line 167
    move-result v5

    .line 168
    if-ge v1, v5, :cond_a

    .line 169
    .line 170
    invoke-virtual {v4}, Landroid/view/View;->getTop()I

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    if-lt p1, v1, :cond_a

    .line 175
    .line 176
    invoke-virtual {v4}, Landroid/view/View;->getBottom()I

    .line 177
    .line 178
    .line 179
    move-result v1

    .line 180
    if-ge p1, v1, :cond_a

    .line 181
    .line 182
    const/4 v2, 0x1

    .line 183
    :cond_a
    :goto_3
    if-eqz v2, :cond_b

    .line 184
    .line 185
    iget-object p1, p0, LA3/i;->q:Landroid/view/View;

    .line 186
    .line 187
    invoke-virtual {p0, v0, p1}, LA3/i;->m(ILandroid/view/View;)Z

    .line 188
    .line 189
    .line 190
    :cond_b
    :goto_4
    return-void

    .line 191
    :cond_c
    iget p1, p0, LA3/i;->a:I

    .line 192
    .line 193
    if-ne p1, v3, :cond_d

    .line 194
    .line 195
    invoke-virtual {p0, v5}, LA3/i;->e(F)V

    .line 196
    .line 197
    .line 198
    :cond_d
    invoke-virtual {p0}, LA3/i;->b()V

    .line 199
    .line 200
    .line 201
    return-void

    .line 202
    :cond_e
    iget v0, p0, LA3/i;->a:I

    .line 203
    .line 204
    iget-object v1, p0, LA3/i;->p:LR0/f;

    .line 205
    .line 206
    if-ne v0, v3, :cond_14

    .line 207
    .line 208
    iget v0, p0, LA3/i;->c:I

    .line 209
    .line 210
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getX(I)F

    .line 215
    .line 216
    .line 217
    move-result v3

    .line 218
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getY(I)F

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    iget-object v4, p0, LA3/i;->f:[F

    .line 223
    .line 224
    iget v6, p0, LA3/i;->c:I

    .line 225
    .line 226
    aget v4, v4, v6

    .line 227
    .line 228
    sub-float/2addr v3, v4

    .line 229
    float-to-int v3, v3

    .line 230
    iget-object v4, p0, LA3/i;->g:[F

    .line 231
    .line 232
    aget v4, v4, v6

    .line 233
    .line 234
    sub-float/2addr v0, v4

    .line 235
    float-to-int v0, v0

    .line 236
    iget-object v4, p0, LA3/i;->q:Landroid/view/View;

    .line 237
    .line 238
    invoke-virtual {v4}, Landroid/view/View;->getLeft()I

    .line 239
    .line 240
    .line 241
    iget-object v4, p0, LA3/i;->q:Landroid/view/View;

    .line 242
    .line 243
    invoke-virtual {v4}, Landroid/view/View;->getTop()I

    .line 244
    .line 245
    .line 246
    move-result v4

    .line 247
    add-int/2addr v4, v0

    .line 248
    iget-object v6, p0, LA3/i;->q:Landroid/view/View;

    .line 249
    .line 250
    invoke-virtual {v6}, Landroid/view/View;->getLeft()I

    .line 251
    .line 252
    .line 253
    move-result v6

    .line 254
    iget-object v7, p0, LA3/i;->q:Landroid/view/View;

    .line 255
    .line 256
    invoke-virtual {v7}, Landroid/view/View;->getTop()I

    .line 257
    .line 258
    .line 259
    move-result v7

    .line 260
    if-eqz v3, :cond_f

    .line 261
    .line 262
    iget-object v8, p0, LA3/i;->q:Landroid/view/View;

    .line 263
    .line 264
    sub-int/2addr v2, v6

    .line 265
    invoke-virtual {v8, v2}, Landroid/view/View;->offsetLeftAndRight(I)V

    .line 266
    .line 267
    .line 268
    :cond_f
    if-eqz v0, :cond_11

    .line 269
    .line 270
    iget-object v2, p0, LA3/i;->q:Landroid/view/View;

    .line 271
    .line 272
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    iget-object v2, v1, LR0/f;->l:Ljava/lang/Object;

    .line 276
    .line 277
    check-cast v2, LA3/f;

    .line 278
    .line 279
    invoke-virtual {v2, v5}, LA3/f;->e(F)I

    .line 280
    .line 281
    .line 282
    move-result v5

    .line 283
    const/high16 v6, 0x3f800000    # 1.0f

    .line 284
    .line 285
    invoke-virtual {v2, v6}, LA3/f;->e(F)I

    .line 286
    .line 287
    .line 288
    move-result v6

    .line 289
    iget-boolean v2, v2, LA3/f;->r:Z

    .line 290
    .line 291
    if-eqz v2, :cond_10

    .line 292
    .line 293
    invoke-static {v4, v6}, Ljava/lang/Math;->max(II)I

    .line 294
    .line 295
    .line 296
    move-result v2

    .line 297
    invoke-static {v2, v5}, Ljava/lang/Math;->min(II)I

    .line 298
    .line 299
    .line 300
    move-result v2

    .line 301
    :goto_5
    move v4, v2

    .line 302
    goto :goto_6

    .line 303
    :cond_10
    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    .line 304
    .line 305
    .line 306
    move-result v2

    .line 307
    invoke-static {v2, v6}, Ljava/lang/Math;->min(II)I

    .line 308
    .line 309
    .line 310
    move-result v2

    .line 311
    goto :goto_5

    .line 312
    :goto_6
    iget-object v2, p0, LA3/i;->q:Landroid/view/View;

    .line 313
    .line 314
    sub-int v5, v4, v7

    .line 315
    .line 316
    invoke-virtual {v2, v5}, Landroid/view/View;->offsetTopAndBottom(I)V

    .line 317
    .line 318
    .line 319
    :cond_11
    if-nez v3, :cond_12

    .line 320
    .line 321
    if-eqz v0, :cond_13

    .line 322
    .line 323
    :cond_12
    iget-object v0, p0, LA3/i;->q:Landroid/view/View;

    .line 324
    .line 325
    invoke-virtual {v1, v4, v0}, LR0/f;->B(ILandroid/view/View;)V

    .line 326
    .line 327
    .line 328
    :cond_13
    invoke-virtual {p0, p1}, LA3/i;->k(Landroid/view/MotionEvent;)V

    .line 329
    .line 330
    .line 331
    return-void

    .line 332
    :cond_14
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 333
    .line 334
    .line 335
    move-result v0

    .line 336
    const/4 v4, 0x0

    .line 337
    :goto_7
    if-ge v4, v0, :cond_19

    .line 338
    .line 339
    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 340
    .line 341
    .line 342
    move-result v5

    .line 343
    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->getX(I)F

    .line 344
    .line 345
    .line 346
    move-result v6

    .line 347
    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->getY(I)F

    .line 348
    .line 349
    .line 350
    move-result v7

    .line 351
    iget-object v8, p0, LA3/i;->d:[F

    .line 352
    .line 353
    aget v8, v8, v5

    .line 354
    .line 355
    sub-float/2addr v6, v8

    .line 356
    iget-object v8, p0, LA3/i;->e:[F

    .line 357
    .line 358
    aget v8, v8, v5

    .line 359
    .line 360
    sub-float/2addr v7, v8

    .line 361
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 362
    .line 363
    .line 364
    invoke-static {v7}, Ljava/lang/Math;->abs(F)F

    .line 365
    .line 366
    .line 367
    iget-object v8, p0, LA3/i;->h:[I

    .line 368
    .line 369
    aget v8, v8, v5

    .line 370
    .line 371
    invoke-static {v7}, Ljava/lang/Math;->abs(F)F

    .line 372
    .line 373
    .line 374
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 375
    .line 376
    .line 377
    iget-object v8, p0, LA3/i;->h:[I

    .line 378
    .line 379
    aget v8, v8, v5

    .line 380
    .line 381
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 382
    .line 383
    .line 384
    invoke-static {v7}, Ljava/lang/Math;->abs(F)F

    .line 385
    .line 386
    .line 387
    iget-object v8, p0, LA3/i;->h:[I

    .line 388
    .line 389
    aget v8, v8, v5

    .line 390
    .line 391
    invoke-static {v7}, Ljava/lang/Math;->abs(F)F

    .line 392
    .line 393
    .line 394
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 395
    .line 396
    .line 397
    iget-object v6, p0, LA3/i;->h:[I

    .line 398
    .line 399
    aget v6, v6, v5

    .line 400
    .line 401
    iget v6, p0, LA3/i;->a:I

    .line 402
    .line 403
    if-ne v6, v3, :cond_15

    .line 404
    .line 405
    goto :goto_a

    .line 406
    :cond_15
    iget-object v6, p0, LA3/i;->d:[F

    .line 407
    .line 408
    aget v6, v6, v5

    .line 409
    .line 410
    float-to-int v6, v6

    .line 411
    iget-object v8, p0, LA3/i;->e:[F

    .line 412
    .line 413
    aget v8, v8, v5

    .line 414
    .line 415
    float-to-int v8, v8

    .line 416
    invoke-virtual {p0, v6, v8}, LA3/i;->f(II)Landroid/view/View;

    .line 417
    .line 418
    .line 419
    move-result-object v6

    .line 420
    if-nez v6, :cond_16

    .line 421
    .line 422
    goto :goto_8

    .line 423
    :cond_16
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    iget-object v8, v1, LR0/f;->l:Ljava/lang/Object;

    .line 427
    .line 428
    check-cast v8, LA3/f;

    .line 429
    .line 430
    iget v8, v8, LA3/f;->E:I

    .line 431
    .line 432
    if-lez v8, :cond_17

    .line 433
    .line 434
    invoke-static {v7}, Ljava/lang/Math;->abs(F)F

    .line 435
    .line 436
    .line 437
    move-result v7

    .line 438
    iget v8, p0, LA3/i;->b:I

    .line 439
    .line 440
    int-to-float v8, v8

    .line 441
    cmpl-float v7, v7, v8

    .line 442
    .line 443
    if-lez v7, :cond_17

    .line 444
    .line 445
    const/4 v7, 0x1

    .line 446
    goto :goto_9

    .line 447
    :cond_17
    :goto_8
    const/4 v7, 0x0

    .line 448
    :goto_9
    if-eqz v7, :cond_18

    .line 449
    .line 450
    invoke-virtual {p0, v5, v6}, LA3/i;->m(ILandroid/view/View;)Z

    .line 451
    .line 452
    .line 453
    move-result v5

    .line 454
    if-eqz v5, :cond_18

    .line 455
    .line 456
    goto :goto_a

    .line 457
    :cond_18
    add-int/lit8 v4, v4, 0x1

    .line 458
    .line 459
    goto :goto_7

    .line 460
    :cond_19
    :goto_a
    invoke-virtual {p0, p1}, LA3/i;->k(Landroid/view/MotionEvent;)V

    .line 461
    .line 462
    .line 463
    return-void

    .line 464
    :cond_1a
    iget p1, p0, LA3/i;->a:I

    .line 465
    .line 466
    if-ne p1, v3, :cond_1b

    .line 467
    .line 468
    invoke-virtual {p0}, LA3/i;->i()V

    .line 469
    .line 470
    .line 471
    :cond_1b
    invoke-virtual {p0}, LA3/i;->b()V

    .line 472
    .line 473
    .line 474
    return-void

    .line 475
    :cond_1c
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 476
    .line 477
    .line 478
    move-result v0

    .line 479
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 480
    .line 481
    .line 482
    move-result v1

    .line 483
    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 484
    .line 485
    .line 486
    move-result p1

    .line 487
    float-to-int v2, v0

    .line 488
    float-to-int v3, v1

    .line 489
    invoke-virtual {p0, v2, v3}, LA3/i;->f(II)Landroid/view/View;

    .line 490
    .line 491
    .line 492
    move-result-object v2

    .line 493
    invoke-virtual {p0, p1, v0, v1}, LA3/i;->j(IFF)V

    .line 494
    .line 495
    .line 496
    invoke-virtual {p0, p1, v2}, LA3/i;->m(ILandroid/view/View;)Z

    .line 497
    .line 498
    .line 499
    iget-object v0, p0, LA3/i;->h:[I

    .line 500
    .line 501
    aget p1, v0, p1

    .line 502
    .line 503
    return-void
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

.method public final i()V
    .locals 5

    .line 1
    iget-object v0, p0, LA3/i;->k:Landroid/view/VelocityTracker;

    .line 2
    .line 3
    iget v1, p0, LA3/i;->l:F

    .line 4
    .line 5
    const/16 v2, 0x3e8

    .line 6
    .line 7
    invoke-virtual {v0, v2, v1}, Landroid/view/VelocityTracker;->computeCurrentVelocity(IF)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LA3/i;->k:Landroid/view/VelocityTracker;

    .line 11
    .line 12
    iget v2, p0, LA3/i;->c:I

    .line 13
    .line 14
    invoke-virtual {v0, v2}, Landroid/view/VelocityTracker;->getXVelocity(I)F

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LA3/i;->k:Landroid/view/VelocityTracker;

    .line 22
    .line 23
    iget v2, p0, LA3/i;->c:I

    .line 24
    .line 25
    invoke-virtual {v0, v2}, Landroid/view/VelocityTracker;->getYVelocity(I)F

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iget v2, p0, LA3/i;->m:F

    .line 30
    .line 31
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    const/4 v4, 0x0

    .line 36
    cmpg-float v2, v3, v2

    .line 37
    .line 38
    if-gez v2, :cond_0

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    cmpl-float v2, v3, v1

    .line 43
    .line 44
    if-lez v2, :cond_2

    .line 45
    .line 46
    cmpl-float v0, v0, v4

    .line 47
    .line 48
    if-lez v0, :cond_1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    neg-float v1, v1

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    move v1, v0

    .line 54
    :goto_0
    invoke-virtual {p0, v1}, LA3/i;->e(F)V

    .line 55
    .line 56
    .line 57
    return-void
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

.method public final j(IFF)V
    .locals 10

    .line 1
    iget-object v0, p0, LA3/i;->d:[F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    array-length v2, v0

    .line 7
    if-gt v2, p1, :cond_2

    .line 8
    .line 9
    :cond_0
    add-int/lit8 v2, p1, 0x1

    .line 10
    .line 11
    new-array v3, v2, [F

    .line 12
    .line 13
    new-array v4, v2, [F

    .line 14
    .line 15
    new-array v5, v2, [F

    .line 16
    .line 17
    new-array v6, v2, [F

    .line 18
    .line 19
    new-array v7, v2, [I

    .line 20
    .line 21
    new-array v8, v2, [I

    .line 22
    .line 23
    new-array v2, v2, [I

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    array-length v9, v0

    .line 28
    invoke-static {v0, v1, v3, v1, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, LA3/i;->e:[F

    .line 32
    .line 33
    array-length v9, v0

    .line 34
    invoke-static {v0, v1, v4, v1, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, LA3/i;->f:[F

    .line 38
    .line 39
    array-length v9, v0

    .line 40
    invoke-static {v0, v1, v5, v1, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, LA3/i;->g:[F

    .line 44
    .line 45
    array-length v9, v0

    .line 46
    invoke-static {v0, v1, v6, v1, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, LA3/i;->h:[I

    .line 50
    .line 51
    array-length v9, v0

    .line 52
    invoke-static {v0, v1, v7, v1, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, LA3/i;->i:[I

    .line 56
    .line 57
    array-length v9, v0

    .line 58
    invoke-static {v0, v1, v8, v1, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, LA3/i;->j:[I

    .line 62
    .line 63
    array-length v9, v0

    .line 64
    invoke-static {v0, v1, v2, v1, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 65
    .line 66
    .line 67
    :cond_1
    iput-object v3, p0, LA3/i;->d:[F

    .line 68
    .line 69
    iput-object v4, p0, LA3/i;->e:[F

    .line 70
    .line 71
    iput-object v5, p0, LA3/i;->f:[F

    .line 72
    .line 73
    iput-object v6, p0, LA3/i;->g:[F

    .line 74
    .line 75
    iput-object v7, p0, LA3/i;->h:[I

    .line 76
    .line 77
    iput-object v8, p0, LA3/i;->i:[I

    .line 78
    .line 79
    iput-object v2, p0, LA3/i;->j:[I

    .line 80
    .line 81
    :cond_2
    iget-object v0, p0, LA3/i;->d:[F

    .line 82
    .line 83
    iget-object v2, p0, LA3/i;->f:[F

    .line 84
    .line 85
    aput p2, v2, p1

    .line 86
    .line 87
    aput p2, v0, p1

    .line 88
    .line 89
    iget-object v0, p0, LA3/i;->e:[F

    .line 90
    .line 91
    iget-object v2, p0, LA3/i;->g:[F

    .line 92
    .line 93
    aput p3, v2, p1

    .line 94
    .line 95
    aput p3, v0, p1

    .line 96
    .line 97
    iget-object v0, p0, LA3/i;->h:[I

    .line 98
    .line 99
    float-to-int p2, p2

    .line 100
    float-to-int p3, p3

    .line 101
    iget-object v2, p0, LA3/i;->s:LA3/f;

    .line 102
    .line 103
    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    iget v4, p0, LA3/i;->n:I

    .line 108
    .line 109
    add-int/2addr v3, v4

    .line 110
    if-ge p2, v3, :cond_3

    .line 111
    .line 112
    const/4 v1, 0x1

    .line 113
    :cond_3
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    add-int/2addr v3, v4

    .line 118
    if-ge p3, v3, :cond_4

    .line 119
    .line 120
    or-int/lit8 v1, v1, 0x4

    .line 121
    .line 122
    :cond_4
    invoke-virtual {v2}, Landroid/view/View;->getRight()I

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    sub-int/2addr v3, v4

    .line 127
    if-le p2, v3, :cond_5

    .line 128
    .line 129
    or-int/lit8 v1, v1, 0x2

    .line 130
    .line 131
    :cond_5
    invoke-virtual {v2}, Landroid/view/View;->getBottom()I

    .line 132
    .line 133
    .line 134
    move-result p2

    .line 135
    sub-int/2addr p2, v4

    .line 136
    if-le p3, p2, :cond_6

    .line 137
    .line 138
    or-int/lit8 v1, v1, 0x8

    .line 139
    .line 140
    :cond_6
    aput v1, v0, p1

    .line 141
    .line 142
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
.end method

.method public final k(Landroid/view/MotionEvent;)V
    .locals 8

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getX(I)F

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getY(I)F

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    iget-object v5, p0, LA3/i;->f:[F

    .line 21
    .line 22
    if-eqz v5, :cond_0

    .line 23
    .line 24
    iget-object v6, p0, LA3/i;->g:[F

    .line 25
    .line 26
    if-eqz v6, :cond_0

    .line 27
    .line 28
    array-length v7, v5

    .line 29
    if-le v7, v2, :cond_0

    .line 30
    .line 31
    array-length v7, v6

    .line 32
    if-le v7, v2, :cond_0

    .line 33
    .line 34
    aput v3, v5, v2

    .line 35
    .line 36
    aput v4, v6, v2

    .line 37
    .line 38
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    return-void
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
.end method

.method public final l(I)V
    .locals 3

    .line 1
    iget v0, p0, LA3/i;->a:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_4

    .line 4
    .line 5
    iput p1, p0, LA3/i;->a:I

    .line 6
    .line 7
    iget-object p1, p0, LA3/i;->p:LR0/f;

    .line 8
    .line 9
    iget-object p1, p1, LR0/f;->l:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p1, LA3/f;

    .line 12
    .line 13
    iget-object v0, p1, LA3/f;->P:LA3/i;

    .line 14
    .line 15
    if-eqz v0, :cond_3

    .line 16
    .line 17
    iget v0, v0, LA3/i;->a:I

    .line 18
    .line 19
    if-nez v0, :cond_3

    .line 20
    .line 21
    iget-object v0, p1, LA3/f;->z:Landroid/view/View;

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-virtual {p1, v0}, LA3/f;->f(I)F

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iput v0, p1, LA3/f;->D:F

    .line 32
    .line 33
    invoke-virtual {p1}, LA3/f;->b()V

    .line 34
    .line 35
    .line 36
    iget v0, p1, LA3/f;->D:F

    .line 37
    .line 38
    const/high16 v1, 0x3f800000    # 1.0f

    .line 39
    .line 40
    cmpl-float v1, v0, v1

    .line 41
    .line 42
    if-nez v1, :cond_0

    .line 43
    .line 44
    invoke-virtual {p1}, LA3/f;->u()V

    .line 45
    .line 46
    .line 47
    sget-object v0, LA3/e;->k:LA3/e;

    .line 48
    .line 49
    invoke-virtual {p1, v0}, LA3/f;->setPanelStateInternal(LA3/e;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    const/4 v1, 0x0

    .line 54
    cmpl-float v2, v0, v1

    .line 55
    .line 56
    if-nez v2, :cond_1

    .line 57
    .line 58
    sget-object v0, LA3/e;->l:LA3/e;

    .line 59
    .line 60
    invoke-virtual {p1, v0}, LA3/f;->setPanelStateInternal(LA3/e;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    cmpg-float v0, v0, v1

    .line 65
    .line 66
    if-gez v0, :cond_2

    .line 67
    .line 68
    sget-object v0, LA3/e;->n:LA3/e;

    .line 69
    .line 70
    invoke-virtual {p1, v0}, LA3/f;->setPanelStateInternal(LA3/e;)V

    .line 71
    .line 72
    .line 73
    iget-object p1, p1, LA3/f;->z:Landroid/view/View;

    .line 74
    .line 75
    const/4 v0, 0x4

    .line 76
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    invoke-virtual {p1}, LA3/f;->u()V

    .line 81
    .line 82
    .line 83
    sget-object v0, LA3/e;->m:LA3/e;

    .line 84
    .line 85
    invoke-virtual {p1, v0}, LA3/f;->setPanelStateInternal(LA3/e;)V

    .line 86
    .line 87
    .line 88
    :cond_3
    :goto_0
    iget p1, p0, LA3/i;->a:I

    .line 89
    .line 90
    if-nez p1, :cond_4

    .line 91
    .line 92
    const/4 p1, 0x0

    .line 93
    iput-object p1, p0, LA3/i;->q:Landroid/view/View;

    .line 94
    .line 95
    :cond_4
    return-void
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

.method public final m(ILandroid/view/View;)Z
    .locals 6

    .line 1
    iget-object v0, p0, LA3/i;->q:Landroid/view/View;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne p2, v0, :cond_0

    .line 5
    .line 6
    iget v0, p0, LA3/i;->c:I

    .line 7
    .line 8
    if-ne v0, p1, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    if-eqz p2, :cond_4

    .line 13
    .line 14
    iget-object v2, p0, LA3/i;->p:LR0/f;

    .line 15
    .line 16
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    iget-object v2, v2, LR0/f;->l:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v2, LA3/f;

    .line 22
    .line 23
    iget-boolean v3, v2, LA3/f;->G:Z

    .line 24
    .line 25
    if-nez v3, :cond_4

    .line 26
    .line 27
    iget-object v3, v2, LA3/f;->z:Landroid/view/View;

    .line 28
    .line 29
    if-ne p2, v3, :cond_4

    .line 30
    .line 31
    iput p1, p0, LA3/i;->c:I

    .line 32
    .line 33
    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    iget-object v4, p0, LA3/i;->s:LA3/f;

    .line 38
    .line 39
    if-ne v3, v4, :cond_3

    .line 40
    .line 41
    iput-object p2, p0, LA3/i;->q:Landroid/view/View;

    .line 42
    .line 43
    iput p1, p0, LA3/i;->c:I

    .line 44
    .line 45
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    const/4 p2, 0x0

    .line 53
    :goto_0
    if-ge p2, p1, :cond_2

    .line 54
    .line 55
    invoke-virtual {v2, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    const/4 v5, 0x4

    .line 64
    if-ne v4, v5, :cond_1

    .line 65
    .line 66
    invoke-virtual {v3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 67
    .line 68
    .line 69
    :cond_1
    add-int/lit8 p2, p2, 0x1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    invoke-virtual {p0, v1}, LA3/i;->l(I)V

    .line 73
    .line 74
    .line 75
    return v1

    .line 76
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 77
    .line 78
    new-instance p2, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    const-string v0, "captureChildView: parameter must be a descendant of the ViewDragHelper\'s tracked parent view ("

    .line 81
    .line 82
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    const-string v0, ")"

    .line 89
    .line 90
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw p1

    .line 101
    :cond_4
    return v0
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
