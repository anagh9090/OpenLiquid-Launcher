.class public Lcom/anagh/openliquid/internal/BlurScreenLayout;
.super Lcom/anagh/openliquid/internal/InsertAbleFrameLayout;
.source "SourceFile"

# interfaces
.implements Lm3/i;


# static fields
.field public static T:Ljava/lang/Boolean;


# instance fields
.field public A:F

.field public B:F

.field public C:F

.field public D:F

.field public E:F

.field public F:F

.field public G:I

.field public final H:Lcom/anagh/openliquid/internal/p;

.field public volatile I:I

.field public J:Z

.field public volatile K:F

.field public L:Z

.field public M:F

.field public N:I

.field public O:F

.field public P:Z

.field public Q:Z

.field public R:Landroid/animation/ValueAnimator;

.field public S:Ljava/lang/ref/WeakReference;

.field public k:Z

.field public final l:Landroid/graphics/Paint;

.field public final m:Landroid/os/Handler;

.field public final n:Landroid/os/Handler;

.field public final o:F

.field public p:Z

.field public q:I

.field public r:Landroid/view/View;

.field public final s:Lcom/anagh/openliquid/internal/Launcher;

.field public t:Landroid/graphics/drawable/BitmapDrawable;

.field public u:Landroid/view/View;

.field public v:Z

