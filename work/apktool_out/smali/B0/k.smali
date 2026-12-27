.class public final LB0/k;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# instance fields
.field public final synthetic k:I

.field public final l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LB0/k;->k:I

    iput-object p2, p0, LB0/k;->m:Ljava/lang/Object;

    iput-object p3, p0, LB0/k;->l:Ljava/lang/Object;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method

.method public constructor <init>(LO/Y;Landroid/view/View;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LB0/k;->k:I

    .line 4
    iput-object p1, p0, LB0/k;->l:Ljava/lang/Object;

    iput-object p2, p0, LB0/k;->m:Ljava/lang/Object;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method

.method public constructor <init>(Lcom/anagh/openliquid/internal/SearchDropTargetBar;Landroid/view/View;)V
    .locals 1

    const/4 v0, 0x4

    iput v0, p0, LB0/k;->k:I

    .line 2
    iput-object p1, p0, LB0/k;->m:Ljava/lang/Object;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 3
    iput-object p2, p0, LB0/k;->l:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public onAnimationCancel(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget v0, p0, LB0/k;->k:I

    .line 2
    .line 3
    sparse-switch v0, :sswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/animation/AnimatorListenerAdapter;->onAnimationCancel(Landroid/animation/Animator;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :sswitch_0
    iget-object p1, p0, LB0/k;->m:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p1, Lcom/anagh/weather/WeatherActivity;

    .line 13
    .line 14
    iget-object p1, p1, Lcom/anagh/weather/WeatherActivity;->X:Ljava/util/ArrayList;

    .line 15
    .line 16
    iget-object v0, p0, LB0/k;->l:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Landroid/animation/ValueAnimator;

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :sswitch_1
    iget-object p1, p0, LB0/k;->l:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p1, LO/Y;

    .line 27
    .line 28
    invoke-interface {p1}, LO/Y;->b()V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    nop

    .line 33
    :sswitch_data_0
    .sparse-switch
        0x2 -> :sswitch_1
        0x7 -> :sswitch_0
    .end sparse-switch
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget v0, p0, LB0/k;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LB0/k;->m:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lcom/anagh/weather/WeatherActivity;

    .line 9
    .line 10
    iget-object p1, p1, Lcom/anagh/weather/WeatherActivity;->X:Ljava/util/ArrayList;

    .line 11
    .line 12
    iget-object v0, p0, LB0/k;->l:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Landroid/animation/ValueAnimator;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_0
    iget-object p1, p0, LB0/k;->m:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p1, Lcom/anagh/openliquid/internal/Workspace;

    .line 23
    .line 24
    iget-object p1, p1, Lcom/anagh/openliquid/internal/Workspace;->J0:Lcom/anagh/openliquid/internal/D1;

    .line 25
    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/D1;->run()V

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-object p1, p0, LB0/k;->l:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p1, Ljava/lang/Runnable;

    .line 34
    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 38
    .line 39
    .line 40
    :cond_1
    return-void

    .line 41
    :pswitch_1
    iget-object p1, p0, LB0/k;->m:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p1, Lcom/anagh/openliquid/internal/V2;

    .line 44
    .line 45
    iget-object v0, p0, LB0/k;->l:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v0, Landroid/view/View;

    .line 48
    .line 49
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/V2;->h(Landroid/view/View;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :pswitch_2
    iget-object p1, p0, LB0/k;->m:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast p1, Lcom/anagh/openliquid/internal/SearchDropTargetBar;

    .line 56
    .line 57
    iget-boolean p1, p1, Lcom/anagh/openliquid/internal/SearchDropTargetBar;->p:Z

    .line 58
    .line 59
    iget-object v0, p0, LB0/k;->l:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v0, Landroid/view/View;

    .line 62
    .line 63
    invoke-static {v0, p1}, Lcom/anagh/openliquid/internal/b;->a(Landroid/view/View;Z)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :pswitch_3
    iget-object p1, p0, LB0/k;->m:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast p1, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 70
    .line 71
    const/4 v0, 0x0

    .line 72
    iput-boolean v0, p1, Lcom/anagh/openliquid/internal/FolderIcon;->b1:Z

    .line 73
    .line 74
    iget-object p1, p0, LB0/k;->l:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast p1, Lcom/anagh/openliquid/internal/B0;

    .line 77
    .line 78
    if-eqz p1, :cond_2

    .line 79
    .line 80
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/B0;->run()V

    .line 81
    .line 82
    .line 83
    :cond_2
    return-void

    .line 84
    :pswitch_4
    iget-object p1, p0, LB0/k;->l:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast p1, LO/Y;

    .line 87
    .line 88
    invoke-interface {p1}, LO/Y;->a()V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :pswitch_5
    invoke-super {p0, p1}, Landroid/animation/AnimatorListenerAdapter;->onAnimationEnd(Landroid/animation/Animator;)V

    .line 93
    .line 94
    .line 95
    iget-object p1, p0, LB0/k;->m:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast p1, LD3/d;

    .line 98
    .line 99
    iget p1, p1, LD3/d;->S0:I

    .line 100
    .line 101
    iget-object v0, p0, LB0/k;->l:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v0, Landroid/view/View;

    .line 104
    .line 105
    if-nez p1, :cond_3

    .line 106
    .line 107
    const/16 p1, 0x8

    .line 108
    .line 109
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 110
    .line 111
    .line 112
    const/4 p1, 0x0

    .line 113
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_3
    const/high16 p1, 0x3f800000    # 1.0f

    .line 118
    .line 119
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 120
    .line 121
    .line 122
    :goto_0
    return-void

    .line 123
    :pswitch_6
    iget-object v0, p0, LB0/k;->l:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast v0, Lr/e;

    .line 126
    .line 127
    invoke-virtual {v0, p1}, Lr/j;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    iget-object v0, p0, LB0/k;->m:Ljava/lang/Object;

    .line 131
    .line 132
    check-cast v0, LB0/o;

    .line 133
    .line 134
    iget-object v0, v0, LB0/o;->w:Ljava/util/ArrayList;

    .line 135
    .line 136
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    return-void

    .line 140
    nop

    .line 141
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget v0, p0, LB0/k;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :pswitch_0
    invoke-super {p0, p1}, Landroid/animation/AnimatorListenerAdapter;->onAnimationStart(Landroid/animation/Animator;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_1
    iget-object p1, p0, LB0/k;->l:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p1, Landroid/view/View;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_2
    iget-object p1, p0, LB0/k;->m:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p1, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    iput-boolean v0, p1, Lcom/anagh/openliquid/internal/FolderIcon;->b1:Z

    .line 25
    .line 26
    return-void

    .line 27
    :pswitch_3
    iget-object p1, p0, LB0/k;->l:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, LO/Y;

    .line 30
    .line 31
    invoke-interface {p1}, LO/Y;->c()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :pswitch_4
    iget-object v0, p0, LB0/k;->m:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v0, LB0/o;

    .line 38
    .line 39
    iget-object v0, v0, LB0/o;->w:Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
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
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
.end method
