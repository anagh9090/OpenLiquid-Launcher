.class public final Lx3/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public k:Z

.field public final l:I

.field public final synthetic m:Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx3/e;->m:Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->b(Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;)Landroid/view/ViewConfiguration;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->getScaledMinimumFlingVelocity()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lx3/e;->l:I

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


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lx3/e;->k:Z

    .line 2
    .line 3
    if-nez v0, :cond_4

    .line 4
    .line 5
    iget-object v0, p0, Lx3/e;->m:Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->d(Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;)Landroid/widget/OverScroller;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Landroid/widget/OverScroller;->computeScrollOffset()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_4

    .line 16
    .line 17
    invoke-static {v0}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->a(Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x1

    .line 22
    const/4 v3, 0x0

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->j()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->m()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v2, 0x0

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->k()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->l()Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_0

    .line 51
    .line 52
    :cond_2
    :goto_0
    invoke-static {v0}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->d(Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;)Landroid/widget/OverScroller;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v1}, Landroid/widget/OverScroller;->getCurrVelocity()F

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    iget v3, p0, Lx3/e;->l:I

    .line 61
    .line 62
    if-eqz v2, :cond_3

    .line 63
    .line 64
    int-to-float v2, v3

    .line 65
    cmpl-float v2, v1, v2

    .line 66
    .line 67
    if-lez v2, :cond_4

    .line 68
    .line 69
    invoke-static {v0, v1}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->i(Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;F)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_3
    int-to-float v2, v3

    .line 74
    cmpl-float v1, v1, v2

    .line 75
    .line 76
    if-lez v1, :cond_4

    .line 77
    .line 78
    const-wide/16 v1, 0xa

    .line 79
    .line 80
    invoke-virtual {v0, p0, v1, v2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 81
    .line 82
    .line 83
    :cond_4
    return-void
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
