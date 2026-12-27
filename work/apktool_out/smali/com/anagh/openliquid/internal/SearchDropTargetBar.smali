.class public Lcom/anagh/openliquid/internal/SearchDropTargetBar;
.super Landroid/widget/FrameLayout;
.source "SourceFile"

# interfaces
.implements Lcom/anagh/openliquid/internal/c0;


# static fields
.field public static final t:Landroid/view/animation/DecelerateInterpolator;

.field public static final u:Landroid/view/animation/DecelerateInterpolator;

.field public static final v:Landroid/view/animation/AccelerateInterpolator;

.field public static final w:I


# instance fields
.field public k:Landroid/animation/AnimatorSet;

.field public l:I

.field public m:Landroid/view/View;

.field public n:Landroid/view/View;

.field public o:Z

.field public p:Z

.field public q:Lcom/anagh/openliquid/internal/ButtonDropTarget;

.field public r:Lcom/anagh/openliquid/internal/ButtonDropTarget;

.field public s:Lcom/anagh/openliquid/internal/ButtonDropTarget;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 2
    .line 3
    const v1, 0x3f19999a    # 0.6f

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, v1}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->t:Landroid/view/animation/DecelerateInterpolator;

    .line 10
    .line 11
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 12
    .line 13
    const/high16 v1, 0x3fc00000    # 1.5f

    .line 14
    .line 15
    invoke-direct {v0, v1}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    .line 16
    .line 17
    .line 18
    sput-object v0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->u:Landroid/view/animation/DecelerateInterpolator;

    .line 19
    .line 20
    new-instance v0, Landroid/view/animation/AccelerateInterpolator;

    .line 21
    .line 22
    invoke-direct {v0}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 23
    .line 24
    .line 25
    sput-object v0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->v:Landroid/view/animation/AccelerateInterpolator;

    .line 26
    .line 27
    const/16 v0, 0xaf

    .line 28
    .line 29
    sput v0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->w:I

    .line 30
    .line 31
    return-void
    .line 32
    .line 33
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    .line 4
    .line 5
    const/4 p1, 0x3

    .line 6
    iput p1, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->l:I

    .line 7
    .line 8
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->o:Z

    .line 9
    .line 10
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->p:Z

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


# virtual methods
.method public final C()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->o:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x3

    .line 6
    sget v1, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->w:I

    .line 7
    .line 8
    invoke-virtual {p0, v0, v1}, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->b(II)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->o:Z

    .line 14
    .line 15
    return-void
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

.method public final E(Lcom/anagh/openliquid/internal/m0;Ljava/lang/Object;)V
    .locals 0

    .line 1
    const/4 p1, 0x4

    .line 2
    sget p2, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->w:I

    .line 3
    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->b(II)V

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
.end method

