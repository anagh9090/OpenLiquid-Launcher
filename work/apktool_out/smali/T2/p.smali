.class public final LT2/p;
.super LT2/q;
.source "SourceFile"


# instance fields
.field public final e:LT2/k;

.field public final f:LT2/a;

.field public final g:LT2/l;

.field public final h:LT2/b;

.field public final i:LT2/c;

.field public final j:LT2/m;

.field public final k:LR0/f;

.field public l:Z

.field public m:Z

.field public n:J

.field public o:Landroid/graphics/drawable/StateListDrawable;

.field public p:LP2/g;

.field public q:Landroid/view/accessibility/AccessibilityManager;

.field public r:Landroid/animation/ValueAnimator;

.field public s:Landroid/animation/ValueAnimator;


# direct methods
.method public constructor <init>(Lcom/google/android/material/textfield/TextInputLayout;I)V
    .locals 1

    .line 1
    invoke-direct {p0, p1, p2}, LT2/q;-><init>(Lcom/google/android/material/textfield/TextInputLayout;I)V

    .line 2
    .line 3
    .line 4
    new-instance p2, LT2/k;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p2, p0, v0}, LT2/k;-><init>(LT2/q;I)V

    .line 8
    .line 9
    .line 10
    iput-object p2, p0, LT2/p;->e:LT2/k;

    .line 11
    .line 12
    new-instance p2, LT2/a;

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-direct {p2, v0, p0}, LT2/a;-><init>(ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iput-object p2, p0, LT2/p;->f:LT2/a;

    .line 19
    .line 20
    new-instance p2, LT2/l;

    .line 21
    .line 22
    invoke-direct {p2, p0, p1}, LT2/l;-><init>(LT2/p;Lcom/google/android/material/textfield/TextInputLayout;)V

    .line 23
    .line 24
    .line 25
    iput-object p2, p0, LT2/p;->g:LT2/l;

    .line 26
    .line 27
    new-instance p1, LT2/b;

    .line 28
    .line 29
    const/4 p2, 0x1

    .line 30
    invoke-direct {p1, p0, p2}, LT2/b;-><init>(LT2/q;I)V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, LT2/p;->h:LT2/b;

    .line 34
    .line 35
    new-instance p1, LT2/c;

    .line 36
    .line 37
    invoke-direct {p1, p0, p2}, LT2/c;-><init>(LT2/q;I)V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, LT2/p;->i:LT2/c;

    .line 41
    .line 42
    new-instance p1, LT2/m;

    .line 43
    .line 44
    const/4 p2, 0x0

    .line 45
    invoke-direct {p1, p2, p0}, LT2/m;-><init>(ILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iput-object p1, p0, LT2/p;->j:LT2/m;

    .line 49
    .line 50
    new-instance p1, LR0/f;

    .line 51
    .line 52
    const/16 p2, 0x11

    .line 53
    .line 54
    invoke-direct {p1, p2, p0}, LR0/f;-><init>(ILjava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iput-object p1, p0, LT2/p;->k:LR0/f;

    .line 58
    .line 59
    const/4 p1, 0x0

    .line 60
    iput-boolean p1, p0, LT2/p;->l:Z

    .line 61
    .line 62
    iput-boolean p1, p0, LT2/p;->m:Z

    .line 63
    .line 64
    const-wide p1, 0x7fffffffffffffffL

    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    iput-wide p1, p0, LT2/p;->n:J

    .line 70
    .line 71
    return-void
    .line 72
    .line 73
.end method

.method public static d(LT2/p;Landroid/widget/AutoCompleteTextView;)V
    .locals 7

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    iget-wide v2, p0, LT2/p;->n:J

    .line 15
    .line 16
    sub-long/2addr v0, v2

    .line 17
    const-wide/16 v2, 0x0

    .line 18
    .line 19
    const/4 v4, 0x1

    .line 20
    const/4 v5, 0x0

    .line 21
    cmp-long v6, v0, v2

    .line 22
    .line 23
    if-ltz v6, :cond_2

    .line 24
    .line 25
    const-wide/16 v2, 0x12c

    .line 26
    .line 27
    cmp-long v6, v0, v2

    .line 28
    .line 29
    if-lez v6, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v0, 0x0

    .line 33
    goto :goto_1

    .line 34
    :cond_2
    :goto_0
    const/4 v0, 0x1

    .line 35
    :goto_1
    if-eqz v0, :cond_3

    .line 36
    .line 37
    iput-boolean v5, p0, LT2/p;->l:Z

    .line 38
    .line 39
    :cond_3
    iget-boolean v0, p0, LT2/p;->l:Z

    .line 40
    .line 41
    if-nez v0, :cond_5

    .line 42
    .line 43
    iget-boolean v0, p0, LT2/p;->m:Z

    .line 44
    .line 45
    xor-int/2addr v0, v4

    .line 46
    invoke-virtual {p0, v0}, LT2/p;->i(Z)V

    .line 47
    .line 48
    .line 49
    iget-boolean p0, p0, LT2/p;->m:Z

    .line 50
    .line 51
    if-eqz p0, :cond_4

    .line 52
    .line 53
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Landroid/widget/AutoCompleteTextView;->showDropDown()V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_4
    invoke-virtual {p1}, Landroid/widget/AutoCompleteTextView;->dismissDropDown()V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_5
    iput-boolean v5, p0, LT2/p;->l:Z

    .line 65
    .line 66
    return-void
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
.end method

.method public static h(Landroid/widget/EditText;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/widget/TextView;->getKeyListener()Landroid/text/method/KeyListener;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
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


# virtual methods
.method public final a()V
    .locals 7

    .line 1
    const/4 v0, 0x2

    .line 2
    iget-object v1, p0, LT2/q;->b:Landroid/content/Context;

    .line 3
    .line 4
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    const v3, 0x7f0702b6

    .line 9
    .line 10
    .line 11
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    int-to-float v2, v2

    .line 16
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    const v4, 0x7f070273

    .line 21
    .line 22
    .line 23
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    int-to-float v3, v3

    .line 28
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    const v5, 0x7f070275

    .line 33
    .line 34
    .line 35
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    invoke-virtual {p0, v2, v2, v3, v4}, LT2/p;->g(FFFI)LP2/g;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    const/4 v6, 0x0

    .line 44
    invoke-virtual {p0, v6, v2, v3, v4}, LT2/p;->g(FFFI)LP2/g;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    iput-object v5, p0, LT2/p;->p:LP2/g;

    .line 49
    .line 50
    new-instance v3, Landroid/graphics/drawable/StateListDrawable;

    .line 51
    .line 52
    invoke-direct {v3}, Landroid/graphics/drawable/StateListDrawable;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-object v3, p0, LT2/p;->o:Landroid/graphics/drawable/StateListDrawable;

    .line 56
    .line 57
    const v4, 0x10100aa

    .line 58
    .line 59
    .line 60
    filled-new-array {v4}, [I

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-virtual {v3, v4, v5}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    .line 65
    .line 66
    .line 67
    iget-object v3, p0, LT2/p;->o:Landroid/graphics/drawable/StateListDrawable;

    .line 68
    .line 69
    const/4 v4, 0x0

    .line 70
    new-array v4, v4, [I

    .line 71
    .line 72
    invoke-virtual {v3, v4, v2}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    .line 73
    .line 74
    .line 75
    iget v2, p0, LT2/q;->d:I

    .line 76
    .line 77
    if-nez v2, :cond_0

    .line 78
    .line 79
    const v2, 0x7f08018f

    .line 80
    .line 81
    .line 82
    :cond_0
    iget-object v3, p0, LT2/q;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 83
    .line 84
    invoke-virtual {v3, v2}, Lcom/google/android/material/textfield/TextInputLayout;->setEndIconDrawable(I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v3}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    const v4, 0x7f1200b3

    .line 92
    .line 93
    .line 94
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-virtual {v3, v2}, Lcom/google/android/material/textfield/TextInputLayout;->setEndIconContentDescription(Ljava/lang/CharSequence;)V

    .line 99
    .line 100
    .line 101
    new-instance v2, LT2/n;

    .line 102
    .line 103
    invoke-direct {v2, p0}, LT2/n;-><init>(LT2/p;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v3, v2}, Lcom/google/android/material/textfield/TextInputLayout;->setEndIconOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 107
    .line 108
    .line 109
    iget-object v2, v3, Lcom/google/android/material/textfield/TextInputLayout;->l0:Ljava/util/LinkedHashSet;

    .line 110
    .line 111
    iget-object v4, p0, LT2/p;->h:LT2/b;

    .line 112
    .line 113
    invoke-virtual {v2, v4}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    iget-object v2, v3, Lcom/google/android/material/textfield/TextInputLayout;->o:Landroid/widget/EditText;

    .line 117
    .line 118
    if-eqz v2, :cond_1

    .line 119
    .line 120
    invoke-virtual {v4, v3}, LT2/b;->a(Lcom/google/android/material/textfield/TextInputLayout;)V

    .line 121
    .line 122
    .line 123
    :cond_1
    iget-object v2, v3, Lcom/google/android/material/textfield/TextInputLayout;->p0:Ljava/util/LinkedHashSet;

    .line 124
    .line 125
    iget-object v4, p0, LT2/p;->i:LT2/c;

    .line 126
    .line 127
    invoke-virtual {v2, v4}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    new-array v2, v0, [F

    .line 131
    .line 132
    fill-array-data v2, :array_0

    .line 133
    .line 134
    .line 135
    invoke-static {v2}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    sget-object v4, Lt2/a;->a:Landroid/view/animation/LinearInterpolator;

    .line 140
    .line 141
    invoke-virtual {v2, v4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 142
    .line 143
    .line 144
    const/16 v5, 0x43

    .line 145
    .line 146
    int-to-long v5, v5

    .line 147
    invoke-virtual {v2, v5, v6}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 148
    .line 149
    .line 150
    new-instance v5, LI3/a;

    .line 151
    .line 152
    invoke-direct {v5, v0, p0}, LI3/a;-><init>(ILjava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v2, v5}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 156
    .line 157
    .line 158
    iput-object v2, p0, LT2/p;->s:Landroid/animation/ValueAnimator;

    .line 159
    .line 160
    new-array v2, v0, [F

    .line 161
    .line 162
    fill-array-data v2, :array_1

    .line 163
    .line 164
    .line 165
    invoke-static {v2}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    invoke-virtual {v2, v4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 170
    .line 171
    .line 172
    const/16 v4, 0x32

    .line 173
    .line 174
    int-to-long v4, v4

    .line 175
    invoke-virtual {v2, v4, v5}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 176
    .line 177
    .line 178
    new-instance v4, LI3/a;

    .line 179
    .line 180
    invoke-direct {v4, v0, p0}, LI3/a;-><init>(ILjava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v2, v4}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 184
    .line 185
    .line 186
    iput-object v2, p0, LT2/p;->r:Landroid/animation/ValueAnimator;

    .line 187
    .line 188
    new-instance v0, LB0/l;

    .line 189
    .line 190
    const/4 v4, 0x5

    .line 191
    invoke-direct {v0, v4, p0}, LB0/l;-><init>(ILjava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v2, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 195
    .line 196
    .line 197
    const-string v0, "accessibility"

    .line 198
    .line 199
    invoke-virtual {v1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    check-cast v0, Landroid/view/accessibility/AccessibilityManager;

    .line 204
    .line 205
    iput-object v0, p0, LT2/p;->q:Landroid/view/accessibility/AccessibilityManager;

    .line 206
    .line 207
    iget-object v0, p0, LT2/p;->j:LT2/m;

    .line 208
    .line 209
    invoke-virtual {v3, v0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {p0}, LT2/p;->f()V

    .line 213
    .line 214
    .line 215
    return-void

    .line 216
    nop

    .line 217
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    :array_1
    .array-data 4
        0x3f800000    # 1.0f
        0x0
    .end array-data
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

.method public final b(I)Z
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    const/4 p1, 0x0

    .line 6
    return p1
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

.method public final e(Landroid/widget/AutoCompleteTextView;)V
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-static {p1}, LT2/p;->h(Landroid/widget/EditText;)Z

    .line 5
    .line 6
    .line 7
    move-result v3

    .line 8
    if-eqz v3, :cond_0

    .line 9
    .line 10
    goto/16 :goto_0

    .line 11
    .line 12
    :cond_0
    iget-object v3, p0, LT2/q;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 13
    .line 14
    invoke-virtual {v3}, Lcom/google/android/material/textfield/TextInputLayout;->getBoxBackgroundMode()I

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    invoke-virtual {v3}, Lcom/google/android/material/textfield/TextInputLayout;->getBoxBackground()LP2/g;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    const v6, 0x7f040101

    .line 23
    .line 24
    .line 25
    invoke-static {v6, p1}, Le5/b;->t(ILandroid/view/View;)I

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    new-array v7, v2, [I

    .line 30
    .line 31
    new-array v8, v1, [[I

    .line 32
    .line 33
    const v9, 0x10100a7

    .line 34
    .line 35
    .line 36
    filled-new-array {v9}, [I

    .line 37
    .line 38
    .line 39
    move-result-object v9

    .line 40
    aput-object v9, v8, v2

    .line 41
    .line 42
    aput-object v7, v8, v0

    .line 43
    .line 44
    const v7, 0x3dcccccd    # 0.1f

    .line 45
    .line 46
    .line 47
    if-ne v4, v1, :cond_1

    .line 48
    .line 49
    const v3, 0x7f04011f

    .line 50
    .line 51
    .line 52
    invoke-static {v3, p1}, Le5/b;->t(ILandroid/view/View;)I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    new-instance v4, LP2/g;

    .line 57
    .line 58
    iget-object v9, v5, LP2/g;->k:LP2/f;

    .line 59
    .line 60
    iget-object v9, v9, LP2/f;->a:LP2/k;

    .line 61
    .line 62
    invoke-direct {v4, v9}, LP2/g;-><init>(LP2/k;)V

    .line 63
    .line 64
    .line 65
    invoke-static {v6, v7, v3}, Le5/b;->C(IFI)I

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    filled-new-array {v6, v2}, [I

    .line 70
    .line 71
    .line 72
    move-result-object v7

    .line 73
    new-instance v9, Landroid/content/res/ColorStateList;

    .line 74
    .line 75
    invoke-direct {v9, v8, v7}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v4, v9}, LP2/g;->k(Landroid/content/res/ColorStateList;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v4, v3}, LP2/g;->setTint(I)V

    .line 82
    .line 83
    .line 84
    filled-new-array {v6, v3}, [I

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    new-instance v6, Landroid/content/res/ColorStateList;

    .line 89
    .line 90
    invoke-direct {v6, v8, v3}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 91
    .line 92
    .line 93
    new-instance v3, LP2/g;

    .line 94
    .line 95
    iget-object v7, v5, LP2/g;->k:LP2/f;

    .line 96
    .line 97
    iget-object v7, v7, LP2/f;->a:LP2/k;

    .line 98
    .line 99
    invoke-direct {v3, v7}, LP2/g;-><init>(LP2/k;)V

    .line 100
    .line 101
    .line 102
    const/4 v7, -0x1

    .line 103
    invoke-virtual {v3, v7}, LP2/g;->setTint(I)V

    .line 104
    .line 105
    .line 106
    new-instance v7, Landroid/graphics/drawable/RippleDrawable;

    .line 107
    .line 108
    invoke-direct {v7, v6, v4, v3}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 109
    .line 110
    .line 111
    new-array v1, v1, [Landroid/graphics/drawable/Drawable;

    .line 112
    .line 113
    aput-object v7, v1, v2

    .line 114
    .line 115
    aput-object v5, v1, v0

    .line 116
    .line 117
    new-instance v0, Landroid/graphics/drawable/LayerDrawable;

    .line 118
    .line 119
    invoke-direct {v0, v1}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    .line 120
    .line 121
    .line 122
    sget-object v1, LO/S;->a:Ljava/util/WeakHashMap;

    .line 123
    .line 124
    invoke-virtual {p1, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 125
    .line 126
    .line 127
    return-void

    .line 128
    :cond_1
    if-ne v4, v0, :cond_2

    .line 129
    .line 130
    invoke-virtual {v3}, Lcom/google/android/material/textfield/TextInputLayout;->getBoxBackgroundColor()I

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    invoke-static {v6, v7, v0}, Le5/b;->C(IFI)I

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    filled-new-array {v1, v0}, [I

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    new-instance v1, Landroid/content/res/ColorStateList;

    .line 143
    .line 144
    invoke-direct {v1, v8, v0}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 145
    .line 146
    .line 147
    new-instance v0, Landroid/graphics/drawable/RippleDrawable;

    .line 148
    .line 149
    invoke-direct {v0, v1, v5, v5}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 150
    .line 151
    .line 152
    sget-object v1, LO/S;->a:Ljava/util/WeakHashMap;

    .line 153
    .line 154
    invoke-virtual {p1, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 155
    .line 156
    .line 157
    :cond_2
    :goto_0
    return-void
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

.method public final f()V
    .locals 3

    .line 1
    iget-object v0, p0, LT2/p;->q:Landroid/view/accessibility/AccessibilityManager;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LT2/q;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v1, LO/S;->a:Ljava/util/WeakHashMap;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, LT2/p;->q:Landroid/view/accessibility/AccessibilityManager;

    .line 18
    .line 19
    new-instance v1, LP/b;

    .line 20
    .line 21
    iget-object v2, p0, LT2/p;->k:LR0/f;

    .line 22
    .line 23
    invoke-direct {v1, v2}, LP/b;-><init>(LR0/f;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/view/accessibility/AccessibilityManager;->addTouchExplorationStateChangeListener(Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;)Z

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final g(FFFI)LP2/g;
    .locals 13

    .line 1
    const/4 v1, 0x0

    .line 2
    new-instance v2, LP2/i;

    .line 3
    .line 4
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    .line 7
    new-instance v3, LP2/i;

    .line 8
    .line 9
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v4, LP2/i;

    .line 13
    .line 14
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 15
    .line 16
    .line 17
    new-instance v5, LP2/i;

    .line 18
    .line 19
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 20
    .line 21
    .line 22
    new-instance v6, LP2/e;

    .line 23
    .line 24
    invoke-direct {v6, v1}, LP2/e;-><init>(I)V

    .line 25
    .line 26
    .line 27
    new-instance v7, LP2/e;

    .line 28
    .line 29
    invoke-direct {v7, v1}, LP2/e;-><init>(I)V

    .line 30
    .line 31
    .line 32
    new-instance v8, LP2/e;

    .line 33
    .line 34
    invoke-direct {v8, v1}, LP2/e;-><init>(I)V

    .line 35
    .line 36
    .line 37
    new-instance v9, LP2/e;

    .line 38
    .line 39
    invoke-direct {v9, v1}, LP2/e;-><init>(I)V

    .line 40
    .line 41
    .line 42
    new-instance v10, LP2/a;

    .line 43
    .line 44
    invoke-direct {v10, p1}, LP2/a;-><init>(F)V

    .line 45
    .line 46
    .line 47
    new-instance v11, LP2/a;

    .line 48
    .line 49
    invoke-direct {v11, p1}, LP2/a;-><init>(F)V

    .line 50
    .line 51
    .line 52
    new-instance p1, LP2/a;

    .line 53
    .line 54
    invoke-direct {p1, p2}, LP2/a;-><init>(F)V

    .line 55
    .line 56
    .line 57
    new-instance v12, LP2/a;

    .line 58
    .line 59
    invoke-direct {v12, p2}, LP2/a;-><init>(F)V

    .line 60
    .line 61
    .line 62
    new-instance v0, LP2/k;

    .line 63
    .line 64
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 65
    .line 66
    .line 67
    iput-object v2, v0, LP2/k;->a:Le2/e;

    .line 68
    .line 69
    iput-object v3, v0, LP2/k;->b:Le2/e;

    .line 70
    .line 71
    iput-object v4, v0, LP2/k;->c:Le2/e;

    .line 72
    .line 73
    iput-object v5, v0, LP2/k;->d:Le2/e;

    .line 74
    .line 75
    iput-object v10, v0, LP2/k;->e:LP2/c;

    .line 76
    .line 77
    iput-object v11, v0, LP2/k;->f:LP2/c;

    .line 78
    .line 79
    iput-object v12, v0, LP2/k;->g:LP2/c;

    .line 80
    .line 81
    iput-object p1, v0, LP2/k;->h:LP2/c;

    .line 82
    .line 83
    iput-object v6, v0, LP2/k;->i:LP2/e;

    .line 84
    .line 85
    iput-object v7, v0, LP2/k;->j:LP2/e;

    .line 86
    .line 87
    iput-object v8, v0, LP2/k;->k:LP2/e;

    .line 88
    .line 89
    iput-object v9, v0, LP2/k;->l:LP2/e;

    .line 90
    .line 91
    sget-object p1, LP2/g;->G:Landroid/graphics/Paint;

    .line 92
    .line 93
    const-class p1, LP2/g;

    .line 94
    .line 95
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    iget-object v2, p0, LT2/q;->b:Landroid/content/Context;

    .line 100
    .line 101
    const v3, 0x7f04011f

    .line 102
    .line 103
    .line 104
    invoke-static {v3, v2, p1}, Le2/e;->L(ILandroid/content/Context;Ljava/lang/String;)I

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    new-instance v3, LP2/g;

    .line 109
    .line 110
    invoke-direct {v3}, LP2/g;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v3, v2}, LP2/g;->i(Landroid/content/Context;)V

    .line 114
    .line 115
    .line 116
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {v3, p1}, LP2/g;->k(Landroid/content/res/ColorStateList;)V

    .line 121
    .line 122
    .line 123
    move/from16 p1, p3

    .line 124
    .line 125
    invoke-virtual {v3, p1}, LP2/g;->j(F)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v3, v0}, LP2/g;->setShapeAppearanceModel(LP2/k;)V

    .line 129
    .line 130
    .line 131
    iget-object p1, v3, LP2/g;->k:LP2/f;

    .line 132
    .line 133
    iget-object v0, p1, LP2/f;->g:Landroid/graphics/Rect;

    .line 134
    .line 135
    if-nez v0, :cond_0

    .line 136
    .line 137
    new-instance v0, Landroid/graphics/Rect;

    .line 138
    .line 139
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 140
    .line 141
    .line 142
    iput-object v0, p1, LP2/f;->g:Landroid/graphics/Rect;

    .line 143
    .line 144
    :cond_0
    iget-object p1, v3, LP2/g;->k:LP2/f;

    .line 145
    .line 146
    iget-object p1, p1, LP2/f;->g:Landroid/graphics/Rect;

    .line 147
    .line 148
    move/from16 v0, p4

    .line 149
    .line 150
    invoke-virtual {p1, v1, v0, v1, v0}, Landroid/graphics/Rect;->set(IIII)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v3}, LP2/g;->invalidateSelf()V

    .line 154
    .line 155
    .line 156
    return-object v3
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

.method public final i(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LT2/p;->m:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, LT2/p;->m:Z

    .line 6
    .line 7
    iget-object p1, p0, LT2/p;->s:Landroid/animation/ValueAnimator;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->cancel()V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, LT2/p;->r:Landroid/animation/ValueAnimator;

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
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
