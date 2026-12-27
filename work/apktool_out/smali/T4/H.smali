.class public final LT4/H;
.super LT4/J;
.source "SourceFile"


# instance fields
.field public final synthetic l:I

.field public final m:J

.field public final n:Ljava/lang/Object;

.field public final o:Ld5/h;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;JLd5/h;I)V
    .locals 0

    .line 1
    iput p5, p0, LT4/H;->l:I

    iput-object p1, p0, LT4/H;->n:Ljava/lang/Object;

    iput-wide p2, p0, LT4/H;->m:J

    iput-object p4, p0, LT4/H;->o:Ld5/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget v0, p0, LT4/H;->l:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, LT4/H;->m:J

    .line 7
    .line 8
    return-wide v0

    .line 9
    :pswitch_0
    iget-wide v0, p0, LT4/H;->m:J

    .line 10
    .line 11
    return-wide v0

    .line 12
    nop

    .line 13
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
.end method

.method public final c()LT4/t;
    .locals 2

    .line 1
    iget v0, p0, LT4/H;->l:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iget-object v1, p0, LT4/H;->n:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Ljava/lang/String;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    :try_start_0
    invoke-static {v1}, LT4/t;->a(Ljava/lang/String;)LT4/t;

    .line 14
    .line 15
    .line 16
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    :catch_0
    :cond_0
    return-object v0

    .line 18
    :pswitch_0
    iget-object v0, p0, LT4/H;->n:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, LT4/t;

    .line 21
    .line 22
    return-object v0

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

.method public final g()Ld5/h;
    .locals 1

    .line 1
    iget v0, p0, LT4/H;->l:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LT4/H;->o:Ld5/h;

    .line 7
    .line 8
    check-cast v0, Ld5/q;

    .line 9
    .line 10
    return-object v0

    .line 11
    :pswitch_0
    iget-object v0, p0, LT4/H;->o:Ld5/h;

    .line 12
    .line 13
    check-cast v0, Ld5/f;

    .line 14
    .line 15
    return-object v0

    .line 16
    nop

    .line 17
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
.end method
