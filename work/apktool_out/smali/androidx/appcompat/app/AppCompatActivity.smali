.class public Landroidx/appcompat/app/AppCompatActivity;
.super Landroidx/fragment/app/FragmentActivity;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/app/k;


# instance fields
.field public F:Landroidx/appcompat/app/u;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/FragmentActivity;-><init>()V

    .line 2
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->o:Lcom/bumptech/glide/manager/w;

    iget-object v0, v0, Lcom/bumptech/glide/manager/w;->l:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/gms/ads/internal/util/D;

    .line 3
    new-instance v1, Landroidx/appcompat/app/i;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Landroidx/appcompat/app/i;-><init>(Landroidx/fragment/app/FragmentActivity;I)V

    const-string v2, "androidx:appcompat"

    invoke-virtual {v0, v2, v1}, Lcom/google/android/gms/ads/internal/util/D;->e(Ljava/lang/String;Lv0/c;)V

    .line 4
    new-instance v0, Landroidx/appcompat/app/j;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Landroidx/appcompat/app/j;-><init>(Landroidx/fragment/app/FragmentActivity;I)V

    invoke-virtual {p0, v0}, Landroidx/activity/ComponentActivity;->y(Ld/a;)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    .line 5
    invoke-direct {p0, p1}, Landroidx/fragment/app/FragmentActivity;-><init>(I)V

    .line 6
    iget-object p1, p0, Landroidx/activity/ComponentActivity;->o:Lcom/bumptech/glide/manager/w;

    iget-object p1, p1, Lcom/bumptech/glide/manager/w;->l:Ljava/lang/Object;

    check-cast p1, Lcom/google/android/gms/ads/internal/util/D;

    .line 7
    new-instance v0, Landroidx/appcompat/app/i;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Landroidx/appcompat/app/i;-><init>(Landroidx/fragment/app/FragmentActivity;I)V

    const-string v1, "androidx:appcompat"

    invoke-virtual {p1, v1, v0}, Lcom/google/android/gms/ads/internal/util/D;->e(Ljava/lang/String;Lv0/c;)V

    .line 8
    new-instance p1, Landroidx/appcompat/app/j;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, Landroidx/appcompat/app/j;-><init>(Landroidx/fragment/app/FragmentActivity;I)V

    invoke-virtual {p0, p1}, Landroidx/activity/ComponentActivity;->y(Ld/a;)V

    return-void
.end method


# virtual methods
.method public final D()Landroidx/appcompat/app/l;
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/AppCompatActivity;->F:Landroidx/appcompat/app/u;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Landroidx/appcompat/app/l;->k:Lr/f;

    .line 6
    .line 7
    new-instance v0, Landroidx/appcompat/app/u;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v0, p0, v1, p0, p0}, Landroidx/appcompat/app/u;-><init>(Landroid/content/Context;Landroid/view/Window;Landroidx/appcompat/app/k;Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Landroidx/appcompat/app/AppCompatActivity;->F:Landroidx/appcompat/app/u;

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/appcompat/app/AppCompatActivity;->F:Landroidx/appcompat/app/u;

    .line 16
    .line 17
    return-object v0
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

.method public final E()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "<this>"

    .line 10
    .line 11
    invoke-static {v0, v1}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const v2, 0x7f0a04a1

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v2, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0, v1}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const v2, 0x7f0a04a4

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v2, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {v0, v1}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const v1, 0x7f0a04a3

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    return-void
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

