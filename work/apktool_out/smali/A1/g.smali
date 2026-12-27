.class public final synthetic LA1/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Z

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ZI)V
    .locals 0

    .line 1
    iput p3, p0, LA1/g;->k:I

    iput-object p1, p0, LA1/g;->m:Ljava/lang/Object;

    iput-boolean p2, p0, LA1/g;->l:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget-boolean v0, p0, LA1/g;->l:Z

    .line 2
    .line 3
    iget-object v1, p0, LA1/g;->m:Ljava/lang/Object;

    .line 4
    .line 5
    iget v2, p0, LA1/g;->k:I

    .line 6
    .line 7
    packed-switch v2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Lcom/google/android/gms/internal/ads/p;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget v2, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 16
    .line 17
    iget-object v1, v1, Lcom/google/android/gms/internal/ads/p;->b:Lcom/google/android/gms/internal/ads/WC;

    .line 18
    .line 19
    iget-object v1, v1, Lcom/google/android/gms/internal/ads/WC;->k:Lcom/google/android/gms/internal/ads/ZC;

    .line 20
    .line 21
    iget-boolean v2, v1, Lcom/google/android/gms/internal/ads/ZC;->W:Z

    .line 22
    .line 23
    if-ne v2, v0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iput-boolean v0, v1, Lcom/google/android/gms/internal/ads/ZC;->W:Z

    .line 27
    .line 28
    new-instance v2, Lcom/google/android/gms/internal/ads/Gy;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/google/android/gms/internal/ads/Gy;-><init>(Z)V

    .line 31
    .line 32
    .line 33
    const/16 v0, 0x17

    .line 34
    .line 35
    iget-object v1, v1, Lcom/google/android/gms/internal/ads/ZC;->v:Lcom/google/android/gms/internal/ads/qm;

    .line 36
    .line 37
    invoke-virtual {v1, v0, v2}, Lcom/google/android/gms/internal/ads/qm;->c(ILcom/google/android/gms/internal/ads/Ul;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/qm;->b()V

    .line 41
    .line 42
    .line 43
    :goto_0
    return-void

    .line 44
    :pswitch_0
    check-cast v1, Lcom/google/android/gms/internal/ads/Cj;

    .line 45
    .line 46
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/Cj;->u:Lcom/google/android/gms/internal/ads/x5;

    .line 47
    .line 48
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/Yj;->c()Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/Cj;->u:Lcom/google/android/gms/internal/ads/x5;

    .line 53
    .line 54
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/Yj;->l()Ljava/util/Map;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/Cj;->u:Lcom/google/android/gms/internal/ads/x5;

    .line 59
    .line 60
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/Yj;->o()Ljava/util/Map;

    .line 61
    .line 62
    .line 63
    move-result-object v6

    .line 64
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/Cj;->p()Landroid/widget/ImageView$ScaleType;

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    const/4 v3, 0x0

    .line 69
    iget-boolean v7, p0, LA1/g;->l:Z

    .line 70
    .line 71
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Cj;->l:Lcom/google/android/gms/internal/ads/Jj;

    .line 72
    .line 73
    const/4 v9, 0x0

    .line 74
    invoke-interface/range {v2 .. v9}, Lcom/google/android/gms/internal/ads/Jj;->f(Landroid/view/View;Landroid/view/View;Ljava/util/Map;Ljava/util/Map;ZLandroid/widget/ImageView$ScaleType;I)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :pswitch_1
    check-cast v1, Lcom/google/android/gms/internal/ads/qb;

    .line 79
    .line 80
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/qb;->u(Z)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :pswitch_2
    check-cast v1, Lcom/bumptech/glide/manager/v;

    .line 85
    .line 86
    iget-object v1, v1, Lcom/bumptech/glide/manager/v;->l:Lcom/bumptech/glide/manager/s;

    .line 87
    .line 88
    invoke-virtual {v1, v0}, Lcom/bumptech/glide/manager/s;->a(Z)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :pswitch_3
    check-cast v1, Landroidx/work/impl/constraints/trackers/e;

    .line 93
    .line 94
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    invoke-static {}, Ls1/m;->a()V

    .line 98
    .line 99
    .line 100
    iget-object v1, v1, Landroidx/work/impl/constraints/trackers/e;->b:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v1, LV0/b;

    .line 103
    .line 104
    iget-boolean v2, v1, LV0/b;->k:Z

    .line 105
    .line 106
    iput-boolean v0, v1, LV0/b;->k:Z

    .line 107
    .line 108
    if-eq v2, v0, :cond_1

    .line 109
    .line 110
    iget-object v1, v1, LV0/b;->l:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v1, Lcom/bumptech/glide/manager/s;

    .line 113
    .line 114
    invoke-virtual {v1, v0}, Lcom/bumptech/glide/manager/s;->a(Z)V

    .line 115
    .line 116
    .line 117
    :cond_1
    return-void

    .line 118
    :pswitch_4
    check-cast v1, LK1/s;

    .line 119
    .line 120
    const/4 v2, 0x0

    .line 121
    invoke-virtual {v1, v0, v2}, LK1/s;->e(ZZ)V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :pswitch_5
    check-cast v1, LA1/h;

    .line 126
    .line 127
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 128
    .line 129
    .line 130
    move-result-wide v2

    .line 131
    :try_start_0
    iget-object v4, v1, LA1/h;->v:LE1/a;

    .line 132
    .line 133
    iget-object v4, v4, LE1/a;->k:Ljava/lang/String;

    .line 134
    .line 135
    iget-object v5, v1, LA1/h;->t:Landroid/content/Context;

    .line 136
    .line 137
    invoke-virtual {v5}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 138
    .line 139
    .line 140
    move-result-object v6

    .line 141
    if-nez v6, :cond_2

    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_2
    move-object v5, v6

    .line 145
    :goto_1
    iget-boolean v6, v1, LA1/h;->w:Z

    .line 146
    .line 147
    invoke-static {v5, v4, v0, v6}, Lcom/google/android/gms/internal/ads/H4;->i(Landroid/content/Context;Ljava/lang/String;ZZ)Lcom/google/android/gms/internal/ads/H4;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/H4;->m()V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 152
    .line 153
    .line 154
    goto :goto_2

    .line 155
    :catch_0
    move-exception v0

    .line 156
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 157
    .line 158
    .line 159
    move-result-wide v4

    .line 160
    sub-long/2addr v4, v2

    .line 161
    iget-object v1, v1, LA1/h;->r:LV0/b;

    .line 162
    .line 163
    const/16 v2, 0x7eb

    .line 164
    .line 165
    invoke-virtual {v1, v2, v4, v5, v0}, LV0/b;->g(IJLjava/lang/Exception;)V

    .line 166
    .line 167
    .line 168
    :goto_2
    return-void

    .line 169
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
