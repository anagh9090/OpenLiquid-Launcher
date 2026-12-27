.class public final synthetic Lm3/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Lm3/t;

.field public final synthetic l:Z

.field public final synthetic m:I

.field public final synthetic n:Landroid/graphics/Bitmap;

.field public final synthetic o:I

.field public final synthetic p:I

.field public final synthetic q:I

.field public final synthetic r:I


# direct methods
.method public synthetic constructor <init>(Lm3/t;ZILandroid/graphics/Bitmap;IIII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm3/s;->k:Lm3/t;

    iput-boolean p2, p0, Lm3/s;->l:Z

    iput p3, p0, Lm3/s;->m:I

    iput-object p4, p0, Lm3/s;->n:Landroid/graphics/Bitmap;

    iput p5, p0, Lm3/s;->o:I

    iput p6, p0, Lm3/s;->p:I

    iput p7, p0, Lm3/s;->q:I

    iput p8, p0, Lm3/s;->r:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget-object v0, p0, Lm3/s;->k:Lm3/t;

    .line 2
    .line 3
    iget-boolean v1, v0, Lm3/t;->A:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v1, 0x0

    .line 9
    iput-boolean v1, v0, Lm3/t;->w:Z

    .line 10
    .line 11
    iget-boolean v2, p0, Lm3/s;->l:Z

    .line 12
    .line 13
    if-eqz v2, :cond_2

    .line 14
    .line 15
    iget-boolean v2, v0, Lm3/t;->v:Z

    .line 16
    .line 17
    if-eqz v2, :cond_2

    .line 18
    .line 19
    iget-object v2, v0, Lm3/t;->a:Ljava/lang/ref/WeakReference;

    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    move-object v3, v2

    .line 26
    check-cast v3, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 27
    .line 28
    if-eqz v3, :cond_2

    .line 29
    .line 30
    invoke-virtual {v3}, Landroid/view/View;->isAttachedToWindow()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    iget v2, p0, Lm3/s;->m:I

    .line 37
    .line 38
    iput v2, v0, Lm3/t;->u:I

    .line 39
    .line 40
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getBackdropManager()Lm3/e;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    if-eqz v2, :cond_1

    .line 45
    .line 46
    const/4 v2, 0x0

    .line 47
    invoke-virtual {v3, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    iget v8, p0, Lm3/s;->q:I

    .line 51
    .line 52
    iget v9, p0, Lm3/s;->r:I

    .line 53
    .line 54
    iget-object v4, p0, Lm3/s;->n:Landroid/graphics/Bitmap;

    .line 55
    .line 56
    iget v5, p0, Lm3/s;->o:I

    .line 57
    .line 58
    iget v6, p0, Lm3/s;->p:I

    .line 59
    .line 60
    const/4 v7, 0x0

    .line 61
    invoke-virtual/range {v3 .. v9}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->R(Landroid/graphics/Bitmap;IIZII)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 65
    .line 66
    .line 67
    :cond_2
    iget-boolean v2, v0, Lm3/t;->y:Z

    .line 68
    .line 69
    if-eqz v2, :cond_3

    .line 70
    .line 71
    iget-boolean v2, v0, Lm3/t;->v:Z

    .line 72
    .line 73
    if-eqz v2, :cond_3

    .line 74
    .line 75
    iget-boolean v2, v0, Lm3/t;->x:Z

    .line 76
    .line 77
    iput-boolean v1, v0, Lm3/t;->y:Z

    .line 78
    .line 79
    iput-boolean v1, v0, Lm3/t;->x:Z

    .line 80
    .line 81
    invoke-virtual {v0, v2}, Lm3/t;->d(Z)V

    .line 82
    .line 83
    .line 84
    :cond_3
    :goto_0
    return-void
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
