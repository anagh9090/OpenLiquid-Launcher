.class public final synthetic LI3/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:I

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LI3/n;->k:I

    iput-object p1, p0, LI3/n;->m:Ljava/lang/Object;

    iput p2, p0, LI3/n;->l:I

    iput-object p3, p0, LI3/n;->n:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget p1, p0, LI3/n;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LI3/n;->m:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lp3/g;

    .line 9
    .line 10
    iget-object v0, p1, Lp3/g;->q:Lo3/d;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p1, Lp3/g;->o:Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iget v1, p0, LI3/n;->l:I

    .line 21
    .line 22
    if-ge v1, v0, :cond_0

    .line 23
    .line 24
    iget-object p1, p1, Lp3/g;->q:Lo3/d;

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    new-instance v0, Lcom/anagh/openliquid/internal/leftpage/widgets/B;

    .line 30
    .line 31
    iget-object v2, p0, LI3/n;->n:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v2, Lr3/a;

    .line 34
    .line 35
    const/4 v3, 0x4

    .line 36
    invoke-direct {v0, p1, v1, v2, v3}, Lcom/anagh/openliquid/internal/leftpage/widgets/B;-><init>(Ljava/lang/Object;ILjava/lang/Object;I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void

    .line 43
    :pswitch_0
    iget-object p1, p0, LI3/n;->m:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p1, LI3/r;

    .line 46
    .line 47
    iget v0, p0, LI3/n;->l:I

    .line 48
    .line 49
    invoke-interface {p1, v0}, LI3/r;->b(I)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, LI3/n;->n:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p1, Landroidx/appcompat/app/h;

    .line 55
    .line 56
    invoke-virtual {p1}, Landroidx/appcompat/app/h;->dismiss()V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    nop

    .line 61
    :pswitch_data_0
    .packed-switch 0x0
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
    .line 108
.end method
