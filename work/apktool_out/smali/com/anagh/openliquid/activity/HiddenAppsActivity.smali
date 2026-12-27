.class public Lcom/anagh/openliquid/activity/HiddenAppsActivity;
.super Lcom/anagh/openliquid/activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements LE3/i;
.implements LE3/l;
.implements LF3/d;


# static fields
.field public static final synthetic d0:I


# instance fields
.field public final K:Landroid/os/Handler;

.field public final L:Lh4/a;

.field public M:Landroid/content/Context;

.field public N:Lw3/k0;

.field public O:Lr0/s;

.field public P:I

.field public Q:Landroidx/recyclerview/widget/RecyclerView;

.field public R:Landroidx/recyclerview/widget/RecyclerView;

.field public S:Landroid/widget/LinearLayout;

.field public T:Landroidx/appcompat/widget/AppCompatImageView;

.field public U:Landroid/view/animation/Animation;

.field public V:Ljava/util/ArrayList;

.field public final W:Ljava/util/ArrayList;

.field public X:LE3/k;

.field public Y:LE3/n;

.field public Z:Ljava/util/ArrayList;

.field public a0:Ljava/util/ArrayList;

.field public final b0:Lcom/anagh/openliquid/activity/j;

.field public final c0:Lcom/anagh/openliquid/activity/j;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/anagh/openliquid/activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/Handler;

    .line 5
    .line 6
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->K:Landroid/os/Handler;

    .line 14
    .line 15
    new-instance v0, Lh4/a;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-direct {v0, v1}, Lh4/a;-><init>(I)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->L:Lh4/a;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    iput v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->P:I

    .line 25
    .line 26
    new-instance v0, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->V:Ljava/util/ArrayList;

    .line 32
    .line 33
    new-instance v0, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->W:Ljava/util/ArrayList;

    .line 39
    .line 40
    new-instance v0, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->Z:Ljava/util/ArrayList;

    .line 46
    .line 47
    new-instance v0, Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->a0:Ljava/util/ArrayList;

    .line 53
    .line 54
    new-instance v0, Lcom/anagh/openliquid/activity/j;

    .line 55
    .line 56
    const/4 v1, 0x0

    .line 57
    invoke-direct {v0, p0, v1}, Lcom/anagh/openliquid/activity/j;-><init>(Lcom/anagh/openliquid/activity/HiddenAppsActivity;I)V

    .line 58
    .line 59
    .line 60
    iput-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->b0:Lcom/anagh/openliquid/activity/j;

    .line 61
    .line 62
    new-instance v0, Lcom/anagh/openliquid/activity/j;

    .line 63
    .line 64
    const/4 v1, 0x1

    .line 65
    invoke-direct {v0, p0, v1}, Lcom/anagh/openliquid/activity/j;-><init>(Lcom/anagh/openliquid/activity/HiddenAppsActivity;I)V

    .line 66
    .line 67
    .line 68
    iput-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->c0:Lcom/anagh/openliquid/activity/j;

    .line 69
    .line 70
    return-void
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


# virtual methods
.method public final L()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->K:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->c0:Lcom/anagh/openliquid/activity/j;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->S:Landroid/widget/LinearLayout;

    .line 9
    .line 10
    const/16 v1, 0x8

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->T:Landroidx/appcompat/widget/AppCompatImageView;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/view/View;->clearAnimation()V

    .line 18
    .line 19
    .line 20
    return-void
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

