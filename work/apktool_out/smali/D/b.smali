.class public final LD/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final l:I

.field public final m:Ljava/lang/Object;

.field public final n:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LD/b;->k:I

    iput-object p1, p0, LD/b;->n:Ljava/lang/Object;

    iput p2, p0, LD/b;->l:I

    iput-object p3, p0, LD/b;->m:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;II)V
    .locals 0

    .line 2
    iput p4, p0, LD/b;->k:I

    iput-object p1, p0, LD/b;->m:Ljava/lang/Object;

    iput-object p2, p0, LD/b;->n:Ljava/lang/Object;

    iput p3, p0, LD/b;->l:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;IIZ)V
    .locals 0

    .line 3
    iput p4, p0, LD/b;->k:I

    iput-object p1, p0, LD/b;->n:Ljava/lang/Object;

    iput-object p2, p0, LD/b;->m:Ljava/lang/Object;

    iput p3, p0, LD/b;->l:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget v0, p0, LD/b;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LD/b;->n:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 9
    .line 10
    iget-object v1, p0, LD/b;->m:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Landroid/view/View;

    .line 13
    .line 14
    iget v2, p0, LD/b;->l:I

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-virtual {v0, v2, v1, v3}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->D(ILandroid/view/View;Z)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    iget-object v0, p0, LD/b;->n:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lr0/s;

    .line 24
    .line 25
    iget-object v1, v0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 26
    .line 27
    if-eqz v1, :cond_4

    .line 28
    .line 29
    iget-boolean v1, v1, Landroidx/recyclerview/widget/RecyclerView;->C:Z

    .line 30
    .line 31
    if-eqz v1, :cond_4

    .line 32
    .line 33
    iget-object v1, p0, LD/b;->m:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v1, Lr0/p;

    .line 36
    .line 37
    iget-boolean v2, v1, Lr0/p;->u:Z

    .line 38
    .line 39
    if-nez v2, :cond_4

    .line 40
    .line 41
    iget-object v1, v1, Lr0/p;->o:Lr0/e0;

    .line 42
    .line 43
    invoke-virtual {v1}, Lr0/e0;->f()I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    const/4 v3, -0x1

    .line 48
    if-eq v2, v3, :cond_4

    .line 49
    .line 50
    iget-object v2, v0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 51
    .line 52
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->getItemAnimator()Lr0/I;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    if-eqz v2, :cond_0

    .line 57
    .line 58
    invoke-virtual {v2}, Lr0/I;->f()Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-nez v2, :cond_1

    .line 63
    .line 64
    :cond_0
    iget-object v2, v0, Lr0/s;->z:Ljava/util/ArrayList;

    .line 65
    .line 66
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    const/4 v4, 0x0

    .line 71
    :goto_0
    if-ge v4, v3, :cond_3

    .line 72
    .line 73
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    check-cast v5, Lr0/p;

    .line 78
    .line 79
    iget-boolean v5, v5, Lr0/p;->v:Z

    .line 80
    .line 81
    if-nez v5, :cond_2

    .line 82
    .line 83
    :cond_1
    iget-object v0, v0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 84
    .line 85
    invoke-virtual {v0, p0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_3
    iget-object v0, v0, Lr0/s;->w:Lr0/q;

    .line 93
    .line 94
    iget v2, p0, LD/b;->l:I

    .line 95
    .line 96
    invoke-virtual {v0, v1, v2}, Lr0/q;->p(Lr0/e0;I)V

    .line 97
    .line 98
    .line 99
    :cond_4
    :goto_1
    return-void

    .line 100
    :pswitch_1
    iget-object v0, p0, LD/b;->n:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v0, Lp/c;

    .line 103
    .line 104
    iget-object v0, v0, Lp/c;->l:Lcom/google/android/gms/internal/ads/D7;

    .line 105
    .line 106
    iget v1, p0, LD/b;->l:I

    .line 107
    .line 108
    iget-object v2, p0, LD/b;->m:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v2, Landroid/os/Bundle;

    .line 111
    .line 112
    invoke-virtual {v0, v1, v2}, Lcom/google/android/gms/internal/ads/D7;->d(ILandroid/os/Bundle;)V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :pswitch_2
    iget-object v0, p0, LD/b;->n:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v0, Landroid/graphics/Typeface;

    .line 119
    .line 120
    iget v1, p0, LD/b;->l:I

    .line 121
    .line 122
    iget-object v2, p0, LD/b;->m:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast v2, Landroid/widget/TextView;

    .line 125
    .line 126
    invoke-virtual {v2, v0, v1}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :pswitch_3
    iget-object v0, p0, LD/b;->n:Ljava/lang/Object;

    .line 131
    .line 132
    check-cast v0, Landroid/content/Intent;

    .line 133
    .line 134
    iget v1, p0, LD/b;->l:I

    .line 135
    .line 136
    iget-object v2, p0, LD/b;->m:Ljava/lang/Object;

    .line 137
    .line 138
    check-cast v2, Landroidx/work/impl/background/systemalarm/g;

    .line 139
    .line 140
    invoke-virtual {v2, v1, v0}, Landroidx/work/impl/background/systemalarm/g;->b(ILandroid/content/Intent;)V

    .line 141
    .line 142
    .line 143
    return-void

    .line 144
    :pswitch_4
    new-instance v0, Landroid/content/Intent;

    .line 145
    .line 146
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 147
    .line 148
    .line 149
    const-string v1, "androidx.activity.result.contract.action.INTENT_SENDER_REQUEST"

    .line 150
    .line 151
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    const-string v1, "androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION"

    .line 156
    .line 157
    iget-object v2, p0, LD/b;->m:Ljava/lang/Object;

    .line 158
    .line 159
    check-cast v2, Landroid/content/IntentSender$SendIntentException;

    .line 160
    .line 161
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    iget-object v1, p0, LD/b;->n:Ljava/lang/Object;

    .line 166
    .line 167
    check-cast v1, Landroidx/activity/d;

    .line 168
    .line 169
    iget v2, p0, LD/b;->l:I

    .line 170
    .line 171
    const/4 v3, 0x0

    .line 172
    invoke-virtual {v1, v2, v3, v0}, Landroidx/activity/result/f;->a(IILandroid/content/Intent;)Z

    .line 173
    .line 174
    .line 175
    return-void

    .line 176
    :pswitch_5
    iget-object v0, p0, LD/b;->m:Ljava/lang/Object;

    .line 177
    .line 178
    check-cast v0, Landroidx/media/j;

    .line 179
    .line 180
    iget-object v0, v0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 181
    .line 182
    iget-object v1, p0, LD/b;->n:Ljava/lang/Object;

    .line 183
    .line 184
    check-cast v1, Landroidx/activity/d;

    .line 185
    .line 186
    iget-object v2, v1, Landroidx/activity/result/f;->b:Ljava/util/HashMap;

    .line 187
    .line 188
    iget v3, p0, LD/b;->l:I

    .line 189
    .line 190
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    check-cast v2, Ljava/lang/String;

    .line 199
    .line 200
    if-nez v2, :cond_5

    .line 201
    .line 202
    goto :goto_2

    .line 203
    :cond_5
    iget-object v3, v1, Landroidx/activity/result/f;->f:Ljava/util/HashMap;

    .line 204
    .line 205
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v3

    .line 209
    check-cast v3, Landroidx/activity/result/d;

    .line 210
    .line 211
    if-eqz v3, :cond_6

    .line 212
    .line 213
    iget-object v3, v3, Landroidx/activity/result/d;->a:Landroidx/activity/result/b;

    .line 214
    .line 215
    iget-object v1, v1, Landroidx/activity/result/f;->e:Ljava/util/ArrayList;

    .line 216
    .line 217
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v1

    .line 221
    if-eqz v1, :cond_7

    .line 222
    .line 223
    invoke-interface {v3, v0}, Landroidx/activity/result/b;->m(Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    goto :goto_2

    .line 227
    :cond_6
    iget-object v3, v1, Landroidx/activity/result/f;->h:Landroid/os/Bundle;

    .line 228
    .line 229
    invoke-virtual {v3, v2}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    iget-object v1, v1, Landroidx/activity/result/f;->g:Ljava/util/HashMap;

    .line 233
    .line 234
    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    :cond_7
    :goto_2
    return-void

    .line 238
    :pswitch_6
    iget-object v0, p0, LD/b;->n:Ljava/lang/Object;

    .line 239
    .line 240
    check-cast v0, Landroidx/work/impl/foreground/SystemForegroundService;

    .line 241
    .line 242
    iget-object v0, v0, Landroidx/work/impl/foreground/SystemForegroundService;->o:Landroid/app/NotificationManager;

    .line 243
    .line 244
    iget v1, p0, LD/b;->l:I

    .line 245
    .line 246
    iget-object v2, p0, LD/b;->m:Ljava/lang/Object;

    .line 247
    .line 248
    check-cast v2, Landroid/app/Notification;

    .line 249
    .line 250
    invoke-virtual {v0, v1, v2}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    .line 251
    .line 252
    .line 253
    return-void

    .line 254
    :pswitch_7
    iget-object v0, p0, LD/b;->m:Ljava/lang/Object;

    .line 255
    .line 256
    check-cast v0, [Ljava/lang/String;

    .line 257
    .line 258
    array-length v1, v0

    .line 259
    new-array v1, v1, [I

    .line 260
    .line 261
    iget-object v2, p0, LD/b;->n:Ljava/lang/Object;

    .line 262
    .line 263
    check-cast v2, Landroid/app/Activity;

    .line 264
    .line 265
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 266
    .line 267
    .line 268
    move-result-object v3

    .line 269
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v4

    .line 273
    array-length v5, v0

    .line 274
    const/4 v6, 0x0

    .line 275
    :goto_3
    if-ge v6, v5, :cond_8

    .line 276
    .line 277
    aget-object v7, v0, v6

    .line 278
    .line 279
    invoke-virtual {v3, v7, v4}, Landroid/content/pm/PackageManager;->checkPermission(Ljava/lang/String;Ljava/lang/String;)I

    .line 280
    .line 281
    .line 282
    move-result v7

    .line 283
    aput v7, v1, v6

    .line 284
    .line 285
    add-int/lit8 v6, v6, 0x1

    .line 286
    .line 287
    goto :goto_3

    .line 288
    :cond_8
    check-cast v2, LD/d;

    .line 289
    .line 290
    iget v3, p0, LD/b;->l:I

    .line 291
    .line 292
    invoke-interface {v2, v3, v0, v1}, LD/d;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    .line 293
    .line 294
    .line 295
    return-void

    .line 296
    nop

    .line 297
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
.end method
