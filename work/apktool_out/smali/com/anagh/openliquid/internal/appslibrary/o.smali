.class public final Lcom/anagh/openliquid/internal/appslibrary/o;
.super LV/d;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->a:I

    iput-object p2, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(ILandroid/view/View;)I
    .locals 3

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Landroid/view/View;->getLeft()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->b:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lcom/anagh/openliquid/internal/appslibrary/s;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/anagh/openliquid/internal/appslibrary/s;->f(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-ne p2, v1, :cond_1

    .line 20
    .line 21
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/appslibrary/s;->isLayoutRtlSupport()Z

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    if-eqz p2, :cond_0

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    invoke-static {v0}, Lcom/anagh/openliquid/internal/appslibrary/s;->g(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    add-int/2addr v0, p2

    .line 39
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    invoke-static {v0}, Lcom/anagh/openliquid/internal/appslibrary/s;->f(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    add-int/2addr v2, v1

    .line 65
    sub-int/2addr p2, v2

    .line 66
    invoke-static {v0}, Lcom/anagh/openliquid/internal/appslibrary/s;->g(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    sub-int v0, p2, v0

    .line 71
    .line 72
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    :cond_1
    :goto_0
    return p1

    .line 81
    :pswitch_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->b:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v0, Lcom/anagh/openliquid/internal/appslibrary/s;

    .line 84
    .line 85
    invoke-static {v0}, Lcom/anagh/openliquid/internal/appslibrary/s;->a(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    if-ne p2, v1, :cond_3

    .line 90
    .line 91
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/appslibrary/s;->isLayoutRtlSupport()Z

    .line 95
    .line 96
    .line 97
    move-result p2

    .line 98
    if-eqz p2, :cond_2

    .line 99
    .line 100
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 101
    .line 102
    .line 103
    move-result p2

    .line 104
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    invoke-static {v0}, Lcom/anagh/openliquid/internal/appslibrary/s;->a(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    add-int/2addr v2, v1

    .line 117
    sub-int/2addr p2, v2

    .line 118
    invoke-static {v0}, Lcom/anagh/openliquid/internal/appslibrary/s;->g(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    sub-int v0, p2, v0

    .line 123
    .line 124
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    goto :goto_1

    .line 133
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 134
    .line 135
    .line 136
    move-result p2

    .line 137
    invoke-static {v0}, Lcom/anagh/openliquid/internal/appslibrary/s;->g(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    add-int/2addr v0, p2

    .line 142
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 143
    .line 144
    .line 145
    move-result p1

    .line 146
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    :cond_3
    :goto_1
    return p1

    .line 151
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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

.method public b(Landroid/view/View;I)I
    .locals 2

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, LV/d;->b(Landroid/view/View;I)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :pswitch_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->b:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->x()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iget-boolean v1, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->G:Z

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    iget p1, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->Q:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget p1, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->E:I

    .line 27
    .line 28
    :goto_0
    if-ge p2, v0, :cond_1

    .line 29
    .line 30
    move p2, v0

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    if-le p2, p1, :cond_2

    .line 33
    .line 34
    move p2, p1

    .line 35
    :cond_2
    :goto_1
    return p2

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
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

.method public c(Landroid/view/View;)I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, LV/d;->c(Landroid/view/View;)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :pswitch_0
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p1, Lcom/anagh/openliquid/internal/appslibrary/s;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/anagh/openliquid/internal/appslibrary/s;->h(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1

    .line 23
    :pswitch_1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->b:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p1, Lcom/anagh/openliquid/internal/appslibrary/s;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/anagh/openliquid/internal/appslibrary/s;->h(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    return p1

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public d()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, LV/d;->d()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    return v0

    .line 11
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->b:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 14
    .line 15
    iget-boolean v1, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->G:Z

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget v0, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->Q:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget v0, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->E:I

    .line 23
    .line 24
    :goto_0
    return v0

    .line 25
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public h(I)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :pswitch_0
    const/4 v0, 0x1

    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->b:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 13
    .line 14
    iget-boolean v1, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->I:Z

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->B(I)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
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

.method public final i(Landroid/view/View;II)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 9
    .line 10
    invoke-virtual {p1, p3}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->u(I)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    iget-object p3, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->b:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p3, Lcom/anagh/openliquid/internal/appslibrary/s;

    .line 20
    .line 21
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->isLayoutRtlSupport()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const/4 v1, 0x0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->f(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-ne p1, v0, :cond_0

    .line 33
    .line 34
    invoke-static {p3, p2}, Lcom/anagh/openliquid/internal/appslibrary/s;->j(Lcom/anagh/openliquid/internal/appslibrary/s;I)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->e(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    add-int/2addr v0, p2

    .line 43
    invoke-static {p3, v0}, Lcom/anagh/openliquid/internal/appslibrary/s;->j(Lcom/anagh/openliquid/internal/appslibrary/s;I)V

    .line 44
    .line 45
    .line 46
    :goto_0
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->e(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    if-gez p2, :cond_1

    .line 51
    .line 52
    invoke-static {p3, v1}, Lcom/anagh/openliquid/internal/appslibrary/s;->j(Lcom/anagh/openliquid/internal/appslibrary/s;I)V

    .line 53
    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_1
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->e(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->g(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-le p2, v0, :cond_5

    .line 65
    .line 66
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->g(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    invoke-static {p3, p2}, Lcom/anagh/openliquid/internal/appslibrary/s;->j(Lcom/anagh/openliquid/internal/appslibrary/s;I)V

    .line 71
    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_2
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->f(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    if-ne p1, v0, :cond_3

    .line 79
    .line 80
    invoke-static {p3, p2}, Lcom/anagh/openliquid/internal/appslibrary/s;->j(Lcom/anagh/openliquid/internal/appslibrary/s;I)V

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_3
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->e(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    sub-int/2addr v0, p2

    .line 89
    invoke-static {p3, v0}, Lcom/anagh/openliquid/internal/appslibrary/s;->j(Lcom/anagh/openliquid/internal/appslibrary/s;I)V

    .line 90
    .line 91
    .line 92
    :goto_1
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->e(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 93
    .line 94
    .line 95
    move-result p2

    .line 96
    if-lez p2, :cond_4

    .line 97
    .line 98
    invoke-static {p3, v1}, Lcom/anagh/openliquid/internal/appslibrary/s;->j(Lcom/anagh/openliquid/internal/appslibrary/s;I)V

    .line 99
    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_4
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->e(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 103
    .line 104
    .line 105
    move-result p2

    .line 106
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->g(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    neg-int v0, v0

    .line 111
    if-ge p2, v0, :cond_5

    .line 112
    .line 113
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->g(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 114
    .line 115
    .line 116
    move-result p2

    .line 117
    neg-int p2, p2

    .line 118
    invoke-static {p3, p2}, Lcom/anagh/openliquid/internal/appslibrary/s;->j(Lcom/anagh/openliquid/internal/appslibrary/s;I)V

    .line 119
    .line 120
    .line 121
    :cond_5
    :goto_2
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->e(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 122
    .line 123
    .line 124
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->b(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    if-ne p1, p2, :cond_6

    .line 129
    .line 130
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->b(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->h(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 135
    .line 136
    .line 137
    move-result p2

    .line 138
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->c(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    invoke-virtual {p1, v1, v1, p2, v0}, Landroid/view/View;->layout(IIII)V

    .line 143
    .line 144
    .line 145
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->f(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->e(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 150
    .line 151
    .line 152
    move-result p2

    .line 153
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->e(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->h(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    add-int/2addr v2, v0

    .line 162
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->c(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    invoke-virtual {p1, p2, v1, v2, v0}, Landroid/view/View;->layout(IIII)V

    .line 167
    .line 168
    .line 169
    :cond_6
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->e(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 170
    .line 171
    .line 172
    return-void

    .line 173
    :pswitch_1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    iget-object p3, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->b:Ljava/lang/Object;

    .line 177
    .line 178
    check-cast p3, Lcom/anagh/openliquid/internal/appslibrary/s;

    .line 179
    .line 180
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->isLayoutRtlSupport()Z

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    const/4 v1, 0x0

    .line 185
    if-eqz v0, :cond_9

    .line 186
    .line 187
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->a(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    if-ne p1, v0, :cond_7

    .line 192
    .line 193
    invoke-static {p3, p2}, Lcom/anagh/openliquid/internal/appslibrary/s;->i(Lcom/anagh/openliquid/internal/appslibrary/s;I)V

    .line 194
    .line 195
    .line 196
    goto :goto_3

    .line 197
    :cond_7
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->d(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    sub-int/2addr v0, p2

    .line 202
    invoke-static {p3, v0}, Lcom/anagh/openliquid/internal/appslibrary/s;->i(Lcom/anagh/openliquid/internal/appslibrary/s;I)V

    .line 203
    .line 204
    .line 205
    :goto_3
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->d(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 206
    .line 207
    .line 208
    move-result p2

    .line 209
    if-lez p2, :cond_8

    .line 210
    .line 211
    invoke-static {p3, v1}, Lcom/anagh/openliquid/internal/appslibrary/s;->i(Lcom/anagh/openliquid/internal/appslibrary/s;I)V

    .line 212
    .line 213
    .line 214
    goto :goto_5

    .line 215
    :cond_8
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->d(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 216
    .line 217
    .line 218
    move-result p2

    .line 219
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->g(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 220
    .line 221
    .line 222
    move-result v0

    .line 223
    neg-int v0, v0

    .line 224
    if-ge p2, v0, :cond_c

    .line 225
    .line 226
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->g(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 227
    .line 228
    .line 229
    move-result p2

    .line 230
    neg-int p2, p2

    .line 231
    invoke-static {p3, p2}, Lcom/anagh/openliquid/internal/appslibrary/s;->i(Lcom/anagh/openliquid/internal/appslibrary/s;I)V

    .line 232
    .line 233
    .line 234
    goto :goto_5

    .line 235
    :cond_9
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->a(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    if-ne p1, v0, :cond_a

    .line 240
    .line 241
    invoke-static {p3, p2}, Lcom/anagh/openliquid/internal/appslibrary/s;->i(Lcom/anagh/openliquid/internal/appslibrary/s;I)V

    .line 242
    .line 243
    .line 244
    goto :goto_4

    .line 245
    :cond_a
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->d(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 246
    .line 247
    .line 248
    move-result v0

    .line 249
    add-int/2addr v0, p2

    .line 250
    invoke-static {p3, v0}, Lcom/anagh/openliquid/internal/appslibrary/s;->i(Lcom/anagh/openliquid/internal/appslibrary/s;I)V

    .line 251
    .line 252
    .line 253
    :goto_4
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->d(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 254
    .line 255
    .line 256
    move-result p2

    .line 257
    if-gez p2, :cond_b

    .line 258
    .line 259
    invoke-static {p3, v1}, Lcom/anagh/openliquid/internal/appslibrary/s;->i(Lcom/anagh/openliquid/internal/appslibrary/s;I)V

    .line 260
    .line 261
    .line 262
    goto :goto_5

    .line 263
    :cond_b
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->d(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 264
    .line 265
    .line 266
    move-result p2

    .line 267
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->g(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 268
    .line 269
    .line 270
    move-result v0

    .line 271
    if-le p2, v0, :cond_c

    .line 272
    .line 273
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->g(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 274
    .line 275
    .line 276
    move-result p2

    .line 277
    invoke-static {p3, p2}, Lcom/anagh/openliquid/internal/appslibrary/s;->i(Lcom/anagh/openliquid/internal/appslibrary/s;I)V

    .line 278
    .line 279
    .line 280
    :cond_c
    :goto_5
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->d(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 281
    .line 282
    .line 283
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->b(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 284
    .line 285
    .line 286
    move-result-object p2

    .line 287
    if-ne p1, p2, :cond_d

    .line 288
    .line 289
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->b(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 290
    .line 291
    .line 292
    move-result-object p1

    .line 293
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->h(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 294
    .line 295
    .line 296
    move-result p2

    .line 297
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->c(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 298
    .line 299
    .line 300
    move-result v0

    .line 301
    invoke-virtual {p1, v1, v1, p2, v0}, Landroid/view/View;->layout(IIII)V

    .line 302
    .line 303
    .line 304
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->a(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 305
    .line 306
    .line 307
    move-result-object p1

    .line 308
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->d(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 309
    .line 310
    .line 311
    move-result p2

    .line 312
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->d(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 313
    .line 314
    .line 315
    move-result v0

    .line 316
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->h(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 317
    .line 318
    .line 319
    move-result v2

    .line 320
    add-int/2addr v2, v0

    .line 321
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->c(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 322
    .line 323
    .line 324
    move-result v0

    .line 325
    invoke-virtual {p1, p2, v1, v2, v0}, Landroid/view/View;->layout(IIII)V

    .line 326
    .line 327
    .line 328
    :cond_d
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->d(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 329
    .line 330
    .line 331
    return-void

    .line 332
    nop

    .line 333
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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

.method public final j(Landroid/view/View;FF)V
    .locals 9

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x6

    .line 7
    const/4 v1, 0x3

    .line 8
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    cmpg-float v4, p3, v3

    .line 14
    .line 15
    if-gez v4, :cond_2

    .line 16
    .line 17
    iget-boolean p2, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->b:Z

    .line 18
    .line 19
    if-eqz p2, :cond_1

    .line 20
    .line 21
    :cond_0
    :goto_0
    const/4 v0, 0x3

    .line 22
    goto/16 :goto_2

    .line 23
    .line 24
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    iget p3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->C:I

    .line 35
    .line 36
    if-le p2, p3, :cond_0

    .line 37
    .line 38
    goto/16 :goto_2

    .line 39
    .line 40
    :cond_2
    iget-boolean v4, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->G:Z

    .line 41
    .line 42
    if-eqz v4, :cond_7

    .line 43
    .line 44
    invoke-virtual {v2, p1, p3}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->C(Landroid/view/View;F)Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_7

    .line 49
    .line 50
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    cmpg-float p2, p2, v3

    .line 59
    .line 60
    if-gez p2, :cond_3

    .line 61
    .line 62
    const/high16 p2, 0x43fa0000    # 500.0f

    .line 63
    .line 64
    cmpl-float p2, p3, p2

    .line 65
    .line 66
    if-gtz p2, :cond_4

    .line 67
    .line 68
    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 69
    .line 70
    .line 71
    move-result p2

    .line 72
    iget p3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->Q:I

    .line 73
    .line 74
    invoke-virtual {v2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->x()I

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    add-int/2addr v3, p3

    .line 79
    div-int/lit8 v3, v3, 0x2

    .line 80
    .line 81
    if-le p2, v3, :cond_5

    .line 82
    .line 83
    :cond_4
    const/4 v0, 0x5

    .line 84
    goto/16 :goto_2

    .line 85
    .line 86
    :cond_5
    iget-boolean p2, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->b:Z

    .line 87
    .line 88
    if-eqz p2, :cond_6

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_6
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 92
    .line 93
    .line 94
    move-result p2

    .line 95
    invoke-virtual {v2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->x()I

    .line 96
    .line 97
    .line 98
    move-result p3

    .line 99
    sub-int/2addr p2, p3

    .line 100
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 101
    .line 102
    .line 103
    move-result p2

    .line 104
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 105
    .line 106
    .line 107
    move-result p3

    .line 108
    iget v3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->C:I

    .line 109
    .line 110
    sub-int/2addr p3, v3

    .line 111
    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    .line 112
    .line 113
    .line 114
    move-result p3

    .line 115
    if-ge p2, p3, :cond_f

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_7
    const/4 v4, 0x4

    .line 119
    cmpl-float v3, p3, v3

    .line 120
    .line 121
    if-eqz v3, :cond_b

    .line 122
    .line 123
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 124
    .line 125
    .line 126
    move-result p2

    .line 127
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 128
    .line 129
    .line 130
    move-result p3

    .line 131
    cmpl-float p2, p2, p3

    .line 132
    .line 133
    if-lez p2, :cond_8

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_8
    iget-boolean p2, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->b:Z

    .line 137
    .line 138
    if-eqz p2, :cond_a

    .line 139
    .line 140
    :cond_9
    const/4 v0, 0x4

    .line 141
    goto :goto_2

    .line 142
    :cond_a
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 143
    .line 144
    .line 145
    move-result p2

    .line 146
    iget p3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->C:I

    .line 147
    .line 148
    sub-int p3, p2, p3

    .line 149
    .line 150
    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    .line 151
    .line 152
    .line 153
    move-result p3

    .line 154
    iget v1, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->E:I

    .line 155
    .line 156
    sub-int/2addr p2, v1

    .line 157
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 158
    .line 159
    .line 160
    move-result p2

    .line 161
    if-ge p3, p2, :cond_9

    .line 162
    .line 163
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 164
    .line 165
    .line 166
    goto :goto_2

    .line 167
    :cond_b
    :goto_1
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 168
    .line 169
    .line 170
    move-result p2

    .line 171
    iget-boolean p3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->b:Z

    .line 172
    .line 173
    if-eqz p3, :cond_c

    .line 174
    .line 175
    iget p3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->B:I

    .line 176
    .line 177
    sub-int p3, p2, p3

    .line 178
    .line 179
    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    .line 180
    .line 181
    .line 182
    move-result p3

    .line 183
    iget v0, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->E:I

    .line 184
    .line 185
    sub-int/2addr p2, v0

    .line 186
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 187
    .line 188
    .line 189
    move-result p2

    .line 190
    if-ge p3, p2, :cond_9

    .line 191
    .line 192
    goto/16 :goto_0

    .line 193
    .line 194
    :cond_c
    iget p3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->C:I

    .line 195
    .line 196
    if-ge p2, p3, :cond_e

    .line 197
    .line 198
    iget p3, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->E:I

    .line 199
    .line 200
    sub-int p3, p2, p3

    .line 201
    .line 202
    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    .line 203
    .line 204
    .line 205
    move-result p3

    .line 206
    if-ge p2, p3, :cond_d

    .line 207
    .line 208
    goto/16 :goto_0

    .line 209
    .line 210
    :cond_d
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 211
    .line 212
    .line 213
    goto :goto_2

    .line 214
    :cond_e
    sub-int p3, p2, p3

    .line 215
    .line 216
    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    .line 217
    .line 218
    .line 219
    move-result p3

    .line 220
    iget v1, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->E:I

    .line 221
    .line 222
    sub-int/2addr p2, v1

    .line 223
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 224
    .line 225
    .line 226
    move-result p2

    .line 227
    if-ge p3, p2, :cond_9

    .line 228
    .line 229
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 230
    .line 231
    .line 232
    :cond_f
    :goto_2
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 233
    .line 234
    .line 235
    const/4 p2, 0x1

    .line 236
    invoke-virtual {v2, v0, p1, p2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->D(ILandroid/view/View;Z)V

    .line 237
    .line 238
    .line 239
    return-void

    .line 240
    :pswitch_0
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    iget-object p3, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->b:Ljava/lang/Object;

    .line 244
    .line 245
    check-cast p3, Lcom/anagh/openliquid/internal/appslibrary/s;

    .line 246
    .line 247
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->isLayoutRtlSupport()Z

    .line 248
    .line 249
    .line 250
    move-result v0

    .line 251
    const-wide v1, 0x3fe6666666666666L    # 0.7

    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    const-wide v3, 0x3fd3333333333333L    # 0.3

    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    const/4 v5, 0x0

    .line 262
    if-eqz v0, :cond_14

    .line 263
    .line 264
    cmpl-float v0, p2, v5

    .line 265
    .line 266
    if-lez v0, :cond_10

    .line 267
    .line 268
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->closeLeftPage()V

    .line 269
    .line 270
    .line 271
    goto/16 :goto_3

    .line 272
    .line 273
    :cond_10
    cmpg-float p2, p2, v5

    .line 274
    .line 275
    if-gez p2, :cond_11

    .line 276
    .line 277
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->openLeftPage()V

    .line 278
    .line 279
    .line 280
    goto/16 :goto_3

    .line 281
    .line 282
    :cond_11
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->f(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 283
    .line 284
    .line 285
    move-result-object p2

    .line 286
    if-ne p1, p2, :cond_12

    .line 287
    .line 288
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->e(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 289
    .line 290
    .line 291
    move-result p2

    .line 292
    int-to-double v5, p2

    .line 293
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->g(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 294
    .line 295
    .line 296
    move-result p2

    .line 297
    int-to-double v7, p2

    .line 298
    mul-double v7, v7, v3

    .line 299
    .line 300
    cmpl-double p2, v5, v7

    .line 301
    .line 302
    if-lez p2, :cond_12

    .line 303
    .line 304
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->closeLeftPage()V

    .line 305
    .line 306
    .line 307
    goto/16 :goto_3

    .line 308
    .line 309
    :cond_12
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->b(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 310
    .line 311
    .line 312
    move-result-object p2

    .line 313
    if-ne p1, p2, :cond_13

    .line 314
    .line 315
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->e(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 316
    .line 317
    .line 318
    move-result p1

    .line 319
    int-to-double p1, p1

    .line 320
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->g(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 321
    .line 322
    .line 323
    move-result v0

    .line 324
    int-to-double v3, v0

    .line 325
    mul-double v3, v3, v1

    .line 326
    .line 327
    cmpl-double v0, p1, v3

    .line 328
    .line 329
    if-lez v0, :cond_13

    .line 330
    .line 331
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->closeLeftPage()V

    .line 332
    .line 333
    .line 334
    goto :goto_3

    .line 335
    :cond_13
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->openLeftPage()V

    .line 336
    .line 337
    .line 338
    goto :goto_3

    .line 339
    :cond_14
    cmpg-float v0, p2, v5

    .line 340
    .line 341
    if-gez v0, :cond_15

    .line 342
    .line 343
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->closeLeftPage()V

    .line 344
    .line 345
    .line 346
    goto :goto_3

    .line 347
    :cond_15
    cmpl-float p2, p2, v5

    .line 348
    .line 349
    if-lez p2, :cond_16

    .line 350
    .line 351
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->openLeftPage()V

    .line 352
    .line 353
    .line 354
    goto :goto_3

    .line 355
    :cond_16
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->f(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 356
    .line 357
    .line 358
    move-result-object p2

    .line 359
    if-ne p1, p2, :cond_17

    .line 360
    .line 361
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->e(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 362
    .line 363
    .line 364
    move-result p2

    .line 365
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 366
    .line 367
    .line 368
    move-result p2

    .line 369
    int-to-double v5, p2

    .line 370
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->g(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 371
    .line 372
    .line 373
    move-result p2

    .line 374
    int-to-double v7, p2

    .line 375
    mul-double v7, v7, v1

    .line 376
    .line 377
    cmpg-double p2, v5, v7

    .line 378
    .line 379
    if-gez p2, :cond_17

    .line 380
    .line 381
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->closeLeftPage()V

    .line 382
    .line 383
    .line 384
    goto :goto_3

    .line 385
    :cond_17
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->b(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 386
    .line 387
    .line 388
    move-result-object p2

    .line 389
    if-ne p1, p2, :cond_18

    .line 390
    .line 391
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->e(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 392
    .line 393
    .line 394
    move-result p1

    .line 395
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 396
    .line 397
    .line 398
    move-result p1

    .line 399
    int-to-double p1, p1

    .line 400
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->g(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 401
    .line 402
    .line 403
    move-result v0

    .line 404
    int-to-double v0, v0

    .line 405
    mul-double v0, v0, v3

    .line 406
    .line 407
    cmpg-double v2, p1, v0

    .line 408
    .line 409
    if-gez v2, :cond_18

    .line 410
    .line 411
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->closeLeftPage()V

    .line 412
    .line 413
    .line 414
    goto :goto_3

    .line 415
    :cond_18
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->openLeftPage()V

    .line 416
    .line 417
    .line 418
    :goto_3
    return-void

    .line 419
    :pswitch_1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    iget-object p3, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->b:Ljava/lang/Object;

    .line 423
    .line 424
    check-cast p3, Lcom/anagh/openliquid/internal/appslibrary/s;

    .line 425
    .line 426
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->isLayoutRtlSupport()Z

    .line 427
    .line 428
    .line 429
    move-result v0

    .line 430
    const-wide v1, 0x3fd3333333333333L    # 0.3

    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    const-wide v3, 0x3fe6666666666666L    # 0.7

    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    const/4 v5, 0x0

    .line 441
    if-eqz v0, :cond_1d

    .line 442
    .line 443
    cmpg-float v0, p2, v5

    .line 444
    .line 445
    if-gez v0, :cond_19

    .line 446
    .line 447
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->closeAppsLibrary()V

    .line 448
    .line 449
    .line 450
    goto/16 :goto_4

    .line 451
    .line 452
    :cond_19
    cmpl-float p2, p2, v5

    .line 453
    .line 454
    if-lez p2, :cond_1a

    .line 455
    .line 456
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->openAppsLibrary()V

    .line 457
    .line 458
    .line 459
    goto/16 :goto_4

    .line 460
    .line 461
    :cond_1a
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->a(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 462
    .line 463
    .line 464
    move-result-object p2

    .line 465
    if-ne p1, p2, :cond_1b

    .line 466
    .line 467
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->d(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 468
    .line 469
    .line 470
    move-result p2

    .line 471
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 472
    .line 473
    .line 474
    move-result p2

    .line 475
    int-to-double v5, p2

    .line 476
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->g(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 477
    .line 478
    .line 479
    move-result p2

    .line 480
    int-to-double v7, p2

    .line 481
    mul-double v7, v7, v3

    .line 482
    .line 483
    cmpg-double p2, v5, v7

    .line 484
    .line 485
    if-gez p2, :cond_1b

    .line 486
    .line 487
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->closeAppsLibrary()V

    .line 488
    .line 489
    .line 490
    goto/16 :goto_4

    .line 491
    .line 492
    :cond_1b
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->b(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 493
    .line 494
    .line 495
    move-result-object p2

    .line 496
    if-ne p1, p2, :cond_1c

    .line 497
    .line 498
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->d(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 499
    .line 500
    .line 501
    move-result p1

    .line 502
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 503
    .line 504
    .line 505
    move-result p1

    .line 506
    int-to-double p1, p1

    .line 507
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->g(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 508
    .line 509
    .line 510
    move-result v0

    .line 511
    int-to-double v3, v0

    .line 512
    mul-double v3, v3, v1

    .line 513
    .line 514
    cmpg-double v0, p1, v3

    .line 515
    .line 516
    if-gez v0, :cond_1c

    .line 517
    .line 518
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->closeAppsLibrary()V

    .line 519
    .line 520
    .line 521
    goto :goto_4

    .line 522
    :cond_1c
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->openAppsLibrary()V

    .line 523
    .line 524
    .line 525
    goto :goto_4

    .line 526
    :cond_1d
    cmpl-float v0, p2, v5

    .line 527
    .line 528
    if-lez v0, :cond_1e

    .line 529
    .line 530
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->closeAppsLibrary()V

    .line 531
    .line 532
    .line 533
    goto :goto_4

    .line 534
    :cond_1e
    cmpg-float p2, p2, v5

    .line 535
    .line 536
    if-gez p2, :cond_1f

    .line 537
    .line 538
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->openAppsLibrary()V

    .line 539
    .line 540
    .line 541
    goto :goto_4

    .line 542
    :cond_1f
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->a(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 543
    .line 544
    .line 545
    move-result-object p2

    .line 546
    if-ne p1, p2, :cond_20

    .line 547
    .line 548
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->d(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 549
    .line 550
    .line 551
    move-result p2

    .line 552
    int-to-double v5, p2

    .line 553
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->g(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 554
    .line 555
    .line 556
    move-result p2

    .line 557
    int-to-double v7, p2

    .line 558
    mul-double v7, v7, v1

    .line 559
    .line 560
    cmpl-double p2, v5, v7

    .line 561
    .line 562
    if-lez p2, :cond_20

    .line 563
    .line 564
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->closeAppsLibrary()V

    .line 565
    .line 566
    .line 567
    goto :goto_4

    .line 568
    :cond_20
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->b(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 569
    .line 570
    .line 571
    move-result-object p2

    .line 572
    if-ne p1, p2, :cond_21

    .line 573
    .line 574
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->d(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 575
    .line 576
    .line 577
    move-result p1

    .line 578
    int-to-double p1, p1

    .line 579
    invoke-static {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->g(Lcom/anagh/openliquid/internal/appslibrary/s;)I

    .line 580
    .line 581
    .line 582
    move-result v0

    .line 583
    int-to-double v0, v0

    .line 584
    mul-double v0, v0, v3

    .line 585
    .line 586
    cmpl-double v2, p1, v0

    .line 587
    .line 588
    if-lez v2, :cond_21

    .line 589
    .line 590
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->closeAppsLibrary()V

    .line 591
    .line 592
    .line 593
    goto :goto_4

    .line 594
    :cond_21
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/appslibrary/s;->openAppsLibrary()V

    .line 595
    .line 596
    .line 597
    :goto_4
    return-void

    .line 598
    nop

    .line 599
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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

.method public final k(ILandroid/view/View;)Z
    .locals 4

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 9
    .line 10
    iget v1, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->J:I

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    iget-boolean v3, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->X:Z

    .line 17
    .line 18
    if-eqz v3, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    const/4 v3, 0x3

    .line 22
    if-ne v1, v3, :cond_3

    .line 23
    .line 24
    iget v1, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->V:I

    .line 25
    .line 26
    if-ne v1, p1, :cond_3

    .line 27
    .line 28
    iget-object p1, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->S:Ljava/lang/ref/WeakReference;

    .line 29
    .line 30
    if-eqz p1, :cond_2

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Landroid/view/View;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    const/4 p1, 0x0

    .line 40
    :goto_0
    if-eqz p1, :cond_3

    .line 41
    .line 42
    const/4 v1, -0x1

    .line 43
    invoke-virtual {p1, v1}, Landroid/view/View;->canScrollVertically(I)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_3

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 51
    .line 52
    .line 53
    iget-object p1, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->R:Ljava/lang/ref/WeakReference;

    .line 54
    .line 55
    if-eqz p1, :cond_4

    .line 56
    .line 57
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-ne p1, p2, :cond_4

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_4
    :goto_1
    const/4 v2, 0x0

    .line 65
    :goto_2
    return v2

    .line 66
    :pswitch_0
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    iget-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->b:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast p1, Lcom/anagh/openliquid/internal/appslibrary/s;

    .line 72
    .line 73
    invoke-static {p1}, Lcom/anagh/openliquid/internal/appslibrary/s;->f(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    if-ne p2, v0, :cond_6

    .line 78
    .line 79
    invoke-static {p1}, Lcom/anagh/openliquid/internal/appslibrary/s;->f(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    instance-of p2, p2, Lo3/d;

    .line 84
    .line 85
    if-eqz p2, :cond_6

    .line 86
    .line 87
    invoke-static {p1}, Lcom/anagh/openliquid/internal/appslibrary/s;->f(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    check-cast p1, Lo3/d;

    .line 92
    .line 93
    iget-object p1, p1, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 94
    .line 95
    if-eqz p1, :cond_5

    .line 96
    .line 97
    invoke-virtual {p1}, LA3/f;->getPanelState()LA3/e;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    sget-object p2, LA3/e;->k:LA3/e;

    .line 102
    .line 103
    if-ne p1, p2, :cond_5

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_5
    const/4 p1, 0x1

    .line 107
    goto :goto_4

    .line 108
    :cond_6
    :goto_3
    const/4 p1, 0x0

    .line 109
    :goto_4
    return p1

    .line 110
    :pswitch_1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/o;->b:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast p1, Lcom/anagh/openliquid/internal/appslibrary/s;

    .line 113
    .line 114
    invoke-static {p1}, Lcom/anagh/openliquid/internal/appslibrary/s;->a(Lcom/anagh/openliquid/internal/appslibrary/s;)Landroid/view/View;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    if-ne p2, p1, :cond_7

    .line 119
    .line 120
    const/4 p1, 0x1

    .line 121
    goto :goto_5

    .line 122
    :cond_7
    const/4 p1, 0x0

    .line 123
    :goto_5
    return p1

    .line 124
    nop

    .line 125
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