.method public final M()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->Y:LE3/n;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->Z:Ljava/util/ArrayList;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->Z:Ljava/util/ArrayList;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 18
    .line 19
    .line 20
    :goto_0
    iget-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->Y:LE3/n;

    .line 21
    .line 22
    iget-object v0, v0, LE3/n;->p:Ljava/util/ArrayList;

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    :goto_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-ge v1, v2, :cond_2

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, LE3/h;

    .line 38
    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    iget-object v3, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->Z:Ljava/util/ArrayList;

    .line 42
    .line 43
    iget-object v2, v2, LE3/h;->c:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->N:Lw3/k0;

    .line 52
    .line 53
    const-string v1, "list_hidden_apps"

    .line 54
    .line 55
    iget-object v2, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->Z:Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-virtual {v0, v1, v2}, Lw3/k0;->j(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 58
    .line 59
    .line 60
    :cond_3
    return-void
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

.method public final e()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/BaseActivity;->F()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->K:Landroid/os/Handler;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->b0:Lcom/anagh/openliquid/activity/j;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    const-wide/16 v2, 0x1f4

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 14
    .line 15
    .line 16
    return-void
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

.method public final f()V
    .locals 0

    .line 1
    return-void
.end method

.method public final j(ILjava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    new-instance v0, LE3/h;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p3, p4}, LE3/h;-><init>(ILjava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 4
    .line 5
    .line 6
    iget p2, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->P:I

    .line 7
    .line 8
    add-int/lit8 p2, p2, -0x1

    .line 9
    .line 10
    const/4 p3, 0x0

    .line 11
    invoke-static {p3, p2}, Ljava/lang/Math;->max(II)I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    iput p2, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->P:I

    .line 16
    .line 17
    iget-object p2, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->X:LE3/k;

    .line 18
    .line 19
    invoke-virtual {p2, p1}, LE3/k;->u(I)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    invoke-virtual {p2, p1, v0}, LE3/k;->s(ILE3/h;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/BaseActivity;->F()V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->K:Landroid/os/Handler;

    .line 30
    .line 31
    iget-object p2, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->b0:Lcom/anagh/openliquid/activity/j;

    .line 32
    .line 33
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 34
    .line 35
    .line 36
    const-wide/16 p3, 0x1f4

    .line 37
    .line 38
    invoke-virtual {p1, p2, p3, p4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 39
    .line 40
    .line 41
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
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 10

    .line 1
    invoke-super {p0, p1}, Lcom/anagh/openliquid/activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const/16 v0, 0x200

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/view/Window;->clearFlags(I)V

    .line 11
    .line 12
    .line 13
    const p1, 0x7f0d0024

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 17
    .line 18
    .line 19
    const p1, 0x7f1200d5

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/activity/BaseActivity;->K(I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->M:Landroid/content/Context;

    .line 30
    .line 31
    new-instance v0, Lw3/k0;

    .line 32
    .line 33
    invoke-direct {v0, p1}, Lw3/k0;-><init>(Landroid/content/Context;)V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->N:Lw3/k0;

    .line 37
    .line 38
    const p1, 0x7f0a00b2

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    check-cast p1, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 46
    .line 47
    const v0, 0x7f0a0276

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 55
    .line 56
    iput-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->R:Landroidx/recyclerview/widget/RecyclerView;

    .line 57
    .line 58
    const v0, 0x7f0a0272

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 66
    .line 67
    iput-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->Q:Landroidx/recyclerview/widget/RecyclerView;

    .line 68
    .line 69
    const/4 v1, 0x0

    .line 70
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setNestedScrollingEnabled(Z)V

    .line 71
    .line 72
    .line 73
    iget-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->R:Landroidx/recyclerview/widget/RecyclerView;

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setNestedScrollingEnabled(Z)V

    .line 76
    .line 77
    .line 78
    const v0, 0x7f0a0338

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    check-cast v0, Landroidx/appcompat/widget/AppCompatImageView;

    .line 86
    .line 87
    iput-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->T:Landroidx/appcompat/widget/AppCompatImageView;

    .line 88
    .line 89
    const v0, 0x7f0a033b

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    check-cast v0, Landroid/widget/LinearLayout;

    .line 97
    .line 98
    iput-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->S:Landroid/widget/LinearLayout;

    .line 99
    .line 100
    const v0, 0x7f010027

    .line 101
    .line 102
    .line 103
    invoke-static {p0, v0}, Landroid/view/animation/AnimationUtils;->loadAnimation(Landroid/content/Context;I)Landroid/view/animation/Animation;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    iput-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->U:Landroid/view/animation/Animation;

    .line 108
    .line 109
    const v0, 0x7f0a0388

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    check-cast v0, Landroidx/core/widget/NestedScrollView;

    .line 117
    .line 118
    const v2, 0x7f0a00b0

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    const/4 v4, 0x1

    .line 126
    new-array v5, v4, [Landroid/view/View;

    .line 127
    .line 128
    aput-object v0, v5, v1

    .line 129
    .line 130
    invoke-virtual {p0, p1, v3, v5}, Lcom/anagh/openliquid/activity/BaseActivity;->J(Lcom/anagh/openliquid/internal/util/RealTimeBlurView;Landroid/view/View;[Landroid/view/View;)V

    .line 131
    .line 132
    .line 133
    new-instance p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 134
    .line 135
    invoke-direct {p1, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p1, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;->e1(I)V

    .line 139
    .line 140
    .line 141
    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 142
    .line 143
    invoke-direct {v0, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;->e1(I)V

    .line 147
    .line 148
    .line 149
    iget-object v3, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->R:Landroidx/recyclerview/widget/RecyclerView;

    .line 150
    .line 151
    invoke-virtual {v3, p1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Lr0/L;)V

    .line 152
    .line 153
    .line 154
    iget-object p1, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->Q:Landroidx/recyclerview/widget/RecyclerView;

    .line 155
    .line 156
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Lr0/L;)V

    .line 157
    .line 158
    .line 159
    iget-object p1, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->N:Lw3/k0;

    .line 160
    .line 161
    const-string v0, "list_hidden_apps"

    .line 162
    .line 163
    invoke-virtual {p1, v0}, Lw3/k0;->e(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    iput-object p1, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->Z:Ljava/util/ArrayList;

    .line 168
    .line 169
    const p1, 0x7f0a0243

    .line 170
    .line 171
    .line 172
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    if-eqz v0, :cond_0

    .line 177
    .line 178
    const/16 v3, 0x8

    .line 179
    .line 180
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 181
    .line 182
    .line 183
    :cond_0
    invoke-static {p0}, Lcom/bumptech/glide/d;->F(Landroid/content/Context;)Z

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    const v3, 0x7f0a0367

    .line 188
    .line 189
    .line 190
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    xor-int/lit8 v5, v0, 0x1

    .line 195
    .line 196
    invoke-virtual {p0, v3, v5}, Lcom/anagh/openliquid/activity/BaseActivity;->H(Landroid/view/View;Z)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/activity/BaseActivity;->I(Z)V

    .line 200
    .line 201
    .line 202
    if-eqz v0, :cond_1

    .line 203
    .line 204
    const v3, 0x7f06001e

    .line 205
    .line 206
    .line 207
    goto :goto_0

    .line 208
    :cond_1
    const v3, 0x7f06001d

    .line 209
    .line 210
    .line 211
    :goto_0
    invoke-static {p0, v3}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 212
    .line 213
    .line 214
    move-result v3

    .line 215
    if-eqz v0, :cond_2

    .line 216
    .line 217
    const v5, 0x7f060331

    .line 218
    .line 219
    .line 220
    goto :goto_1

    .line 221
    :cond_2
    const v5, 0x7f060332

    .line 222
    .line 223
    .line 224
    :goto_1
    invoke-static {p0, v5}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 225
    .line 226
    .line 227
    move-result v5

    .line 228
    if-eqz v0, :cond_3

    .line 229
    .line 230
    const v6, 0x7f060333

    .line 231
    .line 232
    .line 233
    goto :goto_2

    .line 234
    :cond_3
    const v6, 0x7f060334

    .line 235
    .line 236
    .line 237
    :goto_2
    invoke-static {p0, v6}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 238
    .line 239
    .line 240
    move-result v6

    .line 241
    if-eqz v0, :cond_4

    .line 242
    .line 243
    const v7, 0x7f06032f

    .line 244
    .line 245
    .line 246
    goto :goto_3

    .line 247
    :cond_4
    const v7, 0x7f060330

    .line 248
    .line 249
    .line 250
    :goto_3
    invoke-static {p0, v7}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 251
    .line 252
    .line 253
    move-result v7

    .line 254
    if-eqz v0, :cond_5

    .line 255
    .line 256
    const v8, 0x7f06032d

    .line 257
    .line 258
    .line 259
    goto :goto_4

    .line 260
    :cond_5
    const v8, 0x7f06032e

    .line 261
    .line 262
    .line 263
    :goto_4
    invoke-static {p0, v8}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 264
    .line 265
    .line 266
    move-result v8

    .line 267
    if-eqz v0, :cond_6

    .line 268
    .line 269
    const v9, 0x7f0602c2

    .line 270
    .line 271
    .line 272
    goto :goto_5

    .line 273
    :cond_6
    const v9, 0x7f0602c3

    .line 274
    .line 275
    .line 276
    :goto_5
    invoke-static {p0, v9}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 277
    .line 278
    .line 279
    move-result v9

    .line 280
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 281
    .line 282
    .line 283
    move-result-object v2

    .line 284
    if-eqz v2, :cond_7

    .line 285
    .line 286
    invoke-virtual {v2, v3}, Landroid/view/View;->setBackgroundColor(I)V

    .line 287
    .line 288
    .line 289
    :cond_7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 290
    .line 291
    .line 292
    move-result-object p1

    .line 293
    if-eqz p1, :cond_9

    .line 294
    .line 295
    if-eqz v0, :cond_8

    .line 296
    .line 297
    const v2, 0x7f080177

    .line 298
    .line 299
    .line 300
    goto :goto_6

    .line 301
    :cond_8
    const v2, 0x7f080176

    .line 302
    .line 303
    .line 304
    :goto_6
    invoke-virtual {p1, v2}, Landroid/view/View;->setBackgroundResource(I)V

    .line 305
    .line 306
    .line 307
    :cond_9
    const p1, 0x7f0a0474

    .line 308
    .line 309
    .line 310
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 311
    .line 312
    .line 313
    move-result-object p1

    .line 314
    check-cast p1, Landroid/widget/TextView;

    .line 315
    .line 316
    if-eqz p1, :cond_a

    .line 317
    .line 318
    invoke-virtual {p1, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 319
    .line 320
    .line 321
    :cond_a
    const p1, 0x7f0a0473

    .line 322
    .line 323
    .line 324
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 325
    .line 326
    .line 327
    move-result-object p1

    .line 328
    check-cast p1, Landroid/widget/TextView;

    .line 329
    .line 330
    if-eqz p1, :cond_b

    .line 331
    .line 332
    invoke-virtual {p1, v9}, Landroid/widget/TextView;->setTextColor(I)V

    .line 333
    .line 334
    .line 335
    invoke-static {v6}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 336
    .line 337
    .line 338
    move-result-object v2

    .line 339
    invoke-static {p1, v2}, Lcom/bumptech/glide/d;->P(Landroid/widget/TextView;Landroid/content/res/ColorStateList;)V

    .line 340
    .line 341
    .line 342
    :cond_b
    const p1, 0x7f0a0198

    .line 343
    .line 344
    .line 345
    const v2, 0x7f0a0190

    .line 346
    .line 347
    .line 348
    const v3, 0x7f0a019c

    .line 349
    .line 350
    .line 351
    const v5, 0x7f0a019b

    .line 352
    .line 353
    .line 354
    filled-new-array {v3, v5, p1, v2}, [I

    .line 355
    .line 356
    .line 357
    move-result-object p1

    .line 358
    const/4 v2, 0x0

    .line 359
    :goto_7
    const/4 v3, 0x4

    .line 360
    if-ge v2, v3, :cond_d

    .line 361
    .line 362
    aget v3, p1, v2

    .line 363
    .line 364
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 365
    .line 366
    .line 367
    move-result-object v3

    .line 368
    if-eqz v3, :cond_c

    .line 369
    .line 370
    invoke-virtual {v3, v8}, Landroid/view/View;->setBackgroundColor(I)V

    .line 371
    .line 372
    .line 373
    :cond_c
    add-int/2addr v2, v4

    .line 374
    goto :goto_7

    .line 375
    :cond_d
    const p1, 0x7f0a0465

    .line 376
    .line 377
    .line 378
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 379
    .line 380
    .line 381
    move-result-object p1

    .line 382
    check-cast p1, Landroid/widget/TextView;

    .line 383
    .line 384
    if-eqz p1, :cond_e

    .line 385
    .line 386
    invoke-virtual {p1, v7}, Landroid/widget/TextView;->setTextColor(I)V

    .line 387
    .line 388
    .line 389
    :cond_e
    const p1, 0x7f0a0456

    .line 390
    .line 391
    .line 392
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 393
    .line 394
    .line 395
    move-result-object p1

    .line 396
    check-cast p1, Landroid/widget/TextView;

    .line 397
    .line 398
    if-eqz p1, :cond_f

    .line 399
    .line 400
    invoke-virtual {p1, v7}, Landroid/widget/TextView;->setTextColor(I)V

    .line 401
    .line 402
    .line 403
    :cond_f
    iget-object p1, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->Y:LE3/n;

    .line 404
    .line 405
    if-eqz p1, :cond_10

    .line 406
    .line 407
    invoke-virtual {p1, v0}, LE3/n;->u(Z)V

    .line 408
    .line 409
    .line 410
    :cond_10
    iget-object p1, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->X:LE3/k;

    .line 411
    .line 412
    if-eqz p1, :cond_11

    .line 413
    .line 414
    invoke-virtual {p1, v0}, LE3/k;->v(Z)V

    .line 415
    .line 416
    .line 417
    :cond_11
    iget-object p1, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->S:Landroid/widget/LinearLayout;

    .line 418
    .line 419
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 420
    .line 421
    .line 422
    iget-object p1, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->T:Landroidx/appcompat/widget/AppCompatImageView;

    .line 423
    .line 424
    iget-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->U:Landroid/view/animation/Animation;

    .line 425
    .line 426
    invoke-virtual {p1, v0}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 427
    .line 428
    .line 429
    iget-object p1, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->K:Landroid/os/Handler;

    .line 430
    .line 431
    iget-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->c0:Lcom/anagh/openliquid/activity/j;

    .line 432
    .line 433
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 434
    .line 435
    .line 436
    const-wide/16 v2, 0x1770

    .line 437
    .line 438
    invoke-virtual {p1, v0, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 439
    .line 440
    .line 441
    iget-object p1, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->M:Landroid/content/Context;

    .line 442
    .line 443
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 444
    .line 445
    .line 446
    move-result-object p1

    .line 447
    const v0, 0x7f070137

    .line 448
    .line 449
    .line 450
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 451
    .line 452
    .line 453
    move-result p1

    .line 454
    iget-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->Z:Ljava/util/ArrayList;

    .line 455
    .line 456
    if-eqz v0, :cond_12

    .line 457
    .line 458
    new-instance v0, Ljava/util/ArrayList;

    .line 459
    .line 460
    iget-object v2, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->Z:Ljava/util/ArrayList;

    .line 461
    .line 462
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 463
    .line 464
    .line 465
    goto :goto_8

    .line 466
    :cond_12
    new-instance v0, Ljava/util/ArrayList;

    .line 467
    .line 468
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 469
    .line 470
    .line 471
    :goto_8
    new-instance v2, Lcom/anagh/openliquid/activity/k;

    .line 472
    .line 473
    invoke-direct {v2, p0, p1, v0, v1}, Lcom/anagh/openliquid/activity/k;-><init>(Lcom/anagh/openliquid/activity/BaseActivity;ILjava/util/ArrayList;I)V

    .line 474
    .line 475
    .line 476
    new-instance p1, Lp4/a;

    .line 477
    .line 478
    invoke-direct {p1, v2}, Lp4/a;-><init>(Ljava/util/concurrent/Callable;)V

    .line 479
    .line 480
    .line 481
    sget-object v0, Lt4/f;->b:Lf4/e;

    .line 482
    .line 483
    invoke-virtual {p1, v0}, Landroid/support/v4/media/session/i;->P(Lf4/e;)Lp4/b;

    .line 484
    .line 485
    .line 486
    move-result-object p1

    .line 487
    invoke-static {}, Lg4/b;->a()Lg4/e;

    .line 488
    .line 489
    .line 490
    move-result-object v0

    .line 491
    new-instance v2, Lcom/anagh/openliquid/activity/l;

    .line 492
    .line 493
    invoke-direct {v2, p0, v1}, Lcom/anagh/openliquid/activity/l;-><init>(Lcom/anagh/openliquid/activity/HiddenAppsActivity;I)V

    .line 494
    .line 495
    .line 496
    new-instance v1, Lcom/anagh/openliquid/activity/l;

    .line 497
    .line 498
    invoke-direct {v1, p0, v4}, Lcom/anagh/openliquid/activity/l;-><init>(Lcom/anagh/openliquid/activity/HiddenAppsActivity;I)V

    .line 499
    .line 500
    .line 501
    new-instance v3, Lm4/a;

    .line 502
    .line 503
    invoke-direct {v3, v2, v1, v4}, Lm4/a;-><init>(Lj4/b;Ljava/lang/Object;I)V

    .line 504
    .line 505
    .line 506
    :try_start_0
    new-instance v1, Lo4/b;

    .line 507
    .line 508
    invoke-direct {v1, v3, v0, v4}, Lo4/b;-><init>(Ljava/lang/Object;Lg4/e;I)V

    .line 509
    .line 510
    .line 511
    invoke-virtual {p1, v1}, Landroid/support/v4/media/session/i;->N(Lf4/f;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 512
    .line 513
    .line 514
    iget-object p1, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->L:Lh4/a;

    .line 515
    .line 516
    invoke-virtual {p1, v3}, Lh4/a;->a(Lh4/b;)Z

    .line 517
    .line 518
    .line 519
    return-void

    .line 520
    :catchall_0
    move-exception p1

    .line 521
    const-string v0, "subscribeActual failed"

    .line 522
    .line 523
    invoke-static {p1, v0, p1}, Lcom/google/android/gms/internal/ads/Up;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/NullPointerException;

    .line 524
    .line 525
    .line 526
    move-result-object p1

    .line 527
    throw p1

    .line 528
    :catch_0
    move-exception p1

    .line 529
    throw p1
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

.method public final onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->L:Lh4/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lh4/a;->d()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->K:Landroid/os/Handler;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->onDestroy()V

    .line 13
    .line 14
    .line 15
    return-void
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

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 2

    .line 1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x102002c

    .line 6
    .line 7
    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    invoke-static {p0}, Lc2/a;->S(Lcom/anagh/openliquid/activity/BaseActivity;)V

    .line 11
    .line 12
    .line 13
    const p1, 0x7f010020

    .line 14
    .line 15
    .line 16
    const v0, 0x7f010028

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p1, v0}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    return p1

    .line 24
    :cond_0
    invoke-super {p0, p1}, Landroid/app/Activity;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    return p1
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

.method public final onPause()V
    .locals 9

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->M()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->a0:Ljava/util/ArrayList;

    .line 5
    .line 6
    if-eqz v0, :cond_4

    .line 7
    .line 8
    iget-object v1, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->Z:Ljava/util/ArrayList;

    .line 9
    .line 10
    if-eqz v1, :cond_4

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_4

    .line 17
    .line 18
    new-instance v0, Landroid/content/Intent;

    .line 19
    .line 20
    const-string v1, "com.anagh.openliquid.ACTION_HIDDEN_APPS_IN_WORKSPACE"

    .line 21
    .line 22
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    new-instance v1, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    new-instance v2, Ljava/util/HashSet;

    .line 31
    .line 32
    iget-object v3, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->Z:Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v2, v3}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 35
    .line 36
    .line 37
    iget-object v3, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->a0:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    const/4 v5, 0x0

    .line 44
    const/4 v6, 0x0

    .line 45
    :cond_0
    :goto_0
    if-ge v6, v4, :cond_1

    .line 46
    .line 47
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v7

    .line 51
    add-int/lit8 v6, v6, 0x1

    .line 52
    .line 53
    check-cast v7, Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v2, v7}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v8

    .line 59
    if-nez v8, :cond_0

    .line 60
    .line 61
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    new-array v2, v5, [Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    check-cast v1, [Ljava/lang/String;

    .line 72
    .line 73
    const-string v2, "HIDDEN_APPS_UPDATED"

    .line 74
    .line 75
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[Ljava/lang/String;)Landroid/content/Intent;

    .line 76
    .line 77
    .line 78
    new-instance v1, Ljava/util/ArrayList;

    .line 79
    .line 80
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 81
    .line 82
    .line 83
    new-instance v2, Ljava/util/HashSet;

    .line 84
    .line 85
    iget-object v3, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->a0:Ljava/util/ArrayList;

    .line 86
    .line 87
    invoke-direct {v2, v3}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 88
    .line 89
    .line 90
    iget-object v3, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->Z:Ljava/util/ArrayList;

    .line 91
    .line 92
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    const/4 v6, 0x0

    .line 97
    :cond_2
    :goto_1
    if-ge v6, v4, :cond_3

    .line 98
    .line 99
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v7

    .line 103
    add-int/lit8 v6, v6, 0x1

    .line 104
    .line 105
    check-cast v7, Ljava/lang/String;

    .line 106
    .line 107
    invoke-virtual {v2, v7}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v8

    .line 111
    if-nez v8, :cond_2

    .line 112
    .line 113
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_3
    new-array v2, v5, [Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    check-cast v1, [Ljava/lang/String;

    .line 124
    .line 125
    const-string v2, "HIDDEN_APPS_REMOVED"

    .line 126
    .line 127
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[Ljava/lang/String;)Landroid/content/Intent;

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 138
    .line 139
    .line 140
    :cond_4
    invoke-super {p0}, Landroidx/fragment/app/FragmentActivity;->onPause()V

    .line 141
    .line 142
    .line 143
    return-void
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

.method public final onResume()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->N:Lw3/k0;

    .line 2
    .line 3
    const-string v1, "list_hidden_apps"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lw3/k0;->e(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->a0:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-super {p0}, Landroidx/fragment/app/FragmentActivity;->onResume()V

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

.method public final r(LE3/m;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->O:Lr0/s;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lr0/s;->t(LE3/m;)V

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

.method public final v(ILjava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    new-instance v0, LE3/h;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p3, p4}, LE3/h;-><init>(ILjava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 4
    .line 5
    .line 6
    iget p1, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->P:I

    .line 7
    .line 8
    add-int/lit8 p2, p1, 0x1

    .line 9
    .line 10
    iput p2, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->P:I

    .line 11
    .line 12
    iget-object p2, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->Y:LE3/n;

    .line 13
    .line 14
    invoke-virtual {p2, p1, v0}, LE3/n;->s(ILE3/h;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/BaseActivity;->F()V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->K:Landroid/os/Handler;

    .line 21
    .line 22
    iget-object p2, p0, Lcom/anagh/openliquid/activity/HiddenAppsActivity;->b0:Lcom/anagh/openliquid/activity/j;

    .line 23
    .line 24
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 25
    .line 26
    .line 27
    const-wide/16 p3, 0x1f4

    .line 28
    .line 29
    invoke-virtual {p1, p2, p3, p4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 30
    .line 31
    .line 32
    return-void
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
.end method
