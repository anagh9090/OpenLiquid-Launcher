.class public final synthetic Lcom/anagh/openliquid/themestudio/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Lcom/anagh/openliquid/themestudio/PopularThemesActivity;

.field public final synthetic l:Landroid/content/Context;

.field public final synthetic m:I

.field public final synthetic n:I

.field public final synthetic o:I


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/themestudio/PopularThemesActivity;Landroid/content/Context;III)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/themestudio/d;->k:Lcom/anagh/openliquid/themestudio/PopularThemesActivity;

    iput-object p2, p0, Lcom/anagh/openliquid/themestudio/d;->l:Landroid/content/Context;

    iput p3, p0, Lcom/anagh/openliquid/themestudio/d;->m:I

    iput p4, p0, Lcom/anagh/openliquid/themestudio/d;->n:I

    iput p5, p0, Lcom/anagh/openliquid/themestudio/d;->o:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v1, p0, Lcom/anagh/openliquid/themestudio/d;->k:Lcom/anagh/openliquid/themestudio/PopularThemesActivity;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/d;->l:Landroid/content/Context;

    .line 4
    .line 5
    iget v2, p0, Lcom/anagh/openliquid/themestudio/d;->m:I

    .line 6
    .line 7
    iget v3, p0, Lcom/anagh/openliquid/themestudio/d;->n:I

    .line 8
    .line 9
    iget v4, p0, Lcom/anagh/openliquid/themestudio/d;->o:I

    .line 10
    .line 11
    iget-boolean v5, v1, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->i0:Z

    .line 12
    .line 13
    if-eqz v5, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    const/16 v5, 0x168

    .line 17
    .line 18
    invoke-static {v0, v5}, Lc2/a;->I(Landroid/content/Context;I)Landroid/graphics/Bitmap;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sget-object v6, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 23
    .line 24
    invoke-static {v0, v2, v5, v6}, Lc2/a;->h(Landroid/graphics/Bitmap;IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    if-eq v2, v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    if-nez v5, :cond_1

    .line 35
    .line 36
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    .line 37
    .line 38
    .line 39
    :cond_1
    const/16 v0, 0x12

    .line 40
    .line 41
    invoke-static {v2, v0}, Lc2/a;->c(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    if-eq v2, v0, :cond_2

    .line 46
    .line 47
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    if-nez v5, :cond_2

    .line 52
    .line 53
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->recycle()V

    .line 54
    .line 55
    .line 56
    :cond_2
    iget-object v6, v1, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->H:Landroid/os/Handler;

    .line 57
    .line 58
    move-object v2, v0

    .line 59
    new-instance v0, Lcom/anagh/openliquid/themestudio/c;

    .line 60
    .line 61
    const/4 v5, 0x0

    .line 62
    invoke-direct/range {v0 .. v5}, Lcom/anagh/openliquid/themestudio/c;-><init>(Ljava/lang/Object;Landroid/graphics/Bitmap;III)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v6, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 66
    .line 67
    .line 68
    return-void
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
