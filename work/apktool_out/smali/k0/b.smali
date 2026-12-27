.class public final Lk0/b;
.super LI4/e;
.source "SourceFile"

# interfaces
.implements LH4/l;


# instance fields
.field public final synthetic l:Lt/h;

.field public final synthetic m:LP4/w;


# direct methods
.method public constructor <init>(Lt/h;LP4/w;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lk0/b;->l:Lt/h;

    .line 2
    .line 3
    iput-object p2, p0, Lk0/b;->m:LP4/w;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, LI4/e;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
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


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    iget-object v0, p0, Lk0/b;->l:Lt/h;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    instance-of v3, p1, Ljava/util/concurrent/CancellationException;

    .line 10
    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    iput-boolean v2, v0, Lt/h;->d:Z

    .line 14
    .line 15
    iget-object p1, v0, Lt/h;->b:Lt/j;

    .line 16
    .line 17
    if-eqz p1, :cond_6

    .line 18
    .line 19
    iget-object p1, p1, Lt/j;->l:Lt/i;

    .line 20
    .line 21
    invoke-virtual {p1, v2}, Lt/g;->cancel(Z)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_6

    .line 26
    .line 27
    iput-object v1, v0, Lt/h;->a:Ljava/lang/Object;

    .line 28
    .line 29
    iput-object v1, v0, Lt/h;->b:Lt/j;

    .line 30
    .line 31
    iput-object v1, v0, Lt/h;->c:Lt/k;

    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_0
    iput-boolean v2, v0, Lt/h;->d:Z

    .line 35
    .line 36
    iget-object v2, v0, Lt/h;->b:Lt/j;

    .line 37
    .line 38
    if-eqz v2, :cond_6

    .line 39
    .line 40
    iget-object v2, v2, Lt/j;->l:Lt/i;

    .line 41
    .line 42
    invoke-virtual {v2, p1}, Lt/g;->i(Ljava/lang/Throwable;)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_6

    .line 47
    .line 48
    iput-object v1, v0, Lt/h;->a:Ljava/lang/Object;

    .line 49
    .line 50
    iput-object v1, v0, Lt/h;->b:Lt/j;

    .line 51
    .line 52
    iput-object v1, v0, Lt/h;->c:Lt/k;

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_1
    iget-object p1, p0, Lk0/b;->m:LP4/w;

    .line 56
    .line 57
    invoke-virtual {p1}, LP4/V;->s()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    instance-of v3, p1, LP4/H;

    .line 62
    .line 63
    if-nez v3, :cond_8

    .line 64
    .line 65
    instance-of v3, p1, LP4/j;

    .line 66
    .line 67
    if-nez v3, :cond_7

    .line 68
    .line 69
    instance-of v3, p1, LP4/I;

    .line 70
    .line 71
    if-eqz v3, :cond_2

    .line 72
    .line 73
    move-object v3, p1

    .line 74
    check-cast v3, LP4/I;

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    move-object v3, v1

    .line 78
    :goto_0
    if-eqz v3, :cond_4

    .line 79
    .line 80
    iget-object v3, v3, LP4/I;->a:LP4/H;

    .line 81
    .line 82
    if-nez v3, :cond_3

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_3
    move-object p1, v3

    .line 86
    :cond_4
    :goto_1
    iput-boolean v2, v0, Lt/h;->d:Z

    .line 87
    .line 88
    iget-object v2, v0, Lt/h;->b:Lt/j;

    .line 89
    .line 90
    if-eqz v2, :cond_6

    .line 91
    .line 92
    iget-object v2, v2, Lt/j;->l:Lt/i;

    .line 93
    .line 94
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    if-nez p1, :cond_5

    .line 98
    .line 99
    sget-object p1, Lt/g;->q:Ljava/lang/Object;

    .line 100
    .line 101
    :cond_5
    sget-object v3, Lt/g;->p:Lc2/a;

    .line 102
    .line 103
    invoke-virtual {v3, v2, v1, p1}, Lc2/a;->f(Lt/g;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    if-eqz p1, :cond_6

    .line 108
    .line 109
    invoke-static {v2}, Lt/g;->c(Lt/g;)V

    .line 110
    .line 111
    .line 112
    iput-object v1, v0, Lt/h;->a:Ljava/lang/Object;

    .line 113
    .line 114
    iput-object v1, v0, Lt/h;->b:Lt/j;

    .line 115
    .line 116
    iput-object v1, v0, Lt/h;->c:Lt/k;

    .line 117
    .line 118
    :cond_6
    :goto_2
    sget-object p1, Lv4/f;->b:Lv4/f;

    .line 119
    .line 120
    return-object p1

    .line 121
    :cond_7
    check-cast p1, LP4/j;

    .line 122
    .line 123
    iget-object p1, p1, LP4/j;->a:Ljava/lang/Throwable;

    .line 124
    .line 125
    throw p1

    .line 126
    :cond_8
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 127
    .line 128
    const-string v0, "This job has not completed yet"

    .line 129
    .line 130
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    throw p1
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
