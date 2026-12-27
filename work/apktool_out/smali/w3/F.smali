.class public final Lw3/F;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final q:Z


# instance fields
.field public final a:Lcom/anagh/openliquid/internal/Launcher;

.field public final b:LD3/s;

.field public c:Landroid/view/View;

.field public final d:Z

.field public final e:Z

.field public f:I

.field public g:F

.field public h:Lcom/anagh/openliquid/internal/DragLayer;

.field public i:Lcom/anagh/openliquid/internal/Workspace;

.field public j:Lcom/anagh/openliquid/internal/Hotseat;

.field public k:Landroid/view/View;

.field public l:Z

.field public m:Z

.field public n:Z

.field public o:Z

.field public p:Z


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroid/view/animation/PathInterpolator;

    .line 2
    .line 3
    const v1, 0x3e6147ae    # 0.22f

    .line 4
    .line 5
    .line 6
    const/high16 v2, 0x3f800000    # 1.0f

    .line 7
    .line 8
    const v3, 0x3eb851ec    # 0.36f

    .line 9
    .line 10
    .line 11
    invoke-direct {v0, v1, v2, v3, v2}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Landroid/view/animation/PathInterpolator;

    .line 15
    .line 16
    const v1, 0x3ea3d70a    # 0.32f

    .line 17
    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    const v4, 0x3e4ccccd    # 0.2f

    .line 21
    .line 22
    .line 23
    invoke-direct {v0, v1, v3, v4, v2}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    sput-boolean v0, Lw3/F;->q:Z

    .line 28
    .line 29
    return-void
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public constructor <init>(Lcom/anagh/openliquid/internal/Launcher;LD3/s;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lw3/F;->f:I

    .line 6
    .line 7
    const/high16 v0, 0x3f800000    # 1.0f

    .line 8
    .line 9
    iput v0, p0, Lw3/F;->g:F

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lw3/F;->l:Z

    .line 13
    .line 14
    iput-boolean v0, p0, Lw3/F;->m:Z

    .line 15
    .line 16
    iput-boolean v0, p0, Lw3/F;->n:Z

    .line 17
    .line 18
    iput-boolean v0, p0, Lw3/F;->o:Z

    .line 19
    .line 20
    iput-boolean v0, p0, Lw3/F;->p:Z

    .line 21
    .line 22
    iput-object p1, p0, Lw3/F;->a:Lcom/anagh/openliquid/internal/Launcher;

    .line 23
    .line 24
    iput-object p2, p0, Lw3/F;->b:LD3/s;

    .line 25
    .line 26
    const/4 p2, 0x0

    .line 27
    iput-object p2, p0, Lw3/F;->c:Landroid/view/View;

    .line 28
    .line 29
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 30
    .line 31
    const/16 v1, 0x1f

    .line 32
    .line 33
    const/4 v2, 0x1

    .line 34
    if-lt p2, v1, :cond_0

    .line 35
    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    iget-boolean p2, p1, Lcom/anagh/openliquid/internal/Launcher;->isRenderEffectSupport:Z

    .line 39
    .line 40
    if-eqz p2, :cond_0

    .line 41
    .line 42
    const/4 p2, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const/4 p2, 0x0

    .line 45
    :goto_0
    iput-boolean p2, p0, Lw3/F;->e:Z

    .line 46
    .line 47
    sget-boolean p2, Lw3/F;->q:Z

    .line 48
    .line 49
    if-eqz p2, :cond_1

    .line 50
    .line 51
    invoke-static {p1}, Lw3/F;->f(Landroid/content/Context;)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_1

    .line 56
    .line 57
    const/4 v0, 0x1

    .line 58
    :cond_1
    iput-boolean v0, p0, Lw3/F;->d:Z

    .line 59
    .line 60
    return-void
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

.method public static f(Landroid/content/Context;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    :try_start_0
    const-string v1, "activity"

    .line 6
    .line 7
    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Landroid/app/ActivityManager;

    .line 12
    .line 13
    if-eqz p0, :cond_3

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/app/ActivityManager;->isLowRamDevice()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    return v0

    .line 22
    :cond_1
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Ljava/lang/Runtime;->availableProcessors()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const/4 v2, 0x4

    .line 31
    if-ge v1, v2, :cond_2

    .line 32
    .line 33
    return v0

    .line 34
    :cond_2
    new-instance v1, Landroid/app/ActivityManager$MemoryInfo;

    .line 35
    .line 36
    invoke-direct {v1}, Landroid/app/ActivityManager$MemoryInfo;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v1}, Landroid/app/ActivityManager;->getMemoryInfo(Landroid/app/ActivityManager$MemoryInfo;)V

    .line 40
    .line 41
    .line 42
    iget-wide v1, v1, Landroid/app/ActivityManager$MemoryInfo;->totalMem:J

    .line 43
    .line 44
    const-wide v3, 0xc0000000L

    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    cmp-long p0, v1, v3

    .line 50
    .line 51
    if-gez p0, :cond_3

    .line 52
    .line 53
    return v0

    .line 54
    :cond_3
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    .line 56
    const/16 v1, 0x1d

    .line 57
    .line 58
    if-lt p0, v1, :cond_4

    .line 59
    .line 60
    const/4 p0, 0x1

    .line 61
    return p0

    .line 62
    :catchall_0
    :cond_4
    return v0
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


# virtual methods
.method public final a(F)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lw3/F;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/high16 v0, 0x3f800000    # 1.0f

    .line 8
    .line 9
    cmpl-float v1, p1, v0

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    iget v1, p0, Lw3/F;->g:F

    .line 14
    .line 15
    cmpl-float v0, v1, v0

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto :goto_3

    .line 20
    :cond_0
    iget-object v0, p0, Lw3/F;->a:Lcom/anagh/openliquid/internal/Launcher;

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    goto :goto_3

    .line 25
    :cond_1
    iget-boolean v1, p0, Lw3/F;->o:Z

    .line 26
    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    iget-object v1, p0, Lw3/F;->i:Lcom/anagh/openliquid/internal/Workspace;

    .line 30
    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    :goto_0
    if-eqz v1, :cond_3

    .line 39
    .line 40
    invoke-static {v1, p1}, Lcom/anagh/openliquid/internal/f3;->F(Landroid/view/View;F)V

    .line 41
    .line 42
    .line 43
    invoke-static {v1, p1}, Lcom/anagh/openliquid/internal/f3;->G(Landroid/view/View;F)V

    .line 44
    .line 45
    .line 46
    :cond_3
    iget-boolean v1, p0, Lw3/F;->o:Z

    .line 47
    .line 48
    if-eqz v1, :cond_4

    .line 49
    .line 50
    iget-object v1, p0, Lw3/F;->j:Lcom/anagh/openliquid/internal/Hotseat;

    .line 51
    .line 52
    if-eqz v1, :cond_4

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_4
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    :goto_1
    if-eqz v1, :cond_5

    .line 60
    .line 61
    invoke-static {v1, p1}, Lcom/anagh/openliquid/internal/f3;->F(Landroid/view/View;F)V

    .line 62
    .line 63
    .line 64
    invoke-static {v1, p1}, Lcom/anagh/openliquid/internal/f3;->G(Landroid/view/View;F)V

    .line 65
    .line 66
    .line 67
    :cond_5
    iget-boolean v1, p0, Lw3/F;->o:Z

    .line 68
    .line 69
    if-eqz v1, :cond_6

    .line 70
    .line 71
    iget-object v1, p0, Lw3/F;->k:Landroid/view/View;

    .line 72
    .line 73
    if-eqz v1, :cond_6

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_6
    const v1, 0x7f0a0319

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    :goto_2
    if-eqz v1, :cond_7

    .line 84
    .line 85
    invoke-static {v1, p1}, Lcom/anagh/openliquid/internal/f3;->F(Landroid/view/View;F)V

    .line 86
    .line 87
    .line 88
    invoke-static {v1, p1}, Lcom/anagh/openliquid/internal/f3;->G(Landroid/view/View;F)V

    .line 89
    .line 90
    .line 91
    :cond_7
    :goto_3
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
.end method

.method public final b(F)V
    .locals 6

    .line 1
    iget-object v0, p0, Lw3/F;->a:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_c

    .line 6
    .line 7
    :cond_0
    const/high16 v1, 0x3f800000    # 1.0f

    .line 8
    .line 9
    invoke-static {v1, p1}, Ljava/lang/Math;->min(FF)F

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-static {v2, p1}, Ljava/lang/Math;->max(FF)F

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iget-boolean v3, p0, Lw3/F;->o:Z

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    const/4 v5, 0x1

    .line 22
    if-eqz v3, :cond_1

    .line 23
    .line 24
    iget-boolean v3, p0, Lw3/F;->m:Z

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-virtual {p0}, Lw3/F;->g()Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_2

    .line 32
    .line 33
    invoke-virtual {p0}, Lw3/F;->h()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    const/4 v3, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    const/4 v3, 0x0

    .line 42
    :goto_0
    if-eqz v3, :cond_3

    .line 43
    .line 44
    const v3, 0x3d23d710    # 0.04000002f

    .line 45
    .line 46
    .line 47
    mul-float v3, v3, p1

    .line 48
    .line 49
    sub-float v3, v1, v3

    .line 50
    .line 51
    iput v3, p0, Lw3/F;->g:F

    .line 52
    .line 53
    invoke-virtual {p0, v3}, Lw3/F;->a(F)V

    .line 54
    .line 55
    .line 56
    :cond_3
    iget-boolean v3, p0, Lw3/F;->e:Z

    .line 57
    .line 58
    if-eqz v3, :cond_14

    .line 59
    .line 60
    if-eqz v3, :cond_18

    .line 61
    .line 62
    iget-boolean v2, p0, Lw3/F;->o:Z

    .line 63
    .line 64
    if-eqz v2, :cond_4

    .line 65
    .line 66
    iget-boolean v2, p0, Lw3/F;->l:Z

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_4
    invoke-virtual {p0}, Lw3/F;->i()Z

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    :goto_1
    const v3, 0x3c75c28f    # 0.015f

    .line 74
    .line 75
    .line 76
    cmpg-float v3, p1, v3

    .line 77
    .line 78
    if-gtz v3, :cond_5

    .line 79
    .line 80
    invoke-virtual {p0}, Lw3/F;->d()V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_5
    if-eqz v2, :cond_6

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->showBlurWallpaperBackground(F)V

    .line 87
    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_6
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/Launcher;->showBlurWallpaperBackground(F)V

    .line 91
    .line 92
    .line 93
    :goto_2
    const/high16 v1, 0x41c00000    # 24.0f

    .line 94
    .line 95
    mul-float p1, p1, v1

    .line 96
    .line 97
    const/high16 v1, 0x41000000    # 8.0f

    .line 98
    .line 99
    cmpg-float v1, p1, v1

    .line 100
    .line 101
    if-gtz v1, :cond_7

    .line 102
    .line 103
    const/4 v1, 0x2

    .line 104
    goto :goto_3

    .line 105
    :cond_7
    const/4 v1, 0x4

    .line 106
    :goto_3
    int-to-float v2, v1

    .line 107
    div-float/2addr p1, v2

    .line 108
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    mul-int p1, p1, v1

    .line 113
    .line 114
    const/16 v1, 0x18

    .line 115
    .line 116
    invoke-static {p1, v1}, Ljava/lang/Math;->min(II)I

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    iget v1, p0, Lw3/F;->f:I

    .line 121
    .line 122
    if-ne p1, v1, :cond_8

    .line 123
    .line 124
    goto/16 :goto_c

    .line 125
    .line 126
    :cond_8
    iput p1, p0, Lw3/F;->f:I

    .line 127
    .line 128
    iget-boolean v1, p0, Lw3/F;->o:Z

    .line 129
    .line 130
    if-eqz v1, :cond_9

    .line 131
    .line 132
    iget-boolean v1, p0, Lw3/F;->n:Z

    .line 133
    .line 134
    goto :goto_6

    .line 135
    :cond_9
    if-nez v0, :cond_a

    .line 136
    .line 137
    goto :goto_5

    .line 138
    :cond_a
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    if-eqz v1, :cond_c

    .line 143
    .line 144
    iget-object v2, p0, Lw3/F;->b:LD3/s;

    .line 145
    .line 146
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    :goto_4
    if-eqz v2, :cond_c

    .line 151
    .line 152
    if-ne v2, v1, :cond_b

    .line 153
    .line 154
    const/4 v4, 0x1

    .line 155
    goto :goto_5

    .line 156
    :cond_b
    invoke-interface {v2}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    goto :goto_4

    .line 161
    :cond_c
    :goto_5
    move v1, v4

    .line 162
    :goto_6
    if-eqz v1, :cond_11

    .line 163
    .line 164
    iget-boolean v1, p0, Lw3/F;->o:Z

    .line 165
    .line 166
    if-eqz v1, :cond_d

    .line 167
    .line 168
    iget-object v1, p0, Lw3/F;->i:Lcom/anagh/openliquid/internal/Workspace;

    .line 169
    .line 170
    if-eqz v1, :cond_d

    .line 171
    .line 172
    goto :goto_7

    .line 173
    :cond_d
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    :goto_7
    iget-boolean v2, p0, Lw3/F;->o:Z

    .line 178
    .line 179
    if-eqz v2, :cond_e

    .line 180
    .line 181
    iget-object v2, p0, Lw3/F;->j:Lcom/anagh/openliquid/internal/Hotseat;

    .line 182
    .line 183
    if-eqz v2, :cond_e

    .line 184
    .line 185
    goto :goto_8

    .line 186
    :cond_e
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    :goto_8
    iget-boolean v3, p0, Lw3/F;->o:Z

    .line 191
    .line 192
    if-eqz v3, :cond_f

    .line 193
    .line 194
    iget-object v3, p0, Lw3/F;->k:Landroid/view/View;

    .line 195
    .line 196
    if-eqz v3, :cond_f

    .line 197
    .line 198
    goto :goto_9

    .line 199
    :cond_f
    const v3, 0x7f0a0319

    .line 200
    .line 201
    .line 202
    invoke-virtual {v0, v3}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 203
    .line 204
    .line 205
    move-result-object v3

    .line 206
    :goto_9
    if-nez p1, :cond_10

    .line 207
    .line 208
    invoke-static {v1}, Lw3/E;->c(Landroid/view/View;)V

    .line 209
    .line 210
    .line 211
    invoke-static {v2}, Lw3/E;->c(Landroid/view/View;)V

    .line 212
    .line 213
    .line 214
    invoke-static {v3}, Lw3/E;->c(Landroid/view/View;)V

    .line 215
    .line 216
    .line 217
    return-void

    .line 218
    :cond_10
    invoke-static {p1, v1}, Lw3/E;->a(ILandroid/view/View;)V

    .line 219
    .line 220
    .line 221
    invoke-static {p1, v2}, Lw3/E;->b(ILandroid/view/View;)V

    .line 222
    .line 223
    .line 224
    invoke-static {p1, v3}, Lw3/E;->b(ILandroid/view/View;)V

    .line 225
    .line 226
    .line 227
    return-void

    .line 228
    :cond_11
    iget-boolean v1, p0, Lw3/F;->o:Z

    .line 229
    .line 230
    if-eqz v1, :cond_12

    .line 231
    .line 232
    iget-object v1, p0, Lw3/F;->h:Lcom/anagh/openliquid/internal/DragLayer;

    .line 233
    .line 234
    if-eqz v1, :cond_12

    .line 235
    .line 236
    goto :goto_a

    .line 237
    :cond_12
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 238
    .line 239
    .line 240
    move-result-object v1

    .line 241
    :goto_a
    if-eqz v1, :cond_18

    .line 242
    .line 243
    if-nez p1, :cond_13

    .line 244
    .line 245
    sget-object p1, Lw3/E;->a:Landroid/util/SparseArray;

    .line 246
    .line 247
    invoke-static {v1}, Lcom/anagh/openliquid/internal/c3;->j(Landroid/view/View;)V

    .line 248
    .line 249
    .line 250
    return-void

    .line 251
    :cond_13
    invoke-static {p1, v1}, Lw3/E;->a(ILandroid/view/View;)V

    .line 252
    .line 253
    .line 254
    return-void

    .line 255
    :cond_14
    iget-boolean v3, p0, Lw3/F;->p:Z

    .line 256
    .line 257
    if-nez v3, :cond_15

    .line 258
    .line 259
    const v3, 0x3a83126f    # 0.001f

    .line 260
    .line 261
    .line 262
    cmpl-float v3, p1, v3

    .line 263
    .line 264
    if-lez v3, :cond_16

    .line 265
    .line 266
    :cond_15
    const v2, 0x3c23d70a    # 0.01f

    .line 267
    .line 268
    .line 269
    invoke-static {v2, p1}, Ljava/lang/Math;->max(FF)F

    .line 270
    .line 271
    .line 272
    move-result v2

    .line 273
    :cond_16
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/Launcher;->showFolderBlurBackground(F)V

    .line 274
    .line 275
    .line 276
    iget-boolean p1, p0, Lw3/F;->o:Z

    .line 277
    .line 278
    if-eqz p1, :cond_17

    .line 279
    .line 280
    iget-boolean p1, p0, Lw3/F;->l:Z

    .line 281
    .line 282
    goto :goto_b

    .line 283
    :cond_17
    invoke-virtual {p0}, Lw3/F;->i()Z

    .line 284
    .line 285
    .line 286
    move-result p1

    .line 287
    :goto_b
    if-eqz p1, :cond_18

    .line 288
    .line 289
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->showBlurWallpaperBackground(F)V

    .line 290
    .line 291
    .line 292
    :cond_18
    :goto_c
    return-void
.end method

.method public final c()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lw3/F;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lw3/F;->d()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lw3/F;->a:Lcom/anagh/openliquid/internal/Launcher;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurBackground()Lcom/anagh/openliquid/internal/BlurScreenLayout;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurBackground()Lcom/anagh/openliquid/internal/BlurScreenLayout;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-virtual {v1, v2, v2}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->r(IZ)V

    .line 24
    .line 25
    .line 26
    :cond_1
    if-eqz v0, :cond_4

    .line 27
    .line 28
    iget-boolean v1, p0, Lw3/F;->o:Z

    .line 29
    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    iget-boolean v1, p0, Lw3/F;->l:Z

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    invoke-virtual {p0}, Lw3/F;->i()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    :goto_0
    if-eqz v1, :cond_3

    .line 40
    .line 41
    const/high16 v1, 0x3f800000    # 1.0f

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->showBlurWallpaperBackground(F)V

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_3
    const/4 v1, 0x0

    .line 48
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->showBlurWallpaperBackground(F)V

    .line 49
    .line 50
    .line 51
    :cond_4
    :goto_1
    const/4 v0, -0x1

    .line 52
    iput v0, p0, Lw3/F;->f:I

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
.end method

.method public final d()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lw3/F;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_b

    .line 4
    .line 5
    iget-object v0, p0, Lw3/F;->a:Lcom/anagh/openliquid/internal/Launcher;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_5

    .line 10
    .line 11
    :cond_0
    iget-boolean v1, p0, Lw3/F;->o:Z

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    iget-object v1, p0, Lw3/F;->h:Lcom/anagh/openliquid/internal/DragLayer;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    :goto_0
    if-eqz v1, :cond_2

    .line 25
    .line 26
    sget-object v2, Lw3/E;->a:Landroid/util/SparseArray;

    .line 27
    .line 28
    invoke-static {v1}, Lcom/anagh/openliquid/internal/c3;->j(Landroid/view/View;)V

    .line 29
    .line 30
    .line 31
    :cond_2
    iget-boolean v1, p0, Lw3/F;->o:Z

    .line 32
    .line 33
    if-eqz v1, :cond_3

    .line 34
    .line 35
    iget-object v1, p0, Lw3/F;->i:Lcom/anagh/openliquid/internal/Workspace;

    .line 36
    .line 37
    if-eqz v1, :cond_3

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    :goto_1
    if-eqz v1, :cond_4

    .line 45
    .line 46
    sget-object v2, Lw3/E;->a:Landroid/util/SparseArray;

    .line 47
    .line 48
    invoke-static {v1}, Lcom/anagh/openliquid/internal/c3;->j(Landroid/view/View;)V

    .line 49
    .line 50
    .line 51
    :cond_4
    iget-boolean v1, p0, Lw3/F;->o:Z

    .line 52
    .line 53
    if-eqz v1, :cond_5

    .line 54
    .line 55
    iget-object v1, p0, Lw3/F;->j:Lcom/anagh/openliquid/internal/Hotseat;

    .line 56
    .line 57
    if-eqz v1, :cond_5

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_5
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    :goto_2
    if-eqz v1, :cond_6

    .line 65
    .line 66
    sget-object v2, Lw3/E;->a:Landroid/util/SparseArray;

    .line 67
    .line 68
    invoke-static {v1}, Lcom/anagh/openliquid/internal/c3;->j(Landroid/view/View;)V

    .line 69
    .line 70
    .line 71
    :cond_6
    iget-boolean v1, p0, Lw3/F;->o:Z

    .line 72
    .line 73
    if-eqz v1, :cond_7

    .line 74
    .line 75
    iget-object v1, p0, Lw3/F;->k:Landroid/view/View;

    .line 76
    .line 77
    if-eqz v1, :cond_7

    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_7
    const v1, 0x7f0a0319

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    :goto_3
    if-eqz v1, :cond_8

    .line 88
    .line 89
    sget-object v2, Lw3/E;->a:Landroid/util/SparseArray;

    .line 90
    .line 91
    invoke-static {v1}, Lcom/anagh/openliquid/internal/c3;->j(Landroid/view/View;)V

    .line 92
    .line 93
    .line 94
    :cond_8
    const/4 v1, 0x0

    .line 95
    iput v1, p0, Lw3/F;->f:I

    .line 96
    .line 97
    iget-boolean v1, p0, Lw3/F;->o:Z

    .line 98
    .line 99
    if-eqz v1, :cond_9

    .line 100
    .line 101
    iget-boolean v1, p0, Lw3/F;->l:Z

    .line 102
    .line 103
    goto :goto_4

    .line 104
    :cond_9
    invoke-virtual {p0}, Lw3/F;->i()Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    :goto_4
    if-eqz v1, :cond_a

    .line 109
    .line 110
    const/high16 v1, 0x3f800000    # 1.0f

    .line 111
    .line 112
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->showBlurWallpaperBackground(F)V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :cond_a
    const/4 v1, 0x0

    .line 117
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Launcher;->showBlurWallpaperBackground(F)V

    .line 118
    .line 119
    .line 120
    :cond_b
    :goto_5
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

.method public final e()V
    .locals 2

    .line 1
    iget v0, p0, Lw3/F;->g:F

    .line 2
    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    .line 5
    cmpl-float v0, v0, v1

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iput v1, p0, Lw3/F;->g:F

    .line 11
    .line 12
    invoke-virtual {p0, v1}, Lw3/F;->a(F)V

    .line 13
    .line 14
    .line 15
    :goto_0
    invoke-virtual {p0}, Lw3/F;->c()V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-boolean v0, p0, Lw3/F;->o:Z

    .line 20
    .line 21
    iput-boolean v0, p0, Lw3/F;->p:Z

    .line 22
    .line 23
    iput-boolean v0, p0, Lw3/F;->n:Z

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    iput-object v0, p0, Lw3/F;->h:Lcom/anagh/openliquid/internal/DragLayer;

    .line 27
    .line 28
    iput-object v0, p0, Lw3/F;->i:Lcom/anagh/openliquid/internal/Workspace;

    .line 29
    .line 30
    iput-object v0, p0, Lw3/F;->j:Lcom/anagh/openliquid/internal/Hotseat;

    .line 31
    .line 32
    iput-object v0, p0, Lw3/F;->k:Landroid/view/View;

    .line 33
    .line 34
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

.method public final g()Z
    .locals 1

    .line 1
    sget-boolean v0, Lw3/F;->q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lw3/F;->d:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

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

.method public final h()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lw3/F;->i()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    return v0

    .line 9
    :cond_0
    iget-object v0, p0, Lw3/F;->c:Landroid/view/View;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    return v1

    .line 15
    :cond_1
    :goto_0
    if-eqz v0, :cond_4

    .line 16
    .line 17
    instance-of v2, v0, Lcom/anagh/openliquid/internal/CellLayout;

    .line 18
    .line 19
    if-nez v2, :cond_4

    .line 20
    .line 21
    instance-of v2, v0, Lcom/anagh/openliquid/internal/Hotseat;

    .line 22
    .line 23
    if-nez v2, :cond_4

    .line 24
    .line 25
    instance-of v2, v0, Lcom/anagh/openliquid/internal/Workspace;

    .line 26
    .line 27
    if-eqz v2, :cond_2

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    instance-of v2, v0, Landroid/view/View;

    .line 35
    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    check-cast v0, Landroid/view/View;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_3
    const/4 v0, 0x0

    .line 42
    goto :goto_0

    .line 43
    :cond_4
    :goto_1
    return v1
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

.method public final i()Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lw3/F;->a:Lcom/anagh/openliquid/internal/Launcher;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->isOpeningLeftPage()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    return v0

    .line 13
    :cond_0
    iget-object v1, p0, Lw3/F;->c:Landroid/view/View;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    return v2

    .line 19
    :cond_1
    :goto_0
    if-eqz v1, :cond_5

    .line 20
    .line 21
    instance-of v3, v1, Lo3/d;

    .line 22
    .line 23
    if-nez v3, :cond_4

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    const-string v4, "leftpage"

    .line 34
    .line 35
    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-nez v3, :cond_4

    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    const-string v4, "LeftPage"

    .line 50
    .line 51
    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-eqz v3, :cond_2

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    instance-of v3, v1, Landroid/view/View;

    .line 63
    .line 64
    if-eqz v3, :cond_3

    .line 65
    .line 66
    check-cast v1, Landroid/view/View;

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    const/4 v1, 0x0

    .line 70
    goto :goto_0

    .line 71
    :cond_4
    :goto_1
    return v0

    .line 72
    :cond_5
    return v2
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

.method public final j(Z)V
    .locals 6

    .line 1
    iput-boolean p1, p0, Lw3/F;->p:Z

    .line 2
    .line 3
    iget-object v0, p0, Lw3/F;->a:Lcom/anagh/openliquid/internal/Launcher;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iput-boolean v1, p0, Lw3/F;->o:Z

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iput-object v2, p0, Lw3/F;->h:Lcom/anagh/openliquid/internal/DragLayer;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iput-object v2, p0, Lw3/F;->i:Lcom/anagh/openliquid/internal/Workspace;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    iput-object v2, p0, Lw3/F;->j:Lcom/anagh/openliquid/internal/Hotseat;

    .line 28
    .line 29
    const v2, 0x7f0a0319

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    iput-object v3, p0, Lw3/F;->k:Landroid/view/View;

    .line 37
    .line 38
    invoke-virtual {p0}, Lw3/F;->i()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    iput-boolean v3, p0, Lw3/F;->l:Z

    .line 43
    .line 44
    invoke-virtual {p0}, Lw3/F;->g()Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    const/4 v4, 0x1

    .line 49
    if-eqz v3, :cond_1

    .line 50
    .line 51
    iget-boolean v3, p0, Lw3/F;->l:Z

    .line 52
    .line 53
    if-nez v3, :cond_1

    .line 54
    .line 55
    invoke-virtual {p0}, Lw3/F;->h()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_1

    .line 60
    .line 61
    const/4 v3, 0x1

    .line 62
    goto :goto_0

    .line 63
    :cond_1
    const/4 v3, 0x0

    .line 64
    :goto_0
    iput-boolean v3, p0, Lw3/F;->m:Z

    .line 65
    .line 66
    if-nez v0, :cond_2

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_2
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    if-eqz v3, :cond_4

    .line 74
    .line 75
    iget-object v5, p0, Lw3/F;->b:LD3/s;

    .line 76
    .line 77
    invoke-virtual {v5}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    :goto_1
    if-eqz v5, :cond_4

    .line 82
    .line 83
    if-ne v5, v3, :cond_3

    .line 84
    .line 85
    const/4 v1, 0x1

    .line 86
    goto :goto_2

    .line 87
    :cond_3
    invoke-interface {v5}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    goto :goto_1

    .line 92
    :cond_4
    :goto_2
    iput-boolean v1, p0, Lw3/F;->n:Z

    .line 93
    .line 94
    iput-boolean v4, p0, Lw3/F;->o:Z

    .line 95
    .line 96
    iget-boolean v1, p0, Lw3/F;->m:Z

    .line 97
    .line 98
    if-eqz v1, :cond_a

    .line 99
    .line 100
    invoke-virtual {p0}, Lw3/F;->g()Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_c

    .line 105
    .line 106
    iget-boolean v1, p0, Lw3/F;->o:Z

    .line 107
    .line 108
    if-eqz v1, :cond_5

    .line 109
    .line 110
    iget-object v1, p0, Lw3/F;->i:Lcom/anagh/openliquid/internal/Workspace;

    .line 111
    .line 112
    if-eqz v1, :cond_5

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_5
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    :goto_3
    const/high16 v3, 0x3f000000    # 0.5f

    .line 120
    .line 121
    if-eqz v1, :cond_6

    .line 122
    .line 123
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 124
    .line 125
    .line 126
    move-result v4

    .line 127
    if-lez v4, :cond_6

    .line 128
    .line 129
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    if-lez v4, :cond_6

    .line 134
    .line 135
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 136
    .line 137
    .line 138
    move-result v4

    .line 139
    int-to-float v4, v4

    .line 140
    mul-float v4, v4, v3

    .line 141
    .line 142
    invoke-virtual {v1, v4}, Landroid/view/View;->setPivotX(F)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 146
    .line 147
    .line 148
    move-result v4

    .line 149
    int-to-float v4, v4

    .line 150
    mul-float v4, v4, v3

    .line 151
    .line 152
    invoke-virtual {v1, v4}, Landroid/view/View;->setPivotY(F)V

    .line 153
    .line 154
    .line 155
    :cond_6
    iget-boolean v1, p0, Lw3/F;->o:Z

    .line 156
    .line 157
    if-eqz v1, :cond_7

    .line 158
    .line 159
    iget-object v1, p0, Lw3/F;->j:Lcom/anagh/openliquid/internal/Hotseat;

    .line 160
    .line 161
    if-eqz v1, :cond_7

    .line 162
    .line 163
    goto :goto_4

    .line 164
    :cond_7
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    :goto_4
    if-eqz v1, :cond_8

    .line 169
    .line 170
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 171
    .line 172
    .line 173
    move-result v4

    .line 174
    if-lez v4, :cond_8

    .line 175
    .line 176
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 177
    .line 178
    .line 179
    move-result v4

    .line 180
    if-lez v4, :cond_8

    .line 181
    .line 182
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 183
    .line 184
    .line 185
    move-result v4

    .line 186
    int-to-float v4, v4

    .line 187
    mul-float v4, v4, v3

    .line 188
    .line 189
    invoke-virtual {v1, v4}, Landroid/view/View;->setPivotX(F)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 193
    .line 194
    .line 195
    move-result v4

    .line 196
    int-to-float v4, v4

    .line 197
    mul-float v4, v4, v3

    .line 198
    .line 199
    invoke-virtual {v1, v4}, Landroid/view/View;->setPivotY(F)V

    .line 200
    .line 201
    .line 202
    :cond_8
    iget-boolean v1, p0, Lw3/F;->o:Z

    .line 203
    .line 204
    if-eqz v1, :cond_9

    .line 205
    .line 206
    iget-object v1, p0, Lw3/F;->k:Landroid/view/View;

    .line 207
    .line 208
    if-eqz v1, :cond_9

    .line 209
    .line 210
    goto :goto_5

    .line 211
    :cond_9
    invoke-virtual {v0, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    :goto_5
    if-eqz v1, :cond_c

    .line 216
    .line 217
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 218
    .line 219
    .line 220
    move-result v2

    .line 221
    if-lez v2, :cond_c

    .line 222
    .line 223
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 224
    .line 225
    .line 226
    move-result v2

    .line 227
    if-lez v2, :cond_c

    .line 228
    .line 229
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 230
    .line 231
    .line 232
    move-result v2

    .line 233
    int-to-float v2, v2

    .line 234
    mul-float v2, v2, v3

    .line 235
    .line 236
    invoke-virtual {v1, v2}, Landroid/view/View;->setPivotX(F)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 240
    .line 241
    .line 242
    move-result v2

    .line 243
    int-to-float v2, v2

    .line 244
    mul-float v2, v2, v3

    .line 245
    .line 246
    invoke-virtual {v1, v2}, Landroid/view/View;->setPivotY(F)V

    .line 247
    .line 248
    .line 249
    goto :goto_6

    .line 250
    :cond_a
    iget v1, p0, Lw3/F;->g:F

    .line 251
    .line 252
    const/high16 v2, 0x3f800000    # 1.0f

    .line 253
    .line 254
    cmpl-float v1, v1, v2

    .line 255
    .line 256
    if-nez v1, :cond_b

    .line 257
    .line 258
    goto :goto_6

    .line 259
    :cond_b
    iput v2, p0, Lw3/F;->g:F

    .line 260
    .line 261
    invoke-virtual {p0, v2}, Lw3/F;->a(F)V

    .line 262
    .line 263
    .line 264
    :cond_c
    :goto_6
    if-eqz p1, :cond_d

    .line 265
    .line 266
    iget-boolean p1, p0, Lw3/F;->e:Z

    .line 267
    .line 268
    if-nez p1, :cond_d

    .line 269
    .line 270
    const p1, 0x3c23d70a    # 0.01f

    .line 271
    .line 272
    .line 273
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/Launcher;->showFolderBlurBackground(F)V

    .line 274
    .line 275
    .line 276
    :cond_d
    return-void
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
