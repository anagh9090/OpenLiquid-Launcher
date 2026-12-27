.class public final Lcom/anagh/openliquid/internal/compat/v;
.super Lcom/anagh/openliquid/internal/compat/t;
.source "SourceFile"


# virtual methods
.method public final j(Lcom/anagh/openliquid/internal/compat/q;)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/compat/s;->e:Landroid/os/UserManager;

    .line 4
    .line 5
    iget-object p1, p1, Lcom/anagh/openliquid/internal/compat/q;->a:Landroid/os/UserHandle;

    .line 6
    .line 7
    invoke-static {v0, p1}, Lcom/anagh/openliquid/internal/compat/u;->t(Landroid/os/UserManager;Landroid/os/UserHandle;)Z

    .line 8
    .line 9
    .line 10
    move-result p1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return p1

    .line 12
    :catch_0
    :cond_0
    const/4 p1, 0x0

    .line 13
    return p1
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
