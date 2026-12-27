.class public final Lcom/anagh/openliquid/internal/B1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;
.implements Lm/L;


# instance fields
.field public final synthetic k:I

.field public l:Landroid/view/KeyEvent$Callback;

.field public m:Ljava/lang/Object;

.field public n:Ljava/lang/Object;

.field public final synthetic o:Landroid/view/KeyEvent$Callback;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/Launcher;Lcom/anagh/openliquid/internal/R2;Ljava/lang/String;Lcom/anagh/openliquid/internal/b2;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lcom/anagh/openliquid/internal/B1;->k:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/B1;->o:Landroid/view/KeyEvent$Callback;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/B1;->l:Landroid/view/KeyEvent$Callback;

    iput-object p3, p0, Lcom/anagh/openliquid/internal/B1;->m:Ljava/lang/Object;

    iput-object p4, p0, Lcom/anagh/openliquid/internal/B1;->n:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lm/M;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lcom/anagh/openliquid/internal/B1;->k:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/B1;->o:Landroid/view/KeyEvent$Callback;

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/B1;->l:Landroid/view/KeyEvent$Callback;

    .line 2
    .line 3
    check-cast v0, Landroidx/appcompat/app/h;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x0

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

.method public b()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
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
.end method

.method public d()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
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
.end method

.method public dismiss()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/B1;->l:Landroid/view/KeyEvent$Callback;

    .line 2
    .line 3
    check-cast v0, Landroidx/appcompat/app/h;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/appcompat/app/h;->dismiss()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lcom/anagh/openliquid/internal/B1;->l:Landroid/view/KeyEvent$Callback;

    .line 12
    .line 13
    :cond_0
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
.end method

.method public e(Ljava/lang/CharSequence;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/B1;->n:Ljava/lang/Object;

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

.method public g(Landroid/graphics/drawable/Drawable;)V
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

.method public h(I)V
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

.method public i(I)V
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

.method public k(I)V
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

.method public l(II)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/B1;->m:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lm/H;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, LE1/h;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/anagh/openliquid/internal/B1;->o:Landroid/view/KeyEvent$Callback;

    .line 11
    .line 12
    check-cast v1, Lm/M;

    .line 13
    .line 14
    invoke-virtual {v1}, Lm/M;->getPopupContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-direct {v0, v2}, LE1/h;-><init>(Landroid/content/Context;)V

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, Lcom/anagh/openliquid/internal/B1;->n:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v2, Ljava/lang/CharSequence;

    .line 24
    .line 25
    iget-object v3, v0, LE1/h;->l:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v3, Landroidx/appcompat/app/d;

    .line 28
    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    iput-object v2, v3, Landroidx/appcompat/app/d;->d:Ljava/lang/CharSequence;

    .line 32
    .line 33
    :cond_1
    iget-object v2, p0, Lcom/anagh/openliquid/internal/B1;->m:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v2, Lm/H;

    .line 36
    .line 37
    invoke-virtual {v1}, Landroid/widget/AdapterView;->getSelectedItemPosition()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    iput-object v2, v3, Landroidx/appcompat/app/d;->i:Ljava/lang/Object;

    .line 42
    .line 43
    iput-object p0, v3, Landroidx/appcompat/app/d;->j:Landroid/content/DialogInterface$OnClickListener;

    .line 44
    .line 45
    iput v1, v3, Landroidx/appcompat/app/d;->m:I

    .line 46
    .line 47
    const/4 v1, 0x1

    .line 48
    iput-boolean v1, v3, Landroidx/appcompat/app/d;->l:Z

    .line 49
    .line 50
    invoke-virtual {v0}, LE1/h;->f()Landroidx/appcompat/app/h;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iput-object v0, p0, Lcom/anagh/openliquid/internal/B1;->l:Landroid/view/KeyEvent$Callback;

    .line 55
    .line 56
    iget-object v0, v0, Landroidx/appcompat/app/h;->m:Landroidx/appcompat/app/g;

    .line 57
    .line 58
    iget-object v0, v0, Landroidx/appcompat/app/g;->e:Landroidx/appcompat/app/AlertController$RecycleListView;

    .line 59
    .line 60
    invoke-virtual {v0, p1}, Landroid/view/View;->setTextDirection(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, p2}, Landroid/view/View;->setTextAlignment(I)V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, Lcom/anagh/openliquid/internal/B1;->l:Landroid/view/KeyEvent$Callback;

    .line 67
    .line 68
    check-cast p1, Landroidx/appcompat/app/h;

    .line 69
    .line 70
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public m()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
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
.end method

.method public n()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/B1;->n:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/CharSequence;

    .line 4
    .line 5
    return-object v0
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

.method public o(Landroid/widget/ListAdapter;)V
    .locals 0

    .line 1
    check-cast p1, Lm/H;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/anagh/openliquid/internal/B1;->m:Ljava/lang/Object;

    .line 4
    .line 5
    return-void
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

.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 3

    .line 1
    iget p1, p0, Lcom/anagh/openliquid/internal/B1;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/anagh/openliquid/internal/B1;->o:Landroid/view/KeyEvent$Callback;

    .line 7
    .line 8
    check-cast p1, Lm/M;

    .line 9
    .line 10
    invoke-virtual {p1, p2}, Landroid/widget/AdapterView;->setSelection(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getOnItemClickListener()Landroid/widget/AdapterView$OnItemClickListener;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/anagh/openliquid/internal/B1;->m:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v0, Lm/H;

    .line 22
    .line 23
    invoke-virtual {v0, p2}, Lm/H;->getItemId(I)J

    .line 24
    .line 25
    .line 26
    move-result-wide v0

    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-virtual {p1, v2, p2, v0, v1}, Landroid/widget/AdapterView;->performItemClick(Landroid/view/View;IJ)Z

    .line 29
    .line 30
    .line 31
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/B1;->dismiss()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :pswitch_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/B1;->m:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p1, Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {p1}, Lcom/anagh/openliquid/internal/LauncherModel;->n(Ljava/lang/String;)Landroid/content/Intent;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iget-object p2, p0, Lcom/anagh/openliquid/internal/B1;->n:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p2, Lcom/anagh/openliquid/internal/b2;

    .line 46
    .line 47
    iget-object v0, p0, Lcom/anagh/openliquid/internal/B1;->o:Landroid/view/KeyEvent$Callback;

    .line 48
    .line 49
    check-cast v0, Lcom/anagh/openliquid/internal/Launcher;

    .line 50
    .line 51
    iget-object v1, p0, Lcom/anagh/openliquid/internal/B1;->l:Landroid/view/KeyEvent$Callback;

    .line 52
    .line 53
    check-cast v1, Lcom/anagh/openliquid/internal/R2;

    .line 54
    .line 55
    invoke-virtual {v0, v1, p1, p2}, Lcom/anagh/openliquid/internal/Launcher;->startActivitySafely(Landroid/view/View;Landroid/content/Intent;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
