.class public final synthetic LL3/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# instance fields
.field public final synthetic k:Lcom/anagh/openliquid/searchview/SearchViewLayout;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/searchview/SearchViewLayout;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL3/b;->k:Lcom/anagh/openliquid/searchview/SearchViewLayout;

    return-void
.end method


# virtual methods
.method public final onPreDraw()Z
    .locals 4

    .line 1
    iget-object v0, p0, LL3/b;->k:Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->k:LL3/f;

    .line 4
    .line 5
    sget-object v2, LL3/f;->k:LL3/f;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eq v1, v2, :cond_0

    .line 9
    .line 10
    sget-object v2, LL3/f;->m:LL3/f;

    .line 11
    .line 12
    if-eq v1, v2, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    sget-boolean v1, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    iget-object v1, v0, Lcom/anagh/openliquid/searchview/SearchViewLayout;->s:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 24
    .line 25
    .line 26
    :cond_1
    invoke-virtual {v0, v3}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->M(Z)V

    .line 27
    .line 28
    .line 29
    :goto_0
    return v3
    .line 30
    .line 31
    .line 32
    .line 33
.end method
