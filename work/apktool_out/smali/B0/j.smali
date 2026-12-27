.class public final LB0/j;
.super LB0/o;
.source "SourceFile"


# static fields
.field public static final H:[Ljava/lang/String;


# instance fields
.field public final G:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "android:visibility:visibility"

    .line 2
    .line 3
    const-string v1, "android:visibility:parent"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, LB0/j;->H:[Ljava/lang/String;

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

.method public constructor <init>()V
    .locals 1

    .line 3
    invoke-direct {p0}, LB0/o;-><init>()V

    const/4 v0, 0x3

    .line 4
    iput v0, p0, LB0/j;->G:I

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, LB0/j;-><init>()V

    .line 2
    iput p1, p0, LB0/j;->G:I

    return-void
.end method

.method public static K(LB0/v;)V
    .locals 3

    .line 1
    iget-object v0, p0, LB0/v;->b:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, LB0/v;->a:Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v2, "android:visibility:visibility"

    .line 14
    .line 15
    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, LB0/v;->b:Landroid/view/View;

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v2, "android:visibility:parent"

    .line 25
    .line 26
    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x2

    .line 30
    new-array v0, v0, [I

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 33
    .line 34
    .line 35
    const-string p0, "android:visibility:screenLocation"

    .line 36
    .line 37
    invoke-virtual {v1, p0, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    return-void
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
.end method

.method public static M(LB0/v;LB0/v;)LB0/D;
    .locals 8

    .line 1
    new-instance v0, LB0/D;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-boolean v1, v0, LB0/D;->a:Z

    .line 8
    .line 9
    iput-boolean v1, v0, LB0/D;->b:Z

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, -0x1

    .line 13
    const-string v4, "android:visibility:parent"

    .line 14
    .line 15
    const-string v5, "android:visibility:visibility"

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    iget-object v6, p0, LB0/v;->a:Ljava/util/HashMap;

    .line 20
    .line 21
    invoke-virtual {v6, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v7

    .line 25
    if-eqz v7, :cond_0

    .line 26
    .line 27
    invoke-virtual {v6, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v7

    .line 31
    check-cast v7, Ljava/lang/Integer;

    .line 32
    .line 33
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 34
    .line 35
    .line 36
    move-result v7

    .line 37
    iput v7, v0, LB0/D;->c:I

    .line 38
    .line 39
    invoke-virtual {v6, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    check-cast v6, Landroid/view/ViewGroup;

    .line 44
    .line 45
    iput-object v6, v0, LB0/D;->e:Landroid/view/ViewGroup;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    iput v3, v0, LB0/D;->c:I

    .line 49
    .line 50
    iput-object v2, v0, LB0/D;->e:Landroid/view/ViewGroup;

    .line 51
    .line 52
    :goto_0
    if-eqz p1, :cond_1

    .line 53
    .line 54
    iget-object v6, p1, LB0/v;->a:Ljava/util/HashMap;

    .line 55
    .line 56
    invoke-virtual {v6, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    if-eqz v7, :cond_1

    .line 61
    .line 62
    invoke-virtual {v6, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    check-cast v2, Ljava/lang/Integer;

    .line 67
    .line 68
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    iput v2, v0, LB0/D;->d:I

    .line 73
    .line 74
    invoke-virtual {v6, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    check-cast v2, Landroid/view/ViewGroup;

    .line 79
    .line 80
    iput-object v2, v0, LB0/D;->f:Landroid/view/ViewGroup;

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_1
    iput v3, v0, LB0/D;->d:I

    .line 84
    .line 85
    iput-object v2, v0, LB0/D;->f:Landroid/view/ViewGroup;

    .line 86
    .line 87
    :goto_1
    const/4 v2, 0x1

    .line 88
    if-eqz p0, :cond_6

    .line 89
    .line 90
    if-eqz p1, :cond_6

    .line 91
    .line 92
    iget p0, v0, LB0/D;->c:I

    .line 93
    .line 94
    iget p1, v0, LB0/D;->d:I

    .line 95
    .line 96
    if-ne p0, p1, :cond_2

    .line 97
    .line 98
    iget-object v3, v0, LB0/D;->e:Landroid/view/ViewGroup;

    .line 99
    .line 100
    iget-object v4, v0, LB0/D;->f:Landroid/view/ViewGroup;

    .line 101
    .line 102
    if-ne v3, v4, :cond_2

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_2
    if-eq p0, p1, :cond_4

    .line 106
    .line 107
    if-nez p0, :cond_3

    .line 108
    .line 109
    iput-boolean v1, v0, LB0/D;->b:Z

    .line 110
    .line 111
    iput-boolean v2, v0, LB0/D;->a:Z

    .line 112
    .line 113
    return-object v0

    .line 114
    :cond_3
    if-nez p1, :cond_8

    .line 115
    .line 116
    iput-boolean v2, v0, LB0/D;->b:Z

    .line 117
    .line 118
    iput-boolean v2, v0, LB0/D;->a:Z

    .line 119
    .line 120
    return-object v0

    .line 121
    :cond_4
    iget-object p0, v0, LB0/D;->f:Landroid/view/ViewGroup;

    .line 122
    .line 123
    if-nez p0, :cond_5

    .line 124
    .line 125
    iput-boolean v1, v0, LB0/D;->b:Z

    .line 126
    .line 127
    iput-boolean v2, v0, LB0/D;->a:Z

    .line 128
    .line 129
    return-object v0

    .line 130
    :cond_5
    iget-object p0, v0, LB0/D;->e:Landroid/view/ViewGroup;

    .line 131
    .line 132
    if-nez p0, :cond_8

    .line 133
    .line 134
    iput-boolean v2, v0, LB0/D;->b:Z

    .line 135
    .line 136
    iput-boolean v2, v0, LB0/D;->a:Z

    .line 137
    .line 138
    return-object v0

    .line 139
    :cond_6
    if-nez p0, :cond_7

    .line 140
    .line 141
    iget p0, v0, LB0/D;->d:I

    .line 142
    .line 143
    if-nez p0, :cond_7

    .line 144
    .line 145
    iput-boolean v2, v0, LB0/D;->b:Z

    .line 146
    .line 147
    iput-boolean v2, v0, LB0/D;->a:Z

    .line 148
    .line 149
    return-object v0

    .line 150
    :cond_7
    if-nez p1, :cond_8

    .line 151
    .line 152
    iget p0, v0, LB0/D;->c:I

    .line 153
    .line 154
    if-nez p0, :cond_8

    .line 155
    .line 156
    iput-boolean v1, v0, LB0/D;->b:Z

    .line 157
    .line 158
    iput-boolean v2, v0, LB0/D;->a:Z

    .line 159
    .line 160
    :cond_8
    :goto_2
    return-object v0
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
.method public final L(Landroid/view/View;FF)Landroid/animation/ObjectAnimator;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v1, p2, p3

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return-object p1

    .line 8
    :cond_0
    sget-object v1, LB0/w;->a:LB0/x;

    .line 9
    .line 10
    invoke-virtual {v1, p1, p2}, LB0/x;->b0(Landroid/view/View;F)V

    .line 11
    .line 12
    .line 13
    sget-object p2, LB0/w;->b:LB0/c;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    new-array v1, v1, [F

    .line 17
    .line 18
    aput p3, v1, v0

    .line 19
    .line 20
    invoke-static {p1, p2, v1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    new-instance p3, LB0/i;

    .line 25
    .line 26
    invoke-direct {p3, p1}, LB0/i;-><init>(Landroid/view/View;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, p3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 30
    .line 31
    .line 32
    new-instance p3, LB0/h;

    .line 33
    .line 34
    invoke-direct {p3, v0, p1}, LB0/h;-><init>(ILjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, p3}, LB0/o;->a(LB0/n;)V

    .line 38
    .line 39
    .line 40
    return-object p2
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

.method public final d(LB0/v;)V
    .locals 0

    .line 1
    invoke-static {p1}, LB0/j;->K(LB0/v;)V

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

.method public final h(LB0/v;)V
    .locals 2

    .line 1
    invoke-static {p1}, LB0/j;->K(LB0/v;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, LB0/v;->a:Ljava/util/HashMap;

    .line 5
    .line 6
    sget-object v1, LB0/w;->a:LB0/x;

    .line 7
    .line 8
    iget-object p1, p1, LB0/v;->b:Landroid/view/View;

    .line 9
    .line 10
    invoke-virtual {v1, p1}, LB0/x;->a0(Landroid/view/View;)F

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string v1, "android:fade:transitionAlpha"

    .line 19
    .line 20
    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    return-void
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

.method public final n(Landroid/view/ViewGroup;LB0/v;LB0/v;)Landroid/animation/Animator;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    iget v4, v0, LB0/j;->G:I

    .line 10
    .line 11
    invoke-static/range {p2 .. p3}, LB0/j;->M(LB0/v;LB0/v;)LB0/D;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    iget-boolean v6, v5, LB0/D;->a:Z

    .line 16
    .line 17
    if-eqz v6, :cond_0

    .line 18
    .line 19
    iget-object v6, v5, LB0/D;->e:Landroid/view/ViewGroup;

    .line 20
    .line 21
    if-nez v6, :cond_1

    .line 22
    .line 23
    iget-object v6, v5, LB0/D;->f:Landroid/view/ViewGroup;

    .line 24
    .line 25
    if-eqz v6, :cond_0

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    :goto_0
    move-object v3, v0

    .line 29
    const/16 v16, 0x0

    .line 30
    .line 31
    goto/16 :goto_15

    .line 32
    .line 33
    :cond_1
    :goto_1
    iget-boolean v6, v5, LB0/D;->b:Z

    .line 34
    .line 35
    const-string v8, "android:fade:transitionAlpha"

    .line 36
    .line 37
    const/4 v9, 0x0

    .line 38
    const/high16 v10, 0x3f800000    # 1.0f

    .line 39
    .line 40
    const/4 v11, 0x0

    .line 41
    const/4 v12, 0x1

    .line 42
    if-eqz v6, :cond_6

    .line 43
    .line 44
    and-int/lit8 v1, v4, 0x1

    .line 45
    .line 46
    if-ne v1, v12, :cond_0

    .line 47
    .line 48
    if-nez v3, :cond_2

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    iget-object v1, v3, LB0/v;->b:Landroid/view/View;

    .line 52
    .line 53
    if-nez v2, :cond_3

    .line 54
    .line 55
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    check-cast v3, Landroid/view/View;

    .line 60
    .line 61
    invoke-virtual {v0, v3, v11}, LB0/o;->r(Landroid/view/View;Z)LB0/v;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    invoke-virtual {v0, v3, v11}, LB0/o;->u(Landroid/view/View;Z)LB0/v;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-static {v4, v3}, LB0/j;->M(LB0/v;LB0/v;)LB0/D;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    iget-boolean v3, v3, LB0/D;->a:Z

    .line 74
    .line 75
    if-eqz v3, :cond_3

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_3
    if-eqz v2, :cond_4

    .line 79
    .line 80
    iget-object v2, v2, LB0/v;->a:Ljava/util/HashMap;

    .line 81
    .line 82
    invoke-virtual {v2, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    check-cast v2, Ljava/lang/Float;

    .line 87
    .line 88
    if-eqz v2, :cond_4

    .line 89
    .line 90
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    goto :goto_2

    .line 95
    :cond_4
    const/4 v2, 0x0

    .line 96
    :goto_2
    cmpl-float v3, v2, v10

    .line 97
    .line 98
    if-nez v3, :cond_5

    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_5
    move v9, v2

    .line 102
    :goto_3
    invoke-virtual {v0, v1, v9, v10}, LB0/j;->L(Landroid/view/View;FF)Landroid/animation/ObjectAnimator;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    return-object v1

    .line 107
    :cond_6
    iget v5, v5, LB0/D;->d:I

    .line 108
    .line 109
    const/4 v6, 0x2

    .line 110
    and-int/2addr v4, v6

    .line 111
    if-eq v4, v6, :cond_7

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_7
    if-nez v2, :cond_8

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_8
    if-eqz v3, :cond_9

    .line 118
    .line 119
    iget-object v3, v3, LB0/v;->b:Landroid/view/View;

    .line 120
    .line 121
    goto :goto_4

    .line 122
    :cond_9
    const/4 v3, 0x0

    .line 123
    :goto_4
    iget-object v4, v2, LB0/v;->b:Landroid/view/View;

    .line 124
    .line 125
    const v13, 0x7f0a037d

    .line 126
    .line 127
    .line 128
    invoke-virtual {v4, v13}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v14

    .line 132
    check-cast v14, Landroid/view/View;

    .line 133
    .line 134
    if-eqz v14, :cond_a

    .line 135
    .line 136
    move/from16 v23, v5

    .line 137
    .line 138
    move-object/from16 v19, v8

    .line 139
    .line 140
    const/4 v7, 0x0

    .line 141
    const/16 v16, 0x0

    .line 142
    .line 143
    const/16 v17, 0x0

    .line 144
    .line 145
    const/16 v18, 0x1

    .line 146
    .line 147
    goto/16 :goto_10

    .line 148
    .line 149
    :cond_a
    if-eqz v3, :cond_e

    .line 150
    .line 151
    invoke-virtual {v3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 152
    .line 153
    .line 154
    move-result-object v14

    .line 155
    if-nez v14, :cond_b

    .line 156
    .line 157
    goto :goto_7

    .line 158
    :cond_b
    const/4 v14, 0x4

    .line 159
    if-ne v5, v14, :cond_c

    .line 160
    .line 161
    goto :goto_5

    .line 162
    :cond_c
    if-ne v4, v3, :cond_d

    .line 163
    .line 164
    :goto_5
    move-object v14, v3

    .line 165
    const/4 v3, 0x0

    .line 166
    :goto_6
    const/4 v15, 0x0

    .line 167
    goto :goto_8

    .line 168
    :cond_d
    const/4 v3, 0x0

    .line 169
    const/4 v14, 0x0

    .line 170
    const/4 v15, 0x1

    .line 171
    goto :goto_8

    .line 172
    :cond_e
    :goto_7
    if-eqz v3, :cond_d

    .line 173
    .line 174
    const/4 v14, 0x0

    .line 175
    goto :goto_6

    .line 176
    :goto_8
    if-eqz v15, :cond_19

    .line 177
    .line 178
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 179
    .line 180
    .line 181
    move-result-object v15

    .line 182
    if-nez v15, :cond_f

    .line 183
    .line 184
    move/from16 v23, v5

    .line 185
    .line 186
    move-object/from16 v19, v8

    .line 187
    .line 188
    move-object v7, v14

    .line 189
    const/4 v12, 0x0

    .line 190
    const/16 v16, 0x0

    .line 191
    .line 192
    const/16 v17, 0x0

    .line 193
    .line 194
    const/16 v18, 0x1

    .line 195
    .line 196
    move-object v14, v4

    .line 197
    goto/16 :goto_10

    .line 198
    .line 199
    :cond_f
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 200
    .line 201
    .line 202
    move-result-object v15

    .line 203
    instance-of v15, v15, Landroid/view/View;

    .line 204
    .line 205
    if-eqz v15, :cond_19

    .line 206
    .line 207
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 208
    .line 209
    .line 210
    move-result-object v15

    .line 211
    check-cast v15, Landroid/view/View;

    .line 212
    .line 213
    const/16 v16, 0x0

    .line 214
    .line 215
    invoke-virtual {v0, v15, v12}, LB0/o;->u(Landroid/view/View;Z)LB0/v;

    .line 216
    .line 217
    .line 218
    move-result-object v7

    .line 219
    const/16 v17, 0x0

    .line 220
    .line 221
    invoke-virtual {v0, v15, v12}, LB0/o;->r(Landroid/view/View;Z)LB0/v;

    .line 222
    .line 223
    .line 224
    move-result-object v11

    .line 225
    invoke-static {v7, v11}, LB0/j;->M(LB0/v;LB0/v;)LB0/D;

    .line 226
    .line 227
    .line 228
    move-result-object v7

    .line 229
    iget-boolean v7, v7, LB0/D;->a:Z

    .line 230
    .line 231
    if-nez v7, :cond_18

    .line 232
    .line 233
    sget-boolean v3, LB0/u;->a:Z

    .line 234
    .line 235
    new-instance v3, Landroid/graphics/Matrix;

    .line 236
    .line 237
    invoke-direct {v3}, Landroid/graphics/Matrix;-><init>()V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v15}, Landroid/view/View;->getScrollX()I

    .line 241
    .line 242
    .line 243
    move-result v7

    .line 244
    neg-int v7, v7

    .line 245
    int-to-float v7, v7

    .line 246
    invoke-virtual {v15}, Landroid/view/View;->getScrollY()I

    .line 247
    .line 248
    .line 249
    move-result v11

    .line 250
    neg-int v11, v11

    .line 251
    int-to-float v11, v11

    .line 252
    invoke-virtual {v3, v7, v11}, Landroid/graphics/Matrix;->setTranslate(FF)V

    .line 253
    .line 254
    .line 255
    sget-object v7, LB0/w;->a:LB0/x;

    .line 256
    .line 257
    invoke-virtual {v7, v4, v3}, LB0/x;->c0(Landroid/view/View;Landroid/graphics/Matrix;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v7, v1, v3}, LB0/x;->d0(Landroid/view/View;Landroid/graphics/Matrix;)V

    .line 261
    .line 262
    .line 263
    new-instance v7, Landroid/graphics/RectF;

    .line 264
    .line 265
    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    .line 266
    .line 267
    .line 268
    move-result v11

    .line 269
    int-to-float v11, v11

    .line 270
    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    .line 271
    .line 272
    .line 273
    move-result v15

    .line 274
    int-to-float v15, v15

    .line 275
    invoke-direct {v7, v9, v9, v11, v15}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v3, v7}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 279
    .line 280
    .line 281
    iget v11, v7, Landroid/graphics/RectF;->left:F

    .line 282
    .line 283
    invoke-static {v11}, Ljava/lang/Math;->round(F)I

    .line 284
    .line 285
    .line 286
    move-result v11

    .line 287
    iget v15, v7, Landroid/graphics/RectF;->top:F

    .line 288
    .line 289
    invoke-static {v15}, Ljava/lang/Math;->round(F)I

    .line 290
    .line 291
    .line 292
    move-result v15

    .line 293
    const/16 v18, 0x1

    .line 294
    .line 295
    iget v12, v7, Landroid/graphics/RectF;->right:F

    .line 296
    .line 297
    invoke-static {v12}, Ljava/lang/Math;->round(F)I

    .line 298
    .line 299
    .line 300
    move-result v12

    .line 301
    iget v13, v7, Landroid/graphics/RectF;->bottom:F

    .line 302
    .line 303
    invoke-static {v13}, Ljava/lang/Math;->round(F)I

    .line 304
    .line 305
    .line 306
    move-result v13

    .line 307
    new-instance v9, Landroid/widget/ImageView;

    .line 308
    .line 309
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 310
    .line 311
    .line 312
    move-result-object v6

    .line 313
    invoke-direct {v9, v6}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 314
    .line 315
    .line 316
    sget-object v6, Landroid/widget/ImageView$ScaleType;->CENTER_CROP:Landroid/widget/ImageView$ScaleType;

    .line 317
    .line 318
    invoke-virtual {v9, v6}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 319
    .line 320
    .line 321
    sget-boolean v6, LB0/u;->a:Z

    .line 322
    .line 323
    if-eqz v6, :cond_11

    .line 324
    .line 325
    invoke-virtual {v4}, Landroid/view/View;->isAttachedToWindow()Z

    .line 326
    .line 327
    .line 328
    move-result v6

    .line 329
    xor-int/lit8 v6, v6, 0x1

    .line 330
    .line 331
    if-nez v1, :cond_10

    .line 332
    .line 333
    goto :goto_9

    .line 334
    :cond_10
    invoke-virtual {v1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 335
    .line 336
    .line 337
    move-result v19

    .line 338
    goto :goto_a

    .line 339
    :cond_11
    const/4 v6, 0x0

    .line 340
    :goto_9
    const/16 v19, 0x0

    .line 341
    .line 342
    :goto_a
    sget-boolean v20, LB0/u;->b:Z

    .line 343
    .line 344
    if-eqz v20, :cond_13

    .line 345
    .line 346
    if-eqz v6, :cond_13

    .line 347
    .line 348
    if-nez v19, :cond_12

    .line 349
    .line 350
    move/from16 v23, v5

    .line 351
    .line 352
    move-object/from16 v19, v8

    .line 353
    .line 354
    move-object/from16 v22, v14

    .line 355
    .line 356
    move-object/from16 v0, v16

    .line 357
    .line 358
    goto/16 :goto_d

    .line 359
    .line 360
    :cond_12
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 361
    .line 362
    .line 363
    move-result-object v19

    .line 364
    move-object/from16 v10, v19

    .line 365
    .line 366
    check-cast v10, Landroid/view/ViewGroup;

    .line 367
    .line 368
    invoke-virtual {v10, v4}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 369
    .line 370
    .line 371
    move-result v19

    .line 372
    move/from16 v21, v6

    .line 373
    .line 374
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getOverlay()Landroid/view/ViewGroupOverlay;

    .line 375
    .line 376
    .line 377
    move-result-object v6

    .line 378
    invoke-virtual {v6, v4}, Landroid/view/ViewGroupOverlay;->add(Landroid/view/View;)V

    .line 379
    .line 380
    .line 381
    move/from16 v6, v19

    .line 382
    .line 383
    goto :goto_b

    .line 384
    :cond_13
    move/from16 v21, v6

    .line 385
    .line 386
    move-object/from16 v10, v16

    .line 387
    .line 388
    const/4 v6, 0x0

    .line 389
    :goto_b
    invoke-virtual {v7}, Landroid/graphics/RectF;->width()F

    .line 390
    .line 391
    .line 392
    move-result v19

    .line 393
    move-object/from16 v22, v14

    .line 394
    .line 395
    invoke-static/range {v19 .. v19}, Ljava/lang/Math;->round(F)I

    .line 396
    .line 397
    .line 398
    move-result v14

    .line 399
    invoke-virtual {v7}, Landroid/graphics/RectF;->height()F

    .line 400
    .line 401
    .line 402
    move-result v19

    .line 403
    move/from16 v23, v5

    .line 404
    .line 405
    invoke-static/range {v19 .. v19}, Ljava/lang/Math;->round(F)I

    .line 406
    .line 407
    .line 408
    move-result v5

    .line 409
    if-lez v14, :cond_15

    .line 410
    .line 411
    if-lez v5, :cond_15

    .line 412
    .line 413
    mul-int v0, v14, v5

    .line 414
    .line 415
    int-to-float v0, v0

    .line 416
    const/high16 v19, 0x49800000    # 1048576.0f

    .line 417
    .line 418
    div-float v0, v19, v0

    .line 419
    .line 420
    move-object/from16 v19, v8

    .line 421
    .line 422
    const/high16 v8, 0x3f800000    # 1.0f

    .line 423
    .line 424
    invoke-static {v8, v0}, Ljava/lang/Math;->min(FF)F

    .line 425
    .line 426
    .line 427
    move-result v0

    .line 428
    int-to-float v14, v14

    .line 429
    mul-float v14, v14, v0

    .line 430
    .line 431
    invoke-static {v14}, Ljava/lang/Math;->round(F)I

    .line 432
    .line 433
    .line 434
    move-result v14

    .line 435
    int-to-float v5, v5

    .line 436
    mul-float v5, v5, v0

    .line 437
    .line 438
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 439
    .line 440
    .line 441
    move-result v5

    .line 442
    iget v8, v7, Landroid/graphics/RectF;->left:F

    .line 443
    .line 444
    neg-float v8, v8

    .line 445
    iget v7, v7, Landroid/graphics/RectF;->top:F

    .line 446
    .line 447
    neg-float v7, v7

    .line 448
    invoke-virtual {v3, v8, v7}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 449
    .line 450
    .line 451
    invoke-virtual {v3, v0, v0}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 452
    .line 453
    .line 454
    sget-boolean v0, LB0/u;->c:Z

    .line 455
    .line 456
    if-eqz v0, :cond_14

    .line 457
    .line 458
    new-instance v0, Landroid/graphics/Picture;

    .line 459
    .line 460
    invoke-direct {v0}, Landroid/graphics/Picture;-><init>()V

    .line 461
    .line 462
    .line 463
    invoke-virtual {v0, v14, v5}, Landroid/graphics/Picture;->beginRecording(II)Landroid/graphics/Canvas;

    .line 464
    .line 465
    .line 466
    move-result-object v5

    .line 467
    invoke-virtual {v5, v3}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 468
    .line 469
    .line 470
    invoke-virtual {v4, v5}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    .line 471
    .line 472
    .line 473
    invoke-virtual {v0}, Landroid/graphics/Picture;->endRecording()V

    .line 474
    .line 475
    .line 476
    invoke-static {v0}, LB0/t;->d(Landroid/graphics/Picture;)Landroid/graphics/Bitmap;

    .line 477
    .line 478
    .line 479
    move-result-object v0

    .line 480
    goto :goto_c

    .line 481
    :cond_14
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 482
    .line 483
    invoke-static {v14, v5, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 484
    .line 485
    .line 486
    move-result-object v0

    .line 487
    new-instance v5, Landroid/graphics/Canvas;

    .line 488
    .line 489
    invoke-direct {v5, v0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 490
    .line 491
    .line 492
    invoke-virtual {v5, v3}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 493
    .line 494
    .line 495
    invoke-virtual {v4, v5}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    .line 496
    .line 497
    .line 498
    goto :goto_c

    .line 499
    :cond_15
    move-object/from16 v19, v8

    .line 500
    .line 501
    move-object/from16 v0, v16

    .line 502
    .line 503
    :goto_c
    if-eqz v20, :cond_16

    .line 504
    .line 505
    if-eqz v21, :cond_16

    .line 506
    .line 507
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getOverlay()Landroid/view/ViewGroupOverlay;

    .line 508
    .line 509
    .line 510
    move-result-object v3

    .line 511
    invoke-virtual {v3, v4}, Landroid/view/ViewGroupOverlay;->remove(Landroid/view/View;)V

    .line 512
    .line 513
    .line 514
    invoke-virtual {v10, v4, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 515
    .line 516
    .line 517
    :cond_16
    :goto_d
    if-eqz v0, :cond_17

    .line 518
    .line 519
    invoke-virtual {v9, v0}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 520
    .line 521
    .line 522
    :cond_17
    sub-int v0, v12, v11

    .line 523
    .line 524
    const/high16 v3, 0x40000000    # 2.0f

    .line 525
    .line 526
    invoke-static {v0, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 527
    .line 528
    .line 529
    move-result v0

    .line 530
    sub-int v5, v13, v15

    .line 531
    .line 532
    invoke-static {v5, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 533
    .line 534
    .line 535
    move-result v3

    .line 536
    invoke-virtual {v9, v0, v3}, Landroid/view/View;->measure(II)V

    .line 537
    .line 538
    .line 539
    invoke-virtual {v9, v11, v15, v12, v13}, Landroid/view/View;->layout(IIII)V

    .line 540
    .line 541
    .line 542
    move-object v14, v9

    .line 543
    :goto_e
    move-object/from16 v7, v22

    .line 544
    .line 545
    const/4 v12, 0x0

    .line 546
    goto :goto_10

    .line 547
    :cond_18
    move/from16 v23, v5

    .line 548
    .line 549
    move-object/from16 v19, v8

    .line 550
    .line 551
    move-object/from16 v22, v14

    .line 552
    .line 553
    const/16 v18, 0x1

    .line 554
    .line 555
    invoke-virtual {v15}, Landroid/view/View;->getId()I

    .line 556
    .line 557
    .line 558
    move-result v0

    .line 559
    invoke-virtual {v15}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 560
    .line 561
    .line 562
    move-result-object v5

    .line 563
    if-nez v5, :cond_1a

    .line 564
    .line 565
    const/4 v5, -0x1

    .line 566
    if-eq v0, v5, :cond_1a

    .line 567
    .line 568
    invoke-virtual {v1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 569
    .line 570
    .line 571
    goto :goto_f

    .line 572
    :cond_19
    move/from16 v23, v5

    .line 573
    .line 574
    move-object/from16 v19, v8

    .line 575
    .line 576
    move-object/from16 v22, v14

    .line 577
    .line 578
    const/16 v16, 0x0

    .line 579
    .line 580
    const/16 v17, 0x0

    .line 581
    .line 582
    const/16 v18, 0x1

    .line 583
    .line 584
    :cond_1a
    :goto_f
    move-object v14, v3

    .line 585
    goto :goto_e

    .line 586
    :goto_10
    iget-object v0, v2, LB0/v;->a:Ljava/util/HashMap;

    .line 587
    .line 588
    if-eqz v14, :cond_1f

    .line 589
    .line 590
    if-nez v12, :cond_1b

    .line 591
    .line 592
    const-string v2, "android:visibility:screenLocation"

    .line 593
    .line 594
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 595
    .line 596
    .line 597
    move-result-object v2

    .line 598
    check-cast v2, [I

    .line 599
    .line 600
    aget v3, v2, v17

    .line 601
    .line 602
    aget v2, v2, v18

    .line 603
    .line 604
    const/4 v5, 0x2

    .line 605
    new-array v5, v5, [I

    .line 606
    .line 607
    invoke-virtual {v1, v5}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 608
    .line 609
    .line 610
    aget v6, v5, v17

    .line 611
    .line 612
    sub-int/2addr v3, v6

    .line 613
    invoke-virtual {v14}, Landroid/view/View;->getLeft()I

    .line 614
    .line 615
    .line 616
    move-result v6

    .line 617
    sub-int/2addr v3, v6

    .line 618
    invoke-virtual {v14, v3}, Landroid/view/View;->offsetLeftAndRight(I)V

    .line 619
    .line 620
    .line 621
    aget v3, v5, v18

    .line 622
    .line 623
    sub-int/2addr v2, v3

    .line 624
    invoke-virtual {v14}, Landroid/view/View;->getTop()I

    .line 625
    .line 626
    .line 627
    move-result v3

    .line 628
    sub-int/2addr v2, v3

    .line 629
    invoke-virtual {v14, v2}, Landroid/view/View;->offsetTopAndBottom(I)V

    .line 630
    .line 631
    .line 632
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getOverlay()Landroid/view/ViewGroupOverlay;

    .line 633
    .line 634
    .line 635
    move-result-object v2

    .line 636
    invoke-virtual {v2, v14}, Landroid/view/ViewGroupOverlay;->add(Landroid/view/View;)V

    .line 637
    .line 638
    .line 639
    :cond_1b
    sget-object v2, LB0/w;->a:LB0/x;

    .line 640
    .line 641
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 642
    .line 643
    .line 644
    move-object/from16 v2, v19

    .line 645
    .line 646
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 647
    .line 648
    .line 649
    move-result-object v0

    .line 650
    check-cast v0, Ljava/lang/Float;

    .line 651
    .line 652
    if-eqz v0, :cond_1c

    .line 653
    .line 654
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 655
    .line 656
    .line 657
    move-result v10

    .line 658
    :goto_11
    const/4 v0, 0x0

    .line 659
    move-object/from16 v3, p0

    .line 660
    .line 661
    goto :goto_12

    .line 662
    :cond_1c
    const/high16 v10, 0x3f800000    # 1.0f

    .line 663
    .line 664
    goto :goto_11

    .line 665
    :goto_12
    invoke-virtual {v3, v14, v10, v0}, LB0/j;->L(Landroid/view/View;FF)Landroid/animation/ObjectAnimator;

    .line 666
    .line 667
    .line 668
    move-result-object v0

    .line 669
    if-nez v12, :cond_1e

    .line 670
    .line 671
    if-nez v0, :cond_1d

    .line 672
    .line 673
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getOverlay()Landroid/view/ViewGroupOverlay;

    .line 674
    .line 675
    .line 676
    move-result-object v1

    .line 677
    invoke-virtual {v1, v14}, Landroid/view/ViewGroupOverlay;->remove(Landroid/view/View;)V

    .line 678
    .line 679
    .line 680
    return-object v0

    .line 681
    :cond_1d
    const v2, 0x7f0a037d

    .line 682
    .line 683
    .line 684
    invoke-virtual {v4, v2, v14}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 685
    .line 686
    .line 687
    new-instance v2, LB0/B;

    .line 688
    .line 689
    invoke-direct {v2, v3, v1, v14, v4}, LB0/B;-><init>(LB0/j;Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/View;)V

    .line 690
    .line 691
    .line 692
    invoke-virtual {v3, v2}, LB0/o;->a(LB0/n;)V

    .line 693
    .line 694
    .line 695
    :cond_1e
    return-object v0

    .line 696
    :cond_1f
    move-object/from16 v3, p0

    .line 697
    .line 698
    move-object/from16 v2, v19

    .line 699
    .line 700
    if-eqz v7, :cond_22

    .line 701
    .line 702
    invoke-virtual {v7}, Landroid/view/View;->getVisibility()I

    .line 703
    .line 704
    .line 705
    move-result v1

    .line 706
    sget-object v4, LB0/w;->a:LB0/x;

    .line 707
    .line 708
    const/4 v5, 0x0

    .line 709
    invoke-virtual {v4, v5, v7}, Lcom/bumptech/glide/e;->T(ILandroid/view/View;)V

    .line 710
    .line 711
    .line 712
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 713
    .line 714
    .line 715
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 716
    .line 717
    .line 718
    move-result-object v0

    .line 719
    check-cast v0, Ljava/lang/Float;

    .line 720
    .line 721
    if-eqz v0, :cond_20

    .line 722
    .line 723
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 724
    .line 725
    .line 726
    move-result v10

    .line 727
    :goto_13
    const/4 v0, 0x0

    .line 728
    goto :goto_14

    .line 729
    :cond_20
    const/high16 v10, 0x3f800000    # 1.0f

    .line 730
    .line 731
    goto :goto_13

    .line 732
    :goto_14
    invoke-virtual {v3, v7, v10, v0}, LB0/j;->L(Landroid/view/View;FF)Landroid/animation/ObjectAnimator;

    .line 733
    .line 734
    .line 735
    move-result-object v0

    .line 736
    if-eqz v0, :cond_21

    .line 737
    .line 738
    new-instance v1, LB0/C;

    .line 739
    .line 740
    move/from16 v2, v23

    .line 741
    .line 742
    invoke-direct {v1, v2, v7}, LB0/C;-><init>(ILandroid/view/View;)V

    .line 743
    .line 744
    .line 745
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 746
    .line 747
    .line 748
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addPauseListener(Landroid/animation/Animator$AnimatorPauseListener;)V

    .line 749
    .line 750
    .line 751
    invoke-virtual {v3, v1}, LB0/o;->a(LB0/n;)V

    .line 752
    .line 753
    .line 754
    return-object v0

    .line 755
    :cond_21
    invoke-virtual {v4, v1, v7}, Lcom/bumptech/glide/e;->T(ILandroid/view/View;)V

    .line 756
    .line 757
    .line 758
    return-object v0

    .line 759
    :cond_22
    :goto_15
    return-object v16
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

.method public final t()[Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LB0/j;->H:[Ljava/lang/String;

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

.method public final v(LB0/v;LB0/v;)Z
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    if-eqz p2, :cond_1

    .line 9
    .line 10
    iget-object v0, p2, LB0/v;->a:Ljava/util/HashMap;

    .line 11
    .line 12
    const-string v1, "android:visibility:visibility"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget-object v2, p1, LB0/v;->a:Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eq v0, v1, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-static {p1, p2}, LB0/j;->M(LB0/v;LB0/v;)LB0/D;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-boolean p2, p1, LB0/D;->a:Z

    .line 32
    .line 33
    if-eqz p2, :cond_3

    .line 34
    .line 35
    iget p2, p1, LB0/D;->c:I

    .line 36
    .line 37
    if-eqz p2, :cond_2

    .line 38
    .line 39
    iget p1, p1, LB0/D;->d:I

    .line 40
    .line 41
    if-nez p1, :cond_3

    .line 42
    .line 43
    :cond_2
    const/4 p1, 0x1

    .line 44
    return p1

    .line 45
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 46
    return p1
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
