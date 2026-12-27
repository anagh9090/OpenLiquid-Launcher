.class public final synthetic LQ3/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:LQ3/e;

.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(LQ3/e;II)V
    .locals 0

    .line 1
    iput p3, p0, LQ3/c;->k:I

    iput-object p1, p0, LQ3/c;->l:LQ3/e;

    iput p2, p0, LQ3/c;->m:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 7

    .line 1
    iget p1, p0, LQ3/c;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LQ3/c;->l:LQ3/e;

    .line 7
    .line 8
    iget-object v0, p1, LQ3/e;->b:LP3/n;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    const/16 v2, 0x8

    .line 15
    .line 16
    iget v3, p0, LQ3/c;->m:I

    .line 17
    .line 18
    invoke-static {v3, v1, v2}, LP3/n;->b(III)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    iget v2, v0, LP3/n;->o:I

    .line 23
    .line 24
    if-eq v2, v1, :cond_0

    .line 25
    .line 26
    iput v1, v0, LP3/n;->o:I

    .line 27
    .line 28
    invoke-virtual {v0}, LP3/n;->d()V

    .line 29
    .line 30
    .line 31
    const/4 v1, 0x2

    .line 32
    invoke-virtual {v0, v1}, LP3/n;->f(I)V

    .line 33
    .line 34
    .line 35
    :cond_0
    invoke-virtual {p1, v3}, LQ3/e;->b(I)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :pswitch_0
    iget-object p1, p0, LQ3/c;->l:LQ3/e;

    .line 40
    .line 41
    iget-object v0, p1, LQ3/e;->b:LP3/n;

    .line 42
    .line 43
    iget v1, v0, LP3/n;->u:I

    .line 44
    .line 45
    iget v2, p0, LQ3/c;->m:I

    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    const/4 v4, 0x1

    .line 49
    if-eq v1, v2, :cond_1

    .line 50
    .line 51
    const/4 v1, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const/4 v1, 0x0

    .line 54
    :goto_0
    if-eqz v2, :cond_2

    .line 55
    .line 56
    iget v5, v0, LP3/n;->f:I

    .line 57
    .line 58
    const/4 v6, 0x3

    .line 59
    if-ne v5, v6, :cond_2

    .line 60
    .line 61
    const/4 v3, 0x1

    .line 62
    :cond_2
    if-nez v1, :cond_3

    .line 63
    .line 64
    if-eqz v3, :cond_5

    .line 65
    .line 66
    :cond_3
    iput v2, v0, LP3/n;->u:I

    .line 67
    .line 68
    if-eqz v3, :cond_4

    .line 69
    .line 70
    iput v4, v0, LP3/n;->f:I

    .line 71
    .line 72
    :cond_4
    invoke-virtual {v0}, LP3/n;->d()V

    .line 73
    .line 74
    .line 75
    const/4 v1, 0x6

    .line 76
    invoke-virtual {v0, v1}, LP3/n;->f(I)V

    .line 77
    .line 78
    .line 79
    :cond_5
    invoke-virtual {p1, v0}, LQ3/e;->c(LP3/n;)V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
