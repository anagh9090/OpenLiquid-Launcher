.class public final LT4/w;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lq3/b;

.field public final b:Ljava/util/List;

.field public c:Ljava/util/List;

.field public final d:Ljava/util/ArrayList;

.field public final e:Ljava/util/ArrayList;

.field public final f:LT4/b;

.field public final g:Ljava/net/ProxySelector;

.field public final h:LT4/l;

.field public final i:Ljavax/net/SocketFactory;

.field public j:Ljavax/net/ssl/SSLSocketFactory;

.field public k:Lcom/bumptech/glide/e;

.field public final l:Lc5/c;

.field public final m:LT4/f;

.field public final n:LT4/b;

.field public final o:LT4/b;

.field public final p:Lf5/h;

.field public final q:LT4/b;

.field public final r:Z

.field public final s:Z

.field public final t:Z

.field public u:I

.field public v:I

.field public w:I

.field public x:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LT4/w;->d:Ljava/util/ArrayList;

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LT4/w;->e:Ljava/util/ArrayList;

    .line 4
    new-instance v0, Lq3/b;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Lq3/b;-><init>(I)V

    iput-object v0, p0, LT4/w;->a:Lq3/b;

    .line 5
    sget-object v0, LT4/x;->I:Ljava/util/List;

    iput-object v0, p0, LT4/w;->b:Ljava/util/List;

    .line 6
    sget-object v0, LT4/x;->J:Ljava/util/List;

    iput-object v0, p0, LT4/w;->c:Ljava/util/List;

    .line 7
    new-instance v0, LT4/b;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object v0, p0, LT4/w;->f:LT4/b;

    .line 9
    invoke-static {}, Ljava/net/ProxySelector;->getDefault()Ljava/net/ProxySelector;

    move-result-object v0

    iput-object v0, p0, LT4/w;->g:Ljava/net/ProxySelector;

    if-nez v0, :cond_0

    .line 10
    new-instance v0, Lb5/a;

    .line 11
    invoke-direct {v0}, Ljava/net/ProxySelector;-><init>()V

    .line 12
    iput-object v0, p0, LT4/w;->g:Ljava/net/ProxySelector;

    .line 13
    :cond_0
    sget-object v0, LT4/l;->a:LT4/l;

    iput-object v0, p0, LT4/w;->h:LT4/l;

    .line 14
    invoke-static {}, Ljavax/net/SocketFactory;->getDefault()Ljavax/net/SocketFactory;

    move-result-object v0

    iput-object v0, p0, LT4/w;->i:Ljavax/net/SocketFactory;

    .line 15
    sget-object v0, Lc5/c;->a:Lc5/c;

    iput-object v0, p0, LT4/w;->l:Lc5/c;

    .line 16
    sget-object v0, LT4/f;->c:LT4/f;

    iput-object v0, p0, LT4/w;->m:LT4/f;

    .line 17
    sget-object v0, LT4/b;->a:LT4/b;

    iput-object v0, p0, LT4/w;->n:LT4/b;

    .line 18
    iput-object v0, p0, LT4/w;->o:LT4/b;

    .line 19
    new-instance v0, Lf5/h;

    const/16 v1, 0x11

    invoke-direct {v0, v1}, Lf5/h;-><init>(I)V

    iput-object v0, p0, LT4/w;->p:Lf5/h;

    .line 20
    sget-object v0, LT4/b;->b:LT4/b;

    iput-object v0, p0, LT4/w;->q:LT4/b;

    const/4 v0, 0x1

    .line 21
    iput-boolean v0, p0, LT4/w;->r:Z

    .line 22
    iput-boolean v0, p0, LT4/w;->s:Z

    .line 23
    iput-boolean v0, p0, LT4/w;->t:Z

    const/4 v0, 0x0

    .line 24
    iput v0, p0, LT4/w;->u:I

    const/16 v0, 0x2710

    .line 25
    iput v0, p0, LT4/w;->v:I

    .line 26
    iput v0, p0, LT4/w;->w:I

    .line 27
    iput v0, p0, LT4/w;->x:I

    return-void
