.class public final Lcom/google/android/gms/internal/ads/i3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/F;


# instance fields
.field public final a:Ljava/util/List;

.field public final b:Lcom/google/android/gms/internal/ads/fo;

.field public final c:Landroid/util/SparseIntArray;

.field public final d:Lcom/google/android/gms/internal/ads/O4;

.field public final e:Lcom/google/android/gms/internal/ads/q;

.field public final f:Landroid/util/SparseArray;

.field public final g:Landroid/util/SparseBooleanArray;

.field public final h:Landroid/util/SparseBooleanArray;

.field public final i:Lcom/google/android/gms/internal/ads/c3;

.field public j:Lcom/google/android/gms/internal/ads/r0;

.field public k:Lcom/google/android/gms/internal/ads/H;

.field public l:Z

.field public m:Z

.field public n:Z

.field public o:I


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/ads/q;Lcom/google/android/gms/internal/ads/op;Lcom/google/android/gms/internal/ads/O4;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/google/android/gms/internal/ads/i3;->d:Lcom/google/android/gms/internal/ads/O4;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/i3;->e:Lcom/google/android/gms/internal/ads/q;

    .line 7
    .line 8
    invoke-static {p2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/i3;->a:Ljava/util/List;

    .line 13
    .line 14
    new-instance p1, Lcom/google/android/gms/internal/ads/fo;

    .line 15
    .line 16
    const/16 p2, 0x24b8

    .line 17
    .line 18
    new-array p2, p2, [B

    .line 19
    .line 20
    const/4 p3, 0x0

    .line 21
    invoke-direct {p1, p3, p2}, Lcom/google/android/gms/internal/ads/fo;-><init>(I[B)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/i3;->b:Lcom/google/android/gms/internal/ads/fo;

    .line 25
    .line 26
    new-instance p1, Landroid/util/SparseBooleanArray;

    .line 27
    .line 28
    invoke-direct {p1}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/i3;->g:Landroid/util/SparseBooleanArray;

    .line 32
    .line 33
    new-instance p2, Landroid/util/SparseBooleanArray;

    .line 34
    .line 35
    invoke-direct {p2}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object p2, p0, Lcom/google/android/gms/internal/ads/i3;->h:Landroid/util/SparseBooleanArray;

    .line 39
    .line 40
    new-instance p2, Landroid/util/SparseArray;

    .line 41
    .line 42
    invoke-direct {p2}, Landroid/util/SparseArray;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object p2, p0, Lcom/google/android/gms/internal/ads/i3;->f:Landroid/util/SparseArray;

    .line 46
    .line 47
    new-instance v0, Landroid/util/SparseIntArray;

    .line 48
    .line 49
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/i3;->c:Landroid/util/SparseIntArray;

    .line 53
    .line 54
    new-instance v0, Lcom/google/android/gms/internal/ads/c3;

    .line 55
    .line 56
    const/4 v1, 0x1

    .line 57
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/ads/c3;-><init>(I)V

    .line 58
    .line 59
    .line 60
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/i3;->i:Lcom/google/android/gms/internal/ads/c3;

    .line 61
    .line 62
    sget-object v0, Lcom/google/android/gms/internal/ads/H;->g:Lcom/google/android/gms/internal/ads/q;

    .line 63
    .line 64
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/i3;->k:Lcom/google/android/gms/internal/ads/H;

    .line 65
    .line 66
    const/4 v0, -0x1

    .line 67
    iput v0, p0, Lcom/google/android/gms/internal/ads/i3;->o:I

    .line 68
    .line 69
    invoke-virtual {p1}, Landroid/util/SparseBooleanArray;->clear()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p2}, Landroid/util/SparseArray;->clear()V

    .line 73
    .line 74
    .line 75
    new-instance p1, Landroid/util/SparseArray;

    .line 76
    .line 77
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 81
    .line 82
    .line 83
    move-result p2

    .line 84
    const/4 v0, 0x0

    .line 85
    :goto_0
    if-ge v0, p2, :cond_0

    .line 86
    .line 87
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/i3;->f:Landroid/util/SparseArray;

    .line 88
    .line 89
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->keyAt(I)I

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    check-cast v3, Lcom/google/android/gms/internal/ads/l3;

    .line 98
    .line 99
    invoke-virtual {v1, v2, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    add-int/lit8 v0, v0, 0x1

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_0
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/i3;->f:Landroid/util/SparseArray;

    .line 106
    .line 107
    new-instance p2, Lcom/google/android/gms/internal/ads/g3;

    .line 108
    .line 109
    new-instance v0, Lcom/google/android/gms/internal/ads/Ob;

    .line 110
    .line 111
    invoke-direct {v0, p0}, Lcom/google/android/gms/internal/ads/Ob;-><init>(Lcom/google/android/gms/internal/ads/i3;)V

    .line 112
    .line 113
    .line 114
    invoke-direct {p2, v0}, Lcom/google/android/gms/internal/ads/g3;-><init>(Lcom/google/android/gms/internal/ads/f3;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1, p3, p2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    return-void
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
.method public final c()V
    .locals 0

    .line 1
    return-void
.end method

.method public final e(JJ)V
    .locals 10

    .line 1
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/i3;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    const/4 v0, 0x0

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    const-wide/16 v2, 0x0

    .line 10
    .line 11
    if-ge v1, p2, :cond_2

    .line 12
    .line 13
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    check-cast v4, Lcom/google/android/gms/internal/ads/op;

    .line 18
    .line 19
    invoke-virtual {v4}, Lcom/google/android/gms/internal/ads/op;->e()J

    .line 20
    .line 21
    .line 22
    move-result-wide v5

    .line 23
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    cmp-long v9, v5, v7

    .line 29
    .line 30
    if-eqz v9, :cond_0

    .line 31
    .line 32
    invoke-virtual {v4}, Lcom/google/android/gms/internal/ads/op;->d()J

    .line 33
    .line 34
    .line 35
    move-result-wide v5

    .line 36
    cmp-long v9, v5, v7

    .line 37
    .line 38
    if-eqz v9, :cond_1

    .line 39
    .line 40
    cmp-long v7, v5, v2

    .line 41
    .line 42
    if-eqz v7, :cond_1

    .line 43
    .line 44
    cmp-long v2, v5, p3

    .line 45
    .line 46
    if-eqz v2, :cond_1

    .line 47
    .line 48
    :cond_0
    invoke-virtual {v4, p3, p4}, Lcom/google/android/gms/internal/ads/op;->f(J)V

    .line 49
    .line 50
    .line 51
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    cmp-long p1, p3, v2

    .line 55
    .line 56
    if-eqz p1, :cond_3

    .line 57
    .line 58
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/i3;->j:Lcom/google/android/gms/internal/ads/r0;

    .line 59
    .line 60
    if-eqz p1, :cond_3

    .line 61
    .line 62
    invoke-virtual {p1, p3, p4}, Lcom/google/android/gms/internal/ads/r0;->b(J)V

    .line 63
    .line 64
    .line 65
    :cond_3
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/i3;->b:Lcom/google/android/gms/internal/ads/fo;

    .line 66
    .line 67
    invoke-virtual {p1, v0}, Lcom/google/android/gms/internal/ads/fo;->f(I)V

    .line 68
    .line 69
    .line 70
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/i3;->c:Landroid/util/SparseIntArray;

    .line 71
    .line 72
    invoke-virtual {p1}, Landroid/util/SparseIntArray;->clear()V

    .line 73
    .line 74
    .line 75
    :goto_1
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/i3;->f:Landroid/util/SparseArray;

    .line 76
    .line 77
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    if-ge v0, p2, :cond_4

    .line 82
    .line 83
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    check-cast p1, Lcom/google/android/gms/internal/ads/l3;

    .line 88
    .line 89
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/l3;->f()V

    .line 90
    .line 91
    .line 92
    add-int/lit8 v0, v0, 0x1

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_4
    return-void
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

.method public final synthetic f()Lcom/google/android/gms/internal/ads/F;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final h(Lcom/google/android/gms/internal/ads/G;Lcom/google/android/gms/internal/ads/J;)I
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p1

    .line 6
    .line 7
    check-cast v2, Lcom/google/android/gms/internal/ads/B;

    .line 8
    .line 9
    iget-wide v12, v2, Lcom/google/android/gms/internal/ads/B;->m:J

    .line 10
    .line 11
    iget-boolean v2, v0, Lcom/google/android/gms/internal/ads/i3;->l:Z

    .line 12
    .line 13
    const/16 v3, 0x47

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    const/4 v5, 0x1

    .line 17
    const-wide/16 v17, -0x1

    .line 18
    .line 19
    if-eqz v2, :cond_15

    .line 20
    .line 21
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/i3;->i:Lcom/google/android/gms/internal/ads/c3;

    .line 22
    .line 23
    const-wide/16 v8, 0x0

    .line 24
    .line 25
    cmp-long v10, v12, v17

    .line 26
    .line 27
    if-eqz v10, :cond_0

    .line 28
    .line 29
    iget-boolean v10, v2, Lcom/google/android/gms/internal/ads/c3;->c:Z

    .line 30
    .line 31
    if-eqz v10, :cond_1

    .line 32
    .line 33
    :cond_0
    const/4 v7, 0x0

    .line 34
    const/16 v11, 0x47

    .line 35
    .line 36
    const-wide v15, -0x7fffffffffffffffL    # -4.9E-324

    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    goto/16 :goto_7

    .line 42
    .line 43
    :cond_1
    iget v10, v0, Lcom/google/android/gms/internal/ads/i3;->o:I

    .line 44
    .line 45
    if-gtz v10, :cond_2

    .line 46
    .line 47
    move-object/from16 v1, p1

    .line 48
    .line 49
    check-cast v1, Lcom/google/android/gms/internal/ads/B;

    .line 50
    .line 51
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/ads/c3;->b(Lcom/google/android/gms/internal/ads/B;)V

    .line 52
    .line 53
    .line 54
    return v4

    .line 55
    :cond_2
    iget-boolean v11, v2, Lcom/google/android/gms/internal/ads/c3;->e:Z

    .line 56
    .line 57
    const-wide/32 v12, 0x1b8a0

    .line 58
    .line 59
    .line 60
    iget-object v14, v2, Lcom/google/android/gms/internal/ads/c3;->b:Lcom/google/android/gms/internal/ads/fo;

    .line 61
    .line 62
    if-nez v11, :cond_9

    .line 63
    .line 64
    move-object/from16 v8, p1

    .line 65
    .line 66
    check-cast v8, Lcom/google/android/gms/internal/ads/B;

    .line 67
    .line 68
    const-wide v15, -0x7fffffffffffffffL    # -4.9E-324

    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    iget-wide v6, v8, Lcom/google/android/gms/internal/ads/B;->m:J

    .line 74
    .line 75
    invoke-static {v12, v13, v6, v7}, Ljava/lang/Math;->min(JJ)J

    .line 76
    .line 77
    .line 78
    move-result-wide v11

    .line 79
    long-to-int v9, v11

    .line 80
    int-to-long v11, v9

    .line 81
    sub-long/2addr v6, v11

    .line 82
    iget-wide v11, v8, Lcom/google/android/gms/internal/ads/B;->n:J

    .line 83
    .line 84
    cmp-long v13, v11, v6

    .line 85
    .line 86
    if-eqz v13, :cond_3

    .line 87
    .line 88
    iput-wide v6, v1, Lcom/google/android/gms/internal/ads/J;->k:J

    .line 89
    .line 90
    return v5

    .line 91
    :cond_3
    invoke-virtual {v14, v9}, Lcom/google/android/gms/internal/ads/fo;->f(I)V

    .line 92
    .line 93
    .line 94
    iput v4, v8, Lcom/google/android/gms/internal/ads/B;->p:I

    .line 95
    .line 96
    iget-object v1, v14, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 97
    .line 98
    move-object/from16 v6, p1

    .line 99
    .line 100
    check-cast v6, Lcom/google/android/gms/internal/ads/B;

    .line 101
    .line 102
    invoke-virtual {v6, v1, v4, v9, v4}, Lcom/google/android/gms/internal/ads/B;->D([BIIZ)Z

    .line 103
    .line 104
    .line 105
    iget v1, v14, Lcom/google/android/gms/internal/ads/fo;->b:I

    .line 106
    .line 107
    iget v6, v14, Lcom/google/android/gms/internal/ads/fo;->c:I

    .line 108
    .line 109
    add-int/lit16 v7, v6, -0xbc

    .line 110
    .line 111
    :goto_0
    if-lt v7, v1, :cond_8

    .line 112
    .line 113
    iget-object v8, v14, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 114
    .line 115
    const/4 v9, -0x4

    .line 116
    const/4 v11, 0x0

    .line 117
    :goto_1
    const/4 v12, 0x4

    .line 118
    if-gt v9, v12, :cond_7

    .line 119
    .line 120
    mul-int/lit16 v12, v9, 0xbc

    .line 121
    .line 122
    add-int/2addr v12, v7

    .line 123
    if-lt v12, v1, :cond_4

    .line 124
    .line 125
    if-ge v12, v6, :cond_4

    .line 126
    .line 127
    aget-byte v12, v8, v12

    .line 128
    .line 129
    if-eq v12, v3, :cond_5

    .line 130
    .line 131
    :cond_4
    const/4 v11, 0x0

    .line 132
    goto :goto_2

    .line 133
    :cond_5
    add-int/2addr v11, v5

    .line 134
    const/4 v12, 0x5

    .line 135
    if-ne v11, v12, :cond_6

    .line 136
    .line 137
    invoke-static {v14, v7, v10}, Lcom/google/android/gms/internal/ads/L;->y(Lcom/google/android/gms/internal/ads/fo;II)J

    .line 138
    .line 139
    .line 140
    move-result-wide v8

    .line 141
    cmp-long v11, v8, v15

    .line 142
    .line 143
    if-eqz v11, :cond_7

    .line 144
    .line 145
    move-wide v6, v8

    .line 146
    goto :goto_3

    .line 147
    :cond_6
    :goto_2
    add-int/lit8 v9, v9, 0x1

    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_7
    add-int/lit8 v7, v7, -0x1

    .line 151
    .line 152
    goto :goto_0

    .line 153
    :cond_8
    move-wide v6, v15

    .line 154
    :goto_3
    iput-wide v6, v2, Lcom/google/android/gms/internal/ads/c3;->g:J

    .line 155
    .line 156
    iput-boolean v5, v2, Lcom/google/android/gms/internal/ads/c3;->e:Z

    .line 157
    .line 158
    return v4

    .line 159
    :cond_9
    const-wide v15, -0x7fffffffffffffffL    # -4.9E-324

    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    iget-wide v6, v2, Lcom/google/android/gms/internal/ads/c3;->g:J

    .line 165
    .line 166
    cmp-long v11, v6, v15

    .line 167
    .line 168
    if-nez v11, :cond_a

    .line 169
    .line 170
    move-object/from16 v1, p1

    .line 171
    .line 172
    check-cast v1, Lcom/google/android/gms/internal/ads/B;

    .line 173
    .line 174
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/ads/c3;->b(Lcom/google/android/gms/internal/ads/B;)V

    .line 175
    .line 176
    .line 177
    return v4

    .line 178
    :cond_a
    iget-boolean v6, v2, Lcom/google/android/gms/internal/ads/c3;->d:Z

    .line 179
    .line 180
    if-nez v6, :cond_f

    .line 181
    .line 182
    move-object/from16 v6, p1

    .line 183
    .line 184
    check-cast v6, Lcom/google/android/gms/internal/ads/B;

    .line 185
    .line 186
    iget-wide v3, v6, Lcom/google/android/gms/internal/ads/B;->m:J

    .line 187
    .line 188
    invoke-static {v12, v13, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 189
    .line 190
    .line 191
    move-result-wide v3

    .line 192
    long-to-int v4, v3

    .line 193
    iget-wide v12, v6, Lcom/google/android/gms/internal/ads/B;->n:J

    .line 194
    .line 195
    cmp-long v3, v12, v8

    .line 196
    .line 197
    if-eqz v3, :cond_b

    .line 198
    .line 199
    iput-wide v8, v1, Lcom/google/android/gms/internal/ads/J;->k:J

    .line 200
    .line 201
    return v5

    .line 202
    :cond_b
    invoke-virtual {v14, v4}, Lcom/google/android/gms/internal/ads/fo;->f(I)V

    .line 203
    .line 204
    .line 205
    const/4 v7, 0x0

    .line 206
    iput v7, v6, Lcom/google/android/gms/internal/ads/B;->p:I

    .line 207
    .line 208
    iget-object v1, v14, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 209
    .line 210
    move-object/from16 v3, p1

    .line 211
    .line 212
    check-cast v3, Lcom/google/android/gms/internal/ads/B;

    .line 213
    .line 214
    invoke-virtual {v3, v1, v7, v4, v7}, Lcom/google/android/gms/internal/ads/B;->D([BIIZ)Z

    .line 215
    .line 216
    .line 217
    iget v1, v14, Lcom/google/android/gms/internal/ads/fo;->b:I

    .line 218
    .line 219
    iget v3, v14, Lcom/google/android/gms/internal/ads/fo;->c:I

    .line 220
    .line 221
    :goto_4
    if-ge v1, v3, :cond_e

    .line 222
    .line 223
    iget-object v4, v14, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 224
    .line 225
    aget-byte v4, v4, v1

    .line 226
    .line 227
    const/16 v11, 0x47

    .line 228
    .line 229
    if-eq v4, v11, :cond_c

    .line 230
    .line 231
    goto :goto_5

    .line 232
    :cond_c
    invoke-static {v14, v1, v10}, Lcom/google/android/gms/internal/ads/L;->y(Lcom/google/android/gms/internal/ads/fo;II)J

    .line 233
    .line 234
    .line 235
    move-result-wide v8

    .line 236
    cmp-long v4, v8, v15

    .line 237
    .line 238
    if-eqz v4, :cond_d

    .line 239
    .line 240
    goto :goto_6

    .line 241
    :cond_d
    :goto_5
    add-int/lit8 v1, v1, 0x1

    .line 242
    .line 243
    goto :goto_4

    .line 244
    :cond_e
    move-wide v8, v15

    .line 245
    :goto_6
    iput-wide v8, v2, Lcom/google/android/gms/internal/ads/c3;->f:J

    .line 246
    .line 247
    iput-boolean v5, v2, Lcom/google/android/gms/internal/ads/c3;->d:Z

    .line 248
    .line 249
    const/4 v7, 0x0

    .line 250
    return v7

    .line 251
    :cond_f
    const/4 v7, 0x0

    .line 252
    iget-wide v3, v2, Lcom/google/android/gms/internal/ads/c3;->f:J

    .line 253
    .line 254
    cmp-long v1, v3, v15

    .line 255
    .line 256
    if-nez v1, :cond_10

    .line 257
    .line 258
    move-object/from16 v1, p1

    .line 259
    .line 260
    check-cast v1, Lcom/google/android/gms/internal/ads/B;

    .line 261
    .line 262
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/ads/c3;->b(Lcom/google/android/gms/internal/ads/B;)V

    .line 263
    .line 264
    .line 265
    return v7

    .line 266
    :cond_10
    iget-object v1, v2, Lcom/google/android/gms/internal/ads/c3;->a:Lcom/google/android/gms/internal/ads/op;

    .line 267
    .line 268
    invoke-virtual {v1, v3, v4}, Lcom/google/android/gms/internal/ads/op;->b(J)J

    .line 269
    .line 270
    .line 271
    move-result-wide v3

    .line 272
    iget-wide v5, v2, Lcom/google/android/gms/internal/ads/c3;->g:J

    .line 273
    .line 274
    invoke-virtual {v1, v5, v6}, Lcom/google/android/gms/internal/ads/op;->c(J)J

    .line 275
    .line 276
    .line 277
    move-result-wide v5

    .line 278
    sub-long/2addr v5, v3

    .line 279
    iput-wide v5, v2, Lcom/google/android/gms/internal/ads/c3;->h:J

    .line 280
    .line 281
    move-object/from16 v1, p1

    .line 282
    .line 283
    check-cast v1, Lcom/google/android/gms/internal/ads/B;

    .line 284
    .line 285
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/ads/c3;->b(Lcom/google/android/gms/internal/ads/B;)V

    .line 286
    .line 287
    .line 288
    return v7

    .line 289
    :goto_7
    iget-boolean v3, v0, Lcom/google/android/gms/internal/ads/i3;->m:Z

    .line 290
    .line 291
    if-nez v3, :cond_12

    .line 292
    .line 293
    iput-boolean v5, v0, Lcom/google/android/gms/internal/ads/i3;->m:Z

    .line 294
    .line 295
    const/4 v3, 0x0

    .line 296
    iget-wide v6, v2, Lcom/google/android/gms/internal/ads/c3;->h:J

    .line 297
    .line 298
    cmp-long v4, v6, v15

    .line 299
    .line 300
    if-eqz v4, :cond_11

    .line 301
    .line 302
    const/4 v4, 0x0

    .line 303
    new-instance v3, Lcom/google/android/gms/internal/ads/r0;

    .line 304
    .line 305
    iget v10, v0, Lcom/google/android/gms/internal/ads/i3;->o:I

    .line 306
    .line 307
    const/4 v14, 0x0

    .line 308
    new-instance v4, Lcom/google/android/gms/internal/ads/q;

    .line 309
    .line 310
    const/16 v15, 0xa

    .line 311
    .line 312
    invoke-direct {v4, v15}, Lcom/google/android/gms/internal/ads/q;-><init>(I)V

    .line 313
    .line 314
    .line 315
    const/4 v15, 0x1

    .line 316
    new-instance v5, Lcom/google/android/gms/internal/ads/O3;

    .line 317
    .line 318
    iget-object v2, v2, Lcom/google/android/gms/internal/ads/c3;->a:Lcom/google/android/gms/internal/ads/op;

    .line 319
    .line 320
    invoke-direct {v5, v10, v2}, Lcom/google/android/gms/internal/ads/O3;-><init>(ILcom/google/android/gms/internal/ads/op;)V

    .line 321
    .line 322
    .line 323
    const-wide/16 v19, 0x1

    .line 324
    .line 325
    add-long v19, v6, v19

    .line 326
    .line 327
    const/4 v2, 0x0

    .line 328
    const/4 v10, 0x1

    .line 329
    const-wide/16 v14, 0xbc

    .line 330
    .line 331
    const/16 v16, 0x3ac

    .line 332
    .line 333
    const/16 v21, 0x47

    .line 334
    .line 335
    const/16 v22, 0x1

    .line 336
    .line 337
    const-wide/16 v10, 0x0

    .line 338
    .line 339
    move-wide v1, v8

    .line 340
    move-wide/from16 v8, v19

    .line 341
    .line 342
    invoke-direct/range {v3 .. v16}, Lcom/google/android/gms/internal/ads/r0;-><init>(Lcom/google/android/gms/internal/ads/x;Lcom/google/android/gms/internal/ads/z;JJJJJI)V

    .line 343
    .line 344
    .line 345
    iput-object v3, v0, Lcom/google/android/gms/internal/ads/i3;->j:Lcom/google/android/gms/internal/ads/r0;

    .line 346
    .line 347
    iget-object v4, v0, Lcom/google/android/gms/internal/ads/i3;->k:Lcom/google/android/gms/internal/ads/H;

    .line 348
    .line 349
    iget-object v3, v3, Lcom/google/android/gms/internal/ads/r0;->a:Lcom/google/android/gms/internal/ads/v;

    .line 350
    .line 351
    invoke-interface {v4, v3}, Lcom/google/android/gms/internal/ads/H;->t(Lcom/google/android/gms/internal/ads/V;)V

    .line 352
    .line 353
    .line 354
    goto :goto_8

    .line 355
    :cond_11
    move-wide v1, v8

    .line 356
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/i3;->k:Lcom/google/android/gms/internal/ads/H;

    .line 357
    .line 358
    new-instance v4, Lcom/google/android/gms/internal/ads/M;

    .line 359
    .line 360
    invoke-direct {v4, v6, v7, v1, v2}, Lcom/google/android/gms/internal/ads/M;-><init>(JJ)V

    .line 361
    .line 362
    .line 363
    invoke-interface {v3, v4}, Lcom/google/android/gms/internal/ads/H;->t(Lcom/google/android/gms/internal/ads/V;)V

    .line 364
    .line 365
    .line 366
    goto :goto_8

    .line 367
    :cond_12
    move-wide v1, v8

    .line 368
    :goto_8
    iget-boolean v3, v0, Lcom/google/android/gms/internal/ads/i3;->n:Z

    .line 369
    .line 370
    if-eqz v3, :cond_13

    .line 371
    .line 372
    const/4 v7, 0x0

    .line 373
    iput-boolean v7, v0, Lcom/google/android/gms/internal/ads/i3;->n:Z

    .line 374
    .line 375
    invoke-virtual {v0, v1, v2, v1, v2}, Lcom/google/android/gms/internal/ads/i3;->e(JJ)V

    .line 376
    .line 377
    .line 378
    move-object/from16 v3, p1

    .line 379
    .line 380
    check-cast v3, Lcom/google/android/gms/internal/ads/B;

    .line 381
    .line 382
    iget-wide v3, v3, Lcom/google/android/gms/internal/ads/B;->n:J

    .line 383
    .line 384
    cmp-long v5, v3, v1

    .line 385
    .line 386
    if-nez v5, :cond_14

    .line 387
    .line 388
    :cond_13
    move-object/from16 v3, p2

    .line 389
    .line 390
    const/4 v15, 0x1

    .line 391
    goto :goto_9

    .line 392
    :cond_14
    move-object/from16 v3, p2

    .line 393
    .line 394
    iput-wide v1, v3, Lcom/google/android/gms/internal/ads/J;->k:J

    .line 395
    .line 396
    const/4 v15, 0x1

    .line 397
    return v15

    .line 398
    :goto_9
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/i3;->j:Lcom/google/android/gms/internal/ads/r0;

    .line 399
    .line 400
    if-eqz v1, :cond_16

    .line 401
    .line 402
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/r0;->c:Lcom/google/android/gms/internal/ads/w;

    .line 403
    .line 404
    if-eqz v2, :cond_16

    .line 405
    .line 406
    move-object/from16 v2, p1

    .line 407
    .line 408
    check-cast v2, Lcom/google/android/gms/internal/ads/B;

    .line 409
    .line 410
    invoke-virtual {v1, v2, v3}, Lcom/google/android/gms/internal/ads/r0;->a(Lcom/google/android/gms/internal/ads/B;Lcom/google/android/gms/internal/ads/J;)I

    .line 411
    .line 412
    .line 413
    move-result v1

    .line 414
    return v1

    .line 415
    :cond_15
    const/4 v15, 0x1

    .line 416
    :cond_16
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/i3;->b:Lcom/google/android/gms/internal/ads/fo;

    .line 417
    .line 418
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 419
    .line 420
    iget v3, v1, Lcom/google/android/gms/internal/ads/fo;->b:I

    .line 421
    .line 422
    rsub-int v3, v3, 0x24b8

    .line 423
    .line 424
    const/16 v4, 0xbc

    .line 425
    .line 426
    if-lt v3, v4, :cond_17

    .line 427
    .line 428
    goto :goto_a

    .line 429
    :cond_17
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->n()I

    .line 430
    .line 431
    .line 432
    move-result v3

    .line 433
    if-lez v3, :cond_18

    .line 434
    .line 435
    iget v5, v1, Lcom/google/android/gms/internal/ads/fo;->b:I

    .line 436
    .line 437
    const/4 v7, 0x0

    .line 438
    invoke-static {v2, v5, v2, v7, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 439
    .line 440
    .line 441
    :cond_18
    invoke-virtual {v1, v3, v2}, Lcom/google/android/gms/internal/ads/fo;->g(I[B)V

    .line 442
    .line 443
    .line 444
    :goto_a
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->n()I

    .line 445
    .line 446
    .line 447
    move-result v3

    .line 448
    iget-object v5, v0, Lcom/google/android/gms/internal/ads/i3;->f:Landroid/util/SparseArray;

    .line 449
    .line 450
    const/4 v6, -0x1

    .line 451
    if-ge v3, v4, :cond_1c

    .line 452
    .line 453
    iget v3, v1, Lcom/google/android/gms/internal/ads/fo;->c:I

    .line 454
    .line 455
    rsub-int v7, v3, 0x24b8

    .line 456
    .line 457
    move-object/from16 v8, p1

    .line 458
    .line 459
    check-cast v8, Lcom/google/android/gms/internal/ads/B;

    .line 460
    .line 461
    invoke-virtual {v8, v2, v3, v7}, Lcom/google/android/gms/internal/ads/B;->e([BII)I

    .line 462
    .line 463
    .line 464
    move-result v7

    .line 465
    if-ne v7, v6, :cond_1b

    .line 466
    .line 467
    const/4 v4, 0x0

    .line 468
    :goto_b
    invoke-virtual {v5}, Landroid/util/SparseArray;->size()I

    .line 469
    .line 470
    .line 471
    move-result v1

    .line 472
    if-ge v4, v1, :cond_1a

    .line 473
    .line 474
    invoke-virtual {v5, v4}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 475
    .line 476
    .line 477
    move-result-object v1

    .line 478
    check-cast v1, Lcom/google/android/gms/internal/ads/l3;

    .line 479
    .line 480
    instance-of v2, v1, Lcom/google/android/gms/internal/ads/b3;

    .line 481
    .line 482
    if-eqz v2, :cond_19

    .line 483
    .line 484
    check-cast v1, Lcom/google/android/gms/internal/ads/b3;

    .line 485
    .line 486
    iget v2, v1, Lcom/google/android/gms/internal/ads/b3;->c:I

    .line 487
    .line 488
    const/4 v3, 0x3

    .line 489
    if-ne v2, v3, :cond_19

    .line 490
    .line 491
    iget v2, v1, Lcom/google/android/gms/internal/ads/b3;->j:I

    .line 492
    .line 493
    if-ne v2, v6, :cond_19

    .line 494
    .line 495
    new-instance v2, Lcom/google/android/gms/internal/ads/fo;

    .line 496
    .line 497
    invoke-direct {v2}, Lcom/google/android/gms/internal/ads/fo;-><init>()V

    .line 498
    .line 499
    .line 500
    invoke-virtual {v1, v15, v2}, Lcom/google/android/gms/internal/ads/b3;->b(ILcom/google/android/gms/internal/ads/fo;)V

    .line 501
    .line 502
    .line 503
    :cond_19
    add-int/lit8 v4, v4, 0x1

    .line 504
    .line 505
    goto :goto_b

    .line 506
    :cond_1a
    return v6

    .line 507
    :cond_1b
    add-int/2addr v3, v7

    .line 508
    invoke-virtual {v1, v3}, Lcom/google/android/gms/internal/ads/fo;->h(I)V

    .line 509
    .line 510
    .line 511
    goto :goto_a

    .line 512
    :cond_1c
    iget v2, v1, Lcom/google/android/gms/internal/ads/fo;->b:I

    .line 513
    .line 514
    iget v3, v1, Lcom/google/android/gms/internal/ads/fo;->c:I

    .line 515
    .line 516
    iget-object v7, v1, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 517
    .line 518
    :goto_c
    if-ge v2, v3, :cond_1d

    .line 519
    .line 520
    aget-byte v8, v7, v2

    .line 521
    .line 522
    const/16 v11, 0x47

    .line 523
    .line 524
    if-eq v8, v11, :cond_1d

    .line 525
    .line 526
    add-int/lit8 v2, v2, 0x1

    .line 527
    .line 528
    goto :goto_c

    .line 529
    :cond_1d
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 530
    .line 531
    .line 532
    add-int/2addr v2, v4

    .line 533
    iget v3, v1, Lcom/google/android/gms/internal/ads/fo;->c:I

    .line 534
    .line 535
    if-le v2, v3, :cond_1e

    .line 536
    .line 537
    const/16 v19, 0x0

    .line 538
    .line 539
    return v19

    .line 540
    :cond_1e
    const/16 v19, 0x0

    .line 541
    .line 542
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->p()I

    .line 543
    .line 544
    .line 545
    move-result v4

    .line 546
    const/high16 v7, 0x800000

    .line 547
    .line 548
    and-int/2addr v7, v4

    .line 549
    if-eqz v7, :cond_1f

    .line 550
    .line 551
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 552
    .line 553
    .line 554
    return v19

    .line 555
    :cond_1f
    const/high16 v7, 0x400000

    .line 556
    .line 557
    and-int/2addr v7, v4

    .line 558
    if-eqz v7, :cond_20

    .line 559
    .line 560
    const/4 v7, 0x1

    .line 561
    goto :goto_d

    .line 562
    :cond_20
    const/4 v7, 0x0

    .line 563
    :goto_d
    shr-int/lit8 v8, v4, 0x8

    .line 564
    .line 565
    and-int/lit8 v9, v4, 0x20

    .line 566
    .line 567
    and-int/lit8 v10, v4, 0x10

    .line 568
    .line 569
    and-int/lit16 v8, v8, 0x1fff

    .line 570
    .line 571
    if-eqz v10, :cond_21

    .line 572
    .line 573
    invoke-virtual {v5, v8}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 574
    .line 575
    .line 576
    move-result-object v5

    .line 577
    check-cast v5, Lcom/google/android/gms/internal/ads/l3;

    .line 578
    .line 579
    goto :goto_e

    .line 580
    :cond_21
    const/4 v5, 0x0

    .line 581
    :goto_e
    if-nez v5, :cond_22

    .line 582
    .line 583
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 584
    .line 585
    .line 586
    :goto_f
    const/16 v19, 0x0

    .line 587
    .line 588
    return v19

    .line 589
    :cond_22
    const/16 v19, 0x0

    .line 590
    .line 591
    and-int/lit8 v4, v4, 0xf

    .line 592
    .line 593
    iget-object v10, v0, Lcom/google/android/gms/internal/ads/i3;->c:Landroid/util/SparseIntArray;

    .line 594
    .line 595
    add-int/lit8 v11, v4, -0x1

    .line 596
    .line 597
    invoke-virtual {v10, v8, v11}, Landroid/util/SparseIntArray;->get(II)I

    .line 598
    .line 599
    .line 600
    move-result v11

    .line 601
    invoke-virtual {v10, v8, v4}, Landroid/util/SparseIntArray;->put(II)V

    .line 602
    .line 603
    .line 604
    if-ne v11, v4, :cond_23

    .line 605
    .line 606
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 607
    .line 608
    .line 609
    return v19

    .line 610
    :cond_23
    add-int/2addr v11, v15

    .line 611
    and-int/lit8 v10, v11, 0xf

    .line 612
    .line 613
    if-eq v4, v10, :cond_24

    .line 614
    .line 615
    invoke-interface {v5}, Lcom/google/android/gms/internal/ads/l3;->f()V

    .line 616
    .line 617
    .line 618
    :cond_24
    if-eqz v9, :cond_26

    .line 619
    .line 620
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->u()I

    .line 621
    .line 622
    .line 623
    move-result v4

    .line 624
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->u()I

    .line 625
    .line 626
    .line 627
    move-result v9

    .line 628
    and-int/lit8 v9, v9, 0x40

    .line 629
    .line 630
    if-eqz v9, :cond_25

    .line 631
    .line 632
    const/4 v9, 0x2

    .line 633
    goto :goto_10

    .line 634
    :cond_25
    const/4 v9, 0x0

    .line 635
    :goto_10
    or-int/2addr v7, v9

    .line 636
    add-int/2addr v4, v6

    .line 637
    invoke-virtual {v1, v4}, Lcom/google/android/gms/internal/ads/fo;->j(I)V

    .line 638
    .line 639
    .line 640
    :cond_26
    iget-boolean v4, v0, Lcom/google/android/gms/internal/ads/i3;->l:Z

    .line 641
    .line 642
    if-nez v4, :cond_27

    .line 643
    .line 644
    iget-object v6, v0, Lcom/google/android/gms/internal/ads/i3;->h:Landroid/util/SparseBooleanArray;

    .line 645
    .line 646
    const/4 v14, 0x0

    .line 647
    invoke-virtual {v6, v8, v14}, Landroid/util/SparseBooleanArray;->get(IZ)Z

    .line 648
    .line 649
    .line 650
    move-result v6

    .line 651
    if-nez v6, :cond_28

    .line 652
    .line 653
    :cond_27
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/fo;->h(I)V

    .line 654
    .line 655
    .line 656
    invoke-interface {v5, v7, v1}, Lcom/google/android/gms/internal/ads/l3;->b(ILcom/google/android/gms/internal/ads/fo;)V

    .line 657
    .line 658
    .line 659
    invoke-virtual {v1, v3}, Lcom/google/android/gms/internal/ads/fo;->h(I)V

    .line 660
    .line 661
    .line 662
    if-nez v4, :cond_29

    .line 663
    .line 664
    :cond_28
    iget-boolean v3, v0, Lcom/google/android/gms/internal/ads/i3;->l:Z

    .line 665
    .line 666
    if-eqz v3, :cond_29

    .line 667
    .line 668
    cmp-long v3, v12, v17

    .line 669
    .line 670
    if-eqz v3, :cond_29

    .line 671
    .line 672
    iput-boolean v15, v0, Lcom/google/android/gms/internal/ads/i3;->n:Z

    .line 673
    .line 674
    :cond_29
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 675
    .line 676
    .line 677
    goto :goto_f
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
.end method

.method public final i(Lcom/google/android/gms/internal/ads/H;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/ads/Qq;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/i3;->e:Lcom/google/android/gms/internal/ads/q;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Lcom/google/android/gms/internal/ads/Qq;-><init>(Lcom/google/android/gms/internal/ads/H;Lcom/google/android/gms/internal/ads/W1;)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/i3;->k:Lcom/google/android/gms/internal/ads/H;

    .line 9
    .line 10
    return-void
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

.method public final j()Ljava/util/List;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/ads/ru;->l:Lcom/google/android/gms/internal/ads/pu;

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/gms/internal/ads/Iu;->o:Lcom/google/android/gms/internal/ads/Iu;

    .line 4
    .line 5
    return-object v0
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

.method public final k(Lcom/google/android/gms/internal/ads/G;)Z
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/i3;->b:Lcom/google/android/gms/internal/ads/fo;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 4
    .line 5
    check-cast p1, Lcom/google/android/gms/internal/ads/B;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/16 v2, 0x3ac

    .line 9
    .line 10
    invoke-virtual {p1, v0, v1, v2, v1}, Lcom/google/android/gms/internal/ads/B;->D([BIIZ)Z

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    const/16 v3, 0xbc

    .line 15
    .line 16
    if-ge v2, v3, :cond_2

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    :goto_1
    const/4 v4, 0x5

    .line 20
    if-ge v3, v4, :cond_1

    .line 21
    .line 22
    mul-int/lit16 v4, v3, 0xbc

    .line 23
    .line 24
    add-int/2addr v4, v2

    .line 25
    aget-byte v4, v0, v4

    .line 26
    .line 27
    const/16 v5, 0x47

    .line 28
    .line 29
    if-eq v4, v5, :cond_0

    .line 30
    .line 31
    add-int/lit8 v2, v2, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    invoke-virtual {p1, v2}, Lcom/google/android/gms/internal/ads/B;->h(I)V

    .line 38
    .line 39
    .line 40
    const/4 p1, 0x1

    .line 41
    return p1

    .line 42
    :cond_2
    return v1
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
.end method
