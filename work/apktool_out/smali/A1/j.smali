.class public final LA1/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LA1/j;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(LW1/h;Landroid/os/Parcel;I)V
    .locals 4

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
    iget v1, p0, LW1/h;->k:I

    .line 13
    .line 14
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    invoke-static {p1, v1, v2}, Landroid/support/v4/media/session/i;->f0(Landroid/os/Parcel;II)V

    .line 19
    .line 20
    .line 21
    iget v1, p0, LW1/h;->l:I

    .line 22
    .line 23
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x3

    .line 27
    invoke-static {p1, v1, v2}, Landroid/support/v4/media/session/i;->f0(Landroid/os/Parcel;II)V

    .line 28
    .line 29
    .line 30
    iget v1, p0, LW1/h;->m:I

    .line 31
    .line 32
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, LW1/h;->n:Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {p1, v2, v1}, Landroid/support/v4/media/session/i;->W(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const/4 v1, 0x5

    .line 41
    iget-object v3, p0, LW1/h;->o:Landroid/os/IBinder;

    .line 42
    .line 43
    invoke-static {p1, v1, v3}, Landroid/support/v4/media/session/i;->U(Landroid/os/Parcel;ILandroid/os/IBinder;)V

    .line 44
    .line 45
    .line 46
    const/4 v1, 0x6

    .line 47
    iget-object v3, p0, LW1/h;->p:[Lcom/google/android/gms/common/api/Scope;

    .line 48
    .line 49
    invoke-static {p1, v1, v3, p2}, Landroid/support/v4/media/session/i;->Z(Landroid/os/Parcel;I[Landroid/os/Parcelable;I)V

    .line 50
    .line 51
    .line 52
    const/4 v1, 0x7

    .line 53
    iget-object v3, p0, LW1/h;->q:Landroid/os/Bundle;

    .line 54
    .line 55
    invoke-static {p1, v1, v3}, Landroid/support/v4/media/session/i;->S(Landroid/os/Parcel;ILandroid/os/Bundle;)V

    .line 56
    .line 57
    .line 58
    const/16 v1, 0x8

    .line 59
    .line 60
    iget-object v3, p0, LW1/h;->r:Landroid/accounts/Account;

    .line 61
    .line 62
    invoke-static {p1, v1, v3, p2}, Landroid/support/v4/media/session/i;->V(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 63
    .line 64
    .line 65
    const/16 v1, 0xa

    .line 66
    .line 67
    iget-object v3, p0, LW1/h;->s:[LT1/d;

    .line 68
    .line 69
    invoke-static {p1, v1, v3, p2}, Landroid/support/v4/media/session/i;->Z(Landroid/os/Parcel;I[Landroid/os/Parcelable;I)V

    .line 70
    .line 71
    .line 72
    const/16 v1, 0xb

    .line 73
    .line 74
    iget-object v3, p0, LW1/h;->t:[LT1/d;

    .line 75
    .line 76
    invoke-static {p1, v1, v3, p2}, Landroid/support/v4/media/session/i;->Z(Landroid/os/Parcel;I[Landroid/os/Parcelable;I)V

    .line 77
    .line 78
    .line 79
    const/16 p2, 0xc

    .line 80
    .line 81
    invoke-static {p1, p2, v2}, Landroid/support/v4/media/session/i;->f0(Landroid/os/Parcel;II)V

    .line 82
    .line 83
    .line 84
    iget-boolean p2, p0, LW1/h;->u:Z

    .line 85
    .line 86
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 87
    .line 88
    .line 89
    const/16 p2, 0xd

    .line 90
    .line 91
    invoke-static {p1, p2, v2}, Landroid/support/v4/media/session/i;->f0(Landroid/os/Parcel;II)V

    .line 92
    .line 93
    .line 94
    iget p2, p0, LW1/h;->v:I

    .line 95
    .line 96
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 97
    .line 98
    .line 99
    iget-boolean p2, p0, LW1/h;->w:Z

    .line 100
    .line 101
    const/16 v1, 0xe

    .line 102
    .line 103
    invoke-static {p1, v1, v2}, Landroid/support/v4/media/session/i;->f0(Landroid/os/Parcel;II)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 107
    .line 108
    .line 109
    const/16 p2, 0xf

    .line 110
    .line 111
    iget-object p0, p0, LW1/h;->x:Ljava/lang/String;

    .line 112
    .line 113
    invoke-static {p1, p2, p0}, Landroid/support/v4/media/session/i;->W(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-static {p1, v0}, Landroid/support/v4/media/session/i;->d0(Landroid/os/Parcel;I)V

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
.end method


# virtual methods
.method public final createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, LA1/j;->a:I

    .line 6
    .line 7
    packed-switch v2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    new-instance v2, Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;

    .line 11
    .line 12
    invoke-direct {v2, v1}, Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;-><init>(Landroid/os/Parcel;)V

    .line 13
    .line 14
    .line 15
    return-object v2

    .line 16
    :pswitch_0
    new-instance v2, Landroid/support/v4/media/RatingCompat;

    .line 17
    .line 18
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    invoke-virtual {v1}, Landroid/os/Parcel;->readFloat()F

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-direct {v2, v3, v1}, Landroid/support/v4/media/RatingCompat;-><init>(IF)V

    .line 27
    .line 28
    .line 29
    return-object v2

    .line 30
    :pswitch_1
    new-instance v2, Landroid/support/v4/media/MediaMetadataCompat;

    .line 31
    .line 32
    invoke-direct {v2, v1}, Landroid/support/v4/media/MediaMetadataCompat;-><init>(Landroid/os/Parcel;)V

    .line 33
    .line 34
    .line 35
    return-object v2

    .line 36
    :pswitch_2
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 37
    .line 38
    sget-object v3, Landroid/media/MediaDescription;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 39
    .line 40
    invoke-interface {v3, v1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    if-eqz v1, :cond_5

    .line 45
    .line 46
    move-object v4, v1

    .line 47
    check-cast v4, Landroid/media/MediaDescription;

    .line 48
    .line 49
    invoke-virtual {v4}, Landroid/media/MediaDescription;->getMediaId()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    invoke-virtual {v4}, Landroid/media/MediaDescription;->getTitle()Ljava/lang/CharSequence;

    .line 54
    .line 55
    .line 56
    move-result-object v7

    .line 57
    invoke-virtual {v4}, Landroid/media/MediaDescription;->getSubtitle()Ljava/lang/CharSequence;

    .line 58
    .line 59
    .line 60
    move-result-object v8

    .line 61
    invoke-virtual {v4}, Landroid/media/MediaDescription;->getDescription()Ljava/lang/CharSequence;

    .line 62
    .line 63
    .line 64
    move-result-object v9

    .line 65
    invoke-virtual {v4}, Landroid/media/MediaDescription;->getIconBitmap()Landroid/graphics/Bitmap;

    .line 66
    .line 67
    .line 68
    move-result-object v10

    .line 69
    invoke-virtual {v4}, Landroid/media/MediaDescription;->getIconUri()Landroid/net/Uri;

    .line 70
    .line 71
    .line 72
    move-result-object v11

    .line 73
    invoke-virtual {v4}, Landroid/media/MediaDescription;->getExtras()Landroid/os/Bundle;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    const-string v12, "android.support.v4.media.description.MEDIA_URI"

    .line 78
    .line 79
    if-eqz v5, :cond_0

    .line 80
    .line 81
    invoke-static {v5}, Landroid/support/v4/media/session/i;->k(Landroid/os/Bundle;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v5, v12}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 85
    .line 86
    .line 87
    move-result-object v13

    .line 88
    check-cast v13, Landroid/net/Uri;

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_0
    const/4 v13, 0x0

    .line 92
    :goto_0
    if-eqz v13, :cond_2

    .line 93
    .line 94
    const-string v14, "android.support.v4.media.description.NULL_BUNDLE_FLAG"

    .line 95
    .line 96
    invoke-virtual {v5, v14}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 97
    .line 98
    .line 99
    move-result v15

    .line 100
    if-eqz v15, :cond_1

    .line 101
    .line 102
    invoke-virtual {v5}, Landroid/os/BaseBundle;->size()I

    .line 103
    .line 104
    .line 105
    move-result v15

    .line 106
    const/4 v3, 0x2

    .line 107
    if-ne v15, v3, :cond_1

    .line 108
    .line 109
    const/4 v12, 0x0

    .line 110
    goto :goto_1

    .line 111
    :cond_1
    invoke-virtual {v5, v12}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v5, v14}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    :cond_2
    move-object v12, v5

    .line 118
    :goto_1
    if-eqz v13, :cond_3

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_3
    const/16 v3, 0x17

    .line 122
    .line 123
    if-lt v2, v3, :cond_4

    .line 124
    .line 125
    invoke-static {v4}, LG3/g;->f(Landroid/media/MediaDescription;)Landroid/net/Uri;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    move-object v13, v3

    .line 130
    goto :goto_2

    .line 131
    :cond_4
    const/4 v13, 0x0

    .line 132
    :goto_2
    new-instance v5, Landroid/support/v4/media/MediaDescriptionCompat;

    .line 133
    .line 134
    invoke-direct/range {v5 .. v13}, Landroid/support/v4/media/MediaDescriptionCompat;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Landroid/graphics/Bitmap;Landroid/net/Uri;Landroid/os/Bundle;Landroid/net/Uri;)V

    .line 135
    .line 136
    .line 137
    iput-object v1, v5, Landroid/support/v4/media/MediaDescriptionCompat;->s:Ljava/lang/Object;

    .line 138
    .line 139
    move-object v3, v5

    .line 140
    goto :goto_3

    .line 141
    :cond_5
    const/4 v3, 0x0

    .line 142
    :goto_3
    return-object v3

    .line 143
    :pswitch_3
    new-instance v2, Landroid/support/v4/media/MediaBrowserCompat$MediaItem;

    .line 144
    .line 145
    invoke-direct {v2, v1}, Landroid/support/v4/media/MediaBrowserCompat$MediaItem;-><init>(Landroid/os/Parcel;)V

    .line 146
    .line 147
    .line 148
    return-object v2

    .line 149
    :pswitch_4
    invoke-static {v1}, Le5/b;->U(Landroid/os/Parcel;)I

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    sget-object v3, LW1/h;->y:[Lcom/google/android/gms/common/api/Scope;

    .line 154
    .line 155
    new-instance v4, Landroid/os/Bundle;

    .line 156
    .line 157
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 158
    .line 159
    .line 160
    sget-object v5, LW1/h;->z:[LT1/d;

    .line 161
    .line 162
    const/4 v6, 0x0

    .line 163
    const/4 v7, 0x0

    .line 164
    move-object v14, v3

    .line 165
    move-object v15, v4

    .line 166
    move-object/from16 v17, v5

    .line 167
    .line 168
    move-object/from16 v18, v17

    .line 169
    .line 170
    move-object v12, v6

    .line 171
    move-object v13, v12

    .line 172
    move-object/from16 v16, v13

    .line 173
    .line 174
    move-object/from16 v22, v16

    .line 175
    .line 176
    const/4 v9, 0x0

    .line 177
    const/4 v10, 0x0

    .line 178
    const/4 v11, 0x0

    .line 179
    const/16 v19, 0x0

    .line 180
    .line 181
    const/16 v20, 0x0

    .line 182
    .line 183
    const/16 v21, 0x0

    .line 184
    .line 185
    :goto_4
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 186
    .line 187
    .line 188
    move-result v3

    .line 189
    if-ge v3, v2, :cond_6

    .line 190
    .line 191
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 192
    .line 193
    .line 194
    move-result v3

    .line 195
    int-to-char v4, v3

    .line 196
    packed-switch v4, :pswitch_data_1

    .line 197
    .line 198
    .line 199
    :pswitch_5
    invoke-static {v1, v3}, Le5/b;->Q(Landroid/os/Parcel;I)V

    .line 200
    .line 201
    .line 202
    goto :goto_4

    .line 203
    :pswitch_6
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v22

    .line 207
    goto :goto_4

    .line 208
    :pswitch_7
    invoke-static {v1, v3}, Le5/b;->G(Landroid/os/Parcel;I)Z

    .line 209
    .line 210
    .line 211
    move-result v21

    .line 212
    goto :goto_4

    .line 213
    :pswitch_8
    invoke-static {v1, v3}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 214
    .line 215
    .line 216
    move-result v20

    .line 217
    goto :goto_4

    .line 218
    :pswitch_9
    invoke-static {v1, v3}, Le5/b;->G(Landroid/os/Parcel;I)Z

    .line 219
    .line 220
    .line 221
    move-result v19

    .line 222
    goto :goto_4

    .line 223
    :pswitch_a
    sget-object v4, LT1/d;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 224
    .line 225
    invoke-static {v1, v3, v4}, Le5/b;->n(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v3

    .line 229
    move-object/from16 v18, v3

    .line 230
    .line 231
    check-cast v18, [LT1/d;

    .line 232
    .line 233
    goto :goto_4

    .line 234
    :pswitch_b
    sget-object v4, LT1/d;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 235
    .line 236
    invoke-static {v1, v3, v4}, Le5/b;->n(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v3

    .line 240
    move-object/from16 v17, v3

    .line 241
    .line 242
    check-cast v17, [LT1/d;

    .line 243
    .line 244
    goto :goto_4

    .line 245
    :pswitch_c
    sget-object v4, Landroid/accounts/Account;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 246
    .line 247
    invoke-static {v1, v3, v4}, Le5/b;->j(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 248
    .line 249
    .line 250
    move-result-object v3

    .line 251
    move-object/from16 v16, v3

    .line 252
    .line 253
    check-cast v16, Landroid/accounts/Account;

    .line 254
    .line 255
    goto :goto_4

    .line 256
    :pswitch_d
    invoke-static {v1, v3}, Le5/b;->g(Landroid/os/Parcel;I)Landroid/os/Bundle;

    .line 257
    .line 258
    .line 259
    move-result-object v15

    .line 260
    goto :goto_4

    .line 261
    :pswitch_e
    sget-object v4, Lcom/google/android/gms/common/api/Scope;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 262
    .line 263
    invoke-static {v1, v3, v4}, Le5/b;->n(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v3

    .line 267
    move-object v14, v3

    .line 268
    check-cast v14, [Lcom/google/android/gms/common/api/Scope;

    .line 269
    .line 270
    goto :goto_4

    .line 271
    :pswitch_f
    invoke-static {v1, v3}, Le5/b;->H(Landroid/os/Parcel;I)Landroid/os/IBinder;

    .line 272
    .line 273
    .line 274
    move-result-object v13

    .line 275
    goto :goto_4

    .line 276
    :pswitch_10
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v12

    .line 280
    goto :goto_4

    .line 281
    :pswitch_11
    invoke-static {v1, v3}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 282
    .line 283
    .line 284
    move-result v11

    .line 285
    goto :goto_4

    .line 286
    :pswitch_12
    invoke-static {v1, v3}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 287
    .line 288
    .line 289
    move-result v10

    .line 290
    goto :goto_4

    .line 291
    :pswitch_13
    invoke-static {v1, v3}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 292
    .line 293
    .line 294
    move-result v9

    .line 295
    goto :goto_4

    .line 296
    :cond_6
    invoke-static {v1, v2}, Le5/b;->s(Landroid/os/Parcel;I)V

    .line 297
    .line 298
    .line 299
    new-instance v8, LW1/h;

    .line 300
    .line 301
    invoke-direct/range {v8 .. v22}, LW1/h;-><init>(IIILjava/lang/String;Landroid/os/IBinder;[Lcom/google/android/gms/common/api/Scope;Landroid/os/Bundle;Landroid/accounts/Account;[LT1/d;[LT1/d;ZIZLjava/lang/String;)V

    .line 302
    .line 303
    .line 304
    return-object v8

    .line 305
    :pswitch_14
    invoke-static {v1}, Le5/b;->U(Landroid/os/Parcel;)I

    .line 306
    .line 307
    .line 308
    move-result v2

    .line 309
    const/4 v3, 0x0

    .line 310
    const/4 v4, 0x0

    .line 311
    move-object v6, v3

    .line 312
    move-object v9, v6

    .line 313
    move-object v11, v9

    .line 314
    const/4 v7, 0x0

    .line 315
    const/4 v8, 0x0

    .line 316
    const/4 v10, 0x0

    .line 317
    :goto_5
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 318
    .line 319
    .line 320
    move-result v4

    .line 321
    if-ge v4, v2, :cond_9

    .line 322
    .line 323
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 324
    .line 325
    .line 326
    move-result v4

    .line 327
    int-to-char v5, v4

    .line 328
    packed-switch v5, :pswitch_data_2

    .line 329
    .line 330
    .line 331
    invoke-static {v1, v4}, Le5/b;->Q(Landroid/os/Parcel;I)V

    .line 332
    .line 333
    .line 334
    goto :goto_5

    .line 335
    :pswitch_15
    invoke-static {v1, v4}, Le5/b;->K(Landroid/os/Parcel;I)I

    .line 336
    .line 337
    .line 338
    move-result v4

    .line 339
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 340
    .line 341
    .line 342
    move-result v5

    .line 343
    if-nez v4, :cond_7

    .line 344
    .line 345
    move-object v11, v3

    .line 346
    goto :goto_5

    .line 347
    :cond_7
    invoke-virtual {v1}, Landroid/os/Parcel;->createIntArray()[I

    .line 348
    .line 349
    .line 350
    move-result-object v11

    .line 351
    add-int/2addr v5, v4

    .line 352
    invoke-virtual {v1, v5}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 353
    .line 354
    .line 355
    goto :goto_5

    .line 356
    :pswitch_16
    invoke-static {v1, v4}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 357
    .line 358
    .line 359
    move-result v10

    .line 360
    goto :goto_5

    .line 361
    :pswitch_17
    invoke-static {v1, v4}, Le5/b;->K(Landroid/os/Parcel;I)I

    .line 362
    .line 363
    .line 364
    move-result v4

    .line 365
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 366
    .line 367
    .line 368
    move-result v5

    .line 369
    if-nez v4, :cond_8

    .line 370
    .line 371
    move-object v9, v3

    .line 372
    goto :goto_5

    .line 373
    :cond_8
    invoke-virtual {v1}, Landroid/os/Parcel;->createIntArray()[I

    .line 374
    .line 375
    .line 376
    move-result-object v9

    .line 377
    add-int/2addr v5, v4

    .line 378
    invoke-virtual {v1, v5}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 379
    .line 380
    .line 381
    goto :goto_5

    .line 382
    :pswitch_18
    invoke-static {v1, v4}, Le5/b;->G(Landroid/os/Parcel;I)Z

    .line 383
    .line 384
    .line 385
    move-result v8

    .line 386
    goto :goto_5

    .line 387
    :pswitch_19
    invoke-static {v1, v4}, Le5/b;->G(Landroid/os/Parcel;I)Z

    .line 388
    .line 389
    .line 390
    move-result v7

    .line 391
    goto :goto_5

    .line 392
    :pswitch_1a
    sget-object v5, LW1/m;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 393
    .line 394
    invoke-static {v1, v4, v5}, Le5/b;->j(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 395
    .line 396
    .line 397
    move-result-object v4

    .line 398
    move-object v6, v4

    .line 399
    check-cast v6, LW1/m;

    .line 400
    .line 401
    goto :goto_5

    .line 402
    :cond_9
    invoke-static {v1, v2}, Le5/b;->s(Landroid/os/Parcel;I)V

    .line 403
    .line 404
    .line 405
    new-instance v5, LW1/g;

    .line 406
    .line 407
    invoke-direct/range {v5 .. v11}, LW1/g;-><init>(LW1/m;ZZ[II[I)V

    .line 408
    .line 409
    .line 410
    return-object v5

    .line 411
    :pswitch_1b
    invoke-static {v1}, Le5/b;->U(Landroid/os/Parcel;)I

    .line 412
    .line 413
    .line 414
    move-result v2

    .line 415
    const/4 v3, 0x0

    .line 416
    const/4 v4, 0x0

    .line 417
    move-object v4, v3

    .line 418
    move-object v5, v4

    .line 419
    const/4 v6, 0x0

    .line 420
    :goto_6
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 421
    .line 422
    .line 423
    move-result v7

    .line 424
    if-ge v7, v2, :cond_e

    .line 425
    .line 426
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 427
    .line 428
    .line 429
    move-result v7

    .line 430
    int-to-char v8, v7

    .line 431
    const/4 v9, 0x1

    .line 432
    if-eq v8, v9, :cond_d

    .line 433
    .line 434
    const/4 v9, 0x2

    .line 435
    if-eq v8, v9, :cond_c

    .line 436
    .line 437
    const/4 v9, 0x3

    .line 438
    if-eq v8, v9, :cond_b

    .line 439
    .line 440
    const/4 v9, 0x4

    .line 441
    if-eq v8, v9, :cond_a

    .line 442
    .line 443
    invoke-static {v1, v7}, Le5/b;->Q(Landroid/os/Parcel;I)V

    .line 444
    .line 445
    .line 446
    goto :goto_6

    .line 447
    :cond_a
    sget-object v5, LW1/g;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 448
    .line 449
    invoke-static {v1, v7, v5}, Le5/b;->j(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 450
    .line 451
    .line 452
    move-result-object v5

    .line 453
    check-cast v5, LW1/g;

    .line 454
    .line 455
    goto :goto_6

    .line 456
    :cond_b
    invoke-static {v1, v7}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 457
    .line 458
    .line 459
    move-result v6

    .line 460
    goto :goto_6

    .line 461
    :cond_c
    sget-object v4, LT1/d;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 462
    .line 463
    invoke-static {v1, v7, v4}, Le5/b;->n(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    .line 464
    .line 465
    .line 466
    move-result-object v4

    .line 467
    check-cast v4, [LT1/d;

    .line 468
    .line 469
    goto :goto_6

    .line 470
    :cond_d
    invoke-static {v1, v7}, Le5/b;->g(Landroid/os/Parcel;I)Landroid/os/Bundle;

    .line 471
    .line 472
    .line 473
    move-result-object v3

    .line 474
    goto :goto_6

    .line 475
    :cond_e
    invoke-static {v1, v2}, Le5/b;->s(Landroid/os/Parcel;I)V

    .line 476
    .line 477
    .line 478
    new-instance v1, LW1/C;

    .line 479
    .line 480
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 481
    .line 482
    .line 483
    iput-object v3, v1, LW1/C;->k:Landroid/os/Bundle;

    .line 484
    .line 485
    iput-object v4, v1, LW1/C;->l:[LT1/d;

    .line 486
    .line 487
    iput v6, v1, LW1/C;->m:I

    .line 488
    .line 489
    iput-object v5, v1, LW1/C;->n:LW1/g;

    .line 490
    .line 491
    return-object v1

    .line 492
    :pswitch_1c
    invoke-static {v1}, Le5/b;->U(Landroid/os/Parcel;)I

    .line 493
    .line 494
    .line 495
    move-result v2

    .line 496
    const/4 v3, 0x0

    .line 497
    const/4 v5, 0x0

    .line 498
    const/4 v6, 0x0

    .line 499
    const/4 v7, 0x0

    .line 500
    const/4 v8, 0x0

    .line 501
    const/4 v9, 0x0

    .line 502
    :goto_7
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 503
    .line 504
    .line 505
    move-result v3

    .line 506
    if-ge v3, v2, :cond_14

    .line 507
    .line 508
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 509
    .line 510
    .line 511
    move-result v3

    .line 512
    int-to-char v4, v3

    .line 513
    const/4 v10, 0x1

    .line 514
    if-eq v4, v10, :cond_13

    .line 515
    .line 516
    const/4 v10, 0x2

    .line 517
    if-eq v4, v10, :cond_12

    .line 518
    .line 519
    const/4 v10, 0x3

    .line 520
    if-eq v4, v10, :cond_11

    .line 521
    .line 522
    const/4 v10, 0x4

    .line 523
    if-eq v4, v10, :cond_10

    .line 524
    .line 525
    const/4 v10, 0x5

    .line 526
    if-eq v4, v10, :cond_f

    .line 527
    .line 528
    invoke-static {v1, v3}, Le5/b;->Q(Landroid/os/Parcel;I)V

    .line 529
    .line 530
    .line 531
    goto :goto_7

    .line 532
    :cond_f
    invoke-static {v1, v3}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 533
    .line 534
    .line 535
    move-result v7

    .line 536
    goto :goto_7

    .line 537
    :cond_10
    invoke-static {v1, v3}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 538
    .line 539
    .line 540
    move-result v6

    .line 541
    goto :goto_7

    .line 542
    :cond_11
    invoke-static {v1, v3}, Le5/b;->G(Landroid/os/Parcel;I)Z

    .line 543
    .line 544
    .line 545
    move-result v9

    .line 546
    goto :goto_7

    .line 547
    :cond_12
    invoke-static {v1, v3}, Le5/b;->G(Landroid/os/Parcel;I)Z

    .line 548
    .line 549
    .line 550
    move-result v8

    .line 551
    goto :goto_7

    .line 552
    :cond_13
    invoke-static {v1, v3}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 553
    .line 554
    .line 555
    move-result v5

    .line 556
    goto :goto_7

    .line 557
    :cond_14
    invoke-static {v1, v2}, Le5/b;->s(Landroid/os/Parcel;I)V

    .line 558
    .line 559
    .line 560
    new-instance v4, LW1/m;

    .line 561
    .line 562
    invoke-direct/range {v4 .. v9}, LW1/m;-><init>(IIIZZ)V

    .line 563
    .line 564
    .line 565
    return-object v4

    .line 566
    :pswitch_1d
    invoke-static {v1}, Le5/b;->U(Landroid/os/Parcel;)I

    .line 567
    .line 568
    .line 569
    move-result v2

    .line 570
    const/4 v3, 0x0

    .line 571
    const/4 v4, 0x0

    .line 572
    move-object v7, v4

    .line 573
    move-object v8, v7

    .line 574
    const/4 v6, 0x0

    .line 575
    const/4 v9, 0x0

    .line 576
    const/4 v10, 0x0

    .line 577
    :goto_8
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 578
    .line 579
    .line 580
    move-result v3

    .line 581
    if-ge v3, v2, :cond_1a

    .line 582
    .line 583
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 584
    .line 585
    .line 586
    move-result v3

    .line 587
    int-to-char v4, v3

    .line 588
    const/4 v5, 0x1

    .line 589
    if-eq v4, v5, :cond_19

    .line 590
    .line 591
    const/4 v5, 0x2

    .line 592
    if-eq v4, v5, :cond_18

    .line 593
    .line 594
    const/4 v5, 0x3

    .line 595
    if-eq v4, v5, :cond_17

    .line 596
    .line 597
    const/4 v5, 0x4

    .line 598
    if-eq v4, v5, :cond_16

    .line 599
    .line 600
    const/4 v5, 0x5

    .line 601
    if-eq v4, v5, :cond_15

    .line 602
    .line 603
    invoke-static {v1, v3}, Le5/b;->Q(Landroid/os/Parcel;I)V

    .line 604
    .line 605
    .line 606
    goto :goto_8

    .line 607
    :cond_15
    invoke-static {v1, v3}, Le5/b;->G(Landroid/os/Parcel;I)Z

    .line 608
    .line 609
    .line 610
    move-result v3

    .line 611
    move v10, v3

    .line 612
    goto :goto_8

    .line 613
    :cond_16
    invoke-static {v1, v3}, Le5/b;->G(Landroid/os/Parcel;I)Z

    .line 614
    .line 615
    .line 616
    move-result v3

    .line 617
    move v9, v3

    .line 618
    goto :goto_8

    .line 619
    :cond_17
    sget-object v4, LT1/b;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 620
    .line 621
    invoke-static {v1, v3, v4}, Le5/b;->j(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 622
    .line 623
    .line 624
    move-result-object v3

    .line 625
    check-cast v3, LT1/b;

    .line 626
    .line 627
    move-object v8, v3

    .line 628
    goto :goto_8

    .line 629
    :cond_18
    invoke-static {v1, v3}, Le5/b;->H(Landroid/os/Parcel;I)Landroid/os/IBinder;

    .line 630
    .line 631
    .line 632
    move-result-object v3

    .line 633
    move-object v7, v3

    .line 634
    goto :goto_8

    .line 635
    :cond_19
    invoke-static {v1, v3}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 636
    .line 637
    .line 638
    move-result v3

    .line 639
    move v6, v3

    .line 640
    goto :goto_8

    .line 641
    :cond_1a
    invoke-static {v1, v2}, Le5/b;->s(Landroid/os/Parcel;I)V

    .line 642
    .line 643
    .line 644
    new-instance v5, LW1/s;

    .line 645
    .line 646
    invoke-direct/range {v5 .. v10}, LW1/s;-><init>(ILandroid/os/IBinder;LT1/b;ZZ)V

    .line 647
    .line 648
    .line 649
    return-object v5

    .line 650
    :pswitch_1e
    invoke-static {v1}, Le5/b;->U(Landroid/os/Parcel;)I

    .line 651
    .line 652
    .line 653
    move-result v2

    .line 654
    const/4 v3, 0x0

    .line 655
    const/4 v4, 0x0

    .line 656
    move-object v5, v4

    .line 657
    move-object v6, v5

    .line 658
    const/4 v4, 0x0

    .line 659
    :goto_9
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 660
    .line 661
    .line 662
    move-result v7

    .line 663
    if-ge v7, v2, :cond_1f

    .line 664
    .line 665
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 666
    .line 667
    .line 668
    move-result v7

    .line 669
    int-to-char v8, v7

    .line 670
    const/4 v9, 0x1

    .line 671
    if-eq v8, v9, :cond_1e

    .line 672
    .line 673
    const/4 v9, 0x2

    .line 674
    if-eq v8, v9, :cond_1d

    .line 675
    .line 676
    const/4 v9, 0x3

    .line 677
    if-eq v8, v9, :cond_1c

    .line 678
    .line 679
    const/4 v9, 0x4

    .line 680
    if-eq v8, v9, :cond_1b

    .line 681
    .line 682
    invoke-static {v1, v7}, Le5/b;->Q(Landroid/os/Parcel;I)V

    .line 683
    .line 684
    .line 685
    goto :goto_9

    .line 686
    :cond_1b
    sget-object v6, Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 687
    .line 688
    invoke-static {v1, v7, v6}, Le5/b;->j(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 689
    .line 690
    .line 691
    move-result-object v6

    .line 692
    check-cast v6, Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;

    .line 693
    .line 694
    goto :goto_9

    .line 695
    :cond_1c
    invoke-static {v1, v7}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 696
    .line 697
    .line 698
    move-result v4

    .line 699
    goto :goto_9

    .line 700
    :cond_1d
    sget-object v5, Landroid/accounts/Account;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 701
    .line 702
    invoke-static {v1, v7, v5}, Le5/b;->j(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 703
    .line 704
    .line 705
    move-result-object v5

    .line 706
    check-cast v5, Landroid/accounts/Account;

    .line 707
    .line 708
    goto :goto_9

    .line 709
    :cond_1e
    invoke-static {v1, v7}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 710
    .line 711
    .line 712
    move-result v3

    .line 713
    goto :goto_9

    .line 714
    :cond_1f
    invoke-static {v1, v2}, Le5/b;->s(Landroid/os/Parcel;I)V

    .line 715
    .line 716
    .line 717
    new-instance v1, LW1/r;

    .line 718
    .line 719
    invoke-direct {v1, v3, v5, v4, v6}, LW1/r;-><init>(ILandroid/accounts/Account;ILcom/google/android/gms/auth/api/signin/GoogleSignInAccount;)V

    .line 720
    .line 721
    .line 722
    return-object v1

    .line 723
    :pswitch_1f
    invoke-static {v1}, Le5/b;->U(Landroid/os/Parcel;)I

    .line 724
    .line 725
    .line 726
    move-result v2

    .line 727
    const/4 v3, 0x0

    .line 728
    const-wide/16 v4, 0x0

    .line 729
    .line 730
    const/4 v6, 0x0

    .line 731
    const/4 v7, -0x1

    .line 732
    move-wide v12, v4

    .line 733
    move-wide v14, v12

    .line 734
    move-object/from16 v16, v6

    .line 735
    .line 736
    move-object/from16 v17, v16

    .line 737
    .line 738
    const/4 v9, 0x0

    .line 739
    const/4 v10, 0x0

    .line 740
    const/4 v11, 0x0

    .line 741
    const/16 v18, 0x0

    .line 742
    .line 743
    const/16 v19, -0x1

    .line 744
    .line 745
    :goto_a
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 746
    .line 747
    .line 748
    move-result v3

    .line 749
    if-ge v3, v2, :cond_20

    .line 750
    .line 751
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 752
    .line 753
    .line 754
    move-result v3

    .line 755
    int-to-char v4, v3

    .line 756
    packed-switch v4, :pswitch_data_3

    .line 757
    .line 758
    .line 759
    invoke-static {v1, v3}, Le5/b;->Q(Landroid/os/Parcel;I)V

    .line 760
    .line 761
    .line 762
    goto :goto_a

    .line 763
    :pswitch_20
    invoke-static {v1, v3}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 764
    .line 765
    .line 766
    move-result v3

    .line 767
    move/from16 v19, v3

    .line 768
    .line 769
    goto :goto_a

    .line 770
    :pswitch_21
    invoke-static {v1, v3}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 771
    .line 772
    .line 773
    move-result v3

    .line 774
    move/from16 v18, v3

    .line 775
    .line 776
    goto :goto_a

    .line 777
    :pswitch_22
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 778
    .line 779
    .line 780
    move-result-object v3

    .line 781
    move-object/from16 v17, v3

    .line 782
    .line 783
    goto :goto_a

    .line 784
    :pswitch_23
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 785
    .line 786
    .line 787
    move-result-object v3

    .line 788
    move-object/from16 v16, v3

    .line 789
    .line 790
    goto :goto_a

    .line 791
    :pswitch_24
    invoke-static {v1, v3}, Le5/b;->J(Landroid/os/Parcel;I)J

    .line 792
    .line 793
    .line 794
    move-result-wide v3

    .line 795
    move-wide v14, v3

    .line 796
    goto :goto_a

    .line 797
    :pswitch_25
    invoke-static {v1, v3}, Le5/b;->J(Landroid/os/Parcel;I)J

    .line 798
    .line 799
    .line 800
    move-result-wide v3

    .line 801
    move-wide v12, v3

    .line 802
    goto :goto_a

    .line 803
    :pswitch_26
    invoke-static {v1, v3}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 804
    .line 805
    .line 806
    move-result v3

    .line 807
    move v11, v3

    .line 808
    goto :goto_a

    .line 809
    :pswitch_27
    invoke-static {v1, v3}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 810
    .line 811
    .line 812
    move-result v3

    .line 813
    move v10, v3

    .line 814
    goto :goto_a

    .line 815
    :pswitch_28
    invoke-static {v1, v3}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 816
    .line 817
    .line 818
    move-result v3

    .line 819
    move v9, v3

    .line 820
    goto :goto_a

    .line 821
    :cond_20
    invoke-static {v1, v2}, Le5/b;->s(Landroid/os/Parcel;I)V

    .line 822
    .line 823
    .line 824
    new-instance v8, LW1/k;

    .line 825
    .line 826
    invoke-direct/range {v8 .. v19}, LW1/k;-><init>(IIIJJLjava/lang/String;Ljava/lang/String;II)V

    .line 827
    .line 828
    .line 829
    return-object v8

    .line 830
    :pswitch_29
    invoke-static {v1}, Le5/b;->U(Landroid/os/Parcel;)I

    .line 831
    .line 832
    .line 833
    move-result v2

    .line 834
    const/4 v3, 0x0

    .line 835
    const/4 v4, 0x0

    .line 836
    :goto_b
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 837
    .line 838
    .line 839
    move-result v5

    .line 840
    if-ge v5, v2, :cond_23

    .line 841
    .line 842
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 843
    .line 844
    .line 845
    move-result v5

    .line 846
    int-to-char v6, v5

    .line 847
    const/4 v7, 0x1

    .line 848
    if-eq v6, v7, :cond_22

    .line 849
    .line 850
    const/4 v7, 0x2

    .line 851
    if-eq v6, v7, :cond_21

    .line 852
    .line 853
    invoke-static {v1, v5}, Le5/b;->Q(Landroid/os/Parcel;I)V

    .line 854
    .line 855
    .line 856
    goto :goto_b

    .line 857
    :cond_21
    sget-object v4, LW1/k;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 858
    .line 859
    invoke-static {v1, v5, v4}, Le5/b;->o(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 860
    .line 861
    .line 862
    move-result-object v4

    .line 863
    goto :goto_b

    .line 864
    :cond_22
    invoke-static {v1, v5}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 865
    .line 866
    .line 867
    move-result v3

    .line 868
    goto :goto_b

    .line 869
    :cond_23
    invoke-static {v1, v2}, Le5/b;->s(Landroid/os/Parcel;I)V

    .line 870
    .line 871
    .line 872
    new-instance v1, LW1/n;

    .line 873
    .line 874
    invoke-direct {v1, v3, v4}, LW1/n;-><init>(ILjava/util/List;)V

    .line 875
    .line 876
    .line 877
    return-object v1

    .line 878
    :pswitch_2a
    invoke-static {v1}, Le5/b;->U(Landroid/os/Parcel;)I

    .line 879
    .line 880
    .line 881
    move-result v2

    .line 882
    const/4 v3, 0x0

    .line 883
    const/4 v4, 0x0

    .line 884
    :goto_c
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 885
    .line 886
    .line 887
    move-result v5

    .line 888
    if-ge v5, v2, :cond_26

    .line 889
    .line 890
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 891
    .line 892
    .line 893
    move-result v5

    .line 894
    int-to-char v6, v5

    .line 895
    const/4 v7, 0x1

    .line 896
    if-eq v6, v7, :cond_25

    .line 897
    .line 898
    const/4 v7, 0x2

    .line 899
    if-eq v6, v7, :cond_24

    .line 900
    .line 901
    invoke-static {v1, v5}, Le5/b;->Q(Landroid/os/Parcel;I)V

    .line 902
    .line 903
    .line 904
    goto :goto_c

    .line 905
    :cond_24
    invoke-static {v1, v5}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 906
    .line 907
    .line 908
    move-result-object v4

    .line 909
    goto :goto_c

    .line 910
    :cond_25
    invoke-static {v1, v5}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 911
    .line 912
    .line 913
    move-result v3

    .line 914
    goto :goto_c

    .line 915
    :cond_26
    invoke-static {v1, v2}, Le5/b;->s(Landroid/os/Parcel;I)V

    .line 916
    .line 917
    .line 918
    new-instance v1, LW1/f;

    .line 919
    .line 920
    invoke-direct {v1, v3, v4}, LW1/f;-><init>(ILjava/lang/String;)V

    .line 921
    .line 922
    .line 923
    return-object v1

    .line 924
    :pswitch_2b
    invoke-static {v1}, Le5/b;->U(Landroid/os/Parcel;)I

    .line 925
    .line 926
    .line 927
    move-result v2

    .line 928
    const/4 v3, 0x0

    .line 929
    const/4 v4, 0x0

    .line 930
    move-object v4, v3

    .line 931
    move-object v5, v4

    .line 932
    const/4 v6, 0x0

    .line 933
    :goto_d
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 934
    .line 935
    .line 936
    move-result v7

    .line 937
    if-ge v7, v2, :cond_2b

    .line 938
    .line 939
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 940
    .line 941
    .line 942
    move-result v7

    .line 943
    int-to-char v8, v7

    .line 944
    const/4 v9, 0x1

    .line 945
    if-eq v8, v9, :cond_2a

    .line 946
    .line 947
    const/4 v9, 0x2

    .line 948
    if-eq v8, v9, :cond_29

    .line 949
    .line 950
    const/4 v9, 0x3

    .line 951
    if-eq v8, v9, :cond_28

    .line 952
    .line 953
    const/4 v9, 0x4

    .line 954
    if-eq v8, v9, :cond_27

    .line 955
    .line 956
    invoke-static {v1, v7}, Le5/b;->Q(Landroid/os/Parcel;I)V

    .line 957
    .line 958
    .line 959
    goto :goto_d

    .line 960
    :cond_27
    sget-object v5, LT1/b;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 961
    .line 962
    invoke-static {v1, v7, v5}, Le5/b;->j(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 963
    .line 964
    .line 965
    move-result-object v5

    .line 966
    check-cast v5, LT1/b;

    .line 967
    .line 968
    goto :goto_d

    .line 969
    :cond_28
    sget-object v4, Landroid/app/PendingIntent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 970
    .line 971
    invoke-static {v1, v7, v4}, Le5/b;->j(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 972
    .line 973
    .line 974
    move-result-object v4

    .line 975
    check-cast v4, Landroid/app/PendingIntent;

    .line 976
    .line 977
    goto :goto_d

    .line 978
    :cond_29
    invoke-static {v1, v7}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 979
    .line 980
    .line 981
    move-result-object v3

    .line 982
    goto :goto_d

    .line 983
    :cond_2a
    invoke-static {v1, v7}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 984
    .line 985
    .line 986
    move-result v6

    .line 987
    goto :goto_d

    .line 988
    :cond_2b
    invoke-static {v1, v2}, Le5/b;->s(Landroid/os/Parcel;I)V

    .line 989
    .line 990
    .line 991
    new-instance v1, Lcom/google/android/gms/common/api/Status;

    .line 992
    .line 993
    invoke-direct {v1, v6, v3, v4, v5}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;LT1/b;)V

    .line 994
    .line 995
    .line 996
    return-object v1

    .line 997
    :pswitch_2c
    invoke-static {v1}, Le5/b;->U(Landroid/os/Parcel;)I

    .line 998
    .line 999
    .line 1000
    move-result v2

    .line 1001
    const/4 v3, 0x0

    .line 1002
    const/4 v4, 0x0

    .line 1003
    :goto_e
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1004
    .line 1005
    .line 1006
    move-result v5

    .line 1007
    if-ge v5, v2, :cond_2e

    .line 1008
    .line 1009
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1010
    .line 1011
    .line 1012
    move-result v5

    .line 1013
    int-to-char v6, v5

    .line 1014
    const/4 v7, 0x1

    .line 1015
    if-eq v6, v7, :cond_2d

    .line 1016
    .line 1017
    const/4 v7, 0x2

    .line 1018
    if-eq v6, v7, :cond_2c

    .line 1019
    .line 1020
    invoke-static {v1, v5}, Le5/b;->Q(Landroid/os/Parcel;I)V

    .line 1021
    .line 1022
    .line 1023
    goto :goto_e

    .line 1024
    :cond_2c
    invoke-static {v1, v5}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 1025
    .line 1026
    .line 1027
    move-result-object v3

    .line 1028
    goto :goto_e

    .line 1029
    :cond_2d
    invoke-static {v1, v5}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 1030
    .line 1031
    .line 1032
    move-result v4

    .line 1033
    goto :goto_e

    .line 1034
    :cond_2e
    invoke-static {v1, v2}, Le5/b;->s(Landroid/os/Parcel;I)V

    .line 1035
    .line 1036
    .line 1037
    new-instance v1, Lcom/google/android/gms/common/api/Scope;

    .line 1038
    .line 1039
    invoke-direct {v1, v4, v3}, Lcom/google/android/gms/common/api/Scope;-><init>(ILjava/lang/String;)V

    .line 1040
    .line 1041
    .line 1042
    return-object v1

    .line 1043
    :pswitch_2d
    invoke-static {v1}, Le5/b;->U(Landroid/os/Parcel;)I

    .line 1044
    .line 1045
    .line 1046
    move-result v2

    .line 1047
    const-wide/16 v3, -0x1

    .line 1048
    .line 1049
    const/4 v5, 0x0

    .line 1050
    const/4 v6, 0x0

    .line 1051
    :goto_f
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1052
    .line 1053
    .line 1054
    move-result v7

    .line 1055
    if-ge v7, v2, :cond_32

    .line 1056
    .line 1057
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1058
    .line 1059
    .line 1060
    move-result v7

    .line 1061
    int-to-char v8, v7

    .line 1062
    const/4 v9, 0x1

    .line 1063
    if-eq v8, v9, :cond_31

    .line 1064
    .line 1065
    const/4 v9, 0x2

    .line 1066
    if-eq v8, v9, :cond_30

    .line 1067
    .line 1068
    const/4 v9, 0x3

    .line 1069
    if-eq v8, v9, :cond_2f

    .line 1070
    .line 1071
    invoke-static {v1, v7}, Le5/b;->Q(Landroid/os/Parcel;I)V

    .line 1072
    .line 1073
    .line 1074
    goto :goto_f

    .line 1075
    :cond_2f
    invoke-static {v1, v7}, Le5/b;->J(Landroid/os/Parcel;I)J

    .line 1076
    .line 1077
    .line 1078
    move-result-wide v3

    .line 1079
    goto :goto_f

    .line 1080
    :cond_30
    invoke-static {v1, v7}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 1081
    .line 1082
    .line 1083
    move-result v5

    .line 1084
    goto :goto_f

    .line 1085
    :cond_31
    invoke-static {v1, v7}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 1086
    .line 1087
    .line 1088
    move-result-object v6

    .line 1089
    goto :goto_f

    .line 1090
    :cond_32
    invoke-static {v1, v2}, Le5/b;->s(Landroid/os/Parcel;I)V

    .line 1091
    .line 1092
    .line 1093
    new-instance v1, LT1/d;

    .line 1094
    .line 1095
    invoke-direct {v1, v5, v3, v4, v6}, LT1/d;-><init>(IJLjava/lang/String;)V

    .line 1096
    .line 1097
    .line 1098
    return-object v1

    .line 1099
    :pswitch_2e
    invoke-static {v1}, Le5/b;->U(Landroid/os/Parcel;)I

    .line 1100
    .line 1101
    .line 1102
    move-result v2

    .line 1103
    const/4 v3, 0x0

    .line 1104
    const/4 v4, 0x0

    .line 1105
    move-object v4, v3

    .line 1106
    const/4 v5, 0x0

    .line 1107
    const/4 v6, 0x0

    .line 1108
    :goto_10
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1109
    .line 1110
    .line 1111
    move-result v7

    .line 1112
    if-ge v7, v2, :cond_37

    .line 1113
    .line 1114
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1115
    .line 1116
    .line 1117
    move-result v7

    .line 1118
    int-to-char v8, v7

    .line 1119
    const/4 v9, 0x1

    .line 1120
    if-eq v8, v9, :cond_36

    .line 1121
    .line 1122
    const/4 v9, 0x2

    .line 1123
    if-eq v8, v9, :cond_35

    .line 1124
    .line 1125
    const/4 v9, 0x3

    .line 1126
    if-eq v8, v9, :cond_34

    .line 1127
    .line 1128
    const/4 v9, 0x4

    .line 1129
    if-eq v8, v9, :cond_33

    .line 1130
    .line 1131
    invoke-static {v1, v7}, Le5/b;->Q(Landroid/os/Parcel;I)V

    .line 1132
    .line 1133
    .line 1134
    goto :goto_10

    .line 1135
    :cond_33
    invoke-static {v1, v7}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 1136
    .line 1137
    .line 1138
    move-result-object v4

    .line 1139
    goto :goto_10

    .line 1140
    :cond_34
    sget-object v3, Landroid/app/PendingIntent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1141
    .line 1142
    invoke-static {v1, v7, v3}, Le5/b;->j(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1143
    .line 1144
    .line 1145
    move-result-object v3

    .line 1146
    check-cast v3, Landroid/app/PendingIntent;

    .line 1147
    .line 1148
    goto :goto_10

    .line 1149
    :cond_35
    invoke-static {v1, v7}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 1150
    .line 1151
    .line 1152
    move-result v6

    .line 1153
    goto :goto_10

    .line 1154
    :cond_36
    invoke-static {v1, v7}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 1155
    .line 1156
    .line 1157
    move-result v5

    .line 1158
    goto :goto_10

    .line 1159
    :cond_37
    invoke-static {v1, v2}, Le5/b;->s(Landroid/os/Parcel;I)V

    .line 1160
    .line 1161
    .line 1162
    new-instance v1, LT1/b;

    .line 1163
    .line 1164
    invoke-direct {v1, v5, v6, v3, v4}, LT1/b;-><init>(IILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 1165
    .line 1166
    .line 1167
    return-object v1

    .line 1168
    :pswitch_2f
    invoke-static {v1}, Le5/b;->U(Landroid/os/Parcel;)I

    .line 1169
    .line 1170
    .line 1171
    move-result v2

    .line 1172
    const/4 v3, 0x0

    .line 1173
    const/4 v4, 0x0

    .line 1174
    const-wide/16 v5, 0x0

    .line 1175
    .line 1176
    move-object v9, v4

    .line 1177
    move-object v10, v9

    .line 1178
    move-object v11, v10

    .line 1179
    move-object v12, v11

    .line 1180
    move-object v13, v12

    .line 1181
    move-object v14, v13

    .line 1182
    move-object/from16 v17, v14

    .line 1183
    .line 1184
    move-object/from16 v18, v17

    .line 1185
    .line 1186
    move-object/from16 v19, v18

    .line 1187
    .line 1188
    move-object/from16 v20, v19

    .line 1189
    .line 1190
    move-wide v15, v5

    .line 1191
    const/4 v8, 0x0

    .line 1192
    :goto_11
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1193
    .line 1194
    .line 1195
    move-result v3

    .line 1196
    if-ge v3, v2, :cond_38

    .line 1197
    .line 1198
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1199
    .line 1200
    .line 1201
    move-result v3

    .line 1202
    int-to-char v4, v3

    .line 1203
    packed-switch v4, :pswitch_data_4

    .line 1204
    .line 1205
    .line 1206
    invoke-static {v1, v3}, Le5/b;->Q(Landroid/os/Parcel;I)V

    .line 1207
    .line 1208
    .line 1209
    goto :goto_11

    .line 1210
    :pswitch_30
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 1211
    .line 1212
    .line 1213
    move-result-object v3

    .line 1214
    move-object/from16 v20, v3

    .line 1215
    .line 1216
    goto :goto_11

    .line 1217
    :pswitch_31
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 1218
    .line 1219
    .line 1220
    move-result-object v3

    .line 1221
    move-object/from16 v19, v3

    .line 1222
    .line 1223
    goto :goto_11

    .line 1224
    :pswitch_32
    sget-object v4, Lcom/google/android/gms/common/api/Scope;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1225
    .line 1226
    invoke-static {v1, v3, v4}, Le5/b;->o(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1227
    .line 1228
    .line 1229
    move-result-object v3

    .line 1230
    move-object/from16 v18, v3

    .line 1231
    .line 1232
    goto :goto_11

    .line 1233
    :pswitch_33
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 1234
    .line 1235
    .line 1236
    move-result-object v3

    .line 1237
    move-object/from16 v17, v3

    .line 1238
    .line 1239
    goto :goto_11

    .line 1240
    :pswitch_34
    invoke-static {v1, v3}, Le5/b;->J(Landroid/os/Parcel;I)J

    .line 1241
    .line 1242
    .line 1243
    move-result-wide v3

    .line 1244
    move-wide v15, v3

    .line 1245
    goto :goto_11

    .line 1246
    :pswitch_35
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 1247
    .line 1248
    .line 1249
    move-result-object v3

    .line 1250
    move-object v14, v3

    .line 1251
    goto :goto_11

    .line 1252
    :pswitch_36
    sget-object v4, Landroid/net/Uri;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1253
    .line 1254
    invoke-static {v1, v3, v4}, Le5/b;->j(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1255
    .line 1256
    .line 1257
    move-result-object v3

    .line 1258
    check-cast v3, Landroid/net/Uri;

    .line 1259
    .line 1260
    move-object v13, v3

    .line 1261
    goto :goto_11

    .line 1262
    :pswitch_37
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 1263
    .line 1264
    .line 1265
    move-result-object v3

    .line 1266
    move-object v12, v3

    .line 1267
    goto :goto_11

    .line 1268
    :pswitch_38
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 1269
    .line 1270
    .line 1271
    move-result-object v3

    .line 1272
    move-object v11, v3

    .line 1273
    goto :goto_11

    .line 1274
    :pswitch_39
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 1275
    .line 1276
    .line 1277
    move-result-object v3

    .line 1278
    move-object v10, v3

    .line 1279
    goto :goto_11

    .line 1280
    :pswitch_3a
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 1281
    .line 1282
    .line 1283
    move-result-object v3

    .line 1284
    move-object v9, v3

    .line 1285
    goto :goto_11

    .line 1286
    :pswitch_3b
    invoke-static {v1, v3}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 1287
    .line 1288
    .line 1289
    move-result v3

    .line 1290
    move v8, v3

    .line 1291
    goto :goto_11

    .line 1292
    :cond_38
    invoke-static {v1, v2}, Le5/b;->s(Landroid/os/Parcel;I)V

    .line 1293
    .line 1294
    .line 1295
    new-instance v7, Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;

    .line 1296
    .line 1297
    invoke-direct/range {v7 .. v20}, Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;JLjava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V

    .line 1298
    .line 1299
    .line 1300
    return-object v7

    .line 1301
    :pswitch_3c
    new-instance v2, LR/i;

    .line 1302
    .line 1303
    invoke-direct {v2, v1}, Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcel;)V

    .line 1304
    .line 1305
    .line 1306
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1307
    .line 1308
    .line 1309
    move-result v1

    .line 1310
    iput v1, v2, LR/i;->k:I

    .line 1311
    .line 1312
    return-object v2

    .line 1313
    :pswitch_3d
    invoke-static {v1}, Le5/b;->U(Landroid/os/Parcel;)I

    .line 1314
    .line 1315
    .line 1316
    move-result v2

    .line 1317
    const/4 v3, 0x0

    .line 1318
    const/4 v4, 0x0

    .line 1319
    :goto_12
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1320
    .line 1321
    .line 1322
    move-result v5

    .line 1323
    if-ge v5, v2, :cond_3b

    .line 1324
    .line 1325
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1326
    .line 1327
    .line 1328
    move-result v5

    .line 1329
    int-to-char v6, v5

    .line 1330
    const/4 v7, 0x1

    .line 1331
    if-eq v6, v7, :cond_3a

    .line 1332
    .line 1333
    const/4 v7, 0x2

    .line 1334
    if-eq v6, v7, :cond_39

    .line 1335
    .line 1336
    invoke-static {v1, v5}, Le5/b;->Q(Landroid/os/Parcel;I)V

    .line 1337
    .line 1338
    .line 1339
    goto :goto_12

    .line 1340
    :cond_39
    invoke-static {v1, v5}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 1341
    .line 1342
    .line 1343
    move-result v4

    .line 1344
    goto :goto_12

    .line 1345
    :cond_3a
    invoke-static {v1, v5}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 1346
    .line 1347
    .line 1348
    move-result-object v3

    .line 1349
    goto :goto_12

    .line 1350
    :cond_3b
    invoke-static {v1, v2}, Le5/b;->s(Landroid/os/Parcel;I)V

    .line 1351
    .line 1352
    .line 1353
    new-instance v1, LQ1/c;

    .line 1354
    .line 1355
    invoke-direct {v1, v3, v4}, LQ1/c;-><init>(Ljava/lang/String;I)V

    .line 1356
    .line 1357
    .line 1358
    return-object v1

    .line 1359
    :pswitch_3e
    new-instance v2, LH3/h;

    .line 1360
    .line 1361
    invoke-direct {v2, v1}, Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcel;)V

    .line 1362
    .line 1363
    .line 1364
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1365
    .line 1366
    .line 1367
    move-result v1

    .line 1368
    const/4 v3, 0x1

    .line 1369
    if-ne v3, v1, :cond_3c

    .line 1370
    .line 1371
    goto :goto_13

    .line 1372
    :cond_3c
    const/4 v3, 0x0

    .line 1373
    :goto_13
    iput-boolean v3, v2, LH3/h;->k:Z

    .line 1374
    .line 1375
    return-object v2

    .line 1376
    :pswitch_3f
    new-instance v2, LG3/j;

    .line 1377
    .line 1378
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 1379
    .line 1380
    .line 1381
    invoke-static {}, LG3/k;->values()[LG3/k;

    .line 1382
    .line 1383
    .line 1384
    move-result-object v3

    .line 1385
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1386
    .line 1387
    .line 1388
    move-result v4

    .line 1389
    aget-object v3, v3, v4

    .line 1390
    .line 1391
    iput-object v3, v2, LG3/j;->k:LG3/k;

    .line 1392
    .line 1393
    invoke-virtual {v1}, Landroid/os/Parcel;->readFloat()F

    .line 1394
    .line 1395
    .line 1396
    move-result v3

    .line 1397
    iput v3, v2, LG3/j;->l:F

    .line 1398
    .line 1399
    invoke-virtual {v1}, Landroid/os/Parcel;->readFloat()F

    .line 1400
    .line 1401
    .line 1402
    move-result v3

    .line 1403
    iput v3, v2, LG3/j;->m:F

    .line 1404
    .line 1405
    invoke-virtual {v1}, Landroid/os/Parcel;->readFloat()F

    .line 1406
    .line 1407
    .line 1408
    move-result v3

    .line 1409
    iput v3, v2, LG3/j;->n:F

    .line 1410
    .line 1411
    invoke-static {}, LG3/l;->values()[LG3/l;

    .line 1412
    .line 1413
    .line 1414
    move-result-object v3

    .line 1415
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1416
    .line 1417
    .line 1418
    move-result v4

    .line 1419
    aget-object v3, v3, v4

    .line 1420
    .line 1421
    iput-object v3, v2, LG3/j;->o:LG3/l;

    .line 1422
    .line 1423
    invoke-static {}, LG3/r;->values()[LG3/r;

    .line 1424
    .line 1425
    .line 1426
    move-result-object v3

    .line 1427
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1428
    .line 1429
    .line 1430
    move-result v4

    .line 1431
    aget-object v3, v3, v4

    .line 1432
    .line 1433
    iput-object v3, v2, LG3/j;->p:LG3/r;

    .line 1434
    .line 1435
    invoke-virtual {v1}, Landroid/os/Parcel;->readByte()B

    .line 1436
    .line 1437
    .line 1438
    move-result v3

    .line 1439
    const/4 v4, 0x0

    .line 1440
    const/4 v5, 0x1

    .line 1441
    if-eqz v3, :cond_3d

    .line 1442
    .line 1443
    const/4 v3, 0x1

    .line 1444
    goto :goto_14

    .line 1445
    :cond_3d
    const/4 v3, 0x0

    .line 1446
    :goto_14
    iput-boolean v3, v2, LG3/j;->q:Z

    .line 1447
    .line 1448
    invoke-virtual {v1}, Landroid/os/Parcel;->readByte()B

    .line 1449
    .line 1450
    .line 1451
    move-result v3

    .line 1452
    if-eqz v3, :cond_3e

    .line 1453
    .line 1454
    const/4 v3, 0x1

    .line 1455
    goto :goto_15

    .line 1456
    :cond_3e
    const/4 v3, 0x0

    .line 1457
    :goto_15
    iput-boolean v3, v2, LG3/j;->r:Z

    .line 1458
    .line 1459
    invoke-virtual {v1}, Landroid/os/Parcel;->readByte()B

    .line 1460
    .line 1461
    .line 1462
    move-result v3

    .line 1463
    if-eqz v3, :cond_3f

    .line 1464
    .line 1465
    const/4 v3, 0x1

    .line 1466
    goto :goto_16

    .line 1467
    :cond_3f
    const/4 v3, 0x0

    .line 1468
    :goto_16
    iput-boolean v3, v2, LG3/j;->s:Z

    .line 1469
    .line 1470
    invoke-virtual {v1}, Landroid/os/Parcel;->readByte()B

    .line 1471
    .line 1472
    .line 1473
    move-result v3

    .line 1474
    if-eqz v3, :cond_40

    .line 1475
    .line 1476
    const/4 v3, 0x1

    .line 1477
    goto :goto_17

    .line 1478
    :cond_40
    const/4 v3, 0x0

    .line 1479
    :goto_17
    iput-boolean v3, v2, LG3/j;->t:Z

    .line 1480
    .line 1481
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1482
    .line 1483
    .line 1484
    move-result v3

    .line 1485
    iput v3, v2, LG3/j;->u:I

    .line 1486
    .line 1487
    invoke-virtual {v1}, Landroid/os/Parcel;->readFloat()F

    .line 1488
    .line 1489
    .line 1490
    move-result v3

    .line 1491
    iput v3, v2, LG3/j;->v:F

    .line 1492
    .line 1493
    invoke-virtual {v1}, Landroid/os/Parcel;->readByte()B

    .line 1494
    .line 1495
    .line 1496
    move-result v3

    .line 1497
    if-eqz v3, :cond_41

    .line 1498
    .line 1499
    const/4 v3, 0x1

    .line 1500
    goto :goto_18

    .line 1501
    :cond_41
    const/4 v3, 0x0

    .line 1502
    :goto_18
    iput-boolean v3, v2, LG3/j;->w:Z

    .line 1503
    .line 1504
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1505
    .line 1506
    .line 1507
    move-result v3

    .line 1508
    iput v3, v2, LG3/j;->x:I

    .line 1509
    .line 1510
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1511
    .line 1512
    .line 1513
    move-result v3

    .line 1514
    iput v3, v2, LG3/j;->y:I

    .line 1515
    .line 1516
    invoke-virtual {v1}, Landroid/os/Parcel;->readFloat()F

    .line 1517
    .line 1518
    .line 1519
    move-result v3

    .line 1520
    iput v3, v2, LG3/j;->z:F

    .line 1521
    .line 1522
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1523
    .line 1524
    .line 1525
    move-result v3

    .line 1526
    iput v3, v2, LG3/j;->A:I

    .line 1527
    .line 1528
    invoke-virtual {v1}, Landroid/os/Parcel;->readFloat()F

    .line 1529
    .line 1530
    .line 1531
    move-result v3

    .line 1532
    iput v3, v2, LG3/j;->B:F

    .line 1533
    .line 1534
    invoke-virtual {v1}, Landroid/os/Parcel;->readFloat()F

    .line 1535
    .line 1536
    .line 1537
    move-result v3

    .line 1538
    iput v3, v2, LG3/j;->C:F

    .line 1539
    .line 1540
    invoke-virtual {v1}, Landroid/os/Parcel;->readFloat()F

    .line 1541
    .line 1542
    .line 1543
    move-result v3

    .line 1544
    iput v3, v2, LG3/j;->D:F

    .line 1545
    .line 1546
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1547
    .line 1548
    .line 1549
    move-result v3

    .line 1550
    iput v3, v2, LG3/j;->E:I

    .line 1551
    .line 1552
    invoke-virtual {v1}, Landroid/os/Parcel;->readFloat()F

    .line 1553
    .line 1554
    .line 1555
    move-result v3

    .line 1556
    iput v3, v2, LG3/j;->F:F

    .line 1557
    .line 1558
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1559
    .line 1560
    .line 1561
    move-result v3

    .line 1562
    iput v3, v2, LG3/j;->G:I

    .line 1563
    .line 1564
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1565
    .line 1566
    .line 1567
    move-result v3

    .line 1568
    iput v3, v2, LG3/j;->H:I

    .line 1569
    .line 1570
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1571
    .line 1572
    .line 1573
    move-result v3

    .line 1574
    iput v3, v2, LG3/j;->I:I

    .line 1575
    .line 1576
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1577
    .line 1578
    .line 1579
    move-result v3

    .line 1580
    iput v3, v2, LG3/j;->J:I

    .line 1581
    .line 1582
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1583
    .line 1584
    .line 1585
    move-result v3

    .line 1586
    iput v3, v2, LG3/j;->K:I

    .line 1587
    .line 1588
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1589
    .line 1590
    .line 1591
    move-result v3

    .line 1592
    iput v3, v2, LG3/j;->L:I

    .line 1593
    .line 1594
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1595
    .line 1596
    .line 1597
    move-result v3

    .line 1598
    iput v3, v2, LG3/j;->M:I

    .line 1599
    .line 1600
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1601
    .line 1602
    .line 1603
    move-result v3

    .line 1604
    iput v3, v2, LG3/j;->N:I

    .line 1605
    .line 1606
    sget-object v3, Landroid/text/TextUtils;->CHAR_SEQUENCE_CREATOR:Landroid/os/Parcelable$Creator;

    .line 1607
    .line 1608
    invoke-interface {v3, v1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 1609
    .line 1610
    .line 1611
    move-result-object v6

    .line 1612
    check-cast v6, Ljava/lang/CharSequence;

    .line 1613
    .line 1614
    iput-object v6, v2, LG3/j;->O:Ljava/lang/CharSequence;

    .line 1615
    .line 1616
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1617
    .line 1618
    .line 1619
    move-result v6

    .line 1620
    iput v6, v2, LG3/j;->P:I

    .line 1621
    .line 1622
    const-class v6, Landroid/net/Uri;

    .line 1623
    .line 1624
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 1625
    .line 1626
    .line 1627
    move-result-object v6

    .line 1628
    invoke-virtual {v1, v6}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 1629
    .line 1630
    .line 1631
    move-result-object v6

    .line 1632
    check-cast v6, Landroid/net/Uri;

    .line 1633
    .line 1634
    iput-object v6, v2, LG3/j;->Q:Landroid/net/Uri;

    .line 1635
    .line 1636
    invoke-virtual {v1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 1637
    .line 1638
    .line 1639
    move-result-object v6

    .line 1640
    invoke-static {v6}, Landroid/graphics/Bitmap$CompressFormat;->valueOf(Ljava/lang/String;)Landroid/graphics/Bitmap$CompressFormat;

    .line 1641
    .line 1642
    .line 1643
    move-result-object v6

    .line 1644
    iput-object v6, v2, LG3/j;->R:Landroid/graphics/Bitmap$CompressFormat;

    .line 1645
    .line 1646
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1647
    .line 1648
    .line 1649
    move-result v6

    .line 1650
    iput v6, v2, LG3/j;->S:I

    .line 1651
    .line 1652
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1653
    .line 1654
    .line 1655
    move-result v6

    .line 1656
    iput v6, v2, LG3/j;->T:I

    .line 1657
    .line 1658
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1659
    .line 1660
    .line 1661
    move-result v6

    .line 1662
    iput v6, v2, LG3/j;->U:I

    .line 1663
    .line 1664
    const/4 v6, 0x5

    .line 1665
    invoke-static {v6}, Lu/f;->b(I)[I

    .line 1666
    .line 1667
    .line 1668
    move-result-object v6

    .line 1669
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1670
    .line 1671
    .line 1672
    move-result v7

    .line 1673
    aget v6, v6, v7

    .line 1674
    .line 1675
    iput v6, v2, LG3/j;->g0:I

    .line 1676
    .line 1677
    invoke-virtual {v1}, Landroid/os/Parcel;->readByte()B

    .line 1678
    .line 1679
    .line 1680
    move-result v6

    .line 1681
    if-eqz v6, :cond_42

    .line 1682
    .line 1683
    const/4 v6, 0x1

    .line 1684
    goto :goto_19

    .line 1685
    :cond_42
    const/4 v6, 0x0

    .line 1686
    :goto_19
    iput-boolean v6, v2, LG3/j;->V:Z

    .line 1687
    .line 1688
    const-class v6, Landroid/graphics/Rect;

    .line 1689
    .line 1690
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 1691
    .line 1692
    .line 1693
    move-result-object v6

    .line 1694
    invoke-virtual {v1, v6}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 1695
    .line 1696
    .line 1697
    move-result-object v6

    .line 1698
    check-cast v6, Landroid/graphics/Rect;

    .line 1699
    .line 1700
    iput-object v6, v2, LG3/j;->W:Landroid/graphics/Rect;

    .line 1701
    .line 1702
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1703
    .line 1704
    .line 1705
    move-result v6

    .line 1706
    iput v6, v2, LG3/j;->X:I

    .line 1707
    .line 1708
    invoke-virtual {v1}, Landroid/os/Parcel;->readByte()B

    .line 1709
    .line 1710
    .line 1711
    move-result v6

    .line 1712
    if-eqz v6, :cond_43

    .line 1713
    .line 1714
    const/4 v6, 0x1

    .line 1715
    goto :goto_1a

    .line 1716
    :cond_43
    const/4 v6, 0x0

    .line 1717
    :goto_1a
    iput-boolean v6, v2, LG3/j;->Y:Z

    .line 1718
    .line 1719
    invoke-virtual {v1}, Landroid/os/Parcel;->readByte()B

    .line 1720
    .line 1721
    .line 1722
    move-result v6

    .line 1723
    if-eqz v6, :cond_44

    .line 1724
    .line 1725
    const/4 v6, 0x1

    .line 1726
    goto :goto_1b

    .line 1727
    :cond_44
    const/4 v6, 0x0

    .line 1728
    :goto_1b
    iput-boolean v6, v2, LG3/j;->Z:Z

    .line 1729
    .line 1730
    invoke-virtual {v1}, Landroid/os/Parcel;->readByte()B

    .line 1731
    .line 1732
    .line 1733
    move-result v6

    .line 1734
    if-eqz v6, :cond_45

    .line 1735
    .line 1736
    const/4 v6, 0x1

    .line 1737
    goto :goto_1c

    .line 1738
    :cond_45
    const/4 v6, 0x0

    .line 1739
    :goto_1c
    iput-boolean v6, v2, LG3/j;->a0:Z

    .line 1740
    .line 1741
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1742
    .line 1743
    .line 1744
    move-result v6

    .line 1745
    iput v6, v2, LG3/j;->b0:I

    .line 1746
    .line 1747
    invoke-virtual {v1}, Landroid/os/Parcel;->readByte()B

    .line 1748
    .line 1749
    .line 1750
    move-result v6

    .line 1751
    if-eqz v6, :cond_46

    .line 1752
    .line 1753
    const/4 v6, 0x1

    .line 1754
    goto :goto_1d

    .line 1755
    :cond_46
    const/4 v6, 0x0

    .line 1756
    :goto_1d
    iput-boolean v6, v2, LG3/j;->c0:Z

    .line 1757
    .line 1758
    invoke-virtual {v1}, Landroid/os/Parcel;->readByte()B

    .line 1759
    .line 1760
    .line 1761
    move-result v6

    .line 1762
    if-eqz v6, :cond_47

    .line 1763
    .line 1764
    const/4 v4, 0x1

    .line 1765
    :cond_47
    iput-boolean v4, v2, LG3/j;->d0:Z

    .line 1766
    .line 1767
    invoke-interface {v3, v1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 1768
    .line 1769
    .line 1770
    move-result-object v3

    .line 1771
    check-cast v3, Ljava/lang/CharSequence;

    .line 1772
    .line 1773
    iput-object v3, v2, LG3/j;->e0:Ljava/lang/CharSequence;

    .line 1774
    .line 1775
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1776
    .line 1777
    .line 1778
    move-result v1

    .line 1779
    iput v1, v2, LG3/j;->f0:I

    .line 1780
    .line 1781
    return-object v2

    .line 1782
    :pswitch_40
    new-instance v3, LG3/h;

    .line 1783
    .line 1784
    const-class v2, Landroid/net/Uri;

    .line 1785
    .line 1786
    invoke-virtual {v2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 1787
    .line 1788
    .line 1789
    move-result-object v4

    .line 1790
    invoke-virtual {v1, v4}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 1791
    .line 1792
    .line 1793
    move-result-object v4

    .line 1794
    check-cast v4, Landroid/net/Uri;

    .line 1795
    .line 1796
    invoke-virtual {v2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 1797
    .line 1798
    .line 1799
    move-result-object v2

    .line 1800
    invoke-virtual {v1, v2}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 1801
    .line 1802
    .line 1803
    move-result-object v2

    .line 1804
    move-object v5, v2

    .line 1805
    check-cast v5, Landroid/net/Uri;

    .line 1806
    .line 1807
    invoke-virtual {v1}, Landroid/os/Parcel;->readSerializable()Ljava/io/Serializable;

    .line 1808
    .line 1809
    .line 1810
    move-result-object v2

    .line 1811
    move-object v6, v2

    .line 1812
    check-cast v6, Ljava/lang/Exception;

    .line 1813
    .line 1814
    invoke-virtual {v1}, Landroid/os/Parcel;->createFloatArray()[F

    .line 1815
    .line 1816
    .line 1817
    move-result-object v7

    .line 1818
    const-class v2, Landroid/graphics/Rect;

    .line 1819
    .line 1820
    invoke-virtual {v2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 1821
    .line 1822
    .line 1823
    move-result-object v8

    .line 1824
    invoke-virtual {v1, v8}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 1825
    .line 1826
    .line 1827
    move-result-object v8

    .line 1828
    check-cast v8, Landroid/graphics/Rect;

    .line 1829
    .line 1830
    invoke-virtual {v2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 1831
    .line 1832
    .line 1833
    move-result-object v2

    .line 1834
    invoke-virtual {v1, v2}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 1835
    .line 1836
    .line 1837
    move-result-object v2

    .line 1838
    move-object v9, v2

    .line 1839
    check-cast v9, Landroid/graphics/Rect;

    .line 1840
    .line 1841
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1842
    .line 1843
    .line 1844
    move-result v10

    .line 1845
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1846
    .line 1847
    .line 1848
    move-result v11

    .line 1849
    invoke-direct/range {v3 .. v11}, LG3/h;-><init>(Landroid/net/Uri;Landroid/net/Uri;Ljava/lang/Exception;[FLandroid/graphics/Rect;Landroid/graphics/Rect;II)V

    .line 1850
    .line 1851
    .line 1852
    return-object v3

    .line 1853
    :pswitch_41
    invoke-static {v1}, Le5/b;->U(Landroid/os/Parcel;)I

    .line 1854
    .line 1855
    .line 1856
    move-result v2

    .line 1857
    const/4 v3, 0x0

    .line 1858
    const/4 v4, 0x0

    .line 1859
    move-object v6, v4

    .line 1860
    const/4 v7, 0x0

    .line 1861
    const/4 v8, 0x0

    .line 1862
    const/4 v9, 0x0

    .line 1863
    const/4 v10, 0x0

    .line 1864
    :goto_1e
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1865
    .line 1866
    .line 1867
    move-result v3

    .line 1868
    if-ge v3, v2, :cond_4d

    .line 1869
    .line 1870
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1871
    .line 1872
    .line 1873
    move-result v3

    .line 1874
    int-to-char v4, v3

    .line 1875
    const/4 v5, 0x2

    .line 1876
    if-eq v4, v5, :cond_4c

    .line 1877
    .line 1878
    const/4 v5, 0x3

    .line 1879
    if-eq v4, v5, :cond_4b

    .line 1880
    .line 1881
    const/4 v5, 0x4

    .line 1882
    if-eq v4, v5, :cond_4a

    .line 1883
    .line 1884
    const/4 v5, 0x5

    .line 1885
    if-eq v4, v5, :cond_49

    .line 1886
    .line 1887
    const/4 v5, 0x6

    .line 1888
    if-eq v4, v5, :cond_48

    .line 1889
    .line 1890
    invoke-static {v1, v3}, Le5/b;->Q(Landroid/os/Parcel;I)V

    .line 1891
    .line 1892
    .line 1893
    goto :goto_1e

    .line 1894
    :cond_48
    invoke-static {v1, v3}, Le5/b;->G(Landroid/os/Parcel;I)Z

    .line 1895
    .line 1896
    .line 1897
    move-result v10

    .line 1898
    goto :goto_1e

    .line 1899
    :cond_49
    invoke-static {v1, v3}, Le5/b;->G(Landroid/os/Parcel;I)Z

    .line 1900
    .line 1901
    .line 1902
    move-result v9

    .line 1903
    goto :goto_1e

    .line 1904
    :cond_4a
    invoke-static {v1, v3}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 1905
    .line 1906
    .line 1907
    move-result v8

    .line 1908
    goto :goto_1e

    .line 1909
    :cond_4b
    invoke-static {v1, v3}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 1910
    .line 1911
    .line 1912
    move-result v7

    .line 1913
    goto :goto_1e

    .line 1914
    :cond_4c
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 1915
    .line 1916
    .line 1917
    move-result-object v6

    .line 1918
    goto :goto_1e

    .line 1919
    :cond_4d
    invoke-static {v1, v2}, Le5/b;->s(Landroid/os/Parcel;I)V

    .line 1920
    .line 1921
    .line 1922
    new-instance v5, LE1/a;

    .line 1923
    .line 1924
    invoke-direct/range {v5 .. v10}, LE1/a;-><init>(Ljava/lang/String;IIZZ)V

    .line 1925
    .line 1926
    .line 1927
    return-object v5

    .line 1928
    :pswitch_42
    invoke-static {v1}, Le5/b;->U(Landroid/os/Parcel;)I

    .line 1929
    .line 1930
    .line 1931
    move-result v2

    .line 1932
    const/4 v3, 0x0

    .line 1933
    const/4 v4, 0x0

    .line 1934
    move-object v6, v4

    .line 1935
    move-object v7, v6

    .line 1936
    move-object v8, v7

    .line 1937
    move-object v9, v8

    .line 1938
    move-object v10, v9

    .line 1939
    move-object v11, v10

    .line 1940
    move-object v13, v11

    .line 1941
    move-object v14, v13

    .line 1942
    move-object/from16 v17, v14

    .line 1943
    .line 1944
    move-object/from16 v18, v17

    .line 1945
    .line 1946
    move-object/from16 v19, v18

    .line 1947
    .line 1948
    move-object/from16 v20, v19

    .line 1949
    .line 1950
    move-object/from16 v21, v20

    .line 1951
    .line 1952
    move-object/from16 v22, v21

    .line 1953
    .line 1954
    move-object/from16 v23, v22

    .line 1955
    .line 1956
    move-object/from16 v24, v23

    .line 1957
    .line 1958
    move-object/from16 v25, v24

    .line 1959
    .line 1960
    move-object/from16 v26, v25

    .line 1961
    .line 1962
    move-object/from16 v27, v26

    .line 1963
    .line 1964
    const/4 v12, 0x0

    .line 1965
    const/4 v15, 0x0

    .line 1966
    const/16 v16, 0x0

    .line 1967
    .line 1968
    const/16 v28, 0x0

    .line 1969
    .line 1970
    :goto_1f
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1971
    .line 1972
    .line 1973
    move-result v3

    .line 1974
    if-ge v3, v2, :cond_4e

    .line 1975
    .line 1976
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1977
    .line 1978
    .line 1979
    move-result v3

    .line 1980
    int-to-char v4, v3

    .line 1981
    packed-switch v4, :pswitch_data_5

    .line 1982
    .line 1983
    .line 1984
    :pswitch_43
    invoke-static {v1, v3}, Le5/b;->Q(Landroid/os/Parcel;I)V

    .line 1985
    .line 1986
    .line 1987
    goto :goto_1f

    .line 1988
    :pswitch_44
    invoke-static {v1, v3}, Le5/b;->G(Landroid/os/Parcel;I)Z

    .line 1989
    .line 1990
    .line 1991
    move-result v28

    .line 1992
    goto :goto_1f

    .line 1993
    :pswitch_45
    invoke-static {v1, v3}, Le5/b;->H(Landroid/os/Parcel;I)Landroid/os/IBinder;

    .line 1994
    .line 1995
    .line 1996
    move-result-object v27

    .line 1997
    goto :goto_1f

    .line 1998
    :pswitch_46
    invoke-static {v1, v3}, Le5/b;->H(Landroid/os/Parcel;I)Landroid/os/IBinder;

    .line 1999
    .line 2000
    .line 2001
    move-result-object v26

    .line 2002
    goto :goto_1f

    .line 2003
    :pswitch_47
    invoke-static {v1, v3}, Le5/b;->H(Landroid/os/Parcel;I)Landroid/os/IBinder;

    .line 2004
    .line 2005
    .line 2006
    move-result-object v25

    .line 2007
    goto :goto_1f

    .line 2008
    :pswitch_48
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2009
    .line 2010
    .line 2011
    move-result-object v24

    .line 2012
    goto :goto_1f

    .line 2013
    :pswitch_49
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2014
    .line 2015
    .line 2016
    move-result-object v23

    .line 2017
    goto :goto_1f

    .line 2018
    :pswitch_4a
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2019
    .line 2020
    .line 2021
    move-result-object v22

    .line 2022
    goto :goto_1f

    .line 2023
    :pswitch_4b
    invoke-static {v1, v3}, Le5/b;->H(Landroid/os/Parcel;I)Landroid/os/IBinder;

    .line 2024
    .line 2025
    .line 2026
    move-result-object v21

    .line 2027
    goto :goto_1f

    .line 2028
    :pswitch_4c
    sget-object v4, LA1/i;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2029
    .line 2030
    invoke-static {v1, v3, v4}, Le5/b;->j(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 2031
    .line 2032
    .line 2033
    move-result-object v3

    .line 2034
    move-object/from16 v20, v3

    .line 2035
    .line 2036
    check-cast v20, LA1/i;

    .line 2037
    .line 2038
    goto :goto_1f

    .line 2039
    :pswitch_4d
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2040
    .line 2041
    .line 2042
    move-result-object v19

    .line 2043
    goto :goto_1f

    .line 2044
    :pswitch_4e
    sget-object v4, LE1/a;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2045
    .line 2046
    invoke-static {v1, v3, v4}, Le5/b;->j(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 2047
    .line 2048
    .line 2049
    move-result-object v3

    .line 2050
    move-object/from16 v18, v3

    .line 2051
    .line 2052
    check-cast v18, LE1/a;

    .line 2053
    .line 2054
    goto :goto_1f

    .line 2055
    :pswitch_4f
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2056
    .line 2057
    .line 2058
    move-result-object v17

    .line 2059
    goto :goto_1f

    .line 2060
    :pswitch_50
    invoke-static {v1, v3}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 2061
    .line 2062
    .line 2063
    move-result v16

    .line 2064
    goto :goto_1f

    .line 2065
    :pswitch_51
    invoke-static {v1, v3}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 2066
    .line 2067
    .line 2068
    move-result v15

    .line 2069
    goto :goto_1f

    .line 2070
    :pswitch_52
    invoke-static {v1, v3}, Le5/b;->H(Landroid/os/Parcel;I)Landroid/os/IBinder;

    .line 2071
    .line 2072
    .line 2073
    move-result-object v14

    .line 2074
    goto :goto_1f

    .line 2075
    :pswitch_53
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2076
    .line 2077
    .line 2078
    move-result-object v13

    .line 2079
    goto :goto_1f

    .line 2080
    :pswitch_54
    invoke-static {v1, v3}, Le5/b;->G(Landroid/os/Parcel;I)Z

    .line 2081
    .line 2082
    .line 2083
    move-result v12

    .line 2084
    goto :goto_1f

    .line 2085
    :pswitch_55
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2086
    .line 2087
    .line 2088
    move-result-object v11

    .line 2089
    goto :goto_1f

    .line 2090
    :pswitch_56
    invoke-static {v1, v3}, Le5/b;->H(Landroid/os/Parcel;I)Landroid/os/IBinder;

    .line 2091
    .line 2092
    .line 2093
    move-result-object v10

    .line 2094
    goto :goto_1f

    .line 2095
    :pswitch_57
    invoke-static {v1, v3}, Le5/b;->H(Landroid/os/Parcel;I)Landroid/os/IBinder;

    .line 2096
    .line 2097
    .line 2098
    move-result-object v9

    .line 2099
    goto/16 :goto_1f

    .line 2100
    .line 2101
    :pswitch_58
    invoke-static {v1, v3}, Le5/b;->H(Landroid/os/Parcel;I)Landroid/os/IBinder;

    .line 2102
    .line 2103
    .line 2104
    move-result-object v8

    .line 2105
    goto/16 :goto_1f

    .line 2106
    .line 2107
    :pswitch_59
    invoke-static {v1, v3}, Le5/b;->H(Landroid/os/Parcel;I)Landroid/os/IBinder;

    .line 2108
    .line 2109
    .line 2110
    move-result-object v7

    .line 2111
    goto/16 :goto_1f

    .line 2112
    .line 2113
    :pswitch_5a
    sget-object v4, LD1/c;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2114
    .line 2115
    invoke-static {v1, v3, v4}, Le5/b;->j(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 2116
    .line 2117
    .line 2118
    move-result-object v3

    .line 2119
    move-object v6, v3

    .line 2120
    check-cast v6, LD1/c;

    .line 2121
    .line 2122
    goto/16 :goto_1f

    .line 2123
    .line 2124
    :cond_4e
    invoke-static {v1, v2}, Le5/b;->s(Landroid/os/Parcel;I)V

    .line 2125
    .line 2126
    .line 2127
    new-instance v5, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    .line 2128
    .line 2129
    invoke-direct/range {v5 .. v28}, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;-><init>(LD1/c;Landroid/os/IBinder;Landroid/os/IBinder;Landroid/os/IBinder;Landroid/os/IBinder;Ljava/lang/String;ZLjava/lang/String;Landroid/os/IBinder;IILjava/lang/String;LE1/a;Ljava/lang/String;LA1/i;Landroid/os/IBinder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/IBinder;Landroid/os/IBinder;Landroid/os/IBinder;Z)V

    .line 2130
    .line 2131
    .line 2132
    return-object v5

    .line 2133
    :pswitch_5b
    invoke-static {v1}, Le5/b;->U(Landroid/os/Parcel;)I

    .line 2134
    .line 2135
    .line 2136
    move-result v2

    .line 2137
    const/4 v3, 0x0

    .line 2138
    const/4 v4, 0x0

    .line 2139
    move-object v6, v4

    .line 2140
    move-object v7, v6

    .line 2141
    move-object v8, v7

    .line 2142
    move-object v9, v8

    .line 2143
    move-object v10, v9

    .line 2144
    move-object v11, v10

    .line 2145
    move-object v12, v11

    .line 2146
    move-object v13, v12

    .line 2147
    move-object v14, v13

    .line 2148
    const/4 v15, 0x0

    .line 2149
    :goto_20
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2150
    .line 2151
    .line 2152
    move-result v3

    .line 2153
    if-ge v3, v2, :cond_4f

    .line 2154
    .line 2155
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2156
    .line 2157
    .line 2158
    move-result v3

    .line 2159
    int-to-char v4, v3

    .line 2160
    packed-switch v4, :pswitch_data_6

    .line 2161
    .line 2162
    .line 2163
    invoke-static {v1, v3}, Le5/b;->Q(Landroid/os/Parcel;I)V

    .line 2164
    .line 2165
    .line 2166
    goto :goto_20

    .line 2167
    :pswitch_5c
    invoke-static {v1, v3}, Le5/b;->G(Landroid/os/Parcel;I)Z

    .line 2168
    .line 2169
    .line 2170
    move-result v15

    .line 2171
    goto :goto_20

    .line 2172
    :pswitch_5d
    invoke-static {v1, v3}, Le5/b;->H(Landroid/os/Parcel;I)Landroid/os/IBinder;

    .line 2173
    .line 2174
    .line 2175
    move-result-object v14

    .line 2176
    goto :goto_20

    .line 2177
    :pswitch_5e
    sget-object v4, Landroid/content/Intent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 2178
    .line 2179
    invoke-static {v1, v3, v4}, Le5/b;->j(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 2180
    .line 2181
    .line 2182
    move-result-object v3

    .line 2183
    move-object v13, v3

    .line 2184
    check-cast v13, Landroid/content/Intent;

    .line 2185
    .line 2186
    goto :goto_20

    .line 2187
    :pswitch_5f
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2188
    .line 2189
    .line 2190
    move-result-object v12

    .line 2191
    goto :goto_20

    .line 2192
    :pswitch_60
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2193
    .line 2194
    .line 2195
    move-result-object v11

    .line 2196
    goto :goto_20

    .line 2197
    :pswitch_61
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2198
    .line 2199
    .line 2200
    move-result-object v10

    .line 2201
    goto :goto_20

    .line 2202
    :pswitch_62
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2203
    .line 2204
    .line 2205
    move-result-object v9

    .line 2206
    goto :goto_20

    .line 2207
    :pswitch_63
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2208
    .line 2209
    .line 2210
    move-result-object v8

    .line 2211
    goto :goto_20

    .line 2212
    :pswitch_64
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2213
    .line 2214
    .line 2215
    move-result-object v7

    .line 2216
    goto :goto_20

    .line 2217
    :pswitch_65
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2218
    .line 2219
    .line 2220
    move-result-object v6

    .line 2221
    goto :goto_20

    .line 2222
    :cond_4f
    invoke-static {v1, v2}, Le5/b;->s(Landroid/os/Parcel;I)V

    .line 2223
    .line 2224
    .line 2225
    new-instance v5, LD1/c;

    .line 2226
    .line 2227
    invoke-direct/range {v5 .. v15}, LD1/c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Intent;Landroid/os/IBinder;Z)V

    .line 2228
    .line 2229
    .line 2230
    return-object v5

    .line 2231
    :pswitch_66
    new-instance v2, Landroidx/versionedparcelable/ParcelImpl;

    .line 2232
    .line 2233
    invoke-direct {v2, v1}, Landroidx/versionedparcelable/ParcelImpl;-><init>(Landroid/os/Parcel;)V

    .line 2234
    .line 2235
    .line 2236
    return-object v2

    .line 2237
    :pswitch_67
    invoke-static {v1}, Le5/b;->U(Landroid/os/Parcel;)I

    .line 2238
    .line 2239
    .line 2240
    move-result v2

    .line 2241
    const/4 v3, 0x0

    .line 2242
    move-object v4, v3

    .line 2243
    move-object v5, v4

    .line 2244
    :goto_21
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2245
    .line 2246
    .line 2247
    move-result v6

    .line 2248
    if-ge v6, v2, :cond_53

    .line 2249
    .line 2250
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2251
    .line 2252
    .line 2253
    move-result v6

    .line 2254
    int-to-char v7, v6

    .line 2255
    const/4 v8, 0x1

    .line 2256
    if-eq v7, v8, :cond_52

    .line 2257
    .line 2258
    const/4 v8, 0x2

    .line 2259
    if-eq v7, v8, :cond_51

    .line 2260
    .line 2261
    const/4 v8, 0x3

    .line 2262
    if-eq v7, v8, :cond_50

    .line 2263
    .line 2264
    invoke-static {v1, v6}, Le5/b;->Q(Landroid/os/Parcel;I)V

    .line 2265
    .line 2266
    .line 2267
    goto :goto_21

    .line 2268
    :cond_50
    invoke-static {v1, v6}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2269
    .line 2270
    .line 2271
    move-result-object v5

    .line 2272
    goto :goto_21

    .line 2273
    :cond_51
    invoke-static {v1, v6}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2274
    .line 2275
    .line 2276
    move-result-object v4

    .line 2277
    goto :goto_21

    .line 2278
    :cond_52
    invoke-static {v1, v6}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2279
    .line 2280
    .line 2281
    move-result-object v3

    .line 2282
    goto :goto_21

    .line 2283
    :cond_53
    invoke-static {v1, v2}, Le5/b;->s(Landroid/os/Parcel;I)V

    .line 2284
    .line 2285
    .line 2286
    new-instance v1, LC1/a;

    .line 2287
    .line 2288
    invoke-direct {v1, v3, v4, v5}, LC1/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2289
    .line 2290
    .line 2291
    return-object v1

    .line 2292
    :pswitch_68
    invoke-static {v1}, Le5/b;->U(Landroid/os/Parcel;)I

    .line 2293
    .line 2294
    .line 2295
    move-result v2

    .line 2296
    const/4 v3, 0x0

    .line 2297
    const/4 v4, 0x0

    .line 2298
    const/4 v5, 0x0

    .line 2299
    move-object v9, v5

    .line 2300
    const/4 v7, 0x0

    .line 2301
    const/4 v8, 0x0

    .line 2302
    const/4 v10, 0x0

    .line 2303
    const/4 v11, 0x0

    .line 2304
    const/4 v12, 0x0

    .line 2305
    const/4 v13, 0x0

    .line 2306
    const/4 v14, 0x0

    .line 2307
    const/4 v15, 0x0

    .line 2308
    :goto_22
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 2309
    .line 2310
    .line 2311
    move-result v3

    .line 2312
    if-ge v3, v2, :cond_54

    .line 2313
    .line 2314
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 2315
    .line 2316
    .line 2317
    move-result v3

    .line 2318
    int-to-char v4, v3

    .line 2319
    packed-switch v4, :pswitch_data_7

    .line 2320
    .line 2321
    .line 2322
    invoke-static {v1, v3}, Le5/b;->Q(Landroid/os/Parcel;I)V

    .line 2323
    .line 2324
    .line 2325
    goto :goto_22

    .line 2326
    :pswitch_69
    invoke-static {v1, v3}, Le5/b;->G(Landroid/os/Parcel;I)Z

    .line 2327
    .line 2328
    .line 2329
    move-result v15

    .line 2330
    goto :goto_22

    .line 2331
    :pswitch_6a
    invoke-static {v1, v3}, Le5/b;->G(Landroid/os/Parcel;I)Z

    .line 2332
    .line 2333
    .line 2334
    move-result v14

    .line 2335
    goto :goto_22

    .line 2336
    :pswitch_6b
    invoke-static {v1, v3}, Le5/b;->G(Landroid/os/Parcel;I)Z

    .line 2337
    .line 2338
    .line 2339
    move-result v13

    .line 2340
    goto :goto_22

    .line 2341
    :pswitch_6c
    invoke-static {v1, v3}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 2342
    .line 2343
    .line 2344
    move-result v12

    .line 2345
    goto :goto_22

    .line 2346
    :pswitch_6d
    const/4 v4, 0x4

    .line 2347
    invoke-static {v1, v3, v4}, Le5/b;->W(Landroid/os/Parcel;II)V

    .line 2348
    .line 2349
    .line 2350
    invoke-virtual {v1}, Landroid/os/Parcel;->readFloat()F

    .line 2351
    .line 2352
    .line 2353
    move-result v11

    .line 2354
    goto :goto_22

    .line 2355
    :pswitch_6e
    invoke-static {v1, v3}, Le5/b;->G(Landroid/os/Parcel;I)Z

    .line 2356
    .line 2357
    .line 2358
    move-result v10

    .line 2359
    goto :goto_22

    .line 2360
    :pswitch_6f
    invoke-static {v1, v3}, Le5/b;->k(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 2361
    .line 2362
    .line 2363
    move-result-object v9

    .line 2364
    goto :goto_22

    .line 2365
    :pswitch_70
    invoke-static {v1, v3}, Le5/b;->G(Landroid/os/Parcel;I)Z

    .line 2366
    .line 2367
    .line 2368
    move-result v8

    .line 2369
    goto :goto_22

    .line 2370
    :pswitch_71
    invoke-static {v1, v3}, Le5/b;->G(Landroid/os/Parcel;I)Z

    .line 2371
    .line 2372
    .line 2373
    move-result v7

    .line 2374
    goto :goto_22

    .line 2375
    :cond_54
    invoke-static {v1, v2}, Le5/b;->s(Landroid/os/Parcel;I)V

    .line 2376
    .line 2377
    .line 2378
    new-instance v6, LA1/i;

    .line 2379
    .line 2380
    invoke-direct/range {v6 .. v15}, LA1/i;-><init>(ZZLjava/lang/String;ZFIZZZ)V

    .line 2381
    .line 2382
    .line 2383
    return-object v6

    .line 2384
    nop

    .line 2385
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_68
        :pswitch_67
        :pswitch_66
        :pswitch_5b
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_14
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 2386
    .line 2387
    .line 2388
    .line 2389
    .line 2390
    .line 2391
    .line 2392
    .line 2393
    .line 2394
    .line 2395
    .line 2396
    .line 2397
    .line 2398
    .line 2399
    .line 2400
    .line 2401
    .line 2402
    .line 2403
    .line 2404
    .line 2405
    .line 2406
    .line 2407
    .line 2408
    .line 2409
    .line 2410
    .line 2411
    .line 2412
    .line 2413
    .line 2414
    .line 2415
    .line 2416
    .line 2417
    .line 2418
    .line 2419
    .line 2420
    .line 2421
    .line 2422
    .line 2423
    .line 2424
    .line 2425
    .line 2426
    .line 2427
    .line 2428
    .line 2429
    .line 2430
    .line 2431
    .line 2432
    .line 2433
    .line 2434
    .line 2435
    .line 2436
    .line 2437
    .line 2438
    .line 2439
    .line 2440
    .line 2441
    .line 2442
    .line 2443
    .line 2444
    .line 2445
    .line 2446
    .line 2447
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_5
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
    .end packed-switch

    .line 2448
    .line 2449
    .line 2450
    .line 2451
    .line 2452
    .line 2453
    .line 2454
    .line 2455
    .line 2456
    .line 2457
    .line 2458
    .line 2459
    .line 2460
    .line 2461
    .line 2462
    .line 2463
    .line 2464
    .line 2465
    .line 2466
    .line 2467
    .line 2468
    .line 2469
    .line 2470
    .line 2471
    .line 2472
    .line 2473
    .line 2474
    .line 2475
    .line 2476
    .line 2477
    .line 2478
    .line 2479
    .line 2480
    .line 2481
    :pswitch_data_2
    .packed-switch 0x1
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
    .end packed-switch

    .line 2482
    .line 2483
    .line 2484
    .line 2485
    .line 2486
    .line 2487
    .line 2488
    .line 2489
    .line 2490
    .line 2491
    .line 2492
    .line 2493
    .line 2494
    .line 2495
    .line 2496
    .line 2497
    :pswitch_data_3
    .packed-switch 0x1
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
    .end packed-switch

    .line 2498
    .line 2499
    .line 2500
    .line 2501
    .line 2502
    .line 2503
    .line 2504
    .line 2505
    .line 2506
    .line 2507
    .line 2508
    .line 2509
    .line 2510
    .line 2511
    .line 2512
    .line 2513
    .line 2514
    .line 2515
    .line 2516
    .line 2517
    .line 2518
    .line 2519
    :pswitch_data_4
    .packed-switch 0x1
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
    .end packed-switch

    .line 2520
    .line 2521
    .line 2522
    .line 2523
    .line 2524
    .line 2525
    .line 2526
    .line 2527
    .line 2528
    .line 2529
    .line 2530
    .line 2531
    .line 2532
    .line 2533
    .line 2534
    .line 2535
    .line 2536
    .line 2537
    .line 2538
    .line 2539
    .line 2540
    .line 2541
    .line 2542
    .line 2543
    .line 2544
    .line 2545
    .line 2546
    .line 2547
    :pswitch_data_5
    .packed-switch 0x2
        :pswitch_5a
        :pswitch_59
        :pswitch_58
        :pswitch_57
        :pswitch_56
        :pswitch_55
        :pswitch_54
        :pswitch_53
        :pswitch_52
        :pswitch_51
        :pswitch_50
        :pswitch_4f
        :pswitch_4e
        :pswitch_43
        :pswitch_4d
        :pswitch_4c
        :pswitch_4b
        :pswitch_4a
        :pswitch_43
        :pswitch_43
        :pswitch_43
        :pswitch_43
        :pswitch_49
        :pswitch_48
        :pswitch_47
        :pswitch_46
        :pswitch_45
        :pswitch_44
    .end packed-switch

    .line 2548
    .line 2549
    .line 2550
    .line 2551
    .line 2552
    .line 2553
    .line 2554
    .line 2555
    .line 2556
    .line 2557
    .line 2558
    .line 2559
    .line 2560
    .line 2561
    .line 2562
    .line 2563
    .line 2564
    .line 2565
    .line 2566
    .line 2567
    .line 2568
    .line 2569
    .line 2570
    .line 2571
    .line 2572
    .line 2573
    .line 2574
    .line 2575
    .line 2576
    .line 2577
    .line 2578
    .line 2579
    .line 2580
    .line 2581
    .line 2582
    .line 2583
    .line 2584
    .line 2585
    .line 2586
    .line 2587
    .line 2588
    .line 2589
    .line 2590
    .line 2591
    .line 2592
    .line 2593
    .line 2594
    .line 2595
    .line 2596
    .line 2597
    .line 2598
    .line 2599
    .line 2600
    .line 2601
    .line 2602
    .line 2603
    .line 2604
    .line 2605
    .line 2606
    .line 2607
    :pswitch_data_6
    .packed-switch 0x2
        :pswitch_65
        :pswitch_64
        :pswitch_63
        :pswitch_62
        :pswitch_61
        :pswitch_60
        :pswitch_5f
        :pswitch_5e
        :pswitch_5d
        :pswitch_5c
    .end packed-switch

    .line 2608
    .line 2609
    .line 2610
    .line 2611
    .line 2612
    .line 2613
    .line 2614
    .line 2615
    .line 2616
    .line 2617
    .line 2618
    .line 2619
    .line 2620
    .line 2621
    .line 2622
    .line 2623
    .line 2624
    .line 2625
    .line 2626
    .line 2627
    .line 2628
    .line 2629
    .line 2630
    .line 2631
    :pswitch_data_7
    .packed-switch 0x2
        :pswitch_71
        :pswitch_70
        :pswitch_6f
        :pswitch_6e
        :pswitch_6d
        :pswitch_6c
        :pswitch_6b
        :pswitch_6a
        :pswitch_69
    .end packed-switch
    .line 2632
    .line 2633
    .line 2634
    .line 2635
    .line 2636
    .line 2637
    .line 2638
    .line 2639
    .line 2640
    .line 2641
    .line 2642
    .line 2643
    .line 2644
    .line 2645
    .line 2646
    .line 2647
    .line 2648
    .line 2649
    .line 2650
    .line 2651
    .line 2652
    .line 2653
    .line 2654
    .line 2655
    .line 2656
    .line 2657
    .line 2658
    .line 2659
    .line 2660
    .line 2661
    .line 2662
    .line 2663
    .line 2664
    .line 2665
    .line 2666
    .line 2667
    .line 2668
    .line 2669
    .line 2670
    .line 2671
    .line 2672
    .line 2673
    .line 2674
    .line 2675
    .line 2676
    .line 2677
    .line 2678
    .line 2679
    .line 2680
    .line 2681
    .line 2682
    .line 2683
    .line 2684
    .line 2685
    .line 2686
    .line 2687
    .line 2688
    .line 2689
    .line 2690
    .line 2691
    .line 2692
    .line 2693
    .line 2694
    .line 2695
    .line 2696
    .line 2697
    .line 2698
    .line 2699
    .line 2700
    .line 2701
    .line 2702
    .line 2703
    .line 2704
    .line 2705
    .line 2706
    .line 2707
    .line 2708
    .line 2709
    .line 2710
    .line 2711
    .line 2712
    .line 2713
    .line 2714
    .line 2715
    .line 2716
    .line 2717
    .line 2718
    .line 2719
    .line 2720
    .line 2721
    .line 2722
    .line 2723
    .line 2724
    .line 2725
    .line 2726
    .line 2727
    .line 2728
    .line 2729
    .line 2730
    .line 2731
    .line 2732
    .line 2733
    .line 2734
    .line 2735
    .line 2736
    .line 2737
    .line 2738
    .line 2739
    .line 2740
    .line 2741
    .line 2742
    .line 2743
    .line 2744
    .line 2745
    .line 2746
    .line 2747
    .line 2748
    .line 2749
    .line 2750
    .line 2751
    .line 2752
    .line 2753
    .line 2754
    .line 2755
    .line 2756
    .line 2757
    .line 2758
    .line 2759
    .line 2760
    .line 2761
    .line 2762
    .line 2763
    .line 2764
    .line 2765
    .line 2766
    .line 2767
    .line 2768
    .line 2769
    .line 2770
    .line 2771
    .line 2772
    .line 2773
    .line 2774
    .line 2775
    .line 2776
    .line 2777
    .line 2778
    .line 2779
    .line 2780
    .line 2781
    .line 2782
    .line 2783
    .line 2784
    .line 2785
    .line 2786
    .line 2787
    .line 2788
    .line 2789
    .line 2790
    .line 2791
    .line 2792
    .line 2793
    .line 2794
    .line 2795
    .line 2796
    .line 2797
    .line 2798
    .line 2799
    .line 2800
    .line 2801
    .line 2802
    .line 2803
    .line 2804
    .line 2805
    .line 2806
    .line 2807
    .line 2808
    .line 2809
    .line 2810
    .line 2811
    .line 2812
    .line 2813
    .line 2814
    .line 2815
    .line 2816
    .line 2817
    .line 2818
    .line 2819
    .line 2820
    .line 2821
    .line 2822
    .line 2823
    .line 2824
    .line 2825
    .line 2826
    .line 2827
    .line 2828
    .line 2829
    .line 2830
    .line 2831
    .line 2832
    .line 2833
    .line 2834
    .line 2835
    .line 2836
    .line 2837
    .line 2838
    .line 2839
    .line 2840
    .line 2841
    .line 2842
    .line 2843
    .line 2844
    .line 2845
    .line 2846
    .line 2847
    .line 2848
    .line 2849
    .line 2850
    .line 2851
    .line 2852
    .line 2853
    .line 2854
    .line 2855
    .line 2856
    .line 2857
    .line 2858
    .line 2859
    .line 2860
    .line 2861
    .line 2862
    .line 2863
    .line 2864
    .line 2865
    .line 2866
    .line 2867
    .line 2868
    .line 2869
    .line 2870
    .line 2871
    .line 2872
    .line 2873
    .line 2874
    .line 2875
    .line 2876
    .line 2877
    .line 2878
    .line 2879
    .line 2880
    .line 2881
    .line 2882
    .line 2883
    .line 2884
    .line 2885
    .line 2886
    .line 2887
    .line 2888
    .line 2889
    .line 2890
    .line 2891
    .line 2892
    .line 2893
    .line 2894
    .line 2895
    .line 2896
    .line 2897
    .line 2898
    .line 2899
    .line 2900
    .line 2901
    .line 2902
    .line 2903
    .line 2904
    .line 2905
    .line 2906
    .line 2907
    .line 2908
    .line 2909
    .line 2910
    .line 2911
    .line 2912
    .line 2913
    .line 2914
    .line 2915
    .line 2916
    .line 2917
    .line 2918
    .line 2919
    .line 2920
    .line 2921
    .line 2922
    .line 2923
    .line 2924
    .line 2925
    .line 2926
    .line 2927
    .line 2928
    .line 2929
    .line 2930
    .line 2931
    .line 2932
    .line 2933
    .line 2934
    .line 2935
    .line 2936
    .line 2937
    .line 2938
    .line 2939
    .line 2940
    .line 2941
    .line 2942
    .line 2943
    .line 2944
    .line 2945
    .line 2946
    .line 2947
    .line 2948
    .line 2949
    .line 2950
    .line 2951
    .line 2952
    .line 2953
    .line 2954
    .line 2955
    .line 2956
    .line 2957
    .line 2958
    .line 2959
    .line 2960
    .line 2961
    .line 2962
    .line 2963
    .line 2964
    .line 2965
    .line 2966
    .line 2967
    .line 2968
    .line 2969
    .line 2970
    .line 2971
    .line 2972
    .line 2973
    .line 2974
    .line 2975
    .line 2976
    .line 2977
    .line 2978
    .line 2979
    .line 2980
    .line 2981
    .line 2982
    .line 2983
    .line 2984
    .line 2985
    .line 2986
    .line 2987
    .line 2988
    .line 2989
    .line 2990
    .line 2991
    .line 2992
    .line 2993
    .line 2994
    .line 2995
    .line 2996
    .line 2997
    .line 2998
    .line 2999
    .line 3000
    .line 3001
    .line 3002
    .line 3003
    .line 3004
    .line 3005
    .line 3006
    .line 3007
    .line 3008
    .line 3009
    .line 3010
    .line 3011
    .line 3012
    .line 3013
    .line 3014
    .line 3015
    .line 3016
    .line 3017
    .line 3018
    .line 3019
    .line 3020
    .line 3021
    .line 3022
    .line 3023
    .line 3024
    .line 3025
    .line 3026
    .line 3027
    .line 3028
    .line 3029
    .line 3030
    .line 3031
    .line 3032
    .line 3033
    .line 3034
    .line 3035
    .line 3036
    .line 3037
    .line 3038
    .line 3039
    .line 3040
    .line 3041
    .line 3042
    .line 3043
    .line 3044
    .line 3045
    .line 3046
    .line 3047
    .line 3048
    .line 3049
    .line 3050
    .line 3051
    .line 3052
    .line 3053
    .line 3054
    .line 3055
    .line 3056
    .line 3057
    .line 3058
    .line 3059
    .line 3060
    .line 3061
    .line 3062
    .line 3063
    .line 3064
    .line 3065
    .line 3066
    .line 3067
    .line 3068
    .line 3069
    .line 3070
    .line 3071
    .line 3072
    .line 3073
    .line 3074
    .line 3075
    .line 3076
    .line 3077
    .line 3078
    .line 3079
    .line 3080
    .line 3081
    .line 3082
    .line 3083
    .line 3084
    .line 3085
    .line 3086
    .line 3087
    .line 3088
    .line 3089
    .line 3090
    .line 3091
    .line 3092
    .line 3093
    .line 3094
    .line 3095
    .line 3096
    .line 3097
    .line 3098
    .line 3099
    .line 3100
    .line 3101
    .line 3102
    .line 3103
    .line 3104
    .line 3105
    .line 3106
    .line 3107
    .line 3108
    .line 3109
    .line 3110
    .line 3111
    .line 3112
.end method

.method public final newArray(I)[Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LA1/j;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-array p1, p1, [Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;

    .line 7
    .line 8
    return-object p1

    .line 9
    :pswitch_0
    new-array p1, p1, [Landroid/support/v4/media/RatingCompat;

    .line 10
    .line 11
    return-object p1

    .line 12
    :pswitch_1
    new-array p1, p1, [Landroid/support/v4/media/MediaMetadataCompat;

    .line 13
    .line 14
    return-object p1

    .line 15
    :pswitch_2
    new-array p1, p1, [Landroid/support/v4/media/MediaDescriptionCompat;

    .line 16
    .line 17
    return-object p1

    .line 18
    :pswitch_3
    new-array p1, p1, [Landroid/support/v4/media/MediaBrowserCompat$MediaItem;

    .line 19
    .line 20
    return-object p1

    .line 21
    :pswitch_4
    new-array p1, p1, [LW1/h;

    .line 22
    .line 23
    return-object p1

    .line 24
    :pswitch_5
    new-array p1, p1, [LW1/g;

    .line 25
    .line 26
    return-object p1

    .line 27
    :pswitch_6
    new-array p1, p1, [LW1/C;

    .line 28
    .line 29
    return-object p1

    .line 30
    :pswitch_7
    new-array p1, p1, [LW1/m;

    .line 31
    .line 32
    return-object p1

    .line 33
    :pswitch_8
    new-array p1, p1, [LW1/s;

    .line 34
    .line 35
    return-object p1

    .line 36
    :pswitch_9
    new-array p1, p1, [LW1/r;

    .line 37
    .line 38
    return-object p1

    .line 39
    :pswitch_a
    new-array p1, p1, [LW1/k;

    .line 40
    .line 41
    return-object p1

    .line 42
    :pswitch_b
    new-array p1, p1, [LW1/n;

    .line 43
    .line 44
    return-object p1

    .line 45
    :pswitch_c
    new-array p1, p1, [LW1/f;

    .line 46
    .line 47
    return-object p1

    .line 48
    :pswitch_d
    new-array p1, p1, [Lcom/google/android/gms/common/api/Status;

    .line 49
    .line 50
    return-object p1

    .line 51
    :pswitch_e
    new-array p1, p1, [Lcom/google/android/gms/common/api/Scope;

    .line 52
    .line 53
    return-object p1

    .line 54
    :pswitch_f
    new-array p1, p1, [LT1/d;

    .line 55
    .line 56
    return-object p1

    .line 57
    :pswitch_10
    new-array p1, p1, [LT1/b;

    .line 58
    .line 59
    return-object p1

    .line 60
    :pswitch_11
    new-array p1, p1, [Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;

    .line 61
    .line 62
    return-object p1

    .line 63
    :pswitch_12
    new-array p1, p1, [LR/i;

    .line 64
    .line 65
    return-object p1

    .line 66
    :pswitch_13
    new-array p1, p1, [LQ1/c;

    .line 67
    .line 68
    return-object p1

    .line 69
    :pswitch_14
    new-array p1, p1, [LH3/h;

    .line 70
    .line 71
    return-object p1

    .line 72
    :pswitch_15
    new-array p1, p1, [LG3/j;

    .line 73
    .line 74
    return-object p1

    .line 75
    :pswitch_16
    new-array p1, p1, [LG3/h;

    .line 76
    .line 77
    return-object p1

    .line 78
    :pswitch_17
    new-array p1, p1, [LE1/a;

    .line 79
    .line 80
    return-object p1

    .line 81
    :pswitch_18
    new-array p1, p1, [Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    .line 82
    .line 83
    return-object p1

    .line 84
    :pswitch_19
    new-array p1, p1, [LD1/c;

    .line 85
    .line 86
    return-object p1

    .line 87
    :pswitch_1a
    new-array p1, p1, [Landroidx/versionedparcelable/ParcelImpl;

    .line 88
    .line 89
    return-object p1

    .line 90
    :pswitch_1b
    new-array p1, p1, [LC1/a;

    .line 91
    .line 92
    return-object p1

    .line 93
    :pswitch_1c
    new-array p1, p1, [LA1/i;

    .line 94
    .line 95
    return-object p1

    .line 96
    nop

    .line 97
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
