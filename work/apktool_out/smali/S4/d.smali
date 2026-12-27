.class public final LS4/d;
.super LS4/g;
.source "SourceFile"


# static fields
.field public static final n:LS4/d;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, LS4/d;

    .line 2
    .line 3
    sget v2, LS4/j;->c:I

    .line 4
    .line 5
    sget v3, LS4/j;->d:I

    .line 6
    .line 7
    sget-wide v4, LS4/j;->e:J

    .line 8
    .line 9
    sget-object v6, LS4/j;->a:Ljava/lang/String;

    .line 10
    .line 11
    invoke-direct {v0}, LP4/p;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v1, LS4/b;

    .line 15
    .line 16
    invoke-direct/range {v1 .. v6}, LS4/b;-><init>(IIJLjava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iput-object v1, v0, LS4/g;->m:LS4/b;

    .line 20
    .line 21
    sput-object v0, LS4/d;->n:LS4/d;

    .line 22
    .line 23
    return-void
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


# virtual methods
.method public final close()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "Dispatchers.Default cannot be closed"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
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
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "Dispatchers.Default"

    .line 2
    .line 3
    return-object v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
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
.end method
