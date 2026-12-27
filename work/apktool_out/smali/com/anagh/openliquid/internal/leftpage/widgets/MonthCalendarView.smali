.class public Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;
.super Landroid/view/View;
.source "SourceFile"


# static fields
.field public static final S:[Ljava/lang/String;


# instance fields
.field public A:I

.field public B:I

.field public C:I

.field public D:I

.field public E:I

.field public F:I

.field public G:I

.field public final H:F

.field public I:F

.field public J:F

.field public K:F

.field public L:F

.field public M:F

.field public N:F

.field public O:F

.field public P:F

.field public Q:F

.field public R:F

.field public final k:Landroid/graphics/Paint;

.field public final l:Landroid/graphics/Paint;

.field public final m:Landroid/graphics/Paint;

.field public final n:Landroid/graphics/Paint;

.field public final o:Landroid/graphics/Paint;

.field public final p:Landroid/graphics/Paint;

.field public final q:Landroid/graphics/Paint$FontMetrics;

.field public final r:Ljava/util/Calendar;

.field public final s:[Z

.field public final t:[Ljava/lang/String;

.field public u:Ljava/lang/String;

.field public v:Ljava/util/Locale;

.field public w:I

.field public x:I

.field public y:I

.field public z:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    new-array v0, v0, [Ljava/lang/String;

    .line 4
    .line 5
    sput-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->S:[Ljava/lang/String;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    :goto_0
    const/16 v1, 0x1f

    .line 9
    .line 10
    if-gt v0, v1, :cond_0

    .line 11
    .line 12
    sget-object v1, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->S:[Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {v0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    aput-object v2, v1, v0

    .line 19
    .line 20
    add-int/lit8 v0, v0, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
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

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    .line 4
    .line 5
    new-instance p2, Landroid/graphics/Paint;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {p2, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->k:Landroid/graphics/Paint;

    .line 12
    .line 13
    new-instance v2, Landroid/graphics/Paint;

    .line 14
    .line 15
    invoke-direct {v2, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->l:Landroid/graphics/Paint;

    .line 19
    .line 20
    new-instance v3, Landroid/graphics/Paint;

    .line 21
    .line 22
    invoke-direct {v3, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 23
    .line 24
    .line 25
    iput-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->m:Landroid/graphics/Paint;

    .line 26
    .line 27
    new-instance v4, Landroid/graphics/Paint;

    .line 28
    .line 29
    invoke-direct {v4, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 30
    .line 31
    .line 32
    iput-object v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->n:Landroid/graphics/Paint;

    .line 33
    .line 34
    new-instance v5, Landroid/graphics/Paint;

    .line 35
    .line 36
    invoke-direct {v5, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 37
    .line 38
    .line 39
    iput-object v5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->o:Landroid/graphics/Paint;

    .line 40
    .line 41
    new-instance v6, Landroid/graphics/Paint;

    .line 42
    .line 43
    invoke-direct {v6, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 44
    .line 45
    .line 46
    iput-object v6, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->p:Landroid/graphics/Paint;

    .line 47
    .line 48
    new-instance v7, Landroid/graphics/Paint$FontMetrics;

    .line 49
    .line 50
    invoke-direct {v7}, Landroid/graphics/Paint$FontMetrics;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object v7, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->q:Landroid/graphics/Paint$FontMetrics;

    .line 54
    .line 55
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    iput-object v7, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->r:Ljava/util/Calendar;

    .line 60
    .line 61
    const/16 v7, 0x20

    .line 62
    .line 63
    new-array v7, v7, [Z

    .line 64
    .line 65
    iput-object v7, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->s:[Z

    .line 66
    .line 67
    const/4 v7, 0x7

    .line 68
    new-array v7, v7, [Ljava/lang/String;

    .line 69
    .line 70
    iput-object v7, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->t:[Ljava/lang/String;

    .line 71
    .line 72
    const-string v7, ""

    .line 73
    .line 74
    iput-object v7, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->u:Ljava/lang/String;

    .line 75
    .line 76
    const/4 v7, -0x1

    .line 77
    iput v7, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->w:I

    .line 78
    .line 79
    iput v7, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->x:I

    .line 80
    .line 81
    iput v7, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->y:I

    .line 82
    .line 83
    iput v7, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->z:I

    .line 84
    .line 85
    const/16 v8, 0x1e

    .line 86
    .line 87
    iput v8, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->A:I

    .line 88
    .line 89
    iput v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->B:I

    .line 90
    .line 91
    const/4 v0, 0x6

    .line 92
    iput v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->C:I

    .line 93
    .line 94
    const/high16 v0, -0x1000000

    .line 95
    .line 96
    iput v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->D:I

    .line 97
    .line 98
    const v0, -0x71716d

    .line 99
    .line 100
    .line 101
    iput v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->E:I

    .line 102
    .line 103
    iput v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->G:I

    .line 104
    .line 105
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 114
    .line 115
    iput v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->H:F

    .line 116
    .line 117
    const v0, 0x7f060347

    .line 118
    .line 119
    .line 120
    invoke-static {p1, v0}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    iput v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->F:I

    .line 125
    .line 126
    const-string v0, "fonts/TextSemiBold.ttf"

    .line 127
    .line 128
    invoke-static {p1, v0}, Lw3/m0;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/Typeface;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    const-string v8, "fonts/TextMedium.otf"

    .line 133
    .line 134
    invoke-static {p1, v8}, Lw3/m0;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/Typeface;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 139
    .line 140
    .line 141
    iget v8, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->F:I

    .line 142
    .line 143
    invoke-virtual {p2, v8}, Landroid/graphics/Paint;->setColor(I)V

    .line 144
    .line 145
    .line 146
    sget-object v8, Landroid/graphics/Paint$Align;->LEFT:Landroid/graphics/Paint$Align;

    .line 147
    .line 148
    invoke-virtual {p2, v8}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 152
    .line 153
    .line 154
    iget p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->E:I

    .line 155
    .line 156
    invoke-virtual {v2, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 157
    .line 158
    .line 159
    sget-object p2, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 160
    .line 161
    invoke-virtual {v2, p2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v3, p1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 165
    .line 166
    .line 167
    iget p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->D:I

    .line 168
    .line 169
    invoke-virtual {v3, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v3, p2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v4, v0}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v4, v7}, Landroid/graphics/Paint;->setColor(I)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v4, p2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 182
    .line 183
    .line 184
    sget-object p1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 185
    .line 186
    invoke-virtual {v5, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 187
    .line 188
    .line 189
    iget p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->F:I

    .line 190
    .line 191
    invoke-virtual {v5, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v6, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 195
    .line 196
    .line 197
    iget p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->G:I

    .line 198
    .line 199
    invoke-virtual {v6, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 200
    .line 201
    .line 202
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    invoke-virtual {p1, v1}, Ljava/util/Calendar;->get(I)I

    .line 207
    .line 208
    .line 209
    move-result v3

    .line 210
    const/4 p2, 0x2

    .line 211
    invoke-virtual {p1, p2}, Ljava/util/Calendar;->get(I)I

    .line 212
    .line 213
    .line 214
    move-result v4

    .line 215
    const/4 p2, 0x5

    .line 216
    invoke-virtual {p1, p2}, Ljava/util/Calendar;->get(I)I

    .line 217
    .line 218
    .line 219
    move-result v5

    .line 220
    const/4 v6, 0x0

    .line 221
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 222
    .line 223
    .line 224
    move-result-object v7

    .line 225
    move-object v2, p0

    .line 226
    invoke-virtual/range {v2 .. v7}, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->b(III[ZLjava/util/Locale;)V

    .line 227
    .line 228
    .line 229
    return-void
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
.method public final a(II)V
    .locals 6

    .line 1
    if-lez p1, :cond_1

    .line 2
    .line 3
    if-gtz p2, :cond_0

    .line 4
    .line 5
    goto/16 :goto_0

    .line 6
    .line 7
    :cond_0
    int-to-float p1, p1

    .line 8
    const/high16 v0, 0x40e00000    # 7.0f

    .line 9
    .line 10
    div-float/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->I:F

    .line 12
    .line 13
    int-to-float p1, p2

    .line 14
    const p2, 0x3db43958    # 0.088f

    .line 15
    .line 16
    .line 17
    mul-float p2, p2, p1

    .line 18
    .line 19
    iget v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->H:F

    .line 20
    .line 21
    const/high16 v2, 0x41080000    # 8.5f

    .line 22
    .line 23
    mul-float v2, v2, v1

    .line 24
    .line 25
    const/high16 v3, 0x41400000    # 12.0f

    .line 26
    .line 27
    mul-float v1, v1, v3

    .line 28
    .line 29
    invoke-static {v1, p2}, Ljava/lang/Math;->min(FF)F

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    invoke-static {v2, p2}, Ljava/lang/Math;->max(FF)F

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->k:Landroid/graphics/Paint;

    .line 38
    .line 39
    invoke-virtual {v1, p2}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 40
    .line 41
    .line 42
    iget-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->q:Landroid/graphics/Paint$FontMetrics;

    .line 43
    .line 44
    invoke-virtual {v1, p2}, Landroid/graphics/Paint;->getFontMetrics(Landroid/graphics/Paint$FontMetrics;)F

    .line 45
    .line 46
    .line 47
    iget v1, p2, Landroid/graphics/Paint$FontMetrics;->descent:F

    .line 48
    .line 49
    iget v2, p2, Landroid/graphics/Paint$FontMetrics;->ascent:F

    .line 50
    .line 51
    sub-float/2addr v1, v2

    .line 52
    iget v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->H:F

    .line 53
    .line 54
    const/high16 v4, 0x40000000    # 2.0f

    .line 55
    .line 56
    mul-float v3, v3, v4

    .line 57
    .line 58
    add-float/2addr v3, v1

    .line 59
    neg-float v1, v2

    .line 60
    iput v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->K:F

    .line 61
    .line 62
    iget v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->I:F

    .line 63
    .line 64
    const v2, 0x3e23d70a    # 0.16f

    .line 65
    .line 66
    .line 67
    mul-float v2, v2, v1

    .line 68
    .line 69
    iput v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->L:F

    .line 70
    .line 71
    const v2, 0x3d8b4396    # 0.068f

    .line 72
    .line 73
    .line 74
    mul-float v2, v2, p1

    .line 75
    .line 76
    const v5, 0x3ee147ae    # 0.44f

    .line 77
    .line 78
    .line 79
    mul-float v1, v1, v5

    .line 80
    .line 81
    invoke-static {v2, v1}, Ljava/lang/Math;->min(FF)F

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    iget v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->H:F

    .line 86
    .line 87
    mul-float v0, v0, v2

    .line 88
    .line 89
    const/high16 v5, 0x41180000    # 9.5f

    .line 90
    .line 91
    mul-float v2, v2, v5

    .line 92
    .line 93
    invoke-static {v2, v1}, Ljava/lang/Math;->min(FF)F

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    invoke-static {v0, v1}, Ljava/lang/Math;->max(FF)F

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->l:Landroid/graphics/Paint;

    .line 102
    .line 103
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1, p2}, Landroid/graphics/Paint;->getFontMetrics(Landroid/graphics/Paint$FontMetrics;)F

    .line 107
    .line 108
    .line 109
    iget v0, p2, Landroid/graphics/Paint$FontMetrics;->descent:F

    .line 110
    .line 111
    iget v1, p2, Landroid/graphics/Paint$FontMetrics;->ascent:F

    .line 112
    .line 113
    sub-float/2addr v0, v1

    .line 114
    iget v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->H:F

    .line 115
    .line 116
    mul-float v2, v2, v4

    .line 117
    .line 118
    add-float/2addr v2, v0

    .line 119
    neg-float v0, v1

    .line 120
    add-float/2addr v0, v3

    .line 121
    iput v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->M:F

    .line 122
    .line 123
    add-float/2addr v3, v2

    .line 124
    iput v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->N:F

    .line 125
    .line 126
    const/high16 v0, 0x3f800000    # 1.0f

    .line 127
    .line 128
    sub-float/2addr p1, v3

    .line 129
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 130
    .line 131
    .line 132
    move-result p1

    .line 133
    const/4 v0, 0x5

    .line 134
    iget v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->C:I

    .line 135
    .line 136
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    int-to-float v0, v0

    .line 141
    div-float/2addr p1, v0

    .line 142
    iput p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->J:F

    .line 143
    .line 144
    iget v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->I:F

    .line 145
    .line 146
    const v1, 0x3ef5c28f    # 0.48f

    .line 147
    .line 148
    .line 149
    mul-float v0, v0, v1

    .line 150
    .line 151
    const v1, 0x3f051eb8    # 0.52f

    .line 152
    .line 153
    .line 154
    mul-float p1, p1, v1

    .line 155
    .line 156
    invoke-static {v0, p1}, Ljava/lang/Math;->min(FF)F

    .line 157
    .line 158
    .line 159
    move-result p1

    .line 160
    iget v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->H:F

    .line 161
    .line 162
    const/high16 v1, 0x40f00000    # 7.5f

    .line 163
    .line 164
    mul-float v1, v1, v0

    .line 165
    .line 166
    const/high16 v2, 0x41300000    # 11.0f

    .line 167
    .line 168
    mul-float v0, v0, v2

    .line 169
    .line 170
    invoke-static {v0, p1}, Ljava/lang/Math;->min(FF)F

    .line 171
    .line 172
    .line 173
    move-result p1

    .line 174
    invoke-static {v1, p1}, Ljava/lang/Math;->max(FF)F

    .line 175
    .line 176
    .line 177
    move-result p1

    .line 178
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->m:Landroid/graphics/Paint;

    .line 179
    .line 180
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v0, p2}, Landroid/graphics/Paint;->getFontMetrics(Landroid/graphics/Paint$FontMetrics;)F

    .line 184
    .line 185
    .line 186
    iget v0, p2, Landroid/graphics/Paint$FontMetrics;->ascent:F

    .line 187
    .line 188
    iget v1, p2, Landroid/graphics/Paint$FontMetrics;->descent:F

    .line 189
    .line 190
    add-float/2addr v0, v1

    .line 191
    neg-float v0, v0

    .line 192
    const/high16 v1, 0x3f000000    # 0.5f

    .line 193
    .line 194
    mul-float v0, v0, v1

    .line 195
    .line 196
    iput v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->O:F

    .line 197
    .line 198
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->n:Landroid/graphics/Paint;

    .line 199
    .line 200
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v0, p2}, Landroid/graphics/Paint;->getFontMetrics(Landroid/graphics/Paint$FontMetrics;)F

    .line 204
    .line 205
    .line 206
    iget p1, p2, Landroid/graphics/Paint$FontMetrics;->ascent:F

    .line 207
    .line 208
    iget p2, p2, Landroid/graphics/Paint$FontMetrics;->descent:F

    .line 209
    .line 210
    add-float/2addr p1, p2

    .line 211
    neg-float p1, p1

    .line 212
    mul-float p1, p1, v1

    .line 213
    .line 214
    iput p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->P:F

    .line 215
    .line 216
    iget p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->I:F

    .line 217
    .line 218
    const p2, 0x3eb851ec    # 0.36f

    .line 219
    .line 220
    .line 221
    mul-float p1, p1, p2

    .line 222
    .line 223
    iget p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->J:F

    .line 224
    .line 225
    const v0, 0x3ea8f5c3    # 0.33f

    .line 226
    .line 227
    .line 228
    mul-float p2, p2, v0

    .line 229
    .line 230
    invoke-static {p1, p2}, Ljava/lang/Math;->min(FF)F

    .line 231
    .line 232
    .line 233
    move-result p1

    .line 234
    iput p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->Q:F

    .line 235
    .line 236
    iget p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->J:F

    .line 237
    .line 238
    const p2, 0x3dae147b    # 0.085f

    .line 239
    .line 240
    .line 241
    mul-float p1, p1, p2

    .line 242
    .line 243
    iget p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->H:F

    .line 244
    .line 245
    const v0, 0x3f933333    # 1.15f

    .line 246
    .line 247
    .line 248
    mul-float v0, v0, p2

    .line 249
    .line 250
    const v1, 0x3ff33333    # 1.9f

    .line 251
    .line 252
    .line 253
    mul-float p2, p2, v1

    .line 254
    .line 255
    invoke-static {p2, p1}, Ljava/lang/Math;->min(FF)F

    .line 256
    .line 257
    .line 258
    move-result p1

    .line 259
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 260
    .line 261
    .line 262
    move-result p1

    .line 263
    iput p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->R:F

    .line 264
    .line 265
    return-void

    .line 266
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 267
    iput p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->I:F

    .line 268
    .line 269
    iput p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->J:F

    .line 270
    .line 271
    return-void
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

.method public final b(III[ZLjava/util/Locale;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v8, p3

    .line 4
    .line 5
    move-object/from16 v9, p4

    .line 6
    .line 7
    move-object/from16 v10, p5

    .line 8
    .line 9
    const/4 v6, 0x0

    .line 10
    const/4 v7, 0x0

    .line 11
    iget-object v1, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->r:Ljava/util/Calendar;

    .line 12
    .line 13
    const/4 v4, 0x1

    .line 14
    const/4 v5, 0x0

    .line 15
    move/from16 v2, p1

    .line 16
    .line 17
    move/from16 v3, p2

    .line 18
    .line 19
    invoke-virtual/range {v1 .. v7}, Ljava/util/Calendar;->set(IIIIII)V

    .line 20
    .line 21
    .line 22
    iget-object v1, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->r:Ljava/util/Calendar;

    .line 23
    .line 24
    const/16 v4, 0xe

    .line 25
    .line 26
    invoke-virtual {v1, v4, v5}, Ljava/util/Calendar;->set(II)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/util/Calendar;->getFirstDayOfWeek()I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    const/4 v6, 0x5

    .line 34
    invoke-virtual {v1, v6}, Ljava/util/Calendar;->getActualMaximum(I)I

    .line 35
    .line 36
    .line 37
    move-result v7

    .line 38
    const/4 v11, 0x7

    .line 39
    invoke-virtual {v1, v11}, Ljava/util/Calendar;->get(I)I

    .line 40
    .line 41
    .line 42
    move-result v12

    .line 43
    sub-int/2addr v12, v4

    .line 44
    add-int/2addr v12, v11

    .line 45
    rem-int/2addr v12, v11

    .line 46
    add-int v13, v12, v7

    .line 47
    .line 48
    add-int/lit8 v13, v13, 0x6

    .line 49
    .line 50
    div-int/2addr v13, v11

    .line 51
    invoke-static {v6, v13}, Ljava/lang/Math;->max(II)I

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    iget v13, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->x:I

    .line 56
    .line 57
    const/4 v14, 0x1

    .line 58
    if-ne v13, v2, :cond_1

    .line 59
    .line 60
    iget v13, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->y:I

    .line 61
    .line 62
    if-ne v13, v3, :cond_1

    .line 63
    .line 64
    iget-object v13, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->v:Ljava/util/Locale;

    .line 65
    .line 66
    invoke-virtual {v10, v13}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v13

    .line 70
    if-eqz v13, :cond_1

    .line 71
    .line 72
    iget v13, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->w:I

    .line 73
    .line 74
    if-ne v13, v4, :cond_1

    .line 75
    .line 76
    iget v13, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->C:I

    .line 77
    .line 78
    if-eq v13, v6, :cond_0

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_0
    const/4 v13, 0x0

    .line 82
    goto :goto_1

    .line 83
    :cond_1
    :goto_0
    const/4 v13, 0x1

    .line 84
    :goto_1
    const/16 v15, 0x1f

    .line 85
    .line 86
    if-eqz v13, :cond_8

    .line 87
    .line 88
    iput v2, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->x:I

    .line 89
    .line 90
    iput v3, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->y:I

    .line 91
    .line 92
    invoke-static {v15, v7}, Ljava/lang/Math;->min(II)I

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    iput v2, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->A:I

    .line 97
    .line 98
    iput v12, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->B:I

    .line 99
    .line 100
    iput v6, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->C:I

    .line 101
    .line 102
    iget-object v2, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->v:Ljava/util/Locale;

    .line 103
    .line 104
    invoke-virtual {v10, v2}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    if-eqz v2, :cond_2

    .line 109
    .line 110
    iget v2, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->w:I

    .line 111
    .line 112
    if-eq v2, v4, :cond_6

    .line 113
    .line 114
    :cond_2
    iput-object v10, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->v:Ljava/util/Locale;

    .line 115
    .line 116
    iput v4, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->w:I

    .line 117
    .line 118
    invoke-static {v10}, Ljava/text/DateFormatSymbols;->getInstance(Ljava/util/Locale;)Ljava/text/DateFormatSymbols;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    invoke-virtual {v2}, Ljava/text/DateFormatSymbols;->getShortWeekdays()[Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    const/4 v3, 0x0

    .line 127
    :goto_2
    if-ge v3, v11, :cond_6

    .line 128
    .line 129
    add-int/lit8 v6, v4, -0x1

    .line 130
    .line 131
    add-int/2addr v6, v3

    .line 132
    rem-int/2addr v6, v11

    .line 133
    add-int/2addr v6, v14

    .line 134
    array-length v7, v2

    .line 135
    const-string v12, ""

    .line 136
    .line 137
    if-ge v6, v7, :cond_3

    .line 138
    .line 139
    aget-object v6, v2, v6

    .line 140
    .line 141
    goto :goto_3

    .line 142
    :cond_3
    move-object v6, v12

    .line 143
    :goto_3
    if-eqz v6, :cond_4

    .line 144
    .line 145
    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v6

    .line 149
    goto :goto_4

    .line 150
    :cond_4
    move-object v6, v12

    .line 151
    :goto_4
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 152
    .line 153
    .line 154
    move-result v7

    .line 155
    iget-object v11, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->t:[Ljava/lang/String;

    .line 156
    .line 157
    if-nez v7, :cond_5

    .line 158
    .line 159
    invoke-virtual {v6, v5}, Ljava/lang/String;->codePointAt(I)I

    .line 160
    .line 161
    .line 162
    move-result v6

    .line 163
    new-instance v7, Ljava/lang/String;

    .line 164
    .line 165
    invoke-static {v6}, Ljava/lang/Character;->toUpperCase(I)I

    .line 166
    .line 167
    .line 168
    move-result v6

    .line 169
    invoke-static {v6}, Ljava/lang/Character;->toChars(I)[C

    .line 170
    .line 171
    .line 172
    move-result-object v6

    .line 173
    invoke-direct {v7, v6}, Ljava/lang/String;-><init>([C)V

    .line 174
    .line 175
    .line 176
    aput-object v7, v11, v3

    .line 177
    .line 178
    goto :goto_5

    .line 179
    :cond_5
    aput-object v12, v11, v3

    .line 180
    .line 181
    :goto_5
    add-int/lit8 v3, v3, 0x1

    .line 182
    .line 183
    const/4 v11, 0x7

    .line 184
    goto :goto_2

    .line 185
    :cond_6
    new-instance v2, Ljava/text/SimpleDateFormat;

    .line 186
    .line 187
    const-string v3, "LLLL"

    .line 188
    .line 189
    invoke-direct {v2, v3, v10}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v1}, Ljava/util/Calendar;->getTime()Ljava/util/Date;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    invoke-virtual {v2, v3}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 201
    .line 202
    .line 203
    move-result v3

    .line 204
    if-eqz v3, :cond_7

    .line 205
    .line 206
    new-instance v2, Ljava/text/SimpleDateFormat;

    .line 207
    .line 208
    const-string v3, "MMMM"

    .line 209
    .line 210
    invoke-direct {v2, v3, v10}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v1}, Ljava/util/Calendar;->getTime()Ljava/util/Date;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    invoke-virtual {v2, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    :cond_7
    invoke-virtual {v2, v10}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    iput-object v1, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->u:Ljava/lang/String;

    .line 226
    .line 227
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 228
    .line 229
    .line 230
    move-result v1

    .line 231
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 232
    .line 233
    .line 234
    move-result v2

    .line 235
    invoke-virtual {v0, v1, v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->a(II)V

    .line 236
    .line 237
    .line 238
    :cond_8
    if-nez v13, :cond_a

    .line 239
    .line 240
    iget v1, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->z:I

    .line 241
    .line 242
    if-eq v1, v8, :cond_9

    .line 243
    .line 244
    goto :goto_6

    .line 245
    :cond_9
    const/4 v1, 0x0

    .line 246
    goto :goto_7

    .line 247
    :cond_a
    :goto_6
    const/4 v1, 0x1

    .line 248
    :goto_7
    iput v8, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->z:I

    .line 249
    .line 250
    const/4 v2, 0x1

    .line 251
    :goto_8
    if-gt v2, v15, :cond_d

    .line 252
    .line 253
    if-eqz v9, :cond_b

    .line 254
    .line 255
    array-length v3, v9

    .line 256
    if-ge v2, v3, :cond_b

    .line 257
    .line 258
    aget-boolean v3, v9, v2

    .line 259
    .line 260
    if-eqz v3, :cond_b

    .line 261
    .line 262
    const/4 v3, 0x1

    .line 263
    goto :goto_9

    .line 264
    :cond_b
    const/4 v3, 0x0

    .line 265
    :goto_9
    iget-object v4, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->s:[Z

    .line 266
    .line 267
    aget-boolean v6, v4, v2

    .line 268
    .line 269
    if-eq v6, v3, :cond_c

    .line 270
    .line 271
    aput-boolean v3, v4, v2

    .line 272
    .line 273
    const/4 v1, 0x1

    .line 274
    :cond_c
    add-int/lit8 v2, v2, 0x1

    .line 275
    .line 276
    goto :goto_8

    .line 277
    :cond_d
    if-eqz v1, :cond_e

    .line 278
    .line 279
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 280
    .line 281
    .line 282
    :cond_e
    return-void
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

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 13

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->I:F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    cmpg-float v0, v0, v1

    .line 5
    .line 6
    if-lez v0, :cond_6

    .line 7
    .line 8
    iget v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->J:F

    .line 9
    .line 10
    cmpg-float v0, v0, v1

    .line 11
    .line 12
    if-gtz v0, :cond_0

    .line 13
    .line 14
    goto/16 :goto_3

    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->u:Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->u:Ljava/lang/String;

    .line 27
    .line 28
    iget v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->L:F

    .line 29
    .line 30
    iget v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->K:F

    .line 31
    .line 32
    iget-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->k:Landroid/graphics/Paint;

    .line 33
    .line 34
    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    const/4 v0, 0x0

    .line 38
    :goto_0
    const/high16 v1, 0x3f000000    # 0.5f

    .line 39
    .line 40
    const/4 v2, 0x7

    .line 41
    if-ge v0, v2, :cond_3

    .line 42
    .line 43
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->t:[Ljava/lang/String;

    .line 44
    .line 45
    aget-object v2, v2, v0

    .line 46
    .line 47
    if-eqz v2, :cond_2

    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-nez v3, :cond_2

    .line 54
    .line 55
    int-to-float v3, v0

    .line 56
    iget v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->I:F

    .line 57
    .line 58
    mul-float v3, v3, v4

    .line 59
    .line 60
    mul-float v4, v4, v1

    .line 61
    .line 62
    add-float/2addr v4, v3

    .line 63
    iget v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->M:F

    .line 64
    .line 65
    iget-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->l:Landroid/graphics/Paint;

    .line 66
    .line 67
    invoke-virtual {p1, v2, v4, v1, v3}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 68
    .line 69
    .line 70
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    iget v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->J:F

    .line 74
    .line 75
    const v3, 0x3ed1eb85    # 0.41f

    .line 76
    .line 77
    .line 78
    mul-float v3, v3, v0

    .line 79
    .line 80
    const v4, 0x3f59999a    # 0.85f

    .line 81
    .line 82
    .line 83
    mul-float v0, v0, v4

    .line 84
    .line 85
    iget v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->A:I

    .line 86
    .line 87
    iget v5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->B:I

    .line 88
    .line 89
    const/4 v6, 0x1

    .line 90
    :goto_1
    if-gt v6, v4, :cond_6

    .line 91
    .line 92
    add-int/lit8 v7, v6, -0x1

    .line 93
    .line 94
    add-int/2addr v7, v5

    .line 95
    rem-int/lit8 v8, v7, 0x7

    .line 96
    .line 97
    div-int/2addr v7, v2

    .line 98
    int-to-float v8, v8

    .line 99
    iget v9, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->I:F

    .line 100
    .line 101
    mul-float v8, v8, v9

    .line 102
    .line 103
    mul-float v9, v9, v1

    .line 104
    .line 105
    add-float/2addr v9, v8

    .line 106
    iget v8, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->N:F

    .line 107
    .line 108
    int-to-float v7, v7

    .line 109
    iget v10, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->J:F

    .line 110
    .line 111
    mul-float v7, v7, v10

    .line 112
    .line 113
    add-float/2addr v7, v8

    .line 114
    add-float v8, v7, v3

    .line 115
    .line 116
    iget v10, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->z:I

    .line 117
    .line 118
    sget-object v11, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->S:[Ljava/lang/String;

    .line 119
    .line 120
    if-ne v6, v10, :cond_4

    .line 121
    .line 122
    iget v10, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->Q:F

    .line 123
    .line 124
    iget-object v12, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->o:Landroid/graphics/Paint;

    .line 125
    .line 126
    invoke-virtual {p1, v9, v8, v10, v12}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 127
    .line 128
    .line 129
    aget-object v10, v11, v6

    .line 130
    .line 131
    iget v11, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->P:F

    .line 132
    .line 133
    add-float/2addr v8, v11

    .line 134
    iget-object v11, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->n:Landroid/graphics/Paint;

    .line 135
    .line 136
    invoke-virtual {p1, v10, v9, v8, v11}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 137
    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_4
    aget-object v10, v11, v6

    .line 141
    .line 142
    iget v11, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->O:F

    .line 143
    .line 144
    add-float/2addr v8, v11

    .line 145
    iget-object v11, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->m:Landroid/graphics/Paint;

    .line 146
    .line 147
    invoke-virtual {p1, v10, v9, v8, v11}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 148
    .line 149
    .line 150
    :goto_2
    iget-object v8, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->s:[Z

    .line 151
    .line 152
    aget-boolean v8, v8, v6

    .line 153
    .line 154
    if-eqz v8, :cond_5

    .line 155
    .line 156
    add-float/2addr v7, v0

    .line 157
    iget v8, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->R:F

    .line 158
    .line 159
    iget-object v10, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->p:Landroid/graphics/Paint;

    .line 160
    .line 161
    invoke-virtual {p1, v9, v7, v8, v10}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 162
    .line 163
    .line 164
    :cond_5
    add-int/lit8 v6, v6, 0x1

    .line 165
    .line 166
    goto :goto_1

    .line 167
    :cond_6
    :goto_3
    return-void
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

.method public final onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/anagh/openliquid/internal/leftpage/widgets/MonthCalendarView;->a(II)V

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
