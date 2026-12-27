.class public abstract Landroidx/fragment/app/F;
.super LE0/a;
.source "SourceFile"


# instance fields
.field public final b:Landroidx/fragment/app/B;

.field public final c:I

.field public d:Landroidx/fragment/app/a;

.field public e:Landroidx/fragment/app/o;

.field public f:Z


# direct methods
.method public constructor <init>(Landroidx/fragment/app/B;)V
    .locals 1

    .line 1
    invoke-direct {p0}, LE0/a;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Landroidx/fragment/app/F;->d:Landroidx/fragment/app/a;

    .line 6
    .line 7
    iput-object v0, p0, Landroidx/fragment/app/F;->e:Landroidx/fragment/app/o;

    .line 8
    .line 9
    iput-object p1, p0, Landroidx/fragment/app/F;->b:Landroidx/fragment/app/B;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput p1, p0, Landroidx/fragment/app/F;->c:I

    .line 13
    .line 14
    return-void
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
.method public final a(Landroidx/viewpager/widget/ViewPager;Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p2, Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget-object p1, p0, Landroidx/fragment/app/F;->d:Landroidx/fragment/app/a;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Landroidx/fragment/app/F;->b:Landroidx/fragment/app/B;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    new-instance v0, Landroidx/fragment/app/a;

    .line 13
    .line 14
    invoke-direct {v0, p1}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/B;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Landroidx/fragment/app/F;->d:Landroidx/fragment/app/a;

    .line 18
    .line 19
    :cond_0
    iget-object p1, p0, Landroidx/fragment/app/F;->d:Landroidx/fragment/app/a;

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    iget-object v0, p2, Landroidx/fragment/app/o;->C:Landroidx/fragment/app/B;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    iget-object v1, p1, Landroidx/fragment/app/a;->p:Landroidx/fragment/app/B;

    .line 29
    .line 30
    if-ne v0, v1, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 34
    .line 35
    new-instance v0, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    const-string v1, "Cannot detach Fragment attached to a different FragmentManager. Fragment "

    .line 38
    .line 39
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string p2, " is already attached to a FragmentManager."

    .line 50
    .line 51
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p1

    .line 62
    :cond_2
    :goto_0
    new-instance v0, Landroidx/fragment/app/I;

    .line 63
    .line 64
    const/4 v1, 0x6

    .line 65
    invoke-direct {v0, v1, p2}, Landroidx/fragment/app/I;-><init>(ILandroidx/fragment/app/o;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, v0}, Landroidx/fragment/app/a;->b(Landroidx/fragment/app/I;)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Landroidx/fragment/app/F;->e:Landroidx/fragment/app/o;

    .line 72
    .line 73
    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-eqz p1, :cond_3

    .line 78
    .line 79
    const/4 p1, 0x0

    .line 80
    iput-object p1, p0, Landroidx/fragment/app/F;->e:Landroidx/fragment/app/o;

    .line 81
    .line 82
    :cond_3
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

.method public final b()V
    .locals 7

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/F;->d:Landroidx/fragment/app/a;

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    iget-boolean v1, p0, Landroidx/fragment/app/F;->f:Z

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_4

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v3, 0x1

    .line 12
    :try_start_0
    iput-boolean v3, p0, Landroidx/fragment/app/F;->f:Z

    .line 13
    .line 14
    iget-boolean v4, v0, Landroidx/fragment/app/a;->g:Z

    .line 15
    .line 16
    if-nez v4, :cond_3

    .line 17
    .line 18
    iget-object v4, v0, Landroidx/fragment/app/a;->p:Landroidx/fragment/app/B;

    .line 19
    .line 20
    iget-object v5, v4, Landroidx/fragment/app/B;->n:Landroidx/fragment/app/p;

    .line 21
    .line 22
    if-eqz v5, :cond_2

    .line 23
    .line 24
    iget-boolean v5, v4, Landroidx/fragment/app/B;->A:Z

    .line 25
    .line 26
    if-eqz v5, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {v4, v3}, Landroidx/fragment/app/B;->s(Z)V

    .line 30
    .line 31
    .line 32
    iget-object v5, v4, Landroidx/fragment/app/B;->C:Ljava/util/ArrayList;

    .line 33
    .line 34
    iget-object v6, v4, Landroidx/fragment/app/B;->D:Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-virtual {v0, v5, v6}, Landroidx/fragment/app/a;->a(Ljava/util/ArrayList;Ljava/util/ArrayList;)Z

    .line 37
    .line 38
    .line 39
    iput-boolean v3, v4, Landroidx/fragment/app/B;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 40
    .line 41
    :try_start_1
    iget-object v0, v4, Landroidx/fragment/app/B;->C:Ljava/util/ArrayList;

    .line 42
    .line 43
    iget-object v3, v4, Landroidx/fragment/app/B;->D:Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-virtual {v4, v0, v3}, Landroidx/fragment/app/B;->J(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    .line 47
    .line 48
    :try_start_2
    invoke-virtual {v4}, Landroidx/fragment/app/B;->d()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v4}, Landroidx/fragment/app/B;->S()V

    .line 52
    .line 53
    .line 54
    iget-boolean v0, v4, Landroidx/fragment/app/B;->B:Z

    .line 55
    .line 56
    if-eqz v0, :cond_1

    .line 57
    .line 58
    iput-boolean v1, v4, Landroidx/fragment/app/B;->B:Z

    .line 59
    .line 60
    invoke-virtual {v4}, Landroidx/fragment/app/B;->R()V

    .line 61
    .line 62
    .line 63
    :cond_1
    iget-object v0, v4, Landroidx/fragment/app/B;->c:Lg2/e;

    .line 64
    .line 65
    iget-object v0, v0, Lg2/e;->m:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v0, Ljava/util/HashMap;

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-static {v2}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-interface {v0, v3}, Ljava/util/Collection;->removeAll(Ljava/util/Collection;)Z

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :catchall_0
    move-exception v0

    .line 82
    invoke-virtual {v4}, Landroidx/fragment/app/B;->d()V

    .line 83
    .line 84
    .line 85
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 86
    :cond_2
    :goto_0
    iput-boolean v1, p0, Landroidx/fragment/app/F;->f:Z

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_3
    :try_start_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 90
    .line 91
    const-string v2, "This transaction is already being added to the back stack"

    .line 92
    .line 93
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 97
    :catchall_1
    move-exception v0

    .line 98
    iput-boolean v1, p0, Landroidx/fragment/app/F;->f:Z

    .line 99
    .line 100
    throw v0

    .line 101
    :cond_4
    :goto_1
    iput-object v2, p0, Landroidx/fragment/app/F;->d:Landroidx/fragment/app/a;

    .line 102
    .line 103
    :cond_5
    return-void
    .line 104
    .line 105
    .line 106
    .line 107
.end method

.method public final e(Landroidx/viewpager/widget/ViewPager;I)Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/F;->d:Landroidx/fragment/app/a;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/fragment/app/F;->b:Landroidx/fragment/app/B;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    new-instance v0, Landroidx/fragment/app/a;

    .line 11
    .line 12
    invoke-direct {v0, v1}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/B;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Landroidx/fragment/app/F;->d:Landroidx/fragment/app/a;

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0, p2}, Landroidx/fragment/app/F;->k(I)J

    .line 18
    .line 19
    .line 20
    move-result-wide v2

    .line 21
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    new-instance v4, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    const-string v5, "android:switcher:"

    .line 28
    .line 29
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v0, ":"

    .line 36
    .line 37
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-virtual {v1, v4}, Landroidx/fragment/app/B;->w(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    const/4 v4, 0x1

    .line 52
    if-eqz v1, :cond_1

    .line 53
    .line 54
    iget-object p1, p0, Landroidx/fragment/app/F;->d:Landroidx/fragment/app/a;

    .line 55
    .line 56
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    new-instance p2, Landroidx/fragment/app/I;

    .line 60
    .line 61
    const/4 v0, 0x7

    .line 62
    invoke-direct {p2, v0, v1}, Landroidx/fragment/app/I;-><init>(ILandroidx/fragment/app/o;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, p2}, Landroidx/fragment/app/a;->b(Landroidx/fragment/app/I;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    invoke-virtual {p0, p2}, Landroidx/fragment/app/F;->j(I)Landroidx/fragment/app/o;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    iget-object p2, p0, Landroidx/fragment/app/F;->d:Landroidx/fragment/app/a;

    .line 74
    .line 75
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 76
    .line 77
    .line 78
    move-result v6

    .line 79
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    new-instance v7, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    invoke-direct {v7, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v7, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-virtual {p2, v6, v1, p1, v4}, Landroidx/fragment/app/a;->e(ILandroidx/fragment/app/o;Ljava/lang/String;I)V

    .line 102
    .line 103
    .line 104
    :goto_0
    iget-object p1, p0, Landroidx/fragment/app/F;->e:Landroidx/fragment/app/o;

    .line 105
    .line 106
    if-eq v1, p1, :cond_4

    .line 107
    .line 108
    iget-boolean p1, v1, Landroidx/fragment/app/o;->M:Z

    .line 109
    .line 110
    const/4 p2, 0x0

    .line 111
    if-eqz p1, :cond_2

    .line 112
    .line 113
    iput-boolean p2, v1, Landroidx/fragment/app/o;->M:Z

    .line 114
    .line 115
    :cond_2
    iget p1, p0, Landroidx/fragment/app/F;->c:I

    .line 116
    .line 117
    if-ne p1, v4, :cond_3

    .line 118
    .line 119
    iget-object p1, p0, Landroidx/fragment/app/F;->d:Landroidx/fragment/app/a;

    .line 120
    .line 121
    sget-object p2, Landroidx/lifecycle/m;->n:Landroidx/lifecycle/m;

    .line 122
    .line 123
    invoke-virtual {p1, v1, p2}, Landroidx/fragment/app/a;->h(Landroidx/fragment/app/o;Landroidx/lifecycle/m;)V

    .line 124
    .line 125
    .line 126
    return-object v1

    .line 127
    :cond_3
    invoke-virtual {v1, p2}, Landroidx/fragment/app/o;->S(Z)V

    .line 128
    .line 129
    .line 130
    :cond_4
    return-object v1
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

.method public final f(Landroid/view/View;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p2, Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget-object p2, p2, Landroidx/fragment/app/o;->P:Landroid/view/View;

    .line 4
    .line 5
    if-ne p2, p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    return p1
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

.method public final g(Ljava/lang/Object;)V
    .locals 6

    .line 1
    check-cast p1, Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/fragment/app/F;->e:Landroidx/fragment/app/o;

    .line 4
    .line 5
    if-eq p1, v0, :cond_7

    .line 6
    .line 7
    iget-object v1, p0, Landroidx/fragment/app/F;->b:Landroidx/fragment/app/B;

    .line 8
    .line 9
    iget v2, p0, Landroidx/fragment/app/F;->c:I

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    if-eqz v0, :cond_3

    .line 13
    .line 14
    iget-boolean v4, v0, Landroidx/fragment/app/o;->M:Z

    .line 15
    .line 16
    const/4 v5, 0x0

    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    iput-boolean v5, v0, Landroidx/fragment/app/o;->M:Z

    .line 20
    .line 21
    :cond_0
    if-ne v2, v3, :cond_2

    .line 22
    .line 23
    iget-object v0, p0, Landroidx/fragment/app/F;->d:Landroidx/fragment/app/a;

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    new-instance v0, Landroidx/fragment/app/a;

    .line 31
    .line 32
    invoke-direct {v0, v1}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/B;)V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Landroidx/fragment/app/F;->d:Landroidx/fragment/app/a;

    .line 36
    .line 37
    :cond_1
    iget-object v0, p0, Landroidx/fragment/app/F;->d:Landroidx/fragment/app/a;

    .line 38
    .line 39
    iget-object v4, p0, Landroidx/fragment/app/F;->e:Landroidx/fragment/app/o;

    .line 40
    .line 41
    sget-object v5, Landroidx/lifecycle/m;->n:Landroidx/lifecycle/m;

    .line 42
    .line 43
    invoke-virtual {v0, v4, v5}, Landroidx/fragment/app/a;->h(Landroidx/fragment/app/o;Landroidx/lifecycle/m;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    invoke-virtual {v0, v5}, Landroidx/fragment/app/o;->S(Z)V

    .line 48
    .line 49
    .line 50
    :cond_3
    :goto_0
    iget-boolean v0, p1, Landroidx/fragment/app/o;->M:Z

    .line 51
    .line 52
    if-eq v0, v3, :cond_4

    .line 53
    .line 54
    iput-boolean v3, p1, Landroidx/fragment/app/o;->M:Z

    .line 55
    .line 56
    :cond_4
    if-ne v2, v3, :cond_6

    .line 57
    .line 58
    iget-object v0, p0, Landroidx/fragment/app/F;->d:Landroidx/fragment/app/a;

    .line 59
    .line 60
    if-nez v0, :cond_5

    .line 61
    .line 62
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    new-instance v0, Landroidx/fragment/app/a;

    .line 66
    .line 67
    invoke-direct {v0, v1}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/B;)V

    .line 68
    .line 69
    .line 70
    iput-object v0, p0, Landroidx/fragment/app/F;->d:Landroidx/fragment/app/a;

    .line 71
    .line 72
    :cond_5
    iget-object v0, p0, Landroidx/fragment/app/F;->d:Landroidx/fragment/app/a;

    .line 73
    .line 74
    sget-object v1, Landroidx/lifecycle/m;->o:Landroidx/lifecycle/m;

    .line 75
    .line 76
    invoke-virtual {v0, p1, v1}, Landroidx/fragment/app/a;->h(Landroidx/fragment/app/o;Landroidx/lifecycle/m;)V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_6
    invoke-virtual {p1, v3}, Landroidx/fragment/app/o;->S(Z)V

    .line 81
    .line 82
    .line 83
    :goto_1
    iput-object p1, p0, Landroidx/fragment/app/F;->e:Landroidx/fragment/app/o;

    .line 84
    .line 85
    :cond_7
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
    .line 108
.end method

.method public final i(Landroidx/viewpager/widget/ViewPager;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, -0x1

    .line 6
    if-eq p1, v0, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 10
    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v1, "ViewPager with adapter "

    .line 14
    .line 15
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v1, " requires a view id"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p1
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public abstract j(I)Landroidx/fragment/app/o;
.end method

.method public k(I)J
    .locals 2

    .line 1
    int-to-long v0, p1

    return-wide v0
.end method
