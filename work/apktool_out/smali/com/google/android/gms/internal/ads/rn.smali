.class public final synthetic Lcom/google/android/gms/internal/ads/rn;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/ij;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/google/android/gms/internal/ads/hn;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/hn;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/google/android/gms/internal/ads/rn;->k:I

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/rn;->l:Lcom/google/android/gms/internal/ads/hn;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(ZLandroid/content/Context;Lcom/google/android/gms/internal/ads/Lh;)V
    .locals 1

    .line 1
    iget p3, p0, Lcom/google/android/gms/internal/ads/rn;->k:I

    .line 2
    .line 3
    packed-switch p3, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/rn;->l:Lcom/google/android/gms/internal/ads/hn;

    .line 7
    .line 8
    iget-object p2, p2, Lcom/google/android/gms/internal/ads/hn;->b:Ljava/lang/Object;

    .line 9
    .line 10
    :try_start_0
    move-object p3, p2

    .line 11
    check-cast p3, Lcom/google/android/gms/internal/ads/Rq;

    .line 12
    .line 13
    invoke-virtual {p3, p1}, Lcom/google/android/gms/internal/ads/Rq;->b(Z)V

    .line 14
    .line 15
    .line 16
    check-cast p2, Lcom/google/android/gms/internal/ads/Rq;
    :try_end_0
    .catch Lcom/google/android/gms/internal/ads/Kq; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    :try_start_1
    iget-object p1, p2, Lcom/google/android/gms/internal/ads/Rq;->a:Lcom/google/android/gms/internal/ads/Ca;

    .line 19
    .line 20
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/Ca;->Z()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    :try_start_2
    new-instance p2, Lcom/google/android/gms/internal/ads/Kq;

    .line 26
    .line 27
    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    throw p2
    :try_end_2
    .catch Lcom/google/android/gms/internal/ads/Kq; {:try_start_2 .. :try_end_2} :catch_0

    .line 31
    :catch_0
    move-exception p1

    .line 32
    const/4 p2, 0x5

    .line 33
    invoke-static {p2}, LE1/k;->j(I)Z

    .line 34
    .line 35
    .line 36
    new-instance p2, Lcom/google/android/gms/internal/ads/hj;

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    throw p2

    .line 46
    :pswitch_0
    iget-object p3, p0, Lcom/google/android/gms/internal/ads/rn;->l:Lcom/google/android/gms/internal/ads/hn;

    .line 47
    .line 48
    iget-object p3, p3, Lcom/google/android/gms/internal/ads/hn;->b:Ljava/lang/Object;

    .line 49
    .line 50
    :try_start_3
    move-object v0, p3

    .line 51
    check-cast v0, Lcom/google/android/gms/internal/ads/Rq;

    .line 52
    .line 53
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/ads/Rq;->b(Z)V

    .line 54
    .line 55
    .line 56
    check-cast p3, Lcom/google/android/gms/internal/ads/Rq;
    :try_end_3
    .catch Lcom/google/android/gms/internal/ads/Kq; {:try_start_3 .. :try_end_3} :catch_1

    .line 57
    .line 58
    :try_start_4
    iget-object p1, p3, Lcom/google/android/gms/internal/ads/Rq;->a:Lcom/google/android/gms/internal/ads/Ca;

    .line 59
    .line 60
    new-instance p3, Ld2/b;

    .line 61
    .line 62
    invoke-direct {p3, p2}, Ld2/b;-><init>(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {p1, p3}, Lcom/google/android/gms/internal/ads/Ca;->e1(Ld2/a;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :catchall_1
    move-exception p1

    .line 70
    :try_start_5
    new-instance p2, Lcom/google/android/gms/internal/ads/Kq;

    .line 71
    .line 72
    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 73
    .line 74
    .line 75
    throw p2
    :try_end_5
    .catch Lcom/google/android/gms/internal/ads/Kq; {:try_start_5 .. :try_end_5} :catch_1

    .line 76
    :catch_1
    move-exception p1

    .line 77
    new-instance p2, Lcom/google/android/gms/internal/ads/hj;

    .line 78
    .line 79
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 84
    .line 85
    .line 86
    throw p2

    .line 87
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
