.class public Lcom/anagh/openliquid/searchview/SearchViewLayout;
.super Lcom/anagh/openliquid/internal/InsertAbleConstraintLayout;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;
.implements Ll3/e;


# static fields
.field public static final synthetic U:I


# instance fields
.field public final A:Landroidx/appcompat/widget/AppCompatImageView;

.field public final B:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public final C:Landroidx/recyclerview/widget/RecyclerView;

.field public final D:Landroid/view/ViewStub;

.field public E:Landroid/widget/LinearLayout;

.field public final F:Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;

.field public final G:Landroidx/core/widget/NestedScrollView;

.field public H:Z

.field public I:F

.field public J:Lm3/t;

.field public K:LM3/k;

.field public L:LL3/e;

.field public final M:Landroid/os/Handler;

.field public final N:Landroid/view/inputmethod/InputMethodManager;

.field public O:Ljava/util/concurrent/atomic/AtomicReference;

.field public final P:LA3/h;

.field public final Q:LL3/c;

.field public final R:LL3/c;

.field public final S:LB3/s;

.field public T:I

.field public k:LL3/f;

.field public final l:I

.field public final m:Landroid/content/Context;

.field public final n:Lcom/anagh/openliquid/internal/Launcher;

.field public final o:Lw3/k0;

.field public p:Ljava/lang/String;

.field public final q:Landroid/widget/EditText;

.field public final r:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final s:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

.field public final t:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public final u:Landroidx/recyclerview/widget/RecyclerView;

.field public v:LM3/c;

.field public w:LM3/h;

.field public x:LL3/b;

.field public final y:Ljava/util/ArrayList;

