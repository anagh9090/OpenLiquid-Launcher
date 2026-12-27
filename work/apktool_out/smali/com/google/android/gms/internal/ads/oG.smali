.class public final Lcom/google/android/gms/internal/ads/oG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/f3;


# instance fields
.field public k:I

.field public final l:Ljava/lang/Object;

.field public final m:Ljava/lang/Object;

.field public final n:Ljava/lang/Object;

.field public o:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/ads/Qq;Lcom/google/android/gms/internal/ads/Uq;Lcom/google/android/gms/internal/ads/Yi;)V
    .locals 1

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    iput v0, p0, Lcom/google/android/gms/internal/ads/oG;->k:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/oG;->l:Ljava/lang/Object;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/oG;->m:Ljava/lang/Object;

    new-instance p1, Ljava/util/ArrayDeque;

    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/oG;->n:Ljava/lang/Object;

    new-instance p1, Lcom/google/android/gms/internal/ads/Yi;

    const/16 p3, 0x18

    invoke-direct {p1, p3, p0}, Lcom/google/android/gms/internal/ads/Yi;-><init>(ILjava/lang/Object;)V

    .line 5
    iput-object p1, p2, Lcom/google/android/gms/internal/ads/Uq;->a:Lcom/google/android/gms/internal/ads/Yi;

    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/ads/f0;Lcom/google/android/gms/internal/ads/lo;[B[Lcom/google/android/gms/internal/ads/e0;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/oG;->l:Ljava/lang/Object;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/oG;->m:Ljava/lang/Object;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/oG;->n:Ljava/lang/Object;

    iput-object p4, p0, Lcom/google/android/gms/internal/ads/oG;->o:Ljava/lang/Object;

    iput p5, p0, Lcom/google/android/gms/internal/ads/oG;->k:I

    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/ads/i3;I)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/oG;->o:Ljava/lang/Object;

    new-instance p1, Lcom/google/android/gms/internal/ads/d0;

    const/4 v0, 0x5

    new-array v1, v0, [B

    invoke-direct {p1, v0, v1}, Lcom/google/android/gms/internal/ads/d0;-><init>(I[B)V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/oG;->l:Ljava/lang/Object;

    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/oG;->m:Ljava/lang/Object;

    new-instance p1, Landroid/util/SparseIntArray;

    .line 3
    invoke-direct {p1}, Landroid/util/SparseIntArray;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/oG;->n:Ljava/lang/Object;

    iput p2, p0, Lcom/google/android/gms/internal/ads/oG;->k:I

    return-void
.end method

.method public constructor <init>([Lcom/google/android/gms/internal/ads/zD;[Lcom/google/android/gms/internal/ads/mG;Lcom/google/android/gms/internal/ads/Ef;LB1/n;)V
    .locals 0

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/oG;->l:Ljava/lang/Object;

    invoke-virtual {p2}, [Lcom/google/android/gms/internal/ads/mG;->clone()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Lcom/google/android/gms/internal/ads/mG;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/oG;->m:Ljava/lang/Object;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/oG;->n:Ljava/lang/Object;

    iput-object p4, p0, Lcom/google/android/gms/internal/ads/oG;->o:Ljava/lang/Object;

    .line 7
    array-length p1, p1

    iput p1, p0, Lcom/google/android/gms/internal/ads/oG;->k:I

    return-void
.end method


# virtual methods
.method public a(Lcom/google/android/gms/internal/ads/op;Lcom/google/android/gms/internal/ads/H;Lcom/google/android/gms/internal/ads/k3;)V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
    .line 5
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

.method public b(Lcom/google/android/gms/internal/ads/oG;I)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/oG;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, [Lcom/google/android/gms/internal/ads/zD;

    .line 8
    .line 9
    aget-object v1, v1, p2

    .line 10
    .line 11
    iget-object v2, p1, Lcom/google/android/gms/internal/ads/oG;->l:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v2, [Lcom/google/android/gms/internal/ads/zD;

    .line 14
    .line 15
    aget-object v2, v2, p2

    .line 16
    .line 17
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/ads/sp;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/oG;->m:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v1, [Lcom/google/android/gms/internal/ads/mG;

    .line 26
    .line 27
    aget-object v1, v1, p2

    .line 28
    .line 29
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/oG;->m:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p1, [Lcom/google/android/gms/internal/ads/mG;

    .line 32
    .line 33
    aget-object p1, p1, p2

    .line 34
    .line 35
    invoke-static {v1, p1}, Lcom/google/android/gms/internal/ads/sp;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    const/4 p1, 0x1

    .line 42
    return p1

    .line 43
    :cond_1
    return v0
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

.method public c(Lcom/google/android/gms/internal/ads/fo;)V
    .locals 31

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->u()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x2

    .line 10
    if-eq v2, v3, :cond_1

    .line 11
    .line 12
    :cond_0
    move-object v3, v0

    .line 13
    goto/16 :goto_11

    .line 14
    .line 15
    :cond_1
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/oG;->o:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v2, Lcom/google/android/gms/internal/ads/i3;

    .line 18
    .line 19
    iget-object v4, v2, Lcom/google/android/gms/internal/ads/i3;->a:Ljava/util/List;

    .line 20
    .line 21
    const/4 v5, 0x0

    .line 22
    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    check-cast v4, Lcom/google/android/gms/internal/ads/op;

    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->u()I

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    const/16 v7, 0x80

    .line 33
    .line 34
    and-int/2addr v6, v7

    .line 35
    if-eqz v6, :cond_0

    .line 36
    .line 37
    const/4 v6, 0x1

    .line 38
    invoke-virtual {v1, v6}, Lcom/google/android/gms/internal/ads/fo;->j(I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->y()I

    .line 42
    .line 43
    .line 44
    move-result v8

    .line 45
    const/4 v9, 0x3

    .line 46
    invoke-virtual {v1, v9}, Lcom/google/android/gms/internal/ads/fo;->j(I)V

    .line 47
    .line 48
    .line 49
    iget-object v10, v0, Lcom/google/android/gms/internal/ads/oG;->l:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v10, Lcom/google/android/gms/internal/ads/d0;

    .line 52
    .line 53
    iget-object v11, v10, Lcom/google/android/gms/internal/ads/d0;->b:[B

    .line 54
    .line 55
    invoke-virtual {v1, v11, v5, v3}, Lcom/google/android/gms/internal/ads/fo;->e([BII)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v10, v5}, Lcom/google/android/gms/internal/ads/d0;->r(I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v10, v9}, Lcom/google/android/gms/internal/ads/d0;->t(I)V

    .line 62
    .line 63
    .line 64
    const/16 v11, 0xd

    .line 65
    .line 66
    invoke-virtual {v10, v11}, Lcom/google/android/gms/internal/ads/d0;->f(I)I

    .line 67
    .line 68
    .line 69
    move-result v12

    .line 70
    iput v12, v2, Lcom/google/android/gms/internal/ads/i3;->o:I

    .line 71
    .line 72
    iget-object v12, v10, Lcom/google/android/gms/internal/ads/d0;->b:[B

    .line 73
    .line 74
    invoke-virtual {v1, v12, v5, v3}, Lcom/google/android/gms/internal/ads/fo;->e([BII)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v10, v5}, Lcom/google/android/gms/internal/ads/d0;->r(I)V

    .line 78
    .line 79
    .line 80
    const/4 v12, 0x4

    .line 81
    invoke-virtual {v10, v12}, Lcom/google/android/gms/internal/ads/d0;->t(I)V

    .line 82
    .line 83
    .line 84
    const/16 v13, 0xc

    .line 85
    .line 86
    invoke-virtual {v10, v13}, Lcom/google/android/gms/internal/ads/d0;->f(I)I

    .line 87
    .line 88
    .line 89
    move-result v14

    .line 90
    invoke-virtual {v1, v14}, Lcom/google/android/gms/internal/ads/fo;->j(I)V

    .line 91
    .line 92
    .line 93
    iget-object v14, v0, Lcom/google/android/gms/internal/ads/oG;->m:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v14, Landroid/util/SparseArray;

    .line 96
    .line 97
    invoke-virtual {v14}, Landroid/util/SparseArray;->clear()V

    .line 98
    .line 99
    .line 100
    iget-object v15, v0, Lcom/google/android/gms/internal/ads/oG;->n:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v15, Landroid/util/SparseIntArray;

    .line 103
    .line 104
    invoke-virtual {v15}, Landroid/util/SparseIntArray;->clear()V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->n()I

    .line 108
    .line 109
    .line 110
    move-result v16

    .line 111
    :goto_0
    iget-object v6, v2, Lcom/google/android/gms/internal/ads/i3;->g:Landroid/util/SparseBooleanArray;

    .line 112
    .line 113
    if-lez v16, :cond_23

    .line 114
    .line 115
    iget-object v7, v10, Lcom/google/android/gms/internal/ads/d0;->b:[B

    .line 116
    .line 117
    const/4 v3, 0x5

    .line 118
    invoke-virtual {v1, v7, v5, v3}, Lcom/google/android/gms/internal/ads/fo;->e([BII)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v10, v5}, Lcom/google/android/gms/internal/ads/d0;->r(I)V

    .line 122
    .line 123
    .line 124
    const/16 v7, 0x8

    .line 125
    .line 126
    invoke-virtual {v10, v7}, Lcom/google/android/gms/internal/ads/d0;->f(I)I

    .line 127
    .line 128
    .line 129
    move-result v7

    .line 130
    invoke-virtual {v10, v9}, Lcom/google/android/gms/internal/ads/d0;->t(I)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v10, v11}, Lcom/google/android/gms/internal/ads/d0;->f(I)I

    .line 134
    .line 135
    .line 136
    move-result v5

    .line 137
    invoke-virtual {v10, v12}, Lcom/google/android/gms/internal/ads/d0;->t(I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v10, v13}, Lcom/google/android/gms/internal/ads/d0;->f(I)I

    .line 141
    .line 142
    .line 143
    move-result v17

    .line 144
    iget v11, v1, Lcom/google/android/gms/internal/ads/fo;->b:I

    .line 145
    .line 146
    add-int v13, v11, v17

    .line 147
    .line 148
    const/16 v18, 0x0

    .line 149
    .line 150
    const/16 v19, -0x1

    .line 151
    .line 152
    move-object/from16 v22, v18

    .line 153
    .line 154
    move-object/from16 v24, v22

    .line 155
    .line 156
    const/16 v21, -0x1

    .line 157
    .line 158
    const/16 v23, 0x0

    .line 159
    .line 160
    :goto_1
    iget v12, v1, Lcom/google/android/gms/internal/ads/fo;->b:I

    .line 161
    .line 162
    if-ge v12, v13, :cond_2

    .line 163
    .line 164
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->u()I

    .line 165
    .line 166
    .line 167
    move-result v12

    .line 168
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->u()I

    .line 169
    .line 170
    .line 171
    move-result v20

    .line 172
    iget v9, v1, Lcom/google/android/gms/internal/ads/fo;->b:I

    .line 173
    .line 174
    add-int v9, v9, v20

    .line 175
    .line 176
    if-le v9, v13, :cond_3

    .line 177
    .line 178
    :cond_2
    move-object/from16 v30, v10

    .line 179
    .line 180
    goto/16 :goto_7

    .line 181
    .line 182
    :cond_3
    const/16 v20, 0x87

    .line 183
    .line 184
    if-ne v12, v3, :cond_7

    .line 185
    .line 186
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->C()J

    .line 187
    .line 188
    .line 189
    move-result-wide v26

    .line 190
    const-wide/32 v28, 0x41432d33

    .line 191
    .line 192
    .line 193
    cmp-long v12, v26, v28

    .line 194
    .line 195
    if-nez v12, :cond_4

    .line 196
    .line 197
    :goto_2
    move/from16 v20, v9

    .line 198
    .line 199
    move-object/from16 v30, v10

    .line 200
    .line 201
    const/16 v21, 0x81

    .line 202
    .line 203
    goto/16 :goto_6

    .line 204
    .line 205
    :cond_4
    const-wide/32 v28, 0x45414333

    .line 206
    .line 207
    .line 208
    cmp-long v12, v26, v28

    .line 209
    .line 210
    if-nez v12, :cond_5

    .line 211
    .line 212
    :goto_3
    move/from16 v20, v9

    .line 213
    .line 214
    move-object/from16 v30, v10

    .line 215
    .line 216
    const/16 v21, 0x87

    .line 217
    .line 218
    goto/16 :goto_6

    .line 219
    .line 220
    :cond_5
    const-wide/32 v28, 0x41432d34

    .line 221
    .line 222
    .line 223
    cmp-long v12, v26, v28

    .line 224
    .line 225
    if-nez v12, :cond_6

    .line 226
    .line 227
    :goto_4
    move/from16 v20, v9

    .line 228
    .line 229
    move-object/from16 v30, v10

    .line 230
    .line 231
    const/16 v21, 0xac

    .line 232
    .line 233
    goto/16 :goto_6

    .line 234
    .line 235
    :cond_6
    const-wide/32 v28, 0x48455643

    .line 236
    .line 237
    .line 238
    cmp-long v12, v26, v28

    .line 239
    .line 240
    if-nez v12, :cond_e

    .line 241
    .line 242
    move/from16 v20, v9

    .line 243
    .line 244
    move-object/from16 v30, v10

    .line 245
    .line 246
    const/16 v21, 0x24

    .line 247
    .line 248
    goto/16 :goto_6

    .line 249
    .line 250
    :cond_7
    const/16 v3, 0x6a

    .line 251
    .line 252
    if-ne v12, v3, :cond_8

    .line 253
    .line 254
    goto :goto_2

    .line 255
    :cond_8
    const/16 v3, 0x7a

    .line 256
    .line 257
    if-ne v12, v3, :cond_9

    .line 258
    .line 259
    goto :goto_3

    .line 260
    :cond_9
    const/16 v3, 0x7f

    .line 261
    .line 262
    if-ne v12, v3, :cond_c

    .line 263
    .line 264
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->u()I

    .line 265
    .line 266
    .line 267
    move-result v3

    .line 268
    const/16 v12, 0x15

    .line 269
    .line 270
    if-ne v3, v12, :cond_a

    .line 271
    .line 272
    goto :goto_4

    .line 273
    :cond_a
    const/16 v12, 0xe

    .line 274
    .line 275
    if-ne v3, v12, :cond_b

    .line 276
    .line 277
    const/16 v3, 0x88

    .line 278
    .line 279
    move/from16 v20, v9

    .line 280
    .line 281
    move-object/from16 v30, v10

    .line 282
    .line 283
    const/16 v21, 0x88

    .line 284
    .line 285
    goto/16 :goto_6

    .line 286
    .line 287
    :cond_b
    const/16 v12, 0x21

    .line 288
    .line 289
    if-ne v3, v12, :cond_e

    .line 290
    .line 291
    move/from16 v20, v9

    .line 292
    .line 293
    move-object/from16 v30, v10

    .line 294
    .line 295
    const/16 v21, 0x8b

    .line 296
    .line 297
    goto/16 :goto_6

    .line 298
    .line 299
    :cond_c
    const/16 v3, 0x7b

    .line 300
    .line 301
    if-ne v12, v3, :cond_d

    .line 302
    .line 303
    move/from16 v20, v9

    .line 304
    .line 305
    move-object/from16 v30, v10

    .line 306
    .line 307
    const/16 v21, 0x8a

    .line 308
    .line 309
    goto :goto_6

    .line 310
    :cond_d
    const/16 v3, 0xa

    .line 311
    .line 312
    if-ne v12, v3, :cond_f

    .line 313
    .line 314
    sget-object v3, Lcom/google/android/gms/internal/ads/yt;->c:Ljava/nio/charset/Charset;

    .line 315
    .line 316
    const/4 v12, 0x3

    .line 317
    invoke-virtual {v1, v12, v3}, Lcom/google/android/gms/internal/ads/fo;->a(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v3

    .line 321
    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v22

    .line 325
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->u()I

    .line 326
    .line 327
    .line 328
    move-result v23

    .line 329
    :cond_e
    move/from16 v20, v9

    .line 330
    .line 331
    move-object/from16 v30, v10

    .line 332
    .line 333
    goto :goto_6

    .line 334
    :cond_f
    const/16 v3, 0x59

    .line 335
    .line 336
    if-ne v12, v3, :cond_11

    .line 337
    .line 338
    new-instance v3, Ljava/util/ArrayList;

    .line 339
    .line 340
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 341
    .line 342
    .line 343
    :goto_5
    iget v12, v1, Lcom/google/android/gms/internal/ads/fo;->b:I

    .line 344
    .line 345
    if-ge v12, v9, :cond_10

    .line 346
    .line 347
    sget-object v12, Lcom/google/android/gms/internal/ads/yt;->c:Ljava/nio/charset/Charset;

    .line 348
    .line 349
    move/from16 v20, v9

    .line 350
    .line 351
    const/4 v9, 0x3

    .line 352
    invoke-virtual {v1, v9, v12}, Lcom/google/android/gms/internal/ads/fo;->a(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v12

    .line 356
    invoke-virtual {v12}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v9

    .line 360
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->u()I

    .line 361
    .line 362
    .line 363
    move-object/from16 v30, v10

    .line 364
    .line 365
    const/4 v12, 0x4

    .line 366
    new-array v10, v12, [B

    .line 367
    .line 368
    const/4 v0, 0x0

    .line 369
    invoke-virtual {v1, v10, v0, v12}, Lcom/google/android/gms/internal/ads/fo;->e([BII)V

    .line 370
    .line 371
    .line 372
    new-instance v0, Lcom/google/android/gms/internal/ads/j3;

    .line 373
    .line 374
    invoke-direct {v0, v9, v10}, Lcom/google/android/gms/internal/ads/j3;-><init>(Ljava/lang/String;[B)V

    .line 375
    .line 376
    .line 377
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 378
    .line 379
    .line 380
    move-object/from16 v0, p0

    .line 381
    .line 382
    move/from16 v9, v20

    .line 383
    .line 384
    move-object/from16 v10, v30

    .line 385
    .line 386
    goto :goto_5

    .line 387
    :cond_10
    move/from16 v20, v9

    .line 388
    .line 389
    move-object/from16 v30, v10

    .line 390
    .line 391
    move-object/from16 v24, v3

    .line 392
    .line 393
    const/16 v21, 0x59

    .line 394
    .line 395
    goto :goto_6

    .line 396
    :cond_11
    move/from16 v20, v9

    .line 397
    .line 398
    move-object/from16 v30, v10

    .line 399
    .line 400
    const/16 v0, 0x6f

    .line 401
    .line 402
    if-ne v12, v0, :cond_12

    .line 403
    .line 404
    const/16 v21, 0x101

    .line 405
    .line 406
    :cond_12
    :goto_6
    iget v0, v1, Lcom/google/android/gms/internal/ads/fo;->b:I

    .line 407
    .line 408
    sub-int v9, v20, v0

    .line 409
    .line 410
    invoke-virtual {v1, v9}, Lcom/google/android/gms/internal/ads/fo;->j(I)V

    .line 411
    .line 412
    .line 413
    const/4 v3, 0x5

    .line 414
    const/4 v9, 0x3

    .line 415
    move-object/from16 v0, p0

    .line 416
    .line 417
    move-object/from16 v10, v30

    .line 418
    .line 419
    goto/16 :goto_1

    .line 420
    .line 421
    :goto_7
    invoke-virtual {v1, v13}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 422
    .line 423
    .line 424
    new-instance v20, Lcom/google/android/gms/internal/ads/O3;

    .line 425
    .line 426
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 427
    .line 428
    invoke-static {v0, v11, v13}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 429
    .line 430
    .line 431
    move-result-object v25

    .line 432
    invoke-direct/range {v20 .. v25}, Lcom/google/android/gms/internal/ads/O3;-><init>(ILjava/lang/String;ILjava/util/ArrayList;[B)V

    .line 433
    .line 434
    .line 435
    move-object/from16 v3, v20

    .line 436
    .line 437
    move-object/from16 v0, v22

    .line 438
    .line 439
    const/4 v9, 0x6

    .line 440
    if-eq v7, v9, :cond_13

    .line 441
    .line 442
    const/4 v9, 0x5

    .line 443
    if-ne v7, v9, :cond_14

    .line 444
    .line 445
    :cond_13
    move/from16 v7, v21

    .line 446
    .line 447
    :cond_14
    add-int/lit8 v17, v17, 0x5

    .line 448
    .line 449
    sub-int v16, v16, v17

    .line 450
    .line 451
    invoke-virtual {v6, v5}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 452
    .line 453
    .line 454
    move-result v6

    .line 455
    if-nez v6, :cond_22

    .line 456
    .line 457
    iget-object v6, v2, Lcom/google/android/gms/internal/ads/i3;->d:Lcom/google/android/gms/internal/ads/O4;

    .line 458
    .line 459
    const/4 v9, 0x2

    .line 460
    if-eq v7, v9, :cond_21

    .line 461
    .line 462
    const/4 v12, 0x3

    .line 463
    const/4 v10, 0x4

    .line 464
    if-eq v7, v12, :cond_20

    .line 465
    .line 466
    if-eq v7, v10, :cond_20

    .line 467
    .line 468
    const/16 v11, 0x15

    .line 469
    .line 470
    if-eq v7, v11, :cond_1f

    .line 471
    .line 472
    const/16 v11, 0x1b

    .line 473
    .line 474
    if-eq v7, v11, :cond_1e

    .line 475
    .line 476
    const/16 v11, 0x24

    .line 477
    .line 478
    if-eq v7, v11, :cond_1d

    .line 479
    .line 480
    const/16 v11, 0x2d

    .line 481
    .line 482
    if-eq v7, v11, :cond_1c

    .line 483
    .line 484
    const/16 v11, 0x59

    .line 485
    .line 486
    if-eq v7, v11, :cond_1b

    .line 487
    .line 488
    const/16 v11, 0xac

    .line 489
    .line 490
    if-eq v7, v11, :cond_1a

    .line 491
    .line 492
    const/16 v11, 0x101

    .line 493
    .line 494
    if-eq v7, v11, :cond_19

    .line 495
    .line 496
    const/16 v11, 0x80

    .line 497
    .line 498
    if-eq v7, v11, :cond_18

    .line 499
    .line 500
    const/16 v13, 0x81

    .line 501
    .line 502
    if-eq v7, v13, :cond_16

    .line 503
    .line 504
    const/16 v13, 0x8a

    .line 505
    .line 506
    if-eq v7, v13, :cond_15

    .line 507
    .line 508
    const/16 v13, 0x8b

    .line 509
    .line 510
    if-eq v7, v13, :cond_17

    .line 511
    .line 512
    packed-switch v7, :pswitch_data_0

    .line 513
    .line 514
    .line 515
    packed-switch v7, :pswitch_data_1

    .line 516
    .line 517
    .line 518
    move-object/from16 v0, v18

    .line 519
    .line 520
    :goto_8
    const/4 v13, 0x0

    .line 521
    goto/16 :goto_e

    .line 522
    .line 523
    :cond_15
    :pswitch_0
    const/4 v13, 0x0

    .line 524
    goto :goto_a

    .line 525
    :cond_16
    :pswitch_1
    const/4 v13, 0x0

    .line 526
    goto :goto_b

    .line 527
    :pswitch_2
    new-instance v0, Lcom/google/android/gms/internal/ads/g3;

    .line 528
    .line 529
    new-instance v3, Lcom/google/android/gms/internal/ads/Qq;

    .line 530
    .line 531
    const-string v6, "application/x-scte35"

    .line 532
    .line 533
    invoke-direct {v3, v6}, Lcom/google/android/gms/internal/ads/Qq;-><init>(Ljava/lang/String;)V

    .line 534
    .line 535
    .line 536
    invoke-direct {v0, v3}, Lcom/google/android/gms/internal/ads/g3;-><init>(Lcom/google/android/gms/internal/ads/f3;)V

    .line 537
    .line 538
    .line 539
    goto :goto_8

    .line 540
    :pswitch_3
    new-instance v6, Lcom/google/android/gms/internal/ads/b3;

    .line 541
    .line 542
    new-instance v7, Lcom/google/android/gms/internal/ads/W2;

    .line 543
    .line 544
    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/O3;->a()I

    .line 545
    .line 546
    .line 547
    move-result v3

    .line 548
    invoke-direct {v7, v0, v3}, Lcom/google/android/gms/internal/ads/W2;-><init>(Ljava/lang/String;I)V

    .line 549
    .line 550
    .line 551
    invoke-direct {v6, v7}, Lcom/google/android/gms/internal/ads/b3;-><init>(Lcom/google/android/gms/internal/ads/M2;)V

    .line 552
    .line 553
    .line 554
    move-object v0, v6

    .line 555
    goto :goto_8

    .line 556
    :pswitch_4
    new-instance v0, Lcom/google/android/gms/internal/ads/b3;

    .line 557
    .line 558
    new-instance v7, Lcom/google/android/gms/internal/ads/R2;

    .line 559
    .line 560
    new-instance v13, Lcom/google/android/gms/internal/ads/h3;

    .line 561
    .line 562
    invoke-virtual {v6, v3}, Lcom/google/android/gms/internal/ads/O4;->n(Lcom/google/android/gms/internal/ads/O3;)Ljava/util/List;

    .line 563
    .line 564
    .line 565
    move-result-object v3

    .line 566
    const/4 v6, 0x1

    .line 567
    invoke-direct {v13, v6, v3}, Lcom/google/android/gms/internal/ads/h3;-><init>(ILjava/util/List;)V

    .line 568
    .line 569
    .line 570
    invoke-direct {v7, v13}, Lcom/google/android/gms/internal/ads/R2;-><init>(Lcom/google/android/gms/internal/ads/h3;)V

    .line 571
    .line 572
    .line 573
    invoke-direct {v0, v7}, Lcom/google/android/gms/internal/ads/b3;-><init>(Lcom/google/android/gms/internal/ads/M2;)V

    .line 574
    .line 575
    .line 576
    goto :goto_8

    .line 577
    :pswitch_5
    new-instance v6, Lcom/google/android/gms/internal/ads/b3;

    .line 578
    .line 579
    new-instance v7, Lcom/google/android/gms/internal/ads/J2;

    .line 580
    .line 581
    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/O3;->a()I

    .line 582
    .line 583
    .line 584
    move-result v3

    .line 585
    const/4 v13, 0x0

    .line 586
    invoke-direct {v7, v3, v0, v13}, Lcom/google/android/gms/internal/ads/J2;-><init>(ILjava/lang/String;Z)V

    .line 587
    .line 588
    .line 589
    invoke-direct {v6, v7}, Lcom/google/android/gms/internal/ads/b3;-><init>(Lcom/google/android/gms/internal/ads/M2;)V

    .line 590
    .line 591
    .line 592
    :goto_9
    move-object v0, v6

    .line 593
    goto/16 :goto_e

    .line 594
    .line 595
    :cond_17
    const/4 v13, 0x0

    .line 596
    new-instance v6, Lcom/google/android/gms/internal/ads/b3;

    .line 597
    .line 598
    new-instance v7, Lcom/google/android/gms/internal/ads/K2;

    .line 599
    .line 600
    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/O3;->a()I

    .line 601
    .line 602
    .line 603
    move-result v3

    .line 604
    const/16 v9, 0x1520

    .line 605
    .line 606
    invoke-direct {v7, v0, v3, v9}, Lcom/google/android/gms/internal/ads/K2;-><init>(Ljava/lang/String;II)V

    .line 607
    .line 608
    .line 609
    invoke-direct {v6, v7}, Lcom/google/android/gms/internal/ads/b3;-><init>(Lcom/google/android/gms/internal/ads/M2;)V

    .line 610
    .line 611
    .line 612
    goto :goto_9

    .line 613
    :goto_a
    new-instance v6, Lcom/google/android/gms/internal/ads/b3;

    .line 614
    .line 615
    new-instance v7, Lcom/google/android/gms/internal/ads/K2;

    .line 616
    .line 617
    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/O3;->a()I

    .line 618
    .line 619
    .line 620
    move-result v3

    .line 621
    const/16 v9, 0x1000

    .line 622
    .line 623
    invoke-direct {v7, v0, v3, v9}, Lcom/google/android/gms/internal/ads/K2;-><init>(Ljava/lang/String;II)V

    .line 624
    .line 625
    .line 626
    invoke-direct {v6, v7}, Lcom/google/android/gms/internal/ads/b3;-><init>(Lcom/google/android/gms/internal/ads/M2;)V

    .line 627
    .line 628
    .line 629
    goto :goto_9

    .line 630
    :goto_b
    new-instance v6, Lcom/google/android/gms/internal/ads/b3;

    .line 631
    .line 632
    new-instance v7, Lcom/google/android/gms/internal/ads/H2;

    .line 633
    .line 634
    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/O3;->a()I

    .line 635
    .line 636
    .line 637
    move-result v3

    .line 638
    const/4 v9, 0x0

    .line 639
    invoke-direct {v7, v0, v3, v9}, Lcom/google/android/gms/internal/ads/H2;-><init>(Ljava/lang/String;II)V

    .line 640
    .line 641
    .line 642
    invoke-direct {v6, v7}, Lcom/google/android/gms/internal/ads/b3;-><init>(Lcom/google/android/gms/internal/ads/M2;)V

    .line 643
    .line 644
    .line 645
    goto :goto_9

    .line 646
    :cond_18
    :goto_c
    const/4 v13, 0x0

    .line 647
    goto/16 :goto_d

    .line 648
    .line 649
    :cond_19
    const/16 v11, 0x80

    .line 650
    .line 651
    const/4 v13, 0x0

    .line 652
    new-instance v0, Lcom/google/android/gms/internal/ads/g3;

    .line 653
    .line 654
    new-instance v3, Lcom/google/android/gms/internal/ads/Qq;

    .line 655
    .line 656
    const-string v6, "application/vnd.dvb.ait"

    .line 657
    .line 658
    invoke-direct {v3, v6}, Lcom/google/android/gms/internal/ads/Qq;-><init>(Ljava/lang/String;)V

    .line 659
    .line 660
    .line 661
    invoke-direct {v0, v3}, Lcom/google/android/gms/internal/ads/g3;-><init>(Lcom/google/android/gms/internal/ads/f3;)V

    .line 662
    .line 663
    .line 664
    goto/16 :goto_e

    .line 665
    .line 666
    :cond_1a
    const/16 v11, 0x80

    .line 667
    .line 668
    const/4 v13, 0x0

    .line 669
    new-instance v6, Lcom/google/android/gms/internal/ads/b3;

    .line 670
    .line 671
    new-instance v7, Lcom/google/android/gms/internal/ads/H2;

    .line 672
    .line 673
    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/O3;->a()I

    .line 674
    .line 675
    .line 676
    move-result v3

    .line 677
    const/4 v9, 0x1

    .line 678
    invoke-direct {v7, v0, v3, v9}, Lcom/google/android/gms/internal/ads/H2;-><init>(Ljava/lang/String;II)V

    .line 679
    .line 680
    .line 681
    invoke-direct {v6, v7}, Lcom/google/android/gms/internal/ads/b3;-><init>(Lcom/google/android/gms/internal/ads/M2;)V

    .line 682
    .line 683
    .line 684
    goto :goto_9

    .line 685
    :cond_1b
    const/16 v11, 0x80

    .line 686
    .line 687
    const/4 v13, 0x0

    .line 688
    new-instance v0, Lcom/google/android/gms/internal/ads/b3;

    .line 689
    .line 690
    new-instance v6, Lcom/google/android/gms/internal/ads/L2;

    .line 691
    .line 692
    iget-object v3, v3, Lcom/google/android/gms/internal/ads/O3;->m:Ljava/lang/Object;

    .line 693
    .line 694
    check-cast v3, Ljava/util/List;

    .line 695
    .line 696
    invoke-direct {v6, v3}, Lcom/google/android/gms/internal/ads/L2;-><init>(Ljava/util/List;)V

    .line 697
    .line 698
    .line 699
    invoke-direct {v0, v6}, Lcom/google/android/gms/internal/ads/b3;-><init>(Lcom/google/android/gms/internal/ads/M2;)V

    .line 700
    .line 701
    .line 702
    goto/16 :goto_e

    .line 703
    .line 704
    :cond_1c
    const/16 v11, 0x80

    .line 705
    .line 706
    const/4 v13, 0x0

    .line 707
    new-instance v0, Lcom/google/android/gms/internal/ads/b3;

    .line 708
    .line 709
    new-instance v3, Lcom/google/android/gms/internal/ads/Y2;

    .line 710
    .line 711
    invoke-direct {v3}, Lcom/google/android/gms/internal/ads/Y2;-><init>()V

    .line 712
    .line 713
    .line 714
    invoke-direct {v0, v3}, Lcom/google/android/gms/internal/ads/b3;-><init>(Lcom/google/android/gms/internal/ads/M2;)V

    .line 715
    .line 716
    .line 717
    goto :goto_e

    .line 718
    :cond_1d
    const/16 v11, 0x80

    .line 719
    .line 720
    const/4 v13, 0x0

    .line 721
    new-instance v0, Lcom/google/android/gms/internal/ads/b3;

    .line 722
    .line 723
    new-instance v7, Lcom/google/android/gms/internal/ads/V2;

    .line 724
    .line 725
    new-instance v9, Lcom/google/android/gms/internal/ads/h3;

    .line 726
    .line 727
    invoke-virtual {v6, v3}, Lcom/google/android/gms/internal/ads/O4;->n(Lcom/google/android/gms/internal/ads/O3;)Ljava/util/List;

    .line 728
    .line 729
    .line 730
    move-result-object v3

    .line 731
    const/4 v6, 0x0

    .line 732
    invoke-direct {v9, v6, v3}, Lcom/google/android/gms/internal/ads/h3;-><init>(ILjava/util/List;)V

    .line 733
    .line 734
    .line 735
    invoke-direct {v7, v9}, Lcom/google/android/gms/internal/ads/V2;-><init>(Lcom/google/android/gms/internal/ads/h3;)V

    .line 736
    .line 737
    .line 738
    invoke-direct {v0, v7}, Lcom/google/android/gms/internal/ads/b3;-><init>(Lcom/google/android/gms/internal/ads/M2;)V

    .line 739
    .line 740
    .line 741
    goto :goto_e

    .line 742
    :cond_1e
    const/16 v11, 0x80

    .line 743
    .line 744
    const/4 v13, 0x0

    .line 745
    new-instance v0, Lcom/google/android/gms/internal/ads/b3;

    .line 746
    .line 747
    new-instance v7, Lcom/google/android/gms/internal/ads/T2;

    .line 748
    .line 749
    new-instance v9, Lcom/google/android/gms/internal/ads/h3;

    .line 750
    .line 751
    invoke-virtual {v6, v3}, Lcom/google/android/gms/internal/ads/O4;->n(Lcom/google/android/gms/internal/ads/O3;)Ljava/util/List;

    .line 752
    .line 753
    .line 754
    move-result-object v3

    .line 755
    const/4 v6, 0x0

    .line 756
    invoke-direct {v9, v6, v3}, Lcom/google/android/gms/internal/ads/h3;-><init>(ILjava/util/List;)V

    .line 757
    .line 758
    .line 759
    invoke-direct {v7, v9}, Lcom/google/android/gms/internal/ads/T2;-><init>(Lcom/google/android/gms/internal/ads/h3;)V

    .line 760
    .line 761
    .line 762
    invoke-direct {v0, v7}, Lcom/google/android/gms/internal/ads/b3;-><init>(Lcom/google/android/gms/internal/ads/M2;)V

    .line 763
    .line 764
    .line 765
    goto :goto_e

    .line 766
    :cond_1f
    const/16 v11, 0x80

    .line 767
    .line 768
    const/4 v13, 0x0

    .line 769
    new-instance v0, Lcom/google/android/gms/internal/ads/b3;

    .line 770
    .line 771
    new-instance v3, Lcom/google/android/gms/internal/ads/L2;

    .line 772
    .line 773
    invoke-direct {v3}, Lcom/google/android/gms/internal/ads/L2;-><init>()V

    .line 774
    .line 775
    .line 776
    invoke-direct {v0, v3}, Lcom/google/android/gms/internal/ads/b3;-><init>(Lcom/google/android/gms/internal/ads/M2;)V

    .line 777
    .line 778
    .line 779
    goto :goto_e

    .line 780
    :cond_20
    const/16 v11, 0x80

    .line 781
    .line 782
    const/4 v13, 0x0

    .line 783
    new-instance v6, Lcom/google/android/gms/internal/ads/b3;

    .line 784
    .line 785
    new-instance v7, Lcom/google/android/gms/internal/ads/X2;

    .line 786
    .line 787
    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/O3;->a()I

    .line 788
    .line 789
    .line 790
    move-result v3

    .line 791
    invoke-direct {v7, v0, v3}, Lcom/google/android/gms/internal/ads/X2;-><init>(Ljava/lang/String;I)V

    .line 792
    .line 793
    .line 794
    invoke-direct {v6, v7}, Lcom/google/android/gms/internal/ads/b3;-><init>(Lcom/google/android/gms/internal/ads/M2;)V

    .line 795
    .line 796
    .line 797
    goto/16 :goto_9

    .line 798
    .line 799
    :cond_21
    const/4 v10, 0x4

    .line 800
    const/16 v11, 0x80

    .line 801
    .line 802
    const/4 v12, 0x3

    .line 803
    goto/16 :goto_c

    .line 804
    .line 805
    :goto_d
    new-instance v0, Lcom/google/android/gms/internal/ads/b3;

    .line 806
    .line 807
    new-instance v7, Lcom/google/android/gms/internal/ads/O2;

    .line 808
    .line 809
    new-instance v9, Lcom/google/android/gms/internal/ads/h3;

    .line 810
    .line 811
    invoke-virtual {v6, v3}, Lcom/google/android/gms/internal/ads/O4;->n(Lcom/google/android/gms/internal/ads/O3;)Ljava/util/List;

    .line 812
    .line 813
    .line 814
    move-result-object v3

    .line 815
    const/4 v6, 0x1

    .line 816
    invoke-direct {v9, v6, v3}, Lcom/google/android/gms/internal/ads/h3;-><init>(ILjava/util/List;)V

    .line 817
    .line 818
    .line 819
    invoke-direct {v7, v9}, Lcom/google/android/gms/internal/ads/O2;-><init>(Lcom/google/android/gms/internal/ads/h3;)V

    .line 820
    .line 821
    .line 822
    invoke-direct {v0, v7}, Lcom/google/android/gms/internal/ads/b3;-><init>(Lcom/google/android/gms/internal/ads/M2;)V

    .line 823
    .line 824
    .line 825
    :goto_e
    invoke-virtual {v15, v5, v5}, Landroid/util/SparseIntArray;->put(II)V

    .line 826
    .line 827
    .line 828
    invoke-virtual {v14, v5, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 829
    .line 830
    .line 831
    goto :goto_f

    .line 832
    :cond_22
    const/4 v10, 0x4

    .line 833
    const/16 v11, 0x80

    .line 834
    .line 835
    const/4 v12, 0x3

    .line 836
    const/4 v13, 0x0

    .line 837
    :goto_f
    move-object/from16 v10, v30

    .line 838
    .line 839
    const/4 v3, 0x2

    .line 840
    const/4 v5, 0x0

    .line 841
    const/16 v7, 0x80

    .line 842
    .line 843
    const/4 v9, 0x3

    .line 844
    const/16 v11, 0xd

    .line 845
    .line 846
    const/4 v12, 0x4

    .line 847
    const/16 v13, 0xc

    .line 848
    .line 849
    move-object/from16 v0, p0

    .line 850
    .line 851
    goto/16 :goto_0

    .line 852
    .line 853
    :cond_23
    const/4 v13, 0x0

    .line 854
    invoke-virtual {v15}, Landroid/util/SparseIntArray;->size()I

    .line 855
    .line 856
    .line 857
    move-result v0

    .line 858
    const/4 v5, 0x0

    .line 859
    :goto_10
    iget-object v1, v2, Lcom/google/android/gms/internal/ads/i3;->f:Landroid/util/SparseArray;

    .line 860
    .line 861
    if-ge v5, v0, :cond_25

    .line 862
    .line 863
    invoke-virtual {v15, v5}, Landroid/util/SparseIntArray;->keyAt(I)I

    .line 864
    .line 865
    .line 866
    move-result v3

    .line 867
    invoke-virtual {v15, v5}, Landroid/util/SparseIntArray;->valueAt(I)I

    .line 868
    .line 869
    .line 870
    move-result v7

    .line 871
    const/4 v9, 0x1

    .line 872
    invoke-virtual {v6, v3, v9}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 873
    .line 874
    .line 875
    iget-object v10, v2, Lcom/google/android/gms/internal/ads/i3;->h:Landroid/util/SparseBooleanArray;

    .line 876
    .line 877
    invoke-virtual {v10, v7, v9}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 878
    .line 879
    .line 880
    invoke-virtual {v14, v5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 881
    .line 882
    .line 883
    move-result-object v9

    .line 884
    check-cast v9, Lcom/google/android/gms/internal/ads/l3;

    .line 885
    .line 886
    if-eqz v9, :cond_24

    .line 887
    .line 888
    iget-object v10, v2, Lcom/google/android/gms/internal/ads/i3;->k:Lcom/google/android/gms/internal/ads/H;

    .line 889
    .line 890
    new-instance v11, Lcom/google/android/gms/internal/ads/k3;

    .line 891
    .line 892
    const/16 v12, 0x2000

    .line 893
    .line 894
    invoke-direct {v11, v8, v3, v12}, Lcom/google/android/gms/internal/ads/k3;-><init>(III)V

    .line 895
    .line 896
    .line 897
    invoke-interface {v9, v4, v10, v11}, Lcom/google/android/gms/internal/ads/l3;->a(Lcom/google/android/gms/internal/ads/op;Lcom/google/android/gms/internal/ads/H;Lcom/google/android/gms/internal/ads/k3;)V

    .line 898
    .line 899
    .line 900
    invoke-virtual {v1, v7, v9}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 901
    .line 902
    .line 903
    :cond_24
    add-int/lit8 v5, v5, 0x1

    .line 904
    .line 905
    goto :goto_10

    .line 906
    :cond_25
    move-object/from16 v3, p0

    .line 907
    .line 908
    iget v0, v3, Lcom/google/android/gms/internal/ads/oG;->k:I

    .line 909
    .line 910
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->remove(I)V

    .line 911
    .line 912
    .line 913
    iget-object v0, v2, Lcom/google/android/gms/internal/ads/i3;->k:Lcom/google/android/gms/internal/ads/H;

    .line 914
    .line 915
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/H;->q()V

    .line 916
    .line 917
    .line 918
    const/4 v9, 0x1

    .line 919
    iput-boolean v9, v2, Lcom/google/android/gms/internal/ads/i3;->l:Z

    .line 920
    .line 921
    :goto_11
    return-void

    .line 922
    nop

    .line 923
    :pswitch_data_0
    .packed-switch 0xf
        :pswitch_5
        :pswitch_4
        :pswitch_3
    .end packed-switch

    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    :pswitch_data_1
    .packed-switch 0x86
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
.end method

.method public d(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/oG;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, [Lcom/google/android/gms/internal/ads/zD;

    .line 4
    .line 5
    aget-object p1, v0, p1

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    return p1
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

.method public declared-synchronized e(Lcom/google/android/gms/internal/ads/dq;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/oG;->n:Ljava/lang/Object;

    .line 3
    .line 4
    check-cast v0, Ljava/util/ArrayDeque;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    monitor-exit p0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    throw p1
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

.method public declared-synchronized f()V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->E5:Lcom/google/android/gms/internal/ads/r7;

    .line 3
    .line 4
    sget-object v1, LB1/r;->d:LB1/r;

    .line 5
    .line 6
    iget-object v1, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/lang/Boolean;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    sget-object v0, LA1/r;->A:LA1/r;

    .line 21
    .line 22
    iget-object v0, v0, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/wd;->d()Lcom/google/android/gms/ads/internal/util/H;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Lcom/google/android/gms/ads/internal/util/H;->y()Lcom/google/android/gms/internal/ads/sd;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-boolean v0, v0, Lcom/google/android/gms/internal/ads/sd;->j:Z

    .line 33
    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/oG;->n:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v0, Ljava/util/ArrayDeque;

    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    .line 43
    .line 44
    monitor-exit p0

    .line 45
    return-void

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    :goto_0
    :try_start_1
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/oG;->g()Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_4

    .line 53
    .line 54
    :cond_2
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/oG;->n:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v0, Ljava/util/ArrayDeque;

    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-nez v0, :cond_4

    .line 63
    .line 64
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/oG;->n:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v0, Ljava/util/ArrayDeque;

    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->pollFirst()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    check-cast v0, Lcom/google/android/gms/internal/ads/dq;

    .line 73
    .line 74
    if-eqz v0, :cond_3

    .line 75
    .line 76
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/dq;->g:Lcom/google/android/gms/internal/ads/br;

    .line 77
    .line 78
    if-eqz v1, :cond_2

    .line 79
    .line 80
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/oG;->l:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v2, Lcom/google/android/gms/internal/ads/Qq;

    .line 83
    .line 84
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/ads/Qq;->F(Lcom/google/android/gms/internal/ads/br;)Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_2

    .line 89
    .line 90
    :cond_3
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/oG;->l:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v1, Lcom/google/android/gms/internal/ads/Qq;

    .line 93
    .line 94
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/oG;->m:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v2, Lcom/google/android/gms/internal/ads/Yi;

    .line 97
    .line 98
    new-instance v3, Lcom/google/android/gms/internal/ads/Vr;

    .line 99
    .line 100
    invoke-direct {v3, v1, v2, v0}, Lcom/google/android/gms/internal/ads/Vr;-><init>(Lcom/google/android/gms/internal/ads/Qq;Lcom/google/android/gms/internal/ads/Yi;Lcom/google/android/gms/internal/ads/dq;)V

    .line 101
    .line 102
    .line 103
    iput-object v3, p0, Lcom/google/android/gms/internal/ads/oG;->o:Ljava/lang/Object;

    .line 104
    .line 105
    new-instance v1, Lcom/google/android/gms/internal/ads/oj;

    .line 106
    .line 107
    const/16 v2, 0x1a

    .line 108
    .line 109
    const/4 v4, 0x0

    .line 110
    invoke-direct {v1, p0, v0, v2, v4}, Lcom/google/android/gms/internal/ads/oj;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v3, v1}, Lcom/google/android/gms/internal/ads/Vr;->b(Lcom/google/android/gms/internal/ads/oj;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 114
    .line 115
    .line 116
    monitor-exit p0

    .line 117
    return-void

    .line 118
    :cond_4
    monitor-exit p0

    .line 119
    return-void

    .line 120
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 121
    throw v0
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

.method public declared-synchronized g()Z
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/oG;->o:Ljava/lang/Object;

    .line 3
    .line 4
    check-cast v0, Lcom/google/android/gms/internal/ads/Vr;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0

    .line 13
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    throw v0

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    goto :goto_0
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
