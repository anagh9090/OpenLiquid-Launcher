.class public final synthetic Lcom/anagh/weather/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/weather/WeatherFragment;

.field public final synthetic m:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/weather/WeatherFragment;Landroid/content/Context;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/anagh/weather/i;->k:I

    iput-object p1, p0, Lcom/anagh/weather/i;->l:Lcom/anagh/weather/WeatherFragment;

    iput-object p2, p0, Lcom/anagh/weather/i;->m:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x3

    .line 5
    iget-object v3, v0, Lcom/anagh/weather/i;->l:Lcom/anagh/weather/WeatherFragment;

    .line 6
    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    iget v6, v0, Lcom/anagh/weather/i;->k:I

    .line 10
    .line 11
    packed-switch v6, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    sget-object v6, Lcom/anagh/weather/WeatherFragment;->Y0:LJ4/b;

    .line 15
    .line 16
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    iget-object v7, v0, Lcom/anagh/weather/i;->m:Landroid/content/Context;

    .line 20
    .line 21
    invoke-static {v7}, Lcom/anagh/weather/network/c;->c(Landroid/content/Context;)Z

    .line 22
    .line 23
    .line 24
    move-result v6

    .line 25
    if-eqz v6, :cond_0

    .line 26
    .line 27
    invoke-virtual {v3}, Lcom/anagh/weather/WeatherFragment;->f0()Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_0

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v3, 0x0

    .line 36
    :goto_0
    if-eqz v6, :cond_2

    .line 37
    .line 38
    if-nez v3, :cond_2

    .line 39
    .line 40
    invoke-static {v7}, Lcom/anagh/weather/network/n;->k(Landroid/content/Context;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v9

    .line 44
    invoke-static {}, Lcom/anagh/weather/network/n;->e()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v10

    .line 48
    invoke-static {v7}, Lcom/anagh/weather/network/n;->l(Landroid/content/Context;)J

    .line 49
    .line 50
    .line 51
    move-result-wide v11

    .line 52
    const/4 v8, 0x1

    .line 53
    const-wide/16 v13, 0x0

    .line 54
    .line 55
    const-wide/16 v15, 0x0

    .line 56
    .line 57
    invoke-static/range {v7 .. v16}, Lcom/anagh/weather/network/n;->t(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;JDD)Z

    .line 58
    .line 59
    .line 60
    move-result v8

    .line 61
    if-eqz v8, :cond_1

    .line 62
    .line 63
    const/4 v8, 0x2

    .line 64
    invoke-static/range {v7 .. v16}, Lcom/anagh/weather/network/n;->t(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;JDD)Z

    .line 65
    .line 66
    .line 67
    move-result v8

    .line 68
    if-eqz v8, :cond_1

    .line 69
    .line 70
    const/4 v8, 0x3

    .line 71
    invoke-static/range {v7 .. v16}, Lcom/anagh/weather/network/n;->t(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;JDD)Z

    .line 72
    .line 73
    .line 74
    move-result v8

    .line 75
    if-eqz v8, :cond_1

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_1
    invoke-static {v7}, Lcom/anagh/weather/network/n;->n(Landroid/content/Context;)[D

    .line 79
    .line 80
    .line 81
    move-result-object v7

    .line 82
    if-eqz v7, :cond_2

    .line 83
    .line 84
    const/4 v7, 0x1

    .line 85
    goto :goto_2

    .line 86
    :cond_2
    :goto_1
    const/4 v7, 0x0

    .line 87
    :goto_2
    new-array v2, v2, [Z

    .line 88
    .line 89
    aput-boolean v6, v2, v5

    .line 90
    .line 91
    aput-boolean v3, v2, v4

    .line 92
    .line 93
    aput-boolean v7, v2, v1

    .line 94
    .line 95
    return-object v2

    .line 96
    :pswitch_0
    sget-object v6, Lcom/anagh/weather/WeatherFragment;->Y0:LJ4/b;

    .line 97
    .line 98
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    .line 100
    .line 101
    iget-object v7, v0, Lcom/anagh/weather/i;->m:Landroid/content/Context;

    .line 102
    .line 103
    invoke-static {v7}, Lcom/anagh/weather/network/n;->k(Landroid/content/Context;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v9

    .line 107
    invoke-static {}, Lcom/anagh/weather/network/n;->e()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v10

    .line 111
    invoke-static {v7}, Lcom/anagh/weather/network/n;->l(Landroid/content/Context;)J

    .line 112
    .line 113
    .line 114
    move-result-wide v11

    .line 115
    const/4 v8, 0x1

    .line 116
    const-wide/16 v13, 0x0

    .line 117
    .line 118
    const-wide/16 v15, 0x0

    .line 119
    .line 120
    invoke-static/range {v7 .. v16}, Lcom/anagh/weather/network/n;->t(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;JDD)Z

    .line 121
    .line 122
    .line 123
    move-result v6

    .line 124
    if-eqz v6, :cond_3

    .line 125
    .line 126
    const/4 v8, 0x2

    .line 127
    invoke-static/range {v7 .. v16}, Lcom/anagh/weather/network/n;->t(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;JDD)Z

    .line 128
    .line 129
    .line 130
    move-result v6

    .line 131
    if-eqz v6, :cond_3

    .line 132
    .line 133
    const/4 v8, 0x3

    .line 134
    invoke-static/range {v7 .. v16}, Lcom/anagh/weather/network/n;->t(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;JDD)Z

    .line 135
    .line 136
    .line 137
    move-result v6

    .line 138
    if-eqz v6, :cond_3

    .line 139
    .line 140
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    goto :goto_4

    .line 145
    :cond_3
    invoke-static {v7}, Lcom/anagh/weather/network/c;->c(Landroid/content/Context;)Z

    .line 146
    .line 147
    .line 148
    move-result v5

    .line 149
    if-nez v5, :cond_4

    .line 150
    .line 151
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    goto :goto_4

    .line 156
    :cond_4
    invoke-virtual {v3}, Lcom/anagh/weather/WeatherFragment;->f0()Z

    .line 157
    .line 158
    .line 159
    move-result v3

    .line 160
    if-eqz v3, :cond_5

    .line 161
    .line 162
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    goto :goto_4

    .line 167
    :cond_5
    invoke-static {v7}, Lcom/anagh/weather/network/n;->n(Landroid/content/Context;)[D

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    if-eqz v1, :cond_6

    .line 172
    .line 173
    goto :goto_3

    .line 174
    :cond_6
    const/4 v2, 0x4

    .line 175
    :goto_3
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    :goto_4
    return-object v1

    .line 180
    nop

    .line 181
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
