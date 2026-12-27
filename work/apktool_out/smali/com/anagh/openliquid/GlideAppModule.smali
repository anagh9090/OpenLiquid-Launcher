.class public Lcom/anagh/openliquid/GlideAppModule;
.super Lcom/bumptech/glide/module/AppGlideModule;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/bumptech/glide/module/AppGlideModule;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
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


# virtual methods
.method public final applyOptions(Landroid/content/Context;Lcom/bumptech/glide/f;)V
    .locals 3

    .line 1
    invoke-static {p1}, Lcom/anagh/openliquid/LauncherIOSApplication;->b(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    new-instance p1, Lb1/e;

    .line 8
    .line 9
    const-wide/32 v0, 0x400000

    .line 10
    .line 11
    .line 12
    const/4 v2, 0x2

    .line 13
    invoke-direct {p1, v2, v0, v1}, Lcom/google/android/gms/ads/internal/util/x;-><init>(IJ)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p2, Lcom/bumptech/glide/f;->f:Lb1/e;

    .line 17
    .line 18
    new-instance p1, La1/g;

    .line 19
    .line 20
    invoke-direct {p1, v0, v1}, La1/g;-><init>(J)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p2, Lcom/bumptech/glide/f;->d:La1/a;

    .line 24
    .line 25
    new-instance p1, La1/f;

    .line 26
    .line 27
    const/high16 v0, 0x100000

    .line 28
    .line 29
    invoke-direct {p1, v0}, La1/f;-><init>(I)V

    .line 30
    .line 31
    .line 32
    iput-object p1, p2, Lcom/bumptech/glide/f;->e:La1/f;

    .line 33
    .line 34
    new-instance p1, Lo1/e;

    .line 35
    .line 36
    invoke-direct {p1}, Lo1/a;-><init>()V

    .line 37
    .line 38
    .line 39
    sget-object v0, LX0/a;->l:LX0/a;

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Lo1/a;->o(LX0/a;)Lo1/a;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    check-cast p1, Lo1/e;

    .line 46
    .line 47
    new-instance v0, Landroidx/media/j;

    .line 48
    .line 49
    const/4 v1, 0x2

    .line 50
    invoke-direct {v0, v1, p1}, Landroidx/media/j;-><init>(ILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iput-object v0, p2, Lcom/bumptech/glide/f;->m:Lcom/bumptech/glide/b;

    .line 54
    .line 55
    :cond_0
    return-void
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
