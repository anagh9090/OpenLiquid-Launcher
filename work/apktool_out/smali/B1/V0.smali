.class public final LB1/V0;
.super LX1/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "LB1/V0;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final A:Ljava/lang/String;

.field public final B:Z

.field public final C:LB1/N;

.field public final D:I

.field public final E:Ljava/lang/String;

.field public final F:Ljava/util/List;

.field public final G:I

.field public final H:Ljava/lang/String;

.field public final I:I

.field public final J:J

.field public final k:I

.field public final l:J

.field public final m:Landroid/os/Bundle;

.field public final n:I

.field public final o:Ljava/util/List;

.field public final p:Z

.field public final q:I

.field public final r:Z

.field public final s:Ljava/lang/String;

.field public final t:LB1/R0;

.field public final u:Landroid/location/Location;

.field public final v:Ljava/lang/String;

.field public final w:Landroid/os/Bundle;

.field public final x:Landroid/os/Bundle;

.field public final y:Ljava/util/List;

.field public final z:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LB1/i0;

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    invoke-direct {v0, v1}, LB1/i0;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LB1/V0;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 8
    .line 9
    return-void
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

.method public constructor <init>(IJLandroid/os/Bundle;ILjava/util/List;ZIZLjava/lang/String;LB1/R0;Landroid/location/Location;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLB1/N;ILjava/lang/String;Ljava/util/List;ILjava/lang/String;IJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, LB1/V0;->k:I

    iput-wide p2, p0, LB1/V0;->l:J

    if-nez p4, :cond_0

    new-instance p4, Landroid/os/Bundle;

    .line 3
    invoke-direct {p4}, Landroid/os/Bundle;-><init>()V

    :cond_0
    iput-object p4, p0, LB1/V0;->m:Landroid/os/Bundle;

    iput p5, p0, LB1/V0;->n:I

    iput-object p6, p0, LB1/V0;->o:Ljava/util/List;

    iput-boolean p7, p0, LB1/V0;->p:Z

    iput p8, p0, LB1/V0;->q:I

    iput-boolean p9, p0, LB1/V0;->r:Z

    iput-object p10, p0, LB1/V0;->s:Ljava/lang/String;

    iput-object p11, p0, LB1/V0;->t:LB1/R0;

    iput-object p12, p0, LB1/V0;->u:Landroid/location/Location;

    iput-object p13, p0, LB1/V0;->v:Ljava/lang/String;

    if-nez p14, :cond_1

    new-instance p1, Landroid/os/Bundle;

    .line 4
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    goto :goto_0

    :cond_1
    move-object p1, p14

    :goto_0
    iput-object p1, p0, LB1/V0;->w:Landroid/os/Bundle;

    iput-object p15, p0, LB1/V0;->x:Landroid/os/Bundle;

    move-object/from16 p1, p16

    iput-object p1, p0, LB1/V0;->y:Ljava/util/List;

    move-object/from16 p1, p17

    iput-object p1, p0, LB1/V0;->z:Ljava/lang/String;

    move-object/from16 p1, p18

    iput-object p1, p0, LB1/V0;->A:Ljava/lang/String;

    move/from16 p1, p19

    iput-boolean p1, p0, LB1/V0;->B:Z

    move-object/from16 p1, p20

    iput-object p1, p0, LB1/V0;->C:LB1/N;

    move/from16 p1, p21

    iput p1, p0, LB1/V0;->D:I

    move-object/from16 p1, p22

    iput-object p1, p0, LB1/V0;->E:Ljava/lang/String;

    if-nez p23, :cond_2

    new-instance p1, Ljava/util/ArrayList;

    .line 5
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    goto :goto_1

    :cond_2
    move-object/from16 p1, p23

    :goto_1
    iput-object p1, p0, LB1/V0;->F:Ljava/util/List;

    move/from16 p1, p24

    iput p1, p0, LB1/V0;->G:I

    move-object/from16 p1, p25

    iput-object p1, p0, LB1/V0;->H:Ljava/lang/String;

    move/from16 p1, p26

    iput p1, p0, LB1/V0;->I:I

    move-wide/from16 p1, p27

    iput-wide p1, p0, LB1/V0;->J:J

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 6

    .line 1
    instance-of v0, p1, LB1/V0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, LB1/V0;

    .line 8
    .line 9
    iget v0, p1, LB1/V0;->k:I

    .line 10
    .line 11
    iget v2, p0, LB1/V0;->k:I

    .line 12
    .line 13
    if-ne v2, v0, :cond_1

    .line 14
    .line 15
    iget-wide v2, p0, LB1/V0;->l:J

    .line 16
    .line 17
    iget-wide v4, p1, LB1/V0;->l:J

    .line 18
    .line 19
    cmp-long v0, v2, v4

    .line 20
    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    iget-object v0, p0, LB1/V0;->m:Landroid/os/Bundle;

    .line 24
    .line 25
    iget-object v2, p1, LB1/V0;->m:Landroid/os/Bundle;

    .line 26
    .line 27
    invoke-static {v0, v2}, LE1/k;->a(Landroid/os/Bundle;Landroid/os/Bundle;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget v0, p0, LB1/V0;->n:I

    .line 34
    .line 35
    iget v2, p1, LB1/V0;->n:I

    .line 36
    .line 37
    if-ne v0, v2, :cond_1

    .line 38
    .line 39
    iget-object v0, p0, LB1/V0;->o:Ljava/util/List;

    .line 40
    .line 41
    iget-object v2, p1, LB1/V0;->o:Ljava/util/List;

    .line 42
    .line 43
    invoke-static {v0, v2}, LW1/w;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    iget-boolean v0, p0, LB1/V0;->p:Z

    .line 50
    .line 51
    iget-boolean v2, p1, LB1/V0;->p:Z

    .line 52
    .line 53
    if-ne v0, v2, :cond_1

    .line 54
    .line 55
    iget v0, p0, LB1/V0;->q:I

    .line 56
    .line 57
    iget v2, p1, LB1/V0;->q:I

    .line 58
    .line 59
    if-ne v0, v2, :cond_1

    .line 60
    .line 61
    iget-boolean v0, p0, LB1/V0;->r:Z

    .line 62
    .line 63
    iget-boolean v2, p1, LB1/V0;->r:Z

    .line 64
    .line 65
    if-ne v0, v2, :cond_1

    .line 66
    .line 67
    iget-object v0, p0, LB1/V0;->s:Ljava/lang/String;

    .line 68
    .line 69
    iget-object v2, p1, LB1/V0;->s:Ljava/lang/String;

    .line 70
    .line 71
    invoke-static {v0, v2}, LW1/w;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_1

    .line 76
    .line 77
    iget-object v0, p0, LB1/V0;->t:LB1/R0;

    .line 78
    .line 79
    iget-object v2, p1, LB1/V0;->t:LB1/R0;

    .line 80
    .line 81
    invoke-static {v0, v2}, LW1/w;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_1

    .line 86
    .line 87
    iget-object v0, p0, LB1/V0;->u:Landroid/location/Location;

    .line 88
    .line 89
    iget-object v2, p1, LB1/V0;->u:Landroid/location/Location;

    .line 90
    .line 91
    invoke-static {v0, v2}, LW1/w;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_1

    .line 96
    .line 97
    iget-object v0, p0, LB1/V0;->v:Ljava/lang/String;

    .line 98
    .line 99
    iget-object v2, p1, LB1/V0;->v:Ljava/lang/String;

    .line 100
    .line 101
    invoke-static {v0, v2}, LW1/w;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_1

    .line 106
    .line 107
    iget-object v0, p0, LB1/V0;->w:Landroid/os/Bundle;

    .line 108
    .line 109
    iget-object v2, p1, LB1/V0;->w:Landroid/os/Bundle;

    .line 110
    .line 111
    invoke-static {v0, v2}, LE1/k;->a(Landroid/os/Bundle;Landroid/os/Bundle;)Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-eqz v0, :cond_1

    .line 116
    .line 117
    iget-object v0, p0, LB1/V0;->x:Landroid/os/Bundle;

    .line 118
    .line 119
    iget-object v2, p1, LB1/V0;->x:Landroid/os/Bundle;

    .line 120
    .line 121
    invoke-static {v0, v2}, LE1/k;->a(Landroid/os/Bundle;Landroid/os/Bundle;)Z

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-eqz v0, :cond_1

    .line 126
    .line 127
    iget-object v0, p0, LB1/V0;->y:Ljava/util/List;

    .line 128
    .line 129
    iget-object v2, p1, LB1/V0;->y:Ljava/util/List;

    .line 130
    .line 131
    invoke-static {v0, v2}, LW1/w;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-eqz v0, :cond_1

    .line 136
    .line 137
    iget-object v0, p0, LB1/V0;->z:Ljava/lang/String;

    .line 138
    .line 139
    iget-object v2, p1, LB1/V0;->z:Ljava/lang/String;

    .line 140
    .line 141
    invoke-static {v0, v2}, LW1/w;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-eqz v0, :cond_1

    .line 146
    .line 147
    iget-object v0, p0, LB1/V0;->A:Ljava/lang/String;

    .line 148
    .line 149
    iget-object v2, p1, LB1/V0;->A:Ljava/lang/String;

    .line 150
    .line 151
    invoke-static {v0, v2}, LW1/w;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    if-eqz v0, :cond_1

    .line 156
    .line 157
    iget-boolean v0, p0, LB1/V0;->B:Z

    .line 158
    .line 159
    iget-boolean v2, p1, LB1/V0;->B:Z

    .line 160
    .line 161
    if-ne v0, v2, :cond_1

    .line 162
    .line 163
    iget v0, p0, LB1/V0;->D:I

    .line 164
    .line 165
    iget v2, p1, LB1/V0;->D:I

    .line 166
    .line 167
    if-ne v0, v2, :cond_1

    .line 168
    .line 169
    iget-object v0, p0, LB1/V0;->E:Ljava/lang/String;

    .line 170
    .line 171
    iget-object v2, p1, LB1/V0;->E:Ljava/lang/String;

    .line 172
    .line 173
    invoke-static {v0, v2}, LW1/w;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    if-eqz v0, :cond_1

    .line 178
    .line 179
    iget-object v0, p0, LB1/V0;->F:Ljava/util/List;

    .line 180
    .line 181
    iget-object v2, p1, LB1/V0;->F:Ljava/util/List;

    .line 182
    .line 183
    invoke-static {v0, v2}, LW1/w;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    if-eqz v0, :cond_1

    .line 188
    .line 189
    iget v0, p0, LB1/V0;->G:I

    .line 190
    .line 191
    iget v2, p1, LB1/V0;->G:I

    .line 192
    .line 193
    if-ne v0, v2, :cond_1

    .line 194
    .line 195
    iget-object v0, p0, LB1/V0;->H:Ljava/lang/String;

    .line 196
    .line 197
    iget-object v2, p1, LB1/V0;->H:Ljava/lang/String;

    .line 198
    .line 199
    invoke-static {v0, v2}, LW1/w;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    if-eqz v0, :cond_1

    .line 204
    .line 205
    iget v0, p0, LB1/V0;->I:I

    .line 206
    .line 207
    iget v2, p1, LB1/V0;->I:I

    .line 208
    .line 209
    if-ne v0, v2, :cond_1

    .line 210
    .line 211
    iget-wide v2, p0, LB1/V0;->J:J

    .line 212
    .line 213
    iget-wide v4, p1, LB1/V0;->J:J

    .line 214
    .line 215
    cmp-long p1, v2, v4

    .line 216
    .line 217
    if-nez p1, :cond_1

    .line 218
    .line 219
    const/4 p1, 0x1

    .line 220
    return p1

    .line 221
    :cond_1
    return v1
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

.method public final hashCode()I
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, LB1/V0;->k:I

    .line 4
    .line 5
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-wide v2, v0, LB1/V0;->l:J

    .line 10
    .line 11
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget v3, v0, LB1/V0;->n:I

    .line 16
    .line 17
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    iget-boolean v4, v0, LB1/V0;->p:Z

    .line 22
    .line 23
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    iget v5, v0, LB1/V0;->q:I

    .line 28
    .line 29
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    iget-boolean v6, v0, LB1/V0;->r:Z

    .line 34
    .line 35
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    iget-boolean v7, v0, LB1/V0;->B:Z

    .line 40
    .line 41
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    iget v8, v0, LB1/V0;->D:I

    .line 46
    .line 47
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object v8

    .line 51
    iget v9, v0, LB1/V0;->G:I

    .line 52
    .line 53
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v9

    .line 57
    iget v10, v0, LB1/V0;->I:I

    .line 58
    .line 59
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object v10

    .line 63
    iget-wide v11, v0, LB1/V0;->J:J

    .line 64
    .line 65
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 66
    .line 67
    .line 68
    move-result-object v11

    .line 69
    iget-object v12, v0, LB1/V0;->m:Landroid/os/Bundle;

    .line 70
    .line 71
    iget-object v13, v0, LB1/V0;->o:Ljava/util/List;

    .line 72
    .line 73
    iget-object v14, v0, LB1/V0;->s:Ljava/lang/String;

    .line 74
    .line 75
    iget-object v15, v0, LB1/V0;->t:LB1/R0;

    .line 76
    .line 77
    move-object/from16 v16, v1

    .line 78
    .line 79
    iget-object v1, v0, LB1/V0;->u:Landroid/location/Location;

    .line 80
    .line 81
    move-object/from16 v17, v1

    .line 82
    .line 83
    iget-object v1, v0, LB1/V0;->v:Ljava/lang/String;

    .line 84
    .line 85
    move-object/from16 v18, v1

    .line 86
    .line 87
    iget-object v1, v0, LB1/V0;->w:Landroid/os/Bundle;

    .line 88
    .line 89
    move-object/from16 v19, v1

    .line 90
    .line 91
    iget-object v1, v0, LB1/V0;->x:Landroid/os/Bundle;

    .line 92
    .line 93
    move-object/from16 v20, v1

    .line 94
    .line 95
    iget-object v1, v0, LB1/V0;->y:Ljava/util/List;

    .line 96
    .line 97
    move-object/from16 v21, v1

    .line 98
    .line 99
    iget-object v1, v0, LB1/V0;->z:Ljava/lang/String;

    .line 100
    .line 101
    move-object/from16 v22, v1

    .line 102
    .line 103
    iget-object v1, v0, LB1/V0;->A:Ljava/lang/String;

    .line 104
    .line 105
    move-object/from16 v23, v1

    .line 106
    .line 107
    iget-object v1, v0, LB1/V0;->E:Ljava/lang/String;

    .line 108
    .line 109
    move-object/from16 v24, v1

    .line 110
    .line 111
    iget-object v1, v0, LB1/V0;->F:Ljava/util/List;

    .line 112
    .line 113
    move-object/from16 v25, v1

    .line 114
    .line 115
    iget-object v1, v0, LB1/V0;->H:Ljava/lang/String;

    .line 116
    .line 117
    const/16 v0, 0x19

    .line 118
    .line 119
    new-array v0, v0, [Ljava/lang/Object;

    .line 120
    .line 121
    const/16 v26, 0x0

    .line 122
    .line 123
    aput-object v16, v0, v26

    .line 124
    .line 125
    const/16 v16, 0x1

    .line 126
    .line 127
    aput-object v2, v0, v16

    .line 128
    .line 129
    const/4 v2, 0x2

    .line 130
    aput-object v12, v0, v2

    .line 131
    .line 132
    const/4 v2, 0x3

    .line 133
    aput-object v3, v0, v2

    .line 134
    .line 135
    const/4 v2, 0x4

    .line 136
    aput-object v13, v0, v2

    .line 137
    .line 138
    const/4 v2, 0x5

    .line 139
    aput-object v4, v0, v2

    .line 140
    .line 141
    const/4 v2, 0x6

    .line 142
    aput-object v5, v0, v2

    .line 143
    .line 144
    const/4 v2, 0x7

    .line 145
    aput-object v6, v0, v2

    .line 146
    .line 147
    const/16 v2, 0x8

    .line 148
    .line 149
    aput-object v14, v0, v2

    .line 150
    .line 151
    const/16 v2, 0x9

    .line 152
    .line 153
    aput-object v15, v0, v2

    .line 154
    .line 155
    const/16 v2, 0xa

    .line 156
    .line 157
    aput-object v17, v0, v2

    .line 158
    .line 159
    const/16 v2, 0xb

    .line 160
    .line 161
    aput-object v18, v0, v2

    .line 162
    .line 163
    const/16 v2, 0xc

    .line 164
    .line 165
    aput-object v19, v0, v2

    .line 166
    .line 167
    const/16 v2, 0xd

    .line 168
    .line 169
    aput-object v20, v0, v2

    .line 170
    .line 171
    const/16 v2, 0xe

    .line 172
    .line 173
    aput-object v21, v0, v2

    .line 174
    .line 175
    const/16 v2, 0xf

    .line 176
    .line 177
    aput-object v22, v0, v2

    .line 178
    .line 179
    const/16 v2, 0x10

    .line 180
    .line 181
    aput-object v23, v0, v2

    .line 182
    .line 183
    const/16 v2, 0x11

    .line 184
    .line 185
    aput-object v7, v0, v2

    .line 186
    .line 187
    const/16 v2, 0x12

    .line 188
    .line 189
    aput-object v8, v0, v2

    .line 190
    .line 191
    const/16 v2, 0x13

    .line 192
    .line 193
    aput-object v24, v0, v2

    .line 194
    .line 195
    const/16 v2, 0x14

    .line 196
    .line 197
    aput-object v25, v0, v2

    .line 198
    .line 199
    const/16 v2, 0x15

    .line 200
    .line 201
    aput-object v9, v0, v2

    .line 202
    .line 203
    const/16 v2, 0x16

    .line 204
    .line 205
    aput-object v1, v0, v2

    .line 206
    .line 207
    const/16 v1, 0x17

    .line 208
    .line 209
    aput-object v10, v0, v1

    .line 210
    .line 211
    const/16 v1, 0x18

    .line 212
    .line 213
    aput-object v11, v0, v1

    .line 214
    .line 215
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    return v0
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

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 6

    .line 1
    const/16 v0, 0x4f45

    .line 2
    .line 3
    invoke-static {p1, v0}, Landroid/support/v4/media/session/i;->b0(Landroid/os/Parcel;I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x4

    .line 9
    invoke-static {p1, v1, v2}, Landroid/support/v4/media/session/i;->f0(Landroid/os/Parcel;II)V

    .line 10
    .line 11
    .line 12
    iget v1, p0, LB1/V0;->k:I

    .line 13
    .line 14
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    const/16 v3, 0x8

    .line 19
    .line 20
    invoke-static {p1, v1, v3}, Landroid/support/v4/media/session/i;->f0(Landroid/os/Parcel;II)V

    .line 21
    .line 22
    .line 23
    iget-wide v4, p0, LB1/V0;->l:J

    .line 24
    .line 25
    invoke-virtual {p1, v4, v5}, Landroid/os/Parcel;->writeLong(J)V

    .line 26
    .line 27
    .line 28
    const/4 v1, 0x3

    .line 29
    iget-object v4, p0, LB1/V0;->m:Landroid/os/Bundle;

    .line 30
    .line 31
    invoke-static {p1, v1, v4}, Landroid/support/v4/media/session/i;->S(Landroid/os/Parcel;ILandroid/os/Bundle;)V

    .line 32
    .line 33
    .line 34
    invoke-static {p1, v2, v2}, Landroid/support/v4/media/session/i;->f0(Landroid/os/Parcel;II)V

    .line 35
    .line 36
    .line 37
    iget v1, p0, LB1/V0;->n:I

    .line 38
    .line 39
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 40
    .line 41
    .line 42
    const/4 v1, 0x5

    .line 43
    iget-object v4, p0, LB1/V0;->o:Ljava/util/List;

    .line 44
    .line 45
    invoke-static {p1, v1, v4}, Landroid/support/v4/media/session/i;->Y(Landroid/os/Parcel;ILjava/util/List;)V

    .line 46
    .line 47
    .line 48
    const/4 v1, 0x6

    .line 49
    invoke-static {p1, v1, v2}, Landroid/support/v4/media/session/i;->f0(Landroid/os/Parcel;II)V

    .line 50
    .line 51
    .line 52
    iget-boolean v1, p0, LB1/V0;->p:Z

    .line 53
    .line 54
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 55
    .line 56
    .line 57
    const/4 v1, 0x7

    .line 58
    invoke-static {p1, v1, v2}, Landroid/support/v4/media/session/i;->f0(Landroid/os/Parcel;II)V

    .line 59
    .line 60
    .line 61
    iget v1, p0, LB1/V0;->q:I

    .line 62
    .line 63
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 64
    .line 65
    .line 66
    invoke-static {p1, v3, v2}, Landroid/support/v4/media/session/i;->f0(Landroid/os/Parcel;II)V

    .line 67
    .line 68
    .line 69
    iget-boolean v1, p0, LB1/V0;->r:Z

    .line 70
    .line 71
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 72
    .line 73
    .line 74
    const/16 v1, 0x9

    .line 75
    .line 76
    iget-object v4, p0, LB1/V0;->s:Ljava/lang/String;

    .line 77
    .line 78
    invoke-static {p1, v1, v4}, Landroid/support/v4/media/session/i;->W(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 79
    .line 80
    .line 81
    const/16 v1, 0xa

    .line 82
    .line 83
    iget-object v4, p0, LB1/V0;->t:LB1/R0;

    .line 84
    .line 85
    invoke-static {p1, v1, v4, p2}, Landroid/support/v4/media/session/i;->V(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 86
    .line 87
    .line 88
    const/16 v1, 0xb

    .line 89
    .line 90
    iget-object v4, p0, LB1/V0;->u:Landroid/location/Location;

    .line 91
    .line 92
    invoke-static {p1, v1, v4, p2}, Landroid/support/v4/media/session/i;->V(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 93
    .line 94
    .line 95
    const/16 v1, 0xc

    .line 96
    .line 97
    iget-object v4, p0, LB1/V0;->v:Ljava/lang/String;

    .line 98
    .line 99
    invoke-static {p1, v1, v4}, Landroid/support/v4/media/session/i;->W(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 100
    .line 101
    .line 102
    const/16 v1, 0xd

    .line 103
    .line 104
    iget-object v4, p0, LB1/V0;->w:Landroid/os/Bundle;

    .line 105
    .line 106
    invoke-static {p1, v1, v4}, Landroid/support/v4/media/session/i;->S(Landroid/os/Parcel;ILandroid/os/Bundle;)V

    .line 107
    .line 108
    .line 109
    const/16 v1, 0xe

    .line 110
    .line 111
    iget-object v4, p0, LB1/V0;->x:Landroid/os/Bundle;

    .line 112
    .line 113
    invoke-static {p1, v1, v4}, Landroid/support/v4/media/session/i;->S(Landroid/os/Parcel;ILandroid/os/Bundle;)V

    .line 114
    .line 115
    .line 116
    const/16 v1, 0xf

    .line 117
    .line 118
    iget-object v4, p0, LB1/V0;->y:Ljava/util/List;

    .line 119
    .line 120
    invoke-static {p1, v1, v4}, Landroid/support/v4/media/session/i;->Y(Landroid/os/Parcel;ILjava/util/List;)V

    .line 121
    .line 122
    .line 123
    const/16 v1, 0x10

    .line 124
    .line 125
    iget-object v4, p0, LB1/V0;->z:Ljava/lang/String;

    .line 126
    .line 127
    invoke-static {p1, v1, v4}, Landroid/support/v4/media/session/i;->W(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 128
    .line 129
    .line 130
    const/16 v1, 0x11

    .line 131
    .line 132
    iget-object v4, p0, LB1/V0;->A:Ljava/lang/String;

    .line 133
    .line 134
    invoke-static {p1, v1, v4}, Landroid/support/v4/media/session/i;->W(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 135
    .line 136
    .line 137
    const/16 v1, 0x12

    .line 138
    .line 139
    invoke-static {p1, v1, v2}, Landroid/support/v4/media/session/i;->f0(Landroid/os/Parcel;II)V

    .line 140
    .line 141
    .line 142
    iget-boolean v1, p0, LB1/V0;->B:Z

    .line 143
    .line 144
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 145
    .line 146
    .line 147
    const/16 v1, 0x13

    .line 148
    .line 149
    iget-object v4, p0, LB1/V0;->C:LB1/N;

    .line 150
    .line 151
    invoke-static {p1, v1, v4, p2}, Landroid/support/v4/media/session/i;->V(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 152
    .line 153
    .line 154
    const/16 p2, 0x14

    .line 155
    .line 156
    invoke-static {p1, p2, v2}, Landroid/support/v4/media/session/i;->f0(Landroid/os/Parcel;II)V

    .line 157
    .line 158
    .line 159
    iget p2, p0, LB1/V0;->D:I

    .line 160
    .line 161
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 162
    .line 163
    .line 164
    const/16 p2, 0x15

    .line 165
    .line 166
    iget-object v1, p0, LB1/V0;->E:Ljava/lang/String;

    .line 167
    .line 168
    invoke-static {p1, p2, v1}, Landroid/support/v4/media/session/i;->W(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 169
    .line 170
    .line 171
    const/16 p2, 0x16

    .line 172
    .line 173
    iget-object v1, p0, LB1/V0;->F:Ljava/util/List;

    .line 174
    .line 175
    invoke-static {p1, p2, v1}, Landroid/support/v4/media/session/i;->Y(Landroid/os/Parcel;ILjava/util/List;)V

    .line 176
    .line 177
    .line 178
    const/16 p2, 0x17

    .line 179
    .line 180
    invoke-static {p1, p2, v2}, Landroid/support/v4/media/session/i;->f0(Landroid/os/Parcel;II)V

    .line 181
    .line 182
    .line 183
    iget p2, p0, LB1/V0;->G:I

    .line 184
    .line 185
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 186
    .line 187
    .line 188
    const/16 p2, 0x18

    .line 189
    .line 190
    iget-object v1, p0, LB1/V0;->H:Ljava/lang/String;

    .line 191
    .line 192
    invoke-static {p1, p2, v1}, Landroid/support/v4/media/session/i;->W(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 193
    .line 194
    .line 195
    const/16 p2, 0x19

    .line 196
    .line 197
    invoke-static {p1, p2, v2}, Landroid/support/v4/media/session/i;->f0(Landroid/os/Parcel;II)V

    .line 198
    .line 199
    .line 200
    iget p2, p0, LB1/V0;->I:I

    .line 201
    .line 202
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 203
    .line 204
    .line 205
    const/16 p2, 0x1a

    .line 206
    .line 207
    invoke-static {p1, p2, v3}, Landroid/support/v4/media/session/i;->f0(Landroid/os/Parcel;II)V

    .line 208
    .line 209
    .line 210
    iget-wide v1, p0, LB1/V0;->J:J

    .line 211
    .line 212
    invoke-virtual {p1, v1, v2}, Landroid/os/Parcel;->writeLong(J)V

    .line 213
    .line 214
    .line 215
    invoke-static {p1, v0}, Landroid/support/v4/media/session/i;->d0(Landroid/os/Parcel;I)V

    .line 216
    .line 217
    .line 218
    return-void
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
