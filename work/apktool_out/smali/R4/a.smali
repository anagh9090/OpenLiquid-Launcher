.class public abstract LR4/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LB1/f0;

.field public static final b:LB1/f0;

.field public static final c:LB1/f0;

.field public static final d:LB1/f0;

.field public static final e:LB1/f0;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LB1/f0;

    .line 2
    .line 3
    const-string v1, "NO_DECISION"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LB1/f0;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LR4/a;->a:LB1/f0;

    .line 9
    .line 10
    new-instance v0, LB1/f0;

    .line 11
    .line 12
    const-string v1, "UNDEFINED"

    .line 13
    .line 14
    invoke-direct {v0, v1}, LB1/f0;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, LR4/a;->b:LB1/f0;

    .line 18
    .line 19
    new-instance v0, LB1/f0;

    .line 20
    .line 21
    const-string v1, "REUSABLE_CLAIMED"

    .line 22
    .line 23
    invoke-direct {v0, v1}, LB1/f0;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, LR4/a;->c:LB1/f0;

    .line 27
    .line 28
    new-instance v0, LB1/f0;

    .line 29
    .line 30
    const-string v1, "CONDITION_FALSE"

    .line 31
    .line 32
    invoke-direct {v0, v1}, LB1/f0;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, LR4/a;->d:LB1/f0;

    .line 36
    .line 37
    new-instance v0, LB1/f0;

    .line 38
    .line 39
    const-string v1, "NO_THREAD_ELEMENTS"

    .line 40
    .line 41
    invoke-direct {v0, v1}, LB1/f0;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    sput-object v0, LR4/a;->e:LB1/f0;

    .line 45
    .line 46
    return-void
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

