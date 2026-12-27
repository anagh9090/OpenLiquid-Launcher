.class public final synthetic LQ3/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR3/a;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:LQ3/e;


# direct methods
.method public synthetic constructor <init>(LQ3/e;I)V
    .locals 0

    .line 1
    iput p2, p0, LQ3/b;->k:I

    iput-object p1, p0, LQ3/b;->l:LQ3/e;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(IZ)V
    .locals 3

    .line 1
    iget v0, p0, LQ3/b;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LQ3/b;->l:LQ3/e;

    .line 7
    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    iget-object p2, v0, LQ3/e;->b:LP3/n;

    .line 11
    .line 12
    invoke-virtual {p2, p1}, LP3/n;->g(I)V

    .line 13
    .line 14
    .line 15
    iget-boolean p1, v0, LQ3/e;->s:Z

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-virtual {v0, p1}, LQ3/e;->d(Z)V

    .line 21
    .line 22
    .line 23
    iget-object p1, v0, LQ3/e;->r:LR3/b;

    .line 24
    .line 25
    const/high16 v1, 0x3f800000    # 1.0f

    .line 26
    .line 27
    invoke-virtual {p1, v1}, Landroid/view/View;->setAlpha(F)V

    .line 28
    .line 29
    .line 30
    const/4 p1, 0x1

    .line 31
    invoke-virtual {v0, p2, p1}, LQ3/e;->e(LP3/n;Z)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    :cond_1
    :goto_0
    return-void

    .line 39
    :pswitch_0
    iget-object v0, p0, LQ3/b;->l:LQ3/e;

    .line 40
    .line 41
    if-eqz p2, :cond_3

    .line 42
    .line 43
    iget-object p2, v0, LQ3/e;->b:LP3/n;

    .line 44
    .line 45
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    const/16 v2, 0x64

    .line 50
    .line 51
    invoke-static {p1, v1, v2}, LP3/n;->b(III)I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    iget v1, p2, LP3/n;->x:I

    .line 56
    .line 57
    if-eq v1, p1, :cond_2

    .line 58
    .line 59
    iput p1, p2, LP3/n;->x:I

    .line 60
    .line 61
    invoke-virtual {p2}, LP3/n;->d()V

    .line 62
    .line 63
    .line 64
    const/4 p1, 0x4

    .line 65
    invoke-virtual {p2, p1}, LP3/n;->f(I)V

    .line 66
    .line 67
    .line 68
    :cond_2
    const/4 p1, 0x1

    .line 69
    invoke-virtual {v0, p2, p1}, LQ3/e;->g(LP3/n;Z)V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    :goto_1
    return-void

    .line 77
    :pswitch_1
    iget-object v0, p0, LQ3/b;->l:LQ3/e;

    .line 78
    .line 79
    if-eqz p2, :cond_5

    .line 80
    .line 81
    iget-object p2, v0, LQ3/e;->b:LP3/n;

    .line 82
    .line 83
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    const/4 v1, 0x0

    .line 87
    const/16 v2, 0x64

    .line 88
    .line 89
    invoke-static {p1, v1, v2}, LP3/n;->b(III)I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    iget v1, p2, LP3/n;->w:I

    .line 94
    .line 95
    if-eq v1, p1, :cond_4

    .line 96
    .line 97
    iput p1, p2, LP3/n;->w:I

    .line 98
    .line 99
    invoke-virtual {p2}, LP3/n;->d()V

    .line 100
    .line 101
    .line 102
    const/4 p1, 0x4

    .line 103
    invoke-virtual {p2, p1}, LP3/n;->f(I)V

    .line 104
    .line 105
    .line 106
    :cond_4
    const/4 p1, 0x1

    .line 107
    invoke-virtual {v0, p2, p1}, LQ3/e;->g(LP3/n;Z)V

    .line 108
    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    .line 113
    .line 114
    :goto_2
    return-void

    .line 115
    :pswitch_2
    iget-object v0, p0, LQ3/b;->l:LQ3/e;

    .line 116
    .line 117
    if-eqz p2, :cond_6

    .line 118
    .line 119
    iget-object p2, v0, LQ3/e;->b:LP3/n;

    .line 120
    .line 121
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    .line 123
    .line 124
    const/4 v0, 0x0

    .line 125
    const/16 v1, 0x64

    .line 126
    .line 127
    invoke-static {p1, v0, v1}, LP3/n;->b(III)I

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    iget v0, p2, LP3/n;->v:I

    .line 132
    .line 133
    if-eq v0, p1, :cond_7

    .line 134
    .line 135
    iput p1, p2, LP3/n;->v:I

    .line 136
    .line 137
    invoke-virtual {p2}, LP3/n;->d()V

    .line 138
    .line 139
    .line 140
    const/4 p1, 0x4

    .line 141
    invoke-virtual {p2, p1}, LP3/n;->f(I)V

    .line 142
    .line 143
    .line 144
    goto :goto_3

    .line 145
    :cond_6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    .line 147
    .line 148
    :cond_7
    :goto_3
    return-void

    .line 149
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
