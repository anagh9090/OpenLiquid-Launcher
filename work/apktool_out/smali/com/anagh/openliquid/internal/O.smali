.class public final Lcom/anagh/openliquid/internal/O;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/ArrayList;

.field public final b:Lcom/anagh/openliquid/internal/K;

.field public final c:Landroid/graphics/Rect;

.field public final d:[I

.field public final e:[I

.field public final f:[I

.field public final g:[I

.field public h:Z

.field public i:Z

.field public j:Z

.field public k:Z

.field public l:Z

.field public final m:Lcom/anagh/openliquid/internal/N;

.field public final synthetic n:Lcom/anagh/openliquid/internal/CellLayout;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/CellLayout;Ljava/util/ArrayList;Lcom/anagh/openliquid/internal/K;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/anagh/openliquid/internal/O;->n:Lcom/anagh/openliquid/internal/CellLayout;

    .line 5
    .line 6
    new-instance v0, Landroid/graphics/Rect;

    .line 7
    .line 8
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/anagh/openliquid/internal/O;->c:Landroid/graphics/Rect;

    .line 12
    .line 13
    iget v0, p1, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 14
    .line 15
    new-array v1, v0, [I

    .line 16
    .line 17
    iput-object v1, p0, Lcom/anagh/openliquid/internal/O;->d:[I

    .line 18
    .line 19
    new-array v0, v0, [I

    .line 20
    .line 21
    iput-object v0, p0, Lcom/anagh/openliquid/internal/O;->e:[I

    .line 22
    .line 23
    iget p1, p1, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 24
    .line 25
    new-array v0, p1, [I

    .line 26
    .line 27
    iput-object v0, p0, Lcom/anagh/openliquid/internal/O;->f:[I

    .line 28
    .line 29
    new-array p1, p1, [I

    .line 30
    .line 31
    iput-object p1, p0, Lcom/anagh/openliquid/internal/O;->g:[I

    .line 32
    .line 33
    new-instance p1, Lcom/anagh/openliquid/internal/N;

    .line 34
    .line 35
    invoke-direct {p1, p0}, Lcom/anagh/openliquid/internal/N;-><init>(Lcom/anagh/openliquid/internal/O;)V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, Lcom/anagh/openliquid/internal/O;->m:Lcom/anagh/openliquid/internal/N;

    .line 39
    .line 40
    invoke-virtual {p2}, Ljava/util/ArrayList;->clone()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Ljava/util/ArrayList;

    .line 45
    .line 46
    iput-object p1, p0, Lcom/anagh/openliquid/internal/O;->a:Ljava/util/ArrayList;

    .line 47
    .line 48
    iput-object p3, p0, Lcom/anagh/openliquid/internal/O;->b:Lcom/anagh/openliquid/internal/K;

    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O;->c()V

    .line 51
    .line 52
    .line 53
    return-void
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
.method public final a([II)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/O;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_b

    .line 9
    .line 10
    iget-object v3, p0, Lcom/anagh/openliquid/internal/O;->b:Lcom/anagh/openliquid/internal/K;

    .line 11
    .line 12
    iget-object v3, v3, Lcom/anagh/openliquid/internal/K;->a:Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    invoke-virtual {v3, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    check-cast v3, Lcom/anagh/openliquid/internal/I;

    .line 23
    .line 24
    if-eqz p2, :cond_7

    .line 25
    .line 26
    const/4 v4, 0x1

    .line 27
    if-eq p2, v4, :cond_4

    .line 28
    .line 29
    const/4 v4, 0x2

    .line 30
    if-eq p2, v4, :cond_2

    .line 31
    .line 32
    const/4 v4, 0x3

    .line 33
    if-eq p2, v4, :cond_0

    .line 34
    .line 35
    goto :goto_5

    .line 36
    :cond_0
    iget v4, v3, Lcom/anagh/openliquid/internal/I;->b:I

    .line 37
    .line 38
    iget v5, v3, Lcom/anagh/openliquid/internal/I;->d:I

    .line 39
    .line 40
    add-int/2addr v4, v5

    .line 41
    iget v5, v3, Lcom/anagh/openliquid/internal/I;->a:I

    .line 42
    .line 43
    :goto_1
    iget v6, v3, Lcom/anagh/openliquid/internal/I;->a:I

    .line 44
    .line 45
    iget v7, v3, Lcom/anagh/openliquid/internal/I;->c:I

    .line 46
    .line 47
    add-int/2addr v6, v7

    .line 48
    if-ge v5, v6, :cond_a

    .line 49
    .line 50
    aget v6, p1, v5

    .line 51
    .line 52
    if-le v4, v6, :cond_1

    .line 53
    .line 54
    aput v4, p1, v5

    .line 55
    .line 56
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_2
    iget v4, v3, Lcom/anagh/openliquid/internal/I;->a:I

    .line 60
    .line 61
    iget v5, v3, Lcom/anagh/openliquid/internal/I;->c:I

    .line 62
    .line 63
    add-int/2addr v4, v5

    .line 64
    iget v5, v3, Lcom/anagh/openliquid/internal/I;->b:I

    .line 65
    .line 66
    :goto_2
    iget v6, v3, Lcom/anagh/openliquid/internal/I;->b:I

    .line 67
    .line 68
    iget v7, v3, Lcom/anagh/openliquid/internal/I;->d:I

    .line 69
    .line 70
    add-int/2addr v6, v7

    .line 71
    if-ge v5, v6, :cond_a

    .line 72
    .line 73
    aget v6, p1, v5

    .line 74
    .line 75
    if-le v4, v6, :cond_3

    .line 76
    .line 77
    aput v4, p1, v5

    .line 78
    .line 79
    :cond_3
    add-int/lit8 v5, v5, 0x1

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_4
    iget v4, v3, Lcom/anagh/openliquid/internal/I;->b:I

    .line 83
    .line 84
    iget v5, v3, Lcom/anagh/openliquid/internal/I;->a:I

    .line 85
    .line 86
    :goto_3
    iget v6, v3, Lcom/anagh/openliquid/internal/I;->a:I

    .line 87
    .line 88
    iget v7, v3, Lcom/anagh/openliquid/internal/I;->c:I

    .line 89
    .line 90
    add-int/2addr v6, v7

    .line 91
    if-ge v5, v6, :cond_a

    .line 92
    .line 93
    aget v6, p1, v5

    .line 94
    .line 95
    if-lt v4, v6, :cond_5

    .line 96
    .line 97
    if-gez v6, :cond_6

    .line 98
    .line 99
    :cond_5
    aput v4, p1, v5

    .line 100
    .line 101
    :cond_6
    add-int/lit8 v5, v5, 0x1

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_7
    iget v4, v3, Lcom/anagh/openliquid/internal/I;->a:I

    .line 105
    .line 106
    iget v5, v3, Lcom/anagh/openliquid/internal/I;->b:I

    .line 107
    .line 108
    :goto_4
    iget v6, v3, Lcom/anagh/openliquid/internal/I;->b:I

    .line 109
    .line 110
    iget v7, v3, Lcom/anagh/openliquid/internal/I;->d:I

    .line 111
    .line 112
    add-int/2addr v6, v7

    .line 113
    if-ge v5, v6, :cond_a

    .line 114
    .line 115
    aget v6, p1, v5

    .line 116
    .line 117
    if-lt v4, v6, :cond_8

    .line 118
    .line 119
    if-gez v6, :cond_9

    .line 120
    .line 121
    :cond_8
    aput v4, p1, v5

    .line 122
    .line 123
    :cond_9
    add-int/lit8 v5, v5, 0x1

    .line 124
    .line 125
    goto :goto_4

    .line 126
    :cond_a
    :goto_5
    add-int/lit8 v2, v2, 0x1

    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_b
    return-void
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

.method public final b()Landroid/graphics/Rect;
    .locals 10

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/O;->l:Z

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/O;->c:Landroid/graphics/Rect;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/O;->a:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x1

    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    :goto_0
    if-ge v5, v2, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v6

    .line 22
    add-int/lit8 v5, v5, 0x1

    .line 23
    .line 24
    check-cast v6, Landroid/view/View;

    .line 25
    .line 26
    iget-object v7, p0, Lcom/anagh/openliquid/internal/O;->b:Lcom/anagh/openliquid/internal/K;

    .line 27
    .line 28
    iget-object v7, v7, Lcom/anagh/openliquid/internal/K;->a:Ljava/util/HashMap;

    .line 29
    .line 30
    invoke-virtual {v7, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v6

    .line 34
    check-cast v6, Lcom/anagh/openliquid/internal/I;

    .line 35
    .line 36
    if-eqz v3, :cond_0

    .line 37
    .line 38
    iget v3, v6, Lcom/anagh/openliquid/internal/I;->a:I

    .line 39
    .line 40
    iget v7, v6, Lcom/anagh/openliquid/internal/I;->b:I

    .line 41
    .line 42
    iget v8, v6, Lcom/anagh/openliquid/internal/I;->c:I

    .line 43
    .line 44
    add-int/2addr v8, v3

    .line 45
    iget v6, v6, Lcom/anagh/openliquid/internal/I;->d:I

    .line 46
    .line 47
    add-int/2addr v6, v7

    .line 48
    invoke-virtual {v1, v3, v7, v8, v6}, Landroid/graphics/Rect;->set(IIII)V

    .line 49
    .line 50
    .line 51
    const/4 v3, 0x0

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    iget v7, v6, Lcom/anagh/openliquid/internal/I;->a:I

    .line 54
    .line 55
    iget v8, v6, Lcom/anagh/openliquid/internal/I;->b:I

    .line 56
    .line 57
    iget v9, v6, Lcom/anagh/openliquid/internal/I;->c:I

    .line 58
    .line 59
    add-int/2addr v9, v7

    .line 60
    iget v6, v6, Lcom/anagh/openliquid/internal/I;->d:I

    .line 61
    .line 62
    add-int/2addr v6, v8

    .line 63
    invoke-virtual {v1, v7, v8, v9, v6}, Landroid/graphics/Rect;->union(IIII)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    return-object v1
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

.method public final c()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/anagh/openliquid/internal/O;->n:Lcom/anagh/openliquid/internal/CellLayout;

    .line 4
    .line 5
    iget v3, v2, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 6
    .line 7
    const/4 v4, -0x1

    .line 8
    if-ge v1, v3, :cond_0

    .line 9
    .line 10
    iget-object v2, p0, Lcom/anagh/openliquid/internal/O;->f:[I

    .line 11
    .line 12
    aput v4, v2, v1

    .line 13
    .line 14
    iget-object v2, p0, Lcom/anagh/openliquid/internal/O;->g:[I

    .line 15
    .line 16
    aput v4, v2, v1

    .line 17
    .line 18
    add-int/lit8 v1, v1, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    :goto_1
    iget v1, v2, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 22
    .line 23
    if-ge v0, v1, :cond_1

    .line 24
    .line 25
    iget-object v1, p0, Lcom/anagh/openliquid/internal/O;->d:[I

    .line 26
    .line 27
    aput v4, v1, v0

    .line 28
    .line 29
    iget-object v1, p0, Lcom/anagh/openliquid/internal/O;->e:[I

    .line 30
    .line 31
    aput v4, v1, v0

    .line 32
    .line 33
    add-int/lit8 v0, v0, 0x1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/4 v0, 0x1

    .line 37
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/O;->h:Z

    .line 38
    .line 39
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/O;->i:Z

    .line 40
    .line 41
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/O;->k:Z

    .line 42
    .line 43
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/O;->j:Z

    .line 44
    .line 45
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/O;->l:Z

    .line 46
    .line 47
    return-void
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
