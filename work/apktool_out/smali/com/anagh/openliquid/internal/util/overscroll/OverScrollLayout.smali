.class public Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;
.super Landroid/widget/LinearLayout;
.source "SourceFile"


# static fields
.field public static final SCROLL_BOTTOM:I = 0x2

.field public static final SCROLL_LEFT:I = 0x3

.field public static final SCROLL_RIGHT:I = 0x4

.field public static final SCROLL_TOP:I = 0x1

.field private static final TAG:Ljava/lang/String; = "OverScrollLayout"


# instance fields
.field private abortScroller:Z

.field private baseOverScrollLength:F

.field private bottomOverScrollEnable:Z

.field private canOverScrollHorizontally:Z

.field private canOverScrollVertical:Z

.field private checkListener:Lx3/c;

.field private checkScrollDirectionFinish:Z

.field private child:Landroid/view/View;

.field private configuration:Landroid/view/ViewConfiguration;

.field private dealtX:I

.field private dealtY:I

.field private detector:Landroid/view/GestureDetector;

.field private disallowIntercept:Z

.field private downX:F

.field private downY:F

.field private finishOverScroll:Z

.field private flingRunnable:Lx3/e;

.field private flingScroller:Landroid/widget/OverScroller;

.field private isHorizontallyMove:Z

.field private isOverScrollBottom:Z

.field private isOverScrollLeft:Z

.field private isOverScrollRight:Z

.field private isOverScrollTop:Z

.field private isVerticalMove:Z

.field private leftOverScrollEnable:Z

.field private mCaptureEnabled:Z

.field private mNodeHolder:Lx3/d;

.field private mScroller:Landroid/widget/Scroller;

.field private mSourceInvalidatedListener:Lx3/g;

.field private oldX:F

.field private oldY:F

.field private onOverScrollFinishListener:Lx3/a;

.field private onOverScrollListener:Lx3/b;

.field private onScrollChangedListener:Lx3/f;

.field private overScrollRunnable:Lx3/h;

.field private rightOverScrollEnable:Z

.field private shouldSetScrollerStart:Z

