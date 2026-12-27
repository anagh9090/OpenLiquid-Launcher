.class public final LI2/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public A:Ljava/lang/CharSequence;

.field public B:Ljava/lang/CharSequence;

.field public C:Z

.field public D:Landroid/graphics/Bitmap;

.field public E:F

.field public F:F

.field public G:F

.field public H:F

.field public I:F

.field public J:[I

.field public K:Z

.field public final L:Landroid/text/TextPaint;

.field public final M:Landroid/text/TextPaint;

.field public N:Landroid/view/animation/LinearInterpolator;

.field public O:Landroid/view/animation/LinearInterpolator;

.field public P:F

.field public Q:F

.field public R:F

.field public S:Landroid/content/res/ColorStateList;

.field public T:F

.field public U:F

.field public V:F

.field public W:Landroid/text/StaticLayout;

.field public X:F

.field public Y:Ljava/lang/CharSequence;

.field public final Z:I

.field public final a:Lcom/google/android/material/textfield/TextInputLayout;

.field public b:Z

.field public c:F

.field public final d:Landroid/graphics/Rect;

.field public final e:Landroid/graphics/Rect;

.field public final f:Landroid/graphics/RectF;

.field public g:I

.field public h:I

.field public i:F

.field public j:F

.field public k:Landroid/content/res/ColorStateList;

.field public l:Landroid/content/res/ColorStateList;

.field public m:F

.field public n:F

.field public o:F

.field public p:F

.field public q:F

.field public r:F

.field public s:Landroid/graphics/Typeface;

.field public t:Landroid/graphics/Typeface;

.field public u:Landroid/graphics/Typeface;

.field public v:Landroid/graphics/Typeface;

.field public w:Landroid/graphics/Typeface;

.field public x:Landroid/graphics/Typeface;

.field public y:Landroid/graphics/Typeface;

.field public z:LM2/a;


# direct methods
.method public constructor <init>(Lcom/google/android/material/textfield/TextInputLayout;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x10

    .line 5
    .line 6
    iput v0, p0, LI2/c;->g:I

    .line 7
    .line 8
    iput v0, p0, LI2/c;->h:I

    .line 9
    .line 10
    const/high16 v0, 0x41700000    # 15.0f

    .line 11
    .line 12
    iput v0, p0, LI2/c;->i:F

    .line 13
    .line 14
    iput v0, p0, LI2/c;->j:F

    .line 15
    .line 16
    sget v0, LI2/y;->l:I

    .line 17
    .line 18
    iput v0, p0, LI2/c;->Z:I

    .line 19
    .line 20
    iput-object p1, p0, LI2/c;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 21
    .line 22
    new-instance v0, Landroid/text/TextPaint;

    .line 23
    .line 24
    const/16 v1, 0x81

    .line 25
    .line 26
    invoke-direct {v0, v1}, Landroid/text/TextPaint;-><init>(I)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, LI2/c;->L:Landroid/text/TextPaint;

    .line 30
    .line 31
    new-instance v1, Landroid/text/TextPaint;

    .line 32
    .line 33
    invoke-direct {v1, v0}, Landroid/text/TextPaint;-><init>(Landroid/graphics/Paint;)V

    .line 34
    .line 35
    .line 36
    iput-object v1, p0, LI2/c;->M:Landroid/text/TextPaint;

    .line 37
    .line 38
    new-instance v0, Landroid/graphics/Rect;

    .line 39
    .line 40
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object v0, p0, LI2/c;->e:Landroid/graphics/Rect;

    .line 44
    .line 45
    new-instance v0, Landroid/graphics/Rect;

    .line 46
    .line 47
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 48
    .line 49
    .line 50
    iput-object v0, p0, LI2/c;->d:Landroid/graphics/Rect;

    .line 51
    .line 52
    new-instance v0, Landroid/graphics/RectF;

    .line 53
    .line 54
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 55
    .line 56
    .line 57
    iput-object v0, p0, LI2/c;->f:Landroid/graphics/RectF;

    .line 58
    .line 59
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p0, p1}, LI2/c;->g(Landroid/content/res/Configuration;)V

    .line 72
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
    .line 108
.end method

.method public static a(IFI)I
    .locals 5

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    sub-float/2addr v0, p1

    .line 4
    invoke-static {p0}, Landroid/graphics/Color;->alpha(I)I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    int-to-float v1, v1

    .line 9
    mul-float v1, v1, v0

    .line 10
    .line 11
    invoke-static {p2}, Landroid/graphics/Color;->alpha(I)I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    int-to-float v2, v2

    .line 16
    mul-float v2, v2, p1

    .line 17
    .line 18
    add-float/2addr v2, v1

    .line 19
    invoke-static {p0}, Landroid/graphics/Color;->red(I)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    int-to-float v1, v1

    .line 24
    mul-float v1, v1, v0

    .line 25
    .line 26
    invoke-static {p2}, Landroid/graphics/Color;->red(I)I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    int-to-float v3, v3

    .line 31
    mul-float v3, v3, p1

    .line 32
    .line 33
    add-float/2addr v3, v1

    .line 34
    invoke-static {p0}, Landroid/graphics/Color;->green(I)I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    int-to-float v1, v1

    .line 39
    mul-float v1, v1, v0

    .line 40
    .line 41
    invoke-static {p2}, Landroid/graphics/Color;->green(I)I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    int-to-float v4, v4

    .line 46
    mul-float v4, v4, p1

    .line 47
    .line 48
    add-float/2addr v4, v1

    .line 49
    invoke-static {p0}, Landroid/graphics/Color;->blue(I)I

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    int-to-float p0, p0

    .line 54
    mul-float p0, p0, v0

    .line 55
    .line 56
    invoke-static {p2}, Landroid/graphics/Color;->blue(I)I

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    int-to-float p2, p2

    .line 61
    mul-float p2, p2, p1

    .line 62
    .line 63
    add-float/2addr p2, p0

    .line 64
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 77
    .line 78
    .line 79
    move-result p2

    .line 80
    invoke-static {p0, p1, v0, p2}, Landroid/graphics/Color;->argb(IIII)I

    .line 81
    .line 82
    .line 83
    move-result p0

    .line 84
    return p0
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

.method public static f(FFFLandroid/animation/TimeInterpolator;)F
    .locals 0

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    invoke-interface {p3, p2}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    :cond_0
    invoke-static {p0, p1, p2}, Lt2/a;->a(FFF)F

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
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


# virtual methods
.method public final b(Ljava/lang/CharSequence;)Z
    .locals 2

    .line 1
    sget-object v0, LO/S;->a:Ljava/util/WeakHashMap;

    .line 2
    .line 3
    iget-object v0, p0, LI2/c;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    :goto_0
    if-eqz v1, :cond_1

    .line 15
    .line 16
    sget-object v0, LM/g;->d:LM/f;

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    sget-object v0, LM/g;->c:LM/f;

    .line 20
    .line 21
    :goto_1
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-virtual {v0, p1, v1}, LM/f;->b(Ljava/lang/CharSequence;I)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1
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

.method public final c(FZ)V
    .locals 12

    .line 1
    iget-object v0, p0, LI2/c;->A:Ljava/lang/CharSequence;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_b

    .line 6
    .line 7
    :cond_0
    iget-object v0, p0, LI2/c;->e:Landroid/graphics/Rect;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    int-to-float v0, v0

    .line 14
    iget-object v1, p0, LI2/c;->d:Landroid/graphics/Rect;

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    int-to-float v1, v1

    .line 21
    const/high16 v2, 0x3f800000    # 1.0f

    .line 22
    .line 23
    sub-float v3, p1, v2

    .line 24
    .line 25
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    const/4 v4, 0x0

    .line 30
    const v5, 0x3727c5ac    # 1.0E-5f

    .line 31
    .line 32
    .line 33
    const/4 v6, 0x1

    .line 34
    cmpg-float v3, v3, v5

    .line 35
    .line 36
    if-gez v3, :cond_1

    .line 37
    .line 38
    const/4 v3, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 v3, 0x0

    .line 41
    :goto_0
    const/4 v7, 0x0

    .line 42
    if-eqz v3, :cond_3

    .line 43
    .line 44
    iget p1, p0, LI2/c;->j:F

    .line 45
    .line 46
    iget p2, p0, LI2/c;->T:F

    .line 47
    .line 48
    iput v2, p0, LI2/c;->E:F

    .line 49
    .line 50
    iget-object v1, p0, LI2/c;->y:Landroid/graphics/Typeface;

    .line 51
    .line 52
    iget-object v3, p0, LI2/c;->s:Landroid/graphics/Typeface;

    .line 53
    .line 54
    if-eq v1, v3, :cond_2

    .line 55
    .line 56
    iput-object v3, p0, LI2/c;->y:Landroid/graphics/Typeface;

    .line 57
    .line 58
    const/4 v1, 0x1

    .line 59
    goto :goto_4

    .line 60
    :cond_2
    const/4 v1, 0x0

    .line 61
    goto :goto_4

    .line 62
    :cond_3
    iget v3, p0, LI2/c;->i:F

    .line 63
    .line 64
    iget v8, p0, LI2/c;->U:F

    .line 65
    .line 66
    iget-object v9, p0, LI2/c;->y:Landroid/graphics/Typeface;

    .line 67
    .line 68
    iget-object v10, p0, LI2/c;->v:Landroid/graphics/Typeface;

    .line 69
    .line 70
    if-eq v9, v10, :cond_4

    .line 71
    .line 72
    iput-object v10, p0, LI2/c;->y:Landroid/graphics/Typeface;

    .line 73
    .line 74
    const/4 v9, 0x1

    .line 75
    goto :goto_1

    .line 76
    :cond_4
    const/4 v9, 0x0

    .line 77
    :goto_1
    sub-float v10, p1, v7

    .line 78
    .line 79
    invoke-static {v10}, Ljava/lang/Math;->abs(F)F

    .line 80
    .line 81
    .line 82
    move-result v10

    .line 83
    cmpg-float v5, v10, v5

    .line 84
    .line 85
    if-gez v5, :cond_5

    .line 86
    .line 87
    iput v2, p0, LI2/c;->E:F

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_5
    iget v5, p0, LI2/c;->i:F

    .line 91
    .line 92
    iget v10, p0, LI2/c;->j:F

    .line 93
    .line 94
    iget-object v11, p0, LI2/c;->O:Landroid/view/animation/LinearInterpolator;

    .line 95
    .line 96
    invoke-static {v5, v10, p1, v11}, LI2/c;->f(FFFLandroid/animation/TimeInterpolator;)F

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    iget v5, p0, LI2/c;->i:F

    .line 101
    .line 102
    div-float/2addr p1, v5

    .line 103
    iput p1, p0, LI2/c;->E:F

    .line 104
    .line 105
    :goto_2
    iget p1, p0, LI2/c;->j:F

    .line 106
    .line 107
    iget v5, p0, LI2/c;->i:F

    .line 108
    .line 109
    div-float/2addr p1, v5

    .line 110
    mul-float v5, v1, p1

    .line 111
    .line 112
    if-eqz p2, :cond_7

    .line 113
    .line 114
    :cond_6
    move v0, v1

    .line 115
    :goto_3
    move p1, v3

    .line 116
    move p2, v8

    .line 117
    move v1, v9

    .line 118
    goto :goto_4

    .line 119
    :cond_7
    cmpl-float p2, v5, v0

    .line 120
    .line 121
    if-lez p2, :cond_6

    .line 122
    .line 123
    div-float/2addr v0, p1

    .line 124
    invoke-static {v0, v1}, Ljava/lang/Math;->min(FF)F

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    move v0, p1

    .line 129
    goto :goto_3

    .line 130
    :goto_4
    cmpl-float v3, v0, v7

    .line 131
    .line 132
    if-lez v3, :cond_c

    .line 133
    .line 134
    iget v3, p0, LI2/c;->F:F

    .line 135
    .line 136
    cmpl-float v3, v3, p1

    .line 137
    .line 138
    if-eqz v3, :cond_8

    .line 139
    .line 140
    const/4 v3, 0x1

    .line 141
    goto :goto_5

    .line 142
    :cond_8
    const/4 v3, 0x0

    .line 143
    :goto_5
    iget v5, p0, LI2/c;->V:F

    .line 144
    .line 145
    cmpl-float v5, v5, p2

    .line 146
    .line 147
    if-eqz v5, :cond_9

    .line 148
    .line 149
    const/4 v5, 0x1

    .line 150
    goto :goto_6

    .line 151
    :cond_9
    const/4 v5, 0x0

    .line 152
    :goto_6
    if-nez v3, :cond_b

    .line 153
    .line 154
    if-nez v5, :cond_b

    .line 155
    .line 156
    iget-boolean v3, p0, LI2/c;->K:Z

    .line 157
    .line 158
    if-nez v3, :cond_b

    .line 159
    .line 160
    if-eqz v1, :cond_a

    .line 161
    .line 162
    goto :goto_7

    .line 163
    :cond_a
    const/4 v1, 0x0

    .line 164
    goto :goto_8

    .line 165
    :cond_b
    :goto_7
    const/4 v1, 0x1

    .line 166
    :goto_8
    iput p1, p0, LI2/c;->F:F

    .line 167
    .line 168
    iput p2, p0, LI2/c;->V:F

    .line 169
    .line 170
    iput-boolean v4, p0, LI2/c;->K:Z

    .line 171
    .line 172
    :cond_c
    iget-object p1, p0, LI2/c;->B:Ljava/lang/CharSequence;

    .line 173
    .line 174
    if-eqz p1, :cond_d

    .line 175
    .line 176
    if-eqz v1, :cond_f

    .line 177
    .line 178
    :cond_d
    iget p1, p0, LI2/c;->F:F

    .line 179
    .line 180
    iget-object p2, p0, LI2/c;->L:Landroid/text/TextPaint;

    .line 181
    .line 182
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 183
    .line 184
    .line 185
    iget-object p1, p0, LI2/c;->y:Landroid/graphics/Typeface;

    .line 186
    .line 187
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 188
    .line 189
    .line 190
    iget p1, p0, LI2/c;->V:F

    .line 191
    .line 192
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    .line 193
    .line 194
    .line 195
    iget p1, p0, LI2/c;->E:F

    .line 196
    .line 197
    cmpl-float p1, p1, v2

    .line 198
    .line 199
    if-eqz p1, :cond_e

    .line 200
    .line 201
    const/4 p1, 0x1

    .line 202
    goto :goto_9

    .line 203
    :cond_e
    const/4 p1, 0x0

    .line 204
    :goto_9
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setLinearText(Z)V

    .line 205
    .line 206
    .line 207
    iget-object p1, p0, LI2/c;->A:Ljava/lang/CharSequence;

    .line 208
    .line 209
    invoke-virtual {p0, p1}, LI2/c;->b(Ljava/lang/CharSequence;)Z

    .line 210
    .line 211
    .line 212
    move-result p1

    .line 213
    iput-boolean p1, p0, LI2/c;->C:Z

    .line 214
    .line 215
    :try_start_0
    sget-object v1, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    .line 216
    .line 217
    iget-object v3, p0, LI2/c;->A:Ljava/lang/CharSequence;

    .line 218
    .line 219
    float-to-int v0, v0

    .line 220
    new-instance v5, LI2/y;

    .line 221
    .line 222
    invoke-direct {v5, v3, p2, v0}, LI2/y;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;I)V

    .line 223
    .line 224
    .line 225
    sget-object p2, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    .line 226
    .line 227
    iput-object p2, v5, LI2/y;->k:Landroid/text/TextUtils$TruncateAt;

    .line 228
    .line 229
    iput-boolean p1, v5, LI2/y;->j:Z

    .line 230
    .line 231
    iput-object v1, v5, LI2/y;->e:Landroid/text/Layout$Alignment;

    .line 232
    .line 233
    iput-boolean v4, v5, LI2/y;->i:Z

    .line 234
    .line 235
    iput v6, v5, LI2/y;->f:I

    .line 236
    .line 237
    iput v2, v5, LI2/y;->g:F

    .line 238
    .line 239
    iget p1, p0, LI2/c;->Z:I

    .line 240
    .line 241
    iput p1, v5, LI2/y;->h:I

    .line 242
    .line 243
    invoke-virtual {v5}, LI2/y;->a()Landroid/text/StaticLayout;

    .line 244
    .line 245
    .line 246
    move-result-object p1
    :try_end_0
    .catch LI2/x; {:try_start_0 .. :try_end_0} :catch_0

    .line 247
    goto :goto_a

    .line 248
    :catch_0
    move-exception p1

    .line 249
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 250
    .line 251
    .line 252
    move-result-object p1

    .line 253
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    const/4 p1, 0x0

    .line 257
    :goto_a
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 258
    .line 259
    .line 260
    iput-object p1, p0, LI2/c;->W:Landroid/text/StaticLayout;

    .line 261
    .line 262
    invoke-virtual {p1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    iput-object p1, p0, LI2/c;->B:Ljava/lang/CharSequence;

    .line 267
    .line 268
    :cond_f
    :goto_b
    return-void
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
.end method

.method public final d()F
    .locals 2

    .line 1
    iget-object v0, p0, LI2/c;->M:Landroid/text/TextPaint;

    .line 2
    .line 3
    iget v1, p0, LI2/c;->j:F

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, LI2/c;->s:Landroid/graphics/Typeface;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 11
    .line 12
    .line 13
    iget v1, p0, LI2/c;->T:F

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/graphics/Paint;->ascent()F

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    neg-float v0, v0

    .line 23
    return v0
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

.method public final e(Landroid/content/res/ColorStateList;)I
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    iget-object v1, p0, LI2/c;->J:[I

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {p1, v1, v0}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_1
    invoke-virtual {p1}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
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

.method public final g(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    if-lt v0, v1, :cond_4

    .line 6
    .line 7
    iget-object v0, p0, LI2/c;->u:Landroid/graphics/Typeface;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {p1, v0}, Lc2/a;->P(Landroid/content/res/Configuration;Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LI2/c;->t:Landroid/graphics/Typeface;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, LI2/c;->x:Landroid/graphics/Typeface;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-static {p1, v0}, Lc2/a;->P(Landroid/content/res/Configuration;Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, LI2/c;->w:Landroid/graphics/Typeface;

    .line 26
    .line 27
    :cond_1
    iget-object p1, p0, LI2/c;->t:Landroid/graphics/Typeface;

    .line 28
    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    iget-object p1, p0, LI2/c;->u:Landroid/graphics/Typeface;

    .line 33
    .line 34
    :goto_0
    iput-object p1, p0, LI2/c;->s:Landroid/graphics/Typeface;

    .line 35
    .line 36
    iget-object p1, p0, LI2/c;->w:Landroid/graphics/Typeface;

    .line 37
    .line 38
    if-eqz p1, :cond_3

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_3
    iget-object p1, p0, LI2/c;->x:Landroid/graphics/Typeface;

    .line 42
    .line 43
    :goto_1
    iput-object p1, p0, LI2/c;->v:Landroid/graphics/Typeface;

    .line 44
    .line 45
    const/4 p1, 0x1

    .line 46
    invoke-virtual {p0, p1}, LI2/c;->i(Z)V

    .line 47
    .line 48
    .line 49
    :cond_4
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

.method public final h()V
    .locals 2

    .line 1
    iget-object v0, p0, LI2/c;->e:Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-lez v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-lez v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, LI2/c;->d:Landroid/graphics/Rect;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-lez v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-lez v0, :cond_0

    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    :goto_0
    iput-boolean v0, p0, LI2/c;->b:Z

    .line 33
    .line 34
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

.method public final i(Z)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, LI2/c;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 6
    .line 7
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    if-lez v3, :cond_0

    .line 12
    .line 13
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-gtz v3, :cond_1

    .line 18
    .line 19
    :cond_0
    if-eqz v1, :cond_12

    .line 20
    .line 21
    :cond_1
    const/high16 v3, 0x3f800000    # 1.0f

    .line 22
    .line 23
    invoke-virtual {v0, v3, v1}, LI2/c;->c(FZ)V

    .line 24
    .line 25
    .line 26
    iget-object v4, v0, LI2/c;->B:Ljava/lang/CharSequence;

    .line 27
    .line 28
    iget-object v5, v0, LI2/c;->L:Landroid/text/TextPaint;

    .line 29
    .line 30
    if-eqz v4, :cond_2

    .line 31
    .line 32
    iget-object v6, v0, LI2/c;->W:Landroid/text/StaticLayout;

    .line 33
    .line 34
    if-eqz v6, :cond_2

    .line 35
    .line 36
    invoke-virtual {v6}, Landroid/text/Layout;->getWidth()I

    .line 37
    .line 38
    .line 39
    move-result v6

    .line 40
    int-to-float v6, v6

    .line 41
    sget-object v7, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    .line 42
    .line 43
    invoke-static {v4, v5, v6, v7}, Landroid/text/TextUtils;->ellipsize(Ljava/lang/CharSequence;Landroid/text/TextPaint;FLandroid/text/TextUtils$TruncateAt;)Ljava/lang/CharSequence;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    iput-object v4, v0, LI2/c;->Y:Ljava/lang/CharSequence;

    .line 48
    .line 49
    :cond_2
    iget-object v4, v0, LI2/c;->Y:Ljava/lang/CharSequence;

    .line 50
    .line 51
    const/4 v6, 0x0

    .line 52
    const/4 v7, 0x0

    .line 53
    if-eqz v4, :cond_3

    .line 54
    .line 55
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 56
    .line 57
    .line 58
    move-result v8

    .line 59
    invoke-virtual {v5, v4, v7, v8}, Landroid/graphics/Paint;->measureText(Ljava/lang/CharSequence;II)F

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    iput v4, v0, LI2/c;->X:F

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_3
    iput v6, v0, LI2/c;->X:F

    .line 67
    .line 68
    :goto_0
    iget v4, v0, LI2/c;->h:I

    .line 69
    .line 70
    iget-boolean v8, v0, LI2/c;->C:Z

    .line 71
    .line 72
    invoke-static {v4, v8}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    and-int/lit8 v8, v4, 0x70

    .line 77
    .line 78
    iget-object v9, v0, LI2/c;->e:Landroid/graphics/Rect;

    .line 79
    .line 80
    const/16 v10, 0x50

    .line 81
    .line 82
    const/16 v11, 0x30

    .line 83
    .line 84
    const/high16 v12, 0x40000000    # 2.0f

    .line 85
    .line 86
    if-eq v8, v11, :cond_5

    .line 87
    .line 88
    if-eq v8, v10, :cond_4

    .line 89
    .line 90
    invoke-virtual {v5}, Landroid/graphics/Paint;->descent()F

    .line 91
    .line 92
    .line 93
    move-result v8

    .line 94
    invoke-virtual {v5}, Landroid/graphics/Paint;->ascent()F

    .line 95
    .line 96
    .line 97
    move-result v13

    .line 98
    sub-float/2addr v8, v13

    .line 99
    div-float/2addr v8, v12

    .line 100
    invoke-virtual {v9}, Landroid/graphics/Rect;->centerY()I

    .line 101
    .line 102
    .line 103
    move-result v13

    .line 104
    int-to-float v13, v13

    .line 105
    sub-float/2addr v13, v8

    .line 106
    iput v13, v0, LI2/c;->n:F

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_4
    iget v8, v9, Landroid/graphics/Rect;->bottom:I

    .line 110
    .line 111
    int-to-float v8, v8

    .line 112
    invoke-virtual {v5}, Landroid/graphics/Paint;->ascent()F

    .line 113
    .line 114
    .line 115
    move-result v13

    .line 116
    add-float/2addr v13, v8

    .line 117
    iput v13, v0, LI2/c;->n:F

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_5
    iget v8, v9, Landroid/graphics/Rect;->top:I

    .line 121
    .line 122
    int-to-float v8, v8

    .line 123
    iput v8, v0, LI2/c;->n:F

    .line 124
    .line 125
    :goto_1
    const v8, 0x800007

    .line 126
    .line 127
    .line 128
    and-int/2addr v4, v8

    .line 129
    const/4 v13, 0x5

    .line 130
    const/4 v14, 0x1

    .line 131
    if-eq v4, v14, :cond_7

    .line 132
    .line 133
    if-eq v4, v13, :cond_6

    .line 134
    .line 135
    iget v4, v9, Landroid/graphics/Rect;->left:I

    .line 136
    .line 137
    int-to-float v4, v4

    .line 138
    iput v4, v0, LI2/c;->p:F

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_6
    iget v4, v9, Landroid/graphics/Rect;->right:I

    .line 142
    .line 143
    int-to-float v4, v4

    .line 144
    iget v15, v0, LI2/c;->X:F

    .line 145
    .line 146
    sub-float/2addr v4, v15

    .line 147
    iput v4, v0, LI2/c;->p:F

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_7
    invoke-virtual {v9}, Landroid/graphics/Rect;->centerX()I

    .line 151
    .line 152
    .line 153
    move-result v4

    .line 154
    int-to-float v4, v4

    .line 155
    iget v15, v0, LI2/c;->X:F

    .line 156
    .line 157
    div-float/2addr v15, v12

    .line 158
    sub-float/2addr v4, v15

    .line 159
    iput v4, v0, LI2/c;->p:F

    .line 160
    .line 161
    :goto_2
    invoke-virtual {v0, v6, v1}, LI2/c;->c(FZ)V

    .line 162
    .line 163
    .line 164
    iget-object v1, v0, LI2/c;->W:Landroid/text/StaticLayout;

    .line 165
    .line 166
    if-eqz v1, :cond_8

    .line 167
    .line 168
    invoke-virtual {v1}, Landroid/text/Layout;->getHeight()I

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    int-to-float v1, v1

    .line 173
    goto :goto_3

    .line 174
    :cond_8
    const/4 v1, 0x0

    .line 175
    :goto_3
    iget-object v4, v0, LI2/c;->B:Ljava/lang/CharSequence;

    .line 176
    .line 177
    if-eqz v4, :cond_9

    .line 178
    .line 179
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 180
    .line 181
    .line 182
    move-result v15

    .line 183
    invoke-virtual {v5, v4, v7, v15}, Landroid/graphics/Paint;->measureText(Ljava/lang/CharSequence;II)F

    .line 184
    .line 185
    .line 186
    move-result v4

    .line 187
    goto :goto_4

    .line 188
    :cond_9
    const/4 v4, 0x0

    .line 189
    :goto_4
    iget-object v15, v0, LI2/c;->W:Landroid/text/StaticLayout;

    .line 190
    .line 191
    if-eqz v15, :cond_a

    .line 192
    .line 193
    invoke-virtual {v15}, Landroid/text/StaticLayout;->getLineCount()I

    .line 194
    .line 195
    .line 196
    :cond_a
    iget v15, v0, LI2/c;->g:I

    .line 197
    .line 198
    const v16, 0x800007

    .line 199
    .line 200
    .line 201
    iget-boolean v8, v0, LI2/c;->C:Z

    .line 202
    .line 203
    invoke-static {v15, v8}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 204
    .line 205
    .line 206
    move-result v8

    .line 207
    and-int/lit8 v15, v8, 0x70

    .line 208
    .line 209
    const/high16 v17, 0x40000000    # 2.0f

    .line 210
    .line 211
    iget-object v12, v0, LI2/c;->d:Landroid/graphics/Rect;

    .line 212
    .line 213
    if-eq v15, v11, :cond_c

    .line 214
    .line 215
    if-eq v15, v10, :cond_b

    .line 216
    .line 217
    div-float v1, v1, v17

    .line 218
    .line 219
    invoke-virtual {v12}, Landroid/graphics/Rect;->centerY()I

    .line 220
    .line 221
    .line 222
    move-result v10

    .line 223
    int-to-float v10, v10

    .line 224
    sub-float/2addr v10, v1

    .line 225
    iput v10, v0, LI2/c;->m:F

    .line 226
    .line 227
    goto :goto_5

    .line 228
    :cond_b
    iget v10, v12, Landroid/graphics/Rect;->bottom:I

    .line 229
    .line 230
    int-to-float v10, v10

    .line 231
    sub-float/2addr v10, v1

    .line 232
    invoke-virtual {v5}, Landroid/graphics/Paint;->descent()F

    .line 233
    .line 234
    .line 235
    move-result v1

    .line 236
    add-float/2addr v1, v10

    .line 237
    iput v1, v0, LI2/c;->m:F

    .line 238
    .line 239
    goto :goto_5

    .line 240
    :cond_c
    iget v1, v12, Landroid/graphics/Rect;->top:I

    .line 241
    .line 242
    int-to-float v1, v1

    .line 243
    iput v1, v0, LI2/c;->m:F

    .line 244
    .line 245
    :goto_5
    and-int v1, v8, v16

    .line 246
    .line 247
    if-eq v1, v14, :cond_e

    .line 248
    .line 249
    if-eq v1, v13, :cond_d

    .line 250
    .line 251
    iget v1, v12, Landroid/graphics/Rect;->left:I

    .line 252
    .line 253
    int-to-float v1, v1

    .line 254
    iput v1, v0, LI2/c;->o:F

    .line 255
    .line 256
    goto :goto_6

    .line 257
    :cond_d
    iget v1, v12, Landroid/graphics/Rect;->right:I

    .line 258
    .line 259
    int-to-float v1, v1

    .line 260
    sub-float/2addr v1, v4

    .line 261
    iput v1, v0, LI2/c;->o:F

    .line 262
    .line 263
    goto :goto_6

    .line 264
    :cond_e
    invoke-virtual {v12}, Landroid/graphics/Rect;->centerX()I

    .line 265
    .line 266
    .line 267
    move-result v1

    .line 268
    int-to-float v1, v1

    .line 269
    div-float v4, v4, v17

    .line 270
    .line 271
    sub-float/2addr v1, v4

    .line 272
    iput v1, v0, LI2/c;->o:F

    .line 273
    .line 274
    :goto_6
    iget-object v1, v0, LI2/c;->D:Landroid/graphics/Bitmap;

    .line 275
    .line 276
    if-eqz v1, :cond_f

    .line 277
    .line 278
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->recycle()V

    .line 279
    .line 280
    .line 281
    const/4 v1, 0x0

    .line 282
    iput-object v1, v0, LI2/c;->D:Landroid/graphics/Bitmap;

    .line 283
    .line 284
    :cond_f
    iget v1, v0, LI2/c;->c:F

    .line 285
    .line 286
    invoke-virtual {v0, v1}, LI2/c;->m(F)V

    .line 287
    .line 288
    .line 289
    iget v1, v0, LI2/c;->c:F

    .line 290
    .line 291
    iget v4, v12, Landroid/graphics/Rect;->left:I

    .line 292
    .line 293
    int-to-float v4, v4

    .line 294
    iget v8, v9, Landroid/graphics/Rect;->left:I

    .line 295
    .line 296
    int-to-float v8, v8

    .line 297
    iget-object v10, v0, LI2/c;->N:Landroid/view/animation/LinearInterpolator;

    .line 298
    .line 299
    invoke-static {v4, v8, v1, v10}, LI2/c;->f(FFFLandroid/animation/TimeInterpolator;)F

    .line 300
    .line 301
    .line 302
    move-result v4

    .line 303
    iget-object v8, v0, LI2/c;->f:Landroid/graphics/RectF;

    .line 304
    .line 305
    iput v4, v8, Landroid/graphics/RectF;->left:F

    .line 306
    .line 307
    iget v4, v0, LI2/c;->m:F

    .line 308
    .line 309
    iget v10, v0, LI2/c;->n:F

    .line 310
    .line 311
    iget-object v11, v0, LI2/c;->N:Landroid/view/animation/LinearInterpolator;

    .line 312
    .line 313
    invoke-static {v4, v10, v1, v11}, LI2/c;->f(FFFLandroid/animation/TimeInterpolator;)F

    .line 314
    .line 315
    .line 316
    move-result v4

    .line 317
    iput v4, v8, Landroid/graphics/RectF;->top:F

    .line 318
    .line 319
    iget v4, v12, Landroid/graphics/Rect;->right:I

    .line 320
    .line 321
    int-to-float v4, v4

    .line 322
    iget v10, v9, Landroid/graphics/Rect;->right:I

    .line 323
    .line 324
    int-to-float v10, v10

    .line 325
    iget-object v11, v0, LI2/c;->N:Landroid/view/animation/LinearInterpolator;

    .line 326
    .line 327
    invoke-static {v4, v10, v1, v11}, LI2/c;->f(FFFLandroid/animation/TimeInterpolator;)F

    .line 328
    .line 329
    .line 330
    move-result v4

    .line 331
    iput v4, v8, Landroid/graphics/RectF;->right:F

    .line 332
    .line 333
    iget v4, v12, Landroid/graphics/Rect;->bottom:I

    .line 334
    .line 335
    int-to-float v4, v4

    .line 336
    iget v9, v9, Landroid/graphics/Rect;->bottom:I

    .line 337
    .line 338
    int-to-float v9, v9

    .line 339
    iget-object v10, v0, LI2/c;->N:Landroid/view/animation/LinearInterpolator;

    .line 340
    .line 341
    invoke-static {v4, v9, v1, v10}, LI2/c;->f(FFFLandroid/animation/TimeInterpolator;)F

    .line 342
    .line 343
    .line 344
    move-result v4

    .line 345
    iput v4, v8, Landroid/graphics/RectF;->bottom:F

    .line 346
    .line 347
    iget v4, v0, LI2/c;->o:F

    .line 348
    .line 349
    iget v8, v0, LI2/c;->p:F

    .line 350
    .line 351
    iget-object v9, v0, LI2/c;->N:Landroid/view/animation/LinearInterpolator;

    .line 352
    .line 353
    invoke-static {v4, v8, v1, v9}, LI2/c;->f(FFFLandroid/animation/TimeInterpolator;)F

    .line 354
    .line 355
    .line 356
    move-result v4

    .line 357
    iput v4, v0, LI2/c;->q:F

    .line 358
    .line 359
    iget v4, v0, LI2/c;->m:F

    .line 360
    .line 361
    iget v8, v0, LI2/c;->n:F

    .line 362
    .line 363
    iget-object v9, v0, LI2/c;->N:Landroid/view/animation/LinearInterpolator;

    .line 364
    .line 365
    invoke-static {v4, v8, v1, v9}, LI2/c;->f(FFFLandroid/animation/TimeInterpolator;)F

    .line 366
    .line 367
    .line 368
    move-result v4

    .line 369
    iput v4, v0, LI2/c;->r:F

    .line 370
    .line 371
    invoke-virtual {v0, v1}, LI2/c;->m(F)V

    .line 372
    .line 373
    .line 374
    sub-float v4, v3, v1

    .line 375
    .line 376
    sget-object v8, Lt2/a;->b:Lc0/a;

    .line 377
    .line 378
    invoke-static {v6, v3, v4, v8}, LI2/c;->f(FFFLandroid/animation/TimeInterpolator;)F

    .line 379
    .line 380
    .line 381
    sget-object v4, LO/S;->a:Ljava/util/WeakHashMap;

    .line 382
    .line 383
    invoke-virtual {v2}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 384
    .line 385
    .line 386
    invoke-static {v3, v6, v1, v8}, LI2/c;->f(FFFLandroid/animation/TimeInterpolator;)F

    .line 387
    .line 388
    .line 389
    invoke-virtual {v2}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 390
    .line 391
    .line 392
    iget-object v3, v0, LI2/c;->l:Landroid/content/res/ColorStateList;

    .line 393
    .line 394
    iget-object v4, v0, LI2/c;->k:Landroid/content/res/ColorStateList;

    .line 395
    .line 396
    if-eq v3, v4, :cond_10

    .line 397
    .line 398
    invoke-virtual {v0, v4}, LI2/c;->e(Landroid/content/res/ColorStateList;)I

    .line 399
    .line 400
    .line 401
    move-result v3

    .line 402
    iget-object v4, v0, LI2/c;->l:Landroid/content/res/ColorStateList;

    .line 403
    .line 404
    invoke-virtual {v0, v4}, LI2/c;->e(Landroid/content/res/ColorStateList;)I

    .line 405
    .line 406
    .line 407
    move-result v4

    .line 408
    invoke-static {v3, v1, v4}, LI2/c;->a(IFI)I

    .line 409
    .line 410
    .line 411
    move-result v3

    .line 412
    invoke-virtual {v5, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 413
    .line 414
    .line 415
    goto :goto_7

    .line 416
    :cond_10
    invoke-virtual {v0, v3}, LI2/c;->e(Landroid/content/res/ColorStateList;)I

    .line 417
    .line 418
    .line 419
    move-result v3

    .line 420
    invoke-virtual {v5, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 421
    .line 422
    .line 423
    :goto_7
    iget v3, v0, LI2/c;->T:F

    .line 424
    .line 425
    iget v4, v0, LI2/c;->U:F

    .line 426
    .line 427
    cmpl-float v9, v3, v4

    .line 428
    .line 429
    if-eqz v9, :cond_11

    .line 430
    .line 431
    invoke-static {v4, v3, v1, v8}, LI2/c;->f(FFFLandroid/animation/TimeInterpolator;)F

    .line 432
    .line 433
    .line 434
    move-result v3

    .line 435
    invoke-virtual {v5, v3}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    .line 436
    .line 437
    .line 438
    goto :goto_8

    .line 439
    :cond_11
    invoke-virtual {v5, v3}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    .line 440
    .line 441
    .line 442
    :goto_8
    iget v3, v0, LI2/c;->P:F

    .line 443
    .line 444
    invoke-static {v6, v3, v1}, Lt2/a;->a(FFF)F

    .line 445
    .line 446
    .line 447
    move-result v3

    .line 448
    iput v3, v0, LI2/c;->G:F

    .line 449
    .line 450
    iget v3, v0, LI2/c;->Q:F

    .line 451
    .line 452
    invoke-static {v6, v3, v1}, Lt2/a;->a(FFF)F

    .line 453
    .line 454
    .line 455
    move-result v3

    .line 456
    iput v3, v0, LI2/c;->H:F

    .line 457
    .line 458
    iget v3, v0, LI2/c;->R:F

    .line 459
    .line 460
    invoke-static {v6, v3, v1}, Lt2/a;->a(FFF)F

    .line 461
    .line 462
    .line 463
    move-result v3

    .line 464
    iput v3, v0, LI2/c;->I:F

    .line 465
    .line 466
    iget-object v3, v0, LI2/c;->S:Landroid/content/res/ColorStateList;

    .line 467
    .line 468
    invoke-virtual {v0, v3}, LI2/c;->e(Landroid/content/res/ColorStateList;)I

    .line 469
    .line 470
    .line 471
    move-result v3

    .line 472
    invoke-static {v7, v1, v3}, LI2/c;->a(IFI)I

    .line 473
    .line 474
    .line 475
    move-result v1

    .line 476
    iget v3, v0, LI2/c;->G:F

    .line 477
    .line 478
    iget v4, v0, LI2/c;->H:F

    .line 479
    .line 480
    iget v6, v0, LI2/c;->I:F

    .line 481
    .line 482
    invoke-virtual {v5, v3, v4, v6, v1}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 483
    .line 484
    .line 485
    invoke-virtual {v2}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 486
    .line 487
    .line 488
    :cond_12
    return-void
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

.method public final j(Landroid/content/res/ColorStateList;)V
    .locals 1

    .line 1
    iget-object v0, p0, LI2/c;->l:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, LI2/c;->l:Landroid/content/res/ColorStateList;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-virtual {p0, p1}, LI2/c;->i(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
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

.method public final k(Landroid/graphics/Typeface;)Z
    .locals 2

    .line 1
    iget-object v0, p0, LI2/c;->z:LM2/a;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iput-boolean v1, v0, LM2/a;->k:Z

    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, LI2/c;->u:Landroid/graphics/Typeface;

    .line 9
    .line 10
    if-eq v0, p1, :cond_2

    .line 11
    .line 12
    iput-object p1, p0, LI2/c;->u:Landroid/graphics/Typeface;

    .line 13
    .line 14
    iget-object v0, p0, LI2/c;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0, p1}, Lc2/a;->P(Landroid/content/res/Configuration;Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, LI2/c;->t:Landroid/graphics/Typeface;

    .line 33
    .line 34
    if-nez p1, :cond_1

    .line 35
    .line 36
    iget-object p1, p0, LI2/c;->u:Landroid/graphics/Typeface;

    .line 37
    .line 38
    :cond_1
    iput-object p1, p0, LI2/c;->s:Landroid/graphics/Typeface;

    .line 39
    .line 40
    return v1

    .line 41
    :cond_2
    const/4 p1, 0x0

    .line 42
    return p1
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

.method public final l(F)V
    .locals 8

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    cmpg-float v2, p1, v1

    .line 5
    .line 6
    if-gez v2, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    cmpl-float v2, p1, v0

    .line 11
    .line 12
    if-lez v2, :cond_1

    .line 13
    .line 14
    const/high16 p1, 0x3f800000    # 1.0f

    .line 15
    .line 16
    :cond_1
    :goto_0
    iget v2, p0, LI2/c;->c:F

    .line 17
    .line 18
    cmpl-float v2, p1, v2

    .line 19
    .line 20
    if-eqz v2, :cond_4

    .line 21
    .line 22
    iput p1, p0, LI2/c;->c:F

    .line 23
    .line 24
    iget-object v2, p0, LI2/c;->d:Landroid/graphics/Rect;

    .line 25
    .line 26
    iget v3, v2, Landroid/graphics/Rect;->left:I

    .line 27
    .line 28
    int-to-float v3, v3

    .line 29
    iget-object v4, p0, LI2/c;->e:Landroid/graphics/Rect;

    .line 30
    .line 31
    iget v5, v4, Landroid/graphics/Rect;->left:I

    .line 32
    .line 33
    int-to-float v5, v5

    .line 34
    iget-object v6, p0, LI2/c;->N:Landroid/view/animation/LinearInterpolator;

    .line 35
    .line 36
    invoke-static {v3, v5, p1, v6}, LI2/c;->f(FFFLandroid/animation/TimeInterpolator;)F

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    iget-object v5, p0, LI2/c;->f:Landroid/graphics/RectF;

    .line 41
    .line 42
    iput v3, v5, Landroid/graphics/RectF;->left:F

    .line 43
    .line 44
    iget v3, p0, LI2/c;->m:F

    .line 45
    .line 46
    iget v6, p0, LI2/c;->n:F

    .line 47
    .line 48
    iget-object v7, p0, LI2/c;->N:Landroid/view/animation/LinearInterpolator;

    .line 49
    .line 50
    invoke-static {v3, v6, p1, v7}, LI2/c;->f(FFFLandroid/animation/TimeInterpolator;)F

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    iput v3, v5, Landroid/graphics/RectF;->top:F

    .line 55
    .line 56
    iget v3, v2, Landroid/graphics/Rect;->right:I

    .line 57
    .line 58
    int-to-float v3, v3

    .line 59
    iget v6, v4, Landroid/graphics/Rect;->right:I

    .line 60
    .line 61
    int-to-float v6, v6

    .line 62
    iget-object v7, p0, LI2/c;->N:Landroid/view/animation/LinearInterpolator;

    .line 63
    .line 64
    invoke-static {v3, v6, p1, v7}, LI2/c;->f(FFFLandroid/animation/TimeInterpolator;)F

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    iput v3, v5, Landroid/graphics/RectF;->right:F

    .line 69
    .line 70
    iget v2, v2, Landroid/graphics/Rect;->bottom:I

    .line 71
    .line 72
    int-to-float v2, v2

    .line 73
    iget v3, v4, Landroid/graphics/Rect;->bottom:I

    .line 74
    .line 75
    int-to-float v3, v3

    .line 76
    iget-object v4, p0, LI2/c;->N:Landroid/view/animation/LinearInterpolator;

    .line 77
    .line 78
    invoke-static {v2, v3, p1, v4}, LI2/c;->f(FFFLandroid/animation/TimeInterpolator;)F

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    iput v2, v5, Landroid/graphics/RectF;->bottom:F

    .line 83
    .line 84
    iget v2, p0, LI2/c;->o:F

    .line 85
    .line 86
    iget v3, p0, LI2/c;->p:F

    .line 87
    .line 88
    iget-object v4, p0, LI2/c;->N:Landroid/view/animation/LinearInterpolator;

    .line 89
    .line 90
    invoke-static {v2, v3, p1, v4}, LI2/c;->f(FFFLandroid/animation/TimeInterpolator;)F

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    iput v2, p0, LI2/c;->q:F

    .line 95
    .line 96
    iget v2, p0, LI2/c;->m:F

    .line 97
    .line 98
    iget v3, p0, LI2/c;->n:F

    .line 99
    .line 100
    iget-object v4, p0, LI2/c;->N:Landroid/view/animation/LinearInterpolator;

    .line 101
    .line 102
    invoke-static {v2, v3, p1, v4}, LI2/c;->f(FFFLandroid/animation/TimeInterpolator;)F

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    iput v2, p0, LI2/c;->r:F

    .line 107
    .line 108
    invoke-virtual {p0, p1}, LI2/c;->m(F)V

    .line 109
    .line 110
    .line 111
    sub-float v2, v0, p1

    .line 112
    .line 113
    sget-object v3, Lt2/a;->b:Lc0/a;

    .line 114
    .line 115
    invoke-static {v1, v0, v2, v3}, LI2/c;->f(FFFLandroid/animation/TimeInterpolator;)F

    .line 116
    .line 117
    .line 118
    sget-object v2, LO/S;->a:Ljava/util/WeakHashMap;

    .line 119
    .line 120
    iget-object v2, p0, LI2/c;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 121
    .line 122
    invoke-virtual {v2}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 123
    .line 124
    .line 125
    invoke-static {v0, v1, p1, v3}, LI2/c;->f(FFFLandroid/animation/TimeInterpolator;)F

    .line 126
    .line 127
    .line 128
    invoke-virtual {v2}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 129
    .line 130
    .line 131
    iget-object v0, p0, LI2/c;->l:Landroid/content/res/ColorStateList;

    .line 132
    .line 133
    iget-object v4, p0, LI2/c;->k:Landroid/content/res/ColorStateList;

    .line 134
    .line 135
    iget-object v5, p0, LI2/c;->L:Landroid/text/TextPaint;

    .line 136
    .line 137
    if-eq v0, v4, :cond_2

    .line 138
    .line 139
    invoke-virtual {p0, v4}, LI2/c;->e(Landroid/content/res/ColorStateList;)I

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    iget-object v4, p0, LI2/c;->l:Landroid/content/res/ColorStateList;

    .line 144
    .line 145
    invoke-virtual {p0, v4}, LI2/c;->e(Landroid/content/res/ColorStateList;)I

    .line 146
    .line 147
    .line 148
    move-result v4

    .line 149
    invoke-static {v0, p1, v4}, LI2/c;->a(IFI)I

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    invoke-virtual {v5, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 154
    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_2
    invoke-virtual {p0, v0}, LI2/c;->e(Landroid/content/res/ColorStateList;)I

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    invoke-virtual {v5, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 162
    .line 163
    .line 164
    :goto_1
    iget v0, p0, LI2/c;->T:F

    .line 165
    .line 166
    iget v4, p0, LI2/c;->U:F

    .line 167
    .line 168
    cmpl-float v6, v0, v4

    .line 169
    .line 170
    if-eqz v6, :cond_3

    .line 171
    .line 172
    invoke-static {v4, v0, p1, v3}, LI2/c;->f(FFFLandroid/animation/TimeInterpolator;)F

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    invoke-virtual {v5, v0}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    .line 177
    .line 178
    .line 179
    goto :goto_2

    .line 180
    :cond_3
    invoke-virtual {v5, v0}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    .line 181
    .line 182
    .line 183
    :goto_2
    iget v0, p0, LI2/c;->P:F

    .line 184
    .line 185
    invoke-static {v1, v0, p1}, Lt2/a;->a(FFF)F

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    iput v0, p0, LI2/c;->G:F

    .line 190
    .line 191
    iget v0, p0, LI2/c;->Q:F

    .line 192
    .line 193
    invoke-static {v1, v0, p1}, Lt2/a;->a(FFF)F

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    iput v0, p0, LI2/c;->H:F

    .line 198
    .line 199
    iget v0, p0, LI2/c;->R:F

    .line 200
    .line 201
    invoke-static {v1, v0, p1}, Lt2/a;->a(FFF)F

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    iput v0, p0, LI2/c;->I:F

    .line 206
    .line 207
    iget-object v0, p0, LI2/c;->S:Landroid/content/res/ColorStateList;

    .line 208
    .line 209
    invoke-virtual {p0, v0}, LI2/c;->e(Landroid/content/res/ColorStateList;)I

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    const/4 v1, 0x0

    .line 214
    invoke-static {v1, p1, v0}, LI2/c;->a(IFI)I

    .line 215
    .line 216
    .line 217
    move-result p1

    .line 218
    iget v0, p0, LI2/c;->G:F

    .line 219
    .line 220
    iget v1, p0, LI2/c;->H:F

    .line 221
    .line 222
    iget v3, p0, LI2/c;->I:F

    .line 223
    .line 224
    invoke-virtual {v5, v0, v1, v3, p1}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v2}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 228
    .line 229
    .line 230
    :cond_4
    return-void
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

.method public final m(F)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, LI2/c;->c(FZ)V

    .line 3
    .line 4
    .line 5
    sget-object p1, LO/S;->a:Ljava/util/WeakHashMap;

    .line 6
    .line 7
    iget-object p1, p0, LI2/c;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 10
    .line 11
    .line 12
    return-void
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

.method public final n(Landroid/graphics/Typeface;)V
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, LI2/c;->k(Landroid/graphics/Typeface;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, LI2/c;->x:Landroid/graphics/Typeface;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eq v1, p1, :cond_1

    .line 9
    .line 10
    iput-object p1, p0, LI2/c;->x:Landroid/graphics/Typeface;

    .line 11
    .line 12
    iget-object v1, p0, LI2/c;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-static {v1, p1}, Lc2/a;->P(Landroid/content/res/Configuration;Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, LI2/c;->w:Landroid/graphics/Typeface;

    .line 31
    .line 32
    if-nez p1, :cond_0

    .line 33
    .line 34
    iget-object p1, p0, LI2/c;->x:Landroid/graphics/Typeface;

    .line 35
    .line 36
    :cond_0
    iput-object p1, p0, LI2/c;->v:Landroid/graphics/Typeface;

    .line 37
    .line 38
    const/4 p1, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 p1, 0x0

    .line 41
    :goto_0
    if-nez v0, :cond_3

    .line 42
    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    return-void

    .line 47
    :cond_3
    :goto_1
    invoke-virtual {p0, v2}, LI2/c;->i(Z)V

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
