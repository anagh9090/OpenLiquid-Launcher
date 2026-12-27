.class public final synthetic Ln3/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ln3/j;


# direct methods
.method public synthetic constructor <init>(Ln3/j;I)V
    .locals 0

    .line 1
    iput p2, p0, Ln3/f;->k:I

    iput-object p1, p0, Ln3/f;->l:Ln3/j;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget p1, p0, Ln3/f;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Ln3/f;->l:Ln3/j;

    .line 7
    .line 8
    iget-object v0, p1, Ln3/j;->d2:Ln3/i;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {v0}, Ln3/i;->onCloseEditMenu()V

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {p1}, Ln3/j;->q0()V

    .line 16
    .line 17
    .line 18
    iget-object p1, p1, Ln3/j;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 19
    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->cancelShakingAnimation()V

    .line 23
    .line 24
    .line 25
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    .line 26
    .line 27
    const-class v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 28
    .line 29
    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 30
    .line 31
    .line 32
    const-string v1, "extra_launch_source"

    .line 33
    .line 34
    const-string v2, "edit_menu"

    .line 35
    .line 36
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 40
    .line 41
    .line 42
    const v0, 0x7f01002d

    .line 43
    .line 44
    .line 45
    const v1, 0x7f01002e

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v0, v1}, Landroid/app/Activity;->overridePendingTransition(II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :catchall_0
    move-exception p1

    .line 53
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    :cond_1
    :goto_0
    return-void

    .line 57
    :pswitch_0
    iget-object p1, p0, Ln3/f;->l:Ln3/j;

    .line 58
    .line 59
    iget-object v0, p1, Ln3/j;->d2:Ln3/i;

    .line 60
    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    invoke-interface {v0}, Ln3/i;->onCloseEditMenu()V

    .line 64
    .line 65
    .line 66
    :cond_2
    invoke-virtual {p1}, Ln3/j;->q0()V

    .line 67
    .line 68
    .line 69
    iget-object p1, p1, Ln3/j;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 70
    .line 71
    if-eqz p1, :cond_3

    .line 72
    .line 73
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->cancelShakingAnimation()V

    .line 74
    .line 75
    .line 76
    :try_start_1
    new-instance v0, Landroid/content/Intent;

    .line 77
    .line 78
    const-class v1, Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 79
    .line 80
    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 84
    .line 85
    .line 86
    const v0, 0x7f01002d

    .line 87
    .line 88
    .line 89
    const v1, 0x7f01002e

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1, v0, v1}, Landroid/app/Activity;->overridePendingTransition(II)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :catchall_1
    move-exception p1

    .line 97
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    :cond_3
    :goto_1
    return-void

    .line 101
    :pswitch_1
    iget-object p1, p0, Ln3/f;->l:Ln3/j;

    .line 102
    .line 103
    iget-object v0, p1, Ln3/j;->d2:Ln3/i;

    .line 104
    .line 105
    if-eqz v0, :cond_4

    .line 106
    .line 107
    invoke-interface {v0}, Ln3/i;->onCloseEditMenu()V

    .line 108
    .line 109
    .line 110
    :cond_4
    invoke-virtual {p1}, Ln3/j;->q0()V

    .line 111
    .line 112
    .line 113
    iget-object p1, p1, Ln3/j;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 114
    .line 115
    if-eqz p1, :cond_5

    .line 116
    .line 117
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->cancelShakingAnimation()V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->openCustomizeColorAppStyle()V

    .line 121
    .line 122
    .line 123
    :cond_5
    return-void

    .line 124
    :pswitch_2
    iget-object p1, p0, Ln3/f;->l:Ln3/j;

    .line 125
    .line 126
    invoke-virtual {p1}, Ln3/j;->r0()V

    .line 127
    .line 128
    .line 129
    new-instance v0, Ln3/d;

    .line 130
    .line 131
    const/4 v1, 0x0

    .line 132
    invoke-direct {v0, p1, v1}, Ln3/d;-><init>(Ln3/j;I)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p1, v0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 136
    .line 137
    .line 138
    return-void

    .line 139
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
