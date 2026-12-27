.class public final synthetic Lcom/anagh/openliquid/internal/A0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/anagh/openliquid/internal/j0;


# instance fields
.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/A0;->k:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/graphics/Bitmap;II)V
    .locals 8

    .line 1
    sget-object v0, Lcom/anagh/openliquid/internal/Folder;->l0:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/A0;->k:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Ljava/lang/ref/WeakReference;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    move-object v7, v0

    .line 12
    check-cast v7, Lcom/anagh/openliquid/internal/Folder;

    .line 13
    .line 14
    if-eqz v7, :cond_4

    .line 15
    .line 16
    iget-object v0, v7, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {v7}, Landroid/view/View;->isAttachedToWindow()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_2

    .line 32
    .line 33
    iget-object v0, v7, Lcom/anagh/openliquid/internal/Folder;->z:Landroid/graphics/Bitmap;

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    if-eq v0, p1, :cond_1

    .line 38
    .line 39
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_1

    .line 44
    .line 45
    iget-object v0, v7, Lcom/anagh/openliquid/internal/Folder;->z:Landroid/graphics/Bitmap;

    .line 46
    .line 47
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    .line 48
    .line 49
    .line 50
    :cond_1
    iput-object p1, v7, Lcom/anagh/openliquid/internal/Folder;->z:Landroid/graphics/Bitmap;

    .line 51
    .line 52
    iput p2, v7, Lcom/anagh/openliquid/internal/Folder;->A:I

    .line 53
    .line 54
    iput p3, v7, Lcom/anagh/openliquid/internal/Folder;->B:I

    .line 55
    .line 56
    return-void

    .line 57
    :cond_2
    iget v0, v7, Lcom/anagh/openliquid/internal/Folder;->M:I

    .line 58
    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    iget-object v0, v7, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 62
    .line 63
    if-eqz v0, :cond_3

    .line 64
    .line 65
    const/4 v2, 0x0

    .line 66
    const/4 v3, 0x0

    .line 67
    const/4 v4, 0x1

    .line 68
    move-object v1, p1

    .line 69
    move v5, p2

    .line 70
    move v6, p3

    .line 71
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->R(Landroid/graphics/Bitmap;IIZII)V

    .line 72
    .line 73
    .line 74
    iget-object v0, v7, Lcom/anagh/openliquid/internal/Folder;->x:Lm3/e;

    .line 75
    .line 76
    if-eqz v0, :cond_5

    .line 77
    .line 78
    const/4 v2, 0x0

    .line 79
    const/4 v3, 0x0

    .line 80
    move-object v1, p1

    .line 81
    move v4, p2

    .line 82
    move v5, p3

    .line 83
    invoke-virtual/range {v0 .. v5}, Lm3/e;->f(Landroid/graphics/Bitmap;IIII)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_3
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-nez v0, :cond_5

    .line 92
    .line 93
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :cond_4
    :goto_0
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-nez v0, :cond_5

    .line 102
    .line 103
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    .line 104
    .line 105
    .line 106
    :cond_5
    return-void
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
.end method

.method public b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/A0;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/anagh/openliquid/internal/Folder;

    .line 4
    .line 5
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v0, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method
