.class public final synthetic Lcom/anagh/openliquid/internal/leftpage/widgets/b0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj4/b;


# instance fields
.field public final synthetic k:Lcom/anagh/openliquid/internal/leftpage/widgets/PhotoWidget;

.field public final synthetic l:J

.field public final synthetic m:Ljava/lang/String;

.field public final synthetic n:I


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/leftpage/widgets/PhotoWidget;JLjava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/b0;->k:Lcom/anagh/openliquid/internal/leftpage/widgets/PhotoWidget;

    iput-wide p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/b0;->l:J

    iput-object p4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/b0;->m:Ljava/lang/String;

    iput p5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/b0;->n:I

    return-void
.end method


# virtual methods
.method public final f(Ljava/lang/Object;)V
    .locals 7

    .line 1
    move-object v3, p1

    .line 2
    check-cast v3, Ljava/util/List;

    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/b0;->k:Lcom/anagh/openliquid/internal/leftpage/widgets/PhotoWidget;

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-object p1, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/PhotoWidget;->e1:Lm4/a;

    .line 8
    .line 9
    iget-wide v1, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/PhotoWidget;->f1:J

    .line 10
    .line 11
    iget-wide v5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/b0;->l:J

    .line 12
    .line 13
    cmp-long p1, v5, v1

    .line 14
    .line 15
    if-nez p1, :cond_3

    .line 16
    .line 17
    iget-object p1, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/PhotoWidget;->c1:Lcom/anagh/openliquid/internal/util/RoundedImageView;

    .line 18
    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/leftpage/widgets/PhotoWidget;->O0(Landroid/content/Context;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    const/4 v1, 0x1

    .line 41
    if-ne p1, v1, :cond_2

    .line 42
    .line 43
    const/4 p1, 0x0

    .line 44
    invoke-interface {v3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Ljava/lang/String;

    .line 49
    .line 50
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/b0;->m:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    iget-object p1, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/PhotoWidget;->c1:Lcom/anagh/openliquid/internal/util/RoundedImageView;

    .line 59
    .line 60
    invoke-virtual {p1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-eqz p1, :cond_2

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    const/4 v4, 0x0

    .line 72
    iget v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/b0;->n:I

    .line 73
    .line 74
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/internal/leftpage/widgets/PhotoWidget;->N0(Landroid/content/Context;ILjava/util/List;IJ)V

    .line 75
    .line 76
    .line 77
    :cond_3
    :goto_0
    return-void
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
