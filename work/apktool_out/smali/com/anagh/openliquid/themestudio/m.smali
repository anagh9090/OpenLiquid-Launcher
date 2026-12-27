.class public final synthetic Lcom/anagh/openliquid/themestudio/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

.field public final synthetic m:I

.field public final synthetic n:Landroid/graphics/Bitmap;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;ILandroid/graphics/Bitmap;I)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/anagh/openliquid/themestudio/m;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/themestudio/m;->l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    iput p2, p0, Lcom/anagh/openliquid/themestudio/m;->m:I

    iput-object p3, p0, Lcom/anagh/openliquid/themestudio/m;->n:Landroid/graphics/Bitmap;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/themestudio/m;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/m;->l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 7
    .line 8
    iget v1, p0, Lcom/anagh/openliquid/themestudio/m;->m:I

    .line 9
    .line 10
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/m;->n:Landroid/graphics/Bitmap;

    .line 11
    .line 12
    iget-boolean v3, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->N:Z

    .line 13
    .line 14
    if-nez v3, :cond_1

    .line 15
    .line 16
    iget v3, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->W:I

    .line 17
    .line 18
    if-eq v1, v3, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v1, 0x0

    .line 22
    invoke-virtual {v0, v2, v1}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->N(Landroid/graphics/Bitmap;Z)V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    invoke-static {v2}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L(Landroid/graphics/Bitmap;)V

    .line 27
    .line 28
    .line 29
    :goto_1
    return-void

    .line 30
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/m;->l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 31
    .line 32
    iget v1, p0, Lcom/anagh/openliquid/themestudio/m;->m:I

    .line 33
    .line 34
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/m;->n:Landroid/graphics/Bitmap;

    .line 35
    .line 36
    iget-boolean v3, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->N:Z

    .line 37
    .line 38
    if-nez v3, :cond_4

    .line 39
    .line 40
    iget v3, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->J0:I

    .line 41
    .line 42
    if-eq v1, v3, :cond_2

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    iget-object v1, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K0:Landroid/graphics/Bitmap;

    .line 46
    .line 47
    iput-object v2, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K0:Landroid/graphics/Bitmap;

    .line 48
    .line 49
    iget-object v3, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->m0:Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;

    .line 50
    .line 51
    invoke-virtual {v3, v2}, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->setDemoGlassBackdrop(Landroid/graphics/Bitmap;)V

    .line 52
    .line 53
    .line 54
    iget-object v3, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->Z:Landroid/graphics/Bitmap;

    .line 55
    .line 56
    if-eqz v3, :cond_3

    .line 57
    .line 58
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-nez v3, :cond_3

    .line 63
    .line 64
    iget-object v3, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->n0:Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;

    .line 65
    .line 66
    iget-object v4, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->Z:Landroid/graphics/Bitmap;

    .line 67
    .line 68
    const/4 v5, 0x0

    .line 69
    invoke-virtual {v3, v4, v2, v5}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->l(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Z)V

    .line 70
    .line 71
    .line 72
    :cond_3
    if-eqz v1, :cond_5

    .line 73
    .line 74
    if-eq v1, v2, :cond_5

    .line 75
    .line 76
    iget-object v2, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->b0:Landroid/graphics/Bitmap;

    .line 77
    .line 78
    if-eq v1, v2, :cond_5

    .line 79
    .line 80
    iget-object v0, v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->c0:Landroid/graphics/Bitmap;

    .line 81
    .line 82
    if-eq v1, v0, :cond_5

    .line 83
    .line 84
    invoke-static {v1}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L(Landroid/graphics/Bitmap;)V

    .line 85
    .line 86
    .line 87
    goto :goto_3

    .line 88
    :cond_4
    :goto_2
    invoke-static {v2}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L(Landroid/graphics/Bitmap;)V

    .line 89
    .line 90
    .line 91
    :cond_5
    :goto_3
    return-void

    .line 92
    nop

    .line 93
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
