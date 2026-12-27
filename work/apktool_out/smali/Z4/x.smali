.class public final LZ4/x;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:I

.field public final c:Ljava/io/Serializable;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x100

    .line 3
    new-array v0, v0, [LZ4/x;

    iput-object v0, p0, LZ4/x;->c:Ljava/io/Serializable;

    const/4 v0, 0x0

    .line 4
    iput v0, p0, LZ4/x;->a:I

    .line 5
    iput v0, p0, LZ4/x;->b:I

    return-void
.end method

.method public constructor <init>(II)V
    .locals 1

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, LZ4/x;->c:Ljava/io/Serializable;

    .line 8
    iput p1, p0, LZ4/x;->a:I

    and-int/lit8 p1, p2, 0x7

    if-nez p1, :cond_0

    const/16 p1, 0x8

    .line 9
    :cond_0
    iput p1, p0, LZ4/x;->b:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/io/Serializable;II)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ4/x;->c:Ljava/io/Serializable;

    iput p2, p0, LZ4/x;->a:I

    iput p3, p0, LZ4/x;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
