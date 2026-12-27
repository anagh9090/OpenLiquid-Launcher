.class public Lcom/anagh/weather/WeatherFragment;
.super Landroidx/fragment/app/o;
.source "SourceFile"

# interfaces
.implements Lcom/anagh/weather/network/o;
.implements Lc4/f;
.implements Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;


# static fields
.field public static final Y0:LJ4/b;

.field public static final Z0:LJ4/b;


# instance fields
.field public A0:Landroidx/recyclerview/widget/RecyclerView;

.field public B0:Landroidx/recyclerview/widget/RecyclerView;

.field public C0:LX3/k;

.field public D0:LX3/i;

.field public E0:Lw3/k0;

.field public F0:Landroid/content/SharedPreferences;

.field public G0:Z

.field public H0:Landroid/location/LocationManager;

.field public I0:J

.field public J0:Z

.field public K0:Z

.field public final L0:Lcom/anagh/weather/network/OpenWeather;

.field public final M0:Lh4/a;

.field public final N0:Landroid/os/Handler;

.field public final O0:Ljava/util/Calendar;

.field public volatile P0:Z

.field public Q0:Z

.field public R0:Z

.field public S0:Z

.field public T0:I

.field public U0:Ljava/lang/Boolean;

.field public V0:J

.field public W0:Z

.field public final X0:Landroid/content/BroadcastReceiver;

.field public c0:Landroid/content/Context;

.field public d0:Landroid/view/View;

.field public e0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public f0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public g0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public h0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public i0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public j0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public k0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public l0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public m0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public n0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public o0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public p0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public q0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public r0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public s0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public t0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public u0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public v0:Lcom/anagh/openliquid/internal/util/InfoProvided;

.field public w0:Landroidx/appcompat/widget/AppCompatImageView;

.field public x0:Lcom/anagh/weather/utils/WindCompassView;

.field public y0:Lcom/anagh/weather/utils/SunriseSunsetView;

.field public z0:Landroidx/appcompat/widget/AppCompatSeekBar;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LJ4/b;

    .line 2
    .line 3
    const/16 v1, 0xb

    .line 4
    .line 5
    invoke-direct {v0, v1}, LJ4/b;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/anagh/weather/WeatherFragment;->Y0:LJ4/b;

    .line 9
    .line 10
    new-instance v0, LJ4/b;

    .line 11
    .line 12
    const/16 v1, 0xc

    .line 13
    .line 14
    invoke-direct {v0, v1}, LJ4/b;-><init>(I)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lcom/anagh/weather/WeatherFragment;->Z0:LJ4/b;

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

