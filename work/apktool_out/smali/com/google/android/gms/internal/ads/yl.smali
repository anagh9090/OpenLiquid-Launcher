.class public final synthetic Lcom/google/android/gms/internal/ads/yl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final synthetic k:Lcom/google/android/gms/internal/ads/qm;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/qm;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/yl;->k:Lcom/google/android/gms/internal/ads/qm;

    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 6

    .line 1
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/yl;->k:Lcom/google/android/gms/internal/ads/qm;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/qm;->d:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/google/android/gms/internal/ads/fm;

    .line 20
    .line 21
    iget-boolean v2, v1, Lcom/google/android/gms/internal/ads/fm;->d:Z

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    iget-boolean v2, v1, Lcom/google/android/gms/internal/ads/fm;->c:Z

    .line 27
    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/fm;->b:LM/f;

    .line 31
    .line 32
    invoke-virtual {v2}, LM/f;->e()Lcom/google/android/gms/internal/ads/r;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    new-instance v4, LM/f;

    .line 37
    .line 38
    const/4 v5, 0x4

    .line 39
    invoke-direct {v4, v5}, LM/f;-><init>(I)V

    .line 40
    .line 41
    .line 42
    iput-object v4, v1, Lcom/google/android/gms/internal/ads/fm;->b:LM/f;

    .line 43
    .line 44
    iput-boolean v3, v1, Lcom/google/android/gms/internal/ads/fm;->c:Z

    .line 45
    .line 46
    iget-object v1, v1, Lcom/google/android/gms/internal/ads/fm;->a:Ljava/lang/Object;

    .line 47
    .line 48
    iget-object v4, p1, Lcom/google/android/gms/internal/ads/qm;->c:Lcom/google/android/gms/internal/ads/am;

    .line 49
    .line 50
    invoke-interface {v4, v1, v2}, Lcom/google/android/gms/internal/ads/am;->e(Ljava/lang/Object;Lcom/google/android/gms/internal/ads/r;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/qm;->b:Lcom/google/android/gms/internal/ads/cp;

    .line 54
    .line 55
    iget-object v1, v1, Lcom/google/android/gms/internal/ads/cp;->a:Landroid/os/Handler;

    .line 56
    .line 57
    invoke-virtual {v1, v3}, Landroid/os/Handler;->hasMessages(I)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_0

    .line 62
    .line 63
    :cond_2
    const/4 p1, 0x1

    .line 64
    return p1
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
