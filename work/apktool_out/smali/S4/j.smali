.class public abstract LS4/j;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/String;

.field public static final b:J

.field public static final c:I

.field public static final d:I

.field public static final e:J

.field public static final f:LS4/f;

.field public static final g:LJ0/n;

.field public static final h:LJ0/n;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    const-string v1, "kotlinx.coroutines.scheduler.default.name"

    .line 3
    .line 4
    sget v2, LR4/r;->a:I

    .line 5
    .line 6
    :try_start_0
    invoke-static {v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    goto :goto_0

    .line 11
    :catch_0
    const/4 v1, 0x0

    .line 12
    :goto_0
    if-nez v1, :cond_0

    .line 13
    .line 14
    const-string v1, "DefaultDispatcher"

    .line 15
    .line 16
    :cond_0
    sput-object v1, LS4/j;->a:Ljava/lang/String;

    .line 17
    .line 18
    const-wide v7, 0x7fffffffffffffffL

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    const-wide/16 v5, 0x1

    .line 24
    .line 25
    const-string v2, "kotlinx.coroutines.scheduler.resolution.ns"

    .line 26
    .line 27
    const-wide/32 v3, 0x186a0

    .line 28
    .line 29
    .line 30
    invoke-static/range {v2 .. v8}, LR4/a;->d(Ljava/lang/String;JJJ)J

    .line 31
    .line 32
    .line 33
    move-result-wide v1

    .line 34
    sput-wide v1, LS4/j;->b:J

    .line 35
    .line 36
    sget v1, LR4/r;->a:I

    .line 37
    .line 38
    const/4 v2, 0x2

    .line 39
    if-ge v1, v2, :cond_1

    .line 40
    .line 41
    const/4 v1, 0x2

    .line 42
    :cond_1
    const/16 v2, 0x8

    .line 43
    .line 44
    const-string v3, "kotlinx.coroutines.scheduler.core.pool.size"

    .line 45
    .line 46
    invoke-static {v3, v1, v2}, LR4/a;->e(Ljava/lang/String;II)I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    sput v1, LS4/j;->c:I

    .line 51
    .line 52
    const-string v1, "kotlinx.coroutines.scheduler.max.pool.size"

    .line 53
    .line 54
    const v2, 0x1ffffe

    .line 55
    .line 56
    .line 57
    const/4 v3, 0x4

    .line 58
    invoke-static {v1, v2, v3}, LR4/a;->e(Ljava/lang/String;II)I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    sput v1, LS4/j;->d:I

    .line 63
    .line 64
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 65
    .line 66
    const-wide v7, 0x7fffffffffffffffL

    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    const-wide/16 v5, 0x1

    .line 72
    .line 73
    const-string v2, "kotlinx.coroutines.scheduler.keep.alive.sec"

    .line 74
    .line 75
    const-wide/16 v3, 0x3c

    .line 76
    .line 77
    invoke-static/range {v2 .. v8}, LR4/a;->d(Ljava/lang/String;JJJ)J

    .line 78
    .line 79
    .line 80
    move-result-wide v2

    .line 81
    invoke-virtual {v1, v2, v3}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    .line 82
    .line 83
    .line 84
    move-result-wide v1

    .line 85
    sput-wide v1, LS4/j;->e:J

    .line 86
    .line 87
    sget-object v1, LS4/f;->a:LS4/f;

    .line 88
    .line 89
    sput-object v1, LS4/j;->f:LS4/f;

    .line 90
    .line 91
    new-instance v1, LJ0/n;

    .line 92
    .line 93
    const/4 v2, 0x0

    .line 94
    invoke-direct {v1, v2, v0}, LJ0/n;-><init>(II)V

    .line 95
    .line 96
    .line 97
    sput-object v1, LS4/j;->g:LJ0/n;

    .line 98
    .line 99
    new-instance v1, LJ0/n;

    .line 100
    .line 101
    invoke-direct {v1, v0, v0}, LJ0/n;-><init>(II)V

    .line 102
    .line 103
    .line 104
    sput-object v1, LS4/j;->h:LJ0/n;

    .line 105
    .line 106
    return-void
    .line 107
.end method
