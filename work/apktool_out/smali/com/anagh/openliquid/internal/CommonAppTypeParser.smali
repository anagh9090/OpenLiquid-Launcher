.class public Lcom/anagh/openliquid/internal/CommonAppTypeParser;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/anagh/openliquid/internal/j;


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation


# static fields
.field private static final RESTORE_FLAG_BIT_SHIFT:I = 0x4

.field public static final SUPPORTED_TYPE_COUNT:I = 0x7

.field private static final TAG:Ljava/lang/String; = "CommonAppTypeParser"


# instance fields
.field final mContext:Landroid/content/Context;

.field private final mItemId:J

.field final mResId:I

.field parsedIntent:Landroid/content/Intent;

.field parsedTitle:Ljava/lang/String;

.field parsedValues:Landroid/content/ContentValues;


# direct methods
.method public constructor <init>(JILandroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/anagh/openliquid/internal/CommonAppTypeParser;->mItemId:J

    .line 5
    .line 6
    iput-object p4, p0, Lcom/anagh/openliquid/internal/CommonAppTypeParser;->mContext:Landroid/content/Context;

    .line 7
    .line 8
    invoke-static {p3}, Lcom/anagh/openliquid/internal/CommonAppTypeParser;->getResourceForItemType(I)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Lcom/anagh/openliquid/internal/CommonAppTypeParser;->mResId:I

    .line 13
    .line 14
    return-void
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

.method public static decodeItemTypeFromFlag(I)I
    .locals 0

    and-int/lit16 p0, p0, 0xf0

    shr-int/lit8 p0, p0, 0x4

    return p0
.end method

.method public static encodeItemTypeToFlag(I)I
    .locals 0

    shl-int/lit8 p0, p0, 0x4

    return p0
.end method

.method public static getResourceForItemType(I)I
    .locals 0

    packed-switch p0, :pswitch_data_0

    const/4 p0, 0x0

    return p0

    :pswitch_0
    const p0, 0x7f150001

    return p0

    :pswitch_1
    const p0, 0x7f150003

    return p0

    :pswitch_2
    const/high16 p0, 0x7f150000

    return p0

    :pswitch_3
    const p0, 0x7f150002

    return p0

    :pswitch_4
    const p0, 0x7f150004

    return p0

    :pswitch_5
    const p0, 0x7f150005

    return p0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public findDefaultApp()Z
    .locals 10

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/CommonAppTypeParser;->mResId:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/anagh/openliquid/internal/CommonAppTypeParser;->parsedIntent:Landroid/content/Intent;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/anagh/openliquid/internal/CommonAppTypeParser;->parsedValues:Landroid/content/ContentValues;

    .line 11
    .line 12
    new-instance v0, Lcom/anagh/openliquid/internal/Q;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/anagh/openliquid/internal/Q;-><init>(Lcom/anagh/openliquid/internal/CommonAppTypeParser;)V

    .line 15
    .line 16
    .line 17
    iget-object v2, v0, Lcom/anagh/openliquid/internal/l;->c:Landroid/content/res/Resources;

    .line 18
    .line 19
    iget v3, v0, Lcom/anagh/openliquid/internal/l;->d:I

    .line 20
    .line 21
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    :try_start_0
    iget-object v3, v0, Lcom/anagh/openliquid/internal/l;->e:Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {v2, v3}, Lcom/anagh/openliquid/internal/l;->b(Landroid/content/res/XmlResourceParser;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    new-instance v3, Lcom/anagh/openliquid/internal/V;

    .line 31
    .line 32
    invoke-direct {v3, v0}, Lcom/anagh/openliquid/internal/V;-><init>(Lcom/anagh/openliquid/internal/Z;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v2}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    const-wide/16 v4, -0x1

    .line 40
    .line 41
    move-wide v6, v4

    .line 42
    :cond_1
    :goto_0
    invoke-interface {v2}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 43
    .line 44
    .line 45
    move-result v8

    .line 46
    const/4 v9, 0x3

    .line 47
    if-ne v8, v9, :cond_2

    .line 48
    .line 49
    invoke-interface {v2}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 50
    .line 51
    .line 52
    move-result v9

    .line 53
    if-le v9, v0, :cond_4

    .line 54
    .line 55
    :cond_2
    const/4 v9, 0x2

    .line 56
    if-ne v8, v9, :cond_1

    .line 57
    .line 58
    cmp-long v8, v6, v4

    .line 59
    .line 60
    if-lez v8, :cond_3

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_3
    invoke-interface {v2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v8

    .line 67
    const-string v9, "favorite"

    .line 68
    .line 69
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    if-eqz v8, :cond_1

    .line 74
    .line 75
    invoke-virtual {v3, v2}, Lcom/anagh/openliquid/internal/h;->a(Landroid/content/res/XmlResourceParser;)J

    .line 76
    .line 77
    .line 78
    move-result-wide v6
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_0

    .line 79
    goto :goto_0

    .line 80
    :catch_0
    :cond_4
    invoke-interface {v2}, Landroid/content/res/XmlResourceParser;->close()V

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CommonAppTypeParser;->parsedValues:Landroid/content/ContentValues;

    .line 84
    .line 85
    if-eqz v0, :cond_5

    .line 86
    .line 87
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CommonAppTypeParser;->parsedIntent:Landroid/content/Intent;

    .line 88
    .line 89
    if-eqz v0, :cond_5

    .line 90
    .line 91
    const/4 v1, 0x1

    .line 92
    :cond_5
    return v1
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

.method public generateNewItemId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/anagh/openliquid/internal/CommonAppTypeParser;->mItemId:J

    .line 2
    .line 3
    return-wide v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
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

.method public insertAndCheck(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/ContentValues;)J
    .locals 1

    .line 1
    iput-object p2, p0, Lcom/anagh/openliquid/internal/CommonAppTypeParser;->parsedValues:Landroid/content/ContentValues;

    .line 2
    .line 3
    const-string p1, "iconType"

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p2, p1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 7
    .line 8
    .line 9
    const-string p1, "iconPackage"

    .line 10
    .line 11
    invoke-virtual {p2, p1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string p1, "iconResource"

    .line 15
    .line 16
    invoke-virtual {p2, p1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string p1, "icon"

    .line 20
    .line 21
    invoke-virtual {p2, p1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 22
    .line 23
    .line 24
    const-wide/16 p1, 0x1

    .line 25
    .line 26
    return-wide p1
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
