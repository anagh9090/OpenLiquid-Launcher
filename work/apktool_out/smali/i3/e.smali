.class public final Li3/e;
.super Lr0/D;
.source "SourceFile"


# instance fields
.field public final n:Lcom/anagh/openliquid/internal/Launcher;

.field public final o:Ljava/util/ArrayList;

.field public p:Ljava/lang/String;

.field public q:Lcom/anagh/openliquid/internal/appslibrary/h;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/Launcher;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lr0/D;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Li3/e;->o:Ljava/util/ArrayList;

    .line 10
    .line 11
    iput-object p1, p0, Li3/e;->n:Lcom/anagh/openliquid/internal/Launcher;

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


# virtual methods
.method public final c()I
    .locals 1

    .line 1
    iget-object v0, p0, Li3/e;->o:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    add-int/lit8 v0, v0, 0x1

    .line 10
    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0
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

.method public final e(I)I
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return p1

    .line 5
    :cond_0
    const/4 p1, 0x1

    .line 6
    return p1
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

.method public final j(Lr0/e0;I)V
    .locals 3

    .line 1
    instance-of v0, p1, Li3/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Li3/c;

    .line 6
    .line 7
    iget-object p2, p1, Li3/c;->E:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 8
    .line 9
    iget-object v0, p0, Li3/e;->p:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 12
    .line 13
    .line 14
    new-instance p2, LC3/b;

    .line 15
    .line 16
    const/16 v0, 0xc

    .line 17
    .line 18
    invoke-direct {p2, v0, p0}, LC3/b;-><init>(ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p1, Lr0/e0;->k:Landroid/view/View;

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    instance-of v0, p1, Li3/d;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    check-cast p1, Li3/d;

    .line 32
    .line 33
    iget-object v0, p1, Li3/d;->E:Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 34
    .line 35
    iget-object v1, p0, Li3/e;->o:Ljava/util/ArrayList;

    .line 36
    .line 37
    add-int/lit8 p2, p2, -0x1

    .line 38
    .line 39
    invoke-virtual {v1, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/BubbleTextView;->setTag(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p1, Li3/d;->E:Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 47
    .line 48
    invoke-virtual {v1, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    check-cast p2, Lcom/anagh/openliquid/internal/c;

    .line 53
    .line 54
    invoke-virtual {v0, p2}, Lcom/anagh/openliquid/internal/BubbleTextView;->k0(Lcom/anagh/openliquid/internal/c;)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p1, Li3/d;->E:Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 58
    .line 59
    iget-object p2, p0, Li3/e;->n:Lcom/anagh/openliquid/internal/Launcher;

    .line 60
    .line 61
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    new-instance v0, LC3/b;

    .line 65
    .line 66
    const/16 v1, 0xd

    .line 67
    .line 68
    invoke-direct {v0, v1, p2}, LC3/b;-><init>(ILjava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 72
    .line 73
    .line 74
    :cond_1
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

.method public final l(Landroid/view/ViewGroup;I)Lr0/e0;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    const p2, 0x7f0d003a

    .line 5
    .line 6
    .line 7
    invoke-static {p1, p2, p1, v0}, Lcom/google/android/gms/internal/ads/Up;->g(Landroid/view/ViewGroup;ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    new-instance p2, Li3/c;

    .line 12
    .line 13
    invoke-direct {p2, p1}, Lr0/e0;-><init>(Landroid/view/View;)V

    .line 14
    .line 15
    .line 16
    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 17
    .line 18
    iput-object p1, p2, Li3/c;->E:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 19
    .line 20
    return-object p2

    .line 21
    :cond_0
    const/4 v1, 0x1

    .line 22
    if-ne p2, v1, :cond_2

    .line 23
    .line 24
    const p2, 0x7f0d003b

    .line 25
    .line 26
    .line 27
    invoke-static {p1, p2, p1, v0}, Lcom/google/android/gms/internal/ads/Up;->g(Landroid/view/ViewGroup;ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    new-instance p2, Li3/d;

    .line 32
    .line 33
    invoke-direct {p2, p1}, Lr0/e0;-><init>(Landroid/view/View;)V

    .line 34
    .line 35
    .line 36
    instance-of v0, p1, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    check-cast p1, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 41
    .line 42
    iput-object p1, p2, Li3/d;->E:Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 43
    .line 44
    :cond_1
    return-object p2

    .line 45
    :cond_2
    new-instance p1, Ljava/lang/RuntimeException;

    .line 46
    .line 47
    const-string v0, "No match for "

    .line 48
    .line 49
    const-string v1, "."

    .line 50
    .line 51
    invoke-static {p2, v0, v1}, Lk0/a;->n(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p1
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
