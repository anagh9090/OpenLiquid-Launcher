.class public Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;
.super Lcom/anagh/openliquid/activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public K:Landroid/view/View;

.field public L:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

.field public M:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

.field public N:Landroidx/appcompat/widget/AppCompatImageView;

.field public O:Landroidx/appcompat/widget/AppCompatImageView;

.field public P:Landroidx/appcompat/widget/AppCompatCheckBox;

.field public Q:Landroidx/appcompat/widget/AppCompatCheckBox;

.field public R:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

.field public S:Landroid/content/SharedPreferences;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/anagh/openliquid/activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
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


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->N:Landroidx/appcompat/widget/AppCompatImageView;

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    const/4 v1, 0x0

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v2, 0x4

    .line 10
    :goto_0
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->O:Landroidx/appcompat/widget/AppCompatImageView;

    .line 14
    .line 15
    if-eqz p2, :cond_1

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_1
    const/4 v0, 0x0

    .line 19
    :goto_1
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 20
    .line 21
    .line 22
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

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/anagh/openliquid/activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d0029

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    const p1, 0x7f1200e3

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/activity/BaseActivity;->K(I)V

    .line 14
    .line 15
    .line 16
    invoke-static {p0}, Le5/b;->x(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->S:Landroid/content/SharedPreferences;

    .line 21
    .line 22
    const p1, 0x7f0a0367

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->K:Landroid/view/View;

    .line 30
    .line 31
    const p1, 0x7f0a00e7

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 39
    .line 40
    iput-object p1, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->L:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 41
    .line 42
    const p1, 0x7f0a00e6

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 50
    .line 51
    iput-object p1, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->M:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 52
    .line 53
    const p1, 0x7f0a020f

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Landroidx/appcompat/widget/AppCompatImageView;

    .line 61
    .line 62
    iput-object p1, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->N:Landroidx/appcompat/widget/AppCompatImageView;

    .line 63
    .line 64
    const p1, 0x7f0a03ba

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, Landroidx/appcompat/widget/AppCompatImageView;

    .line 72
    .line 73
    iput-object p1, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->O:Landroidx/appcompat/widget/AppCompatImageView;

    .line 74
    .line 75
    const p1, 0x7f0a020e

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    check-cast p1, Landroidx/appcompat/widget/AppCompatCheckBox;

    .line 83
    .line 84
    iput-object p1, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->P:Landroidx/appcompat/widget/AppCompatCheckBox;

    .line 85
    .line 86
    const p1, 0x7f0a0492

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    check-cast p1, Landroidx/appcompat/widget/AppCompatCheckBox;

    .line 94
    .line 95
    iput-object p1, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->Q:Landroidx/appcompat/widget/AppCompatCheckBox;

    .line 96
    .line 97
    const p1, 0x7f0a011d

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    check-cast p1, Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 105
    .line 106
    iput-object p1, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->R:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 107
    .line 108
    invoke-static {p0}, Lcom/bumptech/glide/d;->F(Landroid/content/Context;)Z

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    iget-object v0, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->K:Landroid/view/View;

    .line 113
    .line 114
    xor-int/lit8 v1, p1, 0x1

    .line 115
    .line 116
    invoke-virtual {p0, v0, v1}, Lcom/anagh/openliquid/activity/BaseActivity;->H(Landroid/view/View;Z)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/activity/BaseActivity;->I(Z)V

    .line 120
    .line 121
    .line 122
    if-eqz p1, :cond_0

    .line 123
    .line 124
    const v0, 0x7f06001e

    .line 125
    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_0
    const v0, 0x7f06001d

    .line 129
    .line 130
    .line 131
    :goto_0
    invoke-static {p0, v0}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-eqz p1, :cond_1

    .line 136
    .line 137
    const v1, 0x7f06032b

    .line 138
    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_1
    const v1, 0x7f06032c

    .line 142
    .line 143
    .line 144
    :goto_1
    invoke-static {p0, v1}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    iget-object v2, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->K:Landroid/view/View;

    .line 149
    .line 150
    invoke-virtual {v2, v0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 151
    .line 152
    .line 153
    iget-object v0, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->L:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 154
    .line 155
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->setDarkModeBackgroundColor(I)V

    .line 156
    .line 157
    .line 158
    iget-object v0, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->M:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 159
    .line 160
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->setDarkModeBackgroundColor(I)V

    .line 161
    .line 162
    .line 163
    iget-object v0, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->P:Landroidx/appcompat/widget/AppCompatCheckBox;

    .line 164
    .line 165
    invoke-static {v0, p1}, Lcom/bumptech/glide/d;->Y(Landroidx/appcompat/widget/AppCompatCheckBox;Z)V

    .line 166
    .line 167
    .line 168
    iget-object v0, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->Q:Landroidx/appcompat/widget/AppCompatCheckBox;

    .line 169
    .line 170
    invoke-static {v0, p1}, Lcom/bumptech/glide/d;->Y(Landroidx/appcompat/widget/AppCompatCheckBox;Z)V

    .line 171
    .line 172
    .line 173
    iget-object v0, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->R:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 174
    .line 175
    invoke-static {v0, p1}, Lcom/bumptech/glide/d;->d0(Lcom/anagh/openliquid/internal/editscreen/SmoothButton;Z)V

    .line 176
    .line 177
    .line 178
    iget-object p1, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->R:Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 179
    .line 180
    new-instance v0, Lcom/anagh/openliquid/activity/e;

    .line 181
    .line 182
    const/4 v1, 0x2

    .line 183
    invoke-direct {v0, p0, v1}, Lcom/anagh/openliquid/activity/e;-><init>(Lcom/anagh/openliquid/activity/BaseActivity;I)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 187
    .line 188
    .line 189
    iget-object p1, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->P:Landroidx/appcompat/widget/AppCompatCheckBox;

    .line 190
    .line 191
    invoke-virtual {p1, p0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 192
    .line 193
    .line 194
    return-void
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

.method public final onStart()V
    .locals 5

    .line 1
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/bumptech/glide/c;->c(Landroid/content/Context;)Lcom/bumptech/glide/manager/p;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/manager/p;->d(Landroidx/fragment/app/FragmentActivity;)Lcom/bumptech/glide/o;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const v1, 0x7f0800ae

    .line 13
    .line 14
    .line 15
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/o;->r(Ljava/lang/Integer;)Lcom/bumptech/glide/l;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sget-object v1, LZ0/k;->b:LZ0/k;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lo1/a;->i(LZ0/k;)Lo1/a;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lcom/bumptech/glide/l;

    .line 30
    .line 31
    iget-object v2, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->N:Landroidx/appcompat/widget/AppCompatImageView;

    .line 32
    .line 33
    invoke-virtual {v0, v2}, Lcom/bumptech/glide/l;->S(Landroid/widget/ImageView;)V

    .line 34
    .line 35
    .line 36
    invoke-static {p0}, Lcom/bumptech/glide/c;->c(Landroid/content/Context;)Lcom/bumptech/glide/manager/p;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/manager/p;->d(Landroidx/fragment/app/FragmentActivity;)Lcom/bumptech/glide/o;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const v2, 0x7f0801e8

    .line 45
    .line 46
    .line 47
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v0, v2}, Lcom/bumptech/glide/o;->r(Ljava/lang/Integer;)Lcom/bumptech/glide/l;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0, v1}, Lo1/a;->i(LZ0/k;)Lo1/a;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Lcom/bumptech/glide/l;

    .line 60
    .line 61
    iget-object v1, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->O:Landroidx/appcompat/widget/AppCompatImageView;

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/l;->S(Landroid/widget/ImageView;)V

    .line 64
    .line 65
    .line 66
    const-string v0, "hide_navigation"

    .line 67
    .line 68
    const/4 v1, 0x1

    .line 69
    :try_start_0
    iget-object v2, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->S:Landroid/content/SharedPreferences;

    .line 70
    .line 71
    invoke-interface {v2, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 72
    .line 73
    .line 74
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    :catchall_0
    iget-object v0, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->P:Landroidx/appcompat/widget/AppCompatCheckBox;

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->N:Landroidx/appcompat/widget/AppCompatImageView;

    .line 81
    .line 82
    const/4 v2, 0x4

    .line 83
    const/4 v3, 0x0

    .line 84
    if-eqz v1, :cond_0

    .line 85
    .line 86
    const/4 v4, 0x0

    .line 87
    goto :goto_0

    .line 88
    :cond_0
    const/4 v4, 0x4

    .line 89
    :goto_0
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 90
    .line 91
    .line 92
    iget-object v0, p0, Lcom/anagh/openliquid/activity/StatusBarAndNotificationActivity;->O:Landroidx/appcompat/widget/AppCompatImageView;

    .line 93
    .line 94
    if-eqz v1, :cond_1

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_1
    const/4 v2, 0x0

    .line 98
    :goto_1
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 99
    .line 100
    .line 101
    return-void
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method
