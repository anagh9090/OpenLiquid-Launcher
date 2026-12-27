.class public final enum Lc4/d;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum k:Lc4/d;

.field public static final enum l:Lc4/d;

.field public static final enum m:Lc4/d;

.field public static final synthetic n:[Lc4/d;


# direct methods
.method static constructor <clinit>()V
    .locals 11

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
    new-instance v5, Lc4/d;

    .line 7
    .line 8
    const-string v6, "ConnectionFailed"

    .line 9
    .line 10
    invoke-direct {v5, v6, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    sput-object v5, Lc4/d;->k:Lc4/d;

    .line 14
    .line 15
    new-instance v6, Lc4/d;

    .line 16
    .line 17
    const-string v7, "NoLocationFound"

    .line 18
    .line 19
    invoke-direct {v6, v7, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 20
    .line 21
    .line 22
    sput-object v6, Lc4/d;->l:Lc4/d;

    .line 23
    .line 24
    new-instance v7, Lc4/d;

    .line 25
    .line 26
    const-string v8, "ParsingFailed"

    .line 27
    .line 28
    invoke-direct {v7, v8, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    .line 30
    .line 31
    new-instance v8, Lc4/d;

    .line 32
    .line 33
    const-string v9, "NoLocationPermissionOrFunction"

    .line 34
    .line 35
    invoke-direct {v8, v9, v1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 36
    .line 37
    .line 38
    sput-object v8, Lc4/d;->m:Lc4/d;

    .line 39
    .line 40
    new-instance v9, Lc4/d;

    .line 41
    .line 42
    const-string v10, "Unknown"

    .line 43
    .line 44
    invoke-direct {v9, v10, v0}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 45
    .line 46
    .line 47
    const/4 v10, 0x5

    .line 48
    new-array v10, v10, [Lc4/d;

    .line 49
    .line 50
    aput-object v5, v10, v4

    .line 51
    .line 52
    aput-object v6, v10, v3

    .line 53
    .line 54
    aput-object v7, v10, v2

    .line 55
    .line 56
    aput-object v8, v10, v1

    .line 57
    .line 58
    aput-object v9, v10, v0

    .line 59
    .line 60
    sput-object v10, Lc4/d;->n:[Lc4/d;

    .line 61
    .line 62
    return-void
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

.method public static valueOf(Ljava/lang/String;)Lc4/d;
    .locals 1

    .line 1
    const-class v0, Lc4/d;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lc4/d;

    .line 8
    .line 9
    return-object p0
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public static values()[Lc4/d;
    .locals 1

    .line 1
    sget-object v0, Lc4/d;->n:[Lc4/d;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lc4/d;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lc4/d;

    .line 8
    .line 9
    return-object v0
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
