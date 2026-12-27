.class public final Lcom/anagh/openliquid/internal/J;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/view/View;

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:J

.field public final g:J


# direct methods
.method public constructor <init>(Landroid/view/View;Lcom/anagh/openliquid/internal/i1;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/anagh/openliquid/internal/J;->b:I

    .line 6
    .line 7
    iput v0, p0, Lcom/anagh/openliquid/internal/J;->c:I

    .line 8
    .line 9
    iput-object p1, p0, Lcom/anagh/openliquid/internal/J;->a:Landroid/view/View;

    .line 10
    .line 11
    iget p1, p2, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 12
    .line 13
    iput p1, p0, Lcom/anagh/openliquid/internal/J;->b:I

    .line 14
    .line 15
    iget p1, p2, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 16
    .line 17
    iput p1, p0, Lcom/anagh/openliquid/internal/J;->c:I

    .line 18
    .line 19
    iget p1, p2, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 20
    .line 21
    iput p1, p0, Lcom/anagh/openliquid/internal/J;->d:I

    .line 22
    .line 23
    iget p1, p2, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 24
    .line 25
    iput p1, p0, Lcom/anagh/openliquid/internal/J;->e:I

    .line 26
    .line 27
    iget-wide v0, p2, Lcom/anagh/openliquid/internal/i1;->n:J

    .line 28
    .line 29
    iput-wide v0, p0, Lcom/anagh/openliquid/internal/J;->f:J

    .line 30
    .line 31
    iget-wide p1, p2, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 32
    .line 33
    iput-wide p1, p0, Lcom/anagh/openliquid/internal/J;->g:J

    .line 34
    .line 35
    return-void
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
.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Cell[view="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/anagh/openliquid/internal/J;->a:Landroid/view/View;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    const-string v1, "null"

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v1, ", x="

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    iget v1, p0, Lcom/anagh/openliquid/internal/J;->b:I

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v1, ", y="

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    iget v1, p0, Lcom/anagh/openliquid/internal/J;->c:I

    .line 38
    .line 39
    const-string v2, "]"

    .line 40
    .line 41
    invoke-static {v0, v1, v2}, Lcom/google/android/gms/internal/ads/Up;->p(Ljava/lang/StringBuilder;ILjava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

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