.field public final z:Landroidx/appcompat/widget/AppCompatImageView;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 9

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-direct {p0, p1, p2}, Lcom/anagh/openliquid/internal/InsertAbleConstraintLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    .line 5
    .line 6
    sget-object v2, LL3/f;->n:LL3/f;

    .line 7
    .line 8
    iput-object v2, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->k:LL3/f;

    .line 9
    .line 10
    new-instance v2, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v2, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->y:Ljava/util/ArrayList;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    iput-boolean v2, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->H:Z

    .line 19
    .line 20
    new-instance v3, LR0/f;

    .line 21
    .line 22
    const/16 v4, 0xb

    .line 23
    .line 24
    invoke-direct {v3, v4, p0}, LR0/f;-><init>(ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    new-instance v4, LA3/h;

    .line 28
    .line 29
    const/16 v5, 0xa

    .line 30
    .line 31
    invoke-direct {v4, v5, p0}, LA3/h;-><init>(ILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iput-object v4, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->P:LA3/h;

    .line 35
    .line 36
    new-instance v4, LL3/c;

    .line 37
    .line 38
    invoke-direct {v4, p0, v1}, LL3/c;-><init>(Lcom/anagh/openliquid/searchview/SearchViewLayout;I)V

    .line 39
    .line 40
    .line 41
    iput-object v4, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->Q:LL3/c;

    .line 42
    .line 43
    new-instance v4, LL3/c;

    .line 44
    .line 45
    invoke-direct {v4, p0, v0}, LL3/c;-><init>(Lcom/anagh/openliquid/searchview/SearchViewLayout;I)V

    .line 46
    .line 47
    .line 48
    iput-object v4, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->R:LL3/c;

    .line 49
    .line 50
    new-instance v4, LB3/s;

    .line 51
    .line 52
    invoke-direct {v4, v1, p0}, LB3/s;-><init>(ILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iput-object v4, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->S:LB3/s;

    .line 56
    .line 57
    sget v4, Lw3/M;->x:I

    .line 58
    .line 59
    iput v4, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->T:I

    .line 60
    .line 61
    iput-object p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->m:Landroid/content/Context;

    .line 62
    .line 63
    instance-of v4, p1, Lcom/anagh/openliquid/internal/Launcher;

    .line 64
    .line 65
    if-eqz v4, :cond_0

    .line 66
    .line 67
    move-object v4, p1

    .line 68
    check-cast v4, Lcom/anagh/openliquid/internal/Launcher;

    .line 69
    .line 70
    iput-object v4, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 71
    .line 72
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/Launcher;->getTinyDB()Lw3/k0;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    iput-object v4, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->o:Lw3/k0;

    .line 77
    .line 78
    invoke-virtual {v4, p0}, Lw3/k0;->k(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    .line 79
    .line 80
    .line 81
    const-string v4, "input_method"

    .line 82
    .line 83
    invoke-virtual {p1, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    check-cast v4, Landroid/view/inputmethod/InputMethodManager;

    .line 88
    .line 89
    iput-object v4, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->N:Landroid/view/inputmethod/InputMethodManager;

    .line 90
    .line 91
    :cond_0
    new-instance v4, Landroid/os/Handler;

    .line 92
    .line 93
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    invoke-direct {v4, v5}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 98
    .line 99
    .line 100
    iput-object v4, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->M:Landroid/os/Handler;

    .line 101
    .line 102
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 103
    .line 104
    const/16 v5, 0x1a

    .line 105
    .line 106
    if-lt v4, v5, :cond_1

    .line 107
    .line 108
    invoke-static {p0}, LD/l;->w(Lcom/anagh/openliquid/searchview/SearchViewLayout;)V

    .line 109
    .line 110
    .line 111
    :cond_1
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    const v6, 0x7f0d0106

    .line 116
    .line 117
    .line 118
    invoke-virtual {v5, v6, p0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 119
    .line 120
    .line 121
    const v5, 0x7f0a01ca

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    check-cast v5, Landroid/widget/EditText;

    .line 129
    .line 130
    iput-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->q:Landroid/widget/EditText;

    .line 131
    .line 132
    const v5, 0x7f0a0063

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 136
    .line 137
    .line 138
    move-result-object v5

    .line 139
    check-cast v5, Landroidx/appcompat/widget/AppCompatImageView;

    .line 140
    .line 141
    iput-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->z:Landroidx/appcompat/widget/AppCompatImageView;

    .line 142
    .line 143
    const v5, 0x7f0a004b

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    check-cast v5, Landroidx/appcompat/widget/AppCompatImageView;

    .line 151
    .line 152
    iput-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->A:Landroidx/appcompat/widget/AppCompatImageView;

    .line 153
    .line 154
    const v5, 0x7f0a038c

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 158
    .line 159
    .line 160
    move-result-object v5

    .line 161
    check-cast v5, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 162
    .line 163
    iput-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->r:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 164
    .line 165
    const v5, 0x7f0a038e

    .line 166
    .line 167
    .line 168
    invoke-virtual {p0, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    check-cast v5, Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 173
    .line 174
    iput-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->s:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 175
    .line 176
    const v5, 0x7f0a0313

    .line 177
    .line 178
    .line 179
    invoke-virtual {p0, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 180
    .line 181
    .line 182
    move-result-object v5

    .line 183
    check-cast v5, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;

    .line 184
    .line 185
    iput-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->F:Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;

    .line 186
    .line 187
    const v5, 0x7f0a0388

    .line 188
    .line 189
    .line 190
    invoke-virtual {p0, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 191
    .line 192
    .line 193
    move-result-object v5

    .line 194
    check-cast v5, Landroidx/core/widget/NestedScrollView;

    .line 195
    .line 196
    iput-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->G:Landroidx/core/widget/NestedScrollView;

    .line 197
    .line 198
    const v5, 0x7f0a03ec

    .line 199
    .line 200
    .line 201
    invoke-virtual {p0, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 202
    .line 203
    .line 204
    move-result-object v5

    .line 205
    check-cast v5, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 206
    .line 207
    iput-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->B:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 208
    .line 209
    const v5, 0x7f0a03eb

    .line 210
    .line 211
    .line 212
    invoke-virtual {p0, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 213
    .line 214
    .line 215
    move-result-object v5

    .line 216
    check-cast v5, Landroidx/recyclerview/widget/RecyclerView;

    .line 217
    .line 218
    iput-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->C:Landroidx/recyclerview/widget/RecyclerView;

    .line 219
    .line 220
    const v5, 0x7f0a0126

    .line 221
    .line 222
    .line 223
    invoke-virtual {p0, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    check-cast v5, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 228
    .line 229
    iput-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->t:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 230
    .line 231
    const v5, 0x7f0a0125

    .line 232
    .line 233
    .line 234
    invoke-virtual {p0, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 235
    .line 236
    .line 237
    move-result-object v5

    .line 238
    check-cast v5, Landroidx/recyclerview/widget/RecyclerView;

    .line 239
    .line 240
    iput-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->u:Landroidx/recyclerview/widget/RecyclerView;

    .line 241
    .line 242
    const v5, 0x7f0a0309

    .line 243
    .line 244
    .line 245
    invoke-virtual {p0, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 246
    .line 247
    .line 248
    move-result-object v5

    .line 249
    check-cast v5, Landroid/view/ViewStub;

    .line 250
    .line 251
    iput-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->D:Landroid/view/ViewStub;

    .line 252
    .line 253
    iget-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 254
    .line 255
    if-eqz v5, :cond_2

    .line 256
    .line 257
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 258
    .line 259
    .line 260
    move-result-object v6

    .line 261
    if-eqz v6, :cond_2

    .line 262
    .line 263
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 264
    .line 265
    .line 266
    move-result-object v5

    .line 267
    invoke-virtual {v5}, Ll3/f;->j()F

    .line 268
    .line 269
    .line 270
    move-result v5

    .line 271
    goto :goto_0

    .line 272
    :cond_2
    const/4 v5, 0x0

    .line 273
    :goto_0
    iput v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->I:F

    .line 274
    .line 275
    iget-object v6, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->J:Lm3/t;

    .line 276
    .line 277
    if-eqz v6, :cond_3

    .line 278
    .line 279
    invoke-virtual {v6, v5}, Lm3/t;->e(F)V

    .line 280
    .line 281
    .line 282
    :cond_3
    iget-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->C:Landroidx/recyclerview/widget/RecyclerView;

    .line 283
    .line 284
    const/4 v6, 0x0

    .line 285
    invoke-virtual {v5, v6}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Lr0/I;)V

    .line 286
    .line 287
    .line 288
    iget-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->u:Landroidx/recyclerview/widget/RecyclerView;

    .line 289
    .line 290
    invoke-virtual {v5, v6}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Lr0/I;)V

    .line 291
    .line 292
    .line 293
    new-instance v5, LE2/a;

    .line 294
    .line 295
    invoke-direct {v5, p1}, LE2/a;-><init>(Landroid/content/Context;)V

    .line 296
    .line 297
    .line 298
    iput-boolean v2, v5, LE2/a;->q:Z

    .line 299
    .line 300
    iput v1, v5, LE2/a;->l:I

    .line 301
    .line 302
    const v6, 0x7f06033c

    .line 303
    .line 304
    .line 305
    invoke-static {p1, v6}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 306
    .line 307
    .line 308
    move-result v6

    .line 309
    iput v6, v5, LE2/a;->m:I

    .line 310
    .line 311
    iget-object v7, v5, LE2/a;->k:Landroid/graphics/drawable/Drawable;

    .line 312
    .line 313
    invoke-static {v7}, Landroid/support/v4/media/session/i;->R(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 314
    .line 315
    .line 316
    move-result-object v7

    .line 317
    iput-object v7, v5, LE2/a;->k:Landroid/graphics/drawable/Drawable;

    .line 318
    .line 319
    invoke-virtual {v7, v6}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 320
    .line 321
    .line 322
    const/16 v6, 0x46

    .line 323
    .line 324
    invoke-static {v6}, Lcom/bumptech/glide/e;->E(I)I

    .line 325
    .line 326
    .line 327
    move-result v6

    .line 328
    iput v6, v5, LE2/a;->o:I

    .line 329
    .line 330
    iget-object v6, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->u:Landroidx/recyclerview/widget/RecyclerView;

    .line 331
    .line 332
    invoke-virtual {v6, v5}, Landroidx/recyclerview/widget/RecyclerView;->l(Lr0/J;)V

    .line 333
    .line 334
    .line 335
    iget-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 336
    .line 337
    if-eqz v5, :cond_8

    .line 338
    .line 339
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 340
    .line 341
    .line 342
    move-result-object v5

    .line 343
    iget v5, v5, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 344
    .line 345
    iput v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->l:I

    .line 346
    .line 347
    iget-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->r:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 348
    .line 349
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 350
    .line 351
    .line 352
    move-result-object v5

    .line 353
    check-cast v5, Lcom/anagh/openliquid/internal/Y0;

    .line 354
    .line 355
    iget v6, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->l:I

    .line 356
    .line 357
    invoke-virtual {v5, v6, v6, v6, v2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 358
    .line 359
    .line 360
    iget-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->t:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 361
    .line 362
    iget v6, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->l:I

    .line 363
    .line 364
    div-int/lit8 v7, v6, 0x2

    .line 365
    .line 366
    invoke-virtual {v5, v6, v6, v6, v7}, Landroid/view/View;->setPadding(IIII)V

    .line 367
    .line 368
    .line 369
    iget-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->B:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 370
    .line 371
    iget v6, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->l:I

    .line 372
    .line 373
    div-int/lit8 v7, v6, 0x2

    .line 374
    .line 375
    invoke-virtual {v5, v6, v2, v6, v7}, Landroid/view/View;->setPadding(IIII)V

    .line 376
    .line 377
    .line 378
    iget-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->C:Landroidx/recyclerview/widget/RecyclerView;

    .line 379
    .line 380
    iget v6, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->l:I

    .line 381
    .line 382
    div-int/2addr v6, v0

    .line 383
    invoke-virtual {v5, v2, v6, v2, v6}, Landroid/view/View;->setPadding(IIII)V

    .line 384
    .line 385
    .line 386
    iget-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->C:Landroidx/recyclerview/widget/RecyclerView;

    .line 387
    .line 388
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 389
    .line 390
    .line 391
    move-result-object v5

    .line 392
    check-cast v5, Landroid/widget/LinearLayout$LayoutParams;

    .line 393
    .line 394
    iget v6, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->l:I

    .line 395
    .line 396
    invoke-virtual {v5, v6, v2, v6, v2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 397
    .line 398
    .line 399
    iget-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->G:Landroidx/core/widget/NestedScrollView;

    .line 400
    .line 401
    if-eqz v5, :cond_4

    .line 402
    .line 403
    iget v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->l:I

    .line 404
    .line 405
    mul-int/lit8 v5, v5, 0x2

    .line 406
    .line 407
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 408
    .line 409
    .line 410
    move-result-object v0

    .line 411
    const v6, 0x7f0702fe

    .line 412
    .line 413
    .line 414
    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 415
    .line 416
    .line 417
    move-result v0

    .line 418
    add-int/2addr v0, v5

    .line 419
    iget-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->G:Landroidx/core/widget/NestedScrollView;

    .line 420
    .line 421
    invoke-virtual {v5}, Landroid/view/View;->getPaddingLeft()I

    .line 422
    .line 423
    .line 424
    move-result v6

    .line 425
    iget-object v7, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->G:Landroidx/core/widget/NestedScrollView;

    .line 426
    .line 427
    invoke-virtual {v7}, Landroid/view/View;->getPaddingRight()I

    .line 428
    .line 429
    .line 430
    move-result v7

    .line 431
    iget-object v8, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->G:Landroidx/core/widget/NestedScrollView;

    .line 432
    .line 433
    invoke-virtual {v8}, Landroid/view/View;->getPaddingBottom()I

    .line 434
    .line 435
    .line 436
    move-result v8

    .line 437
    invoke-virtual {v5, v6, v0, v7, v8}, Landroid/view/View;->setPadding(IIII)V

    .line 438
    .line 439
    .line 440
    :cond_4
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 441
    .line 442
    if-eqz v0, :cond_7

    .line 443
    .line 444
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 445
    .line 446
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 447
    .line 448
    .line 449
    move-result-object v0

    .line 450
    if-eqz v0, :cond_5

    .line 451
    .line 452
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 453
    .line 454
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 455
    .line 456
    .line 457
    move-result-object v0

    .line 458
    invoke-virtual {v0, p0}, Ll3/f;->b(Ll3/e;)V

    .line 459
    .line 460
    .line 461
    :cond_5
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 462
    .line 463
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 464
    .line 465
    .line 466
    move-result-object v0

    .line 467
    if-eqz v0, :cond_6

    .line 468
    .line 469
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->s:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 470
    .line 471
    iget-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 472
    .line 473
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 474
    .line 475
    .line 476
    move-result-object v5

    .line 477
    invoke-virtual {v0, v5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 478
    .line 479
    .line 480
    :cond_6
    const/16 v0, 0x21

    .line 481
    .line 482
    if-lt v4, v0, :cond_7

    .line 483
    .line 484
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->F:Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;

    .line 485
    .line 486
    if-eqz v0, :cond_7

    .line 487
    .line 488
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->s:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 489
    .line 490
    invoke-virtual {v0, v3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setLiveBackdropSource(Lm3/q;)V

    .line 491
    .line 492
    .line 493
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->F:Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;

    .line 494
    .line 495
    new-instance v3, LL3/a;

    .line 496
    .line 497
    invoke-direct {v3, p0}, LL3/a;-><init>(Lcom/anagh/openliquid/searchview/SearchViewLayout;)V

    .line 498
    .line 499
    .line 500
    invoke-virtual {v0, v3}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->setOnSourceInvalidatedListener(Lx3/g;)V

    .line 501
    .line 502
    .line 503
    :cond_7
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 504
    .line 505
    iget-boolean v0, v0, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 506
    .line 507
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->setDarkMode(Z)V

    .line 508
    .line 509
    .line 510
    :cond_8
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->G:Landroidx/core/widget/NestedScrollView;

    .line 511
    .line 512
    if-eqz v0, :cond_9

    .line 513
    .line 514
    new-instance v3, LL3/a;

    .line 515
    .line 516
    invoke-direct {v3, p0}, LL3/a;-><init>(Lcom/anagh/openliquid/searchview/SearchViewLayout;)V

    .line 517
    .line 518
    .line 519
    invoke-virtual {v0, v3}, Landroidx/core/widget/NestedScrollView;->setOnScrollChangeListener(LR/h;)V

    .line 520
    .line 521
    .line 522
    :cond_9
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->F:Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;

    .line 523
    .line 524
    if-eqz v0, :cond_a

    .line 525
    .line 526
    new-instance v3, LL3/d;

    .line 527
    .line 528
    invoke-direct {v3, p0}, LL3/d;-><init>(Lcom/anagh/openliquid/searchview/SearchViewLayout;)V

    .line 529
    .line 530
    .line 531
    invoke-virtual {v0, v3}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->setOnScrollChangedListener(Lx3/f;)V

    .line 532
    .line 533
    .line 534
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->F:Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;

    .line 535
    .line 536
    new-instance v3, LL3/a;

    .line 537
    .line 538
    invoke-direct {v3, p0}, LL3/a;-><init>(Lcom/anagh/openliquid/searchview/SearchViewLayout;)V

    .line 539
    .line 540
    .line 541
    invoke-virtual {v0, v3}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->setOnOverScrollFinishListener(Lx3/a;)V

    .line 542
    .line 543
    .line 544
    :cond_a
    const v0, 0x7f0a0360

    .line 545
    .line 546
    .line 547
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 548
    .line 549
    .line 550
    move-result-object v0

    .line 551
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 552
    .line 553
    .line 554
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->z:Landroidx/appcompat/widget/AppCompatImageView;

    .line 555
    .line 556
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 557
    .line 558
    .line 559
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->A:Landroidx/appcompat/widget/AppCompatImageView;

    .line 560
    .line 561
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 562
    .line 563
    .line 564
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->G(Z)V

    .line 565
    .line 566
    .line 567
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->q:Landroid/widget/EditText;

    .line 568
    .line 569
    new-instance v3, LI3/h;

    .line 570
    .line 571
    invoke-direct {v3, p0, v1}, LI3/h;-><init>(Landroid/view/KeyEvent$Callback;I)V

    .line 572
    .line 573
    .line 574
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 575
    .line 576
    .line 577
    invoke-static {p1}, Lw3/j0;->x(Landroid/content/Context;)Z

    .line 578
    .line 579
    .line 580
    move-result v0

    .line 581
    if-eqz v0, :cond_e

    .line 582
    .line 583
    new-instance v0, LM3/c;

    .line 584
    .line 585
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 586
    .line 587
    .line 588
    move-result-object p1

    .line 589
    invoke-direct {v0, p1}, LM3/c;-><init>(Landroid/content/Context;)V

    .line 590
    .line 591
    .line 592
    iput-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->v:LM3/c;

    .line 593
    .line 594
    new-instance p1, LL3/a;

    .line 595
    .line 596
    invoke-direct {p1, p0}, LL3/a;-><init>(Lcom/anagh/openliquid/searchview/SearchViewLayout;)V

    .line 597
    .line 598
    .line 599
    iget-boolean v3, v0, LM3/c;->g:Z

    .line 600
    .line 601
    if-eqz v3, :cond_b

    .line 602
    .line 603
    goto :goto_2

    .line 604
    :cond_b
    iput-object p1, v0, LM3/c;->e:LL3/a;

    .line 605
    .line 606
    iget-object p1, v0, LM3/c;->a:Landroid/content/ContentResolver;

    .line 607
    .line 608
    iget-boolean v4, v0, LM3/c;->f:Z

    .line 609
    .line 610
    if-nez v4, :cond_d

    .line 611
    .line 612
    if-eqz v3, :cond_c

    .line 613
    .line 614
    goto :goto_1

    .line 615
    :cond_c
    :try_start_0
    sget-object v3, Landroid/provider/ContactsContract$Contacts;->CONTENT_URI:Landroid/net/Uri;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 616
    .line 617
    iget-object v4, v0, LM3/c;->d:LM3/a;

    .line 618
    .line 619
    :try_start_1
    invoke-virtual {p1, v3, v1, v4}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 620
    .line 621
    .line 622
    sget-object v3, Landroid/provider/ContactsContract$CommonDataKinds$Phone;->CONTENT_URI:Landroid/net/Uri;

    .line 623
    .line 624
    invoke-virtual {p1, v3, v1, v4}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 625
    .line 626
    .line 627
    sget-object v3, Landroid/provider/ContactsContract$Data;->CONTENT_URI:Landroid/net/Uri;

    .line 628
    .line 629
    invoke-virtual {p1, v3, v1, v4}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 630
    .line 631
    .line 632
    sget-object v3, Landroid/provider/ContactsContract$RawContacts;->CONTENT_URI:Landroid/net/Uri;

    .line 633
    .line 634
    invoke-virtual {p1, v3, v1, v4}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 635
    .line 636
    .line 637
    iput-boolean v1, v0, LM3/c;->f:Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 638
    .line 639
    goto :goto_1

    .line 640
    :catch_0
    move-exception p1

    .line 641
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 642
    .line 643
    .line 644
    :cond_d
    :goto_1
    iget-wide v3, v0, LM3/c;->j:J

    .line 645
    .line 646
    const-wide/16 v5, 0x1

    .line 647
    .line 648
    add-long/2addr v3, v5

    .line 649
    iput-wide v3, v0, LM3/c;->j:J

    .line 650
    .line 651
    iget-object p1, v0, LM3/c;->c:Landroid/os/Handler;

    .line 652
    .line 653
    iget-object v0, v0, LM3/c;->k:LA3/h;

    .line 654
    .line 655
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 656
    .line 657
    .line 658
    const-wide/16 v3, 0x0

    .line 659
    .line 660
    invoke-virtual {p1, v0, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 661
    .line 662
    .line 663
    :cond_e
    :goto_2
    sget-object p1, Landroidx/appcompat/app/l;->k:Lr/f;

    .line 664
    .line 665
    sget p1, Lm/R0;->a:I

    .line 666
    .line 667
    sget-object p1, Lcom/anagh/openliquid/g;->y:[I

    .line 668
    .line 669
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->m:Landroid/content/Context;

    .line 670
    .line 671
    invoke-virtual {v0, p2, p1, v2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 672
    .line 673
    .line 674
    move-result-object p1

    .line 675
    invoke-virtual {p1, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 676
    .line 677
    .line 678
    move-result p2

    .line 679
    if-eqz p2, :cond_f

    .line 680
    .line 681
    invoke-virtual {p1, v2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 682
    .line 683
    .line 684
    move-result-object p2

    .line 685
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->setVoiceHintPrompt(Ljava/lang/String;)V

    .line 686
    .line 687
    .line 688
    :cond_f
    invoke-virtual {p0, v1}, Landroid/view/View;->setFitsSystemWindows(Z)V

    .line 689
    .line 690
    .line 691
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 692
    .line 693
    .line 694
    return-void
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
.end method

.method private setAdapter(Ljava/util/ArrayList;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/anagh/openliquid/internal/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->C:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Lr0/L;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->C:Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    new-instance v1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 12
    .line 13
    const/4 v2, 0x4

    .line 14
    invoke-direct {v1, v2}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Lr0/L;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->K:LM3/k;

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    new-instance v0, LM3/k;

    .line 25
    .line 26
    iget-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->m:Landroid/content/Context;

    .line 27
    .line 28
    invoke-direct {v0, v1, p1}, LM3/k;-><init>(Landroid/content/Context;Ljava/util/ArrayList;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->K:LM3/k;

    .line 32
    .line 33
    new-instance p1, LL3/a;

    .line 34
    .line 35
    invoke-direct {p1, p0}, LL3/a;-><init>(Lcom/anagh/openliquid/searchview/SearchViewLayout;)V

    .line 36
    .line 37
    .line 38
    iput-object p1, v0, LM3/k;->s:LL3/a;

    .line 39
    .line 40
    new-instance p1, LL3/a;

    .line 41
    .line 42
    invoke-direct {p1, p0}, LL3/a;-><init>(Lcom/anagh/openliquid/searchview/SearchViewLayout;)V

    .line 43
    .line 44
    .line 45
    iput-object p1, v0, LM3/k;->t:LL3/a;

    .line 46
    .line 47
    iget-object p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->C:Landroidx/recyclerview/widget/RecyclerView;

    .line 48
    .line 49
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Lr0/D;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->q:Landroid/widget/EditText;

    .line 54
    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    goto :goto_0

    .line 62
    :cond_2
    const/4 v0, 0x0

    .line 63
    :goto_0
    iget-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->K:LM3/k;

    .line 64
    .line 65
    invoke-virtual {v1, p1, v0}, LM3/k;->t(Ljava/util/ArrayList;Landroid/text/Editable;)V

    .line 66
    .line 67
    .line 68
    return-void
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

.method private setDarkModeForOtherSearch(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->E:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const p1, 0x7f06009f

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const p1, 0x7f06033a

    .line 16
    .line 17
    .line 18
    :goto_0
    invoke-static {v1, p1}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public static w(Lcom/anagh/openliquid/searchview/SearchViewLayout;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->E:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->D:Landroid/view/ViewStub;

    .line 6
    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/ViewStub;->inflate()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/widget/LinearLayout;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->E:Landroid/widget/LinearLayout;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroid/widget/LinearLayout$LayoutParams;

    .line 22
    .line 23
    iget v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->l:I

    .line 24
    .line 25
    invoke-virtual {v0, v1, v1, v1, v1}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->E:Landroid/widget/LinearLayout;

    .line 29
    .line 30
    const v1, 0x7f0a039d

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Landroid/widget/LinearLayout;

    .line 38
    .line 39
    iget-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->E:Landroid/widget/LinearLayout;

    .line 40
    .line 41
    const v2, 0x7f0a039a

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Landroid/widget/LinearLayout;

    .line 49
    .line 50
    iget-object v2, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->E:Landroid/widget/LinearLayout;

    .line 51
    .line 52
    const v3, 0x7f0a0397

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    check-cast v2, Landroid/widget/LinearLayout;

    .line 60
    .line 61
    if-eqz v0, :cond_0

    .line 62
    .line 63
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 64
    .line 65
    .line 66
    :cond_0
    if-eqz v1, :cond_1

    .line 67
    .line 68
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    if-eqz v2, :cond_2

    .line 72
    .line 73
    invoke-virtual {v2, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 74
    .line 75
    .line 76
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 77
    .line 78
    if-eqz v0, :cond_3

    .line 79
    .line 80
    iget-boolean v0, v0, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 81
    .line 82
    invoke-direct {p0, v0}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->setDarkModeForOtherSearch(Z)V

    .line 83
    .line 84
    .line 85
    :cond_3
    return-void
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

.method public static bridge synthetic x(Lcom/anagh/openliquid/searchview/SearchViewLayout;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->setAdapter(Ljava/util/ArrayList;)V

    return-void
.end method


# virtual methods
.method public final A()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->x:LL3/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->x:LL3/b;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->x:LL3/b;

    .line 26
    .line 27
    return-void
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final D()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->H:Z

    .line 3
    .line 4
    iget-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->F:Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->setCaptureEnabled(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->J:Lm3/t;

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    iget-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 v1, 0x0

    .line 25
    :goto_0
    invoke-virtual {v0, v1}, Lm3/t;->a(Lm3/e;)V

    .line 26
    .line 27
    .line 28
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->s:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 29
    .line 30
    if-eqz v0, :cond_3

    .line 31
    .line 32
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 33
    .line 34
    const/16 v2, 0x21

    .line 35
    .line 36
    if-lt v1, v2, :cond_3

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 39
    .line 40
    .line 41
    :cond_3
    return-void
    .line 42
    .line 43
    .line 44
    .line 45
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
.end method

.method public final F(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->A:Landroidx/appcompat/widget/AppCompatImageView;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/16 p1, 0x8

    .line 8
    .line 9
    :goto_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    return-void
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final G(Z)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->m:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance v0, Landroid/content/Intent;

    .line 10
    .line 11
    const-string v1, "android.speech.action.RECOGNIZE_SPEECH"

    .line 12
    .line 13
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {p1, v0, v1}, Landroid/content/pm/PackageManager;->queryIntentActivities(Landroid/content/Intent;I)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-nez p1, :cond_0

    .line 26
    .line 27
    iget-object p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->z:Landroidx/appcompat/widget/AppCompatImageView;

    .line 28
    .line 29
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    iget-object p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->z:Landroidx/appcompat/widget/AppCompatImageView;

    .line 34
    .line 35
    const/4 v0, 0x4

    .line 36
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final H()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->k:LL3/f;

    .line 2
    .line 3
    sget-object v1, LL3/f;->l:LL3/f;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final I(Ljava/util/ArrayList;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->y:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    goto/16 :goto_5

    .line 6
    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    :try_start_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->o:Lw3/k0;

    .line 12
    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    const-string v3, "list_protected_apps"

    .line 16
    .line 17
    invoke-virtual {v2, v3}, Lw3/k0;->d(Ljava/lang/String;)Ljava/util/HashSet;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_2

    .line 24
    :cond_1
    move-object v2, v1

    .line 25
    :goto_0
    if-eqz v2, :cond_3

    .line 26
    .line 27
    invoke-interface {v2}, Ljava/util/Set;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-nez v3, :cond_3

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    const/4 v4, 0x0

    .line 38
    :cond_2
    :goto_1
    if-ge v4, v3, :cond_4

    .line 39
    .line 40
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    add-int/lit8 v4, v4, 0x1

    .line 45
    .line 46
    check-cast v5, Lcom/anagh/openliquid/internal/c;

    .line 47
    .line 48
    if-eqz v5, :cond_2

    .line 49
    .line 50
    iget-object v6, v5, Lcom/anagh/openliquid/internal/c;->E:Landroid/content/ComponentName;

    .line 51
    .line 52
    if-eqz v6, :cond_2

    .line 53
    .line 54
    invoke-virtual {v6}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    invoke-interface {v2, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    if-nez v6, :cond_2

    .line 63
    .line 64
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    .line 70
    .line 71
    goto :goto_3

    .line 72
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    :cond_4
    :goto_3
    iget-object p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->q:Landroid/widget/EditText;

    .line 76
    .line 77
    if-eqz p1, :cond_5

    .line 78
    .line 79
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    :cond_5
    iget-object p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->K:LM3/k;

    .line 84
    .line 85
    if-nez p1, :cond_6

    .line 86
    .line 87
    invoke-direct {p0, v0}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->setAdapter(Ljava/util/ArrayList;)V

    .line 88
    .line 89
    .line 90
    goto :goto_4

    .line 91
    :cond_6
    invoke-virtual {p1, v0, v1}, LM3/k;->t(Ljava/util/ArrayList;Landroid/text/Editable;)V

    .line 92
    .line 93
    .line 94
    :goto_4
    iget-object p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->w:LM3/h;

    .line 95
    .line 96
    if-eqz p1, :cond_7

    .line 97
    .line 98
    if-eqz v1, :cond_7

    .line 99
    .line 100
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-lez p1, :cond_7

    .line 105
    .line 106
    iget-object p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->w:LM3/h;

    .line 107
    .line 108
    iget-object p1, p1, LM3/h;->v:LM3/d;

    .line 109
    .line 110
    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {p1, v0}, Landroid/widget/Filter;->filter(Ljava/lang/CharSequence;)V

    .line 115
    .line 116
    .line 117
    :cond_7
    :goto_5
    return-void
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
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

.method public final J()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->k:LL3/f;

    .line 2
    .line 3
    sget-object v1, LL3/f;->l:LL3/f;

    .line 4
    .line 5
    if-eq v0, v1, :cond_a

    .line 6
    .line 7
    sget-object v1, LL3/f;->k:LL3/f;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    goto/16 :goto_4

    .line 12
    .line 13
    :cond_0
    iget v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->T:I

    .line 14
    .line 15
    sget v2, Lw3/M;->x:I

    .line 16
    .line 17
    if-eq v0, v2, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->K()V

    .line 20
    .line 21
    .line 22
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    if-eqz v3, :cond_2

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Ll3/f;->j()F

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    const/4 v0, 0x0

    .line 43
    :goto_0
    iput v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->I:F

    .line 44
    .line 45
    iget-object v3, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->J:Lm3/t;

    .line 46
    .line 47
    if-eqz v3, :cond_3

    .line 48
    .line 49
    invoke-virtual {v3, v0}, Lm3/t;->e(F)V

    .line 50
    .line 51
    .line 52
    :cond_3
    const/4 v0, 0x0

    .line 53
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 54
    .line 55
    .line 56
    iput-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->k:LL3/f;

    .line 57
    .line 58
    invoke-virtual {p0, v2}, Landroid/view/View;->setAlpha(F)V

    .line 59
    .line 60
    .line 61
    iget-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->B:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 62
    .line 63
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 64
    .line 65
    .line 66
    iget-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->C:Landroidx/recyclerview/widget/RecyclerView;

    .line 67
    .line 68
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->q:Landroid/widget/EditText;

    .line 72
    .line 73
    iget-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->S:LB3/s;

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->q:Landroid/widget/EditText;

    .line 79
    .line 80
    iget-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->S:LB3/s;

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 83
    .line 84
    .line 85
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->q:Landroid/widget/EditText;

    .line 86
    .line 87
    const/4 v1, 0x0

    .line 88
    if-eqz v0, :cond_4

    .line 89
    .line 90
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    goto :goto_1

    .line 95
    :cond_4
    move-object v0, v1

    .line 96
    :goto_1
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-nez v2, :cond_6

    .line 101
    .line 102
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    iget-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->K:LM3/k;

    .line 111
    .line 112
    if-eqz v1, :cond_5

    .line 113
    .line 114
    iget-object v1, v1, LM3/k;->u:LM3/d;

    .line 115
    .line 116
    invoke-virtual {v1, v0}, Landroid/widget/Filter;->filter(Ljava/lang/CharSequence;)V

    .line 117
    .line 118
    .line 119
    :cond_5
    iget-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->w:LM3/h;

    .line 120
    .line 121
    if-eqz v1, :cond_7

    .line 122
    .line 123
    iget-object v1, v1, LM3/h;->v:LM3/d;

    .line 124
    .line 125
    invoke-virtual {v1, v0}, Landroid/widget/Filter;->filter(Ljava/lang/CharSequence;)V

    .line 126
    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_6
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->K:LM3/k;

    .line 130
    .line 131
    if-eqz v0, :cond_7

    .line 132
    .line 133
    iget-object v0, v0, LM3/k;->u:LM3/d;

    .line 134
    .line 135
    invoke-virtual {v0, v1}, Landroid/widget/Filter;->filter(Ljava/lang/CharSequence;)V

    .line 136
    .line 137
    .line 138
    :cond_7
    :goto_2
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->q:Landroid/widget/EditText;

    .line 139
    .line 140
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    .line 141
    .line 142
    .line 143
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->x:LL3/b;

    .line 144
    .line 145
    if-eqz v0, :cond_8

    .line 146
    .line 147
    goto :goto_3

    .line 148
    :cond_8
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-virtual {v0}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    if-nez v0, :cond_9

    .line 157
    .line 158
    goto :goto_3

    .line 159
    :cond_9
    new-instance v0, LL3/b;

    .line 160
    .line 161
    invoke-direct {v0, p0}, LL3/b;-><init>(Lcom/anagh/openliquid/searchview/SearchViewLayout;)V

    .line 162
    .line 163
    .line 164
    iput-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->x:LL3/b;

    .line 165
    .line 166
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    iget-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->x:LL3/b;

    .line 171
    .line 172
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 173
    .line 174
    .line 175
    :goto_3
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->L:LL3/e;

    .line 176
    .line 177
    if-eqz v0, :cond_a

    .line 178
    .line 179
    invoke-interface {v0}, LL3/e;->onSearchViewOpened()V

    .line 180
    .line 181
    .line 182
    :cond_a
    :goto_4
    return-void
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
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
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

.method public final K()V
    .locals 4

    .line 1
    sget v0, Lw3/M;->x:I

    .line 2
    .line 3
    iput v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->T:I

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->C:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    if-ge v1, v0, :cond_1

    .line 15
    .line 16
    iget-object v2, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->C:Landroidx/recyclerview/widget/RecyclerView;

    .line 17
    .line 18
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    instance-of v3, v2, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 23
    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    check-cast v2, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 27
    .line 28
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/BubbleTextView;->q0()V

    .line 29
    .line 30
    .line 31
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->C:Landroidx/recyclerview/widget/RecyclerView;

    .line 35
    .line 36
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getRecycledViewPool()Lr0/T;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Lr0/T;->a()V

    .line 41
    .line 42
    .line 43
    :cond_2
    return-void
    .line 44
    .line 45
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
.end method

.method public final L()Landroid/graphics/Bitmap;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurGlassWallpaper()Landroid/graphics/Bitmap;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-nez v2, :cond_1

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v0, v0, Ll3/f;->g:Landroid/graphics/Bitmap;

    .line 35
    .line 36
    return-object v0

    .line 37
    :cond_2
    return-object v1
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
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
.end method

.method public final M(Z)V
    .locals 4

    .line 1
    invoke-static {}, Lw3/M;->K()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->C:Landroidx/recyclerview/widget/RecyclerView;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_2

    .line 12
    :cond_0
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    :goto_0
    if-ge v1, v0, :cond_3

    .line 18
    .line 19
    iget-object v2, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->C:Landroidx/recyclerview/widget/RecyclerView;

    .line 20
    .line 21
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    instance-of v3, v2, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 26
    .line 27
    if-eqz v3, :cond_2

    .line 28
    .line 29
    check-cast v2, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 30
    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/BubbleTextView;->u0()V

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/BubbleTextView;->v0()V

    .line 38
    .line 39
    .line 40
    :cond_2
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_3
    :goto_2
    return-void
    .line 44
    .line 45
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

.method public final N(Z)V
    .locals 9

    .line 1
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 2
    .line 3
    if-eqz v0, :cond_b

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->s:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 6
    .line 7
    if-eqz v0, :cond_b

    .line 8
    .line 9
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->F:Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto/16 :goto_3

    .line 14
    .line 15
    :cond_0
    invoke-static {}, Lw3/P;->f()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    iget-boolean p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->H:Z

    .line 22
    .line 23
    if-eqz p1, :cond_b

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->D()V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->k:LL3/f;

    .line 30
    .line 31
    sget-object v1, LL3/f;->n:LL3/f;

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    const/4 v3, 0x1

    .line 35
    if-eq v0, v1, :cond_3

    .line 36
    .line 37
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->G:Landroidx/core/widget/NestedScrollView;

    .line 38
    .line 39
    if-eqz v0, :cond_3

    .line 40
    .line 41
    iget-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->F:Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;

    .line 42
    .line 43
    if-nez v1, :cond_2

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getScrollY()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    iget-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->F:Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;

    .line 51
    .line 52
    invoke-virtual {v1}, Landroid/view/View;->getScrollY()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    add-int/2addr v1, v0

    .line 57
    if-lez v1, :cond_3

    .line 58
    .line 59
    const/4 v0, 0x1

    .line 60
    goto :goto_1

    .line 61
    :cond_3
    :goto_0
    const/4 v0, 0x0

    .line 62
    :goto_1
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 63
    .line 64
    const/16 v4, 0x21

    .line 65
    .line 66
    if-lt v1, v4, :cond_5

    .line 67
    .line 68
    iget-object p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->F:Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;

    .line 69
    .line 70
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->setCaptureEnabled(Z)V

    .line 71
    .line 72
    .line 73
    iget-boolean p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->H:Z

    .line 74
    .line 75
    if-eq v0, p1, :cond_4

    .line 76
    .line 77
    iput-boolean v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->H:Z

    .line 78
    .line 79
    iget-object p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->s:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 80
    .line 81
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_4
    if-eqz v0, :cond_b

    .line 86
    .line 87
    iget-object p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->s:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 88
    .line 89
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_5
    if-eqz v0, :cond_a

    .line 94
    .line 95
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->J:Lm3/t;

    .line 96
    .line 97
    if-nez v0, :cond_8

    .line 98
    .line 99
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 108
    .line 109
    iget-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 110
    .line 111
    const/4 v4, 0x0

    .line 112
    if-eqz v1, :cond_6

    .line 113
    .line 114
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    if-eqz v5, :cond_6

    .line 119
    .line 120
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-virtual {v1}, Ll3/f;->j()F

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    goto :goto_2

    .line 129
    :cond_6
    const/4 v1, 0x0

    .line 130
    :goto_2
    new-instance v5, Lm3/t;

    .line 131
    .line 132
    iget-object v6, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->s:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 133
    .line 134
    iget-object v7, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->F:Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;

    .line 135
    .line 136
    cmpl-float v8, v0, v4

    .line 137
    .line 138
    if-lez v8, :cond_7

    .line 139
    .line 140
    div-float v4, v1, v0

    .line 141
    .line 142
    :cond_7
    invoke-direct {v5, v6, v7, v4}, Lm3/t;-><init>(Lcom/anagh/openliquid/internal/core/LiquidGlassView;Landroid/view/View;F)V

    .line 143
    .line 144
    .line 145
    iput-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->J:Lm3/t;

    .line 146
    .line 147
    invoke-virtual {v5, v1}, Lm3/t;->e(F)V

    .line 148
    .line 149
    .line 150
    :cond_8
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 151
    .line 152
    if-eqz v0, :cond_9

    .line 153
    .line 154
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->J:Lm3/t;

    .line 155
    .line 156
    invoke-virtual {p0}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->L()Landroid/graphics/Bitmap;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    iget-object v4, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 161
    .line 162
    iget v5, v4, Lcom/anagh/openliquid/internal/Launcher;->screenWidth:I

    .line 163
    .line 164
    iget v4, v4, Lcom/anagh/openliquid/internal/Launcher;->screenHeight:I

    .line 165
    .line 166
    iput-object v1, v0, Lm3/t;->l:Landroid/graphics/Bitmap;

    .line 167
    .line 168
    invoke-static {v2, v5}, Ljava/lang/Math;->max(II)I

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    iput v1, v0, Lm3/t;->m:I

    .line 173
    .line 174
    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    iput v1, v0, Lm3/t;->n:I

    .line 179
    .line 180
    :cond_9
    iput-boolean v3, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->H:Z

    .line 181
    .line 182
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->J:Lm3/t;

    .line 183
    .line 184
    invoke-virtual {v0, p1}, Lm3/t;->d(Z)V

    .line 185
    .line 186
    .line 187
    return-void

    .line 188
    :cond_a
    iget-boolean p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->H:Z

    .line 189
    .line 190
    if-eqz p1, :cond_b

    .line 191
    .line 192
    invoke-virtual {p0}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->D()V

    .line 193
    .line 194
    .line 195
    :cond_b
    :goto_3
    return-void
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

.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ll3/f;->j()F

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    iput v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->I:F

    .line 22
    .line 23
    iget-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->J:Lm3/t;

    .line 24
    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Lm3/t;->e(F)V

    .line 28
    .line 29
    .line 30
    :cond_1
    new-instance v0, LL3/c;

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    invoke-direct {v0, p0, v1}, LL3/c;-><init>(Lcom/anagh/openliquid/searchview/SearchViewLayout;I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 37
    .line 38
    .line 39
    return-void
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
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
.end method

.method public final dispatchKeyEventPreIme(Landroid/view/KeyEvent;)Z
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x4

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->y()V

    .line 11
    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchKeyEventPreIme(Landroid/view/KeyEvent;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->k:LL3/f;

    .line 2
    .line 3
    sget-object v1, LL3/f;->m:LL3/f;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-static {p1}, Landroid/view/MotionEvent;->actionToString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    return p1

    .line 16
    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    return p1
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public getState()LL3/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->k:LL3/f;

    .line 2
    .line 3
    return-object v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final j()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public onClick(Landroid/view/View;)V
    .locals 8

    .line 1
    const-string v0, "geo:0,0?q="

    .line 2
    .line 3
    const-string v1, "http://play.google.com/store/search?q="

    .line 4
    .line 5
    if-eqz p1, :cond_5

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const v2, 0x7f0a039d

    .line 12
    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    const v4, 0x7f12004d

    .line 16
    .line 17
    .line 18
    iget-object v5, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->m:Landroid/content/Context;

    .line 19
    .line 20
    if-ne p1, v2, :cond_0

    .line 21
    .line 22
    iget-object p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->q:Landroid/widget/EditText;

    .line 23
    .line 24
    if-eqz p1, :cond_5

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_5

    .line 39
    .line 40
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    .line 41
    .line 42
    const-string v1, "android.intent.action.WEB_SEARCH"

    .line 43
    .line 44
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const-string v1, "query"

    .line 48
    .line 49
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v5, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    .line 54
    .line 55
    goto/16 :goto_1

    .line 56
    .line 57
    :catchall_0
    invoke-static {v5, v4, v3}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_1

    .line 65
    .line 66
    :cond_0
    const v2, 0x7f0a039a

    .line 67
    .line 68
    .line 69
    const-string v6, "android.intent.action.VIEW"

    .line 70
    .line 71
    if-ne p1, v2, :cond_1

    .line 72
    .line 73
    iget-object p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->q:Landroid/widget/EditText;

    .line 74
    .line 75
    if-eqz p1, :cond_5

    .line 76
    .line 77
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-nez v0, :cond_5

    .line 90
    .line 91
    :try_start_1
    const-string v0, "market://search"

    .line 92
    .line 93
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    const-string v2, "c"

    .line 102
    .line 103
    const-string v7, "apps"

    .line 104
    .line 105
    invoke-virtual {v0, v2, v7}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    const-string v2, "q"

    .line 110
    .line 111
    invoke-virtual {v0, v2, p1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    new-instance v2, Landroid/content/Intent;

    .line 120
    .line 121
    invoke-direct {v2, v6, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v5, v2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 125
    .line 126
    .line 127
    goto/16 :goto_1

    .line 128
    .line 129
    :catchall_1
    :try_start_2
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    new-instance v0, Landroid/content/Intent;

    .line 138
    .line 139
    invoke-direct {v0, v6, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v5, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 143
    .line 144
    .line 145
    goto :goto_0

    .line 146
    :catchall_2
    move-exception p1

    .line 147
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    :goto_0
    invoke-static {v5, v4, v3}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 155
    .line 156
    .line 157
    goto/16 :goto_1

    .line 158
    .line 159
    :cond_1
    const v1, 0x7f0a0397

    .line 160
    .line 161
    .line 162
    if-ne p1, v1, :cond_2

    .line 163
    .line 164
    iget-object p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->q:Landroid/widget/EditText;

    .line 165
    .line 166
    if-eqz p1, :cond_5

    .line 167
    .line 168
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 177
    .line 178
    .line 179
    move-result v1

    .line 180
    if-nez v1, :cond_5

    .line 181
    .line 182
    :try_start_3
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    new-instance v0, Landroid/content/Intent;

    .line 191
    .line 192
    invoke-direct {v0, v6, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 193
    .line 194
    .line 195
    const-string p1, "com.google.android.apps.maps"

    .line 196
    .line 197
    invoke-virtual {v0, p1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v5, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 201
    .line 202
    .line 203
    goto :goto_1

    .line 204
    :catchall_3
    invoke-static {v5, v4, v3}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 209
    .line 210
    .line 211
    goto :goto_1

    .line 212
    :cond_2
    const v0, 0x7f0a0360

    .line 213
    .line 214
    .line 215
    if-ne p1, v0, :cond_3

    .line 216
    .line 217
    invoke-virtual {p0}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->y()V

    .line 218
    .line 219
    .line 220
    return-void

    .line 221
    :cond_3
    const v0, 0x7f0a0063

    .line 222
    .line 223
    .line 224
    if-ne p1, v0, :cond_4

    .line 225
    .line 226
    new-instance p1, Landroid/content/Intent;

    .line 227
    .line 228
    const-string v0, "android.speech.action.RECOGNIZE_SPEECH"

    .line 229
    .line 230
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    const-string v0, "android.speech.extra.PROMPT"

    .line 234
    .line 235
    iget-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->p:Ljava/lang/String;

    .line 236
    .line 237
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 238
    .line 239
    .line 240
    const-string v0, "android.speech.extra.LANGUAGE_MODEL"

    .line 241
    .line 242
    const-string v1, "free_form"

    .line 243
    .line 244
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 245
    .line 246
    .line 247
    const-string v0, "android.speech.extra.MAX_RESULTS"

    .line 248
    .line 249
    const/4 v1, 0x1

    .line 250
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 251
    .line 252
    .line 253
    instance-of v0, v5, Landroid/app/Activity;

    .line 254
    .line 255
    if-eqz v0, :cond_5

    .line 256
    .line 257
    check-cast v5, Landroid/app/Activity;

    .line 258
    .line 259
    const/16 v0, 0x2a

    .line 260
    .line 261
    invoke-virtual {v5, p1, v0}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 262
    .line 263
    .line 264
    return-void

    .line 265
    :cond_4
    const v0, 0x7f0a004b

    .line 266
    .line 267
    .line 268
    if-ne p1, v0, :cond_5

    .line 269
    .line 270
    iget-object p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->q:Landroid/widget/EditText;

    .line 271
    .line 272
    if-eqz p1, :cond_5

    .line 273
    .line 274
    const-string v0, ""

    .line 275
    .line 276
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 277
    .line 278
    .line 279
    :cond_5
    :goto_1
    return-void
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

.method public final onDetachedFromWindow()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->A()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->D()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->F:Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->setOnSourceInvalidatedListener(Lx3/g;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->F:Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->setOnScrollChangedListener(Lx3/f;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->F:Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->setOnOverScrollFinishListener(Lx3/a;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->s:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setLiveBackdropSource(Lm3/q;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->J:Lm3/t;

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    invoke-virtual {v0}, Lm3/t;->c()V

    .line 37
    .line 38
    .line 39
    iput-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->J:Lm3/t;

    .line 40
    .line 41
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->o:Lw3/k0;

    .line 42
    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    invoke-virtual {v0, p0}, Lw3/k0;->l(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    .line 46
    .line 47
    .line 48
    :cond_3
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 49
    .line 50
    if-eqz v0, :cond_4

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    if-eqz v2, :cond_4

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v0, p0}, Ll3/f;->u(Ll3/e;)V

    .line 63
    .line 64
    .line 65
    :cond_4
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->M:Landroid/os/Handler;

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->O:Ljava/util/concurrent/atomic/AtomicReference;

    .line 71
    .line 72
    if-eqz v0, :cond_5

    .line 73
    .line 74
    invoke-interface {v0}, Lh4/b;->b()V

    .line 75
    .line 76
    .line 77
    :cond_5
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->v:LM3/c;

    .line 78
    .line 79
    if-eqz v0, :cond_8

    .line 80
    .line 81
    iget-boolean v2, v0, LM3/c;->g:Z

    .line 82
    .line 83
    if-eqz v2, :cond_6

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_6
    const/4 v2, 0x1

    .line 87
    iput-boolean v2, v0, LM3/c;->g:Z

    .line 88
    .line 89
    iget-object v2, v0, LM3/c;->c:Landroid/os/Handler;

    .line 90
    .line 91
    invoke-virtual {v2, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    iget-boolean v2, v0, LM3/c;->f:Z

    .line 95
    .line 96
    if-eqz v2, :cond_7

    .line 97
    .line 98
    :try_start_0
    iget-object v2, v0, LM3/c;->a:Landroid/content/ContentResolver;

    .line 99
    .line 100
    iget-object v3, v0, LM3/c;->d:LM3/a;

    .line 101
    .line 102
    invoke-virtual {v2, v3}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :catch_0
    move-exception v2

    .line 107
    invoke-virtual {v2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 108
    .line 109
    .line 110
    :goto_0
    const/4 v2, 0x0

    .line 111
    iput-boolean v2, v0, LM3/c;->f:Z

    .line 112
    .line 113
    :cond_7
    iget-object v2, v0, LM3/c;->b:Ljava/util/concurrent/ExecutorService;

    .line 114
    .line 115
    invoke-interface {v2}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 116
    .line 117
    .line 118
    iput-object v1, v0, LM3/c;->e:LL3/a;

    .line 119
    .line 120
    :goto_1
    iput-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->v:LM3/c;

    .line 121
    .line 122
    :cond_8
    invoke-super {p0}, Landroid/view/ViewGroup;->onDetachedFromWindow()V

    .line 123
    .line 124
    .line 125
    return-void
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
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
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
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

.method public final onLayout(ZIIII)V
    .locals 3

    .line 1
    invoke-super/range {p0 .. p5}, Landroidx/constraintlayout/widget/ConstraintLayout;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    move p2, p1

    .line 5
    move-object p1, p0

    .line 6
    iget-object p3, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->r:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 7
    .line 8
    const/4 p4, 0x0

    .line 9
    if-eqz p3, :cond_0

    .line 10
    .line 11
    iget-object p5, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->F:Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;

    .line 12
    .line 13
    if-eqz p5, :cond_0

    .line 14
    .line 15
    iget-object p5, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->G:Landroidx/core/widget/NestedScrollView;

    .line 16
    .line 17
    if-eqz p5, :cond_0

    .line 18
    .line 19
    invoke-virtual {p3}, Landroid/view/View;->getBottom()I

    .line 20
    .line 21
    .line 22
    move-result p3

    .line 23
    if-lez p3, :cond_0

    .line 24
    .line 25
    iget-object p3, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->r:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 26
    .line 27
    invoke-virtual {p3}, Landroid/view/View;->getBottom()I

    .line 28
    .line 29
    .line 30
    move-result p3

    .line 31
    iget-object p5, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->F:Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;

    .line 32
    .line 33
    invoke-virtual {p5}, Landroid/view/View;->getTop()I

    .line 34
    .line 35
    .line 36
    move-result p5

    .line 37
    sub-int/2addr p3, p5

    .line 38
    iget p5, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->l:I

    .line 39
    .line 40
    add-int/2addr p3, p5

    .line 41
    invoke-static {p4, p3}, Ljava/lang/Math;->max(II)I

    .line 42
    .line 43
    .line 44
    move-result p3

    .line 45
    iget-object p5, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->G:Landroidx/core/widget/NestedScrollView;

    .line 46
    .line 47
    invoke-virtual {p5}, Landroid/view/View;->getPaddingTop()I

    .line 48
    .line 49
    .line 50
    move-result p5

    .line 51
    if-eq p5, p3, :cond_0

    .line 52
    .line 53
    iget-object p5, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->G:Landroidx/core/widget/NestedScrollView;

    .line 54
    .line 55
    invoke-virtual {p5}, Landroid/view/View;->getPaddingLeft()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    iget-object v1, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->G:Landroidx/core/widget/NestedScrollView;

    .line 60
    .line 61
    invoke-virtual {v1}, Landroid/view/View;->getPaddingRight()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    iget-object v2, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->G:Landroidx/core/widget/NestedScrollView;

    .line 66
    .line 67
    invoke-virtual {v2}, Landroid/view/View;->getPaddingBottom()I

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    invoke-virtual {p5, v0, p3, v1, v2}, Landroid/view/View;->setPadding(IIII)V

    .line 72
    .line 73
    .line 74
    :cond_0
    sget-boolean p3, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 75
    .line 76
    if-eqz p3, :cond_1

    .line 77
    .line 78
    iget-object p3, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->s:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 79
    .line 80
    if-eqz p3, :cond_1

    .line 81
    .line 82
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0, p4}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->N(Z)V

    .line 86
    .line 87
    .line 88
    :cond_1
    if-eqz p2, :cond_3

    .line 89
    .line 90
    iget-object p2, p1, Lcom/anagh/openliquid/searchview/SearchViewLayout;->k:LL3/f;

    .line 91
    .line 92
    sget-object p3, LL3/f;->n:LL3/f;

    .line 93
    .line 94
    if-eq p2, p3, :cond_3

    .line 95
    .line 96
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 97
    .line 98
    .line 99
    move-result p2

    .line 100
    const/4 p3, 0x0

    .line 101
    cmpl-float p2, p2, p3

    .line 102
    .line 103
    if-eqz p2, :cond_2

    .line 104
    .line 105
    const/4 p4, 0x1

    .line 106
    :cond_2
    invoke-virtual {p0, p4}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->M(Z)V

    .line 107
    .line 108
    .line 109
    :cond_3
    return-void
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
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
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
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
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
.end method

.method public final onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    const-string p1, "dark_mode"

    .line 4
    .line 5
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    iget-object p2, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->o:Lw3/k0;

    .line 12
    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    invoke-virtual {p2, p1}, Lw3/k0;->b(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->setDarkMode(Z)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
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
.end method

.method public final q()V
    .locals 0

    .line 1
    return-void
.end method

.method public final requestFocus(ILandroid/graphics/Rect;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isFocusable()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->q:Landroid/widget/EditText;

    .line 8
    .line 9
    invoke-virtual {v0, p1, p2}, Landroid/view/View;->requestFocus(ILandroid/graphics/Rect;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    return p1

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    return p1
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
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
.end method

.method public setDarkMode(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->s:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ln3/a;->setDarkModeTransparentBackground(Z)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->C:Landroidx/recyclerview/widget/RecyclerView;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const v2, 0x7f06009f

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const v2, 0x7f06033a

    .line 19
    .line 20
    .line 21
    :goto_0
    invoke-static {v1, v2}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 26
    .line 27
    .line 28
    invoke-direct {p0, p1}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->setDarkModeForOtherSearch(Z)V

    .line 29
    .line 30
    .line 31
    return-void
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setEditText(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->q:Landroid/widget/EditText;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setSearchViewListener(LL3/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->L:LL3/e;

    .line 2
    .line 3
    return-void
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setState(Z)V
    .locals 2

    .line 1
    sget-object v0, LL3/f;->n:LL3/f;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    sget-object v1, LL3/f;->l:LL3/f;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move-object v1, v0

    .line 9
    :goto_0
    iput-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->k:LL3/f;

    .line 10
    .line 11
    if-eqz p1, :cond_4

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->A()V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->q:Landroid/widget/EditText;

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 21
    .line 22
    .line 23
    :cond_1
    iget-object p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->k:LL3/f;

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    if-eq p1, v0, :cond_2

    .line 27
    .line 28
    iget-object p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->q:Landroid/widget/EditText;

    .line 29
    .line 30
    if-eqz p1, :cond_2

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->N:Landroid/view/inputmethod/InputMethodManager;

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-virtual {v0, p1, v1}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    .line 40
    .line 41
    .line 42
    :cond_2
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->N(Z)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    const/4 v0, 0x0

    .line 50
    cmpl-float p1, p1, v0

    .line 51
    .line 52
    if-eqz p1, :cond_3

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    const/4 v1, 0x0

    .line 56
    :goto_1
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->M(Z)V

    .line 57
    .line 58
    .line 59
    :cond_4
    return-void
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

.method public setTranslationY(F)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setTranslationY(F)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->L:LL3/e;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-interface {v1, p1}, LL3/e;->onSearchViewTranslationYChanged(F)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->k:LL3/f;

    .line 16
    .line 17
    sget-object v2, LL3/f;->n:LL3/f;

    .line 18
    .line 19
    if-eq v1, v2, :cond_2

    .line 20
    .line 21
    cmpl-float p1, v0, p1

    .line 22
    .line 23
    if-eqz p1, :cond_2

    .line 24
    .line 25
    sget-boolean p1, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 26
    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    iget-object p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->s:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 30
    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 34
    .line 35
    .line 36
    :cond_1
    const/4 p1, 0x1

    .line 37
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->M(Z)V

    .line 38
    .line 39
    .line 40
    :cond_2
    return-void
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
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

.method public setUseTransparency(Z)V
    .locals 0

    return-void
.end method

.method public setVoiceHintPrompt(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iput-object p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->p:Ljava/lang/String;

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->m:Landroid/content/Context;

    .line 11
    .line 12
    const v0, 0x7f1200e5

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->p:Ljava/lang/String;

    .line 20
    .line 21
    return-void
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final y()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->k:LL3/f;

    .line 2
    .line 3
    sget-object v1, LL3/f;->n:LL3/f;

    .line 4
    .line 5
    if-eq v0, v1, :cond_4

    .line 6
    .line 7
    sget-object v1, LL3/f;->m:LL3/f;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    goto/16 :goto_0

    .line 12
    .line 13
    :cond_0
    iput-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->k:LL3/f;

    .line 14
    .line 15
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->M:Landroid/os/Handler;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->Q:LL3/c;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->R:LL3/c;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->A()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->D()V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->q:Landroid/widget/EditText;

    .line 36
    .line 37
    iget-object v1, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->S:LB3/s;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->q:Landroid/widget/EditText;

    .line 43
    .line 44
    const-string v1, ""

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 47
    .line 48
    .line 49
    const/4 v0, 0x0

    .line 50
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->F(Z)V

    .line 51
    .line 52
    .line 53
    const/4 v0, 0x1

    .line 54
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->G(Z)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->q:Landroid/widget/EditText;

    .line 58
    .line 59
    invoke-virtual {v0}, Landroid/widget/TextView;->length()I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-nez v0, :cond_3

    .line 64
    .line 65
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->E:Landroid/widget/LinearLayout;

    .line 66
    .line 67
    const/16 v1, 0x8

    .line 68
    .line 69
    if-eqz v0, :cond_2

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 72
    .line 73
    .line 74
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->t:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 75
    .line 76
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 77
    .line 78
    .line 79
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->u:Landroidx/recyclerview/widget/RecyclerView;

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 82
    .line 83
    .line 84
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    const/4 v1, 0x0

    .line 89
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    const-wide/16 v1, 0x170

    .line 94
    .line 95
    invoke-virtual {v0, v1, v2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    new-instance v1, Landroid/view/animation/DecelerateInterpolator;

    .line 100
    .line 101
    invoke-direct {v1}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    new-instance v1, LB0/l;

    .line 109
    .line 110
    const/4 v2, 0x4

    .line 111
    invoke-direct {v1, v2, p0}, LB0/l;-><init>(ILjava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->setListener(Landroid/animation/Animator$AnimatorListener;)Landroid/view/ViewPropertyAnimator;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    new-instance v1, LD3/k;

    .line 119
    .line 120
    const/4 v2, 0x1

    .line 121
    invoke-direct {v1, v2, p0}, LD3/k;-><init>(ILjava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->setUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)Landroid/view/ViewPropertyAnimator;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 129
    .line 130
    .line 131
    iget-object v0, p0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->L:LL3/e;

    .line 132
    .line 133
    if-eqz v0, :cond_4

    .line 134
    .line 135
    const/16 v1, 0x170

    .line 136
    .line 137
    invoke-interface {v0, v1}, LL3/e;->onSearchViewClosed(I)V

    .line 138
    .line 139
    .line 140
    :cond_4
    :goto_0
    return-void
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
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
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
