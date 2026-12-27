.class public final LB3/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA3/d;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/view/ViewGroup;


# direct methods
.method public synthetic constructor <init>(Landroid/view/ViewGroup;I)V
    .locals 0

    .line 1
    iput p2, p0, LB3/q;->a:I

    iput-object p1, p0, LB3/q;->b:Landroid/view/ViewGroup;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(LA3/e;)V
    .locals 5

    .line 1
    sget-object v0, LA3/e;->o:LA3/e;

    .line 2
    .line 3
    sget-object v1, LA3/e;->k:LA3/e;

    .line 4
    .line 5
    iget-object v2, p0, LB3/q;->b:Landroid/view/ViewGroup;

    .line 6
    .line 7
    sget-object v3, LA3/e;->l:LA3/e;

    .line 8
    .line 9
    iget v4, p0, LB3/q;->a:I

    .line 10
    .line 11
    packed-switch v4, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    check-cast v2, Lo3/d;

    .line 18
    .line 19
    if-ne p1, v3, :cond_0

    .line 20
    .line 21
    invoke-virtual {v2}, Lo3/d;->y()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    if-ne p1, v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v2}, Lo3/d;->w()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2}, Lo3/d;->A()V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    if-ne p1, v0, :cond_2

    .line 35
    .line 36
    invoke-virtual {v2}, Lo3/d;->G()V

    .line 37
    .line 38
    .line 39
    iget-object p1, v2, Lo3/d;->q:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/util/CustomZoomButton;->setVisibility(I)V

    .line 43
    .line 44
    .line 45
    iget-object p1, v2, Lo3/d;->p:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/util/CustomZoomButton;->setVisibility(I)V

    .line 48
    .line 49
    .line 50
    :cond_2
    :goto_0
    return-void

    .line 51
    :pswitch_0
    check-cast v2, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;

    .line 52
    .line 53
    if-ne p1, v3, :cond_3

    .line 54
    .line 55
    sget-object p1, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->H0:Landroid/view/animation/PathInterpolator;

    .line 56
    .line 57
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->z()V

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    if-ne p1, v1, :cond_4

    .line 62
    .line 63
    sget-object p1, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->H0:Landroid/view/animation/PathInterpolator;

    .line 64
    .line 65
    const/high16 p1, 0x3f800000    # 1.0f

    .line 66
    .line 67
    invoke-virtual {v2, p1}, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->H(F)V

    .line 68
    .line 69
    .line 70
    iget-object p1, v2, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->b0:Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;

    .line 71
    .line 72
    if-eqz p1, :cond_4

    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-eqz p1, :cond_4

    .line 79
    .line 80
    iget-object p1, v2, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->b0:Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;

    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 83
    .line 84
    .line 85
    :cond_4
    :goto_1
    return-void

    .line 86
    :pswitch_1
    check-cast v2, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;

    .line 87
    .line 88
    if-ne p1, v3, :cond_5

    .line 89
    .line 90
    sget p1, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;->u0:I

    .line 91
    .line 92
    new-instance p1, LB3/n;

    .line 93
    .line 94
    const/4 v0, 0x1

    .line 95
    invoke-direct {p1, v2, v0}, LB3/n;-><init>(Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;I)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v2, p1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 99
    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_5
    if-ne p1, v1, :cond_6

    .line 103
    .line 104
    iget-object p1, v2, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;->V:Lcom/anagh/openliquid/internal/Launcher;

    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->cancelShakingAnimation()V

    .line 107
    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_6
    if-ne p1, v0, :cond_7

    .line 111
    .line 112
    iget-object p1, v2, Lcom/anagh/openliquid/internal/widget/WidgetsContainerView;->V:Lcom/anagh/openliquid/internal/Launcher;

    .line 113
    .line 114
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->onShakingAllApps()V

    .line 115
    .line 116
    .line 117
    :cond_7
    :goto_2
    return-void

    .line 118
    nop

    .line 119
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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

.method public b(F)V
    .locals 1

    .line 1
    iget v0, p0, LB3/q;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :pswitch_0
    sget-object v0, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->H0:Landroid/view/animation/PathInterpolator;

    .line 8
    .line 9
    iget-object v0, p0, LB3/q;->b:Landroid/view/ViewGroup;

    .line 10
    .line 11
    check-cast v0, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->H(F)V

    .line 14
    .line 15
    .line 16
    iget-object p1, v0, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->b0:Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    iget-object p1, v0, Lcom/anagh/openliquid/internal/editscreen/SlidingUpCustomizeColorIconStyle;->b0:Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final c(F)V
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
