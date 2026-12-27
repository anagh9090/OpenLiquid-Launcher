.class public final synthetic Lcom/anagh/openliquid/activity/K;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/activity/WallpaperActivity;

.field public final synthetic m:I

.field public final synthetic n:Ljava/util/ArrayList;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/activity/WallpaperActivity;ILjava/util/ArrayList;I)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/anagh/openliquid/activity/K;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/activity/K;->l:Lcom/anagh/openliquid/activity/WallpaperActivity;

    iput p2, p0, Lcom/anagh/openliquid/activity/K;->m:I

    iput-object p3, p0, Lcom/anagh/openliquid/activity/K;->n:Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/activity/K;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/activity/K;->l:Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 7
    .line 8
    iget v1, p0, Lcom/anagh/openliquid/activity/K;->m:I

    .line 9
    .line 10
    iget-object v2, p0, Lcom/anagh/openliquid/activity/K;->n:Ljava/util/ArrayList;

    .line 11
    .line 12
    iget-boolean v3, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->x0:Z

    .line 13
    .line 14
    if-nez v3, :cond_0

    .line 15
    .line 16
    iget-object v3, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->r0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 17
    .line 18
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-ne v1, v3, :cond_0

    .line 23
    .line 24
    iget-object v1, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->S:LE3/t;

    .line 25
    .line 26
    invoke-virtual {v1, v2}, LE3/t;->s(Ljava/util/List;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/anagh/openliquid/activity/BaseActivity;->F()V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void

    .line 33
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/activity/K;->l:Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 34
    .line 35
    iget v1, p0, Lcom/anagh/openliquid/activity/K;->m:I

    .line 36
    .line 37
    iget-object v2, p0, Lcom/anagh/openliquid/activity/K;->n:Ljava/util/ArrayList;

    .line 38
    .line 39
    iget-boolean v3, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->x0:Z

    .line 40
    .line 41
    if-nez v3, :cond_1

    .line 42
    .line 43
    iget-object v3, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->r0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 44
    .line 45
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-ne v1, v3, :cond_1

    .line 50
    .line 51
    iget-object v1, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->S:LE3/t;

    .line 52
    .line 53
    invoke-virtual {v1, v2}, LE3/t;->t(Ljava/util/ArrayList;)V

    .line 54
    .line 55
    .line 56
    iget-object v1, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->S:LE3/t;

    .line 57
    .line 58
    const/4 v2, 0x1

    .line 59
    invoke-virtual {v1, v2}, LE3/t;->u(Z)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, Lcom/anagh/openliquid/activity/BaseActivity;->F()V

    .line 63
    .line 64
    .line 65
    :cond_1
    return-void

    .line 66
    nop

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
