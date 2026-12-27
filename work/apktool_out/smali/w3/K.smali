.class public final Lw3/K;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/graphics/Path;

.field public final b:Landroid/graphics/Bitmap;

.field public final c:[B


# direct methods
.method public constructor <init>(IFI)V
    .locals 11

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1, p3}, Ljava/lang/Math;->min(II)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    int-to-float v0, v0

    .line 9
    sget v1, Lw3/M;->T:F

    .line 10
    .line 11
    const/high16 v2, 0x3f000000    # 0.5f

    .line 12
    .line 13
    mul-float v0, v0, v2

    .line 14
    .line 15
    mul-float v0, v0, v1

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    sub-float/2addr v0, p2

    .line 19
    invoke-static {v1, v0}, Ljava/lang/Math;->max(FF)F

    .line 20
    .line 21
    .line 22
    move-result v7

    .line 23
    new-instance v2, Landroid/graphics/Path;

    .line 24
    .line 25
    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    .line 26
    .line 27
    .line 28
    int-to-float v0, p1

    .line 29
    sub-float/2addr v0, p2

    .line 30
    invoke-static {p2, v0}, Ljava/lang/Math;->max(FF)F

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    int-to-float v0, p3

    .line 35
    sub-float/2addr v0, p2

    .line 36
    invoke-static {p2, v0}, Ljava/lang/Math;->max(FF)F

    .line 37
    .line 38
    .line 39
    move-result v6

    .line 40
    move v4, p2

    .line 41
    move v8, v7

    .line 42
    move v3, p2

    .line 43
    invoke-static/range {v2 .. v8}, Lm3/w;->b(Landroid/graphics/Path;FFFFFF)V

    .line 44
    .line 45
    .line 46
    iput-object v2, p0, Lw3/K;->a:Landroid/graphics/Path;

    .line 47
    .line 48
    sget-object p2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 49
    .line 50
    invoke-static {p1, p3, p2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    new-instance p2, Landroid/graphics/Canvas;

    .line 55
    .line 56
    invoke-direct {p2, v3}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 57
    .line 58
    .line 59
    sget-object v0, Lw3/M;->E:LJ4/b;

    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    check-cast v1, Landroid/graphics/Paint;

    .line 66
    .line 67
    if-nez v1, :cond_0

    .line 68
    .line 69
    new-instance v1, Landroid/graphics/Paint;

    .line 70
    .line 71
    const/4 v4, 0x1

    .line 72
    invoke-direct {v1, v4}, Landroid/graphics/Paint;-><init>(I)V

    .line 73
    .line 74
    .line 75
    sget-object v4, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 76
    .line 77
    invoke-virtual {v1, v4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    :cond_0
    const/4 v0, -0x1

    .line 84
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 85
    .line 86
    .line 87
    const/16 v0, 0xff

    .line 88
    .line 89
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p2, v2, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 93
    .line 94
    .line 95
    const/4 v0, 0x0

    .line 96
    invoke-virtual {p2, v0}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 97
    .line 98
    .line 99
    iput-object v3, p0, Lw3/K;->b:Landroid/graphics/Bitmap;

    .line 100
    .line 101
    mul-int p2, p1, p3

    .line 102
    .line 103
    invoke-static {p2}, Lw3/M;->M(I)[I

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    const/4 v8, 0x0

    .line 108
    const/4 v5, 0x0

    .line 109
    const/4 v7, 0x0

    .line 110
    move v9, p1

    .line 111
    move v6, p1

    .line 112
    move v10, p3

    .line 113
    invoke-virtual/range {v3 .. v10}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    .line 114
    .line 115
    .line 116
    new-array p1, p2, [B

    .line 117
    .line 118
    const/4 p3, 0x0

    .line 119
    :goto_0
    if-ge p3, p2, :cond_1

    .line 120
    .line 121
    aget v0, v4, p3

    .line 122
    .line 123
    ushr-int/lit8 v0, v0, 0x18

    .line 124
    .line 125
    int-to-byte v0, v0

    .line 126
    aput-byte v0, p1, p3

    .line 127
    .line 128
    add-int/lit8 p3, p3, 0x1

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_1
    iput-object p1, p0, Lw3/K;->c:[B

    .line 132
    .line 133
    return-void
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
