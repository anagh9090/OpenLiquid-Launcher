.class public final synthetic LB3/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Landroid/view/ViewGroup;


# direct methods
.method public synthetic constructor <init>(Landroid/view/ViewGroup;I)V
    .locals 0

    .line 1
    iput p2, p0, LB3/k;->k:I

    iput-object p1, p0, LB3/k;->l:Landroid/view/ViewGroup;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    iget-object v0, p0, LB3/k;->l:Landroid/view/ViewGroup;

    .line 2
    .line 3
    iget v1, p0, LB3/k;->k:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lcom/anagh/openliquid/internal/appslibrary/n;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    const/4 p2, 0x1

    .line 18
    if-ne p1, p2, :cond_1

    .line 19
    .line 20
    iget-boolean p1, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->v:Z

    .line 21
    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->transitionToStart()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->transitionToEnd()V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    return p2

    .line 32
    :pswitch_0
    sget v1, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;->u0:I

    .line 33
    .line 34
    check-cast v0, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;

    .line 35
    .line 36
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    const/4 v1, 0x0

    .line 41
    if-nez p2, :cond_2

    .line 42
    .line 43
    iget-object p2, v0, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;->g0:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 44
    .line 45
    if-eqz p2, :cond_2

    .line 46
    .line 47
    invoke-virtual {p2}, Landroid/view/View;->hasFocus()Z

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    if-eqz p2, :cond_2

    .line 52
    .line 53
    iget-object p2, v0, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;->g0:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 54
    .line 55
    invoke-virtual {p2}, Landroid/view/View;->clearFocus()V

    .line 56
    .line 57
    .line 58
    iget-object p2, v0, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;->k0:Landroid/view/inputmethod/InputMethodManager;

    .line 59
    .line 60
    if-eqz p2, :cond_2

    .line 61
    .line 62
    invoke-virtual {p1}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {p2, p1, v1}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 67
    .line 68
    .line 69
    :cond_2
    return v1

    .line 70
    nop

    .line 71
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 72
    .line 73
.end method
