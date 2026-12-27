.class public final synthetic Lcom/anagh/openliquid/internal/j2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Lcom/anagh/openliquid/internal/LauncherModel;

.field public final synthetic l:Lcom/anagh/openliquid/internal/l2;

.field public final synthetic m:Ljava/util/HashMap;

.field public final synthetic n:Ljava/util/ArrayList;

.field public final synthetic o:Lcom/anagh/openliquid/internal/x1;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/LauncherModel;Lcom/anagh/openliquid/internal/l2;Ljava/util/HashMap;Ljava/util/ArrayList;Lcom/anagh/openliquid/internal/x1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/j2;->k:Lcom/anagh/openliquid/internal/LauncherModel;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/j2;->l:Lcom/anagh/openliquid/internal/l2;

    iput-object p3, p0, Lcom/anagh/openliquid/internal/j2;->m:Ljava/util/HashMap;

    iput-object p4, p0, Lcom/anagh/openliquid/internal/j2;->n:Ljava/util/ArrayList;

    iput-object p5, p0, Lcom/anagh/openliquid/internal/j2;->o:Lcom/anagh/openliquid/internal/x1;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    sget-object v0, Lcom/anagh/openliquid/internal/LauncherModel;->A:Landroid/os/HandlerThread;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/j2;->k:Lcom/anagh/openliquid/internal/LauncherModel;

    .line 4
    .line 5
    invoke-static {}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->j()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/LauncherModel;->m()Lcom/anagh/openliquid/internal/l2;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v1, p0, Lcom/anagh/openliquid/internal/j2;->l:Lcom/anagh/openliquid/internal/l2;

    .line 15
    .line 16
    if-ne v1, v0, :cond_1

    .line 17
    .line 18
    new-instance v1, Ljava/util/ArrayList;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 22
    .line 23
    .line 24
    iget-object v2, p0, Lcom/anagh/openliquid/internal/j2;->m:Ljava/util/HashMap;

    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_0

    .line 39
    .line 40
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    check-cast v3, Ljava/util/Map$Entry;

    .line 45
    .line 46
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    check-cast v4, Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    check-cast v3, Lcom/anagh/openliquid/internal/compat/q;

    .line 57
    .line 58
    invoke-interface {v0, v4, v1, v3}, Lcom/anagh/openliquid/internal/l2;->bindShortcutsChanged(Ljava/util/ArrayList;Ljava/util/ArrayList;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/j2;->n:Ljava/util/ArrayList;

    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-nez v2, :cond_1

    .line 69
    .line 70
    invoke-interface {v0, v1}, Lcom/anagh/openliquid/internal/l2;->bindAppsUpdated(Ljava/util/ArrayList;)V

    .line 71
    .line 72
    .line 73
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/j2;->o:Lcom/anagh/openliquid/internal/x1;

    .line 74
    .line 75
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/x1;->run()V

    .line 76
    .line 77
    .line 78
    return-void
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