.method public final addContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->E()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->D()Landroidx/appcompat/app/l;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/appcompat/app/u;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/appcompat/app/u;->q()V

    .line 11
    .line 12
    .line 13
    iget-object v1, v0, Landroidx/appcompat/app/u;->D:Landroid/view/ViewGroup;

    .line 14
    .line 15
    const v2, 0x1020002

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Landroid/view/ViewGroup;

    .line 23
    .line 24
    invoke-virtual {v1, p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, v0, Landroidx/appcompat/app/u;->p:Landroidx/appcompat/app/q;

    .line 28
    .line 29
    iget-object p1, p1, Landroidx/appcompat/app/q;->k:Landroid/view/Window$Callback;

    .line 30
    .line 31
    invoke-interface {p1}, Landroid/view/Window$Callback;->onContentChanged()V

    .line 32
    .line 33
    .line 34
    return-void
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

.method public final attachBaseContext(Landroid/content/Context;)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->D()Landroidx/appcompat/app/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/appcompat/app/u;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    iput-boolean v1, v0, Landroidx/appcompat/app/u;->R:Z

    .line 9
    .line 10
    iget v2, v0, Landroidx/appcompat/app/u;->V:I

    .line 11
    .line 12
    const/16 v3, -0x64

    .line 13
    .line 14
    if-eq v2, v3, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/16 v2, -0x64

    .line 18
    .line 19
    :goto_0
    invoke-virtual {v0, p1, v2}, Landroidx/appcompat/app/u;->x(Landroid/content/Context;I)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    sget-boolean v2, Landroidx/appcompat/app/u;->l0:Z

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    instance-of v2, p1, Landroid/view/ContextThemeWrapper;

    .line 29
    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    invoke-static {p1, v0, v3}, Landroidx/appcompat/app/u;->n(Landroid/content/Context;ILandroid/content/res/Configuration;)Landroid/content/res/Configuration;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    :try_start_0
    move-object v4, p1

    .line 37
    check-cast v4, Landroid/view/ContextThemeWrapper;

    .line 38
    .line 39
    invoke-virtual {v4, v2}, Landroid/view/ContextThemeWrapper;->applyOverrideConfiguration(Landroid/content/res/Configuration;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    goto/16 :goto_7

    .line 43
    .line 44
    :catch_0
    nop

    .line 45
    :cond_1
    instance-of v2, p1, Lk/c;

    .line 46
    .line 47
    if-eqz v2, :cond_2

    .line 48
    .line 49
    invoke-static {p1, v0, v3}, Landroidx/appcompat/app/u;->n(Landroid/content/Context;ILandroid/content/res/Configuration;)Landroid/content/res/Configuration;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    :try_start_1
    move-object v4, p1

    .line 54
    check-cast v4, Lk/c;

    .line 55
    .line 56
    invoke-virtual {v4, v2}, Lk/c;->a(Landroid/content/res/Configuration;)V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    .line 57
    .line 58
    .line 59
    goto/16 :goto_7

    .line 60
    .line 61
    :catch_1
    nop

    .line 62
    :cond_2
    sget-boolean v2, Landroidx/appcompat/app/u;->k0:Z

    .line 63
    .line 64
    if-nez v2, :cond_3

    .line 65
    .line 66
    goto/16 :goto_7

    .line 67
    .line 68
    :cond_3
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 69
    .line 70
    new-instance v4, Landroid/content/res/Configuration;

    .line 71
    .line 72
    invoke-direct {v4}, Landroid/content/res/Configuration;-><init>()V

    .line 73
    .line 74
    .line 75
    const/4 v5, -0x1

    .line 76
    iput v5, v4, Landroid/content/res/Configuration;->uiMode:I

    .line 77
    .line 78
    const/4 v5, 0x0

    .line 79
    iput v5, v4, Landroid/content/res/Configuration;->fontScale:F

    .line 80
    .line 81
    invoke-virtual {p1, v4}, Landroid/content/Context;->createConfigurationContext(Landroid/content/res/Configuration;)Landroid/content/Context;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    invoke-virtual {v4}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 94
    .line 95
    .line 96
    move-result-object v6

    .line 97
    invoke-virtual {v6}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    iget v7, v6, Landroid/content/res/Configuration;->uiMode:I

    .line 102
    .line 103
    iput v7, v4, Landroid/content/res/Configuration;->uiMode:I

    .line 104
    .line 105
    invoke-virtual {v4, v6}, Landroid/content/res/Configuration;->equals(Landroid/content/res/Configuration;)Z

    .line 106
    .line 107
    .line 108
    move-result v7

    .line 109
    if-nez v7, :cond_1b

    .line 110
    .line 111
    new-instance v7, Landroid/content/res/Configuration;

    .line 112
    .line 113
    invoke-direct {v7}, Landroid/content/res/Configuration;-><init>()V

    .line 114
    .line 115
    .line 116
    iput v5, v7, Landroid/content/res/Configuration;->fontScale:F

    .line 117
    .line 118
    invoke-virtual {v4, v6}, Landroid/content/res/Configuration;->diff(Landroid/content/res/Configuration;)I

    .line 119
    .line 120
    .line 121
    move-result v5

    .line 122
    if-nez v5, :cond_4

    .line 123
    .line 124
    goto/16 :goto_2

    .line 125
    .line 126
    :cond_4
    iget v5, v4, Landroid/content/res/Configuration;->fontScale:F

    .line 127
    .line 128
    iget v8, v6, Landroid/content/res/Configuration;->fontScale:F

    .line 129
    .line 130
    cmpl-float v5, v5, v8

    .line 131
    .line 132
    if-eqz v5, :cond_5

    .line 133
    .line 134
    iput v8, v7, Landroid/content/res/Configuration;->fontScale:F

    .line 135
    .line 136
    :cond_5
    iget v5, v4, Landroid/content/res/Configuration;->mcc:I

    .line 137
    .line 138
    iget v8, v6, Landroid/content/res/Configuration;->mcc:I

    .line 139
    .line 140
    if-eq v5, v8, :cond_6

    .line 141
    .line 142
    iput v8, v7, Landroid/content/res/Configuration;->mcc:I

    .line 143
    .line 144
    :cond_6
    iget v5, v4, Landroid/content/res/Configuration;->mnc:I

    .line 145
    .line 146
    iget v8, v6, Landroid/content/res/Configuration;->mnc:I

    .line 147
    .line 148
    if-eq v5, v8, :cond_7

    .line 149
    .line 150
    iput v8, v7, Landroid/content/res/Configuration;->mnc:I

    .line 151
    .line 152
    :cond_7
    const/16 v5, 0x18

    .line 153
    .line 154
    if-lt v2, v5, :cond_8

    .line 155
    .line 156
    invoke-static {v4}, LB2/a;->d(Landroid/content/res/Configuration;)Landroid/os/LocaleList;

    .line 157
    .line 158
    .line 159
    move-result-object v5

    .line 160
    invoke-static {v6}, LB2/a;->d(Landroid/content/res/Configuration;)Landroid/os/LocaleList;

    .line 161
    .line 162
    .line 163
    move-result-object v8

    .line 164
    invoke-static {v5, v8}, LB2/a;->x(Landroid/os/LocaleList;Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v5

    .line 168
    if-nez v5, :cond_9

    .line 169
    .line 170
    invoke-static {v7, v8}, LB2/a;->o(Landroid/content/res/Configuration;Landroid/os/LocaleList;)V

    .line 171
    .line 172
    .line 173
    iget-object v5, v6, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 174
    .line 175
    iput-object v5, v7, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 176
    .line 177
    goto :goto_1

    .line 178
    :cond_8
    iget-object v5, v4, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 179
    .line 180
    iget-object v8, v6, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 181
    .line 182
    invoke-static {v5, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v5

    .line 186
    if-nez v5, :cond_9

    .line 187
    .line 188
    iget-object v5, v6, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 189
    .line 190
    iput-object v5, v7, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 191
    .line 192
    :cond_9
    :goto_1
    iget v5, v4, Landroid/content/res/Configuration;->touchscreen:I

    .line 193
    .line 194
    iget v8, v6, Landroid/content/res/Configuration;->touchscreen:I

    .line 195
    .line 196
    if-eq v5, v8, :cond_a

    .line 197
    .line 198
    iput v8, v7, Landroid/content/res/Configuration;->touchscreen:I

    .line 199
    .line 200
    :cond_a
    iget v5, v4, Landroid/content/res/Configuration;->keyboard:I

    .line 201
    .line 202
    iget v8, v6, Landroid/content/res/Configuration;->keyboard:I

    .line 203
    .line 204
    if-eq v5, v8, :cond_b

    .line 205
    .line 206
    iput v8, v7, Landroid/content/res/Configuration;->keyboard:I

    .line 207
    .line 208
    :cond_b
    iget v5, v4, Landroid/content/res/Configuration;->keyboardHidden:I

    .line 209
    .line 210
    iget v8, v6, Landroid/content/res/Configuration;->keyboardHidden:I

    .line 211
    .line 212
    if-eq v5, v8, :cond_c

    .line 213
    .line 214
    iput v8, v7, Landroid/content/res/Configuration;->keyboardHidden:I

    .line 215
    .line 216
    :cond_c
    iget v5, v4, Landroid/content/res/Configuration;->navigation:I

    .line 217
    .line 218
    iget v8, v6, Landroid/content/res/Configuration;->navigation:I

    .line 219
    .line 220
    if-eq v5, v8, :cond_d

    .line 221
    .line 222
    iput v8, v7, Landroid/content/res/Configuration;->navigation:I

    .line 223
    .line 224
    :cond_d
    iget v5, v4, Landroid/content/res/Configuration;->navigationHidden:I

    .line 225
    .line 226
    iget v8, v6, Landroid/content/res/Configuration;->navigationHidden:I

    .line 227
    .line 228
    if-eq v5, v8, :cond_e

    .line 229
    .line 230
    iput v8, v7, Landroid/content/res/Configuration;->navigationHidden:I

    .line 231
    .line 232
    :cond_e
    iget v5, v4, Landroid/content/res/Configuration;->orientation:I

    .line 233
    .line 234
    iget v8, v6, Landroid/content/res/Configuration;->orientation:I

    .line 235
    .line 236
    if-eq v5, v8, :cond_f

    .line 237
    .line 238
    iput v8, v7, Landroid/content/res/Configuration;->orientation:I

    .line 239
    .line 240
    :cond_f
    iget v5, v4, Landroid/content/res/Configuration;->screenLayout:I

    .line 241
    .line 242
    and-int/lit8 v5, v5, 0xf

    .line 243
    .line 244
    iget v8, v6, Landroid/content/res/Configuration;->screenLayout:I

    .line 245
    .line 246
    and-int/lit8 v8, v8, 0xf

    .line 247
    .line 248
    if-eq v5, v8, :cond_10

    .line 249
    .line 250
    iget v5, v7, Landroid/content/res/Configuration;->screenLayout:I

    .line 251
    .line 252
    or-int/2addr v5, v8

    .line 253
    iput v5, v7, Landroid/content/res/Configuration;->screenLayout:I

    .line 254
    .line 255
    :cond_10
    iget v5, v4, Landroid/content/res/Configuration;->screenLayout:I

    .line 256
    .line 257
    and-int/lit16 v5, v5, 0xc0

    .line 258
    .line 259
    iget v8, v6, Landroid/content/res/Configuration;->screenLayout:I

    .line 260
    .line 261
    and-int/lit16 v8, v8, 0xc0

    .line 262
    .line 263
    if-eq v5, v8, :cond_11

    .line 264
    .line 265
    iget v5, v7, Landroid/content/res/Configuration;->screenLayout:I

    .line 266
    .line 267
    or-int/2addr v5, v8

    .line 268
    iput v5, v7, Landroid/content/res/Configuration;->screenLayout:I

    .line 269
    .line 270
    :cond_11
    iget v5, v4, Landroid/content/res/Configuration;->screenLayout:I

    .line 271
    .line 272
    and-int/lit8 v5, v5, 0x30

    .line 273
    .line 274
    iget v8, v6, Landroid/content/res/Configuration;->screenLayout:I

    .line 275
    .line 276
    and-int/lit8 v8, v8, 0x30

    .line 277
    .line 278
    if-eq v5, v8, :cond_12

    .line 279
    .line 280
    iget v5, v7, Landroid/content/res/Configuration;->screenLayout:I

    .line 281
    .line 282
    or-int/2addr v5, v8

    .line 283
    iput v5, v7, Landroid/content/res/Configuration;->screenLayout:I

    .line 284
    .line 285
    :cond_12
    iget v5, v4, Landroid/content/res/Configuration;->screenLayout:I

    .line 286
    .line 287
    and-int/lit16 v5, v5, 0x300

    .line 288
    .line 289
    iget v8, v6, Landroid/content/res/Configuration;->screenLayout:I

    .line 290
    .line 291
    and-int/lit16 v8, v8, 0x300

    .line 292
    .line 293
    if-eq v5, v8, :cond_13

    .line 294
    .line 295
    iget v5, v7, Landroid/content/res/Configuration;->screenLayout:I

    .line 296
    .line 297
    or-int/2addr v5, v8

    .line 298
    iput v5, v7, Landroid/content/res/Configuration;->screenLayout:I

    .line 299
    .line 300
    :cond_13
    const/16 v5, 0x1a

    .line 301
    .line 302
    if-lt v2, v5, :cond_15

    .line 303
    .line 304
    invoke-static {v4}, Landroidx/appcompat/app/p;->b(Landroid/content/res/Configuration;)I

    .line 305
    .line 306
    .line 307
    move-result v5

    .line 308
    and-int/lit8 v5, v5, 0x3

    .line 309
    .line 310
    invoke-static {v6}, Landroidx/appcompat/app/p;->b(Landroid/content/res/Configuration;)I

    .line 311
    .line 312
    .line 313
    move-result v8

    .line 314
    and-int/lit8 v8, v8, 0x3

    .line 315
    .line 316
    if-eq v5, v8, :cond_14

    .line 317
    .line 318
    invoke-static {v7}, Landroidx/appcompat/app/p;->b(Landroid/content/res/Configuration;)I

    .line 319
    .line 320
    .line 321
    move-result v5

    .line 322
    invoke-static {v6}, Landroidx/appcompat/app/p;->b(Landroid/content/res/Configuration;)I

    .line 323
    .line 324
    .line 325
    move-result v8

    .line 326
    and-int/lit8 v8, v8, 0x3

    .line 327
    .line 328
    or-int/2addr v5, v8

    .line 329
    invoke-static {v7, v5}, Landroidx/appcompat/app/p;->p(Landroid/content/res/Configuration;I)V

    .line 330
    .line 331
    .line 332
    :cond_14
    invoke-static {v4}, Landroidx/appcompat/app/p;->b(Landroid/content/res/Configuration;)I

    .line 333
    .line 334
    .line 335
    move-result v5

    .line 336
    and-int/lit8 v5, v5, 0xc

    .line 337
    .line 338
    invoke-static {v6}, Landroidx/appcompat/app/p;->b(Landroid/content/res/Configuration;)I

    .line 339
    .line 340
    .line 341
    move-result v8

    .line 342
    and-int/lit8 v8, v8, 0xc

    .line 343
    .line 344
    if-eq v5, v8, :cond_15

    .line 345
    .line 346
    invoke-static {v7}, Landroidx/appcompat/app/p;->b(Landroid/content/res/Configuration;)I

    .line 347
    .line 348
    .line 349
    move-result v5

    .line 350
    invoke-static {v6}, Landroidx/appcompat/app/p;->b(Landroid/content/res/Configuration;)I

    .line 351
    .line 352
    .line 353
    move-result v8

    .line 354
    and-int/lit8 v8, v8, 0xc

    .line 355
    .line 356
    or-int/2addr v5, v8

    .line 357
    invoke-static {v7, v5}, Landroidx/appcompat/app/p;->p(Landroid/content/res/Configuration;I)V

    .line 358
    .line 359
    .line 360
    :cond_15
    iget v5, v4, Landroid/content/res/Configuration;->uiMode:I

    .line 361
    .line 362
    and-int/lit8 v5, v5, 0xf

    .line 363
    .line 364
    iget v8, v6, Landroid/content/res/Configuration;->uiMode:I

    .line 365
    .line 366
    and-int/lit8 v8, v8, 0xf

    .line 367
    .line 368
    if-eq v5, v8, :cond_16

    .line 369
    .line 370
    iget v5, v7, Landroid/content/res/Configuration;->uiMode:I

    .line 371
    .line 372
    or-int/2addr v5, v8

    .line 373
    iput v5, v7, Landroid/content/res/Configuration;->uiMode:I

    .line 374
    .line 375
    :cond_16
    iget v5, v4, Landroid/content/res/Configuration;->uiMode:I

    .line 376
    .line 377
    and-int/lit8 v5, v5, 0x30

    .line 378
    .line 379
    iget v8, v6, Landroid/content/res/Configuration;->uiMode:I

    .line 380
    .line 381
    and-int/lit8 v8, v8, 0x30

    .line 382
    .line 383
    if-eq v5, v8, :cond_17

    .line 384
    .line 385
    iget v5, v7, Landroid/content/res/Configuration;->uiMode:I

    .line 386
    .line 387
    or-int/2addr v5, v8

    .line 388
    iput v5, v7, Landroid/content/res/Configuration;->uiMode:I

    .line 389
    .line 390
    :cond_17
    iget v5, v4, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 391
    .line 392
    iget v8, v6, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 393
    .line 394
    if-eq v5, v8, :cond_18

    .line 395
    .line 396
    iput v8, v7, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 397
    .line 398
    :cond_18
    iget v5, v4, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 399
    .line 400
    iget v8, v6, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 401
    .line 402
    if-eq v5, v8, :cond_19

    .line 403
    .line 404
    iput v8, v7, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 405
    .line 406
    :cond_19
    iget v5, v4, Landroid/content/res/Configuration;->smallestScreenWidthDp:I

    .line 407
    .line 408
    iget v8, v6, Landroid/content/res/Configuration;->smallestScreenWidthDp:I

    .line 409
    .line 410
    if-eq v5, v8, :cond_1a

    .line 411
    .line 412
    iput v8, v7, Landroid/content/res/Configuration;->smallestScreenWidthDp:I

    .line 413
    .line 414
    :cond_1a
    iget v4, v4, Landroid/content/res/Configuration;->densityDpi:I

    .line 415
    .line 416
    iget v5, v6, Landroid/content/res/Configuration;->densityDpi:I

    .line 417
    .line 418
    if-eq v4, v5, :cond_1c

    .line 419
    .line 420
    iput v5, v7, Landroid/content/res/Configuration;->densityDpi:I

    .line 421
    .line 422
    goto :goto_2

    .line 423
    :cond_1b
    move-object v7, v3

    .line 424
    :cond_1c
    :goto_2
    invoke-static {p1, v0, v7}, Landroidx/appcompat/app/u;->n(Landroid/content/Context;ILandroid/content/res/Configuration;)Landroid/content/res/Configuration;

    .line 425
    .line 426
    .line 427
    move-result-object v0

    .line 428
    new-instance v4, Lk/c;

    .line 429
    .line 430
    const v5, 0x7f130243

    .line 431
    .line 432
    .line 433
    invoke-direct {v4, p1, v5}, Lk/c;-><init>(Landroid/content/Context;I)V

    .line 434
    .line 435
    .line 436
    invoke-virtual {v4, v0}, Lk/c;->a(Landroid/content/res/Configuration;)V

    .line 437
    .line 438
    .line 439
    :try_start_2
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 440
    .line 441
    .line 442
    move-result-object p1
    :try_end_2
    .catch Ljava/lang/NullPointerException; {:try_start_2 .. :try_end_2} :catch_4

    .line 443
    if-eqz p1, :cond_20

    .line 444
    .line 445
    invoke-virtual {v4}, Lk/c;->getTheme()Landroid/content/res/Resources$Theme;

    .line 446
    .line 447
    .line 448
    move-result-object p1

    .line 449
    const/16 v0, 0x1d

    .line 450
    .line 451
    if-lt v2, v0, :cond_1d

    .line 452
    .line 453
    invoke-static {p1}, LG/m;->a(Landroid/content/res/Resources$Theme;)V

    .line 454
    .line 455
    .line 456
    goto :goto_6

    .line 457
    :cond_1d
    const/16 v0, 0x17

    .line 458
    .line 459
    if-lt v2, v0, :cond_20

    .line 460
    .line 461
    sget-object v0, LG/b;->e:Ljava/lang/Object;

    .line 462
    .line 463
    monitor-enter v0

    .line 464
    :try_start_3
    sget-boolean v2, LG/b;->g:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 465
    .line 466
    if-nez v2, :cond_1e

    .line 467
    .line 468
    :try_start_4
    const-class v2, Landroid/content/res/Resources$Theme;

    .line 469
    .line 470
    const-string v5, "rebase"

    .line 471
    .line 472
    invoke-virtual {v2, v5, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 473
    .line 474
    .line 475
    move-result-object v2

    .line 476
    sput-object v2, LG/b;->f:Ljava/lang/reflect/Method;

    .line 477
    .line 478
    invoke-virtual {v2, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_4
    .catch Ljava/lang/NoSuchMethodException; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 479
    .line 480
    .line 481
    goto :goto_3

    .line 482
    :catchall_0
    move-exception p1

    .line 483
    goto :goto_5

    .line 484
    :catch_2
    :goto_3
    :try_start_5
    sput-boolean v1, LG/b;->g:Z

    .line 485
    .line 486
    :cond_1e
    sget-object v1, LG/b;->f:Ljava/lang/reflect/Method;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 487
    .line 488
    if-eqz v1, :cond_1f

    .line 489
    .line 490
    :try_start_6
    invoke-virtual {v1, p1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_6
    .catch Ljava/lang/IllegalAccessException; {:try_start_6 .. :try_end_6} :catch_3
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_6 .. :try_end_6} :catch_3
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 491
    .line 492
    .line 493
    goto :goto_4

    .line 494
    :catch_3
    :try_start_7
    sput-object v3, LG/b;->f:Ljava/lang/reflect/Method;

    .line 495
    .line 496
    :cond_1f
    :goto_4
    monitor-exit v0

    .line 497
    goto :goto_6

    .line 498
    :goto_5
    monitor-exit v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 499
    throw p1

    .line 500
    :catch_4
    :cond_20
    :goto_6
    move-object p1, v4

    .line 501
    :goto_7
    invoke-super {p0, p1}, Landroid/app/Activity;->attachBaseContext(Landroid/content/Context;)V

    .line 502
    .line 503
    .line 504
    return-void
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

.method public final closeOptionsMenu()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->D()Landroidx/appcompat/app/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/appcompat/app/u;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/appcompat/app/u;->v()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, v1}, Landroid/view/Window;->hasFeature(I)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-super {p0}, Landroid/app/Activity;->closeOptionsMenu()V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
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

.method public final dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->D()Landroidx/appcompat/app/l;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/appcompat/app/u;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/appcompat/app/u;->v()V

    .line 11
    .line 12
    .line 13
    invoke-super {p0, p1}, Landroidx/core/app/ComponentActivity;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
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

.method public final findViewById(I)Landroid/view/View;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->D()Landroidx/appcompat/app/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/appcompat/app/u;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/appcompat/app/u;->q()V

    .line 8
    .line 9
    .line 10
    iget-object v0, v0, Landroidx/appcompat/app/u;->o:Landroid/view/Window;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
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

.method public final getMenuInflater()Landroid/view/MenuInflater;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->D()Landroidx/appcompat/app/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/appcompat/app/u;

    .line 6
    .line 7
    iget-object v1, v0, Landroidx/appcompat/app/u;->s:Lk/h;

    .line 8
    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0}, Landroidx/appcompat/app/u;->v()V

    .line 12
    .line 13
    .line 14
    new-instance v1, Lk/h;

    .line 15
    .line 16
    iget-object v2, v0, Landroidx/appcompat/app/u;->r:Landroidx/appcompat/app/C;

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    invoke-virtual {v2}, Landroidx/appcompat/app/C;->q0()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v2, v0, Landroidx/appcompat/app/u;->n:Landroid/content/Context;

    .line 26
    .line 27
    :goto_0
    invoke-direct {v1, v2}, Lk/h;-><init>(Landroid/content/Context;)V

    .line 28
    .line 29
    .line 30
    iput-object v1, v0, Landroidx/appcompat/app/u;->s:Lk/h;

    .line 31
    .line 32
    :cond_1
    iget-object v0, v0, Landroidx/appcompat/app/u;->s:Lk/h;

    .line 33
    .line 34
    return-object v0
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
.end method

.method public final getResources()Landroid/content/res/Resources;
    .locals 1

    .line 1
    sget v0, Lm/R0;->a:I

    .line 2
    .line 3
    invoke-super {p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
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

.method public final invalidateOptionsMenu()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->D()Landroidx/appcompat/app/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/appcompat/app/l;->a()V

    .line 6
    .line 7
    .line 8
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
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/FragmentActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->D()Landroidx/appcompat/app/l;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroidx/appcompat/app/u;

    .line 9
    .line 10
    iget-boolean v0, p1, Landroidx/appcompat/app/u;->I:Z

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-boolean v0, p1, Landroidx/appcompat/app/u;->C:Z

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Landroidx/appcompat/app/u;->v()V

    .line 19
    .line 20
    .line 21
    iget-object v0, p1, Landroidx/appcompat/app/u;->r:Landroidx/appcompat/app/C;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object v1, v0, Landroidx/appcompat/app/C;->i:Landroid/content/Context;

    .line 26
    .line 27
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const/high16 v2, 0x7f050000

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/C;->t0(Z)V

    .line 38
    .line 39
    .line 40
    :cond_0
    invoke-static {}, Lm/x;->a()Lm/x;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p1, Landroidx/appcompat/app/u;->n:Landroid/content/Context;

    .line 45
    .line 46
    monitor-enter v0

    .line 47
    :try_start_0
    iget-object v2, v0, Lm/x;->a:Lm/q0;

    .line 48
    .line 49
    invoke-virtual {v2, v1}, Lm/q0;->l(Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    .line 52
    monitor-exit v0

    .line 53
    new-instance v0, Landroid/content/res/Configuration;

    .line 54
    .line 55
    iget-object v1, p1, Landroidx/appcompat/app/u;->n:Landroid/content/Context;

    .line 56
    .line 57
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-direct {v0, v1}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    .line 66
    .line 67
    .line 68
    iput-object v0, p1, Landroidx/appcompat/app/u;->U:Landroid/content/res/Configuration;

    .line 69
    .line 70
    const/4 v0, 0x0

    .line 71
    invoke-virtual {p1, v0}, Landroidx/appcompat/app/u;->i(Z)Z

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :catchall_0
    move-exception p1

    .line 76
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 77
    throw p1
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

.method public onContentChanged()V
    .locals 0

    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/FragmentActivity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->D()Landroidx/appcompat/app/l;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroidx/appcompat/app/l;->d()V

    .line 9
    .line 10
    .line 11
    return-void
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

.method public final onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p2}, Landroid/view/KeyEvent;->isCtrlPressed()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p2}, Landroid/view/KeyEvent;->getMetaState()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {v0}, Landroid/view/KeyEvent;->metaStateHasNoModifiers(I)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p2}, Landroid/view/KeyEvent;->getRepeatCount()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    invoke-virtual {p2}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-static {v0}, Landroid/view/KeyEvent;->isModifierKey(I)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    if-eqz v1, :cond_0

    .line 50
    .line 51
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0, p2}, Landroid/view/View;->dispatchKeyShortcutEvent(Landroid/view/KeyEvent;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_0

    .line 60
    .line 61
    const/4 p1, 0x1

    .line 62
    return p1

    .line 63
    :cond_0
    invoke-super {p0, p1, p2}, Landroid/app/Activity;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    return p1
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
.end method

.method public final onMenuItemSelected(ILandroid/view/MenuItem;)Z
    .locals 4

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/fragment/app/FragmentActivity;->onMenuItemSelected(ILandroid/view/MenuItem;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x1

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    goto/16 :goto_3

    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->D()Landroidx/appcompat/app/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Landroidx/appcompat/app/u;

    .line 15
    .line 16
    invoke-virtual {p1}, Landroidx/appcompat/app/u;->v()V

    .line 17
    .line 18
    .line 19
    iget-object p1, p1, Landroidx/appcompat/app/u;->r:Landroidx/appcompat/app/C;

    .line 20
    .line 21
    invoke-interface {p2}, Landroid/view/MenuItem;->getItemId()I

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    const v1, 0x102002c

    .line 26
    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    if-ne p2, v1, :cond_7

    .line 30
    .line 31
    if-eqz p1, :cond_7

    .line 32
    .line 33
    iget-object p1, p1, Landroidx/appcompat/app/C;->m:Lm/Y;

    .line 34
    .line 35
    check-cast p1, Lm/N0;

    .line 36
    .line 37
    iget p1, p1, Lm/N0;->b:I

    .line 38
    .line 39
    and-int/lit8 p1, p1, 0x4

    .line 40
    .line 41
    if-eqz p1, :cond_7

    .line 42
    .line 43
    invoke-static {p0}, Lc2/a;->t(Landroidx/appcompat/app/AppCompatActivity;)Landroid/content/Intent;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    if-eqz p1, :cond_7

    .line 48
    .line 49
    invoke-virtual {p0, p1}, Landroid/app/Activity;->shouldUpRecreateTask(Landroid/content/Intent;)Z

    .line 50
    .line 51
    .line 52
    move-result p2

    .line 53
    if-eqz p2, :cond_6

    .line 54
    .line 55
    new-instance p1, Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 58
    .line 59
    .line 60
    invoke-static {p0}, Lc2/a;->t(Landroidx/appcompat/app/AppCompatActivity;)Landroid/content/Intent;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    if-nez p2, :cond_1

    .line 65
    .line 66
    invoke-static {p0}, Lc2/a;->t(Landroidx/appcompat/app/AppCompatActivity;)Landroid/content/Intent;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    :cond_1
    if-eqz p2, :cond_4

    .line 71
    .line 72
    invoke-virtual {p2}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    if-nez v1, :cond_2

    .line 77
    .line 78
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {p2, v1}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    :cond_2
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    :try_start_0
    invoke-static {p0, v1}, Lc2/a;->u(Landroidx/appcompat/app/AppCompatActivity;Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    :goto_0
    if-eqz v1, :cond_3

    .line 95
    .line 96
    invoke-virtual {p1, v3, v1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v1}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-static {p0, v1}, Lc2/a;->u(Landroidx/appcompat/app/AppCompatActivity;Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 104
    .line 105
    .line 106
    move-result-object v1
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 107
    goto :goto_0

    .line 108
    :catch_0
    move-exception p1

    .line 109
    goto :goto_1

    .line 110
    :cond_3
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    goto :goto_2

    .line 114
    :goto_1
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 115
    .line 116
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    .line 117
    .line 118
    .line 119
    throw p2

    .line 120
    :cond_4
    :goto_2
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 121
    .line 122
    .line 123
    move-result p2

    .line 124
    if-nez p2, :cond_5

    .line 125
    .line 126
    new-array p2, v2, [Landroid/content/Intent;

    .line 127
    .line 128
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    check-cast p1, [Landroid/content/Intent;

    .line 133
    .line 134
    new-instance p2, Landroid/content/Intent;

    .line 135
    .line 136
    aget-object v1, p1, v2

    .line 137
    .line 138
    invoke-direct {p2, v1}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    .line 139
    .line 140
    .line 141
    const v1, 0x1000c000

    .line 142
    .line 143
    .line 144
    invoke-virtual {p2, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 145
    .line 146
    .line 147
    move-result-object p2

    .line 148
    aput-object p2, p1, v2

    .line 149
    .line 150
    const/4 p2, 0x0

    .line 151
    invoke-virtual {p0, p1, p2}, Landroid/content/Context;->startActivities([Landroid/content/Intent;Landroid/os/Bundle;)V

    .line 152
    .line 153
    .line 154
    :try_start_1
    invoke-virtual {p0}, Landroid/app/Activity;->finishAffinity()V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    .line 155
    .line 156
    .line 157
    goto :goto_3

    .line 158
    :catch_1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 159
    .line 160
    .line 161
    :goto_3
    return v0

    .line 162
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 163
    .line 164
    const-string p2, "No intents added to TaskStackBuilder; cannot startActivities"

    .line 165
    .line 166
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    throw p1

    .line 170
    :cond_6
    invoke-virtual {p0, p1}, Landroid/app/Activity;->navigateUpTo(Landroid/content/Intent;)Z

    .line 171
    .line 172
    .line 173
    return v0

    .line 174
    :cond_7
    return v2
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

.method public onPostCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onPostCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->D()Landroidx/appcompat/app/l;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroidx/appcompat/app/u;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroidx/appcompat/app/u;->q()V

    .line 11
    .line 12
    .line 13
    return-void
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

.method public final onPostResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/FragmentActivity;->onPostResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->D()Landroidx/appcompat/app/l;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/appcompat/app/u;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/appcompat/app/u;->v()V

    .line 11
    .line 12
    .line 13
    iget-object v0, v0, Landroidx/appcompat/app/u;->r:Landroidx/appcompat/app/C;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    iput-boolean v1, v0, Landroidx/appcompat/app/C;->B:Z

    .line 19
    .line 20
    :cond_0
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

.method public onStart()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/FragmentActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->D()Landroidx/appcompat/app/l;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/appcompat/app/u;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/u;->i(Z)Z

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

.method public onStop()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/FragmentActivity;->onStop()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->D()Landroidx/appcompat/app/l;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/appcompat/app/u;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/appcompat/app/u;->v()V

    .line 11
    .line 12
    .line 13
    iget-object v0, v0, Landroidx/appcompat/app/u;->r:Landroidx/appcompat/app/C;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    iput-boolean v1, v0, Landroidx/appcompat/app/C;->B:Z

    .line 19
    .line 20
    iget-object v0, v0, Landroidx/appcompat/app/C;->A:Lk/j;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0}, Lk/j;->a()V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final onTitleChanged(Ljava/lang/CharSequence;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/app/Activity;->onTitleChanged(Ljava/lang/CharSequence;I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->D()Landroidx/appcompat/app/l;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    invoke-virtual {p2, p1}, Landroidx/appcompat/app/l;->h(Ljava/lang/CharSequence;)V

    .line 9
    .line 10
    .line 11
    return-void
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

.method public final openOptionsMenu()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->D()Landroidx/appcompat/app/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/appcompat/app/u;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/appcompat/app/u;->v()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, v1}, Landroid/view/Window;->hasFeature(I)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-super {p0}, Landroid/app/Activity;->openOptionsMenu()V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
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

.method public final setContentView(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->E()V

    .line 2
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->D()Landroidx/appcompat/app/l;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroidx/appcompat/app/l;->g(I)V

    return-void
.end method

.method public setContentView(Landroid/view/View;)V
    .locals 3

    .line 3
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->E()V

    .line 4
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->D()Landroidx/appcompat/app/l;

    move-result-object v0

    check-cast v0, Landroidx/appcompat/app/u;

    .line 5
    invoke-virtual {v0}, Landroidx/appcompat/app/u;->q()V

    .line 6
    iget-object v1, v0, Landroidx/appcompat/app/u;->D:Landroid/view/ViewGroup;

    const v2, 0x1020002

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup;

    .line 7
    invoke-virtual {v1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 8
    invoke-virtual {v1, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 9
    iget-object p1, v0, Landroidx/appcompat/app/u;->p:Landroidx/appcompat/app/q;

    .line 10
    iget-object p1, p1, Landroidx/appcompat/app/q;->k:Landroid/view/Window$Callback;

    .line 11
    invoke-interface {p1}, Landroid/view/Window$Callback;->onContentChanged()V

    return-void
.end method

.method public final setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 3

    .line 12
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->E()V

    .line 13
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->D()Landroidx/appcompat/app/l;

    move-result-object v0

    check-cast v0, Landroidx/appcompat/app/u;

    .line 14
    invoke-virtual {v0}, Landroidx/appcompat/app/u;->q()V

    .line 15
    iget-object v1, v0, Landroidx/appcompat/app/u;->D:Landroid/view/ViewGroup;

    const v2, 0x1020002

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup;

    .line 16
    invoke-virtual {v1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 17
    invoke-virtual {v1, p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 18
    iget-object p1, v0, Landroidx/appcompat/app/u;->p:Landroidx/appcompat/app/q;

    .line 19
    iget-object p1, p1, Landroidx/appcompat/app/q;->k:Landroid/view/Window$Callback;

    .line 20
    invoke-interface {p1}, Landroid/view/Window$Callback;->onContentChanged()V

    return-void
.end method

.method public final setTheme(I)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->setTheme(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->D()Landroidx/appcompat/app/l;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/appcompat/app/u;

    .line 9
    .line 10
    iput p1, v0, Landroidx/appcompat/app/u;->W:I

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

.method public final w()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->D()Landroidx/appcompat/app/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/appcompat/app/l;->a()V

    .line 6
    .line 7
    .line 8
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
.end method