.field private topOverScrollEnable:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 5

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->topOverScrollEnable:Z

    .line 6
    .line 7
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->bottomOverScrollEnable:Z

    .line 8
    .line 9
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->leftOverScrollEnable:Z

    .line 10
    .line 11
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->rightOverScrollEnable:Z

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mCaptureEnabled:Z

    .line 15
    .line 16
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 17
    .line 18
    const/16 p2, 0x1f

    .line 19
    .line 20
    if-lt p1, p2, :cond_0

    .line 21
    .line 22
    new-instance p1, Lx3/d;

    .line 23
    .line 24
    invoke-direct {p1}, Lx3/d;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mNodeHolder:Lx3/d;

    .line 28
    .line 29
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->configuration:Landroid/view/ViewConfiguration;

    .line 38
    .line 39
    new-instance p1, Landroid/widget/Scroller;

    .line 40
    .line 41
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    new-instance v0, Landroid/view/animation/PathInterpolator;

    .line 46
    .line 47
    const/high16 v1, 0x3e800000    # 0.25f

    .line 48
    .line 49
    const v2, 0x3f2e147b    # 0.68f

    .line 50
    .line 51
    .line 52
    const v3, 0x3ec28f5c    # 0.38f

    .line 53
    .line 54
    .line 55
    const v4, 0x3f6147ae    # 0.88f

    .line 56
    .line 57
    .line 58
    invoke-direct {v0, v1, v2, v3, v4}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 59
    .line 60
    .line 61
    invoke-direct {p1, p2, v0}, Landroid/widget/Scroller;-><init>(Landroid/content/Context;Landroid/view/animation/Interpolator;)V

    .line 62
    .line 63
    .line 64
    iput-object p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mScroller:Landroid/widget/Scroller;

    .line 65
    .line 66
    new-instance p1, Lx3/e;

    .line 67
    .line 68
    invoke-direct {p1, p0}, Lx3/e;-><init>(Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;)V

    .line 69
    .line 70
    .line 71
    iput-object p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->flingRunnable:Lx3/e;

    .line 72
    .line 73
    new-instance p1, Lx3/h;

    .line 74
    .line 75
    invoke-direct {p1, p0}, Lx3/h;-><init>(Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;)V

    .line 76
    .line 77
    .line 78
    iput-object p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->overScrollRunnable:Lx3/h;

    .line 79
    .line 80
    new-instance p1, Landroid/widget/OverScroller;

    .line 81
    .line 82
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-direct {p1, p2}, Landroid/widget/OverScroller;-><init>(Landroid/content/Context;)V

    .line 87
    .line 88
    .line 89
    iput-object p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->flingScroller:Landroid/widget/OverScroller;

    .line 90
    .line 91
    new-instance p1, Landroid/view/GestureDetector;

    .line 92
    .line 93
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    new-instance v0, LS3/a;

    .line 98
    .line 99
    const/4 v1, 0x2

    .line 100
    invoke-direct {v0, v1, p0}, LS3/a;-><init>(ILjava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    invoke-direct {p1, p2, v0}, Landroid/view/GestureDetector;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    .line 104
    .line 105
    .line 106
    iput-object p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->detector:Landroid/view/GestureDetector;

    .line 107
    .line 108
    return-void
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

.method public static bridge synthetic a(Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->canOverScrollVertical:Z

    return p0
.end method

.method public static bridge synthetic b(Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;)Landroid/view/ViewConfiguration;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->configuration:Landroid/view/ViewConfiguration;

    return-object p0
.end method

.method public static bridge synthetic c(Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;)Lx3/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->flingRunnable:Lx3/e;

    return-object p0
.end method

.method public static bridge synthetic d(Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;)Landroid/widget/OverScroller;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->flingScroller:Landroid/widget/OverScroller;

    return-object p0
.end method

.method public static bridge synthetic e(Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollBottom:Z

    return p0
.end method

.method public static bridge synthetic f(Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollLeft:Z

    return p0
.end method

.method public static bridge synthetic g(Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollRight:Z

    return p0
.end method

.method public static bridge synthetic h(Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollTop:Z

    return p0
.end method

.method public static i(Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;F)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->configuration:Landroid/view/ViewConfiguration;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewConfiguration;->getScaledMaximumFlingVelocity()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    int-to-float v0, v0

    .line 8
    div-float/2addr p1, v0

    .line 9
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->canOverScrollVertical:Z

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->m()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    iget-object p0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->overScrollRunnable:Lx3/h;

    .line 21
    .line 22
    neg-float p1, p1

    .line 23
    invoke-virtual {p0, v1, p1}, Lx3/h;->a(FF)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    iget-object p0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->overScrollRunnable:Lx3/h;

    .line 28
    .line 29
    invoke-virtual {p0, v1, p1}, Lx3/h;->a(FF)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->l()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    iget-object p0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->overScrollRunnable:Lx3/h;

    .line 40
    .line 41
    neg-float p1, p1

    .line 42
    invoke-virtual {p0, p1, v1}, Lx3/h;->a(FF)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_2
    iget-object p0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->overScrollRunnable:Lx3/h;

    .line 47
    .line 48
    invoke-virtual {p0, p1, v1}, Lx3/h;->a(FF)V

    .line 49
    .line 50
    .line 51
    return-void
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
.method public computeScroll()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mScroller:Landroid/widget/Scroller;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/Scroller;->computeScrollOffset()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mScroller:Landroid/widget/Scroller;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/widget/Scroller;->getCurrY()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iget-object v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mScroller:Landroid/widget/Scroller;

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/widget/Scroller;->getCurrX()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-virtual {p0, v1, v0}, Landroid/view/View;->scrollTo(II)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/view/View;->postInvalidate()V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->abortScroller:Z

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->abortScroller:Z

    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->finishOverScroll:Z

    .line 37
    .line 38
    if-eqz v0, :cond_7

    .line 39
    .line 40
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->onOverScrollFinishListener:Lx3/a;

    .line 41
    .line 42
    if-eqz v0, :cond_6

    .line 43
    .line 44
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollTop:Z

    .line 45
    .line 46
    if-eqz v2, :cond_2

    .line 47
    .line 48
    const/4 v2, 0x1

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollBottom:Z

    .line 51
    .line 52
    if-eqz v2, :cond_3

    .line 53
    .line 54
    const/4 v2, 0x2

    .line 55
    goto :goto_0

    .line 56
    :cond_3
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollLeft:Z

    .line 57
    .line 58
    if-eqz v2, :cond_4

    .line 59
    .line 60
    const/4 v2, 0x3

    .line 61
    goto :goto_0

    .line 62
    :cond_4
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollRight:Z

    .line 63
    .line 64
    if-eqz v2, :cond_5

    .line 65
    .line 66
    const/4 v2, 0x4

    .line 67
    goto :goto_0

    .line 68
    :cond_5
    const/4 v2, 0x0

    .line 69
    :goto_0
    invoke-interface {v0, v2}, Lx3/a;->q(I)V

    .line 70
    .line 71
    .line 72
    :cond_6
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollTop:Z

    .line 73
    .line 74
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollBottom:Z

    .line 75
    .line 76
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollLeft:Z

    .line 77
    .line 78
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollRight:Z

    .line 79
    .line 80
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->finishOverScroll:Z

    .line 81
    .line 82
    :cond_7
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
.end method

.method public dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mCaptureEnabled:Z

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    .line 9
    if-lt v0, v1, :cond_2

    .line 10
    .line 11
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mNodeHolder:Lx3/d;

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-lez v0, :cond_2

    .line 30
    .line 31
    if-lez v2, :cond_2

    .line 32
    .line 33
    iget-object v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mNodeHolder:Lx3/d;

    .line 34
    .line 35
    iget v3, v1, Lx3/d;->b:I

    .line 36
    .line 37
    if-ne v3, v0, :cond_0

    .line 38
    .line 39
    iget v3, v1, Lx3/d;->c:I

    .line 40
    .line 41
    if-eq v3, v2, :cond_1

    .line 42
    .line 43
    :cond_0
    iput v0, v1, Lx3/d;->b:I

    .line 44
    .line 45
    iput v2, v1, Lx3/d;->c:I

    .line 46
    .line 47
    iget-object v3, v1, Lx3/d;->a:Landroid/graphics/RenderNode;

    .line 48
    .line 49
    invoke-static {v3, v0, v2}, La5/a;->l(Landroid/graphics/RenderNode;II)V

    .line 50
    .line 51
    .line 52
    iget-object v3, v1, Lx3/d;->a:Landroid/graphics/RenderNode;

    .line 53
    .line 54
    invoke-static {v3}, Lcom/anagh/openliquid/internal/h0;->k(Landroid/graphics/RenderNode;)V

    .line 55
    .line 56
    .line 57
    :cond_1
    iget-object v3, v1, Lx3/d;->a:Landroid/graphics/RenderNode;

    .line 58
    .line 59
    invoke-static {v3, v0, v2}, Lcom/anagh/openliquid/internal/h0;->b(Landroid/graphics/RenderNode;II)Landroid/graphics/RecordingCanvas;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    :try_start_0
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dispatchDrawSuper(Landroid/graphics/Canvas;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    .line 65
    .line 66
    iget-object v0, v1, Lx3/d;->a:Landroid/graphics/RenderNode;

    .line 67
    .line 68
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->q(Landroid/graphics/RenderNode;)V

    .line 69
    .line 70
    .line 71
    const/4 v0, 0x1

    .line 72
    iput-boolean v0, v1, Lx3/d;->e:Z

    .line 73
    .line 74
    iget-wide v2, v1, Lx3/d;->d:J

    .line 75
    .line 76
    const-wide/16 v4, 0x1

    .line 77
    .line 78
    add-long/2addr v2, v4

    .line 79
    iput-wide v2, v1, Lx3/d;->d:J

    .line 80
    .line 81
    iget-object v0, v1, Lx3/d;->a:Landroid/graphics/RenderNode;

    .line 82
    .line 83
    invoke-static {p1, v0}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :catchall_0
    move-exception p1

    .line 88
    iget-object v0, v1, Lx3/d;->a:Landroid/graphics/RenderNode;

    .line 89
    .line 90
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->q(Landroid/graphics/RenderNode;)V

    .line 91
    .line 92
    .line 93
    throw p1

    .line 94
    :cond_2
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 95
    .line 96
    .line 97
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mCaptureEnabled:Z

    .line 98
    .line 99
    if-nez p1, :cond_3

    .line 100
    .line 101
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 102
    .line 103
    if-lt p1, v1, :cond_3

    .line 104
    .line 105
    iget-object p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mNodeHolder:Lx3/d;

    .line 106
    .line 107
    if-eqz p1, :cond_3

    .line 108
    .line 109
    iget-boolean v0, p1, Lx3/d;->e:Z

    .line 110
    .line 111
    if-eqz v0, :cond_3

    .line 112
    .line 113
    const/4 v0, 0x0

    .line 114
    iput-boolean v0, p1, Lx3/d;->e:Z

    .line 115
    .line 116
    iget-object p1, p1, Lx3/d;->a:Landroid/graphics/RenderNode;

    .line 117
    .line 118
    invoke-static {p1}, Lcom/anagh/openliquid/internal/h0;->C(Landroid/graphics/RenderNode;)V

    .line 119
    .line 120
    .line 121
    :cond_3
    return-void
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

.method public dispatchDrawSuper(Landroid/graphics/Canvas;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    return-void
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

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->disallowIntercept:Z

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    goto/16 :goto_11

    .line 13
    .line 14
    :cond_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->detector:Landroid/view/GestureDetector;

    .line 15
    .line 16
    invoke-virtual {v1, p1}, Landroid/view/GestureDetector;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    and-int/lit16 v1, v1, 0xff

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    const/4 v3, 0x1

    .line 27
    if-eqz v1, :cond_2b

    .line 28
    .line 29
    if-eq v1, v3, :cond_2a

    .line 30
    .line 31
    const/4 v4, 0x2

    .line 32
    const/4 v5, 0x3

    .line 33
    if-eq v1, v4, :cond_3

    .line 34
    .line 35
    if-eq v1, v5, :cond_2a

    .line 36
    .line 37
    const/4 v3, 0x5

    .line 38
    if-eq v1, v3, :cond_2

    .line 39
    .line 40
    const/4 v3, 0x6

    .line 41
    if-eq v1, v3, :cond_1

    .line 42
    .line 43
    goto/16 :goto_f

    .line 44
    .line 45
    :cond_1
    iput v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldY:F

    .line 46
    .line 47
    iput v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldX:F

    .line 48
    .line 49
    goto/16 :goto_f

    .line 50
    .line 51
    :cond_2
    iput v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldY:F

    .line 52
    .line 53
    iput v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldX:F

    .line 54
    .line 55
    goto/16 :goto_f

    .line 56
    .line 57
    :cond_3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->child:Landroid/view/View;

    .line 58
    .line 59
    if-eqz v1, :cond_29

    .line 60
    .line 61
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->canOverScrollVertical:Z

    .line 62
    .line 63
    if-eqz v1, :cond_16

    .line 64
    .line 65
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollTop:Z

    .line 66
    .line 67
    if-nez v1, :cond_e

    .line 68
    .line 69
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollBottom:Z

    .line 70
    .line 71
    if-eqz v1, :cond_4

    .line 72
    .line 73
    goto/16 :goto_6

    .line 74
    .line 75
    :cond_4
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    invoke-virtual {p0, v1, v4}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->o(FF)V

    .line 84
    .line 85
    .line 86
    iget v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldY:F

    .line 87
    .line 88
    cmpl-float v1, v1, v2

    .line 89
    .line 90
    if-nez v1, :cond_5

    .line 91
    .line 92
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    iput p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldY:F

    .line 97
    .line 98
    return v3

    .line 99
    :cond_5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollTop:Z

    .line 104
    .line 105
    if-eqz v4, :cond_6

    .line 106
    .line 107
    :goto_0
    const/4 v1, 0x1

    .line 108
    goto :goto_2

    .line 109
    :cond_6
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->topOverScrollEnable:Z

    .line 110
    .line 111
    if-eqz v4, :cond_8

    .line 112
    .line 113
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isVerticalMove:Z

    .line 114
    .line 115
    if-nez v4, :cond_7

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_7
    iget v4, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldY:F

    .line 119
    .line 120
    sub-float/2addr v4, v1

    .line 121
    cmpg-float v1, v4, v2

    .line 122
    .line 123
    if-gez v1, :cond_8

    .line 124
    .line 125
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->m()Z

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    if-nez v1, :cond_8

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_8
    :goto_1
    const/4 v1, 0x0

    .line 133
    :goto_2
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollTop:Z

    .line 134
    .line 135
    if-nez v4, :cond_9

    .line 136
    .line 137
    if-eqz v1, :cond_9

    .line 138
    .line 139
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 140
    .line 141
    .line 142
    move-result v2

    .line 143
    iput v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldY:F

    .line 144
    .line 145
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollTop:Z

    .line 146
    .line 147
    invoke-virtual {p1, v5}, Landroid/view/MotionEvent;->setAction(I)V

    .line 148
    .line 149
    .line 150
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 151
    .line 152
    .line 153
    return v3

    .line 154
    :cond_9
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollTop:Z

    .line 155
    .line 156
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollBottom:Z

    .line 161
    .line 162
    if-eqz v4, :cond_a

    .line 163
    .line 164
    :goto_3
    const/4 v1, 0x1

    .line 165
    goto :goto_5

    .line 166
    :cond_a
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->bottomOverScrollEnable:Z

    .line 167
    .line 168
    if-eqz v4, :cond_c

    .line 169
    .line 170
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isVerticalMove:Z

    .line 171
    .line 172
    if-nez v4, :cond_b

    .line 173
    .line 174
    goto :goto_4

    .line 175
    :cond_b
    iget v4, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldY:F

    .line 176
    .line 177
    sub-float/2addr v4, v1

    .line 178
    cmpl-float v1, v4, v2

    .line 179
    .line 180
    if-lez v1, :cond_c

    .line 181
    .line 182
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->j()Z

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    if-nez v1, :cond_c

    .line 187
    .line 188
    goto :goto_3

    .line 189
    :cond_c
    :goto_4
    const/4 v1, 0x0

    .line 190
    :goto_5
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollBottom:Z

    .line 191
    .line 192
    if-nez v2, :cond_d

    .line 193
    .line 194
    if-eqz v1, :cond_d

    .line 195
    .line 196
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 197
    .line 198
    .line 199
    move-result v2

    .line 200
    iput v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldY:F

    .line 201
    .line 202
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollBottom:Z

    .line 203
    .line 204
    invoke-virtual {p1, v5}, Landroid/view/MotionEvent;->setAction(I)V

    .line 205
    .line 206
    .line 207
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 208
    .line 209
    .line 210
    return v3

    .line 211
    :cond_d
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollBottom:Z

    .line 212
    .line 213
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 214
    .line 215
    .line 216
    move-result v1

    .line 217
    iput v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldY:F

    .line 218
    .line 219
    goto/16 :goto_f

    .line 220
    .line 221
    :cond_e
    :goto_6
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->shouldSetScrollerStart:Z

    .line 222
    .line 223
    if-eqz v1, :cond_f

    .line 224
    .line 225
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->shouldSetScrollerStart:Z

    .line 226
    .line 227
    iget-object v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mScroller:Landroid/widget/Scroller;

    .line 228
    .line 229
    iget v5, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtX:I

    .line 230
    .line 231
    iget v6, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtY:I

    .line 232
    .line 233
    invoke-virtual {v1, v5, v6, v0, v0}, Landroid/widget/Scroller;->startScroll(IIII)V

    .line 234
    .line 235
    .line 236
    :cond_f
    iget v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldY:F

    .line 237
    .line 238
    cmpl-float v5, v1, v2

    .line 239
    .line 240
    if-nez v5, :cond_10

    .line 241
    .line 242
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 243
    .line 244
    .line 245
    move-result p1

    .line 246
    iput p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldY:F

    .line 247
    .line 248
    return v3

    .line 249
    :cond_10
    iget v5, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtY:I

    .line 250
    .line 251
    int-to-float v5, v5

    .line 252
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 253
    .line 254
    .line 255
    move-result v6

    .line 256
    sub-float/2addr v1, v6

    .line 257
    iget v6, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtY:I

    .line 258
    .line 259
    int-to-float v6, v6

    .line 260
    invoke-virtual {p0, v1, v6}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->p(FF)F

    .line 261
    .line 262
    .line 263
    move-result v1

    .line 264
    add-float/2addr v5, v1

    .line 265
    float-to-int v1, v5

    .line 266
    iput v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtY:I

    .line 267
    .line 268
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 269
    .line 270
    .line 271
    move-result v1

    .line 272
    iput v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldY:F

    .line 273
    .line 274
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollTop:Z

    .line 275
    .line 276
    if-eqz v1, :cond_11

    .line 277
    .line 278
    iget v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtY:I

    .line 279
    .line 280
    if-lez v1, :cond_11

    .line 281
    .line 282
    iput v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtY:I

    .line 283
    .line 284
    :cond_11
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollBottom:Z

    .line 285
    .line 286
    if-eqz v1, :cond_12

    .line 287
    .line 288
    iget v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtY:I

    .line 289
    .line 290
    if-gez v1, :cond_12

    .line 291
    .line 292
    iput v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtY:I

    .line 293
    .line 294
    :cond_12
    iget v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtX:I

    .line 295
    .line 296
    iget v5, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtY:I

    .line 297
    .line 298
    invoke-virtual {p0, v1, v5}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mSmoothScrollTo(II)V

    .line 299
    .line 300
    .line 301
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollTop:Z

    .line 302
    .line 303
    if-eqz v1, :cond_13

    .line 304
    .line 305
    iget v5, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtY:I

    .line 306
    .line 307
    if-nez v5, :cond_13

    .line 308
    .line 309
    iget-boolean v5, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollBottom:Z

    .line 310
    .line 311
    if-eqz v5, :cond_14

    .line 312
    .line 313
    :cond_13
    iget-boolean v5, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollBottom:Z

    .line 314
    .line 315
    if-eqz v5, :cond_30

    .line 316
    .line 317
    iget v5, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtY:I

    .line 318
    .line 319
    if-nez v5, :cond_30

    .line 320
    .line 321
    if-nez v1, :cond_30

    .line 322
    .line 323
    :cond_14
    iput v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldY:F

    .line 324
    .line 325
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollTop:Z

    .line 326
    .line 327
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollBottom:Z

    .line 328
    .line 329
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->j()Z

    .line 330
    .line 331
    .line 332
    move-result v1

    .line 333
    if-nez v1, :cond_15

    .line 334
    .line 335
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->m()Z

    .line 336
    .line 337
    .line 338
    move-result v1

    .line 339
    if-eqz v1, :cond_30

    .line 340
    .line 341
    :cond_15
    iput v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldY:F

    .line 342
    .line 343
    iput v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtY:I

    .line 344
    .line 345
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->setAction(I)V

    .line 346
    .line 347
    .line 348
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 349
    .line 350
    .line 351
    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->setAction(I)V

    .line 352
    .line 353
    .line 354
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 355
    .line 356
    .line 357
    move-result p1

    .line 358
    if-eqz p1, :cond_28

    .line 359
    .line 360
    goto/16 :goto_10

    .line 361
    .line 362
    :cond_16
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->canOverScrollHorizontally:Z

    .line 363
    .line 364
    if-eqz v1, :cond_2f

    .line 365
    .line 366
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollLeft:Z

    .line 367
    .line 368
    if-nez v1, :cond_20

    .line 369
    .line 370
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollRight:Z

    .line 371
    .line 372
    if-eqz v1, :cond_17

    .line 373
    .line 374
    goto/16 :goto_c

    .line 375
    .line 376
    :cond_17
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 377
    .line 378
    .line 379
    move-result v1

    .line 380
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 381
    .line 382
    .line 383
    move-result v4

    .line 384
    invoke-virtual {p0, v1, v4}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->o(FF)V

    .line 385
    .line 386
    .line 387
    iget v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldX:F

    .line 388
    .line 389
    cmpl-float v1, v1, v2

    .line 390
    .line 391
    if-nez v1, :cond_18

    .line 392
    .line 393
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 394
    .line 395
    .line 396
    move-result p1

    .line 397
    iput p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldX:F

    .line 398
    .line 399
    return v3

    .line 400
    :cond_18
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 401
    .line 402
    .line 403
    move-result v1

    .line 404
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollLeft:Z

    .line 405
    .line 406
    if-eqz v4, :cond_19

    .line 407
    .line 408
    :goto_7
    const/4 v1, 0x1

    .line 409
    goto :goto_9

    .line 410
    :cond_19
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->leftOverScrollEnable:Z

    .line 411
    .line 412
    if-eqz v4, :cond_1b

    .line 413
    .line 414
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isHorizontallyMove:Z

    .line 415
    .line 416
    if-nez v4, :cond_1a

    .line 417
    .line 418
    goto :goto_8

    .line 419
    :cond_1a
    iget v4, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldX:F

    .line 420
    .line 421
    sub-float/2addr v4, v1

    .line 422
    cmpg-float v1, v4, v2

    .line 423
    .line 424
    if-gez v1, :cond_1b

    .line 425
    .line 426
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->k()Z

    .line 427
    .line 428
    .line 429
    move-result v1

    .line 430
    if-nez v1, :cond_1b

    .line 431
    .line 432
    goto :goto_7

    .line 433
    :cond_1b
    :goto_8
    const/4 v1, 0x0

    .line 434
    :goto_9
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollLeft:Z

    .line 435
    .line 436
    if-nez v4, :cond_1c

    .line 437
    .line 438
    if-eqz v1, :cond_1c

    .line 439
    .line 440
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 441
    .line 442
    .line 443
    move-result v2

    .line 444
    iput v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldX:F

    .line 445
    .line 446
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollLeft:Z

    .line 447
    .line 448
    invoke-virtual {p1, v5}, Landroid/view/MotionEvent;->setAction(I)V

    .line 449
    .line 450
    .line 451
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 452
    .line 453
    .line 454
    return v3

    .line 455
    :cond_1c
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollLeft:Z

    .line 456
    .line 457
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 458
    .line 459
    .line 460
    move-result v1

    .line 461
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->rightOverScrollEnable:Z

    .line 462
    .line 463
    if-eqz v4, :cond_1e

    .line 464
    .line 465
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isHorizontallyMove:Z

    .line 466
    .line 467
    if-nez v4, :cond_1d

    .line 468
    .line 469
    goto :goto_a

    .line 470
    :cond_1d
    iget v4, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldX:F

    .line 471
    .line 472
    sub-float/2addr v4, v1

    .line 473
    cmpl-float v1, v4, v2

    .line 474
    .line 475
    if-lez v1, :cond_1e

    .line 476
    .line 477
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->l()Z

    .line 478
    .line 479
    .line 480
    move-result v1

    .line 481
    if-nez v1, :cond_1e

    .line 482
    .line 483
    const/4 v1, 0x1

    .line 484
    goto :goto_b

    .line 485
    :cond_1e
    :goto_a
    const/4 v1, 0x0

    .line 486
    :goto_b
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollRight:Z

    .line 487
    .line 488
    if-nez v2, :cond_1f

    .line 489
    .line 490
    if-eqz v1, :cond_1f

    .line 491
    .line 492
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 493
    .line 494
    .line 495
    move-result v2

    .line 496
    iput v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldX:F

    .line 497
    .line 498
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollRight:Z

    .line 499
    .line 500
    invoke-virtual {p1, v5}, Landroid/view/MotionEvent;->setAction(I)V

    .line 501
    .line 502
    .line 503
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 504
    .line 505
    .line 506
    return v3

    .line 507
    :cond_1f
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollRight:Z

    .line 508
    .line 509
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 510
    .line 511
    .line 512
    move-result v1

    .line 513
    iput v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldX:F

    .line 514
    .line 515
    goto/16 :goto_f

    .line 516
    .line 517
    :cond_20
    :goto_c
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->shouldSetScrollerStart:Z

    .line 518
    .line 519
    if-eqz v1, :cond_21

    .line 520
    .line 521
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->shouldSetScrollerStart:Z

    .line 522
    .line 523
    iget-object v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mScroller:Landroid/widget/Scroller;

    .line 524
    .line 525
    iget v5, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtX:I

    .line 526
    .line 527
    iget v6, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtY:I

    .line 528
    .line 529
    invoke-virtual {v1, v5, v6, v0, v0}, Landroid/widget/Scroller;->startScroll(IIII)V

    .line 530
    .line 531
    .line 532
    :cond_21
    iget v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldX:F

    .line 533
    .line 534
    cmpl-float v5, v1, v2

    .line 535
    .line 536
    if-nez v5, :cond_22

    .line 537
    .line 538
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 539
    .line 540
    .line 541
    move-result p1

    .line 542
    iput p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldX:F

    .line 543
    .line 544
    return v3

    .line 545
    :cond_22
    iget v5, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtX:I

    .line 546
    .line 547
    int-to-float v5, v5

    .line 548
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 549
    .line 550
    .line 551
    move-result v6

    .line 552
    sub-float/2addr v1, v6

    .line 553
    iget v6, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtX:I

    .line 554
    .line 555
    int-to-float v6, v6

    .line 556
    invoke-virtual {p0, v1, v6}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->p(FF)F

    .line 557
    .line 558
    .line 559
    move-result v1

    .line 560
    add-float/2addr v5, v1

    .line 561
    float-to-int v1, v5

    .line 562
    iput v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtX:I

    .line 563
    .line 564
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 565
    .line 566
    .line 567
    move-result v1

    .line 568
    iput v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldX:F

    .line 569
    .line 570
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollLeft:Z

    .line 571
    .line 572
    if-eqz v1, :cond_23

    .line 573
    .line 574
    iget v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtX:I

    .line 575
    .line 576
    if-lez v1, :cond_23

    .line 577
    .line 578
    iput v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtX:I

    .line 579
    .line 580
    :cond_23
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollRight:Z

    .line 581
    .line 582
    if-eqz v1, :cond_24

    .line 583
    .line 584
    iget v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtX:I

    .line 585
    .line 586
    if-gez v1, :cond_24

    .line 587
    .line 588
    iput v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtX:I

    .line 589
    .line 590
    :cond_24
    iget v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtX:I

    .line 591
    .line 592
    iget v5, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtY:I

    .line 593
    .line 594
    invoke-virtual {p0, v1, v5}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mSmoothScrollTo(II)V

    .line 595
    .line 596
    .line 597
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollLeft:Z

    .line 598
    .line 599
    if-eqz v1, :cond_25

    .line 600
    .line 601
    iget v5, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtX:I

    .line 602
    .line 603
    if-nez v5, :cond_25

    .line 604
    .line 605
    iget-boolean v5, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollRight:Z

    .line 606
    .line 607
    if-eqz v5, :cond_26

    .line 608
    .line 609
    :cond_25
    iget-boolean v5, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollRight:Z

    .line 610
    .line 611
    if-eqz v5, :cond_30

    .line 612
    .line 613
    iget v5, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtX:I

    .line 614
    .line 615
    if-nez v5, :cond_30

    .line 616
    .line 617
    if-nez v1, :cond_30

    .line 618
    .line 619
    :cond_26
    iput v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldX:F

    .line 620
    .line 621
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollRight:Z

    .line 622
    .line 623
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollLeft:Z

    .line 624
    .line 625
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->k()Z

    .line 626
    .line 627
    .line 628
    move-result v1

    .line 629
    if-nez v1, :cond_27

    .line 630
    .line 631
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->l()Z

    .line 632
    .line 633
    .line 634
    move-result v1

    .line 635
    if-eqz v1, :cond_30

    .line 636
    .line 637
    :cond_27
    iput v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldX:F

    .line 638
    .line 639
    iput v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtX:I

    .line 640
    .line 641
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->setAction(I)V

    .line 642
    .line 643
    .line 644
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 645
    .line 646
    .line 647
    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->setAction(I)V

    .line 648
    .line 649
    .line 650
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 651
    .line 652
    .line 653
    move-result p1

    .line 654
    if-eqz p1, :cond_28

    .line 655
    .line 656
    goto :goto_10

    .line 657
    :cond_28
    return v0

    .line 658
    :cond_29
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 659
    .line 660
    .line 661
    move-result p1

    .line 662
    return p1

    .line 663
    :cond_2a
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->finishOverScroll:Z

    .line 664
    .line 665
    invoke-virtual {p0, v0, v0}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mSmoothScrollTo(II)V

    .line 666
    .line 667
    .line 668
    goto :goto_f

    .line 669
    :cond_2b
    iget-object v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->flingRunnable:Lx3/e;

    .line 670
    .line 671
    iput-boolean v3, v1, Lx3/e;->k:Z

    .line 672
    .line 673
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 674
    .line 675
    .line 676
    move-result v1

    .line 677
    iput v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->downY:F

    .line 678
    .line 679
    iput v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldY:F

    .line 680
    .line 681
    iget-object v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mScroller:Landroid/widget/Scroller;

    .line 682
    .line 683
    invoke-virtual {v1}, Landroid/widget/Scroller;->getCurrY()I

    .line 684
    .line 685
    .line 686
    move-result v1

    .line 687
    iput v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtY:I

    .line 688
    .line 689
    if-nez v1, :cond_2c

    .line 690
    .line 691
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isVerticalMove:Z

    .line 692
    .line 693
    goto :goto_d

    .line 694
    :cond_2c
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->shouldSetScrollerStart:Z

    .line 695
    .line 696
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->abortScroller:Z

    .line 697
    .line 698
    iget-object v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mScroller:Landroid/widget/Scroller;

    .line 699
    .line 700
    invoke-virtual {v1}, Landroid/widget/Scroller;->abortAnimation()V

    .line 701
    .line 702
    .line 703
    :goto_d
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 704
    .line 705
    .line 706
    move-result v1

    .line 707
    iput v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->downX:F

    .line 708
    .line 709
    iput v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->oldX:F

    .line 710
    .line 711
    iget-object v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mScroller:Landroid/widget/Scroller;

    .line 712
    .line 713
    invoke-virtual {v1}, Landroid/widget/Scroller;->getCurrX()I

    .line 714
    .line 715
    .line 716
    move-result v1

    .line 717
    iput v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->dealtX:I

    .line 718
    .line 719
    if-nez v1, :cond_2d

    .line 720
    .line 721
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isHorizontallyMove:Z

    .line 722
    .line 723
    goto :goto_e

    .line 724
    :cond_2d
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->shouldSetScrollerStart:Z

    .line 725
    .line 726
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->abortScroller:Z

    .line 727
    .line 728
    iget-object v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mScroller:Landroid/widget/Scroller;

    .line 729
    .line 730
    invoke-virtual {v1}, Landroid/widget/Scroller;->abortAnimation()V

    .line 731
    .line 732
    .line 733
    :goto_e
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollTop:Z

    .line 734
    .line 735
    if-nez v1, :cond_30

    .line 736
    .line 737
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollBottom:Z

    .line 738
    .line 739
    if-nez v1, :cond_30

    .line 740
    .line 741
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollLeft:Z

    .line 742
    .line 743
    if-nez v1, :cond_30

    .line 744
    .line 745
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isOverScrollRight:Z

    .line 746
    .line 747
    if-eqz v1, :cond_2e

    .line 748
    .line 749
    goto :goto_10

    .line 750
    :cond_2e
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->n()V

    .line 751
    .line 752
    .line 753
    :cond_2f
    :goto_f
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 754
    .line 755
    .line 756
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 757
    return p1

    .line 758
    :cond_30
    :goto_10
    return v3

    .line 759
    :goto_11
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 760
    .line 761
    .line 762
    return v0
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

.method public getContentGeneration()J
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mNodeHolder:Lx3/d;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-wide v0, v0, Lx3/d;->d:J

    .line 12
    .line 13
    return-wide v0

    .line 14
    :cond_0
    const-wide/16 v0, 0x0

    .line 15
    .line 16
    return-wide v0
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

.method public getContentNode()Landroid/graphics/RenderNode;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mNodeHolder:Lx3/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v1, v0, Lx3/d;->e:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-object v0, v0, Lx3/d;->a:Landroid/graphics/RenderNode;

    .line 10
    .line 11
    invoke-static {v0}, La5/a;->q(Landroid/graphics/RenderNode;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mNodeHolder:Lx3/d;

    .line 18
    .line 19
    iget-object v0, v0, Lx3/d;->a:Landroid/graphics/RenderNode;

    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return-object v0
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

.method public getOverScrollCheckListener()Lx3/c;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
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
.end method

.method public hasValidContentNode()Z
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mNodeHolder:Lx3/d;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-boolean v1, v0, Lx3/d;->e:Z

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v0, v0, Lx3/d;->a:Landroid/graphics/RenderNode;

    .line 16
    .line 17
    invoke-static {v0}, La5/a;->q(Landroid/graphics/RenderNode;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    return v0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    return v0
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public invalidateChildInParent([ILandroid/graphics/Rect;)Landroid/view/ViewParent;
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroid/widget/LinearLayout;->invalidateChildInParent([ILandroid/graphics/Rect;)Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-boolean p2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mCaptureEnabled:Z

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mSourceInvalidatedListener:Lx3/g;

    .line 10
    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    check-cast p2, LL3/a;

    .line 14
    .line 15
    iget-object p2, p2, LL3/a;->k:Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 16
    .line 17
    iget-boolean v0, p2, Lcom/anagh/openliquid/searchview/SearchViewLayout;->H:Z

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object p2, p2, Lcom/anagh/openliquid/searchview/SearchViewLayout;->s:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 22
    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    invoke-virtual {p2}, Landroid/view/View;->invalidate()V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-object p1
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

.method public final j()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->child:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->canScrollVertically(I)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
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

.method public final k()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->child:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->canScrollHorizontally(I)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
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

.method public final l()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->child:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->canScrollHorizontally(I)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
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

.method public final m()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->child:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->canScrollVertically(I)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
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

.method public mSmoothScrollBy(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mScroller:Landroid/widget/Scroller;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/Scroller;->getFinalX()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget-object v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mScroller:Landroid/widget/Scroller;

    .line 8
    .line 9
    invoke-virtual {v2}, Landroid/widget/Scroller;->getFinalY()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-virtual {v0, v1, v2, p1, p2}, Landroid/widget/Scroller;->startScroll(IIII)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 17
    .line 18
    .line 19
    return-void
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

.method public mSmoothScrollTo(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mScroller:Landroid/widget/Scroller;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/Scroller;->getFinalX()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    sub-int/2addr p1, v0

    .line 8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mScroller:Landroid/widget/Scroller;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/widget/Scroller;->getFinalY()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    sub-int/2addr p2, v0

    .line 15
    invoke-virtual {p0, p1, p2}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mSmoothScrollBy(II)V

    .line 16
    .line 17
    .line 18
    return-void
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

.method public final n()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->checkScrollDirectionFinish:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->child:Landroid/view/View;

    .line 7
    .line 8
    instance-of v1, v0, Landroid/widget/AbsListView;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x1

    .line 12
    if-nez v1, :cond_9

    .line 13
    .line 14
    instance-of v1, v0, Landroid/widget/ScrollView;

    .line 15
    .line 16
    if-nez v1, :cond_9

    .line 17
    .line 18
    instance-of v1, v0, Landroid/webkit/WebView;

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    goto :goto_2

    .line 23
    :cond_1
    instance-of v1, v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 24
    .line 25
    if-eqz v1, :cond_6

    .line 26
    .line 27
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 28
    .line 29
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Lr0/L;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    instance-of v1, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;

    .line 34
    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    check-cast v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;

    .line 38
    .line 39
    iget v0, v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->t:I

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    instance-of v1, v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 43
    .line 44
    if-eqz v1, :cond_3

    .line 45
    .line 46
    check-cast v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 47
    .line 48
    iget v0, v0, Landroidx/recyclerview/widget/LinearLayoutManager;->p:I

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_3
    const/4 v0, -0x1

    .line 52
    :goto_0
    if-nez v0, :cond_4

    .line 53
    .line 54
    const/4 v1, 0x1

    .line 55
    goto :goto_1

    .line 56
    :cond_4
    const/4 v1, 0x0

    .line 57
    :goto_1
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->canOverScrollHorizontally:Z

    .line 58
    .line 59
    if-ne v3, v0, :cond_5

    .line 60
    .line 61
    const/4 v2, 0x1

    .line 62
    :cond_5
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->canOverScrollVertical:Z

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_6
    instance-of v1, v0, Landroid/widget/HorizontalScrollView;

    .line 66
    .line 67
    if-eqz v1, :cond_7

    .line 68
    .line 69
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->canOverScrollHorizontally:Z

    .line 70
    .line 71
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->canOverScrollVertical:Z

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_7
    instance-of v0, v0, Landroidx/viewpager/widget/ViewPager;

    .line 75
    .line 76
    if-eqz v0, :cond_8

    .line 77
    .line 78
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->canOverScrollHorizontally:Z

    .line 79
    .line 80
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->canOverScrollVertical:Z

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_8
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->canOverScrollHorizontally:Z

    .line 84
    .line 85
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->canOverScrollVertical:Z

    .line 86
    .line 87
    goto :goto_3

    .line 88
    :cond_9
    :goto_2
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->canOverScrollHorizontally:Z

    .line 89
    .line 90
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->canOverScrollVertical:Z

    .line 91
    .line 92
    :goto_3
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->checkScrollDirectionFinish:Z

    .line 93
    .line 94
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->canOverScrollVertical:Z

    .line 95
    .line 96
    if-eqz v0, :cond_a

    .line 97
    .line 98
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    int-to-float v0, v0

    .line 103
    iput v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->baseOverScrollLength:F

    .line 104
    .line 105
    return-void

    .line 106
    :cond_a
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    int-to-float v0, v0

    .line 111
    iput v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->baseOverScrollLength:F

    .line 112
    .line 113
    return-void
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
.end method

.method public final o(FF)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isVerticalMove:Z

    .line 2
    .line 3
    if-nez v0, :cond_4

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isHorizontallyMove:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->canOverScrollVertical:Z

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x1

    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    iget p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->downY:F

    .line 17
    .line 18
    sub-float/2addr p2, p1

    .line 19
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    iget-object p2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->configuration:Landroid/view/ViewConfiguration;

    .line 24
    .line 25
    invoke-virtual {p2}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    int-to-float p2, p2

    .line 30
    cmpl-float p1, p1, p2

    .line 31
    .line 32
    if-ltz p1, :cond_1

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    :cond_1
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isVerticalMove:Z

    .line 36
    .line 37
    return-void

    .line 38
    :cond_2
    iget-boolean p2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->canOverScrollHorizontally:Z

    .line 39
    .line 40
    if-eqz p2, :cond_4

    .line 41
    .line 42
    iget p2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->downX:F

    .line 43
    .line 44
    sub-float/2addr p1, p2

    .line 45
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    iget-object p2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->configuration:Landroid/view/ViewConfiguration;

    .line 50
    .line 51
    invoke-virtual {p2}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    int-to-float p2, p2

    .line 56
    cmpl-float p1, p1, p2

    .line 57
    .line 58
    if-ltz p1, :cond_3

    .line 59
    .line 60
    const/4 v1, 0x1

    .line 61
    :cond_3
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->isHorizontallyMove:Z

    .line 62
    .line 63
    :cond_4
    :goto_0
    return-void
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

.method public onDescendantInvalidated(Landroid/view/View;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/widget/LinearLayout;->onDescendantInvalidated(Landroid/view/View;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mCaptureEnabled:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mSourceInvalidatedListener:Lx3/g;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    check-cast p1, LL3/a;

    .line 13
    .line 14
    iget-object p1, p1, LL3/a;->k:Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 15
    .line 16
    iget-boolean p2, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->H:Z

    .line 17
    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    iget-object p1, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->s:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 21
    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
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

.method public onDetachedFromWindow()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mNodeHolder:Lx3/d;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput-boolean v1, v0, Lx3/d;->e:Z

    .line 13
    .line 14
    iget-object v0, v0, Lx3/d;->a:Landroid/graphics/RenderNode;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->C(Landroid/graphics/RenderNode;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-super {p0}, Landroid/widget/LinearLayout;->onDetachedFromWindow()V

    .line 20
    .line 21
    .line 22
    return-void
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

.method public onFinishInflate()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-gt v0, v1, :cond_1

    .line 7
    .line 8
    if-ne v0, v1, :cond_0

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
    iput-object v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->child:Landroid/view/View;

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setOverScrollMode(I)V

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-super {p0}, Landroid/widget/LinearLayout;->onFinishInflate()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string v1, "OverScrollLayout only can host 1 element"

    .line 28
    .line 29
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw v0
    .line 33
.end method

.method public onScrollChanged(IIII)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/LinearLayout;->onScrollChanged(IIII)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->onScrollChangedListener:Lx3/f;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, p1, p2, p3, p4}, Lx3/f;->a(IIII)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mCaptureEnabled:Z

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    iget-object p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mSourceInvalidatedListener:Lx3/g;

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    check-cast p1, LL3/a;

    .line 20
    .line 21
    iget-object p1, p1, LL3/a;->k:Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 22
    .line 23
    iget-boolean p2, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->H:Z

    .line 24
    .line 25
    if-eqz p2, :cond_1

    .line 26
    .line 27
    iget-object p1, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->s:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 28
    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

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

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method

.method public final p(FF)F
    .locals 4

    .line 1
    mul-float v0, p1, p2

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    cmpg-float v0, v0, v1

    .line 5
    .line 6
    if-gez v0, :cond_0

    .line 7
    .line 8
    return p1

    .line 9
    :cond_0
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    float-to-double v0, p2

    .line 14
    const-wide v2, 0x3fb999999999999aL    # 0.1

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(DD)D

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    iget p2, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->baseOverScrollLength:F

    .line 24
    .line 25
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    float-to-double v2, p2

    .line 30
    div-double/2addr v0, v2

    .line 31
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 32
    .line 33
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->min(DD)D

    .line 34
    .line 35
    .line 36
    move-result-wide v0

    .line 37
    double-to-float p2, v0

    .line 38
    new-instance v0, Landroid/view/animation/AccelerateInterpolator;

    .line 39
    .line 40
    const v1, 0x3e19999a    # 0.15f

    .line 41
    .line 42
    .line 43
    invoke-direct {v0, v1}, Landroid/view/animation/AccelerateInterpolator;-><init>(F)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, p2}, Landroid/view/animation/AccelerateInterpolator;->getInterpolation(F)F

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    const/high16 v0, 0x3f800000    # 1.0f

    .line 51
    .line 52
    invoke-static {p2, v0}, Ljava/lang/Math;->min(FF)F

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    sub-float/2addr v0, p2

    .line 57
    mul-float v0, v0, p1

    .line 58
    .line 59
    return v0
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

.method public setCaptureEnabled(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mCaptureEnabled:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mCaptureEnabled:Z

    .line 7
    .line 8
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    .line 10
    const/16 v0, 0x1f

    .line 11
    .line 12
    if-lt p1, v0, :cond_1

    .line 13
    .line 14
    iget-object p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mNodeHolder:Lx3/d;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 19
    .line 20
    .line 21
    :cond_1
    :goto_0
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

.method public setDisallowInterceptTouchEvent(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->disallowIntercept:Z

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

.method public setOnOverScrollFinishListener(Lx3/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->onOverScrollFinishListener:Lx3/a;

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

.method public setOnOverScrollListener(Lx3/b;)V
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

.method public setOnScrollChangedListener(Lx3/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->onScrollChangedListener:Lx3/f;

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

.method public setOnSourceInvalidatedListener(Lx3/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->mSourceInvalidatedListener:Lx3/g;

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

.method public setOverScrollCheckListener(Lx3/c;)V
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
