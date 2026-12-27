.class public final synthetic Lm3/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Landroid/graphics/Bitmap;

.field public final synthetic l:Landroid/graphics/Bitmap;

.field public final synthetic m:I

.field public final synthetic n:I

.field public final synthetic o:Ljava/lang/ref/WeakReference;

.field public final synthetic p:I

.field public final synthetic q:I


# direct methods
.method public synthetic constructor <init>(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;IILjava/lang/ref/WeakReference;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm3/f;->k:Landroid/graphics/Bitmap;

    iput-object p2, p0, Lm3/f;->l:Landroid/graphics/Bitmap;

    iput p3, p0, Lm3/f;->m:I

    iput p4, p0, Lm3/f;->n:I

    iput-object p5, p0, Lm3/f;->o:Ljava/lang/ref/WeakReference;

    iput p6, p0, Lm3/f;->p:I

    iput p7, p0, Lm3/f;->q:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lm3/f;->k:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    iget-object v1, p0, Lm3/f;->l:Landroid/graphics/Bitmap;

    .line 4
    .line 5
    iget v2, p0, Lm3/f;->m:I

    .line 6
    .line 7
    iget v3, p0, Lm3/f;->n:I

    .line 8
    .line 9
    :try_start_0
    invoke-static {v0, v1, v2, v3}, Lm3/l;->a(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;

    .line 10
    .line 11
    .line 12
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->recycle()V

    .line 20
    .line 21
    .line 22
    :cond_0
    :goto_0
    move-object v3, v0

    .line 23
    goto :goto_1

    .line 24
    :catchall_0
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->recycle()V

    .line 31
    .line 32
    .line 33
    :cond_1
    const/4 v0, 0x0

    .line 34
    goto :goto_0

    .line 35
    :goto_1
    sget-object v0, Lm3/l;->b:Landroid/os/Handler;

    .line 36
    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    new-instance v1, Lcom/anagh/openliquid/themestudio/c;

    .line 40
    .line 41
    iget-object v2, p0, Lm3/f;->o:Ljava/lang/ref/WeakReference;

    .line 42
    .line 43
    iget v4, p0, Lm3/f;->p:I

    .line 44
    .line 45
    iget v5, p0, Lm3/f;->q:I

    .line 46
    .line 47
    const/4 v6, 0x1

    .line 48
    invoke-direct/range {v1 .. v6}, Lcom/anagh/openliquid/themestudio/c;-><init>(Ljava/lang/Object;Landroid/graphics/Bitmap;III)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 52
    .line 53
    .line 54
    :cond_2
    return-void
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
