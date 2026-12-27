.class public final synthetic Lcom/google/android/gms/internal/ads/sm;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/zt;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/google/android/gms/internal/ads/lc;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/lc;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/google/android/gms/internal/ads/sm;->a:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/sm;->b:Lcom/google/android/gms/internal/ads/lc;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/sm;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lorg/json/JSONObject;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/sm;->b:Lcom/google/android/gms/internal/ads/lc;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/lc;->k:Landroid/os/Bundle;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    :try_start_0
    sget-object v1, LB1/p;->f:LB1/p;

    .line 15
    .line 16
    iget-object v2, v1, LB1/p;->a:LE1/f;

    .line 17
    .line 18
    invoke-virtual {v2, v0}, LE1/f;->g(Landroid/os/Bundle;)Lorg/json/JSONObject;

    .line 19
    .line 20
    .line 21
    move-result-object v0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_1

    .line 22
    :try_start_1
    iget-object v1, v1, LB1/p;->a:LE1/f;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    invoke-static {p1, v0}, LE1/f;->i(Lorg/json/JSONObject;Lorg/json/JSONObject;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catch_0
    move-object p1, v0

    .line 32
    :catch_1
    :cond_0
    :goto_0
    return-object p1

    .line 33
    :pswitch_0
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/sm;->b:Lcom/google/android/gms/internal/ads/lc;

    .line 34
    .line 35
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/lc;->k:Landroid/os/Bundle;

    .line 36
    .line 37
    new-instance v1, Lcom/google/android/gms/internal/ads/Xb;

    .line 38
    .line 39
    const-string v2, "ms"

    .line 40
    .line 41
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    if-nez v0, :cond_1

    .line 46
    .line 47
    const-string v0, ""

    .line 48
    .line 49
    :cond_1
    move-object v5, v0

    .line 50
    iget-object v7, p1, Lcom/google/android/gms/internal/ads/lc;->r:Ljava/lang/String;

    .line 51
    .line 52
    iget-object v8, p1, Lcom/google/android/gms/internal/ads/lc;->o:Ljava/util/ArrayList;

    .line 53
    .line 54
    iget-object v2, p1, Lcom/google/android/gms/internal/ads/lc;->m:Landroid/content/pm/ApplicationInfo;

    .line 55
    .line 56
    iget-object v3, p1, Lcom/google/android/gms/internal/ads/lc;->n:Ljava/lang/String;

    .line 57
    .line 58
    iget-object v4, p1, Lcom/google/android/gms/internal/ads/lc;->p:Landroid/content/pm/PackageInfo;

    .line 59
    .line 60
    const/4 v6, -0x1

    .line 61
    iget-boolean v9, p1, Lcom/google/android/gms/internal/ads/lc;->u:Z

    .line 62
    .line 63
    iget-boolean v10, p1, Lcom/google/android/gms/internal/ads/lc;->v:Z

    .line 64
    .line 65
    invoke-direct/range {v1 .. v10}, Lcom/google/android/gms/internal/ads/Xb;-><init>(Landroid/content/pm/ApplicationInfo;Ljava/lang/String;Landroid/content/pm/PackageInfo;Ljava/lang/String;ILjava/lang/String;Ljava/util/ArrayList;ZZ)V

    .line 66
    .line 67
    .line 68
    return-object v1

    .line 69
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
