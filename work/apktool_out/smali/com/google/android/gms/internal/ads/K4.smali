.class public final Lcom/google/android/gms/internal/ads/K4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/J4;


# static fields
.field public static volatile I:Lcom/google/android/gms/internal/ads/X4; = null

.field public static final J:Ljava/lang/Object;

.field public static K:Z = false

.field public static L:J

.field public static M:Lcom/google/android/gms/internal/ads/O4;

.field public static N:Lcom/google/android/gms/internal/ads/d5;

.field public static O:Lcom/google/android/gms/internal/ads/w;


# instance fields
.field public A:Z

.field public B:Z

.field public final C:Landroid/util/DisplayMetrics;

.field public final D:Lcom/google/android/gms/internal/ads/lo;

.field public final E:Z

.field public final F:Ljava/lang/String;

.field public G:Lcom/google/android/gms/internal/ads/b5;

.field public final H:Ljava/util/HashMap;

.field public k:Landroid/view/MotionEvent;

.field public final l:Ljava/util/LinkedList;

.field public m:J

.field public n:J

.field public o:J

.field public p:J

.field public q:J

.field public r:J

.field public s:J

.field public t:D

.field public u:D

.field public v:D

.field public w:F

.field public x:F

.field public y:F

.field public z:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/gms/internal/ads/K4;->J:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
    .line 9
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

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Z)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/LinkedList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/K4;->l:Ljava/util/LinkedList;

    .line 10
    .line 11
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->m:J

    .line 14
    .line 15
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->n:J

    .line 16
    .line 17
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->o:J

    .line 18
    .line 19
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->p:J

    .line 20
    .line 21
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->q:J

    .line 22
    .line 23
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->r:J

    .line 24
    .line 25
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->s:J

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iput-boolean v0, p0, Lcom/google/android/gms/internal/ads/K4;->A:Z

    .line 29
    .line 30
    iput-boolean v0, p0, Lcom/google/android/gms/internal/ads/K4;->B:Z

    .line 31
    .line 32
    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/ads/B4;->b()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/K4;->C:Landroid/util/DisplayMetrics;

    .line 44
    .line 45
    sget-object p1, Lcom/google/android/gms/internal/ads/u7;->t2:Lcom/google/android/gms/internal/ads/r7;

    .line 46
    .line 47
    sget-object v0, LB1/r;->d:LB1/r;

    .line 48
    .line 49
    iget-object v0, v0, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 50
    .line 51
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Ljava/lang/Boolean;

    .line 56
    .line 57
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_0

    .line 62
    .line 63
    new-instance p1, Lcom/google/android/gms/internal/ads/lo;

    .line 64
    .line 65
    const/4 v0, 0x6

    .line 66
    invoke-direct {p1, v0}, Lcom/google/android/gms/internal/ads/lo;-><init>(I)V

    .line 67
    .line 68
    .line 69
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/K4;->D:Lcom/google/android/gms/internal/ads/lo;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    :catchall_0
    :cond_0
    const/4 p1, 0x0

    .line 72
    iput-boolean p1, p0, Lcom/google/android/gms/internal/ads/K4;->E:Z

    .line 73
    .line 74
    new-instance p1, Ljava/util/HashMap;

    .line 75
    .line 76
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 77
    .line 78
    .line 79
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/K4;->H:Ljava/util/HashMap;

    .line 80
    .line 81
    iput-object p2, p0, Lcom/google/android/gms/internal/ads/K4;->F:Ljava/lang/String;

    .line 82
    .line 83
    iput-boolean p3, p0, Lcom/google/android/gms/internal/ads/K4;->E:Z

    .line 84
    .line 85
    return-void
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

