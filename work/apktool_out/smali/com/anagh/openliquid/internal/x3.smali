.class public final Lcom/anagh/openliquid/internal/x3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/TimeInterpolator;


# instance fields
.field public final a:Lcom/anagh/openliquid/internal/h1;

.field public final b:Landroid/view/animation/DecelerateInterpolator;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/anagh/openliquid/internal/h1;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v1, Lcom/anagh/openliquid/internal/w3;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v1, v0, Lcom/anagh/openliquid/internal/h1;->a:Lcom/anagh/openliquid/internal/w3;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/anagh/openliquid/internal/x3;->a:Lcom/anagh/openliquid/internal/h1;

    .line 17
    .line 18
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 19
    .line 20
    const/high16 v1, 0x40400000    # 3.0f

    .line 21
    .line 22
    invoke-direct {v0, v1}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lcom/anagh/openliquid/internal/x3;->b:Landroid/view/animation/DecelerateInterpolator;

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
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/x3;->b:Landroid/view/animation/DecelerateInterpolator;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/x3;->a:Lcom/anagh/openliquid/internal/h1;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, Lcom/anagh/openliquid/internal/h1;->getInterpolation(F)F

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, Landroid/view/animation/DecelerateInterpolator;->getInterpolation(F)F

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
