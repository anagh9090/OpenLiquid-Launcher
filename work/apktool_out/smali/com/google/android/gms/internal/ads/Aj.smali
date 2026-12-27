.class public final synthetic Lcom/google/android/gms/internal/ads/Aj;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Lcom/google/android/gms/internal/ads/Cj;

.field public final synthetic l:Landroid/view/View;

.field public final synthetic m:Z

.field public final synthetic n:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/Cj;Landroid/view/View;ZI)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Aj;->k:Lcom/google/android/gms/internal/ads/Cj;

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/Aj;->l:Landroid/view/View;

    iput-boolean p3, p0, Lcom/google/android/gms/internal/ads/Aj;->m:Z

    iput p4, p0, Lcom/google/android/gms/internal/ads/Aj;->n:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Aj;->k:Lcom/google/android/gms/internal/ads/Cj;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/Cj;->u:Lcom/google/android/gms/internal/ads/x5;

    .line 4
    .line 5
    invoke-interface {v1}, Lcom/google/android/gms/internal/ads/Yj;->c()Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v4

    .line 9
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/Cj;->u:Lcom/google/android/gms/internal/ads/x5;

    .line 10
    .line 11
    invoke-interface {v1}, Lcom/google/android/gms/internal/ads/Yj;->l()Ljava/util/Map;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/Cj;->u:Lcom/google/android/gms/internal/ads/x5;

    .line 16
    .line 17
    invoke-interface {v1}, Lcom/google/android/gms/internal/ads/Yj;->o()Ljava/util/Map;

    .line 18
    .line 19
    .line 20
    move-result-object v6

    .line 21
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Cj;->p()Landroid/widget/ImageView$ScaleType;

    .line 22
    .line 23
    .line 24
    move-result-object v8

    .line 25
    iget-boolean v7, p0, Lcom/google/android/gms/internal/ads/Aj;->m:Z

    .line 26
    .line 27
    iget v9, p0, Lcom/google/android/gms/internal/ads/Aj;->n:I

    .line 28
    .line 29
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/Cj;->l:Lcom/google/android/gms/internal/ads/Jj;

    .line 30
    .line 31
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/Aj;->l:Landroid/view/View;

    .line 32
    .line 33
    invoke-interface/range {v2 .. v9}, Lcom/google/android/gms/internal/ads/Jj;->f(Landroid/view/View;Landroid/view/View;Ljava/util/Map;Ljava/util/Map;ZLandroid/widget/ImageView$ScaleType;I)V

    .line 34
    .line 35
    .line 36
    return-void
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
.end method
