.class public Lcom/anagh/openliquid/internal/DragLayer;
.super Lcom/anagh/openliquid/internal/InsertAbleFrameLayout;
.source "SourceFile"


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;
    }
.end annotation


# static fields
.field public static final ANIMATION_END_DISAPPEAR:I = 0x0

.field public static final ANIMATION_END_REMAIN_VISIBLE:I = 0x2

.field private static final SCRIM_COLOR:I = 0x0

.field private static final TAG:Ljava/lang/String; = "DragLayer"


# instance fields
.field mAnchorView:Landroid/view/View;

.field mAnchorViewInitialScrollX:I

.field private mBackgroundAlpha:F

.field private mChildCountOnLastUpdate:I

.field private final mCubicEaseOutInterpolator:Landroid/animation/TimeInterpolator;

.field private mCurrentResizeFrame:Lcom/anagh/openliquid/internal/f;

.field mDragController:Lcom/anagh/openliquid/internal/d0;

.field private mDrawExcludedIconOnTop:Z

.field private mDropAnim:Landroid/animation/ValueAnimator;

.field mDropView:Lcom/anagh/openliquid/internal/o0;

.field private mExcludedFolderIcon:Landroid/view/View;

.field private mFolderBackdropCaptureEnabled:Z

.field private mFolderBackdropFrozen:Z

.field private final mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

.field private mFolderBackdropListener:Lcom/anagh/openliquid/internal/j0;

.field private mFolderBackdropTarget:Landroid/view/View;

.field private mFolderScreenBlurProgress:F

.field private final mHitRect:Landroid/graphics/Rect;

.field private mHoverPointClosesFolder:Z

.field private mInScrollArea:Z

.field private mIsRecordingBackdrop:Z

.field private mIsRecordingOverlayFolder:Z

.field private final mIsRtl:Z

.field private mLauncher:Lcom/anagh/openliquid/internal/Launcher;

.field private final mLeftHoverDrawable:Landroid/graphics/drawable/Drawable;

.field private final mLeftHoverDrawableActive:Landroid/graphics/drawable/Drawable;

.field private mOverlayFolderBlurProgress:F

.field private mOverlayUnderlyingFolder:Landroid/view/View;

.field private mOverlayView:Landroid/view/View;

.field private mRealWarmupBlur:Z

.field private mRealWarmupLiveGlass:Z

.field private mRealWarmupStep:I

.field private final mResizeFrames:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/anagh/openliquid/internal/f;",
            ">;"
        }
    .end annotation
.end field

.field private final mRightHoverDrawable:Landroid/graphics/drawable/Drawable;

.field private final mRightHoverDrawableActive:Landroid/graphics/drawable/Drawable;

.field private final mScrollChildPosition:Landroid/graphics/Rect;

.field private final mShaderWarmupNextStepRunnable:Ljava/lang/Runnable;

.field private final mShaderWarmupReleaseRunnable:Ljava/lang/Runnable;

.field private mShowPageHints:Z

