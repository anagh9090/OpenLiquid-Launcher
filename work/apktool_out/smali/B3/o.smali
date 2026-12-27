.class public final synthetic LB3/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD3/A;
.implements Lcom/anagh/openliquid/internal/appslibrary/x;
.implements Lj4/b;
.implements Lcom/anagh/openliquid/internal/j0;
.implements Lo3/e;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Landroid/view/KeyEvent$Callback;


# direct methods
.method public synthetic constructor <init>(Landroid/view/KeyEvent$Callback;I)V
    .locals 0

    .line 1
    iput p2, p0, LB3/o;->k:I

    iput-object p1, p0, LB3/o;->l:Landroid/view/KeyEvent$Callback;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 4

    .line 1
    iget-object v0, p0, LB3/o;->l:Landroid/view/KeyEvent$Callback;

    .line 2
    .line 3
    check-cast v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;

    .line 4
    .line 5
    iget-object v1, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->W0:Lcom/anagh/openliquid/internal/Launcher;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    iget-object v2, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->a1:Lcom/anagh/openliquid/internal/appslibrary/h;

    .line 11
    .line 12
    if-nez v2, :cond_1

    .line 13
    .line 14
    new-instance v2, Lcom/anagh/openliquid/internal/appslibrary/h;

    .line 15
    .line 16
    invoke-direct {v2, v1}, Lcom/anagh/openliquid/internal/appslibrary/h;-><init>(Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    iput-object v2, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->a1:Lcom/anagh/openliquid/internal/appslibrary/h;

    .line 20
    .line 21
    :cond_1
    iget-object v1, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->Z0:Ljava/util/ArrayList;

    .line 22
    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_2
    new-instance v1, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v2, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->a1:Lcom/anagh/openliquid/internal/appslibrary/h;

    .line 32
    .line 33
    iget-object v3, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->V0:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v2, v3, v1}, Lcom/anagh/openliquid/internal/appslibrary/h;->d(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 36
    .line 37
    .line 38
    iget-object v1, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->a1:Lcom/anagh/openliquid/internal/appslibrary/h;

    .line 39
    .line 40
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    if-nez v1, :cond_3

    .line 45
    .line 46
    iget-object v0, v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->a1:Lcom/anagh/openliquid/internal/appslibrary/h;

    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/appslibrary/h;->b()V

    .line 49
    .line 50
    .line 51
    :cond_3
    :goto_1
    return-void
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

.method public b()V
    .locals 2

    .line 1
    iget v0, p0, LB3/o;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LB3/o;->l:Landroid/view/KeyEvent$Callback;

    .line 7
    .line 8
    check-cast v0, Lt3/e;

    .line 9
    .line 10
    iget-boolean v1, v0, Lt3/e;->P0:Z

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void

    .line 24
    :pswitch_0
    iget-object v0, p0, LB3/o;->l:Landroid/view/KeyEvent$Callback;

    .line 25
    .line 26
    check-cast v0, Ln3/j;

    .line 27
    .line 28
    iget-boolean v1, v0, Ln3/j;->P0:Z

    .line 29
    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void

    .line 42
    nop

    .line 43
    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_0
    .end packed-switch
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

.method public c(Lf5/h;ILandroid/os/Bundle;)Z
    .locals 5

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x19

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-lt v0, v1, :cond_1

    .line 7
    .line 8
    and-int/2addr p2, v2

    .line 9
    if-eqz p2, :cond_1

    .line 10
    .line 11
    :try_start_0
    iget-object p2, p1, Lf5/h;->l:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p2, LQ/g;

    .line 14
    .line 15
    invoke-interface {p2}, LQ/g;->c()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    iget-object p2, p1, Lf5/h;->l:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p2, LQ/g;

    .line 21
    .line 22
    invoke-interface {p2}, LQ/g;->a()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    check-cast p2, Landroid/os/Parcelable;

    .line 27
    .line 28
    if-nez p3, :cond_0

    .line 29
    .line 30
    new-instance p3, Landroid/os/Bundle;

    .line 31
    .line 32
    invoke-direct {p3}, Landroid/os/Bundle;-><init>()V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    new-instance v1, Landroid/os/Bundle;

    .line 37
    .line 38
    invoke-direct {v1, p3}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 39
    .line 40
    .line 41
    move-object p3, v1

    .line 42
    :goto_0
    const-string v1, "androidx.core.view.extra.INPUT_CONTENT_INFO"

    .line 43
    .line 44
    invoke-virtual {p3, v1, p2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 45
    .line 46
    .line 47
    :cond_1
    new-instance p2, Landroid/content/ClipData;

    .line 48
    .line 49
    iget-object v1, p1, Lf5/h;->l:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v1, LQ/g;

    .line 52
    .line 53
    invoke-interface {v1}, LQ/g;->getDescription()Landroid/content/ClipDescription;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    new-instance v3, Landroid/content/ClipData$Item;

    .line 58
    .line 59
    iget-object p1, p1, Lf5/h;->l:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast p1, LQ/g;

    .line 62
    .line 63
    invoke-interface {p1}, LQ/g;->b()Landroid/net/Uri;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    invoke-direct {v3, v4}, Landroid/content/ClipData$Item;-><init>(Landroid/net/Uri;)V

    .line 68
    .line 69
    .line 70
    invoke-direct {p2, v1, v3}, Landroid/content/ClipData;-><init>(Landroid/content/ClipDescription;Landroid/content/ClipData$Item;)V

    .line 71
    .line 72
    .line 73
    const/16 v1, 0x1f

    .line 74
    .line 75
    const/4 v3, 0x2

    .line 76
    if-lt v0, v1, :cond_2

    .line 77
    .line 78
    new-instance v0, LR0/f;

    .line 79
    .line 80
    invoke-direct {v0, p2, v3}, LR0/f;-><init>(Landroid/content/ClipData;I)V

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_2
    new-instance v0, LO/e;

    .line 85
    .line 86
    invoke-direct {v0}, LO/e;-><init>()V

    .line 87
    .line 88
    .line 89
    iput-object p2, v0, LO/e;->l:Ljava/lang/Object;

    .line 90
    .line 91
    iput v3, v0, LO/e;->m:I

    .line 92
    .line 93
    :goto_1
    invoke-interface {p1}, LQ/g;->d()Landroid/net/Uri;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-interface {v0, p1}, LO/d;->o(Landroid/net/Uri;)V

    .line 98
    .line 99
    .line 100
    invoke-interface {v0, p3}, LO/d;->n(Landroid/os/Bundle;)V

    .line 101
    .line 102
    .line 103
    invoke-interface {v0}, LO/d;->b()LO/g;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    iget-object p2, p0, LB3/o;->l:Landroid/view/KeyEvent$Callback;

    .line 108
    .line 109
    check-cast p2, Landroidx/appcompat/widget/AppCompatEditText;

    .line 110
    .line 111
    invoke-static {p2, p1}, LO/S;->l(Landroid/view/View;LO/g;)LO/g;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    if-nez p1, :cond_3

    .line 116
    .line 117
    return v2

    .line 118
    :catch_0
    :cond_3
    const/4 p1, 0x0

    .line 119
    return p1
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

.method public f(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iget-object v0, p0, LB3/o;->l:Landroid/view/KeyEvent$Callback;

    .line 5
    .line 6
    check-cast v0, Lcom/anagh/openliquid/internal/leftpage/widgets/PhotoWidget;

    .line 7
    .line 8
    iput-object p1, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/PhotoWidget;->e1:Lm4/a;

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
.end method
