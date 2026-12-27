.class public final Lcom/google/android/gms/ads/internal/util/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;


# instance fields
.field public final k:Ljava/lang/String;

.field public final synthetic l:Lcom/google/android/gms/ads/internal/util/A;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/ads/internal/util/A;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/ads/internal/util/z;->l:Lcom/google/android/gms/ads/internal/util/A;

    iput-object p2, p0, Lcom/google/android/gms/ads/internal/util/z;->k:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V
    .locals 7

    .line 1
    iget-object p1, p0, Lcom/google/android/gms/ads/internal/util/z;->l:Lcom/google/android/gms/ads/internal/util/A;

    .line 2
    .line 3
    monitor-enter p1

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/ads/internal/util/z;->l:Lcom/google/android/gms/ads/internal/util/A;

    .line 5
    .line 6
    iget-object v0, v0, Lcom/google/android/gms/ads/internal/util/A;->b:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    :cond_0
    :goto_0
    if-ge v3, v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    add-int/lit8 v3, v3, 0x1

    .line 21
    .line 22
    check-cast v4, Lcom/google/android/gms/ads/internal/util/y;

    .line 23
    .line 24
    iget-object v5, p0, Lcom/google/android/gms/ads/internal/util/z;->k:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v4, v4, Lcom/google/android/gms/ads/internal/util/y;->a:Ljava/util/HashMap;

    .line 27
    .line 28
    invoke-virtual {v4, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    if-eqz v6, :cond_0

    .line 33
    .line 34
    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    check-cast v4, Ljava/util/Set;

    .line 39
    .line 40
    invoke-interface {v4, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-eqz v4, :cond_0

    .line 45
    .line 46
    sget-object v4, LA1/r;->A:LA1/r;

    .line 47
    .line 48
    iget-object v4, v4, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 49
    .line 50
    invoke-virtual {v4}, Lcom/google/android/gms/internal/ads/wd;->d()Lcom/google/android/gms/ads/internal/util/H;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    invoke-virtual {v4, v2}, Lcom/google/android/gms/ads/internal/util/H;->i(Z)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :catchall_0
    move-exception p2

    .line 59
    goto :goto_1

    .line 60
    :cond_1
    monitor-exit p1

    .line 61
    return-void

    .line 62
    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    throw p2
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
