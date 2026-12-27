.class public final synthetic Ll3/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ll3/f;

.field public final synthetic m:Lcom/anagh/openliquid/internal/Launcher;

.field public final synthetic n:I


# direct methods
.method public synthetic constructor <init>(Ll3/f;Lcom/anagh/openliquid/internal/Launcher;II)V
    .locals 0

    .line 1
    iput p4, p0, Ll3/c;->k:I

    iput-object p1, p0, Ll3/c;->l:Ll3/f;

    iput-object p2, p0, Ll3/c;->m:Lcom/anagh/openliquid/internal/Launcher;

    iput p3, p0, Ll3/c;->n:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Ll3/c;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ll3/c;->l:Ll3/f;

    .line 7
    .line 8
    iget-object v1, p0, Ll3/c;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 9
    .line 10
    iget v2, p0, Ll3/c;->n:I

    .line 11
    .line 12
    iget-boolean v0, v0, Ll3/f;->o:Z

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/app/Activity;->isDestroyed()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    sget-object v0, Lw3/P;->b:Lw3/O;

    .line 23
    .line 24
    iget-boolean v0, v0, Lw3/O;->m:Z

    .line 25
    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    int-to-float v2, v2

    .line 33
    invoke-static {v0, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->e0(Landroid/view/View;F)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getSearchView()Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getSearchView()Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_0

    .line 51
    .line 52
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getSearchView()Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-static {v0, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->e0(Landroid/view/View;F)V

    .line 57
    .line 58
    .line 59
    :cond_0
    return-void

    .line 60
    :pswitch_0
    iget-object v0, p0, Ll3/c;->l:Ll3/f;

    .line 61
    .line 62
    iget-object v1, p0, Ll3/c;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 63
    .line 64
    iget v2, p0, Ll3/c;->n:I

    .line 65
    .line 66
    iget-boolean v0, v0, Ll3/f;->o:Z

    .line 67
    .line 68
    if-nez v0, :cond_1

    .line 69
    .line 70
    sget-object v0, Lw3/P;->b:Lw3/O;

    .line 71
    .line 72
    iget-boolean v0, v0, Lw3/O;->d:Z

    .line 73
    .line 74
    if-eqz v0, :cond_1

    .line 75
    .line 76
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/Launcher;->updateIconTextColor(I)V

    .line 77
    .line 78
    .line 79
    :cond_1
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
