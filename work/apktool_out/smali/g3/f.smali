.class public final Lg3/f;
.super Lg3/a;
.source "SourceFile"


# direct methods
.method public static L(Landroid/content/Context;Landroid/view/View;)Ljava/lang/String;
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/anagh/openliquid/internal/i1;

    .line 8
    .line 9
    instance-of v2, p1, Lcom/anagh/openliquid/internal/W2;

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    iget-object p1, p1, Lcom/anagh/openliquid/internal/i1;->y:Ljava/lang/CharSequence;

    .line 14
    .line 15
    new-array v1, v1, [Ljava/lang/Object;

    .line 16
    .line 17
    aput-object p1, v1, v0

    .line 18
    .line 19
    const p1, 0x7f12008b

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_0
    instance-of v2, p1, Lcom/anagh/openliquid/internal/P0;

    .line 28
    .line 29
    if-eqz v2, :cond_5

    .line 30
    .line 31
    iget-object v2, p1, Lcom/anagh/openliquid/internal/i1;->y:Ljava/lang/CharSequence;

    .line 32
    .line 33
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_4

    .line 38
    .line 39
    move-object v2, p1

    .line 40
    check-cast v2, Lcom/anagh/openliquid/internal/P0;

    .line 41
    .line 42
    iget-object v2, v2, Lcom/anagh/openliquid/internal/P0;->B:Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    const/4 v4, 0x0

    .line 49
    const/4 v5, 0x0

    .line 50
    :cond_1
    :goto_0
    if-ge v5, v3, :cond_3

    .line 51
    .line 52
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    add-int/2addr v5, v1

    .line 57
    check-cast v6, Lcom/anagh/openliquid/internal/W2;

    .line 58
    .line 59
    if-eqz v4, :cond_2

    .line 60
    .line 61
    iget v7, v4, Lcom/anagh/openliquid/internal/i1;->u:I

    .line 62
    .line 63
    iget v8, v6, Lcom/anagh/openliquid/internal/i1;->u:I

    .line 64
    .line 65
    if-le v7, v8, :cond_1

    .line 66
    .line 67
    :cond_2
    move-object v4, v6

    .line 68
    goto :goto_0

    .line 69
    :cond_3
    if-eqz v4, :cond_4

    .line 70
    .line 71
    iget-object p1, v4, Lcom/anagh/openliquid/internal/i1;->y:Ljava/lang/CharSequence;

    .line 72
    .line 73
    new-array v1, v1, [Ljava/lang/Object;

    .line 74
    .line 75
    aput-object p1, v1, v0

    .line 76
    .line 77
    const p1, 0x7f120035

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, p1, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    return-object p0

    .line 85
    :cond_4
    iget-object p1, p1, Lcom/anagh/openliquid/internal/i1;->y:Ljava/lang/CharSequence;

    .line 86
    .line 87
    new-array v1, v1, [Ljava/lang/Object;

    .line 88
    .line 89
    aput-object p1, v1, v0

    .line 90
    .line 91
    const p1, 0x7f120034

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0, p1, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    return-object p0

    .line 99
    :cond_5
    const-string p0, ""

    .line 100
    .line 101
    return-object p0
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


# virtual methods
.method public final H(I)Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lg3/a;->A:Lcom/anagh/openliquid/internal/CellLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getCountX()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    rem-int v1, p1, v1

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getCountX()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    div-int/2addr p1, v2

    .line 14
    iget-object v2, p0, Lg3/a;->C:Lg3/d;

    .line 15
    .line 16
    iget-object v2, v2, Lg3/d;->m:LG/d;

    .line 17
    .line 18
    iget-object v0, v0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 19
    .line 20
    invoke-virtual {v0, v1, p1}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget-object v0, p0, Lg3/a;->B:Landroid/content/Context;

    .line 25
    .line 26
    if-eqz p1, :cond_4

    .line 27
    .line 28
    iget-object v1, v2, LG/d;->d:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v1, Landroid/view/View;

    .line 31
    .line 32
    if-ne p1, v1, :cond_0

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lcom/anagh/openliquid/internal/i1;

    .line 40
    .line 41
    instance-of v1, p1, Lcom/anagh/openliquid/internal/c;

    .line 42
    .line 43
    if-nez v1, :cond_3

    .line 44
    .line 45
    instance-of v1, p1, Lcom/anagh/openliquid/internal/W2;

    .line 46
    .line 47
    if-eqz v1, :cond_1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    instance-of p1, p1, Lcom/anagh/openliquid/internal/P0;

    .line 51
    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    const p1, 0x7f120037

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    return-object p1

    .line 62
    :cond_2
    const-string p1, ""

    .line 63
    .line 64
    return-object p1

    .line 65
    :cond_3
    :goto_0
    const p1, 0x7f1200c0

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    return-object p1

    .line 73
    :cond_4
    :goto_1
    const p1, 0x7f1200f6

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    return-object p1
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
.end method

.method public final J(I)Ljava/lang/String;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, Lg3/a;->A:Lcom/anagh/openliquid/internal/CellLayout;

    .line 4
    .line 5
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/CellLayout;->getCountX()I

    .line 6
    .line 7
    .line 8
    move-result v3

    .line 9
    rem-int v3, p1, v3

    .line 10
    .line 11
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/CellLayout;->getCountX()I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    div-int v4, p1, v4

    .line 16
    .line 17
    iget-object v5, p0, Lg3/a;->C:Lg3/d;

    .line 18
    .line 19
    iget-object v5, v5, Lg3/d;->m:LG/d;

    .line 20
    .line 21
    iget-object v6, v2, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 22
    .line 23
    invoke-virtual {v6, v3, v4}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v6

    .line 27
    iget-object v7, p0, Lg3/a;->B:Landroid/content/Context;

    .line 28
    .line 29
    if-eqz v6, :cond_1

    .line 30
    .line 31
    iget-object v5, v5, LG/d;->d:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v5, Landroid/view/View;

    .line 34
    .line 35
    if-ne v6, v5, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-static {v7, v6}, Lg3/f;->L(Landroid/content/Context;Landroid/view/View;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1

    .line 43
    :cond_1
    :goto_0
    iget-boolean v2, v2, Lcom/anagh/openliquid/internal/CellLayout;->N:Z

    .line 44
    .line 45
    if-eqz v2, :cond_2

    .line 46
    .line 47
    add-int/2addr p1, v1

    .line 48
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    new-array v1, v1, [Ljava/lang/Object;

    .line 53
    .line 54
    aput-object p1, v1, v0

    .line 55
    .line 56
    const p1, 0x7f120133

    .line 57
    .line 58
    .line 59
    invoke-virtual {v7, p1, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    return-object p1

    .line 64
    :cond_2
    add-int/2addr v4, v1

    .line 65
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    add-int/2addr v3, v1

    .line 70
    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    const/4 v3, 0x2

    .line 75
    new-array v3, v3, [Ljava/lang/Object;

    .line 76
    .line 77
    aput-object p1, v3, v0

    .line 78
    .line 79
    aput-object v2, v3, v1

    .line 80
    .line 81
    const p1, 0x7f120132

    .line 82
    .line 83
    .line 84
    invoke-virtual {v7, p1, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    return-object p1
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

.method public final K(I)I
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lg3/a;->A:Lcom/anagh/openliquid/internal/CellLayout;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/CellLayout;->getCountX()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/CellLayout;->getCountY()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    rem-int v4, p1, v2

    .line 14
    .line 15
    div-int v5, p1, v2

    .line 16
    .line 17
    iget-object v6, v0, Lg3/a;->C:Lg3/d;

    .line 18
    .line 19
    iget-object v6, v6, Lg3/d;->m:LG/d;

    .line 20
    .line 21
    iget v7, v6, LG/d;->b:I

    .line 22
    .line 23
    const/4 v8, 0x3

    .line 24
    if-ne v7, v8, :cond_0

    .line 25
    .line 26
    iget-boolean v9, v1, Lcom/anagh/openliquid/internal/CellLayout;->N:Z

    .line 27
    .line 28
    if-eqz v9, :cond_0

    .line 29
    .line 30
    goto/16 :goto_7

    .line 31
    .line 32
    :cond_0
    if-ne v7, v8, :cond_a

    .line 33
    .line 34
    iget-object v6, v6, LG/d;->c:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v6, Lcom/anagh/openliquid/internal/i1;

    .line 37
    .line 38
    iget v7, v6, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 39
    .line 40
    iget v6, v6, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 41
    .line 42
    const/4 v9, 0x0

    .line 43
    :goto_0
    if-ge v9, v7, :cond_c

    .line 44
    .line 45
    const/4 v10, 0x0

    .line 46
    :goto_1
    if-ge v10, v6, :cond_9

    .line 47
    .line 48
    sub-int v11, v4, v9

    .line 49
    .line 50
    sub-int v12, v5, v10

    .line 51
    .line 52
    if-ltz v11, :cond_8

    .line 53
    .line 54
    if-gez v12, :cond_1

    .line 55
    .line 56
    goto :goto_6

    .line 57
    :cond_1
    const/4 v13, 0x1

    .line 58
    move v14, v11

    .line 59
    :goto_2
    add-int v15, v11, v7

    .line 60
    .line 61
    if-ge v14, v15, :cond_7

    .line 62
    .line 63
    if-nez v13, :cond_2

    .line 64
    .line 65
    goto :goto_5

    .line 66
    :cond_2
    move v15, v12

    .line 67
    :goto_3
    add-int v8, v12, v6

    .line 68
    .line 69
    if-ge v15, v8, :cond_6

    .line 70
    .line 71
    if-ge v14, v2, :cond_5

    .line 72
    .line 73
    if-ge v15, v3, :cond_5

    .line 74
    .line 75
    iget v8, v1, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 76
    .line 77
    if-ge v14, v8, :cond_4

    .line 78
    .line 79
    iget v8, v1, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 80
    .line 81
    if-ge v15, v8, :cond_4

    .line 82
    .line 83
    iget-object v8, v1, Lcom/anagh/openliquid/internal/CellLayout;->w:[[Z

    .line 84
    .line 85
    aget-object v8, v8, v14

    .line 86
    .line 87
    aget-boolean v8, v8, v15

    .line 88
    .line 89
    if-eqz v8, :cond_3

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_3
    add-int/lit8 v15, v15, 0x1

    .line 93
    .line 94
    goto :goto_3

    .line 95
    :cond_4
    new-instance v1, Ljava/lang/RuntimeException;

    .line 96
    .line 97
    const-string v2, "Position exceeds the bound of this CellLayout"

    .line 98
    .line 99
    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    throw v1

    .line 103
    :cond_5
    :goto_4
    const/4 v13, 0x0

    .line 104
    :cond_6
    add-int/lit8 v14, v14, 0x1

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_7
    :goto_5
    if-eqz v13, :cond_8

    .line 108
    .line 109
    mul-int v2, v2, v12

    .line 110
    .line 111
    add-int/2addr v2, v11

    .line 112
    return v2

    .line 113
    :cond_8
    :goto_6
    add-int/lit8 v10, v10, 0x1

    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_9
    add-int/lit8 v9, v9, 0x1

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_a
    iget-object v1, v1, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 120
    .line 121
    invoke-virtual {v1, v4, v5}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    if-eqz v1, :cond_d

    .line 126
    .line 127
    iget-object v2, v6, LG/d;->d:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast v2, Landroid/view/View;

    .line 130
    .line 131
    if-ne v1, v2, :cond_b

    .line 132
    .line 133
    goto :goto_8

    .line 134
    :cond_b
    iget v2, v6, LG/d;->b:I

    .line 135
    .line 136
    const/4 v3, 0x2

    .line 137
    if-eq v2, v3, :cond_c

    .line 138
    .line 139
    invoke-virtual {v1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    check-cast v1, Lcom/anagh/openliquid/internal/i1;

    .line 144
    .line 145
    instance-of v2, v1, Lcom/anagh/openliquid/internal/c;

    .line 146
    .line 147
    if-nez v2, :cond_d

    .line 148
    .line 149
    instance-of v2, v1, Lcom/anagh/openliquid/internal/P0;

    .line 150
    .line 151
    if-nez v2, :cond_d

    .line 152
    .line 153
    instance-of v1, v1, Lcom/anagh/openliquid/internal/W2;

    .line 154
    .line 155
    if-eqz v1, :cond_c

    .line 156
    .line 157
    goto :goto_8

    .line 158
    :cond_c
    :goto_7
    const/4 v1, -0x1

    .line 159
    return v1

    .line 160
    :cond_d
    :goto_8
    return p1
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
