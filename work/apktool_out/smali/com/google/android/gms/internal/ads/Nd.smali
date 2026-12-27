.class public final synthetic Lcom/google/android/gms/internal/ads/Nd;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/google/android/gms/internal/ads/Pd;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/Pd;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/google/android/gms/internal/ads/Nd;->k:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Nd;->l:Lcom/google/android/gms/internal/ads/Pd;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/Nd;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Nd;->l:Lcom/google/android/gms/internal/ads/Pd;

    .line 7
    .line 8
    iget-boolean v1, v0, Lcom/google/android/gms/internal/ads/Pd;->r:Z

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/Pd;->A:Landroid/widget/ImageView;

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/Pd;->l:Landroid/widget/FrameLayout;

    .line 21
    .line 22
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/Pd;->q:Lcom/google/android/gms/internal/ads/Md;

    .line 26
    .line 27
    if-nez v1, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/Pd;->z:Landroid/graphics/Bitmap;

    .line 31
    .line 32
    if-eqz v2, :cond_4

    .line 33
    .line 34
    sget-object v2, LA1/r;->A:LA1/r;

    .line 35
    .line 36
    iget-object v3, v2, LA1/r;->j:La2/a;

    .line 37
    .line 38
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 42
    .line 43
    .line 44
    move-result-wide v3

    .line 45
    iget-object v5, v0, Lcom/google/android/gms/internal/ads/Pd;->z:Landroid/graphics/Bitmap;

    .line 46
    .line 47
    invoke-virtual {v1, v5}, Landroid/view/TextureView;->getBitmap(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    if-eqz v1, :cond_2

    .line 52
    .line 53
    const/4 v1, 0x1

    .line 54
    iput-boolean v1, v0, Lcom/google/android/gms/internal/ads/Pd;->B:Z

    .line 55
    .line 56
    :cond_2
    iget-object v1, v2, LA1/r;->j:La2/a;

    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 62
    .line 63
    .line 64
    move-result-wide v1

    .line 65
    sub-long/2addr v1, v3

    .line 66
    invoke-static {}, Lcom/google/android/gms/ads/internal/util/E;->l()Z

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    if-eqz v3, :cond_3

    .line 71
    .line 72
    new-instance v3, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    const-string v4, "Spinner frame grab took "

    .line 75
    .line 76
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    const-string v4, "ms"

    .line 83
    .line 84
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    invoke-static {v3}, Lcom/google/android/gms/ads/internal/util/E;->k(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    :cond_3
    iget-wide v3, v0, Lcom/google/android/gms/internal/ads/Pd;->p:J

    .line 95
    .line 96
    cmp-long v5, v1, v3

    .line 97
    .line 98
    if-lez v5, :cond_4

    .line 99
    .line 100
    const-string v3, "Spinner frame grab crossed jank threshold! Suspending spinner."

    .line 101
    .line 102
    invoke-static {v3}, LE1/k;->h(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    const/4 v3, 0x0

    .line 106
    iput-boolean v3, v0, Lcom/google/android/gms/internal/ads/Pd;->u:Z

    .line 107
    .line 108
    const/4 v3, 0x0

    .line 109
    iput-object v3, v0, Lcom/google/android/gms/internal/ads/Pd;->z:Landroid/graphics/Bitmap;

    .line 110
    .line 111
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/Pd;->n:Lcom/google/android/gms/internal/ads/z7;

    .line 112
    .line 113
    if-eqz v0, :cond_4

    .line 114
    .line 115
    const-string v3, "spinner_jank"

    .line 116
    .line 117
    invoke-static {v1, v2}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-virtual {v0, v3, v1}, Lcom/google/android/gms/internal/ads/z7;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    :cond_4
    :goto_0
    return-void

    .line 125
    :pswitch_0
    const/4 v0, 0x0

    .line 126
    new-array v0, v0, [Ljava/lang/String;

    .line 127
    .line 128
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/Nd;->l:Lcom/google/android/gms/internal/ads/Pd;

    .line 129
    .line 130
    const-string v2, "surfaceDestroyed"

    .line 131
    .line 132
    invoke-virtual {v1, v2, v0}, Lcom/google/android/gms/internal/ads/Pd;->c(Ljava/lang/String;[Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :pswitch_1
    const/4 v0, 0x0

    .line 137
    new-array v0, v0, [Ljava/lang/String;

    .line 138
    .line 139
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/Nd;->l:Lcom/google/android/gms/internal/ads/Pd;

    .line 140
    .line 141
    const-string v2, "surfaceCreated"

    .line 142
    .line 143
    invoke-virtual {v1, v2, v0}, Lcom/google/android/gms/internal/ads/Pd;->c(Ljava/lang/String;[Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    return-void

    .line 147
    :pswitch_2
    const/4 v0, 0x0

    .line 148
    new-array v0, v0, [Ljava/lang/String;

    .line 149
    .line 150
    const-string v1, "firstFrameRendered"

    .line 151
    .line 152
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/Nd;->l:Lcom/google/android/gms/internal/ads/Pd;

    .line 153
    .line 154
    invoke-virtual {v2, v1, v0}, Lcom/google/android/gms/internal/ads/Pd;->c(Ljava/lang/String;[Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    return-void

    .line 158
    nop

    .line 159
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
