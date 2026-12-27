.class public final synthetic Lcom/anagh/openliquid/internal/leftpage/widgets/p0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LO/q;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:I

.field public final synthetic m:Landroid/view/KeyEvent$Callback;


# direct methods
.method public synthetic constructor <init>(Landroid/view/KeyEvent$Callback;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/p0;->m:Landroid/view/KeyEvent$Callback;

    iput p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/p0;->k:I

    iput p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/p0;->l:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public j(Landroid/view/View;LO/p0;)LO/p0;
    .locals 5

    .line 1
    sget p1, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->k0:I

    .line 2
    .line 3
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/p0;->m:Landroid/view/KeyEvent$Callback;

    .line 4
    .line 5
    check-cast p1, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;

    .line 6
    .line 7
    iget-object v0, p2, LO/p0;->a:LO/l0;

    .line 8
    .line 9
    const/16 v1, 0x287

    .line 10
    .line 11
    invoke-virtual {v0, v1}, LO/l0;->f(I)LH/b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget v1, v0, LH/b;->b:I

    .line 16
    .line 17
    iput v1, p1, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->b0:I

    .line 18
    .line 19
    iget v2, v0, LH/b;->d:I

    .line 20
    .line 21
    iput v2, p1, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->a0:I

    .line 22
    .line 23
    iget-object v2, p1, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->P:Landroid/view/View;

    .line 24
    .line 25
    iget v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/p0;->k:I

    .line 26
    .line 27
    iget v4, v0, LH/b;->a:I

    .line 28
    .line 29
    add-int/2addr v4, v3

    .line 30
    iget v0, v0, LH/b;->c:I

    .line 31
    .line 32
    add-int/2addr v3, v0

    .line 33
    iget v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/p0;->l:I

    .line 34
    .line 35
    invoke-virtual {v2, v4, v1, v3, v0}, Landroid/view/View;->setPadding(IIII)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->I()V

    .line 39
    .line 40
    .line 41
    return-object p2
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
.end method
