.class public final Lcom/anagh/openliquid/activity/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/activity/EditWidgetActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/activity/EditWidgetActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/activity/i;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/activity/i;->l:Lcom/anagh/openliquid/activity/EditWidgetActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const v1, 0x7f12004d

    .line 3
    .line 4
    .line 5
    iget-object v2, p0, Lcom/anagh/openliquid/activity/i;->l:Lcom/anagh/openliquid/activity/EditWidgetActivity;

    .line 6
    .line 7
    iget v3, p0, Lcom/anagh/openliquid/activity/i;->k:I

    .line 8
    .line 9
    packed-switch v3, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    iget-object v0, v2, Lcom/anagh/openliquid/activity/EditWidgetActivity;->R:Landroid/widget/LinearLayout;

    .line 13
    .line 14
    const/16 v1, 0x8

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, v2, Lcom/anagh/openliquid/activity/EditWidgetActivity;->S:Landroidx/appcompat/widget/AppCompatImageView;

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/view/View;->clearAnimation()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :pswitch_0
    iget-object v3, v2, Lcom/anagh/openliquid/activity/EditWidgetActivity;->L:Landroid/content/Context;

    .line 26
    .line 27
    invoke-static {v3, v1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 32
    .line 33
    .line 34
    iget-object v0, v2, Lcom/anagh/openliquid/activity/EditWidgetActivity;->L:Landroid/content/Context;

    .line 35
    .line 36
    invoke-static {v0}, Lw3/j0;->A(Landroid/content/Context;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :pswitch_1
    iget-object v2, v2, Lcom/anagh/openliquid/activity/EditWidgetActivity;->L:Landroid/content/Context;

    .line 41
    .line 42
    invoke-static {v2, v1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :pswitch_2
    sget v0, Lcom/anagh/openliquid/activity/EditWidgetActivity;->c0:I

    .line 51
    .line 52
    invoke-virtual {v2}, Lcom/anagh/openliquid/activity/EditWidgetActivity;->N()V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    nop

    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
