.class public final synthetic Lt3/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lt3/b;->k:I

    iput-object p2, p0, Lt3/b;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget v0, p0, Lt3/b;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lt3/b;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/anagh/openliquid/internal/Launcher;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->updateLiquidGlassBackdrop()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, Lt3/b;->l:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lcom/anagh/openliquid/internal/util/DeleteCircleView;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/anagh/openliquid/internal/util/DeleteCircleView;->a(Lcom/anagh/openliquid/internal/util/DeleteCircleView;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    iget-object v0, p0, Lt3/b;->l:Ljava/lang/Object;

    .line 23
    .line 24
    move-object v1, v0

    .line 25
    check-cast v1, Lt3/c;

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iput-object v0, v1, Lt3/c;->i:Lt3/b;

    .line 29
    .line 30
    iget-object v0, v1, Lt3/c;->F:Lt3/e;

    .line 31
    .line 32
    iget-boolean v2, v0, Lt3/e;->P0:Z

    .line 33
    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    iget-boolean v0, v1, Lt3/c;->l:Z

    .line 43
    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    iget-object v6, v1, Lt3/c;->a:Landroid/view/animation/PathInterpolator;

    .line 48
    .line 49
    const/4 v2, 0x0

    .line 50
    const/high16 v3, 0x3f800000    # 1.0f

    .line 51
    .line 52
    const-wide/16 v4, 0x170

    .line 53
    .line 54
    invoke-virtual/range {v1 .. v6}, Lt3/c;->k(FFJLandroid/view/animation/PathInterpolator;)V

    .line 55
    .line 56
    .line 57
    :cond_1
    :goto_0
    return-void

    .line 58
    nop

    .line 59
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
