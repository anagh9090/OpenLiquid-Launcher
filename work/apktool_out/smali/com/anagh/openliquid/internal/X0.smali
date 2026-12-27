.class public final Lcom/anagh/openliquid/internal/X0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final w:Ljava/lang/Object;


# instance fields
.field public final a:Lcom/anagh/openliquid/internal/H2;

.field public final b:Lcom/anagh/openliquid/internal/compat/r;

.field public final c:Lcom/anagh/openliquid/internal/V0;

.field public final d:Landroid/os/Handler;

.field public final e:Ljava/util/HashMap;

.field public final f:Ljava/util/HashMap;

.field public final g:Ljava/util/HashMap;

.field public final h:Landroid/content/Context;

.field public final i:Landroid/content/pm/PackageManager;

.field public final j:Lcom/anagh/openliquid/internal/compat/j;

.field public final k:Landroid/content/SharedPreferences;

.field public final l:Ljava/util/HashMap;

.field public final m:I

.field public final n:I

.field public final o:I

.field public final p:Landroid/graphics/BitmapFactory$Options;

.field public final q:Landroid/graphics/Rect;

.field public final r:Landroid/graphics/Rect;

.field public s:Ljava/lang/String;

.field public t:Landroid/graphics/Bitmap;

.field public u:Landroid/graphics/Canvas;

.field public v:Landroid/graphics/Paint;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/anagh/openliquid/internal/X0;->w:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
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

