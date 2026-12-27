.class public final synthetic Lcom/anagh/openliquid/activity/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/activity/BaseActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/activity/BaseActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/activity/b;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/activity/b;->l:Lcom/anagh/openliquid/activity/BaseActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/b;->l:Lcom/anagh/openliquid/activity/BaseActivity;

    .line 2
    .line 3
    iget v1, p0, Lcom/anagh/openliquid/activity/b;->k:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget v1, Lcom/anagh/openliquid/activity/LabelChangeActivity;->O:I

    .line 9
    .line 10
    check-cast v0, Lcom/anagh/openliquid/activity/LabelChangeActivity;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iget v0, v0, Lcom/anagh/openliquid/activity/LabelChangeActivity;->L:I

    .line 17
    .line 18
    invoke-static {v1, v0}, Lc2/a;->H(Landroid/content/Context;I)Ljava/util/ArrayList;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0

    .line 23
    :pswitch_0
    sget v1, Lcom/anagh/openliquid/activity/AppsLibraryCategoryActivity;->Q:I

    .line 24
    .line 25
    check-cast v0, Lcom/anagh/openliquid/activity/AppsLibraryCategoryActivity;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v0, v0, Lcom/anagh/openliquid/activity/AppsLibraryCategoryActivity;->M:I

    .line 32
    .line 33
    invoke-static {v1, v0}, Lc2/a;->H(Landroid/content/Context;I)Ljava/util/ArrayList;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    return-object v0

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
