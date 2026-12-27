.class public Lcom/anagh/openliquid/internal/Folder;
.super Landroid/widget/LinearLayout;
.source "SourceFile"

# interfaces
.implements Lcom/anagh/openliquid/internal/m0;
.implements Landroid/view/View$OnClickListener;
.implements Landroid/view/View$OnLongClickListener;
.implements Lcom/anagh/openliquid/internal/q0;
.implements Lcom/anagh/openliquid/internal/O0;
.implements Landroid/widget/TextView$OnEditorActionListener;
.implements Landroid/view/View$OnFocusChangeListener;
.implements Lcom/anagh/openliquid/internal/c0;
.implements Lcom/anagh/openliquid/internal/b3;
.implements Lg3/c;
.implements Lcom/anagh/openliquid/internal/X2;
.implements Lm3/i;


# static fields
.field public static l0:Ljava/lang/String;

.field public static m0:Ljava/lang/String;

.field public static final n0:LB/j;


# instance fields
.field public A:I

.field public B:I

.field public C:Z

.field public D:Z

.field public final E:Lcom/anagh/openliquid/internal/H0;

.field public final F:F

.field public final G:Lcom/anagh/openliquid/internal/C0;

.field public final H:Lcom/anagh/openliquid/internal/A0;

.field public I:Lcom/anagh/openliquid/internal/ExtendedEditText;

.field public J:I

.field public K:I

.field public L:I

.field public M:I

.field public N:Z

.field public O:Z

.field public P:Lcom/anagh/openliquid/internal/W2;

.field public Q:Landroid/view/View;

.field public R:Z

.field public S:Z

.field public T:Z

.field public U:Z

.field public V:Z

.field public W:Z

.field public a0:Z

.field public b0:Z

.field public c0:Z

.field public d0:Lcom/anagh/openliquid/internal/E0;

.field public e0:Z

.field public f0:Z

.field public g0:I

.field public h0:I

.field public i0:I

.field public final j0:Lcom/anagh/openliquid/internal/C0;

.field public final k:Lcom/anagh/openliquid/internal/a;

.field public final k0:Lcom/anagh/openliquid/internal/C0;

.field public final l:Lcom/anagh/openliquid/internal/a;

.field public final m:Lcom/anagh/openliquid/internal/a;

.field public final n:Lcom/anagh/openliquid/internal/a;

.field public final o:Ljava/util/ArrayList;

.field public final p:Landroid/view/inputmethod/InputMethodManager;

.field public final q:Lcom/anagh/openliquid/internal/Launcher;

.field public r:Lcom/anagh/openliquid/internal/d0;

.field public s:Lcom/anagh/openliquid/internal/P0;

.field public t:Lcom/anagh/openliquid/internal/FolderIcon;

.field public u:Lcom/anagh/openliquid/internal/FolderPagedView;

.field public v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

.field public w:Landroid/view/View;

.field public x:Lm3/e;

.field public y:Lm3/k;

