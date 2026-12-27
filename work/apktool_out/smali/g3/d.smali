.class public final Lg3/d;
.super Landroid/view/View$AccessibilityDelegate;
.source "SourceFile"

# interfaces
.implements Lcom/anagh/openliquid/internal/c0;


# instance fields
.field public final k:Landroid/util/SparseArray;

.field public final l:Lcom/anagh/openliquid/internal/Launcher;

.field public m:LG/d;

.field public n:Landroid/view/ViewGroup;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/Launcher;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Landroid/view/View$AccessibilityDelegate;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/util/SparseArray;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lg3/d;->k:Landroid/util/SparseArray;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput-object v1, p0, Lg3/d;->m:LG/d;

    .line 13
    .line 14
    iput-object v1, p0, Lg3/d;->n:Landroid/view/ViewGroup;

    .line 15
    .line 16
    iput-object p1, p0, Lg3/d;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 17
    .line 18
    new-instance v1, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 19
    .line 20
    const v2, 0x7f12009a

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v2}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const v3, 0x7f0a005d

    .line 28
    .line 29
    .line 30
    invoke-direct {v1, v3, v2}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v3, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    new-instance v1, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 37
    .line 38
    const v2, 0x7f1200f1

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, v2}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const v3, 0x7f0a0051

    .line 46
    .line 47
    .line 48
    invoke-direct {v1, v3, v2}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v3, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    new-instance v1, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 55
    .line 56
    const v2, 0x7f12009b

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v2}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    const v3, 0x7f0a0062

    .line 64
    .line 65
    .line 66
    invoke-direct {v1, v3, v2}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v3, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    new-instance v1, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 73
    .line 74
    const v2, 0x7f120021

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1, v2}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    const v3, 0x7f0a0041

    .line 82
    .line 83
    .line 84
    invoke-direct {v1, v3, v2}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, v3, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    new-instance v1, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 91
    .line 92
    const v2, 0x7f120026

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, v2}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    const v3, 0x7f0a0058

    .line 100
    .line 101
    .line 102
    invoke-direct {v1, v3, v2}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0, v3, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    new-instance v1, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 109
    .line 110
    const v2, 0x7f12002a

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1, v2}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    const v3, 0x7f0a005b

    .line 118
    .line 119
    .line 120
    invoke-direct {v1, v3, v2}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v0, v3, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    new-instance v1, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 127
    .line 128
    const v2, 0x7f12002b

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1, v2}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    const v2, 0x7f0a005e

    .line 136
    .line 137
    .line 138
    invoke-direct {v1, v2, p1}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0, v2, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 142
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
.end method

