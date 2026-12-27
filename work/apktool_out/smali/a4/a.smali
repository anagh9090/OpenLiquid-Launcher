.class public final La4/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static l:Landroid/graphics/Paint;

.field public static m:Landroid/graphics/Paint;

.field public static n:F


# instance fields
.field public a:F

.field public b:F

.field public c:I

.field public d:Z

.field public e:F

.field public f:F

.field public g:I

.field public h:I

.field public i:I

.field public j:Landroid/graphics/RadialGradient;

.field public final k:Landroid/graphics/Matrix;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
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

.method public constructor <init>(II)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0xff

    .line 5
    .line 6
    iput v0, p0, La4/a;->c:I

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, La4/a;->d:Z

    .line 10
    .line 11
    const/4 v1, -0x1

    .line 12
    iput v1, p0, La4/a;->g:I

    .line 13
    .line 14
    const v2, 0x26ffffff

    .line 15
    .line 16
    .line 17
    iput v2, p0, La4/a;->h:I

    .line 18
    .line 19
    const/16 v2, 0xa

    .line 20
    .line 21
    iput v2, p0, La4/a;->i:I

    .line 22
    .line 23
    new-instance v2, Landroid/graphics/Matrix;

    .line 24
    .line 25
    invoke-direct {v2}, Landroid/graphics/Matrix;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v2, p0, La4/a;->k:Landroid/graphics/Matrix;

    .line 29
    .line 30
    sget v2, La4/a;->n:F

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    cmpg-float v2, v2, v3

    .line 34
    .line 35
    if-nez v2, :cond_0

    .line 36
    .line 37
    const v2, 0x3ca3d70a    # 0.02f

    .line 38
    .line 39
    .line 40
    sput v2, La4/a;->n:F

    .line 41
    .line 42
    :cond_0
    sget-object v2, La4/a;->l:Landroid/graphics/Paint;

    .line 43
    .line 44
    if-nez v2, :cond_1

    .line 45
    .line 46
    new-instance v2, Landroid/graphics/Paint;

    .line 47
    .line 48
    invoke-direct {v2}, Landroid/graphics/Paint;-><init>()V

    .line 49
    .line 50
    .line 51
    sput-object v2, La4/a;->l:Landroid/graphics/Paint;

    .line 52
    .line 53
    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 54
    .line 55
    .line 56
    sget-object v2, La4/a;->l:Landroid/graphics/Paint;

    .line 57
    .line 58
    invoke-static {v2}, LI4/d;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 62
    .line 63
    .line 64
    sget-object v2, La4/a;->l:Landroid/graphics/Paint;

    .line 65
    .line 66
    invoke-static {v2}, LI4/d;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    iget v3, p0, La4/a;->c:I

    .line 70
    .line 71
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 72
    .line 73
    .line 74
    sget-object v2, La4/a;->l:Landroid/graphics/Paint;

    .line 75
    .line 76
    invoke-static {v2}, LI4/d;->b(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    sget-object v3, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    .line 80
    .line 81
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 82
    .line 83
    .line 84
    :cond_1
    sget-object v2, La4/a;->m:Landroid/graphics/Paint;

    .line 85
    .line 86
    if-nez v2, :cond_2

    .line 87
    .line 88
    new-instance v2, Landroid/graphics/Paint;

    .line 89
    .line 90
    invoke-direct {v2}, Landroid/graphics/Paint;-><init>()V

    .line 91
    .line 92
    .line 93
    sput-object v2, La4/a;->m:Landroid/graphics/Paint;

    .line 94
    .line 95
    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 96
    .line 97
    .line 98
    sget-object v0, La4/a;->m:Landroid/graphics/Paint;

    .line 99
    .line 100
    invoke-static {v0}, LI4/d;->b(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 104
    .line 105
    .line 106
    sget-object v0, La4/a;->m:Landroid/graphics/Paint;

    .line 107
    .line 108
    invoke-static {v0}, LI4/d;->b(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    iget v1, p0, La4/a;->c:I

    .line 112
    .line 113
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 114
    .line 115
    .line 116
    sget-object v0, La4/a;->m:Landroid/graphics/Paint;

    .line 117
    .line 118
    invoke-static {v0}, LI4/d;->b(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    sget-object v1, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    .line 122
    .line 123
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 124
    .line 125
    .line 126
    sget-object v0, La4/a;->m:Landroid/graphics/Paint;

    .line 127
    .line 128
    invoke-static {v0}, LI4/d;->b(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    const/high16 v1, 0x3f800000    # 1.0f

    .line 132
    .line 133
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 134
    .line 135
    .line 136
    :cond_2
    invoke-virtual {p0, p1, p2}, La4/a;->a(II)V

    .line 137
    .line 138
    .line 139
    return-void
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
.method public final a(II)V
    .locals 7

    .line 1
    invoke-static {p2, p1}, Ljava/lang/Math;->min(II)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 7
    .line 8
    .line 9
    move-result-wide v1

    .line 10
    double-to-float v1, v1

    .line 11
    mul-float v1, v1, v0

    .line 12
    .line 13
    sget v2, La4/a;->n:F

    .line 14
    .line 15
    mul-float v1, v1, v2

    .line 16
    .line 17
    const v2, 0x3a83126f    # 0.001f

    .line 18
    .line 19
    .line 20
    cmpg-float v3, v1, v2

    .line 21
    .line 22
    if-gez v3, :cond_0

    .line 23
    .line 24
    const v1, 0x3a83126f    # 0.001f

    .line 25
    .line 26
    .line 27
    :cond_0
    iput v1, p0, La4/a;->e:F

    .line 28
    .line 29
    const/16 v1, 0x1388

    .line 30
    .line 31
    int-to-float v1, v1

    .line 32
    div-float/2addr v0, v1

    .line 33
    iput v0, p0, La4/a;->f:F

    .line 34
    .line 35
    int-to-float p2, p2

    .line 36
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    double-to-float v0, v0

    .line 41
    mul-float p2, p2, v0

    .line 42
    .line 43
    iput p2, p0, La4/a;->a:F

    .line 44
    .line 45
    iget p2, p0, La4/a;->e:F

    .line 46
    .line 47
    invoke-static {p1, p2}, LP2/e;->g(IF)F

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    iput p1, p0, La4/a;->b:F

    .line 52
    .line 53
    sget-object p1, LJ4/e;->k:LJ4/a;

    .line 54
    .line 55
    sget-object p1, LJ4/e;->k:LJ4/a;

    .line 56
    .line 57
    invoke-virtual {p1}, LJ4/a;->a()Ljava/util/Random;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    const/16 v0, 0x100

    .line 62
    .line 63
    invoke-virtual {p2, v0}, Ljava/util/Random;->nextInt(I)I

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    invoke-virtual {p1}, LJ4/a;->a()Ljava/util/Random;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v1, v0}, Ljava/util/Random;->nextInt(I)I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    invoke-virtual {p1}, LJ4/a;->a()Ljava/util/Random;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1, v0}, Ljava/util/Random;->nextInt(I)I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    const/16 v0, 0xff

    .line 84
    .line 85
    invoke-static {v0, p2, v1, p1}, Landroid/graphics/Color;->argb(IIII)I

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    const/4 p2, -0x1

    .line 90
    const v0, 0x3f2e147b    # 0.68f

    .line 91
    .line 92
    .line 93
    invoke-static {p1, v0, p2}, LH/a;->c(IFI)I

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    iput p1, p0, La4/a;->g:I

    .line 98
    .line 99
    const/16 p2, 0x1a

    .line 100
    .line 101
    invoke-static {p1, p2}, LH/a;->i(II)I

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    iput p1, p0, La4/a;->h:I

    .line 106
    .line 107
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 108
    .line 109
    .line 110
    move-result-wide p1

    .line 111
    const/16 v0, 0xa

    .line 112
    .line 113
    int-to-double v0, v0

    .line 114
    mul-double p1, p1, v0

    .line 115
    .line 116
    double-to-int p1, p1

    .line 117
    iput p1, p0, La4/a;->i:I

    .line 118
    .line 119
    new-instance v0, Landroid/graphics/RadialGradient;

    .line 120
    .line 121
    iget v3, p0, La4/a;->e:F

    .line 122
    .line 123
    iget p1, p0, La4/a;->g:I

    .line 124
    .line 125
    iget p2, p0, La4/a;->h:I

    .line 126
    .line 127
    const/4 v1, 0x0

    .line 128
    filled-new-array {p1, p2, v1}, [I

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    const/4 p1, 0x3

    .line 133
    new-array v5, p1, [F

    .line 134
    .line 135
    fill-array-data v5, :array_0

    .line 136
    .line 137
    .line 138
    sget-object v6, Landroid/graphics/Shader$TileMode;->MIRROR:Landroid/graphics/Shader$TileMode;

    .line 139
    .line 140
    const/4 v1, 0x0

    .line 141
    const/4 v2, 0x0

    .line 142
    invoke-direct/range {v0 .. v6}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 143
    .line 144
    .line 145
    iput-object v0, p0, La4/a;->j:Landroid/graphics/RadialGradient;

    .line 146
    .line 147
    return-void

    .line 148
    nop

    .line 149
    :array_0
    .array-data 4
        0x0
        0x3e99999a    # 0.3f
        0x3f800000    # 1.0f
    .end array-data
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