.method public final a(Landroid/view/View;FLandroid/animation/TimeInterpolator;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getAlpha()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0, p2}, Ljava/lang/Float;->compare(FF)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Landroid/view/View;->ALPHA:Landroid/util/Property;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    new-array v1, v1, [F

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    aput p2, v1, v2

    .line 18
    .line 19
    invoke-static {p1, v0, v1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p2, p3}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 24
    .line 25
    .line 26
    new-instance p3, LB0/k;

    .line 27
    .line 28
    invoke-direct {p3, p0, p1}, LB0/k;-><init>(Lcom/anagh/openliquid/internal/SearchDropTargetBar;Landroid/view/View;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2, p3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->k:Landroid/animation/AnimatorSet;

    .line 35
    .line 36
    invoke-virtual {p1, p2}, Landroid/animation/AnimatorSet;->play(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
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

.method public final b(II)V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget v2, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->l:I

    .line 4
    .line 5
    if-eq v2, p1, :cond_9

    .line 6
    .line 7
    iput p1, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->l:I

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string v2, "accessibility"

    .line 14
    .line 15
    invoke-virtual {p1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Landroid/view/accessibility/AccessibilityManager;

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->p:Z

    .line 26
    .line 27
    iget-object p1, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->k:Landroid/animation/AnimatorSet;

    .line 28
    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/animation/AnimatorSet;->cancel()V

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->k:Landroid/animation/AnimatorSet;

    .line 35
    .line 36
    :cond_0
    iput-object v1, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->k:Landroid/animation/AnimatorSet;

    .line 37
    .line 38
    sget-object p1, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->v:Landroid/view/animation/AccelerateInterpolator;

    .line 39
    .line 40
    if-lez p2, :cond_1

    .line 41
    .line 42
    new-instance v2, Landroid/animation/AnimatorSet;

    .line 43
    .line 44
    invoke-direct {v2}, Landroid/animation/AnimatorSet;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object v2, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->k:Landroid/animation/AnimatorSet;

    .line 48
    .line 49
    int-to-long v3, p2

    .line 50
    invoke-virtual {v2, v3, v4}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 51
    .line 52
    .line 53
    iget-object v2, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->n:Landroid/view/View;

    .line 54
    .line 55
    iget v3, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->l:I

    .line 56
    .line 57
    invoke-static {v3}, Lcom/google/android/gms/internal/ads/Up;->b(I)F

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    invoke-virtual {p0, v2, v3, p1}, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->a(Landroid/view/View;FLandroid/animation/TimeInterpolator;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    iget-object v2, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->n:Landroid/view/View;

    .line 66
    .line 67
    iget v3, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->l:I

    .line 68
    .line 69
    invoke-static {v3}, Lcom/google/android/gms/internal/ads/Up;->b(I)F

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    invoke-virtual {v2, v3}, Landroid/view/View;->setAlpha(F)V

    .line 74
    .line 75
    .line 76
    iget-object v2, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->n:Landroid/view/View;

    .line 77
    .line 78
    iget-boolean v3, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->p:Z

    .line 79
    .line 80
    invoke-static {v2, v3}, Lcom/anagh/openliquid/internal/b;->a(Landroid/view/View;Z)V

    .line 81
    .line 82
    .line 83
    :goto_0
    iget-object v2, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->m:Landroid/view/View;

    .line 84
    .line 85
    if-eqz v2, :cond_8

    .line 86
    .line 87
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    check-cast v2, Lcom/anagh/openliquid/internal/Launcher;

    .line 92
    .line 93
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    iget v2, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->l:I

    .line 101
    .line 102
    const/4 v3, 0x0

    .line 103
    if-eq v2, v0, :cond_4

    .line 104
    .line 105
    const/4 v4, 0x2

    .line 106
    if-eq v2, v4, :cond_3

    .line 107
    .line 108
    const/4 v4, 0x3

    .line 109
    if-eq v2, v4, :cond_4

    .line 110
    .line 111
    const/4 v4, 0x4

    .line 112
    if-ne v2, v4, :cond_2

    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_2
    throw v1

    .line 116
    :cond_3
    const/high16 v3, -0x40800000    # -1.0f

    .line 117
    .line 118
    :cond_4
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    int-to-float v1, v1

    .line 123
    mul-float v3, v3, v1

    .line 124
    .line 125
    if-lez p2, :cond_7

    .line 126
    .line 127
    iget-object v1, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->m:Landroid/view/View;

    .line 128
    .line 129
    invoke-virtual {v1}, Landroid/view/View;->getTranslationY()F

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    iget-object v2, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->m:Landroid/view/View;

    .line 138
    .line 139
    iget v4, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->l:I

    .line 140
    .line 141
    invoke-static {v4}, Lcom/google/android/gms/internal/ads/Up;->c(I)F

    .line 142
    .line 143
    .line 144
    move-result v4

    .line 145
    if-nez v1, :cond_5

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_5
    if-gez v1, :cond_6

    .line 149
    .line 150
    sget-object p1, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->t:Landroid/view/animation/DecelerateInterpolator;

    .line 151
    .line 152
    goto :goto_2

    .line 153
    :cond_6
    sget-object p1, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->u:Landroid/view/animation/DecelerateInterpolator;

    .line 154
    .line 155
    :goto_2
    invoke-virtual {p0, v2, v4, p1}, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->a(Landroid/view/View;FLandroid/animation/TimeInterpolator;)V

    .line 156
    .line 157
    .line 158
    if-eqz v1, :cond_8

    .line 159
    .line 160
    iget-object p1, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->k:Landroid/animation/AnimatorSet;

    .line 161
    .line 162
    iget-object v1, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->m:Landroid/view/View;

    .line 163
    .line 164
    sget-object v2, Landroid/view/View;->TRANSLATION_Y:Landroid/util/Property;

    .line 165
    .line 166
    new-array v0, v0, [F

    .line 167
    .line 168
    const/4 v4, 0x0

    .line 169
    aput v3, v0, v4

    .line 170
    .line 171
    invoke-static {v1, v2, v0}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-virtual {p1, v0}, Landroid/animation/AnimatorSet;->play(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    .line 176
    .line 177
    .line 178
    goto :goto_3

    .line 179
    :cond_7
    iget-object p1, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->m:Landroid/view/View;

    .line 180
    .line 181
    invoke-virtual {p1, v3}, Landroid/view/View;->setTranslationY(F)V

    .line 182
    .line 183
    .line 184
    iget-object p1, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->m:Landroid/view/View;

    .line 185
    .line 186
    iget v0, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->l:I

    .line 187
    .line 188
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Up;->c(I)F

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 193
    .line 194
    .line 195
    iget-object p1, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->m:Landroid/view/View;

    .line 196
    .line 197
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->p:Z

    .line 198
    .line 199
    invoke-static {p1, v0}, Lcom/anagh/openliquid/internal/b;->a(Landroid/view/View;Z)V

    .line 200
    .line 201
    .line 202
    :cond_8
    :goto_3
    if-lez p2, :cond_9

    .line 203
    .line 204
    iget-object p1, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->k:Landroid/animation/AnimatorSet;

    .line 205
    .line 206
    invoke-virtual {p1}, Landroid/animation/AnimatorSet;->start()V

    .line 207
    .line 208
    .line 209
    :cond_9
    return-void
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

.method public getSearchBarBounds()Landroid/graphics/Rect;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->m:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    new-array v1, v1, [I

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Landroid/graphics/Rect;

    .line 12
    .line 13
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    aget v2, v1, v2

    .line 18
    .line 19
    iput v2, v0, Landroid/graphics/Rect;->left:I

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    aget v4, v1, v3

    .line 23
    .line 24
    iput v4, v0, Landroid/graphics/Rect;->top:I

    .line 25
    .line 26
    iget-object v4, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->m:Landroid/view/View;

    .line 27
    .line 28
    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    add-int/2addr v4, v2

    .line 33
    iput v4, v0, Landroid/graphics/Rect;->right:I

    .line 34
    .line 35
    aget v1, v1, v3

    .line 36
    .line 37
    iget-object v2, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->m:Landroid/view/View;

    .line 38
    .line 39
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    add-int/2addr v2, v1

    .line 44
    iput v2, v0, Landroid/graphics/Rect;->bottom:I

    .line 45
    .line 46
    return-object v0

    .line 47
    :cond_0
    const/4 v0, 0x0

    .line 48
    return-object v0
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

.method public final onFinishInflate()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/widget/FrameLayout;->onFinishInflate()V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0a01ae

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->n:Landroid/view/View;

    .line 12
    .line 13
    const v1, 0x7f0a0232

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/anagh/openliquid/internal/ButtonDropTarget;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->q:Lcom/anagh/openliquid/internal/ButtonDropTarget;

    .line 23
    .line 24
    iget-object v0, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->n:Landroid/view/View;

    .line 25
    .line 26
    const v1, 0x7f0a0161

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lcom/anagh/openliquid/internal/ButtonDropTarget;

    .line 34
    .line 35
    iput-object v0, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->r:Lcom/anagh/openliquid/internal/ButtonDropTarget;

    .line 36
    .line 37
    iget-object v0, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->n:Landroid/view/View;

    .line 38
    .line 39
    const v1, 0x7f0a048d

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Lcom/anagh/openliquid/internal/ButtonDropTarget;

    .line 47
    .line 48
    iput-object v0, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->s:Lcom/anagh/openliquid/internal/ButtonDropTarget;

    .line 49
    .line 50
    iget-object v0, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->q:Lcom/anagh/openliquid/internal/ButtonDropTarget;

    .line 51
    .line 52
    invoke-virtual {v0, p0}, Lcom/anagh/openliquid/internal/ButtonDropTarget;->setSearchDropTargetBar(Lcom/anagh/openliquid/internal/SearchDropTargetBar;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->r:Lcom/anagh/openliquid/internal/ButtonDropTarget;

    .line 56
    .line 57
    invoke-virtual {v0, p0}, Lcom/anagh/openliquid/internal/ButtonDropTarget;->setSearchDropTargetBar(Lcom/anagh/openliquid/internal/SearchDropTargetBar;)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->s:Lcom/anagh/openliquid/internal/ButtonDropTarget;

    .line 61
    .line 62
    invoke-virtual {v0, p0}, Lcom/anagh/openliquid/internal/ButtonDropTarget;->setSearchDropTargetBar(Lcom/anagh/openliquid/internal/SearchDropTargetBar;)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->n:Landroid/view/View;

    .line 66
    .line 67
    const/4 v1, 0x0

    .line 68
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->n:Landroid/view/View;

    .line 72
    .line 73
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->p:Z

    .line 74
    .line 75
    invoke-static {v0, v1}, Lcom/anagh/openliquid/internal/b;->a(Landroid/view/View;Z)V

    .line 76
    .line 77
    .line 78
    return-void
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

.method public setQsbSearchBar(Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->m:Landroid/view/View;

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