.field public z:Landroid/graphics/Bitmap;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LB/j;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-direct {v0, v1}, LB/j;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/anagh/openliquid/internal/Folder;->n0:LB/j;

    .line 8
    .line 9
    return-void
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

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    new-instance p2, Lcom/anagh/openliquid/internal/a;

    .line 5
    .line 6
    invoke-direct {p2}, Lcom/anagh/openliquid/internal/a;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, Lcom/anagh/openliquid/internal/Folder;->k:Lcom/anagh/openliquid/internal/a;

    .line 10
    .line 11
    new-instance p2, Lcom/anagh/openliquid/internal/a;

    .line 12
    .line 13
    invoke-direct {p2}, Lcom/anagh/openliquid/internal/a;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p2, p0, Lcom/anagh/openliquid/internal/Folder;->l:Lcom/anagh/openliquid/internal/a;

    .line 17
    .line 18
    new-instance p2, Lcom/anagh/openliquid/internal/a;

    .line 19
    .line 20
    invoke-direct {p2}, Lcom/anagh/openliquid/internal/a;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p2, p0, Lcom/anagh/openliquid/internal/Folder;->m:Lcom/anagh/openliquid/internal/a;

    .line 24
    .line 25
    new-instance p2, Lcom/anagh/openliquid/internal/a;

    .line 26
    .line 27
    invoke-direct {p2}, Lcom/anagh/openliquid/internal/a;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p2, p0, Lcom/anagh/openliquid/internal/Folder;->n:Lcom/anagh/openliquid/internal/a;

    .line 31
    .line 32
    new-instance p2, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object p2, p0, Lcom/anagh/openliquid/internal/Folder;->o:Ljava/util/ArrayList;

    .line 38
    .line 39
    const/4 p2, 0x0

    .line 40
    iput p2, p0, Lcom/anagh/openliquid/internal/Folder;->A:I

    .line 41
    .line 42
    iput p2, p0, Lcom/anagh/openliquid/internal/Folder;->B:I

    .line 43
    .line 44
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/Folder;->C:Z

    .line 45
    .line 46
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/Folder;->D:Z

    .line 47
    .line 48
    new-instance v0, Lcom/anagh/openliquid/internal/C0;

    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    invoke-direct {v0, p0, v1}, Lcom/anagh/openliquid/internal/C0;-><init>(Lcom/anagh/openliquid/internal/Folder;I)V

    .line 52
    .line 53
    .line 54
    iput-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->G:Lcom/anagh/openliquid/internal/C0;

    .line 55
    .line 56
    new-instance v0, Lcom/anagh/openliquid/internal/A0;

    .line 57
    .line 58
    invoke-direct {v0, p0}, Lcom/anagh/openliquid/internal/A0;-><init>(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iput-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->H:Lcom/anagh/openliquid/internal/A0;

    .line 62
    .line 63
    const/4 v0, -0x1

    .line 64
    iput v0, p0, Lcom/anagh/openliquid/internal/Folder;->M:I

    .line 65
    .line 66
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/Folder;->N:Z

    .line 67
    .line 68
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/Folder;->O:Z

    .line 69
    .line 70
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/Folder;->S:Z

    .line 71
    .line 72
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/Folder;->T:Z

    .line 73
    .line 74
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/Folder;->U:Z

    .line 75
    .line 76
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/Folder;->V:Z

    .line 77
    .line 78
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/Folder;->W:Z

    .line 79
    .line 80
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/Folder;->a0:Z

    .line 81
    .line 82
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/Folder;->c0:Z

    .line 83
    .line 84
    iput v0, p0, Lcom/anagh/openliquid/internal/Folder;->h0:I

    .line 85
    .line 86
    iput v0, p0, Lcom/anagh/openliquid/internal/Folder;->i0:I

    .line 87
    .line 88
    new-instance v0, Lcom/anagh/openliquid/internal/C0;

    .line 89
    .line 90
    const/4 v1, 0x2

    .line 91
    invoke-direct {v0, p0, v1}, Lcom/anagh/openliquid/internal/C0;-><init>(Lcom/anagh/openliquid/internal/Folder;I)V

    .line 92
    .line 93
    .line 94
    iput-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->j0:Lcom/anagh/openliquid/internal/C0;

    .line 95
    .line 96
    new-instance v0, Lcom/anagh/openliquid/internal/C0;

    .line 97
    .line 98
    const/4 v1, 0x3

    .line 99
    invoke-direct {v0, p0, v1}, Lcom/anagh/openliquid/internal/C0;-><init>(Lcom/anagh/openliquid/internal/Folder;I)V

    .line 100
    .line 101
    .line 102
    iput-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->k0:Lcom/anagh/openliquid/internal/C0;

    .line 103
    .line 104
    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->setAlwaysDrawnWithCacheEnabled(Z)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    const-string v0, "input_method"

    .line 118
    .line 119
    invoke-virtual {p2, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    check-cast p2, Landroid/view/inputmethod/InputMethodManager;

    .line 124
    .line 125
    iput-object p2, p0, Lcom/anagh/openliquid/internal/Folder;->p:Landroid/view/inputmethod/InputMethodManager;

    .line 126
    .line 127
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 136
    .line 137
    const/high16 v1, 0x40b00000    # 5.5f

    .line 138
    .line 139
    mul-float v1, v1, v0

    .line 140
    .line 141
    iput v1, p0, Lcom/anagh/openliquid/internal/Folder;->F:F

    .line 142
    .line 143
    new-instance v1, Lcom/anagh/openliquid/internal/H0;

    .line 144
    .line 145
    const/high16 v2, 0x41c00000    # 24.0f

    .line 146
    .line 147
    mul-float v2, v2, v0

    .line 148
    .line 149
    invoke-direct {v1, p0, v2, v0}, Lcom/anagh/openliquid/internal/H0;-><init>(Lcom/anagh/openliquid/internal/Folder;FF)V

    .line 150
    .line 151
    .line 152
    iput-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->E:Lcom/anagh/openliquid/internal/H0;

    .line 153
    .line 154
    sget-object v0, Lcom/anagh/openliquid/internal/Folder;->l0:Ljava/lang/String;

    .line 155
    .line 156
    if-nez v0, :cond_0

    .line 157
    .line 158
    const v0, 0x7f1200c2

    .line 159
    .line 160
    .line 161
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    sput-object v0, Lcom/anagh/openliquid/internal/Folder;->l0:Ljava/lang/String;

    .line 166
    .line 167
    :cond_0
    sget-object v0, Lcom/anagh/openliquid/internal/Folder;->m0:Ljava/lang/String;

    .line 168
    .line 169
    if-nez v0, :cond_1

    .line 170
    .line 171
    const v0, 0x7f1200c1

    .line 172
    .line 173
    .line 174
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object p2

    .line 178
    sput-object p2, Lcom/anagh/openliquid/internal/Folder;->m0:Ljava/lang/String;

    .line 179
    .line 180
    :cond_1
    check-cast p1, Lcom/anagh/openliquid/internal/Launcher;

    .line 181
    .line 182
    iput-object p1, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 183
    .line 184
    const/4 p1, 0x1

    .line 185
    invoke-virtual {p0, p1}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 186
    .line 187
    .line 188
    return-void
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
.method public final A(Lcom/anagh/openliquid/internal/W2;)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Folder;->O:Z

    .line 3
    .line 4
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->P:Lcom/anagh/openliquid/internal/W2;

    .line 5
    .line 6
    if-ne p1, v1, :cond_0

    .line 7
    .line 8
    goto :goto_2

    .line 9
    :cond_0
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/Folder;->S(Lcom/anagh/openliquid/internal/W2;)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Landroid/view/View;->clearAnimation()V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 17
    .line 18
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    sub-int/2addr v2, v0

    .line 23
    :goto_0
    if-ltz v2, :cond_1

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Lcom/anagh/openliquid/internal/CellLayout;

    .line 30
    .line 31
    invoke-virtual {v3, p1}, Lcom/anagh/openliquid/internal/CellLayout;->removeView(Landroid/view/View;)V

    .line 32
    .line 33
    .line 34
    add-int/lit8 v2, v2, -0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    iget p1, p0, Lcom/anagh/openliquid/internal/Folder;->M:I

    .line 38
    .line 39
    if-ne p1, v0, :cond_2

    .line 40
    .line 41
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Folder;->N:Z

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->V()V

    .line 45
    .line 46
    .line 47
    :goto_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->getItemCount()I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-gt p1, v0, :cond_4

    .line 52
    .line 53
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Folder;->s:Lcom/anagh/openliquid/internal/P0;

    .line 54
    .line 55
    iget-boolean p1, p1, Lcom/anagh/openliquid/internal/P0;->C:Z

    .line 56
    .line 57
    if-eqz p1, :cond_3

    .line 58
    .line 59
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 60
    .line 61
    invoke-virtual {p1, p0, v0}, Lcom/anagh/openliquid/internal/Launcher;->closeFolder(Lcom/anagh/openliquid/internal/Folder;Z)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_3
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->Y()V

    .line 66
    .line 67
    .line 68
    :cond_4
    :goto_2
    return-void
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

.method public final B(Lcom/anagh/openliquid/internal/p0;)V
    .locals 3

    .line 1
    iget-boolean p1, p1, Lcom/anagh/openliquid/internal/p0;->e:Z

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Folder;->k0:Lcom/anagh/openliquid/internal/C0;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->l:Lcom/anagh/openliquid/internal/a;

    .line 8
    .line 9
    iput-object p1, v0, Lcom/anagh/openliquid/internal/a;->n:Lcom/anagh/openliquid/internal/I2;

    .line 10
    .line 11
    const-wide/16 v1, 0x190

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Lcom/anagh/openliquid/internal/a;->b(J)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Folder;->k:Lcom/anagh/openliquid/internal/a;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/a;->a()V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Folder;->m:Lcom/anagh/openliquid/internal/a;

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/a;->a()V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Folder;->n:Lcom/anagh/openliquid/internal/a;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/a;->a()V

    .line 29
    .line 30
    .line 31
    iget p1, p0, Lcom/anagh/openliquid/internal/Folder;->h0:I

    .line 32
    .line 33
    const/4 v0, -0x1

    .line 34
    if-eq p1, v0, :cond_2

    .line 35
    .line 36
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 37
    .line 38
    invoke-virtual {p1}, Landroid/view/View;->getScrollX()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    invoke-virtual {p1, v2}, Lcom/anagh/openliquid/internal/O2;->O(I)I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eq v1, v2, :cond_1

    .line 51
    .line 52
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    invoke-virtual {p1, v1}, Lcom/anagh/openliquid/internal/O2;->n0(I)V

    .line 57
    .line 58
    .line 59
    :cond_1
    iput v0, p0, Lcom/anagh/openliquid/internal/Folder;->h0:I

    .line 60
    .line 61
    :cond_2
    return-void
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

.method public final C()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Folder;->R:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Folder;->T:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->M()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->r:Lcom/anagh/openliquid/internal/d0;

    .line 13
    .line 14
    iget-object v0, v0, Lcom/anagh/openliquid/internal/d0;->m:Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    return-void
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

.method public final D(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 2
    .line 3
    invoke-static {p1, p2}, Le5/b;->E(Landroid/view/View;Landroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "sub_container"

    .line 7
    .line 8
    const-string v0, "folder"

    .line 9
    .line 10
    invoke-virtual {p2, p1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/O2;->getCurrentPage()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    const-string v0, "sub_container_page"

    .line 20
    .line 21
    invoke-virtual {p2, v0, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 22
    .line 23
    .line 24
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

.method public final F(Landroid/view/View;Lcom/anagh/openliquid/internal/p0;Z)V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Folder;->e0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lcom/anagh/openliquid/internal/E0;

    .line 6
    .line 7
    const/4 v6, 0x0

    .line 8
    move-object v2, p0

    .line 9
    move-object v3, p1

    .line 10
    move-object v4, p2

    .line 11
    move v5, p3

    .line 12
    invoke-direct/range {v1 .. v6}, Lcom/anagh/openliquid/internal/E0;-><init>(Landroid/view/ViewGroup;Landroid/view/View;Lcom/anagh/openliquid/internal/p0;ZI)V

    .line 13
    .line 14
    .line 15
    iput-object v1, v2, Lcom/anagh/openliquid/internal/Folder;->d0:Lcom/anagh/openliquid/internal/E0;

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    move-object v2, p0

    .line 19
    move-object v3, p1

    .line 20
    move-object v4, p2

    .line 21
    move v5, p3

    .line 22
    iget-object p1, v2, Lcom/anagh/openliquid/internal/Folder;->d0:Lcom/anagh/openliquid/internal/E0;

    .line 23
    .line 24
    const/4 p2, 0x1

    .line 25
    const/4 p3, 0x0

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 p1, 0x0

    .line 31
    :goto_0
    if-eqz v5, :cond_3

    .line 32
    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    iget-boolean p1, v2, Lcom/anagh/openliquid/internal/Folder;->f0:Z

    .line 36
    .line 37
    if-eqz p1, :cond_3

    .line 38
    .line 39
    :cond_2
    const/4 p1, 0x1

    .line 40
    goto :goto_1

    .line 41
    :cond_3
    const/4 p1, 0x0

    .line 42
    :goto_1
    if-eqz p1, :cond_4

    .line 43
    .line 44
    iget-boolean v0, v2, Lcom/anagh/openliquid/internal/Folder;->U:Z

    .line 45
    .line 46
    if-eqz v0, :cond_6

    .line 47
    .line 48
    iget-boolean v0, v2, Lcom/anagh/openliquid/internal/Folder;->W:Z

    .line 49
    .line 50
    if-nez v0, :cond_6

    .line 51
    .line 52
    if-eq v3, v2, :cond_6

    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->Y()V

    .line 55
    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_4
    iget-object v0, v4, Lcom/anagh/openliquid/internal/p0;->g:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v0, Lcom/anagh/openliquid/internal/W2;

    .line 61
    .line 62
    iget-object v1, v2, Lcom/anagh/openliquid/internal/Folder;->Q:Landroid/view/View;

    .line 63
    .line 64
    if-eqz v1, :cond_5

    .line 65
    .line 66
    invoke-virtual {v1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    if-ne v1, v0, :cond_5

    .line 71
    .line 72
    iget-object v1, v2, Lcom/anagh/openliquid/internal/Folder;->Q:Landroid/view/View;

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_5
    iget-object v1, v2, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 76
    .line 77
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/FolderPagedView;->A0(Lcom/anagh/openliquid/internal/W2;)Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    :goto_2
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->getItemsInReadingOrder()Ljava/util/ArrayList;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    iget v0, v0, Lcom/anagh/openliquid/internal/i1;->u:I

    .line 86
    .line 87
    invoke-virtual {v5, v0, v1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    iget-object v0, v2, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 91
    .line 92
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    invoke-virtual {v0, v1, v5, p2}, Lcom/anagh/openliquid/internal/FolderPagedView;->y0(ILjava/util/ArrayList;Z)V

    .line 97
    .line 98
    .line 99
    iput-boolean p2, v2, Lcom/anagh/openliquid/internal/Folder;->O:Z

    .line 100
    .line 101
    iput-boolean p2, v2, Lcom/anagh/openliquid/internal/Folder;->S:Z

    .line 102
    .line 103
    iget-object v0, v2, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 104
    .line 105
    invoke-virtual {v0, v4}, Lcom/anagh/openliquid/internal/FolderIcon;->o0(Lcom/anagh/openliquid/internal/p0;)V

    .line 106
    .line 107
    .line 108
    iput-boolean p3, v2, Lcom/anagh/openliquid/internal/Folder;->S:Z

    .line 109
    .line 110
    :cond_6
    :goto_3
    if-eq v3, v2, :cond_8

    .line 111
    .line 112
    iget-object v0, v2, Lcom/anagh/openliquid/internal/Folder;->l:Lcom/anagh/openliquid/internal/a;

    .line 113
    .line 114
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/a;->o:Z

    .line 115
    .line 116
    if-eqz v1, :cond_8

    .line 117
    .line 118
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/a;->a()V

    .line 119
    .line 120
    .line 121
    if-nez p1, :cond_7

    .line 122
    .line 123
    iput-boolean p2, v2, Lcom/anagh/openliquid/internal/Folder;->V:Z

    .line 124
    .line 125
    :cond_7
    iget-object p1, v2, Lcom/anagh/openliquid/internal/Folder;->n:Lcom/anagh/openliquid/internal/a;

    .line 126
    .line 127
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/a;->a()V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->M()V

    .line 131
    .line 132
    .line 133
    :cond_8
    iput-boolean p3, v2, Lcom/anagh/openliquid/internal/Folder;->U:Z

    .line 134
    .line 135
    iput-boolean p3, v2, Lcom/anagh/openliquid/internal/Folder;->T:Z

    .line 136
    .line 137
    iput-boolean p3, v2, Lcom/anagh/openliquid/internal/Folder;->W:Z

    .line 138
    .line 139
    const/4 p1, 0x0

    .line 140
    iput-object p1, v2, Lcom/anagh/openliquid/internal/Folder;->P:Lcom/anagh/openliquid/internal/W2;

    .line 141
    .line 142
    iput-object p1, v2, Lcom/anagh/openliquid/internal/Folder;->Q:Landroid/view/View;

    .line 143
    .line 144
    iput-boolean p3, v2, Lcom/anagh/openliquid/internal/Folder;->S:Z

    .line 145
    .line 146
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->e0()V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->getItemCount()I

    .line 150
    .line 151
    .line 152
    move-result p1

    .line 153
    iget-object p2, v2, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 154
    .line 155
    iget p2, p2, Lcom/anagh/openliquid/internal/FolderPagedView;->E0:I

    .line 156
    .line 157
    if-gt p1, p2, :cond_9

    .line 158
    .line 159
    iget-object p1, v2, Lcom/anagh/openliquid/internal/Folder;->s:Lcom/anagh/openliquid/internal/P0;

    .line 160
    .line 161
    const/4 p2, 0x4

    .line 162
    iget-object v0, v2, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 163
    .line 164
    invoke-virtual {p1, p2, v0, p3}, Lcom/anagh/openliquid/internal/P0;->h(ILandroid/content/Context;Z)V

    .line 165
    .line 166
    .line 167
    :cond_9
    return-void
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

.method public final G(Landroid/view/View;Z)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    instance-of v2, v1, Lcom/anagh/openliquid/internal/W2;

    .line 7
    .line 8
    if-eqz v2, :cond_2

    .line 9
    .line 10
    check-cast v1, Lcom/anagh/openliquid/internal/W2;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/view/View;->isInTouchMode()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x0

    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    return v3

    .line 20
    :cond_0
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 21
    .line 22
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    new-instance v4, Landroid/graphics/Point;

    .line 27
    .line 28
    invoke-direct {v4}, Landroid/graphics/Point;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, p1, v4, p0, p2}, Lcom/anagh/openliquid/internal/Workspace;->A0(Landroid/view/View;Landroid/graphics/Point;Lcom/anagh/openliquid/internal/m0;Z)V

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->P:Lcom/anagh/openliquid/internal/W2;

    .line 35
    .line 36
    iget p2, v1, Lcom/anagh/openliquid/internal/i1;->u:I

    .line 37
    .line 38
    iput p2, p0, Lcom/anagh/openliquid/internal/Folder;->L:I

    .line 39
    .line 40
    iput-object p1, p0, Lcom/anagh/openliquid/internal/Folder;->Q:Landroid/view/View;

    .line 41
    .line 42
    iget-object p2, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 43
    .line 44
    invoke-virtual {p2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    sub-int/2addr v1, v0

    .line 49
    :goto_0
    if-ltz v1, :cond_1

    .line 50
    .line 51
    invoke-virtual {p2, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    check-cast v2, Lcom/anagh/openliquid/internal/CellLayout;

    .line 56
    .line 57
    invoke-virtual {v2, p1}, Lcom/anagh/openliquid/internal/CellLayout;->removeView(Landroid/view/View;)V

    .line 58
    .line 59
    .line 60
    add-int/lit8 v1, v1, -0x1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Folder;->s:Lcom/anagh/openliquid/internal/P0;

    .line 64
    .line 65
    iget-object p2, p0, Lcom/anagh/openliquid/internal/Folder;->P:Lcom/anagh/openliquid/internal/W2;

    .line 66
    .line 67
    invoke-virtual {p1, p2}, Lcom/anagh/openliquid/internal/P0;->g(Lcom/anagh/openliquid/internal/W2;)V

    .line 68
    .line 69
    .line 70
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Folder;->T:Z

    .line 71
    .line 72
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/Folder;->W:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    .line 74
    return v0

    .line 75
    :catchall_0
    move-exception p1

    .line 76
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    :cond_2
    return v0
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
.end method

.method public final H(Lm3/e;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    sget-object v0, Lcom/anagh/openliquid/internal/BubbleTextView;->x1:Landroid/util/SparseArray;

    .line 6
    .line 7
    invoke-static {}, Lw3/b;->q()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_3

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x0

    .line 21
    const/4 v2, 0x0

    .line 22
    :goto_0
    if-ge v2, v0, :cond_4

    .line 23
    .line 24
    iget-object v3, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 25
    .line 26
    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    check-cast v3, Lcom/anagh/openliquid/internal/CellLayout;

    .line 31
    .line 32
    if-eqz v3, :cond_3

    .line 33
    .line 34
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    if-nez v4, :cond_1

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_1
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3}, Landroid/view/ViewGroup;->getChildCount()I

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    const/4 v5, 0x0

    .line 50
    :goto_1
    if-ge v5, v4, :cond_3

    .line 51
    .line 52
    invoke-virtual {v3, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    instance-of v7, v6, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 57
    .line 58
    if-eqz v7, :cond_2

    .line 59
    .line 60
    check-cast v6, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 61
    .line 62
    invoke-virtual {v6, p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 63
    .line 64
    .line 65
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_3
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_4
    :goto_3
    return-void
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

.method public final I()V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const v3, 0x7f070111

    .line 14
    .line 15
    .line 16
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    iget-object v3, p0, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 21
    .line 22
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredHeight()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    add-int/2addr v3, v2

    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    add-int/2addr v4, v2

    .line 36
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 37
    .line 38
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/FolderPagedView;->getDesiredWidth()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    add-int/2addr v2, v4

    .line 43
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    add-int/2addr v5, v4

    .line 52
    iget-object v4, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 53
    .line 54
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/FolderPagedView;->getDesiredHeight()I

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    add-int/2addr v4, v5

    .line 59
    add-int/2addr v4, v3

    .line 60
    const/4 v5, 0x0

    .line 61
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    instance-of v7, v6, Landroid/view/View;

    .line 66
    .line 67
    if-eqz v7, :cond_0

    .line 68
    .line 69
    check-cast v6, Landroid/view/View;

    .line 70
    .line 71
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    if-lez v7, :cond_0

    .line 76
    .line 77
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    .line 78
    .line 79
    .line 80
    move-result v6

    .line 81
    goto :goto_1

    .line 82
    :cond_0
    if-eqz v0, :cond_1

    .line 83
    .line 84
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    goto :goto_0

    .line 89
    :cond_1
    const/4 v6, 0x0

    .line 90
    :goto_0
    if-eqz v6, :cond_2

    .line 91
    .line 92
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/b0;->f()I

    .line 93
    .line 94
    .line 95
    move-result v6

    .line 96
    goto :goto_1

    .line 97
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    invoke-virtual {v6}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 102
    .line 103
    .line 104
    move-result-object v6

    .line 105
    iget v6, v6, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 106
    .line 107
    :goto_1
    sub-int v7, v6, v2

    .line 108
    .line 109
    div-int/lit8 v8, v7, 0x2

    .line 110
    .line 111
    if-gt v2, v6, :cond_3

    .line 112
    .line 113
    invoke-static {v8, v7}, Ljava/lang/Math;->min(II)I

    .line 114
    .line 115
    .line 116
    move-result v6

    .line 117
    invoke-static {v5, v6}, Ljava/lang/Math;->max(II)I

    .line 118
    .line 119
    .line 120
    move-result v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 121
    goto :goto_2

    .line 122
    :catchall_0
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 123
    .line 124
    .line 125
    move-result-object v6

    .line 126
    const v7, 0x7f070112

    .line 127
    .line 128
    .line 129
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 130
    .line 131
    .line 132
    move-result v8

    .line 133
    :cond_3
    :goto_2
    :try_start_1
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 134
    .line 135
    .line 136
    move-result-object v6

    .line 137
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    instance-of v9, v7, Landroid/view/View;

    .line 142
    .line 143
    if-eqz v9, :cond_4

    .line 144
    .line 145
    check-cast v7, Landroid/view/View;

    .line 146
    .line 147
    invoke-virtual {v7}, Landroid/view/View;->getHeight()I

    .line 148
    .line 149
    .line 150
    move-result v9

    .line 151
    if-lez v9, :cond_4

    .line 152
    .line 153
    invoke-virtual {v7}, Landroid/view/View;->getHeight()I

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    goto :goto_3

    .line 158
    :cond_4
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    if-eqz v0, :cond_5

    .line 163
    .line 164
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/b0;->e()I

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    goto :goto_3

    .line 169
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    iget v0, v0, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 178
    .line 179
    :goto_3
    iget-object v7, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 180
    .line 181
    invoke-virtual {v7}, Lcom/anagh/openliquid/internal/FolderPagedView;->getDesiredHeight()I

    .line 182
    .line 183
    .line 184
    move-result v7

    .line 185
    sub-int v7, v0, v7

    .line 186
    .line 187
    div-int/lit8 v7, v7, 0x2

    .line 188
    .line 189
    sub-int/2addr v7, v3

    .line 190
    if-eqz v6, :cond_6

    .line 191
    .line 192
    iget v5, v6, Lcom/anagh/openliquid/internal/b0;->k:I

    .line 193
    .line 194
    :cond_6
    sub-int/2addr v0, v4

    .line 195
    invoke-static {v5, v0}, Ljava/lang/Math;->max(II)I

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    invoke-static {v7, v0}, Ljava/lang/Math;->min(II)I

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    invoke-static {v5, v0}, Ljava/lang/Math;->max(II)I

    .line 204
    .line 205
    .line 206
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 207
    goto :goto_4

    .line 208
    :catchall_1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    const v3, 0x7f070113

    .line 213
    .line 214
    .line 215
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    :goto_4
    int-to-float v3, v2

    .line 220
    const/high16 v5, 0x3f000000    # 0.5f

    .line 221
    .line 222
    mul-float v3, v3, v5

    .line 223
    .line 224
    invoke-virtual {p0, v3}, Landroid/view/View;->setPivotX(F)V

    .line 225
    .line 226
    .line 227
    int-to-float v3, v4

    .line 228
    mul-float v3, v3, v5

    .line 229
    .line 230
    invoke-virtual {p0, v3}, Landroid/view/View;->setPivotY(F)V

    .line 231
    .line 232
    .line 233
    const/high16 v3, 0x3f800000    # 1.0f

    .line 234
    .line 235
    invoke-virtual {p0, v3}, Landroid/view/View;->setScaleX(F)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {p0, v3}, Landroid/view/View;->setScaleY(F)V

    .line 239
    .line 240
    .line 241
    const/4 v3, 0x0

    .line 242
    invoke-virtual {p0, v3}, Landroid/view/View;->setTranslationX(F)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {p0, v3}, Landroid/view/View;->setTranslationY(F)V

    .line 246
    .line 247
    .line 248
    iput v2, v1, Landroid/widget/FrameLayout$LayoutParams;->width:I

    .line 249
    .line 250
    iput v4, v1, Landroid/widget/FrameLayout$LayoutParams;->height:I

    .line 251
    .line 252
    iput v8, v1, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->b:I

    .line 253
    .line 254
    iput v0, v1, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->c:I

    .line 255
    .line 256
    return-void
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

.method public final J()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Folder;->c0:Z

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    const/4 v1, 0x0

    .line 16
    :goto_0
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 17
    .line 18
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-ge v1, v2, :cond_0

    .line 23
    .line 24
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 25
    .line 26
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/anagh/openliquid/internal/CellLayout;

    .line 31
    .line 32
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/V2;->a()V

    .line 37
    .line 38
    .line 39
    add-int/lit8 v1, v1, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception v0

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Folder;->c0:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    return-void

    .line 47
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    :cond_1
    return-void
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

.method public final K(Z)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->E:Lcom/anagh/openliquid/internal/H0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/H0;->k()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/H0;->d()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/H0;->e()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/H0;->i()V

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/H0;->q(Z)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/H0;->p(Z)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/H0;->n()V

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/H0;->m(Z)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/H0;->j(Z)V

    .line 30
    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    iput v3, v0, Lcom/anagh/openliquid/internal/H0;->V:F

    .line 34
    .line 35
    iget-object v4, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 36
    .line 37
    const/high16 v5, 0x3f800000    # 1.0f

    .line 38
    .line 39
    invoke-virtual {v4, v5}, Landroid/view/View;->setScaleX(F)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v4, v5}, Landroid/view/View;->setScaleY(F)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v4, v3}, Landroid/view/View;->setTranslationX(F)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4, v3}, Landroid/view/View;->setTranslationY(F)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v4, v5}, Landroid/view/View;->setAlpha(F)V

    .line 52
    .line 53
    .line 54
    iget-object v6, v4, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 55
    .line 56
    if-eqz v6, :cond_0

    .line 57
    .line 58
    invoke-virtual {v6, v5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 59
    .line 60
    .line 61
    iget-object v6, v4, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 62
    .line 63
    invoke-virtual {v6, v5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 64
    .line 65
    .line 66
    iget-object v6, v4, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 67
    .line 68
    invoke-virtual {v6, v3}, Landroid/view/View;->setTranslationX(F)V

    .line 69
    .line 70
    .line 71
    iget-object v6, v4, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 72
    .line 73
    invoke-virtual {v6, v3}, Landroid/view/View;->setTranslationY(F)V

    .line 74
    .line 75
    .line 76
    iget-object v6, v4, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 77
    .line 78
    invoke-virtual {v6, v5}, Landroid/view/View;->setAlpha(F)V

    .line 79
    .line 80
    .line 81
    iget-object v6, v4, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 82
    .line 83
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 84
    .line 85
    .line 86
    :cond_0
    iget-object v6, v4, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 87
    .line 88
    if-eqz v6, :cond_1

    .line 89
    .line 90
    invoke-virtual {v6, v5}, Landroid/view/View;->setAlpha(F)V

    .line 91
    .line 92
    .line 93
    :cond_1
    iget-object v6, v4, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 94
    .line 95
    if-eqz v6, :cond_2

    .line 96
    .line 97
    invoke-virtual {v6, v5}, Landroid/view/View;->setAlpha(F)V

    .line 98
    .line 99
    .line 100
    iget-object v6, v4, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 101
    .line 102
    invoke-virtual {v6, v3}, Landroid/view/View;->setTranslationY(F)V

    .line 103
    .line 104
    .line 105
    :cond_2
    iget-object v3, v4, Lcom/anagh/openliquid/internal/Folder;->w:Landroid/view/View;

    .line 106
    .line 107
    if-eqz v3, :cond_3

    .line 108
    .line 109
    invoke-virtual {v3, v5}, Landroid/view/View;->setAlpha(F)V

    .line 110
    .line 111
    .line 112
    :cond_3
    iput-boolean v1, v0, Lcom/anagh/openliquid/internal/H0;->N:Z

    .line 113
    .line 114
    iput-boolean v1, v0, Lcom/anagh/openliquid/internal/H0;->L:Z

    .line 115
    .line 116
    iput-boolean v1, v0, Lcom/anagh/openliquid/internal/H0;->Y:Z

    .line 117
    .line 118
    const/high16 v3, -0x40800000    # -1.0f

    .line 119
    .line 120
    iput v3, v0, Lcom/anagh/openliquid/internal/H0;->X:F

    .line 121
    .line 122
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->J()V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->N()V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->b0()V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    check-cast v0, Lcom/anagh/openliquid/internal/DragLayer;

    .line 136
    .line 137
    if-eqz v0, :cond_4

    .line 138
    .line 139
    invoke-virtual {v0, p0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 140
    .line 141
    .line 142
    :cond_4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->r:Lcom/anagh/openliquid/internal/d0;

    .line 143
    .line 144
    iget-object v0, v0, Lcom/anagh/openliquid/internal/d0;->l:Ljava/util/ArrayList;

    .line 145
    .line 146
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    invoke-virtual {p0}, Landroid/view/View;->clearFocus()V

    .line 150
    .line 151
    .line 152
    if-eqz p1, :cond_5

    .line 153
    .line 154
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 155
    .line 156
    if-eqz p1, :cond_5

    .line 157
    .line 158
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 159
    .line 160
    .line 161
    :cond_5
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/Folder;->N:Z

    .line 162
    .line 163
    if-eqz p1, :cond_6

    .line 164
    .line 165
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->V()V

    .line 166
    .line 167
    .line 168
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/Folder;->N:Z

    .line 169
    .line 170
    :cond_6
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->getItemCount()I

    .line 171
    .line 172
    .line 173
    move-result p1

    .line 174
    if-gt p1, v2, :cond_8

    .line 175
    .line 176
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/Folder;->T:Z

    .line 177
    .line 178
    if-nez p1, :cond_7

    .line 179
    .line 180
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Folder;->V:Z

    .line 181
    .line 182
    if-nez v0, :cond_7

    .line 183
    .line 184
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->Y()V

    .line 185
    .line 186
    .line 187
    goto :goto_0

    .line 188
    :cond_7
    if-eqz p1, :cond_8

    .line 189
    .line 190
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/Folder;->U:Z

    .line 191
    .line 192
    :cond_8
    :goto_0
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/Folder;->V:Z

    .line 193
    .line 194
    const/4 p1, 0x0

    .line 195
    iput-object p1, p0, Lcom/anagh/openliquid/internal/Folder;->P:Lcom/anagh/openliquid/internal/W2;

    .line 196
    .line 197
    iput-object p1, p0, Lcom/anagh/openliquid/internal/Folder;->Q:Landroid/view/View;

    .line 198
    .line 199
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/Folder;->S:Z

    .line 200
    .line 201
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/Folder;->R:Z

    .line 202
    .line 203
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 204
    .line 205
    if-eqz p1, :cond_9

    .line 206
    .line 207
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->onFolderCloseAnimationFinished()V

    .line 208
    .line 209
    .line 210
    :cond_9
    iput v1, p0, Lcom/anagh/openliquid/internal/Folder;->M:I

    .line 211
    .line 212
    return-void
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

.method public final L(Ljava/util/ArrayList;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_3

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    :goto_0
    :try_start_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-ge v0, v1, :cond_2

    .line 14
    .line 15
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/anagh/openliquid/internal/CellLayout;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1, p1}, Lcom/anagh/openliquid/internal/V2;->b(Ljava/util/ArrayList;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    goto :goto_2

    .line 41
    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    :cond_2
    :goto_3
    return-void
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

.method public final M()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->s:Lcom/anagh/openliquid/internal/P0;

    .line 2
    .line 3
    iget-boolean v0, v0, Lcom/anagh/openliquid/internal/P0;->C:Z

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->closeFolder()V

    .line 11
    .line 12
    .line 13
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/Folder;->N:Z

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget v0, p0, Lcom/anagh/openliquid/internal/Folder;->M:I

    .line 17
    .line 18
    if-ne v0, v1, :cond_1

    .line 19
    .line 20
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/Folder;->N:Z

    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->V()V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    iput-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->P:Lcom/anagh/openliquid/internal/W2;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->Q:Landroid/view/View;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Folder;->S:Z

    .line 33
    .line 34
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Folder;->R:Z

    .line 35
    .line 36
    return-void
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

.method public final N()V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Folder;->D:Z

    .line 3
    .line 4
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->z:Landroid/graphics/Bitmap;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->z:Landroid/graphics/Bitmap;

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->recycle()V

    .line 17
    .line 18
    .line 19
    :cond_0
    const/4 v1, 0x0

    .line 20
    iput-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->z:Landroid/graphics/Bitmap;

    .line 21
    .line 22
    iput v0, p0, Lcom/anagh/openliquid/internal/Folder;->A:I

    .line 23
    .line 24
    iput v0, p0, Lcom/anagh/openliquid/internal/Folder;->B:I

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->X()V

    .line 27
    .line 28
    .line 29
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 30
    .line 31
    if-eqz v2, :cond_5

    .line 32
    .line 33
    sget-object v2, Lcom/anagh/openliquid/internal/BubbleTextView;->x1:Landroid/util/SparseArray;

    .line 34
    .line 35
    invoke-static {}, Lw3/b;->q()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-nez v2, :cond_1

    .line 40
    .line 41
    goto :goto_3

    .line 42
    :cond_1
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 43
    .line 44
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    const/4 v3, 0x0

    .line 49
    :goto_0
    if-ge v3, v2, :cond_5

    .line 50
    .line 51
    iget-object v4, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 52
    .line 53
    invoke-virtual {v4, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    check-cast v4, Lcom/anagh/openliquid/internal/CellLayout;

    .line 58
    .line 59
    if-eqz v4, :cond_4

    .line 60
    .line 61
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    if-nez v5, :cond_2

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_2
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-virtual {v4}, Landroid/view/ViewGroup;->getChildCount()I

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    const/4 v6, 0x0

    .line 77
    :goto_1
    if-ge v6, v5, :cond_4

    .line 78
    .line 79
    invoke-virtual {v4, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    instance-of v8, v7, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 84
    .line 85
    if-eqz v8, :cond_3

    .line 86
    .line 87
    check-cast v7, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 88
    .line 89
    invoke-virtual {v7, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setLiveBackdropSource(Lm3/q;)V

    .line 90
    .line 91
    .line 92
    :cond_3
    add-int/lit8 v6, v6, 0x1

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_4
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_5
    :goto_3
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 99
    .line 100
    if-eqz v2, :cond_6

    .line 101
    .line 102
    invoke-virtual {v2, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setLiveBackdropSource(Lm3/q;)V

    .line 103
    .line 104
    .line 105
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 106
    .line 107
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 108
    .line 109
    .line 110
    :cond_6
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 111
    .line 112
    if-eqz v2, :cond_7

    .line 113
    .line 114
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 115
    .line 116
    .line 117
    :cond_7
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 118
    .line 119
    if-eqz v2, :cond_8

    .line 120
    .line 121
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    if-eqz v3, :cond_8

    .line 126
    .line 127
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-virtual {v2, p0}, Lcom/anagh/openliquid/internal/DragLayer;->isBackdropTarget(Landroid/view/View;)Z

    .line 132
    .line 133
    .line 134
    move-result v3

    .line 135
    if-eqz v3, :cond_8

    .line 136
    .line 137
    invoke-virtual {v2, v0}, Lcom/anagh/openliquid/internal/DragLayer;->setFolderBackdropFrozen(Z)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v2, p0, v1, v0, v1}, Lcom/anagh/openliquid/internal/DragLayer;->setFolderBackdropCapture(Landroid/view/View;Landroid/view/View;ZLcom/anagh/openliquid/internal/j0;)V

    .line 141
    .line 142
    .line 143
    :cond_8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->y:Lm3/k;

    .line 144
    .line 145
    if-eqz v0, :cond_9

    .line 146
    .line 147
    invoke-virtual {v0}, Lm3/k;->a()V

    .line 148
    .line 149
    .line 150
    iput-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->y:Lm3/k;

    .line 151
    .line 152
    :cond_9
    return-void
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

.method public final O()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->p:Landroid/view/inputmethod/InputMethodManager;

    .line 7
    .line 8
    invoke-virtual {v2, v0, v1}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->P()V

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

.method public final P()V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 4
    .line 5
    sget-object v3, Lcom/anagh/openliquid/internal/Folder;->m0:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 11
    .line 12
    invoke-virtual {v2}, Landroidx/appcompat/widget/AppCompatEditText;->getText()Landroid/text/Editable;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    iget-object v3, p0, Lcom/anagh/openliquid/internal/Folder;->s:Lcom/anagh/openliquid/internal/P0;

    .line 21
    .line 22
    iput-object v2, v3, Lcom/anagh/openliquid/internal/i1;->y:Ljava/lang/CharSequence;

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    :goto_0
    iget-object v5, v3, Lcom/anagh/openliquid/internal/P0;->D:Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 28
    .line 29
    .line 30
    move-result v6

    .line 31
    if-ge v4, v6, :cond_0

    .line 32
    .line 33
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    check-cast v5, Lcom/anagh/openliquid/internal/O0;

    .line 38
    .line 39
    invoke-interface {v5, v2}, Lcom/anagh/openliquid/internal/O0;->a(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    add-int/2addr v4, v0

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    iget-object v3, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 45
    .line 46
    iget-object v4, p0, Lcom/anagh/openliquid/internal/Folder;->s:Lcom/anagh/openliquid/internal/P0;

    .line 47
    .line 48
    invoke-static {v3, v4}, Lcom/anagh/openliquid/internal/LauncherModel;->G(Landroid/content/Context;Lcom/anagh/openliquid/internal/i1;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    const v4, 0x7f1200c5

    .line 56
    .line 57
    .line 58
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    new-array v0, v0, [Ljava/lang/Object;

    .line 63
    .line 64
    aput-object v2, v0, v1

    .line 65
    .line 66
    invoke-static {v3, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/Folder;->c0(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 74
    .line 75
    invoke-virtual {v0}, Landroid/view/View;->clearFocus()V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 79
    .line 80
    invoke-virtual {v0}, Landroidx/appcompat/widget/AppCompatEditText;->getText()Landroid/text/Editable;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-static {v0, v1, v1}, Landroid/text/Selection;->setSelection(Landroid/text/Spannable;II)V

    .line 85
    .line 86
    .line 87
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/Folder;->a0:Z

    .line 88
    .line 89
    return-void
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

.method public final R(Lcom/anagh/openliquid/internal/p0;[F)I
    .locals 13

    .line 1
    invoke-virtual {p1, p2}, Lcom/anagh/openliquid/internal/p0;->a([F)[F

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    aget v1, p1, v0

    .line 9
    .line 10
    float-to-int v1, v1

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    sub-int v4, v1, v2

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    aget p1, p1, v1

    .line 19
    .line 20
    float-to-int p1, p1

    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    sub-int v5, p1, v2

    .line 26
    .line 27
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    invoke-virtual {p2, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    move-object v3, v2

    .line 36
    check-cast v3, Lcom/anagh/openliquid/internal/CellLayout;

    .line 37
    .line 38
    sget-object v11, Lcom/anagh/openliquid/internal/FolderPagedView;->M0:[I

    .line 39
    .line 40
    const/4 v10, 0x0

    .line 41
    const/4 v12, 0x0

    .line 42
    const/4 v6, 0x1

    .line 43
    const/4 v7, 0x1

    .line 44
    move v8, v6

    .line 45
    move v9, v7

    .line 46
    invoke-virtual/range {v3 .. v12}, Lcom/anagh/openliquid/internal/CellLayout;->r(IIIIIIZ[I[I)[I

    .line 47
    .line 48
    .line 49
    iget-object v2, p2, Lcom/anagh/openliquid/internal/FolderPagedView;->I0:Lcom/anagh/openliquid/internal/Folder;

    .line 50
    .line 51
    invoke-virtual {v2}, Landroid/view/View;->getLayoutDirection()I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-ne v2, v1, :cond_0

    .line 56
    .line 57
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/CellLayout;->getCountX()I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    aget v3, v11, v0

    .line 62
    .line 63
    sub-int/2addr v2, v3

    .line 64
    sub-int/2addr v2, v1

    .line 65
    aput v2, v11, v0

    .line 66
    .line 67
    :cond_0
    iget v2, p2, Lcom/anagh/openliquid/internal/FolderPagedView;->F0:I

    .line 68
    .line 69
    sub-int/2addr v2, v1

    .line 70
    iget v3, p2, Lcom/anagh/openliquid/internal/FolderPagedView;->E0:I

    .line 71
    .line 72
    mul-int p1, p1, v3

    .line 73
    .line 74
    aget v1, v11, v1

    .line 75
    .line 76
    iget p2, p2, Lcom/anagh/openliquid/internal/FolderPagedView;->G0:I

    .line 77
    .line 78
    mul-int v1, v1, p2

    .line 79
    .line 80
    add-int/2addr v1, p1

    .line 81
    aget p1, v11, v0

    .line 82
    .line 83
    add-int/2addr v1, p1

    .line 84
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    return p1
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

.method public final S(Lcom/anagh/openliquid/internal/W2;)Landroid/view/View;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 6
    .line 7
    .line 8
    move-result v3

    .line 9
    if-ge v2, v3, :cond_4

    .line 10
    .line 11
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    check-cast v3, Lcom/anagh/openliquid/internal/CellLayout;

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    :goto_1
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/CellLayout;->getCountY()I

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    if-ge v4, v5, :cond_3

    .line 23
    .line 24
    const/4 v5, 0x0

    .line 25
    :goto_2
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/CellLayout;->getCountX()I

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    if-ge v5, v6, :cond_2

    .line 30
    .line 31
    iget-object v6, v3, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 32
    .line 33
    invoke-virtual {v6, v5, v4}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    if-eqz v6, :cond_1

    .line 38
    .line 39
    invoke-virtual {v6}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v7

    .line 43
    check-cast v7, Lcom/anagh/openliquid/internal/i1;

    .line 44
    .line 45
    if-ne v7, p1, :cond_0

    .line 46
    .line 47
    const/4 v7, 0x1

    .line 48
    goto :goto_3

    .line 49
    :cond_0
    const/4 v7, 0x0

    .line 50
    :goto_3
    if-eqz v7, :cond_1

    .line 51
    .line 52
    goto :goto_4

    .line 53
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_4
    const/4 v6, 0x0

    .line 63
    :goto_4
    return-object v6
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

.method public final T(Lcom/anagh/openliquid/internal/p0;)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->n:Lcom/anagh/openliquid/internal/a;

    .line 4
    .line 5
    iget-boolean v2, v2, Lcom/anagh/openliquid/internal/a;->o:Z

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    goto/16 :goto_4

    .line 10
    .line 11
    :cond_0
    const/4 v2, 0x2

    .line 12
    new-array v2, v2, [F

    .line 13
    .line 14
    invoke-virtual {p0, p1, v2}, Lcom/anagh/openliquid/internal/Folder;->R(Lcom/anagh/openliquid/internal/p0;[F)I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    iput v3, p0, Lcom/anagh/openliquid/internal/Folder;->J:I

    .line 19
    .line 20
    iget v4, p0, Lcom/anagh/openliquid/internal/Folder;->K:I

    .line 21
    .line 22
    if-eq v3, v4, :cond_1

    .line 23
    .line 24
    iget-object v3, p0, Lcom/anagh/openliquid/internal/Folder;->k:Lcom/anagh/openliquid/internal/a;

    .line 25
    .line 26
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/a;->a()V

    .line 27
    .line 28
    .line 29
    iget-object v4, p0, Lcom/anagh/openliquid/internal/Folder;->j0:Lcom/anagh/openliquid/internal/C0;

    .line 30
    .line 31
    iput-object v4, v3, Lcom/anagh/openliquid/internal/a;->n:Lcom/anagh/openliquid/internal/I2;

    .line 32
    .line 33
    const-wide/16 v4, 0xfa

    .line 34
    .line 35
    invoke-virtual {v3, v4, v5}, Lcom/anagh/openliquid/internal/a;->b(J)V

    .line 36
    .line 37
    .line 38
    iget v3, p0, Lcom/anagh/openliquid/internal/Folder;->J:I

    .line 39
    .line 40
    iput v3, p0, Lcom/anagh/openliquid/internal/Folder;->K:I

    .line 41
    .line 42
    iget-object v3, p1, Lcom/anagh/openliquid/internal/p0;->m:LI2/D;

    .line 43
    .line 44
    if-eqz v3, :cond_1

    .line 45
    .line 46
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    iget v5, p0, Lcom/anagh/openliquid/internal/Folder;->J:I

    .line 51
    .line 52
    add-int/2addr v5, v1

    .line 53
    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    new-array v6, v1, [Ljava/lang/Object;

    .line 58
    .line 59
    aput-object v5, v6, v0

    .line 60
    .line 61
    const v5, 0x7f120134

    .line 62
    .line 63
    .line 64
    invoke-virtual {v4, v5, v6}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    invoke-virtual {v3, v4}, LI2/D;->a(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    aget v2, v2, v0

    .line 72
    .line 73
    iget-object v3, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 74
    .line 75
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    iget-object v4, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 80
    .line 81
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/FolderPagedView;->getCurrentCellLayout()Lcom/anagh/openliquid/internal/CellLayout;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/CellLayout;->getCellWidth()I

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    int-to-float v4, v4

    .line 90
    const v5, 0x3ee66666    # 0.45f

    .line 91
    .line 92
    .line 93
    mul-float v4, v4, v5

    .line 94
    .line 95
    cmpg-float v5, v2, v4

    .line 96
    .line 97
    if-gez v5, :cond_2

    .line 98
    .line 99
    const/4 v5, 0x1

    .line 100
    goto :goto_0

    .line 101
    :cond_2
    const/4 v5, 0x0

    .line 102
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 103
    .line 104
    .line 105
    move-result v6

    .line 106
    int-to-float v6, v6

    .line 107
    sub-float/2addr v6, v4

    .line 108
    cmpl-float v2, v2, v6

    .line 109
    .line 110
    if-lez v2, :cond_3

    .line 111
    .line 112
    const/4 v2, 0x1

    .line 113
    goto :goto_1

    .line 114
    :cond_3
    const/4 v2, 0x0

    .line 115
    :goto_1
    if-lez v3, :cond_5

    .line 116
    .line 117
    iget-object v4, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 118
    .line 119
    iget-boolean v4, v4, Lcom/anagh/openliquid/internal/FolderPagedView;->y0:Z

    .line 120
    .line 121
    if-eqz v4, :cond_4

    .line 122
    .line 123
    if-eqz v2, :cond_5

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_4
    if-eqz v5, :cond_5

    .line 127
    .line 128
    :goto_2
    invoke-virtual {p0, v0, p1}, Lcom/anagh/openliquid/internal/Folder;->d0(ILcom/anagh/openliquid/internal/p0;)V

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :cond_5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 133
    .line 134
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/O2;->getPageCount()I

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    sub-int/2addr v0, v1

    .line 139
    if-ge v3, v0, :cond_7

    .line 140
    .line 141
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 142
    .line 143
    iget-boolean v0, v0, Lcom/anagh/openliquid/internal/FolderPagedView;->y0:Z

    .line 144
    .line 145
    if-eqz v0, :cond_6

    .line 146
    .line 147
    if-eqz v5, :cond_7

    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_6
    if-eqz v2, :cond_7

    .line 151
    .line 152
    :goto_3
    invoke-virtual {p0, v1, p1}, Lcom/anagh/openliquid/internal/Folder;->d0(ILcom/anagh/openliquid/internal/p0;)V

    .line 153
    .line 154
    .line 155
    return-void

    .line 156
    :cond_7
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Folder;->m:Lcom/anagh/openliquid/internal/a;

    .line 157
    .line 158
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/a;->a()V

    .line 159
    .line 160
    .line 161
    iget p1, p0, Lcom/anagh/openliquid/internal/Folder;->h0:I

    .line 162
    .line 163
    const/4 v0, -0x1

    .line 164
    if-eq p1, v0, :cond_9

    .line 165
    .line 166
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 167
    .line 168
    invoke-virtual {p1}, Landroid/view/View;->getScrollX()I

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 173
    .line 174
    .line 175
    move-result v2

    .line 176
    invoke-virtual {p1, v2}, Lcom/anagh/openliquid/internal/O2;->O(I)I

    .line 177
    .line 178
    .line 179
    move-result v2

    .line 180
    if-eq v1, v2, :cond_8

    .line 181
    .line 182
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    invoke-virtual {p1, v1}, Lcom/anagh/openliquid/internal/O2;->n0(I)V

    .line 187
    .line 188
    .line 189
    :cond_8
    iput v0, p0, Lcom/anagh/openliquid/internal/Folder;->h0:I

    .line 190
    .line 191
    :cond_9
    :goto_4
    return-void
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

.method public final U()V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->isShaking()Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Folder;->c0:Z

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    :goto_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-ge v0, v1, :cond_0

    .line 22
    .line 23
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lcom/anagh/openliquid/internal/CellLayout;

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/V2;->p()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    .line 38
    add-int/lit8 v0, v0, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    :cond_0
    return-void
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

.method public final V()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->getItemsInReadingOrder()Ljava/util/ArrayList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, -0x1

    .line 12
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x1

    .line 17
    invoke-virtual {v1, v2, v0, v3}, Lcom/anagh/openliquid/internal/FolderPagedView;->y0(ILjava/util/ArrayList;Z)V

    .line 18
    .line 19
    .line 20
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/Folder;->O:Z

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
.end method

.method public final W()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_3

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    :goto_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-ge v0, v1, :cond_2

    .line 14
    .line 15
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/anagh/openliquid/internal/CellLayout;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/V2;->m()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    goto :goto_2

    .line 41
    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    :cond_2
    :goto_3
    return-void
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

.method public final X()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->x:Lm3/e;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/Folder;->H(Lm3/e;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->x:Lm3/e;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v4, 0x0

    .line 22
    const/4 v2, 0x0

    .line 23
    const/4 v5, 0x0

    .line 24
    const/4 v6, 0x0

    .line 25
    invoke-virtual/range {v1 .. v6}, Lm3/e;->f(Landroid/graphics/Bitmap;IIII)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->x:Lm3/e;

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    invoke-virtual {v0, v1}, Lm3/e;->e(Z)V

    .line 32
    .line 33
    .line 34
    :cond_1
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

.method public final Y()V
    .locals 5

    .line 1
    new-instance v0, Lcom/anagh/openliquid/internal/B0;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/anagh/openliquid/internal/B0;-><init>(Lcom/anagh/openliquid/internal/Folder;I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/FolderPagedView;->getLastItem()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iget-object v3, p0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 17
    .line 18
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-object v4, v1

    .line 28
    check-cast v4, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 29
    .line 30
    invoke-static {v4}, Lcom/anagh/openliquid/internal/FolderIcon;->n0(Lcom/anagh/openliquid/internal/BubbleTextView;)Landroid/graphics/drawable/Drawable;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-virtual {v4}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 38
    .line 39
    .line 40
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/FolderIcon;->j0()V

    .line 41
    .line 42
    .line 43
    const/16 v1, 0xc8

    .line 44
    .line 45
    invoke-virtual {v3, v4, v1, v2, v0}, Lcom/anagh/openliquid/internal/FolderIcon;->i0(Landroid/graphics/drawable/Drawable;IZLcom/anagh/openliquid/internal/B0;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/B0;->run()V

    .line 50
    .line 51
    .line 52
    :goto_0
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/Folder;->b0:Z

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

.method public final Z()Landroid/graphics/Bitmap;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurGlassWallpaper()Landroid/graphics/Bitmap;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-nez v2, :cond_1

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v0, v0, Ll3/f;->g:Landroid/graphics/Bitmap;

    .line 35
    .line 36
    return-object v0

    .line 37
    :cond_2
    return-object v1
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

.method public final a(Ljava/lang/String;)V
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

.method public final a0()V
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    if-lt v0, v1, :cond_2

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 14
    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    const/16 v1, 0x21

    .line 24
    .line 25
    if-lt v0, v1, :cond_0

    .line 26
    .line 27
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->H:Lcom/anagh/openliquid/internal/A0;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    :goto_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 36
    .line 37
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 42
    .line 43
    const/4 v3, 0x1

    .line 44
    invoke-virtual {v1, p0, v2, v3, v0}, Lcom/anagh/openliquid/internal/DragLayer;->setFolderBackdropCapture(Landroid/view/View;Landroid/view/View;ZLcom/anagh/openliquid/internal/j0;)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurBackground()Lcom/anagh/openliquid/internal/BlurScreenLayout;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    if-eqz v0, :cond_1

    .line 54
    .line 55
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 56
    .line 57
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurBackground()Lcom/anagh/openliquid/internal/BlurScreenLayout;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->H()V

    .line 62
    .line 63
    .line 64
    :cond_1
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 65
    .line 66
    if-eqz v0, :cond_2

    .line 67
    .line 68
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 69
    .line 70
    if-eqz v0, :cond_2

    .line 71
    .line 72
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 73
    .line 74
    .line 75
    :cond_2
    return-void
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

.method public final b(Lcom/anagh/openliquid/internal/p0;)V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/anagh/openliquid/internal/Folder;->K:I

    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->l:Lcom/anagh/openliquid/internal/a;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/a;->a()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p1, Lcom/anagh/openliquid/internal/p0;->f:Lcom/anagh/openliquid/internal/o0;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/o0;->getDragRegionWidth()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    div-int/lit8 v0, v0, 0x2

    .line 16
    .line 17
    iget p1, p1, Lcom/anagh/openliquid/internal/p0;->c:I

    .line 18
    .line 19
    sub-int/2addr v0, p1

    .line 20
    iput v0, p0, Lcom/anagh/openliquid/internal/Folder;->g0:I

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
.end method

.method public final b0()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    instance-of v2, v0, Lcom/anagh/openliquid/internal/CellLayout;

    .line 23
    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    check-cast v0, Lcom/anagh/openliquid/internal/CellLayout;

    .line 27
    .line 28
    iget-object v2, v0, Lcom/anagh/openliquid/internal/CellLayout;->B:[I

    .line 29
    .line 30
    const/4 v3, -0x1

    .line 31
    aput v3, v2, v1

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    aput v3, v2, v4

    .line 35
    .line 36
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 37
    .line 38
    .line 39
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 40
    .line 41
    const/high16 v2, 0x3f800000    # 1.0f

    .line 42
    .line 43
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 47
    .line 48
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 52
    .line 53
    const/4 v3, 0x0

    .line 54
    invoke-virtual {v0, v3}, Landroid/view/View;->setTranslationX(F)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 58
    .line 59
    invoke-virtual {v0, v3}, Landroid/view/View;->setTranslationY(F)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 63
    .line 64
    invoke-virtual {v0, v2}, Landroid/view/View;->setAlpha(F)V

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 68
    .line 69
    iget-object v0, v0, Lcom/anagh/openliquid/internal/FolderIcon;->W0:Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 70
    .line 71
    if-eqz v0, :cond_1

    .line 72
    .line 73
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/BubbleTextView;->getName()Landroid/widget/TextView;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    if-eqz v0, :cond_1

    .line 78
    .line 79
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 80
    .line 81
    iget-object v0, v0, Lcom/anagh/openliquid/internal/FolderIcon;->W0:Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 82
    .line 83
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/BubbleTextView;->getName()Landroid/widget/TextView;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v0, v2}, Landroid/view/View;->setAlpha(F)V

    .line 88
    .line 89
    .line 90
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 91
    .line 92
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_2

    .line 97
    .line 98
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/FolderIcon;->setVisibility(I)V

    .line 101
    .line 102
    .line 103
    :cond_2
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 104
    .line 105
    if-nez v0, :cond_4

    .line 106
    .line 107
    invoke-static {}, Lw3/M;->K()Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_3

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 115
    .line 116
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :cond_4
    :goto_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 121
    .line 122
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setMotionLodEnabled(Z)V

    .line 123
    .line 124
    .line 125
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 126
    .line 127
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 128
    .line 129
    .line 130
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 131
    .line 132
    invoke-virtual {v0, v3}, Lcom/anagh/openliquid/internal/FolderIcon;->q0(F)V

    .line 133
    .line 134
    .line 135
    :cond_5
    return-void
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

.method public final c0(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "accessibility"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/view/accessibility/AccessibilityManager;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    const/16 v1, 0x20

    .line 20
    .line 21
    invoke-static {v1}, Landroid/view/accessibility/AccessibilityEvent;->obtain(I)Landroid/view/accessibility/AccessibilityEvent;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {p0, v1}, Landroid/view/View;->onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-interface {v2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/view/accessibility/AccessibilityManager;->sendAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
    .line 39
.end method

.method public final d0(ILcom/anagh/openliquid/internal/p0;)V
    .locals 5

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/Folder;->h0:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    iget-boolean v2, v0, Lcom/anagh/openliquid/internal/FolderPagedView;->y0:Z

    .line 16
    .line 17
    xor-int/2addr v1, v2

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    const v1, -0x4270a3d7    # -0.07f

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    const v1, 0x3d8f5c29    # 0.07f

    .line 25
    .line 26
    .line 27
    :goto_1
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    int-to-float v2, v2

    .line 32
    mul-float v1, v1, v2

    .line 33
    .line 34
    float-to-int v1, v1

    .line 35
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/O2;->O(I)I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    add-int/2addr v2, v1

    .line 44
    invoke-virtual {v0}, Landroid/view/View;->getScrollX()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    sub-int/2addr v2, v1

    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    iget-object v1, v0, Lcom/anagh/openliquid/internal/O2;->x:Lcom/anagh/openliquid/internal/x2;

    .line 52
    .line 53
    new-instance v3, Landroid/view/animation/DecelerateInterpolator;

    .line 54
    .line 55
    invoke-direct {v3}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 56
    .line 57
    .line 58
    iput-object v3, v1, Lcom/anagh/openliquid/internal/x2;->p:Landroid/animation/TimeInterpolator;

    .line 59
    .line 60
    iget-object v1, v0, Lcom/anagh/openliquid/internal/O2;->x:Lcom/anagh/openliquid/internal/x2;

    .line 61
    .line 62
    invoke-virtual {v0}, Landroid/view/View;->getScrollX()I

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    const/16 v4, 0x1f4

    .line 67
    .line 68
    invoke-virtual {v1, v3, v2, v4}, Lcom/anagh/openliquid/internal/x2;->a(III)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 72
    .line 73
    .line 74
    :cond_2
    iput p1, p0, Lcom/anagh/openliquid/internal/Folder;->h0:I

    .line 75
    .line 76
    :cond_3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->m:Lcom/anagh/openliquid/internal/a;

    .line 77
    .line 78
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/a;->o:Z

    .line 79
    .line 80
    if-eqz v1, :cond_5

    .line 81
    .line 82
    iget v1, p0, Lcom/anagh/openliquid/internal/Folder;->i0:I

    .line 83
    .line 84
    if-eq v1, p1, :cond_4

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_4
    return-void

    .line 88
    :cond_5
    :goto_2
    iput p1, p0, Lcom/anagh/openliquid/internal/Folder;->i0:I

    .line 89
    .line 90
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/a;->a()V

    .line 91
    .line 92
    .line 93
    new-instance p1, Lcom/anagh/openliquid/internal/I0;

    .line 94
    .line 95
    const/4 v1, 0x1

    .line 96
    invoke-direct {p1, p0, p2, v1}, Lcom/anagh/openliquid/internal/I0;-><init>(Lcom/anagh/openliquid/internal/Folder;Lcom/anagh/openliquid/internal/p0;I)V

    .line 97
    .line 98
    .line 99
    iput-object p1, v0, Lcom/anagh/openliquid/internal/a;->n:Lcom/anagh/openliquid/internal/I2;

    .line 100
    .line 101
    const-wide/16 p1, 0x1f4

    .line 102
    .line 103
    invoke-virtual {v0, p1, p2}, Lcom/anagh/openliquid/internal/a;->b(J)V

    .line 104
    .line 105
    .line 106
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Folder;->k:Lcom/anagh/openliquid/internal/a;

    .line 107
    .line 108
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/a;->a()V

    .line 109
    .line 110
    .line 111
    iget p1, p0, Lcom/anagh/openliquid/internal/Folder;->L:I

    .line 112
    .line 113
    iput p1, p0, Lcom/anagh/openliquid/internal/Folder;->J:I

    .line 114
    .line 115
    return-void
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

.method public final dispatchPopulateAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Folder;->C:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->draw(Landroid/graphics/Canvas;)V

    .line 7
    .line 8
    .line 9
    return-void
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

.method public final e()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    return v0
.end method

.method public final e0()V
    .locals 12

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->getItemsInReadingOrder()Ljava/util/ArrayList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v2, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    if-ge v3, v4, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    check-cast v4, Landroid/view/View;

    .line 23
    .line 24
    invoke-virtual {v4}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Lcom/anagh/openliquid/internal/i1;

    .line 29
    .line 30
    iput v3, v4, Lcom/anagh/openliquid/internal/i1;->u:I

    .line 31
    .line 32
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    add-int/lit8 v3, v3, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->s:Lcom/anagh/openliquid/internal/P0;

    .line 39
    .line 40
    iget-wide v3, v0, Lcom/anagh/openliquid/internal/i1;->k:J

    .line 41
    .line 42
    sget-object v0, Lcom/anagh/openliquid/internal/LauncherModel;->A:Landroid/os/HandlerThread;

    .line 43
    .line 44
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 45
    .line 46
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-wide v4, v3

    .line 53
    new-instance v3, Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    const/4 v7, 0x0

    .line 63
    :goto_1
    if-ge v7, v6, :cond_1

    .line 64
    .line 65
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    check-cast v8, Lcom/anagh/openliquid/internal/i1;

    .line 70
    .line 71
    iput-wide v4, v8, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 72
    .line 73
    int-to-long v9, v1

    .line 74
    iput-wide v9, v8, Lcom/anagh/openliquid/internal/i1;->n:J

    .line 75
    .line 76
    new-instance v9, Landroid/content/ContentValues;

    .line 77
    .line 78
    invoke-direct {v9}, Landroid/content/ContentValues;-><init>()V

    .line 79
    .line 80
    .line 81
    iget-wide v10, v8, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 82
    .line 83
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 84
    .line 85
    .line 86
    move-result-object v10

    .line 87
    const-string v11, "container"

    .line 88
    .line 89
    invoke-virtual {v9, v11, v10}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 90
    .line 91
    .line 92
    iget v10, v8, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 93
    .line 94
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 95
    .line 96
    .line 97
    move-result-object v10

    .line 98
    const-string v11, "cellX"

    .line 99
    .line 100
    invoke-virtual {v9, v11, v10}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 101
    .line 102
    .line 103
    iget v10, v8, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 104
    .line 105
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 106
    .line 107
    .line 108
    move-result-object v10

    .line 109
    const-string v11, "cellY"

    .line 110
    .line 111
    invoke-virtual {v9, v11, v10}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 112
    .line 113
    .line 114
    iget v10, v8, Lcom/anagh/openliquid/internal/i1;->u:I

    .line 115
    .line 116
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    .line 118
    .line 119
    move-result-object v10

    .line 120
    const-string v11, "rank"

    .line 121
    .line 122
    invoke-virtual {v9, v11, v10}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 123
    .line 124
    .line 125
    iget-wide v10, v8, Lcom/anagh/openliquid/internal/i1;->n:J

    .line 126
    .line 127
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 128
    .line 129
    .line 130
    move-result-object v8

    .line 131
    const-string v10, "screen"

    .line 132
    .line 133
    invoke-virtual {v9, v10, v8}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    add-int/lit8 v7, v7, 0x1

    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_1
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 152
    .line 153
    .line 154
    move-result-object v5

    .line 155
    new-instance v0, Ljava/lang/Throwable;

    .line 156
    .line 157
    invoke-direct {v0}, Ljava/lang/Throwable;-><init>()V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v0}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 161
    .line 162
    .line 163
    move-result-object v4

    .line 164
    new-instance v1, LF1/c;

    .line 165
    .line 166
    const/16 v6, 0xd

    .line 167
    .line 168
    invoke-direct/range {v1 .. v6}, LF1/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 169
    .line 170
    .line 171
    invoke-static {v1}, Lcom/anagh/openliquid/internal/LauncherModel;->A(Ljava/lang/Runnable;)V

    .line 172
    .line 173
    .line 174
    return-void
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

.method public final f(Landroid/graphics/Rect;)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Landroid/view/View;->getHitRect(Landroid/graphics/Rect;)V

    .line 2
    .line 3
    .line 4
    iget v0, p1, Landroid/graphics/Rect;->left:I

    .line 5
    .line 6
    iget v1, p0, Lcom/anagh/openliquid/internal/Folder;->g0:I

    .line 7
    .line 8
    sub-int/2addr v0, v1

    .line 9
    iput v0, p1, Landroid/graphics/Rect;->left:I

    .line 10
    .line 11
    iget v0, p1, Landroid/graphics/Rect;->right:I

    .line 12
    .line 13
    add-int/2addr v0, v1

    .line 14
    iput v0, p1, Landroid/graphics/Rect;->right:I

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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final f0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/FolderPagedView;->getFirstItem()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/FolderPagedView;->getLastItem()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 18
    .line 19
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    invoke-virtual {v2, v3}, Landroid/view/View;->setNextFocusDownId(I)V

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 27
    .line 28
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    invoke-virtual {v2, v3}, Landroid/view/View;->setNextFocusRightId(I)V

    .line 33
    .line 34
    .line 35
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 36
    .line 37
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    invoke-virtual {v2, v3}, Landroid/view/View;->setNextFocusLeftId(I)V

    .line 42
    .line 43
    .line 44
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 45
    .line 46
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    invoke-virtual {v2, v3}, Landroid/view/View;->setNextFocusUpId(I)V

    .line 51
    .line 52
    .line 53
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 54
    .line 55
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    invoke-virtual {v2, v3}, Landroid/view/View;->setNextFocusForwardId(I)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    invoke-virtual {p0, v2}, Landroid/view/View;->setNextFocusDownId(I)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    invoke-virtual {p0, v2}, Landroid/view/View;->setNextFocusRightId(I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    invoke-virtual {p0, v2}, Landroid/view/View;->setNextFocusLeftId(I)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    invoke-virtual {p0, v0}, Landroid/view/View;->setNextFocusUpId(I)V

    .line 88
    .line 89
    .line 90
    new-instance v0, Lcom/anagh/openliquid/internal/F0;

    .line 91
    .line 92
    invoke-direct {v0, p0, v1}, Lcom/anagh/openliquid/internal/F0;-><init>(Lcom/anagh/openliquid/internal/Folder;Landroid/view/View;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, v0}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 96
    .line 97
    .line 98
    :cond_0
    return-void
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

.method public getContent()Landroid/view/ViewGroup;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 2
    .line 3
    return-object v0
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
.end method

.method public getEditTextRegion()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 2
    .line 3
    return-object v0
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
.end method

.method public getInfo()Lcom/anagh/openliquid/internal/P0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->s:Lcom/anagh/openliquid/internal/P0;

    .line 2
    .line 3
    return-object v0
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
.end method

.method public getIntrinsicIconScaleFactor()F
    .locals 1

    const/high16 v0, 0x3f800000    # 1.0f

    return v0
.end method

.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/FolderPagedView;->getItemCount()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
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

.method public getItemsInReadingOrder()Ljava/util/ArrayList;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Folder;->O:Z

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->o:Ljava/util/ArrayList;

    .line 4
    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    :goto_0
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    if-ge v3, v4, :cond_3

    .line 19
    .line 20
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    check-cast v4, Lcom/anagh/openliquid/internal/CellLayout;

    .line 25
    .line 26
    const/4 v5, 0x0

    .line 27
    :goto_1
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/CellLayout;->getCountY()I

    .line 28
    .line 29
    .line 30
    move-result v6

    .line 31
    if-ge v5, v6, :cond_2

    .line 32
    .line 33
    const/4 v6, 0x0

    .line 34
    :goto_2
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/CellLayout;->getCountX()I

    .line 35
    .line 36
    .line 37
    move-result v7

    .line 38
    if-ge v6, v7, :cond_1

    .line 39
    .line 40
    iget-object v7, v4, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 41
    .line 42
    invoke-virtual {v7, v6, v5}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v7

    .line 46
    if-eqz v7, :cond_0

    .line 47
    .line 48
    invoke-virtual {v7}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v8

    .line 52
    check-cast v8, Lcom/anagh/openliquid/internal/i1;

    .line 53
    .line 54
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    :cond_0
    add-int/lit8 v6, v6, 0x1

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_3
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/Folder;->O:Z

    .line 67
    .line 68
    :cond_4
    return-object v1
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

.method public final h()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->k:Lcom/anagh/openliquid/internal/a;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/a;->o:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/a;->a()V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->j0:Lcom/anagh/openliquid/internal/C0;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/C0;->j(Lcom/anagh/openliquid/internal/a;)V

    .line 13
    .line 14
    .line 15
    :cond_0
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

.method public final j()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Folder;->e0:Z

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

.method public final onAttachedToWindow()V
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-super {v0}, Landroid/widget/LinearLayout;->onAttachedToWindow()V

    .line 7
    .line 8
    .line 9
    iget-object v4, v0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    if-eqz v4, :cond_0

    .line 13
    .line 14
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v4, v5

    .line 20
    :goto_0
    if-eqz v4, :cond_1

    .line 21
    .line 22
    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    .line 23
    .line 24
    .line 25
    move-result v6

    .line 26
    move v12, v6

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    const/4 v12, 0x0

    .line 29
    :goto_1
    if-eqz v4, :cond_2

    .line 30
    .line 31
    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    move v13, v6

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/4 v13, 0x0

    .line 38
    :goto_2
    iget-object v6, v0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 39
    .line 40
    if-eqz v6, :cond_3

    .line 41
    .line 42
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    if-eqz v6, :cond_3

    .line 47
    .line 48
    iget-object v6, v0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 49
    .line 50
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    iget-object v6, v6, Ll3/f;->g:Landroid/graphics/Bitmap;

    .line 55
    .line 56
    :goto_3
    move-object v8, v6

    .line 57
    goto :goto_4

    .line 58
    :cond_3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Folder;->Z()Landroid/graphics/Bitmap;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    goto :goto_3

    .line 63
    :goto_4
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Folder;->Z()Landroid/graphics/Bitmap;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    iget-object v7, v0, Lcom/anagh/openliquid/internal/Folder;->z:Landroid/graphics/Bitmap;

    .line 68
    .line 69
    if-eqz v7, :cond_4

    .line 70
    .line 71
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    if-nez v7, :cond_4

    .line 76
    .line 77
    iget-object v7, v0, Lcom/anagh/openliquid/internal/Folder;->z:Landroid/graphics/Bitmap;

    .line 78
    .line 79
    move-object v15, v7

    .line 80
    goto :goto_5

    .line 81
    :cond_4
    move-object v15, v5

    .line 82
    :goto_5
    iget v7, v0, Lcom/anagh/openliquid/internal/Folder;->A:I

    .line 83
    .line 84
    if-lez v7, :cond_5

    .line 85
    .line 86
    move/from16 v19, v7

    .line 87
    .line 88
    goto :goto_6

    .line 89
    :cond_5
    move/from16 v19, v12

    .line 90
    .line 91
    :goto_6
    iget v7, v0, Lcom/anagh/openliquid/internal/Folder;->B:I

    .line 92
    .line 93
    if-lez v7, :cond_6

    .line 94
    .line 95
    move/from16 v20, v7

    .line 96
    .line 97
    goto :goto_7

    .line 98
    :cond_6
    move/from16 v20, v13

    .line 99
    .line 100
    :goto_7
    iput-object v5, v0, Lcom/anagh/openliquid/internal/Folder;->z:Landroid/graphics/Bitmap;

    .line 101
    .line 102
    iput v3, v0, Lcom/anagh/openliquid/internal/Folder;->A:I

    .line 103
    .line 104
    iput v3, v0, Lcom/anagh/openliquid/internal/Folder;->B:I

    .line 105
    .line 106
    invoke-static {}, Lw3/P;->f()Z

    .line 107
    .line 108
    .line 109
    move-result v7

    .line 110
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 111
    .line 112
    const/16 v10, 0x21

    .line 113
    .line 114
    if-ge v9, v10, :cond_7

    .line 115
    .line 116
    if-eqz v7, :cond_7

    .line 117
    .line 118
    invoke-static {}, Lw3/M;->K()Z

    .line 119
    .line 120
    .line 121
    move-result v11

    .line 122
    if-eqz v11, :cond_7

    .line 123
    .line 124
    sget-object v11, Lcom/anagh/openliquid/internal/BubbleTextView;->x1:Landroid/util/SparseArray;

    .line 125
    .line 126
    invoke-static {}, Lw3/b;->q()Z

    .line 127
    .line 128
    .line 129
    move-result v11

    .line 130
    if-eqz v11, :cond_7

    .line 131
    .line 132
    const/16 v21, 0x1

    .line 133
    .line 134
    goto :goto_8

    .line 135
    :cond_7
    const/16 v21, 0x0

    .line 136
    .line 137
    :goto_8
    invoke-static {}, Lw3/M;->K()Z

    .line 138
    .line 139
    .line 140
    move-result v11

    .line 141
    if-eqz v11, :cond_f

    .line 142
    .line 143
    iget-object v11, v0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 144
    .line 145
    if-eqz v11, :cond_f

    .line 146
    .line 147
    if-eqz v21, :cond_e

    .line 148
    .line 149
    iget-object v11, v0, Lcom/anagh/openliquid/internal/Folder;->x:Lm3/e;

    .line 150
    .line 151
    if-nez v11, :cond_8

    .line 152
    .line 153
    new-instance v11, Lm3/e;

    .line 154
    .line 155
    invoke-direct {v11, v2}, Lm3/e;-><init>(Z)V

    .line 156
    .line 157
    .line 158
    iput-object v11, v0, Lcom/anagh/openliquid/internal/Folder;->x:Lm3/e;

    .line 159
    .line 160
    :cond_8
    if-eqz v15, :cond_9

    .line 161
    .line 162
    move-object/from16 v23, v15

    .line 163
    .line 164
    goto :goto_9

    .line 165
    :cond_9
    if-eqz v8, :cond_a

    .line 166
    .line 167
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 168
    .line 169
    .line 170
    move-result v11

    .line 171
    if-nez v11, :cond_a

    .line 172
    .line 173
    move-object/from16 v23, v8

    .line 174
    .line 175
    goto :goto_9

    .line 176
    :cond_a
    move-object/from16 v23, v6

    .line 177
    .line 178
    :goto_9
    if-eqz v15, :cond_b

    .line 179
    .line 180
    move/from16 v26, v19

    .line 181
    .line 182
    goto :goto_a

    .line 183
    :cond_b
    move/from16 v26, v12

    .line 184
    .line 185
    :goto_a
    if-eqz v15, :cond_c

    .line 186
    .line 187
    move/from16 v27, v20

    .line 188
    .line 189
    goto :goto_b

    .line 190
    :cond_c
    move/from16 v27, v13

    .line 191
    .line 192
    :goto_b
    if-eqz v23, :cond_d

    .line 193
    .line 194
    invoke-virtual/range {v23 .. v23}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 195
    .line 196
    .line 197
    move-result v11

    .line 198
    if-nez v11, :cond_d

    .line 199
    .line 200
    iget-object v11, v0, Lcom/anagh/openliquid/internal/Folder;->x:Lm3/e;

    .line 201
    .line 202
    const/16 v24, 0x0

    .line 203
    .line 204
    const/16 v25, 0x0

    .line 205
    .line 206
    move-object/from16 v22, v11

    .line 207
    .line 208
    invoke-virtual/range {v22 .. v27}, Lm3/e;->f(Landroid/graphics/Bitmap;IIII)V

    .line 209
    .line 210
    .line 211
    :cond_d
    iget-object v11, v0, Lcom/anagh/openliquid/internal/Folder;->x:Lm3/e;

    .line 212
    .line 213
    invoke-virtual {v0, v11}, Lcom/anagh/openliquid/internal/Folder;->H(Lm3/e;)V

    .line 214
    .line 215
    .line 216
    goto :goto_c

    .line 217
    :cond_e
    invoke-virtual {v11}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 218
    .line 219
    .line 220
    move-result-object v11

    .line 221
    if-eqz v11, :cond_f

    .line 222
    .line 223
    iget-object v11, v0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 224
    .line 225
    invoke-virtual {v11}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 226
    .line 227
    .line 228
    move-result-object v11

    .line 229
    invoke-virtual {v0, v11}, Lcom/anagh/openliquid/internal/Folder;->H(Lm3/e;)V

    .line 230
    .line 231
    .line 232
    :cond_f
    :goto_c
    const/16 v11, 0x1f

    .line 233
    .line 234
    if-lt v9, v11, :cond_11

    .line 235
    .line 236
    if-eqz v4, :cond_11

    .line 237
    .line 238
    if-lt v9, v10, :cond_10

    .line 239
    .line 240
    if-eqz v7, :cond_10

    .line 241
    .line 242
    iget-object v11, v0, Lcom/anagh/openliquid/internal/Folder;->H:Lcom/anagh/openliquid/internal/A0;

    .line 243
    .line 244
    goto :goto_d

    .line 245
    :cond_10
    move-object v11, v5

    .line 246
    :goto_d
    iget-object v14, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 247
    .line 248
    invoke-virtual {v4, v0, v14, v2, v11}, Lcom/anagh/openliquid/internal/DragLayer;->setFolderBackdropCapture(Landroid/view/View;Landroid/view/View;ZLcom/anagh/openliquid/internal/j0;)V

    .line 249
    .line 250
    .line 251
    :cond_11
    sget-boolean v11, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 252
    .line 253
    if-eqz v11, :cond_20

    .line 254
    .line 255
    iget-object v11, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 256
    .line 257
    if-eqz v11, :cond_20

    .line 258
    .line 259
    invoke-virtual {v11, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setGlassEnabled(Z)V

    .line 260
    .line 261
    .line 262
    iget-object v11, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 263
    .line 264
    invoke-virtual {v11, v5}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 265
    .line 266
    .line 267
    iget-object v11, v0, Lcom/anagh/openliquid/internal/Folder;->E:Lcom/anagh/openliquid/internal/H0;

    .line 268
    .line 269
    if-eqz v4, :cond_12

    .line 270
    .line 271
    iget-object v11, v11, Lcom/anagh/openliquid/internal/H0;->f:[I

    .line 272
    .line 273
    invoke-virtual {v4, v11}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 274
    .line 275
    .line 276
    goto :goto_e

    .line 277
    :cond_12
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 278
    .line 279
    .line 280
    :goto_e
    if-nez v7, :cond_16

    .line 281
    .line 282
    if-eqz v15, :cond_13

    .line 283
    .line 284
    invoke-virtual {v15}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 285
    .line 286
    .line 287
    move-result v1

    .line 288
    if-nez v1, :cond_13

    .line 289
    .line 290
    invoke-virtual {v15}, Landroid/graphics/Bitmap;->recycle()V

    .line 291
    .line 292
    .line 293
    :cond_13
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 294
    .line 295
    invoke-virtual {v1, v5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setLiveBackdropSource(Lm3/q;)V

    .line 296
    .line 297
    .line 298
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->y:Lm3/k;

    .line 299
    .line 300
    if-eqz v1, :cond_14

    .line 301
    .line 302
    invoke-virtual {v1}, Lm3/k;->a()V

    .line 303
    .line 304
    .line 305
    iput-object v5, v0, Lcom/anagh/openliquid/internal/Folder;->y:Lm3/k;

    .line 306
    .line 307
    :cond_14
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 308
    .line 309
    if-eqz v1, :cond_15

    .line 310
    .line 311
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 312
    .line 313
    .line 314
    move-result-object v1

    .line 315
    if-eqz v1, :cond_15

    .line 316
    .line 317
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 318
    .line 319
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 320
    .line 321
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 322
    .line 323
    .line 324
    move-result-object v2

    .line 325
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 326
    .line 327
    .line 328
    return-void

    .line 329
    :cond_15
    if-eqz v8, :cond_23

    .line 330
    .line 331
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 332
    .line 333
    .line 334
    move-result v1

    .line 335
    if-nez v1, :cond_23

    .line 336
    .line 337
    iget-object v7, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 338
    .line 339
    const/4 v11, 0x0

    .line 340
    const/4 v9, 0x0

    .line 341
    const/4 v10, 0x0

    .line 342
    invoke-virtual/range {v7 .. v13}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->R(Landroid/graphics/Bitmap;IIZII)V

    .line 343
    .line 344
    .line 345
    return-void

    .line 346
    :cond_16
    iget-object v7, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 347
    .line 348
    invoke-virtual {v7, v5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 349
    .line 350
    .line 351
    if-eqz v15, :cond_18

    .line 352
    .line 353
    iget-object v14, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 354
    .line 355
    const/16 v18, 0x1

    .line 356
    .line 357
    const/16 v16, 0x0

    .line 358
    .line 359
    const/16 v17, 0x0

    .line 360
    .line 361
    invoke-virtual/range {v14 .. v20}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->R(Landroid/graphics/Bitmap;IIZII)V

    .line 362
    .line 363
    .line 364
    :cond_17
    move v14, v9

    .line 365
    const/16 v3, 0x21

    .line 366
    .line 367
    const/16 v16, 0x0

    .line 368
    .line 369
    goto :goto_f

    .line 370
    :cond_18
    if-eqz v8, :cond_17

    .line 371
    .line 372
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 373
    .line 374
    .line 375
    move-result v7

    .line 376
    if-nez v7, :cond_17

    .line 377
    .line 378
    iget-object v7, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 379
    .line 380
    const/4 v11, 0x0

    .line 381
    move v14, v9

    .line 382
    const/4 v9, 0x0

    .line 383
    const/16 v16, 0x21

    .line 384
    .line 385
    const/4 v10, 0x0

    .line 386
    const/16 v3, 0x21

    .line 387
    .line 388
    const/16 v16, 0x0

    .line 389
    .line 390
    invoke-virtual/range {v7 .. v13}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->R(Landroid/graphics/Bitmap;IIZII)V

    .line 391
    .line 392
    .line 393
    :goto_f
    if-lt v14, v3, :cond_19

    .line 394
    .line 395
    if-eqz v4, :cond_19

    .line 396
    .line 397
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 398
    .line 399
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Folder;->G:Lcom/anagh/openliquid/internal/C0;

    .line 400
    .line 401
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setLiveBackdropSource(Lm3/q;)V

    .line 402
    .line 403
    .line 404
    return-void

    .line 405
    :cond_19
    if-eqz v4, :cond_23

    .line 406
    .line 407
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Folder;->y:Lm3/k;

    .line 408
    .line 409
    if-eqz v3, :cond_1a

    .line 410
    .line 411
    invoke-virtual {v3}, Lm3/k;->a()V

    .line 412
    .line 413
    .line 414
    iput-object v5, v0, Lcom/anagh/openliquid/internal/Folder;->y:Lm3/k;

    .line 415
    .line 416
    :cond_1a
    iget-boolean v3, v0, Lcom/anagh/openliquid/internal/Folder;->D:Z

    .line 417
    .line 418
    if-nez v3, :cond_23

    .line 419
    .line 420
    if-nez v15, :cond_23

    .line 421
    .line 422
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 423
    .line 424
    if-eqz v3, :cond_1b

    .line 425
    .line 426
    const v5, 0x7f0a00ae

    .line 427
    .line 428
    .line 429
    invoke-virtual {v3, v5}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 430
    .line 431
    .line 432
    move-result-object v5

    .line 433
    :cond_1b
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 434
    .line 435
    if-eqz v3, :cond_1c

    .line 436
    .line 437
    if-eqz v5, :cond_1c

    .line 438
    .line 439
    const/4 v7, 0x3

    .line 440
    new-array v7, v7, [Landroid/view/View;

    .line 441
    .line 442
    aput-object v0, v7, v16

    .line 443
    .line 444
    aput-object v3, v7, v2

    .line 445
    .line 446
    aput-object v5, v7, v1

    .line 447
    .line 448
    goto :goto_10

    .line 449
    :cond_1c
    if-eqz v3, :cond_1d

    .line 450
    .line 451
    new-array v7, v1, [Landroid/view/View;

    .line 452
    .line 453
    aput-object v0, v7, v16

    .line 454
    .line 455
    aput-object v3, v7, v2

    .line 456
    .line 457
    goto :goto_10

    .line 458
    :cond_1d
    if-eqz v5, :cond_1e

    .line 459
    .line 460
    new-array v7, v1, [Landroid/view/View;

    .line 461
    .line 462
    aput-object v0, v7, v16

    .line 463
    .line 464
    aput-object v5, v7, v2

    .line 465
    .line 466
    goto :goto_10

    .line 467
    :cond_1e
    new-array v7, v2, [Landroid/view/View;

    .line 468
    .line 469
    aput-object v0, v7, v16

    .line 470
    .line 471
    :goto_10
    new-instance v1, Lm3/k;

    .line 472
    .line 473
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 474
    .line 475
    invoke-direct {v1, v3, v4, v6, v7}, Lm3/k;-><init>(Lcom/anagh/openliquid/internal/core/LiquidGlassView;Lcom/anagh/openliquid/internal/DragLayer;Landroid/graphics/Bitmap;[Landroid/view/View;)V

    .line 476
    .line 477
    .line 478
    iput-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->y:Lm3/k;

    .line 479
    .line 480
    iput-boolean v2, v1, Lm3/k;->D:Z

    .line 481
    .line 482
    const/16 v2, 0x19

    .line 483
    .line 484
    const/4 v3, 0x5

    .line 485
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 486
    .line 487
    .line 488
    move-result v2

    .line 489
    const/4 v3, 0x0

    .line 490
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 491
    .line 492
    .line 493
    move-result v2

    .line 494
    iput v2, v1, Lm3/k;->E:I

    .line 495
    .line 496
    if-eqz v21, :cond_1f

    .line 497
    .line 498
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->y:Lm3/k;

    .line 499
    .line 500
    new-instance v2, Lcom/anagh/openliquid/internal/A0;

    .line 501
    .line 502
    invoke-direct {v2, v0}, Lcom/anagh/openliquid/internal/A0;-><init>(Ljava/lang/Object;)V

    .line 503
    .line 504
    .line 505
    iput-object v2, v1, Lm3/k;->H:Lcom/anagh/openliquid/internal/A0;

    .line 506
    .line 507
    :cond_1f
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->y:Lm3/k;

    .line 508
    .line 509
    invoke-virtual {v1}, Lm3/k;->c()V

    .line 510
    .line 511
    .line 512
    return-void

    .line 513
    :cond_20
    if-eqz v15, :cond_21

    .line 514
    .line 515
    invoke-virtual {v15}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 516
    .line 517
    .line 518
    move-result v1

    .line 519
    if-nez v1, :cond_21

    .line 520
    .line 521
    invoke-virtual {v15}, Landroid/graphics/Bitmap;->recycle()V

    .line 522
    .line 523
    .line 524
    :cond_21
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Folder;->X()V

    .line 525
    .line 526
    .line 527
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 528
    .line 529
    if-eqz v1, :cond_23

    .line 530
    .line 531
    invoke-virtual {v1, v5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setLiveBackdropSource(Lm3/q;)V

    .line 532
    .line 533
    .line 534
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 535
    .line 536
    const/4 v3, 0x0

    .line 537
    invoke-virtual {v1, v3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setGlassEnabled(Z)V

    .line 538
    .line 539
    .line 540
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 541
    .line 542
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 543
    .line 544
    if-eqz v2, :cond_22

    .line 545
    .line 546
    iget-boolean v2, v2, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 547
    .line 548
    if-eqz v2, :cond_22

    .line 549
    .line 550
    const v2, 0x7f0800ab

    .line 551
    .line 552
    .line 553
    goto :goto_11

    .line 554
    :cond_22
    const v2, 0x7f0800aa

    .line 555
    .line 556
    .line 557
    :goto_11
    invoke-virtual {v1, v2}, Landroid/view/View;->setBackgroundResource(I)V

    .line 558
    .line 559
    .line 560
    :cond_23
    return-void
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

.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Lcom/anagh/openliquid/internal/W2;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/Launcher;->onClick(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    :cond_0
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final onDetachedFromWindow()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->E:Lcom/anagh/openliquid/internal/H0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/H0;->k()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/H0;->d()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/H0;->e()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/H0;->i()V

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/H0;->q(Z)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/H0;->p(Z)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/H0;->n()V

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/H0;->m(Z)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/H0;->j(Z)V

    .line 30
    .line 31
    .line 32
    iput-boolean v1, v0, Lcom/anagh/openliquid/internal/H0;->Y:Z

    .line 33
    .line 34
    const/high16 v1, -0x40800000    # -1.0f

    .line 35
    .line 36
    iput v1, v0, Lcom/anagh/openliquid/internal/H0;->X:F

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->N()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->b0()V

    .line 42
    .line 43
    .line 44
    invoke-super {p0}, Landroid/widget/LinearLayout;->onDetachedFromWindow()V

    .line 45
    .line 46
    .line 47
    return-void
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

.method public final onEditorAction(Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    const/4 p1, 0x6

    .line 2
    if-ne p2, p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->O()V

    .line 5
    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    return p1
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
.end method

.method public final onFinishInflate()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroid/widget/LinearLayout;->onFinishInflate()V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0a01ee

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setSnowflakesEnabled(Z)V

    .line 19
    .line 20
    .line 21
    :cond_0
    const v0, 0x7f0a01ed

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 29
    .line 30
    iput-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 31
    .line 32
    const v0, 0x7f0a01f1

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->w:Landroid/view/View;

    .line 40
    .line 41
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 42
    .line 43
    invoke-virtual {v0, p0}, Lcom/anagh/openliquid/internal/FolderPagedView;->setFolder(Lcom/anagh/openliquid/internal/Folder;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 53
    .line 54
    iget v2, v0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 55
    .line 56
    iget v0, v0, Lcom/anagh/openliquid/internal/b0;->P:I

    .line 57
    .line 58
    mul-int/lit8 v3, v2, 0x2

    .line 59
    .line 60
    invoke-virtual {v1, v2, v0, v2, v3}, Landroid/view/View;->setPadding(IIII)V

    .line 61
    .line 62
    .line 63
    const v0, 0x7f0a01f0

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 71
    .line 72
    iput-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 73
    .line 74
    new-instance v1, Lcom/anagh/openliquid/internal/C0;

    .line 75
    .line 76
    const/4 v2, 0x1

    .line 77
    invoke-direct {v1, p0, v2}, Lcom/anagh/openliquid/internal/C0;-><init>(Lcom/anagh/openliquid/internal/Folder;I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/ExtendedEditText;->setOnBackKeyListener(Lcom/anagh/openliquid/internal/r0;)V

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 84
    .line 85
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 86
    .line 87
    .line 88
    sget-boolean v0, Lcom/anagh/openliquid/internal/f3;->h:Z

    .line 89
    .line 90
    if-nez v0, :cond_1

    .line 91
    .line 92
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 93
    .line 94
    new-instance v1, Lcom/anagh/openliquid/internal/D0;

    .line 95
    .line 96
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/AppCompatEditText;->setCustomSelectionActionModeCallback(Landroid/view/ActionMode$Callback;)V

    .line 100
    .line 101
    .line 102
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 103
    .line 104
    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 105
    .line 106
    .line 107
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 108
    .line 109
    const/4 v1, 0x1

    .line 110
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setSelectAllOnFocus(Z)V

    .line 111
    .line 112
    .line 113
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 114
    .line 115
    invoke-virtual {v0}, Landroid/widget/TextView;->getInputType()I

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    const v2, 0x82000

    .line 120
    .line 121
    .line 122
    or-int/2addr v1, v2

    .line 123
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setInputType(I)V

    .line 124
    .line 125
    .line 126
    return-void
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

.method public final onFocusChange(Landroid/view/View;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 2
    .line 3
    if-ne p1, v0, :cond_1

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    const-string p1, ""

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/Folder;->a0:Z

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->O()V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void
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

.method public final onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Landroid/widget/LinearLayout;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    iget-object p2, p1, Lcom/anagh/openliquid/internal/Folder;->E:Lcom/anagh/openliquid/internal/H0;

    .line 6
    .line 7
    iget-object p3, p2, Lcom/anagh/openliquid/internal/H0;->I:Lcom/anagh/openliquid/internal/G0;

    .line 8
    .line 9
    if-nez p3, :cond_2

    .line 10
    .line 11
    iget-object p3, p2, Lcom/anagh/openliquid/internal/H0;->J:Lcom/anagh/openliquid/internal/x1;

    .line 12
    .line 13
    if-eqz p3, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p3, p2, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 17
    .line 18
    iget p4, p3, Lcom/anagh/openliquid/internal/Folder;->M:I

    .line 19
    .line 20
    const/4 p5, 0x1

    .line 21
    if-ne p4, p5, :cond_2

    .line 22
    .line 23
    iget-object p4, p3, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 24
    .line 25
    if-eqz p4, :cond_2

    .line 26
    .line 27
    invoke-virtual {p4}, Landroid/view/View;->getWidth()I

    .line 28
    .line 29
    .line 30
    move-result p4

    .line 31
    if-lez p4, :cond_2

    .line 32
    .line 33
    iget-object p4, p3, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 34
    .line 35
    invoke-virtual {p4}, Landroid/view/View;->getHeight()I

    .line 36
    .line 37
    .line 38
    move-result p4

    .line 39
    if-lez p4, :cond_2

    .line 40
    .line 41
    invoke-virtual {p3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 42
    .line 43
    .line 44
    move-result-object p3

    .line 45
    instance-of p4, p3, Lcom/anagh/openliquid/internal/DragLayer;

    .line 46
    .line 47
    if-eqz p4, :cond_2

    .line 48
    .line 49
    check-cast p3, Lcom/anagh/openliquid/internal/DragLayer;

    .line 50
    .line 51
    if-eqz p3, :cond_1

    .line 52
    .line 53
    iget-object p4, p2, Lcom/anagh/openliquid/internal/H0;->f:[I

    .line 54
    .line 55
    invoke-virtual {p3, p4}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 56
    .line 57
    .line 58
    :cond_1
    invoke-virtual {p2, p3}, Lcom/anagh/openliquid/internal/H0;->g(Lcom/anagh/openliquid/internal/DragLayer;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/H0;->h()V

    .line 62
    .line 63
    .line 64
    iget p3, p2, Lcom/anagh/openliquid/internal/H0;->V:F

    .line 65
    .line 66
    invoke-virtual {p2, p3}, Lcom/anagh/openliquid/internal/H0;->a(F)V

    .line 67
    .line 68
    .line 69
    :cond_2
    :goto_0
    return-void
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
.end method

.method public final onLongClick(Landroid/view/View;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->isShaking()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/Launcher;->showingFloatingMenu:Z

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    instance-of v1, p1, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->vibrate()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/Launcher;->openFloatingMenu(Landroid/view/View;)V

    .line 22
    .line 23
    .line 24
    return v2

    .line 25
    :cond_0
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->closeFloatingMenu()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->isShaking()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->onShakingAllApps()V

    .line 35
    .line 36
    .line 37
    return v2

    .line 38
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->clearAnimation()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->isDraggingEnabled()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    invoke-virtual {p0, p1, v0}, Lcom/anagh/openliquid/internal/Folder;->G(Landroid/view/View;Z)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    return v0

    .line 56
    :cond_3
    :goto_0
    return v2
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

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method

.method public final q(Z)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 3
    .line 4
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    const/4 v2, 0x1

    .line 9
    if-ge v0, v1, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/anagh/openliquid/internal/CellLayout;

    .line 18
    .line 19
    invoke-virtual {v1, v2, p1}, Lcom/anagh/openliquid/internal/CellLayout;->n(IZ)V

    .line 20
    .line 21
    .line 22
    add-int/lit8 v0, v0, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    xor-int/2addr p1, v2

    .line 32
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/Workspace;->setAddNewPageOnDrag(Z)V

    .line 33
    .line 34
    .line 35
    return-void
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final r()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public final s(Lcom/anagh/openliquid/internal/p0;)V
    .locals 14

    .line 1
    iget-object v0, p1, Lcom/anagh/openliquid/internal/p0;->h:Lcom/anagh/openliquid/internal/m0;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const/4 v3, 0x0

    .line 10
    if-eq v0, v2, :cond_0

    .line 11
    .line 12
    iget-object v0, p1, Lcom/anagh/openliquid/internal/p0;->h:Lcom/anagh/openliquid/internal/m0;

    .line 13
    .line 14
    instance-of v0, v0, Lcom/anagh/openliquid/internal/Folder;

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    new-instance v0, Lcom/anagh/openliquid/internal/B0;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-direct {v0, p0, v2}, Lcom/anagh/openliquid/internal/B0;-><init>(Lcom/anagh/openliquid/internal/Folder;I)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object v0, v3

    .line 26
    :goto_0
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 27
    .line 28
    iget v4, p0, Lcom/anagh/openliquid/internal/Folder;->L:I

    .line 29
    .line 30
    iget v5, v2, Lcom/anagh/openliquid/internal/FolderPagedView;->E0:I

    .line 31
    .line 32
    div-int/2addr v4, v5

    .line 33
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-ne v4, v2, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    invoke-virtual {p0, p1, v3}, Lcom/anagh/openliquid/internal/Folder;->R(Lcom/anagh/openliquid/internal/p0;[F)I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    iput v2, p0, Lcom/anagh/openliquid/internal/Folder;->J:I

    .line 45
    .line 46
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->j0:Lcom/anagh/openliquid/internal/C0;

    .line 47
    .line 48
    iget-object v4, p0, Lcom/anagh/openliquid/internal/Folder;->k:Lcom/anagh/openliquid/internal/a;

    .line 49
    .line 50
    invoke-virtual {v2, v4}, Lcom/anagh/openliquid/internal/C0;->j(Lcom/anagh/openliquid/internal/a;)V

    .line 51
    .line 52
    .line 53
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->m:Lcom/anagh/openliquid/internal/a;

    .line 54
    .line 55
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/a;->a()V

    .line 56
    .line 57
    .line 58
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->n:Lcom/anagh/openliquid/internal/a;

    .line 59
    .line 60
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/a;->a()V

    .line 61
    .line 62
    .line 63
    :goto_1
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 64
    .line 65
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/FolderPagedView;->z0()V

    .line 66
    .line 67
    .line 68
    iget-object v5, p0, Lcom/anagh/openliquid/internal/Folder;->P:Lcom/anagh/openliquid/internal/W2;

    .line 69
    .line 70
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/Folder;->R:Z

    .line 71
    .line 72
    const/4 v12, 0x0

    .line 73
    if-eqz v2, :cond_3

    .line 74
    .line 75
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 76
    .line 77
    iget v4, p0, Lcom/anagh/openliquid/internal/Folder;->L:I

    .line 78
    .line 79
    invoke-virtual {v2, v5}, Lcom/anagh/openliquid/internal/FolderPagedView;->A0(Lcom/anagh/openliquid/internal/W2;)Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 80
    .line 81
    .line 82
    move-result-object v13

    .line 83
    invoke-virtual {v2, v13, v5, v4}, Lcom/anagh/openliquid/internal/FolderPagedView;->w0(Landroid/view/View;Lcom/anagh/openliquid/internal/W2;I)V

    .line 84
    .line 85
    .line 86
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->s:Lcom/anagh/openliquid/internal/P0;

    .line 87
    .line 88
    iget-wide v6, v2, Lcom/anagh/openliquid/internal/i1;->k:J

    .line 89
    .line 90
    iget v10, v5, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 91
    .line 92
    iget v11, v5, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 93
    .line 94
    iget-object v4, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 95
    .line 96
    const-wide/16 v8, 0x0

    .line 97
    .line 98
    invoke-static/range {v4 .. v11}, Lcom/anagh/openliquid/internal/LauncherModel;->d(Landroid/content/Context;Lcom/anagh/openliquid/internal/i1;JJII)V

    .line 99
    .line 100
    .line 101
    iget-object v2, p1, Lcom/anagh/openliquid/internal/p0;->h:Lcom/anagh/openliquid/internal/m0;

    .line 102
    .line 103
    if-eq v2, p0, :cond_2

    .line 104
    .line 105
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->e0()V

    .line 106
    .line 107
    .line 108
    :cond_2
    iput-boolean v12, p0, Lcom/anagh/openliquid/internal/Folder;->R:Z

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_3
    iget-object v13, p0, Lcom/anagh/openliquid/internal/Folder;->Q:Landroid/view/View;

    .line 112
    .line 113
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 114
    .line 115
    iget v4, p0, Lcom/anagh/openliquid/internal/Folder;->L:I

    .line 116
    .line 117
    invoke-virtual {v2, v13, v5, v4}, Lcom/anagh/openliquid/internal/FolderPagedView;->w0(Landroid/view/View;Lcom/anagh/openliquid/internal/W2;I)V

    .line 118
    .line 119
    .line 120
    :goto_2
    iget-object v2, p1, Lcom/anagh/openliquid/internal/p0;->f:Lcom/anagh/openliquid/internal/o0;

    .line 121
    .line 122
    iget-boolean v2, v2, Lcom/anagh/openliquid/internal/o0;->r:Z

    .line 123
    .line 124
    if-eqz v2, :cond_4

    .line 125
    .line 126
    invoke-virtual {p0}, Landroid/view/View;->getScaleX()F

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    invoke-virtual {p0}, Landroid/view/View;->getScaleY()F

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    const/high16 v6, 0x3f800000    # 1.0f

    .line 135
    .line 136
    invoke-virtual {p0, v6}, Landroid/view/View;->setScaleX(F)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p0, v6}, Landroid/view/View;->setScaleY(F)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 143
    .line 144
    .line 145
    move-result-object v6

    .line 146
    iget-object p1, p1, Lcom/anagh/openliquid/internal/p0;->f:Lcom/anagh/openliquid/internal/o0;

    .line 147
    .line 148
    invoke-virtual {v6, p1, v13, v0, v3}, Lcom/anagh/openliquid/internal/DragLayer;->animateViewIntoPosition(Lcom/anagh/openliquid/internal/o0;Landroid/view/View;Ljava/lang/Runnable;Landroid/view/View;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, v2}, Landroid/view/View;->setScaleX(F)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p0, v4}, Landroid/view/View;->setScaleY(F)V

    .line 155
    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_4
    iput-boolean v12, p1, Lcom/anagh/openliquid/internal/p0;->l:Z

    .line 159
    .line 160
    invoke-virtual {v13, v12}, Landroid/view/View;->setVisibility(I)V

    .line 161
    .line 162
    .line 163
    :goto_3
    const/4 p1, 0x1

    .line 164
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/Folder;->O:Z

    .line 165
    .line 166
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->V()V

    .line 167
    .line 168
    .line 169
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/Folder;->S:Z

    .line 170
    .line 171
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->s:Lcom/anagh/openliquid/internal/P0;

    .line 172
    .line 173
    invoke-virtual {v0, v5}, Lcom/anagh/openliquid/internal/P0;->f(Lcom/anagh/openliquid/internal/W2;)V

    .line 174
    .line 175
    .line 176
    iput-boolean v12, p0, Lcom/anagh/openliquid/internal/Folder;->S:Z

    .line 177
    .line 178
    iput-object v3, p0, Lcom/anagh/openliquid/internal/Folder;->P:Lcom/anagh/openliquid/internal/W2;

    .line 179
    .line 180
    iput-boolean v12, p0, Lcom/anagh/openliquid/internal/Folder;->T:Z

    .line 181
    .line 182
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 183
    .line 184
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/O2;->getPageCount()I

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    if-le v0, p1, :cond_5

    .line 189
    .line 190
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->s:Lcom/anagh/openliquid/internal/P0;

    .line 191
    .line 192
    const/4 v2, 0x4

    .line 193
    invoke-virtual {v0, v2, v1, p1}, Lcom/anagh/openliquid/internal/P0;->h(ILandroid/content/Context;Z)V

    .line 194
    .line 195
    .line 196
    :cond_5
    return-void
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

.method public setDragController(Lcom/anagh/openliquid/internal/d0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/Folder;->r:Lcom/anagh/openliquid/internal/d0;

    .line 2
    .line 3
    return-void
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

.method public setFolderBackgroundBitmap(Landroid/graphics/Bitmap;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    if-eqz p1, :cond_2

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v2}, Ll3/f;->m()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    move v8, v2

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v8, 0x0

    .line 35
    :goto_0
    if-eqz v1, :cond_1

    .line 36
    .line 37
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    if-eqz v2, :cond_1

    .line 42
    .line 43
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Ll3/f;->l()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    move v9, v0

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    const/4 v9, 0x0

    .line 54
    :goto_1
    iget-object v3, p0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 55
    .line 56
    const/4 v6, 0x0

    .line 57
    const/4 v7, 0x0

    .line 58
    const/4 v5, 0x0

    .line 59
    move-object v4, p1

    .line 60
    invoke-virtual/range {v3 .. v9}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->R(Landroid/graphics/Bitmap;IIZII)V

    .line 61
    .line 62
    .line 63
    :cond_2
    return-void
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

.method public setFolderBackgroundResource(I)V
    .locals 1

    .line 1
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundResource(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setFolderIcon(Lcom/anagh/openliquid/internal/FolderIcon;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 2
    .line 3
    return-void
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

.method public setSuppressDrawForCapture(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/Folder;->C:Z

    .line 2
    .line 3
    return-void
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

.method public setUsingSharedBlurCapture(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/Folder;->D:Z

    .line 2
    .line 3
    return-void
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

.method public final t()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    return v0
.end method

.method public final u(Lcom/anagh/openliquid/internal/p0;)Z
    .locals 1

    .line 1
    iget-object p1, p1, Lcom/anagh/openliquid/internal/p0;->g:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lcom/anagh/openliquid/internal/i1;

    .line 4
    .line 5
    iget p1, p1, Lcom/anagh/openliquid/internal/i1;->l:I

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    if-ne p1, v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1

    .line 15
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    return v0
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

.method public final v()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Folder;->f0()V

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

.method public final w(Z)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Folder;->e0:Z

    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/Folder;->f0:Z

    .line 5
    .line 6
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Folder;->d0:Lcom/anagh/openliquid/internal/E0;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/E0;->run()V

    .line 11
    .line 12
    .line 13
    :cond_0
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

.method public final x(Lcom/anagh/openliquid/internal/J;Z)V
    .locals 0

    .line 1
    iget-object p1, p1, Lcom/anagh/openliquid/internal/J;->a:Landroid/view/View;

    .line 2
    .line 3
    const/4 p2, 0x1

    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/anagh/openliquid/internal/Folder;->G(Landroid/view/View;Z)Z

    .line 5
    .line 6
    .line 7
    return-void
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

.method public final y(Lcom/anagh/openliquid/internal/W2;)V
    .locals 9

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Folder;->S:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/FolderPagedView;->x0()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/FolderPagedView;->A0(Lcom/anagh/openliquid/internal/W2;)Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v0, v2, p1, v1}, Lcom/anagh/openliquid/internal/FolderPagedView;->w0(Landroid/view/View;Lcom/anagh/openliquid/internal/W2;I)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Folder;->O:Z

    .line 21
    .line 22
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Folder;->s:Lcom/anagh/openliquid/internal/P0;

    .line 23
    .line 24
    iget-wide v3, v0, Lcom/anagh/openliquid/internal/i1;->k:J

    .line 25
    .line 26
    iget v7, p1, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 27
    .line 28
    iget v8, p1, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 29
    .line 30
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 31
    .line 32
    const-wide/16 v5, 0x0

    .line 33
    .line 34
    move-object v2, p1

    .line 35
    invoke-static/range {v1 .. v8}, Lcom/anagh/openliquid/internal/LauncherModel;->d(Landroid/content/Context;Lcom/anagh/openliquid/internal/i1;JJII)V

    .line 36
    .line 37
    .line 38
    return-void
    .line 39
.end method

.method public final z(Lcom/anagh/openliquid/internal/p0;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/Folder;->T(Lcom/anagh/openliquid/internal/p0;)V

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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
