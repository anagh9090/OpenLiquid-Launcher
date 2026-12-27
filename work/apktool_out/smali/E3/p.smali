.class public final LE3/p;
.super Lr0/D;
.source "SourceFile"


# instance fields
.field public n:Lcom/anagh/openliquid/activity/LabelChangeActivity;

.field public o:Ljava/util/ArrayList;

.field public p:Z

.field public q:Z

.field public r:Z

.field public s:I

.field public t:I

.field public u:I


# virtual methods
.method public final c()I
    .locals 1

    .line 1
    iget-object v0, p0, LE3/p;->o:Ljava/util/ArrayList;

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
    check-cast p1, LE3/o;

    .line 2
    .line 3
    iget-object v0, p1, Lr0/e0;->k:Landroid/view/View;

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-boolean v2, p0, LE3/p;->q:Z

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    iget-boolean v2, p0, LE3/p;->r:Z

    .line 14
    .line 15
    iget-boolean v3, p0, LE3/p;->p:Z

    .line 16
    .line 17
    if-ne v2, v3, :cond_0

    .line 18
    .line 19
    goto :goto_3

    .line 20
    :cond_0
    iget-boolean v2, p0, LE3/p;->p:Z

    .line 21
    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    const v3, 0x7f080177

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const v3, 0x7f080176

    .line 29
    .line 30
    .line 31
    :goto_0
    iput v3, p0, LE3/p;->s:I

    .line 32
    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    const v2, 0x7f060331

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    const v2, 0x7f060332

    .line 40
    .line 41
    .line 42
    :goto_1
    invoke-static {v1, v2}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    iput v2, p0, LE3/p;->t:I

    .line 47
    .line 48
    iget-boolean v2, p0, LE3/p;->p:Z

    .line 49
    .line 50
    if-eqz v2, :cond_3

    .line 51
    .line 52
    const v2, 0x7f06032d

    .line 53
    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_3
    const v2, 0x7f06032e

    .line 57
    .line 58
    .line 59
    :goto_2
    invoke-static {v1, v2}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    iput v1, p0, LE3/p;->u:I

    .line 64
    .line 65
    iget-boolean v1, p0, LE3/p;->p:Z

    .line 66
    .line 67
    iput-boolean v1, p0, LE3/p;->r:Z

    .line 68
    .line 69
    const/4 v1, 0x1

    .line 70
    iput-boolean v1, p0, LE3/p;->q:Z

    .line 71
    .line 72
    :goto_3
    iget-boolean v1, p0, LE3/p;->p:Z

    .line 73
    .line 74
    iget-object v2, p1, LE3/o;->H:Ljava/lang/Boolean;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    .line 76
    iget-object v3, p1, LE3/o;->E:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 77
    .line 78
    if-eqz v2, :cond_4

    .line 79
    .line 80
    :try_start_1
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    if-ne v2, v1, :cond_4

    .line 85
    .line 86
    goto :goto_4

    .line 87
    :cond_4
    iget-object v2, p1, LE3/o;->I:LE3/p;

    .line 88
    .line 89
    iget v4, v2, LE3/p;->s:I

    .line 90
    .line 91
    invoke-virtual {v0, v4}, Landroid/view/View;->setBackgroundResource(I)V

    .line 92
    .line 93
    .line 94
    iget v0, v2, LE3/p;->t:I

    .line 95
    .line 96
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 97
    .line 98
    .line 99
    iget-object v0, p1, LE3/o;->G:Landroid/view/View;

    .line 100
    .line 101
    if-eqz v0, :cond_5

    .line 102
    .line 103
    iget v2, v2, LE3/p;->u:I

    .line 104
    .line 105
    invoke-virtual {v0, v2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 106
    .line 107
    .line 108
    :cond_5
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    iput-object v0, p1, LE3/o;->H:Ljava/lang/Boolean;

    .line 113
    .line 114
    :goto_4
    iget-object v0, p0, LE3/p;->o:Ljava/util/ArrayList;

    .line 115
    .line 116
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    check-cast p2, LJ3/a;

    .line 121
    .line 122
    iget-object v0, p2, LJ3/a;->c:Ljava/lang/String;

    .line 123
    .line 124
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 125
    .line 126
    .line 127
    iget-object p1, p1, LE3/o;->F:Landroidx/appcompat/widget/AppCompatImageView;

    .line 128
    .line 129
    iget-object p2, p2, LJ3/a;->b:Landroid/graphics/Bitmap;

    .line 130
    .line 131
    invoke-virtual {p1, p2}, Landroidx/appcompat/widget/AppCompatImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 132
    .line 133
    .line 134
    return-void

    .line 135
    :catchall_0
    move-exception p1

    .line 136
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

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

.method public final l(Landroid/view/ViewGroup;I)Lr0/e0;
    .locals 1

    .line 1
    const p2, 0x7f0d0083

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
    new-instance p2, LE3/o;

    .line 10
    .line 11
    invoke-direct {p2, p0, p1}, LE3/o;-><init>(LE3/p;Landroid/view/View;)V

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
