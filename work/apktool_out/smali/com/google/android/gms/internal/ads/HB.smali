.class public final Lcom/google/android/gms/internal/ads/HB;
.super Lcom/google/android/gms/internal/ads/JA;
.source "SourceFile"


# static fields
.field private static final zza:Lcom/google/android/gms/internal/ads/HB;

.field private static volatile zzb:Lcom/google/android/gms/internal/ads/gB;


# instance fields
.field private zzc:I

.field private zzd:I

.field private zze:Z

.field private zzf:Ljava/lang/String;

.field private zzg:Lcom/google/android/gms/internal/ads/QA;

.field private zzh:I

.field private zzi:Z

.field private zzj:Z

.field private zzk:Z

.field private zzl:Ljava/lang/String;

.field private zzm:I

.field private zzn:I

.field private zzo:I

.field private zzp:Z

.field private zzu:Lcom/google/android/gms/internal/ads/QA;

.field private zzv:Z

.field private zzw:J

.field private zzx:Lcom/google/android/gms/internal/ads/NA;

.field private zzy:Z

.field private zzz:Lcom/google/android/gms/internal/ads/NA;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/ads/HB;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/gms/internal/ads/HB;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/gms/internal/ads/HB;->zza:Lcom/google/android/gms/internal/ads/HB;

    .line 7
    .line 8
    const-class v1, Lcom/google/android/gms/internal/ads/HB;

    .line 9
    .line 10
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/ads/JA;->q(Ljava/lang/Class;Lcom/google/android/gms/internal/ads/JA;)V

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
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/google/android/gms/internal/ads/JA;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/HB;->zzf:Ljava/lang/String;

    .line 7
    .line 8
    sget-object v1, Lcom/google/android/gms/internal/ads/jB;->n:Lcom/google/android/gms/internal/ads/jB;

    .line 9
    .line 10
    iput-object v1, p0, Lcom/google/android/gms/internal/ads/HB;->zzg:Lcom/google/android/gms/internal/ads/QA;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/HB;->zzl:Ljava/lang/String;

    .line 13
    .line 14
    iput-object v1, p0, Lcom/google/android/gms/internal/ads/HB;->zzu:Lcom/google/android/gms/internal/ads/QA;

    .line 15
    .line 16
    sget-object v0, Lcom/google/android/gms/internal/ads/KA;->n:Lcom/google/android/gms/internal/ads/KA;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/HB;->zzx:Lcom/google/android/gms/internal/ads/NA;

    .line 19
    .line 20
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/HB;->zzz:Lcom/google/android/gms/internal/ads/NA;

    .line 21
    .line 22
    return-void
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


