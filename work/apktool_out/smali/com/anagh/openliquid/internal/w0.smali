.class public final Lcom/anagh/openliquid/internal/w0;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# static fields
.field public static p:Lcom/anagh/openliquid/internal/v0;

.field public static q:J

.field public static r:Z


# instance fields
.field public k:Landroid/view/View;

.field public l:J

.field public m:J

.field public n:Z

.field public o:Z


# direct methods
.method public constructor <init>(Landroid/animation/ObjectAnimator;Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, -0x1

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/anagh/openliquid/internal/w0;->m:J

    .line 7
    .line 8
    iput-object p2, p0, Lcom/anagh/openliquid/internal/w0;->k:Landroid/view/View;

    .line 9
    .line 10
    invoke-virtual {p1, p0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 11
    .line 12
    .line 13
    return-void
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


# virtual methods
.method public final onAnimationStart(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/w0;->onAnimationUpdate(Landroid/animation/ValueAnimator;)V

    .line 7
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 6
    .line 7
    .line 8
    move-result-wide v2

    .line 9
    iget-wide v4, v1, Lcom/anagh/openliquid/internal/w0;->m:J

    .line 10
    .line 11
    const-wide/16 v6, -0x1

    .line 12
    .line 13
    cmp-long v8, v4, v6

    .line 14
    .line 15
    if-nez v8, :cond_0

    .line 16
    .line 17
    sget-wide v4, Lcom/anagh/openliquid/internal/w0;->q:J

    .line 18
    .line 19
    iput-wide v4, v1, Lcom/anagh/openliquid/internal/w0;->l:J

    .line 20
    .line 21
    iput-wide v2, v1, Lcom/anagh/openliquid/internal/w0;->m:J

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    goto/16 :goto_3

    .line 26
    .line 27
    :cond_0
    :goto_0
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->getCurrentPlayTime()J

    .line 28
    .line 29
    .line 30
    move-result-wide v4

    .line 31
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    const/high16 v7, 0x3f800000    # 1.0f

    .line 36
    .line 37
    invoke-static {v7, v6}, Ljava/lang/Float;->compare(FF)I

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    const/4 v7, 0x0

    .line 42
    const/4 v8, 0x1

    .line 43
    if-nez v6, :cond_1

    .line 44
    .line 45
    const/4 v6, 0x1

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    const/4 v6, 0x0

    .line 48
    :goto_1
    iget-boolean v9, v1, Lcom/anagh/openliquid/internal/w0;->n:Z

    .line 49
    .line 50
    if-nez v9, :cond_6

    .line 51
    .line 52
    sget-boolean v9, Lcom/anagh/openliquid/internal/w0;->r:Z

    .line 53
    .line 54
    if-eqz v9, :cond_6

    .line 55
    .line 56
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->getDuration()J

    .line 57
    .line 58
    .line 59
    move-result-wide v9

    .line 60
    cmp-long v11, v4, v9

    .line 61
    .line 62
    if-gez v11, :cond_6

    .line 63
    .line 64
    if-nez v6, :cond_6

    .line 65
    .line 66
    iput-boolean v8, v1, Lcom/anagh/openliquid/internal/w0;->n:Z

    .line 67
    .line 68
    sget-wide v9, Lcom/anagh/openliquid/internal/w0;->q:J

    .line 69
    .line 70
    iget-wide v11, v1, Lcom/anagh/openliquid/internal/w0;->l:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 71
    .line 72
    sub-long/2addr v9, v11

    .line 73
    iget-object v6, v1, Lcom/anagh/openliquid/internal/w0;->k:Landroid/view/View;

    .line 74
    .line 75
    const-wide/16 v13, 0x0

    .line 76
    .line 77
    cmp-long v15, v9, v13

    .line 78
    .line 79
    if-nez v15, :cond_2

    .line 80
    .line 81
    const-wide/16 v15, 0x3e8

    .line 82
    .line 83
    :try_start_1
    iget-wide v11, v1, Lcom/anagh/openliquid/internal/w0;->m:J

    .line 84
    .line 85
    add-long/2addr v11, v15

    .line 86
    cmp-long v17, v2, v11

    .line 87
    .line 88
    if-gez v17, :cond_3

    .line 89
    .line 90
    cmp-long v11, v4, v13

    .line 91
    .line 92
    if-lez v11, :cond_3

    .line 93
    .line 94
    invoke-virtual {v6}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-virtual {v2}, Landroid/view/View;->invalidate()V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, v13, v14}, Landroid/animation/ValueAnimator;->setCurrentPlayTime(J)V

    .line 102
    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_2
    const-wide/16 v15, 0x3e8

    .line 106
    .line 107
    :cond_3
    const-wide/16 v11, 0x1

    .line 108
    .line 109
    cmp-long v13, v9, v11

    .line 110
    .line 111
    if-nez v13, :cond_4

    .line 112
    .line 113
    iget-wide v9, v1, Lcom/anagh/openliquid/internal/w0;->m:J

    .line 114
    .line 115
    add-long v11, v9, v15

    .line 116
    .line 117
    cmp-long v14, v2, v11

    .line 118
    .line 119
    if-gez v14, :cond_4

    .line 120
    .line 121
    iget-boolean v11, v1, Lcom/anagh/openliquid/internal/w0;->o:Z

    .line 122
    .line 123
    if-nez v11, :cond_4

    .line 124
    .line 125
    const-wide/16 v11, 0x10

    .line 126
    .line 127
    add-long/2addr v9, v11

    .line 128
    cmp-long v14, v2, v9

    .line 129
    .line 130
    if-lez v14, :cond_4

    .line 131
    .line 132
    cmp-long v2, v4, v11

    .line 133
    .line 134
    if-lez v2, :cond_4

    .line 135
    .line 136
    invoke-virtual {v0, v11, v12}, Landroid/animation/ValueAnimator;->setCurrentPlayTime(J)V

    .line 137
    .line 138
    .line 139
    iput-boolean v8, v1, Lcom/anagh/openliquid/internal/w0;->o:Z

    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_4
    if-lez v13, :cond_5

    .line 143
    .line 144
    new-instance v2, Lcom/anagh/openliquid/internal/y1;

    .line 145
    .line 146
    const/4 v3, 0x3

    .line 147
    invoke-direct {v2, v3, v1, v0}, Lcom/anagh/openliquid/internal/y1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v6, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 151
    .line 152
    .line 153
    :cond_5
    :goto_2
    iput-boolean v7, v1, Lcom/anagh/openliquid/internal/w0;->n:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 154
    .line 155
    return-void

    .line 156
    :goto_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    :cond_6
    return-void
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
.end method
