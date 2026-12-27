.class public final synthetic Ld4/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Ld4/m;

.field public final synthetic l:I

.field public final synthetic m:Landroid/location/Location;

.field public final synthetic n:Landroid/content/Context;

.field public final synthetic o:Z

.field public final synthetic p:Ljava/lang/String;

.field public final synthetic q:Ljava/lang/String;

.field public final synthetic r:Lcom/anagh/weather/network/o;

.field public final synthetic s:Lcom/anagh/weather/network/i;


# direct methods
.method public synthetic constructor <init>(Ld4/m;ILandroid/location/Location;Landroid/content/Context;ZLjava/lang/String;Ljava/lang/String;Lcom/anagh/weather/network/o;Lcom/anagh/weather/network/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld4/e;->k:Ld4/m;

    iput p2, p0, Ld4/e;->l:I

    iput-object p3, p0, Ld4/e;->m:Landroid/location/Location;

    iput-object p4, p0, Ld4/e;->n:Landroid/content/Context;

    iput-boolean p5, p0, Ld4/e;->o:Z

    iput-object p6, p0, Ld4/e;->p:Ljava/lang/String;

    iput-object p7, p0, Ld4/e;->q:Ljava/lang/String;

    iput-object p8, p0, Ld4/e;->r:Lcom/anagh/weather/network/o;

    iput-object p9, p0, Ld4/e;->s:Lcom/anagh/weather/network/i;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 13

    .line 1
    iget-object v0, p0, Ld4/e;->k:Ld4/m;

    .line 2
    .line 3
    iget v5, p0, Ld4/e;->l:I

    .line 4
    .line 5
    invoke-virtual {v0, v5}, Ld4/m;->m(I)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0, v5}, Ld4/m;->h(I)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v1, p0, Ld4/e;->m:Landroid/location/Location;

    .line 16
    .line 17
    move-object v2, v1

    .line 18
    iget-object v1, p0, Ld4/e;->n:Landroid/content/Context;

    .line 19
    .line 20
    iget-boolean v6, p0, Ld4/e;->o:Z

    .line 21
    .line 22
    iget-object v3, p0, Ld4/e;->p:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v4, p0, Ld4/e;->q:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v9, p0, Ld4/e;->r:Lcom/anagh/weather/network/o;

    .line 27
    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    move-object v7, v2

    .line 31
    move-object v8, v3

    .line 32
    invoke-virtual {v7}, Landroid/location/Location;->getLatitude()D

    .line 33
    .line 34
    .line 35
    move-result-wide v2

    .line 36
    invoke-virtual {v7}, Landroid/location/Location;->getLongitude()D

    .line 37
    .line 38
    .line 39
    move-result-wide v10

    .line 40
    move-object v7, v8

    .line 41
    move-object v8, v4

    .line 42
    move-object v12, v9

    .line 43
    move v9, v5

    .line 44
    move-wide v4, v10

    .line 45
    move-object v10, v12

    .line 46
    invoke-virtual/range {v0 .. v10}, Ld4/m;->j(Landroid/content/Context;DDZLjava/lang/String;Ljava/lang/String;ILcom/anagh/weather/network/o;)V

    .line 47
    .line 48
    .line 49
    invoke-static {v1, v2, v3, v4, v5}, Lcom/anagh/weather/network/n;->H(Landroid/content/Context;DD)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    move v2, v6

    .line 54
    const/4 v7, 0x1

    .line 55
    const/4 v8, 0x0

    .line 56
    iget-object v6, p0, Ld4/e;->s:Lcom/anagh/weather/network/i;

    .line 57
    .line 58
    invoke-virtual/range {v0 .. v9}, Ld4/m;->i(Landroid/content/Context;ZLjava/lang/String;Ljava/lang/String;ILcom/anagh/weather/network/i;ZZLcom/anagh/weather/network/o;)V

    .line 59
    .line 60
    .line 61
    return-void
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