.method public constructor <init>(Landroid/content/Context;Lcom/anagh/openliquid/internal/g1;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/anagh/openliquid/internal/H2;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/anagh/openliquid/internal/H2;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/anagh/openliquid/internal/X0;->a:Lcom/anagh/openliquid/internal/H2;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/anagh/openliquid/internal/X0;->e:Ljava/util/HashMap;

    .line 17
    .line 18
    new-instance v0, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/anagh/openliquid/internal/X0;->f:Ljava/util/HashMap;

    .line 24
    .line 25
    new-instance v0, Ljava/util/HashMap;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/anagh/openliquid/internal/X0;->g:Ljava/util/HashMap;

    .line 31
    .line 32
    new-instance v0, Ljava/util/HashMap;

    .line 33
    .line 34
    const/16 v1, 0x32

    .line 35
    .line 36
    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, Lcom/anagh/openliquid/internal/X0;->l:Ljava/util/HashMap;

    .line 40
    .line 41
    new-instance v0, Landroid/graphics/Rect;

    .line 42
    .line 43
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Lcom/anagh/openliquid/internal/X0;->q:Landroid/graphics/Rect;

    .line 47
    .line 48
    new-instance v0, Landroid/graphics/Rect;

    .line 49
    .line 50
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, Lcom/anagh/openliquid/internal/X0;->r:Landroid/graphics/Rect;

    .line 54
    .line 55
    iput-object p1, p0, Lcom/anagh/openliquid/internal/X0;->h:Landroid/content/Context;

    .line 56
    .line 57
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iput-object v0, p0, Lcom/anagh/openliquid/internal/X0;->i:Landroid/content/pm/PackageManager;

    .line 62
    .line 63
    invoke-static {p1}, Lcom/anagh/openliquid/internal/compat/r;->e(Landroid/content/Context;)Lcom/anagh/openliquid/internal/compat/r;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    iput-object v0, p0, Lcom/anagh/openliquid/internal/X0;->b:Lcom/anagh/openliquid/internal/compat/r;

    .line 68
    .line 69
    invoke-static {p1}, Lcom/anagh/openliquid/internal/compat/j;->c(Landroid/content/Context;)Lcom/anagh/openliquid/internal/compat/j;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iput-object v0, p0, Lcom/anagh/openliquid/internal/X0;->j:Lcom/anagh/openliquid/internal/compat/j;

    .line 74
    .line 75
    sget-object v0, Lcom/anagh/openliquid/internal/f3;->a:Landroid/graphics/Rect;

    .line 76
    .line 77
    const-string v0, "com.anagh.openliquid.internal.prefs"

    .line 78
    .line 79
    const/4 v1, 0x0

    .line 80
    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    iput-object v0, p0, Lcom/anagh/openliquid/internal/X0;->k:Landroid/content/SharedPreferences;

    .line 85
    .line 86
    iget v0, p2, Lcom/anagh/openliquid/internal/g1;->i:I

    .line 87
    .line 88
    iput v0, p0, Lcom/anagh/openliquid/internal/X0;->m:I

    .line 89
    .line 90
    new-instance v0, Lcom/anagh/openliquid/internal/V0;

    .line 91
    .line 92
    iget p2, p2, Lcom/anagh/openliquid/internal/g1;->h:I

    .line 93
    .line 94
    invoke-direct {v0, p1, p2}, Lcom/anagh/openliquid/internal/V0;-><init>(Landroid/content/Context;I)V

    .line 95
    .line 96
    .line 97
    iput-object v0, p0, Lcom/anagh/openliquid/internal/X0;->c:Lcom/anagh/openliquid/internal/V0;

    .line 98
    .line 99
    new-instance p2, Landroid/os/Handler;

    .line 100
    .line 101
    sget-object v0, Lcom/anagh/openliquid/internal/LauncherModel;->A:Landroid/os/HandlerThread;

    .line 102
    .line 103
    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-direct {p2, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 108
    .line 109
    .line 110
    iput-object p2, p0, Lcom/anagh/openliquid/internal/X0;->d:Landroid/os/Handler;

    .line 111
    .line 112
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    const v0, 0x7f0602af

    .line 117
    .line 118
    .line 119
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getColor(I)I

    .line 120
    .line 121
    .line 122
    move-result p2

    .line 123
    iput p2, p0, Lcom/anagh/openliquid/internal/X0;->n:I

    .line 124
    .line 125
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    const p2, 0x7f0602b0

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getColor(I)I

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    iput p1, p0, Lcom/anagh/openliquid/internal/X0;->o:I

    .line 137
    .line 138
    new-instance p1, Landroid/graphics/BitmapFactory$Options;

    .line 139
    .line 140
    invoke-direct {p1}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 141
    .line 142
    .line 143
    iput-object p1, p0, Lcom/anagh/openliquid/internal/X0;->p:Landroid/graphics/BitmapFactory$Options;

    .line 144
    .line 145
    sget-object p2, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 146
    .line 147
    iput-object p2, p1, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 148
    .line 149
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/X0;->X()V

    .line 150
    .line 151
    .line 152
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
.end method

.method public static M(Landroid/content/ContentValues;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    const-string v1, "customIcon"

    .line 7
    .line 8
    invoke-virtual {p0, v1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 9
    .line 10
    .line 11
    const-string v1, "iconName"

    .line 12
    .line 13
    invoke-virtual {p0, v1}, Landroid/content/ContentValues;->putNull(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v1, "data1"

    .line 17
    .line 18
    invoke-virtual {p0, v1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 19
    .line 20
    .line 21
    const-string v1, "lastUpdated"

    .line 22
    .line 23
    invoke-virtual {p0, v1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 24
    .line 25
    .line 26
    const-string v1, "version"

    .line 27
    .line 28
    invoke-virtual {p0, v1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 29
    .line 30
    .line 31
    const-string v1, "data3"

    .line 32
    .line 33
    invoke-virtual {p0, v1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "data4"

    .line 37
    .line 38
    invoke-virtual {p0, v0}, Landroid/content/ContentValues;->putNull(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    return-void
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

.method public static g()Landroid/content/ContentValues;
    .locals 3

    .line 1
    new-instance v0, Landroid/content/ContentValues;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Landroid/content/ContentValues;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "history"

    .line 16
    .line 17
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 18
    .line 19
    .line 20
    return-object v0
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

.method public static x(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;)Lw3/m;
    .locals 2

    .line 1
    new-instance v0, Landroid/content/ComponentName;

    .line 2
    .line 3
    const-string v1, "."

    .line 4
    .line 5
    invoke-static {p0, v1}, Lcom/google/android/gms/internal/ads/Up;->n(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, p0, v1}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    new-instance p0, Lw3/m;

    .line 13
    .line 14
    invoke-direct {p0, v0, p1}, Lw3/m;-><init>(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 15
    .line 16
    .line 17
    return-object p0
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


# virtual methods
.method public final declared-synchronized A(Lcom/anagh/openliquid/internal/W2;Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/f;Lcom/anagh/openliquid/internal/compat/q;ZZ)V
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    move-object v1, p0

    .line 3
    move-object v2, p2

    .line 4
    move-object v3, p3

    .line 5
    move-object v4, p4

    .line 6
    move v5, p5

    .line 7
    move v6, p6

    .line 8
    :try_start_0
    invoke-virtual/range {v1 .. v6}, Lcom/anagh/openliquid/internal/X0;->e(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/f;Lcom/anagh/openliquid/internal/compat/q;ZZ)Lcom/anagh/openliquid/internal/T0;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    iget-object p3, p2, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 13
    .line 14
    if-nez p3, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0, v4}, Lcom/anagh/openliquid/internal/X0;->m(Lcom/anagh/openliquid/internal/compat/q;)Landroid/graphics/Bitmap;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    :cond_0
    iput-object p3, p1, Lcom/anagh/openliquid/internal/W2;->G:Landroid/graphics/Bitmap;

    .line 21
    .line 22
    iget-object p3, p2, Lcom/anagh/openliquid/internal/T0;->d:Ljava/lang/CharSequence;

    .line 23
    .line 24
    invoke-static {p3}, Lcom/anagh/openliquid/internal/f3;->J(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    iput-object p3, p1, Lcom/anagh/openliquid/internal/i1;->y:Ljava/lang/CharSequence;

    .line 29
    .line 30
    iget-object p3, p2, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 31
    .line 32
    iget-object p4, v1, Lcom/anagh/openliquid/internal/X0;->g:Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-virtual {p4, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p4

    .line 38
    if-ne p4, p3, :cond_1

    .line 39
    .line 40
    const/4 p3, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/4 p3, 0x0

    .line 43
    :goto_0
    iput-boolean p3, p1, Lcom/anagh/openliquid/internal/W2;->D:Z

    .line 44
    .line 45
    iget-boolean p2, p2, Lcom/anagh/openliquid/internal/T0;->f:Z

    .line 46
    .line 47
    iput-boolean p2, p1, Lcom/anagh/openliquid/internal/W2;->E:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    .line 49
    monitor-exit p0

    .line 50
    return-void

    .line 51
    :catchall_0
    move-exception v0

    .line 52
    move-object p1, v0

    .line 53
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 54
    throw p1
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
.end method

.method public final declared-synchronized B(Lcom/anagh/openliquid/internal/W2;Landroid/content/Intent;Lcom/anagh/openliquid/internal/compat/q;Z)V
    .locals 8

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p2}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 3
    .line 4
    .line 5
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 6
    if-nez v3, :cond_0

    .line 7
    .line 8
    :try_start_1
    invoke-virtual {p0, p3}, Lcom/anagh/openliquid/internal/X0;->m(Lcom/anagh/openliquid/internal/compat/q;)Landroid/graphics/Bitmap;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    iput-object p2, p1, Lcom/anagh/openliquid/internal/W2;->G:Landroid/graphics/Bitmap;

    .line 13
    .line 14
    const-string p2, ""

    .line 15
    .line 16
    iput-object p2, p1, Lcom/anagh/openliquid/internal/i1;->y:Ljava/lang/CharSequence;

    .line 17
    .line 18
    const/4 p2, 0x1

    .line 19
    iput-boolean p2, p1, Lcom/anagh/openliquid/internal/W2;->D:Z

    .line 20
    .line 21
    const/4 p2, 0x0

    .line 22
    iput-boolean p2, p1, Lcom/anagh/openliquid/internal/W2;->E:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    .line 24
    move-object v1, p0

    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    move-object p1, v0

    .line 28
    move-object v1, p0

    .line 29
    goto :goto_2

    .line 30
    :cond_0
    :try_start_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->j:Lcom/anagh/openliquid/internal/compat/j;

    .line 31
    .line 32
    invoke-virtual {v0, p2, p3}, Lcom/anagh/openliquid/internal/compat/j;->g(Landroid/content/Intent;Lcom/anagh/openliquid/internal/compat/q;)Lcom/anagh/openliquid/internal/compat/f;

    .line 33
    .line 34
    .line 35
    move-result-object v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 36
    const/4 v6, 0x1

    .line 37
    move-object v1, p0

    .line 38
    move-object v2, p1

    .line 39
    move-object v5, p3

    .line 40
    move v7, p4

    .line 41
    :try_start_3
    invoke-virtual/range {v1 .. v7}, Lcom/anagh/openliquid/internal/X0;->A(Lcom/anagh/openliquid/internal/W2;Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/f;Lcom/anagh/openliquid/internal/compat/q;ZZ)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 42
    .line 43
    .line 44
    :goto_0
    monitor-exit p0

    .line 45
    return-void

    .line 46
    :catchall_1
    move-exception v0

    .line 47
    :goto_1
    move-object p1, v0

    .line 48
    goto :goto_2

    .line 49
    :catchall_2
    move-exception v0

    .line 50
    move-object v1, p0

    .line 51
    goto :goto_1

    .line 52
    :goto_2
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 53
    throw p1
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
.end method

.method public final declared-synchronized C(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;ZLs3/f;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/anagh/openliquid/internal/X0;->o(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;Z)Lcom/anagh/openliquid/internal/T0;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object p3, p1, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 7
    .line 8
    if-nez p3, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/X0;->m(Lcom/anagh/openliquid/internal/compat/q;)Landroid/graphics/Bitmap;

    .line 11
    .line 12
    .line 13
    move-result-object p3

    .line 14
    :cond_0
    iput-object p3, p4, Ls3/f;->B:Landroid/graphics/Bitmap;

    .line 15
    .line 16
    iget-object p2, p1, Lcom/anagh/openliquid/internal/T0;->d:Ljava/lang/CharSequence;

    .line 17
    .line 18
    invoke-static {p2}, Lcom/anagh/openliquid/internal/f3;->J(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    iput-object p2, p4, Lcom/anagh/openliquid/internal/i1;->y:Ljava/lang/CharSequence;

    .line 23
    .line 24
    iget-boolean p2, p1, Lcom/anagh/openliquid/internal/T0;->f:Z

    .line 25
    .line 26
    iput-boolean p2, p4, Ls3/f;->C:Z

    .line 27
    .line 28
    iget-object p1, p1, Lcom/anagh/openliquid/internal/T0;->e:Ljava/lang/CharSequence;

    .line 29
    .line 30
    iput-object p1, p4, Lcom/anagh/openliquid/internal/i1;->z:Ljava/lang/CharSequence;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    monitor-exit p0

    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    throw p1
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
.end method

.method public final declared-synchronized D()V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->l:Ljava/util/HashMap;

    .line 3
    .line 4
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/anagh/openliquid/internal/X0;->t:Landroid/graphics/Bitmap;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/anagh/openliquid/internal/X0;->u:Landroid/graphics/Canvas;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/anagh/openliquid/internal/X0;->v:Landroid/graphics/Paint;

    .line 13
    .line 14
    invoke-static {}, Lw3/b;->d()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/X0;->X()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 18
    .line 19
    .line 20
    :try_start_1
    new-instance v1, Landroid/content/ContentValues;

    .line 21
    .line 22
    const/4 v2, 0x5

    .line 23
    invoke-direct {v1, v2}, Landroid/content/ContentValues;-><init>(I)V

    .line 24
    .line 25
    .line 26
    const-string v2, "lastUpdated"

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {v1, v2, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 34
    .line 35
    .line 36
    const-string v2, "version"

    .line 37
    .line 38
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-virtual {v1, v2, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 43
    .line 44
    .line 45
    const-string v2, "system_state"

    .line 46
    .line 47
    const-string v4, ""

    .line 48
    .line 49
    invoke-virtual {v1, v2, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const-string v2, "data3"

    .line 53
    .line 54
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {v1, v2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 59
    .line 60
    .line 61
    const-string v2, "data4"

    .line 62
    .line 63
    invoke-virtual {v1, v2}, Landroid/content/ContentValues;->putNull(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    iget-object v2, p0, Lcom/anagh/openliquid/internal/X0;->c:Lcom/anagh/openliquid/internal/V0;

    .line 67
    .line 68
    invoke-virtual {v2, v1, v0, v0}, Lr0/n;->j(Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 69
    .line 70
    .line 71
    new-instance v1, Landroid/content/ContentValues;

    .line 72
    .line 73
    const/4 v2, 0x2

    .line 74
    invoke-direct {v1, v2}, Landroid/content/ContentValues;-><init>(I)V

    .line 75
    .line 76
    .line 77
    const-string v2, "icon"

    .line 78
    .line 79
    invoke-virtual {v1, v2}, Landroid/content/ContentValues;->putNull(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    const-string v2, "icon_low_res"

    .line 83
    .line 84
    invoke-virtual {v1, v2}, Landroid/content/ContentValues;->putNull(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    iget-object v2, p0, Lcom/anagh/openliquid/internal/X0;->c:Lcom/anagh/openliquid/internal/V0;

    .line 88
    .line 89
    const-string v3, "customIcon = 0 OR data1 IN (0, -1, 1)"

    .line 90
    .line 91
    invoke-virtual {v2, v1, v3, v0}, Lr0/n;->j(Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :catchall_0
    move-exception v0

    .line 96
    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 97
    .line 98
    .line 99
    :goto_0
    monitor-exit p0

    .line 100
    return-void

    .line 101
    :catchall_1
    move-exception v0

    .line 102
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 103
    throw v0
    .line 104
    .line 105
    .line 106
    .line 107
.end method

.method public final E(ILjava/lang/String;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->e:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/lang/Integer;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-ne v1, p1, :cond_0

    .line 17
    .line 18
    return v2

    .line 19
    :cond_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->containsValue(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_1

    .line 28
    .line 29
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v0, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    return v2

    .line 37
    :cond_1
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

.method public final F(ILjava/lang/String;)Z
    .locals 2

    .line 1
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_4

    .line 7
    .line 8
    const-string v0, "__system_default__"

    .line 9
    .line 10
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    const/4 v0, 0x2

    .line 18
    if-eq p1, v0, :cond_4

    .line 19
    .line 20
    const-string v0, "/"

    .line 21
    .line 22
    invoke-virtual {p2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    const/4 v0, 0x1

    .line 30
    if-eq p1, v0, :cond_3

    .line 31
    .line 32
    if-nez p1, :cond_2

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    return v1

    .line 36
    :cond_3
    :goto_0
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/X0;->y(Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-nez p1, :cond_4

    .line 41
    .line 42
    return v0

    .line 43
    :cond_4
    :goto_1
    return v1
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

.method public final G(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;)Z
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "/%"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    :try_start_0
    iget-object v4, v0, Lcom/anagh/openliquid/internal/X0;->b:Lcom/anagh/openliquid/internal/compat/r;

    .line 8
    .line 9
    move-object/from16 v5, p2

    .line 10
    .line 11
    invoke-virtual {v4, v5}, Lcom/anagh/openliquid/internal/compat/r;->f(Lcom/anagh/openliquid/internal/compat/q;)J

    .line 12
    .line 13
    .line 14
    move-result-wide v4

    .line 15
    iget-object v6, v0, Lcom/anagh/openliquid/internal/X0;->c:Lcom/anagh/openliquid/internal/V0;

    .line 16
    .line 17
    const-string v7, "customIcon"

    .line 18
    .line 19
    const-string v8, "iconName"

    .line 20
    .line 21
    const-string v9, "data1"

    .line 22
    .line 23
    filled-new-array {v7, v8, v9}, [Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v12

    .line 27
    const-string v13, "componentName LIKE ? AND profileId = ? AND (customIcon > 0 OR (iconName IS NOT NULL AND iconName != \'\'))"

    .line 28
    .line 29
    move-object/from16 v7, p1

    .line 30
    .line 31
    invoke-virtual {v7, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-static {v4, v5}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    filled-new-array {v1, v4}, [Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v14

    .line 43
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 44
    .line 45
    .line 46
    :try_start_1
    iget-object v1, v6, Lr0/n;->c:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v1, Lcom/anagh/weather/g;

    .line 49
    .line 50
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 51
    .line 52
    .line 53
    move-result-object v10

    .line 54
    iget-object v1, v6, Lr0/n;->b:Ljava/lang/Object;

    .line 55
    .line 56
    move-object v11, v1

    .line 57
    check-cast v11, Ljava/lang/String;

    .line 58
    .line 59
    const/16 v17, 0x0

    .line 60
    .line 61
    const/16 v18, 0x0

    .line 62
    .line 63
    const/4 v15, 0x0

    .line 64
    const/16 v16, 0x0

    .line 65
    .line 66
    invoke-virtual/range {v10 .. v18}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 67
    .line 68
    .line 69
    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 70
    goto :goto_0

    .line 71
    :catchall_0
    nop

    .line 72
    :goto_0
    if-eqz v3, :cond_2

    .line 73
    .line 74
    :cond_0
    :try_start_2
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-eqz v1, :cond_2

    .line 79
    .line 80
    invoke-interface {v3, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    const/4 v4, 0x1

    .line 85
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    const/4 v6, 0x2

    .line 90
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    invoke-virtual {v0, v6, v5}, Lcom/anagh/openliquid/internal/X0;->F(ILjava/lang/String;)Z

    .line 95
    .line 96
    .line 97
    move-result v6

    .line 98
    if-nez v6, :cond_0

    .line 99
    .line 100
    if-gtz v1, :cond_1

    .line 101
    .line 102
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 103
    .line 104
    .line 105
    move-result v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 106
    if-nez v1, :cond_0

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :catchall_1
    nop

    .line 110
    goto :goto_3

    .line 111
    :cond_1
    :goto_1
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 112
    .line 113
    .line 114
    return v4

    .line 115
    :cond_2
    if-eqz v3, :cond_3

    .line 116
    .line 117
    :goto_2
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 118
    .line 119
    .line 120
    goto :goto_4

    .line 121
    :goto_3
    if-eqz v3, :cond_3

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_3
    :goto_4
    return v2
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

.method public final H(Lcom/anagh/openliquid/internal/compat/f;)Landroid/graphics/drawable/Drawable;
    .locals 8

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/X0;->m:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/compat/f;->d(I)Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    .line 7
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    goto :goto_0

    .line 9
    :catchall_0
    nop

    .line 10
    move-object v2, v1

    .line 11
    :goto_0
    if-eqz v2, :cond_0

    .line 12
    .line 13
    invoke-static {v2}, Lw3/b;->n(Landroid/graphics/drawable/Drawable;)Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-nez v3, :cond_0

    .line 18
    .line 19
    return-object v2

    .line 20
    :cond_0
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/compat/f;->a()Landroid/content/pm/ApplicationInfo;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    if-eqz p1, :cond_3

    .line 25
    .line 26
    iget v3, p1, Landroid/content/pm/ApplicationInfo;->icon:I

    .line 27
    .line 28
    if-eqz v3, :cond_3

    .line 29
    .line 30
    :try_start_1
    iget-object v3, p0, Lcom/anagh/openliquid/internal/X0;->i:Landroid/content/pm/PackageManager;

    .line 31
    .line 32
    invoke-virtual {v3, p1}, Landroid/content/pm/PackageManager;->getResourcesForApplication(Landroid/content/pm/ApplicationInfo;)Landroid/content/res/Resources;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    iget v4, p1, Landroid/content/pm/ApplicationInfo;->icon:I

    .line 37
    .line 38
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    if-eqz v5, :cond_1

    .line 43
    .line 44
    const-string v6, "_round"

    .line 45
    .line 46
    invoke-virtual {v5, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    if-eqz v6, :cond_1

    .line 51
    .line 52
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    add-int/lit8 v6, v6, -0x6

    .line 57
    .line 58
    const/4 v7, 0x0

    .line 59
    invoke-virtual {v5, v7, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    iget v6, p1, Landroid/content/pm/ApplicationInfo;->icon:I

    .line 64
    .line 65
    invoke-virtual {v3, v6}, Landroid/content/res/Resources;->getResourceTypeName(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    iget p1, p1, Landroid/content/pm/ApplicationInfo;->icon:I

    .line 70
    .line 71
    invoke-virtual {v3, p1}, Landroid/content/res/Resources;->getResourcePackageName(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {v3, v5, v6, p1}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_1

    .line 80
    .line 81
    move v4, p1

    .line 82
    goto :goto_1

    .line 83
    :catchall_1
    nop

    .line 84
    goto :goto_2

    .line 85
    :cond_1
    :goto_1
    if-eqz v4, :cond_3

    .line 86
    .line 87
    invoke-virtual {v3, v4, v0, v1}, Landroid/content/res/Resources;->getDrawableForDensity(IILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    if-eqz p1, :cond_2

    .line 92
    .line 93
    invoke-static {p1}, Lw3/b;->n(Landroid/graphics/drawable/Drawable;)Z

    .line 94
    .line 95
    .line 96
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 97
    if-nez v0, :cond_2

    .line 98
    .line 99
    return-object p1

    .line 100
    :cond_2
    if-nez v2, :cond_3

    .line 101
    .line 102
    move-object v2, p1

    .line 103
    :cond_3
    :goto_2
    if-nez v2, :cond_4

    .line 104
    .line 105
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/X0;->p()Landroid/graphics/drawable/Drawable;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    :cond_4
    return-object v2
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
.end method

.method public final I(Landroid/graphics/Bitmap;Ljava/lang/String;IIILjava/lang/String;IILandroid/graphics/Bitmap;)Landroid/content/ContentValues;
    .locals 3

    .line 1
    new-instance v0, Landroid/content/ContentValues;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "icon"

    .line 7
    .line 8
    invoke-static {p1}, Lcom/anagh/openliquid/internal/f3;->s(Landroid/graphics/Bitmap;)[B

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 13
    .line 14
    .line 15
    const-string v1, "label"

    .line 16
    .line 17
    invoke-virtual {v0, v1, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string p2, "system_state"

    .line 21
    .line 22
    iget-object v1, p0, Lcom/anagh/openliquid/internal/X0;->s:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v0, p2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string p2, "customIcon"

    .line 28
    .line 29
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v0, p2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 34
    .line 35
    .line 36
    const/4 p2, 0x0

    .line 37
    const/4 v1, 0x1

    .line 38
    if-lez p4, :cond_3

    .line 39
    .line 40
    const/4 p4, -0x1

    .line 41
    if-eq p7, p4, :cond_2

    .line 42
    .line 43
    if-ne p5, p4, :cond_0

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    if-ne p7, v1, :cond_1

    .line 47
    .line 48
    if-lez p5, :cond_1

    .line 49
    .line 50
    :try_start_0
    const-string p4, "data1"

    .line 51
    .line 52
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 53
    .line 54
    .line 55
    move-result-object p6

    .line 56
    invoke-virtual {v0, p4, p6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 57
    .line 58
    .line 59
    const-string p4, "iconName"

    .line 60
    .line 61
    iget-object p6, p0, Lcom/anagh/openliquid/internal/X0;->h:Landroid/content/Context;

    .line 62
    .line 63
    invoke-virtual {p6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 64
    .line 65
    .line 66
    move-result-object p6

    .line 67
    invoke-virtual {p6, p5}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p5

    .line 71
    invoke-virtual {v0, p4, p5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    goto :goto_2

    .line 75
    :catchall_0
    move-exception p4

    .line 76
    goto :goto_1

    .line 77
    :cond_1
    const/4 p4, 0x2

    .line 78
    if-ne p7, p4, :cond_4

    .line 79
    .line 80
    invoke-static {p6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 81
    .line 82
    .line 83
    move-result p5

    .line 84
    if-nez p5, :cond_4

    .line 85
    .line 86
    const-string p5, "data1"

    .line 87
    .line 88
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object p4

    .line 92
    invoke-virtual {v0, p5, p4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 93
    .line 94
    .line 95
    const-string p4, "iconName"

    .line 96
    .line 97
    invoke-virtual {v0, p4, p6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_2
    :goto_0
    const-string p5, "data1"

    .line 102
    .line 103
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 104
    .line 105
    .line 106
    move-result-object p4

    .line 107
    invoke-virtual {v0, p5, p4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 108
    .line 109
    .line 110
    const-string p4, "iconName"

    .line 111
    .line 112
    const-string p5, "__system_default__"

    .line 113
    .line 114
    invoke-virtual {v0, p4, p5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_3
    const-string p4, "data1"

    .line 119
    .line 120
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object p5

    .line 124
    invoke-virtual {v0, p4, p5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 125
    .line 126
    .line 127
    const-string p4, "iconName"

    .line 128
    .line 129
    invoke-virtual {v0, p4}, Landroid/content/ContentValues;->putNull(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 130
    .line 131
    .line 132
    goto :goto_2

    .line 133
    :goto_1
    invoke-virtual {p4}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    :cond_4
    :goto_2
    invoke-static {}, Lw3/b;->q()Z

    .line 137
    .line 138
    .line 139
    move-result p4

    .line 140
    if-eqz p4, :cond_7

    .line 141
    .line 142
    const/high16 p4, 0x1000000

    .line 143
    .line 144
    and-int/2addr p4, p8

    .line 145
    if-eqz p4, :cond_7

    .line 146
    .line 147
    const-string p4, "data3"

    .line 148
    .line 149
    invoke-static {p8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 150
    .line 151
    .line 152
    move-result-object p5

    .line 153
    invoke-virtual {v0, p4, p5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 154
    .line 155
    .line 156
    const/high16 p4, 0x2000000

    .line 157
    .line 158
    and-int/2addr p4, p8

    .line 159
    if-eqz p4, :cond_5

    .line 160
    .line 161
    invoke-static {p9}, Lw3/b;->e(Landroid/graphics/Bitmap;)[B

    .line 162
    .line 163
    .line 164
    move-result-object p4

    .line 165
    goto :goto_3

    .line 166
    :cond_5
    const/4 p4, 0x0

    .line 167
    :goto_3
    if-eqz p4, :cond_6

    .line 168
    .line 169
    const-string p5, "data4"

    .line 170
    .line 171
    invoke-virtual {v0, p5, p4}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 172
    .line 173
    .line 174
    goto :goto_4

    .line 175
    :cond_6
    const-string p4, "data4"

    .line 176
    .line 177
    invoke-virtual {v0, p4}, Landroid/content/ContentValues;->putNull(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    :cond_7
    :goto_4
    if-nez p3, :cond_8

    .line 181
    .line 182
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 183
    .line 184
    .line 185
    move-result p2

    .line 186
    div-int/lit8 p2, p2, 0x5

    .line 187
    .line 188
    invoke-static {v1, p2}, Ljava/lang/Math;->max(II)I

    .line 189
    .line 190
    .line 191
    move-result p2

    .line 192
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 193
    .line 194
    .line 195
    move-result p3

    .line 196
    div-int/lit8 p3, p3, 0x5

    .line 197
    .line 198
    invoke-static {v1, p3}, Ljava/lang/Math;->max(II)I

    .line 199
    .line 200
    .line 201
    move-result p3

    .line 202
    invoke-static {p1, p2, p3, v1}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    .line 203
    .line 204
    .line 205
    move-result-object p2

    .line 206
    const-string p3, "icon_low_res"

    .line 207
    .line 208
    invoke-static {p2}, Lcom/anagh/openliquid/internal/f3;->s(Landroid/graphics/Bitmap;)[B

    .line 209
    .line 210
    .line 211
    move-result-object p4

    .line 212
    invoke-virtual {v0, p3, p4}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 213
    .line 214
    .line 215
    if-eq p2, p1, :cond_b

    .line 216
    .line 217
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->recycle()V

    .line 218
    .line 219
    .line 220
    goto/16 :goto_6

    .line 221
    .line 222
    :cond_8
    monitor-enter p0

    .line 223
    :try_start_1
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 224
    .line 225
    .line 226
    move-result p4

    .line 227
    div-int/lit8 p4, p4, 0x5

    .line 228
    .line 229
    invoke-static {v1, p4}, Ljava/lang/Math;->max(II)I

    .line 230
    .line 231
    .line 232
    move-result p4

    .line 233
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 234
    .line 235
    .line 236
    move-result p5

    .line 237
    div-int/lit8 p5, p5, 0x5

    .line 238
    .line 239
    invoke-static {v1, p5}, Ljava/lang/Math;->max(II)I

    .line 240
    .line 241
    .line 242
    move-result p5

    .line 243
    iget-object p6, p0, Lcom/anagh/openliquid/internal/X0;->t:Landroid/graphics/Bitmap;

    .line 244
    .line 245
    if-eqz p6, :cond_9

    .line 246
    .line 247
    invoke-virtual {p6}, Landroid/graphics/Bitmap;->getWidth()I

    .line 248
    .line 249
    .line 250
    move-result p6

    .line 251
    if-ne p6, p4, :cond_9

    .line 252
    .line 253
    iget-object p6, p0, Lcom/anagh/openliquid/internal/X0;->t:Landroid/graphics/Bitmap;

    .line 254
    .line 255
    invoke-virtual {p6}, Landroid/graphics/Bitmap;->getHeight()I

    .line 256
    .line 257
    .line 258
    move-result p6

    .line 259
    if-eq p6, p5, :cond_a

    .line 260
    .line 261
    goto :goto_5

    .line 262
    :catchall_1
    move-exception p1

    .line 263
    goto :goto_7

    .line 264
    :cond_9
    :goto_5
    sget-object p6, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 265
    .line 266
    invoke-static {p4, p5, p6}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 267
    .line 268
    .line 269
    move-result-object p4

    .line 270
    iput-object p4, p0, Lcom/anagh/openliquid/internal/X0;->t:Landroid/graphics/Bitmap;

    .line 271
    .line 272
    new-instance p4, Landroid/graphics/Canvas;

    .line 273
    .line 274
    iget-object p5, p0, Lcom/anagh/openliquid/internal/X0;->t:Landroid/graphics/Bitmap;

    .line 275
    .line 276
    invoke-direct {p4, p5}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 277
    .line 278
    .line 279
    iput-object p4, p0, Lcom/anagh/openliquid/internal/X0;->u:Landroid/graphics/Canvas;

    .line 280
    .line 281
    new-instance p4, Landroid/graphics/Paint;

    .line 282
    .line 283
    const/4 p5, 0x3

    .line 284
    invoke-direct {p4, p5}, Landroid/graphics/Paint;-><init>(I)V

    .line 285
    .line 286
    .line 287
    iput-object p4, p0, Lcom/anagh/openliquid/internal/X0;->v:Landroid/graphics/Paint;

    .line 288
    .line 289
    :cond_a
    iget-object p4, p0, Lcom/anagh/openliquid/internal/X0;->u:Landroid/graphics/Canvas;

    .line 290
    .line 291
    invoke-virtual {p4, p3}, Landroid/graphics/Canvas;->drawColor(I)V

    .line 292
    .line 293
    .line 294
    iget-object p3, p0, Lcom/anagh/openliquid/internal/X0;->q:Landroid/graphics/Rect;

    .line 295
    .line 296
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 297
    .line 298
    .line 299
    move-result p4

    .line 300
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 301
    .line 302
    .line 303
    move-result p5

    .line 304
    invoke-virtual {p3, p2, p2, p4, p5}, Landroid/graphics/Rect;->set(IIII)V

    .line 305
    .line 306
    .line 307
    iget-object p3, p0, Lcom/anagh/openliquid/internal/X0;->r:Landroid/graphics/Rect;

    .line 308
    .line 309
    iget-object p4, p0, Lcom/anagh/openliquid/internal/X0;->t:Landroid/graphics/Bitmap;

    .line 310
    .line 311
    invoke-virtual {p4}, Landroid/graphics/Bitmap;->getWidth()I

    .line 312
    .line 313
    .line 314
    move-result p4

    .line 315
    iget-object p5, p0, Lcom/anagh/openliquid/internal/X0;->t:Landroid/graphics/Bitmap;

    .line 316
    .line 317
    invoke-virtual {p5}, Landroid/graphics/Bitmap;->getHeight()I

    .line 318
    .line 319
    .line 320
    move-result p5

    .line 321
    invoke-virtual {p3, p2, p2, p4, p5}, Landroid/graphics/Rect;->set(IIII)V

    .line 322
    .line 323
    .line 324
    iget-object p2, p0, Lcom/anagh/openliquid/internal/X0;->u:Landroid/graphics/Canvas;

    .line 325
    .line 326
    iget-object p3, p0, Lcom/anagh/openliquid/internal/X0;->q:Landroid/graphics/Rect;

    .line 327
    .line 328
    iget-object p4, p0, Lcom/anagh/openliquid/internal/X0;->r:Landroid/graphics/Rect;

    .line 329
    .line 330
    iget-object p5, p0, Lcom/anagh/openliquid/internal/X0;->v:Landroid/graphics/Paint;

    .line 331
    .line 332
    invoke-virtual {p2, p1, p3, p4, p5}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 333
    .line 334
    .line 335
    const-string p1, "icon_low_res"

    .line 336
    .line 337
    iget-object p2, p0, Lcom/anagh/openliquid/internal/X0;->t:Landroid/graphics/Bitmap;

    .line 338
    .line 339
    invoke-static {p2}, Lcom/anagh/openliquid/internal/f3;->s(Landroid/graphics/Bitmap;)[B

    .line 340
    .line 341
    .line 342
    move-result-object p2

    .line 343
    invoke-virtual {v0, p1, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 344
    .line 345
    .line 346
    monitor-exit p0

    .line 347
    :cond_b
    :goto_6
    return-object v0

    .line 348
    :goto_7
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 349
    throw p1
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
.end method

.method public final J(Lw3/m;Lcom/anagh/openliquid/internal/T0;Z)Z
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    iget-object v4, v0, Lw3/m;->a:Landroid/content/ComponentName;

    .line 10
    .line 11
    const-string v5, ""

    .line 12
    .line 13
    iget-object v6, v1, Lcom/anagh/openliquid/internal/X0;->b:Lcom/anagh/openliquid/internal/compat/r;

    .line 14
    .line 15
    iget-object v7, v1, Lcom/anagh/openliquid/internal/X0;->c:Lcom/anagh/openliquid/internal/V0;

    .line 16
    .line 17
    const/4 v8, 0x0

    .line 18
    const/4 v9, 0x1

    .line 19
    if-nez v3, :cond_0

    .line 20
    .line 21
    invoke-static {}, Lw3/b;->q()Z

    .line 22
    .line 23
    .line 24
    move-result v10

    .line 25
    if-eqz v10, :cond_0

    .line 26
    .line 27
    const/4 v10, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v10, 0x0

    .line 30
    :goto_0
    const/4 v11, 0x0

    .line 31
    if-eqz v10, :cond_1

    .line 32
    .line 33
    :try_start_0
    const-string v12, "icon"

    .line 34
    .line 35
    const-string v13, "label"

    .line 36
    .line 37
    const-string v14, "data1"

    .line 38
    .line 39
    const-string v15, "iconName"

    .line 40
    .line 41
    const-string v16, "data3"

    .line 42
    .line 43
    const-string v17, "data4"

    .line 44
    .line 45
    filled-new-array/range {v12 .. v17}, [Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v12

    .line 49
    goto :goto_2

    .line 50
    :catchall_0
    move-exception v0

    .line 51
    goto/16 :goto_7

    .line 52
    .line 53
    :catch_0
    nop

    .line 54
    goto/16 :goto_8

    .line 55
    .line 56
    :cond_1
    if-eqz v3, :cond_2

    .line 57
    .line 58
    const-string v12, "icon_low_res"

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    const-string v12, "icon"

    .line 62
    .line 63
    :goto_1
    const-string v13, "label"

    .line 64
    .line 65
    const-string v14, "data1"

    .line 66
    .line 67
    const-string v15, "iconName"

    .line 68
    .line 69
    filled-new-array {v12, v13, v14, v15}, [Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v12

    .line 73
    :goto_2
    const-string v13, "componentName = ? AND profileId = ?"
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 74
    .line 75
    iget-object v0, v0, Lw3/m;->b:Lcom/anagh/openliquid/internal/compat/q;

    .line 76
    .line 77
    :try_start_1
    invoke-virtual {v4}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v14

    .line 81
    invoke-virtual {v6, v0}, Lcom/anagh/openliquid/internal/compat/r;->f(Lcom/anagh/openliquid/internal/compat/q;)J

    .line 82
    .line 83
    .line 84
    move-result-wide v15

    .line 85
    invoke-static/range {v15 .. v16}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v15

    .line 89
    filled-new-array {v14, v15}, [Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v14

    .line 93
    invoke-virtual {v7, v13, v12, v14}, Lr0/n;->i(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 94
    .line 95
    .line 96
    move-result-object v12
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 97
    if-eqz v12, :cond_a

    .line 98
    .line 99
    :try_start_2
    invoke-interface {v12}, Landroid/database/Cursor;->moveToNext()Z

    .line 100
    .line 101
    .line 102
    move-result v13

    .line 103
    if-eqz v13, :cond_a

    .line 104
    .line 105
    const/4 v13, 0x2

    .line 106
    invoke-interface {v12, v13}, Landroid/database/Cursor;->getInt(I)I

    .line 107
    .line 108
    .line 109
    move-result v13

    .line 110
    const/4 v14, 0x3

    .line 111
    invoke-interface {v12, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v14

    .line 115
    invoke-virtual {v1, v13, v14}, Lcom/anagh/openliquid/internal/X0;->F(ILjava/lang/String;)Z

    .line 116
    .line 117
    .line 118
    move-result v13

    .line 119
    if-eqz v13, :cond_3

    .line 120
    .line 121
    iput-object v11, v2, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 122
    .line 123
    invoke-interface {v12}, Landroid/database/Cursor;->close()V

    .line 124
    .line 125
    .line 126
    return v9

    .line 127
    :catchall_1
    move-exception v0

    .line 128
    move-object v11, v12

    .line 129
    goto/16 :goto_7

    .line 130
    .line 131
    :catch_1
    nop

    .line 132
    move-object v11, v12

    .line 133
    goto/16 :goto_8

    .line 134
    .line 135
    :cond_3
    if-eqz v3, :cond_4

    .line 136
    .line 137
    :try_start_3
    iget-object v13, v1, Lcom/anagh/openliquid/internal/X0;->p:Landroid/graphics/BitmapFactory$Options;
    :try_end_3
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 138
    .line 139
    goto :goto_3

    .line 140
    :cond_4
    move-object v13, v11

    .line 141
    :goto_3
    :try_start_4
    invoke-interface {v12, v8}, Landroid/database/Cursor;->getBlob(I)[B

    .line 142
    .line 143
    .line 144
    move-result-object v14

    .line 145
    array-length v15, v14

    .line 146
    invoke-static {v14, v8, v15, v13}, Landroid/graphics/BitmapFactory;->decodeByteArray([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 147
    .line 148
    .line 149
    move-result-object v13
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 150
    goto :goto_4

    .line 151
    :catchall_2
    move-object v13, v11

    .line 152
    :goto_4
    :try_start_5
    iput-object v13, v2, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 153
    .line 154
    iput-boolean v3, v2, Lcom/anagh/openliquid/internal/T0;->f:Z

    .line 155
    .line 156
    invoke-interface {v12, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v13

    .line 160
    iput-object v13, v2, Lcom/anagh/openliquid/internal/T0;->d:Ljava/lang/CharSequence;

    .line 161
    .line 162
    if-nez v13, :cond_5

    .line 163
    .line 164
    iget-object v0, v1, Lcom/anagh/openliquid/internal/X0;->h:Landroid/content/Context;

    .line 165
    .line 166
    invoke-virtual {v4}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    sget-object v13, Lcom/anagh/openliquid/internal/f3;->a:Landroid/graphics/Rect;
    :try_end_5
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 171
    .line 172
    :try_start_6
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    const/16 v13, 0x80

    .line 177
    .line 178
    invoke-virtual {v0, v6, v13}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 179
    .line 180
    .line 181
    move-result-object v6

    .line 182
    invoke-virtual {v0, v6}, Landroid/content/pm/PackageManager;->getApplicationLabel(Landroid/content/pm/ApplicationInfo;)Ljava/lang/CharSequence;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    check-cast v0, Ljava/lang/String;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 187
    .line 188
    goto :goto_5

    .line 189
    :catchall_3
    move-object v0, v5

    .line 190
    :goto_5
    :try_start_7
    iput-object v0, v2, Lcom/anagh/openliquid/internal/T0;->d:Ljava/lang/CharSequence;

    .line 191
    .line 192
    iput-object v5, v2, Lcom/anagh/openliquid/internal/T0;->e:Ljava/lang/CharSequence;

    .line 193
    .line 194
    goto :goto_6

    .line 195
    :cond_5
    invoke-virtual {v6, v13, v0}, Lcom/anagh/openliquid/internal/compat/r;->b(Ljava/lang/CharSequence;Lcom/anagh/openliquid/internal/compat/q;)Ljava/lang/CharSequence;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    iput-object v0, v2, Lcom/anagh/openliquid/internal/T0;->e:Ljava/lang/CharSequence;

    .line 200
    .line 201
    :goto_6
    if-eqz v10, :cond_7

    .line 202
    .line 203
    iget-object v0, v2, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 204
    .line 205
    if-eqz v0, :cond_7

    .line 206
    .line 207
    const/4 v0, 0x4

    .line 208
    invoke-interface {v12, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 209
    .line 210
    .line 211
    move-result v5

    .line 212
    const/high16 v6, 0x1000000

    .line 213
    .line 214
    and-int/2addr v6, v5

    .line 215
    if-eqz v6, :cond_7

    .line 216
    .line 217
    const/high16 v6, 0x2000000

    .line 218
    .line 219
    and-int/2addr v6, v5

    .line 220
    if-eqz v6, :cond_6

    .line 221
    .line 222
    const/4 v6, 0x5

    .line 223
    invoke-interface {v12, v6}, Landroid/database/Cursor;->getType(I)I

    .line 224
    .line 225
    .line 226
    move-result v10

    .line 227
    if-ne v10, v0, :cond_6

    .line 228
    .line 229
    invoke-interface {v12, v6}, Landroid/database/Cursor;->getBlob(I)[B

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    invoke-static {v0}, Lw3/b;->f([B)Landroid/graphics/Bitmap;

    .line 234
    .line 235
    .line 236
    move-result-object v11

    .line 237
    :cond_6
    iput v5, v2, Lcom/anagh/openliquid/internal/T0;->b:I

    .line 238
    .line 239
    iput-object v11, v2, Lcom/anagh/openliquid/internal/T0;->c:Landroid/graphics/Bitmap;

    .line 240
    .line 241
    invoke-static {v4}, Lw3/M;->J(Landroid/content/ComponentName;)Z

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    iget-object v4, v2, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 246
    .line 247
    new-instance v6, Lw3/a;

    .line 248
    .line 249
    invoke-direct {v6, v11, v5, v0}, Lw3/a;-><init>(Landroid/graphics/Bitmap;IZ)V

    .line 250
    .line 251
    .line 252
    invoke-static {v4, v6}, Lw3/b;->r(Landroid/graphics/Bitmap;Lw3/a;)V

    .line 253
    .line 254
    .line 255
    :cond_7
    iget-object v0, v2, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 256
    .line 257
    if-eqz v0, :cond_8

    .line 258
    .line 259
    if-nez v3, :cond_9

    .line 260
    .line 261
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 262
    .line 263
    .line 264
    move-result v0

    .line 265
    iget v2, v7, Lcom/anagh/openliquid/internal/V0;->d:I
    :try_end_7
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_7 .. :try_end_7} :catch_1
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 266
    .line 267
    if-eq v0, v2, :cond_9

    .line 268
    .line 269
    :cond_8
    const/4 v8, 0x1

    .line 270
    :cond_9
    invoke-interface {v12}, Landroid/database/Cursor;->close()V

    .line 271
    .line 272
    .line 273
    return v8

    .line 274
    :cond_a
    if-eqz v12, :cond_c

    .line 275
    .line 276
    invoke-interface {v12}, Landroid/database/Cursor;->close()V

    .line 277
    .line 278
    .line 279
    return v9

    .line 280
    :goto_7
    if-eqz v11, :cond_b

    .line 281
    .line 282
    invoke-interface {v11}, Landroid/database/Cursor;->close()V

    .line 283
    .line 284
    .line 285
    :cond_b
    throw v0

    .line 286
    :goto_8
    if-eqz v11, :cond_c

    .line 287
    .line 288
    invoke-interface {v11}, Landroid/database/Cursor;->close()V

    .line 289
    .line 290
    .line 291
    :cond_c
    return v9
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

.method public final K(Landroid/content/ComponentName;Landroid/graphics/Bitmap;Ljava/lang/String;JLcom/anagh/openliquid/internal/g1;)V
    .locals 10

    .line 1
    :try_start_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/X0;->h:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1, p1}, Landroid/content/pm/PackageManager;->getActivityIcon(Landroid/content/ComponentName;)Landroid/graphics/drawable/Drawable;
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :catch_0
    nop

    .line 12
    invoke-virtual/range {p0 .. p1}, Lcom/anagh/openliquid/internal/X0;->l(Landroid/content/ComponentName;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    move-object v2, v1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v2, p3

    .line 21
    :goto_0
    if-eqz v2, :cond_2

    .line 22
    .line 23
    move-object/from16 v1, p6

    .line 24
    .line 25
    iget v1, v1, Lcom/anagh/openliquid/internal/g1;->h:I

    .line 26
    .line 27
    const/4 v3, 0x1

    .line 28
    invoke-static {p2, v1, v1, v3}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const/4 v6, 0x0

    .line 33
    const/4 v7, 0x0

    .line 34
    const/4 v3, 0x0

    .line 35
    const/4 v4, 0x0

    .line 36
    const/4 v5, 0x0

    .line 37
    const/4 v8, 0x0

    .line 38
    const/4 v9, 0x0

    .line 39
    move-object v0, p0

    .line 40
    invoke-virtual/range {v0 .. v9}, Lcom/anagh/openliquid/internal/X0;->I(Landroid/graphics/Bitmap;Ljava/lang/String;IIILjava/lang/String;IILandroid/graphics/Bitmap;)Landroid/content/ContentValues;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {p1}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    const-string v3, "componentName"

    .line 49
    .line 50
    invoke-virtual {v1, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-static {p4, p5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    const-string v4, "profileId"

    .line 58
    .line 59
    invoke-virtual {v1, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 60
    .line 61
    .line 62
    const/4 v3, 0x0

    .line 63
    :try_start_1
    iget-object v4, p0, Lcom/anagh/openliquid/internal/X0;->k:Landroid/content/SharedPreferences;

    .line 64
    .line 65
    invoke-virtual {p1}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    invoke-interface {v4, v5, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 70
    .line 71
    .line 72
    move-result v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 73
    goto :goto_1

    .line 74
    :catchall_0
    nop

    .line 75
    :goto_1
    if-lez v3, :cond_1

    .line 76
    .line 77
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    const-string v4, "data2"

    .line 82
    .line 83
    invoke-virtual {v1, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 84
    .line 85
    .line 86
    :cond_1
    invoke-static {}, Lcom/anagh/openliquid/internal/X0;->g()Landroid/content/ContentValues;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    invoke-static {p4, p5}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    filled-new-array {v2, v4}, [Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    iget-object v4, p0, Lcom/anagh/openliquid/internal/X0;->c:Lcom/anagh/openliquid/internal/V0;

    .line 99
    .line 100
    invoke-virtual {v4, v1, v3, v2}, Lr0/n;->k(Landroid/content/ContentValues;Landroid/content/ContentValues;[Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    :cond_2
    return-void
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

.method public final L(Landroid/content/ContentValues;Landroid/content/ComponentName;Landroid/content/pm/PackageInfo;J)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "componentName"

    .line 6
    .line 7
    invoke-virtual {p1, v1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p4, p5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 11
    .line 12
    .line 13
    move-result-object p4

    .line 14
    const-string p5, "profileId"

    .line 15
    .line 16
    invoke-virtual {p1, p5, p4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 17
    .line 18
    .line 19
    iget-wide p4, p3, Landroid/content/pm/PackageInfo;->lastUpdateTime:J

    .line 20
    .line 21
    invoke-static {p4, p5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 22
    .line 23
    .line 24
    move-result-object p4

    .line 25
    const-string p5, "lastUpdated"

    .line 26
    .line 27
    invoke-virtual {p1, p5, p4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 28
    .line 29
    .line 30
    iget p3, p3, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 31
    .line 32
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    const-string p4, "version"

    .line 37
    .line 38
    invoke-virtual {p1, p4, p3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 39
    .line 40
    .line 41
    const/4 p3, 0x0

    .line 42
    :try_start_0
    iget-object p4, p0, Lcom/anagh/openliquid/internal/X0;->k:Landroid/content/SharedPreferences;

    .line 43
    .line 44
    invoke-virtual {p2}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-interface {p4, p2, p3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 49
    .line 50
    .line 51
    move-result p3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    goto :goto_0

    .line 53
    :catchall_0
    nop

    .line 54
    :goto_0
    if-lez p3, :cond_0

    .line 55
    .line 56
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    const-string p3, "data2"

    .line 61
    .line 62
    invoke-virtual {p1, p3, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 63
    .line 64
    .line 65
    :cond_0
    return-void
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
.end method

.method public final declared-synchronized N(J)Ljava/util/HashMap;
    .locals 9

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v1, Ljava/util/HashMap;

    .line 3
    .line 4
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 5
    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    :try_start_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->c:Lcom/anagh/openliquid/internal/V0;

    .line 9
    .line 10
    const-string v3, "_id"

    .line 11
    .line 12
    const-string v4, "componentName"

    .line 13
    .line 14
    const-string v5, "label"

    .line 15
    .line 16
    const-string v6, "data2"

    .line 17
    .line 18
    const-string v7, "history"

    .line 19
    .line 20
    filled-new-array {v3, v4, v5, v6, v7}, [Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    const-string v4, "profileId = ? AND componentName IS NOT NULL AND componentName NOT LIKE ?"

    .line 25
    .line 26
    invoke-static {p1, p2}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const-string p2, "%."

    .line 31
    .line 32
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {v0, v4, v3, p1}, Lr0/n;->i(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    :cond_0
    :goto_0
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_1

    .line 47
    .line 48
    const/4 p1, 0x1

    .line 49
    invoke-interface {v2, p1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-eqz p1, :cond_0

    .line 54
    .line 55
    const-string p2, "."

    .line 56
    .line 57
    invoke-virtual {p1, p2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    if-nez p2, :cond_0

    .line 62
    .line 63
    new-instance v3, Lcom/anagh/openliquid/internal/U0;

    .line 64
    .line 65
    const/4 p2, 0x0

    .line 66
    invoke-interface {v2, p2}, Landroid/database/Cursor;->getInt(I)I

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    const/4 p2, 0x2

    .line 71
    invoke-interface {v2, p2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v8

    .line 75
    const/4 p2, 0x3

    .line 76
    invoke-interface {v2, p2}, Landroid/database/Cursor;->getInt(I)I

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    const/4 p2, 0x4

    .line 81
    invoke-interface {v2, p2}, Landroid/database/Cursor;->getLong(I)J

    .line 82
    .line 83
    .line 84
    move-result-wide v6

    .line 85
    invoke-direct/range {v3 .. v8}, Lcom/anagh/openliquid/internal/U0;-><init>(IIJLjava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1, p1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :catchall_0
    move-exception v0

    .line 93
    move-object p1, v0

    .line 94
    goto :goto_2

    .line 95
    :cond_1
    if-eqz v2, :cond_2

    .line 96
    .line 97
    :goto_1
    :try_start_2
    invoke-interface {v2}, Landroid/database/Cursor;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 98
    .line 99
    .line 100
    goto :goto_3

    .line 101
    :catchall_1
    move-exception v0

    .line 102
    move-object p1, v0

    .line 103
    goto :goto_4

    .line 104
    :goto_2
    :try_start_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 105
    .line 106
    .line 107
    if-eqz v2, :cond_2

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_2
    :goto_3
    monitor-exit p0

    .line 111
    return-object v1

    .line 112
    :catchall_2
    move-exception v0

    .line 113
    move-object p1, v0

    .line 114
    if-eqz v2, :cond_3

    .line 115
    .line 116
    :try_start_4
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 117
    .line 118
    .line 119
    :cond_3
    throw p1

    .line 120
    :goto_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 121
    throw p1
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
.end method

.method public final declared-synchronized O(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->l:Ljava/util/HashMap;

    .line 3
    .line 4
    new-instance v1, Lw3/m;

    .line 5
    .line 6
    invoke-direct {v1, p1, p2}, Lw3/m;-><init>(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    iget-object p2, p0, Lcom/anagh/openliquid/internal/X0;->e:Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    monitor-exit p0

    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    throw p1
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

.method public final P(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;)V
    .locals 5

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/anagh/openliquid/internal/X0;->l:Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Lw3/m;

    .line 27
    .line 28
    iget-object v4, v3, Lw3/m;->a:Landroid/content/ComponentName;

    .line 29
    .line 30
    invoke-virtual {v4}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-virtual {v4, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_0

    .line 39
    .line 40
    iget-object v4, v3, Lw3/m;->b:Lcom/anagh/openliquid/internal/compat/q;

    .line 41
    .line 42
    invoke-virtual {v4, p2}, Lcom/anagh/openliquid/internal/compat/q;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_0

    .line 47
    .line 48
    invoke-virtual {v0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    :cond_2
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    if-eqz p2, :cond_3

    .line 61
    .line 62
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    check-cast p2, Lw3/m;

    .line 67
    .line 68
    if-eqz p2, :cond_2

    .line 69
    .line 70
    invoke-virtual {v1, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    iget-object p2, p2, Lw3/m;->a:Landroid/content/ComponentName;

    .line 74
    .line 75
    if-eqz p2, :cond_2

    .line 76
    .line 77
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->e:Ljava/util/HashMap;

    .line 78
    .line 79
    invoke-virtual {p2}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_3
    return-void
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

.method public final Q(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;)V
    .locals 5

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/anagh/openliquid/internal/X0;->l:Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Lw3/m;

    .line 27
    .line 28
    iget-object v4, v3, Lw3/m;->a:Landroid/content/ComponentName;

    .line 29
    .line 30
    invoke-virtual {v4}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-virtual {v4, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_0

    .line 39
    .line 40
    iget-object v4, v3, Lw3/m;->b:Lcom/anagh/openliquid/internal/compat/q;

    .line 41
    .line 42
    invoke-virtual {v4, p2}, Lcom/anagh/openliquid/internal/compat/q;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_0

    .line 47
    .line 48
    invoke-virtual {v0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    :cond_2
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    if-eqz p2, :cond_3

    .line 61
    .line 62
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    check-cast p2, Lw3/m;

    .line 67
    .line 68
    if-eqz p2, :cond_2

    .line 69
    .line 70
    invoke-virtual {v1, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    iget-object p2, p2, Lw3/m;->a:Landroid/content/ComponentName;

    .line 74
    .line 75
    if-eqz p2, :cond_2

    .line 76
    .line 77
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->e:Ljava/util/HashMap;

    .line 78
    .line 79
    invoke-virtual {p2}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_3
    return-void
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

.method public final declared-synchronized R(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0, p1, p2}, Lcom/anagh/openliquid/internal/X0;->P(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->b:Lcom/anagh/openliquid/internal/compat/r;

    .line 6
    .line 7
    invoke-virtual {v0, p2}, Lcom/anagh/openliquid/internal/compat/r;->f(Lcom/anagh/openliquid/internal/compat/q;)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    iget-object p2, p0, Lcom/anagh/openliquid/internal/X0;->c:Lcom/anagh/openliquid/internal/V0;

    .line 12
    .line 13
    const-string v2, "componentName LIKE ? AND profileId = ?"

    .line 14
    .line 15
    new-instance v3, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string p1, "/%"

    .line 24
    .line 25
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {v0, v1}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    filled-new-array {p1, v0}, [Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p2, v2, p1}, Lr0/n;->b(Ljava/lang/String;[Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    .line 43
    monitor-exit p0

    .line 44
    return-void

    .line 45
    :catchall_0
    move-exception p1

    .line 46
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    throw p1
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

.method public final declared-synchronized S(I)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->t:Landroid/graphics/Bitmap;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Lcom/anagh/openliquid/internal/X0;->t:Landroid/graphics/Bitmap;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/anagh/openliquid/internal/X0;->u:Landroid/graphics/Canvas;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/anagh/openliquid/internal/X0;->v:Landroid/graphics/Paint;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    :goto_0
    const/16 v0, 0xf

    .line 17
    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    const/16 v0, 0x3c

    .line 21
    .line 22
    if-lt p1, v0, :cond_2

    .line 23
    .line 24
    :cond_1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/X0;->l:Ljava/util/HashMap;

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/util/HashMap;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    .line 29
    :cond_2
    monitor-exit p0

    .line 30
    return-void

    .line 31
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    throw p1
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final T(Lcom/anagh/openliquid/internal/compat/f;ZLcom/google/android/gms/internal/ads/Im;)Landroid/content/ContentValues;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lw3/m;

    .line 4
    .line 5
    invoke-virtual/range {p1 .. p1}, Lcom/anagh/openliquid/internal/compat/f;->b()Landroid/content/ComponentName;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual/range {p1 .. p1}, Lcom/anagh/openliquid/internal/compat/f;->f()Lcom/anagh/openliquid/internal/compat/q;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-direct {v1, v2, v3}, Lw3/m;-><init>(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 14
    .line 15
    .line 16
    iget-object v3, v0, Lcom/anagh/openliquid/internal/X0;->l:Ljava/util/HashMap;

    .line 17
    .line 18
    iget-object v4, v0, Lcom/anagh/openliquid/internal/X0;->c:Lcom/anagh/openliquid/internal/V0;

    .line 19
    .line 20
    const/4 v5, 0x0

    .line 21
    if-nez p2, :cond_0

    .line 22
    .line 23
    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v6

    .line 27
    check-cast v6, Lcom/anagh/openliquid/internal/T0;

    .line 28
    .line 29
    if-eqz v6, :cond_0

    .line 30
    .line 31
    iget-boolean v7, v6, Lcom/anagh/openliquid/internal/T0;->f:Z

    .line 32
    .line 33
    if-nez v7, :cond_0

    .line 34
    .line 35
    iget-object v7, v6, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 36
    .line 37
    if-eqz v7, :cond_0

    .line 38
    .line 39
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getWidth()I

    .line 40
    .line 41
    .line 42
    move-result v7

    .line 43
    iget v8, v4, Lcom/anagh/openliquid/internal/V0;->d:I

    .line 44
    .line 45
    if-ne v7, v8, :cond_0

    .line 46
    .line 47
    iget-object v7, v6, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 48
    .line 49
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getHeight()I

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    iget v8, v4, Lcom/anagh/openliquid/internal/V0;->d:I

    .line 54
    .line 55
    if-ne v7, v8, :cond_0

    .line 56
    .line 57
    invoke-static {}, Lw3/b;->q()Z

    .line 58
    .line 59
    .line 60
    move-result v7

    .line 61
    if-eqz v7, :cond_1

    .line 62
    .line 63
    iget v7, v6, Lcom/anagh/openliquid/internal/T0;->b:I

    .line 64
    .line 65
    const/high16 v8, 0x1000000

    .line 66
    .line 67
    and-int/2addr v7, v8

    .line 68
    if-nez v7, :cond_1

    .line 69
    .line 70
    :cond_0
    move-object v6, v5

    .line 71
    :cond_1
    if-eqz p3, :cond_2

    .line 72
    .line 73
    move-object/from16 v7, p3

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/X0;->k(Lw3/m;)Lcom/google/android/gms/internal/ads/Im;

    .line 77
    .line 78
    .line 79
    move-result-object v7

    .line 80
    :goto_0
    iget v8, v7, Lcom/google/android/gms/internal/ads/Im;->b:I

    .line 81
    .line 82
    iget v9, v7, Lcom/google/android/gms/internal/ads/Im;->c:I

    .line 83
    .line 84
    const/4 v10, 0x0

    .line 85
    const/4 v11, 0x1

    .line 86
    if-nez v6, :cond_a

    .line 87
    .line 88
    new-instance v6, Lcom/anagh/openliquid/internal/T0;

    .line 89
    .line 90
    invoke-direct {v6}, Lcom/anagh/openliquid/internal/T0;-><init>()V

    .line 91
    .line 92
    .line 93
    const/4 v12, -0x1

    .line 94
    if-nez p3, :cond_3

    .line 95
    .line 96
    if-lez v9, :cond_3

    .line 97
    .line 98
    if-eq v8, v12, :cond_3

    .line 99
    .line 100
    if-eq v8, v11, :cond_3

    .line 101
    .line 102
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/X0;->j(Lw3/m;)Landroid/graphics/Bitmap;

    .line 103
    .line 104
    .line 105
    move-result-object v13

    .line 106
    goto :goto_1

    .line 107
    :cond_3
    move-object v13, v5

    .line 108
    :goto_1
    if-eqz v13, :cond_4

    .line 109
    .line 110
    invoke-virtual {v13}, Landroid/graphics/Bitmap;->getWidth()I

    .line 111
    .line 112
    .line 113
    move-result v14

    .line 114
    iget v15, v4, Lcom/anagh/openliquid/internal/V0;->d:I

    .line 115
    .line 116
    if-ne v14, v15, :cond_4

    .line 117
    .line 118
    iput-object v13, v6, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_4
    iget-object v9, v0, Lcom/anagh/openliquid/internal/X0;->h:Landroid/content/Context;

    .line 122
    .line 123
    if-ne v8, v12, :cond_5

    .line 124
    .line 125
    invoke-virtual/range {p0 .. p1}, Lcom/anagh/openliquid/internal/X0;->H(Lcom/anagh/openliquid/internal/compat/f;)Landroid/graphics/drawable/Drawable;

    .line 126
    .line 127
    .line 128
    move-result-object v5

    .line 129
    invoke-virtual/range {p1 .. p1}, Lcom/anagh/openliquid/internal/compat/f;->f()Lcom/anagh/openliquid/internal/compat/q;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-static {v5, v1, v9}, Lcom/anagh/openliquid/internal/f3;->j(Landroid/graphics/drawable/Drawable;Lcom/anagh/openliquid/internal/compat/q;Landroid/content/Context;)Landroid/graphics/Bitmap;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    iput-object v1, v6, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 138
    .line 139
    :goto_2
    const/4 v9, 0x1

    .line 140
    goto :goto_3

    .line 141
    :cond_5
    if-ne v8, v11, :cond_6

    .line 142
    .line 143
    iget v8, v7, Lcom/google/android/gms/internal/ads/Im;->a:I

    .line 144
    .line 145
    invoke-virtual/range {p1 .. p1}, Lcom/anagh/openliquid/internal/compat/f;->e()Ljava/lang/CharSequence;

    .line 146
    .line 147
    .line 148
    move-result-object v12

    .line 149
    invoke-static {v12}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v12

    .line 153
    invoke-virtual/range {p1 .. p1}, Lcom/anagh/openliquid/internal/compat/f;->a()Landroid/content/pm/ApplicationInfo;

    .line 154
    .line 155
    .line 156
    move-result-object v14

    .line 157
    invoke-virtual {v0, v1, v8, v12, v14}, Lcom/anagh/openliquid/internal/X0;->v(Lw3/m;ILjava/lang/String;Landroid/content/pm/ApplicationInfo;)I

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    iput v1, v7, Lcom/google/android/gms/internal/ads/Im;->a:I

    .line 162
    .line 163
    :cond_6
    invoke-virtual {v0, v7}, Lcom/anagh/openliquid/internal/X0;->n(Lcom/google/android/gms/internal/ads/Im;)Landroid/graphics/drawable/Drawable;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    if-eqz v1, :cond_7

    .line 168
    .line 169
    invoke-virtual/range {p1 .. p1}, Lcom/anagh/openliquid/internal/compat/f;->f()Lcom/anagh/openliquid/internal/compat/q;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    invoke-static {v1, v4, v9}, Lcom/anagh/openliquid/internal/f3;->j(Landroid/graphics/drawable/Drawable;Lcom/anagh/openliquid/internal/compat/q;Landroid/content/Context;)Landroid/graphics/Bitmap;

    .line 174
    .line 175
    .line 176
    move-result-object v4

    .line 177
    iput-object v4, v6, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 178
    .line 179
    move-object v5, v1

    .line 180
    goto :goto_2

    .line 181
    :cond_7
    if-eqz v13, :cond_8

    .line 182
    .line 183
    iget v1, v4, Lcom/anagh/openliquid/internal/V0;->d:I

    .line 184
    .line 185
    invoke-static {v13, v1, v1, v11}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    iput-object v1, v6, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 190
    .line 191
    goto :goto_2

    .line 192
    :cond_8
    invoke-virtual/range {p0 .. p1}, Lcom/anagh/openliquid/internal/X0;->H(Lcom/anagh/openliquid/internal/compat/f;)Landroid/graphics/drawable/Drawable;

    .line 193
    .line 194
    .line 195
    move-result-object v5

    .line 196
    invoke-virtual/range {p1 .. p1}, Lcom/anagh/openliquid/internal/compat/f;->f()Lcom/anagh/openliquid/internal/compat/q;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    invoke-static {v5, v1, v9}, Lcom/anagh/openliquid/internal/f3;->j(Landroid/graphics/drawable/Drawable;Lcom/anagh/openliquid/internal/compat/q;Landroid/content/Context;)Landroid/graphics/Bitmap;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    iput-object v1, v6, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 205
    .line 206
    const/4 v9, 0x0

    .line 207
    :goto_3
    if-eqz v5, :cond_9

    .line 208
    .line 209
    invoke-virtual {v0, v6, v5, v2}, Lcom/anagh/openliquid/internal/X0;->i(Lcom/anagh/openliquid/internal/T0;Landroid/graphics/drawable/Drawable;Landroid/content/ComponentName;)V

    .line 210
    .line 211
    .line 212
    :cond_9
    move v4, v9

    .line 213
    goto :goto_4

    .line 214
    :cond_a
    if-nez v9, :cond_9

    .line 215
    .line 216
    if-ne v8, v11, :cond_9

    .line 217
    .line 218
    iget v4, v7, Lcom/google/android/gms/internal/ads/Im;->a:I

    .line 219
    .line 220
    if-nez v4, :cond_9

    .line 221
    .line 222
    invoke-virtual/range {p1 .. p1}, Lcom/anagh/openliquid/internal/compat/f;->e()Ljava/lang/CharSequence;

    .line 223
    .line 224
    .line 225
    move-result-object v4

    .line 226
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v4

    .line 230
    invoke-virtual/range {p1 .. p1}, Lcom/anagh/openliquid/internal/compat/f;->a()Landroid/content/pm/ApplicationInfo;

    .line 231
    .line 232
    .line 233
    move-result-object v5

    .line 234
    invoke-virtual {v0, v1, v10, v4, v5}, Lcom/anagh/openliquid/internal/X0;->v(Lw3/m;ILjava/lang/String;Landroid/content/pm/ApplicationInfo;)I

    .line 235
    .line 236
    .line 237
    move-result v1

    .line 238
    if-lez v1, :cond_9

    .line 239
    .line 240
    iput v1, v7, Lcom/google/android/gms/internal/ads/Im;->a:I

    .line 241
    .line 242
    const/4 v4, 0x1

    .line 243
    :goto_4
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/X0;->l(Landroid/content/ComponentName;)Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    if-eqz v1, :cond_b

    .line 248
    .line 249
    goto :goto_5

    .line 250
    :cond_b
    invoke-virtual/range {p1 .. p1}, Lcom/anagh/openliquid/internal/compat/f;->e()Ljava/lang/CharSequence;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    :goto_5
    iput-object v1, v6, Lcom/anagh/openliquid/internal/T0;->d:Ljava/lang/CharSequence;

    .line 255
    .line 256
    iget-object v2, v0, Lcom/anagh/openliquid/internal/X0;->b:Lcom/anagh/openliquid/internal/compat/r;

    .line 257
    .line 258
    invoke-virtual/range {p1 .. p1}, Lcom/anagh/openliquid/internal/compat/f;->f()Lcom/anagh/openliquid/internal/compat/q;

    .line 259
    .line 260
    .line 261
    move-result-object v5

    .line 262
    invoke-virtual {v2, v1, v5}, Lcom/anagh/openliquid/internal/compat/r;->b(Ljava/lang/CharSequence;Lcom/anagh/openliquid/internal/compat/q;)Ljava/lang/CharSequence;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    iput-object v1, v6, Lcom/anagh/openliquid/internal/T0;->e:Ljava/lang/CharSequence;

    .line 267
    .line 268
    new-instance v1, Lw3/m;

    .line 269
    .line 270
    invoke-virtual/range {p1 .. p1}, Lcom/anagh/openliquid/internal/compat/f;->b()Landroid/content/ComponentName;

    .line 271
    .line 272
    .line 273
    move-result-object v2

    .line 274
    invoke-virtual/range {p1 .. p1}, Lcom/anagh/openliquid/internal/compat/f;->f()Lcom/anagh/openliquid/internal/compat/q;

    .line 275
    .line 276
    .line 277
    move-result-object v5

    .line 278
    invoke-direct {v1, v2, v5}, Lw3/m;-><init>(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v3, v1, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    iget-object v1, v6, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 285
    .line 286
    iget-object v2, v6, Lcom/anagh/openliquid/internal/T0;->d:Ljava/lang/CharSequence;

    .line 287
    .line 288
    invoke-interface {v2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v2

    .line 292
    iget v5, v7, Lcom/google/android/gms/internal/ads/Im;->a:I

    .line 293
    .line 294
    iget v8, v6, Lcom/anagh/openliquid/internal/T0;->b:I

    .line 295
    .line 296
    iget-object v9, v6, Lcom/anagh/openliquid/internal/T0;->c:Landroid/graphics/Bitmap;

    .line 297
    .line 298
    iget-object v3, v7, Lcom/google/android/gms/internal/ads/Im;->d:Ljava/lang/Object;

    .line 299
    .line 300
    move-object v6, v3

    .line 301
    check-cast v6, Ljava/lang/String;

    .line 302
    .line 303
    iget v7, v7, Lcom/google/android/gms/internal/ads/Im;->b:I

    .line 304
    .line 305
    iget v3, v0, Lcom/anagh/openliquid/internal/X0;->n:I

    .line 306
    .line 307
    invoke-virtual/range {v0 .. v9}, Lcom/anagh/openliquid/internal/X0;->I(Landroid/graphics/Bitmap;Ljava/lang/String;IIILjava/lang/String;IILandroid/graphics/Bitmap;)Landroid/content/ContentValues;

    .line 308
    .line 309
    .line 310
    move-result-object v1

    .line 311
    return-object v1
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

.method public final U(Ljava/util/HashSet;)V
    .locals 49

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v7, v1, Lcom/anagh/openliquid/internal/X0;->d:Landroid/os/Handler;

    .line 4
    .line 5
    sget-object v8, Lcom/anagh/openliquid/internal/X0;->w:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-virtual {v7, v8}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/X0;->X()V

    .line 11
    .line 12
    .line 13
    iget-object v9, v1, Lcom/anagh/openliquid/internal/X0;->b:Lcom/anagh/openliquid/internal/compat/r;

    .line 14
    .line 15
    invoke-virtual {v9}, Lcom/anagh/openliquid/internal/compat/r;->i()Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v10

    .line 23
    :goto_0
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_34

    .line 28
    .line 29
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lcom/anagh/openliquid/internal/compat/q;

    .line 34
    .line 35
    iget-object v2, v1, Lcom/anagh/openliquid/internal/X0;->j:Lcom/anagh/openliquid/internal/compat/j;

    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    invoke-virtual {v2, v3, v0}, Lcom/anagh/openliquid/internal/compat/j;->b(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    if-eqz v2, :cond_34

    .line 43
    .line 44
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_0

    .line 49
    .line 50
    goto/16 :goto_2f

    .line 51
    .line 52
    :cond_0
    invoke-static {}, Lcom/anagh/openliquid/internal/compat/q;->b()Lcom/anagh/openliquid/internal/compat/q;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-virtual {v4, v0}, Lcom/anagh/openliquid/internal/compat/q;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_1

    .line 61
    .line 62
    move-object/from16 v4, p1

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    sget-object v4, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 66
    .line 67
    :goto_1
    const-string v5, "_id"

    .line 68
    .line 69
    const-string v6, "system_state"

    .line 70
    .line 71
    const-string v11, "version"

    .line 72
    .line 73
    const-string v12, "lastUpdated"

    .line 74
    .line 75
    iget-object v13, v1, Lcom/anagh/openliquid/internal/X0;->c:Lcom/anagh/openliquid/internal/V0;

    .line 76
    .line 77
    invoke-virtual {v9, v0}, Lcom/anagh/openliquid/internal/compat/r;->f(Lcom/anagh/openliquid/internal/compat/q;)J

    .line 78
    .line 79
    .line 80
    move-result-wide v14

    .line 81
    iget-object v3, v1, Lcom/anagh/openliquid/internal/X0;->h:Landroid/content/Context;

    .line 82
    .line 83
    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    move-object/from16 v16, v2

    .line 88
    .line 89
    new-instance v2, Ljava/util/HashMap;

    .line 90
    .line 91
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 92
    .line 93
    .line 94
    move-object/from16 v17, v9

    .line 95
    .line 96
    const/16 v9, 0x2000

    .line 97
    .line 98
    invoke-virtual {v3, v9}, Landroid/content/pm/PackageManager;->getInstalledPackages(I)Ljava/util/List;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 107
    .line 108
    .line 109
    move-result v9

    .line 110
    if-eqz v9, :cond_2

    .line 111
    .line 112
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v9

    .line 116
    check-cast v9, Landroid/content/pm/PackageInfo;

    .line 117
    .line 118
    move-object/from16 v18, v3

    .line 119
    .line 120
    iget-object v3, v9, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 121
    .line 122
    invoke-virtual {v2, v3, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-object/from16 v3, v18

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_2
    new-instance v3, Ljava/util/HashMap;

    .line 129
    .line 130
    invoke-interface/range {v16 .. v16}, Ljava/util/List;->size()I

    .line 131
    .line 132
    .line 133
    move-result v9

    .line 134
    invoke-direct {v3, v9}, Ljava/util/HashMap;-><init>(I)V

    .line 135
    .line 136
    .line 137
    invoke-interface/range {v16 .. v16}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 138
    .line 139
    .line 140
    move-result-object v9

    .line 141
    :goto_3
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 142
    .line 143
    .line 144
    move-result v16

    .line 145
    if-eqz v16, :cond_4

    .line 146
    .line 147
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v16

    .line 151
    move-object/from16 v18, v9

    .line 152
    .line 153
    move-object/from16 v9, v16

    .line 154
    .line 155
    check-cast v9, Lcom/anagh/openliquid/internal/compat/f;

    .line 156
    .line 157
    if-eqz v9, :cond_3

    .line 158
    .line 159
    invoke-virtual {v9}, Lcom/anagh/openliquid/internal/compat/f;->b()Landroid/content/ComponentName;

    .line 160
    .line 161
    .line 162
    move-result-object v16

    .line 163
    if-eqz v16, :cond_3

    .line 164
    .line 165
    move-object/from16 v16, v10

    .line 166
    .line 167
    invoke-virtual {v9}, Lcom/anagh/openliquid/internal/compat/f;->b()Landroid/content/ComponentName;

    .line 168
    .line 169
    .line 170
    move-result-object v10

    .line 171
    invoke-virtual {v3, v10, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    goto :goto_4

    .line 175
    :cond_3
    move-object/from16 v16, v10

    .line 176
    .line 177
    :goto_4
    move-object/from16 v10, v16

    .line 178
    .line 179
    move-object/from16 v9, v18

    .line 180
    .line 181
    goto :goto_3

    .line 182
    :cond_4
    move-object/from16 v16, v10

    .line 183
    .line 184
    new-instance v9, Ljava/util/HashSet;

    .line 185
    .line 186
    invoke-direct {v9}, Ljava/util/HashSet;-><init>()V

    .line 187
    .line 188
    .line 189
    new-instance v10, Ljava/util/Stack;

    .line 190
    .line 191
    invoke-direct {v10}, Ljava/util/Stack;-><init>()V

    .line 192
    .line 193
    .line 194
    invoke-static {}, Lw3/b;->q()Z

    .line 195
    .line 196
    .line 197
    move-result v18

    .line 198
    if-eqz v18, :cond_5

    .line 199
    .line 200
    new-instance v18, Ljava/util/Stack;

    .line 201
    .line 202
    invoke-direct/range {v18 .. v18}, Ljava/util/Stack;-><init>()V

    .line 203
    .line 204
    .line 205
    move-wide/from16 v47, v14

    .line 206
    .line 207
    move-object/from16 v14, v18

    .line 208
    .line 209
    move-wide/from16 v18, v47

    .line 210
    .line 211
    goto :goto_5

    .line 212
    :cond_5
    move-wide/from16 v18, v14

    .line 213
    .line 214
    const/4 v14, 0x0

    .line 215
    :goto_5
    :try_start_0
    invoke-static {}, Lw3/b;->q()Z

    .line 216
    .line 217
    .line 218
    move-result v15

    .line 219
    if-eqz v15, :cond_6

    .line 220
    .line 221
    const-string v20, "_id"

    .line 222
    .line 223
    const-string v21, "componentName"

    .line 224
    .line 225
    const-string v22, "lastUpdated"

    .line 226
    .line 227
    const-string v23, "version"

    .line 228
    .line 229
    const-string v24, "system_state"

    .line 230
    .line 231
    const-string v25, "customIcon"

    .line 232
    .line 233
    const-string v26, "iconName"

    .line 234
    .line 235
    const-string v27, "data1"

    .line 236
    .line 237
    const-string v28, "data3"

    .line 238
    .line 239
    filled-new-array/range {v20 .. v28}, [Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v15

    .line 243
    :goto_6
    move-object/from16 v20, v7

    .line 244
    .line 245
    goto :goto_9

    .line 246
    :catchall_0
    move-exception v0

    .line 247
    move-object/from16 v33, v2

    .line 248
    .line 249
    move-object/from16 v46, v3

    .line 250
    .line 251
    move-object/from16 v20, v7

    .line 252
    .line 253
    :goto_7
    move-object/from16 v22, v8

    .line 254
    .line 255
    :goto_8
    move-object v6, v13

    .line 256
    const/4 v7, 0x0

    .line 257
    goto/16 :goto_2a

    .line 258
    .line 259
    :cond_6
    const-string v20, "_id"

    .line 260
    .line 261
    const-string v21, "componentName"

    .line 262
    .line 263
    const-string v22, "lastUpdated"

    .line 264
    .line 265
    const-string v23, "version"

    .line 266
    .line 267
    const-string v24, "system_state"

    .line 268
    .line 269
    const-string v25, "customIcon"

    .line 270
    .line 271
    const-string v26, "iconName"

    .line 272
    .line 273
    const-string v27, "data1"

    .line 274
    .line 275
    filled-new-array/range {v20 .. v27}, [Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v15
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 279
    goto :goto_6

    .line 280
    :goto_9
    :try_start_1
    const-string v7, "profileId = ? "

    .line 281
    .line 282
    invoke-static/range {v18 .. v19}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v21
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_f

    .line 286
    move-object/from16 v22, v8

    .line 287
    .line 288
    :try_start_2
    filled-new-array/range {v21 .. v21}, [Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v8

    .line 292
    invoke-virtual {v13, v7, v15, v8}, Lr0/n;->i(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 293
    .line 294
    .line 295
    move-result-object v7
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_e

    .line 296
    if-eqz v7, :cond_2d

    .line 297
    .line 298
    :try_start_3
    const-string v8, "componentName"

    .line 299
    .line 300
    invoke-interface {v7, v8}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 301
    .line 302
    .line 303
    move-result v8

    .line 304
    invoke-interface {v7, v12}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 305
    .line 306
    .line 307
    move-result v15
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_d

    .line 308
    move-object/from16 v21, v14

    .line 309
    .line 310
    :try_start_4
    invoke-interface {v7, v11}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 311
    .line 312
    .line 313
    move-result v14

    .line 314
    invoke-interface {v7, v5}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 315
    .line 316
    .line 317
    move-result v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_c

    .line 318
    move-object/from16 v23, v10

    .line 319
    .line 320
    :try_start_5
    invoke-interface {v7, v6}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 321
    .line 322
    .line 323
    move-result v10
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_b

    .line 324
    move-object/from16 v24, v3

    .line 325
    .line 326
    :try_start_6
    const-string v3, "customIcon"

    .line 327
    .line 328
    invoke-interface {v7, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 329
    .line 330
    .line 331
    move-result v3

    .line 332
    move-object/from16 v25, v6

    .line 333
    .line 334
    const-string v6, "iconName"

    .line 335
    .line 336
    invoke-interface {v7, v6}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 337
    .line 338
    .line 339
    move-result v6

    .line 340
    move-object/from16 v26, v11

    .line 341
    .line 342
    const-string v11, "data1"

    .line 343
    .line 344
    invoke-interface {v7, v11}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 345
    .line 346
    .line 347
    move-result v11

    .line 348
    invoke-static {}, Lw3/b;->q()Z

    .line 349
    .line 350
    .line 351
    move-result v27

    .line 352
    move-object/from16 v28, v12

    .line 353
    .line 354
    if-eqz v27, :cond_7

    .line 355
    .line 356
    const-string v12, "data3"

    .line 357
    .line 358
    invoke-interface {v7, v12}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 359
    .line 360
    .line 361
    move-result v12

    .line 362
    goto :goto_b

    .line 363
    :catchall_1
    move-exception v0

    .line 364
    move-object/from16 v33, v2

    .line 365
    .line 366
    :goto_a
    move-object v6, v13

    .line 367
    move-object/from16 v14, v21

    .line 368
    .line 369
    move-object/from16 v10, v23

    .line 370
    .line 371
    move-object/from16 v46, v24

    .line 372
    .line 373
    goto/16 :goto_2a

    .line 374
    .line 375
    :cond_7
    const/4 v12, -0x1

    .line 376
    :goto_b
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    .line 377
    .line 378
    .line 379
    move-result v29

    .line 380
    if-eqz v29, :cond_2c

    .line 381
    .line 382
    if-ltz v8, :cond_2b

    .line 383
    .line 384
    if-gez v5, :cond_8

    .line 385
    .line 386
    goto :goto_b

    .line 387
    :cond_8
    invoke-interface {v7, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 388
    .line 389
    .line 390
    move-result v29

    .line 391
    move/from16 v30, v5

    .line 392
    .line 393
    invoke-interface {v7, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v5

    .line 397
    if-eqz v5, :cond_9

    .line 398
    .line 399
    invoke-static {v5}, Landroid/content/ComponentName;->unflattenFromString(Ljava/lang/String;)Landroid/content/ComponentName;

    .line 400
    .line 401
    .line 402
    move-result-object v31

    .line 403
    move-object/from16 v47, v31

    .line 404
    .line 405
    move/from16 v31, v8

    .line 406
    .line 407
    move-object/from16 v8, v47

    .line 408
    .line 409
    goto :goto_c

    .line 410
    :cond_9
    move/from16 v31, v8

    .line 411
    .line 412
    const/4 v8, 0x0

    .line 413
    :goto_c
    if-nez v8, :cond_a

    .line 414
    .line 415
    invoke-static/range {v29 .. v29}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 416
    .line 417
    .line 418
    move-result-object v5

    .line 419
    invoke-virtual {v9, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 420
    .line 421
    .line 422
    move/from16 v5, v30

    .line 423
    .line 424
    move/from16 v8, v31

    .line 425
    .line 426
    goto :goto_b

    .line 427
    :cond_a
    move/from16 v32, v12

    .line 428
    .line 429
    invoke-virtual {v8}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object v12

    .line 433
    invoke-virtual {v2, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    move-result-object v12

    .line 437
    check-cast v12, Landroid/content/pm/PackageInfo;

    .line 438
    .line 439
    if-nez v12, :cond_c

    .line 440
    .line 441
    invoke-virtual {v8}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v5

    .line 445
    invoke-interface {v4, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 446
    .line 447
    .line 448
    move-result v5

    .line 449
    if-nez v5, :cond_b

    .line 450
    .line 451
    invoke-virtual {v1, v8, v0}, Lcom/anagh/openliquid/internal/X0;->O(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 452
    .line 453
    .line 454
    invoke-static/range {v29 .. v29}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 455
    .line 456
    .line 457
    move-result-object v5

    .line 458
    invoke-virtual {v9, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 459
    .line 460
    .line 461
    :cond_b
    move/from16 v5, v30

    .line 462
    .line 463
    move/from16 v8, v31

    .line 464
    .line 465
    move/from16 v12, v32

    .line 466
    .line 467
    goto :goto_b

    .line 468
    :cond_c
    move-object/from16 v33, v2

    .line 469
    .line 470
    :try_start_7
    iget-object v2, v12, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 471
    .line 472
    iget v2, v2, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 473
    .line 474
    const/high16 v34, 0x1000000

    .line 475
    .line 476
    and-int v2, v2, v34

    .line 477
    .line 478
    if-eqz v2, :cond_d

    .line 479
    .line 480
    move/from16 v5, v30

    .line 481
    .line 482
    move/from16 v8, v31

    .line 483
    .line 484
    move/from16 v12, v32

    .line 485
    .line 486
    move-object/from16 v2, v33

    .line 487
    .line 488
    goto :goto_b

    .line 489
    :cond_d
    const-wide/16 v35, 0x0

    .line 490
    .line 491
    if-ltz v15, :cond_e

    .line 492
    .line 493
    invoke-interface {v7, v15}, Landroid/database/Cursor;->getLong(I)J

    .line 494
    .line 495
    .line 496
    move-result-wide v37

    .line 497
    goto :goto_d

    .line 498
    :catchall_2
    move-exception v0

    .line 499
    goto/16 :goto_a

    .line 500
    .line 501
    :cond_e
    move-wide/from16 v37, v35

    .line 502
    .line 503
    :goto_d
    if-ltz v14, :cond_f

    .line 504
    .line 505
    invoke-interface {v7, v14}, Landroid/database/Cursor;->getInt(I)I

    .line 506
    .line 507
    .line 508
    move-result v39

    .line 509
    move/from16 v2, v39

    .line 510
    .line 511
    goto :goto_e

    .line 512
    :cond_f
    const/4 v2, 0x0

    .line 513
    :goto_e
    if-ltz v10, :cond_10

    .line 514
    .line 515
    invoke-interface {v7, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 516
    .line 517
    .line 518
    move-result-object v40

    .line 519
    move-object/from16 v47, v40

    .line 520
    .line 521
    move-object/from16 v40, v4

    .line 522
    .line 523
    move-object/from16 v4, v47

    .line 524
    .line 525
    goto :goto_f

    .line 526
    :cond_10
    move-object/from16 v40, v4

    .line 527
    .line 528
    const/4 v4, 0x0

    .line 529
    :goto_f
    if-ltz v3, :cond_11

    .line 530
    .line 531
    invoke-interface {v7, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 532
    .line 533
    .line 534
    move-result v41

    .line 535
    goto :goto_10

    .line 536
    :cond_11
    const/16 v41, 0x0

    .line 537
    .line 538
    :goto_10
    if-ltz v6, :cond_12

    .line 539
    .line 540
    invoke-interface {v7, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    move-result-object v42

    .line 544
    move-object/from16 v47, v42

    .line 545
    .line 546
    move/from16 v42, v3

    .line 547
    .line 548
    move-object/from16 v3, v47

    .line 549
    .line 550
    goto :goto_11

    .line 551
    :cond_12
    move/from16 v42, v3

    .line 552
    .line 553
    const/4 v3, 0x0

    .line 554
    :goto_11
    if-ltz v11, :cond_13

    .line 555
    .line 556
    invoke-interface {v7, v11}, Landroid/database/Cursor;->getInt(I)I

    .line 557
    .line 558
    .line 559
    move-result v43

    .line 560
    move/from16 v47, v43

    .line 561
    .line 562
    move/from16 v43, v6

    .line 563
    .line 564
    move/from16 v6, v47

    .line 565
    .line 566
    goto :goto_12

    .line 567
    :cond_13
    move/from16 v43, v6

    .line 568
    .line 569
    const/4 v6, 0x0

    .line 570
    :goto_12
    invoke-virtual {v1, v6, v3}, Lcom/anagh/openliquid/internal/X0;->F(ILjava/lang/String;)Z

    .line 571
    .line 572
    .line 573
    move-result v44

    .line 574
    move/from16 v45, v10

    .line 575
    .line 576
    const-string v10, "."

    .line 577
    .line 578
    invoke-virtual {v5, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 579
    .line 580
    .line 581
    move-result v5
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 582
    const-string v10, "_id = ?"

    .line 583
    .line 584
    if-eqz v5, :cond_17

    .line 585
    .line 586
    if-eqz v44, :cond_15

    .line 587
    .line 588
    :try_start_8
    invoke-virtual {v1, v8, v0}, Lcom/anagh/openliquid/internal/X0;->O(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 589
    .line 590
    .line 591
    new-instance v2, Landroid/content/ContentValues;

    .line 592
    .line 593
    invoke-direct {v2}, Landroid/content/ContentValues;-><init>()V

    .line 594
    .line 595
    .line 596
    invoke-static {v2}, Lcom/anagh/openliquid/internal/X0;->M(Landroid/content/ContentValues;)V

    .line 597
    .line 598
    .line 599
    invoke-static/range {v29 .. v29}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 600
    .line 601
    .line 602
    move-result-object v3

    .line 603
    filled-new-array {v3}, [Ljava/lang/String;

    .line 604
    .line 605
    .line 606
    move-result-object v3

    .line 607
    invoke-virtual {v13, v2, v10, v3}, Lr0/n;->j(Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 608
    .line 609
    .line 610
    :cond_14
    :goto_13
    move/from16 v5, v30

    .line 611
    .line 612
    move/from16 v8, v31

    .line 613
    .line 614
    move/from16 v12, v32

    .line 615
    .line 616
    move-object/from16 v2, v33

    .line 617
    .line 618
    move-object/from16 v4, v40

    .line 619
    .line 620
    move/from16 v3, v42

    .line 621
    .line 622
    move/from16 v6, v43

    .line 623
    .line 624
    move/from16 v10, v45

    .line 625
    .line 626
    goto/16 :goto_b

    .line 627
    .line 628
    :cond_15
    iget v3, v12, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 629
    .line 630
    if-ne v2, v3, :cond_16

    .line 631
    .line 632
    iget-wide v2, v12, Landroid/content/pm/PackageInfo;->lastUpdateTime:J

    .line 633
    .line 634
    cmp-long v5, v37, v2

    .line 635
    .line 636
    if-nez v5, :cond_16

    .line 637
    .line 638
    iget-object v2, v1, Lcom/anagh/openliquid/internal/X0;->s:Ljava/lang/String;

    .line 639
    .line 640
    invoke-static {v2, v4}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 641
    .line 642
    .line 643
    move-result v2

    .line 644
    if-nez v2, :cond_14

    .line 645
    .line 646
    :cond_16
    new-instance v2, Landroid/content/ContentValues;

    .line 647
    .line 648
    invoke-direct {v2}, Landroid/content/ContentValues;-><init>()V

    .line 649
    .line 650
    .line 651
    iget-wide v3, v12, Landroid/content/pm/PackageInfo;->lastUpdateTime:J

    .line 652
    .line 653
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 654
    .line 655
    .line 656
    move-result-object v3

    .line 657
    move-object/from16 v5, v28

    .line 658
    .line 659
    invoke-virtual {v2, v5, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 660
    .line 661
    .line 662
    iget v3, v12, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 663
    .line 664
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 665
    .line 666
    .line 667
    move-result-object v3

    .line 668
    move-object/from16 v4, v26

    .line 669
    .line 670
    invoke-virtual {v2, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 671
    .line 672
    .line 673
    iget-object v3, v1, Lcom/anagh/openliquid/internal/X0;->s:Ljava/lang/String;

    .line 674
    .line 675
    move-object/from16 v6, v25

    .line 676
    .line 677
    invoke-virtual {v2, v6, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 678
    .line 679
    .line 680
    invoke-static/range {v29 .. v29}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 681
    .line 682
    .line 683
    move-result-object v3

    .line 684
    filled-new-array {v3}, [Ljava/lang/String;

    .line 685
    .line 686
    .line 687
    move-result-object v3

    .line 688
    invoke-virtual {v13, v2, v10, v3}, Lr0/n;->j(Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 689
    .line 690
    .line 691
    move-object/from16 v26, v4

    .line 692
    .line 693
    move-object/from16 v28, v5

    .line 694
    .line 695
    move-object/from16 v25, v6

    .line 696
    .line 697
    goto :goto_13

    .line 698
    :cond_17
    move-object/from16 v5, v25

    .line 699
    .line 700
    move/from16 v25, v11

    .line 701
    .line 702
    move-object v11, v5

    .line 703
    move-object/from16 v5, v24

    .line 704
    .line 705
    move/from16 v24, v14

    .line 706
    .line 707
    move-object/from16 v14, v26

    .line 708
    .line 709
    move/from16 v26, v15

    .line 710
    .line 711
    move-object v15, v5

    .line 712
    move-object/from16 v5, v28

    .line 713
    .line 714
    :try_start_9
    invoke-virtual {v15, v8}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 715
    .line 716
    .line 717
    move-result-object v28
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_a

    .line 718
    move-object/from16 v46, v15

    .line 719
    .line 720
    :try_start_a
    move-object/from16 v15, v28

    .line 721
    .line 722
    check-cast v15, Lcom/anagh/openliquid/internal/compat/f;
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 723
    .line 724
    if-eqz v44, :cond_19

    .line 725
    .line 726
    :try_start_b
    invoke-virtual {v1, v8, v0}, Lcom/anagh/openliquid/internal/X0;->O(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 727
    .line 728
    .line 729
    if-nez v15, :cond_18

    .line 730
    .line 731
    :try_start_c
    invoke-static/range {v29 .. v29}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 732
    .line 733
    .line 734
    move-result-object v2

    .line 735
    invoke-virtual {v9, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    .line 736
    .line 737
    .line 738
    move/from16 v2, v25

    .line 739
    .line 740
    move-object/from16 v25, v11

    .line 741
    .line 742
    move v11, v2

    .line 743
    :goto_14
    move-object/from16 v28, v5

    .line 744
    .line 745
    move/from16 v15, v26

    .line 746
    .line 747
    move/from16 v5, v30

    .line 748
    .line 749
    move/from16 v8, v31

    .line 750
    .line 751
    move/from16 v12, v32

    .line 752
    .line 753
    move-object/from16 v2, v33

    .line 754
    .line 755
    move-object/from16 v4, v40

    .line 756
    .line 757
    move/from16 v3, v42

    .line 758
    .line 759
    move/from16 v6, v43

    .line 760
    .line 761
    move/from16 v10, v45

    .line 762
    .line 763
    move-object/from16 v26, v14

    .line 764
    .line 765
    move/from16 v14, v24

    .line 766
    .line 767
    move-object/from16 v24, v46

    .line 768
    .line 769
    goto/16 :goto_b

    .line 770
    .line 771
    :catchall_3
    move-exception v0

    .line 772
    :goto_15
    move-object v6, v13

    .line 773
    :goto_16
    move-object/from16 v14, v21

    .line 774
    .line 775
    move-object/from16 v10, v23

    .line 776
    .line 777
    goto/16 :goto_2a

    .line 778
    .line 779
    :cond_18
    :try_start_d
    new-instance v2, Landroid/content/ContentValues;

    .line 780
    .line 781
    invoke-direct {v2}, Landroid/content/ContentValues;-><init>()V

    .line 782
    .line 783
    .line 784
    invoke-static {v2}, Lcom/anagh/openliquid/internal/X0;->M(Landroid/content/ContentValues;)V

    .line 785
    .line 786
    .line 787
    invoke-static/range {v29 .. v29}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 788
    .line 789
    .line 790
    move-result-object v3

    .line 791
    filled-new-array {v3}, [Ljava/lang/String;

    .line 792
    .line 793
    .line 794
    move-result-object v3

    .line 795
    invoke-virtual {v13, v2, v10, v3}, Lr0/n;->j(Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_5

    .line 796
    .line 797
    .line 798
    move-object/from16 v2, v23

    .line 799
    .line 800
    :try_start_e
    invoke-virtual {v2, v15}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_4

    .line 801
    .line 802
    .line 803
    move/from16 v3, v25

    .line 804
    .line 805
    move-object/from16 v25, v11

    .line 806
    .line 807
    move v11, v3

    .line 808
    move-object/from16 v23, v2

    .line 809
    .line 810
    goto :goto_14

    .line 811
    :catchall_4
    move-exception v0

    .line 812
    :goto_17
    move-object v10, v2

    .line 813
    :goto_18
    move-object v6, v13

    .line 814
    move-object/from16 v14, v21

    .line 815
    .line 816
    goto/16 :goto_2a

    .line 817
    .line 818
    :catchall_5
    move-exception v0

    .line 819
    move-object/from16 v2, v23

    .line 820
    .line 821
    goto :goto_17

    .line 822
    :cond_19
    move-object/from16 v47, v23

    .line 823
    .line 824
    move-object/from16 v23, v10

    .line 825
    .line 826
    move-object/from16 v10, v47

    .line 827
    .line 828
    const/16 v28, 0x1

    .line 829
    .line 830
    if-nez v41, :cond_1a

    .line 831
    .line 832
    :try_start_f
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 833
    .line 834
    .line 835
    move-result v41
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_6

    .line 836
    if-nez v41, :cond_1b

    .line 837
    .line 838
    :cond_1a
    move-object/from16 v41, v13

    .line 839
    .line 840
    const/4 v13, -0x1

    .line 841
    goto :goto_19

    .line 842
    :cond_1b
    move-object/from16 v41, v13

    .line 843
    .line 844
    const/4 v13, -0x1

    .line 845
    goto :goto_1b

    .line 846
    :catchall_6
    move-exception v0

    .line 847
    goto :goto_18

    .line 848
    :goto_19
    if-eq v6, v13, :cond_1d

    .line 849
    .line 850
    :try_start_10
    const-string v6, "__system_default__"

    .line 851
    .line 852
    invoke-virtual {v6, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 853
    .line 854
    .line 855
    move-result v3

    .line 856
    if-eqz v3, :cond_1c

    .line 857
    .line 858
    goto :goto_1b

    .line 859
    :cond_1c
    const/4 v3, 0x0

    .line 860
    goto :goto_1c

    .line 861
    :catchall_7
    move-exception v0

    .line 862
    move-object/from16 v14, v21

    .line 863
    .line 864
    :goto_1a
    move-object/from16 v6, v41

    .line 865
    .line 866
    goto/16 :goto_2a

    .line 867
    .line 868
    :cond_1d
    :goto_1b
    const/4 v3, 0x1

    .line 869
    :goto_1c
    iget v6, v12, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 870
    .line 871
    if-ne v2, v6, :cond_23

    .line 872
    .line 873
    move-object v6, v14

    .line 874
    iget-wide v13, v12, Landroid/content/pm/PackageInfo;->lastUpdateTime:J

    .line 875
    .line 876
    cmp-long v44, v37, v13

    .line 877
    .line 878
    if-nez v44, :cond_22

    .line 879
    .line 880
    iget-object v13, v1, Lcom/anagh/openliquid/internal/X0;->s:Ljava/lang/String;

    .line 881
    .line 882
    invoke-static {v13, v4}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 883
    .line 884
    .line 885
    move-result v13

    .line 886
    if-eqz v13, :cond_22

    .line 887
    .line 888
    invoke-static {}, Lw3/b;->q()Z

    .line 889
    .line 890
    .line 891
    move-result v2

    .line 892
    if-eqz v2, :cond_21

    .line 893
    .line 894
    if-eqz v15, :cond_21

    .line 895
    .line 896
    if-ltz v32, :cond_21

    .line 897
    .line 898
    move/from16 v13, v32

    .line 899
    .line 900
    invoke-interface {v7, v13}, Landroid/database/Cursor;->getInt(I)I

    .line 901
    .line 902
    .line 903
    move-result v2

    .line 904
    and-int v2, v2, v34

    .line 905
    .line 906
    if-nez v2, :cond_1e

    .line 907
    .line 908
    const/4 v2, 0x1

    .line 909
    goto :goto_1d

    .line 910
    :cond_1e
    const/4 v2, 0x0

    .line 911
    :goto_1d
    if-eqz v2, :cond_1f

    .line 912
    .line 913
    if-eqz v3, :cond_20

    .line 914
    .line 915
    invoke-virtual {v1, v8, v0}, Lcom/anagh/openliquid/internal/X0;->O(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 916
    .line 917
    .line 918
    invoke-virtual {v10, v15}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_7

    .line 919
    .line 920
    .line 921
    :cond_1f
    move-object/from16 v14, v21

    .line 922
    .line 923
    goto :goto_1e

    .line 924
    :cond_20
    if-eqz v21, :cond_1f

    .line 925
    .line 926
    move-object/from16 v14, v21

    .line 927
    .line 928
    :try_start_11
    invoke-virtual {v14, v15}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 929
    .line 930
    .line 931
    goto :goto_1e

    .line 932
    :catchall_8
    move-exception v0

    .line 933
    goto :goto_1a

    .line 934
    :goto_1e
    move/from16 v2, v25

    .line 935
    .line 936
    move-object/from16 v25, v11

    .line 937
    .line 938
    move v11, v2

    .line 939
    move-object/from16 v28, v5

    .line 940
    .line 941
    move-object/from16 v23, v10

    .line 942
    .line 943
    move v12, v13

    .line 944
    move-object/from16 v21, v14

    .line 945
    .line 946
    move/from16 v14, v24

    .line 947
    .line 948
    move/from16 v15, v26

    .line 949
    .line 950
    move/from16 v5, v30

    .line 951
    .line 952
    move/from16 v8, v31

    .line 953
    .line 954
    :goto_1f
    move-object/from16 v2, v33

    .line 955
    .line 956
    move-object/from16 v4, v40

    .line 957
    .line 958
    move-object/from16 v13, v41

    .line 959
    .line 960
    move/from16 v3, v42

    .line 961
    .line 962
    move/from16 v10, v45

    .line 963
    .line 964
    move-object/from16 v24, v46

    .line 965
    .line 966
    move-object/from16 v26, v6

    .line 967
    .line 968
    :goto_20
    move/from16 v6, v43

    .line 969
    .line 970
    goto/16 :goto_b

    .line 971
    .line 972
    :cond_21
    move/from16 v2, v25

    .line 973
    .line 974
    move-object/from16 v25, v11

    .line 975
    .line 976
    move v11, v2

    .line 977
    move-object/from16 v28, v5

    .line 978
    .line 979
    move-object/from16 v23, v10

    .line 980
    .line 981
    move/from16 v14, v24

    .line 982
    .line 983
    move/from16 v15, v26

    .line 984
    .line 985
    move/from16 v5, v30

    .line 986
    .line 987
    move/from16 v8, v31

    .line 988
    .line 989
    move/from16 v12, v32

    .line 990
    .line 991
    goto :goto_1f

    .line 992
    :cond_22
    :goto_21
    move-object/from16 v14, v21

    .line 993
    .line 994
    move/from16 v13, v32

    .line 995
    .line 996
    move/from16 v21, v2

    .line 997
    .line 998
    goto :goto_22

    .line 999
    :cond_23
    move-object v6, v14

    .line 1000
    goto :goto_21

    .line 1001
    :goto_22
    iget-object v2, v1, Lcom/anagh/openliquid/internal/X0;->s:Ljava/lang/String;

    .line 1002
    .line 1003
    invoke-static {v2, v4}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 1004
    .line 1005
    .line 1006
    move-result v2

    .line 1007
    if-nez v15, :cond_24

    .line 1008
    .line 1009
    invoke-virtual {v1, v8, v0}, Lcom/anagh/openliquid/internal/X0;->O(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 1010
    .line 1011
    .line 1012
    invoke-static/range {v29 .. v29}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v2

    .line 1016
    invoke-virtual {v9, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 1017
    .line 1018
    .line 1019
    move-object v4, v6

    .line 1020
    move-object/from16 v6, v41

    .line 1021
    .line 1022
    goto :goto_25

    .line 1023
    :cond_24
    if-nez v3, :cond_28

    .line 1024
    .line 1025
    cmp-long v4, v37, v35

    .line 1026
    .line 1027
    if-lez v4, :cond_28

    .line 1028
    .line 1029
    if-lez v21, :cond_28

    .line 1030
    .line 1031
    if-eqz v2, :cond_28

    .line 1032
    .line 1033
    new-instance v2, Landroid/content/ContentValues;

    .line 1034
    .line 1035
    invoke-direct {v2}, Landroid/content/ContentValues;-><init>()V

    .line 1036
    .line 1037
    .line 1038
    iget-wide v3, v12, Landroid/content/pm/PackageInfo;->lastUpdateTime:J

    .line 1039
    .line 1040
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1041
    .line 1042
    .line 1043
    move-result-object v3

    .line 1044
    invoke-virtual {v2, v5, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 1045
    .line 1046
    .line 1047
    iget v3, v12, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 1048
    .line 1049
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1050
    .line 1051
    .line 1052
    move-result-object v3

    .line 1053
    move-object v4, v6

    .line 1054
    invoke-virtual {v2, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 1055
    .line 1056
    .line 1057
    iget-object v3, v1, Lcom/anagh/openliquid/internal/X0;->s:Ljava/lang/String;

    .line 1058
    .line 1059
    invoke-virtual {v2, v11, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 1060
    .line 1061
    .line 1062
    invoke-virtual {v1, v8}, Lcom/anagh/openliquid/internal/X0;->l(Landroid/content/ComponentName;)Ljava/lang/String;

    .line 1063
    .line 1064
    .line 1065
    move-result-object v3

    .line 1066
    const-string v6, "label"

    .line 1067
    .line 1068
    if-eqz v3, :cond_25

    .line 1069
    .line 1070
    goto :goto_23

    .line 1071
    :cond_25
    invoke-virtual {v15}, Lcom/anagh/openliquid/internal/compat/f;->e()Ljava/lang/CharSequence;

    .line 1072
    .line 1073
    .line 1074
    move-result-object v3

    .line 1075
    invoke-interface {v3}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 1076
    .line 1077
    .line 1078
    move-result-object v3

    .line 1079
    :goto_23
    invoke-virtual {v2, v6, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 1080
    .line 1081
    .line 1082
    invoke-static/range {v29 .. v29}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 1083
    .line 1084
    .line 1085
    move-result-object v3

    .line 1086
    filled-new-array {v3}, [Ljava/lang/String;

    .line 1087
    .line 1088
    .line 1089
    move-result-object v3
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 1090
    move-object/from16 v8, v23

    .line 1091
    .line 1092
    move-object/from16 v6, v41

    .line 1093
    .line 1094
    :try_start_12
    invoke-virtual {v6, v2, v8, v3}, Lr0/n;->j(Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 1095
    .line 1096
    .line 1097
    if-eqz v14, :cond_27

    .line 1098
    .line 1099
    if-ltz v13, :cond_27

    .line 1100
    .line 1101
    invoke-interface {v7, v13}, Landroid/database/Cursor;->getInt(I)I

    .line 1102
    .line 1103
    .line 1104
    move-result v2

    .line 1105
    and-int v2, v2, v34

    .line 1106
    .line 1107
    if-nez v2, :cond_26

    .line 1108
    .line 1109
    const/4 v2, 0x1

    .line 1110
    goto :goto_24

    .line 1111
    :cond_26
    const/4 v2, 0x0

    .line 1112
    :goto_24
    if-eqz v2, :cond_27

    .line 1113
    .line 1114
    invoke-virtual {v14, v15}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 1115
    .line 1116
    .line 1117
    goto :goto_25

    .line 1118
    :catchall_9
    move-exception v0

    .line 1119
    goto/16 :goto_2a

    .line 1120
    .line 1121
    :cond_27
    :goto_25
    move/from16 v2, v25

    .line 1122
    .line 1123
    move-object/from16 v25, v11

    .line 1124
    .line 1125
    move v11, v2

    .line 1126
    move-object/from16 v28, v5

    .line 1127
    .line 1128
    move-object/from16 v23, v10

    .line 1129
    .line 1130
    move v12, v13

    .line 1131
    move-object/from16 v21, v14

    .line 1132
    .line 1133
    move/from16 v14, v24

    .line 1134
    .line 1135
    move/from16 v15, v26

    .line 1136
    .line 1137
    move/from16 v5, v30

    .line 1138
    .line 1139
    move/from16 v8, v31

    .line 1140
    .line 1141
    move-object/from16 v2, v33

    .line 1142
    .line 1143
    move/from16 v3, v42

    .line 1144
    .line 1145
    move/from16 v10, v45

    .line 1146
    .line 1147
    move-object/from16 v24, v46

    .line 1148
    .line 1149
    move-object/from16 v26, v4

    .line 1150
    .line 1151
    :goto_26
    move-object v13, v6

    .line 1152
    move-object/from16 v4, v40

    .line 1153
    .line 1154
    goto/16 :goto_20

    .line 1155
    .line 1156
    :cond_28
    move-object v4, v6

    .line 1157
    move-object/from16 v6, v41

    .line 1158
    .line 1159
    if-nez v3, :cond_29

    .line 1160
    .line 1161
    if-eqz v2, :cond_29

    .line 1162
    .line 1163
    cmp-long v2, v37, v35

    .line 1164
    .line 1165
    if-eqz v2, :cond_29

    .line 1166
    .line 1167
    if-nez v21, :cond_2a

    .line 1168
    .line 1169
    :cond_29
    invoke-virtual {v1, v8, v0}, Lcom/anagh/openliquid/internal/X0;->O(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 1170
    .line 1171
    .line 1172
    :cond_2a
    invoke-virtual {v10, v15}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 1173
    .line 1174
    .line 1175
    goto :goto_25

    .line 1176
    :catchall_a
    move-exception v0

    .line 1177
    move-object v6, v13

    .line 1178
    move-object/from16 v46, v15

    .line 1179
    .line 1180
    goto/16 :goto_16

    .line 1181
    .line 1182
    :cond_2b
    move-object/from16 v40, v25

    .line 1183
    .line 1184
    move/from16 v25, v11

    .line 1185
    .line 1186
    move-object/from16 v11, v40

    .line 1187
    .line 1188
    move-object/from16 v40, v4

    .line 1189
    .line 1190
    move/from16 v43, v6

    .line 1191
    .line 1192
    move-object v6, v13

    .line 1193
    move-object/from16 v46, v24

    .line 1194
    .line 1195
    move-object/from16 v4, v26

    .line 1196
    .line 1197
    move/from16 v13, v25

    .line 1198
    .line 1199
    move-object/from16 v25, v11

    .line 1200
    .line 1201
    move v11, v13

    .line 1202
    goto :goto_26

    .line 1203
    :cond_2c
    move-object/from16 v14, v21

    .line 1204
    .line 1205
    move-object/from16 v10, v23

    .line 1206
    .line 1207
    move-object/from16 v46, v24

    .line 1208
    .line 1209
    :goto_27
    move-object/from16 v33, v2

    .line 1210
    .line 1211
    move-object v6, v13

    .line 1212
    goto :goto_28

    .line 1213
    :catchall_b
    move-exception v0

    .line 1214
    move-object/from16 v33, v2

    .line 1215
    .line 1216
    move-object/from16 v46, v3

    .line 1217
    .line 1218
    goto/16 :goto_15

    .line 1219
    .line 1220
    :catchall_c
    move-exception v0

    .line 1221
    move-object/from16 v33, v2

    .line 1222
    .line 1223
    move-object/from16 v46, v3

    .line 1224
    .line 1225
    goto/16 :goto_18

    .line 1226
    .line 1227
    :catchall_d
    move-exception v0

    .line 1228
    move-object/from16 v33, v2

    .line 1229
    .line 1230
    move-object/from16 v46, v3

    .line 1231
    .line 1232
    move-object v6, v13

    .line 1233
    goto :goto_2a

    .line 1234
    :cond_2d
    move-object/from16 v46, v3

    .line 1235
    .line 1236
    goto :goto_27

    .line 1237
    :goto_28
    if-eqz v7, :cond_2e

    .line 1238
    .line 1239
    :goto_29
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 1240
    .line 1241
    .line 1242
    goto :goto_2b

    .line 1243
    :catchall_e
    move-exception v0

    .line 1244
    move-object/from16 v33, v2

    .line 1245
    .line 1246
    move-object/from16 v46, v3

    .line 1247
    .line 1248
    goto/16 :goto_8

    .line 1249
    .line 1250
    :catchall_f
    move-exception v0

    .line 1251
    move-object/from16 v33, v2

    .line 1252
    .line 1253
    move-object/from16 v46, v3

    .line 1254
    .line 1255
    goto/16 :goto_7

    .line 1256
    .line 1257
    :goto_2a
    :try_start_13
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_10

    .line 1258
    .line 1259
    .line 1260
    if-eqz v7, :cond_2e

    .line 1261
    .line 1262
    goto :goto_29

    .line 1263
    :cond_2e
    :goto_2b
    invoke-virtual {v9}, Ljava/util/HashSet;->isEmpty()Z

    .line 1264
    .line 1265
    .line 1266
    move-result v0

    .line 1267
    if-nez v0, :cond_2f

    .line 1268
    .line 1269
    invoke-static {v9}, Lcom/anagh/openliquid/internal/f3;->e(Ljava/util/AbstractCollection;)Ljava/lang/String;

    .line 1270
    .line 1271
    .line 1272
    move-result-object v0

    .line 1273
    const/4 v2, 0x0

    .line 1274
    invoke-virtual {v6, v0, v2}, Lr0/n;->b(Ljava/lang/String;[Ljava/lang/String;)V

    .line 1275
    .line 1276
    .line 1277
    :cond_2f
    invoke-virtual/range {v46 .. v46}, Ljava/util/HashMap;->isEmpty()Z

    .line 1278
    .line 1279
    .line 1280
    move-result v0

    .line 1281
    if-eqz v0, :cond_31

    .line 1282
    .line 1283
    invoke-virtual {v10}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 1284
    .line 1285
    .line 1286
    move-result v0

    .line 1287
    if-nez v0, :cond_30

    .line 1288
    .line 1289
    goto :goto_2c

    .line 1290
    :cond_30
    move-wide/from16 v2, v18

    .line 1291
    .line 1292
    goto :goto_2d

    .line 1293
    :cond_31
    :goto_2c
    new-instance v5, Ljava/util/Stack;

    .line 1294
    .line 1295
    invoke-direct {v5}, Ljava/util/Stack;-><init>()V

    .line 1296
    .line 1297
    .line 1298
    invoke-virtual/range {v46 .. v46}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 1299
    .line 1300
    .line 1301
    move-result-object v0

    .line 1302
    invoke-virtual {v5, v0}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 1303
    .line 1304
    .line 1305
    new-instance v0, Lcom/anagh/openliquid/internal/W0;

    .line 1306
    .line 1307
    move-object v6, v10

    .line 1308
    move-wide/from16 v2, v18

    .line 1309
    .line 1310
    move-object/from16 v4, v33

    .line 1311
    .line 1312
    invoke-direct/range {v0 .. v6}, Lcom/anagh/openliquid/internal/W0;-><init>(Lcom/anagh/openliquid/internal/X0;JLjava/util/HashMap;Ljava/util/Stack;Ljava/util/Stack;)V

    .line 1313
    .line 1314
    .line 1315
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/W0;->a()V

    .line 1316
    .line 1317
    .line 1318
    :goto_2d
    if-eqz v14, :cond_32

    .line 1319
    .line 1320
    invoke-virtual {v14}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 1321
    .line 1322
    .line 1323
    move-result v0

    .line 1324
    if-nez v0, :cond_32

    .line 1325
    .line 1326
    new-instance v0, Lcom/anagh/openliquid/internal/E0;

    .line 1327
    .line 1328
    invoke-direct {v0, v1, v2, v3, v14}, Lcom/anagh/openliquid/internal/E0;-><init>(Lcom/anagh/openliquid/internal/X0;JLjava/util/Stack;)V

    .line 1329
    .line 1330
    .line 1331
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 1332
    .line 1333
    .line 1334
    move-result-wide v2

    .line 1335
    const-wide/16 v4, 0x4

    .line 1336
    .line 1337
    add-long/2addr v2, v4

    .line 1338
    move-object/from16 v4, v20

    .line 1339
    .line 1340
    move-object/from16 v5, v22

    .line 1341
    .line 1342
    invoke-virtual {v4, v0, v5, v2, v3}, Landroid/os/Handler;->postAtTime(Ljava/lang/Runnable;Ljava/lang/Object;J)Z

    .line 1343
    .line 1344
    .line 1345
    goto :goto_2e

    .line 1346
    :cond_32
    move-object/from16 v4, v20

    .line 1347
    .line 1348
    move-object/from16 v5, v22

    .line 1349
    .line 1350
    :goto_2e
    move-object v7, v4

    .line 1351
    move-object v8, v5

    .line 1352
    move-object/from16 v10, v16

    .line 1353
    .line 1354
    move-object/from16 v9, v17

    .line 1355
    .line 1356
    goto/16 :goto_0

    .line 1357
    .line 1358
    :catchall_10
    move-exception v0

    .line 1359
    if-eqz v7, :cond_33

    .line 1360
    .line 1361
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 1362
    .line 1363
    .line 1364
    :cond_33
    throw v0

    .line 1365
    :cond_34
    :goto_2f
    return-void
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
    .line 1856
    .line 1857
    .line 1858
    .line 1859
    .line 1860
    .line 1861
    .line 1862
    .line 1863
    .line 1864
    .line 1865
    .line 1866
    .line 1867
    .line 1868
    .line 1869
    .line 1870
    .line 1871
    .line 1872
    .line 1873
    .line 1874
    .line 1875
    .line 1876
    .line 1877
    .line 1878
    .line 1879
    .line 1880
    .line 1881
    .line 1882
    .line 1883
    .line 1884
    .line 1885
    .line 1886
    .line 1887
    .line 1888
    .line 1889
    .line 1890
    .line 1891
    .line 1892
    .line 1893
    .line 1894
    .line 1895
    .line 1896
    .line 1897
    .line 1898
    .line 1899
    .line 1900
    .line 1901
    .line 1902
    .line 1903
    .line 1904
    .line 1905
    .line 1906
    .line 1907
    .line 1908
    .line 1909
    .line 1910
    .line 1911
    .line 1912
    .line 1913
    .line 1914
    .line 1915
    .line 1916
    .line 1917
    .line 1918
    .line 1919
    .line 1920
    .line 1921
    .line 1922
    .line 1923
    .line 1924
    .line 1925
    .line 1926
    .line 1927
    .line 1928
    .line 1929
    .line 1930
    .line 1931
    .line 1932
    .line 1933
    .line 1934
    .line 1935
    .line 1936
    .line 1937
    .line 1938
    .line 1939
    .line 1940
    .line 1941
    .line 1942
    .line 1943
    .line 1944
    .line 1945
    .line 1946
    .line 1947
    .line 1948
    .line 1949
    .line 1950
    .line 1951
    .line 1952
    .line 1953
    .line 1954
    .line 1955
    .line 1956
    .line 1957
    .line 1958
    .line 1959
    .line 1960
    .line 1961
    .line 1962
    .line 1963
    .line 1964
    .line 1965
    .line 1966
    .line 1967
    .line 1968
    .line 1969
    .line 1970
    .line 1971
    .line 1972
    .line 1973
    .line 1974
    .line 1975
    .line 1976
    .line 1977
    .line 1978
    .line 1979
    .line 1980
    .line 1981
    .line 1982
    .line 1983
    .line 1984
    .line 1985
    .line 1986
    .line 1987
    .line 1988
    .line 1989
    .line 1990
    .line 1991
    .line 1992
    .line 1993
    .line 1994
    .line 1995
    .line 1996
    .line 1997
    .line 1998
    .line 1999
    .line 2000
    .line 2001
    .line 2002
    .line 2003
    .line 2004
    .line 2005
    .line 2006
    .line 2007
    .line 2008
    .line 2009
    .line 2010
    .line 2011
    .line 2012
    .line 2013
    .line 2014
    .line 2015
    .line 2016
    .line 2017
    .line 2018
    .line 2019
    .line 2020
    .line 2021
    .line 2022
    .line 2023
    .line 2024
    .line 2025
    .line 2026
    .line 2027
    .line 2028
    .line 2029
    .line 2030
    .line 2031
    .line 2032
    .line 2033
    .line 2034
    .line 2035
    .line 2036
    .line 2037
    .line 2038
    .line 2039
    .line 2040
    .line 2041
    .line 2042
    .line 2043
    .line 2044
    .line 2045
    .line 2046
    .line 2047
    .line 2048
    .line 2049
    .line 2050
    .line 2051
    .line 2052
    .line 2053
    .line 2054
    .line 2055
    .line 2056
    .line 2057
    .line 2058
    .line 2059
    .line 2060
    .line 2061
    .line 2062
    .line 2063
    .line 2064
    .line 2065
    .line 2066
    .line 2067
    .line 2068
    .line 2069
    .line 2070
    .line 2071
    .line 2072
    .line 2073
    .line 2074
    .line 2075
    .line 2076
    .line 2077
    .line 2078
    .line 2079
    .line 2080
    .line 2081
    .line 2082
    .line 2083
    .line 2084
    .line 2085
    .line 2086
    .line 2087
    .line 2088
    .line 2089
    .line 2090
    .line 2091
    .line 2092
    .line 2093
    .line 2094
    .line 2095
    .line 2096
    .line 2097
    .line 2098
    .line 2099
    .line 2100
    .line 2101
    .line 2102
    .line 2103
    .line 2104
    .line 2105
    .line 2106
    .line 2107
    .line 2108
    .line 2109
    .line 2110
    .line 2111
    .line 2112
    .line 2113
    .line 2114
    .line 2115
    .line 2116
    .line 2117
    .line 2118
    .line 2119
    .line 2120
    .line 2121
    .line 2122
    .line 2123
    .line 2124
    .line 2125
    .line 2126
    .line 2127
    .line 2128
    .line 2129
    .line 2130
    .line 2131
    .line 2132
    .line 2133
    .line 2134
    .line 2135
    .line 2136
    .line 2137
    .line 2138
    .line 2139
    .line 2140
    .line 2141
    .line 2142
    .line 2143
    .line 2144
    .line 2145
    .line 2146
    .line 2147
    .line 2148
    .line 2149
    .line 2150
    .line 2151
    .line 2152
    .line 2153
    .line 2154
    .line 2155
    .line 2156
    .line 2157
    .line 2158
    .line 2159
    .line 2160
    .line 2161
    .line 2162
    .line 2163
    .line 2164
    .line 2165
    .line 2166
    .line 2167
    .line 2168
    .line 2169
    .line 2170
    .line 2171
    .line 2172
    .line 2173
    .line 2174
    .line 2175
    .line 2176
    .line 2177
    .line 2178
    .line 2179
    .line 2180
    .line 2181
    .line 2182
    .line 2183
    .line 2184
    .line 2185
    .line 2186
    .line 2187
    .line 2188
    .line 2189
    .line 2190
    .line 2191
    .line 2192
    .line 2193
    .line 2194
    .line 2195
    .line 2196
    .line 2197
    .line 2198
    .line 2199
    .line 2200
    .line 2201
    .line 2202
    .line 2203
    .line 2204
    .line 2205
    .line 2206
    .line 2207
    .line 2208
    .line 2209
    .line 2210
    .line 2211
    .line 2212
    .line 2213
    .line 2214
    .line 2215
    .line 2216
    .line 2217
    .line 2218
    .line 2219
    .line 2220
    .line 2221
    .line 2222
    .line 2223
    .line 2224
    .line 2225
    .line 2226
    .line 2227
    .line 2228
    .line 2229
    .line 2230
    .line 2231
    .line 2232
    .line 2233
    .line 2234
    .line 2235
    .line 2236
    .line 2237
    .line 2238
    .line 2239
    .line 2240
    .line 2241
    .line 2242
    .line 2243
    .line 2244
    .line 2245
    .line 2246
    .line 2247
    .line 2248
    .line 2249
    .line 2250
    .line 2251
    .line 2252
    .line 2253
    .line 2254
    .line 2255
    .line 2256
    .line 2257
    .line 2258
    .line 2259
    .line 2260
    .line 2261
    .line 2262
    .line 2263
    .line 2264
    .line 2265
    .line 2266
    .line 2267
    .line 2268
    .line 2269
    .line 2270
    .line 2271
    .line 2272
    .line 2273
    .line 2274
    .line 2275
    .line 2276
    .line 2277
    .line 2278
    .line 2279
    .line 2280
    .line 2281
    .line 2282
    .line 2283
    .line 2284
    .line 2285
    .line 2286
    .line 2287
    .line 2288
    .line 2289
    .line 2290
    .line 2291
    .line 2292
    .line 2293
    .line 2294
    .line 2295
    .line 2296
    .line 2297
    .line 2298
    .line 2299
    .line 2300
    .line 2301
    .line 2302
    .line 2303
    .line 2304
    .line 2305
    .line 2306
    .line 2307
    .line 2308
    .line 2309
    .line 2310
    .line 2311
    .line 2312
    .line 2313
    .line 2314
    .line 2315
    .line 2316
    .line 2317
    .line 2318
    .line 2319
    .line 2320
    .line 2321
    .line 2322
    .line 2323
    .line 2324
    .line 2325
    .line 2326
    .line 2327
    .line 2328
    .line 2329
    .line 2330
    .line 2331
    .line 2332
    .line 2333
    .line 2334
    .line 2335
    .line 2336
    .line 2337
    .line 2338
    .line 2339
    .line 2340
    .line 2341
    .line 2342
    .line 2343
    .line 2344
    .line 2345
    .line 2346
    .line 2347
    .line 2348
    .line 2349
    .line 2350
    .line 2351
    .line 2352
    .line 2353
    .line 2354
    .line 2355
    .line 2356
    .line 2357
    .line 2358
    .line 2359
    .line 2360
    .line 2361
    .line 2362
    .line 2363
    .line 2364
    .line 2365
    .line 2366
    .line 2367
    .line 2368
    .line 2369
    .line 2370
    .line 2371
    .line 2372
    .line 2373
    .line 2374
    .line 2375
    .line 2376
    .line 2377
    .line 2378
    .line 2379
    .line 2380
    .line 2381
    .line 2382
    .line 2383
    .line 2384
    .line 2385
    .line 2386
    .line 2387
    .line 2388
    .line 2389
    .line 2390
    .line 2391
    .line 2392
    .line 2393
    .line 2394
    .line 2395
    .line 2396
    .line 2397
    .line 2398
    .line 2399
    .line 2400
    .line 2401
    .line 2402
    .line 2403
    .line 2404
    .line 2405
    .line 2406
    .line 2407
    .line 2408
    .line 2409
    .line 2410
    .line 2411
    .line 2412
    .line 2413
    .line 2414
    .line 2415
    .line 2416
    .line 2417
    .line 2418
    .line 2419
    .line 2420
    .line 2421
    .line 2422
    .line 2423
    .line 2424
    .line 2425
    .line 2426
    .line 2427
    .line 2428
    .line 2429
    .line 2430
    .line 2431
    .line 2432
    .line 2433
    .line 2434
    .line 2435
    .line 2436
    .line 2437
    .line 2438
    .line 2439
    .line 2440
    .line 2441
    .line 2442
    .line 2443
    .line 2444
    .line 2445
    .line 2446
    .line 2447
    .line 2448
    .line 2449
    .line 2450
    .line 2451
    .line 2452
    .line 2453
    .line 2454
    .line 2455
    .line 2456
    .line 2457
    .line 2458
    .line 2459
    .line 2460
    .line 2461
    .line 2462
    .line 2463
    .line 2464
    .line 2465
    .line 2466
    .line 2467
    .line 2468
    .line 2469
    .line 2470
    .line 2471
    .line 2472
    .line 2473
    .line 2474
    .line 2475
    .line 2476
    .line 2477
    .line 2478
    .line 2479
    .line 2480
    .line 2481
    .line 2482
    .line 2483
    .line 2484
    .line 2485
    .line 2486
    .line 2487
    .line 2488
    .line 2489
    .line 2490
    .line 2491
    .line 2492
    .line 2493
    .line 2494
    .line 2495
    .line 2496
    .line 2497
    .line 2498
    .line 2499
    .line 2500
    .line 2501
    .line 2502
    .line 2503
    .line 2504
    .line 2505
    .line 2506
    .line 2507
    .line 2508
    .line 2509
    .line 2510
    .line 2511
    .line 2512
    .line 2513
    .line 2514
    .line 2515
    .line 2516
    .line 2517
    .line 2518
    .line 2519
    .line 2520
    .line 2521
    .line 2522
    .line 2523
    .line 2524
    .line 2525
    .line 2526
    .line 2527
    .line 2528
    .line 2529
    .line 2530
    .line 2531
    .line 2532
    .line 2533
    .line 2534
    .line 2535
    .line 2536
    .line 2537
    .line 2538
    .line 2539
    .line 2540
    .line 2541
    .line 2542
    .line 2543
    .line 2544
    .line 2545
    .line 2546
    .line 2547
    .line 2548
    .line 2549
    .line 2550
    .line 2551
    .line 2552
    .line 2553
    .line 2554
    .line 2555
    .line 2556
    .line 2557
    .line 2558
    .line 2559
    .line 2560
    .line 2561
    .line 2562
    .line 2563
    .line 2564
    .line 2565
    .line 2566
    .line 2567
    .line 2568
    .line 2569
    .line 2570
    .line 2571
    .line 2572
    .line 2573
    .line 2574
    .line 2575
    .line 2576
    .line 2577
    .line 2578
    .line 2579
    .line 2580
    .line 2581
    .line 2582
    .line 2583
    .line 2584
    .line 2585
    .line 2586
    .line 2587
    .line 2588
    .line 2589
    .line 2590
    .line 2591
    .line 2592
    .line 2593
    .line 2594
    .line 2595
    .line 2596
    .line 2597
    .line 2598
    .line 2599
    .line 2600
    .line 2601
    .line 2602
    .line 2603
    .line 2604
    .line 2605
    .line 2606
    .line 2607
    .line 2608
    .line 2609
    .line 2610
    .line 2611
    .line 2612
    .line 2613
    .line 2614
    .line 2615
    .line 2616
    .line 2617
    .line 2618
    .line 2619
    .line 2620
    .line 2621
    .line 2622
    .line 2623
    .line 2624
    .line 2625
    .line 2626
    .line 2627
    .line 2628
    .line 2629
    .line 2630
    .line 2631
    .line 2632
    .line 2633
    .line 2634
    .line 2635
    .line 2636
    .line 2637
    .line 2638
    .line 2639
    .line 2640
    .line 2641
    .line 2642
    .line 2643
    .line 2644
    .line 2645
    .line 2646
    .line 2647
    .line 2648
    .line 2649
    .line 2650
    .line 2651
    .line 2652
    .line 2653
    .line 2654
    .line 2655
    .line 2656
    .line 2657
    .line 2658
    .line 2659
    .line 2660
    .line 2661
    .line 2662
    .line 2663
    .line 2664
    .line 2665
    .line 2666
    .line 2667
    .line 2668
    .line 2669
    .line 2670
    .line 2671
    .line 2672
    .line 2673
    .line 2674
    .line 2675
    .line 2676
    .line 2677
    .line 2678
    .line 2679
    .line 2680
    .line 2681
    .line 2682
    .line 2683
    .line 2684
    .line 2685
    .line 2686
    .line 2687
    .line 2688
    .line 2689
    .line 2690
    .line 2691
    .line 2692
    .line 2693
    .line 2694
    .line 2695
    .line 2696
    .line 2697
    .line 2698
    .line 2699
    .line 2700
    .line 2701
    .line 2702
    .line 2703
    .line 2704
    .line 2705
    .line 2706
    .line 2707
    .line 2708
    .line 2709
    .line 2710
    .line 2711
    .line 2712
    .line 2713
    .line 2714
    .line 2715
    .line 2716
    .line 2717
    .line 2718
    .line 2719
    .line 2720
    .line 2721
    .line 2722
    .line 2723
    .line 2724
    .line 2725
    .line 2726
    .line 2727
    .line 2728
    .line 2729
    .line 2730
    .line 2731
    .line 2732
    .line 2733
    .line 2734
    .line 2735
    .line 2736
    .line 2737
    .line 2738
    .line 2739
    .line 2740
    .line 2741
    .line 2742
    .line 2743
    .line 2744
    .line 2745
    .line 2746
    .line 2747
    .line 2748
    .line 2749
    .line 2750
    .line 2751
    .line 2752
    .line 2753
    .line 2754
    .line 2755
    .line 2756
    .line 2757
    .line 2758
    .line 2759
    .line 2760
    .line 2761
    .line 2762
    .line 2763
    .line 2764
    .line 2765
    .line 2766
    .line 2767
    .line 2768
    .line 2769
    .line 2770
    .line 2771
    .line 2772
    .line 2773
    .line 2774
    .line 2775
    .line 2776
    .line 2777
    .line 2778
    .line 2779
    .line 2780
    .line 2781
    .line 2782
    .line 2783
    .line 2784
    .line 2785
    .line 2786
    .line 2787
    .line 2788
    .line 2789
    .line 2790
    .line 2791
    .line 2792
    .line 2793
    .line 2794
    .line 2795
    .line 2796
    .line 2797
    .line 2798
    .line 2799
    .line 2800
    .line 2801
    .line 2802
    .line 2803
    .line 2804
    .line 2805
    .line 2806
    .line 2807
    .line 2808
    .line 2809
    .line 2810
    .line 2811
    .line 2812
    .line 2813
    .line 2814
    .line 2815
    .line 2816
    .line 2817
    .line 2818
    .line 2819
    .line 2820
    .line 2821
    .line 2822
    .line 2823
    .line 2824
    .line 2825
    .line 2826
    .line 2827
    .line 2828
    .line 2829
    .line 2830
    .line 2831
    .line 2832
    .line 2833
    .line 2834
    .line 2835
    .line 2836
    .line 2837
    .line 2838
    .line 2839
    .line 2840
    .line 2841
    .line 2842
    .line 2843
    .line 2844
    .line 2845
    .line 2846
    .line 2847
    .line 2848
    .line 2849
    .line 2850
    .line 2851
    .line 2852
    .line 2853
    .line 2854
    .line 2855
    .line 2856
    .line 2857
    .line 2858
    .line 2859
    .line 2860
    .line 2861
    .line 2862
    .line 2863
    .line 2864
    .line 2865
    .line 2866
    .line 2867
    .line 2868
    .line 2869
    .line 2870
    .line 2871
    .line 2872
    .line 2873
    .line 2874
    .line 2875
    .line 2876
    .line 2877
    .line 2878
    .line 2879
    .line 2880
    .line 2881
    .line 2882
    .line 2883
    .line 2884
    .line 2885
    .line 2886
    .line 2887
    .line 2888
    .line 2889
    .line 2890
    .line 2891
    .line 2892
    .line 2893
    .line 2894
    .line 2895
    .line 2896
    .line 2897
    .line 2898
    .line 2899
    .line 2900
    .line 2901
    .line 2902
    .line 2903
    .line 2904
    .line 2905
    .line 2906
    .line 2907
    .line 2908
    .line 2909
    .line 2910
    .line 2911
    .line 2912
    .line 2913
    .line 2914
    .line 2915
    .line 2916
    .line 2917
    .line 2918
    .line 2919
    .line 2920
    .line 2921
    .line 2922
    .line 2923
    .line 2924
    .line 2925
    .line 2926
    .line 2927
    .line 2928
    .line 2929
    .line 2930
    .line 2931
    .line 2932
    .line 2933
    .line 2934
    .line 2935
    .line 2936
    .line 2937
    .line 2938
    .line 2939
    .line 2940
    .line 2941
    .line 2942
    .line 2943
    .line 2944
    .line 2945
    .line 2946
    .line 2947
    .line 2948
    .line 2949
    .line 2950
    .line 2951
    .line 2952
    .line 2953
    .line 2954
    .line 2955
    .line 2956
    .line 2957
    .line 2958
    .line 2959
    .line 2960
    .line 2961
    .line 2962
    .line 2963
    .line 2964
    .line 2965
    .line 2966
    .line 2967
    .line 2968
    .line 2969
    .line 2970
    .line 2971
    .line 2972
    .line 2973
    .line 2974
    .line 2975
    .line 2976
    .line 2977
    .line 2978
    .line 2979
    .line 2980
    .line 2981
    .line 2982
    .line 2983
    .line 2984
    .line 2985
    .line 2986
    .line 2987
    .line 2988
    .line 2989
    .line 2990
    .line 2991
    .line 2992
    .line 2993
    .line 2994
    .line 2995
    .line 2996
    .line 2997
    .line 2998
    .line 2999
    .line 3000
    .line 3001
    .line 3002
    .line 3003
    .line 3004
    .line 3005
    .line 3006
    .line 3007
    .line 3008
    .line 3009
    .line 3010
    .line 3011
    .line 3012
    .line 3013
    .line 3014
    .line 3015
    .line 3016
    .line 3017
    .line 3018
    .line 3019
    .line 3020
    .line 3021
    .line 3022
    .line 3023
    .line 3024
    .line 3025
    .line 3026
    .line 3027
    .line 3028
    .line 3029
    .line 3030
    .line 3031
    .line 3032
    .line 3033
    .line 3034
    .line 3035
    .line 3036
    .line 3037
    .line 3038
    .line 3039
    .line 3040
    .line 3041
    .line 3042
    .line 3043
    .line 3044
    .line 3045
    .line 3046
    .line 3047
    .line 3048
    .line 3049
    .line 3050
    .line 3051
    .line 3052
    .line 3053
    .line 3054
    .line 3055
    .line 3056
    .line 3057
    .line 3058
    .line 3059
    .line 3060
    .line 3061
    .line 3062
    .line 3063
    .line 3064
    .line 3065
    .line 3066
    .line 3067
    .line 3068
    .line 3069
    .line 3070
    .line 3071
    .line 3072
    .line 3073
    .line 3074
    .line 3075
    .line 3076
    .line 3077
    .line 3078
    .line 3079
    .line 3080
    .line 3081
    .line 3082
    .line 3083
    .line 3084
    .line 3085
    .line 3086
    .line 3087
    .line 3088
    .line 3089
    .line 3090
    .line 3091
    .line 3092
    .line 3093
    .line 3094
    .line 3095
    .line 3096
    .line 3097
    .line 3098
    .line 3099
    .line 3100
    .line 3101
    .line 3102
    .line 3103
    .line 3104
    .line 3105
    .line 3106
    .line 3107
    .line 3108
    .line 3109
    .line 3110
    .line 3111
    .line 3112
.end method

.method public final declared-synchronized V(Ljava/lang/String;)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Landroid/content/ContentValues;

    .line 3
    .line 4
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 5
    .line 6
    .line 7
    const-string v1, "history"

    .line 8
    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 10
    .line 11
    .line 12
    move-result-wide v2

    .line 13
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lcom/anagh/openliquid/internal/X0;->c:Lcom/anagh/openliquid/internal/V0;

    .line 21
    .line 22
    const-string v2, "componentName = ?"

    .line 23
    .line 24
    filled-new-array {p1}, [Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {v1, v0, v2, p1}, Lr0/n;->j(Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    .line 31
    monitor-exit p0

    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    throw p1
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final declared-synchronized W(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;)V
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    move-object/from16 v8, p2

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-object v0, v1, Lcom/anagh/openliquid/internal/X0;->i:Landroid/content/pm/PackageManager;

    .line 9
    .line 10
    const/16 v2, 0x2000

    .line 11
    .line 12
    invoke-virtual {v0, v7, v2}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    iget-object v0, v1, Lcom/anagh/openliquid/internal/X0;->b:Lcom/anagh/openliquid/internal/compat/r;

    .line 17
    .line 18
    invoke-virtual {v0, v8}, Lcom/anagh/openliquid/internal/compat/r;->f(Lcom/anagh/openliquid/internal/compat/q;)J

    .line 19
    .line 20
    .line 21
    move-result-wide v5

    .line 22
    invoke-static {v5, v6}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v9

    .line 26
    new-instance v0, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v2, "/"

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v2, "."

    .line 43
    .line 44
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v10

    .line 51
    new-instance v11, Ljava/util/HashSet;

    .line 52
    .line 53
    invoke-direct {v11}, Ljava/util/HashSet;-><init>()V

    .line 54
    .line 55
    .line 56
    new-instance v12, Ljava/util/HashSet;

    .line 57
    .line 58
    invoke-direct {v12}, Ljava/util/HashSet;-><init>()V
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 59
    .line 60
    .line 61
    :try_start_1
    iget-object v0, v1, Lcom/anagh/openliquid/internal/X0;->c:Lcom/anagh/openliquid/internal/V0;

    .line 62
    .line 63
    const-string v3, "componentName"

    .line 64
    .line 65
    const-string v15, "customIcon"

    .line 66
    .line 67
    const-string v2, "iconName"

    .line 68
    .line 69
    const-string v13, "data1"

    .line 70
    .line 71
    filled-new-array {v3, v15, v2, v13}, [Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    const-string v3, "componentName LIKE ? AND profileId = ?"

    .line 76
    .line 77
    new-instance v13, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v13, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string v15, "/%"

    .line 86
    .line 87
    invoke-virtual {v13, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v13

    .line 94
    filled-new-array {v13, v9}, [Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v13

    .line 98
    invoke-virtual {v0, v3, v2, v13}, Lr0/n;->i(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 99
    .line 100
    .line 101
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    .line 102
    if-eqz v2, :cond_9

    .line 103
    .line 104
    :try_start_2
    const-string v0, "componentName"

    .line 105
    .line 106
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    const-string v3, "customIcon"

    .line 111
    .line 112
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    const-string v13, "iconName"

    .line 117
    .line 118
    invoke-interface {v2, v13}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 119
    .line 120
    .line 121
    move-result v13

    .line 122
    const-string v15, "data1"

    .line 123
    .line 124
    invoke-interface {v2, v15}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 125
    .line 126
    .line 127
    move-result v15
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 128
    const/16 v17, 0x0

    .line 129
    .line 130
    :goto_0
    :try_start_3
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 131
    .line 132
    .line 133
    move-result v18
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 134
    if-eqz v18, :cond_8

    .line 135
    .line 136
    if-ltz v0, :cond_0

    .line 137
    .line 138
    :try_start_4
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v18
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 142
    goto :goto_1

    .line 143
    :catchall_0
    move-exception v0

    .line 144
    goto/16 :goto_9

    .line 145
    .line 146
    :cond_0
    const/16 v18, 0x0

    .line 147
    .line 148
    :goto_1
    :try_start_5
    invoke-static/range {v18 .. v18}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 149
    .line 150
    .line 151
    move-result v19

    .line 152
    if-eqz v19, :cond_1

    .line 153
    .line 154
    move/from16 v20, v0

    .line 155
    .line 156
    move-object/from16 v21, v2

    .line 157
    .line 158
    goto :goto_5

    .line 159
    :cond_1
    move-object/from16 v14, v18

    .line 160
    .line 161
    invoke-virtual {v12, v14}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 162
    .line 163
    .line 164
    if-ltz v3, :cond_2

    .line 165
    .line 166
    :try_start_6
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 167
    .line 168
    .line 169
    move-result v19

    .line 170
    goto :goto_2

    .line 171
    :cond_2
    const/16 v19, 0x0

    .line 172
    .line 173
    :goto_2
    if-ltz v13, :cond_3

    .line 174
    .line 175
    invoke-interface {v2, v13}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v20

    .line 179
    move-object/from16 v25, v20

    .line 180
    .line 181
    move/from16 v20, v0

    .line 182
    .line 183
    move-object/from16 v0, v25

    .line 184
    .line 185
    goto :goto_3

    .line 186
    :cond_3
    move/from16 v20, v0

    .line 187
    .line 188
    const/4 v0, 0x0

    .line 189
    :goto_3
    if-ltz v15, :cond_4

    .line 190
    .line 191
    invoke-interface {v2, v15}, Landroid/database/Cursor;->getInt(I)I

    .line 192
    .line 193
    .line 194
    move-result v21
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 195
    move/from16 v25, v21

    .line 196
    .line 197
    move-object/from16 v21, v2

    .line 198
    .line 199
    move/from16 v2, v25

    .line 200
    .line 201
    goto :goto_4

    .line 202
    :cond_4
    move-object/from16 v21, v2

    .line 203
    .line 204
    const/4 v2, 0x0

    .line 205
    :goto_4
    :try_start_7
    invoke-virtual {v1, v2, v0}, Lcom/anagh/openliquid/internal/X0;->F(ILjava/lang/String;)Z

    .line 206
    .line 207
    .line 208
    move-result v2

    .line 209
    if-eqz v2, :cond_5

    .line 210
    .line 211
    invoke-virtual {v10, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    if-eqz v0, :cond_7

    .line 216
    .line 217
    move/from16 v0, v20

    .line 218
    .line 219
    move-object/from16 v2, v21

    .line 220
    .line 221
    const/16 v17, 0x1

    .line 222
    .line 223
    goto :goto_0

    .line 224
    :catchall_1
    move-exception v0

    .line 225
    move-object/from16 v2, v21

    .line 226
    .line 227
    goto :goto_9

    .line 228
    :cond_5
    if-gtz v19, :cond_6

    .line 229
    .line 230
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 231
    .line 232
    .line 233
    move-result v0

    .line 234
    if-nez v0, :cond_7

    .line 235
    .line 236
    :cond_6
    invoke-virtual {v11, v14}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 237
    .line 238
    .line 239
    :cond_7
    :goto_5
    move/from16 v0, v20

    .line 240
    .line 241
    move-object/from16 v2, v21

    .line 242
    .line 243
    goto :goto_0

    .line 244
    :catchall_2
    move-exception v0

    .line 245
    move-object/from16 v21, v2

    .line 246
    .line 247
    goto :goto_9

    .line 248
    :cond_8
    :goto_6
    move-object/from16 v21, v2

    .line 249
    .line 250
    goto :goto_8

    .line 251
    :catchall_3
    move-exception v0

    .line 252
    move-object/from16 v21, v2

    .line 253
    .line 254
    :goto_7
    const/16 v17, 0x0

    .line 255
    .line 256
    goto :goto_9

    .line 257
    :cond_9
    const/16 v17, 0x0

    .line 258
    .line 259
    goto :goto_6

    .line 260
    :goto_8
    if-eqz v21, :cond_a

    .line 261
    .line 262
    :try_start_8
    invoke-interface/range {v21 .. v21}, Landroid/database/Cursor;->close()V
    :try_end_8
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 263
    .line 264
    .line 265
    goto :goto_a

    .line 266
    :catchall_4
    move-exception v0

    .line 267
    goto/16 :goto_12

    .line 268
    .line 269
    :catchall_5
    move-exception v0

    .line 270
    const/4 v2, 0x0

    .line 271
    goto :goto_7

    .line 272
    :goto_9
    :try_start_9
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    .line 273
    .line 274
    .line 275
    if-eqz v2, :cond_a

    .line 276
    .line 277
    :try_start_a
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 278
    .line 279
    .line 280
    :cond_a
    :goto_a
    iget-object v0, v1, Lcom/anagh/openliquid/internal/X0;->j:Lcom/anagh/openliquid/internal/compat/j;

    .line 281
    .line 282
    invoke-virtual {v0, v7, v8}, Lcom/anagh/openliquid/internal/compat/j;->b(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;)Ljava/util/List;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    new-instance v13, Ljava/util/HashSet;

    .line 287
    .line 288
    if-eqz v0, :cond_b

    .line 289
    .line 290
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 291
    .line 292
    .line 293
    move-result v2

    .line 294
    goto :goto_b

    .line 295
    :cond_b
    const/4 v2, 0x0

    .line 296
    :goto_b
    invoke-direct {v13, v2}, Ljava/util/HashSet;-><init>(I)V

    .line 297
    .line 298
    .line 299
    new-instance v14, Ljava/util/ArrayList;

    .line 300
    .line 301
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 302
    .line 303
    .line 304
    new-instance v15, Ljava/util/ArrayList;

    .line 305
    .line 306
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 307
    .line 308
    .line 309
    new-instance v2, Ljava/util/ArrayList;

    .line 310
    .line 311
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 312
    .line 313
    .line 314
    if-eqz v0, :cond_13

    .line 315
    .line 316
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    :goto_c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 321
    .line 322
    .line 323
    move-result v3

    .line 324
    if-eqz v3, :cond_13

    .line 325
    .line 326
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v3

    .line 330
    check-cast v3, Lcom/anagh/openliquid/internal/compat/f;

    .line 331
    .line 332
    if-eqz v3, :cond_12

    .line 333
    .line 334
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/compat/f;->b()Landroid/content/ComponentName;

    .line 335
    .line 336
    .line 337
    move-result-object v16

    .line 338
    if-nez v16, :cond_c

    .line 339
    .line 340
    goto :goto_c

    .line 341
    :cond_c
    move-object/from16 v16, v0

    .line 342
    .line 343
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/compat/f;->b()Landroid/content/ComponentName;

    .line 344
    .line 345
    .line 346
    move-result-object v0

    .line 347
    move-object/from16 v19, v10

    .line 348
    .line 349
    invoke-virtual {v0}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v10

    .line 353
    invoke-virtual {v13, v10}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 354
    .line 355
    .line 356
    invoke-virtual {v11, v10}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 357
    .line 358
    .line 359
    move-result v20

    .line 360
    if-eqz v20, :cond_10

    .line 361
    .line 362
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/X0;->l(Landroid/content/ComponentName;)Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v20

    .line 366
    if-eqz v20, :cond_d

    .line 367
    .line 368
    :goto_d
    move-object/from16 v3, v20

    .line 369
    .line 370
    move-object/from16 v20, v2

    .line 371
    .line 372
    goto :goto_e

    .line 373
    :cond_d
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/compat/f;->e()Ljava/lang/CharSequence;

    .line 374
    .line 375
    .line 376
    move-result-object v20

    .line 377
    goto :goto_d

    .line 378
    :goto_e
    new-instance v2, Landroid/content/ContentValues;

    .line 379
    .line 380
    invoke-direct {v2}, Landroid/content/ContentValues;-><init>()V

    .line 381
    .line 382
    .line 383
    move-wide/from16 v21, v5

    .line 384
    .line 385
    const-string v5, "lastUpdated"

    .line 386
    .line 387
    move-object/from16 v23, v11

    .line 388
    .line 389
    move-object/from16 v24, v12

    .line 390
    .line 391
    iget-wide v11, v4, Landroid/content/pm/PackageInfo;->lastUpdateTime:J

    .line 392
    .line 393
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 394
    .line 395
    .line 396
    move-result-object v6

    .line 397
    invoke-virtual {v2, v5, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 398
    .line 399
    .line 400
    const-string v5, "version"

    .line 401
    .line 402
    iget v6, v4, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 403
    .line 404
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 405
    .line 406
    .line 407
    move-result-object v6

    .line 408
    invoke-virtual {v2, v5, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 409
    .line 410
    .line 411
    const-string v5, "system_state"

    .line 412
    .line 413
    iget-object v6, v1, Lcom/anagh/openliquid/internal/X0;->s:Ljava/lang/String;

    .line 414
    .line 415
    invoke-virtual {v2, v5, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 416
    .line 417
    .line 418
    if-eqz v3, :cond_e

    .line 419
    .line 420
    const-string v5, "label"

    .line 421
    .line 422
    invoke-interface {v3}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 423
    .line 424
    .line 425
    move-result-object v6

    .line 426
    invoke-virtual {v2, v5, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 427
    .line 428
    .line 429
    :cond_e
    iget-object v5, v1, Lcom/anagh/openliquid/internal/X0;->c:Lcom/anagh/openliquid/internal/V0;

    .line 430
    .line 431
    const-string v6, "componentName = ? AND profileId = ?"

    .line 432
    .line 433
    filled-new-array {v10, v9}, [Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object v10

    .line 437
    invoke-virtual {v5, v2, v6, v10}, Lr0/n;->j(Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 438
    .line 439
    .line 440
    iget-object v2, v1, Lcom/anagh/openliquid/internal/X0;->l:Ljava/util/HashMap;

    .line 441
    .line 442
    new-instance v5, Lw3/m;

    .line 443
    .line 444
    invoke-direct {v5, v0, v8}, Lw3/m;-><init>(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 445
    .line 446
    .line 447
    invoke-virtual {v2, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 448
    .line 449
    .line 450
    move-result-object v0

    .line 451
    check-cast v0, Lcom/anagh/openliquid/internal/T0;

    .line 452
    .line 453
    if-eqz v0, :cond_f

    .line 454
    .line 455
    if-eqz v3, :cond_f

    .line 456
    .line 457
    iput-object v3, v0, Lcom/anagh/openliquid/internal/T0;->d:Ljava/lang/CharSequence;

    .line 458
    .line 459
    iget-object v2, v1, Lcom/anagh/openliquid/internal/X0;->b:Lcom/anagh/openliquid/internal/compat/r;

    .line 460
    .line 461
    invoke-virtual {v2, v3, v8}, Lcom/anagh/openliquid/internal/compat/r;->b(Ljava/lang/CharSequence;Lcom/anagh/openliquid/internal/compat/q;)Ljava/lang/CharSequence;

    .line 462
    .line 463
    .line 464
    move-result-object v2

    .line 465
    iput-object v2, v0, Lcom/anagh/openliquid/internal/T0;->e:Ljava/lang/CharSequence;

    .line 466
    .line 467
    :cond_f
    move-object/from16 v0, v20

    .line 468
    .line 469
    move-wide/from16 v5, v21

    .line 470
    .line 471
    const/4 v11, 0x1

    .line 472
    const/4 v12, 0x0

    .line 473
    goto :goto_f

    .line 474
    :cond_10
    move-object/from16 v20, v2

    .line 475
    .line 476
    move-wide/from16 v21, v5

    .line 477
    .line 478
    move-object/from16 v23, v11

    .line 479
    .line 480
    move-object/from16 v24, v12

    .line 481
    .line 482
    iget-object v2, v1, Lcom/anagh/openliquid/internal/X0;->l:Ljava/util/HashMap;

    .line 483
    .line 484
    new-instance v5, Lw3/m;

    .line 485
    .line 486
    invoke-direct {v5, v0, v8}, Lw3/m;-><init>(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 487
    .line 488
    .line 489
    invoke-virtual {v2, v5}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    iget-object v2, v1, Lcom/anagh/openliquid/internal/X0;->e:Ljava/util/HashMap;

    .line 493
    .line 494
    invoke-virtual {v2, v7}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 495
    .line 496
    .line 497
    const/4 v11, 0x1

    .line 498
    const/4 v12, 0x0

    .line 499
    invoke-virtual {v1, v3, v11, v12}, Lcom/anagh/openliquid/internal/X0;->T(Lcom/anagh/openliquid/internal/compat/f;ZLcom/google/android/gms/internal/ads/Im;)Landroid/content/ContentValues;

    .line 500
    .line 501
    .line 502
    move-result-object v2

    .line 503
    const-string v3, "label"

    .line 504
    .line 505
    invoke-virtual {v2, v3}, Landroid/content/ContentValues;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    move-result-object v3

    .line 509
    if-eqz v3, :cond_11

    .line 510
    .line 511
    move-object v3, v0

    .line 512
    move-object/from16 v0, v20

    .line 513
    .line 514
    move-wide/from16 v5, v21

    .line 515
    .line 516
    invoke-virtual/range {v1 .. v6}, Lcom/anagh/openliquid/internal/X0;->L(Landroid/content/ContentValues;Landroid/content/ComponentName;Landroid/content/pm/PackageInfo;J)V

    .line 517
    .line 518
    .line 519
    invoke-virtual {v14, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 520
    .line 521
    .line 522
    invoke-static {}, Lcom/anagh/openliquid/internal/X0;->g()Landroid/content/ContentValues;

    .line 523
    .line 524
    .line 525
    move-result-object v2

    .line 526
    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 527
    .line 528
    .line 529
    filled-new-array {v10, v9}, [Ljava/lang/String;

    .line 530
    .line 531
    .line 532
    move-result-object v2

    .line 533
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 534
    .line 535
    .line 536
    goto :goto_f

    .line 537
    :cond_11
    move-object/from16 v0, v20

    .line 538
    .line 539
    move-wide/from16 v5, v21

    .line 540
    .line 541
    :goto_f
    move-object v2, v0

    .line 542
    move-object/from16 v0, v16

    .line 543
    .line 544
    move-object/from16 v10, v19

    .line 545
    .line 546
    move-object/from16 v11, v23

    .line 547
    .line 548
    move-object/from16 v12, v24

    .line 549
    .line 550
    goto/16 :goto_c

    .line 551
    .line 552
    :cond_12
    move-object/from16 v24, v12

    .line 553
    .line 554
    goto/16 :goto_c

    .line 555
    .line 556
    :cond_13
    move-object v0, v2

    .line 557
    move-object/from16 v19, v10

    .line 558
    .line 559
    move-object/from16 v24, v12

    .line 560
    .line 561
    invoke-virtual {v14}, Ljava/util/ArrayList;->isEmpty()Z

    .line 562
    .line 563
    .line 564
    move-result v2

    .line 565
    if-nez v2, :cond_14

    .line 566
    .line 567
    iget-object v2, v1, Lcom/anagh/openliquid/internal/X0;->c:Lcom/anagh/openliquid/internal/V0;

    .line 568
    .line 569
    invoke-virtual {v2, v14, v15, v0}, Lr0/n;->l(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 570
    .line 571
    .line 572
    :cond_14
    move-object/from16 v2, v19

    .line 573
    .line 574
    move-object/from16 v3, v24

    .line 575
    .line 576
    invoke-virtual {v3, v2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 577
    .line 578
    .line 579
    move-result v0

    .line 580
    if-eqz v0, :cond_16

    .line 581
    .line 582
    iget-object v0, v1, Lcom/anagh/openliquid/internal/X0;->l:Ljava/util/HashMap;

    .line 583
    .line 584
    invoke-static/range {p1 .. p2}, Lcom/anagh/openliquid/internal/X0;->x(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;)Lw3/m;

    .line 585
    .line 586
    .line 587
    move-result-object v5

    .line 588
    invoke-virtual {v0, v5}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 589
    .line 590
    .line 591
    new-instance v0, Landroid/content/ContentValues;

    .line 592
    .line 593
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 594
    .line 595
    .line 596
    if-eqz v17, :cond_15

    .line 597
    .line 598
    invoke-static {v0}, Lcom/anagh/openliquid/internal/X0;->M(Landroid/content/ContentValues;)V

    .line 599
    .line 600
    .line 601
    goto :goto_10

    .line 602
    :cond_15
    const-string v5, "lastUpdated"

    .line 603
    .line 604
    iget-wide v6, v4, Landroid/content/pm/PackageInfo;->lastUpdateTime:J

    .line 605
    .line 606
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 607
    .line 608
    .line 609
    move-result-object v6

    .line 610
    invoke-virtual {v0, v5, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 611
    .line 612
    .line 613
    const-string v5, "version"

    .line 614
    .line 615
    iget v4, v4, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 616
    .line 617
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 618
    .line 619
    .line 620
    move-result-object v4

    .line 621
    invoke-virtual {v0, v5, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 622
    .line 623
    .line 624
    const-string v4, "system_state"

    .line 625
    .line 626
    iget-object v5, v1, Lcom/anagh/openliquid/internal/X0;->s:Ljava/lang/String;

    .line 627
    .line 628
    invoke-virtual {v0, v4, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 629
    .line 630
    .line 631
    :goto_10
    iget-object v4, v1, Lcom/anagh/openliquid/internal/X0;->c:Lcom/anagh/openliquid/internal/V0;

    .line 632
    .line 633
    const-string v5, "componentName = ? AND profileId = ?"

    .line 634
    .line 635
    filled-new-array {v2, v9}, [Ljava/lang/String;

    .line 636
    .line 637
    .line 638
    move-result-object v2

    .line 639
    invoke-virtual {v4, v0, v5, v2}, Lr0/n;->j(Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 640
    .line 641
    .line 642
    :cond_16
    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 643
    .line 644
    .line 645
    move-result-object v0

    .line 646
    :cond_17
    :goto_11
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 647
    .line 648
    .line 649
    move-result v2

    .line 650
    if-eqz v2, :cond_19

    .line 651
    .line 652
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 653
    .line 654
    .line 655
    move-result-object v2

    .line 656
    check-cast v2, Ljava/lang/String;

    .line 657
    .line 658
    const-string v3, "."

    .line 659
    .line 660
    invoke-virtual {v2, v3}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 661
    .line 662
    .line 663
    move-result v3

    .line 664
    if-nez v3, :cond_17

    .line 665
    .line 666
    invoke-virtual {v13, v2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 667
    .line 668
    .line 669
    move-result v3

    .line 670
    if-nez v3, :cond_17

    .line 671
    .line 672
    invoke-virtual {v1, v2, v8}, Lcom/anagh/openliquid/internal/X0;->Q(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 673
    .line 674
    .line 675
    iget-object v3, v1, Lcom/anagh/openliquid/internal/X0;->c:Lcom/anagh/openliquid/internal/V0;

    .line 676
    .line 677
    const-string v4, "componentName = ? AND profileId = ?"

    .line 678
    .line 679
    filled-new-array {v2, v9}, [Ljava/lang/String;

    .line 680
    .line 681
    .line 682
    move-result-object v2

    .line 683
    invoke-virtual {v3, v4, v2}, Lr0/n;->b(Ljava/lang/String;[Ljava/lang/String;)V

    .line 684
    .line 685
    .line 686
    goto :goto_11

    .line 687
    :catchall_6
    move-exception v0

    .line 688
    if-eqz v2, :cond_18

    .line 689
    .line 690
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 691
    .line 692
    .line 693
    :cond_18
    throw v0
    :try_end_a
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_a .. :try_end_a} :catch_0
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 694
    :goto_12
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 695
    throw v0

    .line 696
    :catch_0
    :cond_19
    monitor-exit p0

    .line 697
    return-void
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

.method public final X()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->h:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/j;->d(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    sget v0, Lcom/anagh/openliquid/internal/ioslauncher/j;->d:I

    .line 7
    .line 8
    const/16 v1, 0x2d

    .line 9
    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Ljava/util/Locale;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/anagh/openliquid/internal/X0;->s:Ljava/lang/String;

    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v2}, Ljava/util/Locale;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v2, "_p"

    .line 40
    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iput-object v0, p0, Lcom/anagh/openliquid/internal/X0;->s:Ljava/lang/String;

    .line 52
    .line 53
    return-void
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

.method public final declared-synchronized a(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;I)V
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->k:Landroid/content/SharedPreferences;

    .line 3
    .line 4
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-interface {v0, p1, p3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 9
    .line 10
    .line 11
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    :try_start_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    :goto_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->b:Lcom/anagh/openliquid/internal/compat/r;

    .line 20
    .line 21
    invoke-virtual {v0, p2}, Lcom/anagh/openliquid/internal/compat/r;->f(Lcom/anagh/openliquid/internal/compat/q;)J

    .line 22
    .line 23
    .line 24
    move-result-wide v5

    .line 25
    new-instance v0, Landroid/content/ContentValues;

    .line 26
    .line 27
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v1, "data2"

    .line 31
    .line 32
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    invoke-virtual {v0, v1, p3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 37
    .line 38
    .line 39
    iget-object p3, p0, Lcom/anagh/openliquid/internal/X0;->c:Lcom/anagh/openliquid/internal/V0;

    .line 40
    .line 41
    const-string v1, "componentName = ? AND profileId = ?"

    .line 42
    .line 43
    invoke-static {v5, v6}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    filled-new-array {p1, v2}, [Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {p3, v0, v1, v2}, Lr0/n;->j(Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    move-result p3

    .line 55
    if-gtz p3, :cond_0

    .line 56
    .line 57
    invoke-static {p1}, Landroid/content/ComponentName;->unflattenFromString(Ljava/lang/String;)Landroid/content/ComponentName;

    .line 58
    .line 59
    .line 60
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 61
    if-eqz v2, :cond_0

    .line 62
    .line 63
    move-object v1, p0

    .line 64
    move-object v3, p1

    .line 65
    move-object v4, p2

    .line 66
    :try_start_2
    invoke-virtual/range {v1 .. v6}, Lcom/anagh/openliquid/internal/X0;->h(Landroid/content/ComponentName;Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;J)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 67
    .line 68
    .line 69
    goto :goto_3

    .line 70
    :catchall_1
    move-exception v0

    .line 71
    :goto_1
    move-object p1, v0

    .line 72
    goto :goto_2

    .line 73
    :cond_0
    move-object v1, p0

    .line 74
    goto :goto_3

    .line 75
    :catchall_2
    move-exception v0

    .line 76
    move-object v1, p0

    .line 77
    goto :goto_1

    .line 78
    :goto_2
    :try_start_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 79
    .line 80
    .line 81
    :goto_3
    monitor-exit p0

    .line 82
    return-void

    .line 83
    :catchall_3
    move-exception v0

    .line 84
    move-object p1, v0

    .line 85
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 86
    throw p1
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

.method public final declared-synchronized b(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;Ljava/lang/String;)V
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "custom_label_"
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 3
    .line 4
    :try_start_1
    iget-object v1, p0, Lcom/anagh/openliquid/internal/X0;->k:Landroid/content/SharedPreferences;

    .line 5
    .line 6
    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    new-instance v2, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v1, v0, p3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 23
    .line 24
    .line 25
    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception v0

    .line 30
    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->b:Lcom/anagh/openliquid/internal/compat/r;

    .line 34
    .line 35
    invoke-virtual {v0, p2}, Lcom/anagh/openliquid/internal/compat/r;->f(Lcom/anagh/openliquid/internal/compat/q;)J

    .line 36
    .line 37
    .line 38
    move-result-wide v5

    .line 39
    new-instance v0, Landroid/content/ContentValues;

    .line 40
    .line 41
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string v1, "label"

    .line 45
    .line 46
    invoke-virtual {v0, v1, p3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget-object v1, p0, Lcom/anagh/openliquid/internal/X0;->c:Lcom/anagh/openliquid/internal/V0;

    .line 50
    .line 51
    const-string v2, "componentName = ? AND profileId = ?"

    .line 52
    .line 53
    invoke-static {v5, v6}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    filled-new-array {p1, v3}, [Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-virtual {v1, v0, v2, v3}, Lr0/n;->j(Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    invoke-static {p1}, Landroid/content/ComponentName;->unflattenFromString(Ljava/lang/String;)Landroid/content/ComponentName;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    if-eqz v2, :cond_1

    .line 70
    .line 71
    iget-object v1, p0, Lcom/anagh/openliquid/internal/X0;->l:Ljava/util/HashMap;

    .line 72
    .line 73
    new-instance v3, Lw3/m;

    .line 74
    .line 75
    invoke-direct {v3, v2, p2}, Lw3/m;-><init>(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    check-cast v1, Lcom/anagh/openliquid/internal/T0;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 83
    .line 84
    if-eqz v1, :cond_0

    .line 85
    .line 86
    :try_start_3
    iput-object p3, v1, Lcom/anagh/openliquid/internal/T0;->d:Ljava/lang/CharSequence;

    .line 87
    .line 88
    iget-object v3, p0, Lcom/anagh/openliquid/internal/X0;->b:Lcom/anagh/openliquid/internal/compat/r;

    .line 89
    .line 90
    invoke-virtual {v3, p3, p2}, Lcom/anagh/openliquid/internal/compat/r;->b(Ljava/lang/CharSequence;Lcom/anagh/openliquid/internal/compat/q;)Ljava/lang/CharSequence;

    .line 91
    .line 92
    .line 93
    move-result-object p3

    .line 94
    iput-object p3, v1, Lcom/anagh/openliquid/internal/T0;->e:Ljava/lang/CharSequence;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :catchall_1
    move-exception v0

    .line 98
    move-object p1, v0

    .line 99
    move-object v1, p0

    .line 100
    goto :goto_3

    .line 101
    :cond_0
    :goto_1
    if-gtz v0, :cond_1

    .line 102
    .line 103
    move-object v1, p0

    .line 104
    move-object v3, p1

    .line 105
    move-object v4, p2

    .line 106
    :try_start_4
    invoke-virtual/range {v1 .. v6}, Lcom/anagh/openliquid/internal/X0;->h(Landroid/content/ComponentName;Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;J)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 107
    .line 108
    .line 109
    goto :goto_4

    .line 110
    :catchall_2
    move-exception v0

    .line 111
    :goto_2
    move-object p1, v0

    .line 112
    goto :goto_3

    .line 113
    :cond_1
    move-object v1, p0

    .line 114
    goto :goto_4

    .line 115
    :catchall_3
    move-exception v0

    .line 116
    move-object v1, p0

    .line 117
    goto :goto_2

    .line 118
    :goto_3
    :try_start_5
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 119
    .line 120
    .line 121
    :goto_4
    monitor-exit p0

    .line 122
    return-void

    .line 123
    :catchall_4
    move-exception v0

    .line 124
    move-object p1, v0

    .line 125
    :try_start_6
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 126
    throw p1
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

.method public final c(Landroid/content/ContentValues;Landroid/content/ComponentName;Landroid/content/pm/PackageInfo;J)V
    .locals 1

    .line 1
    const-string v0, "label"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/content/ContentValues;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual/range {p0 .. p5}, Lcom/anagh/openliquid/internal/X0;->L(Landroid/content/ContentValues;Landroid/content/ComponentName;Landroid/content/pm/PackageInfo;J)V

    .line 10
    .line 11
    .line 12
    move-object p3, p2

    .line 13
    move-object p2, p1

    .line 14
    move-object p1, p0

    .line 15
    invoke-static {}, Lcom/anagh/openliquid/internal/X0;->g()Landroid/content/ContentValues;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p3}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    invoke-static {p4, p5}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p4

    .line 27
    filled-new-array {p3, p4}, [Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p3

    .line 31
    iget-object p4, p1, Lcom/anagh/openliquid/internal/X0;->c:Lcom/anagh/openliquid/internal/V0;

    .line 32
    .line 33
    invoke-virtual {p4, p2, v0, p3}, Lr0/n;->k(Landroid/content/ContentValues;Landroid/content/ContentValues;[Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    move-object p1, p0

    .line 38
    return-void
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
.end method

.method public final d(Lcom/anagh/openliquid/internal/compat/f;Landroid/content/pm/PackageInfo;JILjava/lang/String;I)V
    .locals 14

    .line 1
    move/from16 v1, p5

    .line 2
    .line 3
    move/from16 v2, p7

    .line 4
    .line 5
    new-instance v3, Lw3/m;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/compat/f;->b()Landroid/content/ComponentName;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/compat/f;->f()Lcom/anagh/openliquid/internal/compat/q;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    invoke-direct {v3, v4, v5}, Lw3/m;-><init>(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 16
    .line 17
    .line 18
    const/4 v5, 0x1

    .line 19
    const/4 v6, 0x0

    .line 20
    const/4 v7, -0x1

    .line 21
    if-eq v2, v7, :cond_1

    .line 22
    .line 23
    if-ne v2, v5, :cond_0

    .line 24
    .line 25
    if-ne v1, v7, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v10, v1

    .line 29
    move v8, v2

    .line 30
    const/4 v9, 0x0

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    :goto_0
    const/4 v8, -0x1

    .line 33
    const/4 v9, 0x1

    .line 34
    const/4 v10, -0x1

    .line 35
    :goto_1
    iget-object v11, p0, Lcom/anagh/openliquid/internal/X0;->l:Ljava/util/HashMap;

    .line 36
    .line 37
    new-instance v12, Lcom/anagh/openliquid/internal/T0;

    .line 38
    .line 39
    invoke-direct {v12}, Lcom/anagh/openliquid/internal/T0;-><init>()V

    .line 40
    .line 41
    .line 42
    iget-object v13, p0, Lcom/anagh/openliquid/internal/X0;->h:Landroid/content/Context;

    .line 43
    .line 44
    if-ne v8, v7, :cond_2

    .line 45
    .line 46
    invoke-virtual/range {p0 .. p1}, Lcom/anagh/openliquid/internal/X0;->H(Lcom/anagh/openliquid/internal/compat/f;)Landroid/graphics/drawable/Drawable;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/compat/f;->f()Lcom/anagh/openliquid/internal/compat/q;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-static {v1, v2, v13}, Lcom/anagh/openliquid/internal/f3;->j(Landroid/graphics/drawable/Drawable;Lcom/anagh/openliquid/internal/compat/q;Landroid/content/Context;)Landroid/graphics/Bitmap;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    iput-object v2, v12, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 59
    .line 60
    move v5, v9

    .line 61
    goto :goto_4

    .line 62
    :cond_2
    const/4 v7, 0x0

    .line 63
    if-ne v2, v5, :cond_5

    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/compat/f;->e()Ljava/lang/CharSequence;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/compat/f;->a()Landroid/content/pm/ApplicationInfo;

    .line 74
    .line 75
    .line 76
    move-result-object v9

    .line 77
    invoke-virtual {p0, v3, v1, v2, v9}, Lcom/anagh/openliquid/internal/X0;->v(Lw3/m;ILjava/lang/String;Landroid/content/pm/ApplicationInfo;)I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-gtz v1, :cond_3

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_3
    :try_start_0
    invoke-virtual {v13, v1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 85
    .line 86
    .line 87
    move-result-object v7

    .line 88
    goto :goto_2

    .line 89
    :catchall_0
    nop

    .line 90
    :cond_4
    :goto_2
    move-object v1, v7

    .line 91
    goto :goto_3

    .line 92
    :cond_5
    const/4 v1, 0x2

    .line 93
    if-ne v2, v1, :cond_4

    .line 94
    .line 95
    invoke-static/range {p6 .. p6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-eqz v1, :cond_6

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_6
    invoke-static/range {p6 .. p6}, Landroid/graphics/drawable/Drawable;->createFromPath(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;

    .line 103
    .line 104
    .line 105
    move-result-object v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 106
    goto :goto_2

    .line 107
    :goto_3
    if-eqz v1, :cond_7

    .line 108
    .line 109
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/compat/f;->f()Lcom/anagh/openliquid/internal/compat/q;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-static {v1, v2, v13}, Lcom/anagh/openliquid/internal/f3;->j(Landroid/graphics/drawable/Drawable;Lcom/anagh/openliquid/internal/compat/q;Landroid/content/Context;)Landroid/graphics/Bitmap;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    iput-object v2, v12, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 118
    .line 119
    goto :goto_4

    .line 120
    :cond_7
    invoke-virtual/range {p0 .. p1}, Lcom/anagh/openliquid/internal/X0;->H(Lcom/anagh/openliquid/internal/compat/f;)Landroid/graphics/drawable/Drawable;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/compat/f;->f()Lcom/anagh/openliquid/internal/compat/q;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-static {v1, v2, v13}, Lcom/anagh/openliquid/internal/f3;->j(Landroid/graphics/drawable/Drawable;Lcom/anagh/openliquid/internal/compat/q;Landroid/content/Context;)Landroid/graphics/Bitmap;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    iput-object v2, v12, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 133
    .line 134
    const/4 v5, 0x0

    .line 135
    :goto_4
    invoke-virtual {p0, v12, v1, v4}, Lcom/anagh/openliquid/internal/X0;->i(Lcom/anagh/openliquid/internal/T0;Landroid/graphics/drawable/Drawable;Landroid/content/ComponentName;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p0, v4}, Lcom/anagh/openliquid/internal/X0;->l(Landroid/content/ComponentName;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    if-eqz v1, :cond_8

    .line 143
    .line 144
    goto :goto_5

    .line 145
    :cond_8
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/compat/f;->e()Ljava/lang/CharSequence;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    :goto_5
    iput-object v1, v12, Lcom/anagh/openliquid/internal/T0;->d:Ljava/lang/CharSequence;

    .line 150
    .line 151
    iget-object v2, p0, Lcom/anagh/openliquid/internal/X0;->b:Lcom/anagh/openliquid/internal/compat/r;

    .line 152
    .line 153
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/compat/f;->f()Lcom/anagh/openliquid/internal/compat/q;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    invoke-virtual {v2, v1, v3}, Lcom/anagh/openliquid/internal/compat/r;->b(Ljava/lang/CharSequence;Lcom/anagh/openliquid/internal/compat/q;)Ljava/lang/CharSequence;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    iput-object v1, v12, Lcom/anagh/openliquid/internal/T0;->e:Ljava/lang/CharSequence;

    .line 162
    .line 163
    new-instance v1, Lw3/m;

    .line 164
    .line 165
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/compat/f;->b()Landroid/content/ComponentName;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/compat/f;->f()Lcom/anagh/openliquid/internal/compat/q;

    .line 170
    .line 171
    .line 172
    move-result-object v3

    .line 173
    invoke-direct {v1, v2, v3}, Lw3/m;-><init>(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v11, v1, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    iget-object v1, v12, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 180
    .line 181
    iget-object v2, v12, Lcom/anagh/openliquid/internal/T0;->d:Ljava/lang/CharSequence;

    .line 182
    .line 183
    invoke-interface {v2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    move v7, v8

    .line 188
    iget v8, v12, Lcom/anagh/openliquid/internal/T0;->b:I

    .line 189
    .line 190
    iget-object v9, v12, Lcom/anagh/openliquid/internal/T0;->c:Landroid/graphics/Bitmap;

    .line 191
    .line 192
    iget v3, p0, Lcom/anagh/openliquid/internal/X0;->n:I

    .line 193
    .line 194
    move-object v0, p0

    .line 195
    move-object/from16 v6, p6

    .line 196
    .line 197
    move v4, v5

    .line 198
    move v5, v10

    .line 199
    invoke-virtual/range {v0 .. v9}, Lcom/anagh/openliquid/internal/X0;->I(Landroid/graphics/Bitmap;Ljava/lang/String;IIILjava/lang/String;IILandroid/graphics/Bitmap;)Landroid/content/ContentValues;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/compat/f;->b()Landroid/content/ComponentName;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    move-object v0, p0

    .line 208
    move-object/from16 v3, p2

    .line 209
    .line 210
    move-wide/from16 v4, p3

    .line 211
    .line 212
    invoke-virtual/range {v0 .. v5}, Lcom/anagh/openliquid/internal/X0;->c(Landroid/content/ContentValues;Landroid/content/ComponentName;Landroid/content/pm/PackageInfo;J)V

    .line 213
    .line 214
    .line 215
    return-void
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
.end method

.method public final e(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/f;Lcom/anagh/openliquid/internal/compat/q;ZZ)Lcom/anagh/openliquid/internal/T0;
    .locals 9

    .line 1
    new-instance v0, Lw3/m;

    .line 2
    .line 3
    invoke-direct {v0, p1, p3}, Lw3/m;-><init>(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/anagh/openliquid/internal/X0;->l:Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    check-cast v2, Lcom/anagh/openliquid/internal/T0;

    .line 13
    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    iget-boolean v3, v2, Lcom/anagh/openliquid/internal/T0;->f:Z

    .line 17
    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    if-nez p5, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-object v2

    .line 24
    :cond_1
    :goto_0
    new-instance v2, Lcom/anagh/openliquid/internal/T0;

    .line 25
    .line 26
    invoke-direct {v2}, Lcom/anagh/openliquid/internal/T0;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, v2, p5}, Lcom/anagh/openliquid/internal/X0;->J(Lw3/m;Lcom/anagh/openliquid/internal/T0;Z)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_c

    .line 37
    .line 38
    if-eqz p2, :cond_a

    .line 39
    .line 40
    const/4 p4, 0x0

    .line 41
    if-nez p5, :cond_2

    .line 42
    .line 43
    iget-object v1, v2, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    move-object v1, p4

    .line 47
    :goto_1
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/X0;->k(Lw3/m;)Lcom/google/android/gms/internal/ads/Im;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    :try_start_0
    iget v4, v3, Lcom/google/android/gms/internal/ads/Im;->b:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    .line 53
    const/4 v5, -0x1

    .line 54
    iget-object v6, p0, Lcom/anagh/openliquid/internal/X0;->h:Landroid/content/Context;

    .line 55
    .line 56
    if-ne v4, v5, :cond_3

    .line 57
    .line 58
    :try_start_1
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/X0;->H(Lcom/anagh/openliquid/internal/compat/f;)Landroid/graphics/drawable/Drawable;

    .line 59
    .line 60
    .line 61
    move-result-object p4

    .line 62
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/compat/f;->f()Lcom/anagh/openliquid/internal/compat/q;

    .line 63
    .line 64
    .line 65
    move-result-object p5

    .line 66
    invoke-static {p4, p5, v6}, Lcom/anagh/openliquid/internal/f3;->j(Landroid/graphics/drawable/Drawable;Lcom/anagh/openliquid/internal/compat/q;Landroid/content/Context;)Landroid/graphics/Bitmap;

    .line 67
    .line 68
    .line 69
    move-result-object p5

    .line 70
    iput-object p5, v2, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 71
    .line 72
    goto :goto_4

    .line 73
    :catchall_0
    move-exception p4

    .line 74
    goto :goto_5

    .line 75
    :cond_3
    const/4 v5, 0x1

    .line 76
    if-ne v4, v5, :cond_4

    .line 77
    .line 78
    iget v4, v3, Lcom/google/android/gms/internal/ads/Im;->a:I

    .line 79
    .line 80
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/compat/f;->e()Ljava/lang/CharSequence;

    .line 81
    .line 82
    .line 83
    move-result-object v7

    .line 84
    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v7

    .line 88
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/compat/f;->a()Landroid/content/pm/ApplicationInfo;

    .line 89
    .line 90
    .line 91
    move-result-object v8

    .line 92
    invoke-virtual {p0, v0, v4, v7, v8}, Lcom/anagh/openliquid/internal/X0;->v(Lw3/m;ILjava/lang/String;Landroid/content/pm/ApplicationInfo;)I

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    iput v4, v3, Lcom/google/android/gms/internal/ads/Im;->a:I

    .line 97
    .line 98
    :cond_4
    invoke-virtual {p0, v3}, Lcom/anagh/openliquid/internal/X0;->n(Lcom/google/android/gms/internal/ads/Im;)Landroid/graphics/drawable/Drawable;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    if-eqz v4, :cond_5

    .line 103
    .line 104
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/compat/f;->f()Lcom/anagh/openliquid/internal/compat/q;

    .line 105
    .line 106
    .line 107
    move-result-object p4

    .line 108
    invoke-static {v4, p4, v6}, Lcom/anagh/openliquid/internal/f3;->j(Landroid/graphics/drawable/Drawable;Lcom/anagh/openliquid/internal/compat/q;Landroid/content/Context;)Landroid/graphics/Bitmap;

    .line 109
    .line 110
    .line 111
    move-result-object p4

    .line 112
    iput-object p4, v2, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 113
    .line 114
    move-object p4, v4

    .line 115
    goto :goto_4

    .line 116
    :cond_5
    if-eqz v1, :cond_6

    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_6
    if-eqz p5, :cond_7

    .line 120
    .line 121
    iget p5, v3, Lcom/google/android/gms/internal/ads/Im;->c:I

    .line 122
    .line 123
    if-lez p5, :cond_7

    .line 124
    .line 125
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/X0;->j(Lw3/m;)Landroid/graphics/Bitmap;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    goto :goto_2

    .line 130
    :cond_7
    move-object v1, p4

    .line 131
    :goto_2
    if-eqz v1, :cond_9

    .line 132
    .line 133
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 134
    .line 135
    .line 136
    move-result p5

    .line 137
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->c:Lcom/anagh/openliquid/internal/V0;

    .line 138
    .line 139
    iget v0, v0, Lcom/anagh/openliquid/internal/V0;->d:I

    .line 140
    .line 141
    if-ne p5, v0, :cond_8

    .line 142
    .line 143
    goto :goto_3

    .line 144
    :cond_8
    invoke-static {v1, v0, v0, v5}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    :goto_3
    iput-object v1, v2, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 149
    .line 150
    goto :goto_4

    .line 151
    :cond_9
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/X0;->H(Lcom/anagh/openliquid/internal/compat/f;)Landroid/graphics/drawable/Drawable;

    .line 152
    .line 153
    .line 154
    move-result-object p4

    .line 155
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/compat/f;->f()Lcom/anagh/openliquid/internal/compat/q;

    .line 156
    .line 157
    .line 158
    move-result-object p5

    .line 159
    invoke-static {p4, p5, v6}, Lcom/anagh/openliquid/internal/f3;->j(Landroid/graphics/drawable/Drawable;Lcom/anagh/openliquid/internal/compat/q;Landroid/content/Context;)Landroid/graphics/Bitmap;

    .line 160
    .line 161
    .line 162
    move-result-object p5

    .line 163
    iput-object p5, v2, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 164
    .line 165
    :goto_4
    if-eqz p4, :cond_c

    .line 166
    .line 167
    invoke-virtual {p0, v2, p4, p1}, Lcom/anagh/openliquid/internal/X0;->i(Lcom/anagh/openliquid/internal/T0;Landroid/graphics/drawable/Drawable;Landroid/content/ComponentName;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 168
    .line 169
    .line 170
    goto :goto_6

    .line 171
    :goto_5
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    invoke-virtual {p4}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    invoke-virtual {p0, p3}, Lcom/anagh/openliquid/internal/X0;->m(Lcom/anagh/openliquid/internal/compat/q;)Landroid/graphics/Bitmap;

    .line 178
    .line 179
    .line 180
    move-result-object p4

    .line 181
    iput-object p4, v2, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 182
    .line 183
    goto :goto_6

    .line 184
    :cond_a
    if-eqz p4, :cond_b

    .line 185
    .line 186
    invoke-virtual {p1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object p4

    .line 190
    const/4 p5, 0x0

    .line 191
    invoke-virtual {p0, p4, p3, p5}, Lcom/anagh/openliquid/internal/X0;->o(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;Z)Lcom/anagh/openliquid/internal/T0;

    .line 192
    .line 193
    .line 194
    move-result-object p4

    .line 195
    iget-object p5, p4, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 196
    .line 197
    iput-object p5, v2, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 198
    .line 199
    iget-object p5, p4, Lcom/anagh/openliquid/internal/T0;->d:Ljava/lang/CharSequence;

    .line 200
    .line 201
    iput-object p5, v2, Lcom/anagh/openliquid/internal/T0;->d:Ljava/lang/CharSequence;

    .line 202
    .line 203
    iget-object p4, p4, Lcom/anagh/openliquid/internal/T0;->e:Ljava/lang/CharSequence;

    .line 204
    .line 205
    iput-object p4, v2, Lcom/anagh/openliquid/internal/T0;->e:Ljava/lang/CharSequence;

    .line 206
    .line 207
    :cond_b
    iget-object p4, v2, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 208
    .line 209
    if-nez p4, :cond_c

    .line 210
    .line 211
    invoke-virtual {p0, p3}, Lcom/anagh/openliquid/internal/X0;->m(Lcom/anagh/openliquid/internal/compat/q;)Landroid/graphics/Bitmap;

    .line 212
    .line 213
    .line 214
    move-result-object p4

    .line 215
    iput-object p4, v2, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 216
    .line 217
    :cond_c
    :goto_6
    iget-object p4, v2, Lcom/anagh/openliquid/internal/T0;->d:Ljava/lang/CharSequence;

    .line 218
    .line 219
    invoke-static {p4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 220
    .line 221
    .line 222
    move-result p4

    .line 223
    if-eqz p4, :cond_d

    .line 224
    .line 225
    if-eqz p2, :cond_d

    .line 226
    .line 227
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/compat/f;->e()Ljava/lang/CharSequence;

    .line 228
    .line 229
    .line 230
    move-result-object p2

    .line 231
    iput-object p2, v2, Lcom/anagh/openliquid/internal/T0;->d:Ljava/lang/CharSequence;

    .line 232
    .line 233
    iget-object p4, p0, Lcom/anagh/openliquid/internal/X0;->b:Lcom/anagh/openliquid/internal/compat/r;

    .line 234
    .line 235
    invoke-virtual {p4, p2, p3}, Lcom/anagh/openliquid/internal/compat/r;->b(Ljava/lang/CharSequence;Lcom/anagh/openliquid/internal/compat/q;)Ljava/lang/CharSequence;

    .line 236
    .line 237
    .line 238
    move-result-object p2

    .line 239
    iput-object p2, v2, Lcom/anagh/openliquid/internal/T0;->e:Ljava/lang/CharSequence;

    .line 240
    .line 241
    :cond_d
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/X0;->l(Landroid/content/ComponentName;)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    if-eqz p1, :cond_e

    .line 246
    .line 247
    iput-object p1, v2, Lcom/anagh/openliquid/internal/T0;->d:Ljava/lang/CharSequence;

    .line 248
    .line 249
    :cond_e
    return-object v2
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

.method public final declared-synchronized f(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;ILjava/lang/String;I)V
    .locals 9

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual/range {p0 .. p2}, Lcom/anagh/openliquid/internal/X0;->Q(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    .line 5
    :try_start_1
    invoke-static {p1}, Landroid/content/ComponentName;->unflattenFromString(Ljava/lang/String;)Landroid/content/ComponentName;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    if-eqz v2, :cond_1

    .line 10
    .line 11
    invoke-virtual {v2}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-object v3, p0, Lcom/anagh/openliquid/internal/X0;->i:Landroid/content/pm/PackageManager;

    .line 16
    .line 17
    const/16 v4, 0x2000

    .line 18
    .line 19
    invoke-virtual {v3, v2, v4}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    iget-object v4, p0, Lcom/anagh/openliquid/internal/X0;->b:Lcom/anagh/openliquid/internal/compat/r;

    .line 24
    .line 25
    invoke-virtual {v4, p2}, Lcom/anagh/openliquid/internal/compat/r;->f(Lcom/anagh/openliquid/internal/compat/q;)J

    .line 26
    .line 27
    .line 28
    move-result-wide v4

    .line 29
    iget-object v6, p0, Lcom/anagh/openliquid/internal/X0;->j:Lcom/anagh/openliquid/internal/compat/j;

    .line 30
    .line 31
    invoke-virtual {v6, v2, p2}, Lcom/anagh/openliquid/internal/compat/j;->b(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;)Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Lcom/anagh/openliquid/internal/compat/f;

    .line 50
    .line 51
    if-eqz v2, :cond_0

    .line 52
    .line 53
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/compat/f;->b()Landroid/content/ComponentName;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    if-eqz v6, :cond_0

    .line 58
    .line 59
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/compat/f;->b()Landroid/content/ComponentName;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    invoke-virtual {v6}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    if-eqz v6, :cond_0

    .line 72
    .line 73
    move-object v1, p0

    .line 74
    move v6, p3

    .line 75
    move-object v7, p4

    .line 76
    move v8, p5

    .line 77
    invoke-virtual/range {v1 .. v8}, Lcom/anagh/openliquid/internal/X0;->d(Lcom/anagh/openliquid/internal/compat/f;Landroid/content/pm/PackageInfo;JILjava/lang/String;I)V
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :catchall_0
    move-exception v0

    .line 82
    goto :goto_1

    .line 83
    :catch_0
    :cond_1
    monitor-exit p0

    .line 84
    return-void

    .line 85
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 86
    throw v0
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

.method public final h(Landroid/content/ComponentName;Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;J)V
    .locals 8

    .line 1
    :try_start_0
    invoke-virtual {p1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->i:Landroid/content/pm/PackageManager;

    .line 6
    .line 7
    const/16 v1, 0x2000

    .line 8
    .line 9
    invoke-virtual {v0, p1, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v5

    .line 13
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->j:Lcom/anagh/openliquid/internal/compat/j;

    .line 14
    .line 15
    invoke-virtual {v0, p1, p3}, Lcom/anagh/openliquid/internal/compat/j;->b(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result p3

    .line 27
    if-eqz p3, :cond_1

    .line 28
    .line 29
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    check-cast p3, Lcom/anagh/openliquid/internal/compat/f;

    .line 34
    .line 35
    if-eqz p3, :cond_0

    .line 36
    .line 37
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/compat/f;->b()Landroid/content/ComponentName;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/compat/f;->b()Landroid/content/ComponentName;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_0

    .line 56
    .line 57
    const/4 p1, 0x0

    .line 58
    const/4 p2, 0x0

    .line 59
    invoke-virtual {p0, p3, p2, p1}, Lcom/anagh/openliquid/internal/X0;->T(Lcom/anagh/openliquid/internal/compat/f;ZLcom/google/android/gms/internal/ads/Im;)Landroid/content/ContentValues;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/compat/f;->b()Landroid/content/ComponentName;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    move-object v2, p0

    .line 68
    move-wide v6, p4

    .line 69
    invoke-virtual/range {v2 .. v7}, Lcom/anagh/openliquid/internal/X0;->c(Landroid/content/ContentValues;Landroid/content/ComponentName;Landroid/content/pm/PackageInfo;J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_0
    move-wide v6, p4

    .line 74
    move-wide p4, v6

    .line 75
    goto :goto_0

    .line 76
    :catchall_0
    :cond_1
    return-void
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
.end method

.method public final i(Lcom/anagh/openliquid/internal/T0;Landroid/graphics/drawable/Drawable;Landroid/content/ComponentName;)V
    .locals 3

    .line 1
    invoke-static {}, Lw3/b;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p1, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v1, p0, Lcom/anagh/openliquid/internal/X0;->c:Lcom/anagh/openliquid/internal/V0;

    .line 12
    .line 13
    iget v1, v1, Lcom/anagh/openliquid/internal/V0;->d:I

    .line 14
    .line 15
    invoke-static {p2, v0, v1}, Lw3/b;->h(Landroid/graphics/drawable/Drawable;Landroid/graphics/Bitmap;I)Lw3/a;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    if-eqz p2, :cond_1

    .line 20
    .line 21
    iget v0, p2, Lw3/a;->a:I

    .line 22
    .line 23
    iput v0, p1, Lcom/anagh/openliquid/internal/T0;->b:I

    .line 24
    .line 25
    iget-object v1, p2, Lw3/a;->b:Landroid/graphics/Bitmap;

    .line 26
    .line 27
    iput-object v1, p1, Lcom/anagh/openliquid/internal/T0;->c:Landroid/graphics/Bitmap;

    .line 28
    .line 29
    invoke-static {p3}, Lw3/M;->J(Landroid/content/ComponentName;)Z

    .line 30
    .line 31
    .line 32
    move-result p3

    .line 33
    iget-object p1, p1, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 34
    .line 35
    iget-boolean v2, p2, Lw3/a;->c:Z

    .line 36
    .line 37
    if-ne v2, p3, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    new-instance p2, Lw3/a;

    .line 41
    .line 42
    invoke-direct {p2, v1, v0, p3}, Lw3/a;-><init>(Landroid/graphics/Bitmap;IZ)V

    .line 43
    .line 44
    .line 45
    :goto_0
    invoke-static {p1, p2}, Lw3/b;->r(Landroid/graphics/Bitmap;Lw3/a;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    return-void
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

.method public final j(Lw3/m;)Landroid/graphics/Bitmap;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/X0;->c:Lcom/anagh/openliquid/internal/V0;

    .line 3
    .line 4
    const-string v2, "icon"

    .line 5
    .line 6
    filled-new-array {v2}, [Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    const-string v3, "componentName = ? AND profileId = ? AND customIcon > 0"

    .line 11
    .line 12
    iget-object v4, p1, Lw3/m;->a:Landroid/content/ComponentName;

    .line 13
    .line 14
    invoke-virtual {v4}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    iget-object v5, p0, Lcom/anagh/openliquid/internal/X0;->b:Lcom/anagh/openliquid/internal/compat/r;

    .line 19
    .line 20
    iget-object p1, p1, Lw3/m;->b:Lcom/anagh/openliquid/internal/compat/q;

    .line 21
    .line 22
    invoke-virtual {v5, p1}, Lcom/anagh/openliquid/internal/compat/r;->f(Lcom/anagh/openliquid/internal/compat/q;)J

    .line 23
    .line 24
    .line 25
    move-result-wide v5

    .line 26
    invoke-static {v5, v6}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    filled-new-array {v4, p1}, [Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v1, v3, v2, p1}, Lr0/n;->i(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 35
    .line 36
    .line 37
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 38
    if-eqz p1, :cond_0

    .line 39
    .line 40
    :try_start_1
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 41
    .line 42
    .line 43
    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 44
    if-eqz v1, :cond_0

    .line 45
    .line 46
    const/4 v1, 0x0

    .line 47
    :try_start_2
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getBlob(I)[B

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    array-length v3, v2

    .line 52
    invoke-static {v2, v1, v3, v0}, Landroid/graphics/BitmapFactory;->decodeByteArray([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 53
    .line 54
    .line 55
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 56
    :catchall_0
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 57
    .line 58
    .line 59
    return-object v0

    .line 60
    :catchall_1
    nop

    .line 61
    goto :goto_0

    .line 62
    :cond_0
    if-eqz p1, :cond_1

    .line 63
    .line 64
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 65
    .line 66
    .line 67
    return-object v0

    .line 68
    :catchall_2
    nop

    .line 69
    move-object p1, v0

    .line 70
    :goto_0
    if-eqz p1, :cond_1

    .line 71
    .line 72
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 73
    .line 74
    .line 75
    :cond_1
    return-object v0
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

.method public final k(Lw3/m;)Lcom/google/android/gms/internal/ads/Im;
    .locals 12

    .line 1
    const-string v0, "data1"

    .line 2
    .line 3
    const-string v1, "iconName"

    .line 4
    .line 5
    const-string v2, "customIcon"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    const/4 v5, 0x0

    .line 10
    :try_start_0
    iget-object v6, p0, Lcom/anagh/openliquid/internal/X0;->c:Lcom/anagh/openliquid/internal/V0;

    .line 11
    .line 12
    filled-new-array {v2, v1, v0}, [Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v7

    .line 16
    const-string v8, "componentName = ? AND profileId = ?"

    .line 17
    .line 18
    iget-object v9, p1, Lw3/m;->a:Landroid/content/ComponentName;

    .line 19
    .line 20
    invoke-virtual {v9}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v9

    .line 24
    iget-object v10, p0, Lcom/anagh/openliquid/internal/X0;->b:Lcom/anagh/openliquid/internal/compat/r;

    .line 25
    .line 26
    iget-object p1, p1, Lw3/m;->b:Lcom/anagh/openliquid/internal/compat/q;

    .line 27
    .line 28
    invoke-virtual {v10, p1}, Lcom/anagh/openliquid/internal/compat/r;->f(Lcom/anagh/openliquid/internal/compat/q;)J

    .line 29
    .line 30
    .line 31
    move-result-wide v10

    .line 32
    invoke-static {v10, v11}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    filled-new-array {v9, p1}, [Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {v6, v8, v7, p1}, Lr0/n;->i(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 41
    .line 42
    .line 43
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 44
    if-eqz p1, :cond_7

    .line 45
    .line 46
    :try_start_1
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    if-eqz v6, :cond_7

    .line 51
    .line 52
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    const/4 v6, -0x1

    .line 77
    if-eq v0, v6, :cond_6

    .line 78
    .line 79
    const-string v7, "__system_default__"

    .line 80
    .line 81
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v7

    .line 85
    if-eqz v7, :cond_0

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_0
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 89
    .line 90
    .line 91
    move-result v6

    .line 92
    if-nez v6, :cond_5

    .line 93
    .line 94
    const/4 v6, 0x2

    .line 95
    if-eq v0, v6, :cond_4

    .line 96
    .line 97
    const-string v7, "/"

    .line 98
    .line 99
    invoke-virtual {v1, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    if-eqz v7, :cond_1

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_1
    if-eq v0, v4, :cond_2

    .line 107
    .line 108
    if-nez v0, :cond_7

    .line 109
    .line 110
    :cond_2
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/X0;->y(Ljava/lang/String;)I

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-lez v0, :cond_3

    .line 115
    .line 116
    new-instance v1, Lcom/google/android/gms/internal/ads/Im;

    .line 117
    .line 118
    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    invoke-direct {v1, v0, v4, v2, v5}, Lcom/google/android/gms/internal/ads/Im;-><init>(IIILjava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 123
    .line 124
    .line 125
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 126
    .line 127
    .line 128
    return-object v1

    .line 129
    :catchall_0
    nop

    .line 130
    goto :goto_3

    .line 131
    :cond_3
    :try_start_2
    new-instance v0, Lcom/google/android/gms/internal/ads/Im;

    .line 132
    .line 133
    invoke-direct {v0, v3, v4, v3, v5}, Lcom/google/android/gms/internal/ads/Im;-><init>(IIILjava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 134
    .line 135
    .line 136
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 137
    .line 138
    .line 139
    return-object v0

    .line 140
    :cond_4
    :goto_0
    :try_start_3
    new-instance v0, Lcom/google/android/gms/internal/ads/Im;

    .line 141
    .line 142
    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    .line 143
    .line 144
    .line 145
    move-result v2

    .line 146
    invoke-direct {v0, v3, v6, v2, v1}, Lcom/google/android/gms/internal/ads/Im;-><init>(IIILjava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 147
    .line 148
    .line 149
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 150
    .line 151
    .line 152
    return-object v0

    .line 153
    :cond_5
    if-lez v2, :cond_7

    .line 154
    .line 155
    :try_start_4
    new-instance v0, Lcom/google/android/gms/internal/ads/Im;

    .line 156
    .line 157
    invoke-direct {v0, v3, v4, v2, v5}, Lcom/google/android/gms/internal/ads/Im;-><init>(IIILjava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 158
    .line 159
    .line 160
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 161
    .line 162
    .line 163
    return-object v0

    .line 164
    :cond_6
    :goto_1
    :try_start_5
    new-instance v0, Lcom/google/android/gms/internal/ads/Im;

    .line 165
    .line 166
    invoke-direct {v0, v6, v6, v4, v5}, Lcom/google/android/gms/internal/ads/Im;-><init>(IIILjava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 167
    .line 168
    .line 169
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 170
    .line 171
    .line 172
    return-object v0

    .line 173
    :cond_7
    if-eqz p1, :cond_8

    .line 174
    .line 175
    :goto_2
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 176
    .line 177
    .line 178
    goto :goto_4

    .line 179
    :catchall_1
    nop

    .line 180
    move-object p1, v5

    .line 181
    :goto_3
    if-eqz p1, :cond_8

    .line 182
    .line 183
    goto :goto_2

    .line 184
    :cond_8
    :goto_4
    new-instance p1, Lcom/google/android/gms/internal/ads/Im;

    .line 185
    .line 186
    invoke-direct {p1, v3, v4, v3, v5}, Lcom/google/android/gms/internal/ads/Im;-><init>(IIILjava/lang/String;)V

    .line 187
    .line 188
    .line 189
    return-object p1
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

.method public final l(Landroid/content/ComponentName;)Ljava/lang/String;
    .locals 4

    .line 1
    const-string v0, "custom_label_"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    iget-object v2, p0, Lcom/anagh/openliquid/internal/X0;->k:Landroid/content/SharedPreferences;

    .line 5
    .line 6
    new-instance v3, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-interface {v2, p1, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    return-object p1

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    return-object v1
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final declared-synchronized m(Lcom/anagh/openliquid/internal/compat/q;)Landroid/graphics/Bitmap;
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->g:Ljava/util/HashMap;

    .line 3
    .line 4
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->g:Ljava/util/HashMap;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/X0;->p()Landroid/graphics/drawable/Drawable;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iget-object v2, p0, Lcom/anagh/openliquid/internal/X0;->h:Landroid/content/Context;

    .line 17
    .line 18
    invoke-static {v1, p1, v2}, Lcom/anagh/openliquid/internal/f3;->j(Landroid/graphics/drawable/Drawable;Lcom/anagh/openliquid/internal/compat/q;Landroid/content/Context;)Landroid/graphics/Bitmap;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->g:Ljava/util/HashMap;

    .line 29
    .line 30
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Landroid/graphics/Bitmap;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    monitor-exit p0

    .line 37
    return-object p1

    .line 38
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    throw p1
.end method

.method public final n(Lcom/google/android/gms/internal/ads/Im;)Landroid/graphics/drawable/Drawable;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget v1, p1, Lcom/google/android/gms/internal/ads/Im;->b:I

    .line 3
    .line 4
    const/4 v2, 0x2

    .line 5
    if-ne v1, v2, :cond_1

    .line 6
    .line 7
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Im;->d:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p1, Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 10
    .line 11
    :try_start_1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-static {p1}, Landroid/graphics/drawable/Drawable;->createFromPath(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;

    .line 19
    .line 20
    .line 21
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    :catchall_0
    :goto_0
    return-object v0

    .line 23
    :cond_1
    const/4 v2, 0x1

    .line 24
    if-ne v1, v2, :cond_3

    .line 25
    .line 26
    :try_start_2
    iget p1, p1, Lcom/google/android/gms/internal/ads/Im;->a:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 27
    .line 28
    if-gtz p1, :cond_2

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_2
    :try_start_3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/X0;->h:Landroid/content/Context;

    .line 32
    .line 33
    invoke-virtual {v1, p1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 34
    .line 35
    .line 36
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 37
    :catchall_1
    :cond_3
    :goto_1
    return-object v0
    .line 38
    .line 39
.end method

.method public final o(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;Z)Lcom/anagh/openliquid/internal/T0;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v10, p2

    .line 4
    .line 5
    move/from16 v1, p3

    .line 6
    .line 7
    iget-object v11, v0, Lcom/anagh/openliquid/internal/X0;->b:Lcom/anagh/openliquid/internal/compat/r;

    .line 8
    .line 9
    iget-object v2, v0, Lcom/anagh/openliquid/internal/X0;->i:Landroid/content/pm/PackageManager;

    .line 10
    .line 11
    invoke-static/range {p1 .. p2}, Lcom/anagh/openliquid/internal/X0;->x(Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;)Lw3/m;

    .line 12
    .line 13
    .line 14
    move-result-object v12

    .line 15
    iget-object v3, v12, Lw3/m;->a:Landroid/content/ComponentName;

    .line 16
    .line 17
    iget-object v13, v0, Lcom/anagh/openliquid/internal/X0;->l:Ljava/util/HashMap;

    .line 18
    .line 19
    invoke-virtual {v13, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    check-cast v4, Lcom/anagh/openliquid/internal/T0;

    .line 24
    .line 25
    if-eqz v4, :cond_1

    .line 26
    .line 27
    iget-boolean v5, v4, Lcom/anagh/openliquid/internal/T0;->f:Z

    .line 28
    .line 29
    if-eqz v5, :cond_0

    .line 30
    .line 31
    if-nez v1, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    return-object v4

    .line 35
    :cond_1
    :goto_0
    new-instance v14, Lcom/anagh/openliquid/internal/T0;

    .line 36
    .line 37
    invoke-direct {v14}, Lcom/anagh/openliquid/internal/T0;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v12, v14, v1}, Lcom/anagh/openliquid/internal/X0;->J(Lw3/m;Lcom/anagh/openliquid/internal/T0;Z)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_8

    .line 45
    .line 46
    :try_start_0
    invoke-static {}, Lcom/anagh/openliquid/internal/compat/q;->b()Lcom/anagh/openliquid/internal/compat/q;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v1, v10}, Lcom/anagh/openliquid/internal/compat/q;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_2

    .line 55
    .line 56
    const/4 v1, 0x0

    .line 57
    :goto_1
    move-object/from16 v5, p1

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    const/16 v1, 0x2000

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :goto_2
    invoke-virtual {v2, v5, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 64
    .line 65
    .line 66
    move-result-object v15

    .line 67
    iget-object v1, v15, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 68
    .line 69
    if-eqz v1, :cond_7

    .line 70
    .line 71
    invoke-virtual {v0, v12}, Lcom/anagh/openliquid/internal/X0;->k(Lw3/m;)Lcom/google/android/gms/internal/ads/Im;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    iget v6, v5, Lcom/google/android/gms/internal/ads/Im;->c:I

    .line 76
    .line 77
    iget v7, v5, Lcom/google/android/gms/internal/ads/Im;->b:I
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 78
    .line 79
    const/4 v8, -0x1

    .line 80
    iget-object v9, v0, Lcom/anagh/openliquid/internal/X0;->h:Landroid/content/Context;

    .line 81
    .line 82
    const/4 v4, 0x1

    .line 83
    if-ne v7, v8, :cond_3

    .line 84
    .line 85
    :try_start_1
    invoke-virtual {v1, v2}, Landroid/content/pm/PackageItemInfo;->loadIcon(Landroid/content/pm/PackageManager;)Landroid/graphics/drawable/Drawable;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    invoke-static {v6, v10, v9}, Lcom/anagh/openliquid/internal/f3;->j(Landroid/graphics/drawable/Drawable;Lcom/anagh/openliquid/internal/compat/q;Landroid/content/Context;)Landroid/graphics/Bitmap;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    iput-object v7, v14, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_3
    if-ne v7, v4, :cond_4

    .line 97
    .line 98
    iget v7, v5, Lcom/google/android/gms/internal/ads/Im;->a:I

    .line 99
    .line 100
    invoke-virtual {v1, v2}, Landroid/content/pm/PackageItemInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v8

    .line 108
    invoke-virtual {v0, v12, v7, v8, v1}, Lcom/anagh/openliquid/internal/X0;->v(Lw3/m;ILjava/lang/String;Landroid/content/pm/ApplicationInfo;)I

    .line 109
    .line 110
    .line 111
    move-result v7

    .line 112
    iput v7, v5, Lcom/google/android/gms/internal/ads/Im;->a:I

    .line 113
    .line 114
    :cond_4
    invoke-virtual {v0, v5}, Lcom/anagh/openliquid/internal/X0;->n(Lcom/google/android/gms/internal/ads/Im;)Landroid/graphics/drawable/Drawable;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    if-eqz v7, :cond_5

    .line 119
    .line 120
    invoke-static {v7, v10, v9}, Lcom/anagh/openliquid/internal/f3;->j(Landroid/graphics/drawable/Drawable;Lcom/anagh/openliquid/internal/compat/q;Landroid/content/Context;)Landroid/graphics/Bitmap;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    iput-object v6, v14, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 125
    .line 126
    move-object v6, v7

    .line 127
    goto :goto_3

    .line 128
    :cond_5
    invoke-virtual {v1, v2}, Landroid/content/pm/PackageItemInfo;->loadIcon(Landroid/content/pm/PackageManager;)Landroid/graphics/drawable/Drawable;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    invoke-static {v4, v10, v9}, Lcom/anagh/openliquid/internal/f3;->j(Landroid/graphics/drawable/Drawable;Lcom/anagh/openliquid/internal/compat/q;Landroid/content/Context;)Landroid/graphics/Bitmap;

    .line 133
    .line 134
    .line 135
    move-result-object v7

    .line 136
    iput-object v7, v14, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 137
    .line 138
    move/from16 v16, v6

    .line 139
    .line 140
    move-object v6, v4

    .line 141
    move/from16 v4, v16

    .line 142
    .line 143
    :goto_3
    invoke-virtual {v0, v14, v6, v3}, Lcom/anagh/openliquid/internal/X0;->i(Lcom/anagh/openliquid/internal/T0;Landroid/graphics/drawable/Drawable;Landroid/content/ComponentName;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v1, v2}, Landroid/content/pm/PackageItemInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    iput-object v1, v14, Lcom/anagh/openliquid/internal/T0;->d:Ljava/lang/CharSequence;

    .line 151
    .line 152
    invoke-virtual {v11, v1, v10}, Lcom/anagh/openliquid/internal/compat/r;->b(Ljava/lang/CharSequence;Lcom/anagh/openliquid/internal/compat/q;)Ljava/lang/CharSequence;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    iput-object v1, v14, Lcom/anagh/openliquid/internal/T0;->e:Ljava/lang/CharSequence;

    .line 157
    .line 158
    const/4 v1, 0x0

    .line 159
    iput-boolean v1, v14, Lcom/anagh/openliquid/internal/T0;->f:Z

    .line 160
    .line 161
    invoke-virtual {v0, v3}, Lcom/anagh/openliquid/internal/X0;->l(Landroid/content/ComponentName;)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    if-eqz v1, :cond_6

    .line 166
    .line 167
    goto :goto_4

    .line 168
    :cond_6
    iget-object v1, v14, Lcom/anagh/openliquid/internal/T0;->d:Ljava/lang/CharSequence;

    .line 169
    .line 170
    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    :goto_4
    iput-object v1, v14, Lcom/anagh/openliquid/internal/T0;->d:Ljava/lang/CharSequence;

    .line 175
    .line 176
    move-object v2, v1

    .line 177
    iget-object v1, v14, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 178
    .line 179
    invoke-virtual {v2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    iget v3, v0, Lcom/anagh/openliquid/internal/X0;->o:I

    .line 184
    .line 185
    iget v6, v5, Lcom/google/android/gms/internal/ads/Im;->a:I

    .line 186
    .line 187
    iget-object v7, v5, Lcom/google/android/gms/internal/ads/Im;->d:Ljava/lang/Object;

    .line 188
    .line 189
    check-cast v7, Ljava/lang/String;

    .line 190
    .line 191
    iget v5, v5, Lcom/google/android/gms/internal/ads/Im;->b:I

    .line 192
    .line 193
    iget v8, v14, Lcom/anagh/openliquid/internal/T0;->b:I

    .line 194
    .line 195
    iget-object v9, v14, Lcom/anagh/openliquid/internal/T0;->c:Landroid/graphics/Bitmap;

    .line 196
    .line 197
    move-object/from16 v16, v7

    .line 198
    .line 199
    move v7, v5

    .line 200
    move v5, v6

    .line 201
    move-object/from16 v6, v16

    .line 202
    .line 203
    invoke-virtual/range {v0 .. v9}, Lcom/anagh/openliquid/internal/X0;->I(Landroid/graphics/Bitmap;Ljava/lang/String;IIILjava/lang/String;IILandroid/graphics/Bitmap;)Landroid/content/ContentValues;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    iget-object v2, v12, Lw3/m;->a:Landroid/content/ComponentName;

    .line 208
    .line 209
    invoke-virtual {v11, v10}, Lcom/anagh/openliquid/internal/compat/r;->f(Lcom/anagh/openliquid/internal/compat/q;)J

    .line 210
    .line 211
    .line 212
    move-result-wide v4

    .line 213
    move-object/from16 v0, p0

    .line 214
    .line 215
    move-object v3, v15

    .line 216
    invoke-virtual/range {v0 .. v5}, Lcom/anagh/openliquid/internal/X0;->c(Landroid/content/ContentValues;Landroid/content/ComponentName;Landroid/content/pm/PackageInfo;J)V

    .line 217
    .line 218
    .line 219
    goto :goto_5

    .line 220
    :cond_7
    new-instance v0, Landroid/content/pm/PackageManager$NameNotFoundException;

    .line 221
    .line 222
    const-string v1, "ApplicationInfo is null"

    .line 223
    .line 224
    invoke-direct {v0, v1}, Landroid/content/pm/PackageManager$NameNotFoundException;-><init>(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    throw v0
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_0

    .line 228
    :catch_0
    return-object v14

    .line 229
    :cond_8
    :goto_5
    invoke-virtual {v13, v12, v14}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    return-object v14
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

.method public final p()Landroid/graphics/drawable/Drawable;
    .locals 2

    .line 1
    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-boolean v1, Lcom/anagh/openliquid/internal/f3;->d:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const v1, 0x1080093

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/high16 v1, 0x10d0000

    .line 14
    .line 15
    :goto_0
    invoke-virtual {p0, v1, v0}, Lcom/anagh/openliquid/internal/X0;->q(ILandroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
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

.method public final q(ILandroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    :try_start_0
    iget v0, p0, Lcom/anagh/openliquid/internal/X0;->m:I

    .line 2
    .line 3
    invoke-virtual {p2, p1, v0}, Landroid/content/res/Resources;->getDrawableForDensity(II)Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    .line 6
    move-result-object p1
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    goto :goto_0

    .line 8
    :catch_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    if-eqz p1, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/X0;->p()Landroid/graphics/drawable/Drawable;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_1
    return-object p1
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

.method public final r(ILjava/lang/String;)Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->i:Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Landroid/content/pm/PackageManager;->getResourcesForApplication(Ljava/lang/String;)Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object p2
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    goto :goto_0

    .line 8
    :catch_0
    const/4 p2, 0x0

    .line 9
    :goto_0
    if-eqz p2, :cond_0

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2}, Lcom/anagh/openliquid/internal/X0;->q(ILandroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/X0;->p()Landroid/graphics/drawable/Drawable;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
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

.method public final s(Landroid/content/pm/ActivityInfo;)Landroid/graphics/drawable/Drawable;
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->i:Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    iget-object v1, p1, Landroid/content/pm/ActivityInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->getResourcesForApplication(Landroid/content/pm/ApplicationInfo;)Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    goto :goto_0

    .line 10
    :catch_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/content/pm/ComponentInfo;->getIconResource()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, p1, v0}, Lcom/anagh/openliquid/internal/X0;->q(ILandroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/X0;->p()Landroid/graphics/drawable/Drawable;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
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

.method public final declared-synchronized t(Landroid/content/Intent;Lcom/anagh/openliquid/internal/compat/q;)Landroid/graphics/Bitmap;
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 3
    .line 4
    .line 5
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 6
    if-nez v2, :cond_0

    .line 7
    .line 8
    :try_start_1
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/X0;->m(Lcom/anagh/openliquid/internal/compat/q;)Landroid/graphics/Bitmap;

    .line 9
    .line 10
    .line 11
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 12
    monitor-exit p0

    .line 13
    return-object p1

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    move-object p1, v0

    .line 16
    move-object v1, p0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :try_start_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->j:Lcom/anagh/openliquid/internal/compat/j;

    .line 19
    .line 20
    invoke-virtual {v0, p1, p2}, Lcom/anagh/openliquid/internal/compat/j;->g(Landroid/content/Intent;Lcom/anagh/openliquid/internal/compat/q;)Lcom/anagh/openliquid/internal/compat/f;

    .line 21
    .line 22
    .line 23
    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 24
    const/4 v5, 0x1

    .line 25
    const/4 v6, 0x0

    .line 26
    move-object v1, p0

    .line 27
    move-object v4, p2

    .line 28
    :try_start_3
    invoke-virtual/range {v1 .. v6}, Lcom/anagh/openliquid/internal/X0;->e(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/f;Lcom/anagh/openliquid/internal/compat/q;ZZ)Lcom/anagh/openliquid/internal/T0;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object p1, p1, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 33
    .line 34
    monitor-exit p0

    .line 35
    return-object p1

    .line 36
    :catchall_1
    move-exception v0

    .line 37
    :goto_0
    move-object p1, v0

    .line 38
    goto :goto_1

    .line 39
    :catchall_2
    move-exception v0

    .line 40
    move-object v1, p0

    .line 41
    goto :goto_0

    .line 42
    :goto_1
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 43
    throw p1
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

.method public final declared-synchronized u(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)Landroid/graphics/Bitmap;
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    :try_start_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/X0;->l:Ljava/util/HashMap;

    .line 6
    .line 7
    new-instance v2, Lw3/m;

    .line 8
    .line 9
    invoke-direct {v2, p1, p2}, Lw3/m;-><init>(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lcom/anagh/openliquid/internal/T0;

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    iget-boolean p2, p1, Lcom/anagh/openliquid/internal/T0;->f:Z

    .line 21
    .line 22
    if-nez p2, :cond_0

    .line 23
    .line 24
    iget-object p2, p1, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 25
    .line 26
    if-eqz p2, :cond_0

    .line 27
    .line 28
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    if-nez p2, :cond_0

    .line 33
    .line 34
    iget-object p1, p1, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    monitor-exit p0

    .line 37
    return-object p1

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    monitor-exit p0

    .line 41
    return-object v0

    .line 42
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    throw p1

    .line 44
    :cond_1
    monitor-exit p0

    .line 45
    return-object v0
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

.method public final v(Lw3/m;ILjava/lang/String;Landroid/content/pm/ApplicationInfo;)I
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    const-string v4, "vending"

    .line 10
    .line 11
    invoke-static/range {p1 .. p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    const/4 v5, -0x1

    .line 15
    if-ne v0, v5, :cond_0

    .line 16
    .line 17
    return v5

    .line 18
    :cond_0
    if-nez v0, :cond_25

    .line 19
    .line 20
    move-object/from16 v6, p1

    .line 21
    .line 22
    :try_start_0
    iget-object v0, v6, Lw3/m;->a:Landroid/content/ComponentName;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    invoke-virtual {v0}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v7, v1, Lcom/anagh/openliquid/internal/X0;->h:Landroid/content/Context;

    .line 33
    .line 34
    invoke-virtual {v7}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v7

    .line 38
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v7

    .line 42
    if-nez v7, :cond_1

    .line 43
    .line 44
    const-string v7, "launcherios"

    .line 45
    .line 46
    invoke-virtual {v0, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    if-nez v7, :cond_1

    .line 51
    .line 52
    const-string v7, "anagh"

    .line 53
    .line 54
    invoke-virtual {v0, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 55
    .line 56
    .line 57
    move-result v7

    .line 58
    if-eqz v7, :cond_2

    .line 59
    .line 60
    :cond_1
    const/16 v16, 0x0

    .line 61
    .line 62
    goto/16 :goto_11

    .line 63
    .line 64
    :cond_2
    sget-object v7, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 65
    .line 66
    invoke-virtual {v6, v7}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 70
    if-eqz v3, :cond_3

    .line 71
    .line 72
    :try_start_1
    iget v3, v3, Landroid/content/pm/ApplicationInfo;->flags:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 73
    .line 74
    const/4 v7, 0x1

    .line 75
    and-int/2addr v3, v7

    .line 76
    if-eqz v3, :cond_3

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :catchall_0
    nop

    .line 80
    :cond_3
    const/4 v7, 0x0

    .line 81
    :goto_0
    const-string v3, "provider"

    .line 82
    .line 83
    const-string v8, "intelligence"

    .line 84
    .line 85
    const v9, 0x7f0801a9

    .line 86
    .line 87
    .line 88
    const v10, 0x7f0801a4

    .line 89
    .line 90
    .line 91
    const v11, 0x7f08019c

    .line 92
    .line 93
    .line 94
    const v12, 0x7f08019a

    .line 95
    .line 96
    .line 97
    const v13, 0x7f0801a2

    .line 98
    .line 99
    .line 100
    const v14, 0x7f0801a6

    .line 101
    .line 102
    .line 103
    const v15, 0x7f08019e

    .line 104
    .line 105
    .line 106
    const/16 v16, 0x0

    .line 107
    .line 108
    const v5, 0x7f0801a7

    .line 109
    .line 110
    .line 111
    if-eqz v7, :cond_16

    .line 112
    .line 113
    :try_start_2
    const-string v7, "dialer"

    .line 114
    .line 115
    invoke-virtual {v6, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 116
    .line 117
    .line 118
    move-result v7

    .line 119
    if-nez v7, :cond_15

    .line 120
    .line 121
    const-string v7, "dialtacts"

    .line 122
    .line 123
    invoke-virtual {v6, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 124
    .line 125
    .line 126
    move-result v7

    .line 127
    if-eqz v7, :cond_4

    .line 128
    .line 129
    goto/16 :goto_4

    .line 130
    .line 131
    :cond_4
    const-string v7, "gmail"

    .line 132
    .line 133
    invoke-virtual {v6, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 134
    .line 135
    .line 136
    move-result v7

    .line 137
    if-nez v7, :cond_6

    .line 138
    .line 139
    const-string v7, "mms"

    .line 140
    .line 141
    invoke-virtual {v6, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 142
    .line 143
    .line 144
    move-result v7

    .line 145
    if-nez v7, :cond_5

    .line 146
    .line 147
    const-string v7, "messaging"

    .line 148
    .line 149
    invoke-virtual {v6, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 150
    .line 151
    .line 152
    move-result v7

    .line 153
    if-nez v7, :cond_5

    .line 154
    .line 155
    const-string v7, "conversations"

    .line 156
    .line 157
    invoke-virtual {v6, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 158
    .line 159
    .line 160
    move-result v7

    .line 161
    if-eqz v7, :cond_6

    .line 162
    .line 163
    goto :goto_1

    .line 164
    :catchall_1
    move-exception v0

    .line 165
    goto/16 :goto_10

    .line 166
    .line 167
    :cond_5
    :goto_1
    const v2, 0x7f0801a1

    .line 168
    .line 169
    .line 170
    invoke-virtual {v1, v2, v0}, Lcom/anagh/openliquid/internal/X0;->E(ILjava/lang/String;)Z

    .line 171
    .line 172
    .line 173
    move-result v4

    .line 174
    if-eqz v4, :cond_16

    .line 175
    .line 176
    return v2

    .line 177
    :cond_6
    const-string v7, "contacts"

    .line 178
    .line 179
    invoke-virtual {v6, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 180
    .line 181
    .line 182
    move-result v7

    .line 183
    if-nez v7, :cond_14

    .line 184
    .line 185
    const-string v7, "socialphonebook"

    .line 186
    .line 187
    invoke-virtual {v6, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 188
    .line 189
    .line 190
    move-result v7

    .line 191
    if-eqz v7, :cond_7

    .line 192
    .line 193
    goto/16 :goto_3

    .line 194
    .line 195
    :cond_7
    const-string v7, "google"

    .line 196
    .line 197
    invoke-virtual {v6, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 198
    .line 199
    .line 200
    move-result v7

    .line 201
    if-nez v7, :cond_8

    .line 202
    .line 203
    const-string v7, "settings"

    .line 204
    .line 205
    invoke-virtual {v6, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 206
    .line 207
    .line 208
    move-result v7

    .line 209
    if-eqz v7, :cond_8

    .line 210
    .line 211
    invoke-virtual {v6, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 212
    .line 213
    .line 214
    move-result v7

    .line 215
    if-nez v7, :cond_8

    .line 216
    .line 217
    invoke-virtual {v6, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 218
    .line 219
    .line 220
    move-result v7

    .line 221
    if-nez v7, :cond_8

    .line 222
    .line 223
    invoke-virtual {v1, v5, v0}, Lcom/anagh/openliquid/internal/X0;->E(ILjava/lang/String;)Z

    .line 224
    .line 225
    .line 226
    move-result v2

    .line 227
    if-eqz v2, :cond_16

    .line 228
    .line 229
    const v2, 0x7f0801a7

    .line 230
    .line 231
    .line 232
    goto/16 :goto_c

    .line 233
    .line 234
    :cond_8
    const-string v7, "email"

    .line 235
    .line 236
    invoke-virtual {v6, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 237
    .line 238
    .line 239
    move-result v7

    .line 240
    if-eqz v7, :cond_9

    .line 241
    .line 242
    invoke-virtual {v1, v15, v0}, Lcom/anagh/openliquid/internal/X0;->E(ILjava/lang/String;)Z

    .line 243
    .line 244
    .line 245
    move-result v2

    .line 246
    if-eqz v2, :cond_16

    .line 247
    .line 248
    goto/16 :goto_5

    .line 249
    .line 250
    :cond_9
    const-string v7, "gallery"

    .line 251
    .line 252
    invoke-virtual {v6, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 253
    .line 254
    .line 255
    move-result v7

    .line 256
    if-nez v7, :cond_13

    .line 257
    .line 258
    const-string v7, "album"

    .line 259
    .line 260
    invoke-virtual {v6, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 261
    .line 262
    .line 263
    move-result v7

    .line 264
    if-eqz v7, :cond_a

    .line 265
    .line 266
    goto/16 :goto_2

    .line 267
    .line 268
    :cond_a
    invoke-virtual {v6, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 269
    .line 270
    .line 271
    move-result v7

    .line 272
    if-eqz v7, :cond_b

    .line 273
    .line 274
    const v2, 0x7f0801a8

    .line 275
    .line 276
    .line 277
    invoke-virtual {v1, v2, v0}, Lcom/anagh/openliquid/internal/X0;->E(ILjava/lang/String;)Z

    .line 278
    .line 279
    .line 280
    move-result v4

    .line 281
    if-eqz v4, :cond_16

    .line 282
    .line 283
    return v2

    .line 284
    :cond_b
    const-string v7, "browser"

    .line 285
    .line 286
    invoke-virtual {v6, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 287
    .line 288
    .line 289
    move-result v7
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 290
    const-string v5, "music"

    .line 291
    .line 292
    if-eqz v7, :cond_c

    .line 293
    .line 294
    :try_start_3
    invoke-virtual {v6, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 295
    .line 296
    .line 297
    move-result v4

    .line 298
    if-nez v4, :cond_c

    .line 299
    .line 300
    const-string v4, "com.sonyericsson.video"

    .line 301
    .line 302
    invoke-virtual {v6, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 303
    .line 304
    .line 305
    move-result v4

    .line 306
    if-nez v4, :cond_c

    .line 307
    .line 308
    const-string v4, "com.mobisystems.files"

    .line 309
    .line 310
    invoke-virtual {v6, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 311
    .line 312
    .line 313
    move-result v4

    .line 314
    if-nez v4, :cond_c

    .line 315
    .line 316
    const-string v4, "com.dropbox.android"

    .line 317
    .line 318
    invoke-virtual {v6, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 319
    .line 320
    .line 321
    move-result v4

    .line 322
    if-nez v4, :cond_c

    .line 323
    .line 324
    const-string v4, "com.miui.player"

    .line 325
    .line 326
    invoke-virtual {v6, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 327
    .line 328
    .line 329
    move-result v4

    .line 330
    if-nez v4, :cond_c

    .line 331
    .line 332
    const-string v4, "com.lge.music"

    .line 333
    .line 334
    invoke-virtual {v6, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 335
    .line 336
    .line 337
    move-result v4

    .line 338
    if-nez v4, :cond_c

    .line 339
    .line 340
    invoke-virtual {v2, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 341
    .line 342
    .line 343
    move-result v4

    .line 344
    if-nez v4, :cond_c

    .line 345
    .line 346
    const-string v4, "file"

    .line 347
    .line 348
    invoke-virtual {v2, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 349
    .line 350
    .line 351
    move-result v2

    .line 352
    if-nez v2, :cond_c

    .line 353
    .line 354
    invoke-virtual {v1, v14, v0}, Lcom/anagh/openliquid/internal/X0;->E(ILjava/lang/String;)Z

    .line 355
    .line 356
    .line 357
    move-result v2

    .line 358
    if-eqz v2, :cond_16

    .line 359
    .line 360
    goto/16 :goto_7

    .line 361
    .line 362
    :cond_c
    invoke-virtual {v6, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 363
    .line 364
    .line 365
    move-result v2

    .line 366
    if-eqz v2, :cond_d

    .line 367
    .line 368
    invoke-virtual {v1, v13, v0}, Lcom/anagh/openliquid/internal/X0;->E(ILjava/lang/String;)Z

    .line 369
    .line 370
    .line 371
    move-result v2

    .line 372
    if-eqz v2, :cond_16

    .line 373
    .line 374
    goto/16 :goto_6

    .line 375
    .line 376
    :cond_d
    const-string v2, "calculator"

    .line 377
    .line 378
    invoke-virtual {v6, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 379
    .line 380
    .line 381
    move-result v2

    .line 382
    if-eqz v2, :cond_e

    .line 383
    .line 384
    invoke-virtual {v1, v12, v0}, Lcom/anagh/openliquid/internal/X0;->E(ILjava/lang/String;)Z

    .line 385
    .line 386
    .line 387
    move-result v2

    .line 388
    if-eqz v2, :cond_16

    .line 389
    .line 390
    goto/16 :goto_9

    .line 391
    .line 392
    :cond_e
    const-string v2, "camera"

    .line 393
    .line 394
    invoke-virtual {v6, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 395
    .line 396
    .line 397
    move-result v2

    .line 398
    if-eqz v2, :cond_f

    .line 399
    .line 400
    invoke-virtual {v1, v11, v0}, Lcom/anagh/openliquid/internal/X0;->E(ILjava/lang/String;)Z

    .line 401
    .line 402
    .line 403
    move-result v2

    .line 404
    if-eqz v2, :cond_16

    .line 405
    .line 406
    goto/16 :goto_e

    .line 407
    .line 408
    :cond_f
    const-string v2, "voice"

    .line 409
    .line 410
    invoke-virtual {v6, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 411
    .line 412
    .line 413
    move-result v2

    .line 414
    if-nez v2, :cond_11

    .line 415
    .line 416
    const-string v2, "memo"

    .line 417
    .line 418
    invoke-virtual {v6, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 419
    .line 420
    .line 421
    move-result v2

    .line 422
    if-nez v2, :cond_10

    .line 423
    .line 424
    const-string v2, "note"

    .line 425
    .line 426
    invoke-virtual {v6, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 427
    .line 428
    .line 429
    move-result v2

    .line 430
    if-eqz v2, :cond_11

    .line 431
    .line 432
    :cond_10
    const-string v2, "com.sony.playmemories.mobile"

    .line 433
    .line 434
    invoke-virtual {v6, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 435
    .line 436
    .line 437
    move-result v2

    .line 438
    if-nez v2, :cond_11

    .line 439
    .line 440
    invoke-virtual {v1, v10, v0}, Lcom/anagh/openliquid/internal/X0;->E(ILjava/lang/String;)Z

    .line 441
    .line 442
    .line 443
    move-result v2

    .line 444
    if-eqz v2, :cond_16

    .line 445
    .line 446
    goto/16 :goto_8

    .line 447
    .line 448
    :cond_11
    const-string v2, "voicenote"

    .line 449
    .line 450
    invoke-virtual {v6, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 451
    .line 452
    .line 453
    move-result v2

    .line 454
    if-nez v2, :cond_12

    .line 455
    .line 456
    const-string v2, "record"

    .line 457
    .line 458
    invoke-virtual {v6, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 459
    .line 460
    .line 461
    move-result v2

    .line 462
    if-eqz v2, :cond_16

    .line 463
    .line 464
    :cond_12
    const-string v2, "screenrecorder"

    .line 465
    .line 466
    invoke-virtual {v6, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 467
    .line 468
    .line 469
    move-result v2

    .line 470
    if-nez v2, :cond_16

    .line 471
    .line 472
    invoke-virtual {v1, v9, v0}, Lcom/anagh/openliquid/internal/X0;->E(ILjava/lang/String;)Z

    .line 473
    .line 474
    .line 475
    move-result v2

    .line 476
    if-eqz v2, :cond_16

    .line 477
    .line 478
    goto/16 :goto_a

    .line 479
    .line 480
    :cond_13
    :goto_2
    const v2, 0x7f0801a5

    .line 481
    .line 482
    .line 483
    invoke-virtual {v1, v2, v0}, Lcom/anagh/openliquid/internal/X0;->E(ILjava/lang/String;)Z

    .line 484
    .line 485
    .line 486
    move-result v4

    .line 487
    if-eqz v4, :cond_16

    .line 488
    .line 489
    return v2

    .line 490
    :cond_14
    :goto_3
    const v0, 0x7f08019d

    .line 491
    .line 492
    .line 493
    return v0

    .line 494
    :cond_15
    :goto_4
    const v0, 0x7f08019b

    .line 495
    .line 496
    .line 497
    return v0

    .line 498
    :cond_16
    const-string v2, "com.sec.android.app.camera"

    .line 499
    .line 500
    invoke-virtual {v6, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 501
    .line 502
    .line 503
    move-result v2

    .line 504
    if-nez v2, :cond_1f

    .line 505
    .line 506
    const-string v2, "com.samsung.android.camera"

    .line 507
    .line 508
    invoke-virtual {v6, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 509
    .line 510
    .line 511
    move-result v2

    .line 512
    if-eqz v2, :cond_17

    .line 513
    .line 514
    goto/16 :goto_d

    .line 515
    .line 516
    :cond_17
    const-string v2, "com.android.settings"

    .line 517
    .line 518
    invoke-virtual {v6, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 519
    .line 520
    .line 521
    move-result v2

    .line 522
    if-nez v2, :cond_1e

    .line 523
    .line 524
    const-string v2, "com.samsung.android.settings"

    .line 525
    .line 526
    invoke-virtual {v6, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 527
    .line 528
    .line 529
    move-result v2

    .line 530
    if-eqz v2, :cond_18

    .line 531
    .line 532
    goto :goto_b

    .line 533
    :cond_18
    const-string v2, "com.samsung.android.email"

    .line 534
    .line 535
    invoke-virtual {v6, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 536
    .line 537
    .line 538
    move-result v2

    .line 539
    if-eqz v2, :cond_19

    .line 540
    .line 541
    invoke-virtual {v1, v15, v0}, Lcom/anagh/openliquid/internal/X0;->E(ILjava/lang/String;)Z

    .line 542
    .line 543
    .line 544
    move-result v0

    .line 545
    if-eqz v0, :cond_20

    .line 546
    .line 547
    :goto_5
    return v15

    .line 548
    :cond_19
    const-string v2, "com.sec.android.app.music"

    .line 549
    .line 550
    invoke-virtual {v6, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 551
    .line 552
    .line 553
    move-result v2

    .line 554
    if-eqz v2, :cond_1a

    .line 555
    .line 556
    invoke-virtual {v1, v13, v0}, Lcom/anagh/openliquid/internal/X0;->E(ILjava/lang/String;)Z

    .line 557
    .line 558
    .line 559
    move-result v0

    .line 560
    if-eqz v0, :cond_20

    .line 561
    .line 562
    :goto_6
    return v13

    .line 563
    :cond_1a
    const-string v2, "com.sec.android.app.sbrowser"

    .line 564
    .line 565
    invoke-virtual {v6, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 566
    .line 567
    .line 568
    move-result v2

    .line 569
    if-eqz v2, :cond_1b

    .line 570
    .line 571
    invoke-virtual {v1, v14, v0}, Lcom/anagh/openliquid/internal/X0;->E(ILjava/lang/String;)Z

    .line 572
    .line 573
    .line 574
    move-result v0

    .line 575
    if-eqz v0, :cond_20

    .line 576
    .line 577
    :goto_7
    return v14

    .line 578
    :cond_1b
    const-string v2, "com.samsung.android.app.notes"

    .line 579
    .line 580
    invoke-virtual {v6, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 581
    .line 582
    .line 583
    move-result v2

    .line 584
    if-eqz v2, :cond_1c

    .line 585
    .line 586
    invoke-virtual {v1, v10, v0}, Lcom/anagh/openliquid/internal/X0;->E(ILjava/lang/String;)Z

    .line 587
    .line 588
    .line 589
    move-result v0

    .line 590
    if-eqz v0, :cond_20

    .line 591
    .line 592
    :goto_8
    return v10

    .line 593
    :cond_1c
    const-string v2, "com.sec.android.app.popupcalculator"

    .line 594
    .line 595
    invoke-virtual {v6, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 596
    .line 597
    .line 598
    move-result v2

    .line 599
    if-eqz v2, :cond_1d

    .line 600
    .line 601
    invoke-virtual {v1, v12, v0}, Lcom/anagh/openliquid/internal/X0;->E(ILjava/lang/String;)Z

    .line 602
    .line 603
    .line 604
    move-result v0

    .line 605
    if-eqz v0, :cond_20

    .line 606
    .line 607
    :goto_9
    return v12

    .line 608
    :cond_1d
    const-string v2, "com.sec.android.app.voicenote"

    .line 609
    .line 610
    invoke-virtual {v6, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 611
    .line 612
    .line 613
    move-result v2

    .line 614
    if-eqz v2, :cond_20

    .line 615
    .line 616
    invoke-virtual {v1, v9, v0}, Lcom/anagh/openliquid/internal/X0;->E(ILjava/lang/String;)Z

    .line 617
    .line 618
    .line 619
    move-result v0

    .line 620
    if-eqz v0, :cond_20

    .line 621
    .line 622
    :goto_a
    return v9

    .line 623
    :cond_1e
    :goto_b
    invoke-virtual {v6, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 624
    .line 625
    .line 626
    move-result v2

    .line 627
    if-nez v2, :cond_20

    .line 628
    .line 629
    invoke-virtual {v6, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 630
    .line 631
    .line 632
    move-result v2

    .line 633
    if-nez v2, :cond_20

    .line 634
    .line 635
    const v2, 0x7f0801a7

    .line 636
    .line 637
    .line 638
    invoke-virtual {v1, v2, v0}, Lcom/anagh/openliquid/internal/X0;->E(ILjava/lang/String;)Z

    .line 639
    .line 640
    .line 641
    move-result v0

    .line 642
    if-eqz v0, :cond_20

    .line 643
    .line 644
    :goto_c
    return v2

    .line 645
    :cond_1f
    :goto_d
    invoke-virtual {v1, v11, v0}, Lcom/anagh/openliquid/internal/X0;->E(ILjava/lang/String;)Z

    .line 646
    .line 647
    .line 648
    move-result v0

    .line 649
    if-eqz v0, :cond_20

    .line 650
    .line 651
    :goto_e
    return v11

    .line 652
    :cond_20
    const-string v0, "com.google.android.apps.tachyon"

    .line 653
    .line 654
    invoke-virtual {v6, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 655
    .line 656
    .line 657
    move-result v0

    .line 658
    if-eqz v0, :cond_21

    .line 659
    .line 660
    const v0, 0x7f08019f

    .line 661
    .line 662
    .line 663
    return v0

    .line 664
    :cond_21
    const-string v0, "com.google.android.apps.nbu.files"

    .line 665
    .line 666
    invoke-virtual {v6, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 667
    .line 668
    .line 669
    move-result v0

    .line 670
    if-nez v0, :cond_24

    .line 671
    .line 672
    const-string v0, "com.sec.android.app.myfiles"

    .line 673
    .line 674
    invoke-virtual {v6, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 675
    .line 676
    .line 677
    move-result v0

    .line 678
    if-nez v0, :cond_24

    .line 679
    .line 680
    const-string v0, "com.mi.android.globalfileexplorer"

    .line 681
    .line 682
    invoke-virtual {v6, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 683
    .line 684
    .line 685
    move-result v0

    .line 686
    if-nez v0, :cond_24

    .line 687
    .line 688
    const-string v0, "com.asus.filemanager"

    .line 689
    .line 690
    invoke-virtual {v6, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 691
    .line 692
    .line 693
    move-result v0

    .line 694
    if-eqz v0, :cond_22

    .line 695
    .line 696
    goto :goto_f

    .line 697
    :cond_22
    const-string v0, "com.google.android.apps.magazines"

    .line 698
    .line 699
    invoke-virtual {v6, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 700
    .line 701
    .line 702
    move-result v0

    .line 703
    if-nez v0, :cond_23

    .line 704
    .line 705
    const-string v0, "com.microsoft.amp.apps.bingnews"

    .line 706
    .line 707
    invoke-virtual {v6, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 708
    .line 709
    .line 710
    move-result v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 711
    if-eqz v0, :cond_26

    .line 712
    .line 713
    :cond_23
    const v0, 0x7f0801a3

    .line 714
    .line 715
    .line 716
    return v0

    .line 717
    :cond_24
    :goto_f
    const v0, 0x7f0801a0

    .line 718
    .line 719
    .line 720
    return v0

    .line 721
    :catchall_2
    move-exception v0

    .line 722
    const/16 v16, 0x0

    .line 723
    .line 724
    :goto_10
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 725
    .line 726
    .line 727
    goto :goto_11

    .line 728
    :cond_25
    const/16 v16, 0x0

    .line 729
    .line 730
    if-lez v0, :cond_26

    .line 731
    .line 732
    return v0

    .line 733
    :cond_26
    :goto_11
    return v16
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
    .line 1856
    .line 1857
    .line 1858
    .line 1859
    .line 1860
    .line 1861
    .line 1862
    .line 1863
    .line 1864
    .line 1865
    .line 1866
    .line 1867
    .line 1868
    .line 1869
    .line 1870
    .line 1871
    .line 1872
    .line 1873
    .line 1874
    .line 1875
    .line 1876
    .line 1877
    .line 1878
    .line 1879
    .line 1880
    .line 1881
    .line 1882
    .line 1883
    .line 1884
    .line 1885
    .line 1886
    .line 1887
    .line 1888
    .line 1889
    .line 1890
    .line 1891
    .line 1892
    .line 1893
    .line 1894
    .line 1895
    .line 1896
    .line 1897
    .line 1898
    .line 1899
    .line 1900
    .line 1901
    .line 1902
    .line 1903
    .line 1904
    .line 1905
    .line 1906
    .line 1907
    .line 1908
    .line 1909
    .line 1910
    .line 1911
    .line 1912
    .line 1913
    .line 1914
    .line 1915
    .line 1916
    .line 1917
    .line 1918
    .line 1919
    .line 1920
    .line 1921
    .line 1922
    .line 1923
    .line 1924
    .line 1925
    .line 1926
    .line 1927
    .line 1928
    .line 1929
    .line 1930
    .line 1931
    .line 1932
    .line 1933
    .line 1934
    .line 1935
    .line 1936
    .line 1937
    .line 1938
    .line 1939
    .line 1940
    .line 1941
    .line 1942
    .line 1943
    .line 1944
    .line 1945
    .line 1946
    .line 1947
    .line 1948
    .line 1949
    .line 1950
    .line 1951
    .line 1952
    .line 1953
    .line 1954
    .line 1955
    .line 1956
    .line 1957
    .line 1958
    .line 1959
    .line 1960
    .line 1961
    .line 1962
    .line 1963
    .line 1964
    .line 1965
    .line 1966
    .line 1967
    .line 1968
    .line 1969
    .line 1970
    .line 1971
    .line 1972
    .line 1973
    .line 1974
    .line 1975
    .line 1976
    .line 1977
    .line 1978
    .line 1979
    .line 1980
    .line 1981
    .line 1982
    .line 1983
    .line 1984
    .line 1985
    .line 1986
    .line 1987
    .line 1988
    .line 1989
    .line 1990
    .line 1991
    .line 1992
    .line 1993
    .line 1994
    .line 1995
    .line 1996
    .line 1997
    .line 1998
    .line 1999
    .line 2000
    .line 2001
    .line 2002
    .line 2003
    .line 2004
    .line 2005
    .line 2006
    .line 2007
    .line 2008
    .line 2009
    .line 2010
    .line 2011
    .line 2012
    .line 2013
    .line 2014
    .line 2015
    .line 2016
    .line 2017
    .line 2018
    .line 2019
    .line 2020
    .line 2021
    .line 2022
    .line 2023
    .line 2024
    .line 2025
    .line 2026
    .line 2027
    .line 2028
    .line 2029
    .line 2030
    .line 2031
    .line 2032
    .line 2033
    .line 2034
    .line 2035
    .line 2036
    .line 2037
    .line 2038
    .line 2039
    .line 2040
    .line 2041
    .line 2042
    .line 2043
    .line 2044
    .line 2045
    .line 2046
    .line 2047
    .line 2048
    .line 2049
    .line 2050
    .line 2051
    .line 2052
    .line 2053
    .line 2054
    .line 2055
    .line 2056
    .line 2057
    .line 2058
    .line 2059
    .line 2060
    .line 2061
    .line 2062
    .line 2063
    .line 2064
    .line 2065
    .line 2066
    .line 2067
    .line 2068
    .line 2069
    .line 2070
    .line 2071
    .line 2072
    .line 2073
    .line 2074
    .line 2075
    .line 2076
    .line 2077
    .line 2078
    .line 2079
    .line 2080
    .line 2081
    .line 2082
    .line 2083
    .line 2084
    .line 2085
    .line 2086
    .line 2087
    .line 2088
    .line 2089
    .line 2090
    .line 2091
    .line 2092
    .line 2093
    .line 2094
    .line 2095
    .line 2096
    .line 2097
    .line 2098
    .line 2099
    .line 2100
    .line 2101
    .line 2102
    .line 2103
    .line 2104
    .line 2105
    .line 2106
    .line 2107
    .line 2108
    .line 2109
    .line 2110
    .line 2111
    .line 2112
    .line 2113
    .line 2114
    .line 2115
    .line 2116
    .line 2117
    .line 2118
    .line 2119
    .line 2120
    .line 2121
    .line 2122
    .line 2123
    .line 2124
    .line 2125
    .line 2126
    .line 2127
    .line 2128
    .line 2129
    .line 2130
    .line 2131
    .line 2132
    .line 2133
    .line 2134
    .line 2135
    .line 2136
    .line 2137
    .line 2138
    .line 2139
    .line 2140
    .line 2141
    .line 2142
    .line 2143
    .line 2144
    .line 2145
    .line 2146
    .line 2147
    .line 2148
    .line 2149
    .line 2150
    .line 2151
    .line 2152
    .line 2153
    .line 2154
    .line 2155
    .line 2156
    .line 2157
    .line 2158
    .line 2159
    .line 2160
    .line 2161
    .line 2162
    .line 2163
    .line 2164
    .line 2165
    .line 2166
    .line 2167
    .line 2168
    .line 2169
    .line 2170
    .line 2171
    .line 2172
    .line 2173
    .line 2174
    .line 2175
    .line 2176
    .line 2177
    .line 2178
    .line 2179
    .line 2180
    .line 2181
    .line 2182
    .line 2183
    .line 2184
    .line 2185
    .line 2186
    .line 2187
    .line 2188
    .line 2189
    .line 2190
    .line 2191
    .line 2192
    .line 2193
    .line 2194
    .line 2195
    .line 2196
    .line 2197
    .line 2198
    .line 2199
    .line 2200
    .line 2201
    .line 2202
    .line 2203
    .line 2204
    .line 2205
    .line 2206
    .line 2207
    .line 2208
    .line 2209
    .line 2210
    .line 2211
    .line 2212
    .line 2213
    .line 2214
    .line 2215
    .line 2216
    .line 2217
    .line 2218
    .line 2219
    .line 2220
    .line 2221
    .line 2222
    .line 2223
    .line 2224
    .line 2225
    .line 2226
    .line 2227
    .line 2228
    .line 2229
    .line 2230
    .line 2231
    .line 2232
    .line 2233
    .line 2234
    .line 2235
    .line 2236
    .line 2237
    .line 2238
    .line 2239
    .line 2240
    .line 2241
    .line 2242
    .line 2243
    .line 2244
    .line 2245
    .line 2246
    .line 2247
    .line 2248
    .line 2249
    .line 2250
    .line 2251
    .line 2252
    .line 2253
    .line 2254
    .line 2255
    .line 2256
    .line 2257
    .line 2258
    .line 2259
    .line 2260
    .line 2261
    .line 2262
    .line 2263
    .line 2264
    .line 2265
    .line 2266
    .line 2267
    .line 2268
    .line 2269
    .line 2270
    .line 2271
    .line 2272
    .line 2273
    .line 2274
    .line 2275
    .line 2276
    .line 2277
    .line 2278
    .line 2279
    .line 2280
    .line 2281
    .line 2282
    .line 2283
    .line 2284
    .line 2285
    .line 2286
    .line 2287
    .line 2288
    .line 2289
    .line 2290
    .line 2291
    .line 2292
    .line 2293
    .line 2294
    .line 2295
    .line 2296
    .line 2297
    .line 2298
    .line 2299
    .line 2300
    .line 2301
    .line 2302
    .line 2303
    .line 2304
    .line 2305
    .line 2306
    .line 2307
    .line 2308
    .line 2309
    .line 2310
    .line 2311
    .line 2312
    .line 2313
    .line 2314
    .line 2315
    .line 2316
    .line 2317
    .line 2318
    .line 2319
    .line 2320
    .line 2321
    .line 2322
    .line 2323
    .line 2324
    .line 2325
    .line 2326
    .line 2327
    .line 2328
    .line 2329
    .line 2330
    .line 2331
    .line 2332
    .line 2333
    .line 2334
    .line 2335
    .line 2336
    .line 2337
    .line 2338
    .line 2339
    .line 2340
    .line 2341
    .line 2342
    .line 2343
    .line 2344
    .line 2345
    .line 2346
    .line 2347
    .line 2348
    .line 2349
    .line 2350
    .line 2351
    .line 2352
    .line 2353
    .line 2354
    .line 2355
    .line 2356
    .line 2357
    .line 2358
    .line 2359
    .line 2360
    .line 2361
    .line 2362
    .line 2363
    .line 2364
    .line 2365
    .line 2366
    .line 2367
    .line 2368
    .line 2369
    .line 2370
    .line 2371
    .line 2372
    .line 2373
    .line 2374
    .line 2375
    .line 2376
    .line 2377
    .line 2378
    .line 2379
    .line 2380
    .line 2381
    .line 2382
    .line 2383
    .line 2384
    .line 2385
    .line 2386
    .line 2387
    .line 2388
    .line 2389
    .line 2390
    .line 2391
    .line 2392
    .line 2393
    .line 2394
    .line 2395
    .line 2396
    .line 2397
    .line 2398
    .line 2399
    .line 2400
    .line 2401
    .line 2402
    .line 2403
    .line 2404
    .line 2405
    .line 2406
    .line 2407
    .line 2408
    .line 2409
    .line 2410
    .line 2411
    .line 2412
    .line 2413
    .line 2414
    .line 2415
    .line 2416
    .line 2417
    .line 2418
    .line 2419
    .line 2420
    .line 2421
    .line 2422
    .line 2423
    .line 2424
    .line 2425
    .line 2426
    .line 2427
    .line 2428
    .line 2429
    .line 2430
    .line 2431
    .line 2432
    .line 2433
    .line 2434
    .line 2435
    .line 2436
    .line 2437
    .line 2438
    .line 2439
    .line 2440
    .line 2441
    .line 2442
    .line 2443
    .line 2444
    .line 2445
    .line 2446
    .line 2447
    .line 2448
    .line 2449
    .line 2450
    .line 2451
    .line 2452
    .line 2453
    .line 2454
    .line 2455
    .line 2456
    .line 2457
    .line 2458
    .line 2459
    .line 2460
    .line 2461
    .line 2462
    .line 2463
    .line 2464
    .line 2465
    .line 2466
    .line 2467
    .line 2468
    .line 2469
    .line 2470
    .line 2471
    .line 2472
    .line 2473
    .line 2474
    .line 2475
    .line 2476
    .line 2477
    .line 2478
    .line 2479
    .line 2480
    .line 2481
    .line 2482
    .line 2483
    .line 2484
    .line 2485
    .line 2486
    .line 2487
    .line 2488
    .line 2489
    .line 2490
    .line 2491
    .line 2492
    .line 2493
    .line 2494
    .line 2495
    .line 2496
    .line 2497
    .line 2498
    .line 2499
    .line 2500
    .line 2501
    .line 2502
    .line 2503
    .line 2504
    .line 2505
    .line 2506
    .line 2507
    .line 2508
    .line 2509
    .line 2510
    .line 2511
    .line 2512
    .line 2513
    .line 2514
    .line 2515
    .line 2516
    .line 2517
    .line 2518
    .line 2519
    .line 2520
    .line 2521
    .line 2522
    .line 2523
    .line 2524
    .line 2525
    .line 2526
    .line 2527
    .line 2528
    .line 2529
    .line 2530
    .line 2531
    .line 2532
    .line 2533
    .line 2534
    .line 2535
    .line 2536
    .line 2537
    .line 2538
    .line 2539
    .line 2540
    .line 2541
    .line 2542
    .line 2543
    .line 2544
    .line 2545
    .line 2546
    .line 2547
    .line 2548
    .line 2549
    .line 2550
    .line 2551
    .line 2552
    .line 2553
    .line 2554
    .line 2555
    .line 2556
    .line 2557
    .line 2558
    .line 2559
    .line 2560
    .line 2561
    .line 2562
    .line 2563
    .line 2564
    .line 2565
    .line 2566
    .line 2567
    .line 2568
    .line 2569
    .line 2570
    .line 2571
    .line 2572
    .line 2573
    .line 2574
    .line 2575
    .line 2576
    .line 2577
    .line 2578
    .line 2579
    .line 2580
    .line 2581
    .line 2582
    .line 2583
    .line 2584
    .line 2585
    .line 2586
    .line 2587
    .line 2588
    .line 2589
    .line 2590
    .line 2591
    .line 2592
    .line 2593
    .line 2594
    .line 2595
    .line 2596
    .line 2597
    .line 2598
    .line 2599
    .line 2600
    .line 2601
    .line 2602
    .line 2603
    .line 2604
    .line 2605
    .line 2606
    .line 2607
    .line 2608
    .line 2609
    .line 2610
    .line 2611
    .line 2612
    .line 2613
    .line 2614
    .line 2615
    .line 2616
    .line 2617
    .line 2618
    .line 2619
    .line 2620
    .line 2621
    .line 2622
    .line 2623
    .line 2624
    .line 2625
    .line 2626
    .line 2627
    .line 2628
    .line 2629
    .line 2630
    .line 2631
    .line 2632
    .line 2633
.end method

.method public final declared-synchronized w(Lcom/anagh/openliquid/internal/compat/f;)Landroid/graphics/Bitmap;
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/compat/f;->b()Landroid/content/ComponentName;

    .line 3
    .line 4
    .line 5
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    monitor-exit p0

    .line 9
    const/4 p1, 0x0

    .line 10
    return-object p1

    .line 11
    :cond_0
    :try_start_1
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/compat/f;->f()Lcom/anagh/openliquid/internal/compat/q;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/compat/f;->b()Landroid/content/ComponentName;

    .line 16
    .line 17
    .line 18
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v6, 0x0

    .line 21
    move-object v1, p0

    .line 22
    move-object v3, p1

    .line 23
    :try_start_2
    invoke-virtual/range {v1 .. v6}, Lcom/anagh/openliquid/internal/X0;->e(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/f;Lcom/anagh/openliquid/internal/compat/q;ZZ)Lcom/anagh/openliquid/internal/T0;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget-object p1, p1, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 28
    .line 29
    if-nez p1, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0, v4}, Lcom/anagh/openliquid/internal/X0;->m(Lcom/anagh/openliquid/internal/compat/q;)Landroid/graphics/Bitmap;

    .line 32
    .line 33
    .line 34
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 35
    :cond_1
    monitor-exit p0

    .line 36
    return-object p1

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    :goto_0
    move-object p1, v0

    .line 39
    goto :goto_1

    .line 40
    :catchall_1
    move-exception v0

    .line 41
    move-object v1, p0

    .line 42
    goto :goto_0

    .line 43
    :goto_1
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 44
    throw p1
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

.method public final y(Ljava/lang/String;)I
    .locals 4

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->f:Ljava/util/HashMap;

    .line 10
    .line 11
    monitor-enter v0

    .line 12
    :try_start_0
    iget-object v2, p0, Lcom/anagh/openliquid/internal/X0;->f:Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-virtual {v2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Ljava/lang/Integer;

    .line 19
    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    monitor-exit v0

    .line 27
    return p1

    .line 28
    :catchall_0
    move-exception p1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    :try_start_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->h:Landroid/content/Context;

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const-string v2, "drawable"

    .line 38
    .line 39
    iget-object v3, p0, Lcom/anagh/openliquid/internal/X0;->h:Landroid/content/Context;

    .line 40
    .line 41
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v0, p1, v2, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_2

    .line 50
    .line 51
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->h:Landroid/content/Context;

    .line 52
    .line 53
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const-string v2, "mipmap"

    .line 58
    .line 59
    iget-object v3, p0, Lcom/anagh/openliquid/internal/X0;->h:Landroid/content/Context;

    .line 60
    .line 61
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-virtual {v0, p1, v2, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 69
    :cond_2
    move v1, v0

    .line 70
    :catchall_1
    iget-object v2, p0, Lcom/anagh/openliquid/internal/X0;->f:Ljava/util/HashMap;

    .line 71
    .line 72
    monitor-enter v2

    .line 73
    :try_start_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/X0;->f:Ljava/util/HashMap;

    .line 74
    .line 75
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    invoke-virtual {v0, p1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    monitor-exit v2

    .line 83
    return v1

    .line 84
    :catchall_2
    move-exception p1

    .line 85
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 86
    throw p1

    .line 87
    :goto_0
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 88
    throw p1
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

.method public final declared-synchronized z(Lcom/anagh/openliquid/internal/c;Lcom/anagh/openliquid/internal/compat/f;)V
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    :try_start_0
    iget-object v0, p1, Lcom/anagh/openliquid/internal/i1;->A:Lcom/anagh/openliquid/internal/compat/q;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    :goto_0
    move-object v4, v0

    .line 7
    goto :goto_1

    .line 8
    :catchall_0
    move-exception v0

    .line 9
    move-object p1, v0

    .line 10
    move-object v1, p0

    .line 11
    goto :goto_3

    .line 12
    :cond_0
    :try_start_1
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/compat/f;->f()Lcom/anagh/openliquid/internal/compat/q;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :goto_1
    iget-object v2, p1, Lcom/anagh/openliquid/internal/c;->E:Landroid/content/ComponentName;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 18
    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v6, 0x0

    .line 21
    move-object v1, p0

    .line 22
    move-object v3, p2

    .line 23
    :try_start_2
    invoke-virtual/range {v1 .. v6}, Lcom/anagh/openliquid/internal/X0;->e(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/f;Lcom/anagh/openliquid/internal/compat/q;ZZ)Lcom/anagh/openliquid/internal/T0;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    iget-object v0, p2, Lcom/anagh/openliquid/internal/T0;->d:Ljava/lang/CharSequence;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/anagh/openliquid/internal/f3;->J(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p1, Lcom/anagh/openliquid/internal/i1;->y:Ljava/lang/CharSequence;

    .line 34
    .line 35
    iget-object v0, p2, Lcom/anagh/openliquid/internal/T0;->a:Landroid/graphics/Bitmap;

    .line 36
    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0, v4}, Lcom/anagh/openliquid/internal/X0;->m(Lcom/anagh/openliquid/internal/compat/q;)Landroid/graphics/Bitmap;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    :cond_1
    iput-object v0, p1, Lcom/anagh/openliquid/internal/c;->C:Landroid/graphics/Bitmap;

    .line 44
    .line 45
    iget-object v0, p2, Lcom/anagh/openliquid/internal/T0;->e:Ljava/lang/CharSequence;

    .line 46
    .line 47
    iput-object v0, p1, Lcom/anagh/openliquid/internal/i1;->z:Ljava/lang/CharSequence;

    .line 48
    .line 49
    iget-boolean p2, p2, Lcom/anagh/openliquid/internal/T0;->f:Z

    .line 50
    .line 51
    iput-boolean p2, p1, Lcom/anagh/openliquid/internal/c;->D:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 52
    .line 53
    monitor-exit p0

    .line 54
    return-void

    .line 55
    :catchall_1
    move-exception v0

    .line 56
    :goto_2
    move-object p1, v0

    .line 57
    goto :goto_3

    .line 58
    :catchall_2
    move-exception v0

    .line 59
    move-object v1, p0

    .line 60
    goto :goto_2

    .line 61
    :goto_3
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 62
    throw p1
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
