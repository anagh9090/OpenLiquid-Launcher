.class public final synthetic Lcom/anagh/openliquid/internal/appslibrary/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/appslibrary/y;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/appslibrary/y;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/internal/appslibrary/w;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/w;->l:Lcom/anagh/openliquid/internal/appslibrary/y;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget p1, p0, Lcom/anagh/openliquid/internal/appslibrary/w;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/w;->l:Lcom/anagh/openliquid/internal/appslibrary/y;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/appslibrary/y;->g()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/w;->l:Lcom/anagh/openliquid/internal/appslibrary/y;

    .line 13
    .line 14
    iget-object v0, p1, Lcom/anagh/openliquid/internal/appslibrary/y;->q:Landroidx/appcompat/widget/AppCompatEditText;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/bumptech/glide/d;->y(Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Landroidx/appcompat/app/h;->dismiss()V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
