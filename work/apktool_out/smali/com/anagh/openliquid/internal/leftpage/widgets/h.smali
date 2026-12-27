.class public final synthetic Lcom/anagh/openliquid/internal/leftpage/widgets/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/anagh/openliquid/internal/appslibrary/x;
.implements LI3/r;


# instance fields
.field public final synthetic k:Landroid/view/View;

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Landroid/view/View;LE3/h;Landroid/content/ComponentName;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/h;->l:Ljava/lang/Object;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/h;->k:Landroid/view/View;

    iput-object p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/h;->m:Ljava/lang/Object;

    iput-object p4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/h;->n:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lg3/d;Ljava/util/ArrayList;Landroid/view/View;Lcom/anagh/openliquid/internal/b2;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/h;->l:Ljava/lang/Object;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/h;->m:Ljava/lang/Object;

    iput-object p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/h;->k:Landroid/view/View;

    iput-object p4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/h;->n:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/h;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/content/Context;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/h;->k:Landroid/view/View;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/h;->m:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, LE3/h;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/h;->n:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v3, Landroid/content/ComponentName;

    .line 14
    .line 15
    invoke-static {v0, v1, v2, v3}, Lcom/anagh/openliquid/internal/leftpage/widgets/i;->a(Landroid/content/Context;Landroid/view/View;LE3/h;Landroid/content/ComponentName;)V

    .line 16
    .line 17
    .line 18
    return-void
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

