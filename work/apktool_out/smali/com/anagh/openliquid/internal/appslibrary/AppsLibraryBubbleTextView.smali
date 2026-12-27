.class public Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;
.super Lcom/anagh/openliquid/internal/BubbleTextView;
.source "SourceFile"


# static fields
.field public static final M1:Landroid/util/LruCache;

.field public static final N1:Landroid/graphics/Paint;

.field public static final O1:Landroid/graphics/Rect;

.field public static P1:Landroid/graphics/Bitmap;

.field public static Q1:Landroid/graphics/Bitmap;

.field public static R1:I

.field public static S1:I


# instance fields
.field public final D1:Lcom/anagh/openliquid/internal/Launcher;

.field public E1:Lcom/anagh/openliquid/internal/appslibrary/h;

.field public F1:Ljava/util/ArrayList;

.field public G1:Ljava/lang/String;

.field public H1:Ljava/util/ArrayList;

.field public I1:Lm3/u;

.field public J1:I

.field public K1:I

.field public final L1:[I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Landroid/util/LruCache;

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->M1:Landroid/util/LruCache;

    .line 9
    .line 10
    new-instance v0, Landroid/graphics/Paint;

    .line 11
    .line 12
    const/4 v1, 0x3

    .line 13
    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->N1:Landroid/graphics/Paint;

    .line 17
    .line 18
    new-instance v0, Landroid/graphics/Rect;

    .line 19
    .line 20
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->O1:Landroid/graphics/Rect;

    .line 24
    .line 25
    return-void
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
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/anagh/openliquid/internal/BubbleTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    .line 4
    .line 5
    iput v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->J1:I

    .line 6
    .line 7
    iput v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->K1:I

    .line 8
    .line 9
    const/4 p2, 0x2

    .line 10
    new-array p2, p2, [I

    .line 11
    .line 12
    iput-object p2, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->L1:[I

    .line 13
    .line 14
    instance-of p2, p1, Lcom/anagh/openliquid/internal/Launcher;

    .line 15
    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    check-cast p1, Lcom/anagh/openliquid/internal/Launcher;

    .line 19
    .line 20
    iput-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->D1:Lcom/anagh/openliquid/internal/Launcher;

    .line 21
    .line 22
    :cond_0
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

.method public static B0(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;I)V
    .locals 2

    .line 1
    invoke-static {}, Lw3/b;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    if-eqz p0, :cond_2

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_2

    .line 14
    .line 15
    if-eqz p1, :cond_2

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-static {p0}, Lw3/b;->l(Landroid/graphics/Bitmap;)Lw3/a;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const v0, 0xffffff

    .line 32
    .line 33
    .line 34
    and-int/2addr p2, v0

    .line 35
    const/high16 v0, 0x1f000000

    .line 36
    .line 37
    or-int/2addr p2, v0

    .line 38
    new-instance v0, Lw3/a;

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-direct {v0, p1, p2, v1}, Lw3/a;-><init>(Landroid/graphics/Bitmap;IZ)V

    .line 42
    .line 43
    .line 44
    invoke-static {p0, v0}, Lw3/b;->r(Landroid/graphics/Bitmap;Lw3/a;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    :goto_0
    return-void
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


# virtual methods
.method public final A0()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->C0()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/BubbleTextView;->setGlassEligibleSurface(Z)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->F1:Ljava/util/ArrayList;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->G1:Ljava/lang/String;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->H1:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BubbleTextView;->getIconSize()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-virtual {p0, v0, v1}, Lcom/anagh/openliquid/internal/BubbleTextView;->r0(Landroid/graphics/drawable/Drawable;I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BubbleTextView;->getIconView()Lcom/anagh/openliquid/internal/util/CustomIconView;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 27
    .line 28
    .line 29
    return-void
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final C0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->I1:Lm3/u;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lm3/u;->c()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->I1:Lm3/u;

    .line 10
    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->J1:I

    .line 13
    .line 14
    iput v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->K1:I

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

.method public final k0(Lcom/anagh/openliquid/internal/c;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->C0()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->H1:Ljava/util/ArrayList;

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/BubbleTextView;->setGlassEligibleSurface(Z)V

    .line 9
    .line 10
    .line 11
    invoke-super {p0, p1}, Lcom/anagh/openliquid/internal/BubbleTextView;->k0(Lcom/anagh/openliquid/internal/c;)V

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

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->I1:Lm3/u;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lm3/u;->c()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->I1:Lm3/u;

    .line 10
    .line 11
    :cond_0
    invoke-super {p0}, Lcom/anagh/openliquid/internal/BubbleTextView;->onDetachedFromWindow()V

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
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->J1:I

    .line 4
    .line 5
    if-eqz v1, :cond_6

    .line 6
    .line 7
    invoke-static {}, Lw3/M;->K()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_6

    .line 12
    .line 13
    invoke-static {}, Lw3/b;->q()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_6

    .line 18
    .line 19
    iget-object v1, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->D1:Lcom/anagh/openliquid/internal/Launcher;

    .line 20
    .line 21
    if-eqz v1, :cond_6

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/BubbleTextView;->getIconView()Lcom/anagh/openliquid/internal/util/CustomIconView;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    if-eqz v2, :cond_6

    .line 28
    .line 29
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-nez v3, :cond_6

    .line 34
    .line 35
    invoke-virtual {v2}, Landroid/view/View;->getAlpha()F

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    const v4, 0x3c23d70a    # 0.01f

    .line 40
    .line 41
    .line 42
    cmpg-float v3, v3, v4

    .line 43
    .line 44
    if-gtz v3, :cond_0

    .line 45
    .line 46
    goto/16 :goto_3

    .line 47
    .line 48
    :cond_0
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-lez v3, :cond_6

    .line 53
    .line 54
    iget v4, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->K1:I

    .line 55
    .line 56
    if-gtz v4, :cond_1

    .line 57
    .line 58
    goto/16 :goto_3

    .line 59
    .line 60
    :cond_1
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 61
    .line 62
    .line 63
    move-result-object v16

    .line 64
    if-nez v16, :cond_2

    .line 65
    .line 66
    goto/16 :goto_3

    .line 67
    .line 68
    :cond_2
    iget-object v1, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->I1:Lm3/u;

    .line 69
    .line 70
    const/4 v4, 0x4

    .line 71
    if-nez v1, :cond_3

    .line 72
    .line 73
    new-instance v1, Lm3/u;

    .line 74
    .line 75
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    invoke-direct {v1, v5, v4}, Lm3/u;-><init>(Landroid/content/Context;I)V

    .line 80
    .line 81
    .line 82
    iput-object v1, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->I1:Lm3/u;

    .line 83
    .line 84
    :cond_3
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->I0:Z

    .line 85
    .line 86
    const/4 v5, 0x1

    .line 87
    iget-object v6, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->L1:[I

    .line 88
    .line 89
    const/4 v7, 0x0

    .line 90
    if-eqz v1, :cond_4

    .line 91
    .line 92
    iget v1, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->J0:F

    .line 93
    .line 94
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    aput v1, v6, v7

    .line 99
    .line 100
    iget v1, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->K0:F

    .line 101
    .line 102
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    aput v1, v6, v5

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_4
    const/4 v1, 0x0

    .line 110
    iget-object v8, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->Q:[F

    .line 111
    .line 112
    invoke-virtual {v0, v1, v1, v8}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->P(FF[F)V

    .line 113
    .line 114
    .line 115
    aget v1, v8, v7

    .line 116
    .line 117
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    aput v1, v6, v7

    .line 122
    .line 123
    aget v1, v8, v5

    .line 124
    .line 125
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    aput v1, v6, v5

    .line 130
    .line 131
    :goto_0
    aget v1, v6, v7

    .line 132
    .line 133
    aget v6, v6, v5

    .line 134
    .line 135
    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    .line 136
    .line 137
    .line 138
    move-result v8

    .line 139
    int-to-float v8, v8

    .line 140
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    int-to-float v2, v2

    .line 145
    int-to-float v3, v3

    .line 146
    iget v9, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->K1:I

    .line 147
    .line 148
    int-to-float v10, v9

    .line 149
    div-float/2addr v3, v10

    .line 150
    int-to-double v9, v9

    .line 151
    const-wide v11, 0x4004cccccccccccdL    # 2.6

    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    div-double v11, v9, v11

    .line 157
    .line 158
    double-to-int v11, v11

    .line 159
    const-wide v12, 0x3fe3333333333333L    # 0.6

    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    mul-double v9, v9, v12

    .line 165
    .line 166
    const-wide v12, 0x401f333333333334L    # 7.800000000000001

    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    div-double/2addr v9, v12

    .line 172
    double-to-int v9, v9

    .line 173
    int-to-float v10, v11

    .line 174
    invoke-static {v5, v10, v3}, Lcom/google/android/gms/internal/ads/Up;->d(IFF)I

    .line 175
    .line 176
    .line 177
    move-result v10

    .line 178
    :goto_1
    if-ge v7, v4, :cond_6

    .line 179
    .line 180
    iget v12, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->J1:I

    .line 181
    .line 182
    shl-int v13, v5, v7

    .line 183
    .line 184
    and-int/2addr v12, v13

    .line 185
    if-nez v12, :cond_5

    .line 186
    .line 187
    move/from16 v18, v6

    .line 188
    .line 189
    move/from16 v19, v8

    .line 190
    .line 191
    move/from16 v21, v9

    .line 192
    .line 193
    move/from16 v20, v11

    .line 194
    .line 195
    const/16 v17, 0x1

    .line 196
    .line 197
    goto :goto_2

    .line 198
    :cond_5
    rem-int/lit8 v12, v7, 0x2

    .line 199
    .line 200
    div-int/lit8 v13, v7, 0x2

    .line 201
    .line 202
    mul-int v14, v12, v11

    .line 203
    .line 204
    add-int/2addr v12, v5

    .line 205
    mul-int v12, v12, v9

    .line 206
    .line 207
    add-int/2addr v12, v14

    .line 208
    int-to-float v12, v12

    .line 209
    mul-int v14, v13, v11

    .line 210
    .line 211
    add-int/2addr v13, v5

    .line 212
    mul-int v13, v13, v9

    .line 213
    .line 214
    add-int/2addr v13, v14

    .line 215
    int-to-float v13, v13

    .line 216
    mul-float v12, v12, v3

    .line 217
    .line 218
    add-float/2addr v12, v8

    .line 219
    mul-float v13, v13, v3

    .line 220
    .line 221
    add-float/2addr v13, v2

    .line 222
    int-to-float v14, v1

    .line 223
    add-float/2addr v14, v12

    .line 224
    invoke-static {v14}, Ljava/lang/Math;->round(F)I

    .line 225
    .line 226
    .line 227
    move-result v14

    .line 228
    int-to-float v15, v6

    .line 229
    add-float/2addr v15, v13

    .line 230
    invoke-static {v15}, Ljava/lang/Math;->round(F)I

    .line 231
    .line 232
    .line 233
    move-result v15

    .line 234
    const/16 v17, 0x1

    .line 235
    .line 236
    iget-object v5, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->I1:Lm3/u;

    .line 237
    .line 238
    int-to-float v14, v14

    .line 239
    int-to-float v15, v15

    .line 240
    move/from16 v18, v8

    .line 241
    .line 242
    move v8, v12

    .line 243
    move v12, v14

    .line 244
    const/high16 v14, 0x3f800000    # 1.0f

    .line 245
    .line 246
    move/from16 v19, v9

    .line 247
    .line 248
    move v9, v13

    .line 249
    move v13, v15

    .line 250
    const/4 v15, 0x0

    .line 251
    move/from16 v20, v11

    .line 252
    .line 253
    move v11, v10

    .line 254
    move/from16 v21, v19

    .line 255
    .line 256
    move/from16 v19, v18

    .line 257
    .line 258
    move/from16 v18, v6

    .line 259
    .line 260
    move-object/from16 v6, p1

    .line 261
    .line 262
    invoke-virtual/range {v5 .. v16}, Lm3/u;->a(Landroid/graphics/Canvas;IFFIIFFFFLm3/e;)Z

    .line 263
    .line 264
    .line 265
    :goto_2
    add-int/lit8 v7, v7, 0x1

    .line 266
    .line 267
    move/from16 v6, v18

    .line 268
    .line 269
    move/from16 v8, v19

    .line 270
    .line 271
    move/from16 v11, v20

    .line 272
    .line 273
    move/from16 v9, v21

    .line 274
    .line 275
    const/4 v5, 0x1

    .line 276
    goto :goto_1

    .line 277
    :cond_6
    :goto_3
    invoke-super/range {p0 .. p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->onDraw(Landroid/graphics/Canvas;)V

    .line 278
    .line 279
    .line 280
    return-void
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

.method public final q0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->H1:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->H1:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->y0(Ljava/util/ArrayList;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x1

    .line 18
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/BubbleTextView;->t0(Z)V

    .line 19
    .line 20
    .line 21
    :goto_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->E1:Lcom/anagh/openliquid/internal/appslibrary/h;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/appslibrary/h;->c()V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final u0()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/anagh/openliquid/internal/BubbleTextView;->u0()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->J1:I

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lw3/M;->K()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-static {}, Lw3/b;->q()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-static {}, Lw3/b;->q()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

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

.method public final v0()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/anagh/openliquid/internal/BubbleTextView;->v0()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->J1:I

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-static {}, Lw3/M;->K()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-static {}, Lw3/b;->q()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->I1:Lm3/u;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0}, Lm3/u;->b()V

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
    .line 31
    .line 32
    .line 33
.end method

.method public final y0(Ljava/util/ArrayList;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/BubbleTextView;->setGlassEligibleSurface(Z)V

    .line 7
    .line 8
    .line 9
    iput-object v1, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->H1:Ljava/util/ArrayList;

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    if-eqz v1, :cond_25

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    if-nez v4, :cond_25

    .line 19
    .line 20
    iget-object v4, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->D1:Lcom/anagh/openliquid/internal/Launcher;

    .line 21
    .line 22
    if-eqz v4, :cond_25

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-nez v4, :cond_0

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    if-eqz v4, :cond_0

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    check-cast v4, Lcom/anagh/openliquid/internal/c;

    .line 41
    .line 42
    iget-object v4, v4, Lcom/anagh/openliquid/internal/c;->C:Landroid/graphics/Bitmap;

    .line 43
    .line 44
    if-eqz v4, :cond_0

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    check-cast v4, Lcom/anagh/openliquid/internal/c;

    .line 51
    .line 52
    iget-object v4, v4, Lcom/anagh/openliquid/internal/c;->C:Landroid/graphics/Bitmap;

    .line 53
    .line 54
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_1

    .line 59
    .line 60
    :cond_0
    const/4 v1, 0x0

    .line 61
    goto/16 :goto_10

    .line 62
    .line 63
    :cond_1
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    check-cast v4, Lcom/anagh/openliquid/internal/c;

    .line 68
    .line 69
    iget-object v4, v4, Lcom/anagh/openliquid/internal/c;->C:Landroid/graphics/Bitmap;

    .line 70
    .line 71
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getWidth()I

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    if-gtz v4, :cond_2

    .line 76
    .line 77
    iput v2, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->J1:I

    .line 78
    .line 79
    iput v2, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->K1:I

    .line 80
    .line 81
    :goto_0
    const/4 v10, 0x0

    .line 82
    goto/16 :goto_11

    .line 83
    .line 84
    :cond_2
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    const/4 v7, 0x3

    .line 89
    sub-int/2addr v6, v7

    .line 90
    const/4 v8, 0x4

    .line 91
    invoke-static {v6, v8}, Ljava/lang/Math;->min(II)I

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    if-gtz v6, :cond_3

    .line 96
    .line 97
    iput v2, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->J1:I

    .line 98
    .line 99
    iput v2, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->K1:I

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_3
    invoke-static {}, Lw3/M;->u()I

    .line 103
    .line 104
    .line 105
    move-result v8

    .line 106
    iget-object v9, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->D1:Lcom/anagh/openliquid/internal/Launcher;

    .line 107
    .line 108
    if-eqz v9, :cond_4

    .line 109
    .line 110
    iget-boolean v9, v9, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 111
    .line 112
    if-eqz v9, :cond_4

    .line 113
    .line 114
    const/4 v9, 0x1

    .line 115
    goto :goto_1

    .line 116
    :cond_4
    const/4 v9, 0x0

    .line 117
    :goto_1
    invoke-static {}, Lw3/b;->q()Z

    .line 118
    .line 119
    .line 120
    move-result v10

    .line 121
    const/4 v11, 0x2

    .line 122
    if-eqz v10, :cond_9

    .line 123
    .line 124
    if-ne v8, v7, :cond_5

    .line 125
    .line 126
    invoke-static {}, Lw3/M;->K()Z

    .line 127
    .line 128
    .line 129
    move-result v10

    .line 130
    if-nez v10, :cond_6

    .line 131
    .line 132
    :cond_5
    if-ne v8, v11, :cond_9

    .line 133
    .line 134
    invoke-static {}, Lw3/M;->L()Z

    .line 135
    .line 136
    .line 137
    move-result v10

    .line 138
    if-eqz v10, :cond_9

    .line 139
    .line 140
    :cond_6
    const/4 v10, 0x0

    .line 141
    const/4 v12, 0x0

    .line 142
    :goto_2
    if-ge v10, v6, :cond_a

    .line 143
    .line 144
    add-int/lit8 v13, v10, 0x3

    .line 145
    .line 146
    invoke-virtual {v1, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v13

    .line 150
    check-cast v13, Lcom/anagh/openliquid/internal/c;

    .line 151
    .line 152
    if-eqz v13, :cond_7

    .line 153
    .line 154
    iget-object v13, v13, Lcom/anagh/openliquid/internal/c;->C:Landroid/graphics/Bitmap;

    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_7
    const/4 v13, 0x0

    .line 158
    :goto_3
    if-eqz v13, :cond_8

    .line 159
    .line 160
    invoke-virtual {v13}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 161
    .line 162
    .line 163
    move-result v14

    .line 164
    if-nez v14, :cond_8

    .line 165
    .line 166
    invoke-static {v13}, Lw3/b;->p(Landroid/graphics/Bitmap;)Z

    .line 167
    .line 168
    .line 169
    move-result v13

    .line 170
    if-eqz v13, :cond_8

    .line 171
    .line 172
    shl-int v13, v3, v10

    .line 173
    .line 174
    or-int/2addr v12, v13

    .line 175
    :cond_8
    add-int/lit8 v10, v10, 0x1

    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_9
    const/4 v12, 0x0

    .line 179
    :cond_a
    iput v12, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->J1:I

    .line 180
    .line 181
    iput v4, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->K1:I

    .line 182
    .line 183
    if-ne v8, v11, :cond_b

    .line 184
    .line 185
    sget v10, Lw3/M;->u:I

    .line 186
    .line 187
    goto :goto_4

    .line 188
    :cond_b
    if-ne v8, v7, :cond_c

    .line 189
    .line 190
    if-eqz v9, :cond_c

    .line 191
    .line 192
    const/4 v10, 0x1

    .line 193
    goto :goto_4

    .line 194
    :cond_c
    const/4 v10, 0x0

    .line 195
    :goto_4
    sget-boolean v13, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 196
    .line 197
    new-instance v14, Ljava/lang/StringBuilder;

    .line 198
    .line 199
    const/16 v15, 0x80

    .line 200
    .line 201
    invoke-direct {v14, v15}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v14, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    const/16 v15, 0x3a

    .line 208
    .line 209
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    invoke-virtual {v14, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    const/4 v10, 0x0

    .line 234
    :goto_5
    if-ge v10, v6, :cond_10

    .line 235
    .line 236
    add-int/lit8 v15, v10, 0x3

    .line 237
    .line 238
    invoke-virtual {v1, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v15

    .line 242
    check-cast v15, Lcom/anagh/openliquid/internal/c;

    .line 243
    .line 244
    const/16 v2, 0x7c

    .line 245
    .line 246
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 247
    .line 248
    .line 249
    if-eqz v15, :cond_f

    .line 250
    .line 251
    iget-object v2, v15, Lcom/anagh/openliquid/internal/c;->E:Landroid/content/ComponentName;

    .line 252
    .line 253
    if-eqz v2, :cond_d

    .line 254
    .line 255
    invoke-virtual {v2}, Landroid/content/ComponentName;->flattenToShortString()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v2

    .line 259
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    goto :goto_6

    .line 263
    :cond_d
    iget-object v2, v15, Lcom/anagh/openliquid/internal/i1;->y:Ljava/lang/CharSequence;

    .line 264
    .line 265
    if-eqz v2, :cond_e

    .line 266
    .line 267
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 268
    .line 269
    .line 270
    :cond_e
    :goto_6
    iget-object v2, v15, Lcom/anagh/openliquid/internal/c;->C:Landroid/graphics/Bitmap;

    .line 271
    .line 272
    if-eqz v2, :cond_f

    .line 273
    .line 274
    const/16 v2, 0x23

    .line 275
    .line 276
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 277
    .line 278
    .line 279
    iget-object v2, v15, Lcom/anagh/openliquid/internal/c;->C:Landroid/graphics/Bitmap;

    .line 280
    .line 281
    invoke-static {v2}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 282
    .line 283
    .line 284
    move-result v2

    .line 285
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    :cond_f
    add-int/lit8 v10, v10, 0x1

    .line 289
    .line 290
    const/4 v2, 0x0

    .line 291
    goto :goto_5

    .line 292
    :cond_10
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v2

    .line 296
    sget-object v10, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->M1:Landroid/util/LruCache;

    .line 297
    .line 298
    invoke-virtual {v10, v2}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v10

    .line 302
    check-cast v10, Landroid/graphics/Bitmap;

    .line 303
    .line 304
    if-eqz v10, :cond_11

    .line 305
    .line 306
    invoke-virtual {v10}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 307
    .line 308
    .line 309
    move-result v14

    .line 310
    if-nez v14, :cond_11

    .line 311
    .line 312
    goto/16 :goto_11

    .line 313
    .line 314
    :cond_11
    int-to-double v14, v4

    .line 315
    const-wide v16, 0x4004cccccccccccdL    # 2.6

    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    move/from16 v18, v12

    .line 321
    .line 322
    div-double v11, v14, v16

    .line 323
    .line 324
    double-to-int v11, v11

    .line 325
    const-wide v16, 0x3fe3333333333333L    # 0.6

    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    mul-double v14, v14, v16

    .line 331
    .line 332
    const-wide v16, 0x401f333333333334L    # 7.800000000000001

    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    div-double v14, v14, v16

    .line 338
    .line 339
    double-to-int v12, v14

    .line 340
    sget-object v14, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 341
    .line 342
    invoke-static {v4, v4, v14}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 343
    .line 344
    .line 345
    move-result-object v4

    .line 346
    new-instance v14, Landroid/graphics/Canvas;

    .line 347
    .line 348
    invoke-direct {v14, v4}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 349
    .line 350
    .line 351
    const/4 v15, 0x0

    .line 352
    :goto_7
    if-ge v15, v6, :cond_20

    .line 353
    .line 354
    add-int/lit8 v10, v15, 0x3

    .line 355
    .line 356
    invoke-virtual {v1, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    move-result-object v10

    .line 360
    check-cast v10, Lcom/anagh/openliquid/internal/c;

    .line 361
    .line 362
    if-eqz v10, :cond_12

    .line 363
    .line 364
    iget-object v10, v10, Lcom/anagh/openliquid/internal/c;->C:Landroid/graphics/Bitmap;

    .line 365
    .line 366
    goto :goto_8

    .line 367
    :cond_12
    const/4 v10, 0x0

    .line 368
    :goto_8
    if-eqz v10, :cond_13

    .line 369
    .line 370
    invoke-virtual {v10}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 371
    .line 372
    .line 373
    move-result v17

    .line 374
    if-eqz v17, :cond_17

    .line 375
    .line 376
    :cond_13
    move/from16 v19, v6

    .line 377
    .line 378
    :cond_14
    :goto_9
    const/4 v3, 0x3

    .line 379
    :cond_15
    :goto_a
    const/4 v6, 0x2

    .line 380
    :cond_16
    :goto_b
    const/4 v10, 0x0

    .line 381
    goto/16 :goto_f

    .line 382
    .line 383
    :cond_17
    rem-int/lit8 v17, v15, 0x2

    .line 384
    .line 385
    mul-int v19, v17, v11

    .line 386
    .line 387
    add-int/lit8 v17, v17, 0x1

    .line 388
    .line 389
    mul-int v17, v17, v12

    .line 390
    .line 391
    const/16 v20, 0x1

    .line 392
    .line 393
    add-int v3, v17, v19

    .line 394
    .line 395
    div-int/lit8 v17, v15, 0x2

    .line 396
    .line 397
    mul-int v19, v17, v11

    .line 398
    .line 399
    add-int/lit8 v17, v17, 0x1

    .line 400
    .line 401
    mul-int v17, v17, v12

    .line 402
    .line 403
    add-int v7, v17, v19

    .line 404
    .line 405
    sget-object v5, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->O1:Landroid/graphics/Rect;

    .line 406
    .line 407
    add-int v1, v3, v11

    .line 408
    .line 409
    move/from16 v19, v6

    .line 410
    .line 411
    add-int v6, v7, v11

    .line 412
    .line 413
    invoke-virtual {v5, v3, v7, v1, v6}, Landroid/graphics/Rect;->set(IIII)V

    .line 414
    .line 415
    .line 416
    shl-int v1, v20, v15

    .line 417
    .line 418
    and-int v1, v18, v1

    .line 419
    .line 420
    if-eqz v1, :cond_18

    .line 421
    .line 422
    const/4 v1, 0x1

    .line 423
    goto :goto_c

    .line 424
    :cond_18
    const/4 v1, 0x0

    .line 425
    :goto_c
    if-nez v8, :cond_1a

    .line 426
    .line 427
    invoke-static {v10}, Lw3/M;->t(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 428
    .line 429
    .line 430
    move-result-object v1

    .line 431
    if-eqz v13, :cond_19

    .line 432
    .line 433
    if-eqz v1, :cond_19

    .line 434
    .line 435
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 436
    .line 437
    .line 438
    move-result v3

    .line 439
    if-nez v3, :cond_19

    .line 440
    .line 441
    invoke-static {v1}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->e(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 442
    .line 443
    .line 444
    move-result-object v3

    .line 445
    if-eqz v3, :cond_19

    .line 446
    .line 447
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 448
    .line 449
    .line 450
    move-result v6

    .line 451
    if-nez v6, :cond_19

    .line 452
    .line 453
    move-object v1, v3

    .line 454
    :cond_19
    sget-object v3, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->N1:Landroid/graphics/Paint;

    .line 455
    .line 456
    const/4 v6, 0x0

    .line 457
    invoke-virtual {v3, v6}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 458
    .line 459
    .line 460
    if-eqz v1, :cond_14

    .line 461
    .line 462
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 463
    .line 464
    .line 465
    move-result v7

    .line 466
    if-nez v7, :cond_14

    .line 467
    .line 468
    invoke-virtual {v14, v1, v6, v5, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 469
    .line 470
    .line 471
    goto :goto_9

    .line 472
    :cond_1a
    const/4 v3, 0x3

    .line 473
    if-ne v8, v3, :cond_1c

    .line 474
    .line 475
    invoke-static {}, Lw3/M;->K()Z

    .line 476
    .line 477
    .line 478
    move-result v6

    .line 479
    if-eqz v6, :cond_1c

    .line 480
    .line 481
    if-eqz v1, :cond_1b

    .line 482
    .line 483
    invoke-static {v10, v9}, Lw3/M;->v(Landroid/graphics/Bitmap;Z)Landroid/graphics/Bitmap;

    .line 484
    .line 485
    .line 486
    move-result-object v1

    .line 487
    goto :goto_d

    .line 488
    :cond_1b
    invoke-static {v10, v9}, Lw3/M;->w(Landroid/graphics/Bitmap;Z)Landroid/graphics/Bitmap;

    .line 489
    .line 490
    .line 491
    move-result-object v1

    .line 492
    :goto_d
    sget-object v6, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->N1:Landroid/graphics/Paint;

    .line 493
    .line 494
    const/4 v7, 0x0

    .line 495
    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 496
    .line 497
    .line 498
    if-eqz v1, :cond_15

    .line 499
    .line 500
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 501
    .line 502
    .line 503
    move-result v10

    .line 504
    if-nez v10, :cond_15

    .line 505
    .line 506
    invoke-virtual {v14, v1, v7, v5, v6}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 507
    .line 508
    .line 509
    goto/16 :goto_a

    .line 510
    .line 511
    :cond_1c
    const/4 v6, 0x2

    .line 512
    if-ne v8, v6, :cond_1e

    .line 513
    .line 514
    invoke-static {}, Lw3/M;->L()Z

    .line 515
    .line 516
    .line 517
    move-result v7

    .line 518
    if-eqz v7, :cond_1e

    .line 519
    .line 520
    if-eqz v1, :cond_1d

    .line 521
    .line 522
    invoke-static {v10}, Lw3/M;->A(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 523
    .line 524
    .line 525
    move-result-object v1

    .line 526
    if-eqz v1, :cond_16

    .line 527
    .line 528
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 529
    .line 530
    .line 531
    move-result v7

    .line 532
    if-nez v7, :cond_16

    .line 533
    .line 534
    sget v7, Lw3/M;->u:I

    .line 535
    .line 536
    invoke-static {v7}, Lw3/M;->G(I)I

    .line 537
    .line 538
    .line 539
    move-result v7

    .line 540
    invoke-static {v14, v5, v7}, Lw3/M;->k(Landroid/graphics/Canvas;Landroid/graphics/Rect;I)V

    .line 541
    .line 542
    .line 543
    sget-object v7, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->N1:Landroid/graphics/Paint;

    .line 544
    .line 545
    invoke-static {v10}, Lw3/M;->D(Landroid/graphics/Bitmap;)Landroid/graphics/ColorMatrixColorFilter;

    .line 546
    .line 547
    .line 548
    move-result-object v10

    .line 549
    invoke-virtual {v7, v10}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 550
    .line 551
    .line 552
    const/4 v10, 0x0

    .line 553
    invoke-virtual {v14, v1, v10, v5, v7}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 554
    .line 555
    .line 556
    goto :goto_f

    .line 557
    :cond_1d
    const/4 v7, 0x0

    .line 558
    sget v1, Lw3/M;->u:I

    .line 559
    .line 560
    invoke-static {v10, v1}, Lw3/M;->F(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 561
    .line 562
    .line 563
    move-result-object v1

    .line 564
    sget-object v10, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->N1:Landroid/graphics/Paint;

    .line 565
    .line 566
    invoke-virtual {v10, v7}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 567
    .line 568
    .line 569
    if-eqz v1, :cond_16

    .line 570
    .line 571
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 572
    .line 573
    .line 574
    move-result v16

    .line 575
    if-nez v16, :cond_16

    .line 576
    .line 577
    invoke-virtual {v14, v1, v7, v5, v10}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 578
    .line 579
    .line 580
    goto/16 :goto_b

    .line 581
    .line 582
    :cond_1e
    const/4 v1, 0x1

    .line 583
    if-ne v8, v1, :cond_1f

    .line 584
    .line 585
    if-eqz v13, :cond_1f

    .line 586
    .line 587
    invoke-static {v10}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->e(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 588
    .line 589
    .line 590
    move-result-object v1

    .line 591
    if-eqz v1, :cond_1f

    .line 592
    .line 593
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 594
    .line 595
    .line 596
    move-result v7

    .line 597
    if-nez v7, :cond_1f

    .line 598
    .line 599
    goto :goto_e

    .line 600
    :cond_1f
    move-object v1, v10

    .line 601
    :goto_e
    sget-object v7, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->N1:Landroid/graphics/Paint;

    .line 602
    .line 603
    invoke-static {v10}, Lw3/M;->p(Landroid/graphics/Bitmap;)Landroid/graphics/ColorMatrixColorFilter;

    .line 604
    .line 605
    .line 606
    move-result-object v10

    .line 607
    invoke-virtual {v7, v10}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 608
    .line 609
    .line 610
    const/4 v10, 0x0

    .line 611
    invoke-virtual {v14, v1, v10, v5, v7}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 612
    .line 613
    .line 614
    :goto_f
    add-int/lit8 v15, v15, 0x1

    .line 615
    .line 616
    move-object/from16 v1, p1

    .line 617
    .line 618
    move/from16 v6, v19

    .line 619
    .line 620
    const/4 v3, 0x1

    .line 621
    const/4 v7, 0x3

    .line 622
    goto/16 :goto_7

    .line 623
    .line 624
    :cond_20
    const/4 v10, 0x0

    .line 625
    sget-object v1, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->N1:Landroid/graphics/Paint;

    .line 626
    .line 627
    invoke-virtual {v1, v10}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 628
    .line 629
    .line 630
    sget-object v1, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->M1:Landroid/util/LruCache;

    .line 631
    .line 632
    invoke-virtual {v1, v2, v4}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 633
    .line 634
    .line 635
    move-object v10, v4

    .line 636
    goto :goto_11

    .line 637
    :goto_10
    iput v1, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->J1:I

    .line 638
    .line 639
    iput v1, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->K1:I

    .line 640
    .line 641
    goto/16 :goto_0

    .line 642
    .line 643
    :goto_11
    if-eqz v10, :cond_23

    .line 644
    .line 645
    iget-object v1, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->D1:Lcom/anagh/openliquid/internal/Launcher;

    .line 646
    .line 647
    invoke-virtual {v1, v10}, Lcom/anagh/openliquid/internal/Launcher;->createIconDrawable(Landroid/graphics/Bitmap;)Lcom/anagh/openliquid/internal/FastBitmapDrawable;

    .line 648
    .line 649
    .line 650
    move-result-object v1

    .line 651
    iget-boolean v2, v1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->A:Z

    .line 652
    .line 653
    const/4 v3, 0x1

    .line 654
    if-ne v2, v3, :cond_21

    .line 655
    .line 656
    goto :goto_12

    .line 657
    :cond_21
    iput-boolean v3, v1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->A:Z

    .line 658
    .line 659
    iget-boolean v2, v1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->B:Z

    .line 660
    .line 661
    if-eqz v2, :cond_22

    .line 662
    .line 663
    const/4 v2, 0x0

    .line 664
    iput-boolean v2, v1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->B:Z

    .line 665
    .line 666
    iput-boolean v2, v1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->C:Z

    .line 667
    .line 668
    iput v2, v1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->D:I

    .line 669
    .line 670
    const/4 v7, 0x0

    .line 671
    iput-object v7, v1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->F:Landroid/graphics/Bitmap;

    .line 672
    .line 673
    :cond_22
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->h()V

    .line 674
    .line 675
    .line 676
    :goto_12
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/BubbleTextView;->getIconSize()I

    .line 677
    .line 678
    .line 679
    move-result v2

    .line 680
    invoke-virtual {v0, v1, v2}, Lcom/anagh/openliquid/internal/BubbleTextView;->r0(Landroid/graphics/drawable/Drawable;I)V

    .line 681
    .line 682
    .line 683
    :cond_23
    iget v1, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->J1:I

    .line 684
    .line 685
    if-eqz v1, :cond_24

    .line 686
    .line 687
    invoke-static {}, Lw3/M;->K()Z

    .line 688
    .line 689
    .line 690
    move-result v1

    .line 691
    if-eqz v1, :cond_24

    .line 692
    .line 693
    invoke-static {}, Lw3/b;->q()Z

    .line 694
    .line 695
    .line 696
    move-result v1

    .line 697
    if-eqz v1, :cond_24

    .line 698
    .line 699
    const/4 v1, 0x0

    .line 700
    invoke-virtual {v0, v1}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 701
    .line 702
    .line 703
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 704
    .line 705
    .line 706
    return-void

    .line 707
    :cond_24
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->C0()V

    .line 708
    .line 709
    .line 710
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 711
    .line 712
    .line 713
    move-result v1

    .line 714
    const/16 v20, 0x1

    .line 715
    .line 716
    xor-int/lit8 v1, v1, 0x1

    .line 717
    .line 718
    invoke-virtual {v0, v1}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 719
    .line 720
    .line 721
    return-void

    .line 722
    :cond_25
    const/16 v20, 0x1

    .line 723
    .line 724
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->C0()V

    .line 725
    .line 726
    .line 727
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 728
    .line 729
    .line 730
    move-result v1

    .line 731
    xor-int/lit8 v1, v1, 0x1

    .line 732
    .line 733
    invoke-virtual {v0, v1}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 734
    .line 735
    .line 736
    return-void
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

.method public final z0()V
    .locals 15

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->C0()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->H1:Ljava/util/ArrayList;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/BubbleTextView;->setGlassEligibleSurface(Z)V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->D1:Lcom/anagh/openliquid/internal/Launcher;

    .line 12
    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BubbleTextView;->getIconSize()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-lez v3, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BubbleTextView;->getIconSize()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    iget v3, v3, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 32
    .line 33
    :goto_0
    if-gtz v3, :cond_2

    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    const v4, 0x7f070068

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    const v5, 0x7f0600a9

    .line 51
    .line 52
    .line 53
    invoke-static {v4, v5}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    sget-object v5, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->P1:Landroid/graphics/Bitmap;

    .line 58
    .line 59
    if-eqz v5, :cond_3

    .line 60
    .line 61
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    if-nez v5, :cond_3

    .line 66
    .line 67
    sget v5, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->R1:I

    .line 68
    .line 69
    if-ne v5, v3, :cond_3

    .line 70
    .line 71
    sget v5, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->S1:I

    .line 72
    .line 73
    if-ne v5, v4, :cond_3

    .line 74
    .line 75
    sget-object v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->P1:Landroid/graphics/Bitmap;

    .line 76
    .line 77
    sget-object v1, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->Q1:Landroid/graphics/Bitmap;

    .line 78
    .line 79
    invoke-static {v0, v1, v4}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->B0(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;I)V

    .line 80
    .line 81
    .line 82
    sget-object v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->P1:Landroid/graphics/Bitmap;

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_3
    sget-object v5, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 86
    .line 87
    invoke-static {v3, v3, v5}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    new-instance v7, Landroid/graphics/Canvas;

    .line 92
    .line 93
    invoke-direct {v7, v6}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 94
    .line 95
    .line 96
    new-instance v14, Landroid/graphics/Paint;

    .line 97
    .line 98
    invoke-direct {v14, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v14, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 102
    .line 103
    .line 104
    int-to-float v10, v3

    .line 105
    const v1, 0x3e6147ae    # 0.22f

    .line 106
    .line 107
    .line 108
    mul-float v12, v10, v1

    .line 109
    .line 110
    const/4 v8, 0x0

    .line 111
    const/4 v9, 0x0

    .line 112
    move v11, v10

    .line 113
    move v13, v12

    .line 114
    invoke-virtual/range {v7 .. v14}, Landroid/graphics/Canvas;->drawRoundRect(FFFFFFLandroid/graphics/Paint;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    const v8, 0x7f0800fa

    .line 122
    .line 123
    .line 124
    invoke-virtual {v1, v8}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    if-eqz v1, :cond_4

    .line 129
    .line 130
    const/high16 v8, 0x3e800000    # 0.25f

    .line 131
    .line 132
    mul-float v10, v10, v8

    .line 133
    .line 134
    float-to-int v8, v10

    .line 135
    sub-int v9, v3, v8

    .line 136
    .line 137
    invoke-virtual {v1, v8, v8, v9, v9}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v1, v7}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 141
    .line 142
    .line 143
    invoke-static {}, Lw3/b;->q()Z

    .line 144
    .line 145
    .line 146
    move-result v8

    .line 147
    if-eqz v8, :cond_4

    .line 148
    .line 149
    invoke-static {v3, v3, v5}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    new-instance v8, Landroid/graphics/Canvas;

    .line 154
    .line 155
    invoke-direct {v8, v5}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v1, v8}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v8, v0}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 162
    .line 163
    .line 164
    goto :goto_1

    .line 165
    :cond_4
    move-object v5, v0

    .line 166
    :goto_1
    invoke-virtual {v7, v0}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 167
    .line 168
    .line 169
    sput-object v6, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->P1:Landroid/graphics/Bitmap;

    .line 170
    .line 171
    sput-object v5, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->Q1:Landroid/graphics/Bitmap;

    .line 172
    .line 173
    sput v3, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->R1:I

    .line 174
    .line 175
    sput v4, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->S1:I

    .line 176
    .line 177
    invoke-static {v6, v5, v4}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->B0(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;I)V

    .line 178
    .line 179
    .line 180
    move-object v0, v6

    .line 181
    :goto_2
    invoke-virtual {v2, v0}, Lcom/anagh/openliquid/internal/Launcher;->createIconDrawable(Landroid/graphics/Bitmap;)Lcom/anagh/openliquid/internal/FastBitmapDrawable;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BubbleTextView;->getIconSize()I

    .line 186
    .line 187
    .line 188
    move-result v1

    .line 189
    invoke-virtual {p0, v0, v1}, Lcom/anagh/openliquid/internal/BubbleTextView;->r0(Landroid/graphics/drawable/Drawable;I)V

    .line 190
    .line 191
    .line 192
    return-void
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
