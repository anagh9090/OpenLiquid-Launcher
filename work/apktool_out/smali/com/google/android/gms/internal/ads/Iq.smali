.class public final Lcom/google/android/gms/internal/ads/Iq;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LB1/S0;

.field public final b:Lcom/google/android/gms/internal/ads/L9;

.field public final c:Lcom/google/android/gms/internal/ads/Ao;

.field public final d:LB1/V0;

.field public final e:LB1/Y0;

.field public final f:Ljava/lang/String;

.field public final g:Ljava/util/ArrayList;

.field public final h:Ljava/util/ArrayList;

.field public final i:Lcom/google/android/gms/internal/ads/q8;

.field public final j:LB1/b1;

.field public final k:I

.field public final l:Lx1/a;

.field public final m:Lx1/d;

.field public final n:LB1/O;

.field public final o:LJ0/n;

.field public final p:Z

.field public final q:Z

.field public final r:Z

.field public final s:Landroid/os/Bundle;

.field public final t:LB1/S;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/ads/Hq;)V
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Hq;->b:LB1/Y0;

    .line 9
    .line 10
    iput-object v2, v0, Lcom/google/android/gms/internal/ads/Iq;->e:LB1/Y0;

    .line 11
    .line 12
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Hq;->c:Ljava/lang/String;

    .line 13
    .line 14
    iput-object v2, v0, Lcom/google/android/gms/internal/ads/Iq;->f:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Hq;->u:LB1/S;

    .line 17
    .line 18
    iput-object v2, v0, Lcom/google/android/gms/internal/ads/Iq;->t:LB1/S;

    .line 19
    .line 20
    new-instance v3, LB1/V0;

    .line 21
    .line 22
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Hq;->a:LB1/V0;

    .line 23
    .line 24
    iget v4, v2, LB1/V0;->k:I

    .line 25
    .line 26
    iget-boolean v5, v2, LB1/V0;->r:Z

    .line 27
    .line 28
    const/4 v6, 0x1

    .line 29
    if-nez v5, :cond_0

    .line 30
    .line 31
    iget-boolean v5, v1, Lcom/google/android/gms/internal/ads/Hq;->e:Z

    .line 32
    .line 33
    if-eqz v5, :cond_1

    .line 34
    .line 35
    :cond_0
    const/4 v12, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v6, 0x0

    .line 38
    const/4 v12, 0x0

    .line 39
    :goto_0
    iget v5, v2, LB1/V0;->G:I

    .line 40
    .line 41
    invoke-static {v5}, Lcom/google/android/gms/ads/internal/util/J;->t(I)I

    .line 42
    .line 43
    .line 44
    move-result v27

    .line 45
    iget-object v5, v1, Lcom/google/android/gms/internal/ads/Hq;->a:LB1/V0;

    .line 46
    .line 47
    iget-object v6, v5, LB1/V0;->H:Ljava/lang/String;

    .line 48
    .line 49
    iget-wide v7, v5, LB1/V0;->J:J

    .line 50
    .line 51
    iget-wide v9, v2, LB1/V0;->l:J

    .line 52
    .line 53
    move-wide/from16 v30, v7

    .line 54
    .line 55
    iget-object v7, v2, LB1/V0;->m:Landroid/os/Bundle;

    .line 56
    .line 57
    iget v8, v2, LB1/V0;->n:I

    .line 58
    .line 59
    move-wide v10, v9

    .line 60
    iget-object v9, v2, LB1/V0;->o:Ljava/util/List;

    .line 61
    .line 62
    move-wide v13, v10

    .line 63
    iget-boolean v10, v2, LB1/V0;->p:Z

    .line 64
    .line 65
    iget v11, v2, LB1/V0;->q:I

    .line 66
    .line 67
    move-wide v14, v13

    .line 68
    iget-object v13, v2, LB1/V0;->s:Ljava/lang/String;

    .line 69
    .line 70
    move-wide v15, v14

    .line 71
    iget-object v14, v2, LB1/V0;->t:LB1/R0;

    .line 72
    .line 73
    move-wide/from16 v16, v15

    .line 74
    .line 75
    iget-object v15, v2, LB1/V0;->u:Landroid/location/Location;

    .line 76
    .line 77
    move-object/from16 v18, v3

    .line 78
    .line 79
    iget-object v3, v2, LB1/V0;->v:Ljava/lang/String;

    .line 80
    .line 81
    move-object/from16 v19, v3

    .line 82
    .line 83
    iget-object v3, v2, LB1/V0;->w:Landroid/os/Bundle;

    .line 84
    .line 85
    move-object/from16 v20, v3

    .line 86
    .line 87
    iget-object v3, v2, LB1/V0;->x:Landroid/os/Bundle;

    .line 88
    .line 89
    move-object/from16 v21, v3

    .line 90
    .line 91
    iget-object v3, v2, LB1/V0;->y:Ljava/util/List;

    .line 92
    .line 93
    move-object/from16 v22, v3

    .line 94
    .line 95
    iget-object v3, v2, LB1/V0;->z:Ljava/lang/String;

    .line 96
    .line 97
    move-object/from16 v23, v3

    .line 98
    .line 99
    iget-object v3, v2, LB1/V0;->A:Ljava/lang/String;

    .line 100
    .line 101
    move-object/from16 v24, v3

    .line 102
    .line 103
    iget-boolean v3, v2, LB1/V0;->B:Z

    .line 104
    .line 105
    move/from16 v25, v3

    .line 106
    .line 107
    iget-object v3, v2, LB1/V0;->C:LB1/N;

    .line 108
    .line 109
    move-object/from16 v26, v3

    .line 110
    .line 111
    iget v3, v2, LB1/V0;->D:I

    .line 112
    .line 113
    move/from16 v28, v3

    .line 114
    .line 115
    iget-object v3, v2, LB1/V0;->E:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v2, v2, LB1/V0;->F:Ljava/util/List;

    .line 118
    .line 119
    iget v5, v5, LB1/V0;->I:I

    .line 120
    .line 121
    move/from16 v29, v5

    .line 122
    .line 123
    move-object/from16 v32, v26

    .line 124
    .line 125
    move-object/from16 v26, v2

    .line 126
    .line 127
    move/from16 v33, v25

    .line 128
    .line 129
    move-object/from16 v25, v3

    .line 130
    .line 131
    move-object/from16 v3, v18

    .line 132
    .line 133
    move-object/from16 v18, v21

    .line 134
    .line 135
    move-object/from16 v21, v24

    .line 136
    .line 137
    move/from16 v24, v28

    .line 138
    .line 139
    move-object/from16 v28, v6

    .line 140
    .line 141
    move-wide/from16 v5, v16

    .line 142
    .line 143
    move-object/from16 v16, v19

    .line 144
    .line 145
    move-object/from16 v17, v20

    .line 146
    .line 147
    move-object/from16 v19, v22

    .line 148
    .line 149
    move-object/from16 v20, v23

    .line 150
    .line 151
    move/from16 v22, v33

    .line 152
    .line 153
    move-object/from16 v23, v32

    .line 154
    .line 155
    invoke-direct/range {v3 .. v31}, LB1/V0;-><init>(IJLandroid/os/Bundle;ILjava/util/List;ZIZLjava/lang/String;LB1/R0;Landroid/location/Location;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLB1/N;ILjava/lang/String;Ljava/util/List;ILjava/lang/String;IJ)V

    .line 156
    .line 157
    .line 158
    iput-object v3, v0, Lcom/google/android/gms/internal/ads/Iq;->d:LB1/V0;

    .line 159
    .line 160
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Hq;->d:LB1/S0;

    .line 161
    .line 162
    const/4 v3, 0x0

    .line 163
    if-eqz v2, :cond_2

    .line 164
    .line 165
    goto :goto_1

    .line 166
    :cond_2
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Hq;->h:Lcom/google/android/gms/internal/ads/q8;

    .line 167
    .line 168
    if-eqz v2, :cond_3

    .line 169
    .line 170
    iget-object v2, v2, Lcom/google/android/gms/internal/ads/q8;->p:LB1/S0;

    .line 171
    .line 172
    goto :goto_1

    .line 173
    :cond_3
    move-object v2, v3

    .line 174
    :goto_1
    iput-object v2, v0, Lcom/google/android/gms/internal/ads/Iq;->a:LB1/S0;

    .line 175
    .line 176
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Hq;->f:Ljava/util/ArrayList;

    .line 177
    .line 178
    iput-object v2, v0, Lcom/google/android/gms/internal/ads/Iq;->g:Ljava/util/ArrayList;

    .line 179
    .line 180
    iget-object v4, v1, Lcom/google/android/gms/internal/ads/Hq;->g:Ljava/util/ArrayList;

    .line 181
    .line 182
    iput-object v4, v0, Lcom/google/android/gms/internal/ads/Iq;->h:Ljava/util/ArrayList;

    .line 183
    .line 184
    if-nez v2, :cond_4

    .line 185
    .line 186
    goto :goto_2

    .line 187
    :cond_4
    iget-object v3, v1, Lcom/google/android/gms/internal/ads/Hq;->h:Lcom/google/android/gms/internal/ads/q8;

    .line 188
    .line 189
    if-nez v3, :cond_5

    .line 190
    .line 191
    new-instance v3, Lcom/google/android/gms/internal/ads/q8;

    .line 192
    .line 193
    new-instance v2, Lx1/c;

    .line 194
    .line 195
    invoke-direct {v2}, Lx1/c;-><init>()V

    .line 196
    .line 197
    .line 198
    new-instance v4, Lx1/c;

    .line 199
    .line 200
    invoke-direct {v4, v2}, Lx1/c;-><init>(Lx1/c;)V

    .line 201
    .line 202
    .line 203
    invoke-direct {v3, v4}, Lcom/google/android/gms/internal/ads/q8;-><init>(Lx1/c;)V

    .line 204
    .line 205
    .line 206
    :cond_5
    :goto_2
    iput-object v3, v0, Lcom/google/android/gms/internal/ads/Iq;->i:Lcom/google/android/gms/internal/ads/q8;

    .line 207
    .line 208
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Hq;->i:LB1/b1;

    .line 209
    .line 210
    iput-object v2, v0, Lcom/google/android/gms/internal/ads/Iq;->j:LB1/b1;

    .line 211
    .line 212
    iget v2, v1, Lcom/google/android/gms/internal/ads/Hq;->m:I

    .line 213
    .line 214
    iput v2, v0, Lcom/google/android/gms/internal/ads/Iq;->k:I

    .line 215
    .line 216
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Hq;->j:Lx1/a;

    .line 217
    .line 218
    iput-object v2, v0, Lcom/google/android/gms/internal/ads/Iq;->l:Lx1/a;

    .line 219
    .line 220
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Hq;->k:Lx1/d;

    .line 221
    .line 222
    iput-object v2, v0, Lcom/google/android/gms/internal/ads/Iq;->m:Lx1/d;

    .line 223
    .line 224
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Hq;->l:LB1/O;

    .line 225
    .line 226
    iput-object v2, v0, Lcom/google/android/gms/internal/ads/Iq;->n:LB1/O;

    .line 227
    .line 228
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Hq;->n:Lcom/google/android/gms/internal/ads/L9;

    .line 229
    .line 230
    iput-object v2, v0, Lcom/google/android/gms/internal/ads/Iq;->b:Lcom/google/android/gms/internal/ads/L9;

    .line 231
    .line 232
    new-instance v2, LJ0/n;

    .line 233
    .line 234
    iget-object v3, v1, Lcom/google/android/gms/internal/ads/Hq;->o:LJ0/n;

    .line 235
    .line 236
    invoke-direct {v2, v3}, LJ0/n;-><init>(LJ0/n;)V

    .line 237
    .line 238
    .line 239
    iput-object v2, v0, Lcom/google/android/gms/internal/ads/Iq;->o:LJ0/n;

    .line 240
    .line 241
    iget-boolean v2, v1, Lcom/google/android/gms/internal/ads/Hq;->p:Z

    .line 242
    .line 243
    iput-boolean v2, v0, Lcom/google/android/gms/internal/ads/Iq;->p:Z

    .line 244
    .line 245
    iget-boolean v2, v1, Lcom/google/android/gms/internal/ads/Hq;->q:Z

    .line 246
    .line 247
    iput-boolean v2, v0, Lcom/google/android/gms/internal/ads/Iq;->q:Z

    .line 248
    .line 249
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Hq;->r:Lcom/google/android/gms/internal/ads/Ao;

    .line 250
    .line 251
    iput-object v2, v0, Lcom/google/android/gms/internal/ads/Iq;->c:Lcom/google/android/gms/internal/ads/Ao;

    .line 252
    .line 253
    iget-boolean v2, v1, Lcom/google/android/gms/internal/ads/Hq;->s:Z

    .line 254
    .line 255
    iput-boolean v2, v0, Lcom/google/android/gms/internal/ads/Iq;->r:Z

    .line 256
    .line 257
    iget-object v1, v1, Lcom/google/android/gms/internal/ads/Hq;->t:Landroid/os/Bundle;

    .line 258
    .line 259
    iput-object v1, v0, Lcom/google/android/gms/internal/ads/Iq;->s:Landroid/os/Bundle;

    .line 260
    .line 261
    return-void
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


