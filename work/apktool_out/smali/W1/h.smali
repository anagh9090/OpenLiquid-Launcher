.class public final LW1/h;
.super LX1/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "LW1/h;",
            ">;"
        }
    .end annotation
.end field

.field public static final y:[Lcom/google/android/gms/common/api/Scope;

.field public static final z:[LT1/d;


# instance fields
.field public final k:I

.field public final l:I

.field public final m:I

.field public n:Ljava/lang/String;

.field public o:Landroid/os/IBinder;

.field public p:[Lcom/google/android/gms/common/api/Scope;

.field public q:Landroid/os/Bundle;

.field public r:Landroid/accounts/Account;

.field public s:[LT1/d;

.field public t:[LT1/d;

.field public final u:Z

.field public final v:I

.field public w:Z

.field public final x:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LA1/j;

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    invoke-direct {v0, v1}, LA1/j;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LW1/h;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    new-array v1, v0, [Lcom/google/android/gms/common/api/Scope;

    .line 12
    .line 13
    sput-object v1, LW1/h;->y:[Lcom/google/android/gms/common/api/Scope;

    .line 14
    .line 15
    new-array v0, v0, [LT1/d;

    .line 16
    .line 17
    sput-object v0, LW1/h;->z:[LT1/d;

    .line 18
    .line 19
    return-void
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

.method public constructor <init>(IIILjava/lang/String;Landroid/os/IBinder;[Lcom/google/android/gms/common/api/Scope;Landroid/os/Bundle;Landroid/accounts/Account;[LT1/d;[LT1/d;ZIZLjava/lang/String;)V
    .locals 5

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    .line 4
    .line 5
    if-nez p6, :cond_0

    .line 6
    .line 7
    sget-object v1, LW1/h;->y:[Lcom/google/android/gms/common/api/Scope;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object v1, p6

    .line 11
    :goto_0
    if-nez p7, :cond_1

    .line 12
    .line 13
    new-instance v2, Landroid/os/Bundle;

    .line 14
    .line 15
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 16
    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move-object v2, p7

    .line 20
    :goto_1
    sget-object v3, LW1/h;->z:[LT1/d;

    .line 21
    .line 22
    if-nez p9, :cond_2

    .line 23
    .line 24
    move-object v4, v3

    .line 25
    goto :goto_2

    .line 26
    :cond_2
    move-object v4, p9

    .line 27
    :goto_2
    if-nez p10, :cond_3

    .line 28
    .line 29
    goto :goto_3

    .line 30
    :cond_3
    move-object v3, p10

    .line 31
    :goto_3
    iput p1, p0, LW1/h;->k:I

    .line 32
    .line 33
    iput p2, p0, LW1/h;->l:I

    .line 34
    .line 35
    iput p3, p0, LW1/h;->m:I

    .line 36
    .line 37
    const-string p2, "com.google.android.gms"

    .line 38
    .line 39
    invoke-virtual {p2, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p3

    .line 43
    if-eqz p3, :cond_4

    .line 44
    .line 45
    iput-object p2, p0, LW1/h;->n:Ljava/lang/String;

    .line 46
    .line 47
    goto :goto_4

    .line 48
    :cond_4
    iput-object p4, p0, LW1/h;->n:Ljava/lang/String;

    .line 49
    .line 50
    :goto_4
    if-ge p1, v0, :cond_7

    .line 51
    .line 52
    const/4 p1, 0x0

    .line 53
    if-eqz p5, :cond_6

    .line 54
    .line 55
    sget p2, LW1/a;->l:I

    .line 56
    .line 57
    const-string p2, "com.google.android.gms.common.internal.IAccountAccessor"

    .line 58
    .line 59
    invoke-interface {p5, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 60
    .line 61
    .line 62
    move-result-object p3

    .line 63
    instance-of p4, p3, LW1/j;

    .line 64
    .line 65
    if-eqz p4, :cond_5

    .line 66
    .line 67
    check-cast p3, LW1/j;

    .line 68
    .line 69
    goto :goto_5

    .line 70
    :cond_5
    new-instance p3, LW1/I;

    .line 71
    .line 72
    invoke-direct {p3, p5, p2, v0}, Lcom/google/android/gms/internal/ads/w5;-><init>(Landroid/os/IBinder;Ljava/lang/String;I)V

    .line 73
    .line 74
    .line 75
    :goto_5
    if-eqz p3, :cond_6

    .line 76
    .line 77
    invoke-static {}, Landroid/os/Binder;->clearCallingIdentity()J

    .line 78
    .line 79
    .line 80
    move-result-wide p4

    .line 81
    :try_start_0
    check-cast p3, LW1/I;

    .line 82
    .line 83
    invoke-virtual {p3}, Lcom/google/android/gms/internal/ads/w5;->Q()Landroid/os/Parcel;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    invoke-virtual {p3, p2, v0}, Lcom/google/android/gms/internal/ads/w5;->O(Landroid/os/Parcel;I)Landroid/os/Parcel;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    sget-object p3, Landroid/accounts/Account;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 92
    .line 93
    invoke-static {p2, p3}, Li2/b;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 94
    .line 95
    .line 96
    move-result-object p3

    .line 97
    check-cast p3, Landroid/accounts/Account;

    .line 98
    .line 99
    invoke-virtual {p2}, Landroid/os/Parcel;->recycle()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 100
    .line 101
    .line 102
    invoke-static {p4, p5}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 103
    .line 104
    .line 105
    move-object p1, p3

    .line 106
    goto :goto_6

    .line 107
    :catchall_0
    move-exception v0

    .line 108
    move-object p1, v0

    .line 109
    invoke-static {p4, p5}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 110
    .line 111
    .line 112
    throw p1

    .line 113
    :catch_0
    invoke-static {p4, p5}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 114
    .line 115
    .line 116
    :cond_6
    :goto_6
    iput-object p1, p0, LW1/h;->r:Landroid/accounts/Account;

    .line 117
    .line 118
    goto :goto_7

    .line 119
    :cond_7
    iput-object p5, p0, LW1/h;->o:Landroid/os/IBinder;

    .line 120
    .line 121
    iput-object p8, p0, LW1/h;->r:Landroid/accounts/Account;

    .line 122
    .line 123
    :goto_7
    iput-object v1, p0, LW1/h;->p:[Lcom/google/android/gms/common/api/Scope;

    .line 124
    .line 125
    iput-object v2, p0, LW1/h;->q:Landroid/os/Bundle;

    .line 126
    .line 127
    iput-object v4, p0, LW1/h;->s:[LT1/d;

    .line 128
    .line 129
    iput-object v3, p0, LW1/h;->t:[LT1/d;

    .line 130
    .line 131
    move/from16 p1, p11

    .line 132
    .line 133
    iput-boolean p1, p0, LW1/h;->u:Z

    .line 134
    .line 135
    move/from16 p1, p12

    .line 136
    .line 137
    iput p1, p0, LW1/h;->v:I

    .line 138
    .line 139
    move/from16 p1, p13

    .line 140
    .line 141
    iput-boolean p1, p0, LW1/h;->w:Z

    .line 142
    .line 143
    move-object/from16 p1, p14

    .line 144
    .line 145
    iput-object p1, p0, LW1/h;->x:Ljava/lang/String;

    .line 146
    .line 147
    return-void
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
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LA1/j;->a(LW1/h;Landroid/os/Parcel;I)V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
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