.method public static b(Landroid/view/View;Lcom/anagh/openliquid/internal/b2;)Ljava/util/ArrayList;
    .locals 6

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    move-object v1, p0

    .line 7
    check-cast v1, Lcom/anagh/openliquid/internal/a2;

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/a2;->getAppWidgetInfo()Landroid/appwidget/AppWidgetProviderInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    goto/16 :goto_0

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-interface {p0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Lcom/anagh/openliquid/internal/CellLayout;

    .line 26
    .line 27
    iget v2, v1, Landroid/appwidget/AppWidgetProviderInfo;->resizeMode:I

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    and-int/2addr v2, v3

    .line 31
    if-eqz v2, :cond_3

    .line 32
    .line 33
    iget v2, p1, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 34
    .line 35
    iget v4, p1, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 36
    .line 37
    add-int/2addr v2, v4

    .line 38
    iget v4, p1, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 39
    .line 40
    iget v5, p1, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 41
    .line 42
    invoke-virtual {p0, v2, v4, v3, v5}, Lcom/anagh/openliquid/internal/CellLayout;->v(IIII)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-nez v2, :cond_1

    .line 47
    .line 48
    iget v2, p1, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 49
    .line 50
    sub-int/2addr v2, v3

    .line 51
    iget v4, p1, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 52
    .line 53
    iget v5, p1, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 54
    .line 55
    invoke-virtual {p0, v2, v4, v3, v5}, Lcom/anagh/openliquid/internal/CellLayout;->v(IIII)Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-eqz v2, :cond_2

    .line 60
    .line 61
    :cond_1
    const v2, 0x7f120025

    .line 62
    .line 63
    .line 64
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    :cond_2
    iget v2, p1, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 72
    .line 73
    iget v4, p1, Lcom/anagh/openliquid/internal/i1;->s:I

    .line 74
    .line 75
    if-le v2, v4, :cond_3

    .line 76
    .line 77
    if-le v2, v3, :cond_3

    .line 78
    .line 79
    const v2, 0x7f120023

    .line 80
    .line 81
    .line 82
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    :cond_3
    iget v1, v1, Landroid/appwidget/AppWidgetProviderInfo;->resizeMode:I

    .line 90
    .line 91
    and-int/lit8 v1, v1, 0x2

    .line 92
    .line 93
    if-eqz v1, :cond_6

    .line 94
    .line 95
    iget v1, p1, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 96
    .line 97
    iget v2, p1, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 98
    .line 99
    iget v4, p1, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 100
    .line 101
    add-int/2addr v2, v4

    .line 102
    iget v4, p1, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 103
    .line 104
    invoke-virtual {p0, v1, v2, v4, v3}, Lcom/anagh/openliquid/internal/CellLayout;->v(IIII)Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-nez v1, :cond_4

    .line 109
    .line 110
    iget v1, p1, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 111
    .line 112
    iget v2, p1, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 113
    .line 114
    sub-int/2addr v2, v3

    .line 115
    iget v4, p1, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 116
    .line 117
    invoke-virtual {p0, v1, v2, v4, v3}, Lcom/anagh/openliquid/internal/CellLayout;->v(IIII)Z

    .line 118
    .line 119
    .line 120
    move-result p0

    .line 121
    if-eqz p0, :cond_5

    .line 122
    .line 123
    :cond_4
    const p0, 0x7f120024

    .line 124
    .line 125
    .line 126
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    :cond_5
    iget p0, p1, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 134
    .line 135
    iget p1, p1, Lcom/anagh/openliquid/internal/i1;->t:I

    .line 136
    .line 137
    if-le p0, p1, :cond_6

    .line 138
    .line 139
    if-le p0, v3, :cond_6

    .line 140
    .line 141
    const p0, 0x7f120022

    .line 142
    .line 143
    .line 144
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    :cond_6
    :goto_0
    return-object v0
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


# virtual methods
.method public final C()V
    .locals 3

    .line 1
    iget-object v0, p0, Lg3/d;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragController()Lcom/anagh/openliquid/internal/d0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v0, v0, Lcom/anagh/openliquid/internal/d0;->m:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lg3/d;->m:LG/d;

    .line 14
    .line 15
    iget-object v1, p0, Lg3/d;->n:Landroid/view/ViewGroup;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-interface {v1, v2}, Lg3/c;->q(Z)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lg3/d;->n:Landroid/view/ViewGroup;

    .line 24
    .line 25
    :cond_0
    return-void
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final E(Lcom/anagh/openliquid/internal/m0;Ljava/lang/Object;)V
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

.method public final a(Lcom/anagh/openliquid/internal/i1;[I)J
    .locals 11

    .line 1
    iget-object v0, p0, Lg3/d;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->getScreenOrder()Ljava/util/ArrayList;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/O2;->getCurrentPage()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Ljava/lang/Long;

    .line 20
    .line 21
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 22
    .line 23
    .line 24
    move-result-wide v3

    .line 25
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Lcom/anagh/openliquid/internal/CellLayout;

    .line 30
    .line 31
    invoke-static {v3, v4}, Lcom/anagh/openliquid/internal/Workspace;->c1(J)Z

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    const/4 v6, 0x1

    .line 36
    const/4 v7, 0x0

    .line 37
    if-nez v5, :cond_0

    .line 38
    .line 39
    if-eqz v2, :cond_0

    .line 40
    .line 41
    iget v5, p1, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 42
    .line 43
    iget v8, p1, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 44
    .line 45
    invoke-virtual {v2, v5, v8, p2}, Lcom/anagh/openliquid/internal/CellLayout;->p(II[I)Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_0

    .line 50
    .line 51
    const/4 v2, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    const/4 v2, 0x0

    .line 54
    :goto_0
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->getFirstNormalPageIndex()I

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->getLastNormalPageIndex()I

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    :goto_1
    if-nez v2, :cond_2

    .line 63
    .line 64
    if-gt v5, v8, :cond_2

    .line 65
    .line 66
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 67
    .line 68
    .line 69
    move-result v9

    .line 70
    if-ge v5, v9, :cond_2

    .line 71
    .line 72
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    check-cast v2, Ljava/lang/Long;

    .line 77
    .line 78
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 79
    .line 80
    .line 81
    move-result-wide v3

    .line 82
    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    check-cast v2, Lcom/anagh/openliquid/internal/CellLayout;

    .line 87
    .line 88
    if-eqz v2, :cond_1

    .line 89
    .line 90
    iget v9, p1, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 91
    .line 92
    iget v10, p1, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 93
    .line 94
    invoke-virtual {v2, v9, v10, p2}, Lcom/anagh/openliquid/internal/CellLayout;->p(II[I)Z

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    if-eqz v2, :cond_1

    .line 99
    .line 100
    const/4 v2, 0x1

    .line 101
    goto :goto_2

    .line 102
    :cond_1
    const/4 v2, 0x0

    .line 103
    :goto_2
    add-int/lit8 v5, v5, 0x1

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_2
    if-eqz v2, :cond_3

    .line 107
    .line 108
    return-wide v3

    .line 109
    :cond_3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->w0()V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->F0()J

    .line 113
    .line 114
    .line 115
    move-result-wide v1

    .line 116
    invoke-virtual {v0, v1, v2}, Lcom/anagh/openliquid/internal/Workspace;->W0(J)Lcom/anagh/openliquid/internal/CellLayout;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    iget v3, p1, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 121
    .line 122
    iget p1, p1, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 123
    .line 124
    invoke-virtual {v0, v3, p1, p2}, Lcom/anagh/openliquid/internal/CellLayout;->p(II[I)Z

    .line 125
    .line 126
    .line 127
    return-wide v1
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

.method public final c(Landroid/view/View;Landroid/graphics/Rect;Ljava/lang/String;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lg3/d;->m:LG/d;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    new-array v1, v0, [I

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    const/4 v3, 0x0

    .line 10
    if-nez p2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    div-int/2addr p2, v0

    .line 17
    aput p2, v1, v3

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    div-int/2addr p2, v0

    .line 24
    aput p2, v1, v2

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {p2}, Landroid/graphics/Rect;->centerX()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    aput v0, v1, v3

    .line 32
    .line 33
    invoke-virtual {p2}, Landroid/graphics/Rect;->centerY()I

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    aput p2, v1, v2

    .line 38
    .line 39
    :goto_0
    iget-object p2, p0, Lg3/d;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 40
    .line 41
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0, p1, v1}, Lcom/anagh/openliquid/internal/DragLayer;->getDescendantCoordRelativeToSelf(Landroid/view/View;[I)F

    .line 46
    .line 47
    .line 48
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/Launcher;->getDragController()Lcom/anagh/openliquid/internal/d0;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    aget v0, v1, v3

    .line 56
    .line 57
    aget v4, v1, v2

    .line 58
    .line 59
    iget-object v5, p1, Lcom/anagh/openliquid/internal/d0;->d:[I

    .line 60
    .line 61
    invoke-virtual {p1, v0, v4, v5}, Lcom/anagh/openliquid/internal/d0;->g(II[I)Lcom/anagh/openliquid/internal/q0;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iget-object v4, p1, Lcom/anagh/openliquid/internal/d0;->k:Lcom/anagh/openliquid/internal/p0;

    .line 66
    .line 67
    aget v6, v5, v3

    .line 68
    .line 69
    iput v6, v4, Lcom/anagh/openliquid/internal/p0;->a:I

    .line 70
    .line 71
    aget v5, v5, v2

    .line 72
    .line 73
    iput v5, v4, Lcom/anagh/openliquid/internal/p0;->b:I

    .line 74
    .line 75
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/d0;->c(Lcom/anagh/openliquid/internal/q0;)V

    .line 76
    .line 77
    .line 78
    invoke-interface {v0}, Lcom/anagh/openliquid/internal/q0;->h()V

    .line 79
    .line 80
    .line 81
    aget v0, v1, v3

    .line 82
    .line 83
    int-to-float v0, v0

    .line 84
    aget v1, v1, v2

    .line 85
    .line 86
    int-to-float v1, v1

    .line 87
    invoke-virtual {p1, v0, v1}, Lcom/anagh/openliquid/internal/d0;->e(FF)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/d0;->f()V

    .line 91
    .line 92
    .line 93
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    if-nez p1, :cond_1

    .line 98
    .line 99
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {p1, p3}, Landroid/view/View;->announceForAccessibility(Ljava/lang/CharSequence;)V

    .line 104
    .line 105
    .line 106
    :cond_1
    return-void
    .line 107
    .line 108
    .line 109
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
.end method

.method public final onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 7

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    instance-of v0, v0, Lcom/anagh/openliquid/internal/i1;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto/16 :goto_1

    .line 13
    .line 14
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/anagh/openliquid/internal/i1;

    .line 19
    .line 20
    invoke-static {v0}, Lcom/anagh/openliquid/internal/DeleteDropTarget;->D(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    iget-object v2, p0, Lg3/d;->k:Landroid/util/SparseArray;

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    const v1, 0x7f0a005d

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 36
    .line 37
    invoke-virtual {p2, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-static {v1, v0}, Lcom/anagh/openliquid/internal/UninstallDropTarget;->F(Landroid/content/Context;Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    const v1, 0x7f0a0062

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    check-cast v1, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 58
    .line 59
    invoke-virtual {p2, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 60
    .line 61
    .line 62
    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 63
    .line 64
    .line 65
    invoke-static {v0}, Lcom/anagh/openliquid/internal/InfoDropTarget;->D(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-eqz v1, :cond_3

    .line 70
    .line 71
    const v1, 0x7f0a0051

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    check-cast v1, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 79
    .line 80
    invoke-virtual {p2, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 81
    .line 82
    .line 83
    :cond_3
    instance-of v1, v0, Lcom/anagh/openliquid/internal/W2;

    .line 84
    .line 85
    if-nez v1, :cond_4

    .line 86
    .line 87
    instance-of v1, v0, Lcom/anagh/openliquid/internal/b2;

    .line 88
    .line 89
    if-nez v1, :cond_4

    .line 90
    .line 91
    instance-of v1, v0, Lcom/anagh/openliquid/internal/P0;

    .line 92
    .line 93
    if-eqz v1, :cond_6

    .line 94
    .line 95
    :cond_4
    const v1, 0x7f0a0058

    .line 96
    .line 97
    .line 98
    invoke-virtual {v2, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    check-cast v1, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 103
    .line 104
    invoke-virtual {p2, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 105
    .line 106
    .line 107
    iget-wide v3, v0, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 108
    .line 109
    const-wide/16 v5, 0x0

    .line 110
    .line 111
    cmp-long v1, v3, v5

    .line 112
    .line 113
    if-ltz v1, :cond_5

    .line 114
    .line 115
    const p1, 0x7f0a005b

    .line 116
    .line 117
    .line 118
    invoke-virtual {v2, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    check-cast p1, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 123
    .line 124
    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 125
    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_5
    instance-of v1, v0, Lcom/anagh/openliquid/internal/b2;

    .line 129
    .line 130
    if-eqz v1, :cond_6

    .line 131
    .line 132
    move-object v1, v0

    .line 133
    check-cast v1, Lcom/anagh/openliquid/internal/b2;

    .line 134
    .line 135
    invoke-static {p1, v1}, Lg3/d;->b(Landroid/view/View;Lcom/anagh/openliquid/internal/b2;)Ljava/util/ArrayList;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    if-nez p1, :cond_6

    .line 144
    .line 145
    const p1, 0x7f0a005e

    .line 146
    .line 147
    .line 148
    invoke-virtual {v2, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    check-cast p1, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 153
    .line 154
    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 155
    .line 156
    .line 157
    :cond_6
    :goto_0
    instance-of p1, v0, Lcom/anagh/openliquid/internal/c;

    .line 158
    .line 159
    if-nez p1, :cond_8

    .line 160
    .line 161
    instance-of p1, v0, Lcom/anagh/openliquid/internal/Q2;

    .line 162
    .line 163
    if-eqz p1, :cond_7

    .line 164
    .line 165
    goto :goto_2

    .line 166
    :cond_7
    :goto_1
    return-void

    .line 167
    :cond_8
    :goto_2
    const p1, 0x7f0a0041

    .line 168
    .line 169
    .line 170
    invoke-virtual {v2, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    check-cast p1, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 175
    .line 176
    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 177
    .line 178
    .line 179
    return-void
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

.method public final performAccessibilityAction(Landroid/view/View;ILandroid/os/Bundle;)Z
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    move/from16 v7, p2

    .line 6
    .line 7
    invoke-virtual {v6}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    instance-of v0, v0, Lcom/anagh/openliquid/internal/i1;

    .line 12
    .line 13
    if-eqz v0, :cond_e

    .line 14
    .line 15
    invoke-virtual {v6}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    move-object v2, v0

    .line 20
    check-cast v2, Lcom/anagh/openliquid/internal/i1;

    .line 21
    .line 22
    const/4 v8, 0x1

    .line 23
    const v0, 0x7f0a005d

    .line 24
    .line 25
    .line 26
    iget-object v9, v1, Lg3/d;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 27
    .line 28
    if-ne v7, v0, :cond_0

    .line 29
    .line 30
    invoke-static {v9, v2, v6}, Lcom/anagh/openliquid/internal/DeleteDropTarget;->A(Lcom/anagh/openliquid/internal/Launcher;Lcom/anagh/openliquid/internal/i1;Landroid/view/View;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    const/4 v0, 0x1

    .line 34
    goto/16 :goto_5

    .line 35
    .line 36
    :cond_0
    const v0, 0x7f0a0051

    .line 37
    .line 38
    .line 39
    if-ne v7, v0, :cond_1

    .line 40
    .line 41
    invoke-static {v9, v2}, Lcom/anagh/openliquid/internal/InfoDropTarget;->A(Lcom/anagh/openliquid/internal/Launcher;Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    const v0, 0x7f0a0062

    .line 46
    .line 47
    .line 48
    if-ne v7, v0, :cond_2

    .line 49
    .line 50
    invoke-static {v9, v2}, Lcom/anagh/openliquid/internal/UninstallDropTarget;->D(Lcom/anagh/openliquid/internal/Launcher;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    goto/16 :goto_5

    .line 55
    .line 56
    :cond_2
    const/4 v0, 0x2

    .line 57
    const v3, 0x7f0a0058

    .line 58
    .line 59
    .line 60
    const/4 v4, 0x0

    .line 61
    if-ne v7, v3, :cond_8

    .line 62
    .line 63
    new-instance v3, LG/d;

    .line 64
    .line 65
    invoke-direct {v3}, LG/d;-><init>()V

    .line 66
    .line 67
    .line 68
    iput-object v3, v1, Lg3/d;->m:LG/d;

    .line 69
    .line 70
    iput-object v2, v3, LG/d;->c:Ljava/lang/Object;

    .line 71
    .line 72
    iput-object v6, v3, LG/d;->d:Ljava/lang/Object;

    .line 73
    .line 74
    iput v8, v3, LG/d;->b:I

    .line 75
    .line 76
    instance-of v5, v2, Lcom/anagh/openliquid/internal/P0;

    .line 77
    .line 78
    if-eqz v5, :cond_3

    .line 79
    .line 80
    iput v0, v3, LG/d;->b:I

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_3
    instance-of v0, v2, Lcom/anagh/openliquid/internal/b2;

    .line 84
    .line 85
    if-eqz v0, :cond_4

    .line 86
    .line 87
    const/4 v0, 0x3

    .line 88
    iput v0, v3, LG/d;->b:I

    .line 89
    .line 90
    :cond_4
    :goto_1
    new-instance v0, Lcom/anagh/openliquid/internal/J;

    .line 91
    .line 92
    invoke-direct {v0, v6, v2}, Lcom/anagh/openliquid/internal/J;-><init>(Landroid/view/View;Lcom/anagh/openliquid/internal/i1;)V

    .line 93
    .line 94
    .line 95
    new-instance v2, Landroid/graphics/Rect;

    .line 96
    .line 97
    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v9}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    invoke-virtual {v3, v6, v2}, Lcom/anagh/openliquid/internal/DragLayer;->getDescendantRectRelativeToSelf(Landroid/view/View;Landroid/graphics/Rect;)F

    .line 105
    .line 106
    .line 107
    invoke-virtual {v9}, Lcom/anagh/openliquid/internal/Launcher;->getDragController()Lcom/anagh/openliquid/internal/d0;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    invoke-virtual {v2}, Landroid/graphics/Rect;->centerX()I

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    invoke-virtual {v2}, Landroid/graphics/Rect;->centerY()I

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    iput v5, v3, Lcom/anagh/openliquid/internal/d0;->h:I

    .line 120
    .line 121
    iput v2, v3, Lcom/anagh/openliquid/internal/d0;->i:I

    .line 122
    .line 123
    const/4 v2, 0x0

    .line 124
    iput-object v2, v3, Lcom/anagh/openliquid/internal/d0;->t:Lcom/anagh/openliquid/internal/q0;

    .line 125
    .line 126
    invoke-virtual {v9}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Workspace;->getOpenFolder()Lcom/anagh/openliquid/internal/Folder;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    if-eqz v3, :cond_6

    .line 135
    .line 136
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Folder;->getItemsInReadingOrder()Ljava/util/ArrayList;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v5

    .line 144
    if-eqz v5, :cond_5

    .line 145
    .line 146
    iput-object v3, v1, Lg3/d;->n:Landroid/view/ViewGroup;

    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_5
    invoke-virtual {v9}, Lcom/anagh/openliquid/internal/Launcher;->closeFolder()V

    .line 150
    .line 151
    .line 152
    :cond_6
    :goto_2
    iget-object v3, v1, Lg3/d;->n:Landroid/view/ViewGroup;

    .line 153
    .line 154
    if-nez v3, :cond_7

    .line 155
    .line 156
    iput-object v2, v1, Lg3/d;->n:Landroid/view/ViewGroup;

    .line 157
    .line 158
    :cond_7
    iget-object v2, v1, Lg3/d;->n:Landroid/view/ViewGroup;

    .line 159
    .line 160
    invoke-interface {v2, v8}, Lg3/c;->q(Z)V

    .line 161
    .line 162
    .line 163
    iget-object v2, v1, Lg3/d;->n:Landroid/view/ViewGroup;

    .line 164
    .line 165
    invoke-interface {v2, v0, v8}, Lg3/c;->x(Lcom/anagh/openliquid/internal/J;Z)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v9}, Lcom/anagh/openliquid/internal/Launcher;->getDragController()Lcom/anagh/openliquid/internal/d0;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    iget-boolean v0, v0, Lcom/anagh/openliquid/internal/d0;->f:Z

    .line 173
    .line 174
    if-eqz v0, :cond_d

    .line 175
    .line 176
    invoke-virtual {v9}, Lcom/anagh/openliquid/internal/Launcher;->getDragController()Lcom/anagh/openliquid/internal/d0;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    iget-object v0, v0, Lcom/anagh/openliquid/internal/d0;->m:Ljava/util/ArrayList;

    .line 181
    .line 182
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    goto/16 :goto_4

    .line 186
    .line 187
    :cond_8
    const v3, 0x7f0a0041

    .line 188
    .line 189
    .line 190
    if-ne v7, v3, :cond_9

    .line 191
    .line 192
    new-array v5, v0, [I

    .line 193
    .line 194
    invoke-virtual {v1, v2, v5}, Lg3/d;->a(Lcom/anagh/openliquid/internal/i1;[I)J

    .line 195
    .line 196
    .line 197
    move-result-wide v3

    .line 198
    new-instance v0, Lcom/google/android/gms/internal/ads/oe;

    .line 199
    .line 200
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/oe;-><init>(Lg3/d;Lcom/anagh/openliquid/internal/i1;J[I)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v9, v8, v0}, Lcom/anagh/openliquid/internal/Launcher;->showWorkspace(ZLjava/lang/Runnable;)Z

    .line 204
    .line 205
    .line 206
    goto/16 :goto_0

    .line 207
    .line 208
    :cond_9
    const v3, 0x7f0a005b

    .line 209
    .line 210
    .line 211
    if-ne v7, v3, :cond_a

    .line 212
    .line 213
    invoke-virtual {v9}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Workspace;->getOpenFolder()Lcom/anagh/openliquid/internal/Folder;

    .line 218
    .line 219
    .line 220
    move-result-object v3

    .line 221
    invoke-virtual {v9, v3, v8}, Lcom/anagh/openliquid/internal/Launcher;->closeFolder(Lcom/anagh/openliquid/internal/Folder;Z)V

    .line 222
    .line 223
    .line 224
    move-object v11, v2

    .line 225
    check-cast v11, Lcom/anagh/openliquid/internal/W2;

    .line 226
    .line 227
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Folder;->getInfo()Lcom/anagh/openliquid/internal/P0;

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    invoke-virtual {v3, v11}, Lcom/anagh/openliquid/internal/P0;->g(Lcom/anagh/openliquid/internal/W2;)V

    .line 232
    .line 233
    .line 234
    new-array v0, v0, [I

    .line 235
    .line 236
    invoke-virtual {v1, v2, v0}, Lg3/d;->a(Lcom/anagh/openliquid/internal/i1;[I)J

    .line 237
    .line 238
    .line 239
    move-result-wide v14

    .line 240
    aget v16, v0, v4

    .line 241
    .line 242
    aget v17, v0, v8

    .line 243
    .line 244
    iget-object v10, v1, Lg3/d;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 245
    .line 246
    const-wide/16 v12, -0x64

    .line 247
    .line 248
    invoke-static/range {v10 .. v17}, Lcom/anagh/openliquid/internal/LauncherModel;->u(Landroid/content/Context;Lcom/anagh/openliquid/internal/i1;JJII)V

    .line 249
    .line 250
    .line 251
    new-instance v0, Landroid/os/Handler;

    .line 252
    .line 253
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 254
    .line 255
    .line 256
    new-instance v3, LA1/d;

    .line 257
    .line 258
    const/16 v5, 0x1d

    .line 259
    .line 260
    const/4 v9, 0x0

    .line 261
    invoke-direct {v3, v1, v2, v5, v9}, LA1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v0, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 265
    .line 266
    .line 267
    goto :goto_4

    .line 268
    :cond_a
    const v0, 0x7f0a005e

    .line 269
    .line 270
    .line 271
    if-ne v7, v0, :cond_d

    .line 272
    .line 273
    check-cast v2, Lcom/anagh/openliquid/internal/b2;

    .line 274
    .line 275
    invoke-static {v6, v2}, Lg3/d;->b(Landroid/view/View;Lcom/anagh/openliquid/internal/b2;)Ljava/util/ArrayList;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 280
    .line 281
    .line 282
    move-result v3

    .line 283
    new-array v5, v3, [Ljava/lang/CharSequence;

    .line 284
    .line 285
    const/4 v10, 0x0

    .line 286
    :goto_3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 287
    .line 288
    .line 289
    move-result v11

    .line 290
    if-ge v10, v11, :cond_b

    .line 291
    .line 292
    invoke-virtual {v0, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v11

    .line 296
    check-cast v11, Ljava/lang/Integer;

    .line 297
    .line 298
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 299
    .line 300
    .line 301
    move-result v11

    .line 302
    invoke-virtual {v9, v11}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 303
    .line 304
    .line 305
    move-result-object v11

    .line 306
    aput-object v11, v5, v10

    .line 307
    .line 308
    add-int/lit8 v10, v10, 0x1

    .line 309
    .line 310
    goto :goto_3

    .line 311
    :cond_b
    new-instance v10, Lcom/anagh/openliquid/internal/leftpage/widgets/h;

    .line 312
    .line 313
    invoke-direct {v10, v1, v0, v6, v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/h;-><init>(Lg3/d;Ljava/util/ArrayList;Landroid/view/View;Lcom/anagh/openliquid/internal/b2;)V

    .line 314
    .line 315
    .line 316
    invoke-static {v9}, Lcom/bumptech/glide/d;->E(Landroid/content/Context;)Z

    .line 317
    .line 318
    .line 319
    move-result v0

    .line 320
    if-nez v0, :cond_d

    .line 321
    .line 322
    if-nez v3, :cond_c

    .line 323
    .line 324
    goto :goto_4

    .line 325
    :cond_c
    const/4 v0, -0x1

    .line 326
    const v2, 0x7f12002b

    .line 327
    .line 328
    .line 329
    invoke-static {v9, v2, v5, v0, v10}, Lcom/bumptech/glide/d;->d(Landroid/content/Context;I[Ljava/lang/CharSequence;ILI3/r;)Landroidx/appcompat/app/h;

    .line 330
    .line 331
    .line 332
    :cond_d
    :goto_4
    const/4 v0, 0x0

    .line 333
    :goto_5
    if-eqz v0, :cond_e

    .line 334
    .line 335
    return v8

    .line 336
    :cond_e
    invoke-super/range {p0 .. p3}, Landroid/view/View$AccessibilityDelegate;->performAccessibilityAction(Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 337
    .line 338
    .line 339
    move-result v0

    .line 340
    return v0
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
.end method
