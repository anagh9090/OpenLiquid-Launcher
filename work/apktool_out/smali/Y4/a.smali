.class public abstract LY4/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld5/v;


# instance fields
.field public final k:Ld5/k;

.field public l:Z

.field public final synthetic m:LY4/g;


# direct methods
.method public constructor <init>(LY4/g;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY4/a;->m:LY4/g;

    .line 5
    .line 6
    new-instance v0, Ld5/k;

    .line 7
    .line 8
    iget-object p1, p1, LY4/g;->c:Ld5/q;

    .line 9
    .line 10
    iget-object p1, p1, Ld5/q;->l:Ld5/v;

    .line 11
    .line 12
    invoke-interface {p1}, Ld5/v;->b()Ld5/x;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-direct {v0, p1}, Ld5/k;-><init>(Ld5/x;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, LY4/a;->k:Ld5/k;

    .line 20
    .line 21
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


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    iget-object v0, p0, LY4/a;->m:LY4/g;

    .line 2
    .line 3
    iget v1, v0, LY4/g;->e:I

    .line 4
    .line 5
    const/4 v2, 0x6

    .line 6
    if-ne v1, v2, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    const/4 v3, 0x5

    .line 10
    if-ne v1, v3, :cond_1

    .line 11
    .line 12
    iget-object v1, p0, LY4/a;->k:Ld5/k;

    .line 13
    .line 14
    iget-object v3, v1, Ld5/k;->e:Ld5/x;

    .line 15
    .line 16
    sget-object v4, Ld5/x;->d:Ld5/w;

    .line 17
    .line 18
    iput-object v4, v1, Ld5/k;->e:Ld5/x;

    .line 19
    .line 20
    invoke-virtual {v3}, Ld5/x;->a()Ld5/x;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v3}, Ld5/x;->b()Ld5/x;

    .line 24
    .line 25
    .line 26
    iput v2, v0, LY4/g;->e:I

    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 30
    .line 31
    new-instance v2, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    const-string v3, "state: "

    .line 34
    .line 35
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget v0, v0, LY4/g;->e:I

    .line 39
    .line 40
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw v1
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

.method public final b()Ld5/x;
    .locals 1

    .line 1
    iget-object v0, p0, LY4/a;->k:Ld5/k;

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

.method public m(Ld5/f;J)J
    .locals 2

    .line 1
    iget-object v0, p0, LY4/a;->m:LY4/g;

    .line 2
    .line 3
    :try_start_0
    iget-object v1, v0, LY4/g;->c:Ld5/q;

    .line 4
    .line 5
    invoke-virtual {v1, p1, p2, p3}, Ld5/q;->m(Ld5/f;J)J

    .line 6
    .line 7
    .line 8
    move-result-wide p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-wide p1

    .line 10
    :catch_0
    move-exception p1

    .line 11
    iget-object p2, v0, LY4/g;->b:LW4/e;

    .line 12
    .line 13
    invoke-virtual {p2}, LW4/e;->i()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, LY4/a;->a()V

    .line 17
    .line 18
    .line 19
    throw p1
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
