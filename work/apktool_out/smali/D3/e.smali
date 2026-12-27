.class public final synthetic LD3/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:LD3/s;


# direct methods
.method public synthetic constructor <init>(LD3/s;I)V
    .locals 0

    .line 1
    iput p2, p0, LD3/e;->k:I

    iput-object p1, p0, LD3/e;->l:LD3/s;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, LD3/e;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LD3/e;->l:LD3/s;

    .line 7
    .line 8
    iget-object v0, v0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-virtual {v0, v1, v2}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void

    .line 18
    :pswitch_0
    iget-object v0, p0, LD3/e;->l:LD3/s;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    iput-boolean v1, v0, LD3/s;->G:Z

    .line 22
    .line 23
    iget v1, v0, LD3/s;->b0:I

    .line 24
    .line 25
    add-int/lit8 v1, v1, 0x1

    .line 26
    .line 27
    iput v1, v0, LD3/s;->b0:I

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    iput-object v1, v0, LD3/s;->d0:Ljava/util/List;

    .line 31
    .line 32
    iput-object v1, v0, LD3/s;->e0:Ljava/lang/String;

    .line 33
    .line 34
    iput-object v1, v0, LD3/s;->f0:Ljava/lang/String;

    .line 35
    .line 36
    iget-object v1, v0, LD3/s;->W:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 39
    .line 40
    .line 41
    iget-object v1, v0, LD3/s;->a0:Landroid/widget/ArrayAdapter;

    .line 42
    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    invoke-virtual {v1}, Landroid/widget/ArrayAdapter;->notifyDataSetChanged()V

    .line 46
    .line 47
    .line 48
    :cond_1
    iget-object v1, v0, LD3/s;->H:Lw3/F;

    .line 49
    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    invoke-virtual {v1}, Lw3/F;->e()V

    .line 53
    .line 54
    .line 55
    :cond_2
    invoke-virtual {v0}, LD3/s;->n()V

    .line 56
    .line 57
    .line 58
    iget-object v1, v0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 59
    .line 60
    const/high16 v2, 0x3f800000    # 1.0f

    .line 61
    .line 62
    const/4 v3, 0x0

    .line 63
    if-eqz v1, :cond_3

    .line 64
    .line 65
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 66
    .line 67
    .line 68
    iget-object v1, v0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 69
    .line 70
    invoke-virtual {v1, v3}, Landroid/view/View;->setTranslationX(F)V

    .line 71
    .line 72
    .line 73
    iget-object v1, v0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 74
    .line 75
    invoke-virtual {v1, v3}, Landroid/view/View;->setTranslationY(F)V

    .line 76
    .line 77
    .line 78
    iget-object v1, v0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 79
    .line 80
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 81
    .line 82
    .line 83
    iget-object v1, v0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 84
    .line 85
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 86
    .line 87
    .line 88
    iget-object v1, v0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 89
    .line 90
    invoke-virtual {v1, v3}, Landroid/view/View;->setRotationY(F)V

    .line 91
    .line 92
    .line 93
    :cond_3
    iget-object v1, v0, LD3/s;->o:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 94
    .line 95
    if-eqz v1, :cond_4

    .line 96
    .line 97
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 98
    .line 99
    .line 100
    :cond_4
    iget-object v1, v0, LD3/s;->p:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 101
    .line 102
    if-eqz v1, :cond_5

    .line 103
    .line 104
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 105
    .line 106
    .line 107
    :cond_5
    iget-object v1, v0, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 108
    .line 109
    if-eqz v1, :cond_6

    .line 110
    .line 111
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 112
    .line 113
    .line 114
    iget-object v1, v0, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 115
    .line 116
    invoke-virtual {v1, v3}, LD3/d;->setTranslationX(F)V

    .line 117
    .line 118
    .line 119
    iget-object v1, v0, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 120
    .line 121
    invoke-virtual {v1, v3}, Landroid/view/View;->setTranslationY(F)V

    .line 122
    .line 123
    .line 124
    iget-object v1, v0, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 125
    .line 126
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 127
    .line 128
    .line 129
    iget-object v1, v0, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 130
    .line 131
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 132
    .line 133
    .line 134
    iget-object v1, v0, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 135
    .line 136
    invoke-virtual {v1, v3}, Landroid/view/View;->setRotationY(F)V

    .line 137
    .line 138
    .line 139
    :cond_6
    iget-object v1, v0, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 140
    .line 141
    if-eqz v1, :cond_7

    .line 142
    .line 143
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 144
    .line 145
    .line 146
    iget-object v1, v0, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 147
    .line 148
    invoke-virtual {v1, v3}, LD3/d;->setTranslationX(F)V

    .line 149
    .line 150
    .line 151
    iget-object v1, v0, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 152
    .line 153
    invoke-virtual {v1, v3}, Landroid/view/View;->setTranslationY(F)V

    .line 154
    .line 155
    .line 156
    iget-object v1, v0, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 157
    .line 158
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 159
    .line 160
    .line 161
    iget-object v1, v0, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 162
    .line 163
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 164
    .line 165
    .line 166
    iget-object v1, v0, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 167
    .line 168
    invoke-virtual {v1, v3}, Landroid/view/View;->setRotationY(F)V

    .line 169
    .line 170
    .line 171
    :cond_7
    iget-object v1, v0, LD3/s;->x:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 172
    .line 173
    if-eqz v1, :cond_8

    .line 174
    .line 175
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 176
    .line 177
    .line 178
    :cond_8
    iget-object v1, v0, LD3/s;->y:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 179
    .line 180
    if-eqz v1, :cond_9

    .line 181
    .line 182
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 183
    .line 184
    .line 185
    :cond_9
    iget-object v1, v0, LD3/s;->u:Landroid/view/ViewGroup;

    .line 186
    .line 187
    if-eqz v1, :cond_a

    .line 188
    .line 189
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 190
    .line 191
    .line 192
    goto :goto_0

    .line 193
    :cond_a
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    instance-of v2, v1, Landroid/view/ViewGroup;

    .line 198
    .line 199
    if-eqz v2, :cond_b

    .line 200
    .line 201
    check-cast v1, Landroid/view/ViewGroup;

    .line 202
    .line 203
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 204
    .line 205
    .line 206
    :cond_b
    :goto_0
    return-void

    .line 207
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
