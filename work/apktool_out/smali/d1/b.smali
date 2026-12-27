.class public final Ld1/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld1/t;
.implements Ld1/a;
.implements Ld1/D;
.implements Lh5/f;
.implements Lh5/e;
.implements Lh5/j;
.implements Ll/i;
.implements Lr2/a;
.implements LV1/k;
.implements Lm3/q;
.implements Lz3/b;
.implements Lr0/m0;


# instance fields
.field public final synthetic k:I

.field public final l:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 3

    iput p1, p0, Ld1/b;->k:I

    sparse-switch p1, :sswitch_data_0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance p1, Ld1/p;

    const-wide/16 v0, 0x1f4

    const/4 v2, 0x2

    .line 4
    invoke-direct {p1, v2, v0, v1}, Lcom/google/android/gms/ads/internal/util/x;-><init>(IJ)V

    .line 5
    iput-object p1, p0, Ld1/b;->l:Ljava/lang/Object;

    return-void

    .line 6
    :sswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, Ld1/b;->l:Ljava/lang/Object;

    return-void

    .line 8
    :sswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    new-instance p1, Lr2/l;

    invoke-direct {p1}, Lr2/l;-><init>()V

    iput-object p1, p0, Ld1/b;->l:Ljava/lang/Object;

    return-void

    .line 10
    :sswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Ld1/b;->l:Ljava/lang/Object;

    return-void

    .line 12
    :sswitch_3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance p1, Ld1/b;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Ld1/b;-><init>(I)V

    iput-object p1, p0, Ld1/b;->l:Ljava/lang/Object;

    return-void

    :sswitch_data_0
    .sparse-switch
        0x3 -> :sswitch_3
        0xb -> :sswitch_2
        0x11 -> :sswitch_1
        0x12 -> :sswitch_0
    .end sparse-switch
.end method

.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Ld1/b;->k:I

    iput-object p2, p0, Ld1/b;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public A()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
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
.end method

.method public B(Landroid/view/View;)I
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lr0/M;

    .line 6
    .line 7
    iget-object v1, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Lr0/L;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {p1}, Lr0/L;->y(Landroid/view/View;)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 19
    .line 20
    add-int/2addr p1, v0

    .line 21
    return p1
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