.field private final mTmpXY:[I

.field private mTopViewIndex:I

.field private mTouchCompleteListener:Lcom/anagh/openliquid/internal/k0;

.field private mXDown:I

.field private mYDown:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 4

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/anagh/openliquid/internal/InsertAbleFrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    const/4 p2, 0x2

    .line 5
    new-array p2, p2, [I

    .line 6
    .line 7
    iput-object p2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mTmpXY:[I

    .line 8
    .line 9
    new-instance p2, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mResizeFrames:Ljava/util/ArrayList;

    .line 15
    .line 16
    const/4 p2, 0x0

    .line 17
    iput-object p2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mDropAnim:Landroid/animation/ValueAnimator;

    .line 18
    .line 19
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 20
    .line 21
    const/high16 v1, 0x3fc00000    # 1.5f

    .line 22
    .line 23
    invoke-direct {v0, v1}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mCubicEaseOutInterpolator:Landroid/animation/TimeInterpolator;

    .line 27
    .line 28
    iput-object p2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mDropView:Lcom/anagh/openliquid/internal/o0;

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    iput v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mAnchorViewInitialScrollX:I

    .line 32
    .line 33
    iput-object p2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mAnchorView:Landroid/view/View;

    .line 34
    .line 35
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mHoverPointClosesFolder:Z

    .line 36
    .line 37
    new-instance v1, Landroid/graphics/Rect;

    .line 38
    .line 39
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 40
    .line 41
    .line 42
    iput-object v1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mHitRect:Landroid/graphics/Rect;

    .line 43
    .line 44
    const/4 v1, -0x1

    .line 45
    iput v1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mChildCountOnLastUpdate:I

    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    iput v2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mBackgroundAlpha:F

    .line 49
    .line 50
    new-instance v3, Landroid/graphics/Rect;

    .line 51
    .line 52
    invoke-direct {v3}, Landroid/graphics/Rect;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-object v3, p0, Lcom/anagh/openliquid/internal/DragLayer;->mScrollChildPosition:Landroid/graphics/Rect;

    .line 56
    .line 57
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 58
    .line 59
    iput-object p2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropTarget:Landroid/view/View;

    .line 60
    .line 61
    iput-object p2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayUnderlyingFolder:Landroid/view/View;

    .line 62
    .line 63
    iput-object p2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mExcludedFolderIcon:Landroid/view/View;

    .line 64
    .line 65
    iput-object p2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropListener:Lcom/anagh/openliquid/internal/j0;

    .line 66
    .line 67
    iput v2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderScreenBlurProgress:F

    .line 68
    .line 69
    iput v2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayFolderBlurProgress:F

    .line 70
    .line 71
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropFrozen:Z

    .line 72
    .line 73
    const/4 v2, 0x1

    .line 74
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mDrawExcludedIconOnTop:Z

    .line 75
    .line 76
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mIsRecordingBackdrop:Z

    .line 77
    .line 78
    iput v1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mRealWarmupStep:I

    .line 79
    .line 80
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mRealWarmupBlur:Z

    .line 81
    .line 82
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mRealWarmupLiveGlass:Z

    .line 83
    .line 84
    new-instance v1, Lcom/anagh/openliquid/internal/e0;

    .line 85
    .line 86
    const/4 v3, 0x0

    .line 87
    invoke-direct {v1, p0, v3}, Lcom/anagh/openliquid/internal/e0;-><init>(Lcom/anagh/openliquid/internal/DragLayer;I)V

    .line 88
    .line 89
    .line 90
    iput-object v1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mShaderWarmupNextStepRunnable:Ljava/lang/Runnable;

    .line 91
    .line 92
    new-instance v1, Lcom/anagh/openliquid/internal/e0;

    .line 93
    .line 94
    const/4 v3, 0x1

    .line 95
    invoke-direct {v1, p0, v3}, Lcom/anagh/openliquid/internal/e0;-><init>(Lcom/anagh/openliquid/internal/DragLayer;I)V

    .line 96
    .line 97
    .line 98
    iput-object v1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mShaderWarmupReleaseRunnable:Ljava/lang/Runnable;

    .line 99
    .line 100
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mIsRecordingOverlayFolder:Z

    .line 101
    .line 102
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setMotionEventSplittingEnabled(Z)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->setChildrenDrawingOrderEnabled(Z)V

    .line 106
    .line 107
    .line 108
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 109
    .line 110
    const/16 v1, 0x1f

    .line 111
    .line 112
    if-lt v0, v1, :cond_0

    .line 113
    .line 114
    new-instance p2, Lcom/anagh/openliquid/internal/i0;

    .line 115
    .line 116
    invoke-direct {p2}, Lcom/anagh/openliquid/internal/i0;-><init>()V

    .line 117
    .line 118
    .line 119
    :cond_0
    iput-object p2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 120
    .line 121
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    const v0, 0x7f0801bb

    .line 126
    .line 127
    .line 128
    invoke-virtual {p1, v0}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    iput-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mLeftHoverDrawable:Landroid/graphics/drawable/Drawable;

    .line 133
    .line 134
    const v0, 0x7f0801bd

    .line 135
    .line 136
    .line 137
    invoke-virtual {p1, v0}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    iput-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mRightHoverDrawable:Landroid/graphics/drawable/Drawable;

    .line 142
    .line 143
    const v0, 0x7f0801bc

    .line 144
    .line 145
    .line 146
    invoke-virtual {p1, v0}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    iput-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mLeftHoverDrawableActive:Landroid/graphics/drawable/Drawable;

    .line 151
    .line 152
    const v0, 0x7f0801be

    .line 153
    .line 154
    .line 155
    invoke-virtual {p1, v0}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    iput-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mRightHoverDrawableActive:Landroid/graphics/drawable/Drawable;

    .line 160
    .line 161
    invoke-static {p2}, Lcom/anagh/openliquid/internal/f3;->z(Landroid/content/res/Resources;)Z

    .line 162
    .line 163
    .line 164
    move-result p1

    .line 165
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mIsRtl:Z

    .line 166
    .line 167
    return-void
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

.method public static synthetic a(Lcom/anagh/openliquid/internal/DragLayer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/DragLayer;->lambda$new$1()V

    return-void
.end method

.method public static synthetic b(Lcom/anagh/openliquid/internal/DragLayer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/DragLayer;->lambda$new$0()V

    return-void
.end method

.method public static bridge synthetic c(Lcom/anagh/openliquid/internal/DragLayer;)Lcom/anagh/openliquid/internal/Launcher;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mLauncher:Lcom/anagh/openliquid/internal/Launcher;

    return-object p0
.end method

.method public static bridge synthetic d(Lcom/anagh/openliquid/internal/DragLayer;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayView:Landroid/view/View;

    return-object p0
.end method

.method private drawPageHints(Landroid/graphics/Canvas;)V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mShowPageHints:Z

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mLauncher:Lcom/anagh/openliquid/internal/Launcher;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    iget-boolean v3, p0, Lcom/anagh/openliquid/internal/DragLayer;->mIsRtl:Z

    .line 20
    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    add-int/lit8 v3, v2, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    add-int/lit8 v3, v2, -0x1

    .line 27
    .line 28
    :goto_0
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Lcom/anagh/openliquid/internal/CellLayout;

    .line 33
    .line 34
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/DragLayer;->mIsRtl:Z

    .line 35
    .line 36
    if-eqz v4, :cond_1

    .line 37
    .line 38
    add-int/lit8 v2, v2, -0x1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 42
    .line 43
    :goto_1
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Lcom/anagh/openliquid/internal/CellLayout;

    .line 48
    .line 49
    if-eqz v3, :cond_3

    .line 50
    .line 51
    iget-boolean v2, v3, Lcom/anagh/openliquid/internal/CellLayout;->s:Z

    .line 52
    .line 53
    if-eqz v2, :cond_3

    .line 54
    .line 55
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mInScrollArea:Z

    .line 56
    .line 57
    if-eqz v2, :cond_2

    .line 58
    .line 59
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/CellLayout;->getIsDragOverlapping()Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-eqz v2, :cond_2

    .line 64
    .line 65
    iget-object v2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mLeftHoverDrawableActive:Landroid/graphics/drawable/Drawable;

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_2
    iget-object v2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mLeftHoverDrawable:Landroid/graphics/drawable/Drawable;

    .line 69
    .line 70
    :goto_2
    iget-object v3, p0, Lcom/anagh/openliquid/internal/DragLayer;->mScrollChildPosition:Landroid/graphics/Rect;

    .line 71
    .line 72
    iget v3, v3, Landroid/graphics/Rect;->top:I

    .line 73
    .line 74
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    iget-object v5, p0, Lcom/anagh/openliquid/internal/DragLayer;->mScrollChildPosition:Landroid/graphics/Rect;

    .line 79
    .line 80
    iget v5, v5, Landroid/graphics/Rect;->bottom:I

    .line 81
    .line 82
    const/4 v6, 0x0

    .line 83
    invoke-virtual {v2, v6, v3, v4, v5}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 87
    .line 88
    .line 89
    :cond_3
    if-eqz v0, :cond_5

    .line 90
    .line 91
    iget-boolean v2, v0, Lcom/anagh/openliquid/internal/CellLayout;->s:Z

    .line 92
    .line 93
    if-eqz v2, :cond_5

    .line 94
    .line 95
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mInScrollArea:Z

    .line 96
    .line 97
    if-eqz v2, :cond_4

    .line 98
    .line 99
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getIsDragOverlapping()Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_4

    .line 104
    .line 105
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mRightHoverDrawableActive:Landroid/graphics/drawable/Drawable;

    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mRightHoverDrawable:Landroid/graphics/drawable/Drawable;

    .line 109
    .line 110
    :goto_3
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    sub-int v2, v1, v2

    .line 115
    .line 116
    iget-object v3, p0, Lcom/anagh/openliquid/internal/DragLayer;->mScrollChildPosition:Landroid/graphics/Rect;

    .line 117
    .line 118
    iget v4, v3, Landroid/graphics/Rect;->top:I

    .line 119
    .line 120
    iget v3, v3, Landroid/graphics/Rect;->bottom:I

    .line 121
    .line 122
    invoke-virtual {v0, v2, v4, v1, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 126
    .line 127
    .line 128
    :cond_5
    return-void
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

.method public static bridge synthetic e(Lcom/anagh/openliquid/internal/DragLayer;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mIsRecordingBackdrop:Z

    return-void
.end method

.method private finishRealOverlayWarmup(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mShaderWarmupNextStepRunnable:Ljava/lang/Runnable;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mShaderWarmupReleaseRunnable:Ljava/lang/Runnable;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    iput v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mRealWarmupStep:I

    .line 13
    .line 14
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 15
    .line 16
    const/16 v1, 0x1f

    .line 17
    .line 18
    if-lt v0, v1, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/i0;->c()V

    .line 25
    .line 26
    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 30
    .line 31
    if-nez p1, :cond_0

    .line 32
    .line 33
    iget-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/i0;->a()V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
    .line 39
.end method

.method private handleTouchDown(Landroid/view/MotionEvent;Z)Z
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lcom/anagh/openliquid/internal/DragLayer;->mHitRect:Landroid/graphics/Rect;

    .line 6
    .line 7
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getX()F

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    float-to-int v3, v3

    .line 12
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getY()F

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    float-to-int v4, v4

    .line 17
    iget-object v5, v0, Lcom/anagh/openliquid/internal/DragLayer;->mResizeFrames:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 20
    .line 21
    .line 22
    move-result v6

    .line 23
    const/4 v8, 0x0

    .line 24
    :cond_0
    :goto_0
    const/4 v9, 0x1

    .line 25
    if-ge v8, v6, :cond_f

    .line 26
    .line 27
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v10

    .line 31
    add-int/lit8 v8, v8, 0x1

    .line 32
    .line 33
    check-cast v10, Lcom/anagh/openliquid/internal/f;

    .line 34
    .line 35
    invoke-virtual {v10, v2}, Landroid/view/View;->getHitRect(Landroid/graphics/Rect;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2, v3, v4}, Landroid/graphics/Rect;->contains(II)Z

    .line 39
    .line 40
    .line 41
    move-result v11

    .line 42
    if-eqz v11, :cond_e

    .line 43
    .line 44
    invoke-virtual {v10}, Landroid/view/View;->getLeft()I

    .line 45
    .line 46
    .line 47
    move-result v11

    .line 48
    sub-int v11, v3, v11

    .line 49
    .line 50
    invoke-virtual {v10}, Landroid/view/View;->getTop()I

    .line 51
    .line 52
    .line 53
    move-result v12

    .line 54
    sub-int v12, v4, v12

    .line 55
    .line 56
    iget v13, v10, Lcom/anagh/openliquid/internal/f;->H:I

    .line 57
    .line 58
    and-int/lit8 v14, v13, 0x1

    .line 59
    .line 60
    if-eqz v14, :cond_1

    .line 61
    .line 62
    const/4 v14, 0x1

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    const/4 v14, 0x0

    .line 65
    :goto_1
    and-int/lit8 v13, v13, 0x2

    .line 66
    .line 67
    if-eqz v13, :cond_2

    .line 68
    .line 69
    const/4 v13, 0x1

    .line 70
    goto :goto_2

    .line 71
    :cond_2
    const/4 v13, 0x0

    .line 72
    :goto_2
    iget v15, v10, Lcom/anagh/openliquid/internal/f;->u:I

    .line 73
    .line 74
    if-ge v11, v15, :cond_3

    .line 75
    .line 76
    if-eqz v14, :cond_3

    .line 77
    .line 78
    const/4 v7, 0x1

    .line 79
    :goto_3
    const/16 v16, 0x0

    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_3
    const/4 v7, 0x0

    .line 83
    goto :goto_3

    .line 84
    :goto_4
    iput-boolean v7, v10, Lcom/anagh/openliquid/internal/f;->z:Z

    .line 85
    .line 86
    invoke-virtual {v10}, Landroid/view/View;->getWidth()I

    .line 87
    .line 88
    .line 89
    move-result v7

    .line 90
    sub-int/2addr v7, v15

    .line 91
    if-le v11, v7, :cond_4

    .line 92
    .line 93
    if-eqz v14, :cond_4

    .line 94
    .line 95
    const/4 v7, 0x1

    .line 96
    goto :goto_5

    .line 97
    :cond_4
    const/4 v7, 0x0

    .line 98
    :goto_5
    iput-boolean v7, v10, Lcom/anagh/openliquid/internal/f;->A:Z

    .line 99
    .line 100
    iget v7, v10, Lcom/anagh/openliquid/internal/f;->Q:I

    .line 101
    .line 102
    add-int/2addr v7, v15

    .line 103
    if-ge v12, v7, :cond_5

    .line 104
    .line 105
    if-eqz v13, :cond_5

    .line 106
    .line 107
    const/4 v7, 0x1

    .line 108
    goto :goto_6

    .line 109
    :cond_5
    const/4 v7, 0x0

    .line 110
    :goto_6
    iput-boolean v7, v10, Lcom/anagh/openliquid/internal/f;->B:Z

    .line 111
    .line 112
    invoke-virtual {v10}, Landroid/view/View;->getHeight()I

    .line 113
    .line 114
    .line 115
    move-result v7

    .line 116
    sub-int/2addr v7, v15

    .line 117
    iget v11, v10, Lcom/anagh/openliquid/internal/f;->R:I

    .line 118
    .line 119
    add-int/2addr v7, v11

    .line 120
    if-le v12, v7, :cond_6

    .line 121
    .line 122
    if-eqz v13, :cond_6

    .line 123
    .line 124
    const/4 v7, 0x1

    .line 125
    goto :goto_7

    .line 126
    :cond_6
    const/4 v7, 0x0

    .line 127
    :goto_7
    iput-boolean v7, v10, Lcom/anagh/openliquid/internal/f;->C:Z

    .line 128
    .line 129
    iget-boolean v11, v10, Lcom/anagh/openliquid/internal/f;->z:Z

    .line 130
    .line 131
    if-nez v11, :cond_8

    .line 132
    .line 133
    iget-boolean v11, v10, Lcom/anagh/openliquid/internal/f;->A:Z

    .line 134
    .line 135
    if-nez v11, :cond_8

    .line 136
    .line 137
    iget-boolean v11, v10, Lcom/anagh/openliquid/internal/f;->B:Z

    .line 138
    .line 139
    if-nez v11, :cond_8

    .line 140
    .line 141
    if-eqz v7, :cond_7

    .line 142
    .line 143
    goto :goto_8

    .line 144
    :cond_7
    const/4 v7, 0x0

    .line 145
    goto :goto_9

    .line 146
    :cond_8
    :goto_8
    const/4 v7, 0x1

    .line 147
    :goto_9
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredWidth()I

    .line 148
    .line 149
    .line 150
    move-result v11

    .line 151
    iput v11, v10, Lcom/anagh/openliquid/internal/f;->D:I

    .line 152
    .line 153
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredHeight()I

    .line 154
    .line 155
    .line 156
    move-result v11

    .line 157
    iput v11, v10, Lcom/anagh/openliquid/internal/f;->E:I

    .line 158
    .line 159
    invoke-virtual {v10}, Landroid/view/View;->getLeft()I

    .line 160
    .line 161
    .line 162
    move-result v11

    .line 163
    iput v11, v10, Lcom/anagh/openliquid/internal/f;->F:I

    .line 164
    .line 165
    invoke-virtual {v10}, Landroid/view/View;->getTop()I

    .line 166
    .line 167
    .line 168
    move-result v11

    .line 169
    iput v11, v10, Lcom/anagh/openliquid/internal/f;->G:I

    .line 170
    .line 171
    if-eqz v7, :cond_d

    .line 172
    .line 173
    iget-object v11, v10, Lcom/anagh/openliquid/internal/f;->o:Landroid/widget/ImageView;

    .line 174
    .line 175
    iget-boolean v12, v10, Lcom/anagh/openliquid/internal/f;->z:Z

    .line 176
    .line 177
    const/4 v13, 0x0

    .line 178
    const/high16 v14, 0x3f800000    # 1.0f

    .line 179
    .line 180
    if-eqz v12, :cond_9

    .line 181
    .line 182
    const/high16 v12, 0x3f800000    # 1.0f

    .line 183
    .line 184
    goto :goto_a

    .line 185
    :cond_9
    const/4 v12, 0x0

    .line 186
    :goto_a
    invoke-virtual {v11, v12}, Landroid/view/View;->setAlpha(F)V

    .line 187
    .line 188
    .line 189
    iget-object v11, v10, Lcom/anagh/openliquid/internal/f;->p:Landroid/widget/ImageView;

    .line 190
    .line 191
    iget-boolean v12, v10, Lcom/anagh/openliquid/internal/f;->A:Z

    .line 192
    .line 193
    if-eqz v12, :cond_a

    .line 194
    .line 195
    const/high16 v12, 0x3f800000    # 1.0f

    .line 196
    .line 197
    goto :goto_b

    .line 198
    :cond_a
    const/4 v12, 0x0

    .line 199
    :goto_b
    invoke-virtual {v11, v12}, Landroid/view/View;->setAlpha(F)V

    .line 200
    .line 201
    .line 202
    iget-object v11, v10, Lcom/anagh/openliquid/internal/f;->q:Landroid/widget/ImageView;

    .line 203
    .line 204
    iget-boolean v12, v10, Lcom/anagh/openliquid/internal/f;->B:Z

    .line 205
    .line 206
    if-eqz v12, :cond_b

    .line 207
    .line 208
    const/high16 v12, 0x3f800000    # 1.0f

    .line 209
    .line 210
    goto :goto_c

    .line 211
    :cond_b
    const/4 v12, 0x0

    .line 212
    :goto_c
    invoke-virtual {v11, v12}, Landroid/view/View;->setAlpha(F)V

    .line 213
    .line 214
    .line 215
    iget-object v11, v10, Lcom/anagh/openliquid/internal/f;->r:Landroid/widget/ImageView;

    .line 216
    .line 217
    iget-boolean v12, v10, Lcom/anagh/openliquid/internal/f;->C:Z

    .line 218
    .line 219
    if-eqz v12, :cond_c

    .line 220
    .line 221
    const/high16 v13, 0x3f800000    # 1.0f

    .line 222
    .line 223
    :cond_c
    invoke-virtual {v11, v13}, Landroid/view/View;->setAlpha(F)V

    .line 224
    .line 225
    .line 226
    :cond_d
    if-eqz v7, :cond_0

    .line 227
    .line 228
    iput-object v10, v0, Lcom/anagh/openliquid/internal/DragLayer;->mCurrentResizeFrame:Lcom/anagh/openliquid/internal/f;

    .line 229
    .line 230
    iput v3, v0, Lcom/anagh/openliquid/internal/DragLayer;->mXDown:I

    .line 231
    .line 232
    iput v4, v0, Lcom/anagh/openliquid/internal/DragLayer;->mYDown:I

    .line 233
    .line 234
    invoke-virtual {v0, v9}, Landroid/view/ViewGroup;->requestDisallowInterceptTouchEvent(Z)V

    .line 235
    .line 236
    .line 237
    return v9

    .line 238
    :cond_e
    const/16 v16, 0x0

    .line 239
    .line 240
    goto/16 :goto_0

    .line 241
    .line 242
    :cond_f
    const/16 v16, 0x0

    .line 243
    .line 244
    iget-object v2, v0, Lcom/anagh/openliquid/internal/DragLayer;->mLauncher:Lcom/anagh/openliquid/internal/Launcher;

    .line 245
    .line 246
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Workspace;->getOpenFolder()Lcom/anagh/openliquid/internal/Folder;

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    if-eqz v2, :cond_13

    .line 255
    .line 256
    if-eqz p2, :cond_13

    .line 257
    .line 258
    iget-boolean v3, v2, Lcom/anagh/openliquid/internal/Folder;->a0:Z

    .line 259
    .line 260
    if-eqz v3, :cond_10

    .line 261
    .line 262
    invoke-direct {v0, v2, v1}, Lcom/anagh/openliquid/internal/DragLayer;->isEventOverFolderTextRegion(Lcom/anagh/openliquid/internal/Folder;Landroid/view/MotionEvent;)Z

    .line 263
    .line 264
    .line 265
    move-result v3

    .line 266
    if-nez v3, :cond_10

    .line 267
    .line 268
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Folder;->O()V

    .line 269
    .line 270
    .line 271
    return v9

    .line 272
    :cond_10
    invoke-direct {v0, v2, v1}, Lcom/anagh/openliquid/internal/DragLayer;->isEventOverFolder(Lcom/anagh/openliquid/internal/Folder;Landroid/view/MotionEvent;)Z

    .line 273
    .line 274
    .line 275
    move-result v2

    .line 276
    if-nez v2, :cond_13

    .line 277
    .line 278
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/DragLayer;->isOpenFloatingMenu()Z

    .line 279
    .line 280
    .line 281
    move-result v2

    .line 282
    if-eqz v2, :cond_11

    .line 283
    .line 284
    goto :goto_d

    .line 285
    :cond_11
    invoke-direct {v0}, Lcom/anagh/openliquid/internal/DragLayer;->isInAccessibleDrag()Z

    .line 286
    .line 287
    .line 288
    move-result v2

    .line 289
    if-eqz v2, :cond_12

    .line 290
    .line 291
    invoke-direct/range {p0 .. p1}, Lcom/anagh/openliquid/internal/DragLayer;->isEventOverDropTargetBar(Landroid/view/MotionEvent;)Z

    .line 292
    .line 293
    .line 294
    move-result v1

    .line 295
    xor-int/2addr v1, v9

    .line 296
    return v1

    .line 297
    :cond_12
    iget-object v1, v0, Lcom/anagh/openliquid/internal/DragLayer;->mLauncher:Lcom/anagh/openliquid/internal/Launcher;

    .line 298
    .line 299
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->closeFolder()V

    .line 300
    .line 301
    .line 302
    return v9

    .line 303
    :cond_13
    :goto_d
    return v16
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

.method private handleTouchDownEditMenu(Landroid/view/MotionEvent;Z)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mLauncher:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getEditMenu()Ln3/j;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/DragLayer;->isOpenEditMenu()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    invoke-direct {p0, v0, p1}, Lcom/anagh/openliquid/internal/DragLayer;->isEventOverEditMenu(Ln3/j;Landroid/view/MotionEvent;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    iget-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mLauncher:Lcom/anagh/openliquid/internal/Launcher;

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->closeEditMenu()V

    .line 26
    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    return p1

    .line 30
    :cond_0
    const/4 p1, 0x0

    .line 31
    return p1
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

.method private handleTouchDownFloatingMenu(Landroid/view/MotionEvent;Z)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mLauncher:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getFloatingMenu()Lt3/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/DragLayer;->isOpenFloatingMenu()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    invoke-direct {p0, v0, p1}, Lcom/anagh/openliquid/internal/DragLayer;->isEventOverFloatingMenu(Lt3/e;Landroid/view/MotionEvent;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    iget-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mLauncher:Lcom/anagh/openliquid/internal/Launcher;

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->closeFloatingMenu()V

    .line 26
    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    return p1

    .line 30
    :cond_0
    const/4 p1, 0x0

    .line 31
    return p1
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

.method private static invalidateLiquidGlassSubtree(Landroid/view/View;)V
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    instance-of v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 9
    .line 10
    .line 11
    :cond_1
    instance-of v0, p0, Landroid/view/ViewGroup;

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    check-cast p0, Landroid/view/ViewGroup;

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v1, 0x0

    .line 22
    :goto_0
    if-ge v1, v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-static {v2}, Lcom/anagh/openliquid/internal/DragLayer;->invalidateLiquidGlassSubtree(Landroid/view/View;)V

    .line 29
    .line 30
    .line 31
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    :goto_1
    return-void
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method private isEventOverDropTargetBar(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mHitRect:Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    float-to-int v1, v1

    .line 8
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    float-to-int p1, p1

    .line 13
    invoke-virtual {v0, v1, p1}, Landroid/graphics/Rect;->contains(II)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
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

.method private isEventOverEditMenu(Ln3/j;Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mHitRect:Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/anagh/openliquid/internal/DragLayer;->getDescendantRectRelativeToSelf(Landroid/view/View;Landroid/graphics/Rect;)F

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mHitRect:Landroid/graphics/Rect;

    .line 7
    .line 8
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    float-to-int v0, v0

    .line 13
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    float-to-int p2, p2

    .line 18
    invoke-virtual {p1, v0, p2}, Landroid/graphics/Rect;->contains(II)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1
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

.method private isEventOverFloatingMenu(Lt3/e;Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mHitRect:Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/anagh/openliquid/internal/DragLayer;->getDescendantRectRelativeToSelf(Landroid/view/View;Landroid/graphics/Rect;)F

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mHitRect:Landroid/graphics/Rect;

    .line 7
    .line 8
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    float-to-int v0, v0

    .line 13
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    float-to-int p2, p2

    .line 18
    invoke-virtual {p1, v0, p2}, Landroid/graphics/Rect;->contains(II)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1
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

.method private isEventOverFolder(Lcom/anagh/openliquid/internal/Folder;Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mHitRect:Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/anagh/openliquid/internal/DragLayer;->getDescendantRectRelativeToSelf(Landroid/view/View;Landroid/graphics/Rect;)F

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mHitRect:Landroid/graphics/Rect;

    .line 7
    .line 8
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    float-to-int v0, v0

    .line 13
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    float-to-int p2, p2

    .line 18
    invoke-virtual {p1, v0, p2}, Landroid/graphics/Rect;->contains(II)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1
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

.method private isEventOverFolderTextRegion(Lcom/anagh/openliquid/internal/Folder;Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Folder;->getEditTextRegion()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mHitRect:Landroid/graphics/Rect;

    .line 6
    .line 7
    invoke-virtual {p0, p1, v0}, Lcom/anagh/openliquid/internal/DragLayer;->getDescendantRectRelativeToSelf(Landroid/view/View;Landroid/graphics/Rect;)F

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mHitRect:Landroid/graphics/Rect;

    .line 11
    .line 12
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    float-to-int v0, v0

    .line 17
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    float-to-int p2, p2

    .line 22
    invoke-virtual {p1, v0, p2}, Landroid/graphics/Rect;->contains(II)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    return p1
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

.method private isInAccessibleDrag()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->b()Lcom/anagh/openliquid/internal/T1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lcom/anagh/openliquid/internal/T1;->f:Lg3/d;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, v0, Lg3/d;->m:LG/d;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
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

.method private static isViewOrDescendant(Landroid/view/View;Landroid/view/View;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_3

    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    goto :goto_1

    .line 7
    :cond_0
    :goto_0
    if-eqz p0, :cond_3

    .line 8
    .line 9
    if-ne p0, p1, :cond_1

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    instance-of v1, p0, Landroid/view/View;

    .line 18
    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    check-cast p0, Landroid/view/View;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    const/4 p0, 0x0

    .line 25
    goto :goto_0

    .line 26
    :cond_3
    :goto_1
    return v0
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

.method private synthetic lambda$new$0()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mRealWarmupStep:I

    .line 2
    .line 3
    if-ltz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 10
    .line 11
    .line 12
    :cond_0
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
.end method

.method private synthetic lambda$new$1()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/anagh/openliquid/internal/DragLayer;->finishRealOverlayWarmup(Z)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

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
.end method

.method private sendTapOutsideFolderAccessibilityEvent(Z)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "accessibility"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/view/accessibility/AccessibilityManager;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    const p1, 0x7f1200c7

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const p1, 0x7f1200c6

    .line 28
    .line 29
    .line 30
    :goto_0
    const/16 v1, 0x8

    .line 31
    .line 32
    invoke-static {v1}, Landroid/view/accessibility/AccessibilityEvent;->obtain(I)Landroid/view/accessibility/AccessibilityEvent;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {p0, v1}, Landroid/view/View;->onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {v3, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-interface {v2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1}, Landroid/view/accessibility/AccessibilityManager;->sendAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 55
    .line 56
    .line 57
    :cond_1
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
    .line 108
.end method

.method private updateChildIndices()V
    .locals 3

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mTopViewIndex:I

    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    if-ge v1, v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    instance-of v2, v2, Lcom/anagh/openliquid/internal/o0;

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    iput v1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mTopViewIndex:I

    .line 20
    .line 21
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iput v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mChildCountOnLastUpdate:I

    .line 25
    .line 26
    return-void
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method


# virtual methods
.method public addChildrenForAccessibility(Ljava/util/ArrayList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroid/view/View;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mLauncher:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->isShaking()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mLauncher:Lcom/anagh/openliquid/internal/Launcher;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->getOpenFolder()Lcom/anagh/openliquid/internal/Folder;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->addChildrenForAccessibility(Ljava/util/ArrayList;)V

    .line 27
    .line 28
    .line 29
    return-void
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

.method public addResizeFrame(Lcom/anagh/openliquid/internal/i1;Lcom/anagh/openliquid/internal/a2;Lcom/anagh/openliquid/internal/CellLayout;)V
    .locals 1

    .line 1
    new-instance p1, Lcom/anagh/openliquid/internal/f;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p1, v0, p2, p3, p0}, Lcom/anagh/openliquid/internal/f;-><init>(Landroid/content/Context;Lcom/anagh/openliquid/internal/a2;Lcom/anagh/openliquid/internal/CellLayout;Lcom/anagh/openliquid/internal/DragLayer;)V

    .line 8
    .line 9
    .line 10
    new-instance p2, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;

    .line 11
    .line 12
    const/4 p3, -0x1

    .line 13
    invoke-direct {p2, p3, p3}, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;-><init>(II)V

    .line 14
    .line 15
    .line 16
    const/4 p3, 0x1

    .line 17
    iput-boolean p3, p2, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->d:Z

    .line 18
    .line 19
    invoke-virtual {p0, p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 20
    .line 21
    .line 22
    iget-object p2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mResizeFrames:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    const/4 p2, 0x0

    .line 28
    invoke-virtual {p1, p2}, Lcom/anagh/openliquid/internal/f;->c(Z)V

    .line 29
    .line 30
    .line 31
    return-void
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
.end method

.method public animateView(Lcom/anagh/openliquid/internal/o0;Landroid/animation/ValueAnimator$AnimatorUpdateListener;ILandroid/animation/TimeInterpolator;Ljava/lang/Runnable;ILandroid/view/View;)V
    .locals 1

    .line 12
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mDropAnim:Landroid/animation/ValueAnimator;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 13
    :cond_0
    iput-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mDropView:Lcom/anagh/openliquid/internal/o0;

    .line 14
    iget-object p1, p1, Lcom/anagh/openliquid/internal/o0;->s:Landroid/animation/ValueAnimator;

    if-eqz p1, :cond_1

    .line 15
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->isRunning()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 16
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->cancel()V

    .line 17
    :cond_1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mDropView:Lcom/anagh/openliquid/internal/o0;

    const/4 v0, 0x0

    .line 18
    iput v0, p1, Lcom/anagh/openliquid/internal/o0;->u:F

    .line 19
    iput v0, p1, Lcom/anagh/openliquid/internal/o0;->t:F

    .line 20
    invoke-virtual {p1}, Landroid/view/View;->requestLayout()V

    if-eqz p7, :cond_2

    .line 21
    invoke-virtual {p7}, Landroid/view/View;->getScrollX()I

    move-result p1

    iput p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mAnchorViewInitialScrollX:I

    .line 22
    :cond_2
    iput-object p7, p0, Lcom/anagh/openliquid/internal/DragLayer;->mAnchorView:Landroid/view/View;

    .line 23
    new-instance p1, Landroid/animation/ValueAnimator;

    invoke-direct {p1}, Landroid/animation/ValueAnimator;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mDropAnim:Landroid/animation/ValueAnimator;

    .line 24
    invoke-virtual {p1, p4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 25
    iget-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mDropAnim:Landroid/animation/ValueAnimator;

    int-to-long p3, p3

    invoke-virtual {p1, p3, p4}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 26
    iget-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mDropAnim:Landroid/animation/ValueAnimator;

    const/4 p3, 0x2

    new-array p3, p3, [F

    fill-array-data p3, :array_0

    invoke-virtual {p1, p3}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    .line 27
    iget-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mDropAnim:Landroid/animation/ValueAnimator;

    invoke-virtual {p1, p2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 28
    iget-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mDropAnim:Landroid/animation/ValueAnimator;

    new-instance p2, Lcom/anagh/openliquid/internal/g0;

    invoke-direct {p2, p0, p5, p6}, Lcom/anagh/openliquid/internal/g0;-><init>(Lcom/anagh/openliquid/internal/DragLayer;Ljava/lang/Runnable;I)V

    invoke-virtual {p1, p2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 29
    iget-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mDropAnim:Landroid/animation/ValueAnimator;

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    return-void

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public animateView(Lcom/anagh/openliquid/internal/o0;Landroid/graphics/Rect;Landroid/graphics/Rect;FFFFFILandroid/view/animation/Interpolator;Landroid/view/animation/Interpolator;Ljava/lang/Runnable;ILandroid/view/View;)V
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v12, p2

    move-object/from16 v13, p3

    .line 1
    iget v0, v13, Landroid/graphics/Rect;->left:I

    iget v2, v12, Landroid/graphics/Rect;->left:I

    sub-int/2addr v0, v2

    int-to-double v2, v0

    iget v0, v13, Landroid/graphics/Rect;->top:I

    iget v4, v12, Landroid/graphics/Rect;->top:I

    sub-int/2addr v0, v4

    int-to-double v4, v0

    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->hypot(DD)D

    move-result-wide v2

    double-to-float v0, v2

    .line 2
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f0b0007

    .line 3
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getInteger(I)I

    move-result v3

    int-to-float v3, v3

    if-gez p9, :cond_1

    const v4, 0x7f0b0008

    .line 4
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getInteger(I)I

    move-result v4

    cmpg-float v5, v0, v3

    if-gez v5, :cond_0

    int-to-float v4, v4

    .line 5
    iget-object v5, v1, Lcom/anagh/openliquid/internal/DragLayer;->mCubicEaseOutInterpolator:Landroid/animation/TimeInterpolator;

    div-float/2addr v0, v3

    invoke-interface {v5, v0}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    move-result v0

    mul-float v0, v0, v4

    float-to-int v4, v0

    :cond_0
    const v0, 0x7f0b0009

    .line 6
    invoke-virtual {v2, v0}, Landroid/content/res/Resources;->getInteger(I)I

    move-result v0

    invoke-static {v4, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    move v14, v0

    goto :goto_0

    :cond_1
    move/from16 v14, p9

    :goto_0
    if-eqz p11, :cond_3

    if-nez p10, :cond_2

    goto :goto_2

    :cond_2
    const/4 v0, 0x0

    :goto_1
    move-object v15, v0

    goto :goto_3

    .line 7
    :cond_3
    :goto_2
    iget-object v0, v1, Lcom/anagh/openliquid/internal/DragLayer;->mCubicEaseOutInterpolator:Landroid/animation/TimeInterpolator;

    goto :goto_1

    .line 8
    :goto_3
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getAlpha()F

    move-result v11

    .line 9
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getScaleX()F

    move-result v6

    .line 10
    new-instance v0, Lcom/anagh/openliquid/internal/f0;

    move-object/from16 v2, p1

    move/from16 v10, p4

    move/from16 v5, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move/from16 v9, p8

    move-object/from16 v4, p10

    move-object/from16 v3, p11

    invoke-direct/range {v0 .. v13}, Lcom/anagh/openliquid/internal/f0;-><init>(Lcom/anagh/openliquid/internal/DragLayer;Lcom/anagh/openliquid/internal/o0;Landroid/view/animation/Interpolator;Landroid/view/animation/Interpolator;FFFFFFFLandroid/graphics/Rect;Landroid/graphics/Rect;)V

    move-object/from16 p7, p12

    move/from16 p8, p13

    move-object/from16 p9, p14

    move-object/from16 p4, v0

    move-object/from16 p2, v1

    move-object/from16 p3, v2

    move/from16 p5, v14

    move-object/from16 p6, v15

    .line 11
    invoke-virtual/range {p2 .. p9}, Lcom/anagh/openliquid/internal/DragLayer;->animateView(Lcom/anagh/openliquid/internal/o0;Landroid/animation/ValueAnimator$AnimatorUpdateListener;ILandroid/animation/TimeInterpolator;Ljava/lang/Runnable;ILandroid/view/View;)V

    return-void
.end method

.method public animateViewIntoPosition(Lcom/anagh/openliquid/internal/o0;IIIIFFFFFLjava/lang/Runnable;IILandroid/view/View;)V
    .locals 15

    move/from16 v0, p2

    move/from16 v1, p3

    move/from16 v2, p4

    move/from16 v3, p5

    .line 39
    new-instance v4, Landroid/graphics/Rect;

    .line 40
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getMeasuredWidth()I

    move-result v5

    add-int/2addr v5, v0

    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getMeasuredHeight()I

    move-result v6

    add-int/2addr v6, v1

    invoke-direct {v4, v0, v1, v5, v6}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 41
    new-instance v0, Landroid/graphics/Rect;

    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getMeasuredWidth()I

    move-result v1

    add-int/2addr v1, v2

    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getMeasuredHeight()I

    move-result v5

    add-int/2addr v5, v3

    invoke-direct {v0, v2, v3, v1, v5}, Landroid/graphics/Rect;-><init>(IIII)V

    const/4 v10, 0x0

    const/4 v11, 0x0

    move-object/from16 v1, p1

    move/from16 v5, p7

    move/from16 v6, p8

    move/from16 v7, p9

    move/from16 v8, p10

    move-object/from16 v12, p11

    move/from16 v13, p12

    move/from16 v9, p13

    move-object/from16 v14, p14

    move-object v3, v0

    move-object v2, v4

    move-object v0, p0

    move/from16 v4, p6

    .line 42
    invoke-virtual/range {v0 .. v14}, Lcom/anagh/openliquid/internal/DragLayer;->animateView(Lcom/anagh/openliquid/internal/o0;Landroid/graphics/Rect;Landroid/graphics/Rect;FFFFFILandroid/view/animation/Interpolator;Landroid/view/animation/Interpolator;Ljava/lang/Runnable;ILandroid/view/View;)V

    return-void
.end method

.method public animateViewIntoPosition(Lcom/anagh/openliquid/internal/o0;Landroid/view/View;ILjava/lang/Runnable;Landroid/view/View;)V
    .locals 15

    move-object/from16 v1, p2

    .line 7
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    check-cast v2, Lcom/anagh/openliquid/internal/V2;

    .line 8
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v3

    check-cast v3, Lcom/anagh/openliquid/internal/L;

    if-eqz v2, :cond_0

    .line 9
    invoke-virtual {v2, v1}, Lcom/anagh/openliquid/internal/V2;->g(Landroid/view/View;)V

    .line 10
    :cond_0
    new-instance v2, Landroid/graphics/Rect;

    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    move-object/from16 v4, p1

    .line 11
    invoke-virtual {p0, v4, v2}, Lcom/anagh/openliquid/internal/DragLayer;->getViewRectRelativeToSelf(Landroid/view/View;Landroid/graphics/Rect;)V

    .line 12
    invoke-virtual {v1}, Landroid/view/View;->getScaleX()F

    move-result v5

    .line 13
    iget v6, v3, Lcom/anagh/openliquid/internal/L;->k:I

    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    move-result v7

    int-to-float v7, v7

    const/high16 v8, 0x3f800000    # 1.0f

    sub-float v9, v8, v5

    mul-float v7, v7, v9

    const/high16 v10, 0x40000000    # 2.0f

    div-float/2addr v7, v10

    float-to-int v7, v7

    add-int/2addr v6, v7

    .line 14
    iget v3, v3, Lcom/anagh/openliquid/internal/L;->l:I

    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    move-result v7

    int-to-float v7, v7

    mul-float v7, v7, v9

    div-float/2addr v7, v10

    float-to-int v7, v7

    add-int/2addr v3, v7

    filled-new-array {v6, v3}, [I

    move-result-object v3

    .line 15
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v6

    check-cast v6, Landroid/view/View;

    invoke-virtual {p0, v6, v3}, Lcom/anagh/openliquid/internal/DragLayer;->getDescendantCoordRelativeToSelf(Landroid/view/View;[I)F

    move-result v6

    mul-float v6, v6, v5

    const/4 v5, 0x0

    .line 16
    aget v5, v3, v5

    const/4 v7, 0x1

    .line 17
    aget v3, v3, v7

    .line 18
    instance-of v7, v1, Landroid/widget/TextView;

    if-eqz v7, :cond_2

    .line 19
    move-object v7, v1

    check-cast v7, Landroid/widget/TextView;

    .line 20
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/o0;->getIntrinsicIconScaleFactor()F

    move-result v9

    div-float v9, v6, v9

    .line 21
    invoke-virtual {v7}, Landroid/view/View;->getPaddingTop()I

    move-result v7

    int-to-float v7, v7

    mul-float v7, v7, v9

    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    move-result v7

    add-int/2addr v7, v3

    int-to-float v3, v7

    .line 22
    invoke-virtual {v4}, Landroid/view/View;->getMeasuredHeight()I

    move-result v7

    int-to-float v7, v7

    sub-float/2addr v8, v9

    mul-float v8, v8, v7

    div-float/2addr v8, v10

    sub-float/2addr v3, v8

    float-to-int v3, v3

    .line 23
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/o0;->getDragVisualizeOffset()Landroid/graphics/Point;

    move-result-object v7

    if-eqz v7, :cond_1

    .line 24
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/o0;->getDragVisualizeOffset()Landroid/graphics/Point;

    move-result-object v7

    iget v7, v7, Landroid/graphics/Point;->y:I

    int-to-float v7, v7

    mul-float v7, v7, v9

    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    move-result v7

    sub-int/2addr v3, v7

    .line 25
    :cond_1
    invoke-virtual {v4}, Landroid/view/View;->getMeasuredWidth()I

    move-result v7

    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    move-result v8

    int-to-float v8, v8

    mul-float v6, v6, v8

    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    move-result v6

    sub-int/2addr v7, v6

    div-int/lit8 v7, v7, 0x2

    sub-int/2addr v5, v7

    move v4, v5

    :goto_0
    move v5, v3

    goto :goto_2

    .line 26
    :cond_2
    instance-of v7, v1, Lcom/anagh/openliquid/internal/FolderIcon;

    if-eqz v7, :cond_3

    .line 27
    invoke-virtual {v1}, Landroid/view/View;->getPaddingTop()I

    move-result v7

    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/o0;->getDragRegionTop()I

    move-result v9

    sub-int/2addr v7, v9

    int-to-float v7, v7

    mul-float v7, v7, v6

    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    move-result v7

    add-int/2addr v7, v3

    int-to-float v3, v7

    mul-float v7, v6, v10

    div-float/2addr v7, v10

    sub-float/2addr v3, v7

    float-to-int v3, v3

    int-to-float v3, v3

    sub-float/2addr v8, v6

    .line 28
    invoke-virtual {v4}, Landroid/view/View;->getMeasuredHeight()I

    move-result v7

    int-to-float v7, v7

    mul-float v8, v8, v7

    div-float/2addr v8, v10

    sub-float/2addr v3, v8

    float-to-int v3, v3

    .line 29
    invoke-virtual {v4}, Landroid/view/View;->getMeasuredWidth()I

    move-result v7

    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    move-result v8

    int-to-float v8, v8

    mul-float v8, v8, v6

    invoke-static {v8}, Ljava/lang/Math;->round(F)I

    move-result v8

    sub-int/2addr v7, v8

    div-int/lit8 v7, v7, 0x2

    :goto_1
    sub-int/2addr v5, v7

    move v4, v5

    move v9, v6

    goto :goto_0

    .line 30
    :cond_3
    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    move-result v7

    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    move-result v8

    sub-int/2addr v7, v8

    int-to-float v7, v7

    mul-float v7, v7, v6

    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    move-result v7

    div-int/lit8 v7, v7, 0x2

    sub-int/2addr v3, v7

    .line 31
    invoke-virtual {v4}, Landroid/view/View;->getMeasuredWidth()I

    move-result v7

    .line 32
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    move-result v8

    sub-int/2addr v7, v8

    int-to-float v7, v7

    mul-float v7, v7, v6

    .line 33
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    move-result v7

    div-int/lit8 v7, v7, 0x2

    goto :goto_1

    .line 34
    :goto_2
    iget v3, v2, Landroid/graphics/Rect;->left:I

    .line 35
    iget v2, v2, Landroid/graphics/Rect;->top:I

    const/4 v6, 0x4

    .line 36
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 37
    new-instance v11, Lcom/anagh/openliquid/internal/y1;

    const/4 v6, 0x2

    const/4 v7, 0x0

    move-object/from16 v8, p4

    invoke-direct {v11, v1, v8, v6, v7}, Lcom/anagh/openliquid/internal/y1;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    const/high16 v6, 0x3f800000    # 1.0f

    const/high16 v7, 0x3f800000    # 1.0f

    const/high16 v8, 0x3f800000    # 1.0f

    const/4 v12, 0x0

    move v10, v9

    move v0, v3

    move v3, v2

    move v2, v0

    move-object v0, p0

    move-object/from16 v1, p1

    move/from16 v13, p3

    move-object/from16 v14, p5

    .line 38
    invoke-virtual/range {v0 .. v14}, Lcom/anagh/openliquid/internal/DragLayer;->animateViewIntoPosition(Lcom/anagh/openliquid/internal/o0;IIIIFFFFFLjava/lang/Runnable;IILandroid/view/View;)V

    return-void
.end method

.method public animateViewIntoPosition(Lcom/anagh/openliquid/internal/o0;Landroid/view/View;Ljava/lang/Runnable;Landroid/view/View;)V
    .locals 6

    const/4 v3, -0x1

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v4, p3

    move-object v5, p4

    .line 6
    invoke-virtual/range {v0 .. v5}, Lcom/anagh/openliquid/internal/DragLayer;->animateViewIntoPosition(Lcom/anagh/openliquid/internal/o0;Landroid/view/View;ILjava/lang/Runnable;Landroid/view/View;)V

    return-void
.end method

.method public animateViewIntoPosition(Lcom/anagh/openliquid/internal/o0;[IFFFILjava/lang/Runnable;I)V
    .locals 16

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    .line 2
    invoke-virtual {v1, v2, v0}, Lcom/anagh/openliquid/internal/DragLayer;->getViewRectRelativeToSelf(Landroid/view/View;Landroid/graphics/Rect;)V

    .line 3
    iget v3, v0, Landroid/graphics/Rect;->left:I

    .line 4
    iget v4, v0, Landroid/graphics/Rect;->top:I

    const/4 v0, 0x0

    .line 5
    aget v5, p2, v0

    const/4 v0, 0x1

    aget v6, p2, v0

    const/high16 v9, 0x3f800000    # 1.0f

    const/4 v15, 0x0

    const/high16 v8, 0x3f800000    # 1.0f

    move/from16 v7, p3

    move/from16 v10, p4

    move/from16 v11, p5

    move/from16 v13, p6

    move-object/from16 v12, p7

    move/from16 v14, p8

    invoke-virtual/range {v1 .. v15}, Lcom/anagh/openliquid/internal/DragLayer;->animateViewIntoPosition(Lcom/anagh/openliquid/internal/o0;IIIIFFFFFLjava/lang/Runnable;IILandroid/view/View;)V

    return-void
.end method

.method public bringChildToFront(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->bringChildToFront(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayView:Landroid/view/View;

    .line 5
    .line 6
    if-eq p1, v0, :cond_0

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/View;->bringToFront()V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/DragLayer;->updateChildIndices()V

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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z
    .locals 0

    .line 1
    instance-of p1, p1, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;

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

.method public clearAllResizeFrames()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mResizeFrames:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mResizeFrames:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    :goto_0
    if-ge v2, v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    add-int/lit8 v2, v2, 0x1

    .line 23
    .line 24
    check-cast v3, Lcom/anagh/openliquid/internal/f;

    .line 25
    .line 26
    const/4 v4, 0x1

    .line 27
    invoke-virtual {v3, v4}, Lcom/anagh/openliquid/internal/f;->b(Z)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v3}, Landroid/view/View;->requestLayout()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mResizeFrames:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 40
    .line 41
    .line 42
    :cond_1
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

.method public clearAnimatedView()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mDropAnim:Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mDropView:Lcom/anagh/openliquid/internal/o0;

    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    iget-object v1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mDragController:Lcom/anagh/openliquid/internal/d0;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/o0;->b()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    iget-object v2, v0, Lcom/anagh/openliquid/internal/o0;->q:Lcom/anagh/openliquid/internal/DragLayer;

    .line 27
    .line 28
    invoke-virtual {v2, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    iget-object v0, v1, Lcom/anagh/openliquid/internal/d0;->k:Lcom/anagh/openliquid/internal/p0;

    .line 32
    .line 33
    iget-boolean v0, v0, Lcom/anagh/openliquid/internal/p0;->l:Z

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    new-instance v0, Ljava/util/ArrayList;

    .line 38
    .line 39
    iget-object v1, v1, Lcom/anagh/openliquid/internal/d0;->m:Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    const/4 v2, 0x0

    .line 49
    :goto_0
    if-ge v2, v1, :cond_2

    .line 50
    .line 51
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    add-int/lit8 v2, v2, 0x1

    .line 56
    .line 57
    check-cast v3, Lcom/anagh/openliquid/internal/c0;

    .line 58
    .line 59
    invoke-interface {v3}, Lcom/anagh/openliquid/internal/c0;->C()V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    const/4 v0, 0x0

    .line 64
    iput-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mDropView:Lcom/anagh/openliquid/internal/o0;

    .line 65
    .line 66
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 67
    .line 68
    .line 69
    return-void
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

.method public dismissOverlayView()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayView:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 4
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
.end method

.method public dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 48

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-boolean v0, v1, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 4
    .line 5
    const/16 v9, 0x1f

    .line 6
    .line 7
    if-eqz v0, :cond_69

    .line 8
    .line 9
    iget-object v0, v1, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropTarget:Landroid/view/View;

    .line 10
    .line 11
    if-eqz v0, :cond_69

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-ne v0, v1, :cond_69

    .line 18
    .line 19
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 20
    .line 21
    if-lt v0, v9, :cond_69

    .line 22
    .line 23
    iget-object v0, v1, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 24
    .line 25
    if-eqz v0, :cond_69

    .line 26
    .line 27
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_69

    .line 32
    .line 33
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-lez v0, :cond_69

    .line 42
    .line 43
    if-lez v5, :cond_69

    .line 44
    .line 45
    iget-object v6, v1, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayUnderlyingFolder:Landroid/view/View;

    .line 46
    .line 47
    if-eqz v6, :cond_0

    .line 48
    .line 49
    invoke-virtual {v6}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    if-ne v6, v1, :cond_0

    .line 54
    .line 55
    iget-object v6, v1, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayUnderlyingFolder:Landroid/view/View;

    .line 56
    .line 57
    invoke-virtual {v6}, Landroid/view/View;->isAttachedToWindow()Z

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    if-eqz v6, :cond_0

    .line 62
    .line 63
    iget-object v6, v1, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayUnderlyingFolder:Landroid/view/View;

    .line 64
    .line 65
    move-object v11, v6

    .line 66
    goto :goto_0

    .line 67
    :cond_0
    const/4 v11, 0x0

    .line 68
    :goto_0
    iget-object v12, v1, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 69
    .line 70
    iget-object v6, v1, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropTarget:Landroid/view/View;

    .line 71
    .line 72
    iget-object v7, v1, Lcom/anagh/openliquid/internal/DragLayer;->mExcludedFolderIcon:Landroid/view/View;

    .line 73
    .line 74
    iget-boolean v13, v1, Lcom/anagh/openliquid/internal/DragLayer;->mDrawExcludedIconOnTop:Z

    .line 75
    .line 76
    iget v14, v1, Lcom/anagh/openliquid/internal/DragLayer;->mBackgroundAlpha:F

    .line 77
    .line 78
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 82
    .line 83
    .line 84
    move-result v15

    .line 85
    const/16 v16, 0x0

    .line 86
    .line 87
    const/high16 v23, 0x437f0000    # 255.0f

    .line 88
    .line 89
    invoke-virtual {v1}, Landroid/view/View;->getDrawingTime()J

    .line 90
    .line 91
    .line 92
    move-result-wide v3

    .line 93
    const/16 v24, 0x0

    .line 94
    .line 95
    const/4 v8, -0x1

    .line 96
    const/4 v9, 0x0

    .line 97
    :goto_1
    if-ge v9, v15, :cond_3

    .line 98
    .line 99
    invoke-virtual {v1, v15, v9}, Lcom/anagh/openliquid/internal/DragLayer;->getChildDrawingOrder(II)I

    .line 100
    .line 101
    .line 102
    move-result v10

    .line 103
    invoke-virtual {v1, v10}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 104
    .line 105
    .line 106
    move-result-object v10

    .line 107
    if-ne v10, v6, :cond_1

    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_1
    if-eqz v11, :cond_2

    .line 111
    .line 112
    if-ne v10, v11, :cond_2

    .line 113
    .line 114
    move v8, v9

    .line 115
    :cond_2
    add-int/lit8 v9, v9, 0x1

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_3
    move v9, v15

    .line 119
    :goto_2
    if-eqz v11, :cond_4

    .line 120
    .line 121
    if-ltz v8, :cond_4

    .line 122
    .line 123
    if-ge v8, v9, :cond_4

    .line 124
    .line 125
    const/4 v10, 0x1

    .line 126
    goto :goto_3

    .line 127
    :cond_4
    const/4 v10, 0x0

    .line 128
    :goto_3
    if-eqz v10, :cond_5

    .line 129
    .line 130
    goto :goto_4

    .line 131
    :cond_5
    move v8, v9

    .line 132
    :goto_4
    move/from16 v27, v10

    .line 133
    .line 134
    move/from16 v18, v13

    .line 135
    .line 136
    const/4 v10, 0x0

    .line 137
    const/4 v13, 0x0

    .line 138
    :goto_5
    if-ge v10, v8, :cond_9

    .line 139
    .line 140
    invoke-virtual {v1, v15, v10}, Lcom/anagh/openliquid/internal/DragLayer;->getChildDrawingOrder(II)I

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    if-eqz v2, :cond_7

    .line 149
    .line 150
    if-eq v2, v6, :cond_7

    .line 151
    .line 152
    if-eq v2, v11, :cond_7

    .line 153
    .line 154
    move/from16 v19, v10

    .line 155
    .line 156
    instance-of v10, v2, Lcom/anagh/openliquid/internal/o0;

    .line 157
    .line 158
    if-nez v10, :cond_8

    .line 159
    .line 160
    iget-object v10, v1, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayView:Landroid/view/View;

    .line 161
    .line 162
    if-eq v2, v10, :cond_8

    .line 163
    .line 164
    instance-of v10, v2, Lcom/anagh/openliquid/internal/BlurScreenLayout;

    .line 165
    .line 166
    if-nez v10, :cond_8

    .line 167
    .line 168
    instance-of v2, v2, Lcom/anagh/openliquid/internal/BlurWallpaperBackground;

    .line 169
    .line 170
    if-eqz v2, :cond_6

    .line 171
    .line 172
    goto :goto_6

    .line 173
    :cond_6
    add-int/lit8 v13, v13, 0x1

    .line 174
    .line 175
    goto :goto_6

    .line 176
    :cond_7
    move/from16 v19, v10

    .line 177
    .line 178
    :cond_8
    :goto_6
    add-int/lit8 v10, v19, 0x1

    .line 179
    .line 180
    goto :goto_5

    .line 181
    :cond_9
    int-to-float v2, v0

    .line 182
    const/high16 v10, 0x3f000000    # 0.5f

    .line 183
    .line 184
    move/from16 v28, v9

    .line 185
    .line 186
    const/4 v9, 0x2

    .line 187
    move-wide/from16 v29, v3

    .line 188
    .line 189
    invoke-static {v9, v2, v10}, Lcom/google/android/gms/internal/ads/Up;->d(IFF)I

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    int-to-float v4, v5

    .line 194
    invoke-static {v9, v4, v10}, Lcom/google/android/gms/internal/ads/Up;->d(IFF)I

    .line 195
    .line 196
    .line 197
    move-result v10

    .line 198
    int-to-float v9, v3

    .line 199
    const/16 v19, -0x1

    .line 200
    .line 201
    div-float v17, v9, v2

    .line 202
    .line 203
    move/from16 v20, v2

    .line 204
    .line 205
    int-to-float v2, v10

    .line 206
    move/from16 v21, v18

    .line 207
    .line 208
    div-float v18, v2, v4

    .line 209
    .line 210
    div-float v9, v20, v9

    .line 211
    .line 212
    div-float/2addr v4, v2

    .line 213
    iget v2, v12, Lcom/anagh/openliquid/internal/i0;->t:I

    .line 214
    .line 215
    move-object/from16 v20, v6

    .line 216
    .line 217
    move-object/from16 v31, v7

    .line 218
    .line 219
    const-wide/16 v6, -0x1

    .line 220
    .line 221
    if-ne v2, v0, :cond_a

    .line 222
    .line 223
    iget v2, v12, Lcom/anagh/openliquid/internal/i0;->u:I

    .line 224
    .line 225
    if-eq v2, v5, :cond_b

    .line 226
    .line 227
    :cond_a
    iput v0, v12, Lcom/anagh/openliquid/internal/i0;->t:I

    .line 228
    .line 229
    iput v5, v12, Lcom/anagh/openliquid/internal/i0;->u:I

    .line 230
    .line 231
    iget-object v2, v12, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 232
    .line 233
    invoke-static {v2, v0, v5}, La5/a;->l(Landroid/graphics/RenderNode;II)V

    .line 234
    .line 235
    .line 236
    iget-object v2, v12, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 237
    .line 238
    invoke-static {v2}, Lcom/anagh/openliquid/internal/h0;->k(Landroid/graphics/RenderNode;)V

    .line 239
    .line 240
    .line 241
    iget-object v2, v12, Lcom/anagh/openliquid/internal/i0;->b:Landroid/graphics/RenderNode;

    .line 242
    .line 243
    invoke-static {v2, v3, v10}, La5/a;->l(Landroid/graphics/RenderNode;II)V

    .line 244
    .line 245
    .line 246
    iget-object v2, v12, Lcom/anagh/openliquid/internal/i0;->b:Landroid/graphics/RenderNode;

    .line 247
    .line 248
    invoke-static {v2}, Lcom/anagh/openliquid/internal/h0;->k(Landroid/graphics/RenderNode;)V

    .line 249
    .line 250
    .line 251
    iget-object v2, v12, Lcom/anagh/openliquid/internal/i0;->c:Landroid/graphics/RenderNode;

    .line 252
    .line 253
    invoke-static {v2, v3, v10}, La5/a;->l(Landroid/graphics/RenderNode;II)V

    .line 254
    .line 255
    .line 256
    iget-object v2, v12, Lcom/anagh/openliquid/internal/i0;->c:Landroid/graphics/RenderNode;

    .line 257
    .line 258
    invoke-static {v2}, Lcom/anagh/openliquid/internal/h0;->k(Landroid/graphics/RenderNode;)V

    .line 259
    .line 260
    .line 261
    const/4 v2, 0x1

    .line 262
    iput-boolean v2, v12, Lcom/anagh/openliquid/internal/i0;->D:Z

    .line 263
    .line 264
    iput-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->w:J

    .line 265
    .line 266
    iput-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->x:J

    .line 267
    .line 268
    iput-boolean v2, v12, Lcom/anagh/openliquid/internal/i0;->M:Z

    .line 269
    .line 270
    iput-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->J:J

    .line 271
    .line 272
    iput-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->K:J

    .line 273
    .line 274
    iput-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->S:J

    .line 275
    .line 276
    const/4 v2, -0x1

    .line 277
    iput v2, v12, Lcom/anagh/openliquid/internal/i0;->U:I

    .line 278
    .line 279
    iput v2, v12, Lcom/anagh/openliquid/internal/i0;->V:I

    .line 280
    .line 281
    :cond_b
    iget v2, v12, Lcom/anagh/openliquid/internal/i0;->z:F

    .line 282
    .line 283
    cmpl-float v2, v2, v14

    .line 284
    .line 285
    if-nez v2, :cond_c

    .line 286
    .line 287
    iget v2, v12, Lcom/anagh/openliquid/internal/i0;->A:I

    .line 288
    .line 289
    if-ne v2, v8, :cond_c

    .line 290
    .line 291
    iget v2, v12, Lcom/anagh/openliquid/internal/i0;->B:I

    .line 292
    .line 293
    if-eq v2, v13, :cond_d

    .line 294
    .line 295
    :cond_c
    iput v14, v12, Lcom/anagh/openliquid/internal/i0;->z:F

    .line 296
    .line 297
    iput v8, v12, Lcom/anagh/openliquid/internal/i0;->A:I

    .line 298
    .line 299
    iput v13, v12, Lcom/anagh/openliquid/internal/i0;->B:I

    .line 300
    .line 301
    const/4 v2, 0x1

    .line 302
    iput-boolean v2, v12, Lcom/anagh/openliquid/internal/i0;->D:Z

    .line 303
    .line 304
    :cond_d
    iget-boolean v2, v12, Lcom/anagh/openliquid/internal/i0;->D:Z

    .line 305
    .line 306
    const-wide/16 v32, 0x1

    .line 307
    .line 308
    if-nez v2, :cond_f

    .line 309
    .line 310
    iget-object v2, v12, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 311
    .line 312
    invoke-static {v2}, La5/a;->q(Landroid/graphics/RenderNode;)Z

    .line 313
    .line 314
    .line 315
    move-result v2

    .line 316
    if-nez v2, :cond_e

    .line 317
    .line 318
    goto :goto_7

    .line 319
    :cond_e
    move/from16 v19, v3

    .line 320
    .line 321
    move-wide/from16 v7, v29

    .line 322
    .line 323
    move-object/from16 v2, v31

    .line 324
    .line 325
    goto/16 :goto_e

    .line 326
    .line 327
    :cond_f
    :goto_7
    move-object/from16 v2, v31

    .line 328
    .line 329
    if-nez v27, :cond_10

    .line 330
    .line 331
    instance-of v13, v2, Lm3/i;

    .line 332
    .line 333
    if-eqz v13, :cond_10

    .line 334
    .line 335
    move-object v13, v2

    .line 336
    check-cast v13, Lm3/i;

    .line 337
    .line 338
    goto :goto_8

    .line 339
    :cond_10
    move-object/from16 v13, v24

    .line 340
    .line 341
    :goto_8
    const/4 v6, 0x1

    .line 342
    if-eqz v13, :cond_11

    .line 343
    .line 344
    invoke-interface {v13, v6}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 345
    .line 346
    .line 347
    :cond_11
    iput-boolean v6, v1, Lcom/anagh/openliquid/internal/DragLayer;->mIsRecordingBackdrop:Z

    .line 348
    .line 349
    iget-object v6, v12, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 350
    .line 351
    invoke-static {v6, v0, v5}, Lcom/anagh/openliquid/internal/h0;->b(Landroid/graphics/RenderNode;II)Landroid/graphics/RecordingCanvas;

    .line 352
    .line 353
    .line 354
    move-result-object v6

    .line 355
    cmpl-float v7, v14, v16

    .line 356
    .line 357
    if-lez v7, :cond_12

    .line 358
    .line 359
    mul-float v14, v14, v23

    .line 360
    .line 361
    float-to-int v7, v14

    .line 362
    shl-int/lit8 v7, v7, 0x18

    .line 363
    .line 364
    :try_start_0
    invoke-static {v6, v7}, Lcom/anagh/openliquid/internal/h0;->g(Landroid/graphics/RecordingCanvas;I)V

    .line 365
    .line 366
    .line 367
    goto :goto_9

    .line 368
    :catchall_0
    move-exception v0

    .line 369
    goto :goto_d

    .line 370
    :cond_12
    :goto_9
    const/4 v7, 0x0

    .line 371
    :goto_a
    if-ge v7, v8, :cond_18

    .line 372
    .line 373
    invoke-virtual {v1, v15, v7}, Lcom/anagh/openliquid/internal/DragLayer;->getChildDrawingOrder(II)I

    .line 374
    .line 375
    .line 376
    move-result v14

    .line 377
    invoke-virtual {v1, v14}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 378
    .line 379
    .line 380
    move-result-object v14

    .line 381
    move/from16 v19, v3

    .line 382
    .line 383
    if-eqz v14, :cond_13

    .line 384
    .line 385
    move-object/from16 v3, v20

    .line 386
    .line 387
    if-eq v14, v3, :cond_16

    .line 388
    .line 389
    if-eq v14, v11, :cond_16

    .line 390
    .line 391
    move-object/from16 v20, v3

    .line 392
    .line 393
    instance-of v3, v14, Lcom/anagh/openliquid/internal/o0;

    .line 394
    .line 395
    if-nez v3, :cond_13

    .line 396
    .line 397
    iget-object v3, v1, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayView:Landroid/view/View;

    .line 398
    .line 399
    if-eq v14, v3, :cond_13

    .line 400
    .line 401
    instance-of v3, v14, Lcom/anagh/openliquid/internal/BlurScreenLayout;

    .line 402
    .line 403
    if-nez v3, :cond_13

    .line 404
    .line 405
    instance-of v3, v14, Lcom/anagh/openliquid/internal/BlurWallpaperBackground;

    .line 406
    .line 407
    if-eqz v3, :cond_14

    .line 408
    .line 409
    :cond_13
    :goto_b
    move/from16 v16, v7

    .line 410
    .line 411
    move v3, v8

    .line 412
    move-wide/from16 v7, v29

    .line 413
    .line 414
    goto :goto_c

    .line 415
    :cond_14
    invoke-virtual {v14}, Landroid/view/View;->getVisibility()I

    .line 416
    .line 417
    .line 418
    move-result v3

    .line 419
    if-eqz v3, :cond_15

    .line 420
    .line 421
    invoke-virtual {v14}, Landroid/view/View;->getAnimation()Landroid/view/animation/Animation;

    .line 422
    .line 423
    .line 424
    move-result-object v3

    .line 425
    if-eqz v3, :cond_13

    .line 426
    .line 427
    :cond_15
    move/from16 v16, v7

    .line 428
    .line 429
    move v3, v8

    .line 430
    move-wide/from16 v7, v29

    .line 431
    .line 432
    invoke-virtual {v1, v6, v14, v7, v8}, Lcom/anagh/openliquid/internal/DragLayer;->drawChildForBackdrop(Landroid/graphics/Canvas;Landroid/view/View;J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 433
    .line 434
    .line 435
    goto :goto_c

    .line 436
    :cond_16
    move-object/from16 v20, v3

    .line 437
    .line 438
    goto :goto_b

    .line 439
    :goto_c
    add-int/lit8 v14, v16, 0x1

    .line 440
    .line 441
    move-wide/from16 v29, v7

    .line 442
    .line 443
    move v7, v14

    .line 444
    move v8, v3

    .line 445
    move/from16 v3, v19

    .line 446
    .line 447
    goto :goto_a

    .line 448
    :goto_d
    iget-object v2, v12, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 449
    .line 450
    invoke-static {v2}, Lcom/anagh/openliquid/internal/h0;->q(Landroid/graphics/RenderNode;)V

    .line 451
    .line 452
    .line 453
    const/4 v3, 0x0

    .line 454
    iput-boolean v3, v1, Lcom/anagh/openliquid/internal/DragLayer;->mIsRecordingBackdrop:Z

    .line 455
    .line 456
    if-eqz v13, :cond_17

    .line 457
    .line 458
    invoke-interface {v13, v3}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 459
    .line 460
    .line 461
    :cond_17
    throw v0

    .line 462
    :cond_18
    move/from16 v19, v3

    .line 463
    .line 464
    move-wide/from16 v7, v29

    .line 465
    .line 466
    const/4 v3, 0x0

    .line 467
    iget-object v6, v12, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 468
    .line 469
    invoke-static {v6}, Lcom/anagh/openliquid/internal/h0;->q(Landroid/graphics/RenderNode;)V

    .line 470
    .line 471
    .line 472
    iput-boolean v3, v1, Lcom/anagh/openliquid/internal/DragLayer;->mIsRecordingBackdrop:Z

    .line 473
    .line 474
    if-eqz v13, :cond_19

    .line 475
    .line 476
    invoke-interface {v13, v3}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 477
    .line 478
    .line 479
    :cond_19
    const/4 v6, 0x1

    .line 480
    iput-boolean v6, v12, Lcom/anagh/openliquid/internal/i0;->C:Z

    .line 481
    .line 482
    iput-boolean v3, v12, Lcom/anagh/openliquid/internal/i0;->D:Z

    .line 483
    .line 484
    iget-wide v13, v12, Lcom/anagh/openliquid/internal/i0;->v:J

    .line 485
    .line 486
    add-long v13, v13, v32

    .line 487
    .line 488
    iput-wide v13, v12, Lcom/anagh/openliquid/internal/i0;->v:J

    .line 489
    .line 490
    :goto_e
    const/4 v3, 0x0

    .line 491
    const/4 v6, 0x0

    .line 492
    :goto_f
    const v29, 0x3ba3d70a    # 0.005f

    .line 493
    .line 494
    .line 495
    move/from16 v13, v28

    .line 496
    .line 497
    if-ge v3, v13, :cond_1c

    .line 498
    .line 499
    invoke-virtual {v1, v15, v3}, Lcom/anagh/openliquid/internal/DragLayer;->getChildDrawingOrder(II)I

    .line 500
    .line 501
    .line 502
    move-result v14

    .line 503
    invoke-virtual {v1, v14}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 504
    .line 505
    .line 506
    move-result-object v14

    .line 507
    move/from16 v16, v3

    .line 508
    .line 509
    instance-of v3, v14, Lcom/anagh/openliquid/internal/BlurWallpaperBackground;

    .line 510
    .line 511
    if-eqz v3, :cond_1a

    .line 512
    .line 513
    invoke-virtual {v14}, Landroid/view/View;->getVisibility()I

    .line 514
    .line 515
    .line 516
    move-result v3

    .line 517
    if-eqz v3, :cond_1b

    .line 518
    .line 519
    invoke-virtual {v14}, Landroid/view/View;->getAnimation()Landroid/view/animation/Animation;

    .line 520
    .line 521
    .line 522
    move-result-object v3

    .line 523
    if-eqz v3, :cond_1a

    .line 524
    .line 525
    goto :goto_10

    .line 526
    :cond_1a
    move-object/from16 v3, p1

    .line 527
    .line 528
    goto :goto_11

    .line 529
    :cond_1b
    :goto_10
    invoke-virtual {v14}, Landroid/view/View;->getAlpha()F

    .line 530
    .line 531
    .line 532
    move-result v3

    .line 533
    cmpl-float v3, v3, v29

    .line 534
    .line 535
    if-lez v3, :cond_1a

    .line 536
    .line 537
    move-object/from16 v3, p1

    .line 538
    .line 539
    invoke-virtual {v1, v3, v14, v7, v8}, Lcom/anagh/openliquid/internal/DragLayer;->drawChildForBackdrop(Landroid/graphics/Canvas;Landroid/view/View;J)V

    .line 540
    .line 541
    .line 542
    const/4 v6, 0x1

    .line 543
    :goto_11
    add-int/lit8 v14, v16, 0x1

    .line 544
    .line 545
    move/from16 v28, v13

    .line 546
    .line 547
    move v3, v14

    .line 548
    goto :goto_f

    .line 549
    :cond_1c
    move-object/from16 v3, p1

    .line 550
    .line 551
    const v28, 0x3c23d70a    # 0.01f

    .line 552
    .line 553
    .line 554
    if-nez v6, :cond_21

    .line 555
    .line 556
    iget v6, v12, Lcom/anagh/openliquid/internal/i0;->y:F

    .line 557
    .line 558
    cmpl-float v6, v6, v28

    .line 559
    .line 560
    if-lez v6, :cond_21

    .line 561
    .line 562
    iget-object v6, v1, Lcom/anagh/openliquid/internal/DragLayer;->mLauncher:Lcom/anagh/openliquid/internal/Launcher;

    .line 563
    .line 564
    if-eqz v6, :cond_21

    .line 565
    .line 566
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 567
    .line 568
    .line 569
    move-result-object v6

    .line 570
    if-eqz v6, :cond_21

    .line 571
    .line 572
    iget-object v6, v1, Lcom/anagh/openliquid/internal/DragLayer;->mLauncher:Lcom/anagh/openliquid/internal/Launcher;

    .line 573
    .line 574
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 575
    .line 576
    .line 577
    move-result-object v6

    .line 578
    iget-object v14, v6, Ll3/f;->g:Landroid/graphics/Bitmap;

    .line 579
    .line 580
    if-eqz v14, :cond_21

    .line 581
    .line 582
    invoke-virtual {v14}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 583
    .line 584
    .line 585
    move-result v20

    .line 586
    if-nez v20, :cond_21

    .line 587
    .line 588
    move/from16 v20, v10

    .line 589
    .line 590
    iget v10, v12, Lcom/anagh/openliquid/internal/i0;->y:F

    .line 591
    .line 592
    mul-float v10, v10, v23

    .line 593
    .line 594
    invoke-static {v10}, Ljava/lang/Math;->round(F)I

    .line 595
    .line 596
    .line 597
    move-result v10

    .line 598
    move/from16 v22, v13

    .line 599
    .line 600
    invoke-virtual {v14}, Landroid/graphics/Bitmap;->getWidth()I

    .line 601
    .line 602
    .line 603
    move-result v13

    .line 604
    move/from16 v30, v15

    .line 605
    .line 606
    invoke-virtual {v14}, Landroid/graphics/Bitmap;->getHeight()I

    .line 607
    .line 608
    .line 609
    move-result v15

    .line 610
    if-lez v13, :cond_1d

    .line 611
    .line 612
    if-gtz v15, :cond_1e

    .line 613
    .line 614
    :cond_1d
    move-wide/from16 v36, v7

    .line 615
    .line 616
    move-object/from16 v31, v11

    .line 617
    .line 618
    goto/16 :goto_15

    .line 619
    .line 620
    :cond_1e
    invoke-virtual {v6}, Ll3/f;->m()I

    .line 621
    .line 622
    .line 623
    move-result v31

    .line 624
    if-lez v31, :cond_1f

    .line 625
    .line 626
    invoke-virtual {v6}, Ll3/f;->m()I

    .line 627
    .line 628
    .line 629
    move-result v31

    .line 630
    move-wide/from16 v36, v7

    .line 631
    .line 632
    move/from16 v7, v31

    .line 633
    .line 634
    goto :goto_12

    .line 635
    :cond_1f
    move-wide/from16 v36, v7

    .line 636
    .line 637
    move v7, v0

    .line 638
    :goto_12
    invoke-virtual {v6}, Ll3/f;->l()I

    .line 639
    .line 640
    .line 641
    move-result v8

    .line 642
    if-lez v8, :cond_20

    .line 643
    .line 644
    invoke-virtual {v6}, Ll3/f;->l()I

    .line 645
    .line 646
    .line 647
    move-result v8

    .line 648
    :goto_13
    move-object/from16 v31, v11

    .line 649
    .line 650
    goto :goto_14

    .line 651
    :cond_20
    move v8, v5

    .line 652
    goto :goto_13

    .line 653
    :goto_14
    iget-object v11, v12, Lcom/anagh/openliquid/internal/i0;->r:[I

    .line 654
    .line 655
    invoke-virtual {v1, v11}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 656
    .line 657
    .line 658
    iget-object v11, v12, Lcom/anagh/openliquid/internal/i0;->q:Landroid/graphics/Matrix;

    .line 659
    .line 660
    invoke-virtual {v11}, Landroid/graphics/Matrix;->reset()V

    .line 661
    .line 662
    .line 663
    iget-object v11, v12, Lcom/anagh/openliquid/internal/i0;->q:Landroid/graphics/Matrix;

    .line 664
    .line 665
    int-to-float v7, v7

    .line 666
    int-to-float v13, v13

    .line 667
    div-float/2addr v7, v13

    .line 668
    int-to-float v8, v8

    .line 669
    int-to-float v13, v15

    .line 670
    div-float/2addr v8, v13

    .line 671
    invoke-virtual {v11, v7, v8}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 672
    .line 673
    .line 674
    iget-object v7, v12, Lcom/anagh/openliquid/internal/i0;->q:Landroid/graphics/Matrix;

    .line 675
    .line 676
    iget v8, v6, Ll3/f;->l:I

    .line 677
    .line 678
    iget-object v11, v12, Lcom/anagh/openliquid/internal/i0;->r:[I

    .line 679
    .line 680
    const/16 v25, 0x0

    .line 681
    .line 682
    aget v11, v11, v25

    .line 683
    .line 684
    sub-int/2addr v8, v11

    .line 685
    int-to-float v8, v8

    .line 686
    iget v6, v6, Ll3/f;->m:I

    .line 687
    .line 688
    iget-object v11, v12, Lcom/anagh/openliquid/internal/i0;->r:[I

    .line 689
    .line 690
    const/16 v26, 0x1

    .line 691
    .line 692
    aget v11, v11, v26

    .line 693
    .line 694
    sub-int/2addr v6, v11

    .line 695
    int-to-float v6, v6

    .line 696
    invoke-virtual {v7, v8, v6}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 697
    .line 698
    .line 699
    iget-object v6, v12, Lcom/anagh/openliquid/internal/i0;->p:Landroid/graphics/Paint;

    .line 700
    .line 701
    const/16 v7, 0xff

    .line 702
    .line 703
    invoke-static {v7, v10}, Ljava/lang/Math;->min(II)I

    .line 704
    .line 705
    .line 706
    move-result v8

    .line 707
    const/4 v10, 0x0

    .line 708
    invoke-static {v10, v8}, Ljava/lang/Math;->max(II)I

    .line 709
    .line 710
    .line 711
    move-result v8

    .line 712
    invoke-virtual {v6, v8}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 713
    .line 714
    .line 715
    iget-object v6, v12, Lcom/anagh/openliquid/internal/i0;->q:Landroid/graphics/Matrix;

    .line 716
    .line 717
    iget-object v8, v12, Lcom/anagh/openliquid/internal/i0;->p:Landroid/graphics/Paint;

    .line 718
    .line 719
    invoke-virtual {v3, v14, v6, v8}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    .line 720
    .line 721
    .line 722
    goto :goto_16

    .line 723
    :cond_21
    move-wide/from16 v36, v7

    .line 724
    .line 725
    move/from16 v20, v10

    .line 726
    .line 727
    move-object/from16 v31, v11

    .line 728
    .line 729
    move/from16 v22, v13

    .line 730
    .line 731
    move/from16 v30, v15

    .line 732
    .line 733
    :goto_15
    const/16 v7, 0xff

    .line 734
    .line 735
    :goto_16
    iget v6, v12, Lcom/anagh/openliquid/internal/i0;->y:F

    .line 736
    .line 737
    cmpl-float v8, v6, v28

    .line 738
    .line 739
    if-lez v8, :cond_22

    .line 740
    .line 741
    const/4 v8, 0x1

    .line 742
    goto :goto_17

    .line 743
    :cond_22
    const/4 v8, 0x0

    .line 744
    :goto_17
    if-eqz v8, :cond_23

    .line 745
    .line 746
    const/high16 v10, 0x3e800000    # 0.25f

    .line 747
    .line 748
    mul-float v10, v10, v6

    .line 749
    .line 750
    mul-float v10, v10, v23

    .line 751
    .line 752
    invoke-static {v10}, Ljava/lang/Math;->round(F)I

    .line 753
    .line 754
    .line 755
    move-result v10

    .line 756
    goto :goto_18

    .line 757
    :cond_23
    const/4 v10, 0x0

    .line 758
    :goto_18
    const v11, 0x3f266666    # 0.65f

    .line 759
    .line 760
    .line 761
    const v38, 0x3f7eb852    # 0.995f

    .line 762
    .line 763
    .line 764
    const v39, 0x3eb33333    # 0.35f

    .line 765
    .line 766
    .line 767
    const/high16 v13, 0x3f800000    # 1.0f

    .line 768
    .line 769
    if-nez v8, :cond_28

    .line 770
    .line 771
    iget-boolean v14, v12, Lcom/anagh/openliquid/internal/i0;->F:Z

    .line 772
    .line 773
    if-eqz v14, :cond_24

    .line 774
    .line 775
    iget-object v14, v12, Lcom/anagh/openliquid/internal/i0;->b:Landroid/graphics/RenderNode;

    .line 776
    .line 777
    invoke-static {v14}, Lcom/anagh/openliquid/internal/h0;->D(Landroid/graphics/RenderNode;)V

    .line 778
    .line 779
    .line 780
    const/4 v14, 0x0

    .line 781
    iput-boolean v14, v12, Lcom/anagh/openliquid/internal/i0;->F:Z

    .line 782
    .line 783
    goto :goto_19

    .line 784
    :cond_24
    const/4 v14, 0x0

    .line 785
    :goto_19
    iget-boolean v15, v12, Lcom/anagh/openliquid/internal/i0;->E:Z

    .line 786
    .line 787
    if-eqz v15, :cond_25

    .line 788
    .line 789
    iget-object v15, v12, Lcom/anagh/openliquid/internal/i0;->b:Landroid/graphics/RenderNode;

    .line 790
    .line 791
    invoke-static {v15}, Lcom/google/android/gms/internal/ads/LD;->u(Landroid/graphics/RenderNode;)V

    .line 792
    .line 793
    .line 794
    iput-boolean v14, v12, Lcom/anagh/openliquid/internal/i0;->E:Z

    .line 795
    .line 796
    :cond_25
    iget-boolean v15, v12, Lcom/anagh/openliquid/internal/i0;->H:Z

    .line 797
    .line 798
    if-eqz v15, :cond_26

    .line 799
    .line 800
    iget-object v15, v12, Lcom/anagh/openliquid/internal/i0;->c:Landroid/graphics/RenderNode;

    .line 801
    .line 802
    invoke-static {v15}, Lcom/anagh/openliquid/internal/h0;->D(Landroid/graphics/RenderNode;)V

    .line 803
    .line 804
    .line 805
    iput-boolean v14, v12, Lcom/anagh/openliquid/internal/i0;->H:Z

    .line 806
    .line 807
    :cond_26
    iget-boolean v15, v12, Lcom/anagh/openliquid/internal/i0;->G:Z

    .line 808
    .line 809
    if-eqz v15, :cond_27

    .line 810
    .line 811
    iget-object v15, v12, Lcom/anagh/openliquid/internal/i0;->c:Landroid/graphics/RenderNode;

    .line 812
    .line 813
    invoke-static {v15}, Lcom/google/android/gms/internal/ads/LD;->u(Landroid/graphics/RenderNode;)V

    .line 814
    .line 815
    .line 816
    iput-boolean v14, v12, Lcom/anagh/openliquid/internal/i0;->G:Z

    .line 817
    .line 818
    :cond_27
    iget-object v14, v12, Lcom/anagh/openliquid/internal/i0;->b:Landroid/graphics/RenderNode;

    .line 819
    .line 820
    invoke-static {v14}, La5/a;->k(Landroid/graphics/RenderNode;)V

    .line 821
    .line 822
    .line 823
    iget-object v14, v12, Lcom/anagh/openliquid/internal/i0;->c:Landroid/graphics/RenderNode;

    .line 824
    .line 825
    invoke-static {v14}, La5/a;->k(Landroid/graphics/RenderNode;)V

    .line 826
    .line 827
    .line 828
    iget-object v14, v12, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 829
    .line 830
    invoke-static {v3, v14}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 831
    .line 832
    .line 833
    move/from16 v41, v6

    .line 834
    .line 835
    move/from16 v40, v8

    .line 836
    .line 837
    move/from16 v15, v19

    .line 838
    .line 839
    move/from16 v6, v20

    .line 840
    .line 841
    move/from16 v43, v21

    .line 842
    .line 843
    move/from16 v42, v22

    .line 844
    .line 845
    goto/16 :goto_20

    .line 846
    .line 847
    :cond_28
    cmpg-float v14, v6, v39

    .line 848
    .line 849
    if-gez v14, :cond_2a

    .line 850
    .line 851
    iget-object v14, v12, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 852
    .line 853
    invoke-static {v3, v14}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 854
    .line 855
    .line 856
    const/high16 v14, 0x3f800000    # 1.0f

    .line 857
    .line 858
    iget-object v13, v12, Lcom/anagh/openliquid/internal/i0;->b:Landroid/graphics/RenderNode;

    .line 859
    .line 860
    const/high16 v15, 0x3f800000    # 1.0f

    .line 861
    .line 862
    iget-object v14, v12, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 863
    .line 864
    move/from16 v40, v8

    .line 865
    .line 866
    iget-wide v7, v12, Lcom/anagh/openliquid/internal/i0;->w:J

    .line 867
    .line 868
    move/from16 v41, v6

    .line 869
    .line 870
    move-wide/from16 v42, v7

    .line 871
    .line 872
    iget-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->v:J

    .line 873
    .line 874
    cmp-long v8, v42, v6

    .line 875
    .line 876
    move/from16 v15, v19

    .line 877
    .line 878
    if-eqz v8, :cond_29

    .line 879
    .line 880
    const/16 v19, 0x1

    .line 881
    .line 882
    :goto_1a
    move/from16 v16, v20

    .line 883
    .line 884
    const/high16 v6, 0x3f800000    # 1.0f

    .line 885
    .line 886
    const/16 v7, 0xff

    .line 887
    .line 888
    goto :goto_1b

    .line 889
    :cond_29
    const/16 v19, 0x0

    .line 890
    .line 891
    goto :goto_1a

    .line 892
    :goto_1b
    const/16 v20, 0x6

    .line 893
    .line 894
    move/from16 v8, v21

    .line 895
    .line 896
    const/16 v21, 0x0

    .line 897
    .line 898
    move/from16 v42, v22

    .line 899
    .line 900
    const/16 v22, 0x0

    .line 901
    .line 902
    invoke-virtual/range {v12 .. v22}, Lcom/anagh/openliquid/internal/i0;->d(Landroid/graphics/RenderNode;Landroid/graphics/RenderNode;IIFFZIZZ)V

    .line 903
    .line 904
    .line 905
    iget-wide v13, v12, Lcom/anagh/openliquid/internal/i0;->v:J

    .line 906
    .line 907
    iput-wide v13, v12, Lcom/anagh/openliquid/internal/i0;->w:J

    .line 908
    .line 909
    iget-object v13, v12, Lcom/anagh/openliquid/internal/i0;->b:Landroid/graphics/RenderNode;

    .line 910
    .line 911
    div-float v14, v41, v39

    .line 912
    .line 913
    invoke-static {v6, v14}, Ljava/lang/Math;->min(FF)F

    .line 914
    .line 915
    .line 916
    move-result v14

    .line 917
    invoke-static {v13, v14}, Lcom/anagh/openliquid/internal/h0;->l(Landroid/graphics/RenderNode;F)V

    .line 918
    .line 919
    .line 920
    invoke-virtual {v3}, Landroid/graphics/Canvas;->save()I

    .line 921
    .line 922
    .line 923
    invoke-virtual {v3, v9, v4}, Landroid/graphics/Canvas;->scale(FF)V

    .line 924
    .line 925
    .line 926
    iget-object v13, v12, Lcom/anagh/openliquid/internal/i0;->b:Landroid/graphics/RenderNode;

    .line 927
    .line 928
    invoke-static {v3, v13}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 929
    .line 930
    .line 931
    invoke-virtual {v3}, Landroid/graphics/Canvas;->restore()V

    .line 932
    .line 933
    .line 934
    move/from16 v43, v8

    .line 935
    .line 936
    :goto_1c
    move/from16 v6, v16

    .line 937
    .line 938
    goto/16 :goto_20

    .line 939
    .line 940
    :cond_2a
    move/from16 v41, v6

    .line 941
    .line 942
    move/from16 v40, v8

    .line 943
    .line 944
    move/from16 v15, v19

    .line 945
    .line 946
    move/from16 v16, v20

    .line 947
    .line 948
    move/from16 v8, v21

    .line 949
    .line 950
    move/from16 v42, v22

    .line 951
    .line 952
    const/high16 v6, 0x3f800000    # 1.0f

    .line 953
    .line 954
    cmpg-float v13, v41, v38

    .line 955
    .line 956
    if-gez v13, :cond_2d

    .line 957
    .line 958
    iget-object v13, v12, Lcom/anagh/openliquid/internal/i0;->b:Landroid/graphics/RenderNode;

    .line 959
    .line 960
    iget-object v14, v12, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 961
    .line 962
    move/from16 v43, v8

    .line 963
    .line 964
    iget-wide v7, v12, Lcom/anagh/openliquid/internal/i0;->w:J

    .line 965
    .line 966
    move-wide/from16 v19, v7

    .line 967
    .line 968
    iget-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->v:J

    .line 969
    .line 970
    cmp-long v8, v19, v6

    .line 971
    .line 972
    if-eqz v8, :cond_2b

    .line 973
    .line 974
    const/16 v19, 0x1

    .line 975
    .line 976
    goto :goto_1d

    .line 977
    :cond_2b
    const/16 v19, 0x0

    .line 978
    .line 979
    :goto_1d
    const/16 v20, 0x6

    .line 980
    .line 981
    const/16 v21, 0x0

    .line 982
    .line 983
    const/16 v22, 0x0

    .line 984
    .line 985
    invoke-virtual/range {v12 .. v22}, Lcom/anagh/openliquid/internal/i0;->d(Landroid/graphics/RenderNode;Landroid/graphics/RenderNode;IIFFZIZZ)V

    .line 986
    .line 987
    .line 988
    iget-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->v:J

    .line 989
    .line 990
    iput-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->w:J

    .line 991
    .line 992
    iget-object v6, v12, Lcom/anagh/openliquid/internal/i0;->b:Landroid/graphics/RenderNode;

    .line 993
    .line 994
    invoke-static {v6}, La5/a;->k(Landroid/graphics/RenderNode;)V

    .line 995
    .line 996
    .line 997
    invoke-virtual {v3}, Landroid/graphics/Canvas;->save()I

    .line 998
    .line 999
    .line 1000
    invoke-virtual {v3, v9, v4}, Landroid/graphics/Canvas;->scale(FF)V

    .line 1001
    .line 1002
    .line 1003
    iget-object v6, v12, Lcom/anagh/openliquid/internal/i0;->b:Landroid/graphics/RenderNode;

    .line 1004
    .line 1005
    invoke-static {v3, v6}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 1006
    .line 1007
    .line 1008
    invoke-virtual {v3}, Landroid/graphics/Canvas;->restore()V

    .line 1009
    .line 1010
    .line 1011
    iget-object v13, v12, Lcom/anagh/openliquid/internal/i0;->c:Landroid/graphics/RenderNode;

    .line 1012
    .line 1013
    iget-object v14, v12, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 1014
    .line 1015
    iget-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->x:J

    .line 1016
    .line 1017
    move-wide/from16 v19, v6

    .line 1018
    .line 1019
    iget-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->v:J

    .line 1020
    .line 1021
    cmp-long v8, v19, v6

    .line 1022
    .line 1023
    if-eqz v8, :cond_2c

    .line 1024
    .line 1025
    const/16 v19, 0x1

    .line 1026
    .line 1027
    goto :goto_1e

    .line 1028
    :cond_2c
    const/16 v19, 0x0

    .line 1029
    .line 1030
    :goto_1e
    const/16 v20, 0x18

    .line 1031
    .line 1032
    const/16 v21, 0x0

    .line 1033
    .line 1034
    const/16 v22, 0x1

    .line 1035
    .line 1036
    invoke-virtual/range {v12 .. v22}, Lcom/anagh/openliquid/internal/i0;->d(Landroid/graphics/RenderNode;Landroid/graphics/RenderNode;IIFFZIZZ)V

    .line 1037
    .line 1038
    .line 1039
    iget-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->v:J

    .line 1040
    .line 1041
    iput-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->x:J

    .line 1042
    .line 1043
    iget-object v6, v12, Lcom/anagh/openliquid/internal/i0;->c:Landroid/graphics/RenderNode;

    .line 1044
    .line 1045
    sub-float v7, v41, v39

    .line 1046
    .line 1047
    div-float/2addr v7, v11

    .line 1048
    const/high16 v14, 0x3f800000    # 1.0f

    .line 1049
    .line 1050
    invoke-static {v14, v7}, Ljava/lang/Math;->min(FF)F

    .line 1051
    .line 1052
    .line 1053
    move-result v7

    .line 1054
    invoke-static {v6, v7}, Lcom/anagh/openliquid/internal/h0;->l(Landroid/graphics/RenderNode;F)V

    .line 1055
    .line 1056
    .line 1057
    invoke-virtual {v3}, Landroid/graphics/Canvas;->save()I

    .line 1058
    .line 1059
    .line 1060
    invoke-virtual {v3, v9, v4}, Landroid/graphics/Canvas;->scale(FF)V

    .line 1061
    .line 1062
    .line 1063
    iget-object v6, v12, Lcom/anagh/openliquid/internal/i0;->c:Landroid/graphics/RenderNode;

    .line 1064
    .line 1065
    invoke-static {v3, v6}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 1066
    .line 1067
    .line 1068
    invoke-virtual {v3}, Landroid/graphics/Canvas;->restore()V

    .line 1069
    .line 1070
    .line 1071
    goto/16 :goto_1c

    .line 1072
    .line 1073
    :cond_2d
    move/from16 v43, v8

    .line 1074
    .line 1075
    iget-object v13, v12, Lcom/anagh/openliquid/internal/i0;->c:Landroid/graphics/RenderNode;

    .line 1076
    .line 1077
    iget-object v14, v12, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 1078
    .line 1079
    iget-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->x:J

    .line 1080
    .line 1081
    move-wide/from16 v19, v6

    .line 1082
    .line 1083
    iget-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->v:J

    .line 1084
    .line 1085
    cmp-long v8, v19, v6

    .line 1086
    .line 1087
    if-eqz v8, :cond_2e

    .line 1088
    .line 1089
    const/16 v19, 0x1

    .line 1090
    .line 1091
    goto :goto_1f

    .line 1092
    :cond_2e
    const/16 v19, 0x0

    .line 1093
    .line 1094
    :goto_1f
    const/16 v20, 0x18

    .line 1095
    .line 1096
    const/16 v21, 0x0

    .line 1097
    .line 1098
    const/16 v22, 0x1

    .line 1099
    .line 1100
    invoke-virtual/range {v12 .. v22}, Lcom/anagh/openliquid/internal/i0;->d(Landroid/graphics/RenderNode;Landroid/graphics/RenderNode;IIFFZIZZ)V

    .line 1101
    .line 1102
    .line 1103
    move/from16 v6, v16

    .line 1104
    .line 1105
    iget-wide v7, v12, Lcom/anagh/openliquid/internal/i0;->v:J

    .line 1106
    .line 1107
    iput-wide v7, v12, Lcom/anagh/openliquid/internal/i0;->x:J

    .line 1108
    .line 1109
    iget-object v7, v12, Lcom/anagh/openliquid/internal/i0;->c:Landroid/graphics/RenderNode;

    .line 1110
    .line 1111
    invoke-static {v7}, La5/a;->k(Landroid/graphics/RenderNode;)V

    .line 1112
    .line 1113
    .line 1114
    invoke-virtual {v3}, Landroid/graphics/Canvas;->save()I

    .line 1115
    .line 1116
    .line 1117
    invoke-virtual {v3, v9, v4}, Landroid/graphics/Canvas;->scale(FF)V

    .line 1118
    .line 1119
    .line 1120
    iget-object v7, v12, Lcom/anagh/openliquid/internal/i0;->c:Landroid/graphics/RenderNode;

    .line 1121
    .line 1122
    invoke-static {v3, v7}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 1123
    .line 1124
    .line 1125
    invoke-virtual {v3}, Landroid/graphics/Canvas;->restore()V

    .line 1126
    .line 1127
    .line 1128
    :goto_20
    if-lez v10, :cond_2f

    .line 1129
    .line 1130
    shl-int/lit8 v7, v10, 0x18

    .line 1131
    .line 1132
    invoke-virtual {v3, v7}, Landroid/graphics/Canvas;->drawColor(I)V

    .line 1133
    .line 1134
    .line 1135
    :cond_2f
    if-eqz v27, :cond_50

    .line 1136
    .line 1137
    iget-object v7, v12, Lcom/anagh/openliquid/internal/i0;->d:Landroid/graphics/RenderNode;

    .line 1138
    .line 1139
    if-nez v7, :cond_30

    .line 1140
    .line 1141
    invoke-static {}, Lcom/anagh/openliquid/internal/h0;->n()Landroid/graphics/RenderNode;

    .line 1142
    .line 1143
    .line 1144
    move-result-object v7

    .line 1145
    iput-object v7, v12, Lcom/anagh/openliquid/internal/i0;->d:Landroid/graphics/RenderNode;

    .line 1146
    .line 1147
    invoke-static {v7}, Lcom/anagh/openliquid/internal/h0;->k(Landroid/graphics/RenderNode;)V

    .line 1148
    .line 1149
    .line 1150
    const/4 v7, 0x1

    .line 1151
    iput-boolean v7, v12, Lcom/anagh/openliquid/internal/i0;->M:Z

    .line 1152
    .line 1153
    :cond_30
    iget-object v7, v12, Lcom/anagh/openliquid/internal/i0;->e:Landroid/graphics/RenderNode;

    .line 1154
    .line 1155
    if-nez v7, :cond_31

    .line 1156
    .line 1157
    invoke-static {}, Lcom/anagh/openliquid/internal/h0;->x()Landroid/graphics/RenderNode;

    .line 1158
    .line 1159
    .line 1160
    move-result-object v7

    .line 1161
    iput-object v7, v12, Lcom/anagh/openliquid/internal/i0;->e:Landroid/graphics/RenderNode;

    .line 1162
    .line 1163
    invoke-static {v7}, Lcom/anagh/openliquid/internal/h0;->k(Landroid/graphics/RenderNode;)V

    .line 1164
    .line 1165
    .line 1166
    const-wide/16 v7, -0x1

    .line 1167
    .line 1168
    iput-wide v7, v12, Lcom/anagh/openliquid/internal/i0;->J:J

    .line 1169
    .line 1170
    const/4 v14, 0x0

    .line 1171
    iput-boolean v14, v12, Lcom/anagh/openliquid/internal/i0;->N:Z

    .line 1172
    .line 1173
    goto :goto_21

    .line 1174
    :cond_31
    const-wide/16 v7, -0x1

    .line 1175
    .line 1176
    const/4 v14, 0x0

    .line 1177
    :goto_21
    iget-object v13, v12, Lcom/anagh/openliquid/internal/i0;->f:Landroid/graphics/RenderNode;

    .line 1178
    .line 1179
    if-nez v13, :cond_32

    .line 1180
    .line 1181
    invoke-static {}, Lcom/anagh/openliquid/internal/h0;->z()Landroid/graphics/RenderNode;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v13

    .line 1185
    iput-object v13, v12, Lcom/anagh/openliquid/internal/i0;->f:Landroid/graphics/RenderNode;

    .line 1186
    .line 1187
    invoke-static {v13}, Lcom/anagh/openliquid/internal/h0;->k(Landroid/graphics/RenderNode;)V

    .line 1188
    .line 1189
    .line 1190
    iput-wide v7, v12, Lcom/anagh/openliquid/internal/i0;->K:J

    .line 1191
    .line 1192
    iput-boolean v14, v12, Lcom/anagh/openliquid/internal/i0;->P:Z

    .line 1193
    .line 1194
    :cond_32
    iget-object v13, v12, Lcom/anagh/openliquid/internal/i0;->g:Landroid/graphics/RenderNode;

    .line 1195
    .line 1196
    if-nez v13, :cond_33

    .line 1197
    .line 1198
    invoke-static {}, Lcom/anagh/openliquid/internal/h0;->B()Landroid/graphics/RenderNode;

    .line 1199
    .line 1200
    .line 1201
    move-result-object v13

    .line 1202
    iput-object v13, v12, Lcom/anagh/openliquid/internal/i0;->g:Landroid/graphics/RenderNode;

    .line 1203
    .line 1204
    invoke-static {v13}, Lcom/anagh/openliquid/internal/h0;->k(Landroid/graphics/RenderNode;)V

    .line 1205
    .line 1206
    .line 1207
    iput-wide v7, v12, Lcom/anagh/openliquid/internal/i0;->S:J

    .line 1208
    .line 1209
    :cond_33
    iget-object v7, v12, Lcom/anagh/openliquid/internal/i0;->d:Landroid/graphics/RenderNode;

    .line 1210
    .line 1211
    invoke-static {v7, v0, v5}, La5/a;->l(Landroid/graphics/RenderNode;II)V

    .line 1212
    .line 1213
    .line 1214
    iget-object v7, v12, Lcom/anagh/openliquid/internal/i0;->e:Landroid/graphics/RenderNode;

    .line 1215
    .line 1216
    invoke-static {v7, v15, v6}, La5/a;->l(Landroid/graphics/RenderNode;II)V

    .line 1217
    .line 1218
    .line 1219
    iget-object v7, v12, Lcom/anagh/openliquid/internal/i0;->f:Landroid/graphics/RenderNode;

    .line 1220
    .line 1221
    invoke-static {v7, v15, v6}, La5/a;->l(Landroid/graphics/RenderNode;II)V

    .line 1222
    .line 1223
    .line 1224
    iget-object v7, v12, Lcom/anagh/openliquid/internal/i0;->g:Landroid/graphics/RenderNode;

    .line 1225
    .line 1226
    invoke-static {v7, v0, v5}, La5/a;->l(Landroid/graphics/RenderNode;II)V

    .line 1227
    .line 1228
    .line 1229
    iget-object v14, v12, Lcom/anagh/openliquid/internal/i0;->d:Landroid/graphics/RenderNode;

    .line 1230
    .line 1231
    iget-object v13, v12, Lcom/anagh/openliquid/internal/i0;->e:Landroid/graphics/RenderNode;

    .line 1232
    .line 1233
    iget-object v7, v12, Lcom/anagh/openliquid/internal/i0;->f:Landroid/graphics/RenderNode;

    .line 1234
    .line 1235
    iget-object v8, v12, Lcom/anagh/openliquid/internal/i0;->g:Landroid/graphics/RenderNode;

    .line 1236
    .line 1237
    if-eqz v14, :cond_4f

    .line 1238
    .line 1239
    if-eqz v13, :cond_4f

    .line 1240
    .line 1241
    if-eqz v7, :cond_4f

    .line 1242
    .line 1243
    if-eqz v8, :cond_4f

    .line 1244
    .line 1245
    const v34, 0x3f266666    # 0.65f

    .line 1246
    .line 1247
    .line 1248
    iget-boolean v11, v12, Lcom/anagh/openliquid/internal/i0;->M:Z

    .line 1249
    .line 1250
    if-nez v11, :cond_35

    .line 1251
    .line 1252
    invoke-static {v14}, La5/a;->q(Landroid/graphics/RenderNode;)Z

    .line 1253
    .line 1254
    .line 1255
    move-result v11

    .line 1256
    if-nez v11, :cond_34

    .line 1257
    .line 1258
    goto :goto_22

    .line 1259
    :cond_34
    move-object/from16 v35, v2

    .line 1260
    .line 1261
    move/from16 v20, v6

    .line 1262
    .line 1263
    move-object/from16 v6, v31

    .line 1264
    .line 1265
    move-object/from16 v31, v7

    .line 1266
    .line 1267
    move-wide/from16 v46, v36

    .line 1268
    .line 1269
    move-object/from16 v36, v8

    .line 1270
    .line 1271
    move-wide/from16 v7, v46

    .line 1272
    .line 1273
    goto :goto_26

    .line 1274
    :cond_35
    :goto_22
    instance-of v11, v2, Lm3/i;

    .line 1275
    .line 1276
    if-eqz v11, :cond_36

    .line 1277
    .line 1278
    move-object v11, v2

    .line 1279
    check-cast v11, Lm3/i;

    .line 1280
    .line 1281
    goto :goto_23

    .line 1282
    :cond_36
    move-object/from16 v11, v24

    .line 1283
    .line 1284
    :goto_23
    move-object/from16 v35, v2

    .line 1285
    .line 1286
    const/4 v2, 0x1

    .line 1287
    if-eqz v11, :cond_37

    .line 1288
    .line 1289
    invoke-interface {v11, v2}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 1290
    .line 1291
    .line 1292
    :cond_37
    iput-boolean v2, v1, Lcom/anagh/openliquid/internal/DragLayer;->mIsRecordingOverlayFolder:Z

    .line 1293
    .line 1294
    invoke-static {v14, v0, v5}, Lcom/anagh/openliquid/internal/h0;->b(Landroid/graphics/RenderNode;II)Landroid/graphics/RecordingCanvas;

    .line 1295
    .line 1296
    .line 1297
    move-result-object v2

    .line 1298
    :try_start_1
    invoke-virtual/range {v31 .. v31}, Landroid/view/View;->getVisibility()I

    .line 1299
    .line 1300
    .line 1301
    move-result v16

    .line 1302
    if-eqz v16, :cond_38

    .line 1303
    .line 1304
    invoke-virtual/range {v31 .. v31}, Landroid/view/View;->getAnimation()Landroid/view/animation/Animation;

    .line 1305
    .line 1306
    .line 1307
    move-result-object v16

    .line 1308
    if-eqz v16, :cond_39

    .line 1309
    .line 1310
    :cond_38
    move/from16 v20, v6

    .line 1311
    .line 1312
    move-object/from16 v6, v31

    .line 1313
    .line 1314
    move-object/from16 v31, v7

    .line 1315
    .line 1316
    move-wide/from16 v46, v36

    .line 1317
    .line 1318
    move-object/from16 v36, v8

    .line 1319
    .line 1320
    move-wide/from16 v7, v46

    .line 1321
    .line 1322
    goto :goto_24

    .line 1323
    :cond_39
    move/from16 v20, v6

    .line 1324
    .line 1325
    move-object/from16 v6, v31

    .line 1326
    .line 1327
    move-object/from16 v31, v7

    .line 1328
    .line 1329
    move-wide/from16 v46, v36

    .line 1330
    .line 1331
    move-object/from16 v36, v8

    .line 1332
    .line 1333
    move-wide/from16 v7, v46

    .line 1334
    .line 1335
    goto :goto_25

    .line 1336
    :catchall_1
    move-exception v0

    .line 1337
    goto/16 :goto_33

    .line 1338
    .line 1339
    :goto_24
    invoke-virtual {v1, v2, v6, v7, v8}, Lcom/anagh/openliquid/internal/DragLayer;->drawChildForBackdrop(Landroid/graphics/Canvas;Landroid/view/View;J)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 1340
    .line 1341
    .line 1342
    :goto_25
    invoke-static {v14}, Lcom/anagh/openliquid/internal/h0;->q(Landroid/graphics/RenderNode;)V

    .line 1343
    .line 1344
    .line 1345
    const/4 v2, 0x0

    .line 1346
    iput-boolean v2, v1, Lcom/anagh/openliquid/internal/DragLayer;->mIsRecordingOverlayFolder:Z

    .line 1347
    .line 1348
    if-eqz v11, :cond_3a

    .line 1349
    .line 1350
    invoke-interface {v11, v2}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 1351
    .line 1352
    .line 1353
    :cond_3a
    iput-boolean v2, v12, Lcom/anagh/openliquid/internal/i0;->M:Z

    .line 1354
    .line 1355
    iget-wide v2, v12, Lcom/anagh/openliquid/internal/i0;->I:J

    .line 1356
    .line 1357
    add-long v2, v2, v32

    .line 1358
    .line 1359
    iput-wide v2, v12, Lcom/anagh/openliquid/internal/i0;->I:J

    .line 1360
    .line 1361
    :goto_26
    iget v2, v12, Lcom/anagh/openliquid/internal/i0;->L:F

    .line 1362
    .line 1363
    cmpg-float v3, v2, v28

    .line 1364
    .line 1365
    if-gtz v3, :cond_3f

    .line 1366
    .line 1367
    iget-boolean v2, v12, Lcom/anagh/openliquid/internal/i0;->O:Z

    .line 1368
    .line 1369
    if-eqz v2, :cond_3b

    .line 1370
    .line 1371
    invoke-static {v13}, Lcom/anagh/openliquid/internal/h0;->D(Landroid/graphics/RenderNode;)V

    .line 1372
    .line 1373
    .line 1374
    const/4 v2, 0x0

    .line 1375
    iput-boolean v2, v12, Lcom/anagh/openliquid/internal/i0;->O:Z

    .line 1376
    .line 1377
    goto :goto_27

    .line 1378
    :cond_3b
    const/4 v2, 0x0

    .line 1379
    :goto_27
    iget-boolean v3, v12, Lcom/anagh/openliquid/internal/i0;->N:Z

    .line 1380
    .line 1381
    if-eqz v3, :cond_3c

    .line 1382
    .line 1383
    invoke-static {v13}, Lcom/google/android/gms/internal/ads/LD;->u(Landroid/graphics/RenderNode;)V

    .line 1384
    .line 1385
    .line 1386
    iput-boolean v2, v12, Lcom/anagh/openliquid/internal/i0;->N:Z

    .line 1387
    .line 1388
    :cond_3c
    iget-boolean v3, v12, Lcom/anagh/openliquid/internal/i0;->Q:Z

    .line 1389
    .line 1390
    if-eqz v3, :cond_3d

    .line 1391
    .line 1392
    invoke-static/range {v31 .. v31}, Lcom/anagh/openliquid/internal/h0;->D(Landroid/graphics/RenderNode;)V

    .line 1393
    .line 1394
    .line 1395
    iput-boolean v2, v12, Lcom/anagh/openliquid/internal/i0;->Q:Z

    .line 1396
    .line 1397
    :cond_3d
    iget-boolean v3, v12, Lcom/anagh/openliquid/internal/i0;->P:Z

    .line 1398
    .line 1399
    if-eqz v3, :cond_3e

    .line 1400
    .line 1401
    invoke-static/range {v31 .. v31}, Lcom/google/android/gms/internal/ads/LD;->u(Landroid/graphics/RenderNode;)V

    .line 1402
    .line 1403
    .line 1404
    iput-boolean v2, v12, Lcom/anagh/openliquid/internal/i0;->P:Z

    .line 1405
    .line 1406
    :cond_3e
    invoke-static {v13}, La5/a;->k(Landroid/graphics/RenderNode;)V

    .line 1407
    .line 1408
    .line 1409
    invoke-static/range {v31 .. v31}, La5/a;->k(Landroid/graphics/RenderNode;)V

    .line 1410
    .line 1411
    .line 1412
    move-object/from16 v3, p1

    .line 1413
    .line 1414
    invoke-static {v3, v14}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 1415
    .line 1416
    .line 1417
    move-object/from16 v28, v6

    .line 1418
    .line 1419
    move-wide/from16 v44, v7

    .line 1420
    .line 1421
    goto/16 :goto_2d

    .line 1422
    .line 1423
    :cond_3f
    move-object/from16 v3, p1

    .line 1424
    .line 1425
    cmpg-float v11, v2, v39

    .line 1426
    .line 1427
    if-gez v11, :cond_41

    .line 1428
    .line 1429
    invoke-static {v3, v14}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 1430
    .line 1431
    .line 1432
    move-object/from16 v28, v6

    .line 1433
    .line 1434
    move-wide/from16 v44, v7

    .line 1435
    .line 1436
    iget-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->J:J

    .line 1437
    .line 1438
    move-wide/from16 v21, v6

    .line 1439
    .line 1440
    iget-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->I:J

    .line 1441
    .line 1442
    cmp-long v8, v21, v6

    .line 1443
    .line 1444
    if-eqz v8, :cond_40

    .line 1445
    .line 1446
    const/16 v19, 0x1

    .line 1447
    .line 1448
    :goto_28
    move/from16 v16, v20

    .line 1449
    .line 1450
    goto :goto_29

    .line 1451
    :cond_40
    const/16 v19, 0x0

    .line 1452
    .line 1453
    goto :goto_28

    .line 1454
    :goto_29
    const/16 v20, 0x6

    .line 1455
    .line 1456
    const/16 v21, 0x1

    .line 1457
    .line 1458
    const/16 v22, 0x0

    .line 1459
    .line 1460
    invoke-virtual/range {v12 .. v22}, Lcom/anagh/openliquid/internal/i0;->d(Landroid/graphics/RenderNode;Landroid/graphics/RenderNode;IIFFZIZZ)V

    .line 1461
    .line 1462
    .line 1463
    iget-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->I:J

    .line 1464
    .line 1465
    iput-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->J:J

    .line 1466
    .line 1467
    div-float v2, v2, v39

    .line 1468
    .line 1469
    const/high16 v6, 0x3f800000    # 1.0f

    .line 1470
    .line 1471
    invoke-static {v6, v2}, Ljava/lang/Math;->min(FF)F

    .line 1472
    .line 1473
    .line 1474
    move-result v2

    .line 1475
    invoke-static {v13, v2}, Lcom/anagh/openliquid/internal/h0;->l(Landroid/graphics/RenderNode;F)V

    .line 1476
    .line 1477
    .line 1478
    invoke-virtual {v3}, Landroid/graphics/Canvas;->save()I

    .line 1479
    .line 1480
    .line 1481
    invoke-virtual {v3, v9, v4}, Landroid/graphics/Canvas;->scale(FF)V

    .line 1482
    .line 1483
    .line 1484
    invoke-static {v3, v13}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 1485
    .line 1486
    .line 1487
    invoke-virtual {v3}, Landroid/graphics/Canvas;->restore()V

    .line 1488
    .line 1489
    .line 1490
    goto/16 :goto_2d

    .line 1491
    .line 1492
    :cond_41
    move-object/from16 v28, v6

    .line 1493
    .line 1494
    move-wide/from16 v44, v7

    .line 1495
    .line 1496
    move/from16 v16, v20

    .line 1497
    .line 1498
    cmpg-float v6, v2, v38

    .line 1499
    .line 1500
    if-gez v6, :cond_44

    .line 1501
    .line 1502
    iget-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->J:J

    .line 1503
    .line 1504
    move-wide/from16 v19, v6

    .line 1505
    .line 1506
    iget-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->I:J

    .line 1507
    .line 1508
    cmp-long v8, v19, v6

    .line 1509
    .line 1510
    if-eqz v8, :cond_42

    .line 1511
    .line 1512
    const/16 v19, 0x1

    .line 1513
    .line 1514
    goto :goto_2a

    .line 1515
    :cond_42
    const/16 v19, 0x0

    .line 1516
    .line 1517
    :goto_2a
    const/16 v20, 0x6

    .line 1518
    .line 1519
    const/16 v21, 0x1

    .line 1520
    .line 1521
    const/16 v22, 0x0

    .line 1522
    .line 1523
    invoke-virtual/range {v12 .. v22}, Lcom/anagh/openliquid/internal/i0;->d(Landroid/graphics/RenderNode;Landroid/graphics/RenderNode;IIFFZIZZ)V

    .line 1524
    .line 1525
    .line 1526
    iget-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->I:J

    .line 1527
    .line 1528
    iput-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->J:J

    .line 1529
    .line 1530
    invoke-static {v13}, La5/a;->k(Landroid/graphics/RenderNode;)V

    .line 1531
    .line 1532
    .line 1533
    invoke-virtual {v3}, Landroid/graphics/Canvas;->save()I

    .line 1534
    .line 1535
    .line 1536
    invoke-virtual {v3, v9, v4}, Landroid/graphics/Canvas;->scale(FF)V

    .line 1537
    .line 1538
    .line 1539
    invoke-static {v3, v13}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 1540
    .line 1541
    .line 1542
    invoke-virtual {v3}, Landroid/graphics/Canvas;->restore()V

    .line 1543
    .line 1544
    .line 1545
    iget-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->K:J

    .line 1546
    .line 1547
    move-wide/from16 v19, v6

    .line 1548
    .line 1549
    iget-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->I:J

    .line 1550
    .line 1551
    cmp-long v8, v19, v6

    .line 1552
    .line 1553
    if-eqz v8, :cond_43

    .line 1554
    .line 1555
    const/16 v19, 0x1

    .line 1556
    .line 1557
    goto :goto_2b

    .line 1558
    :cond_43
    const/16 v19, 0x0

    .line 1559
    .line 1560
    :goto_2b
    const/16 v20, 0x18

    .line 1561
    .line 1562
    const/16 v21, 0x1

    .line 1563
    .line 1564
    const/16 v22, 0x1

    .line 1565
    .line 1566
    move-object/from16 v13, v31

    .line 1567
    .line 1568
    invoke-virtual/range {v12 .. v22}, Lcom/anagh/openliquid/internal/i0;->d(Landroid/graphics/RenderNode;Landroid/graphics/RenderNode;IIFFZIZZ)V

    .line 1569
    .line 1570
    .line 1571
    iget-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->I:J

    .line 1572
    .line 1573
    iput-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->K:J

    .line 1574
    .line 1575
    sub-float v2, v2, v39

    .line 1576
    .line 1577
    div-float v2, v2, v34

    .line 1578
    .line 1579
    const/high16 v6, 0x3f800000    # 1.0f

    .line 1580
    .line 1581
    invoke-static {v6, v2}, Ljava/lang/Math;->min(FF)F

    .line 1582
    .line 1583
    .line 1584
    move-result v2

    .line 1585
    invoke-static {v13, v2}, Lcom/anagh/openliquid/internal/h0;->l(Landroid/graphics/RenderNode;F)V

    .line 1586
    .line 1587
    .line 1588
    invoke-virtual {v3}, Landroid/graphics/Canvas;->save()I

    .line 1589
    .line 1590
    .line 1591
    invoke-virtual {v3, v9, v4}, Landroid/graphics/Canvas;->scale(FF)V

    .line 1592
    .line 1593
    .line 1594
    invoke-static {v3, v13}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 1595
    .line 1596
    .line 1597
    invoke-virtual {v3}, Landroid/graphics/Canvas;->restore()V

    .line 1598
    .line 1599
    .line 1600
    goto :goto_2d

    .line 1601
    :cond_44
    move-object/from16 v13, v31

    .line 1602
    .line 1603
    iget-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->K:J

    .line 1604
    .line 1605
    move-wide/from16 v19, v6

    .line 1606
    .line 1607
    iget-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->I:J

    .line 1608
    .line 1609
    cmp-long v2, v19, v6

    .line 1610
    .line 1611
    if-eqz v2, :cond_45

    .line 1612
    .line 1613
    const/16 v19, 0x1

    .line 1614
    .line 1615
    goto :goto_2c

    .line 1616
    :cond_45
    const/16 v19, 0x0

    .line 1617
    .line 1618
    :goto_2c
    const/16 v20, 0x18

    .line 1619
    .line 1620
    const/16 v21, 0x1

    .line 1621
    .line 1622
    const/16 v22, 0x1

    .line 1623
    .line 1624
    invoke-virtual/range {v12 .. v22}, Lcom/anagh/openliquid/internal/i0;->d(Landroid/graphics/RenderNode;Landroid/graphics/RenderNode;IIFFZIZZ)V

    .line 1625
    .line 1626
    .line 1627
    iget-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->I:J

    .line 1628
    .line 1629
    iput-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->K:J

    .line 1630
    .line 1631
    invoke-static {v13}, La5/a;->k(Landroid/graphics/RenderNode;)V

    .line 1632
    .line 1633
    .line 1634
    invoke-virtual {v3}, Landroid/graphics/Canvas;->save()I

    .line 1635
    .line 1636
    .line 1637
    invoke-virtual {v3, v9, v4}, Landroid/graphics/Canvas;->scale(FF)V

    .line 1638
    .line 1639
    .line 1640
    invoke-static {v3, v13}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 1641
    .line 1642
    .line 1643
    invoke-virtual {v3}, Landroid/graphics/Canvas;->restore()V

    .line 1644
    .line 1645
    .line 1646
    :goto_2d
    if-nez v40, :cond_47

    .line 1647
    .line 1648
    :cond_46
    const/4 v2, 0x0

    .line 1649
    goto :goto_2e

    .line 1650
    :cond_47
    cmpl-float v2, v41, v38

    .line 1651
    .line 1652
    if-ltz v2, :cond_48

    .line 1653
    .line 1654
    const/4 v2, 0x2

    .line 1655
    goto :goto_2e

    .line 1656
    :cond_48
    cmpl-float v2, v41, v39

    .line 1657
    .line 1658
    if-ltz v2, :cond_46

    .line 1659
    .line 1660
    const/4 v2, 0x1

    .line 1661
    :goto_2e
    iget-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->S:J

    .line 1662
    .line 1663
    move-wide v15, v6

    .line 1664
    iget-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->v:J

    .line 1665
    .line 1666
    cmp-long v8, v15, v6

    .line 1667
    .line 1668
    if-nez v8, :cond_49

    .line 1669
    .line 1670
    iget-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->T:J

    .line 1671
    .line 1672
    move-wide v15, v6

    .line 1673
    iget-wide v6, v12, Lcom/anagh/openliquid/internal/i0;->I:J

    .line 1674
    .line 1675
    cmp-long v8, v15, v6

    .line 1676
    .line 1677
    if-nez v8, :cond_49

    .line 1678
    .line 1679
    iget v6, v12, Lcom/anagh/openliquid/internal/i0;->U:I

    .line 1680
    .line 1681
    if-ne v6, v2, :cond_49

    .line 1682
    .line 1683
    iget v6, v12, Lcom/anagh/openliquid/internal/i0;->V:I

    .line 1684
    .line 1685
    if-ne v6, v10, :cond_49

    .line 1686
    .line 1687
    invoke-static/range {v36 .. v36}, La5/a;->q(Landroid/graphics/RenderNode;)Z

    .line 1688
    .line 1689
    .line 1690
    move-result v6

    .line 1691
    if-nez v6, :cond_4a

    .line 1692
    .line 1693
    :cond_49
    move-object/from16 v6, v36

    .line 1694
    .line 1695
    goto :goto_30

    .line 1696
    :cond_4a
    :goto_2f
    const/4 v14, 0x0

    .line 1697
    goto/16 :goto_34

    .line 1698
    .line 1699
    :goto_30
    invoke-static {v6, v0, v5}, Lcom/anagh/openliquid/internal/h0;->b(Landroid/graphics/RenderNode;II)Landroid/graphics/RecordingCanvas;

    .line 1700
    .line 1701
    .line 1702
    move-result-object v0

    .line 1703
    const/4 v5, 0x2

    .line 1704
    if-ne v2, v5, :cond_4b

    .line 1705
    .line 1706
    :try_start_2
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->d(Landroid/graphics/RecordingCanvas;)V

    .line 1707
    .line 1708
    .line 1709
    invoke-static {v0, v9, v4}, Lcom/anagh/openliquid/internal/h0;->e(Landroid/graphics/RecordingCanvas;FF)V

    .line 1710
    .line 1711
    .line 1712
    iget-object v4, v12, Lcom/anagh/openliquid/internal/i0;->c:Landroid/graphics/RenderNode;

    .line 1713
    .line 1714
    invoke-static {v0, v4}, Lcom/anagh/openliquid/internal/h0;->j(Landroid/graphics/RecordingCanvas;Landroid/graphics/RenderNode;)V

    .line 1715
    .line 1716
    .line 1717
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->o(Landroid/graphics/RecordingCanvas;)V

    .line 1718
    .line 1719
    .line 1720
    goto :goto_31

    .line 1721
    :catchall_2
    move-exception v0

    .line 1722
    goto :goto_32

    .line 1723
    :cond_4b
    const/4 v7, 0x1

    .line 1724
    if-ne v2, v7, :cond_4c

    .line 1725
    .line 1726
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->d(Landroid/graphics/RecordingCanvas;)V

    .line 1727
    .line 1728
    .line 1729
    invoke-static {v0, v9, v4}, Lcom/anagh/openliquid/internal/h0;->e(Landroid/graphics/RecordingCanvas;FF)V

    .line 1730
    .line 1731
    .line 1732
    iget-object v4, v12, Lcom/anagh/openliquid/internal/i0;->b:Landroid/graphics/RenderNode;

    .line 1733
    .line 1734
    invoke-static {v0, v4}, Lcom/anagh/openliquid/internal/h0;->j(Landroid/graphics/RecordingCanvas;Landroid/graphics/RenderNode;)V

    .line 1735
    .line 1736
    .line 1737
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->o(Landroid/graphics/RecordingCanvas;)V

    .line 1738
    .line 1739
    .line 1740
    goto :goto_31

    .line 1741
    :cond_4c
    iget-object v4, v12, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 1742
    .line 1743
    invoke-static {v0, v4}, Lcom/anagh/openliquid/internal/h0;->j(Landroid/graphics/RecordingCanvas;Landroid/graphics/RenderNode;)V

    .line 1744
    .line 1745
    .line 1746
    :goto_31
    if-lez v10, :cond_4d

    .line 1747
    .line 1748
    shl-int/lit8 v4, v10, 0x18

    .line 1749
    .line 1750
    invoke-static {v0, v4}, Lcom/anagh/openliquid/internal/h0;->g(Landroid/graphics/RecordingCanvas;I)V

    .line 1751
    .line 1752
    .line 1753
    :cond_4d
    invoke-static {v0, v14}, Lcom/anagh/openliquid/internal/h0;->j(Landroid/graphics/RecordingCanvas;Landroid/graphics/RenderNode;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 1754
    .line 1755
    .line 1756
    invoke-static {v6}, Lcom/anagh/openliquid/internal/h0;->q(Landroid/graphics/RenderNode;)V

    .line 1757
    .line 1758
    .line 1759
    iget-wide v4, v12, Lcom/anagh/openliquid/internal/i0;->v:J

    .line 1760
    .line 1761
    iput-wide v4, v12, Lcom/anagh/openliquid/internal/i0;->S:J

    .line 1762
    .line 1763
    iget-wide v4, v12, Lcom/anagh/openliquid/internal/i0;->I:J

    .line 1764
    .line 1765
    iput-wide v4, v12, Lcom/anagh/openliquid/internal/i0;->T:J

    .line 1766
    .line 1767
    iput v2, v12, Lcom/anagh/openliquid/internal/i0;->U:I

    .line 1768
    .line 1769
    iput v10, v12, Lcom/anagh/openliquid/internal/i0;->V:I

    .line 1770
    .line 1771
    iget-wide v4, v12, Lcom/anagh/openliquid/internal/i0;->R:J

    .line 1772
    .line 1773
    add-long v4, v4, v32

    .line 1774
    .line 1775
    iput-wide v4, v12, Lcom/anagh/openliquid/internal/i0;->R:J

    .line 1776
    .line 1777
    goto :goto_2f

    .line 1778
    :goto_32
    invoke-static {v6}, Lcom/anagh/openliquid/internal/h0;->q(Landroid/graphics/RenderNode;)V

    .line 1779
    .line 1780
    .line 1781
    throw v0

    .line 1782
    :goto_33
    invoke-static {v14}, Lcom/anagh/openliquid/internal/h0;->q(Landroid/graphics/RenderNode;)V

    .line 1783
    .line 1784
    .line 1785
    const/4 v14, 0x0

    .line 1786
    iput-boolean v14, v1, Lcom/anagh/openliquid/internal/DragLayer;->mIsRecordingOverlayFolder:Z

    .line 1787
    .line 1788
    if-eqz v11, :cond_4e

    .line 1789
    .line 1790
    invoke-interface {v11, v14}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 1791
    .line 1792
    .line 1793
    :cond_4e
    throw v0

    .line 1794
    :cond_4f
    move-object/from16 v35, v2

    .line 1795
    .line 1796
    move-object/from16 v28, v31

    .line 1797
    .line 1798
    move-wide/from16 v44, v36

    .line 1799
    .line 1800
    goto :goto_2f

    .line 1801
    :cond_50
    move-object/from16 v35, v2

    .line 1802
    .line 1803
    move-object/from16 v28, v31

    .line 1804
    .line 1805
    move-wide/from16 v44, v36

    .line 1806
    .line 1807
    const/4 v14, 0x0

    .line 1808
    iget-object v0, v12, Lcom/anagh/openliquid/internal/i0;->d:Landroid/graphics/RenderNode;

    .line 1809
    .line 1810
    if-eqz v0, :cond_51

    .line 1811
    .line 1812
    invoke-static {v0}, La5/a;->q(Landroid/graphics/RenderNode;)Z

    .line 1813
    .line 1814
    .line 1815
    move-result v0

    .line 1816
    if-eqz v0, :cond_51

    .line 1817
    .line 1818
    invoke-virtual {v12}, Lcom/anagh/openliquid/internal/i0;->b()V

    .line 1819
    .line 1820
    .line 1821
    :cond_51
    :goto_34
    if-eqz v43, :cond_5d

    .line 1822
    .line 1823
    if-eqz v35, :cond_5d

    .line 1824
    .line 1825
    invoke-virtual/range {v35 .. v35}, Landroid/view/View;->isAttachedToWindow()Z

    .line 1826
    .line 1827
    .line 1828
    move-result v0

    .line 1829
    if-eqz v0, :cond_5d

    .line 1830
    .line 1831
    invoke-virtual/range {v35 .. v35}, Landroid/view/View;->getVisibility()I

    .line 1832
    .line 1833
    .line 1834
    move-result v0

    .line 1835
    if-eqz v0, :cond_52

    .line 1836
    .line 1837
    goto/16 :goto_3e

    .line 1838
    .line 1839
    :cond_52
    invoke-virtual/range {v35 .. v35}, Landroid/view/View;->getAlpha()F

    .line 1840
    .line 1841
    .line 1842
    move-result v0

    .line 1843
    cmpg-float v2, v0, v29

    .line 1844
    .line 1845
    if-gtz v2, :cond_53

    .line 1846
    .line 1847
    goto/16 :goto_3e

    .line 1848
    .line 1849
    :cond_53
    move-object/from16 v2, v35

    .line 1850
    .line 1851
    const/4 v8, 0x0

    .line 1852
    :goto_35
    iget-object v9, v12, Lcom/anagh/openliquid/internal/i0;->s:[Landroid/view/View;

    .line 1853
    .line 1854
    if-eqz v2, :cond_55

    .line 1855
    .line 1856
    if-eq v2, v1, :cond_55

    .line 1857
    .line 1858
    array-length v4, v9

    .line 1859
    if-ge v8, v4, :cond_55

    .line 1860
    .line 1861
    add-int/lit8 v4, v8, 0x1

    .line 1862
    .line 1863
    aput-object v2, v9, v8

    .line 1864
    .line 1865
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 1866
    .line 1867
    .line 1868
    move-result-object v2

    .line 1869
    instance-of v5, v2, Landroid/view/View;

    .line 1870
    .line 1871
    if-eqz v5, :cond_54

    .line 1872
    .line 1873
    check-cast v2, Landroid/view/View;

    .line 1874
    .line 1875
    goto :goto_36

    .line 1876
    :cond_54
    move-object/from16 v2, v24

    .line 1877
    .line 1878
    :goto_36
    move v8, v4

    .line 1879
    goto :goto_35

    .line 1880
    :cond_55
    if-ne v2, v1, :cond_5d

    .line 1881
    .line 1882
    if-nez v8, :cond_56

    .line 1883
    .line 1884
    goto/16 :goto_3e

    .line 1885
    .line 1886
    :cond_56
    invoke-virtual {v3}, Landroid/graphics/Canvas;->save()I

    .line 1887
    .line 1888
    .line 1889
    move-result v10

    .line 1890
    add-int/lit8 v2, v8, -0x1

    .line 1891
    .line 1892
    move v4, v2

    .line 1893
    :goto_37
    if-ltz v4, :cond_59

    .line 1894
    .line 1895
    :try_start_3
    aget-object v5, v9, v4

    .line 1896
    .line 1897
    if-ne v4, v2, :cond_57

    .line 1898
    .line 1899
    move-object v6, v1

    .line 1900
    goto :goto_38

    .line 1901
    :cond_57
    add-int/lit8 v6, v4, 0x1

    .line 1902
    .line 1903
    aget-object v6, v9, v6

    .line 1904
    .line 1905
    :goto_38
    invoke-virtual {v5}, Landroid/view/View;->getLeft()I

    .line 1906
    .line 1907
    .line 1908
    move-result v7

    .line 1909
    invoke-virtual {v6}, Landroid/view/View;->getScrollX()I

    .line 1910
    .line 1911
    .line 1912
    move-result v11

    .line 1913
    sub-int/2addr v7, v11

    .line 1914
    int-to-float v7, v7

    .line 1915
    invoke-virtual {v5}, Landroid/view/View;->getTop()I

    .line 1916
    .line 1917
    .line 1918
    move-result v11

    .line 1919
    invoke-virtual {v6}, Landroid/view/View;->getScrollY()I

    .line 1920
    .line 1921
    .line 1922
    move-result v6

    .line 1923
    sub-int/2addr v11, v6

    .line 1924
    int-to-float v6, v11

    .line 1925
    invoke-virtual {v3, v7, v6}, Landroid/graphics/Canvas;->translate(FF)V

    .line 1926
    .line 1927
    .line 1928
    invoke-virtual {v5}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    .line 1929
    .line 1930
    .line 1931
    move-result-object v5

    .line 1932
    invoke-virtual {v5}, Landroid/graphics/Matrix;->isIdentity()Z

    .line 1933
    .line 1934
    .line 1935
    move-result v6

    .line 1936
    if-nez v6, :cond_58

    .line 1937
    .line 1938
    invoke-virtual {v3, v5}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 1939
    .line 1940
    .line 1941
    goto :goto_39

    .line 1942
    :catchall_3
    move-exception v0

    .line 1943
    move-object v2, v3

    .line 1944
    goto :goto_3c

    .line 1945
    :cond_58
    :goto_39
    add-int/lit8 v4, v4, -0x1

    .line 1946
    .line 1947
    goto :goto_37

    .line 1948
    :cond_59
    const/high16 v6, 0x3f800000    # 1.0f

    .line 1949
    .line 1950
    invoke-static {v6, v0}, Ljava/lang/Math;->min(FF)F

    .line 1951
    .line 1952
    .line 1953
    move-result v0

    .line 1954
    mul-float v0, v0, v23

    .line 1955
    .line 1956
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 1957
    .line 1958
    .line 1959
    move-result v7

    .line 1960
    const/16 v0, 0xff

    .line 1961
    .line 1962
    if-ge v7, v0, :cond_5a

    .line 1963
    .line 1964
    invoke-virtual/range {v35 .. v35}, Landroid/view/View;->getWidth()I

    .line 1965
    .line 1966
    .line 1967
    move-result v0

    .line 1968
    int-to-float v5, v0

    .line 1969
    invoke-virtual/range {v35 .. v35}, Landroid/view/View;->getHeight()I

    .line 1970
    .line 1971
    .line 1972
    move-result v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 1973
    int-to-float v6, v0

    .line 1974
    const/4 v3, 0x0

    .line 1975
    const/4 v4, 0x0

    .line 1976
    move-object/from16 v2, p1

    .line 1977
    .line 1978
    move-object/from16 v0, v28

    .line 1979
    .line 1980
    move/from16 v12, v30

    .line 1981
    .line 1982
    move-object/from16 v11, v35

    .line 1983
    .line 1984
    move/from16 v13, v42

    .line 1985
    .line 1986
    move-wide/from16 v14, v44

    .line 1987
    .line 1988
    :try_start_4
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->saveLayerAlpha(FFFFI)I

    .line 1989
    .line 1990
    .line 1991
    goto :goto_3a

    .line 1992
    :catchall_4
    move-exception v0

    .line 1993
    goto :goto_3c

    .line 1994
    :cond_5a
    move-object v2, v3

    .line 1995
    move-object/from16 v0, v28

    .line 1996
    .line 1997
    move/from16 v12, v30

    .line 1998
    .line 1999
    move-object/from16 v11, v35

    .line 2000
    .line 2001
    move/from16 v13, v42

    .line 2002
    .line 2003
    move-wide/from16 v14, v44

    .line 2004
    .line 2005
    :goto_3a
    invoke-virtual {v11, v2}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 2006
    .line 2007
    .line 2008
    const/4 v3, 0x0

    .line 2009
    :goto_3b
    if-ge v3, v8, :cond_5b

    .line 2010
    .line 2011
    aput-object v24, v9, v3

    .line 2012
    .line 2013
    add-int/lit8 v3, v3, 0x1

    .line 2014
    .line 2015
    goto :goto_3b

    .line 2016
    :cond_5b
    invoke-virtual {v2, v10}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 2017
    .line 2018
    .line 2019
    goto :goto_3f

    .line 2020
    :goto_3c
    const/4 v3, 0x0

    .line 2021
    :goto_3d
    if-ge v3, v8, :cond_5c

    .line 2022
    .line 2023
    aput-object v24, v9, v3

    .line 2024
    .line 2025
    add-int/lit8 v3, v3, 0x1

    .line 2026
    .line 2027
    goto :goto_3d

    .line 2028
    :cond_5c
    invoke-virtual {v2, v10}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 2029
    .line 2030
    .line 2031
    throw v0

    .line 2032
    :cond_5d
    :goto_3e
    move-object v2, v3

    .line 2033
    move-object/from16 v0, v28

    .line 2034
    .line 2035
    move/from16 v12, v30

    .line 2036
    .line 2037
    move/from16 v13, v42

    .line 2038
    .line 2039
    move-wide/from16 v14, v44

    .line 2040
    .line 2041
    :goto_3f
    const/4 v3, 0x0

    .line 2042
    :goto_40
    if-ge v3, v13, :cond_66

    .line 2043
    .line 2044
    invoke-virtual {v1, v12, v3}, Lcom/anagh/openliquid/internal/DragLayer;->getChildDrawingOrder(II)I

    .line 2045
    .line 2046
    .line 2047
    move-result v4

    .line 2048
    invoke-virtual {v1, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 2049
    .line 2050
    .line 2051
    move-result-object v4

    .line 2052
    if-eqz v27, :cond_5e

    .line 2053
    .line 2054
    if-ne v4, v0, :cond_5e

    .line 2055
    .line 2056
    goto :goto_44

    .line 2057
    :cond_5e
    iget-object v5, v1, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayView:Landroid/view/View;

    .line 2058
    .line 2059
    if-eq v4, v5, :cond_60

    .line 2060
    .line 2061
    instance-of v5, v4, Lcom/anagh/openliquid/internal/o0;

    .line 2062
    .line 2063
    if-eqz v5, :cond_5f

    .line 2064
    .line 2065
    goto :goto_41

    .line 2066
    :cond_5f
    const/4 v5, 0x0

    .line 2067
    goto :goto_42

    .line 2068
    :cond_60
    :goto_41
    const/4 v5, 0x1

    .line 2069
    :goto_42
    instance-of v6, v4, Lcom/anagh/openliquid/internal/BlurScreenLayout;

    .line 2070
    .line 2071
    if-eqz v6, :cond_62

    .line 2072
    .line 2073
    move-object v6, v4

    .line 2074
    check-cast v6, Lcom/anagh/openliquid/internal/BlurScreenLayout;

    .line 2075
    .line 2076
    invoke-virtual {v6}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 2077
    .line 2078
    .line 2079
    move-result-object v7

    .line 2080
    if-nez v7, :cond_61

    .line 2081
    .line 2082
    iget-object v7, v6, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 2083
    .line 2084
    if-nez v7, :cond_61

    .line 2085
    .line 2086
    iget-boolean v7, v6, Lcom/anagh/openliquid/internal/BlurScreenLayout;->p:Z

    .line 2087
    .line 2088
    if-eqz v7, :cond_62

    .line 2089
    .line 2090
    iget v6, v6, Lcom/anagh/openliquid/internal/BlurScreenLayout;->q:I

    .line 2091
    .line 2092
    if-lez v6, :cond_62

    .line 2093
    .line 2094
    :cond_61
    const/4 v6, 0x1

    .line 2095
    goto :goto_43

    .line 2096
    :cond_62
    const/4 v6, 0x0

    .line 2097
    :goto_43
    if-nez v5, :cond_63

    .line 2098
    .line 2099
    if-eqz v6, :cond_65

    .line 2100
    .line 2101
    :cond_63
    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    .line 2102
    .line 2103
    .line 2104
    move-result v5

    .line 2105
    if-eqz v5, :cond_64

    .line 2106
    .line 2107
    invoke-virtual {v4}, Landroid/view/View;->getAnimation()Landroid/view/animation/Animation;

    .line 2108
    .line 2109
    .line 2110
    move-result-object v5

    .line 2111
    if-eqz v5, :cond_65

    .line 2112
    .line 2113
    :cond_64
    invoke-virtual {v1, v2, v4, v14, v15}, Lcom/anagh/openliquid/internal/DragLayer;->drawChildForBackdrop(Landroid/graphics/Canvas;Landroid/view/View;J)V

    .line 2114
    .line 2115
    .line 2116
    :cond_65
    :goto_44
    add-int/lit8 v3, v3, 0x1

    .line 2117
    .line 2118
    goto :goto_40

    .line 2119
    :cond_66
    move v9, v13

    .line 2120
    :goto_45
    if-ge v9, v12, :cond_6d

    .line 2121
    .line 2122
    invoke-virtual {v1, v12, v9}, Lcom/anagh/openliquid/internal/DragLayer;->getChildDrawingOrder(II)I

    .line 2123
    .line 2124
    .line 2125
    move-result v0

    .line 2126
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 2127
    .line 2128
    .line 2129
    move-result-object v0

    .line 2130
    if-eqz v0, :cond_68

    .line 2131
    .line 2132
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 2133
    .line 2134
    .line 2135
    move-result v3

    .line 2136
    if-eqz v3, :cond_67

    .line 2137
    .line 2138
    invoke-virtual {v0}, Landroid/view/View;->getAnimation()Landroid/view/animation/Animation;

    .line 2139
    .line 2140
    .line 2141
    move-result-object v3

    .line 2142
    if-eqz v3, :cond_68

    .line 2143
    .line 2144
    :cond_67
    invoke-virtual {v1, v2, v0, v14, v15}, Lcom/anagh/openliquid/internal/DragLayer;->drawChildForBackdrop(Landroid/graphics/Canvas;Landroid/view/View;J)V

    .line 2145
    .line 2146
    .line 2147
    :cond_68
    add-int/lit8 v9, v9, 0x1

    .line 2148
    .line 2149
    goto :goto_45

    .line 2150
    :cond_69
    move-object/from16 v2, p1

    .line 2151
    .line 2152
    const/16 v16, 0x0

    .line 2153
    .line 2154
    const/high16 v23, 0x437f0000    # 255.0f

    .line 2155
    .line 2156
    iget v0, v1, Lcom/anagh/openliquid/internal/DragLayer;->mBackgroundAlpha:F

    .line 2157
    .line 2158
    cmpl-float v3, v0, v16

    .line 2159
    .line 2160
    if-lez v3, :cond_6a

    .line 2161
    .line 2162
    mul-float v0, v0, v23

    .line 2163
    .line 2164
    float-to-int v0, v0

    .line 2165
    shl-int/lit8 v0, v0, 0x18

    .line 2166
    .line 2167
    invoke-virtual {v2, v0}, Landroid/graphics/Canvas;->drawColor(I)V

    .line 2168
    .line 2169
    .line 2170
    :cond_6a
    invoke-super/range {p0 .. p1}, Landroid/widget/FrameLayout;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 2171
    .line 2172
    .line 2173
    iget v0, v1, Lcom/anagh/openliquid/internal/DragLayer;->mRealWarmupStep:I

    .line 2174
    .line 2175
    if-ltz v0, :cond_6c

    .line 2176
    .line 2177
    iget-boolean v0, v1, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 2178
    .line 2179
    if-nez v0, :cond_6c

    .line 2180
    .line 2181
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2182
    .line 2183
    if-lt v0, v9, :cond_6c

    .line 2184
    .line 2185
    iget-object v0, v1, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 2186
    .line 2187
    if-eqz v0, :cond_6c

    .line 2188
    .line 2189
    invoke-virtual {v2}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    .line 2190
    .line 2191
    .line 2192
    move-result v0

    .line 2193
    if-eqz v0, :cond_6c

    .line 2194
    .line 2195
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 2196
    .line 2197
    .line 2198
    move-result v3

    .line 2199
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 2200
    .line 2201
    .line 2202
    move-result v4

    .line 2203
    if-lez v3, :cond_6c

    .line 2204
    .line 2205
    if-lez v4, :cond_6c

    .line 2206
    .line 2207
    iget v5, v1, Lcom/anagh/openliquid/internal/DragLayer;->mRealWarmupStep:I

    .line 2208
    .line 2209
    iget-object v0, v1, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 2210
    .line 2211
    iget-boolean v6, v1, Lcom/anagh/openliquid/internal/DragLayer;->mRealWarmupBlur:Z

    .line 2212
    .line 2213
    iget-boolean v7, v1, Lcom/anagh/openliquid/internal/DragLayer;->mRealWarmupLiveGlass:Z

    .line 2214
    .line 2215
    invoke-virtual/range {v0 .. v7}, Lcom/anagh/openliquid/internal/i0;->f(Lcom/anagh/openliquid/internal/DragLayer;Landroid/graphics/Canvas;IIIZZ)Z

    .line 2216
    .line 2217
    .line 2218
    move-result v0

    .line 2219
    if-eqz v0, :cond_6b

    .line 2220
    .line 2221
    const/16 v26, 0x1

    .line 2222
    .line 2223
    add-int/lit8 v5, v5, 0x1

    .line 2224
    .line 2225
    iput v5, v1, Lcom/anagh/openliquid/internal/DragLayer;->mRealWarmupStep:I

    .line 2226
    .line 2227
    iget-object v0, v1, Lcom/anagh/openliquid/internal/DragLayer;->mShaderWarmupNextStepRunnable:Ljava/lang/Runnable;

    .line 2228
    .line 2229
    invoke-virtual {v1, v0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 2230
    .line 2231
    .line 2232
    goto :goto_46

    .line 2233
    :cond_6b
    const/4 v2, -0x1

    .line 2234
    iput v2, v1, Lcom/anagh/openliquid/internal/DragLayer;->mRealWarmupStep:I

    .line 2235
    .line 2236
    iget-object v0, v1, Lcom/anagh/openliquid/internal/DragLayer;->mShaderWarmupReleaseRunnable:Ljava/lang/Runnable;

    .line 2237
    .line 2238
    invoke-virtual {v1, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 2239
    .line 2240
    .line 2241
    iget-object v0, v1, Lcom/anagh/openliquid/internal/DragLayer;->mShaderWarmupReleaseRunnable:Ljava/lang/Runnable;

    .line 2242
    .line 2243
    const-wide/16 v2, 0x78

    .line 2244
    .line 2245
    invoke-virtual {v1, v0, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 2246
    .line 2247
    .line 2248
    :cond_6c
    :goto_46
    iget-boolean v0, v1, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 2249
    .line 2250
    if-nez v0, :cond_6d

    .line 2251
    .line 2252
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2253
    .line 2254
    if-lt v0, v9, :cond_6d

    .line 2255
    .line 2256
    iget-object v0, v1, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 2257
    .line 2258
    if-eqz v0, :cond_6d

    .line 2259
    .line 2260
    iget-boolean v2, v0, Lcom/anagh/openliquid/internal/i0;->C:Z

    .line 2261
    .line 2262
    if-eqz v2, :cond_6d

    .line 2263
    .line 2264
    iget v2, v1, Lcom/anagh/openliquid/internal/DragLayer;->mRealWarmupStep:I

    .line 2265
    .line 2266
    if-gez v2, :cond_6d

    .line 2267
    .line 2268
    iget-boolean v2, v0, Lcom/anagh/openliquid/internal/i0;->o:Z

    .line 2269
    .line 2270
    if-nez v2, :cond_6d

    .line 2271
    .line 2272
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/i0;->a()V

    .line 2273
    .line 2274
    .line 2275
    :cond_6d
    return-void
    .line 2276
    .line 2277
    .line 2278
    .line 2279
    .line 2280
    .line 2281
    .line 2282
    .line 2283
    .line 2284
    .line 2285
    .line 2286
    .line 2287
    .line 2288
    .line 2289
    .line 2290
    .line 2291
    .line 2292
    .line 2293
    .line 2294
    .line 2295
    .line 2296
    .line 2297
    .line 2298
    .line 2299
    .line 2300
    .line 2301
    .line 2302
    .line 2303
    .line 2304
    .line 2305
    .line 2306
    .line 2307
    .line 2308
    .line 2309
    .line 2310
    .line 2311
    .line 2312
    .line 2313
    .line 2314
    .line 2315
    .line 2316
    .line 2317
    .line 2318
    .line 2319
    .line 2320
    .line 2321
    .line 2322
    .line 2323
    .line 2324
    .line 2325
    .line 2326
    .line 2327
    .line 2328
    .line 2329
    .line 2330
    .line 2331
    .line 2332
    .line 2333
    .line 2334
    .line 2335
    .line 2336
    .line 2337
    .line 2338
    .line 2339
    .line 2340
    .line 2341
    .line 2342
    .line 2343
    .line 2344
    .line 2345
    .line 2346
    .line 2347
    .line 2348
    .line 2349
    .line 2350
    .line 2351
    .line 2352
    .line 2353
    .line 2354
    .line 2355
    .line 2356
    .line 2357
    .line 2358
    .line 2359
    .line 2360
    .line 2361
    .line 2362
    .line 2363
    .line 2364
    .line 2365
    .line 2366
    .line 2367
    .line 2368
    .line 2369
    .line 2370
    .line 2371
    .line 2372
    .line 2373
    .line 2374
    .line 2375
    .line 2376
    .line 2377
    .line 2378
    .line 2379
    .line 2380
    .line 2381
    .line 2382
    .line 2383
    .line 2384
    .line 2385
    .line 2386
    .line 2387
    .line 2388
    .line 2389
    .line 2390
    .line 2391
    .line 2392
    .line 2393
    .line 2394
    .line 2395
    .line 2396
    .line 2397
    .line 2398
    .line 2399
    .line 2400
    .line 2401
    .line 2402
    .line 2403
    .line 2404
    .line 2405
    .line 2406
    .line 2407
    .line 2408
    .line 2409
    .line 2410
    .line 2411
    .line 2412
    .line 2413
    .line 2414
    .line 2415
    .line 2416
    .line 2417
    .line 2418
    .line 2419
    .line 2420
    .line 2421
    .line 2422
    .line 2423
    .line 2424
    .line 2425
    .line 2426
    .line 2427
    .line 2428
    .line 2429
    .line 2430
    .line 2431
    .line 2432
    .line 2433
    .line 2434
    .line 2435
    .line 2436
    .line 2437
    .line 2438
    .line 2439
    .line 2440
    .line 2441
    .line 2442
    .line 2443
    .line 2444
    .line 2445
    .line 2446
    .line 2447
    .line 2448
    .line 2449
    .line 2450
    .line 2451
    .line 2452
    .line 2453
    .line 2454
    .line 2455
    .line 2456
    .line 2457
    .line 2458
    .line 2459
    .line 2460
    .line 2461
    .line 2462
    .line 2463
    .line 2464
    .line 2465
    .line 2466
    .line 2467
    .line 2468
    .line 2469
    .line 2470
    .line 2471
    .line 2472
    .line 2473
    .line 2474
    .line 2475
    .line 2476
    .line 2477
    .line 2478
    .line 2479
    .line 2480
    .line 2481
    .line 2482
    .line 2483
    .line 2484
    .line 2485
    .line 2486
    .line 2487
    .line 2488
    .line 2489
    .line 2490
    .line 2491
    .line 2492
    .line 2493
    .line 2494
    .line 2495
    .line 2496
    .line 2497
    .line 2498
    .line 2499
    .line 2500
    .line 2501
    .line 2502
    .line 2503
    .line 2504
    .line 2505
    .line 2506
    .line 2507
    .line 2508
    .line 2509
    .line 2510
    .line 2511
    .line 2512
    .line 2513
    .line 2514
    .line 2515
    .line 2516
    .line 2517
    .line 2518
    .line 2519
    .line 2520
    .line 2521
    .line 2522
    .line 2523
    .line 2524
    .line 2525
    .line 2526
    .line 2527
    .line 2528
    .line 2529
    .line 2530
    .line 2531
    .line 2532
    .line 2533
    .line 2534
    .line 2535
    .line 2536
    .line 2537
    .line 2538
    .line 2539
    .line 2540
    .line 2541
    .line 2542
    .line 2543
    .line 2544
    .line 2545
    .line 2546
    .line 2547
    .line 2548
    .line 2549
    .line 2550
    .line 2551
    .line 2552
    .line 2553
    .line 2554
    .line 2555
    .line 2556
    .line 2557
    .line 2558
    .line 2559
    .line 2560
    .line 2561
    .line 2562
    .line 2563
    .line 2564
    .line 2565
    .line 2566
    .line 2567
    .line 2568
    .line 2569
    .line 2570
    .line 2571
    .line 2572
    .line 2573
    .line 2574
    .line 2575
    .line 2576
    .line 2577
    .line 2578
    .line 2579
    .line 2580
    .line 2581
    .line 2582
    .line 2583
    .line 2584
    .line 2585
    .line 2586
    .line 2587
    .line 2588
    .line 2589
    .line 2590
    .line 2591
    .line 2592
    .line 2593
    .line 2594
    .line 2595
    .line 2596
    .line 2597
    .line 2598
    .line 2599
    .line 2600
    .line 2601
    .line 2602
    .line 2603
    .line 2604
    .line 2605
    .line 2606
    .line 2607
    .line 2608
    .line 2609
    .line 2610
    .line 2611
    .line 2612
    .line 2613
    .line 2614
    .line 2615
    .line 2616
    .line 2617
    .line 2618
    .line 2619
    .line 2620
    .line 2621
    .line 2622
    .line 2623
    .line 2624
    .line 2625
    .line 2626
    .line 2627
    .line 2628
    .line 2629
    .line 2630
    .line 2631
    .line 2632
    .line 2633
    .line 2634
    .line 2635
    .line 2636
    .line 2637
    .line 2638
    .line 2639
    .line 2640
    .line 2641
    .line 2642
    .line 2643
    .line 2644
    .line 2645
    .line 2646
    .line 2647
    .line 2648
    .line 2649
    .line 2650
    .line 2651
    .line 2652
    .line 2653
    .line 2654
    .line 2655
    .line 2656
    .line 2657
    .line 2658
    .line 2659
    .line 2660
    .line 2661
    .line 2662
    .line 2663
    .line 2664
    .line 2665
    .line 2666
    .line 2667
    .line 2668
    .line 2669
    .line 2670
    .line 2671
    .line 2672
    .line 2673
    .line 2674
    .line 2675
    .line 2676
    .line 2677
    .line 2678
    .line 2679
    .line 2680
    .line 2681
    .line 2682
    .line 2683
    .line 2684
    .line 2685
    .line 2686
    .line 2687
    .line 2688
    .line 2689
    .line 2690
    .line 2691
    .line 2692
    .line 2693
    .line 2694
    .line 2695
    .line 2696
    .line 2697
    .line 2698
    .line 2699
    .line 2700
    .line 2701
    .line 2702
    .line 2703
    .line 2704
    .line 2705
    .line 2706
    .line 2707
    .line 2708
    .line 2709
    .line 2710
    .line 2711
    .line 2712
    .line 2713
    .line 2714
    .line 2715
    .line 2716
    .line 2717
    .line 2718
    .line 2719
    .line 2720
    .line 2721
    .line 2722
    .line 2723
    .line 2724
    .line 2725
    .line 2726
    .line 2727
    .line 2728
    .line 2729
    .line 2730
    .line 2731
    .line 2732
    .line 2733
    .line 2734
    .line 2735
    .line 2736
    .line 2737
    .line 2738
    .line 2739
    .line 2740
    .line 2741
    .line 2742
    .line 2743
    .line 2744
    .line 2745
    .line 2746
    .line 2747
    .line 2748
    .line 2749
    .line 2750
    .line 2751
    .line 2752
    .line 2753
    .line 2754
    .line 2755
    .line 2756
    .line 2757
    .line 2758
    .line 2759
    .line 2760
    .line 2761
    .line 2762
    .line 2763
    .line 2764
    .line 2765
    .line 2766
    .line 2767
    .line 2768
    .line 2769
    .line 2770
    .line 2771
    .line 2772
    .line 2773
    .line 2774
    .line 2775
    .line 2776
    .line 2777
    .line 2778
    .line 2779
    .line 2780
    .line 2781
    .line 2782
    .line 2783
    .line 2784
    .line 2785
    .line 2786
    .line 2787
    .line 2788
    .line 2789
    .line 2790
    .line 2791
    .line 2792
    .line 2793
    .line 2794
    .line 2795
    .line 2796
    .line 2797
    .line 2798
    .line 2799
    .line 2800
    .line 2801
    .line 2802
    .line 2803
    .line 2804
    .line 2805
    .line 2806
    .line 2807
    .line 2808
    .line 2809
    .line 2810
    .line 2811
    .line 2812
    .line 2813
    .line 2814
    .line 2815
    .line 2816
    .line 2817
    .line 2818
    .line 2819
    .line 2820
    .line 2821
    .line 2822
    .line 2823
    .line 2824
    .line 2825
    .line 2826
    .line 2827
    .line 2828
    .line 2829
    .line 2830
    .line 2831
    .line 2832
    .line 2833
    .line 2834
    .line 2835
    .line 2836
    .line 2837
    .line 2838
    .line 2839
    .line 2840
    .line 2841
    .line 2842
    .line 2843
    .line 2844
    .line 2845
    .line 2846
    .line 2847
    .line 2848
    .line 2849
    .line 2850
    .line 2851
    .line 2852
    .line 2853
    .line 2854
    .line 2855
    .line 2856
    .line 2857
    .line 2858
    .line 2859
    .line 2860
    .line 2861
    .line 2862
    .line 2863
    .line 2864
    .line 2865
    .line 2866
    .line 2867
    .line 2868
    .line 2869
    .line 2870
    .line 2871
    .line 2872
    .line 2873
    .line 2874
    .line 2875
    .line 2876
    .line 2877
    .line 2878
    .line 2879
    .line 2880
    .line 2881
    .line 2882
    .line 2883
    .line 2884
    .line 2885
    .line 2886
    .line 2887
    .line 2888
    .line 2889
    .line 2890
    .line 2891
    .line 2892
    .line 2893
    .line 2894
    .line 2895
    .line 2896
    .line 2897
    .line 2898
    .line 2899
    .line 2900
    .line 2901
    .line 2902
    .line 2903
    .line 2904
    .line 2905
    .line 2906
    .line 2907
    .line 2908
    .line 2909
    .line 2910
    .line 2911
    .line 2912
    .line 2913
    .line 2914
    .line 2915
    .line 2916
    .line 2917
    .line 2918
    .line 2919
    .line 2920
    .line 2921
    .line 2922
    .line 2923
    .line 2924
    .line 2925
    .line 2926
    .line 2927
    .line 2928
    .line 2929
    .line 2930
    .line 2931
    .line 2932
    .line 2933
    .line 2934
    .line 2935
    .line 2936
    .line 2937
    .line 2938
    .line 2939
    .line 2940
    .line 2941
    .line 2942
    .line 2943
    .line 2944
    .line 2945
    .line 2946
    .line 2947
    .line 2948
    .line 2949
    .line 2950
    .line 2951
    .line 2952
    .line 2953
    .line 2954
    .line 2955
    .line 2956
    .line 2957
    .line 2958
    .line 2959
    .line 2960
    .line 2961
    .line 2962
    .line 2963
    .line 2964
    .line 2965
    .line 2966
    .line 2967
    .line 2968
    .line 2969
    .line 2970
    .line 2971
    .line 2972
    .line 2973
    .line 2974
    .line 2975
    .line 2976
    .line 2977
    .line 2978
    .line 2979
    .line 2980
    .line 2981
    .line 2982
    .line 2983
    .line 2984
    .line 2985
    .line 2986
    .line 2987
    .line 2988
    .line 2989
    .line 2990
    .line 2991
    .line 2992
    .line 2993
    .line 2994
    .line 2995
    .line 2996
    .line 2997
    .line 2998
    .line 2999
    .line 3000
    .line 3001
    .line 3002
    .line 3003
    .line 3004
    .line 3005
    .line 3006
    .line 3007
    .line 3008
    .line 3009
    .line 3010
    .line 3011
    .line 3012
    .line 3013
    .line 3014
    .line 3015
    .line 3016
    .line 3017
    .line 3018
    .line 3019
    .line 3020
    .line 3021
    .line 3022
    .line 3023
    .line 3024
    .line 3025
    .line 3026
    .line 3027
    .line 3028
    .line 3029
    .line 3030
    .line 3031
    .line 3032
    .line 3033
    .line 3034
    .line 3035
    .line 3036
    .line 3037
    .line 3038
    .line 3039
    .line 3040
    .line 3041
    .line 3042
    .line 3043
    .line 3044
    .line 3045
    .line 3046
    .line 3047
    .line 3048
    .line 3049
    .line 3050
    .line 3051
    .line 3052
    .line 3053
    .line 3054
    .line 3055
    .line 3056
    .line 3057
    .line 3058
    .line 3059
    .line 3060
    .line 3061
    .line 3062
    .line 3063
    .line 3064
    .line 3065
    .line 3066
    .line 3067
    .line 3068
    .line 3069
    .line 3070
    .line 3071
    .line 3072
    .line 3073
    .line 3074
    .line 3075
    .line 3076
    .line 3077
    .line 3078
    .line 3079
    .line 3080
    .line 3081
    .line 3082
    .line 3083
    .line 3084
    .line 3085
    .line 3086
    .line 3087
    .line 3088
    .line 3089
    .line 3090
    .line 3091
    .line 3092
    .line 3093
    .line 3094
    .line 3095
    .line 3096
    .line 3097
    .line 3098
    .line 3099
    .line 3100
    .line 3101
    .line 3102
    .line 3103
    .line 3104
    .line 3105
    .line 3106
    .line 3107
    .line 3108
    .line 3109
    .line 3110
    .line 3111
    .line 3112
.end method

.method public dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mDragController:Lcom/anagh/openliquid/internal/d0;

    .line 2
    .line 3
    iget-boolean v0, v0, Lcom/anagh/openliquid/internal/d0;->f:Z

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 17
    return p1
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

.method public dispatchUnhandledMove(Landroid/view/View;I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mDragController:Lcom/anagh/openliquid/internal/d0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/anagh/openliquid/internal/d0;->p:Landroid/view/View;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2}, Landroid/view/View;->dispatchUnhandledMove(Landroid/view/View;I)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    return p1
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
.end method

.method public drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/FrameLayout;->drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    instance-of p2, p2, Lcom/anagh/openliquid/internal/Workspace;

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-direct {p0, p1}, Lcom/anagh/openliquid/internal/DragLayer;->drawPageHints(Landroid/graphics/Canvas;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return p3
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
.end method

.method public drawChildForBackdrop(Landroid/graphics/Canvas;Landroid/view/View;J)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/anagh/openliquid/internal/DragLayer;->drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z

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
.end method

.method public bridge synthetic generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/DragLayer;->generateDefaultLayoutParams()Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic generateDefaultLayoutParams()Landroid/widget/FrameLayout$LayoutParams;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/DragLayer;->generateDefaultLayoutParams()Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;

    move-result-object v0

    return-object v0
.end method

.method public generateDefaultLayoutParams()Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;
    .locals 2

    .line 4
    new-instance v0, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;

    const/4 v1, -0x2

    invoke-direct {v0, v1, v1}, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;-><init>(II)V

    return-object v0
.end method

.method public bridge synthetic generateDefaultLayoutParams()Lcom/anagh/openliquid/internal/a1;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/DragLayer;->generateDefaultLayoutParams()Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/DragLayer;->generateLayoutParams(Landroid/util/AttributeSet;)Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/DragLayer;->generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic generateLayoutParams(Landroid/util/AttributeSet;)Landroid/widget/FrameLayout$LayoutParams;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/DragLayer;->generateLayoutParams(Landroid/util/AttributeSet;)Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;

    move-result-object p1

    return-object p1
.end method

.method public generateLayoutParams(Landroid/util/AttributeSet;)Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;
    .locals 2

    .line 6
    new-instance v0, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    .line 7
    invoke-direct {v0, v1, p1}, Lcom/anagh/openliquid/internal/a1;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, 0x0

    .line 8
    iput-boolean p1, v0, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->d:Z

    return-object v0
.end method

.method public generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;
    .locals 1

    .line 9
    new-instance v0, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;

    .line 10
    invoke-direct {v0, p1}, Lcom/anagh/openliquid/internal/a1;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    const/4 p1, 0x0

    .line 11
    iput-boolean p1, v0, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->d:Z

    return-object v0
.end method

.method public bridge synthetic generateLayoutParams(Landroid/util/AttributeSet;)Lcom/anagh/openliquid/internal/a1;
    .locals 0

    .line 4
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/DragLayer;->generateLayoutParams(Landroid/util/AttributeSet;)Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Lcom/anagh/openliquid/internal/a1;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/DragLayer;->generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;

    move-result-object p1

    return-object p1
.end method

.method public getAnimatedView()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mDropView:Lcom/anagh/openliquid/internal/o0;

    .line 2
    .line 3
    return-object v0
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

.method public getBackgroundAlpha()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mBackgroundAlpha:F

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

.method public getChildDrawingOrder(II)I
    .locals 2

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mChildCountOnLastUpdate:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/DragLayer;->updateChildIndices()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mTopViewIndex:I

    .line 9
    .line 10
    const/4 v1, -0x1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    add-int/lit8 p1, p1, -0x1

    .line 15
    .line 16
    if-ne p2, p1, :cond_2

    .line 17
    .line 18
    return v0

    .line 19
    :cond_2
    if-ge p2, v0, :cond_3

    .line 20
    .line 21
    :goto_0
    return p2

    .line 22
    :cond_3
    add-int/lit8 p2, p2, 0x1

    .line 23
    .line 24
    return p2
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

.method public getDescendantCoordRelativeToSelf(Landroid/view/View;[I)F
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, p2, v0}, Lcom/anagh/openliquid/internal/DragLayer;->getDescendantCoordRelativeToSelf(Landroid/view/View;[IZ)F

    move-result p1

    return p1
.end method

.method public getDescendantCoordRelativeToSelf(Landroid/view/View;[IZ)F
    .locals 10

    const/4 v0, 0x1

    .line 2
    sget-object v1, Lcom/anagh/openliquid/internal/f3;->a:Landroid/graphics/Rect;

    .line 3
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    const/4 v2, 0x2

    .line 4
    new-array v2, v2, [F

    const/4 v3, 0x0

    aget v4, p2, v3

    int-to-float v4, v4

    aput v4, v2, v3

    aget v4, p2, v0

    int-to-float v4, v4

    aput v4, v2, v0

    move-object v4, p1

    :goto_0
    if-eq v4, p0, :cond_0

    if-eqz v4, :cond_0

    .line 5
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v4

    check-cast v4, Landroid/view/View;

    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 8
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    :goto_1
    if-ge v6, v4, :cond_3

    .line 9
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroid/view/View;

    if-ne v7, p1, :cond_1

    if-eqz p3, :cond_2

    .line 10
    :cond_1
    aget v8, v2, v3

    invoke-virtual {v7}, Landroid/view/View;->getScrollX()I

    move-result v9

    int-to-float v9, v9

    sub-float/2addr v8, v9

    aput v8, v2, v3

    .line 11
    aget v8, v2, v0

    invoke-virtual {v7}, Landroid/view/View;->getScrollY()I

    move-result v9

    int-to-float v9, v9

    sub-float/2addr v8, v9

    aput v8, v2, v0

    .line 12
    :cond_2
    invoke-virtual {v7}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    move-result-object v8

    invoke-virtual {v8, v2}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 13
    aget v8, v2, v3

    invoke-virtual {v7}, Landroid/view/View;->getLeft()I

    move-result v9

    int-to-float v9, v9

    add-float/2addr v8, v9

    aput v8, v2, v3

    .line 14
    aget v8, v2, v0

    invoke-virtual {v7}, Landroid/view/View;->getTop()I

    move-result v9

    int-to-float v9, v9

    add-float/2addr v8, v9

    aput v8, v2, v0

    .line 15
    invoke-virtual {v7}, Landroid/view/View;->getScaleX()F

    move-result v7

    mul-float v5, v5, v7

    add-int/2addr v6, v0

    goto :goto_1

    .line 16
    :cond_3
    aget p1, v2, v3

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    aput p1, p2, v3

    .line 17
    aget p1, v2, v0

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    aput p1, p2, v0

    return v5
.end method

.method public getDescendantRectRelativeToSelf(Landroid/view/View;Landroid/graphics/Rect;)F
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mTmpXY:[I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aput v1, v0, v1

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    aput v1, v0, v2

    .line 8
    .line 9
    invoke-virtual {p0, p1, v0}, Lcom/anagh/openliquid/internal/DragLayer;->getDescendantCoordRelativeToSelf(Landroid/view/View;[I)F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget-object v3, p0, Lcom/anagh/openliquid/internal/DragLayer;->mTmpXY:[I

    .line 14
    .line 15
    aget v1, v3, v1

    .line 16
    .line 17
    aget v3, v3, v2

    .line 18
    .line 19
    int-to-float v4, v1

    .line 20
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    int-to-float v5, v5

    .line 25
    mul-float v5, v5, v0

    .line 26
    .line 27
    add-float/2addr v5, v4

    .line 28
    float-to-int v4, v5

    .line 29
    iget-object v5, p0, Lcom/anagh/openliquid/internal/DragLayer;->mTmpXY:[I

    .line 30
    .line 31
    aget v2, v5, v2

    .line 32
    .line 33
    int-to-float v2, v2

    .line 34
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    int-to-float p1, p1

    .line 39
    mul-float p1, p1, v0

    .line 40
    .line 41
    add-float/2addr p1, v2

    .line 42
    float-to-int p1, p1

    .line 43
    invoke-virtual {p2, v1, v3, v4, p1}, Landroid/graphics/Rect;->set(IIII)V

    .line 44
    .line 45
    .line 46
    return v0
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

.method public getEffectiveBackdropGeneration()J
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayUnderlyingFolder:Landroid/view/View;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v0, v0, Lcom/anagh/openliquid/internal/i0;->g:Landroid/graphics/RenderNode;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-static {v0}, La5/a;->q(Landroid/graphics/RenderNode;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 26
    .line 27
    iget-wide v0, v0, Lcom/anagh/openliquid/internal/i0;->R:J

    .line 28
    .line 29
    return-wide v0

    .line 30
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 31
    .line 32
    iget-wide v0, v0, Lcom/anagh/openliquid/internal/i0;->v:J

    .line 33
    .line 34
    return-wide v0

    .line 35
    :cond_1
    const-wide/16 v0, 0x0

    .line 36
    .line 37
    return-wide v0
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

.method public getEffectiveBackdropNode()Landroid/graphics/RenderNode;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mIsRecordingBackdrop:Z

    .line 6
    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mIsRecordingOverlayFolder:Z

    .line 10
    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayUnderlyingFolder:Landroid/view/View;

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    iget-object v0, v0, Lcom/anagh/openliquid/internal/i0;->g:Landroid/graphics/RenderNode;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-static {v0}, La5/a;->q(Landroid/graphics/RenderNode;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 33
    .line 34
    iget-object v0, v0, Lcom/anagh/openliquid/internal/i0;->g:Landroid/graphics/RenderNode;

    .line 35
    .line 36
    return-object v0

    .line 37
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/i0;->e()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 46
    .line 47
    iget-object v0, v0, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 48
    .line 49
    return-object v0

    .line 50
    :cond_2
    :goto_0
    const/4 v0, 0x0

    .line 51
    return-object v0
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

.method public getFolderBackdropGeneration()J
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
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-wide v0, v0, Lcom/anagh/openliquid/internal/i0;->v:J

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

.method public getFolderBackdropNode()Landroid/graphics/RenderNode;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mIsRecordingBackdrop:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/i0;->e()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 20
    .line 21
    iget-object v0, v0, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    return-object v0
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public getLocationInDragLayer(Landroid/view/View;[I)F
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    aput v0, p2, v0

    .line 3
    .line 4
    const/4 v1, 0x1

    .line 5
    aput v0, p2, v1

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, Lcom/anagh/openliquid/internal/DragLayer;->getDescendantCoordRelativeToSelf(Landroid/view/View;[I)F

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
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
.end method

.method public getOverlayFolderBlurProgress()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayFolderBlurProgress:F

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

.method public getViewRectRelativeToSelf(Landroid/view/View;Landroid/graphics/Rect;)V
    .locals 5

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/view/View;->getLocationInWindow([I)V

    .line 5
    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    aget v2, v0, v1

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    aget v4, v0, v3

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->getLocationInWindow([I)V

    .line 14
    .line 15
    .line 16
    aget v1, v0, v1

    .line 17
    .line 18
    aget v0, v0, v3

    .line 19
    .line 20
    sub-int/2addr v1, v2

    .line 21
    sub-int/2addr v0, v4

    .line 22
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    add-int/2addr v2, v1

    .line 27
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    add-int/2addr p1, v0

    .line 32
    invoke-virtual {p2, v1, v0, v2, p1}, Landroid/graphics/Rect;->set(IIII)V

    .line 33
    .line 34
    .line 35
    return-void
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

.method public hasOverlayUnderlyingFolder()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayUnderlyingFolder:Landroid/view/View;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-ne v0, p0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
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

.method public hasResizeFrames()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mResizeFrames:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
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

.method public hasValidFolderBackdropNode()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    if-lt v0, v1, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/i0;->e()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    return v0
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

.method public hidePageHints()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mShowPageHints:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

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
.end method

.method public invalidateChildInParent([ILandroid/graphics/Rect;)Landroid/view/ViewParent;
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->invalidateChildInParent([ILandroid/graphics/Rect;)Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-boolean p2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mIsRecordingBackdrop:Z

    .line 6
    .line 7
    if-nez p2, :cond_4

    .line 8
    .line 9
    iget-boolean p2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mIsRecordingOverlayFolder:Z

    .line 10
    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-boolean p2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 15
    .line 16
    if-eqz p2, :cond_4

    .line 17
    .line 18
    iget-object p2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropTarget:Landroid/view/View;

    .line 19
    .line 20
    if-eqz p2, :cond_4

    .line 21
    .line 22
    iget-boolean p2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropFrozen:Z

    .line 23
    .line 24
    const/16 v0, 0x1f

    .line 25
    .line 26
    if-eqz p2, :cond_1

    .line 27
    .line 28
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 29
    .line 30
    if-lt p2, v0, :cond_1

    .line 31
    .line 32
    iget-object p2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 33
    .line 34
    if-eqz p2, :cond_1

    .line 35
    .line 36
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/i0;->e()Z

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    if-eqz p2, :cond_1

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 44
    .line 45
    if-lt p2, v0, :cond_3

    .line 46
    .line 47
    iget-object p2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 48
    .line 49
    if-eqz p2, :cond_3

    .line 50
    .line 51
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayUnderlyingFolder:Landroid/view/View;

    .line 52
    .line 53
    const/4 v1, 0x1

    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    iput-boolean v1, p2, Lcom/anagh/openliquid/internal/i0;->M:Z

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    iput-boolean v1, p2, Lcom/anagh/openliquid/internal/i0;->D:Z

    .line 60
    .line 61
    :cond_3
    :goto_0
    iget-object p2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropListener:Lcom/anagh/openliquid/internal/j0;

    .line 62
    .line 63
    if-eqz p2, :cond_4

    .line 64
    .line 65
    invoke-interface {p2}, Lcom/anagh/openliquid/internal/j0;->b()V

    .line 66
    .line 67
    .line 68
    :cond_4
    :goto_1
    return-object p1
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
.end method

.method public invalidateExcludedIconOverlay()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mExcludedFolderIcon:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 10
    .line 11
    .line 12
    :cond_0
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
.end method

.method public isBackdropTarget(Landroid/view/View;)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropTarget:Landroid/view/View;

    .line 6
    .line 7
    if-ne v0, p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    return p1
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

.method public isBackdropTargetFloatingMenu()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropTarget:Landroid/view/View;

    .line 6
    .line 7
    instance-of v0, v0, Lt3/e;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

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

.method public isFolderBackdropCaptureEnabled()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    if-lt v0, v1, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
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

.method public isOpenEditMenu()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    instance-of v3, v3, Ln3/j;

    .line 14
    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    return v1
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

.method public isOpenFloatingMenu()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    instance-of v3, v3, Lt3/e;

    .line 14
    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    return v1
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

.method public isOverlayUnderlyingFolder(Landroid/view/View;)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayUnderlyingFolder:Landroid/view/View;

    .line 8
    .line 9
    if-ne v0, p1, :cond_0

    .line 10
    .line 11
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mIsRecordingBackdrop:Z

    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    return p1

    .line 17
    :cond_0
    const/4 p1, 0x0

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

.method public isRecordingBackdrop()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mIsRecordingBackdrop:Z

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

.method public mapCoordInSelfToDescendent(Landroid/view/View;[I)F
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, Lcom/anagh/openliquid/internal/f3;->a:Landroid/graphics/Rect;

    .line 3
    .line 4
    new-instance v1, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    new-array v2, v2, [F

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    aget v4, p2, v3

    .line 14
    .line 15
    int-to-float v4, v4

    .line 16
    aput v4, v2, v3

    .line 17
    .line 18
    aget v4, p2, v0

    .line 19
    .line 20
    int-to-float v4, v4

    .line 21
    aput v4, v2, v0

    .line 22
    .line 23
    :goto_0
    if-eq p1, p0, :cond_0

    .line 24
    .line 25
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Landroid/view/View;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    new-instance p1, Landroid/graphics/Matrix;

    .line 39
    .line 40
    invoke-direct {p1}, Landroid/graphics/Matrix;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    sub-int/2addr v4, v0

    .line 48
    const/high16 v5, 0x3f800000    # 1.0f

    .line 49
    .line 50
    :goto_1
    if-ltz v4, :cond_3

    .line 51
    .line 52
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    check-cast v6, Landroid/view/View;

    .line 57
    .line 58
    if-lez v4, :cond_1

    .line 59
    .line 60
    add-int/lit8 v7, v4, -0x1

    .line 61
    .line 62
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v7

    .line 66
    check-cast v7, Landroid/view/View;

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_1
    const/4 v7, 0x0

    .line 70
    :goto_2
    aget v8, v2, v3

    .line 71
    .line 72
    invoke-virtual {v6}, Landroid/view/View;->getScrollX()I

    .line 73
    .line 74
    .line 75
    move-result v9

    .line 76
    int-to-float v9, v9

    .line 77
    add-float/2addr v8, v9

    .line 78
    aput v8, v2, v3

    .line 79
    .line 80
    aget v8, v2, v0

    .line 81
    .line 82
    invoke-virtual {v6}, Landroid/view/View;->getScrollY()I

    .line 83
    .line 84
    .line 85
    move-result v6

    .line 86
    int-to-float v6, v6

    .line 87
    add-float/2addr v8, v6

    .line 88
    aput v8, v2, v0

    .line 89
    .line 90
    if-eqz v7, :cond_2

    .line 91
    .line 92
    aget v6, v2, v3

    .line 93
    .line 94
    invoke-virtual {v7}, Landroid/view/View;->getLeft()I

    .line 95
    .line 96
    .line 97
    move-result v8

    .line 98
    int-to-float v8, v8

    .line 99
    sub-float/2addr v6, v8

    .line 100
    aput v6, v2, v3

    .line 101
    .line 102
    aget v6, v2, v0

    .line 103
    .line 104
    invoke-virtual {v7}, Landroid/view/View;->getTop()I

    .line 105
    .line 106
    .line 107
    move-result v8

    .line 108
    int-to-float v8, v8

    .line 109
    sub-float/2addr v6, v8

    .line 110
    aput v6, v2, v0

    .line 111
    .line 112
    invoke-virtual {v7}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    invoke-virtual {v6, p1}, Landroid/graphics/Matrix;->invert(Landroid/graphics/Matrix;)Z

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1, v2}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v7}, Landroid/view/View;->getScaleX()F

    .line 123
    .line 124
    .line 125
    move-result v6

    .line 126
    mul-float v6, v6, v5

    .line 127
    .line 128
    move v5, v6

    .line 129
    :cond_2
    add-int/lit8 v4, v4, -0x1

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_3
    aget p1, v2, v3

    .line 133
    .line 134
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 135
    .line 136
    .line 137
    move-result p1

    .line 138
    aput p1, p2, v3

    .line 139
    .line 140
    aget p1, v2, v0

    .line 141
    .line 142
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 143
    .line 144
    .line 145
    move-result p1

    .line 146
    aput p1, p2, v0

    .line 147
    .line 148
    return v5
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

.method public onChildViewAdded(Landroid/view/View;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/anagh/openliquid/internal/InsertAbleFrameLayout;->onChildViewAdded(Landroid/view/View;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayView:Landroid/view/View;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/view/View;->bringToFront()V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/DragLayer;->updateChildIndices()V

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

.method public onChildViewRemoved(Landroid/view/View;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/DragLayer;->updateChildIndices()V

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

.method public onDescendantInvalidated(Landroid/view/View;Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onDescendantInvalidated(Landroid/view/View;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mIsRecordingBackdrop:Z

    .line 5
    .line 6
    if-nez v0, :cond_7

    .line 7
    .line 8
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mIsRecordingOverlayFolder:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto/16 :goto_0

    .line 13
    .line 14
    :cond_0
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 15
    .line 16
    if-eqz v0, :cond_7

    .line 17
    .line 18
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropTarget:Landroid/view/View;

    .line 19
    .line 20
    if-eqz v0, :cond_7

    .line 21
    .line 22
    iget-object v1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayUnderlyingFolder:Landroid/view/View;

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    const/16 v3, 0x1f

    .line 26
    .line 27
    if-eqz v1, :cond_3

    .line 28
    .line 29
    if-ne p1, v1, :cond_3

    .line 30
    .line 31
    iget-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mExcludedFolderIcon:Landroid/view/View;

    .line 32
    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    invoke-static {p2, p1}, Lcom/anagh/openliquid/internal/DragLayer;->isViewOrDescendant(Landroid/view/View;Landroid/view/View;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 43
    .line 44
    if-lt p1, v3, :cond_2

    .line 45
    .line 46
    iget-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 47
    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    iput-boolean v2, p1, Lcom/anagh/openliquid/internal/i0;->M:Z

    .line 51
    .line 52
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 53
    .line 54
    .line 55
    :cond_2
    iget-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropListener:Lcom/anagh/openliquid/internal/j0;

    .line 56
    .line 57
    if-eqz p1, :cond_7

    .line 58
    .line 59
    invoke-interface {p1}, Lcom/anagh/openliquid/internal/j0;->b()V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_3
    if-eq p1, v0, :cond_7

    .line 64
    .line 65
    instance-of v0, p1, Lcom/anagh/openliquid/internal/o0;

    .line 66
    .line 67
    if-nez v0, :cond_7

    .line 68
    .line 69
    instance-of v0, p1, Lcom/anagh/openliquid/internal/BlurScreenLayout;

    .line 70
    .line 71
    if-nez v0, :cond_7

    .line 72
    .line 73
    instance-of p1, p1, Lcom/anagh/openliquid/internal/BlurWallpaperBackground;

    .line 74
    .line 75
    if-nez p1, :cond_7

    .line 76
    .line 77
    iget-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mExcludedFolderIcon:Landroid/view/View;

    .line 78
    .line 79
    if-eqz p1, :cond_4

    .line 80
    .line 81
    invoke-static {p2, p1}, Lcom/anagh/openliquid/internal/DragLayer;->isViewOrDescendant(Landroid/view/View;Landroid/view/View;)Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-nez p1, :cond_7

    .line 86
    .line 87
    :cond_4
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropFrozen:Z

    .line 88
    .line 89
    if-eqz p1, :cond_5

    .line 90
    .line 91
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 92
    .line 93
    if-lt p1, v3, :cond_5

    .line 94
    .line 95
    iget-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 96
    .line 97
    if-eqz p1, :cond_5

    .line 98
    .line 99
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/i0;->e()Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-eqz p1, :cond_5

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_5
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 107
    .line 108
    if-lt p1, v3, :cond_6

    .line 109
    .line 110
    iget-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 111
    .line 112
    if-eqz p1, :cond_6

    .line 113
    .line 114
    iput-boolean v2, p1, Lcom/anagh/openliquid/internal/i0;->D:Z

    .line 115
    .line 116
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 117
    .line 118
    .line 119
    :cond_6
    iget-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropListener:Lcom/anagh/openliquid/internal/j0;

    .line 120
    .line 121
    if-eqz p1, :cond_7

    .line 122
    .line 123
    invoke-interface {p1}, Lcom/anagh/openliquid/internal/j0;->b()V

    .line 124
    .line 125
    .line 126
    :cond_7
    :goto_0
    return-void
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

.method public onDetachedFromWindow()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mExcludedFolderIcon:Landroid/view/View;

    .line 2
    .line 3
    instance-of v1, v0, Lm3/i;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    check-cast v0, Lm3/i;

    .line 9
    .line 10
    invoke-interface {v0, v2}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 14
    .line 15
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropFrozen:Z

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mDrawExcludedIconOnTop:Z

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    iput-object v1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropTarget:Landroid/view/View;

    .line 22
    .line 23
    iput-object v1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayUnderlyingFolder:Landroid/view/View;

    .line 24
    .line 25
    iput-object v1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mExcludedFolderIcon:Landroid/view/View;

    .line 26
    .line 27
    iput-object v1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropListener:Lcom/anagh/openliquid/internal/j0;

    .line 28
    .line 29
    invoke-direct {p0, v0}, Lcom/anagh/openliquid/internal/DragLayer;->finishRealOverlayWarmup(Z)V

    .line 30
    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    iput v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderScreenBlurProgress:F

    .line 34
    .line 35
    iput v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayFolderBlurProgress:F

    .line 36
    .line 37
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 38
    .line 39
    const/16 v1, 0x1f

    .line 40
    .line 41
    if-lt v0, v1, :cond_1

    .line 42
    .line 43
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 44
    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/i0;->a()V

    .line 48
    .line 49
    .line 50
    :cond_1
    invoke-super {p0}, Landroid/widget/FrameLayout;->onDetachedFromWindow()V

    .line 51
    .line 52
    .line 53
    return-void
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

.method public onEnterScrollArea(I)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mInScrollArea:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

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
.end method

.method public onExitScrollArea()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mInScrollArea:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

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
.end method

.method public onHoverEvent(Landroid/view/MotionEvent;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public onInterceptHoverEvent(Landroid/view/MotionEvent;)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mLauncher:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_a

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto/16 :goto_3

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mLauncher:Lcom/anagh/openliquid/internal/Launcher;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->getOpenFolder()Lcom/anagh/openliquid/internal/Folder;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    goto/16 :goto_3

    .line 27
    .line 28
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    const-string v3, "accessibility"

    .line 33
    .line 34
    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Landroid/view/accessibility/AccessibilityManager;

    .line 39
    .line 40
    if-eqz v2, :cond_a

    .line 41
    .line 42
    invoke-virtual {v2}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_a

    .line 47
    .line 48
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    const/4 v3, 0x7

    .line 53
    const/4 v4, 0x1

    .line 54
    if-eq v2, v3, :cond_5

    .line 55
    .line 56
    const/16 v3, 0x9

    .line 57
    .line 58
    if-eq v2, v3, :cond_2

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_2
    invoke-direct {p0, v0, p1}, Lcom/anagh/openliquid/internal/DragLayer;->isEventOverFolder(Lcom/anagh/openliquid/internal/Folder;Landroid/view/MotionEvent;)Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-nez v2, :cond_4

    .line 66
    .line 67
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/DragLayer;->isInAccessibleDrag()Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-eqz v2, :cond_3

    .line 72
    .line 73
    invoke-direct {p0, p1}, Lcom/anagh/openliquid/internal/DragLayer;->isEventOverDropTargetBar(Landroid/view/MotionEvent;)Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-eqz p1, :cond_3

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    iget-boolean p1, v0, Lcom/anagh/openliquid/internal/Folder;->a0:Z

    .line 81
    .line 82
    invoke-direct {p0, p1}, Lcom/anagh/openliquid/internal/DragLayer;->sendTapOutsideFolderAccessibilityEvent(Z)V

    .line 83
    .line 84
    .line 85
    iput-boolean v4, p0, Lcom/anagh/openliquid/internal/DragLayer;->mHoverPointClosesFolder:Z

    .line 86
    .line 87
    return v4

    .line 88
    :cond_4
    :goto_0
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mHoverPointClosesFolder:Z

    .line 89
    .line 90
    return v1

    .line 91
    :cond_5
    invoke-direct {p0, v0, p1}, Lcom/anagh/openliquid/internal/DragLayer;->isEventOverFolder(Lcom/anagh/openliquid/internal/Folder;Landroid/view/MotionEvent;)Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    if-nez v2, :cond_7

    .line 96
    .line 97
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/DragLayer;->isInAccessibleDrag()Z

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    if-eqz v2, :cond_6

    .line 102
    .line 103
    invoke-direct {p0, p1}, Lcom/anagh/openliquid/internal/DragLayer;->isEventOverDropTargetBar(Landroid/view/MotionEvent;)Z

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    if-eqz p1, :cond_6

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_6
    const/4 p1, 0x0

    .line 111
    goto :goto_2

    .line 112
    :cond_7
    :goto_1
    const/4 p1, 0x1

    .line 113
    :goto_2
    if-nez p1, :cond_8

    .line 114
    .line 115
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mHoverPointClosesFolder:Z

    .line 116
    .line 117
    if-nez v2, :cond_8

    .line 118
    .line 119
    iget-boolean p1, v0, Lcom/anagh/openliquid/internal/Folder;->a0:Z

    .line 120
    .line 121
    invoke-direct {p0, p1}, Lcom/anagh/openliquid/internal/DragLayer;->sendTapOutsideFolderAccessibilityEvent(Z)V

    .line 122
    .line 123
    .line 124
    iput-boolean v4, p0, Lcom/anagh/openliquid/internal/DragLayer;->mHoverPointClosesFolder:Z

    .line 125
    .line 126
    return v4

    .line 127
    :cond_8
    if-nez p1, :cond_9

    .line 128
    .line 129
    return v4

    .line 130
    :cond_9
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mHoverPointClosesFolder:Z

    .line 131
    .line 132
    :cond_a
    :goto_3
    return v1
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

.method public onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mLauncher:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->isWidgetConfigOverlayShowing()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x3

    .line 19
    if-nez v0, :cond_3

    .line 20
    .line 21
    invoke-direct {p0, p1, v1}, Lcom/anagh/openliquid/internal/DragLayer;->handleTouchDownFloatingMenu(Landroid/view/MotionEvent;Z)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-direct {p0, p1, v1}, Lcom/anagh/openliquid/internal/DragLayer;->handleTouchDownEditMenu(Landroid/view/MotionEvent;Z)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    invoke-direct {p0, p1, v1}, Lcom/anagh/openliquid/internal/DragLayer;->handleTouchDown(Landroid/view/MotionEvent;Z)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_6

    .line 40
    .line 41
    :goto_0
    return v1

    .line 42
    :cond_3
    if-eq v0, v1, :cond_4

    .line 43
    .line 44
    if-ne v0, v3, :cond_6

    .line 45
    .line 46
    :cond_4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mTouchCompleteListener:Lcom/anagh/openliquid/internal/k0;

    .line 47
    .line 48
    if-eqz v0, :cond_5

    .line 49
    .line 50
    check-cast v0, Lcom/anagh/openliquid/internal/a2;

    .line 51
    .line 52
    iget-object v4, v0, Lcom/anagh/openliquid/internal/a2;->l:LV1/l;

    .line 53
    .line 54
    iget-boolean v5, v4, LV1/l;->b:Z

    .line 55
    .line 56
    if-nez v5, :cond_5

    .line 57
    .line 58
    invoke-virtual {v4}, LV1/l;->c()V

    .line 59
    .line 60
    .line 61
    iget-object v4, v0, Lcom/anagh/openliquid/internal/a2;->K:Lcom/anagh/openliquid/internal/Y1;

    .line 62
    .line 63
    invoke-virtual {v0, v4}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 64
    .line 65
    .line 66
    iget-object v4, v0, Lcom/anagh/openliquid/internal/a2;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 67
    .line 68
    iget-boolean v4, v4, Lcom/anagh/openliquid/internal/Launcher;->showingFloatingMenu:Z

    .line 69
    .line 70
    if-nez v4, :cond_5

    .line 71
    .line 72
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/a2;->a()V

    .line 73
    .line 74
    .line 75
    :cond_5
    iput-object v2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mTouchCompleteListener:Lcom/anagh/openliquid/internal/k0;

    .line 76
    .line 77
    :cond_6
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/DragLayer;->hasResizeFrames()Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_7

    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/DragLayer;->clearAllResizeFrames()V

    .line 84
    .line 85
    .line 86
    return v1

    .line 87
    :cond_7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mDragController:Lcom/anagh/openliquid/internal/d0;

    .line 88
    .line 89
    iget-boolean v4, v0, Lcom/anagh/openliquid/internal/d0;->g:Z

    .line 90
    .line 91
    const/4 v5, 0x0

    .line 92
    if-eqz v4, :cond_8

    .line 93
    .line 94
    return v5

    .line 95
    :cond_8
    iget-object v4, v0, Lcom/anagh/openliquid/internal/d0;->A:Landroid/view/VelocityTracker;

    .line 96
    .line 97
    if-nez v4, :cond_9

    .line 98
    .line 99
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    iput-object v4, v0, Lcom/anagh/openliquid/internal/d0;->A:Landroid/view/VelocityTracker;

    .line 104
    .line 105
    :cond_9
    iget-object v4, v0, Lcom/anagh/openliquid/internal/d0;->A:Landroid/view/VelocityTracker;

    .line 106
    .line 107
    invoke-virtual {v4, p1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    invoke-virtual {v0, v6, p1}, Lcom/anagh/openliquid/internal/d0;->h(FF)[I

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    aget v5, p1, v5

    .line 127
    .line 128
    aget p1, p1, v1

    .line 129
    .line 130
    if-eqz v4, :cond_d

    .line 131
    .line 132
    if-eq v4, v1, :cond_b

    .line 133
    .line 134
    if-eq v4, v3, :cond_a

    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_a
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/d0;->a()V

    .line 138
    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_b
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 142
    .line 143
    .line 144
    move-result-wide v1

    .line 145
    iput-wide v1, v0, Lcom/anagh/openliquid/internal/d0;->w:J

    .line 146
    .line 147
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/d0;->f:Z

    .line 148
    .line 149
    if-eqz v1, :cond_c

    .line 150
    .line 151
    iget-object v1, v0, Lcom/anagh/openliquid/internal/d0;->k:Lcom/anagh/openliquid/internal/p0;

    .line 152
    .line 153
    iget-object v2, v1, Lcom/anagh/openliquid/internal/p0;->h:Lcom/anagh/openliquid/internal/m0;

    .line 154
    .line 155
    iget-object v1, v1, Lcom/anagh/openliquid/internal/p0;->g:Ljava/lang/Object;

    .line 156
    .line 157
    invoke-static {v1}, Lcom/anagh/openliquid/internal/DeleteDropTarget;->D(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    int-to-float v1, v5

    .line 161
    int-to-float p1, p1

    .line 162
    invoke-virtual {v0, v1, p1}, Lcom/anagh/openliquid/internal/d0;->e(FF)V

    .line 163
    .line 164
    .line 165
    :cond_c
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/d0;->f()V

    .line 166
    .line 167
    .line 168
    goto :goto_1

    .line 169
    :cond_d
    iput v5, v0, Lcom/anagh/openliquid/internal/d0;->h:I

    .line 170
    .line 171
    iput p1, v0, Lcom/anagh/openliquid/internal/d0;->i:I

    .line 172
    .line 173
    iput-object v2, v0, Lcom/anagh/openliquid/internal/d0;->t:Lcom/anagh/openliquid/internal/q0;

    .line 174
    .line 175
    :goto_1
    iget-boolean p1, v0, Lcom/anagh/openliquid/internal/d0;->f:Z

    .line 176
    .line 177
    return p1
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

.method public onLayout(ZIIII)V
    .locals 4

    .line 1
    :try_start_0
    invoke-super/range {p0 .. p5}, Landroid/widget/FrameLayout;->onLayout(ZIIII)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    :try_start_1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const/4 p3, 0x0

    .line 10
    :goto_0
    if-ge p3, p2, :cond_2

    .line 11
    .line 12
    invoke-virtual {p0, p3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p4

    .line 16
    invoke-virtual {p4}, Landroid/view/View;->getVisibility()I

    .line 17
    .line 18
    .line 19
    move-result p5

    .line 20
    const/16 v0, 0x8

    .line 21
    .line 22
    if-ne p5, v0, :cond_0

    .line 23
    .line 24
    goto :goto_2

    .line 25
    :cond_0
    invoke-virtual {p4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 26
    .line 27
    .line 28
    move-result-object p5

    .line 29
    instance-of v0, p5, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    check-cast p5, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;

    .line 34
    .line 35
    iget-boolean v0, p5, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->d:Z

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    iget v0, p5, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->b:I

    .line 40
    .line 41
    iget v1, p5, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->c:I

    .line 42
    .line 43
    invoke-virtual {p4}, Landroid/view/View;->getMeasuredWidth()I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    add-int/2addr v2, v0

    .line 48
    iget p5, p5, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->c:I

    .line 49
    .line 50
    invoke-virtual {p4}, Landroid/view/View;->getMeasuredHeight()I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    add-int/2addr p5, v3

    .line 55
    invoke-virtual {p4, v0, v1, v2, p5}, Landroid/view/View;->layout(IIII)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 56
    .line 57
    .line 58
    goto :goto_2

    .line 59
    :catchall_0
    move-exception v0

    .line 60
    :goto_1
    move-object p2, v0

    .line 61
    goto :goto_3

    .line 62
    :cond_1
    :goto_2
    add-int/lit8 p3, p3, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :catchall_1
    move-exception v0

    .line 66
    move-object p1, p0

    .line 67
    goto :goto_1

    .line 68
    :goto_3
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    :cond_2
    return-void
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
.end method

.method public onRequestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mLauncher:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->getOpenFolder()Lcom/anagh/openliquid/internal/Folder;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onRequestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    :cond_0
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/DragLayer;->isInAccessibleDrag()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    instance-of v0, p1, Lcom/anagh/openliquid/internal/SearchDropTargetBar;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onRequestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    return p1

    .line 35
    :cond_1
    const/4 p1, 0x0

    .line 36
    return p1

    .line 37
    :cond_2
    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onRequestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    return p1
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

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mLauncher:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->isWidgetConfigOverlayShowing()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto/16 :goto_3

    .line 13
    .line 14
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    float-to-int v2, v2

    .line 23
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    float-to-int v3, v3

    .line 28
    const/4 v4, 0x0

    .line 29
    const/4 v5, 0x3

    .line 30
    const/4 v6, 0x0

    .line 31
    if-nez v0, :cond_3

    .line 32
    .line 33
    invoke-direct {p0, p1, v6}, Lcom/anagh/openliquid/internal/DragLayer;->handleTouchDownFloatingMenu(Landroid/view/MotionEvent;Z)Z

    .line 34
    .line 35
    .line 36
    move-result v7

    .line 37
    if-eqz v7, :cond_1

    .line 38
    .line 39
    goto/16 :goto_3

    .line 40
    .line 41
    :cond_1
    invoke-direct {p0, p1, v6}, Lcom/anagh/openliquid/internal/DragLayer;->handleTouchDownEditMenu(Landroid/view/MotionEvent;Z)Z

    .line 42
    .line 43
    .line 44
    move-result v7

    .line 45
    if-eqz v7, :cond_2

    .line 46
    .line 47
    goto/16 :goto_3

    .line 48
    .line 49
    :cond_2
    invoke-direct {p0, p1, v6}, Lcom/anagh/openliquid/internal/DragLayer;->handleTouchDown(Landroid/view/MotionEvent;Z)Z

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    if-eqz v7, :cond_6

    .line 54
    .line 55
    goto/16 :goto_3

    .line 56
    .line 57
    :cond_3
    if-eq v0, v1, :cond_4

    .line 58
    .line 59
    if-ne v0, v5, :cond_6

    .line 60
    .line 61
    :cond_4
    iget-object v7, p0, Lcom/anagh/openliquid/internal/DragLayer;->mTouchCompleteListener:Lcom/anagh/openliquid/internal/k0;

    .line 62
    .line 63
    if-eqz v7, :cond_5

    .line 64
    .line 65
    check-cast v7, Lcom/anagh/openliquid/internal/a2;

    .line 66
    .line 67
    iget-object v8, v7, Lcom/anagh/openliquid/internal/a2;->l:LV1/l;

    .line 68
    .line 69
    iget-boolean v9, v8, LV1/l;->b:Z

    .line 70
    .line 71
    if-nez v9, :cond_5

    .line 72
    .line 73
    invoke-virtual {v8}, LV1/l;->c()V

    .line 74
    .line 75
    .line 76
    iget-object v8, v7, Lcom/anagh/openliquid/internal/a2;->K:Lcom/anagh/openliquid/internal/Y1;

    .line 77
    .line 78
    invoke-virtual {v7, v8}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 79
    .line 80
    .line 81
    iget-object v8, v7, Lcom/anagh/openliquid/internal/a2;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 82
    .line 83
    iget-boolean v8, v8, Lcom/anagh/openliquid/internal/Launcher;->showingFloatingMenu:Z

    .line 84
    .line 85
    if-nez v8, :cond_5

    .line 86
    .line 87
    invoke-virtual {v7}, Lcom/anagh/openliquid/internal/a2;->a()V

    .line 88
    .line 89
    .line 90
    :cond_5
    iput-object v4, p0, Lcom/anagh/openliquid/internal/DragLayer;->mTouchCompleteListener:Lcom/anagh/openliquid/internal/k0;

    .line 91
    .line 92
    :cond_6
    iget-object v7, p0, Lcom/anagh/openliquid/internal/DragLayer;->mCurrentResizeFrame:Lcom/anagh/openliquid/internal/f;

    .line 93
    .line 94
    const/4 v8, 0x2

    .line 95
    if-eqz v7, :cond_9

    .line 96
    .line 97
    if-eq v0, v1, :cond_8

    .line 98
    .line 99
    if-eq v0, v8, :cond_7

    .line 100
    .line 101
    if-eq v0, v5, :cond_8

    .line 102
    .line 103
    goto/16 :goto_3

    .line 104
    .line 105
    :cond_7
    iget p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mXDown:I

    .line 106
    .line 107
    sub-int/2addr v2, p1

    .line 108
    iget p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mYDown:I

    .line 109
    .line 110
    sub-int/2addr v3, p1

    .line 111
    invoke-virtual {v7, v2, v3}, Lcom/anagh/openliquid/internal/f;->e(II)V

    .line 112
    .line 113
    .line 114
    return v1

    .line 115
    :cond_8
    iget p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mXDown:I

    .line 116
    .line 117
    sub-int/2addr v2, p1

    .line 118
    iget p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mYDown:I

    .line 119
    .line 120
    sub-int/2addr v3, p1

    .line 121
    invoke-virtual {v7, v2, v3}, Lcom/anagh/openliquid/internal/f;->e(II)V

    .line 122
    .line 123
    .line 124
    iget-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mCurrentResizeFrame:Lcom/anagh/openliquid/internal/f;

    .line 125
    .line 126
    iget-object v0, p1, Lcom/anagh/openliquid/internal/f;->m:Lcom/anagh/openliquid/internal/CellLayout;

    .line 127
    .line 128
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getCellWidth()I

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getWidthGap()I

    .line 133
    .line 134
    .line 135
    move-result v3

    .line 136
    add-int/2addr v3, v2

    .line 137
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getCellHeight()I

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getHeightGap()I

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    add-int/2addr v0, v2

    .line 146
    iget v2, p1, Lcom/anagh/openliquid/internal/f;->I:I

    .line 147
    .line 148
    mul-int v2, v2, v3

    .line 149
    .line 150
    iput v2, p1, Lcom/anagh/openliquid/internal/f;->O:I

    .line 151
    .line 152
    iget v2, p1, Lcom/anagh/openliquid/internal/f;->J:I

    .line 153
    .line 154
    mul-int v2, v2, v0

    .line 155
    .line 156
    iput v2, p1, Lcom/anagh/openliquid/internal/f;->P:I

    .line 157
    .line 158
    iput v6, p1, Lcom/anagh/openliquid/internal/f;->M:I

    .line 159
    .line 160
    iput v6, p1, Lcom/anagh/openliquid/internal/f;->N:I

    .line 161
    .line 162
    new-instance v0, Lcom/anagh/openliquid/internal/d;

    .line 163
    .line 164
    const/4 v2, 0x0

    .line 165
    invoke-direct {v0, v2, p1}, Lcom/anagh/openliquid/internal/d;-><init>(ILjava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 169
    .line 170
    .line 171
    iput-object v4, p0, Lcom/anagh/openliquid/internal/DragLayer;->mCurrentResizeFrame:Lcom/anagh/openliquid/internal/f;

    .line 172
    .line 173
    return v1

    .line 174
    :cond_9
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mDragController:Lcom/anagh/openliquid/internal/d0;

    .line 175
    .line 176
    iget-boolean v2, v0, Lcom/anagh/openliquid/internal/d0;->f:Z

    .line 177
    .line 178
    if-eqz v2, :cond_13

    .line 179
    .line 180
    iget-boolean v2, v0, Lcom/anagh/openliquid/internal/d0;->g:Z

    .line 181
    .line 182
    if-eqz v2, :cond_a

    .line 183
    .line 184
    goto/16 :goto_4

    .line 185
    .line 186
    :cond_a
    :try_start_0
    iget-object v2, v0, Lcom/anagh/openliquid/internal/d0;->A:Landroid/view/VelocityTracker;

    .line 187
    .line 188
    if-nez v2, :cond_b

    .line 189
    .line 190
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    iput-object v2, v0, Lcom/anagh/openliquid/internal/d0;->A:Landroid/view/VelocityTracker;

    .line 195
    .line 196
    :cond_b
    iget-object v2, v0, Lcom/anagh/openliquid/internal/d0;->A:Landroid/view/VelocityTracker;

    .line 197
    .line 198
    invoke-virtual {v2, p1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 202
    .line 203
    .line 204
    move-result v2

    .line 205
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 206
    .line 207
    .line 208
    move-result v3

    .line 209
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 210
    .line 211
    .line 212
    move-result p1

    .line 213
    invoke-virtual {v0, v3, p1}, Lcom/anagh/openliquid/internal/d0;->h(FF)[I

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    aget v3, p1, v6

    .line 218
    .line 219
    aget p1, p1, v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 220
    .line 221
    iget-object v4, v0, Lcom/anagh/openliquid/internal/d0;->b:Landroid/os/Handler;

    .line 222
    .line 223
    iget-object v7, v0, Lcom/anagh/openliquid/internal/d0;->s:LG0/n;

    .line 224
    .line 225
    if-eqz v2, :cond_10

    .line 226
    .line 227
    if-eq v2, v1, :cond_e

    .line 228
    .line 229
    if-eq v2, v8, :cond_d

    .line 230
    .line 231
    if-eq v2, v5, :cond_c

    .line 232
    .line 233
    goto :goto_3

    .line 234
    :cond_c
    :try_start_1
    invoke-virtual {v4, v7}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/d0;->a()V

    .line 238
    .line 239
    .line 240
    return v1

    .line 241
    :catchall_0
    move-exception p1

    .line 242
    goto :goto_2

    .line 243
    :cond_d
    invoke-virtual {v0, v3, p1}, Lcom/anagh/openliquid/internal/d0;->j(II)V

    .line 244
    .line 245
    .line 246
    return v1

    .line 247
    :cond_e
    invoke-virtual {v0, v3, p1}, Lcom/anagh/openliquid/internal/d0;->j(II)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v4, v7}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 251
    .line 252
    .line 253
    iget-boolean v2, v0, Lcom/anagh/openliquid/internal/d0;->f:Z

    .line 254
    .line 255
    if-eqz v2, :cond_f

    .line 256
    .line 257
    iget-object v2, v0, Lcom/anagh/openliquid/internal/d0;->k:Lcom/anagh/openliquid/internal/p0;

    .line 258
    .line 259
    iget-object v4, v2, Lcom/anagh/openliquid/internal/p0;->h:Lcom/anagh/openliquid/internal/m0;

    .line 260
    .line 261
    iget-object v2, v2, Lcom/anagh/openliquid/internal/p0;->g:Ljava/lang/Object;

    .line 262
    .line 263
    invoke-static {v2}, Lcom/anagh/openliquid/internal/DeleteDropTarget;->D(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    int-to-float v2, v3

    .line 267
    int-to-float p1, p1

    .line 268
    invoke-virtual {v0, v2, p1}, Lcom/anagh/openliquid/internal/d0;->e(FF)V

    .line 269
    .line 270
    .line 271
    :cond_f
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/d0;->f()V

    .line 272
    .line 273
    .line 274
    return v1

    .line 275
    :cond_10
    iput v3, v0, Lcom/anagh/openliquid/internal/d0;->h:I

    .line 276
    .line 277
    iput p1, v0, Lcom/anagh/openliquid/internal/d0;->i:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 278
    .line 279
    iget v2, v0, Lcom/anagh/openliquid/internal/d0;->j:I

    .line 280
    .line 281
    if-lt v3, v2, :cond_12

    .line 282
    .line 283
    :try_start_2
    iget-object v5, v0, Lcom/anagh/openliquid/internal/d0;->o:Landroid/view/View;

    .line 284
    .line 285
    invoke-virtual {v5}, Landroid/view/View;->getWidth()I

    .line 286
    .line 287
    .line 288
    move-result v5

    .line 289
    sub-int/2addr v5, v2

    .line 290
    if-le v3, v5, :cond_11

    .line 291
    .line 292
    goto :goto_0

    .line 293
    :cond_11
    iput v6, v0, Lcom/anagh/openliquid/internal/d0;->r:I

    .line 294
    .line 295
    goto :goto_1

    .line 296
    :cond_12
    :goto_0
    iput v1, v0, Lcom/anagh/openliquid/internal/d0;->r:I

    .line 297
    .line 298
    const-wide/16 v5, 0x1f4

    .line 299
    .line 300
    invoke-virtual {v4, v7, v5, v6}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 301
    .line 302
    .line 303
    :goto_1
    invoke-virtual {v0, v3, p1}, Lcom/anagh/openliquid/internal/d0;->j(II)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 304
    .line 305
    .line 306
    return v1

    .line 307
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    :goto_3
    return v1

    .line 311
    :cond_13
    :goto_4
    return v6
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

.method public setBackgroundAlpha(F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mBackgroundAlpha:F

    .line 2
    .line 3
    cmpl-float v0, p1, v0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mBackgroundAlpha:F

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 10
    .line 11
    .line 12
    :cond_0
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

.method public setFolderBackdropCapture(Landroid/view/View;Landroid/view/View;ZLcom/anagh/openliquid/internal/j0;)V
    .locals 6

    .line 1
    const/4 v3, 0x1

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move v4, p3

    .line 6
    move-object v5, p4

    .line 7
    invoke-virtual/range {v0 .. v5}, Lcom/anagh/openliquid/internal/DragLayer;->setOverlayBackdropCapture(Landroid/view/View;Landroid/view/View;ZZLcom/anagh/openliquid/internal/j0;)V

    .line 8
    .line 9
    .line 10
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

.method public setFolderBackdropFrozen(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropFrozen:Z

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

.method public setFolderScreenBlurProgress(F)V
    .locals 2

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    invoke-static {v0, p1}, Ljava/lang/Math;->min(FF)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderScreenBlurProgress:F

    .line 13
    .line 14
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 15
    .line 16
    const/16 v1, 0x1f

    .line 17
    .line 18
    if-lt v0, v1, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/i0;->i(F)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 31
    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
    .line 38
    .line 39
.end method

.method public setOverlayBackdropCapture(Landroid/view/View;Landroid/view/View;ZZLcom/anagh/openliquid/internal/j0;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p4

    .line 4
    .line 5
    iget-object v2, v0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropTarget:Landroid/view/View;

    .line 6
    .line 7
    iget-object v3, v0, Lcom/anagh/openliquid/internal/DragLayer;->mExcludedFolderIcon:Landroid/view/View;

    .line 8
    .line 9
    iget-object v4, v0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayUnderlyingFolder:Landroid/view/View;

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    move-object/from16 v6, p1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v6, v5

    .line 18
    :goto_0
    if-eqz v1, :cond_1

    .line 19
    .line 20
    move-object/from16 v7, p2

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move-object v7, v5

    .line 24
    :goto_1
    const/4 v8, 0x1

    .line 25
    const/4 v9, 0x0

    .line 26
    if-eqz v1, :cond_3

    .line 27
    .line 28
    if-eqz p3, :cond_2

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_2
    const/4 v10, 0x0

    .line 32
    goto :goto_3

    .line 33
    :cond_3
    :goto_2
    const/4 v10, 0x1

    .line 34
    :goto_3
    if-eqz v1, :cond_4

    .line 35
    .line 36
    instance-of v11, v6, Lt3/e;

    .line 37
    .line 38
    if-eqz v11, :cond_4

    .line 39
    .line 40
    iget-object v11, v0, Lcom/anagh/openliquid/internal/DragLayer;->mLauncher:Lcom/anagh/openliquid/internal/Launcher;

    .line 41
    .line 42
    if-eqz v11, :cond_4

    .line 43
    .line 44
    invoke-virtual {v11}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 45
    .line 46
    .line 47
    move-result-object v11

    .line 48
    if-eqz v11, :cond_4

    .line 49
    .line 50
    iget-object v11, v0, Lcom/anagh/openliquid/internal/DragLayer;->mLauncher:Lcom/anagh/openliquid/internal/Launcher;

    .line 51
    .line 52
    invoke-virtual {v11}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 53
    .line 54
    .line 55
    move-result-object v11

    .line 56
    invoke-virtual {v11}, Lcom/anagh/openliquid/internal/Workspace;->getOpenFolder()Lcom/anagh/openliquid/internal/Folder;

    .line 57
    .line 58
    .line 59
    move-result-object v11

    .line 60
    if-eqz v11, :cond_4

    .line 61
    .line 62
    invoke-virtual {v11}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 63
    .line 64
    .line 65
    move-result-object v12

    .line 66
    if-ne v12, v0, :cond_4

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_4
    move-object v11, v5

    .line 70
    :goto_4
    if-eq v2, v6, :cond_5

    .line 71
    .line 72
    const/4 v12, 0x1

    .line 73
    goto :goto_5

    .line 74
    :cond_5
    const/4 v12, 0x0

    .line 75
    :goto_5
    if-eq v4, v11, :cond_6

    .line 76
    .line 77
    const/4 v13, 0x1

    .line 78
    goto :goto_6

    .line 79
    :cond_6
    const/4 v13, 0x0

    .line 80
    :goto_6
    if-eq v3, v7, :cond_7

    .line 81
    .line 82
    const/4 v14, 0x1

    .line 83
    goto :goto_7

    .line 84
    :cond_7
    const/4 v14, 0x0

    .line 85
    :goto_7
    iget-boolean v15, v0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 86
    .line 87
    if-ne v15, v1, :cond_9

    .line 88
    .line 89
    if-nez v12, :cond_9

    .line 90
    .line 91
    if-nez v13, :cond_9

    .line 92
    .line 93
    if-nez v14, :cond_9

    .line 94
    .line 95
    iget-boolean v15, v0, Lcom/anagh/openliquid/internal/DragLayer;->mDrawExcludedIconOnTop:Z

    .line 96
    .line 97
    if-eq v15, v10, :cond_8

    .line 98
    .line 99
    goto :goto_8

    .line 100
    :cond_8
    const/4 v15, 0x0

    .line 101
    goto :goto_9

    .line 102
    :cond_9
    :goto_8
    const/4 v15, 0x1

    .line 103
    :goto_9
    if-eqz v1, :cond_c

    .line 104
    .line 105
    if-eqz v2, :cond_a

    .line 106
    .line 107
    if-eq v2, v11, :cond_b

    .line 108
    .line 109
    :cond_a
    if-eqz v4, :cond_c

    .line 110
    .line 111
    if-ne v4, v6, :cond_c

    .line 112
    .line 113
    :cond_b
    const/4 v4, 0x1

    .line 114
    goto :goto_a

    .line 115
    :cond_c
    const/4 v4, 0x0

    .line 116
    :goto_a
    iput-object v6, v0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropTarget:Landroid/view/View;

    .line 117
    .line 118
    iput-object v11, v0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayUnderlyingFolder:Landroid/view/View;

    .line 119
    .line 120
    iput-object v7, v0, Lcom/anagh/openliquid/internal/DragLayer;->mExcludedFolderIcon:Landroid/view/View;

    .line 121
    .line 122
    iput-boolean v10, v0, Lcom/anagh/openliquid/internal/DragLayer;->mDrawExcludedIconOnTop:Z

    .line 123
    .line 124
    if-eqz v1, :cond_d

    .line 125
    .line 126
    move-object/from16 v5, p5

    .line 127
    .line 128
    :cond_d
    iput-object v5, v0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropListener:Lcom/anagh/openliquid/internal/j0;

    .line 129
    .line 130
    if-eqz v1, :cond_e

    .line 131
    .line 132
    if-eqz v6, :cond_e

    .line 133
    .line 134
    const/4 v1, 0x1

    .line 135
    goto :goto_b

    .line 136
    :cond_e
    const/4 v1, 0x0

    .line 137
    :goto_b
    iput-boolean v1, v0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 138
    .line 139
    const/16 v5, 0x1f

    .line 140
    .line 141
    if-eqz v1, :cond_10

    .line 142
    .line 143
    iget v1, v0, Lcom/anagh/openliquid/internal/DragLayer;->mRealWarmupStep:I

    .line 144
    .line 145
    if-gez v1, :cond_f

    .line 146
    .line 147
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 148
    .line 149
    if-lt v1, v5, :cond_10

    .line 150
    .line 151
    iget-object v1, v0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 152
    .line 153
    if-eqz v1, :cond_10

    .line 154
    .line 155
    iget-boolean v1, v1, Lcom/anagh/openliquid/internal/i0;->o:Z

    .line 156
    .line 157
    if-eqz v1, :cond_10

    .line 158
    .line 159
    :cond_f
    invoke-direct {v0, v9}, Lcom/anagh/openliquid/internal/DragLayer;->finishRealOverlayWarmup(Z)V

    .line 160
    .line 161
    .line 162
    :cond_10
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 163
    .line 164
    const/4 v6, 0x0

    .line 165
    if-nez v1, :cond_11

    .line 166
    .line 167
    iput v6, v0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderScreenBlurProgress:F

    .line 168
    .line 169
    iput v6, v0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayFolderBlurProgress:F

    .line 170
    .line 171
    iput-boolean v9, v0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropFrozen:Z

    .line 172
    .line 173
    iput-boolean v8, v0, Lcom/anagh/openliquid/internal/DragLayer;->mDrawExcludedIconOnTop:Z

    .line 174
    .line 175
    goto :goto_c

    .line 176
    :cond_11
    if-nez v11, :cond_12

    .line 177
    .line 178
    iput v6, v0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayFolderBlurProgress:F

    .line 179
    .line 180
    goto :goto_c

    .line 181
    :cond_12
    if-eqz v13, :cond_13

    .line 182
    .line 183
    iput v6, v0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayFolderBlurProgress:F

    .line 184
    .line 185
    :cond_13
    :goto_c
    if-eqz v14, :cond_15

    .line 186
    .line 187
    if-eqz v3, :cond_15

    .line 188
    .line 189
    instance-of v1, v3, Lm3/i;

    .line 190
    .line 191
    if-eqz v1, :cond_14

    .line 192
    .line 193
    move-object v1, v3

    .line 194
    check-cast v1, Lm3/i;

    .line 195
    .line 196
    invoke-interface {v1, v9}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 197
    .line 198
    .line 199
    :cond_14
    invoke-virtual {v3}, Landroid/view/View;->invalidate()V

    .line 200
    .line 201
    .line 202
    :cond_15
    if-eqz v14, :cond_16

    .line 203
    .line 204
    if-eqz v7, :cond_16

    .line 205
    .line 206
    invoke-virtual {v7}, Landroid/view/View;->invalidate()V

    .line 207
    .line 208
    .line 209
    :cond_16
    if-nez v4, :cond_17

    .line 210
    .line 211
    if-eqz v12, :cond_17

    .line 212
    .line 213
    if-eqz v2, :cond_17

    .line 214
    .line 215
    invoke-static {v2}, Lcom/anagh/openliquid/internal/DragLayer;->invalidateLiquidGlassSubtree(Landroid/view/View;)V

    .line 216
    .line 217
    .line 218
    :cond_17
    if-nez v4, :cond_18

    .line 219
    .line 220
    if-eqz v12, :cond_18

    .line 221
    .line 222
    iget-object v1, v0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropTarget:Landroid/view/View;

    .line 223
    .line 224
    if-eqz v1, :cond_18

    .line 225
    .line 226
    invoke-static {v1}, Lcom/anagh/openliquid/internal/DragLayer;->invalidateLiquidGlassSubtree(Landroid/view/View;)V

    .line 227
    .line 228
    .line 229
    goto :goto_d

    .line 230
    :cond_18
    if-eqz v4, :cond_19

    .line 231
    .line 232
    if-eqz v12, :cond_19

    .line 233
    .line 234
    iget-object v1, v0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropTarget:Landroid/view/View;

    .line 235
    .line 236
    instance-of v2, v1, Lt3/e;

    .line 237
    .line 238
    if-eqz v2, :cond_19

    .line 239
    .line 240
    invoke-static {v1}, Lcom/anagh/openliquid/internal/DragLayer;->invalidateLiquidGlassSubtree(Landroid/view/View;)V

    .line 241
    .line 242
    .line 243
    :cond_19
    :goto_d
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 244
    .line 245
    if-lt v1, v5, :cond_1e

    .line 246
    .line 247
    iget-object v1, v0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 248
    .line 249
    if-eqz v1, :cond_1e

    .line 250
    .line 251
    iget-boolean v2, v0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 252
    .line 253
    if-nez v2, :cond_1a

    .line 254
    .line 255
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/i0;->a()V

    .line 256
    .line 257
    .line 258
    goto :goto_e

    .line 259
    :cond_1a
    iget-object v2, v0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayUnderlyingFolder:Landroid/view/View;

    .line 260
    .line 261
    if-nez v2, :cond_1b

    .line 262
    .line 263
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/i0;->b()V

    .line 264
    .line 265
    .line 266
    :cond_1b
    if-nez v4, :cond_1c

    .line 267
    .line 268
    iget-object v1, v0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 269
    .line 270
    iput-boolean v8, v1, Lcom/anagh/openliquid/internal/i0;->D:Z

    .line 271
    .line 272
    :cond_1c
    iget-object v1, v0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayUnderlyingFolder:Landroid/view/View;

    .line 273
    .line 274
    if-eqz v1, :cond_1d

    .line 275
    .line 276
    iget-object v1, v0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 277
    .line 278
    iput-boolean v8, v1, Lcom/anagh/openliquid/internal/i0;->M:Z

    .line 279
    .line 280
    iget v2, v0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayFolderBlurProgress:F

    .line 281
    .line 282
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/i0;->h(F)Z

    .line 283
    .line 284
    .line 285
    :cond_1d
    iget-object v1, v0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 286
    .line 287
    iget v2, v0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderScreenBlurProgress:F

    .line 288
    .line 289
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/i0;->i(F)Z

    .line 290
    .line 291
    .line 292
    :goto_e
    if-eqz v15, :cond_1e

    .line 293
    .line 294
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 295
    .line 296
    .line 297
    :cond_1e
    return-void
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
.end method

.method public setOverlayFolderBlurProgress(F)V
    .locals 2

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    invoke-static {v0, p1}, Ljava/lang/Math;->min(FF)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayFolderBlurProgress:F

    .line 13
    .line 14
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 15
    .line 16
    const/16 v1, 0x1f

    .line 17
    .line 18
    if-lt v0, v1, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/i0;->h(F)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 31
    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    iget-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayUnderlyingFolder:Landroid/view/View;

    .line 35
    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 39
    .line 40
    .line 41
    :cond_0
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

.method public setTouchCompleteListener(Lcom/anagh/openliquid/internal/k0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mTouchCompleteListener:Lcom/anagh/openliquid/internal/k0;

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

.method public setup(Lcom/anagh/openliquid/internal/Launcher;Lcom/anagh/openliquid/internal/d0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mLauncher:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mDragController:Lcom/anagh/openliquid/internal/d0;

    .line 4
    .line 5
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

.method public showOverlayView(Landroid/view/View;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    invoke-direct {v0, v1, v1}, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;-><init>(II)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayView:Landroid/view/View;

    .line 8
    .line 9
    invoke-virtual {p0, p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mOverlayView:Landroid/view/View;

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/view/View;->bringToFront()V

    .line 15
    .line 16
    .line 17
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

.method public showPageHints()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mShowPageHints:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/DragLayer;->mLauncher:Lcom/anagh/openliquid/internal/Launcher;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->getFirstNormalPageIndex()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object v1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mScrollChildPosition:Landroid/graphics/Rect;

    .line 21
    .line 22
    invoke-virtual {p0, v0, v1}, Lcom/anagh/openliquid/internal/DragLayer;->getDescendantRectRelativeToSelf(Landroid/view/View;Landroid/graphics/Rect;)F

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 26
    .line 27
    .line 28
    return-void
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public startOverlayShaderWarmup(Z)V
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    if-lt v0, v1, :cond_6

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_6

    .line 12
    .line 13
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropCaptureEnabled:Z

    .line 14
    .line 15
    if-nez v2, :cond_6

    .line 16
    .line 17
    iget-object v2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mFolderBackdropHolder:Lcom/anagh/openliquid/internal/i0;

    .line 18
    .line 19
    if-eqz v2, :cond_6

    .line 20
    .line 21
    iget v2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mRealWarmupStep:I

    .line 22
    .line 23
    if-ltz v2, :cond_0

    .line 24
    .line 25
    goto :goto_3

    .line 26
    :cond_0
    const/4 v2, 0x1

    .line 27
    const/4 v3, 0x0

    .line 28
    if-lt v0, v1, :cond_1

    .line 29
    .line 30
    sget-object v1, Lm3/l;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 31
    .line 32
    invoke-virtual {v1, v3, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    const/4 v1, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    sget-object v1, Lm3/l;->a:Ljava/util/concurrent/ExecutorService;

    .line 41
    .line 42
    :cond_2
    const/4 v1, 0x0

    .line 43
    :goto_0
    if-eqz p1, :cond_3

    .line 44
    .line 45
    const/16 p1, 0x21

    .line 46
    .line 47
    if-lt v0, p1, :cond_3

    .line 48
    .line 49
    sget-object p1, Lm3/l;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 50
    .line 51
    invoke-virtual {p1, v3, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_3

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    const/4 v2, 0x0

    .line 59
    :goto_1
    if-nez v1, :cond_4

    .line 60
    .line 61
    if-nez v2, :cond_4

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_4
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/DragLayer;->mRealWarmupBlur:Z

    .line 65
    .line 66
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/DragLayer;->mRealWarmupLiveGlass:Z

    .line 67
    .line 68
    if-eqz v1, :cond_5

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_5
    const/4 v3, 0x2

    .line 72
    :goto_2
    iput v3, p0, Lcom/anagh/openliquid/internal/DragLayer;->mRealWarmupStep:I

    .line 73
    .line 74
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 75
    .line 76
    .line 77
    :cond_6
    :goto_3
    return-void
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
