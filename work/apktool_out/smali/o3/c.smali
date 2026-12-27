.class public final synthetic Lo3/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lo3/d;


# direct methods
.method public synthetic constructor <init>(Lo3/d;I)V
    .locals 0

    .line 1
    iput p2, p0, Lo3/c;->k:I

    iput-object p1, p0, Lo3/c;->l:Lo3/d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget p1, p0, Lo3/c;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lo3/c;->l:Lo3/d;

    .line 7
    .line 8
    iget-object v0, p1, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 9
    .line 10
    if-nez v0, :cond_3

    .line 11
    .line 12
    const v0, 0x7f0a03e2

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/view/ViewStub;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/view/ViewStub;->inflate()Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    instance-of v1, v0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 28
    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    check-cast v0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 32
    .line 33
    iput-object v0, p1, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const v0, 0x7f0a0264

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 44
    .line 45
    iput-object v0, p1, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 46
    .line 47
    :cond_1
    :goto_0
    iget-object v0, p1, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 48
    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    const/16 v1, 0x8

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p1, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 57
    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    iget v0, v0, Lcom/anagh/openliquid/internal/Launcher;->screenHeight:I

    .line 61
    .line 62
    if-lez v0, :cond_3

    .line 63
    .line 64
    iget-object v0, p1, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 65
    .line 66
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Landroidx/constraintlayout/widget/d;

    .line 71
    .line 72
    if-eqz v0, :cond_2

    .line 73
    .line 74
    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 75
    .line 76
    iget-object v2, p1, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 77
    .line 78
    iget v2, v2, Lcom/anagh/openliquid/internal/Launcher;->screenHeight:I

    .line 79
    .line 80
    if-eq v1, v2, :cond_2

    .line 81
    .line 82
    iput v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 83
    .line 84
    iget-object v1, p1, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 85
    .line 86
    invoke-virtual {v1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 87
    .line 88
    .line 89
    :cond_2
    iget-object v0, p1, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 90
    .line 91
    iget-object v1, p1, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 92
    .line 93
    iget-boolean v1, v1, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;->setDarkMode(Z)V

    .line 96
    .line 97
    .line 98
    :cond_3
    iget-object v0, p1, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 99
    .line 100
    if-eqz v0, :cond_4

    .line 101
    .line 102
    iget-boolean v1, p1, Lo3/d;->t:Z

    .line 103
    .line 104
    if-nez v1, :cond_4

    .line 105
    .line 106
    const/4 v1, 0x1

    .line 107
    iput-boolean v1, p1, Lo3/d;->t:Z

    .line 108
    .line 109
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;->setOnItemClickListener(Lo3/f;)V

    .line 110
    .line 111
    .line 112
    iget-object v0, p1, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 113
    .line 114
    new-instance v1, LB3/q;

    .line 115
    .line 116
    const/4 v2, 0x2

    .line 117
    invoke-direct {v1, p1, v2}, LB3/q;-><init>(Landroid/view/ViewGroup;I)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0, v1}, LA3/f;->a(LA3/d;)V

    .line 121
    .line 122
    .line 123
    :cond_4
    iget-object v0, p1, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 124
    .line 125
    if-nez v0, :cond_5

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_5
    iget-object v1, v0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;->W:Lp3/j;

    .line 129
    .line 130
    if-nez v1, :cond_6

    .line 131
    .line 132
    new-instance v1, Lp3/j;

    .line 133
    .line 134
    iget-object v2, v0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;->b0:Ljava/util/ArrayList;

    .line 135
    .line 136
    iget-boolean v3, v0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;->d0:Z

    .line 137
    .line 138
    invoke-direct {v1, v2, v3}, Lp3/j;-><init>(Ljava/util/ArrayList;Z)V

    .line 139
    .line 140
    .line 141
    iput-object v1, v0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;->W:Lp3/j;

    .line 142
    .line 143
    iput-object v0, v1, Lp3/j;->s:Lp3/i;

    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_6
    iget-boolean v2, v0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;->d0:Z

    .line 147
    .line 148
    iput-boolean v2, v1, Lp3/j;->o:Z

    .line 149
    .line 150
    :goto_1
    iget-object v1, v0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;->a0:Landroidx/recyclerview/widget/RecyclerView;

    .line 151
    .line 152
    if-eqz v1, :cond_7

    .line 153
    .line 154
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Lr0/D;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    if-nez v1, :cond_7

    .line 159
    .line 160
    iget-object v1, v0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;->a0:Landroidx/recyclerview/widget/RecyclerView;

    .line 161
    .line 162
    iget-object v2, v0, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;->W:Lp3/j;

    .line 163
    .line 164
    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Lr0/D;)V

    .line 165
    .line 166
    .line 167
    :cond_7
    new-instance v1, LB3/t;

    .line 168
    .line 169
    const/16 v2, 0x1d

    .line 170
    .line 171
    invoke-direct {v1, v2, p1, v0}, LB3/t;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v0, v1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 175
    .line 176
    .line 177
    :goto_2
    return-void

    .line 178
    :pswitch_0
    iget-object p1, p0, Lo3/c;->l:Lo3/d;

    .line 179
    .line 180
    invoke-virtual {p1}, Lo3/d;->A()V

    .line 181
    .line 182
    .line 183
    invoke-virtual {p1}, Lo3/d;->w()V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p1}, Lo3/d;->y()V

    .line 187
    .line 188
    .line 189
    return-void

    .line 190
    nop

    .line 191
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
