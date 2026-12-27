.class public final Lcom/google/android/gms/internal/ads/ID;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public b:I

.field public c:J

.field public final d:Lcom/google/android/gms/internal/ads/wF;

.field public e:Z

.field public f:Z

.field public final synthetic g:Lcom/google/android/gms/internal/ads/JD;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/ads/JD;Ljava/lang/String;ILcom/google/android/gms/internal/ads/wF;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ID;->g:Lcom/google/android/gms/internal/ads/JD;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/ID;->a:Ljava/lang/String;

    iput p3, p0, Lcom/google/android/gms/internal/ads/ID;->b:I

    if-nez p4, :cond_0

    const-wide/16 p1, -0x1

    goto :goto_0

    :cond_0
    iget-wide p1, p4, Lcom/google/android/gms/internal/ads/wF;->d:J

    :goto_0
    iput-wide p1, p0, Lcom/google/android/gms/internal/ads/ID;->c:J

    if-eqz p4, :cond_1

    invoke-virtual {p4}, Lcom/google/android/gms/internal/ads/wF;->b()Z

    move-result p1

    if-eqz p1, :cond_1

    iput-object p4, p0, Lcom/google/android/gms/internal/ads/ID;->d:Lcom/google/android/gms/internal/ads/wF;

    :cond_1
    return-void
.end method


# virtual methods
.method public final a(Lcom/google/android/gms/internal/ads/DD;)Z
    .locals 8

    .line 1
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/DD;->d:Lcom/google/android/gms/internal/ads/wF;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/google/android/gms/internal/ads/ID;->b:I

    .line 6
    .line 7
    iget p1, p1, Lcom/google/android/gms/internal/ads/DD;->c:I

    .line 8
    .line 9
    if-eq v0, p1, :cond_8

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-wide v1, p0, Lcom/google/android/gms/internal/ads/ID;->c:J

    .line 13
    .line 14
    const-wide/16 v3, -0x1

    .line 15
    .line 16
    cmp-long v5, v1, v3

    .line 17
    .line 18
    if-nez v5, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    iget-wide v3, v0, Lcom/google/android/gms/internal/ads/wF;->d:J

    .line 22
    .line 23
    cmp-long v5, v3, v1

    .line 24
    .line 25
    if-lez v5, :cond_2

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/ID;->d:Lcom/google/android/gms/internal/ads/wF;

    .line 29
    .line 30
    if-nez v1, :cond_3

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_3
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/DD;->b:Lcom/google/android/gms/internal/ads/ce;

    .line 34
    .line 35
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/wF;->a:Ljava/lang/Object;

    .line 36
    .line 37
    invoke-virtual {p1, v2}, Lcom/google/android/gms/internal/ads/ce;->a(Ljava/lang/Object;)I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    iget-object v3, v1, Lcom/google/android/gms/internal/ads/wF;->a:Ljava/lang/Object;

    .line 42
    .line 43
    invoke-virtual {p1, v3}, Lcom/google/android/gms/internal/ads/ce;->a(Ljava/lang/Object;)I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    iget-wide v3, v0, Lcom/google/android/gms/internal/ads/wF;->d:J

    .line 48
    .line 49
    iget-wide v5, v1, Lcom/google/android/gms/internal/ads/wF;->d:J

    .line 50
    .line 51
    cmp-long v7, v3, v5

    .line 52
    .line 53
    if-ltz v7, :cond_8

    .line 54
    .line 55
    if-ge v2, p1, :cond_4

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_4
    if-le v2, p1, :cond_5

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_5
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/wF;->b()Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    iget v2, v1, Lcom/google/android/gms/internal/ads/wF;->b:I

    .line 66
    .line 67
    if-eqz p1, :cond_6

    .line 68
    .line 69
    iget p1, v0, Lcom/google/android/gms/internal/ads/wF;->b:I

    .line 70
    .line 71
    if-gt p1, v2, :cond_7

    .line 72
    .line 73
    if-ne p1, v2, :cond_8

    .line 74
    .line 75
    iget p1, v1, Lcom/google/android/gms/internal/ads/wF;->c:I

    .line 76
    .line 77
    iget v0, v0, Lcom/google/android/gms/internal/ads/wF;->c:I

    .line 78
    .line 79
    if-le v0, p1, :cond_8

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_6
    const/4 p1, -0x1

    .line 83
    iget v0, v0, Lcom/google/android/gms/internal/ads/wF;->e:I

    .line 84
    .line 85
    if-eq v0, p1, :cond_7

    .line 86
    .line 87
    if-le v0, v2, :cond_8

    .line 88
    .line 89
    :cond_7
    :goto_0
    const/4 p1, 0x1

    .line 90
    return p1

    .line 91
    :cond_8
    :goto_1
    const/4 p1, 0x0

    .line 92
    return p1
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

.method public final b(Lcom/google/android/gms/internal/ads/ce;Lcom/google/android/gms/internal/ads/ce;)Z
    .locals 7

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/ID;->b:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/ce;->c()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, -0x1

    .line 9
    if-lt v0, v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/ce;->c()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-ge v0, p1, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    const/4 v0, -0x1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/ID;->g:Lcom/google/android/gms/internal/ads/JD;

    .line 21
    .line 22
    iget-object v4, v1, Lcom/google/android/gms/internal/ads/JD;->a:Lcom/google/android/gms/internal/ads/Qd;

    .line 23
    .line 24
    const-wide/16 v5, 0x0

    .line 25
    .line 26
    invoke-virtual {p1, v0, v4, v5, v6}, Lcom/google/android/gms/internal/ads/ce;->e(ILcom/google/android/gms/internal/ads/Qd;J)Lcom/google/android/gms/internal/ads/Qd;

    .line 27
    .line 28
    .line 29
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/JD;->a:Lcom/google/android/gms/internal/ads/Qd;

    .line 30
    .line 31
    iget v4, v0, Lcom/google/android/gms/internal/ads/Qd;->k:I

    .line 32
    .line 33
    :goto_0
    iget v5, v0, Lcom/google/android/gms/internal/ads/Qd;->l:I

    .line 34
    .line 35
    if-gt v4, v5, :cond_0

    .line 36
    .line 37
    invoke-virtual {p1, v4}, Lcom/google/android/gms/internal/ads/ce;->f(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-virtual {p2, v5}, Lcom/google/android/gms/internal/ads/ce;->a(Ljava/lang/Object;)I

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-eq v5, v3, :cond_2

    .line 46
    .line 47
    iget-object p1, v1, Lcom/google/android/gms/internal/ads/JD;->b:Lcom/google/android/gms/internal/ads/Gd;

    .line 48
    .line 49
    invoke-virtual {p2, v5, p1, v2}, Lcom/google/android/gms/internal/ads/ce;->d(ILcom/google/android/gms/internal/ads/Gd;Z)Lcom/google/android/gms/internal/ads/Gd;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iget v0, p1, Lcom/google/android/gms/internal/ads/Gd;->c:I

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :goto_1
    iput v0, p0, Lcom/google/android/gms/internal/ads/ID;->b:I

    .line 60
    .line 61
    if-ne v0, v3, :cond_3

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/ID;->d:Lcom/google/android/gms/internal/ads/wF;

    .line 65
    .line 66
    if-nez p1, :cond_4

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_4
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/wF;->a:Ljava/lang/Object;

    .line 70
    .line 71
    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/ads/ce;->a(Ljava/lang/Object;)I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-eq p1, v3, :cond_5

    .line 76
    .line 77
    :goto_2
    const/4 p1, 0x1

    .line 78
    return p1

    .line 79
    :cond_5
    :goto_3
    return v2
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
.end method