# virtual methods
.method public final u(ILcom/google/android/gms/internal/ads/JA;)Ljava/lang/Object;
    .locals 2

    .line 1
    const/4 p2, 0x1

    .line 2
    invoke-static {p1}, Lu/f;->a(I)I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    packed-switch p1, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 10
    .line 11
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 12
    .line 13
    .line 14
    throw p1

    .line 15
    :pswitch_0
    sget-object p1, Lcom/google/android/gms/internal/ads/HB;->zzb:Lcom/google/android/gms/internal/ads/gB;

    .line 16
    .line 17
    if-nez p1, :cond_1

    .line 18
    .line 19
    const-class p2, Lcom/google/android/gms/internal/ads/HB;

    .line 20
    .line 21
    monitor-enter p2

    .line 22
    :try_start_0
    sget-object p1, Lcom/google/android/gms/internal/ads/HB;->zzb:Lcom/google/android/gms/internal/ads/gB;

    .line 23
    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    new-instance p1, Lcom/google/android/gms/internal/ads/IA;

    .line 27
    .line 28
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    .line 31
    sput-object p1, Lcom/google/android/gms/internal/ads/HB;->zzb:Lcom/google/android/gms/internal/ads/gB;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    :goto_0
    monitor-exit p2

    .line 37
    return-object p1

    .line 38
    :goto_1
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    throw p1

    .line 40
    :cond_1
    return-object p1

    .line 41
    :pswitch_1
    sget-object p1, Lcom/google/android/gms/internal/ads/HB;->zza:Lcom/google/android/gms/internal/ads/HB;

    .line 42
    .line 43
    return-object p1

    .line 44
    :pswitch_2
    new-instance p1, Lcom/google/android/gms/internal/ads/n7;

    .line 45
    .line 46
    sget-object p2, Lcom/google/android/gms/internal/ads/HB;->zza:Lcom/google/android/gms/internal/ads/HB;

    .line 47
    .line 48
    invoke-direct {p1, p2}, Lcom/google/android/gms/internal/ads/HA;-><init>(Lcom/google/android/gms/internal/ads/JA;)V

    .line 49
    .line 50
    .line 51
    return-object p1

    .line 52
    :pswitch_3
    new-instance p1, Lcom/google/android/gms/internal/ads/HB;

    .line 53
    .line 54
    invoke-direct {p1}, Lcom/google/android/gms/internal/ads/HB;-><init>()V

    .line 55
    .line 56
    .line 57
    return-object p1

    .line 58
    :pswitch_4
    const/16 p1, 0x19

    .line 59
    .line 60
    new-array p1, p1, [Ljava/lang/Object;

    .line 61
    .line 62
    const-string v0, "zzc"

    .line 63
    .line 64
    const/4 v1, 0x0

    .line 65
    aput-object v0, p1, v1

    .line 66
    .line 67
    const-string v0, "zzd"

    .line 68
    .line 69
    aput-object v0, p1, p2

    .line 70
    .line 71
    sget-object p2, Lcom/google/android/gms/internal/ads/e4;->y:Lcom/google/android/gms/internal/ads/e4;

    .line 72
    .line 73
    const/4 v0, 0x2

    .line 74
    aput-object p2, p1, v0

    .line 75
    .line 76
    const-string p2, "zze"

    .line 77
    .line 78
    const/4 v0, 0x3

    .line 79
    aput-object p2, p1, v0

    .line 80
    .line 81
    const-string p2, "zzf"

    .line 82
    .line 83
    const/4 v0, 0x4

    .line 84
    aput-object p2, p1, v0

    .line 85
    .line 86
    const-string p2, "zzg"

    .line 87
    .line 88
    const/4 v0, 0x5

    .line 89
    aput-object p2, p1, v0

    .line 90
    .line 91
    const-string p2, "zzh"

    .line 92
    .line 93
    const/4 v0, 0x6

    .line 94
    aput-object p2, p1, v0

    .line 95
    .line 96
    sget-object p2, Lcom/google/android/gms/internal/ads/e4;->w:Lcom/google/android/gms/internal/ads/e4;

    .line 97
    .line 98
    const/4 v0, 0x7

    .line 99
    aput-object p2, p1, v0

    .line 100
    .line 101
    const-string p2, "zzi"

    .line 102
    .line 103
    const/16 v0, 0x8

    .line 104
    .line 105
    aput-object p2, p1, v0

    .line 106
    .line 107
    const-string p2, "zzj"

    .line 108
    .line 109
    const/16 v0, 0x9

    .line 110
    .line 111
    aput-object p2, p1, v0

    .line 112
    .line 113
    const-string p2, "zzk"

    .line 114
    .line 115
    const/16 v0, 0xa

    .line 116
    .line 117
    aput-object p2, p1, v0

    .line 118
    .line 119
    const-string p2, "zzl"

    .line 120
    .line 121
    const/16 v0, 0xb

    .line 122
    .line 123
    aput-object p2, p1, v0

    .line 124
    .line 125
    const-string p2, "zzm"

    .line 126
    .line 127
    const/16 v0, 0xc

    .line 128
    .line 129
    aput-object p2, p1, v0

    .line 130
    .line 131
    const-string p2, "zzn"

    .line 132
    .line 133
    const/16 v0, 0xd

    .line 134
    .line 135
    aput-object p2, p1, v0

    .line 136
    .line 137
    const-string p2, "zzo"

    .line 138
    .line 139
    const/16 v0, 0xe

    .line 140
    .line 141
    aput-object p2, p1, v0

    .line 142
    .line 143
    const-string p2, "zzp"

    .line 144
    .line 145
    const/16 v0, 0xf

    .line 146
    .line 147
    aput-object p2, p1, v0

    .line 148
    .line 149
    const-string p2, "zzu"

    .line 150
    .line 151
    const/16 v0, 0x10

    .line 152
    .line 153
    aput-object p2, p1, v0

    .line 154
    .line 155
    const-class p2, Lcom/google/android/gms/internal/ads/GB;

    .line 156
    .line 157
    const/16 v0, 0x11

    .line 158
    .line 159
    aput-object p2, p1, v0

    .line 160
    .line 161
    const-string p2, "zzv"

    .line 162
    .line 163
    const/16 v0, 0x12

    .line 164
    .line 165
    aput-object p2, p1, v0

    .line 166
    .line 167
    const-string p2, "zzw"

    .line 168
    .line 169
    const/16 v0, 0x13

    .line 170
    .line 171
    aput-object p2, p1, v0

    .line 172
    .line 173
    const-string p2, "zzx"

    .line 174
    .line 175
    const/16 v0, 0x14

    .line 176
    .line 177
    aput-object p2, p1, v0

    .line 178
    .line 179
    sget-object p2, Lcom/google/android/gms/internal/ads/e4;->u:Lcom/google/android/gms/internal/ads/e4;

    .line 180
    .line 181
    const/16 v0, 0x15

    .line 182
    .line 183
    aput-object p2, p1, v0

    .line 184
    .line 185
    const-string p2, "zzy"

    .line 186
    .line 187
    const/16 v0, 0x16

    .line 188
    .line 189
    aput-object p2, p1, v0

    .line 190
    .line 191
    const-string p2, "zzz"

    .line 192
    .line 193
    const/16 v0, 0x17

    .line 194
    .line 195
    aput-object p2, p1, v0

    .line 196
    .line 197
    sget-object p2, Lcom/google/android/gms/internal/ads/e4;->x:Lcom/google/android/gms/internal/ads/e4;

    .line 198
    .line 199
    const/16 v0, 0x18

    .line 200
    .line 201
    aput-object p2, p1, v0

    .line 202
    .line 203
    sget-object p2, Lcom/google/android/gms/internal/ads/HB;->zza:Lcom/google/android/gms/internal/ads/HB;

    .line 204
    .line 205
    const-string v0, "\u0001\u0013\u0000\u0001\u0001\u0013\u0013\u0000\u0004\u0000\u0001\u180c\u0000\u0002\u1007\u0001\u0003\u1008\u0002\u0004\u001a\u0005\u180c\u0003\u0006\u1007\u0004\u0007\u1007\u0005\u0008\u1007\u0006\t\u1008\u0007\n\u1004\u0008\u000b\u1004\t\u000c\u1004\n\r\u1007\u000b\u000e\u001b\u000f\u1007\u000c\u0010\u1002\r\u0011\u082c\u0012\u1007\u000e\u0013\u082c"

    .line 206
    .line 207
    new-instance v1, Lcom/google/android/gms/internal/ads/kB;

    .line 208
    .line 209
    invoke-direct {v1, p2, v0, p1}, Lcom/google/android/gms/internal/ads/kB;-><init>(Lcom/google/android/gms/internal/ads/lA;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    return-object v1

    .line 213
    :pswitch_5
    const/4 p1, 0x0

    .line 214
    return-object p1

    .line 215
    :pswitch_6
    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    return-object p1

    .line 220
    nop

    .line 221
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