.end method

.method public constructor <init>(LT4/x;)V
    .locals 3

    .line 28
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 29
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LT4/w;->d:Ljava/util/ArrayList;

    .line 30
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, LT4/w;->e:Ljava/util/ArrayList;

    .line 31
    iget-object v2, p1, LT4/x;->k:Lq3/b;

    iput-object v2, p0, LT4/w;->a:Lq3/b;

    .line 32
    iget-object v2, p1, LT4/x;->l:Ljava/util/List;

    iput-object v2, p0, LT4/w;->b:Ljava/util/List;

    .line 33
    iget-object v2, p1, LT4/x;->m:Ljava/util/List;

    iput-object v2, p0, LT4/w;->c:Ljava/util/List;

    .line 34
    iget-object v2, p1, LT4/x;->n:Ljava/util/List;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 35
    iget-object v0, p1, LT4/x;->o:Ljava/util/List;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 36
    iget-object v0, p1, LT4/x;->p:LT4/b;

    iput-object v0, p0, LT4/w;->f:LT4/b;

    .line 37
    iget-object v0, p1, LT4/x;->q:Ljava/net/ProxySelector;

    iput-object v0, p0, LT4/w;->g:Ljava/net/ProxySelector;

    .line 38
    iget-object v0, p1, LT4/x;->r:LT4/l;

    iput-object v0, p0, LT4/w;->h:LT4/l;

    .line 39
    iget-object v0, p1, LT4/x;->s:Ljavax/net/SocketFactory;

    iput-object v0, p0, LT4/w;->i:Ljavax/net/SocketFactory;

    .line 40
    iget-object v0, p1, LT4/x;->t:Ljavax/net/ssl/SSLSocketFactory;

    iput-object v0, p0, LT4/w;->j:Ljavax/net/ssl/SSLSocketFactory;

    .line 41
    iget-object v0, p1, LT4/x;->u:Lcom/bumptech/glide/e;

    iput-object v0, p0, LT4/w;->k:Lcom/bumptech/glide/e;

    .line 42
    iget-object v0, p1, LT4/x;->v:Lc5/c;

    iput-object v0, p0, LT4/w;->l:Lc5/c;

    .line 43
    iget-object v0, p1, LT4/x;->w:LT4/f;

    iput-object v0, p0, LT4/w;->m:LT4/f;

    .line 44
    iget-object v0, p1, LT4/x;->x:LT4/b;

    iput-object v0, p0, LT4/w;->n:LT4/b;

    .line 45
    iget-object v0, p1, LT4/x;->y:LT4/b;

    iput-object v0, p0, LT4/w;->o:LT4/b;

    .line 46
    iget-object v0, p1, LT4/x;->z:Lf5/h;

    iput-object v0, p0, LT4/w;->p:Lf5/h;

    .line 47
    iget-object v0, p1, LT4/x;->A:LT4/b;

    iput-object v0, p0, LT4/w;->q:LT4/b;

    .line 48
    iget-boolean v0, p1, LT4/x;->B:Z

    iput-boolean v0, p0, LT4/w;->r:Z

    .line 49
    iget-boolean v0, p1, LT4/x;->C:Z

    iput-boolean v0, p0, LT4/w;->s:Z

    .line 50
    iget-boolean v0, p1, LT4/x;->D:Z

    iput-boolean v0, p0, LT4/w;->t:Z

    .line 51
    iget v0, p1, LT4/x;->E:I

    iput v0, p0, LT4/w;->u:I

    .line 52
    iget v0, p1, LT4/x;->F:I

    iput v0, p0, LT4/w;->v:I

    .line 53
    iget v0, p1, LT4/x;->G:I

    iput v0, p0, LT4/w;->w:I

    .line 54
    iget p1, p1, LT4/x;->H:I

    iput p1, p0, LT4/w;->x:I

    return-void
.end method