.method public C(Lh5/u;)Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, Lh5/g;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lh5/g;-><init>(Lh5/u;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Landroidx/media/j;

    .line 7
    .line 8
    const/16 v2, 0x9

    .line 9
    .line 10
    invoke-direct {v1, v2, v0}, Landroidx/media/j;-><init>(ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v1}, Lh5/u;->g(Lh5/f;)V

    .line 14
    .line 15
    .line 16
    return-object v0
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

.method public D(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Lj2/h;

    .line 2
    .line 3
    check-cast p2, Lr2/g;

    .line 4
    .line 5
    iget-object v0, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lm2/a;

    .line 8
    .line 9
    invoke-virtual {p1}, LW1/e;->g()[LT1/d;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    sget-object v2, Lm2/b;->b:LT1/d;

    .line 14
    .line 15
    invoke-static {v1, v2}, La2/b;->c([Ljava/lang/Object;LT1/d;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    iget-object p1, p1, Lj2/h;->A:Lq3/b;

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    iget-object p1, p1, Lq3/b;->k:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p1, Landroidx/media/j;

    .line 26
    .line 27
    iget-object v1, p1, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v1, Lj2/h;

    .line 30
    .line 31
    invoke-virtual {v1}, LW1/e;->o()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1}, Landroidx/media/j;->s()Lj2/e;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iget-object v2, p1, Lcom/google/android/gms/internal/ads/w5;->m:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Landroid/os/Parcel;->writeInterfaceToken(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iget-object v0, v0, LU1/f;->l:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {v1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const/16 v0, 0x50

    .line 53
    .line 54
    invoke-virtual {p1, v1, v0}, Lcom/google/android/gms/internal/ads/w5;->A2(Landroid/os/Parcel;I)Landroid/os/Parcel;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    sget-object v0, Landroid/location/Location;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 59
    .line 60
    invoke-static {p1, v0}, Lj2/j;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Landroid/location/Location;

    .line 65
    .line 66
    invoke-virtual {p1}, Landroid/os/Parcel;->recycle()V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_0
    iget-object p1, p1, Lq3/b;->k:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast p1, Landroidx/media/j;

    .line 73
    .line 74
    iget-object v0, p1, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v0, Lj2/h;

    .line 77
    .line 78
    invoke-virtual {v0}, LW1/e;->o()V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1}, Landroidx/media/j;->s()Lj2/e;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/w5;->m:Ljava/lang/String;

    .line 90
    .line 91
    invoke-virtual {v0, v1}, Landroid/os/Parcel;->writeInterfaceToken(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    const/4 v1, 0x7

    .line 95
    invoke-virtual {p1, v0, v1}, Lcom/google/android/gms/internal/ads/w5;->A2(Landroid/os/Parcel;I)Landroid/os/Parcel;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    sget-object v0, Landroid/location/Location;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 100
    .line 101
    invoke-static {p1, v0}, Lj2/j;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    check-cast v0, Landroid/location/Location;

    .line 106
    .line 107
    invoke-virtual {p1}, Landroid/os/Parcel;->recycle()V

    .line 108
    .line 109
    .line 110
    :goto_0
    invoke-virtual {p2, v0}, Lr2/g;->b(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    return-void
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

.method public E()J
    .locals 2

    .line 1
    iget-object v0, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ln3/j;

    .line 4
    .line 5
    iget-object v1, v0, Ln3/j;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/DragLayer;->isBackdropTarget(Landroid/view/View;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/DragLayer;->getEffectiveBackdropGeneration()J

    .line 24
    .line 25
    .line 26
    move-result-wide v0

    .line 27
    return-wide v0

    .line 28
    :cond_1
    const-wide/16 v0, 0x0

    .line 29
    .line 30
    return-wide v0
    .line 31
    .line 32
    .line 33
.end method

.method public F()V
    .locals 2

    .line 1
    iget-object v0, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lo3/d;

    .line 4
    .line 5
    iget-object v1, v0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->j()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, Lo3/d;->J(F)V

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

.method public G()Z
    .locals 4

    .line 1
    iget-object v0, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ln3/j;

    .line 4
    .line 5
    iget-object v0, v0, Ln3/j;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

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
    sget-boolean v1, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    iget-object v1, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v1, Ln3/j;

    .line 22
    .line 23
    iget-boolean v2, v1, Ln3/j;->P0:Z

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    iget-boolean v2, v1, Ln3/j;->y1:Z

    .line 28
    .line 29
    if-nez v2, :cond_1

    .line 30
    .line 31
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 32
    .line 33
    const/16 v3, 0x21

    .line 34
    .line 35
    if-lt v2, v3, :cond_1

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/DragLayer;->isBackdropTarget(Landroid/view/View;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/DragLayer;->isRecordingBackdrop()Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-nez v1, :cond_1

    .line 50
    .line 51
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/DragLayer;->hasValidFolderBackdropNode()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_1

    .line 56
    .line 57
    const/4 v0, 0x1

    .line 58
    return v0

    .line 59
    :cond_1
    const/4 v0, 0x0

    .line 60
    return v0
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

.method public H(II)V
    .locals 11

    .line 1
    iget-object v0, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->p:Lcom/google/android/gms/ads/internal/util/p;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/google/android/gms/ads/internal/util/p;->k()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x1

    .line 12
    const/4 v3, -0x1

    .line 13
    if-ge p1, p2, :cond_0

    .line 14
    .line 15
    move v4, p1

    .line 16
    move v5, p2

    .line 17
    const/4 v6, -0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v5, p1

    .line 20
    move v4, p2

    .line 21
    const/4 v6, 0x1

    .line 22
    :goto_0
    const/4 v7, 0x0

    .line 23
    const/4 v8, 0x0

    .line 24
    :goto_1
    if-ge v8, v1, :cond_5

    .line 25
    .line 26
    iget-object v9, v0, Landroidx/recyclerview/widget/RecyclerView;->p:Lcom/google/android/gms/ads/internal/util/p;

    .line 27
    .line 28
    invoke-virtual {v9, v8}, Lcom/google/android/gms/ads/internal/util/p;->j(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v9

    .line 32
    invoke-static {v9}, Landroidx/recyclerview/widget/RecyclerView;->S(Landroid/view/View;)Lr0/e0;

    .line 33
    .line 34
    .line 35
    move-result-object v9

    .line 36
    if-eqz v9, :cond_4

    .line 37
    .line 38
    iget v10, v9, Lr0/e0;->m:I

    .line 39
    .line 40
    if-lt v10, v4, :cond_4

    .line 41
    .line 42
    if-le v10, v5, :cond_1

    .line 43
    .line 44
    goto :goto_3

    .line 45
    :cond_1
    sget-boolean v10, Landroidx/recyclerview/widget/RecyclerView;->L0:Z

    .line 46
    .line 47
    if-eqz v10, :cond_2

    .line 48
    .line 49
    invoke-virtual {v9}, Lr0/e0;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    :cond_2
    iget v10, v9, Lr0/e0;->m:I

    .line 53
    .line 54
    if-ne v10, p1, :cond_3

    .line 55
    .line 56
    sub-int v10, p2, p1

    .line 57
    .line 58
    invoke-virtual {v9, v10, v7}, Lr0/e0;->A(IZ)V

    .line 59
    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_3
    invoke-virtual {v9, v6, v7}, Lr0/e0;->A(IZ)V

    .line 63
    .line 64
    .line 65
    :goto_2
    iget-object v9, v0, Landroidx/recyclerview/widget/RecyclerView;->r0:Lr0/a0;

    .line 66
    .line 67
    iput-boolean v2, v9, Lr0/a0;->f:Z

    .line 68
    .line 69
    :cond_4
    :goto_3
    add-int/lit8 v8, v8, 0x1

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_5
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->m:Lr0/U;

    .line 73
    .line 74
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    if-ge p1, p2, :cond_6

    .line 78
    .line 79
    move v4, p1

    .line 80
    move v5, p2

    .line 81
    goto :goto_4

    .line 82
    :cond_6
    move v5, p1

    .line 83
    move v4, p2

    .line 84
    const/4 v3, 0x1

    .line 85
    :goto_4
    iget-object v1, v1, Lr0/U;->c:Ljava/util/ArrayList;

    .line 86
    .line 87
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 88
    .line 89
    .line 90
    move-result v6

    .line 91
    const/4 v8, 0x0

    .line 92
    :goto_5
    if-ge v8, v6, :cond_a

    .line 93
    .line 94
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v9

    .line 98
    check-cast v9, Lr0/e0;

    .line 99
    .line 100
    if-eqz v9, :cond_9

    .line 101
    .line 102
    iget v10, v9, Lr0/e0;->m:I

    .line 103
    .line 104
    if-lt v10, v4, :cond_9

    .line 105
    .line 106
    if-le v10, v5, :cond_7

    .line 107
    .line 108
    goto :goto_7

    .line 109
    :cond_7
    if-ne v10, p1, :cond_8

    .line 110
    .line 111
    sub-int v10, p2, p1

    .line 112
    .line 113
    invoke-virtual {v9, v10, v7}, Lr0/e0;->A(IZ)V

    .line 114
    .line 115
    .line 116
    goto :goto_6

    .line 117
    :cond_8
    invoke-virtual {v9, v3, v7}, Lr0/e0;->A(IZ)V

    .line 118
    .line 119
    .line 120
    :goto_6
    sget-boolean v10, Landroidx/recyclerview/widget/RecyclerView;->L0:Z

    .line 121
    .line 122
    if-eqz v10, :cond_9

    .line 123
    .line 124
    invoke-virtual {v9}, Lr0/e0;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    :cond_9
    :goto_7
    add-int/lit8 v8, v8, 0x1

    .line 128
    .line 129
    goto :goto_5

    .line 130
    :cond_a
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->requestLayout()V

    .line 131
    .line 132
    .line 133
    iput-boolean v2, v0, Landroidx/recyclerview/widget/RecyclerView;->u0:Z

    .line 134
    .line 135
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
.end method

.method public varargs a([Lt0/a;)V
    .locals 6

    .line 1
    const-string v0, "migrations"

    .line 2
    .line 3
    invoke-static {p1, v0}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    array-length v0, p1

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_2

    .line 9
    .line 10
    aget-object v2, p1, v1

    .line 11
    .line 12
    iget v3, v2, Lt0/a;->a:I

    .line 13
    .line 14
    iget-object v4, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v4, Ljava/util/LinkedHashMap;

    .line 17
    .line 18
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {v4, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    if-nez v5, :cond_0

    .line 27
    .line 28
    new-instance v5, Ljava/util/TreeMap;

    .line 29
    .line 30
    invoke-direct {v5}, Ljava/util/TreeMap;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-interface {v4, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    :cond_0
    check-cast v5, Ljava/util/TreeMap;

    .line 37
    .line 38
    iget v3, v2, Lt0/a;->b:I

    .line 39
    .line 40
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-interface {v5, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_1

    .line 49
    .line 50
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    invoke-virtual {v5, v4}, Ljava/util/TreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    :cond_1
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-interface {v5, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    add-int/lit8 v1, v1, 0x1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    return-void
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

.method public b(Ll/k;Landroid/view/MenuItem;)Z
    .locals 0

    .line 1
    iget-object p1, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Landroidx/appcompat/widget/ActionMenuView;

    .line 4
    .line 5
    iget-object p1, p1, Landroidx/appcompat/widget/ActionMenuView;->I:Lm/n;

    .line 6
    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    check-cast p1, Lcom/anagh/openliquid/activity/u;

    .line 10
    .line 11
    iget-object p1, p1, Lcom/anagh/openliquid/activity/u;->l:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p1, Landroidx/appcompat/widget/Toolbar;

    .line 14
    .line 15
    iget-object p1, p1, Landroidx/appcompat/widget/Toolbar;->Q:Lm2/h;

    .line 16
    .line 17
    iget-object p1, p1, Lm2/h;->m:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p1, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    if-nez p2, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-static {p1}, Lk0/a;->m(Ljava/util/Iterator;)Ljava/lang/ClassCastException;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    throw p1

    .line 37
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 38
    return p1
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

.method public c(Lr0/a;)V
    .locals 3

    .line 1
    iget v0, p1, Lr0/a;->a:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget-object v2, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast v2, Landroidx/recyclerview/widget/RecyclerView;

    .line 7
    .line 8
    if-eq v0, v1, :cond_3

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-eq v0, v1, :cond_2

    .line 12
    .line 13
    const/4 v1, 0x4

    .line 14
    if-eq v0, v1, :cond_1

    .line 15
    .line 16
    const/16 v1, 0x8

    .line 17
    .line 18
    if-eq v0, v1, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v0, v2, Landroidx/recyclerview/widget/RecyclerView;->x:Lr0/L;

    .line 22
    .line 23
    iget v1, p1, Lr0/a;->b:I

    .line 24
    .line 25
    iget p1, p1, Lr0/a;->d:I

    .line 26
    .line 27
    invoke-virtual {v0, v1, p1}, Lr0/L;->a0(II)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    iget-object v0, v2, Landroidx/recyclerview/widget/RecyclerView;->x:Lr0/L;

    .line 32
    .line 33
    iget v1, p1, Lr0/a;->b:I

    .line 34
    .line 35
    iget p1, p1, Lr0/a;->d:I

    .line 36
    .line 37
    invoke-virtual {v0, v1, p1}, Lr0/L;->c0(II)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_2
    iget-object v0, v2, Landroidx/recyclerview/widget/RecyclerView;->x:Lr0/L;

    .line 42
    .line 43
    iget v1, p1, Lr0/a;->b:I

    .line 44
    .line 45
    iget p1, p1, Lr0/a;->d:I

    .line 46
    .line 47
    invoke-virtual {v0, v1, p1}, Lr0/L;->b0(II)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_3
    iget-object v0, v2, Landroidx/recyclerview/widget/RecyclerView;->x:Lr0/L;

    .line 52
    .line 53
    iget v1, p1, Lr0/a;->b:I

    .line 54
    .line 55
    iget p1, p1, Lr0/a;->d:I

    .line 56
    .line 57
    invoke-virtual {v0, v1, p1}, Lr0/L;->Y(II)V

    .line 58
    .line 59
    .line 60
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
    .line 108
.end method

.method public d(I)Lr0/e0;
    .locals 7

    .line 1
    iget-object v0, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->p:Lcom/google/android/gms/ads/internal/util/p;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/google/android/gms/ads/internal/util/p;->k()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    move-object v4, v2

    .line 14
    :goto_0
    if-ge v3, v1, :cond_3

    .line 15
    .line 16
    iget-object v5, v0, Landroidx/recyclerview/widget/RecyclerView;->p:Lcom/google/android/gms/ads/internal/util/p;

    .line 17
    .line 18
    invoke-virtual {v5, v3}, Lcom/google/android/gms/ads/internal/util/p;->j(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    invoke-static {v5}, Landroidx/recyclerview/widget/RecyclerView;->S(Landroid/view/View;)Lr0/e0;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    if-eqz v5, :cond_2

    .line 27
    .line 28
    invoke-virtual {v5}, Lr0/e0;->w()Z

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    if-nez v6, :cond_2

    .line 33
    .line 34
    iget v6, v5, Lr0/e0;->m:I

    .line 35
    .line 36
    if-eq v6, p1, :cond_0

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_0
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView;->p:Lcom/google/android/gms/ads/internal/util/p;

    .line 40
    .line 41
    iget-object v4, v4, Lcom/google/android/gms/ads/internal/util/p;->e:Ljava/io/Serializable;

    .line 42
    .line 43
    check-cast v4, Ljava/util/ArrayList;

    .line 44
    .line 45
    iget-object v6, v5, Lr0/e0;->k:Landroid/view/View;

    .line 46
    .line 47
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    if-eqz v4, :cond_1

    .line 52
    .line 53
    move-object v4, v5

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    move-object v4, v5

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    :goto_2
    if-nez v4, :cond_4

    .line 61
    .line 62
    return-object v2

    .line 63
    :cond_4
    iget-object p1, v0, Landroidx/recyclerview/widget/RecyclerView;->p:Lcom/google/android/gms/ads/internal/util/p;

    .line 64
    .line 65
    iget-object p1, p1, Lcom/google/android/gms/ads/internal/util/p;->e:Ljava/io/Serializable;

    .line 66
    .line 67
    check-cast p1, Ljava/util/ArrayList;

    .line 68
    .line 69
    iget-object v0, v4, Lr0/e0;->k:Landroid/view/View;

    .line 70
    .line 71
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_5

    .line 76
    .line 77
    sget-boolean p1, Landroidx/recyclerview/widget/RecyclerView;->K0:Z

    .line 78
    .line 79
    return-object v2

    .line 80
    :cond_5
    return-object v4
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

.method public e(IILjava/lang/Object;)V
    .locals 8

    .line 1
    iget-object v0, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->p:Lcom/google/android/gms/ads/internal/util/p;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/google/android/gms/ads/internal/util/p;->k()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    add-int/2addr p2, p1

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    const/4 v3, 0x1

    .line 14
    const/4 v4, 0x2

    .line 15
    if-ge v2, v1, :cond_5

    .line 16
    .line 17
    iget-object v5, v0, Landroidx/recyclerview/widget/RecyclerView;->p:Lcom/google/android/gms/ads/internal/util/p;

    .line 18
    .line 19
    invoke-virtual {v5, v2}, Lcom/google/android/gms/ads/internal/util/p;->j(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    invoke-static {v5}, Landroidx/recyclerview/widget/RecyclerView;->S(Landroid/view/View;)Lr0/e0;

    .line 24
    .line 25
    .line 26
    move-result-object v6

    .line 27
    if-eqz v6, :cond_4

    .line 28
    .line 29
    invoke-virtual {v6}, Lr0/e0;->D()Z

    .line 30
    .line 31
    .line 32
    move-result v7

    .line 33
    if-eqz v7, :cond_0

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_0
    iget v7, v6, Lr0/e0;->m:I

    .line 37
    .line 38
    if-lt v7, p1, :cond_4

    .line 39
    .line 40
    if-ge v7, p2, :cond_4

    .line 41
    .line 42
    invoke-virtual {v6, v4}, Lr0/e0;->e(I)V

    .line 43
    .line 44
    .line 45
    const/16 v4, 0x400

    .line 46
    .line 47
    if-nez p3, :cond_1

    .line 48
    .line 49
    invoke-virtual {v6, v4}, Lr0/e0;->e(I)V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    iget v7, v6, Lr0/e0;->t:I

    .line 54
    .line 55
    and-int/2addr v4, v7

    .line 56
    if-nez v4, :cond_3

    .line 57
    .line 58
    iget-object v4, v6, Lr0/e0;->u:Ljava/util/ArrayList;

    .line 59
    .line 60
    if-nez v4, :cond_2

    .line 61
    .line 62
    new-instance v4, Ljava/util/ArrayList;

    .line 63
    .line 64
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 65
    .line 66
    .line 67
    iput-object v4, v6, Lr0/e0;->u:Ljava/util/ArrayList;

    .line 68
    .line 69
    invoke-static {v4}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    iput-object v4, v6, Lr0/e0;->v:Ljava/util/List;

    .line 74
    .line 75
    :cond_2
    iget-object v4, v6, Lr0/e0;->u:Ljava/util/ArrayList;

    .line 76
    .line 77
    invoke-virtual {v4, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    :cond_3
    :goto_1
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    check-cast v4, Lr0/M;

    .line 85
    .line 86
    iput-boolean v3, v4, Lr0/M;->c:Z

    .line 87
    .line 88
    :cond_4
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_5
    iget-object p3, v0, Landroidx/recyclerview/widget/RecyclerView;->m:Lr0/U;

    .line 92
    .line 93
    iget-object v1, p3, Lr0/U;->c:Ljava/util/ArrayList;

    .line 94
    .line 95
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    sub-int/2addr v2, v3

    .line 100
    :goto_3
    if-ltz v2, :cond_8

    .line 101
    .line 102
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    check-cast v5, Lr0/e0;

    .line 107
    .line 108
    if-nez v5, :cond_6

    .line 109
    .line 110
    goto :goto_4

    .line 111
    :cond_6
    iget v6, v5, Lr0/e0;->m:I

    .line 112
    .line 113
    if-lt v6, p1, :cond_7

    .line 114
    .line 115
    if-ge v6, p2, :cond_7

    .line 116
    .line 117
    invoke-virtual {v5, v4}, Lr0/e0;->e(I)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p3, v2}, Lr0/U;->g(I)V

    .line 121
    .line 122
    .line 123
    :cond_7
    :goto_4
    add-int/lit8 v2, v2, -0x1

    .line 124
    .line 125
    goto :goto_3

    .line 126
    :cond_8
    iput-boolean v3, v0, Landroidx/recyclerview/widget/RecyclerView;->v0:Z

    .line 127
    .line 128
    return-void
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

.method public f()I
    .locals 2

    .line 1
    iget-object v0, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lr0/L;

    .line 4
    .line 5
    iget v1, v0, Lr0/L;->o:I

    .line 6
    .line 7
    invoke-virtual {v0}, Lr0/L;->E()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    sub-int/2addr v1, v0

    .line 12
    return v1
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

.method public g(II)V
    .locals 8

    .line 1
    iget-object v0, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->p:Lcom/google/android/gms/ads/internal/util/p;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/google/android/gms/ads/internal/util/p;->k()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    const/4 v4, 0x1

    .line 14
    if-ge v3, v1, :cond_2

    .line 15
    .line 16
    iget-object v5, v0, Landroidx/recyclerview/widget/RecyclerView;->p:Lcom/google/android/gms/ads/internal/util/p;

    .line 17
    .line 18
    invoke-virtual {v5, v3}, Lcom/google/android/gms/ads/internal/util/p;->j(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    invoke-static {v5}, Landroidx/recyclerview/widget/RecyclerView;->S(Landroid/view/View;)Lr0/e0;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    if-eqz v5, :cond_1

    .line 27
    .line 28
    invoke-virtual {v5}, Lr0/e0;->D()Z

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    if-nez v6, :cond_1

    .line 33
    .line 34
    iget v6, v5, Lr0/e0;->m:I

    .line 35
    .line 36
    if-lt v6, p1, :cond_1

    .line 37
    .line 38
    sget-boolean v6, Landroidx/recyclerview/widget/RecyclerView;->L0:Z

    .line 39
    .line 40
    if-eqz v6, :cond_0

    .line 41
    .line 42
    invoke-virtual {v5}, Lr0/e0;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    :cond_0
    invoke-virtual {v5, p2, v2}, Lr0/e0;->A(IZ)V

    .line 46
    .line 47
    .line 48
    iget-object v5, v0, Landroidx/recyclerview/widget/RecyclerView;->r0:Lr0/a0;

    .line 49
    .line 50
    iput-boolean v4, v5, Lr0/a0;->f:Z

    .line 51
    .line 52
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->m:Lr0/U;

    .line 56
    .line 57
    iget-object v1, v1, Lr0/U;->c:Ljava/util/ArrayList;

    .line 58
    .line 59
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    const/4 v5, 0x0

    .line 64
    :goto_1
    if-ge v5, v3, :cond_5

    .line 65
    .line 66
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    check-cast v6, Lr0/e0;

    .line 71
    .line 72
    if-eqz v6, :cond_4

    .line 73
    .line 74
    iget v7, v6, Lr0/e0;->m:I

    .line 75
    .line 76
    if-lt v7, p1, :cond_4

    .line 77
    .line 78
    sget-boolean v7, Landroidx/recyclerview/widget/RecyclerView;->L0:Z

    .line 79
    .line 80
    if-eqz v7, :cond_3

    .line 81
    .line 82
    invoke-virtual {v6}, Lr0/e0;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    :cond_3
    invoke-virtual {v6, p2, v2}, Lr0/e0;->A(IZ)V

    .line 86
    .line 87
    .line 88
    :cond_4
    add-int/lit8 v5, v5, 0x1

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_5
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->requestLayout()V

    .line 92
    .line 93
    .line 94
    iput-boolean v4, v0, Landroidx/recyclerview/widget/RecyclerView;->u0:Z

    .line 95
    .line 96
    return-void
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

.method public h(Landroid/net/Uri;)Lcom/bumptech/glide/load/data/e;
    .locals 3

    .line 1
    new-instance v0, Lcom/bumptech/glide/load/data/a;

    .line 2
    .line 3
    iget-object v1, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Landroid/content/ContentResolver;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v0, v1, p1, v2}, Lcom/bumptech/glide/load/data/a;-><init>(Landroid/content/ContentResolver;Landroid/net/Uri;I)V

    .line 9
    .line 10
    .line 11
    return-object v0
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

.method public i()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ln3/j;

    .line 4
    .line 5
    iget-object v0, v0, Ln3/j;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return-object v0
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

.method public j(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LT4/J;

    .line 2
    .line 3
    iget-object v0, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lh5/j;

    .line 6
    .line 7
    invoke-interface {v0, p1}, Lh5/j;->j(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Lcom/anagh/openliquid/internal/compat/u;->j(Ljava/lang/Object;)Ljava/util/Optional;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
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

.method public k(Lh5/c;Lh5/M;)V
    .locals 5

    .line 1
    iget p1, p0, Ld1/b;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p2, Lh5/M;->a:LT4/G;

    .line 7
    .line 8
    invoke-virtual {p1}, LT4/G;->c()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iget-object v0, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lh5/g;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    iget-object p1, p2, Lh5/M;->b:Ljava/lang/Object;

    .line 19
    .line 20
    invoke-static {v0, p1}, Lcom/anagh/openliquid/internal/compat/u;->r(Lh5/g;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p1, LP4/l;

    .line 25
    .line 26
    invoke-direct {p1, p2}, LP4/l;-><init>(Lh5/M;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0, p1}, Lcom/anagh/openliquid/internal/compat/u;->p(Lh5/g;LP4/l;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    return-void

    .line 33
    :pswitch_0
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    iget-object p1, p2, Lh5/M;->a:LT4/G;

    .line 37
    .line 38
    invoke-virtual {p1}, LT4/G;->c()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    iget-object v1, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v1, Lcom/anagh/openliquid/activity/u;

    .line 45
    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    iget-object p1, p2, Lh5/M;->b:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p1, Lcom/anagh/weather/model/visualcrossing/VisualCrossingWeatherResponse;

    .line 51
    .line 52
    iget-object p2, v1, Lcom/anagh/openliquid/activity/u;->l:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p2, Lg2/g;

    .line 55
    .line 56
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    if-eqz p1, :cond_2

    .line 60
    .line 61
    iget-object v0, p1, Lcom/anagh/weather/model/visualcrossing/VisualCrossingWeatherResponse;->days:Ljava/util/List;

    .line 62
    .line 63
    if-eqz v0, :cond_2

    .line 64
    .line 65
    iget-object v0, p1, Lcom/anagh/weather/model/visualcrossing/VisualCrossingWeatherResponse;->currentConditions:Lcom/anagh/weather/model/visualcrossing/CurrentConditions;

    .line 66
    .line 67
    if-eqz v0, :cond_2

    .line 68
    .line 69
    new-instance v0, LD1/m;

    .line 70
    .line 71
    const/4 v1, 0x2

    .line 72
    invoke-direct {v0, v1}, LD1/m;-><init>(I)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, p1}, LD1/m;->g(Ljava/lang/Object;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    iget-object v1, p2, Lg2/g;->m:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v1, Lcom/anagh/weather/network/visualcrossing/VisualCrossingWeather;

    .line 82
    .line 83
    invoke-static {v1}, Lcom/anagh/weather/network/visualcrossing/VisualCrossingWeather;->c(Lcom/anagh/weather/network/visualcrossing/VisualCrossingWeather;)Lc4/f;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    check-cast v2, Lcom/anagh/weather/WeatherFragment;

    .line 88
    .line 89
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    new-instance v3, LD3/n;

    .line 93
    .line 94
    iget-object p2, p2, Lg2/g;->l:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast p2, Ljava/lang/String;

    .line 97
    .line 98
    const/16 v4, 0x8

    .line 99
    .line 100
    invoke-direct {v3, v2, p2, p1, v4}, LD3/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v2, v3}, Lcom/anagh/weather/WeatherFragment;->k0(Ljava/lang/Runnable;)V

    .line 104
    .line 105
    .line 106
    invoke-static {v1}, Lcom/anagh/weather/network/visualcrossing/VisualCrossingWeather;->b(Lcom/anagh/weather/network/visualcrossing/VisualCrossingWeather;)Landroid/content/Context;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-static {v1, p1, v0}, Lcom/anagh/weather/network/visualcrossing/VisualCrossingWeather;->e(Lcom/anagh/weather/network/visualcrossing/VisualCrossingWeather;Landroid/content/Context;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_1
    iget-object p2, v1, Lcom/anagh/openliquid/activity/u;->l:Ljava/lang/Object;

    .line 115
    .line 116
    check-cast p2, Lg2/g;

    .line 117
    .line 118
    new-instance v0, Ljava/lang/Throwable;

    .line 119
    .line 120
    iget-object p1, p1, LT4/G;->n:Ljava/lang/String;

    .line 121
    .line 122
    invoke-direct {v0, p1}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p2, v0}, Lg2/g;->N(Ljava/lang/Throwable;)V

    .line 126
    .line 127
    .line 128
    :cond_2
    :goto_1
    return-void

    .line 129
    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_0
    .end packed-switch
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

.method public l(Landroid/view/View;)I
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lr0/M;

    .line 6
    .line 7
    iget-object v1, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Lr0/L;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {p1}, Lr0/L;->C(Landroid/view/View;)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 19
    .line 20
    sub-int/2addr p1, v0

    .line 21
    return p1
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

.method public m(Landroid/content/res/AssetManager;Ljava/lang/String;)Lcom/bumptech/glide/load/data/e;
    .locals 2

    .line 1
    new-instance v0, Lcom/bumptech/glide/load/data/k;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, p1, p2, v1}, Lcom/bumptech/glide/load/data/k;-><init>(Landroid/content/res/AssetManager;Ljava/lang/String;I)V

    .line 5
    .line 6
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

.method public n()V
    .locals 2

    .line 1
    iget-object v0, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lo3/d;

    .line 4
    .line 5
    iget-object v1, v0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->j()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, Lo3/d;->J(F)V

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

.method public o()V
    .locals 2

    .line 1
    iget-object v0, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lo3/d;

    .line 4
    .line 5
    iget-object v1, v0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->j()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, Lo3/d;->J(F)V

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

.method public p(Lr2/l;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-virtual {p1}, Lr2/l;->f()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lr2/g;

    .line 8
    .line 9
    iget-object v2, v1, Lr2/g;->a:Lr2/l;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Lr2/l;->d()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Landroid/location/Location;

    .line 18
    .line 19
    invoke-virtual {v2, p1}, Lr2/l;->j(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p1}, Lr2/l;->c()Ljava/lang/Exception;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    invoke-virtual {v1, p1}, Lr2/g;->a(Ljava/lang/Exception;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    :goto_0
    return-object v2
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public q()V
    .locals 1

    .line 1
    iget-object v0, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lo3/d;

    .line 4
    .line 5
    iget-object v0, v0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->j()V

    .line 8
    .line 9
    .line 10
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
.end method

.method public r()Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    iget-object v0, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ln3/j;

    .line 4
    .line 5
    invoke-virtual {v0}, Ln3/j;->w0()Landroid/graphics/Bitmap;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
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

.method public s()Ljava/lang/reflect/Type;
    .locals 1

    .line 1
    iget-object v0, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/reflect/Type;

    .line 4
    .line 5
    return-object v0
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

.method public t()F
    .locals 4

    .line 1
    iget-object v0, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ln3/j;

    .line 4
    .line 5
    iget-object v1, v0, Ln3/j;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    iget-object v1, v0, Ln3/j;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, Ll3/f;->j()F

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const/high16 v3, 0x3f000000    # 0.5f

    .line 27
    .line 28
    cmpg-float v1, v1, v3

    .line 29
    .line 30
    if-gtz v1, :cond_0

    .line 31
    .line 32
    return v2

    .line 33
    :cond_0
    iget v0, v0, Ln3/j;->j1:F

    .line 34
    .line 35
    return v0

    .line 36
    :cond_1
    return v2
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

.method public u(Ll/k;)V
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

.method public v(I)Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lr0/L;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lr0/L;->u(I)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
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

.method public w(Ld1/y;)Ld1/s;
    .locals 2

    .line 1
    iget p1, p0, Ld1/b;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :pswitch_0
    new-instance p1, Le1/a;

    .line 7
    .line 8
    iget-object v0, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Ld1/b;

    .line 11
    .line 12
    invoke-direct {p1, v0}, Le1/a;-><init>(Ld1/b;)V

    .line 13
    .line 14
    .line 15
    return-object p1

    .line 16
    :pswitch_1
    new-instance p1, Ld1/E;

    .line 17
    .line 18
    invoke-direct {p1, p0}, Ld1/E;-><init>(Ld1/D;)V

    .line 19
    .line 20
    .line 21
    return-object p1

    .line 22
    :pswitch_2
    new-instance p1, Ld1/c;

    .line 23
    .line 24
    iget-object v0, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Landroid/content/res/AssetManager;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-direct {p1, v1, v0, p0}, Ld1/c;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-object p1

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public x()I
    .locals 1

    .line 1
    iget-object v0, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lr0/L;

    .line 4
    .line 5
    invoke-virtual {v0}, Lr0/L;->H()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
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

.method public y()Landroid/graphics/RenderNode;
    .locals 3

    .line 1
    iget-object v0, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ln3/j;

    .line 4
    .line 5
    iget-object v1, v0, Ln3/j;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v1, v2

    .line 16
    :goto_0
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/DragLayer;->isBackdropTarget(Landroid/view/View;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/DragLayer;->isRecordingBackdrop()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/DragLayer;->getEffectiveBackdropNode()Landroid/graphics/RenderNode;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    return-object v0

    .line 35
    :cond_1
    return-object v2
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

.method public z(Lh5/c;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget p1, p0, Ld1/b;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lh5/g;

    .line 9
    .line 10
    invoke-static {p1, p2}, Lcom/anagh/openliquid/internal/compat/u;->s(Lh5/g;Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Ld1/b;->l:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p1, Lcom/anagh/openliquid/activity/u;

    .line 20
    .line 21
    iget-object p1, p1, Lcom/anagh/openliquid/activity/u;->l:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p1, Lg2/g;

    .line 24
    .line 25
    invoke-virtual {p1, p2}, Lg2/g;->N(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_0
    .end packed-switch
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
