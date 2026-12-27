.class public final synthetic LD3/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LD3/k;->k:I

    iput-object p2, p0, LD3/k;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 4

    .line 1
    iget-object v0, p0, LD3/k;->l:Ljava/lang/Object;

    .line 2
    .line 3
    iget v1, p0, LD3/k;->k:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lw3/W;

    .line 9
    .line 10
    iget-object p1, v0, Lw3/W;->m:Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/view/View;->getAlpha()F

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    iget-boolean v1, v0, Lw3/W;->n:Z

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lw3/W;->g(F)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, v0, Lw3/W;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/Launcher;->showFolderBlurBackground(F)V

    .line 27
    .line 28
    .line 29
    :goto_0
    return-void

    .line 30
    :pswitch_0
    check-cast v0, Lp3/f;

    .line 31
    .line 32
    iget-object p1, v0, Lr0/e0;->k:Landroid/view/View;

    .line 33
    .line 34
    invoke-static {p1}, Lp3/f;->G(Landroid/view/View;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_1
    sget-object v1, Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;->G:Landroid/view/animation/PathInterpolator;

    .line 39
    .line 40
    check-cast v0, Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Ljava/lang/Float;

    .line 50
    .line 51
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    iput p1, v0, Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;->E:F

    .line 56
    .line 57
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :pswitch_2
    sget-object v1, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->I:Landroid/view/animation/PathInterpolator;

    .line 62
    .line 63
    check-cast v0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;

    .line 64
    .line 65
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    check-cast p1, Ljava/lang/Float;

    .line 73
    .line 74
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    iput p1, v0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;->y:F

    .line 79
    .line 80
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :pswitch_3
    sget v1, Lcom/anagh/weather/WeatherActivity;->g0:I

    .line 85
    .line 86
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    check-cast p1, Ljava/lang/Integer;

    .line 91
    .line 92
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    check-cast v0, Landroid/graphics/drawable/ClipDrawable;

    .line 97
    .line 98
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :pswitch_4
    check-cast v0, Lcom/anagh/wallpaper/livewallpaper/d;

    .line 103
    .line 104
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    iget-object v0, v0, Lcom/anagh/wallpaper/livewallpaper/d;->q:Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;

    .line 111
    .line 112
    if-eqz v0, :cond_1

    .line 113
    .line 114
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    check-cast p1, Ljava/lang/Integer;

    .line 119
    .line 120
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    invoke-virtual {v0, p1}, Lcom/anagh/wallpaper/livewallpaper/LiveWallpaperRenderer;->setBiasRange(I)V

    .line 125
    .line 126
    .line 127
    :cond_1
    return-void

    .line 128
    :pswitch_5
    sget p1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L0:I

    .line 129
    .line 130
    check-cast v0, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 131
    .line 132
    invoke-virtual {v0}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->R()V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :pswitch_6
    check-cast v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;

    .line 137
    .line 138
    iget-object v1, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->r:Landroid/graphics/Bitmap;

    .line 139
    .line 140
    if-eqz v1, :cond_3

    .line 141
    .line 142
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    if-eqz v1, :cond_2

    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_2
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    check-cast p1, Ljava/lang/Float;

    .line 154
    .line 155
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 156
    .line 157
    .line 158
    move-result p1

    .line 159
    iget v1, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->A:F

    .line 160
    .line 161
    iget v2, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->B:F

    .line 162
    .line 163
    invoke-static {v2, v1, p1, v1}, Lw3/a0;->a(FFFF)F

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    const v1, 0x38d1b717    # 1.0E-4f

    .line 168
    .line 169
    .line 170
    iget v2, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->E:F

    .line 171
    .line 172
    invoke-static {v1, v2}, Ljava/lang/Math;->max(FF)F

    .line 173
    .line 174
    .line 175
    move-result v1

    .line 176
    div-float v1, p1, v1

    .line 177
    .line 178
    iput p1, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->E:F

    .line 179
    .line 180
    iget-object p1, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->k:Landroid/graphics/Matrix;

    .line 181
    .line 182
    iget v2, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->C:F

    .line 183
    .line 184
    iget v3, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->D:F

    .line 185
    .line 186
    invoke-virtual {p1, v1, v1, v2, v3}, Landroid/graphics/Matrix;->postScale(FFFF)Z

    .line 187
    .line 188
    .line 189
    invoke-virtual {v0}, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->d()V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v0}, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->g()V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 196
    .line 197
    .line 198
    :cond_3
    :goto_1
    return-void

    .line 199
    :pswitch_7
    sget v1, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->E0:I

    .line 200
    .line 201
    check-cast v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;

    .line 202
    .line 203
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 204
    .line 205
    .line 206
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    check-cast p1, Ljava/lang/Float;

    .line 211
    .line 212
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 213
    .line 214
    .line 215
    move-result p1

    .line 216
    iput p1, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->l0:F

    .line 217
    .line 218
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 219
    .line 220
    .line 221
    return-void

    .line 222
    :pswitch_8
    check-cast v0, LR3/f;

    .line 223
    .line 224
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 225
    .line 226
    .line 227
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object p1

    .line 231
    check-cast p1, Ljava/lang/Float;

    .line 232
    .line 233
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 234
    .line 235
    .line 236
    move-result p1

    .line 237
    iput p1, v0, LR3/f;->v:F

    .line 238
    .line 239
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 240
    .line 241
    .line 242
    return-void

    .line 243
    :pswitch_9
    check-cast v0, Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 244
    .line 245
    iget-object p1, v0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->k:LL3/f;

    .line 246
    .line 247
    sget-object v1, LL3/f;->m:LL3/f;

    .line 248
    .line 249
    if-eq p1, v1, :cond_4

    .line 250
    .line 251
    goto :goto_2

    .line 252
    :cond_4
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 253
    .line 254
    const/16 v1, 0x1f

    .line 255
    .line 256
    if-lt p1, v1, :cond_5

    .line 257
    .line 258
    invoke-virtual {v0}, Landroid/view/View;->getAlpha()F

    .line 259
    .line 260
    .line 261
    move-result p1

    .line 262
    iget-object v0, v0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 263
    .line 264
    iget-object v0, v0, Lcom/anagh/openliquid/internal/Launcher;->pullDetector:Lw3/W;

    .line 265
    .line 266
    invoke-virtual {v0, p1}, Lw3/W;->g(F)V

    .line 267
    .line 268
    .line 269
    :cond_5
    :goto_2
    return-void

    .line 270
    :pswitch_a
    check-cast v0, LD3/s;

    .line 271
    .line 272
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 273
    .line 274
    .line 275
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object p1

    .line 279
    check-cast p1, Ljava/lang/Float;

    .line 280
    .line 281
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 282
    .line 283
    .line 284
    move-result p1

    .line 285
    invoke-virtual {v0, p1}, LD3/s;->b(F)V

    .line 286
    .line 287
    .line 288
    return-void

    .line 289
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 290
    .line 291
    .line 292
.end method
