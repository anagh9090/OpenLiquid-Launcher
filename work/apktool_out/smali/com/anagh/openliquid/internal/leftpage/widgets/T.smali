.class public final synthetic Lcom/anagh/openliquid/internal/leftpage/widgets/T;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/util/ArrayList;

.field public final synthetic m:Landroidx/appcompat/widget/AppCompatImageView;

.field public final synthetic n:Landroid/content/Context;

.field public final synthetic o:Z


# direct methods
.method public synthetic constructor <init>(ILjava/util/ArrayList;Landroidx/appcompat/widget/AppCompatImageView;Landroid/content/Context;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/T;->k:I

    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/T;->l:Ljava/util/ArrayList;

    iput-object p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/T;->m:Landroidx/appcompat/widget/AppCompatImageView;

    iput-object p4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/T;->n:Landroid/content/Context;

    iput-boolean p5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/T;->o:Z

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/T;->l:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/T;->k:I

    .line 8
    .line 9
    if-ge v1, v0, :cond_3

    .line 10
    .line 11
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    xor-int/lit8 v2, v0, 0x1

    .line 22
    .line 23
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {p1, v1, v2}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    const p1, 0x7f08015e

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const p1, 0x7f080162

    .line 37
    .line 38
    .line 39
    :goto_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/T;->m:Landroidx/appcompat/widget/AppCompatImageView;

    .line 40
    .line 41
    invoke-virtual {v1, p1}, Landroidx/appcompat/widget/AppCompatImageView;->setImageResource(I)V

    .line 42
    .line 43
    .line 44
    if-nez v0, :cond_2

    .line 45
    .line 46
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/T;->o:Z

    .line 47
    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    const p1, 0x7f0602c2

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    const p1, 0x7f0602c3

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    const p1, 0x7f0602cc

    .line 59
    .line 60
    .line 61
    :goto_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/T;->n:Landroid/content/Context;

    .line 62
    .line 63
    invoke-static {v0, p1}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    invoke-virtual {v1, p1}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 68
    .line 69
    .line 70
    :cond_3
    return-void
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
