.class public final Lcom/google/android/gms/internal/ads/ad;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/jr;


# static fields
.field public static p:Lcom/google/android/gms/internal/ads/ad;


# instance fields
.field public final synthetic k:I

.field public l:Ljava/lang/Object;

.field public m:Ljava/lang/Object;

.field public n:Ljava/lang/Object;

.field public o:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 2

    iput p1, p0, Lcom/google/android/gms/internal/ads/ad;->k:I

    sparse-switch p1, :sswitch_data_0

    .line 80
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 81
    new-instance p1, Lr/e;

    const/4 v0, 0x0

    .line 82
    invoke-direct {p1, v0}, Lr/j;-><init>(I)V

    .line 83
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    .line 84
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    .line 85
    new-instance p1, Lr/h;

    invoke-direct {p1}, Lr/h;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ad;->n:Ljava/lang/Object;

    .line 86
    new-instance p1, Lr/e;

    .line 87
    invoke-direct {p1, v0}, Lr/j;-><init>(I)V

    .line 88
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ad;->o:Ljava/lang/Object;

    return-void

    .line 89
    :sswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ad;->n:Ljava/lang/Object;

    sget-object p1, Lcom/google/android/gms/internal/ads/mw;->u:Lcom/google/android/gms/internal/ads/mw;

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ad;->o:Ljava/lang/Object;

    return-void

    .line 90
    :sswitch_1
    new-instance p1, LL/k;

    const/4 v0, 0x1

    .line 91
    invoke-direct {p1, v0}, LL/k;-><init>(I)V

    .line 92
    invoke-static {p1}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    .line 93
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 94
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    .line 95
    new-instance v0, Ljava/lang/ref/ReferenceQueue;

    invoke-direct {v0}, Ljava/lang/ref/ReferenceQueue;-><init>()V

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/ad;->n:Ljava/lang/Object;

    .line 96
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    .line 97
    new-instance v0, LA3/h;

    const/16 v1, 0x14

    invoke-direct {v0, v1, p0}, LA3/h;-><init>(ILjava/lang/Object;)V

    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void

    .line 98
    :sswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x2 -> :sswitch_2
        0x3 -> :sswitch_1
        0xa -> :sswitch_0
    .end sparse-switch
.end method

