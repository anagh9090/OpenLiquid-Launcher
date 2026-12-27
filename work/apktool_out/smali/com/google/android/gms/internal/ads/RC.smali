.class public final Lcom/google/android/gms/internal/ads/RC;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lcom/google/android/gms/internal/ads/zo;

.field public final c:Lcom/google/android/gms/internal/ads/pt;

.field public final d:Lcom/google/android/gms/internal/ads/cs;

.field public e:Lcom/google/android/gms/internal/ads/Lt;

.field public f:Lcom/google/android/gms/internal/ads/Lt;

.field public final g:Lcom/google/android/gms/internal/ads/cs;

.field public final h:Landroid/os/Looper;

.field public final i:I

.field public final j:Lcom/google/android/gms/internal/ads/mB;

.field public final k:I

.field public final l:Z

.field public final m:Lcom/google/android/gms/internal/ads/AD;

.field public final n:J

.field public final o:J

.field public final p:Z

.field public q:Z

.field public final r:Ljava/lang/String;

.field public final s:Lcom/google/android/gms/internal/ads/MC;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/google/android/gms/internal/ads/O4;)V
    .locals 6

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/ads/pt;

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    invoke-direct {v0, v1, p2}, Lcom/google/android/gms/internal/ads/pt;-><init>(ILjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    new-instance p2, Lcom/google/android/gms/internal/ads/cs;

    .line 8
    .line 9
    invoke-direct {p2, p1, v1}, Lcom/google/android/gms/internal/ads/cs;-><init>(Landroid/content/Context;I)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lcom/google/android/gms/internal/ads/an;

    .line 13
    .line 14
    const/4 v2, 0x3

    .line 15
    invoke-direct {v1, p1, v2}, Lcom/google/android/gms/internal/ads/an;-><init>(Landroid/content/Context;I)V

    .line 16
    .line 17
    .line 18
    new-instance v2, Lcom/google/android/gms/internal/ads/Gy;

    .line 19
    .line 20
    const/16 v3, 0xe

    .line 21
    .line 22
    invoke-direct {v2, v3}, Lcom/google/android/gms/internal/ads/Gy;-><init>(I)V

    .line 23
    .line 24
    .line 25
    new-instance v3, Lcom/google/android/gms/internal/ads/cs;

    .line 26
    .line 27
    const/16 v4, 0x8

    .line 28
    .line 29
    invoke-direct {v3, p1, v4}, Lcom/google/android/gms/internal/ads/cs;-><init>(Landroid/content/Context;I)V

    .line 30
    .line 31
    .line 32
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/RC;->a:Landroid/content/Context;

    .line 39
    .line 40
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/RC;->c:Lcom/google/android/gms/internal/ads/pt;

    .line 41
    .line 42
    iput-object p2, p0, Lcom/google/android/gms/internal/ads/RC;->d:Lcom/google/android/gms/internal/ads/cs;

    .line 43
    .line 44
    iput-object v1, p0, Lcom/google/android/gms/internal/ads/RC;->e:Lcom/google/android/gms/internal/ads/Lt;

    .line 45
    .line 46
    iput-object v2, p0, Lcom/google/android/gms/internal/ads/RC;->f:Lcom/google/android/gms/internal/ads/Lt;

    .line 47
    .line 48
    iput-object v3, p0, Lcom/google/android/gms/internal/ads/RC;->g:Lcom/google/android/gms/internal/ads/cs;

    .line 49
    .line 50
    sget p1, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 51
    .line 52
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-eqz p1, :cond_0

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    :goto_0
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/RC;->h:Landroid/os/Looper;

    .line 64
    .line 65
    sget-object p1, Lcom/google/android/gms/internal/ads/mB;->b:Lcom/google/android/gms/internal/ads/mB;

    .line 66
    .line 67
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/RC;->j:Lcom/google/android/gms/internal/ads/mB;

    .line 68
    .line 69
    const/4 p1, 0x1

    .line 70
    iput p1, p0, Lcom/google/android/gms/internal/ads/RC;->k:I

    .line 71
    .line 72
    iput-boolean p1, p0, Lcom/google/android/gms/internal/ads/RC;->l:Z

    .line 73
    .line 74
    sget-object p2, Lcom/google/android/gms/internal/ads/AD;->c:Lcom/google/android/gms/internal/ads/AD;

    .line 75
    .line 76
    iput-object p2, p0, Lcom/google/android/gms/internal/ads/RC;->m:Lcom/google/android/gms/internal/ads/AD;

    .line 77
    .line 78
    new-instance p2, Lcom/google/android/gms/internal/ads/MC;

    .line 79
    .line 80
    const-wide/16 v0, 0x14

    .line 81
    .line 82
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/ads/sp;->u(J)J

    .line 83
    .line 84
    .line 85
    move-result-wide v0

    .line 86
    const-wide/16 v2, 0x1f4

    .line 87
    .line 88
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/ads/sp;->u(J)J

    .line 89
    .line 90
    .line 91
    move-result-wide v4

    .line 92
    invoke-direct {p2, v0, v1, v4, v5}, Lcom/google/android/gms/internal/ads/MC;-><init>(JJ)V

    .line 93
    .line 94
    .line 95
    iput-object p2, p0, Lcom/google/android/gms/internal/ads/RC;->s:Lcom/google/android/gms/internal/ads/MC;

    .line 96
    .line 97
    sget-object p2, Lcom/google/android/gms/internal/ads/zo;->a:Lcom/google/android/gms/internal/ads/zo;

    .line 98
    .line 99
    iput-object p2, p0, Lcom/google/android/gms/internal/ads/RC;->b:Lcom/google/android/gms/internal/ads/zo;

    .line 100
    .line 101
    iput-wide v2, p0, Lcom/google/android/gms/internal/ads/RC;->n:J

    .line 102
    .line 103
    const-wide/16 v0, 0x7d0

    .line 104
    .line 105
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/RC;->o:J

    .line 106
    .line 107
    iput-boolean p1, p0, Lcom/google/android/gms/internal/ads/RC;->p:Z

    .line 108
    .line 109
    const-string p1, ""

    .line 110
    .line 111
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/RC;->r:Ljava/lang/String;

    .line 112
    .line 113
    const/16 p1, -0x3e8

    .line 114
    .line 115
    iput p1, p0, Lcom/google/android/gms/internal/ads/RC;->i:I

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
.end method
