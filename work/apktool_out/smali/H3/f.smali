.class public final LH3/f;
.super LF1/b;
.source "SourceFile"


# instance fields
.field public final synthetic c:Lcom/anagh/openliquid/customsettings/SettingsView;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/customsettings/SettingsView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH3/f;->c:Lcom/anagh/openliquid/customsettings/SettingsView;

    .line 5
    .line 6
    return-void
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method


# virtual methods
.method public final c(Lu1/i;)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, LH3/f;->c:Lcom/anagh/openliquid/customsettings/SettingsView;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p1, Lcom/anagh/openliquid/customsettings/SettingsView;->l0:LF1/a;

    .line 8
    .line 9
    return-void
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

.method public final f(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, LF1/a;

    .line 2
    .line 3
    iget-object v0, p0, LH3/f;->c:Lcom/anagh/openliquid/customsettings/SettingsView;

    .line 4
    .line 5
    iget-boolean v0, v0, Lcom/anagh/openliquid/customsettings/SettingsView;->k0:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p1, v0}, LF1/a;->b(Lu1/p;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, LH3/f;->c:Lcom/anagh/openliquid/customsettings/SettingsView;

    .line 15
    .line 16
    iput-object p1, v0, Lcom/anagh/openliquid/customsettings/SettingsView;->l0:LF1/a;

    .line 17
    .line 18
    new-instance v0, LH3/e;

    .line 19
    .line 20
    invoke-direct {v0, p0}, LH3/e;-><init>(LH3/f;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0}, LF1/a;->b(Lu1/p;)V

    .line 24
    .line 25
    .line 26
    return-void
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
