.class public final Lcom/anagh/openliquid/internal/J0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/anagh/openliquid/internal/I2;
.implements Lcom/anagh/openliquid/internal/r3;


# instance fields
.field public final synthetic k:I

.field public final l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/internal/J0;->k:I

    iput-object p2, p0, Lcom/anagh/openliquid/internal/J0;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lcom/anagh/openliquid/internal/d2;I)V
    .locals 3

    const/4 v0, 0x1

    iput v0, p0, Lcom/anagh/openliquid/internal/J0;->k:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-nez p2, :cond_0

    .line 3
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    goto :goto_4

    .line 4
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 5
    iget-object p1, p1, Lcom/anagh/openliquid/internal/d2;->a:Lcom/anagh/openliquid/internal/LauncherBackupAgentHelper;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    move-result-object p1

    .line 6
    :try_start_0
    const-string p2, "resolve"

    invoke-static {p1, p2}, Lcom/anagh/openliquid/internal/l;->b(Landroid/content/res/XmlResourceParser;Ljava/lang/String;)V

    .line 7
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    move-result p2

    .line 8
    :cond_1
    :goto_0
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v1

    const/4 v2, 0x3

    if-ne v1, v2, :cond_2

    .line 9
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    move-result v2

    if-le v2, p2, :cond_4

    goto :goto_1

    :catchall_0
    move-exception p2

    goto :goto_2

    :cond_2
    :goto_1
    const/4 v2, 0x1

    if-eq v1, v2, :cond_4

    const/4 v2, 0x2

    if-eq v1, v2, :cond_3

    goto :goto_0

    .line 10
    :cond_3
    const-string v1, "favorite"

    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 11
    const-string v1, "uri"

    invoke-static {p1, v1}, Lcom/anagh/openliquid/internal/l;->e(Landroid/content/res/XmlResourceParser;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    .line 12
    invoke-static {v1, v2}, Landroid/content/Intent;->parseUri(Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/net/URISyntaxException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 13
    :catch_0
    :cond_4
    invoke-interface {p1}, Landroid/content/res/XmlResourceParser;->close()V

    goto :goto_3

    :goto_2
    invoke-interface {p1}, Landroid/content/res/XmlResourceParser;->close()V

    .line 14
    throw p2

    :goto_3
    move-object p1, v0

    .line 15
    :goto_4
    iput-object p1, p0, Lcom/anagh/openliquid/internal/J0;->l:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public h(Lcom/anagh/openliquid/internal/i1;Landroid/view/View;Lcom/anagh/openliquid/internal/FolderIcon;)Z
    .locals 2

    .line 1
    iget p3, p0, Lcom/anagh/openliquid/internal/J0;->k:I

    .line 2
    .line 3
    packed-switch p3, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    instance-of p3, p1, Lcom/anagh/openliquid/internal/W2;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iget-object v1, p0, Lcom/anagh/openliquid/internal/J0;->l:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v1, Ljava/util/HashSet;

    .line 12
    .line 13
    if-eqz p3, :cond_0

    .line 14
    .line 15
    instance-of p3, p2, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 16
    .line 17
    if-eqz p3, :cond_0

    .line 18
    .line 19
    invoke-virtual {v1, p1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p3

    .line 23
    if-eqz p3, :cond_0

    .line 24
    .line 25
    check-cast p2, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 26
    .line 27
    invoke-virtual {p2, v0}, Lcom/anagh/openliquid/internal/BubbleTextView;->o0(Z)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    instance-of p3, p2, Lcom/anagh/openliquid/internal/R2;

    .line 32
    .line 33
    if-eqz p3, :cond_1

    .line 34
    .line 35
    instance-of p3, p1, Lcom/anagh/openliquid/internal/b2;

    .line 36
    .line 37
    if-eqz p3, :cond_1

    .line 38
    .line 39
    invoke-virtual {v1, p1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_1

    .line 44
    .line 45
    check-cast p2, Lcom/anagh/openliquid/internal/R2;

    .line 46
    .line 47
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/R2;->r()V

    .line 48
    .line 49
    .line 50
    :cond_1
    :goto_0
    return v0

    .line 51
    :pswitch_0
    instance-of p1, p2, Lcom/anagh/openliquid/internal/q0;

    .line 52
    .line 53
    if-eqz p1, :cond_2

    .line 54
    .line 55
    iget-object p1, p0, Lcom/anagh/openliquid/internal/J0;->l:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p1, Lcom/anagh/openliquid/internal/Workspace;

    .line 58
    .line 59
    iget-object p1, p1, Lcom/anagh/openliquid/internal/Workspace;->d1:Lcom/anagh/openliquid/internal/d0;

    .line 60
    .line 61
    check-cast p2, Lcom/anagh/openliquid/internal/q0;

    .line 62
    .line 63
    iget-object p1, p1, Lcom/anagh/openliquid/internal/d0;->l:Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    :cond_2
    const/4 p1, 0x0

    .line 69
    return p1

    .line 70
    :pswitch_1
    iget-object p2, p0, Lcom/anagh/openliquid/internal/J0;->l:Ljava/lang/Object;

    .line 71
    .line 72
    if-ne p1, p2, :cond_3

    .line 73
    .line 74
    const/4 p1, 0x1

    .line 75
    goto :goto_1

    .line 76
    :cond_3
    const/4 p1, 0x0

    .line 77
    :goto_1
    return p1

    .line 78
    :pswitch_2
    instance-of p1, p2, Lcom/anagh/openliquid/internal/Folder;

    .line 79
    .line 80
    if-eqz p1, :cond_4

    .line 81
    .line 82
    check-cast p2, Lcom/anagh/openliquid/internal/Folder;

    .line 83
    .line 84
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/Folder;->getInfo()Lcom/anagh/openliquid/internal/P0;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    iget-object p3, p0, Lcom/anagh/openliquid/internal/J0;->l:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast p3, Lcom/anagh/openliquid/internal/P0;

    .line 91
    .line 92
    if-ne p1, p3, :cond_4

    .line 93
    .line 94
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/Folder;->getInfo()Lcom/anagh/openliquid/internal/P0;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    iget-boolean p1, p1, Lcom/anagh/openliquid/internal/P0;->C:Z

    .line 99
    .line 100
    if-eqz p1, :cond_4

    .line 101
    .line 102
    const/4 p1, 0x1

    .line 103
    goto :goto_2

    .line 104
    :cond_4
    const/4 p1, 0x0

    .line 105
    :goto_2
    return p1

    .line 106
    nop

    .line 107
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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

.method public j(Lcom/anagh/openliquid/internal/a;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/J0;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 4
    .line 5
    iget-object v0, p1, Lcom/anagh/openliquid/internal/FolderIcon;->j1:Lcom/anagh/openliquid/internal/i1;

    .line 6
    .line 7
    instance-of v1, v0, Lcom/anagh/openliquid/internal/c;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    check-cast v0, Lcom/anagh/openliquid/internal/c;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/c;->i()Lcom/anagh/openliquid/internal/W2;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput v2, v0, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 19
    .line 20
    iput v2, v0, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    check-cast v0, Lcom/anagh/openliquid/internal/W2;

    .line 24
    .line 25
    :goto_0
    iget-object v1, p1, Lcom/anagh/openliquid/internal/FolderIcon;->R0:Lcom/anagh/openliquid/internal/Folder;

    .line 26
    .line 27
    iput-object v0, v1, Lcom/anagh/openliquid/internal/Folder;->P:Lcom/anagh/openliquid/internal/W2;

    .line 28
    .line 29
    iget-object v0, v1, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/FolderPagedView;->x0()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iput v0, v1, Lcom/anagh/openliquid/internal/Folder;->L:I

    .line 36
    .line 37
    iput-boolean v2, v1, Lcom/anagh/openliquid/internal/Folder;->R:Z

    .line 38
    .line 39
    iput-boolean v2, v1, Lcom/anagh/openliquid/internal/Folder;->T:Z

    .line 40
    .line 41
    iget-object v0, v1, Lcom/anagh/openliquid/internal/Folder;->r:Lcom/anagh/openliquid/internal/d0;

    .line 42
    .line 43
    iget-object v0, v0, Lcom/anagh/openliquid/internal/d0;->m:Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    iget-object v0, p1, Lcom/anagh/openliquid/internal/FolderIcon;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 49
    .line 50
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/Launcher;->openFolder(Lcom/anagh/openliquid/internal/FolderIcon;)V

    .line 51
    .line 52
    .line 53
    return-void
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
