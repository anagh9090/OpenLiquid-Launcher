.class public final synthetic Lcom/anagh/openliquid/internal/t1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/Launcher;

.field public final synthetic m:Lcom/anagh/openliquid/internal/b2;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/Launcher;Lcom/anagh/openliquid/internal/b2;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/anagh/openliquid/internal/t1;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/t1;->l:Lcom/anagh/openliquid/internal/Launcher;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/t1;->m:Lcom/anagh/openliquid/internal/b2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/t1;->m:Lcom/anagh/openliquid/internal/b2;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/t1;->l:Lcom/anagh/openliquid/internal/Launcher;

    .line 4
    .line 5
    iget v2, p0, Lcom/anagh/openliquid/internal/t1;->k:I

    .line 6
    .line 7
    packed-switch v2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    sget-object v2, Lcom/anagh/openliquid/internal/Launcher;->USER_HAS_MIGRATED:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-static {v1, v0}, Lcom/anagh/openliquid/internal/LauncherModel;->G(Landroid/content/Context;Lcom/anagh/openliquid/internal/i1;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_0
    sget-object v2, Lcom/anagh/openliquid/internal/Launcher;->USER_HAS_MIGRATED:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    invoke-static {v1, v0}, Lcom/anagh/openliquid/internal/LauncherModel;->G(Landroid/content/Context;Lcom/anagh/openliquid/internal/i1;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :pswitch_1
    sget-object v2, Lcom/anagh/openliquid/internal/Launcher;->USER_HAS_MIGRATED:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    invoke-static {v1, v0}, Lcom/anagh/openliquid/internal/LauncherModel;->f(Landroid/content/Context;Lcom/anagh/openliquid/internal/i1;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :pswitch_2
    sget-object v2, Lcom/anagh/openliquid/internal/Launcher;->USER_HAS_MIGRATED:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    invoke-static {v1, v0}, Lcom/anagh/openliquid/internal/LauncherModel;->f(Landroid/content/Context;Lcom/anagh/openliquid/internal/i1;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :pswitch_3
    sget-object v2, Lcom/anagh/openliquid/internal/Launcher;->USER_HAS_MIGRATED:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    invoke-static {v1, v0}, Lcom/anagh/openliquid/internal/LauncherModel;->G(Landroid/content/Context;Lcom/anagh/openliquid/internal/i1;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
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
