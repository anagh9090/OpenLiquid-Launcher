.class public final synthetic Lcom/anagh/weather/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj4/b;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/weather/WeatherFragment;

.field public final synthetic m:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/weather/WeatherFragment;Landroid/content/Context;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/anagh/weather/j;->k:I

    iput-object p1, p0, Lcom/anagh/weather/j;->l:Lcom/anagh/weather/WeatherFragment;

    iput-object p2, p0, Lcom/anagh/weather/j;->m:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final f(Ljava/lang/Object;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/anagh/weather/j;->m:Landroid/content/Context;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    iget-object v3, p0, Lcom/anagh/weather/j;->l:Lcom/anagh/weather/WeatherFragment;

    .line 6
    .line 7
    iget v4, p0, Lcom/anagh/weather/j;->k:I

    .line 8
    .line 9
    packed-switch v4, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast p1, [Z

    .line 13
    .line 14
    sget-object v4, Lcom/anagh/weather/WeatherFragment;->Y0:LJ4/b;

    .line 15
    .line 16
    invoke-virtual {v3}, Lcom/anagh/weather/WeatherFragment;->g0()Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-nez v4, :cond_0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    const/4 v4, 0x0

    .line 24
    aget-boolean v4, p1, v4

    .line 25
    .line 26
    aget-boolean v5, p1, v2

    .line 27
    .line 28
    aget-boolean p1, p1, v1

    .line 29
    .line 30
    if-nez v4, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    if-eqz v5, :cond_3

    .line 34
    .line 35
    invoke-static {v0}, Lcom/anagh/weather/network/n;->v(Landroid/content/Context;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    iput-boolean p1, v3, Lcom/anagh/weather/WeatherFragment;->G0:Z

    .line 40
    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    sget-object p1, Lcom/anagh/weather/network/d;->l:Lcom/anagh/weather/network/d;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    sget-object p1, Lcom/anagh/weather/network/d;->k:Lcom/anagh/weather/network/d;

    .line 47
    .line 48
    :goto_0
    iget-object v1, v3, Lcom/anagh/weather/WeatherFragment;->L0:Lcom/anagh/weather/network/OpenWeather;

    .line 49
    .line 50
    invoke-virtual {v1, p1}, Lcom/anagh/weather/network/OpenWeather;->setUnit(Lcom/anagh/weather/network/d;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1, v0, v3}, Lcom/anagh/weather/network/OpenWeather;->requestWeatherSmartRefresh(Landroid/content/Context;Lcom/anagh/weather/network/o;)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_3
    if-eqz p1, :cond_4

    .line 58
    .line 59
    invoke-virtual {v3}, Lcom/anagh/weather/WeatherFragment;->c0()V

    .line 60
    .line 61
    .line 62
    :cond_4
    iget-boolean p1, v3, Lcom/anagh/weather/WeatherFragment;->K0:Z

    .line 63
    .line 64
    if-nez p1, :cond_5

    .line 65
    .line 66
    iput-boolean v2, v3, Lcom/anagh/weather/WeatherFragment;->K0:Z

    .line 67
    .line 68
    invoke-virtual {v3}, Lcom/anagh/weather/WeatherFragment;->b0()Z

    .line 69
    .line 70
    .line 71
    :cond_5
    :goto_1
    return-void

    .line 72
    :pswitch_0
    check-cast p1, Ljava/lang/Integer;

    .line 73
    .line 74
    sget-object v4, Lcom/anagh/weather/WeatherFragment;->Y0:LJ4/b;

    .line 75
    .line 76
    invoke-virtual {v3}, Lcom/anagh/weather/WeatherFragment;->g0()Z

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    if-nez v4, :cond_6

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_6
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    if-nez v4, :cond_7

    .line 88
    .line 89
    invoke-static {v0}, Lcom/anagh/weather/network/n;->f(Landroid/content/Context;)J

    .line 90
    .line 91
    .line 92
    move-result-wide v0

    .line 93
    iput-wide v0, v3, Lcom/anagh/weather/WeatherFragment;->I0:J

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-ne v0, v2, :cond_8

    .line 101
    .line 102
    invoke-virtual {v3}, Lcom/anagh/weather/WeatherFragment;->j0()V

    .line 103
    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_8
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    if-ne v0, v1, :cond_9

    .line 111
    .line 112
    invoke-virtual {v3}, Lcom/anagh/weather/WeatherFragment;->c0()V

    .line 113
    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_9
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    const/4 v0, 0x3

    .line 121
    if-ne p1, v0, :cond_a

    .line 122
    .line 123
    invoke-virtual {v3}, Lcom/anagh/weather/WeatherFragment;->c0()V

    .line 124
    .line 125
    .line 126
    :cond_a
    iget-boolean p1, v3, Lcom/anagh/weather/WeatherFragment;->K0:Z

    .line 127
    .line 128
    if-nez p1, :cond_b

    .line 129
    .line 130
    iput-boolean v2, v3, Lcom/anagh/weather/WeatherFragment;->K0:Z

    .line 131
    .line 132
    invoke-virtual {v3}, Lcom/anagh/weather/WeatherFragment;->b0()Z

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    if-nez p1, :cond_b

    .line 137
    .line 138
    invoke-virtual {v3}, Lcom/anagh/weather/WeatherFragment;->j0()V

    .line 139
    .line 140
    .line 141
    :cond_b
    :goto_2
    return-void

    .line 142
    nop

    .line 143
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
.end method
