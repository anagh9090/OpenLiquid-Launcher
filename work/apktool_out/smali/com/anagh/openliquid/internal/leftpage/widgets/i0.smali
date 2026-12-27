.class public final synthetic Lcom/anagh/openliquid/internal/leftpage/widgets/i0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Landroid/app/Dialog;

.field public final synthetic m:Ljava/util/ArrayList;

.field public final synthetic n:LD3/q;

.field public final synthetic o:Landroidx/appcompat/widget/AppCompatEditText;

.field public final synthetic p:Lcom/anagh/openliquid/internal/leftpage/widgets/l0;

.field public final synthetic q:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Dialog;Ljava/util/ArrayList;LD3/q;Ljava/util/List;Landroidx/appcompat/widget/AppCompatEditText;Lcom/anagh/openliquid/internal/leftpage/widgets/l0;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->l:Landroid/app/Dialog;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->m:Ljava/util/ArrayList;

    iput-object p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->n:LD3/q;

    iput-object p4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->q:Ljava/lang/Object;

    iput-object p5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->o:Landroidx/appcompat/widget/AppCompatEditText;

    iput-object p6, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->p:Lcom/anagh/openliquid/internal/leftpage/widgets/l0;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/Handler;Landroid/app/Dialog;Ljava/util/ArrayList;LD3/q;Landroidx/appcompat/widget/AppCompatEditText;Lcom/anagh/openliquid/internal/leftpage/widgets/l0;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->q:Ljava/lang/Object;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->l:Landroid/app/Dialog;

    iput-object p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->m:Ljava/util/ArrayList;

    iput-object p4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->n:LD3/q;

    iput-object p5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->o:Landroidx/appcompat/widget/AppCompatEditText;

    iput-object p6, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->p:Lcom/anagh/openliquid/internal/leftpage/widgets/l0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->l:Landroid/app/Dialog;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->m:Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->n:LD3/q;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->q:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v1, Ljava/util/List;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->o:Landroidx/appcompat/widget/AppCompatEditText;

    .line 33
    .line 34
    invoke-virtual {v1}, Landroidx/appcompat/widget/AppCompatEditText;->getText()Landroid/text/Editable;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    const-string v1, ""

    .line 46
    .line 47
    :goto_0
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->p:Lcom/anagh/openliquid/internal/leftpage/widgets/l0;

    .line 48
    .line 49
    invoke-virtual {v2, v1, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/l0;->s(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 50
    .line 51
    .line 52
    :goto_1
    return-void

    .line 53
    :pswitch_0
    invoke-static {}, LD3/s;->getCachedOrBuildWorldTimezones()Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v7

    .line 57
    new-instance v3, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;

    .line 58
    .line 59
    iget-object v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->l:Landroid/app/Dialog;

    .line 60
    .line 61
    iget-object v5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->m:Ljava/util/ArrayList;

    .line 62
    .line 63
    iget-object v6, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->n:LD3/q;

    .line 64
    .line 65
    iget-object v9, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->p:Lcom/anagh/openliquid/internal/leftpage/widgets/l0;

    .line 66
    .line 67
    iget-object v8, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->o:Landroidx/appcompat/widget/AppCompatEditText;

    .line 68
    .line 69
    invoke-direct/range {v3 .. v9}, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;-><init>(Landroid/app/Dialog;Ljava/util/ArrayList;LD3/q;Ljava/util/List;Landroidx/appcompat/widget/AppCompatEditText;Lcom/anagh/openliquid/internal/leftpage/widgets/l0;)V

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;->q:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v0, Landroid/os/Handler;

    .line 75
    .line 76
    invoke-virtual {v0, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    nop

    .line 81
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
