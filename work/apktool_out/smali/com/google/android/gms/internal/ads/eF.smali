.class public final Lcom/google/android/gms/internal/ads/eF;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/PF;


# instance fields
.field public final a:Lcom/google/android/gms/internal/ads/PF;

.field public b:Z

.field public final synthetic c:Lcom/google/android/gms/internal/ads/fF;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/ads/fF;Lcom/google/android/gms/internal/ads/PF;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/eF;->c:Lcom/google/android/gms/internal/ads/fF;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/eF;->a:Lcom/google/android/gms/internal/ads/PF;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/eF;->c:Lcom/google/android/gms/internal/ads/fF;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fF;->o()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/eF;->a:Lcom/google/android/gms/internal/ads/PF;

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/PF;->a()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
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

.method public final b(J)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/eF;->c:Lcom/google/android/gms/internal/ads/fF;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fF;->o()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 p1, -0x3

    .line 10
    return p1

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/eF;->a:Lcom/google/android/gms/internal/ads/PF;

    .line 12
    .line 13
    invoke-interface {v0, p1, p2}, Lcom/google/android/gms/internal/ads/PF;->b(J)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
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

.method public final c(Lcom/google/android/gms/internal/ads/es;Lcom/google/android/gms/internal/ads/YB;I)I
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/eF;->c:Lcom/google/android/gms/internal/ads/fF;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fF;->o()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, -0x3

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    return v2

    .line 11
    :cond_0
    iget-boolean v1, p0, Lcom/google/android/gms/internal/ads/eF;->b:Z

    .line 12
    .line 13
    const/4 v3, 0x4

    .line 14
    const/4 v4, -0x4

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    iput v3, p2, Lcom/google/android/gms/internal/ads/o1;->b:I

    .line 18
    .line 19
    return v4

    .line 20
    :cond_1
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fF;->e()J

    .line 21
    .line 22
    .line 23
    move-result-wide v5

    .line 24
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/eF;->a:Lcom/google/android/gms/internal/ads/PF;

    .line 25
    .line 26
    invoke-interface {v1, p1, p2, p3}, Lcom/google/android/gms/internal/ads/PF;->c(Lcom/google/android/gms/internal/ads/es;Lcom/google/android/gms/internal/ads/YB;I)I

    .line 27
    .line 28
    .line 29
    move-result p3

    .line 30
    const/4 v1, -0x5

    .line 31
    const-wide/high16 v7, -0x8000000000000000L

    .line 32
    .line 33
    if-ne p3, v1, :cond_5

    .line 34
    .line 35
    iget-object p2, p1, Lcom/google/android/gms/internal/ads/es;->k:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p2, Lcom/google/android/gms/internal/ads/A0;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    const/4 p3, 0x0

    .line 43
    iget v2, p2, Lcom/google/android/gms/internal/ads/A0;->D:I

    .line 44
    .line 45
    iget v3, p2, Lcom/google/android/gms/internal/ads/A0;->C:I

    .line 46
    .line 47
    if-nez v3, :cond_3

    .line 48
    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    const/4 v3, 0x0

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    return v1

    .line 54
    :cond_3
    :goto_0
    iget-wide v4, v0, Lcom/google/android/gms/internal/ads/fF;->o:J

    .line 55
    .line 56
    cmp-long v0, v4, v7

    .line 57
    .line 58
    if-eqz v0, :cond_4

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_4
    move p3, v2

    .line 62
    :goto_1
    new-instance v0, Lcom/google/android/gms/internal/ads/S;

    .line 63
    .line 64
    invoke-direct {v0, p2}, Lcom/google/android/gms/internal/ads/S;-><init>(Lcom/google/android/gms/internal/ads/A0;)V

    .line 65
    .line 66
    .line 67
    iput v3, v0, Lcom/google/android/gms/internal/ads/S;->B:I

    .line 68
    .line 69
    iput p3, v0, Lcom/google/android/gms/internal/ads/S;->C:I

    .line 70
    .line 71
    new-instance p2, Lcom/google/android/gms/internal/ads/A0;

    .line 72
    .line 73
    invoke-direct {p2, v0}, Lcom/google/android/gms/internal/ads/A0;-><init>(Lcom/google/android/gms/internal/ads/S;)V

    .line 74
    .line 75
    .line 76
    iput-object p2, p1, Lcom/google/android/gms/internal/ads/es;->k:Ljava/lang/Object;

    .line 77
    .line 78
    return v1

    .line 79
    :cond_5
    iget-wide v0, v0, Lcom/google/android/gms/internal/ads/fF;->o:J

    .line 80
    .line 81
    cmp-long p1, v0, v7

    .line 82
    .line 83
    if-eqz p1, :cond_8

    .line 84
    .line 85
    if-ne p3, v4, :cond_6

    .line 86
    .line 87
    iget-wide v9, p2, Lcom/google/android/gms/internal/ads/YB;->g:J

    .line 88
    .line 89
    cmp-long p1, v9, v0

    .line 90
    .line 91
    if-gez p1, :cond_7

    .line 92
    .line 93
    :cond_6
    if-ne p3, v2, :cond_8

    .line 94
    .line 95
    cmp-long p1, v5, v7

    .line 96
    .line 97
    if-nez p1, :cond_8

    .line 98
    .line 99
    iget-boolean p1, p2, Lcom/google/android/gms/internal/ads/YB;->f:Z

    .line 100
    .line 101
    if-nez p1, :cond_8

    .line 102
    .line 103
    :cond_7
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/YB;->j()V

    .line 104
    .line 105
    .line 106
    iput v3, p2, Lcom/google/android/gms/internal/ads/o1;->b:I

    .line 107
    .line 108
    const/4 p1, 0x1

    .line 109
    iput-boolean p1, p0, Lcom/google/android/gms/internal/ads/eF;->b:Z

    .line 110
    .line 111
    return v4

    .line 112
    :cond_8
    return p3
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

.method public final j()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/eF;->a:Lcom/google/android/gms/internal/ads/PF;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/google/android/gms/internal/ads/PF;->j()V

    .line 4
    .line 5
    .line 6
    return-void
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
