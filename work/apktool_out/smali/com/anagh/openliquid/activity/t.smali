.class public final synthetic Lcom/anagh/openliquid/activity/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:Lcom/anagh/openliquid/activity/LabelChangeActivity;

.field public final synthetic l:Landroidx/appcompat/widget/AppCompatEditText;

.field public final synthetic m:Ljava/lang/String;

.field public final synthetic n:I

.field public final synthetic o:Ljava/lang/String;

.field public final synthetic p:Landroidx/appcompat/app/h;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/activity/LabelChangeActivity;Landroidx/appcompat/widget/AppCompatEditText;Ljava/lang/String;ILjava/lang/String;Landroidx/appcompat/app/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/activity/t;->k:Lcom/anagh/openliquid/activity/LabelChangeActivity;

    iput-object p2, p0, Lcom/anagh/openliquid/activity/t;->l:Landroidx/appcompat/widget/AppCompatEditText;

    iput-object p3, p0, Lcom/anagh/openliquid/activity/t;->m:Ljava/lang/String;

    iput p4, p0, Lcom/anagh/openliquid/activity/t;->n:I

    iput-object p5, p0, Lcom/anagh/openliquid/activity/t;->o:Ljava/lang/String;

    iput-object p6, p0, Lcom/anagh/openliquid/activity/t;->p:Landroidx/appcompat/app/h;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    sget p1, Lcom/anagh/openliquid/activity/LabelChangeActivity;->O:I

    .line 2
    .line 3
    iget-object p1, p0, Lcom/anagh/openliquid/activity/t;->k:Lcom/anagh/openliquid/activity/LabelChangeActivity;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/anagh/openliquid/activity/t;->l:Landroidx/appcompat/widget/AppCompatEditText;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/appcompat/widget/AppCompatEditText;->getText()Landroid/text/Editable;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    iget-object v1, p0, Lcom/anagh/openliquid/activity/t;->m:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_1

    .line 35
    .line 36
    iget-object v1, p1, Lcom/anagh/openliquid/activity/LabelChangeActivity;->N:LE3/p;

    .line 37
    .line 38
    iget-object v2, v1, LE3/p;->o:Ljava/util/ArrayList;

    .line 39
    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    iget v3, p0, Lcom/anagh/openliquid/activity/t;->n:I

    .line 43
    .line 44
    if-ltz v3, :cond_0

    .line 45
    .line 46
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-ge v3, v2, :cond_0

    .line 51
    .line 52
    iget-object v2, v1, LE3/p;->o:Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    check-cast v2, LJ3/a;

    .line 59
    .line 60
    iput-object v0, v2, LJ3/a;->c:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v1, v3}, Lr0/D;->g(I)V

    .line 63
    .line 64
    .line 65
    :cond_0
    invoke-virtual {p1}, Lcom/anagh/openliquid/activity/BaseActivity;->F()V

    .line 66
    .line 67
    .line 68
    new-instance v1, Landroid/content/Intent;

    .line 69
    .line 70
    const-string v2, "com.anagh.openliquid.ACTION_UPDATE_LABEL"

    .line 71
    .line 72
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    const-string v2, "EXTRA_COMPONENT_NAME"

    .line 76
    .line 77
    iget-object v3, p0, Lcom/anagh/openliquid/activity/t;->o:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {v1, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 80
    .line 81
    .line 82
    const-string v2, "EXTRA_APP_LABEL"

    .line 83
    .line 84
    invoke-virtual {v1, v2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {v1, v0}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, v1}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 95
    .line 96
    .line 97
    :cond_1
    iget-object p1, p0, Lcom/anagh/openliquid/activity/t;->p:Landroidx/appcompat/app/h;

    .line 98
    .line 99
    invoke-virtual {p1}, Landroidx/appcompat/app/h;->dismiss()V

    .line 100
    .line 101
    .line 102
    return-void
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
.end method
