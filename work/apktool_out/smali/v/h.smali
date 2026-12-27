.class public final Lv/h;
.super Lc2/a;
.source "SourceFile"


# instance fields
.field public o:[D

.field public p:[[D

.field public q:[D


# virtual methods
.method public final A(D[D)V
    .locals 11

    .line 1
    iget-object v0, p0, Lv/h;->o:[D

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    iget-object v2, p0, Lv/h;->p:[[D

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    aget-object v4, v2, v3

    .line 8
    .line 9
    array-length v4, v4

    .line 10
    aget-wide v5, v0, v3

    .line 11
    .line 12
    cmpg-double v7, p1, v5

    .line 13
    .line 14
    if-gtz v7, :cond_0

    .line 15
    .line 16
    :goto_0
    move-wide p1, v5

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    add-int/lit8 v5, v1, -0x1

    .line 19
    .line 20
    aget-wide v5, v0, v5

    .line 21
    .line 22
    cmpl-double v7, p1, v5

    .line 23
    .line 24
    if-ltz v7, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    :goto_1
    const/4 v5, 0x0

    .line 28
    :goto_2
    add-int/lit8 v6, v1, -0x1

    .line 29
    .line 30
    if-ge v5, v6, :cond_3

    .line 31
    .line 32
    add-int/lit8 v6, v5, 0x1

    .line 33
    .line 34
    aget-wide v7, v0, v6

    .line 35
    .line 36
    cmpg-double v9, p1, v7

    .line 37
    .line 38
    if-gtz v9, :cond_2

    .line 39
    .line 40
    aget-wide p1, v0, v5

    .line 41
    .line 42
    sub-double/2addr v7, p1

    .line 43
    :goto_3
    if-ge v3, v4, :cond_3

    .line 44
    .line 45
    aget-object p1, v2, v5

    .line 46
    .line 47
    aget-wide v0, p1, v3

    .line 48
    .line 49
    aget-object p1, v2, v6

    .line 50
    .line 51
    aget-wide v9, p1, v3

    .line 52
    .line 53
    sub-double/2addr v9, v0

    .line 54
    div-double/2addr v9, v7

    .line 55
    aput-wide v9, p3, v3

    .line 56
    .line 57
    add-int/lit8 v3, v3, 0x1

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_2
    move v5, v6

    .line 61
    goto :goto_2

    .line 62
    :cond_3
    return-void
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

.method public final B()[D
    .locals 1

    .line 1
    iget-object v0, p0, Lv/h;->o:[D

    .line 2
    .line 3
    return-object v0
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
.end method

.method public final w(D)D
    .locals 11

    .line 1
    iget-object v0, p0, Lv/h;->o:[D

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    aget-wide v3, v0, v2

    .line 6
    .line 7
    iget-object v5, p0, Lv/h;->p:[[D

    .line 8
    .line 9
    cmpg-double v6, p1, v3

    .line 10
    .line 11
    if-gtz v6, :cond_0

    .line 12
    .line 13
    aget-object v0, v5, v2

    .line 14
    .line 15
    aget-wide v1, v0, v2

    .line 16
    .line 17
    sub-double/2addr p1, v3

    .line 18
    invoke-virtual {p0, v3, v4}, Lv/h;->z(D)D

    .line 19
    .line 20
    .line 21
    move-result-wide v3

    .line 22
    :goto_0
    mul-double v3, v3, p1

    .line 23
    .line 24
    add-double/2addr v3, v1

    .line 25
    return-wide v3

    .line 26
    :cond_0
    add-int/lit8 v1, v1, -0x1

    .line 27
    .line 28
    aget-wide v3, v0, v1

    .line 29
    .line 30
    cmpl-double v6, p1, v3

    .line 31
    .line 32
    if-ltz v6, :cond_1

    .line 33
    .line 34
    aget-object v0, v5, v1

    .line 35
    .line 36
    aget-wide v1, v0, v2

    .line 37
    .line 38
    sub-double/2addr p1, v3

    .line 39
    invoke-virtual {p0, v3, v4}, Lv/h;->z(D)D

    .line 40
    .line 41
    .line 42
    move-result-wide v3

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const/4 v3, 0x0

    .line 45
    :goto_1
    if-ge v3, v1, :cond_4

    .line 46
    .line 47
    aget-wide v6, v0, v3

    .line 48
    .line 49
    cmpl-double v4, p1, v6

    .line 50
    .line 51
    if-nez v4, :cond_2

    .line 52
    .line 53
    aget-object p1, v5, v3

    .line 54
    .line 55
    aget-wide v0, p1, v2

    .line 56
    .line 57
    return-wide v0

    .line 58
    :cond_2
    add-int/lit8 v4, v3, 0x1

    .line 59
    .line 60
    aget-wide v8, v0, v4

    .line 61
    .line 62
    cmpg-double v10, p1, v8

    .line 63
    .line 64
    if-gez v10, :cond_3

    .line 65
    .line 66
    sub-double/2addr v8, v6

    .line 67
    sub-double/2addr p1, v6

    .line 68
    div-double/2addr p1, v8

    .line 69
    aget-object v0, v5, v3

    .line 70
    .line 71
    aget-wide v6, v0, v2

    .line 72
    .line 73
    aget-object v0, v5, v4

    .line 74
    .line 75
    aget-wide v1, v0, v2

    .line 76
    .line 77
    const-wide/high16 v3, 0x3ff0000000000000L    # 1.0

    .line 78
    .line 79
    sub-double/2addr v3, p1

    .line 80
    mul-double v3, v3, v6

    .line 81
    .line 82
    mul-double v1, v1, p1

    .line 83
    .line 84
    add-double/2addr v1, v3

    .line 85
    return-wide v1

    .line 86
    :cond_3
    move v3, v4

    .line 87
    goto :goto_1

    .line 88
    :cond_4
    const-wide/16 p1, 0x0

    .line 89
    .line 90
    return-wide p1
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

.method public final x(D[D)V
    .locals 14

    .line 1
    iget-object v0, p0, Lv/h;->o:[D

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    iget-object v2, p0, Lv/h;->p:[[D

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    aget-object v4, v2, v3

    .line 8
    .line 9
    array-length v4, v4

    .line 10
    aget-wide v5, v0, v3

    .line 11
    .line 12
    iget-object v7, p0, Lv/h;->q:[D

    .line 13
    .line 14
    cmpg-double v8, p1, v5

    .line 15
    .line 16
    if-gtz v8, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, v5, v6, v7}, Lv/h;->A(D[D)V

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    :goto_0
    if-ge v1, v4, :cond_4

    .line 23
    .line 24
    aget-object v5, v2, v3

    .line 25
    .line 26
    aget-wide v8, v5, v1

    .line 27
    .line 28
    aget-wide v5, v0, v3

    .line 29
    .line 30
    sub-double v5, p1, v5

    .line 31
    .line 32
    aget-wide v10, v7, v1

    .line 33
    .line 34
    mul-double v5, v5, v10

    .line 35
    .line 36
    add-double/2addr v5, v8

    .line 37
    aput-wide v5, p3, v1

    .line 38
    .line 39
    add-int/lit8 v1, v1, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    add-int/lit8 v5, v1, -0x1

    .line 43
    .line 44
    aget-wide v8, v0, v5

    .line 45
    .line 46
    cmpl-double v6, p1, v8

    .line 47
    .line 48
    if-ltz v6, :cond_1

    .line 49
    .line 50
    invoke-virtual {p0, v8, v9, v7}, Lv/h;->A(D[D)V

    .line 51
    .line 52
    .line 53
    :goto_1
    if-ge v3, v4, :cond_4

    .line 54
    .line 55
    aget-object v1, v2, v5

    .line 56
    .line 57
    aget-wide v8, v1, v3

    .line 58
    .line 59
    aget-wide v10, v0, v5

    .line 60
    .line 61
    sub-double v10, p1, v10

    .line 62
    .line 63
    aget-wide v12, v7, v3

    .line 64
    .line 65
    mul-double v10, v10, v12

    .line 66
    .line 67
    add-double/2addr v10, v8

    .line 68
    aput-wide v10, p3, v3

    .line 69
    .line 70
    add-int/lit8 v3, v3, 0x1

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_1
    const/4 v5, 0x0

    .line 74
    :goto_2
    add-int/lit8 v6, v1, -0x1

    .line 75
    .line 76
    if-ge v5, v6, :cond_4

    .line 77
    .line 78
    aget-wide v6, v0, v5

    .line 79
    .line 80
    cmpl-double v8, p1, v6

    .line 81
    .line 82
    if-nez v8, :cond_2

    .line 83
    .line 84
    const/4 v6, 0x0

    .line 85
    :goto_3
    if-ge v6, v4, :cond_2

    .line 86
    .line 87
    aget-object v7, v2, v5

    .line 88
    .line 89
    aget-wide v8, v7, v6

    .line 90
    .line 91
    aput-wide v8, p3, v6

    .line 92
    .line 93
    add-int/lit8 v6, v6, 0x1

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_2
    add-int/lit8 v6, v5, 0x1

    .line 97
    .line 98
    aget-wide v7, v0, v6

    .line 99
    .line 100
    cmpg-double v9, p1, v7

    .line 101
    .line 102
    if-gez v9, :cond_3

    .line 103
    .line 104
    aget-wide v9, v0, v5

    .line 105
    .line 106
    sub-double/2addr v7, v9

    .line 107
    sub-double v0, p1, v9

    .line 108
    .line 109
    div-double/2addr v0, v7

    .line 110
    :goto_4
    if-ge v3, v4, :cond_4

    .line 111
    .line 112
    aget-object v7, v2, v5

    .line 113
    .line 114
    aget-wide v8, v7, v3

    .line 115
    .line 116
    aget-object v7, v2, v6

    .line 117
    .line 118
    aget-wide v10, v7, v3

    .line 119
    .line 120
    const-wide/high16 v12, 0x3ff0000000000000L    # 1.0

    .line 121
    .line 122
    sub-double/2addr v12, v0

    .line 123
    mul-double v12, v12, v8

    .line 124
    .line 125
    mul-double v10, v10, v0

    .line 126
    .line 127
    add-double/2addr v10, v12

    .line 128
    aput-wide v10, p3, v3

    .line 129
    .line 130
    add-int/lit8 v3, v3, 0x1

    .line 131
    .line 132
    goto :goto_4

    .line 133
    :cond_3
    move v5, v6

    .line 134
    goto :goto_2

    .line 135
    :cond_4
    return-void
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

.method public final y(D[F)V
    .locals 14

    .line 1
    iget-object v0, p0, Lv/h;->o:[D

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    iget-object v2, p0, Lv/h;->p:[[D

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    aget-object v4, v2, v3

    .line 8
    .line 9
    array-length v4, v4

    .line 10
    aget-wide v5, v0, v3

    .line 11
    .line 12
    iget-object v7, p0, Lv/h;->q:[D

    .line 13
    .line 14
    cmpg-double v8, p1, v5

    .line 15
    .line 16
    if-gtz v8, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, v5, v6, v7}, Lv/h;->A(D[D)V

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    :goto_0
    if-ge v1, v4, :cond_4

    .line 23
    .line 24
    aget-object v5, v2, v3

    .line 25
    .line 26
    aget-wide v8, v5, v1

    .line 27
    .line 28
    aget-wide v5, v0, v3

    .line 29
    .line 30
    sub-double v5, p1, v5

    .line 31
    .line 32
    aget-wide v10, v7, v1

    .line 33
    .line 34
    mul-double v5, v5, v10

    .line 35
    .line 36
    add-double/2addr v5, v8

    .line 37
    double-to-float v5, v5

    .line 38
    aput v5, p3, v1

    .line 39
    .line 40
    add-int/lit8 v1, v1, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    add-int/lit8 v5, v1, -0x1

    .line 44
    .line 45
    aget-wide v8, v0, v5

    .line 46
    .line 47
    cmpl-double v6, p1, v8

    .line 48
    .line 49
    if-ltz v6, :cond_1

    .line 50
    .line 51
    invoke-virtual {p0, v8, v9, v7}, Lv/h;->A(D[D)V

    .line 52
    .line 53
    .line 54
    :goto_1
    if-ge v3, v4, :cond_4

    .line 55
    .line 56
    aget-object v1, v2, v5

    .line 57
    .line 58
    aget-wide v8, v1, v3

    .line 59
    .line 60
    aget-wide v10, v0, v5

    .line 61
    .line 62
    sub-double v10, p1, v10

    .line 63
    .line 64
    aget-wide v12, v7, v3

    .line 65
    .line 66
    mul-double v10, v10, v12

    .line 67
    .line 68
    add-double/2addr v10, v8

    .line 69
    double-to-float v1, v10

    .line 70
    aput v1, p3, v3

    .line 71
    .line 72
    add-int/lit8 v3, v3, 0x1

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_1
    const/4 v5, 0x0

    .line 76
    :goto_2
    add-int/lit8 v6, v1, -0x1

    .line 77
    .line 78
    if-ge v5, v6, :cond_4

    .line 79
    .line 80
    aget-wide v6, v0, v5

    .line 81
    .line 82
    cmpl-double v8, p1, v6

    .line 83
    .line 84
    if-nez v8, :cond_2

    .line 85
    .line 86
    const/4 v6, 0x0

    .line 87
    :goto_3
    if-ge v6, v4, :cond_2

    .line 88
    .line 89
    aget-object v7, v2, v5

    .line 90
    .line 91
    aget-wide v8, v7, v6

    .line 92
    .line 93
    double-to-float v7, v8

    .line 94
    aput v7, p3, v6

    .line 95
    .line 96
    add-int/lit8 v6, v6, 0x1

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_2
    add-int/lit8 v6, v5, 0x1

    .line 100
    .line 101
    aget-wide v7, v0, v6

    .line 102
    .line 103
    cmpg-double v9, p1, v7

    .line 104
    .line 105
    if-gez v9, :cond_3

    .line 106
    .line 107
    aget-wide v9, v0, v5

    .line 108
    .line 109
    sub-double/2addr v7, v9

    .line 110
    sub-double v0, p1, v9

    .line 111
    .line 112
    div-double/2addr v0, v7

    .line 113
    :goto_4
    if-ge v3, v4, :cond_4

    .line 114
    .line 115
    aget-object v7, v2, v5

    .line 116
    .line 117
    aget-wide v8, v7, v3

    .line 118
    .line 119
    aget-object v7, v2, v6

    .line 120
    .line 121
    aget-wide v10, v7, v3

    .line 122
    .line 123
    const-wide/high16 v12, 0x3ff0000000000000L    # 1.0

    .line 124
    .line 125
    sub-double/2addr v12, v0

    .line 126
    mul-double v12, v12, v8

    .line 127
    .line 128
    mul-double v10, v10, v0

    .line 129
    .line 130
    add-double/2addr v10, v12

    .line 131
    double-to-float v7, v10

    .line 132
    aput v7, p3, v3

    .line 133
    .line 134
    add-int/lit8 v3, v3, 0x1

    .line 135
    .line 136
    goto :goto_4

    .line 137
    :cond_3
    move v5, v6

    .line 138
    goto :goto_2

    .line 139
    :cond_4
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

.method public final z(D)D
    .locals 8

    .line 1
    iget-object v0, p0, Lv/h;->o:[D

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    aget-wide v3, v0, v2

    .line 6
    .line 7
    cmpg-double v5, p1, v3

    .line 8
    .line 9
    if-gez v5, :cond_0

    .line 10
    .line 11
    :goto_0
    move-wide p1, v3

    .line 12
    goto :goto_1

    .line 13
    :cond_0
    add-int/lit8 v3, v1, -0x1

    .line 14
    .line 15
    aget-wide v3, v0, v3

    .line 16
    .line 17
    cmpl-double v5, p1, v3

    .line 18
    .line 19
    if-ltz v5, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    :goto_1
    const/4 v3, 0x0

    .line 23
    :goto_2
    add-int/lit8 v4, v1, -0x1

    .line 24
    .line 25
    if-ge v3, v4, :cond_3

    .line 26
    .line 27
    add-int/lit8 v4, v3, 0x1

    .line 28
    .line 29
    aget-wide v5, v0, v4

    .line 30
    .line 31
    cmpg-double v7, p1, v5

    .line 32
    .line 33
    if-gtz v7, :cond_2

    .line 34
    .line 35
    aget-wide p1, v0, v3

    .line 36
    .line 37
    sub-double/2addr v5, p1

    .line 38
    iget-object p1, p0, Lv/h;->p:[[D

    .line 39
    .line 40
    aget-object p2, p1, v3

    .line 41
    .line 42
    aget-wide v0, p2, v2

    .line 43
    .line 44
    aget-object p1, p1, v4

    .line 45
    .line 46
    aget-wide v2, p1, v2

    .line 47
    .line 48
    sub-double/2addr v2, v0

    .line 49
    div-double/2addr v2, v5

    .line 50
    return-wide v2

    .line 51
    :cond_2
    move v3, v4

    .line 52
    goto :goto_2

    .line 53
    :cond_3
    const-wide/16 p1, 0x0

    .line 54
    .line 55
    return-wide p1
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
