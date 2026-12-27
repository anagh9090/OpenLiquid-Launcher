.class public Lcom/anagh/openliquid/internal/util/ConfigMonitor;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public b:F

.field public c:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lcom/anagh/openliquid/internal/util/ConfigMonitor;->a:Landroid/content/Context;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget v0, p1, Landroid/content/res/Configuration;->fontScale:F

    .line 19
    .line 20
    iput v0, p0, Lcom/anagh/openliquid/internal/util/ConfigMonitor;->b:F

    .line 21
    .line 22
    sget-boolean v0, Lcom/anagh/openliquid/internal/f3;->m:Z

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iget p1, p1, Landroid/content/res/Configuration;->densityDpi:I

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p1, 0x0

    .line 30
    :goto_0
    iput p1, p0, Lcom/anagh/openliquid/internal/util/ConfigMonitor;->c:I

    .line 31
    .line 32
    return-void
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/util/ConfigMonitor;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    sget-boolean p2, Lcom/anagh/openliquid/internal/f3;->m:Z

    .line 12
    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    iget p2, p1, Landroid/content/res/Configuration;->densityDpi:I

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p2, 0x0

    .line 19
    :goto_0
    iget p1, p1, Landroid/content/res/Configuration;->fontScale:F

    .line 20
    .line 21
    iget v0, p0, Lcom/anagh/openliquid/internal/util/ConfigMonitor;->c:I

    .line 22
    .line 23
    if-eq v0, p2, :cond_1

    .line 24
    .line 25
    iput p2, p0, Lcom/anagh/openliquid/internal/util/ConfigMonitor;->c:I

    .line 26
    .line 27
    const/high16 p2, -0x40800000    # -1.0f

    .line 28
    .line 29
    sput p2, Lcom/anagh/openliquid/internal/b0;->n0:F

    .line 30
    .line 31
    :cond_1
    iget p2, p0, Lcom/anagh/openliquid/internal/util/ConfigMonitor;->b:F

    .line 32
    .line 33
    cmpl-float p2, p2, p1

    .line 34
    .line 35
    if-eqz p2, :cond_2

    .line 36
    .line 37
    iput p1, p0, Lcom/anagh/openliquid/internal/util/ConfigMonitor;->b:F

    .line 38
    .line 39
    :cond_2
    return-void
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
.end method
