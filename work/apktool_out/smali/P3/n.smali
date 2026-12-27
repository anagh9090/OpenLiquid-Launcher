.class public final LP3/n;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public A:I

.field public B:I

.field public C:Z

.field public D:Z

.field public final a:Ljava/util/ArrayList;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:Z

.field public f:I

.field public g:Z

.field public h:I

.field public i:I

.field public j:I

.field public k:I

.field public l:I

.field public m:I

.field public n:I

.field public o:I

.field public p:I

.field public q:Z

.field public r:I

.field public s:Z

.field public t:I

.field public u:I

.field public v:I

.field public w:I

.field public x:I

.field public y:I

.field public z:Z


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LP3/n;->a:Ljava/util/ArrayList;

    .line 11
    .line 12
    const-string v0, ""

    .line 13
    .line 14
    iput-object v0, p0, LP3/n;->b:Ljava/lang/String;

    .line 15
    .line 16
    const-string v0, "sunset_liquid"

    .line 17
    .line 18
    iput-object v0, p0, LP3/n;->c:Ljava/lang/String;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput-object v0, p0, LP3/n;->d:Ljava/lang/String;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    iput-boolean v0, p0, LP3/n;->e:Z

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    iput v1, p0, LP3/n;->f:I

    .line 28
    .line 29
    iput-boolean v0, p0, LP3/n;->g:Z

    .line 30
    .line 31
    const v2, -0xa05718

    .line 32
    .line 33
    .line 34
    iput v2, p0, LP3/n;->h:I

    .line 35
    .line 36
    const/16 v2, 0x94

    .line 37
    .line 38
    iput v2, p0, LP3/n;->i:I

    .line 39
    .line 40
    const/16 v2, 0x58

    .line 41
    .line 42
    iput v2, p0, LP3/n;->j:I

    .line 43
    .line 44
    const/16 v2, 0x46

    .line 45
    .line 46
    iput v2, p0, LP3/n;->k:I

    .line 47
    .line 48
    const/16 v2, 0x2d

    .line 49
    .line 50
    iput v2, p0, LP3/n;->l:I

    .line 51
    .line 52
    const/4 v3, -0x1

    .line 53
    iput v3, p0, LP3/n;->m:I

    .line 54
    .line 55
    iput v0, p0, LP3/n;->n:I

    .line 56
    .line 57
    iput v0, p0, LP3/n;->o:I

    .line 58
    .line 59
    const/16 v4, 0x64

    .line 60
    .line 61
    iput v4, p0, LP3/n;->p:I

    .line 62
    .line 63
    iput-boolean v1, p0, LP3/n;->q:Z

    .line 64
    .line 65
    iput v4, p0, LP3/n;->r:I

    .line 66
    .line 67
    iput-boolean v1, p0, LP3/n;->s:Z

    .line 68
    .line 69
    iput v3, p0, LP3/n;->t:I

    .line 70
    .line 71
    iput v0, p0, LP3/n;->u:I

    .line 72
    .line 73
    iput v0, p0, LP3/n;->v:I

    .line 74
    .line 75
    const/16 v3, 0x32

    .line 76
    .line 77
    iput v3, p0, LP3/n;->w:I

    .line 78
    .line 79
    const/16 v3, 0x3e

    .line 80
    .line 81
    iput v3, p0, LP3/n;->x:I

    .line 82
    .line 83
    iput v2, p0, LP3/n;->y:I

    .line 84
    .line 85
    iput-boolean v0, p0, LP3/n;->z:Z

    .line 86
    .line 87
    const/4 v2, 0x5

    .line 88
    iput v2, p0, LP3/n;->A:I

    .line 89
    .line 90
    iput v0, p0, LP3/n;->B:I

    .line 91
    .line 92
    iput-boolean v1, p0, LP3/n;->C:Z

    .line 93
    .line 94
    iput-boolean v1, p0, LP3/n;->D:Z

    .line 95
    .line 96
    return-void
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