.method public b(I)V
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/h;->l:Ljava/lang/Object;

    .line 3
    .line 4
    check-cast v1, Lg3/d;

    .line 5
    .line 6
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/h;->m:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v2, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Ljava/lang/Integer;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/h;->k:Landroid/view/View;

    .line 21
    .line 22
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Lcom/anagh/openliquid/internal/L;

    .line 27
    .line 28
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    invoke-interface {v4}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    check-cast v4, Lcom/anagh/openliquid/internal/CellLayout;

    .line 37
    .line 38
    invoke-virtual {v4, v2}, Lcom/anagh/openliquid/internal/CellLayout;->x(Landroid/view/View;)V

    .line 39
    .line 40
    .line 41
    iget-object v5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/h;->n:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v5, Lcom/anagh/openliquid/internal/b2;

    .line 44
    .line 45
    const v6, 0x7f120025

    .line 46
    .line 47
    .line 48
    if-ne p1, v6, :cond_3

    .line 49
    .line 50
    invoke-virtual {v2}, Landroid/view/View;->getLayoutDirection()I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-ne p1, v0, :cond_0

    .line 55
    .line 56
    iget p1, v5, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 57
    .line 58
    sub-int/2addr p1, v0

    .line 59
    iget v6, v5, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 60
    .line 61
    iget v7, v5, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 62
    .line 63
    invoke-virtual {v4, p1, v6, v0, v7}, Lcom/anagh/openliquid/internal/CellLayout;->v(IIII)Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-nez p1, :cond_1

    .line 68
    .line 69
    :cond_0
    iget p1, v5, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 70
    .line 71
    iget v6, v5, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 72
    .line 73
    add-int/2addr p1, v6

    .line 74
    iget v6, v5, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 75
    .line 76
    iget v7, v5, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 77
    .line 78
    invoke-virtual {v4, p1, v6, v0, v7}, Lcom/anagh/openliquid/internal/CellLayout;->v(IIII)Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-nez p1, :cond_2

    .line 83
    .line 84
    :cond_1
    iget p1, v3, Lcom/anagh/openliquid/internal/L;->a:I

    .line 85
    .line 86
    sub-int/2addr p1, v0

    .line 87
    iput p1, v3, Lcom/anagh/openliquid/internal/L;->a:I

    .line 88
    .line 89
    iget p1, v5, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 90
    .line 91
    sub-int/2addr p1, v0

    .line 92
    iput p1, v5, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 93
    .line 94
    :cond_2
    iget p1, v3, Lcom/anagh/openliquid/internal/L;->f:I

    .line 95
    .line 96
    add-int/2addr p1, v0

    .line 97
    iput p1, v3, Lcom/anagh/openliquid/internal/L;->f:I

    .line 98
    .line 99
    iget p1, v5, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 100
    .line 101
    add-int/2addr p1, v0

    .line 102
    iput p1, v5, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_3
    const v6, 0x7f120023

    .line 106
    .line 107
    .line 108
    if-ne p1, v6, :cond_4

    .line 109
    .line 110
    iget p1, v3, Lcom/anagh/openliquid/internal/L;->f:I

    .line 111
    .line 112
    sub-int/2addr p1, v0

    .line 113
    iput p1, v3, Lcom/anagh/openliquid/internal/L;->f:I

    .line 114
    .line 115
    iget p1, v5, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 116
    .line 117
    sub-int/2addr p1, v0

    .line 118
    iput p1, v5, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_4
    const v6, 0x7f120024

    .line 122
    .line 123
    .line 124
    if-ne p1, v6, :cond_6

    .line 125
    .line 126
    iget p1, v5, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 127
    .line 128
    iget v6, v5, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 129
    .line 130
    iget v7, v5, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 131
    .line 132
    add-int/2addr v6, v7

    .line 133
    iget v7, v5, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 134
    .line 135
    invoke-virtual {v4, p1, v6, v7, v0}, Lcom/anagh/openliquid/internal/CellLayout;->v(IIII)Z

    .line 136
    .line 137
    .line 138
    move-result p1

    .line 139
    if-nez p1, :cond_5

    .line 140
    .line 141
    iget p1, v3, Lcom/anagh/openliquid/internal/L;->b:I

    .line 142
    .line 143
    sub-int/2addr p1, v0

    .line 144
    iput p1, v3, Lcom/anagh/openliquid/internal/L;->b:I

    .line 145
    .line 146
    iget p1, v5, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 147
    .line 148
    sub-int/2addr p1, v0

    .line 149
    iput p1, v5, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 150
    .line 151
    :cond_5
    iget p1, v3, Lcom/anagh/openliquid/internal/L;->g:I

    .line 152
    .line 153
    add-int/2addr p1, v0

    .line 154
    iput p1, v3, Lcom/anagh/openliquid/internal/L;->g:I

    .line 155
    .line 156
    iget p1, v5, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 157
    .line 158
    add-int/2addr p1, v0

    .line 159
    iput p1, v5, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 160
    .line 161
    goto :goto_0

    .line 162
    :cond_6
    const v6, 0x7f120022

    .line 163
    .line 164
    .line 165
    if-ne p1, v6, :cond_7

    .line 166
    .line 167
    iget p1, v3, Lcom/anagh/openliquid/internal/L;->g:I

    .line 168
    .line 169
    sub-int/2addr p1, v0

    .line 170
    iput p1, v3, Lcom/anagh/openliquid/internal/L;->g:I

    .line 171
    .line 172
    iget p1, v5, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 173
    .line 174
    sub-int/2addr p1, v0

    .line 175
    iput p1, v5, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 176
    .line 177
    :cond_7
    :goto_0
    invoke-virtual {v4, v2}, Lcom/anagh/openliquid/internal/CellLayout;->w(Landroid/view/View;)V

    .line 178
    .line 179
    .line 180
    new-instance p1, Landroid/graphics/Rect;

    .line 181
    .line 182
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 183
    .line 184
    .line 185
    iget v3, v5, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 186
    .line 187
    iget v4, v5, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 188
    .line 189
    iget-object v1, v1, Lg3/d;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 190
    .line 191
    invoke-static {v1, v3, v4, p1}, Lcom/anagh/openliquid/internal/f;->a(Lcom/anagh/openliquid/internal/Launcher;IILandroid/graphics/Rect;)V

    .line 192
    .line 193
    .line 194
    move-object v6, v2

    .line 195
    check-cast v6, Lcom/anagh/openliquid/internal/a2;

    .line 196
    .line 197
    iget v8, p1, Landroid/graphics/Rect;->left:I

    .line 198
    .line 199
    iget v9, p1, Landroid/graphics/Rect;->top:I

    .line 200
    .line 201
    iget v10, p1, Landroid/graphics/Rect;->right:I

    .line 202
    .line 203
    iget v11, p1, Landroid/graphics/Rect;->bottom:I

    .line 204
    .line 205
    const/4 v7, 0x0

    .line 206
    invoke-virtual/range {v6 .. v11}, Landroid/appwidget/AppWidgetHostView;->updateAppWidgetSize(Landroid/os/Bundle;IIII)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v2}, Landroid/view/View;->requestLayout()V

    .line 210
    .line 211
    .line 212
    invoke-static {v1, v5}, Lcom/anagh/openliquid/internal/LauncherModel;->G(Landroid/content/Context;Lcom/anagh/openliquid/internal/i1;)V

    .line 213
    .line 214
    .line 215
    iget p1, v5, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 216
    .line 217
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    iget v2, v5, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 222
    .line 223
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    const/4 v3, 0x2

    .line 228
    new-array v3, v3, [Ljava/lang/Object;

    .line 229
    .line 230
    const/4 v4, 0x0

    .line 231
    aput-object p1, v3, v4

    .line 232
    .line 233
    aput-object v2, v3, v0

    .line 234
    .line 235
    const p1, 0x7f1202cf

    .line 236
    .line 237
    .line 238
    invoke-virtual {v1, p1, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    invoke-virtual {v0, p1}, Landroid/view/View;->announceForAccessibility(Ljava/lang/CharSequence;)V

    .line 247
    .line 248
    .line 249
    return-void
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
