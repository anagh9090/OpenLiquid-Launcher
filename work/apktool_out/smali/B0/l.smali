.class public final LB0/l;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LB0/l;->k:I

    iput-object p2, p0, LB0/l;->l:Ljava/lang/Object;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationCancel(Landroid/animation/Animator;)V
    .locals 2

    .line 1
    iget v0, p0, LB0/l;->k:I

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
    iget-object p1, p0, LB0/l;->l:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p1, Lt3/c;

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p1, Lt3/c;->k:Z

    .line 16
    .line 17
    return-void

    .line 18
    :sswitch_1
    const/4 p1, 0x0

    .line 19
    iget-object v0, p0, LB0/l;->l:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v0, Landroidx/appcompat/widget/ActionBarOverlayLayout;

    .line 22
    .line 23
    iput-object p1, v0, Landroidx/appcompat/widget/ActionBarOverlayLayout;->G:Landroid/view/ViewPropertyAnimator;

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    iput-boolean p1, v0, Landroidx/appcompat/widget/ActionBarOverlayLayout;->u:Z

    .line 27
    .line 28
    return-void

    .line 29
    :sswitch_2
    iget-object v0, p0, LB0/l;->l:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v0, Lcom/anagh/openliquid/internal/V2;

    .line 32
    .line 33
    iget-object v1, v0, Lcom/anagh/openliquid/internal/V2;->A:Landroid/animation/ValueAnimator;

    .line 34
    .line 35
    if-ne v1, p1, :cond_0

    .line 36
    .line 37
    const/4 p1, 0x0

    .line 38
    iput-object p1, v0, Lcom/anagh/openliquid/internal/V2;->A:Landroid/animation/ValueAnimator;

    .line 39
    .line 40
    :cond_0
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/V2;->d()V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :sswitch_3
    iget-object p1, p0, LB0/l;->l:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p1, Lcom/anagh/openliquid/internal/D2;

    .line 47
    .line 48
    iget-boolean v0, p1, Lcom/anagh/openliquid/internal/D2;->q:Z

    .line 49
    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    const/4 v0, 0x0

    .line 53
    iput-boolean v0, p1, Lcom/anagh/openliquid/internal/D2;->q:Z

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/D2;->k()V

    .line 56
    .line 57
    .line 58
    :cond_1
    return-void

    .line 59
    :sswitch_4
    iget-object v0, p0, LB0/l;->l:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v0, Lcom/anagh/openliquid/internal/Hotseat;

    .line 62
    .line 63
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Hotseat;->g1:Landroid/animation/ValueAnimator;

    .line 64
    .line 65
    if-ne v1, p1, :cond_2

    .line 66
    .line 67
    const/4 p1, 0x0

    .line 68
    iput-object p1, v0, Lcom/anagh/openliquid/internal/Hotseat;->g1:Landroid/animation/ValueAnimator;

    .line 69
    .line 70
    :cond_2
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Hotseat;->k0()V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :sswitch_5
    iget-object p1, p0, LB0/l;->l:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast p1, Lcom/anagh/openliquid/internal/H0;

    .line 77
    .line 78
    const/4 v0, 0x1

    .line 79
    iput-boolean v0, p1, Lcom/anagh/openliquid/internal/H0;->L:Z

    .line 80
    .line 81
    return-void

    .line 82
    :sswitch_6
    iget-object p1, p0, LB0/l;->l:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast p1, LD1/l;

    .line 85
    .line 86
    const/4 v0, 0x1

    .line 87
    invoke-virtual {p1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 88
    .line 89
    .line 90
    iget-object p1, p1, LD1/l;->k:Landroid/widget/ImageButton;

    .line 91
    .line 92
    invoke-virtual {p1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    nop

    .line 97
    :sswitch_data_0
    .sparse-switch
        0x1 -> :sswitch_6
        0x8 -> :sswitch_5
        0x9 -> :sswitch_4
        0xb -> :sswitch_3
        0xd -> :sswitch_2
        0xf -> :sswitch_1
        0x10 -> :sswitch_0
    .end sparse-switch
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

.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 10

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    sget-object v1, LL3/f;->n:LL3/f;

    .line 4
    .line 5
    const/16 v2, 0x1f

    .line 6
    .line 7
    const/16 v3, 0x8

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    iget-object v7, p0, LB0/l;->l:Ljava/lang/Object;

    .line 13
    .line 14
    iget v8, p0, LB0/l;->k:I

    .line 15
    .line 16
    packed-switch v8, :pswitch_data_0

    .line 17
    .line 18
    .line 19
    :pswitch_0
    invoke-super {p0, p1}, Landroid/animation/AnimatorListenerAdapter;->onAnimationEnd(Landroid/animation/Animator;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_1
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 24
    .line 25
    check-cast v7, Lw3/W;

    .line 26
    .line 27
    if-lt p1, v2, :cond_0

    .line 28
    .line 29
    invoke-virtual {v7}, Lw3/W;->b()V

    .line 30
    .line 31
    .line 32
    :cond_0
    iget-object p1, v7, Lw3/W;->m:Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 33
    .line 34
    if-eqz p1, :cond_7

    .line 35
    .line 36
    iget-object v0, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->k:LL3/f;

    .line 37
    .line 38
    if-ne v0, v1, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    iput-object v1, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->k:LL3/f;

    .line 42
    .line 43
    iget-object v0, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->M:Landroid/os/Handler;

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    iget-object v1, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->Q:LL3/c;

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 50
    .line 51
    .line 52
    iget-object v1, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->R:LL3/c;

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 55
    .line 56
    .line 57
    :cond_2
    invoke-virtual {p1}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->A()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->D()V

    .line 61
    .line 62
    .line 63
    iget-object v0, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->G:Landroidx/core/widget/NestedScrollView;

    .line 64
    .line 65
    if-eqz v0, :cond_3

    .line 66
    .line 67
    invoke-virtual {v0, v5, v5}, Landroidx/core/widget/NestedScrollView;->scrollTo(II)V

    .line 68
    .line 69
    .line 70
    :cond_3
    iget-object v0, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->q:Landroid/widget/EditText;

    .line 71
    .line 72
    iget-object v1, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->S:LB3/s;

    .line 73
    .line 74
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    .line 75
    .line 76
    .line 77
    iget-object v0, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->q:Landroid/widget/EditText;

    .line 78
    .line 79
    const-string v1, ""

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, v5}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->F(Z)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1, v4}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->G(Z)V

    .line 88
    .line 89
    .line 90
    iget-object v0, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->N:Landroid/view/inputmethod/InputMethodManager;

    .line 91
    .line 92
    if-eqz v0, :cond_4

    .line 93
    .line 94
    invoke-virtual {p1}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {v0, v1, v5}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 99
    .line 100
    .line 101
    :cond_4
    iget-object v0, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->E:Landroid/widget/LinearLayout;

    .line 102
    .line 103
    if-eqz v0, :cond_5

    .line 104
    .line 105
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 106
    .line 107
    .line 108
    :cond_5
    iget-object v0, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->t:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 109
    .line 110
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 111
    .line 112
    .line 113
    iget-object v0, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->u:Landroidx/recyclerview/widget/RecyclerView;

    .line 114
    .line 115
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 119
    .line 120
    .line 121
    iget-object v0, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->K:LM3/k;

    .line 122
    .line 123
    if-eqz v0, :cond_6

    .line 124
    .line 125
    iget-object v0, v0, LM3/k;->u:LM3/d;

    .line 126
    .line 127
    invoke-virtual {v0, v6}, Landroid/widget/Filter;->filter(Ljava/lang/CharSequence;)V

    .line 128
    .line 129
    .line 130
    :cond_6
    iget-object p1, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->L:LL3/e;

    .line 131
    .line 132
    if-eqz p1, :cond_7

    .line 133
    .line 134
    invoke-interface {p1, v5}, LL3/e;->onSearchViewClosed(I)V

    .line 135
    .line 136
    .line 137
    :cond_7
    :goto_0
    return-void

    .line 138
    :pswitch_2
    check-cast v7, Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior;

    .line 139
    .line 140
    iput-object v6, v7, Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior;->c:Landroid/view/ViewPropertyAnimator;

    .line 141
    .line 142
    return-void

    .line 143
    :pswitch_3
    check-cast v7, Lt3/c;

    .line 144
    .line 145
    iget-object v1, v7, Lt3/c;->g:Landroid/animation/ValueAnimator;

    .line 146
    .line 147
    if-ne v1, p1, :cond_8

    .line 148
    .line 149
    iput-object v6, v7, Lt3/c;->g:Landroid/animation/ValueAnimator;

    .line 150
    .line 151
    :cond_8
    iget-boolean p1, v7, Lt3/c;->k:Z

    .line 152
    .line 153
    if-eqz p1, :cond_9

    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_9
    iget-boolean p1, v7, Lt3/c;->l:Z

    .line 157
    .line 158
    iget-object v1, v7, Lt3/c;->F:Lt3/e;

    .line 159
    .line 160
    if-eqz p1, :cond_a

    .line 161
    .line 162
    sget p1, Lt3/e;->A1:I

    .line 163
    .line 164
    invoke-virtual {v1}, Lt3/e;->l0()V

    .line 165
    .line 166
    .line 167
    goto :goto_1

    .line 168
    :cond_a
    invoke-virtual {v7, v0}, Lt3/c;->c(F)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v7}, Lt3/c;->i()V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 175
    .line 176
    .line 177
    :goto_1
    return-void

    .line 178
    :pswitch_4
    check-cast v7, Landroidx/appcompat/widget/ActionBarOverlayLayout;

    .line 179
    .line 180
    iput-object v6, v7, Landroidx/appcompat/widget/ActionBarOverlayLayout;->G:Landroid/view/ViewPropertyAnimator;

    .line 181
    .line 182
    iput-boolean v5, v7, Landroidx/appcompat/widget/ActionBarOverlayLayout;->u:Z

    .line 183
    .line 184
    return-void

    .line 185
    :pswitch_5
    check-cast v7, Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 186
    .line 187
    iget-object p1, v7, Lcom/anagh/openliquid/activity/WallpaperActivity;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 188
    .line 189
    if-eqz p1, :cond_b

    .line 190
    .line 191
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 192
    .line 193
    .line 194
    :cond_b
    iget-object p1, v7, Lcom/anagh/openliquid/activity/WallpaperActivity;->h0:Lcom/anagh/openliquid/wallpaper/WallpaperCropView;

    .line 195
    .line 196
    if-eqz p1, :cond_c

    .line 197
    .line 198
    invoke-virtual {p1, v6}, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 199
    .line 200
    .line 201
    :cond_c
    invoke-virtual {v7}, Lcom/anagh/openliquid/activity/WallpaperActivity;->c0()V

    .line 202
    .line 203
    .line 204
    return-void

    .line 205
    :pswitch_6
    check-cast v7, Lcom/anagh/openliquid/internal/V2;

    .line 206
    .line 207
    iget-object v0, v7, Lcom/anagh/openliquid/internal/V2;->A:Landroid/animation/ValueAnimator;

    .line 208
    .line 209
    if-ne v0, p1, :cond_d

    .line 210
    .line 211
    iput-object v6, v7, Lcom/anagh/openliquid/internal/V2;->A:Landroid/animation/ValueAnimator;

    .line 212
    .line 213
    :cond_d
    invoke-virtual {v7}, Lcom/anagh/openliquid/internal/V2;->d()V

    .line 214
    .line 215
    .line 216
    return-void

    .line 217
    :pswitch_7
    check-cast v7, Lcom/anagh/openliquid/internal/O2;

    .line 218
    .line 219
    iget p1, v7, Lcom/anagh/openliquid/internal/O2;->q0:I

    .line 220
    .line 221
    sub-int/2addr p1, v4

    .line 222
    iput p1, v7, Lcom/anagh/openliquid/internal/O2;->q0:I

    .line 223
    .line 224
    iget-object v0, v7, Lcom/anagh/openliquid/internal/O2;->r0:Lcom/anagh/openliquid/internal/y1;

    .line 225
    .line 226
    if-eqz v0, :cond_e

    .line 227
    .line 228
    if-nez p1, :cond_e

    .line 229
    .line 230
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/y1;->run()V

    .line 231
    .line 232
    .line 233
    iput-object v6, v7, Lcom/anagh/openliquid/internal/O2;->r0:Lcom/anagh/openliquid/internal/y1;

    .line 234
    .line 235
    :cond_e
    return-void

    .line 236
    :pswitch_8
    check-cast v7, Lcom/anagh/openliquid/internal/D2;

    .line 237
    .line 238
    iget-boolean p1, v7, Lcom/anagh/openliquid/internal/D2;->q:Z

    .line 239
    .line 240
    if-eqz p1, :cond_f

    .line 241
    .line 242
    iput-boolean v5, v7, Lcom/anagh/openliquid/internal/D2;->q:Z

    .line 243
    .line 244
    invoke-virtual {v7}, Lcom/anagh/openliquid/internal/D2;->k()V

    .line 245
    .line 246
    .line 247
    :cond_f
    return-void

    .line 248
    :pswitch_9
    check-cast v7, Lcom/anagh/openliquid/internal/Hotseat;

    .line 249
    .line 250
    iget-object v0, v7, Lcom/anagh/openliquid/internal/Hotseat;->g1:Landroid/animation/ValueAnimator;

    .line 251
    .line 252
    if-ne v0, p1, :cond_10

    .line 253
    .line 254
    iput-object v6, v7, Lcom/anagh/openliquid/internal/Hotseat;->g1:Landroid/animation/ValueAnimator;

    .line 255
    .line 256
    :cond_10
    invoke-virtual {v7}, Lcom/anagh/openliquid/internal/Hotseat;->k0()V

    .line 257
    .line 258
    .line 259
    return-void

    .line 260
    :pswitch_a
    check-cast v7, Lcom/anagh/openliquid/internal/H0;

    .line 261
    .line 262
    iget-object v1, v7, Lcom/anagh/openliquid/internal/H0;->H:Landroid/animation/ValueAnimator;

    .line 263
    .line 264
    if-ne v1, p1, :cond_11

    .line 265
    .line 266
    iput-object v6, v7, Lcom/anagh/openliquid/internal/H0;->H:Landroid/animation/ValueAnimator;

    .line 267
    .line 268
    :cond_11
    iget-boolean p1, v7, Lcom/anagh/openliquid/internal/H0;->L:Z

    .line 269
    .line 270
    iget-object v1, v7, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 271
    .line 272
    if-eqz p1, :cond_12

    .line 273
    .line 274
    iget-boolean p1, v7, Lcom/anagh/openliquid/internal/H0;->M:Z

    .line 275
    .line 276
    if-nez p1, :cond_19

    .line 277
    .line 278
    invoke-virtual {v7}, Lcom/anagh/openliquid/internal/H0;->i()V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v7, v5}, Lcom/anagh/openliquid/internal/H0;->p(Z)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {v7}, Lcom/anagh/openliquid/internal/H0;->n()V

    .line 285
    .line 286
    .line 287
    iget-boolean p1, v7, Lcom/anagh/openliquid/internal/H0;->N:Z

    .line 288
    .line 289
    xor-int/2addr p1, v4

    .line 290
    invoke-virtual {v7, p1}, Lcom/anagh/openliquid/internal/H0;->m(Z)V

    .line 291
    .line 292
    .line 293
    iget-boolean p1, v7, Lcom/anagh/openliquid/internal/H0;->N:Z

    .line 294
    .line 295
    if-nez p1, :cond_19

    .line 296
    .line 297
    invoke-virtual {v7, v4}, Lcom/anagh/openliquid/internal/H0;->j(Z)V

    .line 298
    .line 299
    .line 300
    iget-object p1, v1, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 301
    .line 302
    if-eqz p1, :cond_19

    .line 303
    .line 304
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/FolderPagedView;->B0()V

    .line 305
    .line 306
    .line 307
    goto/16 :goto_3

    .line 308
    .line 309
    :cond_12
    invoke-virtual {v7}, Lcom/anagh/openliquid/internal/H0;->i()V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v7, v5}, Lcom/anagh/openliquid/internal/H0;->p(Z)V

    .line 313
    .line 314
    .line 315
    iget-boolean p1, v7, Lcom/anagh/openliquid/internal/H0;->N:Z

    .line 316
    .line 317
    const/4 v2, 0x0

    .line 318
    if-eqz p1, :cond_13

    .line 319
    .line 320
    invoke-virtual {v7, v2}, Lcom/anagh/openliquid/internal/H0;->a(F)V

    .line 321
    .line 322
    .line 323
    invoke-virtual {v1, v4}, Lcom/anagh/openliquid/internal/Folder;->K(Z)V

    .line 324
    .line 325
    .line 326
    goto/16 :goto_3

    .line 327
    .line 328
    :cond_13
    invoke-virtual {v7, v0}, Lcom/anagh/openliquid/internal/H0;->a(F)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {v7, v5}, Lcom/anagh/openliquid/internal/H0;->q(Z)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v7, v0, v4}, Lcom/anagh/openliquid/internal/H0;->s(FZ)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {v7}, Lcom/anagh/openliquid/internal/H0;->n()V

    .line 338
    .line 339
    .line 340
    invoke-virtual {v7, v5}, Lcom/anagh/openliquid/internal/H0;->m(Z)V

    .line 341
    .line 342
    .line 343
    iget-object p1, v1, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 344
    .line 345
    const/4 v3, 0x4

    .line 346
    if-eqz p1, :cond_14

    .line 347
    .line 348
    invoke-virtual {p1, v2}, Landroid/view/View;->setAlpha(F)V

    .line 349
    .line 350
    .line 351
    iget-object p1, v1, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 352
    .line 353
    invoke-virtual {p1, v3}, Lcom/anagh/openliquid/internal/FolderIcon;->setVisibility(I)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 357
    .line 358
    .line 359
    move-result-object p1

    .line 360
    instance-of v6, p1, Lcom/anagh/openliquid/internal/DragLayer;

    .line 361
    .line 362
    if-eqz v6, :cond_14

    .line 363
    .line 364
    check-cast p1, Lcom/anagh/openliquid/internal/DragLayer;

    .line 365
    .line 366
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/DragLayer;->invalidateExcludedIconOverlay()V

    .line 367
    .line 368
    .line 369
    :cond_14
    iget-object p1, v1, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 370
    .line 371
    if-eqz p1, :cond_15

    .line 372
    .line 373
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 374
    .line 375
    .line 376
    move-result p1

    .line 377
    if-eqz p1, :cond_15

    .line 378
    .line 379
    iget-object p1, v1, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 380
    .line 381
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 382
    .line 383
    .line 384
    :cond_15
    invoke-virtual {v7, v4}, Lcom/anagh/openliquid/internal/H0;->j(Z)V

    .line 385
    .line 386
    .line 387
    const/4 p1, 0x2

    .line 388
    iput p1, v1, Lcom/anagh/openliquid/internal/Folder;->M:I

    .line 389
    .line 390
    iget-object p1, v1, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 391
    .line 392
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/FolderPagedView;->B0()V

    .line 393
    .line 394
    .line 395
    iget-object p1, v1, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 396
    .line 397
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/FolderPagedView;->getCurrentCellLayout()Lcom/anagh/openliquid/internal/CellLayout;

    .line 398
    .line 399
    .line 400
    move-result-object p1

    .line 401
    iget-object p1, p1, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 402
    .line 403
    invoke-virtual {p1, v5, v5}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 404
    .line 405
    .line 406
    move-result-object p1

    .line 407
    if-eqz p1, :cond_16

    .line 408
    .line 409
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 410
    .line 411
    .line 412
    :cond_16
    iget-boolean p1, v7, Lcom/anagh/openliquid/internal/H0;->T:Z

    .line 413
    .line 414
    if-eqz p1, :cond_19

    .line 415
    .line 416
    iget-object p1, v1, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 417
    .line 418
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 419
    .line 420
    .line 421
    move-result-object p1

    .line 422
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->withLayer()Landroid/view/ViewPropertyAnimator;

    .line 423
    .line 424
    .line 425
    move-result-object p1

    .line 426
    const-wide/16 v5, 0x279

    .line 427
    .line 428
    invoke-virtual {p1, v5, v6}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 429
    .line 430
    .line 431
    move-result-object p1

    .line 432
    invoke-virtual {p1, v2}, Landroid/view/ViewPropertyAnimator;->translationX(F)Landroid/view/ViewPropertyAnimator;

    .line 433
    .line 434
    .line 435
    move-result-object p1

    .line 436
    sget-boolean v2, Lcom/anagh/openliquid/internal/f3;->k:Z

    .line 437
    .line 438
    iget-object v5, v1, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 439
    .line 440
    if-eqz v2, :cond_17

    .line 441
    .line 442
    const v2, 0x10c000d

    .line 443
    .line 444
    .line 445
    invoke-static {v5, v2}, Landroid/view/animation/AnimationUtils;->loadInterpolator(Landroid/content/Context;I)Landroid/view/animation/Interpolator;

    .line 446
    .line 447
    .line 448
    move-result-object v2

    .line 449
    goto :goto_2

    .line 450
    :cond_17
    new-instance v2, Lcom/anagh/openliquid/internal/G2;

    .line 451
    .line 452
    invoke-direct {v2}, Lcom/anagh/openliquid/internal/G2;-><init>()V

    .line 453
    .line 454
    .line 455
    :goto_2
    invoke-virtual {p1, v2}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    .line 456
    .line 457
    .line 458
    iget-object p1, v1, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 459
    .line 460
    iget-object p1, p1, Lcom/anagh/openliquid/internal/FolderPagedView;->L0:Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

    .line 461
    .line 462
    if-eqz p1, :cond_18

    .line 463
    .line 464
    iget-object v2, p1, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->P0:Lcom/anagh/openliquid/internal/DotsView;

    .line 465
    .line 466
    if-eqz v2, :cond_18

    .line 467
    .line 468
    invoke-virtual {v2}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 469
    .line 470
    .line 471
    move-result-object v2

    .line 472
    invoke-virtual {v2}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 473
    .line 474
    .line 475
    iget-object p1, p1, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->P0:Lcom/anagh/openliquid/internal/DotsView;

    .line 476
    .line 477
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 478
    .line 479
    .line 480
    move-result-object p1

    .line 481
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->withLayer()Landroid/view/ViewPropertyAnimator;

    .line 482
    .line 483
    .line 484
    move-result-object p1

    .line 485
    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    .line 486
    .line 487
    .line 488
    move-result-object p1

    .line 489
    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    .line 490
    .line 491
    .line 492
    move-result-object p1

    .line 493
    new-instance v0, Landroid/view/animation/OvershootInterpolator;

    .line 494
    .line 495
    const v2, 0x409ccccd    # 4.9f

    .line 496
    .line 497
    .line 498
    invoke-direct {v0, v2}, Landroid/view/animation/OvershootInterpolator;-><init>(F)V

    .line 499
    .line 500
    .line 501
    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    .line 502
    .line 503
    .line 504
    move-result-object p1

    .line 505
    const-wide/16 v8, 0x190

    .line 506
    .line 507
    invoke-virtual {p1, v8, v9}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 508
    .line 509
    .line 510
    move-result-object p1

    .line 511
    const-wide/16 v8, 0x12c

    .line 512
    .line 513
    invoke-virtual {p1, v8, v9}, Landroid/view/ViewPropertyAnimator;->setStartDelay(J)Landroid/view/ViewPropertyAnimator;

    .line 514
    .line 515
    .line 516
    move-result-object p1

    .line 517
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 518
    .line 519
    .line 520
    :cond_18
    iget-boolean p1, v7, Lcom/anagh/openliquid/internal/H0;->U:Z

    .line 521
    .line 522
    if-eqz p1, :cond_19

    .line 523
    .line 524
    iget-object p1, v1, Lcom/anagh/openliquid/internal/Folder;->s:Lcom/anagh/openliquid/internal/P0;

    .line 525
    .line 526
    invoke-virtual {p1, v3, v5, v4}, Lcom/anagh/openliquid/internal/P0;->h(ILandroid/content/Context;Z)V

    .line 527
    .line 528
    .line 529
    :cond_19
    :goto_3
    return-void

    .line 530
    :pswitch_b
    check-cast v7, Lcom/google/android/material/transformation/ExpandableTransformationBehavior;

    .line 531
    .line 532
    iput-object v6, v7, Lcom/google/android/material/transformation/ExpandableTransformationBehavior;->b:Landroid/animation/AnimatorSet;

    .line 533
    .line 534
    return-void

    .line 535
    :pswitch_c
    check-cast v7, LT2/p;

    .line 536
    .line 537
    iget-object p1, v7, LT2/q;->c:Lcom/google/android/material/internal/CheckableImageButton;

    .line 538
    .line 539
    iget-boolean v0, v7, LT2/p;->m:Z

    .line 540
    .line 541
    invoke-virtual {p1, v0}, Lcom/google/android/material/internal/CheckableImageButton;->setChecked(Z)V

    .line 542
    .line 543
    .line 544
    iget-object p1, v7, LT2/p;->s:Landroid/animation/ValueAnimator;

    .line 545
    .line 546
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 547
    .line 548
    .line 549
    return-void

    .line 550
    :pswitch_d
    check-cast v7, Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 551
    .line 552
    iget-object p1, v7, Lcom/anagh/openliquid/searchview/SearchViewLayout;->k:LL3/f;

    .line 553
    .line 554
    sget-object v0, LL3/f;->m:LL3/f;

    .line 555
    .line 556
    if-eq p1, v0, :cond_1a

    .line 557
    .line 558
    goto :goto_4

    .line 559
    :cond_1a
    iput-object v1, v7, Lcom/anagh/openliquid/searchview/SearchViewLayout;->k:LL3/f;

    .line 560
    .line 561
    invoke-virtual {v7}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->D()V

    .line 562
    .line 563
    .line 564
    iget-object p1, v7, Lcom/anagh/openliquid/searchview/SearchViewLayout;->G:Landroidx/core/widget/NestedScrollView;

    .line 565
    .line 566
    if-eqz p1, :cond_1b

    .line 567
    .line 568
    invoke-virtual {p1, v5, v5}, Landroidx/core/widget/NestedScrollView;->scrollTo(II)V

    .line 569
    .line 570
    .line 571
    :cond_1b
    invoke-virtual {v7, v3}, Landroid/view/View;->setVisibility(I)V

    .line 572
    .line 573
    .line 574
    iget-object p1, v7, Lcom/anagh/openliquid/searchview/SearchViewLayout;->K:LM3/k;

    .line 575
    .line 576
    if-eqz p1, :cond_1c

    .line 577
    .line 578
    iget-object p1, p1, LM3/k;->u:LM3/d;

    .line 579
    .line 580
    invoke-virtual {p1, v6}, Landroid/widget/Filter;->filter(Ljava/lang/CharSequence;)V

    .line 581
    .line 582
    .line 583
    :cond_1c
    iget-object p1, v7, Lcom/anagh/openliquid/searchview/SearchViewLayout;->N:Landroid/view/inputmethod/InputMethodManager;

    .line 584
    .line 585
    if-eqz p1, :cond_1d

    .line 586
    .line 587
    invoke-virtual {v7}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 588
    .line 589
    .line 590
    move-result-object v0

    .line 591
    invoke-virtual {p1, v0, v5}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 592
    .line 593
    .line 594
    :cond_1d
    iget-object p1, v7, Lcom/anagh/openliquid/searchview/SearchViewLayout;->q:Landroid/widget/EditText;

    .line 595
    .line 596
    invoke-virtual {p1}, Landroid/view/View;->clearFocus()V

    .line 597
    .line 598
    .line 599
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 600
    .line 601
    if-lt p1, v2, :cond_1e

    .line 602
    .line 603
    iget-object p1, v7, Lcom/anagh/openliquid/searchview/SearchViewLayout;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 604
    .line 605
    iget-object p1, p1, Lcom/anagh/openliquid/internal/Launcher;->pullDetector:Lw3/W;

    .line 606
    .line 607
    invoke-virtual {p1}, Lw3/W;->b()V

    .line 608
    .line 609
    .line 610
    :cond_1e
    :goto_4
    return-void

    .line 611
    :pswitch_e
    check-cast v7, Lg2/e;

    .line 612
    .line 613
    iget-object v0, v7, Lg2/e;->m:Ljava/lang/Object;

    .line 614
    .line 615
    check-cast v0, Landroid/animation/ValueAnimator;

    .line 616
    .line 617
    if-ne v0, p1, :cond_1f

    .line 618
    .line 619
    iput-object v6, v7, Lg2/e;->m:Ljava/lang/Object;

    .line 620
    .line 621
    :cond_1f
    return-void

    .line 622
    :pswitch_f
    check-cast v7, LH2/i;

    .line 623
    .line 624
    iput v5, v7, LH2/i;->r:I

    .line 625
    .line 626
    iput-object v6, v7, LH2/i;->l:Landroid/animation/Animator;

    .line 627
    .line 628
    return-void

    .line 629
    :pswitch_10
    check-cast v7, LD1/l;

    .line 630
    .line 631
    invoke-virtual {v7, v4}, Landroid/view/View;->setEnabled(Z)V

    .line 632
    .line 633
    .line 634
    iget-object p1, v7, LD1/l;->k:Landroid/widget/ImageButton;

    .line 635
    .line 636
    invoke-virtual {p1, v4}, Landroid/view/View;->setEnabled(Z)V

    .line 637
    .line 638
    .line 639
    return-void

    .line 640
    :pswitch_11
    check-cast v7, LB0/o;

    .line 641
    .line 642
    invoke-virtual {v7}, LB0/o;->q()V

    .line 643
    .line 644
    .line 645
    invoke-virtual {p1, p0}, Landroid/animation/Animator;->removeListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 646
    .line 647
    .line 648
    return-void

    .line 649
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_0
        :pswitch_a
        :pswitch_9
        :pswitch_0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
