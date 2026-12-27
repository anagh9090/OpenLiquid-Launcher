.class public final synthetic Lcom/anagh/openliquid/activity/L;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/activity/WallpaperActivity;

.field public final synthetic m:I

.field public final synthetic n:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/activity/WallpaperActivity;ILjava/util/List;I)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/anagh/openliquid/activity/L;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/activity/L;->l:Lcom/anagh/openliquid/activity/WallpaperActivity;

    iput p2, p0, Lcom/anagh/openliquid/activity/L;->m:I

    iput-object p3, p0, Lcom/anagh/openliquid/activity/L;->n:Ljava/util/List;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/activity/L;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/activity/L;->l:Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 7
    .line 8
    iget v1, p0, Lcom/anagh/openliquid/activity/L;->m:I

    .line 9
    .line 10
    iget-object v2, p0, Lcom/anagh/openliquid/activity/L;->n:Ljava/util/List;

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
    iget-object v0, p0, Lcom/anagh/openliquid/activity/L;->l:Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 34
    .line 35
    iget v1, p0, Lcom/anagh/openliquid/activity/L;->m:I

    .line 36
    .line 37
    iget-object v2, p0, Lcom/anagh/openliquid/activity/L;->n:Ljava/util/List;

    .line 38
    .line 39
    iget-boolean v3, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->x0:Z

    .line 40
    .line 41
    if-nez v3, :cond_2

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
    if-ne v1, v3, :cond_2

    .line 50
    .line 51
    iget-object v1, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->S:LE3/t;

    .line 52
    .line 53
    const/4 v3, 0x0

    .line 54
    invoke-virtual {v1, v3}, LE3/t;->u(Z)V

    .line 55
    .line 56
    .line 57
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-nez v1, :cond_1

    .line 62
    .line 63
    iget-object v1, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->S:LE3/t;

    .line 64
    .line 65
    invoke-virtual {v1, v2}, LE3/t;->s(Ljava/util/List;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Lcom/anagh/openliquid/activity/BaseActivity;->F()V

    .line 69
    .line 70
    .line 71
    :cond_1
    const/4 v1, 0x1

    .line 72
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/activity/WallpaperActivity;->e0(Z)V

    .line 73
    .line 74
    .line 75
    :cond_2
    return-void

    .line 76
    :pswitch_1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/L;->l:Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 77
    .line 78
    iget v1, p0, Lcom/anagh/openliquid/activity/L;->m:I

    .line 79
    .line 80
    iget-object v2, p0, Lcom/anagh/openliquid/activity/L;->n:Ljava/util/List;

    .line 81
    .line 82
    iget-boolean v3, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->x0:Z

    .line 83
    .line 84
    if-nez v3, :cond_3

    .line 85
    .line 86
    iget-object v3, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->r0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 87
    .line 88
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    if-ne v1, v3, :cond_3

    .line 93
    .line 94
    iget-object v1, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->S:LE3/t;

    .line 95
    .line 96
    invoke-virtual {v1, v2}, LE3/t;->s(Ljava/util/List;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0}, Lcom/anagh/openliquid/activity/BaseActivity;->F()V

    .line 100
    .line 101
    .line 102
    :cond_3
    return-void

    .line 103
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 104
    .line 105
    .line 106
    .line 107
.end method
