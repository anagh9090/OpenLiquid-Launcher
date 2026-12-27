.class public final synthetic Lcom/anagh/openliquid/internal/leftpage/widgets/Q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:Ljava/util/ArrayList;

.field public final synthetic l:Landroid/content/Context;

.field public final synthetic m:Landroid/widget/LinearLayout;

.field public final synthetic n:Ljava/util/ArrayList;

.field public final synthetic o:Z

.field public final synthetic p:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;


# direct methods
.method public synthetic constructor <init>(Ljava/util/ArrayList;Landroid/content/Context;Landroid/widget/LinearLayout;Ljava/util/ArrayList;ZLcom/anagh/openliquid/internal/editscreen/SmoothButton;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/Q;->k:Ljava/util/ArrayList;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/Q;->l:Landroid/content/Context;

    iput-object p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/Q;->m:Landroid/widget/LinearLayout;

    iput-object p4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/Q;->n:Ljava/util/ArrayList;

    iput-boolean p5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/Q;->o:Z

    iput-object p6, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/Q;->p:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 8

    .line 1
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/Q;->k:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v7, 0x6

    .line 8
    if-lt p1, v7, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/Q;->n:Ljava/util/ArrayList;

    .line 12
    .line 13
    iget-boolean v6, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/Q;->o:Z

    .line 14
    .line 15
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/Q;->l:Landroid/content/Context;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/Q;->m:Landroid/widget/LinearLayout;

    .line 18
    .line 19
    const-string v4, ""

    .line 20
    .line 21
    const/4 v5, 0x0

    .line 22
    invoke-static/range {v0 .. v6}, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->a(Landroid/content/Context;Landroid/widget/LinearLayout;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;ZZ)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-ge p1, v7, :cond_1

    .line 30
    .line 31
    const/4 p1, 0x0

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/16 p1, 0x8

    .line 34
    .line 35
    :goto_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/Q;->p:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 36
    .line 37
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 38
    .line 39
    .line 40
    return-void
    .line 41
    .line 42
    .line 43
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
    .line 108
.end method