.method public static b(III)I
    .locals 0

    .line 1
    invoke-static {p2, p0}, Ljava/lang/Math;->min(II)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p1, p0}, Ljava/lang/Math;->max(II)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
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
.end method


# virtual methods
.method public final a(LP3/l;)V
    .locals 6

    .line 1
    iget-object v0, p1, LP3/l;->a:Ljava/lang/String;

    .line 2
    .line 3
    iput-object v0, p0, LP3/n;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v0, p1, LP3/l;->e:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, LP3/n;->c:Ljava/lang/String;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, LP3/n;->d:Ljava/lang/String;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, LP3/n;->e:Z

    .line 14
    .line 15
    iget v1, p1, LP3/l;->h:I

    .line 16
    .line 17
    iput v1, p0, LP3/n;->f:I

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    iput-boolean v1, p0, LP3/n;->g:Z

    .line 21
    .line 22
    iget v2, p1, LP3/l;->i:I

    .line 23
    .line 24
    iput v2, p0, LP3/n;->u:I

    .line 25
    .line 26
    iget v2, p1, LP3/l;->j:I

    .line 27
    .line 28
    const/16 v3, 0x64

    .line 29
    .line 30
    invoke-static {v2, v1, v3}, LP3/n;->b(III)I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    iput v2, p0, LP3/n;->k:I

    .line 35
    .line 36
    iget v2, p1, LP3/l;->k:I

    .line 37
    .line 38
    invoke-static {v2, v1, v3}, LP3/n;->b(III)I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    iput v2, p0, LP3/n;->v:I

    .line 43
    .line 44
    iget v2, p1, LP3/l;->l:I

    .line 45
    .line 46
    invoke-static {v2, v1, v3}, LP3/n;->b(III)I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    iput v2, p0, LP3/n;->w:I

    .line 51
    .line 52
    iget v2, p1, LP3/l;->m:I

    .line 53
    .line 54
    invoke-static {v2, v1, v3}, LP3/n;->b(III)I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    iput v2, p0, LP3/n;->x:I

    .line 59
    .line 60
    iget v2, p1, LP3/l;->n:I

    .line 61
    .line 62
    const/16 v4, 0x168

    .line 63
    .line 64
    invoke-static {v2, v1, v4}, LP3/n;->b(III)I

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    iput v2, p0, LP3/n;->y:I

    .line 69
    .line 70
    iget v2, p1, LP3/l;->o:I

    .line 71
    .line 72
    invoke-static {v2, v1, v3}, LP3/n;->b(III)I

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    iput v2, p0, LP3/n;->l:I

    .line 77
    .line 78
    iget v2, p1, LP3/l;->p:I

    .line 79
    .line 80
    const/high16 v4, -0x1000000

    .line 81
    .line 82
    or-int/2addr v2, v4

    .line 83
    iput v2, p0, LP3/n;->h:I

    .line 84
    .line 85
    iget v2, p0, LP3/n;->u:I

    .line 86
    .line 87
    if-eqz v2, :cond_1

    .line 88
    .line 89
    iget v2, p0, LP3/n;->f:I

    .line 90
    .line 91
    const/4 v5, 0x3

    .line 92
    if-ne v2, v5, :cond_0

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_0
    const/4 v0, 0x0

    .line 96
    :cond_1
    :goto_0
    if-eqz v0, :cond_2

    .line 97
    .line 98
    iget v2, p1, LP3/l;->q:I

    .line 99
    .line 100
    or-int/2addr v2, v4

    .line 101
    goto :goto_1

    .line 102
    :cond_2
    const/4 v2, -0x1

    .line 103
    :goto_1
    iput v2, p0, LP3/n;->m:I

    .line 104
    .line 105
    if-eqz v0, :cond_3

    .line 106
    .line 107
    iget v0, p1, LP3/l;->r:I

    .line 108
    .line 109
    invoke-static {v0, v1, v3}, LP3/n;->b(III)I

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    :cond_3
    iput v1, p0, LP3/n;->n:I

    .line 114
    .line 115
    iget v0, p1, LP3/l;->s:I

    .line 116
    .line 117
    iput v0, p0, LP3/n;->o:I

    .line 118
    .line 119
    iget p1, p1, LP3/l;->t:I

    .line 120
    .line 121
    iput p1, p0, LP3/n;->B:I

    .line 122
    .line 123
    const/16 p1, 0xf

    .line 124
    .line 125
    invoke-virtual {p0, p1}, LP3/n;->f(I)V

    .line 126
    .line 127
    .line 128
    return-void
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
.end method

