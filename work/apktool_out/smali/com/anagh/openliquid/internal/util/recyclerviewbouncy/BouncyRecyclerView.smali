.class public final Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;
.super Landroidx/recyclerview/widget/RecyclerView;
.source "SourceFile"


# static fields
.field public static final synthetic u1:I


# instance fields
.field public U0:Lz3/a;

.field public V0:Lr0/s;

.field public W0:Lz3/b;

.field public X0:Ly3/d;

.field public Y0:F

.field public Z0:F

.field public a1:Ljava/lang/Integer;

.field public b1:F

.field public c1:F

.field public d1:Z

.field public e1:Z

.field public final f1:I

.field public final g1:I

.field public final h1:I

.field public i1:I

.field public j1:F

.field public k1:F

.field public l1:F

.field public m1:F

.field public n1:Z

.field public o1:I

.field public p1:F

.field public q1:Z

.field public r1:F

.field public s1:Landroid/view/VelocityTracker;

.field public t1:LX/e;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 7
    .line 8
    .line 9
    const/high16 v0, 0x3f000000    # 0.5f

    .line 10
    .line 11
    iput v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->Y0:F

    .line 12
    .line 13
    iput v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->Z0:F

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    iput-object v2, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->a1:Ljava/lang/Integer;

    .line 21
    .line 22
    const/high16 v3, 0x3f800000    # 1.0f

    .line 23
    .line 24
    iput v3, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->b1:F

    .line 25
    .line 26
    const/high16 v4, 0x43480000    # 200.0f

    .line 27
    .line 28
    iput v4, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->c1:F

    .line 29
    .line 30
    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    invoke-virtual {v5}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    iput v6, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->f1:I

    .line 39
    .line 40
    invoke-virtual {v5}, Landroid/view/ViewConfiguration;->getScaledMinimumFlingVelocity()I

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    iput v6, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->g1:I

    .line 45
    .line 46
    invoke-virtual {v5}, Landroid/view/ViewConfiguration;->getScaledMaximumFlingVelocity()I

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    iput v5, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->h1:I

    .line 51
    .line 52
    const/4 v5, -0x1

    .line 53
    iput v5, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->i1:I

    .line 54
    .line 55
    invoke-virtual {p0, v2}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->A0(Ljava/lang/Integer;)LX/e;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    iput-object v2, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->t1:LX/e;

    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    sget-object v2, Lcom/anagh/openliquid/g;->e:[I

    .line 66
    .line 67
    const/4 v5, 0x0

    .line 68
    invoke-virtual {p1, p2, v2, v5, v5}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1, v5, v5}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setLongPressDragEnabled(Z)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, v1, v5}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 80
    .line 81
    .line 82
    move-result p2

    .line 83
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setItemSwipeEnabled(Z)V

    .line 84
    .line 85
    .line 86
    const/4 p2, 0x4

    .line 87
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 88
    .line 89
    .line 90
    move-result p2

    .line 91
    iput p2, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->Y0:F

    .line 92
    .line 93
    const/4 p2, 0x3

    .line 94
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    iput v2, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->Z0:F

    .line 99
    .line 100
    const/4 v2, 0x2

    .line 101
    invoke-virtual {p1, v2, v5}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 102
    .line 103
    .line 104
    move-result v5

    .line 105
    if-eqz v5, :cond_3

    .line 106
    .line 107
    if-eq v5, v1, :cond_2

    .line 108
    .line 109
    if-eq v5, v2, :cond_1

    .line 110
    .line 111
    if-eq v5, p2, :cond_0

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_0
    const v0, 0x3e4ccccd    # 0.2f

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setDampingRatio(F)V

    .line 118
    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_1
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setDampingRatio(F)V

    .line 122
    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_2
    const/high16 v0, 0x3f400000    # 0.75f

    .line 126
    .line 127
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setDampingRatio(F)V

    .line 128
    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_3
    invoke-virtual {p0, v3}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setDampingRatio(F)V

    .line 132
    .line 133
    .line 134
    :goto_0
    const/4 v0, 0x5

    .line 135
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-eqz v0, :cond_7

    .line 140
    .line 141
    if-eq v0, v1, :cond_6

    .line 142
    .line 143
    if-eq v0, v2, :cond_5

    .line 144
    .line 145
    if-eq v0, p2, :cond_4

    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_4
    const p2, 0x461c4000    # 10000.0f

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setStiffness(F)V

    .line 152
    .line 153
    .line 154
    goto :goto_1

    .line 155
    :cond_5
    const p2, 0x44bb8000    # 1500.0f

    .line 156
    .line 157
    .line 158
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setStiffness(F)V

    .line 159
    .line 160
    .line 161
    goto :goto_1

    .line 162
    :cond_6
    invoke-virtual {p0, v4}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setStiffness(F)V

    .line 163
    .line 164
    .line 165
    goto :goto_1

    .line 166
    :cond_7
    const/high16 p2, 0x42480000    # 50.0f

    .line 167
    .line 168
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setStiffness(F)V

    .line 169
    .line 170
    .line 171
    :goto_1
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 172
    .line 173
    .line 174
    new-instance p1, LB3/p;

    .line 175
    .line 176
    const/4 p2, 0x7

    .line 177
    invoke-direct {p1, p2, p0}, LB3/p;-><init>(ILjava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->m(Lr0/Q;)V

    .line 181
    .line 182
    .line 183
    new-instance p1, Ly3/c;

    .line 184
    .line 185
    invoke-direct {p1, p0}, Ly3/c;-><init>(Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->setEdgeEffectFactory(Lr0/H;)V

    .line 189
    .line 190
    .line 191
    return-void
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

.method private final setupDirection(Ljava/lang/Integer;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->t1:LX/e;

    .line 2
    .line 3
    invoke-virtual {v0}, LX/e;->b()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->A0(Ljava/lang/Integer;)LX/e;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->t1:LX/e;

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


# virtual methods
.method public final A0(Ljava/lang/Integer;)LX/e;
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    sget-object p1, LX/e;->l:LX/c;

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_1
    :goto_0
    sget-object p1, LX/e;->m:LX/c;

    .line 14
    .line 15
    :goto_1
    new-instance v0, LX/e;

    .line 16
    .line 17
    invoke-direct {v0, p0, p1}, LX/e;-><init>(Ljava/lang/Object;Lcom/bumptech/glide/e;)V

    .line 18
    .line 19
    .line 20
    new-instance p1, LX/f;

    .line 21
    .line 22
    invoke-direct {p1}, LX/f;-><init>()V

    .line 23
    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    float-to-double v1, v1

    .line 27
    iput-wide v1, p1, LX/f;->i:D

    .line 28
    .line 29
    iget v1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->b1:F

    .line 30
    .line 31
    invoke-virtual {p1, v1}, LX/f;->a(F)V

    .line 32
    .line 33
    .line 34
    iget v1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->c1:F

    .line 35
    .line 36
    invoke-virtual {p1, v1}, LX/f;->b(F)V

    .line 37
    .line 38
    .line 39
    iput-object p1, v0, LX/e;->j:LX/f;

    .line 40
    .line 41
    new-instance p1, Ly3/a;

    .line 42
    .line 43
    invoke-direct {p1, p0}, Ly3/a;-><init>(Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;)V

    .line 44
    .line 45
    .line 46
    iget-boolean v1, v0, LX/e;->e:Z

    .line 47
    .line 48
    if-nez v1, :cond_4

    .line 49
    .line 50
    iget-object v1, v0, LX/e;->i:Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-nez v2, :cond_2

    .line 57
    .line 58
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    :cond_2
    new-instance p1, Lw3/U;

    .line 62
    .line 63
    const/4 v1, 0x1

    .line 64
    invoke-direct {p1, v1, p0}, Lw3/U;-><init>(ILjava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object v1, v0, LX/e;->h:Ljava/util/ArrayList;

    .line 68
    .line 69
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    if-nez v2, :cond_3

    .line 74
    .line 75
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    :cond_3
    return-object v0

    .line 79
    :cond_4
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 80
    .line 81
    const-string v0, "Error: Update listeners must be added beforethe animation."

    .line 82
    .line 83
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    throw p1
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

.method public final B0()F
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->H0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getTranslationX()F

    .line 13
    .line 14
    .line 15
    move-result v0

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

.method public final C0()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->H0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 13
    .line 14
    .line 15
    move-result v0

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

.method public final D0(IF)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->t1:LX/e;

    .line 2
    .line 3
    invoke-virtual {v0}, LX/e;->b()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->n1:Z

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->q1:Z

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    iput v1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->r1:F

    .line 14
    .line 15
    iput p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->o1:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->B0()F

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    int-to-float v3, p1

    .line 22
    mul-float v3, v3, v2

    .line 23
    .line 24
    cmpl-float v3, v3, v1

    .line 25
    .line 26
    if-lez v3, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->C0()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    invoke-virtual {p0, v3, v2}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->F0(IF)F

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    cmpg-float v2, v2, v1

    .line 38
    .line 39
    if-nez v2, :cond_1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->y0(F)V

    .line 43
    .line 44
    .line 45
    :goto_0
    const/4 v2, 0x0

    .line 46
    :goto_1
    add-float/2addr v2, p2

    .line 47
    if-lez p1, :cond_2

    .line 48
    .line 49
    cmpg-float p1, v2, v1

    .line 50
    .line 51
    if-gez p1, :cond_3

    .line 52
    .line 53
    :goto_2
    const/4 v2, 0x0

    .line 54
    goto :goto_3

    .line 55
    :cond_2
    cmpl-float p1, v2, v1

    .line 56
    .line 57
    if-lez p1, :cond_3

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_3
    :goto_3
    iput v2, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->p1:F

    .line 61
    .line 62
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    if-eqz p1, :cond_4

    .line 67
    .line 68
    invoke-interface {p1, v0}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 69
    .line 70
    .line 71
    :cond_4
    iget p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->p1:F

    .line 72
    .line 73
    cmpg-float v0, p1, v1

    .line 74
    .line 75
    if-nez v0, :cond_5

    .line 76
    .line 77
    return-void

    .line 78
    :cond_5
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->C0()I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    invoke-virtual {p0, v0, p1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->M0(IF)F

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->y0(F)V

    .line 87
    .line 88
    .line 89
    cmpg-float p1, p2, v1

    .line 90
    .line 91
    if-nez p1, :cond_6

    .line 92
    .line 93
    return-void

    .line 94
    :cond_6
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->I0(F)V

    .line 95
    .line 96
    .line 97
    return-void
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

.method public final E0(Landroid/view/MotionEvent;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget v2, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->i1:I

    .line 10
    .line 11
    if-ne v1, v2, :cond_2

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-ge v0, v1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    iput v1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->i1:I

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getX(I)F

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getTranslationX()F

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    add-float/2addr v2, v1

    .line 39
    iput v2, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->l1:F

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getY(I)F

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    add-float/2addr v0, p1

    .line 50
    iput v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->m1:F

    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    const/4 p1, -0x1

    .line 54
    iput p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->i1:I

    .line 55
    .line 56
    :cond_2
    return-void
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

.method public final F0(IF)F
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p2, v0

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    if-gtz p1, :cond_1

    .line 8
    .line 9
    :goto_0
    return v0

    .line 10
    :cond_1
    int-to-float p1, p1

    .line 11
    const v1, 0x3f0ccccd    # 0.55f

    .line 12
    .line 13
    .line 14
    mul-float p1, p1, v1

    .line 15
    .line 16
    iget v1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->Y0:F

    .line 17
    .line 18
    const v2, 0x3f266666    # 0.65f

    .line 19
    .line 20
    .line 21
    mul-float v1, v1, v2

    .line 22
    .line 23
    const v2, 0x3e4ccccd    # 0.2f

    .line 24
    .line 25
    .line 26
    const/high16 v3, 0x3f400000    # 0.75f

    .line 27
    .line 28
    invoke-static {v1, v2, v3}, Lcom/bumptech/glide/e;->g(FFF)F

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    const v3, 0x3f733333    # 0.95f

    .line 37
    .line 38
    .line 39
    mul-float v3, v3, p1

    .line 40
    .line 41
    cmpl-float v4, v2, v3

    .line 42
    .line 43
    if-lez v4, :cond_2

    .line 44
    .line 45
    move v2, v3

    .line 46
    :cond_2
    mul-float v3, v2, p1

    .line 47
    .line 48
    sub-float/2addr p1, v2

    .line 49
    mul-float p1, p1, v1

    .line 50
    .line 51
    div-float/2addr v3, p1

    .line 52
    cmpl-float p1, p2, v0

    .line 53
    .line 54
    if-lez p1, :cond_3

    .line 55
    .line 56
    return v3

    .line 57
    :cond_3
    neg-float p1, v3

    .line 58
    return p1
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

.method public final G0(F)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    cmpl-float v2, p1, v1

    .line 4
    .line 5
    if-lez v2, :cond_0

    .line 6
    .line 7
    const/4 v2, -0x1

    .line 8
    invoke-virtual {p0, v2}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->z0(I)Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    :cond_0
    cmpg-float p1, p1, v1

    .line 15
    .line 16
    if-gez p1, :cond_2

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->z0(I)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-nez p1, :cond_2

    .line 23
    .line 24
    :cond_1
    return v0

    .line 25
    :cond_2
    const/4 p1, 0x0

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
.end method

.method public final H0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->a1:Ljava/lang/Integer;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :goto_0
    const/4 v0, 0x1

    .line 13
    return v0

    .line 14
    :cond_1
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

.method public final I0(F)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->C0()I

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 5
    .line 6
    .line 7
    iget p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->p1:F

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    cmpl-float v1, p1, v0

    .line 11
    .line 12
    if-lez v1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->W0:Lz3/b;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-interface {p1}, Lz3/b;->o()V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    cmpg-float p1, p1, v0

    .line 23
    .line 24
    if-gez p1, :cond_1

    .line 25
    .line 26
    iget-object p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->W0:Lz3/b;

    .line 27
    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    invoke-interface {p1}, Lz3/b;->F()V

    .line 31
    .line 32
    .line 33
    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    const/4 v0, 0x0

    .line 38
    :goto_1
    if-ge v0, p1, :cond_2

    .line 39
    .line 40
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView;->R(Landroid/view/View;)Lr0/e0;

    .line 45
    .line 46
    .line 47
    add-int/lit8 v0, v0, 0x1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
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

.method public final J0()V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->X0:Ly3/d;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_2

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getTranslationX()F

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const/4 v4, 0x0

    .line 20
    :goto_0
    if-ge v4, v3, :cond_6

    .line 21
    .line 22
    invoke-virtual {p0, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    const-string v6, "getChildAt(...)"

    .line 27
    .line 28
    invoke-static {v5, v6}, LI4/d;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-static {v5}, Landroidx/recyclerview/widget/RecyclerView;->Q(Landroid/view/View;)I

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    const/4 v7, -0x1

    .line 36
    if-eq v6, v7, :cond_5

    .line 37
    .line 38
    invoke-virtual {v5}, Landroid/view/View;->getLeft()I

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    int-to-float v6, v6

    .line 43
    add-float/2addr v6, v1

    .line 44
    float-to-int v6, v6

    .line 45
    invoke-virtual {v5}, Landroid/view/View;->getTop()I

    .line 46
    .line 47
    .line 48
    move-result v7

    .line 49
    int-to-float v7, v7

    .line 50
    add-float/2addr v7, v2

    .line 51
    float-to-int v7, v7

    .line 52
    move-object v8, v0

    .line 53
    check-cast v8, Lcom/anagh/openliquid/internal/appslibrary/i;

    .line 54
    .line 55
    iget-object v8, v8, Lcom/anagh/openliquid/internal/appslibrary/i;->k:Lcom/anagh/openliquid/internal/appslibrary/n;

    .line 56
    .line 57
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    sget-boolean v9, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 61
    .line 62
    if-nez v9, :cond_1

    .line 63
    .line 64
    invoke-static {}, Lw3/M;->K()Z

    .line 65
    .line 66
    .line 67
    move-result v9

    .line 68
    if-eqz v9, :cond_5

    .line 69
    .line 70
    :cond_1
    invoke-virtual {v5}, Landroid/view/View;->getWidth()I

    .line 71
    .line 72
    .line 73
    move-result v9

    .line 74
    add-int/2addr v9, v6

    .line 75
    if-ltz v9, :cond_5

    .line 76
    .line 77
    invoke-virtual {v5}, Landroid/view/View;->getHeight()I

    .line 78
    .line 79
    .line 80
    move-result v9

    .line 81
    add-int/2addr v9, v7

    .line 82
    if-gez v9, :cond_2

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_2
    iget-object v8, v8, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 86
    .line 87
    iget v9, v8, Lcom/anagh/openliquid/internal/Launcher;->screenWidth:I

    .line 88
    .line 89
    if-gt v6, v9, :cond_5

    .line 90
    .line 91
    iget v6, v8, Lcom/anagh/openliquid/internal/Launcher;->screenHeight:I

    .line 92
    .line 93
    if-le v7, v6, :cond_3

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_3
    instance-of v6, v5, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;

    .line 97
    .line 98
    if-eqz v6, :cond_5

    .line 99
    .line 100
    check-cast v5, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;

    .line 101
    .line 102
    sget-boolean v6, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 103
    .line 104
    if-eqz v6, :cond_4

    .line 105
    .line 106
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->b0()V

    .line 107
    .line 108
    .line 109
    :cond_4
    invoke-static {}, Lw3/M;->K()Z

    .line 110
    .line 111
    .line 112
    move-result v6

    .line 113
    if-eqz v6, :cond_5

    .line 114
    .line 115
    const/4 v6, 0x1

    .line 116
    invoke-virtual {v5, v6}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->j0(Z)V

    .line 117
    .line 118
    .line 119
    :cond_5
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_6
    :goto_2
    return-void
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

.method public final K0(F)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v0, p1, v0

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    iget v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->r1:F

    .line 8
    .line 9
    add-float/2addr p1, v0

    .line 10
    float-to-int v0, p1

    .line 11
    int-to-float v1, v0

    .line 12
    sub-float/2addr p1, v1

    .line 13
    iput p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->r1:F

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->H0()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    const/4 v1, 0x0

    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    neg-int p1, v0

    .line 25
    invoke-virtual {p0, v1, p1}, Landroidx/recyclerview/widget/RecyclerView;->scrollBy(II)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    neg-int p1, v0

    .line 30
    invoke-virtual {p0, p1, v1}, Landroidx/recyclerview/widget/RecyclerView;->scrollBy(II)V

    .line 31
    .line 32
    .line 33
    :cond_2
    return-void
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final L0()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->n1:Z

    .line 3
    .line 4
    iput v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->o1:I

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput v1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->p1:F

    .line 8
    .line 9
    iget-object v2, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->W0:Lz3/b;

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    invoke-interface {v2}, Lz3/b;->q()V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getTranslationX()F

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->B0()F

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const/high16 v3, 0x3f000000    # 0.5f

    .line 31
    .line 32
    cmpl-float v2, v2, v3

    .line 33
    .line 34
    if-lez v2, :cond_1

    .line 35
    .line 36
    iget-object v1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->t1:LX/e;

    .line 37
    .line 38
    invoke-virtual {v1}, LX/e;->b()V

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->t1:LX/e;

    .line 42
    .line 43
    invoke-virtual {v1}, LX/e;->e()V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->B0()F

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    cmpg-float v2, v2, v1

    .line 52
    .line 53
    if-nez v2, :cond_2

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->y0(F)V

    .line 57
    .line 58
    .line 59
    iget-object v1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->W0:Lz3/b;

    .line 60
    .line 61
    if-eqz v1, :cond_3

    .line 62
    .line 63
    invoke-interface {v1}, Lz3/b;->n()V

    .line 64
    .line 65
    .line 66
    :cond_3
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    :goto_1
    if-ge v0, v1, :cond_4

    .line 71
    .line 72
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-virtual {p0, v2}, Landroidx/recyclerview/widget/RecyclerView;->R(Landroid/view/View;)Lr0/e0;

    .line 77
    .line 78
    .line 79
    add-int/lit8 v0, v0, 0x1

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_4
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

.method public final M0(IF)F
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p2, v0

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    if-gtz p1, :cond_1

    .line 8
    .line 9
    :goto_0
    return v0

    .line 10
    :cond_1
    int-to-float p1, p1

    .line 11
    const v1, 0x3f0ccccd    # 0.55f

    .line 12
    .line 13
    .line 14
    mul-float p1, p1, v1

    .line 15
    .line 16
    iget v1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->Y0:F

    .line 17
    .line 18
    const v2, 0x3f266666    # 0.65f

    .line 19
    .line 20
    .line 21
    mul-float v1, v1, v2

    .line 22
    .line 23
    const v2, 0x3e4ccccd    # 0.2f

    .line 24
    .line 25
    .line 26
    const/high16 v3, 0x3f400000    # 0.75f

    .line 27
    .line 28
    invoke-static {v1, v2, v3}, Lcom/bumptech/glide/e;->g(FFF)F

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    mul-float v2, v2, v1

    .line 37
    .line 38
    mul-float v1, v2, p1

    .line 39
    .line 40
    add-float/2addr p1, v2

    .line 41
    div-float/2addr v1, p1

    .line 42
    cmpl-float p1, p2, v0

    .line 43
    .line 44
    if-lez p1, :cond_2

    .line 45
    .line 46
    return v1

    .line 47
    :cond_2
    neg-float p1, v1

    .line 48
    return p1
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

.method public final dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 9

    .line 1
    const-string v0, "ev"

    .line 2
    .line 3
    invoke-static {p1, v0}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-nez v0, :cond_4

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->B0()F

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    cmpg-float v3, v2, v1

    .line 18
    .line 19
    if-nez v3, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p0, v2}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->G0(F)Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_2

    .line 27
    .line 28
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    const/high16 v3, 0x40800000    # 4.0f

    .line 33
    .line 34
    cmpg-float v2, v2, v3

    .line 35
    .line 36
    if-gtz v2, :cond_1

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    :goto_0
    const/4 v2, 0x0

    .line 40
    const/4 v3, 0x0

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getTranslationX()F

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    iget-object v4, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->t1:LX/e;

    .line 51
    .line 52
    invoke-virtual {v4}, LX/e;->b()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->y0(F)V

    .line 56
    .line 57
    .line 58
    const/4 v4, 0x0

    .line 59
    iput-boolean v4, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->n1:Z

    .line 60
    .line 61
    iput v4, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->o1:I

    .line 62
    .line 63
    iput v1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->p1:F

    .line 64
    .line 65
    invoke-virtual {p1, v2, v3}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    .line 66
    .line 67
    .line 68
    :goto_2
    iget-object v4, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->s1:Landroid/view/VelocityTracker;

    .line 69
    .line 70
    if-nez v4, :cond_3

    .line 71
    .line 72
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    iput-object v4, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->s1:Landroid/view/VelocityTracker;

    .line 77
    .line 78
    goto :goto_3

    .line 79
    :cond_3
    invoke-virtual {v4}, Landroid/view/VelocityTracker;->clear()V

    .line 80
    .line 81
    .line 82
    :goto_3
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->x0(Landroid/view/MotionEvent;)V

    .line 83
    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_4
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->x0(Landroid/view/MotionEvent;)V

    .line 87
    .line 88
    .line 89
    const/4 v2, 0x0

    .line 90
    const/4 v3, 0x0

    .line 91
    :goto_4
    const/4 v4, 0x0

    .line 92
    const/4 v5, 0x3

    .line 93
    const/4 v6, 0x1

    .line 94
    :try_start_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 95
    .line 96
    .line 97
    move-result v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 98
    cmpg-float v8, v2, v1

    .line 99
    .line 100
    if-nez v8, :cond_5

    .line 101
    .line 102
    cmpg-float v1, v3, v1

    .line 103
    .line 104
    if-nez v1, :cond_5

    .line 105
    .line 106
    goto :goto_5

    .line 107
    :cond_5
    neg-float v1, v2

    .line 108
    neg-float v2, v3

    .line 109
    invoke-virtual {p1, v1, v2}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    .line 110
    .line 111
    .line 112
    :goto_5
    if-eq v0, v6, :cond_6

    .line 113
    .line 114
    if-eq v0, v5, :cond_6

    .line 115
    .line 116
    return v7

    .line 117
    :cond_6
    iget-object p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->s1:Landroid/view/VelocityTracker;

    .line 118
    .line 119
    if-eqz p1, :cond_7

    .line 120
    .line 121
    invoke-virtual {p1}, Landroid/view/VelocityTracker;->recycle()V

    .line 122
    .line 123
    .line 124
    :cond_7
    iput-object v4, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->s1:Landroid/view/VelocityTracker;

    .line 125
    .line 126
    return v7

    .line 127
    :catchall_0
    move-exception v7

    .line 128
    cmpg-float v8, v2, v1

    .line 129
    .line 130
    if-nez v8, :cond_8

    .line 131
    .line 132
    cmpg-float v1, v3, v1

    .line 133
    .line 134
    if-nez v1, :cond_8

    .line 135
    .line 136
    goto :goto_6

    .line 137
    :cond_8
    neg-float v1, v2

    .line 138
    neg-float v2, v3

    .line 139
    invoke-virtual {p1, v1, v2}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    .line 140
    .line 141
    .line 142
    :goto_6
    if-eq v0, v6, :cond_9

    .line 143
    .line 144
    if-ne v0, v5, :cond_b

    .line 145
    .line 146
    :cond_9
    iget-object p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->s1:Landroid/view/VelocityTracker;

    .line 147
    .line 148
    if-eqz p1, :cond_a

    .line 149
    .line 150
    invoke-virtual {p1}, Landroid/view/VelocityTracker;->recycle()V

    .line 151
    .line 152
    .line 153
    :cond_a
    iput-object v4, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->s1:Landroid/view/VelocityTracker;

    .line 154
    .line 155
    :cond_b
    throw v7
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

.method public final getDampingRatio()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->b1:F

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

.method public final getFlingAnimationSize()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->Z0:F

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

.method public final getItemSwipeEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->e1:Z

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

.method public final getLongPressDragEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->d1:Z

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

.method public final getOnOverPullListener()Lz3/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->W0:Lz3/b;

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

.method public final getOnOverScrollListener()Ly3/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->X0:Ly3/d;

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

.method public final getOrientation()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->a1:Ljava/lang/Integer;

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

.method public final getOverscrollAnimationSize()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->Y0:F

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

.method public final getStiffness()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->c1:F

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

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->t1:LX/e;

    .line 2
    .line 3
    invoke-virtual {v0}, LX/e;->b()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->s1:Landroid/view/VelocityTracker;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/VelocityTracker;->recycle()V

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->s1:Landroid/view/VelocityTracker;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->n1:Z

    .line 18
    .line 19
    iput v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->o1:I

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    iput v1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->p1:F

    .line 23
    .line 24
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->q1:Z

    .line 25
    .line 26
    iput v1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->r1:F

    .line 27
    .line 28
    const/4 v0, -0x1

    .line 29
    iput v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->i1:I

    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getTranslationX()F

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    cmpg-float v0, v0, v1

    .line 36
    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-virtual {p0, v1}, Landroid/view/View;->setTranslationX(F)V

    .line 41
    .line 42
    .line 43
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    cmpg-float v0, v0, v1

    .line 48
    .line 49
    if-nez v0, :cond_2

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    invoke-virtual {p0, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 53
    .line 54
    .line 55
    :goto_1
    invoke-super {p0}, Landroidx/recyclerview/widget/RecyclerView;->onDetachedFromWindow()V

    .line 56
    .line 57
    .line 58
    return-void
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

.method public final onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 14

    .line 1
    const-string v0, "ev"

    .line 2
    .line 3
    invoke-static {p1, v0}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->U0:Lz3/a;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-boolean v0, v0, Lz3/a;->g:Z

    .line 12
    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iget v2, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->f1:I

    .line 25
    .line 26
    const/4 v3, -0x1

    .line 27
    const/4 v4, 0x0

    .line 28
    const/4 v5, 0x0

    .line 29
    if-eqz v0, :cond_f

    .line 30
    .line 31
    const/high16 v6, 0x3f000000    # 0.5f

    .line 32
    .line 33
    if-eq v0, v1, :cond_d

    .line 34
    .line 35
    const/4 v7, 0x2

    .line 36
    if-eq v0, v7, :cond_2

    .line 37
    .line 38
    const/4 v1, 0x3

    .line 39
    if-eq v0, v1, :cond_d

    .line 40
    .line 41
    const/4 v1, 0x6

    .line 42
    if-eq v0, v1, :cond_1

    .line 43
    .line 44
    goto/16 :goto_5

    .line 45
    .line 46
    :cond_1
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->E0(Landroid/view/MotionEvent;)V

    .line 47
    .line 48
    .line 49
    goto/16 :goto_5

    .line 50
    .line 51
    :cond_2
    iget v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->i1:I

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-ltz v0, :cond_13

    .line 58
    .line 59
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getX(I)F

    .line 60
    .line 61
    .line 62
    move-result v7

    .line 63
    invoke-virtual {p0}, Landroid/view/View;->getTranslationX()F

    .line 64
    .line 65
    .line 66
    move-result v8

    .line 67
    add-float/2addr v8, v7

    .line 68
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getY(I)F

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 73
    .line 74
    .line 75
    move-result v7

    .line 76
    add-float/2addr v7, v0

    .line 77
    iget v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->l1:F

    .line 78
    .line 79
    sub-float v0, v8, v0

    .line 80
    .line 81
    iget v9, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->m1:F

    .line 82
    .line 83
    sub-float v9, v7, v9

    .line 84
    .line 85
    iget v10, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->j1:F

    .line 86
    .line 87
    sub-float v10, v8, v10

    .line 88
    .line 89
    iget v11, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->k1:F

    .line 90
    .line 91
    sub-float v11, v7, v11

    .line 92
    .line 93
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->H0()Z

    .line 94
    .line 95
    .line 96
    move-result v12

    .line 97
    if-eqz v12, :cond_3

    .line 98
    .line 99
    move v12, v11

    .line 100
    goto :goto_0

    .line 101
    :cond_3
    move v12, v10

    .line 102
    :goto_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->H0()Z

    .line 103
    .line 104
    .line 105
    move-result v13

    .line 106
    if-eqz v13, :cond_4

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_4
    move v10, v11

    .line 110
    :goto_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->H0()Z

    .line 111
    .line 112
    .line 113
    move-result v11

    .line 114
    if-eqz v11, :cond_5

    .line 115
    .line 116
    move v0, v9

    .line 117
    :cond_5
    iput v8, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->l1:F

    .line 118
    .line 119
    iput v7, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->m1:F

    .line 120
    .line 121
    invoke-static {v12}, Ljava/lang/Math;->abs(F)F

    .line 122
    .line 123
    .line 124
    move-result v7

    .line 125
    int-to-float v8, v2

    .line 126
    cmpl-float v7, v7, v8

    .line 127
    .line 128
    if-lez v7, :cond_13

    .line 129
    .line 130
    invoke-static {v12}, Ljava/lang/Math;->abs(F)F

    .line 131
    .line 132
    .line 133
    move-result v7

    .line 134
    invoke-static {v10}, Ljava/lang/Math;->abs(F)F

    .line 135
    .line 136
    .line 137
    move-result v8

    .line 138
    cmpl-float v7, v7, v8

    .line 139
    .line 140
    if-lez v7, :cond_13

    .line 141
    .line 142
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 143
    .line 144
    .line 145
    move-result-object v7

    .line 146
    if-eqz v7, :cond_6

    .line 147
    .line 148
    invoke-interface {v7, v1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 149
    .line 150
    .line 151
    :cond_6
    cmpl-float v7, v12, v5

    .line 152
    .line 153
    if-lez v7, :cond_7

    .line 154
    .line 155
    invoke-virtual {p0, v3}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->z0(I)Z

    .line 156
    .line 157
    .line 158
    move-result v7

    .line 159
    if-nez v7, :cond_7

    .line 160
    .line 161
    const/4 v7, 0x1

    .line 162
    goto :goto_2

    .line 163
    :cond_7
    const/4 v7, 0x0

    .line 164
    :goto_2
    cmpg-float v8, v12, v5

    .line 165
    .line 166
    if-gez v8, :cond_8

    .line 167
    .line 168
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->z0(I)Z

    .line 169
    .line 170
    .line 171
    move-result v8

    .line 172
    if-nez v8, :cond_8

    .line 173
    .line 174
    const/4 v8, 0x1

    .line 175
    goto :goto_3

    .line 176
    :cond_8
    const/4 v8, 0x0

    .line 177
    :goto_3
    if-nez v7, :cond_b

    .line 178
    .line 179
    if-eqz v8, :cond_9

    .line 180
    .line 181
    goto :goto_4

    .line 182
    :cond_9
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->B0()F

    .line 183
    .line 184
    .line 185
    move-result v2

    .line 186
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    cmpl-float v2, v2, v6

    .line 191
    .line 192
    if-lez v2, :cond_13

    .line 193
    .line 194
    iget-object p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->t1:LX/e;

    .line 195
    .line 196
    invoke-virtual {p1}, LX/e;->b()V

    .line 197
    .line 198
    .line 199
    invoke-virtual {p0, v5}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->y0(F)V

    .line 200
    .line 201
    .line 202
    iget-object p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->W0:Lz3/b;

    .line 203
    .line 204
    if-eqz p1, :cond_a

    .line 205
    .line 206
    invoke-interface {p1}, Lz3/b;->n()V

    .line 207
    .line 208
    .line 209
    :cond_a
    iput-boolean v4, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->n1:Z

    .line 210
    .line 211
    iput v4, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->o1:I

    .line 212
    .line 213
    iput v5, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->p1:F

    .line 214
    .line 215
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->q1:Z

    .line 216
    .line 217
    iput v5, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->r1:F

    .line 218
    .line 219
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->K0(F)V

    .line 220
    .line 221
    .line 222
    return v1

    .line 223
    :cond_b
    :goto_4
    if-eqz v7, :cond_c

    .line 224
    .line 225
    const/4 v3, 0x1

    .line 226
    :cond_c
    mul-int v2, v2, v3

    .line 227
    .line 228
    int-to-float p1, v2

    .line 229
    sub-float/2addr v12, p1

    .line 230
    invoke-virtual {p0, v3, v12}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->D0(IF)V

    .line 231
    .line 232
    .line 233
    return v1

    .line 234
    :cond_d
    iput v3, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->i1:I

    .line 235
    .line 236
    iput-boolean v4, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->q1:Z

    .line 237
    .line 238
    iput v5, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->r1:F

    .line 239
    .line 240
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->n1:Z

    .line 241
    .line 242
    if-nez v0, :cond_e

    .line 243
    .line 244
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->B0()F

    .line 245
    .line 246
    .line 247
    move-result v0

    .line 248
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 249
    .line 250
    .line 251
    move-result v0

    .line 252
    cmpl-float v0, v0, v6

    .line 253
    .line 254
    if-lez v0, :cond_13

    .line 255
    .line 256
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->t1:LX/e;

    .line 257
    .line 258
    iget-boolean v0, v0, LX/e;->e:Z

    .line 259
    .line 260
    if-nez v0, :cond_13

    .line 261
    .line 262
    :cond_e
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->L0()V

    .line 263
    .line 264
    .line 265
    goto :goto_5

    .line 266
    :cond_f
    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 267
    .line 268
    .line 269
    move-result v0

    .line 270
    iput v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->i1:I

    .line 271
    .line 272
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 273
    .line 274
    .line 275
    move-result v0

    .line 276
    invoke-virtual {p0}, Landroid/view/View;->getTranslationX()F

    .line 277
    .line 278
    .line 279
    move-result v6

    .line 280
    add-float/2addr v6, v0

    .line 281
    iput v6, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->j1:F

    .line 282
    .line 283
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 288
    .line 289
    .line 290
    move-result v6

    .line 291
    add-float/2addr v6, v0

    .line 292
    iput v6, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->k1:F

    .line 293
    .line 294
    iget v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->j1:F

    .line 295
    .line 296
    iput v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->l1:F

    .line 297
    .line 298
    iput v6, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->m1:F

    .line 299
    .line 300
    iput-boolean v4, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->q1:Z

    .line 301
    .line 302
    iput v5, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->r1:F

    .line 303
    .line 304
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->B0()F

    .line 305
    .line 306
    .line 307
    move-result v0

    .line 308
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 309
    .line 310
    .line 311
    move-result v6

    .line 312
    int-to-float v2, v2

    .line 313
    cmpl-float v2, v6, v2

    .line 314
    .line 315
    if-lez v2, :cond_12

    .line 316
    .line 317
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->G0(F)Z

    .line 318
    .line 319
    .line 320
    move-result v2

    .line 321
    if-eqz v2, :cond_12

    .line 322
    .line 323
    iget-object p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->t1:LX/e;

    .line 324
    .line 325
    invoke-virtual {p1}, LX/e;->b()V

    .line 326
    .line 327
    .line 328
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->w0()V

    .line 329
    .line 330
    .line 331
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->n1:Z

    .line 332
    .line 333
    cmpl-float p1, v0, v5

    .line 334
    .line 335
    if-lez p1, :cond_10

    .line 336
    .line 337
    const/4 v3, 0x1

    .line 338
    :cond_10
    iput v3, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->o1:I

    .line 339
    .line 340
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->C0()I

    .line 341
    .line 342
    .line 343
    move-result p1

    .line 344
    invoke-virtual {p0, p1, v0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->F0(IF)F

    .line 345
    .line 346
    .line 347
    move-result p1

    .line 348
    iput p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->p1:F

    .line 349
    .line 350
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 351
    .line 352
    .line 353
    move-result-object p1

    .line 354
    if-eqz p1, :cond_11

    .line 355
    .line 356
    invoke-interface {p1, v1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 357
    .line 358
    .line 359
    :cond_11
    return v1

    .line 360
    :cond_12
    iput-boolean v4, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->n1:Z

    .line 361
    .line 362
    iput v4, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->o1:I

    .line 363
    .line 364
    iput v5, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->p1:F

    .line 365
    .line 366
    :cond_13
    :goto_5
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 367
    .line 368
    .line 369
    move-result p1

    .line 370
    return p1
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

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 12

    .line 1
    const-string v0, "ev"

    .line 2
    .line 3
    invoke-static {p1, v0}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->U0:Lz3/a;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-boolean v0, v0, Lz3/a;->g:Z

    .line 13
    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    const/high16 v3, 0x3f000000    # 0.5f

    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    if-eqz v0, :cond_3

    .line 23
    .line 24
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->q1:Z

    .line 25
    .line 26
    iput v4, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->r1:F

    .line 27
    .line 28
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->n1:Z

    .line 29
    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->B0()F

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    cmpl-float v0, v0, v3

    .line 41
    .line 42
    if-lez v0, :cond_2

    .line 43
    .line 44
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->L0()V

    .line 45
    .line 46
    .line 47
    :cond_2
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    return p1

    .line 52
    :cond_3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    iget v5, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->f1:I

    .line 57
    .line 58
    const/4 v6, -0x1

    .line 59
    if-eqz v0, :cond_39

    .line 60
    .line 61
    if-eq v0, v1, :cond_30

    .line 62
    .line 63
    const/4 v7, 0x2

    .line 64
    const/4 v8, 0x3

    .line 65
    if-eq v0, v7, :cond_8

    .line 66
    .line 67
    if-eq v0, v8, :cond_30

    .line 68
    .line 69
    const/4 v2, 0x5

    .line 70
    if-eq v0, v2, :cond_6

    .line 71
    .line 72
    const/4 v2, 0x6

    .line 73
    if-eq v0, v2, :cond_4

    .line 74
    .line 75
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    return p1

    .line 80
    :cond_4
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->E0(Landroid/view/MotionEvent;)V

    .line 81
    .line 82
    .line 83
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->n1:Z

    .line 84
    .line 85
    if-nez v0, :cond_3b

    .line 86
    .line 87
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->q1:Z

    .line 88
    .line 89
    if-eqz v0, :cond_5

    .line 90
    .line 91
    goto/16 :goto_e

    .line 92
    .line 93
    :cond_5
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    return p1

    .line 98
    :cond_6
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    iput v2, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->i1:I

    .line 107
    .line 108
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getX(I)F

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    invoke-virtual {p0}, Landroid/view/View;->getTranslationX()F

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    add-float/2addr v3, v2

    .line 117
    iput v3, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->l1:F

    .line 118
    .line 119
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getY(I)F

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    add-float/2addr v2, v0

    .line 128
    iput v2, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->m1:F

    .line 129
    .line 130
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->n1:Z

    .line 131
    .line 132
    if-nez v0, :cond_3b

    .line 133
    .line 134
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->q1:Z

    .line 135
    .line 136
    if-eqz v0, :cond_7

    .line 137
    .line 138
    goto/16 :goto_e

    .line 139
    .line 140
    :cond_7
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    return p1

    .line 145
    :cond_8
    iget v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->i1:I

    .line 146
    .line 147
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    if-gez v0, :cond_9

    .line 152
    .line 153
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 154
    .line 155
    .line 156
    move-result p1

    .line 157
    return p1

    .line 158
    :cond_9
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getX(I)F

    .line 159
    .line 160
    .line 161
    move-result v7

    .line 162
    invoke-virtual {p0}, Landroid/view/View;->getTranslationX()F

    .line 163
    .line 164
    .line 165
    move-result v9

    .line 166
    add-float/2addr v9, v7

    .line 167
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getY(I)F

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 172
    .line 173
    .line 174
    move-result v7

    .line 175
    add-float/2addr v7, v0

    .line 176
    iget v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->l1:F

    .line 177
    .line 178
    sub-float v0, v9, v0

    .line 179
    .line 180
    iget v10, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->m1:F

    .line 181
    .line 182
    sub-float v10, v7, v10

    .line 183
    .line 184
    iput v9, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->l1:F

    .line 185
    .line 186
    iput v7, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->m1:F

    .line 187
    .line 188
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->H0()Z

    .line 189
    .line 190
    .line 191
    move-result v11

    .line 192
    if-eqz v11, :cond_a

    .line 193
    .line 194
    move v0, v10

    .line 195
    :cond_a
    iget-boolean v10, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->n1:Z

    .line 196
    .line 197
    if-eqz v10, :cond_1b

    .line 198
    .line 199
    iget p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->o1:I

    .line 200
    .line 201
    if-eqz p1, :cond_b

    .line 202
    .line 203
    goto :goto_2

    .line 204
    :cond_b
    iget p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->p1:F

    .line 205
    .line 206
    cmpg-float v3, p1, v4

    .line 207
    .line 208
    if-nez v3, :cond_e

    .line 209
    .line 210
    cmpg-float p1, v0, v4

    .line 211
    .line 212
    if-nez p1, :cond_c

    .line 213
    .line 214
    const/4 p1, 0x0

    .line 215
    goto :goto_2

    .line 216
    :cond_c
    cmpl-float p1, v0, v4

    .line 217
    .line 218
    if-lez p1, :cond_d

    .line 219
    .line 220
    :goto_1
    const/4 p1, 0x1

    .line 221
    goto :goto_2

    .line 222
    :cond_d
    const/4 p1, -0x1

    .line 223
    goto :goto_2

    .line 224
    :cond_e
    cmpl-float p1, p1, v4

    .line 225
    .line 226
    if-lez p1, :cond_d

    .line 227
    .line 228
    goto :goto_1

    .line 229
    :goto_2
    iget v3, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->p1:F

    .line 230
    .line 231
    add-float/2addr v3, v0

    .line 232
    if-lez p1, :cond_f

    .line 233
    .line 234
    cmpg-float v5, v3, v4

    .line 235
    .line 236
    if-lez v5, :cond_11

    .line 237
    .line 238
    :cond_f
    if-gez p1, :cond_10

    .line 239
    .line 240
    cmpl-float v5, v3, v4

    .line 241
    .line 242
    if-gez v5, :cond_11

    .line 243
    .line 244
    :cond_10
    if-nez p1, :cond_18

    .line 245
    .line 246
    :cond_11
    iput v4, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->p1:F

    .line 247
    .line 248
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->n1:Z

    .line 249
    .line 250
    iput v2, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->o1:I

    .line 251
    .line 252
    invoke-virtual {p0, v4}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->y0(F)V

    .line 253
    .line 254
    .line 255
    iget-object p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->W0:Lz3/b;

    .line 256
    .line 257
    if-eqz p1, :cond_12

    .line 258
    .line 259
    invoke-interface {p1}, Lz3/b;->n()V

    .line 260
    .line 261
    .line 262
    :cond_12
    cmpg-float p1, v3, v4

    .line 263
    .line 264
    if-gez p1, :cond_13

    .line 265
    .line 266
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->z0(I)Z

    .line 267
    .line 268
    .line 269
    move-result v0

    .line 270
    if-nez v0, :cond_15

    .line 271
    .line 272
    :cond_13
    cmpl-float v0, v3, v4

    .line 273
    .line 274
    if-lez v0, :cond_14

    .line 275
    .line 276
    invoke-virtual {p0, v6}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->z0(I)Z

    .line 277
    .line 278
    .line 279
    move-result v2

    .line 280
    if-eqz v2, :cond_14

    .line 281
    .line 282
    goto :goto_3

    .line 283
    :cond_14
    if-nez p1, :cond_16

    .line 284
    .line 285
    :cond_15
    :goto_3
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->q1:Z

    .line 286
    .line 287
    iput v4, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->r1:F

    .line 288
    .line 289
    invoke-virtual {p0, v3}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->K0(F)V

    .line 290
    .line 291
    .line 292
    return v1

    .line 293
    :cond_16
    if-lez v0, :cond_17

    .line 294
    .line 295
    const/4 v6, 0x1

    .line 296
    :cond_17
    invoke-virtual {p0, v6, v3}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->D0(IF)V

    .line 297
    .line 298
    .line 299
    return v1

    .line 300
    :cond_18
    invoke-virtual {p0, v3}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->G0(F)Z

    .line 301
    .line 302
    .line 303
    move-result p1

    .line 304
    if-nez p1, :cond_1a

    .line 305
    .line 306
    iput v4, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->p1:F

    .line 307
    .line 308
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->n1:Z

    .line 309
    .line 310
    iput v2, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->o1:I

    .line 311
    .line 312
    invoke-virtual {p0, v4}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->y0(F)V

    .line 313
    .line 314
    .line 315
    iget-object p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->W0:Lz3/b;

    .line 316
    .line 317
    if-eqz p1, :cond_19

    .line 318
    .line 319
    invoke-interface {p1}, Lz3/b;->n()V

    .line 320
    .line 321
    .line 322
    :cond_19
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->q1:Z

    .line 323
    .line 324
    iput v4, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->r1:F

    .line 325
    .line 326
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->K0(F)V

    .line 327
    .line 328
    .line 329
    return v1

    .line 330
    :cond_1a
    iput v3, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->p1:F

    .line 331
    .line 332
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->C0()I

    .line 333
    .line 334
    .line 335
    move-result p1

    .line 336
    invoke-virtual {p0, p1, v3}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->M0(IF)F

    .line 337
    .line 338
    .line 339
    move-result p1

    .line 340
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->y0(F)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->I0(F)V

    .line 344
    .line 345
    .line 346
    return v1

    .line 347
    :cond_1b
    iget-boolean v10, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->q1:Z

    .line 348
    .line 349
    if-eqz v10, :cond_22

    .line 350
    .line 351
    cmpg-float p1, v0, v4

    .line 352
    .line 353
    if-nez p1, :cond_1c

    .line 354
    .line 355
    goto/16 :goto_e

    .line 356
    .line 357
    :cond_1c
    cmpl-float v3, v0, v4

    .line 358
    .line 359
    if-lez v3, :cond_1d

    .line 360
    .line 361
    invoke-virtual {p0, v6}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->z0(I)Z

    .line 362
    .line 363
    .line 364
    move-result v3

    .line 365
    if-nez v3, :cond_1d

    .line 366
    .line 367
    const/4 v3, 0x1

    .line 368
    goto :goto_4

    .line 369
    :cond_1d
    const/4 v3, 0x0

    .line 370
    :goto_4
    if-gez p1, :cond_1e

    .line 371
    .line 372
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->z0(I)Z

    .line 373
    .line 374
    .line 375
    move-result p1

    .line 376
    if-nez p1, :cond_1e

    .line 377
    .line 378
    const/4 v2, 0x1

    .line 379
    :cond_1e
    if-nez v3, :cond_20

    .line 380
    .line 381
    if-eqz v2, :cond_1f

    .line 382
    .line 383
    goto :goto_5

    .line 384
    :cond_1f
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->K0(F)V

    .line 385
    .line 386
    .line 387
    return v1

    .line 388
    :cond_20
    :goto_5
    if-eqz v3, :cond_21

    .line 389
    .line 390
    const/4 v6, 0x1

    .line 391
    :cond_21
    invoke-virtual {p0, v6, v0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->D0(IF)V

    .line 392
    .line 393
    .line 394
    return v1

    .line 395
    :cond_22
    iget v10, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->j1:F

    .line 396
    .line 397
    sub-float/2addr v9, v10

    .line 398
    iget v10, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->k1:F

    .line 399
    .line 400
    sub-float/2addr v7, v10

    .line 401
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->H0()Z

    .line 402
    .line 403
    .line 404
    move-result v10

    .line 405
    if-eqz v10, :cond_23

    .line 406
    .line 407
    move v10, v7

    .line 408
    goto :goto_6

    .line 409
    :cond_23
    move v10, v9

    .line 410
    :goto_6
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->H0()Z

    .line 411
    .line 412
    .line 413
    move-result v11

    .line 414
    if-eqz v11, :cond_24

    .line 415
    .line 416
    goto :goto_7

    .line 417
    :cond_24
    move v9, v7

    .line 418
    :goto_7
    invoke-static {v10}, Ljava/lang/Math;->abs(F)F

    .line 419
    .line 420
    .line 421
    move-result v7

    .line 422
    int-to-float v5, v5

    .line 423
    cmpl-float v5, v7, v5

    .line 424
    .line 425
    if-lez v5, :cond_25

    .line 426
    .line 427
    invoke-static {v10}, Ljava/lang/Math;->abs(F)F

    .line 428
    .line 429
    .line 430
    move-result v5

    .line 431
    invoke-static {v9}, Ljava/lang/Math;->abs(F)F

    .line 432
    .line 433
    .line 434
    move-result v7

    .line 435
    cmpl-float v5, v5, v7

    .line 436
    .line 437
    if-lez v5, :cond_25

    .line 438
    .line 439
    const/4 v5, 0x1

    .line 440
    goto :goto_8

    .line 441
    :cond_25
    const/4 v5, 0x0

    .line 442
    :goto_8
    if-eqz v5, :cond_26

    .line 443
    .line 444
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 445
    .line 446
    .line 447
    move-result-object v7

    .line 448
    if-eqz v7, :cond_26

    .line 449
    .line 450
    invoke-interface {v7, v1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 451
    .line 452
    .line 453
    :cond_26
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getScrollState()I

    .line 454
    .line 455
    .line 456
    move-result v7

    .line 457
    if-eq v7, v1, :cond_27

    .line 458
    .line 459
    if-eqz v5, :cond_2d

    .line 460
    .line 461
    :cond_27
    cmpg-float v7, v0, v4

    .line 462
    .line 463
    if-nez v7, :cond_28

    .line 464
    .line 465
    goto :goto_a

    .line 466
    :cond_28
    cmpl-float v9, v0, v4

    .line 467
    .line 468
    if-lez v9, :cond_29

    .line 469
    .line 470
    invoke-virtual {p0, v6}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->z0(I)Z

    .line 471
    .line 472
    .line 473
    move-result v9

    .line 474
    if-nez v9, :cond_29

    .line 475
    .line 476
    const/4 v9, 0x1

    .line 477
    goto :goto_9

    .line 478
    :cond_29
    const/4 v9, 0x0

    .line 479
    :goto_9
    if-gez v7, :cond_2a

    .line 480
    .line 481
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->z0(I)Z

    .line 482
    .line 483
    .line 484
    move-result v7

    .line 485
    if-nez v7, :cond_2a

    .line 486
    .line 487
    const/4 v2, 0x1

    .line 488
    :cond_2a
    if-nez v9, :cond_2e

    .line 489
    .line 490
    if-eqz v2, :cond_2b

    .line 491
    .line 492
    goto :goto_b

    .line 493
    :cond_2b
    if-eqz v5, :cond_2d

    .line 494
    .line 495
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getScrollState()I

    .line 496
    .line 497
    .line 498
    move-result v2

    .line 499
    if-eq v2, v1, :cond_2d

    .line 500
    .line 501
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->B0()F

    .line 502
    .line 503
    .line 504
    move-result v2

    .line 505
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 506
    .line 507
    .line 508
    move-result v2

    .line 509
    cmpl-float v2, v2, v3

    .line 510
    .line 511
    if-lez v2, :cond_2d

    .line 512
    .line 513
    iget-object v2, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->t1:LX/e;

    .line 514
    .line 515
    invoke-virtual {v2}, LX/e;->b()V

    .line 516
    .line 517
    .line 518
    invoke-virtual {p0, v4}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->y0(F)V

    .line 519
    .line 520
    .line 521
    iget-object v2, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->W0:Lz3/b;

    .line 522
    .line 523
    if-eqz v2, :cond_2c

    .line 524
    .line 525
    invoke-interface {v2}, Lz3/b;->n()V

    .line 526
    .line 527
    .line 528
    :cond_2c
    invoke-static {p1}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    .line 529
    .line 530
    .line 531
    move-result-object p1

    .line 532
    invoke-virtual {p1, v8}, Landroid/view/MotionEvent;->setAction(I)V

    .line 533
    .line 534
    .line 535
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 536
    .line 537
    .line 538
    invoke-virtual {p1}, Landroid/view/MotionEvent;->recycle()V

    .line 539
    .line 540
    .line 541
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->q1:Z

    .line 542
    .line 543
    iput v4, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->r1:F

    .line 544
    .line 545
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->K0(F)V

    .line 546
    .line 547
    .line 548
    return v1

    .line 549
    :cond_2d
    :goto_a
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 550
    .line 551
    .line 552
    move-result p1

    .line 553
    return p1

    .line 554
    :cond_2e
    :goto_b
    invoke-static {p1}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    .line 555
    .line 556
    .line 557
    move-result-object p1

    .line 558
    invoke-virtual {p1, v8}, Landroid/view/MotionEvent;->setAction(I)V

    .line 559
    .line 560
    .line 561
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 562
    .line 563
    .line 564
    invoke-virtual {p1}, Landroid/view/MotionEvent;->recycle()V

    .line 565
    .line 566
    .line 567
    if-eqz v9, :cond_2f

    .line 568
    .line 569
    const/4 v6, 0x1

    .line 570
    :cond_2f
    invoke-virtual {p0, v6, v0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->D0(IF)V

    .line 571
    .line 572
    .line 573
    return v1

    .line 574
    :cond_30
    iget v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->i1:I

    .line 575
    .line 576
    iput v6, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->i1:I

    .line 577
    .line 578
    iget-boolean v5, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->q1:Z

    .line 579
    .line 580
    if-eqz v5, :cond_36

    .line 581
    .line 582
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->q1:Z

    .line 583
    .line 584
    iput v4, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->r1:F

    .line 585
    .line 586
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 587
    .line 588
    .line 589
    move-result p1

    .line 590
    if-ne p1, v1, :cond_35

    .line 591
    .line 592
    if-eq v0, v6, :cond_35

    .line 593
    .line 594
    iget-object p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->s1:Landroid/view/VelocityTracker;

    .line 595
    .line 596
    if-eqz p1, :cond_35

    .line 597
    .line 598
    iget v4, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->h1:I

    .line 599
    .line 600
    int-to-float v4, v4

    .line 601
    const/16 v5, 0x3e8

    .line 602
    .line 603
    invoke-virtual {p1, v5, v4}, Landroid/view/VelocityTracker;->computeCurrentVelocity(IF)V

    .line 604
    .line 605
    .line 606
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->H0()Z

    .line 607
    .line 608
    .line 609
    move-result v4

    .line 610
    if-eqz v4, :cond_31

    .line 611
    .line 612
    invoke-virtual {p1, v0}, Landroid/view/VelocityTracker;->getYVelocity(I)F

    .line 613
    .line 614
    .line 615
    move-result p1

    .line 616
    goto :goto_c

    .line 617
    :cond_31
    invoke-virtual {p1, v0}, Landroid/view/VelocityTracker;->getXVelocity(I)F

    .line 618
    .line 619
    .line 620
    move-result p1

    .line 621
    :goto_c
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 622
    .line 623
    .line 624
    move-result v0

    .line 625
    iget v4, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->g1:I

    .line 626
    .line 627
    int-to-float v4, v4

    .line 628
    cmpl-float v0, v0, v4

    .line 629
    .line 630
    if-ltz v0, :cond_35

    .line 631
    .line 632
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->H0()Z

    .line 633
    .line 634
    .line 635
    move-result v0

    .line 636
    const-string v4, "Cannot round NaN value."

    .line 637
    .line 638
    if-eqz v0, :cond_33

    .line 639
    .line 640
    neg-float p1, p1

    .line 641
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 642
    .line 643
    .line 644
    move-result v0

    .line 645
    if-nez v0, :cond_32

    .line 646
    .line 647
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 648
    .line 649
    .line 650
    move-result p1

    .line 651
    invoke-virtual {p0, v2, p1}, Landroidx/recyclerview/widget/RecyclerView;->N(II)Z

    .line 652
    .line 653
    .line 654
    goto :goto_d

    .line 655
    :cond_32
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 656
    .line 657
    invoke-direct {p1, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 658
    .line 659
    .line 660
    throw p1

    .line 661
    :cond_33
    neg-float p1, p1

    .line 662
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 663
    .line 664
    .line 665
    move-result v0

    .line 666
    if-nez v0, :cond_34

    .line 667
    .line 668
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 669
    .line 670
    .line 671
    move-result p1

    .line 672
    invoke-virtual {p0, p1, v2}, Landroidx/recyclerview/widget/RecyclerView;->N(II)Z

    .line 673
    .line 674
    .line 675
    goto :goto_d

    .line 676
    :cond_34
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 677
    .line 678
    invoke-direct {p1, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 679
    .line 680
    .line 681
    throw p1

    .line 682
    :cond_35
    :goto_d
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->B0()F

    .line 683
    .line 684
    .line 685
    move-result p1

    .line 686
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 687
    .line 688
    .line 689
    move-result p1

    .line 690
    cmpl-float p1, p1, v3

    .line 691
    .line 692
    if-lez p1, :cond_3b

    .line 693
    .line 694
    iget-object p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->t1:LX/e;

    .line 695
    .line 696
    iget-boolean p1, p1, LX/e;->e:Z

    .line 697
    .line 698
    if-nez p1, :cond_3b

    .line 699
    .line 700
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->L0()V

    .line 701
    .line 702
    .line 703
    return v1

    .line 704
    :cond_36
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->n1:Z

    .line 705
    .line 706
    if-eqz v0, :cond_37

    .line 707
    .line 708
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->L0()V

    .line 709
    .line 710
    .line 711
    return v1

    .line 712
    :cond_37
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->B0()F

    .line 713
    .line 714
    .line 715
    move-result v0

    .line 716
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 717
    .line 718
    .line 719
    move-result v0

    .line 720
    cmpl-float v0, v0, v3

    .line 721
    .line 722
    if-lez v0, :cond_38

    .line 723
    .line 724
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->t1:LX/e;

    .line 725
    .line 726
    iget-boolean v0, v0, LX/e;->e:Z

    .line 727
    .line 728
    if-nez v0, :cond_38

    .line 729
    .line 730
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->L0()V

    .line 731
    .line 732
    .line 733
    :cond_38
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 734
    .line 735
    .line 736
    move-result p1

    .line 737
    return p1

    .line 738
    :cond_39
    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 739
    .line 740
    .line 741
    move-result v0

    .line 742
    iput v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->i1:I

    .line 743
    .line 744
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 745
    .line 746
    .line 747
    move-result v0

    .line 748
    invoke-virtual {p0}, Landroid/view/View;->getTranslationX()F

    .line 749
    .line 750
    .line 751
    move-result v3

    .line 752
    add-float/2addr v3, v0

    .line 753
    iput v3, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->j1:F

    .line 754
    .line 755
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 756
    .line 757
    .line 758
    move-result v0

    .line 759
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 760
    .line 761
    .line 762
    move-result v3

    .line 763
    add-float/2addr v3, v0

    .line 764
    iput v3, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->k1:F

    .line 765
    .line 766
    iget v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->j1:F

    .line 767
    .line 768
    iput v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->l1:F

    .line 769
    .line 770
    iput v3, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->m1:F

    .line 771
    .line 772
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->q1:Z

    .line 773
    .line 774
    iput v4, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->r1:F

    .line 775
    .line 776
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->B0()F

    .line 777
    .line 778
    .line 779
    move-result v0

    .line 780
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 781
    .line 782
    .line 783
    move-result v2

    .line 784
    int-to-float v3, v5

    .line 785
    cmpl-float v2, v2, v3

    .line 786
    .line 787
    if-lez v2, :cond_3c

    .line 788
    .line 789
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->G0(F)Z

    .line 790
    .line 791
    .line 792
    move-result v2

    .line 793
    if-eqz v2, :cond_3c

    .line 794
    .line 795
    iget-object p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->t1:LX/e;

    .line 796
    .line 797
    invoke-virtual {p1}, LX/e;->b()V

    .line 798
    .line 799
    .line 800
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->w0()V

    .line 801
    .line 802
    .line 803
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->n1:Z

    .line 804
    .line 805
    cmpl-float p1, v0, v4

    .line 806
    .line 807
    if-lez p1, :cond_3a

    .line 808
    .line 809
    const/4 v6, 0x1

    .line 810
    :cond_3a
    iput v6, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->o1:I

    .line 811
    .line 812
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->C0()I

    .line 813
    .line 814
    .line 815
    move-result p1

    .line 816
    invoke-virtual {p0, p1, v0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->F0(IF)F

    .line 817
    .line 818
    .line 819
    move-result p1

    .line 820
    iput p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->p1:F

    .line 821
    .line 822
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 823
    .line 824
    .line 825
    move-result-object p1

    .line 826
    if-eqz p1, :cond_3b

    .line 827
    .line 828
    invoke-interface {p1, v1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 829
    .line 830
    .line 831
    :cond_3b
    :goto_e
    return v1

    .line 832
    :cond_3c
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 833
    .line 834
    .line 835
    move-result p1

    .line 836
    return p1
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

.method public setAdapter(Lr0/D;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr0/D;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->V0:Lr0/s;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, v1}, Lr0/s;->i(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iput-object v1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->V0:Lr0/s;

    .line 10
    .line 11
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Lr0/D;)V

    .line 12
    .line 13
    .line 14
    instance-of v0, p1, Lp3/g;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    new-instance v0, Lz3/a;

    .line 19
    .line 20
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->d1:Z

    .line 21
    .line 22
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->e1:Z

    .line 23
    .line 24
    invoke-direct {v0, p1, v1, v2}, Lz3/a;-><init>(Lr0/D;ZZ)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->U0:Lz3/a;

    .line 28
    .line 29
    new-instance p1, Lr0/s;

    .line 30
    .line 31
    invoke-direct {p1, v0}, Lr0/s;-><init>(Lr0/q;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, p0}, Lr0/s;->i(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->V0:Lr0/s;

    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    iput-object v1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->U0:Lz3/a;

    .line 41
    .line 42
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
    .line 108
.end method

.method public final setDampingRatio(F)V
    .locals 4

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->b1:F

    .line 2
    .line 3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->t1:LX/e;

    .line 4
    .line 5
    new-instance v1, LX/f;

    .line 6
    .line 7
    invoke-direct {v1}, LX/f;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    float-to-double v2, v2

    .line 12
    iput-wide v2, v1, LX/f;->i:D

    .line 13
    .line 14
    invoke-virtual {v1, p1}, LX/f;->a(F)V

    .line 15
    .line 16
    .line 17
    iget p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->c1:F

    .line 18
    .line 19
    invoke-virtual {v1, p1}, LX/f;->b(F)V

    .line 20
    .line 21
    .line 22
    iput-object v1, v0, LX/e;->j:LX/f;

    .line 23
    .line 24
    return-void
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

.method public final setFlingAnimationSize(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->Z0:F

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

.method public final setItemSwipeEnabled(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->e1:Z

    .line 2
    .line 3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->U0:Lz3/a;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput-boolean p1, v0, Lz3/a;->f:Z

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

.method public setLayoutManager(Lr0/L;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Lr0/L;)V

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    check-cast p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 9
    .line 10
    iget p1, p1, Landroidx/recyclerview/widget/LinearLayoutManager;->p:I

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setOrientation(Ljava/lang/Integer;)V

    .line 17
    .line 18
    .line 19
    :cond_0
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
.end method

.method public final setLongPressDragEnabled(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->d1:Z

    .line 2
    .line 3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->U0:Lz3/a;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput-boolean p1, v0, Lz3/a;->e:Z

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

.method public final setOnOverPullListener(Lz3/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->W0:Lz3/b;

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

.method public final setOnOverScrollListener(Ly3/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->X0:Ly3/d;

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

.method public final setOrientation(Ljava/lang/Integer;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->a1:Ljava/lang/Integer;

    .line 2
    .line 3
    invoke-static {v0, p1}, LI4/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    iput-object p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->a1:Ljava/lang/Integer;

    .line 11
    .line 12
    invoke-direct {p0, p1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setupDirection(Ljava/lang/Integer;)V

    .line 13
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final setOverscrollAnimationSize(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->Y0:F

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

.method public final setStiffness(F)V
    .locals 4

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->c1:F

    .line 2
    .line 3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->t1:LX/e;

    .line 4
    .line 5
    new-instance v1, LX/f;

    .line 6
    .line 7
    invoke-direct {v1}, LX/f;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    float-to-double v2, v2

    .line 12
    iput-wide v2, v1, LX/f;->i:D

    .line 13
    .line 14
    iget v2, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->b1:F

    .line 15
    .line 16
    invoke-virtual {v1, v2}, LX/f;->a(F)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, p1}, LX/f;->b(F)V

    .line 20
    .line 21
    .line 22
    iput-object v1, v0, LX/e;->j:LX/f;

    .line 23
    .line 24
    return-void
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

.method public final x0(Landroid/view/MotionEvent;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->s1:Landroid/view/VelocityTracker;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getTranslationX()F

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    const/4 v3, 0x0

    .line 15
    cmpg-float v4, v1, v3

    .line 16
    .line 17
    if-nez v4, :cond_1

    .line 18
    .line 19
    cmpg-float v3, v2, v3

    .line 20
    .line 21
    if-nez v3, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    invoke-static {p1}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1, v1, v2}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, p1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/view/MotionEvent;->recycle()V

    .line 38
    .line 39
    .line 40
    return-void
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
.end method

.method public final y0(F)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->H0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    cmpg-float v0, v0, p1

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p0, p1}, Landroid/view/View;->setTranslationY(F)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->J0()V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getTranslationX()F

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    cmpg-float v0, v0, p1

    .line 28
    .line 29
    if-nez v0, :cond_2

    .line 30
    .line 31
    return-void

    .line 32
    :cond_2
    invoke-virtual {p0, p1}, Landroid/view/View;->setTranslationX(F)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->J0()V

    .line 36
    .line 37
    .line 38
    return-void
    .line 39
.end method

.method public final z0(I)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->H0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroid/view/View;->canScrollVertically(I)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    invoke-virtual {p0, p1}, Landroid/view/View;->canScrollHorizontally(I)Z

    .line 13
    .line 14
    .line 15
    move-result p1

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
.end method
