.class public final synthetic Lcom/anagh/openliquid/internal/leftpage/widgets/S;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:Landroidx/appcompat/widget/AppCompatEditText;

.field public final synthetic l:Landroid/content/Context;

.field public final synthetic m:Landroidx/appcompat/widget/AppCompatEditText;

.field public final synthetic n:Ljava/util/ArrayList;

.field public final synthetic o:Ljava/util/ArrayList;

.field public final synthetic p:[Ljava/lang/String;

.field public final synthetic q:[Ljava/lang/String;

.field public final synthetic r:I

.field public final synthetic s:Landroid/app/Dialog;

.field public final synthetic t:LB3/l;


# direct methods
.method public synthetic constructor <init>(Landroidx/appcompat/widget/AppCompatEditText;Landroid/content/Context;Landroidx/appcompat/widget/AppCompatEditText;Ljava/util/ArrayList;Ljava/util/ArrayList;[Ljava/lang/String;[Ljava/lang/String;ILandroid/app/Dialog;LB3/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/S;->k:Landroidx/appcompat/widget/AppCompatEditText;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/S;->l:Landroid/content/Context;

    iput-object p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/S;->m:Landroidx/appcompat/widget/AppCompatEditText;

    iput-object p4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/S;->n:Ljava/util/ArrayList;

    iput-object p5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/S;->o:Ljava/util/ArrayList;

    iput-object p6, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/S;->p:[Ljava/lang/String;

    iput-object p7, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/S;->q:[Ljava/lang/String;

    iput p8, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/S;->r:I

    iput-object p9, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/S;->s:Landroid/app/Dialog;

    iput-object p10, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/S;->t:LB3/l;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 9

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/S;->k:Landroidx/appcompat/widget/AppCompatEditText;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/appcompat/widget/AppCompatEditText;->getText()Landroid/text/Editable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, ""

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Landroidx/appcompat/widget/AppCompatEditText;->getText()Landroid/text/Editable;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object p1, v1

    .line 25
    :goto_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/S;->l:Landroid/content/Context;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    const p1, 0x7f1202c8

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    :cond_1
    move-object v5, p1

    .line 41
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/S;->m:Landroidx/appcompat/widget/AppCompatEditText;

    .line 42
    .line 43
    invoke-virtual {p1}, Landroidx/appcompat/widget/AppCompatEditText;->getText()Landroid/text/Editable;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    invoke-virtual {p1}, Landroidx/appcompat/widget/AppCompatEditText;->getText()Landroid/text/Editable;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    move-object v6, p1

    .line 62
    goto :goto_1

    .line 63
    :cond_2
    move-object v6, v1

    .line 64
    :goto_1
    new-instance v7, Ljava/util/ArrayList;

    .line 65
    .line 66
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 67
    .line 68
    .line 69
    const/4 p1, 0x0

    .line 70
    const/4 v0, 0x0

    .line 71
    :goto_2
    iget-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/S;->n:Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    if-ge v0, v4, :cond_6

    .line 78
    .line 79
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    check-cast v3, Landroidx/appcompat/widget/AppCompatEditText;

    .line 84
    .line 85
    invoke-virtual {v3}, Landroidx/appcompat/widget/AppCompatEditText;->getText()Landroid/text/Editable;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    if-eqz v3, :cond_3

    .line 90
    .line 91
    invoke-interface {v3}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    goto :goto_3

    .line 100
    :cond_3
    move-object v3, v1

    .line 101
    :goto_3
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 102
    .line 103
    .line 104
    move-result v4

    .line 105
    if-nez v4, :cond_5

    .line 106
    .line 107
    iget-object v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/S;->o:Ljava/util/ArrayList;

    .line 108
    .line 109
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 110
    .line 111
    .line 112
    move-result v8

    .line 113
    if-ge v0, v8, :cond_4

    .line 114
    .line 115
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    check-cast v4, Ljava/lang/Boolean;

    .line 120
    .line 121
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 122
    .line 123
    .line 124
    move-result v4

    .line 125
    if-eqz v4, :cond_4

    .line 126
    .line 127
    const/4 v4, 0x1

    .line 128
    goto :goto_4

    .line 129
    :cond_4
    const/4 v4, 0x0

    .line 130
    :goto_4
    new-instance v8, Lcom/anagh/openliquid/internal/leftpage/widgets/U;

    .line 131
    .line 132
    invoke-direct {v8, v3, v4}, Lcom/anagh/openliquid/internal/leftpage/widgets/U;-><init>(Ljava/lang/String;Z)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    :cond_5
    add-int/lit8 v0, v0, 0x1

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_6
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-eqz v0, :cond_7

    .line 146
    .line 147
    invoke-static {v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/W;->a(Landroid/content/Context;)Lcom/anagh/openliquid/internal/leftpage/widgets/V;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    iget-object v0, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/V;->d:Ljava/util/ArrayList;

    .line 152
    .line 153
    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 154
    .line 155
    .line 156
    :cond_7
    new-instance v3, Lcom/anagh/openliquid/internal/leftpage/widgets/V;

    .line 157
    .line 158
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/S;->p:[Ljava/lang/String;

    .line 159
    .line 160
    aget-object v4, v0, p1

    .line 161
    .line 162
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/S;->q:[Ljava/lang/String;

    .line 163
    .line 164
    aget-object v8, v0, p1

    .line 165
    .line 166
    invoke-direct/range {v3 .. v8}, Lcom/anagh/openliquid/internal/leftpage/widgets/V;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    iget p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/S;->r:I

    .line 170
    .line 171
    invoke-static {v2, p1, v3}, Lcom/anagh/openliquid/internal/leftpage/widgets/W;->d(Landroid/content/Context;ILcom/anagh/openliquid/internal/leftpage/widgets/V;)V

    .line 172
    .line 173
    .line 174
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/S;->s:Landroid/app/Dialog;

    .line 175
    .line 176
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 177
    .line 178
    .line 179
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/S;->t:LB3/l;

    .line 180
    .line 181
    invoke-virtual {p1}, LB3/l;->run()V

    .line 182
    .line 183
    .line 184
    return-void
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
