.class public final Lcom/bumptech/glide/manager/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Lcom/bumptech/glide/manager/g;

.field public final synthetic l:Lcom/bumptech/glide/manager/g;


# direct methods
.method public constructor <init>(Lcom/bumptech/glide/manager/g;Lcom/bumptech/glide/manager/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/bumptech/glide/manager/f;->l:Lcom/bumptech/glide/manager/g;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/bumptech/glide/manager/f;->k:Lcom/bumptech/glide/manager/g;

    .line 7
    .line 8
    return-void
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


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    invoke-static {}, Lg1/v;->a()Lg1/v;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-static {}, Ls1/m;->a()V

    .line 9
    .line 10
    .line 11
    iget-object v0, v0, Lg1/v;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/bumptech/glide/manager/f;->l:Lcom/bumptech/glide/manager/g;

    .line 18
    .line 19
    iget-object v0, v0, Lcom/bumptech/glide/manager/g;->b:Lcom/bumptech/glide/manager/h;

    .line 20
    .line 21
    iput-boolean v1, v0, Lcom/bumptech/glide/manager/h;->l:Z

    .line 22
    .line 23
    iget-object v0, p0, Lcom/bumptech/glide/manager/f;->l:Lcom/bumptech/glide/manager/g;

    .line 24
    .line 25
    iget-object v0, v0, Lcom/bumptech/glide/manager/g;->a:Landroid/view/View;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/bumptech/glide/manager/f;->k:Lcom/bumptech/glide/manager/g;

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeOnDrawListener(Landroid/view/ViewTreeObserver$OnDrawListener;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/bumptech/glide/manager/f;->l:Lcom/bumptech/glide/manager/g;

    .line 37
    .line 38
    iget-object v0, v0, Lcom/bumptech/glide/manager/g;->b:Lcom/bumptech/glide/manager/h;

    .line 39
    .line 40
    iget-object v0, v0, Lcom/bumptech/glide/manager/h;->k:Ljava/util/Set;

    .line 41
    .line 42
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 43
    .line 44
    .line 45
    return-void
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
.end method
