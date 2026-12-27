.class public final LE3/d;
.super Lr0/e0;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final E:Landroid/widget/TextView;

.field public final F:Landroidx/appcompat/widget/AppCompatImageView;

.field public final G:Landroidx/appcompat/widget/AppCompatImageView;

.field public final H:Landroidx/appcompat/widget/AppCompatImageView;

.field public final I:Landroid/view/View;

.field public J:Ljava/lang/Boolean;

.field public final synthetic K:LE3/e;


# direct methods
.method public constructor <init>(LE3/e;Landroid/view/View;)V
    .locals 2

    .line 1
    iput-object p1, p0, LE3/d;->K:LE3/e;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lr0/e0;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    const p1, 0x7f0a0253

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Landroid/widget/TextView;

    .line 14
    .line 15
    iput-object p1, p0, LE3/d;->E:Landroid/widget/TextView;

    .line 16
    .line 17
    const p1, 0x7f0a021d

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Landroidx/appcompat/widget/AppCompatImageView;

    .line 25
    .line 26
    iput-object p1, p0, LE3/d;->F:Landroidx/appcompat/widget/AppCompatImageView;

    .line 27
    .line 28
    const p1, 0x7f0a01b8

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Landroidx/appcompat/widget/AppCompatImageView;

    .line 36
    .line 37
    iput-object p1, p0, LE3/d;->G:Landroidx/appcompat/widget/AppCompatImageView;

    .line 38
    .line 39
    const v0, 0x7f0a035d

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Landroidx/appcompat/widget/AppCompatImageView;

    .line 47
    .line 48
    iput-object v0, p0, LE3/d;->H:Landroidx/appcompat/widget/AppCompatImageView;

    .line 49
    .line 50
    const v1, 0x7f0a049b

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    iput-object p2, p0, LE3/d;->I:Landroid/view/View;

    .line 58
    .line 59
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 63
    .line 64
    .line 65
    return-void
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
.end method

