.class public final synthetic Lcom/google/android/gms/internal/ads/qa;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/zt;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/google/android/gms/internal/ads/qa;->a:I

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/qa;->b:Ljava/lang/Object;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/qa;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/qa;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/google/android/gms/internal/ads/Cm;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/qa;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, LQ0/j;

    .line 11
    .line 12
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/Cm;->c:Ljava/util/HashMap;

    .line 13
    .line 14
    iget-object v2, p1, Lcom/google/android/gms/internal/ads/Cm;->e:Ljava/lang/String;

    .line 15
    .line 16
    const-string v3, "Content-Type"

    .line 17
    .line 18
    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    sget-object v1, LA1/r;->A:LA1/r;

    .line 22
    .line 23
    iget-object v1, v1, LA1/r;->c:Lcom/google/android/gms/ads/internal/util/J;

    .line 24
    .line 25
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/qa;->c:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v2, Lcom/google/android/gms/internal/ads/lc;

    .line 28
    .line 29
    iget-object v3, v2, Lcom/google/android/gms/internal/ads/lc;->l:LE1/a;

    .line 30
    .line 31
    iget-object v3, v3, LE1/a;->k:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v0, v0, LQ0/j;->h:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, Landroid/content/Context;

    .line 36
    .line 37
    invoke-virtual {v1, v0, v3}, Lcom/google/android/gms/ads/internal/util/J;->w(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/Cm;->c:Ljava/util/HashMap;

    .line 42
    .line 43
    const-string v3, "User-Agent"

    .line 44
    .line 45
    invoke-virtual {v1, v3, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    new-instance v4, Lcom/google/android/gms/internal/ads/Zb;

    .line 49
    .line 50
    new-instance v7, Landroid/os/Bundle;

    .line 51
    .line 52
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_0

    .line 68
    .line 69
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    check-cast v1, Ljava/util/Map$Entry;

    .line 74
    .line 75
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    check-cast v3, Ljava/lang/String;

    .line 80
    .line 81
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    check-cast v1, Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {v7, v3, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_0
    iget-object v10, v2, Lcom/google/android/gms/internal/ads/lc;->n:Ljava/lang/String;

    .line 92
    .line 93
    iget-object v11, v2, Lcom/google/android/gms/internal/ads/lc;->r:Ljava/lang/String;

    .line 94
    .line 95
    iget-object v5, p1, Lcom/google/android/gms/internal/ads/Cm;->a:Ljava/lang/String;

    .line 96
    .line 97
    iget v6, p1, Lcom/google/android/gms/internal/ads/Cm;->b:I

    .line 98
    .line 99
    iget-object v8, p1, Lcom/google/android/gms/internal/ads/Cm;->d:[B

    .line 100
    .line 101
    iget-boolean v9, p1, Lcom/google/android/gms/internal/ads/Cm;->f:Z

    .line 102
    .line 103
    invoke-direct/range {v4 .. v11}, Lcom/google/android/gms/internal/ads/Zb;-><init>(Ljava/lang/String;ILandroid/os/Bundle;[BZLjava/lang/String;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    return-object v4

    .line 107
    :pswitch_0
    move-object v7, p1

    .line 108
    check-cast v7, Ljava/util/List;

    .line 109
    .line 110
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/qa;->b:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast p1, Lcom/google/android/gms/internal/ads/kk;

    .line 113
    .line 114
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    .line 116
    .line 117
    const/4 v0, 0x0

    .line 118
    if-eqz v7, :cond_3

    .line 119
    .line 120
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    if-eqz v1, :cond_1

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_1
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/qa;->c:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast v1, Lorg/json/JSONObject;

    .line 130
    .line 131
    const-string v2, "text"

    .line 132
    .line 133
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v6

    .line 137
    const-string v2, "bg_color"

    .line 138
    .line 139
    invoke-static {v2, v1}, Lcom/google/android/gms/internal/ads/kk;->d(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Integer;

    .line 140
    .line 141
    .line 142
    move-result-object v8

    .line 143
    const-string v2, "text_color"

    .line 144
    .line 145
    invoke-static {v2, v1}, Lcom/google/android/gms/internal/ads/kk;->d(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Integer;

    .line 146
    .line 147
    .line 148
    move-result-object v9

    .line 149
    const-string v2, "text_size"

    .line 150
    .line 151
    const/4 v3, -0x1

    .line 152
    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 153
    .line 154
    .line 155
    move-result v2

    .line 156
    const-string v3, "allow_pub_rendering"

    .line 157
    .line 158
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 159
    .line 160
    .line 161
    const-string v3, "animation_ms"

    .line 162
    .line 163
    const/16 v4, 0x3e8

    .line 164
    .line 165
    invoke-virtual {v1, v3, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 166
    .line 167
    .line 168
    move-result v3

    .line 169
    const-string v4, "presentation_ms"

    .line 170
    .line 171
    const/16 v5, 0xfa0

    .line 172
    .line 173
    invoke-virtual {v1, v4, v5}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    new-instance v5, Lcom/google/android/gms/internal/ads/m8;

    .line 178
    .line 179
    if-lez v2, :cond_2

    .line 180
    .line 181
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    :cond_2
    move-object v10, v0

    .line 186
    add-int v11, v1, v3

    .line 187
    .line 188
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/kk;->h:Lcom/google/android/gms/internal/ads/q8;

    .line 189
    .line 190
    iget v12, p1, Lcom/google/android/gms/internal/ads/q8;->o:I

    .line 191
    .line 192
    invoke-direct/range {v5 .. v12}, Lcom/google/android/gms/internal/ads/m8;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;II)V

    .line 193
    .line 194
    .line 195
    move-object v0, v5

    .line 196
    :cond_3
    :goto_1
    return-object v0

    .line 197
    :pswitch_1
    check-cast p1, Lcom/google/android/gms/internal/ads/ia;

    .line 198
    .line 199
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/qa;->b:Ljava/lang/Object;

    .line 200
    .line 201
    check-cast v0, Ljava/lang/String;

    .line 202
    .line 203
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/qa;->c:Ljava/lang/Object;

    .line 204
    .line 205
    check-cast v1, Lcom/google/android/gms/internal/ads/m9;

    .line 206
    .line 207
    invoke-interface {p1, v0, v1}, Lcom/google/android/gms/internal/ads/ia;->f(Ljava/lang/String;Lcom/google/android/gms/internal/ads/m9;)V

    .line 208
    .line 209
    .line 210
    return-object p1

    .line 211
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
