.class public final synthetic Lcom/anagh/openliquid/activity/D;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:Lcom/anagh/openliquid/activity/ProtectAppsActivity;

.field public final synthetic l:Z

.field public final synthetic m:Landroidx/appcompat/widget/AppCompatEditText;

.field public final synthetic n:Ljava/lang/String;

.field public final synthetic o:Landroidx/appcompat/widget/AppCompatEditText;

.field public final synthetic p:Landroidx/appcompat/widget/AppCompatEditText;

.field public final synthetic q:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public final synthetic r:Landroidx/appcompat/app/h;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/activity/ProtectAppsActivity;ZLandroidx/appcompat/widget/AppCompatEditText;Ljava/lang/String;Landroidx/appcompat/widget/AppCompatEditText;Landroidx/appcompat/widget/AppCompatEditText;Lcom/anagh/openliquid/internal/util/TextViewCustomFont;Landroidx/appcompat/app/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/activity/D;->k:Lcom/anagh/openliquid/activity/ProtectAppsActivity;

    iput-boolean p2, p0, Lcom/anagh/openliquid/activity/D;->l:Z

    iput-object p3, p0, Lcom/anagh/openliquid/activity/D;->m:Landroidx/appcompat/widget/AppCompatEditText;

    iput-object p4, p0, Lcom/anagh/openliquid/activity/D;->n:Ljava/lang/String;

    iput-object p5, p0, Lcom/anagh/openliquid/activity/D;->o:Landroidx/appcompat/widget/AppCompatEditText;

    iput-object p6, p0, Lcom/anagh/openliquid/activity/D;->p:Landroidx/appcompat/widget/AppCompatEditText;

    iput-object p7, p0, Lcom/anagh/openliquid/activity/D;->q:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    iput-object p8, p0, Lcom/anagh/openliquid/activity/D;->r:Landroidx/appcompat/app/h;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 6

    .line 1
    sget p1, Lcom/anagh/openliquid/activity/ProtectAppsActivity;->e0:I

    .line 2
    .line 3
    iget-object p1, p0, Lcom/anagh/openliquid/activity/D;->k:Lcom/anagh/openliquid/activity/ProtectAppsActivity;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-boolean v0, p0, Lcom/anagh/openliquid/activity/D;->l:Z

    .line 9
    .line 10
    const-string v1, ""

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, Lcom/anagh/openliquid/activity/D;->m:Landroidx/appcompat/widget/AppCompatEditText;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroidx/appcompat/widget/AppCompatEditText;->getText()Landroid/text/Editable;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Landroidx/appcompat/widget/AppCompatEditText;->getText()Landroid/text/Editable;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move-object v0, v1

    .line 33
    :goto_0
    iget-object v3, p0, Lcom/anagh/openliquid/activity/D;->n:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    const v0, 0x7f1201ab

    .line 42
    .line 43
    .line 44
    invoke-static {p1, v0, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/D;->o:Landroidx/appcompat/widget/AppCompatEditText;

    .line 53
    .line 54
    invoke-virtual {v0}, Landroidx/appcompat/widget/AppCompatEditText;->getText()Landroid/text/Editable;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    if-eqz v3, :cond_2

    .line 59
    .line 60
    invoke-virtual {v0}, Landroidx/appcompat/widget/AppCompatEditText;->getText()Landroid/text/Editable;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    goto :goto_1

    .line 69
    :cond_2
    move-object v3, v1

    .line 70
    :goto_1
    iget-object v4, p0, Lcom/anagh/openliquid/activity/D;->p:Landroidx/appcompat/widget/AppCompatEditText;

    .line 71
    .line 72
    invoke-virtual {v4}, Landroidx/appcompat/widget/AppCompatEditText;->getText()Landroid/text/Editable;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    if-eqz v5, :cond_3

    .line 77
    .line 78
    invoke-virtual {v4}, Landroidx/appcompat/widget/AppCompatEditText;->getText()Landroid/text/Editable;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    :cond_3
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-eqz v4, :cond_4

    .line 91
    .line 92
    const v0, 0x7f1201a5

    .line 93
    .line 94
    .line 95
    invoke-static {p1, v0, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :cond_4
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-nez v1, :cond_5

    .line 108
    .line 109
    const v0, 0x7f1201a6

    .line 110
    .line 111
    .line 112
    invoke-static {p1, v0, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :cond_5
    iget-object v1, p1, Lcom/anagh/openliquid/activity/ProtectAppsActivity;->N:Lw3/k0;

    .line 121
    .line 122
    const-string v4, "protected_apps_password"

    .line 123
    .line 124
    invoke-virtual {v1, v4, v3}, Lw3/k0;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    iget-object v1, p1, Lcom/anagh/openliquid/activity/ProtectAppsActivity;->N:Lw3/k0;

    .line 128
    .line 129
    const-string v3, "protected_apps_password_enabled"

    .line 130
    .line 131
    const/4 v5, 0x1

    .line 132
    invoke-virtual {v1, v3, v5}, Lw3/k0;->g(Ljava/lang/String;Z)V

    .line 133
    .line 134
    .line 135
    iget-object v1, p0, Lcom/anagh/openliquid/activity/D;->q:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 136
    .line 137
    if-nez v1, :cond_6

    .line 138
    .line 139
    goto :goto_3

    .line 140
    :cond_6
    iget-object v3, p1, Lcom/anagh/openliquid/activity/ProtectAppsActivity;->N:Lw3/k0;

    .line 141
    .line 142
    invoke-virtual {v3, v4}, Lw3/k0;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 147
    .line 148
    .line 149
    move-result v3

    .line 150
    if-nez v3, :cond_7

    .line 151
    .line 152
    const v3, 0x7f1201a0

    .line 153
    .line 154
    .line 155
    goto :goto_2

    .line 156
    :cond_7
    const v3, 0x7f1201a9

    .line 157
    .line 158
    .line 159
    :goto_2
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(I)V

    .line 160
    .line 161
    .line 162
    :goto_3
    const v1, 0x7f1201a7

    .line 163
    .line 164
    .line 165
    invoke-static {p1, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 170
    .line 171
    .line 172
    invoke-static {v0}, Lcom/bumptech/glide/d;->y(Landroid/view/View;)V

    .line 173
    .line 174
    .line 175
    iget-object p1, p0, Lcom/anagh/openliquid/activity/D;->r:Landroidx/appcompat/app/h;

    .line 176
    .line 177
    invoke-virtual {p1}, Landroidx/appcompat/app/h;->dismiss()V

    .line 178
    .line 179
    .line 180
    return-void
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
