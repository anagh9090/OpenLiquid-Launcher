.class public final synthetic Lcom/anagh/openliquid/activity/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# instance fields
.field public final synthetic k:Lcom/anagh/openliquid/activity/IconChangeActivity;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:I

.field public final synthetic n:Landroidx/appcompat/app/h;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/activity/IconChangeActivity;Ljava/lang/String;ILandroidx/appcompat/app/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/activity/n;->k:Lcom/anagh/openliquid/activity/IconChangeActivity;

    iput-object p2, p0, Lcom/anagh/openliquid/activity/n;->l:Ljava/lang/String;

    iput p3, p0, Lcom/anagh/openliquid/activity/n;->m:I

    iput-object p4, p0, Lcom/anagh/openliquid/activity/n;->n:Landroidx/appcompat/app/h;

    return-void
.end method


# virtual methods
.method public final onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 5

    .line 1
    const/4 p1, 0x1

    .line 2
    const/4 p2, 0x0

    .line 3
    iget-object p4, p0, Lcom/anagh/openliquid/activity/n;->l:Ljava/lang/String;

    .line 4
    .line 5
    iget p5, p0, Lcom/anagh/openliquid/activity/n;->m:I

    .line 6
    .line 7
    sget v0, Lcom/anagh/openliquid/activity/IconChangeActivity;->W:I

    .line 8
    .line 9
    iget-object v0, p0, Lcom/anagh/openliquid/activity/n;->k:Lcom/anagh/openliquid/activity/IconChangeActivity;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    :try_start_0
    iget-object v1, v0, Lcom/anagh/openliquid/activity/IconChangeActivity;->V:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    check-cast p3, Ljava/lang/Integer;

    .line 21
    .line 22
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result p3

    .line 26
    new-instance v1, Landroid/content/Intent;

    .line 27
    .line 28
    const-string v2, "com.anagh.openliquid.ACTION_RELOAD_ICON"

    .line 29
    .line 30
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string v2, "EXTRA_COMPONENT_NAME"

    .line 34
    .line 35
    invoke-virtual {v1, v2, p4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 36
    .line 37
    .line 38
    const-string v2, "EXTRA_ICON_ID"

    .line 39
    .line 40
    invoke-virtual {v1, v2, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 51
    .line 52
    .line 53
    iget-object v1, v0, Lcom/anagh/openliquid/activity/IconChangeActivity;->U:Lh4/a;

    .line 54
    .line 55
    new-instance v2, Lcom/anagh/openliquid/activity/o;

    .line 56
    .line 57
    invoke-direct {v2, v0, p3}, Lcom/anagh/openliquid/activity/o;-><init>(Lcom/anagh/openliquid/activity/IconChangeActivity;I)V

    .line 58
    .line 59
    .line 60
    new-instance v3, Lp4/a;

    .line 61
    .line 62
    invoke-direct {v3, v2}, Lp4/a;-><init>(Ljava/util/concurrent/Callable;)V

    .line 63
    .line 64
    .line 65
    sget-object v2, Lt4/f;->b:Lf4/e;

    .line 66
    .line 67
    invoke-virtual {v3, v2}, Landroid/support/v4/media/session/i;->P(Lf4/e;)Lp4/b;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-static {}, Lg4/b;->a()Lg4/e;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    new-instance v4, Lcom/anagh/openliquid/activity/p;

    .line 76
    .line 77
    invoke-direct {v4, v0, p5, p2}, Lcom/anagh/openliquid/activity/p;-><init>(Lcom/anagh/openliquid/activity/IconChangeActivity;II)V

    .line 78
    .line 79
    .line 80
    new-instance p5, Lcom/anagh/openliquid/activity/q;

    .line 81
    .line 82
    invoke-direct {p5, v0, p2}, Lcom/anagh/openliquid/activity/q;-><init>(Lcom/anagh/openliquid/activity/IconChangeActivity;I)V

    .line 83
    .line 84
    .line 85
    new-instance p2, Lm4/a;

    .line 86
    .line 87
    invoke-direct {p2, v4, p5, p1}, Lm4/a;-><init>(Lj4/b;Ljava/lang/Object;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 88
    .line 89
    .line 90
    :try_start_1
    new-instance p5, Lo4/b;

    .line 91
    .line 92
    invoke-direct {p5, p2, v3, p1}, Lo4/b;-><init>(Ljava/lang/Object;Lg4/e;I)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v2, p5}, Landroid/support/v4/media/session/i;->N(Lf4/f;)V
    :try_end_1
    .catch Ljava/lang/NullPointerException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 96
    .line 97
    .line 98
    :try_start_2
    invoke-virtual {v1, p2}, Lh4/a;->a(Lh4/b;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 99
    .line 100
    .line 101
    iget-object p1, v0, Lcom/anagh/openliquid/activity/IconChangeActivity;->T:Ljava/util/ArrayList;

    .line 102
    .line 103
    const p2, 0x7f08007a

    .line 104
    .line 105
    .line 106
    if-ne p3, p2, :cond_0

    .line 107
    .line 108
    :try_start_3
    invoke-virtual {p1, p4}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result p2

    .line 112
    if-nez p2, :cond_1

    .line 113
    .line 114
    invoke-virtual {p1, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    goto :goto_1

    .line 118
    :catchall_0
    move-exception p1

    .line 119
    goto :goto_0

    .line 120
    :cond_0
    invoke-virtual {p1, p4}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    goto :goto_1

    .line 124
    :catchall_1
    move-exception p1

    .line 125
    invoke-static {p1}, Lcom/bumptech/glide/d;->h0(Ljava/lang/Throwable;)V

    .line 126
    .line 127
    .line 128
    new-instance p2, Ljava/lang/NullPointerException;

    .line 129
    .line 130
    const-string p3, "subscribeActual failed"

    .line 131
    .line 132
    invoke-direct {p2, p3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 136
    .line 137
    .line 138
    throw p2

    .line 139
    :catch_0
    move-exception p1

    .line 140
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 141
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    :cond_1
    :goto_1
    iget-object p1, p0, Lcom/anagh/openliquid/activity/n;->n:Landroidx/appcompat/app/h;

    .line 145
    .line 146
    invoke-virtual {p1}, Landroidx/appcompat/app/h;->dismiss()V

    .line 147
    .line 148
    .line 149
    return-void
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
.end method
