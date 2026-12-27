.class public final synthetic LQ3/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR3/a;
.implements LI3/e;
.implements LR3/e;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:LQ3/g;


# direct methods
.method public synthetic constructor <init>(LQ3/g;I)V
    .locals 0

    .line 1
    iput p2, p0, LQ3/f;->k:I

    iput-object p1, p0, LQ3/f;->l:LQ3/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, LQ3/f;->l:LQ3/g;

    .line 2
    .line 3
    iget-object v1, v0, LQ3/g;->b:LP3/n;

    .line 4
    .line 5
    iget-boolean v2, v1, LP3/n;->q:Z

    .line 6
    .line 7
    if-eq v2, p1, :cond_0

    .line 8
    .line 9
    iput-boolean p1, v1, LP3/n;->q:Z

    .line 10
    .line 11
    const-string v2, ""

    .line 12
    .line 13
    iput-object v2, v1, LP3/n;->b:Ljava/lang/String;

    .line 14
    .line 15
    const/16 v2, 0xa

    .line 16
    .line 17
    invoke-virtual {v1, v2}, LP3/n;->f(I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-boolean v1, v1, LP3/n;->s:Z

    .line 21
    .line 22
    invoke-virtual {v0, p1, v1}, LQ3/g;->d(ZZ)V

    .line 23
    .line 24
    .line 25
    return-void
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

.method public b(IZ)V
    .locals 2

    .line 1
    iget v0, p0, LQ3/f;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :pswitch_0
    iget-object v0, p0, LQ3/f;->l:LQ3/g;

    .line 7
    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    iget-object p2, v0, LQ3/g;->b:LP3/n;

    .line 11
    .line 12
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    const/16 v0, 0x50

    .line 16
    .line 17
    const/16 v1, 0x78

    .line 18
    .line 19
    invoke-static {p1, v0, v1}, LP3/n;->b(III)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    iget v0, p2, LP3/n;->r:I

    .line 24
    .line 25
    if-eq v0, p1, :cond_1

    .line 26
    .line 27
    iput p1, p2, LP3/n;->r:I

    .line 28
    .line 29
    const-string p1, ""

    .line 30
    .line 31
    iput-object p1, p2, LP3/n;->b:Ljava/lang/String;

    .line 32
    .line 33
    const/4 p1, 0x2

    .line 34
    invoke-virtual {p2, p1}, LP3/n;->f(I)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    :cond_1
    :goto_0
    return-void

    .line 42
    :pswitch_1
    iget-object v0, p0, LQ3/f;->l:LQ3/g;

    .line 43
    .line 44
    if-eqz p2, :cond_2

    .line 45
    .line 46
    iget-object p2, v0, LQ3/g;->b:LP3/n;

    .line 47
    .line 48
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    const/16 v0, 0x50

    .line 52
    .line 53
    const/16 v1, 0x82

    .line 54
    .line 55
    invoke-static {p1, v0, v1}, LP3/n;->b(III)I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    iget v0, p2, LP3/n;->p:I

    .line 60
    .line 61
    if-eq v0, p1, :cond_3

    .line 62
    .line 63
    iput p1, p2, LP3/n;->p:I

    .line 64
    .line 65
    const-string p1, ""

    .line 66
    .line 67
    iput-object p1, p2, LP3/n;->b:Ljava/lang/String;

    .line 68
    .line 69
    const/16 p1, 0xa

    .line 70
    .line 71
    invoke-virtual {p2, p1}, LP3/n;->f(I)V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    :cond_3
    :goto_1
    return-void

    .line 79
    :pswitch_2
    iget-object v0, p0, LQ3/f;->l:LQ3/g;

    .line 80
    .line 81
    if-eqz p2, :cond_4

    .line 82
    .line 83
    iget-object p2, v0, LQ3/g;->b:LP3/n;

    .line 84
    .line 85
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    const/4 v0, 0x0

    .line 89
    const/16 v1, 0x64

    .line 90
    .line 91
    invoke-static {p1, v0, v1}, LP3/n;->b(III)I

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    iget v0, p2, LP3/n;->n:I

    .line 96
    .line 97
    if-eq v0, p1, :cond_5

    .line 98
    .line 99
    iput p1, p2, LP3/n;->n:I

    .line 100
    .line 101
    invoke-virtual {p2}, LP3/n;->d()V

    .line 102
    .line 103
    .line 104
    const/4 p1, 0x6

    .line 105
    invoke-virtual {p2, p1}, LP3/n;->f(I)V

    .line 106
    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 110
    .line 111
    .line 112
    :cond_5
    :goto_2
    return-void

    .line 113
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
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

.method public d(III)V
    .locals 3

    .line 1
    iget p1, p0, LQ3/f;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LQ3/f;->l:LQ3/g;

    .line 7
    .line 8
    iget-boolean p2, p1, LQ3/g;->q:Z

    .line 9
    .line 10
    if-nez p2, :cond_3

    .line 11
    .line 12
    iget-object p2, p1, LQ3/g;->b:LP3/n;

    .line 13
    .line 14
    iget-boolean v0, p2, LP3/n;->q:Z

    .line 15
    .line 16
    if-eqz v0, :cond_3

    .line 17
    .line 18
    const/high16 v0, -0x1000000

    .line 19
    .line 20
    or-int/2addr p3, v0

    .line 21
    iget v0, p2, LP3/n;->t:I

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    const/4 v2, 0x0

    .line 25
    if-ne v0, p3, :cond_1

    .line 26
    .line 27
    iget-boolean v0, p2, LP3/n;->s:Z

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v0, 0x0

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 35
    :goto_1
    iput p3, p2, LP3/n;->t:I

    .line 36
    .line 37
    iput-boolean v2, p2, LP3/n;->s:Z

    .line 38
    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    const-string p3, ""

    .line 42
    .line 43
    iput-object p3, p2, LP3/n;->b:Ljava/lang/String;

    .line 44
    .line 45
    const/4 p3, 0x2

    .line 46
    invoke-virtual {p2, p3}, LP3/n;->f(I)V

    .line 47
    .line 48
    .line 49
    :cond_2
    invoke-virtual {p1, v2}, LQ3/g;->c(Z)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v1, v2}, LQ3/g;->d(ZZ)V

    .line 53
    .line 54
    .line 55
    :cond_3
    return-void

    .line 56
    :pswitch_0
    iget-object p1, p0, LQ3/f;->l:LQ3/g;

    .line 57
    .line 58
    iget-boolean p2, p1, LQ3/g;->i:Z

    .line 59
    .line 60
    if-nez p2, :cond_6

    .line 61
    .line 62
    const/high16 p2, -0x1000000

    .line 63
    .line 64
    or-int/2addr p2, p3

    .line 65
    iget-object p3, p1, LQ3/g;->b:LP3/n;

    .line 66
    .line 67
    iget v0, p3, LP3/n;->m:I

    .line 68
    .line 69
    const/4 v1, 0x6

    .line 70
    if-eq v0, p2, :cond_4

    .line 71
    .line 72
    iput p2, p3, LP3/n;->m:I

    .line 73
    .line 74
    invoke-virtual {p3}, LP3/n;->d()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p3, v1}, LP3/n;->f(I)V

    .line 78
    .line 79
    .line 80
    :cond_4
    iget p2, p3, LP3/n;->n:I

    .line 81
    .line 82
    if-nez p2, :cond_6

    .line 83
    .line 84
    const/4 p2, 0x0

    .line 85
    const/16 v0, 0x64

    .line 86
    .line 87
    const/16 v2, 0x14

    .line 88
    .line 89
    invoke-static {v2, p2, v0}, LP3/n;->b(III)I

    .line 90
    .line 91
    .line 92
    move-result p2

    .line 93
    iget v0, p3, LP3/n;->n:I

    .line 94
    .line 95
    if-eq v0, p2, :cond_5

    .line 96
    .line 97
    iput p2, p3, LP3/n;->n:I

    .line 98
    .line 99
    invoke-virtual {p3}, LP3/n;->d()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p3, v1}, LP3/n;->f(I)V

    .line 103
    .line 104
    .line 105
    :cond_5
    iget-object p1, p1, LQ3/g;->f:LR3/b;

    .line 106
    .line 107
    invoke-virtual {p1, v2}, LR3/b;->b(I)V

    .line 108
    .line 109
    .line 110
    :cond_6
    return-void

    .line 111
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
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
