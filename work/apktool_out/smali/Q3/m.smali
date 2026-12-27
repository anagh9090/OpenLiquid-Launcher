.class public final synthetic LQ3/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:LQ3/n;


# direct methods
.method public synthetic constructor <init>(LQ3/n;I)V
    .locals 0

    .line 1
    iput p2, p0, LQ3/m;->k:I

    iput-object p1, p0, LQ3/m;->l:LQ3/n;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget p1, p0, LQ3/m;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LQ3/m;->l:LQ3/n;

    .line 7
    .line 8
    iget-object v0, p1, LQ3/n;->b:LP3/n;

    .line 9
    .line 10
    iget-boolean v1, v0, LP3/n;->g:Z

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    if-eq v1, v2, :cond_0

    .line 14
    .line 15
    iput-boolean v2, v0, LP3/n;->g:Z

    .line 16
    .line 17
    invoke-virtual {v0}, LP3/n;->d()V

    .line 18
    .line 19
    .line 20
    const/4 v1, 0x2

    .line 21
    invoke-virtual {v0, v1}, LP3/n;->f(I)V

    .line 22
    .line 23
    .line 24
    :cond_0
    invoke-virtual {p1, v0}, LQ3/n;->c(LP3/n;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :pswitch_0
    iget-object p1, p0, LQ3/m;->l:LQ3/n;

    .line 29
    .line 30
    iget-object v0, p1, LQ3/n;->b:LP3/n;

    .line 31
    .line 32
    iget-boolean v1, v0, LP3/n;->g:Z

    .line 33
    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    iput-boolean v1, v0, LP3/n;->g:Z

    .line 38
    .line 39
    invoke-virtual {v0}, LP3/n;->d()V

    .line 40
    .line 41
    .line 42
    const/4 v1, 0x2

    .line 43
    invoke-virtual {v0, v1}, LP3/n;->f(I)V

    .line 44
    .line 45
    .line 46
    :cond_1
    invoke-virtual {p1, v0}, LQ3/n;->c(LP3/n;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :pswitch_1
    iget-object p1, p0, LQ3/m;->l:LQ3/n;

    .line 51
    .line 52
    iget-object p1, p1, LQ3/n;->c:Lcom/anagh/openliquid/themestudio/k;

    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/anagh/openliquid/themestudio/k;->run()V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    nop

    .line 59
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
