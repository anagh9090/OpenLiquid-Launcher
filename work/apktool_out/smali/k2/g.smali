.class public final Lk2/g;
.super Lk2/o;
.source "SourceFile"


# instance fields
.field public final synthetic o:I

.field public final synthetic p:Ljava/lang/Object;

.field public final synthetic q:Lk2/r;


# direct methods
.method public synthetic constructor <init>(Lk2/r;Landroid/os/Bundle;I)V
    .locals 0

    .line 1
    iput p3, p0, Lk2/g;->o:I

    iput-object p1, p0, Lk2/g;->q:Lk2/r;

    iput-object p2, p0, Lk2/g;->p:Ljava/lang/Object;

    const/4 p2, 0x1

    invoke-direct {p0, p1, p2}, Lk2/o;-><init>(Lk2/r;Z)V

    return-void
.end method

.method public constructor <init>(Lk2/r;Ljava/lang/Exception;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lk2/g;->o:I

    .line 2
    iput-object p1, p0, Lk2/g;->q:Lk2/r;

    iput-object p2, p0, Lk2/g;->p:Ljava/lang/Object;

    const/4 p2, 0x0

    invoke-direct {p0, p1, p2}, Lk2/o;-><init>(Lk2/r;Z)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 6

    .line 1
    iget v0, p0, Lk2/g;->o:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lk2/g;->q:Lk2/r;

    .line 7
    .line 8
    iget-object v0, v0, Lk2/r;->h:Lk2/e;

    .line 9
    .line 10
    invoke-static {v0}, LW1/w;->e(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lk2/g;->p:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Ljava/lang/Exception;

    .line 16
    .line 17
    new-instance v2, Ld2/b;

    .line 18
    .line 19
    invoke-direct {v2, v1}, Ld2/b;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    new-instance v1, Ld2/b;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-direct {v1, v3}, Ld2/b;-><init>(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    new-instance v4, Ld2/b;

    .line 29
    .line 30
    invoke-direct {v4, v3}, Ld2/b;-><init>(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    check-cast v0, Lk2/c;

    .line 34
    .line 35
    invoke-virtual {v0}, Lk2/c;->O()Landroid/os/Parcel;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    const/4 v5, 0x5

    .line 40
    invoke-virtual {v3, v5}, Landroid/os/Parcel;->writeInt(I)V

    .line 41
    .line 42
    .line 43
    const-string v5, "Error with data collection. Data lost."

    .line 44
    .line 45
    invoke-virtual {v3, v5}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-static {v3, v2}, Lk2/a;->b(Landroid/os/Parcel;Landroid/os/IInterface;)V

    .line 49
    .line 50
    .line 51
    invoke-static {v3, v1}, Lk2/a;->b(Landroid/os/Parcel;Landroid/os/IInterface;)V

    .line 52
    .line 53
    .line 54
    invoke-static {v3, v4}, Lk2/a;->b(Landroid/os/Parcel;Landroid/os/IInterface;)V

    .line 55
    .line 56
    .line 57
    const/16 v1, 0x21

    .line 58
    .line 59
    invoke-virtual {v0, v3, v1}, Lk2/c;->Q(Landroid/os/Parcel;I)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :pswitch_0
    iget-object v0, p0, Lk2/g;->q:Lk2/r;

    .line 64
    .line 65
    iget-object v0, v0, Lk2/r;->h:Lk2/e;

    .line 66
    .line 67
    invoke-static {v0}, LW1/w;->e(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iget-object v1, p0, Lk2/g;->p:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v1, Landroid/os/Bundle;

    .line 73
    .line 74
    iget-wide v2, p0, Lk2/o;->k:J

    .line 75
    .line 76
    check-cast v0, Lk2/c;

    .line 77
    .line 78
    invoke-virtual {v0}, Lk2/c;->O()Landroid/os/Parcel;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-static {v4, v1}, Lk2/a;->a(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v4, v2, v3}, Landroid/os/Parcel;->writeLong(J)V

    .line 86
    .line 87
    .line 88
    const/16 v1, 0x2c

    .line 89
    .line 90
    invoke-virtual {v0, v4, v1}, Lk2/c;->Q(Landroid/os/Parcel;I)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :pswitch_1
    iget-object v0, p0, Lk2/g;->q:Lk2/r;

    .line 95
    .line 96
    iget-object v0, v0, Lk2/r;->h:Lk2/e;

    .line 97
    .line 98
    invoke-static {v0}, LW1/w;->e(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    iget-object v1, p0, Lk2/g;->p:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v1, Landroid/os/Bundle;

    .line 104
    .line 105
    iget-wide v2, p0, Lk2/o;->k:J

    .line 106
    .line 107
    check-cast v0, Lk2/c;

    .line 108
    .line 109
    invoke-virtual {v0}, Lk2/c;->O()Landroid/os/Parcel;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    invoke-static {v4, v1}, Lk2/a;->a(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v4, v2, v3}, Landroid/os/Parcel;->writeLong(J)V

    .line 117
    .line 118
    .line 119
    const/16 v1, 0x8

    .line 120
    .line 121
    invoke-virtual {v0, v4, v1}, Lk2/c;->Q(Landroid/os/Parcel;I)V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
