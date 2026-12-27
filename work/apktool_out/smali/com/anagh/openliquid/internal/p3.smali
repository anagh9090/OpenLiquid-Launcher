.class public final Lcom/anagh/openliquid/internal/p3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final k:Ljava/util/ArrayList;

.field public final l:Lcom/anagh/openliquid/internal/V1;

.field public final m:Landroid/os/Handler;

.field public n:Z

.field public final synthetic o:Lcom/anagh/openliquid/internal/Workspace;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/Workspace;Ljava/util/ArrayList;Lcom/anagh/openliquid/internal/V1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/anagh/openliquid/internal/p3;->o:Lcom/anagh/openliquid/internal/Workspace;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/anagh/openliquid/internal/p3;->k:Ljava/util/ArrayList;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/anagh/openliquid/internal/p3;->l:Lcom/anagh/openliquid/internal/V1;

    .line 9
    .line 10
    new-instance p1, Landroid/os/Handler;

    .line 11
    .line 12
    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lcom/anagh/openliquid/internal/p3;->m:Landroid/os/Handler;

    .line 16
    .line 17
    const/4 p2, 0x1

    .line 18
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/p3;->n:Z

    .line 19
    .line 20
    iget-object p2, p3, Lcom/anagh/openliquid/internal/V1;->a:Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    const-wide/16 p2, 0x2710

    .line 26
    .line 27
    invoke-virtual {p1, p0, p2, p3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 28
    .line 29
    .line 30
    return-void
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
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
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/p3;->l:Lcom/anagh/openliquid/internal/V1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lcom/anagh/openliquid/internal/V1;->a:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/p3;->m:Landroid/os/Handler;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0, p0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    :cond_1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/p3;->n:Z

    .line 18
    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_2
    const/4 v0, 0x0

    .line 23
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/p3;->n:Z

    .line 24
    .line 25
    iget-object v1, p0, Lcom/anagh/openliquid/internal/p3;->k:Ljava/util/ArrayList;

    .line 26
    .line 27
    if-eqz v1, :cond_4

    .line 28
    .line 29
    iget-object v2, p0, Lcom/anagh/openliquid/internal/p3;->o:Lcom/anagh/openliquid/internal/Workspace;

    .line 30
    .line 31
    iget-object v3, v2, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 32
    .line 33
    if-eqz v3, :cond_4

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    const/4 v4, 0x0

    .line 40
    :cond_3
    :goto_0
    if-ge v4, v3, :cond_4

    .line 41
    .line 42
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    add-int/lit8 v4, v4, 0x1

    .line 47
    .line 48
    check-cast v5, Lcom/anagh/openliquid/internal/b2;

    .line 49
    .line 50
    if-eqz v5, :cond_3

    .line 51
    .line 52
    iget-object v6, v5, Lcom/anagh/openliquid/internal/b2;->G:Landroid/appwidget/AppWidgetHostView;

    .line 53
    .line 54
    instance-of v7, v6, Lcom/anagh/openliquid/internal/R2;

    .line 55
    .line 56
    if-eqz v7, :cond_3

    .line 57
    .line 58
    check-cast v6, Lcom/anagh/openliquid/internal/R2;

    .line 59
    .line 60
    iget-object v7, v2, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 61
    .line 62
    invoke-virtual {v7, v6, v5, v0}, Lcom/anagh/openliquid/internal/Launcher;->removeItem(Landroid/view/View;Lcom/anagh/openliquid/internal/i1;Z)Z

    .line 63
    .line 64
    .line 65
    iget-object v6, v2, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 66
    .line 67
    invoke-virtual {v6, v5}, Lcom/anagh/openliquid/internal/Launcher;->bindAppWidget(Lcom/anagh/openliquid/internal/b2;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_4
    :goto_1
    return-void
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
