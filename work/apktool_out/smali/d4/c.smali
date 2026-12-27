.class public final synthetic Ld4/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/anagh/weather/network/h;


# instance fields
.field public final synthetic a:Ld4/m;

.field public final synthetic b:I

.field public final synthetic c:Landroid/content/Context;

.field public final synthetic d:Z

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Lcom/anagh/weather/network/o;


# direct methods
.method public synthetic constructor <init>(Ld4/m;ILandroid/content/Context;ZLjava/lang/String;Ljava/lang/String;Lcom/anagh/weather/network/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld4/c;->a:Ld4/m;

    iput p2, p0, Ld4/c;->b:I

    iput-object p3, p0, Ld4/c;->c:Landroid/content/Context;

    iput-boolean p4, p0, Ld4/c;->d:Z

    iput-object p5, p0, Ld4/c;->e:Ljava/lang/String;

    iput-object p6, p0, Ld4/c;->f:Ljava/lang/String;

    iput-object p7, p0, Ld4/c;->g:Lcom/anagh/weather/network/o;

    return-void
.end method


# virtual methods
.method public final gotLocation(Landroid/location/Location;Lcom/anagh/weather/network/i;)V
    .locals 11

    .line 1
    iget-object v1, p0, Ld4/c;->a:Ld4/m;

    .line 2
    .line 3
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v10, Lt4/f;->b:Lf4/e;

    .line 7
    .line 8
    new-instance v0, Ld4/e;

    .line 9
    .line 10
    iget-object v6, p0, Ld4/c;->e:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v7, p0, Ld4/c;->f:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v8, p0, Ld4/c;->g:Lcom/anagh/weather/network/o;

    .line 15
    .line 16
    iget v2, p0, Ld4/c;->b:I

    .line 17
    .line 18
    iget-object v4, p0, Ld4/c;->c:Landroid/content/Context;

    .line 19
    .line 20
    iget-boolean v5, p0, Ld4/c;->d:Z

    .line 21
    .line 22
    move-object v3, p1

    .line 23
    move-object v9, p2

    .line 24
    invoke-direct/range {v0 .. v9}, Ld4/e;-><init>(Ld4/m;ILandroid/location/Location;Landroid/content/Context;ZLjava/lang/String;Ljava/lang/String;Lcom/anagh/weather/network/o;Lcom/anagh/weather/network/i;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v10, v0}, Lf4/e;->b(Ljava/lang/Runnable;)Lh4/b;

    .line 28
    .line 29
    .line 30
    return-void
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
