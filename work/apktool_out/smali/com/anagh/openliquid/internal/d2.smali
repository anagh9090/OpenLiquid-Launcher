.class public final Lcom/anagh/openliquid/internal/d2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/app/backup/BackupHelper;


# static fields
.field public static final r:[Ljava/lang/String;

.field public static final s:[Ljava/lang/String;


# instance fields
.field public final a:Lcom/anagh/openliquid/internal/LauncherBackupAgentHelper;

.field public final b:Ljava/util/HashSet;

.field public final c:Ljava/util/ArrayList;

.field public final d:[Lcom/anagh/openliquid/internal/J0;

.field public final e:J

.field public f:Landroid/app/backup/BackupManager;

.field public g:[B

.field public h:J

.field public i:Z

.field public j:Lcom/anagh/openliquid/internal/X0;

.field public k:Lk3/b;

.field public l:Lcom/anagh/openliquid/internal/g1;

.field public m:Lk3/b;

.field public final n:Ljava/util/HashSet;

.field public o:Z

.field public p:I

.field public q:I


# direct methods
.method static constructor <clinit>()V
    .locals 20

    .line 1
    const-string v18, "profileId"

    .line 2
    .line 3
    const-string v19, "rank"

    .line 4
    .line 5
    const-string v1, "_id"

    .line 6
    .line 7
    const-string v2, "modified"

    .line 8
    .line 9
    const-string v3, "intent"

    .line 10
    .line 11
    const-string v4, "appWidgetProvider"

    .line 12
    .line 13
    const-string v5, "appWidgetId"

    .line 14
    .line 15
    const-string v6, "cellX"

    .line 16
    .line 17
    const-string v7, "cellY"

    .line 18
    .line 19
    const-string v8, "container"

    .line 20
    .line 21
    const-string v9, "icon"

    .line 22
    .line 23
    const-string v10, "iconPackage"

    .line 24
    .line 25
    const-string v11, "iconResource"

    .line 26
    .line 27
    const-string v12, "iconType"

    .line 28
    .line 29
    const-string v13, "itemType"

    .line 30
    .line 31
    const-string v14, "screen"

    .line 32
    .line 33
    const-string v15, "spanX"

    .line 34
    .line 35
    const-string v16, "spanY"

    .line 36
    .line 37
    const-string v17, "title"

    .line 38
    .line 39
    filled-new-array/range {v1 .. v19}, [Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sput-object v0, Lcom/anagh/openliquid/internal/d2;->r:[Ljava/lang/String;

    .line 44
    .line 45
    const-string v0, "modified"

    .line 46
    .line 47
    const-string v1, "screenRank"

    .line 48
    .line 49
    const-string v2, "_id"

    .line 50
    .line 51
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lcom/anagh/openliquid/internal/d2;->s:[Ljava/lang/String;

    .line 56
    .line 57
    return-void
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

.method public constructor <init>(Lcom/anagh/openliquid/internal/LauncherBackupAgentHelper;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x200

    .line 5
    .line 6
    new-array v0, v0, [B

    .line 7
    .line 8
    iput-object v0, p0, Lcom/anagh/openliquid/internal/d2;->g:[B

    .line 9
    .line 10
    new-instance v0, Ljava/util/HashSet;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/anagh/openliquid/internal/d2;->n:Ljava/util/HashSet;

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    iput v0, p0, Lcom/anagh/openliquid/internal/d2;->p:I

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    iput v1, p0, Lcom/anagh/openliquid/internal/d2;->q:I

    .line 22
    .line 23
    iput-object p1, p0, Lcom/anagh/openliquid/internal/d2;->a:Lcom/anagh/openliquid/internal/LauncherBackupAgentHelper;

    .line 24
    .line 25
    new-instance v1, Ljava/util/HashSet;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v1, p0, Lcom/anagh/openliquid/internal/d2;->b:Ljava/util/HashSet;

    .line 31
    .line 32
    new-instance v1, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v1, p0, Lcom/anagh/openliquid/internal/d2;->c:Ljava/util/ArrayList;

    .line 38
    .line 39
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/d2;->o:Z

    .line 40
    .line 41
    const/4 v0, 0x7

    .line 42
    new-array v0, v0, [Lcom/anagh/openliquid/internal/J0;

    .line 43
    .line 44
    iput-object v0, p0, Lcom/anagh/openliquid/internal/d2;->d:[Lcom/anagh/openliquid/internal/J0;

    .line 45
    .line 46
    invoke-static {p1}, Lcom/anagh/openliquid/internal/compat/r;->e(Landroid/content/Context;)Lcom/anagh/openliquid/internal/compat/r;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-static {}, Lcom/anagh/openliquid/internal/compat/q;->b()Lcom/anagh/openliquid/internal/compat/q;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/compat/r;->f(Lcom/anagh/openliquid/internal/compat/q;)J

    .line 55
    .line 56
    .line 57
    move-result-wide v0

    .line 58
    iput-wide v0, p0, Lcom/anagh/openliquid/internal/d2;->e:J

    .line 59
    .line 60
    return-void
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

.method public static d(Ljava/lang/String;)Lk3/e;
    .locals 7

    .line 1
    const-string v0, "invalid key read from stream"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    invoke-static {p0, v1}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 5
    .line 6
    .line 7
    move-result-object v1
    :try_end_0
    .catch Lf3/c; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1

    .line 8
    :try_start_1
    new-instance v2, Lk3/e;

    .line 9
    .line 10
    invoke-direct {v2}, Lk3/e;-><init>()V

    .line 11
    .line 12
    .line 13
    array-length v3, v1

    .line 14
    invoke-static {v2, v1, v3}, Lf3/d;->c(Lf3/d;[BI)V
    :try_end_1
    .catch Lf3/c; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0

    .line 15
    .line 16
    .line 17
    :try_start_2
    iget-wide v3, v2, Lk3/e;->e:J

    .line 18
    .line 19
    invoke-static {v2}, Lcom/anagh/openliquid/internal/d2;->g(Lk3/e;)J

    .line 20
    .line 21
    .line 22
    move-result-wide v5

    .line 23
    cmp-long v1, v3, v5

    .line 24
    .line 25
    if-nez v1, :cond_0

    .line 26
    .line 27
    return-object v2

    .line 28
    :cond_0
    new-instance v1, LX0/c;

    .line 29
    .line 30
    new-instance v2, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0
    :try_end_2
    .catch Lf3/c; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_1

    .line 42
    :try_start_3
    invoke-direct {v1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V
    :try_end_3
    .catch Lf3/c; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_0

    .line 43
    .line 44
    .line 45
    :try_start_4
    throw v1
    :try_end_4
    .catch Lf3/c; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_4 .. :try_end_4} :catch_1

    .line 46
    :catch_0
    move-exception p0

    .line 47
    goto :goto_0

    .line 48
    :catch_1
    move-exception p0

    .line 49
    :goto_0
    new-instance v0, LX0/c;

    .line 50
    .line 51
    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    throw v0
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

.method public static g(Lk3/e;)J
    .locals 6

    .line 1
    new-instance v0, Ljava/util/zip/CRC32;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/zip/CRC32;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lk3/e;->b:I

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/zip/CRC32;->update(I)V

    .line 9
    .line 10
    .line 11
    iget-wide v1, p0, Lk3/e;->d:J

    .line 12
    .line 13
    const-wide/32 v3, 0xffff

    .line 14
    .line 15
    .line 16
    and-long/2addr v1, v3

    .line 17
    long-to-int v2, v1

    .line 18
    invoke-virtual {v0, v2}, Ljava/util/zip/CRC32;->update(I)V

    .line 19
    .line 20
    .line 21
    iget-wide v1, p0, Lk3/e;->d:J

    .line 22
    .line 23
    const/16 v5, 0x20

    .line 24
    .line 25
    shr-long/2addr v1, v5

    .line 26
    and-long/2addr v1, v3

    .line 27
    long-to-int v2, v1

    .line 28
    invoke-virtual {v0, v2}, Ljava/util/zip/CRC32;->update(I)V

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lk3/e;->c:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_0

    .line 38
    .line 39
    iget-object p0, p0, Lk3/e;->c:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {p0}, Ljava/lang/String;->getBytes()[B

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {v0, p0}, Ljava/util/zip/CRC32;->update([B)V

    .line 46
    .line 47
    .line 48
    :cond_0
    invoke-virtual {v0}, Ljava/util/zip/CRC32;->getValue()J

    .line 49
    .line 50
    .line 51
    move-result-wide v0

    .line 52
    return-wide v0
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

.method public static k(Lcom/anagh/openliquid/internal/g1;)Lk3/b;
    .locals 2

    .line 1
    new-instance v0, Lk3/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lk3/b;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lcom/anagh/openliquid/internal/g1;->c:I

    .line 7
    .line 8
    int-to-float v1, v1

    .line 9
    iput v1, v0, Lk3/b;->b:F

    .line 10
    .line 11
    iget v1, p0, Lcom/anagh/openliquid/internal/g1;->d:I

    .line 12
    .line 13
    int-to-float v1, v1

    .line 14
    iput v1, v0, Lk3/b;->c:F

    .line 15
    .line 16
    iget v1, p0, Lcom/anagh/openliquid/internal/g1;->k:I

    .line 17
    .line 18
    int-to-float v1, v1

    .line 19
    iput v1, v0, Lk3/b;->d:F

    .line 20
    .line 21
    iget p0, p0, Lcom/anagh/openliquid/internal/g1;->l:I

    .line 22
    .line 23
    iput p0, v0, Lk3/b;->e:I

    .line 24
    .line 25
    return-object v0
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

.method public static m(Lk3/e;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {p0}, Lf3/d;->d(Lf3/d;)[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x2

    .line 6
    invoke-static {p0, v0}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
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

.method public static o(Landroid/graphics/Bitmap;I)Lk3/f;
    .locals 1

    .line 1
    new-instance v0, Lk3/f;

    .line 2
    .line 3
    invoke-direct {v0}, Lk3/f;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p1, v0, Lk3/f;->b:I

    .line 7
    .line 8
    invoke-static {p0}, Lcom/anagh/openliquid/internal/f3;->s(Landroid/graphics/Bitmap;)[B

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    iput-object p0, v0, Lk3/f;->c:[B

    .line 13
    .line 14
    return-object v0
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

.method public static q(I[B)[B
    .locals 4

    .line 1
    new-instance v0, Lk3/a;

    .line 2
    .line 3
    invoke-direct {v0}, Lk3/a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0, p1, p0}, Lf3/d;->c(Lf3/d;[BI)V

    .line 7
    .line 8
    .line 9
    new-instance p0, Ljava/util/zip/CRC32;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/util/zip/CRC32;-><init>()V

    .line 12
    .line 13
    .line 14
    iget-object p1, v0, Lk3/a;->b:[B

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Ljava/util/zip/CRC32;->update([B)V

    .line 17
    .line 18
    .line 19
    iget-wide v1, v0, Lk3/a;->c:J

    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/util/zip/CRC32;->getValue()J

    .line 22
    .line 23
    .line 24
    move-result-wide p0

    .line 25
    cmp-long v3, v1, p0

    .line 26
    .line 27
    if-nez v3, :cond_0

    .line 28
    .line 29
    iget-object p0, v0, Lk3/a;->b:[B

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_0
    new-instance p0, Lf3/c;

    .line 33
    .line 34
    const-string p1, "checksum does not match"

    .line 35
    .line 36
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p0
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

.method public static v(Lf3/d;)[B
    .locals 3

    .line 1
    new-instance v0, Lk3/a;

    .line 2
    .line 3
    invoke-direct {v0}, Lk3/a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lf3/d;->d(Lf3/d;)[B

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    iput-object p0, v0, Lk3/a;->b:[B

    .line 11
    .line 12
    new-instance p0, Ljava/util/zip/CRC32;

    .line 13
    .line 14
    invoke-direct {p0}, Ljava/util/zip/CRC32;-><init>()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, Lk3/a;->b:[B

    .line 18
    .line 19
    invoke-virtual {p0, v1}, Ljava/util/zip/CRC32;->update([B)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Ljava/util/zip/CRC32;->getValue()J

    .line 23
    .line 24
    .line 25
    move-result-wide v1

    .line 26
    iput-wide v1, v0, Lk3/a;->c:J

    .line 27
    .line 28
    invoke-static {v0}, Lf3/d;->d(Lf3/d;)[B

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method


# virtual methods
.method public final a(Lk3/d;)V
    .locals 5

    .line 1
    iget-wide v0, p1, Lk3/d;->c:J

    .line 2
    .line 3
    iput-wide v0, p0, Lcom/anagh/openliquid/internal/d2;->h:J

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d2;->b:Ljava/util/HashSet;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    .line 8
    .line 9
    .line 10
    iget-object v1, p1, Lk3/d;->f:[Lk3/e;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    array-length v2, v1

    .line 15
    const/4 v3, 0x0

    .line 16
    :goto_0
    if-ge v3, v2, :cond_0

    .line 17
    .line 18
    aget-object v4, v1, v3

    .line 19
    .line 20
    invoke-static {v4}, Lcom/anagh/openliquid/internal/d2;->m(Lk3/e;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    invoke-virtual {v0, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    add-int/lit8 v3, v3, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget p1, p1, Lk3/d;->g:I

    .line 31
    .line 32
    iput p1, p0, Lcom/anagh/openliquid/internal/d2;->p:I

    .line 33
    .line 34
    return-void
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final b(Landroid/app/backup/BackupDataOutput;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d2;->a:Lcom/anagh/openliquid/internal/LauncherBackupAgentHelper;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    sget-object v2, Lcom/anagh/openliquid/internal/z2;->a:Landroid/net/Uri;

    .line 8
    .line 9
    sget-object v3, Lcom/anagh/openliquid/internal/d2;->r:[Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/d2;->j()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v6, 0x0

    .line 17
    invoke-virtual/range {v1 .. v6}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const/4 v0, -0x1

    .line 22
    :try_start_0
    invoke-interface {v1, v0}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 23
    .line 24
    .line 25
    :cond_0
    :goto_0
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    invoke-interface {v1, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 33
    .line 34
    .line 35
    move-result-wide v2

    .line 36
    const/4 v0, 0x1

    .line 37
    invoke-interface {v1, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 38
    .line 39
    .line 40
    move-result-wide v4

    .line 41
    new-instance v6, Lk3/e;

    .line 42
    .line 43
    invoke-direct {v6}, Lk3/e;-><init>()V

    .line 44
    .line 45
    .line 46
    iput v0, v6, Lk3/e;->b:I

    .line 47
    .line 48
    iput-wide v2, v6, Lk3/e;->d:J

    .line 49
    .line 50
    invoke-static {v6}, Lcom/anagh/openliquid/internal/d2;->g(Lk3/e;)J

    .line 51
    .line 52
    .line 53
    move-result-wide v2

    .line 54
    iput-wide v2, v6, Lk3/e;->e:J

    .line 55
    .line 56
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d2;->c:Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    invoke-static {v6}, Lf3/d;->d(Lf3/d;)[B

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const/4 v2, 0x2

    .line 66
    invoke-static {v0, v2}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iget-object v3, p0, Lcom/anagh/openliquid/internal/d2;->b:Ljava/util/HashSet;

    .line 71
    .line 72
    invoke-virtual {v3, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_1

    .line 77
    .line 78
    iget-wide v7, p0, Lcom/anagh/openliquid/internal/d2;->h:J

    .line 79
    .line 80
    cmp-long v0, v4, v7

    .line 81
    .line 82
    if-gez v0, :cond_1

    .line 83
    .line 84
    iget v0, p0, Lcom/anagh/openliquid/internal/d2;->p:I

    .line 85
    .line 86
    const/4 v3, 0x4

    .line 87
    if-ge v0, v3, :cond_0

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :catchall_0
    move-exception v0

    .line 91
    move-object p1, v0

    .line 92
    goto :goto_2

    .line 93
    :cond_1
    :goto_1
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/d2;->n(Landroid/database/Cursor;)Lk3/c;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-static {v6}, Lf3/d;->d(Lf3/d;)[B

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    invoke-static {v3, v2}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-virtual {p0, v2, v0, p1}, Lcom/anagh/openliquid/internal/d2;->w(Ljava/lang/String;Lf3/d;Landroid/app/backup/BackupDataOutput;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_2
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :goto_2
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 114
    .line 115
    .line 116
    throw p1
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

.method public final c(Landroid/app/backup/BackupDataOutput;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d2;->a:Lcom/anagh/openliquid/internal/LauncherBackupAgentHelper;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget v0, v0, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 16
    .line 17
    invoke-static {}, Lcom/anagh/openliquid/internal/compat/q;->b()Lcom/anagh/openliquid/internal/compat/q;

    .line 18
    .line 19
    .line 20
    move-result-object v7

    .line 21
    new-instance v2, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    const-string v3, "(itemType=0 OR itemType=1) AND "

    .line 24
    .line 25
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/d2;->j()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    sget-object v2, Lcom/anagh/openliquid/internal/z2;->a:Landroid/net/Uri;

    .line 40
    .line 41
    sget-object v3, Lcom/anagh/openliquid/internal/d2;->r:[Ljava/lang/String;

    .line 42
    .line 43
    const/4 v5, 0x0

    .line 44
    const/4 v6, 0x0

    .line 45
    invoke-virtual/range {v1 .. v6}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const/4 v2, -0x1

    .line 50
    :try_start_0
    invoke-interface {v1, v2}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 51
    .line 52
    .line 53
    const/4 v2, 0x0

    .line 54
    const/4 v3, 0x0

    .line 55
    :catch_0
    :cond_0
    :goto_0
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    if-eqz v4, :cond_5

    .line 60
    .line 61
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 62
    .line 63
    .line 64
    const/4 v4, 0x2

    .line 65
    invoke-interface {v1, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    :try_start_1
    invoke-static {v5, v2}, Landroid/content/Intent;->parseUri(Ljava/lang/String;I)Landroid/content/Intent;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    invoke-virtual {v5}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    if-eqz v6, :cond_1

    .line 78
    .line 79
    invoke-virtual {v6}, Landroid/content/ComponentName;->flattenToShortString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v6

    .line 83
    new-instance v8, Lk3/e;

    .line 84
    .line 85
    invoke-direct {v8}, Lk3/e;-><init>()V

    .line 86
    .line 87
    .line 88
    const/4 v9, 0x3

    .line 89
    iput v9, v8, Lk3/e;->b:I

    .line 90
    .line 91
    iput-object v6, v8, Lk3/e;->c:Ljava/lang/String;

    .line 92
    .line 93
    invoke-static {v8}, Lcom/anagh/openliquid/internal/d2;->g(Lk3/e;)J

    .line 94
    .line 95
    .line 96
    move-result-wide v9

    .line 97
    iput-wide v9, v8, Lk3/e;->e:J

    .line 98
    .line 99
    invoke-static {v8}, Lf3/d;->d(Lf3/d;)[B

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    invoke-static {v6, v4}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    goto :goto_1

    .line 108
    :catchall_0
    move-exception v0

    .line 109
    move-object p1, v0

    .line 110
    goto :goto_3

    .line 111
    :cond_1
    const/4 v8, 0x0

    .line 112
    move-object v4, v8

    .line 113
    :goto_1
    iget-object v6, p0, Lcom/anagh/openliquid/internal/d2;->b:Ljava/util/HashSet;

    .line 114
    .line 115
    invoke-virtual {v6, v4}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v6
    :try_end_1
    .catch Ljava/net/URISyntaxException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 119
    iget-object v9, p0, Lcom/anagh/openliquid/internal/d2;->c:Ljava/util/ArrayList;

    .line 120
    .line 121
    if-eqz v6, :cond_2

    .line 122
    .line 123
    :try_start_2
    invoke-virtual {v9, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_2
    if-eqz v4, :cond_0

    .line 128
    .line 129
    const/16 v4, 0xa

    .line 130
    .line 131
    if-ge v3, v4, :cond_4

    .line 132
    .line 133
    iget-object v4, p0, Lcom/anagh/openliquid/internal/d2;->j:Lcom/anagh/openliquid/internal/X0;

    .line 134
    .line 135
    invoke-virtual {v4, v5, v7}, Lcom/anagh/openliquid/internal/X0;->t(Landroid/content/Intent;Lcom/anagh/openliquid/internal/compat/q;)Landroid/graphics/Bitmap;

    .line 136
    .line 137
    .line 138
    move-result-object v4

    .line 139
    if-eqz v4, :cond_0

    .line 140
    .line 141
    iget-object v5, p0, Lcom/anagh/openliquid/internal/d2;->j:Lcom/anagh/openliquid/internal/X0;

    .line 142
    .line 143
    iget-object v5, v5, Lcom/anagh/openliquid/internal/X0;->g:Ljava/util/HashMap;

    .line 144
    .line 145
    invoke-virtual {v5, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    if-ne v5, v4, :cond_3

    .line 150
    .line 151
    const/4 v5, 0x1

    .line 152
    goto :goto_2

    .line 153
    :cond_3
    const/4 v5, 0x0

    .line 154
    :goto_2
    if-nez v5, :cond_0

    .line 155
    .line 156
    invoke-static {v4, v0}, Lcom/anagh/openliquid/internal/d2;->o(Landroid/graphics/Bitmap;I)Lk3/f;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    invoke-static {v8}, Lcom/anagh/openliquid/internal/d2;->m(Lk3/e;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v5

    .line 164
    invoke-virtual {p0, v5, v4, p1}, Lcom/anagh/openliquid/internal/d2;->w(Ljava/lang/String;Lf3/d;Landroid/app/backup/BackupDataOutput;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v9, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    add-int/lit8 v3, v3, 0x1

    .line 171
    .line 172
    goto :goto_0

    .line 173
    :cond_4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/d2;->h()V
    :try_end_2
    .catch Ljava/net/URISyntaxException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 174
    .line 175
    .line 176
    goto :goto_0

    .line 177
    :cond_5
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 178
    .line 179
    .line 180
    return-void

    .line 181
    :goto_3
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 182
    .line 183
    .line 184
    throw p1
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

.method public final e(Landroid/app/backup/BackupDataOutput;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d2;->a:Lcom/anagh/openliquid/internal/LauncherBackupAgentHelper;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    sget-object v2, Lcom/anagh/openliquid/internal/B2;->a:Landroid/net/Uri;

    .line 8
    .line 9
    sget-object v3, Lcom/anagh/openliquid/internal/d2;->s:[Ljava/lang/String;

    .line 10
    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    invoke-virtual/range {v1 .. v6}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const/4 v0, -0x1

    .line 19
    :try_start_0
    invoke-interface {v1, v0}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 20
    .line 21
    .line 22
    :cond_0
    :goto_0
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-interface {v1, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 30
    .line 31
    .line 32
    move-result-wide v2

    .line 33
    const/4 v4, 0x1

    .line 34
    invoke-interface {v1, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 35
    .line 36
    .line 37
    move-result-wide v4

    .line 38
    new-instance v6, Lk3/e;

    .line 39
    .line 40
    invoke-direct {v6}, Lk3/e;-><init>()V

    .line 41
    .line 42
    .line 43
    const/4 v7, 0x2

    .line 44
    iput v7, v6, Lk3/e;->b:I

    .line 45
    .line 46
    iput-wide v2, v6, Lk3/e;->d:J

    .line 47
    .line 48
    invoke-static {v6}, Lcom/anagh/openliquid/internal/d2;->g(Lk3/e;)J

    .line 49
    .line 50
    .line 51
    move-result-wide v2

    .line 52
    iput-wide v2, v6, Lk3/e;->e:J

    .line 53
    .line 54
    iget-object v2, p0, Lcom/anagh/openliquid/internal/d2;->c:Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    invoke-static {v6}, Lf3/d;->d(Lf3/d;)[B

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-static {v2, v7}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    iget-object v3, p0, Lcom/anagh/openliquid/internal/d2;->b:Ljava/util/HashSet;

    .line 68
    .line 69
    invoke-virtual {v3, v2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    if-eqz v2, :cond_1

    .line 74
    .line 75
    iget-wide v2, p0, Lcom/anagh/openliquid/internal/d2;->h:J

    .line 76
    .line 77
    cmp-long v8, v4, v2

    .line 78
    .line 79
    if-ltz v8, :cond_0

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :catchall_0
    move-exception v0

    .line 83
    move-object p1, v0

    .line 84
    goto :goto_2

    .line 85
    :cond_1
    :goto_1
    new-instance v2, Lk3/g;

    .line 86
    .line 87
    invoke-direct {v2}, Lk3/g;-><init>()V

    .line 88
    .line 89
    .line 90
    invoke-interface {v1, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 91
    .line 92
    .line 93
    move-result-wide v3

    .line 94
    iput-wide v3, v2, Lk3/g;->b:J

    .line 95
    .line 96
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    iput v0, v2, Lk3/g;->c:I

    .line 101
    .line 102
    invoke-static {v6}, Lf3/d;->d(Lf3/d;)[B

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-static {v0, v7}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {p0, v0, v2, p1}, Lcom/anagh/openliquid/internal/d2;->w(Ljava/lang/String;Lf3/d;Landroid/app/backup/BackupDataOutput;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_2
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :goto_2
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 119
    .line 120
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

.method public final f(Landroid/app/backup/BackupDataOutput;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d2;->a:Lcom/anagh/openliquid/internal/LauncherBackupAgentHelper;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget v7, v2, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 16
    .line 17
    new-instance v2, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    const-string v3, "itemType=4 AND "

    .line 20
    .line 21
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/d2;->j()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    sget-object v2, Lcom/anagh/openliquid/internal/z2;->a:Landroid/net/Uri;

    .line 36
    .line 37
    sget-object v3, Lcom/anagh/openliquid/internal/d2;->r:[Ljava/lang/String;

    .line 38
    .line 39
    const/4 v5, 0x0

    .line 40
    const/4 v6, 0x0

    .line 41
    invoke-virtual/range {v1 .. v6}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-static {v0}, Lcom/anagh/openliquid/internal/compat/c;->f(Landroid/content/Context;)Lcom/anagh/openliquid/internal/compat/c;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-eqz v1, :cond_4

    .line 50
    .line 51
    const/4 v2, -0x1

    .line 52
    :try_start_0
    invoke-interface {v1, v2}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 53
    .line 54
    .line 55
    const/4 v2, 0x0

    .line 56
    const/4 v3, 0x0

    .line 57
    :cond_0
    :goto_0
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-eqz v4, :cond_4

    .line 62
    .line 63
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 64
    .line 65
    .line 66
    const/4 v4, 0x3

    .line 67
    invoke-interface {v1, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-static {v5}, Landroid/content/ComponentName;->unflattenFromString(Ljava/lang/String;)Landroid/content/ComponentName;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    const/4 v8, 0x4

    .line 76
    if-eqz v6, :cond_1

    .line 77
    .line 78
    new-instance v6, Lk3/e;

    .line 79
    .line 80
    invoke-direct {v6}, Lk3/e;-><init>()V

    .line 81
    .line 82
    .line 83
    iput v8, v6, Lk3/e;->b:I

    .line 84
    .line 85
    iput-object v5, v6, Lk3/e;->c:Ljava/lang/String;

    .line 86
    .line 87
    invoke-static {v6}, Lcom/anagh/openliquid/internal/d2;->g(Lk3/e;)J

    .line 88
    .line 89
    .line 90
    move-result-wide v9

    .line 91
    iput-wide v9, v6, Lk3/e;->e:J

    .line 92
    .line 93
    invoke-static {v6}, Lf3/d;->d(Lf3/d;)[B

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    const/4 v9, 0x2

    .line 98
    invoke-static {v5, v9}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    goto :goto_1

    .line 103
    :cond_1
    const/4 v6, 0x0

    .line 104
    move-object v5, v6

    .line 105
    :goto_1
    iget-object v9, p0, Lcom/anagh/openliquid/internal/d2;->b:Ljava/util/HashSet;

    .line 106
    .line 107
    invoke-virtual {v9, v5}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v9
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 111
    iget-object v10, p0, Lcom/anagh/openliquid/internal/d2;->c:Ljava/util/ArrayList;

    .line 112
    .line 113
    if-eqz v9, :cond_2

    .line 114
    .line 115
    :try_start_1
    iget v9, p0, Lcom/anagh/openliquid/internal/d2;->p:I

    .line 116
    .line 117
    if-lt v9, v4, :cond_2

    .line 118
    .line 119
    invoke-virtual {v10, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    goto :goto_0

    .line 123
    :catchall_0
    move-exception v0

    .line 124
    move-object p1, v0

    .line 125
    goto :goto_2

    .line 126
    :cond_2
    if-eqz v5, :cond_0

    .line 127
    .line 128
    const/4 v4, 0x5

    .line 129
    if-ge v3, v4, :cond_3

    .line 130
    .line 131
    invoke-interface {v1, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 132
    .line 133
    .line 134
    move-result v4

    .line 135
    invoke-virtual {v0, v4}, Lcom/anagh/openliquid/internal/compat/c;->g(I)Lcom/anagh/openliquid/internal/c2;

    .line 136
    .line 137
    .line 138
    move-result-object v4

    .line 139
    if-eqz v4, :cond_0

    .line 140
    .line 141
    invoke-virtual {p0, v7, v4}, Lcom/anagh/openliquid/internal/d2;->p(ILcom/anagh/openliquid/internal/c2;)Lk3/h;

    .line 142
    .line 143
    .line 144
    move-result-object v4

    .line 145
    invoke-static {v6}, Lcom/anagh/openliquid/internal/d2;->m(Lk3/e;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    invoke-virtual {p0, v5, v4, p1}, Lcom/anagh/openliquid/internal/d2;->w(Ljava/lang/String;Lf3/d;Landroid/app/backup/BackupDataOutput;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v10, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    add-int/lit8 v3, v3, 0x1

    .line 156
    .line 157
    goto :goto_0

    .line 158
    :cond_3
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/d2;->h()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 159
    .line 160
    .line 161
    goto :goto_0

    .line 162
    :goto_2
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 163
    .line 164
    .line 165
    throw p1

    .line 166
    :cond_4
    if-eqz v1, :cond_5

    .line 167
    .line 168
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 169
    .line 170
    .line 171
    :cond_5
    return-void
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

.method public final h()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d2;->f:Landroid/app/backup/BackupManager;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/app/backup/BackupManager;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/anagh/openliquid/internal/d2;->a:Lcom/anagh/openliquid/internal/LauncherBackupAgentHelper;

    .line 8
    .line 9
    invoke-direct {v0, v1}, Landroid/app/backup/BackupManager;-><init>(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/anagh/openliquid/internal/d2;->f:Landroid/app/backup/BackupManager;

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d2;->f:Landroid/app/backup/BackupManager;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/app/backup/BackupManager;->dataChanged()V

    .line 17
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

.method public final i()Lk3/d;
    .locals 4

    .line 1
    new-instance v0, Lk3/d;

    .line 2
    .line 3
    invoke-direct {v0}, Lk3/d;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-wide v1, p0, Lcom/anagh/openliquid/internal/d2;->h:J

    .line 7
    .line 8
    iput-wide v1, v0, Lk3/d;->c:J

    .line 9
    .line 10
    iget-object v1, p0, Lcom/anagh/openliquid/internal/d2;->c:Ljava/util/ArrayList;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    new-array v3, v2, [Lk3/e;

    .line 14
    .line 15
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, [Lk3/e;

    .line 20
    .line 21
    iput-object v1, v0, Lk3/d;->f:[Lk3/e;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/anagh/openliquid/internal/d2;->a:Lcom/anagh/openliquid/internal/LauncherBackupAgentHelper;

    .line 24
    .line 25
    :try_start_0
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v3, v1, v2}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iget v2, v1, Landroid/content/pm/PackageInfo;->versionCode:I
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    :catch_0
    iput v2, v0, Lk3/d;->b:I

    .line 40
    .line 41
    const/4 v1, 0x4

    .line 42
    iput v1, v0, Lk3/d;->g:I

    .line 43
    .line 44
    iget-object v1, p0, Lcom/anagh/openliquid/internal/d2;->k:Lk3/b;

    .line 45
    .line 46
    iput-object v1, v0, Lk3/d;->h:Lk3/b;

    .line 47
    .line 48
    return-object v0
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
.end method

.method public final j()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "profileId="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/anagh/openliquid/internal/d2;->a:Lcom/anagh/openliquid/internal/LauncherBackupAgentHelper;

    .line 9
    .line 10
    invoke-static {v1}, Lcom/anagh/openliquid/internal/compat/r;->e(Landroid/content/Context;)Lcom/anagh/openliquid/internal/compat/r;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {}, Lcom/anagh/openliquid/internal/compat/q;->b()Lcom/anagh/openliquid/internal/compat/q;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/compat/r;->f(Lcom/anagh/openliquid/internal/compat/q;)J

    .line 19
    .line 20
    .line 21
    move-result-wide v1

    .line 22
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final l(Lk3/d;)Z
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d2;->k:Lk3/b;

    .line 2
    .line 3
    iget-object p1, p1, Lk3/d;->h:Lk3/b;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz p1, :cond_6

    .line 7
    .line 8
    iget v2, p1, Lk3/b;->c:F

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    cmpl-float v3, v2, v3

    .line 12
    .line 13
    if-nez v3, :cond_0

    .line 14
    .line 15
    goto :goto_2

    .line 16
    :cond_0
    iget v3, v0, Lk3/b;->e:I

    .line 17
    .line 18
    int-to-float v4, v3

    .line 19
    iget v5, p1, Lk3/b;->d:F

    .line 20
    .line 21
    const/4 v6, 0x0

    .line 22
    cmpl-float v7, v4, v5

    .line 23
    .line 24
    if-ltz v7, :cond_1

    .line 25
    .line 26
    iput v6, p0, Lcom/anagh/openliquid/internal/d2;->q:I

    .line 27
    .line 28
    const/4 v7, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v7, 0x0

    .line 31
    :goto_0
    iget v8, p1, Lk3/b;->e:I

    .line 32
    .line 33
    if-lt v3, v8, :cond_2

    .line 34
    .line 35
    iget v9, v0, Lk3/b;->d:F

    .line 36
    .line 37
    sub-float/2addr v9, v4

    .line 38
    int-to-float v4, v8

    .line 39
    sub-float/2addr v5, v4

    .line 40
    cmpl-float v4, v9, v5

    .line 41
    .line 42
    if-ltz v4, :cond_2

    .line 43
    .line 44
    sub-int/2addr v3, v8

    .line 45
    iput v3, p0, Lcom/anagh/openliquid/internal/d2;->q:I

    .line 46
    .line 47
    const/4 v7, 0x1

    .line 48
    :cond_2
    if-nez v7, :cond_3

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_3
    iget v3, v0, Lk3/b;->c:F

    .line 52
    .line 53
    cmpl-float v2, v3, v2

    .line 54
    .line 55
    if-ltz v2, :cond_4

    .line 56
    .line 57
    iget v0, v0, Lk3/b;->b:F

    .line 58
    .line 59
    iget v2, p1, Lk3/b;->b:F

    .line 60
    .line 61
    cmpl-float v0, v0, v2

    .line 62
    .line 63
    if-ltz v0, :cond_4

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_4
    sget-boolean v0, Ls3/e;->q:Z

    .line 67
    .line 68
    if-eqz v0, :cond_5

    .line 69
    .line 70
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d2;->l:Lcom/anagh/openliquid/internal/g1;

    .line 71
    .line 72
    invoke-static {v0}, Lcom/anagh/openliquid/internal/d2;->k(Lcom/anagh/openliquid/internal/g1;)Lk3/b;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    iput-object v0, p0, Lcom/anagh/openliquid/internal/d2;->m:Lk3/b;

    .line 77
    .line 78
    iget v2, p1, Lk3/b;->c:F

    .line 79
    .line 80
    iput v2, v0, Lk3/b;->c:F

    .line 81
    .line 82
    iget v2, p1, Lk3/b;->b:F

    .line 83
    .line 84
    iput v2, v0, Lk3/b;->b:F

    .line 85
    .line 86
    iget v2, p1, Lk3/b;->d:F

    .line 87
    .line 88
    iput v2, v0, Lk3/b;->d:F

    .line 89
    .line 90
    iget p1, p1, Lk3/b;->e:I

    .line 91
    .line 92
    iput p1, v0, Lk3/b;->e:I

    .line 93
    .line 94
    return v1

    .line 95
    :cond_5
    :goto_1
    return v6

    .line 96
    :cond_6
    :goto_2
    return v1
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

.method public final n(Landroid/database/Cursor;)Lk3/c;
    .locals 10

    .line 1
    new-instance v0, Lk3/c;

    .line 2
    .line 3
    invoke-direct {v0}, Lk3/c;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    iput-wide v2, v0, Lk3/c;->b:J

    .line 12
    .line 13
    const/16 v2, 0xd

    .line 14
    .line 15
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    iput v2, v0, Lk3/c;->f:I

    .line 20
    .line 21
    const/4 v2, 0x7

    .line 22
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    iput v2, v0, Lk3/c;->e:I

    .line 27
    .line 28
    const/4 v2, 0x5

    .line 29
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    iput v2, v0, Lk3/c;->g:I

    .line 34
    .line 35
    const/4 v2, 0x6

    .line 36
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    iput v2, v0, Lk3/c;->h:I

    .line 41
    .line 42
    const/16 v2, 0xe

    .line 43
    .line 44
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    iput v2, v0, Lk3/c;->i:I

    .line 49
    .line 50
    const/16 v2, 0xf

    .line 51
    .line 52
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    iput v2, v0, Lk3/c;->j:I

    .line 57
    .line 58
    const/16 v2, 0xb

    .line 59
    .line 60
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    iput v2, v0, Lk3/c;->p:I

    .line 65
    .line 66
    const/16 v2, 0x12

    .line 67
    .line 68
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    iput v2, v0, Lk3/c;->u:I

    .line 73
    .line 74
    const/16 v2, 0x10

    .line 75
    .line 76
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    if-nez v3, :cond_0

    .line 85
    .line 86
    iput-object v2, v0, Lk3/c;->d:Ljava/lang/String;

    .line 87
    .line 88
    :cond_0
    const/4 v2, 0x2

    .line 89
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    const/4 v4, 0x0

    .line 98
    if-nez v3, :cond_1

    .line 99
    .line 100
    :try_start_0
    invoke-static {v2, v1}, Landroid/content/Intent;->parseUri(Ljava/lang/String;I)Landroid/content/Intent;

    .line 101
    .line 102
    .line 103
    move-result-object v2
    :try_end_0
    .catch Ljava/net/URISyntaxException; {:try_start_0 .. :try_end_0} :catch_1

    .line 104
    :try_start_1
    const-string v3, "profile"

    .line 105
    .line 106
    invoke-virtual {v2, v3}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v2, v1}, Landroid/content/Intent;->toUri(I)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    iput-object v3, v0, Lk3/c;->n:Ljava/lang/String;
    :try_end_1
    .catch Ljava/net/URISyntaxException; {:try_start_1 .. :try_end_1} :catch_0

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :catch_0
    nop

    .line 117
    goto :goto_0

    .line 118
    :catch_1
    nop

    .line 119
    :cond_1
    move-object v2, v4

    .line 120
    :goto_0
    const/16 v3, 0xc

    .line 121
    .line 122
    invoke-interface {p1, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    iput v3, v0, Lk3/c;->c:I

    .line 127
    .line 128
    const/4 v5, 0x1

    .line 129
    const/4 v6, 0x4

    .line 130
    if-ne v3, v6, :cond_2

    .line 131
    .line 132
    invoke-interface {p1, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 133
    .line 134
    .line 135
    move-result v3

    .line 136
    iput v3, v0, Lk3/c;->l:I

    .line 137
    .line 138
    const/4 v3, 0x3

    .line 139
    invoke-interface {p1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 144
    .line 145
    .line 146
    move-result v3

    .line 147
    if-nez v3, :cond_5

    .line 148
    .line 149
    iput-object p1, v0, Lk3/c;->m:Ljava/lang/String;

    .line 150
    .line 151
    goto :goto_1

    .line 152
    :cond_2
    if-ne v3, v5, :cond_5

    .line 153
    .line 154
    iget v3, v0, Lk3/c;->p:I

    .line 155
    .line 156
    if-nez v3, :cond_4

    .line 157
    .line 158
    const/16 v3, 0x9

    .line 159
    .line 160
    invoke-interface {p1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 165
    .line 166
    .line 167
    move-result v6

    .line 168
    if-nez v6, :cond_3

    .line 169
    .line 170
    iput-object v3, v0, Lk3/c;->q:Ljava/lang/String;

    .line 171
    .line 172
    :cond_3
    const/16 v3, 0xa

    .line 173
    .line 174
    invoke-interface {p1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 179
    .line 180
    .line 181
    move-result v6

    .line 182
    if-nez v6, :cond_4

    .line 183
    .line 184
    iput-object v3, v0, Lk3/c;->r:Ljava/lang/String;

    .line 185
    .line 186
    :cond_4
    const/16 v3, 0x8

    .line 187
    .line 188
    invoke-interface {p1, v3}, Landroid/database/Cursor;->getBlob(I)[B

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    if-eqz p1, :cond_5

    .line 193
    .line 194
    array-length v3, p1

    .line 195
    if-lez v3, :cond_5

    .line 196
    .line 197
    iput-object p1, v0, Lk3/c;->s:[B

    .line 198
    .line 199
    :cond_5
    :goto_1
    iget p1, v0, Lk3/c;->e:I

    .line 200
    .line 201
    const/16 v3, -0x65

    .line 202
    .line 203
    if-ne p1, v3, :cond_c

    .line 204
    .line 205
    iget-object p1, v0, Lk3/c;->n:Ljava/lang/String;

    .line 206
    .line 207
    if-eqz p1, :cond_c

    .line 208
    .line 209
    iget p1, v0, Lk3/c;->c:I

    .line 210
    .line 211
    if-eqz p1, :cond_6

    .line 212
    .line 213
    if-ne p1, v5, :cond_c

    .line 214
    .line 215
    :cond_6
    if-eqz v2, :cond_c

    .line 216
    .line 217
    invoke-virtual {v2}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    if-eqz p1, :cond_c

    .line 222
    .line 223
    iget-object p1, p0, Lcom/anagh/openliquid/internal/d2;->a:Lcom/anagh/openliquid/internal/LauncherBackupAgentHelper;

    .line 224
    .line 225
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    :try_start_2
    invoke-virtual {v2}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 230
    .line 231
    .line 232
    move-result-object v2

    .line 233
    invoke-virtual {p1, v2, v1}, Landroid/content/pm/PackageManager;->getActivityInfo(Landroid/content/ComponentName;I)Landroid/content/pm/ActivityInfo;

    .line 234
    .line 235
    .line 236
    move-result-object v4
    :try_end_2
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_2 .. :try_end_2} :catch_2

    .line 237
    goto :goto_2

    .line 238
    :catch_2
    nop

    .line 239
    :goto_2
    if-nez v4, :cond_7

    .line 240
    .line 241
    goto :goto_4

    .line 242
    :cond_7
    const/4 v2, 0x0

    .line 243
    :goto_3
    iget-object v3, p0, Lcom/anagh/openliquid/internal/d2;->d:[Lcom/anagh/openliquid/internal/J0;

    .line 244
    .line 245
    array-length v5, v3

    .line 246
    if-ge v2, v5, :cond_c

    .line 247
    .line 248
    aget-object v5, v3, v2

    .line 249
    .line 250
    if-nez v5, :cond_8

    .line 251
    .line 252
    new-instance v5, Lcom/anagh/openliquid/internal/J0;

    .line 253
    .line 254
    invoke-static {v2}, Lcom/anagh/openliquid/internal/CommonAppTypeParser;->getResourceForItemType(I)I

    .line 255
    .line 256
    .line 257
    move-result v6

    .line 258
    invoke-direct {v5, p0, v6}, Lcom/anagh/openliquid/internal/J0;-><init>(Lcom/anagh/openliquid/internal/d2;I)V

    .line 259
    .line 260
    .line 261
    aput-object v5, v3, v2

    .line 262
    .line 263
    :cond_8
    aget-object v3, v3, v2

    .line 264
    .line 265
    iget-object v3, v3, Lcom/anagh/openliquid/internal/J0;->l:Ljava/lang/Object;

    .line 266
    .line 267
    check-cast v3, Ljava/util/ArrayList;

    .line 268
    .line 269
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 270
    .line 271
    .line 272
    move-result v5

    .line 273
    const/4 v6, 0x0

    .line 274
    :cond_9
    if-ge v6, v5, :cond_b

    .line 275
    .line 276
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v7

    .line 280
    add-int/lit8 v6, v6, 0x1

    .line 281
    .line 282
    check-cast v7, Landroid/content/Intent;

    .line 283
    .line 284
    iget-object v8, v4, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 285
    .line 286
    invoke-virtual {v7, v8}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 287
    .line 288
    .line 289
    invoke-virtual {p1, v7, v1}, Landroid/content/pm/PackageManager;->resolveActivity(Landroid/content/Intent;I)Landroid/content/pm/ResolveInfo;

    .line 290
    .line 291
    .line 292
    move-result-object v7

    .line 293
    if-eqz v7, :cond_9

    .line 294
    .line 295
    iget-object v8, v7, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 296
    .line 297
    iget-object v8, v8, Landroid/content/pm/ActivityInfo;->name:Ljava/lang/String;

    .line 298
    .line 299
    iget-object v9, v4, Landroid/content/pm/ActivityInfo;->name:Ljava/lang/String;

    .line 300
    .line 301
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    move-result v8

    .line 305
    if-nez v8, :cond_a

    .line 306
    .line 307
    iget-object v7, v7, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 308
    .line 309
    iget-object v7, v7, Landroid/content/pm/ActivityInfo;->name:Ljava/lang/String;

    .line 310
    .line 311
    iget-object v8, v4, Landroid/content/pm/ActivityInfo;->targetActivity:Ljava/lang/String;

    .line 312
    .line 313
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v7

    .line 317
    if-eqz v7, :cond_9

    .line 318
    .line 319
    :cond_a
    iput v2, v0, Lk3/c;->t:I

    .line 320
    .line 321
    goto :goto_4

    .line 322
    :cond_b
    add-int/lit8 v2, v2, 0x1

    .line 323
    .line 324
    goto :goto_3

    .line 325
    :cond_c
    :goto_4
    return-object v0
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
.end method

.method public final p(ILcom/anagh/openliquid/internal/c2;)Lk3/h;
    .locals 4

    .line 1
    new-instance v0, Lk3/h;

    .line 2
    .line 3
    invoke-direct {v0}, Lk3/h;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p2, Landroid/appwidget/AppWidgetProviderInfo;->provider:Landroid/content/ComponentName;

    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/content/ComponentName;->flattenToShortString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iput-object v1, v0, Lk3/h;->b:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v1, p2, Landroid/appwidget/AppWidgetProviderInfo;->label:Ljava/lang/String;

    .line 15
    .line 16
    iput-object v1, v0, Lk3/h;->c:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v1, p2, Landroid/appwidget/AppWidgetProviderInfo;->configure:Landroid/content/ComponentName;

    .line 19
    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v1, 0x0

    .line 25
    :goto_0
    iput-boolean v1, v0, Lk3/h;->d:Z

    .line 26
    .line 27
    iget v1, p2, Landroid/appwidget/AppWidgetProviderInfo;->icon:I

    .line 28
    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    new-instance v1, Lk3/f;

    .line 32
    .line 33
    invoke-direct {v1}, Lk3/f;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object v1, v0, Lk3/h;->e:Lk3/f;

    .line 37
    .line 38
    iget-object v1, p0, Lcom/anagh/openliquid/internal/d2;->j:Lcom/anagh/openliquid/internal/X0;

    .line 39
    .line 40
    iget-object v2, p2, Landroid/appwidget/AppWidgetProviderInfo;->provider:Landroid/content/ComponentName;

    .line 41
    .line 42
    invoke-virtual {v2}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    iget v3, p2, Landroid/appwidget/AppWidgetProviderInfo;->icon:I

    .line 47
    .line 48
    invoke-virtual {v1, v3, v2}, Lcom/anagh/openliquid/internal/X0;->r(ILjava/lang/String;)Landroid/graphics/drawable/Drawable;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    iget-object v2, p0, Lcom/anagh/openliquid/internal/d2;->a:Lcom/anagh/openliquid/internal/LauncherBackupAgentHelper;

    .line 53
    .line 54
    invoke-static {v1, v2}, Lcom/anagh/openliquid/internal/f3;->i(Landroid/graphics/drawable/Drawable;Landroid/content/Context;)Landroid/graphics/Bitmap;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    iget-object v2, v0, Lk3/h;->e:Lk3/f;

    .line 59
    .line 60
    invoke-static {v1}, Lcom/anagh/openliquid/internal/f3;->s(Landroid/graphics/Bitmap;)[B

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    iput-object v1, v2, Lk3/f;->c:[B

    .line 65
    .line 66
    iget-object v1, v0, Lk3/h;->e:Lk3/f;

    .line 67
    .line 68
    iput p1, v1, Lk3/f;->b:I

    .line 69
    .line 70
    :cond_1
    new-instance p1, Landroid/graphics/Point;

    .line 71
    .line 72
    iget v1, p2, Landroid/appwidget/AppWidgetProviderInfo;->resizeMode:I

    .line 73
    .line 74
    and-int/lit8 v2, v1, 0x1

    .line 75
    .line 76
    const/4 v3, -0x1

    .line 77
    if-eqz v2, :cond_2

    .line 78
    .line 79
    iget v2, p2, Lcom/anagh/openliquid/internal/c2;->n:I

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_2
    const/4 v2, -0x1

    .line 83
    :goto_1
    and-int/lit8 v1, v1, 0x2

    .line 84
    .line 85
    if-eqz v1, :cond_3

    .line 86
    .line 87
    iget v3, p2, Lcom/anagh/openliquid/internal/c2;->o:I

    .line 88
    .line 89
    :cond_3
    invoke-direct {p1, v2, v3}, Landroid/graphics/Point;-><init>(II)V

    .line 90
    .line 91
    .line 92
    iget p2, p1, Landroid/graphics/Point;->x:I

    .line 93
    .line 94
    iput p2, v0, Lk3/h;->g:I

    .line 95
    .line 96
    iget p1, p1, Landroid/graphics/Point;->y:I

    .line 97
    .line 98
    iput p1, v0, Lk3/h;->h:I

    .line 99
    .line 100
    return-object v0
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

.method public final performBackup(Landroid/os/ParcelFileDescriptor;Landroid/app/backup/BackupDataOutput;Landroid/os/ParcelFileDescriptor;)V
    .locals 9

    .line 1
    new-instance v0, Lk3/d;

    .line 2
    .line 3
    invoke-direct {v0}, Lk3/d;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x1

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    goto :goto_2

    .line 11
    :cond_0
    new-instance v3, Ljava/io/FileInputStream;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-direct {v3, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/FileDescriptor;)V

    .line 18
    .line 19
    .line 20
    :try_start_0
    invoke-virtual {v3}, Ljava/io/FileInputStream;->available()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    const v4, 0xf4240

    .line 25
    .line 26
    .line 27
    if-ge p1, v4, :cond_2

    .line 28
    .line 29
    new-array v4, p1, [B
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    .line 30
    .line 31
    const/4 v5, 0x0

    .line 32
    :goto_0
    if-lez p1, :cond_2

    .line 33
    .line 34
    :try_start_1
    invoke-virtual {v3, v4, v5, v2}, Ljava/io/FileInputStream;->read([BII)I

    .line 35
    .line 36
    .line 37
    move-result v6
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 38
    if-lez v6, :cond_1

    .line 39
    .line 40
    sub-int/2addr p1, v6

    .line 41
    add-int/2addr v5, v6

    .line 42
    goto :goto_1

    .line 43
    :catch_0
    const/4 p1, 0x0

    .line 44
    move-object v4, p1

    .line 45
    :cond_1
    const/4 p1, 0x0

    .line 46
    :goto_1
    :try_start_2
    invoke-static {v5, v4}, Lcom/anagh/openliquid/internal/d2;->q(I[B)[B

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    array-length v7, v6

    .line 51
    invoke-static {v0, v6, v7}, Lf3/d;->c(Lf3/d;[BI)V
    :try_end_2
    .catch Lf3/c; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 52
    .line 53
    .line 54
    const/4 p1, 0x0

    .line 55
    goto :goto_0

    .line 56
    :catch_1
    nop

    .line 57
    goto :goto_2

    .line 58
    :catch_2
    :try_start_3
    invoke-virtual {v0}, Lk3/d;->f()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    :goto_2
    iget-object p1, p0, Lcom/anagh/openliquid/internal/d2;->a:Lcom/anagh/openliquid/internal/LauncherBackupAgentHelper;

    .line 63
    .line 64
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    sget-object v4, Lcom/anagh/openliquid/internal/z2;->a:Landroid/net/Uri;

    .line 69
    .line 70
    sget-object v5, Lcom/anagh/openliquid/internal/d2;->r:[Ljava/lang/String;

    .line 71
    .line 72
    const/4 v6, 0x0

    .line 73
    const/4 v7, 0x0

    .line 74
    const/4 v8, 0x0

    .line 75
    invoke-virtual/range {v3 .. v8}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-nez p1, :cond_3

    .line 80
    .line 81
    goto/16 :goto_6

    .line 82
    .line 83
    :cond_3
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 84
    .line 85
    .line 86
    sget-object p1, Lcom/anagh/openliquid/internal/T1;->j:Lcom/anagh/openliquid/internal/T1;

    .line 87
    .line 88
    if-eqz p1, :cond_b

    .line 89
    .line 90
    iget-object p1, p0, Lcom/anagh/openliquid/internal/d2;->k:Lk3/b;

    .line 91
    .line 92
    if-nez p1, :cond_4

    .line 93
    .line 94
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->b()Lcom/anagh/openliquid/internal/T1;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    iget-object v3, p1, Lcom/anagh/openliquid/internal/T1;->e:Lcom/anagh/openliquid/internal/g1;

    .line 99
    .line 100
    iput-object v3, p0, Lcom/anagh/openliquid/internal/d2;->l:Lcom/anagh/openliquid/internal/g1;

    .line 101
    .line 102
    invoke-static {v3}, Lcom/anagh/openliquid/internal/d2;->k(Lcom/anagh/openliquid/internal/g1;)Lk3/b;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    iput-object v3, p0, Lcom/anagh/openliquid/internal/d2;->k:Lk3/b;

    .line 107
    .line 108
    iget-object p1, p1, Lcom/anagh/openliquid/internal/T1;->b:Lcom/anagh/openliquid/internal/X0;

    .line 109
    .line 110
    iput-object p1, p0, Lcom/anagh/openliquid/internal/d2;->j:Lcom/anagh/openliquid/internal/X0;

    .line 111
    .line 112
    :cond_4
    iget-object p1, p0, Lcom/anagh/openliquid/internal/d2;->c:Ljava/util/ArrayList;

    .line 113
    .line 114
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/d2;->a(Lk3/d;)V

    .line 118
    .line 119
    .line 120
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 121
    .line 122
    .line 123
    move-result-wide v3

    .line 124
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/d2;->i:Z

    .line 125
    .line 126
    :try_start_4
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/d2;->b(Landroid/app/backup/BackupDataOutput;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/d2;->e(Landroid/app/backup/BackupDataOutput;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/d2;->c(Landroid/app/backup/BackupDataOutput;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/d2;->f(Landroid/app/backup/BackupDataOutput;)V

    .line 136
    .line 137
    .line 138
    new-instance p1, Ljava/util/HashSet;

    .line 139
    .line 140
    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    .line 141
    .line 142
    .line 143
    iget-object v5, p0, Lcom/anagh/openliquid/internal/d2;->c:Ljava/util/ArrayList;

    .line 144
    .line 145
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 146
    .line 147
    .line 148
    move-result v6

    .line 149
    const/4 v7, 0x0

    .line 150
    :goto_3
    if-ge v7, v6, :cond_5

    .line 151
    .line 152
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v8

    .line 156
    add-int/lit8 v7, v7, 0x1

    .line 157
    .line 158
    check-cast v8, Lk3/e;

    .line 159
    .line 160
    invoke-static {v8}, Lcom/anagh/openliquid/internal/d2;->m(Lk3/e;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v8

    .line 164
    invoke-virtual {p1, v8}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    goto :goto_3

    .line 168
    :cond_5
    iget-object v5, p0, Lcom/anagh/openliquid/internal/d2;->b:Ljava/util/HashSet;

    .line 169
    .line 170
    invoke-virtual {v5, p1}, Ljava/util/AbstractCollection;->removeAll(Ljava/util/Collection;)Z

    .line 171
    .line 172
    .line 173
    iget-object p1, p0, Lcom/anagh/openliquid/internal/d2;->b:Ljava/util/HashSet;

    .line 174
    .line 175
    invoke-virtual {p1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 180
    .line 181
    .line 182
    move-result v5

    .line 183
    if-eqz v5, :cond_6

    .line 184
    .line 185
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v5

    .line 189
    check-cast v5, Ljava/lang/String;

    .line 190
    .line 191
    const/4 v6, -0x1

    .line 192
    invoke-virtual {p2, v5, v6}, Landroid/app/backup/BackupDataOutput;->writeEntityHeader(Ljava/lang/String;I)I

    .line 193
    .line 194
    .line 195
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/d2;->i:Z

    .line 196
    .line 197
    goto :goto_4

    .line 198
    :cond_6
    iget-object p1, p0, Lcom/anagh/openliquid/internal/d2;->b:Ljava/util/HashSet;

    .line 199
    .line 200
    invoke-virtual {p1}, Ljava/util/HashSet;->clear()V

    .line 201
    .line 202
    .line 203
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/d2;->i:Z

    .line 204
    .line 205
    if-nez p1, :cond_9

    .line 206
    .line 207
    iget-object p1, v0, Lk3/d;->h:Lk3/b;

    .line 208
    .line 209
    if-eqz p1, :cond_7

    .line 210
    .line 211
    invoke-static {p1}, Lf3/d;->d(Lf3/d;)[B

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    iget-object v5, p0, Lcom/anagh/openliquid/internal/d2;->k:Lk3/b;

    .line 216
    .line 217
    invoke-static {v5}, Lf3/d;->d(Lf3/d;)[B

    .line 218
    .line 219
    .line 220
    move-result-object v5

    .line 221
    invoke-static {p1, v5}, Ljava/util/Arrays;->equals([B[B)Z

    .line 222
    .line 223
    .line 224
    move-result p1

    .line 225
    if-eqz p1, :cond_7

    .line 226
    .line 227
    iget p1, v0, Lk3/d;->g:I

    .line 228
    .line 229
    const/4 v5, 0x4

    .line 230
    if-ne p1, v5, :cond_7

    .line 231
    .line 232
    iget p1, v0, Lk3/d;->b:I

    .line 233
    .line 234
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d2;->a:Lcom/anagh/openliquid/internal/LauncherBackupAgentHelper;
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_4

    .line 235
    .line 236
    :try_start_5
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 237
    .line 238
    .line 239
    move-result-object v5

    .line 240
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    invoke-virtual {v5, v0, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    iget v0, v0, Landroid/content/pm/PackageInfo;->versionCode:I
    :try_end_5
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_5 .. :try_end_5} :catch_3
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4

    .line 249
    .line 250
    goto :goto_5

    .line 251
    :catch_3
    nop

    .line 252
    const/4 v0, 0x0

    .line 253
    :goto_5
    if-eq p1, v0, :cond_8

    .line 254
    .line 255
    :cond_7
    const/4 v1, 0x1

    .line 256
    :cond_8
    :try_start_6
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/d2;->i:Z

    .line 257
    .line 258
    :cond_9
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/d2;->i:Z

    .line 259
    .line 260
    if-eqz p1, :cond_a

    .line 261
    .line 262
    iput-wide v3, p0, Lcom/anagh/openliquid/internal/d2;->h:J

    .line 263
    .line 264
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/d2;->i()Lk3/d;

    .line 265
    .line 266
    .line 267
    move-result-object p1

    .line 268
    const-string v0, "#"

    .line 269
    .line 270
    invoke-virtual {p0, v0, p1, p2}, Lcom/anagh/openliquid/internal/d2;->w(Ljava/lang/String;Lf3/d;Landroid/app/backup/BackupDataOutput;)V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_4

    .line 271
    .line 272
    .line 273
    :catch_4
    :cond_a
    invoke-virtual {p0, p3}, Lcom/anagh/openliquid/internal/d2;->writeNewStateDescription(Landroid/os/ParcelFileDescriptor;)V

    .line 274
    .line 275
    .line 276
    return-void

    .line 277
    :cond_b
    :goto_6
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/d2;->h()V

    .line 278
    .line 279
    .line 280
    :try_start_7
    new-instance p1, Ljava/io/FileOutputStream;

    .line 281
    .line 282
    invoke-virtual {p3}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 283
    .line 284
    .line 285
    move-result-object p2

    .line 286
    invoke-direct {p1, p2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/FileDescriptor;)V

    .line 287
    .line 288
    .line 289
    invoke-static {v0}, Lcom/anagh/openliquid/internal/d2;->v(Lf3/d;)[B

    .line 290
    .line 291
    .line 292
    move-result-object p2

    .line 293
    invoke-virtual {p1, p2}, Ljava/io/FileOutputStream;->write([B)V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_5

    .line 294
    .line 295
    .line 296
    :catch_5
    return-void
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

.method public final r(I[B)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d2;->a:Lcom/anagh/openliquid/internal/LauncherBackupAgentHelper;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Lk3/c;

    .line 8
    .line 9
    invoke-direct {v2}, Lk3/c;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-static {p1, p2}, Lcom/anagh/openliquid/internal/d2;->q(I[B)[B

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    array-length p2, p1

    .line 17
    invoke-static {v2, p1, p2}, Lf3/d;->c(Lf3/d;[BI)V

    .line 18
    .line 19
    .line 20
    iget p1, v2, Lk3/c;->e:I

    .line 21
    .line 22
    const/16 p2, -0x65

    .line 23
    .line 24
    if-ne p1, p2, :cond_0

    .line 25
    .line 26
    iget p1, v2, Lk3/c;->f:I

    .line 27
    .line 28
    iget v3, p0, Lcom/anagh/openliquid/internal/d2;->q:I

    .line 29
    .line 30
    add-int/2addr p1, v3

    .line 31
    iput p1, v2, Lk3/c;->f:I

    .line 32
    .line 33
    :cond_0
    new-instance p1, Landroid/content/ContentValues;

    .line 34
    .line 35
    invoke-direct {p1}, Landroid/content/ContentValues;-><init>()V

    .line 36
    .line 37
    .line 38
    iget-wide v3, v2, Lk3/c;->b:J

    .line 39
    .line 40
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    const-string v4, "_id"

    .line 45
    .line 46
    invoke-virtual {p1, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 47
    .line 48
    .line 49
    iget v3, v2, Lk3/c;->f:I

    .line 50
    .line 51
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    const-string v4, "screen"

    .line 56
    .line 57
    invoke-virtual {p1, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 58
    .line 59
    .line 60
    iget v3, v2, Lk3/c;->e:I

    .line 61
    .line 62
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    const-string v4, "container"

    .line 67
    .line 68
    invoke-virtual {p1, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 69
    .line 70
    .line 71
    iget v3, v2, Lk3/c;->g:I

    .line 72
    .line 73
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    const-string v4, "cellX"

    .line 78
    .line 79
    invoke-virtual {p1, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 80
    .line 81
    .line 82
    iget v3, v2, Lk3/c;->h:I

    .line 83
    .line 84
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    const-string v4, "cellY"

    .line 89
    .line 90
    invoke-virtual {p1, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 91
    .line 92
    .line 93
    iget v3, v2, Lk3/c;->i:I

    .line 94
    .line 95
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    const-string v4, "spanX"

    .line 100
    .line 101
    invoke-virtual {p1, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 102
    .line 103
    .line 104
    iget v3, v2, Lk3/c;->j:I

    .line 105
    .line 106
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    const-string v4, "spanY"

    .line 111
    .line 112
    invoke-virtual {p1, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 113
    .line 114
    .line 115
    iget v3, v2, Lk3/c;->u:I

    .line 116
    .line 117
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    const-string v4, "rank"

    .line 122
    .line 123
    invoke-virtual {p1, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 124
    .line 125
    .line 126
    iget v3, v2, Lk3/c;->c:I

    .line 127
    .line 128
    const/4 v4, 0x1

    .line 129
    if-ne v3, v4, :cond_2

    .line 130
    .line 131
    iget v3, v2, Lk3/c;->p:I

    .line 132
    .line 133
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    const-string v5, "iconType"

    .line 138
    .line 139
    invoke-virtual {p1, v5, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 140
    .line 141
    .line 142
    iget v3, v2, Lk3/c;->p:I

    .line 143
    .line 144
    if-nez v3, :cond_1

    .line 145
    .line 146
    const-string v3, "iconPackage"

    .line 147
    .line 148
    iget-object v5, v2, Lk3/c;->q:Ljava/lang/String;

    .line 149
    .line 150
    invoke-virtual {p1, v3, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    const-string v3, "iconResource"

    .line 154
    .line 155
    iget-object v5, v2, Lk3/c;->r:Ljava/lang/String;

    .line 156
    .line 157
    invoke-virtual {p1, v3, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    :cond_1
    iget-object v3, v2, Lk3/c;->s:[B

    .line 161
    .line 162
    const-string v5, "icon"

    .line 163
    .line 164
    invoke-virtual {p1, v5, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 165
    .line 166
    .line 167
    :cond_2
    iget-object v3, v2, Lk3/c;->d:Ljava/lang/String;

    .line 168
    .line 169
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    const-string v5, "title"

    .line 174
    .line 175
    if-nez v3, :cond_3

    .line 176
    .line 177
    iget-object v3, v2, Lk3/c;->d:Ljava/lang/String;

    .line 178
    .line 179
    invoke-virtual {p1, v5, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    goto :goto_0

    .line 183
    :cond_3
    const-string v3, ""

    .line 184
    .line 185
    invoke-virtual {p1, v5, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    :goto_0
    iget-object v3, v2, Lk3/c;->n:Ljava/lang/String;

    .line 189
    .line 190
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 191
    .line 192
    .line 193
    move-result v3

    .line 194
    if-nez v3, :cond_4

    .line 195
    .line 196
    const-string v3, "intent"

    .line 197
    .line 198
    iget-object v5, v2, Lk3/c;->n:Ljava/lang/String;

    .line 199
    .line 200
    invoke-virtual {p1, v3, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    :cond_4
    iget v3, v2, Lk3/c;->c:I

    .line 204
    .line 205
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 206
    .line 207
    .line 208
    move-result-object v3

    .line 209
    const-string v5, "itemType"

    .line 210
    .line 211
    invoke-virtual {p1, v5, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 212
    .line 213
    .line 214
    invoke-static {}, Lcom/anagh/openliquid/internal/compat/q;->b()Lcom/anagh/openliquid/internal/compat/q;

    .line 215
    .line 216
    .line 217
    move-result-object v3

    .line 218
    invoke-static {v0}, Lcom/anagh/openliquid/internal/compat/r;->e(Landroid/content/Context;)Lcom/anagh/openliquid/internal/compat/r;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    invoke-virtual {v0, v3}, Lcom/anagh/openliquid/internal/compat/r;->f(Lcom/anagh/openliquid/internal/compat/q;)J

    .line 223
    .line 224
    .line 225
    move-result-wide v5

    .line 226
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    const-string v3, "profileId"

    .line 231
    .line 232
    invoke-virtual {p1, v3, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 233
    .line 234
    .line 235
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d2;->m:Lk3/b;

    .line 236
    .line 237
    if-nez v0, :cond_5

    .line 238
    .line 239
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d2;->k:Lk3/b;

    .line 240
    .line 241
    :cond_5
    iget v3, v2, Lk3/c;->c:I

    .line 242
    .line 243
    const/4 v5, 0x4

    .line 244
    const/4 v6, 0x7

    .line 245
    const/4 v7, 0x0

    .line 246
    const-string v8, "restored"

    .line 247
    .line 248
    if-ne v3, v5, :cond_8

    .line 249
    .line 250
    iget-object p2, v2, Lk3/c;->m:Ljava/lang/String;

    .line 251
    .line 252
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 253
    .line 254
    .line 255
    move-result p2

    .line 256
    if-nez p2, :cond_6

    .line 257
    .line 258
    const-string p2, "appWidgetProvider"

    .line 259
    .line 260
    iget-object v3, v2, Lk3/c;->m:Ljava/lang/String;

    .line 261
    .line 262
    invoke-virtual {p1, p2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    :cond_6
    iget p2, v2, Lk3/c;->l:I

    .line 266
    .line 267
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 268
    .line 269
    .line 270
    move-result-object p2

    .line 271
    const-string v3, "appWidgetId"

    .line 272
    .line 273
    invoke-virtual {p1, v3, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 274
    .line 275
    .line 276
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 277
    .line 278
    .line 279
    move-result-object p2

    .line 280
    invoke-virtual {p1, v8, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 281
    .line 282
    .line 283
    iget p2, v2, Lk3/c;->g:I

    .line 284
    .line 285
    iget v3, v2, Lk3/c;->i:I

    .line 286
    .line 287
    add-int/2addr p2, v3

    .line 288
    int-to-float p2, p2

    .line 289
    iget v3, v0, Lk3/b;->c:F

    .line 290
    .line 291
    cmpl-float p2, p2, v3

    .line 292
    .line 293
    if-gtz p2, :cond_7

    .line 294
    .line 295
    iget p2, v2, Lk3/c;->h:I

    .line 296
    .line 297
    iget v2, v2, Lk3/c;->j:I

    .line 298
    .line 299
    add-int/2addr p2, v2

    .line 300
    int-to-float p2, p2

    .line 301
    iget v0, v0, Lk3/b;->b:F

    .line 302
    .line 303
    cmpl-float p2, p2, v0

    .line 304
    .line 305
    if-gtz p2, :cond_7

    .line 306
    .line 307
    goto :goto_2

    .line 308
    :cond_7
    iput-boolean v7, p0, Lcom/anagh/openliquid/internal/d2;->o:Z

    .line 309
    .line 310
    new-instance p1, LX0/c;

    .line 311
    .line 312
    const-string p2, "Widget not in screen bounds, aborting restore"

    .line 313
    .line 314
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    throw p1

    .line 318
    :cond_8
    iget v5, v2, Lk3/c;->e:I

    .line 319
    .line 320
    if-ne v5, p2, :cond_a

    .line 321
    .line 322
    iget-object v5, v2, Lk3/c;->n:Ljava/lang/String;

    .line 323
    .line 324
    if-eqz v5, :cond_a

    .line 325
    .line 326
    if-eqz v3, :cond_9

    .line 327
    .line 328
    if-ne v3, v4, :cond_a

    .line 329
    .line 330
    :cond_9
    iget v3, v2, Lk3/c;->t:I

    .line 331
    .line 332
    if-eqz v3, :cond_a

    .line 333
    .line 334
    if-ge v3, v6, :cond_a

    .line 335
    .line 336
    invoke-static {v3}, Lcom/anagh/openliquid/internal/CommonAppTypeParser;->encodeItemTypeToFlag(I)I

    .line 337
    .line 338
    .line 339
    move-result v3

    .line 340
    or-int/2addr v3, v4

    .line 341
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 342
    .line 343
    .line 344
    move-result-object v3

    .line 345
    invoke-virtual {p1, v8, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 346
    .line 347
    .line 348
    goto :goto_1

    .line 349
    :cond_a
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 350
    .line 351
    .line 352
    move-result-object v3

    .line 353
    invoke-virtual {p1, v8, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 354
    .line 355
    .line 356
    :goto_1
    iget v3, v2, Lk3/c;->e:I

    .line 357
    .line 358
    if-ne v3, p2, :cond_c

    .line 359
    .line 360
    iget p2, v2, Lk3/c;->f:I

    .line 361
    .line 362
    int-to-float v2, p2

    .line 363
    iget v3, v0, Lk3/b;->d:F

    .line 364
    .line 365
    cmpl-float v2, v2, v3

    .line 366
    .line 367
    if-gez v2, :cond_b

    .line 368
    .line 369
    iget v0, v0, Lk3/b;->e:I

    .line 370
    .line 371
    if-eq p2, v0, :cond_b

    .line 372
    .line 373
    goto :goto_2

    .line 374
    :cond_b
    iput-boolean v7, p0, Lcom/anagh/openliquid/internal/d2;->o:Z

    .line 375
    .line 376
    new-instance p1, LX0/c;

    .line 377
    .line 378
    const-string p2, "Item not in hotseat bounds, aborting restore"

    .line 379
    .line 380
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 381
    .line 382
    .line 383
    throw p1

    .line 384
    :cond_c
    iget p2, v2, Lk3/c;->g:I

    .line 385
    .line 386
    int-to-float p2, p2

    .line 387
    iget v3, v0, Lk3/b;->c:F

    .line 388
    .line 389
    cmpl-float p2, p2, v3

    .line 390
    .line 391
    if-gez p2, :cond_d

    .line 392
    .line 393
    iget p2, v2, Lk3/c;->h:I

    .line 394
    .line 395
    int-to-float p2, p2

    .line 396
    iget v0, v0, Lk3/b;->b:F

    .line 397
    .line 398
    cmpl-float p2, p2, v0

    .line 399
    .line 400
    if-gez p2, :cond_d

    .line 401
    .line 402
    :goto_2
    sget-object p2, Lcom/anagh/openliquid/internal/z2;->a:Landroid/net/Uri;

    .line 403
    .line 404
    invoke-virtual {v1, p2, p1}, Landroid/content/ContentResolver;->insert(Landroid/net/Uri;Landroid/content/ContentValues;)Landroid/net/Uri;

    .line 405
    .line 406
    .line 407
    return-void

    .line 408
    :cond_d
    iput-boolean v7, p0, Lcom/anagh/openliquid/internal/d2;->o:Z

    .line 409
    .line 410
    new-instance p1, LX0/c;

    .line 411
    .line 412
    const-string p2, "Item not in desktop bounds, aborting restore"

    .line 413
    .line 414
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 415
    .line 416
    .line 417
    throw p1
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
.end method

.method public final restoreEntity(Landroid/app/backup/BackupDataInputStream;)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/d2;->o:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_0

    .line 6
    .line 7
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d2;->k:Lk3/b;

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    new-instance v0, Lcom/anagh/openliquid/internal/g1;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/anagh/openliquid/internal/d2;->a:Lcom/anagh/openliquid/internal/LauncherBackupAgentHelper;

    .line 14
    .line 15
    invoke-direct {v0, v1}, Lcom/anagh/openliquid/internal/g1;-><init>(Landroid/content/Context;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/anagh/openliquid/internal/d2;->l:Lcom/anagh/openliquid/internal/g1;

    .line 19
    .line 20
    invoke-static {v0}, Lcom/anagh/openliquid/internal/d2;->k(Lcom/anagh/openliquid/internal/g1;)Lk3/b;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lcom/anagh/openliquid/internal/d2;->k:Lk3/b;

    .line 25
    .line 26
    new-instance v0, Lcom/anagh/openliquid/internal/X0;

    .line 27
    .line 28
    iget-object v2, p0, Lcom/anagh/openliquid/internal/d2;->l:Lcom/anagh/openliquid/internal/g1;

    .line 29
    .line 30
    invoke-direct {v0, v1, v2}, Lcom/anagh/openliquid/internal/X0;-><init>(Landroid/content/Context;Lcom/anagh/openliquid/internal/g1;)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lcom/anagh/openliquid/internal/d2;->j:Lcom/anagh/openliquid/internal/X0;

    .line 34
    .line 35
    :cond_1
    invoke-virtual {p1}, Landroid/app/backup/BackupDataInputStream;->size()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iget-object v1, p0, Lcom/anagh/openliquid/internal/d2;->g:[B

    .line 40
    .line 41
    array-length v1, v1

    .line 42
    if-ge v1, v0, :cond_2

    .line 43
    .line 44
    new-array v1, v0, [B

    .line 45
    .line 46
    iput-object v1, p0, Lcom/anagh/openliquid/internal/d2;->g:[B

    .line 47
    .line 48
    :cond_2
    :try_start_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/d2;->g:[B

    .line 49
    .line 50
    const/4 v2, 0x0

    .line 51
    invoke-virtual {p1, v1, v2, v0}, Landroid/app/backup/BackupDataInputStream;->read([BII)I

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1}, Landroid/app/backup/BackupDataInputStream;->getKey()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    const-string v1, "#"

    .line 59
    .line 60
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 64
    iget-object v3, p0, Lcom/anagh/openliquid/internal/d2;->c:Ljava/util/ArrayList;

    .line 65
    .line 66
    if-eqz v1, :cond_4

    .line 67
    .line 68
    :try_start_1
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-nez p1, :cond_3

    .line 73
    .line 74
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    check-cast p1, Lk3/e;

    .line 79
    .line 80
    invoke-static {p1}, Lcom/anagh/openliquid/internal/d2;->m(Lk3/e;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/d2;->o:Z

    .line 84
    .line 85
    return-void

    .line 86
    :cond_3
    new-instance p1, Lk3/d;

    .line 87
    .line 88
    invoke-direct {p1}, Lk3/d;-><init>()V

    .line 89
    .line 90
    .line 91
    iget-object v1, p0, Lcom/anagh/openliquid/internal/d2;->g:[B

    .line 92
    .line 93
    invoke-static {v0, v1}, Lcom/anagh/openliquid/internal/d2;->q(I[B)[B

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    array-length v1, v0

    .line 98
    invoke-static {p1, v0, v1}, Lf3/d;->c(Lf3/d;[BI)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/d2;->a(Lk3/d;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/d2;->l(Lk3/d;)Z

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/d2;->o:Z
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 109
    .line 110
    return-void

    .line 111
    :cond_4
    iget-object v1, p0, Lcom/anagh/openliquid/internal/d2;->b:Ljava/util/HashSet;

    .line 112
    .line 113
    :try_start_2
    invoke-virtual {v1}, Ljava/util/HashSet;->isEmpty()Z

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-nez v2, :cond_5

    .line 118
    .line 119
    invoke-virtual {v1, p1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    if-nez v1, :cond_5

    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_5
    invoke-static {p1}, Lcom/anagh/openliquid/internal/d2;->d(Ljava/lang/String;)Lk3/e;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {v3, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    iget v1, p1, Lk3/e;->b:I

    .line 134
    .line 135
    const/4 v2, 0x1

    .line 136
    if-eq v1, v2, :cond_9

    .line 137
    .line 138
    const/4 v2, 0x2

    .line 139
    if-eq v1, v2, :cond_8

    .line 140
    .line 141
    const/4 v2, 0x3

    .line 142
    if-eq v1, v2, :cond_7

    .line 143
    .line 144
    const/4 v2, 0x4

    .line 145
    if-eq v1, v2, :cond_6

    .line 146
    .line 147
    invoke-virtual {v3, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    return-void

    .line 151
    :cond_6
    iget-object v1, p0, Lcom/anagh/openliquid/internal/d2;->g:[B

    .line 152
    .line 153
    invoke-virtual {p0, p1, v1, v0}, Lcom/anagh/openliquid/internal/d2;->u(Lk3/e;[BI)V

    .line 154
    .line 155
    .line 156
    return-void

    .line 157
    :cond_7
    iget-object v1, p0, Lcom/anagh/openliquid/internal/d2;->g:[B

    .line 158
    .line 159
    invoke-virtual {p0, p1, v1, v0}, Lcom/anagh/openliquid/internal/d2;->s(Lk3/e;[BI)V

    .line 160
    .line 161
    .line 162
    return-void

    .line 163
    :cond_8
    iget-object p1, p0, Lcom/anagh/openliquid/internal/d2;->g:[B

    .line 164
    .line 165
    invoke-virtual {p0, v0, p1}, Lcom/anagh/openliquid/internal/d2;->t(I[B)V

    .line 166
    .line 167
    .line 168
    return-void

    .line 169
    :cond_9
    iget-object p1, p0, Lcom/anagh/openliquid/internal/d2;->g:[B

    .line 170
    .line 171
    invoke-virtual {p0, v0, p1}, Lcom/anagh/openliquid/internal/d2;->r(I[B)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 172
    .line 173
    .line 174
    :catch_0
    :goto_0
    return-void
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

.method public final s(Lk3/e;[BI)V
    .locals 8

    .line 1
    new-instance v0, Lk3/f;

    .line 2
    .line 3
    invoke-direct {v0}, Lk3/f;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p3, p2}, Lcom/anagh/openliquid/internal/d2;->q(I[B)[B

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    array-length p3, p2

    .line 11
    invoke-static {v0, p2, p3}, Lf3/d;->c(Lf3/d;[BI)V

    .line 12
    .line 13
    .line 14
    iget-object p2, v0, Lk3/f;->c:[B

    .line 15
    .line 16
    array-length p3, p2

    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-static {p2, v0, p3}, Landroid/graphics/BitmapFactory;->decodeByteArray([BII)Landroid/graphics/Bitmap;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    if-nez v3, :cond_0

    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/d2;->j:Lcom/anagh/openliquid/internal/X0;

    .line 26
    .line 27
    iget-object p1, p1, Lk3/e;->c:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {p1}, Landroid/content/ComponentName;->unflattenFromString(Ljava/lang/String;)Landroid/content/ComponentName;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    iget-object v7, p0, Lcom/anagh/openliquid/internal/d2;->l:Lcom/anagh/openliquid/internal/g1;

    .line 34
    .line 35
    const-string v4, ""

    .line 36
    .line 37
    iget-wide v5, p0, Lcom/anagh/openliquid/internal/d2;->e:J

    .line 38
    .line 39
    invoke-virtual/range {v1 .. v7}, Lcom/anagh/openliquid/internal/X0;->K(Landroid/content/ComponentName;Landroid/graphics/Bitmap;Ljava/lang/String;JLcom/anagh/openliquid/internal/g1;)V

    .line 40
    .line 41
    .line 42
    return-void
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

.method public final t(I[B)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/d2;->a:Lcom/anagh/openliquid/internal/LauncherBackupAgentHelper;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lk3/g;

    .line 8
    .line 9
    invoke-direct {v1}, Lk3/g;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-static {p1, p2}, Lcom/anagh/openliquid/internal/d2;->q(I[B)[B

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    array-length p2, p1

    .line 17
    invoke-static {v1, p1, p2}, Lf3/d;->c(Lf3/d;[BI)V

    .line 18
    .line 19
    .line 20
    new-instance p1, Landroid/content/ContentValues;

    .line 21
    .line 22
    invoke-direct {p1}, Landroid/content/ContentValues;-><init>()V

    .line 23
    .line 24
    .line 25
    iget-wide v2, v1, Lk3/g;->b:J

    .line 26
    .line 27
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    const-string v2, "_id"

    .line 32
    .line 33
    invoke-virtual {p1, v2, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 34
    .line 35
    .line 36
    iget p2, v1, Lk3/g;->c:I

    .line 37
    .line 38
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    const-string v1, "screenRank"

    .line 43
    .line 44
    invoke-virtual {p1, v1, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 45
    .line 46
    .line 47
    sget-object p2, Lcom/anagh/openliquid/internal/B2;->a:Landroid/net/Uri;

    .line 48
    .line 49
    invoke-virtual {v0, p2, p1}, Landroid/content/ContentResolver;->insert(Landroid/net/Uri;Landroid/content/ContentValues;)Landroid/net/Uri;

    .line 50
    .line 51
    .line 52
    return-void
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

.method public final u(Lk3/e;[BI)V
    .locals 8

    .line 1
    new-instance p1, Lk3/h;

    .line 2
    .line 3
    invoke-direct {p1}, Lk3/h;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p3, p2}, Lcom/anagh/openliquid/internal/d2;->q(I[B)[B

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    array-length p3, p2

    .line 11
    invoke-static {p1, p2, p3}, Lf3/d;->c(Lf3/d;[BI)V

    .line 12
    .line 13
    .line 14
    iget-object p2, p1, Lk3/h;->e:Lk3/f;

    .line 15
    .line 16
    iget-object p2, p2, Lk3/f;->c:[B

    .line 17
    .line 18
    if-eqz p2, :cond_1

    .line 19
    .line 20
    const/4 p3, 0x0

    .line 21
    array-length v0, p2

    .line 22
    invoke-static {p2, p3, v0}, Landroid/graphics/BitmapFactory;->decodeByteArray([BII)Landroid/graphics/Bitmap;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/d2;->j:Lcom/anagh/openliquid/internal/X0;

    .line 30
    .line 31
    iget-object p2, p1, Lk3/h;->b:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {p2}, Landroid/content/ComponentName;->unflattenFromString(Ljava/lang/String;)Landroid/content/ComponentName;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    iget-object p2, p1, Lk3/h;->e:Lk3/f;

    .line 38
    .line 39
    iget p2, p2, Lk3/f;->b:I

    .line 40
    .line 41
    iget-object v4, p1, Lk3/h;->c:Ljava/lang/String;

    .line 42
    .line 43
    iget-wide v5, p0, Lcom/anagh/openliquid/internal/d2;->e:J

    .line 44
    .line 45
    iget-object v7, p0, Lcom/anagh/openliquid/internal/d2;->l:Lcom/anagh/openliquid/internal/g1;

    .line 46
    .line 47
    invoke-virtual/range {v1 .. v7}, Lcom/anagh/openliquid/internal/X0;->K(Landroid/content/ComponentName;Landroid/graphics/Bitmap;Ljava/lang/String;JLcom/anagh/openliquid/internal/g1;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/anagh/openliquid/internal/d2;->n:Ljava/util/HashSet;

    .line 51
    .line 52
    new-instance p3, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    iget-object v0, p1, Lk3/h;->b:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v0, "#"

    .line 63
    .line 64
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    iget v0, p1, Lk3/h;->g:I

    .line 68
    .line 69
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    const-string v0, ","

    .line 73
    .line 74
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    iget p1, p1, Lk3/h;->h:I

    .line 78
    .line 79
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {p2, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    return-void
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

.method public final w(Ljava/lang/String;Lf3/d;Landroid/app/backup/BackupDataOutput;)V
    .locals 1

    .line 1
    invoke-static {p2}, Lcom/anagh/openliquid/internal/d2;->v(Lf3/d;)[B

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    array-length v0, p2

    .line 6
    invoke-virtual {p3, p1, v0}, Landroid/app/backup/BackupDataOutput;->writeEntityHeader(Ljava/lang/String;I)I

    .line 7
    .line 8
    .line 9
    array-length p1, p2

    .line 10
    invoke-virtual {p3, p2, p1}, Landroid/app/backup/BackupDataOutput;->writeEntityData([BI)I

    .line 11
    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/d2;->i:Z

    .line 15
    .line 16
    return-void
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

.method public final writeNewStateDescription(Landroid/os/ParcelFileDescriptor;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/d2;->i()Lk3/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    new-instance v1, Ljava/io/FileOutputStream;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v1, p1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/FileDescriptor;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Lcom/anagh/openliquid/internal/d2;->v(Lf3/d;)[B

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {v1, p1}, Ljava/io/FileOutputStream;->write([B)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    :catch_0
    return-void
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
