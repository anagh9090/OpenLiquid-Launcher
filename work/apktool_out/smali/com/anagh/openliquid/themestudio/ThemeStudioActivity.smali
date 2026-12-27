.class public Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "SourceFile"

# interfaces
.implements LP3/m;


# static fields
.field public static final synthetic L0:I


# instance fields
.field public A0:Lw3/C;

.field public B0:Z

.field public C0:Z

.field public final D0:Landroidx/activity/result/c;

.field public final E0:Landroidx/activity/result/c;

.field public final F0:Landroidx/activity/result/c;

.field public final G:Ljava/util/concurrent/ExecutorService;

.field public final G0:Landroidx/activity/result/c;

.field public final H:Landroid/os/Handler;

.field public H0:I

.field public I:Lm3/e;

.field public I0:I

.field public J:LP3/d;

.field public volatile J0:I

.field public K:LP3/n;

.field public K0:Landroid/graphics/Bitmap;

.field public L:LP3/n;

.field public M:Ljava/util/ArrayList;

.field public volatile N:Z

.field public O:Z

.field public P:Z

.field public Q:Z

.field public volatile R:LP3/n;

.field public final S:Lcom/google/android/gms/internal/ads/ad;

.field public T:Lcom/anagh/openliquid/themestudio/k;

.field public final U:Landroid/content/BroadcastReceiver;

.field public V:Z

.field public W:I

.field public X:I

.field public Y:Ljava/lang/String;

.field public Z:Landroid/graphics/Bitmap;

.field public a0:Landroid/graphics/Bitmap;

.field public b0:Landroid/graphics/Bitmap;

.field public c0:Landroid/graphics/Bitmap;

.field public d0:[Landroid/graphics/Bitmap;

.field public e0:Landroid/widget/ImageView;

.field public f0:Landroid/widget/ImageView;

.field public g0:Landroid/view/View;

.field public h0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

.field public i0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

.field public j0:Lcom/anagh/openliquid/themestudio/ui/LiquidTabPillBar;

.field public k0:Landroid/widget/ScrollView;

.field public l0:Landroid/widget/FrameLayout;

.field public m0:Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;

.field public n0:Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;

.field public o0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

.field public p0:Landroid/view/View;

.field public q0:Landroidx/recyclerview/widget/RecyclerView;

.field public r0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

.field public s0:Landroid/widget/TextView;

.field public t0:LQ3/n;

.field public u0:LQ3/g;

.field public v0:LQ3/e;

.field public w0:LQ3/k;

.field public x0:LO3/b;

.field public y0:Landroidx/appcompat/app/h;

.field public z0:LQ3/j;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Landroidx/appcompat/app/AppCompatActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/anagh/openliquid/internal/appslibrary/b;

    .line 5
    .line 6
    const/4 v1, 0x3

    .line 7
    invoke-direct {v0, v1}, Lcom/anagh/openliquid/internal/appslibrary/b;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->G:Ljava/util/concurrent/ExecutorService;

    .line 15
    .line 16
    new-instance v0, Landroid/os/Handler;

    .line 17
    .line 18
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->H:Landroid/os/Handler;

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iput-boolean v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->N:Z

    .line 29
    .line 30
    iput-boolean v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->O:Z

    .line 31
    .line 32
    iput-boolean v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->P:Z

    .line 33
    .line 34
    iput-boolean v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->Q:Z

    .line 35
    .line 36
    new-instance v1, Lcom/google/android/gms/internal/ads/ad;

    .line 37
    .line 38
    const/4 v2, 0x2

    .line 39
    invoke-direct {v1, v2}, Lcom/google/android/gms/internal/ads/ad;-><init>(I)V

    .line 40
    .line 41
    .line 42
    iput-object v1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->S:Lcom/google/android/gms/internal/ads/ad;

    .line 43
    .line 44
    new-instance v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity$1;

    .line 45
    .line 46
    invoke-direct {v1, p0}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity$1;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;)V

    .line 47
    .line 48
    .line 49
    iput-object v1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->U:Landroid/content/BroadcastReceiver;

    .line 50
    .line 51
    iput-boolean v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->V:Z

    .line 52
    .line 53
    iput v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->W:I

    .line 54
    .line 55
    const/4 v1, -0x1

    .line 56
    iput v1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->X:I

    .line 57
    .line 58
    const-string v2, ""

    .line 59
    .line 60
    iput-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->Y:Ljava/lang/String;

    .line 61
    .line 62
    iput-boolean v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->B0:Z

    .line 63
    .line 64
    iput-boolean v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->C0:Z

    .line 65
    .line 66
    new-instance v2, Landroidx/fragment/app/x;

    .line 67
    .line 68
    const/4 v3, 0x2

    .line 69
    invoke-direct {v2, v3}, Landroidx/fragment/app/x;-><init>(I)V

    .line 70
    .line 71
    .line 72
    new-instance v3, Lcom/anagh/openliquid/themestudio/i;

    .line 73
    .line 74
    const/4 v4, 0x3

    .line 75
    invoke-direct {v3, p0, v4}, Lcom/anagh/openliquid/themestudio/i;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0, v2, v3}, Landroidx/activity/ComponentActivity;->A(Landroidx/fragment/app/x;Landroidx/activity/result/b;)Landroidx/activity/result/c;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    iput-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->D0:Landroidx/activity/result/c;

    .line 83
    .line 84
    new-instance v2, Landroidx/fragment/app/x;

    .line 85
    .line 86
    const/4 v3, 0x2

    .line 87
    invoke-direct {v2, v3}, Landroidx/fragment/app/x;-><init>(I)V

    .line 88
    .line 89
    .line 90
    new-instance v3, Lcom/anagh/openliquid/themestudio/i;

    .line 91
    .line 92
    const/4 v4, 0x4

    .line 93
    invoke-direct {v3, p0, v4}, Lcom/anagh/openliquid/themestudio/i;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;I)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0, v2, v3}, Landroidx/activity/ComponentActivity;->A(Landroidx/fragment/app/x;Landroidx/activity/result/b;)Landroidx/activity/result/c;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    iput-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->E0:Landroidx/activity/result/c;

    .line 101
    .line 102
    new-instance v2, Landroidx/fragment/app/x;

    .line 103
    .line 104
    const/4 v3, 0x2

    .line 105
    invoke-direct {v2, v3}, Landroidx/fragment/app/x;-><init>(I)V

    .line 106
    .line 107
    .line 108
    new-instance v3, Lcom/anagh/openliquid/themestudio/i;

    .line 109
    .line 110
    const/4 v4, 0x5

    .line 111
    invoke-direct {v3, p0, v4}, Lcom/anagh/openliquid/themestudio/i;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0, v2, v3}, Landroidx/activity/ComponentActivity;->A(Landroidx/fragment/app/x;Landroidx/activity/result/b;)Landroidx/activity/result/c;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    iput-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->F0:Landroidx/activity/result/c;

    .line 119
    .line 120
    new-instance v2, Landroidx/fragment/app/x;

    .line 121
    .line 122
    const/4 v3, 0x2

    .line 123
    invoke-direct {v2, v3}, Landroidx/fragment/app/x;-><init>(I)V

    .line 124
    .line 125
    .line 126
    new-instance v3, Lcom/anagh/openliquid/themestudio/i;

    .line 127
    .line 128
    const/4 v4, 0x6

    .line 129
    invoke-direct {v3, p0, v4}, Lcom/anagh/openliquid/themestudio/i;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;I)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0, v2, v3}, Landroidx/activity/ComponentActivity;->A(Landroidx/fragment/app/x;Landroidx/activity/result/b;)Landroidx/activity/result/c;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    iput-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->G0:Landroidx/activity/result/c;

    .line 137
    .line 138
    iput v1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->H0:I

    .line 139
    .line 140
    iput v1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->I0:I

    .line 141
    .line 142
    iput v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->J0:I

    .line 143
    .line 144
    return-void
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

.method public static F(LP3/n;)Ljava/lang/String;
    .locals 2

    .line 1
    iget-boolean v0, p0, LP3/n;->e:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string p0, "system_active"

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    iget-object v0, p0, LP3/n;->d:Ljava/lang/String;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    const-string v1, "uri:"

    .line 15
    .line 16
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, LP3/n;->d:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    const-string v1, "preset:"

    .line 32
    .line 33
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object p0, p0, LP3/n;->c:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0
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

