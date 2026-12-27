.class public final LD3/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemSelectedListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LD3/m;->k:I

    iput-object p2, p0, LD3/m;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a(Landroid/widget/AdapterView;)V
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

.method private final b(Landroid/widget/AdapterView;)V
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

.method private final c(Landroid/widget/AdapterView;)V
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


# virtual methods
.method public final onItemSelected(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 1

    .line 1
    iget-object p1, p0, LD3/m;->l:Ljava/lang/Object;

    .line 2
    .line 3
    iget p2, p0, LD3/m;->k:I

    .line 4
    .line 5
    packed-switch p2, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Landroidx/appcompat/widget/SearchView;

    .line 9
    .line 10
    invoke-virtual {p1, p3}, Landroidx/appcompat/widget/SearchView;->q(I)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    const/4 p2, -0x1

    .line 15
    if-eq p3, p2, :cond_0

    .line 16
    .line 17
    check-cast p1, Lm/k0;

    .line 18
    .line 19
    iget-object p1, p1, Lm/k0;->m:Lm/d0;

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    const/4 p2, 0x0

    .line 24
    invoke-virtual {p1, p2}, Lm/d0;->setListSelectionHidden(Z)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void

    .line 28
    :pswitch_1
    check-cast p1, LD3/s;

    .line 29
    .line 30
    iget-boolean p2, p1, LD3/s;->c0:Z

    .line 31
    .line 32
    if-eqz p2, :cond_1

    .line 33
    .line 34
    goto/16 :goto_2

    .line 35
    .line 36
    :cond_1
    if-ltz p3, :cond_6

    .line 37
    .line 38
    iget-object p2, p1, LD3/s;->W:Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 41
    .line 42
    .line 43
    move-result p4

    .line 44
    if-ge p3, p4, :cond_6

    .line 45
    .line 46
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    check-cast p2, LD3/q;

    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 53
    .line 54
    .line 55
    move-result-object p3

    .line 56
    const p4, 0x7f12009d

    .line 57
    .line 58
    .line 59
    invoke-virtual {p3, p4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p3

    .line 63
    iget-object p4, p2, LD3/q;->a:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {p3, p4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 66
    .line 67
    .line 68
    move-result p4

    .line 69
    if-eqz p4, :cond_2

    .line 70
    .line 71
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    .line 72
    .line 73
    .line 74
    move-result-object p4

    .line 75
    invoke-virtual {p4}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p4

    .line 79
    goto :goto_0

    .line 80
    :cond_2
    iget-object p4, p2, LD3/q;->c:Ljava/lang/String;

    .line 81
    .line 82
    :goto_0
    iget-object p2, p2, LD3/q;->a:Ljava/lang/String;

    .line 83
    .line 84
    invoke-virtual {p3, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 85
    .line 86
    .line 87
    move-result p5

    .line 88
    if-eqz p5, :cond_3

    .line 89
    .line 90
    sget-object p5, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->p0:LT1/j;

    .line 91
    .line 92
    invoke-static {p4}, LT1/j;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p5

    .line 96
    goto :goto_1

    .line 97
    :cond_3
    move-object p5, p2

    .line 98
    :goto_1
    iget-object v0, p1, LD3/s;->x:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 99
    .line 100
    if-eqz v0, :cond_4

    .line 101
    .line 102
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->getClockView()Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    if-eqz v0, :cond_4

    .line 107
    .line 108
    iget-object v0, p1, LD3/s;->x:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 109
    .line 110
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->getClockView()Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {v0, p5}, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->setCityCode(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    iget-object p5, p1, LD3/s;->x:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 118
    .line 119
    invoke-virtual {p5}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->getClockView()Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 120
    .line 121
    .line 122
    move-result-object p5

    .line 123
    invoke-virtual {p5, p4}, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->setTimeZoneId(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    :cond_4
    iget-object p5, p1, LD3/s;->y:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 127
    .line 128
    if-eqz p5, :cond_6

    .line 129
    .line 130
    invoke-virtual {p5}, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;->getClockView()Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;

    .line 131
    .line 132
    .line 133
    move-result-object p5

    .line 134
    if-eqz p5, :cond_6

    .line 135
    .line 136
    invoke-virtual {p3, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 137
    .line 138
    .line 139
    move-result p3

    .line 140
    if-eqz p3, :cond_5

    .line 141
    .line 142
    sget-object p2, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->Q0:Landroid/graphics/Typeface;

    .line 143
    .line 144
    invoke-static {p4}, Lcom/bumptech/glide/d;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p2

    .line 148
    :cond_5
    iget-object p3, p1, LD3/s;->y:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 149
    .line 150
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;->getClockView()Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;

    .line 151
    .line 152
    .line 153
    move-result-object p3

    .line 154
    invoke-virtual {p3, p2}, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->setCityCode(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    iget-object p1, p1, LD3/s;->y:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 158
    .line 159
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;->getClockView()Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    invoke-virtual {p1, p4}, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->setTimeZoneId(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    :cond_6
    :goto_2
    return-void

    .line 167
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
.end method

.method public final onNothingSelected(Landroid/widget/AdapterView;)V
    .locals 0

    .line 1
    iget p1, p0, LD3/m;->k:I

    return-void
.end method
