.class public final Ll/b;
.super Lm/g0;
.source "SourceFile"


# instance fields
.field public final synthetic t:I

.field public final synthetic u:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(Landroid/view/View;Landroid/view/View;I)V
    .locals 0

    .line 1
    iput p3, p0, Ll/b;->t:I

    iput-object p1, p0, Ll/b;->u:Landroid/view/View;

    invoke-direct {p0, p2}, Lm/g0;-><init>(Landroid/view/View;)V

    return-void
.end method

.method public constructor <init>(Landroidx/appcompat/view/menu/ActionMenuItemView;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Ll/b;->t:I

    .line 2
    iput-object p1, p0, Ll/b;->u:Landroid/view/View;

    .line 3
    invoke-direct {p0, p1}, Lm/g0;-><init>(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public final b()Ll/A;
    .locals 1

    .line 1
    iget v0, p0, Ll/b;->t:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ll/b;->u:Landroid/view/View;

    .line 7
    .line 8
    check-cast v0, Lm/u;

    .line 9
    .line 10
    invoke-virtual {v0}, Lm/u;->getListPopupWindow()Lm/k0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0

    .line 15
    :pswitch_0
    iget-object v0, p0, Ll/b;->u:Landroid/view/View;

    .line 16
    .line 17
    check-cast v0, Lm/i;

    .line 18
    .line 19
    iget-object v0, v0, Lm/i;->n:Lm/k;

    .line 20
    .line 21
    iget-object v0, v0, Lm/k;->D:Lm/f;

    .line 22
    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {v0}, Ll/u;->a()Ll/s;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :goto_0
    return-object v0

    .line 32
    :pswitch_1
    iget-object v0, p0, Ll/b;->u:Landroid/view/View;

    .line 33
    .line 34
    check-cast v0, Landroidx/appcompat/view/menu/ActionMenuItemView;

    .line 35
    .line 36
    iget-object v0, v0, Landroidx/appcompat/view/menu/ActionMenuItemView;->v:Ll/c;

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    check-cast v0, Lm/g;

    .line 41
    .line 42
    iget-object v0, v0, Lm/g;->a:Lm/k;

    .line 43
    .line 44
    iget-object v0, v0, Lm/k;->E:Lm/f;

    .line 45
    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    invoke-virtual {v0}, Ll/u;->a()Ll/s;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    const/4 v0, 0x0

    .line 54
    :goto_1
    return-object v0

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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

.method public final e()Z
    .locals 2

    .line 1
    iget v0, p0, Ll/b;->t:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ll/b;->u:Landroid/view/View;

    .line 7
    .line 8
    check-cast v0, Lm/u;

    .line 9
    .line 10
    invoke-virtual {v0}, Lm/u;->b()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    iget-boolean v1, v0, Lm/u;->z:Z

    .line 17
    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v1, 0x0

    .line 22
    iput-boolean v1, v0, Lm/u;->x:Z

    .line 23
    .line 24
    iget v1, v0, Lm/u;->y:I

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lm/u;->c(I)V

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :pswitch_0
    iget-object v0, p0, Ll/b;->u:Landroid/view/View;

    .line 32
    .line 33
    check-cast v0, Lm/i;

    .line 34
    .line 35
    iget-object v0, v0, Lm/i;->n:Lm/k;

    .line 36
    .line 37
    invoke-virtual {v0}, Lm/k;->n()Z

    .line 38
    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    return v0

    .line 42
    :pswitch_1
    iget-object v0, p0, Ll/b;->u:Landroid/view/View;

    .line 43
    .line 44
    check-cast v0, Landroidx/appcompat/view/menu/ActionMenuItemView;

    .line 45
    .line 46
    iget-object v1, v0, Landroidx/appcompat/view/menu/ActionMenuItemView;->t:Ll/j;

    .line 47
    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    iget-object v0, v0, Landroidx/appcompat/view/menu/ActionMenuItemView;->q:Ll/m;

    .line 51
    .line 52
    invoke-interface {v1, v0}, Ll/j;->b(Ll/m;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_2

    .line 57
    .line 58
    invoke-virtual {p0}, Ll/b;->b()Ll/A;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-eqz v0, :cond_2

    .line 63
    .line 64
    invoke-interface {v0}, Ll/A;->a()Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    const/4 v0, 0x1

    .line 71
    goto :goto_1

    .line 72
    :cond_2
    const/4 v0, 0x0

    .line 73
    :goto_1
    return v0

    .line 74
    nop

    .line 75
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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

.method public f()Z
    .locals 2

    .line 1
    iget v0, p0, Ll/b;->t:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lm/g0;->f()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    return v0

    .line 11
    :pswitch_0
    iget-object v0, p0, Ll/b;->u:Landroid/view/View;

    .line 12
    .line 13
    check-cast v0, Lm/u;

    .line 14
    .line 15
    invoke-virtual {v0}, Lm/u;->a()V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    return v0

    .line 20
    :pswitch_1
    iget-object v0, p0, Ll/b;->u:Landroid/view/View;

    .line 21
    .line 22
    check-cast v0, Lm/i;

    .line 23
    .line 24
    iget-object v0, v0, Lm/i;->n:Lm/k;

    .line 25
    .line 26
    iget-object v1, v0, Lm/k;->F:Lm/h;

    .line 27
    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {v0}, Lm/k;->c()Z

    .line 33
    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    :goto_0
    return v0

    .line 37
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
