.class public final Lm3/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Landroid/graphics/RenderNode;

.field public b:Ljava/lang/ref/WeakReference;

.field public c:Ljava/lang/ref/WeakReference;

.field public d:J

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:F

.field public j:F

.field public k:I

.field public l:I

.field public m:F

.field public n:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, -0x1

    .line 5
    .line 6
    iput-wide v0, p0, Lm3/a;->d:J

    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    iput v0, p0, Lm3/a;->e:I

    .line 10
    .line 11
    iput v0, p0, Lm3/a;->f:I

    .line 12
    .line 13
    iput v0, p0, Lm3/a;->g:I

    .line 14
    .line 15
    iput v0, p0, Lm3/a;->h:I

    .line 16
    .line 17
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 18
    .line 19
    iput v0, p0, Lm3/a;->i:F

    .line 20
    .line 21
    iput v0, p0, Lm3/a;->j:F

    .line 22
    .line 23
    const/high16 v0, -0x80000000

    .line 24
    .line 25
    iput v0, p0, Lm3/a;->k:I

    .line 26
    .line 27
    iput v0, p0, Lm3/a;->l:I

    .line 28
    .line 29
    const/high16 v0, -0x40800000    # -1.0f

    .line 30
    .line 31
    iput v0, p0, Lm3/a;->m:F

    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    iput-boolean v0, p0, Lm3/a;->n:Z

    .line 35
    .line 36
    return-void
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
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget-object v0, p0, Lm3/a;->a:Landroid/graphics/RenderNode;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-boolean v2, p0, Lm3/a;->n:Z

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->D(Landroid/graphics/RenderNode;)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-boolean v0, p0, Lm3/a;->n:Z

    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lm3/a;->a:Landroid/graphics/RenderNode;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/LD;->u(Landroid/graphics/RenderNode;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lm3/a;->a:Landroid/graphics/RenderNode;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/anagh/openliquid/internal/h0;->C(Landroid/graphics/RenderNode;)V

    .line 24
    .line 25
    .line 26
    iput-object v1, p0, Lm3/a;->a:Landroid/graphics/RenderNode;

    .line 27
    .line 28
    :cond_1
    iput-object v1, p0, Lm3/a;->b:Ljava/lang/ref/WeakReference;

    .line 29
    .line 30
    iput-object v1, p0, Lm3/a;->c:Ljava/lang/ref/WeakReference;

    .line 31
    .line 32
    const-wide/16 v0, -0x1

    .line 33
    .line 34
    iput-wide v0, p0, Lm3/a;->d:J

    .line 35
    .line 36
    const/4 v0, -0x1

    .line 37
    iput v0, p0, Lm3/a;->e:I

    .line 38
    .line 39
    iput v0, p0, Lm3/a;->f:I

    .line 40
    .line 41
    iput v0, p0, Lm3/a;->g:I

    .line 42
    .line 43
    iput v0, p0, Lm3/a;->h:I

    .line 44
    .line 45
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 46
    .line 47
    iput v0, p0, Lm3/a;->i:F

    .line 48
    .line 49
    iput v0, p0, Lm3/a;->j:F

    .line 50
    .line 51
    const/high16 v0, -0x80000000

    .line 52
    .line 53
    iput v0, p0, Lm3/a;->k:I

    .line 54
    .line 55
    iput v0, p0, Lm3/a;->l:I

    .line 56
    .line 57
    const/high16 v0, -0x40800000    # -1.0f

    .line 58
    .line 59
    iput v0, p0, Lm3/a;->m:F

    .line 60
    .line 61
    return-void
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
