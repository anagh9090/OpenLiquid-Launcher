.class public final synthetic Lcom/anagh/openliquid/activity/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj4/b;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/activity/IconChangeActivity;

.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/activity/IconChangeActivity;II)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/anagh/openliquid/activity/p;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/activity/p;->l:Lcom/anagh/openliquid/activity/IconChangeActivity;

    iput p2, p0, Lcom/anagh/openliquid/activity/p;->m:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final f(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/activity/p;->m:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/activity/p;->l:Lcom/anagh/openliquid/activity/IconChangeActivity;

    .line 4
    .line 5
    iget v2, p0, Lcom/anagh/openliquid/activity/p;->k:I

    .line 6
    .line 7
    check-cast p1, Landroid/graphics/Bitmap;

    .line 8
    .line 9
    packed-switch v2, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    sget v2, Lcom/anagh/openliquid/activity/IconChangeActivity;->W:I

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/app/Activity;->isFinishing()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-nez v2, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/app/Activity;->isDestroyed()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_0

    .line 25
    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    iget-object v2, v1, Lcom/anagh/openliquid/activity/IconChangeActivity;->N:LE3/e;

    .line 29
    .line 30
    invoke-virtual {v2, p1, v0}, LE3/e;->t(Landroid/graphics/Bitmap;I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/anagh/openliquid/activity/BaseActivity;->F()V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void

    .line 37
    :pswitch_0
    sget v2, Lcom/anagh/openliquid/activity/IconChangeActivity;->W:I

    .line 38
    .line 39
    invoke-virtual {v1}, Landroid/app/Activity;->isFinishing()Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-nez v2, :cond_1

    .line 44
    .line 45
    invoke-virtual {v1}, Landroid/app/Activity;->isDestroyed()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-nez v2, :cond_1

    .line 50
    .line 51
    if-eqz p1, :cond_1

    .line 52
    .line 53
    iget-object v2, v1, Lcom/anagh/openliquid/activity/IconChangeActivity;->N:LE3/e;

    .line 54
    .line 55
    invoke-virtual {v2, p1, v0}, LE3/e;->t(Landroid/graphics/Bitmap;I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1}, Lcom/anagh/openliquid/activity/BaseActivity;->F()V

    .line 59
    .line 60
    .line 61
    :cond_1
    return-void

    .line 62
    nop

    .line 63
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
    .line 108
.end method
