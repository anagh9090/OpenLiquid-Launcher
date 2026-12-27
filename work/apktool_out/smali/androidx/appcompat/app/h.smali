.class public Landroidx/appcompat/app/h;
.super Landroid/app/Dialog;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface;
.implements Landroidx/appcompat/app/k;


# instance fields
.field public k:Landroidx/appcompat/app/u;

.field public final l:Landroidx/appcompat/app/v;

.field public final m:Landroidx/appcompat/app/g;


# direct methods
.method public constructor <init>(Landroid/view/ContextThemeWrapper;I)V
    .locals 4

    .line 1
    invoke-static {p1, p2}, Landroidx/appcompat/app/h;->c(Landroid/content/Context;I)I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    const/4 v0, 0x1

    .line 6
    const v1, 0x7f040199

    .line 7
    .line 8
    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    new-instance v2, Landroid/util/TypedValue;

    .line 12
    .line 13
    invoke-direct {v2}, Landroid/util/TypedValue;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {v3, v1, v2, v0}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 21
    .line 22
    .line 23
    iget v2, v2, Landroid/util/TypedValue;->resourceId:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v2, p2

    .line 27
    :goto_0
    invoke-direct {p0, p1, v2}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 28
    .line 29
    .line 30
    new-instance v2, Landroidx/appcompat/app/v;

    .line 31
    .line 32
    invoke-direct {v2, p0}, Landroidx/appcompat/app/v;-><init>(Landroidx/appcompat/app/h;)V

    .line 33
    .line 34
    .line 35
    iput-object v2, p0, Landroidx/appcompat/app/h;->l:Landroidx/appcompat/app/v;

    .line 36
    .line 37
    invoke-virtual {p0}, Landroidx/appcompat/app/h;->a()Landroidx/appcompat/app/l;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    if-nez p2, :cond_1

    .line 42
    .line 43
    new-instance p2, Landroid/util/TypedValue;

    .line 44
    .line 45
    invoke-direct {p2}, Landroid/util/TypedValue;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1, v1, p2, v0}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 53
    .line 54
    .line 55
    iget p2, p2, Landroid/util/TypedValue;->resourceId:I

    .line 56
    .line 57
    :cond_1
    move-object p1, v2

    .line 58
    check-cast p1, Landroidx/appcompat/app/u;

    .line 59
    .line 60
    iput p2, p1, Landroidx/appcompat/app/u;->W:I

    .line 61
    .line 62
    invoke-virtual {v2}, Landroidx/appcompat/app/l;->c()V

    .line 63
    .line 64
    .line 65
    new-instance p1, Landroidx/appcompat/app/g;

    .line 66
    .line 67
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-direct {p1, p2, p0, v0}, Landroidx/appcompat/app/g;-><init>(Landroid/content/Context;Landroidx/appcompat/app/h;Landroid/view/Window;)V

    .line 76
    .line 77
    .line 78
    iput-object p1, p0, Landroidx/appcompat/app/h;->m:Landroidx/appcompat/app/g;

    .line 79
    .line 80
    return-void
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
.end method

.method public static c(Landroid/content/Context;I)I
    .locals 2

    .line 1
    ushr-int/lit8 v0, p1, 0x18

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0xff

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return p1

    .line 9
    :cond_0
    new-instance p1, Landroid/util/TypedValue;

    .line 10
    .line 11
    invoke-direct {p1}, Landroid/util/TypedValue;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const v0, 0x7f040030

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0, p1, v1}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 22
    .line 23
    .line 24
    iget p0, p1, Landroid/util/TypedValue;->resourceId:I

    .line 25
    .line 26
    return p0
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


