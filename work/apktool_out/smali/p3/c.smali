.class public final synthetic Lp3/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lp3/g;

.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(Lp3/g;II)V
    .locals 0

    .line 1
    iput p3, p0, Lp3/c;->k:I

    iput-object p1, p0, Lp3/c;->l:Lp3/g;

    iput p2, p0, Lp3/c;->m:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lp3/c;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lp3/c;->l:Lp3/g;

    .line 7
    .line 8
    iget v1, p0, Lp3/c;->m:I

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lp3/g;->u(I)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, Lp3/c;->l:Lp3/g;

    .line 15
    .line 16
    iget v1, p0, Lp3/c;->m:I

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lp3/g;->v(I)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