.method public static n(Landroid/content/Context;Z)Lcom/google/android/gms/internal/ads/X4;
    .locals 10

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x3

    .line 3
    const/4 v2, 0x2

    .line 4
    const/4 v3, 0x1

    .line 5
    const/4 v4, 0x0

    .line 6
    sget-object v5, Lcom/google/android/gms/internal/ads/K4;->I:Lcom/google/android/gms/internal/ads/X4;

    .line 7
    .line 8
    if-nez v5, :cond_7

    .line 9
    .line 10
    sget-object v5, Lcom/google/android/gms/internal/ads/K4;->J:Ljava/lang/Object;

    .line 11
    .line 12
    monitor-enter v5

    .line 13
    :try_start_0
    sget-object v6, Lcom/google/android/gms/internal/ads/K4;->I:Lcom/google/android/gms/internal/ads/X4;

    .line 14
    .line 15
    if-nez v6, :cond_6

    .line 16
    .line 17
    invoke-static {p0, p1}, Lcom/google/android/gms/internal/ads/X4;->b(Landroid/content/Context;Z)Lcom/google/android/gms/internal/ads/X4;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    iget-boolean p1, p0, Lcom/google/android/gms/internal/ads/X4;->p:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    if-eqz p1, :cond_5

    .line 24
    .line 25
    :try_start_1
    sget-object p1, Lcom/google/android/gms/internal/ads/u7;->U2:Lcom/google/android/gms/internal/ads/r7;

    .line 26
    .line 27
    sget-object v6, LB1/r;->d:LB1/r;

    .line 28
    .line 29
    iget-object v6, v6, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 30
    .line 31
    invoke-virtual {v6, p1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Ljava/lang/Boolean;

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 38
    .line 39
    .line 40
    move-result p1
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    if-eqz p1, :cond_0

    .line 42
    .line 43
    :try_start_2
    const-string p1, "8E4cUkgIY9w8/0qt+Oeyh9wfu9tQKpeKsR+Ou+hsYewuB4uFdKW1FI4W+bAZwe0B"

    .line 44
    .line 45
    const-string v6, "JAIugkcNQRXP51pRzjbhWzeihtmzLSCJCmT0+GTbkts="

    .line 46
    .line 47
    new-array v7, v4, [Ljava/lang/Class;

    .line 48
    .line 49
    invoke-virtual {p0, p1, v6, v7}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catchall_0
    move-exception p0

    .line 54
    goto/16 :goto_2

    .line 55
    .line 56
    :catch_0
    :cond_0
    :goto_0
    const-string p1, "FLgp79R6LGLnWDio6G1XBjsjORgKSjLkdakyn5bigQludVyQtVZMhDAlppvakfKf"

    .line 57
    .line 58
    const-string v6, "oPDFFWKd1EuWWR8iem/Fb2LK/5grpy+LhaDBlMcgIHs="

    .line 59
    .line 60
    new-array v7, v3, [Ljava/lang/Class;

    .line 61
    .line 62
    const-class v8, Landroid/content/Context;

    .line 63
    .line 64
    aput-object v8, v7, v4

    .line 65
    .line 66
    invoke-virtual {p0, p1, v6, v7}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 67
    .line 68
    .line 69
    const-string p1, "LYoHKR17UvbUNibqKPKJklawQJNaw1zk7CnhZAC68YBTzC7x4MYQVXp9Sihs98Ok"

    .line 70
    .line 71
    const-string v6, "ngqbGKXcQCvq0ft27xRzOzNoEVN+ei+Vq2+CNx9QQMc="

    .line 72
    .line 73
    new-array v7, v3, [Ljava/lang/Class;

    .line 74
    .line 75
    const-class v8, Landroid/content/Context;

    .line 76
    .line 77
    aput-object v8, v7, v4

    .line 78
    .line 79
    invoke-virtual {p0, p1, v6, v7}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 80
    .line 81
    .line 82
    const-string p1, "/W2ZEuHT/JiI5/Zhh6jV6ATrrvF8IBtmITl+4IJczntAr46Ow/LitCqqOR0RyWN9"

    .line 83
    .line 84
    const-string v6, "0yxvRSsGg+/BBPRqwe1F54W0T+vv1NRnE+jebtT36Vo="

    .line 85
    .line 86
    new-array v7, v3, [Ljava/lang/Class;

    .line 87
    .line 88
    const-class v8, Landroid/content/Context;

    .line 89
    .line 90
    aput-object v8, v7, v4

    .line 91
    .line 92
    invoke-virtual {p0, p1, v6, v7}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 93
    .line 94
    .line 95
    const-string p1, "2/TrxXzdli4Us4FPDPyGZmc5MrxtH8QgmFF/OAjS44SLVVLbzYRftaNDX3sVzVmu"

    .line 96
    .line 97
    const-string v6, "9ObkV+9nuY0gPBNLH25GoxM7YATuF1pi7IORvVFb3+Q="

    .line 98
    .line 99
    new-array v7, v3, [Ljava/lang/Class;

    .line 100
    .line 101
    const-class v8, Landroid/content/Context;

    .line 102
    .line 103
    aput-object v8, v7, v4

    .line 104
    .line 105
    invoke-virtual {p0, p1, v6, v7}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 106
    .line 107
    .line 108
    const-string p1, "I0TLK4/NNf4PWI9wQGA/sSwUTUIPgbxkHrNqtFLC41yDeZSimeJq/+llE4fAA31b"

    .line 109
    .line 110
    const-string v6, "eUrWQVF8FAlcOLX3Auj55rxdEWjF+0P5JAPLCHVKKQw="

    .line 111
    .line 112
    new-array v7, v3, [Ljava/lang/Class;

    .line 113
    .line 114
    const-class v8, Landroid/content/Context;

    .line 115
    .line 116
    aput-object v8, v7, v4

    .line 117
    .line 118
    invoke-virtual {p0, p1, v6, v7}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 119
    .line 120
    .line 121
    const-string p1, "WfvM4SeNDVyFarUKUVpVTE2MRQkjnaN4GpgwC5lMrmyQkCennlTSSkgCAZvzOVXK"

    .line 122
    .line 123
    const-string v6, "Kq6mcF8LH4HqXGyg5/DR3VvLtDExNTPXoCRIPhkdOGM="

    .line 124
    .line 125
    sget-object v7, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 126
    .line 127
    new-array v8, v2, [Ljava/lang/Class;

    .line 128
    .line 129
    const-class v9, Landroid/content/Context;

    .line 130
    .line 131
    aput-object v9, v8, v4

    .line 132
    .line 133
    aput-object v7, v8, v3

    .line 134
    .line 135
    invoke-virtual {p0, p1, v6, v8}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 136
    .line 137
    .line 138
    const-string p1, "5HcA415u1KU8m2yVlDZBhQQK+0IFNRmmWPxuAq0DnfPzSdJ/uWlnYMD1kKfkH6cZ"

    .line 139
    .line 140
    const-string v6, "u7Ufq5yuXkEXg69T8jpWuOOX55Q9g2DSVI1gtbNUvY8="

    .line 141
    .line 142
    new-array v8, v3, [Ljava/lang/Class;

    .line 143
    .line 144
    const-class v9, Landroid/content/Context;

    .line 145
    .line 146
    aput-object v9, v8, v4

    .line 147
    .line 148
    invoke-virtual {p0, p1, v6, v8}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 149
    .line 150
    .line 151
    const-string p1, "d7YRusR2mxxBt1bBYjK2gXVvJl/MfqFw2IiZZVeFOFqksQBErGXLOKgf56kYtWpK"

    .line 152
    .line 153
    const-string v6, "q4VBjxb/Ij/RcUKEcmQK+TpC64QFNLpq6sfIawaWN1g="

    .line 154
    .line 155
    new-array v8, v3, [Ljava/lang/Class;

    .line 156
    .line 157
    const-class v9, Landroid/content/Context;

    .line 158
    .line 159
    aput-object v9, v8, v4

    .line 160
    .line 161
    invoke-virtual {p0, p1, v6, v8}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 162
    .line 163
    .line 164
    const-string p1, "16uR6W3k1bZ4BnJYWpDTlOvAXuv/RI3aMtmw+ik1GAP8KUG8+/FyCO/dw3r9C2K9"

    .line 165
    .line 166
    const-string v6, "t+CAjrsoEFEWDgC/oCfdqxFl31lIReQPqb6CaFb+1Y0="

    .line 167
    .line 168
    new-array v8, v2, [Ljava/lang/Class;

    .line 169
    .line 170
    const-class v9, Landroid/view/MotionEvent;

    .line 171
    .line 172
    aput-object v9, v8, v4

    .line 173
    .line 174
    const-class v9, Landroid/util/DisplayMetrics;

    .line 175
    .line 176
    aput-object v9, v8, v3

    .line 177
    .line 178
    invoke-virtual {p0, p1, v6, v8}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 179
    .line 180
    .line 181
    const-string p1, "gYgEHbtWs2qrOou4Pi9x8/evNQKl7xufkAwk8FBwpKpll2nmAbj5wvKo77J2SETY"

    .line 182
    .line 183
    const-string v6, "/hRWEzoUI9HOo/QM2sB1bqBByMO5aBMH0t/CqMPWarY="

    .line 184
    .line 185
    new-array v8, v2, [Ljava/lang/Class;

    .line 186
    .line 187
    const-class v9, Landroid/view/MotionEvent;

    .line 188
    .line 189
    aput-object v9, v8, v4

    .line 190
    .line 191
    const-class v9, Landroid/util/DisplayMetrics;

    .line 192
    .line 193
    aput-object v9, v8, v3

    .line 194
    .line 195
    invoke-virtual {p0, p1, v6, v8}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 196
    .line 197
    .line 198
    const-string p1, "Rx5KxmHu63h8QT7T4cYR2mu7F4LQnYkocG/Azb9HP8ZHyjUHnRxxCuB99BIp3kbl"

    .line 199
    .line 200
    const-string v6, "3fysZeGzwX+hqd2f4+qtlSho+oF+DeFl9kzKrTFOSWo="

    .line 201
    .line 202
    new-array v8, v4, [Ljava/lang/Class;

    .line 203
    .line 204
    invoke-virtual {p0, p1, v6, v8}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 205
    .line 206
    .line 207
    const-string p1, "5kY1EQ+6snGNdZX1BEywItRy0EAwZ4DbRiPucqHAgfZR8kr75HzXIMEIf0cE9z11"

    .line 208
    .line 209
    const-string v6, "NtWyZSC7qBNyKPaXbOjRpNaZGUUAwpDpvYkB4v1ZH9M="

    .line 210
    .line 211
    new-array v8, v4, [Ljava/lang/Class;

    .line 212
    .line 213
    invoke-virtual {p0, p1, v6, v8}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 214
    .line 215
    .line 216
    const-string p1, "+pOuZc4XP/KXmz3ZcR0Th/zrptiqFMKeADXdr6ffDtBODTAlpCvFIUU/DK0sXoAh"

    .line 217
    .line 218
    const-string v6, "l4qa5EABhdRHJHltXD4U8dy0wNZl4oyoZ9TbFONnMI4="

    .line 219
    .line 220
    new-array v8, v4, [Ljava/lang/Class;

    .line 221
    .line 222
    invoke-virtual {p0, p1, v6, v8}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 223
    .line 224
    .line 225
    const-string p1, "KvkOAolI09ZSAixqGUOtipMDBdKXVlslzVnQOpfDZOEJW+xbFKrK173Gu3h1RVkI"

    .line 226
    .line 227
    const-string v6, "SkMlFTLt8H3eQLYvgf87g2pXBfp4xPpxL3RMs974XSU="

    .line 228
    .line 229
    new-array v8, v4, [Ljava/lang/Class;

    .line 230
    .line 231
    invoke-virtual {p0, p1, v6, v8}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 232
    .line 233
    .line 234
    const-string p1, "tnRfJM39LV6MDlXml8e8fAfi5JhKcsRyFSmagsP97rbE/0XgA5fRVLlLbAYUcu57"

    .line 235
    .line 236
    const-string v6, "TvLSh+Eka5RyCXMK4IvAvP4vfksx/KqJwxjzSKu7qQs="

    .line 237
    .line 238
    new-array v8, v4, [Ljava/lang/Class;

    .line 239
    .line 240
    invoke-virtual {p0, p1, v6, v8}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 241
    .line 242
    .line 243
    const-string p1, "6JHAw9/xzu8LcH4q9f7Udi9sTntehS9dfukXhX8DEHhp54WYBhd6ZhWkqnOAMGmY"

    .line 244
    .line 245
    const-string v6, "bFK3lRg0oaTUwYDrSsMiLa/j4LG9nRlI5KKEyt63x08="

    .line 246
    .line 247
    new-array v8, v4, [Ljava/lang/Class;

    .line 248
    .line 249
    invoke-virtual {p0, p1, v6, v8}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 250
    .line 251
    .line 252
    const-string p1, "iz9pI8M74OdFMOjBXhk6CVKK/c29GtinDT3TfbuphLdYOSnoV+Rg8WuW9whaa7rD"

    .line 253
    .line 254
    const-string v6, "AMztxBQmasdCMrU1nlH2RhtlfSPsjcYFxTHFmKvCDYM="

    .line 255
    .line 256
    new-array v8, v1, [Ljava/lang/Class;

    .line 257
    .line 258
    const-class v9, Landroid/content/Context;

    .line 259
    .line 260
    aput-object v9, v8, v4

    .line 261
    .line 262
    aput-object v7, v8, v3

    .line 263
    .line 264
    const-class v9, Ljava/lang/String;

    .line 265
    .line 266
    aput-object v9, v8, v2

    .line 267
    .line 268
    invoke-virtual {p0, p1, v6, v8}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 269
    .line 270
    .line 271
    const-string p1, "9douHjmTTjq3N4YYUdzzHaKyxIqsB5K92p8t26vKQB1HahpVak+32YHan4LmgLPE"

    .line 272
    .line 273
    const-string v6, "q6oLc2ULDKRAR1VDdX5lO9/kb0NHjx7PMACMr/7cZL8="

    .line 274
    .line 275
    new-array v8, v3, [Ljava/lang/Class;

    .line 276
    .line 277
    const-class v9, [Ljava/lang/StackTraceElement;

    .line 278
    .line 279
    aput-object v9, v8, v4

    .line 280
    .line 281
    invoke-virtual {p0, p1, v6, v8}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 282
    .line 283
    .line 284
    const-string p1, "fHaUCxrr3fcbpdQPVJw6OSoHeHoizr6wmxmAsnLvDUhuNG2u8ebKX4VPxAoXSx4W"

    .line 285
    .line 286
    const-string v6, "K/sgHSTVeE1LLZ4HP+m5KF6ND+k7W4ID3M3VTul8bAI="

    .line 287
    .line 288
    new-array v8, v0, [Ljava/lang/Class;

    .line 289
    .line 290
    const-class v9, Landroid/view/View;

    .line 291
    .line 292
    aput-object v9, v8, v4

    .line 293
    .line 294
    const-class v9, Landroid/util/DisplayMetrics;

    .line 295
    .line 296
    aput-object v9, v8, v3

    .line 297
    .line 298
    aput-object v7, v8, v2

    .line 299
    .line 300
    aput-object v7, v8, v1

    .line 301
    .line 302
    invoke-virtual {p0, p1, v6, v8}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 303
    .line 304
    .line 305
    const-string p1, "vvYcBqgI4aoC3GZZ7n1bdLp71k52s6EJLh0/nA6ME39LmvOZf3TBZ+H4xg1YfQXg"

    .line 306
    .line 307
    const-string v6, "6jGSPrUM0+2YrTO2vsTOKq3+XL/IfUFs5oxZaSEvsQg="

    .line 308
    .line 309
    new-array v8, v2, [Ljava/lang/Class;

    .line 310
    .line 311
    const-class v9, Landroid/content/Context;

    .line 312
    .line 313
    aput-object v9, v8, v4

    .line 314
    .line 315
    aput-object v7, v8, v3

    .line 316
    .line 317
    invoke-virtual {p0, p1, v6, v8}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 318
    .line 319
    .line 320
    const-string p1, "GC4CZUnPsyUcm5NrWw7C8gSktjb/gtBCDrSKBLlqImuOnQy7zHyo6XlIzkH3EMVH"

    .line 321
    .line 322
    const-string v6, "Kx8fghNUQq+sA+EfmK6qh0KjuKvw753ECuaCFV8szVM="

    .line 323
    .line 324
    new-array v8, v1, [Ljava/lang/Class;

    .line 325
    .line 326
    const-class v9, Landroid/view/View;

    .line 327
    .line 328
    aput-object v9, v8, v4

    .line 329
    .line 330
    const-class v9, Landroid/app/Activity;

    .line 331
    .line 332
    aput-object v9, v8, v3

    .line 333
    .line 334
    aput-object v7, v8, v2

    .line 335
    .line 336
    invoke-virtual {p0, p1, v6, v8}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 337
    .line 338
    .line 339
    const-string p1, "1LUIVO6lhWmBJfHw9DMAIriIU/Yodc7yYpCjENKu6ENqSuhgH3MJrJCpj/jKq6Pa"

    .line 340
    .line 341
    const-string v6, "V8P78mWO+MxnWR283vMX+BSDXEvrm8XlQCYXMpvUe5w="

    .line 342
    .line 343
    new-array v7, v3, [Ljava/lang/Class;

    .line 344
    .line 345
    sget-object v8, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 346
    .line 347
    aput-object v8, v7, v4

    .line 348
    .line 349
    invoke-virtual {p0, p1, v6, v7}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 350
    .line 351
    .line 352
    const-string p1, "g3h/WBQ8k1SqFyNwcX6aXlyabMyZPKS0QgL4qcVfix1XI+70++CdiHkDZKRlUPQw"

    .line 353
    .line 354
    const-string v6, "8DR7pqgII7Dvg/rx7G/5VQ7MbFexA62WxQA5oVjQDIU="

    .line 355
    .line 356
    new-array v7, v4, [Ljava/lang/Class;

    .line 357
    .line 358
    invoke-virtual {p0, p1, v6, v7}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 359
    .line 360
    .line 361
    :try_start_3
    sget-object p1, Lcom/google/android/gms/internal/ads/u7;->X2:Lcom/google/android/gms/internal/ads/r7;

    .line 362
    .line 363
    sget-object v6, LB1/r;->d:LB1/r;

    .line 364
    .line 365
    iget-object v6, v6, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 366
    .line 367
    invoke-virtual {v6, p1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object p1

    .line 371
    check-cast p1, Ljava/lang/Boolean;

    .line 372
    .line 373
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 374
    .line 375
    .line 376
    move-result p1
    :try_end_3
    .catch Ljava/lang/IllegalStateException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 377
    if-eqz p1, :cond_1

    .line 378
    .line 379
    :try_start_4
    const-string p1, "0njjbCFUq6vJ1UgnErUI7KEtLgZLN7V9IJ5yZ3QtzXmjMaTjzKInpeDNakYTgh0P"

    .line 380
    .line 381
    const-string v6, "C8NIMy/t/HZjKrbJt0Xe/Cv+czK1jvEhHHQsIVfXSJE="

    .line 382
    .line 383
    new-array v7, v3, [Ljava/lang/Class;

    .line 384
    .line 385
    const-class v8, Landroid/content/Context;

    .line 386
    .line 387
    aput-object v8, v7, v4

    .line 388
    .line 389
    invoke-virtual {p0, p1, v6, v7}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 390
    .line 391
    .line 392
    :catch_1
    :cond_1
    const-string p1, "SHfJbyMgI7MrHewwYoTmYsM7CTkziBSZ0pvzhPCRWcLGoNw6AaEZWLqlKa0dpKuD"

    .line 393
    .line 394
    const-string v6, "SxHy+zpC+eGmQUPW4BYYcldQdVxiSSVnY0gIrWauGKU="

    .line 395
    .line 396
    new-array v7, v3, [Ljava/lang/Class;

    .line 397
    .line 398
    const-class v8, Landroid/content/Context;

    .line 399
    .line 400
    aput-object v8, v7, v4

    .line 401
    .line 402
    invoke-virtual {p0, p1, v6, v7}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 403
    .line 404
    .line 405
    :try_start_5
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 406
    .line 407
    const/16 v6, 0x1a

    .line 408
    .line 409
    if-lt p1, v6, :cond_2

    .line 410
    .line 411
    sget-object p1, Lcom/google/android/gms/internal/ads/u7;->Y2:Lcom/google/android/gms/internal/ads/r7;

    .line 412
    .line 413
    sget-object v6, LB1/r;->d:LB1/r;

    .line 414
    .line 415
    iget-object v6, v6, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 416
    .line 417
    invoke-virtual {v6, p1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object p1

    .line 421
    check-cast p1, Ljava/lang/Boolean;

    .line 422
    .line 423
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 424
    .line 425
    .line 426
    move-result p1
    :try_end_5
    .catch Ljava/lang/IllegalStateException; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 427
    if-eqz p1, :cond_2

    .line 428
    .line 429
    :try_start_6
    const-string p1, "gAg/p/cQzJRjYz9LhE8cRk72DVV1Cpozf/TbzvACqLcTgM3sRjMEb3DCmwYhMmhP"

    .line 430
    .line 431
    const-string v6, "avDZD6/xoSbFYvWCy23XLncB75oD5DxKdrTKFY2O0hY="

    .line 432
    .line 433
    new-array v7, v1, [Ljava/lang/Class;

    .line 434
    .line 435
    const-class v8, Landroid/net/NetworkCapabilities;

    .line 436
    .line 437
    aput-object v8, v7, v4

    .line 438
    .line 439
    sget-object v8, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 440
    .line 441
    aput-object v8, v7, v3

    .line 442
    .line 443
    aput-object v8, v7, v2

    .line 444
    .line 445
    invoke-virtual {p0, p1, v6, v7}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 446
    .line 447
    .line 448
    :catch_2
    :cond_2
    :try_start_7
    sget-object p1, Lcom/google/android/gms/internal/ads/u7;->t2:Lcom/google/android/gms/internal/ads/r7;

    .line 449
    .line 450
    sget-object v6, LB1/r;->d:LB1/r;

    .line 451
    .line 452
    iget-object v6, v6, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 453
    .line 454
    invoke-virtual {v6, p1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 455
    .line 456
    .line 457
    move-result-object p1

    .line 458
    check-cast p1, Ljava/lang/Boolean;

    .line 459
    .line 460
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 461
    .line 462
    .line 463
    move-result p1
    :try_end_7
    .catch Ljava/lang/IllegalStateException; {:try_start_7 .. :try_end_7} :catch_3
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 464
    if-eqz p1, :cond_3

    .line 465
    .line 466
    :try_start_8
    const-string p1, "QcEEfK1PwFv2Eb+NZQ+4kWKAUUVvycYqoBzmAjBexJV/sKEjaFlajeD5MAZYWXy5"

    .line 467
    .line 468
    const-string v6, "361aY1ErIwpwsXwpamiiDSCpkl/IcdBM93dd8sW9a/Y="

    .line 469
    .line 470
    new-array v7, v3, [Ljava/lang/Class;

    .line 471
    .line 472
    const-class v8, Ljava/util/List;

    .line 473
    .line 474
    aput-object v8, v7, v4

    .line 475
    .line 476
    invoke-virtual {p0, p1, v6, v7}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 477
    .line 478
    .line 479
    :catch_3
    :cond_3
    :try_start_9
    sget-object p1, Lcom/google/android/gms/internal/ads/u7;->s2:Lcom/google/android/gms/internal/ads/r7;

    .line 480
    .line 481
    sget-object v6, LB1/r;->d:LB1/r;

    .line 482
    .line 483
    iget-object v6, v6, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 484
    .line 485
    invoke-virtual {v6, p1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 486
    .line 487
    .line 488
    move-result-object p1

    .line 489
    check-cast p1, Ljava/lang/Boolean;

    .line 490
    .line 491
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 492
    .line 493
    .line 494
    move-result p1
    :try_end_9
    .catch Ljava/lang/IllegalStateException; {:try_start_9 .. :try_end_9} :catch_4
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 495
    if-eqz p1, :cond_4

    .line 496
    .line 497
    :try_start_a
    const-string p1, "ZdMwT5n8r4APV4u4GhQlb1VCwOIVHkTm7kF7LnArEpyZnsv+C3G3q6fVFgtTcqcc"

    .line 498
    .line 499
    const-string v6, "O+vmm8flr2e7ZrTWUx/T8ClWwcEwLlJlfjM8sMGjZbg="

    .line 500
    .line 501
    new-array v0, v0, [Ljava/lang/Class;

    .line 502
    .line 503
    sget-object v7, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 504
    .line 505
    aput-object v7, v0, v4

    .line 506
    .line 507
    aput-object v7, v0, v3

    .line 508
    .line 509
    aput-object v7, v0, v2

    .line 510
    .line 511
    aput-object v7, v0, v1

    .line 512
    .line 513
    invoke-virtual {p0, p1, v6, v0}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 514
    .line 515
    .line 516
    goto :goto_1

    .line 517
    :catch_4
    :cond_4
    :try_start_b
    sget-object p1, Lcom/google/android/gms/internal/ads/u7;->r2:Lcom/google/android/gms/internal/ads/r7;

    .line 518
    .line 519
    sget-object v0, LB1/r;->d:LB1/r;

    .line 520
    .line 521
    iget-object v0, v0, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 522
    .line 523
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 524
    .line 525
    .line 526
    move-result-object p1

    .line 527
    check-cast p1, Ljava/lang/Boolean;

    .line 528
    .line 529
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 530
    .line 531
    .line 532
    move-result p1
    :try_end_b
    .catch Ljava/lang/IllegalStateException; {:try_start_b .. :try_end_b} :catch_5
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 533
    if-eqz p1, :cond_5

    .line 534
    .line 535
    :try_start_c
    const-string p1, "SKSJAjN3UKeguXyEasCGg04d/yJuUN8XZYgactMp4rfMtHcIJcD0mydl5RKvI49M"

    .line 536
    .line 537
    const-string v0, "lnMUlT0qopStslq/RfZHkyvg0xAUTVuMPsMot4SEaYA="

    .line 538
    .line 539
    new-array v1, v1, [Ljava/lang/Class;

    .line 540
    .line 541
    const-class v6, [J

    .line 542
    .line 543
    aput-object v6, v1, v4

    .line 544
    .line 545
    const-class v4, Landroid/content/Context;

    .line 546
    .line 547
    aput-object v4, v1, v3

    .line 548
    .line 549
    const-class v3, Landroid/view/View;

    .line 550
    .line 551
    aput-object v3, v1, v2

    .line 552
    .line 553
    invoke-virtual {p0, p1, v0, v1}, Lcom/google/android/gms/internal/ads/X4;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)V

    .line 554
    .line 555
    .line 556
    :catch_5
    :cond_5
    :goto_1
    sput-object p0, Lcom/google/android/gms/internal/ads/K4;->I:Lcom/google/android/gms/internal/ads/X4;

    .line 557
    .line 558
    :cond_6
    monitor-exit v5

    .line 559
    goto :goto_3

    .line 560
    :goto_2
    monitor-exit v5
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 561
    throw p0

    .line 562
    :cond_7
    :goto_3
    sget-object p0, Lcom/google/android/gms/internal/ads/K4;->I:Lcom/google/android/gms/internal/ads/X4;

    .line 563
    .line 564
    return-object p0
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
.end method

.method public static p(Lcom/google/android/gms/internal/ads/X4;Landroid/view/MotionEvent;Landroid/util/DisplayMetrics;)Lcom/google/android/gms/internal/ads/Y4;
    .locals 3

    .line 1
    const-string v0, "16uR6W3k1bZ4BnJYWpDTlOvAXuv/RI3aMtmw+ik1GAP8KUG8+/FyCO/dw3r9C2K9"

    .line 2
    .line 3
    const-string v1, "t+CAjrsoEFEWDgC/oCfdqxFl31lIReQPqb6CaFb+1Y0="

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, Lcom/google/android/gms/internal/ads/X4;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    :try_start_0
    new-instance v0, Lcom/google/android/gms/internal/ads/Y4;
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_1

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    :try_start_1
    new-array v1, v1, [Ljava/lang/Object;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    aput-object p1, v1, v2

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    aput-object p2, v1, p1
    :try_end_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_1 .. :try_end_1} :catch_0

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    :try_start_2
    invoke-virtual {p0, p1, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Ljava/lang/String;

    .line 30
    .line 31
    invoke-direct {v0, p0}, Lcom/google/android/gms/internal/ads/Y4;-><init>(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/IllegalAccessException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_2 .. :try_end_2} :catch_1

    .line 32
    .line 33
    .line 34
    return-object v0

    .line 35
    :catch_0
    move-exception p0

    .line 36
    goto :goto_0

    .line 37
    :catch_1
    move-exception p0

    .line 38
    :goto_0
    new-instance p1, Lcom/google/android/gms/internal/ads/T4;

    .line 39
    .line 40
    invoke-direct {p1, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    throw p1

    .line 44
    :cond_0
    new-instance p0, Lcom/google/android/gms/internal/ads/T4;

    .line 45
    .line 46
    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    .line 47
    .line 48
    .line 49
    throw p0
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

.method public static r(Lcom/google/android/gms/internal/ads/X4;Landroid/content/Context;Lcom/google/android/gms/internal/ads/g4;)Ljava/util/ArrayList;
    .locals 10

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/X4;->a()I

    .line 2
    .line 3
    .line 4
    move-result v5

    .line 5
    new-instance v9, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/X4;->p:Z

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 15
    .line 16
    .line 17
    iget-object p0, p2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 18
    .line 19
    check-cast p0, Lcom/google/android/gms/internal/ads/q4;

    .line 20
    .line 21
    const-wide/16 p1, 0x4000

    .line 22
    .line 23
    invoke-static {p0, p1, p2}, Lcom/google/android/gms/internal/ads/q4;->H0(Lcom/google/android/gms/internal/ads/q4;J)V

    .line 24
    .line 25
    .line 26
    return-object v9

    .line 27
    :cond_0
    new-instance v0, Lcom/google/android/gms/internal/ads/g5;

    .line 28
    .line 29
    invoke-direct {v0, p0, p2, v5, p1}, Lcom/google/android/gms/internal/ads/g5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;ILandroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    new-instance v0, Lcom/google/android/gms/internal/ads/i5;

    .line 36
    .line 37
    sget-wide v3, Lcom/google/android/gms/internal/ads/K4;->L:J

    .line 38
    .line 39
    move-object v1, p0

    .line 40
    move-object v2, p2

    .line 41
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/i5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;JI)V

    .line 42
    .line 43
    .line 44
    move-object v4, v2

    .line 45
    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    new-instance p0, Lcom/google/android/gms/internal/ads/h5;

    .line 49
    .line 50
    const/4 p2, 0x2

    .line 51
    invoke-direct {p0, v1, v4, v5, p2}, Lcom/google/android/gms/internal/ads/h5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;II)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v9, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    new-instance p0, Lcom/google/android/gms/internal/ads/e5;

    .line 58
    .line 59
    invoke-direct {p0, v1, v4, v5, p1}, Lcom/google/android/gms/internal/ads/e5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;ILandroid/content/Context;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v9, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    new-instance v0, Lcom/google/android/gms/internal/ads/h5;

    .line 66
    .line 67
    const-string v2, "5kY1EQ+6snGNdZX1BEywItRy0EAwZ4DbRiPucqHAgfZR8kr75HzXIMEIf0cE9z11"

    .line 68
    .line 69
    const-string v3, "NtWyZSC7qBNyKPaXbOjRpNaZGUUAwpDpvYkB4v1ZH9M="

    .line 70
    .line 71
    const/16 v6, 0x21

    .line 72
    .line 73
    const/4 v7, 0x3

    .line 74
    invoke-direct/range {v0 .. v7}, Lcom/google/android/gms/internal/ads/h5;-><init>(Lcom/google/android/gms/internal/ads/X4;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/gms/internal/ads/g4;III)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    new-instance p0, Lcom/google/android/gms/internal/ads/f5;

    .line 81
    .line 82
    invoke-direct {p0, v1, v4, v5, p1}, Lcom/google/android/gms/internal/ads/f5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;ILandroid/content/Context;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v9, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    new-instance p0, Lcom/google/android/gms/internal/ads/h5;

    .line 89
    .line 90
    const/4 p1, 0x6

    .line 91
    invoke-direct {p0, v1, v4, v5, p1}, Lcom/google/android/gms/internal/ads/h5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;II)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v9, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    new-instance p0, Lcom/google/android/gms/internal/ads/h5;

    .line 98
    .line 99
    const/16 p1, 0x9

    .line 100
    .line 101
    invoke-direct {p0, v1, v4, v5, p1}, Lcom/google/android/gms/internal/ads/h5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;II)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v9, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    new-instance p0, Lcom/google/android/gms/internal/ads/h5;

    .line 108
    .line 109
    const/16 p1, 0xa

    .line 110
    .line 111
    invoke-direct {p0, v1, v4, v5, p1}, Lcom/google/android/gms/internal/ads/h5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;II)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v9, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    new-instance p0, Lcom/google/android/gms/internal/ads/h5;

    .line 118
    .line 119
    const/4 p1, 0x0

    .line 120
    invoke-direct {p0, v1, v4, v5, p1}, Lcom/google/android/gms/internal/ads/h5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;II)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v9, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    new-instance p0, Lcom/google/android/gms/internal/ads/h5;

    .line 127
    .line 128
    const/4 p1, 0x1

    .line 129
    invoke-direct {p0, v1, v4, v5, p1}, Lcom/google/android/gms/internal/ads/h5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;II)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v9, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    new-instance p0, Lcom/google/android/gms/internal/ads/h5;

    .line 136
    .line 137
    const/16 p1, 0xd

    .line 138
    .line 139
    invoke-direct {p0, v1, v4, v5, p1}, Lcom/google/android/gms/internal/ads/h5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;II)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v9, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    new-instance p0, Lcom/google/android/gms/internal/ads/h5;

    .line 146
    .line 147
    const/4 p1, 0x5

    .line 148
    invoke-direct {p0, v1, v4, v5, p1}, Lcom/google/android/gms/internal/ads/h5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;II)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v9, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    new-instance p0, Lcom/google/android/gms/internal/ads/h5;

    .line 155
    .line 156
    const/16 p1, 0xc

    .line 157
    .line 158
    invoke-direct {p0, v1, v4, v5, p1}, Lcom/google/android/gms/internal/ads/h5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;II)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v9, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    new-instance p0, Lcom/google/android/gms/internal/ads/n5;

    .line 165
    .line 166
    invoke-direct {p0, v1, v4, v5}, Lcom/google/android/gms/internal/ads/n5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;I)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v9, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 173
    .line 174
    const/16 p1, 0x18

    .line 175
    .line 176
    if-lt p0, p1, :cond_3

    .line 177
    .line 178
    sget-object p0, Lcom/google/android/gms/internal/ads/u7;->Y2:Lcom/google/android/gms/internal/ads/r7;

    .line 179
    .line 180
    sget-object p1, LB1/r;->d:LB1/r;

    .line 181
    .line 182
    iget-object p1, p1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 183
    .line 184
    invoke-virtual {p1, p0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    check-cast p0, Ljava/lang/Boolean;

    .line 189
    .line 190
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 191
    .line 192
    .line 193
    move-result p0

    .line 194
    if-eqz p0, :cond_3

    .line 195
    .line 196
    sget-object p0, Lcom/google/android/gms/internal/ads/K4;->N:Lcom/google/android/gms/internal/ads/d5;

    .line 197
    .line 198
    const-wide/16 p1, -0x1

    .line 199
    .line 200
    if-eqz p0, :cond_2

    .line 201
    .line 202
    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/d5;->d:Z

    .line 203
    .line 204
    if-eqz v0, :cond_1

    .line 205
    .line 206
    iget-wide v2, p0, Lcom/google/android/gms/internal/ads/d5;->b:J

    .line 207
    .line 208
    iget-wide v6, p0, Lcom/google/android/gms/internal/ads/d5;->a:J

    .line 209
    .line 210
    sub-long/2addr v2, v6

    .line 211
    goto :goto_0

    .line 212
    :cond_1
    move-wide v2, p1

    .line 213
    :goto_0
    iget-wide v6, p0, Lcom/google/android/gms/internal/ads/d5;->c:J

    .line 214
    .line 215
    iput-wide p1, p0, Lcom/google/android/gms/internal/ads/d5;->c:J

    .line 216
    .line 217
    move-wide p1, v2

    .line 218
    move-wide v7, v6

    .line 219
    goto :goto_1

    .line 220
    :cond_2
    move-wide v7, p1

    .line 221
    :goto_1
    new-instance v0, Lcom/google/android/gms/internal/ads/m5;

    .line 222
    .line 223
    move-object v2, v4

    .line 224
    sget-object v4, Lcom/google/android/gms/internal/ads/K4;->M:Lcom/google/android/gms/internal/ads/O4;

    .line 225
    .line 226
    move v3, v5

    .line 227
    move-wide v5, p1

    .line 228
    invoke-direct/range {v0 .. v8}, Lcom/google/android/gms/internal/ads/m5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;ILcom/google/android/gms/internal/ads/O4;JJ)V

    .line 229
    .line 230
    .line 231
    move-object v4, v2

    .line 232
    move v5, v3

    .line 233
    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    :cond_3
    sget-object p0, Lcom/google/android/gms/internal/ads/u7;->X2:Lcom/google/android/gms/internal/ads/r7;

    .line 237
    .line 238
    sget-object p1, LB1/r;->d:LB1/r;

    .line 239
    .line 240
    iget-object p2, p1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 241
    .line 242
    invoke-virtual {p2, p0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object p0

    .line 246
    check-cast p0, Ljava/lang/Boolean;

    .line 247
    .line 248
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 249
    .line 250
    .line 251
    move-result p0

    .line 252
    if-eqz p0, :cond_4

    .line 253
    .line 254
    new-instance v0, Lcom/google/android/gms/internal/ads/h5;

    .line 255
    .line 256
    const-string v2, "0njjbCFUq6vJ1UgnErUI7KEtLgZLN7V9IJ5yZ3QtzXmjMaTjzKInpeDNakYTgh0P"

    .line 257
    .line 258
    const-string v3, "C8NIMy/t/HZjKrbJt0Xe/Cv+czK1jvEhHHQsIVfXSJE="

    .line 259
    .line 260
    const/16 v6, 0x49

    .line 261
    .line 262
    const/16 v7, 0xb

    .line 263
    .line 264
    invoke-direct/range {v0 .. v7}, Lcom/google/android/gms/internal/ads/h5;-><init>(Lcom/google/android/gms/internal/ads/X4;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/gms/internal/ads/g4;III)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    :cond_4
    new-instance v0, Lcom/google/android/gms/internal/ads/h5;

    .line 271
    .line 272
    const-string v2, "SHfJbyMgI7MrHewwYoTmYsM7CTkziBSZ0pvzhPCRWcLGoNw6AaEZWLqlKa0dpKuD"

    .line 273
    .line 274
    const-string v3, "SxHy+zpC+eGmQUPW4BYYcldQdVxiSSVnY0gIrWauGKU="

    .line 275
    .line 276
    const/16 v6, 0x4c

    .line 277
    .line 278
    const/16 v7, 0x8

    .line 279
    .line 280
    invoke-direct/range {v0 .. v7}, Lcom/google/android/gms/internal/ads/h5;-><init>(Lcom/google/android/gms/internal/ads/X4;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/gms/internal/ads/g4;III)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    sget-object p0, Lcom/google/android/gms/internal/ads/u7;->b3:Lcom/google/android/gms/internal/ads/r7;

    .line 287
    .line 288
    iget-object p1, p1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 289
    .line 290
    invoke-virtual {p1, p0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object p0

    .line 294
    check-cast p0, Ljava/lang/Boolean;

    .line 295
    .line 296
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 297
    .line 298
    .line 299
    move-result p0

    .line 300
    if-eqz p0, :cond_5

    .line 301
    .line 302
    new-instance p0, Lcom/google/android/gms/internal/ads/h5;

    .line 303
    .line 304
    const/4 p1, 0x4

    .line 305
    invoke-direct {p0, v1, v4, v5, p1}, Lcom/google/android/gms/internal/ads/h5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;II)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {v9, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 309
    .line 310
    .line 311
    :cond_5
    return-object v9
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
.end method

.method public static declared-synchronized t(Landroid/content/Context;Z)V
    .locals 5

    .line 1
    const-class v0, Lcom/google/android/gms/internal/ads/K4;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-boolean v1, Lcom/google/android/gms/internal/ads/K4;->K:Z

    .line 5
    .line 6
    if-nez v1, :cond_3

    .line 7
    .line 8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    const-wide/16 v3, 0x3e8

    .line 13
    .line 14
    div-long/2addr v1, v3

    .line 15
    sput-wide v1, Lcom/google/android/gms/internal/ads/K4;->L:J

    .line 16
    .line 17
    invoke-static {p0, p1}, Lcom/google/android/gms/internal/ads/K4;->n(Landroid/content/Context;Z)Lcom/google/android/gms/internal/ads/X4;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    sput-object p1, Lcom/google/android/gms/internal/ads/K4;->I:Lcom/google/android/gms/internal/ads/X4;

    .line 22
    .line 23
    sget-object p1, Lcom/google/android/gms/internal/ads/u7;->Y2:Lcom/google/android/gms/internal/ads/r7;

    .line 24
    .line 25
    sget-object v1, LB1/r;->d:LB1/r;

    .line 26
    .line 27
    iget-object v2, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 28
    .line 29
    invoke-virtual {v2, p1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Ljava/lang/Boolean;

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    invoke-static {p0}, Lcom/google/android/gms/internal/ads/O4;->m(Landroid/content/Context;)Lcom/google/android/gms/internal/ads/O4;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    sput-object p1, Lcom/google/android/gms/internal/ads/K4;->M:Lcom/google/android/gms/internal/ads/O4;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception p0

    .line 49
    goto :goto_1

    .line 50
    :cond_0
    :goto_0
    sget-object p1, Lcom/google/android/gms/internal/ads/K4;->I:Lcom/google/android/gms/internal/ads/X4;

    .line 51
    .line 52
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/X4;->b:Ljava/util/concurrent/ExecutorService;

    .line 53
    .line 54
    sget-object v2, Lcom/google/android/gms/internal/ads/u7;->Z2:Lcom/google/android/gms/internal/ads/r7;

    .line 55
    .line 56
    iget-object v3, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 57
    .line 58
    invoke-virtual {v3, v2}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    check-cast v2, Ljava/lang/Boolean;

    .line 63
    .line 64
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-eqz v2, :cond_1

    .line 69
    .line 70
    if-eqz p1, :cond_1

    .line 71
    .line 72
    invoke-static {p0, p1}, Lcom/google/android/gms/internal/ads/d5;->a(Landroid/content/Context;Ljava/util/concurrent/Executor;)Lcom/google/android/gms/internal/ads/d5;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    sput-object p0, Lcom/google/android/gms/internal/ads/K4;->N:Lcom/google/android/gms/internal/ads/d5;

    .line 77
    .line 78
    :cond_1
    sget-object p0, Lcom/google/android/gms/internal/ads/u7;->s2:Lcom/google/android/gms/internal/ads/r7;

    .line 79
    .line 80
    iget-object p1, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 81
    .line 82
    invoke-virtual {p1, p0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    check-cast p0, Ljava/lang/Boolean;

    .line 87
    .line 88
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 89
    .line 90
    .line 91
    move-result p0

    .line 92
    if-eqz p0, :cond_2

    .line 93
    .line 94
    new-instance p0, Lcom/google/android/gms/internal/ads/w;

    .line 95
    .line 96
    invoke-direct {p0}, Lcom/google/android/gms/internal/ads/w;-><init>()V

    .line 97
    .line 98
    .line 99
    sput-object p0, Lcom/google/android/gms/internal/ads/K4;->O:Lcom/google/android/gms/internal/ads/w;

    .line 100
    .line 101
    :cond_2
    const/4 p0, 0x1

    .line 102
    sput-boolean p0, Lcom/google/android/gms/internal/ads/K4;->K:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 103
    .line 104
    monitor-exit v0

    .line 105
    return-void

    .line 106
    :cond_3
    monitor-exit v0

    .line 107
    return-void

    .line 108
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 109
    throw p0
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

.method public static final u(Ljava/util/List;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/ads/K4;->I:Lcom/google/android/gms/internal/ads/X4;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object v0, Lcom/google/android/gms/internal/ads/K4;->I:Lcom/google/android/gms/internal/ads/X4;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/X4;->b:Ljava/util/concurrent/ExecutorService;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    :try_start_0
    sget-object v1, Lcom/google/android/gms/internal/ads/u7;->n2:Lcom/google/android/gms/internal/ads/r7;

    .line 19
    .line 20
    sget-object v2, LB1/r;->d:LB1/r;

    .line 21
    .line 22
    iget-object v2, v2, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 23
    .line 24
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/lang/Long;

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 31
    .line 32
    .line 33
    move-result-wide v1

    .line 34
    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 35
    .line 36
    invoke-interface {v0, p0, v1, v2, v3}, Ljava/util/concurrent/ExecutorService;->invokeAll(Ljava/util/Collection;JLjava/util/concurrent/TimeUnit;)Ljava/util/List;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :catch_0
    move-exception p0

    .line 41
    new-instance v0, Ljava/io/StringWriter;

    .line 42
    .line 43
    invoke-direct {v0}, Ljava/io/StringWriter;-><init>()V

    .line 44
    .line 45
    .line 46
    new-instance v1, Ljava/io/PrintWriter;

    .line 47
    .line 48
    invoke-direct {v1, v0}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v1}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintWriter;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    :cond_1
    :goto_0
    return-void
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


# virtual methods
.method public final declared-synchronized a(Landroid/view/MotionEvent;)V
    .locals 13

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/K4;->A:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/K4;->o()V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/google/android/gms/internal/ads/K4;->A:Z

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    goto/16 :goto_3

    .line 15
    .line 16
    :cond_0
    :goto_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x2

    .line 21
    const/4 v2, 0x1

    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    if-eq v0, v2, :cond_1

    .line 25
    .line 26
    if-eq v0, v1, :cond_1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    float-to-double v3, v0

    .line 34
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    float-to-double v5, v0

    .line 39
    iget-wide v7, p0, Lcom/google/android/gms/internal/ads/K4;->u:D

    .line 40
    .line 41
    sub-double v7, v3, v7

    .line 42
    .line 43
    iget-wide v9, p0, Lcom/google/android/gms/internal/ads/K4;->v:D

    .line 44
    .line 45
    sub-double v9, v5, v9

    .line 46
    .line 47
    iget-wide v11, p0, Lcom/google/android/gms/internal/ads/K4;->t:D

    .line 48
    .line 49
    mul-double v7, v7, v7

    .line 50
    .line 51
    mul-double v9, v9, v9

    .line 52
    .line 53
    add-double/2addr v9, v7

    .line 54
    invoke-static {v9, v10}, Ljava/lang/Math;->sqrt(D)D

    .line 55
    .line 56
    .line 57
    move-result-wide v7

    .line 58
    add-double/2addr v11, v7

    .line 59
    iput-wide v11, p0, Lcom/google/android/gms/internal/ads/K4;->t:D

    .line 60
    .line 61
    iput-wide v3, p0, Lcom/google/android/gms/internal/ads/K4;->u:D

    .line 62
    .line 63
    iput-wide v5, p0, Lcom/google/android/gms/internal/ads/K4;->v:D

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    const-wide/16 v3, 0x0

    .line 67
    .line 68
    iput-wide v3, p0, Lcom/google/android/gms/internal/ads/K4;->t:D

    .line 69
    .line 70
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    float-to-double v3, v0

    .line 75
    iput-wide v3, p0, Lcom/google/android/gms/internal/ads/K4;->u:D

    .line 76
    .line 77
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    float-to-double v3, v0

    .line 82
    iput-wide v3, p0, Lcom/google/android/gms/internal/ads/K4;->v:D

    .line 83
    .line 84
    :goto_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    const-wide/16 v3, 0x1

    .line 89
    .line 90
    if-eqz v0, :cond_8

    .line 91
    .line 92
    if-eq v0, v2, :cond_6

    .line 93
    .line 94
    if-eq v0, v1, :cond_4

    .line 95
    .line 96
    const/4 p1, 0x3

    .line 97
    if-eq v0, p1, :cond_3

    .line 98
    .line 99
    goto/16 :goto_2

    .line 100
    .line 101
    :cond_3
    iget-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->p:J

    .line 102
    .line 103
    add-long/2addr v0, v3

    .line 104
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->p:J

    .line 105
    .line 106
    goto/16 :goto_2

    .line 107
    .line 108
    :cond_4
    iget-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->n:J

    .line 109
    .line 110
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getHistorySize()I

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    add-int/2addr v3, v2

    .line 115
    int-to-long v3, v3

    .line 116
    add-long/2addr v0, v3

    .line 117
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->n:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 118
    .line 119
    :try_start_1
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/ads/K4;->m(Landroid/view/MotionEvent;)Lcom/google/android/gms/internal/ads/Y4;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/Y4;->f:Ljava/lang/Long;

    .line 124
    .line 125
    if-eqz v0, :cond_5

    .line 126
    .line 127
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/Y4;->i:Ljava/lang/Long;

    .line 128
    .line 129
    if-eqz v1, :cond_5

    .line 130
    .line 131
    iget-wide v3, p0, Lcom/google/android/gms/internal/ads/K4;->r:J

    .line 132
    .line 133
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 134
    .line 135
    .line 136
    move-result-wide v0

    .line 137
    iget-object v5, p1, Lcom/google/android/gms/internal/ads/Y4;->i:Ljava/lang/Long;

    .line 138
    .line 139
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 140
    .line 141
    .line 142
    move-result-wide v5

    .line 143
    add-long/2addr v0, v5

    .line 144
    add-long/2addr v0, v3

    .line 145
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->r:J

    .line 146
    .line 147
    :cond_5
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/K4;->C:Landroid/util/DisplayMetrics;

    .line 148
    .line 149
    if-eqz v0, :cond_9

    .line 150
    .line 151
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/Y4;->g:Ljava/lang/Long;

    .line 152
    .line 153
    if-eqz v0, :cond_9

    .line 154
    .line 155
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/Y4;->j:Ljava/lang/Long;

    .line 156
    .line 157
    if-eqz v1, :cond_9

    .line 158
    .line 159
    iget-wide v3, p0, Lcom/google/android/gms/internal/ads/K4;->s:J

    .line 160
    .line 161
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 162
    .line 163
    .line 164
    move-result-wide v0

    .line 165
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Y4;->j:Ljava/lang/Long;

    .line 166
    .line 167
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 168
    .line 169
    .line 170
    move-result-wide v5

    .line 171
    add-long/2addr v0, v5

    .line 172
    add-long/2addr v0, v3

    .line 173
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->s:J
    :try_end_1
    .catch Lcom/google/android/gms/internal/ads/T4; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 174
    .line 175
    goto :goto_2

    .line 176
    :cond_6
    :try_start_2
    invoke-static {p1}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/K4;->k:Landroid/view/MotionEvent;

    .line 181
    .line 182
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/K4;->l:Ljava/util/LinkedList;

    .line 183
    .line 184
    invoke-virtual {v0, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/K4;->l:Ljava/util/LinkedList;

    .line 188
    .line 189
    invoke-virtual {p1}, Ljava/util/LinkedList;->size()I

    .line 190
    .line 191
    .line 192
    move-result p1

    .line 193
    const/4 v0, 0x6

    .line 194
    if-le p1, v0, :cond_7

    .line 195
    .line 196
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/K4;->l:Ljava/util/LinkedList;

    .line 197
    .line 198
    invoke-virtual {p1}, Ljava/util/LinkedList;->remove()Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    check-cast p1, Landroid/view/MotionEvent;

    .line 203
    .line 204
    invoke-virtual {p1}, Landroid/view/MotionEvent;->recycle()V

    .line 205
    .line 206
    .line 207
    :cond_7
    iget-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->o:J

    .line 208
    .line 209
    add-long/2addr v0, v3

    .line 210
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->o:J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 211
    .line 212
    :try_start_3
    new-instance p1, Ljava/lang/Throwable;

    .line 213
    .line 214
    invoke-direct {p1}, Ljava/lang/Throwable;-><init>()V

    .line 215
    .line 216
    .line 217
    invoke-virtual {p1}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/ads/K4;->i([Ljava/lang/StackTraceElement;)J

    .line 222
    .line 223
    .line 224
    move-result-wide v0

    .line 225
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->q:J
    :try_end_3
    .catch Lcom/google/android/gms/internal/ads/T4; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 226
    .line 227
    goto :goto_2

    .line 228
    :cond_8
    :try_start_4
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    iput v0, p0, Lcom/google/android/gms/internal/ads/K4;->w:F

    .line 233
    .line 234
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    iput v0, p0, Lcom/google/android/gms/internal/ads/K4;->x:F

    .line 239
    .line 240
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 241
    .line 242
    .line 243
    move-result v0

    .line 244
    iput v0, p0, Lcom/google/android/gms/internal/ads/K4;->y:F

    .line 245
    .line 246
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 247
    .line 248
    .line 249
    move-result p1

    .line 250
    iput p1, p0, Lcom/google/android/gms/internal/ads/K4;->z:F

    .line 251
    .line 252
    iget-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->m:J

    .line 253
    .line 254
    add-long/2addr v0, v3

    .line 255
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->m:J

    .line 256
    .line 257
    :catch_0
    :cond_9
    :goto_2
    iput-boolean v2, p0, Lcom/google/android/gms/internal/ads/K4;->B:Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 258
    .line 259
    monitor-exit p0

    .line 260
    return-void

    .line 261
    :goto_3
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 262
    throw p1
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

.method public final b(Landroid/view/View;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->q2:Lcom/google/android/gms/internal/ads/r7;

    .line 2
    .line 3
    sget-object v1, LB1/r;->d:LB1/r;

    .line 4
    .line 5
    iget-object v1, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/K4;->G:Lcom/google/android/gms/internal/ads/b5;

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    sget-object v0, Lcom/google/android/gms/internal/ads/K4;->I:Lcom/google/android/gms/internal/ads/X4;

    .line 25
    .line 26
    new-instance v1, Lcom/google/android/gms/internal/ads/b5;

    .line 27
    .line 28
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/X4;->a:Landroid/content/Context;

    .line 29
    .line 30
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/X4;->q:Lcom/google/android/gms/internal/ads/zzavi;

    .line 31
    .line 32
    invoke-direct {v1, v2, v0}, Lcom/google/android/gms/internal/ads/b5;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/ads/zzavi;)V

    .line 33
    .line 34
    .line 35
    iput-object v1, p0, Lcom/google/android/gms/internal/ads/K4;->G:Lcom/google/android/gms/internal/ads/b5;

    .line 36
    .line 37
    :cond_1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/K4;->G:Lcom/google/android/gms/internal/ads/b5;

    .line 38
    .line 39
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/ads/b5;->a(Landroid/view/View;)V

    .line 40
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

.method public final c([Ljava/lang/StackTraceElement;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->t2:Lcom/google/android/gms/internal/ads/r7;

    .line 2
    .line 3
    sget-object v1, LB1/r;->d:LB1/r;

    .line 4
    .line 5
    iget-object v1, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/K4;->D:Lcom/google/android/gms/internal/ads/lo;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance v1, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v1, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 30
    .line 31
    .line 32
    iput-object v1, v0, Lcom/google/android/gms/internal/ads/lo;->l:Ljava/lang/Object;

    .line 33
    .line 34
    :cond_0
    return-void
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final d(Landroid/content/Context;Landroid/view/View;Landroid/app/Activity;)Ljava/lang/String;
    .locals 6

    .line 1
    const/4 v3, 0x2

    .line 2
    const/4 v2, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v4, p2

    .line 6
    move-object v5, p3

    .line 7
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/K4;->q(Landroid/content/Context;Ljava/lang/String;ILandroid/view/View;Landroid/app/Activity;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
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

.method public final e(Landroid/content/Context;)Ljava/lang/String;
    .locals 8

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/ads/Z4;->a:[C

    .line 2
    .line 3
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    const/4 v5, 0x1

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    const/4 v7, 0x0

    .line 17
    move-object v2, p0

    .line 18
    move-object v3, p1

    .line 19
    invoke-virtual/range {v2 .. v7}, Lcom/google/android/gms/internal/ads/K4;->q(Landroid/content/Context;Ljava/lang/String;ILandroid/view/View;Landroid/app/Activity;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string v0, "The caller must not be called from the UI thread."

    .line 27
    .line 28
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p1
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final declared-synchronized f(III)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/K4;->k:Landroid/view/MotionEvent;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->k2:Lcom/google/android/gms/internal/ads/r7;

    .line 9
    .line 10
    sget-object v2, LB1/r;->d:LB1/r;

    .line 11
    .line 12
    iget-object v2, v2, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 13
    .line 14
    invoke-virtual {v2, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/Boolean;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/K4;->o()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception v0

    .line 31
    goto :goto_2

    .line 32
    :cond_0
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/K4;->k:Landroid/view/MotionEvent;

    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/view/MotionEvent;->recycle()V

    .line 35
    .line 36
    .line 37
    :cond_1
    :goto_0
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/K4;->C:Landroid/util/DisplayMetrics;

    .line 38
    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    move/from16 v2, p3

    .line 42
    .line 43
    int-to-long v4, v2

    .line 44
    move/from16 v2, p1

    .line 45
    .line 46
    int-to-float v2, v2

    .line 47
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 48
    .line 49
    mul-float v7, v2, v0

    .line 50
    .line 51
    move/from16 v2, p2

    .line 52
    .line 53
    int-to-float v2, v2

    .line 54
    mul-float v8, v2, v0

    .line 55
    .line 56
    const/4 v12, 0x0

    .line 57
    const/4 v13, 0x0

    .line 58
    const/4 v14, 0x0

    .line 59
    const/4 v15, 0x0

    .line 60
    const-wide/16 v2, 0x0

    .line 61
    .line 62
    const/4 v6, 0x1

    .line 63
    const/4 v9, 0x0

    .line 64
    const/4 v10, 0x0

    .line 65
    const/4 v11, 0x0

    .line 66
    invoke-static/range {v2 .. v15}, Landroid/view/MotionEvent;->obtain(JJIFFFFIFFII)Landroid/view/MotionEvent;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iput-object v0, v1, Lcom/google/android/gms/internal/ads/K4;->k:Landroid/view/MotionEvent;

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    const/4 v0, 0x0

    .line 74
    iput-object v0, v1, Lcom/google/android/gms/internal/ads/K4;->k:Landroid/view/MotionEvent;

    .line 75
    .line 76
    :goto_1
    const/4 v0, 0x0

    .line 77
    iput-boolean v0, v1, Lcom/google/android/gms/internal/ads/K4;->B:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 78
    .line 79
    monitor-exit p0

    .line 80
    return-void

    .line 81
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 82
    throw v0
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

.method public final g(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;)Ljava/lang/String;
    .locals 6

    .line 1
    const/4 v5, 0x0

    .line 2
    const/4 v3, 0x3

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v4, p3

    .line 7
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/K4;->q(Landroid/content/Context;Ljava/lang/String;ILandroid/view/View;Landroid/app/Activity;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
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

.method public final h(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;Landroid/app/Activity;)Ljava/lang/String;
    .locals 6

    .line 1
    const/4 v3, 0x3

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v4, p3

    .line 6
    move-object v5, p4

    .line 7
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/K4;->q(Landroid/content/Context;Ljava/lang/String;ILandroid/view/View;Landroid/app/Activity;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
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
.end method

.method public final i([Ljava/lang/StackTraceElement;)J
    .locals 4

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/ads/K4;->I:Lcom/google/android/gms/internal/ads/X4;

    .line 2
    .line 3
    const-string v1, "9douHjmTTjq3N4YYUdzzHaKyxIqsB5K92p8t26vKQB1HahpVak+32YHan4LmgLPE"

    .line 4
    .line 5
    const-string v2, "q6oLc2ULDKRAR1VDdX5lO9/kb0NHjx7PMACMr/7cZL8="

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, Lcom/google/android/gms/internal/ads/X4;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    :try_start_0
    new-instance v1, Lcom/google/android/gms/internal/ads/N4;

    .line 16
    .line 17
    const/4 v2, 0x1

    .line 18
    new-array v2, v2, [Ljava/lang/Object;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    aput-object p1, v2, v3

    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    invoke-virtual {v0, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Ljava/lang/String;

    .line 29
    .line 30
    invoke-direct {v1, p1}, Lcom/google/android/gms/internal/ads/N4;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, v1, Lcom/google/android/gms/internal/ads/N4;->d:Ljava/lang/Long;

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 36
    .line 37
    .line 38
    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    return-wide v0

    .line 40
    :catch_0
    move-exception p1

    .line 41
    goto :goto_0

    .line 42
    :catch_1
    move-exception p1

    .line 43
    :goto_0
    new-instance v0, Lcom/google/android/gms/internal/ads/T4;

    .line 44
    .line 45
    invoke-direct {v0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    throw v0

    .line 49
    :cond_0
    new-instance p1, Lcom/google/android/gms/internal/ads/T4;

    .line 50
    .line 51
    invoke-direct {p1}, Ljava/lang/Exception;-><init>()V

    .line 52
    .line 53
    .line 54
    throw p1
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

.method public final j(Landroid/content/Context;Landroid/view/View;Landroid/app/Activity;)Lcom/google/android/gms/internal/ads/g4;
    .locals 10

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/ads/K4;->N:Lcom/google/android/gms/internal/ads/d5;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v1, v0, Lcom/google/android/gms/internal/ads/d5;->d:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    iput-wide v1, v0, Lcom/google/android/gms/internal/ads/d5;->b:J

    .line 14
    .line 15
    :cond_0
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->s2:Lcom/google/android/gms/internal/ads/r7;

    .line 16
    .line 17
    sget-object v1, LB1/r;->d:LB1/r;

    .line 18
    .line 19
    iget-object v1, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/lang/Boolean;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    sget-object v0, Lcom/google/android/gms/internal/ads/K4;->O:Lcom/google/android/gms/internal/ads/w;

    .line 34
    .line 35
    iget-wide v1, v0, Lcom/google/android/gms/internal/ads/w;->g:J

    .line 36
    .line 37
    iput-wide v1, v0, Lcom/google/android/gms/internal/ads/w;->h:J

    .line 38
    .line 39
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 40
    .line 41
    .line 42
    move-result-wide v1

    .line 43
    iput-wide v1, v0, Lcom/google/android/gms/internal/ads/w;->g:J

    .line 44
    .line 45
    :cond_1
    invoke-static {}, Lcom/google/android/gms/internal/ads/q4;->X()Lcom/google/android/gms/internal/ads/g4;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/K4;->F:Ljava/lang/String;

    .line 50
    .line 51
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-nez v1, :cond_2

    .line 56
    .line 57
    invoke-virtual {v5}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 58
    .line 59
    .line 60
    iget-object v1, v5, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 61
    .line 62
    check-cast v1, Lcom/google/android/gms/internal/ads/q4;

    .line 63
    .line 64
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/ads/q4;->x0(Lcom/google/android/gms/internal/ads/q4;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    :cond_2
    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/K4;->E:Z

    .line 68
    .line 69
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/ads/K4;->n(Landroid/content/Context;Z)Lcom/google/android/gms/internal/ads/X4;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    const/4 v8, 0x1

    .line 74
    move-object v3, p0

    .line 75
    move-object v9, p1

    .line 76
    move-object v6, p2

    .line 77
    move-object v7, p3

    .line 78
    invoke-virtual/range {v3 .. v9}, Lcom/google/android/gms/internal/ads/K4;->s(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;Landroid/view/View;Landroid/app/Activity;ZLandroid/content/Context;)V

    .line 79
    .line 80
    .line 81
    return-object v5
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

.method public final k(Landroid/content/Context;)Lcom/google/android/gms/internal/ads/g4;
    .locals 11

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/ads/K4;->N:Lcom/google/android/gms/internal/ads/d5;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v1, v0, Lcom/google/android/gms/internal/ads/d5;->d:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    iput-wide v1, v0, Lcom/google/android/gms/internal/ads/d5;->b:J

    .line 14
    .line 15
    :cond_0
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->s2:Lcom/google/android/gms/internal/ads/r7;

    .line 16
    .line 17
    sget-object v1, LB1/r;->d:LB1/r;

    .line 18
    .line 19
    iget-object v1, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/lang/Boolean;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    sget-object v0, Lcom/google/android/gms/internal/ads/K4;->O:Lcom/google/android/gms/internal/ads/w;

    .line 34
    .line 35
    iget-wide v1, v0, Lcom/google/android/gms/internal/ads/w;->a:J

    .line 36
    .line 37
    iput-wide v1, v0, Lcom/google/android/gms/internal/ads/w;->b:J

    .line 38
    .line 39
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 40
    .line 41
    .line 42
    move-result-wide v1

    .line 43
    iput-wide v1, v0, Lcom/google/android/gms/internal/ads/w;->a:J

    .line 44
    .line 45
    :cond_1
    invoke-static {}, Lcom/google/android/gms/internal/ads/q4;->X()Lcom/google/android/gms/internal/ads/g4;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/K4;->F:Ljava/lang/String;

    .line 50
    .line 51
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-nez v1, :cond_2

    .line 56
    .line 57
    invoke-virtual {v7}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 58
    .line 59
    .line 60
    iget-object v1, v7, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 61
    .line 62
    check-cast v1, Lcom/google/android/gms/internal/ads/q4;

    .line 63
    .line 64
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/ads/q4;->x0(Lcom/google/android/gms/internal/ads/q4;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    :cond_2
    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/K4;->E:Z

    .line 68
    .line 69
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/ads/K4;->n(Landroid/content/Context;Z)Lcom/google/android/gms/internal/ads/X4;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    iget-object v1, v4, Lcom/google/android/gms/internal/ads/X4;->b:Ljava/util/concurrent/ExecutorService;

    .line 74
    .line 75
    if-eqz v1, :cond_4

    .line 76
    .line 77
    if-nez v0, :cond_3

    .line 78
    .line 79
    invoke-static {v4, p1, v7}, Lcom/google/android/gms/internal/ads/K4;->r(Lcom/google/android/gms/internal/ads/X4;Landroid/content/Context;Lcom/google/android/gms/internal/ads/g4;)Ljava/util/ArrayList;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    goto :goto_0

    .line 84
    :cond_3
    invoke-virtual {v4}, Lcom/google/android/gms/internal/ads/X4;->a()I

    .line 85
    .line 86
    .line 87
    move-result v8

    .line 88
    new-instance v0, Ljava/util/ArrayList;

    .line 89
    .line 90
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 91
    .line 92
    .line 93
    invoke-static {v4, p1, v7}, Lcom/google/android/gms/internal/ads/K4;->r(Lcom/google/android/gms/internal/ads/X4;Landroid/content/Context;Lcom/google/android/gms/internal/ads/g4;)Ljava/util/ArrayList;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 98
    .line 99
    .line 100
    new-instance v3, Lcom/google/android/gms/internal/ads/h5;

    .line 101
    .line 102
    const-string v6, "oPDFFWKd1EuWWR8iem/Fb2LK/5grpy+LhaDBlMcgIHs="

    .line 103
    .line 104
    const/16 v9, 0x18

    .line 105
    .line 106
    const-string v5, "FLgp79R6LGLnWDio6G1XBjsjORgKSjLkdakyn5bigQludVyQtVZMhDAlppvakfKf"

    .line 107
    .line 108
    const/4 v10, 0x7

    .line 109
    invoke-direct/range {v3 .. v10}, Lcom/google/android/gms/internal/ads/h5;-><init>(Lcom/google/android/gms/internal/ads/X4;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/gms/internal/ads/g4;III)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-object p1, v0

    .line 116
    :goto_0
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/K4;->u(Ljava/util/List;)V

    .line 117
    .line 118
    .line 119
    :cond_4
    return-object v7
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

.method public final l(Landroid/content/Context;Landroid/view/View;Landroid/app/Activity;)Lcom/google/android/gms/internal/ads/g4;
    .locals 8

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/ads/K4;->N:Lcom/google/android/gms/internal/ads/d5;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v1, v0, Lcom/google/android/gms/internal/ads/d5;->d:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    iput-wide v1, v0, Lcom/google/android/gms/internal/ads/d5;->b:J

    .line 14
    .line 15
    :cond_0
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->s2:Lcom/google/android/gms/internal/ads/r7;

    .line 16
    .line 17
    sget-object v1, LB1/r;->d:LB1/r;

    .line 18
    .line 19
    iget-object v1, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/lang/Boolean;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    sget-object v0, Lcom/google/android/gms/internal/ads/K4;->O:Lcom/google/android/gms/internal/ads/w;

    .line 34
    .line 35
    invoke-virtual {v0, p1, p2}, Lcom/google/android/gms/internal/ads/w;->b(Landroid/content/Context;Landroid/view/View;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    invoke-static {}, Lcom/google/android/gms/internal/ads/q4;->X()Lcom/google/android/gms/internal/ads/g4;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 43
    .line 44
    .line 45
    iget-object v0, v3, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 46
    .line 47
    check-cast v0, Lcom/google/android/gms/internal/ads/q4;

    .line 48
    .line 49
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/K4;->F:Ljava/lang/String;

    .line 50
    .line 51
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/ads/q4;->x0(Lcom/google/android/gms/internal/ads/q4;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/K4;->E:Z

    .line 55
    .line 56
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/ads/K4;->n(Landroid/content/Context;Z)Lcom/google/android/gms/internal/ads/X4;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    const/4 v6, 0x0

    .line 61
    move-object v1, p0

    .line 62
    move-object v7, p1

    .line 63
    move-object v4, p2

    .line 64
    move-object v5, p3

    .line 65
    invoke-virtual/range {v1 .. v7}, Lcom/google/android/gms/internal/ads/K4;->s(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;Landroid/view/View;Landroid/app/Activity;ZLandroid/content/Context;)V

    .line 66
    .line 67
    .line 68
    return-object v3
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

.method public final m(Landroid/view/MotionEvent;)Lcom/google/android/gms/internal/ads/Y4;
    .locals 5

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/ads/K4;->I:Lcom/google/android/gms/internal/ads/X4;

    .line 2
    .line 3
    const-string v1, "gYgEHbtWs2qrOou4Pi9x8/evNQKl7xufkAwk8FBwpKpll2nmAbj5wvKo77J2SETY"

    .line 4
    .line 5
    const-string v2, "/hRWEzoUI9HOo/QM2sB1bqBByMO5aBMH0t/CqMPWarY="

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, Lcom/google/android/gms/internal/ads/X4;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    :try_start_0
    new-instance v1, Lcom/google/android/gms/internal/ads/Y4;

    .line 16
    .line 17
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/K4;->C:Landroid/util/DisplayMetrics;

    .line 18
    .line 19
    const/4 v3, 0x2

    .line 20
    new-array v3, v3, [Ljava/lang/Object;

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    aput-object p1, v3, v4

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    aput-object v2, v3, p1

    .line 27
    .line 28
    const/4 p1, 0x0

    .line 29
    invoke-virtual {v0, p1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Ljava/lang/String;

    .line 34
    .line 35
    invoke-direct {v1, p1}, Lcom/google/android/gms/internal/ads/Y4;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    .line 37
    .line 38
    return-object v1

    .line 39
    :catch_0
    move-exception p1

    .line 40
    goto :goto_0

    .line 41
    :catch_1
    move-exception p1

    .line 42
    :goto_0
    new-instance v0, Lcom/google/android/gms/internal/ads/T4;

    .line 43
    .line 44
    invoke-direct {v0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    throw v0

    .line 48
    :cond_0
    new-instance p1, Lcom/google/android/gms/internal/ads/T4;

    .line 49
    .line 50
    invoke-direct {p1}, Ljava/lang/Exception;-><init>()V

    .line 51
    .line 52
    .line 53
    throw p1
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

.method public final o()V
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->q:J

    .line 4
    .line 5
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->m:J

    .line 6
    .line 7
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->n:J

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->o:J

    .line 10
    .line 11
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->p:J

    .line 12
    .line 13
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->r:J

    .line 14
    .line 15
    iput-wide v0, p0, Lcom/google/android/gms/internal/ads/K4;->s:J

    .line 16
    .line 17
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/K4;->l:Ljava/util/LinkedList;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Landroid/view/MotionEvent;

    .line 40
    .line 41
    invoke-virtual {v2}, Landroid/view/MotionEvent;->recycle()V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    invoke-virtual {v0}, Ljava/util/LinkedList;->clear()V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/K4;->k:Landroid/view/MotionEvent;

    .line 50
    .line 51
    if-eqz v0, :cond_2

    .line 52
    .line 53
    invoke-virtual {v0}, Landroid/view/MotionEvent;->recycle()V

    .line 54
    .line 55
    .line 56
    :cond_2
    :goto_1
    const/4 v0, 0x0

    .line 57
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/K4;->k:Landroid/view/MotionEvent;

    .line 58
    .line 59
    return-void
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

.method public final q(Landroid/content/Context;Ljava/lang/String;ILandroid/view/View;Landroid/app/Activity;)Ljava/lang/String;
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    move-object/from16 v4, p5

    .line 10
    .line 11
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 12
    .line 13
    .line 14
    move-result-wide v5

    .line 15
    sget-object v7, Lcom/google/android/gms/internal/ads/u7;->m2:Lcom/google/android/gms/internal/ads/r7;

    .line 16
    .line 17
    sget-object v8, LB1/r;->d:LB1/r;

    .line 18
    .line 19
    iget-object v8, v8, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 20
    .line 21
    invoke-virtual {v8, v7}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v7

    .line 25
    check-cast v7, Ljava/lang/Boolean;

    .line 26
    .line 27
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 28
    .line 29
    .line 30
    move-result v7

    .line 31
    const/4 v8, 0x0

    .line 32
    if-eqz v7, :cond_1

    .line 33
    .line 34
    sget-object v9, Lcom/google/android/gms/internal/ads/K4;->I:Lcom/google/android/gms/internal/ads/X4;

    .line 35
    .line 36
    if-eqz v9, :cond_0

    .line 37
    .line 38
    sget-object v9, Lcom/google/android/gms/internal/ads/K4;->I:Lcom/google/android/gms/internal/ads/X4;

    .line 39
    .line 40
    iget-object v9, v9, Lcom/google/android/gms/internal/ads/X4;->l:Lcom/google/android/gms/internal/ads/I4;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move-object v9, v8

    .line 44
    :goto_0
    const-string v10, "be"

    .line 45
    .line 46
    move-object v11, v9

    .line 47
    move-object/from16 v16, v10

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    move-object v11, v8

    .line 51
    move-object/from16 v16, v11

    .line 52
    .line 53
    :goto_1
    const/4 v9, 0x1

    .line 54
    const/4 v10, 0x2

    .line 55
    const/4 v12, 0x3

    .line 56
    if-ne v2, v12, :cond_2

    .line 57
    .line 58
    :try_start_0
    invoke-virtual {v1, v0, v3, v4}, Lcom/google/android/gms/internal/ads/K4;->j(Landroid/content/Context;Landroid/view/View;Landroid/app/Activity;)Lcom/google/android/gms/internal/ads/g4;

    .line 59
    .line 60
    .line 61
    move-result-object v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 62
    :try_start_1
    iput-boolean v9, v1, Lcom/google/android/gms/internal/ads/K4;->A:Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 63
    .line 64
    const/16 v0, 0x3ea

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :catch_0
    move-exception v0

    .line 68
    move-object/from16 v17, v0

    .line 69
    .line 70
    const/4 v4, 0x3

    .line 71
    goto :goto_5

    .line 72
    :catch_1
    move-exception v0

    .line 73
    const/4 v4, 0x3

    .line 74
    goto :goto_4

    .line 75
    :cond_2
    if-ne v2, v10, :cond_3

    .line 76
    .line 77
    :try_start_2
    invoke-virtual {v1, v0, v3, v4}, Lcom/google/android/gms/internal/ads/K4;->l(Landroid/content/Context;Landroid/view/View;Landroid/app/Activity;)Lcom/google/android/gms/internal/ads/g4;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    const/16 v0, 0x3f0

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_3
    invoke-virtual/range {p0 .. p1}, Lcom/google/android/gms/internal/ads/K4;->k(Landroid/content/Context;)Lcom/google/android/gms/internal/ads/g4;

    .line 85
    .line 86
    .line 87
    move-result-object v3
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 88
    const/16 v0, 0x3e8

    .line 89
    .line 90
    :goto_2
    if-eqz v7, :cond_4

    .line 91
    .line 92
    if-eqz v11, :cond_4

    .line 93
    .line 94
    :try_start_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 95
    .line 96
    .line 97
    move-result-wide v13
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 98
    sub-long/2addr v13, v5

    .line 99
    move-wide v14, v13

    .line 100
    const/4 v13, -0x1

    .line 101
    const/16 v17, 0x0

    .line 102
    .line 103
    move v12, v0

    .line 104
    const/4 v4, 0x3

    .line 105
    :try_start_4
    invoke-virtual/range {v11 .. v17}, Lcom/google/android/gms/internal/ads/I4;->a(IIJLjava/lang/String;Ljava/lang/Exception;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    .line 106
    .line 107
    .line 108
    goto :goto_7

    .line 109
    :catch_2
    move-exception v0

    .line 110
    goto :goto_3

    .line 111
    :catch_3
    move-exception v0

    .line 112
    const/4 v4, 0x3

    .line 113
    :goto_3
    move-object/from16 v17, v0

    .line 114
    .line 115
    goto :goto_5

    .line 116
    :cond_4
    const/4 v4, 0x3

    .line 117
    goto :goto_7

    .line 118
    :goto_4
    move-object/from16 v17, v0

    .line 119
    .line 120
    move-object v3, v8

    .line 121
    :goto_5
    if-eqz v7, :cond_7

    .line 122
    .line 123
    if-eqz v11, :cond_7

    .line 124
    .line 125
    if-ne v2, v4, :cond_5

    .line 126
    .line 127
    const/16 v0, 0x3eb

    .line 128
    .line 129
    const/16 v12, 0x3eb

    .line 130
    .line 131
    goto :goto_6

    .line 132
    :cond_5
    if-ne v2, v10, :cond_6

    .line 133
    .line 134
    const/16 v0, 0x3f1

    .line 135
    .line 136
    const/16 v12, 0x3f1

    .line 137
    .line 138
    goto :goto_6

    .line 139
    :cond_6
    const/16 v0, 0x3e9

    .line 140
    .line 141
    const/4 v2, 0x1

    .line 142
    const/16 v12, 0x3e9

    .line 143
    .line 144
    :goto_6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 145
    .line 146
    .line 147
    move-result-wide v13

    .line 148
    sub-long/2addr v13, v5

    .line 149
    move-wide v14, v13

    .line 150
    const/4 v13, -0x1

    .line 151
    invoke-virtual/range {v11 .. v17}, Lcom/google/android/gms/internal/ads/I4;->a(IIJLjava/lang/String;Ljava/lang/Exception;)V

    .line 152
    .line 153
    .line 154
    :cond_7
    :goto_7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 155
    .line 156
    .line 157
    move-result-wide v5

    .line 158
    if-eqz v3, :cond_b

    .line 159
    .line 160
    :try_start_5
    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    check-cast v0, Lcom/google/android/gms/internal/ads/q4;

    .line 165
    .line 166
    invoke-virtual {v0, v8}, Lcom/google/android/gms/internal/ads/JA;->a(Lcom/google/android/gms/internal/ads/qB;)I

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    if-nez v0, :cond_8

    .line 171
    .line 172
    goto :goto_9

    .line 173
    :cond_8
    invoke-virtual {v3}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    check-cast v0, Lcom/google/android/gms/internal/ads/q4;

    .line 178
    .line 179
    sget-boolean v3, Lcom/google/android/gms/internal/ads/B4;->a:Z

    .line 180
    .line 181
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/lA;->d()[B

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    move-object/from16 v3, p2

    .line 186
    .line 187
    invoke-static {v3, v0}, Lcom/google/android/gms/internal/ads/B4;->a(Ljava/lang/String;[B)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    if-eqz v7, :cond_e

    .line 192
    .line 193
    if-eqz v11, :cond_e

    .line 194
    .line 195
    if-ne v2, v4, :cond_9

    .line 196
    .line 197
    const/16 v3, 0x3ee

    .line 198
    .line 199
    const/16 v12, 0x3ee

    .line 200
    .line 201
    goto :goto_8

    .line 202
    :cond_9
    if-ne v2, v10, :cond_a

    .line 203
    .line 204
    const/16 v3, 0x3f2

    .line 205
    .line 206
    const/16 v12, 0x3f2

    .line 207
    .line 208
    goto :goto_8

    .line 209
    :cond_a
    const/16 v3, 0x3ec

    .line 210
    .line 211
    const/16 v12, 0x3ec

    .line 212
    .line 213
    :goto_8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 214
    .line 215
    .line 216
    move-result-wide v8

    .line 217
    sub-long v14, v8, v5

    .line 218
    .line 219
    const/4 v13, -0x1

    .line 220
    const/16 v17, 0x0

    .line 221
    .line 222
    invoke-virtual/range {v11 .. v17}, Lcom/google/android/gms/internal/ads/I4;->a(IIJLjava/lang/String;Ljava/lang/Exception;)V

    .line 223
    .line 224
    .line 225
    goto :goto_c

    .line 226
    :catch_4
    move-exception v0

    .line 227
    move-object/from16 v17, v0

    .line 228
    .line 229
    goto :goto_a

    .line 230
    :cond_b
    :goto_9
    const/4 v0, 0x5

    .line 231
    invoke-static {v0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v0
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_4

    .line 235
    goto :goto_c

    .line 236
    :goto_a
    const/4 v0, 0x7

    .line 237
    invoke-static {v0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    if-eqz v7, :cond_e

    .line 242
    .line 243
    if-eqz v11, :cond_e

    .line 244
    .line 245
    if-ne v2, v4, :cond_c

    .line 246
    .line 247
    const/16 v2, 0x3ef

    .line 248
    .line 249
    const/16 v12, 0x3ef

    .line 250
    .line 251
    goto :goto_b

    .line 252
    :cond_c
    if-ne v2, v10, :cond_d

    .line 253
    .line 254
    const/16 v2, 0x3f3

    .line 255
    .line 256
    const/16 v12, 0x3f3

    .line 257
    .line 258
    goto :goto_b

    .line 259
    :cond_d
    const/16 v2, 0x3ed

    .line 260
    .line 261
    const/16 v12, 0x3ed

    .line 262
    .line 263
    :goto_b
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 264
    .line 265
    .line 266
    move-result-wide v2

    .line 267
    sub-long v14, v2, v5

    .line 268
    .line 269
    const/4 v13, -0x1

    .line 270
    invoke-virtual/range {v11 .. v17}, Lcom/google/android/gms/internal/ads/I4;->a(IIJLjava/lang/String;Ljava/lang/Exception;)V

    .line 271
    .line 272
    .line 273
    :cond_e
    :goto_c
    return-object v0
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
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
.end method

.method public final s(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;Landroid/view/View;Landroid/app/Activity;ZLandroid/content/Context;)V
    .locals 13

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v6, 0x1

    .line 3
    const/4 v7, 0x0

    .line 4
    iget-boolean v1, p1, Lcom/google/android/gms/internal/ads/X4;->p:Z

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 12
    .line 13
    check-cast v0, Lcom/google/android/gms/internal/ads/q4;

    .line 14
    .line 15
    const-wide/16 v3, 0x4000

    .line 16
    .line 17
    invoke-static {v0, v3, v4}, Lcom/google/android/gms/internal/ads/q4;->H0(Lcom/google/android/gms/internal/ads/q4;J)V

    .line 18
    .line 19
    .line 20
    new-instance v0, Lcom/google/android/gms/internal/ads/j5;

    .line 21
    .line 22
    invoke-direct {v0, v7, p1, p2}, Lcom/google/android/gms/internal/ads/j5;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    new-array p1, v6, [Ljava/util/concurrent/Callable;

    .line 26
    .line 27
    aput-object v0, p1, v7

    .line 28
    .line 29
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    goto/16 :goto_a

    .line 34
    .line 35
    :cond_0
    monitor-enter p0

    .line 36
    :try_start_0
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/K4;->k:Landroid/view/MotionEvent;

    .line 37
    .line 38
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/K4;->C:Landroid/util/DisplayMetrics;

    .line 39
    .line 40
    invoke-static {p1, v1, v3}, Lcom/google/android/gms/internal/ads/K4;->p(Lcom/google/android/gms/internal/ads/X4;Landroid/view/MotionEvent;Landroid/util/DisplayMetrics;)Lcom/google/android/gms/internal/ads/Y4;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iget-object v3, v1, Lcom/google/android/gms/internal/ads/Y4;->c:Ljava/lang/Long;

    .line 45
    .line 46
    if-eqz v3, :cond_1

    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 49
    .line 50
    .line 51
    move-result-wide v3

    .line 52
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 53
    .line 54
    .line 55
    iget-object v5, p2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 56
    .line 57
    check-cast v5, Lcom/google/android/gms/internal/ads/q4;

    .line 58
    .line 59
    invoke-static {v5, v3, v4}, Lcom/google/android/gms/internal/ads/q4;->D0(Lcom/google/android/gms/internal/ads/q4;J)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :catchall_0
    move-exception v0

    .line 64
    move-object p1, v0

    .line 65
    goto/16 :goto_b

    .line 66
    .line 67
    :cond_1
    :goto_0
    iget-object v3, v1, Lcom/google/android/gms/internal/ads/Y4;->d:Ljava/lang/Long;

    .line 68
    .line 69
    if-eqz v3, :cond_2

    .line 70
    .line 71
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 72
    .line 73
    .line 74
    move-result-wide v3

    .line 75
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 76
    .line 77
    .line 78
    iget-object v5, p2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 79
    .line 80
    check-cast v5, Lcom/google/android/gms/internal/ads/q4;

    .line 81
    .line 82
    invoke-static {v5, v3, v4}, Lcom/google/android/gms/internal/ads/q4;->E0(Lcom/google/android/gms/internal/ads/q4;J)V

    .line 83
    .line 84
    .line 85
    :cond_2
    iget-object v3, v1, Lcom/google/android/gms/internal/ads/Y4;->e:Ljava/lang/Long;

    .line 86
    .line 87
    if-eqz v3, :cond_3

    .line 88
    .line 89
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 90
    .line 91
    .line 92
    move-result-wide v3

    .line 93
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 94
    .line 95
    .line 96
    iget-object v5, p2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 97
    .line 98
    check-cast v5, Lcom/google/android/gms/internal/ads/q4;

    .line 99
    .line 100
    invoke-static {v5, v3, v4}, Lcom/google/android/gms/internal/ads/q4;->F0(Lcom/google/android/gms/internal/ads/q4;J)V

    .line 101
    .line 102
    .line 103
    :cond_3
    iget-boolean v3, p0, Lcom/google/android/gms/internal/ads/K4;->B:Z

    .line 104
    .line 105
    if-eqz v3, :cond_5

    .line 106
    .line 107
    iget-object v3, v1, Lcom/google/android/gms/internal/ads/Y4;->f:Ljava/lang/Long;

    .line 108
    .line 109
    if-eqz v3, :cond_4

    .line 110
    .line 111
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 112
    .line 113
    .line 114
    move-result-wide v3

    .line 115
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 116
    .line 117
    .line 118
    iget-object v5, p2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 119
    .line 120
    check-cast v5, Lcom/google/android/gms/internal/ads/q4;

    .line 121
    .line 122
    invoke-static {v5, v3, v4}, Lcom/google/android/gms/internal/ads/q4;->A(Lcom/google/android/gms/internal/ads/q4;J)V

    .line 123
    .line 124
    .line 125
    :cond_4
    iget-object v1, v1, Lcom/google/android/gms/internal/ads/Y4;->g:Ljava/lang/Long;

    .line 126
    .line 127
    if-eqz v1, :cond_5

    .line 128
    .line 129
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 130
    .line 131
    .line 132
    move-result-wide v3

    .line 133
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 134
    .line 135
    .line 136
    iget-object v1, p2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 137
    .line 138
    check-cast v1, Lcom/google/android/gms/internal/ads/q4;

    .line 139
    .line 140
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/internal/ads/q4;->B(Lcom/google/android/gms/internal/ads/q4;J)V
    :try_end_0
    .catch Lcom/google/android/gms/internal/ads/T4; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 141
    .line 142
    .line 143
    :catch_0
    :cond_5
    :try_start_1
    invoke-static {}, Lcom/google/android/gms/internal/ads/n4;->x()Lcom/google/android/gms/internal/ads/m4;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    iget-wide v3, p0, Lcom/google/android/gms/internal/ads/K4;->m:J

    .line 148
    .line 149
    const/4 v5, 0x0

    .line 150
    const-wide/16 v8, 0x0

    .line 151
    .line 152
    cmp-long v10, v3, v8

    .line 153
    .line 154
    if-lez v10, :cond_8

    .line 155
    .line 156
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/K4;->C:Landroid/util/DisplayMetrics;

    .line 157
    .line 158
    sget-object v4, Lcom/google/android/gms/internal/ads/Z4;->a:[C

    .line 159
    .line 160
    if-eqz v3, :cond_6

    .line 161
    .line 162
    iget v4, v3, Landroid/util/DisplayMetrics;->density:F

    .line 163
    .line 164
    cmpl-float v4, v4, v5

    .line 165
    .line 166
    if-eqz v4, :cond_6

    .line 167
    .line 168
    const/4 v4, 0x1

    .line 169
    goto :goto_1

    .line 170
    :cond_6
    const/4 v4, 0x0

    .line 171
    :goto_1
    if-eqz v4, :cond_8

    .line 172
    .line 173
    iget-wide v10, p0, Lcom/google/android/gms/internal/ads/K4;->t:D

    .line 174
    .line 175
    invoke-static {v10, v11, v3}, Lcom/google/android/gms/internal/ads/Z4;->a(DLandroid/util/DisplayMetrics;)J

    .line 176
    .line 177
    .line 178
    move-result-wide v3

    .line 179
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 180
    .line 181
    .line 182
    iget-object v10, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 183
    .line 184
    check-cast v10, Lcom/google/android/gms/internal/ads/n4;

    .line 185
    .line 186
    invoke-static {v10, v3, v4}, Lcom/google/android/gms/internal/ads/n4;->J(Lcom/google/android/gms/internal/ads/n4;J)V

    .line 187
    .line 188
    .line 189
    iget v3, p0, Lcom/google/android/gms/internal/ads/K4;->y:F

    .line 190
    .line 191
    iget v4, p0, Lcom/google/android/gms/internal/ads/K4;->w:F

    .line 192
    .line 193
    sub-float/2addr v3, v4

    .line 194
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/K4;->C:Landroid/util/DisplayMetrics;

    .line 195
    .line 196
    float-to-double v10, v3

    .line 197
    invoke-static {v10, v11, v4}, Lcom/google/android/gms/internal/ads/Z4;->a(DLandroid/util/DisplayMetrics;)J

    .line 198
    .line 199
    .line 200
    move-result-wide v3

    .line 201
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 202
    .line 203
    .line 204
    iget-object v10, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 205
    .line 206
    check-cast v10, Lcom/google/android/gms/internal/ads/n4;

    .line 207
    .line 208
    invoke-static {v10, v3, v4}, Lcom/google/android/gms/internal/ads/n4;->K(Lcom/google/android/gms/internal/ads/n4;J)V

    .line 209
    .line 210
    .line 211
    iget v3, p0, Lcom/google/android/gms/internal/ads/K4;->z:F

    .line 212
    .line 213
    iget v4, p0, Lcom/google/android/gms/internal/ads/K4;->x:F

    .line 214
    .line 215
    sub-float/2addr v3, v4

    .line 216
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/K4;->C:Landroid/util/DisplayMetrics;

    .line 217
    .line 218
    float-to-double v10, v3

    .line 219
    invoke-static {v10, v11, v4}, Lcom/google/android/gms/internal/ads/Z4;->a(DLandroid/util/DisplayMetrics;)J

    .line 220
    .line 221
    .line 222
    move-result-wide v3

    .line 223
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 224
    .line 225
    .line 226
    iget-object v10, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 227
    .line 228
    check-cast v10, Lcom/google/android/gms/internal/ads/n4;

    .line 229
    .line 230
    invoke-static {v10, v3, v4}, Lcom/google/android/gms/internal/ads/n4;->L(Lcom/google/android/gms/internal/ads/n4;J)V

    .line 231
    .line 232
    .line 233
    iget v3, p0, Lcom/google/android/gms/internal/ads/K4;->w:F

    .line 234
    .line 235
    float-to-double v3, v3

    .line 236
    iget-object v10, p0, Lcom/google/android/gms/internal/ads/K4;->C:Landroid/util/DisplayMetrics;

    .line 237
    .line 238
    invoke-static {v3, v4, v10}, Lcom/google/android/gms/internal/ads/Z4;->a(DLandroid/util/DisplayMetrics;)J

    .line 239
    .line 240
    .line 241
    move-result-wide v3

    .line 242
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 243
    .line 244
    .line 245
    iget-object v10, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 246
    .line 247
    check-cast v10, Lcom/google/android/gms/internal/ads/n4;

    .line 248
    .line 249
    invoke-static {v10, v3, v4}, Lcom/google/android/gms/internal/ads/n4;->O(Lcom/google/android/gms/internal/ads/n4;J)V

    .line 250
    .line 251
    .line 252
    iget v3, p0, Lcom/google/android/gms/internal/ads/K4;->x:F

    .line 253
    .line 254
    float-to-double v3, v3

    .line 255
    iget-object v10, p0, Lcom/google/android/gms/internal/ads/K4;->C:Landroid/util/DisplayMetrics;

    .line 256
    .line 257
    invoke-static {v3, v4, v10}, Lcom/google/android/gms/internal/ads/Z4;->a(DLandroid/util/DisplayMetrics;)J

    .line 258
    .line 259
    .line 260
    move-result-wide v3

    .line 261
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 262
    .line 263
    .line 264
    iget-object v10, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 265
    .line 266
    check-cast v10, Lcom/google/android/gms/internal/ads/n4;

    .line 267
    .line 268
    invoke-static {v10, v3, v4}, Lcom/google/android/gms/internal/ads/n4;->P(Lcom/google/android/gms/internal/ads/n4;J)V

    .line 269
    .line 270
    .line 271
    iget-boolean v3, p0, Lcom/google/android/gms/internal/ads/K4;->B:Z

    .line 272
    .line 273
    if-eqz v3, :cond_8

    .line 274
    .line 275
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/K4;->k:Landroid/view/MotionEvent;

    .line 276
    .line 277
    if-eqz v3, :cond_8

    .line 278
    .line 279
    iget v4, p0, Lcom/google/android/gms/internal/ads/K4;->w:F

    .line 280
    .line 281
    iget v10, p0, Lcom/google/android/gms/internal/ads/K4;->y:F

    .line 282
    .line 283
    sub-float/2addr v4, v10

    .line 284
    invoke-virtual {v3}, Landroid/view/MotionEvent;->getRawX()F

    .line 285
    .line 286
    .line 287
    move-result v3

    .line 288
    add-float/2addr v4, v3

    .line 289
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/K4;->k:Landroid/view/MotionEvent;

    .line 290
    .line 291
    invoke-virtual {v3}, Landroid/view/MotionEvent;->getX()F

    .line 292
    .line 293
    .line 294
    move-result v3

    .line 295
    sub-float/2addr v4, v3

    .line 296
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/K4;->C:Landroid/util/DisplayMetrics;

    .line 297
    .line 298
    float-to-double v10, v4

    .line 299
    invoke-static {v10, v11, v3}, Lcom/google/android/gms/internal/ads/Z4;->a(DLandroid/util/DisplayMetrics;)J

    .line 300
    .line 301
    .line 302
    move-result-wide v3

    .line 303
    cmp-long v10, v3, v8

    .line 304
    .line 305
    if-eqz v10, :cond_7

    .line 306
    .line 307
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 308
    .line 309
    .line 310
    iget-object v10, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 311
    .line 312
    check-cast v10, Lcom/google/android/gms/internal/ads/n4;

    .line 313
    .line 314
    invoke-static {v10, v3, v4}, Lcom/google/android/gms/internal/ads/n4;->M(Lcom/google/android/gms/internal/ads/n4;J)V

    .line 315
    .line 316
    .line 317
    :cond_7
    iget v3, p0, Lcom/google/android/gms/internal/ads/K4;->x:F

    .line 318
    .line 319
    iget v4, p0, Lcom/google/android/gms/internal/ads/K4;->z:F

    .line 320
    .line 321
    sub-float/2addr v3, v4

    .line 322
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/K4;->k:Landroid/view/MotionEvent;

    .line 323
    .line 324
    invoke-virtual {v4}, Landroid/view/MotionEvent;->getRawY()F

    .line 325
    .line 326
    .line 327
    move-result v4

    .line 328
    add-float/2addr v3, v4

    .line 329
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/K4;->k:Landroid/view/MotionEvent;

    .line 330
    .line 331
    invoke-virtual {v4}, Landroid/view/MotionEvent;->getY()F

    .line 332
    .line 333
    .line 334
    move-result v4

    .line 335
    sub-float/2addr v3, v4

    .line 336
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/K4;->C:Landroid/util/DisplayMetrics;

    .line 337
    .line 338
    float-to-double v10, v3

    .line 339
    invoke-static {v10, v11, v4}, Lcom/google/android/gms/internal/ads/Z4;->a(DLandroid/util/DisplayMetrics;)J

    .line 340
    .line 341
    .line 342
    move-result-wide v3

    .line 343
    cmp-long v10, v3, v8

    .line 344
    .line 345
    if-eqz v10, :cond_8

    .line 346
    .line 347
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 348
    .line 349
    .line 350
    iget-object v10, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 351
    .line 352
    check-cast v10, Lcom/google/android/gms/internal/ads/n4;

    .line 353
    .line 354
    invoke-static {v10, v3, v4}, Lcom/google/android/gms/internal/ads/n4;->N(Lcom/google/android/gms/internal/ads/n4;J)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 355
    .line 356
    .line 357
    :cond_8
    :try_start_2
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/K4;->k:Landroid/view/MotionEvent;

    .line 358
    .line 359
    invoke-virtual {p0, v3}, Lcom/google/android/gms/internal/ads/K4;->m(Landroid/view/MotionEvent;)Lcom/google/android/gms/internal/ads/Y4;

    .line 360
    .line 361
    .line 362
    move-result-object v3

    .line 363
    iget-object v4, v3, Lcom/google/android/gms/internal/ads/Y4;->c:Ljava/lang/Long;

    .line 364
    .line 365
    if-eqz v4, :cond_9

    .line 366
    .line 367
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 368
    .line 369
    .line 370
    move-result-wide v10

    .line 371
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 372
    .line 373
    .line 374
    iget-object v4, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 375
    .line 376
    check-cast v4, Lcom/google/android/gms/internal/ads/n4;

    .line 377
    .line 378
    invoke-static {v4, v10, v11}, Lcom/google/android/gms/internal/ads/n4;->y(Lcom/google/android/gms/internal/ads/n4;J)V

    .line 379
    .line 380
    .line 381
    :cond_9
    iget-object v4, v3, Lcom/google/android/gms/internal/ads/Y4;->d:Ljava/lang/Long;

    .line 382
    .line 383
    if-eqz v4, :cond_a

    .line 384
    .line 385
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 386
    .line 387
    .line 388
    move-result-wide v10

    .line 389
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 390
    .line 391
    .line 392
    iget-object v4, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 393
    .line 394
    check-cast v4, Lcom/google/android/gms/internal/ads/n4;

    .line 395
    .line 396
    invoke-static {v4, v10, v11}, Lcom/google/android/gms/internal/ads/n4;->z(Lcom/google/android/gms/internal/ads/n4;J)V

    .line 397
    .line 398
    .line 399
    :cond_a
    iget-object v4, v3, Lcom/google/android/gms/internal/ads/Y4;->e:Ljava/lang/Long;

    .line 400
    .line 401
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 402
    .line 403
    .line 404
    move-result-wide v10

    .line 405
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 406
    .line 407
    .line 408
    iget-object v4, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 409
    .line 410
    check-cast v4, Lcom/google/android/gms/internal/ads/n4;

    .line 411
    .line 412
    invoke-static {v4, v10, v11}, Lcom/google/android/gms/internal/ads/n4;->F(Lcom/google/android/gms/internal/ads/n4;J)V

    .line 413
    .line 414
    .line 415
    iget-boolean v4, p0, Lcom/google/android/gms/internal/ads/K4;->B:Z

    .line 416
    .line 417
    if-eqz v4, :cond_16

    .line 418
    .line 419
    iget-object v4, v3, Lcom/google/android/gms/internal/ads/Y4;->g:Ljava/lang/Long;

    .line 420
    .line 421
    if-eqz v4, :cond_b

    .line 422
    .line 423
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 424
    .line 425
    .line 426
    move-result-wide v10

    .line 427
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 428
    .line 429
    .line 430
    iget-object v4, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 431
    .line 432
    check-cast v4, Lcom/google/android/gms/internal/ads/n4;

    .line 433
    .line 434
    invoke-static {v4, v10, v11}, Lcom/google/android/gms/internal/ads/n4;->A(Lcom/google/android/gms/internal/ads/n4;J)V

    .line 435
    .line 436
    .line 437
    :cond_b
    iget-object v4, v3, Lcom/google/android/gms/internal/ads/Y4;->f:Ljava/lang/Long;

    .line 438
    .line 439
    if-eqz v4, :cond_c

    .line 440
    .line 441
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 442
    .line 443
    .line 444
    move-result-wide v10

    .line 445
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 446
    .line 447
    .line 448
    iget-object v4, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 449
    .line 450
    check-cast v4, Lcom/google/android/gms/internal/ads/n4;

    .line 451
    .line 452
    invoke-static {v4, v10, v11}, Lcom/google/android/gms/internal/ads/n4;->D(Lcom/google/android/gms/internal/ads/n4;J)V

    .line 453
    .line 454
    .line 455
    :cond_c
    iget-object v4, v3, Lcom/google/android/gms/internal/ads/Y4;->h:Ljava/lang/Long;

    .line 456
    .line 457
    if-eqz v4, :cond_e

    .line 458
    .line 459
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 460
    .line 461
    .line 462
    move-result-wide v10

    .line 463
    cmp-long v4, v10, v8

    .line 464
    .line 465
    if-eqz v4, :cond_d

    .line 466
    .line 467
    const/4 v4, 0x2

    .line 468
    goto :goto_2

    .line 469
    :cond_d
    const/4 v4, 0x1

    .line 470
    :goto_2
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 471
    .line 472
    .line 473
    iget-object v10, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 474
    .line 475
    check-cast v10, Lcom/google/android/gms/internal/ads/n4;

    .line 476
    .line 477
    invoke-static {v10, v4}, Lcom/google/android/gms/internal/ads/n4;->Q(Lcom/google/android/gms/internal/ads/n4;I)V

    .line 478
    .line 479
    .line 480
    :cond_e
    iget-wide v10, p0, Lcom/google/android/gms/internal/ads/K4;->n:J

    .line 481
    .line 482
    cmp-long v4, v10, v8

    .line 483
    .line 484
    if-lez v4, :cond_12

    .line 485
    .line 486
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/K4;->C:Landroid/util/DisplayMetrics;

    .line 487
    .line 488
    sget-object v12, Lcom/google/android/gms/internal/ads/Z4;->a:[C

    .line 489
    .line 490
    if-eqz v4, :cond_f

    .line 491
    .line 492
    iget v4, v4, Landroid/util/DisplayMetrics;->density:F

    .line 493
    .line 494
    cmpl-float v4, v4, v5

    .line 495
    .line 496
    if-eqz v4, :cond_f

    .line 497
    .line 498
    const/4 v4, 0x1

    .line 499
    goto :goto_3

    .line 500
    :cond_f
    const/4 v4, 0x0

    .line 501
    :goto_3
    if-eqz v4, :cond_10

    .line 502
    .line 503
    iget-wide v4, p0, Lcom/google/android/gms/internal/ads/K4;->s:J

    .line 504
    .line 505
    long-to-double v4, v4

    .line 506
    long-to-double v10, v10

    .line 507
    div-double/2addr v4, v10

    .line 508
    invoke-static {v4, v5}, Ljava/lang/Math;->round(D)J

    .line 509
    .line 510
    .line 511
    move-result-wide v4

    .line 512
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 513
    .line 514
    .line 515
    move-result-object v4

    .line 516
    goto :goto_4

    .line 517
    :cond_10
    const/4 v4, 0x0

    .line 518
    :goto_4
    if-eqz v4, :cond_11

    .line 519
    .line 520
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 521
    .line 522
    .line 523
    move-result-wide v4

    .line 524
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 525
    .line 526
    .line 527
    iget-object v10, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 528
    .line 529
    check-cast v10, Lcom/google/android/gms/internal/ads/n4;

    .line 530
    .line 531
    invoke-static {v10, v4, v5}, Lcom/google/android/gms/internal/ads/n4;->B(Lcom/google/android/gms/internal/ads/n4;J)V

    .line 532
    .line 533
    .line 534
    goto :goto_5

    .line 535
    :cond_11
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 536
    .line 537
    .line 538
    iget-object v4, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 539
    .line 540
    check-cast v4, Lcom/google/android/gms/internal/ads/n4;

    .line 541
    .line 542
    invoke-static {v4}, Lcom/google/android/gms/internal/ads/n4;->C(Lcom/google/android/gms/internal/ads/n4;)V

    .line 543
    .line 544
    .line 545
    :goto_5
    iget-wide v4, p0, Lcom/google/android/gms/internal/ads/K4;->r:J

    .line 546
    .line 547
    long-to-double v4, v4

    .line 548
    iget-wide v10, p0, Lcom/google/android/gms/internal/ads/K4;->n:J

    .line 549
    .line 550
    long-to-double v10, v10

    .line 551
    div-double/2addr v4, v10

    .line 552
    invoke-static {v4, v5}, Ljava/lang/Math;->round(D)J

    .line 553
    .line 554
    .line 555
    move-result-wide v4

    .line 556
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 557
    .line 558
    .line 559
    iget-object v10, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 560
    .line 561
    check-cast v10, Lcom/google/android/gms/internal/ads/n4;

    .line 562
    .line 563
    invoke-static {v10, v4, v5}, Lcom/google/android/gms/internal/ads/n4;->E(Lcom/google/android/gms/internal/ads/n4;J)V

    .line 564
    .line 565
    .line 566
    :cond_12
    iget-object v4, v3, Lcom/google/android/gms/internal/ads/Y4;->k:Ljava/lang/Long;

    .line 567
    .line 568
    if-eqz v4, :cond_13

    .line 569
    .line 570
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 571
    .line 572
    .line 573
    move-result-wide v4

    .line 574
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 575
    .line 576
    .line 577
    iget-object v10, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 578
    .line 579
    check-cast v10, Lcom/google/android/gms/internal/ads/n4;

    .line 580
    .line 581
    invoke-static {v10, v4, v5}, Lcom/google/android/gms/internal/ads/n4;->H(Lcom/google/android/gms/internal/ads/n4;J)V

    .line 582
    .line 583
    .line 584
    :cond_13
    iget-object v4, v3, Lcom/google/android/gms/internal/ads/Y4;->l:Ljava/lang/Long;

    .line 585
    .line 586
    if-eqz v4, :cond_14

    .line 587
    .line 588
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 589
    .line 590
    .line 591
    move-result-wide v4

    .line 592
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 593
    .line 594
    .line 595
    iget-object v10, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 596
    .line 597
    check-cast v10, Lcom/google/android/gms/internal/ads/n4;

    .line 598
    .line 599
    invoke-static {v10, v4, v5}, Lcom/google/android/gms/internal/ads/n4;->G(Lcom/google/android/gms/internal/ads/n4;J)V

    .line 600
    .line 601
    .line 602
    :cond_14
    iget-object v3, v3, Lcom/google/android/gms/internal/ads/Y4;->m:Ljava/lang/Long;

    .line 603
    .line 604
    if-eqz v3, :cond_16

    .line 605
    .line 606
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 607
    .line 608
    .line 609
    move-result-wide v3

    .line 610
    cmp-long v5, v3, v8

    .line 611
    .line 612
    if-eqz v5, :cond_15

    .line 613
    .line 614
    const/4 v3, 0x2

    .line 615
    goto :goto_6

    .line 616
    :cond_15
    const/4 v3, 0x1

    .line 617
    :goto_6
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 618
    .line 619
    .line 620
    iget-object v4, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 621
    .line 622
    check-cast v4, Lcom/google/android/gms/internal/ads/n4;

    .line 623
    .line 624
    invoke-static {v4, v3}, Lcom/google/android/gms/internal/ads/n4;->R(Lcom/google/android/gms/internal/ads/n4;I)V
    :try_end_2
    .catch Lcom/google/android/gms/internal/ads/T4; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 625
    .line 626
    .line 627
    :catch_1
    :cond_16
    :try_start_3
    iget-wide v3, p0, Lcom/google/android/gms/internal/ads/K4;->q:J

    .line 628
    .line 629
    cmp-long v5, v3, v8

    .line 630
    .line 631
    if-lez v5, :cond_17

    .line 632
    .line 633
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 634
    .line 635
    .line 636
    iget-object v5, v1, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 637
    .line 638
    check-cast v5, Lcom/google/android/gms/internal/ads/n4;

    .line 639
    .line 640
    invoke-static {v5, v3, v4}, Lcom/google/android/gms/internal/ads/n4;->I(Lcom/google/android/gms/internal/ads/n4;J)V

    .line 641
    .line 642
    .line 643
    :cond_17
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    .line 644
    .line 645
    .line 646
    move-result-object v1

    .line 647
    check-cast v1, Lcom/google/android/gms/internal/ads/n4;

    .line 648
    .line 649
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 650
    .line 651
    .line 652
    iget-object v3, p2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 653
    .line 654
    check-cast v3, Lcom/google/android/gms/internal/ads/q4;

    .line 655
    .line 656
    invoke-static {v3, v1}, Lcom/google/android/gms/internal/ads/q4;->N(Lcom/google/android/gms/internal/ads/q4;Lcom/google/android/gms/internal/ads/n4;)V

    .line 657
    .line 658
    .line 659
    iget-wide v3, p0, Lcom/google/android/gms/internal/ads/K4;->m:J

    .line 660
    .line 661
    cmp-long v1, v3, v8

    .line 662
    .line 663
    if-lez v1, :cond_18

    .line 664
    .line 665
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 666
    .line 667
    .line 668
    iget-object v1, p2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 669
    .line 670
    check-cast v1, Lcom/google/android/gms/internal/ads/q4;

    .line 671
    .line 672
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/internal/ads/q4;->E(Lcom/google/android/gms/internal/ads/q4;J)V

    .line 673
    .line 674
    .line 675
    :cond_18
    iget-wide v3, p0, Lcom/google/android/gms/internal/ads/K4;->n:J

    .line 676
    .line 677
    cmp-long v1, v3, v8

    .line 678
    .line 679
    if-lez v1, :cond_19

    .line 680
    .line 681
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 682
    .line 683
    .line 684
    iget-object v1, p2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 685
    .line 686
    check-cast v1, Lcom/google/android/gms/internal/ads/q4;

    .line 687
    .line 688
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/internal/ads/q4;->D(Lcom/google/android/gms/internal/ads/q4;J)V

    .line 689
    .line 690
    .line 691
    :cond_19
    iget-wide v3, p0, Lcom/google/android/gms/internal/ads/K4;->o:J

    .line 692
    .line 693
    cmp-long v1, v3, v8

    .line 694
    .line 695
    if-lez v1, :cond_1a

    .line 696
    .line 697
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 698
    .line 699
    .line 700
    iget-object v1, p2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 701
    .line 702
    check-cast v1, Lcom/google/android/gms/internal/ads/q4;

    .line 703
    .line 704
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/internal/ads/q4;->C(Lcom/google/android/gms/internal/ads/q4;J)V

    .line 705
    .line 706
    .line 707
    :cond_1a
    iget-wide v3, p0, Lcom/google/android/gms/internal/ads/K4;->p:J

    .line 708
    .line 709
    cmp-long v1, v3, v8

    .line 710
    .line 711
    if-lez v1, :cond_1b

    .line 712
    .line 713
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 714
    .line 715
    .line 716
    iget-object v1, p2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 717
    .line 718
    check-cast v1, Lcom/google/android/gms/internal/ads/q4;

    .line 719
    .line 720
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/internal/ads/q4;->F(Lcom/google/android/gms/internal/ads/q4;J)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 721
    .line 722
    .line 723
    :cond_1b
    :try_start_4
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/K4;->l:Ljava/util/LinkedList;

    .line 724
    .line 725
    invoke-virtual {v1}, Ljava/util/LinkedList;->size()I

    .line 726
    .line 727
    .line 728
    move-result v1

    .line 729
    add-int/lit8 v1, v1, -0x1

    .line 730
    .line 731
    if-lez v1, :cond_1c

    .line 732
    .line 733
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 734
    .line 735
    .line 736
    iget-object v3, p2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 737
    .line 738
    check-cast v3, Lcom/google/android/gms/internal/ads/q4;

    .line 739
    .line 740
    invoke-static {v3}, Lcom/google/android/gms/internal/ads/q4;->P(Lcom/google/android/gms/internal/ads/q4;)V

    .line 741
    .line 742
    .line 743
    const/4 v3, 0x0

    .line 744
    :goto_7
    if-ge v3, v1, :cond_1c

    .line 745
    .line 746
    sget-object v4, Lcom/google/android/gms/internal/ads/K4;->I:Lcom/google/android/gms/internal/ads/X4;

    .line 747
    .line 748
    iget-object v5, p0, Lcom/google/android/gms/internal/ads/K4;->l:Ljava/util/LinkedList;

    .line 749
    .line 750
    invoke-virtual {v5, v3}, Ljava/util/LinkedList;->get(I)Ljava/lang/Object;

    .line 751
    .line 752
    .line 753
    move-result-object v5

    .line 754
    check-cast v5, Landroid/view/MotionEvent;

    .line 755
    .line 756
    iget-object v8, p0, Lcom/google/android/gms/internal/ads/K4;->C:Landroid/util/DisplayMetrics;

    .line 757
    .line 758
    invoke-static {v4, v5, v8}, Lcom/google/android/gms/internal/ads/K4;->p(Lcom/google/android/gms/internal/ads/X4;Landroid/view/MotionEvent;Landroid/util/DisplayMetrics;)Lcom/google/android/gms/internal/ads/Y4;

    .line 759
    .line 760
    .line 761
    move-result-object v4

    .line 762
    invoke-static {}, Lcom/google/android/gms/internal/ads/n4;->x()Lcom/google/android/gms/internal/ads/m4;

    .line 763
    .line 764
    .line 765
    move-result-object v5

    .line 766
    iget-object v8, v4, Lcom/google/android/gms/internal/ads/Y4;->c:Ljava/lang/Long;

    .line 767
    .line 768
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 769
    .line 770
    .line 771
    move-result-wide v8

    .line 772
    invoke-virtual {v5}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 773
    .line 774
    .line 775
    iget-object v10, v5, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 776
    .line 777
    check-cast v10, Lcom/google/android/gms/internal/ads/n4;

    .line 778
    .line 779
    invoke-static {v10, v8, v9}, Lcom/google/android/gms/internal/ads/n4;->y(Lcom/google/android/gms/internal/ads/n4;J)V

    .line 780
    .line 781
    .line 782
    iget-object v4, v4, Lcom/google/android/gms/internal/ads/Y4;->d:Ljava/lang/Long;

    .line 783
    .line 784
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 785
    .line 786
    .line 787
    move-result-wide v8

    .line 788
    invoke-virtual {v5}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 789
    .line 790
    .line 791
    iget-object v4, v5, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 792
    .line 793
    check-cast v4, Lcom/google/android/gms/internal/ads/n4;

    .line 794
    .line 795
    invoke-static {v4, v8, v9}, Lcom/google/android/gms/internal/ads/n4;->z(Lcom/google/android/gms/internal/ads/n4;J)V

    .line 796
    .line 797
    .line 798
    invoke-virtual {v5}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    .line 799
    .line 800
    .line 801
    move-result-object v4

    .line 802
    check-cast v4, Lcom/google/android/gms/internal/ads/n4;

    .line 803
    .line 804
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 805
    .line 806
    .line 807
    iget-object v5, p2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 808
    .line 809
    check-cast v5, Lcom/google/android/gms/internal/ads/q4;

    .line 810
    .line 811
    invoke-static {v5, v4}, Lcom/google/android/gms/internal/ads/q4;->O(Lcom/google/android/gms/internal/ads/q4;Lcom/google/android/gms/internal/ads/n4;)V
    :try_end_4
    .catch Lcom/google/android/gms/internal/ads/T4; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 812
    .line 813
    .line 814
    add-int/2addr v3, v6

    .line 815
    goto :goto_7

    .line 816
    :cond_1c
    monitor-exit p0

    .line 817
    goto :goto_8

    .line 818
    :catch_2
    :try_start_5
    invoke-virtual {p2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 819
    .line 820
    .line 821
    iget-object v1, p2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 822
    .line 823
    check-cast v1, Lcom/google/android/gms/internal/ads/q4;

    .line 824
    .line 825
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/q4;->P(Lcom/google/android/gms/internal/ads/q4;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 826
    .line 827
    .line 828
    monitor-exit p0

    .line 829
    :goto_8
    new-instance v8, Ljava/util/ArrayList;

    .line 830
    .line 831
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 832
    .line 833
    .line 834
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/X4;->b:Ljava/util/concurrent/ExecutorService;

    .line 835
    .line 836
    if-nez v1, :cond_1d

    .line 837
    .line 838
    goto/16 :goto_9

    .line 839
    .line 840
    :cond_1d
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/X4;->a()I

    .line 841
    .line 842
    .line 843
    move-result v3

    .line 844
    new-instance v1, Lcom/google/android/gms/internal/ads/j5;

    .line 845
    .line 846
    invoke-direct {v1, v7, p1, p2}, Lcom/google/android/gms/internal/ads/j5;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 847
    .line 848
    .line 849
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 850
    .line 851
    .line 852
    new-instance v1, Lcom/google/android/gms/internal/ads/h5;

    .line 853
    .line 854
    invoke-direct {v1, p1, p2, v3, v0}, Lcom/google/android/gms/internal/ads/h5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;II)V

    .line 855
    .line 856
    .line 857
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 858
    .line 859
    .line 860
    new-instance v0, Lcom/google/android/gms/internal/ads/i5;

    .line 861
    .line 862
    move v5, v3

    .line 863
    sget-wide v3, Lcom/google/android/gms/internal/ads/K4;->L:J

    .line 864
    .line 865
    move-object v1, p1

    .line 866
    move-object v2, p2

    .line 867
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/i5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;JI)V

    .line 868
    .line 869
    .line 870
    move v3, v5

    .line 871
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 872
    .line 873
    .line 874
    new-instance v0, Lcom/google/android/gms/internal/ads/h5;

    .line 875
    .line 876
    invoke-direct {v0, p1, p2, v3, v7}, Lcom/google/android/gms/internal/ads/h5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;II)V

    .line 877
    .line 878
    .line 879
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 880
    .line 881
    .line 882
    new-instance v0, Lcom/google/android/gms/internal/ads/h5;

    .line 883
    .line 884
    const/16 v4, 0x9

    .line 885
    .line 886
    invoke-direct {v0, p1, p2, v3, v4}, Lcom/google/android/gms/internal/ads/h5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;II)V

    .line 887
    .line 888
    .line 889
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 890
    .line 891
    .line 892
    new-instance v0, Lcom/google/android/gms/internal/ads/h5;

    .line 893
    .line 894
    const/16 v4, 0xa

    .line 895
    .line 896
    invoke-direct {v0, p1, p2, v3, v4}, Lcom/google/android/gms/internal/ads/h5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;II)V

    .line 897
    .line 898
    .line 899
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 900
    .line 901
    .line 902
    new-instance v0, Lcom/google/android/gms/internal/ads/h5;

    .line 903
    .line 904
    invoke-direct {v0, p1, p2, v3, v6}, Lcom/google/android/gms/internal/ads/h5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;II)V

    .line 905
    .line 906
    .line 907
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 908
    .line 909
    .line 910
    new-instance v0, Lcom/google/android/gms/internal/ads/h5;

    .line 911
    .line 912
    const/4 v4, 0x6

    .line 913
    invoke-direct {v0, p1, p2, v3, v4}, Lcom/google/android/gms/internal/ads/h5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;II)V

    .line 914
    .line 915
    .line 916
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 917
    .line 918
    .line 919
    new-instance v0, Lcom/google/android/gms/internal/ads/h5;

    .line 920
    .line 921
    const/16 v4, 0xd

    .line 922
    .line 923
    invoke-direct {v0, p1, p2, v3, v4}, Lcom/google/android/gms/internal/ads/h5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;II)V

    .line 924
    .line 925
    .line 926
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 927
    .line 928
    .line 929
    new-instance v0, Lcom/google/android/gms/internal/ads/h5;

    .line 930
    .line 931
    const/4 v4, 0x5

    .line 932
    invoke-direct {v0, p1, p2, v3, v4}, Lcom/google/android/gms/internal/ads/h5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;II)V

    .line 933
    .line 934
    .line 935
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 936
    .line 937
    .line 938
    new-instance v0, Lcom/google/android/gms/internal/ads/h5;

    .line 939
    .line 940
    const/16 v4, 0xc

    .line 941
    .line 942
    invoke-direct {v0, p1, p2, v3, v4}, Lcom/google/android/gms/internal/ads/h5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;II)V

    .line 943
    .line 944
    .line 945
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 946
    .line 947
    .line 948
    new-instance v0, Lcom/google/android/gms/internal/ads/k5;

    .line 949
    .line 950
    new-instance v4, Ljava/lang/Throwable;

    .line 951
    .line 952
    invoke-direct {v4}, Ljava/lang/Throwable;-><init>()V

    .line 953
    .line 954
    .line 955
    invoke-virtual {v4}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 956
    .line 957
    .line 958
    move-result-object v4

    .line 959
    invoke-direct {v0, p1, p2, v3, v4}, Lcom/google/android/gms/internal/ads/k5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;I[Ljava/lang/StackTraceElement;)V

    .line 960
    .line 961
    .line 962
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 963
    .line 964
    .line 965
    new-instance v0, Lcom/google/android/gms/internal/ads/k5;

    .line 966
    .line 967
    move-object/from16 v4, p3

    .line 968
    .line 969
    invoke-direct {v0, p1, p2, v3, v4}, Lcom/google/android/gms/internal/ads/k5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;ILandroid/view/View;)V

    .line 970
    .line 971
    .line 972
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 973
    .line 974
    .line 975
    new-instance v0, Lcom/google/android/gms/internal/ads/n5;

    .line 976
    .line 977
    invoke-direct {v0, p1, p2, v3}, Lcom/google/android/gms/internal/ads/n5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;I)V

    .line 978
    .line 979
    .line 980
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 981
    .line 982
    .line 983
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->o2:Lcom/google/android/gms/internal/ads/r7;

    .line 984
    .line 985
    sget-object v6, LB1/r;->d:LB1/r;

    .line 986
    .line 987
    iget-object v5, v6, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 988
    .line 989
    invoke-virtual {v5, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 990
    .line 991
    .line 992
    move-result-object v0

    .line 993
    check-cast v0, Ljava/lang/Boolean;

    .line 994
    .line 995
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 996
    .line 997
    .line 998
    move-result v0

    .line 999
    if-eqz v0, :cond_1e

    .line 1000
    .line 1001
    new-instance v0, Lcom/google/android/gms/internal/ads/e5;

    .line 1002
    .line 1003
    move-object v1, p1

    .line 1004
    move-object v2, p2

    .line 1005
    move-object/from16 v5, p4

    .line 1006
    .line 1007
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/ads/e5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;ILandroid/view/View;Landroid/app/Activity;)V

    .line 1008
    .line 1009
    .line 1010
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1011
    .line 1012
    .line 1013
    :cond_1e
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->b3:Lcom/google/android/gms/internal/ads/r7;

    .line 1014
    .line 1015
    iget-object v4, v6, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 1016
    .line 1017
    invoke-virtual {v4, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 1018
    .line 1019
    .line 1020
    move-result-object v0

    .line 1021
    check-cast v0, Ljava/lang/Boolean;

    .line 1022
    .line 1023
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1024
    .line 1025
    .line 1026
    move-result v0

    .line 1027
    if-eqz v0, :cond_1f

    .line 1028
    .line 1029
    new-instance v0, Lcom/google/android/gms/internal/ads/h5;

    .line 1030
    .line 1031
    const/4 v4, 0x4

    .line 1032
    invoke-direct {v0, p1, p2, v3, v4}, Lcom/google/android/gms/internal/ads/h5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;II)V

    .line 1033
    .line 1034
    .line 1035
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1036
    .line 1037
    .line 1038
    :cond_1f
    if-eqz p5, :cond_20

    .line 1039
    .line 1040
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->q2:Lcom/google/android/gms/internal/ads/r7;

    .line 1041
    .line 1042
    iget-object v4, v6, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 1043
    .line 1044
    invoke-virtual {v4, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 1045
    .line 1046
    .line 1047
    move-result-object v0

    .line 1048
    check-cast v0, Ljava/lang/Boolean;

    .line 1049
    .line 1050
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1051
    .line 1052
    .line 1053
    move-result v0

    .line 1054
    if-eqz v0, :cond_23

    .line 1055
    .line 1056
    new-instance v0, Lcom/google/android/gms/internal/ads/o5;

    .line 1057
    .line 1058
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/K4;->G:Lcom/google/android/gms/internal/ads/b5;

    .line 1059
    .line 1060
    invoke-direct {v0, p1, p2, v3, v4}, Lcom/google/android/gms/internal/ads/o5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;ILcom/google/android/gms/internal/ads/b5;)V

    .line 1061
    .line 1062
    .line 1063
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1064
    .line 1065
    .line 1066
    goto :goto_9

    .line 1067
    :cond_20
    :try_start_6
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->r2:Lcom/google/android/gms/internal/ads/r7;

    .line 1068
    .line 1069
    iget-object v4, v6, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 1070
    .line 1071
    invoke-virtual {v4, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 1072
    .line 1073
    .line 1074
    move-result-object v0

    .line 1075
    check-cast v0, Ljava/lang/Boolean;

    .line 1076
    .line 1077
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1078
    .line 1079
    .line 1080
    move-result v0
    :try_end_6
    .catch Ljava/lang/IllegalStateException; {:try_start_6 .. :try_end_6} :catch_3

    .line 1081
    if-eqz v0, :cond_21

    .line 1082
    .line 1083
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/K4;->H:Ljava/util/HashMap;

    .line 1084
    .line 1085
    new-instance v0, Lcom/google/android/gms/internal/ads/l5;

    .line 1086
    .line 1087
    move-object v1, p1

    .line 1088
    move-object v2, p2

    .line 1089
    move-object/from16 v5, p3

    .line 1090
    .line 1091
    move-object/from16 v6, p6

    .line 1092
    .line 1093
    invoke-direct/range {v0 .. v6}, Lcom/google/android/gms/internal/ads/l5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;ILjava/util/HashMap;Landroid/view/View;Landroid/content/Context;)V

    .line 1094
    .line 1095
    .line 1096
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1097
    .line 1098
    .line 1099
    :catch_3
    :cond_21
    :try_start_7
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->s2:Lcom/google/android/gms/internal/ads/r7;

    .line 1100
    .line 1101
    sget-object v4, LB1/r;->d:LB1/r;

    .line 1102
    .line 1103
    iget-object v4, v4, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 1104
    .line 1105
    invoke-virtual {v4, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 1106
    .line 1107
    .line 1108
    move-result-object v0

    .line 1109
    check-cast v0, Ljava/lang/Boolean;

    .line 1110
    .line 1111
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1112
    .line 1113
    .line 1114
    move-result v0
    :try_end_7
    .catch Ljava/lang/IllegalStateException; {:try_start_7 .. :try_end_7} :catch_4

    .line 1115
    if-eqz v0, :cond_22

    .line 1116
    .line 1117
    new-instance v0, Lcom/google/android/gms/internal/ads/k5;

    .line 1118
    .line 1119
    sget-object v4, Lcom/google/android/gms/internal/ads/K4;->O:Lcom/google/android/gms/internal/ads/w;

    .line 1120
    .line 1121
    invoke-direct {v0, p1, p2, v3, v4}, Lcom/google/android/gms/internal/ads/k5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;ILcom/google/android/gms/internal/ads/w;)V

    .line 1122
    .line 1123
    .line 1124
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1125
    .line 1126
    .line 1127
    :catch_4
    :cond_22
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->t2:Lcom/google/android/gms/internal/ads/r7;

    .line 1128
    .line 1129
    sget-object v4, LB1/r;->d:LB1/r;

    .line 1130
    .line 1131
    iget-object v4, v4, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 1132
    .line 1133
    invoke-virtual {v4, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 1134
    .line 1135
    .line 1136
    move-result-object v0

    .line 1137
    check-cast v0, Ljava/lang/Boolean;

    .line 1138
    .line 1139
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1140
    .line 1141
    .line 1142
    move-result v0

    .line 1143
    if-eqz v0, :cond_23

    .line 1144
    .line 1145
    new-instance v0, Lcom/google/android/gms/internal/ads/k5;

    .line 1146
    .line 1147
    iget-object v4, p0, Lcom/google/android/gms/internal/ads/K4;->D:Lcom/google/android/gms/internal/ads/lo;

    .line 1148
    .line 1149
    invoke-direct {v0, p1, p2, v3, v4}, Lcom/google/android/gms/internal/ads/k5;-><init>(Lcom/google/android/gms/internal/ads/X4;Lcom/google/android/gms/internal/ads/g4;ILcom/google/android/gms/internal/ads/lo;)V

    .line 1150
    .line 1151
    .line 1152
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1153
    .line 1154
    .line 1155
    :cond_23
    :goto_9
    move-object p1, v8

    .line 1156
    :goto_a
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/K4;->u(Ljava/util/List;)V

    .line 1157
    .line 1158
    .line 1159
    return-void

    .line 1160
    :goto_b
    :try_start_8
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 1161
    throw p1
.end method
