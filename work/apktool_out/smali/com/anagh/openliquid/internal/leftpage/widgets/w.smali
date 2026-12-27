.class public final synthetic Lcom/anagh/openliquid/internal/leftpage/widgets/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Landroidx/appcompat/widget/AppCompatEditText;


# direct methods
.method public synthetic constructor <init>(Landroidx/appcompat/widget/AppCompatEditText;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/w;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/w;->l:Landroidx/appcompat/widget/AppCompatEditText;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    iget p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/w;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/w;->l:Landroidx/appcompat/widget/AppCompatEditText;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/bumptech/glide/d;->y(Landroid/view/View;)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    sput-object p1, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->k:Ljava/lang/ref/WeakReference;

    .line 13
    .line 14
    return-void

    .line 15
    :pswitch_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/w;->l:Landroidx/appcompat/widget/AppCompatEditText;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/bumptech/glide/d;->y(Landroid/view/View;)V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    sput-object p1, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->h:Ljava/lang/ref/WeakReference;

    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/w;->l:Landroidx/appcompat/widget/AppCompatEditText;

    .line 25
    .line 26
    invoke-static {p1}, Lcom/bumptech/glide/d;->y(Landroid/view/View;)V

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    sput-object p1, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->f:Ljava/lang/ref/WeakReference;

    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
