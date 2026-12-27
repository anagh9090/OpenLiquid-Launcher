.class public final LZ3/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static h:Landroid/graphics/Paint;

.field public static i:F


# instance fields
.field public final a:F

.field public final b:F

.field public c:F

.field public d:F

.field public e:F

.field public f:F

.field public g:F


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

.method public constructor <init>(IFI)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p2, p0, LZ3/a;->a:F

    .line 5
    .line 6
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    const/16 v2, 0x64

    .line 11
    .line 12
    int-to-double v2, v2

    .line 13
    div-double/2addr v0, v2

    .line 14
    double-to-float v0, v0

    .line 15
    iput v0, p0, LZ3/a;->b:F

    .line 16
    .line 17
    sget v0, LZ3/a;->i:F

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    cmpg-float v0, v0, v1

    .line 21
    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    const v0, 0x3c23d70a    # 0.01f

    .line 25
    .line 26
    .line 27
    sput v0, LZ3/a;->i:F

    .line 28
    .line 29
    :cond_0
    const v0, 0x3e4ccccd    # 0.2f

    .line 30
    .line 31
    .line 32
    cmpg-float v1, p2, v0

    .line 33
    .line 34
    if-gez v1, :cond_1

    .line 35
    .line 36
    iput v0, p0, LZ3/a;->a:F

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 40
    .line 41
    cmpl-float p2, p2, v0

    .line 42
    .line 43
    if-lez p2, :cond_2

    .line 44
    .line 45
    iput v0, p0, LZ3/a;->a:F

    .line 46
    .line 47
    :cond_2
    :goto_0
    sget-object p2, LZ3/a;->h:Landroid/graphics/Paint;

    .line 48
    .line 49
    if-nez p2, :cond_3

    .line 50
    .line 51
    new-instance p2, Landroid/graphics/Paint;

    .line 52
    .line 53
    invoke-direct {p2}, Landroid/graphics/Paint;-><init>()V

    .line 54
    .line 55
    .line 56
    sput-object p2, LZ3/a;->h:Landroid/graphics/Paint;

    .line 57
    .line 58
    const/4 v0, 0x1

    .line 59
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 60
    .line 61
    .line 62
    sget-object p2, LZ3/a;->h:Landroid/graphics/Paint;

    .line 63
    .line 64
    invoke-static {p2}, LI4/d;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    const/4 v0, -0x1

    .line 68
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 69
    .line 70
    .line 71
    sget-object p2, LZ3/a;->h:Landroid/graphics/Paint;

    .line 72
    .line 73
    invoke-static {p2}, LI4/d;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    sget-object v0, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    .line 77
    .line 78
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 79
    .line 80
    .line 81
    sget-object p2, LZ3/a;->h:Landroid/graphics/Paint;

    .line 82
    .line 83
    invoke-static {p2}, LI4/d;->b(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    iget v0, p0, LZ3/a;->a:F

    .line 87
    .line 88
    const/16 v1, 0xff

    .line 89
    .line 90
    int-to-float v1, v1

    .line 91
    mul-float v0, v0, v1

    .line 92
    .line 93
    float-to-int v0, v0

    .line 94
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 95
    .line 96
    .line 97
    :cond_3
    invoke-virtual {p0, p1, p3}, LZ3/a;->a(II)V

    .line 98
    .line 99
    .line 100
    return-void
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


# virtual methods
.method public final a(II)V
    .locals 4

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
    sget v2, LZ3/a;->i:F

    .line 14
    .line 15
    mul-float v1, v1, v2

    .line 16
    .line 17
    iput v1, p0, LZ3/a;->e:F

    .line 18
    .line 19
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 20
    .line 21
    .line 22
    move-result-wide v1

    .line 23
    double-to-float v1, v1

    .line 24
    mul-float v0, v0, v1

    .line 25
    .line 26
    sget v1, LZ3/a;->i:F

    .line 27
    .line 28
    mul-float v0, v0, v1

    .line 29
    .line 30
    const/4 v1, 0x3

    .line 31
    int-to-float v1, v1

    .line 32
    div-float/2addr v0, v1

    .line 33
    iput v0, p0, LZ3/a;->f:F

    .line 34
    .line 35
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 36
    .line 37
    .line 38
    move-result-wide v0

    .line 39
    const-wide/high16 v2, 0x4000000000000000L    # 2.0

    .line 40
    .line 41
    mul-double v0, v0, v2

    .line 42
    .line 43
    const-wide v2, 0x400921fb54442d18L    # Math.PI

    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    mul-double v0, v0, v2

    .line 49
    .line 50
    double-to-float v0, v0

    .line 51
    iput v0, p0, LZ3/a;->g:F

    .line 52
    .line 53
    int-to-float p2, p2

    .line 54
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 55
    .line 56
    .line 57
    move-result-wide v0

    .line 58
    double-to-float v0, v0

    .line 59
    mul-float p2, p2, v0

    .line 60
    .line 61
    iput p2, p0, LZ3/a;->c:F

    .line 62
    .line 63
    iget p2, p0, LZ3/a;->e:F

    .line 64
    .line 65
    int-to-float p1, p1

    .line 66
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 67
    .line 68
    .line 69
    move-result-wide v0

    .line 70
    double-to-float v0, v0

    .line 71
    mul-float p1, p1, v0

    .line 72
    .line 73
    const/4 v0, 0x2

    .line 74
    int-to-float v0, v0

    .line 75
    mul-float p2, p2, v0

    .line 76
    .line 77
    sub-float/2addr p1, p2

    .line 78
    iput p1, p0, LZ3/a;->d:F

    .line 79
    .line 80
    return-void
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
.end method
