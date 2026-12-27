.class public final Lcom/google/android/gms/internal/ads/BG;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/util/ArrayList;

.field public c:Lcom/google/android/gms/internal/ads/A0;

.field public d:J

.field public e:Z

.field public f:J

.field public final g:Lcom/google/android/gms/internal/ads/q;

.field public final h:Lcom/google/android/gms/internal/ads/yG;

.field public final synthetic i:Lcom/google/android/gms/internal/ads/CG;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/ads/CG;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/BG;->i:Lcom/google/android/gms/internal/ads/CG;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/android/gms/internal/ads/BG;->a:Landroid/content/Context;

    .line 7
    .line 8
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/sp;->e(Landroid/content/Context;)Z

    .line 9
    .line 10
    .line 11
    new-instance p1, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/BG;->b:Ljava/util/ArrayList;

    .line 17
    .line 18
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    iput-wide p1, p0, Lcom/google/android/gms/internal/ads/BG;->d:J

    .line 24
    .line 25
    sget-object p1, Lcom/google/android/gms/internal/ads/q;->l:Lcom/google/android/gms/internal/ads/q;

    .line 26
    .line 27
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/BG;->g:Lcom/google/android/gms/internal/ads/q;

    .line 28
    .line 29
    sget-object p1, Lcom/google/android/gms/internal/ads/CG;->m:Lcom/google/android/gms/internal/ads/yG;

    .line 30
    .line 31
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/BG;->h:Lcom/google/android/gms/internal/ads/yG;

    .line 32
    .line 33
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
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/google/android/gms/internal/ads/BG;->e:Z

    .line 3
    .line 4
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/BG;->d:J

    .line 10
    .line 11
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/BG;->i:Lcom/google/android/gms/internal/ads/CG;

    .line 12
    .line 13
    iget v1, v0, Lcom/google/android/gms/internal/ads/CG;->l:I

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    if-ne v1, v2, :cond_0

    .line 17
    .line 18
    iget v1, v0, Lcom/google/android/gms/internal/ads/CG;->k:I

    .line 19
    .line 20
    add-int/2addr v1, v2

    .line 21
    iput v1, v0, Lcom/google/android/gms/internal/ads/CG;->k:I

    .line 22
    .line 23
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/CG;->c:Lcom/google/android/gms/internal/ads/k;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/k;->g()V

    .line 26
    .line 27
    .line 28
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/CG;->i:Lcom/google/android/gms/internal/ads/cp;

    .line 29
    .line 30
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/K;->w(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    new-instance v2, Lcom/google/android/gms/internal/ads/hm;

    .line 34
    .line 35
    const/16 v3, 0x15

    .line 36
    .line 37
    invoke-direct {v2, v3, v0}, Lcom/google/android/gms/internal/ads/hm;-><init>(ILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/cp;->b(Ljava/lang/Runnable;)Z

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void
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
.end method

.method public final b(JJ)V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/BG;->i:Lcom/google/android/gms/internal/ads/CG;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/google/android/gms/internal/ads/CG;->b(JJ)V
    :try_end_0
    .catch Lcom/google/android/gms/internal/ads/PC; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p1

    .line 8
    new-instance p2, Lcom/google/android/gms/internal/ads/s;

    .line 9
    .line 10
    iget-object p3, p0, Lcom/google/android/gms/internal/ads/BG;->c:Lcom/google/android/gms/internal/ads/A0;

    .line 11
    .line 12
    if-nez p3, :cond_0

    .line 13
    .line 14
    new-instance p3, Lcom/google/android/gms/internal/ads/S;

    .line 15
    .line 16
    invoke-direct {p3}, Lcom/google/android/gms/internal/ads/S;-><init>()V

    .line 17
    .line 18
    .line 19
    new-instance p4, Lcom/google/android/gms/internal/ads/A0;

    .line 20
    .line 21
    invoke-direct {p4, p3}, Lcom/google/android/gms/internal/ads/A0;-><init>(Lcom/google/android/gms/internal/ads/S;)V

    .line 22
    .line 23
    .line 24
    move-object p3, p4

    .line 25
    :cond_0
    invoke-direct {p2, p1, p3}, Lcom/google/android/gms/internal/ads/s;-><init>(Ljava/lang/Exception;Lcom/google/android/gms/internal/ads/A0;)V

    .line 26
    .line 27
    .line 28
    throw p2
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

.method public final c()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/BG;->c:Lcom/google/android/gms/internal/ads/A0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/BG;->b:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/BG;->c:Lcom/google/android/gms/internal/ads/A0;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/K;->w(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/A0;->y:Lcom/google/android/gms/internal/ads/PD;

    .line 26
    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/PD;->c()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_2

    .line 34
    .line 35
    :cond_1
    sget-object v2, Lcom/google/android/gms/internal/ads/PD;->h:Lcom/google/android/gms/internal/ads/PD;

    .line 36
    .line 37
    :cond_2
    new-instance v2, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    const-string v3, "width must be positive, but is: "

    .line 40
    .line 41
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget v3, v0, Lcom/google/android/gms/internal/ads/A0;->r:I

    .line 45
    .line 46
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    const/4 v4, 0x0

    .line 54
    const/4 v5, 0x1

    .line 55
    if-lez v3, :cond_3

    .line 56
    .line 57
    const/4 v3, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_3
    const/4 v3, 0x0

    .line 60
    :goto_0
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/ads/K;->S(Ljava/lang/String;Z)V

    .line 61
    .line 62
    .line 63
    new-instance v2, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    const-string v3, "height must be positive, but is: "

    .line 66
    .line 67
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    iget v0, v0, Lcom/google/android/gms/internal/ads/A0;->s:I

    .line 71
    .line 72
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    if-lez v0, :cond_4

    .line 80
    .line 81
    const/4 v4, 0x1

    .line 82
    :cond_4
    invoke-static {v2, v4}, Lcom/google/android/gms/internal/ads/K;->S(Ljava/lang/String;Z)V

    .line 83
    .line 84
    .line 85
    throw v1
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
