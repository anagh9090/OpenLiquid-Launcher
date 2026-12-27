.class public Lcom/anagh/openliquid/internal/InfoDropTarget;
.super Lcom/anagh/openliquid/internal/ButtonDropTarget;
.source "SourceFile"


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/anagh/openliquid/internal/ButtonDropTarget;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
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

.method public static A(Lcom/anagh/openliquid/internal/Launcher;Ljava/lang/Object;)V
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/anagh/openliquid/internal/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/anagh/openliquid/internal/c;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/anagh/openliquid/internal/c;->E:Landroid/content/ComponentName;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    instance-of v0, p1, Lcom/anagh/openliquid/internal/W2;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    move-object v0, p1

    .line 16
    check-cast v0, Lcom/anagh/openliquid/internal/W2;

    .line 17
    .line 18
    iget-object v0, v0, Lcom/anagh/openliquid/internal/W2;->B:Landroid/content/Intent;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    instance-of v0, p1, Lcom/anagh/openliquid/internal/Q2;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    move-object v0, p1

    .line 30
    check-cast v0, Lcom/anagh/openliquid/internal/Q2;

    .line 31
    .line 32
    iget-object v0, v0, Lcom/anagh/openliquid/internal/Q2;->B:Landroid/content/ComponentName;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    const/4 v0, 0x0

    .line 36
    :goto_0
    instance-of v1, p1, Lcom/anagh/openliquid/internal/i1;

    .line 37
    .line 38
    if-eqz v1, :cond_3

    .line 39
    .line 40
    check-cast p1, Lcom/anagh/openliquid/internal/i1;

    .line 41
    .line 42
    iget-object p1, p1, Lcom/anagh/openliquid/internal/i1;->A:Lcom/anagh/openliquid/internal/compat/q;

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    invoke-static {}, Lcom/anagh/openliquid/internal/compat/q;->b()Lcom/anagh/openliquid/internal/compat/q;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    :goto_1
    if-eqz v0, :cond_4

    .line 50
    .line 51
    invoke-virtual {p0, v0, p1}, Lcom/anagh/openliquid/internal/Launcher;->startApplicationDetailsActivity(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 52
    .line 53
    .line 54
    :cond_4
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
.end method

.method public static D(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    instance-of v0, p0, Lcom/anagh/openliquid/internal/c;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    instance-of v0, p0, Lcom/anagh/openliquid/internal/Q2;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    :goto_1
    instance-of v3, p0, Lcom/anagh/openliquid/internal/W2;

    .line 16
    .line 17
    if-eqz v3, :cond_3

    .line 18
    .line 19
    check-cast p0, Lcom/anagh/openliquid/internal/W2;

    .line 20
    .line 21
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->b()Lcom/anagh/openliquid/internal/T1;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    iget-object v3, v3, Lcom/anagh/openliquid/internal/T1;->e:Lcom/anagh/openliquid/internal/g1;

    .line 26
    .line 27
    iget-boolean v3, v3, Lcom/anagh/openliquid/internal/g1;->b:Z

    .line 28
    .line 29
    if-eqz v3, :cond_3

    .line 30
    .line 31
    iget p0, p0, Lcom/anagh/openliquid/internal/i1;->l:I

    .line 32
    .line 33
    if-nez p0, :cond_2

    .line 34
    .line 35
    return v1

    .line 36
    :cond_2
    return v2

    .line 37
    :cond_3
    return v0
    .line 38
    .line 39
.end method


# virtual methods
.method public final onFinishInflate()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/anagh/openliquid/internal/ButtonDropTarget;->onFinishInflate()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const v1, 0x7f0600b7

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput v0, p0, Lcom/anagh/openliquid/internal/ButtonDropTarget;->q:I

    .line 16
    .line 17
    const v0, 0x7f0800f1

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/ButtonDropTarget;->setDrawable(I)V

    .line 21
    .line 22
    .line 23
    return-void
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

.method public final x(Lcom/anagh/openliquid/internal/p0;)V
    .locals 1

    .line 1
    iget-object p1, p1, Lcom/anagh/openliquid/internal/p0;->g:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/ButtonDropTarget;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lcom/anagh/openliquid/internal/InfoDropTarget;->A(Lcom/anagh/openliquid/internal/Launcher;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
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

.method public final y(Lcom/anagh/openliquid/internal/m0;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-interface {p1}, Lcom/anagh/openliquid/internal/m0;->r()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    invoke-static {p2}, Lcom/anagh/openliquid/internal/InfoDropTarget;->D(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    return p1

    .line 18
    :cond_0
    const/4 p1, 0x0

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
