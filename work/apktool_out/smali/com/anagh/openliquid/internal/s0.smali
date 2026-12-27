.class public final synthetic Lcom/anagh/openliquid/internal/s0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/TimeInterpolator;


# virtual methods
.method public final getInterpolation(F)F
    .locals 2

    .line 1
    sget-object v0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->G:Lcom/anagh/openliquid/internal/s0;

    const v0, 0x3d4ccccd    # 0.05f

    cmpg-float v1, p1, v0

    if-gez v1, :cond_0

    div-float/2addr p1, v0

    return p1

    :cond_0
    const v0, 0x3e99999a    # 0.3f

    const/high16 v1, 0x3f800000    # 1.0f

    cmpg-float v0, p1, v0

    if-gez v0, :cond_1

    return v1

    :cond_1
    sub-float/2addr v1, p1

    const p1, 0x3f333333    # 0.7f

    div-float/2addr v1, p1

    return v1
.end method