# virtual methods
.method public final a()Landroidx/appcompat/app/l;
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/h;->k:Landroidx/appcompat/app/u;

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
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-direct {v0, v1, v2, p0, p0}, Landroidx/appcompat/app/u;-><init>(Landroid/content/Context;Landroid/view/Window;Landroidx/appcompat/app/k;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Landroidx/appcompat/app/h;->k:Landroidx/appcompat/app/u;

    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, Landroidx/appcompat/app/h;->k:Landroidx/appcompat/app/u;

    .line 23
    .line 24
    return-object v0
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

.method public final addContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/app/h;->a()Landroidx/appcompat/app/l;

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
    iget-object v1, v0, Landroidx/appcompat/app/u;->D:Landroid/view/ViewGroup;

    .line 11
    .line 12
    const v2, 0x1020002

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Landroid/view/ViewGroup;

    .line 20
    .line 21
    invoke-virtual {v1, p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 22
    .line 23
    .line 24
    iget-object p1, v0, Landroidx/appcompat/app/u;->p:Landroidx/appcompat/app/q;

    .line 25
    .line 26
    iget-object p1, p1, Landroidx/appcompat/app/q;->k:Landroid/view/Window$Callback;

    .line 27
    .line 28
    invoke-interface {p1}, Landroid/view/Window$Callback;->onContentChanged()V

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

.method public final b(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/app/h;->a()Landroidx/appcompat/app/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/appcompat/app/u;

    .line 6
    .line 7
    iget-object v1, v0, Landroidx/appcompat/app/u;->n:Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroid/view/LayoutInflater;->getFactory()Landroid/view/LayoutInflater$Factory;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Landroid/view/LayoutInflater;->setFactory2(Landroid/view/LayoutInflater$Factory2;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {v1}, Landroid/view/LayoutInflater;->getFactory2()Landroid/view/LayoutInflater$Factory2;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    instance-of v0, v0, Landroidx/appcompat/app/u;

    .line 28
    .line 29
    :goto_0
    invoke-super {p0, p1}, Landroid/app/Dialog;->onCreate(Landroid/os/Bundle;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/appcompat/app/h;->a()Landroidx/appcompat/app/l;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, Landroidx/appcompat/app/l;->c()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final d(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/app/Dialog;->setTitle(Ljava/lang/CharSequence;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/appcompat/app/h;->a()Landroidx/appcompat/app/l;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p1}, Landroidx/appcompat/app/l;->h(Ljava/lang/CharSequence;)V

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
.end method

.method public final dismiss()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/app/Dialog;->dismiss()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/appcompat/app/h;->a()Landroidx/appcompat/app/l;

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

.method public final dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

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
    iget-object v1, p0, Landroidx/appcompat/app/h;->l:Landroidx/appcompat/app/v;

    .line 10
    .line 11
    invoke-static {v1, v0, p0, p1}, Le2/e;->n(LO/l;Landroid/view/View;Landroid/view/Window$Callback;Landroid/view/KeyEvent;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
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

.method public final e(Landroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/app/Dialog;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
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

.method public final findViewById(I)Landroid/view/View;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/app/h;->a()Landroidx/appcompat/app/l;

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

.method public final invalidateOptionsMenu()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/app/h;->a()Landroidx/appcompat/app/l;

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

.method public onCreate(Landroid/os/Bundle;)V
    .locals 19

    .line 1
    invoke-virtual/range {p0 .. p1}, Landroidx/appcompat/app/h;->b(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    move-object/from16 v3, p0

    .line 5
    .line 6
    iget-object v4, v3, Landroidx/appcompat/app/h;->m:Landroidx/appcompat/app/g;

    .line 7
    .line 8
    iget-object v5, v4, Landroidx/appcompat/app/g;->b:Landroidx/appcompat/app/h;

    .line 9
    .line 10
    iget v6, v4, Landroidx/appcompat/app/g;->s:I

    .line 11
    .line 12
    invoke-virtual {v5, v6}, Landroidx/appcompat/app/h;->setContentView(I)V

    .line 13
    .line 14
    .line 15
    iget-object v5, v4, Landroidx/appcompat/app/g;->c:Landroid/view/Window;

    .line 16
    .line 17
    const v6, 0x7f0a0320

    .line 18
    .line 19
    .line 20
    invoke-virtual {v5, v6}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v6

    .line 24
    const v7, 0x7f0a0436

    .line 25
    .line 26
    .line 27
    invoke-virtual {v6, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v8

    .line 31
    const v9, 0x7f0a012b

    .line 32
    .line 33
    .line 34
    invoke-virtual {v6, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v10

    .line 38
    const v11, 0x7f0a00ce

    .line 39
    .line 40
    .line 41
    invoke-virtual {v6, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v12

    .line 45
    const v13, 0x7f0a0147

    .line 46
    .line 47
    .line 48
    invoke-virtual {v6, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    check-cast v6, Landroid/view/ViewGroup;

    .line 53
    .line 54
    iget-object v13, v4, Landroidx/appcompat/app/g;->f:Landroid/view/View;

    .line 55
    .line 56
    if-eqz v13, :cond_0

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    const/4 v13, 0x0

    .line 60
    :goto_0
    const/4 v15, 0x0

    .line 61
    if-eqz v13, :cond_1

    .line 62
    .line 63
    const/16 v16, 0x1

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_1
    const/16 v16, 0x0

    .line 67
    .line 68
    :goto_1
    if-eqz v16, :cond_2

    .line 69
    .line 70
    invoke-static {v13}, Landroidx/appcompat/app/g;->a(Landroid/view/View;)Z

    .line 71
    .line 72
    .line 73
    move-result v17

    .line 74
    if-nez v17, :cond_3

    .line 75
    .line 76
    :cond_2
    const/16 v17, 0x4

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_3
    const/16 v17, 0x4

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :goto_2
    const/high16 v0, 0x20000

    .line 83
    .line 84
    invoke-virtual {v5, v0, v0}, Landroid/view/Window;->setFlags(II)V

    .line 85
    .line 86
    .line 87
    :goto_3
    const/4 v0, -0x1

    .line 88
    const/16 v18, 0x2

    .line 89
    .line 90
    const/16 v1, 0x8

    .line 91
    .line 92
    if-eqz v16, :cond_5

    .line 93
    .line 94
    const v2, 0x7f0a0146

    .line 95
    .line 96
    .line 97
    invoke-virtual {v5, v2}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    check-cast v2, Landroid/widget/FrameLayout;

    .line 102
    .line 103
    const/16 p1, 0x0

    .line 104
    .line 105
    new-instance v14, Landroid/view/ViewGroup$LayoutParams;

    .line 106
    .line 107
    invoke-direct {v14, v0, v0}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v2, v13, v14}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 111
    .line 112
    .line 113
    iget-boolean v13, v4, Landroidx/appcompat/app/g;->g:Z

    .line 114
    .line 115
    if-eqz v13, :cond_4

    .line 116
    .line 117
    invoke-virtual {v2, v15, v15, v15, v15}, Landroid/view/View;->setPadding(IIII)V

    .line 118
    .line 119
    .line 120
    :cond_4
    iget-object v2, v4, Landroidx/appcompat/app/g;->e:Landroidx/appcompat/app/AlertController$RecycleListView;

    .line 121
    .line 122
    if-eqz v2, :cond_6

    .line 123
    .line 124
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    check-cast v2, Lm/h0;

    .line 129
    .line 130
    const/4 v13, 0x0

    .line 131
    iput v13, v2, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 132
    .line 133
    goto :goto_4

    .line 134
    :cond_5
    const/16 p1, 0x0

    .line 135
    .line 136
    invoke-virtual {v6, v1}, Landroid/view/View;->setVisibility(I)V

    .line 137
    .line 138
    .line 139
    :cond_6
    :goto_4
    invoke-virtual {v6, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-virtual {v6, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 144
    .line 145
    .line 146
    move-result-object v7

    .line 147
    invoke-virtual {v6, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 148
    .line 149
    .line 150
    move-result-object v9

    .line 151
    invoke-static {v2, v8}, Landroidx/appcompat/app/g;->c(Landroid/view/View;Landroid/view/View;)Landroid/view/ViewGroup;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-static {v7, v10}, Landroidx/appcompat/app/g;->c(Landroid/view/View;Landroid/view/View;)Landroid/view/ViewGroup;

    .line 156
    .line 157
    .line 158
    move-result-object v7

    .line 159
    invoke-static {v9, v12}, Landroidx/appcompat/app/g;->c(Landroid/view/View;Landroid/view/View;)Landroid/view/ViewGroup;

    .line 160
    .line 161
    .line 162
    move-result-object v8

    .line 163
    const v9, 0x7f0a0384

    .line 164
    .line 165
    .line 166
    invoke-virtual {v5, v9}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 167
    .line 168
    .line 169
    move-result-object v9

    .line 170
    check-cast v9, Landroidx/core/widget/NestedScrollView;

    .line 171
    .line 172
    iput-object v9, v4, Landroidx/appcompat/app/g;->k:Landroidx/core/widget/NestedScrollView;

    .line 173
    .line 174
    invoke-virtual {v9, v15}, Landroid/view/View;->setFocusable(Z)V

    .line 175
    .line 176
    .line 177
    iget-object v9, v4, Landroidx/appcompat/app/g;->k:Landroidx/core/widget/NestedScrollView;

    .line 178
    .line 179
    invoke-virtual {v9, v15}, Landroidx/core/widget/NestedScrollView;->setNestedScrollingEnabled(Z)V

    .line 180
    .line 181
    .line 182
    const v9, 0x102000b

    .line 183
    .line 184
    .line 185
    invoke-virtual {v7, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 186
    .line 187
    .line 188
    move-result-object v9

    .line 189
    check-cast v9, Landroid/widget/TextView;

    .line 190
    .line 191
    iput-object v9, v4, Landroidx/appcompat/app/g;->o:Landroid/widget/TextView;

    .line 192
    .line 193
    if-nez v9, :cond_7

    .line 194
    .line 195
    goto :goto_5

    .line 196
    :cond_7
    invoke-virtual {v9, v1}, Landroid/view/View;->setVisibility(I)V

    .line 197
    .line 198
    .line 199
    iget-object v9, v4, Landroidx/appcompat/app/g;->k:Landroidx/core/widget/NestedScrollView;

    .line 200
    .line 201
    iget-object v10, v4, Landroidx/appcompat/app/g;->o:Landroid/widget/TextView;

    .line 202
    .line 203
    invoke-virtual {v9, v10}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 204
    .line 205
    .line 206
    iget-object v9, v4, Landroidx/appcompat/app/g;->e:Landroidx/appcompat/app/AlertController$RecycleListView;

    .line 207
    .line 208
    if-eqz v9, :cond_8

    .line 209
    .line 210
    iget-object v9, v4, Landroidx/appcompat/app/g;->k:Landroidx/core/widget/NestedScrollView;

    .line 211
    .line 212
    invoke-virtual {v9}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 213
    .line 214
    .line 215
    move-result-object v9

    .line 216
    check-cast v9, Landroid/view/ViewGroup;

    .line 217
    .line 218
    iget-object v10, v4, Landroidx/appcompat/app/g;->k:Landroidx/core/widget/NestedScrollView;

    .line 219
    .line 220
    invoke-virtual {v9, v10}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 221
    .line 222
    .line 223
    move-result v10

    .line 224
    invoke-virtual {v9, v10}, Landroid/view/ViewGroup;->removeViewAt(I)V

    .line 225
    .line 226
    .line 227
    iget-object v11, v4, Landroidx/appcompat/app/g;->e:Landroidx/appcompat/app/AlertController$RecycleListView;

    .line 228
    .line 229
    new-instance v12, Landroid/view/ViewGroup$LayoutParams;

    .line 230
    .line 231
    invoke-direct {v12, v0, v0}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v9, v11, v10, v12}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 235
    .line 236
    .line 237
    goto :goto_5

    .line 238
    :cond_8
    invoke-virtual {v7, v1}, Landroid/view/View;->setVisibility(I)V

    .line 239
    .line 240
    .line 241
    :goto_5
    const v9, 0x1020019

    .line 242
    .line 243
    .line 244
    invoke-virtual {v8, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 245
    .line 246
    .line 247
    move-result-object v9

    .line 248
    check-cast v9, Landroid/widget/Button;

    .line 249
    .line 250
    iput-object v9, v4, Landroidx/appcompat/app/g;->h:Landroid/widget/Button;

    .line 251
    .line 252
    iget-object v10, v4, Landroidx/appcompat/app/g;->y:Landroidx/appcompat/app/a;

    .line 253
    .line 254
    invoke-virtual {v9, v10}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 255
    .line 256
    .line 257
    invoke-static/range {p1 .. p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 258
    .line 259
    .line 260
    move-result v9

    .line 261
    if-eqz v9, :cond_9

    .line 262
    .line 263
    iget-object v9, v4, Landroidx/appcompat/app/g;->h:Landroid/widget/Button;

    .line 264
    .line 265
    invoke-virtual {v9, v1}, Landroid/view/View;->setVisibility(I)V

    .line 266
    .line 267
    .line 268
    move-object/from16 v11, p1

    .line 269
    .line 270
    const/4 v9, 0x0

    .line 271
    goto :goto_6

    .line 272
    :cond_9
    iget-object v9, v4, Landroidx/appcompat/app/g;->h:Landroid/widget/Button;

    .line 273
    .line 274
    move-object/from16 v11, p1

    .line 275
    .line 276
    invoke-virtual {v9, v11}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 277
    .line 278
    .line 279
    iget-object v9, v4, Landroidx/appcompat/app/g;->h:Landroid/widget/Button;

    .line 280
    .line 281
    invoke-virtual {v9, v15}, Landroid/view/View;->setVisibility(I)V

    .line 282
    .line 283
    .line 284
    const/4 v9, 0x1

    .line 285
    :goto_6
    const v12, 0x102001a

    .line 286
    .line 287
    .line 288
    invoke-virtual {v8, v12}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 289
    .line 290
    .line 291
    move-result-object v12

    .line 292
    check-cast v12, Landroid/widget/Button;

    .line 293
    .line 294
    iput-object v12, v4, Landroidx/appcompat/app/g;->i:Landroid/widget/Button;

    .line 295
    .line 296
    invoke-virtual {v12, v10}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 297
    .line 298
    .line 299
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 300
    .line 301
    .line 302
    move-result v12

    .line 303
    if-eqz v12, :cond_a

    .line 304
    .line 305
    iget-object v12, v4, Landroidx/appcompat/app/g;->i:Landroid/widget/Button;

    .line 306
    .line 307
    invoke-virtual {v12, v1}, Landroid/view/View;->setVisibility(I)V

    .line 308
    .line 309
    .line 310
    goto :goto_7

    .line 311
    :cond_a
    iget-object v12, v4, Landroidx/appcompat/app/g;->i:Landroid/widget/Button;

    .line 312
    .line 313
    invoke-virtual {v12, v11}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 314
    .line 315
    .line 316
    iget-object v12, v4, Landroidx/appcompat/app/g;->i:Landroid/widget/Button;

    .line 317
    .line 318
    invoke-virtual {v12, v15}, Landroid/view/View;->setVisibility(I)V

    .line 319
    .line 320
    .line 321
    or-int/lit8 v9, v9, 0x2

    .line 322
    .line 323
    :goto_7
    const v12, 0x102001b

    .line 324
    .line 325
    .line 326
    invoke-virtual {v8, v12}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 327
    .line 328
    .line 329
    move-result-object v12

    .line 330
    check-cast v12, Landroid/widget/Button;

    .line 331
    .line 332
    iput-object v12, v4, Landroidx/appcompat/app/g;->j:Landroid/widget/Button;

    .line 333
    .line 334
    invoke-virtual {v12, v10}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 335
    .line 336
    .line 337
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 338
    .line 339
    .line 340
    move-result v10

    .line 341
    if-eqz v10, :cond_b

    .line 342
    .line 343
    iget-object v10, v4, Landroidx/appcompat/app/g;->j:Landroid/widget/Button;

    .line 344
    .line 345
    invoke-virtual {v10, v1}, Landroid/view/View;->setVisibility(I)V

    .line 346
    .line 347
    .line 348
    goto :goto_8

    .line 349
    :cond_b
    iget-object v10, v4, Landroidx/appcompat/app/g;->j:Landroid/widget/Button;

    .line 350
    .line 351
    invoke-virtual {v10, v11}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 352
    .line 353
    .line 354
    iget-object v10, v4, Landroidx/appcompat/app/g;->j:Landroid/widget/Button;

    .line 355
    .line 356
    invoke-virtual {v10, v15}, Landroid/view/View;->setVisibility(I)V

    .line 357
    .line 358
    .line 359
    or-int/lit8 v9, v9, 0x4

    .line 360
    .line 361
    :goto_8
    new-instance v10, Landroid/util/TypedValue;

    .line 362
    .line 363
    invoke-direct {v10}, Landroid/util/TypedValue;-><init>()V

    .line 364
    .line 365
    .line 366
    iget-object v12, v4, Landroidx/appcompat/app/g;->a:Landroid/content/Context;

    .line 367
    .line 368
    invoke-virtual {v12}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 369
    .line 370
    .line 371
    move-result-object v12

    .line 372
    const v13, 0x7f04002e

    .line 373
    .line 374
    .line 375
    const/4 v14, 0x1

    .line 376
    invoke-virtual {v12, v13, v10, v14}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 377
    .line 378
    .line 379
    iget v10, v10, Landroid/util/TypedValue;->data:I

    .line 380
    .line 381
    if-eqz v10, :cond_e

    .line 382
    .line 383
    const/high16 v10, 0x3f000000    # 0.5f

    .line 384
    .line 385
    if-ne v9, v14, :cond_c

    .line 386
    .line 387
    iget-object v12, v4, Landroidx/appcompat/app/g;->h:Landroid/widget/Button;

    .line 388
    .line 389
    invoke-virtual {v12}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 390
    .line 391
    .line 392
    move-result-object v13

    .line 393
    check-cast v13, Landroid/widget/LinearLayout$LayoutParams;

    .line 394
    .line 395
    iput v14, v13, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 396
    .line 397
    iput v10, v13, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 398
    .line 399
    invoke-virtual {v12, v13}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 400
    .line 401
    .line 402
    goto :goto_9

    .line 403
    :cond_c
    const/4 v12, 0x2

    .line 404
    if-ne v9, v12, :cond_d

    .line 405
    .line 406
    iget-object v12, v4, Landroidx/appcompat/app/g;->i:Landroid/widget/Button;

    .line 407
    .line 408
    invoke-virtual {v12}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 409
    .line 410
    .line 411
    move-result-object v13

    .line 412
    check-cast v13, Landroid/widget/LinearLayout$LayoutParams;

    .line 413
    .line 414
    iput v14, v13, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 415
    .line 416
    iput v10, v13, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 417
    .line 418
    invoke-virtual {v12, v13}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 419
    .line 420
    .line 421
    goto :goto_9

    .line 422
    :cond_d
    const/4 v12, 0x4

    .line 423
    if-ne v9, v12, :cond_e

    .line 424
    .line 425
    iget-object v12, v4, Landroidx/appcompat/app/g;->j:Landroid/widget/Button;

    .line 426
    .line 427
    invoke-virtual {v12}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 428
    .line 429
    .line 430
    move-result-object v13

    .line 431
    check-cast v13, Landroid/widget/LinearLayout$LayoutParams;

    .line 432
    .line 433
    iput v14, v13, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 434
    .line 435
    iput v10, v13, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 436
    .line 437
    invoke-virtual {v12, v13}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 438
    .line 439
    .line 440
    :cond_e
    :goto_9
    if-eqz v9, :cond_f

    .line 441
    .line 442
    goto :goto_a

    .line 443
    :cond_f
    invoke-virtual {v8, v1}, Landroid/view/View;->setVisibility(I)V

    .line 444
    .line 445
    .line 446
    :goto_a
    iget-object v9, v4, Landroidx/appcompat/app/g;->p:Landroid/view/View;

    .line 447
    .line 448
    const v10, 0x7f0a0431

    .line 449
    .line 450
    .line 451
    if-eqz v9, :cond_10

    .line 452
    .line 453
    new-instance v9, Landroid/view/ViewGroup$LayoutParams;

    .line 454
    .line 455
    const/4 v12, -0x2

    .line 456
    invoke-direct {v9, v0, v12}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 457
    .line 458
    .line 459
    iget-object v12, v4, Landroidx/appcompat/app/g;->p:Landroid/view/View;

    .line 460
    .line 461
    invoke-virtual {v2, v12, v15, v9}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 462
    .line 463
    .line 464
    invoke-virtual {v5, v10}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 465
    .line 466
    .line 467
    move-result-object v9

    .line 468
    invoke-virtual {v9, v1}, Landroid/view/View;->setVisibility(I)V

    .line 469
    .line 470
    .line 471
    goto :goto_b

    .line 472
    :cond_10
    const v9, 0x1020006

    .line 473
    .line 474
    .line 475
    invoke-virtual {v5, v9}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 476
    .line 477
    .line 478
    move-result-object v9

    .line 479
    check-cast v9, Landroid/widget/ImageView;

    .line 480
    .line 481
    iput-object v9, v4, Landroidx/appcompat/app/g;->m:Landroid/widget/ImageView;

    .line 482
    .line 483
    iget-object v9, v4, Landroidx/appcompat/app/g;->d:Ljava/lang/CharSequence;

    .line 484
    .line 485
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 486
    .line 487
    .line 488
    move-result v9

    .line 489
    if-nez v9, :cond_12

    .line 490
    .line 491
    iget-boolean v9, v4, Landroidx/appcompat/app/g;->w:Z

    .line 492
    .line 493
    if-eqz v9, :cond_12

    .line 494
    .line 495
    const v9, 0x7f0a0071

    .line 496
    .line 497
    .line 498
    invoke-virtual {v5, v9}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 499
    .line 500
    .line 501
    move-result-object v9

    .line 502
    check-cast v9, Landroid/widget/TextView;

    .line 503
    .line 504
    iput-object v9, v4, Landroidx/appcompat/app/g;->n:Landroid/widget/TextView;

    .line 505
    .line 506
    iget-object v10, v4, Landroidx/appcompat/app/g;->d:Ljava/lang/CharSequence;

    .line 507
    .line 508
    invoke-virtual {v9, v10}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 509
    .line 510
    .line 511
    iget-object v9, v4, Landroidx/appcompat/app/g;->l:Landroid/graphics/drawable/Drawable;

    .line 512
    .line 513
    if-eqz v9, :cond_11

    .line 514
    .line 515
    iget-object v10, v4, Landroidx/appcompat/app/g;->m:Landroid/widget/ImageView;

    .line 516
    .line 517
    invoke-virtual {v10, v9}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 518
    .line 519
    .line 520
    goto :goto_b

    .line 521
    :cond_11
    iget-object v9, v4, Landroidx/appcompat/app/g;->n:Landroid/widget/TextView;

    .line 522
    .line 523
    iget-object v10, v4, Landroidx/appcompat/app/g;->m:Landroid/widget/ImageView;

    .line 524
    .line 525
    invoke-virtual {v10}, Landroid/view/View;->getPaddingLeft()I

    .line 526
    .line 527
    .line 528
    move-result v10

    .line 529
    iget-object v12, v4, Landroidx/appcompat/app/g;->m:Landroid/widget/ImageView;

    .line 530
    .line 531
    invoke-virtual {v12}, Landroid/view/View;->getPaddingTop()I

    .line 532
    .line 533
    .line 534
    move-result v12

    .line 535
    iget-object v13, v4, Landroidx/appcompat/app/g;->m:Landroid/widget/ImageView;

    .line 536
    .line 537
    invoke-virtual {v13}, Landroid/view/View;->getPaddingRight()I

    .line 538
    .line 539
    .line 540
    move-result v13

    .line 541
    iget-object v14, v4, Landroidx/appcompat/app/g;->m:Landroid/widget/ImageView;

    .line 542
    .line 543
    invoke-virtual {v14}, Landroid/view/View;->getPaddingBottom()I

    .line 544
    .line 545
    .line 546
    move-result v14

    .line 547
    invoke-virtual {v9, v10, v12, v13, v14}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 548
    .line 549
    .line 550
    iget-object v9, v4, Landroidx/appcompat/app/g;->m:Landroid/widget/ImageView;

    .line 551
    .line 552
    invoke-virtual {v9, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 553
    .line 554
    .line 555
    goto :goto_b

    .line 556
    :cond_12
    invoke-virtual {v5, v10}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 557
    .line 558
    .line 559
    move-result-object v9

    .line 560
    invoke-virtual {v9, v1}, Landroid/view/View;->setVisibility(I)V

    .line 561
    .line 562
    .line 563
    iget-object v9, v4, Landroidx/appcompat/app/g;->m:Landroid/widget/ImageView;

    .line 564
    .line 565
    invoke-virtual {v9, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 566
    .line 567
    .line 568
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 569
    .line 570
    .line 571
    :goto_b
    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    .line 572
    .line 573
    .line 574
    move-result v6

    .line 575
    if-eq v6, v1, :cond_13

    .line 576
    .line 577
    const/4 v6, 0x1

    .line 578
    goto :goto_c

    .line 579
    :cond_13
    const/4 v6, 0x0

    .line 580
    :goto_c
    if-eqz v2, :cond_14

    .line 581
    .line 582
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 583
    .line 584
    .line 585
    move-result v9

    .line 586
    if-eq v9, v1, :cond_14

    .line 587
    .line 588
    const/4 v9, 0x1

    .line 589
    goto :goto_d

    .line 590
    :cond_14
    const/4 v9, 0x0

    .line 591
    :goto_d
    invoke-virtual {v8}, Landroid/view/View;->getVisibility()I

    .line 592
    .line 593
    .line 594
    move-result v8

    .line 595
    if-eq v8, v1, :cond_15

    .line 596
    .line 597
    const/4 v1, 0x1

    .line 598
    goto :goto_e

    .line 599
    :cond_15
    const/4 v1, 0x0

    .line 600
    :goto_e
    if-nez v1, :cond_16

    .line 601
    .line 602
    const v8, 0x7f0a0416

    .line 603
    .line 604
    .line 605
    invoke-virtual {v7, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 606
    .line 607
    .line 608
    move-result-object v8

    .line 609
    if-eqz v8, :cond_16

    .line 610
    .line 611
    invoke-virtual {v8, v15}, Landroid/view/View;->setVisibility(I)V

    .line 612
    .line 613
    .line 614
    :cond_16
    if-eqz v9, :cond_19

    .line 615
    .line 616
    iget-object v8, v4, Landroidx/appcompat/app/g;->k:Landroidx/core/widget/NestedScrollView;

    .line 617
    .line 618
    if-eqz v8, :cond_17

    .line 619
    .line 620
    const/4 v14, 0x1

    .line 621
    invoke-virtual {v8, v14}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 622
    .line 623
    .line 624
    :cond_17
    iget-object v8, v4, Landroidx/appcompat/app/g;->e:Landroidx/appcompat/app/AlertController$RecycleListView;

    .line 625
    .line 626
    if-eqz v8, :cond_18

    .line 627
    .line 628
    const v8, 0x7f0a042e

    .line 629
    .line 630
    .line 631
    invoke-virtual {v2, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 632
    .line 633
    .line 634
    move-result-object v2

    .line 635
    goto :goto_f

    .line 636
    :cond_18
    move-object v2, v11

    .line 637
    :goto_f
    if-eqz v2, :cond_1a

    .line 638
    .line 639
    invoke-virtual {v2, v15}, Landroid/view/View;->setVisibility(I)V

    .line 640
    .line 641
    .line 642
    goto :goto_10

    .line 643
    :cond_19
    const v2, 0x7f0a0417

    .line 644
    .line 645
    .line 646
    invoke-virtual {v7, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 647
    .line 648
    .line 649
    move-result-object v2

    .line 650
    if-eqz v2, :cond_1a

    .line 651
    .line 652
    invoke-virtual {v2, v15}, Landroid/view/View;->setVisibility(I)V

    .line 653
    .line 654
    .line 655
    :cond_1a
    :goto_10
    iget-object v2, v4, Landroidx/appcompat/app/g;->e:Landroidx/appcompat/app/AlertController$RecycleListView;

    .line 656
    .line 657
    if-eqz v2, :cond_1e

    .line 658
    .line 659
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 660
    .line 661
    .line 662
    if-eqz v1, :cond_1b

    .line 663
    .line 664
    if-nez v9, :cond_1e

    .line 665
    .line 666
    :cond_1b
    invoke-virtual {v2}, Landroid/view/View;->getPaddingLeft()I

    .line 667
    .line 668
    .line 669
    move-result v8

    .line 670
    if-eqz v9, :cond_1c

    .line 671
    .line 672
    invoke-virtual {v2}, Landroid/view/View;->getPaddingTop()I

    .line 673
    .line 674
    .line 675
    move-result v10

    .line 676
    goto :goto_11

    .line 677
    :cond_1c
    iget v10, v2, Landroidx/appcompat/app/AlertController$RecycleListView;->k:I

    .line 678
    .line 679
    :goto_11
    invoke-virtual {v2}, Landroid/view/View;->getPaddingRight()I

    .line 680
    .line 681
    .line 682
    move-result v12

    .line 683
    if-eqz v1, :cond_1d

    .line 684
    .line 685
    invoke-virtual {v2}, Landroid/view/View;->getPaddingBottom()I

    .line 686
    .line 687
    .line 688
    move-result v13

    .line 689
    goto :goto_12

    .line 690
    :cond_1d
    iget v13, v2, Landroidx/appcompat/app/AlertController$RecycleListView;->l:I

    .line 691
    .line 692
    :goto_12
    invoke-virtual {v2, v8, v10, v12, v13}, Landroid/view/View;->setPadding(IIII)V

    .line 693
    .line 694
    .line 695
    :cond_1e
    if-nez v6, :cond_29

    .line 696
    .line 697
    iget-object v2, v4, Landroidx/appcompat/app/g;->e:Landroidx/appcompat/app/AlertController$RecycleListView;

    .line 698
    .line 699
    if-eqz v2, :cond_1f

    .line 700
    .line 701
    goto :goto_13

    .line 702
    :cond_1f
    iget-object v2, v4, Landroidx/appcompat/app/g;->k:Landroidx/core/widget/NestedScrollView;

    .line 703
    .line 704
    :goto_13
    if-eqz v2, :cond_29

    .line 705
    .line 706
    if-eqz v1, :cond_20

    .line 707
    .line 708
    const/4 v15, 0x2

    .line 709
    :cond_20
    or-int v1, v9, v15

    .line 710
    .line 711
    const v6, 0x7f0a0383

    .line 712
    .line 713
    .line 714
    invoke-virtual {v5, v6}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 715
    .line 716
    .line 717
    move-result-object v6

    .line 718
    const v8, 0x7f0a0382

    .line 719
    .line 720
    .line 721
    invoke-virtual {v5, v8}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 722
    .line 723
    .line 724
    move-result-object v5

    .line 725
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 726
    .line 727
    const/16 v9, 0x17

    .line 728
    .line 729
    if-lt v8, v9, :cond_23

    .line 730
    .line 731
    sget-object v10, LO/S;->a:Ljava/util/WeakHashMap;

    .line 732
    .line 733
    if-lt v8, v9, :cond_21

    .line 734
    .line 735
    const/4 v8, 0x3

    .line 736
    invoke-static {v2, v1, v8}, LO/J;->b(Landroid/view/View;II)V

    .line 737
    .line 738
    .line 739
    :cond_21
    if-eqz v6, :cond_22

    .line 740
    .line 741
    invoke-virtual {v7, v6}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 742
    .line 743
    .line 744
    :cond_22
    if-eqz v5, :cond_29

    .line 745
    .line 746
    invoke-virtual {v7, v5}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 747
    .line 748
    .line 749
    goto :goto_15

    .line 750
    :cond_23
    if-eqz v6, :cond_24

    .line 751
    .line 752
    const/16 v16, 0x1

    .line 753
    .line 754
    and-int/lit8 v2, v1, 0x1

    .line 755
    .line 756
    if-nez v2, :cond_24

    .line 757
    .line 758
    invoke-virtual {v7, v6}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 759
    .line 760
    .line 761
    move-object v6, v11

    .line 762
    :cond_24
    if-eqz v5, :cond_25

    .line 763
    .line 764
    const/16 v18, 0x2

    .line 765
    .line 766
    and-int/lit8 v1, v1, 0x2

    .line 767
    .line 768
    if-nez v1, :cond_25

    .line 769
    .line 770
    invoke-virtual {v7, v5}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 771
    .line 772
    .line 773
    move-object v14, v11

    .line 774
    goto :goto_14

    .line 775
    :cond_25
    move-object v14, v5

    .line 776
    :goto_14
    if-nez v6, :cond_26

    .line 777
    .line 778
    if-eqz v14, :cond_29

    .line 779
    .line 780
    :cond_26
    iget-object v1, v4, Landroidx/appcompat/app/g;->e:Landroidx/appcompat/app/AlertController$RecycleListView;

    .line 781
    .line 782
    if-eqz v1, :cond_27

    .line 783
    .line 784
    new-instance v2, Landroidx/appcompat/app/b;

    .line 785
    .line 786
    invoke-direct {v2, v6, v14}, Landroidx/appcompat/app/b;-><init>(Landroid/view/View;Landroid/view/View;)V

    .line 787
    .line 788
    .line 789
    invoke-virtual {v1, v2}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 790
    .line 791
    .line 792
    iget-object v1, v4, Landroidx/appcompat/app/g;->e:Landroidx/appcompat/app/AlertController$RecycleListView;

    .line 793
    .line 794
    new-instance v2, LB3/g;

    .line 795
    .line 796
    const/16 v5, 0xc

    .line 797
    .line 798
    invoke-direct {v2, v4, v6, v14, v5}, LB3/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 799
    .line 800
    .line 801
    invoke-virtual {v1, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 802
    .line 803
    .line 804
    goto :goto_15

    .line 805
    :cond_27
    if-eqz v6, :cond_28

    .line 806
    .line 807
    invoke-virtual {v7, v6}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 808
    .line 809
    .line 810
    :cond_28
    if-eqz v14, :cond_29

    .line 811
    .line 812
    invoke-virtual {v7, v14}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 813
    .line 814
    .line 815
    :cond_29
    :goto_15
    iget-object v1, v4, Landroidx/appcompat/app/g;->e:Landroidx/appcompat/app/AlertController$RecycleListView;

    .line 816
    .line 817
    if-eqz v1, :cond_2a

    .line 818
    .line 819
    iget-object v2, v4, Landroidx/appcompat/app/g;->q:Landroid/widget/ListAdapter;

    .line 820
    .line 821
    if-eqz v2, :cond_2a

    .line 822
    .line 823
    invoke-virtual {v1, v2}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 824
    .line 825
    .line 826
    iget v2, v4, Landroidx/appcompat/app/g;->r:I

    .line 827
    .line 828
    if-le v2, v0, :cond_2a

    .line 829
    .line 830
    const/4 v14, 0x1

    .line 831
    invoke-virtual {v1, v2, v14}, Landroid/widget/AbsListView;->setItemChecked(IZ)V

    .line 832
    .line 833
    .line 834
    invoke-virtual {v1, v2}, Landroid/widget/ListView;->setSelection(I)V

    .line 835
    .line 836
    .line 837
    :cond_2a
    return-void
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

.method public final onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/h;->m:Landroidx/appcompat/app/g;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/appcompat/app/g;->k:Landroidx/core/widget/NestedScrollView;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p2}, Landroidx/core/widget/NestedScrollView;->e(Landroid/view/KeyEvent;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_0
    invoke-super {p0, p1, p2}, Landroid/app/Dialog;->onKeyDown(ILandroid/view/KeyEvent;)Z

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

.method public final onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/h;->m:Landroidx/appcompat/app/g;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/appcompat/app/g;->k:Landroidx/core/widget/NestedScrollView;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p2}, Landroidx/core/widget/NestedScrollView;->e(Landroid/view/KeyEvent;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_0
    invoke-super {p0, p1, p2}, Landroid/app/Dialog;->onKeyUp(ILandroid/view/KeyEvent;)Z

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

.method public final onStop()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Dialog;->onStop()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/appcompat/app/h;->a()Landroidx/appcompat/app/l;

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

.method public final setContentView(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/app/h;->a()Landroidx/appcompat/app/l;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroidx/appcompat/app/l;->g(I)V

    return-void
.end method

.method public final setContentView(Landroid/view/View;)V
    .locals 3

    .line 2
    invoke-virtual {p0}, Landroidx/appcompat/app/h;->a()Landroidx/appcompat/app/l;

    move-result-object v0

    check-cast v0, Landroidx/appcompat/app/u;

    .line 3
    invoke-virtual {v0}, Landroidx/appcompat/app/u;->q()V

    .line 4
    iget-object v1, v0, Landroidx/appcompat/app/u;->D:Landroid/view/ViewGroup;

    const v2, 0x1020002

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup;

    .line 5
    invoke-virtual {v1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 6
    invoke-virtual {v1, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 7
    iget-object p1, v0, Landroidx/appcompat/app/u;->p:Landroidx/appcompat/app/q;

    .line 8
    iget-object p1, p1, Landroidx/appcompat/app/q;->k:Landroid/view/Window$Callback;

    .line 9
    invoke-interface {p1}, Landroid/view/Window$Callback;->onContentChanged()V

    return-void
.end method

.method public final setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 3

    .line 10
    invoke-virtual {p0}, Landroidx/appcompat/app/h;->a()Landroidx/appcompat/app/l;

    move-result-object v0

    check-cast v0, Landroidx/appcompat/app/u;

    .line 11
    invoke-virtual {v0}, Landroidx/appcompat/app/u;->q()V

    .line 12
    iget-object v1, v0, Landroidx/appcompat/app/u;->D:Landroid/view/ViewGroup;

    const v2, 0x1020002

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup;

    .line 13
    invoke-virtual {v1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 14
    invoke-virtual {v1, p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 15
    iget-object p1, v0, Landroidx/appcompat/app/u;->p:Landroidx/appcompat/app/q;

    .line 16
    iget-object p1, p1, Landroidx/appcompat/app/q;->k:Landroid/view/Window$Callback;

    .line 17
    invoke-interface {p1}, Landroid/view/Window$Callback;->onContentChanged()V

    return-void
.end method

.method public final setTitle(I)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/app/Dialog;->setTitle(I)V

    .line 2
    invoke-virtual {p0}, Landroidx/appcompat/app/h;->a()Landroidx/appcompat/app/l;

    move-result-object v0

    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroidx/appcompat/app/l;->h(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final setTitle(Ljava/lang/CharSequence;)V
    .locals 1

    .line 3
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/h;->d(Ljava/lang/CharSequence;)V

    .line 4
    iget-object v0, p0, Landroidx/appcompat/app/h;->m:Landroidx/appcompat/app/g;

    iput-object p1, v0, Landroidx/appcompat/app/g;->d:Ljava/lang/CharSequence;

    .line 5
    iget-object v0, v0, Landroidx/appcompat/app/g;->n:Landroid/widget/TextView;

    if-eqz v0, :cond_0

    .line 6
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method
