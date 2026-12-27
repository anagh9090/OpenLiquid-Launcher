.class public final LX/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final l:LX/c;

.field public static final m:LX/c;

.field public static final n:LX/c;

.field public static final o:LX/c;

.field public static final p:LX/c;

.field public static final q:LX/c;

.field public static final r:LX/c;

.field public static final s:LX/c;


# instance fields
.field public a:F

.field public b:F

.field public final c:Ljava/lang/Object;

.field public final d:Lcom/bumptech/glide/e;

.field public e:Z

.field public f:J

.field public g:F

.field public final h:Ljava/util/ArrayList;

.field public final i:Ljava/util/ArrayList;

.field public j:LX/f;

.field public k:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LX/c;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, LX/c;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LX/e;->l:LX/c;

    .line 8
    .line 9
    new-instance v0, LX/c;

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    invoke-direct {v0, v1}, LX/c;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, LX/e;->m:LX/c;

    .line 16
    .line 17
    new-instance v0, LX/c;

    .line 18
    .line 19
    const/4 v1, 0x3

    .line 20
    invoke-direct {v0, v1}, LX/c;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, LX/e;->n:LX/c;

    .line 24
    .line 25
    new-instance v0, LX/c;

    .line 26
    .line 27
    const/4 v1, 0x4

    .line 28
    invoke-direct {v0, v1}, LX/c;-><init>(I)V

    .line 29
    .line 30
    .line 31
    sput-object v0, LX/e;->o:LX/c;

    .line 32
    .line 33
    new-instance v0, LX/c;

    .line 34
    .line 35
    const/4 v1, 0x5

    .line 36
    invoke-direct {v0, v1}, LX/c;-><init>(I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, LX/e;->p:LX/c;

    .line 40
    .line 41
    new-instance v0, LX/c;

    .line 42
    .line 43
    const/4 v1, 0x6

    .line 44
    invoke-direct {v0, v1}, LX/c;-><init>(I)V

    .line 45
    .line 46
    .line 47
    sput-object v0, LX/e;->q:LX/c;

    .line 48
    .line 49
    new-instance v0, LX/c;

    .line 50
    .line 51
    const/4 v1, 0x7

    .line 52
    invoke-direct {v0, v1}, LX/c;-><init>(I)V

    .line 53
    .line 54
    .line 55
    sput-object v0, LX/e;->r:LX/c;

    .line 56
    .line 57
    new-instance v0, LX/c;

    .line 58
    .line 59
    const/4 v1, 0x0

    .line 60
    invoke-direct {v0, v1}, LX/c;-><init>(I)V

    .line 61
    .line 62
    .line 63
    sput-object v0, LX/e;->s:LX/c;

    .line 64
    .line 65
    return-void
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

.method public constructor <init>(Ljava/lang/Object;Lcom/bumptech/glide/e;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, LX/e;->a:F

    .line 6
    .line 7
    const v0, 0x7f7fffff    # Float.MAX_VALUE

    .line 8
    .line 9
    .line 10
    iput v0, p0, LX/e;->b:F

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    iput-boolean v1, p0, LX/e;->e:Z

    .line 14
    .line 15
    const-wide/16 v1, 0x0

    .line 16
    .line 17
    iput-wide v1, p0, LX/e;->f:J

    .line 18
    .line 19
    new-instance v1, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v1, p0, LX/e;->h:Ljava/util/ArrayList;

    .line 25
    .line 26
    new-instance v1, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v1, p0, LX/e;->i:Ljava/util/ArrayList;

    .line 32
    .line 33
    iput-object p1, p0, LX/e;->c:Ljava/lang/Object;

    .line 34
    .line 35
    iput-object p2, p0, LX/e;->d:Lcom/bumptech/glide/e;

    .line 36
    .line 37
    sget-object p1, LX/e;->p:LX/c;

    .line 38
    .line 39
    if-eq p2, p1, :cond_4

    .line 40
    .line 41
    sget-object p1, LX/e;->q:LX/c;

    .line 42
    .line 43
    if-eq p2, p1, :cond_4

    .line 44
    .line 45
    sget-object p1, LX/e;->r:LX/c;

    .line 46
    .line 47
    if-ne p2, p1, :cond_0

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_0
    sget-object p1, LX/e;->s:LX/c;

    .line 51
    .line 52
    const/high16 v1, 0x3b800000    # 0.00390625f

    .line 53
    .line 54
    if-ne p2, p1, :cond_1

    .line 55
    .line 56
    iput v1, p0, LX/e;->g:F

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_1
    sget-object p1, LX/e;->n:LX/c;

    .line 60
    .line 61
    if-eq p2, p1, :cond_3

    .line 62
    .line 63
    sget-object p1, LX/e;->o:LX/c;

    .line 64
    .line 65
    if-ne p2, p1, :cond_2

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    const/high16 p1, 0x3f800000    # 1.0f

    .line 69
    .line 70
    iput p1, p0, LX/e;->g:F

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_3
    :goto_0
    iput v1, p0, LX/e;->g:F

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_4
    :goto_1
    const p1, 0x3dcccccd    # 0.1f

    .line 77
    .line 78
    .line 79
    iput p1, p0, LX/e;->g:F

    .line 80
    .line 81
    :goto_2
    const/4 p1, 0x0

    .line 82
    iput-object p1, p0, LX/e;->j:LX/f;

    .line 83
    .line 84
    iput v0, p0, LX/e;->k:F

    .line 85
    .line 86
    return-void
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


# virtual methods
.method public final a(F)V
    .locals 3

    .line 1
    iget-boolean v0, p0, LX/e;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iput p1, p0, LX/e;->k:F

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, LX/e;->j:LX/f;

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    new-instance v0, LX/f;

    .line 13
    .line 14
    invoke-direct {v0, p1}, LX/f;-><init>(F)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LX/e;->j:LX/f;

    .line 18
    .line 19
    :cond_1
    iget-object v0, p0, LX/e;->j:LX/f;

    .line 20
    .line 21
    float-to-double v1, p1

    .line 22
    iput-wide v1, v0, LX/f;->i:D

    .line 23
    .line 24
    invoke-virtual {p0}, LX/e;->e()V

    .line 25
    .line 26
    .line 27
    return-void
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

.method public final b()V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-ne v0, v1, :cond_1

    .line 10
    .line 11
    iget-boolean v0, p0, LX/e;->e:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    invoke-virtual {p0, v0}, LX/e;->c(Z)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void

    .line 20
    :cond_1
    new-instance v0, Landroid/util/AndroidRuntimeException;

    .line 21
    .line 22
    const-string v1, "Animations may only be canceled on the main thread"

    .line 23
    .line 24
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw v0
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final c(Z)V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iput-boolean v1, p0, LX/e;->e:Z

    .line 4
    .line 5
    sget-object v2, LX/b;->f:Ljava/lang/ThreadLocal;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    if-nez v3, :cond_0

    .line 12
    .line 13
    new-instance v3, LX/b;

    .line 14
    .line 15
    invoke-direct {v3}, LX/b;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2, v3}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-virtual {v2}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, LX/b;

    .line 26
    .line 27
    iget-object v3, v2, LX/b;->a:Lr/j;

    .line 28
    .line 29
    invoke-virtual {v3, p0}, Lr/j;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    iget-object v3, v2, LX/b;->b:Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-virtual {v3, p0}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-ltz v4, :cond_1

    .line 39
    .line 40
    const/4 v5, 0x0

    .line 41
    invoke-virtual {v3, v4, v5}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    iput-boolean v0, v2, LX/b;->e:Z

    .line 45
    .line 46
    :cond_1
    const-wide/16 v2, 0x0

    .line 47
    .line 48
    iput-wide v2, p0, LX/e;->f:J

    .line 49
    .line 50
    const/4 v2, 0x0

    .line 51
    :goto_0
    iget-object v3, p0, LX/e;->h:Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-ge v2, v4, :cond_b

    .line 58
    .line 59
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    if-eqz v4, :cond_a

    .line 64
    .line 65
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    check-cast v3, Lw3/U;

    .line 70
    .line 71
    iget v4, v3, Lw3/U;->a:I

    .line 72
    .line 73
    packed-switch v4, :pswitch_data_0

    .line 74
    .line 75
    .line 76
    if-nez p1, :cond_6

    .line 77
    .line 78
    iget-object v3, v3, Lw3/U;->b:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v3, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 81
    .line 82
    iget-object v4, v3, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->a1:Ljava/lang/Integer;

    .line 83
    .line 84
    const/4 v5, 0x0

    .line 85
    if-nez v4, :cond_2

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_2
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    if-nez v4, :cond_4

    .line 93
    .line 94
    invoke-virtual {v3}, Landroid/view/View;->getTranslationX()F

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    cmpg-float v4, v4, v5

    .line 99
    .line 100
    if-nez v4, :cond_3

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_3
    invoke-virtual {v3, v5}, Landroid/view/View;->setTranslationX(F)V

    .line 104
    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_4
    :goto_1
    invoke-virtual {v3}, Landroid/view/View;->getTranslationY()F

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    cmpg-float v4, v4, v5

    .line 112
    .line 113
    if-nez v4, :cond_5

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_5
    invoke-virtual {v3, v5}, Landroid/view/View;->setTranslationY(F)V

    .line 117
    .line 118
    .line 119
    :goto_2
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->J0()V

    .line 120
    .line 121
    .line 122
    iget-object v3, v3, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->W0:Lz3/b;

    .line 123
    .line 124
    if-eqz v3, :cond_a

    .line 125
    .line 126
    invoke-interface {v3}, Lz3/b;->n()V

    .line 127
    .line 128
    .line 129
    goto :goto_3

    .line 130
    :cond_6
    sget v3, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->u1:I

    .line 131
    .line 132
    goto :goto_3

    .line 133
    :pswitch_0
    iget-object v3, v3, Lw3/U;->b:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v3, Lw3/W;

    .line 136
    .line 137
    if-nez p1, :cond_9

    .line 138
    .line 139
    iget-object v4, v3, Lw3/W;->m:Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 140
    .line 141
    if-eqz v4, :cond_a

    .line 142
    .line 143
    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    .line 144
    .line 145
    .line 146
    move-result v4

    .line 147
    if-nez v4, :cond_a

    .line 148
    .line 149
    iget-object v3, v3, Lw3/W;->m:Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 150
    .line 151
    iget-object v4, v3, Lcom/anagh/openliquid/searchview/SearchViewLayout;->k:LL3/f;

    .line 152
    .line 153
    sget-object v5, LL3/f;->n:LL3/f;

    .line 154
    .line 155
    if-ne v4, v5, :cond_7

    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_7
    sget-boolean v4, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 159
    .line 160
    if-eqz v4, :cond_8

    .line 161
    .line 162
    iget-object v4, v3, Lcom/anagh/openliquid/searchview/SearchViewLayout;->s:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 163
    .line 164
    if-eqz v4, :cond_8

    .line 165
    .line 166
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 167
    .line 168
    .line 169
    :cond_8
    invoke-virtual {v3, v0}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->N(Z)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v3, v1}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->M(Z)V

    .line 173
    .line 174
    .line 175
    goto :goto_3

    .line 176
    :cond_9
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 177
    .line 178
    .line 179
    :cond_a
    :goto_3
    add-int/2addr v2, v0

    .line 180
    goto/16 :goto_0

    .line 181
    .line 182
    :cond_b
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 183
    .line 184
    .line 185
    move-result p1

    .line 186
    sub-int/2addr p1, v0

    .line 187
    :goto_4
    if-ltz p1, :cond_d

    .line 188
    .line 189
    invoke-virtual {v3, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    if-nez v0, :cond_c

    .line 194
    .line 195
    invoke-virtual {v3, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    :cond_c
    add-int/lit8 p1, p1, -0x1

    .line 199
    .line 200
    goto :goto_4

    .line 201
    :cond_d
    return-void

    .line 202
    nop

    .line 203
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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

.method public final d(F)V
    .locals 2

    .line 1
    iget-object v0, p0, LX/e;->d:Lcom/bumptech/glide/e;

    .line 2
    .line 3
    iget-object v1, p0, LX/e;->c:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Lcom/bumptech/glide/e;->U(Ljava/lang/Object;F)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    :goto_0
    iget-object v0, p0, LX/e;->i:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-ge p1, v1, :cond_2

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Ly3/a;

    .line 28
    .line 29
    iget-object v0, v0, Ly3/a;->a:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 30
    .line 31
    iget-object v1, v0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->a1:Ljava/lang/Integer;

    .line 32
    .line 33
    if-nez v1, :cond_0

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    :goto_1
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->J0()V

    .line 41
    .line 42
    .line 43
    iget-object v0, v0, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->W0:Lz3/b;

    .line 44
    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    invoke-interface {v0}, Lz3/b;->n()V

    .line 48
    .line 49
    .line 50
    :cond_1
    add-int/lit8 p1, p1, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    add-int/lit8 p1, p1, -0x1

    .line 58
    .line 59
    :goto_2
    if-ltz p1, :cond_4

    .line 60
    .line 61
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    if-nez v1, :cond_3

    .line 66
    .line 67
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    :cond_3
    add-int/lit8 p1, p1, -0x1

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_4
    return-void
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

.method public final e()V
    .locals 8

    .line 1
    iget-object v0, p0, LX/e;->j:LX/f;

    .line 2
    .line 3
    if-eqz v0, :cond_8

    .line 4
    .line 5
    iget-wide v1, v0, LX/f;->i:D

    .line 6
    .line 7
    double-to-float v1, v1

    .line 8
    float-to-double v1, v1

    .line 9
    const v3, 0x7f7fffff    # Float.MAX_VALUE

    .line 10
    .line 11
    .line 12
    float-to-double v4, v3

    .line 13
    cmpl-double v6, v1, v4

    .line 14
    .line 15
    if-gtz v6, :cond_7

    .line 16
    .line 17
    const v4, -0x800001

    .line 18
    .line 19
    .line 20
    float-to-double v5, v4

    .line 21
    cmpg-double v7, v1, v5

    .line 22
    .line 23
    if-ltz v7, :cond_6

    .line 24
    .line 25
    iget v1, p0, LX/e;->g:F

    .line 26
    .line 27
    const/high16 v2, 0x3f400000    # 0.75f

    .line 28
    .line 29
    mul-float v1, v1, v2

    .line 30
    .line 31
    float-to-double v1, v1

    .line 32
    invoke-static {v1, v2}, Ljava/lang/Math;->abs(D)D

    .line 33
    .line 34
    .line 35
    move-result-wide v1

    .line 36
    iput-wide v1, v0, LX/f;->d:D

    .line 37
    .line 38
    const-wide v5, 0x404f400000000000L    # 62.5

    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    mul-double v1, v1, v5

    .line 44
    .line 45
    iput-wide v1, v0, LX/f;->e:D

    .line 46
    .line 47
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    if-ne v0, v1, :cond_5

    .line 56
    .line 57
    iget-boolean v0, p0, LX/e;->e:Z

    .line 58
    .line 59
    if-nez v0, :cond_4

    .line 60
    .line 61
    if-nez v0, :cond_4

    .line 62
    .line 63
    const/4 v0, 0x1

    .line 64
    iput-boolean v0, p0, LX/e;->e:Z

    .line 65
    .line 66
    iget-object v0, p0, LX/e;->d:Lcom/bumptech/glide/e;

    .line 67
    .line 68
    iget-object v1, p0, LX/e;->c:Ljava/lang/Object;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/e;->I(Ljava/lang/Object;)F

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    iput v0, p0, LX/e;->b:F

    .line 75
    .line 76
    cmpl-float v1, v0, v3

    .line 77
    .line 78
    if-gtz v1, :cond_3

    .line 79
    .line 80
    cmpg-float v0, v0, v4

    .line 81
    .line 82
    if-ltz v0, :cond_3

    .line 83
    .line 84
    sget-object v0, LX/b;->f:Ljava/lang/ThreadLocal;

    .line 85
    .line 86
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    if-nez v1, :cond_0

    .line 91
    .line 92
    new-instance v1, LX/b;

    .line 93
    .line 94
    invoke-direct {v1}, LX/b;-><init>()V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    :cond_0
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    check-cast v0, LX/b;

    .line 105
    .line 106
    iget-object v1, v0, LX/b;->b:Ljava/util/ArrayList;

    .line 107
    .line 108
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    if-nez v2, :cond_2

    .line 113
    .line 114
    iget-object v2, v0, LX/b;->d:Lg2/e;

    .line 115
    .line 116
    if-nez v2, :cond_1

    .line 117
    .line 118
    new-instance v2, Lg2/e;

    .line 119
    .line 120
    iget-object v3, v0, LX/b;->c:LI0/j;

    .line 121
    .line 122
    invoke-direct {v2, v3}, Lg2/e;-><init>(LI0/j;)V

    .line 123
    .line 124
    .line 125
    iput-object v2, v0, LX/b;->d:Lg2/e;

    .line 126
    .line 127
    :cond_1
    iget-object v0, v0, LX/b;->d:Lg2/e;

    .line 128
    .line 129
    iget-object v2, v0, Lg2/e;->n:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast v2, LX/a;

    .line 132
    .line 133
    iget-object v0, v0, Lg2/e;->m:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v0, Landroid/view/Choreographer;

    .line 136
    .line 137
    invoke-virtual {v0, v2}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 138
    .line 139
    .line 140
    :cond_2
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    if-nez v0, :cond_4

    .line 145
    .line 146
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    return-void

    .line 150
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 151
    .line 152
    const-string v1, "Starting value need to be in between min value and max value"

    .line 153
    .line 154
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    throw v0

    .line 158
    :cond_4
    return-void

    .line 159
    :cond_5
    new-instance v0, Landroid/util/AndroidRuntimeException;

    .line 160
    .line 161
    const-string v1, "Animations may only be started on the main thread"

    .line 162
    .line 163
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    throw v0

    .line 167
    :cond_6
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 168
    .line 169
    const-string v1, "Final position of the spring cannot be less than the min value."

    .line 170
    .line 171
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    throw v0

    .line 175
    :cond_7
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 176
    .line 177
    const-string v1, "Final position of the spring cannot be greater than the max value."

    .line 178
    .line 179
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    throw v0

    .line 183
    :cond_8
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 184
    .line 185
    const-string v1, "Incomplete SpringAnimation: Either final position or a spring force needs to be set."

    .line 186
    .line 187
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    throw v0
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
