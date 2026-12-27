.class public final Lcom/google/android/gms/internal/ads/Um;
.super Ljava/util/TimerTask;
.source "SourceFile"


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ljava/util/Timer;

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/app/AlertDialog;Ljava/util/Timer;LD1/b;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lcom/google/android/gms/internal/ads/Um;->k:I

    .line 1
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Um;->m:Ljava/lang/Object;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/Um;->l:Ljava/util/Timer;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/Um;->n:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/ads/ad;Lcom/google/android/gms/internal/ads/Pe;Ljava/util/Timer;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lcom/google/android/gms/internal/ads/Um;->k:I

    .line 2
    iput-object p2, p0, Lcom/google/android/gms/internal/ads/Um;->n:Ljava/lang/Object;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/Um;->l:Ljava/util/Timer;

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Um;->m:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Um;->l:Ljava/util/Timer;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/Um;->n:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/Um;->m:Ljava/lang/Object;

    .line 6
    .line 7
    iget v3, p0, Lcom/google/android/gms/internal/ads/Um;->k:I

    .line 8
    .line 9
    packed-switch v3, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast v2, Lcom/google/android/gms/internal/ads/ad;

    .line 13
    .line 14
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    sget v3, LH0/c;->a:I

    .line 18
    .line 19
    sget-object v3, LI0/m;->c:LI0/b;

    .line 20
    .line 21
    invoke-virtual {v3}, LI0/c;->b()Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_0

    .line 26
    .line 27
    sget-object v3, LI0/n;->a:LI0/o;

    .line 28
    .line 29
    iget-object v2, v2, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v2, Landroid/webkit/WebView;

    .line 32
    .line 33
    invoke-interface {v3, v2}, LI0/o;->createWebView(Landroid/webkit/WebView;)Lorg/chromium/support_lib_boundary/WebViewProviderBoundaryInterface;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    const-string v3, "omidJsSessionService"

    .line 38
    .line 39
    invoke-interface {v2, v3}, Lorg/chromium/support_lib_boundary/WebViewProviderBoundaryInterface;->removeWebMessageListener(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    check-cast v1, Lcom/google/android/gms/internal/ads/Pe;

    .line 43
    .line 44
    iget-object v1, v1, Lcom/google/android/gms/internal/ads/Pe;->k:Lcom/google/android/gms/internal/ads/Qe;

    .line 45
    .line 46
    sget-object v2, Lcom/google/android/gms/ads/internal/util/J;->l:Lcom/google/android/gms/ads/internal/util/F;

    .line 47
    .line 48
    iget-object v1, v1, Lcom/google/android/gms/internal/ads/Qe;->k:Lcom/google/android/gms/internal/ads/Se;

    .line 49
    .line 50
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    new-instance v3, Lcom/google/android/gms/internal/ads/Oe;

    .line 54
    .line 55
    const/4 v4, 0x0

    .line 56
    invoke-direct {v3, v1, v4}, Lcom/google/android/gms/internal/ads/Oe;-><init>(Lcom/google/android/gms/internal/ads/Se;I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/util/Timer;->cancel()V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 67
    .line 68
    const-string v1, "This method is not supported by the current version of the framework and the current WebView APK"

    .line 69
    .line 70
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw v0

    .line 74
    :pswitch_0
    check-cast v2, Landroid/app/AlertDialog;

    .line 75
    .line 76
    invoke-virtual {v2}, Landroid/app/Dialog;->dismiss()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/util/Timer;->cancel()V

    .line 80
    .line 81
    .line 82
    check-cast v1, LD1/b;

    .line 83
    .line 84
    if-eqz v1, :cond_1

    .line 85
    .line 86
    invoke-virtual {v1}, LD1/b;->b()V

    .line 87
    .line 88
    .line 89
    :cond_1
    return-void

    .line 90
    nop

    .line 91
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
