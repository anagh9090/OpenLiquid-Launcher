.class public final Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;
.super Landroid/view/View;
.source "SourceFile"


# static fields
.field public static final Q0:Landroid/graphics/Typeface;

.field public static final R0:Landroid/graphics/Typeface;

.field public static final S0:[Ljava/lang/String;

.field public static final T0:[F

.field public static final U0:[F

.field public static final V0:Landroid/util/LruCache;


# instance fields
.field public final A:Landroid/graphics/Paint;

.field public A0:Z

.field public final B:Landroid/graphics/Paint;

.field public B0:Ljava/lang/String;

.field public final C:Landroid/graphics/Paint;

.field public C0:Ljava/lang/String;

.field public final D:Landroid/graphics/Paint;

.field public D0:F

.field public final E:Landroid/graphics/Paint;

.field public final E0:Landroid/graphics/RenderNode;

.field public final F:Landroid/graphics/Paint;

.field public F0:I

.field public final G:Landroid/graphics/Paint;

.field public G0:I

.field public final H:Landroid/graphics/Paint;

.field public H0:J

.field public final I:Landroid/graphics/Paint;

.field public I0:I

.field public final J:Landroid/graphics/Paint$FontMetrics;

.field public J0:I

.field public final K:Ljava/util/Calendar;

.field public K0:I

.field public L:Ljava/lang/String;

.field public L0:I

.field public M:Ljava/util/TimeZone;

.field public M0:Z

.field public N:Ljava/lang/String;

.field public N0:Ljava/lang/String;

.field public O:J

.field public O0:Ljava/lang/String;

.field public P:I

.field public P0:F

.field public Q:F

.field public R:F

.field public S:F

.field public T:F

.field public U:J

.field public V:Ljava/lang/String;

.field public W:Ljava/lang/String;

.field public a0:Ljava/lang/String;

.field public b0:Landroid/graphics/Path;

.field public c0:F

.field public d0:F

.field public e0:F

.field public f0:Z

.field public g0:LD3/b;

.field public h0:I

.field public i0:I

.field public j0:I

.field public k:F

.field public k0:I

.field public l:Ljava/lang/String;

.field public l0:I

.field public m:Ljava/lang/String;

.field public m0:F

.field public n:LD3/b;

.field public n0:Ljava/lang/Boolean;

.field public o:Z

.field public o0:F

.field public p:I

.field public p0:F

.field public q:Ljava/lang/String;

.field public q0:F

.field public r:Ljava/lang/String;

.field public r0:F

.field public final s:[I

.field public final s0:Landroid/graphics/RenderNode;

.field public t:Z

.field public t0:I

.field public final u:Landroid/graphics/Paint;

.field public u0:I

.field public final v:Landroid/graphics/Paint;

.field public v0:J

.field public w:F

.field public w0:I

.field public x:F

.field public x0:I

.field public y:F

.field public y0:I

.field public z:I

.field public z0:I


# direct methods
.method static constructor <clinit>()V
    .locals 15

    .line 1
    const-string v0, "sans-serif"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const-string v2, "create(...)"

    .line 9
    .line 10
    invoke-static {v1, v2}, LI4/d;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->Q0:Landroid/graphics/Typeface;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static {v0, v1}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0, v2}, LI4/d;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->R0:Landroid/graphics/Typeface;

    .line 24
    .line 25
    const-string v11, "8"

    .line 26
    .line 27
    const-string v12, "9"

    .line 28
    .line 29
    const-string v3, "12"

    .line 30
    .line 31
    const-string v4, "1"

    .line 32
    .line 33
    const-string v5, "2"

    .line 34
    .line 35
    const-string v6, "3"

    .line 36
    .line 37
    const-string v7, "4"

    .line 38
    .line 39
    const-string v8, "5"

    .line 40
    .line 41
    const-string v9, "6"

    .line 42
    .line 43
    const-string v10, "7"

    .line 44
    .line 45
    const-string v13, "10"

    .line 46
    .line 47
    const-string v14, "11"

    .line 48
    .line 49
    filled-new-array/range {v3 .. v14}, [Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sput-object v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->S0:[Ljava/lang/String;

    .line 54
    .line 55
    const/16 v0, 0x3c

    .line 56
    .line 57
    new-array v2, v0, [F

    .line 58
    .line 59
    const/4 v3, 0x0

    .line 60
    :goto_0
    const v4, 0x3c8efa35

    .line 61
    .line 62
    .line 63
    const/high16 v5, 0x40c00000    # 6.0f

    .line 64
    .line 65
    if-ge v3, v0, :cond_0

    .line 66
    .line 67
    int-to-float v6, v3

    .line 68
    mul-float v6, v6, v5

    .line 69
    .line 70
    mul-float v6, v6, v4

    .line 71
    .line 72
    float-to-double v4, v6

    .line 73
    invoke-static {v4, v5}, Ljava/lang/Math;->sin(D)D

    .line 74
    .line 75
    .line 76
    move-result-wide v4

    .line 77
    double-to-float v4, v4

    .line 78
    aput v4, v2, v3

    .line 79
    .line 80
    add-int/lit8 v3, v3, 0x1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_0
    sput-object v2, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->T0:[F

    .line 84
    .line 85
    new-array v2, v0, [F

    .line 86
    .line 87
    :goto_1
    if-ge v1, v0, :cond_1

    .line 88
    .line 89
    int-to-float v3, v1

    .line 90
    mul-float v3, v3, v5

    .line 91
    .line 92
    mul-float v3, v3, v4

    .line 93
    .line 94
    float-to-double v6, v3

    .line 95
    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    .line 96
    .line 97
    .line 98
    move-result-wide v6

    .line 99
    double-to-float v3, v6

    .line 100
    aput v3, v2, v1

    .line 101
    .line 102
    add-int/lit8 v1, v1, 0x1

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_1
    sput-object v2, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->U0:[F

    .line 106
    .line 107
    new-instance v0, Landroid/util/LruCache;

    .line 108
    .line 109
    const/16 v1, 0x8

    .line 110
    .line 111
    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    .line 112
    .line 113
    .line 114
    sput-object v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->V0:Landroid/util/LruCache;

    .line 115
    .line 116
    return-void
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
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    const-string v1, "context"

    .line 3
    .line 4
    invoke-static {p1, v1}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {p0, p1, p2, v1}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 9
    .line 10
    .line 11
    const/high16 p1, -0x40800000    # -1.0f

    .line 12
    .line 13
    iput p1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->k:F

    .line 14
    .line 15
    new-instance p2, LB2/c;

    .line 16
    .line 17
    invoke-direct {p2, v0, p0}, LB2/c;-><init>(ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p2}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v1}, Landroid/view/View;->setClipToOutline(Z)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->setCornerRadius(F)V

    .line 27
    .line 28
    .line 29
    const-string p2, "LOCAL"

    .line 30
    .line 31
    iput-object p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->l:Ljava/lang/String;

    .line 32
    .line 33
    iput-object p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->m:Ljava/lang/String;

    .line 34
    .line 35
    sget-object v1, LD3/b;->l:LD3/b;

    .line 36
    .line 37
    iput-object v1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->n:LD3/b;

    .line 38
    .line 39
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    const-string v2, "getID(...)"

    .line 48
    .line 49
    invoke-static {v1, v2}, LI4/d;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    sget-object v2, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->p0:LT1/j;

    .line 53
    .line 54
    invoke-static {p2, v1}, LT1/j;->q(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    iput-object p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->q:Ljava/lang/String;

    .line 59
    .line 60
    const/4 p2, 0x2

    .line 61
    new-array p2, p2, [I

    .line 62
    .line 63
    iput-object p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->s:[I

    .line 64
    .line 65
    new-instance p2, Landroid/graphics/Paint;

    .line 66
    .line 67
    invoke-direct {p2, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 68
    .line 69
    .line 70
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 71
    .line 72
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 73
    .line 74
    .line 75
    iput-object p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->u:Landroid/graphics/Paint;

    .line 76
    .line 77
    new-instance p2, Landroid/graphics/Paint;

    .line 78
    .line 79
    invoke-direct {p2, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 83
    .line 84
    .line 85
    iput-object p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->v:Landroid/graphics/Paint;

    .line 86
    .line 87
    iput p1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->w:F

    .line 88
    .line 89
    iput p1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->x:F

    .line 90
    .line 91
    iput p1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->y:F

    .line 92
    .line 93
    new-instance p2, Landroid/graphics/Paint;

    .line 94
    .line 95
    invoke-direct {p2, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 96
    .line 97
    .line 98
    sget-object v2, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 99
    .line 100
    invoke-virtual {p2, v2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 101
    .line 102
    .line 103
    sget-object v3, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->R0:Landroid/graphics/Typeface;

    .line 104
    .line 105
    invoke-virtual {p2, v3}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 106
    .line 107
    .line 108
    iput-object p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->A:Landroid/graphics/Paint;

    .line 109
    .line 110
    new-instance p2, Landroid/graphics/Paint;

    .line 111
    .line 112
    invoke-direct {p2, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p2, v2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 116
    .line 117
    .line 118
    sget-object v4, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->Q0:Landroid/graphics/Typeface;

    .line 119
    .line 120
    invoke-virtual {p2, v4}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 121
    .line 122
    .line 123
    iput-object p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->B:Landroid/graphics/Paint;

    .line 124
    .line 125
    new-instance p2, Landroid/graphics/Paint;

    .line 126
    .line 127
    invoke-direct {p2, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p2, v2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p2, v3}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 134
    .line 135
    .line 136
    iput-object p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->C:Landroid/graphics/Paint;

    .line 137
    .line 138
    new-instance p2, Landroid/graphics/Paint;

    .line 139
    .line 140
    invoke-direct {p2, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 141
    .line 142
    .line 143
    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 144
    .line 145
    invoke-virtual {p2, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 146
    .line 147
    .line 148
    sget-object v3, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 149
    .line 150
    invoke-virtual {p2, v3}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 151
    .line 152
    .line 153
    iput-object p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->D:Landroid/graphics/Paint;

    .line 154
    .line 155
    new-instance p2, Landroid/graphics/Paint;

    .line 156
    .line 157
    invoke-direct {p2, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p2, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p2, v3}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 164
    .line 165
    .line 166
    iput-object p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->E:Landroid/graphics/Paint;

    .line 167
    .line 168
    new-instance p2, Landroid/graphics/Paint;

    .line 169
    .line 170
    invoke-direct {p2, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p2, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p2, v3}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 177
    .line 178
    .line 179
    const/high16 v3, -0x10000

    .line 180
    .line 181
    invoke-virtual {p2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 182
    .line 183
    .line 184
    iput-object p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->F:Landroid/graphics/Paint;

    .line 185
    .line 186
    new-instance p2, Landroid/graphics/Paint;

    .line 187
    .line 188
    invoke-direct {p2, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {p2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 195
    .line 196
    .line 197
    iput-object p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->G:Landroid/graphics/Paint;

    .line 198
    .line 199
    new-instance p2, Landroid/graphics/Paint;

    .line 200
    .line 201
    invoke-direct {p2, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {p2, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 205
    .line 206
    .line 207
    iput-object p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->H:Landroid/graphics/Paint;

    .line 208
    .line 209
    new-instance p2, Landroid/graphics/Paint;

    .line 210
    .line 211
    invoke-direct {p2, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 215
    .line 216
    .line 217
    iput-object p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->I:Landroid/graphics/Paint;

    .line 218
    .line 219
    new-instance p2, Landroid/graphics/Paint$FontMetrics;

    .line 220
    .line 221
    invoke-direct {p2}, Landroid/graphics/Paint$FontMetrics;-><init>()V

    .line 222
    .line 223
    .line 224
    iput-object p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->J:Landroid/graphics/Paint$FontMetrics;

    .line 225
    .line 226
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 227
    .line 228
    .line 229
    move-result-object p2

    .line 230
    iput-object p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->K:Ljava/util/Calendar;

    .line 231
    .line 232
    const-wide/16 v0, -0x1

    .line 233
    .line 234
    iput-wide v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->O:J

    .line 235
    .line 236
    const/high16 p2, 0x3f800000    # 1.0f

    .line 237
    .line 238
    iput p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->R:F

    .line 239
    .line 240
    iput p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->T:F

    .line 241
    .line 242
    iput-wide v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->U:J

    .line 243
    .line 244
    const-string p2, "0"

    .line 245
    .line 246
    iput-object p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->a0:Ljava/lang/String;

    .line 247
    .line 248
    new-instance p2, Landroid/graphics/Path;

    .line 249
    .line 250
    invoke-direct {p2}, Landroid/graphics/Path;-><init>()V

    .line 251
    .line 252
    .line 253
    iput-object p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->b0:Landroid/graphics/Path;

    .line 254
    .line 255
    iput p1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->c0:F

    .line 256
    .line 257
    iput p1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->d0:F

    .line 258
    .line 259
    iput p1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->e0:F

    .line 260
    .line 261
    const/4 p2, -0x1

    .line 262
    iput p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->h0:I

    .line 263
    .line 264
    iput p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->i0:I

    .line 265
    .line 266
    const/16 v2, 0x32

    .line 267
    .line 268
    const/16 v3, 0x34

    .line 269
    .line 270
    invoke-static {v2, v2, v3}, Landroid/graphics/Color;->rgb(III)I

    .line 271
    .line 272
    .line 273
    move-result v2

    .line 274
    iput v2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->j0:I

    .line 275
    .line 276
    const/high16 v2, -0x1000000

    .line 277
    .line 278
    iput v2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->k0:I

    .line 279
    .line 280
    const v2, -0x777778

    .line 281
    .line 282
    .line 283
    iput v2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->l0:I

    .line 284
    .line 285
    iput p1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->m0:F

    .line 286
    .line 287
    iput p1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->o0:F

    .line 288
    .line 289
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 290
    .line 291
    const/4 v3, 0x0

    .line 292
    const/16 v4, 0x1d

    .line 293
    .line 294
    if-lt v2, v4, :cond_0

    .line 295
    .line 296
    invoke-static {}, LB/a;->c()Landroid/graphics/RenderNode;

    .line 297
    .line 298
    .line 299
    move-result-object v5

    .line 300
    goto :goto_0

    .line 301
    :cond_0
    move-object v5, v3

    .line 302
    :goto_0
    iput-object v5, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->s0:Landroid/graphics/RenderNode;

    .line 303
    .line 304
    iput p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->t0:I

    .line 305
    .line 306
    iput p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->u0:I

    .line 307
    .line 308
    iput-wide v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->v0:J

    .line 309
    .line 310
    const-string v5, ""

    .line 311
    .line 312
    iput-object v5, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->B0:Ljava/lang/String;

    .line 313
    .line 314
    iput-object v5, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->C0:Ljava/lang/String;

    .line 315
    .line 316
    iput p1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->D0:F

    .line 317
    .line 318
    if-lt v2, v4, :cond_1

    .line 319
    .line 320
    invoke-static {}, LB/a;->w()Landroid/graphics/RenderNode;

    .line 321
    .line 322
    .line 323
    move-result-object v3

    .line 324
    :cond_1
    iput-object v3, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->E0:Landroid/graphics/RenderNode;

    .line 325
    .line 326
    iput p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->F0:I

    .line 327
    .line 328
    iput p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->G0:I

    .line 329
    .line 330
    iput-wide v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->H0:J

    .line 331
    .line 332
    iput-object v5, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->N0:Ljava/lang/String;

    .line 333
    .line 334
    iput-object v5, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->O0:Ljava/lang/String;

    .line 335
    .line 336
    iput p1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->P0:F

    .line 337
    .line 338
    return-void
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
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
.end method


# virtual methods
.method public final a(FF)V
    .locals 40

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    cmpg-float v4, v1, v3

    .line 9
    .line 10
    if-lez v4, :cond_a

    .line 11
    .line 12
    cmpg-float v4, v2, v3

    .line 13
    .line 14
    if-gtz v4, :cond_0

    .line 15
    .line 16
    goto/16 :goto_4

    .line 17
    .line 18
    :cond_0
    iget v4, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->k:F

    .line 19
    .line 20
    cmpl-float v5, v4, v3

    .line 21
    .line 22
    if-lez v5, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    invoke-static {v4}, Lcom/anagh/openliquid/internal/b0;->h(Landroid/content/Context;)F

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    :goto_0
    iget-boolean v5, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->f0:Z

    .line 34
    .line 35
    if-eqz v5, :cond_2

    .line 36
    .line 37
    iget v5, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->c0:F

    .line 38
    .line 39
    cmpg-float v5, v5, v1

    .line 40
    .line 41
    if-nez v5, :cond_2

    .line 42
    .line 43
    iget v5, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->d0:F

    .line 44
    .line 45
    cmpg-float v5, v5, v2

    .line 46
    .line 47
    if-nez v5, :cond_2

    .line 48
    .line 49
    iget v5, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->e0:F

    .line 50
    .line 51
    cmpg-float v5, v5, v4

    .line 52
    .line 53
    if-nez v5, :cond_2

    .line 54
    .line 55
    return-void

    .line 56
    :cond_2
    new-instance v5, LD3/a;

    .line 57
    .line 58
    const/high16 v6, 0x41200000    # 10.0f

    .line 59
    .line 60
    mul-float v7, v1, v6

    .line 61
    .line 62
    float-to-int v7, v7

    .line 63
    mul-float v8, v2, v6

    .line 64
    .line 65
    float-to-int v8, v8

    .line 66
    mul-float v6, v6, v4

    .line 67
    .line 68
    float-to-int v6, v6

    .line 69
    invoke-direct {v5, v7, v8, v6}, LD3/a;-><init>(III)V

    .line 70
    .line 71
    .line 72
    sget-object v6, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->V0:Landroid/util/LruCache;

    .line 73
    .line 74
    invoke-virtual {v6, v5}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v7

    .line 78
    check-cast v7, Landroid/graphics/Path;

    .line 79
    .line 80
    const/4 v8, 0x1

    .line 81
    if-eqz v7, :cond_3

    .line 82
    .line 83
    iput-object v7, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->b0:Landroid/graphics/Path;

    .line 84
    .line 85
    iput v1, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->c0:F

    .line 86
    .line 87
    iput v2, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->d0:F

    .line 88
    .line 89
    iput v4, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->e0:F

    .line 90
    .line 91
    iput-boolean v8, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->f0:Z

    .line 92
    .line 93
    return-void

    .line 94
    :cond_3
    new-instance v9, Landroid/graphics/Path;

    .line 95
    .line 96
    invoke-direct {v9}, Landroid/graphics/Path;-><init>()V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v9}, Landroid/graphics/Path;->reset()V

    .line 100
    .line 101
    .line 102
    const/4 v7, 0x0

    .line 103
    sub-float v10, v1, v7

    .line 104
    .line 105
    const/4 v13, 0x0

    .line 106
    sub-float v11, v2, v13

    .line 107
    .line 108
    cmpg-float v12, v10, v3

    .line 109
    .line 110
    if-lez v12, :cond_9

    .line 111
    .line 112
    cmpg-float v12, v11, v3

    .line 113
    .line 114
    if-gtz v12, :cond_4

    .line 115
    .line 116
    goto/16 :goto_3

    .line 117
    .line 118
    :cond_4
    cmpg-float v12, v4, v3

    .line 119
    .line 120
    if-gez v12, :cond_5

    .line 121
    .line 122
    const/4 v12, 0x0

    .line 123
    goto :goto_1

    .line 124
    :cond_5
    move v12, v4

    .line 125
    :goto_1
    const/high16 v14, 0x3f000000    # 0.5f

    .line 126
    .line 127
    mul-float v15, v10, v14

    .line 128
    .line 129
    const/16 v16, 0x0

    .line 130
    .line 131
    mul-float v3, v11, v14

    .line 132
    .line 133
    invoke-static {v15, v3}, Ljava/lang/Math;->min(FF)F

    .line 134
    .line 135
    .line 136
    move-result v17

    .line 137
    cmpg-float v16, v17, v16

    .line 138
    .line 139
    if-gtz v16, :cond_6

    .line 140
    .line 141
    goto/16 :goto_3

    .line 142
    .line 143
    :cond_6
    div-float v16, v12, v17

    .line 144
    .line 145
    const/16 v17, 0x0

    .line 146
    .line 147
    const/high16 v7, 0x3f800000    # 1.0f

    .line 148
    .line 149
    cmpl-float v18, v16, v14

    .line 150
    .line 151
    if-lez v18, :cond_7

    .line 152
    .line 153
    sub-float v14, v16, v14

    .line 154
    .line 155
    const v18, 0x3ecccccd    # 0.4f

    .line 156
    .line 157
    .line 158
    div-float v14, v14, v18

    .line 159
    .line 160
    invoke-static {v7, v14}, Ljava/lang/Math;->min(FF)F

    .line 161
    .line 162
    .line 163
    move-result v14

    .line 164
    const v18, 0x3e0e1bf0

    .line 165
    .line 166
    .line 167
    mul-float v14, v14, v18

    .line 168
    .line 169
    sub-float v14, v7, v14

    .line 170
    .line 171
    goto :goto_2

    .line 172
    :cond_7
    const/high16 v14, 0x3f800000    # 1.0f

    .line 173
    .line 174
    :goto_2
    const v18, 0x3f19999a    # 0.6f

    .line 175
    .line 176
    .line 177
    cmpl-float v19, v16, v18

    .line 178
    .line 179
    if-lez v19, :cond_8

    .line 180
    .line 181
    sub-float v16, v16, v18

    .line 182
    .line 183
    const v18, 0x3e99999a    # 0.3f

    .line 184
    .line 185
    .line 186
    div-float v8, v16, v18

    .line 187
    .line 188
    invoke-static {v7, v8}, Ljava/lang/Math;->min(FF)F

    .line 189
    .line 190
    .line 191
    move-result v8

    .line 192
    const v16, 0x3d2de440

    .line 193
    .line 194
    .line 195
    mul-float v8, v8, v16

    .line 196
    .line 197
    add-float/2addr v7, v8

    .line 198
    :cond_8
    add-float v8, v17, v10

    .line 199
    .line 200
    add-float v16, v13, v11

    .line 201
    .line 202
    const/high16 v18, 0x42c80000    # 100.0f

    .line 203
    .line 204
    div-float v12, v12, v18

    .line 205
    .line 206
    const v18, 0x430030a4    # 128.19f

    .line 207
    .line 208
    .line 209
    mul-float v18, v18, v12

    .line 210
    .line 211
    mul-float v14, v14, v18

    .line 212
    .line 213
    const v18, 0x42a73d71    # 83.62f

    .line 214
    .line 215
    .line 216
    mul-float v18, v18, v12

    .line 217
    .line 218
    mul-float v18, v18, v7

    .line 219
    .line 220
    const v7, 0x4286e666    # 67.45f

    .line 221
    .line 222
    .line 223
    mul-float v7, v7, v12

    .line 224
    .line 225
    const v20, 0x424ca3d7    # 51.16f

    .line 226
    .line 227
    .line 228
    mul-float v20, v20, v12

    .line 229
    .line 230
    const v21, 0x420b70a4    # 34.86f

    .line 231
    .line 232
    .line 233
    mul-float v21, v21, v12

    .line 234
    .line 235
    const v22, 0x41b08f5c    # 22.07f

    .line 236
    .line 237
    .line 238
    mul-float v22, v22, v12

    .line 239
    .line 240
    const v23, 0x4155c28f    # 13.36f

    .line 241
    .line 242
    .line 243
    mul-float v23, v23, v12

    .line 244
    .line 245
    const v24, 0x40947ae1    # 4.64f

    .line 246
    .line 247
    .line 248
    mul-float v24, v24, v12

    .line 249
    .line 250
    sub-float/2addr v10, v14

    .line 251
    invoke-static {v15, v10}, Ljava/lang/Math;->max(FF)F

    .line 252
    .line 253
    .line 254
    move-result v10

    .line 255
    sub-float/2addr v11, v14

    .line 256
    invoke-static {v3, v11}, Ljava/lang/Math;->max(FF)F

    .line 257
    .line 258
    .line 259
    move-result v25

    .line 260
    invoke-static {v15, v14}, Ljava/lang/Math;->min(FF)F

    .line 261
    .line 262
    .line 263
    move-result v26

    .line 264
    invoke-static {v3, v14}, Ljava/lang/Math;->min(FF)F

    .line 265
    .line 266
    .line 267
    move-result v3

    .line 268
    add-float v11, v17, v15

    .line 269
    .line 270
    invoke-virtual {v9, v11, v13}, Landroid/graphics/Path;->moveTo(FF)V

    .line 271
    .line 272
    .line 273
    add-float v10, v17, v10

    .line 274
    .line 275
    invoke-virtual {v9, v10, v13}, Landroid/graphics/Path;->lineTo(FF)V

    .line 276
    .line 277
    .line 278
    sub-float v12, v8, v18

    .line 279
    .line 280
    move v14, v10

    .line 281
    move v10, v12

    .line 282
    sub-float v12, v8, v7

    .line 283
    .line 284
    add-float v11, v13, v24

    .line 285
    .line 286
    move v15, v14

    .line 287
    sub-float v14, v8, v20

    .line 288
    .line 289
    move/from16 v27, v15

    .line 290
    .line 291
    add-float v15, v13, v23

    .line 292
    .line 293
    move v13, v11

    .line 294
    const/4 v11, 0x0

    .line 295
    invoke-virtual/range {v9 .. v15}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 296
    .line 297
    .line 298
    move/from16 v29, v10

    .line 299
    .line 300
    move/from16 v30, v12

    .line 301
    .line 302
    move/from16 v31, v13

    .line 303
    .line 304
    move/from16 v32, v14

    .line 305
    .line 306
    move/from16 v33, v15

    .line 307
    .line 308
    const/16 v28, 0x0

    .line 309
    .line 310
    sub-float v10, v8, v21

    .line 311
    .line 312
    add-float v11, v28, v22

    .line 313
    .line 314
    sub-float v12, v8, v22

    .line 315
    .line 316
    add-float v13, v28, v21

    .line 317
    .line 318
    sub-float v14, v8, v23

    .line 319
    .line 320
    add-float v15, v28, v20

    .line 321
    .line 322
    invoke-virtual/range {v9 .. v15}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 323
    .line 324
    .line 325
    move/from16 v34, v10

    .line 326
    .line 327
    move/from16 v35, v11

    .line 328
    .line 329
    move/from16 v36, v12

    .line 330
    .line 331
    move/from16 v37, v13

    .line 332
    .line 333
    move/from16 v38, v14

    .line 334
    .line 335
    move/from16 v39, v15

    .line 336
    .line 337
    sub-float v10, v8, v24

    .line 338
    .line 339
    add-float v13, v28, v7

    .line 340
    .line 341
    add-float v11, v28, v18

    .line 342
    .line 343
    add-float v15, v28, v3

    .line 344
    .line 345
    move v14, v8

    .line 346
    move v12, v13

    .line 347
    move v13, v11

    .line 348
    move v11, v12

    .line 349
    move v12, v8

    .line 350
    invoke-virtual/range {v9 .. v15}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 351
    .line 352
    .line 353
    move v3, v12

    .line 354
    move v12, v10

    .line 355
    move v10, v3

    .line 356
    move v3, v11

    .line 357
    move v8, v13

    .line 358
    add-float v11, v28, v25

    .line 359
    .line 360
    invoke-virtual {v9, v10, v11}, Landroid/graphics/Path;->lineTo(FF)V

    .line 361
    .line 362
    .line 363
    sub-float v13, v16, v18

    .line 364
    .line 365
    sub-float v7, v16, v7

    .line 366
    .line 367
    sub-float v14, v16, v20

    .line 368
    .line 369
    move/from16 v18, v11

    .line 370
    .line 371
    move v11, v13

    .line 372
    move v13, v7

    .line 373
    move v7, v15

    .line 374
    move v15, v14

    .line 375
    move/from16 v14, v38

    .line 376
    .line 377
    invoke-virtual/range {v9 .. v15}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 378
    .line 379
    .line 380
    move/from16 v20, v11

    .line 381
    .line 382
    move/from16 v25, v13

    .line 383
    .line 384
    move/from16 v38, v15

    .line 385
    .line 386
    sub-float v13, v16, v21

    .line 387
    .line 388
    sub-float v11, v16, v22

    .line 389
    .line 390
    sub-float v15, v16, v23

    .line 391
    .line 392
    move v10, v13

    .line 393
    move v13, v11

    .line 394
    move v11, v10

    .line 395
    move/from16 v14, v32

    .line 396
    .line 397
    move/from16 v12, v34

    .line 398
    .line 399
    move/from16 v10, v36

    .line 400
    .line 401
    invoke-virtual/range {v9 .. v15}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 402
    .line 403
    .line 404
    move/from16 v21, v11

    .line 405
    .line 406
    move/from16 v22, v13

    .line 407
    .line 408
    move/from16 v23, v15

    .line 409
    .line 410
    sub-float v13, v16, v24

    .line 411
    .line 412
    move/from16 v15, v16

    .line 413
    .line 414
    move v11, v13

    .line 415
    move/from16 v13, v16

    .line 416
    .line 417
    move/from16 v14, v27

    .line 418
    .line 419
    move/from16 v12, v29

    .line 420
    .line 421
    move/from16 v10, v30

    .line 422
    .line 423
    invoke-virtual/range {v9 .. v15}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 424
    .line 425
    .line 426
    add-float v10, v17, v26

    .line 427
    .line 428
    invoke-virtual {v9, v10, v13}, Landroid/graphics/Path;->lineTo(FF)V

    .line 429
    .line 430
    .line 431
    move v12, v13

    .line 432
    move v13, v11

    .line 433
    move v11, v12

    .line 434
    move v12, v3

    .line 435
    move v3, v10

    .line 436
    move/from16 v15, v23

    .line 437
    .line 438
    move/from16 v14, v39

    .line 439
    .line 440
    move v10, v8

    .line 441
    invoke-virtual/range {v9 .. v15}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 442
    .line 443
    .line 444
    move/from16 v16, v10

    .line 445
    .line 446
    move v8, v12

    .line 447
    move/from16 v13, v21

    .line 448
    .line 449
    move/from16 v11, v22

    .line 450
    .line 451
    move/from16 v14, v33

    .line 452
    .line 453
    move/from16 v12, v35

    .line 454
    .line 455
    move/from16 v10, v37

    .line 456
    .line 457
    move/from16 v15, v38

    .line 458
    .line 459
    invoke-virtual/range {v9 .. v15}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 460
    .line 461
    .line 462
    move/from16 v14, v17

    .line 463
    .line 464
    move/from16 v15, v18

    .line 465
    .line 466
    move/from16 v13, v20

    .line 467
    .line 468
    move/from16 v11, v25

    .line 469
    .line 470
    move/from16 v10, v31

    .line 471
    .line 472
    const/4 v12, 0x0

    .line 473
    invoke-virtual/range {v9 .. v15}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 474
    .line 475
    .line 476
    move v13, v10

    .line 477
    const/4 v10, 0x0

    .line 478
    invoke-virtual {v9, v10, v7}, Landroid/graphics/Path;->lineTo(FF)V

    .line 479
    .line 480
    .line 481
    move v12, v13

    .line 482
    move/from16 v11, v16

    .line 483
    .line 484
    move/from16 v14, v33

    .line 485
    .line 486
    move/from16 v15, v39

    .line 487
    .line 488
    move v13, v8

    .line 489
    invoke-virtual/range {v9 .. v15}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 490
    .line 491
    .line 492
    move/from16 v31, v12

    .line 493
    .line 494
    move/from16 v12, v37

    .line 495
    .line 496
    move/from16 v13, v35

    .line 497
    .line 498
    move v10, v15

    .line 499
    move v15, v14

    .line 500
    move v14, v10

    .line 501
    move/from16 v10, v35

    .line 502
    .line 503
    move/from16 v11, v37

    .line 504
    .line 505
    invoke-virtual/range {v9 .. v15}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 506
    .line 507
    .line 508
    move/from16 v15, v28

    .line 509
    .line 510
    move v14, v3

    .line 511
    move v10, v8

    .line 512
    move/from16 v12, v16

    .line 513
    .line 514
    move/from16 v11, v31

    .line 515
    .line 516
    const/4 v13, 0x0

    .line 517
    invoke-virtual/range {v9 .. v15}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 518
    .line 519
    .line 520
    invoke-virtual {v9}, Landroid/graphics/Path;->close()V

    .line 521
    .line 522
    .line 523
    :cond_9
    :goto_3
    invoke-virtual {v6, v5, v9}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 524
    .line 525
    .line 526
    iput-object v9, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->b0:Landroid/graphics/Path;

    .line 527
    .line 528
    iput v1, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->c0:F

    .line 529
    .line 530
    iput v2, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->d0:F

    .line 531
    .line 532
    iput v4, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->e0:F

    .line 533
    .line 534
    const/4 v1, 0x1

    .line 535
    iput-boolean v1, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->f0:Z

    .line 536
    .line 537
    return-void

    .line 538
    :cond_a
    :goto_4
    const/4 v1, 0x0

    .line 539
    iput-boolean v1, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->f0:Z

    .line 540
    .line 541
    return-void
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
.end method

.method public final b(Landroid/graphics/Canvas;FFFZ)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v7, p3

    .line 4
    .line 5
    move/from16 v8, p4

    .line 6
    .line 7
    iget-object v6, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->D:Landroid/graphics/Paint;

    .line 8
    .line 9
    iget v1, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->k0:I

    .line 10
    .line 11
    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 12
    .line 13
    .line 14
    iget-object v9, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->E:Landroid/graphics/Paint;

    .line 15
    .line 16
    iget v1, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->k0:I

    .line 17
    .line 18
    invoke-virtual {v9, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 19
    .line 20
    .line 21
    iget-object v10, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->H:Landroid/graphics/Paint;

    .line 22
    .line 23
    iget v1, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->k0:I

    .line 24
    .line 25
    invoke-virtual {v10, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 26
    .line 27
    .line 28
    const v1, 0x3cdd2f1b    # 0.027f

    .line 29
    .line 30
    .line 31
    mul-float v11, p2, v1

    .line 32
    .line 33
    const v1, 0x3d978d50    # 0.074f

    .line 34
    .line 35
    .line 36
    mul-float v12, p2, v1

    .line 37
    .line 38
    const v1, 0x3e77ced9    # 0.242f

    .line 39
    .line 40
    .line 41
    mul-float v13, p2, v1

    .line 42
    .line 43
    const v1, 0x3eb5c28f    # 0.355f

    .line 44
    .line 45
    .line 46
    mul-float v14, p2, v1

    .line 47
    .line 48
    iget v15, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->Q:F

    .line 49
    .line 50
    iget v1, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->R:F

    .line 51
    .line 52
    neg-float v1, v1

    .line 53
    mul-float v2, v15, v11

    .line 54
    .line 55
    add-float/2addr v2, v7

    .line 56
    mul-float v3, v1, v11

    .line 57
    .line 58
    add-float/2addr v3, v8

    .line 59
    mul-float v4, v15, v12

    .line 60
    .line 61
    add-float/2addr v4, v7

    .line 62
    mul-float v5, v1, v12

    .line 63
    .line 64
    add-float/2addr v5, v8

    .line 65
    move/from16 v16, v1

    .line 66
    .line 67
    move-object/from16 v1, p1

    .line 68
    .line 69
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 70
    .line 71
    .line 72
    move v2, v4

    .line 73
    move v3, v5

    .line 74
    move-object/from16 v17, v6

    .line 75
    .line 76
    mul-float v15, v15, v13

    .line 77
    .line 78
    add-float v4, v15, v7

    .line 79
    .line 80
    mul-float v1, v16, v13

    .line 81
    .line 82
    add-float v5, v1, v8

    .line 83
    .line 84
    move-object/from16 v1, p1

    .line 85
    .line 86
    move-object v6, v9

    .line 87
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 88
    .line 89
    .line 90
    iget v13, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->S:F

    .line 91
    .line 92
    iget v1, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->T:F

    .line 93
    .line 94
    neg-float v15, v1

    .line 95
    mul-float v1, v13, v11

    .line 96
    .line 97
    add-float v2, v1, v7

    .line 98
    .line 99
    mul-float v11, v11, v15

    .line 100
    .line 101
    add-float v3, v11, v8

    .line 102
    .line 103
    mul-float v1, v13, v12

    .line 104
    .line 105
    add-float v4, v1, v7

    .line 106
    .line 107
    mul-float v12, v12, v15

    .line 108
    .line 109
    add-float v5, v12, v8

    .line 110
    .line 111
    move-object/from16 v1, p1

    .line 112
    .line 113
    move-object/from16 v6, v17

    .line 114
    .line 115
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 116
    .line 117
    .line 118
    move v2, v4

    .line 119
    move v3, v5

    .line 120
    mul-float v13, v13, v14

    .line 121
    .line 122
    add-float v4, v13, v7

    .line 123
    .line 124
    mul-float v15, v15, v14

    .line 125
    .line 126
    add-float v5, v15, v8

    .line 127
    .line 128
    move-object v6, v9

    .line 129
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 130
    .line 131
    .line 132
    const v2, 0x3cb43958    # 0.022f

    .line 133
    .line 134
    .line 135
    mul-float v2, v2, p2

    .line 136
    .line 137
    if-nez p5, :cond_0

    .line 138
    .line 139
    invoke-virtual {v10}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    const v4, 0x3ee66666    # 0.45f

    .line 144
    .line 145
    .line 146
    mul-float v3, v3, v4

    .line 147
    .line 148
    sub-float v3, v2, v3

    .line 149
    .line 150
    const/high16 v4, 0x3f800000    # 1.0f

    .line 151
    .line 152
    invoke-static {v4, v3}, Ljava/lang/Math;->max(FF)F

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    iget-object v4, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->v:Landroid/graphics/Paint;

    .line 157
    .line 158
    invoke-virtual {v1, v7, v8, v3, v4}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 159
    .line 160
    .line 161
    :cond_0
    invoke-virtual {v1, v7, v8, v2, v10}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 162
    .line 163
    .line 164
    iget v2, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->P:I

    .line 165
    .line 166
    const/4 v3, 0x0

    .line 167
    const/16 v4, 0x3b

    .line 168
    .line 169
    invoke-static {v2, v3, v4}, Lcom/bumptech/glide/e;->h(III)I

    .line 170
    .line 171
    .line 172
    move-result v2

    .line 173
    sget-object v3, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->T0:[F

    .line 174
    .line 175
    aget v3, v3, v2

    .line 176
    .line 177
    sget-object v4, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->U0:[F

    .line 178
    .line 179
    aget v2, v4, v2

    .line 180
    .line 181
    neg-float v2, v2

    .line 182
    const v4, 0x3d9374bc    # 0.072f

    .line 183
    .line 184
    .line 185
    mul-float v4, v4, p2

    .line 186
    .line 187
    const v5, 0x3ed47ae1    # 0.415f

    .line 188
    .line 189
    .line 190
    mul-float v5, v5, p2

    .line 191
    .line 192
    mul-float v6, v3, v4

    .line 193
    .line 194
    sub-float v6, v7, v6

    .line 195
    .line 196
    mul-float v4, v4, v2

    .line 197
    .line 198
    sub-float v4, v8, v4

    .line 199
    .line 200
    mul-float v3, v3, v5

    .line 201
    .line 202
    add-float/2addr v3, v7

    .line 203
    mul-float v2, v2, v5

    .line 204
    .line 205
    add-float v5, v2, v8

    .line 206
    .line 207
    move v2, v6

    .line 208
    iget-object v6, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->F:Landroid/graphics/Paint;

    .line 209
    .line 210
    move/from16 v18, v4

    .line 211
    .line 212
    move v4, v3

    .line 213
    move/from16 v3, v18

    .line 214
    .line 215
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 216
    .line 217
    .line 218
    const v2, 0x3c75c28f    # 0.015f

    .line 219
    .line 220
    .line 221
    mul-float v2, v2, p2

    .line 222
    .line 223
    iget-object v3, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->G:Landroid/graphics/Paint;

    .line 224
    .line 225
    invoke-virtual {v1, v7, v8, v2, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 226
    .line 227
    .line 228
    iget-object v2, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->I:Landroid/graphics/Paint;

    .line 229
    .line 230
    if-eqz p5, :cond_1

    .line 231
    .line 232
    const/high16 v3, -0x1000000

    .line 233
    .line 234
    goto :goto_0

    .line 235
    :cond_1
    iget v3, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->j0:I

    .line 236
    .line 237
    :goto_0
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 238
    .line 239
    .line 240
    const v3, 0x3bb43958    # 0.0055f

    .line 241
    .line 242
    .line 243
    mul-float v3, v3, p2

    .line 244
    .line 245
    invoke-virtual {v1, v7, v8, v3, v2}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 246
    .line 247
    .line 248
    return-void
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

.method public final c(Landroid/graphics/Canvas;FFFZ)V
    .locals 8

    .line 1
    if-nez p5, :cond_0

    .line 2
    .line 3
    iget p5, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->i0:I

    .line 4
    .line 5
    invoke-static {p5}, Landroid/graphics/Color;->alpha(I)I

    .line 6
    .line 7
    .line 8
    move-result p5

    .line 9
    if-lez p5, :cond_0

    .line 10
    .line 11
    iget-object p5, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->u:Landroid/graphics/Paint;

    .line 12
    .line 13
    iget v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->i0:I

    .line 14
    .line 15
    invoke-virtual {p5, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->b0:Landroid/graphics/Path;

    .line 19
    .line 20
    invoke-virtual {p1, v0, p5}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    const p5, 0x3ee978d5    # 0.456f

    .line 24
    .line 25
    .line 26
    mul-float v3, p2, p5

    .line 27
    .line 28
    iget p5, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->w:F

    .line 29
    .line 30
    iget-object v7, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->v:Landroid/graphics/Paint;

    .line 31
    .line 32
    cmpg-float p5, p5, p3

    .line 33
    .line 34
    if-nez p5, :cond_2

    .line 35
    .line 36
    iget p5, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->x:F

    .line 37
    .line 38
    cmpg-float p5, p5, p4

    .line 39
    .line 40
    if-nez p5, :cond_2

    .line 41
    .line 42
    iget p5, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->y:F

    .line 43
    .line 44
    cmpg-float p5, p5, v3

    .line 45
    .line 46
    if-nez p5, :cond_2

    .line 47
    .line 48
    iget p5, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->z:I

    .line 49
    .line 50
    iget v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->j0:I

    .line 51
    .line 52
    if-eq p5, v0, :cond_1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    move v1, p3

    .line 56
    move v2, p4

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    :goto_0
    iput p3, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->w:F

    .line 59
    .line 60
    iput p4, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->x:F

    .line 61
    .line 62
    iput v3, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->y:F

    .line 63
    .line 64
    iget p5, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->j0:I

    .line 65
    .line 66
    iput p5, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->z:I

    .line 67
    .line 68
    const/high16 v0, -0x1000000

    .line 69
    .line 70
    const v1, 0x3dcccccd    # 0.1f

    .line 71
    .line 72
    .line 73
    invoke-static {p5, v1, v0}, LH/a;->c(IFI)I

    .line 74
    .line 75
    .line 76
    move-result p5

    .line 77
    new-instance v0, Landroid/graphics/RadialGradient;

    .line 78
    .line 79
    iget v1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->j0:I

    .line 80
    .line 81
    filled-new-array {v1, v1, p5}, [I

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    const/4 p5, 0x3

    .line 86
    new-array v5, p5, [F

    .line 87
    .line 88
    fill-array-data v5, :array_0

    .line 89
    .line 90
    .line 91
    sget-object v6, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 92
    .line 93
    move v1, p3

    .line 94
    move v2, p4

    .line 95
    invoke-direct/range {v0 .. v6}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v7, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 99
    .line 100
    .line 101
    :goto_1
    invoke-virtual {p1, v1, v2, v3, v7}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 102
    .line 103
    .line 104
    const p3, 0x3ec28f5c    # 0.38f

    .line 105
    .line 106
    .line 107
    mul-float p3, p3, p2

    .line 108
    .line 109
    iget-object p4, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->A:Landroid/graphics/Paint;

    .line 110
    .line 111
    iget p5, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->k0:I

    .line 112
    .line 113
    invoke-virtual {p4, p5}, Landroid/graphics/Paint;->setColor(I)V

    .line 114
    .line 115
    .line 116
    const/4 p5, 0x0

    .line 117
    :goto_2
    const/16 v0, 0xc

    .line 118
    .line 119
    if-ge p5, v0, :cond_3

    .line 120
    .line 121
    mul-int/lit8 v0, p5, 0x5

    .line 122
    .line 123
    sget-object v3, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->T0:[F

    .line 124
    .line 125
    aget v3, v3, v0

    .line 126
    .line 127
    mul-float v3, v3, p3

    .line 128
    .line 129
    add-float/2addr v3, v1

    .line 130
    sget-object v4, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->U0:[F

    .line 131
    .line 132
    aget v0, v4, v0

    .line 133
    .line 134
    mul-float v0, v0, p3

    .line 135
    .line 136
    sub-float v0, v2, v0

    .line 137
    .line 138
    iget v4, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->p0:F

    .line 139
    .line 140
    sub-float/2addr v0, v4

    .line 141
    sget-object v4, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->S0:[Ljava/lang/String;

    .line 142
    .line 143
    aget-object v4, v4, p5

    .line 144
    .line 145
    invoke-virtual {p1, v4, v3, v0, p4}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 146
    .line 147
    .line 148
    add-int/lit8 p5, p5, 0x1

    .line 149
    .line 150
    goto :goto_2

    .line 151
    :cond_3
    iget-object p3, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->B:Landroid/graphics/Paint;

    .line 152
    .line 153
    iget p4, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->l0:I

    .line 154
    .line 155
    invoke-virtual {p3, p4}, Landroid/graphics/Paint;->setColor(I)V

    .line 156
    .line 157
    .line 158
    iget-object p4, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->q:Ljava/lang/String;

    .line 159
    .line 160
    const p5, 0x3e28f5c3    # 0.165f

    .line 161
    .line 162
    .line 163
    mul-float p5, p5, p2

    .line 164
    .line 165
    sub-float p5, v2, p5

    .line 166
    .line 167
    iget v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->q0:F

    .line 168
    .line 169
    sub-float/2addr p5, v0

    .line 170
    invoke-virtual {p1, p4, v1, p5, p3}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 171
    .line 172
    .line 173
    iget-object p3, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->C:Landroid/graphics/Paint;

    .line 174
    .line 175
    iget p4, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->l0:I

    .line 176
    .line 177
    invoke-virtual {p3, p4}, Landroid/graphics/Paint;->setColor(I)V

    .line 178
    .line 179
    .line 180
    iget-object p4, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->a0:Ljava/lang/String;

    .line 181
    .line 182
    const p5, 0x3e333333    # 0.175f

    .line 183
    .line 184
    .line 185
    mul-float p2, p2, p5

    .line 186
    .line 187
    add-float/2addr p2, v2

    .line 188
    iget p5, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->r0:F

    .line 189
    .line 190
    sub-float/2addr p2, p5

    .line 191
    invoke-virtual {p1, p4, v1, p2, p3}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 192
    .line 193
    .line 194
    return-void

    .line 195
    :array_0
    .array-data 4
        0x0
        0x3f000000    # 0.5f
        0x3f800000    # 1.0f
    .end array-data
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

.method public final d()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->o:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->p:I

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {v0}, Landroid/graphics/Color;->alpha(I)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    :cond_0
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_1
    const/4 v0, 0x0

    .line 18
    return v0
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

.method public final e(ILjava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "newCityCode"

    .line 2
    .line 3
    invoke-static {p2, v0}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "newTimeZoneId"

    .line 7
    .line 8
    invoke-static {p3, v0}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->l:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, p2}, LI4/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x0

    .line 18
    const/4 v2, 0x1

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->setCityCode(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iput-object v1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->r:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v3, "getID(...)"

    .line 35
    .line 36
    invoke-static {v0, v3}, LI4/d;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    sget-object v3, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->p0:LT1/j;

    .line 40
    .line 41
    invoke-static {p2, v0}, LT1/j;->q(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    iput-object p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->q:Ljava/lang/String;

    .line 46
    .line 47
    const/4 p2, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/4 p2, 0x0

    .line 50
    :goto_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->m:Ljava/lang/String;

    .line 51
    .line 52
    invoke-static {v0, p3}, LI4/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-nez v0, :cond_1

    .line 57
    .line 58
    invoke-virtual {p0, p3}, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->setTimeZoneId(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    const-wide/16 p2, -0x1

    .line 62
    .line 63
    iput-wide p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->O:J

    .line 64
    .line 65
    iput-wide p2, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->U:J

    .line 66
    .line 67
    const/4 p2, 0x1

    .line 68
    :cond_1
    iget-boolean p3, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->o:Z

    .line 69
    .line 70
    if-eqz p3, :cond_3

    .line 71
    .line 72
    iget p3, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->p:I

    .line 73
    .line 74
    if-eq p3, p1, :cond_2

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_2
    move v2, p2

    .line 78
    goto :goto_2

    .line 79
    :cond_3
    :goto_1
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->setCustomColor(I)V

    .line 80
    .line 81
    .line 82
    iput-object v1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->g0:LD3/b;

    .line 83
    .line 84
    :goto_2
    if-eqz v2, :cond_4

    .line 85
    .line 86
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 87
    .line 88
    .line 89
    :cond_4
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
.end method

.method public final f()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getWindowVisibility()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    invoke-static {p0}, LD3/v;->a(Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    invoke-static {p0}, LD3/v;->b(Landroid/view/View;)V

    .line 24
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

.method public final getCityCode()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->l:Ljava/lang/String;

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

.method public final getCornerRadius()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->k:F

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

.method public final getCustomColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->p:I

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

.method public final getHasSavedHomescreenLocation()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->t:Z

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

.method public final getSavedHomescreenLocation()[I
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->t:Z

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->s:[I

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-lez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-lez v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->t:Z

    .line 24
    .line 25
    :cond_0
    return-object v1
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final getThemeColor()LD3/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->n:LD3/b;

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

.method public final getTimeZoneId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->m:Ljava/lang/String;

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

.method public final onAttachedToWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->f()V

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

.method public final onDetachedFromWindow()V
    .locals 0

    .line 1
    invoke-static {p0}, LD3/v;->b(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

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

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const-string v2, "canvas"

    .line 6
    .line 7
    invoke-static {v0, v2}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-super/range {p0 .. p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result v7

    .line 17
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 18
    .line 19
    .line 20
    move-result v8

    .line 21
    if-lez v7, :cond_29

    .line 22
    .line 23
    if-gtz v8, :cond_0

    .line 24
    .line 25
    goto/16 :goto_1d

    .line 26
    .line 27
    :cond_0
    int-to-float v2, v7

    .line 28
    int-to-float v3, v8

    .line 29
    invoke-static {v2, v3}, Ljava/lang/Math;->min(FF)F

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    const/high16 v5, 0x3f000000    # 0.5f

    .line 34
    .line 35
    mul-float v6, v2, v5

    .line 36
    .line 37
    const/high16 v9, 0x3f000000    # 0.5f

    .line 38
    .line 39
    mul-float v5, v3, v9

    .line 40
    .line 41
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 42
    .line 43
    .line 44
    move-result-object v10

    .line 45
    invoke-virtual {v10}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 46
    .line 47
    .line 48
    move-result-object v10

    .line 49
    iget v10, v10, Landroid/content/res/Configuration;->uiMode:I

    .line 50
    .line 51
    and-int/lit8 v10, v10, 0x30

    .line 52
    .line 53
    iget-object v11, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->g0:LD3/b;

    .line 54
    .line 55
    iget-object v12, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->n:LD3/b;

    .line 56
    .line 57
    const/4 v14, 0x0

    .line 58
    if-ne v11, v12, :cond_1

    .line 59
    .line 60
    iget v11, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->h0:I

    .line 61
    .line 62
    if-ne v11, v10, :cond_1

    .line 63
    .line 64
    iget-boolean v11, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->o:Z

    .line 65
    .line 66
    if-nez v11, :cond_1

    .line 67
    .line 68
    const/high16 v16, 0x3f000000    # 0.5f

    .line 69
    .line 70
    goto/16 :goto_e

    .line 71
    .line 72
    :cond_1
    const/16 v11, 0x20

    .line 73
    .line 74
    if-ne v10, v11, :cond_2

    .line 75
    .line 76
    const/4 v11, 0x1

    .line 77
    :goto_0
    const/high16 v16, 0x3f000000    # 0.5f

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    const/4 v11, 0x0

    .line 81
    goto :goto_0

    .line 82
    :goto_1
    iget-boolean v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->o:Z

    .line 83
    .line 84
    const v13, 0x3dc28f5c    # 0.095f

    .line 85
    .line 86
    .line 87
    const/4 v15, -0x1

    .line 88
    if-eqz v9, :cond_8

    .line 89
    .line 90
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->d()Z

    .line 91
    .line 92
    .line 93
    move-result v9

    .line 94
    if-eqz v9, :cond_3

    .line 95
    .line 96
    iput v14, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->i0:I

    .line 97
    .line 98
    const v9, 0x22ffffff

    .line 99
    .line 100
    .line 101
    iput v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->j0:I

    .line 102
    .line 103
    iput v15, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->k0:I

    .line 104
    .line 105
    const/16 v9, 0xe1

    .line 106
    .line 107
    const/16 v11, 0xdc

    .line 108
    .line 109
    invoke-static {v11, v11, v9}, Landroid/graphics/Color;->rgb(III)I

    .line 110
    .line 111
    .line 112
    move-result v9

    .line 113
    iput v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->l0:I

    .line 114
    .line 115
    goto :goto_7

    .line 116
    :cond_3
    iget v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->p:I

    .line 117
    .line 118
    iput v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->i0:I

    .line 119
    .line 120
    invoke-static {v9}, LH/a;->e(I)D

    .line 121
    .line 122
    .line 123
    move-result-wide v11

    .line 124
    const-wide v23, 0x3fdccccccccccccdL    # 0.45

    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    cmpg-double v9, v11, v23

    .line 130
    .line 131
    if-gez v9, :cond_4

    .line 132
    .line 133
    const/16 v17, 0x1

    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_4
    const/16 v17, 0x0

    .line 137
    .line 138
    :goto_2
    if-eqz v17, :cond_5

    .line 139
    .line 140
    iget v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->p:I

    .line 141
    .line 142
    invoke-static {v9, v13, v15}, LH/a;->c(IFI)I

    .line 143
    .line 144
    .line 145
    move-result v9

    .line 146
    goto :goto_3

    .line 147
    :cond_5
    iget v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->p:I

    .line 148
    .line 149
    const v11, 0x3d75c28f    # 0.06f

    .line 150
    .line 151
    .line 152
    const/high16 v12, -0x1000000

    .line 153
    .line 154
    invoke-static {v9, v11, v12}, LH/a;->c(IFI)I

    .line 155
    .line 156
    .line 157
    move-result v9

    .line 158
    :goto_3
    iput v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->j0:I

    .line 159
    .line 160
    if-eqz v17, :cond_6

    .line 161
    .line 162
    goto :goto_4

    .line 163
    :cond_6
    const/16 v9, 0x1e

    .line 164
    .line 165
    const/16 v11, 0x1c

    .line 166
    .line 167
    invoke-static {v11, v11, v9}, Landroid/graphics/Color;->rgb(III)I

    .line 168
    .line 169
    .line 170
    move-result v15

    .line 171
    :goto_4
    iput v15, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->k0:I

    .line 172
    .line 173
    if-eqz v17, :cond_7

    .line 174
    .line 175
    const/16 v9, 0xd6

    .line 176
    .line 177
    const/16 v11, 0xd1

    .line 178
    .line 179
    :goto_5
    invoke-static {v11, v11, v9}, Landroid/graphics/Color;->rgb(III)I

    .line 180
    .line 181
    .line 182
    move-result v9

    .line 183
    goto :goto_6

    .line 184
    :cond_7
    const/16 v9, 0x43

    .line 185
    .line 186
    const/16 v11, 0x3c

    .line 187
    .line 188
    goto :goto_5

    .line 189
    :goto_6
    iput v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->l0:I

    .line 190
    .line 191
    :goto_7
    const/4 v9, 0x0

    .line 192
    iput-object v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->g0:LD3/b;

    .line 193
    .line 194
    iput v10, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->h0:I

    .line 195
    .line 196
    goto/16 :goto_e

    .line 197
    .line 198
    :cond_8
    invoke-virtual {v12}, Ljava/lang/Enum;->ordinal()I

    .line 199
    .line 200
    .line 201
    move-result v9

    .line 202
    const/16 v15, 0xf0

    .line 203
    .line 204
    if-eqz v9, :cond_11

    .line 205
    .line 206
    const/16 v12, 0x34

    .line 207
    .line 208
    const/16 v13, 0x32

    .line 209
    .line 210
    const/4 v14, 0x1

    .line 211
    if-eq v9, v14, :cond_10

    .line 212
    .line 213
    const/4 v14, 0x2

    .line 214
    if-eq v9, v14, :cond_f

    .line 215
    .line 216
    const/4 v14, 0x3

    .line 217
    if-eq v9, v14, :cond_e

    .line 218
    .line 219
    const/4 v14, 0x4

    .line 220
    if-ne v9, v14, :cond_d

    .line 221
    .line 222
    if-eqz v11, :cond_9

    .line 223
    .line 224
    const/16 v9, 0x1e

    .line 225
    .line 226
    const/16 v14, 0x1c

    .line 227
    .line 228
    invoke-static {v14, v14, v9}, Landroid/graphics/Color;->rgb(III)I

    .line 229
    .line 230
    .line 231
    move-result v9

    .line 232
    goto :goto_8

    .line 233
    :cond_9
    const/4 v9, -0x1

    .line 234
    :goto_8
    iput v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->i0:I

    .line 235
    .line 236
    if-eqz v11, :cond_a

    .line 237
    .line 238
    invoke-static {v13, v13, v12}, Landroid/graphics/Color;->rgb(III)I

    .line 239
    .line 240
    .line 241
    move-result v9

    .line 242
    goto :goto_9

    .line 243
    :cond_a
    const/16 v9, 0xf2

    .line 244
    .line 245
    invoke-static {v15, v15, v9}, Landroid/graphics/Color;->rgb(III)I

    .line 246
    .line 247
    .line 248
    move-result v9

    .line 249
    :goto_9
    iput v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->j0:I

    .line 250
    .line 251
    if-eqz v11, :cond_b

    .line 252
    .line 253
    const/4 v15, -0x1

    .line 254
    goto :goto_a

    .line 255
    :cond_b
    const/high16 v15, -0x1000000

    .line 256
    .line 257
    :goto_a
    iput v15, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->k0:I

    .line 258
    .line 259
    if-eqz v11, :cond_c

    .line 260
    .line 261
    const/16 v9, 0xd6

    .line 262
    .line 263
    const/16 v11, 0xd1

    .line 264
    .line 265
    :goto_b
    invoke-static {v11, v11, v9}, Landroid/graphics/Color;->rgb(III)I

    .line 266
    .line 267
    .line 268
    move-result v9

    .line 269
    goto :goto_c

    .line 270
    :cond_c
    const/16 v9, 0x93

    .line 271
    .line 272
    const/16 v11, 0x8e

    .line 273
    .line 274
    goto :goto_b

    .line 275
    :goto_c
    iput v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->l0:I

    .line 276
    .line 277
    goto/16 :goto_d

    .line 278
    .line 279
    :cond_d
    new-instance v0, LP4/l;

    .line 280
    .line 281
    const/16 v2, 0xc

    .line 282
    .line 283
    invoke-direct {v0, v2}, LP4/l;-><init>(I)V

    .line 284
    .line 285
    .line 286
    throw v0

    .line 287
    :cond_e
    const/16 v9, 0xf

    .line 288
    .line 289
    const/16 v11, 0x17

    .line 290
    .line 291
    const/16 v12, 0x2a

    .line 292
    .line 293
    invoke-static {v9, v11, v12}, Landroid/graphics/Color;->rgb(III)I

    .line 294
    .line 295
    .line 296
    move-result v9

    .line 297
    iput v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->i0:I

    .line 298
    .line 299
    const v11, 0x3dc28f5c    # 0.095f

    .line 300
    .line 301
    .line 302
    const/4 v12, -0x1

    .line 303
    invoke-static {v9, v11, v12}, LH/a;->c(IFI)I

    .line 304
    .line 305
    .line 306
    move-result v9

    .line 307
    iput v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->j0:I

    .line 308
    .line 309
    iput v12, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->k0:I

    .line 310
    .line 311
    const/16 v9, 0x94

    .line 312
    .line 313
    const/16 v11, 0xa3

    .line 314
    .line 315
    const/16 v12, 0xb8

    .line 316
    .line 317
    invoke-static {v9, v11, v12}, Landroid/graphics/Color;->rgb(III)I

    .line 318
    .line 319
    .line 320
    move-result v9

    .line 321
    iput v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->l0:I

    .line 322
    .line 323
    goto :goto_d

    .line 324
    :cond_f
    const/16 v9, 0xff

    .line 325
    .line 326
    const/16 v11, 0xf5

    .line 327
    .line 328
    const/16 v12, 0xc0

    .line 329
    .line 330
    invoke-static {v9, v11, v12}, Landroid/graphics/Color;->rgb(III)I

    .line 331
    .line 332
    .line 333
    move-result v9

    .line 334
    iput v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->i0:I

    .line 335
    .line 336
    const v11, 0x3d75c28f    # 0.06f

    .line 337
    .line 338
    .line 339
    const/high16 v12, -0x1000000

    .line 340
    .line 341
    invoke-static {v9, v11, v12}, LH/a;->c(IFI)I

    .line 342
    .line 343
    .line 344
    move-result v9

    .line 345
    iput v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->j0:I

    .line 346
    .line 347
    const/16 v9, 0x3e

    .line 348
    .line 349
    const/16 v11, 0x27

    .line 350
    .line 351
    const/16 v12, 0x23

    .line 352
    .line 353
    invoke-static {v9, v11, v12}, Landroid/graphics/Color;->rgb(III)I

    .line 354
    .line 355
    .line 356
    move-result v9

    .line 357
    iput v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->k0:I

    .line 358
    .line 359
    const/16 v9, 0x8d

    .line 360
    .line 361
    const/16 v11, 0x6e

    .line 362
    .line 363
    const/16 v12, 0x63

    .line 364
    .line 365
    invoke-static {v9, v11, v12}, Landroid/graphics/Color;->rgb(III)I

    .line 366
    .line 367
    .line 368
    move-result v9

    .line 369
    iput v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->l0:I

    .line 370
    .line 371
    goto :goto_d

    .line 372
    :cond_10
    const/16 v9, 0x1e

    .line 373
    .line 374
    const/16 v14, 0x1c

    .line 375
    .line 376
    invoke-static {v14, v14, v9}, Landroid/graphics/Color;->rgb(III)I

    .line 377
    .line 378
    .line 379
    move-result v9

    .line 380
    iput v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->i0:I

    .line 381
    .line 382
    invoke-static {v13, v13, v12}, Landroid/graphics/Color;->rgb(III)I

    .line 383
    .line 384
    .line 385
    move-result v9

    .line 386
    iput v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->j0:I

    .line 387
    .line 388
    const/4 v12, -0x1

    .line 389
    iput v12, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->k0:I

    .line 390
    .line 391
    const/16 v9, 0xd6

    .line 392
    .line 393
    const/16 v11, 0xd1

    .line 394
    .line 395
    invoke-static {v11, v11, v9}, Landroid/graphics/Color;->rgb(III)I

    .line 396
    .line 397
    .line 398
    move-result v9

    .line 399
    iput v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->l0:I

    .line 400
    .line 401
    goto :goto_d

    .line 402
    :cond_11
    const/4 v12, -0x1

    .line 403
    iput v12, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->i0:I

    .line 404
    .line 405
    const/16 v9, 0xf2

    .line 406
    .line 407
    invoke-static {v15, v15, v9}, Landroid/graphics/Color;->rgb(III)I

    .line 408
    .line 409
    .line 410
    move-result v9

    .line 411
    iput v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->j0:I

    .line 412
    .line 413
    const/high16 v12, -0x1000000

    .line 414
    .line 415
    iput v12, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->k0:I

    .line 416
    .line 417
    const/16 v9, 0x93

    .line 418
    .line 419
    const/16 v11, 0x8e

    .line 420
    .line 421
    invoke-static {v11, v11, v9}, Landroid/graphics/Color;->rgb(III)I

    .line 422
    .line 423
    .line 424
    move-result v9

    .line 425
    iput v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->l0:I

    .line 426
    .line 427
    :goto_d
    iget-object v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->n:LD3/b;

    .line 428
    .line 429
    iput-object v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->g0:LD3/b;

    .line 430
    .line 431
    iput v10, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->h0:I

    .line 432
    .line 433
    :goto_e
    iget v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->k:F

    .line 434
    .line 435
    const/4 v10, 0x0

    .line 436
    cmpl-float v11, v9, v10

    .line 437
    .line 438
    if-lez v11, :cond_12

    .line 439
    .line 440
    goto :goto_f

    .line 441
    :cond_12
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 442
    .line 443
    .line 444
    move-result-object v9

    .line 445
    invoke-static {v9}, Lcom/anagh/openliquid/internal/b0;->h(Landroid/content/Context;)F

    .line 446
    .line 447
    .line 448
    move-result v9

    .line 449
    :goto_f
    iget-boolean v11, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->f0:Z

    .line 450
    .line 451
    if-eqz v11, :cond_13

    .line 452
    .line 453
    iget v11, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->c0:F

    .line 454
    .line 455
    cmpg-float v11, v11, v2

    .line 456
    .line 457
    if-nez v11, :cond_13

    .line 458
    .line 459
    iget v11, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->d0:F

    .line 460
    .line 461
    cmpg-float v11, v11, v3

    .line 462
    .line 463
    if-nez v11, :cond_13

    .line 464
    .line 465
    iget v11, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->e0:F

    .line 466
    .line 467
    cmpg-float v11, v11, v9

    .line 468
    .line 469
    if-nez v11, :cond_13

    .line 470
    .line 471
    goto :goto_10

    .line 472
    :cond_13
    invoke-virtual {v1, v2, v3}, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->a(FF)V

    .line 473
    .line 474
    .line 475
    :goto_10
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 476
    .line 477
    .line 478
    move-result-wide v2

    .line 479
    const-wide/16 v11, 0x3e8

    .line 480
    .line 481
    div-long v11, v2, v11

    .line 482
    .line 483
    iget-wide v13, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->O:J

    .line 484
    .line 485
    cmp-long v15, v11, v13

    .line 486
    .line 487
    if-eqz v15, :cond_20

    .line 488
    .line 489
    iput-wide v11, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->O:J

    .line 490
    .line 491
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    .line 492
    .line 493
    .line 494
    move-result-object v13

    .line 495
    invoke-static {v13}, LI4/d;->b(Ljava/lang/Object;)V

    .line 496
    .line 497
    .line 498
    iget-object v14, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->m:Ljava/lang/String;

    .line 499
    .line 500
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 501
    .line 502
    .line 503
    move-result v14

    .line 504
    const-string v15, "LOCAL"

    .line 505
    .line 506
    if-nez v14, :cond_14

    .line 507
    .line 508
    :goto_11
    move-object v10, v13

    .line 509
    goto :goto_12

    .line 510
    :cond_14
    iget-object v14, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->m:Ljava/lang/String;

    .line 511
    .line 512
    invoke-static {v14, v15}, LO4/g;->r0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 513
    .line 514
    .line 515
    move-result v14

    .line 516
    if-eqz v14, :cond_15

    .line 517
    .line 518
    goto :goto_11

    .line 519
    :cond_15
    iget-object v14, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->L:Ljava/lang/String;

    .line 520
    .line 521
    iget-object v10, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->m:Ljava/lang/String;

    .line 522
    .line 523
    invoke-static {v14, v10}, LI4/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 524
    .line 525
    .line 526
    move-result v10

    .line 527
    if-eqz v10, :cond_16

    .line 528
    .line 529
    iget-object v10, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->M:Ljava/util/TimeZone;

    .line 530
    .line 531
    if-nez v10, :cond_17

    .line 532
    .line 533
    :cond_16
    iget-object v10, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->m:Ljava/lang/String;

    .line 534
    .line 535
    iput-object v10, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->L:Ljava/lang/String;

    .line 536
    .line 537
    invoke-static {v10}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    .line 538
    .line 539
    .line 540
    move-result-object v10

    .line 541
    iput-object v10, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->M:Ljava/util/TimeZone;

    .line 542
    .line 543
    :cond_17
    iget-object v10, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->M:Ljava/util/TimeZone;

    .line 544
    .line 545
    invoke-static {v10}, LI4/d;->b(Ljava/lang/Object;)V

    .line 546
    .line 547
    .line 548
    :goto_12
    iget-object v14, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->l:Ljava/lang/String;

    .line 549
    .line 550
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 551
    .line 552
    .line 553
    move-result v14

    .line 554
    if-nez v14, :cond_18

    .line 555
    .line 556
    goto :goto_13

    .line 557
    :cond_18
    iget-object v14, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->l:Ljava/lang/String;

    .line 558
    .line 559
    invoke-static {v14, v15}, LO4/g;->r0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 560
    .line 561
    .line 562
    move-result v14

    .line 563
    if-eqz v14, :cond_19

    .line 564
    .line 565
    :goto_13
    iget-object v14, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->r:Ljava/lang/String;

    .line 566
    .line 567
    invoke-virtual {v13}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    .line 568
    .line 569
    .line 570
    move-result-object v15

    .line 571
    invoke-static {v14, v15}, LI4/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 572
    .line 573
    .line 574
    move-result v14

    .line 575
    if-nez v14, :cond_19

    .line 576
    .line 577
    invoke-virtual {v13}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    .line 578
    .line 579
    .line 580
    move-result-object v14

    .line 581
    iput-object v14, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->r:Ljava/lang/String;

    .line 582
    .line 583
    invoke-virtual {v13}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    .line 584
    .line 585
    .line 586
    move-result-object v14

    .line 587
    const-string v15, "getID(...)"

    .line 588
    .line 589
    invoke-static {v14, v15}, LI4/d;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 590
    .line 591
    .line 592
    invoke-static {v14}, Lcom/bumptech/glide/d;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 593
    .line 594
    .line 595
    move-result-object v14

    .line 596
    iput-object v14, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->q:Ljava/lang/String;

    .line 597
    .line 598
    :cond_19
    iget-object v14, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->N:Ljava/lang/String;

    .line 599
    .line 600
    invoke-virtual {v10}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    .line 601
    .line 602
    .line 603
    move-result-object v15

    .line 604
    invoke-static {v14, v15}, LI4/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 605
    .line 606
    .line 607
    move-result v14

    .line 608
    iget-object v15, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->K:Ljava/util/Calendar;

    .line 609
    .line 610
    if-nez v14, :cond_1a

    .line 611
    .line 612
    invoke-virtual {v15, v10}, Ljava/util/Calendar;->setTimeZone(Ljava/util/TimeZone;)V

    .line 613
    .line 614
    .line 615
    invoke-virtual {v10}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    .line 616
    .line 617
    .line 618
    move-result-object v14

    .line 619
    iput-object v14, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->N:Ljava/lang/String;

    .line 620
    .line 621
    :cond_1a
    invoke-virtual {v15, v2, v3}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 622
    .line 623
    .line 624
    const/16 v14, 0xa

    .line 625
    .line 626
    invoke-virtual {v15, v14}, Ljava/util/Calendar;->get(I)I

    .line 627
    .line 628
    .line 629
    move-result v14

    .line 630
    move/from16 v19, v5

    .line 631
    .line 632
    const/16 v5, 0xc

    .line 633
    .line 634
    invoke-virtual {v15, v5}, Ljava/util/Calendar;->get(I)I

    .line 635
    .line 636
    .line 637
    move-result v5

    .line 638
    move/from16 v20, v6

    .line 639
    .line 640
    const/16 v6, 0xd

    .line 641
    .line 642
    invoke-virtual {v15, v6}, Ljava/util/Calendar;->get(I)I

    .line 643
    .line 644
    .line 645
    move-result v6

    .line 646
    const/16 v15, 0x3b

    .line 647
    .line 648
    move-wide/from16 v21, v11

    .line 649
    .line 650
    const/4 v11, 0x0

    .line 651
    invoke-static {v6, v11, v15}, Lcom/bumptech/glide/e;->h(III)I

    .line 652
    .line 653
    .line 654
    move-result v6

    .line 655
    iput v6, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->P:I

    .line 656
    .line 657
    int-to-float v11, v14

    .line 658
    int-to-float v5, v5

    .line 659
    const/high16 v12, 0x42700000    # 60.0f

    .line 660
    .line 661
    div-float v14, v5, v12

    .line 662
    .line 663
    add-float/2addr v14, v11

    .line 664
    int-to-float v6, v6

    .line 665
    const/high16 v11, 0x45610000    # 3600.0f

    .line 666
    .line 667
    div-float v11, v6, v11

    .line 668
    .line 669
    add-float/2addr v11, v14

    .line 670
    const/high16 v14, 0x41f00000    # 30.0f

    .line 671
    .line 672
    mul-float v11, v11, v14

    .line 673
    .line 674
    const v14, 0x3c8efa35

    .line 675
    .line 676
    .line 677
    mul-float v11, v11, v14

    .line 678
    .line 679
    div-float/2addr v6, v12

    .line 680
    add-float/2addr v6, v5

    .line 681
    const/high16 v5, 0x40c00000    # 6.0f

    .line 682
    .line 683
    mul-float v6, v6, v5

    .line 684
    .line 685
    mul-float v6, v6, v14

    .line 686
    .line 687
    float-to-double v11, v11

    .line 688
    invoke-static {v11, v12}, Ljava/lang/Math;->sin(D)D

    .line 689
    .line 690
    .line 691
    move-result-wide v14

    .line 692
    double-to-float v5, v14

    .line 693
    iput v5, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->Q:F

    .line 694
    .line 695
    invoke-static {v11, v12}, Ljava/lang/Math;->cos(D)D

    .line 696
    .line 697
    .line 698
    move-result-wide v11

    .line 699
    double-to-float v5, v11

    .line 700
    iput v5, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->R:F

    .line 701
    .line 702
    float-to-double v5, v6

    .line 703
    invoke-static {v5, v6}, Ljava/lang/Math;->sin(D)D

    .line 704
    .line 705
    .line 706
    move-result-wide v11

    .line 707
    double-to-float v11, v11

    .line 708
    iput v11, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->S:F

    .line 709
    .line 710
    invoke-static {v5, v6}, Ljava/lang/Math;->cos(D)D

    .line 711
    .line 712
    .line 713
    move-result-wide v5

    .line 714
    double-to-float v5, v5

    .line 715
    iput v5, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->T:F

    .line 716
    .line 717
    const-wide/16 v5, 0x3c

    .line 718
    .line 719
    div-long v11, v21, v5

    .line 720
    .line 721
    iget-wide v5, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->U:J

    .line 722
    .line 723
    cmp-long v14, v11, v5

    .line 724
    .line 725
    if-nez v14, :cond_1b

    .line 726
    .line 727
    iget-object v5, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->V:Ljava/lang/String;

    .line 728
    .line 729
    invoke-virtual {v10}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    .line 730
    .line 731
    .line 732
    move-result-object v6

    .line 733
    invoke-static {v5, v6}, LI4/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 734
    .line 735
    .line 736
    move-result v5

    .line 737
    if-eqz v5, :cond_1b

    .line 738
    .line 739
    iget-object v5, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->W:Ljava/lang/String;

    .line 740
    .line 741
    invoke-virtual {v13}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    .line 742
    .line 743
    .line 744
    move-result-object v6

    .line 745
    invoke-static {v5, v6}, LI4/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 746
    .line 747
    .line 748
    move-result v5

    .line 749
    if-nez v5, :cond_21

    .line 750
    .line 751
    :cond_1b
    invoke-virtual {v10}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    .line 752
    .line 753
    .line 754
    move-result-object v5

    .line 755
    invoke-virtual {v13}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    .line 756
    .line 757
    .line 758
    move-result-object v6

    .line 759
    invoke-static {v5, v6}, LI4/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 760
    .line 761
    .line 762
    move-result v5

    .line 763
    if-eqz v5, :cond_1c

    .line 764
    .line 765
    const-string v2, "0"

    .line 766
    .line 767
    goto :goto_15

    .line 768
    :cond_1c
    invoke-virtual {v10, v2, v3}, Ljava/util/TimeZone;->getOffset(J)I

    .line 769
    .line 770
    .line 771
    move-result v5

    .line 772
    invoke-virtual {v13, v2, v3}, Ljava/util/TimeZone;->getOffset(J)I

    .line 773
    .line 774
    .line 775
    move-result v2

    .line 776
    sub-int/2addr v5, v2

    .line 777
    const v2, 0x36ee80

    .line 778
    .line 779
    .line 780
    div-int v2, v5, v2

    .line 781
    .line 782
    const v3, 0xea60

    .line 783
    .line 784
    .line 785
    div-int v3, v5, v3

    .line 786
    .line 787
    const/16 v18, 0x3c

    .line 788
    .line 789
    rem-int/lit8 v3, v3, 0x3c

    .line 790
    .line 791
    invoke-static {v3}, Ljava/lang/Math;->abs(I)I

    .line 792
    .line 793
    .line 794
    move-result v3

    .line 795
    const-string v6, "+"

    .line 796
    .line 797
    if-nez v3, :cond_1e

    .line 798
    .line 799
    if-lez v2, :cond_1d

    .line 800
    .line 801
    invoke-static {v2, v6}, Lcom/google/android/gms/internal/ads/Up;->j(ILjava/lang/String;)Ljava/lang/String;

    .line 802
    .line 803
    .line 804
    move-result-object v2

    .line 805
    goto :goto_15

    .line 806
    :cond_1d
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 807
    .line 808
    .line 809
    move-result-object v2

    .line 810
    goto :goto_15

    .line 811
    :cond_1e
    if-ltz v5, :cond_1f

    .line 812
    .line 813
    goto :goto_14

    .line 814
    :cond_1f
    const-string v6, "-"

    .line 815
    .line 816
    :goto_14
    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    .line 817
    .line 818
    .line 819
    move-result v2

    .line 820
    div-int/lit8 v3, v3, 0x6

    .line 821
    .line 822
    new-instance v5, Ljava/lang/StringBuilder;

    .line 823
    .line 824
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 825
    .line 826
    .line 827
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 828
    .line 829
    .line 830
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 831
    .line 832
    .line 833
    const-string v2, "."

    .line 834
    .line 835
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 836
    .line 837
    .line 838
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 839
    .line 840
    .line 841
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 842
    .line 843
    .line 844
    move-result-object v2

    .line 845
    :goto_15
    iput-object v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->a0:Ljava/lang/String;

    .line 846
    .line 847
    iput-wide v11, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->U:J

    .line 848
    .line 849
    invoke-virtual {v10}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    .line 850
    .line 851
    .line 852
    move-result-object v2

    .line 853
    iput-object v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->V:Ljava/lang/String;

    .line 854
    .line 855
    invoke-virtual {v13}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    .line 856
    .line 857
    .line 858
    move-result-object v2

    .line 859
    iput-object v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->W:Ljava/lang/String;

    .line 860
    .line 861
    goto :goto_16

    .line 862
    :cond_20
    move/from16 v19, v5

    .line 863
    .line 864
    move/from16 v20, v6

    .line 865
    .line 866
    :cond_21
    :goto_16
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->d()Z

    .line 867
    .line 868
    .line 869
    move-result v6

    .line 870
    iget v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->o0:F

    .line 871
    .line 872
    iget-object v3, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->H:Landroid/graphics/Paint;

    .line 873
    .line 874
    iget-object v5, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->F:Landroid/graphics/Paint;

    .line 875
    .line 876
    iget-object v10, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->E:Landroid/graphics/Paint;

    .line 877
    .line 878
    iget-object v11, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->D:Landroid/graphics/Paint;

    .line 879
    .line 880
    iget-object v12, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->C:Landroid/graphics/Paint;

    .line 881
    .line 882
    iget-object v13, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->B:Landroid/graphics/Paint;

    .line 883
    .line 884
    iget-object v14, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->A:Landroid/graphics/Paint;

    .line 885
    .line 886
    cmpg-float v2, v2, v4

    .line 887
    .line 888
    if-nez v2, :cond_22

    .line 889
    .line 890
    const v18, 0x3c75c28f    # 0.015f

    .line 891
    .line 892
    .line 893
    goto/16 :goto_17

    .line 894
    .line 895
    :cond_22
    iput v4, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->o0:F

    .line 896
    .line 897
    const v2, 0x3dcccccd    # 0.1f

    .line 898
    .line 899
    .line 900
    mul-float v2, v2, v4

    .line 901
    .line 902
    invoke-virtual {v14, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 903
    .line 904
    .line 905
    iget-object v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->J:Landroid/graphics/Paint$FontMetrics;

    .line 906
    .line 907
    invoke-virtual {v14, v2}, Landroid/graphics/Paint;->getFontMetrics(Landroid/graphics/Paint$FontMetrics;)F

    .line 908
    .line 909
    .line 910
    const v18, 0x3c75c28f    # 0.015f

    .line 911
    .line 912
    .line 913
    iget v15, v2, Landroid/graphics/Paint$FontMetrics;->ascent:F

    .line 914
    .line 915
    move/from16 v21, v15

    .line 916
    .line 917
    iget v15, v2, Landroid/graphics/Paint$FontMetrics;->descent:F

    .line 918
    .line 919
    add-float v15, v21, v15

    .line 920
    .line 921
    mul-float v15, v15, v16

    .line 922
    .line 923
    iput v15, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->p0:F

    .line 924
    .line 925
    const v15, 0x3d9374bc    # 0.072f

    .line 926
    .line 927
    .line 928
    mul-float v15, v15, v4

    .line 929
    .line 930
    invoke-virtual {v13, v15}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 931
    .line 932
    .line 933
    invoke-virtual {v13, v2}, Landroid/graphics/Paint;->getFontMetrics(Landroid/graphics/Paint$FontMetrics;)F

    .line 934
    .line 935
    .line 936
    iget v15, v2, Landroid/graphics/Paint$FontMetrics;->ascent:F

    .line 937
    .line 938
    move/from16 v21, v15

    .line 939
    .line 940
    iget v15, v2, Landroid/graphics/Paint$FontMetrics;->descent:F

    .line 941
    .line 942
    add-float v15, v21, v15

    .line 943
    .line 944
    mul-float v15, v15, v16

    .line 945
    .line 946
    iput v15, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->q0:F

    .line 947
    .line 948
    const v15, 0x3da7ef9e    # 0.082f

    .line 949
    .line 950
    .line 951
    mul-float v15, v15, v4

    .line 952
    .line 953
    invoke-virtual {v12, v15}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 954
    .line 955
    .line 956
    invoke-virtual {v12, v2}, Landroid/graphics/Paint;->getFontMetrics(Landroid/graphics/Paint$FontMetrics;)F

    .line 957
    .line 958
    .line 959
    iget v15, v2, Landroid/graphics/Paint$FontMetrics;->ascent:F

    .line 960
    .line 961
    iget v2, v2, Landroid/graphics/Paint$FontMetrics;->descent:F

    .line 962
    .line 963
    add-float/2addr v15, v2

    .line 964
    mul-float v15, v15, v16

    .line 965
    .line 966
    iput v15, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->r0:F

    .line 967
    .line 968
    mul-float v15, v4, v18

    .line 969
    .line 970
    const/high16 v2, 0x3fc00000    # 1.5f

    .line 971
    .line 972
    invoke-static {v2, v15}, Ljava/lang/Math;->max(FF)F

    .line 973
    .line 974
    .line 975
    move-result v15

    .line 976
    invoke-virtual {v11, v15}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 977
    .line 978
    .line 979
    const v15, 0x3d1374bc    # 0.036f

    .line 980
    .line 981
    .line 982
    mul-float v15, v15, v4

    .line 983
    .line 984
    const/high16 v2, 0x40400000    # 3.0f

    .line 985
    .line 986
    invoke-static {v2, v15}, Ljava/lang/Math;->max(FF)F

    .line 987
    .line 988
    .line 989
    move-result v2

    .line 990
    invoke-virtual {v10, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 991
    .line 992
    .line 993
    const v2, 0x3c1ba5e3    # 0.0095f

    .line 994
    .line 995
    .line 996
    mul-float v2, v2, v4

    .line 997
    .line 998
    const v15, 0x3f99999a    # 1.2f

    .line 999
    .line 1000
    .line 1001
    invoke-static {v15, v2}, Ljava/lang/Math;->max(FF)F

    .line 1002
    .line 1003
    .line 1004
    move-result v2

    .line 1005
    invoke-virtual {v5, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 1006
    .line 1007
    .line 1008
    const v2, 0x3c83126f    # 0.016f

    .line 1009
    .line 1010
    .line 1011
    mul-float v2, v2, v4

    .line 1012
    .line 1013
    const/high16 v15, 0x3fc00000    # 1.5f

    .line 1014
    .line 1015
    invoke-static {v15, v2}, Ljava/lang/Math;->max(FF)F

    .line 1016
    .line 1017
    .line 1018
    move-result v2

    .line 1019
    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 1020
    .line 1021
    .line 1022
    :goto_17
    iget-object v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->n0:Ljava/lang/Boolean;

    .line 1023
    .line 1024
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1025
    .line 1026
    .line 1027
    move-result-object v15

    .line 1028
    invoke-static {v2, v15}, LI4/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1029
    .line 1030
    .line 1031
    move-result v2

    .line 1032
    if-eqz v2, :cond_23

    .line 1033
    .line 1034
    iget v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->m0:F

    .line 1035
    .line 1036
    cmpg-float v2, v2, v4

    .line 1037
    .line 1038
    if-nez v2, :cond_23

    .line 1039
    .line 1040
    move/from16 v18, v4

    .line 1041
    .line 1042
    move/from16 v16, v6

    .line 1043
    .line 1044
    move/from16 v21, v9

    .line 1045
    .line 1046
    goto :goto_19

    .line 1047
    :cond_23
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1048
    .line 1049
    .line 1050
    move-result-object v2

    .line 1051
    iput-object v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->n0:Ljava/lang/Boolean;

    .line 1052
    .line 1053
    iput v4, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->m0:F

    .line 1054
    .line 1055
    const/high16 v2, 0x3f800000    # 1.0f

    .line 1056
    .line 1057
    if-eqz v6, :cond_24

    .line 1058
    .line 1059
    mul-float v15, v4, v18

    .line 1060
    .line 1061
    invoke-static {v2, v15}, Ljava/lang/Math;->max(FF)F

    .line 1062
    .line 1063
    .line 1064
    move-result v15

    .line 1065
    const v16, 0x3c03126f    # 0.008f

    .line 1066
    .line 1067
    .line 1068
    move/from16 v18, v4

    .line 1069
    .line 1070
    mul-float v4, v18, v16

    .line 1071
    .line 1072
    invoke-static {v2, v4}, Ljava/lang/Math;->max(FF)F

    .line 1073
    .line 1074
    .line 1075
    move-result v2

    .line 1076
    const/high16 v4, 0x66000000

    .line 1077
    .line 1078
    const/high16 v16, 0x55000000

    .line 1079
    .line 1080
    const/high16 v0, 0x55000000

    .line 1081
    .line 1082
    goto :goto_18

    .line 1083
    :cond_24
    move/from16 v18, v4

    .line 1084
    .line 1085
    const v4, 0x3c449ba6    # 0.012f

    .line 1086
    .line 1087
    .line 1088
    mul-float v4, v4, v18

    .line 1089
    .line 1090
    invoke-static {v2, v4}, Ljava/lang/Math;->max(FF)F

    .line 1091
    .line 1092
    .line 1093
    move-result v15

    .line 1094
    const v4, 0x3bc49ba6    # 0.006f

    .line 1095
    .line 1096
    .line 1097
    mul-float v4, v4, v18

    .line 1098
    .line 1099
    invoke-static {v2, v4}, Ljava/lang/Math;->max(FF)F

    .line 1100
    .line 1101
    .line 1102
    move-result v2

    .line 1103
    const/high16 v4, 0x40000000    # 2.0f

    .line 1104
    .line 1105
    const/high16 v16, 0x33000000

    .line 1106
    .line 1107
    const/high16 v0, 0x33000000

    .line 1108
    .line 1109
    :goto_18
    const v16, 0x3e99999a    # 0.3f

    .line 1110
    .line 1111
    .line 1112
    move/from16 v21, v9

    .line 1113
    .line 1114
    mul-float v9, v15, v16

    .line 1115
    .line 1116
    move/from16 v16, v6

    .line 1117
    .line 1118
    const/4 v6, 0x0

    .line 1119
    invoke-virtual {v14, v9, v6, v2, v4}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 1120
    .line 1121
    .line 1122
    invoke-virtual {v13, v9, v6, v2, v4}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 1123
    .line 1124
    .line 1125
    invoke-virtual {v12, v9, v6, v2, v4}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 1126
    .line 1127
    .line 1128
    invoke-virtual {v11, v15, v6, v2, v4}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 1129
    .line 1130
    .line 1131
    invoke-virtual {v10, v15, v6, v2, v4}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 1132
    .line 1133
    .line 1134
    invoke-virtual {v5, v15, v6, v2, v0}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 1135
    .line 1136
    .line 1137
    invoke-virtual {v3, v15, v6, v2, v4}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 1138
    .line 1139
    .line 1140
    :goto_19
    iget-object v9, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->E0:Landroid/graphics/RenderNode;

    .line 1141
    .line 1142
    iget-object v10, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->s0:Landroid/graphics/RenderNode;

    .line 1143
    .line 1144
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1145
    .line 1146
    const/16 v2, 0x1d

    .line 1147
    .line 1148
    if-lt v0, v2, :cond_28

    .line 1149
    .line 1150
    if-eqz v9, :cond_28

    .line 1151
    .line 1152
    if-eqz v10, :cond_28

    .line 1153
    .line 1154
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    .line 1155
    .line 1156
    .line 1157
    move-result v0

    .line 1158
    if-eqz v0, :cond_28

    .line 1159
    .line 1160
    invoke-static {v10}, La5/a;->q(Landroid/graphics/RenderNode;)Z

    .line 1161
    .line 1162
    .line 1163
    move-result v0

    .line 1164
    const-string v11, "beginRecording(...)"

    .line 1165
    .line 1166
    if-eqz v0, :cond_25

    .line 1167
    .line 1168
    iget v0, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->t0:I

    .line 1169
    .line 1170
    if-ne v0, v7, :cond_25

    .line 1171
    .line 1172
    iget v0, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->u0:I

    .line 1173
    .line 1174
    if-ne v0, v8, :cond_25

    .line 1175
    .line 1176
    iget-wide v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->v0:J

    .line 1177
    .line 1178
    iget-wide v4, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->U:J

    .line 1179
    .line 1180
    cmp-long v0, v2, v4

    .line 1181
    .line 1182
    if-nez v0, :cond_25

    .line 1183
    .line 1184
    iget v0, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->w0:I

    .line 1185
    .line 1186
    iget v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->k0:I

    .line 1187
    .line 1188
    if-ne v0, v2, :cond_25

    .line 1189
    .line 1190
    iget v0, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->x0:I

    .line 1191
    .line 1192
    iget v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->l0:I

    .line 1193
    .line 1194
    if-ne v0, v2, :cond_25

    .line 1195
    .line 1196
    iget v0, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->y0:I

    .line 1197
    .line 1198
    iget v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->i0:I

    .line 1199
    .line 1200
    if-ne v0, v2, :cond_25

    .line 1201
    .line 1202
    iget v0, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->z0:I

    .line 1203
    .line 1204
    iget v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->j0:I

    .line 1205
    .line 1206
    if-ne v0, v2, :cond_25

    .line 1207
    .line 1208
    iget-boolean v0, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->A0:Z

    .line 1209
    .line 1210
    move/from16 v6, v16

    .line 1211
    .line 1212
    if-ne v0, v6, :cond_26

    .line 1213
    .line 1214
    iget-object v0, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->B0:Ljava/lang/String;

    .line 1215
    .line 1216
    iget-object v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->q:Ljava/lang/String;

    .line 1217
    .line 1218
    invoke-static {v0, v2}, LI4/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1219
    .line 1220
    .line 1221
    move-result v0

    .line 1222
    if-eqz v0, :cond_26

    .line 1223
    .line 1224
    iget-object v0, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->C0:Ljava/lang/String;

    .line 1225
    .line 1226
    iget-object v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->a0:Ljava/lang/String;

    .line 1227
    .line 1228
    invoke-static {v0, v2}, LI4/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1229
    .line 1230
    .line 1231
    move-result v0

    .line 1232
    if-eqz v0, :cond_26

    .line 1233
    .line 1234
    iget v0, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->D0:F

    .line 1235
    .line 1236
    cmpg-float v0, v0, v21

    .line 1237
    .line 1238
    if-nez v0, :cond_26

    .line 1239
    .line 1240
    move/from16 v3, v18

    .line 1241
    .line 1242
    move/from16 v5, v19

    .line 1243
    .line 1244
    move/from16 v4, v20

    .line 1245
    .line 1246
    move/from16 v0, v21

    .line 1247
    .line 1248
    goto :goto_1a

    .line 1249
    :cond_25
    move/from16 v6, v16

    .line 1250
    .line 1251
    :cond_26
    invoke-static {v10, v7, v8}, La5/a;->l(Landroid/graphics/RenderNode;II)V

    .line 1252
    .line 1253
    .line 1254
    invoke-static {v10, v7, v8}, Lcom/anagh/openliquid/internal/h0;->b(Landroid/graphics/RenderNode;II)Landroid/graphics/RecordingCanvas;

    .line 1255
    .line 1256
    .line 1257
    move-result-object v2

    .line 1258
    invoke-static {v2, v11}, LI4/d;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1259
    .line 1260
    .line 1261
    move/from16 v3, v18

    .line 1262
    .line 1263
    move/from16 v5, v19

    .line 1264
    .line 1265
    move/from16 v4, v20

    .line 1266
    .line 1267
    :try_start_0
    invoke-virtual/range {v1 .. v6}, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->c(Landroid/graphics/Canvas;FFFZ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 1268
    .line 1269
    .line 1270
    invoke-static {v10}, Lcom/anagh/openliquid/internal/h0;->q(Landroid/graphics/RenderNode;)V

    .line 1271
    .line 1272
    .line 1273
    iput v7, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->t0:I

    .line 1274
    .line 1275
    iput v8, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->u0:I

    .line 1276
    .line 1277
    iget-wide v12, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->U:J

    .line 1278
    .line 1279
    iput-wide v12, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->v0:J

    .line 1280
    .line 1281
    iget v0, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->k0:I

    .line 1282
    .line 1283
    iput v0, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->w0:I

    .line 1284
    .line 1285
    iget v0, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->l0:I

    .line 1286
    .line 1287
    iput v0, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->x0:I

    .line 1288
    .line 1289
    iget v0, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->i0:I

    .line 1290
    .line 1291
    iput v0, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->y0:I

    .line 1292
    .line 1293
    iget v0, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->j0:I

    .line 1294
    .line 1295
    iput v0, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->z0:I

    .line 1296
    .line 1297
    iput-boolean v6, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->A0:Z

    .line 1298
    .line 1299
    iget-object v0, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->q:Ljava/lang/String;

    .line 1300
    .line 1301
    iput-object v0, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->B0:Ljava/lang/String;

    .line 1302
    .line 1303
    iget-object v0, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->a0:Ljava/lang/String;

    .line 1304
    .line 1305
    iput-object v0, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->C0:Ljava/lang/String;

    .line 1306
    .line 1307
    move/from16 v0, v21

    .line 1308
    .line 1309
    iput v0, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->D0:F

    .line 1310
    .line 1311
    :goto_1a
    invoke-static {v9}, La5/a;->q(Landroid/graphics/RenderNode;)Z

    .line 1312
    .line 1313
    .line 1314
    move-result v2

    .line 1315
    if-eqz v2, :cond_27

    .line 1316
    .line 1317
    iget v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->F0:I

    .line 1318
    .line 1319
    if-ne v2, v7, :cond_27

    .line 1320
    .line 1321
    iget v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->G0:I

    .line 1322
    .line 1323
    if-ne v2, v8, :cond_27

    .line 1324
    .line 1325
    iget-wide v12, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->H0:J

    .line 1326
    .line 1327
    iget-wide v14, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->O:J

    .line 1328
    .line 1329
    cmp-long v2, v12, v14

    .line 1330
    .line 1331
    if-nez v2, :cond_27

    .line 1332
    .line 1333
    iget v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->I0:I

    .line 1334
    .line 1335
    iget v12, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->k0:I

    .line 1336
    .line 1337
    if-ne v2, v12, :cond_27

    .line 1338
    .line 1339
    iget v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->J0:I

    .line 1340
    .line 1341
    iget v12, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->l0:I

    .line 1342
    .line 1343
    if-ne v2, v12, :cond_27

    .line 1344
    .line 1345
    iget v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->K0:I

    .line 1346
    .line 1347
    iget v12, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->i0:I

    .line 1348
    .line 1349
    if-ne v2, v12, :cond_27

    .line 1350
    .line 1351
    iget v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->L0:I

    .line 1352
    .line 1353
    iget v12, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->j0:I

    .line 1354
    .line 1355
    if-ne v2, v12, :cond_27

    .line 1356
    .line 1357
    iget-boolean v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->M0:Z

    .line 1358
    .line 1359
    if-ne v2, v6, :cond_27

    .line 1360
    .line 1361
    iget-object v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->N0:Ljava/lang/String;

    .line 1362
    .line 1363
    iget-object v12, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->q:Ljava/lang/String;

    .line 1364
    .line 1365
    invoke-static {v2, v12}, LI4/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1366
    .line 1367
    .line 1368
    move-result v2

    .line 1369
    if-eqz v2, :cond_27

    .line 1370
    .line 1371
    iget-object v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->O0:Ljava/lang/String;

    .line 1372
    .line 1373
    iget-object v12, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->a0:Ljava/lang/String;

    .line 1374
    .line 1375
    invoke-static {v2, v12}, LI4/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1376
    .line 1377
    .line 1378
    move-result v2

    .line 1379
    if-eqz v2, :cond_27

    .line 1380
    .line 1381
    iget v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->P0:F

    .line 1382
    .line 1383
    cmpg-float v2, v2, v0

    .line 1384
    .line 1385
    if-nez v2, :cond_27

    .line 1386
    .line 1387
    :goto_1b
    move-object/from16 v2, p1

    .line 1388
    .line 1389
    goto :goto_1c

    .line 1390
    :cond_27
    invoke-static {v9, v7, v8}, La5/a;->l(Landroid/graphics/RenderNode;II)V

    .line 1391
    .line 1392
    .line 1393
    invoke-static {v9, v7, v8}, Lcom/anagh/openliquid/internal/h0;->b(Landroid/graphics/RenderNode;II)Landroid/graphics/RecordingCanvas;

    .line 1394
    .line 1395
    .line 1396
    move-result-object v2

    .line 1397
    invoke-static {v2, v11}, LI4/d;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1398
    .line 1399
    .line 1400
    :try_start_1
    invoke-static {v2, v10}, Lcom/anagh/openliquid/internal/h0;->j(Landroid/graphics/RecordingCanvas;Landroid/graphics/RenderNode;)V

    .line 1401
    .line 1402
    .line 1403
    invoke-virtual/range {v1 .. v6}, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->b(Landroid/graphics/Canvas;FFFZ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 1404
    .line 1405
    .line 1406
    invoke-static {v9}, Lcom/anagh/openliquid/internal/h0;->q(Landroid/graphics/RenderNode;)V

    .line 1407
    .line 1408
    .line 1409
    iput v7, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->F0:I

    .line 1410
    .line 1411
    iput v8, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->G0:I

    .line 1412
    .line 1413
    iget-wide v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->O:J

    .line 1414
    .line 1415
    iput-wide v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->H0:J

    .line 1416
    .line 1417
    iget v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->k0:I

    .line 1418
    .line 1419
    iput v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->I0:I

    .line 1420
    .line 1421
    iget v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->l0:I

    .line 1422
    .line 1423
    iput v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->J0:I

    .line 1424
    .line 1425
    iget v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->i0:I

    .line 1426
    .line 1427
    iput v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->K0:I

    .line 1428
    .line 1429
    iget v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->j0:I

    .line 1430
    .line 1431
    iput v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->L0:I

    .line 1432
    .line 1433
    iput-boolean v6, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->M0:Z

    .line 1434
    .line 1435
    iget-object v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->q:Ljava/lang/String;

    .line 1436
    .line 1437
    iput-object v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->N0:Ljava/lang/String;

    .line 1438
    .line 1439
    iget-object v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->a0:Ljava/lang/String;

    .line 1440
    .line 1441
    iput-object v2, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->O0:Ljava/lang/String;

    .line 1442
    .line 1443
    iput v0, v1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->P0:F

    .line 1444
    .line 1445
    goto :goto_1b

    .line 1446
    :goto_1c
    invoke-static {v2, v9}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 1447
    .line 1448
    .line 1449
    return-void

    .line 1450
    :catchall_0
    move-exception v0

    .line 1451
    invoke-static {v9}, Lcom/anagh/openliquid/internal/h0;->q(Landroid/graphics/RenderNode;)V

    .line 1452
    .line 1453
    .line 1454
    throw v0

    .line 1455
    :catchall_1
    move-exception v0

    .line 1456
    invoke-static {v10}, Lcom/anagh/openliquid/internal/h0;->q(Landroid/graphics/RenderNode;)V

    .line 1457
    .line 1458
    .line 1459
    throw v0

    .line 1460
    :cond_28
    move-object/from16 v2, p1

    .line 1461
    .line 1462
    move/from16 v6, v16

    .line 1463
    .line 1464
    move/from16 v3, v18

    .line 1465
    .line 1466
    move/from16 v5, v19

    .line 1467
    .line 1468
    move/from16 v4, v20

    .line 1469
    .line 1470
    invoke-virtual/range {v1 .. v6}, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->c(Landroid/graphics/Canvas;FFFZ)V

    .line 1471
    .line 1472
    .line 1473
    invoke-virtual/range {v1 .. v6}, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->b(Landroid/graphics/Canvas;FFFZ)V

    .line 1474
    .line 1475
    .line 1476
    :cond_29
    :goto_1d
    return-void
    .line 1477
    .line 1478
    .line 1479
    .line 1480
    .line 1481
    .line 1482
    .line 1483
    .line 1484
    .line 1485
    .line 1486
    .line 1487
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
    .line 1529
    .line 1530
    .line 1531
    .line 1532
    .line 1533
    .line 1534
    .line 1535
    .line 1536
    .line 1537
    .line 1538
    .line 1539
    .line 1540
    .line 1541
    .line 1542
    .line 1543
    .line 1544
    .line 1545
    .line 1546
    .line 1547
    .line 1548
    .line 1549
    .line 1550
    .line 1551
    .line 1552
    .line 1553
    .line 1554
    .line 1555
    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
    .line 1833
    .line 1834
    .line 1835
    .line 1836
    .line 1837
    .line 1838
    .line 1839
    .line 1840
    .line 1841
    .line 1842
    .line 1843
    .line 1844
    .line 1845
    .line 1846
    .line 1847
    .line 1848
    .line 1849
    .line 1850
    .line 1851
    .line 1852
    .line 1853
    .line 1854
    .line 1855
    .line 1856
    .line 1857
    .line 1858
    .line 1859
    .line 1860
    .line 1861
    .line 1862
    .line 1863
    .line 1864
    .line 1865
    .line 1866
    .line 1867
    .line 1868
    .line 1869
    .line 1870
    .line 1871
    .line 1872
    .line 1873
    .line 1874
    .line 1875
    .line 1876
    .line 1877
    .line 1878
    .line 1879
    .line 1880
    .line 1881
    .line 1882
    .line 1883
    .line 1884
    .line 1885
    .line 1886
    .line 1887
    .line 1888
    .line 1889
    .line 1890
    .line 1891
    .line 1892
    .line 1893
    .line 1894
    .line 1895
    .line 1896
    .line 1897
    .line 1898
    .line 1899
    .line 1900
    .line 1901
    .line 1902
    .line 1903
    .line 1904
    .line 1905
    .line 1906
    .line 1907
    .line 1908
    .line 1909
    .line 1910
    .line 1911
    .line 1912
    .line 1913
    .line 1914
    .line 1915
    .line 1916
    .line 1917
    .line 1918
    .line 1919
    .line 1920
    .line 1921
    .line 1922
    .line 1923
    .line 1924
    .line 1925
    .line 1926
    .line 1927
    .line 1928
    .line 1929
    .line 1930
    .line 1931
    .line 1932
    .line 1933
    .line 1934
    .line 1935
    .line 1936
    .line 1937
    .line 1938
    .line 1939
    .line 1940
    .line 1941
    .line 1942
    .line 1943
    .line 1944
    .line 1945
    .line 1946
    .line 1947
    .line 1948
    .line 1949
    .line 1950
    .line 1951
    .line 1952
    .line 1953
    .line 1954
    .line 1955
    .line 1956
    .line 1957
    .line 1958
    .line 1959
    .line 1960
    .line 1961
    .line 1962
    .line 1963
    .line 1964
    .line 1965
    .line 1966
    .line 1967
    .line 1968
    .line 1969
    .line 1970
    .line 1971
    .line 1972
    .line 1973
    .line 1974
    .line 1975
    .line 1976
    .line 1977
    .line 1978
    .line 1979
    .line 1980
    .line 1981
    .line 1982
    .line 1983
    .line 1984
    .line 1985
    .line 1986
    .line 1987
    .line 1988
    .line 1989
    .line 1990
    .line 1991
    .line 1992
    .line 1993
    .line 1994
    .line 1995
    .line 1996
    .line 1997
    .line 1998
    .line 1999
    .line 2000
    .line 2001
    .line 2002
    .line 2003
    .line 2004
    .line 2005
    .line 2006
    .line 2007
    .line 2008
    .line 2009
    .line 2010
    .line 2011
    .line 2012
    .line 2013
    .line 2014
    .line 2015
    .line 2016
    .line 2017
    .line 2018
    .line 2019
    .line 2020
    .line 2021
    .line 2022
    .line 2023
    .line 2024
    .line 2025
    .line 2026
    .line 2027
    .line 2028
    .line 2029
    .line 2030
    .line 2031
    .line 2032
    .line 2033
    .line 2034
    .line 2035
    .line 2036
    .line 2037
    .line 2038
    .line 2039
    .line 2040
    .line 2041
    .line 2042
    .line 2043
    .line 2044
    .line 2045
    .line 2046
    .line 2047
    .line 2048
    .line 2049
    .line 2050
    .line 2051
    .line 2052
    .line 2053
    .line 2054
    .line 2055
    .line 2056
    .line 2057
    .line 2058
    .line 2059
    .line 2060
    .line 2061
    .line 2062
    .line 2063
    .line 2064
    .line 2065
    .line 2066
    .line 2067
    .line 2068
    .line 2069
    .line 2070
    .line 2071
    .line 2072
    .line 2073
    .line 2074
    .line 2075
    .line 2076
    .line 2077
    .line 2078
    .line 2079
    .line 2080
    .line 2081
    .line 2082
    .line 2083
    .line 2084
    .line 2085
    .line 2086
    .line 2087
    .line 2088
    .line 2089
    .line 2090
    .line 2091
    .line 2092
    .line 2093
    .line 2094
    .line 2095
    .line 2096
    .line 2097
    .line 2098
    .line 2099
    .line 2100
    .line 2101
    .line 2102
    .line 2103
    .line 2104
    .line 2105
    .line 2106
    .line 2107
    .line 2108
    .line 2109
    .line 2110
    .line 2111
    .line 2112
    .line 2113
    .line 2114
    .line 2115
    .line 2116
    .line 2117
    .line 2118
    .line 2119
    .line 2120
    .line 2121
    .line 2122
    .line 2123
    .line 2124
    .line 2125
    .line 2126
    .line 2127
    .line 2128
    .line 2129
    .line 2130
    .line 2131
    .line 2132
    .line 2133
    .line 2134
    .line 2135
    .line 2136
    .line 2137
    .line 2138
    .line 2139
    .line 2140
    .line 2141
    .line 2142
    .line 2143
    .line 2144
    .line 2145
    .line 2146
    .line 2147
    .line 2148
    .line 2149
    .line 2150
    .line 2151
    .line 2152
    .line 2153
    .line 2154
    .line 2155
    .line 2156
    .line 2157
    .line 2158
    .line 2159
    .line 2160
    .line 2161
    .line 2162
    .line 2163
    .line 2164
    .line 2165
    .line 2166
    .line 2167
    .line 2168
    .line 2169
    .line 2170
    .line 2171
    .line 2172
    .line 2173
    .line 2174
    .line 2175
    .line 2176
    .line 2177
    .line 2178
    .line 2179
    .line 2180
    .line 2181
    .line 2182
    .line 2183
    .line 2184
    .line 2185
    .line 2186
    .line 2187
    .line 2188
    .line 2189
    .line 2190
    .line 2191
    .line 2192
    .line 2193
    .line 2194
    .line 2195
    .line 2196
    .line 2197
    .line 2198
    .line 2199
    .line 2200
    .line 2201
    .line 2202
    .line 2203
    .line 2204
    .line 2205
    .line 2206
    .line 2207
    .line 2208
    .line 2209
    .line 2210
    .line 2211
    .line 2212
    .line 2213
    .line 2214
    .line 2215
    .line 2216
    .line 2217
    .line 2218
    .line 2219
    .line 2220
    .line 2221
    .line 2222
    .line 2223
    .line 2224
    .line 2225
    .line 2226
    .line 2227
    .line 2228
    .line 2229
    .line 2230
    .line 2231
    .line 2232
    .line 2233
    .line 2234
    .line 2235
    .line 2236
    .line 2237
    .line 2238
    .line 2239
    .line 2240
    .line 2241
    .line 2242
    .line 2243
    .line 2244
    .line 2245
    .line 2246
    .line 2247
    .line 2248
    .line 2249
    .line 2250
    .line 2251
    .line 2252
    .line 2253
    .line 2254
    .line 2255
    .line 2256
    .line 2257
    .line 2258
    .line 2259
    .line 2260
    .line 2261
    .line 2262
    .line 2263
    .line 2264
    .line 2265
    .line 2266
    .line 2267
    .line 2268
    .line 2269
    .line 2270
    .line 2271
    .line 2272
    .line 2273
    .line 2274
    .line 2275
    .line 2276
    .line 2277
    .line 2278
    .line 2279
    .line 2280
    .line 2281
    .line 2282
    .line 2283
    .line 2284
    .line 2285
    .line 2286
    .line 2287
    .line 2288
    .line 2289
    .line 2290
    .line 2291
    .line 2292
    .line 2293
    .line 2294
    .line 2295
    .line 2296
    .line 2297
    .line 2298
    .line 2299
    .line 2300
    .line 2301
    .line 2302
    .line 2303
    .line 2304
    .line 2305
    .line 2306
    .line 2307
    .line 2308
    .line 2309
    .line 2310
    .line 2311
    .line 2312
    .line 2313
    .line 2314
    .line 2315
    .line 2316
    .line 2317
    .line 2318
    .line 2319
    .line 2320
    .line 2321
    .line 2322
    .line 2323
    .line 2324
    .line 2325
    .line 2326
    .line 2327
    .line 2328
    .line 2329
    .line 2330
    .line 2331
    .line 2332
    .line 2333
    .line 2334
    .line 2335
    .line 2336
    .line 2337
    .line 2338
    .line 2339
    .line 2340
    .line 2341
    .line 2342
    .line 2343
    .line 2344
    .line 2345
    .line 2346
    .line 2347
    .line 2348
    .line 2349
    .line 2350
    .line 2351
    .line 2352
    .line 2353
    .line 2354
    .line 2355
    .line 2356
    .line 2357
    .line 2358
    .line 2359
    .line 2360
    .line 2361
    .line 2362
    .line 2363
    .line 2364
    .line 2365
    .line 2366
    .line 2367
    .line 2368
    .line 2369
    .line 2370
    .line 2371
    .line 2372
    .line 2373
    .line 2374
    .line 2375
    .line 2376
    .line 2377
    .line 2378
    .line 2379
    .line 2380
    .line 2381
    .line 2382
    .line 2383
    .line 2384
    .line 2385
    .line 2386
    .line 2387
    .line 2388
    .line 2389
    .line 2390
    .line 2391
    .line 2392
    .line 2393
    .line 2394
    .line 2395
    .line 2396
    .line 2397
    .line 2398
    .line 2399
    .line 2400
    .line 2401
    .line 2402
    .line 2403
    .line 2404
    .line 2405
    .line 2406
    .line 2407
    .line 2408
    .line 2409
    .line 2410
    .line 2411
    .line 2412
    .line 2413
    .line 2414
    .line 2415
    .line 2416
    .line 2417
    .line 2418
    .line 2419
    .line 2420
    .line 2421
    .line 2422
    .line 2423
    .line 2424
    .line 2425
    .line 2426
    .line 2427
    .line 2428
    .line 2429
    .line 2430
    .line 2431
    .line 2432
    .line 2433
    .line 2434
    .line 2435
    .line 2436
    .line 2437
    .line 2438
    .line 2439
    .line 2440
    .line 2441
    .line 2442
    .line 2443
    .line 2444
    .line 2445
    .line 2446
    .line 2447
    .line 2448
    .line 2449
    .line 2450
    .line 2451
    .line 2452
    .line 2453
    .line 2454
    .line 2455
    .line 2456
    .line 2457
    .line 2458
    .line 2459
    .line 2460
    .line 2461
    .line 2462
    .line 2463
    .line 2464
    .line 2465
    .line 2466
    .line 2467
    .line 2468
    .line 2469
    .line 2470
    .line 2471
    .line 2472
    .line 2473
    .line 2474
    .line 2475
    .line 2476
    .line 2477
    .line 2478
    .line 2479
    .line 2480
    .line 2481
    .line 2482
    .line 2483
    .line 2484
    .line 2485
    .line 2486
    .line 2487
    .line 2488
    .line 2489
    .line 2490
    .line 2491
    .line 2492
    .line 2493
    .line 2494
    .line 2495
    .line 2496
    .line 2497
    .line 2498
    .line 2499
    .line 2500
    .line 2501
    .line 2502
    .line 2503
    .line 2504
    .line 2505
    .line 2506
    .line 2507
    .line 2508
    .line 2509
    .line 2510
    .line 2511
    .line 2512
    .line 2513
    .line 2514
    .line 2515
    .line 2516
    .line 2517
    .line 2518
    .line 2519
    .line 2520
    .line 2521
    .line 2522
    .line 2523
    .line 2524
    .line 2525
    .line 2526
    .line 2527
    .line 2528
    .line 2529
    .line 2530
    .line 2531
    .line 2532
    .line 2533
    .line 2534
    .line 2535
    .line 2536
    .line 2537
    .line 2538
    .line 2539
    .line 2540
    .line 2541
    .line 2542
    .line 2543
    .line 2544
    .line 2545
    .line 2546
    .line 2547
    .line 2548
    .line 2549
    .line 2550
    .line 2551
    .line 2552
    .line 2553
    .line 2554
    .line 2555
    .line 2556
    .line 2557
    .line 2558
    .line 2559
    .line 2560
    .line 2561
    .line 2562
    .line 2563
    .line 2564
    .line 2565
    .line 2566
    .line 2567
    .line 2568
    .line 2569
    .line 2570
    .line 2571
    .line 2572
    .line 2573
    .line 2574
    .line 2575
    .line 2576
    .line 2577
    .line 2578
    .line 2579
    .line 2580
    .line 2581
    .line 2582
    .line 2583
    .line 2584
    .line 2585
    .line 2586
    .line 2587
    .line 2588
    .line 2589
    .line 2590
    .line 2591
    .line 2592
    .line 2593
    .line 2594
    .line 2595
    .line 2596
    .line 2597
    .line 2598
    .line 2599
    .line 2600
    .line 2601
    .line 2602
    .line 2603
    .line 2604
    .line 2605
    .line 2606
    .line 2607
    .line 2608
    .line 2609
    .line 2610
    .line 2611
    .line 2612
    .line 2613
    .line 2614
    .line 2615
    .line 2616
    .line 2617
    .line 2618
    .line 2619
    .line 2620
    .line 2621
    .line 2622
    .line 2623
    .line 2624
    .line 2625
    .line 2626
    .line 2627
    .line 2628
    .line 2629
    .line 2630
    .line 2631
    .line 2632
    .line 2633
    .line 2634
    .line 2635
    .line 2636
    .line 2637
    .line 2638
    .line 2639
    .line 2640
    .line 2641
    .line 2642
    .line 2643
    .line 2644
    .line 2645
    .line 2646
    .line 2647
    .line 2648
    .line 2649
    .line 2650
    .line 2651
    .line 2652
    .line 2653
    .line 2654
    .line 2655
    .line 2656
    .line 2657
    .line 2658
    .line 2659
    .line 2660
    .line 2661
    .line 2662
    .line 2663
    .line 2664
    .line 2665
    .line 2666
    .line 2667
    .line 2668
    .line 2669
    .line 2670
    .line 2671
    .line 2672
    .line 2673
    .line 2674
    .line 2675
    .line 2676
    .line 2677
    .line 2678
    .line 2679
    .line 2680
    .line 2681
    .line 2682
    .line 2683
    .line 2684
    .line 2685
    .line 2686
    .line 2687
    .line 2688
    .line 2689
    .line 2690
    .line 2691
    .line 2692
    .line 2693
    .line 2694
    .line 2695
    .line 2696
    .line 2697
    .line 2698
    .line 2699
    .line 2700
    .line 2701
    .line 2702
    .line 2703
    .line 2704
    .line 2705
    .line 2706
    .line 2707
    .line 2708
    .line 2709
    .line 2710
    .line 2711
    .line 2712
    .line 2713
    .line 2714
    .line 2715
    .line 2716
    .line 2717
    .line 2718
    .line 2719
    .line 2720
    .line 2721
    .line 2722
    .line 2723
    .line 2724
    .line 2725
    .line 2726
    .line 2727
    .line 2728
    .line 2729
    .line 2730
    .line 2731
    .line 2732
    .line 2733
    .line 2734
    .line 2735
    .line 2736
    .line 2737
    .line 2738
    .line 2739
    .line 2740
    .line 2741
    .line 2742
    .line 2743
    .line 2744
    .line 2745
    .line 2746
    .line 2747
    .line 2748
    .line 2749
    .line 2750
    .line 2751
    .line 2752
    .line 2753
    .line 2754
    .line 2755
    .line 2756
    .line 2757
    .line 2758
    .line 2759
    .line 2760
    .line 2761
    .line 2762
    .line 2763
    .line 2764
    .line 2765
    .line 2766
    .line 2767
    .line 2768
    .line 2769
    .line 2770
    .line 2771
    .line 2772
    .line 2773
    .line 2774
    .line 2775
    .line 2776
    .line 2777
    .line 2778
    .line 2779
    .line 2780
    .line 2781
    .line 2782
    .line 2783
    .line 2784
    .line 2785
    .line 2786
    .line 2787
    .line 2788
    .line 2789
    .line 2790
    .line 2791
    .line 2792
    .line 2793
    .line 2794
    .line 2795
    .line 2796
    .line 2797
    .line 2798
    .line 2799
    .line 2800
    .line 2801
    .line 2802
    .line 2803
    .line 2804
    .line 2805
    .line 2806
    .line 2807
    .line 2808
    .line 2809
    .line 2810
    .line 2811
    .line 2812
    .line 2813
    .line 2814
    .line 2815
    .line 2816
    .line 2817
    .line 2818
    .line 2819
    .line 2820
    .line 2821
    .line 2822
    .line 2823
    .line 2824
    .line 2825
    .line 2826
    .line 2827
    .line 2828
    .line 2829
    .line 2830
    .line 2831
    .line 2832
    .line 2833
    .line 2834
    .line 2835
    .line 2836
    .line 2837
    .line 2838
    .line 2839
    .line 2840
    .line 2841
    .line 2842
    .line 2843
    .line 2844
    .line 2845
    .line 2846
    .line 2847
    .line 2848
    .line 2849
    .line 2850
    .line 2851
    .line 2852
    .line 2853
    .line 2854
    .line 2855
    .line 2856
    .line 2857
    .line 2858
    .line 2859
    .line 2860
    .line 2861
    .line 2862
    .line 2863
    .line 2864
    .line 2865
    .line 2866
    .line 2867
    .line 2868
    .line 2869
    .line 2870
    .line 2871
    .line 2872
    .line 2873
    .line 2874
    .line 2875
    .line 2876
    .line 2877
    .line 2878
    .line 2879
    .line 2880
    .line 2881
    .line 2882
    .line 2883
    .line 2884
    .line 2885
    .line 2886
    .line 2887
    .line 2888
    .line 2889
    .line 2890
    .line 2891
    .line 2892
    .line 2893
    .line 2894
    .line 2895
    .line 2896
    .line 2897
    .line 2898
    .line 2899
    .line 2900
    .line 2901
    .line 2902
    .line 2903
    .line 2904
    .line 2905
    .line 2906
    .line 2907
    .line 2908
    .line 2909
    .line 2910
    .line 2911
    .line 2912
    .line 2913
    .line 2914
    .line 2915
    .line 2916
    .line 2917
    .line 2918
    .line 2919
    .line 2920
    .line 2921
    .line 2922
    .line 2923
    .line 2924
    .line 2925
    .line 2926
    .line 2927
    .line 2928
    .line 2929
    .line 2930
    .line 2931
    .line 2932
    .line 2933
    .line 2934
    .line 2935
    .line 2936
    .line 2937
    .line 2938
    .line 2939
    .line 2940
    .line 2941
    .line 2942
    .line 2943
    .line 2944
    .line 2945
    .line 2946
    .line 2947
    .line 2948
    .line 2949
    .line 2950
    .line 2951
    .line 2952
    .line 2953
    .line 2954
    .line 2955
    .line 2956
    .line 2957
    .line 2958
    .line 2959
    .line 2960
    .line 2961
    .line 2962
    .line 2963
    .line 2964
    .line 2965
    .line 2966
    .line 2967
    .line 2968
    .line 2969
    .line 2970
    .line 2971
    .line 2972
    .line 2973
    .line 2974
    .line 2975
    .line 2976
    .line 2977
    .line 2978
    .line 2979
    .line 2980
    .line 2981
    .line 2982
    .line 2983
    .line 2984
    .line 2985
    .line 2986
    .line 2987
    .line 2988
    .line 2989
    .line 2990
    .line 2991
    .line 2992
    .line 2993
    .line 2994
    .line 2995
    .line 2996
    .line 2997
    .line 2998
    .line 2999
    .line 3000
    .line 3001
    .line 3002
    .line 3003
    .line 3004
    .line 3005
    .line 3006
    .line 3007
    .line 3008
    .line 3009
    .line 3010
    .line 3011
    .line 3012
    .line 3013
    .line 3014
    .line 3015
    .line 3016
    .line 3017
    .line 3018
    .line 3019
    .line 3020
    .line 3021
    .line 3022
    .line 3023
    .line 3024
    .line 3025
    .line 3026
    .line 3027
    .line 3028
    .line 3029
    .line 3030
    .line 3031
    .line 3032
    .line 3033
    .line 3034
    .line 3035
    .line 3036
    .line 3037
    .line 3038
    .line 3039
    .line 3040
    .line 3041
    .line 3042
    .line 3043
    .line 3044
    .line 3045
    .line 3046
    .line 3047
    .line 3048
    .line 3049
    .line 3050
    .line 3051
    .line 3052
    .line 3053
    .line 3054
    .line 3055
    .line 3056
    .line 3057
    .line 3058
    .line 3059
    .line 3060
    .line 3061
    .line 3062
    .line 3063
    .line 3064
    .line 3065
    .line 3066
    .line 3067
    .line 3068
    .line 3069
    .line 3070
    .line 3071
    .line 3072
    .line 3073
    .line 3074
    .line 3075
    .line 3076
    .line 3077
    .line 3078
    .line 3079
    .line 3080
    .line 3081
    .line 3082
    .line 3083
    .line 3084
    .line 3085
    .line 3086
    .line 3087
    .line 3088
    .line 3089
    .line 3090
    .line 3091
    .line 3092
    .line 3093
    .line 3094
    .line 3095
    .line 3096
    .line 3097
    .line 3098
    .line 3099
    .line 3100
    .line 3101
    .line 3102
    .line 3103
    .line 3104
    .line 3105
    .line 3106
    .line 3107
    .line 3108
    .line 3109
    .line 3110
    .line 3111
    .line 3112
.end method

.method public final onMeasure(II)V
    .locals 5

    .line 1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    const/high16 v4, 0x40000000    # 2.0f

    .line 18
    .line 19
    if-ne v0, v4, :cond_0

    .line 20
    .line 21
    if-ne v1, v4, :cond_0

    .line 22
    .line 23
    if-lez v2, :cond_0

    .line 24
    .line 25
    if-lez v3, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0, v2, v3}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    if-lez v2, :cond_1

    .line 32
    .line 33
    if-lez v3, :cond_1

    .line 34
    .line 35
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    if-lez v2, :cond_2

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    move v2, v3

    .line 44
    :goto_0
    if-lez v2, :cond_3

    .line 45
    .line 46
    invoke-virtual {p0, v2, v2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_3
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    .line 51
    .line 52
    .line 53
    return-void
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

.method public final onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    int-to-float p1, p1

    .line 5
    int-to-float p2, p2

    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->a(FF)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->invalidateOutline()V

    .line 10
    .line 11
    .line 12
    return-void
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
.end method

.method public final onVisibilityChanged(Landroid/view/View;I)V
    .locals 1

    .line 1
    const-string v0, "changedView"

    .line 2
    .line 3
    invoke-static {p1, v0}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Landroid/view/View;->onVisibilityChanged(Landroid/view/View;I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->f()V

    .line 10
    .line 11
    .line 12
    return-void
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

.method public final onWindowVisibilityChanged(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onWindowVisibilityChanged(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->f()V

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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final setCityCode(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->l:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {v0, p1}, LI4/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iput-object p1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->l:Ljava/lang/String;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->r:Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "getID(...)"

    .line 29
    .line 30
    invoke-static {v0, v1}, LI4/d;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sget-object v1, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->p0:LT1/j;

    .line 34
    .line 35
    invoke-static {p1, v0}, LT1/j;->q(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput-object p1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->q:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 42
    .line 43
    .line 44
    return-void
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

.method public final setCornerRadius(F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->k:F

    .line 2
    .line 3
    cmpg-float v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iput p1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->k:F

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->f0:Z

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->invalidateOutline()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 17
    .line 18
    .line 19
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

.method public final setCustomColor(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->p:I

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->o:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iput p1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->p:I

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->o:Z

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    iput-object p1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->g0:LD3/b;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->invalidateOutline()V

    .line 22
    .line 23
    .line 24
    return-void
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

.method public final setThemeColor(LD3/b;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->n:LD3/b;

    .line 7
    .line 8
    if-ne v0, p1, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iput-object p1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->n:LD3/b;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 14
    .line 15
    .line 16
    return-void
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

.method public final setTimeZoneId(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->m:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {v0, p1}, LI4/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iput-object p1, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->m:Ljava/lang/String;

    .line 16
    .line 17
    const-wide/16 v0, -0x1

    .line 18
    .line 19
    iput-wide v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->O:J

    .line 20
    .line 21
    iput-wide v0, p0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->U:J

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 24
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
