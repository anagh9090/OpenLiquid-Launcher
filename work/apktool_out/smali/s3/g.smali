.class public final Ls3/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field public final k:Lcom/anagh/openliquid/internal/compat/c;

.field public final l:Landroid/content/pm/PackageManager;

.field public final m:Ljava/util/HashMap;

.field public final n:Ljava/text/Collator;

.field public final o:Lcom/anagh/openliquid/internal/compat/q;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/anagh/openliquid/internal/compat/c;->f(Landroid/content/Context;)Lcom/anagh/openliquid/internal/compat/c;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Ls3/g;->k:Lcom/anagh/openliquid/internal/compat/c;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Ls3/g;->l:Landroid/content/pm/PackageManager;

    .line 15
    .line 16
    new-instance p1, Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Ls3/g;->m:Ljava/util/HashMap;

    .line 22
    .line 23
    invoke-static {}, Ljava/text/Collator;->getInstance()Ljava/text/Collator;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Ls3/g;->n:Ljava/text/Collator;

    .line 28
    .line 29
    invoke-static {}, Lcom/anagh/openliquid/internal/compat/q;->b()Lcom/anagh/openliquid/internal/compat/q;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Ls3/g;->o:Lcom/anagh/openliquid/internal/compat/q;

    .line 34
    .line 35
    return-void
    .line 36
    .line 37
    .line 38
    .line 39
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lw3/m;
    .locals 3

    .line 1
    instance-of v0, p1, Lcom/anagh/openliquid/internal/c2;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/anagh/openliquid/internal/c2;

    .line 6
    .line 7
    new-instance v0, Lw3/m;

    .line 8
    .line 9
    iget-object v1, p1, Landroid/appwidget/AppWidgetProviderInfo;->provider:Landroid/content/ComponentName;

    .line 10
    .line 11
    iget-object v2, p0, Ls3/g;->k:Lcom/anagh/openliquid/internal/compat/c;

    .line 12
    .line 13
    invoke-virtual {v2, p1}, Lcom/anagh/openliquid/internal/compat/c;->h(Lcom/anagh/openliquid/internal/c2;)Lcom/anagh/openliquid/internal/compat/q;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-direct {v0, v1, p1}, Lw3/m;-><init>(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 18
    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_0
    check-cast p1, Landroid/content/pm/ResolveInfo;

    .line 22
    .line 23
    new-instance v0, Landroid/content/ComponentName;

    .line 24
    .line 25
    iget-object p1, p1, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 26
    .line 27
    iget-object v1, p1, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 28
    .line 29
    iget-object p1, p1, Landroid/content/pm/ActivityInfo;->name:Ljava/lang/String;

    .line 30
    .line 31
    invoke-direct {v0, v1, p1}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    new-instance p1, Lw3/m;

    .line 35
    .line 36
    invoke-static {}, Lcom/anagh/openliquid/internal/compat/q;->b()Lcom/anagh/openliquid/internal/compat/q;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-direct {p1, v0, v1}, Lw3/m;-><init>(Landroid/content/ComponentName;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 41
    .line 42
    .line 43
    return-object p1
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

.method public final b(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/anagh/openliquid/internal/c2;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/anagh/openliquid/internal/c2;

    .line 6
    .line 7
    iget-object v0, p0, Ls3/g;->k:Lcom/anagh/openliquid/internal/compat/c;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/compat/c;->j(Lcom/anagh/openliquid/internal/c2;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1}, Lcom/anagh/openliquid/internal/f3;->J(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :cond_0
    check-cast p1, Landroid/content/pm/ResolveInfo;

    .line 19
    .line 20
    :try_start_0
    iget-object v0, p0, Ls3/g;->l:Landroid/content/pm/PackageManager;

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/content/pm/ResolveInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p1}, Lcom/anagh/openliquid/internal/f3;->J(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    return-object p1

    .line 31
    :catch_0
    const-string p1, ""

    .line 32
    .line 33
    return-object p1
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 5

    .line 1
    invoke-virtual {p0, p1}, Ls3/g;->a(Ljava/lang/Object;)Lw3/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p2}, Ls3/g;->a(Ljava/lang/Object;)Lw3/m;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, v0, Lw3/m;->b:Lcom/anagh/openliquid/internal/compat/q;

    .line 10
    .line 11
    iget-object v3, p0, Ls3/g;->o:Lcom/anagh/openliquid/internal/compat/q;

    .line 12
    .line 13
    invoke-virtual {v3, v2}, Lcom/anagh/openliquid/internal/compat/q;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    iget-object v4, v1, Lw3/m;->b:Lcom/anagh/openliquid/internal/compat/q;

    .line 18
    .line 19
    invoke-virtual {v3, v4}, Lcom/anagh/openliquid/internal/compat/q;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-nez v2, :cond_0

    .line 24
    .line 25
    if-eqz v3, :cond_0

    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    return p1

    .line 29
    :cond_0
    if-eqz v2, :cond_1

    .line 30
    .line 31
    if-nez v3, :cond_1

    .line 32
    .line 33
    const/4 p1, -0x1

    .line 34
    return p1

    .line 35
    :cond_1
    iget-object v2, p0, Ls3/g;->m:Ljava/util/HashMap;

    .line 36
    .line 37
    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    check-cast v4, Ljava/lang/String;

    .line 48
    .line 49
    if-nez v3, :cond_2

    .line 50
    .line 51
    invoke-virtual {p0, p1}, Ls3/g;->b(Ljava/lang/Object;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v2, v0, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    :cond_2
    if-nez v4, :cond_3

    .line 59
    .line 60
    invoke-virtual {p0, p2}, Ls3/g;->b(Ljava/lang/Object;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-virtual {v2, v1, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    :cond_3
    iget-object p1, p0, Ls3/g;->n:Ljava/text/Collator;

    .line 68
    .line 69
    invoke-virtual {p1, v3, v4}, Ljava/text/Collator;->compare(Ljava/lang/String;Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    return p1
.end method
