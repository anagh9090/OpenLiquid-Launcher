.class public Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;
.super LD3/d;
.source "SourceFile"


# static fields
.field public static final synthetic p1:I


# instance fields
.field public final b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

.field public c1:Z

.field public d1:I

.field public final e1:I

.field public f1:Z

.field public g1:Z

.field public h1:Z

.field public i1:Landroid/view/View$OnClickListener;

.field public final j1:[I

.field public k1:Z

.field public l1:I

.field public m1:I

.field public n1:I

.field public o1:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 3

    .line 3
    invoke-direct {p0, p1, p2, p3}, LD3/d;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p3, 0x0

    .line 4
    iput-boolean p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->c1:Z

    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->d1:I

    .line 6
    iput p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->e1:I

    .line 7
    iput-boolean p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->f1:Z

    .line 8
    iput-boolean p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->g1:Z

    .line 9
    iput-boolean p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->h1:Z

    const/4 v1, 0x2

    .line 10
    new-array v1, v1, [I

    iput-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->j1:[I

    .line 11
    iput-boolean p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->k1:Z

    .line 12
    iput v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->l1:I

    .line 13
    iput v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->m1:I

    .line 14
    iput v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->n1:I

    .line 15
    iput v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->o1:I

    .line 16
    :try_start_0
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    const/4 v1, 0x1

    const v2, 0x7f0d006c

    invoke-virtual {v0, v2, p0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 17
    invoke-virtual {p0}, LD3/d;->getDefaultWidgetPadding()I

    move-result v0

    iput v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->e1:I

    if-eqz p2, :cond_0

    .line 18
    sget-object v0, Lcom/anagh/openliquid/g;->k:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 19
    invoke-virtual {p1, p3, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->f1:Z

    .line 20
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_4

    :cond_0
    :goto_0
    const p1, 0x7f0a0188

    .line 21
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    if-eqz p1, :cond_4

    .line 22
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->c1:Z

    if-nez p1, :cond_3

    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_2

    .line 23
    :cond_1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    invoke-virtual {p0}, LD3/d;->o0()Z

    move-result p2

    if-eqz p2, :cond_2

    sget-object p2, LD3/x;->l:LD3/x;

    goto :goto_1

    :cond_2
    sget-object p2, LD3/x;->k:LD3/x;

    :goto_1
    invoke-virtual {p1, p2}, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->setThemeColor(LD3/x;)V

    goto :goto_3

    .line 24
    :cond_3
    :goto_2
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    sget-object p2, LD3/x;->l:LD3/x;

    invoke-virtual {p1, p2}, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->setThemeColor(LD3/x;)V

    .line 25
    :cond_4
    :goto_3
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->N0()V

    .line 26
    new-instance p1, Lcom/anagh/openliquid/internal/leftpage/widgets/E;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, Lcom/anagh/openliquid/internal/leftpage/widgets/E;-><init>(Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;I)V

    .line 27
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 28
    iget-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    if-eqz p2, :cond_5

    .line 29
    invoke-virtual {p2, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    .line 30
    :goto_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_5
    return-void
.end method


# virtual methods
.method public final C0()V
    .locals 5

    .line 1
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_5

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->g1:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto/16 :goto_1

    .line 12
    .line 13
    :cond_0
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 14
    .line 15
    if-eqz v0, :cond_3

    .line 16
    .line 17
    invoke-static {}, Lw3/M;->u()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v1, 0x3

    .line 22
    if-ne v0, v1, :cond_3

    .line 23
    .line 24
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 25
    .line 26
    if-eqz v0, :cond_3

    .line 27
    .line 28
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->c1:Z

    .line 29
    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->getCustomColor()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->getWidgetId()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    const/4 v1, 0x0

    .line 43
    if-lez v0, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-static {v2}, Le5/b;->x(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    new-instance v3, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    const-string v4, "digital_clock_color_theme_"

    .line 60
    .line 61
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-interface {v2, v0, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 76
    .line 77
    .line 78
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 79
    .line 80
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->getCityCode()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    iget-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 85
    .line 86
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->getTimeZoneId()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    invoke-virtual {v0, v1, v2, v3}, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->d(ILjava/lang/String;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    const/4 v0, 0x1

    .line 94
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->setLiquidGlassEnabled(Z)V

    .line 95
    .line 96
    .line 97
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 98
    .line 99
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_3
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->c1:Z

    .line 104
    .line 105
    sget-boolean v1, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 106
    .line 107
    if-eq v0, v1, :cond_4

    .line 108
    .line 109
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 110
    .line 111
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->setLiquidGlassEnabled(Z)V

    .line 112
    .line 113
    .line 114
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 115
    .line 116
    if-eqz v0, :cond_4

    .line 117
    .line 118
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 119
    .line 120
    .line 121
    :cond_4
    :goto_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->L()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-eqz v0, :cond_5

    .line 129
    .line 130
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 131
    .line 132
    .line 133
    :cond_5
    :goto_1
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
.end method

.method public final E0(F)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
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

.method public final I0()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->c1:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getBackdropManager()Lm3/e;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Lw3/j0;->l(Landroid/content/Context;)Lcom/anagh/openliquid/internal/Launcher;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    :goto_0
    return-void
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

.method public final J0(Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 4
    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->getClockView()Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto/16 :goto_1

    .line 14
    .line 15
    :cond_0
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->getWidgetId()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iput v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->d1:I

    .line 20
    .line 21
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->getClockView()Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    const-string v2, "other"

    .line 31
    .line 32
    invoke-static {v1, v2}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object v2, v1, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->l:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->setCityCode(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-object v2, v1, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->m:Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->setTimeZoneId(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object v2, v1, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->n:LD3/x;

    .line 46
    .line 47
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->setThemeColor(LD3/x;)V

    .line 48
    .line 49
    .line 50
    iget-boolean v2, v1, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->o:Z

    .line 51
    .line 52
    if-eqz v2, :cond_1

    .line 53
    .line 54
    iget v2, v1, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->p:I

    .line 55
    .line 56
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->setCustomColor(I)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    const/4 v2, 0x0

    .line 61
    iput-boolean v2, v0, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->o:Z

    .line 62
    .line 63
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->setCustomColor(I)V

    .line 64
    .line 65
    .line 66
    const/4 v2, 0x0

    .line 67
    iput-object v2, v0, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->T:LD3/x;

    .line 68
    .line 69
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Landroid/view/View;->invalidateOutline()V

    .line 73
    .line 74
    .line 75
    :goto_0
    iget v1, v1, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->k:F

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->setCornerRadius(F)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 81
    .line 82
    .line 83
    iget-boolean v0, p1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G0:Z

    .line 84
    .line 85
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->setLiquidGlassEnabled(Z)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->getClockView()Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    instance-of v0, p1, Landroid/widget/FrameLayout$LayoutParams;

    .line 97
    .line 98
    if-eqz v0, :cond_3

    .line 99
    .line 100
    check-cast p1, Landroid/widget/FrameLayout$LayoutParams;

    .line 101
    .line 102
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 103
    .line 104
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    instance-of v1, v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 109
    .line 110
    if-eqz v1, :cond_3

    .line 111
    .line 112
    check-cast v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 113
    .line 114
    iget v1, v0, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 115
    .line 116
    iget v2, p1, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 117
    .line 118
    if-ne v1, v2, :cond_2

    .line 119
    .line 120
    iget v1, v0, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 121
    .line 122
    iget v3, p1, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 123
    .line 124
    if-ne v1, v3, :cond_2

    .line 125
    .line 126
    iget v1, v0, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 127
    .line 128
    iget v3, p1, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 129
    .line 130
    if-ne v1, v3, :cond_2

    .line 131
    .line 132
    iget v1, v0, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 133
    .line 134
    iget v3, p1, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 135
    .line 136
    if-eq v1, v3, :cond_3

    .line 137
    .line 138
    :cond_2
    iput v2, v0, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 139
    .line 140
    iget v1, p1, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 141
    .line 142
    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 143
    .line 144
    iget v1, p1, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 145
    .line 146
    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 147
    .line 148
    iget v1, p1, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 149
    .line 150
    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 151
    .line 152
    invoke-virtual {p1}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginStart()I

    .line 153
    .line 154
    .line 155
    move-result v1

    .line 156
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p1}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginEnd()I

    .line 160
    .line 161
    .line 162
    move-result p1

    .line 163
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    .line 164
    .line 165
    .line 166
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 167
    .line 168
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 169
    .line 170
    .line 171
    :cond_3
    const/4 p1, 0x1

    .line 172
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->h1:Z

    .line 173
    .line 174
    :cond_4
    :goto_1
    return-void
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

.method public final K0()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->g1:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_2

    .line 6
    :cond_0
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->i1:Landroid/view/View$OnClickListener;

    .line 13
    .line 14
    if-eqz v0, :cond_4

    .line 15
    .line 16
    invoke-interface {v0, p0}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Lw3/j0;->l(Landroid/content/Context;)Lcom/anagh/openliquid/internal/Launcher;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_4

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->isShaking()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_4

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->getWidgetId()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    :goto_0
    if-eqz v2, :cond_3

    .line 45
    .line 46
    instance-of v3, v2, Lcom/anagh/openliquid/internal/a2;

    .line 47
    .line 48
    if-eqz v3, :cond_2

    .line 49
    .line 50
    check-cast v2, Lcom/anagh/openliquid/internal/a2;

    .line 51
    .line 52
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/a2;->getAppWidgetId()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    goto :goto_1

    .line 57
    :cond_2
    invoke-interface {v2}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    goto :goto_0

    .line 62
    :cond_3
    move-object v2, p0

    .line 63
    :goto_1
    invoke-virtual {v0, v2, v1}, Lcom/anagh/openliquid/internal/Launcher;->showWidgetConfigOverlay(Landroid/view/View;I)V

    .line 64
    .line 65
    .line 66
    :cond_4
    :goto_2
    return-void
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

.method public final L0(I)V
    .locals 10

    .line 1
    const-string v0, "digital_clock_color_theme_"

    .line 2
    .line 3
    const-string v1, "digital_clock_timezone_id_"

    .line 4
    .line 5
    const-string v2, "digital_clock_city_code_"

    .line 6
    .line 7
    iget-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 8
    .line 9
    if-nez v3, :cond_0

    .line 10
    .line 11
    goto/16 :goto_3

    .line 12
    .line 13
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    if-nez v4, :cond_1

    .line 18
    .line 19
    goto/16 :goto_3

    .line 20
    .line 21
    :cond_1
    const v5, 0x7f12009d

    .line 22
    .line 23
    .line 24
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    const v6, 0x7f060091

    .line 29
    .line 30
    .line 31
    invoke-static {v4, v6}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    if-lez p1, :cond_2

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->getWidgetId()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    :goto_0
    if-lez p1, :cond_3

    .line 43
    .line 44
    iput p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->d1:I

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :catch_0
    move-exception p1

    .line 48
    goto/16 :goto_2

    .line 49
    .line 50
    :cond_3
    :goto_1
    const/4 v7, 0x0

    .line 51
    const/4 v8, 0x1

    .line 52
    if-gtz p1, :cond_4

    .line 53
    .line 54
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 55
    .line 56
    .line 57
    move-result v9

    .line 58
    if-eqz v9, :cond_4

    .line 59
    .line 60
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p1}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p0, v7}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->setLiquidGlassEnabled(Z)V

    .line 69
    .line 70
    .line 71
    sget-object v0, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->p0:LT1/j;

    .line 72
    .line 73
    invoke-static {p1}, LT1/j;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v3, v6, v0, p1}, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->d(ILjava/lang/String;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    iput-boolean v8, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->h1:Z

    .line 81
    .line 82
    return-void

    .line 83
    :cond_4
    if-gtz p1, :cond_5

    .line 84
    .line 85
    iget-boolean v9, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->g1:Z

    .line 86
    .line 87
    if-eqz v9, :cond_5

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :cond_5
    invoke-static {v4}, Le5/b;->x(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    new-instance v9, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    invoke-direct {v9, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v9, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-interface {v4, v2, v5}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    new-instance v9, Ljava/lang/StringBuilder;

    .line 111
    .line 112
    invoke-direct {v9, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v9, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    .line 123
    .line 124
    .line 125
    move-result-object v9

    .line 126
    invoke-virtual {v9}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v9

    .line 130
    invoke-interface {v4, v1, v9}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    new-instance v9, Ljava/lang/StringBuilder;

    .line 135
    .line 136
    invoke-direct {v9, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v9, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-interface {v4, p1, v6}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    invoke-virtual {v5, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    if-eqz v0, :cond_6

    .line 155
    .line 156
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-virtual {v0}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    sget-object v0, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->p0:LT1/j;

    .line 165
    .line 166
    invoke-static {v1}, LT1/j;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    :cond_6
    if-nez p1, :cond_7

    .line 171
    .line 172
    const/4 v7, 0x1

    .line 173
    :cond_7
    invoke-virtual {p0, v7}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->setLiquidGlassEnabled(Z)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v3, p1, v2, v1}, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->d(ILjava/lang/String;Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    iput-boolean v8, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->h1:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 180
    .line 181
    return-void

    .line 182
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    :goto_3
    return-void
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

.method public final M0()V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->g1:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_1

    .line 6
    .line 7
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 8
    .line 9
    if-eqz v0, :cond_5

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-lez v0, :cond_5

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-lez v0, :cond_5

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, Lw3/j0;->l(Landroid/content/Context;)Lcom/anagh/openliquid/internal/Launcher;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const v1, 0x3c23d70a    # 0.01f

    .line 32
    .line 33
    .line 34
    const/high16 v2, 0x3f800000    # 1.0f

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    if-eqz v3, :cond_1

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Landroid/view/View;->getScaleX()F

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    sub-float/2addr v0, v2

    .line 53
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    cmpl-float v0, v0, v1

    .line 58
    .line 59
    if-lez v0, :cond_1

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    :goto_0
    instance-of v3, v0, Landroid/view/View;

    .line 67
    .line 68
    if-eqz v3, :cond_4

    .line 69
    .line 70
    check-cast v0, Landroid/view/View;

    .line 71
    .line 72
    instance-of v3, v0, Lcom/anagh/openliquid/internal/V2;

    .line 73
    .line 74
    if-eqz v3, :cond_2

    .line 75
    .line 76
    move-object v3, v0

    .line 77
    check-cast v3, Lcom/anagh/openliquid/internal/V2;

    .line 78
    .line 79
    iget-boolean v3, v3, Lcom/anagh/openliquid/internal/V2;->w:Z

    .line 80
    .line 81
    if-eqz v3, :cond_2

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getScaleX()F

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    sub-float/2addr v3, v2

    .line 89
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    cmpl-float v3, v3, v1

    .line 94
    .line 95
    if-gtz v3, :cond_5

    .line 96
    .line 97
    invoke-virtual {v0}, Landroid/view/View;->getScaleY()F

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    sub-float/2addr v3, v2

    .line 102
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    cmpl-float v3, v3, v1

    .line 107
    .line 108
    if-lez v3, :cond_3

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_3
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    goto :goto_0

    .line 116
    :cond_4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 117
    .line 118
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->j1:[I

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 121
    .line 122
    .line 123
    const/4 v0, 0x1

    .line 124
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->k1:Z

    .line 125
    .line 126
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 127
    .line 128
    const/4 v3, 0x0

    .line 129
    aget v4, v1, v3

    .line 130
    .line 131
    aget v1, v1, v0

    .line 132
    .line 133
    iget-object v5, v2, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->s:[I

    .line 134
    .line 135
    aput v4, v5, v3

    .line 136
    .line 137
    aput v1, v5, v0

    .line 138
    .line 139
    iput-boolean v0, v2, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->t:Z

    .line 140
    .line 141
    :cond_5
    :goto_1
    return-void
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
.end method

.method public final N0()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->g1:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/view/View;->setElevation(F)V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0}, LD3/d;->getDeleteButton()Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/16 v2, 0x8

    .line 24
    .line 25
    if-eq v1, v2, :cond_2

    .line 26
    .line 27
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 32
    .line 33
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->f1:Z

    .line 34
    .line 35
    const/4 v3, 0x1

    .line 36
    iget v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->e1:I

    .line 37
    .line 38
    invoke-virtual {p0, v0, v2, v3, v4}, LD3/d;->y0(Landroid/view/View;ZZI)V

    .line 39
    .line 40
    .line 41
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->c1:Z

    .line 42
    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 46
    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Landroid/view/View;->setElevation(F)V

    .line 50
    .line 51
    .line 52
    :cond_2
    return-void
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

.method public final S(II)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->getGlassLeft()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    sub-int/2addr p1, v0

    .line 10
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->getGlassTop()F

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    sub-int/2addr p2, v0

    .line 19
    invoke-super {p0, p1, p2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->S(II)V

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

.method public getClockView()Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 2
    .line 3
    return-object v0
    .line 4
    .line 5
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
.end method

.method public getGlassHeight()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0

    .line 18
    :cond_0
    invoke-super {p0}, LD3/d;->getGlassHeight()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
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
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    int-to-float v0, v0

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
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

.method public getGlassTop()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    int-to-float v0, v0

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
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

.method public getGlassWidth()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0

    .line 18
    :cond_0
    invoke-super {p0}, LD3/d;->getGlassWidth()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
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

.method public getSavedScreenLocation()[I
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->k1:Z

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->j1:[I

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    aget v0, v1, v0

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    aget v0, v1, v0

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-object v1

    .line 19
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->M0()V

    .line 20
    .line 21
    .line 22
    return-object v1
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

.method public getWidgetId()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->d1:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    :goto_0
    if-eqz v0, :cond_2

    .line 11
    .line 12
    instance-of v1, v0, Lcom/anagh/openliquid/internal/a2;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    move-object v1, v0

    .line 17
    check-cast v1, Lcom/anagh/openliquid/internal/a2;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/a2;->getAppWidgetId()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-lez v1, :cond_1

    .line 24
    .line 25
    iput v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->d1:I

    .line 26
    .line 27
    return v1

    .line 28
    :cond_1
    invoke-interface {v0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    goto :goto_0

    .line 33
    :cond_2
    iget v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->d1:I

    .line 34
    .line 35
    return v0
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

.method public final j0(Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LD3/d;->o0()Z

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, LD3/d;->T0:Z

    .line 5
    .line 6
    invoke-virtual {p0}, LD3/d;->o0()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eq v0, v1, :cond_3

    .line 11
    .line 12
    invoke-virtual {p0}, LD3/d;->o0()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iput-boolean v0, p0, LD3/d;->T0:Z

    .line 17
    .line 18
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 19
    .line 20
    if-eqz v1, :cond_3

    .line 21
    .line 22
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->c1:Z

    .line 23
    .line 24
    if-nez v1, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    sget-object v0, LD3/x;->l:LD3/x;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    sget-object v0, LD3/x;->k:LD3/x;

    .line 41
    .line 42
    :goto_0
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->setThemeColor(LD3/x;)V

    .line 43
    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    :goto_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 47
    .line 48
    sget-object v1, LD3/x;->l:LD3/x;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->setThemeColor(LD3/x;)V

    .line 51
    .line 52
    .line 53
    :goto_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 54
    .line 55
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 56
    .line 57
    .line 58
    :cond_3
    if-eqz p1, :cond_5

    .line 59
    .line 60
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 61
    .line 62
    if-eqz p1, :cond_4

    .line 63
    .line 64
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 65
    .line 66
    .line 67
    :cond_4
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->c1:Z

    .line 68
    .line 69
    if-eqz p1, :cond_5

    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 72
    .line 73
    .line 74
    :cond_5
    return-void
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

.method public final n0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->d1:I

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->L0(I)V

    .line 4
    .line 5
    .line 6
    return-void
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

.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, LD3/d;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->N0()V

    .line 5
    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->g1:Z

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->getWidgetId()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->h1:Z

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    if-lez v0, :cond_1

    .line 20
    .line 21
    :cond_0
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->L0(I)V

    .line 22
    .line 23
    .line 24
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->I0()V

    .line 25
    .line 26
    .line 27
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->g1:Z

    .line 28
    .line 29
    if-nez v0, :cond_2

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, LD3/d;->F0()V

    .line 35
    .line 36
    .line 37
    new-instance v0, LB3/l;

    .line 38
    .line 39
    const/16 v1, 0xd

    .line 40
    .line 41
    invoke-direct {v0, v1, p0}, LB3/l;-><init>(ILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 45
    .line 46
    .line 47
    :cond_2
    return-void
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
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 3
    .line 4
    .line 5
    invoke-super {p0}, LD3/d;->onDetachedFromWindow()V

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

.method public final onFinishInflate()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/widget/FrameLayout;->onFinishInflate()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->N0()V

    .line 5
    .line 6
    .line 7
    return-void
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
.end method

.method public final onLayout(ZIIII)V
    .locals 2

    .line 1
    invoke-super/range {p0 .. p5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    move p2, p1

    .line 5
    move-object p1, p0

    .line 6
    iget-object p3, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 7
    .line 8
    if-eqz p3, :cond_1

    .line 9
    .line 10
    invoke-virtual {p3}, Landroid/view/View;->getLeft()I

    .line 11
    .line 12
    .line 13
    move-result p3

    .line 14
    iget-object p4, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 15
    .line 16
    invoke-virtual {p4}, Landroid/view/View;->getTop()I

    .line 17
    .line 18
    .line 19
    move-result p4

    .line 20
    iget-object p5, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 21
    .line 22
    invoke-virtual {p5}, Landroid/view/View;->getWidth()I

    .line 23
    .line 24
    .line 25
    move-result p5

    .line 26
    iget-object v0, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    iget v1, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->l1:I

    .line 33
    .line 34
    if-ne p3, v1, :cond_0

    .line 35
    .line 36
    iget v1, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->m1:I

    .line 37
    .line 38
    if-ne p4, v1, :cond_0

    .line 39
    .line 40
    iget v1, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->n1:I

    .line 41
    .line 42
    if-ne p5, v1, :cond_0

    .line 43
    .line 44
    iget v1, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->o1:I

    .line 45
    .line 46
    if-eq v0, v1, :cond_1

    .line 47
    .line 48
    :cond_0
    iput p3, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->l1:I

    .line 49
    .line 50
    iput p4, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->m1:I

    .line 51
    .line 52
    iput p5, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->n1:I

    .line 53
    .line 54
    iput v0, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->o1:I

    .line 55
    .line 56
    const/4 p3, 0x1

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    const/4 p3, 0x0

    .line 59
    :goto_0
    iget-boolean p4, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->g1:Z

    .line 60
    .line 61
    if-nez p4, :cond_3

    .line 62
    .line 63
    if-nez p2, :cond_2

    .line 64
    .line 65
    if-nez p3, :cond_2

    .line 66
    .line 67
    iget-boolean p2, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->k1:Z

    .line 68
    .line 69
    if-nez p2, :cond_3

    .line 70
    .line 71
    :cond_2
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->M0()V

    .line 72
    .line 73
    .line 74
    :cond_3
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    if-eqz p2, :cond_5

    .line 79
    .line 80
    if-eqz p3, :cond_4

    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 87
    .line 88
    .line 89
    :cond_5
    return-void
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
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LD3/d;->t0(II)V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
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

.method public final r0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->g1:Z

    .line 2
    .line 3
    return v0
    .line 4
    .line 5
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
.end method

.method public setLiquidGlassEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->c1:Z

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setGlassEnabled(Z)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->I0()V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->N0()V

    .line 12
    .line 13
    .line 14
    return-void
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

.method public setOnClickListener(Landroid/view/View$OnClickListener;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->i1:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    new-instance p1, Lcom/anagh/openliquid/internal/leftpage/widgets/E;

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-direct {p1, p0, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/E;-><init>(Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;I)V

    .line 7
    .line 8
    .line 9
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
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

.method public setOnHomeWidgetPage(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->f1:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->f1:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->N0()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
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

.method public setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    new-instance v1, Lcom/anagh/openliquid/internal/leftpage/widgets/a;

    .line 11
    .line 12
    const/4 v2, 0x5

    .line 13
    invoke-direct {v1, p0, p1, v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/a;-><init>(LD3/d;Landroid/view/View$OnLongClickListener;I)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v1, 0x0

    .line 18
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    return-void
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

.method public setOverlayCloneMode(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->g1:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->g1:Z

    .line 6
    .line 7
    invoke-super {p0, p1}, LD3/d;->setOverlayCloneMode(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->N0()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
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