.field public final w:[I

.field public final x:[I

.field public y:F

.field public z:F


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/anagh/openliquid/internal/InsertAbleFrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    const/4 p2, 0x0

    .line 5
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->k:Z

    .line 6
    .line 7
    const/4 v0, 0x2

    .line 8
    new-array v1, v0, [I

    .line 9
    .line 10
    iput-object v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->w:[I

    .line 11
    .line 12
    new-array v0, v0, [I

    .line 13
    .line 14
    iput-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->x:[I

    .line 15
    .line 16
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 17
    .line 18
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->y:F

    .line 19
    .line 20
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z:F

    .line 21
    .line 22
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->A:F

    .line 23
    .line 24
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->B:F

    .line 25
    .line 26
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->C:F

    .line 27
    .line 28
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->D:F

    .line 29
    .line 30
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->E:F

    .line 31
    .line 32
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->F:F

    .line 33
    .line 34
    const/4 v0, -0x1

    .line 35
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->G:I

    .line 36
    .line 37
    new-instance v1, Lcom/anagh/openliquid/internal/p;

    .line 38
    .line 39
    invoke-direct {v1, p0}, Lcom/anagh/openliquid/internal/p;-><init>(Lcom/anagh/openliquid/internal/BlurScreenLayout;)V

    .line 40
    .line 41
    .line 42
    iput-object v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->H:Lcom/anagh/openliquid/internal/p;

    .line 43
    .line 44
    const/high16 v1, -0x40800000    # -1.0f

    .line 45
    .line 46
    iput v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->K:F

    .line 47
    .line 48
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->L:Z

    .line 49
    .line 50
    const/4 v2, 0x0

    .line 51
    iput v2, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->M:F

    .line 52
    .line 53
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->N:I

    .line 54
    .line 55
    iput v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->O:F

    .line 56
    .line 57
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->P:Z

    .line 58
    .line 59
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->Q:Z

    .line 60
    .line 61
    :goto_0
    instance-of p2, p1, Landroid/content/ContextWrapper;

    .line 62
    .line 63
    if-eqz p2, :cond_2

    .line 64
    .line 65
    instance-of p2, p1, Lcom/anagh/openliquid/internal/Launcher;

    .line 66
    .line 67
    if-eqz p2, :cond_0

    .line 68
    .line 69
    check-cast p1, Lcom/anagh/openliquid/internal/Launcher;

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_0
    move-object p2, p1

    .line 73
    check-cast p2, Landroid/content/ContextWrapper;

    .line 74
    .line 75
    invoke-virtual {p2}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    if-ne p2, p1, :cond_1

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_1
    move-object p1, p2

    .line 83
    goto :goto_0

    .line 84
    :cond_2
    :goto_1
    instance-of p2, p1, Lcom/anagh/openliquid/internal/Launcher;

    .line 85
    .line 86
    if-eqz p2, :cond_3

    .line 87
    .line 88
    check-cast p1, Lcom/anagh/openliquid/internal/Launcher;

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_3
    const/4 p1, 0x0

    .line 92
    :goto_2
    iput-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 93
    .line 94
    new-instance p1, Landroid/os/Handler;

    .line 95
    .line 96
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 101
    .line 102
    .line 103
    iput-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->n:Landroid/os/Handler;

    .line 104
    .line 105
    new-instance p1, Landroid/os/Handler;

    .line 106
    .line 107
    sget-object p2, Lcom/anagh/openliquid/internal/LauncherModel;->A:Landroid/os/HandlerThread;

    .line 108
    .line 109
    invoke-virtual {p2}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 114
    .line 115
    .line 116
    iput-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->m:Landroid/os/Handler;

    .line 117
    .line 118
    new-instance p1, Landroid/graphics/Paint;

    .line 119
    .line 120
    const/4 p2, 0x1

    .line 121
    invoke-direct {p1, p2}, Landroid/graphics/Paint;-><init>(I)V

    .line 122
    .line 123
    .line 124
    iput-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->l:Landroid/graphics/Paint;

    .line 125
    .line 126
    const/high16 v0, -0x1000000

    .line 127
    .line 128
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 129
    .line 130
    .line 131
    sget-object v0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 132
    .line 133
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    const v0, 0x7f0b001e

    .line 141
    .line 142
    .line 143
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getInteger(I)I

    .line 144
    .line 145
    .line 146
    move-result p1

    .line 147
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    .line 148
    .line 149
    .line 150
    move-result p1

    .line 151
    const/high16 p2, 0x3f800000    # 1.0f

    .line 152
    .line 153
    int-to-float p1, p1

    .line 154
    div-float/2addr p2, p1

    .line 155
    iput p2, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->o:F

    .line 156
    .line 157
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
.end method

.method public static I(Ljava/util/ArrayList;Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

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

.method public static synthetic a(Lcom/anagh/openliquid/internal/BlurScreenLayout;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->setTargetApp(Landroid/view/View;)V

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->B(I)V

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

.method public static synthetic b(Lcom/anagh/openliquid/internal/BlurScreenLayout;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->l()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-direct {p0, v0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->setTargetApp(Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Landroid/view/View;->setAlpha(F)V

    .line 30
    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->P:Z

    .line 34
    .line 35
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->L:Z

    .line 36
    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    const/4 v0, 0x1

    .line 40
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->L:Z

    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->M:F

    .line 44
    .line 45
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->K:F

    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->p()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->D()V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_1
    iget v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->M:F

    .line 55
    .line 56
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->K:F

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
    .line 108
.end method

.method public static c(Lcom/anagh/openliquid/internal/BlurScreenLayout;Landroid/widget/FrameLayout;Lcom/anagh/openliquid/internal/k1;Landroid/view/View;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->setTargetApp(Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->k(I)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x1

    .line 16
    if-eqz v2, :cond_2

    .line 17
    .line 18
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 19
    .line 20
    const/16 v4, 0x21

    .line 21
    .line 22
    if-ge v2, v4, :cond_1

    .line 23
    .line 24
    sget-boolean v2, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 25
    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-static {}, Lw3/P;->f()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-lez v2, :cond_1

    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-lez v2, :cond_1

    .line 47
    .line 48
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    iget-boolean v5, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->k:Z

    .line 57
    .line 58
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->k:Z

    .line 59
    .line 60
    :try_start_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->C()Landroid/graphics/Bitmap;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    const/high16 v6, -0x40800000    # -1.0f

    .line 65
    .line 66
    invoke-static {v0, p1, p3, v3, v6}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->m(Lcom/anagh/openliquid/internal/DragLayer;Landroid/widget/FrameLayout;Landroid/view/View;Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;

    .line 67
    .line 68
    .line 69
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    iput-boolean v5, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->k:Z

    .line 71
    .line 72
    invoke-static {p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 73
    .line 74
    .line 75
    move-result p3

    .line 76
    if-eqz p3, :cond_0

    .line 77
    .line 78
    iget-object p2, p2, Lcom/anagh/openliquid/internal/k1;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 79
    .line 80
    invoke-static {p2, p1, v2, v4}, Lcom/anagh/openliquid/internal/Launcher;->j(Lcom/anagh/openliquid/internal/Launcher;Landroid/graphics/Bitmap;II)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_0
    invoke-static {p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :catchall_0
    move-exception p1

    .line 89
    iput-boolean v5, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->k:Z

    .line 90
    .line 91
    throw p1

    .line 92
    :cond_1
    :goto_0
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->B(I)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_2
    if-eqz v0, :cond_8

    .line 97
    .line 98
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    if-lez p1, :cond_8

    .line 103
    .line 104
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    if-gtz p1, :cond_3

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_3
    iget p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I:I

    .line 112
    .line 113
    add-int/2addr p1, v3

    .line 114
    iput p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I:I

    .line 115
    .line 116
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->J:Z

    .line 117
    .line 118
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    invoke-virtual {p0, v0, p3}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->o(Lcom/anagh/openliquid/internal/DragLayer;Landroid/view/View;)Landroid/graphics/Bitmap;

    .line 127
    .line 128
    .line 129
    move-result-object p3

    .line 130
    invoke-static {p3}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    const/4 v4, 0x0

    .line 135
    if-nez v0, :cond_4

    .line 136
    .line 137
    invoke-static {p3}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 138
    .line 139
    .line 140
    iput-boolean v4, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->J:Z

    .line 141
    .line 142
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->B(I)V

    .line 143
    .line 144
    .line 145
    return-void

    .line 146
    :cond_4
    new-instance v0, Lcom/anagh/openliquid/internal/C;

    .line 147
    .line 148
    const/16 v1, 0x8

    .line 149
    .line 150
    invoke-direct {v0, p3, v1, v2, v3}, Lcom/anagh/openliquid/internal/C;-><init>(Landroid/graphics/Bitmap;III)V

    .line 151
    .line 152
    .line 153
    sget-boolean v1, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 154
    .line 155
    if-eqz v1, :cond_6

    .line 156
    .line 157
    invoke-static {}, Lw3/P;->f()Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    if-eqz v1, :cond_6

    .line 162
    .line 163
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->C()Landroid/graphics/Bitmap;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-virtual {p0, p1, v0, v1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->j(ILcom/anagh/openliquid/internal/C;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-static {v1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 172
    .line 173
    .line 174
    move-result v5

    .line 175
    if-eqz v5, :cond_5

    .line 176
    .line 177
    iget-object p2, p2, Lcom/anagh/openliquid/internal/k1;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 178
    .line 179
    invoke-static {p2, v1, v2, v3}, Lcom/anagh/openliquid/internal/Launcher;->j(Lcom/anagh/openliquid/internal/Launcher;Landroid/graphics/Bitmap;II)V

    .line 180
    .line 181
    .line 182
    goto :goto_1

    .line 183
    :cond_5
    invoke-static {v1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 184
    .line 185
    .line 186
    :cond_6
    :goto_1
    iget-object p2, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->m:Landroid/os/Handler;

    .line 187
    .line 188
    new-instance v1, Lcom/anagh/openliquid/internal/v;

    .line 189
    .line 190
    const/4 v2, 0x0

    .line 191
    invoke-direct {v1, p0, p1, v0, v2}, Lcom/anagh/openliquid/internal/v;-><init>(Lcom/anagh/openliquid/internal/BlurScreenLayout;ILcom/anagh/openliquid/internal/C;I)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {p2, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 195
    .line 196
    .line 197
    move-result p1

    .line 198
    if-nez p1, :cond_7

    .line 199
    .line 200
    invoke-static {p3}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 201
    .line 202
    .line 203
    iput-boolean v4, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->J:Z

    .line 204
    .line 205
    :cond_7
    return-void

    .line 206
    :cond_8
    :goto_2
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->B(I)V

    .line 207
    .line 208
    .line 209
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

.method public static m(Lcom/anagh/openliquid/internal/DragLayer;Landroid/widget/FrameLayout;Landroid/view/View;Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;
    .locals 18

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getHeight()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-lez v0, :cond_0

    .line 14
    .line 15
    if-gtz v3, :cond_1

    .line 16
    .line 17
    :cond_0
    :goto_0
    const/16 v16, 0x0

    .line 18
    .line 19
    goto/16 :goto_13

    .line 20
    .line 21
    :cond_1
    const/4 v5, 0x4

    .line 22
    const/4 v6, 0x2

    .line 23
    const/4 v7, 0x0

    .line 24
    const/4 v8, 0x1

    .line 25
    const/4 v9, 0x0

    .line 26
    cmpg-float v10, p4, v7

    .line 27
    .line 28
    if-gez v10, :cond_2

    .line 29
    .line 30
    const/16 v10, 0x8

    .line 31
    .line 32
    const/4 v11, 0x3

    .line 33
    goto :goto_1

    .line 34
    :cond_2
    const/high16 v10, 0x3f000000    # 0.5f

    .line 35
    .line 36
    cmpg-float v10, p4, v10

    .line 37
    .line 38
    if-gtz v10, :cond_3

    .line 39
    .line 40
    invoke-static {v0, v3}, Ljava/lang/Math;->min(II)I

    .line 41
    .line 42
    .line 43
    move-result v10

    .line 44
    int-to-float v10, v10

    .line 45
    const/high16 v11, 0x43d20000    # 420.0f

    .line 46
    .line 47
    div-float/2addr v10, v11

    .line 48
    float-to-double v10, v10

    .line 49
    invoke-static {v10, v11}, Ljava/lang/Math;->ceil(D)D

    .line 50
    .line 51
    .line 52
    move-result-wide v10

    .line 53
    double-to-int v10, v10

    .line 54
    invoke-static {v6, v10}, Ljava/lang/Math;->max(II)I

    .line 55
    .line 56
    .line 57
    move-result v10

    .line 58
    const/4 v11, 0x0

    .line 59
    goto :goto_1

    .line 60
    :cond_3
    const/high16 v10, 0x40800000    # 4.0f

    .line 61
    .line 62
    div-float v10, p4, v10

    .line 63
    .line 64
    invoke-static {v10}, Ljava/lang/Math;->round(F)I

    .line 65
    .line 66
    .line 67
    move-result v10

    .line 68
    const/16 v11, 0x19

    .line 69
    .line 70
    invoke-static {v11, v10}, Ljava/lang/Math;->min(II)I

    .line 71
    .line 72
    .line 73
    move-result v10

    .line 74
    invoke-static {v8, v10}, Ljava/lang/Math;->max(II)I

    .line 75
    .line 76
    .line 77
    move-result v11

    .line 78
    const/4 v10, 0x4

    .line 79
    :goto_1
    div-int v12, v0, v10

    .line 80
    .line 81
    invoke-static {v6, v12}, Ljava/lang/Math;->max(II)I

    .line 82
    .line 83
    .line 84
    move-result v12

    .line 85
    div-int v10, v3, v10

    .line 86
    .line 87
    invoke-static {v6, v10}, Ljava/lang/Math;->max(II)I

    .line 88
    .line 89
    .line 90
    move-result v6

    .line 91
    if-eqz v1, :cond_5

    .line 92
    .line 93
    instance-of v10, v1, Lm3/i;

    .line 94
    .line 95
    if-eqz v10, :cond_4

    .line 96
    .line 97
    move-object v10, v1

    .line 98
    check-cast v10, Lm3/i;

    .line 99
    .line 100
    invoke-interface {v10, v8}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 101
    .line 102
    .line 103
    const/4 v10, 0x0

    .line 104
    const/4 v13, 0x1

    .line 105
    goto :goto_3

    .line 106
    :cond_4
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 107
    .line 108
    .line 109
    move-result v10

    .line 110
    invoke-virtual {v1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 111
    .line 112
    .line 113
    :goto_2
    const/4 v13, 0x0

    .line 114
    goto :goto_3

    .line 115
    :cond_5
    const/4 v10, 0x0

    .line 116
    goto :goto_2

    .line 117
    :goto_3
    if-eqz v2, :cond_7

    .line 118
    .line 119
    if-eq v2, v1, :cond_7

    .line 120
    .line 121
    instance-of v14, v2, Lm3/i;

    .line 122
    .line 123
    if-eqz v14, :cond_6

    .line 124
    .line 125
    move-object v5, v2

    .line 126
    check-cast v5, Lm3/i;

    .line 127
    .line 128
    invoke-interface {v5, v8}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 129
    .line 130
    .line 131
    const/4 v5, 0x0

    .line 132
    goto :goto_5

    .line 133
    :cond_6
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 134
    .line 135
    .line 136
    move-result v8

    .line 137
    invoke-virtual {v2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 138
    .line 139
    .line 140
    move v5, v8

    .line 141
    :goto_4
    const/4 v8, 0x0

    .line 142
    goto :goto_5

    .line 143
    :cond_7
    const/4 v5, 0x0

    .line 144
    goto :goto_4

    .line 145
    :goto_5
    :try_start_0
    sget-object v14, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 146
    .line 147
    invoke-static {v12, v6, v14}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 148
    .line 149
    .line 150
    move-result-object v14
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_5

    .line 151
    :try_start_1
    new-instance v15, Landroid/graphics/Canvas;

    .line 152
    .line 153
    invoke-direct {v15, v14}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 154
    .line 155
    .line 156
    invoke-static/range {p3 .. p3}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 157
    .line 158
    .line 159
    move-result v16

    .line 160
    if-eqz v16, :cond_8

    .line 161
    .line 162
    new-instance v4, Landroid/graphics/Rect;

    .line 163
    .line 164
    invoke-virtual/range {p3 .. p3}, Landroid/graphics/Bitmap;->getWidth()I

    .line 165
    .line 166
    .line 167
    move-result v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 168
    move/from16 p4, v8

    .line 169
    .line 170
    :try_start_2
    invoke-virtual/range {p3 .. p3}, Landroid/graphics/Bitmap;->getHeight()I

    .line 171
    .line 172
    .line 173
    move-result v8

    .line 174
    invoke-direct {v4, v9, v9, v7, v8}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 175
    .line 176
    .line 177
    new-instance v7, Landroid/graphics/RectF;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 178
    .line 179
    int-to-float v8, v12

    .line 180
    int-to-float v9, v6

    .line 181
    move/from16 v17, v13

    .line 182
    .line 183
    const/4 v13, 0x0

    .line 184
    :try_start_3
    invoke-direct {v7, v13, v13, v8, v9}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 185
    .line 186
    .line 187
    move-object/from16 v8, p3

    .line 188
    .line 189
    const/4 v9, 0x0

    .line 190
    invoke-virtual {v15, v8, v4, v7, v9}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 191
    .line 192
    .line 193
    goto :goto_8

    .line 194
    :catchall_0
    move-exception v0

    .line 195
    :goto_6
    const/4 v9, 0x0

    .line 196
    goto/16 :goto_f

    .line 197
    .line 198
    :catchall_1
    move-exception v0

    .line 199
    :goto_7
    move/from16 v17, v13

    .line 200
    .line 201
    goto :goto_6

    .line 202
    :catchall_2
    move-exception v0

    .line 203
    move/from16 p4, v8

    .line 204
    .line 205
    goto :goto_7

    .line 206
    :cond_8
    move/from16 p4, v8

    .line 207
    .line 208
    move/from16 v17, v13

    .line 209
    .line 210
    :goto_8
    int-to-float v4, v12

    .line 211
    int-to-float v0, v0

    .line 212
    div-float/2addr v4, v0

    .line 213
    int-to-float v0, v6

    .line 214
    int-to-float v3, v3

    .line 215
    div-float/2addr v0, v3

    .line 216
    invoke-virtual {v15, v4, v0}, Landroid/graphics/Canvas;->scale(FF)V

    .line 217
    .line 218
    .line 219
    move-object/from16 v0, p0

    .line 220
    .line 221
    invoke-virtual {v0, v15}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 222
    .line 223
    .line 224
    if-gtz v11, :cond_e

    .line 225
    .line 226
    if-lez v11, :cond_9

    .line 227
    .line 228
    if-eqz v14, :cond_9

    .line 229
    .line 230
    invoke-static {v14}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 231
    .line 232
    .line 233
    :cond_9
    if-eqz v1, :cond_b

    .line 234
    .line 235
    if-eqz v17, :cond_a

    .line 236
    .line 237
    move-object v0, v1

    .line 238
    check-cast v0, Lm3/i;

    .line 239
    .line 240
    const/4 v3, 0x0

    .line 241
    invoke-interface {v0, v3}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 242
    .line 243
    .line 244
    goto :goto_9

    .line 245
    :cond_a
    const/4 v3, 0x0

    .line 246
    invoke-virtual {v1, v10}, Landroid/view/View;->setVisibility(I)V

    .line 247
    .line 248
    .line 249
    goto :goto_9

    .line 250
    :cond_b
    const/4 v3, 0x0

    .line 251
    :goto_9
    if-eqz v2, :cond_d

    .line 252
    .line 253
    if-eq v2, v1, :cond_d

    .line 254
    .line 255
    if-eqz p4, :cond_c

    .line 256
    .line 257
    move-object v0, v2

    .line 258
    check-cast v0, Lm3/i;

    .line 259
    .line 260
    invoke-interface {v0, v3}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 261
    .line 262
    .line 263
    return-object v14

    .line 264
    :cond_c
    invoke-virtual {v2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 265
    .line 266
    .line 267
    :cond_d
    return-object v14

    .line 268
    :cond_e
    :try_start_4
    sget-object v0, Lcom/google/android/renderscript/Toolkit;->INSTANCE:Lcom/google/android/renderscript/Toolkit;

    .line 269
    .line 270
    invoke-virtual {v0, v14, v11}, Lcom/google/android/renderscript/Toolkit;->blur(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 271
    .line 272
    .line 273
    move-result-object v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 274
    :goto_a
    move-object v9, v0

    .line 275
    goto :goto_b

    .line 276
    :catchall_3
    int-to-float v0, v11

    .line 277
    :try_start_5
    invoke-static {v14, v12, v6, v0}, Lcom/bumptech/glide/d;->O(Landroid/graphics/Bitmap;IIF)Landroid/graphics/Bitmap;

    .line 278
    .line 279
    .line 280
    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 281
    goto :goto_a

    .line 282
    :goto_b
    :try_start_6
    invoke-static {v9}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 283
    .line 284
    .line 285
    move-result v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 286
    if-eqz v0, :cond_f

    .line 287
    .line 288
    move-object v4, v9

    .line 289
    goto :goto_c

    .line 290
    :cond_f
    const/4 v4, 0x0

    .line 291
    :goto_c
    if-lez v11, :cond_10

    .line 292
    .line 293
    if-eq v14, v9, :cond_10

    .line 294
    .line 295
    invoke-static {v14}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 296
    .line 297
    .line 298
    :cond_10
    if-eqz v1, :cond_12

    .line 299
    .line 300
    if-eqz v17, :cond_11

    .line 301
    .line 302
    move-object v0, v1

    .line 303
    check-cast v0, Lm3/i;

    .line 304
    .line 305
    const/4 v3, 0x0

    .line 306
    invoke-interface {v0, v3}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 307
    .line 308
    .line 309
    goto :goto_d

    .line 310
    :cond_11
    const/4 v3, 0x0

    .line 311
    invoke-virtual {v1, v10}, Landroid/view/View;->setVisibility(I)V

    .line 312
    .line 313
    .line 314
    goto :goto_d

    .line 315
    :cond_12
    const/4 v3, 0x0

    .line 316
    :goto_d
    if-eqz v2, :cond_14

    .line 317
    .line 318
    if-eq v2, v1, :cond_14

    .line 319
    .line 320
    if-eqz p4, :cond_13

    .line 321
    .line 322
    move-object v0, v2

    .line 323
    check-cast v0, Lm3/i;

    .line 324
    .line 325
    invoke-interface {v0, v3}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 326
    .line 327
    .line 328
    goto :goto_e

    .line 329
    :cond_13
    invoke-virtual {v2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 330
    .line 331
    .line 332
    :cond_14
    :goto_e
    return-object v4

    .line 333
    :catchall_4
    move-exception v0

    .line 334
    goto :goto_f

    .line 335
    :catchall_5
    move-exception v0

    .line 336
    move/from16 p4, v8

    .line 337
    .line 338
    move/from16 v17, v13

    .line 339
    .line 340
    const/4 v9, 0x0

    .line 341
    const/4 v14, 0x0

    .line 342
    :goto_f
    :try_start_7
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    invoke-static {v9}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    .line 346
    .line 347
    .line 348
    if-lez v11, :cond_15

    .line 349
    .line 350
    if-eq v14, v9, :cond_15

    .line 351
    .line 352
    invoke-static {v14}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 353
    .line 354
    .line 355
    :cond_15
    if-eqz v1, :cond_17

    .line 356
    .line 357
    if-eqz v17, :cond_16

    .line 358
    .line 359
    move-object v0, v1

    .line 360
    check-cast v0, Lm3/i;

    .line 361
    .line 362
    const/4 v3, 0x0

    .line 363
    invoke-interface {v0, v3}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 364
    .line 365
    .line 366
    goto :goto_10

    .line 367
    :cond_16
    const/4 v3, 0x0

    .line 368
    invoke-virtual {v1, v10}, Landroid/view/View;->setVisibility(I)V

    .line 369
    .line 370
    .line 371
    goto :goto_10

    .line 372
    :cond_17
    const/4 v3, 0x0

    .line 373
    :goto_10
    if-eqz v2, :cond_0

    .line 374
    .line 375
    if-eq v2, v1, :cond_0

    .line 376
    .line 377
    if-eqz p4, :cond_18

    .line 378
    .line 379
    move-object v0, v2

    .line 380
    check-cast v0, Lm3/i;

    .line 381
    .line 382
    invoke-interface {v0, v3}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 383
    .line 384
    .line 385
    goto/16 :goto_0

    .line 386
    .line 387
    :cond_18
    invoke-virtual {v2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 388
    .line 389
    .line 390
    goto/16 :goto_0

    .line 391
    .line 392
    :catchall_6
    move-exception v0

    .line 393
    if-lez v11, :cond_19

    .line 394
    .line 395
    if-eq v14, v9, :cond_19

    .line 396
    .line 397
    invoke-static {v14}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 398
    .line 399
    .line 400
    :cond_19
    if-eqz v1, :cond_1b

    .line 401
    .line 402
    if-eqz v17, :cond_1a

    .line 403
    .line 404
    move-object v3, v1

    .line 405
    check-cast v3, Lm3/i;

    .line 406
    .line 407
    const/4 v4, 0x0

    .line 408
    invoke-interface {v3, v4}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 409
    .line 410
    .line 411
    goto :goto_11

    .line 412
    :cond_1a
    const/4 v4, 0x0

    .line 413
    invoke-virtual {v1, v10}, Landroid/view/View;->setVisibility(I)V

    .line 414
    .line 415
    .line 416
    goto :goto_11

    .line 417
    :cond_1b
    const/4 v4, 0x0

    .line 418
    :goto_11
    if-eqz v2, :cond_1d

    .line 419
    .line 420
    if-eq v2, v1, :cond_1d

    .line 421
    .line 422
    if-eqz p4, :cond_1c

    .line 423
    .line 424
    move-object v1, v2

    .line 425
    check-cast v1, Lm3/i;

    .line 426
    .line 427
    invoke-interface {v1, v4}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 428
    .line 429
    .line 430
    goto :goto_12

    .line 431
    :cond_1c
    invoke-virtual {v2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 432
    .line 433
    .line 434
    :cond_1d
    :goto_12
    throw v0

    .line 435
    :goto_13
    return-object v16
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

.method public static q(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 4

    .line 1
    invoke-static {p0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 16
    .line 17
    const/16 v3, 0x1a

    .line 18
    .line 19
    if-lt v2, v3, :cond_1

    .line 20
    .line 21
    invoke-static {}, LD/l;->g()Landroid/graphics/Bitmap$Config;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    if-ne v0, v2, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    sget-object v2, Landroid/graphics/Bitmap$Config;->ALPHA_8:Landroid/graphics/Bitmap$Config;

    .line 29
    .line 30
    if-ne v0, v2, :cond_3

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception p0

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    :goto_0
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 36
    .line 37
    :cond_3
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    invoke-static {v2, v3, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    new-instance v2, Landroid/graphics/Canvas;

    .line 50
    .line 51
    invoke-direct {v2, v0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 52
    .line 53
    .line 54
    const/4 v3, 0x0

    .line 55
    invoke-virtual {v2, p0, v3, v3, v1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    .line 57
    .line 58
    return-object v0

    .line 59
    :goto_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    return-object v1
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

.method private setTargetApp(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 2
    .line 3
    if-eq v0, p1, :cond_2

    .line 4
    .line 5
    iget-object v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->H:Lcom/anagh/openliquid/internal/p;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v:Z

    .line 22
    .line 23
    :cond_0
    iput-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 24
    .line 25
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 26
    .line 27
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->y:F

    .line 28
    .line 29
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z:F

    .line 30
    .line 31
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->A:F

    .line 32
    .line 33
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->B:F

    .line 34
    .line 35
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->C:F

    .line 36
    .line 37
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->D:F

    .line 38
    .line 39
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->E:F

    .line 40
    .line 41
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->F:F

    .line 42
    .line 43
    const/4 v0, -0x1

    .line 44
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->G:I

    .line 45
    .line 46
    if-eqz p1, :cond_1

    .line 47
    .line 48
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_1

    .line 53
    .line 54
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1, v1}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 59
    .line 60
    .line 61
    const/4 p1, 0x1

    .line 62
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v:Z

    .line 63
    .line 64
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 65
    .line 66
    .line 67
    :cond_2
    return-void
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

.method public static u()Z
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-ge v0, v1, :cond_0

    .line 7
    .line 8
    return v2

    .line 9
    :cond_0
    sget-object v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->T:Ljava/lang/Boolean;

    .line 10
    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    :try_start_0
    sget-object v0, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 14
    .line 15
    invoke-static {}, Lcom/google/android/gms/internal/ads/LD;->d()Landroid/graphics/RenderEffect;

    .line 16
    .line 17
    .line 18
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    :catchall_0
    :cond_1
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sput-object v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->T:Ljava/lang/Boolean;

    .line 27
    .line 28
    :cond_2
    sget-object v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->T:Ljava/lang/Boolean;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    return v0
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

.method public static v(Landroid/graphics/Bitmap;)Z
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-lez v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-lez p0, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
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

.method public static x(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 9

    .line 1
    sget-object v0, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-eqz p0, :cond_4

    .line 15
    .line 16
    invoke-static {p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->q(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_0
    invoke-static {p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    invoke-static {p0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->q(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_1
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-lez v1, :cond_4

    .line 41
    .line 42
    if-gtz v3, :cond_2

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    if-eqz v0, :cond_3

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_3
    :try_start_0
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 49
    .line 50
    :goto_0
    invoke-static {v1, v3, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 51
    .line 52
    .line 53
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 54
    :try_start_1
    new-instance v4, Landroid/graphics/Canvas;

    .line 55
    .line 56
    invoke-direct {v4, v0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 57
    .line 58
    .line 59
    new-instance v5, Landroid/graphics/Rect;

    .line 60
    .line 61
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 62
    .line 63
    .line 64
    move-result v6

    .line 65
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    const/4 v8, 0x0

    .line 70
    invoke-direct {v5, v8, v8, v6, v7}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 71
    .line 72
    .line 73
    new-instance v6, Landroid/graphics/RectF;

    .line 74
    .line 75
    int-to-float v1, v1

    .line 76
    int-to-float v3, v3

    .line 77
    const/4 v7, 0x0

    .line 78
    invoke-direct {v6, v7, v7, v1, v3}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v4, p0, v5, v6, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v4, p1, v7, v7, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 85
    .line 86
    .line 87
    return-object v0

    .line 88
    :catchall_0
    move-exception p0

    .line 89
    move-object v2, v0

    .line 90
    goto :goto_1

    .line 91
    :catchall_1
    move-exception p0

    .line 92
    :goto_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    invoke-static {v2}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 96
    .line 97
    .line 98
    invoke-static {p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->q(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    return-object p0

    .line 103
    :cond_4
    :goto_2
    return-object v2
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

.method public static y(F)I
    .locals 1

    .line 1
    const v0, 0x3c75c28f    # 0.015f

    .line 2
    .line 3
    .line 4
    cmpg-float v0, p0, v0

    .line 5
    .line 6
    if-gtz v0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return p0

    .line 10
    :cond_0
    invoke-static {p0}, Lm3/n;->b(F)F

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    const/high16 v0, 0x41c00000    # 24.0f

    .line 15
    .line 16
    mul-float p0, p0, v0

    .line 17
    .line 18
    const/high16 v0, 0x3f000000    # 0.5f

    .line 19
    .line 20
    mul-float p0, p0, v0

    .line 21
    .line 22
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    mul-int/lit8 p0, p0, 0x2

    .line 27
    .line 28
    const/16 v0, 0x18

    .line 29
    .line 30
    invoke-static {v0, p0}, Ljava/lang/Math;->min(II)I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    return p0
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public static z(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->recycle()V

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


# virtual methods
.method public final A(Z)V
    .locals 4

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s()V

    .line 4
    .line 5
    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->l()V

    .line 7
    .line 8
    .line 9
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->L:Z

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    if-eqz p1, :cond_6

    .line 13
    .line 14
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getBlurBackground()Lcom/anagh/openliquid/internal/BlurScreenLayout;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    move-object p1, v0

    .line 24
    :goto_0
    const/4 v1, 0x0

    .line 25
    const/4 v2, 0x0

    .line 26
    if-eqz p1, :cond_5

    .line 27
    .line 28
    if-eq p1, p0, :cond_5

    .line 29
    .line 30
    iget-boolean p1, p1, Lcom/anagh/openliquid/internal/BlurScreenLayout;->L:Z

    .line 31
    .line 32
    if-eqz p1, :cond_5

    .line 33
    .line 34
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->isOpeningFolder()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_5

    .line 41
    .line 42
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/DragLayer;->hasOverlayUnderlyingFolder()Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_2

    .line 55
    .line 56
    invoke-virtual {p1, v2}, Lcom/anagh/openliquid/internal/DragLayer;->setOverlayFolderBlurProgress(F)V

    .line 57
    .line 58
    .line 59
    :cond_2
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->S:Ljava/lang/ref/WeakReference;

    .line 60
    .line 61
    if-eqz p1, :cond_3

    .line 62
    .line 63
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    check-cast p1, Landroid/view/View;

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_3
    move-object p1, v0

    .line 71
    :goto_1
    if-eqz p1, :cond_4

    .line 72
    .line 73
    invoke-static {}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u()Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-eqz v3, :cond_4

    .line 78
    .line 79
    sget-object v3, Lw3/E;->a:Landroid/util/SparseArray;

    .line 80
    .line 81
    invoke-static {p1}, Lcom/anagh/openliquid/internal/c3;->j(Landroid/view/View;)V

    .line 82
    .line 83
    .line 84
    :cond_4
    iput-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->S:Ljava/lang/ref/WeakReference;

    .line 85
    .line 86
    iput v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->N:I

    .line 87
    .line 88
    iput v2, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->O:F

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_5
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->p()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->D()V

    .line 95
    .line 96
    .line 97
    :goto_2
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->L:Z

    .line 98
    .line 99
    iput v2, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->M:F

    .line 100
    .line 101
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->P:Z

    .line 102
    .line 103
    :cond_6
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 108
    .line 109
    .line 110
    iput-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->t:Landroid/graphics/drawable/BitmapDrawable;

    .line 111
    .line 112
    const/high16 p1, -0x40800000    # -1.0f

    .line 113
    .line 114
    iput p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->K:F

    .line 115
    .line 116
    invoke-direct {p0, v0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->setTargetApp(Landroid/view/View;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 120
    .line 121
    .line 122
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
.end method

.method public final B(I)V
    .locals 14

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 5
    .line 6
    if-nez v3, :cond_0

    .line 7
    .line 8
    :goto_0
    move-object v5, p0

    .line 9
    goto/16 :goto_4

    .line 10
    .line 11
    :cond_0
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Launcher;->isOpeningFolder()Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-eqz v3, :cond_1

    .line 16
    .line 17
    iget-object v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 18
    .line 19
    iget-boolean v3, v3, Lcom/anagh/openliquid/internal/Launcher;->showingFloatingMenu:Z

    .line 20
    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    const/4 v9, 0x1

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    const/4 v9, 0x0

    .line 26
    :goto_1
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->k(I)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    const/4 v4, 0x0

    .line 31
    if-eqz v3, :cond_9

    .line 32
    .line 33
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 34
    .line 35
    if-nez p1, :cond_2

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->l()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-eqz p1, :cond_3

    .line 49
    .line 50
    invoke-virtual {p0, v4}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 51
    .line 52
    .line 53
    :cond_3
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->L:Z

    .line 54
    .line 55
    iput-boolean v9, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->P:Z

    .line 56
    .line 57
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 65
    .line 66
    if-eqz p1, :cond_4

    .line 67
    .line 68
    invoke-virtual {p0, v2}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 69
    .line 70
    .line 71
    :cond_4
    const/high16 p1, 0x3f800000    # 1.0f

    .line 72
    .line 73
    invoke-virtual {p0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 74
    .line 75
    .line 76
    iget v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->K:F

    .line 77
    .line 78
    const/4 v4, 0x0

    .line 79
    cmpl-float v3, v3, v4

    .line 80
    .line 81
    if-ltz v3, :cond_5

    .line 82
    .line 83
    iget p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->K:F

    .line 84
    .line 85
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->g(F)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :cond_5
    iget-object v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 90
    .line 91
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    const v5, 0x3d4ccccd    # 0.05f

    .line 96
    .line 97
    .line 98
    if-eqz v9, :cond_6

    .line 99
    .line 100
    if-eqz v3, :cond_6

    .line 101
    .line 102
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/DragLayer;->isFolderBackdropCaptureEnabled()Z

    .line 103
    .line 104
    .line 105
    move-result v6

    .line 106
    if-eqz v6, :cond_6

    .line 107
    .line 108
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/DragLayer;->hasOverlayUnderlyingFolder()Z

    .line 109
    .line 110
    .line 111
    move-result v6

    .line 112
    if-eqz v6, :cond_6

    .line 113
    .line 114
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/DragLayer;->getOverlayFolderBlurProgress()F

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    invoke-static {v5, v3}, Ljava/lang/Math;->max(FF)F

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    goto :goto_2

    .line 123
    :cond_6
    if-eqz v9, :cond_7

    .line 124
    .line 125
    iget-object v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 126
    .line 127
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Launcher;->getBlurBackground()Lcom/anagh/openliquid/internal/BlurScreenLayout;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    if-eqz v3, :cond_7

    .line 132
    .line 133
    if-eq v3, p0, :cond_7

    .line 134
    .line 135
    iget-boolean v6, v3, Lcom/anagh/openliquid/internal/BlurScreenLayout;->L:Z

    .line 136
    .line 137
    if-eqz v6, :cond_7

    .line 138
    .line 139
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->getRenderEffectProgress()F

    .line 140
    .line 141
    .line 142
    move-result v4

    .line 143
    :cond_7
    iget v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->M:F

    .line 144
    .line 145
    invoke-static {v5, v3}, Ljava/lang/Math;->max(FF)F

    .line 146
    .line 147
    .line 148
    move-result v3

    .line 149
    invoke-static {v3, v4}, Ljava/lang/Math;->max(FF)F

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    :goto_2
    invoke-virtual {p0, v3}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->g(F)V

    .line 154
    .line 155
    .line 156
    const v4, 0x3f7fbe77    # 0.999f

    .line 157
    .line 158
    .line 159
    cmpl-float v4, v3, v4

    .line 160
    .line 161
    if-ltz v4, :cond_8

    .line 162
    .line 163
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->g(F)V

    .line 164
    .line 165
    .line 166
    return-void

    .line 167
    :cond_8
    sub-float/2addr p1, v3

    .line 168
    new-array v0, v0, [F

    .line 169
    .line 170
    fill-array-data v0, :array_0

    .line 171
    .line 172
    .line 173
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    iput-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->R:Landroid/animation/ValueAnimator;

    .line 178
    .line 179
    const-wide/16 v4, 0x10c

    .line 180
    .line 181
    invoke-virtual {v0, v4, v5}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 182
    .line 183
    .line 184
    new-instance v4, Landroid/view/animation/DecelerateInterpolator;

    .line 185
    .line 186
    invoke-direct {v4}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v0, v4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 190
    .line 191
    .line 192
    new-instance v4, Lcom/anagh/openliquid/internal/q;

    .line 193
    .line 194
    invoke-direct {v4, p0, v3, p1, v2}, Lcom/anagh/openliquid/internal/q;-><init>(Ljava/lang/Object;FFI)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v0, v4}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 198
    .line 199
    .line 200
    new-instance p1, LH2/c;

    .line 201
    .line 202
    invoke-direct {p1, v1, p0}, LH2/c;-><init>(ILjava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v0, p1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    .line 209
    .line 210
    .line 211
    return-void

    .line 212
    :cond_9
    iget v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I:I

    .line 213
    .line 214
    add-int/lit8 v6, v3, 0x1

    .line 215
    .line 216
    iput v6, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I:I

    .line 217
    .line 218
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->J:Z

    .line 219
    .line 220
    iget-object v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 221
    .line 222
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 223
    .line 224
    .line 225
    move-result-object v12

    .line 226
    if-eqz v12, :cond_a

    .line 227
    .line 228
    invoke-virtual {v12}, Landroid/view/View;->getWidth()I

    .line 229
    .line 230
    .line 231
    move-result v3

    .line 232
    if-lez v3, :cond_a

    .line 233
    .line 234
    invoke-virtual {v12}, Landroid/view/View;->getHeight()I

    .line 235
    .line 236
    .line 237
    move-result v3

    .line 238
    if-gtz v3, :cond_b

    .line 239
    .line 240
    :cond_a
    move-object v5, p0

    .line 241
    goto/16 :goto_6

    .line 242
    .line 243
    :cond_b
    iget v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I:I

    .line 244
    .line 245
    if-eq v6, v3, :cond_c

    .line 246
    .line 247
    goto/16 :goto_0

    .line 248
    .line 249
    :cond_c
    invoke-virtual {v12}, Landroid/view/View;->getWidth()I

    .line 250
    .line 251
    .line 252
    move-result v3

    .line 253
    invoke-virtual {v12}, Landroid/view/View;->getHeight()I

    .line 254
    .line 255
    .line 256
    move-result v5

    .line 257
    invoke-virtual {p0, v12, v4}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->o(Lcom/anagh/openliquid/internal/DragLayer;Landroid/view/View;)Landroid/graphics/Bitmap;

    .line 258
    .line 259
    .line 260
    move-result-object v4

    .line 261
    invoke-static {v4}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 262
    .line 263
    .line 264
    move-result v7

    .line 265
    if-eqz v7, :cond_d

    .line 266
    .line 267
    new-instance v0, Lcom/anagh/openliquid/internal/C;

    .line 268
    .line 269
    const/16 v1, 0x8

    .line 270
    .line 271
    invoke-direct {v0, v4, v1, v3, v5}, Lcom/anagh/openliquid/internal/C;-><init>(Landroid/graphics/Bitmap;III)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {p0, v6, p1, v0, v9}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->G(IILcom/anagh/openliquid/internal/C;Z)V

    .line 275
    .line 276
    .line 277
    return-void

    .line 278
    :cond_d
    invoke-static {v4}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 279
    .line 280
    .line 281
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 282
    .line 283
    const/16 v4, 0x1a

    .line 284
    .line 285
    if-lt v3, v4, :cond_10

    .line 286
    .line 287
    iget-object v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 288
    .line 289
    invoke-virtual {v3}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 290
    .line 291
    .line 292
    move-result-object v3

    .line 293
    if-eqz v3, :cond_10

    .line 294
    .line 295
    invoke-virtual {v12}, Landroid/view/View;->isAttachedToWindow()Z

    .line 296
    .line 297
    .line 298
    move-result v4

    .line 299
    if-eqz v4, :cond_10

    .line 300
    .line 301
    invoke-virtual {v12}, Landroid/view/View;->getWidth()I

    .line 302
    .line 303
    .line 304
    move-result v10

    .line 305
    invoke-virtual {v12}, Landroid/view/View;->getHeight()I

    .line 306
    .line 307
    .line 308
    move-result v11

    .line 309
    if-lez v10, :cond_e

    .line 310
    .line 311
    if-gtz v11, :cond_f

    .line 312
    .line 313
    :cond_e
    move-object v5, p0

    .line 314
    move v8, p1

    .line 315
    goto :goto_5

    .line 316
    :cond_f
    :try_start_0
    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 317
    .line 318
    invoke-static {v10, v11, v4}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 319
    .line 320
    .line 321
    move-result-object v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 322
    new-array v0, v0, [I

    .line 323
    .line 324
    invoke-virtual {v12, v0}, Landroid/view/View;->getLocationInWindow([I)V

    .line 325
    .line 326
    .line 327
    new-instance v13, Landroid/graphics/Rect;

    .line 328
    .line 329
    aget v4, v0, v2

    .line 330
    .line 331
    aget v0, v0, v1

    .line 332
    .line 333
    add-int v1, v4, v10

    .line 334
    .line 335
    add-int v5, v0, v11

    .line 336
    .line 337
    invoke-direct {v13, v4, v0, v1, v5}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 338
    .line 339
    .line 340
    :try_start_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->n:Landroid/os/Handler;

    .line 341
    .line 342
    new-instance v4, Lcom/anagh/openliquid/internal/u;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 343
    .line 344
    move-object v5, p0

    .line 345
    move v8, p1

    .line 346
    :try_start_2
    invoke-direct/range {v4 .. v12}, Lcom/anagh/openliquid/internal/u;-><init>(Lcom/anagh/openliquid/internal/BlurScreenLayout;ILandroid/graphics/Bitmap;IZIILcom/anagh/openliquid/internal/DragLayer;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 347
    .line 348
    .line 349
    :try_start_3
    new-instance p1, Lcom/anagh/openliquid/internal/B;

    .line 350
    .line 351
    invoke-direct {p1, v4}, Lcom/anagh/openliquid/internal/B;-><init>(Lcom/anagh/openliquid/internal/u;)V

    .line 352
    .line 353
    .line 354
    invoke-static {v3, v13, v7, p1, v0}, Landroidx/appcompat/app/p;->s(Landroid/view/Window;Landroid/graphics/Rect;Landroid/graphics/Bitmap;Lcom/anagh/openliquid/internal/B;Landroid/os/Handler;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 355
    .line 356
    .line 357
    goto :goto_4

    .line 358
    :catchall_0
    move-exception v0

    .line 359
    move-object p1, v0

    .line 360
    :try_start_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    invoke-virtual {v4, v2}, Lcom/anagh/openliquid/internal/u;->a(Z)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 364
    .line 365
    .line 366
    goto :goto_4

    .line 367
    :catchall_1
    move-exception v0

    .line 368
    goto :goto_3

    .line 369
    :catchall_2
    move-exception v0

    .line 370
    move-object v5, p0

    .line 371
    move v8, p1

    .line 372
    :goto_3
    move-object p1, v0

    .line 373
    invoke-static {v7}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 374
    .line 375
    .line 376
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    invoke-virtual {p0, v12, v6, v8, v9}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->n(Lcom/anagh/openliquid/internal/DragLayer;IIZ)V

    .line 380
    .line 381
    .line 382
    goto :goto_4

    .line 383
    :catchall_3
    move-exception v0

    .line 384
    move-object v5, p0

    .line 385
    move v8, p1

    .line 386
    move-object p1, v0

    .line 387
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    invoke-virtual {p0, v12, v6, v8, v9}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->n(Lcom/anagh/openliquid/internal/DragLayer;IIZ)V

    .line 391
    .line 392
    .line 393
    :goto_4
    return-void

    .line 394
    :goto_5
    invoke-virtual {p0, v12, v6, v8, v9}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->n(Lcom/anagh/openliquid/internal/DragLayer;IIZ)V

    .line 395
    .line 396
    .line 397
    return-void

    .line 398
    :cond_10
    move-object v5, p0

    .line 399
    move v8, p1

    .line 400
    invoke-virtual {p0, v12, v6, v8, v9}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->n(Lcom/anagh/openliquid/internal/DragLayer;IIZ)V

    .line 401
    .line 402
    .line 403
    return-void

    .line 404
    :goto_6
    iput-boolean v2, v5, Lcom/anagh/openliquid/internal/BlurScreenLayout;->J:Z

    .line 405
    .line 406
    return-void

    .line 407
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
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

.method public final C()Landroid/graphics/Bitmap;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurGlassWallpaper()Landroid/graphics/Bitmap;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v0, v0, Ll3/f;->g:Landroid/graphics/Bitmap;

    .line 33
    .line 34
    return-object v0

    .line 35
    :cond_2
    return-object v1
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

.method public final D()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->isOpeningLeftPage()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_2

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->isOpeningAppsLibrary()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 v1, 0x0

    .line 20
    goto :goto_1

    .line 21
    :cond_2
    :goto_0
    const/4 v1, 0x1

    .line 22
    :goto_1
    if-eqz v1, :cond_3

    .line 23
    .line 24
    const/high16 v1, 0x3f800000    # 1.0f

    .line 25
    .line 26
    goto :goto_2

    .line 27
    :cond_3
    const/4 v1, 0x0

    .line 28
    :goto_2
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->showBlurWallpaperBackground(F)V

    .line 29
    .line 30
    .line 31
    return-void
    .line 32
    .line 33
.end method

.method public final E(Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->n:Landroid/os/Handler;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 18
    .line 19
    .line 20
    return-void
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

.method public final F(Lcom/anagh/openliquid/internal/FolderIcon;Landroid/graphics/Bitmap;Lcom/anagh/openliquid/internal/A0;)Z
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v2, 0x2

    .line 12
    invoke-virtual {p0, v2}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->k(I)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/16 v3, 0x8

    .line 17
    .line 18
    const/4 v4, 0x1

    .line 19
    if-eqz v2, :cond_4

    .line 20
    .line 21
    new-instance v2, Lcom/anagh/openliquid/internal/x;

    .line 22
    .line 23
    const/4 v5, 0x0

    .line 24
    invoke-direct {v2, p0, v5}, Lcom/anagh/openliquid/internal/x;-><init>(Lcom/anagh/openliquid/internal/BlurScreenLayout;I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v2}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->E(Ljava/lang/Runnable;)V

    .line 28
    .line 29
    .line 30
    if-eqz p3, :cond_3

    .line 31
    .line 32
    invoke-static {}, Lw3/P;->f()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-lez v2, :cond_3

    .line 45
    .line 46
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-lez v2, :cond_3

    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    invoke-virtual {p0, v0, p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->o(Lcom/anagh/openliquid/internal/DragLayer;Landroid/view/View;)Landroid/graphics/Bitmap;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-static {p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    iget v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I:I

    .line 71
    .line 72
    new-instance v6, Lcom/anagh/openliquid/internal/C;

    .line 73
    .line 74
    invoke-direct {v6, p1, v3, v2, v5}, Lcom/anagh/openliquid/internal/C;-><init>(Landroid/graphics/Bitmap;III)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, v0, v6, p2}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->j(ILcom/anagh/openliquid/internal/C;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-static {p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 82
    .line 83
    .line 84
    invoke-static {p2}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-eqz p1, :cond_1

    .line 89
    .line 90
    invoke-virtual {p3, p2, v2, v5}, Lcom/anagh/openliquid/internal/A0;->a(Landroid/graphics/Bitmap;II)V

    .line 91
    .line 92
    .line 93
    return v4

    .line 94
    :cond_1
    invoke-static {p2}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 95
    .line 96
    .line 97
    return v1

    .line 98
    :cond_2
    invoke-static {p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 99
    .line 100
    .line 101
    :cond_3
    :goto_0
    return v1

    .line 102
    :cond_4
    const/high16 v2, -0x40800000    # -1.0f

    .line 103
    .line 104
    if-eqz v0, :cond_b

    .line 105
    .line 106
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 107
    .line 108
    .line 109
    move-result v5

    .line 110
    if-lez v5, :cond_b

    .line 111
    .line 112
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 113
    .line 114
    .line 115
    move-result v5

    .line 116
    if-gtz v5, :cond_5

    .line 117
    .line 118
    goto/16 :goto_3

    .line 119
    .line 120
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 121
    .line 122
    .line 123
    move-result-object v5

    .line 124
    if-eqz v5, :cond_6

    .line 125
    .line 126
    invoke-virtual {p0}, Landroid/view/View;->getAlpha()F

    .line 127
    .line 128
    .line 129
    move-result v5

    .line 130
    invoke-static {v5}, Lm3/n;->b(F)F

    .line 131
    .line 132
    .line 133
    move-result v5

    .line 134
    goto :goto_1

    .line 135
    :cond_6
    const/4 v5, 0x0

    .line 136
    :goto_1
    iput v5, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->K:F

    .line 137
    .line 138
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 139
    .line 140
    .line 141
    move-result-object v6

    .line 142
    invoke-virtual {v6}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0, v5}, Landroid/view/View;->setAlpha(F)V

    .line 146
    .line 147
    .line 148
    const/4 v5, 0x0

    .line 149
    invoke-direct {p0, v5}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->setTargetApp(Landroid/view/View;)V

    .line 150
    .line 151
    .line 152
    iget v5, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I:I

    .line 153
    .line 154
    add-int/2addr v5, v4

    .line 155
    iput v5, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I:I

    .line 156
    .line 157
    iput-boolean v4, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->J:Z

    .line 158
    .line 159
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 160
    .line 161
    .line 162
    move-result v6

    .line 163
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 164
    .line 165
    .line 166
    move-result v7

    .line 167
    invoke-virtual {p0, v0, p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->o(Lcom/anagh/openliquid/internal/DragLayer;Landroid/view/View;)Landroid/graphics/Bitmap;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    invoke-static {p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    if-nez v0, :cond_7

    .line 176
    .line 177
    invoke-static {p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 178
    .line 179
    .line 180
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->J:Z

    .line 181
    .line 182
    iput v2, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->K:F

    .line 183
    .line 184
    new-instance p1, Lcom/anagh/openliquid/internal/x;

    .line 185
    .line 186
    const/4 p2, 0x2

    .line 187
    invoke-direct {p1, p0, p2}, Lcom/anagh/openliquid/internal/x;-><init>(Lcom/anagh/openliquid/internal/BlurScreenLayout;I)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->E(Ljava/lang/Runnable;)V

    .line 191
    .line 192
    .line 193
    return v1

    .line 194
    :cond_7
    new-instance v0, Lcom/anagh/openliquid/internal/C;

    .line 195
    .line 196
    invoke-direct {v0, p1, v3, v6, v7}, Lcom/anagh/openliquid/internal/C;-><init>(Landroid/graphics/Bitmap;III)V

    .line 197
    .line 198
    .line 199
    if-eqz p3, :cond_9

    .line 200
    .line 201
    invoke-static {}, Lw3/P;->f()Z

    .line 202
    .line 203
    .line 204
    move-result v2

    .line 205
    if-eqz v2, :cond_9

    .line 206
    .line 207
    invoke-virtual {p0, v5, v0, p2}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->j(ILcom/anagh/openliquid/internal/C;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 208
    .line 209
    .line 210
    move-result-object p2

    .line 211
    invoke-static {p2}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 212
    .line 213
    .line 214
    move-result v2

    .line 215
    if-eqz v2, :cond_8

    .line 216
    .line 217
    invoke-virtual {p3, p2, v6, v7}, Lcom/anagh/openliquid/internal/A0;->a(Landroid/graphics/Bitmap;II)V

    .line 218
    .line 219
    .line 220
    goto :goto_2

    .line 221
    :cond_8
    invoke-static {p2}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 222
    .line 223
    .line 224
    :cond_9
    const/4 v4, 0x0

    .line 225
    :goto_2
    iget-object p2, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->m:Landroid/os/Handler;

    .line 226
    .line 227
    new-instance p3, Lcom/anagh/openliquid/internal/v;

    .line 228
    .line 229
    const/4 v2, 0x1

    .line 230
    invoke-direct {p3, p0, v5, v0, v2}, Lcom/anagh/openliquid/internal/v;-><init>(Lcom/anagh/openliquid/internal/BlurScreenLayout;ILcom/anagh/openliquid/internal/C;I)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {p2, p3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 234
    .line 235
    .line 236
    move-result p2

    .line 237
    if-nez p2, :cond_a

    .line 238
    .line 239
    invoke-static {p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 240
    .line 241
    .line 242
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->J:Z

    .line 243
    .line 244
    :cond_a
    return v4

    .line 245
    :cond_b
    :goto_3
    iput v2, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->K:F

    .line 246
    .line 247
    new-instance p1, Lcom/anagh/openliquid/internal/x;

    .line 248
    .line 249
    const/4 p2, 0x2

    .line 250
    invoke-direct {p1, p0, p2}, Lcom/anagh/openliquid/internal/x;-><init>(Lcom/anagh/openliquid/internal/BlurScreenLayout;I)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->E(Ljava/lang/Runnable;)V

    .line 254
    .line 255
    .line 256
    return v1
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
.end method

.method public final G(IILcom/anagh/openliquid/internal/C;Z)V
    .locals 7

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I:I

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    iget-object p1, p3, Lcom/anagh/openliquid/internal/C;->a:Landroid/graphics/Bitmap;

    .line 6
    .line 7
    invoke-static {p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->m:Landroid/os/Handler;

    .line 12
    .line 13
    new-instance v1, Lcom/anagh/openliquid/internal/t;

    .line 14
    .line 15
    move-object v2, p0

    .line 16
    move v3, p1

    .line 17
    move v5, p2

    .line 18
    move-object v4, p3

    .line 19
    move v6, p4

    .line 20
    invoke-direct/range {v1 .. v6}, Lcom/anagh/openliquid/internal/t;-><init>(Lcom/anagh/openliquid/internal/BlurScreenLayout;ILcom/anagh/openliquid/internal/C;IZ)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_1

    .line 28
    .line 29
    iget-object p1, v4, Lcom/anagh/openliquid/internal/C;->a:Landroid/graphics/Bitmap;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 32
    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    iput-boolean p1, v2, Lcom/anagh/openliquid/internal/BlurScreenLayout;->J:Z

    .line 36
    .line 37
    :cond_1
    return-void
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

.method public final H()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->L:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-static {}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/DragLayer;->isFolderBackdropCaptureEnabled()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    const/4 v0, -0x1

    .line 29
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->N:I

    .line 30
    .line 31
    const/high16 v0, -0x40800000    # -1.0f

    .line 32
    .line 33
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->O:F

    .line 34
    .line 35
    iget v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->M:F

    .line 36
    .line 37
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->g(F)V

    .line 38
    .line 39
    .line 40
    :cond_1
    :goto_0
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
.end method

.method public final d(Landroid/graphics/Bitmap;I)V
    .locals 4

    .line 1
    invoke-static {p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    invoke-static {p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 9
    .line 10
    .line 11
    iget p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I:I

    .line 12
    .line 13
    if-ne p2, p1, :cond_0

    .line 14
    .line 15
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->J:Z

    .line 16
    .line 17
    :cond_0
    return-void

    .line 18
    :cond_1
    iget v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I:I

    .line 19
    .line 20
    if-ne p2, v0, :cond_7

    .line 21
    .line 22
    iget-object p2, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 23
    .line 24
    if-nez p2, :cond_2

    .line 25
    .line 26
    goto :goto_2

    .line 27
    :cond_2
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->J:Z

    .line 28
    .line 29
    new-instance p2, Landroid/graphics/drawable/BitmapDrawable;

    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-direct {p2, v0, p1}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 36
    .line 37
    .line 38
    iput-object p2, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->t:Landroid/graphics/drawable/BitmapDrawable;

    .line 39
    .line 40
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->isOpeningFloatingMenu()Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    const/4 p2, 0x0

    .line 47
    if-nez p1, :cond_4

    .line 48
    .line 49
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->isOpeningFolder()Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_3

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getAlpha()F

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    goto :goto_1

    .line 63
    :cond_4
    :goto_0
    const/4 p1, 0x0

    .line 64
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 72
    .line 73
    .line 74
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->t:Landroid/graphics/drawable/BitmapDrawable;

    .line 75
    .line 76
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 77
    .line 78
    .line 79
    iget v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->K:F

    .line 80
    .line 81
    cmpl-float p2, v0, p2

    .line 82
    .line 83
    if-ltz p2, :cond_5

    .line 84
    .line 85
    iget p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->K:F

    .line 86
    .line 87
    invoke-virtual {p0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :cond_5
    invoke-static {p1}, Lm3/n;->b(F)F

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    const/high16 p2, 0x3f800000    # 1.0f

    .line 96
    .line 97
    sub-float p1, p2, p1

    .line 98
    .line 99
    const/high16 v0, 0x43860000    # 268.0f

    .line 100
    .line 101
    mul-float p1, p1, v0

    .line 102
    .line 103
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    int-to-long v0, p1

    .line 108
    const-wide/16 v2, 0x0

    .line 109
    .line 110
    cmp-long p1, v0, v2

    .line 111
    .line 112
    if-lez p1, :cond_6

    .line 113
    .line 114
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-virtual {p1, v0, v1}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    new-instance p2, Landroid/view/animation/DecelerateInterpolator;

    .line 127
    .line 128
    invoke-direct {p2}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 136
    .line 137
    .line 138
    return-void

    .line 139
    :cond_6
    invoke-virtual {p0, p2}, Landroid/view/View;->setAlpha(F)V

    .line 140
    .line 141
    .line 142
    return-void

    .line 143
    :cond_7
    :goto_2
    invoke-static {p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 144
    .line 145
    .line 146
    return-void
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

.method public final dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 8

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->p:Z

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->q:I

    .line 10
    .line 11
    if-lez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iget v2, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->q:I

    .line 18
    .line 19
    sub-int/2addr v0, v2

    .line 20
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    int-to-float v3, v0

    .line 25
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    int-to-float v5, v0

    .line 30
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    int-to-float v6, v0

    .line 35
    iget-object v7, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->l:Landroid/graphics/Paint;

    .line 36
    .line 37
    const/4 v4, 0x0

    .line 38
    move-object v2, p1

    .line 39
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move-object v2, p1

    .line 44
    :goto_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 45
    .line 46
    if-eqz p1, :cond_5

    .line 47
    .line 48
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_5

    .line 53
    .line 54
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 55
    .line 56
    if-eqz p1, :cond_5

    .line 57
    .line 58
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 59
    .line 60
    if-eqz v0, :cond_5

    .line 61
    .line 62
    if-nez p1, :cond_1

    .line 63
    .line 64
    goto/16 :goto_2

    .line 65
    .line 66
    :cond_1
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-nez p1, :cond_2

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 74
    .line 75
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    instance-of v3, v0, Landroid/view/View;

    .line 80
    .line 81
    if-nez v3, :cond_3

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_3
    check-cast v0, Landroid/view/View;

    .line 85
    .line 86
    iget-object v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->w:[I

    .line 87
    .line 88
    invoke-virtual {p1, v0, v3}, Lcom/anagh/openliquid/internal/DragLayer;->getLocationInDragLayer(Landroid/view/View;[I)F

    .line 89
    .line 90
    .line 91
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->x:[I

    .line 92
    .line 93
    invoke-virtual {p1, p0, v0}, Lcom/anagh/openliquid/internal/DragLayer;->getLocationInDragLayer(Landroid/view/View;[I)F

    .line 94
    .line 95
    .line 96
    aget p1, v3, v1

    .line 97
    .line 98
    iget-object v4, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 99
    .line 100
    invoke-virtual {v4}, Landroid/view/View;->getLeft()I

    .line 101
    .line 102
    .line 103
    move-result v4

    .line 104
    add-int/2addr v4, p1

    .line 105
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 106
    .line 107
    invoke-virtual {p1}, Landroid/view/View;->getScrollX()I

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    sub-int/2addr v4, p1

    .line 112
    aget p1, v0, v1

    .line 113
    .line 114
    sub-int/2addr v4, p1

    .line 115
    int-to-float p1, v4

    .line 116
    const/4 v4, 0x1

    .line 117
    aget v3, v3, v4

    .line 118
    .line 119
    iget-object v5, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 120
    .line 121
    invoke-virtual {v5}, Landroid/view/View;->getTop()I

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    add-int/2addr v5, v3

    .line 126
    iget-object v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 127
    .line 128
    invoke-virtual {v3}, Landroid/view/View;->getScrollY()I

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    sub-int/2addr v5, v3

    .line 133
    aget v0, v0, v4

    .line 134
    .line 135
    sub-int/2addr v5, v0

    .line 136
    int-to-float v0, v5

    .line 137
    invoke-virtual {v2}, Landroid/graphics/Canvas;->save()I

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    invoke-virtual {v2, p1, v0}, Landroid/graphics/Canvas;->translate(FF)V

    .line 142
    .line 143
    .line 144
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 145
    .line 146
    invoke-virtual {p1}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    invoke-virtual {v2, p1}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 151
    .line 152
    .line 153
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 154
    .line 155
    instance-of v0, p1, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 156
    .line 157
    if-eqz v0, :cond_4

    .line 158
    .line 159
    check-cast p1, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 160
    .line 161
    invoke-virtual {p1, v4}, Lcom/anagh/openliquid/internal/BubbleTextView;->setSuppressNameDraw(Z)V

    .line 162
    .line 163
    .line 164
    :try_start_0
    invoke-virtual {p1, v2}, Lcom/anagh/openliquid/internal/BubbleTextView;->draw(Landroid/graphics/Canvas;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 165
    .line 166
    .line 167
    invoke-virtual {p1, v1}, Lcom/anagh/openliquid/internal/BubbleTextView;->setSuppressNameDraw(Z)V

    .line 168
    .line 169
    .line 170
    goto :goto_1

    .line 171
    :catchall_0
    move-exception v0

    .line 172
    invoke-virtual {p1, v1}, Lcom/anagh/openliquid/internal/BubbleTextView;->setSuppressNameDraw(Z)V

    .line 173
    .line 174
    .line 175
    throw v0

    .line 176
    :cond_4
    invoke-virtual {p1, v2}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    .line 177
    .line 178
    .line 179
    :goto_1
    invoke-virtual {v2, v3}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 180
    .line 181
    .line 182
    :cond_5
    :goto_2
    return-void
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

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->draw(Landroid/graphics/Canvas;)V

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

.method public final e(F)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->l()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 9
    .line 10
    .line 11
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->L:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->g(F)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->J:Z

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return-void

    .line 31
    :cond_2
    :goto_0
    invoke-virtual {p0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 32
    .line 33
    .line 34
    return-void
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final f(F)V
    .locals 2

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->K:F

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->k(I)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->l()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Landroid/view/View;->setAlpha(F)V

    .line 34
    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->L:Z

    .line 38
    .line 39
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->P:Z

    .line 40
    .line 41
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->g(F)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 53
    .line 54
    .line 55
    const v0, 0x3a83126f    # 0.001f

    .line 56
    .line 57
    .line 58
    cmpl-float p1, p1, v0

    .line 59
    .line 60
    if-lez p1, :cond_2

    .line 61
    .line 62
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-eqz p1, :cond_2

    .line 67
    .line 68
    invoke-virtual {p0, v1}, Landroid/view/View;->setVisibility(I)V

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
.end method

.method public final fitSystemWindows(Landroid/graphics/Rect;)Z
    .locals 5

    .line 1
    sget-boolean v0, Lcom/anagh/openliquid/internal/f3;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "activity"

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Landroid/app/ActivityManager;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    :goto_0
    iget v2, p1, Landroid/graphics/Rect;->right:I

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    const/4 v4, 0x0

    .line 23
    if-lez v2, :cond_2

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    invoke-virtual {v1}, Landroid/app/ActivityManager;->isLowRamDevice()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    :cond_1
    const/4 v0, 0x1

    .line 36
    goto :goto_1

    .line 37
    :cond_2
    const/4 v0, 0x0

    .line 38
    :goto_1
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->p:Z

    .line 39
    .line 40
    iget v1, p1, Landroid/graphics/Rect;->right:I

    .line 41
    .line 42
    iput v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->q:I

    .line 43
    .line 44
    if-eqz v0, :cond_3

    .line 45
    .line 46
    new-instance v0, Landroid/graphics/Rect;

    .line 47
    .line 48
    iget v1, p1, Landroid/graphics/Rect;->top:I

    .line 49
    .line 50
    iget v2, p1, Landroid/graphics/Rect;->bottom:I

    .line 51
    .line 52
    invoke-direct {v0, v4, v1, v4, v2}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 53
    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_3
    new-instance v0, Landroid/graphics/Rect;

    .line 57
    .line 58
    invoke-direct {v0, p1}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    .line 59
    .line 60
    .line 61
    :goto_2
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/InsertAbleFrameLayout;->setInsets(Landroid/graphics/Rect;)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->r:Landroid/view/View;

    .line 65
    .line 66
    if-eqz v0, :cond_5

    .line 67
    .line 68
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->p:Z

    .line 69
    .line 70
    if-eqz v1, :cond_5

    .line 71
    .line 72
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    instance-of v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 77
    .line 78
    if-eqz v1, :cond_5

    .line 79
    .line 80
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 81
    .line 82
    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 83
    .line 84
    iget v2, p1, Landroid/graphics/Rect;->left:I

    .line 85
    .line 86
    if-ne v1, v2, :cond_4

    .line 87
    .line 88
    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 89
    .line 90
    iget v4, p1, Landroid/graphics/Rect;->right:I

    .line 91
    .line 92
    if-eq v1, v4, :cond_5

    .line 93
    .line 94
    :cond_4
    iput v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 95
    .line 96
    iget p1, p1, Landroid/graphics/Rect;->right:I

    .line 97
    .line 98
    iput p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 99
    .line 100
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->r:Landroid/view/View;

    .line 101
    .line 102
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 103
    .line 104
    .line 105
    :cond_5
    return v3
    .line 106
    .line 107
    .line 108
.end method

.method public final g(F)V
    .locals 13

    .line 1
    invoke-static {}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_26

    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto/16 :goto_12

    .line 12
    .line 13
    :cond_0
    invoke-static {p1}, Lm3/n;->b(F)F

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iput p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->M:F

    .line 18
    .line 19
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->P:Z

    .line 26
    .line 27
    const v2, 0x3b449ba6    # 0.003f

    .line 28
    .line 29
    .line 30
    const v3, 0x3c449ba6    # 0.012f

    .line 31
    .line 32
    .line 33
    const v4, 0x3f7fbe77    # 0.999f

    .line 34
    .line 35
    .line 36
    const/4 v5, 0x0

    .line 37
    const/4 v6, 0x1

    .line 38
    const/4 v7, 0x0

    .line 39
    const/4 v8, 0x0

    .line 40
    if-eqz v1, :cond_8

    .line 41
    .line 42
    if-eqz v0, :cond_8

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/DragLayer;->isFolderBackdropCaptureEnabled()Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_8

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/DragLayer;->hasOverlayUnderlyingFolder()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_8

    .line 55
    .line 56
    iget-object v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->S:Ljava/lang/ref/WeakReference;

    .line 57
    .line 58
    if-eqz v1, :cond_1

    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    check-cast v1, Landroid/view/View;

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    move-object v1, v8

    .line 68
    :goto_0
    if-eqz v1, :cond_2

    .line 69
    .line 70
    sget-object v9, Lw3/E;->a:Landroid/util/SparseArray;

    .line 71
    .line 72
    invoke-static {v1}, Lcom/anagh/openliquid/internal/c3;->j(Landroid/view/View;)V

    .line 73
    .line 74
    .line 75
    iput-object v8, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->S:Ljava/lang/ref/WeakReference;

    .line 76
    .line 77
    :cond_2
    cmpg-float v1, p1, v3

    .line 78
    .line 79
    if-gtz v1, :cond_3

    .line 80
    .line 81
    iput v7, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->N:I

    .line 82
    .line 83
    iput v5, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->O:F

    .line 84
    .line 85
    invoke-virtual {v0, v5}, Lcom/anagh/openliquid/internal/DragLayer;->setOverlayFolderBlurProgress(F)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :cond_3
    invoke-static {p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->y(F)I

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    iget v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->N:I

    .line 94
    .line 95
    if-eq v1, v3, :cond_4

    .line 96
    .line 97
    const/4 v3, 0x1

    .line 98
    goto :goto_1

    .line 99
    :cond_4
    const/4 v3, 0x0

    .line 100
    :goto_1
    cmpl-float v5, p1, v4

    .line 101
    .line 102
    if-ltz v5, :cond_5

    .line 103
    .line 104
    iget v5, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->O:F

    .line 105
    .line 106
    cmpg-float v4, v5, v4

    .line 107
    .line 108
    if-gez v4, :cond_5

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_5
    const/4 v6, 0x0

    .line 112
    :goto_2
    iget v4, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->O:F

    .line 113
    .line 114
    sub-float v4, p1, v4

    .line 115
    .line 116
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 117
    .line 118
    .line 119
    move-result v4

    .line 120
    cmpl-float v2, v4, v2

    .line 121
    .line 122
    if-ltz v2, :cond_6

    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_6
    if-nez v3, :cond_7

    .line 126
    .line 127
    if-nez v6, :cond_7

    .line 128
    .line 129
    goto/16 :goto_12

    .line 130
    .line 131
    :cond_7
    :goto_3
    iput v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->N:I

    .line 132
    .line 133
    iput p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->O:F

    .line 134
    .line 135
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/DragLayer;->setOverlayFolderBlurProgress(F)V

    .line 136
    .line 137
    .line 138
    return-void

    .line 139
    :cond_8
    cmpg-float v1, p1, v3

    .line 140
    .line 141
    if-gtz v1, :cond_a

    .line 142
    .line 143
    iget p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->N:I

    .line 144
    .line 145
    if-nez p1, :cond_9

    .line 146
    .line 147
    iget p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->O:F

    .line 148
    .line 149
    cmpl-float p1, p1, v5

    .line 150
    .line 151
    if-gtz p1, :cond_9

    .line 152
    .line 153
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->Q:Z

    .line 154
    .line 155
    if-eqz p1, :cond_26

    .line 156
    .line 157
    :cond_9
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->p()V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->D()V

    .line 161
    .line 162
    .line 163
    return-void

    .line 164
    :cond_a
    invoke-static {p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->y(F)I

    .line 165
    .line 166
    .line 167
    move-result v1

    .line 168
    iget-object v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 169
    .line 170
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Launcher;->isOpeningLeftPage()Z

    .line 171
    .line 172
    .line 173
    move-result v3

    .line 174
    if-nez v3, :cond_c

    .line 175
    .line 176
    iget-object v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 177
    .line 178
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Launcher;->isOpeningAppsLibrary()Z

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    if-eqz v3, :cond_b

    .line 183
    .line 184
    goto :goto_4

    .line 185
    :cond_b
    const/4 v3, 0x0

    .line 186
    goto :goto_5

    .line 187
    :cond_c
    :goto_4
    const/4 v3, 0x1

    .line 188
    :goto_5
    if-eqz v0, :cond_e

    .line 189
    .line 190
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/DragLayer;->isFolderBackdropCaptureEnabled()Z

    .line 191
    .line 192
    .line 193
    move-result v9

    .line 194
    if-eqz v9, :cond_e

    .line 195
    .line 196
    iget-boolean v9, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->P:Z

    .line 197
    .line 198
    if-eqz v9, :cond_d

    .line 199
    .line 200
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/DragLayer;->isBackdropTargetFloatingMenu()Z

    .line 201
    .line 202
    .line 203
    move-result v9

    .line 204
    if-eqz v9, :cond_e

    .line 205
    .line 206
    :cond_d
    const/4 v9, 0x1

    .line 207
    goto :goto_6

    .line 208
    :cond_e
    const/4 v9, 0x0

    .line 209
    :goto_6
    iget-object v10, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 210
    .line 211
    invoke-virtual {v10}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 212
    .line 213
    .line 214
    move-result-object v10

    .line 215
    if-eqz v10, :cond_f

    .line 216
    .line 217
    iget-object v10, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 218
    .line 219
    invoke-virtual {v10}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 220
    .line 221
    .line 222
    move-result-object v10

    .line 223
    iget-object v10, v10, Ll3/f;->g:Landroid/graphics/Bitmap;

    .line 224
    .line 225
    goto :goto_7

    .line 226
    :cond_f
    move-object v10, v8

    .line 227
    :goto_7
    if-eqz v9, :cond_10

    .line 228
    .line 229
    if-nez v3, :cond_10

    .line 230
    .line 231
    if-eqz v10, :cond_10

    .line 232
    .line 233
    invoke-virtual {v10}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 234
    .line 235
    .line 236
    move-result v10

    .line 237
    if-nez v10, :cond_10

    .line 238
    .line 239
    const/4 v10, 0x1

    .line 240
    goto :goto_8

    .line 241
    :cond_10
    const/4 v10, 0x0

    .line 242
    :goto_8
    iget v11, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->N:I

    .line 243
    .line 244
    if-eq v1, v11, :cond_11

    .line 245
    .line 246
    const/4 v11, 0x1

    .line 247
    goto :goto_9

    .line 248
    :cond_11
    const/4 v11, 0x0

    .line 249
    :goto_9
    cmpl-float v12, p1, v4

    .line 250
    .line 251
    if-ltz v12, :cond_12

    .line 252
    .line 253
    iget v12, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->O:F

    .line 254
    .line 255
    cmpg-float v4, v12, v4

    .line 256
    .line 257
    if-gez v4, :cond_12

    .line 258
    .line 259
    const/4 v4, 0x1

    .line 260
    goto :goto_a

    .line 261
    :cond_12
    const/4 v4, 0x0

    .line 262
    :goto_a
    iget v12, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->O:F

    .line 263
    .line 264
    sub-float v12, p1, v12

    .line 265
    .line 266
    invoke-static {v12}, Ljava/lang/Math;->abs(F)F

    .line 267
    .line 268
    .line 269
    move-result v12

    .line 270
    cmpl-float v2, v12, v2

    .line 271
    .line 272
    if-ltz v2, :cond_13

    .line 273
    .line 274
    const/4 v2, 0x1

    .line 275
    goto :goto_b

    .line 276
    :cond_13
    const/4 v2, 0x0

    .line 277
    :goto_b
    if-nez v10, :cond_18

    .line 278
    .line 279
    iget-object v5, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 280
    .line 281
    const/high16 v10, 0x3f800000    # 1.0f

    .line 282
    .line 283
    if-eqz v3, :cond_14

    .line 284
    .line 285
    const/high16 v12, 0x3f800000    # 1.0f

    .line 286
    .line 287
    goto :goto_c

    .line 288
    :cond_14
    move v12, p1

    .line 289
    :goto_c
    invoke-virtual {v5, v12}, Lcom/anagh/openliquid/internal/Launcher;->showBlurWallpaperBackground(F)V

    .line 290
    .line 291
    .line 292
    iget-object v5, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 293
    .line 294
    iget-object v5, v5, Lcom/anagh/openliquid/internal/Launcher;->mBlurWallpaperBackground:Lcom/anagh/openliquid/internal/BlurWallpaperBackground;

    .line 295
    .line 296
    if-eqz v5, :cond_1a

    .line 297
    .line 298
    if-eqz v3, :cond_16

    .line 299
    .line 300
    if-eqz v11, :cond_1a

    .line 301
    .line 302
    if-lez v1, :cond_15

    .line 303
    .line 304
    invoke-static {v1, v5}, Lw3/E;->a(ILandroid/view/View;)V

    .line 305
    .line 306
    .line 307
    iput-boolean v6, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->Q:Z

    .line 308
    .line 309
    goto :goto_d

    .line 310
    :cond_15
    sget-object v3, Lw3/E;->a:Landroid/util/SparseArray;

    .line 311
    .line 312
    invoke-static {v5}, Lcom/anagh/openliquid/internal/c3;->j(Landroid/view/View;)V

    .line 313
    .line 314
    .line 315
    iput-boolean v7, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->Q:Z

    .line 316
    .line 317
    goto :goto_d

    .line 318
    :cond_16
    iget-boolean v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->Q:Z

    .line 319
    .line 320
    if-nez v3, :cond_1a

    .line 321
    .line 322
    sget-boolean v3, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 323
    .line 324
    if-eqz v3, :cond_17

    .line 325
    .line 326
    iget-object v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 327
    .line 328
    iget-object v3, v3, Lcom/anagh/openliquid/internal/Launcher;->mBlurWallpaperBackground:Lcom/anagh/openliquid/internal/BlurWallpaperBackground;

    .line 329
    .line 330
    sget-object v5, Lw3/E;->a:Landroid/util/SparseArray;

    .line 331
    .line 332
    if-eqz v3, :cond_17

    .line 333
    .line 334
    sget-object v5, Lw3/E;->c:Landroid/util/SparseArray;

    .line 335
    .line 336
    sget-object v7, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 337
    .line 338
    const/16 v12, 0x18

    .line 339
    .line 340
    invoke-static {v5, v12, v10, v7}, Lw3/E;->e(Landroid/util/SparseArray;IFLandroid/graphics/Shader$TileMode;)Landroid/graphics/RenderEffect;

    .line 341
    .line 342
    .line 343
    move-result-object v5

    .line 344
    if-eqz v5, :cond_17

    .line 345
    .line 346
    invoke-static {v3, v5}, Lcom/anagh/openliquid/internal/c3;->k(Landroid/view/View;Landroid/graphics/RenderEffect;)V

    .line 347
    .line 348
    .line 349
    :cond_17
    iput-boolean v6, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->Q:Z

    .line 350
    .line 351
    goto :goto_d

    .line 352
    :cond_18
    iget-boolean v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->Q:Z

    .line 353
    .line 354
    if-eqz v3, :cond_19

    .line 355
    .line 356
    iget-object v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 357
    .line 358
    iget-object v3, v3, Lcom/anagh/openliquid/internal/Launcher;->mBlurWallpaperBackground:Lcom/anagh/openliquid/internal/BlurWallpaperBackground;

    .line 359
    .line 360
    if-eqz v3, :cond_19

    .line 361
    .line 362
    sget-object v6, Lw3/E;->a:Landroid/util/SparseArray;

    .line 363
    .line 364
    invoke-static {v3}, Lcom/anagh/openliquid/internal/c3;->j(Landroid/view/View;)V

    .line 365
    .line 366
    .line 367
    iput-boolean v7, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->Q:Z

    .line 368
    .line 369
    :cond_19
    iget-object v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 370
    .line 371
    invoke-virtual {v3, v5}, Lcom/anagh/openliquid/internal/Launcher;->showBlurWallpaperBackground(F)V

    .line 372
    .line 373
    .line 374
    :cond_1a
    :goto_d
    const v3, 0x7f0a0319

    .line 375
    .line 376
    .line 377
    if-eqz v9, :cond_1e

    .line 378
    .line 379
    if-eqz v11, :cond_1c

    .line 380
    .line 381
    iget-object v5, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 382
    .line 383
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 384
    .line 385
    .line 386
    move-result-object v5

    .line 387
    invoke-static {v5}, Lw3/E;->c(Landroid/view/View;)V

    .line 388
    .line 389
    .line 390
    iget-object v5, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 391
    .line 392
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 393
    .line 394
    .line 395
    move-result-object v5

    .line 396
    invoke-static {v5}, Lw3/E;->c(Landroid/view/View;)V

    .line 397
    .line 398
    .line 399
    iget-object v5, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 400
    .line 401
    invoke-virtual {v5, v3}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 402
    .line 403
    .line 404
    move-result-object v3

    .line 405
    invoke-static {v3}, Lw3/E;->c(Landroid/view/View;)V

    .line 406
    .line 407
    .line 408
    iget-object v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->S:Ljava/lang/ref/WeakReference;

    .line 409
    .line 410
    if-eqz v3, :cond_1b

    .line 411
    .line 412
    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    move-result-object v3

    .line 416
    check-cast v3, Landroid/view/View;

    .line 417
    .line 418
    goto :goto_e

    .line 419
    :cond_1b
    move-object v3, v8

    .line 420
    :goto_e
    if-eqz v3, :cond_1c

    .line 421
    .line 422
    invoke-static {v3}, Lcom/anagh/openliquid/internal/c3;->j(Landroid/view/View;)V

    .line 423
    .line 424
    .line 425
    iput-object v8, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->S:Ljava/lang/ref/WeakReference;

    .line 426
    .line 427
    :cond_1c
    if-nez v2, :cond_1d

    .line 428
    .line 429
    if-nez v11, :cond_1d

    .line 430
    .line 431
    if-eqz v4, :cond_26

    .line 432
    .line 433
    :cond_1d
    iput v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->N:I

    .line 434
    .line 435
    iput p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->O:F

    .line 436
    .line 437
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/DragLayer;->setFolderScreenBlurProgress(F)V

    .line 438
    .line 439
    .line 440
    return-void

    .line 441
    :cond_1e
    if-nez v11, :cond_1f

    .line 442
    .line 443
    if-nez v4, :cond_1f

    .line 444
    .line 445
    goto :goto_12

    .line 446
    :cond_1f
    iput v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->N:I

    .line 447
    .line 448
    if-nez v11, :cond_20

    .line 449
    .line 450
    goto :goto_12

    .line 451
    :cond_20
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 452
    .line 453
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 454
    .line 455
    .line 456
    move-result-object p1

    .line 457
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 458
    .line 459
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 460
    .line 461
    .line 462
    move-result-object v0

    .line 463
    iget-object v2, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 464
    .line 465
    invoke-virtual {v2, v3}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 466
    .line 467
    .line 468
    move-result-object v2

    .line 469
    iget-boolean v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->P:Z

    .line 470
    .line 471
    if-eqz v3, :cond_21

    .line 472
    .line 473
    if-eqz p1, :cond_21

    .line 474
    .line 475
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Workspace;->getOpenFolder()Lcom/anagh/openliquid/internal/Folder;

    .line 476
    .line 477
    .line 478
    move-result-object v3

    .line 479
    goto :goto_f

    .line 480
    :cond_21
    move-object v3, v8

    .line 481
    :goto_f
    if-eqz v3, :cond_22

    .line 482
    .line 483
    new-instance v4, Ljava/lang/ref/WeakReference;

    .line 484
    .line 485
    invoke-direct {v4, v3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 486
    .line 487
    .line 488
    iput-object v4, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->S:Ljava/lang/ref/WeakReference;

    .line 489
    .line 490
    goto :goto_11

    .line 491
    :cond_22
    iget-object v4, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->S:Ljava/lang/ref/WeakReference;

    .line 492
    .line 493
    if-eqz v4, :cond_23

    .line 494
    .line 495
    invoke-virtual {v4}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 496
    .line 497
    .line 498
    move-result-object v4

    .line 499
    check-cast v4, Landroid/view/View;

    .line 500
    .line 501
    goto :goto_10

    .line 502
    :cond_23
    move-object v4, v8

    .line 503
    :goto_10
    if-eqz v4, :cond_24

    .line 504
    .line 505
    sget-object v5, Lw3/E;->a:Landroid/util/SparseArray;

    .line 506
    .line 507
    invoke-static {v4}, Lcom/anagh/openliquid/internal/c3;->j(Landroid/view/View;)V

    .line 508
    .line 509
    .line 510
    iput-object v8, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->S:Ljava/lang/ref/WeakReference;

    .line 511
    .line 512
    :cond_24
    :goto_11
    if-nez v1, :cond_25

    .line 513
    .line 514
    invoke-static {p1}, Lw3/E;->c(Landroid/view/View;)V

    .line 515
    .line 516
    .line 517
    invoke-static {v0}, Lw3/E;->c(Landroid/view/View;)V

    .line 518
    .line 519
    .line 520
    invoke-static {v2}, Lw3/E;->c(Landroid/view/View;)V

    .line 521
    .line 522
    .line 523
    if-eqz v3, :cond_26

    .line 524
    .line 525
    invoke-static {v3}, Lcom/anagh/openliquid/internal/c3;->j(Landroid/view/View;)V

    .line 526
    .line 527
    .line 528
    return-void

    .line 529
    :cond_25
    invoke-static {v1, p1}, Lw3/E;->a(ILandroid/view/View;)V

    .line 530
    .line 531
    .line 532
    invoke-static {v1, v0}, Lw3/E;->b(ILandroid/view/View;)V

    .line 533
    .line 534
    .line 535
    invoke-static {v1, v2}, Lw3/E;->b(ILandroid/view/View;)V

    .line 536
    .line 537
    .line 538
    if-eqz v3, :cond_26

    .line 539
    .line 540
    invoke-static {v1, v3}, Lw3/E;->b(ILandroid/view/View;)V

    .line 541
    .line 542
    .line 543
    :cond_26
    :goto_12
    return-void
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

.method public getRenderEffectProgress()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->M:F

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

.method public final h(F)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->k(I)Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    iput p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->K:F

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->l()V

    .line 13
    .line 14
    .line 15
    const v1, 0x3a83126f    # 0.001f

    .line 16
    .line 17
    .line 18
    cmpg-float v1, p1, v1

    .line 19
    .line 20
    if-gtz v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0, v3}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->A(Z)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    const/high16 v1, 0x3f800000    # 1.0f

    .line 36
    .line 37
    invoke-virtual {p0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 38
    .line 39
    .line 40
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->L:Z

    .line 41
    .line 42
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->P:Z

    .line 43
    .line 44
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->g(F)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_2
    iput p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->K:F

    .line 49
    .line 50
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v1}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 55
    .line 56
    .line 57
    const/4 v1, 0x0

    .line 58
    cmpl-float v1, p1, v1

    .line 59
    .line 60
    if-nez v1, :cond_3

    .line 61
    .line 62
    invoke-virtual {p0, v3}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->A(Z)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_3
    invoke-virtual {p0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-nez p1, :cond_4

    .line 74
    .line 75
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->J:Z

    .line 76
    .line 77
    if-nez p1, :cond_4

    .line 78
    .line 79
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 80
    .line 81
    if-eqz p1, :cond_4

    .line 82
    .line 83
    invoke-direct {p0, v2}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->setTargetApp(Landroid/view/View;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->B(I)V

    .line 87
    .line 88
    .line 89
    :cond_4
    return-void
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

.method public final i(IILcom/anagh/openliquid/internal/C;Z)Landroid/graphics/Bitmap;
    .locals 8

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p3, Lcom/anagh/openliquid/internal/C;->a:Landroid/graphics/Bitmap;

    .line 8
    .line 9
    invoke-static {v0, v1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I(Ljava/util/ArrayList;Landroid/graphics/Bitmap;)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    :try_start_0
    iget v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 15
    .line 16
    if-eq p1, v3, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    :cond_0
    :goto_0
    if-ge v2, p1, :cond_6

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    add-int/lit8 v2, v2, 0x1

    .line 29
    .line 30
    check-cast p2, Landroid/graphics/Bitmap;

    .line 31
    .line 32
    if-eqz p2, :cond_0

    .line 33
    .line 34
    invoke-static {p2}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    :try_start_1
    iget-object v3, p3, Lcom/anagh/openliquid/internal/C;->a:Landroid/graphics/Bitmap;

    .line 39
    .line 40
    iget p3, p3, Lcom/anagh/openliquid/internal/C;->b:I

    .line 41
    .line 42
    const/4 v4, 0x4

    .line 43
    const/4 v5, 0x1

    .line 44
    if-lt p3, v4, :cond_2

    .line 45
    .line 46
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    .line 47
    .line 48
    .line 49
    move-result p3

    .line 50
    const/4 v4, 0x2

    .line 51
    div-int/2addr p3, v4

    .line 52
    invoke-static {v4, p3}, Ljava/lang/Math;->max(II)I

    .line 53
    .line 54
    .line 55
    move-result p3

    .line 56
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    div-int/2addr v6, v4

    .line 61
    invoke-static {v4, v6}, Ljava/lang/Math;->max(II)I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    invoke-static {v3, p3, v4, v5}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-static {v0, v3}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I(Ljava/util/ArrayList;Landroid/graphics/Bitmap;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 70
    .line 71
    .line 72
    :try_start_2
    sget-object v6, Lcom/google/android/renderscript/Toolkit;->INSTANCE:Lcom/google/android/renderscript/Toolkit;

    .line 73
    .line 74
    const/4 v7, 0x7

    .line 75
    invoke-virtual {v6, v3, v7}, Lcom/google/android/renderscript/Toolkit;->blur(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 76
    .line 77
    .line 78
    move-result-object p3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 79
    goto :goto_2

    .line 80
    :catchall_0
    const/high16 v6, 0x40e00000    # 7.0f

    .line 81
    .line 82
    :try_start_3
    invoke-static {v3, p3, v4, v6}, Lcom/bumptech/glide/d;->O(Landroid/graphics/Bitmap;IIF)Landroid/graphics/Bitmap;

    .line 83
    .line 84
    .line 85
    move-result-object p3

    .line 86
    goto :goto_2

    .line 87
    :catchall_1
    move-exception p1

    .line 88
    move-object p3, v1

    .line 89
    goto/16 :goto_8

    .line 90
    .line 91
    :cond_2
    if-nez p2, :cond_3

    .line 92
    .line 93
    const p3, 0x3d4ccccd    # 0.05f

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_3
    iget p3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->o:F

    .line 98
    .line 99
    :goto_1
    invoke-static {v3, p3}, Lcom/anagh/openliquid/internal/f3;->b(Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;

    .line 100
    .line 101
    .line 102
    move-result-object p3

    .line 103
    :goto_2
    invoke-static {p3}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    if-nez v3, :cond_4

    .line 108
    .line 109
    move-object p3, v1

    .line 110
    goto :goto_3

    .line 111
    :cond_4
    invoke-static {v0, p3}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I(Ljava/util/ArrayList;Landroid/graphics/Bitmap;)V

    .line 112
    .line 113
    .line 114
    :goto_3
    iget v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 115
    .line 116
    if-eq p1, v3, :cond_7

    .line 117
    .line 118
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    :cond_5
    :goto_4
    if-ge v2, p1, :cond_6

    .line 123
    .line 124
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    add-int/lit8 v2, v2, 0x1

    .line 129
    .line 130
    check-cast p2, Landroid/graphics/Bitmap;

    .line 131
    .line 132
    if-eqz p2, :cond_5

    .line 133
    .line 134
    invoke-static {p2}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 135
    .line 136
    .line 137
    goto :goto_4

    .line 138
    :cond_6
    return-object v1

    .line 139
    :cond_7
    if-eq p2, v5, :cond_e

    .line 140
    .line 141
    if-eqz p4, :cond_8

    .line 142
    .line 143
    goto :goto_6

    .line 144
    :cond_8
    :try_start_4
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 145
    .line 146
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    if-eqz p1, :cond_9

    .line 151
    .line 152
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 153
    .line 154
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    iget-object p1, p1, Ll3/f;->g:Landroid/graphics/Bitmap;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 159
    .line 160
    goto :goto_5

    .line 161
    :catchall_2
    move-exception p1

    .line 162
    :try_start_5
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    :cond_9
    move-object p1, v1

    .line 166
    :goto_5
    invoke-static {p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 167
    .line 168
    .line 169
    move-result p2

    .line 170
    if-nez p2, :cond_a

    .line 171
    .line 172
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->w()Landroid/graphics/Bitmap;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    if-eqz p1, :cond_a

    .line 177
    .line 178
    invoke-static {v0, p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I(Ljava/util/ArrayList;Landroid/graphics/Bitmap;)V

    .line 179
    .line 180
    .line 181
    :cond_a
    if-eqz p1, :cond_b

    .line 182
    .line 183
    if-eqz p3, :cond_b

    .line 184
    .line 185
    sget-object p2, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 186
    .line 187
    invoke-static {p1, p3}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->x(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 188
    .line 189
    .line 190
    move-result-object p3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 191
    :try_start_6
    invoke-static {v0, p3}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I(Ljava/util/ArrayList;Landroid/graphics/Bitmap;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 192
    .line 193
    .line 194
    goto :goto_6

    .line 195
    :catchall_3
    move-exception p1

    .line 196
    goto :goto_8

    .line 197
    :cond_b
    if-eqz p3, :cond_c

    .line 198
    .line 199
    goto :goto_6

    .line 200
    :cond_c
    if-eqz p1, :cond_d

    .line 201
    .line 202
    :try_start_7
    invoke-static {p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->q(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 203
    .line 204
    .line 205
    move-result-object p3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 206
    :try_start_8
    invoke-static {v0, p3}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I(Ljava/util/ArrayList;Landroid/graphics/Bitmap;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 207
    .line 208
    .line 209
    goto :goto_6

    .line 210
    :cond_d
    move-object p3, v1

    .line 211
    :cond_e
    :goto_6
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 212
    .line 213
    .line 214
    move-result p1

    .line 215
    :cond_f
    :goto_7
    if-ge v2, p1, :cond_11

    .line 216
    .line 217
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object p2

    .line 221
    add-int/lit8 v2, v2, 0x1

    .line 222
    .line 223
    check-cast p2, Landroid/graphics/Bitmap;

    .line 224
    .line 225
    if-eq p2, p3, :cond_f

    .line 226
    .line 227
    invoke-static {p2}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 228
    .line 229
    .line 230
    goto :goto_7

    .line 231
    :goto_8
    :try_start_9
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 232
    .line 233
    .line 234
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 235
    .line 236
    .line 237
    move-result p1

    .line 238
    :cond_10
    :goto_9
    if-ge v2, p1, :cond_11

    .line 239
    .line 240
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object p2

    .line 244
    add-int/lit8 v2, v2, 0x1

    .line 245
    .line 246
    check-cast p2, Landroid/graphics/Bitmap;

    .line 247
    .line 248
    if-eq p2, p3, :cond_10

    .line 249
    .line 250
    invoke-static {p2}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 251
    .line 252
    .line 253
    goto :goto_9

    .line 254
    :cond_11
    invoke-static {p3}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 255
    .line 256
    .line 257
    move-result p1

    .line 258
    if-eqz p1, :cond_12

    .line 259
    .line 260
    move-object v1, p3

    .line 261
    :cond_12
    return-object v1

    .line 262
    :catchall_4
    move-exception p1

    .line 263
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 264
    .line 265
    .line 266
    move-result p2

    .line 267
    :cond_13
    :goto_a
    if-ge v2, p2, :cond_14

    .line 268
    .line 269
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object p4

    .line 273
    add-int/lit8 v2, v2, 0x1

    .line 274
    .line 275
    check-cast p4, Landroid/graphics/Bitmap;

    .line 276
    .line 277
    if-eq p4, p3, :cond_13

    .line 278
    .line 279
    invoke-static {p4}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 280
    .line 281
    .line 282
    goto :goto_a

    .line 283
    :cond_14
    throw p1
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
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
    .line 1146
    .line 1147
    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    .line 1170
    .line 1171
    .line 1172
    .line 1173
    .line 1174
    .line 1175
    .line 1176
    .line 1177
    .line 1178
    .line 1179
    .line 1180
    .line 1181
    .line 1182
    .line 1183
    .line 1184
    .line 1185
    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    .line 1280
    .line 1281
    .line 1282
    .line 1283
    .line 1284
    .line 1285
    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    .line 1326
    .line 1327
    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    .line 1334
    .line 1335
    .line 1336
    .line 1337
    .line 1338
    .line 1339
    .line 1340
    .line 1341
    .line 1342
    .line 1343
    .line 1344
    .line 1345
    .line 1346
    .line 1347
    .line 1348
    .line 1349
    .line 1350
    .line 1351
    .line 1352
    .line 1353
    .line 1354
    .line 1355
    .line 1356
    .line 1357
    .line 1358
    .line 1359
    .line 1360
    .line 1361
    .line 1362
    .line 1363
    .line 1364
    .line 1365
    .line 1366
    .line 1367
    .line 1368
    .line 1369
    .line 1370
    .line 1371
    .line 1372
    .line 1373
    .line 1374
    .line 1375
    .line 1376
    .line 1377
    .line 1378
    .line 1379
    .line 1380
    .line 1381
    .line 1382
    .line 1383
    .line 1384
    .line 1385
    .line 1386
    .line 1387
    .line 1388
    .line 1389
    .line 1390
    .line 1391
    .line 1392
    .line 1393
    .line 1394
    .line 1395
    .line 1396
    .line 1397
    .line 1398
    .line 1399
    .line 1400
    .line 1401
    .line 1402
    .line 1403
    .line 1404
    .line 1405
    .line 1406
    .line 1407
    .line 1408
    .line 1409
    .line 1410
    .line 1411
    .line 1412
    .line 1413
    .line 1414
    .line 1415
    .line 1416
    .line 1417
    .line 1418
    .line 1419
    .line 1420
    .line 1421
    .line 1422
    .line 1423
    .line 1424
    .line 1425
    .line 1426
    .line 1427
    .line 1428
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    .line 1443
    .line 1444
    .line 1445
    .line 1446
    .line 1447
    .line 1448
    .line 1449
    .line 1450
    .line 1451
    .line 1452
    .line 1453
    .line 1454
    .line 1455
    .line 1456
    .line 1457
    .line 1458
    .line 1459
    .line 1460
    .line 1461
    .line 1462
    .line 1463
    .line 1464
    .line 1465
    .line 1466
    .line 1467
    .line 1468
    .line 1469
    .line 1470
    .line 1471
    .line 1472
    .line 1473
    .line 1474
    .line 1475
    .line 1476
    .line 1477
    .line 1478
    .line 1479
    .line 1480
    .line 1481
    .line 1482
    .line 1483
    .line 1484
    .line 1485
    .line 1486
    .line 1487
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
    .line 1529
    .line 1530
    .line 1531
    .line 1532
    .line 1533
    .line 1534
    .line 1535
    .line 1536
    .line 1537
    .line 1538
    .line 1539
    .line 1540
    .line 1541
    .line 1542
    .line 1543
    .line 1544
    .line 1545
    .line 1546
    .line 1547
    .line 1548
    .line 1549
    .line 1550
    .line 1551
    .line 1552
    .line 1553
    .line 1554
    .line 1555
    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
    .line 1833
    .line 1834
    .line 1835
    .line 1836
    .line 1837
    .line 1838
    .line 1839
    .line 1840
    .line 1841
    .line 1842
    .line 1843
    .line 1844
    .line 1845
    .line 1846
    .line 1847
    .line 1848
    .line 1849
    .line 1850
    .line 1851
    .line 1852
    .line 1853
    .line 1854
    .line 1855
    .line 1856
    .line 1857
    .line 1858
    .line 1859
    .line 1860
    .line 1861
    .line 1862
    .line 1863
    .line 1864
    .line 1865
    .line 1866
    .line 1867
    .line 1868
    .line 1869
    .line 1870
    .line 1871
    .line 1872
    .line 1873
    .line 1874
    .line 1875
    .line 1876
    .line 1877
    .line 1878
    .line 1879
    .line 1880
    .line 1881
    .line 1882
    .line 1883
    .line 1884
    .line 1885
    .line 1886
    .line 1887
    .line 1888
    .line 1889
    .line 1890
    .line 1891
    .line 1892
    .line 1893
    .line 1894
    .line 1895
    .line 1896
    .line 1897
    .line 1898
    .line 1899
    .line 1900
    .line 1901
    .line 1902
    .line 1903
    .line 1904
    .line 1905
    .line 1906
    .line 1907
    .line 1908
    .line 1909
    .line 1910
    .line 1911
    .line 1912
    .line 1913
    .line 1914
    .line 1915
    .line 1916
    .line 1917
    .line 1918
    .line 1919
    .line 1920
    .line 1921
    .line 1922
    .line 1923
    .line 1924
    .line 1925
    .line 1926
    .line 1927
    .line 1928
    .line 1929
    .line 1930
    .line 1931
    .line 1932
    .line 1933
    .line 1934
    .line 1935
    .line 1936
    .line 1937
    .line 1938
    .line 1939
    .line 1940
    .line 1941
    .line 1942
    .line 1943
    .line 1944
    .line 1945
    .line 1946
    .line 1947
    .line 1948
    .line 1949
    .line 1950
    .line 1951
    .line 1952
    .line 1953
    .line 1954
    .line 1955
    .line 1956
    .line 1957
    .line 1958
    .line 1959
    .line 1960
    .line 1961
    .line 1962
    .line 1963
    .line 1964
    .line 1965
    .line 1966
    .line 1967
    .line 1968
    .line 1969
    .line 1970
    .line 1971
    .line 1972
    .line 1973
    .line 1974
    .line 1975
    .line 1976
    .line 1977
    .line 1978
    .line 1979
    .line 1980
    .line 1981
    .line 1982
    .line 1983
    .line 1984
    .line 1985
    .line 1986
    .line 1987
    .line 1988
    .line 1989
    .line 1990
    .line 1991
    .line 1992
    .line 1993
    .line 1994
    .line 1995
    .line 1996
    .line 1997
    .line 1998
    .line 1999
    .line 2000
    .line 2001
    .line 2002
    .line 2003
    .line 2004
    .line 2005
    .line 2006
    .line 2007
    .line 2008
    .line 2009
    .line 2010
    .line 2011
    .line 2012
    .line 2013
    .line 2014
    .line 2015
    .line 2016
    .line 2017
    .line 2018
    .line 2019
    .line 2020
    .line 2021
    .line 2022
    .line 2023
    .line 2024
    .line 2025
    .line 2026
    .line 2027
    .line 2028
    .line 2029
    .line 2030
    .line 2031
    .line 2032
    .line 2033
    .line 2034
    .line 2035
    .line 2036
    .line 2037
    .line 2038
    .line 2039
    .line 2040
    .line 2041
    .line 2042
    .line 2043
    .line 2044
    .line 2045
    .line 2046
    .line 2047
    .line 2048
    .line 2049
    .line 2050
    .line 2051
    .line 2052
    .line 2053
    .line 2054
    .line 2055
    .line 2056
    .line 2057
    .line 2058
    .line 2059
    .line 2060
    .line 2061
    .line 2062
    .line 2063
    .line 2064
    .line 2065
    .line 2066
    .line 2067
    .line 2068
    .line 2069
    .line 2070
    .line 2071
    .line 2072
    .line 2073
    .line 2074
    .line 2075
    .line 2076
    .line 2077
    .line 2078
    .line 2079
    .line 2080
    .line 2081
    .line 2082
    .line 2083
    .line 2084
    .line 2085
    .line 2086
    .line 2087
    .line 2088
    .line 2089
    .line 2090
    .line 2091
    .line 2092
    .line 2093
    .line 2094
    .line 2095
    .line 2096
    .line 2097
    .line 2098
    .line 2099
    .line 2100
    .line 2101
    .line 2102
    .line 2103
    .line 2104
    .line 2105
    .line 2106
    .line 2107
    .line 2108
    .line 2109
    .line 2110
    .line 2111
    .line 2112
    .line 2113
    .line 2114
    .line 2115
    .line 2116
    .line 2117
    .line 2118
    .line 2119
    .line 2120
    .line 2121
    .line 2122
    .line 2123
    .line 2124
    .line 2125
    .line 2126
    .line 2127
    .line 2128
    .line 2129
    .line 2130
    .line 2131
    .line 2132
    .line 2133
    .line 2134
    .line 2135
    .line 2136
    .line 2137
    .line 2138
    .line 2139
    .line 2140
    .line 2141
    .line 2142
    .line 2143
    .line 2144
    .line 2145
    .line 2146
    .line 2147
    .line 2148
    .line 2149
    .line 2150
    .line 2151
    .line 2152
    .line 2153
    .line 2154
    .line 2155
    .line 2156
    .line 2157
    .line 2158
    .line 2159
    .line 2160
    .line 2161
    .line 2162
    .line 2163
    .line 2164
    .line 2165
    .line 2166
    .line 2167
    .line 2168
    .line 2169
    .line 2170
    .line 2171
    .line 2172
    .line 2173
    .line 2174
    .line 2175
    .line 2176
    .line 2177
    .line 2178
    .line 2179
    .line 2180
    .line 2181
    .line 2182
    .line 2183
    .line 2184
    .line 2185
    .line 2186
    .line 2187
    .line 2188
    .line 2189
    .line 2190
    .line 2191
    .line 2192
    .line 2193
    .line 2194
    .line 2195
    .line 2196
    .line 2197
    .line 2198
    .line 2199
    .line 2200
    .line 2201
    .line 2202
    .line 2203
    .line 2204
    .line 2205
    .line 2206
    .line 2207
    .line 2208
    .line 2209
    .line 2210
    .line 2211
    .line 2212
    .line 2213
    .line 2214
    .line 2215
    .line 2216
    .line 2217
    .line 2218
    .line 2219
    .line 2220
    .line 2221
    .line 2222
    .line 2223
    .line 2224
    .line 2225
    .line 2226
    .line 2227
    .line 2228
    .line 2229
    .line 2230
    .line 2231
    .line 2232
    .line 2233
    .line 2234
    .line 2235
    .line 2236
    .line 2237
    .line 2238
    .line 2239
    .line 2240
    .line 2241
    .line 2242
    .line 2243
    .line 2244
    .line 2245
    .line 2246
    .line 2247
    .line 2248
    .line 2249
    .line 2250
    .line 2251
    .line 2252
    .line 2253
    .line 2254
    .line 2255
    .line 2256
    .line 2257
    .line 2258
    .line 2259
    .line 2260
    .line 2261
    .line 2262
    .line 2263
    .line 2264
    .line 2265
    .line 2266
    .line 2267
    .line 2268
    .line 2269
    .line 2270
    .line 2271
    .line 2272
    .line 2273
    .line 2274
    .line 2275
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
.end method

.method public final j(ILcom/anagh/openliquid/internal/C;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 11

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-ne p1, v0, :cond_6

    .line 5
    .line 6
    iget-object v0, p2, Lcom/anagh/openliquid/internal/C;->a:Landroid/graphics/Bitmap;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto/16 :goto_3

    .line 15
    .line 16
    :cond_0
    iget-object p2, p2, Lcom/anagh/openliquid/internal/C;->a:Landroid/graphics/Bitmap;

    .line 17
    .line 18
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    :try_start_0
    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 27
    .line 28
    invoke-static {v0, v2, v3}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 29
    .line 30
    .line 31
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 32
    :try_start_1
    new-instance v4, Landroid/graphics/Canvas;

    .line 33
    .line 34
    invoke-direct {v4, v3}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 35
    .line 36
    .line 37
    invoke-static {p3}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    const/4 v6, 0x0

    .line 42
    if-eqz v5, :cond_1

    .line 43
    .line 44
    new-instance v5, Landroid/graphics/Rect;

    .line 45
    .line 46
    invoke-virtual {p3}, Landroid/graphics/Bitmap;->getWidth()I

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    invoke-virtual {p3}, Landroid/graphics/Bitmap;->getHeight()I

    .line 51
    .line 52
    .line 53
    move-result v8

    .line 54
    const/4 v9, 0x0

    .line 55
    invoke-direct {v5, v9, v9, v7, v8}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 56
    .line 57
    .line 58
    new-instance v7, Landroid/graphics/RectF;

    .line 59
    .line 60
    int-to-float v8, v0

    .line 61
    int-to-float v9, v2

    .line 62
    invoke-direct {v7, v6, v6, v8, v9}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v4, p3, v5, v7, v1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :catchall_0
    move-exception p1

    .line 70
    move-object p2, v1

    .line 71
    goto :goto_2

    .line 72
    :cond_1
    :goto_0
    invoke-virtual {v4, p2, v6, v6, v1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 73
    .line 74
    .line 75
    iget p2, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 76
    .line 77
    if-eq p1, p2, :cond_2

    .line 78
    .line 79
    if-eqz v3, :cond_6

    .line 80
    .line 81
    invoke-static {v3}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 82
    .line 83
    .line 84
    return-object v1

    .line 85
    :cond_2
    :try_start_2
    sget-object p1, Lcom/google/android/renderscript/Toolkit;->INSTANCE:Lcom/google/android/renderscript/Toolkit;

    .line 86
    .line 87
    const/4 p2, 0x3

    .line 88
    invoke-virtual {p1, v3, p2}, Lcom/google/android/renderscript/Toolkit;->blur(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 89
    .line 90
    .line 91
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 92
    goto :goto_1

    .line 93
    :catchall_1
    const/high16 p1, 0x40400000    # 3.0f

    .line 94
    .line 95
    :try_start_3
    invoke-static {v3, v0, v2, p1}, Lcom/bumptech/glide/d;->O(Landroid/graphics/Bitmap;IIF)Landroid/graphics/Bitmap;

    .line 96
    .line 97
    .line 98
    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 99
    :goto_1
    :try_start_4
    invoke-static {p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 100
    .line 101
    .line 102
    move-result p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 103
    if-eqz p2, :cond_3

    .line 104
    .line 105
    move-object v1, p1

    .line 106
    :cond_3
    if-eq v3, p1, :cond_4

    .line 107
    .line 108
    invoke-static {v3}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 109
    .line 110
    .line 111
    :cond_4
    return-object v1

    .line 112
    :catchall_2
    move-exception p2

    .line 113
    move-object v10, p2

    .line 114
    move-object p2, p1

    .line 115
    move-object p1, v10

    .line 116
    goto :goto_2

    .line 117
    :catchall_3
    move-exception p1

    .line 118
    move-object p2, v1

    .line 119
    move-object v3, p2

    .line 120
    :goto_2
    :try_start_5
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    invoke-static {p2}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 124
    .line 125
    .line 126
    if-eq v3, p2, :cond_6

    .line 127
    .line 128
    invoke-static {v3}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 129
    .line 130
    .line 131
    goto :goto_3

    .line 132
    :catchall_4
    move-exception p1

    .line 133
    if-eq v3, p2, :cond_5

    .line 134
    .line 135
    invoke-static {v3}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 136
    .line 137
    .line 138
    :cond_5
    throw p1

    .line 139
    :cond_6
    :goto_3
    return-object v1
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

.method public final k(I)Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-ne p1, v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/view/View;->isHardwareAccelerated()Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    return v1

    .line 28
    :cond_1
    :goto_0
    const/4 p1, 0x0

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

.method public final l()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->R:Landroid/animation/ValueAnimator;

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
    iput-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->R:Landroid/animation/ValueAnimator;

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
.end method

.method public final n(Lcom/anagh/openliquid/internal/DragLayer;IIZ)V
    .locals 6

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I:I

    .line 2
    .line 3
    if-eq p2, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    :try_start_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getDragController()Lcom/anagh/openliquid/internal/d0;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    iget-object v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getDragController()Lcom/anagh/openliquid/internal/d0;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    invoke-static {p1}, Lcom/anagh/openliquid/internal/d0;->i(Lcom/anagh/openliquid/internal/DragLayer;)Landroid/graphics/Bitmap;

    .line 25
    .line 26
    .line 27
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception v1

    .line 30
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    :cond_1
    move-object v1, v0

    .line 34
    :goto_0
    invoke-static {v1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    const/4 v3, 0x1

    .line 39
    if-eqz v2, :cond_2

    .line 40
    .line 41
    new-instance v0, Lcom/anagh/openliquid/internal/C;

    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    invoke-direct {v0, v1, v3, v2, p1}, Lcom/anagh/openliquid/internal/C;-><init>(Landroid/graphics/Bitmap;III)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, p2, p3, v0, p4}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->G(IILcom/anagh/openliquid/internal/C;Z)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_2
    invoke-static {v1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 62
    .line 63
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    if-nez p1, :cond_3

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_3
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 71
    .line 72
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    :goto_1
    const/4 p1, 0x0

    .line 81
    if-eqz v0, :cond_5

    .line 82
    .line 83
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-lez v1, :cond_5

    .line 88
    .line 89
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-lez v1, :cond_5

    .line 94
    .line 95
    :try_start_1
    invoke-virtual {v0, v3}, Landroid/view/View;->setDrawingCacheEnabled(Z)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0}, Landroid/view/View;->buildDrawingCache()V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0}, Landroid/view/View;->getDrawingCache()Landroid/graphics/Bitmap;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-static {v1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    if-eqz v2, :cond_4

    .line 110
    .line 111
    invoke-static {v1}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    new-instance v2, Lcom/anagh/openliquid/internal/C;

    .line 116
    .line 117
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    invoke-direct {v2, v1, v3, v4, v5}, Lcom/anagh/openliquid/internal/C;-><init>(Landroid/graphics/Bitmap;III)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0, p2, p3, v2, p4}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->G(IILcom/anagh/openliquid/internal/C;Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0, p1}, Landroid/view/View;->setDrawingCacheEnabled(Z)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0}, Landroid/view/View;->destroyDrawingCache()V

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    :catchall_1
    move-exception p2

    .line 139
    goto :goto_3

    .line 140
    :cond_4
    :goto_2
    invoke-virtual {v0, p1}, Landroid/view/View;->setDrawingCacheEnabled(Z)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0}, Landroid/view/View;->destroyDrawingCache()V

    .line 144
    .line 145
    .line 146
    goto :goto_4

    .line 147
    :goto_3
    :try_start_2
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 148
    .line 149
    .line 150
    goto :goto_2

    .line 151
    :catchall_2
    move-exception p2

    .line 152
    invoke-virtual {v0, p1}, Landroid/view/View;->setDrawingCacheEnabled(Z)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v0}, Landroid/view/View;->destroyDrawingCache()V

    .line 156
    .line 157
    .line 158
    throw p2

    .line 159
    :cond_5
    :goto_4
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->J:Z

    .line 160
    .line 161
    return-void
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

.method public final o(Lcom/anagh/openliquid/internal/DragLayer;Landroid/view/View;)Landroid/graphics/Bitmap;
    .locals 13

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-lez v0, :cond_10

    .line 11
    .line 12
    if-gtz v1, :cond_0

    .line 13
    .line 14
    goto/16 :goto_9

    .line 15
    .line 16
    :cond_0
    const/4 v3, 0x1

    .line 17
    const/16 v4, 0x8

    .line 18
    .line 19
    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    div-int v5, v0, v5

    .line 24
    .line 25
    const/4 v6, 0x2

    .line 26
    invoke-static {v6, v5}, Ljava/lang/Math;->max(II)I

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    div-int v4, v1, v4

    .line 35
    .line 36
    invoke-static {v6, v4}, Ljava/lang/Math;->max(II)I

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    iget-boolean v6, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->k:Z

    .line 41
    .line 42
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->k:Z

    .line 43
    .line 44
    iget-object v7, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 45
    .line 46
    const/4 v8, 0x4

    .line 47
    const/4 v9, 0x0

    .line 48
    if-eqz v7, :cond_2

    .line 49
    .line 50
    instance-of v10, v7, Lm3/i;

    .line 51
    .line 52
    if-eqz v10, :cond_1

    .line 53
    .line 54
    check-cast v7, Lm3/i;

    .line 55
    .line 56
    invoke-interface {v7, v3}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 57
    .line 58
    .line 59
    const/4 v7, 0x0

    .line 60
    const/4 v10, 0x1

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    invoke-virtual {v7}, Landroid/view/View;->getVisibility()I

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    iget-object v10, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 67
    .line 68
    invoke-virtual {v10, v8}, Landroid/view/View;->setVisibility(I)V

    .line 69
    .line 70
    .line 71
    :goto_0
    const/4 v10, 0x0

    .line 72
    goto :goto_1

    .line 73
    :cond_2
    const/4 v7, 0x0

    .line 74
    goto :goto_0

    .line 75
    :goto_1
    if-eqz p2, :cond_4

    .line 76
    .line 77
    instance-of v11, p2, Lm3/i;

    .line 78
    .line 79
    if-eqz v11, :cond_3

    .line 80
    .line 81
    move-object v8, p2

    .line 82
    check-cast v8, Lm3/i;

    .line 83
    .line 84
    invoke-interface {v8, v3}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 85
    .line 86
    .line 87
    :goto_2
    const/4 v8, 0x0

    .line 88
    goto :goto_3

    .line 89
    :cond_3
    invoke-virtual {p2}, Landroid/view/View;->getVisibility()I

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    invoke-virtual {p2, v8}, Landroid/view/View;->setVisibility(I)V

    .line 94
    .line 95
    .line 96
    move v8, v3

    .line 97
    const/4 v3, 0x0

    .line 98
    goto :goto_3

    .line 99
    :cond_4
    const/4 v3, 0x0

    .line 100
    goto :goto_2

    .line 101
    :goto_3
    :try_start_0
    sget-object v11, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 102
    .line 103
    invoke-static {v5, v4, v11}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 104
    .line 105
    .line 106
    move-result-object v11
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 107
    :try_start_1
    new-instance v12, Landroid/graphics/Canvas;

    .line 108
    .line 109
    invoke-direct {v12, v11}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 110
    .line 111
    .line 112
    int-to-float v5, v5

    .line 113
    int-to-float v0, v0

    .line 114
    div-float/2addr v5, v0

    .line 115
    int-to-float v0, v4

    .line 116
    int-to-float v1, v1

    .line 117
    div-float/2addr v0, v1

    .line 118
    invoke-virtual {v12, v5, v0}, Landroid/graphics/Canvas;->scale(FF)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1, v12}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 122
    .line 123
    .line 124
    iput-boolean v6, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->k:Z

    .line 125
    .line 126
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 127
    .line 128
    if-eqz p1, :cond_6

    .line 129
    .line 130
    if-eqz v10, :cond_5

    .line 131
    .line 132
    check-cast p1, Lm3/i;

    .line 133
    .line 134
    invoke-interface {p1, v9}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 135
    .line 136
    .line 137
    goto :goto_4

    .line 138
    :cond_5
    invoke-virtual {p1, v7}, Landroid/view/View;->setVisibility(I)V

    .line 139
    .line 140
    .line 141
    :cond_6
    :goto_4
    if-eqz p2, :cond_8

    .line 142
    .line 143
    if-eqz v3, :cond_7

    .line 144
    .line 145
    check-cast p2, Lm3/i;

    .line 146
    .line 147
    invoke-interface {p2, v9}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 148
    .line 149
    .line 150
    return-object v11

    .line 151
    :cond_7
    invoke-virtual {p2, v8}, Landroid/view/View;->setVisibility(I)V

    .line 152
    .line 153
    .line 154
    :cond_8
    return-object v11

    .line 155
    :catchall_0
    move-exception p1

    .line 156
    goto :goto_5

    .line 157
    :catchall_1
    move-exception p1

    .line 158
    move-object v11, v2

    .line 159
    :goto_5
    :try_start_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    invoke-static {v11}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 163
    .line 164
    .line 165
    iput-boolean v6, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->k:Z

    .line 166
    .line 167
    iget-object p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 168
    .line 169
    if-eqz p1, :cond_a

    .line 170
    .line 171
    if-eqz v10, :cond_9

    .line 172
    .line 173
    check-cast p1, Lm3/i;

    .line 174
    .line 175
    invoke-interface {p1, v9}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 176
    .line 177
    .line 178
    goto :goto_6

    .line 179
    :cond_9
    invoke-virtual {p1, v7}, Landroid/view/View;->setVisibility(I)V

    .line 180
    .line 181
    .line 182
    :cond_a
    :goto_6
    if-eqz p2, :cond_10

    .line 183
    .line 184
    if-eqz v3, :cond_b

    .line 185
    .line 186
    check-cast p2, Lm3/i;

    .line 187
    .line 188
    invoke-interface {p2, v9}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 189
    .line 190
    .line 191
    goto :goto_9

    .line 192
    :cond_b
    invoke-virtual {p2, v8}, Landroid/view/View;->setVisibility(I)V

    .line 193
    .line 194
    .line 195
    goto :goto_9

    .line 196
    :catchall_2
    move-exception p1

    .line 197
    iput-boolean v6, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->k:Z

    .line 198
    .line 199
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 200
    .line 201
    if-eqz v0, :cond_d

    .line 202
    .line 203
    if-eqz v10, :cond_c

    .line 204
    .line 205
    check-cast v0, Lm3/i;

    .line 206
    .line 207
    invoke-interface {v0, v9}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 208
    .line 209
    .line 210
    goto :goto_7

    .line 211
    :cond_c
    invoke-virtual {v0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 212
    .line 213
    .line 214
    :cond_d
    :goto_7
    if-eqz p2, :cond_f

    .line 215
    .line 216
    if-eqz v3, :cond_e

    .line 217
    .line 218
    check-cast p2, Lm3/i;

    .line 219
    .line 220
    invoke-interface {p2, v9}, Lm3/i;->setSuppressDrawForCapture(Z)V

    .line 221
    .line 222
    .line 223
    goto :goto_8

    .line 224
    :cond_e
    invoke-virtual {p2, v8}, Landroid/view/View;->setVisibility(I)V

    .line 225
    .line 226
    .line 227
    :cond_f
    :goto_8
    throw p1

    .line 228
    :cond_10
    :goto_9
    return-object v2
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

.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/widget/FrameLayout;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u:Landroid/view/View;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v:Z

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->H:Lcom/anagh/openliquid/internal/p;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v:Z

    .line 23
    .line 24
    :cond_0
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
.end method

.method public final onDetachedFromWindow()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/widget/FrameLayout;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v:Z

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v2, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->H:Lcom/anagh/openliquid/internal/p;

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 16
    .line 17
    .line 18
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v:Z

    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->R:Landroid/animation/ValueAnimator;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 25
    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iput-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->R:Landroid/animation/ValueAnimator;

    .line 29
    .line 30
    :cond_1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->L:Z

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->A(Z)V

    .line 35
    .line 36
    .line 37
    :cond_2
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 38
    .line 39
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->y:F

    .line 40
    .line 41
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z:F

    .line 42
    .line 43
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->A:F

    .line 44
    .line 45
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->B:F

    .line 46
    .line 47
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->C:F

    .line 48
    .line 49
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->D:F

    .line 50
    .line 51
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->E:F

    .line 52
    .line 53
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->F:F

    .line 54
    .line 55
    const/4 v0, -0x1

    .line 56
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->G:I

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
    iput-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->r:Landroid/view/View;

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

.method public final p()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->N:I

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iput v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->O:F

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->Q:Z

    .line 8
    .line 9
    invoke-static {}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->u()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_4

    .line 14
    .line 15
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    invoke-virtual {v2, v1}, Lcom/anagh/openliquid/internal/DragLayer;->setFolderScreenBlurProgress(F)V

    .line 27
    .line 28
    .line 29
    :cond_1
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Launcher;->mBlurWallpaperBackground:Lcom/anagh/openliquid/internal/BlurWallpaperBackground;

    .line 30
    .line 31
    invoke-static {v1}, Lw3/E;->c(Landroid/view/View;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-static {v1}, Lw3/E;->c(Landroid/view/View;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-static {v1}, Lw3/E;->c(Landroid/view/View;)V

    .line 46
    .line 47
    .line 48
    const v1, 0x7f0a0319

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {v0}, Lw3/E;->c(Landroid/view/View;)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->S:Ljava/lang/ref/WeakReference;

    .line 59
    .line 60
    const/4 v1, 0x0

    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Landroid/view/View;

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_2
    move-object v0, v1

    .line 71
    :goto_0
    if-eqz v0, :cond_3

    .line 72
    .line 73
    invoke-static {v0}, Lcom/anagh/openliquid/internal/c3;->j(Landroid/view/View;)V

    .line 74
    .line 75
    .line 76
    :cond_3
    iput-object v1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->S:Ljava/lang/ref/WeakReference;

    .line 77
    .line 78
    :cond_4
    :goto_1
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

.method public final r(IZ)V
    .locals 2

    .line 1
    new-instance v0, Lcom/anagh/openliquid/internal/y;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, p2, v1}, Lcom/anagh/openliquid/internal/y;-><init>(Landroid/view/KeyEvent$Callback;IZI)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->E(Ljava/lang/Runnable;)V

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
.end method

.method public final s()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->J:Z

    .line 9
    .line 10
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->m:Landroid/os/Handler;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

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
.end method

.method public setFloatingCloseProgress(F)V
    .locals 3

    .line 1
    invoke-static {p1}, Lm3/n;->b(F)F

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->e(F)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->n:Landroid/os/Handler;

    .line 20
    .line 21
    new-instance v1, Lcom/anagh/openliquid/internal/w;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-direct {v1, p0, p1, v2}, Lcom/anagh/openliquid/internal/w;-><init>(Lcom/anagh/openliquid/internal/BlurScreenLayout;FI)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 28
    .line 29
    .line 30
    return-void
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

.method public setFolderBlurProgress(F)V
    .locals 3

    .line 1
    invoke-static {p1}, Lm3/n;->b(F)F

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->f(F)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->n:Landroid/os/Handler;

    .line 20
    .line 21
    new-instance v1, Lcom/anagh/openliquid/internal/w;

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    invoke-direct {v1, p0, p1, v2}, Lcom/anagh/openliquid/internal/w;-><init>(Lcom/anagh/openliquid/internal/BlurScreenLayout;FI)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 28
    .line 29
    .line 30
    return-void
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

.method public setSuppressDrawForCapture(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->k:Z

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

.method public final t()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->L:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->J:Z

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0

    .line 18
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 19
    return v0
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

.method public final w()Landroid/graphics/Bitmap;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->s:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    const-string v2, "image"

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-virtual {v0, v2, v3}, Landroid/content/Context;->getDir(Ljava/lang/String;I)Ljava/io/File;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    new-instance v3, Ljava/io/File;

    .line 12
    .line 13
    const-string v4, "blur"

    .line 14
    .line 15
    invoke-direct {v3, v2, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    new-instance v2, Ljava/io/FileInputStream;

    .line 19
    .line 20
    invoke-direct {v2, v3}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 21
    .line 22
    .line 23
    :try_start_1
    invoke-static {v2}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    .line 24
    .line 25
    .line 26
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 27
    :try_start_2
    invoke-virtual {v2}, Ljava/io/FileInputStream;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 28
    .line 29
    .line 30
    goto :goto_3

    .line 31
    :catchall_0
    nop

    .line 32
    goto :goto_3

    .line 33
    :catchall_1
    move-exception v3

    .line 34
    goto :goto_0

    .line 35
    :catchall_2
    move-exception v3

    .line 36
    move-object v2, v1

    .line 37
    :goto_0
    :try_start_3
    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0}, Ll3/f;->y()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :catchall_3
    move-exception v0

    .line 51
    goto :goto_4

    .line 52
    :cond_0
    :goto_1
    if-eqz v2, :cond_1

    .line 53
    .line 54
    :try_start_4
    invoke-virtual {v2}, Ljava/io/FileInputStream;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 55
    .line 56
    .line 57
    goto :goto_2

    .line 58
    :catchall_4
    nop

    .line 59
    :cond_1
    :goto_2
    move-object v0, v1

    .line 60
    :goto_3
    invoke-static {v0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->v(Landroid/graphics/Bitmap;)Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_2

    .line 65
    .line 66
    return-object v0

    .line 67
    :cond_2
    invoke-static {v0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 68
    .line 69
    .line 70
    :try_start_5
    new-instance v0, Landroid/graphics/BitmapFactory$Options;

    .line 71
    .line 72
    invoke-direct {v0}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 73
    .line 74
    .line 75
    sget-object v2, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 76
    .line 77
    iput-object v2, v0, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 78
    .line 79
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    const v3, 0x7f08006b

    .line 84
    .line 85
    .line 86
    invoke-static {v2, v3, v0}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;ILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 87
    .line 88
    .line 89
    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 90
    return-object v0

    .line 91
    :catchall_5
    move-exception v0

    .line 92
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    return-object v1

    .line 96
    :goto_4
    if-eqz v2, :cond_3

    .line 97
    .line 98
    :try_start_6
    invoke-virtual {v2}, Ljava/io/FileInputStream;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 99
    .line 100
    .line 101
    :catchall_6
    :cond_3
    throw v0
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method
