.class public final synthetic Lcom/anagh/openliquid/themestudio/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/themestudio/PopularThemesActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/themestudio/PopularThemesActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/themestudio/a;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/themestudio/a;->l:Lcom/anagh/openliquid/themestudio/PopularThemesActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/themestudio/a;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/a;->l:Lcom/anagh/openliquid/themestudio/PopularThemesActivity;

    .line 7
    .line 8
    iget-boolean v1, v0, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->i0:Z

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    iget-object v1, v0, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->c0:LO3/e;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->F()V

    .line 17
    .line 18
    .line 19
    iget-object v0, v0, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->c0:LO3/e;

    .line 20
    .line 21
    iget v1, v0, LO3/e;->v:I

    .line 22
    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 24
    .line 25
    iput v1, v0, LO3/e;->v:I

    .line 26
    .line 27
    iget-object v1, v0, LO3/e;->u:Ljava/util/HashSet;

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/util/HashSet;->clear()V

    .line 30
    .line 31
    .line 32
    iget-object v1, v0, LO3/e;->t:Landroid/util/LruCache;

    .line 33
    .line 34
    invoke-virtual {v1}, Landroid/util/LruCache;->evictAll()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Lr0/D;->f()V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void

    .line 41
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/a;->l:Lcom/anagh/openliquid/themestudio/PopularThemesActivity;

    .line 42
    .line 43
    iget-object v1, v0, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->H:Landroid/os/Handler;

    .line 44
    .line 45
    new-instance v2, Lcom/anagh/openliquid/themestudio/a;

    .line 46
    .line 47
    const/4 v3, 0x1

    .line 48
    invoke-direct {v2, v0, v3}, Lcom/anagh/openliquid/themestudio/a;-><init>(Lcom/anagh/openliquid/themestudio/PopularThemesActivity;I)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
