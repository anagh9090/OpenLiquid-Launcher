.class public final synthetic Lcom/anagh/openliquid/internal/appslibrary/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw3/l;
.implements Ly3/d;


# instance fields
.field public final synthetic k:Lcom/anagh/openliquid/internal/appslibrary/n;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/appslibrary/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/i;->k:Lcom/anagh/openliquid/internal/appslibrary/n;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/i;->k:Lcom/anagh/openliquid/internal/appslibrary/n;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->G:Z

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/appslibrary/n;->P()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v1, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/appslibrary/e;->c()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    :cond_0
    iget-object v0, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method
