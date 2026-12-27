.class public abstract LI3/d;
.super Landroidx/core/widget/NestedScrollView;
.source "SourceFile"


# instance fields
.field public Q:Z

.field public R:F

.field public S:Z

.field public T:J

.field public U:I

.field public V:Landroid/view/animation/Interpolator;

.field public W:Landroid/view/View;

.field public a0:F

.field public b0:I

.field public c0:I

.field public final d0:Landroid/graphics/Rect;

.field public e0:LI3/b;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/core/widget/NestedScrollView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    .line 4
    .line 5
    new-instance v1, Landroid/graphics/Rect;

    .line 6
    .line 7
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v1, p0, LI3/d;->d0:Landroid/graphics/Rect;

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    invoke-virtual {p0, v1}, Landroid/view/View;->setOverScrollMode(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v0}, Landroid/view/View;->setHorizontalScrollBarEnabled(Z)V

    .line 20
    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    invoke-virtual {p0, v2}, Landroidx/core/widget/NestedScrollView;->setFillViewport(Z)V

    .line 24
    .line 25
    .line 26
    sget-object v3, Lcom/anagh/openliquid/g;->d:[I

    .line 27
    .line 28
    invoke-virtual {p1, p2, v3, v0, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const/high16 p2, 0x40800000    # 4.0f

    .line 33
    .line 34
    invoke-virtual {p1, v2, p2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    iput p2, p0, LI3/d;->R:F

    .line 39
    .line 40
    const/4 p2, 0x3

    .line 41
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    if-ne p2, v2, :cond_0

    .line 46
    .line 47
    const/4 p2, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/4 p2, 0x0

    .line 50
    :goto_0
    iput-boolean p2, p0, LI3/d;->Q:Z

    .line 51
    .line 52
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    iput-boolean p2, p0, LI3/d;->S:Z

    .line 57
    .line 58
    const/16 p2, 0x190

    .line 59
    .line 60
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    int-to-long v0, p2

    .line 65
    iput-wide v0, p0, LI3/d;->T:J

    .line 66
    .line 67
    const/4 p2, 0x4

    .line 68
    const/16 v0, 0x14

    .line 69
    .line 70
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 71
    .line 72
    .line 73
    move-result p2

    .line 74
    iput p2, p0, LI3/d;->U:I

    .line 75
    .line 76
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 77
    .line 78
    .line 79
    iget-boolean p1, p0, LI3/d;->S:Z

    .line 80
    .line 81
    if-eqz p1, :cond_1

    .line 82
    .line 83
    new-instance p1, LA3/g;

    .line 84
    .line 85
    const/4 p2, 0x2

    .line 86
    invoke-direct {p1, p2}, LA3/g;-><init>(I)V

    .line 87
    .line 88
    .line 89
    iput-object p1, p0, LI3/d;->V:Landroid/view/animation/Interpolator;

    .line 90
    .line 91
    :cond_1
    return-void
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
.method public final canScrollHorizontally(I)Z
    .locals 0

    .line 1
    iget-boolean p1, p0, LI3/d;->Q:Z

    .line 2
    .line 3
    return p1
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

.method public final canScrollVertically(I)Z
    .locals 0

    .line 1
    iget-boolean p1, p0, LI3/d;->Q:Z

    .line 2
    .line 3
    xor-int/lit8 p1, p1, 0x1

    .line 4
    .line 5
    return p1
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

.method public getBounceDelay()J
    .locals 2

    .line 1
    iget-wide v0, p0, LI3/d;->T:J

    .line 2
    .line 3
    return-wide v0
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

.method public getDamping()F
    .locals 1

    .line 1
    iget v0, p0, LI3/d;->R:F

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

.method public getTriggerOverScrollThreshold()I
    .locals 1

    .line 1
    iget v0, p0, LI3/d;->U:I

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

.method public final onFinishInflate()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/widget/FrameLayout;->onFinishInflate()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-lez v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LI3/d;->W:Landroid/view/View;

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
.end method

.method public final onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    goto :goto_2

    .line 11
    :cond_0
    iget-boolean v0, p0, LI3/d;->Q:Z

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    iget v0, p0, LI3/d;->a0:F

    .line 20
    .line 21
    sub-float/2addr p1, v0

    .line 22
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    iget v0, p0, LI3/d;->U:I

    .line 27
    .line 28
    int-to-float v0, v0

    .line 29
    cmpl-float p1, p1, v0

    .line 30
    .line 31
    if-ltz p1, :cond_2

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    iget v0, p0, LI3/d;->a0:F

    .line 39
    .line 40
    sub-float/2addr p1, v0

    .line 41
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    iget v0, p0, LI3/d;->U:I

    .line 46
    .line 47
    int-to-float v0, v0

    .line 48
    cmpl-float p1, p1, v0

    .line 49
    .line 50
    if-ltz p1, :cond_2

    .line 51
    .line 52
    :goto_0
    const/4 p1, 0x1

    .line 53
    return p1

    .line 54
    :cond_2
    const/4 p1, 0x0

    .line 55
    return p1

    .line 56
    :cond_3
    iget-boolean v0, p0, LI3/d;->Q:Z

    .line 57
    .line 58
    if-eqz v0, :cond_4

    .line 59
    .line 60
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    goto :goto_1

    .line 65
    :cond_4
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    :goto_1
    iput v0, p0, LI3/d;->a0:F

    .line 70
    .line 71
    :goto_2
    invoke-super {p0, p1}, Landroidx/core/widget/NestedScrollView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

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

.method public final onMeasure(II)V
    .locals 6

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/core/widget/NestedScrollView;->onMeasure(II)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-lez p1, :cond_3

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-gtz p2, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    instance-of v2, v1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 31
    .line 32
    if-eqz v2, :cond_3

    .line 33
    .line 34
    check-cast v1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginStart()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    iget v3, v1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 41
    .line 42
    invoke-virtual {v1}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginEnd()I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    iget v1, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 47
    .line 48
    if-nez v2, :cond_1

    .line 49
    .line 50
    if-nez v3, :cond_1

    .line 51
    .line 52
    if-nez v4, :cond_1

    .line 53
    .line 54
    if-eqz v1, :cond_3

    .line 55
    .line 56
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    if-gt p2, v5, :cond_2

    .line 61
    .line 62
    add-int/2addr v2, v4

    .line 63
    sub-int/2addr v0, v2

    .line 64
    add-int/2addr v3, v1

    .line 65
    sub-int/2addr p2, v3

    .line 66
    goto :goto_0

    .line 67
    :cond_2
    add-int/2addr v3, v1

    .line 68
    add-int/2addr p2, v3

    .line 69
    :goto_0
    const/high16 v1, 0x40000000    # 2.0f

    .line 70
    .line 71
    invoke-static {v0, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    invoke-static {p2, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    invoke-virtual {p1, v0, p2}, Landroid/view/View;->measure(II)V

    .line 80
    .line 81
    .line 82
    :cond_3
    :goto_1
    return-void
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
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 14

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object v3, p0, LI3/d;->W:Landroid/view/View;

    .line 5
    .line 6
    if-nez v3, :cond_0

    .line 7
    .line 8
    invoke-super {p0, p1}, Landroidx/core/widget/NestedScrollView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1

    .line 13
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    iget-object v4, p0, LI3/d;->d0:Landroid/graphics/Rect;

    .line 18
    .line 19
    if-eq v3, v1, :cond_16

    .line 20
    .line 21
    if-eq v3, v0, :cond_1

    .line 22
    .line 23
    const/4 v5, 0x3

    .line 24
    if-eq v3, v5, :cond_17

    .line 25
    .line 26
    goto/16 :goto_e

    .line 27
    .line 28
    :cond_1
    iget-boolean v0, p0, LI3/d;->Q:Z

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    :goto_0
    iget v3, p0, LI3/d;->a0:F

    .line 42
    .line 43
    sub-float/2addr v3, v0

    .line 44
    iget-object v5, p0, LI3/d;->W:Landroid/view/View;

    .line 45
    .line 46
    const/high16 v6, 0x40800000    # 4.0f

    .line 47
    .line 48
    const/4 v7, 0x0

    .line 49
    if-nez v5, :cond_4

    .line 50
    .line 51
    iget v5, p0, LI3/d;->R:F

    .line 52
    .line 53
    cmpl-float v7, v5, v7

    .line 54
    .line 55
    if-lez v7, :cond_b

    .line 56
    .line 57
    :cond_3
    :goto_1
    move v6, v5

    .line 58
    goto/16 :goto_5

    .line 59
    .line 60
    :cond_4
    iget-boolean v8, p0, LI3/d;->Q:Z

    .line 61
    .line 62
    if-eqz v8, :cond_5

    .line 63
    .line 64
    invoke-virtual {v5}, Landroid/view/View;->getMeasuredWidth()I

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    goto :goto_2

    .line 69
    :cond_5
    invoke-virtual {v5}, Landroid/view/View;->getMeasuredHeight()I

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    :goto_2
    if-gtz v5, :cond_6

    .line 74
    .line 75
    iget v5, p0, LI3/d;->R:F

    .line 76
    .line 77
    cmpl-float v7, v5, v7

    .line 78
    .line 79
    if-lez v7, :cond_b

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_6
    iget-boolean v8, p0, LI3/d;->Q:Z

    .line 83
    .line 84
    const/high16 v9, 0x3f800000    # 1.0f

    .line 85
    .line 86
    if-eqz v8, :cond_7

    .line 87
    .line 88
    iget-object v8, p0, LI3/d;->W:Landroid/view/View;

    .line 89
    .line 90
    invoke-virtual {v8}, Landroid/view/View;->getLeft()I

    .line 91
    .line 92
    .line 93
    move-result v8

    .line 94
    invoke-static {v8}, Ljava/lang/Math;->abs(I)I

    .line 95
    .line 96
    .line 97
    move-result v8

    .line 98
    :goto_3
    int-to-float v8, v8

    .line 99
    mul-float v8, v8, v9

    .line 100
    .line 101
    int-to-float v5, v5

    .line 102
    div-float/2addr v8, v5

    .line 103
    goto :goto_4

    .line 104
    :cond_7
    iget-object v8, p0, LI3/d;->W:Landroid/view/View;

    .line 105
    .line 106
    invoke-virtual {v8}, Landroid/view/View;->getTop()I

    .line 107
    .line 108
    .line 109
    move-result v8

    .line 110
    invoke-static {v8}, Ljava/lang/Math;->abs(I)I

    .line 111
    .line 112
    .line 113
    move-result v8

    .line 114
    goto :goto_3

    .line 115
    :goto_4
    const v5, 0x3e4ccccd    # 0.2f

    .line 116
    .line 117
    .line 118
    add-float/2addr v8, v5

    .line 119
    iget-boolean v5, p0, LI3/d;->S:Z

    .line 120
    .line 121
    if-eqz v5, :cond_a

    .line 122
    .line 123
    float-to-double v10, v8

    .line 124
    const-wide/high16 v12, 0x4000000000000000L    # 2.0

    .line 125
    .line 126
    invoke-static {v10, v11, v12, v13}, Ljava/lang/Math;->pow(DD)D

    .line 127
    .line 128
    .line 129
    move-result-wide v10

    .line 130
    double-to-float v5, v10

    .line 131
    sub-float/2addr v9, v5

    .line 132
    const v5, 0x3c23d70a    # 0.01f

    .line 133
    .line 134
    .line 135
    cmpg-float v8, v9, v5

    .line 136
    .line 137
    if-gtz v8, :cond_8

    .line 138
    .line 139
    const v9, 0x3c23d70a    # 0.01f

    .line 140
    .line 141
    .line 142
    :cond_8
    iget v5, p0, LI3/d;->R:F

    .line 143
    .line 144
    div-float/2addr v5, v9

    .line 145
    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    .line 146
    .line 147
    .line 148
    move-result v8

    .line 149
    if-nez v8, :cond_9

    .line 150
    .line 151
    invoke-static {v5}, Ljava/lang/Float;->isInfinite(F)Z

    .line 152
    .line 153
    .line 154
    move-result v8

    .line 155
    if-nez v8, :cond_9

    .line 156
    .line 157
    cmpg-float v8, v5, v7

    .line 158
    .line 159
    if-gtz v8, :cond_3

    .line 160
    .line 161
    :cond_9
    iget v5, p0, LI3/d;->R:F

    .line 162
    .line 163
    cmpl-float v7, v5, v7

    .line 164
    .line 165
    if-lez v7, :cond_b

    .line 166
    .line 167
    goto :goto_1

    .line 168
    :cond_a
    iget v5, p0, LI3/d;->R:F

    .line 169
    .line 170
    cmpl-float v7, v5, v7

    .line 171
    .line 172
    if-lez v7, :cond_b

    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_b
    :goto_5
    div-float/2addr v3, v6

    .line 176
    float-to-int v3, v3

    .line 177
    iput v0, p0, LI3/d;->a0:F

    .line 178
    .line 179
    iget v0, p0, LI3/d;->b0:I

    .line 180
    .line 181
    if-gtz v0, :cond_c

    .line 182
    .line 183
    if-lez v3, :cond_c

    .line 184
    .line 185
    :goto_6
    const/4 v0, 0x0

    .line 186
    goto :goto_7

    .line 187
    :cond_c
    if-ltz v0, :cond_d

    .line 188
    .line 189
    if-gez v3, :cond_d

    .line 190
    .line 191
    goto :goto_6

    .line 192
    :cond_d
    const/4 v0, 0x1

    .line 193
    :goto_7
    iput v3, p0, LI3/d;->b0:I

    .line 194
    .line 195
    if-eqz v0, :cond_1d

    .line 196
    .line 197
    if-eqz v3, :cond_f

    .line 198
    .line 199
    if-gez v3, :cond_f

    .line 200
    .line 201
    iget-boolean v0, p0, LI3/d;->Q:Z

    .line 202
    .line 203
    if-eqz v0, :cond_e

    .line 204
    .line 205
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    if-nez v0, :cond_1d

    .line 210
    .line 211
    goto :goto_8

    .line 212
    :cond_e
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    if-nez v0, :cond_1d

    .line 217
    .line 218
    goto :goto_8

    .line 219
    :cond_f
    iget-boolean v0, p0, LI3/d;->Q:Z

    .line 220
    .line 221
    if-eqz v0, :cond_11

    .line 222
    .line 223
    iget-object v0, p0, LI3/d;->W:Landroid/view/View;

    .line 224
    .line 225
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 226
    .line 227
    .line 228
    move-result v0

    .line 229
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 230
    .line 231
    .line 232
    move-result v5

    .line 233
    sub-int/2addr v0, v5

    .line 234
    if-gez v0, :cond_10

    .line 235
    .line 236
    const/4 v0, 0x0

    .line 237
    :cond_10
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 238
    .line 239
    .line 240
    move-result v5

    .line 241
    if-ne v5, v0, :cond_1d

    .line 242
    .line 243
    goto :goto_8

    .line 244
    :cond_11
    iget-object v0, p0, LI3/d;->W:Landroid/view/View;

    .line 245
    .line 246
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 247
    .line 248
    .line 249
    move-result v0

    .line 250
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 251
    .line 252
    .line 253
    move-result v5

    .line 254
    sub-int/2addr v0, v5

    .line 255
    if-gez v0, :cond_12

    .line 256
    .line 257
    const/4 v0, 0x0

    .line 258
    :cond_12
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 259
    .line 260
    .line 261
    move-result v5

    .line 262
    if-ne v5, v0, :cond_1d

    .line 263
    .line 264
    :goto_8
    invoke-virtual {v4}, Landroid/graphics/Rect;->isEmpty()Z

    .line 265
    .line 266
    .line 267
    move-result v0

    .line 268
    if-eqz v0, :cond_13

    .line 269
    .line 270
    iget-object v0, p0, LI3/d;->W:Landroid/view/View;

    .line 271
    .line 272
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 273
    .line 274
    .line 275
    move-result v0

    .line 276
    iget-object v5, p0, LI3/d;->W:Landroid/view/View;

    .line 277
    .line 278
    invoke-virtual {v5}, Landroid/view/View;->getTop()I

    .line 279
    .line 280
    .line 281
    move-result v5

    .line 282
    iget-object v6, p0, LI3/d;->W:Landroid/view/View;

    .line 283
    .line 284
    invoke-virtual {v6}, Landroid/view/View;->getRight()I

    .line 285
    .line 286
    .line 287
    move-result v6

    .line 288
    iget-object v7, p0, LI3/d;->W:Landroid/view/View;

    .line 289
    .line 290
    invoke-virtual {v7}, Landroid/view/View;->getBottom()I

    .line 291
    .line 292
    .line 293
    move-result v7

    .line 294
    invoke-virtual {v4, v0, v5, v6, v7}, Landroid/graphics/Rect;->set(IIII)V

    .line 295
    .line 296
    .line 297
    :cond_13
    iget-boolean v0, p0, LI3/d;->Q:Z

    .line 298
    .line 299
    if-eqz v0, :cond_14

    .line 300
    .line 301
    iget-object v0, p0, LI3/d;->W:Landroid/view/View;

    .line 302
    .line 303
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 304
    .line 305
    .line 306
    move-result v4

    .line 307
    sub-int/2addr v4, v3

    .line 308
    iget-object v5, p0, LI3/d;->W:Landroid/view/View;

    .line 309
    .line 310
    invoke-virtual {v5}, Landroid/view/View;->getTop()I

    .line 311
    .line 312
    .line 313
    move-result v5

    .line 314
    iget-object v6, p0, LI3/d;->W:Landroid/view/View;

    .line 315
    .line 316
    invoke-virtual {v6}, Landroid/view/View;->getRight()I

    .line 317
    .line 318
    .line 319
    move-result v6

    .line 320
    sub-int/2addr v6, v3

    .line 321
    iget-object v7, p0, LI3/d;->W:Landroid/view/View;

    .line 322
    .line 323
    invoke-virtual {v7}, Landroid/view/View;->getBottom()I

    .line 324
    .line 325
    .line 326
    move-result v7

    .line 327
    invoke-virtual {v0, v4, v5, v6, v7}, Landroid/view/View;->layout(IIII)V

    .line 328
    .line 329
    .line 330
    goto :goto_9

    .line 331
    :cond_14
    iget-object v0, p0, LI3/d;->W:Landroid/view/View;

    .line 332
    .line 333
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 334
    .line 335
    .line 336
    move-result v4

    .line 337
    iget-object v5, p0, LI3/d;->W:Landroid/view/View;

    .line 338
    .line 339
    invoke-virtual {v5}, Landroid/view/View;->getTop()I

    .line 340
    .line 341
    .line 342
    move-result v5

    .line 343
    sub-int/2addr v5, v3

    .line 344
    iget-object v6, p0, LI3/d;->W:Landroid/view/View;

    .line 345
    .line 346
    invoke-virtual {v6}, Landroid/view/View;->getRight()I

    .line 347
    .line 348
    .line 349
    move-result v6

    .line 350
    iget-object v7, p0, LI3/d;->W:Landroid/view/View;

    .line 351
    .line 352
    invoke-virtual {v7}, Landroid/view/View;->getBottom()I

    .line 353
    .line 354
    .line 355
    move-result v7

    .line 356
    sub-int/2addr v7, v3

    .line 357
    invoke-virtual {v0, v4, v5, v6, v7}, Landroid/view/View;->layout(IIII)V

    .line 358
    .line 359
    .line 360
    :goto_9
    iget-object v0, p0, LI3/d;->e0:LI3/b;

    .line 361
    .line 362
    if-eqz v0, :cond_1d

    .line 363
    .line 364
    iget v4, p0, LI3/d;->c0:I

    .line 365
    .line 366
    add-int/2addr v4, v3

    .line 367
    iput v4, p0, LI3/d;->c0:I

    .line 368
    .line 369
    if-gtz v4, :cond_15

    .line 370
    .line 371
    goto :goto_a

    .line 372
    :cond_15
    const/4 v1, 0x0

    .line 373
    :goto_a
    invoke-static {v4}, Ljava/lang/Math;->abs(I)I

    .line 374
    .line 375
    .line 376
    move-result v3

    .line 377
    check-cast v0, LI0/j;

    .line 378
    .line 379
    invoke-virtual {v0, v3, v1, v2}, LI0/j;->j(IZZ)V

    .line 380
    .line 381
    .line 382
    goto/16 :goto_e

    .line 383
    .line 384
    :cond_16
    invoke-super {p0}, Landroid/widget/FrameLayout;->performClick()Z

    .line 385
    .line 386
    .line 387
    :cond_17
    invoke-virtual {v4}, Landroid/graphics/Rect;->isEmpty()Z

    .line 388
    .line 389
    .line 390
    move-result v3

    .line 391
    if-nez v3, :cond_1c

    .line 392
    .line 393
    iget-object v3, p0, LI3/d;->W:Landroid/view/View;

    .line 394
    .line 395
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 396
    .line 397
    .line 398
    move-result-object v3

    .line 399
    iget-boolean v5, p0, LI3/d;->Q:Z

    .line 400
    .line 401
    if-eqz v5, :cond_1a

    .line 402
    .line 403
    sget-object v5, LO/S;->a:Ljava/util/WeakHashMap;

    .line 404
    .line 405
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 406
    .line 407
    .line 408
    move-result v5

    .line 409
    if-ne v5, v1, :cond_19

    .line 410
    .line 411
    invoke-virtual {p0}, Landroid/view/View;->getPaddingEnd()I

    .line 412
    .line 413
    .line 414
    move-result v5

    .line 415
    instance-of v6, v3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 416
    .line 417
    if-eqz v6, :cond_18

    .line 418
    .line 419
    check-cast v3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 420
    .line 421
    invoke-virtual {v3}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginEnd()I

    .line 422
    .line 423
    .line 424
    move-result v3

    .line 425
    goto :goto_b

    .line 426
    :cond_18
    const/4 v3, 0x0

    .line 427
    goto :goto_b

    .line 428
    :cond_19
    invoke-virtual {p0}, Landroid/view/View;->getPaddingStart()I

    .line 429
    .line 430
    .line 431
    move-result v5

    .line 432
    instance-of v6, v3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 433
    .line 434
    if-eqz v6, :cond_18

    .line 435
    .line 436
    check-cast v3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 437
    .line 438
    invoke-virtual {v3}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginStart()I

    .line 439
    .line 440
    .line 441
    move-result v3

    .line 442
    :goto_b
    iget-object v6, p0, LI3/d;->W:Landroid/view/View;

    .line 443
    .line 444
    invoke-virtual {v6}, Landroid/view/View;->getLeft()I

    .line 445
    .line 446
    .line 447
    move-result v7

    .line 448
    sub-int/2addr v7, v5

    .line 449
    sub-int/2addr v7, v3

    .line 450
    int-to-float v7, v7

    .line 451
    iget v8, v4, Landroid/graphics/Rect;->left:I

    .line 452
    .line 453
    sub-int/2addr v8, v5

    .line 454
    sub-int/2addr v8, v3

    .line 455
    int-to-float v3, v8

    .line 456
    new-array v0, v0, [F

    .line 457
    .line 458
    aput v7, v0, v2

    .line 459
    .line 460
    aput v3, v0, v1

    .line 461
    .line 462
    sget-object v1, Landroid/view/View;->TRANSLATION_X:Landroid/util/Property;

    .line 463
    .line 464
    invoke-static {v6, v1, v0}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 465
    .line 466
    .line 467
    move-result-object v0

    .line 468
    goto :goto_d

    .line 469
    :cond_1a
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 470
    .line 471
    .line 472
    move-result v5

    .line 473
    instance-of v6, v3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 474
    .line 475
    if-eqz v6, :cond_1b

    .line 476
    .line 477
    check-cast v3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 478
    .line 479
    iget v3, v3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 480
    .line 481
    goto :goto_c

    .line 482
    :cond_1b
    const/4 v3, 0x0

    .line 483
    :goto_c
    iget-object v6, p0, LI3/d;->W:Landroid/view/View;

    .line 484
    .line 485
    invoke-virtual {v6}, Landroid/view/View;->getTop()I

    .line 486
    .line 487
    .line 488
    move-result v7

    .line 489
    sub-int/2addr v7, v5

    .line 490
    sub-int/2addr v7, v3

    .line 491
    int-to-float v7, v7

    .line 492
    iget v8, v4, Landroid/graphics/Rect;->top:I

    .line 493
    .line 494
    sub-int/2addr v8, v5

    .line 495
    sub-int/2addr v8, v3

    .line 496
    int-to-float v3, v8

    .line 497
    new-array v0, v0, [F

    .line 498
    .line 499
    aput v7, v0, v2

    .line 500
    .line 501
    aput v3, v0, v1

    .line 502
    .line 503
    sget-object v1, Landroid/view/View;->TRANSLATION_Y:Landroid/util/Property;

    .line 504
    .line 505
    invoke-static {v6, v1, v0}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 506
    .line 507
    .line 508
    move-result-object v0

    .line 509
    :goto_d
    iget-object v1, p0, LI3/d;->V:Landroid/view/animation/Interpolator;

    .line 510
    .line 511
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 512
    .line 513
    .line 514
    iget-wide v5, p0, LI3/d;->T:J

    .line 515
    .line 516
    invoke-virtual {v0, v5, v6}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 517
    .line 518
    .line 519
    new-instance v1, LI3/a;

    .line 520
    .line 521
    invoke-direct {v1, v2, p0}, LI3/a;-><init>(ILjava/lang/Object;)V

    .line 522
    .line 523
    .line 524
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 525
    .line 526
    .line 527
    invoke-virtual {v0}, Landroid/animation/ObjectAnimator;->start()V

    .line 528
    .line 529
    .line 530
    iget-object v0, p0, LI3/d;->W:Landroid/view/View;

    .line 531
    .line 532
    iget v1, v4, Landroid/graphics/Rect;->left:I

    .line 533
    .line 534
    iget v3, v4, Landroid/graphics/Rect;->top:I

    .line 535
    .line 536
    iget v5, v4, Landroid/graphics/Rect;->right:I

    .line 537
    .line 538
    iget v6, v4, Landroid/graphics/Rect;->bottom:I

    .line 539
    .line 540
    invoke-virtual {v0, v1, v3, v5, v6}, Landroid/view/View;->layout(IIII)V

    .line 541
    .line 542
    .line 543
    invoke-virtual {v4}, Landroid/graphics/Rect;->setEmpty()V

    .line 544
    .line 545
    .line 546
    :cond_1c
    iput v2, p0, LI3/d;->b0:I

    .line 547
    .line 548
    iput v2, p0, LI3/d;->c0:I

    .line 549
    .line 550
    :cond_1d
    :goto_e
    invoke-super {p0, p1}, Landroidx/core/widget/NestedScrollView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 551
    .line 552
    .line 553
    move-result p1

    .line 554
    return p1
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

.method public setBounceDelay(J)V
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-ltz v2, :cond_0

    .line 6
    .line 7
    iput-wide p1, p0, LI3/d;->T:J

    .line 8
    .line 9
    :cond_0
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setBounceInterpolator(Landroid/view/animation/Interpolator;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI3/d;->V:Landroid/view/animation/Interpolator;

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

.method public setDamping(F)V
    .locals 2

    .line 1
    iget v0, p0, LI3/d;->R:F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    cmpl-float v0, v0, v1

    .line 5
    .line 6
    if-lez v0, :cond_0

    .line 7
    .line 8
    iput p1, p0, LI3/d;->R:F

    .line 9
    .line 10
    :cond_0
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

.method public setIncrementalDamping(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LI3/d;->S:Z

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

.method public setOnOverScrollListener(LI3/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI3/d;->e0:LI3/b;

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

.method public setOnScrollListener(LI3/c;)V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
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

.method public setScrollHorizontally(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LI3/d;->Q:Z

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

.method public setTriggerOverScrollThreshold(I)V
    .locals 0

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    iput p1, p0, LI3/d;->U:I

    .line 4
    .line 5
    :cond_0
    return-void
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
