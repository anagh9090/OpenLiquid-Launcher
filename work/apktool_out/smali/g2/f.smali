.class public final Lg2/f;
.super LU1/f;
.source "SourceFile"

# interfaces
.implements LQ1/a;


# static fields
.field public static final u:Lm2/h;


# instance fields
.field public final s:Landroid/content/Context;

.field public final t:LT1/f;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LP2/e;

    .line 2
    .line 3
    const/16 v1, 0xb

    .line 4
    .line 5
    invoke-direct {v0, v1}, LP2/e;-><init>(I)V

    .line 6
    .line 7
    .line 8
    new-instance v1, LY1/b;

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-direct {v1, v2}, LY1/b;-><init>(I)V

    .line 12
    .line 13
    .line 14
    new-instance v2, Lm2/h;

    .line 15
    .line 16
    const-string v3, "AppSet.API"

    .line 17
    .line 18
    invoke-direct {v2, v3, v1, v0}, Lm2/h;-><init>(Ljava/lang/String;Landroid/support/v4/media/session/i;LP2/e;)V

    .line 19
    .line 20
    .line 21
    sput-object v2, Lg2/f;->u:Lm2/h;

    .line 22
    .line 23
    return-void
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

.method public constructor <init>(Landroid/content/Context;LT1/f;)V
    .locals 6

    .line 1
    sget-object v4, LU1/b;->a:LU1/a;

    .line 2
    .line 3
    sget-object v5, LU1/e;->b:LU1/e;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    sget-object v3, Lg2/f;->u:Lm2/h;

    .line 7
    .line 8
    move-object v0, p0

    .line 9
    move-object v1, p1

    .line 10
    invoke-direct/range {v0 .. v5}, LU1/f;-><init>(Landroid/content/Context;Landroidx/fragment/app/FragmentActivity;Lm2/h;LU1/b;LU1/e;)V

    .line 11
    .line 12
    .line 13
    iput-object v1, v0, Lg2/f;->s:Landroid/content/Context;

    .line 14
    .line 15
    iput-object p2, v0, Lg2/f;->t:LT1/f;

    .line 16
    .line 17
    return-void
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
.end method


# virtual methods
.method public final h()Lr2/l;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lg2/f;->t:LT1/f;

    .line 3
    .line 4
    iget-object v2, p0, Lg2/f;->s:Landroid/content/Context;

    .line 5
    .line 6
    const v3, 0xcaf1200

    .line 7
    .line 8
    .line 9
    invoke-virtual {v1, v2, v3}, LT1/f;->c(Landroid/content/Context;I)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    invoke-static {}, LV1/l;->b()LV1/l;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const/4 v2, 0x1

    .line 20
    new-array v2, v2, [LT1/d;

    .line 21
    .line 22
    sget-object v3, LQ1/d;->a:LT1/d;

    .line 23
    .line 24
    aput-object v3, v2, v0

    .line 25
    .line 26
    iput-object v2, v1, LV1/l;->a:Ljava/lang/Object;

    .line 27
    .line 28
    new-instance v2, Lcom/bumptech/glide/manager/e;

    .line 29
    .line 30
    invoke-direct {v2, p0}, Lcom/bumptech/glide/manager/e;-><init>(Lg2/f;)V

    .line 31
    .line 32
    .line 33
    iput-object v2, v1, LV1/l;->d:Ljava/lang/Object;

    .line 34
    .line 35
    iput-boolean v0, v1, LV1/l;->b:Z

    .line 36
    .line 37
    const/16 v2, 0x6bd1

    .line 38
    .line 39
    iput v2, v1, LV1/l;->c:I

    .line 40
    .line 41
    invoke-virtual {v1}, LV1/l;->a()LV1/l;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {p0, v0, v1}, LU1/f;->b(ILV1/l;)Lr2/l;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    return-object v0

    .line 50
    :cond_0
    new-instance v0, LU1/d;

    .line 51
    .line 52
    new-instance v1, Lcom/google/android/gms/common/api/Status;

    .line 53
    .line 54
    const/4 v2, 0x0

    .line 55
    const/16 v3, 0x11

    .line 56
    .line 57
    invoke-direct {v1, v3, v2, v2, v2}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;LT1/b;)V

    .line 58
    .line 59
    .line 60
    invoke-direct {v0, v1}, LU1/d;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 61
    .line 62
    .line 63
    new-instance v1, Lr2/l;

    .line 64
    .line 65
    invoke-direct {v1}, Lr2/l;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1, v0}, Lr2/l;->g(Ljava/lang/Exception;)V

    .line 69
    .line 70
    .line 71
    return-object v1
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
