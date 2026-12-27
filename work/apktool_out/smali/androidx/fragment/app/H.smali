.class public final Landroidx/fragment/app/H;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lm2/h;

.field public final b:Lg2/e;

.field public final c:Landroidx/fragment/app/o;

.field public d:Z

.field public e:I


# direct methods
.method public constructor <init>(Lm2/h;Lg2/e;Landroidx/fragment/app/o;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/H;->d:Z

    const/4 v0, -0x1

    .line 3
    iput v0, p0, Landroidx/fragment/app/H;->e:I

    .line 4
    iput-object p1, p0, Landroidx/fragment/app/H;->a:Lm2/h;

    .line 5
    iput-object p2, p0, Landroidx/fragment/app/H;->b:Lg2/e;

    .line 6
    iput-object p3, p0, Landroidx/fragment/app/H;->c:Landroidx/fragment/app/o;

    return-void
.end method

.method public constructor <init>(Lm2/h;Lg2/e;Landroidx/fragment/app/o;Landroidx/fragment/app/G;)V
    .locals 2

    .line 32
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 33
    iput-boolean v0, p0, Landroidx/fragment/app/H;->d:Z

    const/4 v1, -0x1

    .line 34
    iput v1, p0, Landroidx/fragment/app/H;->e:I

    .line 35
    iput-object p1, p0, Landroidx/fragment/app/H;->a:Lm2/h;

    .line 36
    iput-object p2, p0, Landroidx/fragment/app/H;->b:Lg2/e;

    .line 37
    iput-object p3, p0, Landroidx/fragment/app/H;->c:Landroidx/fragment/app/o;

    const/4 p1, 0x0

    .line 38
    iput-object p1, p3, Landroidx/fragment/app/o;->m:Landroid/util/SparseArray;

    .line 39
    iput-object p1, p3, Landroidx/fragment/app/o;->n:Landroid/os/Bundle;

    .line 40
    iput v0, p3, Landroidx/fragment/app/o;->B:I

    .line 41
    iput-boolean v0, p3, Landroidx/fragment/app/o;->y:Z

    .line 42
    iput-boolean v0, p3, Landroidx/fragment/app/o;->v:Z

    .line 43
    iget-object p2, p3, Landroidx/fragment/app/o;->r:Landroidx/fragment/app/o;

    if-eqz p2, :cond_0

    iget-object p2, p2, Landroidx/fragment/app/o;->p:Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p2, p1

    :goto_0
    iput-object p2, p3, Landroidx/fragment/app/o;->s:Ljava/lang/String;

    .line 44
    iput-object p1, p3, Landroidx/fragment/app/o;->r:Landroidx/fragment/app/o;

    .line 45
    iget-object p1, p4, Landroidx/fragment/app/G;->w:Landroid/os/Bundle;

    if-eqz p1, :cond_1

    .line 46
    iput-object p1, p3, Landroidx/fragment/app/o;->l:Landroid/os/Bundle;

    return-void

    .line 47
    :cond_1
    new-instance p1, Landroid/os/Bundle;

    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    iput-object p1, p3, Landroidx/fragment/app/o;->l:Landroid/os/Bundle;

    return-void
.end method

.method public constructor <init>(Lm2/h;Lg2/e;Ljava/lang/ClassLoader;Landroidx/fragment/app/v;Landroidx/fragment/app/G;)V
    .locals 1

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Landroidx/fragment/app/H;->d:Z

    const/4 v0, -0x1

    .line 9
    iput v0, p0, Landroidx/fragment/app/H;->e:I

    .line 10
    iput-object p1, p0, Landroidx/fragment/app/H;->a:Lm2/h;

    .line 11
    iput-object p2, p0, Landroidx/fragment/app/H;->b:Lg2/e;

    .line 12
    iget-object p1, p5, Landroidx/fragment/app/G;->k:Ljava/lang/String;

    invoke-virtual {p4, p1}, Landroidx/fragment/app/v;->a(Ljava/lang/String;)Landroidx/fragment/app/o;

    move-result-object p1

    iput-object p1, p0, Landroidx/fragment/app/H;->c:Landroidx/fragment/app/o;

    .line 13
    iget-object p2, p5, Landroidx/fragment/app/G;->t:Landroid/os/Bundle;

    if-eqz p2, :cond_0

    .line 14
    invoke-virtual {p2, p3}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 15
    :cond_0
    invoke-virtual {p1, p2}, Landroidx/fragment/app/o;->R(Landroid/os/Bundle;)V

    .line 16
    iget-object p2, p5, Landroidx/fragment/app/G;->l:Ljava/lang/String;

    iput-object p2, p1, Landroidx/fragment/app/o;->p:Ljava/lang/String;

    .line 17
    iget-boolean p2, p5, Landroidx/fragment/app/G;->m:Z

    iput-boolean p2, p1, Landroidx/fragment/app/o;->x:Z

    const/4 p2, 0x1

    .line 18
    iput-boolean p2, p1, Landroidx/fragment/app/o;->z:Z

    .line 19
    iget p2, p5, Landroidx/fragment/app/G;->n:I

    iput p2, p1, Landroidx/fragment/app/o;->G:I

    .line 20
    iget p2, p5, Landroidx/fragment/app/G;->o:I

    iput p2, p1, Landroidx/fragment/app/o;->H:I

    .line 21
    iget-object p2, p5, Landroidx/fragment/app/G;->p:Ljava/lang/String;

    iput-object p2, p1, Landroidx/fragment/app/o;->I:Ljava/lang/String;

    .line 22
    iget-boolean p2, p5, Landroidx/fragment/app/G;->q:Z

    iput-boolean p2, p1, Landroidx/fragment/app/o;->L:Z

    .line 23
    iget-boolean p2, p5, Landroidx/fragment/app/G;->r:Z

    iput-boolean p2, p1, Landroidx/fragment/app/o;->w:Z

    .line 24
    iget-boolean p2, p5, Landroidx/fragment/app/G;->s:Z

    iput-boolean p2, p1, Landroidx/fragment/app/o;->K:Z

    .line 25
    iget-boolean p2, p5, Landroidx/fragment/app/G;->u:Z

    iput-boolean p2, p1, Landroidx/fragment/app/o;->J:Z

    .line 26
    invoke-static {}, Landroidx/lifecycle/m;->values()[Landroidx/lifecycle/m;

    move-result-object p2

    iget p3, p5, Landroidx/fragment/app/G;->v:I

    aget-object p2, p2, p3

    iput-object p2, p1, Landroidx/fragment/app/o;->V:Landroidx/lifecycle/m;

    .line 27
    iget-object p2, p5, Landroidx/fragment/app/G;->w:Landroid/os/Bundle;

    if-eqz p2, :cond_1

    .line 28
    iput-object p2, p1, Landroidx/fragment/app/o;->l:Landroid/os/Bundle;

    goto :goto_0

    .line 29
    :cond_1
    new-instance p2, Landroid/os/Bundle;

    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    iput-object p2, p1, Landroidx/fragment/app/o;->l:Landroid/os/Bundle;

    :goto_0
    const/4 p2, 0x2

    .line 30
    invoke-static {p2}, Landroidx/fragment/app/B;->A(I)Z

    move-result p2

    if-eqz p2, :cond_2

    .line 31
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    :cond_2
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 6

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/B;->A(I)Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    iget-object v2, p0, Landroidx/fragment/app/H;->c:Landroidx/fragment/app/o;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v1, v2, Landroidx/fragment/app/o;->l:Landroid/os/Bundle;

    .line 14
    .line 15
    iget-object v1, v2, Landroidx/fragment/app/o;->E:Landroidx/fragment/app/B;

    .line 16
    .line 17
    invoke-virtual {v1}, Landroidx/fragment/app/B;->F()V

    .line 18
    .line 19
    .line 20
    iput v0, v2, Landroidx/fragment/app/o;->k:I

    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    iput-boolean v1, v2, Landroidx/fragment/app/o;->N:Z

    .line 24
    .line 25
    invoke-static {v0}, Landroidx/fragment/app/B;->A(I)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {v2}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    :cond_1
    iget-object v0, v2, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    const/4 v3, 0x0

    .line 38
    if-eqz v0, :cond_5

    .line 39
    .line 40
    iget-object v4, v2, Landroidx/fragment/app/o;->l:Landroid/os/Bundle;

    .line 41
    .line 42
    iget-object v5, v2, Landroidx/fragment/app/o;->m:Landroid/util/SparseArray;

    .line 43
    .line 44
    if-eqz v5, :cond_2

    .line 45
    .line 46
    invoke-virtual {v0, v5}, Landroid/view/View;->restoreHierarchyState(Landroid/util/SparseArray;)V

    .line 47
    .line 48
    .line 49
    iput-object v3, v2, Landroidx/fragment/app/o;->m:Landroid/util/SparseArray;

    .line 50
    .line 51
    :cond_2
    iget-object v0, v2, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 52
    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    iget-object v0, v2, Landroidx/fragment/app/o;->X:Landroidx/fragment/app/J;

    .line 56
    .line 57
    iget-object v5, v2, Landroidx/fragment/app/o;->n:Landroid/os/Bundle;

    .line 58
    .line 59
    iget-object v0, v0, Landroidx/fragment/app/J;->m:Lcom/bumptech/glide/manager/w;

    .line 60
    .line 61
    invoke-virtual {v0, v5}, Lcom/bumptech/glide/manager/w;->d(Landroid/os/Bundle;)V

    .line 62
    .line 63
    .line 64
    iput-object v3, v2, Landroidx/fragment/app/o;->n:Landroid/os/Bundle;

    .line 65
    .line 66
    :cond_3
    iput-boolean v1, v2, Landroidx/fragment/app/o;->N:Z

    .line 67
    .line 68
    invoke-virtual {v2, v4}, Landroidx/fragment/app/o;->H(Landroid/os/Bundle;)V

    .line 69
    .line 70
    .line 71
    iget-boolean v0, v2, Landroidx/fragment/app/o;->N:Z

    .line 72
    .line 73
    if-eqz v0, :cond_4

    .line 74
    .line 75
    iget-object v0, v2, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 76
    .line 77
    if-eqz v0, :cond_5

    .line 78
    .line 79
    iget-object v0, v2, Landroidx/fragment/app/o;->X:Landroidx/fragment/app/J;

    .line 80
    .line 81
    sget-object v4, Landroidx/lifecycle/l;->ON_CREATE:Landroidx/lifecycle/l;

    .line 82
    .line 83
    invoke-virtual {v0, v4}, Landroidx/fragment/app/J;->b(Landroidx/lifecycle/l;)V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_4
    new-instance v0, Landroidx/fragment/app/N;

    .line 88
    .line 89
    new-instance v1, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    const-string v3, "Fragment "

    .line 92
    .line 93
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    const-string v2, " did not call through to super.onViewStateRestored()"

    .line 100
    .line 101
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw v0

    .line 112
    :cond_5
    :goto_0
    iput-object v3, v2, Landroidx/fragment/app/o;->l:Landroid/os/Bundle;

    .line 113
    .line 114
    iget-object v0, v2, Landroidx/fragment/app/o;->E:Landroidx/fragment/app/B;

    .line 115
    .line 116
    iput-boolean v1, v0, Landroidx/fragment/app/B;->y:Z

    .line 117
    .line 118
    iput-boolean v1, v0, Landroidx/fragment/app/B;->z:Z

    .line 119
    .line 120
    iget-object v2, v0, Landroidx/fragment/app/B;->F:Landroidx/fragment/app/D;

    .line 121
    .line 122
    iput-boolean v1, v2, Landroidx/fragment/app/D;->h:Z

    .line 123
    .line 124
    const/4 v2, 0x4

    .line 125
    invoke-virtual {v0, v2}, Landroidx/fragment/app/B;->p(I)V

    .line 126
    .line 127
    .line 128
    iget-object v0, p0, Landroidx/fragment/app/H;->a:Lm2/h;

    .line 129
    .line 130
    invoke-virtual {v0, v1}, Lm2/h;->u(Z)V

    .line 131
    .line 132
    .line 133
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

.method public final b()V
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/H;->b:Lg2/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Landroidx/fragment/app/H;->c:Landroidx/fragment/app/o;

    .line 7
    .line 8
    iget-object v2, v1, Landroidx/fragment/app/o;->O:Landroid/view/ViewGroup;

    .line 9
    .line 10
    const/4 v3, -0x1

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    goto :goto_2

    .line 14
    :cond_0
    iget-object v0, v0, Lg2/e;->l:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    add-int/lit8 v5, v4, -0x1

    .line 23
    .line 24
    :goto_0
    if-ltz v5, :cond_2

    .line 25
    .line 26
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    check-cast v6, Landroidx/fragment/app/o;

    .line 31
    .line 32
    iget-object v7, v6, Landroidx/fragment/app/o;->O:Landroid/view/ViewGroup;

    .line 33
    .line 34
    if-ne v7, v2, :cond_1

    .line 35
    .line 36
    iget-object v6, v6, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 37
    .line 38
    if-eqz v6, :cond_1

    .line 39
    .line 40
    invoke-virtual {v2, v6}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    add-int/lit8 v3, v0, 0x1

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_1
    add-int/lit8 v5, v5, -0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    if-ge v4, v5, :cond_4

    .line 57
    .line 58
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    check-cast v5, Landroidx/fragment/app/o;

    .line 63
    .line 64
    iget-object v6, v5, Landroidx/fragment/app/o;->O:Landroid/view/ViewGroup;

    .line 65
    .line 66
    if-ne v6, v2, :cond_3

    .line 67
    .line 68
    iget-object v5, v5, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 69
    .line 70
    if-eqz v5, :cond_3

    .line 71
    .line 72
    invoke-virtual {v2, v5}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    goto :goto_2

    .line 77
    :cond_3
    goto :goto_1

    .line 78
    :cond_4
    :goto_2
    iget-object v0, v1, Landroidx/fragment/app/o;->O:Landroid/view/ViewGroup;

    .line 79
    .line 80
    iget-object v1, v1, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 81
    .line 82
    invoke-virtual {v0, v1, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 83
    .line 84
    .line 85
    return-void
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

.method public final c()V
    .locals 7

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/B;->A(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    iget-object v1, p0, Landroidx/fragment/app/H;->c:Landroidx/fragment/app/o;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, v1, Landroidx/fragment/app/o;->r:Landroidx/fragment/app/o;

    .line 14
    .line 15
    const-string v2, " that does not belong to this FragmentManager!"

    .line 16
    .line 17
    const-string v3, " declared target fragment "

    .line 18
    .line 19
    iget-object v4, p0, Landroidx/fragment/app/H;->b:Lg2/e;

    .line 20
    .line 21
    const/4 v5, 0x0

    .line 22
    const-string v6, "Fragment "

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    iget-object v0, v0, Landroidx/fragment/app/o;->p:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v4, v4, Lg2/e;->m:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v4, Ljava/util/HashMap;

    .line 31
    .line 32
    invoke-virtual {v4, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroidx/fragment/app/H;

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    iget-object v2, v1, Landroidx/fragment/app/o;->r:Landroidx/fragment/app/o;

    .line 41
    .line 42
    iget-object v2, v2, Landroidx/fragment/app/o;->p:Ljava/lang/String;

    .line 43
    .line 44
    iput-object v2, v1, Landroidx/fragment/app/o;->s:Ljava/lang/String;

    .line 45
    .line 46
    iput-object v5, v1, Landroidx/fragment/app/o;->r:Landroidx/fragment/app/o;

    .line 47
    .line 48
    move-object v5, v0

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    new-instance v4, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    iget-object v1, v1, Landroidx/fragment/app/o;->r:Landroidx/fragment/app/o;

    .line 64
    .line 65
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw v0

    .line 79
    :cond_2
    iget-object v0, v1, Landroidx/fragment/app/o;->s:Ljava/lang/String;

    .line 80
    .line 81
    if-eqz v0, :cond_4

    .line 82
    .line 83
    iget-object v4, v4, Lg2/e;->m:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v4, Ljava/util/HashMap;

    .line 86
    .line 87
    invoke-virtual {v4, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    move-object v5, v0

    .line 92
    check-cast v5, Landroidx/fragment/app/H;

    .line 93
    .line 94
    if-eqz v5, :cond_3

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 98
    .line 99
    new-instance v4, Ljava/lang/StringBuilder;

    .line 100
    .line 101
    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    iget-object v1, v1, Landroidx/fragment/app/o;->s:Ljava/lang/String;

    .line 111
    .line 112
    invoke-static {v4, v1, v2}, Lcom/google/android/gms/internal/ads/Up;->q(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    throw v0

    .line 120
    :cond_4
    :goto_0
    if-eqz v5, :cond_5

    .line 121
    .line 122
    invoke-virtual {v5}, Landroidx/fragment/app/H;->k()V

    .line 123
    .line 124
    .line 125
    :cond_5
    iget-object v0, v1, Landroidx/fragment/app/o;->C:Landroidx/fragment/app/B;

    .line 126
    .line 127
    iget-object v2, v0, Landroidx/fragment/app/B;->n:Landroidx/fragment/app/p;

    .line 128
    .line 129
    iput-object v2, v1, Landroidx/fragment/app/o;->D:Landroidx/fragment/app/p;

    .line 130
    .line 131
    iget-object v0, v0, Landroidx/fragment/app/B;->p:Landroidx/fragment/app/o;

    .line 132
    .line 133
    iput-object v0, v1, Landroidx/fragment/app/o;->F:Landroidx/fragment/app/o;

    .line 134
    .line 135
    iget-object v0, p0, Landroidx/fragment/app/H;->a:Lm2/h;

    .line 136
    .line 137
    const/4 v2, 0x0

    .line 138
    invoke-virtual {v0, v2}, Lm2/h;->D(Z)V

    .line 139
    .line 140
    .line 141
    iget-object v3, v1, Landroidx/fragment/app/o;->a0:Ljava/util/ArrayList;

    .line 142
    .line 143
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 144
    .line 145
    .line 146
    move-result-object v4

    .line 147
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 148
    .line 149
    .line 150
    move-result v5

    .line 151
    if-nez v5, :cond_8

    .line 152
    .line 153
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 154
    .line 155
    .line 156
    iget-object v3, v1, Landroidx/fragment/app/o;->E:Landroidx/fragment/app/B;

    .line 157
    .line 158
    iget-object v4, v1, Landroidx/fragment/app/o;->D:Landroidx/fragment/app/p;

    .line 159
    .line 160
    invoke-virtual {v1}, Landroidx/fragment/app/o;->g()Landroidx/fragment/app/r;

    .line 161
    .line 162
    .line 163
    move-result-object v5

    .line 164
    invoke-virtual {v3, v4, v5, v1}, Landroidx/fragment/app/B;->b(Landroidx/fragment/app/p;Landroidx/fragment/app/r;Landroidx/fragment/app/o;)V

    .line 165
    .line 166
    .line 167
    iput v2, v1, Landroidx/fragment/app/o;->k:I

    .line 168
    .line 169
    iput-boolean v2, v1, Landroidx/fragment/app/o;->N:Z

    .line 170
    .line 171
    iget-object v3, v1, Landroidx/fragment/app/o;->D:Landroidx/fragment/app/p;

    .line 172
    .line 173
    iget-object v3, v3, Landroidx/fragment/app/p;->l:Landroidx/fragment/app/FragmentActivity;

    .line 174
    .line 175
    invoke-virtual {v1, v3}, Landroidx/fragment/app/o;->v(Landroidx/fragment/app/FragmentActivity;)V

    .line 176
    .line 177
    .line 178
    iget-boolean v3, v1, Landroidx/fragment/app/o;->N:Z

    .line 179
    .line 180
    if-eqz v3, :cond_7

    .line 181
    .line 182
    iget-object v3, v1, Landroidx/fragment/app/o;->C:Landroidx/fragment/app/B;

    .line 183
    .line 184
    iget-object v3, v3, Landroidx/fragment/app/B;->l:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 185
    .line 186
    invoke-virtual {v3}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 191
    .line 192
    .line 193
    move-result v4

    .line 194
    if-eqz v4, :cond_6

    .line 195
    .line 196
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    check-cast v4, Landroidx/fragment/app/E;

    .line 201
    .line 202
    invoke-interface {v4}, Landroidx/fragment/app/E;->b()V

    .line 203
    .line 204
    .line 205
    goto :goto_1

    .line 206
    :cond_6
    iget-object v1, v1, Landroidx/fragment/app/o;->E:Landroidx/fragment/app/B;

    .line 207
    .line 208
    iput-boolean v2, v1, Landroidx/fragment/app/B;->y:Z

    .line 209
    .line 210
    iput-boolean v2, v1, Landroidx/fragment/app/B;->z:Z

    .line 211
    .line 212
    iget-object v3, v1, Landroidx/fragment/app/B;->F:Landroidx/fragment/app/D;

    .line 213
    .line 214
    iput-boolean v2, v3, Landroidx/fragment/app/D;->h:Z

    .line 215
    .line 216
    invoke-virtual {v1, v2}, Landroidx/fragment/app/B;->p(I)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v0, v2}, Lm2/h;->v(Z)V

    .line 220
    .line 221
    .line 222
    return-void

    .line 223
    :cond_7
    new-instance v0, Landroidx/fragment/app/N;

    .line 224
    .line 225
    new-instance v2, Ljava/lang/StringBuilder;

    .line 226
    .line 227
    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    const-string v1, " did not call through to super.onAttach()"

    .line 234
    .line 235
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    throw v0

    .line 246
    :cond_8
    invoke-static {v4}, Lk0/a;->m(Ljava/util/Iterator;)Ljava/lang/ClassCastException;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    throw v0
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

.method public final d()I
    .locals 14

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/H;->c:Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/fragment/app/o;->C:Landroidx/fragment/app/B;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    iget v0, v0, Landroidx/fragment/app/o;->k:I

    .line 8
    .line 9
    return v0

    .line 10
    :cond_0
    iget v1, p0, Landroidx/fragment/app/H;->e:I

    .line 11
    .line 12
    iget-object v2, v0, Landroidx/fragment/app/o;->V:Landroidx/lifecycle/m;

    .line 13
    .line 14
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    const/4 v3, 0x2

    .line 19
    const/4 v4, 0x3

    .line 20
    const/4 v5, 0x1

    .line 21
    const/4 v6, 0x0

    .line 22
    const/4 v7, 0x5

    .line 23
    const/4 v8, -0x1

    .line 24
    const/4 v9, 0x4

    .line 25
    if-eq v2, v5, :cond_3

    .line 26
    .line 27
    if-eq v2, v3, :cond_2

    .line 28
    .line 29
    if-eq v2, v4, :cond_1

    .line 30
    .line 31
    if-eq v2, v9, :cond_4

    .line 32
    .line 33
    invoke-static {v1, v8}, Ljava/lang/Math;->min(II)I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-static {v1, v7}, Ljava/lang/Math;->min(II)I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    invoke-static {v1, v5}, Ljava/lang/Math;->min(II)I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    goto :goto_0

    .line 48
    :cond_3
    invoke-static {v1, v6}, Ljava/lang/Math;->min(II)I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    :cond_4
    :goto_0
    iget-boolean v2, v0, Landroidx/fragment/app/o;->x:Z

    .line 53
    .line 54
    if-eqz v2, :cond_7

    .line 55
    .line 56
    iget-boolean v2, v0, Landroidx/fragment/app/o;->y:Z

    .line 57
    .line 58
    if-eqz v2, :cond_5

    .line 59
    .line 60
    iget v1, p0, Landroidx/fragment/app/H;->e:I

    .line 61
    .line 62
    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    iget-object v2, v0, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 67
    .line 68
    if-eqz v2, :cond_7

    .line 69
    .line 70
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    if-nez v2, :cond_7

    .line 75
    .line 76
    invoke-static {v1, v3}, Ljava/lang/Math;->min(II)I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    goto :goto_1

    .line 81
    :cond_5
    iget v2, p0, Landroidx/fragment/app/H;->e:I

    .line 82
    .line 83
    if-ge v2, v9, :cond_6

    .line 84
    .line 85
    iget v2, v0, Landroidx/fragment/app/o;->k:I

    .line 86
    .line 87
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    goto :goto_1

    .line 92
    :cond_6
    invoke-static {v1, v5}, Ljava/lang/Math;->min(II)I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    :cond_7
    :goto_1
    iget-boolean v2, v0, Landroidx/fragment/app/o;->v:Z

    .line 97
    .line 98
    if-nez v2, :cond_8

    .line 99
    .line 100
    invoke-static {v1, v5}, Ljava/lang/Math;->min(II)I

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    :cond_8
    iget-object v2, v0, Landroidx/fragment/app/o;->O:Landroid/view/ViewGroup;

    .line 105
    .line 106
    if-eqz v2, :cond_e

    .line 107
    .line 108
    invoke-virtual {v0}, Landroidx/fragment/app/o;->o()Landroidx/fragment/app/B;

    .line 109
    .line 110
    .line 111
    move-result-object v10

    .line 112
    invoke-virtual {v10}, Landroidx/fragment/app/B;->z()LT1/j;

    .line 113
    .line 114
    .line 115
    move-result-object v10

    .line 116
    invoke-static {v2, v10}, Landroidx/fragment/app/h;->f(Landroid/view/ViewGroup;LT1/j;)Landroidx/fragment/app/h;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v2, v0}, Landroidx/fragment/app/h;->d(Landroidx/fragment/app/o;)Landroidx/fragment/app/M;

    .line 124
    .line 125
    .line 126
    move-result-object v10

    .line 127
    if-eqz v10, :cond_9

    .line 128
    .line 129
    iget v10, v10, Landroidx/fragment/app/M;->b:I

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_9
    const/4 v10, 0x0

    .line 133
    :goto_2
    iget-object v2, v2, Landroidx/fragment/app/h;->c:Ljava/util/ArrayList;

    .line 134
    .line 135
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 136
    .line 137
    .line 138
    move-result v11

    .line 139
    :cond_a
    if-ge v6, v11, :cond_b

    .line 140
    .line 141
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v12

    .line 145
    add-int/lit8 v6, v6, 0x1

    .line 146
    .line 147
    check-cast v12, Landroidx/fragment/app/M;

    .line 148
    .line 149
    iget-object v13, v12, Landroidx/fragment/app/M;->c:Landroidx/fragment/app/o;

    .line 150
    .line 151
    invoke-virtual {v13, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v13

    .line 155
    if-eqz v13, :cond_a

    .line 156
    .line 157
    iget-boolean v13, v12, Landroidx/fragment/app/M;->f:Z

    .line 158
    .line 159
    if-nez v13, :cond_a

    .line 160
    .line 161
    goto :goto_3

    .line 162
    :cond_b
    const/4 v12, 0x0

    .line 163
    :goto_3
    if-eqz v12, :cond_d

    .line 164
    .line 165
    if-eqz v10, :cond_c

    .line 166
    .line 167
    if-ne v10, v5, :cond_d

    .line 168
    .line 169
    :cond_c
    iget v2, v12, Landroidx/fragment/app/M;->b:I

    .line 170
    .line 171
    move v6, v2

    .line 172
    goto :goto_4

    .line 173
    :cond_d
    move v6, v10

    .line 174
    :cond_e
    :goto_4
    if-ne v6, v3, :cond_f

    .line 175
    .line 176
    const/4 v2, 0x6

    .line 177
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 178
    .line 179
    .line 180
    move-result v1

    .line 181
    goto :goto_5

    .line 182
    :cond_f
    if-ne v6, v4, :cond_10

    .line 183
    .line 184
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    goto :goto_5

    .line 189
    :cond_10
    iget-boolean v2, v0, Landroidx/fragment/app/o;->w:Z

    .line 190
    .line 191
    if-eqz v2, :cond_12

    .line 192
    .line 193
    iget v2, v0, Landroidx/fragment/app/o;->B:I

    .line 194
    .line 195
    if-lez v2, :cond_11

    .line 196
    .line 197
    invoke-static {v1, v5}, Ljava/lang/Math;->min(II)I

    .line 198
    .line 199
    .line 200
    move-result v1

    .line 201
    goto :goto_5

    .line 202
    :cond_11
    invoke-static {v1, v8}, Ljava/lang/Math;->min(II)I

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    :cond_12
    :goto_5
    iget-boolean v2, v0, Landroidx/fragment/app/o;->Q:Z

    .line 207
    .line 208
    if-eqz v2, :cond_13

    .line 209
    .line 210
    iget v2, v0, Landroidx/fragment/app/o;->k:I

    .line 211
    .line 212
    if-ge v2, v7, :cond_13

    .line 213
    .line 214
    invoke-static {v1, v9}, Ljava/lang/Math;->min(II)I

    .line 215
    .line 216
    .line 217
    move-result v1

    .line 218
    :cond_13
    invoke-static {v3}, Landroidx/fragment/app/B;->A(I)Z

    .line 219
    .line 220
    .line 221
    move-result v2

    .line 222
    if-eqz v2, :cond_14

    .line 223
    .line 224
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    :cond_14
    return v1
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

.method public final e()V
    .locals 7

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/B;->A(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    iget-object v1, p0, Landroidx/fragment/app/H;->c:Landroidx/fragment/app/o;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-boolean v0, v1, Landroidx/fragment/app/o;->U:Z

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    if-nez v0, :cond_2

    .line 17
    .line 18
    iget-object v0, p0, Landroidx/fragment/app/H;->a:Lm2/h;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-virtual {v0, v3}, Lm2/h;->F(Z)V

    .line 22
    .line 23
    .line 24
    iget-object v4, v1, Landroidx/fragment/app/o;->l:Landroid/os/Bundle;

    .line 25
    .line 26
    iget-object v5, v1, Landroidx/fragment/app/o;->E:Landroidx/fragment/app/B;

    .line 27
    .line 28
    invoke-virtual {v5}, Landroidx/fragment/app/B;->F()V

    .line 29
    .line 30
    .line 31
    iput v2, v1, Landroidx/fragment/app/o;->k:I

    .line 32
    .line 33
    iput-boolean v3, v1, Landroidx/fragment/app/o;->N:Z

    .line 34
    .line 35
    iget-object v5, v1, Landroidx/fragment/app/o;->W:Landroidx/lifecycle/t;

    .line 36
    .line 37
    new-instance v6, Landroidx/fragment/app/Fragment$5;

    .line 38
    .line 39
    invoke-direct {v6, v1}, Landroidx/fragment/app/Fragment$5;-><init>(Landroidx/fragment/app/o;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v5, v6}, Landroidx/lifecycle/t;->a(Landroidx/lifecycle/q;)V

    .line 43
    .line 44
    .line 45
    iget-object v5, v1, Landroidx/fragment/app/o;->Z:Lcom/bumptech/glide/manager/w;

    .line 46
    .line 47
    invoke-virtual {v5, v4}, Lcom/bumptech/glide/manager/w;->d(Landroid/os/Bundle;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, v4}, Landroidx/fragment/app/o;->w(Landroid/os/Bundle;)V

    .line 51
    .line 52
    .line 53
    iput-boolean v2, v1, Landroidx/fragment/app/o;->U:Z

    .line 54
    .line 55
    iget-boolean v2, v1, Landroidx/fragment/app/o;->N:Z

    .line 56
    .line 57
    if-eqz v2, :cond_1

    .line 58
    .line 59
    iget-object v1, v1, Landroidx/fragment/app/o;->W:Landroidx/lifecycle/t;

    .line 60
    .line 61
    sget-object v2, Landroidx/lifecycle/l;->ON_CREATE:Landroidx/lifecycle/l;

    .line 62
    .line 63
    invoke-virtual {v1, v2}, Landroidx/lifecycle/t;->d(Landroidx/lifecycle/l;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v3}, Lm2/h;->w(Z)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_1
    new-instance v0, Landroidx/fragment/app/N;

    .line 71
    .line 72
    new-instance v2, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    const-string v3, "Fragment "

    .line 75
    .line 76
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    const-string v1, " did not call through to super.onCreate()"

    .line 83
    .line 84
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    throw v0

    .line 95
    :cond_2
    iget-object v0, v1, Landroidx/fragment/app/o;->l:Landroid/os/Bundle;

    .line 96
    .line 97
    invoke-virtual {v1, v0}, Landroidx/fragment/app/o;->P(Landroid/os/Bundle;)V

    .line 98
    .line 99
    .line 100
    iput v2, v1, Landroidx/fragment/app/o;->k:I

    .line 101
    .line 102
    return-void
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method

.method public final f()V
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/H;->c:Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget-boolean v1, v0, Landroidx/fragment/app/o;->x:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v1, 0x3

    .line 9
    invoke-static {v1}, Landroidx/fragment/app/B;->A(I)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    :cond_1
    iget-object v1, v0, Landroidx/fragment/app/o;->l:Landroid/os/Bundle;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroidx/fragment/app/o;->B(Landroid/os/Bundle;)Landroid/view/LayoutInflater;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iget-object v2, v0, Landroidx/fragment/app/o;->O:Landroid/view/ViewGroup;

    .line 25
    .line 26
    if-eqz v2, :cond_2

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_2
    iget v2, v0, Landroidx/fragment/app/o;->H:I

    .line 30
    .line 31
    if-eqz v2, :cond_5

    .line 32
    .line 33
    const/4 v3, -0x1

    .line 34
    if-eq v2, v3, :cond_4

    .line 35
    .line 36
    iget-object v3, v0, Landroidx/fragment/app/o;->C:Landroidx/fragment/app/B;

    .line 37
    .line 38
    iget-object v3, v3, Landroidx/fragment/app/B;->o:Landroidx/fragment/app/r;

    .line 39
    .line 40
    invoke-virtual {v3, v2}, Landroidx/fragment/app/r;->c(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Landroid/view/ViewGroup;

    .line 45
    .line 46
    if-nez v2, :cond_6

    .line 47
    .line 48
    iget-boolean v3, v0, Landroidx/fragment/app/o;->z:Z

    .line 49
    .line 50
    if-eqz v3, :cond_3

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    :try_start_0
    invoke-virtual {v0}, Landroidx/fragment/app/o;->p()Landroid/content/res/Resources;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    iget v2, v0, Landroidx/fragment/app/o;->H:I

    .line 58
    .line 59
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    goto :goto_0

    .line 64
    :catch_0
    const-string v1, "unknown"

    .line 65
    .line 66
    :goto_0
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 67
    .line 68
    new-instance v3, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    const-string v4, "No view found for id 0x"

    .line 71
    .line 72
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    iget v4, v0, Landroidx/fragment/app/o;->H:I

    .line 76
    .line 77
    invoke-static {v4}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    const-string v4, " ("

    .line 85
    .line 86
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    const-string v1, ") for fragment "

    .line 93
    .line 94
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    throw v2

    .line 108
    :cond_4
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 109
    .line 110
    new-instance v2, Ljava/lang/StringBuilder;

    .line 111
    .line 112
    const-string v3, "Cannot create fragment "

    .line 113
    .line 114
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    const-string v0, " for a container view with no id"

    .line 121
    .line 122
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    throw v1

    .line 133
    :cond_5
    const/4 v2, 0x0

    .line 134
    :cond_6
    :goto_1
    iput-object v2, v0, Landroidx/fragment/app/o;->O:Landroid/view/ViewGroup;

    .line 135
    .line 136
    iget-object v3, v0, Landroidx/fragment/app/o;->l:Landroid/os/Bundle;

    .line 137
    .line 138
    invoke-virtual {v0, v1, v2, v3}, Landroidx/fragment/app/o;->I(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)V

    .line 139
    .line 140
    .line 141
    iget-object v1, v0, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 142
    .line 143
    const/4 v3, 0x2

    .line 144
    if-eqz v1, :cond_b

    .line 145
    .line 146
    const/4 v4, 0x0

    .line 147
    invoke-virtual {v1, v4}, Landroid/view/View;->setSaveFromParentEnabled(Z)V

    .line 148
    .line 149
    .line 150
    iget-object v1, v0, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 151
    .line 152
    const v5, 0x7f0a01f7

    .line 153
    .line 154
    .line 155
    invoke-virtual {v1, v5, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    if-eqz v2, :cond_7

    .line 159
    .line 160
    invoke-virtual {p0}, Landroidx/fragment/app/H;->b()V

    .line 161
    .line 162
    .line 163
    :cond_7
    iget-boolean v1, v0, Landroidx/fragment/app/o;->J:Z

    .line 164
    .line 165
    if-eqz v1, :cond_8

    .line 166
    .line 167
    iget-object v1, v0, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 168
    .line 169
    const/16 v2, 0x8

    .line 170
    .line 171
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 172
    .line 173
    .line 174
    :cond_8
    iget-object v1, v0, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 175
    .line 176
    sget-object v2, LO/S;->a:Ljava/util/WeakHashMap;

    .line 177
    .line 178
    invoke-virtual {v1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    if-eqz v1, :cond_9

    .line 183
    .line 184
    iget-object v1, v0, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 185
    .line 186
    invoke-static {v1}, LO/G;->c(Landroid/view/View;)V

    .line 187
    .line 188
    .line 189
    goto :goto_2

    .line 190
    :cond_9
    iget-object v1, v0, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 191
    .line 192
    new-instance v2, LT2/m;

    .line 193
    .line 194
    const/4 v5, 0x1

    .line 195
    invoke-direct {v2, v5, v1}, LT2/m;-><init>(ILjava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v1, v2}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 199
    .line 200
    .line 201
    :goto_2
    iget-object v1, v0, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 202
    .line 203
    invoke-virtual {v0, v1}, Landroidx/fragment/app/o;->G(Landroid/view/View;)V

    .line 204
    .line 205
    .line 206
    iget-object v1, v0, Landroidx/fragment/app/o;->E:Landroidx/fragment/app/B;

    .line 207
    .line 208
    invoke-virtual {v1, v3}, Landroidx/fragment/app/B;->p(I)V

    .line 209
    .line 210
    .line 211
    iget-object v1, p0, Landroidx/fragment/app/H;->a:Lm2/h;

    .line 212
    .line 213
    invoke-virtual {v1, v4}, Lm2/h;->L(Z)V

    .line 214
    .line 215
    .line 216
    iget-object v1, v0, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 217
    .line 218
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 219
    .line 220
    .line 221
    move-result v1

    .line 222
    iget-object v2, v0, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 223
    .line 224
    invoke-virtual {v2}, Landroid/view/View;->getAlpha()F

    .line 225
    .line 226
    .line 227
    move-result v2

    .line 228
    invoke-virtual {v0}, Landroidx/fragment/app/o;->j()Landroidx/fragment/app/n;

    .line 229
    .line 230
    .line 231
    move-result-object v4

    .line 232
    iput v2, v4, Landroidx/fragment/app/n;->j:F

    .line 233
    .line 234
    iget-object v2, v0, Landroidx/fragment/app/o;->O:Landroid/view/ViewGroup;

    .line 235
    .line 236
    if-eqz v2, :cond_b

    .line 237
    .line 238
    if-nez v1, :cond_b

    .line 239
    .line 240
    iget-object v1, v0, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 241
    .line 242
    invoke-virtual {v1}, Landroid/view/View;->findFocus()Landroid/view/View;

    .line 243
    .line 244
    .line 245
    move-result-object v1

    .line 246
    if-eqz v1, :cond_a

    .line 247
    .line 248
    invoke-virtual {v0}, Landroidx/fragment/app/o;->j()Landroidx/fragment/app/n;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    iput-object v1, v2, Landroidx/fragment/app/n;->k:Landroid/view/View;

    .line 253
    .line 254
    invoke-static {v3}, Landroidx/fragment/app/B;->A(I)Z

    .line 255
    .line 256
    .line 257
    move-result v2

    .line 258
    if-eqz v2, :cond_a

    .line 259
    .line 260
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    :cond_a
    iget-object v1, v0, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 267
    .line 268
    const/4 v2, 0x0

    .line 269
    invoke-virtual {v1, v2}, Landroid/view/View;->setAlpha(F)V

    .line 270
    .line 271
    .line 272
    :cond_b
    iput v3, v0, Landroidx/fragment/app/o;->k:I

    .line 273
    .line 274
    return-void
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

.method public final g()V
    .locals 9

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/B;->A(I)Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    iget-object v2, p0, Landroidx/fragment/app/H;->c:Landroidx/fragment/app/o;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-boolean v1, v2, Landroidx/fragment/app/o;->w:Z

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x1

    .line 17
    if-eqz v1, :cond_2

    .line 18
    .line 19
    iget v1, v2, Landroidx/fragment/app/o;->B:I

    .line 20
    .line 21
    if-lez v1, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 v1, 0x1

    .line 25
    goto :goto_1

    .line 26
    :cond_2
    :goto_0
    const/4 v1, 0x0

    .line 27
    :goto_1
    iget-object v5, p0, Landroidx/fragment/app/H;->b:Lg2/e;

    .line 28
    .line 29
    if-nez v1, :cond_7

    .line 30
    .line 31
    iget-object v6, v5, Lg2/e;->n:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v6, Landroidx/fragment/app/D;

    .line 34
    .line 35
    iget-object v7, v6, Landroidx/fragment/app/D;->c:Ljava/util/HashMap;

    .line 36
    .line 37
    iget-object v8, v2, Landroidx/fragment/app/o;->p:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v7, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v7

    .line 43
    if-nez v7, :cond_3

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_3
    iget-boolean v7, v6, Landroidx/fragment/app/D;->f:Z

    .line 47
    .line 48
    if-eqz v7, :cond_4

    .line 49
    .line 50
    iget-boolean v6, v6, Landroidx/fragment/app/D;->g:Z

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_4
    :goto_2
    const/4 v6, 0x1

    .line 54
    :goto_3
    if-eqz v6, :cond_5

    .line 55
    .line 56
    goto :goto_4

    .line 57
    :cond_5
    iget-object v0, v2, Landroidx/fragment/app/o;->s:Ljava/lang/String;

    .line 58
    .line 59
    if-eqz v0, :cond_6

    .line 60
    .line 61
    invoke-virtual {v5, v0}, Lg2/e;->p(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    if-eqz v0, :cond_6

    .line 66
    .line 67
    iget-boolean v1, v0, Landroidx/fragment/app/o;->L:Z

    .line 68
    .line 69
    if-eqz v1, :cond_6

    .line 70
    .line 71
    iput-object v0, v2, Landroidx/fragment/app/o;->r:Landroidx/fragment/app/o;

    .line 72
    .line 73
    :cond_6
    iput v3, v2, Landroidx/fragment/app/o;->k:I

    .line 74
    .line 75
    return-void

    .line 76
    :cond_7
    :goto_4
    iget-object v6, v2, Landroidx/fragment/app/o;->D:Landroidx/fragment/app/p;

    .line 77
    .line 78
    if-eqz v6, :cond_8

    .line 79
    .line 80
    const/4 v7, 0x1

    .line 81
    goto :goto_5

    .line 82
    :cond_8
    const/4 v7, 0x0

    .line 83
    :goto_5
    if-eqz v7, :cond_9

    .line 84
    .line 85
    iget-object v4, v5, Lg2/e;->n:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v4, Landroidx/fragment/app/D;

    .line 88
    .line 89
    iget-boolean v4, v4, Landroidx/fragment/app/D;->g:Z

    .line 90
    .line 91
    goto :goto_6

    .line 92
    :cond_9
    iget-object v6, v6, Landroidx/fragment/app/p;->l:Landroidx/fragment/app/FragmentActivity;

    .line 93
    .line 94
    invoke-static {v6}, Lk0/a;->v(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v7

    .line 98
    if-eqz v7, :cond_a

    .line 99
    .line 100
    invoke-virtual {v6}, Landroid/app/Activity;->isChangingConfigurations()Z

    .line 101
    .line 102
    .line 103
    move-result v6

    .line 104
    xor-int/2addr v4, v6

    .line 105
    :cond_a
    :goto_6
    if-nez v1, :cond_b

    .line 106
    .line 107
    if-eqz v4, :cond_e

    .line 108
    .line 109
    :cond_b
    iget-object v1, v5, Lg2/e;->n:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast v1, Landroidx/fragment/app/D;

    .line 112
    .line 113
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 114
    .line 115
    .line 116
    invoke-static {v0}, Landroidx/fragment/app/B;->A(I)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-eqz v0, :cond_c

    .line 121
    .line 122
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    :cond_c
    iget-object v0, v1, Landroidx/fragment/app/D;->d:Ljava/util/HashMap;

    .line 126
    .line 127
    iget-object v4, v2, Landroidx/fragment/app/o;->p:Ljava/lang/String;

    .line 128
    .line 129
    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    check-cast v4, Landroidx/fragment/app/D;

    .line 134
    .line 135
    if-eqz v4, :cond_d

    .line 136
    .line 137
    invoke-virtual {v4}, Landroidx/fragment/app/D;->a()V

    .line 138
    .line 139
    .line 140
    iget-object v4, v2, Landroidx/fragment/app/o;->p:Ljava/lang/String;

    .line 141
    .line 142
    invoke-virtual {v0, v4}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    :cond_d
    iget-object v0, v1, Landroidx/fragment/app/D;->e:Ljava/util/HashMap;

    .line 146
    .line 147
    iget-object v1, v2, Landroidx/fragment/app/o;->p:Ljava/lang/String;

    .line 148
    .line 149
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    check-cast v1, Landroidx/lifecycle/M;

    .line 154
    .line 155
    if-eqz v1, :cond_e

    .line 156
    .line 157
    invoke-virtual {v1}, Landroidx/lifecycle/M;->a()V

    .line 158
    .line 159
    .line 160
    iget-object v1, v2, Landroidx/fragment/app/o;->p:Ljava/lang/String;

    .line 161
    .line 162
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    :cond_e
    iget-object v0, v2, Landroidx/fragment/app/o;->E:Landroidx/fragment/app/B;

    .line 166
    .line 167
    invoke-virtual {v0}, Landroidx/fragment/app/B;->k()V

    .line 168
    .line 169
    .line 170
    iget-object v0, v2, Landroidx/fragment/app/o;->W:Landroidx/lifecycle/t;

    .line 171
    .line 172
    sget-object v1, Landroidx/lifecycle/l;->ON_DESTROY:Landroidx/lifecycle/l;

    .line 173
    .line 174
    invoke-virtual {v0, v1}, Landroidx/lifecycle/t;->d(Landroidx/lifecycle/l;)V

    .line 175
    .line 176
    .line 177
    iput v3, v2, Landroidx/fragment/app/o;->k:I

    .line 178
    .line 179
    iput-boolean v3, v2, Landroidx/fragment/app/o;->N:Z

    .line 180
    .line 181
    iput-boolean v3, v2, Landroidx/fragment/app/o;->U:Z

    .line 182
    .line 183
    invoke-virtual {v2}, Landroidx/fragment/app/o;->y()V

    .line 184
    .line 185
    .line 186
    iget-boolean v0, v2, Landroidx/fragment/app/o;->N:Z

    .line 187
    .line 188
    if-eqz v0, :cond_12

    .line 189
    .line 190
    iget-object v0, p0, Landroidx/fragment/app/H;->a:Lm2/h;

    .line 191
    .line 192
    invoke-virtual {v0, v3}, Lm2/h;->x(Z)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v5}, Lg2/e;->r()Ljava/util/ArrayList;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    :cond_f
    :goto_7
    if-ge v3, v1, :cond_10

    .line 204
    .line 205
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v4

    .line 209
    add-int/lit8 v3, v3, 0x1

    .line 210
    .line 211
    check-cast v4, Landroidx/fragment/app/H;

    .line 212
    .line 213
    if-eqz v4, :cond_f

    .line 214
    .line 215
    iget-object v6, v2, Landroidx/fragment/app/o;->p:Ljava/lang/String;

    .line 216
    .line 217
    iget-object v4, v4, Landroidx/fragment/app/H;->c:Landroidx/fragment/app/o;

    .line 218
    .line 219
    iget-object v7, v4, Landroidx/fragment/app/o;->s:Ljava/lang/String;

    .line 220
    .line 221
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v6

    .line 225
    if-eqz v6, :cond_f

    .line 226
    .line 227
    iput-object v2, v4, Landroidx/fragment/app/o;->r:Landroidx/fragment/app/o;

    .line 228
    .line 229
    const/4 v6, 0x0

    .line 230
    iput-object v6, v4, Landroidx/fragment/app/o;->s:Ljava/lang/String;

    .line 231
    .line 232
    goto :goto_7

    .line 233
    :cond_10
    iget-object v0, v2, Landroidx/fragment/app/o;->s:Ljava/lang/String;

    .line 234
    .line 235
    if-eqz v0, :cond_11

    .line 236
    .line 237
    invoke-virtual {v5, v0}, Lg2/e;->p(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    iput-object v0, v2, Landroidx/fragment/app/o;->r:Landroidx/fragment/app/o;

    .line 242
    .line 243
    :cond_11
    invoke-virtual {v5, p0}, Lg2/e;->B(Landroidx/fragment/app/H;)V

    .line 244
    .line 245
    .line 246
    return-void

    .line 247
    :cond_12
    new-instance v0, Landroidx/fragment/app/N;

    .line 248
    .line 249
    new-instance v1, Ljava/lang/StringBuilder;

    .line 250
    .line 251
    const-string v3, "Fragment "

    .line 252
    .line 253
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    const-string v2, " did not call through to super.onDestroy()"

    .line 260
    .line 261
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    throw v0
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

.method public final h()V
    .locals 4

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/B;->A(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    iget-object v1, p0, Landroidx/fragment/app/H;->c:Landroidx/fragment/app/o;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, v1, Landroidx/fragment/app/o;->O:Landroid/view/ViewGroup;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object v2, v1, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 18
    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    iget-object v0, v1, Landroidx/fragment/app/o;->E:Landroidx/fragment/app/B;

    .line 25
    .line 26
    const/4 v2, 0x1

    .line 27
    invoke-virtual {v0, v2}, Landroidx/fragment/app/B;->p(I)V

    .line 28
    .line 29
    .line 30
    iget-object v0, v1, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    iget-object v0, v1, Landroidx/fragment/app/o;->X:Landroidx/fragment/app/J;

    .line 35
    .line 36
    invoke-virtual {v0}, Landroidx/fragment/app/J;->c()V

    .line 37
    .line 38
    .line 39
    iget-object v0, v0, Landroidx/fragment/app/J;->l:Landroidx/lifecycle/t;

    .line 40
    .line 41
    iget-object v0, v0, Landroidx/lifecycle/t;->c:Landroidx/lifecycle/m;

    .line 42
    .line 43
    sget-object v3, Landroidx/lifecycle/m;->m:Landroidx/lifecycle/m;

    .line 44
    .line 45
    invoke-virtual {v0, v3}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-ltz v0, :cond_2

    .line 50
    .line 51
    iget-object v0, v1, Landroidx/fragment/app/o;->X:Landroidx/fragment/app/J;

    .line 52
    .line 53
    sget-object v3, Landroidx/lifecycle/l;->ON_DESTROY:Landroidx/lifecycle/l;

    .line 54
    .line 55
    invoke-virtual {v0, v3}, Landroidx/fragment/app/J;->b(Landroidx/lifecycle/l;)V

    .line 56
    .line 57
    .line 58
    :cond_2
    iput v2, v1, Landroidx/fragment/app/o;->k:I

    .line 59
    .line 60
    const/4 v0, 0x0

    .line 61
    iput-boolean v0, v1, Landroidx/fragment/app/o;->N:Z

    .line 62
    .line 63
    invoke-virtual {v1}, Landroidx/fragment/app/o;->z()V

    .line 64
    .line 65
    .line 66
    iget-boolean v2, v1, Landroidx/fragment/app/o;->N:Z

    .line 67
    .line 68
    if-eqz v2, :cond_4

    .line 69
    .line 70
    new-instance v2, Lm2/h;

    .line 71
    .line 72
    invoke-interface {v1}, Landroidx/lifecycle/N;->t()Landroidx/lifecycle/M;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    invoke-direct {v2, v1, v3}, Lm2/h;-><init>(Landroidx/lifecycle/r;Landroidx/lifecycle/M;)V

    .line 77
    .line 78
    .line 79
    iget-object v2, v2, Lm2/h;->m:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v2, Le0/a;

    .line 82
    .line 83
    iget-object v2, v2, Le0/a;->c:Lr/k;

    .line 84
    .line 85
    iget v3, v2, Lr/k;->m:I

    .line 86
    .line 87
    if-gtz v3, :cond_3

    .line 88
    .line 89
    iput-boolean v0, v1, Landroidx/fragment/app/o;->A:Z

    .line 90
    .line 91
    iget-object v0, p0, Landroidx/fragment/app/H;->a:Lm2/h;

    .line 92
    .line 93
    const/4 v2, 0x0

    .line 94
    invoke-virtual {v0, v2}, Lm2/h;->M(Z)V

    .line 95
    .line 96
    .line 97
    const/4 v0, 0x0

    .line 98
    iput-object v0, v1, Landroidx/fragment/app/o;->O:Landroid/view/ViewGroup;

    .line 99
    .line 100
    iput-object v0, v1, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 101
    .line 102
    iput-object v0, v1, Landroidx/fragment/app/o;->X:Landroidx/fragment/app/J;

    .line 103
    .line 104
    iget-object v3, v1, Landroidx/fragment/app/o;->Y:Landroidx/lifecycle/x;

    .line 105
    .line 106
    invoke-virtual {v3, v0}, Landroidx/lifecycle/x;->e(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    iput-boolean v2, v1, Landroidx/fragment/app/o;->y:Z

    .line 110
    .line 111
    return-void

    .line 112
    :cond_3
    iget-object v1, v2, Lr/k;->l:[Ljava/lang/Object;

    .line 113
    .line 114
    aget-object v0, v1, v0

    .line 115
    .line 116
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    new-instance v0, Ljava/lang/ClassCastException;

    .line 120
    .line 121
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 122
    .line 123
    .line 124
    throw v0

    .line 125
    :cond_4
    new-instance v0, Landroidx/fragment/app/N;

    .line 126
    .line 127
    new-instance v2, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    const-string v3, "Fragment "

    .line 130
    .line 131
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    const-string v1, " did not call through to super.onDestroyView()"

    .line 138
    .line 139
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    throw v0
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

.method public final i()V
    .locals 7

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/B;->A(I)Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    iget-object v2, p0, Landroidx/fragment/app/H;->c:Landroidx/fragment/app/o;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 v1, -0x1

    .line 14
    iput v1, v2, Landroidx/fragment/app/o;->k:I

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    iput-boolean v3, v2, Landroidx/fragment/app/o;->N:Z

    .line 18
    .line 19
    invoke-virtual {v2}, Landroidx/fragment/app/o;->A()V

    .line 20
    .line 21
    .line 22
    iget-boolean v4, v2, Landroidx/fragment/app/o;->N:Z

    .line 23
    .line 24
    if-eqz v4, :cond_8

    .line 25
    .line 26
    iget-object v4, v2, Landroidx/fragment/app/o;->E:Landroidx/fragment/app/B;

    .line 27
    .line 28
    iget-boolean v5, v4, Landroidx/fragment/app/B;->A:Z

    .line 29
    .line 30
    if-nez v5, :cond_1

    .line 31
    .line 32
    invoke-virtual {v4}, Landroidx/fragment/app/B;->k()V

    .line 33
    .line 34
    .line 35
    new-instance v4, Landroidx/fragment/app/B;

    .line 36
    .line 37
    invoke-direct {v4}, Landroidx/fragment/app/B;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object v4, v2, Landroidx/fragment/app/o;->E:Landroidx/fragment/app/B;

    .line 41
    .line 42
    :cond_1
    iget-object v4, p0, Landroidx/fragment/app/H;->a:Lm2/h;

    .line 43
    .line 44
    invoke-virtual {v4, v3}, Lm2/h;->z(Z)V

    .line 45
    .line 46
    .line 47
    iput v1, v2, Landroidx/fragment/app/o;->k:I

    .line 48
    .line 49
    const/4 v1, 0x0

    .line 50
    iput-object v1, v2, Landroidx/fragment/app/o;->D:Landroidx/fragment/app/p;

    .line 51
    .line 52
    iput-object v1, v2, Landroidx/fragment/app/o;->F:Landroidx/fragment/app/o;

    .line 53
    .line 54
    iput-object v1, v2, Landroidx/fragment/app/o;->C:Landroidx/fragment/app/B;

    .line 55
    .line 56
    iget-boolean v4, v2, Landroidx/fragment/app/o;->w:Z

    .line 57
    .line 58
    if-eqz v4, :cond_2

    .line 59
    .line 60
    iget v4, v2, Landroidx/fragment/app/o;->B:I

    .line 61
    .line 62
    if-lez v4, :cond_5

    .line 63
    .line 64
    :cond_2
    iget-object v4, p0, Landroidx/fragment/app/H;->b:Lg2/e;

    .line 65
    .line 66
    iget-object v4, v4, Lg2/e;->n:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v4, Landroidx/fragment/app/D;

    .line 69
    .line 70
    iget-object v5, v4, Landroidx/fragment/app/D;->c:Ljava/util/HashMap;

    .line 71
    .line 72
    iget-object v6, v2, Landroidx/fragment/app/o;->p:Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {v5, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-nez v5, :cond_3

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_3
    iget-boolean v5, v4, Landroidx/fragment/app/D;->f:Z

    .line 82
    .line 83
    if-eqz v5, :cond_4

    .line 84
    .line 85
    iget-boolean v4, v4, Landroidx/fragment/app/D;->g:Z

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_4
    :goto_0
    const/4 v4, 0x1

    .line 89
    :goto_1
    if-eqz v4, :cond_7

    .line 90
    .line 91
    :cond_5
    invoke-static {v0}, Landroidx/fragment/app/B;->A(I)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_6

    .line 96
    .line 97
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    :cond_6
    new-instance v0, Landroidx/lifecycle/t;

    .line 101
    .line 102
    invoke-direct {v0, v2}, Landroidx/lifecycle/t;-><init>(Landroidx/lifecycle/r;)V

    .line 103
    .line 104
    .line 105
    iput-object v0, v2, Landroidx/fragment/app/o;->W:Landroidx/lifecycle/t;

    .line 106
    .line 107
    new-instance v0, Lcom/bumptech/glide/manager/w;

    .line 108
    .line 109
    invoke-direct {v0, v2}, Lcom/bumptech/glide/manager/w;-><init>(Lv0/d;)V

    .line 110
    .line 111
    .line 112
    iput-object v0, v2, Landroidx/fragment/app/o;->Z:Lcom/bumptech/glide/manager/w;

    .line 113
    .line 114
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    iput-object v0, v2, Landroidx/fragment/app/o;->p:Ljava/lang/String;

    .line 123
    .line 124
    iput-boolean v3, v2, Landroidx/fragment/app/o;->v:Z

    .line 125
    .line 126
    iput-boolean v3, v2, Landroidx/fragment/app/o;->w:Z

    .line 127
    .line 128
    iput-boolean v3, v2, Landroidx/fragment/app/o;->x:Z

    .line 129
    .line 130
    iput-boolean v3, v2, Landroidx/fragment/app/o;->y:Z

    .line 131
    .line 132
    iput-boolean v3, v2, Landroidx/fragment/app/o;->z:Z

    .line 133
    .line 134
    iput v3, v2, Landroidx/fragment/app/o;->B:I

    .line 135
    .line 136
    iput-object v1, v2, Landroidx/fragment/app/o;->C:Landroidx/fragment/app/B;

    .line 137
    .line 138
    new-instance v0, Landroidx/fragment/app/B;

    .line 139
    .line 140
    invoke-direct {v0}, Landroidx/fragment/app/B;-><init>()V

    .line 141
    .line 142
    .line 143
    iput-object v0, v2, Landroidx/fragment/app/o;->E:Landroidx/fragment/app/B;

    .line 144
    .line 145
    iput-object v1, v2, Landroidx/fragment/app/o;->D:Landroidx/fragment/app/p;

    .line 146
    .line 147
    iput v3, v2, Landroidx/fragment/app/o;->G:I

    .line 148
    .line 149
    iput v3, v2, Landroidx/fragment/app/o;->H:I

    .line 150
    .line 151
    iput-object v1, v2, Landroidx/fragment/app/o;->I:Ljava/lang/String;

    .line 152
    .line 153
    iput-boolean v3, v2, Landroidx/fragment/app/o;->J:Z

    .line 154
    .line 155
    iput-boolean v3, v2, Landroidx/fragment/app/o;->K:Z

    .line 156
    .line 157
    :cond_7
    return-void

    .line 158
    :cond_8
    new-instance v0, Landroidx/fragment/app/N;

    .line 159
    .line 160
    new-instance v1, Ljava/lang/StringBuilder;

    .line 161
    .line 162
    const-string v3, "Fragment "

    .line 163
    .line 164
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    const-string v2, " did not call through to super.onDetach()"

    .line 171
    .line 172
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    throw v0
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

.method public final j()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/H;->c:Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget-boolean v1, v0, Landroidx/fragment/app/o;->x:Z

    .line 4
    .line 5
    if-eqz v1, :cond_2

    .line 6
    .line 7
    iget-boolean v1, v0, Landroidx/fragment/app/o;->y:Z

    .line 8
    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    iget-boolean v1, v0, Landroidx/fragment/app/o;->A:Z

    .line 12
    .line 13
    if-nez v1, :cond_2

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    invoke-static {v1}, Landroidx/fragment/app/B;->A(I)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v1, v0, Landroidx/fragment/app/o;->l:Landroid/os/Bundle;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroidx/fragment/app/o;->B(Landroid/os/Bundle;)Landroid/view/LayoutInflater;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const/4 v2, 0x0

    .line 32
    iget-object v3, v0, Landroidx/fragment/app/o;->l:Landroid/os/Bundle;

    .line 33
    .line 34
    invoke-virtual {v0, v1, v2, v3}, Landroidx/fragment/app/o;->I(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)V

    .line 35
    .line 36
    .line 37
    iget-object v1, v0, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 38
    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    invoke-virtual {v1, v2}, Landroid/view/View;->setSaveFromParentEnabled(Z)V

    .line 43
    .line 44
    .line 45
    iget-object v1, v0, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 46
    .line 47
    const v3, 0x7f0a01f7

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, v3, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-boolean v1, v0, Landroidx/fragment/app/o;->J:Z

    .line 54
    .line 55
    if-eqz v1, :cond_1

    .line 56
    .line 57
    iget-object v1, v0, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 58
    .line 59
    const/16 v3, 0x8

    .line 60
    .line 61
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 62
    .line 63
    .line 64
    :cond_1
    iget-object v1, v0, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Landroidx/fragment/app/o;->G(Landroid/view/View;)V

    .line 67
    .line 68
    .line 69
    iget-object v1, v0, Landroidx/fragment/app/o;->E:Landroidx/fragment/app/B;

    .line 70
    .line 71
    const/4 v3, 0x2

    .line 72
    invoke-virtual {v1, v3}, Landroidx/fragment/app/B;->p(I)V

    .line 73
    .line 74
    .line 75
    iget-object v1, p0, Landroidx/fragment/app/H;->a:Lm2/h;

    .line 76
    .line 77
    invoke-virtual {v1, v2}, Lm2/h;->L(Z)V

    .line 78
    .line 79
    .line 80
    iput v3, v0, Landroidx/fragment/app/o;->k:I

    .line 81
    .line 82
    :cond_2
    return-void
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

.method public final k()V
    .locals 7

    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/H;->d:Z

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    iget-object v2, p0, Landroidx/fragment/app/H;->c:Landroidx/fragment/app/o;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-static {v1}, Landroidx/fragment/app/B;->A(I)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void

    .line 18
    :cond_1
    const/4 v0, 0x1

    .line 19
    const/4 v3, 0x0

    .line 20
    :try_start_0
    iput-boolean v0, p0, Landroidx/fragment/app/H;->d:Z

    .line 21
    .line 22
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/H;->d()I

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    iget v5, v2, Landroidx/fragment/app/o;->k:I

    .line 27
    .line 28
    const/4 v6, 0x3

    .line 29
    if-eq v4, v5, :cond_9

    .line 30
    .line 31
    if-le v4, v5, :cond_4

    .line 32
    .line 33
    add-int/lit8 v5, v5, 0x1

    .line 34
    .line 35
    packed-switch v5, :pswitch_data_0

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :pswitch_0
    invoke-virtual {p0}, Landroidx/fragment/app/H;->n()V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception v0

    .line 44
    goto/16 :goto_2

    .line 45
    .line 46
    :pswitch_1
    const/4 v4, 0x6

    .line 47
    iput v4, v2, Landroidx/fragment/app/o;->k:I

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :pswitch_2
    invoke-virtual {p0}, Landroidx/fragment/app/H;->p()V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :pswitch_3
    iget-object v4, v2, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 55
    .line 56
    if-eqz v4, :cond_3

    .line 57
    .line 58
    iget-object v4, v2, Landroidx/fragment/app/o;->O:Landroid/view/ViewGroup;

    .line 59
    .line 60
    if-eqz v4, :cond_3

    .line 61
    .line 62
    invoke-virtual {v2}, Landroidx/fragment/app/o;->o()Landroidx/fragment/app/B;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    invoke-virtual {v5}, Landroidx/fragment/app/B;->z()LT1/j;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    invoke-static {v4, v5}, Landroidx/fragment/app/h;->f(Landroid/view/ViewGroup;LT1/j;)Landroidx/fragment/app/h;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    iget-object v5, v2, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 75
    .line 76
    invoke-virtual {v5}, Landroid/view/View;->getVisibility()I

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    invoke-static {v5}, Lk0/a;->b(I)I

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    invoke-static {v1}, Landroidx/fragment/app/B;->A(I)Z

    .line 88
    .line 89
    .line 90
    move-result v6

    .line 91
    if-eqz v6, :cond_2

    .line 92
    .line 93
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    :cond_2
    invoke-virtual {v4, v5, v1, p0}, Landroidx/fragment/app/h;->a(IILandroidx/fragment/app/H;)V

    .line 97
    .line 98
    .line 99
    :cond_3
    const/4 v4, 0x4

    .line 100
    iput v4, v2, Landroidx/fragment/app/o;->k:I

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :pswitch_4
    invoke-virtual {p0}, Landroidx/fragment/app/H;->a()V

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :pswitch_5
    invoke-virtual {p0}, Landroidx/fragment/app/H;->j()V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0}, Landroidx/fragment/app/H;->f()V

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :pswitch_6
    invoke-virtual {p0}, Landroidx/fragment/app/H;->e()V

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :pswitch_7
    invoke-virtual {p0}, Landroidx/fragment/app/H;->c()V

    .line 119
    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_4
    add-int/lit8 v5, v5, -0x1

    .line 123
    .line 124
    packed-switch v5, :pswitch_data_1

    .line 125
    .line 126
    .line 127
    goto :goto_0

    .line 128
    :pswitch_8
    invoke-virtual {p0}, Landroidx/fragment/app/H;->l()V

    .line 129
    .line 130
    .line 131
    goto :goto_0

    .line 132
    :pswitch_9
    const/4 v4, 0x5

    .line 133
    iput v4, v2, Landroidx/fragment/app/o;->k:I

    .line 134
    .line 135
    goto :goto_0

    .line 136
    :pswitch_a
    invoke-virtual {p0}, Landroidx/fragment/app/H;->q()V

    .line 137
    .line 138
    .line 139
    goto :goto_0

    .line 140
    :pswitch_b
    invoke-static {v6}, Landroidx/fragment/app/B;->A(I)Z

    .line 141
    .line 142
    .line 143
    move-result v4

    .line 144
    if-eqz v4, :cond_5

    .line 145
    .line 146
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    :cond_5
    iget-object v4, v2, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 150
    .line 151
    if-eqz v4, :cond_6

    .line 152
    .line 153
    iget-object v4, v2, Landroidx/fragment/app/o;->m:Landroid/util/SparseArray;

    .line 154
    .line 155
    if-nez v4, :cond_6

    .line 156
    .line 157
    invoke-virtual {p0}, Landroidx/fragment/app/H;->o()V

    .line 158
    .line 159
    .line 160
    :cond_6
    iget-object v4, v2, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 161
    .line 162
    if-eqz v4, :cond_8

    .line 163
    .line 164
    iget-object v4, v2, Landroidx/fragment/app/o;->O:Landroid/view/ViewGroup;

    .line 165
    .line 166
    if-eqz v4, :cond_8

    .line 167
    .line 168
    invoke-virtual {v2}, Landroidx/fragment/app/o;->o()Landroidx/fragment/app/B;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    invoke-virtual {v5}, Landroidx/fragment/app/B;->z()LT1/j;

    .line 173
    .line 174
    .line 175
    move-result-object v5

    .line 176
    invoke-static {v4, v5}, Landroidx/fragment/app/h;->f(Landroid/view/ViewGroup;LT1/j;)Landroidx/fragment/app/h;

    .line 177
    .line 178
    .line 179
    move-result-object v4

    .line 180
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 181
    .line 182
    .line 183
    invoke-static {v1}, Landroidx/fragment/app/B;->A(I)Z

    .line 184
    .line 185
    .line 186
    move-result v5

    .line 187
    if-eqz v5, :cond_7

    .line 188
    .line 189
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    :cond_7
    invoke-virtual {v4, v0, v6, p0}, Landroidx/fragment/app/h;->a(IILandroidx/fragment/app/H;)V

    .line 193
    .line 194
    .line 195
    :cond_8
    iput v6, v2, Landroidx/fragment/app/o;->k:I

    .line 196
    .line 197
    goto/16 :goto_0

    .line 198
    .line 199
    :pswitch_c
    iput-boolean v3, v2, Landroidx/fragment/app/o;->y:Z

    .line 200
    .line 201
    iput v1, v2, Landroidx/fragment/app/o;->k:I

    .line 202
    .line 203
    goto/16 :goto_0

    .line 204
    .line 205
    :pswitch_d
    invoke-virtual {p0}, Landroidx/fragment/app/H;->h()V

    .line 206
    .line 207
    .line 208
    iput v0, v2, Landroidx/fragment/app/o;->k:I

    .line 209
    .line 210
    goto/16 :goto_0

    .line 211
    .line 212
    :pswitch_e
    invoke-virtual {p0}, Landroidx/fragment/app/H;->g()V

    .line 213
    .line 214
    .line 215
    goto/16 :goto_0

    .line 216
    .line 217
    :pswitch_f
    invoke-virtual {p0}, Landroidx/fragment/app/H;->i()V

    .line 218
    .line 219
    .line 220
    goto/16 :goto_0

    .line 221
    .line 222
    :cond_9
    iget-boolean v4, v2, Landroidx/fragment/app/o;->T:Z

    .line 223
    .line 224
    if-eqz v4, :cond_f

    .line 225
    .line 226
    iget-object v4, v2, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 227
    .line 228
    if-eqz v4, :cond_d

    .line 229
    .line 230
    iget-object v4, v2, Landroidx/fragment/app/o;->O:Landroid/view/ViewGroup;

    .line 231
    .line 232
    if-eqz v4, :cond_d

    .line 233
    .line 234
    invoke-virtual {v2}, Landroidx/fragment/app/o;->o()Landroidx/fragment/app/B;

    .line 235
    .line 236
    .line 237
    move-result-object v5

    .line 238
    invoke-virtual {v5}, Landroidx/fragment/app/B;->z()LT1/j;

    .line 239
    .line 240
    .line 241
    move-result-object v5

    .line 242
    invoke-static {v4, v5}, Landroidx/fragment/app/h;->f(Landroid/view/ViewGroup;LT1/j;)Landroidx/fragment/app/h;

    .line 243
    .line 244
    .line 245
    move-result-object v4

    .line 246
    iget-boolean v5, v2, Landroidx/fragment/app/o;->J:Z

    .line 247
    .line 248
    if-eqz v5, :cond_b

    .line 249
    .line 250
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 251
    .line 252
    .line 253
    invoke-static {v1}, Landroidx/fragment/app/B;->A(I)Z

    .line 254
    .line 255
    .line 256
    move-result v1

    .line 257
    if-eqz v1, :cond_a

    .line 258
    .line 259
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    :cond_a
    invoke-virtual {v4, v6, v0, p0}, Landroidx/fragment/app/h;->a(IILandroidx/fragment/app/H;)V

    .line 263
    .line 264
    .line 265
    goto :goto_1

    .line 266
    :cond_b
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 267
    .line 268
    .line 269
    invoke-static {v1}, Landroidx/fragment/app/B;->A(I)Z

    .line 270
    .line 271
    .line 272
    move-result v5

    .line 273
    if-eqz v5, :cond_c

    .line 274
    .line 275
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    :cond_c
    invoke-virtual {v4, v1, v0, p0}, Landroidx/fragment/app/h;->a(IILandroidx/fragment/app/H;)V

    .line 279
    .line 280
    .line 281
    :cond_d
    :goto_1
    iget-object v1, v2, Landroidx/fragment/app/o;->C:Landroidx/fragment/app/B;

    .line 282
    .line 283
    if-eqz v1, :cond_e

    .line 284
    .line 285
    iget-boolean v4, v2, Landroidx/fragment/app/o;->v:Z

    .line 286
    .line 287
    if-eqz v4, :cond_e

    .line 288
    .line 289
    invoke-static {v2}, Landroidx/fragment/app/B;->B(Landroidx/fragment/app/o;)Z

    .line 290
    .line 291
    .line 292
    move-result v4

    .line 293
    if-eqz v4, :cond_e

    .line 294
    .line 295
    iput-boolean v0, v1, Landroidx/fragment/app/B;->x:Z

    .line 296
    .line 297
    :cond_e
    iput-boolean v3, v2, Landroidx/fragment/app/o;->T:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 298
    .line 299
    :cond_f
    iput-boolean v3, p0, Landroidx/fragment/app/H;->d:Z

    .line 300
    .line 301
    return-void

    .line 302
    :goto_2
    iput-boolean v3, p0, Landroidx/fragment/app/H;->d:Z

    .line 303
    .line 304
    throw v0

    .line 305
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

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
    :pswitch_data_1
    .packed-switch -0x1
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
    .end packed-switch
.end method

.method public final l()V
    .locals 3

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/B;->A(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    iget-object v1, p0, Landroidx/fragment/app/H;->c:Landroidx/fragment/app/o;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, v1, Landroidx/fragment/app/o;->E:Landroidx/fragment/app/B;

    .line 14
    .line 15
    const/4 v2, 0x5

    .line 16
    invoke-virtual {v0, v2}, Landroidx/fragment/app/B;->p(I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, v1, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-object v0, v1, Landroidx/fragment/app/o;->X:Landroidx/fragment/app/J;

    .line 24
    .line 25
    sget-object v2, Landroidx/lifecycle/l;->ON_PAUSE:Landroidx/lifecycle/l;

    .line 26
    .line 27
    invoke-virtual {v0, v2}, Landroidx/fragment/app/J;->b(Landroidx/lifecycle/l;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-object v0, v1, Landroidx/fragment/app/o;->W:Landroidx/lifecycle/t;

    .line 31
    .line 32
    sget-object v2, Landroidx/lifecycle/l;->ON_PAUSE:Landroidx/lifecycle/l;

    .line 33
    .line 34
    invoke-virtual {v0, v2}, Landroidx/lifecycle/t;->d(Landroidx/lifecycle/l;)V

    .line 35
    .line 36
    .line 37
    const/4 v0, 0x6

    .line 38
    iput v0, v1, Landroidx/fragment/app/o;->k:I

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    iput-boolean v0, v1, Landroidx/fragment/app/o;->N:Z

    .line 42
    .line 43
    iget-object v0, p0, Landroidx/fragment/app/H;->a:Lm2/h;

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-virtual {v0, v1}, Lm2/h;->B(Z)V

    .line 47
    .line 48
    .line 49
    return-void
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

.method public final m(Ljava/lang/ClassLoader;)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/H;->c:Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/fragment/app/o;->l:Landroid/os/Bundle;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    invoke-virtual {v1, p1}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, v0, Landroidx/fragment/app/o;->l:Landroid/os/Bundle;

    .line 12
    .line 13
    const-string v1, "android:view_state"

    .line 14
    .line 15
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getSparseParcelableArray(Ljava/lang/String;)Landroid/util/SparseArray;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, v0, Landroidx/fragment/app/o;->m:Landroid/util/SparseArray;

    .line 20
    .line 21
    iget-object p1, v0, Landroidx/fragment/app/o;->l:Landroid/os/Bundle;

    .line 22
    .line 23
    const-string v1, "android:view_registry_state"

    .line 24
    .line 25
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, v0, Landroidx/fragment/app/o;->n:Landroid/os/Bundle;

    .line 30
    .line 31
    iget-object p1, v0, Landroidx/fragment/app/o;->l:Landroid/os/Bundle;

    .line 32
    .line 33
    const-string v1, "android:target_state"

    .line 34
    .line 35
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput-object p1, v0, Landroidx/fragment/app/o;->s:Ljava/lang/String;

    .line 40
    .line 41
    iget-object p1, v0, Landroidx/fragment/app/o;->s:Ljava/lang/String;

    .line 42
    .line 43
    if-eqz p1, :cond_1

    .line 44
    .line 45
    iget-object p1, v0, Landroidx/fragment/app/o;->l:Landroid/os/Bundle;

    .line 46
    .line 47
    const-string v1, "android:target_req_state"

    .line 48
    .line 49
    const/4 v2, 0x0

    .line 50
    invoke-virtual {p1, v1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    iput p1, v0, Landroidx/fragment/app/o;->t:I

    .line 55
    .line 56
    :cond_1
    iget-object p1, v0, Landroidx/fragment/app/o;->o:Ljava/lang/Boolean;

    .line 57
    .line 58
    const/4 v1, 0x1

    .line 59
    if-eqz p1, :cond_2

    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    iput-boolean p1, v0, Landroidx/fragment/app/o;->R:Z

    .line 66
    .line 67
    const/4 p1, 0x0

    .line 68
    iput-object p1, v0, Landroidx/fragment/app/o;->o:Ljava/lang/Boolean;

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_2
    iget-object p1, v0, Landroidx/fragment/app/o;->l:Landroid/os/Bundle;

    .line 72
    .line 73
    const-string v2, "android:user_visible_hint"

    .line 74
    .line 75
    invoke-virtual {p1, v2, v1}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    iput-boolean p1, v0, Landroidx/fragment/app/o;->R:Z

    .line 80
    .line 81
    :goto_0
    iget-boolean p1, v0, Landroidx/fragment/app/o;->R:Z

    .line 82
    .line 83
    if-nez p1, :cond_3

    .line 84
    .line 85
    iput-boolean v1, v0, Landroidx/fragment/app/o;->Q:Z

    .line 86
    .line 87
    :cond_3
    :goto_1
    return-void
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

.method public final n()V
    .locals 6

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/B;->A(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    iget-object v1, p0, Landroidx/fragment/app/H;->c:Landroidx/fragment/app/o;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, v1, Landroidx/fragment/app/o;->S:Landroidx/fragment/app/n;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    move-object v0, v2

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    iget-object v0, v0, Landroidx/fragment/app/n;->k:Landroid/view/View;

    .line 21
    .line 22
    :goto_0
    if-eqz v0, :cond_4

    .line 23
    .line 24
    iget-object v3, v1, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 25
    .line 26
    if-ne v0, v3, :cond_2

    .line 27
    .line 28
    goto :goto_2

    .line 29
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    :goto_1
    if-eqz v3, :cond_4

    .line 34
    .line 35
    iget-object v4, v1, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 36
    .line 37
    if-ne v3, v4, :cond_3

    .line 38
    .line 39
    :goto_2
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    .line 40
    .line 41
    .line 42
    const/4 v3, 0x2

    .line 43
    invoke-static {v3}, Landroidx/fragment/app/B;->A(I)Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-eqz v3, :cond_4

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    iget-object v0, v1, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 56
    .line 57
    invoke-virtual {v0}, Landroid/view/View;->findFocus()Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_3
    invoke-interface {v3}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    goto :goto_1

    .line 70
    :cond_4
    :goto_3
    invoke-virtual {v1}, Landroidx/fragment/app/o;->j()Landroidx/fragment/app/n;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iput-object v2, v0, Landroidx/fragment/app/n;->k:Landroid/view/View;

    .line 75
    .line 76
    iget-object v0, v1, Landroidx/fragment/app/o;->E:Landroidx/fragment/app/B;

    .line 77
    .line 78
    invoke-virtual {v0}, Landroidx/fragment/app/B;->F()V

    .line 79
    .line 80
    .line 81
    iget-object v0, v1, Landroidx/fragment/app/o;->E:Landroidx/fragment/app/B;

    .line 82
    .line 83
    const/4 v3, 0x1

    .line 84
    invoke-virtual {v0, v3}, Landroidx/fragment/app/B;->t(Z)Z

    .line 85
    .line 86
    .line 87
    const/4 v0, 0x7

    .line 88
    iput v0, v1, Landroidx/fragment/app/o;->k:I

    .line 89
    .line 90
    const/4 v3, 0x0

    .line 91
    iput-boolean v3, v1, Landroidx/fragment/app/o;->N:Z

    .line 92
    .line 93
    invoke-virtual {v1}, Landroidx/fragment/app/o;->C()V

    .line 94
    .line 95
    .line 96
    iget-boolean v4, v1, Landroidx/fragment/app/o;->N:Z

    .line 97
    .line 98
    if-eqz v4, :cond_6

    .line 99
    .line 100
    iget-object v4, v1, Landroidx/fragment/app/o;->W:Landroidx/lifecycle/t;

    .line 101
    .line 102
    sget-object v5, Landroidx/lifecycle/l;->ON_RESUME:Landroidx/lifecycle/l;

    .line 103
    .line 104
    invoke-virtual {v4, v5}, Landroidx/lifecycle/t;->d(Landroidx/lifecycle/l;)V

    .line 105
    .line 106
    .line 107
    iget-object v4, v1, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 108
    .line 109
    if-eqz v4, :cond_5

    .line 110
    .line 111
    iget-object v4, v1, Landroidx/fragment/app/o;->X:Landroidx/fragment/app/J;

    .line 112
    .line 113
    iget-object v4, v4, Landroidx/fragment/app/J;->l:Landroidx/lifecycle/t;

    .line 114
    .line 115
    invoke-virtual {v4, v5}, Landroidx/lifecycle/t;->d(Landroidx/lifecycle/l;)V

    .line 116
    .line 117
    .line 118
    :cond_5
    iget-object v4, v1, Landroidx/fragment/app/o;->E:Landroidx/fragment/app/B;

    .line 119
    .line 120
    iput-boolean v3, v4, Landroidx/fragment/app/B;->y:Z

    .line 121
    .line 122
    iput-boolean v3, v4, Landroidx/fragment/app/B;->z:Z

    .line 123
    .line 124
    iget-object v5, v4, Landroidx/fragment/app/B;->F:Landroidx/fragment/app/D;

    .line 125
    .line 126
    iput-boolean v3, v5, Landroidx/fragment/app/D;->h:Z

    .line 127
    .line 128
    invoke-virtual {v4, v0}, Landroidx/fragment/app/B;->p(I)V

    .line 129
    .line 130
    .line 131
    iget-object v0, p0, Landroidx/fragment/app/H;->a:Lm2/h;

    .line 132
    .line 133
    invoke-virtual {v0, v3}, Lm2/h;->H(Z)V

    .line 134
    .line 135
    .line 136
    iput-object v2, v1, Landroidx/fragment/app/o;->l:Landroid/os/Bundle;

    .line 137
    .line 138
    iput-object v2, v1, Landroidx/fragment/app/o;->m:Landroid/util/SparseArray;

    .line 139
    .line 140
    iput-object v2, v1, Landroidx/fragment/app/o;->n:Landroid/os/Bundle;

    .line 141
    .line 142
    return-void

    .line 143
    :cond_6
    new-instance v0, Landroidx/fragment/app/N;

    .line 144
    .line 145
    new-instance v2, Ljava/lang/StringBuilder;

    .line 146
    .line 147
    const-string v3, "Fragment "

    .line 148
    .line 149
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    const-string v1, " did not call through to super.onResume()"

    .line 156
    .line 157
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    throw v0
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

.method public final o()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/H;->c:Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance v1, Landroid/util/SparseArray;

    .line 9
    .line 10
    invoke-direct {v1}, Landroid/util/SparseArray;-><init>()V

    .line 11
    .line 12
    .line 13
    iget-object v2, v0, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Landroid/view/View;->saveHierarchyState(Landroid/util/SparseArray;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-lez v2, :cond_1

    .line 23
    .line 24
    iput-object v1, v0, Landroidx/fragment/app/o;->m:Landroid/util/SparseArray;

    .line 25
    .line 26
    :cond_1
    new-instance v1, Landroid/os/Bundle;

    .line 27
    .line 28
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 29
    .line 30
    .line 31
    iget-object v2, v0, Landroidx/fragment/app/o;->X:Landroidx/fragment/app/J;

    .line 32
    .line 33
    iget-object v2, v2, Landroidx/fragment/app/J;->m:Lcom/bumptech/glide/manager/w;

    .line 34
    .line 35
    invoke-virtual {v2, v1}, Lcom/bumptech/glide/manager/w;->e(Landroid/os/Bundle;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-nez v2, :cond_2

    .line 43
    .line 44
    iput-object v1, v0, Landroidx/fragment/app/o;->n:Landroid/os/Bundle;

    .line 45
    .line 46
    :cond_2
    :goto_0
    return-void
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

.method public final p()V
    .locals 5

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/B;->A(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    iget-object v1, p0, Landroidx/fragment/app/H;->c:Landroidx/fragment/app/o;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, v1, Landroidx/fragment/app/o;->E:Landroidx/fragment/app/B;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroidx/fragment/app/B;->F()V

    .line 16
    .line 17
    .line 18
    iget-object v0, v1, Landroidx/fragment/app/o;->E:Landroidx/fragment/app/B;

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    invoke-virtual {v0, v2}, Landroidx/fragment/app/B;->t(Z)Z

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x5

    .line 25
    iput v0, v1, Landroidx/fragment/app/o;->k:I

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    iput-boolean v2, v1, Landroidx/fragment/app/o;->N:Z

    .line 29
    .line 30
    invoke-virtual {v1}, Landroidx/fragment/app/o;->E()V

    .line 31
    .line 32
    .line 33
    iget-boolean v3, v1, Landroidx/fragment/app/o;->N:Z

    .line 34
    .line 35
    if-eqz v3, :cond_2

    .line 36
    .line 37
    iget-object v3, v1, Landroidx/fragment/app/o;->W:Landroidx/lifecycle/t;

    .line 38
    .line 39
    sget-object v4, Landroidx/lifecycle/l;->ON_START:Landroidx/lifecycle/l;

    .line 40
    .line 41
    invoke-virtual {v3, v4}, Landroidx/lifecycle/t;->d(Landroidx/lifecycle/l;)V

    .line 42
    .line 43
    .line 44
    iget-object v3, v1, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 45
    .line 46
    if-eqz v3, :cond_1

    .line 47
    .line 48
    iget-object v3, v1, Landroidx/fragment/app/o;->X:Landroidx/fragment/app/J;

    .line 49
    .line 50
    iget-object v3, v3, Landroidx/fragment/app/J;->l:Landroidx/lifecycle/t;

    .line 51
    .line 52
    invoke-virtual {v3, v4}, Landroidx/lifecycle/t;->d(Landroidx/lifecycle/l;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    iget-object v1, v1, Landroidx/fragment/app/o;->E:Landroidx/fragment/app/B;

    .line 56
    .line 57
    iput-boolean v2, v1, Landroidx/fragment/app/B;->y:Z

    .line 58
    .line 59
    iput-boolean v2, v1, Landroidx/fragment/app/B;->z:Z

    .line 60
    .line 61
    iget-object v3, v1, Landroidx/fragment/app/B;->F:Landroidx/fragment/app/D;

    .line 62
    .line 63
    iput-boolean v2, v3, Landroidx/fragment/app/D;->h:Z

    .line 64
    .line 65
    invoke-virtual {v1, v0}, Landroidx/fragment/app/B;->p(I)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Landroidx/fragment/app/H;->a:Lm2/h;

    .line 69
    .line 70
    invoke-virtual {v0, v2}, Lm2/h;->J(Z)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_2
    new-instance v0, Landroidx/fragment/app/N;

    .line 75
    .line 76
    new-instance v2, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    const-string v3, "Fragment "

    .line 79
    .line 80
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string v1, " did not call through to super.onStart()"

    .line 87
    .line 88
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    throw v0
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

.method public final q()V
    .locals 4

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/B;->A(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    iget-object v1, p0, Landroidx/fragment/app/H;->c:Landroidx/fragment/app/o;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, v1, Landroidx/fragment/app/o;->E:Landroidx/fragment/app/B;

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    iput-boolean v2, v0, Landroidx/fragment/app/B;->z:Z

    .line 17
    .line 18
    iget-object v3, v0, Landroidx/fragment/app/B;->F:Landroidx/fragment/app/D;

    .line 19
    .line 20
    iput-boolean v2, v3, Landroidx/fragment/app/D;->h:Z

    .line 21
    .line 22
    const/4 v2, 0x4

    .line 23
    invoke-virtual {v0, v2}, Landroidx/fragment/app/B;->p(I)V

    .line 24
    .line 25
    .line 26
    iget-object v0, v1, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    iget-object v0, v1, Landroidx/fragment/app/o;->X:Landroidx/fragment/app/J;

    .line 31
    .line 32
    sget-object v3, Landroidx/lifecycle/l;->ON_STOP:Landroidx/lifecycle/l;

    .line 33
    .line 34
    invoke-virtual {v0, v3}, Landroidx/fragment/app/J;->b(Landroidx/lifecycle/l;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    iget-object v0, v1, Landroidx/fragment/app/o;->W:Landroidx/lifecycle/t;

    .line 38
    .line 39
    sget-object v3, Landroidx/lifecycle/l;->ON_STOP:Landroidx/lifecycle/l;

    .line 40
    .line 41
    invoke-virtual {v0, v3}, Landroidx/lifecycle/t;->d(Landroidx/lifecycle/l;)V

    .line 42
    .line 43
    .line 44
    iput v2, v1, Landroidx/fragment/app/o;->k:I

    .line 45
    .line 46
    const/4 v0, 0x0

    .line 47
    iput-boolean v0, v1, Landroidx/fragment/app/o;->N:Z

    .line 48
    .line 49
    invoke-virtual {v1}, Landroidx/fragment/app/o;->F()V

    .line 50
    .line 51
    .line 52
    iget-boolean v2, v1, Landroidx/fragment/app/o;->N:Z

    .line 53
    .line 54
    if-eqz v2, :cond_2

    .line 55
    .line 56
    iget-object v1, p0, Landroidx/fragment/app/H;->a:Lm2/h;

    .line 57
    .line 58
    invoke-virtual {v1, v0}, Lm2/h;->K(Z)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_2
    new-instance v0, Landroidx/fragment/app/N;

    .line 63
    .line 64
    new-instance v2, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    const-string v3, "Fragment "

    .line 67
    .line 68
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string v1, " did not call through to super.onStop()"

    .line 75
    .line 76
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    throw v0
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
