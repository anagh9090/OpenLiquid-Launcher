.class public final Lcom/google/android/gms/internal/ads/FC;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/ServiceConnection;


# instance fields
.field public a:Landroid/content/Context;

.field public final b:Ljava/lang/ref/WeakReference;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/ads/C7;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/FC;->b:Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    return-void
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
.end method


# virtual methods
.method public final onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/FC;->a:Landroid/content/Context;

    .line 2
    .line 3
    if-eqz v0, :cond_9

    .line 4
    .line 5
    new-instance v0, Lp/f;

    .line 6
    .line 7
    sget v1, Lp/e;->l:I

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez p2, :cond_0

    .line 11
    .line 12
    move-object v2, v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-string v2, "android.support.customtabs.ICustomTabsService"

    .line 15
    .line 16
    invoke-interface {p2, v2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    instance-of v3, v2, La/d;

    .line 23
    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    check-cast v2, La/d;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    new-instance v2, La/c;

    .line 30
    .line 31
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object p2, v2, La/c;->k:Landroid/os/IBinder;

    .line 35
    .line 36
    :goto_0
    invoke-direct {v0, v2, p1}, Lp/f;-><init>(La/d;Landroid/content/ComponentName;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/FC;->b:Ljava/lang/ref/WeakReference;

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    check-cast p1, Lcom/google/android/gms/internal/ads/C7;

    .line 46
    .line 47
    if-eqz p1, :cond_8

    .line 48
    .line 49
    iput-object v0, p1, Lcom/google/android/gms/internal/ads/C7;->b:Lp/f;

    .line 50
    .line 51
    :try_start_0
    invoke-interface {v2}, La/d;->l3()Z
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :catch_0
    nop

    .line 56
    :goto_1
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/C7;->d:Lg2/e;

    .line 57
    .line 58
    if-eqz p1, :cond_8

    .line 59
    .line 60
    iget-object p2, p1, Lg2/e;->m:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast p2, Lcom/google/android/gms/internal/ads/C7;

    .line 63
    .line 64
    iget-object v0, p2, Lcom/google/android/gms/internal/ads/C7;->b:Lp/f;

    .line 65
    .line 66
    if-nez v0, :cond_2

    .line 67
    .line 68
    iput-object v1, p2, Lcom/google/android/gms/internal/ads/C7;->a:Lm3/d;

    .line 69
    .line 70
    goto :goto_4

    .line 71
    :cond_2
    iget-object v2, p2, Lcom/google/android/gms/internal/ads/C7;->a:Lm3/d;

    .line 72
    .line 73
    if-nez v2, :cond_4

    .line 74
    .line 75
    new-instance v2, Lp/c;

    .line 76
    .line 77
    invoke-direct {v2, v1}, Lp/c;-><init>(Lcom/google/android/gms/internal/ads/D7;)V

    .line 78
    .line 79
    .line 80
    iget-object v3, v0, Lp/f;->a:La/d;

    .line 81
    .line 82
    :try_start_1
    invoke-interface {v3, v2}, La/d;->X2(Lp/c;)Z

    .line 83
    .line 84
    .line 85
    move-result v4
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 86
    if-nez v4, :cond_3

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_3
    new-instance v4, Lm3/d;

    .line 90
    .line 91
    iget-object v0, v0, Lp/f;->b:Landroid/content/ComponentName;

    .line 92
    .line 93
    invoke-direct {v4, v3, v2, v0}, Lm3/d;-><init>(La/d;Lp/c;Landroid/content/ComponentName;)V

    .line 94
    .line 95
    .line 96
    goto :goto_3

    .line 97
    :catch_1
    :goto_2
    move-object v4, v1

    .line 98
    :goto_3
    iput-object v4, p2, Lcom/google/android/gms/internal/ads/C7;->a:Lm3/d;

    .line 99
    .line 100
    :cond_4
    :goto_4
    iget-object v0, p2, Lcom/google/android/gms/internal/ads/C7;->a:Lm3/d;

    .line 101
    .line 102
    new-instance v2, Landroid/content/Intent;

    .line 103
    .line 104
    const-string v3, "android.intent.action.VIEW"

    .line 105
    .line 106
    invoke-direct {v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    const-string v3, "android.support.customtabs.extra.SESSION"

    .line 110
    .line 111
    if-eqz v0, :cond_5

    .line 112
    .line 113
    iget-object v4, v0, Lm3/d;->o:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v4, Landroid/content/ComponentName;

    .line 116
    .line 117
    invoke-virtual {v4}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    invoke-virtual {v2, v4}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 122
    .line 123
    .line 124
    iget-object v0, v0, Lm3/d;->n:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast v0, Lp/c;

    .line 127
    .line 128
    new-instance v4, Landroid/os/Bundle;

    .line 129
    .line 130
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v4, v3, v0}, Landroid/os/Bundle;->putBinder(Ljava/lang/String;Landroid/os/IBinder;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v2, v4}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 137
    .line 138
    .line 139
    :cond_5
    invoke-virtual {v2, v3}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    if-nez v0, :cond_6

    .line 144
    .line 145
    new-instance v0, Landroid/os/Bundle;

    .line 146
    .line 147
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0, v3, v1}, Landroid/os/Bundle;->putBinder(Ljava/lang/String;Landroid/os/IBinder;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v2, v0}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 154
    .line 155
    .line 156
    :cond_6
    const-string v0, "android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS"

    .line 157
    .line 158
    const/4 v3, 0x1

    .line 159
    invoke-virtual {v2, v0, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 160
    .line 161
    .line 162
    new-instance v0, Landroid/os/Bundle;

    .line 163
    .line 164
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v2, v0}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 168
    .line 169
    .line 170
    const-string v0, "androidx.browser.customtabs.extra.SHARE_STATE"

    .line 171
    .line 172
    const/4 v3, 0x0

    .line 173
    invoke-virtual {v2, v0, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 174
    .line 175
    .line 176
    iget-object v0, p1, Lg2/e;->l:Ljava/lang/Object;

    .line 177
    .line 178
    check-cast v0, Landroid/content/Context;

    .line 179
    .line 180
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/At;->g(Landroid/content/Context;)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    invoke-virtual {v2, v3}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 185
    .line 186
    .line 187
    iget-object p1, p1, Lg2/e;->n:Ljava/lang/Object;

    .line 188
    .line 189
    check-cast p1, Landroid/net/Uri;

    .line 190
    .line 191
    invoke-virtual {v2, p1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v0, v2, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;Landroid/os/Bundle;)V

    .line 195
    .line 196
    .line 197
    check-cast v0, Landroid/app/Activity;

    .line 198
    .line 199
    iget-object p1, p2, Lcom/google/android/gms/internal/ads/C7;->c:Lcom/google/android/gms/internal/ads/FC;

    .line 200
    .line 201
    if-nez p1, :cond_7

    .line 202
    .line 203
    goto :goto_5

    .line 204
    :cond_7
    invoke-virtual {v0, p1}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    .line 205
    .line 206
    .line 207
    iput-object v1, p2, Lcom/google/android/gms/internal/ads/C7;->b:Lp/f;

    .line 208
    .line 209
    iput-object v1, p2, Lcom/google/android/gms/internal/ads/C7;->a:Lm3/d;

    .line 210
    .line 211
    iput-object v1, p2, Lcom/google/android/gms/internal/ads/C7;->c:Lcom/google/android/gms/internal/ads/FC;

    .line 212
    .line 213
    :cond_8
    :goto_5
    return-void

    .line 214
    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 215
    .line 216
    const-string p2, "Custom Tabs Service connected before an applicationcontext has been provided."

    .line 217
    .line 218
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    throw p1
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

.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/FC;->b:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/google/android/gms/internal/ads/C7;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p1, Lcom/google/android/gms/internal/ads/C7;->b:Lp/f;

    .line 13
    .line 14
    iput-object v0, p1, Lcom/google/android/gms/internal/ads/C7;->a:Lm3/d;

    .line 15
    .line 16
    :cond_0
    return-void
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
.end method
