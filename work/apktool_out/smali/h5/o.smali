.class public final Lh5/o;
.super LI4/e;
.source "SourceFile"

# interfaces
.implements LH4/l;


# instance fields
.field public final synthetic l:I

.field public final synthetic m:Lh5/c;


# direct methods
.method public synthetic constructor <init>(Lh5/c;I)V
    .locals 0

    .line 1
    iput p2, p0, Lh5/o;->l:I

    iput-object p1, p0, Lh5/o;->m:Lh5/c;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LI4/e;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lh5/o;->l:I

    .line 2
    .line 3
    check-cast p1, Ljava/lang/Throwable;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lh5/o;->m:Lh5/c;

    .line 9
    .line 10
    invoke-interface {p1}, Lh5/c;->cancel()V

    .line 11
    .line 12
    .line 13
    sget-object p1, Lv4/f;->b:Lv4/f;

    .line 14
    .line 15
    return-object p1

    .line 16
    :pswitch_0
    iget-object p1, p0, Lh5/o;->m:Lh5/c;

    .line 17
    .line 18
    invoke-interface {p1}, Lh5/c;->cancel()V

    .line 19
    .line 20
    .line 21
    sget-object p1, Lv4/f;->b:Lv4/f;

    .line 22
    .line 23
    return-object p1

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
.end method
