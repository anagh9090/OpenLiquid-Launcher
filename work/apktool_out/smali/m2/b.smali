.class public abstract Lm2/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lm2/h;

.field public static final b:LT1/d;

.field public static final c:LT1/d;

.field public static final d:[LT1/d;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 8

    .line 1
    const/4 v0, 0x2

    .line 2
    new-instance v1, LP2/e;

    .line 3
    .line 4
    const/16 v2, 0xb

    .line 5
    .line 6
    invoke-direct {v1, v2}, LP2/e;-><init>(I)V

    .line 7
    .line 8
    .line 9
    new-instance v2, LY1/b;

    .line 10
    .line 11
    invoke-direct {v2, v0}, LY1/b;-><init>(I)V

    .line 12
    .line 13
    .line 14
    new-instance v3, Lm2/h;

    .line 15
    .line 16
    const-string v4, "LocationServices.API"

    .line 17
    .line 18
    invoke-direct {v3, v4, v2, v1}, Lm2/h;-><init>(Ljava/lang/String;Landroid/support/v4/media/session/i;LP2/e;)V

    .line 19
    .line 20
    .line 21
    sput-object v3, Lm2/b;->a:Lm2/h;

    .line 22
    .line 23
    new-instance v1, LT1/d;

    .line 24
    .line 25
    const-string v2, "name_ulr_private"

    .line 26
    .line 27
    invoke-direct {v1, v2}, LT1/d;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    new-instance v2, LT1/d;

    .line 31
    .line 32
    const-string v3, "name_sleep_segment_request"

    .line 33
    .line 34
    invoke-direct {v2, v3}, LT1/d;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    new-instance v3, LT1/d;

    .line 38
    .line 39
    const-string v4, "support_context_feature_id"

    .line 40
    .line 41
    invoke-direct {v3, v4}, LT1/d;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    sput-object v3, Lm2/b;->b:LT1/d;

    .line 45
    .line 46
    new-instance v4, LT1/d;

    .line 47
    .line 48
    const-string v5, "get_current_location"

    .line 49
    .line 50
    invoke-direct {v4, v5}, LT1/d;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    sput-object v4, Lm2/b;->c:LT1/d;

    .line 54
    .line 55
    new-instance v5, LT1/d;

    .line 56
    .line 57
    const-string v6, "get_last_activity_feature_id"

    .line 58
    .line 59
    invoke-direct {v5, v6}, LT1/d;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    const/4 v6, 0x5

    .line 63
    new-array v6, v6, [LT1/d;

    .line 64
    .line 65
    const/4 v7, 0x0

    .line 66
    aput-object v1, v6, v7

    .line 67
    .line 68
    const/4 v1, 0x1

    .line 69
    aput-object v2, v6, v1

    .line 70
    .line 71
    aput-object v3, v6, v0

    .line 72
    .line 73
    const/4 v0, 0x3

    .line 74
    aput-object v4, v6, v0

    .line 75
    .line 76
    const/4 v0, 0x4

    .line 77
    aput-object v5, v6, v0

    .line 78
    .line 79
    sput-object v6, Lm2/b;->d:[LT1/d;

    .line 80
    .line 81
    return-void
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

.method public static a(Landroid/content/Context;)Lm2/a;
    .locals 6

    .line 1
    new-instance v0, Lm2/a;

    .line 2
    .line 3
    sget-object v4, LU1/b;->a:LU1/a;

    .line 4
    .line 5
    new-instance v1, LV1/a;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    new-instance v5, LU1/e;

    .line 15
    .line 16
    invoke-direct {v5, v1, v2}, LU1/e;-><init>(LV1/a;Landroid/os/Looper;)V

    .line 17
    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    sget-object v3, Lm2/b;->a:Lm2/h;

    .line 21
    .line 22
    move-object v1, p0

    .line 23
    invoke-direct/range {v0 .. v5}, LU1/f;-><init>(Landroid/content/Context;Landroidx/fragment/app/FragmentActivity;Lm2/h;LU1/b;LU1/e;)V

    .line 24
    .line 25
    .line 26
    return-object v0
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
