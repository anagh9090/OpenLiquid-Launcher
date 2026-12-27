.class public final Lcom/google/android/gms/internal/ads/Fm;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/jr;


# static fields
.field public static final n:Ljava/util/regex/Pattern;


# instance fields
.field public final k:Ljava/lang/String;

.field public final l:Lcom/google/android/gms/internal/ads/ur;

.field public final m:Lcom/google/android/gms/internal/ads/yr;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "([^;]+=[^;]+)(;\\s|$)"

    const/4 v1, 0x2

    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v0

    sput-object v0, Lcom/google/android/gms/internal/ads/Fm;->n:Ljava/util/regex/Pattern;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/google/android/gms/internal/ads/yr;Lcom/google/android/gms/internal/ads/ur;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Fm;->k:Ljava/lang/String;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/Fm;->m:Lcom/google/android/gms/internal/ads/yr;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/Fm;->l:Lcom/google/android/gms/internal/ads/ur;

    return-void
.end method


# virtual methods
.method public final k(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    check-cast p1, Lcom/google/android/gms/internal/ads/Em;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/Em;->a:Lorg/json/JSONObject;

    .line 4
    .line 5
    const-string v1, "http_timeout_millis"

    .line 6
    .line 7
    const v2, 0xea60

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 11
    .line 12
    .line 13
    move-result v5

    .line 14
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/Em;->b:Lcom/google/android/gms/internal/ads/mc;

    .line 15
    .line 16
    iget v1, v0, Lcom/google/android/gms/internal/ads/mc;->g:I

    .line 17
    .line 18
    const/4 v2, -0x2

    .line 19
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/Fm;->l:Lcom/google/android/gms/internal/ads/ur;

    .line 20
    .line 21
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/Fm;->m:Lcom/google/android/gms/internal/ads/yr;

    .line 22
    .line 23
    const-string v6, ""

    .line 24
    .line 25
    const/4 v7, 0x1

    .line 26
    if-ne v1, v2, :cond_9

    .line 27
    .line 28
    move-object v2, v6

    .line 29
    new-instance v6, Ljava/util/HashMap;

    .line 30
    .line 31
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 32
    .line 33
    .line 34
    iget-boolean v1, v0, Lcom/google/android/gms/internal/ads/mc;->e:Z

    .line 35
    .line 36
    if-eqz v1, :cond_6

    .line 37
    .line 38
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/Fm;->k:Ljava/lang/String;

    .line 39
    .line 40
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 41
    .line 42
    .line 43
    move-result v8

    .line 44
    if-nez v8, :cond_6

    .line 45
    .line 46
    sget-object v8, Lcom/google/android/gms/internal/ads/u7;->G0:Lcom/google/android/gms/internal/ads/r7;

    .line 47
    .line 48
    sget-object v9, LB1/r;->d:LB1/r;

    .line 49
    .line 50
    iget-object v9, v9, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 51
    .line 52
    invoke-virtual {v9, v8}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v8

    .line 56
    check-cast v8, Ljava/lang/Boolean;

    .line 57
    .line 58
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    const-string v9, "Cookie"

    .line 63
    .line 64
    if-eqz v8, :cond_5

    .line 65
    .line 66
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 67
    .line 68
    .line 69
    move-result v8

    .line 70
    if-eqz v8, :cond_0

    .line 71
    .line 72
    move-object v8, v2

    .line 73
    goto :goto_1

    .line 74
    :cond_0
    sget-object v8, Lcom/google/android/gms/internal/ads/Fm;->n:Ljava/util/regex/Pattern;

    .line 75
    .line 76
    invoke-virtual {v8, v1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    move-object v8, v2

    .line 81
    :cond_1
    :goto_0
    invoke-virtual {v1}, Ljava/util/regex/Matcher;->find()Z

    .line 82
    .line 83
    .line 84
    move-result v10

    .line 85
    if-eqz v10, :cond_4

    .line 86
    .line 87
    invoke-virtual {v1, v7}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v10

    .line 91
    if-eqz v10, :cond_1

    .line 92
    .line 93
    sget-object v11, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 94
    .line 95
    invoke-virtual {v10, v11}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v12

    .line 99
    const-string v13, "id="

    .line 100
    .line 101
    invoke-virtual {v12, v13}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 102
    .line 103
    .line 104
    move-result v12

    .line 105
    if-nez v12, :cond_2

    .line 106
    .line 107
    invoke-virtual {v10, v11}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v11

    .line 111
    const-string v12, "ide="

    .line 112
    .line 113
    invoke-virtual {v11, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 114
    .line 115
    .line 116
    move-result v11

    .line 117
    if-eqz v11, :cond_1

    .line 118
    .line 119
    :cond_2
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 120
    .line 121
    .line 122
    move-result v11

    .line 123
    if-nez v11, :cond_3

    .line 124
    .line 125
    const-string v11, "; "

    .line 126
    .line 127
    invoke-virtual {v8, v11}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v8

    .line 131
    :cond_3
    invoke-virtual {v8, v10}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v8

    .line 135
    goto :goto_0

    .line 136
    :cond_4
    :goto_1
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    if-nez v1, :cond_6

    .line 141
    .line 142
    invoke-virtual {v6, v9, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    goto :goto_2

    .line 146
    :cond_5
    invoke-virtual {v6, v9, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    :cond_6
    :goto_2
    iget-boolean v1, v0, Lcom/google/android/gms/internal/ads/mc;->d:Z

    .line 150
    .line 151
    if-eqz v1, :cond_7

    .line 152
    .line 153
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Em;->a:Lorg/json/JSONObject;

    .line 154
    .line 155
    invoke-static {v6, p1}, Lcom/google/android/gms/internal/ads/Cl;->f(Ljava/util/HashMap;Lorg/json/JSONObject;)V

    .line 156
    .line 157
    .line 158
    :cond_7
    iget-object p1, v0, Lcom/google/android/gms/internal/ads/mc;->c:Ljava/lang/String;

    .line 159
    .line 160
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    if-nez v1, :cond_8

    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_8
    move-object p1, v2

    .line 168
    :goto_3
    invoke-interface {v3, v7}, Lcom/google/android/gms/internal/ads/ur;->g(Z)Lcom/google/android/gms/internal/ads/ur;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v4, v3}, Lcom/google/android/gms/internal/ads/yr;->a(Lcom/google/android/gms/internal/ads/ur;)V

    .line 172
    .line 173
    .line 174
    new-instance v3, Lcom/google/android/gms/internal/ads/Cm;

    .line 175
    .line 176
    sget-object v1, Lcom/google/android/gms/internal/ads/yt;->c:Ljava/nio/charset/Charset;

    .line 177
    .line 178
    invoke-virtual {p1, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 179
    .line 180
    .line 181
    move-result-object v7

    .line 182
    const-string v8, ""

    .line 183
    .line 184
    iget-object v4, v0, Lcom/google/android/gms/internal/ads/mc;->f:Ljava/lang/String;

    .line 185
    .line 186
    iget-boolean v9, v0, Lcom/google/android/gms/internal/ads/mc;->d:Z

    .line 187
    .line 188
    invoke-direct/range {v3 .. v9}, Lcom/google/android/gms/internal/ads/Cm;-><init>(Ljava/lang/String;ILjava/util/HashMap;[BLjava/lang/String;Z)V

    .line 189
    .line 190
    .line 191
    return-object v3

    .line 192
    :cond_9
    move-object v2, v6

    .line 193
    if-ne v1, v7, :cond_b

    .line 194
    .line 195
    iget-object p1, v0, Lcom/google/android/gms/internal/ads/mc;->a:Ljava/util/List;

    .line 196
    .line 197
    if-eqz p1, :cond_a

    .line 198
    .line 199
    const-string v0, ", "

    .line 200
    .line 201
    invoke-static {v0, p1}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v6

    .line 205
    invoke-static {v6}, LE1/k;->e(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    goto :goto_4

    .line 209
    :cond_a
    move-object v6, v2

    .line 210
    :goto_4
    new-instance p1, Lcom/google/android/gms/internal/ads/Xl;

    .line 211
    .line 212
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    const-string v1, "Error building request URL: "

    .line 217
    .line 218
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    const/4 v1, 0x2

    .line 223
    invoke-direct {p1, v1, v0}, Lcom/google/android/gms/internal/ads/Xl;-><init>(ILjava/lang/String;)V

    .line 224
    .line 225
    .line 226
    goto :goto_5

    .line 227
    :cond_b
    new-instance p1, Lcom/google/android/gms/internal/ads/Xl;

    .line 228
    .line 229
    invoke-direct {p1, v7}, Lcom/google/android/gms/internal/ads/Xl;-><init>(I)V

    .line 230
    .line 231
    .line 232
    :goto_5
    invoke-interface {v3, p1}, Lcom/google/android/gms/internal/ads/ur;->f(Ljava/lang/Throwable;)Lcom/google/android/gms/internal/ads/ur;

    .line 233
    .line 234
    .line 235
    const/4 v0, 0x0

    .line 236
    invoke-interface {v3, v0}, Lcom/google/android/gms/internal/ads/ur;->g(Z)Lcom/google/android/gms/internal/ads/ur;

    .line 237
    .line 238
    .line 239
    invoke-virtual {v4, v3}, Lcom/google/android/gms/internal/ads/yr;->a(Lcom/google/android/gms/internal/ads/ur;)V

    .line 240
    .line 241
    .line 242
    throw p1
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