.method public static L(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->recycle()V

    .line 10
    .line 11
    .line 12
    :cond_0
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


# virtual methods
.method public final G()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->P:Z

    .line 2
    .line 3
    if-nez v0, :cond_6

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->N:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->P:Z

    .line 12
    .line 13
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->T:Lcom/anagh/openliquid/themestudio/k;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->H:Landroid/os/Handler;

    .line 19
    .line 20
    invoke-virtual {v2, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    iput-object v1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->T:Lcom/anagh/openliquid/themestudio/k;

    .line 24
    .line 25
    :cond_1
    iget-boolean v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->Q:Z

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    if-nez v0, :cond_2

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->U:Landroid/content/BroadcastReceiver;

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    .line 36
    :catchall_0
    iput-boolean v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->Q:Z

    .line 37
    .line 38
    :goto_0
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->S:Lcom/google/android/gms/internal/ads/ad;

    .line 39
    .line 40
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v3, Landroidx/appcompat/widget/AppCompatImageView;

    .line 43
    .line 44
    if-eqz v3, :cond_3

    .line 45
    .line 46
    invoke-virtual {v3}, Landroid/view/View;->clearAnimation()V

    .line 47
    .line 48
    .line 49
    :cond_3
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v3, Landroid/widget/FrameLayout;

    .line 52
    .line 53
    if-eqz v3, :cond_4

    .line 54
    .line 55
    invoke-virtual {v3}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-virtual {v3}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 60
    .line 61
    .line 62
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v0, Landroid/widget/FrameLayout;

    .line 65
    .line 66
    const/16 v3, 0x8

    .line 67
    .line 68
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 69
    .line 70
    .line 71
    :cond_4
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->R:LP3/n;

    .line 72
    .line 73
    if-eqz v0, :cond_5

    .line 74
    .line 75
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->R:LP3/n;

    .line 76
    .line 77
    iput-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L:LP3/n;

    .line 78
    .line 79
    iput-object v1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->R:LP3/n;

    .line 80
    .line 81
    :cond_5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    const v1, 0x7f120210

    .line 86
    .line 87
    .line 88
    invoke-static {v0, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 93
    .line 94
    .line 95
    invoke-static {p0}, Lw3/j0;->A(Landroid/content/Context;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 99
    .line 100
    .line 101
    :cond_6
    :goto_1
    return-void
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method

.method public final H(I)Landroid/widget/LinearLayout;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->t0:LQ3/n;

    .line 4
    .line 5
    iget-object p1, p1, LQ3/n;->d:Landroid/widget/LinearLayout;

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    if-ne p1, v0, :cond_1

    .line 10
    .line 11
    iget-object p1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->u0:LQ3/g;

    .line 12
    .line 13
    iget-object p1, p1, LQ3/g;->c:Landroid/widget/LinearLayout;

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_1
    const/4 v0, 0x2

    .line 17
    if-ne p1, v0, :cond_2

    .line 18
    .line 19
    iget-object p1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->v0:LQ3/e;

    .line 20
    .line 21
    iget-object p1, p1, LQ3/e;->c:Landroid/widget/LinearLayout;

    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_2
    iget-object p1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->w0:LQ3/k;

    .line 25
    .line 26
    iget-object p1, p1, LQ3/k;->b:Landroid/widget/LinearLayout;

    .line 27
    .line 28
    return-object p1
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

.method public final I()V
    .locals 9

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->O:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L:LP3/n;

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    goto/16 :goto_0

    .line 16
    .line 17
    :cond_1
    iget-object v2, v0, LP3/n;->b:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v3, v1, LP3/n;->b:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {v2, v3}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_2

    .line 26
    .line 27
    iget-object v2, v0, LP3/n;->c:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v3, v1, LP3/n;->c:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {v2, v3}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    iget-object v2, v0, LP3/n;->d:Ljava/lang/String;

    .line 38
    .line 39
    iget-object v3, v1, LP3/n;->d:Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {v2, v3}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_2

    .line 46
    .line 47
    iget-boolean v2, v0, LP3/n;->e:Z

    .line 48
    .line 49
    iget-boolean v3, v1, LP3/n;->e:Z

    .line 50
    .line 51
    if-ne v2, v3, :cond_2

    .line 52
    .line 53
    iget v2, v0, LP3/n;->f:I

    .line 54
    .line 55
    iget v3, v1, LP3/n;->f:I

    .line 56
    .line 57
    if-ne v2, v3, :cond_2

    .line 58
    .line 59
    iget-boolean v2, v0, LP3/n;->g:Z

    .line 60
    .line 61
    iget-boolean v3, v1, LP3/n;->g:Z

    .line 62
    .line 63
    if-ne v2, v3, :cond_2

    .line 64
    .line 65
    iget v2, v0, LP3/n;->h:I

    .line 66
    .line 67
    iget v3, v1, LP3/n;->h:I

    .line 68
    .line 69
    if-ne v2, v3, :cond_2

    .line 70
    .line 71
    iget v2, v0, LP3/n;->i:I

    .line 72
    .line 73
    iget v3, v1, LP3/n;->i:I

    .line 74
    .line 75
    if-ne v2, v3, :cond_2

    .line 76
    .line 77
    iget v2, v0, LP3/n;->j:I

    .line 78
    .line 79
    iget v3, v1, LP3/n;->j:I

    .line 80
    .line 81
    if-ne v2, v3, :cond_2

    .line 82
    .line 83
    iget v2, v0, LP3/n;->k:I

    .line 84
    .line 85
    iget v3, v1, LP3/n;->k:I

    .line 86
    .line 87
    if-ne v2, v3, :cond_2

    .line 88
    .line 89
    iget v2, v0, LP3/n;->l:I

    .line 90
    .line 91
    iget v3, v1, LP3/n;->l:I

    .line 92
    .line 93
    if-ne v2, v3, :cond_2

    .line 94
    .line 95
    iget v2, v0, LP3/n;->m:I

    .line 96
    .line 97
    iget v3, v1, LP3/n;->m:I

    .line 98
    .line 99
    if-ne v2, v3, :cond_2

    .line 100
    .line 101
    iget v2, v0, LP3/n;->n:I

    .line 102
    .line 103
    iget v3, v1, LP3/n;->n:I

    .line 104
    .line 105
    if-ne v2, v3, :cond_2

    .line 106
    .line 107
    iget v2, v0, LP3/n;->o:I

    .line 108
    .line 109
    iget v3, v1, LP3/n;->o:I

    .line 110
    .line 111
    if-ne v2, v3, :cond_2

    .line 112
    .line 113
    iget v2, v0, LP3/n;->p:I

    .line 114
    .line 115
    iget v3, v1, LP3/n;->p:I

    .line 116
    .line 117
    if-ne v2, v3, :cond_2

    .line 118
    .line 119
    iget-boolean v2, v0, LP3/n;->q:Z

    .line 120
    .line 121
    iget-boolean v3, v1, LP3/n;->q:Z

    .line 122
    .line 123
    if-ne v2, v3, :cond_2

    .line 124
    .line 125
    iget v2, v0, LP3/n;->r:I

    .line 126
    .line 127
    iget v3, v1, LP3/n;->r:I

    .line 128
    .line 129
    if-ne v2, v3, :cond_2

    .line 130
    .line 131
    iget-boolean v2, v0, LP3/n;->s:Z

    .line 132
    .line 133
    iget-boolean v3, v1, LP3/n;->s:Z

    .line 134
    .line 135
    if-ne v2, v3, :cond_2

    .line 136
    .line 137
    iget v2, v0, LP3/n;->t:I

    .line 138
    .line 139
    iget v3, v1, LP3/n;->t:I

    .line 140
    .line 141
    if-ne v2, v3, :cond_2

    .line 142
    .line 143
    iget v2, v0, LP3/n;->u:I

    .line 144
    .line 145
    iget v3, v1, LP3/n;->u:I

    .line 146
    .line 147
    if-ne v2, v3, :cond_2

    .line 148
    .line 149
    iget v2, v0, LP3/n;->v:I

    .line 150
    .line 151
    iget v3, v1, LP3/n;->v:I

    .line 152
    .line 153
    if-ne v2, v3, :cond_2

    .line 154
    .line 155
    iget v2, v0, LP3/n;->w:I

    .line 156
    .line 157
    iget v3, v1, LP3/n;->w:I

    .line 158
    .line 159
    if-ne v2, v3, :cond_2

    .line 160
    .line 161
    iget v2, v0, LP3/n;->x:I

    .line 162
    .line 163
    iget v3, v1, LP3/n;->x:I

    .line 164
    .line 165
    if-ne v2, v3, :cond_2

    .line 166
    .line 167
    iget v2, v0, LP3/n;->y:I

    .line 168
    .line 169
    iget v3, v1, LP3/n;->y:I

    .line 170
    .line 171
    if-ne v2, v3, :cond_2

    .line 172
    .line 173
    iget-boolean v2, v0, LP3/n;->z:Z

    .line 174
    .line 175
    iget-boolean v3, v1, LP3/n;->z:Z

    .line 176
    .line 177
    if-ne v2, v3, :cond_2

    .line 178
    .line 179
    iget v2, v0, LP3/n;->A:I

    .line 180
    .line 181
    iget v3, v1, LP3/n;->A:I

    .line 182
    .line 183
    if-ne v2, v3, :cond_2

    .line 184
    .line 185
    iget v2, v0, LP3/n;->B:I

    .line 186
    .line 187
    iget v3, v1, LP3/n;->B:I

    .line 188
    .line 189
    if-ne v2, v3, :cond_2

    .line 190
    .line 191
    iget-boolean v2, v0, LP3/n;->C:Z

    .line 192
    .line 193
    iget-boolean v3, v1, LP3/n;->C:Z

    .line 194
    .line 195
    if-ne v2, v3, :cond_2

    .line 196
    .line 197
    iget-boolean v0, v0, LP3/n;->D:Z

    .line 198
    .line 199
    iget-boolean v1, v1, LP3/n;->D:Z

    .line 200
    .line 201
    if-ne v0, v1, :cond_2

    .line 202
    .line 203
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 204
    .line 205
    .line 206
    return-void

    .line 207
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->y0:Landroidx/appcompat/app/h;

    .line 208
    .line 209
    invoke-static {v0}, Lcom/bumptech/glide/d;->N(Landroid/app/Dialog;)V

    .line 210
    .line 211
    .line 212
    new-instance v7, Lcom/anagh/openliquid/themestudio/k;

    .line 213
    .line 214
    const/4 v0, 0x1

    .line 215
    invoke-direct {v7, p0, v0}, Lcom/anagh/openliquid/themestudio/k;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;I)V

    .line 216
    .line 217
    .line 218
    const v5, 0x7f120220

    .line 219
    .line 220
    .line 221
    const/4 v6, 0x1

    .line 222
    const v2, 0x7f120222

    .line 223
    .line 224
    .line 225
    const v3, 0x7f120221

    .line 226
    .line 227
    .line 228
    const v4, 0x7f12023b

    .line 229
    .line 230
    .line 231
    const/4 v8, 0x0

    .line 232
    move-object v1, p0

    .line 233
    invoke-static/range {v1 .. v8}, Lcom/bumptech/glide/d;->T(Landroid/content/Context;IIIIZLjava/lang/Runnable;Lcom/anagh/openliquid/internal/s1;)Landroidx/appcompat/app/h;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->y0:Landroidx/appcompat/app/h;

    .line 238
    .line 239
    return-void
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

.method public final J(ZZ)V
    .locals 14

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->W:I

    .line 2
    .line 3
    const/4 v2, 0x1

    .line 4
    add-int/2addr v0, v2

    .line 5
    iput v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->W:I

    .line 6
    .line 7
    iget v3, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->J0:I

    .line 8
    .line 9
    add-int/2addr v3, v2

    .line 10
    iput v3, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->J0:I

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    const/4 v3, 0x0

    .line 17
    if-nez p1, :cond_1

    .line 18
    .line 19
    iget-object v5, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 20
    .line 21
    iget-boolean v5, v5, LP3/n;->e:Z

    .line 22
    .line 23
    if-nez v5, :cond_0

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    :goto_0
    const/4 v5, 0x0

    .line 27
    goto :goto_2

    .line 28
    :cond_1
    :goto_1
    const/4 v3, 0x1

    .line 29
    goto :goto_0

    .line 30
    :goto_2
    iget-object v6, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 31
    .line 32
    iget-object v7, v6, LP3/n;->c:Ljava/lang/String;

    .line 33
    .line 34
    const/4 v8, 0x0

    .line 35
    iget-object v5, v6, LP3/n;->d:Ljava/lang/String;

    .line 36
    .line 37
    if-nez v3, :cond_3

    .line 38
    .line 39
    if-nez v5, :cond_2

    .line 40
    .line 41
    iget-object v6, v6, LP3/n;->b:Ljava/lang/String;

    .line 42
    .line 43
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    if-eqz v6, :cond_3

    .line 48
    .line 49
    :cond_2
    const/4 v10, 0x1

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    const/4 v10, 0x0

    .line 52
    :goto_3
    iget-object v6, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 53
    .line 54
    iget v9, v6, LP3/n;->k:I

    .line 55
    .line 56
    if-eqz v3, :cond_4

    .line 57
    .line 58
    const-string v6, "system_active"

    .line 59
    .line 60
    :goto_4
    move-object v11, v6

    .line 61
    goto :goto_5

    .line 62
    :cond_4
    invoke-static {v6}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->F(LP3/n;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    goto :goto_4

    .line 67
    :goto_5
    iget-object v6, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->m0:Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;

    .line 68
    .line 69
    invoke-virtual {v6}, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->getRealWidthPx()I

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    invoke-static {v2, v6}, Ljava/lang/Math;->max(II)I

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    iget-object v8, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->m0:Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;

    .line 78
    .line 79
    invoke-virtual {v8}, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->getRealHeightPx()I

    .line 80
    .line 81
    .line 82
    move-result v8

    .line 83
    invoke-static {v2, v8}, Ljava/lang/Math;->max(II)I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    int-to-float v6, v6

    .line 88
    int-to-float v2, v2

    .line 89
    div-float/2addr v6, v2

    .line 90
    const/high16 v2, 0x44070000    # 540.0f

    .line 91
    .line 92
    const/16 v8, 0xf0

    .line 93
    .line 94
    invoke-static {v8, v6, v2}, Lcom/google/android/gms/internal/ads/Up;->d(IFF)I

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    const/high16 v8, 0x43b40000    # 360.0f

    .line 99
    .line 100
    const/16 v12, 0x8c

    .line 101
    .line 102
    invoke-static {v12, v6, v8}, Lcom/google/android/gms/internal/ads/Up;->d(IFF)I

    .line 103
    .line 104
    .line 105
    move-result v8

    .line 106
    iget-object v13, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->G:Ljava/util/concurrent/ExecutorService;

    .line 107
    .line 108
    move-object v6, v7

    .line 109
    move v7, v2

    .line 110
    move v2, v0

    .line 111
    new-instance v0, Lcom/anagh/openliquid/themestudio/l;

    .line 112
    .line 113
    move-object v1, p0

    .line 114
    move/from16 v12, p2

    .line 115
    .line 116
    invoke-direct/range {v0 .. v12}, Lcom/anagh/openliquid/themestudio/l;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;IZLandroid/content/Context;Ljava/lang/String;Ljava/lang/String;IIIZLjava/lang/String;Z)V

    .line 117
    .line 118
    .line 119
    invoke-interface {v13, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 120
    .line 121
    .line 122
    return-void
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
.end method

.method public final K(I)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->a0:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget v1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->J0:I

    .line 13
    .line 14
    add-int/lit8 v4, v1, 0x1

    .line 15
    .line 16
    iput v4, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->J0:I

    .line 17
    .line 18
    :try_start_0
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    .line 22
    .line 23
    .line 24
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    if-nez v5, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->G:Ljava/util/concurrent/ExecutorService;

    .line 29
    .line 30
    new-instance v2, Lcom/anagh/openliquid/themestudio/g;

    .line 31
    .line 32
    const/4 v7, 0x1

    .line 33
    move-object v3, p0

    .line 34
    move v6, p1

    .line 35
    invoke-direct/range {v2 .. v7}, Lcom/anagh/openliquid/themestudio/g;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;ILandroid/graphics/Bitmap;II)V

    .line 36
    .line 37
    .line 38
    invoke-interface {v0, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 39
    .line 40
    .line 41
    :catchall_0
    :cond_2
    :goto_0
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
    .line 108
.end method

.method public final M(I)V
    .locals 13

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->H0:I

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->H0:I

    .line 7
    .line 8
    const/16 v1, 0x8

    .line 9
    .line 10
    const/4 v2, 0x4

    .line 11
    const/4 v3, 0x0

    .line 12
    const/high16 v4, 0x3f800000    # 1.0f

    .line 13
    .line 14
    const/4 v5, 0x0

    .line 15
    if-gez v0, :cond_4

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    :goto_0
    if-ge v0, v2, :cond_3

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->H(I)Landroid/widget/LinearLayout;

    .line 21
    .line 22
    .line 23
    move-result-object v6

    .line 24
    invoke-virtual {v6}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 25
    .line 26
    .line 27
    move-result-object v7

    .line 28
    invoke-virtual {v7}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 29
    .line 30
    .line 31
    if-ne v0, p1, :cond_1

    .line 32
    .line 33
    const/high16 v7, 0x3f800000    # 1.0f

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/4 v7, 0x0

    .line 37
    :goto_1
    invoke-virtual {v6, v7}, Landroid/view/View;->setAlpha(F)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v6, v3}, Landroid/view/View;->setTranslationX(F)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v6, v4}, Landroid/view/View;->setScaleX(F)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v6, v4}, Landroid/view/View;->setScaleY(F)V

    .line 47
    .line 48
    .line 49
    if-ne v0, p1, :cond_2

    .line 50
    .line 51
    const/4 v7, 0x0

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v7, 0x8

    .line 54
    .line 55
    :goto_2
    invoke-virtual {v6, v7}, Landroid/view/View;->setVisibility(I)V

    .line 56
    .line 57
    .line 58
    add-int/lit8 v0, v0, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    iget-object p1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->k0:Landroid/widget/ScrollView;

    .line 62
    .line 63
    invoke-virtual {p1, v5, v5}, Landroid/widget/ScrollView;->scrollTo(II)V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->k0:Landroid/widget/ScrollView;

    .line 67
    .line 68
    new-instance v0, Lcom/anagh/openliquid/themestudio/k;

    .line 69
    .line 70
    const/4 v1, 0x2

    .line 71
    invoke-direct {v0, p0, v1}, Lcom/anagh/openliquid/themestudio/k;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_4
    if-le p1, v0, :cond_5

    .line 79
    .line 80
    const/high16 v6, 0x3f800000    # 1.0f

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_5
    const/high16 v6, -0x40800000    # -1.0f

    .line 84
    .line 85
    :goto_3
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    invoke-virtual {v7}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    iget v7, v7, Landroid/util/DisplayMetrics;->density:F

    .line 94
    .line 95
    const/high16 v8, 0x41b00000    # 22.0f

    .line 96
    .line 97
    mul-float v7, v7, v8

    .line 98
    .line 99
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->H(I)Landroid/widget/LinearLayout;

    .line 100
    .line 101
    .line 102
    move-result-object v8

    .line 103
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->H(I)Landroid/widget/LinearLayout;

    .line 104
    .line 105
    .line 106
    move-result-object v9

    .line 107
    const/4 v10, 0x0

    .line 108
    :goto_4
    if-ge v10, v2, :cond_7

    .line 109
    .line 110
    if-eq v10, p1, :cond_6

    .line 111
    .line 112
    if-eq v10, v0, :cond_6

    .line 113
    .line 114
    invoke-virtual {p0, v10}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->H(I)Landroid/widget/LinearLayout;

    .line 115
    .line 116
    .line 117
    move-result-object v11

    .line 118
    invoke-virtual {v11}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 119
    .line 120
    .line 121
    move-result-object v12

    .line 122
    invoke-virtual {v12}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v11, v1}, Landroid/view/View;->setVisibility(I)V

    .line 126
    .line 127
    .line 128
    :cond_6
    add-int/lit8 v10, v10, 0x1

    .line 129
    .line 130
    goto :goto_4

    .line 131
    :cond_7
    invoke-virtual {v8}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v8}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    invoke-virtual {p1, v3}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    neg-float v1, v6

    .line 147
    mul-float v1, v1, v7

    .line 148
    .line 149
    const v2, 0x3f0ccccd    # 0.55f

    .line 150
    .line 151
    .line 152
    mul-float v1, v1, v2

    .line 153
    .line 154
    invoke-virtual {p1, v1}, Landroid/view/ViewPropertyAnimator;->translationX(F)Landroid/view/ViewPropertyAnimator;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    const-wide/16 v1, 0x96

    .line 159
    .line 160
    invoke-virtual {p1, v1, v2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    new-instance v1, Landroid/view/animation/DecelerateInterpolator;

    .line 165
    .line 166
    const/high16 v2, 0x40000000    # 2.0f

    .line 167
    .line 168
    invoke-direct {v1, v2}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p1, v1}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    new-instance v1, Lcom/anagh/openliquid/internal/leftpage/widgets/B;

    .line 176
    .line 177
    const/4 v2, 0x3

    .line 178
    invoke-direct {v1, p0, v0, v8, v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/B;-><init>(Ljava/lang/Object;ILjava/lang/Object;I)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {p1, v1}, Landroid/view/ViewPropertyAnimator;->withEndAction(Ljava/lang/Runnable;)Landroid/view/ViewPropertyAnimator;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v9}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v9, v5}, Landroid/view/View;->setVisibility(I)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v9, v3}, Landroid/view/View;->setAlpha(F)V

    .line 199
    .line 200
    .line 201
    mul-float v6, v6, v7

    .line 202
    .line 203
    invoke-virtual {v9, v6}, Landroid/view/View;->setTranslationX(F)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v9}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    invoke-virtual {p1, v4}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    invoke-virtual {p1, v3}, Landroid/view/ViewPropertyAnimator;->translationX(F)Landroid/view/ViewPropertyAnimator;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    const-wide/16 v0, 0xf0

    .line 219
    .line 220
    invoke-virtual {p1, v0, v1}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 225
    .line 226
    const v1, 0x400ccccd    # 2.2f

    .line 227
    .line 228
    .line 229
    invoke-direct {v0, v1}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    new-instance v0, LD3/k;

    .line 237
    .line 238
    const/4 v1, 0x5

    .line 239
    invoke-direct {v0, v1, p0}, LD3/k;-><init>(ILjava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->setUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)Landroid/view/ViewPropertyAnimator;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    new-instance v0, LB3/t;

    .line 247
    .line 248
    const/16 v1, 0x11

    .line 249
    .line 250
    invoke-direct {v0, v1, p0, v9}, LB3/t;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->withEndAction(Ljava/lang/Runnable;)Landroid/view/ViewPropertyAnimator;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 258
    .line 259
    .line 260
    iget-object p1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->k0:Landroid/widget/ScrollView;

    .line 261
    .line 262
    invoke-virtual {p1}, Landroid/view/View;->getScrollY()I

    .line 263
    .line 264
    .line 265
    move-result p1

    .line 266
    if-eqz p1, :cond_8

    .line 267
    .line 268
    iget-object p1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->k0:Landroid/widget/ScrollView;

    .line 269
    .line 270
    invoke-virtual {p1, v5, v5}, Landroid/widget/ScrollView;->smoothScrollTo(II)V

    .line 271
    .line 272
    .line 273
    :cond_8
    iget-object p1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->k0:Landroid/widget/ScrollView;

    .line 274
    .line 275
    new-instance v0, Lcom/anagh/openliquid/themestudio/k;

    .line 276
    .line 277
    const/4 v1, 0x2

    .line 278
    invoke-direct {v0, p0, v1}, Lcom/anagh/openliquid/themestudio/k;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;I)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 282
    .line 283
    .line 284
    return-void
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
.end method

