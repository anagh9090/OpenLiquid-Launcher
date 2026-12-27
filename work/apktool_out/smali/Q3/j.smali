.class public final synthetic LQ3/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnScrollChangedListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LQ3/j;->k:I

    iput-object p2, p0, LQ3/j;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onScrollChanged()V
    .locals 4

    .line 1
    iget-object v0, p0, LQ3/j;->l:Ljava/lang/Object;

    .line 2
    .line 3
    iget v1, p0, LQ3/j;->k:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L0:I

    .line 9
    .line 10
    check-cast v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->R()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    const/4 v1, 0x0

    .line 17
    :goto_0
    move-object v2, v0

    .line 18
    check-cast v2, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;

    .line 19
    .line 20
    iget-object v2, v2, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->I:Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-ge v1, v3, :cond_0

    .line 27
    .line 28
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 33
    .line 34
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 35
    .line 36
    .line 37
    add-int/lit8 v1, v1, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    return-void

    .line 41
    :pswitch_1
    check-cast v0, LQ3/k;

    .line 42
    .line 43
    iget-object v0, v0, LQ3/k;->c:Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-static {v0}, Lcom/bumptech/glide/e;->W(Ljava/util/ArrayList;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