.method public static final a(Ly4/h;Ljava/lang/Throwable;)V
    .locals 4

    .line 1
    sget-object v0, LR4/d;->a:Ljava/util/Collection;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, LQ4/b;

    .line 18
    .line 19
    :try_start_0
    invoke-virtual {v1, p1}, LQ4/b;->c(Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v1

    .line 24
    if-ne p1, v1, :cond_0

    .line 25
    .line 26
    move-object v2, p1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    new-instance v2, Ljava/lang/RuntimeException;

    .line 29
    .line 30
    const-string v3, "Exception while trying to handle coroutine exception"

    .line 31
    .line 32
    invoke-direct {v2, v3, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v2, p1}, Lcom/bumptech/glide/d;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    :goto_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Ljava/lang/Thread;->getUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-interface {v3, v1, v2}, Ljava/lang/Thread$UncaughtExceptionHandler;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    :try_start_1
    new-instance v0, LR4/e;

    .line 51
    .line 52
    invoke-direct {v0, p0}, LR4/e;-><init>(Ly4/h;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p1, v0}, Lcom/bumptech/glide/d;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 56
    .line 57
    .line 58
    :catchall_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {p0}, Ljava/lang/Thread;->getUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-interface {v0, p0, p1}, Ljava/lang/Thread$UncaughtExceptionHandler;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    return-void
    .line 70
    .line 71
    .line 72
    .line 73
.end method

.method public static final b(Ly4/h;Ljava/lang/Object;)V
    .locals 2

    .line 1
    sget-object v0, LR4/a;->e:LB1/f0;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    instance-of v0, p1, LR4/u;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    check-cast p1, LR4/u;

    .line 12
    .line 13
    iget-object p0, p1, LR4/u;->b:[LP4/a0;

    .line 14
    .line 15
    array-length v0, p0

    .line 16
    add-int/lit8 v0, v0, -0x1

    .line 17
    .line 18
    if-gez v0, :cond_1

    .line 19
    .line 20
    :goto_0
    return-void

    .line 21
    :cond_1
    aget-object p0, p0, v0

    .line 22
    .line 23
    invoke-static {v1}, LI4/d;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p1, LR4/u;->a:[Ljava/lang/Object;

    .line 27
    .line 28
    aget-object p0, p0, v0

    .line 29
    .line 30
    throw v1

    .line 31
    :cond_2
    sget-object p1, LR4/s;->n:LR4/s;

    .line 32
    .line 33
    invoke-interface {p0, v1, p1}, Ly4/h;->l(Ljava/lang/Object;LH4/p;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    const-string p1, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>"

    .line 38
    .line 39
    invoke-static {p0, p1}, LI4/d;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0}, Lk0/a;->s(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    throw v1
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

.method public static final c(Ljava/lang/Object;Ly4/c;)V
    .locals 10

    .line 1
    instance-of v0, p1, LR4/f;

    .line 2
    .line 3
    if-eqz v0, :cond_7

    .line 4
    .line 5
    check-cast p1, LR4/f;

    .line 6
    .line 7
    invoke-static {p0}, Lv4/d;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    move-object v1, p0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance v1, LP4/j;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-direct {v1, v0, v2}, LP4/j;-><init>(Ljava/lang/Throwable;Z)V

    .line 19
    .line 20
    .line 21
    :goto_0
    iget-object v0, p1, LR4/f;->n:LP4/p;

    .line 22
    .line 23
    iget-object v2, p1, LR4/f;->o:LA4/c;

    .line 24
    .line 25
    invoke-virtual {v2}, LA4/c;->getContext()Ly4/h;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, LP4/p;->y()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    iget-object v3, v2, LA4/c;->l:Ly4/h;

    .line 33
    .line 34
    const/4 v4, 0x1

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    iput-object v1, p1, LR4/f;->p:Ljava/lang/Object;

    .line 38
    .line 39
    iput v4, p1, LP4/y;->m:I

    .line 40
    .line 41
    invoke-static {v3}, LI4/d;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iget-object p0, p1, LR4/f;->n:LP4/p;

    .line 45
    .line 46
    invoke-virtual {p0, v3, p1}, LP4/p;->c(Ly4/h;Ljava/lang/Runnable;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_1
    invoke-static {}, LP4/b0;->a()LP4/E;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iget-wide v5, v0, LP4/E;->m:J

    .line 55
    .line 56
    const-wide v7, 0x100000000L

    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    cmp-long v9, v5, v7

    .line 62
    .line 63
    if-ltz v9, :cond_3

    .line 64
    .line 65
    iput-object v1, p1, LR4/f;->p:Ljava/lang/Object;

    .line 66
    .line 67
    iput v4, p1, LP4/y;->m:I

    .line 68
    .line 69
    iget-object p0, v0, LP4/E;->o:Lw4/f;

    .line 70
    .line 71
    if-nez p0, :cond_2

    .line 72
    .line 73
    new-instance p0, Lw4/f;

    .line 74
    .line 75
    invoke-direct {p0}, Lw4/f;-><init>()V

    .line 76
    .line 77
    .line 78
    iput-object p0, v0, LP4/E;->o:Lw4/f;

    .line 79
    .line 80
    :cond_2
    invoke-virtual {p0, p1}, Lw4/f;->addLast(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_3
    invoke-virtual {v0, v4}, LP4/E;->B(Z)V

    .line 85
    .line 86
    .line 87
    :try_start_0
    invoke-static {v3}, LI4/d;->b(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    sget-object v4, LP4/q;->l:LP4/q;

    .line 91
    .line 92
    invoke-interface {v3, v4}, Ly4/h;->j(Ly4/g;)Ly4/f;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    check-cast v4, LP4/M;

    .line 97
    .line 98
    if-eqz v4, :cond_4

    .line 99
    .line 100
    invoke-interface {v4}, LP4/M;->a()Z

    .line 101
    .line 102
    .line 103
    move-result v5

    .line 104
    if-nez v5, :cond_4

    .line 105
    .line 106
    check-cast v4, LP4/V;

    .line 107
    .line 108
    invoke-virtual {v4}, LP4/V;->o()Ljava/util/concurrent/CancellationException;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    invoke-virtual {p1, v1, p0}, LR4/f;->a(Ljava/lang/Object;Ljava/util/concurrent/CancellationException;)V

    .line 113
    .line 114
    .line 115
    invoke-static {p0}, Lcom/bumptech/glide/e;->s(Ljava/lang/Throwable;)Lv4/c;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    invoke-virtual {p1, p0}, LR4/f;->d(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :catchall_0
    move-exception p0

    .line 124
    goto :goto_3

    .line 125
    :cond_4
    iget-object v1, p1, LR4/f;->q:Ljava/lang/Object;

    .line 126
    .line 127
    invoke-static {v3}, LI4/d;->b(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    invoke-static {v3, v1}, LR4/a;->g(Ly4/h;Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    sget-object v4, LR4/a;->e:LB1/f0;

    .line 135
    .line 136
    if-eq v1, v4, :cond_5

    .line 137
    .line 138
    invoke-static {v2, v3}, LP4/t;->h(LA4/c;Ly4/h;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 139
    .line 140
    .line 141
    :cond_5
    :try_start_1
    invoke-virtual {v2, p0}, LA4/a;->d(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 142
    .line 143
    .line 144
    :try_start_2
    invoke-static {v3, v1}, LR4/a;->b(Ly4/h;Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    :cond_6
    :goto_1
    invoke-virtual {v0}, LP4/E;->C()Z

    .line 148
    .line 149
    .line 150
    move-result p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 151
    if-nez p0, :cond_6

    .line 152
    .line 153
    :goto_2
    invoke-virtual {v0}, LP4/E;->z()V

    .line 154
    .line 155
    .line 156
    goto :goto_4

    .line 157
    :catchall_1
    move-exception p0

    .line 158
    :try_start_3
    invoke-static {v3, v1}, LR4/a;->b(Ly4/h;Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 162
    :goto_3
    const/4 v1, 0x0

    .line 163
    :try_start_4
    invoke-virtual {p1, p0, v1}, LP4/y;->g(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 164
    .line 165
    .line 166
    goto :goto_2

    .line 167
    :goto_4
    return-void

    .line 168
    :catchall_2
    move-exception p0

    .line 169
    invoke-virtual {v0}, LP4/E;->z()V

    .line 170
    .line 171
    .line 172
    throw p0

    .line 173
    :cond_7
    invoke-interface {p1, p0}, Ly4/c;->d(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    return-void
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

.method public static final d(Ljava/lang/String;JJJ)J
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p3

    .line 4
    .line 5
    move-wide/from16 v3, p5

    .line 6
    .line 7
    const/4 v5, 0x1

    .line 8
    sget v6, LR4/r;->a:I

    .line 9
    .line 10
    :try_start_0
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v7
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    goto :goto_0

    .line 15
    :catch_0
    nop

    .line 16
    const/4 v7, 0x0

    .line 17
    :goto_0
    if-nez v7, :cond_0

    .line 18
    .line 19
    return-wide p1

    .line 20
    :cond_0
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 21
    .line 22
    .line 23
    move-result v8

    .line 24
    if-nez v8, :cond_1

    .line 25
    .line 26
    goto/16 :goto_4

    .line 27
    .line 28
    :cond_1
    const/4 v9, 0x0

    .line 29
    invoke-virtual {v7, v9}, Ljava/lang/String;->charAt(I)C

    .line 30
    .line 31
    .line 32
    move-result v10

    .line 33
    const/16 v11, 0x30

    .line 34
    .line 35
    if-ge v10, v11, :cond_2

    .line 36
    .line 37
    const/4 v11, -0x1

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    if-ne v10, v11, :cond_3

    .line 40
    .line 41
    const/4 v11, 0x0

    .line 42
    goto :goto_1

    .line 43
    :cond_3
    const/4 v11, 0x1

    .line 44
    :goto_1
    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    if-gez v11, :cond_7

    .line 50
    .line 51
    if-ne v8, v5, :cond_4

    .line 52
    .line 53
    goto :goto_4

    .line 54
    :cond_4
    const/16 v11, 0x2b

    .line 55
    .line 56
    if-eq v10, v11, :cond_6

    .line 57
    .line 58
    const/16 v9, 0x2d

    .line 59
    .line 60
    if-eq v10, v9, :cond_5

    .line 61
    .line 62
    goto :goto_4

    .line 63
    :cond_5
    const-wide/high16 v12, -0x8000000000000000L

    .line 64
    .line 65
    const/4 v9, 0x1

    .line 66
    const/4 v10, 0x1

    .line 67
    goto :goto_2

    .line 68
    :cond_6
    const/4 v9, 0x1

    .line 69
    :cond_7
    const/4 v10, 0x0

    .line 70
    :goto_2
    const-wide/16 v16, 0x0

    .line 71
    .line 72
    move-wide/from16 v5, v16

    .line 73
    .line 74
    const-wide v17, -0x38e38e38e38e38eL    # -2.772000429909333E291

    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    :goto_3
    const/4 v11, 0x1

    .line 80
    if-ge v9, v8, :cond_d

    .line 81
    .line 82
    const/16 p1, 0x1

    .line 83
    .line 84
    invoke-virtual {v7, v9}, Ljava/lang/String;->charAt(I)C

    .line 85
    .line 86
    .line 87
    move-result v11

    .line 88
    const-wide v19, -0x38e38e38e38e38eL    # -2.772000429909333E291

    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    const/16 v14, 0xa

    .line 94
    .line 95
    invoke-static {v11, v14}, Ljava/lang/Character;->digit(II)I

    .line 96
    .line 97
    .line 98
    move-result v11

    .line 99
    if-gez v11, :cond_8

    .line 100
    .line 101
    goto :goto_4

    .line 102
    :cond_8
    cmp-long v15, v5, v17

    .line 103
    .line 104
    if-gez v15, :cond_9

    .line 105
    .line 106
    cmp-long v15, v17, v19

    .line 107
    .line 108
    if-nez v15, :cond_b

    .line 109
    .line 110
    move/from16 p2, v8

    .line 111
    .line 112
    move v15, v9

    .line 113
    int-to-long v8, v14

    .line 114
    div-long v17, v12, v8

    .line 115
    .line 116
    cmp-long v8, v5, v17

    .line 117
    .line 118
    if-gez v8, :cond_a

    .line 119
    .line 120
    goto :goto_4

    .line 121
    :cond_9
    move/from16 p2, v8

    .line 122
    .line 123
    move v15, v9

    .line 124
    :cond_a
    int-to-long v8, v14

    .line 125
    mul-long v5, v5, v8

    .line 126
    .line 127
    int-to-long v8, v11

    .line 128
    add-long v21, v12, v8

    .line 129
    .line 130
    cmp-long v11, v5, v21

    .line 131
    .line 132
    if-gez v11, :cond_c

    .line 133
    .line 134
    :cond_b
    :goto_4
    const/4 v6, 0x0

    .line 135
    goto :goto_6

    .line 136
    :cond_c
    sub-long/2addr v5, v8

    .line 137
    add-int/lit8 v9, v15, 0x1

    .line 138
    .line 139
    move/from16 v8, p2

    .line 140
    .line 141
    goto :goto_3

    .line 142
    :cond_d
    if-eqz v10, :cond_e

    .line 143
    .line 144
    :goto_5
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 145
    .line 146
    .line 147
    move-result-object v6

    .line 148
    goto :goto_6

    .line 149
    :cond_e
    neg-long v5, v5

    .line 150
    goto :goto_5

    .line 151
    :goto_6
    const/16 v5, 0x27

    .line 152
    .line 153
    const-string v8, "System property \'"

    .line 154
    .line 155
    if-eqz v6, :cond_10

    .line 156
    .line 157
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 158
    .line 159
    .line 160
    move-result-wide v6

    .line 161
    cmp-long v9, v1, v6

    .line 162
    .line 163
    if-gtz v9, :cond_f

    .line 164
    .line 165
    cmp-long v9, v6, v3

    .line 166
    .line 167
    if-gtz v9, :cond_f

    .line 168
    .line 169
    return-wide v6

    .line 170
    :cond_f
    new-instance v9, Ljava/lang/IllegalStateException;

    .line 171
    .line 172
    new-instance v10, Ljava/lang/StringBuilder;

    .line 173
    .line 174
    invoke-direct {v10, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    const-string v0, "\' should be in range "

    .line 181
    .line 182
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v10, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    const-string v0, ".."

    .line 189
    .line 190
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    invoke-virtual {v10, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    const-string v0, ", but is \'"

    .line 197
    .line 198
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v10, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    invoke-direct {v9, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    throw v9

    .line 219
    :cond_10
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 220
    .line 221
    new-instance v2, Ljava/lang/StringBuilder;

    .line 222
    .line 223
    invoke-direct {v2, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    const-string v0, "\' has unrecognized value \'"

    .line 230
    .line 231
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    throw v1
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
.end method

.method public static e(Ljava/lang/String;II)I
    .locals 7

    .line 1
    and-int/lit8 p2, p2, 0x8

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const p2, 0x7fffffff

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const p2, 0x1ffffe

    .line 10
    .line 11
    .line 12
    :goto_0
    int-to-long v1, p1

    .line 13
    const/4 p1, 0x1

    .line 14
    int-to-long v3, p1

    .line 15
    int-to-long v5, p2

    .line 16
    move-object v0, p0

    .line 17
    invoke-static/range {v0 .. v6}, LR4/a;->d(Ljava/lang/String;JJJ)J

    .line 18
    .line 19
    .line 20
    move-result-wide p0

    .line 21
    long-to-int p1, p0

    .line 22
    return p1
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

.method public static final f(Ly4/h;)Ljava/lang/Object;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    sget-object v1, LR4/s;->m:LR4/s;

    .line 7
    .line 8
    invoke-interface {p0, v0, v1}, Ly4/h;->l(Ljava/lang/Object;LH4/p;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-static {p0}, LI4/d;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-object p0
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

.method public static final g(Ly4/h;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-static {p0}, LR4/a;->f(Ly4/h;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-ne p1, v0, :cond_1

    .line 13
    .line 14
    sget-object p0, LR4/a;->e:LB1/f0;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_1
    instance-of v0, p1, Ljava/lang/Integer;

    .line 18
    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    new-instance v0, LR4/u;

    .line 22
    .line 23
    check-cast p1, Ljava/lang/Number;

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    invoke-direct {v0, p0, p1}, LR4/u;-><init>(Ly4/h;I)V

    .line 30
    .line 31
    .line 32
    sget-object p1, LR4/s;->o:LR4/s;

    .line 33
    .line 34
    invoke-interface {p0, v0, p1}, Ly4/h;->l(Ljava/lang/Object;LH4/p;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :cond_2
    invoke-static {p1}, Lk0/a;->s(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    const/4 p0, 0x0

    .line 43
    throw p0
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
