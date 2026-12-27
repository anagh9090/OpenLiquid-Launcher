.class public final Lcom/anagh/openliquid/internal/X;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/anagh/openliquid/internal/k;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/Z;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/internal/X;->a:I

    .line 2
    .line 3
    packed-switch p2, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/anagh/openliquid/internal/X;->b:Ljava/lang/Object;

    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance p2, Lcom/anagh/openliquid/internal/V;

    .line 16
    .line 17
    invoke-direct {p2, p1}, Lcom/anagh/openliquid/internal/V;-><init>(Lcom/anagh/openliquid/internal/Z;)V

    .line 18
    .line 19
    .line 20
    iput-object p2, p0, Lcom/anagh/openliquid/internal/X;->b:Ljava/lang/Object;

    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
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


# virtual methods
.method public final a(Landroid/content/res/XmlResourceParser;)J
    .locals 7

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/X;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const-wide/16 v1, -0x1

    .line 11
    .line 12
    move-wide v3, v1

    .line 13
    :cond_0
    :goto_0
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    const/4 v6, 0x3

    .line 18
    if-ne v5, v6, :cond_2

    .line 19
    .line 20
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 21
    .line 22
    .line 23
    move-result v6

    .line 24
    if-le v6, v0, :cond_1

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    return-wide v3

    .line 28
    :cond_2
    :goto_1
    const/4 v6, 0x2

    .line 29
    if-ne v5, v6, :cond_0

    .line 30
    .line 31
    cmp-long v5, v3, v1

    .line 32
    .line 33
    if-lez v5, :cond_3

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    const-string v6, "favorite"

    .line 41
    .line 42
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    if-eqz v5, :cond_0

    .line 47
    .line 48
    iget-object v3, p0, Lcom/anagh/openliquid/internal/X;->b:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v3, Lcom/anagh/openliquid/internal/V;

    .line 51
    .line 52
    invoke-virtual {v3, p1}, Lcom/anagh/openliquid/internal/h;->a(Landroid/content/res/XmlResourceParser;)J

    .line 53
    .line 54
    .line 55
    move-result-wide v3

    .line 56
    goto :goto_0

    .line 57
    :pswitch_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/X;->b:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p1, Lcom/anagh/openliquid/internal/Z;

    .line 60
    .line 61
    iget-object v0, p1, Lcom/anagh/openliquid/internal/l;->b:Landroid/content/pm/PackageManager;

    .line 62
    .line 63
    invoke-static {v0}, Lcom/anagh/openliquid/internal/P2;->c(Landroid/content/pm/PackageManager;)Lcom/anagh/openliquid/internal/P2;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-eqz v0, :cond_4

    .line 68
    .line 69
    const-string v1, "xml"

    .line 70
    .line 71
    iget-object v2, v0, Lcom/anagh/openliquid/internal/P2;->l:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v2, Ljava/lang/String;

    .line 74
    .line 75
    iget-object v0, v0, Lcom/anagh/openliquid/internal/P2;->m:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v0, Landroid/content/res/Resources;

    .line 78
    .line 79
    const-string v3, "partner_folder"

    .line 80
    .line 81
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_4

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    const-string v2, "folder"

    .line 92
    .line 93
    invoke-static {v1, v2}, Lcom/anagh/openliquid/internal/l;->b(Landroid/content/res/XmlResourceParser;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    new-instance v2, Lcom/anagh/openliquid/internal/i;

    .line 97
    .line 98
    new-instance v3, Ljava/util/HashMap;

    .line 99
    .line 100
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 101
    .line 102
    .line 103
    new-instance v4, Lcom/anagh/openliquid/internal/V;

    .line 104
    .line 105
    invoke-direct {v4, p1}, Lcom/anagh/openliquid/internal/V;-><init>(Lcom/anagh/openliquid/internal/Z;)V

    .line 106
    .line 107
    .line 108
    const-string v5, "favorite"

    .line 109
    .line 110
    invoke-virtual {v3, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    new-instance v4, Lcom/anagh/openliquid/internal/Y;

    .line 114
    .line 115
    const/4 v5, 0x1

    .line 116
    invoke-direct {v4, p1, v0, v5}, Lcom/anagh/openliquid/internal/i;-><init>(Lcom/anagh/openliquid/internal/l;Ljava/lang/Object;I)V

    .line 117
    .line 118
    .line 119
    const-string v0, "shortcut"

    .line 120
    .line 121
    invoke-virtual {v3, v0, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    const/4 v0, 0x0

    .line 125
    invoke-direct {v2, p1, v3, v0}, Lcom/anagh/openliquid/internal/i;-><init>(Lcom/anagh/openliquid/internal/l;Ljava/lang/Object;I)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v2, v1}, Lcom/anagh/openliquid/internal/i;->a(Landroid/content/res/XmlResourceParser;)J

    .line 129
    .line 130
    .line 131
    move-result-wide v0

    .line 132
    goto :goto_2

    .line 133
    :cond_4
    const-wide/16 v0, -0x1

    .line 134
    .line 135
    :goto_2
    return-wide v0

    .line 136
    nop

    .line 137
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
.end method
