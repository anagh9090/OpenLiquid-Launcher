.class public final Lcom/anagh/openliquid/internal/i0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public A:I

.field public B:I

.field public C:Z

.field public D:Z

.field public E:Z

.field public F:Z

.field public G:Z

.field public H:Z

.field public I:J

.field public J:J

.field public K:J

.field public L:F

.field public M:Z

.field public N:Z

.field public O:Z

.field public P:Z

.field public Q:Z

.field public R:J

.field public S:J

.field public T:J

.field public U:I

.field public V:I

.field public final a:Landroid/graphics/RenderNode;

.field public final b:Landroid/graphics/RenderNode;

.field public final c:Landroid/graphics/RenderNode;

.field public d:Landroid/graphics/RenderNode;

.field public e:Landroid/graphics/RenderNode;

.field public f:Landroid/graphics/RenderNode;

.field public g:Landroid/graphics/RenderNode;

.field public h:Landroid/graphics/RenderNode;

.field public i:Landroid/graphics/RenderNode;

.field public j:Landroid/graphics/RenderNode;

.field public k:Landroid/graphics/RenderNode;

.field public l:Landroid/graphics/Bitmap;

.field public m:Landroid/graphics/Paint;

.field public n:Landroid/graphics/Paint;

.field public o:Z

.field public final p:Landroid/graphics/Paint;

.field public final q:Landroid/graphics/Matrix;

