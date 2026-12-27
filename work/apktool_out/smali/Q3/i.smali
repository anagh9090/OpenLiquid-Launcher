.class public final synthetic LQ3/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:LQ3/k;

.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(LQ3/k;II)V
    .locals 0

    .line 1
    iput p3, p0, LQ3/i;->k:I

    iput-object p1, p0, LQ3/i;->l:LQ3/k;

    iput p2, p0, LQ3/i;->m:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget p1, p0, LQ3/i;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LQ3/i;->l:LQ3/k;

    .line 7
    .line 8
    iget-object v0, p1, LQ3/k;->a:LP3/n;

    .line 9
    .line 10
    iget v1, v0, LP3/n;->B:I

    .line 11
    .line 12
    iget v2, p0, LQ3/i;->m:I

    .line 13
    .line 14
    if-eq v1, v2, :cond_0

    .line 15
    .line 16
    iput v2, v0, LP3/n;->B:I

    .line 17
    .line 18
    invoke-virtual {v0}, LP3/n;->d()V

    .line 19
    .line 20
    .line 21
    const/16 v1, 0xc

    .line 22
    .line 23
    invoke-virtual {v0, v1}, LP3/n;->f(I)V

    .line 24
    .line 25
    .line 26
    :cond_0
    invoke-virtual {p1, v0}, LQ3/k;->b(LP3/n;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :pswitch_0
    iget-object p1, p0, LQ3/i;->l:LQ3/k;

    .line 31
    .line 32
    iget-object v0, p1, LQ3/k;->a:LP3/n;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    iget v1, p0, LQ3/i;->m:I

    .line 38
    .line 39
    const/4 v2, 0x6

    .line 40
    if-ne v1, v2, :cond_1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const/4 v2, 0x5

    .line 44
    :goto_0
    iget v1, v0, LP3/n;->A:I

    .line 45
    .line 46
    if-eq v1, v2, :cond_2

    .line 47
    .line 48
    iput v2, v0, LP3/n;->A:I

    .line 49
    .line 50
    const-string v1, ""

    .line 51
    .line 52
    iput-object v1, v0, LP3/n;->b:Ljava/lang/String;

    .line 53
    .line 54
    const/16 v1, 0x8

    .line 55
    .line 56
    invoke-virtual {v0, v1}, LP3/n;->f(I)V

    .line 57
    .line 58
    .line 59
    :cond_2
    invoke-virtual {p1, v0}, LQ3/k;->b(LP3/n;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
