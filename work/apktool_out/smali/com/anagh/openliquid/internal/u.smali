.class public final synthetic Lcom/anagh/openliquid/internal/u;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lcom/anagh/openliquid/internal/BlurScreenLayout;

.field public final synthetic b:I

.field public final synthetic c:Landroid/graphics/Bitmap;

.field public final synthetic d:I

.field public final synthetic e:Z

.field public final synthetic f:I

.field public final synthetic g:I

.field public final synthetic h:Lcom/anagh/openliquid/internal/DragLayer;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/BlurScreenLayout;ILandroid/graphics/Bitmap;IZIILcom/anagh/openliquid/internal/DragLayer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/u;->a:Lcom/anagh/openliquid/internal/BlurScreenLayout;

    iput p2, p0, Lcom/anagh/openliquid/internal/u;->b:I

    iput-object p3, p0, Lcom/anagh/openliquid/internal/u;->c:Landroid/graphics/Bitmap;

    iput p4, p0, Lcom/anagh/openliquid/internal/u;->d:I

    iput-boolean p5, p0, Lcom/anagh/openliquid/internal/u;->e:Z

    iput p6, p0, Lcom/anagh/openliquid/internal/u;->f:I

    iput p7, p0, Lcom/anagh/openliquid/internal/u;->g:I

    iput-object p8, p0, Lcom/anagh/openliquid/internal/u;->h:Lcom/anagh/openliquid/internal/DragLayer;

    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/u;->a:Lcom/anagh/openliquid/internal/BlurScreenLayout;

    .line 2
    .line 3
    iget v1, p0, Lcom/anagh/openliquid/internal/u;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/anagh/openliquid/internal/u;->c:Landroid/graphics/Bitmap;

    .line 6
    .line 7
    iget v3, p0, Lcom/anagh/openliquid/internal/u;->d:I

    .line 8
    .line 9
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/u;->e:Z

    .line 10
    .line 11
    iget v5, p0, Lcom/anagh/openliquid/internal/u;->f:I

    .line 12
    .line 13
    iget v6, p0, Lcom/anagh/openliquid/internal/u;->g:I

    .line 14
    .line 15
    iget-object v7, p0, Lcom/anagh/openliquid/internal/u;->h:Lcom/anagh/openliquid/internal/DragLayer;

    .line 16
    .line 17
    iget v8, v0, Lcom/anagh/openliquid/internal/BlurScreenLayout;->I:I

    .line 18
    .line 19
    if-eq v1, v8, :cond_0

    .line 20
    .line 21
    invoke-static {v2}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    if-eqz p1, :cond_1

    .line 26
    .line 27
    new-instance p1, Lcom/anagh/openliquid/internal/C;

    .line 28
    .line 29
    const/4 v7, 0x1

    .line 30
    invoke-direct {p1, v2, v7, v5, v6}, Lcom/anagh/openliquid/internal/C;-><init>(Landroid/graphics/Bitmap;III)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1, v3, p1, v4}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->G(IILcom/anagh/openliquid/internal/C;Z)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    invoke-static {v2}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->z(Landroid/graphics/Bitmap;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v7, v1, v3, v4}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->n(Lcom/anagh/openliquid/internal/DragLayer;IIZ)V

    .line 41
    .line 42
    .line 43
    return-void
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
    .line 108
.end method
