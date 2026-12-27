.class public final Lp3/j;
.super Lr0/D;
.source "SourceFile"


# instance fields
.field public final n:Ljava/util/ArrayList;

.field public o:Z

.field public p:I

.field public q:I

.field public r:I

.field public s:Lp3/i;


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lr0/D;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lp3/j;->p:I

    .line 6
    .line 7
    iput v0, p0, Lp3/j;->q:I

    .line 8
    .line 9
    iput v0, p0, Lp3/j;->r:I

    .line 10
    .line 11
    iput-object p1, p0, Lp3/j;->n:Ljava/util/ArrayList;

    .line 12
    .line 13
    iput-boolean p2, p0, Lp3/j;->o:Z

    .line 14
    .line 15
    return-void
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
.method public final c()I
    .locals 1

    .line 1
    iget-object v0, p0, Lp3/j;->n:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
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

.method public final e(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lp3/j;->n:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lr3/b;

    .line 10
    .line 11
    iget p1, p1, Lr3/b;->d:I

    .line 12
    .line 13
    return p1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return p1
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

.method public final j(Lr0/e0;I)V
    .locals 7

    .line 1
    check-cast p1, Lp3/h;

    .line 2
    .line 3
    iget-object v0, p0, Lp3/j;->n:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    check-cast p2, Lr3/b;

    .line 10
    .line 11
    iget-object v0, p1, Lp3/h;->E:Landroid/widget/ImageView;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget v2, p0, Lp3/j;->p:I

    .line 22
    .line 23
    if-lez v2, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    iget v2, v2, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 35
    .line 36
    int-to-float v2, v2

    .line 37
    const v3, 0x3ee147ae    # 0.44f

    .line 38
    .line 39
    .line 40
    mul-float v3, v3, v2

    .line 41
    .line 42
    float-to-int v3, v3

    .line 43
    const/16 v4, 0xb4

    .line 44
    .line 45
    invoke-static {v4, v3}, Ljava/lang/Math;->max(II)I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    iput v3, p0, Lp3/j;->p:I

    .line 50
    .line 51
    const v3, 0x3f6147ae    # 0.88f

    .line 52
    .line 53
    .line 54
    mul-float v2, v2, v3

    .line 55
    .line 56
    float-to-int v2, v2

    .line 57
    const/16 v3, 0x140

    .line 58
    .line 59
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    iput v2, p0, Lp3/j;->q:I

    .line 64
    .line 65
    iget v2, p0, Lp3/j;->p:I

    .line 66
    .line 67
    iput v2, p0, Lp3/j;->r:I

    .line 68
    .line 69
    :goto_0
    iget v2, p2, Lr3/b;->d:I

    .line 70
    .line 71
    iget v3, p2, Lr3/b;->a:I

    .line 72
    .line 73
    if-nez v2, :cond_1

    .line 74
    .line 75
    iget v4, p0, Lp3/j;->p:I

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_1
    iget v4, p0, Lp3/j;->q:I

    .line 79
    .line 80
    :goto_1
    if-nez v2, :cond_2

    .line 81
    .line 82
    iget v2, p0, Lp3/j;->p:I

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_2
    iget v2, p0, Lp3/j;->r:I

    .line 86
    .line 87
    :goto_2
    const/4 v5, 0x1

    .line 88
    :try_start_0
    invoke-static {v1}, Lcom/bumptech/glide/c;->g(Landroid/content/Context;)Lcom/bumptech/glide/o;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    invoke-virtual {v1, v6}, Lcom/bumptech/glide/o;->r(Ljava/lang/Integer;)Lcom/bumptech/glide/l;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {v1, v4, v2}, Lo1/a;->x(II)Lo1/a;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    check-cast v1, Lcom/bumptech/glide/l;

    .line 105
    .line 106
    invoke-virtual {v1}, Lo1/a;->e()Lo1/a;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    check-cast v1, Lcom/bumptech/glide/l;

    .line 111
    .line 112
    invoke-virtual {v1, v5}, Lo1/a;->F(Z)Lo1/a;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    check-cast v1, Lcom/bumptech/glide/l;

    .line 117
    .line 118
    sget-object v2, LZ0/k;->c:LZ0/k;

    .line 119
    .line 120
    invoke-virtual {v1, v2}, Lo1/a;->i(LZ0/k;)Lo1/a;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    check-cast v1, Lcom/bumptech/glide/l;

    .line 125
    .line 126
    invoke-virtual {v1}, Lo1/a;->k()Lo1/a;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    check-cast v1, Lcom/bumptech/glide/l;

    .line 131
    .line 132
    invoke-virtual {v1, v0}, Lcom/bumptech/glide/l;->S(Landroid/widget/ImageView;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 133
    .line 134
    .line 135
    goto :goto_3

    .line 136
    :catchall_0
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 137
    .line 138
    .line 139
    :goto_3
    iget-object v0, p2, Lr3/b;->b:Ljava/lang/String;

    .line 140
    .line 141
    iget-object v1, p1, Lp3/h;->F:Landroid/widget/TextView;

    .line 142
    .line 143
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 144
    .line 145
    .line 146
    iget-boolean v0, p0, Lp3/j;->o:Z

    .line 147
    .line 148
    if-eqz v0, :cond_3

    .line 149
    .line 150
    const/4 v0, -0x1

    .line 151
    goto :goto_4

    .line 152
    :cond_3
    const/high16 v0, -0x1000000

    .line 153
    .line 154
    :goto_4
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 155
    .line 156
    .line 157
    iget p2, p2, Lr3/b;->d:I

    .line 158
    .line 159
    rem-int/lit8 p2, p2, 0xa

    .line 160
    .line 161
    iget-object v0, p1, Lr0/e0;->k:Landroid/view/View;

    .line 162
    .line 163
    if-lt p2, v5, :cond_4

    .line 164
    .line 165
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 166
    .line 167
    .line 168
    move-result-object p2

    .line 169
    check-cast p2, Lr0/j0;

    .line 170
    .line 171
    if-eqz p2, :cond_4

    .line 172
    .line 173
    iget-boolean v1, p2, Lr0/j0;->f:Z

    .line 174
    .line 175
    if-nez v1, :cond_4

    .line 176
    .line 177
    iput-boolean v5, p2, Lr0/j0;->f:Z

    .line 178
    .line 179
    :cond_4
    new-instance p2, LB3/w;

    .line 180
    .line 181
    const/16 v1, 0xe

    .line 182
    .line 183
    invoke-direct {p2, v1, p0, p1}, LB3/w;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v0, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 187
    .line 188
    .line 189
    return-void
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

.method public final l(Landroid/view/ViewGroup;I)Lr0/e0;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    new-instance p2, Lp3/h;

    .line 5
    .line 6
    const v1, 0x7f0d009b

    .line 7
    .line 8
    .line 9
    invoke-static {p1, v1, p1, v0}, Lcom/google/android/gms/internal/ads/Up;->g(Landroid/view/ViewGroup;ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-direct {p2, p1}, Lp3/h;-><init>(Landroid/view/View;)V

    .line 14
    .line 15
    .line 16
    return-object p2

    .line 17
    :cond_0
    new-instance p2, Lp3/h;

    .line 18
    .line 19
    const v1, 0x7f0d009a

    .line 20
    .line 21
    .line 22
    invoke-static {p1, v1, p1, v0}, Lcom/google/android/gms/internal/ads/Up;->g(Landroid/view/ViewGroup;ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-direct {p2, p1}, Lp3/h;-><init>(Landroid/view/View;)V

    .line 27
    .line 28
    .line 29
    return-object p2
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

.method public final q(Lr0/e0;)V
    .locals 2

    .line 1
    check-cast p1, Lp3/h;

    .line 2
    .line 3
    :try_start_0
    iget-object v0, p1, Lp3/h;->E:Landroid/widget/ImageView;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Lcom/bumptech/glide/c;->g(Landroid/content/Context;)Lcom/bumptech/glide/o;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p1, Lp3/h;->E:Landroid/widget/ImageView;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/o;->n(Landroid/view/View;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    :catchall_0
    iget-object p1, p1, Lp3/h;->E:Landroid/widget/ImageView;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 26
    .line 27
    .line 28
    return-void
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