.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/o;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/anagh/weather/WeatherFragment;->G0:Z

    .line 6
    .line 7
    const-wide/16 v1, -0x1

    .line 8
    .line 9
    iput-wide v1, p0, Lcom/anagh/weather/WeatherFragment;->I0:J

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput-boolean v1, p0, Lcom/anagh/weather/WeatherFragment;->J0:Z

    .line 13
    .line 14
    iput-boolean v1, p0, Lcom/anagh/weather/WeatherFragment;->K0:Z

    .line 15
    .line 16
    const/16 v2, 0x1388

    .line 17
    .line 18
    invoke-static {v2, v0}, Lcom/anagh/weather/network/OpenWeather;->getInstance(IZ)Lcom/anagh/weather/network/OpenWeather;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    iput-object v3, p0, Lcom/anagh/weather/WeatherFragment;->L0:Lcom/anagh/weather/network/OpenWeather;

    .line 23
    .line 24
    invoke-static {v2, v0}, Lcom/anagh/weather/network/visualcrossing/VisualCrossingWeather;->getInstance(IZ)Lcom/anagh/weather/network/visualcrossing/VisualCrossingWeather;

    .line 25
    .line 26
    .line 27
    new-instance v0, Lh4/a;

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-direct {v0, v2}, Lh4/a;-><init>(I)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lcom/anagh/weather/WeatherFragment;->M0:Lh4/a;

    .line 34
    .line 35
    new-instance v0, Landroid/os/Handler;

    .line 36
    .line 37
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-direct {v0, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, Lcom/anagh/weather/WeatherFragment;->N0:Landroid/os/Handler;

    .line 45
    .line 46
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iput-object v0, p0, Lcom/anagh/weather/WeatherFragment;->O0:Ljava/util/Calendar;

    .line 51
    .line 52
    iput-boolean v1, p0, Lcom/anagh/weather/WeatherFragment;->P0:Z

    .line 53
    .line 54
    iput-boolean v1, p0, Lcom/anagh/weather/WeatherFragment;->Q0:Z

    .line 55
    .line 56
    iput-boolean v1, p0, Lcom/anagh/weather/WeatherFragment;->R0:Z

    .line 57
    .line 58
    iput-boolean v1, p0, Lcom/anagh/weather/WeatherFragment;->S0:Z

    .line 59
    .line 60
    const/high16 v0, -0x80000000

    .line 61
    .line 62
    iput v0, p0, Lcom/anagh/weather/WeatherFragment;->T0:I

    .line 63
    .line 64
    const/4 v0, 0x0

    .line 65
    iput-object v0, p0, Lcom/anagh/weather/WeatherFragment;->U0:Ljava/lang/Boolean;

    .line 66
    .line 67
    const-wide/16 v0, 0x0

    .line 68
    .line 69
    iput-wide v0, p0, Lcom/anagh/weather/WeatherFragment;->V0:J

    .line 70
    .line 71
    new-instance v0, Lcom/anagh/weather/WeatherFragment$3;

    .line 72
    .line 73
    invoke-direct {v0, p0}, Lcom/anagh/weather/WeatherFragment$3;-><init>(Lcom/anagh/weather/WeatherFragment;)V

    .line 74
    .line 75
    .line 76
    iput-object v0, p0, Lcom/anagh/weather/WeatherFragment;->X0:Landroid/content/BroadcastReceiver;

    .line 77
    .line 78
    return-void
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

.method public static Y(Ljava/util/List;)Lcom/anagh/weather/k;
    .locals 12

    .line 1
    if-eqz p0, :cond_9

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_4

    .line 10
    .line 11
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const/high16 v2, -0x80000000

    .line 25
    .line 26
    const v3, 0x7fffffff

    .line 27
    .line 28
    .line 29
    const/4 v4, 0x0

    .line 30
    const/4 v5, 0x0

    .line 31
    const v6, 0x7fffffff

    .line 32
    .line 33
    .line 34
    const/high16 v7, -0x80000000

    .line 35
    .line 36
    :goto_0
    if-ge v5, v1, :cond_5

    .line 37
    .line 38
    invoke-interface {p0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v8

    .line 42
    check-cast v8, Lcom/anagh/weather/model/openweathermodel/Daily;

    .line 43
    .line 44
    if-eqz v8, :cond_4

    .line 45
    .line 46
    invoke-virtual {v8}, Lcom/anagh/weather/model/openweathermodel/Daily;->getTemp()Lcom/anagh/weather/model/openweathermodel/Temp;

    .line 47
    .line 48
    .line 49
    move-result-object v9

    .line 50
    if-nez v9, :cond_1

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_1
    new-instance v9, Lcom/anagh/openliquid/internal/leftpage/widgets/k;

    .line 54
    .line 55
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v8}, Lcom/anagh/weather/model/openweathermodel/Daily;->getDt()J

    .line 59
    .line 60
    .line 61
    move-result-wide v10

    .line 62
    iput-wide v10, v9, Lcom/anagh/openliquid/internal/leftpage/widgets/k;->a:J

    .line 63
    .line 64
    invoke-virtual {v8}, Lcom/anagh/weather/model/openweathermodel/Daily;->getTemp()Lcom/anagh/weather/model/openweathermodel/Temp;

    .line 65
    .line 66
    .line 67
    move-result-object v10

    .line 68
    invoke-virtual {v10}, Lcom/anagh/weather/model/openweathermodel/Temp;->getMin()I

    .line 69
    .line 70
    .line 71
    move-result v10

    .line 72
    iput v10, v9, Lcom/anagh/openliquid/internal/leftpage/widgets/k;->d:I

    .line 73
    .line 74
    invoke-virtual {v8}, Lcom/anagh/weather/model/openweathermodel/Daily;->getTemp()Lcom/anagh/weather/model/openweathermodel/Temp;

    .line 75
    .line 76
    .line 77
    move-result-object v10

    .line 78
    invoke-virtual {v10}, Lcom/anagh/weather/model/openweathermodel/Temp;->getMax()I

    .line 79
    .line 80
    .line 81
    move-result v10

    .line 82
    iput v10, v9, Lcom/anagh/openliquid/internal/leftpage/widgets/k;->c:I

    .line 83
    .line 84
    invoke-virtual {v8}, Lcom/anagh/weather/model/openweathermodel/Daily;->getClouds()I

    .line 85
    .line 86
    .line 87
    move-result v10

    .line 88
    iput v10, v9, Lcom/anagh/openliquid/internal/leftpage/widgets/k;->e:I

    .line 89
    .line 90
    invoke-virtual {v8}, Lcom/anagh/weather/model/openweathermodel/Daily;->getWeather()Ljava/util/List;

    .line 91
    .line 92
    .line 93
    move-result-object v8

    .line 94
    if-eqz v8, :cond_2

    .line 95
    .line 96
    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    .line 97
    .line 98
    .line 99
    move-result v10

    .line 100
    if-nez v10, :cond_2

    .line 101
    .line 102
    invoke-interface {v8, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v10

    .line 106
    if-eqz v10, :cond_2

    .line 107
    .line 108
    invoke-interface {v8, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v8

    .line 112
    check-cast v8, Lcom/anagh/weather/model/openweathermodel/Weather;

    .line 113
    .line 114
    invoke-virtual {v8}, Lcom/anagh/weather/model/openweathermodel/Weather;->getId()I

    .line 115
    .line 116
    .line 117
    move-result v10

    .line 118
    invoke-virtual {v8}, Lcom/anagh/weather/model/openweathermodel/Weather;->getIcon()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v8

    .line 122
    invoke-static {v10, v8}, Lcom/anagh/weather/network/n;->q(ILjava/lang/String;)I

    .line 123
    .line 124
    .line 125
    move-result v8

    .line 126
    iput v8, v9, Lcom/anagh/openliquid/internal/leftpage/widgets/k;->b:I

    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_2
    const v8, 0x7f0800cf

    .line 130
    .line 131
    .line 132
    iput v8, v9, Lcom/anagh/openliquid/internal/leftpage/widgets/k;->b:I

    .line 133
    .line 134
    :goto_1
    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    iget v8, v9, Lcom/anagh/openliquid/internal/leftpage/widgets/k;->d:I

    .line 138
    .line 139
    if-ge v8, v6, :cond_3

    .line 140
    .line 141
    move v6, v8

    .line 142
    :cond_3
    iget v8, v9, Lcom/anagh/openliquid/internal/leftpage/widgets/k;->c:I

    .line 143
    .line 144
    if-le v8, v7, :cond_4

    .line 145
    .line 146
    move v7, v8

    .line 147
    :cond_4
    :goto_2
    add-int/lit8 v5, v5, 0x1

    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_5
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 151
    .line 152
    .line 153
    move-result p0

    .line 154
    if-eqz p0, :cond_6

    .line 155
    .line 156
    goto :goto_4

    .line 157
    :cond_6
    if-ne v6, v3, :cond_7

    .line 158
    .line 159
    const/4 v6, 0x0

    .line 160
    :cond_7
    if-ne v7, v2, :cond_8

    .line 161
    .line 162
    goto :goto_3

    .line 163
    :cond_8
    move v4, v7

    .line 164
    :goto_3
    new-instance p0, Lcom/anagh/weather/k;

    .line 165
    .line 166
    invoke-direct {p0, v0, v6, v4}, Lcom/anagh/weather/k;-><init>(Ljava/util/ArrayList;II)V

    .line 167
    .line 168
    .line 169
    return-object p0

    .line 170
    :cond_9
    :goto_4
    const/4 p0, 0x0

    .line 171
    return-object p0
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
.end method

.method public static Z(Ljava/lang/String;Ljava/util/List;)Lcom/anagh/weather/l;
    .locals 9

    .line 1
    if-eqz p1, :cond_8

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_5

    .line 10
    .line 11
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    new-instance v1, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 18
    .line 19
    .line 20
    sget-object v2, Lcom/anagh/weather/WeatherFragment;->Z0:LJ4/b;

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lcom/anagh/weather/m;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    const/4 v4, 0x0

    .line 30
    :goto_0
    if-ge v4, v0, :cond_6

    .line 31
    .line 32
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    check-cast v5, Lcom/anagh/weather/model/openweathermodel/Hourly;

    .line 37
    .line 38
    if-nez v5, :cond_1

    .line 39
    .line 40
    goto :goto_4

    .line 41
    :cond_1
    new-instance v6, Lcom/anagh/openliquid/internal/leftpage/widgets/l;

    .line 42
    .line 43
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 44
    .line 45
    .line 46
    if-nez v4, :cond_2

    .line 47
    .line 48
    move-object v7, p0

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    if-eqz v2, :cond_3

    .line 51
    .line 52
    invoke-virtual {v5}, Lcom/anagh/weather/model/openweathermodel/Hourly;->getDt()J

    .line 53
    .line 54
    .line 55
    move-result-wide v7

    .line 56
    invoke-virtual {v2, v7, v8}, Lcom/anagh/weather/m;->a(J)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v7

    .line 60
    goto :goto_1

    .line 61
    :cond_3
    const-string v7, ""

    .line 62
    .line 63
    :goto_1
    iput-object v7, v6, Lcom/anagh/openliquid/internal/leftpage/widgets/l;->a:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {v5}, Lcom/anagh/weather/model/openweathermodel/Hourly;->getMain()Lcom/anagh/weather/model/openweathermodel/Main;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    new-instance v8, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    if-eqz v7, :cond_4

    .line 75
    .line 76
    invoke-virtual {v7}, Lcom/anagh/weather/model/openweathermodel/Main;->getTemp()I

    .line 77
    .line 78
    .line 79
    move-result v7

    .line 80
    goto :goto_2

    .line 81
    :cond_4
    const/4 v7, 0x0

    .line 82
    :goto_2
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const/16 v7, 0xb0

    .line 86
    .line 87
    invoke-static {v7}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v7

    .line 98
    iput-object v7, v6, Lcom/anagh/openliquid/internal/leftpage/widgets/l;->b:Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {v5}, Lcom/anagh/weather/model/openweathermodel/Hourly;->getWeather()Ljava/util/List;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    if-eqz v5, :cond_5

    .line 105
    .line 106
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 107
    .line 108
    .line 109
    move-result v7

    .line 110
    if-nez v7, :cond_5

    .line 111
    .line 112
    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v7

    .line 116
    if-eqz v7, :cond_5

    .line 117
    .line 118
    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    check-cast v5, Lcom/anagh/weather/model/openweathermodel/Weather;

    .line 123
    .line 124
    invoke-virtual {v5}, Lcom/anagh/weather/model/openweathermodel/Weather;->getId()I

    .line 125
    .line 126
    .line 127
    move-result v7

    .line 128
    invoke-virtual {v5}, Lcom/anagh/weather/model/openweathermodel/Weather;->getIcon()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    invoke-static {v7, v5}, Lcom/anagh/weather/network/n;->q(ILjava/lang/String;)I

    .line 133
    .line 134
    .line 135
    move-result v5

    .line 136
    iput v5, v6, Lcom/anagh/openliquid/internal/leftpage/widgets/l;->c:I

    .line 137
    .line 138
    goto :goto_3

    .line 139
    :cond_5
    const v5, 0x7f0800cf

    .line 140
    .line 141
    .line 142
    iput v5, v6, Lcom/anagh/openliquid/internal/leftpage/widgets/l;->c:I

    .line 143
    .line 144
    :goto_3
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    :goto_4
    add-int/lit8 v4, v4, 0x1

    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_6
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 151
    .line 152
    .line 153
    move-result p0

    .line 154
    if-eqz p0, :cond_7

    .line 155
    .line 156
    goto :goto_5

    .line 157
    :cond_7
    new-instance p0, Lcom/anagh/weather/l;

    .line 158
    .line 159
    invoke-direct {p0, v1}, Lcom/anagh/weather/l;-><init>(Ljava/util/ArrayList;)V

    .line 160
    .line 161
    .line 162
    return-object p0

    .line 163
    :cond_8
    :goto_5
    const/4 p0, 0x0

    .line 164
    return-object p0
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

.method public static a0(Lcom/anagh/weather/network/m;Ljava/lang/String;)Lcom/anagh/weather/n;
    .locals 12

    .line 1
    iget-object v0, p0, Lcom/anagh/weather/network/m;->c:Lcom/anagh/weather/model/openweathermodel/HourlyResponse;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/anagh/weather/model/openweathermodel/HourlyResponse;->getList()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {p1, v0}, Lcom/anagh/weather/WeatherFragment;->Z(Ljava/lang/String;Ljava/util/List;)Lcom/anagh/weather/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    move-object v5, p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object v5, v1

    .line 17
    :goto_0
    iget-object p1, p0, Lcom/anagh/weather/network/m;->d:Lcom/anagh/weather/model/openweathermodel/DailyResponse;

    .line 18
    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/anagh/weather/model/openweathermodel/DailyResponse;->getList()Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-static {p1}, Lcom/anagh/weather/WeatherFragment;->Y(Ljava/util/List;)Lcom/anagh/weather/k;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    :cond_1
    move-object v7, v1

    .line 30
    iget-boolean p1, p0, Lcom/anagh/weather/network/m;->e:Z

    .line 31
    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    iget-object p1, p0, Lcom/anagh/weather/network/m;->b:Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 35
    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    if-eqz v5, :cond_2

    .line 39
    .line 40
    if-eqz v7, :cond_2

    .line 41
    .line 42
    const/4 p1, 0x1

    .line 43
    const/4 v8, 0x1

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    const/4 p1, 0x0

    .line 46
    const/4 v8, 0x0

    .line 47
    :goto_1
    new-instance v2, Lcom/anagh/weather/n;

    .line 48
    .line 49
    iget-object v4, p0, Lcom/anagh/weather/network/m;->b:Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 50
    .line 51
    iget-object v6, p0, Lcom/anagh/weather/network/m;->d:Lcom/anagh/weather/model/openweathermodel/DailyResponse;

    .line 52
    .line 53
    iget-object v3, p0, Lcom/anagh/weather/network/m;->a:Ljava/lang/String;

    .line 54
    .line 55
    iget-wide v9, p0, Lcom/anagh/weather/network/m;->f:J

    .line 56
    .line 57
    iget-object v11, p0, Lcom/anagh/weather/network/m;->g:Ljava/lang/String;

    .line 58
    .line 59
    invoke-direct/range {v2 .. v11}, Lcom/anagh/weather/n;-><init>(Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/CurrentResponse;Lcom/anagh/weather/l;Lcom/anagh/weather/model/openweathermodel/DailyResponse;Lcom/anagh/weather/k;ZJLjava/lang/String;)V

    .line 60
    .line 61
    .line 62
    return-object v2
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

.method public static e0(Ljava/lang/Double;)Z
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Double;->isNaN()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Double;->isInfinite()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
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
.method public final C()V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/o;->N:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 5
    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/anagh/weather/WeatherFragment;->g0()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/anagh/weather/network/n;->v(Landroid/content/Context;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget-object v1, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 22
    .line 23
    invoke-static {v1}, Lcom/anagh/weather/network/n;->f(Landroid/content/Context;)J

    .line 24
    .line 25
    .line 26
    move-result-wide v1

    .line 27
    iget-boolean v3, p0, Lcom/anagh/weather/WeatherFragment;->G0:Z

    .line 28
    .line 29
    const/4 v4, 0x0

    .line 30
    if-eq v0, v3, :cond_1

    .line 31
    .line 32
    iput-boolean v0, p0, Lcom/anagh/weather/WeatherFragment;->G0:Z

    .line 33
    .line 34
    iput-boolean v4, p0, Lcom/anagh/weather/WeatherFragment;->Q0:Z

    .line 35
    .line 36
    iput-boolean v4, p0, Lcom/anagh/weather/WeatherFragment;->R0:Z

    .line 37
    .line 38
    iput-boolean v4, p0, Lcom/anagh/weather/WeatherFragment;->S0:Z

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/anagh/weather/WeatherFragment;->j0()V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    iget-wide v5, p0, Lcom/anagh/weather/WeatherFragment;->I0:J

    .line 45
    .line 46
    cmp-long v0, v1, v5

    .line 47
    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    iput-boolean v4, p0, Lcom/anagh/weather/WeatherFragment;->Q0:Z

    .line 51
    .line 52
    iput-boolean v4, p0, Lcom/anagh/weather/WeatherFragment;->R0:Z

    .line 53
    .line 54
    iput-boolean v4, p0, Lcom/anagh/weather/WeatherFragment;->S0:Z

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/anagh/weather/WeatherFragment;->j0()V

    .line 57
    .line 58
    .line 59
    :cond_2
    :goto_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 60
    .line 61
    .line 62
    move-result-wide v0

    .line 63
    iget-wide v2, p0, Lcom/anagh/weather/WeatherFragment;->V0:J

    .line 64
    .line 65
    sub-long v2, v0, v2

    .line 66
    .line 67
    const-wide/16 v4, 0xbb8

    .line 68
    .line 69
    cmp-long v6, v2, v4

    .line 70
    .line 71
    if-ltz v6, :cond_3

    .line 72
    .line 73
    iput-wide v0, p0, Lcom/anagh/weather/WeatherFragment;->V0:J

    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/anagh/weather/WeatherFragment;->i0()V

    .line 76
    .line 77
    .line 78
    :cond_3
    :goto_1
    return-void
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

.method public final G(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Lcom/anagh/weather/network/n;->v(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    iput-boolean p1, p0, Lcom/anagh/weather/WeatherFragment;->G0:Z

    .line 10
    .line 11
    iget-boolean p1, p0, Lcom/anagh/weather/WeatherFragment;->W0:Z

    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 16
    .line 17
    iget-object v0, p0, Lcom/anagh/weather/WeatherFragment;->X0:Landroid/content/BroadcastReceiver;

    .line 18
    .line 19
    new-instance v1, Landroid/content/IntentFilter;

    .line 20
    .line 21
    const-string v2, "com.anagh.openliquid.ACTION_WEATHER_CONFIG_CHANGED"

    .line 22
    .line 23
    invoke-direct {v1, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    const/4 v3, 0x4

    .line 28
    invoke-static {p1, v0, v1, v2, v3}, Landroid/support/v4/media/session/i;->D(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Landroid/os/Handler;I)Landroid/content/Intent;

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    iput-boolean p1, p0, Lcom/anagh/weather/WeatherFragment;->W0:Z

    .line 33
    .line 34
    :cond_0
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->F0:Landroid/content/SharedPreferences;

    .line 35
    .line 36
    if-eqz p1, :cond_1

    .line 37
    .line 38
    invoke-interface {p1, p0}, Landroid/content/SharedPreferences;->registerOnSharedPreferenceChangeListener(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->L0:Lcom/anagh/weather/network/OpenWeather;

    .line 42
    .line 43
    invoke-virtual {p1, p0}, Lcom/anagh/weather/network/OpenWeather;->registerListener(Lcom/anagh/weather/network/o;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/anagh/weather/WeatherFragment;->j0()V

    .line 47
    .line 48
    .line 49
    return-void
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

.method public final U(Lcom/anagh/weather/WeatherActivity;IJJZ)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    iget v3, v0, Lcom/anagh/weather/WeatherFragment;->T0:I

    .line 8
    .line 9
    if-ne v3, v2, :cond_0

    .line 10
    .line 11
    iget-object v3, v0, Lcom/anagh/weather/WeatherFragment;->U0:Ljava/lang/Boolean;

    .line 12
    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    move/from16 v4, p7

    .line 20
    .line 21
    if-ne v3, v4, :cond_1

    .line 22
    .line 23
    goto/16 :goto_4

    .line 24
    .line 25
    :cond_0
    move/from16 v4, p7

    .line 26
    .line 27
    :cond_1
    iput v2, v0, Lcom/anagh/weather/WeatherFragment;->T0:I

    .line 28
    .line 29
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    iput-object v3, v0, Lcom/anagh/weather/WeatherFragment;->U0:Ljava/lang/Boolean;

    .line 34
    .line 35
    invoke-virtual {v1}, Landroid/app/Activity;->isFinishing()Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-nez v3, :cond_9

    .line 40
    .line 41
    invoke-virtual {v1}, Landroid/app/Activity;->isDestroyed()Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-nez v3, :cond_9

    .line 46
    .line 47
    iget-object v3, v1, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 48
    .line 49
    if-nez v3, :cond_2

    .line 50
    .line 51
    goto/16 :goto_4

    .line 52
    .line 53
    :cond_2
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    const/16 v4, 0xb

    .line 58
    .line 59
    invoke-virtual {v3, v4}, Ljava/util/Calendar;->get(I)I

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    move-wide/from16 v6, p3

    .line 64
    .line 65
    invoke-virtual {v3, v6, v7}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v3, v4}, Ljava/util/Calendar;->get(I)I

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    move-wide/from16 v7, p5

    .line 73
    .line 74
    invoke-virtual {v3, v7, v8}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v3, v4}, Ljava/util/Calendar;->get(I)I

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    sub-int/2addr v3, v6

    .line 82
    const/4 v7, 0x6

    .line 83
    if-lez v3, :cond_3

    .line 84
    .line 85
    sub-int/2addr v5, v6

    .line 86
    int-to-float v5, v5

    .line 87
    int-to-float v3, v3

    .line 88
    div-float/2addr v5, v3

    .line 89
    goto :goto_1

    .line 90
    :cond_3
    if-le v5, v7, :cond_5

    .line 91
    .line 92
    const/16 v3, 0x12

    .line 93
    .line 94
    if-lt v5, v3, :cond_4

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_4
    const/high16 v5, 0x3f000000    # 0.5f

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_5
    :goto_0
    const/high16 v5, -0x40800000    # -1.0f

    .line 101
    .line 102
    :goto_1
    const/4 v3, 0x0

    .line 103
    const/4 v6, 0x0

    .line 104
    const/4 v8, 0x1

    .line 105
    cmpg-float v3, v5, v3

    .line 106
    .line 107
    if-ltz v3, :cond_7

    .line 108
    .line 109
    const/high16 v3, 0x3f800000    # 1.0f

    .line 110
    .line 111
    cmpl-float v3, v5, v3

    .line 112
    .line 113
    if-lez v3, :cond_6

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_6
    const/4 v3, 0x0

    .line 117
    goto :goto_3

    .line 118
    :cond_7
    :goto_2
    const/4 v3, 0x1

    .line 119
    :goto_3
    invoke-virtual {v1}, Lcom/anagh/weather/WeatherActivity;->V()V

    .line 120
    .line 121
    .line 122
    iget-object v11, v1, Lcom/anagh/weather/WeatherActivity;->b0:[I

    .line 123
    .line 124
    const/4 v13, 0x2

    .line 125
    const/16 v15, 0x3c

    .line 126
    .line 127
    const/4 v4, 0x3

    .line 128
    iget-object v14, v1, Lcom/anagh/weather/WeatherActivity;->a0:[I

    .line 129
    .line 130
    const/16 v9, 0x8

    .line 131
    .line 132
    iget-object v10, v1, Lcom/anagh/weather/WeatherActivity;->c0:[I

    .line 133
    .line 134
    const/4 v12, 0x5

    .line 135
    if-eqz v3, :cond_8

    .line 136
    .line 137
    const/16 v3, 0xc

    .line 138
    .line 139
    sparse-switch v2, :sswitch_data_0

    .line 140
    .line 141
    .line 142
    goto/16 :goto_4

    .line 143
    .line 144
    :sswitch_0
    invoke-virtual {v1, v3}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v1, v9, v8, v14}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 148
    .line 149
    .line 150
    return-void

    .line 151
    :sswitch_1
    invoke-virtual {v1, v3}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v1, v12, v6, v14}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v1}, Lcom/anagh/weather/WeatherActivity;->R()V

    .line 158
    .line 159
    .line 160
    return-void

    .line 161
    :sswitch_2
    invoke-virtual {v1, v3}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v1, v4, v6, v11}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v1}, Lcom/anagh/weather/WeatherActivity;->R()V

    .line 168
    .line 169
    .line 170
    return-void

    .line 171
    :sswitch_3
    invoke-virtual {v1, v3}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v1, v13, v6, v11}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v1}, Lcom/anagh/weather/WeatherActivity;->R()V

    .line 178
    .line 179
    .line 180
    return-void

    .line 181
    :sswitch_4
    invoke-virtual {v1, v8}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v1}, Lcom/anagh/weather/WeatherActivity;->R()V

    .line 185
    .line 186
    .line 187
    return-void

    .line 188
    :sswitch_5
    invoke-virtual {v1, v9}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v1, v7, v8, v14}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v1, v4, v6}, Lcom/anagh/weather/WeatherActivity;->T(IZ)V

    .line 195
    .line 196
    .line 197
    return-void

    .line 198
    :sswitch_6
    invoke-virtual {v1, v12}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v1, v7, v6, v14}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v1, v15}, Lcom/anagh/weather/WeatherActivity;->O(I)V

    .line 205
    .line 206
    .line 207
    return-void

    .line 208
    :sswitch_7
    invoke-virtual {v1, v13}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v1, v7, v8, v14}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 212
    .line 213
    .line 214
    return-void

    .line 215
    :sswitch_8
    invoke-virtual {v1, v4}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v1, v12, v6, v14}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 219
    .line 220
    .line 221
    const/16 v2, 0x50

    .line 222
    .line 223
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->P(I)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->N(I)V

    .line 227
    .line 228
    .line 229
    return-void

    .line 230
    :sswitch_9
    invoke-virtual {v1, v12}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v1, v12, v6, v14}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 234
    .line 235
    .line 236
    const/16 v2, 0x32

    .line 237
    .line 238
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->P(I)V

    .line 239
    .line 240
    .line 241
    const/16 v2, 0x1e

    .line 242
    .line 243
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->N(I)V

    .line 244
    .line 245
    .line 246
    return-void

    .line 247
    :sswitch_a
    const/16 v2, 0x50

    .line 248
    .line 249
    invoke-virtual {v1, v12}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v1, v12, v6, v14}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->O(I)V

    .line 256
    .line 257
    .line 258
    return-void

    .line 259
    :sswitch_b
    invoke-virtual {v1, v12}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v1, v12, v6, v14}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 263
    .line 264
    .line 265
    const/16 v2, 0x64

    .line 266
    .line 267
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->P(I)V

    .line 268
    .line 269
    .line 270
    return-void

    .line 271
    :sswitch_c
    invoke-virtual {v1, v12}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v1, v12, v6, v14}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 275
    .line 276
    .line 277
    const/16 v2, 0x32

    .line 278
    .line 279
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->P(I)V

    .line 280
    .line 281
    .line 282
    return-void

    .line 283
    :sswitch_d
    const/16 v2, 0x32

    .line 284
    .line 285
    invoke-virtual {v1, v4}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v1, v9, v6, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->N(I)V

    .line 292
    .line 293
    .line 294
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->P(I)V

    .line 295
    .line 296
    .line 297
    return-void

    .line 298
    :sswitch_e
    invoke-virtual {v1, v4}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {v1, v9, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 302
    .line 303
    .line 304
    const/16 v2, 0x96

    .line 305
    .line 306
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->N(I)V

    .line 307
    .line 308
    .line 309
    return-void

    .line 310
    :sswitch_f
    const/16 v2, 0xb

    .line 311
    .line 312
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 313
    .line 314
    .line 315
    const/16 v3, 0xa

    .line 316
    .line 317
    invoke-virtual {v1, v3, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 318
    .line 319
    .line 320
    const/16 v4, 0x64

    .line 321
    .line 322
    invoke-virtual {v1, v4}, Lcom/anagh/weather/WeatherActivity;->N(I)V

    .line 323
    .line 324
    .line 325
    return-void

    .line 326
    :sswitch_10
    const/16 v3, 0xa

    .line 327
    .line 328
    invoke-virtual {v1, v3}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {v1, v7, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v1, v15}, Lcom/anagh/weather/WeatherActivity;->N(I)V

    .line 335
    .line 336
    .line 337
    return-void

    .line 338
    :sswitch_11
    const/16 v2, 0xb

    .line 339
    .line 340
    const/16 v4, 0x64

    .line 341
    .line 342
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 343
    .line 344
    .line 345
    invoke-virtual {v1, v9, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 346
    .line 347
    .line 348
    invoke-virtual {v1, v4}, Lcom/anagh/weather/WeatherActivity;->M(I)V

    .line 349
    .line 350
    .line 351
    const/16 v2, 0x32

    .line 352
    .line 353
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->N(I)V

    .line 354
    .line 355
    .line 356
    return-void

    .line 357
    :sswitch_12
    const/16 v2, 0x32

    .line 358
    .line 359
    const/16 v3, 0xa

    .line 360
    .line 361
    invoke-virtual {v1, v3}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {v1, v7, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->M(I)V

    .line 368
    .line 369
    .line 370
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->N(I)V

    .line 371
    .line 372
    .line 373
    return-void

    .line 374
    :sswitch_13
    const/16 v2, 0xb

    .line 375
    .line 376
    const/16 v3, 0xa

    .line 377
    .line 378
    const/16 v4, 0x64

    .line 379
    .line 380
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 381
    .line 382
    .line 383
    invoke-virtual {v1, v3, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v1, v4}, Lcom/anagh/weather/WeatherActivity;->M(I)V

    .line 387
    .line 388
    .line 389
    return-void

    .line 390
    :sswitch_14
    const/16 v3, 0xa

    .line 391
    .line 392
    invoke-virtual {v1, v3}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {v1, v7, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 396
    .line 397
    .line 398
    invoke-virtual {v1, v15}, Lcom/anagh/weather/WeatherActivity;->M(I)V

    .line 399
    .line 400
    .line 401
    return-void

    .line 402
    :sswitch_15
    const/16 v2, 0x9

    .line 403
    .line 404
    const/16 v3, 0xa

    .line 405
    .line 406
    const/16 v4, 0x64

    .line 407
    .line 408
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 409
    .line 410
    .line 411
    invoke-virtual {v1, v3, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 412
    .line 413
    .line 414
    invoke-virtual {v1, v12, v8}, Lcom/anagh/weather/WeatherActivity;->T(IZ)V

    .line 415
    .line 416
    .line 417
    invoke-virtual {v1, v4}, Lcom/anagh/weather/WeatherActivity;->M(I)V

    .line 418
    .line 419
    .line 420
    return-void

    .line 421
    :sswitch_16
    const/16 v2, 0x9

    .line 422
    .line 423
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 424
    .line 425
    .line 426
    invoke-virtual {v1, v7, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 427
    .line 428
    .line 429
    invoke-virtual {v1, v4, v8}, Lcom/anagh/weather/WeatherActivity;->T(IZ)V

    .line 430
    .line 431
    .line 432
    invoke-virtual {v1, v15}, Lcom/anagh/weather/WeatherActivity;->M(I)V

    .line 433
    .line 434
    .line 435
    return-void

    .line 436
    :sswitch_17
    invoke-virtual {v1, v9}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 437
    .line 438
    .line 439
    invoke-virtual {v1, v9}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 440
    .line 441
    .line 442
    invoke-virtual {v1, v7, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 443
    .line 444
    .line 445
    invoke-virtual {v1, v13, v8}, Lcom/anagh/weather/WeatherActivity;->T(IZ)V

    .line 446
    .line 447
    .line 448
    return-void

    .line 449
    :sswitch_18
    invoke-virtual {v1, v9}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 450
    .line 451
    .line 452
    invoke-virtual {v1, v9, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 453
    .line 454
    .line 455
    invoke-virtual {v1, v12, v8}, Lcom/anagh/weather/WeatherActivity;->T(IZ)V

    .line 456
    .line 457
    .line 458
    return-void

    .line 459
    :sswitch_19
    const/16 v2, 0x9

    .line 460
    .line 461
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 462
    .line 463
    .line 464
    const/16 v3, 0xa

    .line 465
    .line 466
    invoke-virtual {v1, v3, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 467
    .line 468
    .line 469
    invoke-virtual {v1, v12, v8}, Lcom/anagh/weather/WeatherActivity;->T(IZ)V

    .line 470
    .line 471
    .line 472
    const/16 v2, 0x96

    .line 473
    .line 474
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->N(I)V

    .line 475
    .line 476
    .line 477
    return-void

    .line 478
    :sswitch_1a
    const/16 v2, 0x9

    .line 479
    .line 480
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 481
    .line 482
    .line 483
    invoke-virtual {v1, v9, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 484
    .line 485
    .line 486
    invoke-virtual {v1, v4, v8}, Lcom/anagh/weather/WeatherActivity;->T(IZ)V

    .line 487
    .line 488
    .line 489
    const/16 v2, 0x32

    .line 490
    .line 491
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->N(I)V

    .line 492
    .line 493
    .line 494
    return-void

    .line 495
    :cond_8
    const/16 v3, 0xd

    .line 496
    .line 497
    sparse-switch v2, :sswitch_data_1

    .line 498
    .line 499
    .line 500
    goto/16 :goto_4

    .line 501
    .line 502
    :sswitch_1b
    const/16 v2, 0xf

    .line 503
    .line 504
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 505
    .line 506
    .line 507
    invoke-virtual {v1, v9, v8, v14}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 508
    .line 509
    .line 510
    return-void

    .line 511
    :sswitch_1c
    const/16 v2, 0xe

    .line 512
    .line 513
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 514
    .line 515
    .line 516
    invoke-virtual {v1, v5}, Lcom/anagh/weather/WeatherActivity;->S(F)V

    .line 517
    .line 518
    .line 519
    invoke-virtual {v1, v12, v6, v14}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 520
    .line 521
    .line 522
    return-void

    .line 523
    :sswitch_1d
    invoke-virtual {v1, v3}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 524
    .line 525
    .line 526
    invoke-virtual {v1, v5}, Lcom/anagh/weather/WeatherActivity;->S(F)V

    .line 527
    .line 528
    .line 529
    invoke-virtual {v1, v4, v6, v11}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 530
    .line 531
    .line 532
    return-void

    .line 533
    :sswitch_1e
    invoke-virtual {v1, v3}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 534
    .line 535
    .line 536
    invoke-virtual {v1, v5}, Lcom/anagh/weather/WeatherActivity;->S(F)V

    .line 537
    .line 538
    .line 539
    invoke-virtual {v1, v13, v6, v11}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 540
    .line 541
    .line 542
    return-void

    .line 543
    :sswitch_1f
    invoke-virtual {v1, v6}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 544
    .line 545
    .line 546
    invoke-virtual {v1, v5}, Lcom/anagh/weather/WeatherActivity;->S(F)V

    .line 547
    .line 548
    .line 549
    return-void

    .line 550
    :sswitch_20
    invoke-virtual {v1, v9}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 551
    .line 552
    .line 553
    invoke-virtual {v1, v7, v8, v14}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 554
    .line 555
    .line 556
    invoke-virtual {v1, v4, v6}, Lcom/anagh/weather/WeatherActivity;->T(IZ)V

    .line 557
    .line 558
    .line 559
    return-void

    .line 560
    :sswitch_21
    invoke-virtual {v1, v12}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 561
    .line 562
    .line 563
    invoke-virtual {v1, v7, v6, v14}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 564
    .line 565
    .line 566
    invoke-virtual {v1, v15}, Lcom/anagh/weather/WeatherActivity;->O(I)V

    .line 567
    .line 568
    .line 569
    return-void

    .line 570
    :sswitch_22
    invoke-virtual {v1, v13}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 571
    .line 572
    .line 573
    invoke-virtual {v1, v7, v8, v14}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 574
    .line 575
    .line 576
    return-void

    .line 577
    :sswitch_23
    invoke-virtual {v1, v4}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 578
    .line 579
    .line 580
    invoke-virtual {v1, v12, v6, v14}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 581
    .line 582
    .line 583
    const/16 v2, 0x50

    .line 584
    .line 585
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->P(I)V

    .line 586
    .line 587
    .line 588
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->N(I)V

    .line 589
    .line 590
    .line 591
    return-void

    .line 592
    :sswitch_24
    invoke-virtual {v1, v12}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 593
    .line 594
    .line 595
    invoke-virtual {v1, v12, v6, v14}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 596
    .line 597
    .line 598
    const/16 v2, 0x32

    .line 599
    .line 600
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->P(I)V

    .line 601
    .line 602
    .line 603
    const/16 v2, 0x1e

    .line 604
    .line 605
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->N(I)V

    .line 606
    .line 607
    .line 608
    return-void

    .line 609
    :sswitch_25
    const/16 v2, 0x50

    .line 610
    .line 611
    invoke-virtual {v1, v12}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 612
    .line 613
    .line 614
    invoke-virtual {v1, v12, v6, v14}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 615
    .line 616
    .line 617
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->O(I)V

    .line 618
    .line 619
    .line 620
    return-void

    .line 621
    :sswitch_26
    invoke-virtual {v1, v12}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 622
    .line 623
    .line 624
    invoke-virtual {v1, v12, v6, v14}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 625
    .line 626
    .line 627
    const/16 v2, 0x64

    .line 628
    .line 629
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->P(I)V

    .line 630
    .line 631
    .line 632
    return-void

    .line 633
    :sswitch_27
    invoke-virtual {v1, v12}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 634
    .line 635
    .line 636
    invoke-virtual {v1, v12, v6, v14}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 637
    .line 638
    .line 639
    const/16 v2, 0x32

    .line 640
    .line 641
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->P(I)V

    .line 642
    .line 643
    .line 644
    return-void

    .line 645
    :sswitch_28
    const/16 v2, 0x32

    .line 646
    .line 647
    invoke-virtual {v1, v4}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 648
    .line 649
    .line 650
    invoke-virtual {v1, v9, v6, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 651
    .line 652
    .line 653
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->N(I)V

    .line 654
    .line 655
    .line 656
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->P(I)V

    .line 657
    .line 658
    .line 659
    return-void

    .line 660
    :sswitch_29
    invoke-virtual {v1, v4}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 661
    .line 662
    .line 663
    invoke-virtual {v1, v9, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 664
    .line 665
    .line 666
    const/16 v2, 0x96

    .line 667
    .line 668
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->N(I)V

    .line 669
    .line 670
    .line 671
    return-void

    .line 672
    :sswitch_2a
    const/16 v2, 0xb

    .line 673
    .line 674
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 675
    .line 676
    .line 677
    const/16 v3, 0xa

    .line 678
    .line 679
    invoke-virtual {v1, v3, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 680
    .line 681
    .line 682
    const/16 v4, 0x64

    .line 683
    .line 684
    invoke-virtual {v1, v4}, Lcom/anagh/weather/WeatherActivity;->N(I)V

    .line 685
    .line 686
    .line 687
    return-void

    .line 688
    :sswitch_2b
    const/16 v3, 0xa

    .line 689
    .line 690
    invoke-virtual {v1, v3}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 691
    .line 692
    .line 693
    invoke-virtual {v1, v7, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 694
    .line 695
    .line 696
    invoke-virtual {v1, v15}, Lcom/anagh/weather/WeatherActivity;->N(I)V

    .line 697
    .line 698
    .line 699
    return-void

    .line 700
    :sswitch_2c
    const/16 v2, 0xb

    .line 701
    .line 702
    const/16 v4, 0x64

    .line 703
    .line 704
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 705
    .line 706
    .line 707
    invoke-virtual {v1, v9, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 708
    .line 709
    .line 710
    invoke-virtual {v1, v4}, Lcom/anagh/weather/WeatherActivity;->M(I)V

    .line 711
    .line 712
    .line 713
    const/16 v2, 0x32

    .line 714
    .line 715
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->N(I)V

    .line 716
    .line 717
    .line 718
    return-void

    .line 719
    :sswitch_2d
    const/16 v2, 0x32

    .line 720
    .line 721
    const/16 v3, 0xa

    .line 722
    .line 723
    invoke-virtual {v1, v3}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 724
    .line 725
    .line 726
    invoke-virtual {v1, v7, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 727
    .line 728
    .line 729
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->M(I)V

    .line 730
    .line 731
    .line 732
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->N(I)V

    .line 733
    .line 734
    .line 735
    return-void

    .line 736
    :sswitch_2e
    const/16 v2, 0xb

    .line 737
    .line 738
    const/16 v3, 0xa

    .line 739
    .line 740
    const/16 v4, 0x64

    .line 741
    .line 742
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 743
    .line 744
    .line 745
    invoke-virtual {v1, v3, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 746
    .line 747
    .line 748
    invoke-virtual {v1, v4}, Lcom/anagh/weather/WeatherActivity;->M(I)V

    .line 749
    .line 750
    .line 751
    return-void

    .line 752
    :sswitch_2f
    const/16 v3, 0xa

    .line 753
    .line 754
    invoke-virtual {v1, v3}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 755
    .line 756
    .line 757
    invoke-virtual {v1, v7, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 758
    .line 759
    .line 760
    invoke-virtual {v1, v15}, Lcom/anagh/weather/WeatherActivity;->M(I)V

    .line 761
    .line 762
    .line 763
    return-void

    .line 764
    :sswitch_30
    const/16 v2, 0x9

    .line 765
    .line 766
    const/16 v3, 0xa

    .line 767
    .line 768
    const/16 v4, 0x64

    .line 769
    .line 770
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 771
    .line 772
    .line 773
    invoke-virtual {v1, v3, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 774
    .line 775
    .line 776
    invoke-virtual {v1, v12, v8}, Lcom/anagh/weather/WeatherActivity;->T(IZ)V

    .line 777
    .line 778
    .line 779
    invoke-virtual {v1, v4}, Lcom/anagh/weather/WeatherActivity;->M(I)V

    .line 780
    .line 781
    .line 782
    return-void

    .line 783
    :sswitch_31
    const/16 v2, 0x9

    .line 784
    .line 785
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 786
    .line 787
    .line 788
    invoke-virtual {v1, v7, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 789
    .line 790
    .line 791
    invoke-virtual {v1, v4, v8}, Lcom/anagh/weather/WeatherActivity;->T(IZ)V

    .line 792
    .line 793
    .line 794
    invoke-virtual {v1, v15}, Lcom/anagh/weather/WeatherActivity;->M(I)V

    .line 795
    .line 796
    .line 797
    return-void

    .line 798
    :sswitch_32
    invoke-virtual {v1, v9}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 799
    .line 800
    .line 801
    invoke-virtual {v1, v9}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 802
    .line 803
    .line 804
    invoke-virtual {v1, v7, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 805
    .line 806
    .line 807
    invoke-virtual {v1, v13, v8}, Lcom/anagh/weather/WeatherActivity;->T(IZ)V

    .line 808
    .line 809
    .line 810
    return-void

    .line 811
    :sswitch_33
    invoke-virtual {v1, v9}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 812
    .line 813
    .line 814
    invoke-virtual {v1, v9, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 815
    .line 816
    .line 817
    invoke-virtual {v1, v12, v8}, Lcom/anagh/weather/WeatherActivity;->T(IZ)V

    .line 818
    .line 819
    .line 820
    return-void

    .line 821
    :sswitch_34
    const/16 v2, 0x9

    .line 822
    .line 823
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 824
    .line 825
    .line 826
    const/16 v3, 0xa

    .line 827
    .line 828
    invoke-virtual {v1, v3, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 829
    .line 830
    .line 831
    invoke-virtual {v1, v12, v8}, Lcom/anagh/weather/WeatherActivity;->T(IZ)V

    .line 832
    .line 833
    .line 834
    const/16 v2, 0x96

    .line 835
    .line 836
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->N(I)V

    .line 837
    .line 838
    .line 839
    return-void

    .line 840
    :sswitch_35
    const/16 v2, 0x9

    .line 841
    .line 842
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->W(I)V

    .line 843
    .line 844
    .line 845
    invoke-virtual {v1, v9, v8, v10}, Lcom/anagh/weather/WeatherActivity;->L(IZ[I)V

    .line 846
    .line 847
    .line 848
    invoke-virtual {v1, v4, v8}, Lcom/anagh/weather/WeatherActivity;->T(IZ)V

    .line 849
    .line 850
    .line 851
    const/16 v2, 0x32

    .line 852
    .line 853
    invoke-virtual {v1, v2}, Lcom/anagh/weather/WeatherActivity;->N(I)V

    .line 854
    .line 855
    .line 856
    :cond_9
    :goto_4
    return-void

    .line 857
    :sswitch_data_0
    .sparse-switch
        0xc8 -> :sswitch_1a
        0xc9 -> :sswitch_19
        0xca -> :sswitch_19
        0xd2 -> :sswitch_18
        0xd3 -> :sswitch_18
        0xd4 -> :sswitch_18
        0xdd -> :sswitch_17
        0xe6 -> :sswitch_16
        0xe7 -> :sswitch_15
        0xe8 -> :sswitch_15
        0x12c -> :sswitch_14
        0x12d -> :sswitch_13
        0x12e -> :sswitch_13
        0x136 -> :sswitch_12
        0x137 -> :sswitch_11
        0x138 -> :sswitch_11
        0x139 -> :sswitch_11
        0x13a -> :sswitch_11
        0x141 -> :sswitch_11
        0x1f4 -> :sswitch_10
        0x1f5 -> :sswitch_10
        0x1f6 -> :sswitch_f
        0x1f7 -> :sswitch_f
        0x1f8 -> :sswitch_e
        0x1ff -> :sswitch_d
        0x208 -> :sswitch_10
        0x209 -> :sswitch_f
        0x20a -> :sswitch_e
        0x213 -> :sswitch_e
        0x258 -> :sswitch_c
        0x259 -> :sswitch_b
        0x25a -> :sswitch_b
        0x263 -> :sswitch_a
        0x264 -> :sswitch_a
        0x265 -> :sswitch_a
        0x267 -> :sswitch_9
        0x268 -> :sswitch_8
        0x26c -> :sswitch_8
        0x26d -> :sswitch_8
        0x26e -> :sswitch_8
        0x2bd -> :sswitch_7
        0x2c7 -> :sswitch_7
        0x2d1 -> :sswitch_7
        0x2db -> :sswitch_7
        0x2e5 -> :sswitch_7
        0x2ef -> :sswitch_7
        0x2f9 -> :sswitch_7
        0x2fa -> :sswitch_7
        0x303 -> :sswitch_6
        0x30d -> :sswitch_5
        0x320 -> :sswitch_4
        0x321 -> :sswitch_3
        0x322 -> :sswitch_2
        0x323 -> :sswitch_1
        0x324 -> :sswitch_0
    .end sparse-switch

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
    :sswitch_data_1
    .sparse-switch
        0xc8 -> :sswitch_35
        0xc9 -> :sswitch_34
        0xca -> :sswitch_34
        0xd2 -> :sswitch_33
        0xd3 -> :sswitch_33
        0xd4 -> :sswitch_33
        0xdd -> :sswitch_32
        0xe6 -> :sswitch_31
        0xe7 -> :sswitch_30
        0xe8 -> :sswitch_30
        0x12c -> :sswitch_2f
        0x12d -> :sswitch_2e
        0x12e -> :sswitch_2e
        0x136 -> :sswitch_2d
        0x137 -> :sswitch_2c
        0x138 -> :sswitch_2c
        0x139 -> :sswitch_2c
        0x13a -> :sswitch_2c
        0x141 -> :sswitch_2c
        0x1f4 -> :sswitch_2b
        0x1f5 -> :sswitch_2b
        0x1f6 -> :sswitch_2a
        0x1f7 -> :sswitch_2a
        0x1f8 -> :sswitch_29
        0x1ff -> :sswitch_28
        0x208 -> :sswitch_2b
        0x209 -> :sswitch_2a
        0x20a -> :sswitch_29
        0x213 -> :sswitch_29
        0x258 -> :sswitch_27
        0x259 -> :sswitch_26
        0x25a -> :sswitch_26
        0x263 -> :sswitch_25
        0x264 -> :sswitch_25
        0x265 -> :sswitch_25
        0x267 -> :sswitch_24
        0x268 -> :sswitch_23
        0x26c -> :sswitch_23
        0x26d -> :sswitch_23
        0x26e -> :sswitch_23
        0x2bd -> :sswitch_22
        0x2c7 -> :sswitch_22
        0x2d1 -> :sswitch_22
        0x2db -> :sswitch_22
        0x2e5 -> :sswitch_22
        0x2ef -> :sswitch_22
        0x2f9 -> :sswitch_22
        0x2fa -> :sswitch_22
        0x303 -> :sswitch_21
        0x30d -> :sswitch_20
        0x320 -> :sswitch_1f
        0x321 -> :sswitch_1e
        0x322 -> :sswitch_1d
        0x323 -> :sswitch_1c
        0x324 -> :sswitch_1b
    .end sparse-switch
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
    .line 1341
    .line 1342
    .line 1343
    .line 1344
    .line 1345
    .line 1346
    .line 1347
    .line 1348
    .line 1349
    .line 1350
    .line 1351
    .line 1352
    .line 1353
    .line 1354
    .line 1355
    .line 1356
    .line 1357
    .line 1358
    .line 1359
    .line 1360
    .line 1361
    .line 1362
    .line 1363
    .line 1364
    .line 1365
    .line 1366
    .line 1367
    .line 1368
    .line 1369
    .line 1370
    .line 1371
    .line 1372
    .line 1373
    .line 1374
    .line 1375
    .line 1376
    .line 1377
    .line 1378
    .line 1379
    .line 1380
    .line 1381
    .line 1382
    .line 1383
    .line 1384
    .line 1385
    .line 1386
    .line 1387
    .line 1388
    .line 1389
    .line 1390
    .line 1391
    .line 1392
    .line 1393
    .line 1394
    .line 1395
    .line 1396
    .line 1397
    .line 1398
    .line 1399
    .line 1400
    .line 1401
    .line 1402
    .line 1403
    .line 1404
    .line 1405
    .line 1406
    .line 1407
    .line 1408
    .line 1409
    .line 1410
    .line 1411
    .line 1412
    .line 1413
    .line 1414
    .line 1415
    .line 1416
    .line 1417
    .line 1418
    .line 1419
    .line 1420
    .line 1421
    .line 1422
    .line 1423
    .line 1424
    .line 1425
    .line 1426
    .line 1427
    .line 1428
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    .line 1443
    .line 1444
    .line 1445
    .line 1446
    .line 1447
    .line 1448
    .line 1449
    .line 1450
    .line 1451
    .line 1452
    .line 1453
    .line 1454
    .line 1455
    .line 1456
    .line 1457
    .line 1458
    .line 1459
    .line 1460
    .line 1461
    .line 1462
    .line 1463
    .line 1464
    .line 1465
    .line 1466
    .line 1467
    .line 1468
    .line 1469
    .line 1470
    .line 1471
    .line 1472
    .line 1473
    .line 1474
    .line 1475
    .line 1476
    .line 1477
    .line 1478
    .line 1479
    .line 1480
    .line 1481
    .line 1482
    .line 1483
    .line 1484
    .line 1485
    .line 1486
    .line 1487
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
    .line 1529
    .line 1530
    .line 1531
    .line 1532
    .line 1533
    .line 1534
    .line 1535
    .line 1536
    .line 1537
    .line 1538
    .line 1539
    .line 1540
    .line 1541
    .line 1542
    .line 1543
    .line 1544
    .line 1545
    .line 1546
    .line 1547
    .line 1548
    .line 1549
    .line 1550
    .line 1551
    .line 1552
    .line 1553
    .line 1554
    .line 1555
    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
    .line 1833
    .line 1834
    .line 1835
    .line 1836
    .line 1837
    .line 1838
    .line 1839
    .line 1840
    .line 1841
    .line 1842
    .line 1843
    .line 1844
    .line 1845
    .line 1846
    .line 1847
    .line 1848
    .line 1849
    .line 1850
    .line 1851
    .line 1852
    .line 1853
    .line 1854
    .line 1855
.end method

.method public final V(Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/CurrentResponse;)V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v9, 0x0

    .line 4
    invoke-virtual {v1}, Lcom/anagh/weather/WeatherFragment;->g0()Z

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    goto/16 :goto_11

    .line 11
    .line 12
    :cond_0
    :try_start_0
    invoke-virtual/range {p2 .. p2}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getSys()Lcom/anagh/weather/model/openweathermodel/CurrentResponse$Sys;

    .line 13
    .line 14
    .line 15
    move-result-object v10

    .line 16
    invoke-virtual/range {p2 .. p2}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getMain()Lcom/anagh/weather/model/openweathermodel/Main;

    .line 17
    .line 18
    .line 19
    move-result-object v11

    .line 20
    invoke-virtual/range {p2 .. p2}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getWind()Lcom/anagh/weather/model/openweathermodel/Wind;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual/range {p2 .. p2}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getClouds()Lcom/anagh/weather/model/openweathermodel/Clouds;

    .line 25
    .line 26
    .line 27
    move-result-object v12

    .line 28
    invoke-virtual/range {p2 .. p2}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getWeather()Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-static/range {p1 .. p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-nez v4, :cond_1

    .line 37
    .line 38
    move-object/from16 v4, p1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-virtual/range {p2 .. p2}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getName()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-nez v4, :cond_2

    .line 50
    .line 51
    invoke-virtual/range {p2 .. p2}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getName()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    goto :goto_0

    .line 56
    :catchall_0
    move-exception v0

    .line 57
    goto/16 :goto_10

    .line 58
    .line 59
    :cond_2
    if-eqz v10, :cond_3

    .line 60
    .line 61
    invoke-virtual {v10}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse$Sys;->getCountry()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    goto :goto_0

    .line 66
    :cond_3
    const-string v4, ""

    .line 67
    .line 68
    :goto_0
    iget-object v5, v1, Lcom/anagh/weather/WeatherFragment;->e0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 69
    .line 70
    invoke-virtual {v5, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 71
    .line 72
    .line 73
    if-eqz v10, :cond_4

    .line 74
    .line 75
    invoke-virtual {v10}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse$Sys;->getSunrise()J

    .line 76
    .line 77
    .line 78
    move-result-wide v6

    .line 79
    goto :goto_1

    .line 80
    :cond_4
    const-wide/16 v6, 0x0

    .line 81
    .line 82
    :goto_1
    if-eqz v10, :cond_5

    .line 83
    .line 84
    invoke-virtual {v10}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse$Sys;->getSunset()J

    .line 85
    .line 86
    .line 87
    move-result-wide v13

    .line 88
    :goto_2
    const-wide/16 v15, 0x0

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_5
    const-wide/16 v13, 0x0

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :goto_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 95
    .line 96
    .line 97
    move-result-wide v4

    .line 98
    iget-object v8, v1, Lcom/anagh/weather/WeatherFragment;->O0:Ljava/util/Calendar;

    .line 99
    .line 100
    invoke-virtual {v8, v4, v5}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 101
    .line 102
    .line 103
    const/16 v4, 0xb

    .line 104
    .line 105
    invoke-virtual {v8, v4}, Ljava/util/Calendar;->get(I)I

    .line 106
    .line 107
    .line 108
    move-result v5

    .line 109
    mul-int/lit8 v5, v5, 0x3c

    .line 110
    .line 111
    move-wide/from16 v17, v15

    .line 112
    .line 113
    const/16 v15, 0xc

    .line 114
    .line 115
    invoke-virtual {v8, v15}, Ljava/util/Calendar;->get(I)I

    .line 116
    .line 117
    .line 118
    move-result v16

    .line 119
    add-int v5, v16, v5

    .line 120
    .line 121
    cmp-long v16, v6, v17

    .line 122
    .line 123
    if-lez v16, :cond_8

    .line 124
    .line 125
    cmp-long v16, v13, v17

    .line 126
    .line 127
    if-lez v16, :cond_8

    .line 128
    .line 129
    invoke-virtual {v8, v6, v7}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v8, v4}, Ljava/util/Calendar;->get(I)I

    .line 133
    .line 134
    .line 135
    move-result v16

    .line 136
    mul-int/lit8 v16, v16, 0x3c

    .line 137
    .line 138
    invoke-virtual {v8, v15}, Ljava/util/Calendar;->get(I)I

    .line 139
    .line 140
    .line 141
    move-result v17

    .line 142
    const/16 v18, 0x1

    .line 143
    .line 144
    add-int v0, v17, v16

    .line 145
    .line 146
    invoke-virtual {v8, v13, v14}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v8, v4}, Ljava/util/Calendar;->get(I)I

    .line 150
    .line 151
    .line 152
    move-result v4

    .line 153
    mul-int/lit8 v4, v4, 0x3c

    .line 154
    .line 155
    invoke-virtual {v8, v15}, Ljava/util/Calendar;->get(I)I

    .line 156
    .line 157
    .line 158
    move-result v8

    .line 159
    add-int/2addr v8, v4

    .line 160
    if-le v8, v0, :cond_9

    .line 161
    .line 162
    if-lt v5, v0, :cond_7

    .line 163
    .line 164
    if-le v5, v8, :cond_6

    .line 165
    .line 166
    goto :goto_4

    .line 167
    :cond_6
    const/4 v8, 0x0

    .line 168
    goto :goto_5

    .line 169
    :cond_7
    :goto_4
    const/4 v8, 0x1

    .line 170
    goto :goto_5

    .line 171
    :cond_8
    const/16 v18, 0x1

    .line 172
    .line 173
    :cond_9
    div-int/lit8 v5, v5, 0x3c

    .line 174
    .line 175
    const/4 v0, 0x6

    .line 176
    if-le v5, v0, :cond_7

    .line 177
    .line 178
    const/16 v0, 0x12

    .line 179
    .line 180
    if-lt v5, v0, :cond_6

    .line 181
    .line 182
    goto :goto_4

    .line 183
    :goto_5
    if-eqz v2, :cond_b

    .line 184
    .line 185
    invoke-virtual {v2}, Lcom/anagh/weather/model/openweathermodel/Wind;->getSpeed()D

    .line 186
    .line 187
    .line 188
    move-result-wide v4

    .line 189
    iget-boolean v0, v1, Lcom/anagh/weather/WeatherFragment;->G0:Z

    .line 190
    .line 191
    if-eqz v0, :cond_a

    .line 192
    .line 193
    const-wide v15, 0x400ccccccccccccdL    # 3.6

    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    goto :goto_6

    .line 199
    :cond_a
    const-wide v15, 0x3ff9bfdf7e8038a0L    # 1.609344

    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    :goto_6
    mul-double v4, v4, v15

    .line 205
    .line 206
    invoke-static {v4, v5}, Ljava/lang/Math;->round(D)J

    .line 207
    .line 208
    .line 209
    move-result-wide v4

    .line 210
    long-to-int v0, v4

    .line 211
    goto :goto_7

    .line 212
    :cond_b
    const/4 v0, 0x0

    .line 213
    :goto_7
    if-eqz v2, :cond_c

    .line 214
    .line 215
    invoke-virtual {v2}, Lcom/anagh/weather/model/openweathermodel/Wind;->getDeg()I

    .line 216
    .line 217
    .line 218
    move-result v2

    .line 219
    move v15, v2

    .line 220
    goto :goto_8

    .line 221
    :cond_c
    const/4 v15, 0x0

    .line 222
    :goto_8
    const/16 v16, 0xb0

    .line 223
    .line 224
    if-eqz v3, :cond_f

    .line 225
    .line 226
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 227
    .line 228
    .line 229
    move-result v2

    .line 230
    if-nez v2, :cond_f

    .line 231
    .line 232
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    move-object/from16 v17, v2

    .line 237
    .line 238
    check-cast v17, Lcom/anagh/weather/model/openweathermodel/Weather;

    .line 239
    .line 240
    if-eqz v17, :cond_f

    .line 241
    .line 242
    invoke-virtual {v1}, Landroidx/fragment/app/o;->k()Landroidx/fragment/app/FragmentActivity;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    instance-of v3, v2, Lcom/anagh/weather/WeatherActivity;

    .line 247
    .line 248
    if-eqz v3, :cond_d

    .line 249
    .line 250
    check-cast v2, Lcom/anagh/weather/WeatherActivity;

    .line 251
    .line 252
    invoke-virtual/range {v17 .. v17}, Lcom/anagh/weather/model/openweathermodel/Weather;->getId()I

    .line 253
    .line 254
    .line 255
    move-result v3

    .line 256
    invoke-virtual/range {p2 .. p2}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getDt()J

    .line 257
    .line 258
    .line 259
    move-wide v4, v6

    .line 260
    move-wide v6, v13

    .line 261
    invoke-virtual/range {v1 .. v8}, Lcom/anagh/weather/WeatherFragment;->U(Lcom/anagh/weather/WeatherActivity;IJJZ)V

    .line 262
    .line 263
    .line 264
    goto :goto_9

    .line 265
    :cond_d
    move-wide v4, v6

    .line 266
    move-wide v6, v13

    .line 267
    :goto_9
    invoke-virtual/range {v17 .. v17}, Lcom/anagh/weather/model/openweathermodel/Weather;->getDescription()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v2

    .line 271
    iget-object v3, v1, Lcom/anagh/weather/WeatherFragment;->f0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 272
    .line 273
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 274
    .line 275
    .line 276
    if-eqz v11, :cond_e

    .line 277
    .line 278
    invoke-virtual {v11}, Lcom/anagh/weather/model/openweathermodel/Main;->getTemp()I

    .line 279
    .line 280
    .line 281
    move-result v3

    .line 282
    iget-object v13, v1, Lcom/anagh/weather/WeatherFragment;->j0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 283
    .line 284
    new-instance v14, Ljava/lang/StringBuilder;

    .line 285
    .line 286
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v14, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 290
    .line 291
    .line 292
    invoke-static/range {v16 .. v16}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v3

    .line 296
    invoke-virtual {v14, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 297
    .line 298
    .line 299
    const-string v3, " | "

    .line 300
    .line 301
    invoke-virtual {v14, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 302
    .line 303
    .line 304
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v3

    .line 311
    invoke-virtual {v13, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 312
    .line 313
    .line 314
    iget-object v3, v1, Lcom/anagh/weather/WeatherFragment;->i0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 315
    .line 316
    invoke-static {v15}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v13

    .line 320
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v14

    .line 324
    const/16 v17, 0x0

    .line 325
    .line 326
    new-instance v9, Ljava/lang/StringBuilder;

    .line 327
    .line 328
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 329
    .line 330
    .line 331
    move-object/from16 p1, v2

    .line 332
    .line 333
    invoke-virtual {v11}, Lcom/anagh/weather/model/openweathermodel/Main;->getTempMax()I

    .line 334
    .line 335
    .line 336
    move-result v2

    .line 337
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    invoke-static/range {v16 .. v16}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 345
    .line 346
    .line 347
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v2

    .line 351
    new-instance v9, Ljava/lang/StringBuilder;

    .line 352
    .line 353
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 354
    .line 355
    .line 356
    move-object/from16 v19, v2

    .line 357
    .line 358
    invoke-virtual {v11}, Lcom/anagh/weather/model/openweathermodel/Main;->getTempMin()I

    .line 359
    .line 360
    .line 361
    move-result v2

    .line 362
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 363
    .line 364
    .line 365
    invoke-static/range {v16 .. v16}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v2

    .line 369
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 370
    .line 371
    .line 372
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v2

    .line 376
    const/4 v9, 0x5

    .line 377
    new-array v9, v9, [Ljava/lang/Object;

    .line 378
    .line 379
    aput-object p1, v9, v17

    .line 380
    .line 381
    aput-object v13, v9, v18

    .line 382
    .line 383
    const/4 v13, 0x2

    .line 384
    aput-object v14, v9, v13

    .line 385
    .line 386
    const/4 v13, 0x3

    .line 387
    aput-object v19, v9, v13

    .line 388
    .line 389
    const/4 v13, 0x4

    .line 390
    aput-object v2, v9, v13

    .line 391
    .line 392
    invoke-virtual {v1}, Landroidx/fragment/app/o;->p()Landroid/content/res/Resources;

    .line 393
    .line 394
    .line 395
    move-result-object v2

    .line 396
    const v13, 0x7f120299

    .line 397
    .line 398
    .line 399
    invoke-virtual {v2, v13, v9}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v2

    .line 403
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 404
    .line 405
    .line 406
    goto :goto_b

    .line 407
    :cond_e
    :goto_a
    const/16 v17, 0x0

    .line 408
    .line 409
    goto :goto_b

    .line 410
    :cond_f
    move-wide v4, v6

    .line 411
    move-wide v6, v13

    .line 412
    goto :goto_a

    .line 413
    :goto_b
    if-eqz v11, :cond_15

    .line 414
    .line 415
    new-instance v2, Ljava/lang/StringBuilder;

    .line 416
    .line 417
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 418
    .line 419
    .line 420
    invoke-virtual {v11}, Lcom/anagh/weather/model/openweathermodel/Main;->getTemp()I

    .line 421
    .line 422
    .line 423
    move-result v3

    .line 424
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 425
    .line 426
    .line 427
    invoke-static/range {v16 .. v16}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object v3

    .line 431
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 432
    .line 433
    .line 434
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object v2

    .line 438
    iget-object v3, v1, Lcom/anagh/weather/WeatherFragment;->g0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 439
    .line 440
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 441
    .line 442
    .line 443
    if-eqz v12, :cond_10

    .line 444
    .line 445
    invoke-virtual {v12}, Lcom/anagh/weather/model/openweathermodel/Clouds;->getAll()I

    .line 446
    .line 447
    .line 448
    move-result v2

    .line 449
    goto :goto_c

    .line 450
    :cond_10
    const/4 v2, 0x0

    .line 451
    :goto_c
    invoke-virtual {v11}, Lcom/anagh/weather/model/openweathermodel/Main;->getTemp()I

    .line 452
    .line 453
    .line 454
    move-result v3

    .line 455
    invoke-virtual/range {p2 .. p2}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getUvIndex()Ljava/lang/Double;

    .line 456
    .line 457
    .line 458
    move-result-object v9

    .line 459
    invoke-static {v9}, Lcom/anagh/weather/WeatherFragment;->e0(Ljava/lang/Double;)Z

    .line 460
    .line 461
    .line 462
    move-result v12

    .line 463
    const/high16 v13, 0x41400000    # 12.0f

    .line 464
    .line 465
    const/4 v14, 0x0

    .line 466
    if-eqz v12, :cond_11

    .line 467
    .line 468
    invoke-virtual {v9}, Ljava/lang/Double;->floatValue()F

    .line 469
    .line 470
    .line 471
    move-result v2

    .line 472
    invoke-static {v13, v2}, Ljava/lang/Math;->min(FF)F

    .line 473
    .line 474
    .line 475
    move-result v2

    .line 476
    invoke-static {v14, v2}, Ljava/lang/Math;->max(FF)F

    .line 477
    .line 478
    .line 479
    move-result v14

    .line 480
    goto :goto_d

    .line 481
    :cond_11
    if-eqz v8, :cond_12

    .line 482
    .line 483
    goto :goto_d

    .line 484
    :cond_12
    if-lez v3, :cond_13

    .line 485
    .line 486
    int-to-float v2, v2

    .line 487
    int-to-float v3, v3

    .line 488
    div-float/2addr v2, v3

    .line 489
    const/high16 v3, 0x40a00000    # 5.0f

    .line 490
    .line 491
    sub-float/2addr v3, v2

    .line 492
    invoke-static {v13, v3}, Ljava/lang/Math;->min(FF)F

    .line 493
    .line 494
    .line 495
    move-result v2

    .line 496
    invoke-static {v14, v2}, Ljava/lang/Math;->max(FF)F

    .line 497
    .line 498
    .line 499
    move-result v14

    .line 500
    goto :goto_d

    .line 501
    :cond_13
    const/high16 v14, 0x3f800000    # 1.0f

    .line 502
    .line 503
    :goto_d
    iget-object v2, v1, Lcom/anagh/weather/WeatherFragment;->k0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 504
    .line 505
    float-to-int v3, v14

    .line 506
    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 507
    .line 508
    .line 509
    move-result-object v3

    .line 510
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 511
    .line 512
    .line 513
    iget-object v2, v1, Lcom/anagh/weather/WeatherFragment;->l0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 514
    .line 515
    float-to-double v8, v14

    .line 516
    invoke-virtual {v1, v8, v9}, Lcom/anagh/weather/WeatherFragment;->d0(D)Ljava/lang/String;

    .line 517
    .line 518
    .line 519
    move-result-object v3

    .line 520
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 521
    .line 522
    .line 523
    iget-object v2, v1, Lcom/anagh/weather/WeatherFragment;->z0:Landroidx/appcompat/widget/AppCompatSeekBar;

    .line 524
    .line 525
    invoke-static {v14}, Ljava/lang/Math;->round(F)I

    .line 526
    .line 527
    .line 528
    move-result v3

    .line 529
    invoke-virtual {v2, v3}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 530
    .line 531
    .line 532
    iget-object v2, v1, Lcom/anagh/weather/WeatherFragment;->q0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 533
    .line 534
    new-instance v3, Ljava/lang/StringBuilder;

    .line 535
    .line 536
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 537
    .line 538
    .line 539
    invoke-virtual {v11}, Lcom/anagh/weather/model/openweathermodel/Main;->getFeelsLike()I

    .line 540
    .line 541
    .line 542
    move-result v8

    .line 543
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 544
    .line 545
    .line 546
    invoke-static/range {v16 .. v16}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 547
    .line 548
    .line 549
    move-result-object v8

    .line 550
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 551
    .line 552
    .line 553
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 554
    .line 555
    .line 556
    move-result-object v3

    .line 557
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 558
    .line 559
    .line 560
    invoke-virtual {v11}, Lcom/anagh/weather/model/openweathermodel/Main;->getHumidity()Ljava/lang/String;

    .line 561
    .line 562
    .line 563
    move-result-object v2

    .line 564
    iget-object v3, v1, Lcom/anagh/weather/WeatherFragment;->r0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 565
    .line 566
    new-instance v8, Ljava/lang/StringBuilder;

    .line 567
    .line 568
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 569
    .line 570
    .line 571
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 572
    .line 573
    .line 574
    const-string v2, "%"

    .line 575
    .line 576
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 577
    .line 578
    .line 579
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 580
    .line 581
    .line 582
    move-result-object v2

    .line 583
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 584
    .line 585
    .line 586
    invoke-virtual {v11}, Lcom/anagh/weather/model/openweathermodel/Main;->getDewPoint()Ljava/lang/Double;

    .line 587
    .line 588
    .line 589
    move-result-object v2

    .line 590
    invoke-static {v2}, Lcom/anagh/weather/WeatherFragment;->e0(Ljava/lang/Double;)Z

    .line 591
    .line 592
    .line 593
    move-result v3

    .line 594
    if-eqz v3, :cond_14

    .line 595
    .line 596
    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    .line 597
    .line 598
    .line 599
    move-result-wide v2

    .line 600
    invoke-static {v2, v3}, Ljava/lang/Math;->round(D)J

    .line 601
    .line 602
    .line 603
    move-result-wide v2

    .line 604
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 605
    .line 606
    .line 607
    move-result-object v2

    .line 608
    goto :goto_e

    .line 609
    :cond_14
    invoke-virtual {v11}, Lcom/anagh/weather/model/openweathermodel/Main;->getTempMin()I

    .line 610
    .line 611
    .line 612
    move-result v2

    .line 613
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 614
    .line 615
    .line 616
    move-result-object v2

    .line 617
    :goto_e
    iget-object v3, v1, Lcom/anagh/weather/WeatherFragment;->s0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 618
    .line 619
    const/4 v8, 0x1

    .line 620
    new-array v8, v8, [Ljava/lang/Object;

    .line 621
    .line 622
    aput-object v2, v8, v17

    .line 623
    .line 624
    invoke-virtual {v1}, Landroidx/fragment/app/o;->p()Landroid/content/res/Resources;

    .line 625
    .line 626
    .line 627
    move-result-object v2

    .line 628
    const v9, 0x7f1201ec

    .line 629
    .line 630
    .line 631
    invoke-virtual {v2, v9, v8}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 632
    .line 633
    .line 634
    move-result-object v2

    .line 635
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 636
    .line 637
    .line 638
    iget-object v2, v1, Lcom/anagh/weather/WeatherFragment;->u0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 639
    .line 640
    new-instance v3, Ljava/lang/StringBuilder;

    .line 641
    .line 642
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 643
    .line 644
    .line 645
    invoke-virtual {v11}, Lcom/anagh/weather/model/openweathermodel/Main;->getPressure()J

    .line 646
    .line 647
    .line 648
    move-result-wide v8

    .line 649
    invoke-virtual {v3, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 650
    .line 651
    .line 652
    const-string v8, " hPa"

    .line 653
    .line 654
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 655
    .line 656
    .line 657
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 658
    .line 659
    .line 660
    move-result-object v3

    .line 661
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 662
    .line 663
    .line 664
    :cond_15
    if-eqz v10, :cond_16

    .line 665
    .line 666
    invoke-virtual {v1, v4, v5, v6, v7}, Lcom/anagh/weather/WeatherFragment;->l0(JJ)V

    .line 667
    .line 668
    .line 669
    :cond_16
    iget-object v2, v1, Lcom/anagh/weather/WeatherFragment;->x0:Lcom/anagh/weather/utils/WindCompassView;

    .line 670
    .line 671
    int-to-double v3, v0

    .line 672
    iput-wide v3, v2, Lcom/anagh/weather/utils/WindCompassView;->C:D

    .line 673
    .line 674
    iput v15, v2, Lcom/anagh/weather/utils/WindCompassView;->D:I

    .line 675
    .line 676
    invoke-virtual {v2}, Landroid/view/View;->invalidate()V

    .line 677
    .line 678
    .line 679
    invoke-virtual/range {p2 .. p2}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getRain()Lcom/anagh/weather/model/openweathermodel/Rain;

    .line 680
    .line 681
    .line 682
    move-result-object v0

    .line 683
    if-eqz v0, :cond_17

    .line 684
    .line 685
    new-instance v0, Ljava/lang/StringBuilder;

    .line 686
    .line 687
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 688
    .line 689
    .line 690
    invoke-virtual/range {p2 .. p2}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getRain()Lcom/anagh/weather/model/openweathermodel/Rain;

    .line 691
    .line 692
    .line 693
    move-result-object v2

    .line 694
    invoke-virtual {v2}, Lcom/anagh/weather/model/openweathermodel/Rain;->get1h()D

    .line 695
    .line 696
    .line 697
    move-result-wide v2

    .line 698
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 699
    .line 700
    .line 701
    const-string v2, "mm"

    .line 702
    .line 703
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 704
    .line 705
    .line 706
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 707
    .line 708
    .line 709
    move-result-object v0

    .line 710
    goto :goto_f

    .line 711
    :cond_17
    const-string v0, "0mm"

    .line 712
    .line 713
    :goto_f
    iget-object v2, v1, Lcom/anagh/weather/WeatherFragment;->p0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 714
    .line 715
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 716
    .line 717
    .line 718
    iget-object v0, v1, Lcom/anagh/weather/WeatherFragment;->t0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 719
    .line 720
    new-instance v2, Ljava/lang/StringBuilder;

    .line 721
    .line 722
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 723
    .line 724
    .line 725
    invoke-virtual/range {p2 .. p2}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getVisibility()J

    .line 726
    .line 727
    .line 728
    move-result-wide v3

    .line 729
    long-to-float v3, v3

    .line 730
    const/high16 v4, 0x447a0000    # 1000.0f

    .line 731
    .line 732
    div-float/2addr v3, v4

    .line 733
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 734
    .line 735
    .line 736
    const-string v3, " km"

    .line 737
    .line 738
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 739
    .line 740
    .line 741
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 742
    .line 743
    .line 744
    move-result-object v2

    .line 745
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 746
    .line 747
    .line 748
    iget-object v0, v1, Lcom/anagh/weather/WeatherFragment;->v0:Lcom/anagh/openliquid/internal/util/InfoProvided;

    .line 749
    .line 750
    if-eqz v0, :cond_18

    .line 751
    .line 752
    sget-object v2, Lcom/anagh/weather/network/n;->x:Ljava/lang/String;

    .line 753
    .line 754
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/util/InfoProvided;->setWeatherProvider(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 755
    .line 756
    .line 757
    return-void

    .line 758
    :goto_10
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 759
    .line 760
    .line 761
    :cond_18
    :goto_11
    return-void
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
.end method

.method public final W(Lcom/anagh/weather/model/openweathermodel/DailyResponse;Lcom/anagh/weather/k;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/anagh/weather/WeatherFragment;->g0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/weather/WeatherFragment;->D0:LX3/i;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v1, p2, Lcom/anagh/weather/k;->a:Ljava/util/ArrayList;

    .line 13
    .line 14
    iget-object v2, v0, LX3/i;->q:Ljava/util/ArrayList;

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    new-instance v2, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v2, v0, LX3/i;->q:Ljava/util/ArrayList;

    .line 24
    .line 25
    :cond_1
    iget-object v2, v0, LX3/i;->q:Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 28
    .line 29
    .line 30
    iget-object v2, v0, LX3/i;->q:Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 33
    .line 34
    .line 35
    iget v1, p2, Lcom/anagh/weather/k;->b:I

    .line 36
    .line 37
    iput v1, v0, LX3/i;->o:I

    .line 38
    .line 39
    iget p2, p2, Lcom/anagh/weather/k;->c:I

    .line 40
    .line 41
    iput p2, v0, LX3/i;->p:I

    .line 42
    .line 43
    invoke-virtual {v0}, Lr0/D;->f()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/anagh/weather/model/openweathermodel/DailyResponse;->getList()Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-eqz p1, :cond_2

    .line 51
    .line 52
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    if-nez p2, :cond_2

    .line 57
    .line 58
    const/4 p2, 0x0

    .line 59
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    if-eqz v0, :cond_2

    .line 64
    .line 65
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    check-cast p1, Lcom/anagh/weather/model/openweathermodel/Daily;

    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/anagh/weather/model/openweathermodel/Daily;->getTemp()Lcom/anagh/weather/model/openweathermodel/Temp;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    if-eqz p1, :cond_2

    .line 76
    .line 77
    iget-object p2, p0, Lcom/anagh/weather/WeatherFragment;->h0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 78
    .line 79
    new-instance v0, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    const-string v1, "H:"

    .line 82
    .line 83
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1}, Lcom/anagh/weather/model/openweathermodel/Temp;->getMax()I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v1, "\u00b0 L:"

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1}, Lcom/anagh/weather/model/openweathermodel/Temp;->getMin()I

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    const/16 p1, 0xb0

    .line 106
    .line 107
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 115
    .line 116
    .line 117
    :cond_2
    :goto_0
    return-void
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

.method public final X(Lcom/anagh/weather/n;)V
    .locals 3

    .line 1
    iget-wide v0, p1, Lcom/anagh/weather/n;->f:J

    .line 2
    .line 3
    iput-wide v0, p0, Lcom/anagh/weather/WeatherFragment;->I0:J

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/weather/WeatherFragment;->v0:Lcom/anagh/openliquid/internal/util/InfoProvided;

    .line 6
    .line 7
    iget-object v1, p1, Lcom/anagh/weather/n;->b:Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v2, p1, Lcom/anagh/weather/n;->g:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/util/InfoProvided;->setWeatherProvider(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    if-eqz v1, :cond_1

    .line 19
    .line 20
    iget-boolean v0, p0, Lcom/anagh/weather/WeatherFragment;->Q0:Z

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    iget-object v0, p1, Lcom/anagh/weather/n;->a:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {p0, v0, v1}, Lcom/anagh/weather/WeatherFragment;->V(Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/CurrentResponse;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    iget-object v0, p1, Lcom/anagh/weather/n;->c:Lcom/anagh/weather/l;

    .line 30
    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    iget-boolean v1, p0, Lcom/anagh/weather/WeatherFragment;->R0:Z

    .line 34
    .line 35
    if-nez v1, :cond_3

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/anagh/weather/WeatherFragment;->g0()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_3

    .line 42
    .line 43
    iget-object v1, p0, Lcom/anagh/weather/WeatherFragment;->C0:LX3/k;

    .line 44
    .line 45
    if-nez v1, :cond_2

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    iget-object v0, v0, Lcom/anagh/weather/l;->a:Ljava/util/ArrayList;

    .line 49
    .line 50
    const/4 v2, 0x1

    .line 51
    invoke-virtual {v1, v0, v2}, LX3/k;->s(Ljava/util/ArrayList;Z)V

    .line 52
    .line 53
    .line 54
    :cond_3
    :goto_0
    iget-object v0, p1, Lcom/anagh/weather/n;->d:Lcom/anagh/weather/model/openweathermodel/DailyResponse;

    .line 55
    .line 56
    if-eqz v0, :cond_4

    .line 57
    .line 58
    iget-object p1, p1, Lcom/anagh/weather/n;->e:Lcom/anagh/weather/k;

    .line 59
    .line 60
    if-eqz p1, :cond_4

    .line 61
    .line 62
    iget-boolean v1, p0, Lcom/anagh/weather/WeatherFragment;->S0:Z

    .line 63
    .line 64
    if-nez v1, :cond_4

    .line 65
    .line 66
    invoke-virtual {p0, v0, p1}, Lcom/anagh/weather/WeatherFragment;->W(Lcom/anagh/weather/model/openweathermodel/DailyResponse;Lcom/anagh/weather/k;)V

    .line 67
    .line 68
    .line 69
    :cond_4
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
.end method

.method public final b0()Z
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->k()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    const/4 v6, 0x0

    .line 6
    if-eqz v1, :cond_2

    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/app/Activity;->isFinishing()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_2

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/app/Activity;->isDestroyed()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    goto/16 :goto_0

    .line 21
    .line 22
    :cond_0
    :try_start_0
    new-instance v0, Lcom/google/android/gms/location/LocationRequest;

    .line 23
    .line 24
    invoke-direct {v0}, Lcom/google/android/gms/location/LocationRequest;-><init>()V

    .line 25
    .line 26
    .line 27
    const/4 v7, 0x1

    .line 28
    iput-boolean v7, v0, Lcom/google/android/gms/location/LocationRequest;->s:Z

    .line 29
    .line 30
    const-wide/16 v2, 0x2710

    .line 31
    .line 32
    invoke-static {v2, v3}, Lcom/google/android/gms/location/LocationRequest;->c(J)V

    .line 33
    .line 34
    .line 35
    iput-wide v2, v0, Lcom/google/android/gms/location/LocationRequest;->l:J

    .line 36
    .line 37
    iget-boolean v4, v0, Lcom/google/android/gms/location/LocationRequest;->n:Z

    .line 38
    .line 39
    if-nez v4, :cond_1

    .line 40
    .line 41
    long-to-double v2, v2

    .line 42
    const-wide/high16 v4, 0x4018000000000000L    # 6.0

    .line 43
    .line 44
    div-double/2addr v2, v4

    .line 45
    double-to-long v2, v2

    .line 46
    iput-wide v2, v0, Lcom/google/android/gms/location/LocationRequest;->m:J

    .line 47
    .line 48
    :cond_1
    const-wide/16 v2, 0x1388

    .line 49
    .line 50
    invoke-static {v2, v3}, Lcom/google/android/gms/location/LocationRequest;->c(J)V

    .line 51
    .line 52
    .line 53
    iput-boolean v7, v0, Lcom/google/android/gms/location/LocationRequest;->n:Z

    .line 54
    .line 55
    iput-wide v2, v0, Lcom/google/android/gms/location/LocationRequest;->m:J

    .line 56
    .line 57
    const/16 v2, 0x68

    .line 58
    .line 59
    invoke-virtual {v0, v2}, Lcom/google/android/gms/location/LocationRequest;->b(I)V

    .line 60
    .line 61
    .line 62
    new-instance v8, Ljava/util/ArrayList;

    .line 63
    .line 64
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    new-instance v0, Lm2/a;

    .line 71
    .line 72
    sget-object v4, LU1/b;->a:LU1/a;

    .line 73
    .line 74
    sget-object v5, LU1/e;->b:LU1/e;

    .line 75
    .line 76
    sget-object v3, Lm2/b;->a:Lm2/h;

    .line 77
    .line 78
    move-object v2, v1

    .line 79
    invoke-direct/range {v0 .. v5}, LU1/f;-><init>(Landroid/content/Context;Landroidx/fragment/app/FragmentActivity;Lm2/h;LU1/b;LU1/e;)V

    .line 80
    .line 81
    .line 82
    new-instance v2, Lm2/c;

    .line 83
    .line 84
    const/4 v3, 0x0

    .line 85
    invoke-direct {v2, v8, v6, v6, v3}, Lm2/c;-><init>(Ljava/util/ArrayList;ZZLm2/m;)V

    .line 86
    .line 87
    .line 88
    invoke-static {}, LV1/l;->b()LV1/l;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    new-instance v4, Lcom/anagh/openliquid/activity/u;

    .line 93
    .line 94
    const/16 v5, 0xc

    .line 95
    .line 96
    invoke-direct {v4, v5, v2}, Lcom/anagh/openliquid/activity/u;-><init>(ILjava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    iput-object v4, v3, LV1/l;->d:Ljava/lang/Object;

    .line 100
    .line 101
    const/16 v2, 0x97a

    .line 102
    .line 103
    iput v2, v3, LV1/l;->c:I

    .line 104
    .line 105
    invoke-virtual {v3}, LV1/l;->a()LV1/l;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {v0, v6, v2}, LU1/f;->b(ILV1/l;)Lr2/l;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    new-instance v2, LO/h;

    .line 114
    .line 115
    const/16 v3, 0xa

    .line 116
    .line 117
    invoke-direct {v2, v3}, LO/h;-><init>(I)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 121
    .line 122
    .line 123
    iget-object v3, v0, Lr2/l;->b:Lcom/bumptech/glide/manager/w;

    .line 124
    .line 125
    :try_start_1
    new-instance v4, Lr2/i;

    .line 126
    .line 127
    sget-object v5, Lr2/h;->a:LT0/b;

    .line 128
    .line 129
    invoke-direct {v4, v5, v2}, Lr2/i;-><init>(Ljava/util/concurrent/Executor;Lr2/d;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v3, v4}, Lcom/bumptech/glide/manager/w;->h(Lr2/i;)V

    .line 133
    .line 134
    .line 135
    invoke-static {v1}, Lr2/k;->i(Landroidx/fragment/app/FragmentActivity;)Lr2/k;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-virtual {v2, v4}, Lr2/k;->j(Lr2/i;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0}, Lr2/l;->l()V

    .line 143
    .line 144
    .line 145
    new-instance v2, Lcom/anagh/weather/h;

    .line 146
    .line 147
    const/4 v4, 0x4

    .line 148
    invoke-direct {v2, p0, v4}, Lcom/anagh/weather/h;-><init>(Lcom/anagh/weather/WeatherFragment;I)V

    .line 149
    .line 150
    .line 151
    new-instance v4, Lr2/i;

    .line 152
    .line 153
    invoke-direct {v4, v5, v2}, Lr2/i;-><init>(Ljava/util/concurrent/Executor;Lr2/c;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v3, v4}, Lcom/bumptech/glide/manager/w;->h(Lr2/i;)V

    .line 157
    .line 158
    .line 159
    invoke-static {v1}, Lr2/k;->i(Landroidx/fragment/app/FragmentActivity;)Lr2/k;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-virtual {v1, v4}, Lr2/k;->j(Lr2/i;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v0}, Lr2/l;->l()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 167
    .line 168
    .line 169
    return v7

    .line 170
    :catchall_0
    move-exception v0

    .line 171
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    :cond_2
    :goto_0
    return v6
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

.method public final c0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-static {v0}, Lcom/anagh/weather/network/n;->v(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iput-boolean v0, p0, Lcom/anagh/weather/WeatherFragment;->G0:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    sget-object v0, Lcom/anagh/weather/network/d;->l:Lcom/anagh/weather/network/d;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v0, Lcom/anagh/weather/network/d;->k:Lcom/anagh/weather/network/d;

    .line 17
    .line 18
    :goto_0
    iget-object v1, p0, Lcom/anagh/weather/WeatherFragment;->L0:Lcom/anagh/weather/network/OpenWeather;

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Lcom/anagh/weather/network/OpenWeather;->setUnit(Lcom/anagh/weather/network/d;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-virtual {v1, v0, v2, p0}, Lcom/anagh/weather/network/OpenWeather;->requestWeather(Landroid/content/Context;ZLcom/anagh/weather/network/o;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final d0(D)Ljava/lang/String;
    .locals 3

    .line 1
    const-wide/high16 v0, 0x4008000000000000L    # 3.0

    .line 2
    .line 3
    cmpg-double v2, p1, v0

    .line 4
    .line 5
    if-gez v2, :cond_0

    .line 6
    .line 7
    const p1, 0x7f120106

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->q(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    const-wide/high16 v0, 0x4018000000000000L    # 6.0

    .line 16
    .line 17
    cmpg-double v2, p1, v0

    .line 18
    .line 19
    if-gez v2, :cond_1

    .line 20
    .line 21
    const p1, 0x7f12012c

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->q(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :cond_1
    const-wide/high16 v0, 0x4020000000000000L    # 8.0

    .line 30
    .line 31
    cmpg-double v2, p1, v0

    .line 32
    .line 33
    if-gez v2, :cond_2

    .line 34
    .line 35
    const p1, 0x7f1200e4

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->q(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1

    .line 43
    :cond_2
    const-wide/high16 v0, 0x4026000000000000L    # 11.0

    .line 44
    .line 45
    cmpg-double v2, p1, v0

    .line 46
    .line 47
    if-gez v2, :cond_3

    .line 48
    .line 49
    const p1, 0x7f120268

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->q(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    return-object p1

    .line 57
    :cond_3
    const p1, 0x7f120095

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->q(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    return-object p1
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

.method public final e(Lcom/anagh/weather/model/openweathermodel/HourlyResponse;)V
    .locals 5

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget-object v0, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p1}, Lcom/anagh/weather/model/openweathermodel/HourlyResponse;->getList()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_2

    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 v0, 0x1

    .line 22
    iput-boolean v0, p0, Lcom/anagh/weather/WeatherFragment;->R0:Z

    .line 23
    .line 24
    iget-object v0, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 25
    .line 26
    invoke-static {v0}, Lcom/anagh/weather/network/n;->f(Landroid/content/Context;)J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    iput-wide v0, p0, Lcom/anagh/weather/WeatherFragment;->I0:J

    .line 31
    .line 32
    iget-object v0, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 33
    .line 34
    const v1, 0x7f120168

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    new-instance v1, LB3/m;

    .line 42
    .line 43
    const/4 v2, 0x6

    .line 44
    invoke-direct {v1, v2, p1, v0}, LB3/m;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    new-instance p1, Lp4/a;

    .line 48
    .line 49
    invoke-direct {p1, v1}, Lp4/a;-><init>(Ljava/util/concurrent/Callable;)V

    .line 50
    .line 51
    .line 52
    sget-object v0, Lt4/f;->a:Lf4/e;

    .line 53
    .line 54
    invoke-virtual {p1, v0}, Landroid/support/v4/media/session/i;->P(Lf4/e;)Lp4/b;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-static {}, Lg4/b;->a()Lg4/e;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    new-instance v1, Lcom/anagh/weather/h;

    .line 63
    .line 64
    const/4 v2, 0x3

    .line 65
    invoke-direct {v1, p0, v2}, Lcom/anagh/weather/h;-><init>(Lcom/anagh/weather/WeatherFragment;I)V

    .line 66
    .line 67
    .line 68
    new-instance v2, LO/h;

    .line 69
    .line 70
    const/16 v3, 0x9

    .line 71
    .line 72
    invoke-direct {v2, v3}, LO/h;-><init>(I)V

    .line 73
    .line 74
    .line 75
    new-instance v3, Lm4/a;

    .line 76
    .line 77
    const/4 v4, 0x1

    .line 78
    invoke-direct {v3, v1, v2, v4}, Lm4/a;-><init>(Lj4/b;Ljava/lang/Object;I)V

    .line 79
    .line 80
    .line 81
    :try_start_0
    new-instance v1, Lo4/b;

    .line 82
    .line 83
    const/4 v2, 0x1

    .line 84
    invoke-direct {v1, v3, v0, v2}, Lo4/b;-><init>(Ljava/lang/Object;Lg4/e;I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1, v1}, Landroid/support/v4/media/session/i;->N(Lf4/f;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 88
    .line 89
    .line 90
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->M0:Lh4/a;

    .line 91
    .line 92
    invoke-virtual {p1, v3}, Lh4/a;->a(Lh4/b;)Z

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :catchall_0
    move-exception p1

    .line 97
    const-string v0, "subscribeActual failed"

    .line 98
    .line 99
    invoke-static {p1, v0, p1}, Lcom/google/android/gms/internal/ads/Up;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/NullPointerException;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    throw p1

    .line 104
    :catch_0
    move-exception p1

    .line 105
    throw p1

    .line 106
    :cond_2
    :goto_0
    return-void
    .line 107
    .line 108
.end method

.method public final f(Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/CurrentResponse;Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    invoke-virtual {p3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    :cond_0
    if-eqz p2, :cond_1

    .line 7
    .line 8
    if-nez p3, :cond_1

    .line 9
    .line 10
    iget-object p3, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 11
    .line 12
    if-eqz p3, :cond_1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, Lcom/anagh/weather/WeatherFragment;->Q0:Z

    .line 16
    .line 17
    invoke-static {p3}, Lcom/anagh/weather/network/n;->f(Landroid/content/Context;)J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    iput-wide v0, p0, Lcom/anagh/weather/WeatherFragment;->I0:J

    .line 22
    .line 23
    new-instance p3, LD3/n;

    .line 24
    .line 25
    const/16 v0, 0x9

    .line 26
    .line 27
    invoke-direct {p3, p0, p1, p2, v0}, LD3/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p3}, Lcom/anagh/weather/WeatherFragment;->k0(Ljava/lang/Runnable;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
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

.method public final f0()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/weather/WeatherFragment;->H0:Landroid/location/LocationManager;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    :try_start_0
    const-string v2, "gps"

    .line 8
    .line 9
    invoke-virtual {v0, v2}, Landroid/location/LocationManager;->isProviderEnabled(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    :try_start_1
    iget-object v2, p0, Lcom/anagh/weather/WeatherFragment;->H0:Landroid/location/LocationManager;

    .line 16
    .line 17
    const-string v3, "network"

    .line 18
    .line 19
    invoke-virtual {v2, v3}, Landroid/location/LocationManager;->isProviderEnabled(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 23
    goto :goto_1

    .line 24
    :catchall_1
    nop

    .line 25
    const/4 v2, 0x0

    .line 26
    :goto_1
    if-nez v0, :cond_1

    .line 27
    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    :cond_1
    const/4 v1, 0x1

    .line 31
    :cond_2
    return v1
    .line 32
    .line 33
.end method

.method public final g0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/weather/WeatherFragment;->P0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/fragment/app/o;->D:Landroidx/fragment/app/p;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-boolean v0, p0, Landroidx/fragment/app/o;->v:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/anagh/weather/WeatherFragment;->e0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/o;->m()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    return v0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    return v0
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final h(Lcom/anagh/weather/model/openweathermodel/DailyResponse;)V
    .locals 5

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget-object v0, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p1}, Lcom/anagh/weather/model/openweathermodel/DailyResponse;->getList()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 v1, 0x1

    .line 22
    iput-boolean v1, p0, Lcom/anagh/weather/WeatherFragment;->S0:Z

    .line 23
    .line 24
    iget-object v1, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 25
    .line 26
    invoke-static {v1}, Lcom/anagh/weather/network/n;->f(Landroid/content/Context;)J

    .line 27
    .line 28
    .line 29
    move-result-wide v1

    .line 30
    iput-wide v1, p0, Lcom/anagh/weather/WeatherFragment;->I0:J

    .line 31
    .line 32
    new-instance v1, Lcom/anagh/openliquid/internal/appslibrary/k;

    .line 33
    .line 34
    const/4 v2, 0x2

    .line 35
    invoke-direct {v1, v2, v0}, Lcom/anagh/openliquid/internal/appslibrary/k;-><init>(ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    new-instance v0, Lp4/a;

    .line 39
    .line 40
    invoke-direct {v0, v1}, Lp4/a;-><init>(Ljava/util/concurrent/Callable;)V

    .line 41
    .line 42
    .line 43
    sget-object v1, Lt4/f;->a:Lf4/e;

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/support/v4/media/session/i;->P(Lf4/e;)Lp4/b;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-static {}, Lg4/b;->a()Lg4/e;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    new-instance v2, Lcom/anagh/openliquid/internal/appslibrary/m;

    .line 54
    .line 55
    invoke-direct {v2, p0, p1}, Lcom/anagh/openliquid/internal/appslibrary/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    new-instance p1, LO/h;

    .line 59
    .line 60
    const/16 v3, 0x8

    .line 61
    .line 62
    invoke-direct {p1, v3}, LO/h;-><init>(I)V

    .line 63
    .line 64
    .line 65
    new-instance v3, Lm4/a;

    .line 66
    .line 67
    const/4 v4, 0x1

    .line 68
    invoke-direct {v3, v2, p1, v4}, Lm4/a;-><init>(Lj4/b;Ljava/lang/Object;I)V

    .line 69
    .line 70
    .line 71
    :try_start_0
    new-instance p1, Lo4/b;

    .line 72
    .line 73
    const/4 v2, 0x1

    .line 74
    invoke-direct {p1, v3, v1, v2}, Lo4/b;-><init>(Ljava/lang/Object;Lg4/e;I)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, p1}, Landroid/support/v4/media/session/i;->N(Lf4/f;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 78
    .line 79
    .line 80
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->M0:Lh4/a;

    .line 81
    .line 82
    invoke-virtual {p1, v3}, Lh4/a;->a(Lh4/b;)Z

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :catchall_0
    move-exception p1

    .line 87
    const-string v0, "subscribeActual failed"

    .line 88
    .line 89
    invoke-static {p1, v0, p1}, Lcom/google/android/gms/internal/ads/Up;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/NullPointerException;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    throw p1

    .line 94
    :catch_0
    move-exception p1

    .line 95
    throw p1

    .line 96
    :cond_2
    :goto_0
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
.end method

.method public final h0()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-static {v0}, Lw3/j0;->y(Landroid/content/Context;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const-string v2, "subscribeActual failed"

    .line 11
    .line 12
    iget-object v3, p0, Lcom/anagh/weather/WeatherFragment;->M0:Lh4/a;

    .line 13
    .line 14
    if-eqz v1, :cond_2

    .line 15
    .line 16
    iget-object v0, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    :goto_0
    return-void

    .line 21
    :cond_1
    new-instance v1, Lcom/anagh/weather/i;

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    invoke-direct {v1, p0, v0, v4}, Lcom/anagh/weather/i;-><init>(Lcom/anagh/weather/WeatherFragment;Landroid/content/Context;I)V

    .line 25
    .line 26
    .line 27
    new-instance v4, Lp4/a;

    .line 28
    .line 29
    invoke-direct {v4, v1}, Lp4/a;-><init>(Ljava/util/concurrent/Callable;)V

    .line 30
    .line 31
    .line 32
    sget-object v1, Lt4/f;->b:Lf4/e;

    .line 33
    .line 34
    invoke-virtual {v4, v1}, Landroid/support/v4/media/session/i;->P(Lf4/e;)Lp4/b;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-static {}, Lg4/b;->a()Lg4/e;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    new-instance v5, Lcom/anagh/weather/j;

    .line 43
    .line 44
    const/4 v6, 0x0

    .line 45
    invoke-direct {v5, p0, v0, v6}, Lcom/anagh/weather/j;-><init>(Lcom/anagh/weather/WeatherFragment;Landroid/content/Context;I)V

    .line 46
    .line 47
    .line 48
    new-instance v0, LO/h;

    .line 49
    .line 50
    const/4 v6, 0x7

    .line 51
    invoke-direct {v0, v6}, LO/h;-><init>(I)V

    .line 52
    .line 53
    .line 54
    new-instance v6, Lm4/a;

    .line 55
    .line 56
    const/4 v7, 0x1

    .line 57
    invoke-direct {v6, v5, v0, v7}, Lm4/a;-><init>(Lj4/b;Ljava/lang/Object;I)V

    .line 58
    .line 59
    .line 60
    :try_start_0
    new-instance v0, Lo4/b;

    .line 61
    .line 62
    const/4 v5, 0x1

    .line 63
    invoke-direct {v0, v6, v4, v5}, Lo4/b;-><init>(Ljava/lang/Object;Lg4/e;I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, v0}, Landroid/support/v4/media/session/i;->N(Lf4/f;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3, v6}, Lh4/a;->a(Lh4/b;)Z

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :catchall_0
    move-exception v0

    .line 74
    invoke-static {v0, v2, v0}, Lcom/google/android/gms/internal/ads/Up;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/NullPointerException;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    throw v0

    .line 79
    :catch_0
    move-exception v0

    .line 80
    throw v0

    .line 81
    :cond_2
    new-instance v1, Lcom/anagh/openliquid/internal/leftpage/widgets/d;

    .line 82
    .line 83
    const/4 v4, 0x1

    .line 84
    invoke-direct {v1, v0, v4}, Lcom/anagh/openliquid/internal/leftpage/widgets/d;-><init>(Landroid/content/Context;I)V

    .line 85
    .line 86
    .line 87
    new-instance v0, Lp4/a;

    .line 88
    .line 89
    invoke-direct {v0, v1}, Lp4/a;-><init>(Ljava/util/concurrent/Callable;)V

    .line 90
    .line 91
    .line 92
    sget-object v1, Lt4/f;->b:Lf4/e;

    .line 93
    .line 94
    invoke-virtual {v0, v1}, Landroid/support/v4/media/session/i;->P(Lf4/e;)Lp4/b;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-static {}, Lg4/b;->a()Lg4/e;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    new-instance v4, Lcom/anagh/weather/h;

    .line 103
    .line 104
    const/4 v5, 0x5

    .line 105
    invoke-direct {v4, p0, v5}, Lcom/anagh/weather/h;-><init>(Lcom/anagh/weather/WeatherFragment;I)V

    .line 106
    .line 107
    .line 108
    new-instance v5, LO/h;

    .line 109
    .line 110
    const/16 v6, 0xb

    .line 111
    .line 112
    invoke-direct {v5, v6}, LO/h;-><init>(I)V

    .line 113
    .line 114
    .line 115
    new-instance v6, Lm4/a;

    .line 116
    .line 117
    const/4 v7, 0x1

    .line 118
    invoke-direct {v6, v4, v5, v7}, Lm4/a;-><init>(Lj4/b;Ljava/lang/Object;I)V

    .line 119
    .line 120
    .line 121
    :try_start_1
    new-instance v4, Lo4/b;

    .line 122
    .line 123
    const/4 v5, 0x1

    .line 124
    invoke-direct {v4, v6, v1, v5}, Lo4/b;-><init>(Ljava/lang/Object;Lg4/e;I)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0, v4}, Landroid/support/v4/media/session/i;->N(Lf4/f;)V
    :try_end_1
    .catch Ljava/lang/NullPointerException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 128
    .line 129
    .line 130
    invoke-virtual {v3, v6}, Lh4/a;->a(Lh4/b;)Z

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    :catchall_1
    move-exception v0

    .line 135
    invoke-static {v0, v2, v0}, Lcom/google/android/gms/internal/ads/Up;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/NullPointerException;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    throw v0

    .line 140
    :catch_1
    move-exception v0

    .line 141
    throw v0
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

.method public final i0()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {v0}, Lw3/j0;->y(Landroid/content/Context;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const-string v2, "subscribeActual failed"

    .line 11
    .line 12
    iget-object v3, p0, Lcom/anagh/weather/WeatherFragment;->M0:Lh4/a;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    new-instance v1, Lcom/anagh/weather/i;

    .line 17
    .line 18
    const/4 v4, 0x1

    .line 19
    invoke-direct {v1, p0, v0, v4}, Lcom/anagh/weather/i;-><init>(Lcom/anagh/weather/WeatherFragment;Landroid/content/Context;I)V

    .line 20
    .line 21
    .line 22
    new-instance v4, Lp4/a;

    .line 23
    .line 24
    invoke-direct {v4, v1}, Lp4/a;-><init>(Ljava/util/concurrent/Callable;)V

    .line 25
    .line 26
    .line 27
    sget-object v1, Lt4/f;->b:Lf4/e;

    .line 28
    .line 29
    invoke-virtual {v4, v1}, Landroid/support/v4/media/session/i;->P(Lf4/e;)Lp4/b;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {}, Lg4/b;->a()Lg4/e;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    new-instance v5, Lcom/anagh/weather/j;

    .line 38
    .line 39
    const/4 v6, 0x1

    .line 40
    invoke-direct {v5, p0, v0, v6}, Lcom/anagh/weather/j;-><init>(Lcom/anagh/weather/WeatherFragment;Landroid/content/Context;I)V

    .line 41
    .line 42
    .line 43
    new-instance v0, LO/h;

    .line 44
    .line 45
    const/16 v6, 0xc

    .line 46
    .line 47
    invoke-direct {v0, v6}, LO/h;-><init>(I)V

    .line 48
    .line 49
    .line 50
    new-instance v6, Lm4/a;

    .line 51
    .line 52
    const/4 v7, 0x1

    .line 53
    invoke-direct {v6, v5, v0, v7}, Lm4/a;-><init>(Lj4/b;Ljava/lang/Object;I)V

    .line 54
    .line 55
    .line 56
    :try_start_0
    new-instance v0, Lo4/b;

    .line 57
    .line 58
    const/4 v5, 0x1

    .line 59
    invoke-direct {v0, v6, v4, v5}, Lo4/b;-><init>(Ljava/lang/Object;Lg4/e;I)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1, v0}, Landroid/support/v4/media/session/i;->N(Lf4/f;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    .line 64
    .line 65
    invoke-virtual {v3, v6}, Lh4/a;->a(Lh4/b;)Z

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :catchall_0
    move-exception v0

    .line 70
    invoke-static {v0, v2, v0}, Lcom/google/android/gms/internal/ads/Up;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/NullPointerException;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    throw v0

    .line 75
    :catch_0
    move-exception v0

    .line 76
    throw v0

    .line 77
    :cond_1
    new-instance v1, Lcom/anagh/openliquid/internal/leftpage/widgets/d;

    .line 78
    .line 79
    const/4 v4, 0x2

    .line 80
    invoke-direct {v1, v0, v4}, Lcom/anagh/openliquid/internal/leftpage/widgets/d;-><init>(Landroid/content/Context;I)V

    .line 81
    .line 82
    .line 83
    new-instance v0, Lp4/a;

    .line 84
    .line 85
    invoke-direct {v0, v1}, Lp4/a;-><init>(Ljava/util/concurrent/Callable;)V

    .line 86
    .line 87
    .line 88
    sget-object v1, Lt4/f;->b:Lf4/e;

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Landroid/support/v4/media/session/i;->P(Lf4/e;)Lp4/b;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-static {}, Lg4/b;->a()Lg4/e;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    new-instance v4, Lcom/anagh/weather/h;

    .line 99
    .line 100
    const/4 v5, 0x6

    .line 101
    invoke-direct {v4, p0, v5}, Lcom/anagh/weather/h;-><init>(Lcom/anagh/weather/WeatherFragment;I)V

    .line 102
    .line 103
    .line 104
    new-instance v5, LO/h;

    .line 105
    .line 106
    const/16 v6, 0xd

    .line 107
    .line 108
    invoke-direct {v5, v6}, LO/h;-><init>(I)V

    .line 109
    .line 110
    .line 111
    new-instance v6, Lm4/a;

    .line 112
    .line 113
    const/4 v7, 0x1

    .line 114
    invoke-direct {v6, v4, v5, v7}, Lm4/a;-><init>(Lj4/b;Ljava/lang/Object;I)V

    .line 115
    .line 116
    .line 117
    :try_start_1
    new-instance v4, Lo4/b;

    .line 118
    .line 119
    const/4 v5, 0x1

    .line 120
    invoke-direct {v4, v6, v1, v5}, Lo4/b;-><init>(Ljava/lang/Object;Lg4/e;I)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v0, v4}, Landroid/support/v4/media/session/i;->N(Lf4/f;)V
    :try_end_1
    .catch Ljava/lang/NullPointerException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 124
    .line 125
    .line 126
    invoke-virtual {v3, v6}, Lh4/a;->a(Lh4/b;)Z

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :catchall_1
    move-exception v0

    .line 131
    invoke-static {v0, v2, v0}, Lcom/google/android/gms/internal/ads/Up;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/NullPointerException;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    throw v0

    .line 136
    :catch_1
    move-exception v0

    .line 137
    throw v0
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

.method public final j0()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const v1, 0x7f120168

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v0}, Lcom/anagh/weather/network/n;->m(Landroid/content/Context;)Lcom/anagh/weather/network/m;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iget-object v3, p0, Lcom/anagh/weather/WeatherFragment;->M0:Lh4/a;

    .line 18
    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    new-instance v0, LB3/m;

    .line 22
    .line 23
    const/4 v4, 0x4

    .line 24
    invoke-direct {v0, v4, v2, v1}, LB3/m;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    new-instance v1, Lp4/a;

    .line 28
    .line 29
    invoke-direct {v1, v0}, Lp4/a;-><init>(Ljava/util/concurrent/Callable;)V

    .line 30
    .line 31
    .line 32
    sget-object v0, Lt4/f;->a:Lf4/e;

    .line 33
    .line 34
    invoke-virtual {v1, v0}, Landroid/support/v4/media/session/i;->P(Lf4/e;)Lp4/b;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {}, Lg4/b;->a()Lg4/e;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    new-instance v2, Lp4/b;

    .line 43
    .line 44
    const/4 v4, 0x0

    .line 45
    invoke-direct {v2, v0, v1, v4}, Lp4/b;-><init>(Landroid/support/v4/media/session/i;Lf4/e;I)V

    .line 46
    .line 47
    .line 48
    new-instance v0, Lcom/anagh/weather/h;

    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    invoke-direct {v0, p0, v1}, Lcom/anagh/weather/h;-><init>(Lcom/anagh/weather/WeatherFragment;I)V

    .line 52
    .line 53
    .line 54
    new-instance v1, LO/h;

    .line 55
    .line 56
    const/4 v4, 0x6

    .line 57
    invoke-direct {v1, v4}, LO/h;-><init>(I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2, v0, v1}, Landroid/support/v4/media/session/i;->M(Lj4/b;Lj4/b;)Lm4/a;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v3, v0}, Lh4/a;->a(Lh4/b;)Z

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_1
    new-instance v2, LB3/m;

    .line 69
    .line 70
    const/4 v4, 0x5

    .line 71
    invoke-direct {v2, v4, v0, v1}, LB3/m;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    new-instance v0, Lp4/a;

    .line 75
    .line 76
    invoke-direct {v0, v2}, Lp4/a;-><init>(Ljava/util/concurrent/Callable;)V

    .line 77
    .line 78
    .line 79
    sget-object v1, Lt4/f;->b:Lf4/e;

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Landroid/support/v4/media/session/i;->P(Lf4/e;)Lp4/b;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-static {}, Lg4/b;->a()Lg4/e;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    new-instance v2, Lp4/b;

    .line 90
    .line 91
    const/4 v4, 0x0

    .line 92
    invoke-direct {v2, v0, v1, v4}, Lp4/b;-><init>(Landroid/support/v4/media/session/i;Lf4/e;I)V

    .line 93
    .line 94
    .line 95
    new-instance v0, Lcom/anagh/weather/h;

    .line 96
    .line 97
    const/4 v1, 0x1

    .line 98
    invoke-direct {v0, p0, v1}, Lcom/anagh/weather/h;-><init>(Lcom/anagh/weather/WeatherFragment;I)V

    .line 99
    .line 100
    .line 101
    new-instance v1, Lcom/anagh/weather/h;

    .line 102
    .line 103
    const/4 v4, 0x2

    .line 104
    invoke-direct {v1, p0, v4}, Lcom/anagh/weather/h;-><init>(Lcom/anagh/weather/WeatherFragment;I)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v2, v0, v1}, Landroid/support/v4/media/session/i;->M(Lj4/b;Lj4/b;)Lm4/a;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v3, v0}, Lh4/a;->a(Lh4/b;)Z

    .line 112
    .line 113
    .line 114
    return-void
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
.end method

.method public final k0(Ljava/lang/Runnable;)V
    .locals 3

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-ne v0, v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/anagh/weather/WeatherFragment;->g0()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void

    .line 21
    :cond_1
    iget-object v0, p0, Lcom/anagh/weather/WeatherFragment;->N0:Landroid/os/Handler;

    .line 22
    .line 23
    new-instance v1, LB3/t;

    .line 24
    .line 25
    const/16 v2, 0x15

    .line 26
    .line 27
    invoke-direct {v1, v2, p0, p1}, LB3/t;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 31
    .line 32
    .line 33
    return-void
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final l0(JJ)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/anagh/weather/WeatherFragment;->g0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    iget-object v2, p0, Lcom/anagh/weather/WeatherFragment;->O0:Ljava/util/Calendar;

    .line 13
    .line 14
    invoke-virtual {v2, v0, v1}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 15
    .line 16
    .line 17
    const/16 v0, 0xb

    .line 18
    .line 19
    invoke-virtual {v2, v0}, Ljava/util/Calendar;->get(I)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    mul-int/lit8 v1, v1, 0x3c

    .line 24
    .line 25
    const/16 v3, 0xc

    .line 26
    .line 27
    invoke-virtual {v2, v3}, Ljava/util/Calendar;->get(I)I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    add-int/2addr v4, v1

    .line 32
    invoke-virtual {v2, p1, p2}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2, v0}, Ljava/util/Calendar;->get(I)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    mul-int/lit8 v1, v1, 0x3c

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Ljava/util/Calendar;->get(I)I

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    add-int/2addr v5, v1

    .line 46
    invoke-virtual {v2, p3, p4}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2, v0}, Ljava/util/Calendar;->get(I)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    mul-int/lit8 v0, v0, 0x3c

    .line 54
    .line 55
    invoke-virtual {v2, v3}, Ljava/util/Calendar;->get(I)I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    add-int/2addr v1, v0

    .line 60
    sub-int/2addr v1, v5

    .line 61
    if-lez v1, :cond_1

    .line 62
    .line 63
    sub-int/2addr v4, v5

    .line 64
    int-to-float v0, v4

    .line 65
    int-to-float v1, v1

    .line 66
    div-float/2addr v0, v1

    .line 67
    goto :goto_0

    .line 68
    :cond_1
    const/high16 v0, -0x40800000    # -1.0f

    .line 69
    .line 70
    :goto_0
    sget-object v1, Lcom/anagh/weather/WeatherFragment;->Y0:LJ4/b;

    .line 71
    .line 72
    invoke-virtual {v1}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    check-cast v1, Lcom/anagh/weather/m;

    .line 77
    .line 78
    const-string v2, ""

    .line 79
    .line 80
    if-eqz v1, :cond_2

    .line 81
    .line 82
    invoke-virtual {v1, p1, p2}, Lcom/anagh/weather/m;->a(J)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    goto :goto_1

    .line 87
    :cond_2
    move-object p1, v2

    .line 88
    :goto_1
    if-eqz v1, :cond_3

    .line 89
    .line 90
    invoke-virtual {v1, p3, p4}, Lcom/anagh/weather/m;->a(J)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    :cond_3
    const/4 p2, 0x0

    .line 95
    const-string p3, ": "

    .line 96
    .line 97
    const p4, 0x7f1201e9

    .line 98
    .line 99
    .line 100
    const v1, 0x7f1201ea

    .line 101
    .line 102
    .line 103
    cmpl-float p2, v0, p2

    .line 104
    .line 105
    if-ltz p2, :cond_4

    .line 106
    .line 107
    const/high16 p2, 0x3f800000    # 1.0f

    .line 108
    .line 109
    cmpg-float p2, v0, p2

    .line 110
    .line 111
    if-gtz p2, :cond_4

    .line 112
    .line 113
    iget-object p2, p0, Lcom/anagh/weather/WeatherFragment;->w0:Landroidx/appcompat/widget/AppCompatImageView;

    .line 114
    .line 115
    const v3, 0x7f080151

    .line 116
    .line 117
    .line 118
    invoke-virtual {p2, v3}, Landroidx/appcompat/widget/AppCompatImageView;->setImageResource(I)V

    .line 119
    .line 120
    .line 121
    iget-object p2, p0, Lcom/anagh/weather/WeatherFragment;->o0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 122
    .line 123
    invoke-virtual {p2, v1}, Landroid/widget/TextView;->setText(I)V

    .line 124
    .line 125
    .line 126
    iget-object p2, p0, Lcom/anagh/weather/WeatherFragment;->n0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 127
    .line 128
    invoke-virtual {p2, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 129
    .line 130
    .line 131
    iget-object p2, p0, Lcom/anagh/weather/WeatherFragment;->m0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 132
    .line 133
    new-instance v1, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p0, p4}, Landroidx/fragment/app/o;->q(I)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p4

    .line 142
    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 156
    .line 157
    .line 158
    goto :goto_2

    .line 159
    :cond_4
    iget-object p2, p0, Lcom/anagh/weather/WeatherFragment;->w0:Landroidx/appcompat/widget/AppCompatImageView;

    .line 160
    .line 161
    const v3, 0x7f080150

    .line 162
    .line 163
    .line 164
    invoke-virtual {p2, v3}, Landroidx/appcompat/widget/AppCompatImageView;->setImageResource(I)V

    .line 165
    .line 166
    .line 167
    iget-object p2, p0, Lcom/anagh/weather/WeatherFragment;->o0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 168
    .line 169
    invoke-virtual {p2, p4}, Landroid/widget/TextView;->setText(I)V

    .line 170
    .line 171
    .line 172
    iget-object p2, p0, Lcom/anagh/weather/WeatherFragment;->n0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 173
    .line 174
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 175
    .line 176
    .line 177
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->m0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 178
    .line 179
    new-instance p2, Ljava/lang/StringBuilder;

    .line 180
    .line 181
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 182
    .line 183
    .line 184
    invoke-virtual {p0, v1}, Landroidx/fragment/app/o;->q(I)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object p4

    .line 188
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object p2

    .line 201
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 202
    .line 203
    .line 204
    :goto_2
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->y0:Lcom/anagh/weather/utils/SunriseSunsetView;

    .line 205
    .line 206
    invoke-virtual {p1, v0}, Lcom/anagh/weather/utils/SunriseSunsetView;->setSunriseSunsetTime(F)V

    .line 207
    .line 208
    .line 209
    return-void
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

.method public final onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p2, :cond_3

    .line 2
    .line 3
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 4
    .line 5
    if-eqz p1, :cond_3

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/weather/WeatherFragment;->g0()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-string p1, "preference_unit"

    .line 15
    .line 16
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    const/4 v0, 0x7

    .line 21
    if-eqz p1, :cond_2

    .line 22
    .line 23
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 24
    .line 25
    invoke-static {p1}, Lcom/anagh/weather/network/n;->v(Landroid/content/Context;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iput-boolean p1, p0, Lcom/anagh/weather/WeatherFragment;->G0:Z

    .line 30
    .line 31
    const/4 p1, 0x0

    .line 32
    iput-boolean p1, p0, Lcom/anagh/weather/WeatherFragment;->Q0:Z

    .line 33
    .line 34
    iput-boolean p1, p0, Lcom/anagh/weather/WeatherFragment;->R0:Z

    .line 35
    .line 36
    iput-boolean p1, p0, Lcom/anagh/weather/WeatherFragment;->S0:Z

    .line 37
    .line 38
    iget p1, p0, Landroidx/fragment/app/o;->k:I

    .line 39
    .line 40
    if-lt p1, v0, :cond_1

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/anagh/weather/WeatherFragment;->h0()V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void

    .line 46
    :cond_2
    const-string p1, "preference_auto_refresh"

    .line 47
    .line 48
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_3

    .line 53
    .line 54
    iget p1, p0, Landroidx/fragment/app/o;->k:I

    .line 55
    .line 56
    if-lt p1, v0, :cond_3

    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/anagh/weather/WeatherFragment;->h0()V

    .line 59
    .line 60
    .line 61
    :cond_3
    :goto_0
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
.end method

.method public final v(Landroidx/fragment/app/FragmentActivity;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->v(Landroidx/fragment/app/FragmentActivity;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 9
    .line 10
    new-instance v0, Lw3/k0;

    .line 11
    .line 12
    invoke-direct {v0, p1}, Lw3/k0;-><init>(Landroid/content/Context;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/anagh/weather/WeatherFragment;->E0:Lw3/k0;

    .line 16
    .line 17
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 18
    .line 19
    invoke-static {p1}, Le5/b;->x(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->F0:Landroid/content/SharedPreferences;

    .line 24
    .line 25
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 26
    .line 27
    const-string v0, "location"

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Landroid/location/LocationManager;

    .line 34
    .line 35
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->H0:Landroid/location/LocationManager;

    .line 36
    .line 37
    return-void
    .line 38
    .line 39
.end method

.method public final x(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/anagh/weather/WeatherFragment;->P0:Z

    .line 3
    .line 4
    iget-object v1, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->m()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iput-object v1, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 19
    .line 20
    new-instance v2, Lw3/k0;

    .line 21
    .line 22
    invoke-direct {v2, v1}, Lw3/k0;-><init>(Landroid/content/Context;)V

    .line 23
    .line 24
    .line 25
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->E0:Lw3/k0;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 28
    .line 29
    invoke-static {v1}, Le5/b;->x(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iput-object v1, p0, Lcom/anagh/weather/WeatherFragment;->F0:Landroid/content/SharedPreferences;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 36
    .line 37
    const-string v2, "location"

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Landroid/location/LocationManager;

    .line 44
    .line 45
    iput-object v1, p0, Lcom/anagh/weather/WeatherFragment;->H0:Landroid/location/LocationManager;

    .line 46
    .line 47
    :cond_0
    const v1, 0x7f0d0078

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v1, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 55
    .line 56
    const p2, 0x7f0a0105

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 64
    .line 65
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->e0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 66
    .line 67
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 68
    .line 69
    const p2, 0x7f0a04d7

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 77
    .line 78
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->f0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 79
    .line 80
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 81
    .line 82
    const p2, 0x7f0a0144

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 90
    .line 91
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->g0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 92
    .line 93
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 94
    .line 95
    const p2, 0x7f0a0299

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 103
    .line 104
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->h0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 105
    .line 106
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 107
    .line 108
    const p2, 0x7f0a04ca

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 116
    .line 117
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->i0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 118
    .line 119
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 120
    .line 121
    const p2, 0x7f0a040d

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 129
    .line 130
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->j0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 131
    .line 132
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 133
    .line 134
    const p2, 0x7f0a0495

    .line 135
    .line 136
    .line 137
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 142
    .line 143
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->k0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 144
    .line 145
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 146
    .line 147
    const p2, 0x7f0a0496

    .line 148
    .line 149
    .line 150
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 155
    .line 156
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->l0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 157
    .line 158
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 159
    .line 160
    const p2, 0x7f0a0497

    .line 161
    .line 162
    .line 163
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    check-cast p1, Landroidx/appcompat/widget/AppCompatSeekBar;

    .line 168
    .line 169
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->z0:Landroidx/appcompat/widget/AppCompatSeekBar;

    .line 170
    .line 171
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 172
    .line 173
    const p2, 0x7f0a03ee

    .line 174
    .line 175
    .line 176
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 181
    .line 182
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->m0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 183
    .line 184
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 185
    .line 186
    const p2, 0x7f0a03f0

    .line 187
    .line 188
    .line 189
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 194
    .line 195
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->n0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 196
    .line 197
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 198
    .line 199
    const p2, 0x7f0a0227

    .line 200
    .line 201
    .line 202
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    check-cast p1, Landroidx/appcompat/widget/AppCompatImageView;

    .line 207
    .line 208
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->w0:Landroidx/appcompat/widget/AppCompatImageView;

    .line 209
    .line 210
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 211
    .line 212
    const p2, 0x7f0a0430

    .line 213
    .line 214
    .line 215
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 220
    .line 221
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->o0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 222
    .line 223
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 224
    .line 225
    const p2, 0x7f0a03ef

    .line 226
    .line 227
    .line 228
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    check-cast p1, Lcom/anagh/weather/utils/SunriseSunsetView;

    .line 233
    .line 234
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->y0:Lcom/anagh/weather/utils/SunriseSunsetView;

    .line 235
    .line 236
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 237
    .line 238
    const p2, 0x7f0a0116

    .line 239
    .line 240
    .line 241
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    check-cast p1, Lcom/anagh/weather/utils/WindCompassView;

    .line 246
    .line 247
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->x0:Lcom/anagh/weather/utils/WindCompassView;

    .line 248
    .line 249
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 250
    .line 251
    const p2, 0x7f0a0353

    .line 252
    .line 253
    .line 254
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 255
    .line 256
    .line 257
    move-result-object p1

    .line 258
    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 259
    .line 260
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->p0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 261
    .line 262
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 263
    .line 264
    const p2, 0x7f0a01dd

    .line 265
    .line 266
    .line 267
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 268
    .line 269
    .line 270
    move-result-object p1

    .line 271
    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 272
    .line 273
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->q0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 274
    .line 275
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 276
    .line 277
    const p2, 0x7f0a0218

    .line 278
    .line 279
    .line 280
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 281
    .line 282
    .line 283
    move-result-object p1

    .line 284
    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 285
    .line 286
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->r0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 287
    .line 288
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 289
    .line 290
    const p2, 0x7f0a0169

    .line 291
    .line 292
    .line 293
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 294
    .line 295
    .line 296
    move-result-object p1

    .line 297
    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 298
    .line 299
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->s0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 300
    .line 301
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 302
    .line 303
    const p2, 0x7f0a04a5

    .line 304
    .line 305
    .line 306
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 307
    .line 308
    .line 309
    move-result-object p1

    .line 310
    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 311
    .line 312
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->t0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 313
    .line 314
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 315
    .line 316
    const p2, 0x7f0a0332

    .line 317
    .line 318
    .line 319
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 320
    .line 321
    .line 322
    move-result-object p1

    .line 323
    check-cast p1, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 324
    .line 325
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->u0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 326
    .line 327
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 328
    .line 329
    const p2, 0x7f0a04d0

    .line 330
    .line 331
    .line 332
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 333
    .line 334
    .line 335
    move-result-object p1

    .line 336
    check-cast p1, Lcom/anagh/openliquid/internal/util/InfoProvided;

    .line 337
    .line 338
    iput-object p1, p0, Lcom/anagh/weather/WeatherFragment;->v0:Lcom/anagh/openliquid/internal/util/InfoProvided;

    .line 339
    .line 340
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 341
    .line 342
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 343
    .line 344
    .line 345
    move-result-object p1

    .line 346
    iget-object p2, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 347
    .line 348
    const v1, 0x7f0a0217

    .line 349
    .line 350
    .line 351
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 352
    .line 353
    .line 354
    move-result-object p2

    .line 355
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 356
    .line 357
    iput-object p2, p0, Lcom/anagh/weather/WeatherFragment;->A0:Landroidx/recyclerview/widget/RecyclerView;

    .line 358
    .line 359
    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 360
    .line 361
    invoke-direct {v1, v0}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {p2, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Lr0/L;)V

    .line 365
    .line 366
    .line 367
    iget-object p2, p0, Lcom/anagh/weather/WeatherFragment;->A0:Landroidx/recyclerview/widget/RecyclerView;

    .line 368
    .line 369
    const/4 v1, 0x1

    .line 370
    invoke-virtual {p2, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 371
    .line 372
    .line 373
    iget-object p2, p0, Lcom/anagh/weather/WeatherFragment;->A0:Landroidx/recyclerview/widget/RecyclerView;

    .line 374
    .line 375
    const/4 v2, 0x0

    .line 376
    invoke-virtual {p2, v2}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Lr0/I;)V

    .line 377
    .line 378
    .line 379
    iget-object p2, p0, Lcom/anagh/weather/WeatherFragment;->A0:Landroidx/recyclerview/widget/RecyclerView;

    .line 380
    .line 381
    const/16 v3, 0xc

    .line 382
    .line 383
    invoke-virtual {p2, v3}, Landroidx/recyclerview/widget/RecyclerView;->setItemViewCacheSize(I)V

    .line 384
    .line 385
    .line 386
    iget-object p2, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 387
    .line 388
    const v3, 0x7f0a0152

    .line 389
    .line 390
    .line 391
    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 392
    .line 393
    .line 394
    move-result-object p2

    .line 395
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 396
    .line 397
    iput-object p2, p0, Lcom/anagh/weather/WeatherFragment;->B0:Landroidx/recyclerview/widget/RecyclerView;

    .line 398
    .line 399
    new-instance v3, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 400
    .line 401
    invoke-direct {v3, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {p2, v3}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Lr0/L;)V

    .line 405
    .line 406
    .line 407
    iget-object p2, p0, Lcom/anagh/weather/WeatherFragment;->B0:Landroidx/recyclerview/widget/RecyclerView;

    .line 408
    .line 409
    invoke-virtual {p2, v0}, Landroidx/recyclerview/widget/RecyclerView;->setNestedScrollingEnabled(Z)V

    .line 410
    .line 411
    .line 412
    iget-object p2, p0, Lcom/anagh/weather/WeatherFragment;->B0:Landroidx/recyclerview/widget/RecyclerView;

    .line 413
    .line 414
    invoke-virtual {p2, v2}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Lr0/I;)V

    .line 415
    .line 416
    .line 417
    new-instance p2, LX3/k;

    .line 418
    .line 419
    invoke-direct {p2, p1}, LX3/k;-><init>(Landroid/content/Context;)V

    .line 420
    .line 421
    .line 422
    iput-object p2, p0, Lcom/anagh/weather/WeatherFragment;->C0:LX3/k;

    .line 423
    .line 424
    iget-object v0, p0, Lcom/anagh/weather/WeatherFragment;->A0:Landroidx/recyclerview/widget/RecyclerView;

    .line 425
    .line 426
    invoke-virtual {v0, p2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Lr0/D;)V

    .line 427
    .line 428
    .line 429
    new-instance p2, LX3/i;

    .line 430
    .line 431
    invoke-direct {p2, p1}, LX3/i;-><init>(Landroid/content/Context;)V

    .line 432
    .line 433
    .line 434
    iput-object p2, p0, Lcom/anagh/weather/WeatherFragment;->D0:LX3/i;

    .line 435
    .line 436
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->B0:Landroidx/recyclerview/widget/RecyclerView;

    .line 437
    .line 438
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Lr0/D;)V

    .line 439
    .line 440
    .line 441
    iget-object p1, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 442
    .line 443
    return-object p1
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
.end method

.method public final z()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/anagh/weather/WeatherFragment;->P0:Z

    .line 3
    .line 4
    iget-boolean v1, p0, Lcom/anagh/weather/WeatherFragment;->W0:Z

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/anagh/weather/WeatherFragment;->c0:Landroid/content/Context;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    :try_start_0
    iget-object v2, p0, Lcom/anagh/weather/WeatherFragment;->X0:Landroid/content/BroadcastReceiver;

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    :catchall_0
    const/4 v1, 0x0

    .line 18
    iput-boolean v1, p0, Lcom/anagh/weather/WeatherFragment;->W0:Z

    .line 19
    .line 20
    :cond_0
    iget-object v1, p0, Lcom/anagh/weather/WeatherFragment;->F0:Landroid/content/SharedPreferences;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-interface {v1, p0}, Landroid/content/SharedPreferences;->unregisterOnSharedPreferenceChangeListener(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    iget-object v1, p0, Lcom/anagh/weather/WeatherFragment;->L0:Lcom/anagh/weather/network/OpenWeather;

    .line 28
    .line 29
    invoke-virtual {v1, p0}, Lcom/anagh/weather/network/OpenWeather;->unregisterListener(Lcom/anagh/weather/network/o;)V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lcom/anagh/weather/WeatherFragment;->M0:Lh4/a;

    .line 33
    .line 34
    invoke-virtual {v1}, Lh4/a;->d()V

    .line 35
    .line 36
    .line 37
    iget-object v1, p0, Lcom/anagh/weather/WeatherFragment;->N0:Landroid/os/Handler;

    .line 38
    .line 39
    const/4 v2, 0x0

    .line 40
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iget-object v1, p0, Lcom/anagh/weather/WeatherFragment;->A0:Landroidx/recyclerview/widget/RecyclerView;

    .line 44
    .line 45
    if-eqz v1, :cond_2

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Lr0/D;)V

    .line 48
    .line 49
    .line 50
    :cond_2
    iget-object v1, p0, Lcom/anagh/weather/WeatherFragment;->B0:Landroidx/recyclerview/widget/RecyclerView;

    .line 51
    .line 52
    if-eqz v1, :cond_3

    .line 53
    .line 54
    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Lr0/D;)V

    .line 55
    .line 56
    .line 57
    :cond_3
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->C0:LX3/k;

    .line 58
    .line 59
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->D0:LX3/i;

    .line 60
    .line 61
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->A0:Landroidx/recyclerview/widget/RecyclerView;

    .line 62
    .line 63
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->B0:Landroidx/recyclerview/widget/RecyclerView;

    .line 64
    .line 65
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->d0:Landroid/view/View;

    .line 66
    .line 67
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->e0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 68
    .line 69
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->f0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 70
    .line 71
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->g0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 72
    .line 73
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->h0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 74
    .line 75
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->i0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 76
    .line 77
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->j0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 78
    .line 79
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->k0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 80
    .line 81
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->l0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 82
    .line 83
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->z0:Landroidx/appcompat/widget/AppCompatSeekBar;

    .line 84
    .line 85
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->m0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 86
    .line 87
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->n0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 88
    .line 89
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->w0:Landroidx/appcompat/widget/AppCompatImageView;

    .line 90
    .line 91
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->o0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 92
    .line 93
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->y0:Lcom/anagh/weather/utils/SunriseSunsetView;

    .line 94
    .line 95
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->x0:Lcom/anagh/weather/utils/WindCompassView;

    .line 96
    .line 97
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->p0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 98
    .line 99
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->q0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 100
    .line 101
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->r0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 102
    .line 103
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->s0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 104
    .line 105
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->t0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 106
    .line 107
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->u0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 108
    .line 109
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->v0:Lcom/anagh/openliquid/internal/util/InfoProvided;

    .line 110
    .line 111
    const/high16 v1, -0x80000000

    .line 112
    .line 113
    iput v1, p0, Lcom/anagh/weather/WeatherFragment;->T0:I

    .line 114
    .line 115
    iput-object v2, p0, Lcom/anagh/weather/WeatherFragment;->U0:Ljava/lang/Boolean;

    .line 116
    .line 117
    iput-boolean v0, p0, Landroidx/fragment/app/o;->N:Z

    .line 118
    .line 119
    return-void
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
.end method
