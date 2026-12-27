.class public final Lcom/anagh/openliquid/internal/W;
.super Lcom/anagh/openliquid/internal/i;
.source "SourceFile"


# instance fields
.field public final synthetic d:Lcom/anagh/openliquid/internal/Z;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/Z;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/W;->d:Lcom/anagh/openliquid/internal/Z;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Z;->f()Ljava/util/HashMap;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {p0, p1, v0, v1}, Lcom/anagh/openliquid/internal/i;-><init>(Lcom/anagh/openliquid/internal/l;Ljava/lang/Object;I)V

    .line 9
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
.method public final a(Landroid/content/res/XmlResourceParser;)J
    .locals 2

    .line 1
    const-string v0, "folderItems"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/anagh/openliquid/internal/l;->d(Landroid/content/res/XmlResourceParser;Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/anagh/openliquid/internal/W;->d:Lcom/anagh/openliquid/internal/Z;

    .line 10
    .line 11
    iget-object p1, p1, Lcom/anagh/openliquid/internal/l;->c:Landroid/content/res/Resources;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string v0, "folder"

    .line 18
    .line 19
    invoke-static {p1, v0}, Lcom/anagh/openliquid/internal/l;->b(Landroid/content/res/XmlResourceParser;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-super {p0, p1}, Lcom/anagh/openliquid/internal/i;->a(Landroid/content/res/XmlResourceParser;)J

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    return-wide v0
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