.method public static F(LE3/d;Z)V
    .locals 3

    .line 1
    iget-object v0, p0, LE3/d;->J:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ne v0, p1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, LE3/d;->K:LE3/e;

    .line 13
    .line 14
    iget v1, v0, LE3/e;->s:I

    .line 15
    .line 16
    iget-object v2, p0, Lr0/e0;->k:Landroid/view/View;

    .line 17
    .line 18
    invoke-virtual {v2, v1}, Landroid/view/View;->setBackgroundResource(I)V

    .line 19
    .line 20
    .line 21
    iget v1, v0, LE3/e;->t:I

    .line 22
    .line 23
    iget-object v2, p0, LE3/d;->E:Landroid/widget/TextView;

    .line 24
    .line 25
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 26
    .line 27
    .line 28
    iget-object v1, v0, LE3/e;->v:Landroid/content/res/ColorStateList;

    .line 29
    .line 30
    iget-object v2, p0, LE3/d;->G:Landroidx/appcompat/widget/AppCompatImageView;

    .line 31
    .line 32
    invoke-static {v2, v1}, Landroid/support/v4/media/session/i;->H(Landroid/widget/ImageView;Landroid/content/res/ColorStateList;)V

    .line 33
    .line 34
    .line 35
    iget-object v1, v0, LE3/e;->v:Landroid/content/res/ColorStateList;

    .line 36
    .line 37
    iget-object v2, p0, LE3/d;->H:Landroidx/appcompat/widget/AppCompatImageView;

    .line 38
    .line 39
    invoke-static {v2, v1}, Landroid/support/v4/media/session/i;->H(Landroid/widget/ImageView;Landroid/content/res/ColorStateList;)V

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, LE3/d;->I:Landroid/view/View;

    .line 43
    .line 44
    if-eqz v1, :cond_1

    .line 45
    .line 46
    iget v0, v0, LE3/e;->u:I

    .line 47
    .line 48
    invoke-virtual {v1, v0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 49
    .line 50
    .line 51
    :cond_1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iput-object p1, p0, LE3/d;->J:Ljava/lang/Boolean;

    .line 56
    .line 57
    return-void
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
.method public onClick(Landroid/view/View;)V
    .locals 6

    .line 1
    iget-object v0, p0, LE3/d;->K:LE3/e;

    .line 2
    .line 3
    iget-object v1, v0, LE3/e;->o:Lcom/anagh/openliquid/activity/IconChangeActivity;

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    iget-object v1, v0, LE3/e;->n:Ljava/util/ArrayList;

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lr0/e0;->h()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, -0x1

    .line 16
    if-eq v1, v2, :cond_1

    .line 17
    .line 18
    iget-object v3, v0, LE3/e;->n:Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-ge v1, v3, :cond_1

    .line 25
    .line 26
    iget-object v3, v0, LE3/e;->n:Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, LJ3/a;

    .line 33
    .line 34
    iget-object v0, v0, LE3/e;->o:Lcom/anagh/openliquid/activity/IconChangeActivity;

    .line 35
    .line 36
    iget-object v4, p0, LE3/d;->F:Landroidx/appcompat/widget/AppCompatImageView;

    .line 37
    .line 38
    iget v5, v3, LJ3/a;->a:I

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    if-eqz p1, :cond_1

    .line 44
    .line 45
    :try_start_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 46
    .line 47
    .line 48
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    iget-object v3, v3, LJ3/a;->d:Ljava/lang/String;

    .line 50
    .line 51
    const v5, 0x7f0a01b8

    .line 52
    .line 53
    .line 54
    if-ne p1, v5, :cond_0

    .line 55
    .line 56
    if-eqz v3, :cond_1

    .line 57
    .line 58
    :try_start_1
    invoke-virtual {v0, v4, v3, v1}, Lcom/anagh/openliquid/activity/IconChangeActivity;->L(Landroidx/appcompat/widget/AppCompatImageView;Ljava/lang/String;I)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :catchall_0
    move-exception p1

    .line 63
    goto :goto_0

    .line 64
    :cond_0
    const v4, 0x7f0a035d

    .line 65
    .line 66
    .line 67
    if-ne p1, v4, :cond_1

    .line 68
    .line 69
    if-eqz v3, :cond_1

    .line 70
    .line 71
    new-instance p1, Landroid/content/Intent;

    .line 72
    .line 73
    const-string v4, "com.anagh.openliquid.ACTION_RELOAD_ICON"

    .line 74
    .line 75
    invoke-direct {p1, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const-string v4, "EXTRA_COMPONENT_NAME"

    .line 79
    .line 80
    invoke-virtual {p1, v4, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 81
    .line 82
    .line 83
    const-string v4, "EXTRA_ICON_ID"

    .line 84
    .line 85
    invoke-virtual {p1, v4, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-virtual {p1, v2}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, p1}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 96
    .line 97
    .line 98
    iget-object p1, v0, Lcom/anagh/openliquid/activity/IconChangeActivity;->U:Lh4/a;

    .line 99
    .line 100
    new-instance v2, LB3/m;

    .line 101
    .line 102
    const/4 v4, 0x3

    .line 103
    invoke-direct {v2, v4, v0, v3}, LB3/m;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    new-instance v3, Lp4/a;

    .line 107
    .line 108
    invoke-direct {v3, v2}, Lp4/a;-><init>(Ljava/util/concurrent/Callable;)V

    .line 109
    .line 110
    .line 111
    sget-object v2, Lt4/f;->b:Lf4/e;

    .line 112
    .line 113
    invoke-virtual {v3, v2}, Landroid/support/v4/media/session/i;->P(Lf4/e;)Lp4/b;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    invoke-static {}, Lg4/b;->a()Lg4/e;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    new-instance v4, Lcom/anagh/openliquid/activity/p;

    .line 122
    .line 123
    const/4 v5, 0x1

    .line 124
    invoke-direct {v4, v0, v1, v5}, Lcom/anagh/openliquid/activity/p;-><init>(Lcom/anagh/openliquid/activity/IconChangeActivity;II)V

    .line 125
    .line 126
    .line 127
    new-instance v1, Lcom/anagh/openliquid/activity/q;

    .line 128
    .line 129
    const/4 v5, 0x3

    .line 130
    invoke-direct {v1, v0, v5}, Lcom/anagh/openliquid/activity/q;-><init>(Lcom/anagh/openliquid/activity/IconChangeActivity;I)V

    .line 131
    .line 132
    .line 133
    new-instance v0, Lm4/a;

    .line 134
    .line 135
    const/4 v5, 0x1

    .line 136
    invoke-direct {v0, v4, v1, v5}, Lm4/a;-><init>(Lj4/b;Ljava/lang/Object;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 137
    .line 138
    .line 139
    :try_start_2
    new-instance v1, Lo4/b;

    .line 140
    .line 141
    const/4 v4, 0x1

    .line 142
    invoke-direct {v1, v0, v3, v4}, Lo4/b;-><init>(Ljava/lang/Object;Lg4/e;I)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v2, v1}, Landroid/support/v4/media/session/i;->N(Lf4/f;)V
    :try_end_2
    .catch Ljava/lang/NullPointerException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 146
    .line 147
    .line 148
    :try_start_3
    invoke-virtual {p1, v0}, Lh4/a;->a(Lh4/b;)Z

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :catchall_1
    move-exception p1

    .line 153
    invoke-static {p1}, Lcom/bumptech/glide/d;->h0(Ljava/lang/Throwable;)V

    .line 154
    .line 155
    .line 156
    new-instance v0, Ljava/lang/NullPointerException;

    .line 157
    .line 158
    const-string v1, "subscribeActual failed"

    .line 159
    .line 160
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 164
    .line 165
    .line 166
    throw v0

    .line 167
    :catch_0
    move-exception p1

    .line 168
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 169
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    :cond_1
    return-void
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