.method public final c()LP3/n;
    .locals 2

    .line 1
    new-instance v0, LP3/n;

    .line 2
    .line 3
    invoke-direct {v0}, LP3/n;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LP3/n;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v1, v0, LP3/n;->b:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v1, p0, LP3/n;->c:Ljava/lang/String;

    .line 11
    .line 12
    iput-object v1, v0, LP3/n;->c:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v1, p0, LP3/n;->d:Ljava/lang/String;

    .line 15
    .line 16
    iput-object v1, v0, LP3/n;->d:Ljava/lang/String;

    .line 17
    .line 18
    iget-boolean v1, p0, LP3/n;->e:Z

    .line 19
    .line 20
    iput-boolean v1, v0, LP3/n;->e:Z

    .line 21
    .line 22
    iget v1, p0, LP3/n;->f:I

    .line 23
    .line 24
    iput v1, v0, LP3/n;->f:I

    .line 25
    .line 26
    iget-boolean v1, p0, LP3/n;->g:Z

    .line 27
    .line 28
    iput-boolean v1, v0, LP3/n;->g:Z

    .line 29
    .line 30
    iget v1, p0, LP3/n;->h:I

    .line 31
    .line 32
    iput v1, v0, LP3/n;->h:I

    .line 33
    .line 34
    iget v1, p0, LP3/n;->i:I

    .line 35
    .line 36
    iput v1, v0, LP3/n;->i:I

    .line 37
    .line 38
    iget v1, p0, LP3/n;->j:I

    .line 39
    .line 40
    iput v1, v0, LP3/n;->j:I

    .line 41
    .line 42
    iget v1, p0, LP3/n;->k:I

    .line 43
    .line 44
    iput v1, v0, LP3/n;->k:I

    .line 45
    .line 46
    iget v1, p0, LP3/n;->l:I

    .line 47
    .line 48
    iput v1, v0, LP3/n;->l:I

    .line 49
    .line 50
    iget v1, p0, LP3/n;->m:I

    .line 51
    .line 52
    iput v1, v0, LP3/n;->m:I

    .line 53
    .line 54
    iget v1, p0, LP3/n;->n:I

    .line 55
    .line 56
    iput v1, v0, LP3/n;->n:I

    .line 57
    .line 58
    iget v1, p0, LP3/n;->o:I

    .line 59
    .line 60
    iput v1, v0, LP3/n;->o:I

    .line 61
    .line 62
    iget v1, p0, LP3/n;->p:I

    .line 63
    .line 64
    iput v1, v0, LP3/n;->p:I

    .line 65
    .line 66
    iget-boolean v1, p0, LP3/n;->q:Z

    .line 67
    .line 68
    iput-boolean v1, v0, LP3/n;->q:Z

    .line 69
    .line 70
    iget v1, p0, LP3/n;->r:I

    .line 71
    .line 72
    iput v1, v0, LP3/n;->r:I

    .line 73
    .line 74
    iget-boolean v1, p0, LP3/n;->s:Z

    .line 75
    .line 76
    iput-boolean v1, v0, LP3/n;->s:Z

    .line 77
    .line 78
    iget v1, p0, LP3/n;->t:I

    .line 79
    .line 80
    iput v1, v0, LP3/n;->t:I

    .line 81
    .line 82
    iget v1, p0, LP3/n;->u:I

    .line 83
    .line 84
    iput v1, v0, LP3/n;->u:I

    .line 85
    .line 86
    iget v1, p0, LP3/n;->v:I

    .line 87
    .line 88
    iput v1, v0, LP3/n;->v:I

    .line 89
    .line 90
    iget v1, p0, LP3/n;->w:I

    .line 91
    .line 92
    iput v1, v0, LP3/n;->w:I

    .line 93
    .line 94
    iget v1, p0, LP3/n;->x:I

    .line 95
    .line 96
    iput v1, v0, LP3/n;->x:I

    .line 97
    .line 98
    iget v1, p0, LP3/n;->y:I

    .line 99
    .line 100
    iput v1, v0, LP3/n;->y:I

    .line 101
    .line 102
    iget-boolean v1, p0, LP3/n;->z:Z

    .line 103
    .line 104
    iput-boolean v1, v0, LP3/n;->z:Z

    .line 105
    .line 106
    iget v1, p0, LP3/n;->A:I

    .line 107
    .line 108
    iput v1, v0, LP3/n;->A:I

    .line 109
    .line 110
    iget v1, p0, LP3/n;->B:I

    .line 111
    .line 112
    iput v1, v0, LP3/n;->B:I

    .line 113
    .line 114
    iget-boolean v1, p0, LP3/n;->C:Z

    .line 115
    .line 116
    iput-boolean v1, v0, LP3/n;->C:Z

    .line 117
    .line 118
    iget-boolean v1, p0, LP3/n;->D:Z

    .line 119
    .line 120
    iput-boolean v1, v0, LP3/n;->D:Z

    .line 121
    .line 122
    return-object v0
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

