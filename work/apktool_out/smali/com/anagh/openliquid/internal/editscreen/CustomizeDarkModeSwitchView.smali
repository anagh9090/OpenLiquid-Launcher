.class public Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;
.super Landroid/view/View;
.source "SourceFile"


# static fields
.field public static final I:Landroid/view/animation/PathInterpolator;


# instance fields
.field public A:I

.field public B:I

.field public C:Landroid/animation/ValueAnimator;

.field public D:Ln3/b;

.field public E:F

.field public F:F

.field public G:F

.field public H:Z

.field public final k:Landroid/graphics/Paint;

.field public final l:Landroid/graphics/Paint;

.field public final m:Landroid/graphics/Paint;

.field public final n:Landroid/graphics/Paint;

.field public final o:Landroid/graphics/Paint;

.field public final p:Landroid/graphics/Paint$FontMetrics;

.field public final q:Landroid/graphics/Path;

.field public final r:Landroid/graphics/Path;

.field public final s:I

.field public final t:F

.field public final u:I

.field public final v:Ljava/lang/String;

.field public final w:Ljava/lang/String;

.field public x:Z

.field public y:F

.field public z:F


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Landroid/view/animation/PathInterpolator;

    .line 2
    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    .line 5
    const v2, 0x3eb851ec    # 0.36f

    .line 6
    .line 7
    .line 8
    const v3, 0x3e6147ae    # 0.22f

    .line 9
    .line 10
    .line 11
    invoke-direct {v0, v3, v1, v2, v1}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->I:Landroid/view/animation/PathInterpolator;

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
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 11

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
    const/4 v1, 0x1

    .line 8
    invoke-direct {p2, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->k:Landroid/graphics/Paint;

    .line 12
    .line 13
    new-instance v2, Landroid/graphics/Paint;

    .line 14
    .line 15
    invoke-direct {v2, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object v2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->l:Landroid/graphics/Paint;

    .line 19
    .line 20
    new-instance v3, Landroid/graphics/Paint;

    .line 21
    .line 22
    invoke-direct {v3, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 23
    .line 24
    .line 25
    iput-object v3, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->m:Landroid/graphics/Paint;

    .line 26
    .line 27
    new-instance v4, Landroid/graphics/Paint;

    .line 28
    .line 29
    invoke-direct {v4, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 30
    .line 31
    .line 32
    iput-object v4, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->n:Landroid/graphics/Paint;

    .line 33
    .line 34
    new-instance v5, Landroid/graphics/Paint;

    .line 35
    .line 36
    const/16 v6, 0x81

    .line 37
    .line 38
    invoke-direct {v5, v6}, Landroid/graphics/Paint;-><init>(I)V

    .line 39
    .line 40
    .line 41
    iput-object v5, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->o:Landroid/graphics/Paint;

    .line 42
    .line 43
    new-instance v6, Landroid/graphics/Paint$FontMetrics;

    .line 44
    .line 45
    invoke-direct {v6}, Landroid/graphics/Paint$FontMetrics;-><init>()V

    .line 46
    .line 47
    .line 48
    iput-object v6, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->p:Landroid/graphics/Paint$FontMetrics;

    .line 49
    .line 50
    new-instance v7, Landroid/graphics/Path;

    .line 51
    .line 52
    invoke-direct {v7}, Landroid/graphics/Path;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-object v7, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->q:Landroid/graphics/Path;

    .line 56
    .line 57
    new-instance v7, Landroid/graphics/Path;

    .line 58
    .line 59
    invoke-direct {v7}, Landroid/graphics/Path;-><init>()V

    .line 60
    .line 61
    .line 62
    iput-object v7, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->r:Landroid/graphics/Path;

    .line 63
    .line 64
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->x:Z

    .line 65
    .line 66
    const/4 v7, 0x0

    .line 67
    iput v7, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->y:F

    .line 68
    .line 69
    iput v7, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->z:F

    .line 70
    .line 71
    const/4 v7, -0x1

    .line 72
    iput v7, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->A:I

    .line 73
    .line 74
    const v7, -0x37000001

    .line 75
    .line 76
    .line 77
    iput v7, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->B:I

    .line 78
    .line 79
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->H:Z

    .line 80
    .line 81
    invoke-virtual {p0, v1}, Landroid/view/View;->setClickable(Z)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    invoke-virtual {v7}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 92
    .line 93
    .line 94
    move-result-object v7

    .line 95
    iget v7, v7, Landroid/util/DisplayMetrics;->density:F

    .line 96
    .line 97
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 98
    .line 99
    .line 100
    move-result-object v8

    .line 101
    const v9, 0x7f0700af

    .line 102
    .line 103
    .line 104
    invoke-virtual {v8, v9}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 105
    .line 106
    .line 107
    move-result v8

    .line 108
    iput v8, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->s:I

    .line 109
    .line 110
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 111
    .line 112
    .line 113
    move-result-object v8

    .line 114
    const v9, 0x7f0700b2

    .line 115
    .line 116
    .line 117
    invoke-virtual {v8, v9}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 118
    .line 119
    .line 120
    move-result v8

    .line 121
    int-to-float v8, v8

    .line 122
    iput v8, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->t:F

    .line 123
    .line 124
    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 125
    .line 126
    .line 127
    move-result-object v8

    .line 128
    invoke-virtual {v8}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    .line 129
    .line 130
    .line 131
    move-result v8

    .line 132
    iput v8, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->u:I

    .line 133
    .line 134
    const v8, 0x7f12008f

    .line 135
    .line 136
    .line 137
    invoke-virtual {p1, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v8

    .line 141
    iput-object v8, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->v:Ljava/lang/String;

    .line 142
    .line 143
    const v8, 0x7f120090

    .line 144
    .line 145
    .line 146
    invoke-virtual {p1, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v8

    .line 150
    iput-object v8, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->w:Ljava/lang/String;

    .line 151
    .line 152
    sget-object v8, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 153
    .line 154
    invoke-virtual {p2, v8}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 155
    .line 156
    .line 157
    sget-object p2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 158
    .line 159
    invoke-virtual {v2, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 160
    .line 161
    .line 162
    const/high16 v9, 0x3f400000    # 0.75f

    .line 163
    .line 164
    mul-float v7, v7, v9

    .line 165
    .line 166
    const/high16 v9, 0x3f800000    # 1.0f

    .line 167
    .line 168
    invoke-static {v9, v7}, Ljava/lang/Math;->max(FF)F

    .line 169
    .line 170
    .line 171
    move-result v10

    .line 172
    invoke-virtual {v2, v10}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v3, v8}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v4, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 179
    .line 180
    .line 181
    invoke-static {v9, v7}, Ljava/lang/Math;->max(FF)F

    .line 182
    .line 183
    .line 184
    move-result p2

    .line 185
    invoke-virtual {v4, p2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 186
    .line 187
    .line 188
    sget-object p2, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 189
    .line 190
    invoke-virtual {v5, p2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 194
    .line 195
    .line 196
    move-result-object p2

    .line 197
    const v2, 0x7f0700b1

    .line 198
    .line 199
    .line 200
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 201
    .line 202
    .line 203
    move-result p2

    .line 204
    invoke-virtual {v5, p2}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 205
    .line 206
    .line 207
    const-string p2, "fonts/TextMedium.otf"

    .line 208
    .line 209
    invoke-static {p1, p2}, Lw3/m0;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/Typeface;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    invoke-virtual {v5, p1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 214
    .line 215
    .line 216
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->getFontMetrics(Landroid/graphics/Paint$FontMetrics;)F

    .line 217
    .line 218
    .line 219
    invoke-virtual {p0, v1, v0}, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->b(ZZ)V

    .line 220
    .line 221
    .line 222
    return-void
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

.method public static c(IFI)I
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v0, p1, v0

    .line 3
    .line 4
    if-gtz v0, :cond_0

    .line 5
    .line 6
    return p0

    .line 7
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 8
    .line 9
    cmpl-float v1, p1, v0

    .line 10
    .line 11
    if-ltz v1, :cond_1

    .line 12
    .line 13
    return p2

    .line 14
    :cond_1
    sub-float/2addr v0, p1

    .line 15
    ushr-int/lit8 v1, p0, 0x18

    .line 16
    .line 17
    and-int/lit16 v1, v1, 0xff

    .line 18
    .line 19
    int-to-float v1, v1

    .line 20
    mul-float v1, v1, v0

    .line 21
    .line 22
    ushr-int/lit8 v2, p2, 0x18

    .line 23
    .line 24
    and-int/lit16 v2, v2, 0xff

    .line 25
    .line 26
    int-to-float v2, v2

    .line 27
    mul-float v2, v2, p1

    .line 28
    .line 29
    add-float/2addr v2, v1

    .line 30
    const/high16 v1, 0x3f000000    # 0.5f

    .line 31
    .line 32
    add-float/2addr v2, v1

    .line 33
    float-to-int v2, v2

    .line 34
    ushr-int/lit8 v3, p0, 0x10

    .line 35
    .line 36
    and-int/lit16 v3, v3, 0xff

    .line 37
    .line 38
    int-to-float v3, v3

    .line 39
    mul-float v3, v3, v0

    .line 40
    .line 41
    ushr-int/lit8 v4, p2, 0x10

    .line 42
    .line 43
    and-int/lit16 v4, v4, 0xff

    .line 44
    .line 45
    int-to-float v4, v4

    .line 46
    mul-float v4, v4, p1

    .line 47
    .line 48
    add-float/2addr v4, v3

    .line 49
    add-float/2addr v4, v1

    .line 50
    float-to-int v3, v4

    .line 51
    ushr-int/lit8 v4, p0, 0x8

    .line 52
    .line 53
    and-int/lit16 v4, v4, 0xff

    .line 54
    .line 55
    int-to-float v4, v4

    .line 56
    mul-float v4, v4, v0

    .line 57
    .line 58
    ushr-int/lit8 v5, p2, 0x8

    .line 59
    .line 60
    and-int/lit16 v5, v5, 0xff

    .line 61
    .line 62
    int-to-float v5, v5

    .line 63
    mul-float v5, v5, p1

    .line 64
    .line 65
    add-float/2addr v5, v4

    .line 66
    add-float/2addr v5, v1

    .line 67
    float-to-int v4, v5

    .line 68
    and-int/lit16 p0, p0, 0xff

    .line 69
    .line 70
    int-to-float p0, p0

    .line 71
    mul-float p0, p0, v0

    .line 72
    .line 73
    and-int/lit16 p2, p2, 0xff

    .line 74
    .line 75
    int-to-float p2, p2

    .line 76
    mul-float p2, p2, p1

    .line 77
    .line 78
    add-float/2addr p2, p0

    .line 79
    add-float/2addr p2, v1

    .line 80
    float-to-int p0, p2

    .line 81
    shl-int/lit8 p1, v2, 0x18

    .line 82
    .line 83
    shl-int/lit8 p2, v3, 0x10

    .line 84
    .line 85
    or-int/2addr p1, p2

    .line 86
    shl-int/lit8 p2, v4, 0x8

    .line 87
    .line 88
    or-int/2addr p1, p2

    .line 89
    or-int/2addr p0, p1

    .line 90
    return p0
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


# virtual methods
.method public final a(F)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->C:Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->C:Landroid/animation/ValueAnimator;

    .line 10
    .line 11
    :cond_0
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->y:F

    .line 12
    .line 13
    sub-float/2addr v0, p1

    .line 14
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const v1, 0x3a83126f    # 0.001f

    .line 19
    .line 20
    .line 21
    cmpg-float v0, v0, v1

    .line 22
    .line 23
    if-gez v0, :cond_1

    .line 24
    .line 25
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->y:F

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->y:F

    .line 32
    .line 33
    const/4 v1, 0x2

    .line 34
    new-array v1, v1, [F

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    aput v0, v1, v2

    .line 38
    .line 39
    const/4 v0, 0x1

    .line 40
    aput p1, v1, v0

    .line 41
    .line 42
    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const-wide/16 v0, 0xf0

    .line 47
    .line 48
    invoke-virtual {p1, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 49
    .line 50
    .line 51
    sget-object v0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->I:Landroid/view/animation/PathInterpolator;

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 54
    .line 55
    .line 56
    new-instance v0, LD3/k;

    .line 57
    .line 58
    const/16 v1, 0x8

    .line 59
    .line 60
    invoke-direct {v0, v1, p0}, LD3/k;-><init>(ILjava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 64
    .line 65
    .line 66
    iput-object p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->C:Landroid/animation/ValueAnimator;

    .line 67
    .line 68
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 69
    .line 70
    .line 71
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
.end method

.method public final b(ZZ)V
    .locals 5

    .line 1
    const/4 v0, -0x1

    .line 2
    iget-object v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->n:Landroid/graphics/Paint;

    .line 3
    .line 4
    iget-object v2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->m:Landroid/graphics/Paint;

    .line 5
    .line 6
    iget-object v3, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->l:Landroid/graphics/Paint;

    .line 7
    .line 8
    iget-object v4, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->k:Landroid/graphics/Paint;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    const/high16 p1, 0x36000000

    .line 13
    .line 14
    invoke-virtual {v4, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 15
    .line 16
    .line 17
    const p1, 0x28ffffff

    .line 18
    .line 19
    .line 20
    invoke-virtual {v3, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 21
    .line 22
    .line 23
    const p1, 0x4dffffff    # 5.3687088E8f

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 27
    .line 28
    .line 29
    const p1, 0x52ffffff

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 33
    .line 34
    .line 35
    iput v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->A:I

    .line 36
    .line 37
    const p1, -0x33000001    # -1.3421772E8f

    .line 38
    .line 39
    .line 40
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->B:I

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    if-eqz p2, :cond_1

    .line 44
    .line 45
    const p1, -0xd3d3d2

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 49
    .line 50
    .line 51
    const p1, 0x1effffff

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 55
    .line 56
    .line 57
    const p1, -0xb7b7b6

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 61
    .line 62
    .line 63
    const p1, 0x2affffff

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 67
    .line 68
    .line 69
    iput v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->A:I

    .line 70
    .line 71
    const p1, -0x4c14140b

    .line 72
    .line 73
    .line 74
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->B:I

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    const/high16 p1, 0x18000000

    .line 78
    .line 79
    invoke-virtual {v4, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 80
    .line 81
    .line 82
    const/high16 p1, 0x12000000

    .line 83
    .line 84
    invoke-virtual {v3, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 88
    .line 89
    .line 90
    const/high16 p1, 0x14000000

    .line 91
    .line 92
    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 93
    .line 94
    .line 95
    const p1, -0xe3e3e2

    .line 96
    .line 97
    .line 98
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->A:I

    .line 99
    .line 100
    const p1, -0x66e3e3e2

    .line 101
    .line 102
    .line 103
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->B:I

    .line 104
    .line 105
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 106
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

.method public final d(ZZ)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->x:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->x:Z

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    const/high16 v1, 0x3f800000    # 1.0f

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    const/4 v1, 0x0

    .line 16
    :goto_1
    if-eqz p2, :cond_2

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    if-eqz p2, :cond_2

    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    if-lez p2, :cond_2

    .line 29
    .line 30
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->a(F)V

    .line 31
    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_2
    iget-object p2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->C:Landroid/animation/ValueAnimator;

    .line 35
    .line 36
    if-eqz p2, :cond_3

    .line 37
    .line 38
    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->cancel()V

    .line 39
    .line 40
    .line 41
    const/4 p2, 0x0

    .line 42
    iput-object p2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->C:Landroid/animation/ValueAnimator;

    .line 43
    .line 44
    :cond_3
    iput v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->y:F

    .line 45
    .line 46
    if-nez v0, :cond_4

    .line 47
    .line 48
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    if-eqz p2, :cond_5

    .line 53
    .line 54
    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 55
    .line 56
    .line 57
    :cond_5
    :goto_2
    if-eqz p1, :cond_6

    .line 58
    .line 59
    iget-object p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->w:Ljava/lang/String;

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_6
    iget-object p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->v:Ljava/lang/String;

    .line 63
    .line 64
    :goto_3
    invoke-virtual {p0, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 65
    .line 66
    .line 67
    return-void
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->C:Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->C:Landroid/animation/ValueAnimator;

    .line 10
    .line 11
    :cond_0
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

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
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-lez v0, :cond_1

    .line 10
    .line 11
    if-gtz v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->q:Landroid/graphics/Path;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->k:Landroid/graphics/Paint;

    .line 17
    .line 18
    invoke-virtual {p1, v0, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->l:Landroid/graphics/Paint;

    .line 22
    .line 23
    invoke-virtual {p1, v0, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 24
    .line 25
    .line 26
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->z:F

    .line 27
    .line 28
    iget v2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->y:F

    .line 29
    .line 30
    mul-float v0, v0, v2

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    const/4 v3, 0x0

    .line 37
    invoke-virtual {p1, v0, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->r:Landroid/graphics/Path;

    .line 41
    .line 42
    iget-object v3, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->m:Landroid/graphics/Paint;

    .line 43
    .line 44
    invoke-virtual {p1, v0, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 45
    .line 46
    .line 47
    iget-object v3, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->n:Landroid/graphics/Paint;

    .line 48
    .line 49
    invoke-virtual {p1, v0, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v2}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 53
    .line 54
    .line 55
    int-to-float v0, v1

    .line 56
    const/high16 v1, 0x3f000000    # 0.5f

    .line 57
    .line 58
    mul-float v0, v0, v1

    .line 59
    .line 60
    iget-object v2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->p:Landroid/graphics/Paint$FontMetrics;

    .line 61
    .line 62
    iget v3, v2, Landroid/graphics/Paint$FontMetrics;->ascent:F

    .line 63
    .line 64
    iget v2, v2, Landroid/graphics/Paint$FontMetrics;->descent:F

    .line 65
    .line 66
    add-float/2addr v3, v2

    .line 67
    mul-float v3, v3, v1

    .line 68
    .line 69
    sub-float/2addr v0, v3

    .line 70
    iget v2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->z:F

    .line 71
    .line 72
    mul-float v1, v1, v2

    .line 73
    .line 74
    iget v3, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->t:F

    .line 75
    .line 76
    add-float/2addr v1, v3

    .line 77
    const/high16 v4, 0x3fc00000    # 1.5f

    .line 78
    .line 79
    mul-float v2, v2, v4

    .line 80
    .line 81
    add-float/2addr v2, v3

    .line 82
    iget-object v3, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->o:Landroid/graphics/Paint;

    .line 83
    .line 84
    iget v4, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->A:I

    .line 85
    .line 86
    iget v5, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->B:I

    .line 87
    .line 88
    iget v6, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->y:F

    .line 89
    .line 90
    invoke-static {v4, v6, v5}, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->c(IFI)I

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 95
    .line 96
    .line 97
    iget-object v4, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->v:Ljava/lang/String;

    .line 98
    .line 99
    invoke-virtual {p1, v4, v1, v0, v3}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 100
    .line 101
    .line 102
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->B:I

    .line 103
    .line 104
    iget v4, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->A:I

    .line 105
    .line 106
    iget v5, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->y:F

    .line 107
    .line 108
    invoke-static {v1, v5, v4}, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->c(IFI)I

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    invoke-virtual {v3, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 113
    .line 114
    .line 115
    iget-object v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->w:Ljava/lang/String;

    .line 116
    .line 117
    invoke-virtual {p1, v1, v2, v0, v3}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 118
    .line 119
    .line 120
    :cond_1
    :goto_0
    return-void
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
.end method

.method public final onMeasure(II)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->s:I

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    add-int/2addr v1, v0

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    add-int/2addr v0, v1

    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumWidth()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-static {v1, p1}, Landroid/view/View;->resolveSize(II)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    invoke-static {v0, p2}, Landroid/view/View;->resolveSize(II)I

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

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

.method public final onSizeChanged(IIII)V
    .locals 9

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->r:Landroid/graphics/Path;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->q:Landroid/graphics/Path;

    .line 7
    .line 8
    const/4 p3, 0x0

    .line 9
    if-lez p1, :cond_1

    .line 10
    .line 11
    if-gtz p2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object p4, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->l:Landroid/graphics/Paint;

    .line 15
    .line 16
    invoke-virtual {p4}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 17
    .line 18
    .line 19
    move-result p4

    .line 20
    const/high16 v8, 0x3f000000    # 0.5f

    .line 21
    .line 22
    mul-float v2, p4, v8

    .line 23
    .line 24
    int-to-float p2, p2

    .line 25
    mul-float v6, p2, v8

    .line 26
    .line 27
    int-to-float p1, p1

    .line 28
    sub-float v4, p1, v2

    .line 29
    .line 30
    sub-float v5, p2, v2

    .line 31
    .line 32
    move v3, v2

    .line 33
    move v7, v6

    .line 34
    invoke-static/range {v1 .. v7}, Lm3/w;->b(Landroid/graphics/Path;FFFFFF)V

    .line 35
    .line 36
    .line 37
    const/high16 p4, 0x40000000    # 2.0f

    .line 38
    .line 39
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->t:F

    .line 40
    .line 41
    mul-float p4, p4, v1

    .line 42
    .line 43
    sub-float/2addr p1, p4

    .line 44
    invoke-static {p3, p1}, Ljava/lang/Math;->max(FF)F

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    mul-float p1, p1, v8

    .line 49
    .line 50
    sub-float/2addr p2, p4

    .line 51
    invoke-static {p3, p2}, Ljava/lang/Math;->max(FF)F

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    const p4, 0x3f59999a    # 0.85f

    .line 56
    .line 57
    .line 58
    mul-float v1, v1, p4

    .line 59
    .line 60
    sub-float/2addr v6, v1

    .line 61
    invoke-static {p3, v6}, Ljava/lang/Math;->max(FF)F

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->z:F

    .line 66
    .line 67
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->t:F

    .line 68
    .line 69
    add-float v3, v1, p1

    .line 70
    .line 71
    add-float v4, v1, p2

    .line 72
    .line 73
    move v2, v1

    .line 74
    move v6, v5

    .line 75
    invoke-static/range {v0 .. v6}, Lm3/w;->b(Landroid/graphics/Path;FFFFFF)V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_1
    :goto_0
    invoke-virtual {v1}, Landroid/graphics/Path;->reset()V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 83
    .line 84
    .line 85
    iput p3, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->z:F

    .line 86
    .line 87
    return-void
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
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_f

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_f

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getAlpha()F

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const v2, 0x3d4ccccd    # 0.05f

    .line 19
    .line 20
    .line 21
    cmpg-float v0, v0, v2

    .line 22
    .line 23
    if-gez v0, :cond_0

    .line 24
    .line 25
    goto/16 :goto_4

    .line 26
    .line 27
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v0, :cond_d

    .line 33
    .line 34
    if-eq v0, v2, :cond_5

    .line 35
    .line 36
    const/4 v3, 0x2

    .line 37
    const/high16 v4, 0x3f800000    # 1.0f

    .line 38
    .line 39
    const/4 v5, 0x0

    .line 40
    if-eq v0, v3, :cond_3

    .line 41
    .line 42
    const/4 v3, 0x3

    .line 43
    if-eq v0, v3, :cond_1

    .line 44
    .line 45
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    return p1

    .line 50
    :cond_1
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->H:Z

    .line 51
    .line 52
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->x:Z

    .line 53
    .line 54
    if-eqz p1, :cond_2

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    const/4 v4, 0x0

    .line 58
    :goto_0
    invoke-virtual {p0, v4}, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->a(F)V

    .line 59
    .line 60
    .line 61
    return v2

    .line 62
    :cond_3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->E:F

    .line 67
    .line 68
    sub-float/2addr v0, v1

    .line 69
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->F:F

    .line 74
    .line 75
    sub-float/2addr p1, v1

    .line 76
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->H:Z

    .line 77
    .line 78
    if-nez v1, :cond_4

    .line 79
    .line 80
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    iget v3, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->u:I

    .line 85
    .line 86
    int-to-float v3, v3

    .line 87
    cmpl-float v1, v1, v3

    .line 88
    .line 89
    if-lez v1, :cond_4

    .line 90
    .line 91
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    cmpl-float p1, v1, p1

    .line 100
    .line 101
    if-ltz p1, :cond_4

    .line 102
    .line 103
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->H:Z

    .line 104
    .line 105
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    if-eqz p1, :cond_4

    .line 110
    .line 111
    invoke-interface {p1, v2}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 112
    .line 113
    .line 114
    :cond_4
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->H:Z

    .line 115
    .line 116
    if-eqz p1, :cond_e

    .line 117
    .line 118
    iget p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->z:F

    .line 119
    .line 120
    cmpl-float v1, p1, v5

    .line 121
    .line 122
    if-lez v1, :cond_e

    .line 123
    .line 124
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->G:F

    .line 125
    .line 126
    div-float/2addr v0, p1

    .line 127
    add-float/2addr v0, v1

    .line 128
    invoke-static {v4, v0}, Ljava/lang/Math;->min(FF)F

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    invoke-static {v5, p1}, Ljava/lang/Math;->max(FF)F

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->y:F

    .line 137
    .line 138
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 139
    .line 140
    .line 141
    return v2

    .line 142
    :cond_5
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->H:Z

    .line 143
    .line 144
    const/high16 v3, 0x3f000000    # 0.5f

    .line 145
    .line 146
    if-eqz v0, :cond_7

    .line 147
    .line 148
    iget p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->y:F

    .line 149
    .line 150
    cmpl-float p1, p1, v3

    .line 151
    .line 152
    if-ltz p1, :cond_6

    .line 153
    .line 154
    const/4 p1, 0x1

    .line 155
    goto :goto_2

    .line 156
    :cond_6
    const/4 p1, 0x0

    .line 157
    goto :goto_2

    .line 158
    :cond_7
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 159
    .line 160
    .line 161
    move-result p1

    .line 162
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    int-to-float v0, v0

    .line 167
    mul-float v0, v0, v3

    .line 168
    .line 169
    cmpl-float p1, p1, v0

    .line 170
    .line 171
    if-ltz p1, :cond_8

    .line 172
    .line 173
    const/4 p1, 0x1

    .line 174
    goto :goto_1

    .line 175
    :cond_8
    const/4 p1, 0x0

    .line 176
    :goto_1
    invoke-super {p0}, Landroid/view/View;->performClick()Z

    .line 177
    .line 178
    .line 179
    :goto_2
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->H:Z

    .line 180
    .line 181
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->x:Z

    .line 182
    .line 183
    if-eq v0, p1, :cond_9

    .line 184
    .line 185
    const/4 v1, 0x1

    .line 186
    :cond_9
    invoke-virtual {p0, p1, v2}, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->d(ZZ)V

    .line 187
    .line 188
    .line 189
    if-eqz v1, :cond_e

    .line 190
    .line 191
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->D:Ln3/b;

    .line 192
    .line 193
    if-eqz v0, :cond_e

    .line 194
    .line 195
    check-cast v0, Ln3/m;

    .line 196
    .line 197
    iget-object v0, v0, Ln3/m;->k:Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;

    .line 198
    .line 199
    iput-boolean p1, v0, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->v0:Z

    .line 200
    .line 201
    iget-object v1, v0, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->V:Lcom/anagh/openliquid/internal/Launcher;

    .line 202
    .line 203
    invoke-static {v1, p1}, Lw3/M;->R(Landroid/content/Context;Z)V

    .line 204
    .line 205
    .line 206
    iget p1, v0, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->u0:I

    .line 207
    .line 208
    if-eqz p1, :cond_a

    .line 209
    .line 210
    goto :goto_3

    .line 211
    :cond_a
    invoke-static {}, Lw3/M;->T()Z

    .line 212
    .line 213
    .line 214
    move-result p1

    .line 215
    if-eqz v1, :cond_c

    .line 216
    .line 217
    iget-boolean v3, v1, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 218
    .line 219
    if-eq v3, p1, :cond_b

    .line 220
    .line 221
    iput-boolean p1, v0, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->z0:Z

    .line 222
    .line 223
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->w(Z)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v1, p1, v2}, Lcom/anagh/openliquid/internal/Launcher;->applyDarkModeSmooth(ZZ)V

    .line 227
    .line 228
    .line 229
    :cond_b
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->applyIconStyleToVisibleScreen()V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->applyIconStyleToAllSurfacesSmooth()V

    .line 233
    .line 234
    .line 235
    :cond_c
    iget-object p1, v0, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->F0:Lm3/k;

    .line 236
    .line 237
    if-eqz p1, :cond_e

    .line 238
    .line 239
    iget-object p1, v0, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->b0:Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;

    .line 240
    .line 241
    if-eqz p1, :cond_e

    .line 242
    .line 243
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 244
    .line 245
    .line 246
    move-result p1

    .line 247
    if-eqz p1, :cond_e

    .line 248
    .line 249
    iget-object p1, v0, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->F0:Lm3/k;

    .line 250
    .line 251
    invoke-virtual {p1}, Lm3/k;->c()V

    .line 252
    .line 253
    .line 254
    return v2

    .line 255
    :cond_d
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 256
    .line 257
    .line 258
    move-result v0

    .line 259
    iput v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->E:F

    .line 260
    .line 261
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 262
    .line 263
    .line 264
    move-result p1

    .line 265
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->F:F

    .line 266
    .line 267
    iget p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->y:F

    .line 268
    .line 269
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->G:F

    .line 270
    .line 271
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->H:Z

    .line 272
    .line 273
    iget-object p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->C:Landroid/animation/ValueAnimator;

    .line 274
    .line 275
    if-eqz p1, :cond_e

    .line 276
    .line 277
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->cancel()V

    .line 278
    .line 279
    .line 280
    const/4 p1, 0x0

    .line 281
    iput-object p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->C:Landroid/animation/ValueAnimator;

    .line 282
    .line 283
    :cond_e
    :goto_3
    return v2

    .line 284
    :cond_f
    :goto_4
    return v1
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
.end method

.method public setOnModeChangedListener(Ln3/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->D:Ln3/b;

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
