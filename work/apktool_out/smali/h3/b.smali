.class public final Lh3/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lcom/anagh/openliquid/internal/allapps/AllAppsRecyclerView;

.field public final b:Lh3/l;

.field public c:I

.field public d:Ljava/lang/String;

.field public e:Ljava/lang/String;

.field public f:Z

.field public g:Z

.field public final h:Ljava/util/HashSet;

.field public i:I

.field public final j:[I

.field public final k:Lh3/a;

.field public final l:Lh3/a;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/allapps/AllAppsRecyclerView;Lh3/l;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lh3/b;->c:I

    .line 6
    .line 7
    new-instance v0, Ljava/util/HashSet;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lh3/b;->h:Ljava/util/HashSet;

    .line 13
    .line 14
    const/16 v0, 0xa

    .line 15
    .line 16
    new-array v0, v0, [I

    .line 17
    .line 18
    iput-object v0, p0, Lh3/b;->j:[I

    .line 19
    .line 20
    new-instance v0, Lh3/a;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-direct {v0, p0, v1}, Lh3/a;-><init>(Lh3/b;I)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lh3/b;->k:Lh3/a;

    .line 27
    .line 28
    new-instance v0, Lh3/a;

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    invoke-direct {v0, p0, v1}, Lh3/a;-><init>(Lh3/b;I)V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lh3/b;->l:Lh3/a;

    .line 35
    .line 36
    iput-object p1, p0, Lh3/b;->a:Lcom/anagh/openliquid/internal/allapps/AllAppsRecyclerView;

    .line 37
    .line 38
    iput-object p2, p0, Lh3/b;->b:Lh3/l;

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
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    iget-object v0, p0, Lh3/b;->h:Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/anagh/openliquid/internal/o;

    .line 18
    .line 19
    iget-object v2, p0, Lh3/b;->a:Lcom/anagh/openliquid/internal/allapps/AllAppsRecyclerView;

    .line 20
    .line 21
    move-object v3, v1

    .line 22
    check-cast v3, Landroid/view/View;

    .line 23
    .line 24
    invoke-virtual {v2, v3}, Landroidx/recyclerview/widget/RecyclerView;->R(Landroid/view/View;)Lr0/e0;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    invoke-virtual {v2}, Lr0/e0;->q()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    const/4 v2, -0x1

    .line 36
    :goto_1
    const/4 v3, 0x1

    .line 37
    invoke-virtual {p0, v1, v2, v3}, Lh3/b;->b(Lcom/anagh/openliquid/internal/o;IZ)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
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
.end method

.method public final b(Lcom/anagh/openliquid/internal/o;IZ)V
    .locals 3

    .line 1
    sget-object v0, Lcom/anagh/openliquid/internal/u0;->n:Lcom/anagh/openliquid/internal/u0;

    .line 2
    .line 3
    iget-object v1, p0, Lh3/b;->d:Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    const/4 v1, -0x1

    .line 8
    if-le p2, v1, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, Lh3/b;->b:Lh3/l;

    .line 11
    .line 12
    iget-object v1, v1, Lh3/l;->e:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v1, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    check-cast p2, Lh3/h;

    .line 19
    .line 20
    iget-object v1, p2, Lh3/h;->d:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v2, p0, Lh3/b;->d:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    iget p2, p2, Lh3/h;->a:I

    .line 31
    .line 32
    iget v1, p0, Lh3/b;->c:I

    .line 33
    .line 34
    if-ne p2, v1, :cond_0

    .line 35
    .line 36
    sget-object p2, Lcom/anagh/openliquid/internal/u0;->p:Lcom/anagh/openliquid/internal/u0;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    sget-object p2, Lcom/anagh/openliquid/internal/u0;->q:Lcom/anagh/openliquid/internal/u0;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    move-object p2, v0

    .line 43
    :goto_0
    check-cast p1, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 44
    .line 45
    iget-object v1, p1, Lcom/anagh/openliquid/internal/BubbleTextView;->Q0:Landroid/graphics/drawable/Drawable;

    .line 46
    .line 47
    instance-of v2, v1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;

    .line 48
    .line 49
    if-nez v2, :cond_2

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    check-cast v1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;

    .line 53
    .line 54
    const/high16 v2, 0x3f800000    # 1.0f

    .line 55
    .line 56
    if-eqz p3, :cond_4

    .line 57
    .line 58
    iget-object p3, v1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->d:Lcom/anagh/openliquid/internal/u0;

    .line 59
    .line 60
    invoke-virtual {v1, p2}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->a(Lcom/anagh/openliquid/internal/u0;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_5

    .line 65
    .line 66
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->withLayer()Landroid/view/ViewPropertyAnimator;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1, v2}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {p1, v2}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    if-ne p2, v0, :cond_3

    .line 86
    .line 87
    invoke-static {p3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    sget-object v0, Lcom/anagh/openliquid/internal/u0;->p:Lcom/anagh/openliquid/internal/u0;

    .line 91
    .line 92
    if-ne p3, v0, :cond_3

    .line 93
    .line 94
    const/16 v0, 0x44

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_3
    const/4 v0, 0x0

    .line 98
    :goto_1
    int-to-long v0, v0

    .line 99
    invoke-virtual {p1, v0, v1}, Landroid/view/ViewPropertyAnimator;->setStartDelay(J)Landroid/view/ViewPropertyAnimator;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-static {p3, p2}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->d(Lcom/anagh/openliquid/internal/u0;Lcom/anagh/openliquid/internal/u0;)I

    .line 104
    .line 105
    .line 106
    move-result p2

    .line 107
    int-to-long p2, p2

    .line 108
    invoke-virtual {p1, p2, p3}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :cond_4
    invoke-virtual {v1, p2}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->i(Lcom/anagh/openliquid/internal/u0;)Z

    .line 117
    .line 118
    .line 119
    move-result p3

    .line 120
    if-eqz p3, :cond_5

    .line 121
    .line 122
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 123
    .line 124
    .line 125
    move-result-object p3

    .line 126
    invoke-virtual {p3}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p1, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 136
    .line 137
    .line 138
    :cond_5
    :goto_2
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
.end method
