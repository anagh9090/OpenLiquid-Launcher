.class public abstract Lcom/google/android/gms/internal/ads/iF;
.super Lcom/google/android/gms/internal/ads/dF;
.source "SourceFile"


# instance fields
.field public final h:Ljava/util/HashMap;

.field public i:Landroid/os/Handler;

.field public j:Lcom/google/android/gms/internal/ads/tG;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/android/gms/internal/ads/dF;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/iF;->h:Ljava/util/HashMap;

    .line 10
    .line 11
    return-void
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


# virtual methods
.method public final f()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/iF;->h:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/google/android/gms/internal/ads/hF;

    .line 22
    .line 23
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/hF;->a:Lcom/google/android/gms/internal/ads/dF;

    .line 24
    .line 25
    iget-object v1, v1, Lcom/google/android/gms/internal/ads/hF;->b:Lcom/google/android/gms/internal/ads/gF;

    .line 26
    .line 27
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/ads/dF;->e(Lcom/google/android/gms/internal/ads/xF;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
    .line 32
    .line 33
.end method

.method public final h()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/iF;->h:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/google/android/gms/internal/ads/hF;

    .line 22
    .line 23
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/hF;->a:Lcom/google/android/gms/internal/ads/dF;

    .line 24
    .line 25
    iget-object v1, v1, Lcom/google/android/gms/internal/ads/hF;->b:Lcom/google/android/gms/internal/ads/gF;

    .line 26
    .line 27
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/ads/dF;->g(Lcom/google/android/gms/internal/ads/xF;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
    .line 32
    .line 33
.end method

.method public m()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/iF;->h:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lcom/google/android/gms/internal/ads/hF;

    .line 22
    .line 23
    iget-object v3, v2, Lcom/google/android/gms/internal/ads/hF;->a:Lcom/google/android/gms/internal/ads/dF;

    .line 24
    .line 25
    iget-object v4, v2, Lcom/google/android/gms/internal/ads/hF;->b:Lcom/google/android/gms/internal/ads/gF;

    .line 26
    .line 27
    invoke-virtual {v3, v4}, Lcom/google/android/gms/internal/ads/dF;->l(Lcom/google/android/gms/internal/ads/xF;)V

    .line 28
    .line 29
    .line 30
    iget-object v3, v2, Lcom/google/android/gms/internal/ads/hF;->c:Landroidx/work/impl/constraints/trackers/h;

    .line 31
    .line 32
    iget-object v2, v2, Lcom/google/android/gms/internal/ads/hF;->a:Lcom/google/android/gms/internal/ads/dF;

    .line 33
    .line 34
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/ads/dF;->o(Lcom/google/android/gms/internal/ads/AF;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/ads/dF;->n(Lcom/google/android/gms/internal/ads/CE;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 42
    .line 43
    .line 44
    return-void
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
.end method

.method public abstract s(Ljava/lang/Integer;Lcom/google/android/gms/internal/ads/dF;Lcom/google/android/gms/internal/ads/ce;)V
.end method

.method public final t(Ljava/lang/Integer;Lcom/google/android/gms/internal/ads/dF;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/iF;->h:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    xor-int/lit8 v1, v1, 0x1

    .line 8
    .line 9
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/K;->M(Z)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lcom/google/android/gms/internal/ads/gF;

    .line 13
    .line 14
    invoke-direct {v1, p0, p1}, Lcom/google/android/gms/internal/ads/gF;-><init>(Lcom/google/android/gms/internal/ads/iF;Ljava/lang/Integer;)V

    .line 15
    .line 16
    .line 17
    new-instance v2, Landroidx/work/impl/constraints/trackers/h;

    .line 18
    .line 19
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p0, v2, Landroidx/work/impl/constraints/trackers/h;->n:Ljava/lang/Object;

    .line 23
    .line 24
    new-instance v3, Lcom/google/android/gms/internal/ads/oy;

    .line 25
    .line 26
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/dF;->c:Lcom/google/android/gms/internal/ads/oy;

    .line 27
    .line 28
    iget-object v4, v4, Lcom/google/android/gms/internal/ads/oy;->l:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v4, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 31
    .line 32
    const/4 v5, 0x0

    .line 33
    invoke-direct {v3, v4, v5}, Lcom/google/android/gms/internal/ads/oy;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iput-object v3, v2, Landroidx/work/impl/constraints/trackers/h;->l:Ljava/lang/Object;

    .line 37
    .line 38
    new-instance v3, Lcom/google/android/gms/internal/ads/es;

    .line 39
    .line 40
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/dF;->d:Lcom/google/android/gms/internal/ads/es;

    .line 41
    .line 42
    iget-object v4, v4, Lcom/google/android/gms/internal/ads/es;->l:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v4, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 45
    .line 46
    invoke-direct {v3, v4, v5}, Lcom/google/android/gms/internal/ads/es;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;Lcom/google/android/gms/internal/ads/wF;)V

    .line 47
    .line 48
    .line 49
    iput-object v3, v2, Landroidx/work/impl/constraints/trackers/h;->m:Ljava/lang/Object;

    .line 50
    .line 51
    iput-object p1, v2, Landroidx/work/impl/constraints/trackers/h;->k:Ljava/lang/Object;

    .line 52
    .line 53
    new-instance v3, Lcom/google/android/gms/internal/ads/hF;

    .line 54
    .line 55
    invoke-direct {v3, p2, v1, v2}, Lcom/google/android/gms/internal/ads/hF;-><init>(Lcom/google/android/gms/internal/ads/dF;Lcom/google/android/gms/internal/ads/gF;Landroidx/work/impl/constraints/trackers/h;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, p1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/iF;->i:Landroid/os/Handler;

    .line 62
    .line 63
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    iget-object v0, p2, Lcom/google/android/gms/internal/ads/dF;->c:Lcom/google/android/gms/internal/ads/oy;

    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    new-instance v3, Lcom/google/android/gms/internal/ads/zF;

    .line 72
    .line 73
    invoke-direct {v3, p1, v2}, Lcom/google/android/gms/internal/ads/zF;-><init>(Landroid/os/Handler;Lcom/google/android/gms/internal/ads/AF;)V

    .line 74
    .line 75
    .line 76
    iget-object p1, v0, Lcom/google/android/gms/internal/ads/oy;->l:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast p1, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 79
    .line 80
    invoke-virtual {p1, v3}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/iF;->i:Landroid/os/Handler;

    .line 84
    .line 85
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    iget-object p1, p2, Lcom/google/android/gms/internal/ads/dF;->d:Lcom/google/android/gms/internal/ads/es;

    .line 89
    .line 90
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    new-instance v0, Lcom/google/android/gms/internal/ads/BE;

    .line 94
    .line 95
    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/ads/BE;-><init>(Lcom/google/android/gms/internal/ads/CE;)V

    .line 96
    .line 97
    .line 98
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/es;->l:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast p1, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 101
    .line 102
    invoke-virtual {p1, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/iF;->j:Lcom/google/android/gms/internal/ads/tG;

    .line 106
    .line 107
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/dF;->g:Lcom/google/android/gms/internal/ads/OD;

    .line 108
    .line 109
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/K;->w(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p2, v1, p1, v0}, Lcom/google/android/gms/internal/ads/dF;->i(Lcom/google/android/gms/internal/ads/xF;Lcom/google/android/gms/internal/ads/tG;Lcom/google/android/gms/internal/ads/OD;)V

    .line 113
    .line 114
    .line 115
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/dF;->b:Ljava/util/HashSet;

    .line 116
    .line 117
    invoke-virtual {p1}, Ljava/util/HashSet;->isEmpty()Z

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    if-eqz p1, :cond_0

    .line 122
    .line 123
    invoke-virtual {p2, v1}, Lcom/google/android/gms/internal/ads/dF;->e(Lcom/google/android/gms/internal/ads/xF;)V

    .line 124
    .line 125
    .line 126
    :cond_0
    return-void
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

.method public u(Ljava/lang/Integer;)V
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
.end method

.method public v(Ljava/lang/Integer;J)V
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
.end method

.method public abstract w(Ljava/lang/Integer;Lcom/google/android/gms/internal/ads/wF;)Lcom/google/android/gms/internal/ads/wF;
.end method
