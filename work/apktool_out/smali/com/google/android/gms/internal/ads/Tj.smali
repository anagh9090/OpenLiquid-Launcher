.class public final synthetic Lcom/google/android/gms/internal/ads/Tj;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/m9;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/google/android/gms/internal/ads/Uj;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/Uj;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/google/android/gms/internal/ads/Tj;->k:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Tj;->l:Lcom/google/android/gms/internal/ads/Uj;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final f(Ljava/lang/Object;Ljava/util/Map;)V
    .locals 6

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/Tj;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/google/android/gms/internal/ads/Ie;

    .line 7
    .line 8
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/Tj;->l:Lcom/google/android/gms/internal/ads/Uj;

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const-string v0, "Hiding native ads overlay."

    .line 14
    .line 15
    invoke-static {v0}, LE1/k;->g(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/Ie;->L()Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const/16 v0, 0x8

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p2, Lcom/google/android/gms/internal/ads/Uj;->c:Lcom/google/android/gms/internal/ads/qg;

    .line 28
    .line 29
    const/4 p2, 0x0

    .line 30
    iput-boolean p2, p1, Lcom/google/android/gms/internal/ads/qg;->p:Z

    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_0
    check-cast p1, Lcom/google/android/gms/internal/ads/Ie;

    .line 34
    .line 35
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/Tj;->l:Lcom/google/android/gms/internal/ads/Uj;

    .line 36
    .line 37
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    const-string v0, "Showing native ads overlay."

    .line 41
    .line 42
    invoke-static {v0}, LE1/k;->g(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/Ie;->L()Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const/4 v0, 0x0

    .line 50
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p2, Lcom/google/android/gms/internal/ads/Uj;->c:Lcom/google/android/gms/internal/ads/qg;

    .line 54
    .line 55
    const/4 p2, 0x1

    .line 56
    iput-boolean p2, p1, Lcom/google/android/gms/internal/ads/qg;->p:Z

    .line 57
    .line 58
    return-void

    .line 59
    :pswitch_1
    move-object v0, p1

    .line 60
    check-cast v0, Lcom/google/android/gms/internal/ads/Ie;

    .line 61
    .line 62
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/Ie;->J()Lcom/google/android/gms/internal/ads/We;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    new-instance v1, Lcom/google/android/gms/internal/ads/Ob;

    .line 67
    .line 68
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/Tj;->l:Lcom/google/android/gms/internal/ads/Uj;

    .line 69
    .line 70
    const/16 v3, 0x11

    .line 71
    .line 72
    invoke-direct {v1, v3, v2, p2}, Lcom/google/android/gms/internal/ads/Ob;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    iput-object v1, p1, Lcom/google/android/gms/internal/ads/We;->q:Lcom/google/android/gms/internal/ads/Ye;

    .line 76
    .line 77
    const-string p1, "overlayHtml"

    .line 78
    .line 79
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    move-object v2, p1

    .line 84
    check-cast v2, Ljava/lang/String;

    .line 85
    .line 86
    const-string p1, "baseUrl"

    .line 87
    .line 88
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    move-object v1, p1

    .line 93
    check-cast v1, Ljava/lang/String;

    .line 94
    .line 95
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    if-eqz p1, :cond_0

    .line 100
    .line 101
    const-string p1, "text/html"

    .line 102
    .line 103
    const-string p2, "UTF-8"

    .line 104
    .line 105
    invoke-interface {v0, v2, p1, p2}, Lcom/google/android/gms/internal/ads/Ie;->loadData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_0
    const/4 v5, 0x0

    .line 110
    const-string v3, "text/html"

    .line 111
    .line 112
    const-string v4, "UTF-8"

    .line 113
    .line 114
    invoke-interface/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/Ie;->loadDataWithBaseURL(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    :goto_0
    return-void

    .line 118
    :pswitch_2
    check-cast p1, Lcom/google/android/gms/internal/ads/Ie;

    .line 119
    .line 120
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/Tj;->l:Lcom/google/android/gms/internal/ads/Uj;

    .line 121
    .line 122
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Uj;->d:Lcom/google/android/gms/internal/ads/rj;

    .line 123
    .line 124
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/rj;->z()V

    .line 125
    .line 126
    .line 127
    return-void

    .line 128
    :pswitch_3
    check-cast p1, Lcom/google/android/gms/internal/ads/Ie;

    .line 129
    .line 130
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/Tj;->l:Lcom/google/android/gms/internal/ads/Uj;

    .line 131
    .line 132
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Uj;->b:Lcom/google/android/gms/internal/ads/Dk;

    .line 133
    .line 134
    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/ads/Dk;->b(Ljava/util/Map;)V

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    nop

    .line 139
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
