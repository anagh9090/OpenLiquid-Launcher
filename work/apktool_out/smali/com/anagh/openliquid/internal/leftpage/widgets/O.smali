.class public final synthetic Lcom/anagh/openliquid/internal/leftpage/widgets/O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:[Ljava/lang/String;

.field public final synthetic l:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

.field public final synthetic m:Z

.field public final synthetic n:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

.field public final synthetic o:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

.field public final synthetic p:Landroid/widget/LinearLayout;


# direct methods
.method public synthetic constructor <init>([Ljava/lang/String;Lcom/anagh/openliquid/internal/editscreen/SmoothButton;ZLcom/anagh/openliquid/internal/editscreen/SmoothButton;Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;Landroid/widget/LinearLayout;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/O;->k:[Ljava/lang/String;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/O;->l:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    iput-boolean p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/O;->m:Z

    iput-object p4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/O;->n:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    iput-object p5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/O;->o:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    iput-object p6, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/O;->p:Landroid/widget/LinearLayout;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/O;->k:[Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    const-string v2, "checklist"

    .line 7
    .line 8
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    xor-int/lit8 v2, v0, 0x1

    .line 13
    .line 14
    iget-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/O;->l:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 15
    .line 16
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/O;->m:Z

    .line 17
    .line 18
    invoke-static {v3, v2, v4}, Lcom/bumptech/glide/d;->Z(Lcom/anagh/openliquid/internal/editscreen/SmoothButton;ZZ)V

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/O;->n:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 22
    .line 23
    invoke-static {v2, v0, v4}, Lcom/bumptech/glide/d;->Z(Lcom/anagh/openliquid/internal/editscreen/SmoothButton;ZZ)V

    .line 24
    .line 25
    .line 26
    const/16 v2, 0x8

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    const/16 v3, 0x8

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v3, 0x0

    .line 34
    :goto_0
    iget-object v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/O;->o:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 35
    .line 36
    invoke-virtual {v4, v3}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/16 v1, 0x8

    .line 43
    .line 44
    :goto_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/O;->p:Landroid/widget/LinearLayout;

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 47
    .line 48
    .line 49
    return-void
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
