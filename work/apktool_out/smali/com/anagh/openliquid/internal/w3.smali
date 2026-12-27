.class public final Lcom/anagh/openliquid/internal/w3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/TimeInterpolator;


# virtual methods
.method public final getInterpolation(F)F
    .locals 1

    const v0, 0x3eb33333    # 0.35f

    add-float/2addr p1, v0

    div-float/2addr v0, p1

    const/high16 p1, 0x3f800000    # 1.0f

    sub-float/2addr p1, v0

    const v0, 0x3f3da130

    div-float/2addr p1, v0

    return p1
.end method
