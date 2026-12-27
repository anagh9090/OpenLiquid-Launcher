.class public final Lcom/anagh/openliquid/internal/c;
.super Lcom/anagh/openliquid/internal/i1;
.source "SourceFile"


# instance fields
.field public final B:Landroid/content/Intent;

.field public C:Landroid/graphics/Bitmap;

.field public D:Z

.field public final E:Landroid/content/ComponentName;

.field public final F:Landroid/content/pm/ApplicationInfo;

.field public final G:I

.field public H:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/anagh/openliquid/internal/compat/f;Lcom/anagh/openliquid/internal/compat/q;Lcom/anagh/openliquid/internal/X0;)V
    .locals 7

    .line 1
    invoke-static {p1}, Lcom/anagh/openliquid/internal/compat/r;->e(Landroid/content/Context;)Lcom/anagh/openliquid/internal/compat/r;

    move-result-object v0

    invoke-virtual {v0, p3}, Lcom/anagh/openliquid/internal/compat/r;->j(Lcom/anagh/openliquid/internal/compat/q;)Z

    move-result v6

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    .line 2
    invoke-direct/range {v1 .. v6}, Lcom/anagh/openliquid/internal/c;-><init>(Landroid/content/Context;Lcom/anagh/openliquid/internal/compat/f;Lcom/anagh/openliquid/internal/compat/q;Lcom/anagh/openliquid/internal/X0;Z)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/anagh/openliquid/internal/compat/f;Lcom/anagh/openliquid/internal/compat/q;Lcom/anagh/openliquid/internal/X0;Z)V
    .locals 2

    .line 3
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/i1;-><init>()V

    const/4 v0, 0x0

    .line 4
    iput v0, p0, Lcom/anagh/openliquid/internal/c;->G:I

    .line 5
    iput v0, p0, Lcom/anagh/openliquid/internal/c;->H:I

    .line 6
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/compat/f;->a()Landroid/content/pm/ApplicationInfo;

    move-result-object v0

    iput-object v0, p0, Lcom/anagh/openliquid/internal/c;->F:Landroid/content/pm/ApplicationInfo;

    .line 7
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/compat/f;->b()Landroid/content/ComponentName;

    move-result-object v0

    iput-object v0, p0, Lcom/anagh/openliquid/internal/c;->E:Landroid/content/ComponentName;

    const-wide/16 v0, -0x1

    .line 8
    iput-wide v0, p0, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 9
    invoke-static {p2}, Lcom/anagh/openliquid/internal/c;->g(Lcom/anagh/openliquid/internal/compat/f;)I

    move-result v0

    iput v0, p0, Lcom/anagh/openliquid/internal/c;->G:I

    .line 10
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/compat/f;->a()Landroid/content/pm/ApplicationInfo;

    move-result-object v0

    invoke-static {v0}, Lw3/j0;->t(Landroid/content/pm/ApplicationInfo;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 11
    iget v0, p0, Lcom/anagh/openliquid/internal/c;->H:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Lcom/anagh/openliquid/internal/c;->H:I

    :cond_0
    if-eqz p5, :cond_1

    .line 12
    iget p5, p0, Lcom/anagh/openliquid/internal/c;->H:I

    or-int/lit8 p5, p5, 0x8

    iput p5, p0, Lcom/anagh/openliquid/internal/c;->H:I

    .line 13
    :cond_1
    invoke-virtual {p4, p0, p2}, Lcom/anagh/openliquid/internal/X0;->z(Lcom/anagh/openliquid/internal/c;Lcom/anagh/openliquid/internal/compat/f;)V

    .line 14
    invoke-static {p1, p2, p3}, Lcom/anagh/openliquid/internal/c;->h(Landroid/content/Context;Lcom/anagh/openliquid/internal/compat/f;Lcom/anagh/openliquid/internal/compat/q;)Landroid/content/Intent;

    move-result-object p1

    iput-object p1, p0, Lcom/anagh/openliquid/internal/c;->B:Landroid/content/Intent;

    .line 15
    iput-object p3, p0, Lcom/anagh/openliquid/internal/i1;->A:Lcom/anagh/openliquid/internal/compat/q;

    return-void
.end method

.method public static f(Ljava/util/ArrayList;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    if-ge v1, v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    add-int/lit8 v1, v1, 0x1

    .line 16
    .line 17
    check-cast v2, Lcom/anagh/openliquid/internal/c;

    .line 18
    .line 19
    iget-object v3, v2, Lcom/anagh/openliquid/internal/i1;->y:Ljava/lang/CharSequence;

    .line 20
    .line 21
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    iget-object v3, v2, Lcom/anagh/openliquid/internal/c;->C:Landroid/graphics/Bitmap;

    .line 25
    .line 26
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    iget-object v2, v2, Lcom/anagh/openliquid/internal/c;->E:Landroid/content/ComponentName;

    .line 30
    .line 31
    invoke-virtual {v2}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    return-void
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public static g(Lcom/anagh/openliquid/internal/compat/f;)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/compat/f;->a()Landroid/content/pm/ApplicationInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget p0, p0, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 6
    .line 7
    and-int/lit8 v0, p0, 0x1

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    and-int/lit16 p0, p0, 0x80

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x3

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_1
    const/4 p0, 0x0

    .line 20
    return p0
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

.method public static h(Landroid/content/Context;Lcom/anagh/openliquid/internal/compat/f;Lcom/anagh/openliquid/internal/compat/q;)Landroid/content/Intent;
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/anagh/openliquid/internal/compat/r;->e(Landroid/content/Context;)Lcom/anagh/openliquid/internal/compat/r;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/compat/r;->f(Lcom/anagh/openliquid/internal/compat/q;)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    new-instance p0, Landroid/content/Intent;

    .line 10
    .line 11
    const-string p2, "android.intent.action.MAIN"

    .line 12
    .line 13
    invoke-direct {p0, p2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p2, "android.intent.category.LAUNCHER"

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/compat/f;->b()Landroid/content/ComponentName;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0, p1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    const/high16 p1, 0x10200000

    .line 31
    .line 32
    invoke-virtual {p0, p1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    const-string p1, "profile"

    .line 37
    .line 38
    invoke-virtual {p0, p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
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


# virtual methods
.method public final b()Landroid/content/Intent;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/c;->B:Landroid/content/Intent;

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

.method public final c()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/c;->H:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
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

.method public final i()Lcom/anagh/openliquid/internal/W2;
    .locals 6

    .line 1
    new-instance v0, Lcom/anagh/openliquid/internal/W2;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const-wide/16 v1, -0x1

    .line 7
    .line 8
    iput-wide v1, v0, Lcom/anagh/openliquid/internal/i1;->k:J

    .line 9
    .line 10
    iput-wide v1, v0, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 11
    .line 12
    iput-wide v1, v0, Lcom/anagh/openliquid/internal/i1;->n:J

    .line 13
    .line 14
    const/4 v1, -0x1

    .line 15
    iput v1, v0, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 16
    .line 17
    iput v1, v0, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    iput v1, v0, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 21
    .line 22
    iput v1, v0, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 23
    .line 24
    iput v1, v0, Lcom/anagh/openliquid/internal/i1;->s:I

    .line 25
    .line 26
    iput v1, v0, Lcom/anagh/openliquid/internal/i1;->t:I

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    iput v1, v0, Lcom/anagh/openliquid/internal/i1;->u:I

    .line 30
    .line 31
    iput v1, v0, Lcom/anagh/openliquid/internal/i1;->w:I

    .line 32
    .line 33
    iput-boolean v1, v0, Lcom/anagh/openliquid/internal/i1;->x:Z

    .line 34
    .line 35
    invoke-virtual {v0, p0}, Lcom/anagh/openliquid/internal/i1;->a(Lcom/anagh/openliquid/internal/i1;)V

    .line 36
    .line 37
    .line 38
    sget-object v2, Lcom/anagh/openliquid/internal/LauncherModel;->A:Landroid/os/HandlerThread;

    .line 39
    .line 40
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    new-instance v2, Ljava/lang/Throwable;

    .line 44
    .line 45
    invoke-direct {v2}, Ljava/lang/Throwable;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    iget-wide v3, v0, Lcom/anagh/openliquid/internal/i1;->k:J

    .line 53
    .line 54
    new-instance v5, Lcom/google/android/gms/internal/ads/n;

    .line 55
    .line 56
    invoke-direct {v5, v3, v4, v0, v2}, Lcom/google/android/gms/internal/ads/n;-><init>(JLcom/anagh/openliquid/internal/i1;[Ljava/lang/StackTraceElement;)V

    .line 57
    .line 58
    .line 59
    invoke-static {v5}, Lcom/anagh/openliquid/internal/LauncherModel;->A(Ljava/lang/Runnable;)V

    .line 60
    .line 61
    .line 62
    iput v1, v0, Lcom/anagh/openliquid/internal/W2;->H:I

    .line 63
    .line 64
    iput v1, v0, Lcom/anagh/openliquid/internal/W2;->K:I

    .line 65
    .line 66
    iget-object v2, p0, Lcom/anagh/openliquid/internal/i1;->y:Ljava/lang/CharSequence;

    .line 67
    .line 68
    invoke-static {v2}, Lcom/anagh/openliquid/internal/f3;->J(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    iput-object v2, v0, Lcom/anagh/openliquid/internal/i1;->y:Ljava/lang/CharSequence;

    .line 73
    .line 74
    new-instance v2, Landroid/content/Intent;

    .line 75
    .line 76
    iget-object v3, p0, Lcom/anagh/openliquid/internal/c;->B:Landroid/content/Intent;

    .line 77
    .line 78
    invoke-direct {v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    .line 79
    .line 80
    .line 81
    iput-object v2, v0, Lcom/anagh/openliquid/internal/W2;->B:Landroid/content/Intent;

    .line 82
    .line 83
    iput-boolean v1, v0, Lcom/anagh/openliquid/internal/W2;->C:Z

    .line 84
    .line 85
    iget v1, p0, Lcom/anagh/openliquid/internal/c;->G:I

    .line 86
    .line 87
    iput v1, v0, Lcom/anagh/openliquid/internal/W2;->K:I

    .line 88
    .line 89
    iget v1, p0, Lcom/anagh/openliquid/internal/c;->H:I

    .line 90
    .line 91
    iput v1, v0, Lcom/anagh/openliquid/internal/W2;->H:I

    .line 92
    .line 93
    return-object v0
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

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "ApplicationInfo(title="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/anagh/openliquid/internal/i1;->y:Ljava/lang/CharSequence;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, " id="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-wide v1, p0, Lcom/anagh/openliquid/internal/i1;->k:J

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, " type="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget v1, p0, Lcom/anagh/openliquid/internal/i1;->l:I

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, " container="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-wide v1, p0, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 39
    .line 40
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, " screen="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-wide v1, p0, Lcom/anagh/openliquid/internal/i1;->n:J

    .line 49
    .line 50
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, " cellX="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget v1, p0, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, " cellY="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget v1, p0, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, " spanX="

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget v1, p0, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v1, " spanY="

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget v1, p0, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v1, " dropPos="

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const/4 v1, 0x0

    .line 99
    invoke-static {v1}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string v1, " user="

    .line 107
    .line 108
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    iget-object v1, p0, Lcom/anagh/openliquid/internal/i1;->A:Lcom/anagh/openliquid/internal/compat/q;

    .line 112
    .line 113
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const-string v1, ")"

    .line 117
    .line 118
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    return-object v0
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
