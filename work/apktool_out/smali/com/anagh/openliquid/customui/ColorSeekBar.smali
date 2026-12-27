.class public Lcom/anagh/openliquid/customui/ColorSeekBar;
.super Landroid/view/View;
.source "SourceFile"


# instance fields
.field public A:I

.field public B:Z

.field public final C:Landroid/graphics/Paint;

.field public final D:Landroid/graphics/Paint;

.field public final E:Landroid/graphics/Paint;

.field public final F:Landroid/graphics/Paint;

.field public final G:Landroid/graphics/Paint;

.field public final H:Landroid/graphics/Paint;

.field public final I:Landroid/graphics/Paint;

.field public J:I

.field public K:I

.field public L:I

.field public M:I

.field public N:I

.field public O:I

.field public final P:Ljava/util/ArrayList;

.field public final Q:[I

.field public R:I

.field public S:Z

.field public T:Z

.field public U:I

.field public V:I

.field public W:I

.field public a0:I

.field public b0:I

.field public k:I

.field public l:[I

.field public m:LI3/e;

.field public n:LI3/g;

.field public o:Landroid/content/Context;

.field public p:Z

.field public q:Z

.field public r:Z

.field public s:Z

.field public final t:Landroid/graphics/RectF;

.field public final u:Landroid/graphics/RectF;

.field public v:I

.field public w:F

.field public x:F

.field public y:I

.field public z:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 4

    .line 33
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v0, 0x0

    .line 34
    iput v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->k:I

    const v1, -0xa05718

    const/16 v2, 0xa

    .line 35
    new-array v2, v2, [I

    fill-array-data v2, :array_0

    iput-object v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->l:[I

    .line 36
    iput-boolean v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->p:Z

    .line 37
    iput-boolean v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->q:Z

    .line 38
    iput-boolean v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->r:Z

    .line 39
    iput-boolean v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->s:Z

    .line 40
    new-instance v2, Landroid/graphics/RectF;

    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    iput-object v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->t:Landroid/graphics/RectF;

    .line 41
    new-instance v2, Landroid/graphics/RectF;

    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    iput-object v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->u:Landroid/graphics/RectF;

    .line 42
    iput v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->A:I

    .line 43
    iput-boolean v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->B:Z

    .line 44
    new-instance v2, Landroid/graphics/Paint;

    const/4 v3, 0x1

    invoke-direct {v2, v3}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->C:Landroid/graphics/Paint;

    .line 45
    new-instance v2, Landroid/graphics/Paint;

    invoke-direct {v2, v3}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->D:Landroid/graphics/Paint;

    .line 46
    new-instance v2, Landroid/graphics/Paint;

    invoke-direct {v2, v3}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->E:Landroid/graphics/Paint;

    .line 47
    new-instance v2, Landroid/graphics/Paint;

    invoke-direct {v2, v3}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->F:Landroid/graphics/Paint;

    .line 48
    new-instance v2, Landroid/graphics/Paint;

    invoke-direct {v2, v3}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->G:Landroid/graphics/Paint;

    .line 49
    new-instance v2, Landroid/graphics/Paint;

    invoke-direct {v2, v3}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->H:Landroid/graphics/Paint;

    .line 50
    new-instance v2, Landroid/graphics/Paint;

    invoke-direct {v2, v3}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->I:Landroid/graphics/Paint;

    const/16 v2, 0x100

    .line 51
    iput v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->M:I

    .line 52
    iput v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->N:I

    .line 53
    iput v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->O:I

    .line 54
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->P:Ljava/util/ArrayList;

    const/4 v2, 0x2

    .line 55
    new-array v2, v2, [I

    iput-object v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->Q:[I

    const/4 v2, -0x1

    .line 56
    iput v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->R:I

    .line 57
    iput-boolean v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->S:Z

    .line 58
    iput-boolean v3, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->T:Z

    .line 59
    iput v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->U:I

    .line 60
    iput v1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->V:I

    .line 61
    iput v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->W:I

    .line 62
    iput v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->a0:I

    .line 63
    iput v1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->b0:I

    .line 64
    invoke-virtual {p0, p1, p2}, Lcom/anagh/openliquid/customui/ColorSeekBar;->e(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void

    nop

    :array_0
    .array-data 4
        -0x1f938b
        -0x1a679a
        -0x1a3f85
        -0x743c86
        -0xa13d49
        -0xa05718
        -0x817320
        -0x4f8318
        -0x1f8d5c
        -0x1f938b
    .end array-data
.end method

.method public constructor <init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;)V
    .locals 4

    .line 1
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->k:I

    const v1, -0xa05718

    const/16 v2, 0xa

    .line 3
    new-array v2, v2, [I

    fill-array-data v2, :array_0

    iput-object v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->l:[I

    .line 4
    iput-boolean v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->p:Z

    .line 5
    iput-boolean v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->q:Z

    .line 6
    iput-boolean v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->r:Z

    .line 7
    iput-boolean v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->s:Z

    .line 8
    new-instance v2, Landroid/graphics/RectF;

    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    iput-object v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->t:Landroid/graphics/RectF;

    .line 9
    new-instance v2, Landroid/graphics/RectF;

    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    iput-object v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->u:Landroid/graphics/RectF;

    .line 10
    iput v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->A:I

    .line 11
    iput-boolean v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->B:Z

    .line 12
    new-instance v2, Landroid/graphics/Paint;

    const/4 v3, 0x1

    invoke-direct {v2, v3}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->C:Landroid/graphics/Paint;

    .line 13
    new-instance v2, Landroid/graphics/Paint;

    invoke-direct {v2, v3}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->D:Landroid/graphics/Paint;

    .line 14
    new-instance v2, Landroid/graphics/Paint;

    invoke-direct {v2, v3}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->E:Landroid/graphics/Paint;

    .line 15
    new-instance v2, Landroid/graphics/Paint;

    invoke-direct {v2, v3}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->F:Landroid/graphics/Paint;

    .line 16
    new-instance v2, Landroid/graphics/Paint;

    invoke-direct {v2, v3}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->G:Landroid/graphics/Paint;

    .line 17
    new-instance v2, Landroid/graphics/Paint;

    invoke-direct {v2, v3}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->H:Landroid/graphics/Paint;

    .line 18
    new-instance v2, Landroid/graphics/Paint;

    invoke-direct {v2, v3}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->I:Landroid/graphics/Paint;

    const/16 v2, 0x100

    .line 19
    iput v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->M:I

    .line 20
    iput v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->N:I

    .line 21
    iput v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->O:I

    .line 22
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->P:Ljava/util/ArrayList;

    const/4 v2, 0x2

    .line 23
    new-array v2, v2, [I

    iput-object v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->Q:[I

    const/4 v2, -0x1

    .line 24
    iput v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->R:I

    .line 25
    iput-boolean v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->S:Z

    .line 26
    iput-boolean v3, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->T:Z

    .line 27
    iput v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->U:I

    .line 28
    iput v1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->V:I

    .line 29
    iput v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->W:I

    .line 30
    iput v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->a0:I

    .line 31
    iput v1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->b0:I

    const/4 v0, 0x0

    .line 32
    invoke-virtual {p0, p1, v0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->e(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void

    :array_0
    .array-data 4
        -0x1f938b
        -0x1a679a
        -0x1a3f85
        -0x743c86
        -0xa13d49
        -0xa05718
        -0x817320
        -0x4f8318
        -0x1f8d5c
        -0x1f938b
    .end array-data
.end method

.method public static b(II)I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p1, p0}, Ljava/lang/Math;->min(II)I

    .line 3
    .line 4
    .line 5
    move-result p0

    .line 6
    invoke-static {v0, p0}, Ljava/lang/Math;->max(II)I

    .line 7
    .line 8
    .line 9
    move-result p0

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

.method public static g(IFI)I
    .locals 0

    .line 1
    sub-int/2addr p2, p0

    .line 2
    int-to-float p2, p2

    .line 3
    mul-float p1, p1, p2

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    add-int/2addr p1, p0

    .line 10
    return p1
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


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->L:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    goto :goto_1

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->P:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    iget v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->M:I

    .line 14
    .line 15
    if-gt v1, v2, :cond_1

    .line 16
    .line 17
    int-to-float v3, v1

    .line 18
    int-to-float v2, v2

    .line 19
    div-float/2addr v3, v2

    .line 20
    invoke-virtual {p0, v3}, Lcom/anagh/openliquid/customui/ColorSeekBar;->h(F)I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    :goto_1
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

.method public final c(F)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->o:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 12
    .line 13
    mul-float p1, p1, v0

    .line 14
    .line 15
    const/high16 v0, 0x3f000000    # 0.5f

    .line 16
    .line 17
    add-float/2addr p1, v0

    .line 18
    float-to-int p1, p1

    .line 19
    return p1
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

.method public final d(I)[I
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->o:Landroid/content/Context;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    array-length v0, p1

    .line 19
    new-array v0, v0, [I

    .line 20
    .line 21
    :goto_0
    array-length v2, p1

    .line 22
    if-ge v1, v2, :cond_0

    .line 23
    .line 24
    aget-object v2, p1, v1

    .line 25
    .line 26
    invoke-static {v2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    aput v2, v0, v1

    .line 31
    .line 32
    add-int/lit8 v1, v1, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    return-object v0

    .line 36
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->o:Landroid/content/Context;

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->obtainTypedArray(I)Landroid/content/res/TypedArray;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->length()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    new-array v0, v0, [I

    .line 51
    .line 52
    :goto_1
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->length()I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-ge v1, v2, :cond_2

    .line 57
    .line 58
    const/high16 v2, -0x1000000

    .line 59
    .line 60
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    aput v2, v0, v1

    .line 65
    .line 66
    add-int/lit8 v1, v1, 0x1

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 70
    .line 71
    .line 72
    return-object v0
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

.method public final e(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->o:Landroid/content/Context;

    .line 2
    .line 3
    sget-object v0, Lcom/anagh/openliquid/g;->g:[I

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p1, p2, v0, v1, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const/4 p2, 0x5

    .line 11
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    const/4 v0, 0x7

    .line 16
    const/16 v2, 0x100

    .line 17
    .line 18
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v2, 0x1

    .line 23
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iput v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->M:I

    .line 28
    .line 29
    const/4 v0, 0x4

    .line 30
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget v3, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->M:I

    .line 35
    .line 36
    invoke-static {v0, v3}, Lcom/anagh/openliquid/customui/ColorSeekBar;->b(II)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iput v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->N:I

    .line 41
    .line 42
    invoke-virtual {p1, v1, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    const/16 v3, 0xff

    .line 47
    .line 48
    invoke-static {v0, v3}, Lcom/anagh/openliquid/customui/ColorSeekBar;->b(II)I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    iput v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->O:I

    .line 53
    .line 54
    const/4 v0, 0x6

    .line 55
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    iput-boolean v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->q:Z

    .line 60
    .line 61
    const/16 v0, 0x8

    .line 62
    .line 63
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    iput-boolean v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->p:Z

    .line 68
    .line 69
    const/4 v0, 0x3

    .line 70
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    iput v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->k:I

    .line 75
    .line 76
    const/high16 v0, 0x41a00000    # 20.0f

    .line 77
    .line 78
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->c(F)I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    int-to-float v0, v0

    .line 83
    invoke-virtual {p1, v2, v0}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    float-to-int v0, v0

    .line 88
    iput v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->y:I

    .line 89
    .line 90
    const/high16 v0, 0x41d00000    # 26.0f

    .line 91
    .line 92
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->c(F)I

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    int-to-float v0, v0

    .line 97
    const/16 v1, 0x9

    .line 98
    .line 99
    invoke-virtual {p1, v1, v0}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    float-to-int v0, v0

    .line 104
    iput v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->v:I

    .line 105
    .line 106
    const/high16 v0, 0x41600000    # 14.0f

    .line 107
    .line 108
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->c(F)I

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    int-to-float v0, v0

    .line 113
    const/4 v1, 0x2

    .line 114
    invoke-virtual {p1, v1, v0}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    float-to-int v0, v0

    .line 119
    iput v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->z:I

    .line 120
    .line 121
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 122
    .line 123
    .line 124
    if-eqz p2, :cond_0

    .line 125
    .line 126
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/customui/ColorSeekBar;->d(I)[I

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    iput-object p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->l:[I

    .line 131
    .line 132
    :cond_0
    sget-object p1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 133
    .line 134
    iget-object p2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->H:Landroid/graphics/Paint;

    .line 135
    .line 136
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 137
    .line 138
    .line 139
    const/high16 p1, 0x30000000

    .line 140
    .line 141
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 142
    .line 143
    .line 144
    sget-object p1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 145
    .line 146
    iget-object p2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->I:Landroid/graphics/Paint;

    .line 147
    .line 148
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 149
    .line 150
    .line 151
    const/high16 p1, 0x3f000000    # 0.5f

    .line 152
    .line 153
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/customui/ColorSeekBar;->c(F)I

    .line 154
    .line 155
    .line 156
    move-result p1

    .line 157
    int-to-float p1, p1

    .line 158
    const/high16 v0, 0x3f800000    # 1.0f

    .line 159
    .line 160
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 161
    .line 162
    .line 163
    move-result p1

    .line 164
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 165
    .line 166
    .line 167
    const p1, 0x28ffffff

    .line 168
    .line 169
    .line 170
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 171
    .line 172
    .line 173
    iget p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->k:I

    .line 174
    .line 175
    invoke-virtual {p0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 176
    .line 177
    .line 178
    return-void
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

.method public final f(Landroid/graphics/RectF;FF)Z
    .locals 3

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/graphics/RectF;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->w:F

    .line 11
    .line 12
    const/high16 v1, 0x41400000    # 12.0f

    .line 13
    .line 14
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/customui/ColorSeekBar;->c(F)I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    int-to-float v1, v1

    .line 19
    add-float/2addr v0, v1

    .line 20
    iget v1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->w:F

    .line 21
    .line 22
    const/high16 v2, 0x41000000    # 8.0f

    .line 23
    .line 24
    invoke-virtual {p0, v2}, Lcom/anagh/openliquid/customui/ColorSeekBar;->c(F)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    int-to-float v2, v2

    .line 29
    add-float/2addr v1, v2

    .line 30
    iget v2, p1, Landroid/graphics/RectF;->left:F

    .line 31
    .line 32
    sub-float/2addr v2, v0

    .line 33
    cmpg-float v2, v2, p2

    .line 34
    .line 35
    if-gtz v2, :cond_1

    .line 36
    .line 37
    iget v2, p1, Landroid/graphics/RectF;->right:F

    .line 38
    .line 39
    add-float/2addr v2, v0

    .line 40
    cmpg-float p2, p2, v2

    .line 41
    .line 42
    if-gtz p2, :cond_1

    .line 43
    .line 44
    iget p2, p1, Landroid/graphics/RectF;->top:F

    .line 45
    .line 46
    sub-float/2addr p2, v1

    .line 47
    cmpg-float p2, p2, p3

    .line 48
    .line 49
    if-gtz p2, :cond_1

    .line 50
    .line 51
    iget p1, p1, Landroid/graphics/RectF;->bottom:F

    .line 52
    .line 53
    add-float/2addr p1, v1

    .line 54
    cmpg-float p1, p3, p1

    .line 55
    .line 56
    if-gtz p1, :cond_1

    .line 57
    .line 58
    const/4 p1, 0x1

    .line 59
    return p1

    .line 60
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 61
    return p1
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

.method public getAlphaBarPosition()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->O:I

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

.method public getColor()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->k()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->V:I

    .line 5
    .line 6
    return v0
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

.method public getColorBarPosition()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->N:I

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

.method public getColorWhite()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->k()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->p:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->b0:I

    .line 9
    .line 10
    return v0

    .line 11
    :cond_0
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->V:I

    .line 12
    .line 13
    return v0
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

.method public getColors()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->P:Ljava/util/ArrayList;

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

.method public getMaxValue()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->M:I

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

.method public final h(F)I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->l:[I

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    array-length v1, v0

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    cmpg-float v1, p1, v1

    .line 11
    .line 12
    if-lez v1, :cond_3

    .line 13
    .line 14
    array-length v1, v0

    .line 15
    const/4 v2, 0x1

    .line 16
    if-ne v1, v2, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/high16 v1, 0x3f800000    # 1.0f

    .line 20
    .line 21
    cmpl-float v1, p1, v1

    .line 22
    .line 23
    if-ltz v1, :cond_2

    .line 24
    .line 25
    array-length p1, v0

    .line 26
    sub-int/2addr p1, v2

    .line 27
    aget p1, v0, p1

    .line 28
    .line 29
    return p1

    .line 30
    :cond_2
    array-length v1, v0

    .line 31
    sub-int/2addr v1, v2

    .line 32
    int-to-float v1, v1

    .line 33
    mul-float p1, p1, v1

    .line 34
    .line 35
    float-to-int v1, p1

    .line 36
    int-to-float v3, v1

    .line 37
    sub-float/2addr p1, v3

    .line 38
    aget v3, v0, v1

    .line 39
    .line 40
    add-int/2addr v1, v2

    .line 41
    aget v0, v0, v1

    .line 42
    .line 43
    invoke-static {v3}, Landroid/graphics/Color;->red(I)I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    invoke-static {v0}, Landroid/graphics/Color;->red(I)I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-static {v1, p1, v2}, Lcom/anagh/openliquid/customui/ColorSeekBar;->g(IFI)I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    invoke-static {v3}, Landroid/graphics/Color;->green(I)I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    invoke-static {v0}, Landroid/graphics/Color;->green(I)I

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    invoke-static {v2, p1, v4}, Lcom/anagh/openliquid/customui/ColorSeekBar;->g(IFI)I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    invoke-static {v3}, Landroid/graphics/Color;->blue(I)I

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    invoke-static {v0}, Landroid/graphics/Color;->blue(I)I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    invoke-static {v3, p1, v0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->g(IFI)I

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    invoke-static {v1, v2, p1}, Landroid/graphics/Color;->rgb(III)I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    return p1

    .line 84
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 85
    aget p1, v0, p1

    .line 86
    .line 87
    return p1

    .line 88
    :cond_4
    :goto_1
    const p1, -0xa05718

    .line 89
    .line 90
    .line 91
    return p1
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

.method public final i(II)V
    .locals 12

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move v1, p2

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v1, p1

    .line 8
    :goto_0
    if-eqz v0, :cond_1

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_1
    move p1, p2

    .line 12
    :goto_1
    if-lez v1, :cond_4

    .line 13
    .line 14
    if-gtz p1, :cond_2

    .line 15
    .line 16
    goto/16 :goto_3

    .line 17
    .line 18
    :cond_2
    iget p2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->v:I

    .line 19
    .line 20
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->y:I

    .line 21
    .line 22
    invoke-static {p2, v0}, Ljava/lang/Math;->max(II)I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    int-to-float p2, p2

    .line 27
    const/high16 v0, 0x40000000    # 2.0f

    .line 28
    .line 29
    div-float/2addr p2, v0

    .line 30
    iput p2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->w:F

    .line 31
    .line 32
    const/high16 p2, 0x40200000    # 2.5f

    .line 33
    .line 34
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/customui/ColorSeekBar;->c(F)I

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    int-to-float p2, p2

    .line 39
    iget v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->w:F

    .line 40
    .line 41
    const v3, 0x3e6147ae    # 0.22f

    .line 42
    .line 43
    .line 44
    mul-float v2, v2, v3

    .line 45
    .line 46
    invoke-static {p2, v2}, Ljava/lang/Math;->max(FF)F

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    iput p2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->x:F

    .line 51
    .line 52
    iget v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->w:F

    .line 53
    .line 54
    add-float/2addr v2, p2

    .line 55
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->c(F)I

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    int-to-float p2, p2

    .line 60
    add-float/2addr v2, p2

    .line 61
    float-to-double v2, v2

    .line 62
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 63
    .line 64
    .line 65
    move-result-wide v2

    .line 66
    double-to-int p2, v2

    .line 67
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    add-int/2addr v0, p2

    .line 72
    iput v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->J:I

    .line 73
    .line 74
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    sub-int/2addr v1, v0

    .line 79
    sub-int/2addr v1, p2

    .line 80
    iput v1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->K:I

    .line 81
    .line 82
    iget p2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->J:I

    .line 83
    .line 84
    sub-int/2addr v1, p2

    .line 85
    const/4 p2, 0x1

    .line 86
    invoke-static {p2, v1}, Ljava/lang/Math;->max(II)I

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    iput p2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->L:I

    .line 91
    .line 92
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 93
    .line 94
    .line 95
    move-result p2

    .line 96
    sub-int/2addr p1, p2

    .line 97
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 98
    .line 99
    .line 100
    move-result p2

    .line 101
    sub-int/2addr p1, p2

    .line 102
    iget-boolean p2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->p:Z

    .line 103
    .line 104
    iget-object v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->u:Landroid/graphics/RectF;

    .line 105
    .line 106
    iget-object v1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->t:Landroid/graphics/RectF;

    .line 107
    .line 108
    const/4 v2, 0x0

    .line 109
    const/high16 v3, 0x3f000000    # 0.5f

    .line 110
    .line 111
    if-eqz p2, :cond_3

    .line 112
    .line 113
    iget p2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->v:I

    .line 114
    .line 115
    iget v4, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->y:I

    .line 116
    .line 117
    invoke-static {p2, v4}, Ljava/lang/Math;->max(II)I

    .line 118
    .line 119
    .line 120
    move-result p2

    .line 121
    mul-int/lit8 v4, p2, 0x2

    .line 122
    .line 123
    iget v5, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->z:I

    .line 124
    .line 125
    add-int/2addr v4, v5

    .line 126
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 127
    .line 128
    .line 129
    move-result v5

    .line 130
    int-to-float v5, v5

    .line 131
    sub-int/2addr p1, v4

    .line 132
    int-to-float p1, p1

    .line 133
    mul-float p1, p1, v3

    .line 134
    .line 135
    invoke-static {v2, p1}, Ljava/lang/Math;->max(FF)F

    .line 136
    .line 137
    .line 138
    move-result p1

    .line 139
    add-float/2addr p1, v5

    .line 140
    iget v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->y:I

    .line 141
    .line 142
    sub-int v4, p2, v2

    .line 143
    .line 144
    int-to-float v4, v4

    .line 145
    mul-float v4, v4, v3

    .line 146
    .line 147
    add-float v3, v4, p1

    .line 148
    .line 149
    int-to-float p2, p2

    .line 150
    add-float/2addr p1, p2

    .line 151
    iget p2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->z:I

    .line 152
    .line 153
    int-to-float p2, p2

    .line 154
    add-float/2addr p1, p2

    .line 155
    add-float/2addr p1, v4

    .line 156
    iget p2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->J:I

    .line 157
    .line 158
    int-to-float p2, p2

    .line 159
    iget v4, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->K:I

    .line 160
    .line 161
    int-to-float v4, v4

    .line 162
    int-to-float v2, v2

    .line 163
    add-float/2addr v2, v3

    .line 164
    invoke-virtual {v1, p2, v3, v4, v2}, Landroid/graphics/RectF;->set(FFFF)V

    .line 165
    .line 166
    .line 167
    iget p2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->J:I

    .line 168
    .line 169
    int-to-float p2, p2

    .line 170
    iget v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->K:I

    .line 171
    .line 172
    int-to-float v2, v2

    .line 173
    iget v3, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->y:I

    .line 174
    .line 175
    int-to-float v3, v3

    .line 176
    add-float/2addr v3, p1

    .line 177
    invoke-virtual {v0, p2, p1, v2, v3}, Landroid/graphics/RectF;->set(FFFF)V

    .line 178
    .line 179
    .line 180
    goto :goto_2

    .line 181
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 182
    .line 183
    .line 184
    move-result p2

    .line 185
    int-to-float p2, p2

    .line 186
    iget v4, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->y:I

    .line 187
    .line 188
    sub-int/2addr p1, v4

    .line 189
    int-to-float p1, p1

    .line 190
    mul-float p1, p1, v3

    .line 191
    .line 192
    invoke-static {v2, p1}, Ljava/lang/Math;->max(FF)F

    .line 193
    .line 194
    .line 195
    move-result p1

    .line 196
    add-float/2addr p1, p2

    .line 197
    iget p2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->J:I

    .line 198
    .line 199
    int-to-float p2, p2

    .line 200
    iget v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->K:I

    .line 201
    .line 202
    int-to-float v2, v2

    .line 203
    iget v3, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->y:I

    .line 204
    .line 205
    int-to-float v3, v3

    .line 206
    add-float/2addr v3, p1

    .line 207
    invoke-virtual {v1, p2, p1, v2, v3}, Landroid/graphics/RectF;->set(FFFF)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v0}, Landroid/graphics/RectF;->setEmpty()V

    .line 211
    .line 212
    .line 213
    :goto_2
    new-instance v4, Landroid/graphics/LinearGradient;

    .line 214
    .line 215
    iget v5, v1, Landroid/graphics/RectF;->left:F

    .line 216
    .line 217
    iget v7, v1, Landroid/graphics/RectF;->right:F

    .line 218
    .line 219
    iget-object v9, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->l:[I

    .line 220
    .line 221
    sget-object v11, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 222
    .line 223
    const/4 v6, 0x0

    .line 224
    const/4 v8, 0x0

    .line 225
    const/4 v10, 0x0

    .line 226
    invoke-direct/range {v4 .. v11}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 227
    .line 228
    .line 229
    iget-object p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->C:Landroid/graphics/Paint;

    .line 230
    .line 231
    invoke-virtual {p1, v4}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 232
    .line 233
    .line 234
    iget-object p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->G:Landroid/graphics/Paint;

    .line 235
    .line 236
    sget-object p2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 237
    .line 238
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 239
    .line 240
    .line 241
    iget p2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->x:F

    .line 242
    .line 243
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 244
    .line 245
    .line 246
    const/4 p2, -0x1

    .line 247
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 248
    .line 249
    .line 250
    sget-object v0, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 251
    .line 252
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 253
    .line 254
    .line 255
    const/4 p1, 0x0

    .line 256
    iput-boolean p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->B:Z

    .line 257
    .line 258
    iput p2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->U:I

    .line 259
    .line 260
    iput p2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->W:I

    .line 261
    .line 262
    invoke-virtual {p0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->a()V

    .line 263
    .line 264
    .line 265
    invoke-virtual {p0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->k()V

    .line 266
    .line 267
    .line 268
    :cond_4
    :goto_3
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

.method public final j(II)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->M:I

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->b(II)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iput p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->N:I

    .line 8
    .line 9
    const/16 p1, 0xff

    .line 10
    .line 11
    invoke-static {p2, p1}, Lcom/anagh/openliquid/customui/ColorSeekBar;->b(II)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->O:I

    .line 16
    .line 17
    const/4 p1, -0x1

    .line 18
    iput p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->U:I

    .line 19
    .line 20
    iput p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->W:I

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->k()V

    .line 23
    .line 24
    .line 25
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

.method public final k()V
    .locals 6

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->U:I

    .line 2
    .line 3
    iget v1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->N:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->Q:[I

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    if-eq v0, v1, :cond_1

    .line 10
    .line 11
    if-ltz v1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->P:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    if-ge v1, v5, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/lang/Integer;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->M:I

    .line 33
    .line 34
    invoke-static {v1, v0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->b(II)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    int-to-float v0, v0

    .line 39
    iget v1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->M:I

    .line 40
    .line 41
    int-to-float v1, v1

    .line 42
    div-float/2addr v0, v1

    .line 43
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->h(F)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    :goto_0
    iput v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->V:I

    .line 48
    .line 49
    aput v0, v3, v4

    .line 50
    .line 51
    const v0, -0x231f1a

    .line 52
    .line 53
    .line 54
    aput v0, v3, v2

    .line 55
    .line 56
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->N:I

    .line 57
    .line 58
    iput v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->U:I

    .line 59
    .line 60
    :cond_1
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->W:I

    .line 61
    .line 62
    iget v1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->O:I

    .line 63
    .line 64
    if-ne v0, v1, :cond_3

    .line 65
    .line 66
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->a0:I

    .line 67
    .line 68
    iget v5, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->V:I

    .line 69
    .line 70
    if-eq v0, v5, :cond_2

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    return-void

    .line 74
    :cond_3
    :goto_1
    const/16 v0, 0xff

    .line 75
    .line 76
    invoke-static {v1, v0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->b(II)I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    int-to-float v0, v0

    .line 81
    const/high16 v1, 0x437f0000    # 255.0f

    .line 82
    .line 83
    div-float/2addr v0, v1

    .line 84
    aget v1, v3, v4

    .line 85
    .line 86
    aget v2, v3, v2

    .line 87
    .line 88
    invoke-static {v1}, Landroid/graphics/Color;->red(I)I

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    invoke-static {v2}, Landroid/graphics/Color;->red(I)I

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    invoke-static {v3, v0, v4}, Lcom/anagh/openliquid/customui/ColorSeekBar;->g(IFI)I

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    invoke-static {v1}, Landroid/graphics/Color;->green(I)I

    .line 101
    .line 102
    .line 103
    move-result v4

    .line 104
    invoke-static {v2}, Landroid/graphics/Color;->green(I)I

    .line 105
    .line 106
    .line 107
    move-result v5

    .line 108
    invoke-static {v4, v0, v5}, Lcom/anagh/openliquid/customui/ColorSeekBar;->g(IFI)I

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    invoke-static {v1}, Landroid/graphics/Color;->blue(I)I

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    invoke-static {v2}, Landroid/graphics/Color;->blue(I)I

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    invoke-static {v1, v0, v2}, Lcom/anagh/openliquid/customui/ColorSeekBar;->g(IFI)I

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    invoke-static {v3, v4, v0}, Landroid/graphics/Color;->rgb(III)I

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    iput v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->b0:I

    .line 129
    .line 130
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->O:I

    .line 131
    .line 132
    iput v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->W:I

    .line 133
    .line 134
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->V:I

    .line 135
    .line 136
    iput v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->a0:I

    .line 137
    .line 138
    return-void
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

.method public final l(F)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->J:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sub-float/2addr p1, v0

    .line 5
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->L:I

    .line 6
    .line 7
    int-to-float v0, v0

    .line 8
    div-float/2addr p1, v0

    .line 9
    const/high16 v0, 0x437f0000    # 255.0f

    .line 10
    .line 11
    mul-float p1, p1, v0

    .line 12
    .line 13
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    const/16 v0, 0xff

    .line 18
    .line 19
    invoke-static {p1, v0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->b(II)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->O:I

    .line 24
    .line 25
    if-eq p1, v0, :cond_0

    .line 26
    .line 27
    iput p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->O:I

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->k()V

    .line 30
    .line 31
    .line 32
    const/4 p1, 0x4

    .line 33
    invoke-virtual {p0, p1}, Landroid/view/View;->performHapticFeedback(I)Z

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->m:LI3/e;

    .line 37
    .line 38
    if-eqz p1, :cond_0

    .line 39
    .line 40
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->N:I

    .line 41
    .line 42
    iget v1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->O:I

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->getColorWhite()I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    invoke-interface {p1, v0, v1, v2}, LI3/e;->d(III)V

    .line 49
    .line 50
    .line 51
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 52
    .line 53
    .line 54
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
    .line 108
.end method

.method public final m(F)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->J:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sub-float/2addr p1, v0

    .line 5
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->L:I

    .line 6
    .line 7
    int-to-float v0, v0

    .line 8
    div-float/2addr p1, v0

    .line 9
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->M:I

    .line 10
    .line 11
    int-to-float v0, v0

    .line 12
    mul-float p1, p1, v0

    .line 13
    .line 14
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->M:I

    .line 19
    .line 20
    invoke-static {p1, v0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->b(II)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->N:I

    .line 25
    .line 26
    if-eq p1, v0, :cond_0

    .line 27
    .line 28
    iput p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->N:I

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->k()V

    .line 31
    .line 32
    .line 33
    const/4 p1, 0x4

    .line 34
    invoke-virtual {p0, p1}, Landroid/view/View;->performHapticFeedback(I)Z

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->m:LI3/e;

    .line 38
    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->N:I

    .line 42
    .line 43
    iget v1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->O:I

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->getColorWhite()I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    invoke-interface {p1, v0, v1, v2}, LI3/e;->d(III)V

    .line 50
    .line 51
    .line 52
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 53
    .line 54
    .line 55
    return-void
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
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->L:I

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-lt v2, v3, :cond_9

    .line 9
    .line 10
    iget-object v2, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->t:Landroid/graphics/RectF;

    .line 11
    .line 12
    invoke-virtual {v2}, Landroid/graphics/RectF;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    goto/16 :goto_1

    .line 19
    .line 20
    :cond_0
    iget-boolean v4, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->q:Z

    .line 21
    .line 22
    const/high16 v5, 0x3f800000    # 1.0f

    .line 23
    .line 24
    if-eqz v4, :cond_1

    .line 25
    .line 26
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 27
    .line 28
    .line 29
    const/high16 v4, -0x3d4c0000    # -90.0f

    .line 30
    .line 31
    invoke-virtual {v1, v4}, Landroid/graphics/Canvas;->rotate(F)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    neg-int v4, v4

    .line 39
    int-to-float v4, v4

    .line 40
    const/4 v6, 0x0

    .line 41
    invoke-virtual {v1, v4, v6}, Landroid/graphics/Canvas;->translate(FF)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    int-to-float v4, v4

    .line 49
    const/high16 v6, 0x40000000    # 2.0f

    .line 50
    .line 51
    div-float/2addr v4, v6

    .line 52
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 53
    .line 54
    .line 55
    move-result v7

    .line 56
    int-to-float v7, v7

    .line 57
    div-float/2addr v7, v6

    .line 58
    const/high16 v6, -0x40800000    # -1.0f

    .line 59
    .line 60
    invoke-virtual {v1, v6, v5, v4, v7}, Landroid/graphics/Canvas;->scale(FFFF)V

    .line 61
    .line 62
    .line 63
    :cond_1
    iget v4, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->k:I

    .line 64
    .line 65
    if-eqz v4, :cond_2

    .line 66
    .line 67
    invoke-virtual {v1, v4}, Landroid/graphics/Canvas;->drawColor(I)V

    .line 68
    .line 69
    .line 70
    :cond_2
    invoke-virtual {v0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->k()V

    .line 71
    .line 72
    .line 73
    iget v4, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->y:I

    .line 74
    .line 75
    int-to-float v4, v4

    .line 76
    const/high16 v6, 0x3f000000    # 0.5f

    .line 77
    .line 78
    mul-float v4, v4, v6

    .line 79
    .line 80
    iget-object v7, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->C:Landroid/graphics/Paint;

    .line 81
    .line 82
    invoke-virtual {v1, v2, v4, v4, v7}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 83
    .line 84
    .line 85
    iget-object v7, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->I:Landroid/graphics/Paint;

    .line 86
    .line 87
    invoke-virtual {v1, v2, v4, v4, v7}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 88
    .line 89
    .line 90
    iget v8, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->J:I

    .line 91
    .line 92
    int-to-float v8, v8

    .line 93
    iget v9, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->N:I

    .line 94
    .line 95
    int-to-float v9, v9

    .line 96
    iget v10, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->M:I

    .line 97
    .line 98
    int-to-float v10, v10

    .line 99
    div-float/2addr v9, v10

    .line 100
    iget v10, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->L:I

    .line 101
    .line 102
    int-to-float v10, v10

    .line 103
    mul-float v9, v9, v10

    .line 104
    .line 105
    add-float/2addr v9, v8

    .line 106
    invoke-virtual {v2}, Landroid/graphics/RectF;->centerY()F

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    iget v8, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->w:F

    .line 111
    .line 112
    iget-boolean v10, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->r:Z

    .line 113
    .line 114
    const v11, 0x3f8a3d71    # 1.08f

    .line 115
    .line 116
    .line 117
    if-eqz v10, :cond_3

    .line 118
    .line 119
    const v10, 0x3f8a3d71    # 1.08f

    .line 120
    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_3
    const/high16 v10, 0x3f800000    # 1.0f

    .line 124
    .line 125
    :goto_0
    mul-float v8, v8, v10

    .line 126
    .line 127
    iget-object v10, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->E:Landroid/graphics/Paint;

    .line 128
    .line 129
    iget v12, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->V:I

    .line 130
    .line 131
    invoke-virtual {v10, v12}, Landroid/graphics/Paint;->setColor(I)V

    .line 132
    .line 133
    .line 134
    const/high16 v12, 0x3fc00000    # 1.5f

    .line 135
    .line 136
    invoke-virtual {v0, v12}, Lcom/anagh/openliquid/customui/ColorSeekBar;->c(F)I

    .line 137
    .line 138
    .line 139
    move-result v13

    .line 140
    int-to-float v13, v13

    .line 141
    add-float/2addr v13, v2

    .line 142
    iget v14, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->x:F

    .line 143
    .line 144
    mul-float v14, v14, v6

    .line 145
    .line 146
    add-float/2addr v14, v8

    .line 147
    iget-object v15, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->H:Landroid/graphics/Paint;

    .line 148
    .line 149
    invoke-virtual {v1, v9, v13, v14, v15}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v1, v9, v2, v8, v10}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 153
    .line 154
    .line 155
    iget-object v10, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->G:Landroid/graphics/Paint;

    .line 156
    .line 157
    invoke-virtual {v1, v9, v2, v8, v10}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 158
    .line 159
    .line 160
    iget-boolean v2, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->p:Z

    .line 161
    .line 162
    if-eqz v2, :cond_7

    .line 163
    .line 164
    iget-object v2, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->u:Landroid/graphics/RectF;

    .line 165
    .line 166
    invoke-virtual {v2}, Landroid/graphics/RectF;->isEmpty()Z

    .line 167
    .line 168
    .line 169
    move-result v8

    .line 170
    if-nez v8, :cond_7

    .line 171
    .line 172
    iget-boolean v8, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->B:Z

    .line 173
    .line 174
    iget-object v9, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->D:Landroid/graphics/Paint;

    .line 175
    .line 176
    if-eqz v8, :cond_4

    .line 177
    .line 178
    iget v8, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->A:I

    .line 179
    .line 180
    iget v13, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->V:I

    .line 181
    .line 182
    if-eq v8, v13, :cond_5

    .line 183
    .line 184
    :cond_4
    new-instance v16, Landroid/graphics/LinearGradient;

    .line 185
    .line 186
    iget v8, v2, Landroid/graphics/RectF;->left:F

    .line 187
    .line 188
    iget v13, v2, Landroid/graphics/RectF;->right:F

    .line 189
    .line 190
    sget-object v23, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 191
    .line 192
    const/16 v20, 0x0

    .line 193
    .line 194
    iget-object v14, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->Q:[I

    .line 195
    .line 196
    const/16 v18, 0x0

    .line 197
    .line 198
    const/16 v22, 0x0

    .line 199
    .line 200
    move/from16 v17, v8

    .line 201
    .line 202
    move/from16 v19, v13

    .line 203
    .line 204
    move-object/from16 v21, v14

    .line 205
    .line 206
    invoke-direct/range {v16 .. v23}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 207
    .line 208
    .line 209
    move-object/from16 v8, v16

    .line 210
    .line 211
    invoke-virtual {v9, v8}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 212
    .line 213
    .line 214
    iget v8, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->V:I

    .line 215
    .line 216
    iput v8, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->A:I

    .line 217
    .line 218
    iput-boolean v3, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->B:Z

    .line 219
    .line 220
    :cond_5
    invoke-virtual {v1, v2, v4, v4, v9}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v1, v2, v4, v4, v7}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 224
    .line 225
    .line 226
    iget v3, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->J:I

    .line 227
    .line 228
    int-to-float v3, v3

    .line 229
    iget v4, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->O:I

    .line 230
    .line 231
    int-to-float v4, v4

    .line 232
    const/high16 v7, 0x437f0000    # 255.0f

    .line 233
    .line 234
    div-float/2addr v4, v7

    .line 235
    iget v7, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->L:I

    .line 236
    .line 237
    int-to-float v7, v7

    .line 238
    mul-float v4, v4, v7

    .line 239
    .line 240
    add-float/2addr v4, v3

    .line 241
    invoke-virtual {v2}, Landroid/graphics/RectF;->centerY()F

    .line 242
    .line 243
    .line 244
    move-result v2

    .line 245
    iget v3, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->w:F

    .line 246
    .line 247
    iget-boolean v7, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->s:Z

    .line 248
    .line 249
    if-eqz v7, :cond_6

    .line 250
    .line 251
    const v5, 0x3f8a3d71    # 1.08f

    .line 252
    .line 253
    .line 254
    :cond_6
    mul-float v3, v3, v5

    .line 255
    .line 256
    iget-object v5, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->F:Landroid/graphics/Paint;

    .line 257
    .line 258
    iget v7, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->b0:I

    .line 259
    .line 260
    invoke-virtual {v5, v7}, Landroid/graphics/Paint;->setColor(I)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v0, v12}, Lcom/anagh/openliquid/customui/ColorSeekBar;->c(F)I

    .line 264
    .line 265
    .line 266
    move-result v7

    .line 267
    int-to-float v7, v7

    .line 268
    add-float/2addr v7, v2

    .line 269
    iget v8, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->x:F

    .line 270
    .line 271
    mul-float v8, v8, v6

    .line 272
    .line 273
    add-float/2addr v8, v3

    .line 274
    invoke-virtual {v1, v4, v7, v8, v15}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v1, v4, v2, v3, v5}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v1, v4, v2, v3, v10}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 281
    .line 282
    .line 283
    :cond_7
    iget-boolean v2, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->q:Z

    .line 284
    .line 285
    if-eqz v2, :cond_8

    .line 286
    .line 287
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 288
    .line 289
    .line 290
    :cond_8
    iget-boolean v1, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->T:Z

    .line 291
    .line 292
    if-eqz v1, :cond_9

    .line 293
    .line 294
    const/4 v1, 0x0

    .line 295
    iput-boolean v1, v0, Lcom/anagh/openliquid/customui/ColorSeekBar;->T:Z

    .line 296
    .line 297
    :cond_9
    :goto_1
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
    .locals 7

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->v:I

    .line 2
    .line 3
    iget v1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->y:I

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/high16 v1, 0x41000000    # 8.0f

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/customui/ColorSeekBar;->c(F)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    iget-boolean v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->p:Z

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    mul-int/lit8 v1, v1, 0x2

    .line 21
    .line 22
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->z:I

    .line 23
    .line 24
    add-int/2addr v1, v0

    .line 25
    :cond_0
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    iget-boolean v3, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->q:Z

    .line 42
    .line 43
    const v4, 0x7fffffff

    .line 44
    .line 45
    .line 46
    const/high16 v5, -0x80000000

    .line 47
    .line 48
    const/high16 v6, 0x40000000    # 2.0f

    .line 49
    .line 50
    if-eqz v3, :cond_3

    .line 51
    .line 52
    if-ne v0, v6, :cond_1

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    add-int/2addr v2, v1

    .line 60
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    add-int/2addr v1, v2

    .line 65
    if-ne v0, v5, :cond_2

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    const p1, 0x7fffffff

    .line 69
    .line 70
    .line 71
    :goto_0
    invoke-static {v1, p1}, Ljava/lang/Math;->min(II)I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    :goto_1
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_3
    if-ne v2, v6, :cond_4

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    add-int/2addr v0, v1

    .line 87
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    add-int/2addr v1, v0

    .line 92
    if-ne v2, v5, :cond_5

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_5
    const p2, 0x7fffffff

    .line 96
    .line 97
    .line 98
    :goto_2
    invoke-static {v1, p2}, Ljava/lang/Math;->min(II)I

    .line 99
    .line 100
    .line 101
    move-result p2

    .line 102
    :goto_3
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 103
    .line 104
    .line 105
    return-void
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

.method public final onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    if-lez p1, :cond_0

    .line 5
    .line 6
    if-lez p2, :cond_0

    .line 7
    .line 8
    :try_start_0
    invoke-virtual {p0, p1, p2}, Lcom/anagh/openliquid/customui/ColorSeekBar;->i(II)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->S:Z

    .line 13
    .line 14
    iget p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->R:I

    .line 15
    .line 16
    const/4 p2, -0x1

    .line 17
    if-eq p1, p2, :cond_0

    .line 18
    .line 19
    iput p2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->R:I

    .line 20
    .line 21
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/customui/ColorSeekBar;->setColor(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    :cond_0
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

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_12

    .line 7
    .line 8
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->L:I

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    if-ge v0, v2, :cond_0

    .line 12
    .line 13
    goto/16 :goto_4

    .line 14
    .line 15
    :cond_0
    iget-boolean v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->q:Z

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    :goto_0
    iget-boolean v3, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->q:Z

    .line 29
    .line 30
    if-eqz v3, :cond_2

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    goto :goto_1

    .line 37
    :cond_2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    :goto_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-eqz v4, :cond_e

    .line 46
    .line 47
    const/4 v3, 0x2

    .line 48
    if-eq v4, v2, :cond_7

    .line 49
    .line 50
    if-eq v4, v3, :cond_3

    .line 51
    .line 52
    const/4 v0, 0x3

    .line 53
    if-eq v4, v0, :cond_7

    .line 54
    .line 55
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    return p1

    .line 60
    :cond_3
    iget-boolean p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->r:Z

    .line 61
    .line 62
    if-eqz p1, :cond_5

    .line 63
    .line 64
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    if-eqz p1, :cond_4

    .line 69
    .line 70
    invoke-interface {p1, v2}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 71
    .line 72
    .line 73
    :cond_4
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->m(F)V

    .line 74
    .line 75
    .line 76
    return v2

    .line 77
    :cond_5
    iget-boolean p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->s:Z

    .line 78
    .line 79
    if-eqz p1, :cond_12

    .line 80
    .line 81
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    if-eqz p1, :cond_6

    .line 86
    .line 87
    invoke-interface {p1, v2}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 88
    .line 89
    .line 90
    :cond_6
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->l(F)V

    .line 91
    .line 92
    .line 93
    return v2

    .line 94
    :cond_7
    iget-boolean p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->r:Z

    .line 95
    .line 96
    if-nez p1, :cond_9

    .line 97
    .line 98
    iget-boolean p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->s:Z

    .line 99
    .line 100
    if-eqz p1, :cond_8

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_8
    const/4 p1, 0x0

    .line 104
    goto :goto_3

    .line 105
    :cond_9
    :goto_2
    const/4 p1, 0x1

    .line 106
    :goto_3
    iput-boolean v1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->r:Z

    .line 107
    .line 108
    iput-boolean v1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->s:Z

    .line 109
    .line 110
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    if-eqz v0, :cond_a

    .line 115
    .line 116
    invoke-interface {v0, v1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 117
    .line 118
    .line 119
    :cond_a
    if-eqz p1, :cond_12

    .line 120
    .line 121
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 122
    .line 123
    .line 124
    iget-object p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->n:LI3/g;

    .line 125
    .line 126
    if-eqz p1, :cond_d

    .line 127
    .line 128
    invoke-virtual {p0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->k()V

    .line 129
    .line 130
    .line 131
    iget-object p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->n:LI3/g;

    .line 132
    .line 133
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->N:I

    .line 134
    .line 135
    iget v4, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->O:I

    .line 136
    .line 137
    invoke-virtual {p0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->getColorWhite()I

    .line 138
    .line 139
    .line 140
    move-result v5

    .line 141
    check-cast p1, Ln3/m;

    .line 142
    .line 143
    iget-object p1, p1, Ln3/m;->k:Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;

    .line 144
    .line 145
    iget-boolean v6, p1, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->D0:Z

    .line 146
    .line 147
    if-eqz v6, :cond_b

    .line 148
    .line 149
    iget-object v6, p1, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->G0:Ln3/k;

    .line 150
    .line 151
    invoke-virtual {p1, v6}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 152
    .line 153
    .line 154
    iput-boolean v1, p1, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->D0:Z

    .line 155
    .line 156
    :cond_b
    iput v0, p1, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->x0:I

    .line 157
    .line 158
    iput v4, p1, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->y0:I

    .line 159
    .line 160
    iput v5, p1, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->w0:I

    .line 161
    .line 162
    iget-object v6, p1, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->V:Lcom/anagh/openliquid/internal/Launcher;

    .line 163
    .line 164
    invoke-static {v6, v3, v5, v0, v4}, Lw3/M;->O(Landroid/content/Context;IIII)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->J()V

    .line 168
    .line 169
    .line 170
    iput-boolean v1, p1, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->A0:Z

    .line 171
    .line 172
    if-eqz v6, :cond_c

    .line 173
    .line 174
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/Launcher;->applyIconStyleToAllSurfacesSmooth()V

    .line 175
    .line 176
    .line 177
    :cond_c
    iget-object v0, p1, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->F0:Lm3/k;

    .line 178
    .line 179
    if-eqz v0, :cond_d

    .line 180
    .line 181
    iget-object v0, p1, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->b0:Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;

    .line 182
    .line 183
    if-eqz v0, :cond_d

    .line 184
    .line 185
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-eqz v0, :cond_d

    .line 190
    .line 191
    iget-object p1, p1, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->F0:Lm3/k;

    .line 192
    .line 193
    invoke-virtual {p1}, Lm3/k;->c()V

    .line 194
    .line 195
    .line 196
    :cond_d
    return v2

    .line 197
    :cond_e
    iget-object p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->t:Landroid/graphics/RectF;

    .line 198
    .line 199
    invoke-virtual {p0, p1, v0, v3}, Lcom/anagh/openliquid/customui/ColorSeekBar;->f(Landroid/graphics/RectF;FF)Z

    .line 200
    .line 201
    .line 202
    move-result p1

    .line 203
    if-eqz p1, :cond_10

    .line 204
    .line 205
    iput-boolean v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->r:Z

    .line 206
    .line 207
    iput-boolean v1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->s:Z

    .line 208
    .line 209
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    if-eqz p1, :cond_f

    .line 214
    .line 215
    invoke-interface {p1, v2}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 216
    .line 217
    .line 218
    :cond_f
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->m(F)V

    .line 219
    .line 220
    .line 221
    return v2

    .line 222
    :cond_10
    iget-boolean p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->p:Z

    .line 223
    .line 224
    if-eqz p1, :cond_12

    .line 225
    .line 226
    iget-object p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->u:Landroid/graphics/RectF;

    .line 227
    .line 228
    invoke-virtual {p0, p1, v0, v3}, Lcom/anagh/openliquid/customui/ColorSeekBar;->f(Landroid/graphics/RectF;FF)Z

    .line 229
    .line 230
    .line 231
    move-result p1

    .line 232
    if-eqz p1, :cond_12

    .line 233
    .line 234
    iput-boolean v2, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->s:Z

    .line 235
    .line 236
    iput-boolean v1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->r:Z

    .line 237
    .line 238
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    if-eqz p1, :cond_11

    .line 243
    .line 244
    invoke-interface {p1, v2}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 245
    .line 246
    .line 247
    :cond_11
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->l(F)V

    .line 248
    .line 249
    .line 250
    return v2

    .line 251
    :cond_12
    :goto_4
    return v1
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

.method public setAlphaBarPosition(I)V
    .locals 1

    .line 1
    const/16 v0, 0xff

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->b(II)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iput p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->O:I

    .line 8
    .line 9
    const/4 p1, -0x1

    .line 10
    iput p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->W:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->k()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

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
.end method

.method public setBarHeight(F)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/customui/ColorSeekBar;->c(F)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iput p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->y:I

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 11
    .line 12
    .line 13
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

.method public setBarHeightPx(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->y:I

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 7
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setBarMargin(F)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/customui/ColorSeekBar;->c(F)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iput p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->z:I

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 11
    .line 12
    .line 13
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

.method public setBarMarginPx(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->z:I

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 7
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setColor(I)V
    .locals 9

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->S:Z

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->P:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-static {p1}, Landroid/graphics/Color;->red(I)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-static {p1}, Landroid/graphics/Color;->green(I)I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    invoke-static {p1}, Landroid/graphics/Color;->blue(I)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    const v4, 0x7fffffff

    .line 28
    .line 29
    .line 30
    const/4 v4, 0x0

    .line 31
    const v5, 0x7fffffff

    .line 32
    .line 33
    .line 34
    :goto_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    if-ge v2, v6, :cond_2

    .line 39
    .line 40
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    check-cast v6, Ljava/lang/Integer;

    .line 45
    .line 46
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    invoke-static {v6}, Landroid/graphics/Color;->red(I)I

    .line 51
    .line 52
    .line 53
    move-result v7

    .line 54
    sub-int/2addr v7, v1

    .line 55
    invoke-static {v6}, Landroid/graphics/Color;->green(I)I

    .line 56
    .line 57
    .line 58
    move-result v8

    .line 59
    sub-int/2addr v8, v3

    .line 60
    invoke-static {v6}, Landroid/graphics/Color;->blue(I)I

    .line 61
    .line 62
    .line 63
    move-result v6

    .line 64
    sub-int/2addr v6, p1

    .line 65
    mul-int v7, v7, v7

    .line 66
    .line 67
    mul-int v8, v8, v8

    .line 68
    .line 69
    add-int/2addr v8, v7

    .line 70
    mul-int v6, v6, v6

    .line 71
    .line 72
    add-int/2addr v6, v8

    .line 73
    if-ge v6, v5, :cond_1

    .line 74
    .line 75
    move v4, v2

    .line 76
    move v5, v6

    .line 77
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    move v2, v4

    .line 81
    :goto_1
    invoke-virtual {p0, v2}, Lcom/anagh/openliquid/customui/ColorSeekBar;->setColorBarPosition(I)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_3
    iput p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->R:I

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
.end method

.method public setColorBarPosition(I)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->M:I

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->b(II)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iput p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->N:I

    .line 8
    .line 9
    const/4 p1, -0x1

    .line 10
    iput p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->U:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->k()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->m:LI3/e;

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->N:I

    .line 23
    .line 24
    iget v1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->O:I

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->getColorWhite()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    invoke-interface {p1, v0, v1, v2}, LI3/e;->d(III)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setColorSeeds(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/customui/ColorSeekBar;->d(I)[I

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/customui/ColorSeekBar;->setColorSeeds([I)V

    return-void
.end method

.method public setColorSeeds([I)V
    .locals 3

    if-eqz p1, :cond_2

    .line 2
    array-length v0, p1

    if-nez v0, :cond_0

    goto :goto_1

    .line 3
    :cond_0
    iput-object p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->l:[I

    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result p1

    if-lez p1, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result p1

    if-lez p1, :cond_1

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result p1

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v0

    invoke-virtual {p0, p1, v0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->i(II)V

    goto :goto_0

    .line 6
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->a()V

    .line 7
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 8
    iget-object p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->m:LI3/e;

    if-eqz p1, :cond_2

    .line 9
    iget v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->N:I

    iget v1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->O:I

    invoke-virtual {p0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->getColorWhite()I

    move-result v2

    invoke-interface {p1, v0, v1, v2}, LI3/e;->d(III)V

    :cond_2
    :goto_1
    return-void
.end method

.method public setMaxPosition(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    iput p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->M:I

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/anagh/openliquid/customui/ColorSeekBar;->a()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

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

.method public setOnColorChangeListener(LI3/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->m:LI3/e;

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

.method public setOnInitDoneListener(LI3/f;)V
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

.method public setOnSeekEndListener(LI3/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->n:LI3/g;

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

.method public setShowAlphaBar(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->p:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/anagh/openliquid/customui/ColorSeekBar;->p:Z

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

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