.method public constructor <init>(Landroid/content/Context;La2/a;Lcom/google/android/gms/ads/internal/util/H;Lcom/google/android/gms/internal/ads/dd;)V
    .locals 2

    const/4 v0, 0x0

    iput v0, p0, Lcom/google/android/gms/internal/ads/ad;->k:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    invoke-static {p1}, Lcom/google/android/gms/internal/ads/zC;->a(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/zC;

    move-result-object p1

    .line 3
    invoke-static {p3}, Lcom/google/android/gms/internal/ads/zC;->a(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/zC;

    move-result-object p3

    new-instance v0, Lcom/google/android/gms/internal/ads/Wc;

    const/4 v1, 0x0

    invoke-direct {v0, p1, p3, v1}, Lcom/google/android/gms/internal/ads/Wc;-><init>(Ljava/lang/Object;Lcom/google/android/gms/internal/ads/CC;I)V

    invoke-static {v0}, Lcom/google/android/gms/internal/ads/xC;->b(Lcom/google/android/gms/internal/ads/CC;)Lcom/google/android/gms/internal/ads/xC;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    .line 4
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/zC;->a(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/zC;

    move-result-object p2

    .line 5
    invoke-static {p4}, Lcom/google/android/gms/internal/ads/zC;->a(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/zC;

    move-result-object p4

    new-instance v0, Lcom/google/android/gms/internal/ads/Yc;

    invoke-direct {v0, p2, p3, p4, v1}, Lcom/google/android/gms/internal/ads/Yc;-><init>(Lcom/google/android/gms/internal/ads/CC;Lcom/google/android/gms/internal/ads/CC;Lcom/google/android/gms/internal/ads/CC;I)V

    invoke-static {v0}, Lcom/google/android/gms/internal/ads/xC;->b(Lcom/google/android/gms/internal/ads/CC;)Lcom/google/android/gms/internal/ads/xC;

    move-result-object p3

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/ad;->n:Ljava/lang/Object;

    new-instance p4, Lcom/google/android/gms/internal/ads/Zc;

    invoke-direct {p4, p2, p3}, Lcom/google/android/gms/internal/ads/Zc;-><init>(Lcom/google/android/gms/internal/ads/zC;Lcom/google/android/gms/internal/ads/xC;)V

    new-instance p2, Lcom/google/android/gms/internal/ads/Wc;

    const/4 p3, 0x1

    invoke-direct {p2, p1, p4, p3}, Lcom/google/android/gms/internal/ads/Wc;-><init>(Ljava/lang/Object;Lcom/google/android/gms/internal/ads/CC;I)V

    invoke-static {p2}, Lcom/google/android/gms/internal/ads/xC;->b(Lcom/google/android/gms/internal/ads/CC;)Lcom/google/android/gms/internal/ads/xC;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ad;->o:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/google/android/gms/internal/ads/Qe;Lcom/google/android/gms/internal/ads/Qe;)V
    .locals 1

    const/4 v0, 0x5

    iput v0, p0, Lcom/google/android/gms/internal/ads/ad;->k:I

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    :cond_0
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/ad;->n:Ljava/lang/Object;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ad;->o:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 6

    const/4 v0, 0x4

    iput v0, p0, Lcom/google/android/gms/internal/ads/ad;->k:I

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ad;->n:Ljava/lang/Object;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/ad;->o:Ljava/lang/Object;

    sget-object p2, Lcom/google/android/gms/internal/ads/P7;->a:Lcom/google/android/gms/internal/ads/O3;

    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    new-instance p2, Ljava/util/LinkedHashMap;

    .line 11
    invoke-direct {p2}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    const-string v0, "s"

    const-string v1, "gmob_sdk"

    .line 12
    invoke-interface {p2, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "v"

    const-string v1, "3"

    .line 13
    invoke-interface {p2, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "os"

    sget-object v1, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 14
    invoke-interface {p2, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "api_v"

    sget-object v1, Landroid/os/Build$VERSION;->SDK:Ljava/lang/String;

    .line 15
    invoke-interface {p2, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    sget-object v0, LA1/r;->A:LA1/r;

    iget-object v1, v0, LA1/r;->c:Lcom/google/android/gms/ads/internal/util/J;

    .line 17
    const-string v1, "device"

    invoke-static {}, Lcom/google/android/gms/ads/internal/util/J;->G()Ljava/lang/String;

    move-result-object v2

    invoke-interface {p2, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 19
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    .line 21
    :goto_0
    const-string v2, "app"

    .line 22
    invoke-interface {p2, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    invoke-static {p1}, Lcom/google/android/gms/ads/internal/util/J;->d(Landroid/content/Context;)Z

    move-result v1

    const-string v2, "1"

    const-string v3, "0"

    const/4 v4, 0x1

    if-eq v4, v1, :cond_1

    move-object v1, v3

    goto :goto_1

    :cond_1
    move-object v1, v2

    :goto_1
    const-string v5, "is_lite_sdk"

    .line 24
    invoke-interface {p2, v5, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    iget-object v0, v0, LA1/r;->n:Lcom/google/android/gms/internal/ads/lo;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    sget-object v1, Lcom/google/android/gms/internal/ads/Bd;->a:Lcom/google/android/gms/internal/ads/Ad;

    new-instance v5, Lcom/google/android/gms/internal/ads/j5;

    invoke-direct {v5, v0, p1}, Lcom/google/android/gms/internal/ads/j5;-><init>(Lcom/google/android/gms/internal/ads/lo;Landroid/content/Context;)V

    invoke-virtual {v1, v5}, Lcom/google/android/gms/internal/ads/Ad;->c(Ljava/util/concurrent/Callable;)LW2/a;

    move-result-object v0

    .line 27
    :try_start_0
    const-string v1, "network_coarse"

    .line 28
    invoke-interface {v0}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/android/gms/internal/ads/oc;

    iget v5, v5, Lcom/google/android/gms/internal/ads/oc;->j:I

    invoke-static {v5}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v5

    .line 29
    invoke-interface {p2, v1, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "network_fine"

    .line 30
    invoke-interface {v0}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/ads/oc;

    iget v0, v0, Lcom/google/android/gms/internal/ads/oc;->k:I

    invoke-static {v0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v0

    .line 31
    invoke-interface {p2, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p2

    .line 32
    sget-object v0, LA1/r;->A:LA1/r;

    iget-object v0, v0, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 33
    const-string v1, "CsiConfiguration.CsiConfiguration"

    invoke-virtual {v0, v1, p2}, Lcom/google/android/gms/internal/ads/wd;->i(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 34
    :goto_2
    sget-object p2, Lcom/google/android/gms/internal/ads/u7;->ra:Lcom/google/android/gms/internal/ads/r7;

    .line 35
    sget-object v0, LB1/r;->d:LB1/r;

    iget-object v1, v0, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 36
    invoke-virtual {v1, p2}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    move-result-object p2

    .line 37
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_3

    iget-object p2, p0, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    check-cast p2, Ljava/util/LinkedHashMap;

    .line 38
    sget-object v1, LA1/r;->A:LA1/r;

    iget-object v1, v1, LA1/r;->c:Lcom/google/android/gms/ads/internal/util/J;

    .line 39
    invoke-static {p1}, Lcom/google/android/gms/ads/internal/util/J;->b(Landroid/content/Context;)Z

    move-result p1

    if-eq v4, p1, :cond_2

    move-object v2, v3

    :cond_2
    const-string p1, "is_bstar"

    invoke-interface {p2, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    sget-object p1, Lcom/google/android/gms/internal/ads/u7;->y8:Lcom/google/android/gms/internal/ads/r7;

    .line 40
    iget-object p2, v0, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    move-result-object p1

    .line 41
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_4

    sget-object p1, Lcom/google/android/gms/internal/ads/u7;->Z1:Lcom/google/android/gms/internal/ads/r7;

    .line 42
    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    move-result-object p1

    .line 43
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_4

    .line 44
    sget-object p1, LA1/r;->A:LA1/r;

    iget-object p2, p1, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 45
    iget-object p2, p2, Lcom/google/android/gms/internal/ads/wd;->g:Ljava/lang/String;

    .line 46
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/At;->k(Ljava/lang/String;)Z

    move-result p2

    if-nez p2, :cond_4

    .line 47
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    check-cast p2, Ljava/util/LinkedHashMap;

    .line 48
    iget-object p1, p1, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    iget-object p1, p1, Lcom/google/android/gms/internal/ads/wd;->g:Ljava/lang/String;

    .line 49
    const-string v0, "plugin"

    invoke-interface {p2, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/ads/Ei;Landroid/webkit/WebView;)V
    .locals 7

    const/16 v0, 0x9

    iput v0, p0, Lcom/google/android/gms/internal/ads/ad;->k:I

    const/4 v0, 0x0

    .line 50
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Lcom/google/android/gms/internal/ads/ad;->n:Ljava/lang/Object;

    new-instance v1, Lcom/google/android/gms/internal/ads/bs;

    .line 51
    invoke-direct {v1}, Lcom/google/android/gms/internal/ads/bs;-><init>()V

    iput-object v1, p0, Lcom/google/android/gms/internal/ads/ad;->o:Ljava/lang/Object;

    .line 52
    sget-object v1, Lcom/google/android/gms/internal/ads/jb;->O:Lcom/google/android/gms/internal/ads/e0;

    .line 53
    iget-boolean v1, v1, Lcom/google/android/gms/internal/ads/e0;->l:Z

    if-eqz v1, :cond_3

    .line 54
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    const-string p1, "WEB_MESSAGE_LISTENER"

    .line 55
    invoke-static {p1}, Le5/b;->A(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_2

    .line 56
    sget p1, LH0/c;->a:I

    .line 57
    sget-object p1, LI0/m;->c:LI0/b;

    .line 58
    invoke-virtual {p1}, LI0/c;->b()Z

    move-result v1

    const-string v2, "This method is not supported by the current version of the framework and the current WebView APK"

    if-eqz v1, :cond_1

    .line 59
    sget-object v1, LI0/n;->a:LI0/o;

    .line 60
    invoke-interface {v1, p2}, LI0/o;->createWebView(Landroid/webkit/WebView;)Lorg/chromium/support_lib_boundary/WebViewProviderBoundaryInterface;

    move-result-object v3

    .line 61
    const-string v4, "omidJsSessionService"

    invoke-interface {v3, v4}, Lorg/chromium/support_lib_boundary/WebViewProviderBoundaryInterface;->removeWebMessageListener(Ljava/lang/String;)V

    .line 62
    new-instance v3, Lcom/google/android/gms/internal/ads/Cl;

    const/16 v5, 0x10

    invoke-direct {v3, v5, p0}, Lcom/google/android/gms/internal/ads/Cl;-><init>(ILjava/lang/Object;)V

    new-instance v5, Ljava/util/HashSet;

    const-string v6, "*"

    filled-new-array {v6}, [Ljava/lang/String;

    move-result-object v6

    .line 63
    invoke-static {v6}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v6

    invoke-direct {v5, v6}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 64
    invoke-virtual {p1}, LI0/c;->b()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 65
    invoke-interface {v1, p2}, LI0/o;->createWebView(Landroid/webkit/WebView;)Lorg/chromium/support_lib_boundary/WebViewProviderBoundaryInterface;

    move-result-object p1

    .line 66
    new-array p2, v0, [Ljava/lang/String;

    .line 67
    invoke-virtual {v5, p2}, Ljava/util/HashSet;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Ljava/lang/String;

    .line 68
    new-instance v1, LI0/j;

    .line 69
    invoke-direct {v1, v0, v0}, LI0/j;-><init>(IZ)V

    .line 70
    iput-object v3, v1, LI0/j;->l:Ljava/lang/Object;

    .line 71
    new-instance v0, Le5/a;

    invoke-direct {v0, v1}, Le5/a;-><init>(LI0/j;)V

    .line 72
    invoke-interface {p1, v4, p2, v0}, Lorg/chromium/support_lib_boundary/WebViewProviderBoundaryInterface;->addWebMessageListener(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/reflect/InvocationHandler;)V

    return-void

    .line 73
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1, v2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 74
    throw p1

    .line 75
    :cond_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1, v2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 76
    throw p1

    .line 77
    :cond_2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "The JavaScriptSessionService cannot be supported in this WebView version."

    .line 78
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 79
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Method called before OM SDK activation"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/ads/VF;[Z)V
    .locals 1

    const/16 v0, 0xb

    iput v0, p0, Lcom/google/android/gms/internal/ads/ad;->k:I

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    iget p1, p1, Lcom/google/android/gms/internal/ads/VF;->a:I

    new-array p2, p1, [Z

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/ad;->n:Ljava/lang/Object;

    new-array p1, p1, [Z

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ad;->o:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/uf;Lcom/google/android/gms/internal/ads/Bf;Ljava/lang/Long;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x6

    iput v0, p0, Lcom/google/android/gms/internal/ads/ad;->k:I

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ad;->n:Ljava/lang/Object;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/ad;->o:Ljava/lang/Object;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    iput-object p4, p0, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 8
    iput p5, p0, Lcom/google/android/gms/internal/ads/ad;->k:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    iput-object p3, p0, Lcom/google/android/gms/internal/ads/ad;->n:Ljava/lang/Object;

    iput-object p4, p0, Lcom/google/android/gms/internal/ads/ad;->o:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static declared-synchronized f(Landroid/content/Context;)Lcom/google/android/gms/internal/ads/ad;
    .locals 5

    .line 1
    const-class v0, Lcom/google/android/gms/internal/ads/ad;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/google/android/gms/internal/ads/ad;->p:Lcom/google/android/gms/internal/ads/ad;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-object v1

    .line 10
    :cond_0
    :try_start_1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {p0}, Lcom/google/android/gms/internal/ads/u7;->a(Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    sget-object v1, LA1/r;->A:LA1/r;

    .line 18
    .line 19
    iget-object v2, v1, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 20
    .line 21
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/wd;->d()Lcom/google/android/gms/ads/internal/util/H;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v2, p0}, Lcom/google/android/gms/ads/internal/util/H;->F(Landroid/content/Context;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    iget-object v3, v1, LA1/r;->j:La2/a;

    .line 32
    .line 33
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    iget-object v1, v1, LA1/r;->w:Lcom/google/android/gms/internal/ads/dd;

    .line 37
    .line 38
    const-class v4, Lcom/google/android/gms/internal/ads/dd;

    .line 39
    .line 40
    invoke-static {v4, v1}, Lcom/google/android/gms/internal/ads/Ct;->J(Ljava/lang/Class;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    new-instance v4, Lcom/google/android/gms/internal/ads/ad;

    .line 44
    .line 45
    invoke-direct {v4, p0, v3, v2, v1}, Lcom/google/android/gms/internal/ads/ad;-><init>(Landroid/content/Context;La2/a;Lcom/google/android/gms/ads/internal/util/H;Lcom/google/android/gms/internal/ads/dd;)V

    .line 46
    .line 47
    .line 48
    sput-object v4, Lcom/google/android/gms/internal/ads/ad;->p:Lcom/google/android/gms/internal/ads/ad;

    .line 49
    .line 50
    iget-object p0, v4, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p0, Lcom/google/android/gms/internal/ads/xC;

    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/xC;->e()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    check-cast p0, Lcom/google/android/gms/internal/ads/Vc;

    .line 59
    .line 60
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/Vc;->l:Landroid/content/SharedPreferences;

    .line 61
    .line 62
    invoke-interface {v1, p0}, Landroid/content/SharedPreferences;->registerOnSharedPreferenceChangeListener(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    .line 63
    .line 64
    .line 65
    const-string v2, "gad_has_consent_for_cookies"

    .line 66
    .line 67
    invoke-virtual {p0, v1, v2}, Lcom/google/android/gms/internal/ads/Vc;->onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    sget-object v2, Lcom/google/android/gms/internal/ads/u7;->s0:Lcom/google/android/gms/internal/ads/r7;

    .line 71
    .line 72
    sget-object v3, LB1/r;->d:LB1/r;

    .line 73
    .line 74
    iget-object v4, v3, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 75
    .line 76
    invoke-virtual {v4, v2}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    check-cast v2, Ljava/lang/Boolean;

    .line 81
    .line 82
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    if-eqz v2, :cond_1

    .line 87
    .line 88
    const-string v2, "IABTCF_TCString"

    .line 89
    .line 90
    invoke-virtual {p0, v1, v2}, Lcom/google/android/gms/internal/ads/Vc;->onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_1
    const-string v2, "IABTCF_PurposeConsents"

    .line 95
    .line 96
    invoke-virtual {p0, v1, v2}, Lcom/google/android/gms/internal/ads/Vc;->onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    :goto_0
    sget-object p0, Lcom/google/android/gms/internal/ads/ad;->p:Lcom/google/android/gms/internal/ads/ad;

    .line 100
    .line 101
    iget-object p0, p0, Lcom/google/android/gms/internal/ads/ad;->o:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast p0, Lcom/google/android/gms/internal/ads/xC;

    .line 104
    .line 105
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/xC;->e()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    check-cast p0, Lcom/google/android/gms/internal/ads/gd;

    .line 110
    .line 111
    sget-object v1, Lcom/google/android/gms/internal/ads/u7;->l0:Lcom/google/android/gms/internal/ads/r7;

    .line 112
    .line 113
    iget-object v2, v3, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 114
    .line 115
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    check-cast v1, Ljava/lang/Boolean;

    .line 120
    .line 121
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    if-nez v1, :cond_2

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_2
    sget-object v1, Lcom/google/android/gms/internal/ads/u7;->m0:Lcom/google/android/gms/internal/ads/r7;

    .line 129
    .line 130
    iget-object v2, v3, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 131
    .line 132
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    check-cast v1, Ljava/lang/String;

    .line 137
    .line 138
    invoke-static {v1}, Lcom/google/android/gms/ads/internal/util/J;->H(Ljava/lang/String;)Ljava/util/HashMap;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    if-eqz v3, :cond_3

    .line 155
    .line 156
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    check-cast v3, Ljava/lang/String;

    .line 161
    .line 162
    invoke-virtual {p0, v3}, Lcom/google/android/gms/internal/ads/gd;->a(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    goto :goto_1

    .line 166
    :catchall_0
    move-exception p0

    .line 167
    goto :goto_3

    .line 168
    :cond_3
    new-instance v2, Lcom/google/android/gms/internal/ads/ed;

    .line 169
    .line 170
    invoke-direct {v2, p0, v1}, Lcom/google/android/gms/internal/ads/ed;-><init>(Lcom/google/android/gms/internal/ads/gd;Ljava/util/HashMap;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p0, v2}, Lcom/google/android/gms/internal/ads/gd;->b(Lcom/google/android/gms/internal/ads/ed;)V

    .line 174
    .line 175
    .line 176
    :goto_2
    sget-object p0, Lcom/google/android/gms/internal/ads/ad;->p:Lcom/google/android/gms/internal/ads/ad;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 177
    .line 178
    monitor-exit v0

    .line 179
    return-object p0

    .line 180
    :goto_3
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 181
    throw p0
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
.end method

.method public static g(Lcom/google/android/gms/internal/ads/ad;Ljava/lang/String;)V
    .locals 11

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/ads/Pr;

    .line 2
    .line 3
    sget-object v1, Lcom/google/android/gms/internal/ads/Qr;->l:Lcom/google/android/gms/internal/ads/Qr;

    .line 4
    .line 5
    sget-object v2, Lcom/google/android/gms/internal/ads/Sr;->l:Lcom/google/android/gms/internal/ads/Sr;

    .line 6
    .line 7
    sget-object v3, Lcom/google/android/gms/internal/ads/Tr;->m:Lcom/google/android/gms/internal/ads/Tr;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-static {v1, v2, v3, v3, v4}, Lcom/google/android/gms/internal/ads/Ns;->a(Lcom/google/android/gms/internal/ads/Qr;Lcom/google/android/gms/internal/ads/Sr;Lcom/google/android/gms/internal/ads/Tr;Lcom/google/android/gms/internal/ads/Tr;Z)Lcom/google/android/gms/internal/ads/Ns;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    .line 15
    .line 16
    move-object v6, v2

    .line 17
    check-cast v6, Lcom/google/android/gms/internal/ads/Ei;

    .line 18
    .line 19
    new-instance v5, Lcom/google/android/gms/internal/ads/j2;

    .line 20
    .line 21
    sget-object v10, Lcom/google/android/gms/internal/ads/Or;->l:Lcom/google/android/gms/internal/ads/Or;

    .line 22
    .line 23
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    .line 24
    .line 25
    move-object v7, v2

    .line 26
    check-cast v7, Landroid/webkit/WebView;

    .line 27
    .line 28
    const/4 v8, 0x0

    .line 29
    move-object v9, v8

    .line 30
    invoke-direct/range {v5 .. v10}, Lcom/google/android/gms/internal/ads/j2;-><init>(Lcom/google/android/gms/internal/ads/Ei;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/gms/internal/ads/Or;)V

    .line 31
    .line 32
    .line 33
    invoke-direct {v0, v1, v5, p1}, Lcom/google/android/gms/internal/ads/Pr;-><init>(Lcom/google/android/gms/internal/ads/Ns;Lcom/google/android/gms/internal/ads/j2;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/ad;->n:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v1, Ljava/util/HashMap;

    .line 39
    .line 40
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v7}, Lcom/google/android/gms/internal/ads/Pr;->b(Landroid/view/View;)V

    .line 44
    .line 45
    .line 46
    iget-object p0, p0, Lcom/google/android/gms/internal/ads/ad;->o:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p0, Lcom/google/android/gms/internal/ads/bs;

    .line 49
    .line 50
    iget-object p0, p0, Lcom/google/android/gms/internal/ads/bs;->a:Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    :goto_0
    if-ge v4, p1, :cond_1

    .line 57
    .line 58
    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    add-int/lit8 v4, v4, 0x1

    .line 63
    .line 64
    check-cast v1, Lcom/google/android/gms/internal/ads/as;

    .line 65
    .line 66
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/as;->a:Lcom/google/android/gms/internal/ads/qs;

    .line 67
    .line 68
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    check-cast v2, Landroid/view/View;

    .line 73
    .line 74
    iget-boolean v3, v0, Lcom/google/android/gms/internal/ads/Pr;->f:Z

    .line 75
    .line 76
    if-eqz v3, :cond_0

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/Pr;->b:Lcom/google/android/gms/internal/ads/bs;

    .line 80
    .line 81
    iget-object v1, v1, Lcom/google/android/gms/internal/ads/as;->c:Lcom/google/android/gms/internal/ads/Rr;

    .line 82
    .line 83
    invoke-virtual {v3, v2, v1}, Lcom/google/android/gms/internal/ads/bs;->a(Landroid/view/View;Lcom/google/android/gms/internal/ads/Rr;)V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_1
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Pr;->c()V

    .line 88
    .line 89
    .line 90
    return-void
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
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
.end method


# virtual methods
.method public declared-synchronized a(LZ0/r;LZ0/s;)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, LZ0/a;

    .line 3
    .line 4
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/ad;->n:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast v1, Ljava/lang/ref/ReferenceQueue;

    .line 7
    .line 8
    invoke-direct {v0, p1, p2, v1}, LZ0/a;-><init>(LZ0/r;LZ0/s;Ljava/lang/ref/ReferenceQueue;)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p2, Ljava/util/HashMap;

    .line 14
    .line 15
    invoke-virtual {p2, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, LZ0/a;

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    const/4 p2, 0x0

    .line 24
    iput-object p2, p1, LZ0/a;->c:LZ0/z;

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    .line 29
    :cond_0
    monitor-exit p0

    .line 30
    return-void

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    throw p1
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
.end method

.method public b(LZ0/a;)V
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    .line 3
    .line 4
    check-cast v0, Ljava/util/HashMap;

    .line 5
    .line 6
    iget-object v1, p1, LZ0/a;->a:LZ0/r;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    iget-boolean v0, p1, LZ0/a;->b:Z

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v2, p1, LZ0/a;->c:LZ0/z;

    .line 16
    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    new-instance v1, LZ0/s;

    .line 22
    .line 23
    iget-object v5, p1, LZ0/a;->a:LZ0/r;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ad;->o:Ljava/lang/Object;

    .line 26
    .line 27
    move-object v6, v0

    .line 28
    check-cast v6, LZ0/m;

    .line 29
    .line 30
    const/4 v3, 0x1

    .line 31
    const/4 v4, 0x0

    .line 32
    invoke-direct/range {v1 .. v6}, LZ0/s;-><init>(LZ0/z;ZZLZ0/r;LZ0/m;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ad;->o:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v0, LZ0/m;

    .line 38
    .line 39
    iget-object p1, p1, LZ0/a;->a:LZ0/r;

    .line 40
    .line 41
    invoke-virtual {v0, p1, v1}, LZ0/m;->e(LZ0/r;LZ0/s;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :catchall_0
    move-exception v0

    .line 46
    move-object p1, v0

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    :goto_0
    :try_start_1
    monitor-exit p0

    .line 49
    return-void

    .line 50
    :goto_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    throw p1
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
.end method

.method public c()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/ad;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LM/f;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iput-boolean v1, v0, LM/f;->k:Z

    .line 12
    .line 13
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ad;->n:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Lm2/h;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v1, Lm2/a;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Lm2/a;->d(Lm2/h;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ad;->o:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Lm2/o;

    .line 27
    .line 28
    iget-object v0, v0, Lm2/o;->k:Lr2/g;

    .line 29
    .line 30
    iget-object v0, v0, Lr2/g;->a:Lr2/l;

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    invoke-virtual {v0, v1}, Lr2/l;->j(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :pswitch_0
    const/16 v0, 0xc

    .line 38
    .line 39
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    .line 44
    .line 45
    return-void

    .line 46
    nop

    .line 47
    :pswitch_data_0
    .packed-switch 0xa
        :pswitch_0
    .end packed-switch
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

.method public d(I)V
    .locals 3

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    if-eq p1, v0, :cond_1

    .line 4
    .line 5
    const/16 v0, 0x18

    .line 6
    .line 7
    if-eq p1, v0, :cond_1

    .line 8
    .line 9
    const/16 v0, 0x20

    .line 10
    .line 11
    if-ne p1, v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v0, Ljava/security/InvalidAlgorithmParameterException;

    .line 15
    .line 16
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const/4 v1, 0x1

    .line 21
    new-array v1, v1, [Ljava/lang/Object;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    aput-object p1, v1, v2

    .line 25
    .line 26
    const-string p1, "Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported"

    .line 27
    .line 28
    invoke-static {p1, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-direct {v0, p1}, Ljava/security/InvalidAlgorithmParameterException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw v0

    .line 36
    :cond_1
    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    .line 41
    .line 42
    return-void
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
.end method

.method public e()V
    .locals 1

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/ad;->n:Ljava/lang/Object;

    .line 8
    .line 9
    return-void
    .line 10
    .line 11
    .line 12
    .line 13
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
.end method

.method public h()Lcom/google/android/gms/internal/ads/Ow;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/Integer;

    .line 4
    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Integer;

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/ad;->n:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Ljava/lang/Integer;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    new-instance v1, Lcom/google/android/gms/internal/ads/Ow;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v2, Ljava/lang/Integer;

    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/ad;->n:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v2, Ljava/lang/Integer;

    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/ad;->o:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v2, Lcom/google/android/gms/internal/ads/mw;

    .line 42
    .line 43
    invoke-direct {v1, v0, v2}, Lcom/google/android/gms/internal/ads/Ow;-><init>(ILcom/google/android/gms/internal/ads/mw;)V

    .line 44
    .line 45
    .line 46
    return-object v1

    .line 47
    :cond_0
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 48
    .line 49
    const-string v1, "Tag size is not set"

    .line 50
    .line 51
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v0

    .line 55
    :cond_1
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 56
    .line 57
    const-string v1, "IV size is not set"

    .line 58
    .line 59
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw v0

    .line 63
    :cond_2
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 64
    .line 65
    const-string v1, "Key size is not set"

    .line 66
    .line 67
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw v0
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

.method public k(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p1, Lcom/google/android/gms/internal/ads/An;

    .line 6
    .line 7
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/An;->c:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p1, Lcom/google/android/gms/internal/ads/kn;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/ad;->n:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lcom/google/android/gms/internal/ads/zq;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/ad;->o:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v1, Lcom/google/android/gms/internal/ads/hn;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v2, Lcom/google/android/gms/internal/ads/Eq;

    .line 22
    .line 23
    invoke-interface {p1, v2, v0, v1}, Lcom/google/android/gms/internal/ads/kn;->a(Lcom/google/android/gms/internal/ads/Eq;Lcom/google/android/gms/internal/ads/zq;Lcom/google/android/gms/internal/ads/hn;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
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
