.class public Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;
.super Lcom/anagh/openliquid/internal/core/LiquidGlassView;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;


# instance fields
.field public final P0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

.field public final Q0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

.field public final R0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

.field public final S0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

.field public final T0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public final U0:Landroid/graphics/RectF;

.field public V0:Ljava/lang/String;

.field public final W0:Lcom/anagh/openliquid/internal/Launcher;

.field public X0:Z

.field public Y0:Z

.field public Z0:Ljava/util/ArrayList;

.field public a1:Lcom/anagh/openliquid/internal/appslibrary/h;

.field public b1:Landroid/graphics/drawable/Drawable;

.field public c1:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    .line 4
    .line 5
    new-instance p2, Landroid/graphics/RectF;

    .line 6
    .line 7
    invoke-direct {p2}, Landroid/graphics/RectF;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object p2, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->U0:Landroid/graphics/RectF;

    .line 11
    .line 12
    const-string p2, ""

    .line 13
    .line 14
    iput-object p2, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->V0:Ljava/lang/String;

    .line 15
    .line 16
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->X0:Z

    .line 17
    .line 18
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->Y0:Z

    .line 19
    .line 20
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->c1:Z

    .line 21
    .line 22
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    const v0, 0x7f0d003d

    .line 27
    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    invoke-virtual {p2, v0, p0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    instance-of p2, p1, Lcom/anagh/openliquid/internal/Launcher;

    .line 34
    .line 35
    if-eqz p2, :cond_0

    .line 36
    .line 37
    check-cast p1, Lcom/anagh/openliquid/internal/Launcher;

    .line 38
    .line 39
    iput-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->W0:Lcom/anagh/openliquid/internal/Launcher;

    .line 40
    .line 41
    :cond_0
    const p1, 0x7f0a0084

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 49
    .line 50
    iput-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->T0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 51
    .line 52
    const p1, 0x7f0a0080

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 60
    .line 61
    iput-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->P0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 62
    .line 63
    const p2, 0x7f0a0081

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    check-cast p2, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 71
    .line 72
    iput-object p2, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->Q0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 73
    .line 74
    const v0, 0x7f0a0082

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 82
    .line 83
    iput-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->R0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 84
    .line 85
    const v1, 0x7f0a0083

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    check-cast v1, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 93
    .line 94
    iput-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->S0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 95
    .line 96
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->k0()V

    .line 97
    .line 98
    .line 99
    sget-boolean v2, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 100
    .line 101
    if-eqz v2, :cond_1

    .line 102
    .line 103
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->W0:Lcom/anagh/openliquid/internal/Launcher;

    .line 104
    .line 105
    if-eqz v2, :cond_1

    .line 106
    .line 107
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    if-eqz v2, :cond_1

    .line 112
    .line 113
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->W0:Lcom/anagh/openliquid/internal/Launcher;

    .line 114
    .line 115
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    invoke-virtual {p0, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 120
    .line 121
    .line 122
    :cond_1
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p2, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 132
    .line 133
    .line 134
    return-void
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
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
.end method


# virtual methods
.method public final b0()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->j0(Z)V

    .line 6
    .line 7
    .line 8
    return-void
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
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

.method public final d0()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getBackdropManager()Lm3/e;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getBackdropBitmap()Landroid/graphics/Bitmap;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->W0:Lcom/anagh/openliquid/internal/Launcher;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->W0:Lcom/anagh/openliquid/internal/Launcher;

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    invoke-super {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->d0()V

    .line 39
    .line 40
    .line 41
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 42
    .line 43
    if-nez v0, :cond_1

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->k0()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 49
    .line 50
    .line 51
    :cond_1
    return-void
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

.method public final dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_5

    .line 6
    .line 7
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->b1:Landroid/graphics/drawable/Drawable;

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->k0()V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->b1:Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    if-eqz v0, :cond_4

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    invoke-virtual {v0, v1, v1, v2, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->b1:Landroid/graphics/drawable/Drawable;

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    sget-object v0, Lw3/P;->b:Lw3/O;

    .line 41
    .line 42
    iget v0, v0, Lw3/O;->j:I

    .line 43
    .line 44
    const/4 v2, 0x1

    .line 45
    if-ne v0, v2, :cond_2

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    sget-object v0, Lw3/P;->b:Lw3/O;

    .line 49
    .line 50
    iget v0, v0, Lw3/O;->j:I

    .line 51
    .line 52
    const/4 v2, 0x2

    .line 53
    if-ne v0, v2, :cond_3

    .line 54
    .line 55
    :goto_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->getGlassLeft()F

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->getGlassTop()F

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    invoke-virtual {p0, p1, v0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->u(Landroid/graphics/Canvas;FF)V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->b1:Landroid/graphics/drawable/Drawable;

    .line 68
    .line 69
    if-eqz v0, :cond_4

    .line 70
    .line 71
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    invoke-virtual {v0, v1, v1, v2, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 80
    .line 81
    .line 82
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->b1:Landroid/graphics/drawable/Drawable;

    .line 83
    .line 84
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 85
    .line 86
    .line 87
    :cond_4
    :goto_1
    invoke-super {p0, p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :cond_5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->P0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 92
    .line 93
    if-eqz v0, :cond_6

    .line 94
    .line 95
    invoke-virtual {p0}, Landroid/view/View;->getDrawingTime()J

    .line 96
    .line 97
    .line 98
    move-result-wide v1

    .line 99
    invoke-virtual {p0, p1, v0, v1, v2}, Landroid/view/ViewGroup;->drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z

    .line 100
    .line 101
    .line 102
    :cond_6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->Q0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 103
    .line 104
    if-eqz v0, :cond_7

    .line 105
    .line 106
    invoke-virtual {p0}, Landroid/view/View;->getDrawingTime()J

    .line 107
    .line 108
    .line 109
    move-result-wide v1

    .line 110
    invoke-virtual {p0, p1, v0, v1, v2}, Landroid/view/ViewGroup;->drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z

    .line 111
    .line 112
    .line 113
    :cond_7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->R0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 114
    .line 115
    if-eqz v0, :cond_8

    .line 116
    .line 117
    invoke-virtual {p0}, Landroid/view/View;->getDrawingTime()J

    .line 118
    .line 119
    .line 120
    move-result-wide v1

    .line 121
    invoke-virtual {p0, p1, v0, v1, v2}, Landroid/view/ViewGroup;->drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z

    .line 122
    .line 123
    .line 124
    :cond_8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->S0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 125
    .line 126
    if-eqz v0, :cond_9

    .line 127
    .line 128
    invoke-virtual {p0}, Landroid/view/View;->getDrawingTime()J

    .line 129
    .line 130
    .line 131
    move-result-wide v1

    .line 132
    invoke-virtual {p0, p1, v0, v1, v2}, Landroid/view/ViewGroup;->drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z

    .line 133
    .line 134
    .line 135
    :cond_9
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->T0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 136
    .line 137
    if-eqz v0, :cond_a

    .line 138
    .line 139
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    if-nez v0, :cond_a

    .line 144
    .line 145
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->T0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 146
    .line 147
    invoke-virtual {p0}, Landroid/view/View;->getDrawingTime()J

    .line 148
    .line 149
    .line 150
    move-result-wide v1

    .line 151
    invoke-virtual {p0, p1, v0, v1, v2}, Landroid/view/ViewGroup;->drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z

    .line 152
    .line 153
    .line 154
    :cond_a
    return-void
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
.end method

.method public getGlassHeight()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->U0:Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/RectF;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0

    .line 14
    :cond_0
    invoke-virtual {v0}, Landroid/graphics/RectF;->height()F

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    float-to-int v0, v0

    .line 19
    return v0
    .line 20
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

.method public getGlassLeft()F
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->U0:Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/RectF;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return v0

    .line 11
    :cond_0
    iget v0, v0, Landroid/graphics/RectF;->left:F

    .line 12
    .line 13
    return v0
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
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

.method public getGlassTop()F
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->U0:Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/RectF;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return v0

    .line 11
    :cond_0
    iget v0, v0, Landroid/graphics/RectF;->top:F

    .line 12
    .line 13
    return v0
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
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

.method public getGlassWidth()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->U0:Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/RectF;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0

    .line 14
    :cond_0
    invoke-virtual {v0}, Landroid/graphics/RectF;->width()F

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    float-to-int v0, v0

    .line 19
    return v0
    .line 20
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

.method public final i0(Ljava/util/ArrayList;Z)V
    .locals 9

    .line 1
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->Y0:Z

    .line 2
    .line 3
    iput-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->Z0:Ljava/util/ArrayList;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->P0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/BubbleTextView;->setTag(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->A0()V

    .line 12
    .line 13
    .line 14
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->Q0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 15
    .line 16
    invoke-virtual {v2, v1}, Lcom/anagh/openliquid/internal/BubbleTextView;->setTag(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->A0()V

    .line 20
    .line 21
    .line 22
    iget-object v3, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->R0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 23
    .line 24
    invoke-virtual {v3, v1}, Lcom/anagh/openliquid/internal/BubbleTextView;->setTag(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->A0()V

    .line 28
    .line 29
    .line 30
    iget-object v4, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->S0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 31
    .line 32
    invoke-virtual {v4, v1}, Lcom/anagh/openliquid/internal/BubbleTextView;->setTag(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->A0()V

    .line 36
    .line 37
    .line 38
    const/4 v5, 0x0

    .line 39
    iput-boolean v5, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->X0:Z

    .line 40
    .line 41
    if-eqz p2, :cond_0

    .line 42
    .line 43
    invoke-virtual {p0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->z0()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->z0()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->z0()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->z0()V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_0
    invoke-virtual {p0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v5}, Landroid/view/View;->setClickable(Z)V

    .line 63
    .line 64
    .line 65
    if-eqz p1, :cond_5

    .line 66
    .line 67
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    const/4 v1, 0x4

    .line 72
    const/4 v6, 0x3

    .line 73
    const/4 v7, 0x2

    .line 74
    const/4 v8, 0x1

    .line 75
    if-le p2, v1, :cond_2

    .line 76
    .line 77
    invoke-virtual {p1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-virtual {v0, p2}, Lcom/anagh/openliquid/internal/BubbleTextView;->setTag(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    check-cast p2, Lcom/anagh/openliquid/internal/c;

    .line 89
    .line 90
    invoke-virtual {v0, p2}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->k0(Lcom/anagh/openliquid/internal/c;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-virtual {v2, p2}, Lcom/anagh/openliquid/internal/BubbleTextView;->setTag(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    check-cast p2, Lcom/anagh/openliquid/internal/c;

    .line 105
    .line 106
    invoke-virtual {v2, p2}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->k0(Lcom/anagh/openliquid/internal/c;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    invoke-virtual {v3, p2}, Lcom/anagh/openliquid/internal/BubbleTextView;->setTag(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    check-cast p2, Lcom/anagh/openliquid/internal/c;

    .line 121
    .line 122
    invoke-virtual {v3, p2}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->k0(Lcom/anagh/openliquid/internal/c;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    invoke-virtual {v4, p2}, Lcom/anagh/openliquid/internal/BubbleTextView;->setTag(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v4, p1}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->y0(Ljava/util/ArrayList;)V

    .line 133
    .line 134
    .line 135
    iget-object p2, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->V0:Ljava/lang/String;

    .line 136
    .line 137
    iput-object p1, v4, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->F1:Ljava/util/ArrayList;

    .line 138
    .line 139
    iput-object p2, v4, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->G1:Ljava/lang/String;

    .line 140
    .line 141
    iget-object v0, v4, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->E1:Lcom/anagh/openliquid/internal/appslibrary/h;

    .line 142
    .line 143
    if-eqz v0, :cond_1

    .line 144
    .line 145
    invoke-virtual {v0, p2, p1}, Lcom/anagh/openliquid/internal/appslibrary/h;->d(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 146
    .line 147
    .line 148
    :cond_1
    iput-boolean v8, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->X0:Z

    .line 149
    .line 150
    return-void

    .line 151
    :cond_2
    if-lez p2, :cond_5

    .line 152
    .line 153
    invoke-virtual {p1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/BubbleTextView;->setTag(Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    check-cast v1, Lcom/anagh/openliquid/internal/c;

    .line 165
    .line 166
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->k0(Lcom/anagh/openliquid/internal/c;)V

    .line 167
    .line 168
    .line 169
    if-le p2, v8, :cond_3

    .line 170
    .line 171
    invoke-virtual {p1, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-virtual {v2, v0}, Lcom/anagh/openliquid/internal/BubbleTextView;->setTag(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p1, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    check-cast v0, Lcom/anagh/openliquid/internal/c;

    .line 183
    .line 184
    invoke-virtual {v2, v0}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->k0(Lcom/anagh/openliquid/internal/c;)V

    .line 185
    .line 186
    .line 187
    :cond_3
    if-le p2, v7, :cond_4

    .line 188
    .line 189
    invoke-virtual {p1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    invoke-virtual {v3, v0}, Lcom/anagh/openliquid/internal/BubbleTextView;->setTag(Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    check-cast v0, Lcom/anagh/openliquid/internal/c;

    .line 201
    .line 202
    invoke-virtual {v3, v0}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->k0(Lcom/anagh/openliquid/internal/c;)V

    .line 203
    .line 204
    .line 205
    :cond_4
    if-le p2, v6, :cond_5

    .line 206
    .line 207
    invoke-virtual {p1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object p2

    .line 211
    invoke-virtual {v4, p2}, Lcom/anagh/openliquid/internal/BubbleTextView;->setTag(Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    check-cast p1, Lcom/anagh/openliquid/internal/c;

    .line 219
    .line 220
    invoke-virtual {v4, p1}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->k0(Lcom/anagh/openliquid/internal/c;)V

    .line 221
    .line 222
    .line 223
    :cond_5
    return-void
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
.end method

.method public final j0(Z)V
    .locals 4

    .line 1
    invoke-static {}, Lw3/M;->K()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->S0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->R0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 11
    .line 12
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->Q0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 13
    .line 14
    iget-object v3, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->P0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 15
    .line 16
    if-eqz p1, :cond_4

    .line 17
    .line 18
    if-eqz v3, :cond_1

    .line 19
    .line 20
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->u0()V

    .line 21
    .line 22
    .line 23
    :cond_1
    if-eqz v2, :cond_2

    .line 24
    .line 25
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->u0()V

    .line 26
    .line 27
    .line 28
    :cond_2
    if-eqz v1, :cond_3

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->u0()V

    .line 31
    .line 32
    .line 33
    :cond_3
    if-eqz v0, :cond_8

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->u0()V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_4
    if-eqz v3, :cond_5

    .line 40
    .line 41
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->v0()V

    .line 42
    .line 43
    .line 44
    :cond_5
    if-eqz v2, :cond_6

    .line 45
    .line 46
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->v0()V

    .line 47
    .line 48
    .line 49
    :cond_6
    if-eqz v1, :cond_7

    .line 50
    .line 51
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->v0()V

    .line 52
    .line 53
    .line 54
    :cond_7
    if-eqz v0, :cond_8

    .line 55
    .line 56
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->v0()V

    .line 57
    .line 58
    .line 59
    :cond_8
    :goto_0
    return-void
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

.method public final k0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->W0:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, v0, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const v0, 0x7f08016f

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const v0, 0x7f08016e

    .line 14
    .line 15
    .line 16
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1, v0}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->b1:Landroid/graphics/drawable/Drawable;

    .line 25
    .line 26
    return-void
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->W0:Lcom/anagh/openliquid/internal/Launcher;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getBackdropManager()Lm3/e;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getBackdropBitmap()Landroid/graphics/Bitmap;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    invoke-super {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->onAttachedToWindow()V

    .line 37
    .line 38
    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->c1:Z

    .line 42
    .line 43
    if-nez v0, :cond_1

    .line 44
    .line 45
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getTinyDB()Lw3/k0;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0, p0}, Lw3/k0;->k(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    .line 50
    .line 51
    .line 52
    const/4 v0, 0x1

    .line 53
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->c1:Z

    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->k0()V

    .line 56
    .line 57
    .line 58
    :cond_1
    return-void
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

.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->Y0:Z

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->W0:Lcom/anagh/openliquid/internal/Launcher;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    if-eqz v1, :cond_6

    .line 8
    .line 9
    new-instance p1, LB3/o;

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    invoke-direct {p1, p0, v0}, LB3/o;-><init>(Landroid/view/KeyEvent$Callback;I)V

    .line 13
    .line 14
    .line 15
    invoke-static {v1, p1}, Lcom/anagh/openliquid/internal/appslibrary/y;->f(Landroid/content/Context;Lcom/anagh/openliquid/internal/appslibrary/x;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    if-eqz p1, :cond_6

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_6

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const v2, 0x7f0a0083

    .line 32
    .line 33
    .line 34
    if-ne v0, v2, :cond_5

    .line 35
    .line 36
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->X0:Z

    .line 37
    .line 38
    if-eqz v0, :cond_5

    .line 39
    .line 40
    iget-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->S0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 41
    .line 42
    iget-object v0, p1, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->E1:Lcom/anagh/openliquid/internal/appslibrary/h;

    .line 43
    .line 44
    if-nez v0, :cond_1

    .line 45
    .line 46
    new-instance v0, Lcom/anagh/openliquid/internal/appslibrary/h;

    .line 47
    .line 48
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-direct {v0, v1}, Lcom/anagh/openliquid/internal/appslibrary/h;-><init>(Landroid/content/Context;)V

    .line 53
    .line 54
    .line 55
    iput-object v0, p1, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->E1:Lcom/anagh/openliquid/internal/appslibrary/h;

    .line 56
    .line 57
    :cond_1
    iget-object v0, p1, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->F1:Ljava/util/ArrayList;

    .line 58
    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    iget-object v1, p1, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->E1:Lcom/anagh/openliquid/internal/appslibrary/h;

    .line 62
    .line 63
    iget-object v2, p1, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->G1:Ljava/lang/String;

    .line 64
    .line 65
    if-eqz v2, :cond_2

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    const-string v2, ""

    .line 69
    .line 70
    :goto_0
    invoke-virtual {v1, v2, v0}, Lcom/anagh/openliquid/internal/appslibrary/h;->d(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 71
    .line 72
    .line 73
    :cond_3
    iget-object v0, p1, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->E1:Lcom/anagh/openliquid/internal/appslibrary/h;

    .line 74
    .line 75
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    if-nez v0, :cond_4

    .line 80
    .line 81
    iget-object p1, p1, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->E1:Lcom/anagh/openliquid/internal/appslibrary/h;

    .line 82
    .line 83
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/appslibrary/h;->b()V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_4
    iget-object v0, p1, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->E1:Lcom/anagh/openliquid/internal/appslibrary/h;

    .line 88
    .line 89
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    iget-object p1, p1, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->E1:Lcom/anagh/openliquid/internal/appslibrary/h;

    .line 93
    .line 94
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_5
    invoke-virtual {v1, p1}, Lcom/anagh/openliquid/internal/Launcher;->startAppShortcutOrInfoActivity(Landroid/view/View;)V

    .line 103
    .line 104
    .line 105
    :cond_6
    return-void
    .line 106
    .line 107
    .line 108
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->W0:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->c1:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getTinyDB()Lw3/k0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0, p0}, Lw3/k0;->l(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->c1:Z

    .line 18
    .line 19
    :cond_0
    invoke-super {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->onDetachedFromWindow()V

    .line 20
    .line 21
    .line 22
    return-void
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

.method public final onLayout(ZIIII)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    div-int/lit8 p3, p2, 0x2

    .line 6
    .line 7
    iget-object p4, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->W0:Lcom/anagh/openliquid/internal/Launcher;

    .line 8
    .line 9
    if-eqz p4, :cond_0

    .line 10
    .line 11
    invoke-virtual {p4}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 12
    .line 13
    .line 14
    move-result-object p4

    .line 15
    iget p4, p4, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 16
    .line 17
    div-int/lit8 p4, p4, 0x3

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/16 p4, 0x8

    .line 21
    .line 22
    :goto_0
    iget-object p5, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->U0:Landroid/graphics/RectF;

    .line 23
    .line 24
    int-to-float v0, p2

    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-virtual {p5, v1, v1, v0, v0}, Landroid/graphics/RectF;->set(FFFF)V

    .line 27
    .line 28
    .line 29
    iget-object p5, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->P0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    if-eqz p5, :cond_1

    .line 33
    .line 34
    invoke-virtual {p5, v0, v0, p3, p3}, Landroid/view/View;->layout(IIII)V

    .line 35
    .line 36
    .line 37
    :cond_1
    iget-object p5, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->Q0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 38
    .line 39
    if-eqz p5, :cond_2

    .line 40
    .line 41
    invoke-virtual {p5, p3, v0, p2, p3}, Landroid/view/View;->layout(IIII)V

    .line 42
    .line 43
    .line 44
    :cond_2
    iget-object p5, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->R0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 45
    .line 46
    if-eqz p5, :cond_3

    .line 47
    .line 48
    invoke-virtual {p5, v0, p3, p3, p2}, Landroid/view/View;->layout(IIII)V

    .line 49
    .line 50
    .line 51
    :cond_3
    iget-object p5, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->S0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 52
    .line 53
    if-eqz p5, :cond_4

    .line 54
    .line 55
    invoke-virtual {p5, p3, p3, p2, p2}, Landroid/view/View;->layout(IIII)V

    .line 56
    .line 57
    .line 58
    :cond_4
    iget-object p3, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->T0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 59
    .line 60
    if-eqz p3, :cond_5

    .line 61
    .line 62
    invoke-virtual {p3}, Landroid/view/View;->getVisibility()I

    .line 63
    .line 64
    .line 65
    move-result p3

    .line 66
    if-nez p3, :cond_5

    .line 67
    .line 68
    add-int/2addr p4, p2

    .line 69
    iget-object p3, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->T0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 70
    .line 71
    invoke-virtual {p3}, Landroid/view/View;->getMeasuredHeight()I

    .line 72
    .line 73
    .line 74
    move-result p5

    .line 75
    add-int/2addr p5, p4

    .line 76
    invoke-virtual {p3, v0, p4, p2, p5}, Landroid/view/View;->layout(IIII)V

    .line 77
    .line 78
    .line 79
    :cond_5
    if-eqz p1, :cond_6

    .line 80
    .line 81
    sget-boolean p1, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 82
    .line 83
    if-eqz p1, :cond_6

    .line 84
    .line 85
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 86
    .line 87
    .line 88
    :cond_6
    return-void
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
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
.end method

.method public final onMeasure(II)V
    .locals 5

    .line 1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object p2, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->W0:Lcom/anagh/openliquid/internal/Launcher;

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    iget p2, p2, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 14
    .line 15
    div-int/lit8 p2, p2, 0x3

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/16 p2, 0x8

    .line 19
    .line 20
    :goto_0
    const/4 v0, 0x0

    .line 21
    const/high16 v1, 0x40000000    # 2.0f

    .line 22
    .line 23
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->T0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    invoke-static {p1, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    invoke-static {v0, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    invoke-virtual {v2, v3, v4}, Landroid/view/View;->measure(II)V

    .line 36
    .line 37
    .line 38
    :cond_1
    if-eqz v2, :cond_2

    .line 39
    .line 40
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-nez v3, :cond_2

    .line 45
    .line 46
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredHeight()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    add-int/2addr v0, p2

    .line 51
    :cond_2
    div-int/lit8 p2, p1, 0x2

    .line 52
    .line 53
    invoke-static {p2, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    invoke-static {p2, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->P0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 62
    .line 63
    if-eqz v1, :cond_3

    .line 64
    .line 65
    invoke-virtual {v1, v2, p2}, Landroid/view/View;->measure(II)V

    .line 66
    .line 67
    .line 68
    :cond_3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->Q0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 69
    .line 70
    if-eqz v1, :cond_4

    .line 71
    .line 72
    invoke-virtual {v1, v2, p2}, Landroid/view/View;->measure(II)V

    .line 73
    .line 74
    .line 75
    :cond_4
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->R0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 76
    .line 77
    if-eqz v1, :cond_5

    .line 78
    .line 79
    invoke-virtual {v1, v2, p2}, Landroid/view/View;->measure(II)V

    .line 80
    .line 81
    .line 82
    :cond_5
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->S0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 83
    .line 84
    if-eqz v1, :cond_6

    .line 85
    .line 86
    invoke-virtual {v1, v2, p2}, Landroid/view/View;->measure(II)V

    .line 87
    .line 88
    .line 89
    :cond_6
    add-int/2addr v0, p1

    .line 90
    invoke-virtual {p0, p1, v0}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 91
    .line 92
    .line 93
    return-void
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
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
.end method

.method public final onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    const-string p1, "dark_mode"

    .line 4
    .line 5
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->k0()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
    .line 18
    .line 19
    .line 20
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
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
.end method

.method public setApps(Ljava/util/ArrayList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/anagh/openliquid/internal/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->i0(Ljava/util/ArrayList;Z)V

    .line 3
    .line 4
    .line 5
    return-void
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setTitle(Ljava/lang/String;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->V0:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->T0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    return-void
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
