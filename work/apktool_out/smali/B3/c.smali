.class public final LB3/c;
.super Lcom/anagh/openliquid/internal/Q2;
.source "SourceFile"


# instance fields
.field public final C:I

.field public final D:Lcom/anagh/openliquid/internal/c2;

.field public E:Landroid/appwidget/AppWidgetHostView;

.field public F:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/Launcher;Lcom/anagh/openliquid/internal/c2;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/i1;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, LB3/c;->F:Landroid/os/Bundle;

    .line 6
    .line 7
    iget-boolean v0, p2, Lcom/anagh/openliquid/internal/c2;->k:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x5

    .line 12
    iput v0, p0, Lcom/anagh/openliquid/internal/i1;->l:I

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x4

    .line 16
    iput v0, p0, Lcom/anagh/openliquid/internal/i1;->l:I

    .line 17
    .line 18
    :goto_0
    iput-object p2, p0, LB3/c;->D:Lcom/anagh/openliquid/internal/c2;

    .line 19
    .line 20
    invoke-static {p1}, Lcom/anagh/openliquid/internal/compat/c;->f(Landroid/content/Context;)Lcom/anagh/openliquid/internal/compat/c;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1, p2}, Lcom/anagh/openliquid/internal/compat/c;->h(Lcom/anagh/openliquid/internal/c2;)Lcom/anagh/openliquid/internal/compat/q;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lcom/anagh/openliquid/internal/i1;->A:Lcom/anagh/openliquid/internal/compat/q;

    .line 29
    .line 30
    iget-object p1, p2, Landroid/appwidget/AppWidgetProviderInfo;->provider:Landroid/content/ComponentName;

    .line 31
    .line 32
    iput-object p1, p0, Lcom/anagh/openliquid/internal/Q2;->B:Landroid/content/ComponentName;

    .line 33
    .line 34
    iget p1, p2, Landroid/appwidget/AppWidgetProviderInfo;->previewImage:I

    .line 35
    .line 36
    iput p1, p0, LB3/c;->C:I

    .line 37
    .line 38
    iget p1, p2, Lcom/anagh/openliquid/internal/c2;->l:I

    .line 39
    .line 40
    iput p1, p0, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 41
    .line 42
    iget p1, p2, Lcom/anagh/openliquid/internal/c2;->m:I

    .line 43
    .line 44
    iput p1, p0, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 45
    .line 46
    iget p1, p2, Lcom/anagh/openliquid/internal/c2;->n:I

    .line 47
    .line 48
    iput p1, p0, Lcom/anagh/openliquid/internal/i1;->s:I

    .line 49
    .line 50
    iget p1, p2, Lcom/anagh/openliquid/internal/c2;->o:I

    .line 51
    .line 52
    iput p1, p0, Lcom/anagh/openliquid/internal/i1;->t:I

    .line 53
    .line 54
    return-void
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
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Q2;->B:Landroid/content/ComponentName;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Q2;->B:Landroid/content/ComponentName;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/content/ComponentName;->getShortClassName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    new-instance v2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v3, "PendingAddWidgetInfo package="

    .line 16
    .line 17
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v0, ", name="

    .line 24
    .line 25
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0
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
