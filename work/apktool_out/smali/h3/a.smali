.class public final Lh3/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lh3/b;


# direct methods
.method public synthetic constructor <init>(Lh3/b;I)V
    .locals 0

    .line 1
    iput p2, p0, Lh3/a;->k:I

    iput-object p1, p0, Lh3/a;->l:Lh3/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, Lh3/a;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lh3/a;->l:Lh3/b;

    .line 7
    .line 8
    iget-object v1, v0, Lh3/b;->e:Ljava/lang/String;

    .line 9
    .line 10
    iput-object v1, v0, Lh3/b;->d:Ljava/lang/String;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    iput-boolean v1, v0, Lh3/b;->f:Z

    .line 14
    .line 15
    iput-boolean v1, v0, Lh3/b;->g:Z

    .line 16
    .line 17
    invoke-virtual {v0}, Lh3/b;->a()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    iget-object v0, p0, Lh3/a;->l:Lh3/b;

    .line 22
    .line 23
    iget v1, v0, Lh3/b;->i:I

    .line 24
    .line 25
    iget-object v2, v0, Lh3/b;->j:[I

    .line 26
    .line 27
    array-length v3, v2

    .line 28
    if-ge v1, v3, :cond_0

    .line 29
    .line 30
    iget-object v3, v0, Lh3/b;->a:Lcom/anagh/openliquid/internal/allapps/AllAppsRecyclerView;

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    aget v1, v2, v1

    .line 34
    .line 35
    invoke-virtual {v3, v4, v1}, Landroidx/recyclerview/widget/RecyclerView;->scrollBy(II)V

    .line 36
    .line 37
    .line 38
    iget v1, v0, Lh3/b;->i:I

    .line 39
    .line 40
    add-int/lit8 v1, v1, 0x1

    .line 41
    .line 42
    iput v1, v0, Lh3/b;->i:I

    .line 43
    .line 44
    iget-object v1, v0, Lh3/b;->a:Lcom/anagh/openliquid/internal/allapps/AllAppsRecyclerView;

    .line 45
    .line 46
    iget-object v0, v0, Lh3/b;->k:Lh3/a;

    .line 47
    .line 48
    invoke-virtual {v1, v0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 49
    .line 50
    .line 51
    :cond_0
    return-void

    .line 52
    nop

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
