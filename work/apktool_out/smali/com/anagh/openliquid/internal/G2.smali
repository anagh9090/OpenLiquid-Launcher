.class public final Lcom/anagh/openliquid/internal/G2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/TimeInterpolator;


# instance fields
.field public final a:F


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x64

    .line 5
    .line 6
    int-to-double v0, v0

    .line 7
    const/high16 v2, -0x40800000    # -1.0f

    .line 8
    .line 9
    float-to-double v2, v2

    .line 10
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    neg-double v0, v0

    .line 15
    double-to-float v0, v0

    .line 16
    const/high16 v1, 0x3f800000    # 1.0f

    .line 17
    .line 18
    add-float/2addr v0, v1

    .line 19
    const/4 v2, 0x0

    .line 20
    int-to-float v2, v2

    .line 21
    mul-float v2, v2, v1

    .line 22
    .line 23
    add-float/2addr v2, v0

    .line 24
    div-float/2addr v1, v2

    .line 25
    iput v1, p0, Lcom/anagh/openliquid/internal/G2;->a:F

    .line 26
    .line 27
    return-void
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method


# virtual methods
.method public final getInterpolation(F)F
    .locals 5

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/lang/Float;->compare(FF)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    return v0

    .line 10
    :cond_0
    const/16 v1, 0x64

    .line 11
    .line 12
    int-to-double v1, v1

    .line 13
    neg-float v3, p1

    .line 14
    float-to-double v3, v3

    .line 15
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->pow(DD)D

    .line 16
    .line 17
    .line 18
    move-result-wide v1

    .line 19
    neg-double v1, v1

    .line 20
    double-to-float v1, v1

    .line 21
    add-float/2addr v1, v0

    .line 22
    const/4 v0, 0x0

    .line 23
    int-to-float v0, v0

    .line 24
    mul-float v0, v0, p1

    .line 25
    .line 26
    add-float/2addr v0, v1

    .line 27
    iget p1, p0, Lcom/anagh/openliquid/internal/G2;->a:F

    .line 28
    .line 29
    mul-float v0, v0, p1

    .line 30
    .line 31
    return v0
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
