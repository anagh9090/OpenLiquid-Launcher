.class public final synthetic Lcom/anagh/openliquid/activity/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:Lcom/anagh/openliquid/activity/AppsLibraryCategoryActivity;

.field public final synthetic l:I

.field public final synthetic m:I

.field public final synthetic n:Ljava/lang/String;

.field public final synthetic o:Landroidx/appcompat/app/h;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/activity/AppsLibraryCategoryActivity;IILjava/lang/String;Landroidx/appcompat/app/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/activity/c;->k:Lcom/anagh/openliquid/activity/AppsLibraryCategoryActivity;

    iput p2, p0, Lcom/anagh/openliquid/activity/c;->l:I

    iput p3, p0, Lcom/anagh/openliquid/activity/c;->m:I

    iput-object p4, p0, Lcom/anagh/openliquid/activity/c;->n:Ljava/lang/String;

    iput-object p5, p0, Lcom/anagh/openliquid/activity/c;->o:Landroidx/appcompat/app/h;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 5

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/activity/c;->n:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/anagh/openliquid/activity/c;->k:Lcom/anagh/openliquid/activity/AppsLibraryCategoryActivity;

    .line 4
    .line 5
    iget-object v1, v0, Lcom/anagh/openliquid/activity/AppsLibraryCategoryActivity;->O:LE3/b;

    .line 6
    .line 7
    iget-object v2, v1, LE3/b;->o:Ljava/util/ArrayList;

    .line 8
    .line 9
    iget v3, p0, Lcom/anagh/openliquid/activity/c;->m:I

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    iget v4, p0, Lcom/anagh/openliquid/activity/c;->l:I

    .line 14
    .line 15
    if-ltz v4, :cond_0

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-ge v4, v2, :cond_0

    .line 22
    .line 23
    iget-object v2, v1, LE3/b;->o:Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, LJ3/a;

    .line 30
    .line 31
    iput v3, v2, LJ3/a;->e:I

    .line 32
    .line 33
    invoke-virtual {v1, v4}, Lr0/D;->g(I)V

    .line 34
    .line 35
    .line 36
    :cond_0
    :try_start_0
    new-instance v1, Landroid/content/Intent;

    .line 37
    .line 38
    const-string v2, "com.anagh.openliquid.ACTION_UPDATE_CATEGORY"

    .line 39
    .line 40
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const-string v2, "EXTRA_COMPONENT_NAME"

    .line 44
    .line 45
    invoke-virtual {v1, v2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 46
    .line 47
    .line 48
    const-string p1, "EXTRA_APP_CATEGORY"

    .line 49
    .line 50
    invoke-virtual {v1, p1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {v1, p1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catchall_0
    move-exception p1

    .line 65
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    :goto_0
    invoke-virtual {v0}, Lcom/anagh/openliquid/activity/BaseActivity;->F()V

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lcom/anagh/openliquid/activity/c;->o:Landroidx/appcompat/app/h;

    .line 72
    .line 73
    invoke-virtual {p1}, Landroidx/appcompat/app/h;->dismiss()V

    .line 74
    .line 75
    .line 76
    return-void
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
    .line 108
.end method
