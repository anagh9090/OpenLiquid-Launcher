.class public final synthetic Ld4/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Ld4/m;

.field public final synthetic l:Ljava/util/List;

.field public final synthetic m:Landroid/content/Context;

.field public final synthetic n:D

.field public final synthetic o:D

.field public final synthetic p:Ljava/lang/String;

.field public final synthetic q:Z

.field public final synthetic r:Z

.field public final synthetic s:Ljava/lang/String;

.field public final synthetic t:I


# direct methods
.method public synthetic constructor <init>(Ld4/m;Ljava/util/List;Landroid/content/Context;DDLjava/lang/String;ZZLjava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld4/g;->k:Ld4/m;

    iput-object p2, p0, Ld4/g;->l:Ljava/util/List;

    iput-object p3, p0, Ld4/g;->m:Landroid/content/Context;

    iput-wide p4, p0, Ld4/g;->n:D

    iput-wide p6, p0, Ld4/g;->o:D

    iput-object p8, p0, Ld4/g;->p:Ljava/lang/String;

    iput-boolean p9, p0, Ld4/g;->q:Z

    iput-boolean p10, p0, Ld4/g;->r:Z

    iput-object p11, p0, Ld4/g;->s:Ljava/lang/String;

    iput p12, p0, Ld4/g;->t:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 12

    .line 1
    iget-object v0, p0, Ld4/g;->k:Ld4/m;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Ld4/g;->l:Ljava/util/List;

    .line 7
    .line 8
    invoke-static {v1}, Ld4/m;->f(Ljava/util/List;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    move-object v3, v2

    .line 17
    iget-object v2, p0, Ld4/g;->m:Landroid/content/Context;

    .line 18
    .line 19
    iget-wide v4, p0, Ld4/g;->n:D

    .line 20
    .line 21
    iget-wide v6, p0, Ld4/g;->o:D

    .line 22
    .line 23
    iget-object v8, p0, Ld4/g;->p:Ljava/lang/String;

    .line 24
    .line 25
    if-nez v1, :cond_0

    .line 26
    .line 27
    invoke-static/range {v2 .. v8}, Lcom/anagh/weather/network/n;->G(Landroid/content/Context;Ljava/lang/String;DDLjava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    move-object v1, v2

    .line 31
    move-object v2, v3

    .line 32
    move-wide v3, v4

    .line 33
    move-wide v5, v6

    .line 34
    iget-boolean v7, p0, Ld4/g;->q:Z

    .line 35
    .line 36
    move-object v10, v8

    .line 37
    iget-boolean v8, p0, Ld4/g;->r:Z

    .line 38
    .line 39
    iget-object v9, p0, Ld4/g;->s:Ljava/lang/String;

    .line 40
    .line 41
    iget v11, p0, Ld4/g;->t:I

    .line 42
    .line 43
    invoke-virtual/range {v0 .. v11}, Ld4/m;->g(Landroid/content/Context;Ljava/lang/String;DDZZLjava/lang/String;Ljava/lang/String;I)V

    .line 44
    .line 45
    .line 46
    return-void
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
