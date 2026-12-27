.class public final synthetic Ld4/j;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final synthetic a:Ld4/m;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:D

.field public final synthetic d:D

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Z

.field public final synthetic g:Z

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Ld4/m;Landroid/content/Context;DDLjava/lang/String;ZZLjava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld4/j;->a:Ld4/m;

    iput-object p2, p0, Ld4/j;->b:Landroid/content/Context;

    iput-wide p3, p0, Ld4/j;->c:D

    iput-wide p5, p0, Ld4/j;->d:D

    iput-object p7, p0, Ld4/j;->e:Ljava/lang/String;

    iput-boolean p8, p0, Ld4/j;->f:Z

    iput-boolean p9, p0, Ld4/j;->g:Z

    iput-object p10, p0, Ld4/j;->h:Ljava/lang/String;

    iput p11, p0, Ld4/j;->i:I

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;)V
    .locals 14

    .line 1
    iget-object v1, p0, Ld4/j;->a:Ld4/m;

    .line 2
    .line 3
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v13, Lt4/f;->b:Lf4/e;

    .line 7
    .line 8
    new-instance v0, Ld4/g;

    .line 9
    .line 10
    iget-object v11, p0, Ld4/j;->h:Ljava/lang/String;

    .line 11
    .line 12
    iget v12, p0, Ld4/j;->i:I

    .line 13
    .line 14
    iget-object v3, p0, Ld4/j;->b:Landroid/content/Context;

    .line 15
    .line 16
    iget-wide v4, p0, Ld4/j;->c:D

    .line 17
    .line 18
    iget-wide v6, p0, Ld4/j;->d:D

    .line 19
    .line 20
    iget-object v8, p0, Ld4/j;->e:Ljava/lang/String;

    .line 21
    .line 22
    iget-boolean v9, p0, Ld4/j;->f:Z

    .line 23
    .line 24
    iget-boolean v10, p0, Ld4/j;->g:Z

    .line 25
    .line 26
    move-object v2, p1

    .line 27
    invoke-direct/range {v0 .. v12}, Ld4/g;-><init>(Ld4/m;Ljava/util/List;Landroid/content/Context;DDLjava/lang/String;ZZLjava/lang/String;I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v13, v0}, Lf4/e;->b(Ljava/lang/Runnable;)Lh4/b;

    .line 31
    .line 32
    .line 33
    return-void
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