.end method

.method public onAnimationRepeat(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget v0, p0, LB0/l;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/animation/AnimatorListenerAdapter;->onAnimationRepeat(Landroid/animation/Animator;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    iget-object p1, p0, LB0/l;->l:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p1, Lcom/anagh/openliquid/internal/M;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput v0, p1, Lcom/anagh/openliquid/internal/M;->d:F

    .line 16
    .line 17
    iput v0, p1, Lcom/anagh/openliquid/internal/M;->e:F

    .line 18
    .line 19
    iget-object v0, p1, Lcom/anagh/openliquid/internal/M;->k:Lcom/anagh/openliquid/internal/CellLayout;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getChildrenScale()F

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iput v0, p1, Lcom/anagh/openliquid/internal/M;->g:F

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    iput-boolean v0, p1, Lcom/anagh/openliquid/internal/M;->i:Z

    .line 29
    .line 30
    return-void

    .line 31
    :pswitch_data_0
    .packed-switch 0x7
        :pswitch_0
    .end packed-switch
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 3

    .line 1
    iget v0, p0, LB0/l;->k:I

    .line 2
    .line 3
    sparse-switch v0, :sswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/animation/AnimatorListenerAdapter;->onAnimationStart(Landroid/animation/Animator;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :sswitch_0
    iget-object v0, p0, LB0/l;->l:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lcom/anagh/openliquid/internal/a2;

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    iput-boolean v1, v0, Lcom/anagh/openliquid/internal/a2;->D:Z

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    int-to-float v1, v1

    .line 28
    const/high16 v2, 0x40000000    # 2.0f

    .line 29
    .line 30
    div-float/2addr v1, v2

    .line 31
    invoke-virtual {v0, v1}, Landroid/view/View;->setPivotX(F)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    int-to-float v1, v1

    .line 39
    div-float/2addr v1, v2

    .line 40
    invoke-virtual {v0, v1}, Landroid/view/View;->setPivotY(F)V

    .line 41
    .line 42
    .line 43
    invoke-super {p0, p1}, Landroid/animation/AnimatorListenerAdapter;->onAnimationStart(Landroid/animation/Animator;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :sswitch_1
    iget-object v0, p0, LB0/l;->l:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v0, LH2/i;

    .line 50
    .line 51
    iget-object v1, v0, LH2/i;->s:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    .line 52
    .line 53
    const/4 v2, 0x0

    .line 54
    invoke-virtual {v1, v2, v2}, LI2/G;->a(IZ)V

    .line 55
    .line 56
    .line 57
    const/4 v1, 0x2

    .line 58
    iput v1, v0, LH2/i;->r:I

    .line 59
    .line 60
    iput-object p1, v0, LH2/i;->l:Landroid/animation/Animator;

    .line 61
    .line 62
    return-void

    .line 63
    :sswitch_2
    iget-object p1, p0, LB0/l;->l:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p1, LD1/l;

    .line 66
    .line 67
    const/4 v0, 0x0

    .line 68
    invoke-virtual {p1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p1, LD1/l;->k:Landroid/widget/ImageButton;

    .line 72
    .line 73
    invoke-virtual {p1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :sswitch_data_0
    .sparse-switch
        0x1 -> :sswitch_2
        0x2 -> :sswitch_1
        0xa -> :sswitch_0
    .end sparse-switch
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
