.class public final LT2/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnFocusChangeListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LT2/a;->k:I

    iput-object p2, p0, LT2/a;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onFocusChange(Landroid/view/View;Z)V
    .locals 1

    .line 1
    iget p1, p0, LT2/a;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LT2/a;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Landroidx/appcompat/widget/SearchView;

    .line 9
    .line 10
    iget-object v0, p1, Landroidx/appcompat/widget/SearchView;->U:Landroid/view/View$OnFocusChangeListener;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-interface {v0, p1, p2}, Landroid/view/View$OnFocusChangeListener;->onFocusChange(Landroid/view/View;Z)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void

    .line 18
    :pswitch_0
    if-eqz p2, :cond_1

    .line 19
    .line 20
    iget-object p1, p0, LT2/a;->l:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p1, Lcom/anagh/openliquid/internal/allapps/AllAppsContainerView;

    .line 23
    .line 24
    iget-object p1, p1, Lcom/anagh/openliquid/internal/allapps/AllAppsContainerView;->x:Lcom/anagh/openliquid/internal/allapps/AllAppsRecyclerView;

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void

    .line 30
    :pswitch_1
    iget-object p1, p0, LT2/a;->l:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p1, LT2/p;

    .line 33
    .line 34
    iget-object v0, p1, LT2/q;->a:Lcom/google/android/material/textfield/TextInputLayout;

    .line 35
    .line 36
    invoke-virtual {v0, p2}, Lcom/google/android/material/textfield/TextInputLayout;->setEndIconActivated(Z)V

    .line 37
    .line 38
    .line 39
    if-nez p2, :cond_2

    .line 40
    .line 41
    const/4 p2, 0x0

    .line 42
    invoke-virtual {p1, p2}, LT2/p;->i(Z)V

    .line 43
    .line 44
    .line 45
    iput-boolean p2, p1, LT2/p;->l:Z

    .line 46
    .line 47
    :cond_2
    return-void

    .line 48
    :pswitch_2
    iget-object p1, p0, LT2/a;->l:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p1, LT2/g;

    .line 51
    .line 52
    invoke-static {p1}, LT2/g;->d(LT2/g;)Z

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    invoke-virtual {p1, p2}, LT2/g;->e(Z)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    nop

    .line 61
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
