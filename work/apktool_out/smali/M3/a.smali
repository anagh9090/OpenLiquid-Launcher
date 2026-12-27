.class public final LM3/a;
.super Landroid/database/ContentObserver;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Landroid/os/Handler;I)V
    .locals 0

    .line 1
    iput p3, p0, LM3/a;->a:I

    iput-object p1, p0, LM3/a;->b:Ljava/lang/Object;

    invoke-direct {p0, p2}, Landroid/database/ContentObserver;-><init>(Landroid/os/Handler;)V

    return-void
.end method

.method public constructor <init>(Lm/D0;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LM3/a;->a:I

    .line 2
    iput-object p1, p0, LM3/a;->b:Ljava/lang/Object;

    .line 3
    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    invoke-direct {p0, p1}, Landroid/database/ContentObserver;-><init>(Landroid/os/Handler;)V

    return-void
.end method


# virtual methods
.method public deliverSelfNotifications()Z
    .locals 1

    .line 1
    iget v0, p0, LM3/a;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Landroid/database/ContentObserver;->deliverSelfNotifications()Z

    move-result v0

    return v0

    :pswitch_0
    const/4 v0, 0x1

    return v0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public onChange(Z)V
    .locals 4

    const/4 v0, 0x0

    iget-object v1, p0, LM3/a;->b:Ljava/lang/Object;

    iget v2, p0, LM3/a;->a:I

    packed-switch v2, :pswitch_data_0

    invoke-super {p0, p1}, Landroid/database/ContentObserver;->onChange(Z)V

    return-void

    .line 1
    :pswitch_0
    invoke-super {p0, p1}, Landroid/database/ContentObserver;->onChange(Z)V

    .line 2
    check-cast v1, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;

    iget-boolean p1, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->j1:Z

    if-eqz p1, :cond_0

    .line 3
    iget-object p1, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->k1:Landroid/os/Handler;

    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    const-wide/16 v2, 0x1388

    .line 4
    iget-object v0, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/FavoriteContactWidget;->l1:Lcom/google/android/gms/ads/internal/util/G;

    invoke-virtual {p1, v0, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_0
    return-void

    .line 5
    :pswitch_1
    invoke-super {p0, p1}, Landroid/database/ContentObserver;->onChange(Z)V

    .line 6
    sget p1, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->J1:I

    .line 7
    check-cast v1, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;

    invoke-virtual {v1}, LD3/d;->q0()Z

    move-result p1

    if-nez p1, :cond_1

    .line 8
    invoke-virtual {v1}, Landroid/view/View;->isAttachedToWindow()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-boolean p1, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->t1:Z

    if-eqz p1, :cond_1

    .line 9
    iget-object p1, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->E1:Landroid/os/Handler;

    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    const-wide/16 v2, 0x5dc

    .line 10
    iget-object v0, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/CalendarWidget;->F1:LB3/l;

    invoke-virtual {p1, v0, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_1
    return-void

    .line 11
    :pswitch_2
    check-cast v1, Lm/D0;

    iget-boolean p1, v1, LS/a;->l:Z

    if-eqz p1, :cond_2

    .line 12
    iget-object p1, v1, LS/a;->m:Landroid/database/Cursor;

    if-eqz p1, :cond_2

    invoke-interface {p1}, Landroid/database/Cursor;->isClosed()Z

    move-result p1

    if-nez p1, :cond_2

    .line 13
    iget-object p1, v1, LS/a;->m:Landroid/database/Cursor;

    invoke-interface {p1}, Landroid/database/Cursor;->requery()Z

    move-result p1

    iput-boolean p1, v1, LS/a;->k:Z

    :cond_2
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onChange(ZLandroid/net/Uri;)V
    .locals 4

    iget v0, p0, LM3/a;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1, p2}, Landroid/database/ContentObserver;->onChange(ZLandroid/net/Uri;)V

    return-void

    .line 14
    :pswitch_0
    iget-object p1, p0, LM3/a;->b:Ljava/lang/Object;

    check-cast p1, LM3/c;

    iget-boolean p2, p1, LM3/c;->g:Z

    if-eqz p2, :cond_0

    goto :goto_0

    .line 15
    :cond_0
    iget-wide v0, p1, LM3/c;->j:J

    const-wide/16 v2, 0x1

    add-long/2addr v0, v2

    iput-wide v0, p1, LM3/c;->j:J

    .line 16
    iget-object p2, p1, LM3/c;->c:Landroid/os/Handler;

    iget-object p1, p1, LM3/c;->k:LA3/h;

    invoke-virtual {p2, p1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    const-wide/16 v0, 0x12c

    .line 17
    invoke-virtual {p2, p1, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :goto_0
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
