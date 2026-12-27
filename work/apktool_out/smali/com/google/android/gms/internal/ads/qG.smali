.class public final synthetic Lcom/google/android/gms/internal/ads/qG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Lcom/google/android/gms/internal/ads/rG;

.field public final synthetic l:I

.field public final synthetic m:J

.field public final synthetic n:J


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/rG;IJJ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/qG;->k:Lcom/google/android/gms/internal/ads/rG;

    iput p2, p0, Lcom/google/android/gms/internal/ads/qG;->l:I

    iput-wide p3, p0, Lcom/google/android/gms/internal/ads/qG;->m:J

    iput-wide p5, p0, Lcom/google/android/gms/internal/ads/qG;->n:J

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/qG;->k:Lcom/google/android/gms/internal/ads/rG;

    .line 2
    .line 3
    iget-wide v6, p0, Lcom/google/android/gms/internal/ads/qG;->n:J

    .line 4
    .line 5
    iget v3, p0, Lcom/google/android/gms/internal/ads/qG;->l:I

    .line 6
    .line 7
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/rG;->b:Lcom/google/android/gms/internal/ads/HD;

    .line 8
    .line 9
    iget-wide v4, p0, Lcom/google/android/gms/internal/ads/qG;->m:J

    .line 10
    .line 11
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/HD;->n:Lcom/google/android/gms/internal/ads/g6;

    .line 12
    .line 13
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/g6;->l:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v2, Lcom/google/android/gms/internal/ads/ru;

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    iget-object v1, v1, Lcom/google/android/gms/internal/ads/g6;->l:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v1, Lcom/google/android/gms/internal/ads/ru;

    .line 28
    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_1

    .line 36
    .line 37
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    add-int/lit8 v2, v2, -0x1

    .line 42
    .line 43
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 49
    .line 50
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 51
    .line 52
    .line 53
    throw v0

    .line 54
    :cond_2
    const/4 v2, 0x0

    .line 55
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/ru;->r(I)Lcom/google/android/gms/internal/ads/pu;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    :cond_3
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/pu;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/pu;->hasNext()Z

    .line 64
    .line 65
    .line 66
    move-result v8

    .line 67
    if-nez v8, :cond_3

    .line 68
    .line 69
    move-object v1, v2

    .line 70
    :goto_0
    check-cast v1, Lcom/google/android/gms/internal/ads/wF;

    .line 71
    .line 72
    :goto_1
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/ads/HD;->j(Lcom/google/android/gms/internal/ads/wF;)Lcom/google/android/gms/internal/ads/DD;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    new-instance v1, Lcom/google/android/gms/internal/ads/a2;

    .line 77
    .line 78
    invoke-direct/range {v1 .. v7}, Lcom/google/android/gms/internal/ads/a2;-><init>(Lcom/google/android/gms/internal/ads/DD;IJJ)V

    .line 79
    .line 80
    .line 81
    const/16 v3, 0x3ee

    .line 82
    .line 83
    invoke-virtual {v0, v2, v3, v1}, Lcom/google/android/gms/internal/ads/HD;->i(Lcom/google/android/gms/internal/ads/DD;ILcom/google/android/gms/internal/ads/Ul;)V

    .line 84
    .line 85
    .line 86
    return-void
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
