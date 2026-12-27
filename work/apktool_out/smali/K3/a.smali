.class public final LK3/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Lcom/anagh/openliquid/internal/Launcher;

.field public b:Ljava/util/List;


# virtual methods
.method public final a(Ljava/util/List;)V
    .locals 1

    .line 1
    iget-object v0, p0, LK3/a;->b:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LK3/a;->b:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    if-eqz p1, :cond_2

    .line 13
    .line 14
    iget-object v0, p0, LK3/a;->b:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v0, p1}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    return-void

    .line 24
    :cond_2
    :goto_0
    iput-object p1, p0, LK3/a;->b:Ljava/util/List;

    .line 25
    .line 26
    iget-object v0, p0, LK3/a;->a:Lcom/anagh/openliquid/internal/Launcher;

    .line 27
    .line 28
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/Launcher;->updateIconBadges(Ljava/util/List;)V

    .line 29
    .line 30
    .line 31
    return-void
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