# virtual methods
.method public final a()Lcom/google/android/gms/internal/ads/W8;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/Iq;->l:Lx1/a;

    .line 3
    .line 4
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/Iq;->m:Lx1/d;

    .line 5
    .line 6
    if-nez v2, :cond_0

    .line 7
    .line 8
    if-eqz v1, :cond_4

    .line 9
    .line 10
    :cond_0
    const-string v3, "com.google.android.gms.ads.internal.formats.client.IShouldDelayBannerRenderingListener"

    .line 11
    .line 12
    if-eqz v2, :cond_3

    .line 13
    .line 14
    iget-object v1, v2, Lx1/d;->m:Landroid/os/IBinder;

    .line 15
    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    sget v2, Lcom/google/android/gms/internal/ads/V8;->k:I

    .line 20
    .line 21
    invoke-interface {v1, v3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    instance-of v4, v2, Lcom/google/android/gms/internal/ads/W8;

    .line 26
    .line 27
    if-eqz v4, :cond_2

    .line 28
    .line 29
    check-cast v2, Lcom/google/android/gms/internal/ads/W8;

    .line 30
    .line 31
    return-object v2

    .line 32
    :cond_2
    new-instance v2, Lcom/google/android/gms/internal/ads/U8;

    .line 33
    .line 34
    invoke-direct {v2, v1, v3, v0}, Lcom/google/android/gms/internal/ads/w5;-><init>(Landroid/os/IBinder;Ljava/lang/String;I)V

    .line 35
    .line 36
    .line 37
    return-object v2

    .line 38
    :cond_3
    iget-object v1, v1, Lx1/a;->l:Landroid/os/IBinder;

    .line 39
    .line 40
    if-nez v1, :cond_5

    .line 41
    .line 42
    :cond_4
    :goto_0
    const/4 v0, 0x0

    .line 43
    return-object v0

    .line 44
    :cond_5
    sget v2, Lcom/google/android/gms/internal/ads/V8;->k:I

    .line 45
    .line 46
    invoke-interface {v1, v3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    instance-of v4, v2, Lcom/google/android/gms/internal/ads/W8;

    .line 51
    .line 52
    if-eqz v4, :cond_6

    .line 53
    .line 54
    check-cast v2, Lcom/google/android/gms/internal/ads/W8;

    .line 55
    .line 56
    return-object v2

    .line 57
    :cond_6
    new-instance v2, Lcom/google/android/gms/internal/ads/U8;

    .line 58
    .line 59
    invoke-direct {v2, v1, v3, v0}, Lcom/google/android/gms/internal/ads/w5;-><init>(Landroid/os/IBinder;Ljava/lang/String;I)V

    .line 60
    .line 61
    .line 62
    return-object v2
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

.method public final b()Z
    .locals 2

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->P2:Lcom/google/android/gms/internal/ads/r7;

    .line 2
    .line 3
    sget-object v1, LB1/r;->d:LB1/r;

    .line 4
    .line 5
    iget-object v1, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/String;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/Iq;->f:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    return v0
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
