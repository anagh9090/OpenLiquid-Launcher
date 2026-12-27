.class public final synthetic LI3/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/activity/IconChangeActivity;Landroidx/appcompat/app/h;Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x5

    iput v0, p0, LI3/q;->k:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI3/q;->l:Ljava/lang/Object;

    iput-object p2, p0, LI3/q;->n:Ljava/lang/Object;

    iput-object p3, p0, LI3/q;->m:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, LI3/q;->k:I

    iput-object p1, p0, LI3/q;->l:Ljava/lang/Object;

    iput-object p2, p0, LI3/q;->m:Ljava/lang/Object;

    iput-object p3, p0, LI3/q;->n:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 7

    .line 1
    const/4 p1, 0x0

    .line 2
    iget-object v0, p0, LI3/q;->n:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v1, p0, LI3/q;->m:Ljava/lang/Object;

    .line 5
    .line 6
    iget-object v2, p0, LI3/q;->l:Ljava/lang/Object;

    .line 7
    .line 8
    iget v3, p0, LI3/q;->k:I

    .line 9
    .line 10
    packed-switch v3, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    sget p1, Lcom/anagh/openliquid/activity/ProtectAppsActivity;->e0:I

    .line 14
    .line 15
    check-cast v2, Landroidx/appcompat/widget/AppCompatEditText;

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v2, v1

    .line 21
    check-cast v2, Landroidx/appcompat/widget/AppCompatEditText;

    .line 22
    .line 23
    :goto_0
    invoke-static {v2}, Lcom/bumptech/glide/d;->y(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    check-cast v0, Landroidx/appcompat/app/h;

    .line 27
    .line 28
    invoke-virtual {v0}, Landroidx/appcompat/app/h;->dismiss()V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :pswitch_0
    sget p1, Lcom/anagh/openliquid/activity/IconChangeActivity;->W:I

    .line 33
    .line 34
    check-cast v2, Lcom/anagh/openliquid/activity/IconChangeActivity;

    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    check-cast v0, Landroidx/appcompat/app/h;

    .line 40
    .line 41
    invoke-virtual {v0}, Landroidx/appcompat/app/h;->dismiss()V

    .line 42
    .line 43
    .line 44
    check-cast v1, Ljava/lang/String;

    .line 45
    .line 46
    iput-object v1, v2, Lcom/anagh/openliquid/activity/IconChangeActivity;->S:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v2, v1}, Lcom/anagh/openliquid/activity/IconChangeActivity;->M(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :pswitch_1
    check-cast v2, [Ljava/lang/String;

    .line 53
    .line 54
    check-cast v1, Ljava/lang/String;

    .line 55
    .line 56
    aput-object v1, v2, p1

    .line 57
    .line 58
    check-cast v0, Lcom/anagh/openliquid/internal/leftpage/widgets/z;

    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/z;->run()V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :pswitch_2
    check-cast v2, [Ljava/lang/String;

    .line 65
    .line 66
    check-cast v1, Ljava/lang/String;

    .line 67
    .line 68
    aput-object v1, v2, p1

    .line 69
    .line 70
    check-cast v0, Lcom/anagh/openliquid/internal/leftpage/widgets/v;

    .line 71
    .line 72
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/v;->run()V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :pswitch_3
    move-object v3, v1

    .line 77
    new-instance v1, Landroid/app/DatePickerDialog;

    .line 78
    .line 79
    move-object v4, v3

    .line 80
    new-instance v3, Lcom/anagh/openliquid/internal/leftpage/widgets/u;

    .line 81
    .line 82
    check-cast v4, [I

    .line 83
    .line 84
    check-cast v0, LD3/n;

    .line 85
    .line 86
    invoke-direct {v3, v4, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/u;-><init>([ILD3/n;)V

    .line 87
    .line 88
    .line 89
    move-object v0, v4

    .line 90
    aget v4, v0, p1

    .line 91
    .line 92
    const/4 p1, 0x1

    .line 93
    aget v5, v0, p1

    .line 94
    .line 95
    const/4 p1, 0x2

    .line 96
    aget v6, v0, p1

    .line 97
    .line 98
    check-cast v2, Landroid/app/Activity;

    .line 99
    .line 100
    invoke-direct/range {v1 .. v6}, Landroid/app/DatePickerDialog;-><init>(Landroid/content/Context;Landroid/app/DatePickerDialog$OnDateSetListener;III)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1}, Landroid/app/Dialog;->show()V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :pswitch_4
    move-object v4, v1

    .line 108
    check-cast v2, [Ljava/lang/String;

    .line 109
    .line 110
    move-object v1, v4

    .line 111
    check-cast v1, Ljava/lang/String;

    .line 112
    .line 113
    aput-object v1, v2, p1

    .line 114
    .line 115
    check-cast v0, Lcom/anagh/openliquid/internal/leftpage/widgets/z;

    .line 116
    .line 117
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/z;->run()V

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :pswitch_5
    move-object v4, v1

    .line 122
    move-object v1, v4

    .line 123
    check-cast v1, Landroid/content/Context;

    .line 124
    .line 125
    check-cast v2, Landroidx/appcompat/widget/AppCompatEditText;

    .line 126
    .line 127
    invoke-static {v2}, Lcom/bumptech/glide/d;->y(Landroid/view/View;)V

    .line 128
    .line 129
    .line 130
    const v2, 0x7f1201b9

    .line 131
    .line 132
    .line 133
    :try_start_0
    invoke-static {v1, v2, p1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 138
    .line 139
    .line 140
    :catchall_0
    check-cast v0, Landroidx/appcompat/app/h;

    .line 141
    .line 142
    invoke-static {v0}, Lcom/bumptech/glide/d;->N(Landroid/app/Dialog;)V

    .line 143
    .line 144
    .line 145
    return-void

    .line 146
    nop

    .line 147
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