.method public final N(Landroid/graphics/Bitmap;Z)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->c0:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->b0:Landroid/graphics/Bitmap;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    if-eqz p2, :cond_1

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    if-nez p2, :cond_1

    .line 17
    .line 18
    iput-object v1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->c0:Landroid/graphics/Bitmap;

    .line 19
    .line 20
    iput-object p1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->b0:Landroid/graphics/Bitmap;

    .line 21
    .line 22
    iget-boolean p2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->V:Z

    .line 23
    .line 24
    const-wide/16 v5, 0x104

    .line 25
    .line 26
    if-eqz p2, :cond_0

    .line 27
    .line 28
    iget-object p2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->e0:Landroid/widget/ImageView;

    .line 29
    .line 30
    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 31
    .line 32
    .line 33
    iget-object p2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->f0:Landroid/widget/ImageView;

    .line 34
    .line 35
    invoke-virtual {p2}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-virtual {p2}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 40
    .line 41
    .line 42
    iget-object p2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->f0:Landroid/widget/ImageView;

    .line 43
    .line 44
    invoke-virtual {p2}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {p2, v3}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-virtual {p2, v5, v6}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    new-instance v3, Lcom/anagh/openliquid/themestudio/k;

    .line 57
    .line 58
    const/4 v5, 0x4

    .line 59
    invoke-direct {v3, p0, v5}, Lcom/anagh/openliquid/themestudio/k;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;I)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2, v3}, Landroid/view/ViewPropertyAnimator;->withEndAction(Ljava/lang/Runnable;)Landroid/view/ViewPropertyAnimator;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    invoke-virtual {p2}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 67
    .line 68
    .line 69
    iput-boolean v4, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->V:Z

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_0
    iget-object p2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->f0:Landroid/widget/ImageView;

    .line 73
    .line 74
    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 75
    .line 76
    .line 77
    iget-object p2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->f0:Landroid/widget/ImageView;

    .line 78
    .line 79
    invoke-virtual {p2, v3}, Landroid/view/View;->setAlpha(F)V

    .line 80
    .line 81
    .line 82
    iget-object p2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->f0:Landroid/widget/ImageView;

    .line 83
    .line 84
    invoke-virtual {p2}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    invoke-virtual {p2}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 89
    .line 90
    .line 91
    iget-object p2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->f0:Landroid/widget/ImageView;

    .line 92
    .line 93
    invoke-virtual {p2}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    const/high16 v3, 0x3f800000    # 1.0f

    .line 98
    .line 99
    invoke-virtual {p2, v3}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    invoke-virtual {p2, v5, v6}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 104
    .line 105
    .line 106
    move-result-object p2

    .line 107
    new-instance v3, Lcom/anagh/openliquid/themestudio/k;

    .line 108
    .line 109
    const/4 v5, 0x5

    .line 110
    invoke-direct {v3, p0, v5}, Lcom/anagh/openliquid/themestudio/k;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;I)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p2, v3}, Landroid/view/ViewPropertyAnimator;->withEndAction(Ljava/lang/Runnable;)Landroid/view/ViewPropertyAnimator;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    invoke-virtual {p2}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 118
    .line 119
    .line 120
    iput-boolean v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->V:Z

    .line 121
    .line 122
    :goto_0
    if-eqz v0, :cond_3

    .line 123
    .line 124
    if-eq v0, v1, :cond_3

    .line 125
    .line 126
    if-eq v0, p1, :cond_3

    .line 127
    .line 128
    invoke-static {v0}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L(Landroid/graphics/Bitmap;)V

    .line 129
    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_1
    iput-object p1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->b0:Landroid/graphics/Bitmap;

    .line 133
    .line 134
    const/4 p2, 0x0

    .line 135
    iput-object p2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->c0:Landroid/graphics/Bitmap;

    .line 136
    .line 137
    iget-object v5, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->f0:Landroid/widget/ImageView;

    .line 138
    .line 139
    invoke-virtual {v5}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 140
    .line 141
    .line 142
    move-result-object v5

    .line 143
    invoke-virtual {v5}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 144
    .line 145
    .line 146
    iget-object v5, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->f0:Landroid/widget/ImageView;

    .line 147
    .line 148
    invoke-virtual {v5, v3}, Landroid/view/View;->setAlpha(F)V

    .line 149
    .line 150
    .line 151
    iget-object v3, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->f0:Landroid/widget/ImageView;

    .line 152
    .line 153
    invoke-virtual {v3, p2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 154
    .line 155
    .line 156
    iput-boolean v4, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->V:Z

    .line 157
    .line 158
    iget-object p2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->e0:Landroid/widget/ImageView;

    .line 159
    .line 160
    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 161
    .line 162
    .line 163
    if-eqz v0, :cond_2

    .line 164
    .line 165
    if-eq v0, p1, :cond_2

    .line 166
    .line 167
    invoke-static {v0}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L(Landroid/graphics/Bitmap;)V

    .line 168
    .line 169
    .line 170
    :cond_2
    if-eqz v1, :cond_3

    .line 171
    .line 172
    if-eq v1, p1, :cond_3

    .line 173
    .line 174
    if-eq v1, v0, :cond_3

    .line 175
    .line 176
    invoke-static {v1}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L(Landroid/graphics/Bitmap;)V

    .line 177
    .line 178
    .line 179
    :cond_3
    :goto_1
    iget-object p2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->I:Lm3/e;

    .line 180
    .line 181
    if-eqz p2, :cond_5

    .line 182
    .line 183
    iget-object p2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->m0:Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;

    .line 184
    .line 185
    invoke-virtual {p2}, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->getRealWidthPx()I

    .line 186
    .line 187
    .line 188
    move-result p2

    .line 189
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->m0:Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;

    .line 190
    .line 191
    invoke-virtual {v0}, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->getRealHeightPx()I

    .line 192
    .line 193
    .line 194
    move-result v0

    .line 195
    iget-object v1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->e0:Landroid/widget/ImageView;

    .line 196
    .line 197
    if-eqz v1, :cond_4

    .line 198
    .line 199
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    if-lez v1, :cond_4

    .line 204
    .line 205
    iget-object v1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->e0:Landroid/widget/ImageView;

    .line 206
    .line 207
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 208
    .line 209
    .line 210
    move-result v1

    .line 211
    if-lez v1, :cond_4

    .line 212
    .line 213
    const/4 p2, 0x2

    .line 214
    new-array p2, p2, [I

    .line 215
    .line 216
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->e0:Landroid/widget/ImageView;

    .line 217
    .line 218
    invoke-virtual {v0, p2}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 219
    .line 220
    .line 221
    aget v4, p2, v4

    .line 222
    .line 223
    aget p2, p2, v2

    .line 224
    .line 225
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->e0:Landroid/widget/ImageView;

    .line 226
    .line 227
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 228
    .line 229
    .line 230
    move-result v0

    .line 231
    iget-object v1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->e0:Landroid/widget/ImageView;

    .line 232
    .line 233
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 234
    .line 235
    .line 236
    move-result v1

    .line 237
    move v8, p2

    .line 238
    move v9, v0

    .line 239
    move v10, v1

    .line 240
    move v7, v4

    .line 241
    goto :goto_2

    .line 242
    :cond_4
    move v9, p2

    .line 243
    move v10, v0

    .line 244
    const/4 v7, 0x0

    .line 245
    const/4 v8, 0x0

    .line 246
    :goto_2
    iget-object v5, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->I:Lm3/e;

    .line 247
    .line 248
    move-object v6, p1

    .line 249
    invoke-virtual/range {v5 .. v10}, Lm3/e;->f(Landroid/graphics/Bitmap;IIII)V

    .line 250
    .line 251
    .line 252
    :cond_5
    return-void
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
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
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
.end method

.method public final O()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->t0:LQ3/n;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LQ3/n;->b(LP3/n;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->u0:LQ3/g;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, LQ3/g;->b(LP3/n;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->v0:LQ3/e;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, LQ3/e;->c(LP3/n;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->w0:LQ3/k;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, LQ3/k;->b(LP3/n;)V

    .line 27
    .line 28
    .line 29
    return-void
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final P()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->A0:Lw3/C;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-boolean v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->B0:Z

    .line 7
    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    iget-boolean v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->N:Z

    .line 11
    .line 12
    if-nez v0, :cond_2

    .line 13
    .line 14
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    iget v1, v0, LP3/n;->u:I

    .line 19
    .line 20
    if-nez v1, :cond_2

    .line 21
    .line 22
    iget-boolean v1, v0, LP3/n;->z:Z

    .line 23
    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    iget-object v1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->A0:Lw3/C;

    .line 27
    .line 28
    iget-boolean v2, v1, Lw3/C;->f:Z

    .line 29
    .line 30
    if-nez v2, :cond_1

    .line 31
    .line 32
    iget v0, v0, LP3/n;->y:I

    .line 33
    .line 34
    int-to-float v0, v0

    .line 35
    invoke-static {v0}, Lw3/C;->c(F)F

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iput v0, v1, Lw3/C;->h:F

    .line 40
    .line 41
    const/4 v0, 0x1

    .line 42
    iput-boolean v0, v1, Lw3/C;->g:Z

    .line 43
    .line 44
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->A0:Lw3/C;

    .line 45
    .line 46
    invoke-virtual {v0}, Lw3/C;->e()V

    .line 47
    .line 48
    .line 49
    :cond_1
    :goto_0
    return-void

    .line 50
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->A0:Lw3/C;

    .line 51
    .line 52
    invoke-virtual {v0}, Lw3/C;->f()V

    .line 53
    .line 54
    .line 55
    return-void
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

.method public final R()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->j0:Lcom/anagh/openliquid/themestudio/ui/LiquidTabPillBar;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/themestudio/ui/LiquidTabPillBar;->getSelectedTab()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->t0:LQ3/n;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v0, v1, LQ3/n;->e:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/bumptech/glide/e;->W(Ljava/util/ArrayList;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    const/4 v1, 0x1

    .line 20
    if-ne v0, v1, :cond_1

    .line 21
    .line 22
    iget-object v1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->u0:LQ3/g;

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    iget-object v0, v1, LQ3/g;->d:Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-static {v0}, Lcom/bumptech/glide/e;->W(Ljava/util/ArrayList;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    const/4 v1, 0x2

    .line 33
    if-ne v0, v1, :cond_2

    .line 34
    .line 35
    iget-object v1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->v0:LQ3/e;

    .line 36
    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    invoke-virtual {v1}, LQ3/e;->f()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_2
    const/4 v1, 0x3

    .line 44
    if-ne v0, v1, :cond_3

    .line 45
    .line 46
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->w0:LQ3/k;

    .line 47
    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    iget-object v0, v0, LQ3/k;->c:Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-static {v0}, Lcom/bumptech/glide/e;->W(Ljava/util/ArrayList;)V

    .line 53
    .line 54
    .line 55
    :cond_3
    return-void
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

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v7, 0x5

    .line 4
    const/4 v8, 0x2

    .line 5
    const/4 v9, 0x3

    .line 6
    const/4 v10, 0x1

    .line 7
    invoke-super/range {p0 .. p1}, Landroidx/fragment/app/FragmentActivity;->onCreate(Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const/4 v11, 0x0

    .line 15
    invoke-static {v2, v11}, Landroid/support/v4/media/session/i;->G(Landroid/view/Window;Z)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {v3}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    new-instance v4, Lf5/h;

    .line 31
    .line 32
    invoke-direct {v4, v3}, Lf5/h;-><init>(Landroid/view/View;)V

    .line 33
    .line 34
    .line 35
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 36
    .line 37
    const/16 v5, 0x23

    .line 38
    .line 39
    if-lt v3, v5, :cond_0

    .line 40
    .line 41
    new-instance v3, LO/t0;

    .line 42
    .line 43
    invoke-direct {v3, v2, v4, v10}, LO/q0;-><init>(Landroid/view/Window;Lf5/h;I)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/16 v5, 0x1e

    .line 48
    .line 49
    if-lt v3, v5, :cond_1

    .line 50
    .line 51
    new-instance v3, LO/q0;

    .line 52
    .line 53
    invoke-direct {v3, v2, v4, v10}, LO/q0;-><init>(Landroid/view/Window;Lf5/h;I)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    const/16 v5, 0x1a

    .line 58
    .line 59
    if-lt v3, v5, :cond_2

    .line 60
    .line 61
    new-instance v3, LO/s0;

    .line 62
    .line 63
    invoke-direct {v3, v2, v4, v11}, LO/q0;-><init>(Landroid/view/Window;Lf5/h;I)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    const/16 v5, 0x17

    .line 68
    .line 69
    if-lt v3, v5, :cond_3

    .line 70
    .line 71
    new-instance v3, LO/r0;

    .line 72
    .line 73
    invoke-direct {v3, v2, v4, v11}, LO/q0;-><init>(Landroid/view/Window;Lf5/h;I)V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_3
    new-instance v3, LO/q0;

    .line 78
    .line 79
    invoke-direct {v3, v2, v4, v11}, LO/q0;-><init>(Landroid/view/Window;Lf5/h;I)V

    .line 80
    .line 81
    .line 82
    :goto_0
    invoke-virtual {v3, v11}, Lc2/a;->Z(Z)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3, v11}, Lc2/a;->Y(Z)V

    .line 86
    .line 87
    .line 88
    const v2, 0x7f0d002a

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1, v2}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 92
    .line 93
    .line 94
    invoke-static {v1}, LP3/k;->d(Landroid/content/Context;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    invoke-static {v2}, Lw3/P;->h(Landroid/content/Context;)V

    .line 102
    .line 103
    .line 104
    invoke-static {v2}, Le5/b;->x(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    invoke-static {v2}, Lw3/M;->l(Landroid/content/Context;)V

    .line 109
    .line 110
    .line 111
    invoke-static {v2}, Lcom/anagh/openliquid/internal/ioslauncher/j;->d(Landroid/content/Context;)V

    .line 112
    .line 113
    .line 114
    new-instance v4, LP3/n;

    .line 115
    .line 116
    invoke-direct {v4}, LP3/n;-><init>()V

    .line 117
    .line 118
    .line 119
    const-string v5, "ts_active_theme_id"

    .line 120
    .line 121
    const-string v12, ""

    .line 122
    .line 123
    invoke-interface {v3, v5, v12}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    const-string v13, "ts_wallpaper_preset_id"

    .line 128
    .line 129
    const-string v14, "sunset_liquid"

    .line 130
    .line 131
    invoke-interface {v3, v13, v14}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v13

    .line 135
    if-eqz v5, :cond_4

    .line 136
    .line 137
    move-object v12, v5

    .line 138
    :cond_4
    iput-object v12, v4, LP3/n;->b:Ljava/lang/String;

    .line 139
    .line 140
    if-eqz v13, :cond_5

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_5
    move-object v13, v14

    .line 144
    :goto_1
    iput-object v13, v4, LP3/n;->c:Ljava/lang/String;

    .line 145
    .line 146
    const-string v5, "ts_custom_wallpaper_uri"

    .line 147
    .line 148
    const/4 v12, 0x0

    .line 149
    invoke-interface {v3, v5, v12}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    iput-object v5, v4, LP3/n;->d:Ljava/lang/String;

    .line 154
    .line 155
    iput-boolean v11, v4, LP3/n;->e:Z

    .line 156
    .line 157
    sget v5, Lw3/M;->o:I

    .line 158
    .line 159
    invoke-static {v5, v11, v9}, LP3/n;->b(III)I

    .line 160
    .line 161
    .line 162
    move-result v5

    .line 163
    iput v5, v4, LP3/n;->f:I

    .line 164
    .line 165
    sget-boolean v5, Lw3/M;->p:Z

    .line 166
    .line 167
    iput-boolean v5, v4, LP3/n;->g:Z

    .line 168
    .line 169
    sget v5, Lw3/M;->r:I

    .line 170
    .line 171
    iput v5, v4, LP3/n;->h:I

    .line 172
    .line 173
    sget v5, Lw3/M;->v:I

    .line 174
    .line 175
    iput v5, v4, LP3/n;->i:I

    .line 176
    .line 177
    sget v5, Lw3/M;->w:I

    .line 178
    .line 179
    iput v5, v4, LP3/n;->j:I

    .line 180
    .line 181
    const-string v5, "preference_blur_radius_percent"

    .line 182
    .line 183
    const/16 v13, 0x46

    .line 184
    .line 185
    invoke-interface {v3, v5, v13}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 186
    .line 187
    .line 188
    move-result v5

    .line 189
    const/16 v13, 0x64

    .line 190
    .line 191
    invoke-static {v5, v11, v13}, LP3/n;->b(III)I

    .line 192
    .line 193
    .line 194
    move-result v5

    .line 195
    iput v5, v4, LP3/n;->k:I

    .line 196
    .line 197
    const-string v5, "preference_icon_corner_radius_percent"

    .line 198
    .line 199
    invoke-interface {v3, v5}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 200
    .line 201
    .line 202
    move-result v15

    .line 203
    const/16 v6, 0x2d

    .line 204
    .line 205
    if-eqz v15, :cond_6

    .line 206
    .line 207
    invoke-interface {v3, v5, v6}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 208
    .line 209
    .line 210
    move-result v5

    .line 211
    goto :goto_2

    .line 212
    :cond_6
    sget v5, Lcom/anagh/openliquid/internal/ioslauncher/j;->d:I

    .line 213
    .line 214
    :goto_2
    invoke-static {v5, v11, v13}, LP3/n;->b(III)I

    .line 215
    .line 216
    .line 217
    move-result v5

    .line 218
    iput v5, v4, LP3/n;->l:I

    .line 219
    .line 220
    const-string v5, "preference_glass_overlay_color"

    .line 221
    .line 222
    const/4 v15, -0x1

    .line 223
    invoke-interface {v3, v5, v15}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 224
    .line 225
    .line 226
    move-result v5

    .line 227
    const/high16 v16, -0x1000000

    .line 228
    .line 229
    or-int v5, v5, v16

    .line 230
    .line 231
    iput v5, v4, LP3/n;->m:I

    .line 232
    .line 233
    const-string v5, "preference_glass_overlay_alpha"

    .line 234
    .line 235
    invoke-interface {v3, v5, v11}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 236
    .line 237
    .line 238
    move-result v5

    .line 239
    invoke-static {v5, v11, v13}, LP3/n;->b(III)I

    .line 240
    .line 241
    .line 242
    move-result v5

    .line 243
    iput v5, v4, LP3/n;->n:I

    .line 244
    .line 245
    const-string v5, "preference_icon_seasonal_overlay"

    .line 246
    .line 247
    invoke-interface {v3, v5, v11}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 248
    .line 249
    .line 250
    move-result v5

    .line 251
    const/16 v0, 0x8

    .line 252
    .line 253
    invoke-static {v5, v11, v0}, LP3/n;->b(III)I

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    iput v0, v4, LP3/n;->o:I

    .line 258
    .line 259
    const-string v0, "icon_padding_edge_progress"

    .line 260
    .line 261
    invoke-interface {v3, v0, v15}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 262
    .line 263
    .line 264
    move-result v0

    .line 265
    const/16 v5, 0x50

    .line 266
    .line 267
    if-ltz v0, :cond_8

    .line 268
    .line 269
    const/16 v12, 0x14

    .line 270
    .line 271
    invoke-static {v0, v11, v12}, Lw3/j0;->e(III)I

    .line 272
    .line 273
    .line 274
    move-result v0

    .line 275
    const/high16 v17, 0x41200000    # 10.0f

    .line 276
    .line 277
    const/16 v12, 0xa

    .line 278
    .line 279
    if-gt v0, v12, :cond_7

    .line 280
    .line 281
    int-to-float v0, v0

    .line 282
    div-float v0, v0, v17

    .line 283
    .line 284
    const/high16 v12, 0x41a00000    # 20.0f

    .line 285
    .line 286
    mul-float v0, v0, v12

    .line 287
    .line 288
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 289
    .line 290
    .line 291
    move-result v0

    .line 292
    add-int/2addr v0, v5

    .line 293
    invoke-static {v0, v5, v13}, Lw3/j0;->e(III)I

    .line 294
    .line 295
    .line 296
    move-result v0

    .line 297
    goto :goto_3

    .line 298
    :cond_7
    sub-int/2addr v0, v12

    .line 299
    int-to-float v0, v0

    .line 300
    div-float v0, v0, v17

    .line 301
    .line 302
    const/high16 v12, 0x41f00000    # 30.0f

    .line 303
    .line 304
    mul-float v0, v0, v12

    .line 305
    .line 306
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 307
    .line 308
    .line 309
    move-result v0

    .line 310
    add-int/2addr v0, v13

    .line 311
    const/16 v12, 0x82

    .line 312
    .line 313
    invoke-static {v0, v13, v12}, Lw3/j0;->e(III)I

    .line 314
    .line 315
    .line 316
    move-result v0

    .line 317
    goto :goto_3

    .line 318
    :cond_8
    const/16 v0, 0x64

    .line 319
    .line 320
    :goto_3
    iput v0, v4, LP3/n;->p:I

    .line 321
    .line 322
    const-string v0, "preference_show_icon_labels"

    .line 323
    .line 324
    invoke-interface {v3, v0, v10}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 325
    .line 326
    .line 327
    move-result v0

    .line 328
    iput-boolean v0, v4, LP3/n;->q:Z

    .line 329
    .line 330
    const-string v0, "preference_label_size_percent"

    .line 331
    .line 332
    invoke-interface {v3, v0, v13}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 333
    .line 334
    .line 335
    move-result v0

    .line 336
    const/16 v12, 0x78

    .line 337
    .line 338
    invoke-static {v0, v5, v12}, LP3/n;->b(III)I

    .line 339
    .line 340
    .line 341
    move-result v0

    .line 342
    iput v0, v4, LP3/n;->r:I

    .line 343
    .line 344
    const-string v0, "preference_label_color_auto"

    .line 345
    .line 346
    invoke-interface {v3, v0, v10}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 347
    .line 348
    .line 349
    move-result v0

    .line 350
    iput-boolean v0, v4, LP3/n;->s:Z

    .line 351
    .line 352
    const-string v0, "preference_label_color"

    .line 353
    .line 354
    invoke-interface {v3, v0, v15}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 355
    .line 356
    .line 357
    move-result v0

    .line 358
    or-int v0, v0, v16

    .line 359
    .line 360
    iput v0, v4, LP3/n;->t:I

    .line 361
    .line 362
    const-string v0, "preference_liquid_glass"

    .line 363
    .line 364
    invoke-interface {v3, v0}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 365
    .line 366
    .line 367
    move-result v5

    .line 368
    if-eqz v5, :cond_9

    .line 369
    .line 370
    invoke-interface {v3, v0, v11}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 371
    .line 372
    .line 373
    move-result v0

    .line 374
    goto :goto_4

    .line 375
    :cond_9
    invoke-static {v2}, Lcom/bumptech/glide/e;->L(Landroid/content/Context;)Z

    .line 376
    .line 377
    .line 378
    move-result v0

    .line 379
    :goto_4
    xor-int/lit8 v5, v0, 0x1

    .line 380
    .line 381
    const-string v12, "preference_glass_style"

    .line 382
    .line 383
    invoke-interface {v3, v12}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 384
    .line 385
    .line 386
    move-result v16

    .line 387
    if-eqz v16, :cond_a

    .line 388
    .line 389
    invoke-interface {v3, v12, v5}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 390
    .line 391
    .line 392
    move-result v5

    .line 393
    :cond_a
    invoke-static {v5, v11, v8}, LP3/n;->b(III)I

    .line 394
    .line 395
    .line 396
    move-result v5

    .line 397
    iput v5, v4, LP3/n;->u:I

    .line 398
    .line 399
    if-nez v0, :cond_b

    .line 400
    .line 401
    if-nez v5, :cond_b

    .line 402
    .line 403
    iput v10, v4, LP3/n;->u:I

    .line 404
    .line 405
    :cond_b
    iget v0, v4, LP3/n;->u:I

    .line 406
    .line 407
    if-eqz v0, :cond_c

    .line 408
    .line 409
    iget v0, v4, LP3/n;->f:I

    .line 410
    .line 411
    if-ne v0, v9, :cond_c

    .line 412
    .line 413
    iput v10, v4, LP3/n;->f:I

    .line 414
    .line 415
    :cond_c
    const-string v0, "preference_liquid_glass_progress"

    .line 416
    .line 417
    invoke-interface {v3, v0, v11}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 418
    .line 419
    .line 420
    move-result v0

    .line 421
    invoke-static {v0, v11, v13}, LP3/n;->b(III)I

    .line 422
    .line 423
    .line 424
    move-result v0

    .line 425
    iput v0, v4, LP3/n;->v:I

    .line 426
    .line 427
    const-string v0, "preference_glass_refraction_height"

    .line 428
    .line 429
    const/16 v5, 0x32

    .line 430
    .line 431
    invoke-interface {v3, v0, v5}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 432
    .line 433
    .line 434
    move-result v0

    .line 435
    invoke-static {v0, v11, v13}, LP3/n;->b(III)I

    .line 436
    .line 437
    .line 438
    move-result v0

    .line 439
    iput v0, v4, LP3/n;->w:I

    .line 440
    .line 441
    const-string v0, "preference_glass_refraction"

    .line 442
    .line 443
    const/16 v5, 0x3e

    .line 444
    .line 445
    invoke-interface {v3, v0, v5}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 446
    .line 447
    .line 448
    move-result v0

    .line 449
    invoke-static {v0, v11, v13}, LP3/n;->b(III)I

    .line 450
    .line 451
    .line 452
    move-result v0

    .line 453
    iput v0, v4, LP3/n;->x:I

    .line 454
    .line 455
    const-string v0, "preference_glass_highlight_angle"

    .line 456
    .line 457
    invoke-interface {v3, v0, v6}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 458
    .line 459
    .line 460
    move-result v0

    .line 461
    const/16 v5, 0x168

    .line 462
    .line 463
    invoke-static {v0, v11, v5}, LP3/n;->b(III)I

    .line 464
    .line 465
    .line 466
    move-result v0

    .line 467
    iput v0, v4, LP3/n;->y:I

    .line 468
    .line 469
    const-string v0, "preference_glass_highlight_auto_sensor"

    .line 470
    .line 471
    invoke-interface {v3, v0, v11}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 472
    .line 473
    .line 474
    move-result v0

    .line 475
    iput-boolean v0, v4, LP3/n;->z:Z

    .line 476
    .line 477
    const-string v0, "use_grid_size"

    .line 478
    .line 479
    invoke-interface {v3, v0, v11}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 480
    .line 481
    .line 482
    move-result v0

    .line 483
    const/4 v5, 0x6

    .line 484
    if-eq v0, v5, :cond_e

    .line 485
    .line 486
    if-ne v0, v7, :cond_d

    .line 487
    .line 488
    goto :goto_5

    .line 489
    :cond_d
    invoke-static {v2}, Lcom/anagh/openliquid/internal/g1;->c(Landroid/content/Context;)I

    .line 490
    .line 491
    .line 492
    move-result v0

    .line 493
    iput v0, v4, LP3/n;->A:I

    .line 494
    .line 495
    goto :goto_6

    .line 496
    :cond_e
    :goto_5
    iput v0, v4, LP3/n;->A:I

    .line 497
    .line 498
    :goto_6
    const-string v0, "preference_dock_hidden"

    .line 499
    .line 500
    invoke-interface {v3, v0, v11}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 501
    .line 502
    .line 503
    move-result v0

    .line 504
    const-string v2, "iphone_8_style"

    .line 505
    .line 506
    invoke-interface {v3, v2, v11}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 507
    .line 508
    .line 509
    move-result v2

    .line 510
    if-eqz v0, :cond_f

    .line 511
    .line 512
    const/4 v0, 0x2

    .line 513
    goto :goto_7

    .line 514
    :cond_f
    if-eqz v2, :cond_10

    .line 515
    .line 516
    const/4 v0, 0x1

    .line 517
    goto :goto_7

    .line 518
    :cond_10
    const/4 v0, 0x0

    .line 519
    :goto_7
    iput v0, v4, LP3/n;->B:I

    .line 520
    .line 521
    const-string v0, "preference_apps_library_enabled"

    .line 522
    .line 523
    invoke-interface {v3, v0, v10}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 524
    .line 525
    .line 526
    move-result v0

    .line 527
    iput-boolean v0, v4, LP3/n;->C:Z

    .line 528
    .line 529
    const-string v0, "preference_widgets_page_enabled"

    .line 530
    .line 531
    invoke-interface {v3, v0, v10}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 532
    .line 533
    .line 534
    move-result v0

    .line 535
    iput-boolean v0, v4, LP3/n;->D:Z

    .line 536
    .line 537
    invoke-virtual {v4}, LP3/n;->d()V

    .line 538
    .line 539
    .line 540
    iput-object v4, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 541
    .line 542
    invoke-virtual {v4}, LP3/n;->c()LP3/n;

    .line 543
    .line 544
    .line 545
    move-result-object v0

    .line 546
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L:LP3/n;

    .line 547
    .line 548
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 549
    .line 550
    iget-object v0, v0, LP3/n;->b:Ljava/lang/String;

    .line 551
    .line 552
    invoke-static {v0}, LP3/g;->e(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 553
    .line 554
    .line 555
    move-result-object v0

    .line 556
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->M:Ljava/util/ArrayList;

    .line 557
    .line 558
    new-instance v0, Lm3/e;

    .line 559
    .line 560
    invoke-direct {v0, v10}, Lm3/e;-><init>(Z)V

    .line 561
    .line 562
    .line 563
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->I:Lm3/e;

    .line 564
    .line 565
    const v0, 0x7f0a0440

    .line 566
    .line 567
    .line 568
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 569
    .line 570
    .line 571
    move-result-object v0

    .line 572
    check-cast v0, Landroid/widget/ImageView;

    .line 573
    .line 574
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->e0:Landroid/widget/ImageView;

    .line 575
    .line 576
    const v0, 0x7f0a0441

    .line 577
    .line 578
    .line 579
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 580
    .line 581
    .line 582
    move-result-object v0

    .line 583
    check-cast v0, Landroid/widget/ImageView;

    .line 584
    .line 585
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->f0:Landroid/widget/ImageView;

    .line 586
    .line 587
    const v0, 0x7f0a0447

    .line 588
    .line 589
    .line 590
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 591
    .line 592
    .line 593
    move-result-object v0

    .line 594
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->g0:Landroid/view/View;

    .line 595
    .line 596
    const v0, 0x7f0a0444

    .line 597
    .line 598
    .line 599
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 600
    .line 601
    .line 602
    move-result-object v0

    .line 603
    check-cast v0, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 604
    .line 605
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->h0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 606
    .line 607
    const v0, 0x7f0a0446

    .line 608
    .line 609
    .line 610
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 611
    .line 612
    .line 613
    move-result-object v0

    .line 614
    check-cast v0, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 615
    .line 616
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->i0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 617
    .line 618
    const v0, 0x7f0a044f

    .line 619
    .line 620
    .line 621
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 622
    .line 623
    .line 624
    move-result-object v0

    .line 625
    check-cast v0, Lcom/anagh/openliquid/themestudio/ui/LiquidTabPillBar;

    .line 626
    .line 627
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->j0:Lcom/anagh/openliquid/themestudio/ui/LiquidTabPillBar;

    .line 628
    .line 629
    const v0, 0x7f0a0448

    .line 630
    .line 631
    .line 632
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 633
    .line 634
    .line 635
    move-result-object v0

    .line 636
    check-cast v0, Landroid/widget/ScrollView;

    .line 637
    .line 638
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->k0:Landroid/widget/ScrollView;

    .line 639
    .line 640
    const v0, 0x7f0a0450

    .line 641
    .line 642
    .line 643
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 644
    .line 645
    .line 646
    move-result-object v0

    .line 647
    check-cast v0, Landroid/widget/FrameLayout;

    .line 648
    .line 649
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->l0:Landroid/widget/FrameLayout;

    .line 650
    .line 651
    const v0, 0x7f0a0449

    .line 652
    .line 653
    .line 654
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 655
    .line 656
    .line 657
    move-result-object v0

    .line 658
    check-cast v0, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;

    .line 659
    .line 660
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->m0:Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;

    .line 661
    .line 662
    const v0, 0x7f0a044c

    .line 663
    .line 664
    .line 665
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 666
    .line 667
    .line 668
    move-result-object v0

    .line 669
    check-cast v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;

    .line 670
    .line 671
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->n0:Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;

    .line 672
    .line 673
    const v0, 0x7f0a044a

    .line 674
    .line 675
    .line 676
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 677
    .line 678
    .line 679
    move-result-object v0

    .line 680
    check-cast v0, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 681
    .line 682
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->o0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 683
    .line 684
    const v0, 0x7f0a0445

    .line 685
    .line 686
    .line 687
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 688
    .line 689
    .line 690
    move-result-object v0

    .line 691
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->p0:Landroid/view/View;

    .line 692
    .line 693
    const v0, 0x7f0a044b

    .line 694
    .line 695
    .line 696
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 697
    .line 698
    .line 699
    move-result-object v0

    .line 700
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 701
    .line 702
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->q0:Landroidx/recyclerview/widget/RecyclerView;

    .line 703
    .line 704
    const v0, 0x7f0a0442

    .line 705
    .line 706
    .line 707
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 708
    .line 709
    .line 710
    move-result-object v0

    .line 711
    check-cast v0, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 712
    .line 713
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->r0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 714
    .line 715
    const v0, 0x7f0a0443

    .line 716
    .line 717
    .line 718
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 719
    .line 720
    .line 721
    move-result-object v0

    .line 722
    check-cast v0, Landroid/widget/TextView;

    .line 723
    .line 724
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->s0:Landroid/widget/TextView;

    .line 725
    .line 726
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->m0:Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;

    .line 727
    .line 728
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 729
    .line 730
    .line 731
    move-result-object v2

    .line 732
    instance-of v3, v2, Landroidx/constraintlayout/widget/d;

    .line 733
    .line 734
    if-eqz v3, :cond_11

    .line 735
    .line 736
    check-cast v2, Landroidx/constraintlayout/widget/d;

    .line 737
    .line 738
    new-instance v3, Ljava/lang/StringBuilder;

    .line 739
    .line 740
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 741
    .line 742
    .line 743
    iget v4, v0, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->D:I

    .line 744
    .line 745
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 746
    .line 747
    .line 748
    const-string v4, ":"

    .line 749
    .line 750
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 751
    .line 752
    .line 753
    iget v4, v0, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->E:I

    .line 754
    .line 755
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 756
    .line 757
    .line 758
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 759
    .line 760
    .line 761
    move-result-object v3

    .line 762
    iget-object v4, v2, Landroidx/constraintlayout/widget/d;->G:Ljava/lang/String;

    .line 763
    .line 764
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 765
    .line 766
    .line 767
    move-result v4

    .line 768
    if-nez v4, :cond_11

    .line 769
    .line 770
    iput-object v3, v2, Landroidx/constraintlayout/widget/d;->G:Ljava/lang/String;

    .line 771
    .line 772
    invoke-virtual {v0, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 773
    .line 774
    .line 775
    :cond_11
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->m0:Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;

    .line 776
    .line 777
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->n0:Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;

    .line 778
    .line 779
    iput-object v2, v0, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->P:Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;

    .line 780
    .line 781
    invoke-virtual {v2, v10}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->setExternalDockGlassEnabled(Z)V

    .line 782
    .line 783
    .line 784
    iget-object v2, v0, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->N:Lm3/e;

    .line 785
    .line 786
    if-nez v2, :cond_12

    .line 787
    .line 788
    new-instance v2, Lm3/e;

    .line 789
    .line 790
    invoke-direct {v2, v10}, Lm3/e;-><init>(Z)V

    .line 791
    .line 792
    .line 793
    iput-object v2, v0, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->N:Lm3/e;

    .line 794
    .line 795
    :cond_12
    iget-object v2, v0, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->O:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 796
    .line 797
    const/4 v3, -0x2

    .line 798
    if-nez v2, :cond_13

    .line 799
    .line 800
    new-instance v2, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 801
    .line 802
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 803
    .line 804
    .line 805
    move-result-object v4

    .line 806
    const/4 v5, 0x0

    .line 807
    invoke-direct {v2, v4, v5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 808
    .line 809
    .line 810
    iput-object v2, v0, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->O:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 811
    .line 812
    invoke-virtual {v2, v10}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setIgnoreGlobalToggle(Z)V

    .line 813
    .line 814
    .line 815
    iget-object v2, v0, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->O:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 816
    .line 817
    invoke-virtual {v2, v11}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setApplyThemeOverlay(Z)V

    .line 818
    .line 819
    .line 820
    iget-object v2, v0, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->O:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 821
    .line 822
    iget-object v4, v0, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->N:Lm3/e;

    .line 823
    .line 824
    invoke-virtual {v2, v4}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 825
    .line 826
    .line 827
    iget-object v2, v0, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->O:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 828
    .line 829
    const v4, 0x3f733333    # 0.95f

    .line 830
    .line 831
    .line 832
    invoke-virtual {v2, v4}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setDepthEffect(F)V

    .line 833
    .line 834
    .line 835
    iget-object v2, v0, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->O:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 836
    .line 837
    const v4, 0x3ea3d70a    # 0.32f

    .line 838
    .line 839
    .line 840
    invoke-virtual {v2, v4}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setChromaticAberration(F)V

    .line 841
    .line 842
    .line 843
    iget-object v2, v0, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->O:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 844
    .line 845
    const v4, 0x3f666666    # 0.9f

    .line 846
    .line 847
    .line 848
    iget v5, v0, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->B:F

    .line 849
    .line 850
    mul-float v5, v5, v4

    .line 851
    .line 852
    const/high16 v4, 0x3f800000    # 1.0f

    .line 853
    .line 854
    invoke-static {v4, v5}, Ljava/lang/Math;->max(FF)F

    .line 855
    .line 856
    .line 857
    move-result v4

    .line 858
    invoke-virtual {v2, v4}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setStrokeWidthPx(F)V

    .line 859
    .line 860
    .line 861
    iget-object v2, v0, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->O:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 862
    .line 863
    sget-object v4, Lm3/o;->l:Lm3/o;

    .line 864
    .line 865
    invoke-virtual {v2, v4}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setHighlightBlendMode(Lm3/o;)V

    .line 866
    .line 867
    .line 868
    iget-object v2, v0, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->O:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 869
    .line 870
    sget-object v4, Lm3/p;->k:Lm3/p;

    .line 871
    .line 872
    invoke-virtual {v2, v4}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setHighlightStyle(Lm3/p;)V

    .line 873
    .line 874
    .line 875
    iget-object v2, v0, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->O:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 876
    .line 877
    invoke-virtual {v2, v10}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setGlassEnabled(Z)V

    .line 878
    .line 879
    .line 880
    iget-object v2, v0, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->O:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 881
    .line 882
    new-instance v4, Landroid/widget/FrameLayout$LayoutParams;

    .line 883
    .line 884
    invoke-direct {v4, v3, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 885
    .line 886
    .line 887
    invoke-virtual {v0, v2, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 888
    .line 889
    .line 890
    :cond_13
    invoke-virtual {v0}, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->e()V

    .line 891
    .line 892
    .line 893
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->h0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 894
    .line 895
    invoke-virtual {v0, v10}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;->setCircleMode(Z)V

    .line 896
    .line 897
    .line 898
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->h0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 899
    .line 900
    invoke-virtual {v0, v10}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;->setTactilePressEnabled(Z)V

    .line 901
    .line 902
    .line 903
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->h0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 904
    .line 905
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->I:Lm3/e;

    .line 906
    .line 907
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 908
    .line 909
    .line 910
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->i0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 911
    .line 912
    invoke-virtual {v0, v10}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;->setCircleMode(Z)V

    .line 913
    .line 914
    .line 915
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->i0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 916
    .line 917
    invoke-virtual {v0, v10}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;->setTactilePressEnabled(Z)V

    .line 918
    .line 919
    .line 920
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->i0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 921
    .line 922
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->I:Lm3/e;

    .line 923
    .line 924
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 925
    .line 926
    .line 927
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->j0:Lcom/anagh/openliquid/themestudio/ui/LiquidTabPillBar;

    .line 928
    .line 929
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->I:Lm3/e;

    .line 930
    .line 931
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 932
    .line 933
    .line 934
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->o0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 935
    .line 936
    invoke-virtual {v1}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 937
    .line 938
    .line 939
    move-result-object v2

    .line 940
    const v4, 0x7f07035b

    .line 941
    .line 942
    .line 943
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 944
    .line 945
    .line 946
    move-result v2

    .line 947
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;->setCornerRadiusPx(F)V

    .line 948
    .line 949
    .line 950
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->o0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 951
    .line 952
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->I:Lm3/e;

    .line 953
    .line 954
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 955
    .line 956
    .line 957
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->r0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 958
    .line 959
    invoke-virtual {v0, v10}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;->setPillMode(Z)V

    .line 960
    .line 961
    .line 962
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->r0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 963
    .line 964
    invoke-virtual {v0, v10}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;->setTactilePressEnabled(Z)V

    .line 965
    .line 966
    .line 967
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->r0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 968
    .line 969
    const v2, 0x3f4ccccd    # 0.8f

    .line 970
    .line 971
    .line 972
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;->setStrokeWidthDp(F)V

    .line 973
    .line 974
    .line 975
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->r0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 976
    .line 977
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->I:Lm3/e;

    .line 978
    .line 979
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 980
    .line 981
    .line 982
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->g0:Landroid/view/View;

    .line 983
    .line 984
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 985
    .line 986
    .line 987
    move-result v0

    .line 988
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->g0:Landroid/view/View;

    .line 989
    .line 990
    invoke-virtual {v2}, Landroid/view/View;->getPaddingRight()I

    .line 991
    .line 992
    .line 993
    move-result v2

    .line 994
    iget-object v4, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->g0:Landroid/view/View;

    .line 995
    .line 996
    new-instance v5, Lcom/anagh/openliquid/themestudio/j;

    .line 997
    .line 998
    invoke-direct {v5, v0, v2}, Lcom/anagh/openliquid/themestudio/j;-><init>(II)V

    .line 999
    .line 1000
    .line 1001
    sget-object v0, LO/S;->a:Ljava/util/WeakHashMap;

    .line 1002
    .line 1003
    invoke-static {v4, v5}, LO/I;->m(Landroid/view/View;LO/q;)V

    .line 1004
    .line 1005
    .line 1006
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->g0:Landroid/view/View;

    .line 1007
    .line 1008
    invoke-static {v0}, LO/G;->c(Landroid/view/View;)V

    .line 1009
    .line 1010
    .line 1011
    new-instance v0, LQ3/n;

    .line 1012
    .line 1013
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 1014
    .line 1015
    iget-object v4, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->I:Lm3/e;

    .line 1016
    .line 1017
    new-instance v5, Lcom/anagh/openliquid/themestudio/k;

    .line 1018
    .line 1019
    const/4 v6, 0x7

    .line 1020
    invoke-direct {v5, v1, v6}, Lcom/anagh/openliquid/themestudio/k;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;I)V

    .line 1021
    .line 1022
    .line 1023
    invoke-direct {v0, v1, v2, v4, v5}, LQ3/n;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;LP3/n;Lm3/e;Lcom/anagh/openliquid/themestudio/k;)V

    .line 1024
    .line 1025
    .line 1026
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->t0:LQ3/n;

    .line 1027
    .line 1028
    new-instance v0, LQ3/g;

    .line 1029
    .line 1030
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 1031
    .line 1032
    iget-object v4, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->I:Lm3/e;

    .line 1033
    .line 1034
    invoke-direct {v0, v1, v2, v4}, LQ3/g;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;LP3/n;Lm3/e;)V

    .line 1035
    .line 1036
    .line 1037
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->u0:LQ3/g;

    .line 1038
    .line 1039
    new-instance v0, LQ3/e;

    .line 1040
    .line 1041
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 1042
    .line 1043
    iget-object v4, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->I:Lm3/e;

    .line 1044
    .line 1045
    invoke-direct {v0, v1, v2, v4}, LQ3/e;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;LP3/n;Lm3/e;)V

    .line 1046
    .line 1047
    .line 1048
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->v0:LQ3/e;

    .line 1049
    .line 1050
    new-instance v0, LQ3/k;

    .line 1051
    .line 1052
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 1053
    .line 1054
    iget-object v4, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->I:Lm3/e;

    .line 1055
    .line 1056
    invoke-direct {v0, v1, v2, v4}, LQ3/k;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;LP3/n;Lm3/e;)V

    .line 1057
    .line 1058
    .line 1059
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->w0:LQ3/k;

    .line 1060
    .line 1061
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->l0:Landroid/widget/FrameLayout;

    .line 1062
    .line 1063
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->t0:LQ3/n;

    .line 1064
    .line 1065
    iget-object v2, v2, LQ3/n;->d:Landroid/widget/LinearLayout;

    .line 1066
    .line 1067
    new-instance v4, Landroid/widget/FrameLayout$LayoutParams;

    .line 1068
    .line 1069
    const/16 v5, 0x10

    .line 1070
    .line 1071
    invoke-direct {v4, v15, v3, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    .line 1072
    .line 1073
    .line 1074
    invoke-virtual {v0, v2, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 1075
    .line 1076
    .line 1077
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->l0:Landroid/widget/FrameLayout;

    .line 1078
    .line 1079
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->u0:LQ3/g;

    .line 1080
    .line 1081
    iget-object v2, v2, LQ3/g;->c:Landroid/widget/LinearLayout;

    .line 1082
    .line 1083
    new-instance v4, Landroid/widget/FrameLayout$LayoutParams;

    .line 1084
    .line 1085
    invoke-direct {v4, v15, v3, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    .line 1086
    .line 1087
    .line 1088
    invoke-virtual {v0, v2, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 1089
    .line 1090
    .line 1091
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->l0:Landroid/widget/FrameLayout;

    .line 1092
    .line 1093
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->v0:LQ3/e;

    .line 1094
    .line 1095
    iget-object v2, v2, LQ3/e;->c:Landroid/widget/LinearLayout;

    .line 1096
    .line 1097
    new-instance v4, Landroid/widget/FrameLayout$LayoutParams;

    .line 1098
    .line 1099
    invoke-direct {v4, v15, v3, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    .line 1100
    .line 1101
    .line 1102
    invoke-virtual {v0, v2, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 1103
    .line 1104
    .line 1105
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->l0:Landroid/widget/FrameLayout;

    .line 1106
    .line 1107
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->w0:LQ3/k;

    .line 1108
    .line 1109
    iget-object v2, v2, LQ3/k;->b:Landroid/widget/LinearLayout;

    .line 1110
    .line 1111
    new-instance v4, Landroid/widget/FrameLayout$LayoutParams;

    .line 1112
    .line 1113
    invoke-direct {v4, v15, v3, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    .line 1114
    .line 1115
    .line 1116
    invoke-virtual {v0, v2, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 1117
    .line 1118
    .line 1119
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->j0:Lcom/anagh/openliquid/themestudio/ui/LiquidTabPillBar;

    .line 1120
    .line 1121
    new-instance v2, Lcom/anagh/openliquid/themestudio/i;

    .line 1122
    .line 1123
    const/4 v6, 0x7

    .line 1124
    invoke-direct {v2, v1, v6}, Lcom/anagh/openliquid/themestudio/i;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;I)V

    .line 1125
    .line 1126
    .line 1127
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/themestudio/ui/LiquidTabPillBar;->setOnTabSelectedListener(LR3/d;)V

    .line 1128
    .line 1129
    .line 1130
    invoke-virtual {v1, v11}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->M(I)V

    .line 1131
    .line 1132
    .line 1133
    new-instance v0, LQ3/j;

    .line 1134
    .line 1135
    invoke-direct {v0, v8, v1}, LQ3/j;-><init>(ILjava/lang/Object;)V

    .line 1136
    .line 1137
    .line 1138
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->z0:LQ3/j;

    .line 1139
    .line 1140
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->k0:Landroid/widget/ScrollView;

    .line 1141
    .line 1142
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 1143
    .line 1144
    .line 1145
    move-result-object v0

    .line 1146
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->z0:LQ3/j;

    .line 1147
    .line 1148
    invoke-virtual {v0, v2}, Landroid/view/ViewTreeObserver;->addOnScrollChangedListener(Landroid/view/ViewTreeObserver$OnScrollChangedListener;)V

    .line 1149
    .line 1150
    .line 1151
    new-instance v0, LO3/b;

    .line 1152
    .line 1153
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->M:Ljava/util/ArrayList;

    .line 1154
    .line 1155
    iget-object v3, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 1156
    .line 1157
    iget-object v3, v3, LP3/n;->b:Ljava/lang/String;

    .line 1158
    .line 1159
    new-instance v5, Lcom/anagh/openliquid/themestudio/i;

    .line 1160
    .line 1161
    invoke-direct {v5, v1, v11}, Lcom/anagh/openliquid/themestudio/i;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;I)V

    .line 1162
    .line 1163
    .line 1164
    iget-object v4, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->G:Ljava/util/concurrent/ExecutorService;

    .line 1165
    .line 1166
    invoke-direct/range {v0 .. v5}, LO3/b;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;Ljava/util/ArrayList;Ljava/lang/String;Ljava/util/concurrent/ExecutorService;Lcom/anagh/openliquid/themestudio/i;)V

    .line 1167
    .line 1168
    .line 1169
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->x0:LO3/b;

    .line 1170
    .line 1171
    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 1172
    .line 1173
    invoke-direct {v0, v11}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 1174
    .line 1175
    .line 1176
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->q0:Landroidx/recyclerview/widget/RecyclerView;

    .line 1177
    .line 1178
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Lr0/L;)V

    .line 1179
    .line 1180
    .line 1181
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->q0:Landroidx/recyclerview/widget/RecyclerView;

    .line 1182
    .line 1183
    invoke-virtual {v0, v10}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 1184
    .line 1185
    .line 1186
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->q0:Landroidx/recyclerview/widget/RecyclerView;

    .line 1187
    .line 1188
    const/4 v5, 0x0

    .line 1189
    invoke-virtual {v0, v5}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Lr0/I;)V

    .line 1190
    .line 1191
    .line 1192
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->q0:Landroidx/recyclerview/widget/RecyclerView;

    .line 1193
    .line 1194
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->x0:LO3/b;

    .line 1195
    .line 1196
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Lr0/D;)V

    .line 1197
    .line 1198
    .line 1199
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->h0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 1200
    .line 1201
    new-instance v2, Lcom/anagh/openliquid/themestudio/h;

    .line 1202
    .line 1203
    invoke-direct {v2, v1, v11}, Lcom/anagh/openliquid/themestudio/h;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;I)V

    .line 1204
    .line 1205
    .line 1206
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1207
    .line 1208
    .line 1209
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->i0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 1210
    .line 1211
    new-instance v2, Lcom/anagh/openliquid/themestudio/h;

    .line 1212
    .line 1213
    invoke-direct {v2, v1, v10}, Lcom/anagh/openliquid/themestudio/h;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;I)V

    .line 1214
    .line 1215
    .line 1216
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1217
    .line 1218
    .line 1219
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->p0:Landroid/view/View;

    .line 1220
    .line 1221
    new-instance v2, Lcom/anagh/openliquid/themestudio/h;

    .line 1222
    .line 1223
    invoke-direct {v2, v1, v8}, Lcom/anagh/openliquid/themestudio/h;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;I)V

    .line 1224
    .line 1225
    .line 1226
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1227
    .line 1228
    .line 1229
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->r0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 1230
    .line 1231
    new-instance v2, Lcom/anagh/openliquid/themestudio/h;

    .line 1232
    .line 1233
    invoke-direct {v2, v1, v9}, Lcom/anagh/openliquid/themestudio/h;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;I)V

    .line 1234
    .line 1235
    .line 1236
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1237
    .line 1238
    .line 1239
    new-instance v0, Landroidx/fragment/app/u;

    .line 1240
    .line 1241
    invoke-direct {v0, v1, v9}, Landroidx/fragment/app/u;-><init>(Landroidx/appcompat/app/AppCompatActivity;I)V

    .line 1242
    .line 1243
    .line 1244
    iget-object v2, v1, Landroidx/activity/ComponentActivity;->q:Landroidx/activity/g;

    .line 1245
    .line 1246
    invoke-virtual {v2, v1, v0}, Landroidx/activity/g;->a(Landroidx/lifecycle/r;Landroidx/fragment/app/u;)V

    .line 1247
    .line 1248
    .line 1249
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 1250
    .line 1251
    .line 1252
    move-result-object v0

    .line 1253
    new-instance v2, LB3/t;

    .line 1254
    .line 1255
    const/16 v5, 0x10

    .line 1256
    .line 1257
    invoke-direct {v2, v5, v1, v0}, LB3/t;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 1258
    .line 1259
    .line 1260
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->G:Ljava/util/concurrent/ExecutorService;

    .line 1261
    .line 1262
    invoke-interface {v0, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 1263
    .line 1264
    .line 1265
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 1266
    .line 1267
    iget-object v0, v0, LP3/n;->a:Ljava/util/ArrayList;

    .line 1268
    .line 1269
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 1270
    .line 1271
    .line 1272
    move-result v2

    .line 1273
    if-nez v2, :cond_14

    .line 1274
    .line 1275
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1276
    .line 1277
    .line 1278
    :cond_14
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->n0:Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;

    .line 1279
    .line 1280
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 1281
    .line 1282
    const/16 v3, 0xf

    .line 1283
    .line 1284
    invoke-virtual {v0, v2, v3}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->a(LP3/n;I)V

    .line 1285
    .line 1286
    .line 1287
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->m0:Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;

    .line 1288
    .line 1289
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 1290
    .line 1291
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->a(LP3/n;)V

    .line 1292
    .line 1293
    .line 1294
    invoke-static {v1}, Lw3/C;->b(Landroid/app/Activity;)Z

    .line 1295
    .line 1296
    .line 1297
    move-result v0

    .line 1298
    if-eqz v0, :cond_15

    .line 1299
    .line 1300
    new-instance v0, Lw3/C;

    .line 1301
    .line 1302
    new-instance v2, Lcom/anagh/openliquid/themestudio/i;

    .line 1303
    .line 1304
    invoke-direct {v2, v1, v10}, Lcom/anagh/openliquid/themestudio/i;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;I)V

    .line 1305
    .line 1306
    .line 1307
    invoke-direct {v0, v1, v2}, Lw3/C;-><init>(Landroid/content/Context;Lw3/B;)V

    .line 1308
    .line 1309
    .line 1310
    iput-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->A0:Lw3/C;

    .line 1311
    .line 1312
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 1313
    .line 1314
    iget v2, v2, LP3/n;->y:I

    .line 1315
    .line 1316
    int-to-float v2, v2

    .line 1317
    invoke-static {v2}, Lw3/C;->c(F)F

    .line 1318
    .line 1319
    .line 1320
    move-result v2

    .line 1321
    iput v2, v0, Lw3/C;->h:F

    .line 1322
    .line 1323
    iput-boolean v10, v0, Lw3/C;->g:Z

    .line 1324
    .line 1325
    :cond_15
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 1326
    .line 1327
    .line 1328
    move-result-object v0

    .line 1329
    const-string v2, "ocean_deep"

    .line 1330
    .line 1331
    const-string v3, "pastel_aurora"

    .line 1332
    .line 1333
    filled-new-array {v14, v2, v3}, [Ljava/lang/String;

    .line 1334
    .line 1335
    .line 1336
    move-result-object v2

    .line 1337
    new-instance v3, LD3/n;

    .line 1338
    .line 1339
    invoke-direct {v3, v1, v2, v0, v7}, LD3/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 1340
    .line 1341
    .line 1342
    iget-object v0, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->G:Ljava/util/concurrent/ExecutorService;

    .line 1343
    .line 1344
    invoke-interface {v0, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 1345
    .line 1346
    .line 1347
    invoke-virtual {v1, v10, v11}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->J(ZZ)V

    .line 1348
    .line 1349
    .line 1350
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 1351
    .line 1352
    .line 1353
    move-result-object v0

    .line 1354
    new-instance v2, Lcom/anagh/openliquid/themestudio/k;

    .line 1355
    .line 1356
    invoke-direct {v2, v1, v9}, Lcom/anagh/openliquid/themestudio/k;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;I)V

    .line 1357
    .line 1358
    .line 1359
    invoke-static {v0, v2}, LP3/k;->k(Landroid/content/Context;Ljava/lang/Runnable;)V

    .line 1360
    .line 1361
    .line 1362
    return-void
    .line 1363
    .line 1364
    .line 1365
    .line 1366
    .line 1367
    .line 1368
    .line 1369
    .line 1370
    .line 1371
    .line 1372
    .line 1373
    .line 1374
    .line 1375
    .line 1376
    .line 1377
    .line 1378
    .line 1379
    .line 1380
    .line 1381
    .line 1382
    .line 1383
    .line 1384
    .line 1385
    .line 1386
    .line 1387
    .line 1388
    .line 1389
    .line 1390
    .line 1391
    .line 1392
    .line 1393
    .line 1394
    .line 1395
    .line 1396
    .line 1397
    .line 1398
    .line 1399
    .line 1400
    .line 1401
    .line 1402
    .line 1403
    .line 1404
    .line 1405
    .line 1406
    .line 1407
    .line 1408
    .line 1409
    .line 1410
    .line 1411
    .line 1412
    .line 1413
    .line 1414
    .line 1415
    .line 1416
    .line 1417
    .line 1418
    .line 1419
    .line 1420
    .line 1421
    .line 1422
    .line 1423
    .line 1424
    .line 1425
    .line 1426
    .line 1427
    .line 1428
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    .line 1443
    .line 1444
    .line 1445
    .line 1446
    .line 1447
    .line 1448
    .line 1449
    .line 1450
    .line 1451
    .line 1452
    .line 1453
    .line 1454
    .line 1455
    .line 1456
    .line 1457
    .line 1458
    .line 1459
    .line 1460
    .line 1461
    .line 1462
    .line 1463
    .line 1464
    .line 1465
    .line 1466
    .line 1467
    .line 1468
    .line 1469
    .line 1470
    .line 1471
    .line 1472
    .line 1473
    .line 1474
    .line 1475
    .line 1476
    .line 1477
    .line 1478
    .line 1479
    .line 1480
    .line 1481
    .line 1482
    .line 1483
    .line 1484
    .line 1485
    .line 1486
    .line 1487
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
    .line 1529
    .line 1530
    .line 1531
    .line 1532
    .line 1533
    .line 1534
    .line 1535
    .line 1536
    .line 1537
    .line 1538
    .line 1539
    .line 1540
    .line 1541
    .line 1542
    .line 1543
    .line 1544
    .line 1545
    .line 1546
    .line 1547
    .line 1548
    .line 1549
    .line 1550
    .line 1551
    .line 1552
    .line 1553
    .line 1554
    .line 1555
    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
    .line 1833
    .line 1834
    .line 1835
    .line 1836
    .line 1837
    .line 1838
    .line 1839
    .line 1840
    .line 1841
    .line 1842
    .line 1843
    .line 1844
    .line 1845
    .line 1846
    .line 1847
    .line 1848
    .line 1849
    .line 1850
    .line 1851
    .line 1852
    .line 1853
    .line 1854
    .line 1855
    .line 1856
    .line 1857
    .line 1858
    .line 1859
    .line 1860
    .line 1861
    .line 1862
    .line 1863
    .line 1864
    .line 1865
    .line 1866
    .line 1867
    .line 1868
    .line 1869
    .line 1870
    .line 1871
    .line 1872
    .line 1873
    .line 1874
    .line 1875
    .line 1876
    .line 1877
    .line 1878
    .line 1879
    .line 1880
    .line 1881
    .line 1882
    .line 1883
    .line 1884
    .line 1885
    .line 1886
    .line 1887
    .line 1888
    .line 1889
    .line 1890
    .line 1891
    .line 1892
    .line 1893
    .line 1894
    .line 1895
    .line 1896
    .line 1897
    .line 1898
    .line 1899
    .line 1900
    .line 1901
    .line 1902
    .line 1903
    .line 1904
    .line 1905
    .line 1906
    .line 1907
    .line 1908
    .line 1909
    .line 1910
    .line 1911
    .line 1912
    .line 1913
    .line 1914
    .line 1915
    .line 1916
    .line 1917
    .line 1918
    .line 1919
    .line 1920
    .line 1921
    .line 1922
    .line 1923
    .line 1924
    .line 1925
    .line 1926
    .line 1927
    .line 1928
    .line 1929
    .line 1930
    .line 1931
    .line 1932
    .line 1933
    .line 1934
    .line 1935
    .line 1936
    .line 1937
    .line 1938
    .line 1939
    .line 1940
    .line 1941
    .line 1942
    .line 1943
    .line 1944
    .line 1945
    .line 1946
    .line 1947
    .line 1948
    .line 1949
    .line 1950
    .line 1951
    .line 1952
    .line 1953
    .line 1954
    .line 1955
    .line 1956
    .line 1957
    .line 1958
    .line 1959
    .line 1960
    .line 1961
    .line 1962
    .line 1963
    .line 1964
    .line 1965
    .line 1966
    .line 1967
    .line 1968
    .line 1969
    .line 1970
    .line 1971
    .line 1972
    .line 1973
    .line 1974
    .line 1975
    .line 1976
    .line 1977
    .line 1978
    .line 1979
    .line 1980
    .line 1981
    .line 1982
    .line 1983
    .line 1984
    .line 1985
    .line 1986
    .line 1987
    .line 1988
    .line 1989
    .line 1990
    .line 1991
    .line 1992
    .line 1993
    .line 1994
    .line 1995
    .line 1996
    .line 1997
    .line 1998
    .line 1999
    .line 2000
    .line 2001
    .line 2002
    .line 2003
    .line 2004
    .line 2005
    .line 2006
    .line 2007
    .line 2008
    .line 2009
    .line 2010
    .line 2011
    .line 2012
    .line 2013
    .line 2014
    .line 2015
    .line 2016
    .line 2017
    .line 2018
    .line 2019
    .line 2020
    .line 2021
    .line 2022
    .line 2023
    .line 2024
    .line 2025
    .line 2026
    .line 2027
    .line 2028
    .line 2029
    .line 2030
    .line 2031
    .line 2032
    .line 2033
    .line 2034
    .line 2035
    .line 2036
    .line 2037
    .line 2038
    .line 2039
    .line 2040
    .line 2041
    .line 2042
    .line 2043
    .line 2044
    .line 2045
    .line 2046
    .line 2047
    .line 2048
    .line 2049
    .line 2050
    .line 2051
    .line 2052
    .line 2053
    .line 2054
    .line 2055
    .line 2056
    .line 2057
    .line 2058
    .line 2059
    .line 2060
    .line 2061
    .line 2062
    .line 2063
    .line 2064
    .line 2065
    .line 2066
    .line 2067
    .line 2068
    .line 2069
    .line 2070
    .line 2071
    .line 2072
    .line 2073
    .line 2074
    .line 2075
    .line 2076
    .line 2077
    .line 2078
    .line 2079
    .line 2080
    .line 2081
    .line 2082
    .line 2083
    .line 2084
    .line 2085
    .line 2086
    .line 2087
    .line 2088
    .line 2089
    .line 2090
    .line 2091
    .line 2092
    .line 2093
    .line 2094
    .line 2095
    .line 2096
    .line 2097
    .line 2098
    .line 2099
    .line 2100
    .line 2101
    .line 2102
    .line 2103
    .line 2104
    .line 2105
    .line 2106
    .line 2107
    .line 2108
    .line 2109
    .line 2110
    .line 2111
    .line 2112
    .line 2113
    .line 2114
    .line 2115
    .line 2116
    .line 2117
    .line 2118
    .line 2119
    .line 2120
    .line 2121
    .line 2122
    .line 2123
    .line 2124
    .line 2125
    .line 2126
    .line 2127
    .line 2128
    .line 2129
    .line 2130
    .line 2131
    .line 2132
    .line 2133
    .line 2134
    .line 2135
    .line 2136
    .line 2137
    .line 2138
    .line 2139
    .line 2140
    .line 2141
    .line 2142
    .line 2143
    .line 2144
    .line 2145
    .line 2146
    .line 2147
    .line 2148
    .line 2149
    .line 2150
    .line 2151
    .line 2152
    .line 2153
    .line 2154
    .line 2155
    .line 2156
    .line 2157
    .line 2158
    .line 2159
    .line 2160
    .line 2161
    .line 2162
    .line 2163
    .line 2164
    .line 2165
    .line 2166
    .line 2167
    .line 2168
    .line 2169
    .line 2170
    .line 2171
    .line 2172
    .line 2173
    .line 2174
    .line 2175
    .line 2176
    .line 2177
    .line 2178
    .line 2179
    .line 2180
    .line 2181
    .line 2182
    .line 2183
    .line 2184
    .line 2185
    .line 2186
    .line 2187
    .line 2188
    .line 2189
    .line 2190
    .line 2191
    .line 2192
    .line 2193
    .line 2194
    .line 2195
    .line 2196
    .line 2197
    .line 2198
    .line 2199
    .line 2200
    .line 2201
    .line 2202
    .line 2203
    .line 2204
    .line 2205
    .line 2206
    .line 2207
    .line 2208
    .line 2209
    .line 2210
    .line 2211
    .line 2212
    .line 2213
    .line 2214
    .line 2215
    .line 2216
    .line 2217
    .line 2218
    .line 2219
    .line 2220
    .line 2221
    .line 2222
    .line 2223
    .line 2224
    .line 2225
    .line 2226
    .line 2227
    .line 2228
    .line 2229
    .line 2230
    .line 2231
    .line 2232
    .line 2233
    .line 2234
    .line 2235
    .line 2236
    .line 2237
    .line 2238
    .line 2239
    .line 2240
    .line 2241
    .line 2242
    .line 2243
    .line 2244
    .line 2245
    .line 2246
    .line 2247
    .line 2248
    .line 2249
    .line 2250
    .line 2251
    .line 2252
    .line 2253
    .line 2254
    .line 2255
    .line 2256
    .line 2257
    .line 2258
    .line 2259
    .line 2260
    .line 2261
    .line 2262
    .line 2263
    .line 2264
    .line 2265
    .line 2266
    .line 2267
    .line 2268
    .line 2269
    .line 2270
    .line 2271
    .line 2272
    .line 2273
    .line 2274
    .line 2275
    .line 2276
    .line 2277
    .line 2278
    .line 2279
    .line 2280
    .line 2281
    .line 2282
    .line 2283
    .line 2284
    .line 2285
    .line 2286
    .line 2287
    .line 2288
    .line 2289
    .line 2290
    .line 2291
    .line 2292
    .line 2293
    .line 2294
    .line 2295
    .line 2296
    .line 2297
    .line 2298
    .line 2299
    .line 2300
    .line 2301
    .line 2302
    .line 2303
    .line 2304
    .line 2305
    .line 2306
    .line 2307
    .line 2308
    .line 2309
    .line 2310
    .line 2311
    .line 2312
    .line 2313
    .line 2314
    .line 2315
    .line 2316
    .line 2317
    .line 2318
    .line 2319
    .line 2320
    .line 2321
    .line 2322
    .line 2323
    .line 2324
    .line 2325
    .line 2326
    .line 2327
    .line 2328
    .line 2329
    .line 2330
    .line 2331
    .line 2332
    .line 2333
    .line 2334
    .line 2335
    .line 2336
    .line 2337
    .line 2338
    .line 2339
    .line 2340
    .line 2341
    .line 2342
    .line 2343
    .line 2344
    .line 2345
    .line 2346
    .line 2347
    .line 2348
    .line 2349
    .line 2350
    .line 2351
    .line 2352
    .line 2353
    .line 2354
    .line 2355
    .line 2356
    .line 2357
    .line 2358
    .line 2359
    .line 2360
    .line 2361
    .line 2362
    .line 2363
    .line 2364
    .line 2365
    .line 2366
    .line 2367
    .line 2368
    .line 2369
    .line 2370
    .line 2371
    .line 2372
    .line 2373
    .line 2374
    .line 2375
    .line 2376
    .line 2377
    .line 2378
    .line 2379
    .line 2380
    .line 2381
    .line 2382
    .line 2383
    .line 2384
    .line 2385
    .line 2386
    .line 2387
    .line 2388
    .line 2389
    .line 2390
    .line 2391
    .line 2392
    .line 2393
    .line 2394
    .line 2395
    .line 2396
    .line 2397
    .line 2398
    .line 2399
    .line 2400
    .line 2401
    .line 2402
    .line 2403
    .line 2404
    .line 2405
    .line 2406
    .line 2407
    .line 2408
    .line 2409
    .line 2410
    .line 2411
    .line 2412
    .line 2413
    .line 2414
    .line 2415
    .line 2416
    .line 2417
    .line 2418
    .line 2419
    .line 2420
    .line 2421
    .line 2422
    .line 2423
    .line 2424
    .line 2425
    .line 2426
    .line 2427
    .line 2428
    .line 2429
    .line 2430
    .line 2431
    .line 2432
    .line 2433
    .line 2434
    .line 2435
    .line 2436
    .line 2437
    .line 2438
    .line 2439
    .line 2440
    .line 2441
    .line 2442
    .line 2443
    .line 2444
    .line 2445
    .line 2446
    .line 2447
    .line 2448
    .line 2449
    .line 2450
    .line 2451
    .line 2452
    .line 2453
    .line 2454
    .line 2455
    .line 2456
    .line 2457
    .line 2458
    .line 2459
    .line 2460
    .line 2461
    .line 2462
    .line 2463
    .line 2464
    .line 2465
    .line 2466
    .line 2467
    .line 2468
    .line 2469
    .line 2470
    .line 2471
    .line 2472
    .line 2473
    .line 2474
    .line 2475
    .line 2476
    .line 2477
    .line 2478
    .line 2479
    .line 2480
    .line 2481
    .line 2482
    .line 2483
    .line 2484
    .line 2485
    .line 2486
    .line 2487
    .line 2488
    .line 2489
    .line 2490
    .line 2491
    .line 2492
    .line 2493
    .line 2494
    .line 2495
    .line 2496
    .line 2497
    .line 2498
    .line 2499
    .line 2500
    .line 2501
    .line 2502
    .line 2503
    .line 2504
    .line 2505
    .line 2506
    .line 2507
    .line 2508
    .line 2509
    .line 2510
    .line 2511
    .line 2512
    .line 2513
    .line 2514
    .line 2515
    .line 2516
    .line 2517
    .line 2518
    .line 2519
    .line 2520
    .line 2521
    .line 2522
    .line 2523
    .line 2524
    .line 2525
    .line 2526
    .line 2527
    .line 2528
    .line 2529
    .line 2530
    .line 2531
    .line 2532
    .line 2533
    .line 2534
    .line 2535
    .line 2536
    .line 2537
    .line 2538
    .line 2539
    .line 2540
    .line 2541
    .line 2542
    .line 2543
    .line 2544
    .line 2545
    .line 2546
    .line 2547
    .line 2548
    .line 2549
    .line 2550
    .line 2551
    .line 2552
    .line 2553
    .line 2554
    .line 2555
    .line 2556
    .line 2557
    .line 2558
    .line 2559
    .line 2560
    .line 2561
    .line 2562
    .line 2563
    .line 2564
    .line 2565
    .line 2566
    .line 2567
    .line 2568
    .line 2569
    .line 2570
    .line 2571
    .line 2572
    .line 2573
    .line 2574
    .line 2575
    .line 2576
    .line 2577
    .line 2578
    .line 2579
    .line 2580
    .line 2581
    .line 2582
    .line 2583
    .line 2584
    .line 2585
    .line 2586
    .line 2587
    .line 2588
    .line 2589
    .line 2590
    .line 2591
    .line 2592
    .line 2593
    .line 2594
    .line 2595
    .line 2596
    .line 2597
    .line 2598
    .line 2599
    .line 2600
    .line 2601
    .line 2602
    .line 2603
    .line 2604
    .line 2605
    .line 2606
    .line 2607
    .line 2608
    .line 2609
    .line 2610
    .line 2611
    .line 2612
    .line 2613
    .line 2614
    .line 2615
    .line 2616
    .line 2617
    .line 2618
    .line 2619
    .line 2620
    .line 2621
    .line 2622
    .line 2623
    .line 2624
    .line 2625
    .line 2626
    .line 2627
    .line 2628
    .line 2629
    .line 2630
    .line 2631
    .line 2632
    .line 2633
    .line 2634
    .line 2635
    .line 2636
    .line 2637
    .line 2638
    .line 2639
    .line 2640
    .line 2641
    .line 2642
    .line 2643
    .line 2644
    .line 2645
    .line 2646
    .line 2647
    .line 2648
    .line 2649
    .line 2650
    .line 2651
    .line 2652
    .line 2653
    .line 2654
    .line 2655
    .line 2656
    .line 2657
    .line 2658
    .line 2659
    .line 2660
    .line 2661
    .line 2662
    .line 2663
    .line 2664
    .line 2665
    .line 2666
    .line 2667
    .line 2668
    .line 2669
    .line 2670
    .line 2671
    .line 2672
    .line 2673
    .line 2674
    .line 2675
    .line 2676
    .line 2677
    .line 2678
    .line 2679
    .line 2680
    .line 2681
    .line 2682
    .line 2683
    .line 2684
    .line 2685
    .line 2686
    .line 2687
    .line 2688
    .line 2689
    .line 2690
    .line 2691
    .line 2692
    .line 2693
    .line 2694
    .line 2695
    .line 2696
    .line 2697
    .line 2698
    .line 2699
    .line 2700
    .line 2701
    .line 2702
    .line 2703
    .line 2704
    .line 2705
    .line 2706
    .line 2707
    .line 2708
    .line 2709
    .line 2710
    .line 2711
    .line 2712
    .line 2713
    .line 2714
    .line 2715
    .line 2716
    .line 2717
    .line 2718
    .line 2719
    .line 2720
    .line 2721
    .line 2722
    .line 2723
    .line 2724
    .line 2725
    .line 2726
    .line 2727
    .line 2728
    .line 2729
    .line 2730
    .line 2731
    .line 2732
    .line 2733
    .line 2734
    .line 2735
    .line 2736
    .line 2737
    .line 2738
    .line 2739
    .line 2740
    .line 2741
    .line 2742
    .line 2743
    .line 2744
    .line 2745
    .line 2746
    .line 2747
    .line 2748
    .line 2749
    .line 2750
    .line 2751
    .line 2752
    .line 2753
    .line 2754
    .line 2755
    .line 2756
    .line 2757
    .line 2758
    .line 2759
    .line 2760
    .line 2761
    .line 2762
    .line 2763
    .line 2764
    .line 2765
    .line 2766
    .line 2767
    .line 2768
    .line 2769
    .line 2770
    .line 2771
    .line 2772
    .line 2773
    .line 2774
    .line 2775
    .line 2776
    .line 2777
    .line 2778
    .line 2779
    .line 2780
    .line 2781
    .line 2782
    .line 2783
    .line 2784
    .line 2785
    .line 2786
    .line 2787
    .line 2788
    .line 2789
    .line 2790
    .line 2791
    .line 2792
    .line 2793
    .line 2794
    .line 2795
    .line 2796
    .line 2797
    .line 2798
    .line 2799
    .line 2800
    .line 2801
    .line 2802
    .line 2803
    .line 2804
    .line 2805
    .line 2806
    .line 2807
    .line 2808
    .line 2809
    .line 2810
    .line 2811
    .line 2812
    .line 2813
    .line 2814
    .line 2815
    .line 2816
    .line 2817
    .line 2818
    .line 2819
    .line 2820
    .line 2821
    .line 2822
    .line 2823
    .line 2824
    .line 2825
    .line 2826
    .line 2827
    .line 2828
    .line 2829
    .line 2830
    .line 2831
    .line 2832
    .line 2833
    .line 2834
    .line 2835
    .line 2836
    .line 2837
    .line 2838
    .line 2839
    .line 2840
    .line 2841
    .line 2842
    .line 2843
    .line 2844
    .line 2845
    .line 2846
    .line 2847
    .line 2848
    .line 2849
    .line 2850
    .line 2851
    .line 2852
    .line 2853
    .line 2854
    .line 2855
    .line 2856
    .line 2857
    .line 2858
    .line 2859
    .line 2860
    .line 2861
    .line 2862
    .line 2863
    .line 2864
    .line 2865
    .line 2866
    .line 2867
    .line 2868
    .line 2869
    .line 2870
    .line 2871
    .line 2872
    .line 2873
    .line 2874
    .line 2875
    .line 2876
    .line 2877
    .line 2878
    .line 2879
    .line 2880
    .line 2881
    .line 2882
    .line 2883
    .line 2884
    .line 2885
    .line 2886
    .line 2887
    .line 2888
    .line 2889
    .line 2890
    .line 2891
    .line 2892
    .line 2893
    .line 2894
    .line 2895
    .line 2896
    .line 2897
    .line 2898
    .line 2899
    .line 2900
    .line 2901
    .line 2902
    .line 2903
    .line 2904
    .line 2905
    .line 2906
    .line 2907
    .line 2908
    .line 2909
    .line 2910
    .line 2911
    .line 2912
    .line 2913
    .line 2914
    .line 2915
    .line 2916
    .line 2917
    .line 2918
    .line 2919
    .line 2920
    .line 2921
    .line 2922
    .line 2923
    .line 2924
    .line 2925
    .line 2926
    .line 2927
    .line 2928
    .line 2929
    .line 2930
    .line 2931
    .line 2932
    .line 2933
    .line 2934
    .line 2935
    .line 2936
    .line 2937
    .line 2938
    .line 2939
    .line 2940
    .line 2941
    .line 2942
    .line 2943
    .line 2944
    .line 2945
    .line 2946
    .line 2947
    .line 2948
    .line 2949
    .line 2950
    .line 2951
    .line 2952
    .line 2953
    .line 2954
    .line 2955
    .line 2956
    .line 2957
    .line 2958
    .line 2959
    .line 2960
    .line 2961
    .line 2962
    .line 2963
    .line 2964
    .line 2965
    .line 2966
    .line 2967
    .line 2968
    .line 2969
    .line 2970
    .line 2971
    .line 2972
    .line 2973
    .line 2974
    .line 2975
    .line 2976
    .line 2977
    .line 2978
    .line 2979
    .line 2980
    .line 2981
    .line 2982
    .line 2983
    .line 2984
    .line 2985
    .line 2986
    .line 2987
    .line 2988
    .line 2989
    .line 2990
    .line 2991
    .line 2992
    .line 2993
    .line 2994
    .line 2995
    .line 2996
    .line 2997
    .line 2998
    .line 2999
    .line 3000
    .line 3001
    .line 3002
    .line 3003
    .line 3004
    .line 3005
    .line 3006
    .line 3007
    .line 3008
    .line 3009
    .line 3010
    .line 3011
    .line 3012
    .line 3013
    .line 3014
    .line 3015
    .line 3016
    .line 3017
    .line 3018
    .line 3019
    .line 3020
    .line 3021
    .line 3022
    .line 3023
    .line 3024
    .line 3025
    .line 3026
    .line 3027
    .line 3028
    .line 3029
    .line 3030
    .line 3031
    .line 3032
    .line 3033
    .line 3034
    .line 3035
    .line 3036
    .line 3037
    .line 3038
    .line 3039
    .line 3040
    .line 3041
    .line 3042
    .line 3043
    .line 3044
    .line 3045
    .line 3046
    .line 3047
    .line 3048
    .line 3049
    .line 3050
    .line 3051
    .line 3052
    .line 3053
    .line 3054
    .line 3055
    .line 3056
    .line 3057
    .line 3058
    .line 3059
    .line 3060
    .line 3061
    .line 3062
    .line 3063
    .line 3064
    .line 3065
    .line 3066
    .line 3067
    .line 3068
    .line 3069
    .line 3070
    .line 3071
    .line 3072
    .line 3073
    .line 3074
    .line 3075
    .line 3076
    .line 3077
    .line 3078
    .line 3079
    .line 3080
    .line 3081
    .line 3082
    .line 3083
    .line 3084
    .line 3085
    .line 3086
    .line 3087
    .line 3088
    .line 3089
    .line 3090
    .line 3091
    .line 3092
    .line 3093
    .line 3094
    .line 3095
    .line 3096
    .line 3097
    .line 3098
    .line 3099
    .line 3100
    .line 3101
    .line 3102
    .line 3103
    .line 3104
    .line 3105
    .line 3106
    .line 3107
    .line 3108
    .line 3109
    .line 3110
    .line 3111
    .line 3112
.end method

.method public final onDestroy()V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->N:Z

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iput-boolean v1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->B0:Z

    .line 6
    .line 7
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->A0:Lw3/C;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    invoke-virtual {v2}, Lw3/C;->f()V

    .line 13
    .line 14
    .line 15
    iput-object v3, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->A0:Lw3/C;

    .line 16
    .line 17
    :cond_0
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->H:Landroid/os/Handler;

    .line 18
    .line 19
    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iget-boolean v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->Q:Z

    .line 23
    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    :try_start_0
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->U:Landroid/content/BroadcastReceiver;

    .line 28
    .line 29
    invoke-virtual {p0, v2}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    :catchall_0
    iput-boolean v1, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->Q:Z

    .line 33
    .line 34
    :goto_0
    iput-object v3, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->T:Lcom/anagh/openliquid/themestudio/k;

    .line 35
    .line 36
    iput-object v3, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->R:LP3/n;

    .line 37
    .line 38
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->S:Lcom/google/android/gms/internal/ads/ad;

    .line 39
    .line 40
    iget-object v4, v2, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v4, Landroidx/appcompat/widget/AppCompatImageView;

    .line 43
    .line 44
    if-eqz v4, :cond_2

    .line 45
    .line 46
    invoke-virtual {v4}, Landroid/view/View;->clearAnimation()V

    .line 47
    .line 48
    .line 49
    :cond_2
    iget-object v4, v2, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v4, Landroid/widget/FrameLayout;

    .line 52
    .line 53
    if-eqz v4, :cond_3

    .line 54
    .line 55
    invoke-virtual {v4}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    invoke-virtual {v4}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 60
    .line 61
    .line 62
    iget-object v4, v2, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v4, Landroid/widget/FrameLayout;

    .line 65
    .line 66
    const/16 v5, 0x8

    .line 67
    .line 68
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 69
    .line 70
    .line 71
    :cond_3
    iput-object v3, v2, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    .line 72
    .line 73
    iput-object v3, v2, Lcom/google/android/gms/internal/ads/ad;->n:Ljava/lang/Object;

    .line 74
    .line 75
    iput-object v3, v2, Lcom/google/android/gms/internal/ads/ad;->o:Ljava/lang/Object;

    .line 76
    .line 77
    iput-object v3, v2, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    .line 78
    .line 79
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->y0:Landroidx/appcompat/app/h;

    .line 80
    .line 81
    invoke-static {v2}, Lcom/bumptech/glide/d;->N(Landroid/app/Dialog;)V

    .line 82
    .line 83
    .line 84
    iput-object v3, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->y0:Landroidx/appcompat/app/h;

    .line 85
    .line 86
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->k0:Landroid/widget/ScrollView;

    .line 87
    .line 88
    if-eqz v2, :cond_5

    .line 89
    .line 90
    iget-object v4, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->z0:LQ3/j;

    .line 91
    .line 92
    if-eqz v4, :cond_5

    .line 93
    .line 94
    invoke-virtual {v2}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-virtual {v2}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    if-eqz v2, :cond_4

    .line 103
    .line 104
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->k0:Landroid/widget/ScrollView;

    .line 105
    .line 106
    invoke-virtual {v2}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    iget-object v4, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->z0:LQ3/j;

    .line 111
    .line 112
    invoke-virtual {v2, v4}, Landroid/view/ViewTreeObserver;->removeOnScrollChangedListener(Landroid/view/ViewTreeObserver$OnScrollChangedListener;)V

    .line 113
    .line 114
    .line 115
    :cond_4
    iput-object v3, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->z0:LQ3/j;

    .line 116
    .line 117
    :cond_5
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 118
    .line 119
    if-eqz v2, :cond_6

    .line 120
    .line 121
    iget-object v2, v2, LP3/n;->a:Ljava/util/ArrayList;

    .line 122
    .line 123
    invoke-virtual {v2, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 127
    .line 128
    iget-object v2, v2, LP3/n;->a:Ljava/util/ArrayList;

    .line 129
    .line 130
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 131
    .line 132
    .line 133
    :cond_6
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->f0:Landroid/widget/ImageView;

    .line 134
    .line 135
    if-eqz v2, :cond_7

    .line 136
    .line 137
    invoke-virtual {v2}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-virtual {v2}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 142
    .line 143
    .line 144
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->f0:Landroid/widget/ImageView;

    .line 145
    .line 146
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 147
    .line 148
    .line 149
    :cond_7
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->e0:Landroid/widget/ImageView;

    .line 150
    .line 151
    if-eqz v2, :cond_8

    .line 152
    .line 153
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 154
    .line 155
    .line 156
    :cond_8
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->n0:Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;

    .line 157
    .line 158
    if-eqz v2, :cond_c

    .line 159
    .line 160
    iget-object v4, v2, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->m0:Landroid/animation/ValueAnimator;

    .line 161
    .line 162
    if-eqz v4, :cond_9

    .line 163
    .line 164
    invoke-virtual {v4}, Landroid/animation/ValueAnimator;->cancel()V

    .line 165
    .line 166
    .line 167
    iput-object v3, v2, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->m0:Landroid/animation/ValueAnimator;

    .line 168
    .line 169
    :cond_9
    iput-object v3, v2, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->i0:Landroid/graphics/Bitmap;

    .line 170
    .line 171
    iput-object v3, v2, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->j0:Landroid/graphics/Bitmap;

    .line 172
    .line 173
    iput-object v3, v2, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->k0:Landroid/graphics/Bitmap;

    .line 174
    .line 175
    iput-object v3, v2, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->A0:Landroid/graphics/Bitmap;

    .line 176
    .line 177
    iput-object v3, v2, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->z0:Landroid/graphics/BitmapShader;

    .line 178
    .line 179
    iput-object v3, v2, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->x0:Landroid/graphics/LinearGradient;

    .line 180
    .line 181
    iput-object v3, v2, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->y0:Landroid/graphics/LinearGradient;

    .line 182
    .line 183
    iput-object v3, v2, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->h0:LP3/d;

    .line 184
    .line 185
    iget-object v2, v2, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->D0:Ljava/util/IdentityHashMap;

    .line 186
    .line 187
    invoke-virtual {v2}, Ljava/util/IdentityHashMap;->entrySet()Ljava/util/Set;

    .line 188
    .line 189
    .line 190
    move-result-object v4

    .line 191
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 192
    .line 193
    .line 194
    move-result-object v4

    .line 195
    :cond_a
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 196
    .line 197
    .line 198
    move-result v5

    .line 199
    if-eqz v5, :cond_b

    .line 200
    .line 201
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v5

    .line 205
    check-cast v5, Ljava/util/Map$Entry;

    .line 206
    .line 207
    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v6

    .line 211
    check-cast v6, Landroid/graphics/Bitmap;

    .line 212
    .line 213
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v5

    .line 217
    check-cast v5, Landroid/graphics/Bitmap;

    .line 218
    .line 219
    if-eqz v5, :cond_a

    .line 220
    .line 221
    if-eq v5, v6, :cond_a

    .line 222
    .line 223
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 224
    .line 225
    .line 226
    move-result v6

    .line 227
    if-nez v6, :cond_a

    .line 228
    .line 229
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->recycle()V

    .line 230
    .line 231
    .line 232
    goto :goto_1

    .line 233
    :cond_b
    invoke-virtual {v2}, Ljava/util/IdentityHashMap;->clear()V

    .line 234
    .line 235
    .line 236
    :cond_c
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->m0:Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;

    .line 237
    .line 238
    if-eqz v2, :cond_f

    .line 239
    .line 240
    iget-object v4, v2, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->O:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 241
    .line 242
    if-eqz v4, :cond_d

    .line 243
    .line 244
    invoke-virtual {v4, v3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 245
    .line 246
    .line 247
    iget-object v4, v2, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->O:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 248
    .line 249
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M()V

    .line 250
    .line 251
    .line 252
    :cond_d
    iget-object v4, v2, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->N:Lm3/e;

    .line 253
    .line 254
    if-eqz v4, :cond_e

    .line 255
    .line 256
    invoke-virtual {v4, v0}, Lm3/e;->e(Z)V

    .line 257
    .line 258
    .line 259
    iput-object v3, v2, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->N:Lm3/e;

    .line 260
    .line 261
    :cond_e
    iput-object v3, v2, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->c0:Landroid/graphics/Bitmap;

    .line 262
    .line 263
    :cond_f
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K0:Landroid/graphics/Bitmap;

    .line 264
    .line 265
    invoke-static {v2}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L(Landroid/graphics/Bitmap;)V

    .line 266
    .line 267
    .line 268
    iput-object v3, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K0:Landroid/graphics/Bitmap;

    .line 269
    .line 270
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->j0:Lcom/anagh/openliquid/themestudio/ui/LiquidTabPillBar;

    .line 271
    .line 272
    if-eqz v2, :cond_10

    .line 273
    .line 274
    invoke-virtual {v2}, Lcom/anagh/openliquid/themestudio/ui/LiquidTabPillBar;->M()V

    .line 275
    .line 276
    .line 277
    :cond_10
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->h0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 278
    .line 279
    if-eqz v2, :cond_11

    .line 280
    .line 281
    invoke-virtual {v2}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;->M()V

    .line 282
    .line 283
    .line 284
    :cond_11
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->i0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 285
    .line 286
    if-eqz v2, :cond_12

    .line 287
    .line 288
    invoke-virtual {v2}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;->M()V

    .line 289
    .line 290
    .line 291
    :cond_12
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->o0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 292
    .line 293
    if-eqz v2, :cond_13

    .line 294
    .line 295
    invoke-virtual {v2}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;->M()V

    .line 296
    .line 297
    .line 298
    :cond_13
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->r0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 299
    .line 300
    if-eqz v2, :cond_14

    .line 301
    .line 302
    invoke-virtual {v2}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;->M()V

    .line 303
    .line 304
    .line 305
    :cond_14
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->t0:LQ3/n;

    .line 306
    .line 307
    if-eqz v2, :cond_18

    .line 308
    .line 309
    iget-object v4, v2, LQ3/n;->q:Lcom/anagh/openliquid/customui/ColorSeekBar;

    .line 310
    .line 311
    if-eqz v4, :cond_15

    .line 312
    .line 313
    invoke-virtual {v4, v3}, Lcom/anagh/openliquid/customui/ColorSeekBar;->setOnColorChangeListener(LI3/e;)V

    .line 314
    .line 315
    .line 316
    :cond_15
    const/4 v4, 0x0

    .line 317
    :goto_2
    iget-object v5, v2, LQ3/n;->e:Ljava/util/ArrayList;

    .line 318
    .line 319
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 320
    .line 321
    .line 322
    move-result v6

    .line 323
    if-ge v4, v6, :cond_16

    .line 324
    .line 325
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v5

    .line 329
    check-cast v5, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 330
    .line 331
    invoke-virtual {v5}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;->M()V

    .line 332
    .line 333
    .line 334
    add-int/lit8 v4, v4, 0x1

    .line 335
    .line 336
    goto :goto_2

    .line 337
    :cond_16
    const/4 v4, 0x0

    .line 338
    :goto_3
    const/4 v5, 0x3

    .line 339
    if-ge v4, v5, :cond_18

    .line 340
    .line 341
    iget-object v5, v2, LQ3/n;->g:[Landroid/widget/ImageView;

    .line 342
    .line 343
    aget-object v5, v5, v4

    .line 344
    .line 345
    if-eqz v5, :cond_17

    .line 346
    .line 347
    invoke-virtual {v5, v3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 348
    .line 349
    .line 350
    :cond_17
    add-int/lit8 v4, v4, 0x1

    .line 351
    .line 352
    goto :goto_3

    .line 353
    :cond_18
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->u0:LQ3/g;

    .line 354
    .line 355
    if-eqz v2, :cond_19

    .line 356
    .line 357
    const/4 v4, 0x0

    .line 358
    :goto_4
    iget-object v5, v2, LQ3/g;->d:Ljava/util/ArrayList;

    .line 359
    .line 360
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 361
    .line 362
    .line 363
    move-result v6

    .line 364
    if-ge v4, v6, :cond_19

    .line 365
    .line 366
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    move-result-object v5

    .line 370
    check-cast v5, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 371
    .line 372
    invoke-virtual {v5}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;->M()V

    .line 373
    .line 374
    .line 375
    add-int/lit8 v4, v4, 0x1

    .line 376
    .line 377
    goto :goto_4

    .line 378
    :cond_19
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->v0:LQ3/e;

    .line 379
    .line 380
    if-eqz v2, :cond_1f

    .line 381
    .line 382
    iget-object v4, v2, LQ3/e;->x:Landroid/animation/ValueAnimator;

    .line 383
    .line 384
    if-eqz v4, :cond_1a

    .line 385
    .line 386
    invoke-virtual {v4}, Landroid/animation/ValueAnimator;->cancel()V

    .line 387
    .line 388
    .line 389
    iput-object v3, v2, LQ3/e;->x:Landroid/animation/ValueAnimator;

    .line 390
    .line 391
    :cond_1a
    iget-object v4, v2, LQ3/e;->z:Landroid/animation/ValueAnimator;

    .line 392
    .line 393
    if-eqz v4, :cond_1b

    .line 394
    .line 395
    invoke-virtual {v4}, Landroid/animation/ValueAnimator;->cancel()V

    .line 396
    .line 397
    .line 398
    iput-object v3, v2, LQ3/e;->z:Landroid/animation/ValueAnimator;

    .line 399
    .line 400
    :cond_1b
    const/4 v4, 0x0

    .line 401
    :goto_5
    iget-object v5, v2, LQ3/e;->i:[Landroid/widget/ImageView;

    .line 402
    .line 403
    array-length v6, v5

    .line 404
    if-ge v4, v6, :cond_1e

    .line 405
    .line 406
    aget-object v5, v5, v4

    .line 407
    .line 408
    if-eqz v5, :cond_1c

    .line 409
    .line 410
    invoke-virtual {v5, v3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 411
    .line 412
    .line 413
    :cond_1c
    iget-object v5, v2, LQ3/e;->j:[Landroid/graphics/Bitmap;

    .line 414
    .line 415
    aget-object v6, v5, v4

    .line 416
    .line 417
    aput-object v3, v5, v4

    .line 418
    .line 419
    if-eqz v6, :cond_1d

    .line 420
    .line 421
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 422
    .line 423
    .line 424
    move-result v5

    .line 425
    if-nez v5, :cond_1d

    .line 426
    .line 427
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->recycle()V

    .line 428
    .line 429
    .line 430
    :cond_1d
    add-int/lit8 v4, v4, 0x1

    .line 431
    .line 432
    goto :goto_5

    .line 433
    :cond_1e
    const/4 v4, 0x0

    .line 434
    :goto_6
    iget-object v5, v2, LQ3/e;->d:Ljava/util/ArrayList;

    .line 435
    .line 436
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 437
    .line 438
    .line 439
    move-result v6

    .line 440
    if-ge v4, v6, :cond_1f

    .line 441
    .line 442
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 443
    .line 444
    .line 445
    move-result-object v5

    .line 446
    check-cast v5, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 447
    .line 448
    invoke-virtual {v5}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;->M()V

    .line 449
    .line 450
    .line 451
    add-int/lit8 v4, v4, 0x1

    .line 452
    .line 453
    goto :goto_6

    .line 454
    :cond_1f
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->w0:LQ3/k;

    .line 455
    .line 456
    if-eqz v2, :cond_22

    .line 457
    .line 458
    iget-object v4, v2, LQ3/k;->j:Landroid/widget/HorizontalScrollView;

    .line 459
    .line 460
    if-eqz v4, :cond_21

    .line 461
    .line 462
    iget-object v5, v2, LQ3/k;->k:LQ3/j;

    .line 463
    .line 464
    if-eqz v5, :cond_21

    .line 465
    .line 466
    invoke-virtual {v4}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 467
    .line 468
    .line 469
    move-result-object v4

    .line 470
    invoke-virtual {v4}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 471
    .line 472
    .line 473
    move-result v4

    .line 474
    if-eqz v4, :cond_20

    .line 475
    .line 476
    iget-object v4, v2, LQ3/k;->j:Landroid/widget/HorizontalScrollView;

    .line 477
    .line 478
    invoke-virtual {v4}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 479
    .line 480
    .line 481
    move-result-object v4

    .line 482
    iget-object v5, v2, LQ3/k;->k:LQ3/j;

    .line 483
    .line 484
    invoke-virtual {v4, v5}, Landroid/view/ViewTreeObserver;->removeOnScrollChangedListener(Landroid/view/ViewTreeObserver$OnScrollChangedListener;)V

    .line 485
    .line 486
    .line 487
    :cond_20
    iput-object v3, v2, LQ3/k;->k:LQ3/j;

    .line 488
    .line 489
    iput-object v3, v2, LQ3/k;->j:Landroid/widget/HorizontalScrollView;

    .line 490
    .line 491
    :cond_21
    const/4 v4, 0x0

    .line 492
    :goto_7
    iget-object v5, v2, LQ3/k;->c:Ljava/util/ArrayList;

    .line 493
    .line 494
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 495
    .line 496
    .line 497
    move-result v6

    .line 498
    if-ge v4, v6, :cond_22

    .line 499
    .line 500
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 501
    .line 502
    .line 503
    move-result-object v5

    .line 504
    check-cast v5, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 505
    .line 506
    invoke-virtual {v5}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;->M()V

    .line 507
    .line 508
    .line 509
    add-int/lit8 v4, v4, 0x1

    .line 510
    .line 511
    goto :goto_7

    .line 512
    :cond_22
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->q0:Landroidx/recyclerview/widget/RecyclerView;

    .line 513
    .line 514
    if-eqz v2, :cond_23

    .line 515
    .line 516
    invoke-virtual {v2, v3}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Lr0/D;)V

    .line 517
    .line 518
    .line 519
    :cond_23
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->x0:LO3/b;

    .line 520
    .line 521
    if-eqz v2, :cond_24

    .line 522
    .line 523
    iput-boolean v0, v2, LO3/b;->w:Z

    .line 524
    .line 525
    iget v4, v2, LO3/b;->u:I

    .line 526
    .line 527
    add-int/2addr v4, v0

    .line 528
    iput v4, v2, LO3/b;->u:I

    .line 529
    .line 530
    iget-object v4, v2, LO3/b;->t:Ljava/util/HashSet;

    .line 531
    .line 532
    invoke-virtual {v4}, Ljava/util/HashSet;->clear()V

    .line 533
    .line 534
    .line 535
    iget-object v4, v2, LO3/b;->q:Landroid/os/Handler;

    .line 536
    .line 537
    invoke-virtual {v4, v3}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 538
    .line 539
    .line 540
    iget-object v2, v2, LO3/b;->s:Landroid/util/LruCache;

    .line 541
    .line 542
    invoke-virtual {v2}, Landroid/util/LruCache;->evictAll()V

    .line 543
    .line 544
    .line 545
    :cond_24
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->I:Lm3/e;

    .line 546
    .line 547
    if-eqz v2, :cond_25

    .line 548
    .line 549
    invoke-virtual {v2, v0}, Lm3/e;->e(Z)V

    .line 550
    .line 551
    .line 552
    iput-object v3, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->I:Lm3/e;

    .line 553
    .line 554
    :cond_25
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->J:LP3/d;

    .line 555
    .line 556
    if-eqz v0, :cond_26

    .line 557
    .line 558
    invoke-virtual {v0}, LP3/d;->e()V

    .line 559
    .line 560
    .line 561
    iput-object v3, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->J:LP3/d;

    .line 562
    .line 563
    :cond_26
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->G:Ljava/util/concurrent/ExecutorService;

    .line 564
    .line 565
    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 566
    .line 567
    .line 568
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->c0:Landroid/graphics/Bitmap;

    .line 569
    .line 570
    invoke-static {v0}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L(Landroid/graphics/Bitmap;)V

    .line 571
    .line 572
    .line 573
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->b0:Landroid/graphics/Bitmap;

    .line 574
    .line 575
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->c0:Landroid/graphics/Bitmap;

    .line 576
    .line 577
    if-eq v0, v2, :cond_27

    .line 578
    .line 579
    invoke-static {v0}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L(Landroid/graphics/Bitmap;)V

    .line 580
    .line 581
    .line 582
    :cond_27
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->a0:Landroid/graphics/Bitmap;

    .line 583
    .line 584
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->Z:Landroid/graphics/Bitmap;

    .line 585
    .line 586
    if-eq v0, v2, :cond_28

    .line 587
    .line 588
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->b0:Landroid/graphics/Bitmap;

    .line 589
    .line 590
    if-eq v0, v2, :cond_28

    .line 591
    .line 592
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->c0:Landroid/graphics/Bitmap;

    .line 593
    .line 594
    if-eq v0, v2, :cond_28

    .line 595
    .line 596
    invoke-static {v0}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L(Landroid/graphics/Bitmap;)V

    .line 597
    .line 598
    .line 599
    :cond_28
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->Z:Landroid/graphics/Bitmap;

    .line 600
    .line 601
    invoke-static {v0}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L(Landroid/graphics/Bitmap;)V

    .line 602
    .line 603
    .line 604
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->d0:[Landroid/graphics/Bitmap;

    .line 605
    .line 606
    if-eqz v0, :cond_2a

    .line 607
    .line 608
    array-length v2, v0

    .line 609
    :goto_8
    if-ge v1, v2, :cond_29

    .line 610
    .line 611
    aget-object v4, v0, v1

    .line 612
    .line 613
    invoke-static {v4}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L(Landroid/graphics/Bitmap;)V

    .line 614
    .line 615
    .line 616
    add-int/lit8 v1, v1, 0x1

    .line 617
    .line 618
    goto :goto_8

    .line 619
    :cond_29
    iput-object v3, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->d0:[Landroid/graphics/Bitmap;

    .line 620
    .line 621
    :cond_2a
    iput-object v3, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->Z:Landroid/graphics/Bitmap;

    .line 622
    .line 623
    iput-object v3, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->a0:Landroid/graphics/Bitmap;

    .line 624
    .line 625
    iput-object v3, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->b0:Landroid/graphics/Bitmap;

    .line 626
    .line 627
    iput-object v3, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->c0:Landroid/graphics/Bitmap;

    .line 628
    .line 629
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->onDestroy()V

    .line 630
    .line 631
    .line 632
    return-void
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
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
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
    .line 1146
    .line 1147
    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    .line 1170
    .line 1171
    .line 1172
    .line 1173
    .line 1174
    .line 1175
    .line 1176
    .line 1177
    .line 1178
    .line 1179
    .line 1180
    .line 1181
    .line 1182
    .line 1183
    .line 1184
    .line 1185
    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    .line 1280
    .line 1281
    .line 1282
    .line 1283
    .line 1284
    .line 1285
    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    .line 1326
    .line 1327
    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    .line 1334
    .line 1335
    .line 1336
    .line 1337
    .line 1338
    .line 1339
    .line 1340
.end method

.method public final onPause()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->B0:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->A0:Lw3/C;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lw3/C;->f()V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-super {p0}, Landroidx/fragment/app/FragmentActivity;->onPause()V

    .line 12
    .line 13
    .line 14
    return-void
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

.method public final onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/FragmentActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->B0:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->P()V

    .line 8
    .line 9
    .line 10
    return-void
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
