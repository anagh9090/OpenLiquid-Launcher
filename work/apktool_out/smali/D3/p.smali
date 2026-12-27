.class public final LD3/p;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# instance fields
.field public k:Z

.field public final synthetic l:F

.field public final synthetic m:Ljava/lang/Runnable;

.field public final synthetic n:LD3/s;


# direct methods
.method public constructor <init>(LD3/s;FLjava/lang/Runnable;)V
    .locals 0

    .line 1
    iput-object p1, p0, LD3/p;->n:LD3/s;

    .line 2
    .line 3
    iput p2, p0, LD3/p;->l:F

    .line 4
    .line 5
    iput-object p3, p0, LD3/p;->m:Ljava/lang/Runnable;

    .line 6
    .line 7
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput-boolean p1, p0, LD3/p;->k:Z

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
.method public final onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, LD3/p;->k:Z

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

.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 6

    .line 1
    iget-boolean p1, p0, LD3/p;->k:Z

    .line 2
    .line 3
    if-nez p1, :cond_5

    .line 4
    .line 5
    iget-object p1, p0, LD3/p;->n:LD3/s;

    .line 6
    .line 7
    iget v0, p0, LD3/p;->l:F

    .line 8
    .line 9
    invoke-virtual {p1, v0}, LD3/s;->b(F)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p1, LD3/s;->H:Lw3/F;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    const/high16 v3, 0x3f000000    # 0.5f

    .line 16
    .line 17
    if-eqz v1, :cond_2

    .line 18
    .line 19
    const/high16 v4, 0x3f800000    # 1.0f

    .line 20
    .line 21
    cmpl-float v5, v0, v3

    .line 22
    .line 23
    if-lez v5, :cond_0

    .line 24
    .line 25
    invoke-virtual {v1, v4}, Lw3/F;->b(F)V

    .line 26
    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    iget v5, v1, Lw3/F;->g:F

    .line 30
    .line 31
    cmpl-float v5, v5, v4

    .line 32
    .line 33
    if-nez v5, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iput v4, v1, Lw3/F;->g:F

    .line 37
    .line 38
    invoke-virtual {v1, v4}, Lw3/F;->a(F)V

    .line 39
    .line 40
    .line 41
    :goto_0
    invoke-virtual {v1}, Lw3/F;->c()V

    .line 42
    .line 43
    .line 44
    :goto_1
    const/4 v4, 0x0

    .line 45
    iput-boolean v4, v1, Lw3/F;->o:Z

    .line 46
    .line 47
    iput-boolean v4, v1, Lw3/F;->p:Z

    .line 48
    .line 49
    iput-boolean v4, v1, Lw3/F;->n:Z

    .line 50
    .line 51
    iput-object v2, v1, Lw3/F;->h:Lcom/anagh/openliquid/internal/DragLayer;

    .line 52
    .line 53
    iput-object v2, v1, Lw3/F;->i:Lcom/anagh/openliquid/internal/Workspace;

    .line 54
    .line 55
    iput-object v2, v1, Lw3/F;->j:Lcom/anagh/openliquid/internal/Hotseat;

    .line 56
    .line 57
    iput-object v2, v1, Lw3/F;->k:Landroid/view/View;

    .line 58
    .line 59
    :cond_2
    iget-object v1, p1, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 60
    .line 61
    if-eqz v1, :cond_3

    .line 62
    .line 63
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_3

    .line 68
    .line 69
    iget-object v1, p1, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 70
    .line 71
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 72
    .line 73
    .line 74
    :cond_3
    cmpl-float v0, v0, v3

    .line 75
    .line 76
    if-lez v0, :cond_4

    .line 77
    .line 78
    iget-object v0, p1, LD3/s;->d0:Ljava/util/List;

    .line 79
    .line 80
    if-eqz v0, :cond_4

    .line 81
    .line 82
    iget-boolean v1, p1, LD3/s;->G:Z

    .line 83
    .line 84
    if-nez v1, :cond_4

    .line 85
    .line 86
    iget-object v1, p1, LD3/s;->e0:Ljava/lang/String;

    .line 87
    .line 88
    iget-object v3, p1, LD3/s;->f0:Ljava/lang/String;

    .line 89
    .line 90
    iput-object v2, p1, LD3/s;->d0:Ljava/util/List;

    .line 91
    .line 92
    iput-object v2, p1, LD3/s;->e0:Ljava/lang/String;

    .line 93
    .line 94
    iput-object v2, p1, LD3/s;->f0:Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {p1, v1, v3, v0}, LD3/s;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    .line 97
    .line 98
    .line 99
    :cond_4
    iget-object p1, p0, LD3/p;->m:Ljava/lang/Runnable;

    .line 100
    .line 101
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 102
    .line 103
    .line 104
    :cond_5
    return-void
    .line 105
    .line 106
    .line 107
    .line 108
.end method