.field public final r:[I

.field public final s:[Landroid/view/View;

.field public t:I

.field public u:I

.field public v:J

.field public w:J

.field public x:J

.field public y:F

.field public z:F


# direct methods
.method public constructor <init>()V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, La5/a;->b()Landroid/graphics/RenderNode;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 9
    .line 10
    invoke-static {}, La5/a;->v()Landroid/graphics/RenderNode;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/anagh/openliquid/internal/i0;->b:Landroid/graphics/RenderNode;

    .line 15
    .line 16
    invoke-static {}, Lcom/anagh/openliquid/internal/h0;->c()Landroid/graphics/RenderNode;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/anagh/openliquid/internal/i0;->c:Landroid/graphics/RenderNode;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/i0;->o:Z

    .line 24
    .line 25
    new-instance v1, Landroid/graphics/Paint;

    .line 26
    .line 27
    const/4 v2, 0x2

    .line 28
    invoke-direct {v1, v2}, Landroid/graphics/Paint;-><init>(I)V

    .line 29
    .line 30
    .line 31
    iput-object v1, p0, Lcom/anagh/openliquid/internal/i0;->p:Landroid/graphics/Paint;

    .line 32
    .line 33
    new-instance v1, Landroid/graphics/Matrix;

    .line 34
    .line 35
    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object v1, p0, Lcom/anagh/openliquid/internal/i0;->q:Landroid/graphics/Matrix;

    .line 39
    .line 40
    new-array v1, v2, [I

    .line 41
    .line 42
    iput-object v1, p0, Lcom/anagh/openliquid/internal/i0;->r:[I

    .line 43
    .line 44
    const/16 v1, 0x8

    .line 45
    .line 46
    new-array v1, v1, [Landroid/view/View;

    .line 47
    .line 48
    iput-object v1, p0, Lcom/anagh/openliquid/internal/i0;->s:[Landroid/view/View;

    .line 49
    .line 50
    const/4 v1, -0x1

    .line 51
    iput v1, p0, Lcom/anagh/openliquid/internal/i0;->t:I

    .line 52
    .line 53
    iput v1, p0, Lcom/anagh/openliquid/internal/i0;->u:I

    .line 54
    .line 55
    const-wide/16 v2, 0x0

    .line 56
    .line 57
    iput-wide v2, p0, Lcom/anagh/openliquid/internal/i0;->v:J

    .line 58
    .line 59
    const-wide/16 v4, -0x1

    .line 60
    .line 61
    iput-wide v4, p0, Lcom/anagh/openliquid/internal/i0;->w:J

    .line 62
    .line 63
    iput-wide v4, p0, Lcom/anagh/openliquid/internal/i0;->x:J

    .line 64
    .line 65
    const/4 v6, 0x0

    .line 66
    iput v6, p0, Lcom/anagh/openliquid/internal/i0;->y:F

    .line 67
    .line 68
    const/high16 v7, -0x40800000    # -1.0f

    .line 69
    .line 70
    iput v7, p0, Lcom/anagh/openliquid/internal/i0;->z:F

    .line 71
    .line 72
    iput v1, p0, Lcom/anagh/openliquid/internal/i0;->A:I

    .line 73
    .line 74
    iput v1, p0, Lcom/anagh/openliquid/internal/i0;->B:I

    .line 75
    .line 76
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/i0;->C:Z

    .line 77
    .line 78
    const/4 v7, 0x1

    .line 79
    iput-boolean v7, p0, Lcom/anagh/openliquid/internal/i0;->D:Z

    .line 80
    .line 81
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/i0;->E:Z

    .line 82
    .line 83
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/i0;->F:Z

    .line 84
    .line 85
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/i0;->G:Z

    .line 86
    .line 87
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/i0;->H:Z

    .line 88
    .line 89
    iput-wide v2, p0, Lcom/anagh/openliquid/internal/i0;->I:J

    .line 90
    .line 91
    iput-wide v4, p0, Lcom/anagh/openliquid/internal/i0;->J:J

    .line 92
    .line 93
    iput-wide v4, p0, Lcom/anagh/openliquid/internal/i0;->K:J

    .line 94
    .line 95
    iput v6, p0, Lcom/anagh/openliquid/internal/i0;->L:F

    .line 96
    .line 97
    iput-boolean v7, p0, Lcom/anagh/openliquid/internal/i0;->M:Z

    .line 98
    .line 99
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/i0;->N:Z

    .line 100
    .line 101
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/i0;->O:Z

    .line 102
    .line 103
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/i0;->P:Z

    .line 104
    .line 105
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/i0;->Q:Z

    .line 106
    .line 107
    iput-wide v2, p0, Lcom/anagh/openliquid/internal/i0;->R:J

    .line 108
    .line 109
    iput-wide v4, p0, Lcom/anagh/openliquid/internal/i0;->S:J

    .line 110
    .line 111
    iput-wide v4, p0, Lcom/anagh/openliquid/internal/i0;->T:J

    .line 112
    .line 113
    iput v1, p0, Lcom/anagh/openliquid/internal/i0;->U:I

    .line 114
    .line 115
    iput v1, p0, Lcom/anagh/openliquid/internal/i0;->V:I

    .line 116
    .line 117
    return-void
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


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/i0;->c()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/i0;->C:Z

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/i0;->D:Z

    .line 9
    .line 10
    const-wide/16 v1, -0x1

    .line 11
    .line 12
    iput-wide v1, p0, Lcom/anagh/openliquid/internal/i0;->w:J

    .line 13
    .line 14
    iput-wide v1, p0, Lcom/anagh/openliquid/internal/i0;->x:J

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    iput v1, p0, Lcom/anagh/openliquid/internal/i0;->y:F

    .line 18
    .line 19
    const/4 v1, -0x1

    .line 20
    iput v1, p0, Lcom/anagh/openliquid/internal/i0;->A:I

    .line 21
    .line 22
    iput v1, p0, Lcom/anagh/openliquid/internal/i0;->B:I

    .line 23
    .line 24
    iget-object v1, p0, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 25
    .line 26
    invoke-static {v1}, Lcom/anagh/openliquid/internal/h0;->C(Landroid/graphics/RenderNode;)V

    .line 27
    .line 28
    .line 29
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/i0;->F:Z

    .line 30
    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    iget-object v1, p0, Lcom/anagh/openliquid/internal/i0;->b:Landroid/graphics/RenderNode;

    .line 34
    .line 35
    invoke-static {v1}, Lcom/anagh/openliquid/internal/h0;->D(Landroid/graphics/RenderNode;)V

    .line 36
    .line 37
    .line 38
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/i0;->F:Z

    .line 39
    .line 40
    :cond_0
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/i0;->E:Z

    .line 41
    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    iget-object v1, p0, Lcom/anagh/openliquid/internal/i0;->b:Landroid/graphics/RenderNode;

    .line 45
    .line 46
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/LD;->u(Landroid/graphics/RenderNode;)V

    .line 47
    .line 48
    .line 49
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/i0;->E:Z

    .line 50
    .line 51
    :cond_1
    iget-object v1, p0, Lcom/anagh/openliquid/internal/i0;->b:Landroid/graphics/RenderNode;

    .line 52
    .line 53
    invoke-static {v1}, La5/a;->k(Landroid/graphics/RenderNode;)V

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, Lcom/anagh/openliquid/internal/i0;->b:Landroid/graphics/RenderNode;

    .line 57
    .line 58
    invoke-static {v1}, Lcom/anagh/openliquid/internal/h0;->C(Landroid/graphics/RenderNode;)V

    .line 59
    .line 60
    .line 61
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/i0;->H:Z

    .line 62
    .line 63
    if-eqz v1, :cond_2

    .line 64
    .line 65
    iget-object v1, p0, Lcom/anagh/openliquid/internal/i0;->c:Landroid/graphics/RenderNode;

    .line 66
    .line 67
    invoke-static {v1}, Lcom/anagh/openliquid/internal/h0;->D(Landroid/graphics/RenderNode;)V

    .line 68
    .line 69
    .line 70
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/i0;->H:Z

    .line 71
    .line 72
    :cond_2
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/i0;->G:Z

    .line 73
    .line 74
    if-eqz v1, :cond_3

    .line 75
    .line 76
    iget-object v1, p0, Lcom/anagh/openliquid/internal/i0;->c:Landroid/graphics/RenderNode;

    .line 77
    .line 78
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/LD;->u(Landroid/graphics/RenderNode;)V

    .line 79
    .line 80
    .line 81
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/i0;->G:Z

    .line 82
    .line 83
    :cond_3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/i0;->c:Landroid/graphics/RenderNode;

    .line 84
    .line 85
    invoke-static {v1}, La5/a;->k(Landroid/graphics/RenderNode;)V

    .line 86
    .line 87
    .line 88
    iget-object v1, p0, Lcom/anagh/openliquid/internal/i0;->c:Landroid/graphics/RenderNode;

    .line 89
    .line 90
    invoke-static {v1}, Lcom/anagh/openliquid/internal/h0;->C(Landroid/graphics/RenderNode;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/i0;->b()V

    .line 94
    .line 95
    .line 96
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 97
    .line 98
    const/16 v2, 0x21

    .line 99
    .line 100
    if-lt v1, v2, :cond_4

    .line 101
    .line 102
    sget-object v1, Lm3/b;->r1:[Lm3/a;

    .line 103
    .line 104
    :goto_0
    const/4 v2, 0x2

    .line 105
    if-ge v0, v2, :cond_4

    .line 106
    .line 107
    aget-object v2, v1, v0

    .line 108
    .line 109
    invoke-virtual {v2}, Lm3/a;->a()V

    .line 110
    .line 111
    .line 112
    add-int/lit8 v0, v0, 0x1

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_4
    return-void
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

.method public final b()V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/i0;->M:Z

    .line 3
    .line 4
    const-wide/16 v0, -0x1

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/anagh/openliquid/internal/i0;->J:J

    .line 7
    .line 8
    iput-wide v0, p0, Lcom/anagh/openliquid/internal/i0;->K:J

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    iput v2, p0, Lcom/anagh/openliquid/internal/i0;->L:F

    .line 12
    .line 13
    iput-wide v0, p0, Lcom/anagh/openliquid/internal/i0;->S:J

    .line 14
    .line 15
    iput-wide v0, p0, Lcom/anagh/openliquid/internal/i0;->T:J

    .line 16
    .line 17
    const/4 v0, -0x1

    .line 18
    iput v0, p0, Lcom/anagh/openliquid/internal/i0;->U:I

    .line 19
    .line 20
    iput v0, p0, Lcom/anagh/openliquid/internal/i0;->V:I

    .line 21
    .line 22
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 23
    .line 24
    const/16 v1, 0x21

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    if-lt v0, v1, :cond_3

    .line 28
    .line 29
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->g:Landroid/graphics/RenderNode;

    .line 30
    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    sget-object v1, Lm3/b;->r1:[Lm3/a;

    .line 34
    .line 35
    const/4 v3, 0x0

    .line 36
    :goto_0
    const/4 v4, 0x2

    .line 37
    if-ge v3, v4, :cond_3

    .line 38
    .line 39
    aget-object v4, v1, v3

    .line 40
    .line 41
    iget-object v5, v4, Lm3/a;->b:Ljava/lang/ref/WeakReference;

    .line 42
    .line 43
    if-eqz v5, :cond_0

    .line 44
    .line 45
    invoke-virtual {v5}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    invoke-static {v5}, Lcom/anagh/openliquid/internal/j1;->c(Ljava/lang/Object;)Landroid/graphics/RenderNode;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    goto :goto_1

    .line 54
    :cond_0
    const/4 v5, 0x0

    .line 55
    :goto_1
    if-eq v5, v0, :cond_1

    .line 56
    .line 57
    if-nez v5, :cond_2

    .line 58
    .line 59
    iget-object v5, v4, Lm3/a;->a:Landroid/graphics/RenderNode;

    .line 60
    .line 61
    if-eqz v5, :cond_2

    .line 62
    .line 63
    :cond_1
    invoke-virtual {v4}, Lm3/a;->a()V

    .line 64
    .line 65
    .line 66
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->d:Landroid/graphics/RenderNode;

    .line 70
    .line 71
    if-eqz v0, :cond_4

    .line 72
    .line 73
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->C(Landroid/graphics/RenderNode;)V

    .line 74
    .line 75
    .line 76
    :cond_4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->e:Landroid/graphics/RenderNode;

    .line 77
    .line 78
    if-eqz v0, :cond_7

    .line 79
    .line 80
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/i0;->O:Z

    .line 81
    .line 82
    if-eqz v1, :cond_5

    .line 83
    .line 84
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->D(Landroid/graphics/RenderNode;)V

    .line 85
    .line 86
    .line 87
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/i0;->O:Z

    .line 88
    .line 89
    :cond_5
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/i0;->N:Z

    .line 90
    .line 91
    if-eqz v0, :cond_6

    .line 92
    .line 93
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->e:Landroid/graphics/RenderNode;

    .line 94
    .line 95
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/LD;->u(Landroid/graphics/RenderNode;)V

    .line 96
    .line 97
    .line 98
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/i0;->N:Z

    .line 99
    .line 100
    :cond_6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->e:Landroid/graphics/RenderNode;

    .line 101
    .line 102
    invoke-static {v0}, La5/a;->k(Landroid/graphics/RenderNode;)V

    .line 103
    .line 104
    .line 105
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->e:Landroid/graphics/RenderNode;

    .line 106
    .line 107
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->C(Landroid/graphics/RenderNode;)V

    .line 108
    .line 109
    .line 110
    :cond_7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->f:Landroid/graphics/RenderNode;

    .line 111
    .line 112
    if-eqz v0, :cond_a

    .line 113
    .line 114
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/i0;->Q:Z

    .line 115
    .line 116
    if-eqz v1, :cond_8

    .line 117
    .line 118
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->D(Landroid/graphics/RenderNode;)V

    .line 119
    .line 120
    .line 121
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/i0;->Q:Z

    .line 122
    .line 123
    :cond_8
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/i0;->P:Z

    .line 124
    .line 125
    if-eqz v0, :cond_9

    .line 126
    .line 127
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->f:Landroid/graphics/RenderNode;

    .line 128
    .line 129
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/LD;->u(Landroid/graphics/RenderNode;)V

    .line 130
    .line 131
    .line 132
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/i0;->P:Z

    .line 133
    .line 134
    :cond_9
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->f:Landroid/graphics/RenderNode;

    .line 135
    .line 136
    invoke-static {v0}, La5/a;->k(Landroid/graphics/RenderNode;)V

    .line 137
    .line 138
    .line 139
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->f:Landroid/graphics/RenderNode;

    .line 140
    .line 141
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->C(Landroid/graphics/RenderNode;)V

    .line 142
    .line 143
    .line 144
    :cond_a
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->g:Landroid/graphics/RenderNode;

    .line 145
    .line 146
    if-eqz v0, :cond_b

    .line 147
    .line 148
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->C(Landroid/graphics/RenderNode;)V

    .line 149
    .line 150
    .line 151
    :cond_b
    return-void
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

.method public final c()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/i0;->o:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->i:Landroid/graphics/RenderNode;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/LD;->u(Landroid/graphics/RenderNode;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->i:Landroid/graphics/RenderNode;

    .line 13
    .line 14
    invoke-static {v0}, La5/a;->w(Landroid/graphics/RenderNode;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->i:Landroid/graphics/RenderNode;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->C(Landroid/graphics/RenderNode;)V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lcom/anagh/openliquid/internal/i0;->i:Landroid/graphics/RenderNode;

    .line 23
    .line 24
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->j:Landroid/graphics/RenderNode;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-static {v0}, La5/a;->w(Landroid/graphics/RenderNode;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->j:Landroid/graphics/RenderNode;

    .line 32
    .line 33
    invoke-static {v0}, La5/a;->z(Landroid/graphics/RenderNode;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->j:Landroid/graphics/RenderNode;

    .line 37
    .line 38
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->C(Landroid/graphics/RenderNode;)V

    .line 39
    .line 40
    .line 41
    iput-object v1, p0, Lcom/anagh/openliquid/internal/i0;->j:Landroid/graphics/RenderNode;

    .line 42
    .line 43
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->h:Landroid/graphics/RenderNode;

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->D(Landroid/graphics/RenderNode;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->h:Landroid/graphics/RenderNode;

    .line 51
    .line 52
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/LD;->u(Landroid/graphics/RenderNode;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->h:Landroid/graphics/RenderNode;

    .line 56
    .line 57
    invoke-static {v0}, La5/a;->w(Landroid/graphics/RenderNode;)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->h:Landroid/graphics/RenderNode;

    .line 61
    .line 62
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->C(Landroid/graphics/RenderNode;)V

    .line 63
    .line 64
    .line 65
    iput-object v1, p0, Lcom/anagh/openliquid/internal/i0;->h:Landroid/graphics/RenderNode;

    .line 66
    .line 67
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->k:Landroid/graphics/RenderNode;

    .line 68
    .line 69
    if-eqz v0, :cond_3

    .line 70
    .line 71
    invoke-static {v0}, La5/a;->w(Landroid/graphics/RenderNode;)V

    .line 72
    .line 73
    .line 74
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->k:Landroid/graphics/RenderNode;

    .line 75
    .line 76
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->C(Landroid/graphics/RenderNode;)V

    .line 77
    .line 78
    .line 79
    iput-object v1, p0, Lcom/anagh/openliquid/internal/i0;->k:Landroid/graphics/RenderNode;

    .line 80
    .line 81
    :cond_3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->l:Landroid/graphics/Bitmap;

    .line 82
    .line 83
    if-eqz v0, :cond_5

    .line 84
    .line 85
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-nez v0, :cond_4

    .line 90
    .line 91
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->l:Landroid/graphics/Bitmap;

    .line 92
    .line 93
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    .line 94
    .line 95
    .line 96
    :cond_4
    iput-object v1, p0, Lcom/anagh/openliquid/internal/i0;->l:Landroid/graphics/Bitmap;

    .line 97
    .line 98
    :cond_5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->m:Landroid/graphics/Paint;

    .line 99
    .line 100
    if-eqz v0, :cond_6

    .line 101
    .line 102
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 103
    .line 104
    .line 105
    iput-object v1, p0, Lcom/anagh/openliquid/internal/i0;->m:Landroid/graphics/Paint;

    .line 106
    .line 107
    :cond_6
    iput-object v1, p0, Lcom/anagh/openliquid/internal/i0;->n:Landroid/graphics/Paint;

    .line 108
    .line 109
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->b:Landroid/graphics/RenderNode;

    .line 110
    .line 111
    invoke-static {v0}, La5/a;->k(Landroid/graphics/RenderNode;)V

    .line 112
    .line 113
    .line 114
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->c:Landroid/graphics/RenderNode;

    .line 115
    .line 116
    invoke-static {v0}, La5/a;->k(Landroid/graphics/RenderNode;)V

    .line 117
    .line 118
    .line 119
    return-void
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

.method public final d(Landroid/graphics/RenderNode;Landroid/graphics/RenderNode;IIFFZIZZ)V
    .locals 0

    .line 1
    if-nez p7, :cond_0

    .line 2
    .line 3
    invoke-static {p1}, La5/a;->q(Landroid/graphics/RenderNode;)Z

    .line 4
    .line 5
    .line 6
    move-result p7

    .line 7
    if-nez p7, :cond_1

    .line 8
    .line 9
    :cond_0
    invoke-static {p1, p3, p4}, Lcom/anagh/openliquid/internal/h0;->b(Landroid/graphics/RenderNode;II)Landroid/graphics/RecordingCanvas;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    :try_start_0
    invoke-static {p3, p5, p6}, Lcom/anagh/openliquid/internal/h0;->e(Landroid/graphics/RecordingCanvas;FF)V

    .line 14
    .line 15
    .line 16
    invoke-static {p3, p2}, Lcom/anagh/openliquid/internal/h0;->j(Landroid/graphics/RecordingCanvas;Landroid/graphics/RenderNode;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    invoke-static {p1}, Lcom/anagh/openliquid/internal/h0;->q(Landroid/graphics/RenderNode;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    if-eqz p9, :cond_3

    .line 23
    .line 24
    if-eqz p10, :cond_2

    .line 25
    .line 26
    iget-boolean p2, p0, Lcom/anagh/openliquid/internal/i0;->P:Z

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    iget-boolean p2, p0, Lcom/anagh/openliquid/internal/i0;->N:Z

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_3
    if-eqz p10, :cond_4

    .line 33
    .line 34
    iget-boolean p2, p0, Lcom/anagh/openliquid/internal/i0;->G:Z

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_4
    iget-boolean p2, p0, Lcom/anagh/openliquid/internal/i0;->E:Z

    .line 38
    .line 39
    :goto_0
    const/4 p3, 0x1

    .line 40
    if-nez p2, :cond_9

    .line 41
    .line 42
    const/high16 p2, 0x3f000000    # 0.5f

    .line 43
    .line 44
    if-eqz p9, :cond_5

    .line 45
    .line 46
    sget-object p4, Lw3/E;->e:Landroid/util/SparseArray;

    .line 47
    .line 48
    invoke-static {}, Lcom/anagh/openliquid/internal/c3;->h()Landroid/graphics/Shader$TileMode;

    .line 49
    .line 50
    .line 51
    move-result-object p5

    .line 52
    invoke-static {p4, p8, p2, p5}, Lw3/E;->e(Landroid/util/SparseArray;IFLandroid/graphics/Shader$TileMode;)Landroid/graphics/RenderEffect;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    goto :goto_1

    .line 57
    :cond_5
    sget-object p4, Lw3/E;->d:Landroid/util/SparseArray;

    .line 58
    .line 59
    sget-object p5, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 60
    .line 61
    invoke-static {p4, p8, p2, p5}, Lw3/E;->e(Landroid/util/SparseArray;IFLandroid/graphics/Shader$TileMode;)Landroid/graphics/RenderEffect;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    :goto_1
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/ads/LD;->v(Landroid/graphics/RenderNode;Landroid/graphics/RenderEffect;)V

    .line 66
    .line 67
    .line 68
    if-eqz p9, :cond_7

    .line 69
    .line 70
    if-eqz p10, :cond_6

    .line 71
    .line 72
    iput-boolean p3, p0, Lcom/anagh/openliquid/internal/i0;->P:Z

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_6
    iput-boolean p3, p0, Lcom/anagh/openliquid/internal/i0;->N:Z

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_7
    if-eqz p10, :cond_8

    .line 79
    .line 80
    iput-boolean p3, p0, Lcom/anagh/openliquid/internal/i0;->G:Z

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_8
    iput-boolean p3, p0, Lcom/anagh/openliquid/internal/i0;->E:Z

    .line 84
    .line 85
    :cond_9
    :goto_2
    if-eqz p9, :cond_b

    .line 86
    .line 87
    if-eqz p10, :cond_a

    .line 88
    .line 89
    iget-boolean p2, p0, Lcom/anagh/openliquid/internal/i0;->Q:Z

    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_a
    iget-boolean p2, p0, Lcom/anagh/openliquid/internal/i0;->O:Z

    .line 93
    .line 94
    goto :goto_3

    .line 95
    :cond_b
    if-eqz p10, :cond_c

    .line 96
    .line 97
    iget-boolean p2, p0, Lcom/anagh/openliquid/internal/i0;->H:Z

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_c
    iget-boolean p2, p0, Lcom/anagh/openliquid/internal/i0;->F:Z

    .line 101
    .line 102
    :goto_3
    if-nez p2, :cond_10

    .line 103
    .line 104
    invoke-static {p1}, La5/a;->D(Landroid/graphics/RenderNode;)V

    .line 105
    .line 106
    .line 107
    if-eqz p9, :cond_e

    .line 108
    .line 109
    if-eqz p10, :cond_d

    .line 110
    .line 111
    iput-boolean p3, p0, Lcom/anagh/openliquid/internal/i0;->Q:Z

    .line 112
    .line 113
    return-void

    .line 114
    :cond_d
    iput-boolean p3, p0, Lcom/anagh/openliquid/internal/i0;->O:Z

    .line 115
    .line 116
    return-void

    .line 117
    :cond_e
    if-eqz p10, :cond_f

    .line 118
    .line 119
    iput-boolean p3, p0, Lcom/anagh/openliquid/internal/i0;->H:Z

    .line 120
    .line 121
    return-void

    .line 122
    :cond_f
    iput-boolean p3, p0, Lcom/anagh/openliquid/internal/i0;->F:Z

    .line 123
    .line 124
    :cond_10
    return-void

    .line 125
    :catchall_0
    move-exception p2

    .line 126
    invoke-static {p1}, Lcom/anagh/openliquid/internal/h0;->q(Landroid/graphics/RenderNode;)V

    .line 127
    .line 128
    .line 129
    throw p2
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
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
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
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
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
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
    .line 1146
    .line 1147
    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    .line 1170
    .line 1171
    .line 1172
    .line 1173
    .line 1174
    .line 1175
    .line 1176
    .line 1177
    .line 1178
    .line 1179
    .line 1180
    .line 1181
    .line 1182
    .line 1183
    .line 1184
    .line 1185
    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    .line 1280
    .line 1281
    .line 1282
    .line 1283
    .line 1284
    .line 1285
    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    .line 1326
    .line 1327
    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    .line 1334
    .line 1335
    .line 1336
    .line 1337
    .line 1338
    .line 1339
    .line 1340
    .line 1341
    .line 1342
    .line 1343
    .line 1344
    .line 1345
    .line 1346
    .line 1347
    .line 1348
    .line 1349
    .line 1350
    .line 1351
    .line 1352
    .line 1353
    .line 1354
    .line 1355
    .line 1356
    .line 1357
    .line 1358
    .line 1359
    .line 1360
    .line 1361
    .line 1362
    .line 1363
    .line 1364
    .line 1365
    .line 1366
    .line 1367
    .line 1368
    .line 1369
    .line 1370
    .line 1371
    .line 1372
    .line 1373
    .line 1374
    .line 1375
    .line 1376
    .line 1377
    .line 1378
    .line 1379
    .line 1380
    .line 1381
    .line 1382
    .line 1383
    .line 1384
    .line 1385
    .line 1386
    .line 1387
    .line 1388
    .line 1389
    .line 1390
    .line 1391
    .line 1392
    .line 1393
    .line 1394
    .line 1395
    .line 1396
    .line 1397
    .line 1398
    .line 1399
    .line 1400
    .line 1401
    .line 1402
    .line 1403
    .line 1404
    .line 1405
    .line 1406
    .line 1407
    .line 1408
    .line 1409
    .line 1410
    .line 1411
    .line 1412
    .line 1413
    .line 1414
    .line 1415
    .line 1416
    .line 1417
    .line 1418
    .line 1419
    .line 1420
    .line 1421
    .line 1422
    .line 1423
    .line 1424
    .line 1425
    .line 1426
    .line 1427
    .line 1428
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    .line 1443
    .line 1444
    .line 1445
    .line 1446
    .line 1447
    .line 1448
    .line 1449
    .line 1450
    .line 1451
    .line 1452
    .line 1453
    .line 1454
    .line 1455
    .line 1456
    .line 1457
    .line 1458
    .line 1459
    .line 1460
    .line 1461
    .line 1462
    .line 1463
    .line 1464
    .line 1465
    .line 1466
    .line 1467
    .line 1468
    .line 1469
    .line 1470
    .line 1471
    .line 1472
    .line 1473
    .line 1474
    .line 1475
    .line 1476
    .line 1477
    .line 1478
    .line 1479
    .line 1480
    .line 1481
    .line 1482
    .line 1483
    .line 1484
    .line 1485
    .line 1486
    .line 1487
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
    .line 1529
    .line 1530
    .line 1531
    .line 1532
    .line 1533
    .line 1534
    .line 1535
    .line 1536
    .line 1537
    .line 1538
    .line 1539
    .line 1540
    .line 1541
    .line 1542
    .line 1543
    .line 1544
    .line 1545
    .line 1546
    .line 1547
    .line 1548
    .line 1549
    .line 1550
    .line 1551
    .line 1552
    .line 1553
    .line 1554
    .line 1555
    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
.end method

.method public final e()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/i0;->C:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 6
    .line 7
    invoke-static {v0}, La5/a;->q(Landroid/graphics/RenderNode;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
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

.method public final f(Lcom/anagh/openliquid/internal/DragLayer;Landroid/graphics/Canvas;IIIZZ)Z
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v12, p2

    .line 6
    .line 7
    move/from16 v2, p3

    .line 8
    .line 9
    move/from16 v3, p4

    .line 10
    .line 11
    int-to-float v5, v2

    .line 12
    const/high16 v6, 0x3f000000    # 0.5f

    .line 13
    .line 14
    const/4 v7, 0x2

    .line 15
    move/from16 v8, p5

    .line 16
    .line 17
    invoke-static {v7, v5, v6}, Lcom/google/android/gms/internal/ads/Up;->d(IFF)I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    int-to-float v9, v3

    .line 22
    move v10, v5

    .line 23
    invoke-static {v7, v9, v6}, Lcom/google/android/gms/internal/ads/Up;->d(IFF)I

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    int-to-float v11, v4

    .line 28
    const/high16 v13, 0x3f000000    # 0.5f

    .line 29
    .line 30
    div-float v6, v11, v10

    .line 31
    .line 32
    int-to-float v14, v5

    .line 33
    const/4 v15, 0x2

    .line 34
    div-float v7, v14, v9

    .line 35
    .line 36
    div-float v11, v10, v11

    .line 37
    .line 38
    div-float v14, v9, v14

    .line 39
    .line 40
    const/high16 v16, 0x3f000000    # 0.5f

    .line 41
    .line 42
    iget v13, v1, Lcom/anagh/openliquid/internal/i0;->t:I

    .line 43
    .line 44
    if-ne v13, v2, :cond_1

    .line 45
    .line 46
    iget v13, v1, Lcom/anagh/openliquid/internal/i0;->u:I

    .line 47
    .line 48
    if-eq v13, v3, :cond_0

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    move v13, v4

    .line 52
    move/from16 v17, v5

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    :goto_0
    iput v2, v1, Lcom/anagh/openliquid/internal/i0;->t:I

    .line 56
    .line 57
    iput v3, v1, Lcom/anagh/openliquid/internal/i0;->u:I

    .line 58
    .line 59
    iget-object v13, v1, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 60
    .line 61
    invoke-static {v13, v2, v3}, La5/a;->l(Landroid/graphics/RenderNode;II)V

    .line 62
    .line 63
    .line 64
    iget-object v13, v1, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 65
    .line 66
    invoke-static {v13}, Lcom/anagh/openliquid/internal/h0;->k(Landroid/graphics/RenderNode;)V

    .line 67
    .line 68
    .line 69
    iget-object v13, v1, Lcom/anagh/openliquid/internal/i0;->b:Landroid/graphics/RenderNode;

    .line 70
    .line 71
    invoke-static {v13, v4, v5}, La5/a;->l(Landroid/graphics/RenderNode;II)V

    .line 72
    .line 73
    .line 74
    iget-object v13, v1, Lcom/anagh/openliquid/internal/i0;->b:Landroid/graphics/RenderNode;

    .line 75
    .line 76
    invoke-static {v13}, Lcom/anagh/openliquid/internal/h0;->k(Landroid/graphics/RenderNode;)V

    .line 77
    .line 78
    .line 79
    iget-object v13, v1, Lcom/anagh/openliquid/internal/i0;->c:Landroid/graphics/RenderNode;

    .line 80
    .line 81
    invoke-static {v13, v4, v5}, La5/a;->l(Landroid/graphics/RenderNode;II)V

    .line 82
    .line 83
    .line 84
    iget-object v13, v1, Lcom/anagh/openliquid/internal/i0;->c:Landroid/graphics/RenderNode;

    .line 85
    .line 86
    invoke-static {v13}, Lcom/anagh/openliquid/internal/h0;->k(Landroid/graphics/RenderNode;)V

    .line 87
    .line 88
    .line 89
    move v13, v4

    .line 90
    move/from16 v17, v5

    .line 91
    .line 92
    const-wide/16 v4, -0x1

    .line 93
    .line 94
    iput-wide v4, v1, Lcom/anagh/openliquid/internal/i0;->w:J

    .line 95
    .line 96
    iput-wide v4, v1, Lcom/anagh/openliquid/internal/i0;->x:J

    .line 97
    .line 98
    :goto_1
    const/4 v4, 0x1

    .line 99
    iput-boolean v4, v1, Lcom/anagh/openliquid/internal/i0;->o:Z

    .line 100
    .line 101
    if-nez v8, :cond_2

    .line 102
    .line 103
    if-eqz p6, :cond_2

    .line 104
    .line 105
    invoke-virtual {v1, v0, v2, v3}, Lcom/anagh/openliquid/internal/i0;->g(Lcom/anagh/openliquid/internal/DragLayer;II)V

    .line 106
    .line 107
    .line 108
    iget-object v2, v1, Lcom/anagh/openliquid/internal/i0;->b:Landroid/graphics/RenderNode;

    .line 109
    .line 110
    iget-object v3, v1, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 111
    .line 112
    const/4 v8, 0x1

    .line 113
    const/4 v9, 0x6

    .line 114
    const/4 v10, 0x0

    .line 115
    move v5, v11

    .line 116
    const/4 v11, 0x0

    .line 117
    move v4, v13

    .line 118
    const/4 v0, 0x1

    .line 119
    move v13, v5

    .line 120
    move/from16 v5, v17

    .line 121
    .line 122
    invoke-virtual/range {v1 .. v11}, Lcom/anagh/openliquid/internal/i0;->d(Landroid/graphics/RenderNode;Landroid/graphics/RenderNode;IIFFZIZZ)V

    .line 123
    .line 124
    .line 125
    iget-wide v2, v1, Lcom/anagh/openliquid/internal/i0;->v:J

    .line 126
    .line 127
    iput-wide v2, v1, Lcom/anagh/openliquid/internal/i0;->w:J

    .line 128
    .line 129
    iget-object v2, v1, Lcom/anagh/openliquid/internal/i0;->b:Landroid/graphics/RenderNode;

    .line 130
    .line 131
    invoke-static {v2}, Lcom/anagh/openliquid/internal/h0;->s(Landroid/graphics/RenderNode;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v12}, Landroid/graphics/Canvas;->save()I

    .line 135
    .line 136
    .line 137
    invoke-virtual {v12, v13, v14}, Landroid/graphics/Canvas;->scale(FF)V

    .line 138
    .line 139
    .line 140
    iget-object v2, v1, Lcom/anagh/openliquid/internal/i0;->b:Landroid/graphics/RenderNode;

    .line 141
    .line 142
    invoke-static {v12, v2}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v12}, Landroid/graphics/Canvas;->restore()V

    .line 146
    .line 147
    .line 148
    return v0

    .line 149
    :cond_2
    move v4, v13

    .line 150
    move/from16 v5, v17

    .line 151
    .line 152
    move v13, v11

    .line 153
    const/4 v11, 0x1

    .line 154
    const/16 v17, 0x0

    .line 155
    .line 156
    const/16 v15, 0x21

    .line 157
    .line 158
    if-ne v8, v11, :cond_4

    .line 159
    .line 160
    if-eqz p6, :cond_4

    .line 161
    .line 162
    iget-object v8, v1, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 163
    .line 164
    invoke-static {v8}, La5/a;->q(Landroid/graphics/RenderNode;)Z

    .line 165
    .line 166
    .line 167
    move-result v8

    .line 168
    if-nez v8, :cond_3

    .line 169
    .line 170
    invoke-virtual {v1, v0, v2, v3}, Lcom/anagh/openliquid/internal/i0;->g(Lcom/anagh/openliquid/internal/DragLayer;II)V

    .line 171
    .line 172
    .line 173
    :cond_3
    iget-object v2, v1, Lcom/anagh/openliquid/internal/i0;->c:Landroid/graphics/RenderNode;

    .line 174
    .line 175
    iget-object v3, v1, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 176
    .line 177
    const/4 v8, 0x1

    .line 178
    const/16 v9, 0x18

    .line 179
    .line 180
    const/4 v10, 0x0

    .line 181
    const/4 v0, 0x1

    .line 182
    const/4 v11, 0x1

    .line 183
    invoke-virtual/range {v1 .. v11}, Lcom/anagh/openliquid/internal/i0;->d(Landroid/graphics/RenderNode;Landroid/graphics/RenderNode;IIFFZIZZ)V

    .line 184
    .line 185
    .line 186
    move-object v6, v1

    .line 187
    iget-wide v1, v6, Lcom/anagh/openliquid/internal/i0;->v:J

    .line 188
    .line 189
    iput-wide v1, v6, Lcom/anagh/openliquid/internal/i0;->x:J

    .line 190
    .line 191
    iget-object v1, v6, Lcom/anagh/openliquid/internal/i0;->c:Landroid/graphics/RenderNode;

    .line 192
    .line 193
    invoke-static {v1}, Lcom/anagh/openliquid/internal/h0;->s(Landroid/graphics/RenderNode;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v12}, Landroid/graphics/Canvas;->save()I

    .line 197
    .line 198
    .line 199
    invoke-virtual {v12, v13, v14}, Landroid/graphics/Canvas;->scale(FF)V

    .line 200
    .line 201
    .line 202
    iget-object v1, v6, Lcom/anagh/openliquid/internal/i0;->c:Landroid/graphics/RenderNode;

    .line 203
    .line 204
    invoke-static {v12, v1}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v12}, Landroid/graphics/Canvas;->restore()V

    .line 208
    .line 209
    .line 210
    const/high16 v1, 0x1000000

    .line 211
    .line 212
    invoke-virtual {v12, v1}, Landroid/graphics/Canvas;->drawColor(I)V

    .line 213
    .line 214
    .line 215
    if-eqz p7, :cond_23

    .line 216
    .line 217
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 218
    .line 219
    if-lt v1, v15, :cond_23

    .line 220
    .line 221
    return v0

    .line 222
    :cond_4
    move v11, v6

    .line 223
    move-object v6, v1

    .line 224
    const/4 v1, 0x1

    .line 225
    const/16 p6, 0x1

    .line 226
    .line 227
    const/4 v1, 0x2

    .line 228
    if-ne v8, v1, :cond_b

    .line 229
    .line 230
    if-eqz p7, :cond_b

    .line 231
    .line 232
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 233
    .line 234
    if-lt v1, v15, :cond_b

    .line 235
    .line 236
    iget-object v1, v6, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 237
    .line 238
    invoke-static {v1}, La5/a;->q(Landroid/graphics/RenderNode;)Z

    .line 239
    .line 240
    .line 241
    move-result v1

    .line 242
    if-nez v1, :cond_5

    .line 243
    .line 244
    invoke-virtual {v6, v0, v2, v3}, Lcom/anagh/openliquid/internal/i0;->g(Lcom/anagh/openliquid/internal/DragLayer;II)V

    .line 245
    .line 246
    .line 247
    :cond_5
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 252
    .line 253
    .line 254
    move-result-object v1

    .line 255
    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    .line 256
    .line 257
    const/high16 v8, 0x40b00000    # 5.5f

    .line 258
    .line 259
    mul-float v1, v1, v8

    .line 260
    .line 261
    mul-float v1, v1, v16

    .line 262
    .line 263
    iget-object v8, v6, Lcom/anagh/openliquid/internal/i0;->h:Landroid/graphics/RenderNode;

    .line 264
    .line 265
    if-nez v8, :cond_6

    .line 266
    .line 267
    invoke-static {}, Lcom/anagh/openliquid/internal/h0;->r()Landroid/graphics/RenderNode;

    .line 268
    .line 269
    .line 270
    move-result-object v8

    .line 271
    iput-object v8, v6, Lcom/anagh/openliquid/internal/i0;->h:Landroid/graphics/RenderNode;

    .line 272
    .line 273
    :cond_6
    iget-object v8, v6, Lcom/anagh/openliquid/internal/i0;->h:Landroid/graphics/RenderNode;

    .line 274
    .line 275
    invoke-static {v8, v4, v5}, La5/a;->l(Landroid/graphics/RenderNode;II)V

    .line 276
    .line 277
    .line 278
    iget-object v8, v6, Lcom/anagh/openliquid/internal/i0;->h:Landroid/graphics/RenderNode;

    .line 279
    .line 280
    invoke-static {v8}, La5/a;->B(Landroid/graphics/RenderNode;)V

    .line 281
    .line 282
    .line 283
    iget-object v8, v6, Lcom/anagh/openliquid/internal/i0;->h:Landroid/graphics/RenderNode;

    .line 284
    .line 285
    invoke-static {v8}, La5/a;->D(Landroid/graphics/RenderNode;)V

    .line 286
    .line 287
    .line 288
    iget-object v8, v6, Lcom/anagh/openliquid/internal/i0;->h:Landroid/graphics/RenderNode;

    .line 289
    .line 290
    sget-object v15, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 291
    .line 292
    invoke-static {v1, v1}, Lcom/google/android/gms/internal/ads/LD;->e(FF)Landroid/graphics/RenderEffect;

    .line 293
    .line 294
    .line 295
    move-result-object v1

    .line 296
    invoke-static {v8, v1}, Lcom/google/android/gms/internal/ads/LD;->v(Landroid/graphics/RenderNode;Landroid/graphics/RenderEffect;)V

    .line 297
    .line 298
    .line 299
    iget-object v1, v6, Lcom/anagh/openliquid/internal/i0;->h:Landroid/graphics/RenderNode;

    .line 300
    .line 301
    invoke-static {v1, v4, v5}, Lcom/anagh/openliquid/internal/h0;->b(Landroid/graphics/RenderNode;II)Landroid/graphics/RecordingCanvas;

    .line 302
    .line 303
    .line 304
    move-result-object v1

    .line 305
    :try_start_0
    invoke-static {v1, v11, v7}, Lcom/anagh/openliquid/internal/h0;->e(Landroid/graphics/RecordingCanvas;FF)V

    .line 306
    .line 307
    .line 308
    invoke-static {v0}, Lcom/anagh/openliquid/internal/DragLayer;->c(Lcom/anagh/openliquid/internal/DragLayer;)Lcom/anagh/openliquid/internal/Launcher;

    .line 309
    .line 310
    .line 311
    move-result-object v4

    .line 312
    if-eqz v4, :cond_a

    .line 313
    .line 314
    invoke-static {v0}, Lcom/anagh/openliquid/internal/DragLayer;->c(Lcom/anagh/openliquid/internal/DragLayer;)Lcom/anagh/openliquid/internal/Launcher;

    .line 315
    .line 316
    .line 317
    move-result-object v4

    .line 318
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 319
    .line 320
    .line 321
    move-result-object v4

    .line 322
    if-eqz v4, :cond_a

    .line 323
    .line 324
    invoke-static {v0}, Lcom/anagh/openliquid/internal/DragLayer;->c(Lcom/anagh/openliquid/internal/DragLayer;)Lcom/anagh/openliquid/internal/Launcher;

    .line 325
    .line 326
    .line 327
    move-result-object v4

    .line 328
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 329
    .line 330
    .line 331
    move-result-object v4

    .line 332
    invoke-virtual {v4}, Ll3/f;->i()Landroid/graphics/Bitmap;

    .line 333
    .line 334
    .line 335
    move-result-object v5

    .line 336
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 337
    .line 338
    .line 339
    move-result v7

    .line 340
    if-nez v7, :cond_a

    .line 341
    .line 342
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->getWidth()I

    .line 343
    .line 344
    .line 345
    move-result v7

    .line 346
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->getHeight()I

    .line 347
    .line 348
    .line 349
    move-result v8

    .line 350
    invoke-virtual {v4}, Ll3/f;->m()I

    .line 351
    .line 352
    .line 353
    move-result v11

    .line 354
    if-lez v11, :cond_7

    .line 355
    .line 356
    invoke-virtual {v4}, Ll3/f;->m()I

    .line 357
    .line 358
    .line 359
    move-result v2

    .line 360
    goto :goto_2

    .line 361
    :catchall_0
    move-exception v0

    .line 362
    goto/16 :goto_3

    .line 363
    .line 364
    :cond_7
    :goto_2
    invoke-virtual {v4}, Ll3/f;->l()I

    .line 365
    .line 366
    .line 367
    move-result v11

    .line 368
    if-lez v11, :cond_8

    .line 369
    .line 370
    invoke-virtual {v4}, Ll3/f;->l()I

    .line 371
    .line 372
    .line 373
    move-result v3

    .line 374
    :cond_8
    if-lez v7, :cond_a

    .line 375
    .line 376
    if-lez v8, :cond_a

    .line 377
    .line 378
    iget-object v11, v6, Lcom/anagh/openliquid/internal/i0;->r:[I

    .line 379
    .line 380
    invoke-virtual {v0, v11}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 381
    .line 382
    .line 383
    new-instance v0, Landroid/graphics/BitmapShader;

    .line 384
    .line 385
    invoke-direct {v0, v5, v15, v15}, Landroid/graphics/BitmapShader;-><init>(Landroid/graphics/Bitmap;Landroid/graphics/Shader$TileMode;Landroid/graphics/Shader$TileMode;)V

    .line 386
    .line 387
    .line 388
    invoke-static {v0}, LP/d;->j(Landroid/graphics/BitmapShader;)V

    .line 389
    .line 390
    .line 391
    iget-object v5, v6, Lcom/anagh/openliquid/internal/i0;->q:Landroid/graphics/Matrix;

    .line 392
    .line 393
    invoke-virtual {v5}, Landroid/graphics/Matrix;->reset()V

    .line 394
    .line 395
    .line 396
    iget-object v5, v6, Lcom/anagh/openliquid/internal/i0;->q:Landroid/graphics/Matrix;

    .line 397
    .line 398
    int-to-float v2, v2

    .line 399
    int-to-float v7, v7

    .line 400
    div-float/2addr v2, v7

    .line 401
    int-to-float v3, v3

    .line 402
    int-to-float v7, v8

    .line 403
    div-float/2addr v3, v7

    .line 404
    invoke-virtual {v5, v2, v3}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 405
    .line 406
    .line 407
    iget-object v2, v6, Lcom/anagh/openliquid/internal/i0;->q:Landroid/graphics/Matrix;

    .line 408
    .line 409
    iget v3, v4, Ll3/f;->l:I

    .line 410
    .line 411
    iget-object v5, v6, Lcom/anagh/openliquid/internal/i0;->r:[I

    .line 412
    .line 413
    aget v5, v5, v17

    .line 414
    .line 415
    sub-int/2addr v3, v5

    .line 416
    int-to-float v3, v3

    .line 417
    iget v4, v4, Ll3/f;->m:I

    .line 418
    .line 419
    iget-object v5, v6, Lcom/anagh/openliquid/internal/i0;->r:[I

    .line 420
    .line 421
    aget v5, v5, p6

    .line 422
    .line 423
    sub-int/2addr v4, v5

    .line 424
    int-to-float v4, v4

    .line 425
    invoke-virtual {v2, v3, v4}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 426
    .line 427
    .line 428
    iget-object v2, v6, Lcom/anagh/openliquid/internal/i0;->q:Landroid/graphics/Matrix;

    .line 429
    .line 430
    invoke-virtual {v0, v2}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 431
    .line 432
    .line 433
    iget-object v2, v6, Lcom/anagh/openliquid/internal/i0;->m:Landroid/graphics/Paint;

    .line 434
    .line 435
    if-nez v2, :cond_9

    .line 436
    .line 437
    new-instance v2, Landroid/graphics/Paint;

    .line 438
    .line 439
    const/4 v15, 0x2

    .line 440
    invoke-direct {v2, v15}, Landroid/graphics/Paint;-><init>(I)V

    .line 441
    .line 442
    .line 443
    iput-object v2, v6, Lcom/anagh/openliquid/internal/i0;->m:Landroid/graphics/Paint;

    .line 444
    .line 445
    :cond_9
    iget-object v2, v6, Lcom/anagh/openliquid/internal/i0;->m:Landroid/graphics/Paint;

    .line 446
    .line 447
    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 448
    .line 449
    .line 450
    iget-object v0, v6, Lcom/anagh/openliquid/internal/i0;->m:Landroid/graphics/Paint;

    .line 451
    .line 452
    invoke-static {v1, v10, v9, v0}, Lcom/anagh/openliquid/internal/h0;->f(Landroid/graphics/RecordingCanvas;FFLandroid/graphics/Paint;)V

    .line 453
    .line 454
    .line 455
    :cond_a
    iget-object v0, v6, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 456
    .line 457
    invoke-static {v1, v0}, Lcom/anagh/openliquid/internal/h0;->j(Landroid/graphics/RecordingCanvas;Landroid/graphics/RenderNode;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 458
    .line 459
    .line 460
    iget-object v0, v6, Lcom/anagh/openliquid/internal/i0;->h:Landroid/graphics/RenderNode;

    .line 461
    .line 462
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->q(Landroid/graphics/RenderNode;)V

    .line 463
    .line 464
    .line 465
    iget-object v0, v6, Lcom/anagh/openliquid/internal/i0;->h:Landroid/graphics/RenderNode;

    .line 466
    .line 467
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->s(Landroid/graphics/RenderNode;)V

    .line 468
    .line 469
    .line 470
    invoke-virtual {v12}, Landroid/graphics/Canvas;->save()I

    .line 471
    .line 472
    .line 473
    invoke-virtual {v12, v13, v14}, Landroid/graphics/Canvas;->scale(FF)V

    .line 474
    .line 475
    .line 476
    iget-object v0, v6, Lcom/anagh/openliquid/internal/i0;->h:Landroid/graphics/RenderNode;

    .line 477
    .line 478
    invoke-static {v12, v0}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 479
    .line 480
    .line 481
    invoke-virtual {v12}, Landroid/graphics/Canvas;->restore()V

    .line 482
    .line 483
    .line 484
    return p6

    .line 485
    :goto_3
    iget-object v1, v6, Lcom/anagh/openliquid/internal/i0;->h:Landroid/graphics/RenderNode;

    .line 486
    .line 487
    invoke-static {v1}, Lcom/anagh/openliquid/internal/h0;->q(Landroid/graphics/RenderNode;)V

    .line 488
    .line 489
    .line 490
    throw v0

    .line 491
    :cond_b
    const/4 v1, 0x0

    .line 492
    const/4 v4, 0x3

    .line 493
    const v7, 0x3f47ae14    # 0.78f

    .line 494
    .line 495
    .line 496
    const v9, 0x3f2e147b    # 0.68f

    .line 497
    .line 498
    .line 499
    const/16 v10, 0xd2

    .line 500
    .line 501
    if-ne v8, v4, :cond_18

    .line 502
    .line 503
    if-eqz p7, :cond_18

    .line 504
    .line 505
    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 506
    .line 507
    if-lt v11, v15, :cond_18

    .line 508
    .line 509
    iget-object v8, v6, Lcom/anagh/openliquid/internal/i0;->h:Landroid/graphics/RenderNode;

    .line 510
    .line 511
    if-nez v8, :cond_c

    .line 512
    .line 513
    goto/16 :goto_c

    .line 514
    .line 515
    :cond_c
    invoke-static {v8}, La5/a;->k(Landroid/graphics/RenderNode;)V

    .line 516
    .line 517
    .line 518
    iget-object v8, v6, Lcom/anagh/openliquid/internal/i0;->h:Landroid/graphics/RenderNode;

    .line 519
    .line 520
    sget-object v11, Lm3/l;->a:Ljava/util/concurrent/ExecutorService;

    .line 521
    .line 522
    invoke-static {}, Lm3/n;->j()Ljava/lang/String;

    .line 523
    .line 524
    .line 525
    move-result-object v11

    .line 526
    if-eqz v11, :cond_e

    .line 527
    .line 528
    invoke-virtual {v11}, Ljava/lang/String;->isEmpty()Z

    .line 529
    .line 530
    .line 531
    move-result v11

    .line 532
    if-eqz v11, :cond_d

    .line 533
    .line 534
    goto :goto_4

    .line 535
    :cond_d
    invoke-static {}, Lm3/l;->b()Landroid/graphics/RuntimeShader;

    .line 536
    .line 537
    .line 538
    move-result-object v11

    .line 539
    int-to-float v13, v10

    .line 540
    mul-float v14, v13, v16

    .line 541
    .line 542
    const v15, 0x3eb33333    # 0.35f

    .line 543
    .line 544
    .line 545
    mul-float v15, v15, v14

    .line 546
    .line 547
    sub-float v5, v14, v15

    .line 548
    .line 549
    invoke-static {v11, v14, v14, v5, v5}, LP/d;->C(Landroid/graphics/RuntimeShader;FFFF)V

    .line 550
    .line 551
    .line 552
    const/high16 v14, 0x3f800000    # 1.0f

    .line 553
    .line 554
    invoke-static {v14, v13}, Ljava/lang/Math;->max(FF)F

    .line 555
    .line 556
    .line 557
    move-result v13

    .line 558
    const/high16 v14, 0x3e800000    # 0.25f

    .line 559
    .line 560
    div-float/2addr v14, v13

    .line 561
    invoke-static {v11, v5, v5, v15, v14}, LP/d;->n(Landroid/graphics/RuntimeShader;FFFF)V

    .line 562
    .line 563
    .line 564
    invoke-static {v11, v1}, LP/d;->l(Landroid/graphics/RuntimeShader;F)V

    .line 565
    .line 566
    .line 567
    invoke-static {v11}, LP/d;->k(Landroid/graphics/RuntimeShader;)V

    .line 568
    .line 569
    .line 570
    invoke-static {v11}, LP/d;->v(Landroid/graphics/RuntimeShader;)V

    .line 571
    .line 572
    .line 573
    invoke-static {}, Lcom/anagh/openliquid/internal/j1;->j()V

    .line 574
    .line 575
    .line 576
    const-string v5, "OverlayWarmupLiveGlassOutline"

    .line 577
    .line 578
    invoke-static {v5}, Lcom/anagh/openliquid/internal/j1;->d(Ljava/lang/String;)Landroid/graphics/RenderNode;

    .line 579
    .line 580
    .line 581
    move-result-object v5

    .line 582
    invoke-static {v5}, Lcom/anagh/openliquid/internal/h0;->u(Landroid/graphics/RenderNode;)V

    .line 583
    .line 584
    .line 585
    invoke-static {v5}, La5/a;->B(Landroid/graphics/RenderNode;)V

    .line 586
    .line 587
    .line 588
    invoke-static {v11}, LP/d;->a(Landroid/graphics/RuntimeShader;)Landroid/graphics/RenderEffect;

    .line 589
    .line 590
    .line 591
    move-result-object v11

    .line 592
    invoke-static {v5, v11}, Lcom/google/android/gms/internal/ads/LD;->v(Landroid/graphics/RenderNode;Landroid/graphics/RenderEffect;)V

    .line 593
    .line 594
    .line 595
    invoke-static {v5}, Lcom/anagh/openliquid/internal/h0;->a(Landroid/graphics/RenderNode;)Landroid/graphics/RecordingCanvas;

    .line 596
    .line 597
    .line 598
    move-result-object v11

    .line 599
    :try_start_1
    invoke-static {v11}, Lcom/anagh/openliquid/internal/j1;->w(Landroid/graphics/RecordingCanvas;)V

    .line 600
    .line 601
    .line 602
    invoke-static {v11}, Lcom/anagh/openliquid/internal/j1;->B(Landroid/graphics/RecordingCanvas;)V

    .line 603
    .line 604
    .line 605
    invoke-static {v11, v8}, Lcom/anagh/openliquid/internal/h0;->j(Landroid/graphics/RecordingCanvas;Landroid/graphics/RenderNode;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 606
    .line 607
    .line 608
    invoke-static {v5}, Lcom/anagh/openliquid/internal/h0;->q(Landroid/graphics/RenderNode;)V

    .line 609
    .line 610
    .line 611
    goto :goto_5

    .line 612
    :catchall_1
    move-exception v0

    .line 613
    invoke-static {v5}, Lcom/anagh/openliquid/internal/h0;->q(Landroid/graphics/RenderNode;)V

    .line 614
    .line 615
    .line 616
    throw v0

    .line 617
    :cond_e
    :goto_4
    const/4 v5, 0x0

    .line 618
    :goto_5
    iput-object v5, v6, Lcom/anagh/openliquid/internal/i0;->i:Landroid/graphics/RenderNode;

    .line 619
    .line 620
    iget-object v5, v6, Lcom/anagh/openliquid/internal/i0;->l:Landroid/graphics/Bitmap;

    .line 621
    .line 622
    if-eqz v5, :cond_f

    .line 623
    .line 624
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 625
    .line 626
    .line 627
    move-result v5

    .line 628
    if-eqz v5, :cond_10

    .line 629
    .line 630
    :cond_f
    sget-object v5, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 631
    .line 632
    const/16 v8, 0x8

    .line 633
    .line 634
    invoke-static {v8, v8, v5}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 635
    .line 636
    .line 637
    move-result-object v5

    .line 638
    iput-object v5, v6, Lcom/anagh/openliquid/internal/i0;->l:Landroid/graphics/Bitmap;

    .line 639
    .line 640
    const/4 v8, -0x1

    .line 641
    invoke-virtual {v5, v8}, Landroid/graphics/Bitmap;->eraseColor(I)V

    .line 642
    .line 643
    .line 644
    :cond_10
    iget-object v5, v6, Lcom/anagh/openliquid/internal/i0;->n:Landroid/graphics/Paint;

    .line 645
    .line 646
    if-nez v5, :cond_11

    .line 647
    .line 648
    new-instance v5, Landroid/graphics/Paint;

    .line 649
    .line 650
    const/4 v15, 0x2

    .line 651
    invoke-direct {v5, v15}, Landroid/graphics/Paint;-><init>(I)V

    .line 652
    .line 653
    .line 654
    iput-object v5, v6, Lcom/anagh/openliquid/internal/i0;->n:Landroid/graphics/Paint;

    .line 655
    .line 656
    :cond_11
    iget-object v5, v6, Lcom/anagh/openliquid/internal/i0;->k:Landroid/graphics/RenderNode;

    .line 657
    .line 658
    if-nez v5, :cond_12

    .line 659
    .line 660
    invoke-static {}, Lcom/anagh/openliquid/internal/h0;->t()Landroid/graphics/RenderNode;

    .line 661
    .line 662
    .line 663
    move-result-object v5

    .line 664
    iput-object v5, v6, Lcom/anagh/openliquid/internal/i0;->k:Landroid/graphics/RenderNode;

    .line 665
    .line 666
    :cond_12
    iget-object v5, v6, Lcom/anagh/openliquid/internal/i0;->k:Landroid/graphics/RenderNode;

    .line 667
    .line 668
    invoke-static {v5}, Lcom/anagh/openliquid/internal/h0;->u(Landroid/graphics/RenderNode;)V

    .line 669
    .line 670
    .line 671
    iget-object v5, v6, Lcom/anagh/openliquid/internal/i0;->k:Landroid/graphics/RenderNode;

    .line 672
    .line 673
    invoke-static {v5}, Lcom/anagh/openliquid/internal/h0;->a(Landroid/graphics/RenderNode;)Landroid/graphics/RecordingCanvas;

    .line 674
    .line 675
    .line 676
    move-result-object v5

    .line 677
    :try_start_2
    new-instance v8, Landroid/graphics/Paint;

    .line 678
    .line 679
    const/4 v11, 0x1

    .line 680
    invoke-direct {v8, v11}, Landroid/graphics/Paint;-><init>(I)V

    .line 681
    .line 682
    .line 683
    const v11, 0x2ffffff

    .line 684
    .line 685
    .line 686
    invoke-virtual {v8, v11}, Landroid/graphics/Paint;->setColor(I)V

    .line 687
    .line 688
    .line 689
    invoke-static {v5, v8}, Lcom/anagh/openliquid/internal/h0;->i(Landroid/graphics/RecordingCanvas;Landroid/graphics/Paint;)V

    .line 690
    .line 691
    .line 692
    new-instance v13, Landroid/graphics/Paint;

    .line 693
    .line 694
    invoke-direct {v13, v4}, Landroid/graphics/Paint;-><init>(I)V

    .line 695
    .line 696
    .line 697
    new-instance v4, Landroid/graphics/PorterDuffColorFilter;

    .line 698
    .line 699
    sget-object v14, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 700
    .line 701
    invoke-direct {v4, v11, v14}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 702
    .line 703
    .line 704
    invoke-virtual {v13, v4}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 705
    .line 706
    .line 707
    iget-object v4, v6, Lcom/anagh/openliquid/internal/i0;->l:Landroid/graphics/Bitmap;

    .line 708
    .line 709
    new-instance v14, Landroid/graphics/RectF;

    .line 710
    .line 711
    const/high16 v15, 0x42500000    # 52.0f

    .line 712
    .line 713
    const/high16 v1, 0x42000000    # 32.0f

    .line 714
    .line 715
    invoke-direct {v14, v1, v1, v15, v15}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 716
    .line 717
    .line 718
    invoke-static {v5, v4, v14, v13}, Lcom/anagh/openliquid/internal/h0;->h(Landroid/graphics/RecordingCanvas;Landroid/graphics/Bitmap;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 719
    .line 720
    .line 721
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 722
    .line 723
    .line 724
    move-result-object v0

    .line 725
    const-string v1, "fonts/TextMedium.otf"

    .line 726
    .line 727
    invoke-static {v0, v1}, Lw3/m0;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/Typeface;

    .line 728
    .line 729
    .line 730
    move-result-object v0

    .line 731
    invoke-virtual {v8, v0}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 732
    .line 733
    .line 734
    const/high16 v0, 0x41c00000    # 24.0f

    .line 735
    .line 736
    invoke-virtual {v8, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 737
    .line 738
    .line 739
    invoke-virtual {v8, v11}, Landroid/graphics/Paint;->setColor(I)V

    .line 740
    .line 741
    .line 742
    invoke-static {v5, v8}, Lcom/anagh/openliquid/internal/h0;->p(Landroid/graphics/RecordingCanvas;Landroid/graphics/Paint;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 743
    .line 744
    .line 745
    iget-object v1, v6, Lcom/anagh/openliquid/internal/i0;->k:Landroid/graphics/RenderNode;

    .line 746
    .line 747
    invoke-static {v1}, Lcom/anagh/openliquid/internal/h0;->q(Landroid/graphics/RenderNode;)V

    .line 748
    .line 749
    .line 750
    iget-object v1, v6, Lcom/anagh/openliquid/internal/i0;->j:Landroid/graphics/RenderNode;

    .line 751
    .line 752
    if-nez v1, :cond_13

    .line 753
    .line 754
    invoke-static {}, Lcom/anagh/openliquid/internal/h0;->v()Landroid/graphics/RenderNode;

    .line 755
    .line 756
    .line 757
    move-result-object v1

    .line 758
    iput-object v1, v6, Lcom/anagh/openliquid/internal/i0;->j:Landroid/graphics/RenderNode;

    .line 759
    .line 760
    :cond_13
    iget-object v1, v6, Lcom/anagh/openliquid/internal/i0;->j:Landroid/graphics/RenderNode;

    .line 761
    .line 762
    invoke-static {v1}, Lcom/anagh/openliquid/internal/h0;->u(Landroid/graphics/RenderNode;)V

    .line 763
    .line 764
    .line 765
    new-instance v18, Landroid/graphics/Outline;

    .line 766
    .line 767
    invoke-direct/range {v18 .. v18}, Landroid/graphics/Outline;-><init>()V

    .line 768
    .line 769
    .line 770
    const/16 v20, 0x0

    .line 771
    .line 772
    const/16 v21, 0xd2

    .line 773
    .line 774
    const/16 v19, 0x0

    .line 775
    .line 776
    const/16 v22, 0xd2

    .line 777
    .line 778
    const/high16 v23, 0x42400000    # 48.0f

    .line 779
    .line 780
    invoke-virtual/range {v18 .. v23}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    .line 781
    .line 782
    .line 783
    move-object/from16 v1, v18

    .line 784
    .line 785
    iget-object v4, v6, Lcom/anagh/openliquid/internal/i0;->j:Landroid/graphics/RenderNode;

    .line 786
    .line 787
    invoke-static {v4, v1}, Lcom/anagh/openliquid/internal/h0;->m(Landroid/graphics/RenderNode;Landroid/graphics/Outline;)V

    .line 788
    .line 789
    .line 790
    iget-object v1, v6, Lcom/anagh/openliquid/internal/i0;->j:Landroid/graphics/RenderNode;

    .line 791
    .line 792
    invoke-static {v1}, Lcom/anagh/openliquid/internal/h0;->w(Landroid/graphics/RenderNode;)V

    .line 793
    .line 794
    .line 795
    iget-object v1, v6, Lcom/anagh/openliquid/internal/i0;->j:Landroid/graphics/RenderNode;

    .line 796
    .line 797
    invoke-static {v1}, Lcom/anagh/openliquid/internal/h0;->a(Landroid/graphics/RenderNode;)Landroid/graphics/RecordingCanvas;

    .line 798
    .line 799
    .line 800
    move-result-object v1

    .line 801
    :try_start_3
    iget-object v4, v6, Lcom/anagh/openliquid/internal/i0;->i:Landroid/graphics/RenderNode;

    .line 802
    .line 803
    if-eqz v4, :cond_14

    .line 804
    .line 805
    invoke-static {v1, v4}, Lcom/anagh/openliquid/internal/h0;->j(Landroid/graphics/RecordingCanvas;Landroid/graphics/RenderNode;)V

    .line 806
    .line 807
    .line 808
    goto :goto_6

    .line 809
    :catchall_2
    move-exception v0

    .line 810
    goto :goto_a

    .line 811
    :cond_14
    :goto_6
    iget-object v4, v6, Lcom/anagh/openliquid/internal/i0;->l:Landroid/graphics/Bitmap;

    .line 812
    .line 813
    new-instance v5, Landroid/graphics/RectF;

    .line 814
    .line 815
    const/high16 v8, 0x43060000    # 134.0f

    .line 816
    .line 817
    invoke-direct {v5, v0, v0, v8, v8}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 818
    .line 819
    .line 820
    iget-object v0, v6, Lcom/anagh/openliquid/internal/i0;->n:Landroid/graphics/Paint;

    .line 821
    .line 822
    invoke-static {v1, v4, v5, v0}, Lcom/anagh/openliquid/internal/h0;->h(Landroid/graphics/RecordingCanvas;Landroid/graphics/Bitmap;Landroid/graphics/RectF;Landroid/graphics/Paint;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 823
    .line 824
    .line 825
    iget-object v0, v6, Lcom/anagh/openliquid/internal/i0;->j:Landroid/graphics/RenderNode;

    .line 826
    .line 827
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->q(Landroid/graphics/RenderNode;)V

    .line 828
    .line 829
    .line 830
    if-le v2, v10, :cond_15

    .line 831
    .line 832
    const/high16 v0, 0x43520000    # 210.0f

    .line 833
    .line 834
    goto :goto_7

    .line 835
    :cond_15
    const/4 v0, 0x0

    .line 836
    :goto_7
    if-le v3, v10, :cond_16

    .line 837
    .line 838
    const/high16 v5, 0x43520000    # 210.0f

    .line 839
    .line 840
    goto :goto_8

    .line 841
    :cond_16
    const/4 v5, 0x0

    .line 842
    :goto_8
    iget-object v1, v6, Lcom/anagh/openliquid/internal/i0;->i:Landroid/graphics/RenderNode;

    .line 843
    .line 844
    if-eqz v1, :cond_17

    .line 845
    .line 846
    invoke-static {v1}, Lcom/anagh/openliquid/internal/h0;->s(Landroid/graphics/RenderNode;)V

    .line 847
    .line 848
    .line 849
    invoke-virtual {v12}, Landroid/graphics/Canvas;->save()I

    .line 850
    .line 851
    .line 852
    invoke-virtual {v12, v9, v7}, Landroid/graphics/Canvas;->scale(FF)V

    .line 853
    .line 854
    .line 855
    iget-object v1, v6, Lcom/anagh/openliquid/internal/i0;->i:Landroid/graphics/RenderNode;

    .line 856
    .line 857
    invoke-static {v12, v1}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 858
    .line 859
    .line 860
    invoke-virtual {v12}, Landroid/graphics/Canvas;->restore()V

    .line 861
    .line 862
    .line 863
    invoke-virtual {v12}, Landroid/graphics/Canvas;->save()I

    .line 864
    .line 865
    .line 866
    const/4 v1, 0x0

    .line 867
    invoke-virtual {v12, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 868
    .line 869
    .line 870
    iget-object v0, v6, Lcom/anagh/openliquid/internal/i0;->i:Landroid/graphics/RenderNode;

    .line 871
    .line 872
    invoke-static {v12, v0}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 873
    .line 874
    .line 875
    invoke-virtual {v12}, Landroid/graphics/Canvas;->restore()V

    .line 876
    .line 877
    .line 878
    goto :goto_9

    .line 879
    :cond_17
    const/4 v1, 0x0

    .line 880
    :goto_9
    iget-object v0, v6, Lcom/anagh/openliquid/internal/i0;->k:Landroid/graphics/RenderNode;

    .line 881
    .line 882
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->s(Landroid/graphics/RenderNode;)V

    .line 883
    .line 884
    .line 885
    invoke-virtual {v12}, Landroid/graphics/Canvas;->save()I

    .line 886
    .line 887
    .line 888
    invoke-virtual {v12, v1, v5}, Landroid/graphics/Canvas;->translate(FF)V

    .line 889
    .line 890
    .line 891
    iget-object v0, v6, Lcom/anagh/openliquid/internal/i0;->k:Landroid/graphics/RenderNode;

    .line 892
    .line 893
    invoke-static {v12, v0}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 894
    .line 895
    .line 896
    invoke-virtual {v12}, Landroid/graphics/Canvas;->restore()V

    .line 897
    .line 898
    .line 899
    const/4 v0, 0x1

    .line 900
    return v0

    .line 901
    :goto_a
    iget-object v1, v6, Lcom/anagh/openliquid/internal/i0;->j:Landroid/graphics/RenderNode;

    .line 902
    .line 903
    invoke-static {v1}, Lcom/anagh/openliquid/internal/h0;->q(Landroid/graphics/RenderNode;)V

    .line 904
    .line 905
    .line 906
    throw v0

    .line 907
    :catchall_3
    move-exception v0

    .line 908
    iget-object v1, v6, Lcom/anagh/openliquid/internal/i0;->k:Landroid/graphics/RenderNode;

    .line 909
    .line 910
    invoke-static {v1}, Lcom/anagh/openliquid/internal/h0;->q(Landroid/graphics/RenderNode;)V

    .line 911
    .line 912
    .line 913
    throw v0

    .line 914
    :cond_18
    const/4 v0, 0x4

    .line 915
    if-ne v8, v0, :cond_1c

    .line 916
    .line 917
    if-eqz p7, :cond_1c

    .line 918
    .line 919
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 920
    .line 921
    if-lt v0, v15, :cond_1c

    .line 922
    .line 923
    iget-object v0, v6, Lcom/anagh/openliquid/internal/i0;->j:Landroid/graphics/RenderNode;

    .line 924
    .line 925
    if-nez v0, :cond_19

    .line 926
    .line 927
    goto/16 :goto_c

    .line 928
    .line 929
    :cond_19
    iget-object v0, v6, Lcom/anagh/openliquid/internal/i0;->i:Landroid/graphics/RenderNode;

    .line 930
    .line 931
    if-eqz v0, :cond_1a

    .line 932
    .line 933
    invoke-static {v0}, La5/a;->k(Landroid/graphics/RenderNode;)V

    .line 934
    .line 935
    .line 936
    :cond_1a
    iget-object v0, v6, Lcom/anagh/openliquid/internal/i0;->j:Landroid/graphics/RenderNode;

    .line 937
    .line 938
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->y(Landroid/graphics/RenderNode;)V

    .line 939
    .line 940
    .line 941
    iget-object v0, v6, Lcom/anagh/openliquid/internal/i0;->j:Landroid/graphics/RenderNode;

    .line 942
    .line 943
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->s(Landroid/graphics/RenderNode;)V

    .line 944
    .line 945
    .line 946
    if-le v2, v10, :cond_1b

    .line 947
    .line 948
    const/high16 v5, 0x43520000    # 210.0f

    .line 949
    .line 950
    goto :goto_b

    .line 951
    :cond_1b
    const/4 v5, 0x0

    .line 952
    :goto_b
    invoke-virtual {v12}, Landroid/graphics/Canvas;->save()I

    .line 953
    .line 954
    .line 955
    invoke-virtual {v12, v9, v7}, Landroid/graphics/Canvas;->scale(FF)V

    .line 956
    .line 957
    .line 958
    iget-object v0, v6, Lcom/anagh/openliquid/internal/i0;->j:Landroid/graphics/RenderNode;

    .line 959
    .line 960
    invoke-static {v12, v0}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 961
    .line 962
    .line 963
    invoke-virtual {v12}, Landroid/graphics/Canvas;->restore()V

    .line 964
    .line 965
    .line 966
    invoke-virtual {v12}, Landroid/graphics/Canvas;->save()I

    .line 967
    .line 968
    .line 969
    const/4 v1, 0x0

    .line 970
    invoke-virtual {v12, v5, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 971
    .line 972
    .line 973
    iget-object v0, v6, Lcom/anagh/openliquid/internal/i0;->j:Landroid/graphics/RenderNode;

    .line 974
    .line 975
    invoke-static {v12, v0}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 976
    .line 977
    .line 978
    invoke-virtual {v12}, Landroid/graphics/Canvas;->restore()V

    .line 979
    .line 980
    .line 981
    const/4 v0, 0x1

    .line 982
    return v0

    .line 983
    :cond_1c
    const/4 v0, 0x5

    .line 984
    if-ne v8, v0, :cond_23

    .line 985
    .line 986
    if-eqz p7, :cond_23

    .line 987
    .line 988
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 989
    .line 990
    if-lt v0, v15, :cond_23

    .line 991
    .line 992
    iget-object v0, v6, Lcom/anagh/openliquid/internal/i0;->i:Landroid/graphics/RenderNode;

    .line 993
    .line 994
    if-eqz v0, :cond_1d

    .line 995
    .line 996
    invoke-static {v0}, La5/a;->k(Landroid/graphics/RenderNode;)V

    .line 997
    .line 998
    .line 999
    :cond_1d
    iget-object v0, v6, Lcom/anagh/openliquid/internal/i0;->k:Landroid/graphics/RenderNode;

    .line 1000
    .line 1001
    if-eqz v0, :cond_1e

    .line 1002
    .line 1003
    invoke-static {v0}, La5/a;->k(Landroid/graphics/RenderNode;)V

    .line 1004
    .line 1005
    .line 1006
    :cond_1e
    iget-object v0, v6, Lcom/anagh/openliquid/internal/i0;->j:Landroid/graphics/RenderNode;

    .line 1007
    .line 1008
    if-eqz v0, :cond_1f

    .line 1009
    .line 1010
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->A(Landroid/graphics/RenderNode;)V

    .line 1011
    .line 1012
    .line 1013
    iget-object v0, v6, Lcom/anagh/openliquid/internal/i0;->j:Landroid/graphics/RenderNode;

    .line 1014
    .line 1015
    invoke-static {v0}, La5/a;->k(Landroid/graphics/RenderNode;)V

    .line 1016
    .line 1017
    .line 1018
    :cond_1f
    const/4 v2, 0x0

    .line 1019
    const/high16 v3, 0x43520000    # 210.0f

    .line 1020
    .line 1021
    const/4 v1, 0x0

    .line 1022
    const/high16 v4, 0x43520000    # 210.0f

    .line 1023
    .line 1024
    const/4 v5, 0x1

    .line 1025
    move-object v0, v12

    .line 1026
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->saveLayerAlpha(FFFFI)I

    .line 1027
    .line 1028
    .line 1029
    move-result v1

    .line 1030
    iget-object v0, v6, Lcom/anagh/openliquid/internal/i0;->i:Landroid/graphics/RenderNode;

    .line 1031
    .line 1032
    if-eqz v0, :cond_20

    .line 1033
    .line 1034
    invoke-static {v12, v0}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 1035
    .line 1036
    .line 1037
    :cond_20
    iget-object v0, v6, Lcom/anagh/openliquid/internal/i0;->k:Landroid/graphics/RenderNode;

    .line 1038
    .line 1039
    if-eqz v0, :cond_21

    .line 1040
    .line 1041
    invoke-static {v12, v0}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 1042
    .line 1043
    .line 1044
    :cond_21
    iget-object v0, v6, Lcom/anagh/openliquid/internal/i0;->j:Landroid/graphics/RenderNode;

    .line 1045
    .line 1046
    if-eqz v0, :cond_22

    .line 1047
    .line 1048
    invoke-static {v12, v0}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 1049
    .line 1050
    .line 1051
    invoke-virtual {v12}, Landroid/graphics/Canvas;->save()I

    .line 1052
    .line 1053
    .line 1054
    invoke-virtual {v12, v9, v7}, Landroid/graphics/Canvas;->scale(FF)V

    .line 1055
    .line 1056
    .line 1057
    iget-object v0, v6, Lcom/anagh/openliquid/internal/i0;->j:Landroid/graphics/RenderNode;

    .line 1058
    .line 1059
    invoke-static {v12, v0}, La5/a;->j(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 1060
    .line 1061
    .line 1062
    invoke-virtual {v12}, Landroid/graphics/Canvas;->restore()V

    .line 1063
    .line 1064
    .line 1065
    :cond_22
    invoke-virtual {v12, v1}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 1066
    .line 1067
    .line 1068
    :cond_23
    :goto_c
    return v17
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
    .line 1146
    .line 1147
    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    .line 1170
    .line 1171
    .line 1172
    .line 1173
    .line 1174
    .line 1175
    .line 1176
    .line 1177
    .line 1178
    .line 1179
    .line 1180
    .line 1181
    .line 1182
    .line 1183
    .line 1184
    .line 1185
    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    .line 1280
    .line 1281
    .line 1282
    .line 1283
    .line 1284
    .line 1285
    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    .line 1326
    .line 1327
    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    .line 1334
    .line 1335
    .line 1336
    .line 1337
    .line 1338
    .line 1339
    .line 1340
    .line 1341
    .line 1342
    .line 1343
    .line 1344
    .line 1345
    .line 1346
    .line 1347
    .line 1348
    .line 1349
    .line 1350
    .line 1351
    .line 1352
    .line 1353
    .line 1354
    .line 1355
    .line 1356
    .line 1357
    .line 1358
    .line 1359
    .line 1360
    .line 1361
    .line 1362
    .line 1363
    .line 1364
    .line 1365
    .line 1366
    .line 1367
    .line 1368
    .line 1369
    .line 1370
    .line 1371
    .line 1372
    .line 1373
    .line 1374
    .line 1375
    .line 1376
    .line 1377
    .line 1378
    .line 1379
    .line 1380
    .line 1381
    .line 1382
    .line 1383
    .line 1384
    .line 1385
    .line 1386
    .line 1387
    .line 1388
    .line 1389
    .line 1390
    .line 1391
    .line 1392
    .line 1393
    .line 1394
    .line 1395
    .line 1396
    .line 1397
    .line 1398
    .line 1399
    .line 1400
    .line 1401
    .line 1402
    .line 1403
    .line 1404
    .line 1405
    .line 1406
    .line 1407
    .line 1408
    .line 1409
    .line 1410
    .line 1411
    .line 1412
    .line 1413
    .line 1414
    .line 1415
    .line 1416
    .line 1417
    .line 1418
    .line 1419
    .line 1420
    .line 1421
    .line 1422
    .line 1423
    .line 1424
    .line 1425
    .line 1426
    .line 1427
    .line 1428
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    .line 1443
    .line 1444
    .line 1445
    .line 1446
    .line 1447
    .line 1448
    .line 1449
    .line 1450
    .line 1451
    .line 1452
    .line 1453
    .line 1454
    .line 1455
    .line 1456
    .line 1457
    .line 1458
    .line 1459
    .line 1460
    .line 1461
    .line 1462
    .line 1463
    .line 1464
    .line 1465
    .line 1466
    .line 1467
    .line 1468
    .line 1469
    .line 1470
    .line 1471
    .line 1472
    .line 1473
    .line 1474
    .line 1475
    .line 1476
    .line 1477
    .line 1478
    .line 1479
    .line 1480
    .line 1481
    .line 1482
    .line 1483
    .line 1484
    .line 1485
    .line 1486
    .line 1487
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
.end method

.method public final g(Lcom/anagh/openliquid/internal/DragLayer;II)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getDrawingTime()J

    .line 6
    .line 7
    .line 8
    move-result-wide v1

    .line 9
    const/4 v3, 0x1

    .line 10
    invoke-static {p1, v3}, Lcom/anagh/openliquid/internal/DragLayer;->e(Lcom/anagh/openliquid/internal/DragLayer;Z)V

    .line 11
    .line 12
    .line 13
    iget-object v4, p0, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 14
    .line 15
    invoke-static {v4, p2, p3}, Lcom/anagh/openliquid/internal/h0;->b(Landroid/graphics/RenderNode;II)Landroid/graphics/RecordingCanvas;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    const/4 p3, 0x0

    .line 20
    const/4 v4, 0x0

    .line 21
    :goto_0
    if-ge v4, v0, :cond_3

    .line 22
    .line 23
    :try_start_0
    invoke-virtual {p1, v0, v4}, Lcom/anagh/openliquid/internal/DragLayer;->getChildDrawingOrder(II)I

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    invoke-virtual {p1, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    if-eqz v5, :cond_2

    .line 32
    .line 33
    instance-of v6, v5, Lcom/anagh/openliquid/internal/Folder;

    .line 34
    .line 35
    if-nez v6, :cond_2

    .line 36
    .line 37
    instance-of v6, v5, Lt3/e;

    .line 38
    .line 39
    if-nez v6, :cond_2

    .line 40
    .line 41
    instance-of v6, v5, Lcom/anagh/openliquid/internal/o0;

    .line 42
    .line 43
    if-nez v6, :cond_2

    .line 44
    .line 45
    invoke-static {p1}, Lcom/anagh/openliquid/internal/DragLayer;->d(Lcom/anagh/openliquid/internal/DragLayer;)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    if-eq v5, v6, :cond_2

    .line 50
    .line 51
    instance-of v6, v5, Lcom/anagh/openliquid/internal/BlurScreenLayout;

    .line 52
    .line 53
    if-nez v6, :cond_2

    .line 54
    .line 55
    instance-of v6, v5, Lcom/anagh/openliquid/internal/BlurWallpaperBackground;

    .line 56
    .line 57
    if-eqz v6, :cond_0

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_0
    invoke-virtual {v5}, Landroid/view/View;->getVisibility()I

    .line 61
    .line 62
    .line 63
    move-result v6

    .line 64
    if-eqz v6, :cond_1

    .line 65
    .line 66
    invoke-virtual {v5}, Landroid/view/View;->getAnimation()Landroid/view/animation/Animation;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    if-eqz v6, :cond_2

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :catchall_0
    move-exception p2

    .line 74
    goto :goto_3

    .line 75
    :cond_1
    :goto_1
    invoke-virtual {p1, p2, v5, v1, v2}, Lcom/anagh/openliquid/internal/DragLayer;->drawChildForBackdrop(Landroid/graphics/Canvas;Landroid/view/View;J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    .line 77
    .line 78
    :cond_2
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :goto_3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 82
    .line 83
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->q(Landroid/graphics/RenderNode;)V

    .line 84
    .line 85
    .line 86
    invoke-static {p1, p3}, Lcom/anagh/openliquid/internal/DragLayer;->e(Lcom/anagh/openliquid/internal/DragLayer;Z)V

    .line 87
    .line 88
    .line 89
    throw p2

    .line 90
    :cond_3
    iget-object p2, p0, Lcom/anagh/openliquid/internal/i0;->a:Landroid/graphics/RenderNode;

    .line 91
    .line 92
    invoke-static {p2}, Lcom/anagh/openliquid/internal/h0;->q(Landroid/graphics/RenderNode;)V

    .line 93
    .line 94
    .line 95
    invoke-static {p1, p3}, Lcom/anagh/openliquid/internal/DragLayer;->e(Lcom/anagh/openliquid/internal/DragLayer;Z)V

    .line 96
    .line 97
    .line 98
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/i0;->C:Z

    .line 99
    .line 100
    iput-boolean p3, p0, Lcom/anagh/openliquid/internal/i0;->D:Z

    .line 101
    .line 102
    iget-wide p1, p0, Lcom/anagh/openliquid/internal/i0;->v:J

    .line 103
    .line 104
    const-wide/16 v0, 0x1

    .line 105
    .line 106
    add-long/2addr p1, v0

    .line 107
    iput-wide p1, p0, Lcom/anagh/openliquid/internal/i0;->v:J

    .line 108
    .line 109
    return-void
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

.method public final h(F)Z
    .locals 5

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/i0;->L:F

    .line 2
    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    .line 5
    invoke-static {v1, p1}, Ljava/lang/Math;->min(FF)F

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-static {v2, p1}, Ljava/lang/Math;->max(FF)F

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/anagh/openliquid/internal/i0;->L:F

    .line 15
    .line 16
    sub-float v3, p1, v0

    .line 17
    .line 18
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    const v4, 0x3b03126f    # 0.002f

    .line 23
    .line 24
    .line 25
    cmpl-float v3, v3, v4

    .line 26
    .line 27
    if-gez v3, :cond_2

    .line 28
    .line 29
    cmpl-float v3, p1, v2

    .line 30
    .line 31
    if-nez v3, :cond_0

    .line 32
    .line 33
    cmpl-float v2, v0, v2

    .line 34
    .line 35
    if-nez v2, :cond_2

    .line 36
    .line 37
    :cond_0
    cmpl-float p1, p1, v1

    .line 38
    .line 39
    if-nez p1, :cond_1

    .line 40
    .line 41
    cmpl-float p1, v0, v1

    .line 42
    .line 43
    if-eqz p1, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/4 p1, 0x0

    .line 47
    return p1

    .line 48
    :cond_2
    :goto_0
    const/4 p1, 0x1

    .line 49
    return p1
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

.method public final i(F)Z
    .locals 5

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/i0;->y:F

    .line 2
    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    .line 5
    invoke-static {v1, p1}, Ljava/lang/Math;->min(FF)F

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-static {v2, p1}, Ljava/lang/Math;->max(FF)F

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/anagh/openliquid/internal/i0;->y:F

    .line 15
    .line 16
    sub-float v3, p1, v0

    .line 17
    .line 18
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    const v4, 0x3b03126f    # 0.002f

    .line 23
    .line 24
    .line 25
    cmpl-float v3, v3, v4

    .line 26
    .line 27
    if-gez v3, :cond_2

    .line 28
    .line 29
    cmpl-float v3, p1, v2

    .line 30
    .line 31
    if-nez v3, :cond_0

    .line 32
    .line 33
    cmpl-float v2, v0, v2

    .line 34
    .line 35
    if-nez v2, :cond_2

    .line 36
    .line 37
    :cond_0
    cmpl-float p1, p1, v1

    .line 38
    .line 39
    if-nez p1, :cond_1

    .line 40
    .line 41
    cmpl-float p1, v0, v1

    .line 42
    .line 43
    if-eqz p1, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/4 p1, 0x0

    .line 47
    return p1

    .line 48
    :cond_2
    :goto_0
    const/4 p1, 0x1

    .line 49
    return p1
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
