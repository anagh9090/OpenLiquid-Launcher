.class public final LB1/y0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/ArrayList;

.field public final b:Ljava/util/Set;

.field public final c:Landroid/os/Bundle;

.field public final d:I

.field public final e:Ljava/util/Set;

.field public final f:Landroid/os/Bundle;

.field public final g:Ljava/util/Set;

.field public final h:Z

.field public final i:I

.field public j:J


# direct methods
.method public constructor <init>(LB1/x0;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, LB1/y0;->j:J

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget-object v0, p1, LB1/x0;->g:Ljava/util/ArrayList;

    .line 12
    .line 13
    iput-object v0, p0, LB1/y0;->a:Ljava/util/ArrayList;

    .line 14
    .line 15
    iget-object v0, p1, LB1/x0;->a:Ljava/util/HashSet;

    .line 16
    .line 17
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, LB1/y0;->b:Ljava/util/Set;

    .line 22
    .line 23
    iget-object v0, p1, LB1/x0;->b:Landroid/os/Bundle;

    .line 24
    .line 25
    iput-object v0, p0, LB1/y0;->c:Landroid/os/Bundle;

    .line 26
    .line 27
    iget-object v0, p1, LB1/x0;->c:Ljava/util/HashMap;

    .line 28
    .line 29
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 30
    .line 31
    .line 32
    iget v0, p1, LB1/x0;->h:I

    .line 33
    .line 34
    iput v0, p0, LB1/y0;->d:I

    .line 35
    .line 36
    iget-object v0, p1, LB1/x0;->d:Ljava/util/HashSet;

    .line 37
    .line 38
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iput-object v0, p0, LB1/y0;->e:Ljava/util/Set;

    .line 43
    .line 44
    iget-object v0, p1, LB1/x0;->e:Landroid/os/Bundle;

    .line 45
    .line 46
    iput-object v0, p0, LB1/y0;->f:Landroid/os/Bundle;

    .line 47
    .line 48
    iget-object v0, p1, LB1/x0;->f:Ljava/util/HashSet;

    .line 49
    .line 50
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iput-object v0, p0, LB1/y0;->g:Ljava/util/Set;

    .line 55
    .line 56
    iget-boolean v0, p1, LB1/x0;->i:Z

    .line 57
    .line 58
    iput-boolean v0, p0, LB1/y0;->h:Z

    .line 59
    .line 60
    iget p1, p1, LB1/x0;->j:I

    .line 61
    .line 62
    iput p1, p0, LB1/y0;->i:I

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
