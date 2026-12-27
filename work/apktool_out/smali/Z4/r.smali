.class public final LZ4/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld5/v;
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public final k:Ld5/q;

.field public l:I

.field public m:B

.field public n:I

.field public o:I

.field public p:S


# direct methods
.method public constructor <init>(Ld5/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ4/r;->k:Ld5/q;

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


# virtual methods
.method public final b()Ld5/x;
    .locals 1

    .line 1
    iget-object v0, p0, LZ4/r;->k:Ld5/q;

    .line 2
    .line 3
    iget-object v0, v0, Ld5/q;->l:Ld5/v;

    .line 4
    .line 5
    invoke-interface {v0}, Ld5/v;->b()Ld5/x;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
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

.method public final close()V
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

.method public final m(Ld5/f;J)J
    .locals 7

    .line 1
    const/4 p2, 0x1

    .line 2
    const/4 p3, 0x0

    .line 3
    :goto_0
    iget v0, p0, LZ4/r;->o:I

    .line 4
    .line 5
    const-wide/16 v1, -0x1

    .line 6
    .line 7
    iget-object v3, p0, LZ4/r;->k:Ld5/q;

    .line 8
    .line 9
    if-nez v0, :cond_4

    .line 10
    .line 11
    iget-short v0, p0, LZ4/r;->p:S

    .line 12
    .line 13
    int-to-long v4, v0

    .line 14
    invoke-virtual {v3, v4, v5}, Ld5/q;->C(J)V

    .line 15
    .line 16
    .line 17
    iput-short p3, p0, LZ4/r;->p:S

    .line 18
    .line 19
    iget-byte v0, p0, LZ4/r;->m:B

    .line 20
    .line 21
    and-int/lit8 v0, v0, 0x4

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    iget v0, p0, LZ4/r;->n:I

    .line 27
    .line 28
    invoke-static {v3}, LZ4/s;->z(Ld5/q;)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    iput v1, p0, LZ4/r;->o:I

    .line 33
    .line 34
    iput v1, p0, LZ4/r;->l:I

    .line 35
    .line 36
    invoke-virtual {v3}, Ld5/q;->g()B

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    and-int/lit16 v1, v1, 0xff

    .line 41
    .line 42
    int-to-byte v1, v1

    .line 43
    invoke-virtual {v3}, Ld5/q;->g()B

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    and-int/lit16 v2, v2, 0xff

    .line 48
    .line 49
    int-to-byte v2, v2

    .line 50
    iput-byte v2, p0, LZ4/r;->m:B

    .line 51
    .line 52
    sget-object v2, LZ4/s;->o:Ljava/util/logging/Logger;

    .line 53
    .line 54
    sget-object v4, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 55
    .line 56
    invoke-virtual {v2, v4}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_1

    .line 61
    .line 62
    iget v4, p0, LZ4/r;->n:I

    .line 63
    .line 64
    iget v5, p0, LZ4/r;->l:I

    .line 65
    .line 66
    iget-byte v6, p0, LZ4/r;->m:B

    .line 67
    .line 68
    invoke-static {p2, v4, v5, v1, v6}, LZ4/f;->a(ZIIBB)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-virtual {v2, v4}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    :cond_1
    invoke-virtual {v3}, Ld5/q;->p()I

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    const v3, 0x7fffffff

    .line 80
    .line 81
    .line 82
    and-int/2addr v2, v3

    .line 83
    iput v2, p0, LZ4/r;->n:I

    .line 84
    .line 85
    const/16 v3, 0x9

    .line 86
    .line 87
    const/4 v4, 0x0

    .line 88
    if-ne v1, v3, :cond_3

    .line 89
    .line 90
    if-ne v2, v0, :cond_2

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_2
    new-array p1, p3, [Ljava/lang/Object;

    .line 94
    .line 95
    const-string p2, "TYPE_CONTINUATION streamId changed"

    .line 96
    .line 97
    invoke-static {p2, p1}, LZ4/f;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    throw v4

    .line 101
    :cond_3
    invoke-static {v1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    new-array p2, p2, [Ljava/lang/Object;

    .line 106
    .line 107
    aput-object p1, p2, p3

    .line 108
    .line 109
    const-string p1, "%s != TYPE_CONTINUATION"

    .line 110
    .line 111
    invoke-static {p1, p2}, LZ4/f;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    throw v4

    .line 115
    :cond_4
    int-to-long p2, v0

    .line 116
    const-wide/16 v4, 0x2000

    .line 117
    .line 118
    invoke-static {v4, v5, p2, p3}, Ljava/lang/Math;->min(JJ)J

    .line 119
    .line 120
    .line 121
    move-result-wide p2

    .line 122
    invoke-virtual {v3, p1, p2, p3}, Ld5/q;->m(Ld5/f;J)J

    .line 123
    .line 124
    .line 125
    move-result-wide p1

    .line 126
    cmp-long p3, p1, v1

    .line 127
    .line 128
    if-nez p3, :cond_5

    .line 129
    .line 130
    :goto_1
    return-wide v1

    .line 131
    :cond_5
    iget p3, p0, LZ4/r;->o:I

    .line 132
    .line 133
    int-to-long v0, p3

    .line 134
    sub-long/2addr v0, p1

    .line 135
    long-to-int p3, v0

    .line 136
    iput p3, p0, LZ4/r;->o:I

    .line 137
    .line 138
    return-wide p1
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
