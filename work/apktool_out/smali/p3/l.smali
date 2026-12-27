.class public final Lp3/l;
.super Lr0/D;
.source "SourceFile"


# instance fields
.field public final n:Ljava/util/ArrayList;

.field public o:I


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lr0/D;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lp3/l;->o:I

    .line 6
    .line 7
    iput-object p1, p0, Lp3/l;->n:Ljava/util/ArrayList;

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
.end method


# virtual methods
.method public final c()I
    .locals 1

    .line 1
    iget-object v0, p0, Lp3/l;->n:Ljava/util/ArrayList;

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

.method public final j(Lr0/e0;I)V
    .locals 5

    .line 1
    check-cast p1, Lp3/k;

    .line 2
    .line 3
    iget-object v0, p0, Lp3/l;->n:Ljava/util/ArrayList;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    if-ltz p2, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-lt p2, v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    check-cast p2, Lr3/c;

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    const/4 p2, 0x0

    .line 24
    :goto_1
    if-nez p2, :cond_2

    .line 25
    .line 26
    goto/16 :goto_5

    .line 27
    .line 28
    :cond_2
    iget v0, p2, Lr3/c;->a:I

    .line 29
    .line 30
    iget p2, p2, Lr3/c;->b:I

    .line 31
    .line 32
    rem-int/lit8 p2, p2, 0xa

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    if-ne p2, v1, :cond_3

    .line 36
    .line 37
    const/4 p2, 0x1

    .line 38
    goto :goto_2

    .line 39
    :cond_3
    const/4 p2, 0x0

    .line 40
    :goto_2
    iget-object p1, p1, Lp3/k;->E:Lcom/anagh/openliquid/internal/util/RoundedImageView;

    .line 41
    .line 42
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    instance-of v3, v2, Landroidx/constraintlayout/widget/d;

    .line 47
    .line 48
    if-eqz v3, :cond_5

    .line 49
    .line 50
    check-cast v2, Landroidx/constraintlayout/widget/d;

    .line 51
    .line 52
    if-eqz p2, :cond_4

    .line 53
    .line 54
    const-string v3, "2:1"

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_4
    const-string v3, "1:1"

    .line 58
    .line 59
    :goto_3
    iget-object v4, v2, Landroidx/constraintlayout/widget/d;->G:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    if-nez v4, :cond_5

    .line 66
    .line 67
    iput-object v3, v2, Landroidx/constraintlayout/widget/d;->G:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {p1, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 70
    .line 71
    .line 72
    :cond_5
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    iget v3, p0, Lp3/l;->o:I

    .line 81
    .line 82
    if-gtz v3, :cond_6

    .line 83
    .line 84
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    iget v3, v3, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 93
    .line 94
    int-to-float v3, v3

    .line 95
    const v4, 0x3f59999a    # 0.85f

    .line 96
    .line 97
    .line 98
    mul-float v3, v3, v4

    .line 99
    .line 100
    float-to-int v3, v3

    .line 101
    const/16 v4, 0x140

    .line 102
    .line 103
    invoke-static {v4, v3}, Ljava/lang/Math;->max(II)I

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    iput v3, p0, Lp3/l;->o:I

    .line 108
    .line 109
    :cond_6
    iget v3, p0, Lp3/l;->o:I

    .line 110
    .line 111
    if-eqz p2, :cond_7

    .line 112
    .line 113
    div-int/lit8 p2, v3, 0x2

    .line 114
    .line 115
    const/16 v4, 0xa0

    .line 116
    .line 117
    invoke-static {v4, p2}, Ljava/lang/Math;->max(II)I

    .line 118
    .line 119
    .line 120
    move-result p2

    .line 121
    goto :goto_4

    .line 122
    :cond_7
    move p2, v3

    .line 123
    :goto_4
    :try_start_0
    invoke-static {v2}, Lcom/bumptech/glide/c;->g(Landroid/content/Context;)Lcom/bumptech/glide/o;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    invoke-virtual {v2, v4}, Lcom/bumptech/glide/o;->r(Ljava/lang/Integer;)Lcom/bumptech/glide/l;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    invoke-virtual {v2, v3, p2}, Lo1/a;->x(II)Lo1/a;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    check-cast p2, Lcom/bumptech/glide/l;

    .line 140
    .line 141
    invoke-virtual {p2}, Lo1/a;->n()Lo1/a;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    check-cast p2, Lcom/bumptech/glide/l;

    .line 146
    .line 147
    invoke-virtual {p2, v1}, Lo1/a;->F(Z)Lo1/a;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    check-cast p2, Lcom/bumptech/glide/l;

    .line 152
    .line 153
    sget-object v1, LZ0/k;->c:LZ0/k;

    .line 154
    .line 155
    invoke-virtual {p2, v1}, Lo1/a;->i(LZ0/k;)Lo1/a;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    check-cast p2, Lcom/bumptech/glide/l;

    .line 160
    .line 161
    invoke-virtual {p2}, Lo1/a;->k()Lo1/a;

    .line 162
    .line 163
    .line 164
    move-result-object p2

    .line 165
    check-cast p2, Lcom/bumptech/glide/l;

    .line 166
    .line 167
    invoke-virtual {p2, p1}, Lcom/bumptech/glide/l;->S(Landroid/widget/ImageView;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 168
    .line 169
    .line 170
    return-void

    .line 171
    :catchall_0
    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/AppCompatImageView;->setImageResource(I)V

    .line 172
    .line 173
    .line 174
    :goto_5
    return-void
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

.method public final l(Landroid/view/ViewGroup;I)Lr0/e0;
    .locals 1

    .line 1
    const p2, 0x7f0d013d

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-static {p1, p2, p1, v0}, Lcom/google/android/gms/internal/ads/Up;->g(Landroid/view/ViewGroup;ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance p2, Lp3/k;

    .line 10
    .line 11
    invoke-direct {p2, p1}, Lp3/k;-><init>(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    return-object p2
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

.method public final q(Lr0/e0;)V
    .locals 2

    .line 1
    check-cast p1, Lp3/k;

    .line 2
    .line 3
    :try_start_0
    iget-object v0, p1, Lp3/k;->E:Lcom/anagh/openliquid/internal/util/RoundedImageView;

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
    iget-object v1, p1, Lp3/k;->E:Lcom/anagh/openliquid/internal/util/RoundedImageView;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/o;->n(Landroid/view/View;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    :catchall_0
    iget-object p1, p1, Lp3/k;->E:Lcom/anagh/openliquid/internal/util/RoundedImageView;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/AppCompatImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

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