.method public final d()V
    .locals 4

    .line 1
    iget-object v0, p0, LP3/n;->b:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, LP3/n;->b:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {v0}, LP3/g;->c(Ljava/lang/String;)LP3/l;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-object v1, p0, LP3/n;->d:Ljava/lang/String;

    .line 19
    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    iget-object v1, p0, LP3/n;->c:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v2, v0, LP3/l;->e:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {v1, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    iget v1, p0, LP3/n;->f:I

    .line 33
    .line 34
    iget v2, v0, LP3/l;->h:I

    .line 35
    .line 36
    if-ne v1, v2, :cond_1

    .line 37
    .line 38
    iget v1, p0, LP3/n;->u:I

    .line 39
    .line 40
    iget v2, v0, LP3/l;->i:I

    .line 41
    .line 42
    if-ne v1, v2, :cond_1

    .line 43
    .line 44
    iget v1, p0, LP3/n;->k:I

    .line 45
    .line 46
    iget v2, v0, LP3/l;->j:I

    .line 47
    .line 48
    if-ne v1, v2, :cond_1

    .line 49
    .line 50
    iget v1, p0, LP3/n;->v:I

    .line 51
    .line 52
    iget v2, v0, LP3/l;->k:I

    .line 53
    .line 54
    if-ne v1, v2, :cond_1

    .line 55
    .line 56
    iget v1, p0, LP3/n;->w:I

    .line 57
    .line 58
    iget v2, v0, LP3/l;->l:I

    .line 59
    .line 60
    if-ne v1, v2, :cond_1

    .line 61
    .line 62
    iget v1, p0, LP3/n;->x:I

    .line 63
    .line 64
    iget v2, v0, LP3/l;->m:I

    .line 65
    .line 66
    if-ne v1, v2, :cond_1

    .line 67
    .line 68
    iget v1, p0, LP3/n;->y:I

    .line 69
    .line 70
    iget v2, v0, LP3/l;->n:I

    .line 71
    .line 72
    if-ne v1, v2, :cond_1

    .line 73
    .line 74
    iget v1, p0, LP3/n;->l:I

    .line 75
    .line 76
    iget v2, v0, LP3/l;->o:I

    .line 77
    .line 78
    if-ne v1, v2, :cond_1

    .line 79
    .line 80
    iget v1, p0, LP3/n;->m:I

    .line 81
    .line 82
    const v2, 0xffffff

    .line 83
    .line 84
    .line 85
    and-int/2addr v1, v2

    .line 86
    iget v3, v0, LP3/l;->q:I

    .line 87
    .line 88
    and-int/2addr v2, v3

    .line 89
    if-ne v1, v2, :cond_1

    .line 90
    .line 91
    iget v1, p0, LP3/n;->n:I

    .line 92
    .line 93
    iget v2, v0, LP3/l;->r:I

    .line 94
    .line 95
    if-ne v1, v2, :cond_1

    .line 96
    .line 97
    iget v1, p0, LP3/n;->o:I

    .line 98
    .line 99
    iget v2, v0, LP3/l;->s:I

    .line 100
    .line 101
    if-ne v1, v2, :cond_1

    .line 102
    .line 103
    iget v1, p0, LP3/n;->B:I

    .line 104
    .line 105
    iget v0, v0, LP3/l;->t:I

    .line 106
    .line 107
    if-ne v1, v0, :cond_1

    .line 108
    .line 109
    return-void

    .line 110
    :cond_1
    const-string v0, ""

    .line 111
    .line 112
    iput-object v0, p0, LP3/n;->b:Ljava/lang/String;

    .line 113
    .line 114
    return-void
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
.end method

.method public final e()I
    .locals 2

    .line 1
    iget v0, p0, LP3/n;->u:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, LP3/n;->f:I

    .line 6
    .line 7
    const/4 v1, 0x3

    .line 8
    if-ne v0, v1, :cond_1

    .line 9
    .line 10
    :cond_0
    iget v0, p0, LP3/n;->n:I

    .line 11
    .line 12
    if-gtz v0, :cond_2

    .line 13
    .line 14
    :cond_1
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_2
    iget v1, p0, LP3/n;->m:I

    .line 17
    .line 18
    invoke-static {v1, v0}, Lw3/P;->d(II)I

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

.method public final f(I)V
    .locals 11

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto/16 :goto_2

    .line 4
    .line 5
    :cond_0
    iget-object v0, p0, LP3/n;->a:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    if-ge v3, v1, :cond_b

    .line 14
    .line 15
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    check-cast v4, LP3/m;

    .line 20
    .line 21
    move-object v6, v4

    .line 22
    check-cast v6, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 23
    .line 24
    iget-object v4, v6, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->n0:Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;

    .line 25
    .line 26
    invoke-virtual {v4, p0, p1}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->a(LP3/n;I)V

    .line 27
    .line 28
    .line 29
    iget-object v4, v6, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->m0:Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;

    .line 30
    .line 31
    invoke-virtual {v4, p0}, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->a(LP3/n;)V

    .line 32
    .line 33
    .line 34
    iget-boolean v4, v6, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->C0:Z

    .line 35
    .line 36
    if-eqz v4, :cond_1

    .line 37
    .line 38
    goto/16 :goto_1

    .line 39
    .line 40
    :cond_1
    iget-object v4, v6, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->x0:LO3/b;

    .line 41
    .line 42
    if-eqz v4, :cond_2

    .line 43
    .line 44
    iget-object v5, p0, LP3/n;->b:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v4, v5}, LO3/b;->u(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    and-int/lit8 v4, p1, 0x6

    .line 50
    .line 51
    if-eqz v4, :cond_5

    .line 52
    .line 53
    iget-object v4, v6, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->t0:LQ3/n;

    .line 54
    .line 55
    if-eqz v4, :cond_3

    .line 56
    .line 57
    invoke-virtual {v4, p0}, LQ3/n;->b(LP3/n;)V

    .line 58
    .line 59
    .line 60
    :cond_3
    iget-object v4, v6, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->u0:LQ3/g;

    .line 61
    .line 62
    if-eqz v4, :cond_4

    .line 63
    .line 64
    invoke-virtual {v4, p0}, LQ3/g;->b(LP3/n;)V

    .line 65
    .line 66
    .line 67
    :cond_4
    iget-object v4, v6, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->v0:LQ3/e;

    .line 68
    .line 69
    if-eqz v4, :cond_5

    .line 70
    .line 71
    invoke-virtual {v4, p0}, LQ3/e;->c(LP3/n;)V

    .line 72
    .line 73
    .line 74
    :cond_5
    and-int/lit8 v4, p1, 0x4

    .line 75
    .line 76
    if-eqz v4, :cond_6

    .line 77
    .line 78
    invoke-virtual {v6}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->P()V

    .line 79
    .line 80
    .line 81
    iget v4, p0, LP3/n;->v:I

    .line 82
    .line 83
    div-int/lit8 v5, v4, 0x5

    .line 84
    .line 85
    iget v7, v6, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->I0:I

    .line 86
    .line 87
    if-eq v5, v7, :cond_6

    .line 88
    .line 89
    iput v5, v6, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->I0:I

    .line 90
    .line 91
    invoke-virtual {v6, v4}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K(I)V

    .line 92
    .line 93
    .line 94
    :cond_6
    and-int/lit8 v4, p1, 0x1

    .line 95
    .line 96
    if-eqz v4, :cond_a

    .line 97
    .line 98
    invoke-static {p0}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->F(LP3/n;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    iget-object v5, v6, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->Y:Ljava/lang/String;

    .line 103
    .line 104
    invoke-static {v4, v5}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    const/4 v5, 0x1

    .line 109
    if-nez v4, :cond_7

    .line 110
    .line 111
    invoke-virtual {v6, v2, v5}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->J(ZZ)V

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_7
    iget v9, p0, LP3/n;->k:I

    .line 116
    .line 117
    div-int/lit8 v4, v9, 0x5

    .line 118
    .line 119
    iget v7, v6, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->X:I

    .line 120
    .line 121
    if-eq v4, v7, :cond_a

    .line 122
    .line 123
    iput v4, v6, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->X:I

    .line 124
    .line 125
    iget-object v4, v6, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->a0:Landroid/graphics/Bitmap;

    .line 126
    .line 127
    if-eqz v4, :cond_a

    .line 128
    .line 129
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 130
    .line 131
    .line 132
    move-result v7

    .line 133
    if-eqz v7, :cond_8

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_8
    iget v7, v6, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->W:I

    .line 137
    .line 138
    add-int/2addr v7, v5

    .line 139
    iput v7, v6, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->W:I

    .line 140
    .line 141
    :try_start_0
    sget-object v5, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 142
    .line 143
    invoke-virtual {v4, v5, v2}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    .line 144
    .line 145
    .line 146
    move-result-object v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 147
    if-nez v8, :cond_9

    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_9
    new-instance v5, Lcom/anagh/openliquid/themestudio/g;

    .line 151
    .line 152
    const/4 v10, 0x0

    .line 153
    invoke-direct/range {v5 .. v10}, Lcom/anagh/openliquid/themestudio/g;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;ILandroid/graphics/Bitmap;II)V

    .line 154
    .line 155
    .line 156
    iget-object v4, v6, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->G:Ljava/util/concurrent/ExecutorService;

    .line 157
    .line 158
    invoke-interface {v4, v5}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 159
    .line 160
    .line 161
    :catchall_0
    :cond_a
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 162
    .line 163
    goto/16 :goto_0

    .line 164
    .line 165
    :cond_b
    :goto_2
    return-void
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

.method public final g(I)V
    .locals 2

    .line 1
    const/16 v0, 0x168

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p1, v1, v0}, LP3/n;->b(III)I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    iget v0, p0, LP3/n;->y:I

    .line 9
    .line 10
    if-ne v0, p1, :cond_1

    .line 11
    .line 12
    iget-boolean v0, p0, LP3/n;->z:Z

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 20
    :goto_1
    iput p1, p0, LP3/n;->y:I

    .line 21
    .line 22
    iput-boolean v1, p0, LP3/n;->z:Z

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0}, LP3/n;->d()V

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x4

    .line 30
    invoke-virtual {p0, p1}, LP3/n;->f(I)V

    .line 31
    .line 32
    .line 33
    :cond_2
    return-void
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
