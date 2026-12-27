.class public final Lcom/google/android/gms/ads/internal/util/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Z

.field public final synthetic m:Z

.field public final synthetic n:Ljava/lang/Object;

.field public final synthetic o:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;ZZ)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lcom/google/android/gms/ads/internal/util/k;->k:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/ads/internal/util/k;->n:Ljava/lang/Object;

    iput-object p2, p0, Lcom/google/android/gms/ads/internal/util/k;->o:Ljava/lang/Object;

    iput-boolean p3, p0, Lcom/google/android/gms/ads/internal/util/k;->l:Z

    iput-boolean p4, p0, Lcom/google/android/gms/ads/internal/util/k;->m:Z

    return-void
.end method

.method public constructor <init>(Lcom/anagh/openliquid/internal/Workspace;ZLjava/lang/Runnable;Z)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lcom/google/android/gms/ads/internal/util/k;->k:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/ads/internal/util/k;->o:Ljava/lang/Object;

    iput-boolean p2, p0, Lcom/google/android/gms/ads/internal/util/k;->l:Z

    iput-object p3, p0, Lcom/google/android/gms/ads/internal/util/k;->n:Ljava/lang/Object;

    iput-boolean p4, p0, Lcom/google/android/gms/ads/internal/util/k;->m:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/google/android/gms/ads/internal/util/k;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/google/android/gms/ads/internal/util/k;->l:Z

    .line 7
    .line 8
    iget-object v1, p0, Lcom/google/android/gms/ads/internal/util/k;->n:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Ljava/lang/Runnable;

    .line 11
    .line 12
    iget-object v2, p0, Lcom/google/android/gms/ads/internal/util/k;->o:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Lcom/anagh/openliquid/internal/Workspace;

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    iget-boolean v4, p0, Lcom/google/android/gms/ads/internal/util/k;->m:Z

    .line 18
    .line 19
    invoke-virtual {v2, v0, v1, v3, v4}, Lcom/anagh/openliquid/internal/Workspace;->o1(ZLjava/lang/Runnable;IZ)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_0
    sget-object v0, LA1/r;->A:LA1/r;

    .line 24
    .line 25
    iget-object v0, v0, LA1/r;->c:Lcom/google/android/gms/ads/internal/util/J;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/google/android/gms/ads/internal/util/k;->n:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Landroid/content/Context;

    .line 30
    .line 31
    invoke-static {v0}, Lcom/google/android/gms/ads/internal/util/J;->i(Landroid/content/Context;)Landroid/app/AlertDialog$Builder;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget-object v1, p0, Lcom/google/android/gms/ads/internal/util/k;->o:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v1, Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 40
    .line 41
    .line 42
    iget-boolean v1, p0, Lcom/google/android/gms/ads/internal/util/k;->l:Z

    .line 43
    .line 44
    if-eqz v1, :cond_0

    .line 45
    .line 46
    const-string v1, "Error"

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const-string v1, "Info"

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 55
    .line 56
    .line 57
    :goto_0
    iget-boolean v1, p0, Lcom/google/android/gms/ads/internal/util/k;->m:Z

    .line 58
    .line 59
    const/4 v2, 0x0

    .line 60
    const-string v3, "Dismiss"

    .line 61
    .line 62
    if-eqz v1, :cond_1

    .line 63
    .line 64
    invoke-virtual {v0, v3, v2}, Landroid/app/AlertDialog$Builder;->setNeutralButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    new-instance v1, Lcom/google/android/gms/ads/internal/util/g;

    .line 69
    .line 70
    const/4 v4, 0x2

    .line 71
    invoke-direct {v1, v4, p0}, Lcom/google/android/gms/ads/internal/util/g;-><init>(ILjava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    const-string v4, "Learn More"

    .line 75
    .line 76
    invoke-virtual {v0, v4, v1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, v3, v2}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 80
    .line 81
    .line 82
    :goto_1
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 87
    .line 88
    .line 89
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
