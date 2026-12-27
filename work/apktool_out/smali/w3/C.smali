.class public final Lw3/C;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/hardware/SensorEventListener;


# instance fields
.field public final a:Landroid/hardware/SensorManager;

.field public final b:Landroid/hardware/Sensor;

.field public final c:I

.field public final d:Lw3/B;

.field public final e:[F

.field public f:Z

.field public g:Z

.field public h:F

.field public i:F

.field public j:J

.field public k:J


# direct methods
.method public constructor <init>(Landroid/content/Context;Lw3/B;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x9

    .line 5
    .line 6
    new-array v0, v0, [F

    .line 7
    .line 8
    iput-object v0, p0, Lw3/C;->e:[F

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Lw3/C;->f:Z

    .line 12
    .line 13
    iput-boolean v0, p0, Lw3/C;->g:Z

    .line 14
    .line 15
    const/high16 v0, 0x42340000    # 45.0f

    .line 16
    .line 17
    iput v0, p0, Lw3/C;->h:F

    .line 18
    .line 19
    const v0, -0x3b864000    # -999.0f

    .line 20
    .line 21
    .line 22
    iput v0, p0, Lw3/C;->i:F

    .line 23
    .line 24
    const-wide/16 v0, 0x0

    .line 25
    .line 26
    iput-wide v0, p0, Lw3/C;->j:J

    .line 27
    .line 28
    iput-wide v0, p0, Lw3/C;->k:J

    .line 29
    .line 30
    iput-object p2, p0, Lw3/C;->d:Lw3/B;

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    :try_start_0
    const-string p2, "sensor"

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Landroid/hardware/SensorManager;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    const/4 p1, 0x0

    .line 46
    :goto_0
    iput-object p1, p0, Lw3/C;->a:Landroid/hardware/SensorManager;

    .line 47
    .line 48
    invoke-static {p1}, Lw3/C;->d(Landroid/hardware/SensorManager;)Landroid/hardware/Sensor;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iput-object p1, p0, Lw3/C;->b:Landroid/hardware/Sensor;

    .line 53
    .line 54
    if-eqz p1, :cond_0

    .line 55
    .line 56
    invoke-virtual {p1}, Landroid/hardware/Sensor;->getType()I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    goto :goto_1

    .line 61
    :cond_0
    const/4 p1, -0x1

    .line 62
    :goto_1
    iput p1, p0, Lw3/C;->c:I

    .line 63
    .line 64
    return-void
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

.method public static a(FF)F
    .locals 2

    .line 1
    mul-float v0, p0, p0

    .line 2
    .line 3
    mul-float v1, p1, p1

    .line 4
    .line 5
    add-float/2addr v1, v0

    .line 6
    const v0, 0x3becbfb2    # 0.0072250003f

    .line 7
    .line 8
    .line 9
    cmpg-float v0, v1, v0

    .line 10
    .line 11
    if-gez v0, :cond_0

    .line 12
    .line 13
    const/high16 p0, -0x40800000    # -1.0f

    .line 14
    .line 15
    return p0

    .line 16
    :cond_0
    float-to-double v0, p1

    .line 17
    neg-float p0, p0

    .line 18
    float-to-double p0, p0

    .line 19
    invoke-static {v0, v1, p0, p1}, Ljava/lang/Math;->atan2(DD)D

    .line 20
    .line 21
    .line 22
    move-result-wide p0

    .line 23
    invoke-static {p0, p1}, Ljava/lang/Math;->toDegrees(D)D

    .line 24
    .line 25
    .line 26
    move-result-wide p0

    .line 27
    double-to-float p0, p0

    .line 28
    invoke-static {p0}, Lw3/C;->c(F)F

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    return p0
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

.method public static b(Landroid/app/Activity;)Z
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "sensor"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Landroid/hardware/SensorManager;

    .line 12
    .line 13
    invoke-static {p0}, Lw3/C;->d(Landroid/hardware/SensorManager;)Landroid/hardware/Sensor;

    .line 14
    .line 15
    .line 16
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    const/4 p0, 0x1

    .line 20
    return p0

    .line 21
    :catchall_0
    :cond_0
    const/4 p0, 0x0

    .line 22
    return p0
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

.method public static c(F)F
    .locals 2

    .line 1
    const/high16 v0, 0x43b40000    # 360.0f

    .line 2
    .line 3
    rem-float/2addr p0, v0

    .line 4
    const/4 v1, 0x0

    .line 5
    cmpg-float v1, p0, v1

    .line 6
    .line 7
    if-gez v1, :cond_0

    .line 8
    .line 9
    add-float/2addr p0, v0

    .line 10
    :cond_0
    return p0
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

.method public static d(Landroid/hardware/SensorManager;)Landroid/hardware/Sensor;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    const/16 v0, 0xf

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/hardware/SensorManager;->getDefaultSensor(I)Landroid/hardware/Sensor;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_1
    const/16 v0, 0xb

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/hardware/SensorManager;->getDefaultSensor(I)Landroid/hardware/Sensor;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_2
    const/16 v0, 0x9

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Landroid/hardware/SensorManager;->getDefaultSensor(I)Landroid/hardware/Sensor;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    return-object v0

    .line 32
    :cond_3
    const/4 v0, 0x4

    .line 33
    invoke-virtual {p0, v0}, Landroid/hardware/SensorManager;->getDefaultSensor(I)Landroid/hardware/Sensor;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
    .line 38
    .line 39
.end method


# virtual methods
.method public final e()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lw3/C;->f:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lw3/C;->a:Landroid/hardware/SensorManager;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v1, p0, Lw3/C;->b:Landroid/hardware/Sensor;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-wide/16 v2, 0x0

    .line 15
    .line 16
    :try_start_0
    iput-wide v2, p0, Lw3/C;->k:J

    .line 17
    .line 18
    iput-wide v2, p0, Lw3/C;->j:J

    .line 19
    .line 20
    const/4 v2, 0x2

    .line 21
    invoke-virtual {v0, p0, v1, v2}, Landroid/hardware/SensorManager;->registerListener(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iput-boolean v0, p0, Lw3/C;->f:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    return-void

    .line 28
    :catchall_0
    const/4 v0, 0x0

    .line 29
    iput-boolean v0, p0, Lw3/C;->f:Z

    .line 30
    .line 31
    :cond_1
    :goto_0
    return-void
    .line 32
    .line 33
.end method

.method public final f()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lw3/C;->f:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lw3/C;->f:Z

    .line 8
    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    iput-wide v0, p0, Lw3/C;->k:J

    .line 12
    .line 13
    iget-object v0, p0, Lw3/C;->a:Landroid/hardware/SensorManager;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    :try_start_0
    invoke-virtual {v0, p0}, Landroid/hardware/SensorManager;->unregisterListener(Landroid/hardware/SensorEventListener;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    :catchall_0
    :cond_1
    :goto_0
    return-void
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

.method public final onAccuracyChanged(Landroid/hardware/Sensor;I)V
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

.method public final onSensorChanged(Landroid/hardware/SensorEvent;)V
    .locals 13

    .line 1
    iget-boolean v0, p0, Lw3/C;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_11

    .line 4
    .line 5
    if-eqz p1, :cond_11

    .line 6
    .line 7
    iget-object v0, p1, Landroid/hardware/SensorEvent;->values:[F

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto/16 :goto_3

    .line 12
    .line 13
    :cond_0
    const/16 v1, 0xf

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    const/4 v3, 0x3

    .line 17
    const/4 v4, 0x0

    .line 18
    iget v5, p0, Lw3/C;->c:I

    .line 19
    .line 20
    if-eq v5, v1, :cond_9

    .line 21
    .line 22
    const/16 v1, 0xb

    .line 23
    .line 24
    if-ne v5, v1, :cond_1

    .line 25
    .line 26
    goto/16 :goto_0

    .line 27
    .line 28
    :cond_1
    const/16 v1, 0x9

    .line 29
    .line 30
    const/4 v6, 0x0

    .line 31
    if-ne v5, v1, :cond_4

    .line 32
    .line 33
    array-length p1, v0

    .line 34
    if-ge p1, v3, :cond_2

    .line 35
    .line 36
    goto/16 :goto_3

    .line 37
    .line 38
    :cond_2
    aget p1, v0, v6

    .line 39
    .line 40
    aget v1, v0, v2

    .line 41
    .line 42
    const/4 v3, 0x2

    .line 43
    aget v0, v0, v3

    .line 44
    .line 45
    mul-float v3, p1, p1

    .line 46
    .line 47
    mul-float v5, v1, v1

    .line 48
    .line 49
    add-float/2addr v5, v3

    .line 50
    mul-float v0, v0, v0

    .line 51
    .line 52
    add-float/2addr v0, v5

    .line 53
    float-to-double v5, v0

    .line 54
    invoke-static {v5, v6}, Ljava/lang/Math;->sqrt(D)D

    .line 55
    .line 56
    .line 57
    move-result-wide v5

    .line 58
    double-to-float v0, v5

    .line 59
    const v3, 0x3a83126f    # 0.001f

    .line 60
    .line 61
    .line 62
    cmpg-float v3, v0, v3

    .line 63
    .line 64
    if-gez v3, :cond_3

    .line 65
    .line 66
    goto/16 :goto_3

    .line 67
    .line 68
    :cond_3
    div-float/2addr p1, v0

    .line 69
    div-float/2addr v1, v0

    .line 70
    invoke-static {p1, v1}, Lw3/C;->a(FF)F

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    cmpg-float v0, p1, v4

    .line 75
    .line 76
    if-gez v0, :cond_b

    .line 77
    .line 78
    goto/16 :goto_3

    .line 79
    .line 80
    :cond_4
    const/4 v1, 0x4

    .line 81
    if-ne v5, v1, :cond_11

    .line 82
    .line 83
    array-length v1, v0

    .line 84
    if-ge v1, v3, :cond_5

    .line 85
    .line 86
    goto/16 :goto_3

    .line 87
    .line 88
    :cond_5
    iget-wide v7, p0, Lw3/C;->k:J

    .line 89
    .line 90
    const-wide/16 v9, 0x0

    .line 91
    .line 92
    cmp-long v1, v7, v9

    .line 93
    .line 94
    if-nez v1, :cond_6

    .line 95
    .line 96
    iget-wide v0, p1, Landroid/hardware/SensorEvent;->timestamp:J

    .line 97
    .line 98
    iput-wide v0, p0, Lw3/C;->k:J

    .line 99
    .line 100
    return-void

    .line 101
    :cond_6
    iget-wide v9, p1, Landroid/hardware/SensorEvent;->timestamp:J

    .line 102
    .line 103
    sub-long v7, v9, v7

    .line 104
    .line 105
    long-to-float p1, v7

    .line 106
    const v1, 0x3089705f    # 1.0E-9f

    .line 107
    .line 108
    .line 109
    mul-float p1, p1, v1

    .line 110
    .line 111
    iput-wide v9, p0, Lw3/C;->k:J

    .line 112
    .line 113
    cmpg-float v1, p1, v4

    .line 114
    .line 115
    if-lez v1, :cond_11

    .line 116
    .line 117
    const v1, 0x3e4ccccd    # 0.2f

    .line 118
    .line 119
    .line 120
    cmpl-float v1, p1, v1

    .line 121
    .line 122
    if-lez v1, :cond_7

    .line 123
    .line 124
    goto/16 :goto_3

    .line 125
    .line 126
    :cond_7
    aget v1, v0, v2

    .line 127
    .line 128
    const/high16 v3, 0x42be0000    # 95.0f

    .line 129
    .line 130
    mul-float v1, v1, v3

    .line 131
    .line 132
    aget v0, v0, v6

    .line 133
    .line 134
    const/high16 v3, 0x42820000    # 65.0f

    .line 135
    .line 136
    mul-float v0, v0, v3

    .line 137
    .line 138
    add-float/2addr v0, v1

    .line 139
    mul-float v0, v0, p1

    .line 140
    .line 141
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    const v1, 0x3d4ccccd    # 0.05f

    .line 146
    .line 147
    .line 148
    cmpg-float p1, p1, v1

    .line 149
    .line 150
    if-gez p1, :cond_8

    .line 151
    .line 152
    goto/16 :goto_3

    .line 153
    .line 154
    :cond_8
    iget p1, p0, Lw3/C;->h:F

    .line 155
    .line 156
    add-float/2addr p1, v0

    .line 157
    invoke-static {p1}, Lw3/C;->c(F)F

    .line 158
    .line 159
    .line 160
    move-result p1

    .line 161
    goto :goto_1

    .line 162
    :cond_9
    :goto_0
    array-length p1, v0

    .line 163
    if-ge p1, v3, :cond_a

    .line 164
    .line 165
    goto/16 :goto_3

    .line 166
    .line 167
    :cond_a
    iget-object p1, p0, Lw3/C;->e:[F

    .line 168
    .line 169
    invoke-static {p1, v0}, Landroid/hardware/SensorManager;->getRotationMatrixFromVector([F[F)V

    .line 170
    .line 171
    .line 172
    const/4 v0, 0x6

    .line 173
    aget v0, p1, v0

    .line 174
    .line 175
    const/4 v1, 0x7

    .line 176
    aget p1, p1, v1

    .line 177
    .line 178
    invoke-static {v0, p1}, Lw3/C;->a(FF)F

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    cmpg-float v0, p1, v4

    .line 183
    .line 184
    if-gez v0, :cond_b

    .line 185
    .line 186
    goto :goto_3

    .line 187
    :cond_b
    :goto_1
    iget-boolean v0, p0, Lw3/C;->g:Z

    .line 188
    .line 189
    const/high16 v1, -0x3ccc0000    # -180.0f

    .line 190
    .line 191
    const/high16 v3, 0x43340000    # 180.0f

    .line 192
    .line 193
    const/high16 v5, 0x43b40000    # 360.0f

    .line 194
    .line 195
    const/high16 v6, 0x44070000    # 540.0f

    .line 196
    .line 197
    if-nez v0, :cond_c

    .line 198
    .line 199
    iput p1, p0, Lw3/C;->h:F

    .line 200
    .line 201
    iput-boolean v2, p0, Lw3/C;->g:Z

    .line 202
    .line 203
    goto :goto_2

    .line 204
    :cond_c
    iget v0, p0, Lw3/C;->h:F

    .line 205
    .line 206
    sub-float/2addr p1, v0

    .line 207
    add-float/2addr p1, v6

    .line 208
    rem-float/2addr p1, v5

    .line 209
    sub-float/2addr p1, v3

    .line 210
    cmpg-float v2, p1, v1

    .line 211
    .line 212
    if-gez v2, :cond_d

    .line 213
    .line 214
    add-float/2addr p1, v5

    .line 215
    :cond_d
    const v2, 0x3e6147ae    # 0.22f

    .line 216
    .line 217
    .line 218
    mul-float p1, p1, v2

    .line 219
    .line 220
    add-float/2addr p1, v0

    .line 221
    invoke-static {p1}, Lw3/C;->c(F)F

    .line 222
    .line 223
    .line 224
    move-result p1

    .line 225
    iput p1, p0, Lw3/C;->h:F

    .line 226
    .line 227
    :goto_2
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 228
    .line 229
    .line 230
    move-result-wide v7

    .line 231
    iget-wide v9, p0, Lw3/C;->j:J

    .line 232
    .line 233
    sub-long v9, v7, v9

    .line 234
    .line 235
    const-wide/16 v11, 0x21

    .line 236
    .line 237
    cmp-long p1, v9, v11

    .line 238
    .line 239
    if-gez p1, :cond_e

    .line 240
    .line 241
    goto :goto_3

    .line 242
    :cond_e
    iget p1, p0, Lw3/C;->i:F

    .line 243
    .line 244
    cmpl-float v0, p1, v4

    .line 245
    .line 246
    if-ltz v0, :cond_10

    .line 247
    .line 248
    iget v0, p0, Lw3/C;->h:F

    .line 249
    .line 250
    sub-float/2addr v0, p1

    .line 251
    add-float/2addr v0, v6

    .line 252
    rem-float/2addr v0, v5

    .line 253
    sub-float/2addr v0, v3

    .line 254
    cmpg-float p1, v0, v1

    .line 255
    .line 256
    if-gez p1, :cond_f

    .line 257
    .line 258
    add-float/2addr v0, v5

    .line 259
    :cond_f
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 260
    .line 261
    .line 262
    move-result p1

    .line 263
    const v0, 0x3fe66666    # 1.8f

    .line 264
    .line 265
    .line 266
    cmpg-float p1, p1, v0

    .line 267
    .line 268
    if-gez p1, :cond_10

    .line 269
    .line 270
    goto :goto_3

    .line 271
    :cond_10
    iput-wide v7, p0, Lw3/C;->j:J

    .line 272
    .line 273
    iget p1, p0, Lw3/C;->h:F

    .line 274
    .line 275
    iput p1, p0, Lw3/C;->i:F

    .line 276
    .line 277
    iget-object v0, p0, Lw3/C;->d:Lw3/B;

    .line 278
    .line 279
    invoke-interface {v0, p1}, Lw3/B;->a(F)V

    .line 280
    .line 281
    .line 282
    :cond_11
    :goto_3
    return-void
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
